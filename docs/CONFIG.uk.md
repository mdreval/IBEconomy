# IB Economy — довідник з налаштувань

[English](CONFIG.md) · [Русский](CONFIG.ru.md) · **Українська** · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

Усі налаштування плагіна за розділами, простими словами. Назад до [README](README.uk.md).

## Зміст

- [Перед початком](#before-you-start)
- [Файли плагіна](#files-of-the-plugin)
- [Основне: мова, хто зберігає гроші, карти, база даних](#basics)
- [Перекази, топ, нагороди](#transfers-top-rewards)
- [Банкноти, банк, обмін](#banknotes-bank-exchange)
- [Discord, резервні копії, меню адміна, спільні рахунки, захист, веб-панель](#service)
- [Скарбниця і податки](#treasury-and-taxes)
- [Кредити, вклади, скасування операцій, статистика](#loans-deposits-undo-stats)
- [Втрата при смерті, нагорода за голову, щоденна нагорода, лотерея, монетка](#pvp-and-games)
- [Продаж, донат-магазин, підписки, монети, клани](#selling-and-shops)
- [Discord-бот, сповіщення, ліміти, донат, меню переказу, обмін речами](#bot-notifications-trade)
- [Таблички, голограми, публічний топ, привітання, оновлення](#signs-holograms-greeting)
- [Назви команд](#command-names)
- [Сезони, гроші між картами, продаж регіонів](#seasons-maps-realty)
- [Заробіток і шахти](#earnings-and-mines)
- [Податок на дохід, цілі, реферали, страховка, позики гравцям, захист від твінків, промокоди, Bedrock](#more-features)
- [Нагороди за топ](#top-rewards)
- [Привати блоками](#block-privates)
- [Торговці (NPC)](#traders)
- [Кейси](#cases)
- [Казино](#casino)
- [Аукціон і пошта](#auction)
- [Завдання](#quests)
- [Сезонний пропуск](#season-pass)
- [Економічні івенти](#economy-events)
- [Головне меню](#main-menu)
- [Нове в 1.5.0: заявки, біржа, магазини, скриня-скупник, платні команди, голоси](#v150)
- [Нове в 1.5.4: налаштування в окремих файлах](#v154)
- [Акції магазину й ціни /sell](#promotions)
- [Файли валют](#currency-files)
- [shops/prices.yml і shops/shop.yml](#prices-and-shop)

<a id="before-you-start"></a>
## Перед початком

- Загальні налаштування та вимикачі всіх функцій лежать у `plugins/IBEconomy/config.yml`. Налаштування великих функцій — у своїх файлах: [список](#config-files). Відкривайте їх будь-яким текстовим редактором (Notepad++, VS Code) і зберігайте в UTF-8.
- Після змін введіть `/ibe reload` (або перезапустіть сервер). Налаштування мережі й назви команд діють лише після перезапуску.
- **Правила YAML.** Відступи лише пробілами, не табуляцією; тримайте такий самий відступ, як у сусідніх рядків. Текст зі спецсимволами — у лапках: `name: "&6Монета"`. Список — `[a, b, c]` або по одному `- пункт` на рядок. `{}` і `[]` означають «порожньо».
- **Карти.** Багато налаштувань приймають карту. Можна писати групу (`survival_group`), коротке ім'я (`survival`) або будь-який світ цієї карти.
- **Валюта.** `currency: ""` — основна валюта (зазвичай долари). Інакше пишіть id валюти — ім'я файлу в `currencies/` (`rubies`).
- **Кольори.** У назвах і текстах працюють `&a`, `&6`, `&l` та інші.
- **Будь-яку функцію можна вимкнути** через `enabled: false` у її розділі.
- **Оновлення самі виправляють файл.** Якщо випадково видалити цілий розділ, під час наступного запуску він повернеться в кінець файлу зі значеннями за замовчуванням. Видалені карти приватів, види блоків, ефекти та ваші валюти не повертаються — це ваше рішення.
- `config-version` на початку файлу — версія файлу. Не змінюйте її: за нею плагін робить разові оновлення (наприклад, один раз дописує нові налаштування).
- Хочете повернути розділ до стандартних налаштувань? Видаліть його файл (наприклад, `economy/bank.yml`) і перезапустіть сервер: створиться новий, зі стандартними значеннями й коментарями. Якщо зникне сам `config.yml`, плагін поверне його з останньої справної копії в `backups/config/`.

<a id="files-of-the-plugin"></a>
## Файли плагіна

| Файл | Що це |
|---|---|
| `config.yml` | Загальні налаштування, невеликі функції, вимикачі всіх функцій. |
| `currencies/*.yml` | По файлу на валюту: `dollars.yml`, `rubies.yml`. Див. [Файли валют](#currency-files). |
| `lang/*.yml` | Усі повідомлення 10 мовами. Будь-який текст можна змінити; відсутні рядки дописуються під час запуску. |
| `shops/prices.yml` | Ціни для `/sell` і табличок `[SellAll]`. |
| `shops/shop.yml` | Товари донат-магазину `/donateshop`. |
| `game/mines.yml`, `holograms/holograms.yml`, `game/goals.yml` | Шахти, голограми й цілі сервера, створені в грі. Можна правити вручну і робити `/ibe reload`. |
| `holograms/holograms-templates.yml`, `shops/traders-templates.yml`, `shops/traders.yml` | Шаблони голограм (тексти, кольори, анімації) · торговці, їхні товари і заготовки. `traders-state.yml` зберігає запас. Заготовки — `shops/traders-templates.yml`, поставлені торговці — `shops/traders.yml`. |
| `cases/cases-templates.yml`, `cases/cases.yml` | Шаблони кейсів (призи, ціни, привілеї, магічні тотеми) · поставлені кейси. |
| `data.db` | База SQLite (баланси, історія, привати...). Не редагувати. |
| `backups/` | Резервні копії балансів `balances-<дата>.csv`. |
| `backups/full-….zip` | Повна резервна копія (1.6.0). [→](GUIDE.uk.md#full-backup) |
| `events/*.yml`, `pvp/*.yml` | Нове в 1.6.0: з чого почати. [→](GUIDE.uk.md#v160) |
| `web-token.txt` | Токен входу у веб-панель. |
| `admin-actions.log` | Журнал дій адмінів, заморожень і тривог щодо твінків. |

<a id="config-files"></a>
### Де лежить кожен розділ

У цьому довіднику налаштування пишеться разом із розділом: `bank.afk-minutes` — це рядок `afk-minutes` у розділі `bank`. За першим словом видно, який файл відкрити. Вимикач розділу, наприклад `bank.enabled`, — у `config.yml`. Розділи, яких немає в таблиці, теж у `config.yml`.

| Розділ | Файл | Що це |
|---|---|---|
| `bank` | `economy/bank.yml` | Банк |
| `loans` | `economy/loans.yml` | Кредити |
| `term-deposits` | `economy/term-deposits.yml` | Вклади |
| `treasury` | `economy/treasury.yml` | Скарбниця сервера |
| `auto-balance` | `economy/auto-balance.yml` | Автобаланс |
| `economy-events` | `economy/economy-events.yml` | Економічні івенти |
| `map-transfer` | `economy/map-transfer.yml` | Гроші між картами |
| `earnings` | `economy/earnings.yml` | Гроші за мобів і руду |
| `command-costs` | `economy/command-costs.yml` | Платні команди |
| `subscriptions` | `economy/subscriptions.yml` | Регулярні платежі |
| `auction` | `shops/auction.yml` | Аукціон |
| `market` | `shops/market.yml` | Біржа |
| `donation-market` | `shops/donation-market.yml` | Донатний маркет |
| `orders` | `shops/orders.yml` | Заявки |
| `sell` | `shops/sell.yml` | Продаж серверу |
| `sell-chests` | `shops/sell-chests.yml` | Скриня-скупник і жезл |
| `signs` | `shops/signs.yml` | Таблички-магазини |
| `player-shops` | `shops/player-shops.yml` | Вітрина й пошук магазинів |
| `donations` | `shops/donations.yml` | Поповнення з сайту |
| `traders` | `shops/traders-settings.yml` | Торговці |
| `jobs` | `game/jobs.yml` | Професії |
| `quests` | `game/quests.yml` | Завдання |
| `pass` | `game/pass.yml` | Сезонний пропуск |
| `daily` | `game/daily.yml` | Нагорода дня |
| `playtime-rewards` | `game/playtime-rewards.yml` | Нагорода за час у грі |
| `boosters` | `game/boosters.yml` | Бустери |
| `mines` | `game/mines-settings.yml` | Шахти |
| `casino` | `game/casino.yml` | Казино |
| `contracts` | `game/contracts-settings.yml` | Контракти сервера |
| `votes` | `game/votes.yml` | Нагороди за голоси |
| `private-blocks` | `land/private-blocks.yml` | Привати блоками |
| `realty` | `land/realty.yml` | Нерухомість |
| `menu` | `interface/menu.yml` | Головне меню |
| `menu-items` | `interface/menu-items.yml` | Предмети-меню |
| `custom-menus` | `interface/custom-menus.yml` | Свої меню |
| `holograms` | `holograms/holograms-settings.yml` | Голограми |
| `player-tops` | `holograms/player-tops.yml` | Топ вбивств та онлайну |
| `top-statues` | `holograms/top-statues.yml` | Статуї топу |
| `top-rewards` | `holograms/top-rewards.yml` | Призи топу |
| `public-top` | `holograms/public-top.yml` | Топ на сайті |
| `cases` | `cases/cases-settings.yml` | Кейси |
| `clan-system` | `clans/clan-system.yml` | Клани |
| `web-panel` | `admin/web-panel.yml` | Веб-панель |
| `dupe-watch` | `admin/dupe-watch.yml` | Пошук дюпу |
| `wipe-schedule` | `admin/wipe-schedule.yml` | Вайп грошей за розкладом |
| `join-message` | `admin/join-message.yml` | Привітання |
| `commands` | `admin/commands.yml` | Назви команд |

<a id="basics"></a>
## Основне: мова, хто зберігає гроші, карти, база даних

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `config-version` | `1` | Версія файлу. Не змінювати. |
| `language` | `en` | Мова повідомлень: `en ru uk de es fr pl pt tr zh`. |
| `use-player-language` | `true` | Кожен гравець бачить повідомлення мовою свого клієнта Minecraft; консоль — мовою `language`. |
| `startup-banner` | `true` | Логотип IB Economy в консолі під час запуску: версія, сховище, валюти, функції. `false` — один короткий рядок. |
| `economy-provider` | `ibeconomy` | Хто зберігає гроші. `ibeconomy` — цей плагін (рекомендовано), він реєструється у Vault і бере собі `/balance /pay /baltop`. Ім'я плагіна (`CMI`, `Essentials`, `XConomy`...) — основну валюту зберігає він, а IB Economy через Vault додає свої валюти й функції. `auto` — інший плагін економіки, якщо знайдено. |
| `external-mode.disable-own-balance-commands` | `true` | Коли гроші зберігає інший плагін, наші `/balance /pay /baltop /paytoggle /eco` не реєструються, щоб не заважати його командам. |
| `world-groups` | `{}` | Карти. Світи однієї групи мають спільний баланс: `survival_group: [survival, survival_nether, survival_the_end]`. Світи, яких немає в списку, — група `default`. Не перейменовуйте групу, на якій уже є гроші. |
| `group-names` | `{}` | Назви карт для гравців: `survival_group: "Виживання"` або за мовами (`en: "Anarchy"`, `uk: "Анархія"`). |
| `no-income-maps` | `[hub]` | на цих картах гроші за картами не заробити: `/sell` і sell all, таблички продажу, торговці без своєї карти, моби й руда, обмін у долари, кредит, обготівкування чеків, промокоди на долари, банк і строкові вклади. Рубіни (спільна валюта) не обмежуються. `[]` — без обмеження. [Хаб і закриті карти](GUIDE.uk.md#map-limits) |
| `storage.type` | `sqlite` | `sqlite` — файл `data.db`, нічого налаштовувати не треба. `mysql` — MySQL/MariaDB (потрібно для мережі серверів). |
| `storage.mysql.host / port / database / user / password` | `localhost / 3306 / minecraft / root / ""` | Підключення до MySQL. |
| `storage.mysql.parameters` | `useSSL=false&characterEncoding=utf8` | Додаткові параметри підключення. |
| `storage.mysql.pool-size` | `4` | Скільки з'єднань тримати відкритими. |
| `storage.table-prefix` | `ibeco_` | Префікс таблиць плагіна. |
| `storage.autosave-seconds` | `5` | Як часто змінені баланси записуються в базу. Під час вимкнення сервера записується все. |
| `storage.offline-cache-minutes` | `5` | Скільки хвилин баланси офлайн-гравців тримаються в пам'яті після використання. |
| `history.enabled` | `true` | Записувати кожну операцію (хто, скільки, де, за що) для `/history` і `/eco history`. |
| `history.keep-days` | `90` | Скільки днів зберігати історію. |
| `format.thousands-separator` | `" "` | Роздільник тисяч: `1 500`. |
| `format.decimal-separator` | `"."` | Десятковий роздільник: `1 500.50`. |

**Мережа серверів** (`network`). Один сервер — залиште `enabled: false` і нічого не чіпайте. Кілька серверів за BungeeCord/Velocity зі спільними грошима: на кожному `storage.type: mysql` з однією базою, `network.enabled: true`, своє `server-name`, однакові `currencies/` і `world-groups`. Потрібен перезапуск. По кроках, з готовими прикладами на три сервери: [гайд по мережі](NETWORK.uk.md).

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `network.enabled` | `false` | Увімкнути режим мережі. |
| `network.server-name` | `""` | Унікальне ім'я цього сервера (`survival`, `skyblock`). |
| `network.sync` | `database` | Як сервери дізнаються про зміни: `database` (таблиця `ibeco_sync`, нічого ставити не треба, затримка близько `poll-millis`) або `redis` (миттєво, потрібен Redis). |
| `network.poll-millis` | `500` | Як часто перевіряти базу в режимі `database`. |
| `network.run-global-tasks` | `true` | Податки, лотерея, вклади та інші спільні завдання. Залиште `true` всюди: один сервер обирається сам, а якщо він вимкнеться, його замінить інший. `false` — цей сервер ніколи їх не виконує. |
| `network.redis.host / port / username / password / channel` | `localhost / 6379 / "" / "" / ibeconomy` | Підключення до Redis; `username` — лише для Redis 6+ з ACL. |

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `hooks.vault` | `true` | Реєструватися у Vault (основна валюта). |
| `hooks.vault-unlocked` | `true` | Реєструватися у VaultUnlocked (усі валюти). |
| `hooks.route-transfers-to-sender-group` | `true` | Коли магазин або ринок переказує гроші від гравця гравцю через Vault, отримувач отримує їх на карті відправника. |

<a id="transfers-top-rewards"></a>
## Перекази, топ, нагороди

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `pay.offline-income-message` | `true` | Під час входу сказати, скільки грошей надійшло, поки гравця не було. |
| `pay.confirm-above` | `10000` | Перекази від цієї суми потребують підтвердження в меню. `0` — ніколи. |
| `pay.requests` | `true` | `/payrequest` — попросити в гравця гроші (кнопки «Оплатити» / «Відмовити»). |
| `pay.min-playtime-minutes` | `60` | Віддавати гроші (`/pay`, банкноти, спільні рахунки) можна лише після стількох хвилин гри. Захист від свіжих твінків. `0` — без обмеження. `ibeconomy.bypass.playtime` знімає обмеження. |
| `top.size` | `100` | Скільки гравців зберігає топ. |
| `top.refresh-seconds` | `60` | Як часто перераховується топ. |
| `top.menu` | `true` | `/baltop` відкриває меню з головами; `false` — текст у чат. |

**Нагорода за онлайн** (`playtime-rewards`): гроші кожні N хвилин активної гри; час в AFK не рахується.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `enabled` | `true` | Увімк/вимк. |
| `interval-minutes` | `30` | Як часто видається нагорода. |
| `disabled-maps` | `[hub]` | Карти, де час не рахується. |
| `afk-minutes` | `5` | Хто нічого не робив довше — в AFK. |
| `mode` | `best` | `best` — лише найбільша нагорода, на яку є право; `all` — усі відповідні. |
| `rewards.<ім'я>.permission` | `""` / `ibeconomy.reward.vip` | Хто отримує нагороду. Порожньо — усі. Можна будь-яке ім'я права. |
| `rewards.<ім'я>.currency` | `""` | Валюта нагороди. |
| `rewards.<ім'я>.amount` | `50` / `100` | Сума. |
| `rewards.<ім'я>.commands` | `[]` | Команди консолі під час видачі, `%player%` — нік. |
| `rewards.<ім'я>.maps` | `[]` | Лише на цих картах (порожньо — скрізь). Так карти платять різні суми. |

<a id="banknotes-bank-exchange"></a>
## Банкноти, банк, обмін

**Банкноти** — `/withdraw <сума> [валюта]` перетворює гроші на предмет; правий клік обготівковує. Кожна банкнота спрацьовує один раз, дублікат — ні.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `banknotes.enabled` | `true` | Увімк/вимк. |
| `banknotes.material` | `PAPER` | Предмет банкноти. |
| `banknotes.minimum` | `1` | Мінімальна банкнота. |
| `banknotes.same-map-only` | `true` | Обготівковується лише на карті, де виписана, — гроші анархії не потраплять на виживання. |
| `banknotes.personal` | `true` | `/withdraw <сума> [валюта] <гравець>` — обготівкувати може лише цей гравець (`ibeconomy.banknote.personal`). |

**Банк** — `/bank`: вклад з відсотками. Гроші в банку не витрачаються магазинами й `/pay`.

Файли: `economy/bank.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `bank.enabled` | `true` | Увімк/вимк. |
| `bank.currency` | `""` | Валюта банку. |
| `bank.interest-interval-minutes` | `60` | Як часто нараховуються відсотки. |
| `bank.interest-only-online` | `true` | Відсотки лише тим, хто в грі. |
| `bank.afk-minutes` | `5` | AFK-гравці відсотків не отримують. `0` — отримують усі. |
| `bank.levels.<n>.capacity` | `10000 / 50000 / 250000` | Скільки вміщує рівень. |
| `bank.levels.<n>.interest-percent` | `0.2 / 0.3 / 0.4` | Відсоток за одне нарахування. |
| `bank.levels.<n>.max-interest` | `20 / 150 / 400` | Максимум одного нарахування (`0` — без межі). |
| `bank.levels.<n>.upgrade-cost` | `0 / 5000 / 25000` | Ціна рівня (`/bank upgrade`). Нові рівні додаються так само. |

**Обмін** — `/exchange <з> <в> <сума>`.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `exchange.enabled` | `true` | Увімк/вимк. |
| `exchange.fee-percent` | `0` | Комісія у відсотках (до скарбниці). |
| `exchange.rates` | `rubies-dollars: 100` | `a-b: N` означає 1 a = N b. Працюють лише вказані напрямки. Не дозволяйте обмін в обидва боки між валютою «за картами» і спільною, інакше через неї гроші підуть між картами. |
| `exchange.credit-maps` | `[]` | Карти для кнопок під час обміну в хабі (`no-income-maps`): `/exchange` там питає в чаті, на яку карту зарахувати долари, як `/daily`; можна й одразу `/exchange rubies dollars 5 virus`. `[]` — усі карти, крім `no-income-maps`. |

<a id="service"></a>
## Discord, резервні копії, меню адміна, спільні рахунки, захист, веб-панель

Файли: `admin/web-panel.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `discord.enabled` | `false` | Сповіщення в канал Discord через webhook. |
| `discord.webhook-url` | `""` | Налаштування каналу → Інтеграції → Вебхуки → скопіювати URL. |
| `discord.large-transfer` | `10000` | Повідомляти про перекази від цієї суми. |
| `discord.admin-actions` | `true` | Повідомляти про видачу/зняття/встановлення адміном, вайпи, імпорт. |
| `discord.donations` | `true` | Повідомляти про поповнення донату. |
| `backups.every-hours` | `24` | Автокопія балансів кожні N годин (`0` — лише вручну, `/ibe backup`). |
| `backups.keep` | `7` | Скільки останніх копій зберігати. Відновити: `/ibe restore <файл>`. |
| `backups.full` | `true` | повна копія разом з балансами (1.6.0). [→](GUIDE.uk.md#full-backup) |
| `backups.full-keep` | `5` | скільки таких зберігати |
| `backups.history-days` | `30` | за скільки днів брати історію операцій, 0 — усю |
| `backups.files-in-mysql` | `true` | тримати копію файлів плагіна в самій базі MySQL (1.6.0). [→](GUIDE.uk.md#mysql-files) |
| `admin-menu.step` | `100` | `/ibe players`: сума одного кліку; Shift — ×10. |
| `shared-accounts.enabled` | `true` | `/account` — рахунок клану, міста або команди; учасники кладуть і знімають. |
| `shared-accounts.max-per-player` | `3` | Скільки рахунків може створити один гравець. |
| `protection.enabled` | `true` | Стежить за гравцями, які надто швидко отримують багато грошей, і попереджає адмінів (`ibeconomy.protection.alerts`) і Discord. |
| `protection.window-minutes` | `10` | Вікно перевірки у хвилинах. |
| `protection.freeze` | `false` | `true` — одразу заморожувати такого гравця (без переказів, банкнот, обміну й зняття з банку) до `/ibe unfreeze <гравець>`. |
| `protection.limits.<валюта>` | `dollars: 100000`, `rubies: 1000` | Поріг за вікно. Валюти без рядка не перевіряються. |
| `web-panel.enabled` | `false` | Веб-сторінка для адміна (лише перегляд): підсумки, топ, пошук гравця, історія, статистика. |
| `web-panel.bind` | `0.0.0.0` | `127.0.0.1` — лише ця машина (через SSH-тунель). |
| `web-panel.port` | `8765` | Порт; відкрийте його в хостингу. |
| `web-panel.token` | `""` | Токен входу; порожньо — створюється в `web-token.txt`. Для доступу з інтернету поставте HTTPS перед панеллю. |

<a id="treasury-and-taxes"></a>
## Скарбниця і податки

**Скарбниця** — податки, комісії та втрати не зникають, а йдуть сюди; з неї можна платити призи й кредити. `/treasury` — переглянути; адміни: `give`, `take`, `add`.

Файли: `economy/treasury.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `treasury.enabled` | `true` | Увімк/вимк. |
| `treasury.command` / `aliases` | `treasury` / `[]` | Команда і синоніми. |
| `treasury.collect.<джерело>` | `true` | Що йде до скарбниці: `pay-tax`, `exchange-fee`, `wealth-tax`, `inactive-tax`, `loans`, `lottery`, `bounty`, `coinflip`, `casino`, `death`, `shop`, `subscriptions`, `map-transfer`, `realty`, `income-tax`, `insurance`, `private-blocks`. `false` — ці гроші просто йдуть з економіки. |

**Податок на багатство** — кожні `interval-hours` береться відсоток із суми вище `threshold`. Приклад: поріг 1 000 000, 0.5%, баланс 3 000 000 → податок 10 000.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `wealth-tax.enabled` | `false` | Увімк/вимк. |
| `wealth-tax.interval-hours` | `24` | Як часто. |
| `wealth-tax.threshold` | `1000000` | Гроші нижче порогу не оподатковуються. |
| `wealth-tax.percent` | `0.5` | Відсоток із частини вище порогу. |
| `wealth-tax.currencies` / `maps` | `[]` | Лише ці валюти / карти (порожньо — усі). |
| `wealth-tax.exempt-players` | `[]` | Ніки, з яких податок не береться (і право `ibeconomy.tax.exempt`). |

**Податок на неактивних** — хто не заходив `after-days` днів, втрачає відсоток кожні `interval-hours`; їхні гроші повертаються в економіку.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `inactive-tax.enabled` | `false` | Увімк/вимк. |
| `inactive-tax.after-days` | `60` | Днів без входу. |
| `inactive-tax.interval-hours` | `24` | Як часто. |
| `inactive-tax.percent` | `5` | Відсоток від балансу. |
| `inactive-tax.min-balance` | `1000` | Нижче цього не знімається. |
| `inactive-tax.currencies` / `maps` | `[]` | Лише ці (порожньо — усі). |

<a id="loans-deposits-undo-stats"></a>
## Кредити, вклади, скасування операцій, статистика

**Кредит у сервера** — `/loan take <сума>`, `/loan repay [сума|all]`.

Файли: `economy/loans.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `loans.enabled` | `true` | Увімк/вимк. |
| `loans.command` / `aliases` | `loan` / `[credit]` | Команда. |
| `loans.currency` | `""` | Валюта. |
| `loans.min-amount` / `max-amount` | `100` / `5000` | Розмір кредиту. |
| `loans.max-by-bank-level.<рівень>` | `2: 10000`, `3: 25000` | Більший кредит за високого рівня банку. |
| `loans.interest-percent` | `10` | Борг = сума + цей відсоток. |
| `loans.term-days` | `7` | Днів на повернення. |
| `loans.min-playtime-hours` | `5` | Скільки годин гри потрібно для кредиту. |
| `loans.from-treasury` | `false` | `true` — кредити видаються зі скарбниці (порожня скарбниця — немає кредитів). |
| `loans.overdue.fine-percent` | `5` | Разовий штраф за прострочення. |
| `loans.overdue.block-transfers` | `true` | Прострочені не можуть `/pay` і виписувати банкноти. |
| `loans.overdue.auto-collect` | `true` | Борг сам списується з гаманця. |

**Строкові вклади** — `/termdeposit open <план> <сума>`: гроші заморожені на строк і повертаються з відсотками; `close <id>` достроково — без відсотків.

Файли: `economy/term-deposits.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `term-deposits.enabled` | `true` | Увімк/вимк. |
| `term-deposits.command` / `aliases` | `termdeposit` / `[term]` | Команда. |
| `term-deposits.currency` | `""` | Валюта. |
| `term-deposits.max-active` | `3` | Вкладів одночасно в гравця. |
| `term-deposits.interest-from-treasury` | `false` | `true` — відсотки платить скарбниця (не вистачає — без відсотків). |
| `term-deposits.plans.<план>.days / percent / min / max` | `week: 7 / 3 / 1000 / 100000`, `month: 30 / 15 / 5000 / 500000` | Плани: строк, відсоток, мінімальна й максимальна сума. Можна додати свої. |
| `undo.enabled` | `true` | `/eco undo <id>` скасовує операцію з `/eco history`; переказ повертається відправнику. |
| `stats.enabled` | `true` | `/eco stats [дні]` і сторінка «Статистика» веб-панелі: скільки грошей створено й прибрано. |
| `stats.keep-days` | `200` | Скільки днів зберігати щоденні знімки. |

<a id="pvp-and-games"></a>
## Втрата при смерті, нагорода за голову, щоденна нагорода, лотерея, монетка

**Втрата при смерті** — гравець втрачає частину гаманця при смерті (лише на вказаних картах).

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `death-loss.enabled` | `false` | Увімк/вимк. |
| `death-loss.maps` | `[anarchy]` | Де працює. |
| `death-loss.only-pvp` | `true` | Лише якщо вбив гравець. |
| `death-loss.percent` | `10` | Відсоток гаманця. |
| `death-loss.max` | `0` | Межа (`0` — немає). |
| `death-loss.min-balance` | `0` | Нижче цього нічого не втрачається. |
| `death-loss.to` | `killer` | Куди йдуть гроші: `killer` (вбивці), `banknote` (випадає банкнотою), `treasury` (до скарбниці), `none` (зникають). |
| `death-loss.no-killer` | `banknote` | Те саме, якщо вбив не гравець (`only-pvp: false`). |

Не втрачають: право `ibeconomy.deathloss.exempt`; страховка може покрити втрату.

**Нагорода за голову** — `/bounty set <гравець> <сума>`; убий ціль — отримай нагороду.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `bounty.enabled` | `true` | Увімк/вимк. |
| `bounty.command` / `aliases` | `bounty` / `[hunt]` | Команда. |
| `bounty.currency` | `""` | Валюта. |
| `bounty.min` / `max` | `100` / `0` | Межі (`0` — без максимуму). |
| `bounty.fee-percent` | `5` | Комісія при призначенні (до скарбниці). |
| `bounty.expire-days` | `7` | Незатребувані нагороди повертаються тим, хто призначив. |
| `bounty.maps` | `[]` | Лише на цих картах. |
| `bounty.disabled-maps` | `[hub]` | Тут нагороду поставити не можна (хаб); нагорода забирається на тій карті, де її поставили. |
| `bounty.menu` | `true` | `/bounty list` — меню. |
| `bounty.discord` | `true` | Повідомляти в Discord. |

**Щоденна нагорода** — `/daily`.

Файли: `game/daily.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `daily.enabled` | `true` | Увімк/вимк. |
| `daily.command` / `aliases` | `daily` / `[reward]` | Команда. |
| `daily.currency` | `""` | Валюта. |
| `daily.amount` | `100` | Базова нагорода. |
| `daily.streak-bonus` | `50` | Надбавка за кожен день поспіль. |
| `daily.max-streak` | `7` | Далі серія не росте. |
| `daily.cooldown-hours` | `20` | Годин між нагородами. |
| `daily.reset-after-hours` | `48` | Пропустив довше — серія спочатку. |
| `daily.multipliers.<право>` | `ibeconomy.daily.vip: 1.5`, `ibeconomy.daily.premium: 2` | Множник за правом; береться найбільший. Можна будь-яке ім'я права. |
| `daily.disabled-maps` | `[]` | Там немає `/daily`. |
| `daily.remind-on-join` | `true` | Нагадувати під час входу, що нагорода готова. |
| `daily.hub-maps` | `[hub, lobby, spawn]` | У хабі `/daily` показує кнопки карт — гравець обирає, куди отримати. |
| `daily.reward-maps` | `[]` | Карти, куди можна отримати нагороду (порожньо — усі). `/daily <карта>` — одразу туди. |
| `daily.choose-map` | `true` | `false` — «тут недоступно» замість кнопок. |

**Лотерея** — `/lottery buy [к-сть]`.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `lottery.enabled` | `true` | Увімк/вимк. |
| `lottery.command` / `aliases` | `lottery` / `[lotto]` | Команда. |
| `lottery.currency` | `""` | Валюта. |
| `lottery.ticket-price` | `100` | Ціна квитка. |
| `lottery.max-tickets` | `10` | Квитків на гравця за розіграш. |
| `lottery.draw-every-hours` | `24` | Як часто розіграш. |
| `lottery.treasury-percent` | `10` | Частка банку до скарбниці. |
| `lottery.min-players` | `2` | Менше гравців — банк переноситься. |
| `lottery.broadcast` / `discord` | `true` | Оголошувати переможця. |

**Монетка** — у 1.3.3 переїхала в [казино](#casino) (`casino.coinflip`); старий розділ `coinflip:` переноситься сам.

<a id="selling-and-shops"></a>
## Продаж, донат-магазин, підписки, монети, клани

**Продаж серверу** — `/sell hand|all|<предмет>`, `/worth [предмет]`. Ціни — у `shops/prices.yml`.

Файли: `shops/sell.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `sell.enabled` | `true` | Увімк/вимк (ціни все одно працюють для табличок `[SellAll]`). |
| `sell.command` / `aliases` | `sell` / `[]` | Команда. |
| `sell.worth-command` | `worth` | Ім'я команди цін (порожньо — немає). |
| `sell.currency` | `""` | Валюта. |
| `sell.daily-limit` | `50000` | Скільки грошей гравець може заробити продажем за день (`0` — без ліміту). |
| `sell.plain-items-only` | `true` | Предмети з назвою або чарами не купуються. |
| `sell.damaged-items` | `scaled` | 1.4.8: зношені інструменти й броня: `scaled` — ціна × залишок міцності, `full` — повна ціна, `none` — не купуються. |
| `sell.disabled-maps` | `[]` | Там продаж вимкнено. |
| `sell.floating.enabled` | `false` | Плаваючі ціни: багато продажів знижують ціну. |
| `sell.floating.step` | `640` | Кожні стільки проданих предметів... |
| `sell.floating.drop-percent` | `5` | ...ціна падає на цей відсоток... |
| `sell.floating.min-percent` | `30` | ...але не нижче цього відсотка від базової. |
| `sell.floating.recover-percent-per-hour` | `10` | Ціни відновлюються щогодини. |

**Донат-магазин** — `/donateshop`, меню з `shops/shop.yml`, запускає команди консолі.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `donation-shop.enabled` | `true` | Увімк/вимк. |
| `donation-shop.command` / `aliases` | `donateshop` / `[dshop]` | Команда. |
| `donation-shop.currency` | `rubies` | Валюта товарів за замовчуванням. |
| `donation-shop.disabled-maps` | `[hub]` | Карти, де `shops.default` не відкривається (власний розділ карти, `shops.hub`, працює). |

**Підписки** — регулярні платежі: податок на приват, плата за VIP, будь-що. `/subscriptions` — що і коли спишеться.

Файли: `economy/subscriptions.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `subscriptions.enabled` | `false` | Увімк/вимк. |
| `subscriptions.command` / `aliases` | `subscriptions` / `[subs]` | Команда. |
| `list.<id>.enabled` | `true` / `false` | 1.4.4: `false` — платіж вимкнений (приклади вимкнені). |
| `list.<id>.name` | `"{t:sub-name-vip}"` | Назва для гравців. `{t:ключ}` — текст з lang мовою гравця (`{t:sub-name-privat-tax}` — «Податок на приват»). |
| `list.<id>.permission` | `group.vip` | Хто платить (гравці з цим правом). Порожньо — усі. |
| `list.<id>.currency` | `""` | Валюта. |
| `list.<id>.amount` | `1000` | Фіксована сума. |
| `list.<id>.unit-placeholder` | `""` / `%ibeco_privat_count%` | Число з плейсхолдера: `%ibeco_privat_count%` — блоки-привати гравця (без PlaceholderAPI), або з PlaceholderAPI (`%griefprevention_claims%`). |
| `list.<id>.per-unit` | `0` / `50` | ...кожна одиниця коштує стільки. |
| `list.<id>.every-days` | `30` | Як часто. |
| `list.<id>.to` | `treasury` | `treasury` або `none`. |
| `list.<id>.retry-hours` | `24` | Не вистачило грошей — повтор через стільки годин. |
| `list.<id>.maps` | `[]` | 1.4.3: з балансу якої карти списувати (наприклад `[survival]` — де приватні ділянки), хоч би де був гравець. Порожньо — з карти, де гравець зараз, але не в хабі (`no-income-maps`): там нічого не списується й не пише «не оплачено», платіж чекає, поки гравець зайде на карту. |
| `list.<id>.on-success` / `on-fail` | `[]` / команди | Команди консолі після оплати / коли заплатити нічим (наприклад, зняти ранг). |

**Монети** — `/coins withdraw <сума>` видає монети-предмети, `/coins deposit [hand|all]` приймає назад. Сервер рахує видані монети, тому дублі не приймаються.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `coins.enabled` | `true` | Увімк/вимк. |
| `coins.command` / `aliases` | `coins` / `[coin]` | Команда. |
| `coins.currency` | `""` | Валюта. |
| `coins.name` | `"&6Coin %value%"` | Назва предмета. |
| `coins.same-map-only` | `true` | Здати можна лише на карті, де взяли. |
| `coins.right-click-deposit` | `true` | Правий клік по монеті — здати. |
| `coins.denominations.<номінал>` | `1: GOLD_NUGGET`, `10: GOLD_INGOT`, `100: GOLD_BLOCK` | Номінал → предмет. |

**Банк клану** — `/clanbank`, працює з будь-яким плагіном кланів через PlaceholderAPI.

Файли: `clans/clan-system.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `clan-system.enabled / provider / other-plugins / command / aliases / chat-command / admin-command / ally-command` | `true / auto / [SimpleClans, …] / clan / [clans] / cc / clanadmin / ac` | Свої клани: увімк/вимк, свої чи з іншого плагіна (`auto`, `own`, `other`), список чужих плагінів кланів, команди. Усі інші налаштування кланів — у `clans/clans.yml`. [→](GUIDE.uk.md#clan-system) |
| `clan-system.base / tasks / boosters / salaries / alliances / wars / points: enabled` | `true` | Вимикачі частин кланів: база, завдання, підсилювачі, зарплати, союзи, війни, точки захоплення. [→](GUIDE.uk.md#clan-153) |
| `clans/clans.yml`: `create`, `disabled-maps`, `rejoin-hours`, `novice-days`, `invite-hours`, `roles`, `levels`, `xp`, `bank`, `vault`, `home`, `chat`, `friendly-fire`, `tag`, `tag-styles`, `rubies`, `wipe`, `inactive`, `base`, `tasks`, `boosters`, `salaries`, `alliances`, `wars`, `points`, `fame` | | Кожне налаштування пояснене в самому файлі. [→](GUIDE.uk.md#clan-system) |
| `clans.enabled` | `true` | Увімк/вимк. |
| `clans.command` / `aliases` | `clanbank` / `[cbank]` | Команда. |
| `clans.currency` | `""` | Валюта. |
| `clans.clan-placeholder` | `%simpleclans_clan_tag%` | Дає назву клану (Towny: `%townyadvanced_town%`). |
| `clans.leader-placeholder` | `%simpleclans_is_leader%` | Чи гравець лідер (Towny: `%townyadvanced_is_mayor%`). |
| `clans.leader-values` | `["yes", "true"]` | Значення, що означають «лідер». Знімати можуть лише лідери. |
| `clans.show-in-top` | `false` | Банки кланів у топі. |
| `clans.tax.enabled / amount / every-days` | `false / 100 / 7` | Учасники регулярно платять у банк клану. |

<a id="bot-notifications-trade"></a>
## Discord-бот, сповіщення, ліміти, донат, меню переказу, обмін речами

Файли: `shops/donations.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `discord-bot.enabled` | `false` | `!balance [гравець]` і `!top [валюта]` у Discord (потрібен DiscordSRV; акаунт прив'язується `/discord link`). |
| `discord-bot.prefix` | `!` | Префікс команд. |
| `discord-bot.channels` | `[]` | id каналів, де бот відповідає (порожньо — скрізь). |
| `discord-bot.top-map` | `default` | Які карти показує `!top`: одна, список або `all`. |
| `discord-bot.top-size` | `10` | Місць у `!top`. |
| `discord-bot.commands.balance / top` | `balance / top` | Назви команд бота. |
| `notifications.enabled` | `true` | «+500$» над хотбаром і звук, коли надходять гроші. |
| `notifications.actionbar` | `true` | Показувати над хотбаром. |
| `notifications.sound` | `entity.experience_orb.pickup` | Звук (порожньо — без звуку). |
| `notifications.volume` / `pitch` | `0.6` / `1.4` | Гучність і висота звуку. |
| `notifications.income-only` | `true` | Лише вхідні гроші. |
| `notifications.min-amount` | `0` | Менші суми без сповіщення. |
| `notifications.types` | `[]` | Лише ці типи операцій (порожньо — усі). |
| `pay-limit.enabled` | `true` | Денний ліміт `/pay` (проти продажу ігрових грошей). |
| `pay-limit.limits.<валюта>` | `dollars: 100000`, `rubies: 500` | Ліміт на день. Без ліміту: `ibeconomy.bypass.paylimit`. |
| `donations.enabled` | `true` | `ibtopup <гравець> <сума> <id-платежу>` для донат-магазинів (Tebex, EasyDonate). Один id платежу не видається двічі. |
| `donations.command` / `aliases` | `ibtopup` / `[ibdonate]` | Команда. |
| `donations.console-only` | `true` | Запускати може лише консоль/RCON; `false` — ще гравці з `ibeconomy.topup`. |
| `donations.currency` | `rubies` | Донат-валюта. |
| `donations.broadcast` | `false` | Оголошувати поповнення в чат. |
| `donations.bonus` | `{}` | Бонус до поповнення: `1000: 10` — від 1000 +10%. |
| `pay-menu.enabled` | `true` | `/pay` без аргументів відкриває меню голів гравців → сума → підтвердження. |
| `pay-menu.amounts` | `[10, 100, 1000, 10000, 100000]` | Кнопки сум; «Інша сума» вводиться в чат. |
| `pay-menu.all-currencies` | `true` | Кнопка зміни валюти. |
| `pay-menu.hide-vanished` | `true` | Не показувати адмінів у ваніші. |
| `trade.enabled` | `true` | `/trade <гравець>` — безпечне вікно для речей і грошей; підтверджують обидва. |
| `trade.command` / `aliases` | `trade` / `[ibtrade]` | Команда. |
| `trade.max-distance` | `32` | Як близько мають стояти гравці (`0` — будь-де на тій самій карті). |
| `trade.same-map` | `true` | Обмін лише на одній карті: речі та гроші не перейдуть з однієї карти на іншу, навіть за `max-distance: 0`. |
| `trade.currency` | `""` | Валюта. |
| `trade.money-buttons` | `[100, 1000, 10000]` | Кнопки «+сума». |

<a id="signs-holograms-greeting"></a>
## Таблички, голограми, публічний топ, привітання, оновлення

**Таблички.** Рядок 1 — тег. `[Buy]` — купити в сервера, `[Sell]` — продати серверу (створюють адміни). `[Trade]` на скрині — магазин гравця. `[SellAll]` — продає весь інвентар за цінами `shops/prices.yml`. Рядок 2 — кількість, рядок 3 — предмет (`hand` — предмет у руці), рядок 4 — ціна (`100`, `100 rubies`, для `[Trade]` `B 100 : S 60`).

Файли: `shops/signs.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `signs.enabled` | `true` | Увімк/вимк. |
| `signs.currency` | `""` | Валюта за замовчуванням. |
| `signs.tags.buy / sell / trade / sellall` | `[Buy] / [Sell] / [Trade] / [SellAll]` | Теги в першому рядку. |
| `signs.colors.*` | `&1` | Колір тегу. |

**Голограми** — вбудовані (TextDisplay, 1.19.4+). `/ibholo create [ім'я] <шаблон> [аргумент]`, `templates`, `set`, `text`, `move`, `delete`, `list`, `refresh`. Шаблони, тексти, кольори та анімації — у `holograms/holograms-templates.yml` (у файлі розписано кожен параметр); поставлені голограми — у `holograms/holograms.yml`.

Файли: `holograms/holograms-settings.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `holograms.enabled` | `true` | Увімк/вимк. |
| `holograms.command` / `aliases` | `ibholo` / `[ibhologram]` | Команда. |
| `holograms.size` | `10` | Скільки місць у новому топі (`/ibholo set <ім'я> size` змінює в одній). |
| `holograms.animations` | `true` | Анімації всіх голограм (в одній: `/ibholo set <ім'я> animation on/off`). |
| `holograms.animation-ticks` | `2` | Швидкість кадрів: `2` — 10 кадрів на секунду, більше — повільніше. |
| `holograms.clicks` | `true` | Кліки по голограмах і кнопках. |
| `holograms.click-cooldown-ms` | `600` | Пауза між кліками одного гравця. |
| `holograms.view-distance` | `48` | З якої відстані голограма оновлюється і особиста голограма показується. |
| `holograms.height` | `1.2` | На скільки блоків вище ніг ставиться нова голограма. |
| `holograms.separator` | `"&8&m       …"` | Лінія `{line}` у шаблонах. |
| `holograms.earn-types` | `[DEPOSIT, REWARD, SELL, ...]` | Які операції вважаються заробітком для `week` і `day`. Додайте `PAY_IN`, щоб рахувати й перекази. |
| `holograms/holograms-templates.yml`: `background-mode` · `line-spacing` | `block` · `0.1` | 1.4.1: `block` — один фон під текстом, `lines` — смуга на кожен рядок, `none` — без фону; відстань між смугами в частках рядка. `padding-top`/`padding-bottom` можна дробово (0.5). В однієї голограми: `/ibholo set <ім'я> background-mode|line-spacing|padding-top <значення>`. [Свої голограми](GUIDE.uk.md#holograms). |

**Публічний топ** — веб-сторінка для гравців: топ за весь час, тиждень і день. Без входу.

Файли: `holograms/public-top.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `public-top.enabled` | `true` | Увімк/вимк. |
| `public-top.bind` / `port` | `0.0.0.0` / `8156` | Адреса і порт. |
| `public-top.title` | `""` | Заголовок сторінки (порожньо — стандартний з `lang/`). |
| `public-top.language` | `""` | Мова сторінки (порожньо — `language`). |
| `public-top.size` | `25` | Скільки місць показувати. |
| `public-top.currencies` / `maps` | `[]` | Які (порожньо — усі). |
| `public-top.head-url` | `https://mc-heads.net/avatar/{name}/32` | Картинки голів (порожньо — без них). |
| `public-top.head-source` | `skin` | `skin` — голови за скіном гравця на сервері (CMI, SkinsRestorer, працює й офлайн; сторінка сама віддає `/head/<uuid>.png`); `url` — лише `head-url`, як раніше. 1.4.5. |
| `public-top.accent-color` | `#f2c14e` | Основний колір сторінки. |
| `public-top.refresh-seconds` / `cache-seconds` | `60` / `60` | Як часто оновлюються дані. |

**Привітання під час входу** — голова з блоків і гроші на кожній карті, банк, місце в топі, кредит, нагорода дня і кнопки. Перевірити: `/ibe welcome [гравець]`.

Файли: `admin/join-message.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `join-message.enabled` | `true` | Увімк/вимк. |
| `join-message.delay-ticks` | `20` | Затримка після входу (20 тіків = 1 с). |
| `join-message.wait-for-login` | `true` | З AuthMe — показати після `/login`. |
| `join-message.cmi-hint` | `true` | Підказка в консолі, якщо CMI теж вітає гравців. |
| `join-message.head.enabled` / `url` | `true` / `mc-heads.net/avatar/{name}/8` | Голова 8×8. |
| `join-message.head.wait-seconds` | `5` | Скільки секунд чекати скін гравця перед привітанням (плагіни скінів ставлять його за 1–3 с після входу). 1.4.5. |
| `join-message.maps` | `[]` | Які карти показувати (порожньо — усі). |
| `join-message.hide-maps` | `[hub, lobby, spawn]` | Ніколи не показувати. |
| `join-message.chat-width` | `320` | Ширина чату в пікселях: довгий рядок привітання переноситься й лишається праворуч від голови. |
| `join-message.hide-empty-maps` | `false` | Пропускати карти, де нічого немає. |
| `join-message.show.balances / bank / top / loan / daily / buttons` | `true` | Які рядки показувати. |
| `join-message.buttons.bank / daily / history` | `/bank`, `/daily`, `/history` | Команди кнопок (порожньо — без кнопки). |
| `join-message.extra-lines` | `[]` | Свої рядки (кольори й плейсхолдери працюють). |

**Перевірка оновлень** — шукає нову версію і повідомляє адмінам (`ibeconomy.update.notify`). Нічого не встановлюється саме. `/ibe update` — перевірити зараз.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `update-check.enabled` | `true` | Увімк/вимк. |
| `update-check.notify-admins` | `true` | Повідомляти адмінам під час входу. |
| `update-check.interval-seconds` | `3600` | Як часто (не менше 60). |
| `update-check.source` | `auto` | `auto` — Spigot, потім GitHub; `spigot`; `github`. |
| `update-check.github-fallback` | `true` | Питати GitHub, якщо Spigot не відповідає. |
| `update-check.spigot-resource-id` | `141083` | Сторінка плагіна на Spigot. |
| `metrics` | `true` | Анонімна статистика [bStats](https://bstats.org): скільки серверів, онлайн, версії, країна. З 1.5.4 ще: якими функціями користувалися за тиждень, що вимкнено й увімкнено, мова, скільки карт і валют, тип сховища, сусідні плагіни, скільки всього гравців, кланів, голограм, торговців та операцій. Лише числа й назви функцій: без IP, ніків, назв сервера, карт і валют, без сум грошей. Вимкнути: `false` тут або `enabled: false` у `plugins/bStats/config.yml`. |

<a id="command-names"></a>
## Назви команд

`commands` перейменовує основні команди. У кожної є `enabled`, `name`, `aliases`; `enabled: false` — команда не реєструється. Потрібен перезапуск.

Файли: `economy/bank.yml`

| Команда | Ім'я за замовчуванням | Синоніми за замовчуванням |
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

`commands.override-other-plugins: true` — забрати ці імена, навіть якщо їх зареєстрував CMI або EssentialsX. В інших функцій `command` і `aliases` лежать у їхніх розділах.

<a id="seasons-maps-realty"></a>
## Сезони, гроші між картами, продаж регіонів

Файли: `economy/map-transfer.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `seasons.enabled` | `true` | Перед вайпом карти (`/ibe reset`) топ карти зберігається як сезон; `/halloffame <карта> [n]`. |
| `seasons.command` / `aliases` | `halloffame` / `[hof, seasons]` | Команда. |
| `seasons.keep-top` | `10` | Скільки місць зберігати. |
| `seasons.backup-before-wipe` | `true` | Повна копія балансів перед кожним вайпом. |
| `map-transfer.enabled` | `true` | `/mapmoney <куди> <сума>` — перенести свої гроші на іншу карту з комісією. |
| `map-transfer.command` / `aliases` | `mapmoney` / `[movemoney]` | Команда. |
| `map-transfer.currency` | `""` | Валюта. |
| `map-transfer.no-return` | `true` | Після Анархія → Виживання вже ніколи Виживання → Анархія (без «пінг-понгу»). |
| `map-transfer.once` | `false` | Кожен маршрут — лише один раз. |
| `map-transfer.min` | `100` | Мінімальна сума. |
| `map-transfer.daily-limit` | `0` | На день (`0` — без ліміту). |
| `map-transfer.routes` | `[]` | Дозволені маршрути: `- {from: anarchy, to: survival, fee-percent: 30}`; `*` — будь-яка карта. Немає маршруту — не можна. |

**Продаж регіонів** (потрібен WorldGuard 7). Створіть регіон (`/rg define house1`), потім `/realty add house1 sale 50000` або `rent 5000 7`.

Файли: `land/realty.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `realty.enabled` | `true` | Увімк/вимк. |
| `realty.command` / `aliases` | `realty` / `[estate, houses]` | Команда. |
| `realty.currency` | `""` | Валюта за замовчуванням. |
| `realty.max-owned` | `3` | Регіонів на гравця (`0` — без ліміту; `ibeconomy.realty.unlimited`). |
| `realty.sell-back-percent` | `50` | `/realty sell` повертає цей відсоток. |
| `realty.warn-hours` | `24` | Нагадування до кінця оренди. |
| `realty.confirm-menu` | `true` | Підтверджувати купівлю в меню. |
| `realty.label.enabled` | `true` | Написи «Продається» на гранях будинків. |
| `realty.label.new-houses` | `true` | Чи ставити новим будинкам. |
| `realty.label.sides` | `[north, south, east, west]` | На яких сторонах. |
| `realty.label.height` | `1.2` | Висота низу напису над землею, у блоках. |
| `realty.label.template` | `house` | Шаблон із `holograms-templates.yml`. |
| `realty.cleanup.command-days` | `180` | `/realty cleanup` без днів. |
| `realty.cleanup.min-days` | `180` | Менше не можна (пів року). |
| `realty.cleanup.refund-percent` | `75` | 1.4.4: скільки % ціни повернути власнику, коли будинок знято за неактивність (`0` — нічого). |
| `realty.cleanup.auto` | `false` | 1.4.4: раз на добу знімати будинки тих, хто не заходив `auto-days` днів. |
| `realty.cleanup.auto-days` | `365` | Строк автоочищення (рік). [Як це працює](GUIDE.uk.md#realty-cleanup). |

<a id="earnings-and-mines"></a>
## Заробіток і шахти

**Заробіток** — гроші за мобів і руду, нараховуються раз на хвилину.

Файли: `economy/earnings.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `earnings.enabled` | `true` | Увімк/вимк. |
| `earnings.currency` | `""` | Валюта. |
| `earnings.maps` / `disabled-maps` | `[]` / `[survival]` | Де платить / де ніколи. |
| `earnings.ores-only-in-mines` | `false` | Руда платить лише в шахтах. |
| `earnings.action-bar` | `true` | Показувати «+сума». |
| `earnings.vip-bonus-percent` | `0` | Надбавка для `ibeconomy.earn.vip`. |
| `earnings.chunk-kill-limit` | `30` | Скільки мобів платять в одному чанку за вікно — мобоферми перестають платити. `0` — без ліміту. |
| `earnings.chunk-window-minutes` | `10` | Вікно у хвилинах. |
| `earnings.anti-abuse.no-spawner-mobs` | `true` | Моби зі спавнерів, яєць, розмноження, ґолеми, поділені слизні не платять. |
| `earnings.anti-abuse.no-placed-blocks` | `true` | Блоки, поставлені гравцями, не платять. |
| `earnings.anti-abuse.no-silk-touch` | `true` | Шовковий дотик не платить. |
| `earnings.anti-abuse.hourly-cap` | `2000` | Максимум заробітку на годину (`0` — без межі). |
| `earnings.mobs.<МОБ>` | `ZOMBIE: 2`, `ENDERMAN: 5`... | Гроші за моба. |
| `earnings.ores.<БЛОК>` | `DIAMOND_ORE: 15`... | Гроші за руду. |

**Шахти** — зони, які самі заповнюються рудою. Виділіть `/ibmine wand` (або WorldEdit, або `pos1`/`pos2`), потім `/ibmine create <ім'я> [блоки|copy]`.

Файли: `game/mines-settings.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `mines.enabled` | `true` | Увімк/вимк. |
| `mines.command` / `aliases` | `ibmine` / `[mine]` | Команда. |
| `mines.default-blocks` | `{STONE: 60, COAL_ORE: 20, IRON_ORE: 15, GOLD_ORE: 5, DIAMOND_ORE: 3}` | Суміш для `/ibmine create <ім'я>` (блок: вага). |
| `mines.wand-item` | `GOLDEN_AXE` | Сокирка виділення. |
| `mines.auto-pickup` | `true` | Видобуток одразу в інвентар тому, хто зламав; не влізло — лежить на землі лише для нього. |
| `mines.auto-pickup-exp` | `true` | Досвід із руди теж одразу йому. |
| `mines.open-in-regions` | `true` | Нова шахта всередині чужого регіону WorldGuard (хаб, спавн) дає гравцям ламати блоки лише в самій шахті |

Кожна шахта в `game/mines.yml`: `world`, `min`, `max`, `blocks`, `interval-minutes` (`0` — без таймера), `reset-percent` (оновити, коли викопано стільки відсотків).

<a id="more-features"></a>
## Податок на дохід, цілі, реферали, страховка, позики гравцям, захист від твінків, промокоди, Bedrock

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `income-tax.enabled` | `false` | Відсоток доходу йде до скарбниці. |
| `income-tax.currency` | `""` | Валюта. |
| `income-tax.percent` | `5` | Відсоток. |
| `income-tax.min-income` | `0` | Менший дохід не оподатковується. |
| `income-tax.types` | `[EARN, SELL, SIGN_SELL]` | Який дохід оподатковується: ще `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, CASINO_WIN, HOUSE_WIN, INTEREST`. |
| `income-tax.disabled-maps` | `[]` | Там податку немає. |
| `server-goals.enabled` | `true` | Гравці скидаються разом: `/goal give <ціль> <сума>`; після досягнення запускаються ваші команди. |
| `server-goals.command` / `aliases` | `goal` / `[goals, crowdfund]` | Команда. |
| `server-goals.announce-from` | `1000` | Оголошувати внески від цієї суми (`0` — ніколи). |
| `server-goals.goals.<id>` | `{}` | `name`, `currency`, `target`, `commands`. Або створіть у грі: `/goal create`. |
| `referrals.enabled` | `true` | Новачок пише `/referral <запросивший>`; обидва отримують нагороду після часу в грі. |
| `referrals.command` / `aliases` | `referral` / `[ref, invitedby]` | Команда. |
| `referrals.currency` | `""` | Валюта. |
| `referrals.claim-within-minutes` | `60` | Новачок має назвати запросившого за стільки хвилин гри. |
| `referrals.required-minutes` | `120` | Скільки хвилин зіграти до виплати. |
| `referrals.reward-referrer` / `reward-invitee` | `500` / `250` | Нагороди. |
| `referrals.max-per-player` | `20` | Скільки запрошень зараховується одному гравцю. |
| `referrals.block-same-ip` | `true` | Не можна запросити свого твінка. |
| `referrals.commands` | `[]` | Команди (`%player%` — новачок, `%inviter%`). |
| `insurance.enabled` | `true` | `/insurance buy <дні>` — поки застрахований, гроші при смерті не втрачаються. |
| `insurance.command` / `aliases` | `insurance` / `[insure]` | Команда. |
| `insurance.currency` | `""` | Валюта. |
| `insurance.price-per-day` | `100` | Ціна. |
| `insurance.max-days` | `30` | Найдовший строк. |
| `insurance.cover-percent` | `100` | Яка частина втрати покривається. |
| `player-loans.enabled` | `true` | `/lend <гравець> <сума> <відсоток> <дні>` — позики між гравцями. |
| `player-loans.command` / `aliases` | `lend` / `[p2ploan]` | Команда. |
| `player-loans.currency` | `""` | Валюта. |
| `player-loans.max-active-per-borrower` | `3` | Позик одночасно в позичальника. |
| `player-loans.max-percent` / `max-days` | `30` / `14` | Межі пропозиції. |
| `player-loans.min-amount` / `max-amount` | `10` / `0` | Межі суми (`0` — немає). |
| `player-loans.overdue-blocks-transfers` | `true` | Прострочені не можуть переказувати гроші, доки не повернуть. |
| `alt-protection.enabled` | `true` | Перевіряє перекази між гравцями з одного IP. |
| `alt-protection.mode` | `notify` | `notify` — пропустити й повідомити адмінам; `block` — заборонити. |
| `alt-protection.remember-ips` | `5` | Скільки останніх IP пам'ятати. |
| `alt-protection.checks` | `[pay, trade, lend, referral]` | Що перевіряти. Без перевірки: `ibeconomy.alts.bypass`. |
| `promo-codes.enabled` | `true` | `/promo <код>`. |
| `promo-codes.command` / `aliases` | `promo` / `[promocode]` | Команда. |
| `promo-codes.codes.<КОД>` | `{}` | `amount`, `currency`, `uses` (`0` — без ліміту), `per-player`, `expires` (`РРРР-ММ-ДД`), `permission`, `commands`. |
| `bedrock-menus.enabled` | `true` | Гравці Bedrock (Geyser + Floodgate) бачать форми замість меню-скринь. |
| `bedrock-menus.max-buttons` | `54` | Кнопок у формі. |

<a id="top-rewards"></a>
## Нагороди за топ

Призи найкращим гравцям за період, окремо на кожній карті.

Файли: `holograms/top-rewards.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `top-rewards.enabled` | `true` | Увімк/вимк. |
| `top-rewards.command` / `aliases` | `toprewards` / `[topprizes]` | Команда. |
| `top-rewards.currency` | `""` | Валюта. |
| `top-rewards.by` | `earned` | `earned` — хто більше заробив за період (перекази не рахуються); `balance` — у кого більше грошей наприкінці. |
| `top-rewards.from-treasury` | `true` | Призи зі скарбниці; не вистачає — приз зменшується (`/treasury add`). `false` — нові гроші. |
| `top-rewards.maps` / `skip-maps` | `[]` / `[hub]` | Які карти (порожньо — усі) / які пропустити. |
| `top-rewards.broadcast` / `discord` | `true` | Оголошувати переможців. |
| `periods.<ім'я>.enabled` | `true` | Період увімк/вимк (`week`, `month` або свій). |
| `periods.<ім'я>.days` | `7` / `30` | Довжина. |
| `periods.<ім'я>.rewards` | `[5000, 3000, 1000]` / `[15000, 9000, 3000]` | Приз за 1-ше, 2-ге, 3-тє... місце. |
| `periods.<ім'я>.commands` | `[]` | Команди за місцями: список на місце, `%player%`, `%place%`. |

<a id="block-privates"></a>
## Привати блоками

Гравець ставить блок привату — навколо з'являється регіон WorldGuard (потрібен WorldGuard 7). У кожної карти свої налаштування в `maps`. Команди: `/privat`, `/phome`.

Файли: `land/private-blocks.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `private-blocks.enabled` | `true` | Увімк/вимк. |
| `private-blocks.command` / `aliases` | `privat` / `[privates]` | Команда. |
| `private-blocks.home-command-enabled` | `true` | `/phome` увімк/вимк. |
| `private-blocks.home-command` / `home-aliases` | `phome` / `[privathome]` | Команда телепорту. |
| `private-blocks.cleanup.command-days` | `180` | 1.4.4: `/privat cleanup` без днів. |
| `private-blocks.cleanup.auto` | `false` | 1.4.4: раз на добу видаляти привати тих, хто не заходив `auto-days` днів. |
| `private-blocks.cleanup.auto-days` | `365` | Строк автоочищення (рік). [Як це працює](GUIDE.uk.md#privat-cleanup). |
| `maps.<карта>` | `anarchy`, `survival` | Карта приватів, ім'я будь-яке. Скопіюйте блок, щоб додати ще одну. |

### Як працюють `size` і `height`

Блок привату — центр. Регіон іде на однакову кількість блоків в усі боки від нього:

- **Ширина й довжина** — `size`. Сам блок плюс `(size − 1) / 2` блоків у кожен бік: `size: 5` — це 2 + 1 + 2 = 5 блоків. Беріть непарні розміри (5, 7, 11...), щоб блок стояв рівно посередині.
- **Висота** — `height` блоків **униз** від блока, шар самого блока і `height` блоків **угору**. Усього у висоту = `height` + 1 + `height`.
- **Куб** (анархія) виходить при `height = (size − 1) / 2`:

| Вид | `size` | `height` | Униз + блок + угору | Регіон |
|---|---|---|---|---|
| залізний | 5 | 2 | 2 + 1 + 2 = 5 | 5×5×5 |
| золотий | 7 | 3 | 3 + 1 + 3 = 7 | 7×7×7 |
| алмазний | 11 | 5 | 5 + 1 + 5 = 11 | 11×11×11 |
| смарагдовий | 15 | 7 | 7 + 1 + 7 = 15 | 15×15×15 |
| незеритовий | 71 | 35 | 35 + 1 + 35 = 71 | 71×71×71 |

- **`height: 0`** — на всю висоту світу, від бедроку до неба (за замовчуванням на виживанні). Вищим за світ приват не буває.
- Можна зробити будь-яку форму: `size: 11, height: 10` — це 11×11 і 21 блок у висоту.
- Нові `height` або `size` діють лише на привати, поставлені після зміни; ті, що вже стоять, лишаються попереднього розміру.
- У 1.2.2 види анархії з `height: 0` один раз стали кубами. Далі значення ваші.

Налаштування всередині кожної карти (значення анархії / значення виживання):

Файли: `land/private-blocks.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `enabled` | `true` / `true` | Карта увімк/вимк. |
| `worlds` | `[anarchy]` / `[survival]` | Світи карти, імена як у теці сервера (пекло й енд — окремі світи). В інших світах блок звичайний. |
| `source` | `any` | `any` — приватом стає будь-який такий блок (скрафтений, викопаний); `item` — лише з `/privat give` або `/privat shop`. |
| `sneak-places-normal-block` | `true` | Із Shift ставиться звичайний блок. |
| `limit` | `3` | Приватів у гравця на карті. Більше: `ibeconomy.privat.limit.<n>` або `ibeconomy.privat.unlimited`. |
| `max-members` | `10` | Гравців в одному приваті (`/privat add`). |
| `priority` | `10` | Пріоритет регіону. Спавну й хабу ставте 10+ — привати на них не залізуть. |
| `allow-inside-lower-priority` | `true` | Приват можна ставити всередині великих зон з нижчим пріоритетом; там його правила головніші. |
| `currency` | `""` | Валюта магазину, ремонту й щита. |
| `flags` | `pvp: allow` / `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` | Прапорці WorldGuard кожного нового привату. Можна будь-який прапорець (`use: deny`, `greeting: "текст"`). |
| `types.<вид>.block` | `IRON_BLOCK`... | Блок, який стає приватом. Можна додати свої види. |
| `types.<вид>.name` | `""` | Назва для гравців (порожньо — `privat-type-<вид>` з `lang/`). |
| `types.<вид>.size` | `5 / 7 / 11 / 15 / 71` | Ширина й довжина. |
| `types.<вид>.height` | анархія `2 / 3 / 5 / 7 / 35`, виживання `0` | `0` — на всю висоту світу. `N` — на N блоків угору й N вниз від блока, тому `size: 5, height: 2` — куб 5×5×5. Нова висота — лише для нових приватів. |
| `types.<вид>.durability` / `max-durability` | `1 / 3` ... `5 / 8` | Життя під час встановлення / після покращень. |
| `types.<вид>.price` | `500 / 1500 / 5000 / 15000`, netherite `20` | Ціна в `/privat shop`. `0` — вид не продається. Новий сервер: залізо, золото, алмаз, смарагд. Після оновлення: `0`. |
| `shop.title / rows / frame / fill` | `"" / 3 / GRAY_STAINED_GLASS_PANE / ""` | Вигляд вікна магазину: заголовок, ряди (`0` — скільки потрібно), скло рамки й заливки. Місце блока — `types.<вид>.slot`. |
| `private-blocks.choose.title / frame / fill` | `"" / GRAY_STAINED_GLASS_PANE / ""` | Вікно вибору карти в хабі: заголовок (порожньо — звичайний), скло рамки й заливки. `shop.frame` карт його не змінює. |
| `shop.group` | `""` | Карти з однаковим словом стоять під однією кнопкою при виборі карти. Порожньо — саме: `anarchy1`, `anarchy2` → anarchy. |
| `types.<вид>.repair-price` / `upgrade-price` | `500 / 5000` ... | Ремонт за одиницю / покращення за рівень. |
| `types.<вид>.hidden` | — | `true` — вид одразу прихований. |
| `types.<вид>.source` | `""`, netherite `item` | Звідки блок цього виду: `any` — підходить і скрафчений, `item` — лише куплений або виданий; порожньо — як у `source` карти. |
| `types.<вид>.currency` | `""`, netherite `rubies` | Валюта ціни в `/privat shop` (`rubies` — за рубіни); порожньо — як у `currency` карти. |
| `damaged-by` | анархія `[TNT, CREEPER, END_CRYSTAL, WITHER, ...]`, виживання `[]` | Що знімає міцність. `[]` — привати вічні: без сердечок, без ремонту й покращення в меню. |
| `damage-radius` | `4.0` | Вибух ближче цього до блока знімає 1. На нулі блок зникає, приват видаляється. |
| `damage-when-cancelled` | `true` | Знімати міцність, навіть якщо вибух скасовано прапорцем WorldGuard. |
| `explosions-break-blocks` | `true` / `false` | Динаміт ламає блоки всередині чужого привату (рейди). |
| `raid.seconds` | `120` | Режим рейду після влучання: не можна зняти, полагодити й увімкнути щит. |
| `raid.notify` | `true` / `false` | Напис, звук і повідомлення власнику та учасникам. |
| `repair-delay-minutes` | `10` | Лагодити можна лише через стільки хвилин після вибуху. |
| `shield.enabled` | `true` / `false` | Платний антирейд-щит: вибухи нічого не роблять. |
| `shield.currency / price-per-hour / max-hours / cooldown-hours / options` | `"" / 2000 / 12 / 24 / [1, 3, 6, 12]` | Валюта, ціна, найдовший щит, перерва між щитами, варіанти в меню. |
| `hide.enabled` | `true` / `false` | Прихований приват: голограму бачать лише учасники. |
| `hide.currency` / `price` | `rubies` / `100` | Його ціна. |
| `effects.enabled` | `true` | Ефекти для учасників усередині свого привату. |
| `effects.minutes` | `60` | Скільки триває куплений ефект. |
| `effects.list.<ефект>` | `invisibility, resistance, haste, speed, regeneration, night_vision` | `price`, `currency` (`""` — гроші, `rubies`), `level`, `types` (порожньо — усі види), `icon`. |
| `enter-leave-message` | `chat` | Повідомлення при вході у свій приват і виході: `chat`, `actionbar`, `off`. |
| `hologram.enabled` | `true` | Голограма над блоком. |
| `hologram.lines` | `[type, owner, size, durability, shield, id]` / `[type, owner, size, id]` | Рядки: `type, owner, size, durability` (сердечка), `shield`, `id`. Міцність і щит видно, лише якщо вони є на карті. Без `lines` — автоматично. |
| `hologram.height` | `1.3` | Висота над блоком. |
| `hologram.view-range` | `0.5` | Дальність видимості (`1.0` ≈ 64 блоки). |
| `hologram.owner-toggle` | `true` | `/privat holo off` — прибрати або повернути напис над своїм блоком. |
| `border-seconds` | `5` | Межа частинками після встановлення. |
| `lightning-on-place` | `false` | Нешкідлива блискавка під час встановлення. |
| `sounds.create` / `raid` | `block.beacon.activate` / `entity.wither.spawn` | Звуки. |
| `home.enabled` | `true` | `/phome [n]`. |
| `home.members` | `true` | Учасники теж можуть телепортуватися. |
| `home.from-worlds` | `[]` | Звідки можна (порожньо — звідусіль). |
| `home.warmup-seconds` | `5` | Стояти нерухомо перед телепортом (адміни — одразу). |
| `home.cooldown-seconds` | `60` | Перерва між телепортами. |
| `shop.enabled` | `true` | `/privat shop` — купити блоки привату. |
| `shop.worlds` | `[]` | Де ще відкривається (наприклад, хаб). |
| `shop.pay-map` | `""` | Грошима якої карти (порожньо — карти, де стоїть гравець). |

<a id="traders"></a>
## Торговці (NPC)

Свої торговці без інших плагінів: `/ibtrader create <id> [заготовка|моб]`. Торговці й товари зберігаються в `shops/traders.yml` — там розписано кожен параметр товару (`buy`, `sell`, `amount`, `stock`, `restock-minutes`, `daily-limit`, `permission`, `commands`, `price-drop-percent`...). Заготовки лежать у `shops/traders-templates.yml`: назви й підписи там — ключі на кшталт `{t:trader-preset-farmer}` і показуються мовою сервера (`language`), тож після зміни мови торговці перекладаються самі. З 1.3.1 старий `shops/traders.yml` під час запуску ділиться сам: поставлені торговці лишаються, свої та змінені заготовки переїжджають у `shops/traders-templates.yml`, копія старого файлу — `shops/traders.yml.1.3.0.bak`.

Файли: `shops/traders-settings.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `traders.enabled` | `true` | Увімк/вимк. |
| `traders.command` / `aliases` | `ibtrader` / `[ibnpc, traders]` | Команда адміна. |
| `traders.look-at-players` | `true` | Нові торговці повертаються до найближчого гравця. |
| `traders.remote-permission` | `""` | **З меню — для всіх (1.5.4).** Будь-який гравець відкриває торговця кнопкою меню (`trader:ore-buyer`), не підходячи до NPC. Потрібно лише для привілеїв — впишіть право в `shops/traders-settings.yml`: `traders.remote-permission: "ibeconomy.trader.remote"` (на один магазин: `ibeconomy.trader.remote.ore-buyer`) і видайте його групі. Лівий клік купує, правий продає. |
| `traders.animations` | `true` | Анімоване ім'я над головою. |
| `traders.name-animation` | `"shimmer,#FFD36E,#FFFFFF,bold"` | Анімація імені (`none` — нерухоме). |
| `traders.label-background` | `"#90101018"` | Фон імені (`#AARRGGBB`, `none`). |
| `traders.label-template` | `trader` | 1.4.1: шаблон голограми для напису над торговцями (`holograms/holograms-templates.yml`): рядки, ширина, фон, розмір, рамка, особисті рядки. Свій у торговця: `/ibtrader set <id> label <шаблон>`. `""` — простий напис (два налаштування вище). |
| `traders.buy-to-treasury` | `true` | Гроші за покупки йдуть до скарбниці. |
| `traders.sell-from-treasury` | `false` | `true` — за скупку платить скарбниця (немає грошей — немає угоди); `false` — нові гроші, як `/sell`. |

Права: `ibeconomy.trader.admin` (OP) — `/ibtrader`; `ibeconomy.trader.use` (усі) — торгувати. В історії та статистиці операції — `TRADER_BUY` / `TRADER_SELL`.

<a id="cases"></a>
## Кейси

Свої кейси без інших плагінів: `/ibcase create <id> <шаблон>` перетворює блок, на який ви дивитеся, на кейс. Поставлені кейси зберігаються в `cases/cases.yml`; шаблони — у `cases/cases-templates.yml`: що всередині (`rewards` з `weight`, `rarity`, `item`, `money`, `rank` + `time`, `key`, `totem`, `xp`, `commands`), ціна (`price`, `currency`), `key`, `free-every-hours`, `daily-limit`, `pity`, а також розділи `rarities`, `ranks` (групи LuckPerms з `weight`) і магічні `totems`. Назви `{t:ключ}` показуються мовою сервера (`language`). Ключі: `/ibcase givekey <гравець> <шаблон> [к-сть] [virtual|item]`.

Файли: `cases/cases-settings.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `cases.enabled` | `true` | Увімк/вимк. |
| `cases.disabled-maps` | `[hub]` | Карти, за які кейси не працюють. Кейс з картою (`/ibcase create <id> <шаблон> <карта>`) платить на неї навіть у хабі. |
| `cases.command` / `aliases` | `ibcase` / `[cases, crates]` | Команда. |
| `cases.animation` | `circle` | На блоці: `circle` (за замовчуванням) · `spin` · `beam` · `quad` · `roulette` · `wheel` · `blind` — див. [гайд](GUIDE.uk.md#case-animations). |
| `cases.menu-animation` | `roulette` | Без блока (голограма, NPC, `/ibe open`): `roulette` (за замовчуванням) · `wheel` · `blind` · `quad`. |
| `cases.lower-rank` | `reroll` | Випав привілей, який уже є, або нижчий: `reroll` — інший приз; `compensate` — повернути ключ або гроші. |
| `cases.show-chances` | `true` | Відсотки в меню. |
| `cases.broadcast` / `discord` | `true` / `true` | Оголошувати призи рідкостей з `broadcast: true` у чат / Discord. |
| `cases.command-open` | `false` | Гравці можуть відкрити меню будь-якого кейса командою `/ibcase open <шаблон>`. |
| `cases.hologram` / `animations` | `true` / `true` | Напис над блоком / його анімація. |
| `cases.fireworks` | `true` | Салют на епічних і легендарних призах. |
| `cases.name-animation` | `"gradient,#FFB347,#FF5E62,bold"` | Анімація назви (`none` — без неї). |
| `cases.label-background` | `"#90101018"` | Тло голограми (`#AARRGGBB`). |
| `cases.hologram-height` / `icon-height` / `view-distance` | `1.15` / `0.45` / `48` | Висоти над блоком і з якої відстані видно голограму. |
| `cases.key-item` | `TRIPWIRE_HOOK` | Яким предметом виглядає ключ. |
| `cases.history-size` | `20` | Скільки останніх призів зберігає `/ibcase history`. |
| `cases.above` | `none` | Над кейсом: `none` (лише напис) · `key` · `preview` (призи по черзі). |
| `cases.effect` / `effect-color` | `ring` / `""` | Частинки довкола кейса: `helix` · `ring` · `vortex` · `beacon` · `sparkle` · `flame` · `none`; колір `#RRGGBB`. |

`animation`, `menu-animation` — значення за замовчуванням; `animation`, `effect`, `effect-color`, `above` і `hologram` можна задати кожному кейсу в `cases/cases-templates.yml` — рядок у кейса важливіший.

**Свої призи карти (1.5.0):** розділ `maps` усередині кейса в `cases/cases-templates.yml`. `maps: {}` — усюди спільні призи. Ім'я карти — група з `world-groups`, її коротке ім'я або ім'я світу; про невідоме ім'я плагін попередить у консолі. Командами: `/ibcase template map donate here copy|empty|reset` і `/ibcase addprize`. → [Один кейс, свої призи на кожній карті (1.5.0)](GUIDE.uk.md#case-maps)

Права: `ibeconomy.case.admin` (OP) — створення кейсів, ключі й тотеми; `ibeconomy.case.use` (усім) — відкриття. Грошові операції в історії — `CASE_OPEN` / `CASE_WIN` / `CASE_REFUND`. Плейсхолдери: `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` (+ `_<шаблон>`), `%ibeco_cases_opened%`.

<a id="currency-files"></a>
## Файли валют

Кожен файл у `currencies/` — одна валюта; ім'я файлу — її id (`dollars`, `rubies`). Скопіюйте файл, щоб додати валюту.

| Налаштування | За замовчуванням (dollars / rubies) | Що робить |
|---|---|---|
| `primary` | `true` / `false` | Основна валюта (Vault, магазини, роботи). Рівно одна. |
| `enabled` | `true` | Увімк/вимк. |
| `name` / `name-plural` | `Dollar / Dollars`, `Ruby / Rubies` | Назви. |
| `symbol` | `$` / `♦` | Символ. |
| `format` | `{amount}{symbol}` / `{amount} {symbol}` | Як виглядає сума. |
| `decimals` | `2` / `0` | Знаків після коми. |
| `icon` | `GOLD_INGOT` / `EMERALD` | Предмет у меню. |
| `per-world-group` | `true` / `false` | `true` — свій баланс на кожній карті; `false` — один на сервер. |
| `starting-balance` | `500` / `0` | Гроші нового гравця. |
| `starting-balance-per-group` | `{}` | За картами: `hub_group: 0` (або `/ibe startbalance`). |
| `max-balance` | `-1` | Максимум (`-1` — немає). |
| `allow-negative` / `min-balance` | `false` / `0` | Чи можна в мінус і наскільки. |
| `pay.enabled` | `true` | Можна переказувати через `/pay`. |
| `pay.tax-percent` | `0` | Податок на переказ. |
| `pay.minimum` | `1` | Мінімальний переказ. |
| `pay.cooldown-seconds` | `0` / `5` | Перерва між переказами. |
| `protected-from-wipes` | `false` / `true` | Для вайпу потрібен `--force`. |
| `permission` | `""` | Хто бачить і використовує (порожньо — усі). |
| `command.name` / `aliases` | `""` / `rubies [ruby]` | Своя команда: `/rubies give|take|set`. |
| `show-in-top` | `true` | Показувати в `/baltop`. |

<a id="casino"></a>
## Казино

Дев'ять ігор і меню `/casino` — [як вони працюють](GUIDE.uk.md#casino). За замовчуванням вимкнено. `<гра>` — `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`.

Файли: `game/casino.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `casino.enabled` | `true` | Увімк/вимк усього казино (азартні ігри). |
| `casino.command` / `aliases` | `casino` / `[]` | Команда меню. |
| `casino.allow-extra-currencies` | `false` | Можна ставити рубіни й інші дод. валюти (`false` — лише основна, що б не було в `currency`). |
| `casino.daily-loss-limit` | `0` | Скільки гравець може програти за день в усіх іграх разом; `0` — без ліміту. |
| `casino.broadcast-win` | `10000` | Оголошувати в чат виграші більші за цю суму; `0` — ніколи. |
| `casino.block-alts` | `true` | Не можна грати проти свого твінка (той самий IP). |
| `casino.disabled-maps` | `[hub]` | Карти, за які грати не можна, наприклад `[hub]`. Голограма, кнопка, NPC або автомат з картою грають за свою карту навіть у хабі. |
| `casino.<гра>.enabled` | `true` | Увімк/вимк однієї гри. |
| `casino.<гра>.command` / `aliases` | — | Команда гри (`/coinflip` `[cf]`, `/jackpot` `[jp]`, `/rps`, `/crash`, `/roulette`, `/mines`, `/tower`, `/slots`, `/blackjack` `[bj]`). |
| `casino.<гра>.currency` | `""` | Валюта; `""` — основна. |
| `casino.<гра>.min` / `max` | `10` / `100000` · `50000` · `10000` | Межі ставки (ігри між гравцями 100000, проти сервера 50000, слоти 10000). |
| `casino.<гра>.daily-plays` | `10` · `0` | Ігор на день на гравця: проти сервера `10`, між гравцями `0`; `0` — без ліміту. `ibeconomy.casino.unlimited` його не помічає. |
| `casino.<гра>.quick-bets` | `[100, 1000, 5000, 10000]` | Кнопки ставок у меню гри. |
| `casino.coinflip\|jackpot\|rps.fee-percent` | `5` | Податок з банку гравців до скарбниці, %. |
| `casino.coinflip.max-open` / `expire-minutes` | `3` / `10` | Відкритих ставок на гравця на дошці · скільки вони чекають. |
| `casino.coinflip.expire-seconds` | `60` | Скільки чекає прямий виклик. |
| `casino.coinflip.broadcast-bet` | `10000` | Оголошувати в чат ставки більші за цю суму; `0` — ніколи. |
| `casino.jackpot.duration-seconds` / `wait-minutes` / `max-players` | `60` / `5` / `20` | Довжина раунду після другого гравця · повернення, якщо ніхто не ввійшов · гравців у раунді. |
| `casino.rps.expire-seconds` / `pick-seconds` | `60` / `20` | Скільки чекає виклик · час на вибір. |
| `casino.crash\|mines\|tower.house-edge` | `10` | Перевага сервера, %. |
| `casino.crash.betting-seconds` / `speed` / `max-multiplier` | `10` / `0.08` / `50` | Час ставок · швидкість росту множника · найвища точка. |
| `casino.roulette.round-seconds` | `30` | Час між обертаннями. |
| `casino.roulette.payout-red` / `payout-black` / `payout-green` | `2` / `2` / `14` | Виплати (× ставка) за червоне, чорне, зелене. |
| `casino.mines.default-mines` | `3` | Мін, якщо вказана лише сума. |
| `casino.tower.default-mode` | `medium` | `easy` (4 плитки) · `medium` (3) · `hard` (2). |
| `casino.slots.play-by-command` | `false` | `/slots` відкриває слоти будь-де (без автомата). |
| `casino.slots.symbols` | 6 символів | Символи: `item`, `weight` (як часто), `pay3` (три однакових, × ставка), `pay2` (пара). У меню слотів видно % повернення. |

Ще: `treasury.collect.casino` (`true`) — податок джекпоту й КНП іде до скарбниці (для монетки — `treasury.collect.coinflip`). Типи в історії: `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND`, `HOUSE_BET`, `HOUSE_WIN`. Ігрові автомати зберігаються в `casino-slots.yml`. Права: `ibeconomy.casino`, `ibeconomy.casino.<гра>`, `ibeconomy.casino.admin`, `ibeconomy.casino.unlimited`.

<a id="auction"></a>
## Аукціон і пошта

`/ah` і `/ibmail` — [як це працює](GUIDE.uk.md#auction). У кожної карти свій аукціон.

Файли: `shops/auction.yml`

| Налаштування | Типово | Що робить |
|---|---|---|
| `auction.enabled` | `true` | Увімк/вимк. |
| `auction.command` / `aliases` | `ah` / `[auction]` | Команда аукціону. |
| `auction.mail-command` / `mail-aliases` | `mail` / `[parcels]` | Команда пошти. |
| `auction.disabled-maps` | `[hub]` | На цих картах аукціон не відкривається; гравець бачить, де він працює. Пошта працює всюди. |
| `auction.currencies` | `[dollars]` | Валюти для продажу; перша — якщо валюту не вказано. |
| `auction.duration-hours` / `bid-duration-hours` | `48` / `24` | Скільки висить лот із ціною · тривають торги зі ставками. |
| `auction.bid-step-percent` | `5` | Наступна ставка щонайменше на стільки % вища. |
| `auction.anti-snipe-seconds` | `60` | Ставка в останні секунди продовжує торги на цей час. |
| `auction.listing-fee-percent` | `0` | Збір за виставлення й зміну ціни, % від ціни, у скарбницю. |
| `auction.tax` | `default: 5`, VIP 4 … Ultra 1 | Податок із продажу % за правами; береться найменший. Будь-які права й групи. |
| `auction.limits` | `default: 5`, VIP 7 … Ultra 20 | Лотів одночасно за правами; береться найбільший. |
| `auction.price-limits.<валюта>.min` / `max` | `1` / `0` | Межі ціни; `0` — без обмеження. |
| `auction.blacklist` | бедрок, бар'єр, командні блоки, спавнер… | Що не можна продати й надіслати. |
| `auction.parcels` | `true` | `/ibmail send`. |
| `auction.mail-own-command` | `ibmail` | наша пошта своїм ім'ям: `/mail` часто займають CMI та EssentialsX, а `/ibmail` завжди наша; її пишуть повідомлення плагіна. `""` — не потрібна (1.5.8) |
| `auction.announce` / `announce-from` | `false` / `1000` | Оголошувати нові лоти від цієї ціни на їхній карті. |

Також: `treasury.collect.auction` (`true`) — податок і збори йдуть у скарбницю карти. Лоти й пошта зберігаються в `auction-data.yml`. Історія: `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`. Права: `ibeconomy.auction`, `ibeconomy.auction.admin`.

<a id="quests"></a>
## Завдання

`/quests` — [як це працює](GUIDE.uk.md#quests).

Файли: `game/quests.yml`

| Налаштування | Типово | Що робить |
|---|---|---|
| `quests.enabled` | `true` | Увімк/вимк. |
| `quests.command` / `aliases` | `quests` / `[tasks]` | Команда. |
| `quests.disabled-maps` | `[hub]` | Тут завдання не зараховуються. |
| `quests.maps` | `[]` | Карти зі своїми завданнями й прогресом; порожньо — усі, крім `disabled-maps`. |
| `quests.currency` | `""` | Валюта грошових нагород; `""` — основна. |
| `quests.daily-count` / `weekly-count` | `3` / `2` | Скільки завдань гравець отримує на день · на тиждень. |
| `quests.pool.<id>.period` | `daily` | `daily` або `weekly`. |
| `quests.pool.<id>.type` | — | `sell-money`, `sell-items`, `mine`, `kill`, `case-open`, `auction-sell`, `auction-buy`, `casino-play`, `casino-win`, `daily`; 1.5.7: `chop`, `auction-lot`, `helper`, `job-join`, `clan-join`, `privat-place`, `shop-buy`, `kit`, `menu`, `bank`, `pay`, `order`, `realty`, `map-visit`. |
| `quests.pool.<id>.filter` | `""` | Матеріал, моб, кейс або гра (підходить частина назви: `DIAMOND`). |
| `quests.pool.<id>.target` | — | Скільки потрібно. |
| `quests.pool.<id>.name` / `icon` | — | Назва (працює `{t:ключ}`) · іконка. |
| `quests.pool.<id>.maps` | `[]` | Лише ці карти; порожньо — будь-яка. |
| `quests.pool.<id>.reward` | — | `money`, `currency`, `xp` (сезонний пропуск), `commands`. |

<a id="season-pass"></a>
## Сезонний пропуск

`/pass` — [як це працює](GUIDE.uk.md#season-pass).

Файли: `game/pass.yml`

| Налаштування | Типово | Що робить |
|---|---|---|
| `pass.enabled` | `true` | Увімк/вимк. |
| `pass.command` / `aliases` | `pass` / `[battlepass]` | Команда. |
| `pass.reset` | `monthly` | Новий сезон: `monthly`, `weekly`, `never`. |
| `pass.mode` | `per-map` | `per-map` — свій пропуск на кожній карті; `server` — один на сервер, гроші на обрану карту. |
| `pass.maps` / `disabled-maps` | `[]` / `[hub]` | Карти з пропуском (per-map); порожньо — усі, крім `disabled-maps`. |
| `pass.map-levels.<карта>` | `{}` | Свої рівні й нагороди для карти (інакше `levels`). |
| `pass.xp-per-level` | `100` | Досвіду на рівень. |
| `pass.premium-permission` / `premium-name` | `group.vip` / `VIP` | Кому преміум-гілка · як вона називається в меню. |
| `pass.levels.<n>.free` / `premium` | 10 рівнів | Нагорода: `money`, `currency`, `commands`, `text`, `icon`. |

<a id="economy-events"></a>
## Економічні івенти

[Як це працює](GUIDE.uk.md#economy-events).

Файли: `economy/economy-events.yml`

| Налаштування | Типово | Що робить |
|---|---|---|
| `economy-events.enabled` | `true` | Увімк/вимк для всіх івентів. |
| `economy-events.announce` | `true` | Оголошувати початок і кінець у чаті. |
| `economy-events.click` | `chat` | `/events` і клік по голограмі: `chat` — список у чат, `menu` — меню. |
| `economy-events.command` / `aliases` | `events` / `[ecoevents]` | Команда списку івентів. |
| `economy-events.list.<id>.enabled` | `false` (приклади) | Увімк/вимк одного івенту. |
| `economy-events.list.<id>.name` | — | Назва (працює `{t:ключ}`). |
| `economy-events.list.<id>.days` | `[]` | `MON`…`SUN`; порожньо — щодня. |
| `economy-events.list.<id>.from` / `to` | `"00:00"` / `"23:59"` | Час (сервера); може йти через північ. |
| `economy-events.list.<id>.earnings-multiplier` | `1` | Гроші за мобів і руду ×N. |
| `economy-events.list.<id>.sell-multiplier` | `1` | Ціни `/sell` ×N. |
| `economy-events.list.<id>.quest-xp-multiplier` | `1` | Досвід пропуску за завдання ×N. |
| `economy-events.list.<id>.shop-discount` | `0` | Знижка в донат-магазині, %. |
| `economy-events.list.<id>.casino-edge-minus` | `0` | Зменшити перевагу казино на стільки %. |
| `economy-events.list.<id>.maps` | `[]` | Лише ці карти; порожньо — усі. |

<a id="main-menu"></a>
## Головне меню

[Як це виглядає](GUIDE.uk.md#main-menu).

Файли: `interface/menu.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `menu.enabled` | `true` | Увімк/вимк. |
| `menu.command` / `aliases` | `ibmenu` / `[]` | Команда. |
| `menu.style` | `chest` | `auto` — вікно-діалог Minecraft на сервері й клієнті 1.21.6+, скриня в інших; `dialog` — завжди пробувати вікно; `chest` — завжди скриня (так за замовчуванням з 1.5.5, звичайна скриня в усіх). |
| `menu.columns` | `2` | Кнопок у ряду вікна (1-4). |
| `menu.button-width` | `150` | Ширина кнопки у вікні. |
| `menu.hide-unavailable` | `true` | Ховати кнопки вимкнених функцій. |
| `menu.home-button` | `true` | «Назад» унизу вікон: у вікно, звідки прийшов гравець; `false` — без кнопки |
| `menu.home-menu` | `hub` | Своє «головне» меню з `menus/` (назва файлу без `.yml`) для карт, у яких немає свого меню (`hand-item: true`). `hub` — меню хабу (за замовчуванням), `""` — меню економіки |
| `menu.one-world-preview` | `true` | Новий сервер з одним світом, карти не налаштовані: меню, магазини, набори, склад і коваль карт Анархії й Виживання відкриваються для перегляду, а чат пише, що налаштувати. Вимкнеться сам, коли ваш світ вписано в `maps` меню карти. `false` — не відкривати |
| `menu.hub-world` / `menu.hub-use-command` | `hub` / `true` | Світ для `[action] hub`, якщо немає команди `/hub` (регістр неважливий). `hub-use-command: false` — завжди телепорт у цей світ. 1.4.5. |
| `menu.windows` | `true` | 1.5.7: `/termdeposit`, `/exchange`, `/loan`, `/lottery` та інші команди без слів відкривають [вікно з кнопками](GUIDE.uk.md#windows). `false` — відповідають у чаті, як раніше. Команди зі словами працюють у будь-якому разі |
| `menu.dialog-screens` | `true` | Вікна й у функцій (1.21.6+): банк, вклади, обмін, лотерея, страховка, нагороди за голову, спільні рахунки, цілі, щоденна нагорода, топ. `false` — старі меню-скрині й чат. |
| `menu.clan-dialogs` | `true` | Клани: суми, назва, тег і опис вводяться у вікні (1.21.6+). `false` — у чаті. Самі меню кланів завжди скрині. |
| `menu.extra-lines` | `[]` | Свої рядки під балансом (`&` кольори, PlaceholderAPI). |
| `menu.buttons.<id>.action` | id кнопки | Дія як `click` у голограм: `bank`, `deposits`, `pay`, `history`, `shop`, `auction`, `quests`, `pass`, `casino:menu`, `top`, `daily`, `mail`, `realty`, `privat-shop`, `clan`, `exchange`, `bounty`, `lottery`, `trader:<id>`, `case:<шаблон>`... |
| `menu.buttons.<id>.command` | — | Команда гравця замість дії; `{player}`, `{amount}`, `{text}` беруться з `inputs`. |
| `menu.buttons.<id>.inputs` | `[]` | Поля вікна (`player`, `amount`, `text`). У скрині команда вставляється в рядок чату. |
| `menu.buttons.<id>.icon` / `color` / `title` / `symbol` / `permission` | — | Предмет у скрині, колір назви, своя назва (порожньо — з lang), право (немає права — немає кнопки). `symbol` — значок перед назвою (`""` — без значка). |
| `menu.admin.enabled` / `permission` | `true` / `ibeconomy.menu.admin` | Розділ для адмінів (`/ibmenu admin`). |
| `menu.admin.buttons.<id>` | players, give, take, set, history, treasury, holograms, traders, backup, update, reload | Ті самі поля, що в кнопок; у кожної своє право. |

<a id="custom-menus"></a>
## Власні меню (1.4.5)

[Як це виглядає](GUIDE.uk.md#custom-menus).

Файли: `interface/custom-menus.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `custom-menus.enabled` | `true` | Увімк./вимк. |
| `custom-menus.command / aliases` | `ibmenus / [cmenu]` | Команда: open, list, reload. |
| `custom-menus.folder` | `menus` | Тека з файлами меню всередині plugins/IBEconomy. |
| `custom-menus.buy-sound / sell-sound` | `ENTITY_EXPERIENCE_ORB_PICKUP` | Звук після купівлі / продажу товару. |
| `custom-menus.dynamic-prices.enabled` | `false` | Плаваючі ціни товарів shop:. |
| `custom-menus.dynamic-prices.step / change-percent` | `64 / 5` | Кожні step куплених/проданих штук ціна змінюється на change-percent %. |
| `custom-menus.dynamic-prices.min-percent / max-percent` | `50 / 200` | Межі ціни у % від звичайної. |
| `custom-menus.dynamic-prices.recover-percent-per-hour` | `10` | Як швидко ціна повертається до звичайної. |
| `custom-menus.dynamic-prices.per-map` | `true` | У кожної карти своя ціна. |

<a id="jobs"></a>
## Професії (1.4.5)

[Як це виглядає](GUIDE.uk.md#jobs).

Файли: `game/jobs.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `jobs.enabled / command / aliases` | `true / jobs / [job]` | Увімк./вимк. і команда. |
| `jobs.currency` | `""` | Валюта оплати (порожньо — основна, гроші карти). |
| `jobs.max-jobs / max-jobs-permissions` | `1 / {ibeconomy.jobs.vip: 2}` | Професій одночасно; більше за правом. |
| `jobs.rejoin-cooldown-minutes / keep-level` | `30 / true` | Пауза після звільнення; рівень зберігається. |
| `jobs.max-level / level-bonus-percent` | `50 / 5` | Максимальний рівень; +% оплати за рівень. |
| `jobs.xp-base / xp-power / xp-per-money` | `100 / 1.5 / 1` | Досвід до рівня = xp-base × рівень^xp-power; досвіду за 1 оплати. |
| `jobs.action-bar / disabled-maps` | `true / [hub, lobby, spawn]` | Оплата над хотбаром; карти, де не платять. |
| `jobs.anti-abuse.no-placed-blocks / no-spawner-mobs` | `true / true` | Не платити за поставлені блоки і мобів зі спавнерів. |
| `jobs.list.<job>` | `woodcutter, miner, farmer, hunter, fisher, builder, terraformer, weaponsmith, enchanter` | name, description, icon, permission, break / harvest / kill / fish / place: {КЛЮЧ: оплата}, level-commands: {N: [...]}. |

<a id="boosters"></a>
## Бустери (1.4.5)

[Як це виглядає](GUIDE.uk.md#boosters).

Файли: `game/boosters.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `boosters.enabled / command / aliases` | `true / booster / [boosters, boost]` | Увімк./вимк. і команда. |
| `boosters.applies-to` | `[earnings, sell, jobs]` | Що множать бустери. |
| `boosters.stack` | `true` | Особистий × загальний перемножуються; false — більший. |
| `boosters.to-treasury` | `true` | Гроші за бустери — у казну. |
| `boosters.list.<id>` | `x1_5, x2, x2-rubies` | name, multiplier, minutes, price, currency (порожньо — основна; rubies), global, icon, permission, enabled. |

<a id="top-statues"></a>
## Статуї топу (1.4.5)

[Як це виглядає](GUIDE.uk.md#top-statues).

Файли: `holograms/top-statues.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `top-statues.enabled / command / aliases` | `true / ibstatue / [ibstatues, topstatue]` | Увімк./вимк. і команда. |
| `top-statues.style / armor / marker` | `stand / true / true` | stand або head; броня за місцем; без хітбоксу. |
| `top-statues.check-seconds` | `5` | Як часто статуї перевіряються й оновлюються. |
| `top-statues.label-height / head-scale / background-alpha` | `2.35 / 1.6 / 64` | Висота напису, розмір голови (head), тло напису. |
| `top-statues.podium-spacing / podium-heights` | `2.0 / [0, 0, 0]` | Відстань між статуями п'єдесталу та їх підйом. |
| `top-statues.colors / lines` | `1 &6, 2 &f, 3 &#CD7F32` | Кольори місць і рядки напису ({color} {place} {name} {amount} {currency} {map}). |

Файли: `game/daily.yml` · `shops/traders-settings.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `daily.milestones` | `7: 1000, 14: 3000, 30: 50 rubies` | День серії → amount, currency, commands, broadcast (1.4.5). |
| `traders.floating-prices` | `true` | Плаваючі ціни торговців (price-drop-*, price-rise-*); false — постійні (1.4.5). |
| `traders.shop-floor` | `true` | `true` — монетний торговець не продає дешевше, ніж `/shop` карти, де він стоїть |

<a id="menu-items"></a>
## Предмети-меню (1.4.5)

[Як це виглядає](GUIDE.uk.md#menu-items).

Файли: `interface/menu-items.yml`

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `menu-items.enabled` | `true` | Увімк./вимк. |
| `menu-items.give-on` | `[join, world-change, respawn]` | Коли видавати предмети. |
| `menu-items.held-slot / delay-ticks` | `-1 / 4` | Яку комірку вибрати (-1 — не чіпати); затримка після входу. |
| `menu-items.protect / left-click / open-from-inventory` | `true / true / true` | У скриню не покласти; ЛКМ теж відкриває; правий клік в інвентарі відкриває. |
| `menu-items.movable / hide-on-drop / hidden-until` | `true / true / world-change` | Предмет рухається своїм інвентарем; Q прибирає його, при кожному вході на карту він повертається (`join` — лише при новому вході на сервер). |
| `menu-items.replace-old-items / disabled-gamemodes` | `true / [SPECTATOR]` | Замінювати старі предмети ItemJoin; режими без предметів. |
| `menu-items.items.<id>` | `hub, anarchy, survival, main` | worlds ("*" — інші), except-worlds, slot, material, name, lore, glow, model-data, open (меню) або action, permission. |

<a id="join-kits"></a>
## Набори (кіти): при вході, командою і кліком (1.4.6–1.4.7)

[Як це виглядає](GUIDE.uk.md#join-kits). Самі набори — у `plugins/IBEconomy/game/kits.yml`, кожне налаштування описано на початку файлу.

| Налаштування | За замовчуванням | Що робить |
|---|---|---|
| `join-kits.enabled` | `true` | Увімк./вимк. |
| `join-kits.on-world-change / delay-ticks` | `true / 20` | Перевіряти й при зміні світу; затримка після входу. |
| `join-kits.to-treasury` | `true` | Гроші за платні набори — у скарбницю. |

<a id="promotions"></a>
## Акції магазину й ціни /sell

Файли: `shops/sell.yml`

| Налаштування | Типово | Що робить |
|---|---|---|
| `sell.floating.per-map` | `true` | У кожної карти своя плаваюча ціна `/sell`: пшениця, продана на Анархії, дешевшає лише на Анархії. `false` — одна ціна на всі карти. |
| `shops/shop.yml`: `sale: {percent, until}` | — | Знижка на один товар до дати (`"2026-12-31 23:59"`, порожньо — без кінця); стара ціна закреслена. |
| `shops/shop.yml`: `stock` | — | Скільки штук може купити весь сервер; в описі видно залишок, потім «Розпродано». |
| `shops/shop.yml`: `daily-deal: {percent}` | — | Один товар магазину на день (у всіх однаковий) — товар дня з цією знижкою. |

Знижки не додаються: діє найбільша з акції, товару дня, знижки рангу та знижки [івенту](#economy-events). [Як це виглядає](GUIDE.uk.md#donation-shop).

**Оновлення з 1.3.x.** `config-version` тепер `12` (1.4.0). Під час першого запуску в `config.yml` з коментарями додаються розділи `auction`, `quests`, `pass`, `economy-events`, `sell.floating.per-map` і `treasury.collect.auction`; ваші значення не чіпаються. Нові шаблони голограм (`auction`, `quests`, `pass`, `eco-event`, `auction-top`, `quests-top`) і заготовки торговців додаються в `holograms/holograms-templates.yml` і `shops/traders-templates.yml` під час запуску та `/ibe reload`. Щоб отримати нову версію шаблону, який у вас уже є, видаліть його з файлу й зробіть `/ibe reload`. **З 1.4.1** (`config-version: 13`) перший запуск ще й один раз лагодить файли: `config.yml`, `shops/shop.yml`, `holograms/holograms-templates.yml`, `shops/traders-templates.yml` і `cases/cases-templates.yml` отримують порядок і коментарі нового встановлення, дописуються всі відсутні налаштування (ваші списки — карти, завдання, рівні, івенти, драбини рангів, магазини — не чіпаються), порожні значення там, де має бути `false`, знову отримують `false`, старий розділ `coinflip:` видаляється. Ваші значення зберігаються; копія кожного зміненого файлу — `*.before-1.4.1`.

<a id="v150"></a>
## Нове в 1.5.0: заявки, біржа, магазини, скриня-скупник, платні команди, голоси

[Майстер налаштування](GUIDE.uk.md#setup-wizard) · [Редактор у грі](GUIDE.uk.md#editor) · [Заявки на купівлю](GUIDE.uk.md#orders) · [Біржа та історія цін](GUIDE.uk.md#market) · [Магазини гравців: вітрина й пошук](GUIDE.uk.md#player-shops) · [Скриня-скупник і жезл](GUIDE.uk.md#sell-chests) · [Платні команди](GUIDE.uk.md#command-costs) · [Нагороди за голоси](GUIDE.uk.md#votes) · [Автобаланс](GUIDE.uk.md#auto-balance) · [Пошук дюпа](GUIDE.uk.md#dupe-watch)

Файли: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml`

| Налаштування | Типово | Що робить |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Увімк/вимк, команда та її аліаси. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Валюти заявок; карти без заявок. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Через скільки годин заявка закриється й поверне гроші; максимум предметів в одній заявці. |
| `orders.tax / limits` | `5 / 5` | Податок із продавця, % і скільки заявок одночасно — сходинки прав. |
| `orders.announce / blacklist` | `false / []` | Оголошувати нові заявки на карті; предмети, які не можна замовити. |
| `auction.price-history.enabled / days` | `true / 30` | Історія цін у `/ah`; скільки днів зберігати. |
| `market.sell-price-multiplier` | `1.65` | Базова ціна товарів `auto` = ціна `/sell` × це число. Нижче 1.5 гравці можуть почати перепродавати з прибутком. |
| `market.shop-floor` | `true` | `true` — річ, у якої в `/shop` карти своя ціна, біржа дешевше не продає |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Як далеко ціна відходить від базової; різниця між купівлею та продажем. |
| `market.step / move-percent` | `256 / 5` | Скільки штук зсувають ціну й на скільки %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Як швидко ціна повертається до базової; випадкові коливання за годину. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Виторг гравця на біржі за день (сходинки прав, 0 — без ліміту); максимум штук за угоду. |
| `market.per-map / disabled-maps` | `true / [hub]` | Своя ціна на кожній карті; карти без біржі. |
| `shops/exchange-market.yml`: `goods` | `auto` | Товари: `auto`, число або `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Вітрина над скринею: увімк/вимк, напис із ціною, ховати порожні, висота, розмір, дальність. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Телепорт із `/findshop` (потрібне ще право); перезарядка. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Координати в `/findshop`; команда зі своїми магазинами. |
| `player-shops.server-signs` | `true` | Показувати в `/findshop` серверні таблички `[Buy]` / `[Sell]` із позначкою «Магазин сервера». |
| `sell-chests.daily-limit` | `10000` | Жорсткий денний ліміт грошей, спільний на всі скрині й жезл гравця. «Без ліміту» не буває. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Як часто скриня продає, % від ціни `/sell`, скринь на гравця, ціна `/sellchest buy` (0 — не продається). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Предмет-жезл, використань (0 — нескінченно), % від ціни `/sell`, ціна `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Де жезл працює в приватах: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Чи збільшують цей дохід бустери й івенти (ліміт лишається). |
| `command-costs.commands.<command>` | `0` | Ціна команди: `0` — безкоштовно, `50`, `"5 rubies"`; `"kit vip"` — лише з цим аргументом. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | Від якої суми просити повторити (0 — ніколи); писати, скільки списано; гроші в казну. |
| `votes.money / currency / commands` | `250 / "" / []` | Гроші й команди консолі за кожен голос. |
| `votes.streak / party` | `3, 7 / 50` | Подарунки за дні поспіль; спільна мета для всіх у мережі. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Сайти в `/vote`; карта для доларів із хаба; скільки голосів чекають гравця не в мережі. |
| `auto-balance.enabled / report-only` | `false / false` | Типово вимкнено; `report-only: true` — лише звіт, нічого не змінюється. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Мета зростання, % на день; допуск; найбільший крок за день; межі зміни доходу. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Що змінює; за скільки днів рахувати зростання; година перевірки. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Скільки штук «нізвідки» — вже тривога; як часто перевіряти. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Заморозити гроші гравця при тривозі; приховані номери на цінностях, що не складаються. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | До оподатковуваних доходів додано зарплату професій і скриню-скупника (у ваш список — автоматично). |

<a id="v151"></a>
## Нове в 1.5.1: досягнення, колекції, контракти, живий аукціон, подарунки, вайп

[Досягнення](GUIDE.uk.md#achievements) · [Колекції](GUIDE.uk.md#collections) · [Контракти сервера](GUIDE.uk.md#contracts) · [Живий аукціон](GUIDE.uk.md#live-auction) · [Моя статистика](GUIDE.uk.md#my-stats) · [Подарунки з донат-магазину](GUIDE.uk.md#gifts) · [Кейси мишкою](GUIDE.uk.md#case-editor) · [Перевірка налаштувань](GUIDE.uk.md#doctor) · [Магазини з ShopGUI+ та EconomyShopGUI](GUIDE.uk.md#shop-import) · [Керування з сайту та звіт у Discord](GUIDE.uk.md#web-manage) · [Вайп грошей за розкладом](GUIDE.uk.md#wipe-schedule) · [Файли по папках, голограми, плейсхолдери](GUIDE.uk.md#v151-files)

Файли: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml` · `game/contracts-settings.yml` · `admin/web-panel.yml` · `admin/wipe-schedule.yml` · `shops/donation-market.yml` · `holograms/player-tops.yml` · `holograms/top-rewards.yml` · `shops/traders-settings.yml`

| Налаштування | Типово | Що робить |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Увімк/вимк, команда та її аліаси. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Валюти заявок; карти без заявок. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Через скільки годин заявка закриється й поверне гроші; максимум предметів в одній заявці. |
| `orders.tax / limits` | `5 / 5` | Податок із продавця, % і скільки заявок одночасно — сходинки прав. |
| `orders.announce / blacklist` | `false / []` | Оголошувати нові заявки на карті; предмети, які не можна замовити. |
| `auction.price-history.enabled / days` | `true / 30` | Історія цін у `/ah`; скільки днів зберігати. |
| `market.sell-price-multiplier` | `1.65` | Базова ціна товарів `auto` = ціна `/sell` × це число. Нижче 1.5 гравці можуть почати перепродавати з прибутком. |
| `market.shop-floor` | `true` | `true` — річ, у якої в `/shop` карти своя ціна, біржа дешевше не продає |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Як далеко ціна відходить від базової; різниця між купівлею та продажем. |
| `market.step / move-percent` | `256 / 5` | Скільки штук зсувають ціну й на скільки %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Як швидко ціна повертається до базової; випадкові коливання за годину. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Виторг гравця на біржі за день (сходинки прав, 0 — без ліміту); максимум штук за угоду. |
| `market.per-map / disabled-maps` | `true / [hub]` | Своя ціна на кожній карті; карти без біржі. |
| `shops/exchange-market.yml`: `goods` | `auto` | Товари: `auto`, число або `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Вітрина над скринею: увімк/вимк, напис із ціною, ховати порожні, висота, розмір, дальність. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Телепорт із `/findshop` (потрібне ще право); перезарядка. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Координати в `/findshop`; команда зі своїми магазинами. |
| `player-shops.server-signs` | `true` | Показувати в `/findshop` серверні таблички `[Buy]` / `[Sell]` із позначкою «Магазин сервера». |
| `sell-chests.daily-limit` | `10000` | Жорсткий денний ліміт грошей, спільний на всі скрині й жезл гравця. «Без ліміту» не буває. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Як часто скриня продає, % від ціни `/sell`, скринь на гравця, ціна `/sellchest buy` (0 — не продається). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Предмет-жезл, використань (0 — нескінченно), % від ціни `/sell`, ціна `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Де жезл працює в приватах: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Чи збільшують цей дохід бустери й івенти (ліміт лишається). |
| `command-costs.commands.<command>` | `0` | Ціна команди: `0` — безкоштовно, `50`, `"5 rubies"`; `"kit vip"` — лише з цим аргументом. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | Від якої суми просити повторити (0 — ніколи); писати, скільки списано; гроші в казну. |
| `votes.money / currency / commands` | `250 / "" / []` | Гроші й команди консолі за кожен голос. |
| `votes.streak / party` | `3, 7 / 50` | Подарунки за дні поспіль; спільна мета для всіх у мережі. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Сайти в `/vote`; карта для доларів із хаба; скільки голосів чекають гравця не в мережі. |
| `auto-balance.enabled / report-only` | `false / false` | Типово вимкнено; `report-only: true` — лише звіт, нічого не змінюється. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Мета зростання, % на день; допуск; найбільший крок за день; межі зміни доходу. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Що змінює; за скільки днів рахувати зростання; година перевірки. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Скільки штук «нізвідки» — вже тривога; як часто перевіряти. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Заморозити гроші гравця при тривозі; приховані номери на цінностях, що не складаються. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | До оподатковуваних доходів додано зарплату професій і скриню-скупника (у ваш список — автоматично). |
| `achievements.enabled / command / aliases / disabled-maps` | `true / achievements / [ach] / [hub]` | Увімк/вимк, команда, синоніми, карти, де нічого не зараховується. Список — у `game/achievements.yml`. |
| `achievements.broadcast / reset-on-wipe` | `true / false` | Сказати гравцям карти про досягнення; починати заново після вайпу грошей карти. |
| `collections.*` | `[hub]` | Те саме для колекцій. Список — у `game/collections.yml`. |
| `contracts.enabled / command / disabled-maps / max-active` | `true / contracts / [hub] / 3` | Увімк/вимк, команда, карти без контрактів, скільки контрактів на карті одночасно. |
| `contracts.auto.enabled / pause-minutes / min-players` | `true / 60 / 1` | Самому починати випадкові заготовки; перерва між контрактами; скільки гравців має бути на карті. |
| `contracts.auto-reward-multiplier` | `1.5` | Нагорода `auto` = ціна `/sell` × кількість × це число. |
| `contracts.pay-partial / bonus-min-percent` | `true / 5` | Платити за здану частину, якщо не встигли; з якого внеску, %, дають речі й команди нагороди. |
| `contracts.max-share-percent / announce / warn-minutes` | `100 / true / 60` | Скільки % може здати один гравець; повідомлення в чаті; нагадування перед кінцем. |
| `auction.live.enabled / command / aliases` | `true / bid / [liveauction]` | Увімк/вимк, команда для ставок, синоніми. |
| `auction.live.maps / disabled-maps / currency` | `[] / [hub] / ""` | Де може пройти живий аукціон; валюта ставок (порожньо — основна). |
| `auction.live.every-minutes / min-players / duration-seconds` | `60 / 2 / 120` | Як часто; скільки гравців треба на карті; скільки триває. |
| `auction.live.step-percent / extend-seconds / announce-everywhere` | `5 / 10 / true` | Крок ставки; на скільки пізня ставка подовжує торги; сказати гравцям інших карт. |
| `auction.live.bids-from-hub` | `true` | Вікно відкривається через `/bid` або кліком по голограмі: кнопки ставок (найменша, +10%, +25%, +50%) і своя сума. Ставити можна й з хабу (`auction.live.bids-from-hub`): гроші беруться з карти торгів, приз видається сам, щойно переможець зайде на цю карту. |
| `my-stats.enabled / command / aliases` | `true / mystats / [moneystats]` | Увімк/вимк, команда, синоніми. |
| `donation-shop.gifts.enabled / not-for-gift` | `true / []` | Подарунки в донат-магазині; id товарів, які дарувати не можна. |
| `web-panel.manage.enabled` | `false` | Зміни через веб-панель. За замовчуванням вимкнено. |
| `web-panel.manage.money / prices / features / max-amount` | `true / true / true / 1000000` | Що можна змінювати з сайту; більше за одну операцію не видати (0 — без межі). |
| `daily-report.enabled / at / currencies / top` | `false / 21:00 / [] / 3` | Звіт у Discord: за замовчуванням вимкнено, час, валюти (порожньо — усі), скільки найбагатших. |
| `wipe-schedule.enabled / when / maps` | `false / monthly 1 18:00 / [anarchy]` | За замовчуванням вимкнено; дата: `monthly 1 18:00`, `weekly friday 18:00`, `once 2027-01-15 18:00`; карти. |
| `wipe-schedule.currency / amount / warn-minutes` | `"" / 0 / [1440, 60, 10, 1]` | Валюта (порожньо — основна); скільки лишиться в кожного; попередження, хвилин до вайпу. |
| `wipe-schedule.rewards` | `1, 2, 3` | Призи за місцями: `money`, `currency`, `items`, `commands`, `text`. |
| `auction.group-items` · `donation-market.group-items` | `true` | Кожен предмет один раз з вікном усіх його пропозицій (`true`) або всі лоти впереміш (`false`). [→](GUIDE.uk.md#donation-market) |
| `donation-market.enabled / command / aliases / disabled-maps / currencies / duration-hours / listing-fee-percent / tax / limits / price-limits / announce / announce-from` | `true / dmarket / [rubymarket] / [hub, survival] / [rubies] / 72 / 0 / 5 / 5 / 1–∞ / false / 100` | Донатний маркет: увімк/вимк, команда, валюти, де закритий, строк лота, збір, податок і ліміти за правами, межі ціни, оголошення. [→](GUIDE.uk.md#donation-market) |
| `player-tops.enabled / command / aliases / online-command / online-aliases / disabled-maps / size / same-victim-minutes / count-same-ip / afk-minutes` | `true / topkills / [killtop] / toponline / [playtop] / [hub] / 10 / 30 / false / 5` | Топ вбивств та онлайну: увімк/вимк, команди, де не рахувати, місць у чаті, хвилин до тієї ж жертви, чи рахувати один IP, хвилин AFK. [→](GUIDE.uk.md#player-tops) |
| `top-rewards.activity.enabled / skip-maps / min-kills / min-minutes / broadcast / discord` · `day`, `week`, `wipe`: `enabled / currency / from-treasury / kills / online / commands` | `true / [] / 1 / 30 / true / true` | Нагороди за ці топи: увімк/вимк, найменше вбивств і хвилин, а для кожного строку — валюта, зі скарбниці чи ні, призи за 1, 2, 3 місце. [→](GUIDE.uk.md#activity-rewards) |
| `traders.hologram` | `true` | Написи над усіма торговцями одразу: `true` — у кожного свій, `name` — лише імена, `none` — нічого. [→](GUIDE.uk.md#labels) |
| `quick-edit.enabled` | `true` | Shift+правий клік по голограмі, жителю, статуї або кейсу відкриває картку редактора (OP або `ibeconomy.quickedit`) |
| `progress-bar.full / empty / full-color / empty-color / length / percent` | `▰ / ▱ / &a / &8 / 10 / true` | Шкала прогресу: символи, кольори, довжина, відсотки. [→](GUIDE.uk.md#progress-bar) |
| `seasons.clear-frozen` | `true` | Перед будь-яким вайпом повернути гроші із заявок, ставок, вкладів і нагород за голову, скасувати старі чеки. |

<!-- 1.5.4 -->
<a id="v154"></a>
## Нове в 1.5.4: налаштування в окремих файлах

Кожен файл починається з пояснення та прикладів російською й англійською. У кожному: `enabled` — увімкнути чи вимкнути, `command` і `aliases` — назви команд, `maps` — [де працює](GUIDE.uk.md#v154-maps).

| | Налаштування | Типово | Що робить |
|---|---|---|---|
| `config.yml` | `server-site / site-show` | `""` / `menus, zone-board: true` | адреса сайту; де її показувати |
| `game/jobs.yml` | `jobs.anti-abuse.no-rebuild` | `true` | будівельник: одне місце оплачується один раз; за зламаний свій блок стільки ж наступних без оплати |
| `config.yml` | `join-kits.window` | `true` | `/ibkit` відкриває вікно |
| `shops/server-shops.yml` | `guard` | `1.4` | ціна купівлі не нижча за ціну продажу × це число |
| `shops/server-shops.yml` | `shops.<shop>.markup` | `5` | у скільки разів купити дорожче, ніж здати |
| `game/big-tools.yml` | `work-in-mines / sneak-breaks-one / harder-by` | `false / true / 1.5` | 3×3 у шахтах; на Shift один блок; наскільки твердішим може бути сусідній |
| `game/ranks.yml` | `salary.enabled / every-minutes` | `true / 30` | зарплата: чи ввімкнена, раз на скільки хвилин гри |
| `game/ranks.yml` | `prefix.min-length / max-length / format` | `2 / 12` | довжина й вигляд свого префікса |
| `game/ranks.yml` | `words.bad / allowed / reserved` |  | погані слова, винятки, зайняті слова |
| `game/zones.yml` | `daily-limit` | `30000` | скільки шахта й лісорубка платять за день |
| `game/zones.yml` | `forest.hits / hit-delay-ms / tree-rest-seconds` | `5 / 250 / 0` | ударів на дерево, найменша пауза, відпочинок дерева в секундах |
| `game/zones.yml` | `forest.pay` | `3 … 5` | плата за дерево за породою |
| `game/zones.yml` | `forest.bonus · mine.bonus` | `12, 25 · 250, 40` | премія: за кожне яке дерево (блок), скільки |
| `game/zones.yml` | `board.mode` | `own` | хто малює табло: `own`, `placeholders`, `off` |
| `shops/buyer.yml` | `upgrades.owner / max-level / percent-per-level / price / price-factor` | `player / 10 / 3 / 2500 / 1.7` | прокачка: чия, скільки рівнів, % за рівень, перша ціна, ріст |
| `shops/buyer.yml` | `auto-sell.maps / every-seconds / hotbar` | `[survival, survival1] / 15 / false` | автопродаж: карти, як часто, чи чіпати панель |
| `shops/storage.yml` | `pages / gift-pages / clear-on-wipe` | `6 / … / false` | ціна кожної сторінки; сторінки в подарунок; чи очищати під час вайпу |
| `shops/storage.yml` | `disabled-maps` | `[hub, lobby, spawn, anarchy]` | карти, де не працює |
| `game/quest-npcs.yml · shops/smith.yml · shops/drinks.yml · shops/announce.yml` | `disabled-maps` | `[hub, lobby, spawn]` | карти, де не працює |
| `shops/smith.yml` | `repair.prices / percent-per-enchant-level` | `40 … 5000 / 5` | ціна повного ремонту за матеріалом; надбавка за рівень чар, % |
| `shops/smith.yml` | `enchant.prices / max-level / disabled` | `900 … / {} / curses` | ціна 1-го рівня; своя межа рівня; що не продається |
| `shops/drinks.yml` | `sections.drinks / sections.vapes` | `true / false` | напої та вейпи; вейпи вимкнені |
| `shops/announce.yml` | `price / cooldown-minutes / pause-seconds / links` | `1500 / 10 / 60 / false` | ціна, хвилин одному гравцеві, секунд між будь-якими двома, посилання |
| `game/tops.yml` | `kinds / skip-maps` | `[money, earned, kills, arena, online, clans] / [hub, lobby, spawn]` | вкладки вікна; карти, яких немає в списку |
| `game/win-screen.yml` | `places` |  | `case`, `casino`, `lottery`, `buyer`, `daily`, `achievement`, `top`: кожне місце окремо |
| `game/quest-npcs.yml` | `tasks-per-day / pay-factor / percent-per-level / levels` | `4 / 1.6 / 10 / [0, 10, 30, 70, 140]` | прохань на день, плата = ціна `/sell` × це, надбавка за рівень, %, довіра на рівні |
| `game/newbie-path.yml` | `enabled / command / hub-hint / join-delay-seconds / remind-minutes / allow-skip` | `true / path / true / 8 / 10 / true` | Шлях новачка: увімкнено, команда, підказка в хабі, через скільки секунд після входу, як часто нагадувати, чи можна пропускати кроки. [→](GUIDE.uk.md#newbie-path) |
| `game/newbie-path.yml` | `paths.<map>` |  | Шлях карти: карти, кроки (`type`, `target`, `filter`, `name`, `hint`, `icon`, `open`, `reward`) і великий приз `finish` |
| `game/item-transfer.yml` | `enabled / command / aliases` | `true / moveitems / [itemmove]` | Перенесення речей між Анархіями (1.5.8). [→](GUIDE.uk.md#item-transfer) |
| `game/item-transfer.yml` | `price / currency` | `50 / ""` | ціна одного перенесення для карт без своєї ціни; порожньо — донатна валюта (рубіни); або назва будь-якої іншої, наприклад `dollars` |
| `game/item-transfer.yml` | `per-day` | `3` | скільки перенесень на день у гравця, 0 — без межі |
| `game/item-transfer.yml` | `new-map-days` | `0` | нова Анархія закрита для перенесення стільки днів від дня відкриття, щоб багатії її не захопили. 0 — відкрита одразу |
| `game/item-transfer.yml` | `combat-seconds / slots` | `15 / 45` | після бою з гравцем переносити не можна стільки секунд; скільки стопок влазить в одне перенесення, 1–45 |
| `game/item-transfer.yml` | `money.enabled / fee-percent / max` | `true / 0 / 0` | кнопка «Узяти з собою гроші»; комісія з грошей, %; більше цієї суми за одне перенесення не можна, 0 — без межі |
| `game/item-transfer.yml` | `blocked` | `*SHULKER_BOX, *CHEST, BARREL, *BUNDLE` | що переносити не можна; `*` — будь-які літери: `"*SHULKER_BOX"` |
| `game/item-transfer.yml` | `private-blocks` | `false` | `true` — блоки приватів («Залізний приват» та інші) можна переносити. Спочатку не можна: на новій карті приват крафтять або купують заново. Звичайні блоки заліза, золота й алмазів блоками приватів не вважаються й переносяться |
| `game/item-transfer.yml` | `maps.<map>` | `{}` | `price`, `enabled`, `name`, `icon`, `opened` |
| `pvp/arenas.yml` | `enabled / command / maps` | `true / arena / []` | PvP-арени; `maps` — Де працює (1.6.0). [→](GUIDE.uk.md#pvp-arena) |
| `pvp/arenas.yml` | `arenas.<id>.reward` | `money: 100` | нагорода за вбивство: гроші, інша валюта, речі, команди |
| `pvp/arenas.yml` | `arenas.<id>.entry / points` | `random / []` | Де з'являється гравець: у випадковому місці всередині або в точках, які ви позначили самі |
| `pvp/arenas.yml` | `arenas.<id>.protect-seconds` | `5` | Захист після входу, секунд: скільки секунд новоприбулого на арені не б'ють; 0 — без захисту |
| `pvp/arenas.yml` | `arenas.<id>.keep-items / keep-levels` | `false / true` | Речі залишаються після смерті · Рівні залишаються після смерті: `keep-items`: вимкнено — речі дістаються тому, хто вбив, увімкніть — лишаються завжди; `keep-levels`: те саме для рівнів |
| `pvp/arenas.yml` | `arenas.<id>.entry-price` | `0` | Ціна входу: 0 — безплатно; гроші йдуть у казну |
| `pvp/arenas.yml` | `arenas.<id>.allow` | `[pearl, golden-apple, …]` | Що можна: перли, яблука, зілля, напої, тотеми, щити, луки, кристали, тризуби, булави, вудки. Плоди хоруса, елітри й політ спершу заборонені |
| `pvp/arenas.yml` | `arenas.<id>.forbidden` | `[]` | Ще заборонені предмети: будь-які предмети, наприклад `NETHERITE_*` або `FIREWORK_ROCKET` |
| `pvp/arenas.yml` | `arenas.<id>.closed` | `true` | Усередину лише через вхід: пішки не зайти, лише через вхід |
| `pvp/arenas.yml` | `blocked-commands` | `[sethome, tpa, back, …]` | Які команди не можна на арені: не працюють на арені, навіть коли бою немає: дім (`sethome`), виклик друзів (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, ремонт. Список змінюється; `sethome` закриває і `/cmi sethome`. У загальних налаштуваннях арен |
| `pvp/arenas.yml` | `arenas.<id>.roof / dome-height` | `flat / 0` | Дах огорожі · Висота купола: плаский дах — на висоті стін. Купол починається від верху стін біля краю і плавно піднімається до середини: стіни до 85, висота купола 16 — посередині 101. 0 — висоту порахує сам. Готова огорожа перебудується сама за кілька секунд |
| `pvp/arenas.yml` | `same-victim-per-day / count-same-ip` | `10 / false` | захист від накрутки: ту саму жертву зараховують 10 разів на день, гравців з однієї адреси не зараховують зовсім |
| `pvp/arenas.yml` | `board.enabled / mode / title / lines / duel-title / duel-lines` | `true / own / …` | Табло на арені й TAB. [→](GUIDE.uk.md#arena-board) |
| `pvp/duels.yml` | `enabled / command / maps` | `true / duel / []` | Дуелі на ставку; `maps` — Де працює (1.6.0). [→](GUIDE.uk.md#duels) |
| `pvp/duels.yml` | `currency / min-stake / max-stake / default-stake / step / tax-percent` | `"" / 0 / 100000 / 0 / 500 / 5` | Найменша ставка; Найбільша ставка; Ставка спочатку; Крок кнопок; У скарбницю, % |
| `pvp/duels.yml` | `accept-seconds / start-seconds / max-minutes / return-seconds / on-common-arena / allow-same-ip / protect` | `60 / 5 / 5 / 10 / true / false / true` | Час на відповідь, секунд; Відлік перед боєм, секунд; Найдовший бій, хвилин; Повернути з арени через, секунд; Немає арени дуелей — битися на звичайній; Дозволити з однієї адреси; Чужі не втручаються |
| `pvp/duels.yml` | `idle-minutes / leave-seconds` | `2 / 5` | Ніхто не б'є: нічия через, хвилин; Секунд на вихід, поки не билися |
| `pvp/trap.yml` | `enabled / command` | `true / trap` | Трапка: куб з обсидіану (1.6.0). [→](GUIDE.uk.md#trap) |
| `pvp/trap.yml` | `seconds / cooldown-seconds / size` | `10 / 30 / 5` | Скільки секунд стоїть; Знову можна через, секунд; Сторона куба, блоків (5 — усередині 3×3, 7 — усередині 5×5) |
| `pvp/trap.yml` | `block / item / glow` | `OBSIDIAN / NETHERITE_SCRAP / true` | Блок куба; Предмет у руці; Світиться |
| `pvp/trap.yml` | `recipe.enabled / amount / grid` | `true / 1 / 9 × item` | у центрі незеритовий уламок, зверху і знизу алмазні блоки, ліворуч і праворуч перли Краю, по чотирьох кутах обсидіан. Гравці бачать рецепт за командою `/trap`. |
| `pvp/battle-items.yml` | `enabled / command / maps / in-safe-zones` | `true / battleitems / [] / false` | Предмети для бою; `maps` — Де працює; Там, де бій заборонено (1.6.0). [→](GUIDE.uk.md#battle-items) |
| `pvp/battle-items.yml` | `auction-only` | `true` | Продавати лише на аукціоні |
| `pvp/battle-items.yml` | `items.<id>.item / name / glow / cooldown-seconds / radius` | `ENDER_EYE / … / true / 45 / 10` | Предмет у руці; Назва; Світиться; Знову можна через, секунд; Радіус, блоків |
| `pvp/battle-items.yml` | `items.<id>.effects / fire-seconds / freeze-seconds` | `[…] / 8 / 3` | Ефекти; Горять, секунд; Застигають на, секунд |
| `pvp/battle-items.yml` | `items.<id>.stats` | `attack_damage, max_health, armor, armor_toughness, movement_speed, attack_speed` | Талісмани та сфери тримають у лівій руці (клавіша F), вони діють, поки там; одночасно — один. |
| `pvp/battle-items.yml` | `items.<id>.recipe.enabled / amount / grid` | `true / 1 / 9 × item` | Можна скрафтити; Скільки виходить |
| `pvp/combat.yml` | `enabled / command / maps` | `true / pvp / []` | Режим бою; `maps` — Де працює (1.6.0). [→](GUIDE.uk.md#combat-mode) |
| `pvp/combat.yml` | `seconds` | `15` | скільки секунд триває бій |
| `pvp/combat.yml` | `block-commands / allowed-commands` | `true / [msg, m, r, reply, tell, w, pm]` | забороняти команди; які можна |
| `pvp/combat.yml` | `no-flight / no-elytra` | `true / false` | вимикати політ; забороняти елітри |
| `pvp/combat.yml` | `action-bar / health-bar` | `true / true` | час над панеллю; після вашого удару на `hit-seconds` секунд: нік, сердечка й шкода, `Steve ❤❤❤❤❤ (-3.5)` |
| `pvp/combat.yml` | `hit-seconds` | `2` | Скільки показувати, секунд |
| `pvp/combat.yml` | `top-bar` | `false` | здоров'я суперника ще й смужкою вгорі; спочатку вимкнено, верх — для боса |
| `pvp/combat.yml` | `quit-is-death` | `true` | вийшов у бою — загинув |
| `pvp/combat.yml` | `kill-messages / messages` | `true / [{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | свої повідомлення про вбивство: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `pvp/combat.yml` | `newbie-minutes` | `30` | новачка не б'ють перші 30 хвилин його гри на сервері; сам знімає захист командою `/pvpmode on`; 0 — вимкнути |
| `pvp/combat.yml` | `cooldowns` | `only-in-combat: true · enchanted-apple: 20 · golden-apple: 0` | пауза між зачарованими яблуками 20 секунд, між золотими — немає |
| `pvp/combat.yml` | `toggle.enabled` | `false` | гравець сам вимикає собі PvP командою `/pvpmode off`. Вимкнено, потрібне ще право `ibeconomy.pvp.toggle` |
| `pvp/combat.yml` | `enchanted-apple-recipe` | `false` | крафт зачарованого золотого яблука: яблуко і 8 золотих блоків. У самій грі такого крафту немає, тому спершу вимкнено |
| `events/airdrop.yml` | `enabled / maps` | `true / []` | Події: аірдроп; `maps` — Де працює (1.6.0). [→](GUIDE.uk.md#airdrop) |
| `events/airdrop.yml` | `schedule` | `true` | приходити самому; `false` — лише кнопкою адміна й командою |
| `events/airdrop.yml` | `every-minutes / spread-minutes` | `120 / 30` | раз на скільки хвилин і скільки ще додати випадково, щоб час не вгадали |
| `events/airdrop.yml` | `min-players` | `2` | скільки гравців має бути на карті; менше — подія почекає |
| `events/airdrop.yml` | `days / from / to` | `[] / 00:00 / 23:59` | дні тижня й години за часом сервера; порожньо — щодня |
| `events/airdrop.yml` | `worlds` | `[]` | у яких світах карти; порожньо — у звичайному |
| `events/airdrop.yml` | `min-distance / max-distance` | `100 / 1500` | як далеко від спавну світу падає, у блоках |
| `events/airdrop.yml` | `open-after-seconds / stay-minutes` | `300 / 10` | через скільки відкриється і скільки стоїть відкритим |
| `events/airdrop.yml` | `tell-place / beam` | `true / true` | писати координати в чат; промінь над ящиком. Вимкніть перше — гравці шукатимуть за променем |
| `events/airdrop.yml` | `list.<id>.items / max-items` | `… / 9` | у кожного виду: що лежить, з яким шансом, скільки різних речей (`min-items`, `max-items`) |
| `events/airdrop.yml` | `call` | `enabled: false · currency: rubies · price: 100 · cooldown-minutes: 60` | гравець сам викликає аірдроп за рубіни кнопкою в `/mapevents`. Спершу вимкнено |
| `events/secret-trader.yml` | `enabled / maps` | `true / []` | Події: таємний торговець; `maps` — Де працює (1.6.0). [→](GUIDE.uk.md#secret-trader) |
| `events/secret-trader.yml` | `place` | `random` | `random` — випадкове місце, `spots` — одне з ваших |
| `events/secret-trader.yml` | `spots` | `[]` | ваші місця: станьте й натисніть кнопку, і так скільки завгодно разів |
| `events/secret-trader.yml` | `hint` | `area` | що пише чат: `exact` — точно, `area` — приблизно, `none` — нічого |
| `events/secret-trader.yml` | `stay-minutes` | `15` | скільки хвилин стоїть |
| `events/secret-trader.yml` | `goods-count` | `5` | скільки різних товарів бере із собою з усього списку |
| `events/secret-trader.yml` | `goods` | `…` | `stock` — скільки штук у нього всього, `per-player` — скільки може купити один гравець, `weight` — що більше, то частіше трапляється |
| `events/contests.yml` | `enabled / command / maps` | `true / contest / []` | Події: змагання; `maps` — Де працює (1.6.0). [→](GUIDE.uk.md#contests) |
| `events/contests.yml` | `list.<id>.type: fish` | | спіймана риба |
| `events/contests.yml` | `list.<id>.type: ore` | | добута руда |
| `events/contests.yml` | `list.<id>.type: wood` | | зрубане дерево |
| `events/contests.yml` | `list.<id>.type: mobs` | | вбиті моби |
| `events/contests.yml` | `list.<id>.type: harvest` | | зібраний стиглий урожай |
| `events/contests.yml` | `boss-bar / bar-color / min-score / prizes` | `false / YELLOW / 1 / …` | Смуга вгорі екрана; Призи за три місця |
| `events/boss.yml` | `enabled / min-players` | `true / 0` | Події: бос; Гравців онлайн, щонайменше. [→](GUIDE.uk.md#boss) |
| `events/boss.yml` | `arenas` | `[all]` | на яких аренах: `[all]` — на всіх, `[pvp-1, pvp-2]` — на цих, порожньо — ніде |
| `events/boss.yml` | `list.<id>.mob / health / damage / speed / size` | `WITHER_SKELETON / 600 / 9 / 0.28 / 2` | який моб, скільки здоров'я, як б'є, як швидко ходить і якого розміру |
| `events/boss.yml` | `list.<id>.money` | `20000` | гроші на всіх, діляться за шкодою |
| `events/boss.yml` | `min-damage-percent` | `1` | хто завдав менше за цей відсоток, нагороди не отримає |
| `events/boss.yml` | `start-on` | `all` | `all` — на всіх позначених одразу, `random` — щоразу на одній із них |
| `events/boss.yml` | `no-pvp` | `false` | поки бос живий, гравці на арені одне одного не б'ють, щоб битися з ним разом; `false` — б'ють, як завжди |
| `events/boss.yml` | `list.<id>.abilities` | `[lightning, shockwave, minions, rage]` | прийоми: блискавки, відкинути, притягти, підпалити, отруїти, покликати слуг, лють наприкінці бою |
| `events/boss.yml` | `list.<id>.ability-seconds` | `10` | раз на скільки секунд прийом |
| `events/death-chest.yml` | `enabled / arenas / start-on / min-players` | `true / [all] / random / 2` | Скриня смерті; На яких аренах (1.6.0). [→](GUIDE.uk.md#death-chest) |
| `events/death-chest.yml` | `every-minutes / open-after-seconds / stay-minutes / list` | `180 / 120 / 5 / …` | Раз на скільки хвилин; Відкриється через, секунд; Стоїть, хвилин |
| `events/courier.yml` | `enabled / command / maps` | `true / courier / []` | Кур'єр; `maps` — Де працює (1.6.0). [→](GUIDE.uk.md#courier) |
| `events/courier.yml` | `pay` | `base: 100 · per-100-blocks: 200 · max: 5000` | `base` платять завжди, `per-100-blocks` — за кожні 100 блоків, `max` — не більше за це |
| `events/courier.yml` | `min-distance / max-distance` | `150 / 600` | як далеко буває отримувач |
| `events/courier.yml` | `time` | `base-seconds: 60 · seconds-per-100-blocks: 30` | скільки дається часу: `base-seconds` і ще `seconds-per-100-blocks` |
| `events/courier.yml` | `per-day` | `5` | скільки посилок на день; 0 — скільки завгодно |
| `events/courier.yml` | `lose-on-teleport / lose-on-death` | `true / true` | втрачати посилку при телепорті та при смерті |
| `game/windows.yml` | `<window>.title / title-color / frame / frame-lore / fill / fill-lore` | `…` | Свій вигляд нових вікон (1.6.0). [→](GUIDE.uk.md#window-looks) |
| `config.yml` | `map-events.enabled / command / aliases` | `true / mapevents / []` | вимкнути й увімкнути собі PvP (1.6.0). [→](GUIDE.uk.md#event-schedule) |
| `clans/clans.yml` | `kit.every-hours / member-hours / levels` | `24 / 24 / 2, 3, 5, 6` | набір клану: як часто, скільки годин пробути в клані, речі за рівнями |

<!-- /1.5.4 -->
<a id="prices-and-shop"></a>
## shops/prices.yml і shops/shop.yml

**shops/prices.yml** — `default:` ціни на всіх картах (`WHEAT: 2`); `maps: <карта>:` свої ціни для карти, `0` — там не купується. Предмети не зі списку не купуються. Назви — матеріали Minecraft.

**shops/shop.yml** — `rows` меню, далі `items.<id>`: `slot`, `icon`, `name`, `lore`, `price`, `currency` (`""` — `donation-shop.currency`), `commands` (консоль, `%player%`), `permission` (хто може купити), `once` (`true` — одна покупка на гравця). Тексти мовою гравця: `{t:ключ}` — рядок із `lang/*.yml`, `{key:<шаблон>}` — назва ключа від цього кейса. Ключі від кейсів у магазині — предметом (`... 1 item`). З 1.3.4 те самі товари розкладено за картами в `shops.<карта>` (`hub`, `default`, свої), у кожного магазину `title`, `rows` і `delivery` (`map` / `now`); товар може мати свій `delivery`. З 1.3.5: магазини з будь-якою назвою (`map:`, `permission`, `permission-name`, `hide-locked`, `discounts`) і поля товару `permission-name`, `owned-permission`, `discounts` — див. гайд.
