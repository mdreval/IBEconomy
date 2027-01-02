# IB Economy — справочник по настройкам

[English](CONFIG.md) · **Русский** · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

Все настройки плагина по разделам, простыми словами. Назад к [README](README.ru.md).

## Содержание

- [Перед началом](#before-you-start)
- [Файлы плагина](#files-of-the-plugin)
- [Основное: язык, кто хранит деньги, карты, база данных](#basics)
- [Переводы, топ, награды](#transfers-top-rewards)
- [Банкноты, банк, обмен](#banknotes-bank-exchange)
- [Discord, резервные копии, меню админа, общие счета, защита, веб-панель](#service)
- [Казна и налоги](#treasury-and-taxes)
- [Кредиты, вклады, отмена операций, статистика](#loans-deposits-undo-stats)
- [Потеря при смерти, награда за голову, ежедневная награда, лотерея, монетка](#pvp-and-games)
- [Продажа, донат-магазин, подписки, монеты, кланы](#selling-and-shops)
- [Discord-бот, уведомления, лимиты, донат, меню перевода, обмен вещами](#bot-notifications-trade)
- [Таблички, голограммы, публичный топ, приветствие, обновления](#signs-holograms-greeting)
- [Названия команд](#command-names)
- [Сезоны, деньги между картами, продажа регионов](#seasons-maps-realty)
- [Заработок и шахты](#earnings-and-mines)
- [Подоходный налог, цели, рефералы, страховка, займы игрокам, защита от твинков, промокоды, Bedrock](#more-features)
- [Награды за топ](#top-rewards)
- [Приваты блоками](#block-privates)
- [Торговцы (NPC)](#traders)
- [Кейсы](#cases)
- [Казино](#casino)
- [Аукцион и почта](#auction)
- [Задания](#quests)
- [Сезонный пропуск](#season-pass)
- [Экономические ивенты](#economy-events)
- [Главное меню](#main-menu)
- [Новое в 1.5.0: заявки, биржа, магазины, сундук-скупщик, платные команды, голоса](#v150)
- [Новое в 1.5.4: настройки в отдельных файлах](#v154)
- [Акции магазина и цены /sell](#promotions)
- [Файлы валют](#currency-files)
- [shops/prices.yml и shops/shop.yml](#prices-and-shop)

<a id="before-you-start"></a>
## Перед началом

- Общие настройки и выключатели всех функций лежат в `plugins/IBEconomy/config.yml`. Настройки больших функций — в своих файлах: [список](#config-files). Открывайте их любым текстовым редактором (Notepad++, VS Code) и сохраняйте в UTF-8.
- После правки введите `/ibe reload` (или перезапустите сервер). Настройки сети и названия команд применяются только после перезапуска.
- **Правила YAML.** Отступы только пробелами, не табуляцией; держите такой же отступ, как у соседних строк. Текст со спецсимволами — в кавычках: `name: "&6Монета"`. Список — `[a, b, c]` или по одному `- пункт` на строку. `{}` и `[]` значат «пусто».
- **Карты.** Многие настройки принимают карту. Можно писать группу (`survival_group`), короткое имя (`survival`) или любой мир этой карты.
- **Валюта.** `currency: ""` — основная валюта (обычно доллары). Иначе пишите id валюты — имя файла в `currencies/` (`rubies`).
- **Цвета.** В названиях и текстах работают `&a`, `&6`, `&l` и другие.
- **Любую функцию можно выключить** через `enabled: false` в её разделе.
- **Обновления сами чинят файл.** Если случайно удалить целый раздел, при следующем запуске он вернётся в конец файла со значениями по умолчанию. Удалённые карты приватов, виды блоков, эффекты и ваши валюты не возвращаются — это ваше решение.
- `config-version` в начале файла — версия файла. Не меняйте её: по ней плагин делает разовые обновления (например, один раз дописывает новые настройки).
- Хотите вернуть раздел к настройкам по умолчанию? Удалите его файл (например, `economy/bank.yml`) и перезапустите сервер: создастся новый, со стандартными значениями и комментариями. Если пропадёт сам `config.yml`, плагин вернёт его из последней хорошей копии в `backups/config/`.

<a id="files-of-the-plugin"></a>
## Файлы плагина

| Файл | Что это |
|---|---|
| `config.yml` | Общие настройки, небольшие функции, выключатели всех функций. |
| `currencies/*.yml` | По файлу на валюту: `dollars.yml`, `rubies.yml`. См. [Файлы валют](#currency-files). |
| `lang/*.yml` | Все сообщения на 10 языках. Любой текст можно менять; недостающие строки дописываются при запуске. |
| `shops/prices.yml` | Цены для `/sell` и табличек `[SellAll]`. |
| `shops/shop.yml` | Товары донат-магазина `/donateshop`. |
| `game/mines.yml`, `holograms/holograms.yml`, `game/goals.yml` | Шахты, голограммы и цели сервера, созданные в игре. Можно править руками и делать `/ibe reload`. |
| `holograms/holograms-templates.yml`, `shops/traders-templates.yml`, `shops/traders.yml` | Шаблоны голограмм (тексты, цвета, анимации) · торговцы, их товары и заготовки. `traders-state.yml` хранит запас. Заготовки — `shops/traders-templates.yml`, поставленные торговцы — `shops/traders.yml`. |
| `cases/cases-templates.yml`, `cases/cases.yml` | Шаблоны кейсов (призы, цены, привилегии, магические тотемы) · поставленные кейсы. |
| `data.db` | База SQLite (балансы, история, приваты...). Не редактировать. |
| `backups/` | Резервные копии балансов `balances-<дата>.csv`. |
| `backups/full-….zip` | Полная резервная копия (1.6.0). [→](GUIDE.ru.md#full-backup) |
| `events/*.yml`, `pvp/*.yml` | Новое в 1.6.0: с чего начать. [→](GUIDE.ru.md#v160) |
| `web-token.txt` | Токен входа в веб-панель. |
| `admin-actions.log` | Журнал действий админов, заморозок и тревог по твинкам. |

<a id="config-files"></a>
### Где лежит каждый раздел

В этом справочнике настройка пишется вместе с разделом: `bank.afk-minutes` — это строка `afk-minutes` в разделе `bank`. По первому слову видно, какой открыть файл. Выключатель раздела, например `bank.enabled`, — в `config.yml`. Разделы, которых нет в таблице, тоже в `config.yml`.

| Раздел | Файл | Что это |
|---|---|---|
| `bank` | `economy/bank.yml` | Банк |
| `loans` | `economy/loans.yml` | Кредиты |
| `term-deposits` | `economy/term-deposits.yml` | Вклады |
| `treasury` | `economy/treasury.yml` | Казна сервера |
| `auto-balance` | `economy/auto-balance.yml` | Автобаланс |
| `economy-events` | `economy/economy-events.yml` | Экономические ивенты |
| `map-transfer` | `economy/map-transfer.yml` | Деньги между картами |
| `earnings` | `economy/earnings.yml` | Деньги за мобов и руду |
| `command-costs` | `economy/command-costs.yml` | Платные команды |
| `subscriptions` | `economy/subscriptions.yml` | Регулярные платежи |
| `auction` | `shops/auction.yml` | Аукцион |
| `market` | `shops/market.yml` | Биржа |
| `donation-market` | `shops/donation-market.yml` | Донатный маркет |
| `orders` | `shops/orders.yml` | Заявки |
| `sell` | `shops/sell.yml` | Продажа серверу |
| `sell-chests` | `shops/sell-chests.yml` | Сундук-скупщик и жезл |
| `signs` | `shops/signs.yml` | Таблички-магазины |
| `player-shops` | `shops/player-shops.yml` | Витрина и поиск магазинов |
| `donations` | `shops/donations.yml` | Пополнение с сайта |
| `traders` | `shops/traders-settings.yml` | Торговцы |
| `jobs` | `game/jobs.yml` | Профессии |
| `quests` | `game/quests.yml` | Задания |
| `pass` | `game/pass.yml` | Сезонный пропуск |
| `daily` | `game/daily.yml` | Награда дня |
| `playtime-rewards` | `game/playtime-rewards.yml` | Награда за время в игре |
| `boosters` | `game/boosters.yml` | Бустеры |
| `mines` | `game/mines-settings.yml` | Шахты |
| `casino` | `game/casino.yml` | Казино |
| `contracts` | `game/contracts-settings.yml` | Контракты сервера |
| `votes` | `game/votes.yml` | Награды за голоса |
| `private-blocks` | `land/private-blocks.yml` | Приваты блоками |
| `realty` | `land/realty.yml` | Недвижимость |
| `menu` | `interface/menu.yml` | Главное меню |
| `menu-items` | `interface/menu-items.yml` | Предметы-меню |
| `custom-menus` | `interface/custom-menus.yml` | Свои меню |
| `holograms` | `holograms/holograms-settings.yml` | Голограммы |
| `player-tops` | `holograms/player-tops.yml` | Топ убийств и онлайна |
| `top-statues` | `holograms/top-statues.yml` | Статуи топа |
| `top-rewards` | `holograms/top-rewards.yml` | Призы топа |
| `public-top` | `holograms/public-top.yml` | Топ на сайте |
| `cases` | `cases/cases-settings.yml` | Кейсы |
| `clan-system` | `clans/clan-system.yml` | Кланы |
| `web-panel` | `admin/web-panel.yml` | Веб-панель |
| `dupe-watch` | `admin/dupe-watch.yml` | Поиск дюпа |
| `wipe-schedule` | `admin/wipe-schedule.yml` | Вайп денег по расписанию |
| `join-message` | `admin/join-message.yml` | Приветствие |
| `commands` | `admin/commands.yml` | Названия команд |

<a id="basics"></a>
## Основное: язык, кто хранит деньги, карты, база данных

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `config-version` | `1` | Версия файла. Не менять. |
| `language` | `en` | Язык сообщений: `en ru uk de es fr pl pt tr zh`. |
| `use-player-language` | `true` | Каждый игрок видит сообщения на языке своего клиента Minecraft; консоль — на `language`. |
| `startup-banner` | `true` | Логотип IB Economy в консоли при запуске: версия, хранилище, валюты, функции. `false` — одна короткая строка. |
| `economy-provider` | `ibeconomy` | Кто хранит деньги. `ibeconomy` — этот плагин (рекомендуется), он регистрируется в Vault и берёт себе `/balance /pay /baltop`. Имя плагина (`CMI`, `Essentials`, `XConomy`...) — основную валюту хранит он, а IB Economy через Vault добавляет свои валюты и функции. `auto` — другой плагин экономики, если найден. |
| `external-mode.disable-own-balance-commands` | `true` | Когда деньги хранит другой плагин, наши `/balance /pay /baltop /paytoggle /eco` не регистрируются, чтобы не мешать его командам. |
| `world-groups` | `{}` | Карты. Миры одной группы делят баланс: `survival_group: [survival, survival_nether, survival_the_end]`. Миры, которых нет в списке, — группа `default`. Не переименовывайте группу, на которой уже есть деньги. |
| `group-names` | `{}` | Названия карт для игроков: `survival_group: "Выживание"` или по языкам (`en: "Anarchy"`, `ru: "Анархия"`). |
| `no-income-maps` | `[hub]` | на этих картах деньги по картам не заработать: `/sell` и sell all, таблички продажи, торговцы без своей карты, мобы и руда, обмен в доллары, кредит, обналичивание чеков, промокоды на доллары, банк и срочные вклады. Рубины (общая валюта) не ограничиваются. `[]` — без ограничения. [Хаб и закрытые карты](GUIDE.ru.md#map-limits) |
| `storage.type` | `sqlite` | `sqlite` — файл `data.db`, ничего настраивать не надо. `mysql` — MySQL/MariaDB (нужно для сети серверов). |
| `storage.mysql.host / port / database / user / password` | `localhost / 3306 / minecraft / root / ""` | Подключение к MySQL. |
| `storage.mysql.parameters` | `useSSL=false&characterEncoding=utf8` | Дополнительные параметры подключения. |
| `storage.mysql.pool-size` | `4` | Сколько соединений держать открытыми. |
| `storage.table-prefix` | `ibeco_` | Префикс таблиц плагина. |
| `storage.autosave-seconds` | `5` | Как часто изменённые балансы пишутся в базу. При выключении сервера пишется всё. |
| `storage.offline-cache-minutes` | `5` | Сколько минут балансы офлайн-игроков держатся в памяти после использования. |
| `history.enabled` | `true` | Записывать каждую операцию (кто, сколько, где, за что) для `/history` и `/eco history`. |
| `history.keep-days` | `90` | Сколько дней хранить историю. |
| `format.thousands-separator` | `" "` | Разделитель тысяч: `1 500`. |
| `format.decimal-separator` | `"."` | Десятичный разделитель: `1 500.50`. |

**Сеть серверов** (`network`). Один сервер — оставьте `enabled: false` и ничего не трогайте. Несколько серверов за BungeeCord/Velocity с общими деньгами: на каждом `storage.type: mysql` с одной базой, `network.enabled: true`, своё `server-name`, одинаковые `currencies/` и `world-groups`. Нужен перезапуск. По шагам, с готовыми примерами на три сервера: [гайд по сети](NETWORK.ru.md).

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `network.enabled` | `false` | Включить режим сети. |
| `network.server-name` | `""` | Уникальное имя этого сервера (`survival`, `skyblock`). |
| `network.sync` | `database` | Как серверы узнают об изменениях: `database` (таблица `ibeco_sync`, ничего ставить не надо, задержка около `poll-millis`) или `redis` (мгновенно, нужен Redis). |
| `network.poll-millis` | `500` | Как часто проверять базу в режиме `database`. |
| `network.run-global-tasks` | `true` | Налоги, лотерея, вклады и другие общие задачи. Оставьте `true` везде: один сервер выбирается сам, а если он выключится, его заменит другой. `false` — этот сервер никогда их не делает. |
| `network.redis.host / port / username / password / channel` | `localhost / 6379 / "" / "" / ibeconomy` | Подключение к Redis; `username` — только для Redis 6+ с ACL. |

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `hooks.vault` | `true` | Регистрироваться в Vault (основная валюта). |
| `hooks.vault-unlocked` | `true` | Регистрироваться в VaultUnlocked (все валюты). |
| `hooks.route-transfers-to-sender-group` | `true` | Когда магазин или рынок переводит деньги от игрока игроку через Vault, получатель получает их на карте отправителя. |

<a id="transfers-top-rewards"></a>
## Переводы, топ, награды

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `pay.offline-income-message` | `true` | При входе сказать, сколько денег пришло, пока игрока не было. |
| `pay.confirm-above` | `10000` | Переводы от этой суммы требуют подтверждения в меню. `0` — никогда. |
| `pay.requests` | `true` | `/payrequest` — попросить у игрока деньги (кнопки «Оплатить» / «Отказать»). |
| `pay.min-playtime-minutes` | `60` | Отдавать деньги (`/pay`, банкноты, общие счета) можно только после стольких минут игры. Защита от свежих твинков. `0` — без ограничения. `ibeconomy.bypass.playtime` снимает ограничение. |
| `top.size` | `100` | Сколько игроков хранит топ. |
| `top.refresh-seconds` | `60` | Как часто пересчитывается топ. |
| `top.menu` | `true` | `/baltop` открывает меню с головами; `false` — текст в чат. |

**Награда за онлайн** (`playtime-rewards`): деньги каждые N минут активной игры; время в AFK не считается.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `enabled` | `true` | Вкл/выкл. |
| `interval-minutes` | `30` | Как часто выдаётся награда. |
| `disabled-maps` | `[hub]` | Карты, где время не считается. |
| `afk-minutes` | `5` | Кто ничего не делал дольше — в AFK. |
| `mode` | `best` | `best` — только самая большая награда, на которую есть право; `all` — все подходящие. |
| `rewards.<имя>.permission` | `""` / `ibeconomy.reward.vip` | Кто получает награду. Пусто — все. Можно любое имя права. |
| `rewards.<имя>.currency` | `""` | Валюта награды. |
| `rewards.<имя>.amount` | `50` / `100` | Сумма. |
| `rewards.<имя>.commands` | `[]` | Команды консоли при выдаче, `%player%` — ник. |
| `rewards.<имя>.maps` | `[]` | Только на этих картах (пусто — везде). Так карты платят разные суммы. |

<a id="banknotes-bank-exchange"></a>
## Банкноты, банк, обмен

**Банкноты** — `/withdraw <сумма> [валюта]` превращает деньги в предмет; правый клик обналичивает. Каждая банкнота срабатывает один раз, дубликат — нет.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `banknotes.enabled` | `true` | Вкл/выкл. |
| `banknotes.material` | `PAPER` | Предмет банкноты. |
| `banknotes.minimum` | `1` | Минимальная банкнота. |
| `banknotes.same-map-only` | `true` | Обналичивается только на карте, где выписана, — деньги анархии не попадут на выживание. |
| `banknotes.personal` | `true` | `/withdraw <сумма> [валюта] <игрок>` — обналичить может только этот игрок (`ibeconomy.banknote.personal`). |

**Банк** — `/bank`: вклад с процентами. Деньги в банке не тратятся магазинами и `/pay`.

Файлы: `economy/bank.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `bank.enabled` | `true` | Вкл/выкл. |
| `bank.currency` | `""` | Валюта банка. |
| `bank.interest-interval-minutes` | `60` | Как часто начисляются проценты. |
| `bank.interest-only-online` | `true` | Проценты только тем, кто в игре. |
| `bank.afk-minutes` | `5` | AFK-игроки процентов не получают. `0` — получают все. |
| `bank.levels.<n>.capacity` | `10000 / 50000 / 250000` | Сколько вмещает уровень. |
| `bank.levels.<n>.interest-percent` | `0.2 / 0.3 / 0.4` | Процент за одно начисление. |
| `bank.levels.<n>.max-interest` | `20 / 150 / 400` | Максимум одного начисления (`0` — без предела). |
| `bank.levels.<n>.upgrade-cost` | `0 / 5000 / 25000` | Цена уровня (`/bank upgrade`). Новые уровни добавляются так же. |

**Обмен** — `/exchange <из> <в> <сумма>`.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `exchange.enabled` | `true` | Вкл/выкл. |
| `exchange.fee-percent` | `0` | Комиссия в процентах (в казну). |
| `exchange.rates` | `rubies-dollars: 100` | `a-b: N` значит 1 a = N b. Работают только указанные направления. Не разрешайте обмен в обе стороны между валютой «по картам» и общей, иначе через неё деньги уйдут между картами. |
| `exchange.credit-maps` | `[]` | Карты для кнопок при обмене в хабе (`no-income-maps`): `/exchange` там спрашивает в чате, на какую карту зачислить доллары, как `/daily`; можно и сразу `/exchange rubies dollars 5 virus`. `[]` — все карты, кроме `no-income-maps`. |

<a id="service"></a>
## Discord, резервные копии, меню админа, общие счета, защита, веб-панель

Файлы: `admin/web-panel.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `discord.enabled` | `false` | Уведомления в канал Discord через webhook. |
| `discord.webhook-url` | `""` | Настройки канала → Интеграции → Вебхуки → скопировать URL. |
| `discord.large-transfer` | `10000` | Сообщать о переводах от этой суммы. |
| `discord.admin-actions` | `true` | Сообщать о выдаче/снятии/установке админом, вайпах, импорте. |
| `discord.donations` | `true` | Сообщать о пополнениях доната. |
| `backups.every-hours` | `24` | Автокопия балансов каждые N часов (`0` — только вручную, `/ibe backup`). |
| `backups.keep` | `7` | Сколько последних копий хранить. Восстановить: `/ibe restore <файл>`. |
| `backups.full` | `true` | полная копия вместе с балансами (1.6.0). [→](GUIDE.ru.md#full-backup) |
| `backups.full-keep` | `5` | сколько таких хранить |
| `backups.history-days` | `30` | за сколько дней брать историю операций, 0 — всю |
| `backups.files-in-mysql` | `true` | держать копию файлов плагина в самой базе MySQL (1.6.0). [→](GUIDE.ru.md#mysql-files) |
| `admin-menu.step` | `100` | `/ibe players`: сумма одного клика; Shift — ×10. |
| `shared-accounts.enabled` | `true` | `/account` — счёт клана, города или команды; участники кладут и снимают. |
| `shared-accounts.max-per-player` | `3` | Сколько счетов может создать один игрок. |
| `protection.enabled` | `true` | Следит за игроками, которые слишком быстро получают много денег, и предупреждает админов (`ibeconomy.protection.alerts`) и Discord. |
| `protection.window-minutes` | `10` | Окно проверки в минутах. |
| `protection.freeze` | `false` | `true` — сразу замораживать такого игрока (без переводов, банкнот, обмена и снятия из банка) до `/ibe unfreeze <игрок>`. |
| `protection.limits.<валюта>` | `dollars: 100000`, `rubies: 1000` | Порог за окно. Валюты без строки не проверяются. |
| `web-panel.enabled` | `false` | Веб-страница для админа (только просмотр): итоги, топ, поиск игрока, история, статистика. |
| `web-panel.bind` | `0.0.0.0` | `127.0.0.1` — только эта машина (через SSH-туннель). |
| `web-panel.port` | `8765` | Порт; откройте его у хостинга. |
| `web-panel.token` | `""` | Токен входа; пусто — создаётся в `web-token.txt`. Для доступа из интернета поставьте HTTPS перед панелью. |

<a id="treasury-and-taxes"></a>
## Казна и налоги

**Казна** — налоги, комиссии и потери не исчезают, а идут сюда; из неё можно платить призы и кредиты. `/treasury` — посмотреть; админы: `give`, `take`, `add`.

Файлы: `economy/treasury.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `treasury.enabled` | `true` | Вкл/выкл. |
| `treasury.command` / `aliases` | `treasury` / `[]` | Команда и синонимы. |
| `treasury.collect.<источник>` | `true` | Что идёт в казну: `pay-tax`, `exchange-fee`, `wealth-tax`, `inactive-tax`, `loans`, `lottery`, `bounty`, `coinflip`, `casino`, `death`, `shop`, `subscriptions`, `map-transfer`, `realty`, `income-tax`, `insurance`, `private-blocks`. `false` — эти деньги просто уходят из экономики. |

**Налог на богатство** — каждые `interval-hours` берётся процент с суммы выше `threshold`. Пример: порог 1 000 000, 0.5%, баланс 3 000 000 → налог 10 000.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `wealth-tax.enabled` | `false` | Вкл/выкл. |
| `wealth-tax.interval-hours` | `24` | Как часто. |
| `wealth-tax.threshold` | `1000000` | Деньги ниже порога не облагаются. |
| `wealth-tax.percent` | `0.5` | Процент с части выше порога. |
| `wealth-tax.currencies` / `maps` | `[]` | Только эти валюты / карты (пусто — все). |
| `wealth-tax.exempt-players` | `[]` | Ники, с которых налог не берётся (и право `ibeconomy.tax.exempt`). |

**Налог на неактивных** — кто не заходил `after-days` дней, теряет процент каждые `interval-hours`; их деньги возвращаются в экономику.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `inactive-tax.enabled` | `false` | Вкл/выкл. |
| `inactive-tax.after-days` | `60` | Дней без входа. |
| `inactive-tax.interval-hours` | `24` | Как часто. |
| `inactive-tax.percent` | `5` | Процент от баланса. |
| `inactive-tax.min-balance` | `1000` | Ниже этого не снимается. |
| `inactive-tax.currencies` / `maps` | `[]` | Только эти (пусто — все). |

<a id="loans-deposits-undo-stats"></a>
## Кредиты, вклады, отмена операций, статистика

**Кредит у сервера** — `/loan take <сумма>`, `/loan repay [сумма|all]`.

Файлы: `economy/loans.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `loans.enabled` | `true` | Вкл/выкл. |
| `loans.command` / `aliases` | `loan` / `[credit]` | Команда. |
| `loans.currency` | `""` | Валюта. |
| `loans.min-amount` / `max-amount` | `100` / `5000` | Размер кредита. |
| `loans.max-by-bank-level.<уровень>` | `2: 10000`, `3: 25000` | Больше кредит при высоком уровне банка. |
| `loans.interest-percent` | `10` | Долг = сумма + этот процент. |
| `loans.term-days` | `7` | Дней на возврат. |
| `loans.min-playtime-hours` | `5` | Сколько часов игры нужно для кредита. |
| `loans.from-treasury` | `false` | `true` — кредиты выдаются из казны (пустая казна — нет кредитов). |
| `loans.overdue.fine-percent` | `5` | Разовый штраф за просрочку. |
| `loans.overdue.block-transfers` | `true` | Просрочившие не могут `/pay` и выписывать банкноты. |
| `loans.overdue.auto-collect` | `true` | Долг сам списывается с кошелька. |

**Срочные вклады** — `/termdeposit open <план> <сумма>`: деньги заморожены на срок и возвращаются с процентами; `close <id>` досрочно — без процентов.

Файлы: `economy/term-deposits.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `term-deposits.enabled` | `true` | Вкл/выкл. |
| `term-deposits.command` / `aliases` | `termdeposit` / `[term]` | Команда. |
| `term-deposits.currency` | `""` | Валюта. |
| `term-deposits.max-active` | `3` | Вкладов одновременно у игрока. |
| `term-deposits.interest-from-treasury` | `false` | `true` — проценты платит казна (не хватает — без процентов). |
| `term-deposits.plans.<план>.days / percent / min / max` | `week: 7 / 3 / 1000 / 100000`, `month: 30 / 15 / 5000 / 500000` | Планы: срок, процент, минимальная и максимальная сумма. Можно добавить свои. |
| `undo.enabled` | `true` | `/eco undo <id>` отменяет операцию из `/eco history`; перевод возвращается отправителю. |
| `stats.enabled` | `true` | `/eco stats [дни]` и страница «Статистика» веб-панели: сколько денег создано и убрано. |
| `stats.keep-days` | `200` | Сколько дней хранить ежедневные снимки. |

<a id="pvp-and-games"></a>
## Потеря при смерти, награда за голову, ежедневная награда, лотерея, монетка

**Потеря при смерти** — игрок теряет часть кошелька при смерти (только на указанных картах).

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `death-loss.enabled` | `false` | Вкл/выкл. |
| `death-loss.maps` | `[anarchy]` | Где работает. |
| `death-loss.only-pvp` | `true` | Только если убил игрок. |
| `death-loss.percent` | `10` | Процент кошелька. |
| `death-loss.max` | `0` | Предел (`0` — нет). |
| `death-loss.min-balance` | `0` | Ниже этого ничего не теряется. |
| `death-loss.to` | `killer` | Куда идут деньги: `killer` (убийце), `banknote` (выпадает банкнотой), `treasury` (в казну), `none` (исчезают). |
| `death-loss.no-killer` | `banknote` | То же, если убил не игрок (`only-pvp: false`). |

Не теряют: право `ibeconomy.deathloss.exempt`; страховка может покрыть потерю.

**Награда за голову** — `/bounty set <игрок> <сумма>`; убей цель — получи награду.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `bounty.enabled` | `true` | Вкл/выкл. |
| `bounty.command` / `aliases` | `bounty` / `[hunt]` | Команда. |
| `bounty.currency` | `""` | Валюта. |
| `bounty.min` / `max` | `100` / `0` | Пределы (`0` — без максимума). |
| `bounty.fee-percent` | `5` | Комиссия при назначении (в казну). |
| `bounty.expire-days` | `7` | Невостребованные награды возвращаются назначившим. |
| `bounty.maps` | `[]` | Только на этих картах. |
| `bounty.disabled-maps` | `[hub]` | Здесь награду поставить нельзя (хаб); награда забирается на той карте, где её поставили. |
| `bounty.menu` | `true` | `/bounty list` — меню. |
| `bounty.discord` | `true` | Сообщать в Discord. |

**Ежедневная награда** — `/daily`.

Файлы: `game/daily.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `daily.enabled` | `true` | Вкл/выкл. |
| `daily.command` / `aliases` | `daily` / `[reward]` | Команда. |
| `daily.currency` | `""` | Валюта. |
| `daily.amount` | `100` | Базовая награда. |
| `daily.streak-bonus` | `50` | Прибавка за каждый день подряд. |
| `daily.max-streak` | `7` | Дальше серия не растёт. |
| `daily.cooldown-hours` | `20` | Часов между наградами. |
| `daily.reset-after-hours` | `48` | Пропустил дольше — серия сначала. |
| `daily.multipliers.<право>` | `ibeconomy.daily.vip: 1.5`, `ibeconomy.daily.premium: 2` | Множитель по праву; берётся самый большой. Можно любое имя права. |
| `daily.disabled-maps` | `[]` | Там нет `/daily`. |
| `daily.remind-on-join` | `true` | Напоминать при входе, что награда готова. |
| `daily.hub-maps` | `[hub, lobby, spawn]` | В хабе `/daily` показывает кнопки карт — игрок выбирает, куда получить. |
| `daily.reward-maps` | `[]` | Карты, куда можно получить награду (пусто — все). `/daily <карта>` — сразу туда. |
| `daily.choose-map` | `true` | `false` — «здесь недоступно» вместо кнопок. |

**Лотерея** — `/lottery buy [кол-во]`.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `lottery.enabled` | `true` | Вкл/выкл. |
| `lottery.command` / `aliases` | `lottery` / `[lotto]` | Команда. |
| `lottery.currency` | `""` | Валюта. |
| `lottery.ticket-price` | `100` | Цена билета. |
| `lottery.max-tickets` | `10` | Билетов на игрока за розыгрыш. |
| `lottery.draw-every-hours` | `24` | Как часто розыгрыш. |
| `lottery.treasury-percent` | `10` | Доля банка в казну. |
| `lottery.min-players` | `2` | Меньше игроков — банк переносится. |
| `lottery.broadcast` / `discord` | `true` | Объявлять победителя. |

**Монетка** — в 1.3.3 переехала в [казино](#casino) (`casino.coinflip`); старый раздел `coinflip:` переносится сам.

<a id="selling-and-shops"></a>
## Продажа, донат-магазин, подписки, монеты, кланы

**Продажа серверу** — `/sell hand|all|<предмет>`, `/worth [предмет]`. Цены — в `shops/prices.yml`.

Файлы: `shops/sell.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `sell.enabled` | `true` | Вкл/выкл (цены всё равно работают для табличек `[SellAll]`). |
| `sell.command` / `aliases` | `sell` / `[]` | Команда. |
| `sell.worth-command` | `worth` | Имя команды цен (пусто — нет). |
| `sell.currency` | `""` | Валюта. |
| `sell.daily-limit` | `50000` | Сколько денег игрок может заработать продажей за день (`0` — без лимита). |
| `sell.plain-items-only` | `true` | Предметы с названием или чарами не покупаются. |
| `sell.damaged-items` | `scaled` | 1.4.8: поношенные инструменты и броня: `scaled` — цена × оставшаяся прочность, `full` — полная цена, `none` — не покупаются. |
| `sell.disabled-maps` | `[]` | Там продажа выключена. |
| `sell.floating.enabled` | `false` | Плавающие цены: много продаж снижают цену. |
| `sell.floating.step` | `640` | Каждые столько проданных предметов... |
| `sell.floating.drop-percent` | `5` | ...цена падает на этот процент... |
| `sell.floating.min-percent` | `30` | ...но не ниже этого процента от базовой. |
| `sell.floating.recover-percent-per-hour` | `10` | Цены восстанавливаются каждый час. |

**Донат-магазин** — `/donateshop`, меню из `shops/shop.yml`, запускает команды консоли.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `donation-shop.enabled` | `true` | Вкл/выкл. |
| `donation-shop.command` / `aliases` | `donateshop` / `[dshop]` | Команда. |
| `donation-shop.currency` | `rubies` | Валюта товаров по умолчанию. |
| `donation-shop.disabled-maps` | `[hub]` | Карты, где `shops.default` не открывается (свой раздел карты, `shops.hub`, работает). |

**Подписки** — регулярные платежи: налог на приват, плата за VIP, что угодно. `/subscriptions` — что и когда спишется.

Файлы: `economy/subscriptions.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `subscriptions.enabled` | `false` | Вкл/выкл. |
| `subscriptions.command` / `aliases` | `subscriptions` / `[subs]` | Команда. |
| `list.<id>.enabled` | `true` / `false` | 1.4.4: `false` — платёж выключен (примеры выключены). |
| `list.<id>.name` | `"{t:sub-name-vip}"` | Название для игроков. `{t:ключ}` — текст из lang на языке игрока (`{t:sub-name-privat-tax}` — «Налог на приват»). |
| `list.<id>.permission` | `group.vip` | Кто платит (игроки с этим правом). Пусто — все. |
| `list.<id>.currency` | `""` | Валюта. |
| `list.<id>.amount` | `1000` | Фиксированная сумма. |
| `list.<id>.unit-placeholder` | `""` / `%ibeco_privat_count%` | Число из плейсхолдера: `%ibeco_privat_count%` — блоки-приваты игрока (без PlaceholderAPI), или из PlaceholderAPI (`%griefprevention_claims%`). |
| `list.<id>.per-unit` | `0` / `50` | ...каждая единица стоит столько. |
| `list.<id>.every-days` | `30` | Как часто. |
| `list.<id>.to` | `treasury` | `treasury` или `none`. |
| `list.<id>.retry-hours` | `24` | Не хватило денег — повтор через столько часов. |
| `list.<id>.maps` | `[]` | 1.4.3: с баланса какой карты списывать (например `[survival]` — где приваты), где бы игрок ни был. Пусто — с карты, где игрок сейчас, но не в хабе (`no-income-maps`): там ничего не списывается и не пишет «не оплачено», платёж ждёт, пока игрок зайдёт на карту. |
| `list.<id>.on-success` / `on-fail` | `[]` / команды | Команды консоли после оплаты / когда заплатить нечем (например, снять ранг). |

**Монеты** — `/coins withdraw <сумма>` выдаёт монеты-предметы, `/coins deposit [hand|all]` принимает обратно. Сервер считает выданные монеты, поэтому дубли не принимаются.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `coins.enabled` | `true` | Вкл/выкл. |
| `coins.command` / `aliases` | `coins` / `[coin]` | Команда. |
| `coins.currency` | `""` | Валюта. |
| `coins.name` | `"&6Монета %value%"` | Название предмета. |
| `coins.same-map-only` | `true` | Сдать можно только на карте, где взяли. |
| `coins.right-click-deposit` | `true` | Правый клик по монете — сдать. |
| `coins.denominations.<номинал>` | `1: GOLD_NUGGET`, `10: GOLD_INGOT`, `100: GOLD_BLOCK` | Номинал → предмет. |

**Банк клана** — `/clanbank`, работает с любым плагином кланов через PlaceholderAPI.

Файлы: `clans/clan-system.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `clan-system.enabled / provider / other-plugins / command / aliases / chat-command / admin-command / ally-command` | `true / auto / [SimpleClans, …] / clan / [clans] / cc / clanadmin / ac` | Свои кланы: вкл/выкл, свои или из другого плагина (`auto`, `own`, `other`), список чужих плагинов кланов, команды. Все остальные настройки кланов — в `clans/clans.yml`. [→](GUIDE.ru.md#clan-system) |
| `clan-system.base / tasks / boosters / salaries / alliances / wars / points: enabled` | `true` | Выключатели частей кланов: база, задания, усилители, зарплаты, союзы, войны, точки захвата. [→](GUIDE.ru.md#clan-153) |
| `clans/clans.yml`: `create`, `disabled-maps`, `rejoin-hours`, `novice-days`, `invite-hours`, `roles`, `levels`, `xp`, `bank`, `vault`, `home`, `chat`, `friendly-fire`, `tag`, `tag-styles`, `rubies`, `wipe`, `inactive`, `base`, `tasks`, `boosters`, `salaries`, `alliances`, `wars`, `points`, `fame` | | Каждая настройка объяснена в самом файле. [→](GUIDE.ru.md#clan-system) |
| `clans.enabled` | `true` | Вкл/выкл. |
| `clans.command` / `aliases` | `clanbank` / `[cbank]` | Команда. |
| `clans.currency` | `""` | Валюта. |
| `clans.clan-placeholder` | `%simpleclans_clan_tag%` | Даёт название клана (Towny: `%townyadvanced_town%`). |
| `clans.leader-placeholder` | `%simpleclans_is_leader%` | Лидер ли игрок (Towny: `%townyadvanced_is_mayor%`). |
| `clans.leader-values` | `["yes", "true"]` | Значения, которые значат «лидер». Снимать могут только лидеры. |
| `clans.show-in-top` | `false` | Банки кланов в топе. |
| `clans.tax.enabled / amount / every-days` | `false / 100 / 7` | Участники регулярно платят в банк клана. |

<a id="bot-notifications-trade"></a>
## Discord-бот, уведомления, лимиты, донат, меню перевода, обмен вещами

Файлы: `shops/donations.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `discord-bot.enabled` | `false` | `!balance [игрок]` и `!top [валюта]` в Discord (нужен DiscordSRV; аккаунт привязывается `/discord link`). |
| `discord-bot.prefix` | `!` | Префикс команд. |
| `discord-bot.channels` | `[]` | id каналов, где бот отвечает (пусто — везде). |
| `discord-bot.top-map` | `default` | Какие карты показывает `!top`: одна, список или `all`. |
| `discord-bot.top-size` | `10` | Мест в `!top`. |
| `discord-bot.commands.balance / top` | `balance / top` | Названия команд бота. |
| `notifications.enabled` | `true` | «+500$» над хотбаром и звук, когда приходят деньги. |
| `notifications.actionbar` | `true` | Показывать над хотбаром. |
| `notifications.sound` | `entity.experience_orb.pickup` | Звук (пусто — без звука). |
| `notifications.volume` / `pitch` | `0.6` / `1.4` | Громкость и высота звука. |
| `notifications.income-only` | `true` | Только входящие деньги. |
| `notifications.min-amount` | `0` | Меньшие суммы без уведомления. |
| `notifications.types` | `[]` | Только эти типы операций (пусто — все). |
| `pay-limit.enabled` | `true` | Дневной лимит `/pay` (против продажи игровых денег). |
| `pay-limit.limits.<валюта>` | `dollars: 100000`, `rubies: 500` | Лимит в день. Без лимита: `ibeconomy.bypass.paylimit`. |
| `donations.enabled` | `true` | `ibtopup <игрок> <сумма> <id-платежа>` для донат-магазинов (Tebex, EasyDonate). Один id платежа не выдаётся дважды. |
| `donations.command` / `aliases` | `ibtopup` / `[ibdonate]` | Команда. |
| `donations.console-only` | `true` | Запускать может только консоль/RCON; `false` — ещё игроки с `ibeconomy.topup`. |
| `donations.currency` | `rubies` | Донат-валюта. |
| `donations.broadcast` | `false` | Объявлять пополнения в чат. |
| `donations.bonus` | `{}` | Бонус к пополнению: `1000: 10` — от 1000 +10%. |
| `pay-menu.enabled` | `true` | `/pay` без аргументов открывает меню голов игроков → сумма → подтверждение. |
| `pay-menu.amounts` | `[10, 100, 1000, 10000, 100000]` | Кнопки сумм; «Другая сумма» вводится в чат. |
| `pay-menu.all-currencies` | `true` | Кнопка смены валюты. |
| `pay-menu.hide-vanished` | `true` | Не показывать админов в ванише. |
| `trade.enabled` | `true` | `/trade <игрок>` — безопасное окно для вещей и денег; подтверждают оба. |
| `trade.command` / `aliases` | `trade` / `[ibtrade]` | Команда. |
| `trade.max-distance` | `32` | Как близко должны стоять игроки (`0` — где угодно на той же карте). |
| `trade.same-map` | `true` | Обмен только на одной карте: вещи и деньги не уйдут с одной карты на другую, даже при `max-distance: 0`. |
| `trade.currency` | `""` | Валюта. |
| `trade.money-buttons` | `[100, 1000, 10000]` | Кнопки «+сумма». |

<a id="signs-holograms-greeting"></a>
## Таблички, голограммы, публичный топ, приветствие, обновления

**Таблички.** Строка 1 — тег. `[Buy]` — купить у сервера, `[Sell]` — продать серверу (создают админы). `[Trade]` на сундуке — магазин игрока. `[SellAll]` — продаёт весь инвентарь по ценам `shops/prices.yml`. Строка 2 — количество, строка 3 — предмет (`hand` — предмет в руке), строка 4 — цена (`100`, `100 rubies`, для `[Trade]` `B 100 : S 60`).

Файлы: `shops/signs.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `signs.enabled` | `true` | Вкл/выкл. |
| `signs.currency` | `""` | Валюта по умолчанию. |
| `signs.tags.buy / sell / trade / sellall` | `[Buy] / [Sell] / [Trade] / [SellAll]` | Теги в первой строке. |
| `signs.colors.*` | `&1` | Цвет тега. |

**Голограммы** — встроенные (TextDisplay, 1.19.4+). `/ibholo create [имя] <шаблон> [аргумент]`, `templates`, `set`, `text`, `move`, `delete`, `list`, `refresh`. Шаблоны, тексты, цвета и анимации — в `holograms/holograms-templates.yml` (в файле расписан каждый параметр); поставленные голограммы — в `holograms/holograms.yml`.

Файлы: `holograms/holograms-settings.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `holograms.enabled` | `true` | Вкл/выкл. |
| `holograms.command` / `aliases` | `ibholo` / `[ibhologram]` | Команда. |
| `holograms.size` | `10` | Сколько мест в новом топе (`/ibholo set <имя> size` меняет у одной). |
| `holograms.animations` | `true` | Анимации всех голограмм (у одной: `/ibholo set <имя> animation on/off`). |
| `holograms.animation-ticks` | `2` | Скорость кадров: `2` — 10 кадров в секунду, больше — медленнее. |
| `holograms.clicks` | `true` | Клики по голограммам и кнопкам. |
| `holograms.click-cooldown-ms` | `600` | Пауза между кликами одного игрока. |
| `holograms.view-distance` | `48` | С какого расстояния голограмма обновляется и личная голограмма показывается. |
| `holograms.height` | `1.2` | На сколько блоков выше ног ставится новая голограмма. |
| `holograms.separator` | `"&8&m       …"` | Линия `{line}` в шаблонах. |
| `holograms.earn-types` | `[DEPOSIT, REWARD, SELL, ...]` | Какие операции считаются заработком для `week` и `day`. Добавьте `PAY_IN`, чтобы считать и переводы. |
| `holograms/holograms-templates.yml`: `background-mode` · `line-spacing` | `block` · `0.1` | 1.4.1: `block` — один фон под текстом, `lines` — полоса на каждую строку, `none` — без фона; расстояние между полосами в долях строки. `padding-top`/`padding-bottom` можно дробно (0.5). У одной голограммы: `/ibholo set <имя> background-mode|line-spacing|padding-top <значение>`. [Свои голограммы](GUIDE.ru.md#holograms). |

**Публичный топ** — веб-страница для игроков: топ за всё время, неделю и день. Без входа.

Файлы: `holograms/public-top.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `public-top.enabled` | `true` | Вкл/выкл. |
| `public-top.bind` / `port` | `0.0.0.0` / `8156` | Адрес и порт. |
| `public-top.title` | `""` | Заголовок страницы (пусто — стандартный из `lang/`). |
| `public-top.language` | `""` | Язык страницы (пусто — `language`). |
| `public-top.size` | `25` | Сколько мест показывать. |
| `public-top.currencies` / `maps` | `[]` | Какие (пусто — все). |
| `public-top.head-url` | `https://mc-heads.net/avatar/{name}/32` | Картинки голов (пусто — без них). |
| `public-top.head-source` | `skin` | `skin` — головы по скину игрока на сервере (CMI, SkinsRestorer, работает и в оффлайн-режиме, страница сама отдаёт `/head/<uuid>.png`); `url` — только `head-url`, как раньше. 1.4.5. |
| `public-top.accent-color` | `#f2c14e` | Основной цвет страницы. |
| `public-top.refresh-seconds` / `cache-seconds` | `60` / `60` | Как часто обновляются данные. |

**Приветствие при входе** — голова из блоков и деньги на каждой карте, банк, место в топе, кредит, награда дня и кнопки. Проверить: `/ibe welcome [игрок]`.

Файлы: `admin/join-message.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `join-message.enabled` | `true` | Вкл/выкл. |
| `join-message.delay-ticks` | `20` | Задержка после входа (20 тиков = 1 с). |
| `join-message.wait-for-login` | `true` | С AuthMe — показать после `/login`. |
| `join-message.cmi-hint` | `true` | Подсказка в консоли, если CMI тоже приветствует игроков. |
| `join-message.head.enabled` / `url` | `true` / `mc-heads.net/avatar/{name}/8` | Голова 8×8. |
| `join-message.head.wait-seconds` | `5` | Сколько секунд ждать скин игрока перед приветствием (плагины скинов ставят его через 1–3 с после входа). 1.4.5. |
| `join-message.maps` | `[]` | Какие карты показывать (пусто — все). |
| `join-message.hide-maps` | `[hub, lobby, spawn]` | Никогда не показывать. |
| `join-message.chat-width` | `320` | Ширина чата в пикселях: длинная строка приветствия переносится и остаётся справа от головы. |
| `join-message.hide-empty-maps` | `false` | Пропускать карты, где ничего нет. |
| `join-message.show.balances / bank / top / loan / daily / buttons` | `true` | Какие строки показывать. |
| `join-message.buttons.bank / daily / history` | `/bank`, `/daily`, `/history` | Команды кнопок (пусто — без кнопки). |
| `join-message.extra-lines` | `[]` | Свои строки (цвета и плейсхолдеры работают). |

**Проверка обновлений** — ищет новую версию и сообщает админам (`ibeconomy.update.notify`). Ничего не ставится само. `/ibe update` — проверить сейчас.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `update-check.enabled` | `true` | Вкл/выкл. |
| `update-check.notify-admins` | `true` | Сообщать админам при входе. |
| `update-check.interval-seconds` | `3600` | Как часто (не меньше 60). |
| `update-check.source` | `auto` | `auto` — Spigot, потом GitHub; `spigot`; `github`. |
| `update-check.github-fallback` | `true` | Спрашивать GitHub, если Spigot не отвечает. |
| `update-check.spigot-resource-id` | `141083` | Страница плагина на Spigot. |
| `metrics` | `true` | Анонимная статистика [bStats](https://bstats.org): сколько серверов, онлайн, версии, страна. С 1.5.4 ещё: какими функциями пользовались за неделю, что выключено и включено, язык, сколько карт и валют, тип хранилища, соседние плагины, сколько всего игроков, кланов, голограмм, торговцев и операций. Только числа и названия функций: без IP, ников, названий сервера, карт и валют, без сумм денег. Выключить: `false` здесь или `enabled: false` в `plugins/bStats/config.yml`. |

<a id="command-names"></a>
## Названия команд

`commands` переименовывает основные команды. У каждой есть `enabled`, `name`, `aliases`; `enabled: false` — команда не регистрируется. Нужен перезапуск.

Файлы: `economy/bank.yml`

| Команда | Имя по умолчанию | Синонимы по умолчанию |
|---|---|---|
| `balance` | `balance` | `bal, money` |
| `pay` | `pay` | — |
| `baltop` | `baltop` | `balancetop, moneytop` |
| `paytoggle` | `paytoggle` | `togglepay` |
| `eco` | `eco` | `economy` |
| `main` | `ibeconomy` | `ibe, ibeco` |
| `withdraw` | `withdraw` | `banknote` |
| `bank` | `bank` | — |
| `exchange` | `exchange` | `convert` |
| `payrequest` | `payrequest` | `requestmoney` |
| `history` | `history` | `transactions` |
| `account` | `account` | `sharedaccount` |

`commands.override-other-plugins: true` — забрать эти имена, даже если их зарегистрировал CMI или EssentialsX. У остальных функций `command` и `aliases` лежат в их разделах.

<a id="seasons-maps-realty"></a>
## Сезоны, деньги между картами, продажа регионов

Файлы: `economy/map-transfer.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `seasons.enabled` | `true` | Перед вайпом карты (`/ibe reset`) топ карты сохраняется как сезон; `/halloffame <карта> [n]`. |
| `seasons.command` / `aliases` | `halloffame` / `[hof, seasons]` | Команда. |
| `seasons.keep-top` | `10` | Сколько мест сохранять. |
| `seasons.backup-before-wipe` | `true` | Полная копия балансов перед каждым вайпом. |
| `map-transfer.enabled` | `true` | `/mapmoney <куда> <сумма>` — перенести свои деньги на другую карту с комиссией. |
| `map-transfer.command` / `aliases` | `mapmoney` / `[movemoney]` | Команда. |
| `map-transfer.currency` | `""` | Валюта. |
| `map-transfer.no-return` | `true` | После Анархия → Выживание уже никогда Выживание → Анархия (без «пинг-понга»). |
| `map-transfer.once` | `false` | Каждый маршрут — только один раз. |
| `map-transfer.min` | `100` | Минимальная сумма. |
| `map-transfer.daily-limit` | `0` | В день (`0` — без лимита). |
| `map-transfer.routes` | `[]` | Разрешённые маршруты: `- {from: anarchy, to: survival, fee-percent: 30}`; `*` — любая карта. Нет маршрута — нельзя. |

**Продажа регионов** (нужен WorldGuard 7). Создайте регион (`/rg define house1`), затем `/realty add house1 sale 50000` или `rent 5000 7`.

Файлы: `land/realty.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `realty.enabled` | `true` | Вкл/выкл. |
| `realty.command` / `aliases` | `realty` / `[estate, houses]` | Команда. |
| `realty.currency` | `""` | Валюта по умолчанию. |
| `realty.max-owned` | `3` | Регионов на игрока (`0` — без лимита; `ibeconomy.realty.unlimited`). |
| `realty.sell-back-percent` | `50` | `/realty sell` возвращает этот процент. |
| `realty.warn-hours` | `24` | Напоминание до конца аренды. |
| `realty.confirm-menu` | `true` | Подтверждать покупку в меню. |
| `realty.label.enabled` | `true` | Надписи «Продаётся» на гранях домов. |
| `realty.label.new-houses` | `true` | Ставить ли новым домам. |
| `realty.label.sides` | `[north, south, east, west]` | На каких сторонах. |
| `realty.label.height` | `1.2` | Высота низа надписи над землёй, в блоках. |
| `realty.label.template` | `house` | Шаблон из `holograms-templates.yml`. |
| `realty.cleanup.command-days` | `180` | `/realty cleanup` без дней. |
| `realty.cleanup.min-days` | `180` | Меньше нельзя (полгода). |
| `realty.cleanup.refund-percent` | `75` | 1.4.4: сколько % цены вернуть владельцу, когда дом снят за неактивность (`0` — ничего). |
| `realty.cleanup.auto` | `false` | 1.4.4: раз в сутки снимать дома тех, кто не заходил `auto-days` дней. |
| `realty.cleanup.auto-days` | `365` | Срок автоочистки (год). [Как это работает](GUIDE.ru.md#realty-cleanup). |

<a id="earnings-and-mines"></a>
## Заработок и шахты

**Заработок** — деньги за мобов и руду, начисляются раз в минуту.

Файлы: `economy/earnings.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `earnings.enabled` | `true` | Вкл/выкл. |
| `earnings.currency` | `""` | Валюта. |
| `earnings.maps` / `disabled-maps` | `[]` / `[survival]` | Где платит / где никогда. |
| `earnings.ores-only-in-mines` | `false` | Руда платит только в шахтах. |
| `earnings.action-bar` | `true` | Показывать «+сумма». |
| `earnings.vip-bonus-percent` | `0` | Прибавка для `ibeconomy.earn.vip`. |
| `earnings.chunk-kill-limit` | `30` | Сколько мобов платят в одном чанке за окно — мобофермы перестают платить. `0` — без лимита. |
| `earnings.chunk-window-minutes` | `10` | Окно в минутах. |
| `earnings.anti-abuse.no-spawner-mobs` | `true` | Мобы из спавнеров, яиц, размножения, големы, делёные слизни не платят. |
| `earnings.anti-abuse.no-placed-blocks` | `true` | Блоки, поставленные игроками, не платят. |
| `earnings.anti-abuse.no-silk-touch` | `true` | Шёлковое касание не платит. |
| `earnings.anti-abuse.hourly-cap` | `2000` | Максимум заработка в час (`0` — без предела). |
| `earnings.mobs.<МОБ>` | `ZOMBIE: 2`, `ENDERMAN: 5`... | Деньги за моба. |
| `earnings.ores.<БЛОК>` | `DIAMOND_ORE: 15`... | Деньги за руду. |

**Шахты** — зоны, которые сами заполняются рудой. Выделите `/ibmine wand` (или WorldEdit, или `pos1`/`pos2`), затем `/ibmine create <имя> [блоки|copy]`.

Файлы: `game/mines-settings.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `mines.enabled` | `true` | Вкл/выкл. |
| `mines.command` / `aliases` | `ibmine` / `[mine]` | Команда. |
| `mines.default-blocks` | `{STONE: 60, COAL_ORE: 20, IRON_ORE: 15, GOLD_ORE: 5, DIAMOND_ORE: 3}` | Смесь для `/ibmine create <имя>` (блок: вес). |
| `mines.wand-item` | `GOLDEN_AXE` | Топорик выделения. |
| `mines.auto-pickup` | `true` | Добыча сразу в инвентарь тому, кто сломал; не влезло — лежит на земле только для него. |
| `mines.auto-pickup-exp` | `true` | Опыт из руды тоже сразу ему. |
| `mines.open-in-regions` | `true` | Новая шахта внутри чужого региона WorldGuard (хаб, спавн) даёт игрокам ломать блоки только в самой шахте |

Каждая шахта в `game/mines.yml`: `world`, `min`, `max`, `blocks`, `interval-minutes` (`0` — без таймера), `reset-percent` (обновить, когда выкопано столько процентов).

<a id="more-features"></a>
## Подоходный налог, цели, рефералы, страховка, займы игрокам, защита от твинков, промокоды, Bedrock

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `income-tax.enabled` | `false` | Процент дохода уходит в казну. |
| `income-tax.currency` | `""` | Валюта. |
| `income-tax.percent` | `5` | Процент. |
| `income-tax.min-income` | `0` | Меньший доход не облагается. |
| `income-tax.types` | `[EARN, SELL, SIGN_SELL]` | Какой доход облагается: ещё `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, CASINO_WIN, HOUSE_WIN, INTEREST`. |
| `income-tax.disabled-maps` | `[]` | Там налога нет. |
| `server-goals.enabled` | `true` | Игроки скидываются вместе: `/goal give <цель> <сумма>`; при достижении запускаются ваши команды. |
| `server-goals.command` / `aliases` | `goal` / `[goals, crowdfund]` | Команда. |
| `server-goals.announce-from` | `1000` | Объявлять взносы от этой суммы (`0` — никогда). |
| `server-goals.goals.<id>` | `{}` | `name`, `currency`, `target`, `commands`. Или создайте в игре: `/goal create`. |
| `referrals.enabled` | `true` | Новичок пишет `/referral <пригласивший>`; оба получают награду после времени в игре. |
| `referrals.command` / `aliases` | `referral` / `[ref, invitedby]` | Команда. |
| `referrals.currency` | `""` | Валюта. |
| `referrals.claim-within-minutes` | `60` | Новичок должен назвать пригласившего за столько минут игры. |
| `referrals.required-minutes` | `120` | Сколько минут сыграть до выплаты. |
| `referrals.reward-referrer` / `reward-invitee` | `500` / `250` | Награды. |
| `referrals.max-per-player` | `20` | Сколько приглашений засчитывается одному игроку. |
| `referrals.block-same-ip` | `true` | Нельзя пригласить своего твинка. |
| `referrals.commands` | `[]` | Команды (`%player%` — новичок, `%inviter%`). |
| `insurance.enabled` | `true` | `/insurance buy <дни>` — пока застрахован, деньги при смерти не теряются. |
| `insurance.command` / `aliases` | `insurance` / `[insure]` | Команда. |
| `insurance.currency` | `""` | Валюта. |
| `insurance.price-per-day` | `100` | Цена. |
| `insurance.max-days` | `30` | Максимальный срок. |
| `insurance.cover-percent` | `100` | Какая часть потери покрывается. |
| `player-loans.enabled` | `true` | `/lend <игрок> <сумма> <процент> <дни>` — займы между игроками. |
| `player-loans.command` / `aliases` | `lend` / `[p2ploan]` | Команда. |
| `player-loans.currency` | `""` | Валюта. |
| `player-loans.max-active-per-borrower` | `3` | Займов одновременно у заёмщика. |
| `player-loans.max-percent` / `max-days` | `30` / `14` | Пределы предложения. |
| `player-loans.min-amount` / `max-amount` | `10` / `0` | Пределы суммы (`0` — нет). |
| `player-loans.overdue-blocks-transfers` | `true` | Просрочившие не могут переводить деньги, пока не вернут. |
| `alt-protection.enabled` | `true` | Проверяет переводы между игроками с одного IP. |
| `alt-protection.mode` | `notify` | `notify` — пропустить и сообщить админам; `block` — запретить. |
| `alt-protection.remember-ips` | `5` | Сколько последних IP помнить. |
| `alt-protection.checks` | `[pay, trade, lend, referral]` | Что проверять. Без проверки: `ibeconomy.alts.bypass`. |
| `promo-codes.enabled` | `true` | `/promo <код>`. |
| `promo-codes.command` / `aliases` | `promo` / `[promocode]` | Команда. |
| `promo-codes.codes.<КОД>` | `{}` | `amount`, `currency`, `uses` (`0` — без лимита), `per-player`, `expires` (`ГГГГ-ММ-ДД`), `permission`, `commands`. |
| `bedrock-menus.enabled` | `true` | Игроки Bedrock (Geyser + Floodgate) видят формы вместо меню-сундуков. |
| `bedrock-menus.max-buttons` | `54` | Кнопок в форме. |

<a id="top-rewards"></a>
## Награды за топ

Призы лучшим игрокам за период, отдельно на каждой карте.

Файлы: `holograms/top-rewards.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `top-rewards.enabled` | `true` | Вкл/выкл. |
| `top-rewards.command` / `aliases` | `toprewards` / `[topprizes]` | Команда. |
| `top-rewards.currency` | `""` | Валюта. |
| `top-rewards.by` | `earned` | `earned` — кто больше заработал за период (переводы не считаются); `balance` — у кого больше денег в конце. |
| `top-rewards.from-treasury` | `true` | Призы из казны; не хватает — приз уменьшается (`/treasury add`). `false` — новые деньги. |
| `top-rewards.maps` / `skip-maps` | `[]` / `[hub]` | Какие карты (пусто — все) / какие пропустить. |
| `top-rewards.broadcast` / `discord` | `true` | Объявлять победителей. |
| `periods.<имя>.enabled` | `true` | Период вкл/выкл (`week`, `month` или свой). |
| `periods.<имя>.days` | `7` / `30` | Длина. |
| `periods.<имя>.rewards` | `[5000, 3000, 1000]` / `[15000, 9000, 3000]` | Приз за 1-е, 2-е, 3-е... место. |
| `periods.<имя>.commands` | `[]` | Команды по местам: список на место, `%player%`, `%place%`. |

<a id="block-privates"></a>
## Приваты блоками

Игрок ставит блок привата — вокруг появляется регион WorldGuard (нужен WorldGuard 7). У каждой карты свои настройки в `maps`. Команды: `/privat`, `/phome`.

Файлы: `land/private-blocks.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `private-blocks.enabled` | `true` | Вкл/выкл. |
| `private-blocks.command` / `aliases` | `privat` / `[privates]` | Команда. |
| `private-blocks.home-command-enabled` | `true` | `/phome` вкл/выкл. |
| `private-blocks.home-command` / `home-aliases` | `phome` / `[privathome]` | Команда телепорта. |
| `private-blocks.cleanup.command-days` | `180` | 1.4.4: `/privat cleanup` без дней. |
| `private-blocks.cleanup.auto` | `false` | 1.4.4: раз в сутки удалять приваты тех, кто не заходил `auto-days` дней. |
| `private-blocks.cleanup.auto-days` | `365` | Срок автоочистки (год). [Как это работает](GUIDE.ru.md#privat-cleanup). |
| `maps.<карта>` | `anarchy`, `survival` | Карта приватов, имя любое. Скопируйте блок, чтобы добавить ещё одну. |

### Как работают `size` и `height`

Блок привата — центр. Регион идёт на одинаковое число блоков во все стороны от него:

- **Ширина и длина** — `size`. Сам блок плюс `(size − 1) / 2` блоков в каждую сторону: `size: 5` — это 2 + 1 + 2 = 5 блоков. Берите нечётные размеры (5, 7, 11...), чтобы блок стоял ровно посередине.
- **Высота** — `height` блоков **вниз** от блока, слой самого блока и `height` блоков **вверх**. Всего по высоте = `height` + 1 + `height`.
- **Куб** (анархия) получается при `height = (size − 1) / 2`:

| Вид | `size` | `height` | Вниз + блок + вверх | Регион |
|---|---|---|---|---|
| железный | 5 | 2 | 2 + 1 + 2 = 5 | 5×5×5 |
| золотой | 7 | 3 | 3 + 1 + 3 = 7 | 7×7×7 |
| алмазный | 11 | 5 | 5 + 1 + 5 = 11 | 11×11×11 |
| изумрудный | 15 | 7 | 7 + 1 + 7 = 15 | 15×15×15 |
| незеритовый | 71 | 35 | 35 + 1 + 35 = 71 | 71×71×71 |

- **`height: 0`** — на всю высоту мира, от бедрока до неба (по умолчанию на выживании). Выше мира приват не бывает.
- Можно сделать любую форму: `size: 11, height: 10` — это 11×11 и 21 блок в высоту.
- Новые `height` или `size` действуют только на приваты, поставленные после изменения; уже стоящие остаются прежнего размера.
- В 1.2.2 виды анархии с `height: 0` один раз стали кубами. Дальше значения ваши.

Настройки внутри каждой карты (значение анархии / значение выживания):

Файлы: `land/private-blocks.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `enabled` | `true` / `true` | Карта вкл/выкл. |
| `worlds` | `[anarchy]` / `[survival]` | Миры карты, имена как в папке сервера (ад и энд — отдельные миры). В других мирах блок обычный. |
| `source` | `any` | `any` — приватом становится любой такой блок (скрафченный, выкопанный); `item` — только из `/privat give` или `/privat shop`. |
| `sneak-places-normal-block` | `true` | С Shift ставится обычный блок. |
| `limit` | `3` | Приватов у игрока на карте. Больше: `ibeconomy.privat.limit.<n>` или `ibeconomy.privat.unlimited`. |
| `max-members` | `10` | Игроков в одном привате (`/privat add`). |
| `priority` | `10` | Приоритет региона. Спавну и хабу ставьте 10+ — приваты на них не залезут. |
| `allow-inside-lower-priority` | `true` | Приват можно ставить внутри больших зон с приоритетом ниже; там его правила главнее. |
| `currency` | `""` | Валюта магазина, починки и щита. |
| `flags` | `pvp: allow` / `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` | Флаги WorldGuard каждого нового привата. Можно любой флаг (`use: deny`, `greeting: "текст"`). |
| `types.<вид>.block` | `IRON_BLOCK`... | Блок, который становится приватом. Можно добавить свои виды. |
| `types.<вид>.name` | `""` | Название для игроков (пусто — `privat-type-<вид>` из `lang/`). |
| `types.<вид>.size` | `5 / 7 / 11 / 15 / 71` | Ширина и длина. |
| `types.<вид>.height` | анархия `2 / 3 / 5 / 7 / 35`, выживание `0` | `0` — на всю высоту мира. `N` — на N блоков вверх и N вниз от блока, поэтому `size: 5, height: 2` — куб 5×5×5. Новая высота — только для новых приватов. |
| `types.<вид>.durability` / `max-durability` | `1 / 3` ... `5 / 8` | Жизни при постановке / после улучшений. |
| `types.<вид>.price` | `500 / 1500 / 5000 / 15000`, netherite `20` | Цена в `/privat shop`. `0` — вид не продаётся. Новый сервер: железо, золото, алмаз, изумруд. После обновления: `0`. |
| `shop.title / rows / frame / fill` | `"" / 3 / GRAY_STAINED_GLASS_PANE / ""` | Вид окна магазина: заголовок, ряды (`0` — сколько нужно), стекло рамки и заливки. Место блока — `types.<вид>.slot`. |
| `private-blocks.choose.title / frame / fill` | `"" / GRAY_STAINED_GLASS_PANE / ""` | Окно выбора карты в хабе: заголовок (пусто — обычный), стекло рамки и заливки. `shop.frame` карт его не меняет. |
| `shop.group` | `""` | Карты с одинаковым словом стоят под одной кнопкой при выборе карты. Пусто — само: `anarchy1`, `anarchy2` → anarchy. |
| `types.<вид>.repair-price` / `upgrade-price` | `500 / 5000` ... | Починка за единицу / улучшение за уровень. |
| `types.<вид>.hidden` | — | `true` — вид сразу скрытый. |
| `types.<вид>.source` | `""`, netherite `item` | Откуда блок этого вида: `any` — подходит и скрафченный, `item` — только купленный или выданный; пусто — как в `source` карты. |
| `types.<вид>.currency` | `""`, netherite `rubies` | Валюта цены в `/privat shop` (`rubies` — за рубины); пусто — как в `currency` карты. |
| `damaged-by` | анархия `[TNT, CREEPER, END_CRYSTAL, WITHER, ...]`, выживание `[]` | Что снимает прочность. `[]` — приваты вечные: без сердечек, без починки и улучшения в меню. |
| `damage-radius` | `4.0` | Взрыв ближе этого к блоку снимает 1. На нуле блок пропадает, приват удаляется. |
| `damage-when-cancelled` | `true` | Снимать прочность, даже если взрыв отменён флагом WorldGuard. |
| `explosions-break-blocks` | `true` / `false` | Динамит ломает блоки внутри чужого привата (рейды). |
| `raid.seconds` | `120` | Режим рейда после попадания: нельзя снять, починить и включить щит. |
| `raid.notify` | `true` / `false` | Надпись, звук и сообщение хозяину и участникам. |
| `repair-delay-minutes` | `10` | Чинить можно только через столько минут после взрыва. |
| `shield.enabled` | `true` / `false` | Платный антирейд-щит: взрывы ничего не делают. |
| `shield.currency / price-per-hour / max-hours / cooldown-hours / options` | `"" / 2000 / 12 / 24 / [1, 3, 6, 12]` | Валюта, цена, самый длинный щит, перерыв между щитами, варианты в меню. |
| `hide.enabled` | `true` / `false` | Скрытый приват: голограмму видят только участники. |
| `hide.currency` / `price` | `rubies` / `100` | Его цена. |
| `effects.enabled` | `true` | Эффекты для участников внутри своего привата. |
| `effects.minutes` | `60` | Сколько длится купленный эффект. |
| `effects.list.<эффект>` | `invisibility, resistance, haste, speed, regeneration, night_vision` | `price`, `currency` (`""` — деньги, `rubies`), `level`, `types` (пусто — все виды), `icon`. |
| `enter-leave-message` | `chat` | Сообщение при входе в свой приват и выходе: `chat`, `actionbar`, `off`. |
| `hologram.enabled` | `true` | Голограмма над блоком. |
| `hologram.lines` | `[type, owner, size, durability, shield, id]` / `[type, owner, size, id]` | Строки: `type, owner, size, durability` (сердечки), `shield`, `id`. Прочность и щит видны, только если они есть на карте. Без `lines` — автоматически. |
| `hologram.height` | `1.3` | Высота над блоком. |
| `hologram.view-range` | `0.5` | Дальность видимости (`1.0` ≈ 64 блока). |
| `hologram.owner-toggle` | `true` | `/privat holo off` — убрать или вернуть надпись над своим блоком. |
| `border-seconds` | `5` | Граница частицами после установки. |
| `lightning-on-place` | `false` | Безвредная молния при установке. |
| `sounds.create` / `raid` | `block.beacon.activate` / `entity.wither.spawn` | Звуки. |
| `home.enabled` | `true` | `/phome [n]`. |
| `home.members` | `true` | Участники тоже могут телепортироваться. |
| `home.from-worlds` | `[]` | Откуда можно (пусто — отовсюду). |
| `home.warmup-seconds` | `5` | Стоять не двигаясь перед телепортом (админы — сразу). |
| `home.cooldown-seconds` | `60` | Перерыв между телепортами. |
| `shop.enabled` | `true` | `/privat shop` — купить блоки привата. |
| `shop.worlds` | `[]` | Где ещё открывается (например, хаб). |
| `shop.pay-map` | `""` | Деньгами какой карты (пусто — карты, где стоит игрок). |

<a id="traders"></a>
## Торговцы (NPC)

Свои торговцы без других плагинов: `/ibtrader create <id> [заготовка|моб]`. Торговцы и товары сохраняются в `shops/traders.yml` — там расписан каждый параметр товара (`buy`, `sell`, `amount`, `stock`, `restock-minutes`, `daily-limit`, `permission`, `commands`, `price-drop-percent`...). Заготовки лежат в `shops/traders-templates.yml`: названия и подписи там — ключи вида `{t:trader-preset-farmer}` и показываются на языке сервера (`language`), поэтому при смене языка торговцы переводятся сами. С 1.3.1 старый `shops/traders.yml` при запуске делится сам: поставленные торговцы остаются, свои и изменённые заготовки переезжают в `shops/traders-templates.yml`, копия старого файла — `shops/traders.yml.1.3.0.bak`.

Файлы: `shops/traders-settings.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `traders.enabled` | `true` | Вкл/выкл. |
| `traders.command` / `aliases` | `ibtrader` / `[ibnpc, traders]` | Команда админа. |
| `traders.look-at-players` | `true` | Новые торговцы поворачиваются к ближайшему игроку. |
| `traders.remote-permission` | `""` | **Из меню — для всех (1.5.4).** Любой игрок открывает торговца кнопкой меню (`trader:ore-buyer`), не подходя к NPC. Нужно только для привилегий — впишите право в `shops/traders-settings.yml`: `traders.remote-permission: "ibeconomy.trader.remote"` (на один магазин: `ibeconomy.trader.remote.ore-buyer`) и выдайте его группе. Левый клик покупает, правый продаёт. |
| `traders.animations` | `true` | Анимированное имя над головой. |
| `traders.name-animation` | `"shimmer,#FFD36E,#FFFFFF,bold"` | Анимация имени (`none` — неподвижное). |
| `traders.label-background` | `"#90101018"` | Фон имени (`#AARRGGBB`, `none`). |
| `traders.label-template` | `trader` | 1.4.1: шаблон голограммы для надписи над торговцами (`holograms/holograms-templates.yml`): строки, ширина, фон, размер, рамка, личные строки. Свой у торговца: `/ibtrader set <id> label <шаблон>`. `""` — простая надпись (две настройки выше). |
| `traders.buy-to-treasury` | `true` | Деньги за покупки идут в казну. |
| `traders.sell-from-treasury` | `false` | `true` — за скупку платит казна (нет денег — нет сделки); `false` — новые деньги, как `/sell`. |

Права: `ibeconomy.trader.admin` (OP) — `/ibtrader`; `ibeconomy.trader.use` (все) — торговать. В истории и статистике операции — `TRADER_BUY` / `TRADER_SELL`.

<a id="cases"></a>
## Кейсы

Свои кейсы без других плагинов: `/ibcase create <id> <шаблон>` превращает блок, на который вы смотрите, в кейс. Поставленные кейсы сохраняются в `cases/cases.yml`; шаблоны — в `cases/cases-templates.yml`: что внутри (`rewards` с `weight`, `rarity`, `item`, `money`, `rank` + `time`, `key`, `totem`, `xp`, `commands`), цена (`price`, `currency`), `key`, `free-every-hours`, `daily-limit`, `pity`, а также разделы `rarities`, `ranks` (группы LuckPerms с `weight`) и магические `totems`. Названия `{t:ключ}` показываются на языке сервера (`language`). Ключи: `/ibcase givekey <игрок> <шаблон> [кол-во] [virtual|item]`.

Файлы: `cases/cases-settings.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `cases.enabled` | `true` | Вкл/выкл. |
| `cases.disabled-maps` | `[hub]` | Карты, за которые кейсы не работают. Кейс с картой (`/ibcase create <id> <шаблон> <карта>`) платит на неё даже в хабе. |
| `cases.command` / `aliases` | `ibcase` / `[cases, crates]` | Команда. |
| `cases.animation` | `circle` | На блоке: `circle` (по умолчанию) · `spin` · `beam` · `quad` · `roulette` · `wheel` · `blind` — см. [гайд](GUIDE.ru.md#case-animations). |
| `cases.menu-animation` | `roulette` | Без блока (голограмма, NPC, `/ibe open`): `roulette` (по умолчанию) · `wheel` · `blind` · `quad`. |
| `cases.lower-rank` | `reroll` | Выпала привилегия, которая уже есть, или ниже: `reroll` — другой приз; `compensate` — вернуть ключ или деньги. |
| `cases.show-chances` | `true` | Проценты в меню. |
| `cases.broadcast` / `discord` | `true` / `true` | Объявлять призы редкостей с `broadcast: true` в чат / Discord. |
| `cases.command-open` | `false` | Игроки могут открыть меню любого кейса командой `/ibcase open <шаблон>`. |
| `cases.hologram` / `animations` | `true` / `true` | Надпись над блоком / её анимация. |
| `cases.fireworks` | `true` | Салют на эпических и легендарных призах. |
| `cases.name-animation` | `"gradient,#FFB347,#FF5E62,bold"` | Анимация названия (`none` — без неё). |
| `cases.label-background` | `"#90101018"` | Фон голограммы (`#AARRGGBB`). |
| `cases.hologram-height` / `icon-height` / `view-distance` | `1.15` / `0.45` / `48` | Высоты над блоком и с какого расстояния видна голограмма. |
| `cases.key-item` | `TRIPWIRE_HOOK` | Каким предметом выглядит ключ. |
| `cases.history-size` | `20` | Сколько последних призов хранит `/ibcase history`. |
| `cases.above` | `none` | Над кейсом: `none` (только надпись) · `key` · `preview` (призы по очереди). |
| `cases.effect` / `effect-color` | `ring` / `""` | Частицы вокруг кейса: `helix` · `ring` · `vortex` · `beacon` · `sparkle` · `flame` · `none`; цвет `#RRGGBB`. |

`animation`, `menu-animation` — значения по умолчанию; `animation`, `effect`, `effect-color`, `above` и `hologram` можно задать каждому кейсу в `cases/cases-templates.yml` — строка у кейса важнее.

**Свои призы карты (1.5.0):** раздел `maps` внутри кейса в `cases/cases-templates.yml`. `maps: {}` — везде общие призы. Имя карты — группа из `world-groups`, её короткое имя или имя мира; о неизвестном имени плагин предупредит в консоли. Командами: `/ibcase template map donate here copy|empty|reset` и `/ibcase addprize`. → [Один кейс, свои призы на каждой карте (1.5.0)](GUIDE.ru.md#case-maps)

Права: `ibeconomy.case.admin` (OP) — создание кейсов, ключи и тотемы; `ibeconomy.case.use` (всем) — открытие. Денежные операции в истории — `CASE_OPEN` / `CASE_WIN` / `CASE_REFUND`. Плейсхолдеры: `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` (+ `_<шаблон>`), `%ibeco_cases_opened%`.

<a id="currency-files"></a>
## Файлы валют

Каждый файл в `currencies/` — одна валюта; имя файла — её id (`dollars`, `rubies`). Скопируйте файл, чтобы добавить валюту.

| Настройка | По умолчанию (dollars / rubies) | Что делает |
|---|---|---|
| `primary` | `true` / `false` | Основная валюта (Vault, магазины, работы). Ровно одна. |
| `enabled` | `true` | Вкл/выкл. |
| `name` / `name-plural` | `Dollar / Dollars`, `Ruby / Rubies` | Названия. |
| `symbol` | `$` / `♦` | Символ. |
| `format` | `{amount}{symbol}` / `{amount} {symbol}` | Как выглядит сумма. |
| `decimals` | `2` / `0` | Знаков после запятой. |
| `icon` | `GOLD_INGOT` / `EMERALD` | Предмет в меню. |
| `per-world-group` | `true` / `false` | `true` — свой баланс на каждой карте; `false` — один на сервер. |
| `starting-balance` | `500` / `0` | Деньги нового игрока. |
| `starting-balance-per-group` | `{}` | По картам: `hub_group: 0` (или `/ibe startbalance`). |
| `max-balance` | `-1` | Максимум (`-1` — нет). |
| `allow-negative` / `min-balance` | `false` / `0` | Можно ли в минус и насколько. |
| `pay.enabled` | `true` | Можно переводить через `/pay`. |
| `pay.tax-percent` | `0` | Налог на перевод. |
| `pay.minimum` | `1` | Минимальный перевод. |
| `pay.cooldown-seconds` | `0` / `5` | Перерыв между переводами. |
| `protected-from-wipes` | `false` / `true` | Для вайпа нужен `--force`. |
| `permission` | `""` | Кто видит и использует (пусто — все). |
| `command.name` / `aliases` | `""` / `rubies [ruby]` | Своя команда: `/rubies give|take|set`. |
| `show-in-top` | `true` | Показывать в `/baltop`. |

<a id="casino"></a>
## Казино

Девять игр и меню `/casino` — [как они работают](GUIDE.ru.md#casino). По умолчанию выключено. `<игра>` — `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`.

Файлы: `game/casino.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `casino.enabled` | `true` | Вкл/выкл всего казино (азартные игры). |
| `casino.command` / `aliases` | `casino` / `[]` | Команда меню. |
| `casino.allow-extra-currencies` | `false` | Можно ставить рубины и другие доп. валюты (`false` — только основная, что бы ни было в `currency`). |
| `casino.daily-loss-limit` | `0` | Сколько игрок может проиграть за день во всех играх вместе; `0` — без лимита. |
| `casino.broadcast-win` | `10000` | Объявлять в чат выигрыши больше этой суммы; `0` — никогда. |
| `casino.block-alts` | `true` | Нельзя играть против своего твинка (тот же IP). |
| `casino.disabled-maps` | `[hub]` | Карты, за которые играть нельзя, например `[hub]`. Голограмма, кнопка, NPC или автомат с картой играют за свою карту даже в хабе. |
| `casino.<игра>.enabled` | `true` | Вкл/выкл одной игры. |
| `casino.<игра>.command` / `aliases` | — | Команда игры (`/coinflip` `[cf]`, `/jackpot` `[jp]`, `/rps`, `/crash`, `/roulette`, `/mines`, `/tower`, `/slots`, `/blackjack` `[bj]`). |
| `casino.<игра>.currency` | `""` | Валюта; `""` — основная. |
| `casino.<игра>.min` / `max` | `10` / `100000` · `50000` · `10000` | Пределы ставки (игры между игроками 100000, против сервера 50000, слоты 10000). |
| `casino.<игра>.daily-plays` | `10` · `0` | Игр в день на игрока: против сервера `10`, между игроками `0`; `0` — без лимита. `ibeconomy.casino.unlimited` его не замечает. |
| `casino.<игра>.quick-bets` | `[100, 1000, 5000, 10000]` | Кнопки ставок в меню игры. |
| `casino.coinflip\|jackpot\|rps.fee-percent` | `5` | Налог с банка игроков в казну, %. |
| `casino.coinflip.max-open` / `expire-minutes` | `3` / `10` | Открытых ставок на игрока на доске · сколько они ждут. |
| `casino.coinflip.expire-seconds` | `60` | Сколько ждёт прямой вызов. |
| `casino.coinflip.broadcast-bet` | `10000` | Объявлять в чат ставки больше этой суммы; `0` — никогда. |
| `casino.jackpot.duration-seconds` / `wait-minutes` / `max-players` | `60` / `5` / `20` | Длина раунда после второго игрока · возврат, если никто не вошёл · игроков в раунде. |
| `casino.rps.expire-seconds` / `pick-seconds` | `60` / `20` | Сколько ждёт вызов · время на выбор. |
| `casino.crash\|mines\|tower.house-edge` | `10` | Преимущество сервера, %. |
| `casino.crash.betting-seconds` / `speed` / `max-multiplier` | `10` / `0.08` / `50` | Время ставок · скорость роста множителя · наивысшая точка. |
| `casino.roulette.round-seconds` | `30` | Время между вращениями. |
| `casino.roulette.payout-red` / `payout-black` / `payout-green` | `2` / `2` / `14` | Выплаты (× ставка) за красное, чёрное, зелёное. |
| `casino.mines.default-mines` | `3` | Мин, если указана только сумма. |
| `casino.tower.default-mode` | `medium` | `easy` (4 плитки) · `medium` (3) · `hard` (2). |
| `casino.slots.play-by-command` | `false` | `/slots` открывает слоты где угодно (без автомата). |
| `casino.slots.symbols` | 6 символов | Символы: `item`, `weight` (как часто), `pay3` (три одинаковых, × ставка), `pay2` (пара). В меню слотов виден % возврата. |

Ещё: `treasury.collect.casino` (`true`) — налог джекпота и КНБ идёт в казну (для монетки — `treasury.collect.coinflip`). Типы в истории: `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND`, `HOUSE_BET`, `HOUSE_WIN`. Игровые автоматы хранятся в `casino-slots.yml`. Права: `ibeconomy.casino`, `ibeconomy.casino.<игра>`, `ibeconomy.casino.admin`, `ibeconomy.casino.unlimited`.

<a id="auction"></a>
## Аукцион и почта

`/ah` и `/ibmail` — [как это работает](GUIDE.ru.md#auction). У каждой карты свой аукцион.

Файлы: `shops/auction.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `auction.enabled` | `true` | Вкл/выкл. |
| `auction.command` / `aliases` | `ah` / `[auction]` | Команда аукциона. |
| `auction.mail-command` / `mail-aliases` | `mail` / `[parcels]` | Команда почты. |
| `auction.disabled-maps` | `[hub]` | На этих картах аукцион не открывается; игрок видит, где он работает. Почта работает везде. |
| `auction.currencies` | `[dollars]` | Валюты для продажи; первая — если валюта не указана. |
| `auction.duration-hours` / `bid-duration-hours` | `48` / `24` | Сколько висит лот с ценой · идут торги со ставками. |
| `auction.bid-step-percent` | `5` | Следующая ставка минимум на столько % выше. |
| `auction.anti-snipe-seconds` | `60` | Ставка в последние секунды продлевает торги на это время. |
| `auction.listing-fee-percent` | `0` | Сбор за выставление и смену цены, % от цены, в казну. |
| `auction.tax` | `default: 5`, VIP 4 … Ultra 1 | Налог с продажи % по правам; берётся наименьший. Любые права и группы. |
| `auction.limits` | `default: 5`, VIP 7 … Ultra 20 | Лотов одновременно по правам; берётся наибольший. |
| `auction.price-limits.<валюта>.min` / `max` | `1` / `0` | Границы цены; `0` — без ограничения. |
| `auction.blacklist` | бедрок, барьер, командные блоки, спавнер… | Что нельзя продать и отправить. |
| `auction.parcels` | `true` | `/ibmail send`. |
| `auction.mail-own-command` | `ibmail` | наша почта своим именем: `/mail` часто занимают CMI и EssentialsX, а `/ibmail` всегда наша; её пишут сообщения плагина. `""` — не нужна (1.5.8) |
| `auction.announce` / `announce-from` | `false` / `1000` | Объявлять новые лоты от этой цены на их карте. |

Также: `treasury.collect.auction` (`true`) — налог и сборы идут в казну карты. Лоты и почта хранятся в `auction-data.yml`. История: `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`. Права: `ibeconomy.auction`, `ibeconomy.auction.admin`.

<a id="quests"></a>
## Задания

`/quests` — [как это работает](GUIDE.ru.md#quests).

Файлы: `game/quests.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `quests.enabled` | `true` | Вкл/выкл. |
| `quests.command` / `aliases` | `quests` / `[tasks]` | Команда. |
| `quests.disabled-maps` | `[hub]` | Здесь задания не засчитываются. |
| `quests.maps` | `[]` | Карты со своими заданиями и прогрессом; пусто — все, кроме `disabled-maps`. |
| `quests.currency` | `""` | Валюта денежных наград; `""` — основная. |
| `quests.daily-count` / `weekly-count` | `3` / `2` | Сколько заданий игрок получает в день · в неделю. |
| `quests.pool.<id>.period` | `daily` | `daily` или `weekly`. |
| `quests.pool.<id>.type` | — | `sell-money`, `sell-items`, `mine`, `kill`, `case-open`, `auction-sell`, `auction-buy`, `casino-play`, `casino-win`, `daily`; 1.5.7: `chop`, `auction-lot`, `helper`, `job-join`, `clan-join`, `privat-place`, `shop-buy`, `kit`, `menu`, `bank`, `pay`, `order`, `realty`, `map-visit`. |
| `quests.pool.<id>.filter` | `""` | Материал, моб, кейс или игра (подходит часть названия: `DIAMOND`). |
| `quests.pool.<id>.target` | — | Сколько нужно. |
| `quests.pool.<id>.name` / `icon` | — | Название (работает `{t:ключ}`) · иконка. |
| `quests.pool.<id>.maps` | `[]` | Только эти карты; пусто — любая. |
| `quests.pool.<id>.reward` | — | `money`, `currency`, `xp` (сезонный пропуск), `commands`. |

<a id="season-pass"></a>
## Сезонный пропуск

`/pass` — [как это работает](GUIDE.ru.md#season-pass).

Файлы: `game/pass.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `pass.enabled` | `true` | Вкл/выкл. |
| `pass.command` / `aliases` | `pass` / `[battlepass]` | Команда. |
| `pass.reset` | `monthly` | Новый сезон: `monthly`, `weekly`, `never`. |
| `pass.mode` | `per-map` | `per-map` — свой пропуск на каждой карте; `server` — один на сервер, деньги на выбранную карту. |
| `pass.maps` / `disabled-maps` | `[]` / `[hub]` | Карты с пропуском (per-map); пусто — все, кроме `disabled-maps`. |
| `pass.map-levels.<карта>` | `{}` | Свои уровни и награды для карты (иначе `levels`). |
| `pass.xp-per-level` | `100` | Опыта на уровень. |
| `pass.premium-permission` / `premium-name` | `group.vip` / `VIP` | Кому премиум-ветка · как она называется в меню. |
| `pass.levels.<n>.free` / `premium` | 10 уровней | Награда: `money`, `currency`, `commands`, `text`, `icon`. |

<a id="economy-events"></a>
## Экономические ивенты

[Как это работает](GUIDE.ru.md#economy-events).

Файлы: `economy/economy-events.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `economy-events.enabled` | `true` | Вкл/выкл для всех ивентов. |
| `economy-events.announce` | `true` | Объявлять начало и конец в чате. |
| `economy-events.click` | `chat` | `/events` и клик по голограмме: `chat` — список в чат, `menu` — меню. |
| `economy-events.command` / `aliases` | `events` / `[ecoevents]` | Команда списка ивентов. |
| `economy-events.list.<id>.enabled` | `false` (примеры) | Вкл/выкл одного ивента. |
| `economy-events.list.<id>.name` | — | Название (работает `{t:ключ}`). |
| `economy-events.list.<id>.days` | `[]` | `MON`…`SUN`; пусто — каждый день. |
| `economy-events.list.<id>.from` / `to` | `"00:00"` / `"23:59"` | Время (сервера); может идти через полночь. |
| `economy-events.list.<id>.earnings-multiplier` | `1` | Деньги за мобов и руду ×N. |
| `economy-events.list.<id>.sell-multiplier` | `1` | Цены `/sell` ×N. |
| `economy-events.list.<id>.quest-xp-multiplier` | `1` | Опыт пропуска за задания ×N. |
| `economy-events.list.<id>.shop-discount` | `0` | Скидка в донат-магазине, %. |
| `economy-events.list.<id>.casino-edge-minus` | `0` | Уменьшить преимущество казино на столько %. |
| `economy-events.list.<id>.maps` | `[]` | Только эти карты; пусто — все. |

<a id="main-menu"></a>
## Главное меню

[Как это выглядит](GUIDE.ru.md#main-menu).

Файлы: `interface/menu.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `menu.enabled` | `true` | Вкл/выкл. |
| `menu.command` / `aliases` | `ibmenu` / `[]` | Команда. |
| `menu.style` | `chest` | `auto` — окно-диалог Minecraft на сервере и клиенте 1.21.6+, сундук у остальных; `dialog` — всегда пробовать окно; `chest` — всегда сундук (так по умолчанию с 1.5.5, обычный сундук у всех). |
| `menu.columns` | `2` | Кнопок в ряду окна (1-4). |
| `menu.button-width` | `150` | Ширина кнопки в окне. |
| `menu.hide-unavailable` | `true` | Скрывать кнопки выключенных функций. |
| `menu.home-button` | `true` | «Назад» внизу окон: в окно, откуда пришёл игрок; `false` — без кнопки |
| `menu.home-menu` | `hub` | Своё «главное» меню из `menus/` (имя файла без `.yml`) для карт, у которых нет своего меню (`hand-item: true`). `hub` — меню хаба (по умолчанию), `""` — меню экономики |
| `menu.one-world-preview` | `true` | Новый сервер с одним миром, карты не настроены: меню, магазины, наборы, склад и кузнец карт Анархии и Выживания открываются для просмотра, а чат пишет, что настроить. Выключится сам, когда ваш мир вписан в `maps` меню карты. `false` — не открывать |
| `menu.hub-world` / `menu.hub-use-command` | `hub` / `true` | Мир для `[action] hub`, если нет команды `/hub` (регистр не важен). `hub-use-command: false` — всегда телепорт в этот мир. 1.4.5. |
| `menu.windows` | `true` | 1.5.7: `/termdeposit`, `/exchange`, `/loan`, `/lottery` и другие команды без слов открывают [окно с кнопками](GUIDE.ru.md#windows). `false` — отвечают в чате, как раньше. Команды со словами работают в любом случае |
| `menu.dialog-screens` | `true` | Окна и у функций (1.21.6+): банк, вклады, обмен, лотерея, страховка, награды за голову, общие счета, цели, награда дня, топ. `false` — старые меню-сундуки и чат. |
| `menu.clan-dialogs` | `true` | Кланы: суммы, название, тег и описание вводятся в окне (1.21.6+). `false` — в чате. Сами меню кланов всегда сундуки. |
| `menu.extra-lines` | `[]` | Свои строки под балансом (`&` цвета, PlaceholderAPI). |
| `menu.buttons.<id>.action` | id кнопки | Действие как `click` у голограмм: `bank`, `deposits`, `pay`, `history`, `shop`, `auction`, `quests`, `pass`, `casino:menu`, `top`, `daily`, `mail`, `realty`, `privat-shop`, `clan`, `exchange`, `bounty`, `lottery`, `trader:<id>`, `case:<шаблон>`... |
| `menu.buttons.<id>.command` | — | Команда игрока вместо действия; `{player}`, `{amount}`, `{text}` берутся из `inputs`. |
| `menu.buttons.<id>.inputs` | `[]` | Поля окна (`player`, `amount`, `text`). В сундуке команда вставляется в строку чата. |
| `menu.buttons.<id>.icon` / `color` / `title` / `symbol` / `permission` | — | Предмет в сундуке, цвет названия, своё название (пусто — из lang), право (нет права — нет кнопки). `symbol` — значок перед названием (`""` — без значка). |
| `menu.admin.enabled` / `permission` | `true` / `ibeconomy.menu.admin` | Раздел для админов (`/ibmenu admin`). |
| `menu.admin.buttons.<id>` | players, give, take, set, history, treasury, holograms, traders, backup, update, reload | Те же поля, что у кнопок; у каждой своё право. |

<a id="custom-menus"></a>
## Свои меню (1.4.5)

[Как это выглядит](GUIDE.ru.md#custom-menus).

Файлы: `interface/custom-menus.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `custom-menus.enabled` | `true` | Вкл/выкл. |
| `custom-menus.command / aliases` | `ibmenus / [cmenu]` | Команда: open, list, reload. |
| `custom-menus.folder` | `menus` | Папка с файлами меню внутри plugins/IBEconomy. |
| `custom-menus.buy-sound / sell-sound` | `ENTITY_EXPERIENCE_ORB_PICKUP` | Звук после покупки / продажи товара. |
| `custom-menus.dynamic-prices.enabled` | `false` | Плавающие цены товаров shop:. |
| `custom-menus.dynamic-prices.step / change-percent` | `64 / 5` | Каждые step купленных/проданных штук цена меняется на change-percent %. |
| `custom-menus.dynamic-prices.min-percent / max-percent` | `50 / 200` | Пределы цены в % от обычной. |
| `custom-menus.dynamic-prices.recover-percent-per-hour` | `10` | Как быстро цена возвращается к обычной. |
| `custom-menus.dynamic-prices.per-map` | `true` | У каждой карты своя цена. |

<a id="jobs"></a>
## Профессии (1.4.5)

[Как это выглядит](GUIDE.ru.md#jobs).

Файлы: `game/jobs.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `jobs.enabled / command / aliases` | `true / jobs / [job]` | Вкл/выкл и команда. |
| `jobs.currency` | `""` | Валюта оплаты (пусто — основная, деньги карты). |
| `jobs.max-jobs / max-jobs-permissions` | `1 / {ibeconomy.jobs.vip: 2}` | Профессий сразу; больше по праву. |
| `jobs.rejoin-cooldown-minutes / keep-level` | `30 / true` | Пауза после увольнения; уровень сохраняется. |
| `jobs.max-level / level-bonus-percent` | `50 / 5` | Максимальный уровень; +% оплаты за уровень. |
| `jobs.xp-base / xp-power / xp-per-money` | `100 / 1.5 / 1` | Опыт до уровня = xp-base × уровень^xp-power; опыта за 1 оплаты. |
| `jobs.action-bar / disabled-maps` | `true / [hub, lobby, spawn]` | Оплата над хотбаром; карты, где не платят. |
| `jobs.anti-abuse.no-placed-blocks / no-spawner-mobs` | `true / true` | Не платить за поставленные блоки и мобов из спавнеров. |
| `jobs.list.<job>` | `woodcutter, miner, farmer, hunter, fisher, builder, terraformer, weaponsmith, enchanter` | name, description, icon, permission, break / harvest / kill / fish / place: {КЛЮЧ: оплата}, level-commands: {N: [...]}. |

<a id="boosters"></a>
## Бустеры (1.4.5)

[Как это выглядит](GUIDE.ru.md#boosters).

Файлы: `game/boosters.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `boosters.enabled / command / aliases` | `true / booster / [boosters, boost]` | Вкл/выкл и команда. |
| `boosters.applies-to` | `[earnings, sell, jobs]` | Что умножают бустеры. |
| `boosters.stack` | `true` | Личный × общий перемножаются; false — больший. |
| `boosters.to-treasury` | `true` | Деньги за бустеры — в казну. |
| `boosters.list.<id>` | `x1_5, x2, x2-rubies` | name, multiplier, minutes, price, currency (пусто — основная; rubies), global, icon, permission, enabled. |

<a id="top-statues"></a>
## Статуи топа (1.4.5)

[Как это выглядит](GUIDE.ru.md#top-statues).

Файлы: `holograms/top-statues.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `top-statues.enabled / command / aliases` | `true / ibstatue / [ibstatues, topstatue]` | Вкл/выкл и команда. |
| `top-statues.style / armor / marker` | `stand / true / true` | stand или head; броня по месту; без хитбокса. |
| `top-statues.check-seconds` | `5` | Как часто статуи проверяются и обновляются. |
| `top-statues.label-height / head-scale / background-alpha` | `2.35 / 1.6 / 64` | Высота надписи, размер головы (head), фон надписи. |
| `top-statues.podium-spacing / podium-heights` | `2.0 / [0, 0, 0]` | Расстояние между статуями пьедестала и их подъём. |
| `top-statues.colors / lines` | `1 &6, 2 &f, 3 &#CD7F32` | Цвета мест и строки надписи ({color} {place} {name} {amount} {currency} {map}). |

Файлы: `game/daily.yml` · `shops/traders-settings.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `daily.milestones` | `7: 1000, 14: 3000, 30: 50 rubies` | День серии → amount, currency, commands, broadcast (1.4.5). |
| `traders.floating-prices` | `true` | Плавающие цены торговцев (price-drop-*, price-rise-*); false — постоянные (1.4.5). |
| `traders.shop-floor` | `true` | `true` — монетный торговец не продаёт дешевле, чем `/shop` карты, где он стоит |

<a id="menu-items"></a>
## Предметы-меню (1.4.5)

[Как это выглядит](GUIDE.ru.md#menu-items).

Файлы: `interface/menu-items.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `menu-items.enabled` | `true` | Вкл/выкл. |
| `menu-items.give-on` | `[join, world-change, respawn]` | Когда выдавать предметы. |
| `menu-items.held-slot / delay-ticks` | `-1 / 4` | Какую ячейку выбрать (-1 — не трогать); задержка после входа. |
| `menu-items.protect / left-click / open-from-inventory` | `true / true / true` | В сундук не положить; ЛКМ тоже открывает; правый клик в инвентаре открывает. |
| `menu-items.movable / hide-on-drop / hidden-until` | `true / true / world-change` | Предмет двигается по своему инвентарю; Q убирает его, при каждом входе на карту он возвращается (`join` — только при новом входе на сервер). |
| `menu-items.replace-old-items / disabled-gamemodes` | `true / [SPECTATOR]` | Заменять старые предметы ItemJoin; режимы без предметов. |
| `menu-items.items.<id>` | `hub, anarchy, survival, main` | worlds ("*" — остальные), except-worlds, slot, material, name, lore, glow, model-data, open (меню) или action, permission. |

<a id="join-kits"></a>
## Наборы (киты): при входе, по команде и кликом (1.4.6–1.4.7)

[Как это выглядит](GUIDE.ru.md#join-kits). Сами наборы — в `plugins/IBEconomy/game/kits.yml`, каждая настройка описана в начале этого файла.

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `join-kits.enabled` | `true` | Вкл/выкл. |
| `join-kits.on-world-change / delay-ticks` | `true / 20` | Проверять и при смене мира; задержка после входа (20 = 1 с). |
| `join-kits.to-treasury` | `true` | Деньги за платные наборы — в казну. |

<a id="promotions"></a>
## Акции магазина и цены /sell

Файлы: `shops/sell.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `sell.floating.per-map` | `true` | У каждой карты своя плавающая цена `/sell`: пшеница, проданная на Анархии, дешевеет только на Анархии. `false` — одна цена на все карты. |
| `shops/shop.yml`: `sale: {percent, until}` | — | Скидка на один товар до даты (`"2026-12-31 23:59"`, пусто — без конца); старая цена зачёркнута. |
| `shops/shop.yml`: `stock` | — | Сколько штук может купить весь сервер; в описании видно, сколько осталось, потом «Распродано». |
| `shops/shop.yml`: `daily-deal: {percent}` | — | Один товар магазина в день (у всех одинаковый) — товар дня с этой скидкой. |

Скидки не складываются: действует самая большая из акции, товара дня, скидки ранга и скидки [ивента](#economy-events). [Как это выглядит](GUIDE.ru.md#donation-shop).

**Обновление с 1.3.x.** `config-version` теперь `12` (1.4.0). При первом запуске в `config.yml` с комментариями добавляются разделы `auction`, `quests`, `pass`, `economy-events`, `sell.floating.per-map` и `treasury.collect.auction`; ваши значения не трогаются. Новые шаблоны голограмм (`auction`, `quests`, `pass`, `eco-event`, `auction-top`, `quests-top`) и заготовки торговцев добавляются в `holograms/holograms-templates.yml` и `shops/traders-templates.yml` при запуске и `/ibe reload`. Чтобы получить новую версию шаблона, который у вас уже есть, удалите его из файла и сделайте `/ibe reload`. **С 1.4.1** (`config-version: 13`) первый запуск ещё и один раз чинит файлы: `config.yml`, `shops/shop.yml`, `holograms/holograms-templates.yml`, `shops/traders-templates.yml` и `cases/cases-templates.yml` получают порядок и комментарии новой установки, дописываются все недостающие настройки (ваши списки — карты, задания, уровни, ивенты, лестницы рангов, магазины — не трогаются), пустые значения там, где должно быть `false`, снова получают `false`, старый раздел `coinflip:` удаляется. Ваши значения сохраняются; копия каждого изменённого файла — `*.before-1.4.1`.

<a id="v150"></a>
## Новое в 1.5.0: заявки, биржа, магазины, сундук-скупщик, платные команды, голоса

[Мастер настройки](GUIDE.ru.md#setup-wizard) · [Редактор в игре](GUIDE.ru.md#editor) · [Заявки на покупку](GUIDE.ru.md#orders) · [Биржа и история цен](GUIDE.ru.md#market) · [Магазины игроков: витрина и поиск](GUIDE.ru.md#player-shops) · [Сундук-скупщик и жезл](GUIDE.ru.md#sell-chests) · [Платные команды](GUIDE.ru.md#command-costs) · [Награды за голоса](GUIDE.ru.md#votes) · [Автобаланс](GUIDE.ru.md#auto-balance) · [Поиск дюпа](GUIDE.ru.md#dupe-watch)

Файлы: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Вкл/выкл, команда и её алиасы. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Валюты заявок; карты без заявок. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Через сколько часов заявка закроется и вернёт деньги; максимум предметов в одной заявке. |
| `orders.tax / limits` | `5 / 5` | Налог с продавца, % и сколько заявок одновременно — лестницы прав. |
| `orders.announce / blacklist` | `false / []` | Объявлять новые заявки на карте; предметы, которые нельзя заказать. |
| `auction.price-history.enabled / days` | `true / 30` | История цен в `/ah`; сколько дней хранить. |
| `market.sell-price-multiplier` | `1.65` | Базовая цена товаров `auto` = цена `/sell` × это число. Ниже 1.5 игроки могут начать перепродавать с прибылью. |
| `market.shop-floor` | `true` | `true` — вещь, у которой в `/shop` карты своя цена, биржа дешевле не продаёт |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Как далеко цена уходит от базовой; разница между покупкой и продажей. |
| `market.step / move-percent` | `256 / 5` | Сколько штук сдвигают цену и на сколько %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Как быстро цена возвращается к базовой; случайные колебания за час. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Выручка игрока на бирже за день (лестница прав, 0 — без лимита); максимум штук за сделку. |
| `market.per-map / disabled-maps` | `true / [hub]` | Своя цена на каждой карте; карты без биржи. |
| `shops/exchange-market.yml`: `goods` | `auto` | Товары: `auto`, число или `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Витрина над сундуком: вкл/выкл, надпись с ценой, прятать пустые, высота, размер, дальность. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Телепорт из `/findshop` (нужно ещё право); перезарядка. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Координаты в `/findshop`; команда со своими магазинами. |
| `player-shops.server-signs` | `true` | Показывать в `/findshop` серверные таблички `[Buy]` / `[Sell]` с пометкой «Магазин сервера». |
| `sell-chests.daily-limit` | `10000` | Жёсткий дневной лимит денег, общий на все сундуки и жезл игрока. «Без лимита» не бывает. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Как часто сундук продаёт, % от цены `/sell`, сундуков на игрока, цена `/sellchest buy` (0 — не продаётся). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Предмет-жезл, использований (0 — бесконечно), % от цены `/sell`, цена `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Где жезл работает в приватах: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Увеличивают ли этот доход бустеры и ивенты (лимит остаётся). |
| `command-costs.commands.<command>` | `0` | Цена команды: `0` — бесплатно, `50`, `"5 rubies"`; `"kit vip"` — только с этим аргументом. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | С какой суммы просить повторить (0 — никогда); писать, сколько списано; деньги в казну. |
| `votes.money / currency / commands` | `250 / "" / []` | Деньги и команды консоли за каждый голос. |
| `votes.streak / party` | `3, 7 / 50` | Подарки за дни подряд; общая цель для всех, кто в сети. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Сайты в `/vote`; карта для долларов из хаба; сколько голосов ждут игрока не в сети. |
| `auto-balance.enabled / report-only` | `false / false` | По умолчанию выключен; `report-only: true` — только отчёт, ничего не меняется. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Цель роста, % в день; допуск; самый большой шаг за день; пределы изменения дохода. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Что меняет; за сколько дней считать рост; час проверки. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Сколько штук «из ниоткуда» — уже тревога; как часто проверять. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Заморозить деньги игрока при тревоге; скрытые номера на нестакающихся ценностях. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | В облагаемые доходы добавлены зарплата профессий и сундук-скупщик (в ваш список — автоматически). |

<a id="v151"></a>
## Новое в 1.5.1: достижения, коллекции, контракты, живой аукцион, подарки, вайп

[Достижения](GUIDE.ru.md#achievements) · [Коллекции](GUIDE.ru.md#collections) · [Контракты сервера](GUIDE.ru.md#contracts) · [Живой аукцион](GUIDE.ru.md#live-auction) · [Моя статистика](GUIDE.ru.md#my-stats) · [Подарки из донат-магазина](GUIDE.ru.md#gifts) · [Кейсы мышкой](GUIDE.ru.md#case-editor) · [Проверка настроек](GUIDE.ru.md#doctor) · [Магазины из ShopGUI+ и EconomyShopGUI](GUIDE.ru.md#shop-import) · [Управление с сайта и отчёт в Discord](GUIDE.ru.md#web-manage) · [Вайп денег по расписанию](GUIDE.ru.md#wipe-schedule) · [Файлы по папкам, голограммы, плейсхолдеры](GUIDE.ru.md#v151-files)

Файлы: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml` · `game/contracts-settings.yml` · `admin/web-panel.yml` · `admin/wipe-schedule.yml` · `shops/donation-market.yml` · `holograms/player-tops.yml` · `holograms/top-rewards.yml` · `shops/traders-settings.yml`

| Настройка | По умолчанию | Что делает |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Вкл/выкл, команда и её алиасы. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Валюты заявок; карты без заявок. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Через сколько часов заявка закроется и вернёт деньги; максимум предметов в одной заявке. |
| `orders.tax / limits` | `5 / 5` | Налог с продавца, % и сколько заявок одновременно — лестницы прав. |
| `orders.announce / blacklist` | `false / []` | Объявлять новые заявки на карте; предметы, которые нельзя заказать. |
| `auction.price-history.enabled / days` | `true / 30` | История цен в `/ah`; сколько дней хранить. |
| `market.sell-price-multiplier` | `1.65` | Базовая цена товаров `auto` = цена `/sell` × это число. Ниже 1.5 игроки могут начать перепродавать с прибылью. |
| `market.shop-floor` | `true` | `true` — вещь, у которой в `/shop` карты своя цена, биржа дешевле не продаёт |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Как далеко цена уходит от базовой; разница между покупкой и продажей. |
| `market.step / move-percent` | `256 / 5` | Сколько штук сдвигают цену и на сколько %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Как быстро цена возвращается к базовой; случайные колебания за час. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Выручка игрока на бирже за день (лестница прав, 0 — без лимита); максимум штук за сделку. |
| `market.per-map / disabled-maps` | `true / [hub]` | Своя цена на каждой карте; карты без биржи. |
| `shops/exchange-market.yml`: `goods` | `auto` | Товары: `auto`, число или `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Витрина над сундуком: вкл/выкл, надпись с ценой, прятать пустые, высота, размер, дальность. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Телепорт из `/findshop` (нужно ещё право); перезарядка. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Координаты в `/findshop`; команда со своими магазинами. |
| `player-shops.server-signs` | `true` | Показывать в `/findshop` серверные таблички `[Buy]` / `[Sell]` с пометкой «Магазин сервера». |
| `sell-chests.daily-limit` | `10000` | Жёсткий дневной лимит денег, общий на все сундуки и жезл игрока. «Без лимита» не бывает. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Как часто сундук продаёт, % от цены `/sell`, сундуков на игрока, цена `/sellchest buy` (0 — не продаётся). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Предмет-жезл, использований (0 — бесконечно), % от цены `/sell`, цена `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Где жезл работает в приватах: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Увеличивают ли этот доход бустеры и ивенты (лимит остаётся). |
| `command-costs.commands.<command>` | `0` | Цена команды: `0` — бесплатно, `50`, `"5 rubies"`; `"kit vip"` — только с этим аргументом. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | С какой суммы просить повторить (0 — никогда); писать, сколько списано; деньги в казну. |
| `votes.money / currency / commands` | `250 / "" / []` | Деньги и команды консоли за каждый голос. |
| `votes.streak / party` | `3, 7 / 50` | Подарки за дни подряд; общая цель для всех, кто в сети. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Сайты в `/vote`; карта для долларов из хаба; сколько голосов ждут игрока не в сети. |
| `auto-balance.enabled / report-only` | `false / false` | По умолчанию выключен; `report-only: true` — только отчёт, ничего не меняется. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Цель роста, % в день; допуск; самый большой шаг за день; пределы изменения дохода. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Что меняет; за сколько дней считать рост; час проверки. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Сколько штук «из ниоткуда» — уже тревога; как часто проверять. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Заморозить деньги игрока при тревоге; скрытые номера на нестакающихся ценностях. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | В облагаемые доходы добавлены зарплата профессий и сундук-скупщик (в ваш список — автоматически). |
| `achievements.enabled / command / aliases / disabled-maps` | `true / achievements / [ach] / [hub]` | Вкл/выкл, команда, синонимы, карты, где ничего не засчитывается. Список — в `game/achievements.yml`. |
| `achievements.broadcast / reset-on-wipe` | `true / false` | Сказать игрокам карты о достижении; начинать заново после вайпа денег карты. |
| `collections.*` | `[hub]` | То же для коллекций. Список — в `game/collections.yml`. |
| `contracts.enabled / command / disabled-maps / max-active` | `true / contracts / [hub] / 3` | Вкл/выкл, команда, карты без контрактов, сколько контрактов на карте одновременно. |
| `contracts.auto.enabled / pause-minutes / min-players` | `true / 60 / 1` | Самому начинать случайные заготовки; перерыв между контрактами; сколько игроков должно быть на карте. |
| `contracts.auto-reward-multiplier` | `1.5` | Награда `auto` = цена `/sell` × количество × это число. |
| `contracts.pay-partial / bonus-min-percent` | `true / 5` | Платить за сданную часть, если не успели; с какого вклада, %, дают вещи и команды награды. |
| `contracts.max-share-percent / announce / warn-minutes` | `100 / true / 60` | Сколько % может сдать один игрок; сообщения в чате; напоминание перед концом. |
| `auction.live.enabled / command / aliases` | `true / bid / [liveauction]` | Вкл/выкл, команда для ставок, синонимы. |
| `auction.live.maps / disabled-maps / currency` | `[] / [hub] / ""` | Где может пройти живой аукцион; валюта ставок (пусто — основная). |
| `auction.live.every-minutes / min-players / duration-seconds` | `60 / 2 / 120` | Как часто; сколько игроков нужно на карте; сколько длится. |
| `auction.live.step-percent / extend-seconds / announce-everywhere` | `5 / 10 / true` | Шаг ставки; на сколько поздняя ставка продлевает торги; сказать игрокам других карт. |
| `auction.live.bids-from-hub` | `true` | Окно открывается по `/bid` или кликом по голограмме: кнопки ставок (наименьшая, +10%, +25%, +50%) и своя сумма. Ставить можно и из хаба (`auction.live.bids-from-hub`): деньги берутся с карты торгов, приз выдаётся сам, как только победитель зайдёт на эту карту. |
| `my-stats.enabled / command / aliases` | `true / mystats / [moneystats]` | Вкл/выкл, команда, синонимы. |
| `donation-shop.gifts.enabled / not-for-gift` | `true / []` | Подарки в донат-магазине; id товаров, которые дарить нельзя. |
| `web-panel.manage.enabled` | `false` | Изменения через веб-панель. По умолчанию выключено. |
| `web-panel.manage.money / prices / features / max-amount` | `true / true / true / 1000000` | Что можно менять с сайта; больше за одну операцию не выдать (0 — без предела). |
| `daily-report.enabled / at / currencies / top` | `false / 21:00 / [] / 3` | Отчёт в Discord: по умолчанию выключен, время, валюты (пусто — все), сколько богатейших. |
| `wipe-schedule.enabled / when / maps` | `false / monthly 1 18:00 / [anarchy]` | По умолчанию выключен; дата: `monthly 1 18:00`, `weekly friday 18:00`, `once 2027-01-15 18:00`; карты. |
| `wipe-schedule.currency / amount / warn-minutes` | `"" / 0 / [1440, 60, 10, 1]` | Валюта (пусто — основная); сколько останется у каждого; предупреждения, минут до вайпа. |
| `wipe-schedule.rewards` | `1, 2, 3` | Призы по местам: `money`, `currency`, `items`, `commands`, `text`. |
| `auction.group-items` · `donation-market.group-items` | `true` | Каждый предмет один раз с окном всех его предложений (`true`) или все лоты вперемешку (`false`). [→](GUIDE.ru.md#donation-market) |
| `donation-market.enabled / command / aliases / disabled-maps / currencies / duration-hours / listing-fee-percent / tax / limits / price-limits / announce / announce-from` | `true / dmarket / [rubymarket] / [hub, survival] / [rubies] / 72 / 0 / 5 / 5 / 1–∞ / false / 100` | Донатный маркет: вкл/выкл, команда, валюты, где закрыт, срок лота, сбор, налог и лимиты по правам, границы цены, объявления. [→](GUIDE.ru.md#donation-market) |
| `player-tops.enabled / command / aliases / online-command / online-aliases / disabled-maps / size / same-victim-minutes / count-same-ip / afk-minutes` | `true / topkills / [killtop] / toponline / [playtop] / [hub] / 10 / 30 / false / 5` | Топ убийств и онлайна: вкл/выкл, команды, где не считать, мест в чате, минут до той же жертвы, считать ли один IP, минут AFK. [→](GUIDE.ru.md#player-tops) |
| `top-rewards.activity.enabled / skip-maps / min-kills / min-minutes / broadcast / discord` · `day`, `week`, `wipe`: `enabled / currency / from-treasury / kills / online / commands` | `true / [] / 1 / 30 / true / true` | Награды за эти топы: вкл/выкл, наименьшее число убийств и минут, а для каждого срока — валюта, из казны или нет, призы за 1, 2, 3 место. [→](GUIDE.ru.md#activity-rewards) |
| `traders.hologram` | `true` | Надписи над всеми торговцами сразу: `true` — у каждого своя, `name` — только имена, `none` — ничего. [→](GUIDE.ru.md#labels) |
| `quick-edit.enabled` | `true` | Shift+правый клик по голограмме, жителю, статуе или кейсу открывает карточку редактора (OP или `ibeconomy.quickedit`) |
| `progress-bar.full / empty / full-color / empty-color / length / percent` | `▰ / ▱ / &a / &8 / 10 / true` | Шкала прогресса: символы, цвета, длина, проценты. [→](GUIDE.ru.md#progress-bar) |
| `seasons.clear-frozen` | `true` | Перед любым вайпом вернуть деньги из заявок, ставок, вкладов и наград за голову, отменить старые чеки. |

<!-- 1.5.4 -->
<a id="v154"></a>
## Новое в 1.5.4: настройки в отдельных файлах

Каждый файл начинается с объяснения и примеров на русском и английском. В каждом: `enabled` — включить или выключить, `command` и `aliases` — названия команд, `maps` — [где работает](GUIDE.ru.md#v154-maps).

| | Настройка | По умолчанию | Что делает |
|---|---|---|---|
| `config.yml` | `server-site / site-show` | `""` / `menus, zone-board: true` | адрес сайта; где его показывать |
| `game/jobs.yml` | `jobs.anti-abuse.no-rebuild` | `true` | строитель: одно место оплачивается один раз; за сломанный свой блок столько же следующих без оплаты |
| `config.yml` | `join-kits.window` | `true` | `/ibkit` открывает окно |
| `shops/server-shops.yml` | `guard` | `1.4` | цена покупки не ниже цены продажи × это число |
| `shops/server-shops.yml` | `shops.<shop>.markup` | `5` | во сколько раз купить дороже, чем сдать |
| `game/big-tools.yml` | `work-in-mines / sneak-breaks-one / harder-by` | `false / true / 1.5` | 3×3 в шахтах; на Shift один блок; насколько твёрже может быть соседний |
| `game/ranks.yml` | `salary.enabled / every-minutes` | `true / 30` | зарплата: включена ли, раз в сколько минут игры |
| `game/ranks.yml` | `prefix.min-length / max-length / format` | `2 / 12` | длина и вид своего префикса |
| `game/ranks.yml` | `words.bad / allowed / reserved` |  | плохие слова, исключения, занятые слова |
| `game/zones.yml` | `daily-limit` | `30000` | сколько шахта и лесорубка платят за день |
| `game/zones.yml` | `forest.hits / hit-delay-ms / tree-rest-seconds` | `5 / 250 / 0` | ударов на дерево, самая малая пауза, отдых дерева в секундах |
| `game/zones.yml` | `forest.pay` | `3 … 5` | плата за дерево по породе |
| `game/zones.yml` | `forest.bonus · mine.bonus` | `12, 25 · 250, 40` | премия: за каждое какое дерево (блок), сколько |
| `game/zones.yml` | `board.mode` | `own` | кто рисует табло: `own`, `placeholders`, `off` |
| `shops/buyer.yml` | `upgrades.owner / max-level / percent-per-level / price / price-factor` | `player / 10 / 3 / 2500 / 1.7` | прокачка: чья, сколько уровней, % за уровень, первая цена, рост |
| `shops/buyer.yml` | `auto-sell.maps / every-seconds / hotbar` | `[survival, survival1] / 15 / false` | автопродажа: карты, как часто, трогать ли панель |
| `shops/storage.yml` | `pages / gift-pages / clear-on-wipe` | `6 / … / false` | цена каждой страницы; страницы в подарок; очищать ли при вайпе |
| `shops/storage.yml` | `disabled-maps` | `[hub, lobby, spawn, anarchy]` | карты, где не работает |
| `game/quest-npcs.yml · shops/smith.yml · shops/drinks.yml · shops/announce.yml` | `disabled-maps` | `[hub, lobby, spawn]` | карты, где не работает |
| `shops/smith.yml` | `repair.prices / percent-per-enchant-level` | `40 … 5000 / 5` | цена полной починки по материалу; надбавка за уровень чар, % |
| `shops/smith.yml` | `enchant.prices / max-level / disabled` | `900 … / {} / curses` | цена 1-го уровня; свой предел уровня; что не продаётся |
| `shops/drinks.yml` | `sections.drinks / sections.vapes` | `true / false` | напитки и вейпы; вейпы выключены |
| `shops/announce.yml` | `price / cooldown-minutes / pause-seconds / links` | `1500 / 10 / 60 / false` | цена, минут одному игроку, секунд между любыми двумя, ссылки |
| `game/tops.yml` | `kinds / skip-maps` | `[money, earned, kills, arena, online, clans] / [hub, lobby, spawn]` | вкладки окна; карты, которых нет в списке |
| `game/win-screen.yml` | `places` |  | `case`, `casino`, `lottery`, `buyer`, `daily`, `achievement`, `top`: каждое место отдельно |
| `game/quest-npcs.yml` | `tasks-per-day / pay-factor / percent-per-level / levels` | `4 / 1.6 / 10 / [0, 10, 30, 70, 140]` | просьб в день, плата = цена `/sell` × это, прибавка за уровень, %, доверие на уровни |
| `game/newbie-path.yml` | `enabled / command / hub-hint / join-delay-seconds / remind-minutes / allow-skip` | `true / path / true / 8 / 10 / true` | Путь новичка: включён, команда, подсказка в хабе, через сколько секунд после входа, как часто напоминать, можно ли пропускать шаги. [→](GUIDE.ru.md#newbie-path) |
| `game/newbie-path.yml` | `paths.<map>` |  | Путь карты: карты, шаги (`type`, `target`, `filter`, `name`, `hint`, `icon`, `open`, `reward`) и большой приз `finish` |
| `game/item-transfer.yml` | `enabled / command / aliases` | `true / moveitems / [itemmove]` | Перенос вещей между Анархиями (1.5.8). [→](GUIDE.ru.md#item-transfer) |
| `game/item-transfer.yml` | `price / currency` | `50 / ""` | цена одного переноса для карт без своей цены; пусто — донатная валюта (рубины); или имя любой другой, например `dollars` |
| `game/item-transfer.yml` | `per-day` | `3` | сколько переносов в день у игрока, 0 — без предела |
| `game/item-transfer.yml` | `new-map-days` | `0` | новая Анархия закрыта для переноса столько дней со дня открытия, чтобы богачи её не захватили. 0 — открыта сразу |
| `game/item-transfer.yml` | `combat-seconds / slots` | `15 / 45` | после боя с игроком переносить нельзя столько секунд; сколько стопок влезает в один перенос, 1–45 |
| `game/item-transfer.yml` | `money.enabled / fee-percent / max` | `true / 0 / 0` | кнопка «Взять с собой деньги»; комиссия с денег, %; больше этой суммы за один перенос нельзя, 0 — без предела |
| `game/item-transfer.yml` | `blocked` | `*SHULKER_BOX, *CHEST, BARREL, *BUNDLE` | что переносить нельзя; `*` — любые буквы: `"*SHULKER_BOX"` |
| `game/item-transfer.yml` | `private-blocks` | `false` | `true` — блоки приватов («Железный приват» и остальные) можно переносить. Сначала нельзя: на новой карте приват крафтят или покупают заново. Обычные блоки железа, золота и алмазов блоками приватов не считаются и переносятся |
| `game/item-transfer.yml` | `maps.<map>` | `{}` | `price`, `enabled`, `name`, `icon`, `opened` |
| `pvp/arenas.yml` | `enabled / command / maps` | `true / arena / []` | PvP-арены; `maps` — Где работает (1.6.0). [→](GUIDE.ru.md#pvp-arena) |
| `pvp/arenas.yml` | `arenas.<id>.reward` | `money: 100` | награда за убийство: деньги, другая валюта, вещи, команды |
| `pvp/arenas.yml` | `arenas.<id>.entry / points` | `random / []` | Где появляется игрок: в случайном месте внутри или в точках, которые вы отметили сами |
| `pvp/arenas.yml` | `arenas.<id>.protect-seconds` | `5` | Защита после входа, секунд: сколько секунд новичка на арене не бьют; 0 — без защиты |
| `pvp/arenas.yml` | `arenas.<id>.keep-items / keep-levels` | `false / true` | Вещи остаются после смерти · Уровни остаются после смерти: `keep-items`: выключено — вещи достаются тому, кто убил, включите — остаются всегда; `keep-levels`: то же для уровней |
| `pvp/arenas.yml` | `arenas.<id>.entry-price` | `0` | Цена входа: 0 — бесплатно; деньги уходят в казну |
| `pvp/arenas.yml` | `arenas.<id>.allow` | `[pearl, golden-apple, …]` | Что можно: жемчуг, яблоки, зелья, напитки, тотемы, щиты, луки, кристаллы, трезубцы, булавы, удочки. Плоды хоруса, элитры и полёт сначала запрещены |
| `pvp/arenas.yml` | `arenas.<id>.forbidden` | `[]` | Ещё запрещённые предметы: любые предметы, например `NETHERITE_*` или `FIREWORK_ROCKET` |
| `pvp/arenas.yml` | `arenas.<id>.closed` | `true` | Внутрь только через вход: пешком не войти, только через вход |
| `pvp/arenas.yml` | `blocked-commands` | `[sethome, tpa, back, …]` | Какие команды нельзя на арене: не работают на арене, даже когда боя нет: дом (`sethome`), вызов друзей (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, починка. Список меняется; `sethome` закрывает и `/cmi sethome`. В общих настройках арен |
| `pvp/arenas.yml` | `arenas.<id>.roof / dome-height` | `flat / 0` | Крыша ограды · Высота купола: плоская крыша — на высоте стен. Купол начинается от верха стен у края и плавно поднимается к середине: стены до 85, высота купола 16 — в середине 101. 0 — высоту посчитает сам. Готовая ограда перестроится сама через несколько секунд |
| `pvp/arenas.yml` | `same-victim-per-day / count-same-ip` | `10 / false` | защита от накрутки: одна и та же жертва считается 10 раз в день, игроки с одного адреса не считаются вовсе |
| `pvp/arenas.yml` | `board.enabled / mode / title / lines / duel-title / duel-lines` | `true / own / …` | Табло на арене и TAB. [→](GUIDE.ru.md#arena-board) |
| `pvp/duels.yml` | `enabled / command / maps` | `true / duel / []` | Дуэли на ставку; `maps` — Где работает (1.6.0). [→](GUIDE.ru.md#duels) |
| `pvp/duels.yml` | `currency / min-stake / max-stake / default-stake / step / tax-percent` | `"" / 0 / 100000 / 0 / 500 / 5` | Наименьшая ставка; Наибольшая ставка; Ставка сначала; Шаг кнопок; В казну, % |
| `pvp/duels.yml` | `accept-seconds / start-seconds / max-minutes / return-seconds / on-common-arena / allow-same-ip / protect` | `60 / 5 / 5 / 10 / true / false / true` | Время на ответ, секунд; Отсчёт перед боем, секунд; Самый долгий бой, минут; Вернуть с арены через, секунд; Нет арены дуэлей — драться на обычной; Разрешить с одного адреса; Чужие не вмешиваются |
| `pvp/duels.yml` | `idle-minutes / leave-seconds` | `2 / 5` | Никто не бьёт: ничья через, минут; Секунд на выход, пока не дрались |
| `pvp/trap.yml` | `enabled / command` | `true / trap` | Трапка: куб из обсидиана (1.6.0). [→](GUIDE.ru.md#trap) |
| `pvp/trap.yml` | `seconds / cooldown-seconds / size` | `10 / 30 / 5` | Сколько секунд стоит; Снова можно через, секунд; Сторона куба, блоков (5 — внутри 3×3, 7 — внутри 5×5) |
| `pvp/trap.yml` | `block / item / glow` | `OBSIDIAN / NETHERITE_SCRAP / true` | Блок куба; Предмет в руке; Светится |
| `pvp/trap.yml` | `recipe.enabled / amount / grid` | `true / 1 / 9 × item` | в центре незеритовый обломок, сверху и снизу алмазные блоки, слева и справа жемчуг Края, по четырём углам обсидиан. Игроки видят рецепт по команде `/trap`. |
| `pvp/battle-items.yml` | `enabled / command / maps / in-safe-zones` | `true / battleitems / [] / false` | Предметы для боя; `maps` — Где работает; Там, где бой запрещён (1.6.0). [→](GUIDE.ru.md#battle-items) |
| `pvp/battle-items.yml` | `auction-only` | `true` | Продавать только на аукционе |
| `pvp/battle-items.yml` | `items.<id>.item / name / glow / cooldown-seconds / radius` | `ENDER_EYE / … / true / 45 / 10` | Предмет в руке; Название; Светится; Снова можно через, секунд; Радиус, блоков |
| `pvp/battle-items.yml` | `items.<id>.effects / fire-seconds / freeze-seconds` | `[…] / 8 / 3` | Эффекты; Горят, секунд; Застывают на, секунд |
| `pvp/battle-items.yml` | `items.<id>.stats` | `attack_damage, max_health, armor, armor_toughness, movement_speed, attack_speed` | Талисманы и сферы держат в левой руке (клавиша F), они действуют, пока там; одновременно — один. |
| `pvp/battle-items.yml` | `items.<id>.recipe.enabled / amount / grid` | `true / 1 / 9 × item` | Можно скрафтить; Сколько получается |
| `pvp/combat.yml` | `enabled / command / maps` | `true / pvp / []` | Режим боя; `maps` — Где работает (1.6.0). [→](GUIDE.ru.md#combat-mode) |
| `pvp/combat.yml` | `seconds` | `15` | сколько секунд длится бой |
| `pvp/combat.yml` | `block-commands / allowed-commands` | `true / [msg, m, r, reply, tell, w, pm]` | запрещать команды; какие можно |
| `pvp/combat.yml` | `no-flight / no-elytra` | `true / false` | выключать полёт; запрещать элитры |
| `pvp/combat.yml` | `action-bar / health-bar` | `true / true` | время над панелью; после вашего удара на `hit-seconds` секунд: ник, сердечки и урон, `Steve ❤❤❤❤❤ (-3.5)` |
| `pvp/combat.yml` | `hit-seconds` | `2` | Сколько показывать, секунд |
| `pvp/combat.yml` | `top-bar` | `false` | здоровье соперника ещё и полосой вверху; сначала выключено, верх — для босса |
| `pvp/combat.yml` | `quit-is-death` | `true` | вышел в бою — погиб |
| `pvp/combat.yml` | `kill-messages / messages` | `true / [{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | свои сообщения об убийстве: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `pvp/combat.yml` | `newbie-minutes` | `30` | новичка не бьют первые 30 минут его игры на сервере; сам снимает защиту командой `/pvpmode on`; 0 — выключить |
| `pvp/combat.yml` | `cooldowns` | `only-in-combat: true · enchanted-apple: 20 · golden-apple: 0` | пауза между зачарованными яблоками 20 секунд, между золотыми — нет |
| `pvp/combat.yml` | `toggle.enabled` | `false` | игрок сам выключает себе PvP командой `/pvpmode off`. Выключено, нужно ещё право `ibeconomy.pvp.toggle` |
| `pvp/combat.yml` | `enchanted-apple-recipe` | `false` | крафт зачарованного золотого яблока: яблоко и 8 золотых блоков. В самой игре такого крафта нет, поэтому сначала выключено |
| `events/airdrop.yml` | `enabled / maps` | `true / []` | События: аирдроп; `maps` — Где работает (1.6.0). [→](GUIDE.ru.md#airdrop) |
| `events/airdrop.yml` | `schedule` | `true` | приходить самому; `false` — только кнопкой админа и командой |
| `events/airdrop.yml` | `every-minutes / spread-minutes` | `120 / 30` | раз в сколько минут и сколько ещё добавить случайно, чтобы время не угадали |
| `events/airdrop.yml` | `min-players` | `2` | сколько игроков должно быть на карте; меньше — событие подождёт |
| `events/airdrop.yml` | `days / from / to` | `[] / 00:00 / 23:59` | дни недели и часы по времени сервера; пусто — каждый день |
| `events/airdrop.yml` | `worlds` | `[]` | в каких мирах карты; пусто — в обычном |
| `events/airdrop.yml` | `min-distance / max-distance` | `100 / 1500` | как далеко от спавна мира падает, в блоках |
| `events/airdrop.yml` | `open-after-seconds / stay-minutes` | `300 / 10` | через сколько откроется и сколько стоит открытым |
| `events/airdrop.yml` | `tell-place / beam` | `true / true` | писать координаты в чат; луч над ящиком. Выключите первое — игроки будут искать по лучу |
| `events/airdrop.yml` | `list.<id>.items / max-items` | `… / 9` | у каждого вида: что лежит, с каким шансом, сколько разных вещей (`min-items`, `max-items`) |
| `events/airdrop.yml` | `call` | `enabled: false · currency: rubies · price: 100 · cooldown-minutes: 60` | игрок сам вызывает аирдроп за рубины кнопкой в `/mapevents`. Сначала выключено |
| `events/secret-trader.yml` | `enabled / maps` | `true / []` | События: тайный торговец; `maps` — Где работает (1.6.0). [→](GUIDE.ru.md#secret-trader) |
| `events/secret-trader.yml` | `place` | `random` | `random` — случайное место, `spots` — одно из ваших |
| `events/secret-trader.yml` | `spots` | `[]` | ваши места: встаньте и нажмите кнопку, и так сколько угодно раз |
| `events/secret-trader.yml` | `hint` | `area` | что пишет чат: `exact` — точно, `area` — примерно, `none` — ничего |
| `events/secret-trader.yml` | `stay-minutes` | `15` | сколько минут стоит |
| `events/secret-trader.yml` | `goods-count` | `5` | сколько разных товаров берёт с собой из всего списка |
| `events/secret-trader.yml` | `goods` | `…` | `stock` — сколько штук у него всего, `per-player` — сколько может купить один игрок, `weight` — чем больше, тем чаще попадается |
| `events/contests.yml` | `enabled / command / maps` | `true / contest / []` | События: соревнования; `maps` — Где работает (1.6.0). [→](GUIDE.ru.md#contests) |
| `events/contests.yml` | `list.<id>.type: fish` | | пойманная рыба |
| `events/contests.yml` | `list.<id>.type: ore` | | добытая руда |
| `events/contests.yml` | `list.<id>.type: wood` | | срубленное дерево |
| `events/contests.yml` | `list.<id>.type: mobs` | | убитые мобы |
| `events/contests.yml` | `list.<id>.type: harvest` | | собранный спелый урожай |
| `events/contests.yml` | `boss-bar / bar-color / min-score / prizes` | `false / YELLOW / 1 / …` | Полоса вверху экрана; Призы за три места |
| `events/boss.yml` | `enabled / min-players` | `true / 0` | События: босс; Игроков онлайн, не меньше. [→](GUIDE.ru.md#boss) |
| `events/boss.yml` | `arenas` | `[all]` | на каких аренах: `[all]` — на всех, `[pvp-1, pvp-2]` — на этих, пусто — нигде |
| `events/boss.yml` | `list.<id>.mob / health / damage / speed / size` | `WITHER_SKELETON / 600 / 9 / 0.28 / 2` | какой моб, сколько здоровья, как бьёт, как быстро ходит и какого размера |
| `events/boss.yml` | `list.<id>.money` | `20000` | деньги на всех, делятся по урону |
| `events/boss.yml` | `min-damage-percent` | `1` | кто нанёс меньше этого процента, награду не получит |
| `events/boss.yml` | `start-on` | `all` | `all` — на всех отмеченных сразу, `random` — каждый раз на одной из них |
| `events/boss.yml` | `no-pvp` | `false` | пока босс жив, игроки на арене друг друга не бьют, чтобы сражаться с ним вместе; `false` — бьют, как всегда |
| `events/boss.yml` | `list.<id>.abilities` | `[lightning, shockwave, minions, rage]` | приёмы: молнии, отбросить, притянуть, поджечь, отравить, позвать слуг, ярость в конце боя |
| `events/boss.yml` | `list.<id>.ability-seconds` | `10` | раз в сколько секунд приём |
| `events/death-chest.yml` | `enabled / arenas / start-on / min-players` | `true / [all] / random / 2` | Сундук смерти; На каких аренах (1.6.0). [→](GUIDE.ru.md#death-chest) |
| `events/death-chest.yml` | `every-minutes / open-after-seconds / stay-minutes / list` | `180 / 120 / 5 / …` | Раз в сколько минут; Откроется через, секунд; Стоит, минут |
| `events/courier.yml` | `enabled / command / maps` | `true / courier / []` | Курьер; `maps` — Где работает (1.6.0). [→](GUIDE.ru.md#courier) |
| `events/courier.yml` | `pay` | `base: 100 · per-100-blocks: 200 · max: 5000` | `base` платят всегда, `per-100-blocks` — за каждые 100 блоков, `max` — не больше этого |
| `events/courier.yml` | `min-distance / max-distance` | `150 / 600` | как далеко бывает получатель |
| `events/courier.yml` | `time` | `base-seconds: 60 · seconds-per-100-blocks: 30` | сколько даётся времени: `base-seconds` и ещё `seconds-per-100-blocks` |
| `events/courier.yml` | `per-day` | `5` | сколько посылок в день; 0 — сколько угодно |
| `events/courier.yml` | `lose-on-teleport / lose-on-death` | `true / true` | терять посылку при телепорте и при смерти |
| `game/windows.yml` | `<window>.title / title-color / frame / frame-lore / fill / fill-lore` | `…` | Свой вид новых окон (1.6.0). [→](GUIDE.ru.md#window-looks) |
| `config.yml` | `map-events.enabled / command / aliases` | `true / mapevents / []` | выключить и включить себе PvP (1.6.0). [→](GUIDE.ru.md#event-schedule) |
| `clans/clans.yml` | `kit.every-hours / member-hours / levels` | `24 / 24 / 2, 3, 5, 6` | набор клана: как часто, сколько часов пробыть в клане, вещи по уровням |

<!-- /1.5.4 -->
<a id="prices-and-shop"></a>
## shops/prices.yml и shops/shop.yml

**shops/prices.yml** — `default:` цены на всех картах (`WHEAT: 2`); `maps: <карта>:` свои цены для карты, `0` — там не покупается. Предметы не из списка не покупаются. Названия — материалы Minecraft.

**shops/shop.yml** — `rows` меню, затем `items.<id>`: `slot`, `icon`, `name`, `lore`, `price`, `currency` (`""` — `donation-shop.currency`), `commands` (консоль, `%player%`), `permission` (кто может купить), `once` (`true` — одна покупка на игрока). Тексты на языке игрока: `{t:ключ}` — строка из `lang/*.yml`, `{key:<шаблон>}` — название ключа от этого кейса. Ключи от кейсов в магазине — предметом (`... 1 item`). С 1.3.4 то же самое разложено по картам в `shops.<карта>` (`hub`, `default`, свои), у каждого магазина `title`, `rows` и `delivery` (`map` / `now`); у товара можно задать свой `delivery`. С 1.3.5: магазины с любым именем (`map:`, `permission`, `permission-name`, `hide-locked`, `discounts`) и поля товара `permission-name`, `owned-permission`, `discounts` — см. гайд.
