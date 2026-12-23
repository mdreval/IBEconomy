package com.igrobar.ibeconomy.network;

import com.igrobar.ibeconomy.storage.Storage;
import java.util.logging.Logger;

/** Что нужно общим данным от сети серверов. / What shared data needs from the server network. */
public interface Link {
    Storage storage();

    /** Сообщение остальным серверам. / A message to the other servers. */
    void publish(String message);

    Logger logger();

    /** Не удалось записать важное (вещь игрока): записать, когда база вернётся. / An important row failed to save: save it when the database is back. */
    void later(String kind, String id, String data);
}
