# IB Economy — configuration guide

**English** · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

Every setting of the plugin, section by section, in plain words. Back to the [README](../README.md).

## Contents

- [Before you start](#before-you-start)
- [Files of the plugin](#files-of-the-plugin)
- [Basics: language, money owner, maps, storage](#basics)
- [Transfers, top, rewards](#transfers-top-rewards)
- [Banknotes, bank, exchange](#banknotes-bank-exchange)
- [Discord, backups, admin menu, shared accounts, protection, web panel](#service)
- [Treasury and taxes](#treasury-and-taxes)
- [Loans, term deposits, undo, stats](#loans-deposits-undo-stats)
- [Death loss, bounty, daily, lottery, coinflip](#pvp-and-games)
- [Selling, donation shop, subscriptions, coins, clans](#selling-and-shops)
- [Discord bot, notifications, limits, donations, pay menu, trade](#bot-notifications-trade)
- [Signs, holograms, public top, join greeting, updates](#signs-holograms-greeting)
- [Command names](#command-names)
- [Seasons, money between maps, region shop](#seasons-maps-realty)
- [Earnings and mines](#earnings-and-mines)
- [Income tax, goals, referrals, insurance, player loans, alt protection, promo codes, Bedrock](#more-features)
- [Top rewards](#top-rewards)
- [Block privates](#block-privates)
- [Traders (NPC)](#traders)
- [Cases](#cases)
- [Casino](#casino)
- [Auction and mail](#auction)
- [Quests](#quests)
- [Season pass](#season-pass)
- [Economy events](#economy-events)
- [Main menu](#main-menu)
- [New in 1.5.0: orders, market, shops, seller chest, paid commands, votes](#v150)
- [New in 1.5.4: settings in separate files](#v154)
- [Shop promotions and /sell prices](#promotions)
- [Currency files](#currency-files)
- [shops/prices.yml and shops/shop.yml](#prices-and-shop)

## Before you start

- The common settings and the switches of all features are in `plugins/IBEconomy/config.yml`. The settings of the big features are in their own files: [the list](#config-files). Open them with any text editor (Notepad++, VS Code) and save in UTF-8.
- After editing type `/ibe reload` (or restart the server). Network settings and command names need a restart.
- **YAML rules.** Indent with spaces, never tabs; keep the indentation of the line above. Text with special characters goes in quotes: `name: "&6Coin"`. A list is `[a, b, c]` or one `- item` per line. `{}` and `[]` mean "empty".
- **Maps.** Many settings take a map. You can write the group (`survival_group`), the short name (`survival`) or any world of that map.
- **Currency.** `currency: ""` means the primary currency (usually dollars). Otherwise write the currency id — the file name in `currencies/` (`rubies`).
- **Colors.** `&a`, `&6`, `&l` and so on work in names and texts.
- **Every feature can be turned off** with `enabled: false` in its section.
- **Updates fix the file by themselves.** If you delete a whole section by mistake, it comes back with default values at the end of the file on the next start. Deleted privat maps, block types, effects and your own currencies are not brought back — that is your decision.
- `config-version` at the top is the version of the file. Do not change it: the plugin uses it to make one-time updates (for example, to add new settings once).
- Want a section back to its defaults? Delete its file (for example `economy/bank.yml`) and restart: a new one with defaults and comments is created. If `config.yml` itself disappears, the plugin restores it from the last good copy in `backups/config/`.

## Files of the plugin

| File | What it is |
|---|---|
| `config.yml` | Common settings, small features, switches of all features. |
| `currencies/*.yml` | One file per currency: `dollars.yml`, `rubies.yml`. See [Currency files](#currency-files). |
| `lang/*.yml` | Every message in 10 languages. Edit any text; missing lines are added on start. |
| `shops/prices.yml` | Prices for `/sell` and `[SellAll]` signs. |
| `shops/shop.yml` | Items of the donation shop `/donateshop`. |
| `game/mines.yml`, `holograms/holograms.yml`, `game/goals.yml` | Mines, holograms and server goals made in game. You can edit them and `/ibe reload`. |
| `holograms/holograms-templates.yml`, `shops/traders-templates.yml`, `shops/traders.yml` | Hologram templates (texts, colours, animations) · traders, their goods and presets. `traders-state.yml` keeps the stock. Presets: `shops/traders-templates.yml`, placed traders: `shops/traders.yml`. |
| `cases/cases-templates.yml`, `cases/cases.yml` | Case templates (prizes, prices, ranks, magic totems) · placed cases. |
| `data.db` | The SQLite database (balances, history, privates...). Do not edit. |
| `backups/` | Balance backups `balances-<date>.csv`. |
| `backups/full-….zip` | Full backup (1.6.0). [→](GUIDE.md#full-backup) |
| `events/*.yml`, `pvp/*.yml` | New in 1.6.0: where to start. [→](GUIDE.md#v160) |
| `web-token.txt` | Login token of the web panel. |
| `admin-actions.log` | Log of admin actions, frozen players and alt alerts. |

<a id="config-files"></a>
### Where each section is

In this reference a setting is written with its section: `bank.afk-minutes` is the `afk-minutes` line in the `bank` section. The first word tells you the file. The switch of a section, such as `bank.enabled`, is in `config.yml`. Sections that are not in the table are in `config.yml` too.

| Section | File | What it is |
|---|---|---|
| `bank` | `economy/bank.yml` | Bank |
| `loans` | `economy/loans.yml` | Loans |
| `term-deposits` | `economy/term-deposits.yml` | Term deposits |
| `treasury` | `economy/treasury.yml` | Server treasury |
| `auto-balance` | `economy/auto-balance.yml` | Auto-balance |
| `economy-events` | `economy/economy-events.yml` | Economy events |
| `map-transfer` | `economy/map-transfer.yml` | Money between maps |
| `earnings` | `economy/earnings.yml` | Money for mobs and ore |
| `command-costs` | `economy/command-costs.yml` | Paid commands |
| `subscriptions` | `economy/subscriptions.yml` | Regular payments |
| `auction` | `shops/auction.yml` | Auction |
| `market` | `shops/market.yml` | Market |
| `donation-market` | `shops/donation-market.yml` | Donation market |
| `orders` | `shops/orders.yml` | Buy orders |
| `sell` | `shops/sell.yml` | Selling to the server |
| `sell-chests` | `shops/sell-chests.yml` | Seller chest and wand |
| `signs` | `shops/signs.yml` | Shop signs |
| `player-shops` | `shops/player-shops.yml` | Shop showcase and search |
| `donations` | `shops/donations.yml` | Top-up from a website |
| `traders` | `shops/traders-settings.yml` | Traders |
| `jobs` | `game/jobs.yml` | Jobs |
| `quests` | `game/quests.yml` | Quests |
| `pass` | `game/pass.yml` | Season pass |
| `daily` | `game/daily.yml` | Daily reward |
| `playtime-rewards` | `game/playtime-rewards.yml` | Playtime reward |
| `boosters` | `game/boosters.yml` | Boosters |
| `mines` | `game/mines-settings.yml` | Mines |
| `casino` | `game/casino.yml` | Casino |
| `contracts` | `game/contracts-settings.yml` | Server contracts |
| `votes` | `game/votes.yml` | Vote rewards |
| `private-blocks` | `land/private-blocks.yml` | Private blocks |
| `realty` | `land/realty.yml` | Real estate |
| `menu` | `interface/menu.yml` | Main menu |
| `menu-items` | `interface/menu-items.yml` | Menu items |
| `custom-menus` | `interface/custom-menus.yml` | Custom menus |
| `holograms` | `holograms/holograms-settings.yml` | Holograms |
| `player-tops` | `holograms/player-tops.yml` | Top kills and playtime |
| `top-statues` | `holograms/top-statues.yml` | Top statues |
| `top-rewards` | `holograms/top-rewards.yml` | Top prizes |
| `public-top` | `holograms/public-top.yml` | Top on a website |
| `cases` | `cases/cases-settings.yml` | Cases |
| `clan-system` | `clans/clan-system.yml` | Clans |
| `web-panel` | `admin/web-panel.yml` | Web panel |
| `dupe-watch` | `admin/dupe-watch.yml` | Dupe watch |
| `wipe-schedule` | `admin/wipe-schedule.yml` | Scheduled money wipe |
| `join-message` | `admin/join-message.yml` | Join greeting |
| `commands` | `admin/commands.yml` | Command names |

<a id="basics"></a>
## Basics: language, money owner, maps, storage

| Setting | Default | What it does |
|---|---|---|
| `config-version` | `1` | Version of the file. Do not change. |
| `language` | `en` | Message language: `en ru uk de es fr pl pt tr zh`. |
| `use-player-language` | `true` | Each player sees messages in the language of their Minecraft client; the console uses `language`. |
| `startup-banner` | `true` | The IB Economy logo with version, storage, currencies and features in the console on start. `false` — one short line. |
| `economy-provider` | `ibeconomy` | Who keeps the money. `ibeconomy` — this plugin (recommended), it registers in Vault and owns `/balance /pay /baltop`. A plugin name (`CMI`, `Essentials`, `XConomy`...) — that plugin keeps the primary currency, IB Economy adds extra currencies and features through Vault. `auto` — another economy plugin if one is found. |
| `external-mode.disable-own-balance-commands` | `true` | When another plugin keeps the money, do not register our `/balance /pay /baltop /paytoggle /eco` so they don't clash. |
| `world-groups` | `{}` | Maps. Worlds of one group share a balance: `survival_group: [survival, survival_nether, survival_the_end]`. Worlds not listed belong to `default`. Don't rename a group that already holds money. |
| `group-names` | `{}` | Map names players see: `survival_group: "Survival"` or one per language (`en: "Anarchy"`, `ru: "Анархия"`). |
| `no-income-maps` | `[hub]` | on these maps per-map money can't be earned: `/sell` and sell all, sell signs, traders without their own map, mobs and ore, exchanging into dollars, loans, cashing banknotes, dollar promo codes, the bank and term deposits. Rubies (a global currency) are not limited. `[]` — no limit. [Hub and closed maps](GUIDE.md#map-limits) |
| `storage.type` | `sqlite` | `sqlite` — `data.db` file, nothing to set up. `mysql` — MySQL/MariaDB (needed for a server network). |
| `storage.mysql.host / port / database / user / password` | `localhost / 3306 / minecraft / root / ""` | MySQL connection. |
| `storage.mysql.parameters` | `useSSL=false&characterEncoding=utf8` | Extra connection options. |
| `storage.mysql.pool-size` | `4` | How many connections are kept open. |
| `storage.table-prefix` | `ibeco_` | Prefix of the plugin tables. |
| `storage.autosave-seconds` | `5` | How often changed balances are written to the database. Everything is written on shutdown. |
| `storage.offline-cache-minutes` | `5` | How long offline players' balances stay in memory after use. |
| `history.enabled` | `true` | Log every operation (who, how much, where, why) for `/history` and `/eco history`. |
| `history.keep-days` | `90` | How many days history is kept. |
| `format.thousands-separator` | `" "` | Separator of thousands: `1 500`. |
| `format.decimal-separator` | `"."` | Decimal separator: `1 500.50`. |

**Server network** (`network`). One server — keep `enabled: false` and don't touch it. Several servers behind BungeeCord/Velocity with shared money: on every server `storage.type: mysql` with the same database, `network.enabled: true`, a unique `server-name`, the same `currencies/` and `world-groups`. Needs a restart. Step by step, with ready examples for three servers: [the network guide](NETWORK.md).

| Setting | Default | What it does |
|---|---|---|
| `network.enabled` | `false` | Turn the network mode on. |
| `network.server-name` | `""` | Unique name of this server (`survival`, `skyblock`). |
| `network.sync` | `database` | How servers learn about changes: `database` (the `ibeco_sync` table, nothing to install, about `poll-millis` delay) or `redis` (instant, needs Redis). |
| `network.poll-millis` | `500` | How often the database is checked in `database` mode. |
| `network.run-global-tasks` | `true` | Taxes, lottery, deposits and other shared jobs. Leave `true` everywhere: one server is chosen by itself, and if it stops, another takes over. `false` — this server never does them. |
| `network.redis.host / port / username / password / channel` | `localhost / 6379 / "" / "" / ibeconomy` | Redis connection; `username` only for Redis 6+ ACL. |

| Setting | Default | What it does |
|---|---|---|
| `hooks.vault` | `true` | Register in Vault (primary currency). |
| `hooks.vault-unlocked` | `true` | Register in VaultUnlocked (all currencies). |
| `hooks.route-transfers-to-sender-group` | `true` | When a shop or market moves money from one player to another through Vault, the receiver gets it on the sender's map. |

<a id="transfers-top-rewards"></a>
## Transfers, top, rewards

| Setting | Default | What it does |
|---|---|---|
| `pay.offline-income-message` | `true` | On join, tell the player how much money arrived while they were away. |
| `pay.confirm-above` | `10000` | Transfers of this amount or more ask for confirmation in a menu. `0` — never. |
| `pay.requests` | `true` | `/payrequest` — ask a player for money (clickable Pay / Decline). |
| `pay.min-playtime-minutes` | `60` | Giving money away (`/pay`, banknotes, shared accounts) only after this many minutes played. Stops fresh alts. `0` — no limit. `ibeconomy.bypass.playtime` skips it. |
| `top.size` | `100` | How many players the top keeps. |
| `top.refresh-seconds` | `60` | How often the top is recalculated. |
| `top.menu` | `true` | `/baltop` opens a menu with heads; `false` — text in chat. |

**Playtime reward** (`playtime-rewards`): money every N minutes of active play; AFK time does not count.

| Setting | Default | What it does |
|---|---|---|
| `enabled` | `true` | On/off. |
| `interval-minutes` | `30` | How often the reward is paid. |
| `disabled-maps` | `[hub]` | Maps where time doesn't count. |
| `afk-minutes` | `5` | A player who did nothing longer than this is AFK. |
| `mode` | `best` | `best` — only the biggest reward the player has a permission for; `all` — every matching reward. |
| `rewards.<name>.permission` | `""` / `ibeconomy.reward.vip` | Who gets this reward. Empty — everyone. Any permission name works. |
| `rewards.<name>.currency` | `""` | Currency of the reward. |
| `rewards.<name>.amount` | `50` / `100` | Amount. |
| `rewards.<name>.commands` | `[]` | Console commands on payout, `%player%` is the name. |
| `rewards.<name>.maps` | `[]` | Only on these maps (empty — everywhere). Lets maps pay different amounts. |

<a id="banknotes-bank-exchange"></a>
## Banknotes, bank, exchange

**Banknotes** — `/withdraw <amount> [currency]` turns money into an item; right-click cashes it in. Each banknote works once, a duplicated copy does not.

| Setting | Default | What it does |
|---|---|---|
| `banknotes.enabled` | `true` | On/off. |
| `banknotes.material` | `PAPER` | Item of the banknote. |
| `banknotes.minimum` | `1` | Smallest banknote. |
| `banknotes.same-map-only` | `true` | Cashed in only on the map where it was written, so anarchy money can't reach survival. |
| `banknotes.personal` | `true` | `/withdraw <amount> [currency] <player>` — only that player can cash it (`ibeconomy.banknote.personal`). |

**Bank** — `/bank`: savings with interest. Money in the bank can't be spent by shops or `/pay`.

Files: `economy/bank.yml`

| Setting | Default | What it does |
|---|---|---|
| `bank.enabled` | `true` | On/off. |
| `bank.currency` | `""` | Currency of the bank. |
| `bank.interest-interval-minutes` | `60` | How often interest is added. |
| `bank.interest-only-online` | `true` | Interest only for players who are online. |
| `bank.afk-minutes` | `5` | AFK players get no interest. `0` — everyone gets it. |
| `bank.levels.<n>.capacity` | `10000 / 50000 / 250000` | How much a level holds. |
| `bank.levels.<n>.interest-percent` | `0.2 / 0.3 / 0.4` | Interest per payout. |
| `bank.levels.<n>.max-interest` | `20 / 150 / 400` | Cap of one payout (`0` — no cap). |
| `bank.levels.<n>.upgrade-cost` | `0 / 5000 / 25000` | Price of the level (`/bank upgrade`). Add more levels the same way. |

**Exchange** — `/exchange <from> <to> <amount>`.

| Setting | Default | What it does |
|---|---|---|
| `exchange.enabled` | `true` | On/off. |
| `exchange.fee-percent` | `0` | Fee in percent (to the treasury). |
| `exchange.rates` | `rubies-dollars: 100` | `a-b: N` means 1 a = N b. Only listed directions work. Don't allow both ways between a per-map and a server-wide currency, or money can move between maps. |
| `exchange.credit-maps` | `[]` | Maps for the map buttons when exchanging in the hub (`no-income-maps`): `/exchange` there asks in chat where to credit the dollars, like `/daily`; also `/exchange rubies dollars 5 virus`. `[]` — every map except `no-income-maps`. |

<a id="service"></a>
## Discord, backups, admin menu, shared accounts, protection, web panel

Files: `admin/web-panel.yml`

| Setting | Default | What it does |
|---|---|---|
| `discord.enabled` | `false` | Notifications to a Discord channel through a webhook. |
| `discord.webhook-url` | `""` | Channel settings → Integrations → Webhooks → copy URL. |
| `discord.large-transfer` | `10000` | Report transfers from this amount. |
| `discord.admin-actions` | `true` | Report admin give/take/set, wipes, imports. |
| `discord.donations` | `true` | Report donation top-ups. |
| `backups.every-hours` | `24` | Automatic balance backup every N hours (`0` — manual only, `/ibe backup`). |
| `backups.keep` | `7` | How many latest backups are kept. Restore: `/ibe restore <file>`. |
| `backups.full` | `true` | a full copy along with the balances (1.6.0). [→](GUIDE.md#full-backup) |
| `backups.full-keep` | `5` | how many of them to keep |
| `backups.history-days` | `30` | how many days of the operation history to take, 0 — all |
| `backups.files-in-mysql` | `true` | keep a copy of the plugin's files in the MySQL database itself (1.6.0). [→](GUIDE.md#mysql-files) |
| `admin-menu.step` | `100` | `/ibe players`: amount of one click; Shift — ×10. |
| `shared-accounts.enabled` | `true` | `/account` — an account for a clan, town or team; members deposit and withdraw. |
| `shared-accounts.max-per-player` | `3` | How many accounts one player can own. |
| `protection.enabled` | `true` | Watches players who receive too much money too fast and warns admins (`ibeconomy.protection.alerts`) and Discord. |
| `protection.window-minutes` | `10` | Time window of the check. |
| `protection.freeze` | `false` | `true` — freeze such a player at once (no transfers, banknotes, exchange or bank withdrawals) until `/ibe unfreeze <player>`. |
| `protection.limits.<currency>` | `dollars: 100000`, `rubies: 1000` | Limit per window. Currencies without a line are not checked. |
| `web-panel.enabled` | `false` | Read-only admin page in a browser: totals, top, player lookup, history, stats. |
| `web-panel.bind` | `0.0.0.0` | `127.0.0.1` — only this machine (use an SSH tunnel). |
| `web-panel.port` | `8765` | Port; open it at your host. |
| `web-panel.token` | `""` | Login token; empty — created in `web-token.txt`. Put HTTPS in front for internet access. |

<a id="treasury-and-taxes"></a>
## Treasury and taxes

**Treasury** — taxes, fees and losses go here instead of vanishing; prizes and loans can be paid from it. `/treasury` — view; admins: `give`, `take`, `add`.

Files: `economy/treasury.yml`

| Setting | Default | What it does |
|---|---|---|
| `treasury.enabled` | `true` | On/off. |
| `treasury.command` / `aliases` | `treasury` / `[]` | Command name and aliases. |
| `treasury.collect.<source>` | `true` | What goes to the treasury: `pay-tax`, `exchange-fee`, `wealth-tax`, `inactive-tax`, `loans`, `lottery`, `bounty`, `coinflip`, `casino`, `death`, `shop`, `subscriptions`, `map-transfer`, `realty`, `income-tax`, `insurance`, `private-blocks`. `false` — that money just leaves the economy. |

**Wealth tax** — every `interval-hours` a percent of the amount above `threshold` is taken. Example: threshold 1 000 000, 0.5%, balance 3 000 000 → tax 10 000.

| Setting | Default | What it does |
|---|---|---|
| `wealth-tax.enabled` | `false` | On/off. |
| `wealth-tax.interval-hours` | `24` | How often. |
| `wealth-tax.threshold` | `1000000` | Money below this is never taxed. |
| `wealth-tax.percent` | `0.5` | Percent of the part above the threshold. |
| `wealth-tax.currencies` / `maps` | `[]` | Only these currencies / maps (empty — all). |
| `wealth-tax.exempt-players` | `[]` | Names never taxed (also the `ibeconomy.tax.exempt` permission). |

**Inactive tax** — players away for `after-days` lose a percent every `interval-hours`; their money returns to the economy.

| Setting | Default | What it does |
|---|---|---|
| `inactive-tax.enabled` | `false` | On/off. |
| `inactive-tax.after-days` | `60` | Days without joining. |
| `inactive-tax.interval-hours` | `24` | How often. |
| `inactive-tax.percent` | `5` | Percent of the balance. |
| `inactive-tax.min-balance` | `1000` | Never below this. |
| `inactive-tax.currencies` / `maps` | `[]` | Only these (empty — all). |

<a id="loans-deposits-undo-stats"></a>
## Loans, term deposits, undo, stats

**Loans from the server** — `/loan take <amount>`, `/loan repay [amount|all]`.

Files: `economy/loans.yml`

| Setting | Default | What it does |
|---|---|---|
| `loans.enabled` | `true` | On/off. |
| `loans.command` / `aliases` | `loan` / `[credit]` | Command. |
| `loans.currency` | `""` | Currency. |
| `loans.min-amount` / `max-amount` | `100` / `5000` | Loan size. |
| `loans.max-by-bank-level.<level>` | `2: 10000`, `3: 25000` | Bigger loans for higher bank levels. |
| `loans.interest-percent` | `10` | Debt = amount + this percent. |
| `loans.term-days` | `7` | Days to repay. |
| `loans.min-playtime-hours` | `5` | Played hours needed to borrow. |
| `loans.from-treasury` | `false` | `true` — loans are paid from the treasury (empty treasury — no loans). |
| `loans.overdue.fine-percent` | `5` | One-time fine when overdue. |
| `loans.overdue.block-transfers` | `true` | Overdue players can't `/pay` or write banknotes. |
| `loans.overdue.auto-collect` | `true` | The debt is taken from the wallet automatically. |

**Term deposits** — `/termdeposit open <plan> <amount>`: money is locked for some days and comes back with interest; `close <id>` early — no interest.

Files: `economy/term-deposits.yml`

| Setting | Default | What it does |
|---|---|---|
| `term-deposits.enabled` | `true` | On/off. |
| `term-deposits.command` / `aliases` | `termdeposit` / `[term]` | Command. |
| `term-deposits.currency` | `""` | Currency. |
| `term-deposits.max-active` | `3` | Deposits at once per player. |
| `term-deposits.interest-from-treasury` | `false` | `true` — interest is paid from the treasury (none if it is short). |
| `term-deposits.plans.<plan>.days / percent / min / max` | `week: 7 / 3 / 1000 / 100000`, `month: 30 / 15 / 5000 / 500000` | Plans: length, interest, smallest and biggest amount. Add your own. |
| `undo.enabled` | `true` | `/eco undo <id>` reverses an operation from `/eco history`; a transfer goes back to the sender. |
| `stats.enabled` | `true` | `/eco stats [days]` and the web panel Stats page: money created and removed. |
| `stats.keep-days` | `200` | Days of daily snapshots kept. |

<a id="pvp-and-games"></a>
## Death loss, bounty, daily, lottery, coinflip

**Death loss** — players lose part of their wallet on death (only on the listed maps).

| Setting | Default | What it does |
|---|---|---|
| `death-loss.enabled` | `false` | On/off. |
| `death-loss.maps` | `[anarchy]` | Where it works. |
| `death-loss.only-pvp` | `true` | Only when killed by a player. |
| `death-loss.percent` | `10` | Percent of the wallet. |
| `death-loss.max` | `0` | Cap (`0` — none). |
| `death-loss.min-balance` | `0` | Nothing is lost below this. |
| `death-loss.to` | `killer` | Where the money goes: `killer`, `banknote` (drops as a banknote), `treasury`, `none`. |
| `death-loss.no-killer` | `banknote` | Same when nobody killed the player (`only-pvp: false`). |

Not affected: `ibeconomy.deathloss.exempt`; insurance can cover it.

**Bounty** — `/bounty set <player> <amount>`; kill the target to get it.

| Setting | Default | What it does |
|---|---|---|
| `bounty.enabled` | `true` | On/off. |
| `bounty.command` / `aliases` | `bounty` / `[hunt]` | Command. |
| `bounty.currency` | `""` | Currency. |
| `bounty.min` / `max` | `100` / `0` | Limits (`0` — no max). |
| `bounty.fee-percent` | `5` | Fee when placing (to the treasury). |
| `bounty.expire-days` | `7` | Unclaimed bounties go back to the setters. |
| `bounty.maps` | `[]` | Only on these maps. |
| `bounty.disabled-maps` | `[hub]` | Bounties can't be placed on these maps (the hub); a bounty is claimed on the map it was placed on. |
| `bounty.menu` | `true` | `/bounty list` as a menu. |
| `bounty.discord` | `true` | Announce in Discord. |

**Daily reward** — `/daily`.

Files: `game/daily.yml`

| Setting | Default | What it does |
|---|---|---|
| `daily.enabled` | `true` | On/off. |
| `daily.command` / `aliases` | `daily` / `[reward]` | Command. |
| `daily.currency` | `""` | Currency. |
| `daily.amount` | `100` | Base reward. |
| `daily.streak-bonus` | `50` | Extra for each day in a row. |
| `daily.max-streak` | `7` | Streak stops growing here. |
| `daily.cooldown-hours` | `20` | Hours between rewards. |
| `daily.reset-after-hours` | `48` | Miss longer and the streak restarts. |
| `daily.multipliers.<permission>` | `ibeconomy.daily.vip: 1.5`, `ibeconomy.daily.premium: 2` | Multiplier by permission; the biggest wins. Any permission name works. |
| `daily.disabled-maps` | `[]` | No `/daily` there. |
| `daily.remind-on-join` | `true` | Remind on join when it's ready. |
| `daily.hub-maps` | `[hub, lobby, spawn]` | In the hub `/daily` shows map buttons so the player picks the map. |
| `daily.reward-maps` | `[]` | Maps the reward can go to (empty — all). `/daily <map>` — straight there. |
| `daily.choose-map` | `true` | `false` — "not available here" instead of buttons. |

**Lottery** — `/lottery buy [count]`.

| Setting | Default | What it does |
|---|---|---|
| `lottery.enabled` | `true` | On/off. |
| `lottery.command` / `aliases` | `lottery` / `[lotto]` | Command. |
| `lottery.currency` | `""` | Currency. |
| `lottery.ticket-price` | `100` | Price of a ticket. |
| `lottery.max-tickets` | `10` | Tickets per player per draw. |
| `lottery.draw-every-hours` | `24` | How often the draw runs. |
| `lottery.treasury-percent` | `10` | Part of the pot for the treasury. |
| `lottery.min-players` | `2` | Fewer players — the pot carries over. |
| `lottery.broadcast` / `discord` | `true` | Announce the winner. |

**Coinflip** — moved into the [casino](#casino) in 1.3.3 (`casino.coinflip`); the old `coinflip:` section is moved automatically.

<a id="selling-and-shops"></a>
## Selling, donation shop, subscriptions, coins, clans

**Selling to the server** — `/sell hand|all|<item>`, `/worth [item]`. Prices are in `shops/prices.yml`.

Files: `shops/sell.yml`

| Setting | Default | What it does |
|---|---|---|
| `sell.enabled` | `true` | On/off (prices still work for `[SellAll]` signs). |
| `sell.command` / `aliases` | `sell` / `[]` | Command. |
| `sell.worth-command` | `worth` | Name of the price command (empty — none). |
| `sell.currency` | `""` | Currency. |
| `sell.daily-limit` | `50000` | Money a player can earn by selling per day (`0` — no limit). |
| `sell.plain-items-only` | `true` | Named or enchanted items are not bought. |
| `sell.damaged-items` | `scaled` | 1.4.8: worn tools and armour: `scaled` — price × durability left, `full` — the full price, `none` — not bought. |
| `sell.disabled-maps` | `[]` | No selling there. |
| `sell.floating.enabled` | `false` | Floating prices: much selling lowers the price. |
| `sell.floating.step` | `640` | Every this many items sold... |
| `sell.floating.drop-percent` | `5` | ...the price drops by this percent... |
| `sell.floating.min-percent` | `30` | ...but not below this percent of the base. |
| `sell.floating.recover-percent-per-hour` | `10` | Prices recover every hour. |

**Donation shop** — `/donateshop`, a menu from `shops/shop.yml` that runs console commands.

| Setting | Default | What it does |
|---|---|---|
| `donation-shop.enabled` | `true` | On/off. |
| `donation-shop.command` / `aliases` | `donateshop` / `[dshop]` | Command. |
| `donation-shop.currency` | `rubies` | Default currency of the items. |
| `donation-shop.disabled-maps` | `[hub]` | Maps where `shops.default` doesn't open (a map's own section, `shops.hub`, still works). |

**Subscriptions** — regular payments: a tax on block privates, VIP fee, anything. `/subscriptions` — what is charged and when.

Files: `economy/subscriptions.yml`

| Setting | Default | What it does |
|---|---|---|
| `subscriptions.enabled` | `false` | On/off. |
| `subscriptions.command` / `aliases` | `subscriptions` / `[subs]` | Command. |
| `list.<id>.enabled` | `true` / `false` | 1.4.4: `false` — this payment is off (the examples are off). |
| `list.<id>.name` | `"{t:sub-name-vip}"` | Name shown to players. `{t:key}` — a lang text in the player's language (`{t:sub-name-privat-tax}` — "Private tax"). |
| `list.<id>.permission` | `group.vip` | Who pays (players with this permission). Empty — everyone. |
| `list.<id>.currency` | `""` | Currency. |
| `list.<id>.amount` | `1000` | Fixed amount. |
| `list.<id>.unit-placeholder` | `""` / `%ibeco_privat_count%` | A number from a placeholder: `%ibeco_privat_count%` — the player's block privates (no PlaceholderAPI needed), or a PlaceholderAPI one (`%griefprevention_claims%`). |
| `list.<id>.per-unit` | `0` / `50` | ...each unit costs this. |
| `list.<id>.every-days` | `30` | How often. |
| `list.<id>.to` | `treasury` | `treasury` or `none`. |
| `list.<id>.retry-hours` | `24` | Not enough money — retry after this. |
| `list.<id>.maps` | `[]` | 1.4.3: which map's balance pays (e.g. `[survival]` — where the claims are), wherever the player is. Empty — the player's current map, but never in the hub (`no-income-maps`): there nothing is charged and no "not paid" message is shown, the payment waits until the player enters a map. |
| `list.<id>.on-success` / `on-fail` | `[]` / commands | Console commands after paying / when the player can't pay (e.g. remove the rank). |

**Coins** — `/coins withdraw <amount>` gives coin items, `/coins deposit [hand|all]` takes them back. The server counts issued coins, so dupes are refused.

| Setting | Default | What it does |
|---|---|---|
| `coins.enabled` | `true` | On/off. |
| `coins.command` / `aliases` | `coins` / `[coin]` | Command. |
| `coins.currency` | `""` | Currency. |
| `coins.name` | `"&6Coin %value%"` | Item name. |
| `coins.same-map-only` | `true` | Deposit only on the map where they were taken. |
| `coins.right-click-deposit` | `true` | Right-click a coin to deposit it. |
| `coins.denominations.<value>` | `1: GOLD_NUGGET`, `10: GOLD_INGOT`, `100: GOLD_BLOCK` | Value → item. |

**Clan bank** — `/clanbank`, works with any clan plugin through PlaceholderAPI.

Files: `clans/clan-system.yml`

| Setting | Default | What it does |
|---|---|---|
| `clan-system.enabled / provider / other-plugins / command / aliases / chat-command / admin-command / ally-command` | `true / auto / [SimpleClans, …] / clan / [clans] / cc / clanadmin / ac` | Own clans: on/off, own or another plugin's (`auto`, `own`, `other`), the list of other clan plugins, commands. All other clan settings are in `clans/clans.yml`. [→](GUIDE.md#clan-system) |
| `clan-system.base / tasks / boosters / salaries / alliances / wars / points: enabled` | `true` | Switches for the clan parts: base, tasks, boosters, salaries, alliances, wars, capture points. [→](GUIDE.md#clan-153) |
| `clans/clans.yml`: `create`, `disabled-maps`, `rejoin-hours`, `novice-days`, `invite-hours`, `roles`, `levels`, `xp`, `bank`, `vault`, `home`, `chat`, `friendly-fire`, `tag`, `tag-styles`, `rubies`, `wipe`, `inactive`, `base`, `tasks`, `boosters`, `salaries`, `alliances`, `wars`, `points`, `fame` | | Every setting is explained inside the file. [→](GUIDE.md#clan-system) |
| `clans.enabled` | `true` | On/off. |
| `clans.command` / `aliases` | `clanbank` / `[cbank]` | Command. |
| `clans.currency` | `""` | Currency. |
| `clans.clan-placeholder` | `%simpleclans_clan_tag%` | Gives the clan name (Towny: `%townyadvanced_town%`). |
| `clans.leader-placeholder` | `%simpleclans_is_leader%` | Tells if the player is the leader (Towny: `%townyadvanced_is_mayor%`). |
| `clans.leader-values` | `["yes", "true"]` | Values that mean "leader". Only leaders withdraw. |
| `clans.show-in-top` | `false` | Clan banks in the top. |
| `clans.tax.enabled / amount / every-days` | `false / 100 / 7` | Members pay into the clan bank regularly. |

<a id="bot-notifications-trade"></a>
## Discord bot, notifications, limits, donations, pay menu, trade

Files: `shops/donations.yml`

| Setting | Default | What it does |
|---|---|---|
| `discord-bot.enabled` | `false` | `!balance [player]` and `!top [currency]` in Discord (needs DiscordSRV; link the account with `/discord link`). |
| `discord-bot.prefix` | `!` | Command prefix. |
| `discord-bot.channels` | `[]` | Channel ids where the bot answers (empty — all). |
| `discord-bot.top-map` | `default` | Maps `!top` shows: one, a list or `all`. |
| `discord-bot.top-size` | `10` | Places in `!top`. |
| `discord-bot.commands.balance / top` | `balance / top` | Names of the bot commands. |
| `notifications.enabled` | `true` | "+500$" above the hotbar and a sound when money comes in. |
| `notifications.actionbar` | `true` | Show it in the action bar. |
| `notifications.sound` | `entity.experience_orb.pickup` | Sound (empty — none). |
| `notifications.volume` / `pitch` | `0.6` / `1.4` | Sound volume and pitch. |
| `notifications.income-only` | `true` | Only incoming money. |
| `notifications.min-amount` | `0` | Smaller amounts are silent. |
| `notifications.types` | `[]` | Only these operation types (empty — all). |
| `pay-limit.enabled` | `true` | Daily `/pay` limit (against selling game money). |
| `pay-limit.limits.<currency>` | `dollars: 100000`, `rubies: 500` | Limit per day. No limit: `ibeconomy.bypass.paylimit`. |
| `donations.enabled` | `true` | `ibtopup <player> <amount> <payment-id>` for donation stores (Tebex, EasyDonate). The payment id is never delivered twice. |
| `donations.command` / `aliases` | `ibtopup` / `[ibdonate]` | Command. |
| `donations.console-only` | `true` | Only the console/RCON can run it; `false` — also players with `ibeconomy.topup`. |
| `donations.currency` | `rubies` | Donation currency. |
| `donations.broadcast` | `false` | Announce top-ups in chat. |
| `donations.bonus` | `{}` | Top-up bonus: `1000: 10` — from 1000, +10%. |
| `pay-menu.enabled` | `true` | `/pay` without arguments opens a menu of player heads → amount → confirmation. |
| `pay-menu.amounts` | `[10, 100, 1000, 10000, 100000]` | Amount buttons; "Other amount" is typed in chat. |
| `pay-menu.all-currencies` | `true` | A button to switch currency. |
| `pay-menu.hide-vanished` | `true` | Hide vanished admins. |
| `trade.enabled` | `true` | `/trade <player>` — a safe window for items and money; both confirm. |
| `trade.command` / `aliases` | `trade` / `[ibtrade]` | Command. |
| `trade.max-distance` | `32` | How close the players must be (`0` — anywhere on the same map). |
| `trade.same-map` | `true` | Trade on one map only: items and money can't move between maps, even with `max-distance: 0`. |
| `trade.currency` | `""` | Currency. |
| `trade.money-buttons` | `[100, 1000, 10000]` | "+amount" buttons. |

<a id="signs-holograms-greeting"></a>
## Signs, holograms, public top, join greeting, updates

**Signs.** Line 1 is the tag. `[Buy]` — buy from the server, `[Sell]` — sell to the server (admins create them). `[Trade]` on a chest — a player shop. `[SellAll]` — sells the whole inventory at `shops/prices.yml` prices. Line 2 — amount, line 3 — item (`hand` — the item in your hand), line 4 — price (`100`, `100 rubies`, for `[Trade]` `B 100 : S 60`).

Files: `shops/signs.yml`

| Setting | Default | What it does |
|---|---|---|
| `signs.enabled` | `true` | On/off. |
| `signs.currency` | `""` | Default currency. |
| `signs.tags.buy / sell / trade / sellall` | `[Buy] / [Sell] / [Trade] / [SellAll]` | Tags written on line 1. |
| `signs.colors.*` | `&1` | Color of the tag. |

**Holograms** — built in (TextDisplay, 1.19.4+). `/ibholo create [name] <template> [argument]`, `templates`, `set`, `text`, `move`, `delete`, `list`, `refresh`. Templates, texts, colours and animations are in `holograms/holograms-templates.yml` (the file explains every option); placed holograms are in `holograms/holograms.yml`.

Files: `holograms/holograms-settings.yml`

| Setting | Default | What it does |
|---|---|---|
| `holograms.enabled` | `true` | On/off. |
| `holograms.command` / `aliases` | `ibholo` / `[ibhologram]` | Command. |
| `holograms.size` | `10` | Places shown in a new top (`/ibholo set <name> size` changes one). |
| `holograms.animations` | `true` | Animations of all holograms (one hologram: `/ibholo set <name> animation on/off`). |
| `holograms.animation-ticks` | `2` | Frame speed: `2` — 10 frames a second, more — slower. |
| `holograms.clicks` | `true` | Clicks on holograms and buttons. |
| `holograms.click-cooldown-ms` | `600` | Pause between clicks of one player. |
| `holograms.view-distance` | `48` | From how far a hologram is refreshed and a personal hologram is shown. |
| `holograms.height` | `1.2` | How many blocks above your feet a new hologram is placed. |
| `holograms.separator` | `"&8&m       …"` | The `{line}` separator in templates. |
| `holograms.earn-types` | `[DEPOSIT, REWARD, SELL, ...]` | Which operations count as earnings for `week` and `day`. Add `PAY_IN` to count transfers too. |
| `holograms/holograms-templates.yml`: `background-mode` · `line-spacing` | `block` · `0.1` | 1.4.1: `block` — one background under the text, `lines` — a strip per line, `none` — no background; the gap between strips in parts of a line. `padding-top`/`padding-bottom` take fractions (0.5). Per hologram: `/ibholo set <name> background-mode|line-spacing|padding-top <value>`. [Own holograms](GUIDE.md#holograms). |

**Public top** — a web page for players: all-time, weekly and daily top. No login.

Files: `holograms/public-top.yml`

| Setting | Default | What it does |
|---|---|---|
| `public-top.enabled` | `true` | On/off. |
| `public-top.bind` / `port` | `0.0.0.0` / `8156` | Address and port. |
| `public-top.title` | `""` | Page title (empty — the standard title from `lang/`). |
| `public-top.language` | `""` | Page language (empty — `language`). |
| `public-top.size` | `25` | Places shown. |
| `public-top.currencies` / `maps` | `[]` | Which ones (empty — all). |
| `public-top.head-url` | `https://mc-heads.net/avatar/{name}/32` | Head pictures (empty — none). |
| `public-top.head-source` | `skin` | `skin` — heads from the player's skin on the server (CMI, SkinsRestorer, also in offline mode; the page serves `/head/<uuid>.png` itself); `url` — only `head-url`, as before. 1.4.5. |
| `public-top.accent-color` | `#f2c14e` | Main color of the page. |
| `public-top.refresh-seconds` / `cache-seconds` | `60` / `60` | How often data refreshes. |

**Join greeting** — a head drawn with blocks and money on every map, bank, top place, loan, daily and buttons. Test: `/ibe welcome [player]`.

Files: `admin/join-message.yml`

| Setting | Default | What it does |
|---|---|---|
| `join-message.enabled` | `true` | On/off. |
| `join-message.delay-ticks` | `20` | Delay after joining (20 ticks = 1 s). |
| `join-message.wait-for-login` | `true` | With AuthMe — show after `/login`. |
| `join-message.cmi-hint` | `true` | Console hint if CMI also greets players. |
| `join-message.head.enabled` / `url` | `true` / `mc-heads.net/avatar/{name}/8` | The 8×8 head. |
| `join-message.head.wait-seconds` | `5` | How many seconds to wait for the player's skin before the greeting (skin plugins apply it 1–3 s after joining). 1.4.5. |
| `join-message.maps` | `[]` | Maps to show (empty — all). |
| `join-message.hide-maps` | `[hub, lobby, spawn]` | Never shown. |
| `join-message.chat-width` | `320` | Chat width in pixels: a longer line of the greeting wraps and stays next to the head. |
| `join-message.hide-empty-maps` | `false` | Skip maps with nothing. |
| `join-message.show.balances / bank / top / loan / daily / buttons` | `true` | Which lines to show. |
| `join-message.buttons.bank / daily / history` | `/bank`, `/daily`, `/history` | Button commands (empty — no button). |
| `join-message.extra-lines` | `[]` | Your own lines (colors and placeholders work). |

**Update check** — looks for a new version and tells admins (`ibeconomy.update.notify`). Nothing is installed automatically. `/ibe update` checks now.

| Setting | Default | What it does |
|---|---|---|
| `update-check.enabled` | `true` | On/off. |
| `update-check.notify-admins` | `true` | Tell admins on join. |
| `update-check.interval-seconds` | `3600` | How often (at least 60). |
| `update-check.source` | `auto` | `auto` — Spigot, then GitHub; `spigot`; `github`. |
| `update-check.github-fallback` | `true` | Use GitHub when Spigot doesn't answer. |
| `update-check.spigot-resource-id` | `141083` | Plugin page on Spigot. |
| `metrics` | `true` | Anonymous [bStats](https://bstats.org) statistics: server count, players online, versions, country. Since 1.5.4 also: features used this week, what is turned off or on, language, number of maps and currencies, storage type, neighbour plugins, totals of players, clans, holograms, traders and operations. Only numbers and feature names: no IPs, nicknames, names of the server, maps or currencies, no amounts of money. Off: `false` here or `enabled: false` in `plugins/bStats/config.yml`. |

## Command names

`commands` renames the main commands. Each has `enabled`, `name`, `aliases`; `enabled: false` — the command is not registered. Needs a restart.

Files: `economy/bank.yml`

| Command | Default name | Default aliases |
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

`commands.override-other-plugins: true` — take these names even if CMI or EssentialsX registered them. Other features have `command` and `aliases` in their own section.

<a id="seasons-maps-realty"></a>
## Seasons, money between maps, region shop

Files: `economy/map-transfer.yml`

| Setting | Default | What it does |
|---|---|---|
| `seasons.enabled` | `true` | Before a map wipe (`/ibe reset`) the top of the map is saved as a season; `/halloffame <map> [n]`. |
| `seasons.command` / `aliases` | `halloffame` / `[hof, seasons]` | Command. |
| `seasons.keep-top` | `10` | Places saved. |
| `seasons.backup-before-wipe` | `true` | A full balance backup before every wipe. |
| `map-transfer.enabled` | `true` | `/mapmoney <to> <amount>` — move your own money to another map, with a fee. |
| `map-transfer.command` / `aliases` | `mapmoney` / `[movemoney]` | Command. |
| `map-transfer.currency` | `""` | Currency. |
| `map-transfer.no-return` | `true` | After Anarchy → Survival, never Survival → Anarchy (no ping-pong). |
| `map-transfer.once` | `false` | Each route only once. |
| `map-transfer.min` | `100` | Smallest amount. |
| `map-transfer.daily-limit` | `0` | Per day (`0` — no limit). |
| `map-transfer.routes` | `[]` | Allowed routes: `- {from: anarchy, to: survival, fee-percent: 30}`; `*` — any map. No route — not allowed. |

**Region shop** (needs WorldGuard 7). Make a region (`/rg define house1`), then `/realty add house1 sale 50000` or `rent 5000 7`.

Files: `land/realty.yml`

| Setting | Default | What it does |
|---|---|---|
| `realty.enabled` | `true` | On/off. |
| `realty.command` / `aliases` | `realty` / `[estate, houses]` | Command. |
| `realty.currency` | `""` | Default currency. |
| `realty.max-owned` | `3` | Regions per player (`0` — no limit; `ibeconomy.realty.unlimited`). |
| `realty.sell-back-percent` | `50` | `/realty sell` returns this percent. |
| `realty.warn-hours` | `24` | Reminder before rent ends. |
| `realty.confirm-menu` | `true` | Confirm purchases in a menu. |
| `realty.label.enabled` | `true` | "For sale" labels on the sides of houses. |
| `realty.label.new-houses` | `true` | Whether new houses get them. |
| `realty.label.sides` | `[north, south, east, west]` | On which sides. |
| `realty.label.height` | `1.2` | The bottom of the label above the ground, in blocks. |
| `realty.label.template` | `house` | Template from `holograms-templates.yml`. |
| `realty.cleanup.command-days` | `180` | `/realty cleanup` without days. |
| `realty.cleanup.min-days` | `180` | Fewer days are refused (half a year). |
| `realty.cleanup.refund-percent` | `75` | 1.4.4: % of the price the owner gets back when a home is taken for inactivity (`0` — nothing). |
| `realty.cleanup.auto` | `false` | 1.4.4: once a day take bought homes of owners away `auto-days` days. |
| `realty.cleanup.auto-days` | `365` | Auto cleanup threshold (a year). [How it works](GUIDE.md#realty-cleanup). |

<a id="earnings-and-mines"></a>
## Earnings and mines

**Earnings** — money for mobs and ore, paid once a minute.

Files: `economy/earnings.yml`

| Setting | Default | What it does |
|---|---|---|
| `earnings.enabled` | `true` | On/off. |
| `earnings.currency` | `""` | Currency. |
| `earnings.maps` / `disabled-maps` | `[]` / `[survival]` | Where it pays / never pays. |
| `earnings.ores-only-in-mines` | `false` | Ore pays only inside mines. |
| `earnings.action-bar` | `true` | Show "+amount". |
| `earnings.vip-bonus-percent` | `0` | Extra for `ibeconomy.earn.vip`. |
| `earnings.chunk-kill-limit` | `30` | Mobs that pay per chunk per window — mob farms stop paying. `0` — no limit. |
| `earnings.chunk-window-minutes` | `10` | The window. |
| `earnings.anti-abuse.no-spawner-mobs` | `true` | Spawner, egg and bred mobs, golems, split slimes don't pay. |
| `earnings.anti-abuse.no-placed-blocks` | `true` | Blocks placed by players don't pay. |
| `earnings.anti-abuse.no-silk-touch` | `true` | Silk touch doesn't pay. |
| `earnings.anti-abuse.hourly-cap` | `2000` | Most a player earns per hour (`0` — no cap). |
| `earnings.mobs.<MOB>` | `ZOMBIE: 2`, `ENDERMAN: 5`... | Money per mob. |
| `earnings.ores.<BLOCK>` | `DIAMOND_ORE: 15`... | Money per ore. |

**Mines** — areas that refill with ore. Select with `/ibmine wand` (or WorldEdit, or `pos1`/`pos2`), then `/ibmine create <name> [blocks|copy]`.

Files: `game/mines-settings.yml`

| Setting | Default | What it does |
|---|---|---|
| `mines.enabled` | `true` | On/off. |
| `mines.command` / `aliases` | `ibmine` / `[mine]` | Command. |
| `mines.default-blocks` | `{STONE: 60, COAL_ORE: 20, IRON_ORE: 15, GOLD_ORE: 5, DIAMOND_ORE: 3}` | Mix for `/ibmine create <name>` (block: weight). |
| `mines.wand-item` | `GOLDEN_AXE` | Selection axe. |
| `mines.auto-pickup` | `true` | Drops go straight into the breaker's inventory; what doesn't fit stays on the ground for them only. |
| `mines.auto-pickup-exp` | `true` | Ore experience goes straight to them too. |
| `mines.open-in-regions` | `true` | A new mine inside another WorldGuard region (hub, spawn) lets players break blocks only in the mine itself |

Each mine in `game/mines.yml`: `world`, `min`, `max`, `blocks`, `interval-minutes` (`0` — no timer), `reset-percent` (refill when this much is dug out).

<a id="more-features"></a>
## Income tax, goals, referrals, insurance, player loans, alt protection, promo codes, Bedrock

| Setting | Default | What it does |
|---|---|---|
| `income-tax.enabled` | `false` | A percent of income goes to the treasury. |
| `income-tax.currency` | `""` | Currency. |
| `income-tax.percent` | `5` | Percent. |
| `income-tax.min-income` | `0` | Smaller income isn't taxed. |
| `income-tax.types` | `[EARN, SELL, SIGN_SELL]` | Taxed income: also `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, CASINO_WIN, HOUSE_WIN, INTEREST`. |
| `income-tax.disabled-maps` | `[]` | No tax there. |
| `server-goals.enabled` | `true` | Players chip in together: `/goal give <goal> <amount>`; at the target your commands run. |
| `server-goals.command` / `aliases` | `goal` / `[goals, crowdfund]` | Command. |
| `server-goals.announce-from` | `1000` | Announce contributions from this amount (`0` — never). |
| `server-goals.goals.<id>` | `{}` | `name`, `currency`, `target`, `commands`. Or make them in game: `/goal create`. |
| `referrals.enabled` | `true` | A newcomer types `/referral <inviter>`; both get a reward after some playtime. |
| `referrals.command` / `aliases` | `referral` / `[ref, invitedby]` | Command. |
| `referrals.currency` | `""` | Currency. |
| `referrals.claim-within-minutes` | `60` | The newcomer must name the inviter within this playtime. |
| `referrals.required-minutes` | `120` | Playtime before rewards are paid. |
| `referrals.reward-referrer` / `reward-invitee` | `500` / `250` | Rewards. |
| `referrals.max-per-player` | `20` | Invites that count per player. |
| `referrals.block-same-ip` | `true` | Can't invite your own alt. |
| `referrals.commands` | `[]` | Commands (`%player%` — newcomer, `%inviter%`). |
| `insurance.enabled` | `true` | `/insurance buy <days>` — no money lost on death while insured. |
| `insurance.command` / `aliases` | `insurance` / `[insure]` | Command. |
| `insurance.currency` | `""` | Currency. |
| `insurance.price-per-day` | `100` | Price. |
| `insurance.max-days` | `30` | Longest insurance. |
| `insurance.cover-percent` | `100` | How much of the loss is covered. |
| `player-loans.enabled` | `true` | `/lend <player> <amount> <percent> <days>` — loans between players. |
| `player-loans.command` / `aliases` | `lend` / `[p2ploan]` | Command. |
| `player-loans.currency` | `""` | Currency. |
| `player-loans.max-active-per-borrower` | `3` | Loans at once per borrower. |
| `player-loans.max-percent` / `max-days` | `30` / `14` | Limits of an offer. |
| `player-loans.min-amount` / `max-amount` | `10` / `0` | Amount limits (`0` — none). |
| `player-loans.overdue-blocks-transfers` | `true` | Overdue borrowers can't send money until they pay. |
| `alt-protection.enabled` | `true` | Checks transfers between players from one IP. |
| `alt-protection.mode` | `notify` | `notify` — allow and tell admins; `block` — refuse. |
| `alt-protection.remember-ips` | `5` | Last IPs remembered per player. |
| `alt-protection.checks` | `[pay, trade, lend, referral]` | What is checked. Not checked: `ibeconomy.alts.bypass`. |
| `promo-codes.enabled` | `true` | `/promo <code>`. |
| `promo-codes.command` / `aliases` | `promo` / `[promocode]` | Command. |
| `promo-codes.codes.<CODE>` | `{}` | `amount`, `currency`, `uses` (`0` — unlimited), `per-player`, `expires` (`YYYY-MM-DD`), `permission`, `commands`. |
| `bedrock-menus.enabled` | `true` | Bedrock players (Geyser + Floodgate) get forms instead of chest menus. |
| `bedrock-menus.max-buttons` | `54` | Buttons per form. |

## Top rewards

Prizes for the best players of a period, separately on every map.

Files: `holograms/top-rewards.yml`

| Setting | Default | What it does |
|---|---|---|
| `top-rewards.enabled` | `true` | On/off. |
| `top-rewards.command` / `aliases` | `toprewards` / `[topprizes]` | Command. |
| `top-rewards.currency` | `""` | Currency. |
| `top-rewards.by` | `earned` | `earned` — who earned the most in the period (transfers don't count); `balance` — who has the most at the end. |
| `top-rewards.from-treasury` | `true` | Prizes come from the treasury; if it's short, the prize shrinks (`/treasury add`). `false` — new money. |
| `top-rewards.maps` / `skip-maps` | `[]` / `[hub]` | Which maps (empty — all) / which to skip. |
| `top-rewards.broadcast` / `discord` | `true` | Announce the winners. |
| `periods.<name>.enabled` | `true` | Period on/off (`week`, `month`, or add your own). |
| `periods.<name>.days` | `7` / `30` | Length. |
| `periods.<name>.rewards` | `[5000, 3000, 1000]` / `[15000, 9000, 3000]` | Prize for 1st, 2nd, 3rd... place. |
| `periods.<name>.commands` | `[]` | Commands per place: a list per place, `%player%`, `%place%`. |

## Block privates

A player places a private block and a WorldGuard region appears around it (needs WorldGuard 7). Each map has its own settings in `maps`. Commands: `/privat`, `/phome`.

Files: `land/private-blocks.yml`

| Setting | Default | What it does |
|---|---|---|
| `private-blocks.enabled` | `true` | On/off. |
| `private-blocks.command` / `aliases` | `privat` / `[privates]` | Command. |
| `private-blocks.home-command-enabled` | `true` | `/phome` on/off. |
| `private-blocks.home-command` / `home-aliases` | `phome` / `[privathome]` | Teleport command. |
| `private-blocks.cleanup.command-days` | `180` | 1.4.4: `/privat cleanup` without days. |
| `private-blocks.cleanup.auto` | `false` | 1.4.4: once a day remove privates of players away `auto-days` days. |
| `private-blocks.cleanup.auto-days` | `365` | Auto cleanup threshold (a year). [How it works](GUIDE.md#privat-cleanup). |
| `maps.<map>` | `anarchy`, `survival` | A map of privates, any name. Copy a block to add another map. |

### How `size` and `height` work

The private block is the center. The region goes the same number of blocks to every side of it:

- **Width and length** — `size`. The block itself plus `(size − 1) / 2` blocks to each side: `size: 5` is 2 + 1 + 2 = 5 blocks. Use odd sizes (5, 7, 11...) so the block stands exactly in the middle.
- **Height** — `height` blocks **down** from the block, the block's own layer, and `height` blocks **up**. Total height = `height` + 1 + `height`.
- **A cube** (anarchy) needs `height = (size − 1) / 2`:

| Type | `size` | `height` | Down + block + up | Region |
|---|---|---|---|---|
| iron | 5 | 2 | 2 + 1 + 2 = 5 | 5×5×5 |
| gold | 7 | 3 | 3 + 1 + 3 = 7 | 7×7×7 |
| diamond | 11 | 5 | 5 + 1 + 5 = 11 | 11×11×11 |
| emerald | 15 | 7 | 7 + 1 + 7 = 15 | 15×15×15 |
| netherite | 71 | 35 | 35 + 1 + 35 = 71 | 71×71×71 |

- **`height: 0`** — the full world height, from bedrock to the sky (the survival default). A private is never taller than the world.
- You can make any shape: `size: 11, height: 10` is 11×11 and 21 blocks tall.
- A new `height` or `size` applies only to privates placed after the change; placed ones keep their size.
- 1.2.2 changed the anarchy types with `height: 0` to cubes once. After that the values are yours.

Settings inside each map (anarchy value / survival value):

Files: `land/private-blocks.yml`

| Setting | Default | What it does |
|---|---|---|
| `enabled` | `true` / `true` | Map on/off. |
| `worlds` | `[anarchy]` / `[survival]` | Worlds of the map, names as in the server folder (nether and end are separate worlds). Elsewhere the block is a normal block. |
| `source` | `any` | `any` — any such block becomes a private (crafted, mined); `item` — only blocks from `/privat give` or `/privat shop`. |
| `sneak-places-normal-block` | `true` | Sneak to place a normal block. |
| `limit` | `3` | Privates per player on the map. More: `ibeconomy.privat.limit.<n>` or `ibeconomy.privat.unlimited`. |
| `max-members` | `10` | Players per private (`/privat add`). |
| `priority` | `10` | Region priority. Give spawn and hub 10+ — privates never overlap them. |
| `allow-inside-lower-priority` | `true` | A private can stand inside bigger zones with a lower priority; its rules win there. |
| `currency` | `""` | Currency of the shop, repairs and shield. |
| `flags` | `pvp: allow` / `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` | WorldGuard flags of every new private. Any flag works (`use: deny`, `greeting: "text"`). |
| `types.<type>.block` | `IRON_BLOCK`... | Block that becomes a private. Add your own types. |
| `types.<type>.name` | `""` | Name for players (empty — `privat-type-<type>` from `lang/`). |
| `types.<type>.size` | `5 / 7 / 11 / 15 / 71` | Width and length. |
| `types.<type>.height` | anarchy `2 / 3 / 5 / 7 / 35`, survival `0` | `0` — full world height. `N` — N blocks up and N down from the block, so `size: 5, height: 2` is a 5×5×5 cube. New height — for new privates only. |
| `types.<type>.durability` / `max-durability` | `1 / 3` ... `5 / 8` | Lives at the start / after upgrades. |
| `types.<type>.price` | `500 / 1500 / 5000 / 15000`, netherite `20` | Price in `/privat shop`. `0` — the type is not sold. New server: iron, gold, diamond, emerald. After an update: `0`. |
| `shop.title / rows / frame / fill` | `"" / 3 / GRAY_STAINED_GLASS_PANE / ""` | Look of the shop window: title, rows (`0` — as many as needed), glass for the frame and the fill. A block's place — `types.<type>.slot`. |
| `private-blocks.choose.title / frame / fill` | `"" / GRAY_STAINED_GLASS_PANE / ""` | Window of the map choice in the hub: title (empty — the usual one), glass for the frame and the fill. The maps' own `shop.frame` doesn't change it. |
| `shop.group` | `""` | Maps with the same word are under one button where a map is chosen. Empty — by itself: `anarchy1`, `anarchy2` → anarchy. |
| `types.<type>.repair-price` / `upgrade-price` | `500 / 5000` ... | Repair per point / upgrade per level. |
| `types.<type>.hidden` | — | `true` — the type is hidden from the start. |
| `types.<type>.source` | `""`, netherite `item` | Where this type comes from: `any` — crafted works too, `item` — only bought or given; empty — as in `source` of the map. |
| `types.<type>.currency` | `""`, netherite `rubies` | Currency of the price in `/privat shop` (`rubies` — for donation currency); empty — as in `currency` of the map. |
| `damaged-by` | anarchy `[TNT, CREEPER, END_CRYSTAL, WITHER, ...]`, survival `[]` | What takes durability. `[]` — privates are permanent: no hearts, no repair and upgrade in the menu. |
| `damage-radius` | `4.0` | Explosions closer than this to the block take 1. At 0 the block vanishes and the private is removed. |
| `damage-when-cancelled` | `true` | Take durability even when a WorldGuard flag cancelled the explosion. |
| `explosions-break-blocks` | `true` / `false` | TNT breaks blocks inside someone's private (raids). |
| `raid.seconds` | `120` | Raid mode after a hit: no removing, repairing or shield. |
| `raid.notify` | `true` / `false` | Title, sound and message to the owner and members. |
| `repair-delay-minutes` | `10` | Repair only this long after the last explosion. |
| `shield.enabled` | `true` / `false` | Paid anti-raid shield: explosions do nothing. |
| `shield.currency / price-per-hour / max-hours / cooldown-hours / options` | `"" / 2000 / 12 / 24 / [1, 3, 6, 12]` | Currency, price, longest shield, pause between shields, menu choices. |
| `hide.enabled` | `true` / `false` | Hidden private: only members see the hologram. |
| `hide.currency` / `price` | `rubies` / `100` | Its price. |
| `effects.enabled` | `true` | Effects for members inside their private. |
| `effects.minutes` | `60` | How long a bought effect lasts. |
| `effects.list.<effect>` | `invisibility, resistance, haste, speed, regeneration, night_vision` | `price`, `currency` (`""` — money, `rubies`), `level`, `types` (empty — all types), `icon`. |
| `enter-leave-message` | `chat` | Message when you enter or leave your own private: `chat`, `actionbar`, `off`. |
| `hologram.enabled` | `true` | Hologram above the block. |
| `hologram.lines` | `[type, owner, size, durability, shield, id]` / `[type, owner, size, id]` | Lines: `type, owner, size, durability` (hearts), `shield`, `id`. Durability and shield show only where the map has them. Without `lines` — automatic. |
| `hologram.height` | `1.3` | Height above the block. |
| `hologram.view-range` | `0.5` | Visible distance (`1.0` ≈ 64 blocks). |
| `hologram.owner-toggle` | `true` | `/privat holo off` — remove or return the label above your block. |
| `border-seconds` | `5` | Particle border after placing. |
| `lightning-on-place` | `false` | Harmless lightning when a private is placed. |
| `sounds.create` / `raid` | `block.beacon.activate` / `entity.wither.spawn` | Sounds. |
| `home.enabled` | `true` | `/phome [n]`. |
| `home.members` | `true` | Members can teleport too. |
| `home.from-worlds` | `[]` | From where (empty — anywhere). |
| `home.warmup-seconds` | `5` | Stand still before teleport (admins — at once). |
| `home.cooldown-seconds` | `60` | Pause between teleports. |
| `shop.enabled` | `true` | `/privat shop` — buy private blocks. |
| `shop.worlds` | `[]` | Where else it opens (e.g. the hub). |
| `shop.pay-map` | `""` | Whose money (empty — the map the player stands on). |

<a id="traders"></a>
## Traders (NPC)

Own traders without other plugins: `/ibtrader create <id> [preset|mob]`. The traders and their goods are saved in `shops/traders.yml` — the file explains every offer setting (`buy`, `sell`, `amount`, `stock`, `restock-minutes`, `daily-limit`, `permission`, `commands`, `price-drop-percent`...). Presets live in `shops/traders-templates.yml`: names and subtitles there are keys like `{t:trader-preset-farmer}` and follow the server `language`, so switching the language translates the traders. Since 1.3.1 an old `shops/traders.yml` is split by itself on start: placed traders stay, your own and changed presets move to `shops/traders-templates.yml`, a copy is kept as `shops/traders.yml.1.3.0.bak`.

Files: `shops/traders-settings.yml`

| Setting | Default | What it does |
|---|---|---|
| `traders.enabled` | `true` | On/off. |
| `traders.command` / `aliases` | `ibtrader` / `[ibnpc, traders]` | Admin command. |
| `traders.look-at-players` | `true` | New traders turn to the nearest player. |
| `traders.remote-permission` | `""` | **From a menu — for everyone (1.5.4).** Any player opens a trader with a menu button (`trader:ore-buyer`) without walking to the NPC. Want it only for privileges — write a permission in `shops/traders-settings.yml`, `traders.remote-permission: "ibeconomy.trader.remote"` (one shop: `ibeconomy.trader.remote.ore-buyer`), and give it to the group. Left click buys, right click sells. |
| `traders.animations` | `true` | Animated name above the head. |
| `traders.name-animation` | `"shimmer,#FFD36E,#FFFFFF,bold"` | Animation of the name (`none` — a still name). |
| `traders.label-background` | `"#90101018"` | Background of the name (`#AARRGGBB`, `none`). |
| `traders.label-template` | `trader` | 1.4.1: the hologram template for the label above traders (`holograms/holograms-templates.yml`): lines, width, background, scale, box, personal lines. A trader's own: `/ibtrader set <id> label <template>`. `""` — the simple label (the two settings above). |
| `traders.buy-to-treasury` | `true` | Money from purchases goes to the treasury. |
| `traders.sell-from-treasury` | `false` | `true` — the treasury pays for buy-backs (no money — no sale); `false` — new money, like `/sell`. |

Permissions: `ibeconomy.trader.admin` (OP) — `/ibtrader`; `ibeconomy.trader.use` (everyone) — trading. Money operations are `TRADER_BUY` / `TRADER_SELL` in the history and stats.

## Currency files

Each file in `currencies/` is one currency; the file name is its id (`dollars`, `rubies`). Copy a file to add a currency.

| Setting | Default (dollars / rubies) | What it does |
|---|---|---|
| `primary` | `true` / `false` | The main currency (Vault, shops, jobs). Exactly one. |
| `enabled` | `true` | On/off. |
| `name` / `name-plural` | `Dollar / Dollars`, `Ruby / Rubies` | Names. |
| `symbol` | `$` / `♦` | Symbol. |
| `format` | `{amount}{symbol}` / `{amount} {symbol}` | How amounts look. |
| `decimals` | `2` / `0` | Digits after the point. |
| `icon` | `GOLD_INGOT` / `EMERALD` | Item in menus. |
| `per-world-group` | `true` / `false` | `true` — own balance on every map; `false` — one for the server. |
| `starting-balance` | `500` / `0` | Money of a new player. |
| `starting-balance-per-group` | `{}` | Per map: `hub_group: 0` (or `/ibe startbalance`). |
| `max-balance` | `-1` | Maximum (`-1` — none). |
| `allow-negative` / `min-balance` | `false` / `0` | Debt allowed, and how low. |
| `pay.enabled` | `true` | Can be sent with `/pay`. |
| `pay.tax-percent` | `0` | Transfer tax. |
| `pay.minimum` | `1` | Smallest transfer. |
| `pay.cooldown-seconds` | `0` / `5` | Pause between transfers. |
| `protected-from-wipes` | `false` / `true` | A wipe needs `--force`. |
| `permission` | `""` | Who can see and use it (empty — everyone). |
| `command.name` / `aliases` | `""` / `rubies [ruby]` | Own command: `/rubies give|take|set`. |
| `show-in-top` | `true` | Listed in `/baltop`. |

<a id="cases"></a>
## Cases

Own cases without other plugins: `/ibcase create <id> <template>` turns the block you look at into a case. Placed cases are saved in `cases/cases.yml`; templates in `cases/cases-templates.yml` — what is inside (`rewards` with `weight`, `rarity`, `item`, `money`, `rank` + `time`, `key`, `totem`, `xp`, `commands`), the price (`price`, `currency`), `key`, `free-every-hours`, `daily-limit`, `pity`, and the `rarities`, `ranks` (LuckPerms groups with `weight`) and magic `totems` sections. Names `{t:key}` follow the server `language`. Keys: `/ibcase givekey <player> <template> [amount] [virtual|item]`.

Files: `cases/cases-settings.yml`

| Setting | Default | What it does |
|---|---|---|
| `cases.enabled` | `true` | On/off. |
| `cases.disabled-maps` | `[hub]` | Maps cases don't work for. A case with a map (`/ibcase create <id> <template> <map>`) pays to that map even in the hub. |
| `cases.command` / `aliases` | `ibcase` / `[cases, crates]` | Command. |
| `cases.animation` | `circle` | On a block: `circle` (default) · `spin` · `beam` · `quad` · `roulette` · `wheel` · `blind` — see the [guide](GUIDE.md#case-animations). |
| `cases.menu-animation` | `roulette` | Without a block (hologram, NPC, `/ibe open`): `roulette` (default) · `wheel` · `blind` · `quad`. |
| `cases.lower-rank` | `reroll` | A rank the player already has or lower dropped: `reroll` — another prize; `compensate` — give back the key or money. |
| `cases.show-chances` | `true` | Percents in the menu. |
| `cases.broadcast` / `discord` | `true` / `true` | Announce prizes of rarities with `broadcast: true` in chat / Discord. |
| `cases.command-open` | `false` | Players may open any case menu with `/ibcase open <template>`. |
| `cases.hologram` / `animations` | `true` / `true` | The text above the block / its animation. |
| `cases.fireworks` | `true` | Firework for epic and legendary prizes. |
| `cases.name-animation` | `"gradient,#FFB347,#FF5E62,bold"` | Animation of the name (`none` — still). |
| `cases.label-background` | `"#90101018"` | Hologram background (`#AARRGGBB`). |
| `cases.hologram-height` / `icon-height` / `view-distance` | `1.15` / `0.45` / `48` | Heights above the block and how far the hologram is shown. |
| `cases.key-item` | `TRIPWIRE_HOOK` | What a key item looks like. |
| `cases.history-size` | `20` | How many last prizes `/ibcase history` keeps. |
| `cases.above` | `none` | Above the case: `none` (only the text) · `key` · `preview` (prizes in turn). |
| `cases.effect` / `effect-color` | `ring` / `""` | Particles around a case: `helix` · `ring` · `vortex` · `beacon` · `sparkle` · `flame` · `none`; colour `#RRGGBB`. |

`animation`, `menu-animation` are defaults; `animation`, `effect`, `effect-color`, `above` and `hologram` can be set for each case in `cases/cases-templates.yml` — a line in the case wins.

**Own prizes for a map (1.5.0):** `maps` inside a case in `cases/cases-templates.yml`. `maps: {}` — the common prizes everywhere. The name of a map is a group from `world-groups`, its short name or a world name; an unknown name gives a warning in the console. By command: `/ibcase template map donate here copy|empty|reset` and `/ibcase addprize`. → [One case, its own prizes on every map (1.5.0)](GUIDE.md#case-maps)

Permissions: `ibeconomy.case.admin` (OP) — creating cases, keys and totems; `ibeconomy.case.use` (everyone) — opening. Money operations are `CASE_OPEN` / `CASE_WIN` / `CASE_REFUND` in the history. Placeholders: `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` (+ `_<template>`), `%ibeco_cases_opened%`.

<a id="casino"></a>
## Casino

Nine games and the `/casino` menu — [how they work](GUIDE.md#casino). Off by default. `<game>` — `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`.

Files: `game/casino.yml`

| Setting | Default | What it does |
|---|---|---|
| `casino.enabled` | `true` | On/off for the whole casino (gambling). |
| `casino.command` / `aliases` | `casino` / `[]` | The menu command. |
| `casino.allow-extra-currencies` | `false` | Rubies and other extra currencies may be bet (`false` — only the primary one, whatever `currency` says). |
| `casino.daily-loss-limit` | `0` | How much a player may lose a day in all games together; `0` — no limit. |
| `casino.broadcast-win` | `10000` | Announce wins bigger than this in chat; `0` — never. |
| `casino.block-alts` | `true` | No games against your own alt (same IP). |
| `casino.disabled-maps` | `[hub]` | Maps nobody can play for, e.g. `[hub]`. A hologram, button, NPC or slot machine with a map plays for its map even in the hub. |
| `casino.<game>.enabled` | `true` | On/off for one game. |
| `casino.<game>.command` / `aliases` | — | The game's command (`/coinflip` `[cf]`, `/jackpot` `[jp]`, `/rps`, `/crash`, `/roulette`, `/mines`, `/tower`, `/slots`, `/blackjack` `[bj]`). |
| `casino.<game>.currency` | `""` | Currency; `""` — the primary one. |
| `casino.<game>.min` / `max` | `10` / `100000` · `50000` · `10000` | Bet limits (player games 100000, server games 50000, slots 10000). |
| `casino.<game>.daily-plays` | `10` · `0` | Plays a day per player: server games `10`, player games `0`; `0` — no limit. `ibeconomy.casino.unlimited` ignores it. |
| `casino.<game>.quick-bets` | `[100, 1000, 5000, 10000]` | Bet buttons in the game's menus. |
| `casino.coinflip\|jackpot\|rps.fee-percent` | `5` | Fee from the players' pot to the treasury, %. |
| `casino.coinflip.max-open` / `expire-minutes` | `3` / `10` | Open bets per player on the board · how long they wait. |
| `casino.coinflip.expire-seconds` | `60` | How long a direct challenge waits. |
| `casino.coinflip.broadcast-bet` | `10000` | Announce bets bigger than this in chat; `0` — never. |
| `casino.jackpot.duration-seconds` / `wait-minutes` / `max-players` | `60` / `5` / `20` | Round length after the second player · refund if nobody joins · players per round. |
| `casino.rps.expire-seconds` / `pick-seconds` | `60` / `20` | How long a challenge waits · time to pick. |
| `casino.crash\|mines\|tower.house-edge` | `10` | The server's edge, %. |
| `casino.crash.betting-seconds` / `speed` / `max-multiplier` | `10` / `0.08` / `50` | Betting time · how fast the multiplier grows · the highest point. |
| `casino.roulette.round-seconds` | `30` | Time between spins. |
| `casino.roulette.payout-red` / `payout-black` / `payout-green` | `2` / `2` / `14` | Payouts (× the bet) for red, black, green. |
| `casino.mines.default-mines` | `3` | Mines when the amount is given without them. |
| `casino.tower.default-mode` | `medium` | `easy` (4 tiles) · `medium` (3) · `hard` (2). |
| `casino.slots.play-by-command` | `false` | `/slots` opens slots anywhere (without a machine). |
| `casino.slots.symbols` | 6 symbols | Symbols: `item`, `weight` (how often), `pay3` (three of a kind, × the bet), `pay2` (a pair). The slot menu shows the return %. |

Also: `treasury.collect.casino` (`true`) — the jackpot and RPS fee goes to the treasury (`treasury.collect.coinflip` for the coin flip). History types: `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND`, `HOUSE_BET`, `HOUSE_WIN`. Slot machines are saved in `casino-slots.yml`. Permissions: `ibeconomy.casino`, `ibeconomy.casino.<game>`, `ibeconomy.casino.admin`, `ibeconomy.casino.unlimited`.

<a id="auction"></a>
## Auction and mail

`/ah` and `/ibmail` — [how they work](GUIDE.md#auction). Every map has its own auction.

Files: `shops/auction.yml`

| Setting | Default | What it does |
|---|---|---|
| `auction.enabled` | `true` | On/off. |
| `auction.command` / `aliases` | `ah` / `[auction]` | The auction command. |
| `auction.mail-command` / `mail-aliases` | `mail` / `[parcels]` | The mail command. |
| `auction.disabled-maps` | `[hub]` | The auction doesn't open on these maps; the player sees where it works. Mail works everywhere. |
| `auction.currencies` | `[dollars]` | Currencies to sell for; the first one is used when none is typed. |
| `auction.duration-hours` / `bid-duration-hours` | `48` / `24` | How long a fixed-price lot · an auction with bids lasts. |
| `auction.bid-step-percent` | `5` | The next bid is at least this much % higher. |
| `auction.anti-snipe-seconds` | `60` | A bid in the last seconds extends the auction by this time. |
| `auction.listing-fee-percent` | `0` | A fee for listing and repricing, % of the price, to the treasury. |
| `auction.tax` | `default: 5`, VIP 4 … Ultra 1 | Sale tax % by permission; the smallest one the player has counts. Any permission or group. |
| `auction.limits` | `default: 5`, VIP 7 … Ultra 20 | Lots at once by permission; the biggest one counts. |
| `auction.price-limits.<currency>.min` / `max` | `1` / `0` | Price limits; `0` — no limit. |
| `auction.blacklist` | bedrock, barrier, command blocks, spawner… | Items that can't be sold or sent. |
| `auction.parcels` | `true` | `/ibmail send`. |
| `auction.mail-own-command` | `ibmail` | our mail under its own name: CMI and EssentialsX often take `/mail`, `/ibmail` is always ours; the plugin's messages use it. `""` — not needed (1.5.8) |
| `auction.announce` / `announce-from` | `false` / `1000` | Announce new lots from this price on their map. |

Also: `treasury.collect.auction` (`true`) — the tax and fees go to the map's treasury. Lots and mail are kept in `auction-data.yml`. History: `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`. Permissions: `ibeconomy.auction`, `ibeconomy.auction.admin`.

<a id="quests"></a>
## Quests

`/quests` — [how they work](GUIDE.md#quests).

Files: `game/quests.yml`

| Setting | Default | What it does |
|---|---|---|
| `quests.enabled` | `true` | On/off. |
| `quests.command` / `aliases` | `quests` / `[tasks]` | The command. |
| `quests.disabled-maps` | `[hub]` | Quests don't count here. |
| `quests.maps` | `[]` | Maps with their own quests and progress; empty — all but `disabled-maps`. |
| `quests.currency` | `""` | Currency of money rewards; `""` — the primary one. |
| `quests.daily-count` / `weekly-count` | `3` / `2` | Quests a player gets per day · per week. |
| `quests.pool.<id>.period` | `daily` | `daily` or `weekly`. |
| `quests.pool.<id>.type` | — | `sell-money`, `sell-items`, `mine`, `kill`, `case-open`, `auction-sell`, `auction-buy`, `casino-play`, `casino-win`, `daily`; 1.5.7: `chop`, `auction-lot`, `helper`, `job-join`, `clan-join`, `privat-place`, `shop-buy`, `kit`, `menu`, `bank`, `pay`, `order`, `realty`, `map-visit`. |
| `quests.pool.<id>.filter` | `""` | Material, mob, case or game (part of the name works: `DIAMOND`). |
| `quests.pool.<id>.target` | — | How much is needed. |
| `quests.pool.<id>.name` / `icon` | — | Name (`{t:key}` works) · icon. |
| `quests.pool.<id>.maps` | `[]` | Only these maps; empty — any. |
| `quests.pool.<id>.reward` | — | `money`, `currency`, `xp` (season pass), `commands`. |

<a id="season-pass"></a>
## Season pass

`/pass` — [how it works](GUIDE.md#season-pass).

Files: `game/pass.yml`

| Setting | Default | What it does |
|---|---|---|
| `pass.enabled` | `true` | On/off. |
| `pass.command` / `aliases` | `pass` / `[battlepass]` | The command. |
| `pass.reset` | `monthly` | A new season: `monthly`, `weekly`, `never`. |
| `pass.mode` | `per-map` | `per-map` — own pass on every map; `server` — one for the server, money to the chosen map. |
| `pass.maps` / `disabled-maps` | `[]` / `[hub]` | Maps with a pass (per-map); empty — all but `disabled-maps`. |
| `pass.map-levels.<map>` | `{}` | Own levels and rewards for a map (otherwise `levels`). |
| `pass.xp-per-level` | `100` | XP per level. |
| `pass.premium-permission` / `premium-name` | `group.vip` / `VIP` | Who gets the premium branch · how it is called in the menu. |
| `pass.levels.<n>.free` / `premium` | 10 levels | A reward: `money`, `currency`, `commands`, `text`, `icon`. |

<a id="economy-events"></a>
## Economy events

[How they work](GUIDE.md#economy-events).

Files: `economy/economy-events.yml`

| Setting | Default | What it does |
|---|---|---|
| `economy-events.enabled` | `true` | On/off for all events. |
| `economy-events.announce` | `true` | Announce the start and end in chat. |
| `economy-events.click` | `chat` | `/events` and a hologram click: `chat` — a list in chat, `menu` — a menu. |
| `economy-events.command` / `aliases` | `events` / `[ecoevents]` | The event list command. |
| `economy-events.list.<id>.enabled` | `false` (examples) | On/off for one event. |
| `economy-events.list.<id>.name` | — | Name (`{t:key}` works). |
| `economy-events.list.<id>.days` | `[]` | `MON`…`SUN`; empty — every day. |
| `economy-events.list.<id>.from` / `to` | `"00:00"` / `"23:59"` | Time (server); can go over midnight. |
| `economy-events.list.<id>.earnings-multiplier` | `1` | Money for mobs and ore ×N. |
| `economy-events.list.<id>.sell-multiplier` | `1` | `/sell` prices ×N. |
| `economy-events.list.<id>.quest-xp-multiplier` | `1` | Quest pass XP ×N. |
| `economy-events.list.<id>.shop-discount` | `0` | Donation shop discount, %. |
| `economy-events.list.<id>.casino-edge-minus` | `0` | Lower the casino house edge by this many %. |
| `economy-events.list.<id>.maps` | `[]` | Only these maps; empty — all. |

<a id="main-menu"></a>
## Main menu

[How it looks](GUIDE.md#main-menu).

Files: `interface/menu.yml`

| Setting | Default | What it does |
|---|---|---|
| `menu.enabled` | `true` | On/off. |
| `menu.command` / `aliases` | `ibmenu` / `[]` | Command. |
| `menu.style` | `chest` | `auto` — a Minecraft dialog window on server and client 1.21.6+, a chest for everyone else; `dialog` — always try the window; `chest` — always a chest (the default since 1.5.5, a normal chest for everyone). |
| `menu.columns` | `2` | Buttons per row in the window (1-4). |
| `menu.button-width` | `150` | Button width in the window. |
| `menu.hide-unavailable` | `true` | Hide buttons of disabled features. |
| `menu.home-button` | `true` | "Back" at the bottom of windows: to the window the player came from; `false` — no button |
| `menu.home-menu` | `hub` | Your own "main" menu from `menus/` (file name without `.yml`) for maps without a menu of their own (`hand-item: true`). `hub` — the hub menu (default), `""` — the economy menu |
| `menu.one-world-preview` | `true` | A new server with one world and no maps set up: the menus, shops, kits, storage and blacksmith of the Anarchy and Survival maps open to look around, the chat says what to set up. Goes off by itself once your world is in `maps` of a map menu. `false` — never open |
| `menu.hub-world` / `menu.hub-use-command` | `hub` / `true` | World for `[action] hub` when there is no `/hub` command (any case). `hub-use-command: false` — always teleport to this world. 1.4.5. |
| `menu.windows` | `true` | 1.5.7: `/termdeposit`, `/exchange`, `/loan`, `/lottery` and others without words open a [window with buttons](GUIDE.md#windows). `false` — they answer in the chat as before. Commands with words work either way |
| `menu.dialog-screens` | `true` | Windows for features too (1.21.6+): bank, term deposits, exchange, lottery, insurance, bounties, shared accounts, goals, daily reward, top. `false` — their old chest menus and chat. |
| `menu.clan-dialogs` | `true` | Clans: amounts, the name, tag and description are typed in a window (1.21.6+). `false` — in chat. The clan menus themselves are always chests. |
| `menu.extra-lines` | `[]` | Your own lines under the balance (`&` colours, PlaceholderAPI). |
| `menu.buttons.<id>.action` | the id | A click action like holograms' `click`: `bank`, `deposits`, `pay`, `history`, `shop`, `auction`, `quests`, `pass`, `casino:menu`, `top`, `daily`, `mail`, `realty`, `privat-shop`, `clan`, `exchange`, `bounty`, `lottery`, `trader:<id>`, `case:<template>`... |
| `menu.buttons.<id>.command` | — | A player command instead of an action; `{player}`, `{amount}`, `{text}` are filled from `inputs`. |
| `menu.buttons.<id>.inputs` | `[]` | Window fields (`player`, `amount`, `text`). In a chest the command goes into the chat line. |
| `menu.buttons.<id>.icon` / `color` / `title` / `symbol` / `permission` | — | Chest item, name colour, own name (empty — from lang), permission (no permission — no button). `symbol` — a symbol before the name (`""` — none). |
| `menu.admin.enabled` / `permission` | `true` / `ibeconomy.menu.admin` | The admin section (`/ibmenu admin`). |
| `menu.admin.buttons.<id>` | players, give, take, set, history, treasury, holograms, traders, backup, update, reload | Same fields as buttons; each has its own permission. |

<a id="custom-menus"></a>
## Custom menus (1.4.5)

[How it looks](GUIDE.md#custom-menus).

Files: `interface/custom-menus.yml`

| Setting | Default | What it does |
|---|---|---|
| `custom-menus.enabled` | `true` | On/off. |
| `custom-menus.command / aliases` | `ibmenus / [cmenu]` | The command: open, list, reload. |
| `custom-menus.folder` | `menus` | Folder of menu files inside plugins/IBEconomy. |
| `custom-menus.buy-sound / sell-sound` | `ENTITY_EXPERIENCE_ORB_PICKUP` | Sound after buying / selling a shop good. |
| `custom-menus.dynamic-prices.enabled` | `false` | Floating prices of shop: goods. |
| `custom-menus.dynamic-prices.step / change-percent` | `64 / 5` | Every step items bought/sold move the price by change-percent %. |
| `custom-menus.dynamic-prices.min-percent / max-percent` | `50 / 200` | Price limits in % of the base price. |
| `custom-menus.dynamic-prices.recover-percent-per-hour` | `10` | How fast the price returns to normal. |
| `custom-menus.dynamic-prices.per-map` | `true` | Each map has its own price. |

<a id="jobs"></a>
## Jobs (1.4.5)

[How it looks](GUIDE.md#jobs).

Files: `game/jobs.yml`

| Setting | Default | What it does |
|---|---|---|
| `jobs.enabled / command / aliases` | `true / jobs / [job]` | On/off and the command. |
| `jobs.currency` | `""` | Currency of the pay (empty — primary, money of the map). |
| `jobs.max-jobs / max-jobs-permissions` | `1 / {ibeconomy.jobs.vip: 2}` | Jobs at once; more by permission. |
| `jobs.rejoin-cooldown-minutes / keep-level` | `30 / true` | Pause after quitting; keep the level after quitting. |
| `jobs.max-level / level-bonus-percent` | `50 / 5` | Top level; +% pay per level. |
| `jobs.xp-base / xp-power / xp-per-money` | `100 / 1.5 / 1` | XP to next level = xp-base × level^xp-power; XP per 1 of pay. |
| `jobs.action-bar / disabled-maps` | `true / [hub, lobby, spawn]` | Pay text above the hotbar; maps where jobs don't pay. |
| `jobs.anti-abuse.no-placed-blocks / no-spawner-mobs` | `true / true` | Don't pay for placed blocks and spawner mobs. |
| `jobs.list.<job>` | `woodcutter, miner, farmer, hunter, fisher, builder, terraformer, weaponsmith, enchanter` | name, description, icon, permission, break / harvest / kill / fish / place: {KEY: pay}, level-commands: {N: [...]}. |

<a id="boosters"></a>
## Boosters (1.4.5)

[How it looks](GUIDE.md#boosters).

Files: `game/boosters.yml`

| Setting | Default | What it does |
|---|---|---|
| `boosters.enabled / command / aliases` | `true / booster / [boosters, boost]` | On/off and the command. |
| `boosters.applies-to` | `[earnings, sell, jobs]` | What boosters multiply. |
| `boosters.stack` | `true` | Personal × global multiply; false — the bigger one. |
| `boosters.to-treasury` | `true` | Money for boosters goes to the treasury. |
| `boosters.list.<id>` | `x1_5, x2, x2-rubies` | name, multiplier, minutes, price, currency (empty — primary; rubies), global, icon, permission, enabled. |

<a id="top-statues"></a>
## Top statues (1.4.5)

[How it looks](GUIDE.md#top-statues).

Files: `holograms/top-statues.yml`

| Setting | Default | What it does |
|---|---|---|
| `top-statues.enabled / command / aliases` | `true / ibstatue / [ibstatues, topstatue]` | On/off and the command. |
| `top-statues.style / armor / marker` | `stand / true / true` | stand or head; armour by place; no hitbox. |
| `top-statues.check-seconds` | `5` | How often statues are checked and updated. |
| `top-statues.label-height / head-scale / background-alpha` | `2.35 / 1.6 / 64` | Label height, head size (head style), label background. |
| `top-statues.podium-spacing / podium-heights` | `2.0 / [0, 0, 0]` | Distance between podium statues and their lift. |
| `top-statues.colors / lines` | `1 &6, 2 &f, 3 &#CD7F32` | Place colours and the label lines ({color} {place} {name} {amount} {currency} {map}). |

Files: `game/daily.yml` · `shops/traders-settings.yml`

| Setting | Default | What it does |
|---|---|---|
| `daily.milestones` | `7: 1000, 14: 3000, 30: 50 rubies` | Streak day → amount, currency, commands, broadcast (1.4.5). |
| `traders.floating-prices` | `true` | Floating trader prices (price-drop-*, price-rise-*); false — fixed (1.4.5). |
| `traders.shop-floor` | `true` | `true` — the coin merchant never sells cheaper than the `/shop` of the map he stands on |

<a id="menu-items"></a>
## Menu items (1.4.5)

[How it looks](GUIDE.md#menu-items).

Files: `interface/menu-items.yml`

| Setting | Default | What it does |
|---|---|---|
| `menu-items.enabled` | `true` | On/off. |
| `menu-items.give-on` | `[join, world-change, respawn]` | When the items are given. |
| `menu-items.held-slot / delay-ticks` | `-1 / 4` | Slot to select after giving (-1 — leave); delay after join. |
| `menu-items.protect / left-click / open-from-inventory` | `true / true / true` | Can't be put into a chest; left click opens too; a right click in the inventory opens. |
| `menu-items.movable / hide-on-drop / hidden-until` | `true / true / world-change` | The item moves around the player's own inventory; Q hides it, and it comes back on every entry to a map (`join` — only on the next join). |
| `menu-items.replace-old-items / disabled-gamemodes` | `true / [SPECTATOR]` | Replace old ItemJoin items; game modes without items. |
| `menu-items.items.<id>` | `hub, anarchy, survival, main` | worlds ("*" — others), except-worlds, slot, material, name, lore, glow, model-data, open (menu) or action, permission. |

<a id="join-kits"></a>
## Kits: on join, by command and by click (1.4.6–1.4.7)

[How it looks](GUIDE.md#join-kits). The kits themselves are in `plugins/IBEconomy/game/kits.yml` — every option is described at the top of that file.

| Setting | Default | What it does |
|---|---|---|
| `join-kits.enabled` | `true` | On/off. |
| `join-kits.on-world-change / delay-ticks` | `true / 20` | Also check on world change; delay after join (20 = 1 s). |
| `join-kits.to-treasury` | `true` | Money for paid kits goes to the treasury. |

<a id="promotions"></a>
## Shop promotions and /sell prices

Files: `shops/sell.yml`

| Setting | Default | What it does |
|---|---|---|
| `sell.floating.per-map` | `true` | Every map has its own floating `/sell` price: wheat sold on Anarchy gets cheaper only on Anarchy. `false` — one price for all maps. |
| `shops/shop.yml`: `sale: {percent, until}` | — | A sale on one item until a date (`"2026-12-31 23:59"`, empty — no end); the old price is crossed out. |
| `shops/shop.yml`: `stock` | — | How many pieces the whole server can buy; the lore shows what is left, then "Sold out". |
| `shops/shop.yml`: `daily-deal: {percent}` | — | One item of the shop a day (the same for everyone) is the item of the day with this discount. |

Discounts don't add up: the biggest of the sale, the item of the day, the rank discount and the [event](#economy-events) discount counts. [How it looks](GUIDE.md#donation-shop).

**Upgrading from 1.3.x.** `config-version` is now `12` (1.4.0). On the first start the sections `auction`, `quests`, `pass`, `economy-events`, `sell.floating.per-map` and `treasury.collect.auction` are added to `config.yml` with comments; your values are not touched. New hologram templates (`auction`, `quests`, `pass`, `eco-event`, `auction-top`, `quests-top`) and trader presets are added to `holograms/holograms-templates.yml` and `shops/traders-templates.yml` on start and on `/ibe reload`. To get the new version of a template you already have, delete it from the file and run `/ibe reload`. **Since 1.4.1** (`config-version: 13`) the first start also repairs the files once: `config.yml`, `shops/shop.yml`, `holograms/holograms-templates.yml`, `shops/traders-templates.yml` and `cases/cases-templates.yml` get the order and comments of a fresh install, every missing setting is added (your own lists — maps, quests, levels, events, rank ladders, shops — are not touched), empty values where `false` should be get `false` again, the old `coinflip:` section is removed. Your values are kept; a copy of every changed file is saved as `*.before-1.4.1`.

<a id="v150"></a>
## New in 1.5.0: orders, market, shops, seller chest, paid commands, votes

[Setup wizard](GUIDE.md#setup-wizard) · [In-game editor](GUIDE.md#editor) · [Buy orders](GUIDE.md#orders) · [Market and price history](GUIDE.md#market) · [Player shops: showcase and search](GUIDE.md#player-shops) · [Seller chest and wand](GUIDE.md#sell-chests) · [Paid commands](GUIDE.md#command-costs) · [Vote rewards](GUIDE.md#votes) · [Auto-balance](GUIDE.md#auto-balance) · [Dupe watch](GUIDE.md#dupe-watch)

Files: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml`

| Setting | Default | What it does |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | On/off, the command and its aliases. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Currencies an order may use; maps without orders. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Hours until an order closes and the money returns; the most items in one order. |
| `orders.tax / limits` | `5 / 5` | Seller's tax, % and how many orders at once — permission ladders. |
| `orders.announce / blacklist` | `false / []` | Announce new orders to the map; items that can't be ordered. |
| `auction.price-history.enabled / days` | `true / 30` | Price history in `/ah`; how many days are kept. |
| `market.sell-price-multiplier` | `1.65` | Base price of `auto` goods = `/sell` price × this number. Lower than 1.5 may let players resell at a profit. |
| `market.shop-floor` | `true` | `true` — an item with its own price in the map's `/shop` is never sold cheaper on the market |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | How far the price may move from the base; the gap between the buy and sell price. |
| `market.step / move-percent` | `256 / 5` | How many items move the price and by how many %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | How fast the price returns to the base; random movement per hour. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Daily market earnings per player (permission ladder, 0 — no limit); the most items per trade. |
| `market.per-map / disabled-maps` | `true / [hub]` | Own prices on every map; maps without the market. |
| `shops/exchange-market.yml`: `goods` | `auto` | Goods: `auto`, a number or `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Showcase above the chest: on/off, price label, hide empty shops, height, size, view distance. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Teleport from `/findshop` (also needs the permission); cooldown. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Coordinates in `/findshop`; the command with your own shops. |
| `player-shops.server-signs` | `true` | Show server `[Buy]` / `[Sell]` signs in `/findshop`, marked "Server shop". |
| `sell-chests.daily-limit` | `10000` | Hard daily money limit shared by all chests and the wand of a player. There is no "unlimited". |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | How often the chest sells, % of the `/sell` price, chests per player, price of `/sellchest buy` (0 — not sold). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Wand item, uses (0 — unlimited), % of the `/sell` price, price of `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Where the wand works inside claims: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Whether boosters and events raise this income (the limit stays). |
| `command-costs.commands.<command>` | `0` | Price of a command: `0` — free, `50`, `"5 rubies"`; `"kit vip"` — only with this argument. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | From which price to ask for a repeat (0 — never); tell what was charged; put the money into the treasury. |
| `votes.money / currency / commands` | `250 / "" / []` | Money and console commands for every vote. |
| `votes.streak / party` | `3, 7 / 50` | Gifts for days in a row; a shared goal for everyone online. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Sites in `/vote`; the map for dollars from the hub; how many votes wait for an offline player. |
| `auto-balance.enabled / report-only` | `false / false` | Off by default; `report-only: true` — only a report, nothing changes. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Growth goal, % a day; allowed deviation; the biggest step a day; limits of the income change. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | What it changes; over how many days growth is measured; the hour of the check. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | How many items "from nowhere" cause an alert; how often to check. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Freeze the player's money on an alert; hidden numbers on unstackable valuables. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Taxed income now includes job pay and the seller chest (added to your list automatically). |

<a id="v151"></a>
## New in 1.5.1: achievements, collections, contracts, live auction, gifts, wipe

[Achievements](GUIDE.md#achievements) · [Collections](GUIDE.md#collections) · [Server contracts](GUIDE.md#contracts) · [Live auction](GUIDE.md#live-auction) · [My stats](GUIDE.md#my-stats) · [Gifts from the donation shop](GUIDE.md#gifts) · [Cases with the mouse](GUIDE.md#case-editor) · [Checking the settings](GUIDE.md#doctor) · [Shops from ShopGUI+ and EconomyShopGUI](GUIDE.md#shop-import) · [Managing from the site and the Discord report](GUIDE.md#web-manage) · [Scheduled money wipe](GUIDE.md#wipe-schedule) · [Files in folders, holograms, placeholders](GUIDE.md#v151-files)

Files: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml` · `game/contracts-settings.yml` · `admin/web-panel.yml` · `admin/wipe-schedule.yml` · `shops/donation-market.yml` · `holograms/player-tops.yml` · `holograms/top-rewards.yml` · `shops/traders-settings.yml`

| Setting | Default | What it does |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | On/off, the command and its aliases. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Currencies an order may use; maps without orders. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Hours until an order closes and the money returns; the most items in one order. |
| `orders.tax / limits` | `5 / 5` | Seller's tax, % and how many orders at once — permission ladders. |
| `orders.announce / blacklist` | `false / []` | Announce new orders to the map; items that can't be ordered. |
| `auction.price-history.enabled / days` | `true / 30` | Price history in `/ah`; how many days are kept. |
| `market.sell-price-multiplier` | `1.65` | Base price of `auto` goods = `/sell` price × this number. Lower than 1.5 may let players resell at a profit. |
| `market.shop-floor` | `true` | `true` — an item with its own price in the map's `/shop` is never sold cheaper on the market |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | How far the price may move from the base; the gap between the buy and sell price. |
| `market.step / move-percent` | `256 / 5` | How many items move the price and by how many %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | How fast the price returns to the base; random movement per hour. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Daily market earnings per player (permission ladder, 0 — no limit); the most items per trade. |
| `market.per-map / disabled-maps` | `true / [hub]` | Own prices on every map; maps without the market. |
| `shops/exchange-market.yml`: `goods` | `auto` | Goods: `auto`, a number or `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Showcase above the chest: on/off, price label, hide empty shops, height, size, view distance. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Teleport from `/findshop` (also needs the permission); cooldown. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Coordinates in `/findshop`; the command with your own shops. |
| `player-shops.server-signs` | `true` | Show server `[Buy]` / `[Sell]` signs in `/findshop`, marked "Server shop". |
| `sell-chests.daily-limit` | `10000` | Hard daily money limit shared by all chests and the wand of a player. There is no "unlimited". |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | How often the chest sells, % of the `/sell` price, chests per player, price of `/sellchest buy` (0 — not sold). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Wand item, uses (0 — unlimited), % of the `/sell` price, price of `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Where the wand works inside claims: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Whether boosters and events raise this income (the limit stays). |
| `command-costs.commands.<command>` | `0` | Price of a command: `0` — free, `50`, `"5 rubies"`; `"kit vip"` — only with this argument. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | From which price to ask for a repeat (0 — never); tell what was charged; put the money into the treasury. |
| `votes.money / currency / commands` | `250 / "" / []` | Money and console commands for every vote. |
| `votes.streak / party` | `3, 7 / 50` | Gifts for days in a row; a shared goal for everyone online. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Sites in `/vote`; the map for dollars from the hub; how many votes wait for an offline player. |
| `auto-balance.enabled / report-only` | `false / false` | Off by default; `report-only: true` — only a report, nothing changes. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Growth goal, % a day; allowed deviation; the biggest step a day; limits of the income change. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | What it changes; over how many days growth is measured; the hour of the check. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | How many items "from nowhere" cause an alert; how often to check. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Freeze the player's money on an alert; hidden numbers on unstackable valuables. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Taxed income now includes job pay and the seller chest (added to your list automatically). |
| `achievements.enabled / command / aliases / disabled-maps` | `true / achievements / [ach] / [hub]` | On/off, the command, aliases, maps where nothing counts. The list is in `game/achievements.yml`. |
| `achievements.broadcast / reset-on-wipe` | `true / false` | Tell the map's players about an achievement; start over after that map's money wipe. |
| `collections.*` | `[hub]` | The same for collections. The list is in `game/collections.yml`. |
| `contracts.enabled / command / disabled-maps / max-active` | `true / contracts / [hub] / 3` | On/off, the command, maps without contracts, how many contracts a map may have at once. |
| `contracts.auto.enabled / pause-minutes / min-players` | `true / 60 / 1` | Start random presets by themselves; the break between contracts; how many players must be on the map. |
| `contracts.auto-reward-multiplier` | `1.5` | An `auto` reward = the `/sell` price × amount × this number. |
| `contracts.pay-partial / bonus-min-percent` | `true / 5` | Pay for the handed-in part when time is up; the least part, %, for items and commands of the reward. |
| `contracts.max-share-percent / announce / warn-minutes` | `100 / true / 60` | The most one player may hand in, %; messages in chat; the reminder before the end. |
| `auction.live.enabled / command / aliases` | `true / bid / [liveauction]` | On/off, the command for bids, aliases. |
| `auction.live.maps / disabled-maps / currency` | `[] / [hub] / ""` | Where the live auction may be held; the bid currency (empty — primary). |
| `auction.live.every-minutes / min-players / duration-seconds` | `60 / 2 / 120` | How often; how many players a map needs; how long it lasts. |
| `auction.live.step-percent / extend-seconds / announce-everywhere` | `5 / 10 / true` | The bid step; how much a late bid extends the auction; tell players of other maps. |
| `auction.live.bids-from-hub` | `true` | The window opens with `/bid` or a click on the hologram: bid buttons (the smallest, +10%, +25%, +50%) and your own sum. You can bid from the hub too (`auction.live.bids-from-hub`): the money is taken from the auction's map, the prize is handed over as soon as the winner enters that map. |
| `my-stats.enabled / command / aliases` | `true / mystats / [moneystats]` | On/off, the command, aliases. |
| `donation-shop.gifts.enabled / not-for-gift` | `true / []` | Gifts in the donation shop; ids of items that can't be gifts. |
| `web-panel.manage.enabled` | `false` | Changes through the web panel. Off by default. |
| `web-panel.manage.money / prices / features / max-amount` | `true / true / true / 1000000` | What may be changed from the site; the most one operation may give (0 — no limit). |
| `daily-report.enabled / at / currencies / top` | `false / 21:00 / [] / 3` | The Discord report: off by default, the time, currencies (empty — all), how many of the richest. |
| `wipe-schedule.enabled / when / maps` | `false / monthly 1 18:00 / [anarchy]` | Off by default; the date: `monthly 1 18:00`, `weekly friday 18:00`, `once 2027-01-15 18:00`; the maps. |
| `wipe-schedule.currency / amount / warn-minutes` | `"" / 0 / [1440, 60, 10, 1]` | The currency (empty — primary); how much everyone keeps; warnings, minutes before. |
| `wipe-schedule.rewards` | `1, 2, 3` | Prizes by place: `money`, `currency`, `items`, `commands`, `text`. |
| `auction.group-items` · `donation-market.group-items` | `true` | Each item once with a window of all its offers (`true`) or all lots mixed (`false`). [→](GUIDE.md#donation-market) |
| `donation-market.enabled / command / aliases / disabled-maps / currencies / duration-hours / listing-fee-percent / tax / limits / price-limits / announce / announce-from` | `true / dmarket / [rubymarket] / [hub, survival] / [rubies] / 72 / 0 / 5 / 5 / 1–∞ / false / 100` | Donation market: on/off, command, currencies, closed maps, lot time, fee, tax and limits by permission, price limits, announcements. [→](GUIDE.md#donation-market) |
| `player-tops.enabled / command / aliases / online-command / online-aliases / disabled-maps / size / same-victim-minutes / count-same-ip / afk-minutes` | `true / topkills / [killtop] / toponline / [playtop] / [hub] / 10 / 30 / false / 5` | Top kills and playtime: on/off, commands, maps that don't count, places in chat, minutes for the same victim, count one IP, AFK minutes. [→](GUIDE.md#player-tops) |
| `top-rewards.activity.enabled / skip-maps / min-kills / min-minutes / broadcast / discord` · `day`, `week`, `wipe`: `enabled / currency / from-treasury / kills / online / commands` | `true / [] / 1 / 30 / true / true` | Rewards for these tops: on/off, least kills and minutes, and for each period the currency, from the treasury or not, prizes for 1st, 2nd, 3rd place. [→](GUIDE.md#activity-rewards) |
| `traders.hologram` | `true` | Labels above all traders at once: `true` — each one's own, `name` — names only, `none` — nothing. [→](GUIDE.md#labels) |
| `quick-edit.enabled` | `true` | Shift+right click on a hologram, villager, statue or case opens its editor card (OP or `ibeconomy.quickedit`) |
| `progress-bar.full / empty / full-color / empty-color / length / percent` | `▰ / ▱ / &a / &8 / 10 / true` | Progress bar: full and empty symbol, colours, length, percent. [→](GUIDE.md#progress-bar) |
| `seasons.clear-frozen` | `true` | Before any wipe return money from orders, bids, deposits and bounties, void old banknotes. |

<!-- 1.5.4 -->
<a id="v154"></a>
## New in 1.5.4: settings in separate files

Every file starts with an explanation and examples in English and Russian. In each: `enabled` — on or off, `command` and `aliases` — command names, `maps` — [where it works](GUIDE.md#v154-maps).

| | Setting | Default | What it does |
|---|---|---|---|
| `config.yml` | `server-site / site-show` | `""` / `menus, zone-board: true` | the site address; where to show it |
| `game/jobs.yml` | `jobs.anti-abuse.no-rebuild` | `true` | the builder job: one place pays once; a broken block of one's own takes away as many next ones |
| `config.yml` | `join-kits.window` | `true` | `/ibkit` opens the window |
| `shops/server-shops.yml` | `guard` | `1.4` | the buy price is never lower than the sell price × this |
| `shops/server-shops.yml` | `shops.<shop>.markup` | `5` | how many times dearer buying is than selling |
| `game/big-tools.yml` | `work-in-mines / sneak-breaks-one / harder-by` | `false / true / 1.5` | 3×3 in mines; Shift breaks one block; how much harder the neighbour may be |
| `game/ranks.yml` | `salary.enabled / every-minutes` | `true / 30` | the salary: on or off, once per how many minutes of play |
| `game/ranks.yml` | `prefix.min-length / max-length / format` | `2 / 12` | length and look of the own prefix |
| `game/ranks.yml` | `words.bad / allowed / reserved` |  | bad words, exceptions, reserved words |
| `game/zones.yml` | `daily-limit` | `30000` | how much the mine and the sawmill pay a day |
| `game/zones.yml` | `forest.hits / hit-delay-ms / tree-rest-seconds` | `5 / 250 / 0` | axe hits per tree, the shortest pause, the rest of a tree in seconds |
| `game/zones.yml` | `forest.pay` | `3 … 5` | pay per tree by its kind |
| `game/zones.yml` | `forest.bonus · mine.bonus` | `12, 25 · 250, 40` | the bonus: every how many trees (blocks), how much |
| `game/zones.yml` | `board.mode` | `own` | who draws the sidebar: `own`, `placeholders`, `off` |
| `shops/buyer.yml` | `upgrades.owner / max-level / percent-per-level / price / price-factor` | `player / 10 / 3 / 2500 / 1.7` | upgrades: whose, how many levels, % per level, first price, growth |
| `shops/buyer.yml` | `auto-sell.maps / every-seconds / hotbar` | `[survival, survival1] / 15 / false` | auto-sell: maps, how often, the hotbar too |
| `shops/storage.yml` | `pages / gift-pages / clear-on-wipe` | `6 / … / false` | price of every page; gift pages; empty on a wipe |
| `shops/storage.yml` | `disabled-maps` | `[hub, lobby, spawn, anarchy]` | maps where it doesn't work |
| `game/quest-npcs.yml · shops/smith.yml · shops/drinks.yml · shops/announce.yml` | `disabled-maps` | `[hub, lobby, spawn]` | maps where it doesn't work |
| `shops/smith.yml` | `repair.prices / percent-per-enchant-level` | `40 … 5000 / 5` | price of a full repair by material; more for every enchantment level, % |
| `shops/smith.yml` | `enchant.prices / max-level / disabled` | `900 … / {} / curses` | price of level 1; own level cap; not sold |
| `shops/drinks.yml` | `sections.drinks / sections.vapes` | `true / false` | drinks and vapes; vapes are off |
| `shops/announce.yml` | `price / cooldown-minutes / pause-seconds / links` | `1500 / 10 / 60 / false` | price, minutes for one player, seconds between any two, links |
| `game/tops.yml` | `kinds / skip-maps` | `[money, earned, kills, arena, online, clans] / [hub, lobby, spawn]` | tabs of the window; maps that are not in the list |
| `game/win-screen.yml` | `places` |  | `case`, `casino`, `lottery`, `buyer`, `daily`, `achievement`, `top`: every place on its own |
| `game/quest-npcs.yml` | `tasks-per-day / pay-factor / percent-per-level / levels` | `4 / 1.6 / 10 / [0, 10, 30, 70, 140]` | tasks a day, the pay = `/sell` price × this, more per level, %, trust for levels |
| `game/newbie-path.yml` | `enabled / command / hub-hint / join-delay-seconds / remind-minutes / allow-skip` | `true / path / true / 8 / 10 / true` | The newbie path: on or off, the command, the hint in the hub, seconds after joining, how often to remind, whether steps can be skipped. [→](GUIDE.md#newbie-path) |
| `game/newbie-path.yml` | `paths.<map>` |  | A map's path: maps, steps (`type`, `target`, `filter`, `name`, `hint`, `icon`, `open`, `reward`) and the big prize `finish` |
| `game/item-transfer.yml` | `enabled / command / aliases` | `true / moveitems / [itemmove]` | Moving items between Anarchies (1.5.8). [→](GUIDE.md#item-transfer) |
| `game/item-transfer.yml` | `price / currency` | `50 / ""` | the price of one move for maps without their own; empty — the donation currency (rubies); or the name of any other, for example `dollars` |
| `game/item-transfer.yml` | `per-day` | `3` | how many moves a day a player has, 0 — no limit |
| `game/item-transfer.yml` | `new-map-days` | `0` | a new Anarchy is closed for moves for this many days after its opening day, so that the rich don't take it over. 0 — open at once |
| `game/item-transfer.yml` | `combat-seconds / slots` | `15 / 45` | after a fight with a player no moves for this many seconds; how many stacks fit into one move, 1–45 |
| `game/item-transfer.yml` | `money.enabled / fee-percent / max` | `true / 0 / 0` | the button "Take money along"; a fee on the money, %; no more than this in one move, 0 — no limit |
| `game/item-transfer.yml` | `blocked` | `*SHULKER_BOX, *CHEST, BARREL, *BUNDLE` | what can't be moved; `*` — any letters: `"*SHULKER_BOX"` |
| `game/item-transfer.yml` | `private-blocks` | `false` | `true` — private blocks ("Iron private block" and the others) can be moved. At first they can't: a private is crafted or bought anew on the new map. Plain iron, gold and diamond blocks are not private blocks and are moved |
| `game/item-transfer.yml` | `maps.<map>` | `{}` | `price`, `enabled`, `name`, `icon`, `opened` |
| `pvp/arenas.yml` | `enabled / command / maps` | `true / arena / []` | PvP arenas; `maps` — Where it works (1.6.0). [→](GUIDE.md#pvp-arena) |
| `pvp/arenas.yml` | `arenas.<id>.reward` | `money: 100` | the reward for a kill: money, another currency, items, commands |
| `pvp/arenas.yml` | `arenas.<id>.entry / points` | `random / []` | Where one appears: at a random place inside or at the points that you marked |
| `pvp/arenas.yml` | `arenas.<id>.protect-seconds` | `5` | Protection after entering, seconds: how many seconds a newcomer in the arena can't be hit; 0 — no protection |
| `pvp/arenas.yml` | `arenas.<id>.keep-items / keep-levels` | `false / true` | Items stay after death · Levels stay after death: `keep-items`: off — the items go to the one who killed, on — they always stay; `keep-levels`: the same for levels |
| `pvp/arenas.yml` | `arenas.<id>.entry-price` | `0` | Price of entering: 0 — free; the money goes to the treasury |
| `pvp/arenas.yml` | `arenas.<id>.allow` | `[pearl, golden-apple, …]` | What is allowed: pearls, apples, potions, drinks, totems, shields, bows, crystals, tridents, maces, fishing rods. Chorus fruit, elytra and flying are forbidden at first |
| `pvp/arenas.yml` | `arenas.<id>.forbidden` | `[]` | Other forbidden items: any items, for example `NETHERITE_*` or `FIREWORK_ROCKET` |
| `pvp/arenas.yml` | `arenas.<id>.closed` | `true` | Only through the entrance: nobody walks in, only through the entrance |
| `pvp/arenas.yml` | `blocked-commands` | `[sethome, tpa, back, …]` | Commands forbidden in an arena: don't work in an arena even without a fight: a home (`sethome`), calling friends (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, repairs. The list is yours; `sethome` also stops `/cmi sethome`. In the common arena settings |
| `pvp/arenas.yml` | `arenas.<id>.roof / dome-height` | `flat / 0` | Roof of the fence · Height of the dome: a flat roof is at the height of the walls. A dome starts at the top of the walls and rises smoothly to the middle: walls up to 85, dome height 16 — 101 in the middle. 0 — the height is counted for you. A standing fence is rebuilt by itself in a few seconds |
| `pvp/arenas.yml` | `same-victim-per-day / count-same-ip` | `10 / false` | protection from boosting: the same victim counts 10 times a day, players from one address don't count at all |
| `pvp/arenas.yml` | `board.enabled / mode / title / lines / duel-title / duel-lines` | `true / own / …` | The arena's sidebar and TAB. [→](GUIDE.md#arena-board) |
| `pvp/duels.yml` | `enabled / command / maps` | `true / duel / []` | Duels for a stake; `maps` — Where it works (1.6.0). [→](GUIDE.md#duels) |
| `pvp/duels.yml` | `currency / min-stake / max-stake / default-stake / step / tax-percent` | `"" / 0 / 100000 / 0 / 500 / 5` | The smallest stake; The biggest stake; The stake at first; The step of the buttons; To the treasury, % |
| `pvp/duels.yml` | `accept-seconds / start-seconds / max-minutes / return-seconds / on-common-arena / allow-same-ip / protect` | `60 / 5 / 5 / 10 / true / false / true` | Time to answer, seconds; Countdown before the fight, seconds; The longest fight, minutes; Back from the arena after, seconds; No duel arena — fight in a common one; Allow the same address; Strangers can't interfere |
| `pvp/duels.yml` | `idle-minutes / leave-seconds` | `2 / 5` | Nobody hits: a draw after, minutes; Seconds to leave before the fight |
| `pvp/trap.yml` | `enabled / command` | `true / trap` | Trap: an obsidian cube (1.6.0). [→](GUIDE.md#trap) |
| `pvp/trap.yml` | `seconds / cooldown-seconds / size` | `10 / 30 / 5` | How many seconds it stands; Next use in, seconds; The cube's side, blocks (5 — 3×3 inside, 7 — 5×5 inside) |
| `pvp/trap.yml` | `block / item / glow` | `OBSIDIAN / NETHERITE_SCRAP / true` | The cube's block; The item in the hand; Glows |
| `pvp/trap.yml` | `recipe.enabled / amount / grid` | `true / 1 / 9 × item` | in the centre a netherite scrap, above and below it diamond blocks, on the left and on the right ender pearls, obsidian in the four corners. Players see the recipe with `/trap`. |
| `pvp/battle-items.yml` | `enabled / command / maps / in-safe-zones` | `true / battleitems / [] / false` | Battle items; `maps` — Where it works; Where fights are forbidden (1.6.0). [→](GUIDE.md#battle-items) |
| `pvp/battle-items.yml` | `auction-only` | `true` | Sell only at the auction |
| `pvp/battle-items.yml` | `items.<id>.item / name / glow / cooldown-seconds / radius` | `ENDER_EYE / … / true / 45 / 10` | The item in the hand; Name; Glows; Next use in, seconds; Radius, blocks |
| `pvp/battle-items.yml` | `items.<id>.effects / fire-seconds / freeze-seconds` | `[…] / 8 / 3` | Effects; Burn for, seconds; Frozen for, seconds |
| `pvp/battle-items.yml` | `items.<id>.stats` | `attack_damage, max_health, armor, armor_toughness, movement_speed, attack_speed` | Talismans and spheres are held in the left hand (key F) and work while they are there; one at a time. |
| `pvp/battle-items.yml` | `items.<id>.recipe.enabled / amount / grid` | `true / 1 / 9 × item` | Can be crafted; How many come out |
| `pvp/combat.yml` | `enabled / command / maps` | `true / pvp / []` | Combat mode; `maps` — Where it works (1.6.0). [→](GUIDE.md#combat-mode) |
| `pvp/combat.yml` | `seconds` | `15` | how many seconds a fight lasts |
| `pvp/combat.yml` | `block-commands / allowed-commands` | `true / [msg, m, r, reply, tell, w, pm]` | forbid commands; which are allowed |
| `pvp/combat.yml` | `no-flight / no-elytra` | `true / false` | turn flying off; forbid elytra |
| `pvp/combat.yml` | `action-bar / health-bar` | `true / true` | the time above the hotbar; after your hit for `hit-seconds` seconds: the name, hearts and damage, `Steve ❤❤❤❤❤ (-3.5)` |
| `pvp/combat.yml` | `hit-seconds` | `2` | How long to show it, seconds |
| `pvp/combat.yml` | `top-bar` | `false` | the rival's health also as a bar at the top; off at first, the top is for the boss |
| `pvp/combat.yml` | `quit-is-death` | `true` | left during a fight — dead |
| `pvp/combat.yml` | `kill-messages / messages` | `true / [{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | your own kill messages: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `pvp/combat.yml` | `newbie-minutes` | `30` | a newbie can't be hit for the first 30 minutes of his play time; he takes the protection off with `/pvpmode on`; 0 — off |
| `pvp/combat.yml` | `cooldowns` | `only-in-combat: true · enchanted-apple: 20 · golden-apple: 0` | the pause between enchanted apples is 20 seconds, between golden ones there is none |
| `pvp/combat.yml` | `toggle.enabled` | `false` | a player turns PvP off for himself with `/pvpmode off`. It is off, and the permission `ibeconomy.pvp.toggle` is needed too |
| `pvp/combat.yml` | `enchanted-apple-recipe` | `false` | a recipe of the enchanted golden apple: an apple and 8 gold blocks. The game has no such recipe, so it is off at first |
| `events/airdrop.yml` | `enabled / maps` | `true / []` | Events: airdrop; `maps` — Where it works (1.6.0). [→](GUIDE.md#airdrop) |
| `events/airdrop.yml` | `schedule` | `true` | come by itself; `false` — only with the admin's button and command |
| `events/airdrop.yml` | `every-minutes / spread-minutes` | `120 / 30` | once in how many minutes and how much to add at random so that nobody guesses the time |
| `events/airdrop.yml` | `min-players` | `2` | how many players must be on the map; fewer — the event waits |
| `events/airdrop.yml` | `days / from / to` | `[] / 00:00 / 23:59` | days of the week and hours in the server's time; empty — every day |
| `events/airdrop.yml` | `worlds` | `[]` | in which worlds of the map; empty — in the normal one |
| `events/airdrop.yml` | `min-distance / max-distance` | `100 / 1500` | how far from the world's spawn it falls, in blocks |
| `events/airdrop.yml` | `open-after-seconds / stay-minutes` | `300 / 10` | in how long it opens and how long it stays open |
| `events/airdrop.yml` | `tell-place / beam` | `true / true` | tell the coordinates in the chat; the beam above the crate. Turn the first off and players will search for the beam |
| `events/airdrop.yml` | `list.<id>.items / max-items` | `… / 9` | for every kind: what is inside, with what chance, how many different items (`min-items`, `max-items`) |
| `events/airdrop.yml` | `call` | `enabled: false · currency: rubies · price: 100 · cooldown-minutes: 60` | a player calls an airdrop for rubies with a button in `/mapevents`. Off at first |
| `events/secret-trader.yml` | `enabled / maps` | `true / []` | Events: secret trader; `maps` — Where it works (1.6.0). [→](GUIDE.md#secret-trader) |
| `events/secret-trader.yml` | `place` | `random` | `random` — a random place, `spots` — one of yours |
| `events/secret-trader.yml` | `spots` | `[]` | your places: stand there and press the button, as many times as you like |
| `events/secret-trader.yml` | `hint` | `area` | what the chat says: `exact` — the exact place, `area` — roughly, `none` — nothing |
| `events/secret-trader.yml` | `stay-minutes` | `15` | how many minutes he stays |
| `events/secret-trader.yml` | `goods-count` | `5` | how many different goods he brings out of the whole list |
| `events/secret-trader.yml` | `goods` | `…` | `stock` — how many he has in all, `per-player` — how many one player can buy, `weight` — the bigger, the more often it comes up |
| `events/contests.yml` | `enabled / command / maps` | `true / contest / []` | Events: contests; `maps` — Where it works (1.6.0). [→](GUIDE.md#contests) |
| `events/contests.yml` | `list.<id>.type: fish` | | caught fish |
| `events/contests.yml` | `list.<id>.type: ore` | | mined ore |
| `events/contests.yml` | `list.<id>.type: wood` | | felled wood |
| `events/contests.yml` | `list.<id>.type: mobs` | | killed mobs |
| `events/contests.yml` | `list.<id>.type: harvest` | | harvested ripe crops |
| `events/contests.yml` | `boss-bar / bar-color / min-score / prizes` | `false / YELLOW / 1 / …` | A bar at the top; Prizes for three places |
| `events/boss.yml` | `enabled / min-players` | `true / 0` | Events: boss; Players online, at least. [→](GUIDE.md#boss) |
| `events/boss.yml` | `arenas` | `[all]` | in which arenas: `[all]` — in all, `[pvp-1, pvp-2]` — in these, empty — nowhere |
| `events/boss.yml` | `list.<id>.mob / health / damage / speed / size` | `WITHER_SKELETON / 600 / 9 / 0.28 / 2` | which mob, how much health, how hard it hits, how fast it walks and how big it is |
| `events/boss.yml` | `list.<id>.money` | `20000` | the money for everyone, shared by damage |
| `events/boss.yml` | `min-damage-percent` | `1` | whoever dealt less than this percent gets no reward |
| `events/boss.yml` | `start-on` | `all` | `all` — in all the marked ones at once, `random` — in one of them each time |
| `events/boss.yml` | `no-pvp` | `false` | while the boss is alive, players in the arena can't hit each other, so that they fight it together; `false` — they can, as always |
| `events/boss.yml` | `list.<id>.abilities` | `[lightning, shockwave, minions, rage]` | tricks: lightning, throw back, pull in, set on fire, poison, call minions, rage at the end of the fight |
| `events/boss.yml` | `list.<id>.ability-seconds` | `10` | once in how many seconds it does a trick |
| `events/death-chest.yml` | `enabled / arenas / start-on / min-players` | `true / [all] / random / 2` | Death chest; Which arenas (1.6.0). [→](GUIDE.md#death-chest) |
| `events/death-chest.yml` | `every-minutes / open-after-seconds / stay-minutes / list` | `180 / 120 / 5 / …` | Once in, minutes; Opens after, seconds; Stays for, minutes |
| `events/courier.yml` | `enabled / command / maps` | `true / courier / []` | Courier; `maps` — Where it works (1.6.0). [→](GUIDE.md#courier) |
| `events/courier.yml` | `pay` | `base: 100 · per-100-blocks: 200 · max: 5000` | `base` is always paid, `per-100-blocks` — for every 100 blocks, `max` — never more than this |
| `events/courier.yml` | `min-distance / max-distance` | `150 / 600` | how far the receiver can be |
| `events/courier.yml` | `time` | `base-seconds: 60 · seconds-per-100-blocks: 30` | how much time there is: `base-seconds` plus `seconds-per-100-blocks` |
| `events/courier.yml` | `per-day` | `5` | how many parcels a day; 0 — no limit |
| `events/courier.yml` | `lose-on-teleport / lose-on-death` | `true / true` | lose the parcel on a teleport and on a death |
| `game/windows.yml` | `<window>.title / title-color / frame / frame-lore / fill / fill-lore` | `…` | Your own look of the new windows (1.6.0). [→](GUIDE.md#window-looks) |
| `config.yml` | `map-events.enabled / command / aliases` | `true / mapevents / []` | turn PvP off and on for yourself (1.6.0). [→](GUIDE.md#event-schedule) |
| `clans/clans.yml` | `kit.every-hours / member-hours / levels` | `24 / 24 / 2, 3, 5, 6` | the clan kit: how often, hours in the clan first, items by clan level |

<!-- /1.5.4 -->
<a id="prices-and-shop"></a>
## shops/prices.yml and shops/shop.yml

**shops/prices.yml** — `default:` prices on every map (`WHEAT: 2`); `maps: <map>:` own prices for a map, `0` — not bought there. Items not listed are not bought. Names: Minecraft materials.

**shops/shop.yml** — `rows` of the menu, then `items.<id>`: `slot`, `icon`, `name`, `lore`, `price`, `currency` (`""` — `donation-shop.currency`), `commands` (console, `%player%`), `permission` (who may buy), `once` (`true` — one purchase per player). Texts in the player's language: `{t:key}` — a line from `lang/*.yml`, `{key:<template>}` — the name of that case's key. The case keys in the shop are item keys (`... 1 item`). Since 1.3.4 the same is grouped by map under `shops.<map>` (`hub`, `default`, your own), with `title`, `rows` and `delivery` (`map` / `now`) per shop; an item can override `delivery`. Since 1.3.5: shops with any name (`map:`, `permission`, `permission-name`, `hide-locked`, `discounts`) and item fields `permission-name`, `owned-permission`, `discounts` — see the guide.
