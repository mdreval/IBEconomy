package com.igrobar.ibeconomy.network;

import java.util.function.Consumer;

/**
 * Доставка сообщений между серверами сети. Свои сообщения обратно не приходят.
 * Delivers messages between the servers of a network. A server never receives its own messages.
 */
public interface Messenger {
    /**
     * @param handler  получает сообщения других серверов / receives other servers' messages
     * @param resync   вызывается, если сообщения могли потеряться (обрыв связи) / called when messages may have been lost
     */
    void start(Consumer<String> handler, Runnable resync) throws Exception;

    void publish(String message);

    void stop();

    String name();
}
