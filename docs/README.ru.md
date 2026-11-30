<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · **Русский** · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · [中文](README.zh.md)

<p align="center">
  <a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" alt="Баланс на каждой карте" height="110"></a>
  <a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" alt="История операций" height="110"></a>
  <br>
  <a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" alt="Банк" height="190"></a>
  <a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" alt="Чек" height="190"></a>
  <a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" alt="Топ богачей" height="190"></a>
</p>

# IB Economy

Плагин экономики с несколькими валютами для серверов Minecraft. Основная валюта для магазинов и работ, любое число дополнительных (например, донатная), свои балансы на каждой карте, банк с процентами, чеки, обмен валют, общие счета, защита от дюпа, резервные копии и веб-панель. Бесплатный; код открыт для чтения, но копировать и изменять его можно только с разрешения автора.

## Возможности

- **Несколько валют.** Каждая валюта — файл в `currencies/`: название, символ, знаки после запятой, стартовый баланс, лимиты, налог на перевод, задержка, своя команда (`/rubies`).
- **Балансы по картам.** Миры объединяются в карты (Выживание, Анархия, Хаб...). У валюты может быть свой баланс на каждой карте или один на весь сервер. Деньги не уходят со своей карты: переводы, банк, общие счета и чеки работают внутри одной карты, поэтому заработанное на анархии нельзя потратить на выживании.
- **Vault и VaultUnlocked.** Магазины, работы, аукционы и рынки работают с основной валютой через Vault; плагины VaultUnlocked видят все валюты.
- **Награда за время в игре.** Каждые N минут активной игры игрок получает деньги (АФК не считается). Разные суммы по правам.
- **Банк с процентами.** Вклад отдельно от кошелька, уровни с вместимостью и процентами. Можно выключить. AFK-игрокам проценты не идут.
- **Чеки.** `/withdraw 1000` превращает деньги в предмет. Каждый чек срабатывает один раз, поэтому дюп копии бесполезен.
- **Обмен.** `/exchange rubies dollars 5` по вашему курсу и только в разрешённых направлениях.
- **Общие счета.** Счета клана или города с владельцем и участниками.
- **Защита от аномалий.** Админы получают предупреждение, если игрок слишком много получил за короткое время; по желанию — автоматическая заморозка.
- **Защита от твинков.** Новичок может отдавать деньги (`/pay`, чеки, общие счета) только после `pay.min-playtime-minutes` минут игры (по умолчанию 60), поэтому твинки не могут «кормить» основной аккаунт.
- **Резервные копии.** Автоматические CSV-копии всех балансов, восстановление одной командой `/ibeconomy restore`.
- **Веб-панель.** Просмотр в браузере: итоги, топ, балансы и история игрока. Вход по токену.
- **Discord.** Крупные переводы и действия админов в канал через webhook.
- **Работает рядом с CMI, EssentialsX и другими.** См. [Режим совместимости](#режим-совместимости).
- **Импорт** из EasyEco, EssentialsX, PlayerPoints и любой экономики Vault.
- **10 языков**: английский, русский, украинский, немецкий, испанский, французский, польский, португальский, турецкий, китайский. Каждый игрок может видеть сообщения на языке своей игры.
- **Folia** с первого дня.
- **Сети серверов** (BungeeCord, Velocity, Waterfall): одна настройка включает общие деньги на всех серверах. По умолчанию выключено — одиночному серверу MySQL не нужен.

## Скриншоты

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Баланс на каждой карте"><br><sub>Баланс на каждой карте</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Награда за онлайн"><br><sub>Награда за онлайн</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Топ богачей"><br><sub>Топ богачей</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Банк"><br><sub>Банк</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Чек"><br><sub>Чек</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Обналичивание чека"><br><sub>Обналичивание чека</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="История операций"><br><sub>История операций</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Курсы обмена"><br><sub>Курсы обмена</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Меню админа"><br><sub>Меню админа</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Общие счета"><br><sub>Общие счета</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Информация о плагине"><br><sub>Информация о плагине</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Плейсхолдеры в скорборде"><br><sub>Плейсхолдеры в скорборде</sub></td></tr>
</table>

## Требования

| | |
|---|---|
| Сервер | Spigot, Bukkit, Paper, Purpur, Folia, Youer (и другие гибриды с Bukkit API) |
| Minecraft | 1.21.x и 26.x — каждая сборка автоматически запускается на Paper 1.21.11 и последнем Paper 26.x |
| Java | 21 и новее (серверы Minecraft 26.x работают на Java 25) |
| Необязательно | Vault или VaultUnlocked, PlaceholderAPI |

## Установка

1. Положите `IBEconomy-<версия>.jar` в `plugins/`.
2. Установите Vault или VaultUnlocked, если магазины и работы используют Vault (почти все используют).
3. Запустите сервер. Плагин создаст `plugins/IBEconomy/` с `config.yml`, `currencies/` и `lang/`.
4. Укажите карты в `world-groups` и язык в `language`, затем выполните `/ibeconomy reload`.

Если установлен другой плагин экономики (CMI, EssentialsX, EasyEco...), сначала прочитайте [Режим совместимости](#режим-совместимости).

## Переезд с другого плагина

1. Поставьте IB Economy рядом со старым плагином.
2. Запустите сервер и выполните одну из команд:
   - `/ibe import easyeco` — балансы и карты из EasyEco (карты копируются, если `world-groups` пустой);
   - `/ibe import essentials` — из `userdata` EssentialsX;
   - `/ibe import playerpoints rubies` — PlayerPoints в валюту rubies;
   - `/ibe import vault CMI` — из любого плагина экономики, зарегистрированного в Vault.
3. Проверьте предпросмотр и подтвердите `/ibe confirm` в течение 30 секунд.
4. Удалите старый плагин (или выключите в нём экономику) и перезапустите сервер.

## Режим совместимости

Ключ `economy-provider` в `config.yml` решает, кто хранит **основные** деньги:

| Значение | Что происходит |
|---|---|
| `ibeconomy` | Деньги хранит IB Economy, регистрируется в Vault и занимает `/balance`, `/pay`, `/baltop`. Рекомендуется. |
| `CMI`, `Essentials`, `XConomy`, ... | Основную валюту хранит указанный плагин. IB Economy читает и меняет её через Vault, не регистрирует свои `/balance` и `/pay`, но даёт дополнительные валюты, банк, чеки, награды и плейсхолдеры. |
| `auto` | Если найден другой плагин экономики, основную валюту хранит он, иначе IB Economy. |

Одни и те же деньги может хранить только один плагин, поэтому это одно значение, а не список переключателей.

## Сеть серверов (BungeeCord, Velocity)

Одиночному серверу здесь ничего делать не нужно: сетевой режим по умолчанию выключен, MySQL не требуется.

Для нескольких серверов за BungeeCord, Velocity или Waterfall с общими деньгами:

1. Создайте одну базу MySQL или MariaDB.
2. На каждом сервере поставьте `storage.type: mysql` и одинаковые данные подключения.
3. На каждом сервере поставьте `network.enabled: true` и уникальное `network.server-name` (`survival`, `skyblock`, ...).
4. Файлы `currencies/` и `world-groups` должны быть одинаковыми на всех серверах.
5. Перезапустите серверы. `/ibeconomy info` покажет «Сеть: включена».

| Ключ | По умолчанию | Что делает |
|---|---|---|
| `network.enabled` | `false` | Включить сетевой режим |
| `network.server-name` | `""` | Уникальное имя этого сервера |
| `network.sync` | `database` | Как серверы узнают об изменениях: `database` — через таблицу `ibeco_sync` в той же базе, ничего ставить не нужно, задержка около 0,5 с; `redis` — через Redis Pub/Sub, мгновенно, нужен сервер Redis |
| `network.poll-millis` | `500` | Как часто проверять изменения при `sync: database` |
| `network.redis.host` · `port` · `username` · `password` · `channel` | `localhost` · `6379` · `""` · `""` · `ibeconomy` | Подключение к Redis |

Как это работает: каждое изменение баланса сразу пишется в базу одной атомарной командой, поэтому деньги не теряются и не тратятся дважды, даже если игрок пользуется двумя серверами одновременно. Остальные серверы получают короткое сообщение «баланс изменился» и перечитывают этот баланс. Перевод игроку на другом сервере работает, и сообщение «вам пришли деньги» дойдёт туда, где он сейчас. Топ, история, чеки, общие счета и заморозки защиты тоже общие. На сам прокси ничего ставить не нужно.

## Команды

### Игроки

| Команда | Алиасы | Что делает | Право |
|---|---|---|---|
| `/balance [игрок] [валюта]` | `bal`, `money` | Баланс на текущей карте; с валютой — на всех картах | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <игрок> <сумма> [валюта]` | | Перевод. Крупные суммы требуют подтверждения | `ibeconomy.pay` |
| `/pay * <сумма>` | | Перевести каждому игроку онлайн | `ibeconomy.pay.all` |
| `/baltop [валюта] [карта]` | `balancetop`, `moneytop` | Самые богатые (меню или чат) | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Принимать или не принимать переводы | `ibeconomy.paytoggle` |
| `/withdraw <сумма> [валюта]` | `banknote` | Выписать чек | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <сумма\|all>\|upgrade\|info]` | | Банк; без аргументов открывает меню | `ibeconomy.bank` |
| `/exchange <из> <в> <сумма>` | `convert` | Обмен валют | `ibeconomy.exchange` |
| `/payrequest <игрок> <сумма> [валюта]` | `requestmoney` | Попросить оплату (кнопки «Оплатить» / «Отклонить») | `ibeconomy.payrequest` |
| `/history [валюта] [страница]` | `transactions` | Своя история операций в меню | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Общие счета: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Команда дополнительной валюты (задаётся в её файле) | `ibeconomy.balance` |

### Админы

| Команда | Что делает |
|---|---|
| `/eco give\|take\|set <игрок> <сумма> [валюта] [карта]` | Изменить баланс. Добавьте `order:<id>` для донат-магазинов: один заказ не выдаётся дважды |
| `/eco reset <игрок> [валюта] [карта]` | Вернуть игроку стартовый баланс |
| `/eco history <игрок> [страница] [валюта]` | История операций |
| `/rubies give\|take\|set <игрок> <сумма>` | То же для дополнительной валюты |
| `/ibeconomy reload` | Перезагрузить настройки, валюты и тексты |
| `/ibeconomy info` · `currencies` · `groups` | Состояние, список валют, список карт |
| `/ibeconomy reset <валюта> <карта\|all> <сумма> [--force]` | Вайп валюты на карте. Защищённым валютам нужен `--force` |
| `/ibeconomy startbalance <валюта> <карта> <сумма\|default>` | Стартовый баланс новых игроков на карте |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|vault ...` | Импорт балансов |
| `/ibeconomy hide\|unhide <игрок>` | Скрыть игрока из топа |
| `/ibeconomy menu` | Меню админа: игроки → балансы, клик — выдать или забрать |
| `/ibeconomy backup` · `backups` · `restore <файл>` | Резервные копии |
| `/ibeconomy freeze\|unfreeze <игрок>` · `frozen` | Защита: заморозить деньги игрока |
| `/ibeconomy confirm` · `cancel` | Подтвердить или отменить вайп, импорт или восстановление |

Вместо `/ibeconomy` можно писать `/ibe` или `/ibeco`. Каждое действие админа записывается в `admin-actions.log`.

## Права

| Право | По умолчанию | Что даёт |
|---|---|---|
| `ibeconomy.balance` | всем | `/balance` |
| `ibeconomy.balance.others` | всем | Смотреть балансы других |
| `ibeconomy.pay` | всем | `/pay` |
| `ibeconomy.baltop` | всем | `/baltop` |
| `ibeconomy.paytoggle` | всем | `/paytoggle` |
| `ibeconomy.banknote` | всем | `/withdraw` |
| `ibeconomy.bank` | всем | `/bank` |
| `ibeconomy.exchange` | всем | `/exchange` |
| `ibeconomy.payrequest` | всем | `/payrequest` |
| `ibeconomy.history` | всем | `/history` |
| `ibeconomy.account` | всем | `/account` |
| `ibeconomy.pay.all` | op | `/pay *` |
| `ibeconomy.eco` | op | `/eco` и админ-подкоманды команд валют |
| `ibeconomy.eco.history` | op | `/eco history` |
| `ibeconomy.admin` | op | `/ibeconomy` и всё перечисленное выше |
| `ibeconomy.protection.alerts` | op | Получать предупреждения защиты |
| `ibeconomy.protection.bypass` | никому | Никогда не замораживается автоматически |
| `ibeconomy.bypass.tax` | никому | Без налога на перевод |
| `ibeconomy.bypass.cooldown` | никому | Без задержки между переводами |
| `ibeconomy.bypass.playtime` | op | Переводит деньги раньше `pay.min-playtime-minutes` |
| `ibeconomy.top.exempt` | никому | Не показывается в топе |

Обычные игроки не могут менять чужие балансы: каждой такой команде нужно `ibeconomy.eco` или `ibeconomy.admin`.

**Как админу скрыться из топа.** Выдайте игроку или группе право `ibeconomy.top.exempt` — и он пропадёт из всех топов: `/baltop`, меню топа, плейсхолдеров топа и веб-панели. Деньги не трогаются, свои команды баланса работают как обычно. Пример для LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Если право забрать (или поставить `false`), игрок вернётся в топ при следующем входе или открытии `/baltop`. Учтите: `*` включает и это право, поэтому владелец с `*` будет скрыт; чтобы остаться в топе, поставьте явно: `/lp group owner permission set ibeconomy.top.exempt false`.

## Плейсхолдеры (PlaceholderAPI)

| Плейсхолдер | Значение |
|---|---|
| `%ibeco_balance%` | Основная валюта на текущей карте |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` |
| `%ibeco_balance_<валюта>%` | Другая валюта, например `%ibeco_balance_rubies%` |
| `%ibeco_balance_<валюта>_<карта>%` | Баланс на указанной карте |
| `%ibeco_top_<валюта>_<n>_name%` · `_value` · `_value_formatted` | Место `n` в топе |
| `%ibeco_top_<валюта>_position%` | Место игрока |
| `%ibeco_currency_<валюта>_symbol%` · `_name` · `_plural` | Названия валюты |
| `%ibeco_group%` | Текущая карта |
| `%ibeco_server_total_<валюта>%` | Все деньги валюты на сервере |
| `%ibeco_paytoggle%` | Принимает ли игрок переводы |

## Настройки

`config.yml` прокомментирован на русском и английском. Главные разделы:

- `language`, `use-player-language` — язык сообщений;
- `economy-provider`, `external-mode` — кто хранит деньги;
- `world-groups`, `group-names` — карты;
- `storage` — SQLite (по умолчанию) или MySQL/MariaDB;
- `pay` — подтверждение от суммы, запросы оплаты;
- `playtime-rewards` — награда за время в игре;
- `banknotes`, `bank`, `exchange` — функции этапа 2, каждую можно выключить;
- `shared-accounts`, `protection`, `web-panel`, `discord`, `backups`;
- `commands` — имена и алиасы всех команд или `enabled: false`.

Донат-магазин выдаёт донатную валюту консольной командой, например `rubies give {name} 100` или `eco give {name} 100 rubies order:{id}`.

## Веб-панель

Поставьте `web-panel.enabled: true` и перезапустите сервер. Токен создаётся в `plugins/IBEconomy/web-token.txt`. Откройте `http://<сервер>:8765/` и введите токен. Панель только показывает данные и не может менять балансы. Для доступа из интернета поставьте перед ней HTTPS (nginx, Cloudflare Tunnel) или оставьте `bind: 127.0.0.1` и заходите через SSH-туннель.

## Для разработчиков

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "награда за квест");
```

События: `IBTransactionEvent` (отменяемое, перед переводом) и `IBBalanceChangeEvent` (после любого изменения).

## Сборка

```
gradle build
```

Jar появится в `build/libs/`. Версия задаётся в одном месте: `version=` в `gradle.properties`. GitHub Actions собирает каждый push; тег `v1.0.0` публикует релиз (тег должен совпадать с `gradle.properties`).

## Лицензия

Copyright © 2026 Igrobar. Все права защищены. IB Economy бесплатен, но **не является open source**. Полный текст: [LICENSE](../LICENSE).

- **Можно:** скачивать плагин с GitHub или SpigotMC и использовать на любом числе серверов, в том числе платных; менять его конфиг, языковые файлы и файлы валют; писать свои плагины, которые работают с ним через API, Vault или PlaceholderAPI.
- **Нельзя без письменного разрешения автора:** изменять код, делать форки и переделанные сборки, перезаливать и распространять плагин или его код где-либо, продавать его или включать в платные сборки, удалять имя автора.
- **Разрешение:** создайте [issue](https://github.com/mdreval/IBEconomy/issues) или напишите автору на SpigotMC.

Плагин предоставляется без каких-либо гарантий.
