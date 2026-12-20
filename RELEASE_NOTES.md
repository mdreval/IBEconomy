<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.4.3" alt="IB Economy"></p>

## IB Economy 1.4.3

**English**

The main menu and a fix for recurring payments. Replace the jar and restart: the new `menu` section and texts are added to your files by themselves, nothing else changes.

**Main menu `/ibmenu`** — every feature in one window: bank, term deposits, pay, history, shop, auction, quests, season pass, casino, top, daily reward, mail, realty, exchange, bounties, lottery, insurance, shared accounts, server goals, /sell, events, money between maps, referrals, top prizes, hall of fame. The balance and the map are shown at the top, buttons of disabled features are hidden.
- **Server and client 1.21.6 or newer** — a real Minecraft window (dialog): buttons in columns, and the pay button opens a form with "player" and "amount" fields. No resource pack is needed.
- **Everyone else** (server below 1.21.6, an old client via ViaVersion, Bedrock) — a chest menu with the same buttons.
- Works on Paper, Purpur, Folia, Spigot and hybrids (Youer, Mohist, Arclight).
- The command is `/ibmenu` so it doesn't clash with other plugins; want `/menu`? Set `menu.command: menu` or `menu.aliases: [menu]`.
- **Admin section** — `/ibmenu admin` or the "Admin" button (permission `ibeconomy.menu.admin`): players, give / take / set money (with a form), player history, treasury, holograms, traders, backup, update check, reload. Each button needs its own permission.
- Everything is in `config.yml` → `menu`: `style: auto | dialog | chest`, columns, button width, your own buttons (`action` or `command` with `inputs`), icons, symbols before names (☀ ★ ⛃…), colours, names, permissions, extra lines with placeholders. A resource pack is optional: your own font symbols and items work in names and icons.
- **Feature windows** — on 1.21.6+ the bank (deposit / withdraw with an amount field, upgrade), term deposits (plan from a list + amount), exchange (pair from a list + amount), lottery, insurance, bounties, shared accounts, server goals, daily reward and top open as windows too; `/bank` as well. Screens with items (auction, shop, quests, casino games...) stay chests. `menu.dialog-screens: false` keeps the old menus.
- **Buttons for VIPs only** — `permission: "group.vip"` (or any permission) on a button hides it from players without it. NPCs of other plugins (Citizens, ZNPCs...) open the menu with the console command `ibe open %player% menu`.
- New click action `menu` (holograms, traders, `/ibe open`) and `deposits`.

**Recurring payments (claim rent) are no longer charged in the hub** — on `no-income-maps` (the hub) nothing is charged and no "not paid" message is shown: the payment waits until the player enters a map. New per-plan `maps: [survival]` — which map's balance pays, wherever the player is.

**`/subscriptions` shows the real amount** — the player's total instead of a formula with a raw placeholder (`%griefprevention_claims%` when GriefPrevention is not installed).

**Clickable commands in chat** — every command in the plugin's messages (usage hints, examples, tips) can be clicked: it goes into the chat line up to the first `<argument>`, you finish it and press Enter. `/ibholo templates` — click a template and `/ibholo create <template>` is ready, just press Enter.

**`/ibmenu debug`** (admins) — shows why the menu opens as a window or a chest: server version, client, style. When a chest is opened instead of a window, the reason is written to the console once.

**Русский**

Главное меню и исправление регулярных платежей. Замените jar и перезапустите сервер: новый раздел `menu` и тексты допишутся в ваши файлы сами, остальное не меняется.

**Главное меню `/ibmenu`** — все функции в одном окне: банк, вклады, перевод, история, магазин, аукцион, задания, пропуск, казино, топ, ежедневная награда, почта, недвижимость, обмен, награды за голову, лотерея, страховка, общие счета, цели сервера, /sell, ивенты, деньги между картами, рефералы, призы топа, зал славы. Сверху баланс и карта, кнопки выключенных функций скрыты.
- **Сервер и клиент 1.21.6 или новее** — настоящее окно Minecraft (диалог): кнопки в столбцах, перевод открывает форму с полями «ник» и «сумма». Ресурспак не нужен.
- **Остальные** (сервер ниже 1.21.6, старый клиент через ViaVersion, Bedrock) — меню-сундук с теми же кнопками.
- Работает на Paper, Purpur, Folia, Spigot и гибридах (Youer, Mohist, Arclight).
- Команда `/ibmenu`, чтобы не мешать другим плагинам; хотите `/menu` — `menu.command: menu` или `menu.aliases: [menu]`.
- **Раздел для админов** — `/ibmenu admin` или кнопка «Управление» (право `ibeconomy.menu.admin`): игроки, выдать / снять / установить деньги (с формой), история игрока, казна, голограммы, торговцы, резервная копия, обновления, перезагрузка. У каждой кнопки своё право.
- Всё в `config.yml` → `menu`: `style: auto | dialog | chest`, столбцы, ширина кнопок, свои кнопки (`action` или `command` с `inputs`), значки, символы перед названиями (☀ ★ ⛃…), цвета, названия, права, свои строки с плейсхолдерами. Ресурспак по желанию: свои символы шрифта и предметы работают в названиях и значках.
- **Окна функций** — на 1.21.6+ банк (положить / снять с полем суммы, уровень), вклады (план из списка + сумма), обмен (пара из списка + сумма), лотерея, страховка, награды за голову, общие счета, цели, награда дня и топ тоже открываются окнами; `/bank` тоже. Экраны с предметами (аукцион, магазин, задания, игры казино...) остаются сундуками. `menu.dialog-screens: false` — старые меню.
- **Кнопки только для VIP** — `permission: "group.vip"` (или любое право) у кнопки прячет её от игроков без права. NPC других плагинов (Citizens, ZNPCs...) открывают меню консольной командой `ibe open %player% menu`.
- Новое действие по клику `menu` (голограммы, торговцы, `/ibe open`) и `deposits`.

**Регулярные платежи (аренда привата) больше не списываются в хабе** — на картах `no-income-maps` (хаб) ничего не списывается и не пишет «не оплачено»: платёж ждёт, пока игрок зайдёт на карту. Новая настройка `maps: [survival]` у платежа — с баланса какой карты списывать, где бы игрок ни был.

**`/subscriptions` показывает настоящую сумму** — итог для игрока вместо формулы с «сырым» плейсхолдером (`%griefprevention_claims%`, когда GriefPrevention не установлен).

**Кликабельные команды в чате** — любую команду в сообщениях плагина (подсказки, примеры, советы) можно нажать: она появится в строке чата до первого `<аргумента>`, остаётся дописать и нажать Enter. `/ibholo templates` — клик по шаблону, и `/ibholo create <шаблон>` уже готова, только Enter.

**`/ibmenu debug`** (админы) — показывает, почему меню открывается окном или сундуком: версия сервера, клиент, стиль. Если вместо окна открылся сундук, причина один раз пишется в консоль.
