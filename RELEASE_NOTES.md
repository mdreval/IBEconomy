<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.5.0" alt="IB Economy"></p>

## IB Economy 1.5.0

**English**

Setup in seven questions, prices edited with the mouse, buy orders, a market with living prices, a seller chest, paid commands and vote rewards. Replace the jar and restart: your settings, prices and traders stay as they are, new sections are added to `config.yml` with comments.

**Once, on the first start:** the main menu `menus/main.yml` and the buttons of `/ibmenu` and the admin menu are reset to the 1.5.0 defaults, so everyone gets the new buttons. Changed them yourself? Your old versions are in `menus/before-1.5.0/` and `config.yml.before-1.5.0`. Other menus are not touched.

**Setup wizard — `/ibe setup`**
- Seven questions in one window: currency, money for newcomers, one balance or one per map, taxes, hub, language, and a list of 60+ features with an explanation and a switch for each.
- Nothing changes until **Done**; a skipped question keeps its setting; files are copied to `backups/` first.

**In-game editor — `/ibe editor`**
- `/sell` prices, trader goods, kits, market goods, paid commands, feature switches and the plugin language with the mouse, no yml. Language by command: `/ibe language en`. Example: Kits → New kit → `vip` → Shift+click "Take my whole inventory" — the kit is ready.

**Buy orders — `/orders`**
- A player writes what they need and for how much; the money is frozen, others deliver in parts, goods arrive in `/mail`.
```text
/orders create diamond 64 60                # 64 diamonds at 60 each, 3840 is frozen
/orders create netherite_scrap 16 3 rubies  # for rubies
```

**Market — `/market`, and price history — `/ah prices`**
- Prices rise when players buy and fall when they sell, with charts and own prices per map. Buying and selling right back always loses; daily earnings are limited. Goods: `exchange-market.yml`.
- The auction shows what items really sold for in 1, 7 and 30 days.
- Two new holograms: `/ibholo create prices market anarchy` (prices with arrows) and `/ibholo create wanted orders anarchy` (the 5 most valuable buy orders). The templates are added to your `holograms-templates.yml` by themselves.
- They work from the hub: a click opens the Anarchy market or orders, you pay with Anarchy money and the goods arrive in its `/mail`. Selling and handing items over — only on the map itself.

**Player shops**
- The item of a `[Trade]` shop floats above its chest; `/findshop diamond` finds where it is cheaper; `/myshops` lists your shops and stock. Server `[Buy]` / `[Sell]` signs are in the search too, marked "Server shop".

