<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.4.0" alt="IB Economy"></p>

## IB Economy 1.4.0

**English**

A big update: an auction with mail, quests, a season pass, economy events and shop promotions. Replace the jar and restart the server. You can update from any 1.3.x straight to 1.4.0: the new sections are added to `config.yml` by themselves, your values stay.

**Auction `/ah` (`/auction`) and mail `/mail`**
- **Every map has its own auction:** Anarchy lots are sold for Anarchy money and only on Anarchy, the tax goes to that map's treasury. In the hub the auction doesn't open and says on which maps it works (`auction.disabled-maps: [hub]`).
- **Dollars or rubies:** `/ah sell 500`, `/ah sell 500 32` (part of the stack), `/ah sell 40 rubies`.
- **Auctions with bids:** `/ah bid 1000` — the next bid is +5%, the outbid player gets the money back at once, a bid in the last 60 seconds extends the auction.
- **A menu in a frame:** 28 lots per page, categories, sorting (new, cheap, expensive, ending), search, a player's store (`/ah player <name>`), my lots (click — remove, Shift+click — new price).
- **Limit and tax by rank:** `auction.limits` and `auction.tax` are ladders of any permissions — VIP 7 lots and 4% tax … Ultra 20 lots and 1%, your own groups too. A player with several ranks gets the best values.
- **Mail:** bought items that didn't fit, removed, expired and won lots come to `/mail` of their map; `/mail send <player> [note]` — a parcel from your hand, even offline.
- Admin: `/ah admin list|remove|clear`. Hologram `/ibholo create auction`, button/NPC actions `auction` and `mail`.
- **Top sellers per map:** `/ibholo create auction-top anarchy`; **top quest players:** `/ibholo create quests-top anarchy` (this month).
- **From the hub:** `/ibholo create auction anarchy`, `/ah anarchy` or the action `auction:anarchy` open the Anarchy auction anywhere — buy and bid for Anarchy money, items go to Anarchy mail.

**Quests `/quests`** — 3 daily and 2 weekly quests per player, a separate set and progress on every map (`quests.maps`), from a pool in `config.yml`: earn with `/sell`, mine ore or diamonds, kill mobs, open cases, sell or buy at the auction, play the casino, claim the daily reward. Rewards: money on the map, commands, season pass XP. Hologram `/ibholo create quests`.

**Season pass `/pass`** — quest XP raises the level; every level has a free reward and a premium one for `group.vip` (and higher ranks). `pass.mode: per-map` — its own pass on every map from `pass.maps` (own XP, rewards, money; `map-levels.<map>` for own rewards); `server` — one pass, money to the map where the player claims, in the hub the player picks a map with a chat button. 10 levels out of the box with money, rubies and case keys; a new season every month. `/pass addxp <player> <xp>` for admins. Hologram `/ibholo create pass`.

**Economy events** — by schedule: double money for mobs and ore, higher `/sell` prices, double quest XP, a donation shop discount, a casino happy hour. Start and end in chat. Three examples, off by default: double weekend, Friday sale, casino happy hour. Hologram `/ibholo create eco-event`; `/events` or a click on it lists every event (`economy-events.click: chat|menu`).

**Donation shop promotions** — `sale: {percent: 30, until: "2026-12-31 23:59"}` on an item, `stock: 100` (only 100 for the whole server), `daily-deal: {percent: 20}` on a shop — the item of the day. The best of rank discount, sale, item of the day and event discount counts.

**Named shops from the hub:** `/ibholo create shop-prizes anarchy`, `/donateshop prizes anarchy` or `shop:prizes:anarchy` — a shop without its own map opens for the given map.

**New trader presets** (added to `traders-templates.yml` by themselves): auctioneer, postman, quest-giver, pass-keeper, event-herald, shop-clerk, case-keeper, buyer, bounty-hunter, insurance-agent, daily-gift — `/ibtrader create <id> auctioneer`.

**The bank and term deposits are closed in the hub** (`no-income-maps`): no deposits and no interest there.

**Floating `/sell` prices per map** — `sell.floating.per-map: true`: wheat sold on Anarchy gets cheaper only on Anarchy.

New permissions: `ibeconomy.auction`, `ibeconomy.auction.admin`, `ibeconomy.quests`, `ibeconomy.pass`, `ibeconomy.pass.admin`, `ibeconomy.events`. Placeholders take a map at the end: `%ibeco_pass_level_anarchy%`. New placeholders: `%ibeco_auction_lots|limit|mail|has_mail|total|all%`, `%ibeco_quests_daily_done|daily_total|weekly_done|weekly_total%`, `%ibeco_pass_level|max|xp|season%`, `%ibeco_event_active|on|left|next|next_in%`. Everything is in the guide in 10 languages.

**Русский**

Большое обновление: аукцион с почтой, задания, сезонный пропуск, экономические ивенты и акции магазина. Замените jar и перезапустите сервер. Обновляться можно с любой 1.3.x сразу на 1.4.0: новые разделы допишутся в `config.yml` сами, ваши значения останутся.

