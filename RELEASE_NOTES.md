## IB Economy 1.0.0

**English**

First release.

- Several currencies, each in its own file in `currencies/`, with its own command, limits, tax and cooldown.
- Balances per map (world groups) or one per server, chosen per currency.
- Vault and VaultUnlocked; market transfers are credited on the sender's map.
- Compatibility mode: `economy-provider: ibeconomy | auto | CMI | Essentials | ...`.
- Playtime reward, bank with levels and interest, banknotes, currency exchange, shared accounts.
- Pay confirmation, `/pay *`, payment requests with clickable buttons, menus for top, bank, history and admins.
- Anomaly protection with optional freeze, CSV backups and restore, Discord webhook, read-only web panel.
- Import from EasyEco, EssentialsX, PlayerPoints and any Vault economy.
- 10 languages; per-player language from the game client.
- Server networks (BungeeCord, Velocity, Waterfall): `network.enabled: true` + shared MySQL, sync through the database or Redis. Off by default.
- Playtime reward per map: `disabled-maps` and `maps` for each reward.
- Balanced economy: modest bank interest by default, no interest for AFK players, and alt protection (`pay.min-playtime-minutes`: money can be given away only after an hour of play).
- Money stays on its map: banknotes can be cashed in only on the map where they were written (`banknotes.same-map-only`).
- Spigot, Bukkit, Paper, Purpur, Folia, Youer. Minecraft 1.21.x and 26.x (every build is started on Paper 1.21.11 and the latest Paper 26.x in GitHub Actions). Java 21+.

**Русский**

Первый выпуск.

- Несколько валют, каждая в своём файле в `currencies/`, со своей командой, лимитами, налогом и задержкой.
- Балансы по картам (группам миров) или один на сервер — выбирается для каждой валюты.
- Vault и VaultUnlocked; переводы через рынок зачисляются на карту отправителя.
- Режим совместимости: `economy-provider: ibeconomy | auto | CMI | Essentials | ...`.
- Награда за время в игре, банк с уровнями и процентами, чеки, обмен валют, общие счета.
- Подтверждение перевода, `/pay *`, запросы оплаты с кнопками, меню топа, банка, истории и админа.
- Защита от аномалий с заморозкой, резервные копии CSV и восстановление, Discord webhook, веб-панель для просмотра.
- Импорт из EasyEco, EssentialsX, PlayerPoints и любой экономики Vault.
- 10 языков; язык каждого игрока по его клиенту.
- Сети серверов (BungeeCord, Velocity, Waterfall): `network.enabled: true` + общий MySQL, синхронизация через базу или Redis. По умолчанию выключено.
- Награда за онлайн по картам: `disabled-maps` и `maps` у каждой награды.
- Сбалансированная экономика: скромные проценты банка по умолчанию, AFK-игрокам проценты не идут, защита от твинков (`pay.min-playtime-minutes`: отдавать деньги можно только после часа игры).
- Деньги не уходят со своей карты: чек обналичивается только на той карте, где выписан (`banknotes.same-map-only`).
- Spigot, Bukkit, Paper, Purpur, Folia, Youer. Minecraft 1.21.x и 26.x (каждая сборка запускается на Paper 1.21.11 и последнем Paper 26.x в GitHub Actions). Java 21+.
