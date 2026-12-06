<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · **Русский** · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · [中文](README.zh.md)

**Справочник по настройкам, каждая настройка подробно:** [English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a></p>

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
- **Импорт** из CMI, XConomy, TheNewEconomy, EasyEco, EssentialsX, PlayerPoints и любой экономики Vault.
- **10 языков**: английский, русский, украинский, немецкий, испанский, французский, польский, португальский, турецкий, китайский. Каждый игрок может видеть сообщения на языке своей игры.
- **Folia** с первого дня.
- **Сети серверов** (BungeeCord, Velocity, Waterfall): одна настройка включает общие деньги на всех серверах. По умолчанию выключено — одиночному серверу MySQL не нужен.
- **Казна сервера (1.1).** Налоги, комиссии и проигрыши не исчезают, а копятся в казне; из неё админы выдают призы и кредиты.
- **Финансы (1.1).** Кредиты с процентами и штрафом за просрочку, срочные вклады, налог на богатство, налог за неактивность, `/eco undo` и статистика экономики.
- **Игровые механики (1.1).** Потеря денег при смерти на выбранных картах, награды за голову, ежедневная награда с серией, лотерея, монетка.
- **Торговля (1.1).** `/sell` и `/worth` с ценами по картам и лимитом в сутки, магазин за донат-валюту, регулярные платежи (аренда привата, взнос VIP), именные чеки, физические монеты с защитой от дюпа.
- **Интеграции (1.1).** Казна клана и города (SimpleClans, Towny...), команды бота Discord через DiscordSRV, `/ibe open` для NPC и голограмм, названия карт на разных языках, ActionBar и звук при поступлении денег, лимит переводов в сутки.
- **Торговля (1.1.2).** Безопасное окно `/trade` для вещей и денег, таблички магазина `[Buy]` `[Sell]` `[Trade]` как в EssentialsX, меню `/pay` с головами игроков, плавающие цены `/sell`.
- **Донат (1.1.2).** Пополнение с сайта: магазин продаёт только донат-валюту и выполняет консольную команду; игроки её вызвать не могут, один платёж не выдаётся дважды.
- **Топы (1.1.2).** Встроенные голограммы топа (за всё время, неделю, день), публичная страница топа на своём порту, графики в веб-панели.
- **Сезоны (1.2.0).** Перед вайпом карты плагин делает резервную копию всех балансов и сохраняет топ карты как сезон: `/halloffame anarchy`, `/baltop anarchy season 1`.
- **Деньги между картами (1.2.0).** `/mapmoney` переводит свои деньги на другую карту по разрешённым маршрутам, с комиссией (например, 30%), только в одну сторону.
- **Магазин регионов (1.2.0).** Продажа и аренда регионов WorldGuard (домов) за деньги их карты: `/realty`.
- **Заработок и шахты (1.2.0).** Деньги за мобов и руду с защитой от абуза, шахты, которые сами заполняются рудой, подоходный налог.
- **Сообщество (1.2.0).** Сбор на цель сервера, рефералы с проверкой IP, страховка от потери денег при смерти, займы между игроками, защита от твинков, промокоды (готовы, выключены).
- **Bedrock (1.2.0).** Игроки Geyser/Floodgate видят формы с кнопками вместо меню-сундуков.
- **Награды за топ (1.2.1).** Каждую неделю и каждый месяц три лучших по заработку игрока каждой карты сами получают призы из казны (по умолчанию 5000 / 3000 / 1000); админы пополняют казну командой `/treasury add`.
- **Приваты блоками (1.2.1).** Поставил золотой или алмазный блок — вокруг появился регион WorldGuard. Голограммы, прочность, рейды, платный анти-рейд щит, скрытые приваты и эффекты за рубины, `/phome`; свои настройки для анархии и выживания.
- **Табличка [SellAll] (1.2.2).** Один клик продаёт всё из инвентаря по ценам `prices.yml`, как `/sell all`, — поставьте у шахты.
- **Автоподбор в шахтах (1.2.2).** В шахтах всё, что выпало из блока, сразу попадает в инвентарь тому, кто его сломал, — стоящие рядом не заберут.

## Скриншоты

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Баланс на каждой карте"><br><sub>Баланс на каждой карте</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Награда за онлайн"><br><sub>Награда за онлайн</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Топ богачей"><br><sub>Топ богачей</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Банк"><br><sub>Банк</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Чек"><br><sub>Чек</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Обналичивание чека"><br><sub>Обналичивание чека</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="История операций"><br><sub>История операций</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Курсы обмена"><br><sub>Курсы обмена</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Меню админа"><br><sub>Меню админа</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Общие счета"><br><sub>Общие счета</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Информация о плагине"><br><sub>Информация о плагине</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Плейсхолдеры в скорборде"><br><sub>Плейсхолдеры в скорборде</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/14-discord-bot.png" alt="Бот Discord: !balance и !top"><br><sub>Бот Discord: !balance и !top</sub></td><td align="center" width="50%"><img src="images/screenshots/13-discord-notifications.png" alt="Discord: крупные переводы и действия админов"><br><sub>Discord: крупные переводы и действия админов</sub><br><br><img src="images/screenshots/15-pay-confirm.png" alt="Подтверждение крупного перевода"><br><sub>Подтверждение крупного перевода</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/16-eco-stats.png" alt="Статистика экономики: /eco stats"><br><sub>Статистика экономики: /eco stats</sub></td><td align="center" width="50%"><img src="images/screenshots/17-discord-top-maps.png" alt="Discord: !top по нескольким картам"><br><sub>Discord: !top по нескольким картам</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/18-history-undo.png" alt="История: нажмите на строку, чтобы отменить"><br><sub>История: нажмите на строку, чтобы отменить</sub></td><td align="center" width="50%"><img src="images/screenshots/21-term-deposits.png" alt="Срочные вклады с кнопкой [Закрыть досрочно]"><br><sub>Срочные вклады с кнопкой [Закрыть досрочно]</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/19-donation-shop.png" alt="Донат-магазин"><br><sub>Донат-магазин</sub></td><td align="center" width="50%"><img src="images/screenshots/20-personal-banknote.png" alt="Именной чек"><br><sub>Именной чек</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/22-loan.png" alt="Кредиты"><br><sub>Кредиты</sub></td><td align="center" width="50%"><img src="images/screenshots/23-lottery.png" alt="Лотерея"><br><sub>Лотерея</sub><br><br><img src="images/screenshots/24-daily-sell.png" alt="Ежедневная награда и /sell"><br><sub>Ежедневная награда и /sell</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/26-trade-window.png" alt="Безопасный обмен: обе половины окна"><br><sub>Безопасный обмен: обе половины окна</sub></td><td align="center" width="50%"><img src="images/screenshots/25-trade-request.png" alt="Запрос на обмен с кнопками"><br><sub>Запрос на обмен с кнопками</sub><br><br><img src="images/screenshots/27-trade-amount.png" alt="Ввод своей суммы"><br><sub>Ввод своей суммы</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/28-hologram-top.png" alt="Голограмма: самые богатые"><br><sub>Голограмма: самые богатые</sub></td><td align="center" width="50%"><img src="images/screenshots/29-hologram-week.png" alt="Голограмма: заработали больше всех за неделю"><br><sub>Голограмма: заработали больше всех за неделю</sub><br><br><img src="images/screenshots/30-hologram-day.png" alt="Голограмма: заработали больше всех сегодня"><br><sub>Голограмма: заработали больше всех сегодня</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/31-sign-buy.png" alt="Табличка [Buy]"><br><sub>Табличка [Buy]</sub></td><td align="center" width="50%"><img src="images/screenshots/32-sign-trade.png" alt="Табличка [Trade] на сундуке"><br><sub>Табличка [Trade] на сундуке</sub></td></tr>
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
   - `/ibe import cmi`, `/ibe import xconomy`, `/ibe import tne` — прямо из их базы SQLite (таблица находится сама).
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

## Что нового в 1.2.2

Замените jar и перезапустите сервер. `config.yml` один раз обновится сам: в каждую карту приватов допишется `hologram.lines`, а приваты анархии с `height: 0` станут кубами. Дальше настройки ваши. Случайно удалённый раздел `config.yml` вернётся со значениями по умолчанию.

### Табличка [SellAll]

Табличка, которая продаёт всё сразу, как `/sell all`, — поставьте её у шахты или фермы. Строка 1 `[SellAll]`, строка 2 — пусто (всё, что есть в `prices.yml`) или один предмет (`iron_ingot`). Создают админы (`ibeconomy.sign.create.sellall`); работает, даже если команда `/sell` выключена.

### Добыча в шахте — тому, кто сломал блок

В шахтах всё, что выпало из блока, сразу попадает в инвентарь тому, кто его сломал, — стоящие рядом не заберут. Не влезло — лежит на земле, но поднять может только он. Опыт из руды тоже сразу ему. `mines.auto-pickup: false` и `auto-pickup-exp: false` — выключить.

### Приваты на картах выживания

`hologram.lines` для каждой карты выбирает строки голограммы: `type, owner, size, durability, shield, id`. В заготовке выживания — только вид, владелец, размер и ID, без сердечек и анти-рейда. Где у приватов нет прочности (`damaged-by: []`), починка и улучшение пропадают из меню; эффекты, щит и скрытый приват выключаются для карты своим `enabled: false`.

Высота привата — `height` у каждого вида в `types`: `0` — на всю высоту мира (по умолчанию на выживании), `N` — на N блоков вверх и вниз от блока. На анархии приваты — кубы, `height` = (`size` − 1) / 2, потому что регион идёт на `height` блоков вниз, включает слой самого блока и идёт на `height` блоков вверх (`size: 5, height: 2` → 2 + 1 + 2 = 5): железный 5x5x5, золотой 7x7x7, алмазный 11x11x11, изумрудный 15x15x15, незеритовый 31x31x31 — блок прячут под землёй, рейдеры докапываются до него. Новая высота действует на новые приваты. Подробно: [как работают size и height](CONFIG.ru.md#как-работают-size-и-height).

### Исправления

Шахты в режиме копии (`/ibmine create <имя> copy`) любой формы теперь обновляются по `reset-percent`: считаются только настоящие блоки фигуры, а не воздух и пустоты вокруг.


## Что нового в 1.2.1

Замените jar и перезапустите сервер. Разделы `top-rewards` и `private-blocks` сами допишутся в конец `config.yml`, ваши настройки остаются.

<p align="center"><img src="images/headers/new-1.2.1.png" alt="Новое в 1.2.1" width="900"></p>

### Приваты блоками (WorldGuard)

Игрок ставит блок привата (по умолчанию скрафченный железный, золотой, алмазный, изумрудный или незеритовый блок) — вокруг появляется регион WorldGuard, игрок в нём хозяин. Работает только в мирах, которые вы укажете, и у каждой карты свои настройки: анархия — рейды и взрывы; выживание — честные вечные приваты (готовая заготовка, по умолчанию выключена).

| Блок | Размер | Прочность | Цена в магазине |
|---|---|---|---|
| Железный блок | 5x5x5 | 1 | 5,000 |
| Золотой блок | 7x7x7 | 1 | 10,000 |
| Алмазный блок | 11x11x11 | 2 | 25,000 |
| Изумрудный блок | 15x15x15 | 3 | 50,000 |
| Незеритовый блок | 31x31x31 | 5 | 150,000 |

<p align="center"><img src="images/gallery/1.2.1-privates.png" alt="Privates" width="900"></p>

<p align="center"><img src="images/gallery/1.2.1-privat-menus.png" alt="Private menus" width="900"></p>

- Голограмма над блоком: вид, владелец, размер, прочность сердечками, анти-рейд, ID.
- С зажатым Shift — обычный блок. Внутри своего привата блок всегда обычный (из них можно строить). `/privat toggle` — выключить для себя.
- Приоритет региона 10: приват встаёт внутри больших зон с приоритетом ниже и не залезает на чужие приваты и регионы с приоритетом 10+ (спавн, хаб).
- Прочность: каждый взрыв рядом с блоком снимает 1. На нуле блок пропадает (не выпадает) и приват удаляется. Сам блок нельзя взорвать, сдвинуть поршнем или сломать визером.
- Рейд: хозяину и участникам надпись, звук и сообщение с координатами; 2 минуты после последнего попадания приват нельзя снять, чинить и закрыть щитом.
- Анти-рейд щит `/privat shield <часы>` за деньги: взрывы не вредят привату; между щитами перерыв.
- Скрытый приват `/privat hide` за рубины: голограмму и сведения видят только хозяин и участники.
- Эффекты в своём привате на 1 час: невидимость и сопротивление за рубины; спешка, скорость, регенерация, ночное зрение за деньги.
- Починка и улучшение прочности за деньги; все деньги идут в казну.
- Сообщение, когда входишь в свой приват и выходишь из него (чужие приваты не выдаются).
- `/phome [n]` — телепорт в свой приват (5 с не двигаясь, из разрешённых миров); `/privat sethome` — точка.
- `/privat shop` — купить блоки привата (например, на хабе анархии за деньги анархии); админам — `/privat give`.
- Клик по блоку — меню (у Bedrock-игроков — форма).

```yaml
private-blocks:
  command: privat
  home-command: phome
  maps:
    anarchy:
      worlds: [anarchy]
      explosions-break-blocks: true      # рейды
      damaged-by: [TNT, CREEPER, END_CRYSTAL, WITHER, ...]
      shield: {price-per-hour: 2000, max-hours: 12, cooldown-hours: 24}
      hide: {currency: rubies, price: 100}
      home: {from-worlds: [anarchy_hub], warmup-seconds: 5}   # пример
      shop: {worlds: [anarchy_hub], pay-map: anarchy}          # пример
    survival:
      enabled: false                     # включите для честных приватов
      worlds: [survival]
      explosions-break-blocks: false
      damaged-by: []                     # вечные
      flags: {pvp: deny, tnt: deny}
```

### Логотип при запуске

При запуске в консоли рисуется логотип IB Economy в рамке: версия, сервер, хранилище, валюты, сколько функций включено и за сколько запустился плагин. `startup-banner: false` — одна короткая строка.

### Награды за топ недели и месяца

Каждые 7 дней три игрока, которые больше всех заработали на карте, получают призы: 5000, 3000 и 1000. Каждые 30 дней — топ месяца (15000, 9000, 3000). Деньги берутся из казны (налоги, комиссии, переводы между картами...), поэтому призы не печатают новые деньги.

- «Заработал» — это доход из игры: продажа, работа, мобы и руда, ежедневная награда, лотерея, награды за голову, проценты, рефералы. Деньги от других игроков не считаются, поэтому место нельзя купить переводами. `by: balance` — считать по балансу в конце периода.
- У каждой карты свой топ и свои призы (Survival, Anarchy, Virus отдельно). `maps` — какие карты (пусто — все), `skip-maps` — какие пропустить (хаб).
- Если в казне меньше, чем приз, приз урезается до того, что есть. `from-treasury: false` — призы новыми деньгами.
- Победители объявляются в чате и в Discord, каждый получает личное сообщение. `commands` — дополнительные команды за место (ранг, предмет).
- Мест сколько чисел в `rewards`; можно добавить свои периоды (например `day: {days: 1, ...}`).
- Первый период начинается при запуске сервера с 1.2.1; первая недельная выдача — через 7 дней.
- Админы с `ibeconomy.top.exempt` и скрытые игроки в топ не попадают.

```yaml
top-rewards:
  enabled: true
  by: earned            # earned | balance
  from-treasury: true
  maps: []              # пусто — все карты
  skip-maps: [hub]
  periods:
    week:
      days: 7
      rewards: [5000, 3000, 1000]   # 1, 2, 3 место; больше чисел — больше мест
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:
        - ["lp user %player% parent addtemp top1 30d"]   # 1 место
```

Команды: `/toprewards` — периоды, призы и сколько осталось (всем); `/toprewards payout week` — выдать призы недели сейчас и начать новую неделю (админ). Плейсхолдер: `%ibeco_toprewards_week_left%` — сколько осталось до недельной выдачи.

### Пополнение казны

`/treasury add <сумма> [валюта] [карта]` — админ кладёт деньги в казну, например на первые призы или для тестов. Игроки так не могут. Пример: `/treasury add 20000 dollars anarchy`. Казна общих валют теперь показывается как «весь сервер», а не «-».


## Что нового в 1.2.0

Замените jar и перезапустите сервер. 13 новых разделов сами добавятся в конец `config.yml`, ваши настройки остаются. Всё выключается через `enabled: false`. **Выключено по умолчанию:** заработок, подоходный налог, промокоды. Остальное включено, но ничего не делает, пока вы это не настроите (маршруты, регионы, цели).

<p align="center"><img src="images/headers/new-1.2.0.png" alt="Новое в 1.2.0" width="900"></p>

### Сезоны и зал славы

Вайп карты — по-прежнему одна команда: `/ibeconomy reset dollars anarchy 0` (или `all` — все карты). Теперь перед вайпом:

- делается резервная копия **всех** балансов (`backups/`, вернуть — `/ibeconomy restore <файл>`);
- топ карты (`seasons.keep-top`, по умолчанию 10) сохраняется как сезон — сезон 1, 2, 3...

Старые топы: `/halloffame anarchy` (последний сезон), `/halloffame anarchy 2` или `/baltop anarchy season 1`. Плейсхолдеры: `%ibeco_season_anarchy%` (номер последнего сезона), `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%` (топ последнего сезона).

### Перевод денег между картами

`/mapmoney` — открытые маршруты и комиссии. `/mapmoney survival 5000` — перевести 5000 с текущей карты на Survival, `/mapmoney anarchy virus 5000` — с любой карты. Комиссия идёт в казну.

```yaml
map-transfer:
  no-return: true     # после Anarchy → Survival перевести Survival → Anarchy этому игроку нельзя никогда
  once: false         # true — каждый маршрут только один раз
  min: 100
  daily-limit: 0      # 0 — без лимита
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: anarchy, to: virus, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" — любая карта
```

Нет маршрута — нет перевода. С `no-return: true` деньги не погонять туда-сюда: кто перевёл Anarchy → Survival, тот уже не переведёт Survival → Anarchy.

### Магазин регионов (WorldGuard)

Нужен WorldGuard 7. Создайте регион как обычно (`//wand`, `/rg define house1`) и выставьте его:

- `/realty add house1 sale 50000` — продажа навсегда;
- `/realty add house1 rent 5000 7` — аренда на 7 дней за 5000 (продлить: `/realty extend house1`);
- `/realty add house1 sale 50000 rubies` — за другую валюту.

Цена — в деньгах той карты, где регион: дом на Virus покупается за деньги Virus (перевести туда деньги — `/mapmoney`). Игрокам: `/realty` — меню, `/realty list` — список в чате с кнопками **[Купить]** / **[Арендовать]**, `/realty buy|rent|extend <регион>`, `/realty my`, `/realty info <регион>`, `/realty sell <регион>` (продать обратно за `sell-back-percent`, по умолчанию 50%), `/realty tp <регион>`. Если стоите в регионе, имя можно не писать.

Покупатель становится владельцем региона в WorldGuard (участники очищаются). Кончилась аренда — регион снова свободен; за `warn-hours` (24) часа владельцу приходит напоминание. `max-owned` — сколько регионов у одного игрока (3). Админ: `/realty free <регион>` — выселить, `/realty remove <регион>` — снять с продажи. Деньги идут в казну.

<p align="center"><img src="images/screenshots/39-realty-house.png" alt="/realty add house1 sale 50000" width="640"><br><sub>/realty add house1 sale 50000</sub></p>

<p align="center"><img src="images/screenshots/41-realty-menu.png" alt="/realty" width="380"><br><sub>/realty</sub></p>

<p align="center"><img src="images/screenshots/40-realty-list-info.png" alt="/realty list · /realty info house1" width="600"><br><sub>/realty list · /realty info house1</sub></p>

### Заработок: мобы и руда

`earnings.enabled: true` — деньги за убийство мобов и добычу руды, цены в `mobs` и `ores`. Начисляется раз в минуту одной строкой истории, в action bar видно `+2 (zombie)`.

- `maps` — где платить (пусто — везде), `disabled-maps` — где никогда (по умолчанию Survival);
- `ores-only-in-mines: true` — руда оплачивается только в шахтах;
- защита от абуза: не платят мобы со спавнеров и из яиц, поставленные игроком блоки, шёлковое касание, творческий режим; `hourly-cap` (2000) — максимум в час;
- мобофермы: `chunk-kill-limit` (30) мобов в одном чанке за `chunk-window-minutes` (10) минут — ферма или AFK-гринд на одном месте быстро перестают платить, обычная охота платит; мобы от разведения, големы и слизни от деления тоже не платят;
- `vip-bonus-percent` для права `ibeconomy.earn.vip`.

Продать добытую руду и лут с мобов за деньги — `/sell` (раздел `sell`, цены по картам в `prices.yml`) или таблички `[Sell]`.

### Шахты с обновлением руды

Зона, которая сама заново заполняется рудой — например, шахта на хабе анархии.

1. Выделите место — любым способом: `/ibmine wand` даёт золотой топорик (ЛКМ по блоку — угол 1, ПКМ — угол 2); или топорик WorldEdit `//wand` — его выделение подхватится само; или `/ibmine pos1` и `/ibmine pos2` (блок, на который смотрите), если топорики не используете;
2. `/ibmine create hub` — стандартная шахта со смешанной рудой из `mines.default-blocks` в config.yml (камень, уголь, железо, золото, алмазы);
   `/ibmine create iron iron_ore` — только железо, 100%; `/ibmine create ores iron_ore gold_ore` — пополам; `/ibmine create mix stone:70 iron_ore:30` — свои доли; руды из модов тоже: `/ibmine create rubies modid:ruby_ore`;
3. `/ibmine set hub diamond_ore 10`, `/ibmine unset hub coal_ore` — поменять состав потом (вес = доля);
4. `/ibmine interval hub 15` — обновлять каждые 15 минут, `/ibmine percent hub 70` — или когда выкопано 70%;
5. `/ibmine reset hub`, `/ibmine info hub`, `/ibmine list`, `/ibmine delete hub`.

Примеры — по одной руде на шахту (перед каждой выделяйте новое место; первое слово после `create` — имя шахты):

```
/ibmine create iron iron_ore
/ibmine create gold gold_ore
/ibmine create emerald emerald_ore
/ibmine create diamond diamond_ore
/ibmine create diamondblock diamond_block
/ibmine create iron2 stone:70 iron_ore:30
/ibmine interval iron 15
```

**Режим копии — шахта, нарисованная вручную.** Расставьте блоки так, как хотите (любые, из модов тоже), выделите место и напишите `/ibmine create hub copy`. Плагин запомнит каждый блок там, где он стоит, и каждое обновление вернёт ту же картинку: руда на тех же местах, камень на тех же местах. Поменяли рисунок — перестройте и напишите `/ibmine copy hub`, новый вид сохранится. Копия хранится в `mines/<имя>.copy`. Сохраняются только блоки, без содержимого сундуков. `/ibmine set` к шахтам-копиям не применяется.

Создавать шахты могут только админы (`ibeconomy.mine.admin`, op) — у игроков топорик ничего не делает.

Игроков внутри поднимает наверх. Шахты хранятся в `mines.yml`. Плейсхолдеры: `%ibeco_mine_hub_reset%` (до обновления), `%ibeco_mine_hub_left%` (сколько % осталось).

<p align="center"><img src="images/screenshots/43-mine-mixed.png" alt="/ibmine create hub" width="640"><br><sub>/ibmine create hub</sub></p>

<p align="center"><img src="images/screenshots/44-mine-diamond-blocks.png" alt="/ibmine create diamondblock diamond_block" width="640"><br><sub>/ibmine create diamondblock diamond_block</sub></p>

<p align="center"><img src="images/screenshots/45-mine-info.png" alt="/ibmine info diamondblock" width="600"><br><sub>/ibmine info diamondblock</sub></p>

### Подоходный налог

`income-tax.enabled: true`, `percent: 5` — 5% выбранных доходов уходит в казну. `types` — какие доходы: по умолчанию `EARN, SELL, SIGN_SELL`; ещё `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, INTEREST`... `min-income`, `disabled-maps`. Без налога: `ibeconomy.tax.exempt`.

### Сбор на цель сервера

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

Или прямо в игре, без config.yml: `/goal create fountain 100000 Фонтан на спавне`, потом `/goal addcmd fountain broadcast Фонтан построен!` (сохраняется в `goals.yml`; `/goal delete fountain` — удалить).

`/goal` — полоски прогресса, `/goal give fountain 500` — вложить. Набрали сумму — всем сообщение и выполняются команды. `/goal reset fountain` — начать заново. Плейсхолдеры: `%ibeco_goal_fountain_percent%`, `_collected`, `_target`, `_left`, `_name`, `_mine` (+ `_formatted`/`_short`).

### Реферальная система

Новичок пишет `/referral <кто пригласил>` в первые `claim-within-minutes` (60) минут. Когда новичок наиграет `required-minutes` (120), награду получают оба: `reward-referrer` (500) и `reward-invitee` (250), плюс `commands`. Аккаунты с одного IP не могут приглашать друг друга (`block-same-ip`), одному игроку засчитывается до `max-per-player` (20) приглашений. `/referral` — сколько вы пригласили. Плейсхолдеры: `%ibeco_referrals%`, `%ibeco_referrals_paid%`.

### Страховка

`/insurance` — статус и цена, `/insurance buy 7` — застраховаться на 7 дней (`price-per-day` 100, до `max-days` 30). Пока страховка действует, при смерти деньги не теряются (раздел `death-loss`) или теряется меньше — `cover-percent`. Плейсхолдеры: `%ibeco_insurance%` (сколько осталось), `%ibeco_insured%`.

### Займы между игроками

- `/lend Steve 1000 10 7` — предложить Steve 1000 под 10% на 7 дней (вернёт 1100);
- `/lend accept` · `/lend deny` — заёмщик отвечает (2 минуты);
- `/lend` — мои долги и кто должен мне, `/lend repay [номер] [сумма]` — вернуть, можно частями.

После срока долг сам списывается с денег должника (сколько есть), и пока он не вернёт всё, переводы ему закрыты. Ограничения: `max-active-per-borrower` (3 — нельзя набрать у 30 человек), `max-percent` (30), `max-days` (14), `min-amount`, `max-amount`. Плейсхолдеры: `%ibeco_debt%`, `%ibeco_lent%`.

<p align="center"><img src="images/screenshots/42-insurance-loans.png" alt="/insurance buy 30 · /lend · /lend repay" width="600"><br><sub>/insurance buy 30 · /lend · /lend repay</sub></p>

### Защита от твинков

Плагин запоминает последние IP каждого игрока. Когда деньги или вещи идут между аккаунтами, которые заходили с одного IP (`/pay`, `/trade`, `/lend`, `/referral`):

- `mode: notify` (по умолчанию) — проходит, админам с `ibeconomy.protection.alerts` приходит сообщение;
- `mode: block` — запрещено.

`checks` — что проверять. Не проверяется: `ibeconomy.alts.bypass`. Все случаи пишутся в `admin-actions.log`.

### Промокоды (готовы, выключены)

```yaml
promo-codes:
  enabled: true
  codes:
    START2027: {amount: 500, uses: 100, per-player: 1, expires: "2027-01-31"}
```

`/promo START2027`. У кода ещё могут быть `currency`, `permission` и `commands`.

### Меню для Bedrock

С Geyser + Floodgate игроки с телефонов и консолей видят все меню плагина — банк, `/pay`, топ, магазины, регионы, админ-меню — как форму с кнопками. Ничего настраивать не нужно; без Floodgate ничего не меняется. Выключить: `bedrock-menus.enabled: false`.

## Что нового в 1.1.5

Замените jar и перезапустите сервер. Новый раздел `join-message` сам допишется в `config.yml` и будет **включён**.

- **Приветствие при входе.** Когда игрок заходит (с AuthMe — после `/login`), он видит свою голову из квадратиков и рядом: деньги на каждой карте, рубины и другие общие валюты, вклад в банке, место в топе, непогашенный кредит, награду дня и кнопки **[Банк] [Награда] [История]**. Текст — на языке из `language`, все 10 языков.
- **Карты без денег не показываются.** `hide-maps` (по умолчанию `hub, lobby, spawn`) не выводятся никогда, `maps` — выбрать карты вручную, `hide-empty-maps: true` — не показывать карты, где у игрока ничего нет.
- **Голова:** картинка 8×8 по ссылке `head.url` (mc-heads.net по нику). Если не загрузилась — лицо Стива; `head.enabled: false` — только текст.
- **Награда дня — на нужную карту.** В хабе `/daily` показывает кнопки с картами, и игрок выбирает, куда получить награду; `/daily <карта>` — сразу на карту. Хаб: `daily.hub-maps` (по умолчанию `hub, lobby, spawn`); куда можно: `daily.reward-maps` (пусто — все карты из `world-groups`).
- `/ibeconomy welcome [игрок]` — посмотреть приветствие без перезахода.
- **Новые плейсхолдеры:** `%ibeco_balances%` / `%ibeco_balances_<валюта>%` — деньги на всех картах одной строкой (`Выживание: $12,450 · Анархия: $3,120`), `%ibeco_bank%` / `%ibeco_bank_<карта>%` — вклад в банке. `%ibeco_balances%` работает и при `join-message.enabled: false`. Карты: `join-message.maps` (пусто — все карты из `world-groups`) без `join-message.hide-maps`; названия — из `group-names`; карты с нулём тоже показываются.

<p align="center"><img src="images/screenshots/36-join-greeting.png?v=2" alt="Приветствие при входе" width="640"><br><sub>Приветствие при входе</sub></p>

<p align="center"><img src="images/screenshots/37-daily-map-choice.png" alt="В хабе /daily спрашивает, на какую карту получить награду" width="640"><br><sub>В хабе /daily спрашивает, на какую карту получить награду</sub></p>

**Стоит CMI?** CMI тоже приветствует игроков (`Motd: welcomeMessage` в `plugins/CMI/config.yml`); при запуске IB Economy напомнит об этом в консоли. Оставьте одно приветствие:

- приветствие IB Economy — в `config.yml` CMI поставьте `Motd: none` и выполните `/cmi reload`; если `joinServer` в `plugins/CMI/Settings/EventCommands.yml` выполняет `cmi ctext ...`, поставьте там тоже `Enabled: false`;
- приветствие CMI — поставьте `join-message.enabled: false` и вставьте плейсхолдеры IB Economy в текст `welcomeMessage` в `plugins/CMI/CustomText.yml`, например:

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## Что нового в 1.1.4

Замените jar и перезапустите сервер. `config.yml` обновится сам: в `update-check` старое `interval-hours` станет `interval-seconds` и добавится `github-fallback`, остальные ваши настройки останутся.

- **Проверка обновлений работает на большем числе серверов.** Spigot опрашивается так же, как это делают другие плагины; в 1.1.2–1.1.3 на некоторых ядрах (например, Youer) запрос мог молча не проходить, и уведомление не появлялось.
- **GitHub Releases как запасной вариант.** Если Spigot не ответил, плагин проверяет GitHub Releases (`github-fallback: true`); кнопка [Скачать] тогда ведёт на GitHub.
- **Ошибки видны.** Если проверка не удалась, причина (код ответа или ошибка) один раз пишется в консоль, а когда всё снова работает — строка об этом.
- **`/ibeconomy update`** — проверить прямо сейчас и увидеть ответ (работает даже при `enabled: false`).
- **Интервал в секундах:** `interval-seconds` (минимум 60): `600` = 10 минут, `1800` = 30 минут, `3600` = 1 час (по умолчанию), `10800` = 3 часа. Проверка включена сразу, даже если раздела нет в `config.yml`.
- **Меню админа:** в балансах игрока есть кнопка **← Назад** к списку игроков, а в истории операций, открытой оттуда, — кнопка «Назад» к балансам.

## Что нового в 1.1.2

У каждой функции свой раздел в `config.yml` со строкой `enabled: true/false`. После обновления новые разделы **дописываются в конец вашего config.yml автоматически**, новые тексты — в `lang/*.yml`. Перезапустите сервер полностью (не `/reload`).

| Функция | Раздел `config.yml` | По умолчанию | Команды |
|---|---|---|---|
| Безопасный обмен: общее окно для вещей и денег, подтверждают оба, вещи возвращаются при закрытии или выходе | `trade` | вкл | `/trade <игрок>` |
| Таблички магазина как в EssentialsX: `[Buy]`, `[Sell]` (сервер) и `[Trade]` (магазин игрока на сундуке) | `signs` | вкл | — |
| Меню `/pay`: головы игроков → сумма → подтверждение | `pay-menu` | вкл | `/pay` |
| Плавающие цены `/sell`: падают, когда предмет много продают, и восстанавливаются каждый час | `sell.floating` | выкл | `/worth` |
| Пополнение донат-валюты с сайта (только консоль) | `donations` | вкл | `ibtopup` |
| Голограммы топа: самые богатые, заработали больше всех за неделю, за день | `holograms` | вкл | `/ibholo` |
| Публичная страница топа для игроков, свой порт 8156 | `public-top` | вкл | — |
| Проверка обновлений: в консоль и админам при входе приходит сообщение о новой версии со ссылкой на загрузку (Spigot, а если он не ответил — GitHub Releases). Проверить вручную: `/ibeconomy update` | `update-check` | вкл | — |
| Приветствие при входе: голова, деньги на каждой карте (без хаба), банк, топ, кредит, награда дня и кнопки. Проверить: `/ibeconomy welcome` | `join-message` | вкл | — |
| Графики в веб-панели: день, неделя, месяц, полгода | `stats` | вкл | веб-панель |
| Импорт из CMI, XConomy, TheNewEconomy | — | — | `/ibe import cmi\|xconomy\|tne` |

**Таблички магазина.** 1-я строка — `[Buy]`, `[Sell]` или `[Trade]`; 2-я — количество; 3-я — id предмета (`diamond`) или `hand` (предмет из руки, с чарами и названием); 4-я — цена, для `[Trade]` `B 100 : S 60` (цена покупки и продажи). После цены можно указать валюту: `100 rubies`. `[Trade]` ставится на сундук или бочку: ПКМ — купить из него, ЛКМ — продать в него, деньги получает владелец. Чужой сундук магазина нельзя открыть, сломать, взорвать или опустошить воронкой.

**Пополнение с сайта.** В магазине (Tebex, EasyDonate, свой сайт) укажите консольную команду `ibtopup {player} {amount} {payment_id}`. Сайт продаёт только валюту; ранги и наборы игрок покупает в игре в `/donateshop`. Выполнить команду может только консоль или RCON (`donations.console-only: true`); право `ibeconomy.topup` не выдано никому, даже OP. Можно включить бонус от суммы (`donations.bonus`) и объявление в чат.

**Голограммы.** Встаньте в нужное место и выполните `/ibholo create <имя> top`, `week` или `day`, можно с валютой и картой: `/ibholo create spawn top dollars survival`. Есть `move`, `delete`, `list`, `refresh`. Плагин голограмм не нужен (TextDisplay); голограммы сохраняются в `holograms.yml` и обновляются раз в минуту. Неделя считается с понедельника, день — с полуночи; какие операции считаются заработком — в `holograms.earn-types`. Карта может быть любой, не только та, где вы стоите: поставьте в хабе голограмму с топом анархии — `/ibholo create anarchy_top top anarchy`, или смените карту у готовой — `/ibholo set <имя> map <карта>` (`here` — карта, где голограмма стоит). Валюту и карту можно писать в любом порядке. С 1.1.3 ограничений нет: ставьте сколько угодно голограмм любых видов на любых картах. Имя можно не писать — `/ibholo create top` назовёт её `top-1`, `top-2` и так далее; занятое имя больше не переносит старую голограмму, а предлагает свободное. Все голограммы обновляются каждую минуту (`refresh-minutes`). Переводы между игроками (`/pay`, `/trade`, таблички `[Trade]`) заработком не считаются; чтобы считать их, добавьте `PAY_IN` в `earn-types`.

**Публичная страница топа.** Работает сама по себе, без админ-панели: `http://<ip-сервера>:8156/` — топ за всё время, неделю и день, вкладки валют и карт, головы игроков. Чтобы дать ссылку игрокам, откройте порт у хостинга; `public-top.enabled: false` — выключить.

## Что нового в 1.1

У каждой функции ниже свой раздел в `config.yml` со строкой `enabled: true/false`; выключенная функция не регистрирует команд и ничего не делает. После обновления с 1.0 новые разделы **дописываются в конец вашего config.yml автоматически** (ваши настройки и комментарии не трогаются). Поменяйте значения и выполните `/ibeconomy reload`.

| Функция | Раздел `config.yml` | По умолчанию | Команды |
|---|---|---|---|
| Казна сервера: собирает налоги и комиссии, из неё платятся призы и кредиты | `treasury` | вкл | `/treasury` |
| Налог на богатство: процент с суммы выше порога | `wealth-tax` | выкл | — |
| Налог за неактивность для тех, кто не заходил N дней | `inactive-tax` | выкл | — |
| Кредиты с процентами, сроком, штрафом за просрочку и запретом переводов | `loans` | выкл | `/loan` |
| Срочные вклады: деньги заперты на N дней под больший процент | `term-deposits` | выкл | `/termdeposit` |
| Отмена любой операции по номеру из истории | `undo` | вкл | `/eco undo <номер>` |
| Статистика экономики: сколько денег создано и изъято, по типам | `stats` | вкл | `/eco stats [дни]`, веб-панель |
| Потеря денег при смерти на выбранных картах (убийце, чеком или в казну) | `death-loss` | выкл | — |
| Награды за голову игроков | `bounty` | выкл | `/bounty` |
| Ежедневная награда с бонусом за серию и множителями по правам | `daily` | вкл | `/daily` |
| Лотерея со своим банком на каждой карте | `lottery` | выкл | `/lottery` |
| Монетка между двумя игроками | `coinflip` | выкл | `/coinflip` |
| Продажа предметов серверу, цены по картам в `prices.yml`, лимит в сутки | `sell` | выкл | `/sell`, `/worth` |
| Магазин за донат-валюту из `shop.yml` | `donation-shop` | выкл | `/donateshop` |
| Регулярные платежи: аренда привата по числу блоков, взнос VIP | `subscriptions` | выкл | `/subscriptions` |
| Физические монеты с учётом выпуска против дюпа | `coins` | выкл | `/coins` |
| Казна клана или города (любой плагин кланов через PlaceholderAPI) | `clans` | выкл | `/clanbank` |
| Команды бота Discord через DiscordSRV | `discord-bot` | выкл | `!balance`, `!top` |
| ActionBar и звук при поступлении денег | `notifications` | вкл | — |
| Лимит переводов в сутки по каждой валюте | `pay-limit` | выкл | — |

Ещё нового: именные чеки `/withdraw <сумма> [валюта] <игрок>` (`banknotes.personal`), названия карт на разных языках в `group-names` (`survival_group: {en: Survival, ru: Выживание}`), `network.run-global-tasks` (в сети налоги, лотерею и вклады считает только один сервер), `/ibe open <игрок> <меню>` для NPC и голограмм (Citizens, FancyNpcs, DecentHolograms: выполнять как команду консоли) и `#номер` в начале каждой строки истории для `/eco undo`.

**Не путать:** **чек** (`/withdraw`, с 1.0, включён) — бумажка с суммой, обналичивается один раз правым кликом; **монетка** (`/coinflip`, выключена) — не предмет, а игра: ставка 50 на 50 между двумя игроками; **физические монеты** (`/coins`, выключены) — деньги в виде золотых предметов (1, 10, 100), которые складываются в стаки. Именные чеки включены по умолчанию (`banknotes.personal: true`).

## Команды

### Игроки

| Команда | Алиасы | Что делает | Право |
|---|---|---|---|
| `/balance [игрок] [валюта]` | `bal`, `money` | Баланс на текущей карте; с валютой — на всех картах | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <игрок> <сумма> [валюта]` | | Перевод. Крупные суммы требуют подтверждения | `ibeconomy.pay` |
| `/pay * <сумма>` | | Перевести каждому игроку онлайн | `ibeconomy.pay.all` |
| `/baltop [валюта] [карта] [страница] [text]` | `balancetop`, `moneytop` | Самые богатые (меню или чат). В любом порядке: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — в чат вместо меню | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Принимать или не принимать переводы | `ibeconomy.paytoggle` |
| `/withdraw <сумма> [валюта]` | `banknote` | Выписать чек | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <сумма\|all>\|upgrade\|info]` | | Банк; без аргументов открывает меню | `ibeconomy.bank` |
| `/exchange <из> <в> <сумма>` | `convert` | Обмен валют | `ibeconomy.exchange` |
| `/payrequest <игрок> <сумма> [валюта]` | `requestmoney` | Попросить оплату (кнопки «Оплатить» / «Отклонить») | `ibeconomy.payrequest` |
| `/history [валюта] [страница]` | `transactions` | Своя история операций в меню | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Общие счета: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Команда дополнительной валюты (задаётся в её файле) | `ibeconomy.balance` |
| `/withdraw <сумма> [валюта] <игрок>` | | Именной чек: обналичить может только этот игрок | `ibeconomy.banknote.personal` |
| `/loan [take <сумма>\|repay [сумма\|all]]` | `credit` | Кредит | `ibeconomy.loan` |
| `/termdeposit [open <план> <сумма>\|close <номер>]` | `term` | Срочные вклады | `ibeconomy.termdeposit` |
| `/daily` | `reward` | Ежедневная награда | `ibeconomy.daily` |
| `/lottery [buy [кол-во]]` | `lotto` | Лотерея | `ibeconomy.lottery` |
| `/bounty [list\|set <игрок> <сумма>\|<игрок>]` | `hunt` | Награды за голову | `ibeconomy.bounty` |
| `/coinflip <игрок> <сумма>` · `accept\|deny <игрок>` | `cf` | Монетка | `ibeconomy.coinflip` |
| `/sell [hand\|all\|<предмет>]` · `/worth [предмет]` | | Продать предметы серверу, узнать цены | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop` | `dshop` | Магазин за донат | `ibeconomy.shop` |
| `/subscriptions` | `subs` | Свои регулярные платежи | `ibeconomy.subscriptions` |
| `/coins withdraw <сумма>` · `deposit [hand\|all]` | `coin` | Физические монеты | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <сумма>]` | `cbank` | Казна клана (снимать — только лидер) | `ibeconomy.clanbank` |
| `/pay` |  | Без аргументов: меню с головами игроков онлайн → сумма → подтверждение | `ibeconomy.pay` |
| `/trade <игрок>` · `accept` · `deny` | `ibtrade` | Безопасный обмен вещами и деньгами | `ibeconomy.trade` |
| `/halloffame <карта> [сезон]` · `/baltop <карта> season [n]` | `hof`, `seasons` | Топ прошлых сезонов | `ibeconomy.halloffame` |
| `/mapmoney [<откуда>] <куда> <сумма>` | `movemoney` | Перевести свои деньги на другую карту (комиссия, в одну сторону) | `ibeconomy.mapmoney` |
| `/realty [list\|buy\|rent\|extend\|my\|info\|sell\|tp] <регион>` | `estate`, `houses` | Купить или арендовать регион WorldGuard | `ibeconomy.realty` |
| `/goal` · `give <цель> <сумма>` | `goals`, `crowdfund` | Цели сервера | `ibeconomy.goal` |
| `/referral <игрок>` | `ref`, `invitedby` | Указать, кто пригласил | `ibeconomy.referral` |
| `/insurance [buy <дни>]` | `insure` | Страховка от потери денег при смерти | `ibeconomy.insurance` |
| `/lend <игрок> <сумма> <процент> <дни>` · `accept` · `deny` · `repay` · `list` | `p2ploan` | Займы между игроками | `ibeconomy.lend` |
| `/promo <код>` | `promocode` | Активировать промокод | `ibeconomy.promo` |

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
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Импорт балансов (CMI, XConomy и TNE — из их базы SQLite) |
| `/ibeconomy hide\|unhide <игрок>` | Скрыть игрока из топа |
| `/ibeconomy menu` | Меню админа: игроки → балансы, клик — выдать или забрать; «← Назад» — к списку игроков |
| `/ibeconomy update` | Проверить новую версию прямо сейчас |
| `/ibeconomy welcome [игрок]` | Показать приветствие при входе |
| `/ibeconomy backup` · `backups` · `restore <файл>` | Резервные копии |
| `/ibeconomy freeze\|unfreeze <игрок>` · `frozen` | Защита: заморозить деньги игрока |
| `/ibeconomy confirm` · `cancel` | Подтвердить или отменить вайп, импорт или восстановление |
| `/eco undo <номер>` | Отменить операцию (`#номер` из `/eco history`); перевод возвращается отправителю. `/eco undo <игрок>` покажет последние операции игрока; строки `/eco history` кликабельны |
| `/eco stats [дни]` | Статистика экономики: итоги, сколько денег создано и изъято по типам |
| `/treasury` · `give <игрок> <сумма> [валюта] [карта]` · `take <сумма> [валюта] [карта]` · `add <сумма> [валюта] [карта]` | Казна сервера |
| `/toprewards` | Награды за топ: периоды, призы, сколько осталось |
| `/toprewards payout <период>` | Выдать награды за топ сейчас и начать новый период |
| `/privat` · `info` · `add\|remove <игрок>` · `list` · `view` · `menu` · `toggle` | Приваты блоками |
| `/privat repair` · `upgrade` · `shield <часы>` · `hide` · `effects` · `shop` · `sethome` | Приват: починка, щит, скрытый приват, эффекты, магазин |
| `/phome [n]` · `/privat home [n]` | Телепорт в свой приват |
| `/privat give <игрок> <вид> [кол-во]` · `delete` · `list <игрок>` | Админ: приваты |
| `/lottery draw` | Разыграть лотерею сейчас |
| `/loan info <игрок>` · `forgive <игрок>` | Посмотреть или списать кредит игрока |
| `/ibeconomy open <игрок> <top\|history\|bank\|shop\|команда...>` | Открыть меню игроку (NPC, голограмма, кнопка) |
| `/ibholo create [имя] top\|week\|day [валюта] [карта]` · `move` · `delete` · `list` · `refresh` | Голограммы топа любой карты (также `/ibe holo`); `/ibholo set <имя> map\|currency\|type\|size <значение>` меняет готовую |
| `ibtopup <игрок> <сумма> [номер-платежа]` | Пополнение доната из консоли или с сайта; один номер платежа не выдаётся дважды |
| `/ibeconomy reset ...` (1.2.0) | Перед вайпом: резервная копия всех балансов и топ карты сохраняется как сезон |
| `/realty add <регион> sale <цена> [валюта] [мир]` · `add <регион> rent <цена> <дни> ...` · `remove\|free <регион>` | Выставить регионы WorldGuard, снять, выселить |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Шахты с обновлением руды |
| `/goal create <id> <сумма> [название]` · `addcmd <id> <команда>` · `clearcmd` · `delete` · `reset <цель>` | Запустить цель сервера из игры (goals.yml), добавить команды, удалить, начать заново |

Вместо `/ibeconomy` можно писать `/ibe` или `/ibeco`. Каждое действие админа записывается в `admin-actions.log`.

<p align="center"><img src="images/screenshots/38-baltop-text.png" alt="/baltop anarchy text — топ одной карты в чате" width="640"><br><sub>/baltop anarchy text — топ одной карты в чате</sub></p>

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
| `ibeconomy.banknote.personal` | все | Именные чеки |
| `ibeconomy.loan` · `termdeposit` · `daily` · `lottery` · `bounty` · `coinflip` | все | Команды игроков 1.1 |
| `ibeconomy.sell` · `worth` · `shop` · `subscriptions` · `coins` · `clanbank` | все | Команды игроков 1.1 |
| `ibeconomy.eco.undo` · `eco.stats` | op | `/eco undo`, `/eco stats` |
| `ibeconomy.treasury` · `treasury.manage` | op | Смотреть казну и управлять ею |
| `ibeconomy.loan.admin` · `lottery.admin` | op | `/loan info\|forgive`, `/lottery draw` |
| `ibeconomy.open` | op | `/ibeconomy open` |
| `ibeconomy.tax.exempt` | никто | Без налога на богатство |
| `ibeconomy.deathloss.exempt` | никто | Без потери денег при смерти |
| `ibeconomy.bounty.exempt` | никто | За голову нельзя назначить награду |
| `ibeconomy.bypass.paylimit` | никто | Без лимита переводов в сутки |
| `ibeconomy.daily.vip` · `daily.premium` | никто | Множители ежедневной награды (`daily.multipliers`, можно добавить любое право) |
| `ibeconomy.trade` | всем | `/trade` |
| `ibeconomy.sign.use` | всем | Пользоваться табличками магазина |
| `ibeconomy.sign.create.trade` | всем | Создать свою табличку `[Trade]` |
| `ibeconomy.sign.create.buy` · `sign.create.sell` | op | Создавать серверные таблички `[Buy]` и `[Sell]` |
| `ibeconomy.sign.create.sellall` | op | Создавать таблички `[SellAll]` (продать всё одним кликом) |
| `ibeconomy.sign.admin` | op | Открывать и ломать чужие сундуки и таблички магазинов |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.update.notify` | op | Сообщение о новой версии IB Economy при входе |
| `ibeconomy.topup` | никому | `ibtopup` от игрока (только при `donations.console-only: false`); консоли право не нужно |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | всем | Команды игроков 1.2.0 и заработок |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | всем | `/toprewards` (1.2.1) |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | всем | приваты, `/phome` |
| `ibeconomy.privat.admin` | op | выдать, удалить, открыть и сломать любой приват |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | никому | больше приватов: `privat.limit.5` — 5 на карте |
| Любое право из `playtime-rewards.rewards.<имя>.permission` (пример `ibeconomy.reward.vip`) | никому | Эта награда за онлайн (при `mode: best` — самая большая) |
| `ibeconomy.earn.vip` | никому | Прибавка к деньгам за мобов и руду (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | никому | Защита от твинков не проверяет |
| `ibeconomy.realty.unlimited` | никому | Без лимита регионов |
| `ibeconomy.referral.late` | никому | `/referral` после `claim-within-minutes` |

`ibeconomy.protection.alerts` (op) получает и сообщения о твинках; `ibeconomy.tax.exempt` освобождает и от подоходного налога.

Все админские права 1.1 входят в `ibeconomy.admin`. Примеры для LuckPerms: `/lp group default permission set ibeconomy.coinflip false` (выключить команду игрокам), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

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
| `%ibeco_treasury%` · `%ibeco_treasury_<валюта>[_<карта>]%` | Деньги в казне |
| `%ibeco_toprewards_<период>_left%` | Сколько осталось до выдачи наград за топ (`week`, `month`) |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Приваты: сколько, лимит, идёт ли рейд |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | Приват, где стоит игрок |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Кредит: долг, сколько осталось, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Срочные вклады: количество и сумма |
| `%ibeco_bounty%` | Награда за голову игрока |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Ежедневная награда |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Лотерея |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Казна клана |
| `%ibeco_pay_left[_<валюта>]%` | Сколько ещё можно перевести сегодня |
| `%ibeco_balances%` · `%ibeco_balances_<валюта>%` | Деньги на всех картах одной строкой (без `join-message.hide-maps`) |
| `%ibeco_bank%` · `%ibeco_bank_<карта>%` | Вклад в банке |
| `%ibeco_season_<карта>%` · `%ibeco_hof_<карта>_<место>_name%` · `_value` | Сезоны: номер последнего; топ последнего сезона |
| `%ibeco_mine_<шахта>_reset%` · `%ibeco_mine_<шахта>_left%` | Шахта: до обновления, сколько % осталось |
| `%ibeco_earned_hour%` | Заработано на мобах и руде за этот час |
| `%ibeco_goal_<цель>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Цель сервера |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Приглашено, засчитано |
| `%ibeco_insurance%` · `%ibeco_insured%` | Страховка: сколько осталось, `true/false` |
| `%ibeco_debt%` · `%ibeco_lent%` | Должен игрокам, должны вам |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Свои регионы, свободные объявления |

К денежным плейсхолдерам можно добавить `_formatted` и `_short` в конце.

## Настройки

**Каждая настройка подробно разобрана в [справочнике по настройкам](CONFIG.ru.md)** — по разделам, со значениями по умолчанию: `config.yml`, файлы валют, `prices.yml` и `shop.yml`.

Донат-магазин выдаёт донатную валюту консольной командой, например `rubies give {name} 100` или `eco give {name} 100 rubies order:{id}`.

## Веб-панель

Поставьте `web-panel.enabled: true` и перезапустите сервер. Токен создаётся в `plugins/IBEconomy/web-token.txt`. Откройте `http://<сервер>:8765/` и введите токен. Панель только показывает данные и не может менять балансы. Для доступа из интернета поставьте перед ней HTTPS (nginx, Cloudflare Tunnel) или оставьте `bind: 127.0.0.1` и заходите через SSH-туннель.

**Графики (1.1.2).** На странице статистики — графики за день, неделю, месяц и полгода. Отдельная публичная страница топа для игроков описана в разделе «Что нового в 1.1.2».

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
