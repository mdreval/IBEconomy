<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · **Українська** · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · [中文](README.zh.md)

**Довідник з налаштувань, кожне налаштування докладно:** [English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a></p>

<p align="center">
  <a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" alt="Баланс на кожній карті" height="110"></a>
  <a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" alt="Історія операцій" height="110"></a>
  <br>
  <a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" alt="Банк" height="190"></a>
  <a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" alt="Чек" height="190"></a>
  <a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" alt="Топ багатіїв" height="190"></a>
</p>

# IB Economy

Плагін економіки з кількома валютами для серверів Minecraft. Основна валюта для магазинів і робіт, будь-яка кількість додаткових (наприклад, донатна), окремі баланси на кожній карті, банк із відсотками, чеки, обмін валют, спільні рахунки, захист від дюпу, резервні копії та веб-панель. Безкоштовний; код відкритий для читання, але копіювати та змінювати його можна лише з дозволу автора.

## Можливості

- **Кілька валют.** Кожна валюта — файл у `currencies/`: назва, символ, знаки після коми, стартовий баланс, ліміти, податок на переказ, затримка, власна команда (`/rubies`).
- **Баланси по картах.** Світи об'єднуються в карти (Виживання, Анархія, Хаб...). Валюта може мати свій баланс на кожній карті або один на весь сервер. Гроші не залишають своєї карти: перекази, банк, спільні рахунки й чеки працюють у межах однієї карти, тому зароблене на анархії не можна витратити на виживанні.
- **Vault і VaultUnlocked.** Магазини, роботи, аукціони й ринки працюють з основною валютою через Vault; плагіни VaultUnlocked бачать усі валюти.
- **Нагорода за час у грі.** Кожні N хвилин активної гри гравець отримує гроші (АФК не рахується). Різні суми за правами.
- **Банк із відсотками.** Вклад окремо від гаманця, рівні з місткістю та відсотками. Можна вимкнути. AFK-гравцям відсотки не нараховуються.
- **Чеки.** `/withdraw 1000` перетворює гроші на предмет. Кожен чек спрацьовує один раз, тому дюп копії марний.
- **Обмін.** `/exchange rubies dollars 5` за вашим курсом і лише в дозволених напрямках.
- **Спільні рахунки.** Рахунки клану чи міста з власником і учасниками.
- **Захист від аномалій.** Адміни отримують попередження, якщо гравець отримав забагато за короткий час; за бажанням — автоматичне заморожування.
- **Захист від твінків.** Новачок може віддавати гроші (`/pay`, чеки, спільні рахунки) лише після `pay.min-playtime-minutes` хвилин гри (за замовчуванням 60), тож твінки не можуть «годувати» основний акаунт.
- **Резервні копії.** Автоматичні CSV-копії всіх балансів, відновлення однією командою `/ibeconomy restore`.
- **Веб-панель.** Перегляд у браузері: підсумки, топ, баланси та історія гравця. Вхід за токеном.
- **Discord.** Великі перекази та дії адмінів у канал через webhook.
- **Працює поруч із CMI, EssentialsX та іншими.** Див. [Режим сумісності](#режим-сумісності).
- **Імпорт** з CMI, XConomy, TheNewEconomy, EasyEco, EssentialsX, PlayerPoints і будь-якої економіки Vault.
- **10 мов**: англійська, російська, українська, німецька, іспанська, французька, польська, португальська, турецька, китайська. Кожен гравець може бачити повідомлення мовою своєї гри.
- **Folia** з першого дня.
- **Мережі серверів** (BungeeCord, Velocity, Waterfall): одне налаштування вмикає спільні гроші на всіх серверах. За замовчуванням вимкнено — одиночному серверу MySQL не потрібен.
- **Скарбниця сервера (1.1).** Податки, комісії та програші не зникають, а накопичуються у скарбниці; з неї адміни видають призи й кредити.
- **Фінанси (1.1).** Кредити з відсотками та штрафом за прострочення, строкові вклади, податок на багатство, податок за неактивність, `/eco undo` і статистика економіки.
- **Ігрові механіки (1.1).** Втрата грошей під час смерті на вибраних картах, нагороди за голову, щоденна нагорода із серією, лотерея, монетка.
- **Торгівля (1.1).** `/sell` і `/worth` з цінами за картами та лімітом на добу, магазин за донат-валюту, регулярні платежі (оренда привату, внесок VIP), іменні чеки, фізичні монети із захистом від дюпу.
- **Інтеграції (1.1).** Скарбниця клану й міста (SimpleClans, Towny...), команди бота Discord через DiscordSRV, `/ibe open` для NPC і голограм, назви карт різними мовами, ActionBar і звук під час надходження грошей, ліміт переказів на добу.
- **Торгівля (1.1.2).** Безпечне вікно `/trade` для речей і грошей, таблички магазину `[Buy]` `[Sell]` `[Trade]` як в EssentialsX, меню `/pay` з головами гравців, плаваючі ціни `/sell`.
- **Донат (1.1.2).** Поповнення з сайту: магазин продає лише донат-валюту й виконує консольну команду; гравці її викликати не можуть, один платіж не видається двічі.
- **Топи (1.1.2).** Вбудовані голограми топу (за весь час, тиждень, день), публічна сторінка топу на своєму порту, графіки у веб-панелі.
- **Сезони (1.2.0).** Перед вайпом карти плагін робить резервну копію всіх балансів і зберігає топ карти як сезон: `/halloffame anarchy`, `/baltop anarchy season 1`.
- **Гроші між картами (1.2.0).** `/mapmoney` переказує власні гроші на іншу карту дозволеними маршрутами, з комісією (наприклад, 30%), лише в один бік.
- **Магазин регіонів (1.2.0).** Продаж і оренда регіонів WorldGuard (будинків) за гроші їхньої карти: `/realty`.
- **Заробіток і шахти (1.2.0).** Гроші за мобів і руду з захистом від абузу, шахти, що самі заповнюються рудою, податок на прибуток.
- **Спільнота (1.2.0).** Збір на ціль сервера, реферали з перевіркою IP, страховка від втрати грошей при смерті, позики між гравцями, захист від твінків, промокоди (готові, вимкнені).
- **Bedrock (1.2.0).** Гравці Geyser/Floodgate бачать форми з кнопками замість меню-скринь.
- **Нагороди за топ (1.2.1).** Щотижня й щомісяця троє найкращих за заробітком гравців кожної карти самі отримують призи зі скарбниці (типово 5000 / 3000 / 1000); адміни поповнюють скарбницю командою `/treasury add`.
- **Привати блоками (1.2.1).** Поставив золотий чи алмазний блок — навколо з'явився регіон WorldGuard. Голограми, міцність, рейди, платний анти-рейд щит, приховані привати й ефекти за рубіни, `/phome`; свої налаштування для анархії та виживання.
- **Табличка [SellAll] (1.2.2).** Один клік продає все з інвентарю за цінами `prices.yml`, як `/sell all`, — поставте біля шахти.
- **Автопідбір у шахтах (1.2.2).** У шахтах усе, що випало з блоку, одразу потрапляє в інвентар тому, хто його зламав, — ті, хто стоїть поруч, не заберуть.

## Знімки екрана

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Баланс на кожній карті"><br><sub>Баланс на кожній карті</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Нагорода за онлайн"><br><sub>Нагорода за онлайн</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Топ багатіїв"><br><sub>Топ багатіїв</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Банк"><br><sub>Банк</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Чек"><br><sub>Чек</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Погашення чека"><br><sub>Погашення чека</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="Історія операцій"><br><sub>Історія операцій</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Курси обміну"><br><sub>Курси обміну</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Меню адміна"><br><sub>Меню адміна</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Спільні рахунки"><br><sub>Спільні рахунки</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Інформація про плагін"><br><sub>Інформація про плагін</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Плейсхолдери на скорборді"><br><sub>Плейсхолдери на скорборді</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/14-discord-bot.png" alt="Бот Discord: !balance і !top"><br><sub>Бот Discord: !balance і !top</sub></td><td align="center" width="50%"><img src="images/screenshots/13-discord-notifications.png" alt="Discord: великі перекази й дії адмінів"><br><sub>Discord: великі перекази й дії адмінів</sub><br><br><img src="images/screenshots/15-pay-confirm.png" alt="Підтвердження великого переказу"><br><sub>Підтвердження великого переказу</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/16-eco-stats.png" alt="Статистика економіки: /eco stats"><br><sub>Статистика економіки: /eco stats</sub></td><td align="center" width="50%"><img src="images/screenshots/17-discord-top-maps.png" alt="Discord: !top за кількома картами"><br><sub>Discord: !top за кількома картами</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/18-history-undo.png" alt="Історія: натисніть на рядок, щоб скасувати"><br><sub>Історія: натисніть на рядок, щоб скасувати</sub></td><td align="center" width="50%"><img src="images/screenshots/21-term-deposits.png" alt="Строкові вклади з кнопкою [Закрити достроково]"><br><sub>Строкові вклади з кнопкою [Закрити достроково]</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/19-donation-shop.png" alt="Донат-магазин"><br><sub>Донат-магазин</sub></td><td align="center" width="50%"><img src="images/screenshots/20-personal-banknote.png" alt="Іменний чек"><br><sub>Іменний чек</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/22-loan.png" alt="Кредити"><br><sub>Кредити</sub></td><td align="center" width="50%"><img src="images/screenshots/23-lottery.png" alt="Лотерея"><br><sub>Лотерея</sub><br><br><img src="images/screenshots/24-daily-sell.png" alt="Щоденна нагорода і /sell"><br><sub>Щоденна нагорода і /sell</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/26-trade-window.png" alt="Безпечний обмін: обидві половини вікна"><br><sub>Безпечний обмін: обидві половини вікна</sub></td><td align="center" width="50%"><img src="images/screenshots/25-trade-request.png" alt="Запит на обмін з кнопками"><br><sub>Запит на обмін з кнопками</sub><br><br><img src="images/screenshots/27-trade-amount.png" alt="Введення своєї суми"><br><sub>Введення своєї суми</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/28-hologram-top.png" alt="Голограма: найбагатші"><br><sub>Голограма: найбагатші</sub></td><td align="center" width="50%"><img src="images/screenshots/29-hologram-week.png" alt="Голограма: заробили найбільше за тиждень"><br><sub>Голограма: заробили найбільше за тиждень</sub><br><br><img src="images/screenshots/30-hologram-day.png" alt="Голограма: заробили найбільше сьогодні"><br><sub>Голограма: заробили найбільше сьогодні</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/31-sign-buy.png" alt="Табличка [Buy]"><br><sub>Табличка [Buy]</sub></td><td align="center" width="50%"><img src="images/screenshots/32-sign-trade.png" alt="Табличка [Trade] на скрині"><br><sub>Табличка [Trade] на скрині</sub></td></tr>
</table>

## Вимоги

| | |
|---|---|
| Сервер | Spigot, Bukkit, Paper, Purpur, Folia, Youer (та інші гібриди з Bukkit API) |
| Minecraft | 1.21.x і 26.x — кожна збірка автоматично запускається на Paper 1.21.11 і останньому Paper 26.x |
| Java | 21 і новіша (сервери Minecraft 26.x працюють на Java 25) |
| Необов'язково | Vault або VaultUnlocked, PlaceholderAPI |

## Встановлення

1. Покладіть `IBEconomy-<версія>.jar` у `plugins/`.
2. Встановіть Vault або VaultUnlocked, якщо магазини й роботи використовують Vault (майже всі використовують).
3. Запустіть сервер. Плагін створить `plugins/IBEconomy/` з `config.yml`, `currencies/` і `lang/`.
4. Вкажіть карти в `world-groups` і мову в `language`, потім виконайте `/ibeconomy reload`.

Якщо встановлено інший плагін економіки (CMI, EssentialsX, EasyEco...), спершу прочитайте [Режим сумісності](#режим-сумісності).

## Перехід з іншого плагіна

1. Поставте IB Economy поруч зі старим плагіном.
2. Запустіть сервер і виконайте одну з команд:
   - `/ibe import easyeco` — баланси й карти з EasyEco (карти копіюються, якщо `world-groups` порожній);
   - `/ibe import essentials` — з `userdata` EssentialsX;
   - `/ibe import playerpoints rubies` — PlayerPoints у валюту rubies;
   - `/ibe import vault CMI` — з будь-якого плагіна економіки, зареєстрованого у Vault.
   - `/ibe import cmi`, `/ibe import xconomy`, `/ibe import tne` — прямо з їхньої бази SQLite (таблиця знаходиться сама).
3. Перевірте попередній перегляд і підтвердіть `/ibe confirm` протягом 30 секунд.
4. Видаліть старий плагін (або вимкніть у ньому економіку) і перезапустіть сервер.

## Режим сумісності

Ключ `economy-provider` у `config.yml` вирішує, хто зберігає **основні** гроші:

| Значення | Що відбувається |
|---|---|
| `ibeconomy` | Гроші зберігає IB Economy, реєструється у Vault і займає `/balance`, `/pay`, `/baltop`. Рекомендовано. |
| `CMI`, `Essentials`, `XConomy`, ... | Основну валюту зберігає вказаний плагін. IB Economy читає й змінює її через Vault, не реєструє свої `/balance` і `/pay`, але дає додаткові валюти, банк, чеки, нагороди та плейсхолдери. |
| `auto` | Якщо знайдено інший плагін економіки, основну валюту зберігає він, інакше IB Economy. |

Ті самі гроші може зберігати лише один плагін, тому це одне значення, а не список перемикачів.

## Мережа серверів (BungeeCord, Velocity)

Одиночному серверу тут нічого робити не треба: мережевий режим за замовчуванням вимкнено, MySQL не потрібен.

Для кількох серверів за BungeeCord, Velocity або Waterfall зі спільними грошима:

1. Створіть одну базу MySQL або MariaDB.
2. На кожному сервері поставте `storage.type: mysql` і однакові дані підключення.
3. На кожному сервері поставте `network.enabled: true` і унікальне `network.server-name` (`survival`, `skyblock`, ...).
4. Файли `currencies/` і `world-groups` мають бути однаковими на всіх серверах.
5. Перезапустіть сервери. `/ibeconomy info` покаже «Мережа: увімкнена».

| Ключ | За замовчуванням | Що робить |
|---|---|---|
| `network.enabled` | `false` | Увімкнути мережевий режим |
| `network.server-name` | `""` | Унікальне ім'я цього сервера |
| `network.sync` | `database` | Як сервери дізнаються про зміни: `database` — через таблицю `ibeco_sync` у тій самій базі, нічого ставити не треба, затримка близько 0,5 с; `redis` — через Redis Pub/Sub, миттєво, потрібен сервер Redis |
| `network.poll-millis` | `500` | Як часто перевіряти зміни при `sync: database` |
| `network.redis.host` · `port` · `username` · `password` · `channel` | `localhost` · `6379` · `""` · `""` · `ibeconomy` | Підключення до Redis |

Як це працює: кожна зміна балансу одразу пишеться в базу однією атомарною командою, тому гроші не губляться і не витрачаються двічі, навіть якщо гравець користується двома серверами одночасно. Інші сервери отримують коротке повідомлення «баланс змінився» і перечитують цей баланс. Переказ гравцю на іншому сервері працює, і повідомлення «вам надійшли гроші» дійде туди, де він зараз. Топ, історія, чеки, спільні рахунки й заморожування захисту теж спільні. На сам проксі нічого ставити не треба.

## Що нового в 1.2.2

Замініть jar і перезапустіть сервер. `config.yml` один раз оновиться сам: у кожну карту приватів допишеться `hologram.lines`, а привати анархії з `height: 0` стануть кубами. Далі налаштування ваші. Випадково видалений розділ `config.yml` повернеться зі значеннями за замовчуванням.

### Табличка [SellAll]

Табличка, яка продає все одразу, як `/sell all`, — поставте її біля шахти чи ферми. Рядок 1 `[SellAll]`, рядок 2 — порожньо (усе, що є в `prices.yml`) або один предмет (`iron_ingot`). Створюють адміни (`ibeconomy.sign.create.sellall`); працює, навіть якщо команду `/sell` вимкнено.

### Видобуток у шахті — тому, хто зламав блок

У шахтах усе, що випало з блоку, одразу потрапляє в інвентар тому, хто його зламав, — ті, хто стоїть поруч, не заберуть. Не вмістилося — лежить на землі, але підняти може лише він. Досвід із руди теж одразу йому. `mines.auto-pickup: false` і `auto-pickup-exp: false` — вимкнути.

### Привати на картах виживання

`hologram.lines` для кожної карти вибирає рядки голограми: `type, owner, size, durability, shield, id`. У заготовці виживання — лише вид, власник, розмір і ID, без сердечок і анти-рейду. Де привати не мають міцності (`damaged-by: []`), ремонт і покращення зникають із меню; ефекти, щит і прихований приват вимикаються для карти своїм `enabled: false`.

Висота привату — `height` у кожного виду в `types`: `0` — на всю висоту світу (за замовчуванням на виживанні), `N` — на N блоків угору і вниз від блока. На анархії привати — куби, `height` = (`size` − 1) / 2, бо регіон іде на `height` блоків униз, містить шар самого блока й іде на `height` блоків угору (`size: 5, height: 2` → 2 + 1 + 2 = 5): залізний 5x5x5, золотий 7x7x7, алмазний 11x11x11, смарагдовий 15x15x15, незеритовий 31x31x31 — блок ховають під землею, рейдери докопуються до нього. Нова висота діє на нові привати. Докладно: [як працюють size і height](CONFIG.uk.md#як-працюють-size-і-height).

### Виправлення

Шахти в режимі копії (`/ibmine create <назва> copy`) будь-якої форми тепер оновлюються за `reset-percent`: рахуються лише справжні блоки фігури, а не повітря й порожнечі навколо.


## Що нового в 1.2.1

Замініть jar і перезапустіть сервер. Розділи `top-rewards` і `private-blocks` самі допишуться в кінець `config.yml`, ваші налаштування залишаються.

<p align="center"><img src="images/headers/new-1.2.1.png" alt="Нове в 1.2.1" width="900"></p>

### Привати блоками (WorldGuard)

Гравець ставить блок привату (типово скрафчений залізний, золотий, алмазний, смарагдовий чи незеритовий блок) — навколо з'являється регіон WorldGuard, гравець у ньому власник. Працює лише у світах, які ви вкажете, і кожна карта має свої налаштування: анархія — рейди й вибухи; виживання — чесні вічні привати (готова заготовка, типово вимкнена).

| Блок | Розмір | Міцність | Ціна в магазині |
|---|---|---|---|
| Залізний блок | 5x5x5 | 1 | 5,000 |
| Золотий блок | 7x7x7 | 1 | 10,000 |
| Алмазний блок | 11x11x11 | 2 | 25,000 |
| Смарагдовий блок | 15x15x15 | 3 | 50,000 |
| Незеритовий блок | 31x31x31 | 5 | 150,000 |

<p align="center"><img src="images/gallery/1.2.1-privates.png" alt="Privates" width="900"></p>

<p align="center"><img src="images/gallery/1.2.1-privat-menus.png" alt="Private menus" width="900"></p>

- Голограма над блоком: вид, власник, розмір, міцність сердечками, анти-рейд, ID.
- Із затиснутим Shift — звичайний блок. Усередині свого привату блок завжди звичайний (з них можна будувати). `/privat toggle` — вимкнути для себе.
- Пріоритет регіону 10: приват стає всередині великих зон з нижчим пріоритетом і не заходить на чужі привати та регіони з пріоритетом 10+ (спавн, хаб).
- Міцність: кожен вибух біля блоку знімає 1. На нулі блок зникає (не випадає) і приват видаляється. Сам блок не можна підірвати, зсунути поршнем чи зламати візером.
- Рейд: власнику й учасникам напис, звук і повідомлення з координатами; 2 хвилини після останнього влучання приват не можна зняти, лагодити й закрити щитом.
- Анти-рейд щит `/privat shield <години>` за гроші: вибухи не шкодять привату; між щитами перерва.
- Прихований приват `/privat hide` за рубіни: голограму й відомості бачать лише власник і учасники.
- Ефекти у своєму привату на 1 годину: невидимість і опір за рубіни; поспіх, швидкість, регенерація, нічний зір за гроші.
- Ремонт і покращення міцності за гроші; усі гроші йдуть до скарбниці.
- Повідомлення, коли заходиш у свій приват і виходиш з нього (чужі привати не видаються).
- `/phome [n]` — телепорт у свій приват (5 с не рухаючись, з дозволених світів); `/privat sethome` — точка.
- `/privat shop` — купити блоки привату (наприклад, на хабі анархії за гроші анархії); адмінам — `/privat give`.
- Клік по блоку — меню (у Bedrock-гравців — форма).

```yaml
private-blocks:
  command: privat
  home-command: phome
  maps:
    anarchy:
      worlds: [anarchy]
      explosions-break-blocks: true      # рейди
      damaged-by: [TNT, CREEPER, END_CRYSTAL, WITHER, ...]
      shield: {price-per-hour: 2000, max-hours: 12, cooldown-hours: 24}
      hide: {currency: rubies, price: 100}
      home: {from-worlds: [anarchy_hub], warmup-seconds: 5}   # приклад
      shop: {worlds: [anarchy_hub], pay-map: anarchy}          # приклад
    survival:
      enabled: false                     # увімкніть для чесних приватів
      worlds: [survival]
      explosions-break-blocks: false
      damaged-by: []                     # вічні
      flags: {pvp: deny, tnt: deny}
```

### Логотип під час запуску

Під час запуску в консолі малюється логотип IB Economy у рамці: версія, сервер, сховище, валюти, скільки функцій увімкнено й за скільки запустився плагін. `startup-banner: false` — один короткий рядок.

### Нагороди за топ тижня й місяця

Кожні 7 днів троє гравців, які найбільше заробили на карті, отримують призи: 5000, 3000 і 1000. Кожні 30 днів — топ місяця (15000, 9000, 3000). Гроші беруться зі скарбниці (податки, комісії, перекази між картами...), тому призи не друкують нові гроші.

- «Заробив» — це дохід із гри: продаж, робота, моби й руда, щоденна нагорода, лотерея, нагороди за голову, відсотки, реферали. Гроші від інших гравців не рахуються, тому місце не можна купити переказами. `by: balance` — рахувати за балансом наприкінці періоду.
- Кожна карта має свій топ і свої призи (Survival, Anarchy, Virus окремо). `maps` — які карти (порожньо — усі), `skip-maps` — які пропустити (хаб).
- Якщо у скарбниці менше, ніж приз, приз зменшується до наявного. `from-treasury: false` — призи новими грошима.
- Переможців оголошують у чаті й у Discord, кожен отримує особисте повідомлення. `commands` — додаткові команди за місце (ранг, предмет).
- Місць стільки, скільки чисел у `rewards`; можна додати свої періоди (наприклад `day: {days: 1, ...}`).
- Перший період починається під час запуску сервера з 1.2.1; перша тижнева видача — через 7 днів.
- Адміни з `ibeconomy.top.exempt` і приховані гравці в топ не потрапляють.

```yaml
top-rewards:
  enabled: true
  by: earned            # earned | balance
  from-treasury: true
  maps: []              # порожньо — усі карти
  skip-maps: [hub]
  periods:
    week:
      days: 7
      rewards: [5000, 3000, 1000]   # 1, 2, 3 місце; більше чисел — більше місць
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:
        - ["lp user %player% parent addtemp top1 30d"]   # 1 місце
```

Команди: `/toprewards` — періоди, призи й скільки лишилося (усім); `/toprewards payout week` — видати призи тижня зараз і почати новий тиждень (адмін). Плейсхолдер: `%ibeco_toprewards_week_left%` — скільки лишилося до тижневої видачі.

### Поповнення скарбниці

`/treasury add <сума> [валюта] [карта]` — адмін кладе гроші до скарбниці, наприклад на перші призи чи для тестів. Гравці так не можуть. Приклад: `/treasury add 20000 dollars anarchy`. Скарбниця спільних валют тепер показується як «весь сервер», а не «-».


## Що нового в 1.2.0

Замініть jar і перезапустіть сервер. 13 нових розділів самі додадуться в кінець `config.yml`, ваші налаштування залишаються. Усе вимикається через `enabled: false`. **Вимкнено за замовчуванням:** заробіток, податок на прибуток, промокоди. Решта ввімкнена, але нічого не робить, доки ви її не налаштуєте (маршрути, регіони, цілі).

<p align="center"><img src="images/headers/new-1.2.0.png" alt="Нове в 1.2.0" width="900"></p>

### Сезони і зала слави

Вайп карти — як і раніше одна команда: `/ibeconomy reset dollars anarchy 0` (або `all` — усі карти). Тепер перед вайпом:

- робиться резервна копія **всіх** балансів (`backups/`, повернути — `/ibeconomy restore <файл>`);
- топ карти (`seasons.keep-top`, за замовчуванням 10) зберігається як сезон — сезон 1, 2, 3...

Старі топи: `/halloffame anarchy` (останній сезон), `/halloffame anarchy 2` або `/baltop anarchy season 1`. Плейсхолдери: `%ibeco_season_anarchy%` (номер останнього сезону), `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%` (топ останнього сезону).

### Переказ грошей між картами

`/mapmoney` — відкриті маршрути й комісії. `/mapmoney survival 5000` — переказати 5000 з поточної карти на Survival, `/mapmoney anarchy virus 5000` — з будь-якої карти. Комісія йде в скарбницю.

```yaml
map-transfer:
  no-return: true     # після Anarchy → Survival переказати Survival → Anarchy цьому гравцю не можна ніколи
  once: false         # true — кожен маршрут лише один раз
  min: 100
  daily-limit: 0      # 0 — без ліміту
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: anarchy, to: virus, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" — будь-яка карта
```

Немає маршруту — немає переказу. З `no-return: true` гроші не поганяти туди-сюди: хто переказав Anarchy → Survival, той уже не перекаже Survival → Anarchy.

### Магазин регіонів (WorldGuard)

Потрібен WorldGuard 7. Створіть регіон як завжди (`//wand`, `/rg define house1`) і виставте його:

- `/realty add house1 sale 50000` — продаж назавжди;
- `/realty add house1 rent 5000 7` — оренда на 7 днів за 5000 (продовжити: `/realty extend house1`);
- `/realty add house1 sale 50000 rubies` — за іншу валюту.

Ціна — у грошах тієї карти, де регіон: будинок на Virus купується за гроші Virus (переказати туди гроші — `/mapmoney`). Гравцям: `/realty` — меню, `/realty list` — список у чаті з кнопками **[Купити]** / **[Орендувати]**, `/realty buy|rent|extend <регіон>`, `/realty my`, `/realty info <регіон>`, `/realty sell <регіон>` (продати назад за `sell-back-percent`, за замовчуванням 50%), `/realty tp <регіон>`. Якщо стоїте в регіоні, назву можна не писати.

Покупець стає власником регіону у WorldGuard (учасники очищуються). Закінчилась оренда — регіон знову вільний; за `warn-hours` (24) години власнику приходить нагадування. `max-owned` — скільки регіонів в одного гравця (3). Адмін: `/realty free <регіон>` — виселити, `/realty remove <регіон>` — зняти з продажу. Гроші йдуть у скарбницю.

<p align="center"><img src="images/screenshots/39-realty-house.png" alt="/realty add house1 sale 50000" width="640"><br><sub>/realty add house1 sale 50000</sub></p>

<p align="center"><img src="images/screenshots/41-realty-menu.png" alt="/realty" width="380"><br><sub>/realty</sub></p>

<p align="center"><img src="images/screenshots/40-realty-list-info.png" alt="/realty list · /realty info house1" width="600"><br><sub>/realty list · /realty info house1</sub></p>

### Заробіток: моби і руда

`earnings.enabled: true` — гроші за вбивство мобів і видобуток руди, ціни в `mobs` і `ores`. Нараховується раз на хвилину одним рядком історії, в action bar видно `+2 (zombie)`.

- `maps` — де платити (порожньо — скрізь), `disabled-maps` — де ніколи (за замовчуванням Survival);
- `ores-only-in-mines: true` — руда оплачується лише в шахтах;
- захист від абузу: не платять моби зі спавнерів і з яєць, поставлені гравцем блоки, шовковий дотик, творчий режим; `hourly-cap` (2000) — максимум на годину;
- мобоферми: `chunk-kill-limit` (30) мобів в одному чанку за `chunk-window-minutes` (10) хвилин — ферма чи AFK-гринд на одному місці швидко перестають платити, звичайне полювання платить; моби від розведення, големи й слизні від поділу теж не платять;
- `vip-bonus-percent` для права `ibeconomy.earn.vip`.

Продати видобуту руду й лут з мобів за гроші — `/sell` (розділ `sell`, ціни за картами в `prices.yml`) або таблички `[Sell]`.

### Шахти з оновленням руди

Зона, що сама заново заповнюється рудою — наприклад, шахта на хабі анархії.

1. Виділіть місце — будь-яким способом: `/ibmine wand` дає золоту сокиру (ЛКМ по блоку — кут 1, ПКМ — кут 2); або сокира WorldEdit `//wand` — її виділення підхопиться саме; або `/ibmine pos1` і `/ibmine pos2` (блок, на який дивитесь), якщо сокири не використовуєте;
2. `/ibmine create hub` — стандартна шахта зі змішаною рудою з `mines.default-blocks` у config.yml (камінь, вугілля, залізо, золото, алмази);
   `/ibmine create iron iron_ore` — лише залізо, 100%; `/ibmine create ores iron_ore gold_ore` — навпіл; `/ibmine create mix stone:70 iron_ore:30` — свої частки; руди з модів теж: `/ibmine create rubies modid:ruby_ore`;
3. `/ibmine set hub diamond_ore 10`, `/ibmine unset hub coal_ore` — змінити склад потім (вага = частка);
4. `/ibmine interval hub 15` — оновлювати кожні 15 хвилин, `/ibmine percent hub 70` — або коли викопано 70%;
5. `/ibmine reset hub`, `/ibmine info hub`, `/ibmine list`, `/ibmine delete hub`.

Приклади — по одній руді на шахту (перед кожною виділяйте нове місце; перше слово після `create` — назва шахти):

```
/ibmine create iron iron_ore
/ibmine create gold gold_ore
/ibmine create emerald emerald_ore
/ibmine create diamond diamond_ore
/ibmine create diamondblock diamond_block
/ibmine create iron2 stone:70 iron_ore:30
/ibmine interval iron 15
```

**Режим копії — шахта, намальована вручну.** Розставте блоки так, як хочете (будь-які, з модів теж), виділіть місце і напишіть `/ibmine create hub copy`. Плагін запам'ятає кожен блок там, де він стоїть, і кожне оновлення поверне ту саму картинку: руда на тих самих місцях, камінь на тих самих місцях. Змінили малюнок — перебудуйте і напишіть `/ibmine copy hub`, новий вигляд збережеться. Копія зберігається в `mines/<назва>.copy`. Зберігаються лише блоки, без вмісту скринь. `/ibmine set` до шахт-копій не застосовується.

Створювати шахти можуть лише адміни (`ibeconomy.mine.admin`, op) — у гравців сокира нічого не робить.

Гравців усередині піднімає нагору. Шахти зберігаються в `mines.yml`. Плейсхолдери: `%ibeco_mine_hub_reset%` (до оновлення), `%ibeco_mine_hub_left%` (скільки % залишилось).

<p align="center"><img src="images/screenshots/43-mine-mixed.png" alt="/ibmine create hub" width="640"><br><sub>/ibmine create hub</sub></p>

<p align="center"><img src="images/screenshots/44-mine-diamond-blocks.png" alt="/ibmine create diamondblock diamond_block" width="640"><br><sub>/ibmine create diamondblock diamond_block</sub></p>

<p align="center"><img src="images/screenshots/45-mine-info.png" alt="/ibmine info diamondblock" width="600"><br><sub>/ibmine info diamondblock</sub></p>

### Податок на прибуток

`income-tax.enabled: true`, `percent: 5` — 5% вибраних доходів іде в скарбницю. `types` — які доходи: за замовчуванням `EARN, SELL, SIGN_SELL`; ще `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, INTEREST`... `min-income`, `disabled-maps`. Без податку: `ibeconomy.tax.exempt`.

### Збір на ціль сервера

```yaml
server-goals:
  announce-from: 1000
  goals:
    fountain:
      name: "&bFountain at spawn"
      target: 100000
      commands:
        - "broadcast The fountain is built!"
```

Або прямо в грі, без config.yml: `/goal create fountain 100000 Фонтан на спавні`, потім `/goal addcmd fountain broadcast Фонтан збудовано!` (зберігається в `goals.yml`; `/goal delete fountain` — видалити).

`/goal` — смужки прогресу, `/goal give fountain 500` — вкласти. Зібрали суму — усім повідомлення і виконуються команди. `/goal reset fountain` — почати заново. Плейсхолдери: `%ibeco_goal_fountain_percent%`, `_collected`, `_target`, `_left`, `_name`, `_mine` (+ `_formatted`/`_short`).

### Реферальна система

Новачок пише `/referral <хто запросив>` у перші `claim-within-minutes` (60) хвилин. Коли новачок зіграє `required-minutes` (120), нагороду отримують обидва: `reward-referrer` (500) і `reward-invitee` (250), плюс `commands`. Акаунти з одного IP не можуть запрошувати один одного (`block-same-ip`), одному гравцю зараховується до `max-per-player` (20) запрошень. `/referral` — скільки ви запросили. Плейсхолдери: `%ibeco_referrals%`, `%ibeco_referrals_paid%`.

### Страховка

`/insurance` — статус і ціна, `/insurance buy 7` — застрахуватися на 7 днів (`price-per-day` 100, до `max-days` 30). Поки страховка діє, при смерті гроші не втрачаються (розділ `death-loss`) або втрачається менше — `cover-percent`. Плейсхолдери: `%ibeco_insurance%` (скільки залишилось), `%ibeco_insured%`.

### Позики між гравцями

- `/lend Steve 1000 10 7` — запропонувати Steve 1000 під 10% на 7 днів (поверне 1100);
- `/lend accept` · `/lend deny` — позичальник відповідає (2 хвилини);
- `/lend` — мої борги і хто винен мені, `/lend repay [номер] [сума]` — повернути, можна частинами.

Після терміну борг сам списується з грошей боржника (скільки є), і доки він не поверне все, перекази йому закриті. Обмеження: `max-active-per-borrower` (3 — не можна набрати у 30 людей), `max-percent` (30), `max-days` (14), `min-amount`, `max-amount`. Плейсхолдери: `%ibeco_debt%`, `%ibeco_lent%`.

<p align="center"><img src="images/screenshots/42-insurance-loans.png" alt="/insurance buy 30 · /lend · /lend repay" width="600"><br><sub>/insurance buy 30 · /lend · /lend repay</sub></p>

### Захист від твінків

Плагін запам'ятовує останні IP кожного гравця. Коли гроші або речі йдуть між акаунтами, які заходили з одного IP (`/pay`, `/trade`, `/lend`, `/referral`):

- `mode: notify` (за замовчуванням) — проходить, адмінам з `ibeconomy.protection.alerts` приходить повідомлення;
- `mode: block` — заборонено.

`checks` — що перевіряти. Не перевіряється: `ibeconomy.alts.bypass`. Усі випадки пишуться в `admin-actions.log`.

### Промокоди (готові, вимкнені)

```yaml
promo-codes:
  enabled: true
  codes:
    START2027: {amount: 500, uses: 100, per-player: 1, expires: "2027-01-31"}
```

`/promo START2027`. У коду ще можуть бути `currency`, `permission` і `commands`.

### Меню для Bedrock

З Geyser + Floodgate гравці з телефонів і консолей бачать усі меню плагіна — банк, `/pay`, топ, магазини, регіони, адмін-меню — як форму з кнопками. Нічого налаштовувати не треба; без Floodgate нічого не змінюється. Вимкнути: `bedrock-menus.enabled: false`.

## Що нового в 1.1.5

Замініть jar і перезапустіть сервер. Новий розділ `join-message` сам допишеться в `config.yml` і буде **ввімкнений**.

- **Привітання під час входу.** Коли гравець заходить (з AuthMe — після `/login`), він бачить свою голову з квадратиків і поруч: гроші на кожній карті, рубіни та інші спільні валюти, вклад у банку, місце в топі, непогашений кредит, нагороду дня і кнопки **[Банк] [Нагорода] [Історія]**. Текст — мовою з `language`, усі 10 мов.
- **Карти без грошей не показуються.** `hide-maps` (за замовчуванням `hub, lobby, spawn`) не виводяться ніколи, `maps` — вибрати карти вручну, `hide-empty-maps: true` — не показувати карти, де в гравця нічого немає.
- **Голова:** картинка 8×8 за посиланням `head.url` (mc-heads.net за ніком). Якщо не завантажилася — обличчя Стіва; `head.enabled: false` — лише текст.
- **Нагорода дня — на потрібну карту.** У хабі `/daily` показує кнопки з картами, і гравець обирає, куди отримати нагороду; `/daily <карта>` — одразу на карту. Хаб: `daily.hub-maps` (за замовчуванням `hub, lobby, spawn`); куди можна: `daily.reward-maps` (порожньо — усі карти з `world-groups`).
- `/ibeconomy welcome [гравець]` — подивитися привітання без перезаходу.
- **Нові плейсхолдери:** `%ibeco_balances%` / `%ibeco_balances_<валюта>%` — гроші на всіх картах одним рядком (`Виживання: $12,450 · Анархія: $3,120`), `%ibeco_bank%` / `%ibeco_bank_<карта>%` — вклад у банку. `%ibeco_balances%` працює і при `join-message.enabled: false`. Карти: `join-message.maps` (порожньо — усі карти з `world-groups`) без `join-message.hide-maps`; назви — з `group-names`; карти з нулем теж показуються.

<p align="center"><img src="images/screenshots/36-join-greeting.png?v=2" alt="Привітання під час входу" width="640"><br><sub>Привітання під час входу</sub></p>

<p align="center"><img src="images/screenshots/37-daily-map-choice.png" alt="У хабі /daily питає, на яку карту отримати нагороду" width="640"><br><sub>У хабі /daily питає, на яку карту отримати нагороду</sub></p>

**Стоїть CMI?** CMI теж вітає гравців (`Motd: welcomeMessage` у `plugins/CMI/config.yml`); під час запуску IB Economy нагадає про це в консолі. Залиште одне привітання:

- привітання IB Economy — у `config.yml` CMI поставте `Motd: none` і виконайте `/cmi reload`; якщо `joinServer` у `plugins/CMI/Settings/EventCommands.yml` виконує `cmi ctext ...`, поставте там теж `Enabled: false`;
- привітання CMI — поставте `join-message.enabled: false` і вставте плейсхолдери IB Economy в текст `welcomeMessage` у `plugins/CMI/CustomText.yml`, наприклад:

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## Що нового в 1.1.4

Замініть jar і перезапустіть сервер. `config.yml` оновиться сам: у `update-check` старе `interval-hours` стане `interval-seconds` і додасться `github-fallback`, інші ваші налаштування залишаться.

- **Перевірка оновлень працює на більшій кількості серверів.** Spigot опитується так само, як це роблять інші плагіни; у 1.1.2–1.1.3 на деяких ядрах (наприклад, Youer) запит міг мовчки не проходити, і сповіщення не з'являлося.
- **GitHub Releases як запасний варіант.** Якщо Spigot не відповів, плагін перевіряє GitHub Releases (`github-fallback: true`); кнопка [Завантажити] тоді веде на GitHub.
- **Помилки видно.** Якщо перевірка не вдалася, причина (код відповіді або помилка) один раз пишеться в консоль, а коли все знову працює — рядок про це.
- **`/ibeconomy update`** — перевірити просто зараз і побачити відповідь (працює навіть при `enabled: false`).
- **Інтервал у секундах:** `interval-seconds` (мінімум 60): `600` = 10 хвилин, `1800` = 30 хвилин, `3600` = 1 година (за замовчуванням), `10800` = 3 години. Перевірка ввімкнена одразу, навіть якщо розділу немає в `config.yml`.
- **Меню адміна:** у балансах гравця є кнопка **← Назад** до списку гравців, а в історії операцій, відкритій звідти, — кнопка «Назад» до балансів.

## Що нового в 1.1.2

У кожної функції свій розділ у `config.yml` з рядком `enabled: true/false`. Після оновлення нові розділи **дописуються в кінець вашого config.yml автоматично**, нові тексти — в `lang/*.yml`. Перезапустіть сервер повністю (не `/reload`).

| Функція | Розділ `config.yml` | Типово | Команди |
|---|---|---|---|
| Безпечний обмін: спільне вікно для речей і грошей, підтверджують обидва, речі повертаються при закритті або виході | `trade` | увімк | `/trade <гравець>` |
| Таблички магазину як в EssentialsX: `[Buy]`, `[Sell]` (сервер) і `[Trade]` (магазин гравця на скрині) | `signs` | увімк | — |
| Меню `/pay`: голови гравців → сума → підтвердження | `pay-menu` | увімк | `/pay` |
| Плаваючі ціни `/sell`: падають, коли предмет багато продають, і відновлюються щогодини | `sell.floating` | вимк | `/worth` |
| Поповнення донат-валюти з сайту (лише консоль) | `donations` | увімк | `ibtopup` |
| Голограми топу: найбагатші, заробили найбільше за тиждень, за день | `holograms` | увімк | `/ibholo` |
| Публічна сторінка топу для гравців, свій порт 8156 | `public-top` | увімк | — |
| Перевірка оновлень: у консоль і адмінам при вході приходить повідомлення про нову версію з посиланням на завантаження (Spigot, а якщо він не відповів — GitHub Releases). Перевірити вручну: `/ibeconomy update` | `update-check` | увімк | — |
| Привітання під час входу: голова, гроші на кожній карті (без хабу), банк, топ, кредит, нагорода дня і кнопки. Перевірити: `/ibeconomy welcome` | `join-message` | увімк | — |
| Графіки у веб-панелі: день, тиждень, місяць, пів року | `stats` | увімк | веб-панель |
| Імпорт з CMI, XConomy, TheNewEconomy | — | — | `/ibe import cmi\|xconomy\|tne` |

**Таблички магазину.** 1-й рядок — `[Buy]`, `[Sell]` або `[Trade]`; 2-й — кількість; 3-й — id предмета (`diamond`) або `hand` (предмет з руки, з чарами й назвою); 4-й — ціна, для `[Trade]` `B 100 : S 60` (ціна купівлі й продажу). Після ціни можна вказати валюту: `100 rubies`. `[Trade]` ставиться на скриню або бочку: ПКМ — купити з неї, ЛКМ — продати в неї, гроші отримує власник. Чужу скриню магазину не можна відкрити, зламати, підірвати чи спустошити лійкою.

**Поповнення з сайту.** У магазині (Tebex, EasyDonate, свій сайт) вкажіть консольну команду `ibtopup {player} {amount} {payment_id}`. Сайт продає лише валюту; ранги й набори гравець купує в грі в `/donateshop`. Виконати команду може лише консоль або RCON (`donations.console-only: true`); право `ibeconomy.topup` не видано нікому, навіть OP. Можна ввімкнути бонус від суми (`donations.bonus`) і оголошення в чат.

**Голограми.** Станьте в потрібне місце й виконайте `/ibholo create <ім'я> top`, `week` або `day`, можна з валютою й картою: `/ibholo create spawn top dollars survival`. Є `move`, `delete`, `list`, `refresh`. Плагін голограм не потрібен (TextDisplay); голограми зберігаються в `holograms.yml` і оновлюються щохвилини. Тиждень рахується з понеділка, день — з опівночі; які операції вважаються заробітком — у `holograms.earn-types`. Карта може бути будь-якою, не лише та, де ви стоїте: поставте в хабі голограму з топом анархії — `/ibholo create anarchy_top top anarchy`, або змініть карту в готової — `/ibholo set <ім'я> map <карта>` (`here` — карта, де голограма стоїть). Валюту й карту можна писати в будь-якому порядку. З 1.1.3 обмежень немає: ставте скільки завгодно голограм будь-яких видів на будь-яких картах. Ім'я можна не писати — `/ibholo create top` назве її `top-1`, `top-2` і так далі; зайняте ім'я більше не переносить стару голограму, а пропонує вільне. Усі голограми оновлюються щохвилини (`refresh-minutes`). Перекази між гравцями (`/pay`, `/trade`, таблички `[Trade]`) заробітком не вважаються; щоб рахувати їх, додайте `PAY_IN` до `earn-types`.

**Публічна сторінка топу.** Працює сама по собі, без адмін-панелі: `http://<ip-сервера>:8156/` — топ за весь час, тиждень і день, вкладки валют і карт, голови гравців. Щоб дати посилання гравцям, відкрийте порт у хостингу; `public-top.enabled: false` — вимкнути.

## Що нового в 1.1

Кожна функція нижче має свій розділ у `config.yml` з рядком `enabled: true/false`; вимкнена функція не реєструє команд і нічого не робить. Після оновлення з 1.0 нові розділи **автоматично дописуються в кінець вашого config.yml** (ваші налаштування й коментарі не змінюються). Змініть значення й виконайте `/ibeconomy reload`.

| Функція | Розділ `config.yml` | Типово | Команди |
|---|---|---|---|
| Скарбниця сервера: збирає податки й комісії, з неї платяться призи й кредити | `treasury` | увімк | `/treasury` |
| Податок на багатство: відсоток із суми понад поріг | `wealth-tax` | вимк | — |
| Податок за неактивність для тих, хто не заходив N днів | `inactive-tax` | вимк | — |
| Кредити з відсотками, строком, штрафом за прострочення та забороною переказів | `loans` | вимк | `/loan` |
| Строкові вклади: гроші заблоковані на N днів під більший відсоток | `term-deposits` | вимк | `/termdeposit` |
| Скасування будь-якої операції за номером з історії | `undo` | увімк | `/eco undo <номер>` |
| Статистика економіки: скільки грошей створено й вилучено, за типами | `stats` | увімк | `/eco stats [дні]`, вебпанель |
| Втрата грошей під час смерті на вибраних картах (вбивці, чеком або до скарбниці) | `death-loss` | вимк | — |
| Нагороди за голову гравців | `bounty` | вимк | `/bounty` |
| Щоденна нагорода з бонусом за серію та множниками за правами | `daily` | увімк | `/daily` |
| Лотерея з власним банком на кожній карті | `lottery` | вимк | `/lottery` |
| Монетка між двома гравцями | `coinflip` | вимк | `/coinflip` |
| Продаж предметів серверу, ціни за картами в `prices.yml`, ліміт на добу | `sell` | вимк | `/sell`, `/worth` |
| Магазин за донат-валюту з `shop.yml` | `donation-shop` | вимк | `/donateshop` |
| Регулярні платежі: оренда привату за кількістю блоків, внесок VIP | `subscriptions` | вимк | `/subscriptions` |
| Фізичні монети з обліком випуску проти дюпу | `coins` | вимк | `/coins` |
| Скарбниця клану або міста (будь-який плагін кланів через PlaceholderAPI) | `clans` | вимк | `/clanbank` |
| Команди бота Discord через DiscordSRV | `discord-bot` | вимк | `!balance`, `!top` |
| ActionBar і звук під час надходження грошей | `notifications` | увімк | — |
| Ліміт переказів на добу для кожної валюти | `pay-limit` | вимк | — |

Ще нового: іменні чеки `/withdraw <сума> [валюта] <гравець>` (`banknotes.personal`), назви карт різними мовами в `group-names` (`survival_group: {en: Survival, uk: Виживання}`), `network.run-global-tasks` (у мережі податки, лотерею й вклади рахує лише один сервер), `/ibe open <гравець> <меню>` для NPC і голограм (Citizens, FancyNpcs, DecentHolograms: виконувати як команду консолі) і `#номер` на початку кожного рядка історії для `/eco undo`.

**Не плутати:** **чек** (`/withdraw`, з 1.0, увімкнено) — папірець із сумою, готівкою отримується один раз правим кліком; **монетка** (`/coinflip`, вимкнено) — не предмет, а гра: ставка 50 на 50 між двома гравцями; **фізичні монети** (`/coins`, вимкнено) — гроші у вигляді золотих предметів (1, 10, 100), що складаються в стаки. Іменні чеки ввімкнено типово (`banknotes.personal: true`).

## Команди

### Гравці

| Команда | Аліаси | Що робить | Право |
|---|---|---|---|
| `/balance [гравець] [валюта]` | `bal`, `money` | Баланс на поточній карті; з валютою — на всіх картах | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <гравець> <сума> [валюта]` | | Переказ. Великі суми потребують підтвердження | `ibeconomy.pay` |
| `/pay * <сума>` | | Переказати кожному гравцю онлайн | `ibeconomy.pay.all` |
| `/baltop [валюта] [карта] [сторінка] [text]` | `balancetop`, `moneytop` | Найбагатші (меню або чат). У будь-якому порядку: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — у чат замість меню | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Приймати чи не приймати перекази | `ibeconomy.paytoggle` |
| `/withdraw <сума> [валюта]` | `banknote` | Виписати чек | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <сума\|all>\|upgrade\|info]` | | Банк; без аргументів відкриває меню | `ibeconomy.bank` |
| `/exchange <з> <в> <сума>` | `convert` | Обмін валют | `ibeconomy.exchange` |
| `/payrequest <гравець> <сума> [валюта]` | `requestmoney` | Попросити оплату (кнопки «Оплатити» / «Відхилити») | `ibeconomy.payrequest` |
| `/history [валюта] [сторінка]` | `transactions` | Власна історія операцій у меню | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Спільні рахунки: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Команда додаткової валюти (задається в її файлі) | `ibeconomy.balance` |
| `/withdraw <сума> [валюта] <гравець>` | | Іменний чек: отримати гроші може лише цей гравець | `ibeconomy.banknote.personal` |
| `/loan [take <сума>\|repay [сума\|all]]` | `credit` | Кредит | `ibeconomy.loan` |
| `/termdeposit [open <план> <сума>\|close <номер>]` | `term` | Строкові вклади | `ibeconomy.termdeposit` |
| `/daily` | `reward` | Щоденна нагорода | `ibeconomy.daily` |
| `/lottery [buy [кількість]]` | `lotto` | Лотерея | `ibeconomy.lottery` |
| `/bounty [list\|set <гравець> <сума>\|<гравець>]` | `hunt` | Нагороди за голову | `ibeconomy.bounty` |
| `/coinflip <гравець> <сума>` · `accept\|deny <гравець>` | `cf` | Монетка | `ibeconomy.coinflip` |
| `/sell [hand\|all\|<предмет>]` · `/worth [предмет]` | | Продати предмети серверу, дізнатися ціни | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop` | `dshop` | Магазин за донат | `ibeconomy.shop` |
| `/subscriptions` | `subs` | Власні регулярні платежі | `ibeconomy.subscriptions` |
| `/coins withdraw <сума>` · `deposit [hand\|all]` | `coin` | Фізичні монети | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <сума>]` | `cbank` | Скарбниця клану (знімати — лише лідер) | `ibeconomy.clanbank` |
| `/pay` |  | Без аргументів: меню з головами гравців онлайн → сума → підтвердження | `ibeconomy.pay` |
| `/trade <гравець>` · `accept` · `deny` | `ibtrade` | Безпечний обмін речами й грошима | `ibeconomy.trade` |
| `/halloffame <карта> [сезон]` · `/baltop <карта> season [n]` | `hof`, `seasons` | Топ минулих сезонів | `ibeconomy.halloffame` |
| `/mapmoney [<звідки>] <куди> <сума>` | `movemoney` | Переказати власні гроші на іншу карту (комісія, в один бік) | `ibeconomy.mapmoney` |
| `/realty [list\|buy\|rent\|extend\|my\|info\|sell\|tp] <регіон>` | `estate`, `houses` | Купити чи орендувати регіон WorldGuard | `ibeconomy.realty` |
| `/goal` · `give <ціль> <сума>` | `goals`, `crowdfund` | Цілі сервера | `ibeconomy.goal` |
| `/referral <гравець>` | `ref`, `invitedby` | Вказати, хто запросив | `ibeconomy.referral` |
| `/insurance [buy <дні>]` | `insure` | Страховка від втрати грошей при смерті | `ibeconomy.insurance` |
| `/lend <гравець> <сума> <відсоток> <дні>` · `accept` · `deny` · `repay` · `list` | `p2ploan` | Позики між гравцями | `ibeconomy.lend` |
| `/promo <код>` | `promocode` | Активувати промокод | `ibeconomy.promo` |

### Адміни

| Команда | Що робить |
|---|---|
| `/eco give\|take\|set <гравець> <сума> [валюта] [карта]` | Змінити баланс. Додайте `order:<id>` для донат-магазинів: одне замовлення не видається двічі |
| `/eco reset <гравець> [валюта] [карта]` | Повернути гравцю стартовий баланс |
| `/eco history <гравець> [сторінка] [валюта]` | Історія операцій |
| `/rubies give\|take\|set <гравець> <сума>` | Те саме для додаткової валюти |
| `/ibeconomy reload` | Перезавантажити налаштування, валюти й тексти |
| `/ibeconomy info` · `currencies` · `groups` | Стан, список валют, список карт |
| `/ibeconomy reset <валюта> <карта\|all> <сума> [--force]` | Вайп валюти на карті. Захищеним валютам потрібен `--force` |
| `/ibeconomy startbalance <валюта> <карта> <сума\|default>` | Стартовий баланс нових гравців на карті |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Імпорт балансів (CMI, XConomy і TNE — з їхньої бази SQLite) |
| `/ibeconomy hide\|unhide <гравець>` | Приховати гравця з топу |
| `/ibeconomy menu` | Меню адміна: гравці → баланси, клік — видати або забрати; «← Назад» — до списку гравців |
| `/ibeconomy update` | Перевірити нову версію просто зараз |
| `/ibeconomy welcome [гравець]` | Показати привітання під час входу |
| `/ibeconomy backup` · `backups` · `restore <файл>` | Резервні копії |
| `/ibeconomy freeze\|unfreeze <гравець>` · `frozen` | Захист: заморозити гроші гравця |
| `/ibeconomy confirm` · `cancel` | Підтвердити або скасувати вайп, імпорт чи відновлення |
| `/eco undo <номер>` | Скасувати операцію (`#номер` з `/eco history`); переказ повертається відправнику. `/eco undo <гравець>` покаже останні операції гравця; рядки `/eco history` клікабельні |
| `/eco stats [дні]` | Статистика економіки: підсумки, скільки грошей створено й вилучено за типами |
| `/treasury` · `give <гравець> <сума> [валюта] [карта]` · `take <сума> [валюта] [карта]` · `add <сума> [валюта] [карта]` | Скарбниця сервера |
| `/toprewards` | Нагороди за топ: періоди, призи, скільки лишилося |
| `/toprewards payout <період>` | Видати нагороди за топ зараз і почати новий період |
| `/privat` · `info` · `add\|remove <гравець>` · `list` · `view` · `menu` · `toggle` | Привати блоками |
| `/privat repair` · `upgrade` · `shield <години>` · `hide` · `effects` · `shop` · `sethome` | Приват: ремонт, щит, прихований приват, ефекти, магазин |
| `/phome [n]` · `/privat home [n]` | Телепорт у свій приват |
| `/privat give <гравець> <вид> [к-сть]` · `delete` · `list <гравець>` | Адмін: привати |
| `/lottery draw` | Розіграти лотерею зараз |
| `/loan info <гравець>` · `forgive <гравець>` | Переглянути або списати кредит гравця |
| `/ibeconomy open <гравець> <top\|history\|bank\|shop\|команда...>` | Відкрити меню гравцю (NPC, голограма, кнопка) |
| `/ibholo create [ім'я] top\|week\|day [валюта] [карта]` · `move` · `delete` · `list` · `refresh` | Голограми топу будь-якої карти (також `/ibe holo`); `/ibholo set <ім'я> map\|currency\|type\|size <значення>` змінює готову |
| `ibtopup <гравець> <сума> [номер-платежу]` | Поповнення донату з консолі або з сайту; один номер платежу не видається двічі |
| `/ibeconomy reset ...` (1.2.0) | Перед вайпом: резервна копія всіх балансів і топ карти зберігається як сезон |
| `/realty add <регіон> sale <ціна> [валюта] [світ]` · `add <регіон> rent <ціна> <дні> ...` · `remove\|free <регіон>` | Виставити регіони WorldGuard, зняти, виселити |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Шахти з оновленням руди |
| `/goal create <id> <сума> [назва]` · `addcmd <id> <команда>` · `clearcmd` · `delete` · `reset <ціль>` | Запустити ціль сервера з гри (goals.yml), додати команди, видалити, почати заново |

Замість `/ibeconomy` можна писати `/ibe` або `/ibeco`. Кожна дія адміна записується в `admin-actions.log`.

<p align="center"><img src="images/screenshots/38-baltop-text.png" alt="/baltop anarchy text — топ однієї карти в чаті" width="640"><br><sub>/baltop anarchy text — топ однієї карти в чаті</sub></p>

## Права

| Право | За замовчуванням | Що дає |
|---|---|---|
| `ibeconomy.balance` | усім | `/balance` |
| `ibeconomy.balance.others` | усім | Бачити баланси інших |
| `ibeconomy.pay` | усім | `/pay` |
| `ibeconomy.baltop` | усім | `/baltop` |
| `ibeconomy.paytoggle` | усім | `/paytoggle` |
| `ibeconomy.banknote` | усім | `/withdraw` |
| `ibeconomy.bank` | усім | `/bank` |
| `ibeconomy.exchange` | усім | `/exchange` |
| `ibeconomy.payrequest` | усім | `/payrequest` |
| `ibeconomy.history` | усім | `/history` |
| `ibeconomy.account` | усім | `/account` |
| `ibeconomy.pay.all` | op | `/pay *` |
| `ibeconomy.eco` | op | `/eco` та адмін-підкоманди команд валют |
| `ibeconomy.eco.history` | op | `/eco history` |
| `ibeconomy.admin` | op | `/ibeconomy` і все перелічене вище |
| `ibeconomy.protection.alerts` | op | Отримувати попередження захисту |
| `ibeconomy.protection.bypass` | нікому | Ніколи не заморожується автоматично |
| `ibeconomy.bypass.tax` | нікому | Без податку на переказ |
| `ibeconomy.bypass.cooldown` | нікому | Без затримки між переказами |
| `ibeconomy.bypass.playtime` | op | Переказує гроші раніше `pay.min-playtime-minutes` |
| `ibeconomy.top.exempt` | нікому | Не показується в топі |
| `ibeconomy.banknote.personal` | усі | Іменні чеки |
| `ibeconomy.loan` · `termdeposit` · `daily` · `lottery` · `bounty` · `coinflip` | усі | Команди гравців 1.1 |
| `ibeconomy.sell` · `worth` · `shop` · `subscriptions` · `coins` · `clanbank` | усі | Команди гравців 1.1 |
| `ibeconomy.eco.undo` · `eco.stats` | op | `/eco undo`, `/eco stats` |
| `ibeconomy.treasury` · `treasury.manage` | op | Переглядати скарбницю й керувати нею |
| `ibeconomy.loan.admin` · `lottery.admin` | op | `/loan info\|forgive`, `/lottery draw` |
| `ibeconomy.open` | op | `/ibeconomy open` |
| `ibeconomy.tax.exempt` | ніхто | Без податку на багатство |
| `ibeconomy.deathloss.exempt` | ніхто | Без втрати грошей під час смерті |
| `ibeconomy.bounty.exempt` | ніхто | За голову не можна призначити нагороду |
| `ibeconomy.bypass.paylimit` | ніхто | Без ліміту переказів на добу |
| `ibeconomy.daily.vip` · `daily.premium` | ніхто | Множники щоденної нагороди (`daily.multipliers`, можна додати будь-яке право) |
| `ibeconomy.trade` | усім | `/trade` |
| `ibeconomy.sign.use` | усім | Користуватися табличками магазину |
| `ibeconomy.sign.create.trade` | усім | Створити свою табличку `[Trade]` |
| `ibeconomy.sign.create.buy` · `sign.create.sell` | op | Створювати серверні таблички `[Buy]` і `[Sell]` |
| `ibeconomy.sign.create.sellall` | op | Створювати таблички `[SellAll]` (продати все одним кліком) |
| `ibeconomy.sign.admin` | op | Відкривати й ламати чужі скрині й таблички магазинів |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.update.notify` | op | Повідомлення про нову версію IB Economy при вході |
| `ibeconomy.topup` | нікому | `ibtopup` від гравця (лише при `donations.console-only: false`); консолі право не потрібне |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | усім | Команди гравців 1.2.0 і заробіток |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | усім | `/toprewards` (1.2.1) |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | усім | привати, `/phome` |
| `ibeconomy.privat.admin` | op | видати, видалити, відкрити й зламати будь-який приват |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | нікому | більше приватів: `privat.limit.5` — 5 на карті |
| Будь-яке право з `playtime-rewards.rewards.<ім'я>.permission` (приклад `ibeconomy.reward.vip`) | нікому | Ця нагорода за онлайн (при `mode: best` — найбільша) |
| `ibeconomy.earn.vip` | нікому | Надбавка до грошей за мобів і руду (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | нікому | Захист від твінків не перевіряє |
| `ibeconomy.realty.unlimited` | нікому | Без ліміту регіонів |
| `ibeconomy.referral.late` | нікому | `/referral` після `claim-within-minutes` |

`ibeconomy.protection.alerts` (op) отримує й повідомлення про твінків; `ibeconomy.tax.exempt` звільняє й від податку на прибуток.

Усі адмінські права 1.1 входять до `ibeconomy.admin`. Приклади для LuckPerms: `/lp group default permission set ibeconomy.coinflip false` (вимкнути команду гравцям), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Звичайні гравці не можуть змінювати чужі баланси: кожній такій команді потрібне `ibeconomy.eco` або `ibeconomy.admin`.

**Як адміну сховатися з топу.** Видайте гравцю або групі право `ibeconomy.top.exempt` — і він зникне з усіх топів: `/baltop`, меню топу, плейсхолдерів топу та вебпанелі. Гроші не чіпаються, власні команди балансу працюють як звичайно. Приклад для LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Якщо право забрати (або поставити `false`), гравець повернеться в топ під час наступного входу або відкриття `/baltop`. Зверніть увагу: `*` містить і це право, тож власник із `*` буде прихований; щоб залишитися в топі, поставте явно: `/lp group owner permission set ibeconomy.top.exempt false`.

## Плейсхолдери (PlaceholderAPI)

| Плейсхолдер | Значення |
|---|---|
| `%ibeco_balance%` | Основна валюта на поточній карті |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` |
| `%ibeco_balance_<валюта>%` | Інша валюта, наприклад `%ibeco_balance_rubies%` |
| `%ibeco_balance_<валюта>_<карта>%` | Баланс на вказаній карті |
| `%ibeco_top_<валюта>_<n>_name%` · `_value` · `_value_formatted` | Місце `n` у топі |
| `%ibeco_top_<валюта>_position%` | Місце гравця |
| `%ibeco_currency_<валюта>_symbol%` · `_name` · `_plural` | Назви валюти |
| `%ibeco_group%` | Поточна карта |
| `%ibeco_server_total_<валюта>%` | Усі гроші валюти на сервері |
| `%ibeco_paytoggle%` | Чи приймає гравець перекази |
| `%ibeco_treasury%` · `%ibeco_treasury_<валюта>[_<карта>]%` | Гроші у скарбниці |
| `%ibeco_toprewards_<період>_left%` | Скільки лишилося до видачі нагород за топ (`week`, `month`) |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Привати: скільки, ліміт, чи йде рейд |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | Приват, де стоїть гравець |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Кредит: борг, скільки залишилось, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Строкові вклади: кількість і сума |
| `%ibeco_bounty%` | Нагорода за голову гравця |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Щоденна нагорода |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Лотерея |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Скарбниця клану |
| `%ibeco_pay_left[_<валюта>]%` | Скільки ще можна переказати сьогодні |
| `%ibeco_balances%` · `%ibeco_balances_<валюта>%` | Гроші на всіх картах одним рядком (без `join-message.hide-maps`) |
| `%ibeco_bank%` · `%ibeco_bank_<карта>%` | Вклад у банку |
| `%ibeco_season_<карта>%` · `%ibeco_hof_<карта>_<місце>_name%` · `_value` | Сезони: номер останнього; топ останнього сезону |
| `%ibeco_mine_<шахта>_reset%` · `%ibeco_mine_<шахта>_left%` | Шахта: до оновлення, скільки % залишилось |
| `%ibeco_earned_hour%` | Зароблено на мобах і руді за цю годину |
| `%ibeco_goal_<ціль>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Ціль сервера |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Запрошено, зараховано |
| `%ibeco_insurance%` · `%ibeco_insured%` | Страховка: скільки залишилось, `true/false` |
| `%ibeco_debt%` · `%ibeco_lent%` | Винен гравцям, винні вам |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Власні регіони, вільні оголошення |

До грошових плейсхолдерів можна додати `_formatted` і `_short` у кінці.

## Налаштування

**Кожне налаштування докладно розібране в [довіднику з налаштувань](CONFIG.uk.md)** — за розділами, зі значеннями за замовчуванням: `config.yml`, файли валют, `prices.yml` і `shop.yml`.

Донат-магазин видає донатну валюту консольною командою, наприклад `rubies give {name} 100` або `eco give {name} 100 rubies order:{id}`.

## Веб-панель

Встановіть `web-panel.enabled: true` і перезапустіть сервер. Токен створюється в `plugins/IBEconomy/web-token.txt`. Відкрийте `http://<сервер>:8765/` і введіть токен. Панель лише показує дані й не може змінювати баланси. Для доступу з інтернету поставте перед нею HTTPS (nginx, Cloudflare Tunnel) або залиште `bind: 127.0.0.1` і заходьте через SSH-тунель.

**Графіки (1.1.2).** На сторінці статистики — графіки за день, тиждень, місяць і пів року. Окрема публічна сторінка топу для гравців описана в розділі «Що нового в 1.1.2».

## Для розробників

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "нагорода за квест");
```

Події: `IBTransactionEvent` (скасовувана, перед переказом) і `IBBalanceChangeEvent` (після будь-якої зміни).

## Збірка

```
gradle build
```

Jar з'явиться в `build/libs/`. Версія задається в одному місці: `version=` у `gradle.properties`. GitHub Actions збирає кожен push; тег `v1.0.0` публікує реліз (тег має збігатися з `gradle.properties`).

## Ліцензія

Copyright © 2026 Igrobar. Усі права захищено. IB Economy безкоштовний, але **не є open source**. Повний текст: [LICENSE](../LICENSE).

- **Можна:** завантажувати плагін з GitHub або SpigotMC і використовувати на будь-якій кількості серверів, зокрема платних; змінювати його конфіг, мовні файли та файли валют; писати власні плагіни, що працюють з ним через API, Vault або PlaceholderAPI.
- **Не можна без письмового дозволу автора:** змінювати код, робити форки й перероблені збірки, перезавантажувати та поширювати плагін або його код будь-де, продавати його чи включати в платні збірки, видаляти ім'я автора.
- **Дозвіл:** створіть [issue](https://github.com/mdreval/IBEconomy/issues) або напишіть автору на SpigotMC.

Плагін надається без будь-яких гарантій.
