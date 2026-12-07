<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.3.0" alt="IB Economy"></p>

## IB Economy 1.3.0

**English**

Replace the jar and restart the server. New settings (`holograms`, `traders`) are added to `config.yml` by themselves; your values stay as they are. Holograms you already placed keep working.

Hologram templates
- 20 ready templates: `top`, `week`, `day`, `tops` (pages), `mine`, `goal`, `lottery`, `toprewards`, `halloffame`, `bounties`, `treasury`, `economy`, `exchange`, `realty`, `event` (countdown), `info` (your own lines), `balance`, `daily`, `welcome`, `button`. `/ibholo create [name] <template> [argument]`, `/ibholo templates`.
- Animations: shimmer, gradient, wave, rainbow, pulse, blink, typewriter, scroll; a spinning item on top, background, size. `/ibholo set <name> animation|scale|background|icon|motion|width ...`; all animations off with `holograms.animations: false`.
- Personal holograms: one hologram, every player sees their own balance, streak and name. Any placeholder works, PlaceholderAPI too.
- Clickable holograms and buttons: `/ibholo set <name> click <action>` opens the bank, top, shop, lottery, daily reward, a trader or runs a command. A top opens the top of the map it shows. Exchange, goal, lottery, insurance and bounty clicks send chat buttons that put the command into the chat line (`/exchange rubies dollars `, `/lottery buy 1`...).
- The same hologram can stand in any number of places: a taken name gets a free one (`top-3`).
- Texts, colours and your own templates: `holograms-templates.yml`.

NPC traders (no extra plugins)
- `/ibtrader create <id> [preset|mob]`: a villager (any profession and biome), wandering trader, piglin or another mob that stands still, turns to players and has an animated name.
- Shop for money: buy and sell, stock with restock, daily limits, floating buy price, commands for sale. Villager window: item for item, IB Economy coins as a price. Clerks: banker, exchanger, realtor, lottery seller open their menu.
- 12 presets in `traders.yml`: ore buyer, farmer, fisher, hunter, lumberjack, blacksmith, banker, exchanger, realtor, privat seller, lottery, coin merchant. Bedrock players click them as usual. Traders appear even where WorldGuard forbids mobs (`mob-spawning deny`) and can't be moved or hurt.

Other
- `/ibe open <player> <action>` knows all menus: `bank`, `top`, `shop`, `daily`, `lottery`, `realty`, `exchange`, `trader:<id>`, `command:` / `console:` and more — for NPCs of other plugins.
- New history types `TRADER_BUY` / `TRADER_SELL`; trader sales count in week/day tops and income tax.
- New permissions: `ibeconomy.trader.admin` (op), `ibeconomy.trader.use` (everyone).

**Русский**

Замените jar и перезапустите сервер. Новые настройки (`holograms`, `traders`) добавятся в `config.yml` сами; ваши значения не меняются. Уже поставленные голограммы продолжают работать.

Шаблоны голограмм
- 20 готовых шаблонов: `top`, `week`, `day`, `tops` (страницы), `mine`, `goal`, `lottery`, `toprewards`, `halloffame`, `bounties`, `treasury`, `economy`, `exchange`, `realty`, `event` (обратный отсчёт), `info` (свои строки), `balance`, `daily`, `welcome`, `button`. `/ibholo create [имя] <шаблон> [аргумент]`, `/ibholo templates`.
- Анимации: перелив, градиент, волна, радуга, пульс, мигание, печатная машинка, бегущая строка; вращающийся предмет сверху, фон, размер. `/ibholo set <имя> animation|scale|background|icon|motion|width ...`; все анимации выключаются `holograms.animations: false`.
- Личные голограммы: одна голограмма, каждый видит свой баланс, серию и ник. Работает любой плейсхолдер, и PlaceholderAPI тоже.
- Кликабельные голограммы и кнопки: `/ibholo set <имя> click <действие>` открывает банк, топ, магазин, лотерею, ежедневную награду, торговца или выполняет команду. Топ открывает топ той карты, которую показывает. Клик по обмену, цели, лотерее, страховке и наградам за голову присылает в чат кнопки, которые вставляют команду в строку чата (`/exchange rubies dollars `, `/lottery buy 1`...).
- Одинаковую голограмму можно ставить сколько угодно раз: занятое имя заменяется свободным (`top-3`).
- Тексты, цвета и свои шаблоны: `holograms-templates.yml`.

NPC-торговцы (без сторонних плагинов)
- `/ibtrader create <id> [шаблон|моб]`: житель (любая профессия и биом), странствующий торговец, пиглин или другой моб стоит на месте, поворачивается к игрокам, над головой анимированное имя.
- Магазин за деньги: покупка и продажа, запас с пополнением, дневные лимиты, плавающая цена скупки, продажа команд. Окно жителя: вещь за вещь, монеты IB Economy как цена. Служащие: банкир, меняла, риелтор, продавец лотереи открывают своё меню.
- 12 шаблонов в `traders.yml`: скупщик руды, фермер, рыбак, охотник, лесоруб, кузнец, банкир, меняла, риелтор, продавец приватов, лотерея, торговец за монеты. Игроки Bedrock кликают как обычно. Торговцы появляются даже там, где мобов запрещает WorldGuard (`mob-spawning deny`), их нельзя сдвинуть или ударить.

Прочее
- `/ibe open <игрок> <действие>` знает все меню: `bank`, `top`, `shop`, `daily`, `lottery`, `realty`, `exchange`, `trader:<id>`, `command:` / `console:` и другие — для NPC других плагинов.
- Новые типы в истории `TRADER_BUY` / `TRADER_SELL`; продажи торговцам считаются в топах недели/дня и в подоходном налоге.
- Новые права: `ibeconomy.trader.admin` (op), `ibeconomy.trader.use` (всем).
