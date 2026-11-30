package com.igrobar.ibeconomy.network;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.logging.Logger;

/**
 * Сообщения через Redis Pub/Sub — мгновенно. Свой маленький клиент протокола RESP, без лишних библиотек.
 * Messages through Redis Pub/Sub — instant. A small RESP client of its own, no extra libraries.
 */
public final class RedisMessenger implements Messenger {
    private static final char SEPARATOR = '\u001E';
    private final String host;
    private final int port;
    private final String username;
    private final String password;
    private final String channel;
    private final String origin;
    private final Logger logger;
    private volatile boolean running;
    private Thread thread;
    private volatile Socket subscriber;
    private Socket publisher;
    private InputStream publisherIn;

    public RedisMessenger(String host, int port, String username, String password, String channel, String origin, Logger logger) {
        this.host = host;
        this.port = port;
        this.username = username == null ? "" : username;
        this.password = password == null ? "" : password;
        this.channel = channel;
        this.origin = origin;
        this.logger = logger;
    }

    @Override
    public void start(Consumer<String> handler, Runnable resync) throws IOException {
        // Проверить соединение сразу, чтобы ошибка была видна при запуске. / Check the connection right away.
        try (Socket test = this.connect()) {
            command(test.getOutputStream(), "PING");
            Object reply = read(new BufferedInputStream(test.getInputStream()));
            if (reply instanceof IOException exception) {
                throw exception;
            }
        }
        this.running = true;
        this.thread = new Thread(() -> this.loop(handler, resync), "IBEconomy-Redis");
        this.thread.setDaemon(true);
        this.thread.start();
    }

    private Socket connect() throws IOException {
        Socket socket = new Socket();
        socket.connect(new InetSocketAddress(this.host, this.port), 5000);
        socket.setKeepAlive(true);
        socket.setTcpNoDelay(true);
        if (!this.password.isEmpty()) {
            if (this.username.isEmpty()) {
                command(socket.getOutputStream(), "AUTH", this.password);
            } else {
                command(socket.getOutputStream(), "AUTH", this.username, this.password);
            }
            // Без буфера: после ответа на AUTH в потоке не должно остаться прочитанных байтов. / Unbuffered on purpose.
            Object reply = read(socket.getInputStream());
            if (reply instanceof IOException exception) {
                socket.close();
                throw exception;
            }
        }
        return socket;
    }

    private void loop(Consumer<String> handler, Runnable resync) {
        boolean first = true;
        long backoff = 1000;
        while (this.running) {
            try (Socket socket = this.connect()) {
                this.subscriber = socket;
                command(socket.getOutputStream(), "SUBSCRIBE", this.channel);
                InputStream in = new BufferedInputStream(socket.getInputStream());
                if (!first) {
                    resync.run();
                    this.logger.info("Network sync (redis) reconnected");
                }
                first = false;
                backoff = 1000;
                while (this.running) {
                    Object reply = read(in);
                    if (reply instanceof List<?> list && list.size() == 3 && "message".equals(list.get(0)) && list.get(2) instanceof String text) {
                        int split = text.indexOf(SEPARATOR);
                        if (split > 0 && !text.substring(0, split).equals(this.origin)) {
                            try {
                                handler.accept(text.substring(split + 1));
                            } catch (RuntimeException exception) {
                                this.logger.warning("Bad network message: " + text);
                            }
                        }
                    }
                }
            } catch (IOException exception) {
                if (!this.running) {
                    return;
                }
                this.logger.warning("Network sync (redis) disconnected: " + exception.getMessage() + ", retrying");
                try {
                    Thread.sleep(backoff);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    return;
                }
                backoff = Math.min(backoff * 2, 30_000);
            }
        }
    }

    @Override
    public synchronized void publish(String message) {
        String payload = this.origin + SEPARATOR + message;
        for (int attempt = 0; attempt < 2; attempt++) {
            try {
                if (this.publisher == null || this.publisher.isClosed()) {
                    this.publisher = this.connect();
                    this.publisherIn = new BufferedInputStream(this.publisher.getInputStream());
                }
                command(this.publisher.getOutputStream(), "PUBLISH", this.channel, payload);
                Object reply = read(this.publisherIn);
                if (reply instanceof IOException exception) {
                    throw exception;
                }
                return;
            } catch (IOException exception) {
                this.closePublisher();
                if (attempt == 1) {
                    this.logger.warning("Could not publish to redis: " + exception.getMessage());
                }
            }
        }
    }

    private void closePublisher() {
        try {
            if (this.publisher != null) {
                this.publisher.close();
            }
        } catch (IOException ignored) {
            // закрываем / closing
        }
        this.publisher = null;
    }

    @Override
    public synchronized void stop() {
        this.running = false;
        try {
            Socket socket = this.subscriber;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException ignored) {
            // закрываем / closing
        }
        this.closePublisher();
        if (this.thread != null) {
            this.thread.interrupt();
        }
    }

    @Override
    public String name() {
        return "redis";
    }

    // ------------------------------------------------------------------ RESP

    static void command(OutputStream out, String... args) throws IOException {
        StringBuilder builder = new StringBuilder();
        builder.append('*').append(args.length).append("\r\n");
        List<byte[]> parts = new ArrayList<>();
        for (String arg : args) {
            parts.add(arg.getBytes(StandardCharsets.UTF_8));
        }
        byte[] head = builder.toString().getBytes(StandardCharsets.US_ASCII);
        out.write(head);
        for (byte[] part : parts) {
            out.write(("$" + part.length + "\r\n").getBytes(StandardCharsets.US_ASCII));
            out.write(part);
            out.write("\r\n".getBytes(StandardCharsets.US_ASCII));
        }
        out.flush();
    }

    /** Ответ Redis: String, Long, List, null или IOException для ошибки. / A Redis reply. */
    static Object read(InputStream in) throws IOException {
        int type = in.read();
        if (type < 0) {
            throw new IOException("connection closed");
        }
        String line = readLine(in);
        switch (type) {
            case '+':
                return line;
            case '-':
                return new IOException(line);
            case ':':
                return Long.parseLong(line);
            case '$': {
                int length = Integer.parseInt(line);
                if (length < 0) {
                    return null;
                }
                byte[] data = in.readNBytes(length);
                if (data.length < length) {
                    throw new IOException("connection closed");
                }
                in.read();
                in.read();
                return new String(data, StandardCharsets.UTF_8);
            }
            case '*': {
                int count = Integer.parseInt(line);
                if (count < 0) {
                    return null;
                }
                List<Object> list = new ArrayList<>(count);
                for (int i = 0; i < count; i++) {
                    list.add(read(in));
                }
                return list;
            }
            default:
                throw new IOException("bad redis reply type " + (char) type);
        }
    }

    private static String readLine(InputStream in) throws IOException {
        StringBuilder builder = new StringBuilder();
        while (true) {
            int c = in.read();
            if (c < 0) {
                throw new IOException("connection closed");
            }
            if (c == '\r') {
                in.read();
                return builder.toString();
            }
            builder.append((char) c);
        }
    }
}