**Аукцион `/ah` (`/auction`) и почта `/mail`**
- **У каждой карты свой аукцион:** лоты Анархии продаются за деньги Анархии и только на Анархии, налог идёт в казну этой карты. В хабе аукцион не открывается и пишет, на каких картах он работает (`auction.disabled-maps: [hub]`).
- **Доллары или рубины:** `/ah sell 500`, `/ah sell 500 32` (часть стака), `/ah sell 40 rubies`.
- **Торги со ставками:** `/ah bid 1000` — следующая ставка +5%, перебитому деньги возвращаются сразу, ставка в последние 60 секунд продлевает торги.
- **Меню в рамке:** 28 лотов на странице, категории, сортировка (новые, дешёвые, дорогие, скоро закончатся), поиск, витрина игрока (`/ah player <ник>`), мои лоты (клик — снять, Shift+клик — новая цена).
- **Лимит и налог по рангу:** `auction.limits` и `auction.tax` — лестницы любых прав: VIP 7 лотов и 4% налога … Ultra 20 лотов и 1%, свои группы тоже. Игроку с несколькими рангами берутся лучшие значения.
- **Почта:** купленное, что не влезло, снятые, истёкшие и выигранные лоты приходят в `/mail` своей карты; `/mail send <игрок> [записка]` — посылка из руки, даже офлайн.
- Админ: `/ah admin list|remove|clear`. Голограмма `/ibholo create auction`, действия кнопок/NPC `auction` и `mail`.
- **Лучшие продавцы карты:** `/ibholo create auction-top anarchy`; **лучшие в заданиях:** `/ibholo create quests-top anarchy` (за месяц).
- **Из хаба:** `/ibholo create auction anarchy`, `/ah anarchy` или действие `auction:anarchy` открывают аукцион Анархии где угодно — покупать и ставить за деньги Анархии, предметы приходят в почту Анархии.

**Задания `/quests`** — 3 ежедневных и 2 еженедельных задания каждому игроку, отдельный набор и прогресс на каждой карте (`quests.maps`), из пула в `config.yml`: заработать на `/sell`, добыть руду или алмазы, убить мобов, открыть кейсы, продать или купить на аукционе, сыграть в казино, забрать ежедневную награду. Награды: деньги на карте, команды, опыт сезонного пропуска. Голограмма `/ibholo create quests`.

**Сезонный пропуск `/pass`** — опыт за задания поднимает уровень; на каждом уровне бесплатная награда и премиум для `group.vip` (и старших рангов). `pass.mode: per-map` — свой пропуск на каждой карте из `pass.maps` (свой опыт, награды, деньги; `map-levels.<карта>` — свои награды); `server` — один пропуск, деньги на карту, где игрок забирает награду, в хабе он выбирает карту кнопкой в чате. Из коробки 10 уровней с деньгами, рубинами и ключами кейсов; новый сезон каждый месяц. `/pass addxp <игрок> <опыт>` для админов. Голограмма `/ibholo create pass`.

**Экономические ивенты** — по расписанию: двойные деньги за мобов и руду, выше цены `/sell`, двойной опыт заданий, скидка в донат-магазине, счастливый час казино. Начало и конец — в чате. Три примера, выключены: двойные выходные, пятничная распродажа, счастливый час казино. Голограмма `/ibholo create eco-event`; `/events` или клик по ней показывают все ивенты (`economy-events.click: chat|menu`).

**Акции донат-магазина** — `sale: {percent: 30, until: "2026-12-31 23:59"}` у товара, `stock: 100` (всего 100 на весь сервер), `daily-deal: {percent: 20}` у магазина — товар дня. Берётся лучшая из скидок: по рангу, акция, товар дня, ивент.

**Магазины с именем из хаба:** `/ibholo create shop-prizes anarchy`, `/donateshop prizes anarchy` или `shop:prizes:anarchy` — магазин без своей карты открывается для указанной карты.

**Новые заготовки торговцев** (сами допишутся в `traders-templates.yml`): аукционист, почтальон, задания, сезонный пропуск, глашатай ивентов, донат-магазин, хранитель кейсов, скупщик, охотник за головами, страховщик, ежедневный подарок — `/ibtrader create <id> auctioneer`.

**Банк и срочные вклады закрыты в хабе** (`no-income-maps`): там нельзя положить деньги и не капают проценты.

**Плавающие цены `/sell` для каждой карты** — `sell.floating.per-map: true`: пшеница, проданная на Анархии, дешевеет только на Анархии.

Новые права: `ibeconomy.auction`, `ibeconomy.auction.admin`, `ibeconomy.quests`, `ibeconomy.pass`, `ibeconomy.pass.admin`, `ibeconomy.events`. Плейсхолдеры принимают карту в конце: `%ibeco_pass_level_anarchy%`. Новые плейсхолдеры: `%ibeco_auction_lots|limit|mail|has_mail|total|all%`, `%ibeco_quests_daily_done|daily_total|weekly_done|weekly_total%`, `%ibeco_pass_level|max|xp|season%`, `%ibeco_event_active|on|left|next|next_in%`. Всё описано в гайде на 10 языках.