**Seller chest and sell wand**
- `/sellchest` opens a window (how it works, today's limit, buy a chest or a wand). They sell a chest's contents at `/sell` prices. One hard daily limit per player (10000 by default), only while the owner is online.
- The wand needs `ibeconomy.sellwand.use` (operators by default, give it to donor ranks) and in claims works only for the claim's owner.

**Paid commands**
- About 60 popular commands are listed with a price of 0 (free). Set a sum — it is charged, in any currency:
```yaml
command-costs:
  commands:
    rtp: 100
    fly: "5 rubies"
    "kit vip": 1000
```

**Vote rewards** — money, keys, a daily streak and a shared goal through Votifier / NuVotifier. Test: `/vote test <player>`.

**Cases: own prizes on every map**
- One case and one key, but every map can have its own prizes. All with commands, admins only:
```text
/ibcase template map donate here empty              # the map you stand on gets its own list
/ibcase addprize donate common 40 money 5000
/ibcase addprize donate rare 15 money 50 rubies
/ibcase addprize donate epic 6 item NETHERITE_INGOT:2 @anarchy   # or name the map
```
- Every case in `cases-templates.yml` gets the line `maps: {}` once: empty — common prizes everywhere, as before. The old file: `cases-templates.yml.before-1.5.0`. [Example](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#case-maps)

**Dupe watch** — alerts the staff when valuables come from nowhere; takes nothing away. `/dupecheck`.

**Auto-balance** — off by default; nudges income when money grows too fast, never touches balances.

**Fixes**
- Job pay is counted in the statistics and the web panel.
- The income tax covers job pay: `JOB` and `CHEST_SELL` are added to your `income-tax.types` automatically.
- The auction opens on servers without `world-groups` (one map).
- **Maps are now sealed against each other.** Items put into `/trade` could be carried to another map — a trade is now cancelled when a player leaves the map, and the items stay on their own map (`trade.same-map`). `/exchange` no longer moves money of one map to another, and menus close when the map changes.
- Every button in `/ibmenu` and the admin menu has its own icon.

Guide with examples: [setup](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#setup-wizard) · [orders](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#orders) · [market](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#market) · [paid commands](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#command-costs) · [all settings](https://github.com/mdreval/IBEconomy/blob/main/docs/CONFIG.md#v150)

---

**Русский**

Настройка за семь вопросов, цены мышкой, заявки на покупку, биржа с живыми ценами, сундук-скупщик, платные команды и награды за голоса. Замените jar и перезапустите сервер: ваши настройки, цены и торговцы остаются как были, новые разделы допишутся в `config.yml` с комментариями.

**Один раз, при первом запуске:** главное меню `menus/main.yml` и кнопки `/ibmenu` и админ-меню станут стандартными из 1.5.0, чтобы новые кнопки появились у всех. Меняли их сами? Ваши прежние версии лежат в `menus/before-1.5.0/` и `config.yml.before-1.5.0`. Остальные меню не трогаются.

**Мастер настройки — `/ibe setup`**
- Семь вопросов в одном окне: валюта, деньги новичку, один баланс или свой на каждой карте, налоги, хаб, язык и список из 60+ функций, каждая с пояснением и выключателем.
- До кнопки **«Готово»** ничего не меняется; пропущенный вопрос не трогает настройку; файлы сначала копируются в `backups/`.

**Редактор в игре — `/ibe editor`**
- Цены `/sell`, товары торговцев, наборы, товары биржи, платные команды, выключатели функций и язык плагина мышкой, без yml. Язык командой: `/ibe language ru`. Пример: Наборы → Новый набор → `vip` → Shift+клик «Взять весь мой инвентарь» — набор готов.

**Заявки на покупку — `/orders`**
- Игрок пишет, что ему нужно и почём; деньги замораживаются, другие приносят частями, вещи приходят в `/mail`.
```text
/orders create diamond 64 60                # 64 алмаза по 60, заморозится 3840
/orders create netherite_scrap 16 3 rubies  # за рубины
```

**Биржа — `/market` и история цен — `/ah prices`**
- Цены растут, когда покупают, и падают, когда продают; графики, свои цены на каждой карте. Купить и сразу продать — всегда в минус, выручка за день ограничена. Товары: `exchange-market.yml`.
- Аукцион показывает, за сколько предметы продавались на самом деле за 1, 7 и 30 дней.
- Две новые голограммы: `/ibholo create prices market anarchy` (цены со стрелками) и `/ibholo create zayavki orders anarchy` (5 самых дорогих заявок). Шаблоны сами допишутся в ваш `holograms-templates.yml`.
- Они работают и из хаба: клик открывает биржу или заявки Анархии, платите деньгами Анархии, вещи приходят в её `/mail`. Продать и сдать вещи можно только на самой карте.

**Магазины игроков**
- Товар магазина `[Trade]` парит над сундуком; `/findshop diamond` ищет, где дешевле; `/myshops` — свои магазины и остатки. Серверные таблички `[Buy]` / `[Sell]` тоже в поиске, с пометкой «Магазин сервера».

**Сундук-скупщик и жезл продажи**
- `/sellchest` открывает окно (как работает, остаток на сегодня, купить сундук или жезл). Продают содержимое сундука по ценам `/sell`. Один жёсткий дневной лимит на игрока (по умолчанию 10000), работают, только пока хозяин в сети.
- Жезлу нужно право `ibeconomy.sellwand.use` (по умолчанию у операторов, выдайте донат-группам), в приватах он работает только у владельца привата.

**Платные команды**
- Около 60 популярных команд уже вписаны с ценой 0 (бесплатно). Поставили сумму — она списывается, в любой валюте:
```yaml
command-costs:
  commands:
    rtp: 100
    fly: "5 rubies"
    "kit vip": 1000
```

**Награды за голоса** — деньги, ключи, серия дней и общая цель через Votifier / NuVotifier. Проверка: `/vote test <ник>`.

**Кейсы: свои призы на каждой карте**
- Кейс и ключ одни, а призы у каждой карты могут быть свои. Всё командами, только для админов:
```text
/ibcase template map donate here empty              # у карты, где вы стоите, появится свой список
/ibcase addprize donate common 40 money 5000
/ibcase addprize donate rare 15 money 50 rubies
/ibcase addprize donate epic 6 item NETHERITE_INGOT:2 @anarchy   # или укажите карту
```
- В каждый кейс в `cases-templates.yml` один раз допишется строка `maps: {}`: пусто — призы везде общие, как раньше. Старый файл: `cases-templates.yml.before-1.5.0`. [Пример](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#case-maps)

**Поиск дюпа** — предупреждает админов о ценностях, взявшихся из ниоткуда; сам ничего не отбирает. `/dupecheck`.

**Автобаланс** — по умолчанию выключен; чуть меняет доходы, когда денег прибавляется слишком быстро, балансы не трогает.

**Исправления**
- Зарплата профессий учитывается в статистике и веб-панели.
- Подоходный налог берётся и с профессий: `JOB` и `CHEST_SELL` сами допишутся в ваш `income-tax.types`.
- Аукцион открывается на серверах без `world-groups` (одна карта).
- **Карты теперь закрыты друг от друга.** Вещи из окна `/trade` можно было унести на другую карту — теперь при уходе с карты обмен отменяется, вещи остаются на своей (`trade.same-map`). `/exchange` больше не переносит деньги одной карты на другую, а меню закрываются при смене карты.
- У каждой кнопки `/ibmenu` и админ-меню своя иконка.

Гайд с примерами: [настройка](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#setup-wizard) · [заявки](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#orders) · [биржа](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#market) · [платные команды](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#command-costs) · [все настройки](https://github.com/mdreval/IBEconomy/blob/main/docs/CONFIG.ru.md#v150)
