<p align="center"><img src="images/banner.png" alt="IB Economy" width="760"></p>

<h1 align="center">IB Economy — Guide</h1>

<p align="center">
<b>English</b> · <a href="GUIDE.ru.md">Русский</a> · <a href="GUIDE.uk.md">Українська</a> · <a href="GUIDE.de.md">Deutsch</a> · <a href="GUIDE.es.md">Español</a> · <a href="GUIDE.fr.md">Français</a> · <a href="GUIDE.pl.md">Polski</a> · <a href="GUIDE.pt.md">Português</a> · <a href="GUIDE.tr.md">Türkçe</a> · <a href="GUIDE.zh.md">中文</a>
</p>

<p align="center">
How every feature works and how to set it up, step by step.<br>
Every setting with its default value: <a href="CONFIG.md"><b>configuration guide</b></a> · Overview: <a href="../README.md"><b>README</b></a>
</p>

---

<a id="contents"></a>
## Contents

| | | |
|---|---|---|
| **1. [Getting started](#getting-started)** | **6. [Block privates](#block-privates)** | **11. [Tops, holograms and screens](#tops-and-screens)** |
| [Installation](#installation) · [Where the settings are](#settings-files) · [Moving in](#moving-in) | **7. [Region shop](#region-shop)** | [Top](#top) · [Holograms](#holograms) · [Join greeting](#join-greeting) |
| [Who keeps the money](#economy-provider) · [Network](#network) | **8. [Treasury and taxes](#treasury-and-taxes)** | [Public top](#public-top) · [Bedrock](#bedrock) · [Placeholders](#placeholders) |
| **2. [Currencies and maps](#currencies-and-maps)** | [Treasury](#treasury) · [Taxes](#taxes) · [Death loss](#death-loss) | **12. [Protection and admin tools](#protection-and-admin)** |
| [Currencies](#currencies) · [Maps](#maps) · [Hub and closed maps](#map-limits) · [Exchange](#exchange) | **9. [Games and community](#games-and-community)** | [Alt protection](#alt-protection) · [Undo and stats](#undo-and-stats) |
| [Money between maps](#map-transfer) · [Seasons](#seasons) | [Bounties](#bounties) · [Lottery](#lottery) · [Goals](#server-goals) | [Backups](#backups) · [Update check](#update-check) |
| **3. [Paying and trading](#paying-and-trading)** | **10. [Shops and donations](#shops-and-donations)** | **13. [Discord and web panel](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Signs](#signs) · [Accounts](#shared-accounts) | [Donation shop](#donation-shop) · [Top-up](#website-top-up) | **14. [Languages, commands, API](#languages-and-api)** |
| **4. [Bank and money tools](#bank-and-money-tools)** | [Subscriptions](#subscriptions) | **15. [Traders (NPC)](#traders)** |
| [Bank](#bank) · [Banknotes](#banknotes) · [Loans](#loans) · [Insurance](#insurance) | | [Shop](#trader-shop) · [Villager window](#trader-merchant) · [Clerks](#trader-clerks) |
| **5. [Earning money](#earning-money)** | | **16. [Cases and totems](#cases)** |
| [Playtime](#playtime-reward) · [Daily](#daily-reward) · [Mobs and ore](#mobs-and-ore) | | [Keys](#case-keys) · [Prizes](#case-prizes) · [Totems](#totems) |
| [Mines](#mines) · [/sell](#sell) · [Top rewards](#top-rewards) | | **17. [Casino](#casino)** · [Games](#casino-games) · [Limits](#casino-limits) · [Slots](#casino-slots) |
| **18. [Auction and mail](#auction)** · [Mail and parcels](#mail) | **19. [Quests](#quests)** · **20. [Season pass](#season-pass)** | **21. [Economy events](#economy-events)** |
| **22. [Main menu](#main-menu)** · **23. [Custom menus (a DeluxeMenus replacement)](#custom-menus)** | **24. [Jobs](#jobs)** · **25. [Boosters](#boosters)** | **26. [Top statues](#top-statues)** · **27. [Menu items](#menu-items)** · **28. [Kits: on join, by command and by click](#join-kits)** |
| **29. [Setup wizard](#setup-wizard)** · **30. [In-game editor](#editor)** | **31. [Buy orders](#orders)** · **32. [Market and price history](#market)** | **33. [Player shops: showcase and search](#player-shops)** · **34. [Seller chest and wand](#sell-chests)** |
| **35. [Paid commands](#command-costs)** · **36. [Vote rewards](#votes)** | **37. [Auto-balance](#auto-balance)** | **38. [Dupe watch](#dupe-watch)** |
| **39. [Achievements](#achievements)** · **40. [Collections](#collections)** | **41. [Server contracts](#contracts)** · **42. [Live auction](#live-auction)** | **43. [My stats](#my-stats)** · **44. [Gifts from the donation shop](#gifts)** |
| **45. [Cases with the mouse](#case-editor)** · **46. [Checking the settings](#doctor)** | **47. [Shops from ShopGUI+ and EconomyShopGUI](#shop-import)** · **48. [Managing from the site and the Discord report](#web-manage)** | **49. [Scheduled money wipe](#wipe-schedule)** · **50. [Files in folders, holograms, placeholders](#v151-files)** |
| **51. [All commands, permissions and placeholders](#all-lists)** | **52. [Donation market, top kills and playtime, labels](#v152)** | **53. [Clans](#clan-system)** |
| **54. [All holograms and their commands](#all-holograms)** | **55. [Every command with an example](#command-examples)** · **56. [All permissions: who has what](#all-permissions)** | **57. [Placeholders and tags: where to put them](#where-placeholders)** |
| **58. [New in 1.5.4: shops, privileges, sawmill, buyer, storage](#v154)** | **59. [TAB, CMI and LuckPerms: what to write where](#tab-cmi-lp)** | **60. [1.5.4: all commands, permissions, placeholders, actions and villagers](#v154-lists)** |
| **61. [Newbie path](#newbie-path)** | [Menus and the clock in slot 9 with the mouse](#editor-menus) · [Windows instead of commands](#windows) · [Donation shop and private block shop with the mouse](#editor-shops) · [Quests, jobs, privileges and prizes with the mouse](#editor-rewards) | [Several identical hubs: copy a map](#editor-copy) · [Search the settings](#editor-search) · [Change the size of a house, mine or sawmill](#editor-resize) |
| **62. [Moving items between Anarchies](#item-transfer)** | [An example: 4 Anarchies from start to finish](#item-transfer-example) · [The plugin's golden axe: how to get it](#golden-axe) | |
| **63. [New in 1.6.0: where to start](#v160)** | [Mark the maps first](#work-maps) · [Editor, page 2](#editor-page-2) · [Your own look of the new windows](#window-looks) | **73. [1.6.0: commands, permissions, placeholders, holograms and villagers](#v160-lists)** |
| **64. [PvP arenas](#pvp-arena)** | [Make an arena in a minute](#arena-make) · [All buttons of an arena](#arena-settings) · [The arena's sidebar and TAB](#arena-board) · [The top, holograms and statues](#arena-tops) | **65. [Duels for a stake](#duels)** · [Three duels](#duel-modes) · [Duel kits](#duel-kits) |
| **66. [Combat mode](#combat-mode)** | [Replacing DeluxeCombat](#replace-deluxecombat) | **72. [Full backup](#full-backup)** |
| **67. [Events: airdrop](#airdrop)** · **68. [Events: secret trader](#secret-trader)** | **69. [Events: contests](#contests)** · **70. [Events: boss](#boss)** · [The schedule: the same for the airdrop, the trader, contests and the boss](#event-schedule) | **71. [Courier](#courier)** |

> [!TIP]
> Every feature is switched on and off in `config.yml` (`enabled: true/false`). Since 1.6.1 the settings of the big features are in their own files: [what is where](#settings-files). Change a value, then run `/ibe reload`. A turned-off feature registers no commands.

---

<a id="getting-started"></a>
## 1. Getting started

<a id="installation"></a>
### Installation

1. Put `IBEconomy-<version>.jar` into `plugins/`.
2. Install **Vault** or **VaultUnlocked** if your shops and jobs use Vault (almost all do).
3. Start the server — `plugins/IBEconomy/` appears with `config.yml`, `currencies/` and `lang/`.
4. Set your maps in `world-groups` and the language in `language`, then run `/ibe reload`.

> [!NOTE]
> Another economy plugin installed (CMI, EssentialsX, EasyEco)? Read [Who keeps the money](#economy-provider) first.

<a id="settings-files"></a>
### Where the settings are

Since 1.6.1 `config.yml` is about a third of its old size. It keeps the common settings, the small features and the switches. Every big feature has its own file in a folder:

| Folder | What is there |
|---|---|
| `economy/` | bank, loans, deposits, treasury and taxes, money between maps, paid commands, earnings |
| `shops/` | `/sell`, market, auction, donation market, orders, signs, traders, prices and goods |
| `game/` | jobs, quests, season pass, daily reward, boosters, mines, casino, votes, kits |
| `land/` | private blocks and houses |
| `interface/` | the look of menus, `/ibmenu` buttons, menu items |
| `holograms/` | holograms, tops, statues, top prizes |
| `cases/` | cases |
| `clans/` | clans |
| `admin/` | web panel, dupe watch, scheduled wipe, join greeting, command names |

The full list, file by file: [settings reference](CONFIG.md#config-files). The same list lies next to the plugin in `FILES.txt`.

**Example: change the bank interest**

1. Open `plugins/IBEconomy/config.yml` and find `bank:`. Above it is the path after the arrow: `→ economy/bank.yml`.
2. `enabled: true` or `false` right there switches the bank on or off.
3. Everything else is in `plugins/IBEconomy/economy/bank.yml`. Change the number and save the file.
4. Run `/ibe reload`.

**No files at all:** `/ibe editor` changes the same settings by mouse, `/ibe search bank` finds a setting and names its file.

- **Updating from an older version?** Do nothing: on the first start the plugin moves your settings into the files itself. All your values stay. The old whole file is kept in `backups/config/`.
- **Used to writing everything in `config.yml`?** It still works: a setting written there wins and moves to its file on the next change or start.
- **Going back to 1.6.0?** Stop the server, take the newest `config-v53-<date>.yml` from `backups/config/` and put it in place of `config.yml`. Version 1.6.0 does not read the new files.

<a id="moving-in"></a>
### Moving in from another plugin

1. Install IB Economy next to the old plugin and start the server.
2. Run one import command:

| Command | Takes balances from |
|---|---|
| `/ibe import cmi` · `xconomy` · `tne` | CMI, XConomy, TheNewEconomy — straight from their SQLite database |
| `/ibe import easyeco` | EasyEco, together with its maps |
| `/ibe import essentials` | EssentialsX `userdata` |
| `/ibe import playerpoints rubies` | PlayerPoints, into the rubies currency |
| `/ibe import vault <plugin>` | any economy registered in Vault (also when the old plugin keeps money in MySQL) |

3. Check the preview and confirm with `/ibe confirm` within 30 seconds. A currency and a map can be added: `/ibe import cmi dollars survival`.
4. Remove the old plugin (or turn its economy off) and restart.

<a id="economy-provider"></a>
### Who keeps the money

One setting, `economy-provider`, decides who keeps the **primary** currency:

| Value | What happens |
|---|---|
| `ibeconomy` | IB Economy keeps the money, registers in Vault and takes `/balance`, `/pay`, `/baltop`. **Recommended.** |
| `CMI`, `Essentials`, `XConomy`... | That plugin keeps the primary currency. IB Economy works with it through Vault, does not register its own `/balance` and `/pay`, and still gives extra currencies, bank, banknotes, rewards and placeholders. |
| `auto` | Another economy plugin keeps it if one is found, otherwise IB Economy. |

<a id="network"></a>
### Server network (BungeeCord, Velocity)

A single server needs nothing here. If your maps are on different servers (the hub on one, Anarchy on another), money, the auction, `/ibmail`, buy orders, contracts, the live auction, market prices, gifts and prizes can be shared by all of them through one MySQL database. From the hub players look at any map's auction and contracts, buy and bid; the item waits on its own map.

**[The detailed step-by-step network guide](NETWORK.md)**: where to get MySQL, what to write on every server (ready examples for a hub, Anarchy and Survival), how to move old data, how to check and what errors mean.

Check it in the game: `/ibe network` shows all servers, `/ibe doctor` finds mistakes. → [CONFIG](CONFIG.md#basics)

---

<a id="currencies-and-maps"></a>
## 2. Currencies and maps

<a id="currencies"></a>
### Currencies

Every file in `currencies/` is one currency; the file name is its id (`dollars`, `rubies`). Copy a file to add a currency — a donation currency, tokens, gems.

<details>
<summary><b>Example: currencies/rubies.yml</b></summary>

```yaml
name: "Ruby"
name-plural: "Rubies"
symbol: "R"
format: "{amount} {symbol}"
decimals: 0
per-world-group: false     # one balance for the whole server
starting-balance: 0
max-balance: -1            # -1 = no limit
pay: {enabled: true, tax-percent: 0, minimum: 1, cooldown-seconds: 5}
protected-from-wipes: true # a wipe needs --force
command: {name: rubies, aliases: [ruby]}
```
</details>

- Exactly one currency has `primary: true` — Vault, shops and jobs use it.
- `per-world-group: true` — a separate balance on every map; `false` — one for the whole server.
- Admins: `/rubies give|take|set <player> <amount>` — every currency can have its own command. → [All currency settings](CONFIG.md#currency-files)

<a id="maps"></a>
### Maps

Worlds are grouped into maps. Each map has its own balance and its own display name:

```yaml
world-groups:
  survival_group: [survival, survival_nether, survival_the_end]
  anarchy_group: [anarchy, anarchy_nether, anarchy_the_end]
group-names:
  survival_group: "Survival"
  anarchy_group:          # one name per language
    en: "Anarchy"
    ru: "Анархия"
```

- Players see `group-names` in chat, menus, banknotes and placeholders. Change them any time.
- Worlds that are not listed belong to the `default` map.
- **Don't rename a group id** (`survival_group`) once it holds money — money is stored by that id.

> [!IMPORTANT]
> **Money stays on its map.** `/pay`, payment requests, the bank and shared accounts work on the same map, and a banknote can be cashed only on the map where it was written. Money earned on Anarchy can't be spent on Survival.

<a id="several-anarchies"></a>
### Several Anarchies: own money on each or shared

Big servers open Anarchy 1, 2 and 3 to spread the players. The rule is simple: **one line in `world-groups` is one map with its own money.** On the left is the map's name, in the brackets are its worlds.

**Own money on every Anarchy: each one on its own line**

```yaml
world-groups:
  anarchy1: [anarchy1, anarchy1_nether, anarchy1_the_end]
  anarchy2: [anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

**One money for all Anarchies: all worlds in one line**

```yaml
world-groups:
  anarchy: [anarchy1, anarchy1_nether, anarchy1_the_end, anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

| | Separate lines | One line |
|---|---|---|
| A player's money | own on each | shared |
| Clan bank, storage and home | own on each | shared |
| Clan base | one on each | one for all |
| Raids, wars and capture points in `clans/clans.yml` | `anarchy1`, `anarchy2` are found by the word `anarchy` | `anarchy` is enough |

If the maps are called `anarchy`, `anarchy2`, `anarchy3` (the first one without a number), add them to `clans/clans.yml` yourself, because an exact name comes first:

```yaml
base:
  raid-maps: [anarchy, anarchy2, anarchy3]
wars:
  maps: [anarchy, anarchy2, anarchy3]
points:
  maps: [anarchy, anarchy2, anarchy3]
```

Then `/ibe reload`. Choose this before players start: money already earned on separate maps does not add up when you join them, and a renamed map starts with empty balances. There is no separate setting for clans: they follow `world-groups`. Currencies with `per-world-group: false` (rubies) are shared by the whole server anyway.

**Items from one Anarchy to another (1.5.8).** Players can move their things for rubies through a villager: [Moving items](#item-transfer) · [An example: 4 Anarchies from start to finish](#item-transfer-example).

<a id="map-limits"></a>
### Hub and closed maps: what works where

Two kinds of settings decide what works on a map. Both take a map as a group (`survival_group`), a short name (`survival`) or a world name.

**1. `no-income-maps` — one setting for the whole plugin** (at the top of `config.yml`, `[hub]` by default). On these maps per-map money (dollars) can't be earned in any way: `/sell` and sell all, sell signs, traders without their own map, mobs and ore, exchanging into dollars, loans, cashing banknotes, dollar promo codes, the bank and term deposits. Rubies and other server-wide currencies are not limited.

**2. `disabled-maps` — in the section of each feature.** It decides whether the feature itself opens on a map:

| Feature | Setting | Default | On a map from the list |
|---|---|---|---|
| Auction | `auction.disabled-maps` | `[hub]` | the auction doesn't open, the player gets map buttons in chat; mail opens, items are taken on their map |
| Quests | `quests.disabled-maps` | `[hub]` | quests don't count; `/quests` offers map buttons |
| Season pass | `pass.disabled-maps` | `[hub]` | no pass of its own; map buttons (in `mode: server` the player picks where the money goes) |
| Casino | `casino.disabled-maps` | `[hub]` | nobody can play for this map's money |
| Cases | `cases.disabled-maps` | `[hub]` | cases don't work for this map; a case placed with a map (`/ibcase create <id> <case> <map>`) pays to that map |
| Donation shop | `donation-shop.disabled-maps` | `[hub]` | there is no shop of its own: the player first chooses the map the purchase goes to |
| Playtime reward | `playtime-rewards.disabled-maps` | `[hub]` | playtime doesn't count |
| Bounty | `bounty.disabled-maps` | `[hub]` | bounties can't be set |
| Daily reward | `daily.disabled-maps` | `[]` | works: in the hub the player picks a map with chat buttons; listed maps are never in the buttons |
| /sell | `sell.disabled-maps` | `[]` | selling is already closed in the hub by `no-income-maps` |
| Mobs and ore | `earnings.disabled-maps` | `[survival]` | another meaning: mobs and ore never pay on this map (a normal map without this income) |
| Income tax | `income-tax.disabled-maps` | `[]` | no income tax |

**Why two settings.** `no-income-maps` is a safety net: whatever happens, dollars don't appear in the hub. `disabled-maps` is about convenience and is set per feature, because maps differ: on Survival mobs may pay nothing while the auction stays open; the donation shop may be open in the hub while the casino is not.

**If your hub or lobby has another name** (for example `lobby`):

1. `no-income-maps: [lobby]` — no money is earned there.
2. In every feature that should be closed there, replace `hub` in `disabled-maps` with `lobby`: `auction`, `quests`, `pass`, `casino`, `cases`, `donation-shop`, `playtime-rewards`, `bounty`.
3. `/ibe reload`.

> [!IMPORTANT]
> If you do only step 1, the auction, quests, pass and casino still open in the lobby. No money is paid there, but players see menus and quests that don't count there.

<a id="exchange"></a>
### Currency exchange

`/exchange rubies dollars 5` at your rates, only in the directions you allow:

```yaml
exchange:
  fee-percent: 0
  rates:
    rubies-dollars: 100   # 1 ruby = 100 dollars, only this way
```

Don't allow both ways between a per-map currency and a server-wide one, or money could travel between maps through it.

<p align="center"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="420"></a><br><sub>/exchange — exchange rates</sub></p>

<a id="map-transfer"></a>
### Money between maps

Players move their **own** money from one map to another along the routes you allow. The fee goes to the treasury.

| Command | What it does |
|---|---|
| `/mapmoney` | shows the routes |
| `/mapmoney survival 5000` | from the current map to Survival |
| `/mapmoney anarchy virus 5000` | from any map |

```yaml
# plugins/IBEconomy/economy/map-transfer.yml
map-transfer:
  no-return: true     # after Anarchy → Survival, never Survival → Anarchy
  once: false         # true = each route only once
  min: 100
  daily-limit: 0
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" = any map
```

No route — no transfer. → [Settings](CONFIG.md#seasons-maps-realty)

<a id="seasons"></a>
### Seasons and hall of fame

A map wipe is one command: `/ibe reset dollars anarchy 0` (or `all` for every map). Before the wipe the plugin:

- backs up **all** balances into `backups/` (`/ibe restore <file>` brings them back);
- saves the map's top as a season — season 1, 2, 3...

Old tops: `/halloffame anarchy`, `/halloffame anarchy 2`, `/baltop anarchy season 1`. On a scoreboard: `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%`.

---

<a id="paying-and-trading"></a>
## 3. Paying and trading

<a id="pay"></a>
### /pay, requests and the head menu

- `/pay <player> <amount> [currency]`; `/pay * <amount>` — everyone online.
- Amounts from `pay.confirm-above` (10 000) ask for a click in a confirmation menu.
- `/pay` **without arguments** opens the heads of online players → amount buttons or "Other amount" → confirmation. A button switches the currency.
- `/payrequest <player> <amount>` — ask for money with **Pay / Decline** buttons. `/paytoggle` — stop incoming payments.
- On join a player sees how much money arrived while they were away.
- Daily `/pay` limit per currency: `pay-limit` (on by default).

<p align="center">
<a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="380"></a>
<a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="380"></a><br>
<sub>Confirmation of a large transfer · /history</sub>
</p>

<a id="trade"></a>
### Safe /trade

1. `/trade <player>` sends a request with **[Accept] / [Decline]** buttons (60 seconds).
2. In the shared window each player has a half: click an item in your inventory to put it in, click it in your half to take it back. Money — the `+amount` buttons or your own amount.
3. The red/green wool is your confirmation; any change clears both.
4. The trade runs only when **both** confirm. Closing the window, leaving or a server stop returns everyone's own items.

Money is checked again when the trade runs; the same protections as `/pay` apply. `trade.max-distance: 32` (`0` — anywhere on the same map).

`trade.same-map: true` — both players must be on the same map. If one of them leaves for another map, the trade is cancelled and the items go back on their own map.

<p align="center"><a href="images/gallery/1.1.2-trade.png"><img src="images/gallery/1.1.2-trade.png" width="620"></a><br><sub>Request with buttons, both halves of the window, both players confirm</sub></p>

<a id="signs"></a>
### Shop signs

Written like in EssentialsX:

```text
[Buy]      [Sell]     [Trade]        [SellAll]   <- line 1
1          16         4                          <- amount
diamond    wheat      hand                       <- item id, or hand = the item in your hand
100        5          B 100 : S 60               <- price
```

| Sign | Who creates it | What it does |
|---|---|---|
| `[Buy]` / `[Sell]` | admins (`ibeconomy.sign.create.buy` / `.sell`) | buy from / sell to the server, no chest |
| `[Trade]` | players | a shop on a chest or barrel: right click buys, left click sells; the owner gets or pays the money |
| `[SellAll]` | admins (`ibeconomy.sign.create.sellall`) | sells the whole inventory at `shops/prices.yml` prices; line 2 empty = everything, or one item. Works even with `/sell` off |

- A currency may follow the price: `100 rubies`.
- The owner sees the stock by clicking and breaks the sign with **Shift + left click**.
- Signs are waxed; other players can't open, break, blow up or empty a shop chest with a hopper.

<p align="center"><a href="images/gallery/1.1.2-signs.png"><img src="images/gallery/1.1.2-signs.png" width="620"></a><br><sub>[Buy] server sign · [Trade] player shop on a chest</sub></p>

<a id="shared-accounts"></a>
### Shared accounts and clan banks

- `/account create <name>`, `add <player>`, `deposit`, `withdraw` — an account for a clan, town or team with an owner and members (up to `shared-accounts.max-per-player` per owner).
- `/clanbank` — a clan or town bank for **any** clan plugin through PlaceholderAPI. SimpleClans: `%simpleclans_clan_tag%` / `%simpleclans_is_leader%`; Towny: `%townyadvanced_town%` / `%townyadvanced_is_mayor%`. Only leaders withdraw; an optional regular clan tax.

<p align="center"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="420"></a><br><sub>/account — shared accounts</sub></p>

---

<a id="bank-and-money-tools"></a>
## 4. Bank and money tools

<a id="windows"></a>
### Windows instead of commands (1.5.7)

Some commands used to answer in the chat: "now type this command". Now a command without words opens a window, and everything is chosen by a click. The commands themselves stay: whoever likes typing, types as before.

| Command | In the window | The same in the chat |
|---|---|---|
| `/termdeposit` | your deposits and terms, the amount, take one early | `/termdeposit open week 5000` · `/termdeposit list` |
| `/exchange` | pick the currencies and the amount, see what you get | `/exchange rubies dollars 5` |
| `/loan` | take a loan, pay it back | `/loan take 1000` · `/loan repay all` |
| `/lend` | lend to a player, accept, pay back | `/lend Steve 1000 10 7` · `/lend repay` |
| `/lottery` | the prize, buy 1, 5 or 10 tickets | `/lottery buy 5` · `/lottery info` |
| `/insurance` | the price for every number of days | `/insurance buy 7` |
| `/account` | accounts, members, put in, take out | `/account create fam` · `/account deposit fam 100` |
| `/goal` | chip in; an admin also creates, resets and deletes goals here | `/goal give goal1 500` · `/goal create arena 50000 Arena` |
| `/bounty` | the button "Put a bounty": head → amount | `/bounty set Steve 500` |
| `/referral` | say who invited you, see your rewards | `/referral Steve` |
| `/mapmoney` | where from and where to, what arrives | `/mapmoney virus old 500` |
| `/halloffame` · `/toprewards` | past seasons; prizes and the time left | `/halloffame survival 2` |
| `/coins` · `/withdraw` | turn money into coins or a paper note and back | `/coins withdraw 500` · `/withdraw 500` |
| `/payrequest` · `/trade` | pick the player by the head | `/payrequest Steve 100` · `/trade Steve` |
| `/privat` | your privates: go home, friends, buy a block | `/privat add Steve` · `/privat help` |
| `/topkills` · `/toponline` | the top with periods and maps | `/topkills week server` |
| `/treasury` · `/eco` | admins: pay from the treasury, players and their balances | `/treasury give Steve 500` · `/eco give Steve 500` |
| `/promo` | asks for the code in the chat | `/promo NEWYEAR` |

<p align="center"><a href="images/gallery/1.5.7-windows.png"><img src="images/gallery/1.5.7-windows.png" alt="Windows: server goals, inviting friends, money between maps, treasury, my privates" width="700"></a><br><sub>Windows: server goals, inviting friends, money between maps, treasury, my privates</sub></p>

**How to choose the amount.** There are ready amounts: the least, a quarter, half and everything. Need another one: "My own amount", write the number in the chat. `-` cancels. The player is offline and not in the list: "Write the name".

- **The map** is still chosen with buttons in the chat, as in `/daily` and `/exchange` from the hub: it is quicker there.
- **Buttons for your menus.** `/ibe editor` → "Menus" → a button → "Any click": the new ones are `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade` and `privats` (my privates).
- **Friends in a private** are added by a click too: `/privat` → right click on the private, or "Members" in the private's own menu.
- **Don't want windows?** `menu.windows: false` in `interface/menu.yml`, then `/ibe reload`: the answers go to the chat again.

<a id="bank-or-deposit"></a>
### Bank or term deposit?

| | Bank `/bank` | Term deposit `/termdeposit` |
|---|---|---|
| What for | to keep money: it isn't lost on death | to earn more |
| Take it back | any time | at the end; earlier is possible, but without the bonus |
| Interest | small, every hour, while the player is online and not idle | big, once, at the end: +3% a week, +15% a month |
| How much fits | by the bank's level: 10,000 · 50,000 · 250,000 | a week: up to 100,000, a month: up to 500,000; three deposits at once |

The bank's window shows the interest and the next payout. **A full bank earns nothing**: the interest has no room, so upgrade it or take some money out. The clock at the bottom right leads to the deposits.

<a id="bank"></a>
### Bank with interest

`/bank` — savings separate from the wallet. Shops and `/pay` can't spend them.

- Interest every `interest-interval-minutes`: savings × `interest-percent`, but no more than `max-interest`.
- AFK players get nothing, so AFK farms don't work. With the defaults level 3 pays at most 400 per hour.
- `/bank upgrade` buys the next level (more capacity, more interest).

```yaml
# plugins/IBEconomy/economy/bank.yml
bank:
  levels:
    1: {capacity: 10000, interest-percent: 0.2, max-interest: 20, upgrade-cost: 0}
    2: {capacity: 50000, interest-percent: 0.3, max-interest: 150, upgrade-cost: 5000}
    3: {capacity: 250000, interest-percent: 0.4, max-interest: 400, upgrade-cost: 25000}
```

<p align="center"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="420"></a><br><sub>/bank — bank menu</sub></p>

<a id="banknotes"></a>
### Banknotes and coins

| | Banknote `/withdraw` | Physical coins `/coins` |
|---|---|---|
| What it is | a paper item with a fixed amount | money as stackable gold items |
| Cash in | right click | `/coins deposit [hand\|all]` or right click |
| Anti-dupe | every banknote works once | the server counts issued coins and never accepts more |
| Default | on | off |

- **Personal banknote:** `/withdraw <amount> [currency] <player>` — only that player can cash it.
- Both are cashed only on the map where they were made.

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Term deposits: what comes back and when · Personal banknote</sub></p>

<a id="loans"></a>
### Loans and term deposits

**Server loans** — `/loan take <amount>`, `/loan repay [amount|all]`. Debt = amount + `interest-percent`. Overdue: one fine, `/pay` and banknotes are blocked, the debt is taken from the wallet automatically. Bigger loans for higher bank levels; `from-treasury: true` lends the treasury's money.

**Term deposits** — `/termdeposit open week 5000`: money is locked for some days and comes back with interest. `close <id>` early — no interest.

**Loans between players** — `/lend Steve 1000 10 7` offers Steve 1000 at 10% for 7 days (he returns 1100).

1. Steve answers with the **[Accept] / [Deny]** buttons or `/lend accept|deny` within 2 minutes.
2. `/lend` lists debts both ways with a **[Repay]** button; `/lend repay <number> [amount]` pays in parts.
3. After the due date the debt is taken automatically; until then the borrower can't send money.

<a id="insurance"></a>
### Insurance

`/insurance buy 7` — while insured, death costs no money (see [Death loss](#death-loss)) or less with `cover-percent`. The premium goes to the treasury.

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance · /lend between players</sub></p>

→ [Settings: loans, deposits, insurance](CONFIG.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Earning money

**No dollars in the hub.** `no-income-maps: [hub]` in `config.yml` — on these maps per-map money can't be earned: `/sell` and sell all, sell signs, traders without their own map, mobs and ore, exchanging into dollars, loans, cashing banknotes, dollar promo codes, the bank and term deposits. Rubies (a global currency) are not limited. `[]` — no limit. In the hub `/exchange` offers map buttons in chat (`exchange.credit-maps`). → [Hub and closed maps](#map-limits)

<a id="playtime-reward"></a>
### Playtime reward

Every `interval-minutes` of **active** play the player gets money. Doing nothing longer than `afk-minutes` doesn't count.

```yaml
# plugins/IBEconomy/game/playtime-rewards.yml
playtime-rewards:
  interval-minutes: 30
  disabled-maps: [hub]
  mode: best                 # best = only the largest reward; all = every matching one
  rewards:
    default: {permission: "", amount: 50}
    vip: {permission: "ibeconomy.reward.vip", amount: 100, maps: [survival]}
```

Each reward: permission (empty — everyone), currency, amount, console commands (`%player%`) and maps.

<a id="daily-reward"></a>
### Daily reward

`/daily` — a reward with a streak bonus (+50 per day in a row, up to 7 days) and multipliers by permission (`ibeconomy.daily.vip: 1.5`).

- For a per-map currency the reward goes to the map the player is on.
- **In the hub** there is nothing to spend, so `/daily` shows a button for every map and the player picks one. `/daily <map>` sends it straight there.
- `reward-maps` limits the maps; `choose-map: false` says "not available here" instead.

**Streak bonuses (1.4.5).** `daily.milestones` — extra rewards on streak day N on top of the normal one: by default 7 days — 1000, 14 days — 3000, 30 days — 50 rubies and an announcement. Each day: `amount`, `currency` (empty — the /daily currency), `commands` (`%player%`, `%streak%`), `broadcast: true`. Miss more than `reset-after-hours` — the streak restarts at 1 and the bonuses can be earned again. The placeholder `%ibeco_daily_next_milestone%` — the day of the next bonus.
```yaml
# plugins/IBEconomy/game/daily.yml
daily:
  milestones:
    7: {amount: 1000}
    30: {amount: 50, currency: rubies, commands: ["lp user %player% permission settemp kits.streak true 7d"], broadcast: true}
```

<p align="center">
<a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="380"></a>
<a href="images/gallery/1.1-lottery-daily.png"><img src="images/gallery/1.1-lottery-daily.png" width="380"></a><br>
<sub>In the hub /daily asks for the map · Lottery, daily reward and /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Money for mobs and ore

On by default. Money per mob and per ore, paid once a minute as one history line; the action bar shows `+amount`.

- **Never pays:** creative mode, spawner/egg/bred mobs, golems, split slimes, ore placed by players, silk touch.
- `chunk-kill-limit: 30` per 10 minutes — mob farms and AFK grinding stop paying.
- `hourly-cap: 2000`, `ores-only-in-mines`, maps where it pays, a VIP bonus (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Refilling mines

A box that refills with ore by itself, for example in the Anarchy hub. Admins only (`ibeconomy.mine.admin`).

**Easier with the mouse (1.5.6):** `/ibe editor`, also inside a protected hub. [Step by step](#editor-mines)

**1. Select the area** — any way you like:

| Way | How |
|---|---|
| `/ibmine wand` | the plugin's [golden axe](#golden-axe): left click — corner 1, right click — corner 2 |
| WorldEdit `//wand` | its selection is picked up automatically |
| `/ibmine pos1` / `pos2` | the block you look at |

**2. Create the mine** (the first word after `create` is its name):

```text
/ibmine create hub                      # the standard mix from mines.default-blocks
/ibmine create iron iron_ore            # iron only
/ibmine create ores iron_ore gold_ore   # half and half
/ibmine create mix stone:70 iron_ore:30 # your own shares
/ibmine create rubies modid:ruby_ore    # modded ores work too
/ibmine create hub copy                 # copy mode — a mine you built by hand
```

**3. Set the refill:**

```text
/ibmine interval hub 15        # every 15 minutes (0 = no timer)
/ibmine percent hub 70         # or when 70% is dug out
/ibmine set hub diamond_ore 10 / unset hub coal_ore
/ibmine reset hub | info hub | list | delete hub
```

> [!TIP]
> **Copy mode** — build the mine by hand (any blocks, modded too), select it and run `/ibmine create hub copy`. Every refill puts the same picture back. Changed the design? Rebuild and run `/ibmine copy hub`. Air inside a copy mine stays air and doesn't count as a block.

- The mine is filled right after creating; players inside are lifted to the top before each refill.
- **Auto-pickup:** drops go straight into the inventory of the player who broke the block — nobody nearby can take them; what doesn't fit stays on the ground for that player only.
- Placeholders: `%ibeco_mine_hub_reset%`, `%ibeco_mine_hub_left%`.
- Put a `[SellAll]` [sign](#signs) next to the mine — one click sells the ore.

<p align="center">
<a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="380"></a>
<a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="380"></a><br>
<sub>A mixed mine · a one-block mine</sub>
</p>

→ [Settings: earnings and mines](CONFIG.md#earnings-and-mines)

<a id="sell"></a>
### /sell and /worth

`/sell hand|all|<item>`, `/worth [item]` — sell items to the server. On by default.

- Prices in `shops/prices.yml`: default prices plus own prices per map (`0` — not bought on that map).
- **1.4.8: prices for every Minecraft item.** `shops/prices.yml` has about 1200 items: planks, blocks, food, tools, furniture. Prices come from raw materials (log 0.5, iron 4, gold 5, diamond 50): a crafted item is worth 90% of its ingredients, so you can't craft and sell for more. What farms make easily (stone, bamboo, string, bones, pearls) pays pennies. Command blocks, spawn eggs, potions, enchanted books and shulker boxes are not bought. On update the old `shops/prices.yml` is replaced by this list automatically (once); the old file is kept as `prices.yml.before-1.4.8`.
- **Worn items** (1.4.8, `sell.damaged-items`): `scaled` — price × durability left, `full` — like a new one, `none` — not bought. A shulker box or bundle with items inside is not bought.
- Named or enchanted items are not bought; `daily-limit` caps the money per day.
- **Floating prices** (off by default): every `step` items sold lower the price by `drop-percent`, never below `min-percent`; prices recover every hour.
- **Every map has its own floating price** (1.4.0, `floating.per-map: true`): wheat sold on Anarchy gets cheaper only on Anarchy. An [economy event](#economy-events) can raise `/sell` prices (`sell-multiplier`).

<a id="referrals"></a>
### Referrals and promo codes

- **Referrals:** a newcomer types `/referral <inviter>` in the first hour. After 2 hours of play both get a reward and your commands run. Accounts from one IP can't invite each other.
- **Promo codes** (on by default, no codes until you add them): `/promo START2027` — amount, uses, per player, expiry date, permission, commands. → [Settings](CONFIG.md#more-features)

<a id="top-rewards"></a>
### Top rewards of the week and month

> [!TIP]
> **Easier with the mouse (1.5.7):** `/ibe editor` → "Quests, jobs, rewards" → Prizes for tops. [Step by step](#editor-rewards).

Every 7 days the three players who **earned** the most on a map get 5000 / 3000 / 1000; every 30 days — 15000 / 9000 / 3000. Separately on every map.

- **Earned** = selling, mobs and ore, daily, rewards, lottery, bounties, interest, referrals. Transfers from players don't count, so a place can't be bought. `by: balance` ranks by money at the end instead.
- Prizes come **from the treasury** — if it's short, the prize is cut. Fill it: `/treasury add 20000 dollars anarchy`.
- More places: `rewards: [10000, 5000, 3000, 1000, 500]`; a daily prize: `day: {days: 1, rewards: [500]}`; commands per place give ranks or items.
- `/toprewards` — periods, prizes and time left; `/toprewards payout week` pays now (admin). Placeholder `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Example: top-rewards</b></summary>

```yaml
# plugins/IBEconomy/holograms/top-rewards.yml
top-rewards:
  by: earned              # earned | balance
  from-treasury: true
  skip-maps: [hub]
  periods:
    week:  {days: 7,  rewards: [5000, 3000, 1000]}
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:            # a list per place: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Block privates

> Needs **WorldGuard 7**. Commands: `/privat`, `/phome`.

A player places a private block — a WorldGuard region appears around it, with the player as owner (priority 10). Every map in `private-blocks.maps` has its own settings and worlds; elsewhere the block is a normal block.

<p align="center"><a href="images/gallery/1.5.2-privates.png"><img src="images/gallery/1.5.2-privates.png" width="640"></a><br><sub>Privates of every type: owner, size, durability in hearts, anti-raid status, number</sub></p>

### Anarchy and survival

| | Anarchy | Survival |
|---|---|---|
| Size | a cube: 5×5×5 ... 71×71×71 | full world height |
| Explosions | TNT breaks blocks inside (raids) | nothing breaks inside |
| Durability | hearts, every explosion near the block takes 1 | none — privates are permanent |
| Raid alert, shield, hidden private | on | off |
| WorldGuard flags | `pvp: allow` | `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` |

Every extra (`shield`, `hide`, `effects`, durability) is turned on or off per map.

### Size and height

The block is the center. `size` is width and length: the block plus `(size − 1) / 2` blocks to each side. `height` goes the same way up and down:

| Type | `size` | `height` | Down + block + up | Region |
|---|---|---|---|---|
| iron | 5 | 2 | 2 + 1 + 2 | 5×5×5 |
| gold | 7 | 3 | 3 + 1 + 3 | 7×7×7 |
| diamond | 11 | 5 | 5 + 1 + 5 | 11×11×11 |
| emerald | 15 | 7 | 7 + 1 + 7 | 15×15×15 |
| netherite | 71 | 35 | 35 + 1 + 35 | 71×71×71 |

**What is sold.** On a new server (1.5.7) iron costs 500, gold 1500, diamond 5000 and emerald 15000 of the map's money in `/privat shop`; crafted and mined ones work too. **A server that updates keeps its prices**: these blocks have price 0 there, they are grey in the editor until you set a price — [with the mouse](#editor-shops). Netherite (71×71) is only bought for 20 rubies in `/privat shop`; a crafted one is a normal block. Switch the maps on and off in `/ibe editor` → Features → Privates: Anarchy, Privates: Survival. The world names are in `worlds`.

`height: 0` — from bedrock to the sky (survival). Add your own block types with your own sizes and prices. A new size applies to new privates.

### Placing and playing

- **Sneak** — places a normal block. Inside your own private the block is always normal (build with it). `/privat toggle` — privates off for you.
- A private never overlaps other privates or regions with priority 10+ (give spawn and hub 10 or more). It fits inside lower-priority zones.
- **Click the block** — the private menu (forms on Bedrock).
- **Enter/leave message** for your own privates — in chat or the action bar.

### Durability and raids (anarchy)

- An explosion from `damaged-by` within `damage-radius` (4) of the block takes 1. At zero the block vanishes (no drop) and the region is removed.
- The block itself is never broken by the explosion, pistons, withers or endermen.
- A hit starts a **raid** for 2 minutes: the owner and members get a title, a sound and a message with coordinates; no removing, repairing or shield until it ends.
- `/privat repair` and `/privat upgrade` — for money, to the treasury.

### Shield, hidden privates, effects

| Command | What it gives |
|---|---|
| `/privat shield 6` | anti-raid shield: explosions do nothing for 6 hours (paid, a pause between shields) |
| `/privat hide` | hidden private: only members see the hologram and info (for rubies) |
| `/privat holo off` · `on` | Remove or return the label above your block. `/privat holo` — a window to pick the lines (owner, size, hearts...) |
| `/privat effects` | invisibility, resistance (rubies), haste, speed, regeneration, night vision (money) — 1 hour inside the private |
| `/privat add\|remove <player>` | members |
| `/phome [n]` · `/privat sethome` | teleport to your private (5 s standing still). Beside your private block, in the same room even underground (1.5.7). `/privat sethome` — your own point |
| `/privat shop` | buy private blocks, for example in the anarchy hub. From the hub: pick a map, the block waits in `/ibmail` on it |
| `/privat give <player> <type>` | admin: give private blocks |

<p align="center"><a href="images/gallery/1.5.2-privat-menus.png"><img src="images/gallery/1.5.2-privat-menus.png" width="640"></a><br><sub>Private shop · private menu · label lines · open to the clan · anti-raid shield</sub></p>

> **Easier with the mouse (1.5.7):** `/ibe editor` → "Menus" → "Private block shop". [Step by step](#editor-shops).

### Hologram lines

`hologram.lines` per map: `type, owner, size, durability, shield, id`. Durability and shield lines show only where the map has them. Without `lines` — automatic.

<a id="privat-cleanup"></a>
### Cleanup of inactive players' privates (1.4.4)

The map is big and privates of players who left long ago take space. The admin doesn't need to look for the blocks — one command finds them all.

```text
/privat cleanup                 # privates of players away 180+ days (half a year) — only a list
/privat cleanup 90              # away 90+ days — a list
/privat cleanup 365 survival    # away a year+, only on Survival — a list
/privat cleanup 180 confirm     # remove them for real
```

- **First a list, then removal.** Without `confirm` nothing is removed: you see how many privates were found, whose they are, where (world and coordinates) and how many days the owner has been away. Click the command at the end of the list to remove them.
- **What is removed:** the private block, its WorldGuard region and the record — even in unloaded chunks. Online players and players the server has never seen are never touched.
- **Report:** every removed private is written to `plugins/IBEconomy/cleanup/privates.log` (owner, coordinates, type, days away).
- **Auto cleanup** — off by default. `private-blocks.cleanup.auto: true` — once a day privates of players away `auto-days` days (365 = a year) are removed by themselves.
- Permission: `ibeconomy.privat.admin` (ops have it).

```yaml
# plugins/IBEconomy/land/private-blocks.yml
private-blocks:
  cleanup:
    command-days: 180    # /privat cleanup without days = 180
    auto: false          # true — automatic cleanup once a day
    auto-days: 365       # auto cleanup: privates of players away a year
```

→ [All private settings](CONFIG.md#block-privates)

---

<a id="region-shop"></a>
## 7. Region shop

> Needs **WorldGuard 7** (WorldEdit for the selection).

**Easier with the mouse (1.5.6):** mark the house with [the plugin's golden axe](#golden-axe) and choose the price in the editor, no WorldGuard commands needed. [Step by step](#editor-realty)

Sell or rent prepared regions (houses) for the money of their map:

```text
//wand                                    (select the house)
/rg define house1
/realty add house1 sale 50000             # sell forever
/realty add house2 rent 5000 7            # rent: 5000 for 7 days
/realty add house3 sale 300 rubies        # another currency
```

| Who | Commands |
|---|---|
| Players | `/realty` — menu (green — for sale, yellow — for rent, lime — yours); `/realty list`; `buy\|rent\|extend <region>`; `my`, `info`, `tp`, `sell` |
| Admins | `/realty free <region>` — evict; `/realty remove <region>` — off the market |

- The buyer becomes the only WorldGuard owner, so normal WG protection works.
- Rent ends by itself; a reminder comes `warn-hours` before. Money from sales and rent goes to the treasury.

<p align="center">
<a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="380"></a>
<a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="380"></a><br>
<sub>/realty menu · /realty list and info</sub>
</p>


<a id="realty-cleanup"></a>
### Homes of inactive owners (1.4.4)

A bought home is the owner's forever. But if the owner hasn't been online for half a year or more, the admin can take it back and put it on sale again — the owner gets part of the price back.

```text
/realty cleanup                 # bought homes of owners away 180+ days — only a list
/realty cleanup 365             # away a year+ — a list
/realty cleanup 200 virus       # away 200+ days, only on Virus — a list
/realty cleanup 180 confirm     # take them for real
/realty cleanup 90              # refused: at least min-days (180)
```

- **Not less than half a year.** The command refuses fewer days than `min-days` (180) — a home can't be taken from someone who was away a couple of months.
- **First a list, then taking.** Without `confirm` you see the region, the owner, how many days they've been away and how much they get back.
- **What happens:** the home goes back on sale at its price, the owner stops being the WorldGuard owner, and **`refund-percent` % of the price (75 by default)** goes to the owner's balance on the home's map. `refund-percent: 50`, `40`, `0` — any number.
- **Rented homes are not touched** — rent ends by itself.
- **Report:** `plugins/IBEconomy/cleanup/realty.log`.
- **Auto cleanup** — off by default. `realty.cleanup.auto: true` — once a day homes of owners away `auto-days` days (365 = a year) are taken by themselves.
- Permission: `ibeconomy.realty.admin`.

```yaml
# plugins/IBEconomy/land/realty.yml
realty:
  cleanup:
    command-days: 180    # /realty cleanup without days = 180
    min-days: 180        # fewer days can't be used
    refund-percent: 75   # how much of the price the owner gets back (0 — nothing)
    auto: false          # true — automatic cleanup once a day
    auto-days: 365       # auto: homes of owners away a year
```

---

<a id="treasury-and-taxes"></a>
## 8. Treasury and taxes

<a id="treasury"></a>
### Treasury

Taxes, fees and losses are collected in the treasury instead of vanishing. Prizes and loans can be paid from it.

| Command | What it does |
|---|---|
| `/treasury` | money in the treasury on every map |
| `/treasury give <player> <amount>` | pay a prize (admin) |
| `/treasury take <amount>` | remove money (admin) |
| `/treasury add <amount> [currency] [map]` | put money in (admin) |

`collect.<source>: false` — that money just leaves the economy. → [Settings](CONFIG.md#treasury-and-taxes)

<a id="taxes"></a>
### Taxes

| Tax | How it works | Default |
|---|---|---|
| **Income tax** | a percent of chosen income (mobs, ore, selling...) | off |
| **Wealth tax** | a percent of the part above a threshold (1 000 000 at 0.5% → balance 3 000 000 pays 10 000) | off |
| **Inactivity tax** | players away for 60 days lose 5% per day, never below 1000 | off |
| **Transfer tax** | per currency, `pay.tax-percent` | 0% |

No tax: `ibeconomy.tax.exempt`.

<a id="death-loss"></a>
### Money loss on death

Off by default, only on the maps you list (anarchy!). A player loses `percent` of the wallet: to the **killer**, as a **banknote** on the ground, to the **treasury** or nowhere. Not affected: `ibeconomy.deathloss.exempt` and insured players.

---

<a id="games-and-community"></a>
## 9. Games and community

<a id="bounties"></a>
### Bounties

`/bounty set <player> <amount>` — whoever kills the target gets the reward. A fee goes to the treasury; unclaimed bounties return to the setters after 7 days. `/bounty list` — a menu.

<a id="lottery"></a>
### Lottery and coin flip

- **Lottery** — `/lottery buy [count]`, a draw every 24 hours, a pot per map, part to the treasury. Fewer than 2 players — the pot carries over.
- **Coin flip** — moved into the [casino](#casino) in 1.3.3: a board of bets, challenges, plus jackpot, crash, roulette and more.

<a id="server-goals"></a>
### Server goals

Players chip in together: `/goal` shows progress bars, `/goal give fountain 500` contributes. When the target is reached everyone gets a message and your commands run.

```text
/goal create fountain 100000 &bFountain at spawn
/goal addcmd fountain broadcast The fountain is built! Thank you!
/goal reset fountain | clearcmd fountain | delete fountain
```

---

<a id="shops-and-donations"></a>
## 10. Shops and donations

<a id="donation-shop"></a>
### Donation shop

> **Easier with the mouse (1.5.7):** `/ibe editor` → "Menus" → "Donation shop". [Step by step](#editor-shops).

`/donateshop` — a menu from `shops/shop.yml`. Each item: slot, icon, name, lore (`%price%`), price, currency, console commands (`%player%`, `%uuid%`), permission and `once` (one purchase per player). Texts in the player's language: `{t:key}` — a line from `lang/*.yml`, `{key:<template>}` — the name of that case's key. The case keys in the shop are item keys (`... 1 item`).

**A shop for every map (1.3.4).** `shops:` in `shops/shop.yml` holds a shop per map: `shops.default` — keys and kits for every map without its own section, titled with the map name; add `shops.virus:` and so on for a map of its own. The money is taken on the shop's map. `/donateshop virus`, a `shop:virus` button or `/ibholo create shop virus` open the Virus shop from anywhere; goods bought from the hub for another map wait until the player enters it (`delivery: map`, privileges — `delivery: now`). `donation-shop.disabled-maps: [hub]` — `shops.default` doesn't open there. An old `shops/shop.yml` (plain `items`) is converted on start by itself: your items go to `shops.default`, the hub shop is added, the old file is kept as `shop-old.yml`.

**Named shops, rank-only items and discounts (1.3.5).** Besides map shops, `shops:` can hold shops with any name: `shops.vip:` with `map: anarchy` is a second shop on Anarchy (without `map:` — the map the player stands on). Open it with `/donateshop vip`, a `shop:vip` button or NPC (`/ibtrader set <id> action shop:vip`, `ibe open %player% shop:vip` from Citizens) or a hologram `/ibholo create shop vip`. Tab suggests only the shops the player may open.
- `permission` / `permission-name` on a shop — who may open it; others get "This shop is only for VIP".
- `permission` / `permission-name` on an item — the item stays visible with "🔒 Only for Legend" in its lore and can't be bought. `hide-locked: true` on the shop hides such items instead (off by default).
- `owned-permission: "group.vip"` — a player who already has it sees "✔ You already have it" and can't pay twice (the hub ranks have it).
- `once: true` — after the purchase the item shows "✔ Bought".
- `discounts: {"group.vip": 5, "group.legend": 15}` on a shop or an item — the biggest one the player has counts; the old price is struck out. The hub uses it as a discount on the next rank.
The new `shops/shop.yml` has ready examples: `vip` (VIP only, one Legend-only item inside), `legend` (one-time items), `mixed` (for everyone, items for VIP, Premium, Legend, rank discounts). The examples are added to an existing `shops/shop.yml` once by themselves (`vip` and `mixed` on `anarchy`, `legend` on `survival` — change `map:` to your maps or remove it); your own shops stay, deleted examples don't come back. The hub shop gets the next-rank discount and "already owned" once too, if it sells the stock ranks; your prices stay.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Rank shop: one item for each rank</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Hologram templates shop-vip, shop-legend and shop-mixed</sub></p>

**Your own shop in 4 steps (1.3.6).**
1. In `shops/shop.yml` copy any named shop (for example `mixed`) under `shops:` and give it your name, for example `prizes:`; set `map:`, `title: "&aPrizes · %map%"` and your items.
2. `/ibe reload` — the plugin makes the hologram template `shop-prizes` in `holograms/holograms-templates.yml` by itself (the title is taken from the shop, the click opens it). Change its colours, icon and lines there like any template.
3. Place it: `/ibholo create shop-prizes`.
4. A shop without its own `map:` opens on the map where the player stands. To sell it on a chosen map from the hub, add the map: `/ibholo create shop-prizes anarchy` — the hologram shows Anarchy and opens the shop for Anarchy money (bought items are delivered on Anarchy). The same with a command `/donateshop prizes anarchy` or a button `shop:prizes:anarchy`.
4. Or attach the shop elsewhere: a button `/ibholo create button shop:prizes` (shows "Prizes"), an NPC `/ibtrader set <id> action shop:prizes`, Citizens and other NPC plugins — console command `ibe open %player% shop:prizes`, or the command `/donateshop prizes`.
A template is made once: delete it and it doesn't come back (the list is `shop-templates-made` at the end of `holograms/holograms-templates.yml`; remove the name there to get it again).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Donation shop · loans</sub></p>

**Promotions (1.4.0).** On an item in `shops/shop.yml`:

- `sale: {percent: 30, until: "2026-12-31 23:59"}` — a sale until that time (without `until` — always); the lore shows "Sale -30% (ends in …)".
- `stock: 100` — only 100 pieces for the whole server; the lore shows "Left: 37/100", then "Sold out".

On a shop: `daily-deal: {percent: 20}` — every day one item of the shop (the same for everyone) is the **item of the day** with 20% off.

The player gets the biggest of: his rank discount, a sale, the item of the day, an [economy event](#economy-events) `shop-discount`.

```yaml
shops:
  anarchy:
    daily-deal:
      percent: 20
    items:
      kit:
        price: 300
        sale: {percent: 30, until: "2026-12-31 23:59"}
      legendary-key:
        price: 900
        stock: 50
```

<a id="website-top-up"></a>
### Website top-up

Your store (Tebex, EasyDonate, your own site) sells only the donation currency; ranks and kits are bought in game in `/donateshop`. Set the console command:

```text
ibtopup {player} {amount} {payment_id}
```

- Only the console or RCON can run it; `ibeconomy.topup` is given to nobody, not even OPs.
- The same payment id is **never delivered twice**.
- `bonus: {1000: 10, 5000: 20}` — +10% from 1000, +20% from 5000.
- Alternative: `eco give {name} 100 rubies order:{id}`.

<a id="subscriptions"></a>
### Recurring payments

Every `every-days` days the players with `permission` (empty — everyone) pay `amount` + `per-unit` × a number from a placeholder — for example a **tax for every block private** (`%ibeco_privat_count%`, works without PlaceholderAPI) or a VIP fee. Nothing to pay (0 privates) — nothing is charged and there's no message. Not enough money — the player gets a message in their language, the `on-fail` commands run (for example remove a rank) and it's retried after `retry-hours`. `name: "{t:sub-name-privat-tax}"` — the name from lang in the player's language ("Private tax"), or write your own. `/subscriptions` shows what will be charged. Privates are bought forever — this is an optional tax, off by default.

<details>
<summary><b>Example: a tax on block privates</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
subscriptions:
  enabled: true
  list:
    privat-tax:
      name: "{t:sub-name-privat-tax}"
      permission: ""
      unit-placeholder: "%ibeco_privat_count%"
      per-unit: 50
      every-days: 7
```
50$ a week for every block private of the player; no privates — nothing to pay.
</details>

**1.4.3: which map pays.** In the hub (`no-income-maps`) nothing is charged and no "not paid" message is shown — the payment waits until the player enters a map. `maps: [survival]` — always charge from the Survival balance, wherever the player is. With two maps (`maps: [survival, anarchy]`) the payment is still charged once: from the map the player is on, otherwise from the first one. Different claims on different maps with different prices — make two payments, one map each:

<details>
<summary><b>Example: different tax on two maps</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
subscriptions:
  enabled: true
  list:
    tax-survival:
      name: "Private tax (Survival)"
      amount: 100
      every-days: 7
      maps: [survival]
    tax-anarchy:
      name: "Private tax (Anarchy)"
      amount: 50
      every-days: 7
      maps: [anarchy]
```
Every 7 days 100$ is taken from the Survival balance and 50$ from the Anarchy balance, independently.
</details>

---

<a id="tops-and-screens"></a>
## 11. Tops, holograms and screens

<a id="top"></a>
### Top

`/baltop [currency] [map]` — a menu with heads (or `text` in chat). Weekly and daily earners are on [holograms](#holograms).

> [!TIP]
> **Hide admins from the top:** give `ibeconomy.top.exempt` — they disappear from `/baltop`, placeholders and the web panel; their money is untouched. `*` includes it, so an owner with `*` sets it to `false` explicitly to stay in the top.

<p align="center">
<a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="380"></a>
<a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="380"></a><br>
<sub>/baltop · /baltop anarchy text</sub>
</p>

<a id="holograms"></a>
### Holograms

Built in (TextDisplay, no hologram plugin), any number, on any map. Stand where it should be and pick a template.

<a id="hologram-templates"></a>

➡ [All holograms and their commands](#all-holograms)
**Templates** — `/ibholo templates` lists them all:

| Template | Shows | Example |
|---|---|---|
| `top` · `week` · `day` | the richest · top earners of the week · of the day | `/ibholo create top` |
| `tops` | flips through all three every 8 seconds | `/ibholo create tops anarchy` |
| `mine` | ore left with a bar, refill timer | `/ibholo create mine hub` |
| `goal` | a server goal: bar, collected, left | `/ibholo create goal fountain` |
| `lottery` | jackpot and draw timer; click — buy a ticket | `/ibholo create lottery` |
| `casino` | top 3 casino winners: without a map — all maps, with a map — that map (`/ibholo create casino virus`); click — the casino menu | `/ibholo create casino` |
| `coinflip` · `jackpot` · `crash` · `roulette` | casino games: bets, pot, multiplier, spin timer ([more](#casino-holograms)) | `/ibholo create jackpot anarchy` |
| `shop` | the donation shop; with a map — that map's shop from anywhere (the hub too), click — open it | `/ibholo create shop virus` |
| `shop-vip` · `shop-legend` · `shop-mixed` | example shops from `shops/shop.yml` in their own colours: gold VIP, purple Legend, blue shop for everyone; click — that shop (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | week and month prizes, time to payout | `/ibholo create toprewards` |
| `halloffame` | top 3 of the last season | `/ibholo create halloffame anarchy` |
| `bounties` | the 5 biggest bounties | `/ibholo create bounties` |
| `treasury` · `economy` | the treasury · all money, the richest, earned today | `/ibholo create economy` |
| `exchange` · `realty` | exchange rates · houses on the market | `/ibholo create realty` |
| `event` | a countdown, then "Started!" | `/ibholo create event 2026-12-31 20:00 New Year` |
| `info` | your own lines: rules, news | `/ibholo create rules info Rules` |
| `custom` | your own hologram: only your title and lines, any colours, animations and backgrounds | `/ibholo create old custom` |
| `world-survival` · `world-anarchy` | ready signs above portals: green Survival · red Anarchy, the texts in every language | `/ibholo create surv world-survival` |
| `world-hub` | **personal** hub sign: hello, players online in total and on every map | `/ibholo create hubinfo world-hub` |
| `market` | market prices of 5 goods: buy, sell, change over a day; with a map — that map's prices even in the hub; click — the market | `/ibholo create prices market anarchy` |
| `orders` | the 5 most valuable buy orders of a map and how many there are; click — this map's orders, from the hub too | `/ibholo create wanted orders anarchy` |
| `balance` · `daily` · `welcome` | **personal**: everyone sees own money, streak, name | `/ibholo create balance` |
| `button` | a button that opens a menu | `/ibholo create button shop` |

All buttons use this one template; the text comes from the action (`casino:jackpot` → "Jackpot", `shop:prizes` → the shop name), the icon is chosen by itself (`icon: auto`). Change `button` in `holograms/holograms-templates.yml` and every button changes; for one button in another style copy `button` under a new name (`button-gold`, `needs: action`) and place it with `/ibholo create button-gold casino:jackpot`.

Example — a gold button: add this to `templates:` in `holograms/holograms-templates.yml`, `/ibe reload`, then `/ibholo create button-gold casino:jackpot` (or any other action).

```yaml
  button-gold:
    needs: action
    icon: auto
    icon-motion: bob
    scale: 1.1
    background: "#B0403008"
    width: 200
    refresh-seconds: 60
    lines:
      - "{anim:shimmer,#FFD700,#FFF6C2,bold:★ {action-title} ★}"
      - "{line}"
      - "{anim:pulse,#FFB300,#FFFFFF:{t:ht-click}}"
```

**Your own text on any hologram (1.3.6).** Without touching the template:
- `/ibholo text <name> title <text>` — replaces the first line (colours `&6`, `&#FFD700` and `{anim:...}` work), e.g. `/ibholo text button-12 title &6&lLegendary case &7· Anarchy`; `/ibholo text <name> title` with nothing — back to the template's line.
- `/ibholo text <name> add <text>` — a line under the title; `set <n> <text>`, `remove <n>`, `clear` — change or remove them.
Buttons of a case or game for a map add the map by themselves: `case:legendary:anarchy` → "Legendary case · Anarchy".

- Own name first: `/ibholo create spawn_top top dollars survival`. A top can show any map — even the Anarchy top in the hub.
- Event time: `2026-12-31 20:00`, `20:00` (the nearest), `+2h30m`, `+1d`.
- Info board lines: `/ibholo text rules add &fNo griefing`, then `set 2 <text>`, `remove 2`, `clear`, `title <text>`. Colours and any placeholders work.
- Change one: `/ibholo set <name> map|currency|size|template|arg|time <value>`; also `move <name>`, `delete <name>`, `list`, `refresh`. A taken name is not a problem: the new hologram gets a free one (`top-3`), so the same hologram and button can stand in any number of places on any maps.

<a id="hologram-look"></a>
**Look and animations**

Every template has a gradient title, a separator, a spinning item above it, a background and a size. Animations: `shimmer` (a glint runs over the text), `gradient`, `wave`, `rainbow`, `pulse`, `blink`, `type` (typewriter), `scroll`; `tops` flips pages, timers tick every second, the item spins (`spin`), bobs (`bob`) or swings (`swing`).

```text
/ibholo set mine-1 animation off            # this hologram without animations
/ibholo set mine-1 scale 1.5                # bigger
/ibholo set mine-1 background #B0000000     # or none / default
/ibholo set mine-1 icon DIAMOND             # or none;  motion spin|bob|swing|none
/ibholo set mine-1 width 320                # wider lines
/ibholo set mine-1 box-width 300          # fixed background 300 px wide: text wraps, the background never jumps
/ibholo set mine-1 box-rows 6   ·   padding 12   ·   padding-top 1   ·   padding-bottom 1   # fixed height in lines and inner padding
/ibholo set mine-1 icon-offset 0.3        # the icon higher (-0.3 — lower)
/ibholo set mine-1 scale default            # back to the template
```

**Own holograms and backgrounds (1.4.1).** No CMI or DecentHolograms needed:

```text
/ibholo create old custom                               # an empty hologram for your text
/ibholo text old title {anim:shimmer,#FF9800,#FFE0B2,bold:OLD WORLD}
/ibholo text old add &fA small map for experiments      # as many lines as you like
/ibholo text old add &7Survival: &a%ibeco_online_survival%   # players on Survival
/ibholo text old add &7Online: &a%ibeco_online%           # players online in total
/ibholo set old background #A0202020                     # colour (#AARRGGBB), none, default
/ibholo set old background-mode lines                    # block — one background, lines — a strip per line, none — none
/ibholo set old line-spacing 0.2                         # a clear stripe between the lines (lines mode); 0.1 — touching
/ibholo set old hint off                                # without the "Click to open" line, the click works (1.5.6)
/ibholo set old two-sided on                            # a still hologram readable from both sides (1.5.6)
/ibholo set old padding-top 0.5                          # fractions work: 0.3, 0.5, 1.5 (padding-bottom too)
```

`world-survival`, `world-anarchy` and `world-hub` are ready signs above portals: an animated title, a coloured background, the texts in the server language. `world-hub` is personal: it greets every player by name and shows who is online in total and on every map (`%ibeco_online_maps%`). Copy any of them in `holograms/holograms-templates.yml` under your own name to make one for your own world. In the `lines` mode every line is a separate strip; personal holograms always use one background.

**Many lines at once and a fixed hologram (1.4.2).** `/ibholo text virus add &fExplore a new world!\n&eTrains • Boats • Transport\n&aYour adventures start here!` adds three lines in one command (`\n` between them). Several settings in one command: `/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`. A chat message holds 256 characters — split a long list into two commands. A hologram turns to every player by default; `/ibholo set <name> facing fixed` freezes it facing the spot you stand on (stand in front of it and run the command), `facing north|south|east|west` or a number of degrees — by the compass, `facing vertical` — turns only left and right, `facing player` — back to following.

**Personal hologram and the player's own head (1.4.5).** `/ibholo set <name> personal on` — every player sees the hologram in their own language (`{t:key}` texts), with their own PlaceholderAPI values (`%player_name%`, `%statistic_deaths%`, a kit cooldown...). `off` — one hologram for everyone, `default` — as in the template. If such a hologram has `icon PLAYER_HEAD`, every player sees **their own head** above it. A welcome board at spawn, step by step:
```
/ibholo create hello custom
/ibholo set hello personal on icon PLAYER_HEAD icon-motion none facing fixed click command:kit start
/ibholo text hello title &a{t:hs-welcome} MyServer
/ibholo text hello add &6%player_name%
/ibholo text hello add &f{t:hs-deaths} = %statistic_deaths%
/ibholo text hello add &b{t:hs-kit-click}
```
`facing fixed` — the hologram stands still and faces where you stand when you type it. Ready texts for such boards are in `lang/<language>.yml`: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc` — change them or add your own keys.

All animations off: `holograms.animations: false`. Texts, colours, icons and your own templates are in `holograms/holograms-templates.yml` — every line can use `{anim:…}`, `{bar:…}`, `{if:…}` and `%placeholders%`; the file explains each of them.

<a id="personal-holograms"></a>
**Personal holograms**

`balance`, `daily`, `welcome` and any template with `personal: true` show each player their own numbers: one hologram, and everyone sees their own balance, streak and name. Any player placeholder works, PlaceholderAPI ones from other plugins too.

**1.4.5: any hologram can be personal** — `/ibholo set <name> personal on` (`off` — one for everyone, `default` — as in the template). Everyone sees it in their language (`{t:key}`) and with their own placeholders (`%player_name%`, `%statistic_deaths%`, kit cooldowns). With `icon PLAYER_HEAD` every player sees **their own head** with their skin above it. The icon keeps moving by `icon-motion` even with `animation: false`. Ready spawn-board texts in 10 languages: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc`.

<a id="hologram-buttons"></a>
**Clickable holograms and buttons**

Right click opens a menu: the `top` hologram opens the top, `lottery` — a ticket, `daily` — the reward. Any hologram: `/ibholo set <name> click <action>`; a separate button: `/ibholo create button <action>`. A top opens the top of the map it shows (the Anarchy top in the hub opens the Anarchy top). Exchange, goal, lottery, insurance and bounty clicks also send chat buttons that put the command into the chat line — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` — the player finishes it and presses Enter.

Actions: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty[:<region>]`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `moveitems`, `account`, `insurance`, `referral`, `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade`, `privats`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<player command>`, `console:<console command with %player%>`. The same actions open menus from other plugins' NPCs: `ibe open %player% <action>`.

> [!NOTE]
> Bedrock players (Geyser) may not be able to click holograms — put a [trader](#traders) next to it as a backup.

<p align="center"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="620"></a><br><sub>Hologram templates: personal balance, economy, event, exchange, goal, hall of fame, info board, lottery, mine, real estate, tops, treasury, welcome</sub></p>

<p align="center"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="620"></a><br><sub>Buttons: invite a friend, sell all, donation shop, insurance, send money, private blocks, bounties, history, shared accounts, bank</sub></p>

<a id="join-greeting"></a>
### Join greeting

On join (with AuthMe — after `/login`) the player sees their head drawn with blocks and next to it: money on every map, global currencies, bank, place in the top, an unpaid loan, the daily reward and **[Bank] [Daily] [History]** buttons. `/ibe welcome [player]` shows it without rejoining.

> [!NOTE]
> **Using CMI?** Keep one greeting. Ours: `Motd: none` in CMI's `config.yml` and `/cmi reload`. CMI's: `join-message.enabled: false` and put `%ibeco_balances%` into CMI's `welcomeMessage`.

<p align="center"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="560"></a><br><sub>Join greeting</sub></p>

**A head with the real skin on offline servers (1.4.5).** The greeting head uses the skin the player has on the server (CMI, SkinsRestorer and similar) — no more Steve. Skin plugins apply it 1–3 seconds after joining, so the greeting waits up to `join-message.head.wait-seconds` (5) seconds. No skin — the picture from `join-message.head.url`, then Steve.

<a id="public-top"></a>
### Public top page and notifications

- **Public top** — `http://<server-ip>:8156/` for players: all-time, weekly and daily tops, currency and map tabs, heads. No login, only names and amounts.
- **Notifications** — `+500$` above the hotbar and a sound when money comes in.
- **NPCs and buttons** — `ibe open %player% bank|top|shop|daily` as a console command from Citizens, FancyNpcs or DecentHolograms.
- **Heads on the top page (1.4.5)** — `public-top.head-source: skin` (default): faces from the players' skins on the server, served by the page itself (`/head/<uuid>.png`) and remembered in `heads.yml`, so offline players have faces too. `url` — only pictures from `head-url`, as before.

<a id="bedrock"></a>
### Bedrock menus

With Geyser + Floodgate, players on phones and consoles see every menu — bank, `/pay`, top, history, shops, `/realty`, privates, admin menu — as a form with buttons. Nothing to set up.

<a id="placeholders"></a>
### Placeholders

The full list is in the [README](../README.md#placeholders). Rules for all of them:

- Every money placeholder accepts `_formatted` or `_short`: `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<currency>` — `dollars`, `rubies`; `<map>` — `survival_group`, `survival` or a world; `<n>` — a place in the top.
- `%ibeco_balances%` — money on every map in one line: `Survival: $12,450 · Anarchy: $3,200`.
- `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` — Players online: total · every map in one line (without `no-income-maps`) · on one map.

<p align="center"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="420"></a><br><sub>Placeholders on a scoreboard</sub></p>

---

<a id="protection-and-admin"></a>
## 12. Protection and admin tools

<a id="alt-protection"></a>
### Alt protection and anomalies

- **Playtime gate** — a new player can give money away only after `pay.min-playtime-minutes` (60) of play. Alts can't collect starting money for a main account.
- **Same IP** — transfers, trades, loans and referrals between accounts from one IP notify admins (`mode: notify`) or are refused (`block`). Bypass: `ibeconomy.alts.bypass`.
- **Anomalies** — a player receiving more than the limit in 10 minutes triggers an alert; `freeze: true` freezes them until `/ibe unfreeze`.
- Everything is written to `admin-actions.log`.

<a id="undo-and-stats"></a>
### Undo and statistics

- `/history` (1.6.1): money that came in is green with +, money that left is red with −. The hopper at the bottom chooses what to show: transfers, bank, shops, jobs and rewards, games, admin, taxes. The same by command: `/history shop`.
- `/eco history <player>` shows `#id` on every line — click a line or `/eco undo <id>` to reverse it (a transfer goes back to the sender).
- `/eco stats 7` — money created and removed by type; the web panel has charts for a day, week, month and half a year.
- `/ibe players` — admin menu: players, balances, history, give and take with one click.

In the chat an operation takes one line: the date, the sum with a sign, the kind, with whom, the balance after. Point at it for everything else: the map, the note, the number. Under the list are Back, Next and what to show.

**Where did the money come from? `/eco audit` (1.6.2)**

`/eco history` shows one player, `/eco audit` shows everyone at once. It only shows, it changes nothing.

```
/eco audit                 # everything for the last day
/eco audit 7d admin        # everything admins gave and took in a week
/eco audit 24h >100000     # big sums only
/eco audit top 7d          # who received the most from the server
/eco history Steve shop 2  # one player; the kind and the page
```

<p align="center"><a href="images/gallery/1.6.2-audit.png"><img src="images/gallery/1.6.2-audit.png" alt="/eco audit: the latest operations of all players" width="640"></a><br><sub>/eco audit: the latest operations of all players</sub></p>

<p align="center"><a href="images/gallery/1.6.2-history.png"><img src="images/gallery/1.6.2-history.png" alt="/eco history in the chat and its filters: shops, transfers, bank, jobs, games, admin, taxes" width="800"></a><br><sub>/eco history in the chat and its filters: shops, transfers, bank, jobs, games, admin, taxes</sub></p>

  - The amount per click is `admin-menu.step` (100 by default): left click — give, right click — take, with Shift — ×10.
  - **Map** button (bottom right, 1.4.4): where dollars and other per-map money are given and taken. Left click — next map, right click — previous; the list in its description shows the chosen one. Balances in the menu are for that map.
  - The hub (`no-income-maps`) is never offered: if the player is in the hub, the first map with money is chosen. Rubies and other global currencies are the same on every map.
  - Example: the player is in the hub and needs 1000$ on Anarchy → `/ibe players` → his head → **Map** until "Anarchy" → Shift + left click on the dollars.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — click to undo · /ibe players</sub>
</p>

<a id="backups"></a>
### Backups

> [!TIP]
> [Full backup](#full-backup) (1.6.0): the whole database and all files in one archive.

Balances are saved to `backups/*.csv` every 24 hours (the last 7 are kept) and before every map wipe.

| Command | What it does |
|---|---|
| `/ibe backup` | make a backup now |
| `/ibe backups` | list of backups |
| `/ibe restore <file>` | restore — the current state is saved first; confirm with `/ibe confirm` |

A backup holds balances. Everything else (privates, mines, history) is in `data.db` — to roll back everything, stop the server and replace `data.db`.

<a id="update-check"></a>
### Update check

10 seconds after startup and then every hour the plugin looks for a new version (Spigot, then GitHub). Admins get a message with a **[Download]** button on join. `/ibe update` checks now. Nothing is installed automatically.

---

<a id="discord-and-web"></a>
## 13. Discord and web panel

**Discord webhook** — large transfers, admin actions, purchases, bounties and lottery winners go to a channel. Channel settings → Integrations → Webhooks → Copy URL → `discord.webhook-url`. No bot needed.

**Discord bot** (needs DiscordSRV) — `!balance`, `!balance <player>`, `!top`, `!top <currency> <map>`. Use a separate channel.

**Web panel** — `web-panel.enabled: true`, restart, the token is in `web-token.txt`, open `http://<server>:8765/`. Read-only: totals, top, player lookup, history, charts. For internet access put HTTPS in front or bind `127.0.0.1` with an SSH tunnel.

<p align="center"><a href="images/gallery/discord.png?v=1.1.3"><img src="images/gallery/discord.png?v=1.1.3" width="620"></a><br><sub>Discord webhook · !balance and !top through DiscordSRV</sub></p>

---

<a id="languages-and-api"></a>
## 14. Languages, commands, API

- **Languages:** `language: en | ru | uk | de | es | fr | pl | pt | tr | zh`. With `use-player-language: true` each player sees the language of their game client. Every text is in `lang/*.yml`.
- **Your commands:** every command can be renamed, turned off or given more aliases — the `commands` section, or `command` / `aliases` inside a feature's section. → [Command names](CONFIG.md#command-names)
- **For developers:**

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

Events: `IBTransactionEvent` (cancellable) and `IBBalanceChangeEvent`.

**[For developers: API](API.md)**


<a id="template-texts"></a>
### Template texts and `{t:…}` keys

The templates of holograms, traders and cases show texts through keys like `{t:ht-top-title}`. A key is a line from `lang/<language>.yml` in the server `language` (personal holograms — in the player's language), so switching the language translates everything at once. In the template files every key has a hint with its text: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Keys | Where |
|---|---|
| `ht-*` | holograms (`holograms/holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | trader names, subtitles and the "click" line (`shops/traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | case names, rarities, magic totems (`cases/cases-templates.yml`) |

- **Change it everywhere:** find the key in `plugins/IBEconomy/lang/<language>.yml`, edit the text, `/ibe reload`. Every hologram, trader and case with this key changes.
- **Change one place only:** write your own text instead of the key in the template, for example `name: "&e&lMiner Joe"`. Your own text stays the same in every language.
- Updates never overwrite your texts: the plugin only adds new keys that are missing.

---

<a id="traders"></a>
## 15. Traders (NPC)

Own traders, no Citizens or other plugin: a mob — a villager of any profession and biome, a wandering trader, a piglin... — stands still, turns to players, can't be hurt and has an animated name above it. A click opens its window. Bedrock players click them as usual.

Traders appear even where WorldGuard or another protection forbids mobs (`mob-spawning deny` in the hub). They can't be moved, pushed or hurt; if something shifts one, it goes back. Any mob can be a trader (`/ibtrader create <id> <mob>`, Tab shows the whole list: zombie, witch, pig, panda...), except bosses and armor stands. A trader doesn't burn in the sun (zombies, skeletons), doesn't turn into another mob (a zombie into a drowned, a piglin into a zombie, a villager into a witch) and doesn't teleport (endermen).

**The label above a trader** (1.4.1) is a hologram template — `trader` in `holograms/holograms-templates.yml`, it explains every setting. Change it and all traders change: lines, colours, animations, width, background, scale, the box, even personal lines with placeholders. Your own look for some traders: copy the `trader` block, rename it (`trader-vip`), `/ibe reload` and `/ibtrader set <id> label trader-vip` (`label default` — back, `label off` — the simple label). In lines: `{trader-name}`, `{trader-name-plain}`, `{trader-subtitle}`, `{trader-hint}`. The bottom hint: `/ibtrader set <id> hint off` — none, `hint <text>` — your own, `hint on` — by the mode. The template for all traders — `traders.label-template` in `shops/traders-settings.yml`.

```text
/ibtrader create miner ore-buyer       # an ore buyer, already with goods
/ibtrader set miner name &b&lMiner Joe  # own name
/ibtrader create shop1 VILLAGER        # an empty trader with no items — then additem / addcommand / addtrade / set
```

Presets (`/ibtrader presets`):

| Preset | What it does | Mode |
|---|---|---|
| `ore-buyer` · `farmer` · `fisher` · `hunter` | buys ore, harvest, fish, mob drops (with daily limits) | shop |
| `lumberjack` · `blacksmith` | buys and sells wood · sells tools and armour | shop |
| `builder` · `home-goods` (1.4.8) | sells building blocks · home goods (furniture, light, workstations); buys them back at `/sell` prices | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | opens the bank, exchange, `/realty`, private blocks, lottery | action |
| `croupier` | opens the [casino](#casino) menu (or one game: `action casino:<game>`) | action |
| `coin-merchant` | items for [coins](#banknotes) in the villager window | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | opens the [auction](#auction), [mail](#mail), [quests](#quests), [season pass](#season-pass), [event list](#economy-events); with a map: `/ibtrader set <id> action auction:anarchy` | action |
| `store-seller` (1.6.0) | opens the map's shop (`/shop`); the name shows the map: "Shop · Anarchy" | action |
| `shop-clerk` · Shop `store-seller` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | opens the donation shop, a case (`case:common` — change to yours), `/sell`, bounties, insurance, the daily reward | action |

**A preset without an NPC** — from a menu button, a hologram or your own NPC (1.4.8: builder and home goods):

```text
[action] trader:builder                        # a custom menu button
/ibholo set shopsign click trader:home-goods   # a hologram
/ibtrader create build builder                 # a builder NPC
```

With a map at the end the clerk opens that map's menu right away: `/ibtrader create auk auctioneer anarchy` (also quest-giver, pass-keeper, shop-clerk, case-keeper, croupier).

<a id="trader-shop"></a>
### Shop — buys and sells for money

Hold an item and type `/ibtrader additem <id> <buy price> <buy-back price> [amount] [stock]` (`0` — not sold / not bought; the item is saved whole, with name and enchantments). `/ibtrader addcommand <id> <price> <command>` sells a command — a rank, a kit; the icon is the item in your hand.

- Left click buys a lot, Shift — 8 at once; right click sells, Shift — everything. The button at the bottom switches buying / selling (handy on Bedrock).
- A buyer (`ore-buyer`, `hunter`...) only buys: the player right-clicks their own ore or loot; a left click on such an item tells them so.
- The money is the money of the map the trader stands on. Purchases go to the treasury (`buy-to-treasury`); buy-backs are new money or paid by the treasury (`sell-from-treasury`).
- Per offer in `shops/traders.yml`: `stock` and `restock-minutes`, `daily-limit` per player, `permission`, a floating buy-back price (`price-drop-percent` for every `price-drop-step` sold, not below `price-min-percent`, recovers every hour).
- **1.4.5:** the buy price grows when players buy a lot: `price-rise-percent` for every `price-rise-step` bought, up to `price-max-percent` (200 % by default), recovering every hour. `traders.floating-prices: false` — all trader prices are fixed.
- **1.4.8: one economy.** Buyers pay 1.3 × the `/sell` price from `shops/prices.yml`; a sale to players is never below `/sell` × 2. On update to 1.4.8 every preset and every placed trader is recalculated once (old files: `*.before-1.4.8`).
- **1.4.8: one shop, many doors.** An NPC placed from a preset doesn't copy the offers — it links to the preset. Every NPC, menu button and hologram of that preset opens the same shop: the same offers and prices, one daily limit, one stock. The shop works even before any NPC is placed; editing the goods of any of its NPCs edits it for all (saved to `shops/traders-templates.yml`). NPCs placed earlier with the same goods are linked by themselves on update (old file: `traders.yml.before-shops`).
- **From a menu — for everyone (1.5.4).** Any player opens a trader with a menu button (`trader:ore-buyer`) without walking to the NPC. Want it only for privileges — write a permission in `shops/traders-settings.yml`, `traders.remote-permission: "ibeconomy.trader.remote"` (one shop: `ibeconomy.trader.remote.ore-buyer`), and give it to the group. Left click buys, right click sells.
- **1.4.8: the Traders menu** — `menus/traders.yml` (`/ibmenus open traders`, a button in `/menu`): every trader of the server in one menu. A trader opened from a menu has a **Back** button; in `/ibmenu` the Traders button replaced Top prizes (they stay in `/top`).

**Example: one ore buyer everywhere.** Every line below opens the same shop — offers, prices and daily limits are shared. An NPC with a player skin (Citizens, FancyNpcs…) runs the console command on click; NPCs and holograms need no permission. Money is paid in the currency of the map where the player trades.

```text
/ibtrader create miner ore-buyer                          # NPC (mob) at spawn
/ibtrader create miner2 ore-buyer                         # one more on another map — the same shop
/ibholo set shopsign click trader:ore-buyer               # hologram
[action] trader:ore-buyer                                 # custom menu button
/npc command add ibeconomy open <p> trader:ore-buyer     # Citizens NPC with a player skin
```

**1.4.8 resets the stock menus once.** `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml` and `shops/traders.yml` become the 1.4.8 defaults, and the `/ibmenu` buttons (`menu.buttons`, `menu.admin.buttons` in `config.yml`) too. Old files: `menus/before-1.4.8/` and `config.yml.before-1.4.8`. Your own menus with other names are not touched; after the update you can edit everything again.

**Example: an NPC with its own goods (not a shared shop).** Create the trader **without a preset** — `villager`, `zombie`, `piglin` or any other mob. Its goods are stored in `shops/traders.yml` and belong to this NPC only. Hold the item in your hand and add it; keep the buy-back price no higher than `/sell` × 1.3, so the economy stays fair. Daily limits, stock refill and floating prices are set per good in `shops/traders.yml`.

```text
/ibtrader create gems villager                 # stand where the NPC should be: a villager WITHOUT a preset = its own shop
/ibtrader set gems name &d&l▸ GEMS ◂
/ibtrader set gems profession CLERIC
/ibtrader set gems look off
# hold a diamond:
/ibtrader additem gems 120 0 1                 # sells 1 diamond for 120, buys nothing (0)
# hold iron ingots:
/ibtrader additem gems 200 83 16 64            # sells 16 for 200, buys 16 back for 83, stock 64
# hold any icon (a paper, a name tag…):
/ibtrader addcommand gems 5000 lp user %player% parent add vip   # sells a VIP rank for 5000
/ibtrader info gems                            # numbered list of its goods
/ibtrader removeitem gems 2                    # remove good #2
```

<a id="trader-merchant"></a>
### Villager window — item for item

Hold what the player gets and type `/ibtrader addtrade <id> <cost> [cost2] [limit]`. A cost is `DIAMOND:2`, `EMERALD:5` or IB Economy coins `coin:10x5` — 5 coins of 10 of the trader's map. **Coins work only on the trader's own map** (1.4.1): a coin merchant takes the coins of the map (map group) where it stands, so no map is needed in `/ibtrader create`. On `no-income-maps` (the hub) and with `coins.enabled: false` the coin trades don't open, the player sees on which maps the merchant works; the admin gets a warning when placing it there. Place coin merchants on the maps. Coins given to a merchant are taken off the count of issued coins, so the dupe guard stays exact.

<a id="trader-clerks"></a>
### Clerks — open a menu

`/ibtrader set <id> action bank` — a click opens the bank (any [action](#hologram-buttons)): a banker, a money changer, a realtor, a lottery seller.


```text
/ibtrader create casedonate villager                # an NPC that opens the donation case
/ibtrader set casedonate action case:donate
```

### Look and management

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7A line under the name
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [player]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

A hologram or button can open a trader: `/ibholo set <name> click trader:<id>`. Placed traders are saved in `shops/traders.yml`, presets in `shops/traders-templates.yml`, stock in `traders-state.yml`. → [Settings](CONFIG.md#traders) · [Template texts](#template-texts)

<p align="center"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="620"></a><br><sub>Traders from the presets: shops, clerks, coin merchant — names in the player's language</sub></p>

---

<a id="cases"></a>
## 16. Cases and totems

Own cases, no CrateReloaded or other plugin. Look at any block — a chest, an ender chest, a shulker, a barrel — and turn it into a case. Its name and price appear above it and particles circle around it. A right click opens a menu with **every prize and its chance**, and buttons "open with a key", "open for money", "open for free".

```text
/ibcase create spawn1 donate          # the block you look at becomes a donation case
/ibcase create spawn2 common          # templates: daily, common, rare, donate, legendary (/ibcase templates)
/ibcase givekey Steve donate 3        # 3 virtual keys; add item — keys as items
/ibcase delete spawn1   ·   list   ·   additem <template> <rarity> <weight>   ·   givetotem <player> <totem> [days]
```

| Template | Opened | Inside |
|---|---|---|
| `daily` | free once a day | food, money, ore, sometimes a key |
| `common` · `rare` | key or game money | ore, money, totem of undying, Vip for 1–3 days, a donation key |
| `donate` | key or rubies | Vip, Vip+, Premium, Deluxe for 3–7 days, magic totems, rubies back |
| `legendary` | key or rubies | Premium, Deluxe, Legend, Ultra; Legend forever with a small chance |

<p align="center"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="820"></a><br><sub>Five built-in cases: the text above, particles around — each case its own</sub></p>

**Which map.** The price and money prizes of a case go to the map where the case stands. A case in the hub can pay to another map: `/ibcase create spawn1 donate virus` — opened in the hub, it takes the price and pays money on «Virus». `cases.disabled-maps: [hub]` — cases don't work for those maps: an old case in the hub without a map tells players so, and an admin sees how to place it again (`/ibcase delete spawn1`, then `/ibcase create spawn1 donate virus`). `/ibcase list` shows each case's map. A button or NPC opens a case for a map too: `/ibholo create donatebtn button case:donate:virus`, `/ibtrader set <id> action case:donate:virus` (Tab suggests the maps). Items, totems, xp and commands from such a case wait until the player enters that map (map inventories are separate); money goes there at once.

<a id="case-animations"></a>
### Animations

`cases/cases-settings.yml` holds the **default** for all cases: `cases.animation` on a block, `cases.menu-animation` without a block (hologram, NPC, `/ibe open`). Each case can have **its own** `animation:` in `cases/cases-templates.yml` — then that one is used, and the other cases keep the default. The built-in cases: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Opened without a block, `roulette`, `wheel`, `blind` and `quad` work there too; `circle`, `spin` and `beam` become `menu-animation`. Epic and legendary prizes get a firework and an announcement in chat and Discord.

| Animation | What players see |
|---|---|
| `circle` (default) | prizes orbit above the block and vanish one by one; the dropped one rises to the middle |
| `spin` | the item above the block changes fast, slows down and stops on the prize |
| `beam` | a column of light rises from the case, the prize flies up with a burst |
| `quad` | 4 chests appear around the case and open one after another; the prize is in the one nearest to the player. Opened without a block — around the player |
| `roulette` | a roulette menu like CS:GO (default for `menu-animation`) |
| `wheel` | prizes stand in a ring in the menu, a light runs around and stops on the prize |
| `blind` | 7 closed cards — the player picks one (opens by itself after 20 seconds) |

During an animation on a block the lid of a chest, ender chest, shulker or barrel opens and closes again.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Case menus, the wheel, pick-a-card, the opening on a block, item keys in the shop and /ibcase keys</sub></p>

<a id="case-look"></a>
### How a case looks

Every setting below is in the `cases` section of `config.yml` (the default for all cases) and can be set for one case in `cases/cases-templates.yml`. A line in the case wins; no line — the default from `config.yml`. The two files never override each other in any other way.

| Setting | Values |
|---|---|
| `effect` | particles around the case: `helix` (spiral) · `ring` · `vortex` · `beacon` (column) · `sparkle` · `flame` · `none`. Default `ring`; the built-in cases: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | particle colour `"#RRGGBB"`; empty — the effect's own colour |
| `above` | what floats above the case: `none` (only the text, default) · `key` (the case key) · `preview` (prizes in turn) |
| `hologram` | the text above the case: `true` (default) / `false` |
| `animation` | the opening animation, see the table above |

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  legendary:
    animation: quad
    effect: beacon
    effect-color: "#FFC93C"
    above: none
    hologram: true
```

**The label above a case.** Every new case is placed with its label. To remove it from one: Shift + right click on the case → the label button. To remove it from all cases of a kind: `/ibe editor` → "Cases" → the kind → the sign at the bottom right, Shift + click.

<a id="case-buttons"></a>
### A case as a hologram button or an NPC

A case doesn't need a block: a hologram button, a trader or another plugin's NPC can open its menu. Make one for game money and one for rubies — they are just two templates:

```text
/ibholo create case-dollars button case:common      # a button for the case for dollars
/ibholo create case-donate button case:donate       # a button for the donation case
/ibtrader create casedollars villager               # an NPC that opens the case for dollars
/ibtrader set casedollars action case:common
/ibtrader create casedonate villager                # an NPC that opens the donation case
/ibtrader set casedonate action case:donate
/ibe open <player> case:donate                      # for NPCs of other plugins (Citizens, ZNPCs…)
```

The button and the NPC show the name of their case ("Common case", "Donation case") in the server language; `/ibholo set <name> title …` or `/ibtrader set <id> name …` sets your own. Game money is taken from the map the player stands on.

<a id="case-editing"></a>
### Editing cases

- Everything inside a case is in `cases/cases-templates.yml`, section `cases`: `price` and `currency` (`dollars` or `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` and the `rewards` list. After editing — `/ibe reload`.
- A new case — copy a template under a new name (`vip-case:`), change it and place it: `/ibcase create spawn3 vip-case`.
- Add an item from your hand with its name and enchantments: `/ibcase additem <template> <rarity> <weight>`; the bigger the weight, the more often it drops — players see the percents in the menu.
- Placed cases are in `cases/cases.yml` (world, block, template); `/ibcase delete <id>` removes a case, the block stays an ordinary block.

<a id="case-own"></a>
### Your own case

1. Copy any template in `cases/cases-templates.yml` (section `cases`) under a new id, for example `vip-case:`. The id is what you type in commands and placeholders; `name` is what players see.
2. Set `name`, `icon`, how it opens (`key`, `price` + `currency`, `free-every-hours`) and, if you like, its own `animation`, `effect`, `above`. Then `/ibe reload`.
3. Look at **any block** within 6 blocks — a chest, a shulker, a barrel, a beacon, a statue block — and type `/ibcase create vipspawn vip-case`.
4. Take **any item** in your hand — enchanted, renamed, with lore, upgraded — and type `/ibcase additem vip-case epic 5`. The item is saved whole; repeat for every prize. Money, ranks, keys, totems and commands are written into `rewards` by hand. Or with a command: `/ibcase addprize`, see [the example](#case-maps).
5. Keys: `/ibcase givekey <player> vip-case 1 item`, in the shop — `ibcase givekey %player% vip-case 1 item`. Placeholders use the same id: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Or build the whole case in game, without opening the file — everything is saved to `cases/cases-templates.yml` at once, no reload needed:

```text
/ibcase template create vip-case                                                               # an empty case
/ibcase template create vip-case donate                                                        # a copy of donate
/ibcase template set vip-case name &d&lVIP case                                                # what players see
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # icon, price, key, animation, particles...
/ibcase template set vip-case animation default                                                # back to the value from cases/cases-settings.yml
/ibcase template info vip-case                                                                 # settings and numbered prizes
/ibcase template removeitem vip-case 3                                                         # remove prize #3 (admins also see numbers in the case menu)
/ibcase template delete vip-case                                                               # delete (only when it stands on no block)
```

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  vip-case:                      # id: letters, digits, - and _
    name: "&d&lVIP case"
    icon: AMETHYST_CLUSTER
    key: true
    price: 0
    animation: wheel
    effect: helix
    effect-color: "#FF55FF"
    rewards:
      - {rarity: rare, weight: 20, item: "DIAMOND:5"}
```

The names `items` and `total` belong to the placeholders: the command refuses them, and a case with such a name written into the file by hand is renamed to `items1` / `total1` on start (placed cases follow it). A case can stand on several blocks: `/ibcase create vipspawn2 vip-case`. An empty case can't be opened until it has prizes.

<a id="case-maps"></a>
### One case, its own prizes on every map (1.5.0)

The case and its key are the same everywhere, but every map can have its own prizes. A player buys one donation key and decides where to open it: on Survival it gives one thing, on Anarchy another. No second template is needed. Only admins with `ibeconomy.case.admin` can do this (operators by default).

**Copy and try.** First on Survival:

```text
/ibcase template map donate here empty               # go to Survival and give it its own list, empty for now
/ibcase addprize donate common 40 money 5000         # money of the map
/ibcase addprize donate common 25 item DIAMOND:16    # an item
/ibcase addprize donate rare 15 money 50 rubies      # rubies
/ibcase addprize donate rare 10 rank vip 7d          # a rank for 7 days
/ibcase addprize donate epic 6 totem keeper 7        # a magic totem for 7 days
/ibcase addprize donate epic 3 key legendary 1       # a key to another case
/ibcase create survival1 donate                      # look at a chest: it becomes the case (skip if it already stands)
```

Then on Anarchy:

```text
/ibcase template map donate here empty               # go to Anarchy — the same case, other prizes
/ibcase addprize donate common 40 money 2000
/ibcase addprize donate common 25 item GOLDEN_APPLE:8
/ibcase addprize donate rare 15 xp 30                # XP levels
/ibcase addprize donate rare 10 item TOTEM_OF_UNDYING
/ibcase addprize donate epic 6 item NETHERITE_INGOT:2
/ibcase addprize donate epic 3 money 100 rubies
/ibcase addprize donate legendary 1 command give %player% elytra 1 | &dElytra # a console command, after | is the name in the menu
/ibcase create anarchy1 donate
```

Check:

```text
/ibcase givekey Steve donate 2                       # give yourself two keys and open both chests
```

- Once a map has its own list, the commands change the list of **the map you stand on**. To name the map: add `@anarchy`, `@here` (this map) or `@all` (the common prizes) at the end. This way you can set everything up from the hub.
- `/ibcase template map donate here copy` — start not from an empty list but from a copy of the common prizes; `reset` — drop the map's list, back to the common ones.
- `/ibcase template info donate` — numbered prizes of this map; `/ibcase template removeitem donate 3` — remove prize 3; `/ibcase additem donate epic 5` — add the item from your hand with its name and enchantments.
- Maps without their own list (and maps whose list is still empty) use the common prizes from `rewards`.
- The price, key, look, guarantee and daily limit are shared by all maps. A case in the hub placed for a map (`/ibcase create hub1 donate anarchy`) gives the prizes of that map, items arrive when the player enters it.
- Changes work at once, no reload is needed.

**The same in the file** `cases/cases-templates.yml`. The commands write exactly this, and you can edit it by hand, then `/ibe reload`:

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  donate:
    maps:
      survival:
        rewards:
          - {rarity: common, weight: 40, money: 5000, currency: dollars}
          - {rarity: rare, weight: 15, money: 50, currency: rubies}
          - {rarity: rare, weight: 10, rank: vip, time: 7d}
      anarchy:
        rewards:
          - {rarity: common, weight: 25, item: "GOLDEN_APPLE:8"}
          - {rarity: epic, weight: 6, item: "NETHERITE_INGOT:2"}
    rewards:             # for maps that are not in maps
      - {rarity: common, weight: 25, money: 25, currency: rubies}
```

On the update every case gets the line `maps: {}` once. Empty means the common prizes everywhere, exactly as before; your prizes and prices don't change, the old file is kept as `cases-templates.yml.before-1.5.0`.

<a id="case-prize-types"></a>
### What you can put in a case

Any case — for dollars or for rubies — can hold any of these. One line in `rewards` is one prize; `weight` is its chance, `rarity` its colour and announcement:

```yaml
rewards:
  - {rarity: common, weight: 30, item: "DIAMOND:3"}                # an item (or add it from your hand: /ibcase additem)
  - {rarity: common, weight: 25, money: 1000, currency: dollars}   # money of any currency
  - {rarity: rare, weight: 10, rank: vip, time: 7d}                # a rank for 7 days (no time — forever)
  - {rarity: epic, weight: 5, key: donate, amount: 1}              # a key to another case
  - {rarity: epic, weight: 5, totem: luck, days: 3}                # a magic totem for 3 days
  - {rarity: rare, weight: 8, xp: 15}                              # XP levels
  - {rarity: legendary, weight: 1, name: "&bFly 3d", icon: FEATHER, commands: ["lp user %player% permission settemp essentials.fly true 3d"]}
    # any console commands with your own name and icon
  - {rarity: epic, weight: 3, rank: vip, time: 3d, money: 1000, currency: dollars}
    # several things in one prize
```

Your own magic totems go to the `totems` section (`effects`, `sell-bonus`, `keep-inventory`, `days`), your own ranks — to `ranks` (`weight`, `give`, `give-forever`).

<a id="case-keys"></a>
### Keys

- **Virtual** keys live in the database: they can't be lost or stolen. **Item** keys can be given, sold and kept in a chest; they can't be placed or faked.
- `/ibcase keys` — your keys, `/ibcase history` — your last prizes. A right click on a case with its key in hand opens it at once.
- **The donation shop sells item keys** to every case with a key: `ibcase givekey %player% <template> 1 item` in `shops/shop.yml`. The key and shop texts follow the player's language (`{key:donate}`, `{t:shop-price}`). Without `item` the command gives a virtual key — handy for admins, top rewards, promo codes and the website top-up.
- A key won from a case is **virtual**: the chat says "virtual key" and tells where to find it (`/ibcase keys`, the case menu).
- A button, hologram or NPC can open a case menu: `/ibholo set <name> click case:donate`, `/ibe open <player> case:donate`.

<a id="case-prizes"></a>
### Prizes, ranks and fairness

- A prize can be an item (saved from your hand with name and enchantments), money of any currency, a rank for a while (`{rank: vip, time: 7d}`), a key to another case, a magic totem, XP levels or any commands.
- Ranks are LuckPerms groups in `cases/cases-templates.yml` (`ranks`): Vip, Vip+, Premium, Deluxe, Legend, Ultra with weights 30–55. Rename them and add your own; a timed rank uses `parent addtemp ... accumulate`, so it extends one the player already has.
- If a rank **lower** than the player's own drops, the prize is re-rolled (`lower-rank: reroll`, default). With `lower-rank: compensate` the player gets back what was spent — the key or the money — and can open again.
- Since 1.3.6 the same goes for a rank the player **already has**: it never drops twice. In the case menu such a rank shows "✔ You already have it" (or "✔ You have a higher rank") and "Another prize drops instead" (with `compensate` — "the key or money comes back").
- Guarantee (`pity`): after N opens in a row without an epic prize the next one is epic or better. `daily-limit` — opens per day, `free-every-hours` — a free open.
- A prize is saved before the animation: if the player leaves or the server stops, it is given on the next join.

<a id="totems"></a>
### Totems

The plain **totem of undying** is an ordinary prize. **Magic totems** work while held in the off hand and vanish after their days run out (`totems` in `cases/cases-templates.yml`):

| Totem | Effect |
|---|---|
| `luck` | Luck and **+20% money** for `/sell` |
| `miner` | Haste II |
| `night` | Night vision |
| `speed` | Speed II and Jump boost |
| `keeper` | anywhere in the inventory: on death items and XP stay, the totem breaks |

Totems can't be thrown or placed. Give one by hand: `/ibcase givetotem <player> luck 3`.

Placed cases are saved in `cases/cases.yml`, what is inside and the prices — in `cases/cases-templates.yml`. → [Settings](CONFIG.md#cases) · [Template texts](#template-texts)

---

<a id="casino"></a>
## 17. Casino

Nine games in one menu: `/casino` opens a window with a nice icon for every game — a click opens the game. The casino is **on by default** (`casino.enabled: true`): it is gambling, so turn it off (`false`) where your rules don't allow it. Every game can be turned off on its own, gets its own command, aliases, currency, bet limits and quick bet buttons.

<a id="casino-games"></a>
### The games

| Game | Command | Against | How it works |
|---|---|---|---|
| **Coin flip** | `/coinflip` (`/cf`) | players | A board of open bets: `/cf 1000 heads` puts a bet on the board, anyone can take it in `/cf`. A direct challenge: `/cf <player> <amount>`, the other one gets clickable **[Accept] [Decline]**. 50/50, the coin spins in a menu. |
| **Jackpot** | `/jackpot` (`/jp`) | players | Everyone puts money into one pot on their map. When the second player joins, a timer starts (`duration-seconds`, 60). Your chance = your share of the pot: 750 of 1000 — 75%. A wheel of heads picks the winner. |
| **Rock-paper-scissors** | `/rps <player> <amount>` | players | A challenge → accept → both pick in a menu (`pick-seconds`, a random pick if time runs out). A tie returns both bets. |
| **Crash** | `/crash` | server | Bets for `betting-seconds` (10), then the multiplier grows ×1.00, ×1.20, ×2.50… Cash out with the button or `/crash cashout` before it crashes. `/crash 1000 2` — an automatic cash-out at ×2. |
| **Roulette** | `/roulette` | server | A spin every `round-seconds` (30). 15 cells: 7 red ×2, 7 black ×2, 1 green ×14. Bet in the menu or `/roulette red 500`. |
| **Mines** | `/mines` | server | A 5×5 field, 1–24 mines (`/mines 500 5`). Every safe cell raises the multiplier; cash out at any moment. A mine — the bet is lost. Closing the menu cashes out. |
| **Tower** | `/tower` | server | 5 floors; on each floor one tile is a trap. Easy — 4 tiles, medium — 3, hard — 2 (top ×32 before the edge). Cash out after any floor. |
| **Slots** | a click on a slot machine | server | Three reels, three of a kind or a pair pays (the pay table is in the menu). Machines stand on blocks: look at a block, `/slots create <id>`. |
| **Blackjack** | `/blackjack` (`/bj`) | server | Hit, stand, double. The dealer draws to 17. A win pays ×2, blackjack — 3:2, a tie returns the bet. |

Every command without arguments opens the game's menu with quick bet buttons (`quick-bets`) and a «Your own amount…» button — the amount is typed in chat.

<a id="casino-limits"></a>
### Limits, tax and fairness

- **Which map.** Bets and wins go to the map where the player stands. A hologram, button, NPC or slot machine with a map plays for that map even in the hub: `/ibholo create casino virus`, `/ibholo create jackpot virus`, a button or NPC action `casino:crash:virus`, `/slots create lucky1 virus`, `/casino crash virus`. The casino menu shows the map. `casino.disabled-maps: [hub]` closes the casino for the listed maps.
- **Plays per day.** Every game against the server has `daily-plays: 10` — 10 rounds a day per player. `0` — no limit. Games between players have `0` by default. `ibeconomy.casino.unlimited` removes the limit for a player or a group.
- **Daily loss limit.** `casino.daily-loss-limit` — how much one player may lose a day in all games together. `0` (default) — off.
- **Tax.** In player games the winner gets the pot minus `fee-percent` (5%); the fee goes to the [treasury](#treasury) (`treasury.collect.coinflip` for the coin flip, `treasury.collect.casino` for the jackpot and RPS).
- **The server's edge.** `house-edge` (10%) in crash, mines and tower; roulette pays by `payout-red|black|green`; the slot table returns ≈ 94.8% over time (the number is shown in the slot menu). Change the symbols and payouts in `casino.slots.symbols`.
- **Currencies.** Only the primary currency by default. Rubies and other extra currencies work only with `casino.allow-extra-currencies: true` and the currency set in the game's `currency`.
- **Alts.** `block-alts: true` — you can't play against your own second account (same IP).
- **Big wins.** A win bigger than `broadcast-win` (10 000) is announced in chat.
- **Safety.** A bet is taken before the round, a win is paid at once. If the server stops in the middle of a round, the bet is returned on the next join. Money from the casino is written to the history as `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND` (players) and `HOUSE_BET`, `HOUSE_WIN` (server).

<a id="casino-slots"></a>
### Slot machines

1. Put any block where a machine should stand — a dispenser, a note block, a decorated pot.
2. Look at it and type `/slots create lucky1`. Players click it with the right mouse button and play.
3. `/slots list` — all machines, `/slots delete lucky1` — remove one. A machine can't be broken while it exists. Machines are saved in `casino-slots.yml`.

`play-by-command: true` lets players open slots with `/slots` anywhere.

<a id="casino-holograms"></a>
### Holograms, buttons and NPCs

| Template | Shows | Example |
|---|---|---|
| `casino` | top 3 casino winners: without a map — all maps, with a map — that map (`/ibholo create casino virus`); click — the casino menu | `/ibholo create casino` |
| `coinflip` | open bets and the biggest one; click — the board | `/ibholo create coinflip` |
| `jackpot` | the pot, players and timer of a map, the last winner; click — join | `/ibholo create jackpot anarchy` |
| `crash` | the multiplier right now and the last results; click — play | `/ibholo create crash survival` |
| `roulette` | time to the spin and the last colors; click — bet | `/ibholo create roulette survival` |

- **A button to any game:** `/ibholo create crashbtn button casino:crash` — the title becomes the game's name in the player's language. `casino` without a game — the whole menu.
- **An NPC croupier:** `/ibtrader create dealer croupier` — the `croupier` preset opens the casino menu. For one game: `/ibtrader set dealer action casino:blackjack` — the croupier then takes the game's name in the player's language (unless you gave it your own name).
- **Other plugins** (Citizens, FancyNpcs, menus): `/ibe open %player% casino:roulette`.

<a id="casino-commands"></a>
### Commands, permissions, placeholders

| Command | What it does |
|---|---|
| `/casino` · `/casino <game>` | The casino menu · open a game |
| `/casino stats [player]` | Played, won, lost, wagered, profit in every game |
| `/coinflip [<amount> [heads\|tails]] \| <player> <amount> [side] \| accept\|deny <player> \| cancel \| toggle \| stats` | Coin flip; `cancel` — take your bets back, `toggle` — refuse challenges |
| `/jackpot [amount]` · `/rps <player> <amount>` · `accept\|deny <player>` | Jackpot, rock-paper-scissors |
| `/crash [amount [auto]] \| cashout` · `/roulette [<red\|black\|green> <amount>]` | Crash, roulette |
| `/mines [amount [mines]]` · `/tower [amount [easy\|medium\|hard]]` · `/blackjack [amount]` | Mines, tower, blackjack |
| `/slots create <id> [map]` · `delete <id>` · `list` | Slot machines (admin) |

Permissions: `ibeconomy.casino` — the menu; `ibeconomy.casino.<game>` — one game (all `true` by default; the old `ibeconomy.coinflip` also works for the coin flip); `ibeconomy.casino.admin` (op) — `/slots create|delete`; `ibeconomy.casino.unlimited` (nobody) — no daily play limit.

Placeholders (`<game>`: `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`):

| Placeholder | Value |
|---|---|
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` | All games: rounds, wins, losses, % of wins |
| `%ibeco_casino_wagered%` · `%ibeco_casino_profit%` | All games: money bet, profit (can be negative) |
| `%ibeco_casino_<game>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | The same for one game |
| `%ibeco_casino_<game>_plays_left%` | Plays left today (`∞` — no limit) |
| `%ibeco_casino_loss_left%` | How much more can be lost today (`∞` — no limit) |
| `%ibeco_casino_top_<game\|all>_<n>_name%` · `_value` | Top by profit, place `n` |
| `%ibeco_casino_top_map_<map\|all>_<n>_name%` · `_value` | Top of one map by profit (all games together); `all` — every map |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Open bets on the board, the biggest one |
| `%ibeco_jackpot_pot[_<map>]%` · `_players` · `_left` · `_chance` | The jackpot of a map (or your map): pot, players, seconds, your chance % |
| `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | The last winner and pot |
| `%ibeco_crash_multiplier[_<map>]%` · `_state` · `_players` · `_left` | Crash: multiplier, state, players, seconds to start |
| `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: last results, the last crash point |
| `%ibeco_roulette_left[_<map>]%` · `_players` | Roulette: seconds to the spin, players |
| `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Roulette: last numbers, the last number and color |

Money placeholders accept `_formatted` and `_short`. → [Settings](CONFIG.md#casino)

> [!NOTE]
> **Moving from 1.3.2.** The old `coinflip:` section is moved into `casino.coinflip` on the first start (command, currency, limits, fee, aliases). If the coin flip was on, the casino is turned on with only the coin flip; turn the other games on yourself.

<a id="auction"></a>
## 18. Auction and mail

`/ah` (also `/auction`) — the players' market, like GlobalMarketPlus, but **every map has its own auction**: lots of Anarchy are sold for Anarchy money and only on Anarchy, the tax goes to that map's [treasury](#treasury). In the hub (`auction.disabled-maps: [hub]`) the auction doesn't open — the player sees on which maps it works.

<p align="center"><a href="images/gallery/1.4.0-auction.png"><img src="images/gallery/1.4.0-auction.png" width="720"></a><br><sub>The auction of a map: categories, sorting, my lots, mail</sub></p>

<a id="auction-selling"></a>
### Selling

Take the item in your hand and type:

| Command | What happens |
|---|---|
| `/ah sell 500` | The item is listed for 500 of the first currency of `currencies` (dollars) for `duration-hours` (48). |
| `/ah sell 500 32` | Only 32 of the stack in your hand. |
| `/dmarket sell 40` · `/dmarket sell 40 16` | [List the item in hand for rubies](#donation-market) |
| `/ah bid 1000` | An auction with bids: the start price is 1000, it runs `bid-duration-hours` (24). |

- **The price** must be between `price-limits.<currency>.min` and `max` (`0` — no limit).
- **The listing fee** `listing-fee-percent` (0 by default) is paid when listing and when changing the price; it goes to the treasury.
- **The tax** is taken from the money the seller gets, by the [rank ladder](#auction-ranks).
- **Forbidden items** — `blacklist` (bedrock, barriers, command blocks, spawners and so on). They can't be sent by mail either.
- **Big lots in chat:** `announce: true` and `announce-from: 1000` — a lot of 1000 and more is announced on its map.

<a id="auction-buying"></a>
### Buying and bids

`/ah` opens the market of the map where you stand. The lots are in the middle of the menu, the buttons are around them:

| Where | Button | What it does |
|---|---|---|
| top left | book | How it works, your tax and lot limit |
| top middle | category · sorting · search | Category: all, blocks, tools, weapons, armor, food, potions, enchanted, other (click — next, right click — back). Sorting: newest, cheapest, most expensive, ending soon. Search — type a part of the name in chat; right click — reset. |
| top right | barrier | Close |
| bottom | arrows | Pages; Shift+click — the first or last page |
| bottom | your head | My lots |
| bottom middle | paper | Page and number of lots; click — refresh |
| bottom | minecart | Mail (a chest minecart and a green frame when something is waiting) |

- **A fixed price:** click the lot → confirm → the money is taken, the item goes to your inventory (if it is full — to the mail). The seller gets the money at once, minus the tax, even offline.
- **Bids:** click a lot with bids — the menu offers the next bid (`bid-step-percent`, 5% more); right click — type your own bid in chat. The money of the bid is held; when someone outbids you it comes back at once with a message.
- **Anti-snipe:** a bid in the last `anti-snipe-seconds` (60) extends the auction by that time.
- **The end of an auction:** the winner gets the item in the mail of that map, the seller gets the money minus the tax. Nobody bid — the item returns to the seller's mail.
- `/ah player <name>` — one player's lots, `/ah search <text>` — search by name.

<a id="auction-my"></a>
### My lots

`/ah my` (or the head button) — all your lots on all maps. Click — remove the lot (the item goes to the mail), Shift+click — a new price (fixed price only). A lot with bids can't be removed or repriced.

<a id="auction-ranks"></a>
### Limits and tax by rank

`limits` (how many lots at once) and `tax` (%) are ladders of permissions. Any permissions and groups work, not only the stock ones: a player with several gets the **biggest** limit and the **smallest** tax; `default` is for everyone else.

```yaml
# plugins/IBEconomy/shops/auction.yml
auction:
  limits:
    default: 5
    "group.vip": 7
    "group.vipplus": 9
    "group.premium": 11
    "group.deluxe": 13
    "group.legend": 16
    "group.ultra": 20
    "group.mycustom": 30     # your own group
  tax:
    default: 5
    "group.vip": 4
    "group.legend": 2
    "group.ultra": 1
```

Keys with a dot must be in quotes. `group.<name>` is the LuckPerms group permission; any other permission works too (`"myserver.trader": 10`).

<a id="mail"></a>
### Mail and parcels

`/ibmail` (also `/mail`, `/parcels`) — the mailbox. Bought items that didn't fit, removed and expired lots, won auctions and parcels come here. Every item belongs to a map: it can be taken only on that map (in the hub you see where it waits). Click — take, the hopper — take all, a note — right click throws it away. On join the player sees how many items wait.

`/ibmail send <player> [note]` — send the item in your hand to a player (also offline) on the map where you stand. `parcels: false` turns parcels off.

<a id="auction-admin"></a>
### Admin, holograms and NPCs

| Command | What it does |
|---|---|
| `/ah admin list [player]` | Lots (with numbers) |
| `/ah admin remove <id>` | Remove a lot, the item goes back to the seller's mail, bids are refunded |
| `/ah admin clear <player>` | Remove all lots of a player |

- **Hologram:** `/ibholo create auction` — lots on the map, your lots and limit, mail; click — `/ah`.
- **Button / NPC / other plugins:** action `auction` (the market) or `mail` (the mailbox): `/ibholo create button auction`, `/ibtrader set <id> action auction`, `/ibe open %player% mail`.
- Lots and mail are saved in `auction-data.yml`; the money goes through the history as `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`.

Permissions: `ibeconomy.auction` (everyone) — `/ah` and `/ibmail`; `ibeconomy.auction.admin` (op) — `/ah admin`.

| Placeholder | Value |
|---|---|
| `%ibeco_auction_lots%` | Your lots now |
| `%ibeco_auction_limit%` | Your lot limit |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Items in your mail · `true`/`false` |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Lots on your map · on all maps |

**Another map's auction from the hub.** `/ah anarchy`, a hologram `/ibholo create auction anarchy`, a button or NPC action `auction:anarchy` open the Anarchy auction from anywhere: browse, buy and bid for Anarchy money; bought items go to Anarchy mail. Lots are listed only on the map itself. In the hub `/ah` shows map buttons in chat. The hologram with a map shows that map's lots (`%ibeco_auction_total_anarchy%`), without a map — all lots.

**Top sellers hologram:** `/ibholo create auction-top anarchy` — the best Anarchy sellers this month (sold lots), click — the Anarchy auction. In your own templates: `{stats:auction-month:5}` or `{stats:auction-all:10}` (all time).

→ [Settings](CONFIG.md#auction)

<a id="quests"></a>
## 19. Quests

> [!TIP]
> **Easier with the mouse (1.5.7):** `/ibe editor` → "Quests, jobs, rewards" → Quests. [Step by step](#editor-rewards).

`/quests` (also `/tasks`) — every day a player gets `daily-count` (3) quests and every week `weekly-count` (2) from the pool in `game/quests.yml`. Each player has his own set; it stays the same for the whole day or week. A finished quest pays at once: money on the map where it was done, commands and season pass XP.

| Type | Counts | `filter` |
|---|---|---|
| `sell-money` | money earned with `/sell` | — |
| `sell-items` | items sold with `/sell` | — |
| `mine` | ore mined (blocks that pay money) | material, e.g. `DIAMOND` (any ore of diamond) |
| `kill` | mobs killed (that pay money) | mob, e.g. `ZOMBIE` |
| `case-open` | cases opened | case id |
| `auction-sell` · `auction-buy` | lots sold · bought at the auction | — |
| `casino-play` · `casino-win` | casino rounds played · won | game: `crash`, `mines`… |
| `daily` | the daily reward claimed | — |
| `chop` · `auction-lot` · `helper` · `job-join` · `clan-join` · `privat-place` · `shop-buy` · `kit` · `menu` · `bank` · `pay` · `order` · `realty` · `map-visit` (1.5.7) | [What to do](#newbie-path) | — |

```yaml
# plugins/IBEconomy/game/quests.yml
quests:
  daily-count: 3
  weekly-count: 2
  disabled-maps: [hub]
  pool:
    diamonds-daily:
      period: daily          # daily | weekly
      type: mine
      filter: DIAMOND
      target: 8
      name: "Mine 8 diamonds"   # or {t:key} from lang
      icon: DIAMOND
      maps: [anarchy, survival] # empty — any map
      reward:
        money: 400            # on the map where it was done
        currency: ""          # "" — quests.currency or the primary one
        xp: 25                # season pass XP
        commands: ["ibcase givekey %player% rare 1"]
```

- Quests don't count on `disabled-maps` (the hub) and outside their `maps`.
- The menu shows progress bars, rewards and when new quests come; the star button opens the [season pass](#season-pass).
- Hologram `/ibholo create quests`, button or NPC action `quests`.
- Money goes to the history as `QUEST`. Permission `ibeconomy.quests` (everyone).

| Placeholder | Value |
|---|---|
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` | Daily quests done · given |
| `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Weekly quests done · given |

**Every map has its own quests.** A player has a separate set and progress on every map: Anarchy quests count only on Anarchy, money is paid in Anarchy. `quests.maps` — maps with quests (empty — all), `disabled-maps` — without (hub). A quest with `maps:` is given only on those maps. `/quests anarchy`, a hologram `/ibholo create quests anarchy` or the action `quests:anarchy` open that map's quests from the hub; in the hub `/quests` offers map buttons. Placeholders take a map at the end: `%ibeco_quests_daily_done_anarchy%`, `%ibeco_quests_map%` — the map name.

**Top quest players hologram:** `/ibholo create quests-top anarchy` — who did the most Anarchy quests this month, click — the Anarchy quests. In your own templates: `{stats:quests-month:5}` or `{stats:quests-all:10}` (all time). Without a map the hologram shows the map it stands on.

→ [Settings](CONFIG.md#quests)

<a id="season-pass"></a>
## 20. Season pass

`/pass` (also `/battlepass`) — quest XP raises the pass level: every `xp-per-level` (100) XP is a level. Every level has two rewards: the **free** one for everyone and the **premium** one for players with `premium-permission` (`group.vip` — VIP and every rank that inherits it). A season lasts a month (`reset: monthly`, also `weekly` or `never`); then XP and taken rewards start over.

**How a player raises the pass, step by step:**
1. Do quests on the map (`/quests`): every quest gives pass XP (`reward.xp`), an event with `quest-xp-multiplier` gives more.
2. Every `xp-per-level` XP is a new level; the menu and the hologram show the level and XP.
3. Open `/pass` (or the star in the quest menu) and click a reached reward. The free one is for everyone, the premium one only with `premium-permission` — others see it locked and can take it later, after buying the rank, while the season lasts.
4. Each reward is taken once a season. When a new season starts, XP and taken rewards start over.

```yaml
# plugins/IBEconomy/game/pass.yml
pass:
  reset: monthly
  xp-per-level: 100
  premium-permission: "group.vip"
  premium-name: "VIP"
  levels:
    1:
      free: {money: 200}
      premium: {money: 10, currency: rubies, icon: EMERALD}
    5:
      free: {commands: ["ibcase givekey %player% rare 1"], text: "{key:rare}", icon: TRIPWIRE_HOOK}
      premium: {commands: ["ibcase givekey %player% rare 2"], text: "2 × {key:rare}", icon: TRIPWIRE_HOOK}
```

- A reward: `money` + `currency` (`""` — the primary one), `commands` (console, `%player%`), `text` (how it is shown in the menu, `{t:key}` and `{key:<case>}` work), `icon`.
- Rewards are taken in the menu by a click. Where the money goes depends on `pass.mode` (see below).
- `/pass addxp <player> <xp>` — give XP (admin, e.g. from a donation shop item or a vote plugin).
- Hologram `/ibholo create pass`, button or NPC action `pass`. Money goes to the history as `PASS`.

Permissions: `ibeconomy.pass` (everyone), `ibeconomy.pass.admin` (op).

| Placeholder | Value |
|---|---|
| `%ibeco_pass_level%` · `%ibeco_pass_max%` | Level · the last level |
| `%ibeco_pass_xp%` | XP this season |
| `%ibeco_pass_season%` | Season (`2026-12`) |

**Per map or one for the server** (`pass.mode`):

- `per-map` (default) — every map from `pass.maps` (empty — all but `disabled-maps`) has its own pass: its own XP (only from quests of that map), its own taken rewards, money of that map. Need it only on Anarchy — `maps: [anarchy]`. Own rewards for a map: `map-levels.anarchy.<level>.free/premium` (otherwise the shared `levels`).
- `server` — one pass: XP from quests on any map; money goes to the map where the player clicks the reward, in the hub the player picks a map with a chat button.

`/pass anarchy`, a hologram `/ibholo create pass anarchy` or the action `pass:anarchy` open that map's pass from the hub. `/pass addxp <player> <xp> [map]` — without a map, the player's current map. Placeholders take a map at the end: `%ibeco_pass_level_anarchy%`, `%ibeco_pass_map%`.

<p align="center"><a href="images/gallery/1.4.0-quests-pass-events.png"><img src="images/gallery/1.4.0-quests-pass-events.png" width="720"></a><br><sub>Quests and the season pass of a map · the event list in a menu and in chat</sub></p>

→ [Settings](CONFIG.md#season-pass)

<a id="economy-events"></a>
## 21. Economy events

Events by schedule: on given days and hours multipliers work. The start and the end are announced in chat. The examples in `economy/economy-events.yml` are off — turn on the ones you need.

| Setting of an event | What it does |
|---|---|
| `days` | `[SAT, SUN]`, `[FRI]`… empty — every day |
| `from` · `to` | `"18:00"` · `"22:00"` (server time; `"22:00"`–`"02:00"` goes over midnight) |
| `earnings-multiplier` | money for mobs and ore ×N |
| `sell-multiplier` | `/sell` prices ×N |
| `quest-xp-multiplier` | quest pass XP ×N |
| `shop-discount` | discount % in the donation shop (the biggest discount of the player counts) |
| `casino-edge-minus` | the casino house edge is that many % lower (a "happy hour") |
| `maps` | only these maps; empty — all |

```yaml
# plugins/IBEconomy/economy/economy-events.yml
economy-events:
  list:
    double-weekend:
      enabled: true
      name: "Double weekend"
      days: [SAT, SUN]
      from: "00:00"
      to: "23:59"
      earnings-multiplier: 2
      quest-xp-multiplier: 2
    friday-sale:
      enabled: true
      name: "Friday sale"
      days: [FRI]
      from: "18:00"
      to: "22:00"
      shop-discount: 20
```

Hologram `/ibholo create eco-event` — the running event and its time, or the next one.

| Placeholder | Value |
|---|---|
| `%ibeco_event_active%` · `%ibeco_event_on%` | The running event (empty if none) · `true`/`false` |
| `%ibeco_event_left%` | Time to its end |
| `%ibeco_event_next%` · `%ibeco_event_next_in%` | The next event · time to it |

**The event list:** `/events` (`/ecoevents`, permission `ibeconomy.events`), a click on the `eco-event` hologram or the action `events` show all events: which is running and how long is left, days, hours, maps and bonuses. `economy-events.click: chat` — in chat, `menu` — in a menu with icons.

<p align="center"><a href="images/gallery/1.4.0-holograms.png"><img src="images/gallery/1.4.0-holograms.png" width="720"></a><br><sub>Holograms: the auction of two maps, the season pass, quests, an economy event, the best at quests and the top sellers of the month</sub></p>

→ [Settings](CONFIG.md#economy-events)

<a id="main-menu"></a>
## 22. Main menu

`/ibmenu` opens every feature in one window: bank, term deposits, pay, history, shop, auction, quests, season pass, casino, top, daily reward, mail, realty, exchange, bounties, lottery. The player's balance and map are at the top; buttons of disabled features are hidden. Also in the menu: insurance, shared accounts, server goals, /sell, events, money between maps, referrals, top prizes, hall of fame.

<p align="center"><a href="images/gallery/1.5.2-ibmenu.png"><img src="images/gallery/1.5.2-ibmenu.png" alt="The /ibmenu menu, both pages" width="800"></a><br><sub>The <code>/ibmenu</code> menu, both pages</sub></p>

**What players see**
- **Server and client 1.21.6 or newer** — a real Minecraft window (dialog) with buttons in columns. The **Pay** button opens a form with "Player name" and "Amount" fields and a **Confirm** button. No resource pack is needed.
- **Everyone else** — a server below 1.21.6, an old client through ViaVersion, a Bedrock player — gets a chest menu with the same buttons. A button that needs fields puts the command into the chat line.
- It works on Paper, Purpur, Folia, Spigot and hybrids (Youer, Mohist, Arclight): the window is opened with the vanilla `/dialog` command.

**Feature windows.** On 1.21.6+ the buttons open windows too: **bank** (level, savings, interest, deposit / withdraw with an amount field, all, upgrade), **term deposits** (plans, open a deposit — choose the plan from a list and type the amount, close one), **exchange** (choose the pair from a list, type the amount), **lottery** (pot, buy 1/5/10), **insurance**, **bounties** (set: player and amount), **shared accounts**, **server goals**, **daily reward** (streak, claim), **top** (ten richest). `/bank` opens the bank window too. Screens with items stay chests: auction, shop, /sell, quests, pass, casino games, cases, traders, privates, mail, history. `menu.dialog-screens: false` keeps the old menus.

**Admin section** — `/ibmenu admin` or the **Admin** button at the bottom (permission `ibeconomy.menu.admin`, ops have it): players (the admin player menu), give / take / set money (a form with player and amount), player history, treasury, holograms, traders, backup, update check, reload. Each button also needs its own permission, so a moderator sees only what they may use.

**The "Back" button (1.5.4).** At the bottom of every chest window there is one button: back to the window the player came from, step by step. Opened by a command or an NPC — to the main menu of this map, and if there is none, to the economy menu. From an admin window — to the admin section. Turn off: `menu.home-button: false`.

**Button order and pages (1.4.5).** There are no slot numbers: buttons go in the order of `menu.buttons` (and `menu.admin.buttons`), hidden ones take no place. Want your button third? Put it third in the list. The dialog window shows every button and scrolls. The chest shows 28 buttons per page (4 rows of 7); with more, pages appear: "← Previous page" bottom-left, "Next page →" bottom-right, the page number in the title. With 28 or fewer there are no arrows. Example: 25 standard buttons + 5 of your own = 30 → page 1 has 28, page 2 has 2.

**Admin buttons and permissions.** First the player needs `ibeconomy.menu.admin` (otherwise there is no **Admin** button and `/ibmenu admin` doesn't open), then every button has its own permission — no permission, no button. `ibeconomy.admin` includes all of them (like an op).

| Button | Permission |
|---|---|
| Players, Backup, Check for updates, Reload config | `ibeconomy.admin` |
| Give, Take, Set balance | `ibeconomy.eco` |
| Player history | `ibeconomy.eco.history` |
| Treasury | `ibeconomy.treasury` |
| Holograms | `ibeconomy.holo` |
| Traders | `ibeconomy.trader.admin` |

Example: a moderator who may only give money and see the history (LuckPerms):
```
/lp group moder permission set ibeconomy.menu.admin true
/lp group moder permission set ibeconomy.eco true
/lp group moder permission set ibeconomy.eco.history true
```
He sees **Admin**, and in it only Give / Take / Set balance and Player history. To test it yourself, remove op (`deop <name>` in the console) and give yourself the permissions. A button's permission is changed in `menu.admin.buttons.<button>.permission`.

**Your own buttons** — in `interface/menu.yml` → `menu.buttons` (and `menu.admin.buttons`):
```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  buttons:
    spawn:
      command: "spawn"
      icon: COMPASS
      color: "&a"
      title: "&aTo spawn"
    gift:
      command: "pay {player} {amount}"
      inputs: [player, amount]
      title: "&dGift money"
```

**Buttons for VIPs only** — add `permission` to a button (for example `permission: "group.vip"` and give it with LuckPerms: `/lp group vip permission set group.vip true`): players without it don't see the button in the window or the chest. NPCs of other plugins (Citizens, ZNPCs...) open the menu with the console command `ibe open %player% menu`.
`action` takes any click action (like holograms: `shop:Igrobar`, `trader:farmer`, `case:donate`...), `command` runs a player command, `inputs` adds window fields. `style: chest` forces the chest for everyone. A hologram, trader or NPC can open the menu with the click action `menu`.

**Windows or chests?** Since 1.5.5 every menu is a normal chest: `menu.style: chest`. Want Minecraft's dialog windows (1.21.6+) — `menu.style: auto`, or `/ibe editor` → "Dialog windows".

**A new server with one world.** You just installed the plugin and have only `world`: the clock in slot 9 and `/ibm` open the hub menu, ANARCHY and SURVIVAL in it open the menus of these maps, and `/shop`, `/ibkit`, `/storage`, `/smith` work in your world too, so you can look at everything. The chat says the map doesn't exist yet. When you are ready:

1. Create the worlds, e.g. `/mv create survival normal` (the Multiverse plugin).
2. Put them into `world-groups` in `config.yml`: `survival: [survival, survival_nether, survival_the_end]`.
3. Your maps have other names — write them in the line `maps:` of `menus/survival.yml`, `menus/anarchy.yml`, `shops/server-shops.yml`.
4. `/ibe reload`. From now on everything works only on its own maps.

Only one world and it stays that way? Put it into `maps` of `menus/survival.yml` and of the survival shop: `maps: [world]`. Don't need the preview — `menu.one-world-preview: false`.

A resource pack is optional: the standard window looks like the game's own menus; with a pack you can put your font symbols into `title` and your own items into `icon`.

Want a shorter command? `menu.command: menu` or `menu.aliases: [menu, m]` — then `/menu` works too (if no other plugin uses it).

→ [Settings](CONFIG.md#main-menu)


---

<a id="custom-menus"></a>
## 23. Custom menus (a DeluxeMenus replacement)

> [!TIP]
> **Easier with the mouse (1.5.7):** `/ibe editor` → "Menus". [Step by step](#editor-menus).

Custom menus are any chest windows you draw yourself: which item goes in which slot, what it says, what a click does. You don't need DeluxeMenus for this any more — **its files work here as they are**.

**Where they live.** The `plugins/IBEconomy/menus/` folder. One file = one menu, the menu name = the file name: `menus/donate.yml` → menu `donate`. Sub-folders work: `menus/shop/ores.yml` → menu `ores`. On the first start of 1.4.5 you get four ready menus:

| File | What it is | How to open |
|---|---|---|
| `hub.yml` | The hub menu: the buttons VIRUS, OLD, PARTY GAMES are an example — change the names and worlds for your maps or delete the blocks; ANARCHY and SURVIVAL open the [server choice](#map-menus). The clock in the hub opens it. | `/hubmenu` |
| `shop-example.yml` | A 2-page shop example: ores, food, a good for rubies. | `/ibmenus open shop-example` |
| `example.yml` | **A tutorial**: every option with comments in English and Russian. Start here. | `/ibexample` |

**The stock menus are your templates.** The plugin puts them into `menus/` once; after that they are normal files — change them however you like. After every edit — `/ibmenus reload`.
- **Remove a button** — delete its whole block: the line with the button's name (e.g. `lottery:`) and every indented line under it, up to the next button.
- **Move a button** — change `slot:` (slots 0–53, the top row 0–8).
- **Change a text** — write your own instead of `{t:key}`: `name: "&6&lMy shop"`. Or change the key itself in `lang/<language>.yml` — the text changes in every menu.
- **Change an icon** — `material: DIAMOND` (any Minecraft item) or a `basehead-...` head.
- **Add a button** — copy any button whole, give it a new name and a free `slot`.
- **Your own menu** — create a new file in `menus/` (steps below) or copy `example.yml` under another name.

**How the plugin keeps track of stock menus (the `menus/.installed` file).** It's a service list: which stock menus were installed and what they looked like. You don't need to touch it.
- A stock menu you **haven't changed** is replaced by the new version when you update the plugin.
- A menu you **changed** is never touched again — your edits are safe.
- A menu you **deleted** doesn't come back.
- **Get the factory version back:** delete the menu file and its line in `.installed`, then `/ibmenus reload` or restart.

**Permissions on menus and buttons (LuckPerms or any permission plugin).**
- **The whole menu** — `permission: menu.vip` in the menu file: only players with this permission can open it (`/lp group vip permission set menu.vip true`). `permission-message` — your own denial text. Any permission name works.
- **One button** — `permission:` on the button: only players with it see it. With `!` — the opposite, only players **without** it (a "Buy VIP" button that disappears after buying).
- **Requirements** — show a button, allow a click or opening the menu by money, items, XP, placeholders ("Requirements" below).
- Admins open any menu with `/ibmenus open <menu> [player]` (permission `ibeconomy.menus.admin`).
```yaml
# menus/vip.yml — the whole menu only for VIPs
command: vipmenu
title: "&d&lVIP"
rows: 3
permission: menu.vip                 # /lp group vip permission set menu.vip true
permission-message: "&cVIP only: /donate"
items:
  fly:
    slot: 11
    material: FEATHER
    name: "&bFly"
    permission: group.vip            # the button is seen only with this permission
    actions:
      any: ["[player] fly", "[close]"]
  buy-vip:
    slot: 13
    material: DIAMOND
    name: "&eBuy VIP"
    permission: "!group.vip"         # "!" — seen only WITHOUT the permission
    actions:
      any: ["[open] donate"]
```

**Commands**

| Command | What it does | Permission |
|---|---|---|
| `/ibmenus open <menu>` | open a menu for yourself | the menu's own `permission:` |
| `/ibmenus open <menu> <player>` | open a menu for a player (console, other plugins' NPCs) | `ibeconomy.menus.admin` |
| `/ibmenus list` | menus and their commands | `ibeconomy.menus.admin` |
| `/ibmenus reload` | reload the files after editing (and register new commands) | `ibeconomy.menus.admin` |

Hologram, trader NPC, `/ibmenu` button: the action `open:<menu>` — e.g. `/ibholo set welcome click open:hub`, `/ibtrader set bob action open:donate`. Citizens NPCs: the console command `ibmenus open donate %player%`.

**Step 1. An empty menu.** Create `menus/donate.yml`:
```yaml
command: donate            # /donate opens the menu (a list works too: [donate, d])
title: "&6&lDonate"        # window title: &colours, &#FF8800, <gradient:#ff0000:#ffff00>text</gradient>
rows: 3                    # 1-6 rows (or size: 27)
frame: ORANGE_STAINED_GLASS_PANE   # a frame around the edges (or "" — none)
items: {}
```
Type `/ibmenus reload`, then `/donate` — an empty window with a frame opens.

**Step 2. A button.** Slots count from zero: top row 0–8, second 9–17, third 18–26 and so on up to 53.
```yaml
items:
  vip:
    slot: 13
    material: DIAMOND
    name: "&b&lVIP for 30 days"
    lore:
      - "&7Prefix, /fly, /kit vip"
      - ""
      - "&ePrice: &f300 rubies"
    glow: true
    price: "300 rubies"          # taken before the actions; "500" — the primary currency
    actions:
      any:
        - "[console] lp user %player% parent addtemp vip 30d"
        - "[message] &aYou bought VIP!"
        - "[sound] ENTITY_PLAYER_LEVELUP"
        - "[close]"
```
Not enough rubies — the player gets a message and nothing runs.

**Different clicks.** In `actions:` set `left`, `right`, `shift-left`, `shift-right`, `middle` (mouse wheel) and `any` (everything else):
```yaml
  warp:
    slot: 11
    material: COMPASS
    name: "&aTeleports"
    actions:
      left: ["[player] spawn", "[close]"]
      right: ["[open] warps"]
```

**Every action**

| Action | What it does |
|---|---|
| `[player] command` | a command as the player |
| `[console] command` | a command as console (`%player%` — the name) |
| `[message] text` · `[broadcast] text` | a message to the player · to everyone |
| `[actionbar] text` · `[title] title;subtitle` | text above the hotbar · on screen |
| `[sound] SOUND [volume] [pitch]` | a sound (`UI_BUTTON_CLICK`, `ENTITY_PLAYER_LEVELUP`...) |
| `[open] menu` | open another menu (same as `[openguimenu]` in DeluxeMenus) |
| `[back]` | back to the menu you came from |
| `[next-page]` · `[prev-page]` | next · previous page |
| `[close]` · `[refresh]` | close · redraw (refresh balances) |
| `[action] action` | any IB Economy action: `bank`, `pay`, `history`, `auction`, `mail`, `jobs`, `boosters`, `daily`, `quests`, `pass`, `top`, `casino:crash`, `case:donate`, `trader:<id>`, `job:<job>`, `menu`... |
| `[takemoney] 500 [currency] [map]` · `[givemoney] 500 [currency] [map]` | take · give money (no currency — primary, no map — the player's map) |
| `[giveexp] 100` · `[takeexp] 5L` | experience (`L` — levels) |
| `[chat] text` | the player says it in chat |

Put `<delay=20>` (wait 20 ticks = 1 second) and `<chance=50>` (runs with a 50 % chance) before an action: `"<delay=40><chance=10>[givemoney] 1000"`.

**Placeholders.** `%player%` and any PlaceholderAPI placeholder work in names, lore and actions. Our `%ibeco_…%` work **even without PlaceholderAPI**: `%ibeco_balances%` (every balance), `%ibeco_balance_rubies_formatted%`, `%ibeco_daily_streak%`, `%ibeco_jobs%`, `%ibeco_booster%`... `{t:key}` texts come from `lang/<language>.yml` in the player's language — one menu in 10 languages at once. `update-interval: 10` — redraw the window every 10 seconds (balances, timers).

**Items and heads**
- `material: DIAMOND` — any item; `amount: 16` — the amount.
- `head-self` — the player's own head **with their skin** (works on offline servers too), `head-Notch` — a player's head by name, `basehead-<base64>` — a head from a heads site (minecraft-heads.com, the "Value" field), `texture-<id>` — by texture id.
- `enchantments: ["sharpness;5"]`, `glow: true` (shine without enchantments in the lore), `hide-attributes: true`, `hide-flags: true` (hide everything), `model-data: 1001` (resource pack CustomModelData), `item-model: "mypack:coin"` (1.21.4+).
- `slots: [0, 8, "45-53"]` — one icon in many slots (frames, stripes).

**Who sees a button**
- `permission: group.vip` — shown only with the permission; `permission: "!group.vip"` — only **without** it (e.g. a "Buy VIP" button that disappears after buying).
- `feature: jobs` — shown only when that IB Economy feature is on in config.yml.
- Two icons in one slot — the first matching one is shown, `priority` sets the order (lower — first). That's how a "reward ready / wait" button is made: see `daily-ready` and `daily-wait` in `example.yml`.

**Requirements (like DeluxeMenus).** `view-requirement` — show the icon or not, `click-requirement` (or `left-click-requirement`, `right-click-requirement`...) — can it be clicked, `open-requirement` — can the menu be opened:
```yaml
  trade:
    slot: 15
    material: EMERALD
    name: "&a10 emeralds → 1000$"
    click-requirement:
      requirements:
        emeralds:
          type: has item
          material: EMERALD
          amount: 10
          deny-commands: ["[message] &cYou need 10 emeralds"]
    actions:
      any: ["[console] clear %player% emerald 10", "[givemoney] 1000"]
```
Types: `has permission`, `has money` (`amount`, `currency`), `has item` (`material`, `amount`), `has exp` (`amount`, `level: true`), `string equals`, `string equals ignorecase`, `string contains`, `regex matches`, comparisons `>=` `<=` `==` `!=` `>` `<` (fields `input` and `output`). `!` before the type inverts it: `"!has permission"`. `deny-commands` — on failure, `success-commands` — on success, `optional: true`, `minimum-requirements: 2`.

**Shop goods.** An icon with a `shop:` section becomes a good by itself — the price lore is added for you:
```yaml
  diamond:
    slot: 22
    material: DIAMOND
    shop: {buy: 500, sell: 350}           # buy for 500, sell back for 350
  totem:
    slot: 31
    material: TOTEM_OF_UNDYING
    shop: {buy: 25, sell: 0, currency: rubies, stack: 1}   # only sold, for rubies, one at a time
```
Left click — buy 1, shift+left — buy a stack (`stack`, 64 by default), right click — sell 1, shift+right — sell a stack, middle click — sell **all** of it from the inventory. `buy: 0` — not sold, `sell: 0` — not bought. Money is the money of the player's map (per-map currencies) or the shared balance (rubies). Named or enchanted items are not bought.

**Floating prices** (`custom-menus.dynamic-prices.enabled: true` in interface/custom-menus.yml): every `step` (64) items bought raise the price by `change-percent` (5 %), up to `max-percent` (200 %); every 64 sold lower it, down to `min-percent` (50 %). Every hour the price returns towards normal by `recover-percent-per-hour` (10 %). The lore shows "▲ Price +10% (in demand)". `per-map: true` — every map has its own price.

**Pages.** An icon with `page: 2` is on page 2, `page: 0` — on every page (back, close buttons). Paging buttons use the actions `[prev-page]` and `[next-page]`. `{page}` and `{pages}` go into the title. A ready example — `shop-example.yml`.

**Moving from DeluxeMenus — 3 steps**
1. Copy the files from `plugins/DeluxeMenus/gui_menus/` to `plugins/IBEconomy/menus/`.
2. Remove DeluxeMenus (otherwise both want the same commands) and restart (or `/ibmenus reload`).
3. Open the menus with their usual commands (`open_command`). Supported: `menu_title`, `open_command`, `size`, `items`, `material` (and `basehead-`), `slot`/`slots`, `display_name`, `lore`, `left_click_commands`, `right_click_commands`, `shift_*`, `middle_click_commands`, `*_requirement`, `view_requirement`, `open_requirement`, `priority`, `update`, `[player]`, `[console]`, `[message]`, `[openguimenu]`, `[close]`, `[refresh]`, `[sound]`, `[takemoney]`, `[givemoney]`, `<delay=>`. Since 1.4.6 `args` and `[connect]` work too. Not supported: only `javascript` requirements — replace them with normal requirements. Tip: replace "buyer" goods built from `[takemoney]`/`[console] give`/`checkitem` with `shop: {buy, sell}` — 1 line instead of 60.

**Buyers without an NPC.** The action `trader:<preset>` opens a trader preset's shop right from a menu, without an NPC, on the player's map: `[action] trader:ore-buyer` (ore), `trader:farmer`, `trader:fisher`, `trader:hunter`, `trader:lumberjack`, `trader:blacksmith`. Prices and goods come from `shops/traders-templates.yml`, floating prices work. `trader:<id>` of a placed NPC opens its shop.

**Back, command checks and stock menu updates.** `[back]` returns to the menu you came from, also after turning pages; if the menu was opened by a command, `[back]` leads to the Main menu (the map's menu or the hub menu). The requirement `type: has command` + `command: hub` shows a button only when the server has that command — for example, to show a warps button only when `/warp` exists.

**Spawn, hub and worlds without other plugins.** `[action] spawn` — the `/spawn` command if there is one (CMI, EssentialsX), otherwise the current world's spawn point (set it with `/setworldspawn`). `[action] hub` — the `/hub` command if there is one, otherwise a teleport to the world from `menu.hub-world` (default `hub`, any case). `[action] world:survival` — to any world at its spawn point; the world buttons in `hub.yml` work this way. No such world — the player sees the list of the server's worlds. When a button runs a command that doesn't exist, admins see a hint in chat. Stock menus (`main`, `hub`, `shop-example`, `example`) you haven't edited update with the plugin; edited and deleted ones are left alone. The `example` and `shop-example` menus open for admins only (`ibeconomy.menus.admin`).

**Menu arguments (1.4.6) — one menu instead of ten.** An argument is a word the player types after the menu command. It goes inside the menu in place of `{name}`: the window title, button names and lore, actions and requirements. So one file serves many identical menus: `/shop ore-buyer`, `/shop farmer`, `/shop fisher`.
- `args: [category]` — the list of argument names. `/shop farmer` → `{category}` = `farmer`.
- Several: `args: [target, amount]` → `/gift Steve 100`. The last argument takes the rest of the line (`/note Hello everyone` → one `{text}`).
- Not enough words — the player sees the right usage; `args-usage-message: "&c/shop <...>"` — your own message (`{args}` — the argument list).
- Open with arguments: `[open] shop farmer` in another menu, `open:shop farmer` on a hologram, NPC or `/ibmenu` button, `open: shop farmer` on a menu item, from the console `/ibmenus open shop <player> farmer` (for yourself — `/ibmenus open shop - farmer`).
- Pages and `[back]` remember the arguments. Don't name an argument `player` — `{player}` already means the player's name.
- **Careful:** a player can type anything after the command. Put an argument into `[console]` only in admin menus (`permission:`) or check it with a requirement (`regex matches`).

Example 1 — one shop for every buyer:
```yaml
# menus/shop.yml — /shop ore-buyer, /shop farmer, /shop fisher
command: shop
args: [category]                          # the word after /shop
args-usage-message: "&c/shop <ore-buyer|farmer|fisher|hunter>"
title: "&a&lShop: {category}"
rows: 3
items:
  open:
    slot: 13
    material: CHEST
    name: "&eOpen: {category}"
    actions:
      any: ["[action] trader:{category}"]
  back:
    slot: 22
    material: ARROW
    name: "&7Back"
    actions:
      any: ["[back]"]
```

Example 2 — a menu with two arguments (admins only):
```yaml
# menus/gift.yml — /gift Steve 100  ({target} = Steve, {amount} = 100)
command: gift
args: [target, amount]
permission: ibeconomy.admin
title: "&6Gift {amount}$ to {target}?"
rows: 3
items:
  yes:
    slot: 11
    material: LIME_WOOL
    name: "&aYes"
    actions:
      any: ["[console] eco give {target} {amount}", "[close]"]
  no:
    slot: 15
    material: RED_WOOL
    name: "&cNo"
    actions:
      any: ["[close]"]
```

**To another server of the network (1.4.6).** `[connect] lobby` in a menu (or the action `connect:lobby` on a hologram, NPC, menu item) sends the player to the `lobby` server of your BungeeCord or Velocity network. The name is as in the proxy config. Nothing to set up.

**Example: NPCs at the spawn that open menus.** Three NPCs around the spawn: a zombie opens the warps menu (`menus/warps.yml`), a creeper — the main menu (`main`), a villager — the shop (`menus/shop.yml`). Each has a name and a "CLICK" subtitle above it.
```
# stand on the spot and face the centre of the spawn (an exact angle: /tp @s ~ ~ ~ 45 0), then:
/ibtrader create warps zombie
/ibtrader set warps name &c&l▸ SERVER WARPS ◂
/ibtrader set warps subtitle &f&lCLICK
/ibtrader set warps action open:warps
/ibtrader set warps look off

/ibtrader create servermenu creeper
/ibtrader set servermenu name &c&l▸ SERVER MENU ◂
/ibtrader set servermenu subtitle &f&lCLICK
/ibtrader set servermenu action open:hub
/ibtrader set servermenu look off

/ibtrader create servershop villager
/ibtrader set servershop name &c&l▸ SERVER SHOP ◂
/ibtrader set servershop subtitle &f&lCLICK
/ibtrader set servershop action open:shop
/ibtrader set servershop look off
/ibtrader set servershop profession NONE
```
- Stand on the NPC's spot and face the spawn centre — the NPC faces where you faced. `look off` — it doesn't turn its head to players.
- Move or turn it: stand again and `/ibtrader move <id>`. An extra hint above the NPC — `/ibtrader set <id> hint off`.
- Any mob (`zombie`, `creeper`, `villager`, `skeleton`…). Our plugin doesn't make NPCs with player skins — use Citizens or FancyNpcs with the click command `ibmenus open shop <p>` (Citizens; FancyNpcs: `{player}`).
- A hologram instead of an NPC: `/ibholo set <name> click open:shop`. A kit by click: `action kit:daily`.

**Bedrock.** Bedrock players (Geyser) get the same menus as a form with buttons (when `bedrock-menus` is on).

**One menu for the economy, one for each map.** Since 1.5.4 there is no common "Main menu" (`menus/main.yml`). `/ibmenu` — every economy feature. `/ibm` — the menu of the map you stand on (Anarchy, Survival or yours with `hand-item: true`); no such menu — the hub menu. Your old `main.yml` lies in `menus/before-1.5.4/`: want it back — move it to `menus/` under another name, for example `my.yml`, and write `home-menu: my` in `config.yml`. Buttons with `[open] main` keep working: they open the map's menu or the hub menu.

**A button only in some worlds.** `worlds: [anarchy, anarchy_nether]` on a button — it is seen only there; `if-world: anarchy_hub` — only if the server has such a world. Two buttons can share a slot: the one with the lower `priority` wins. `[action] world:anarchy_hub 5` — teleport after standing still for 5 seconds, moving or damage cancels it.

**Hub and money.** On no-income maps (`no-income-maps`, usually the hub) menus don't pay out that map's money: `[givemoney]` without a map and selling `shop:` goods say "you can't earn here". To give money for a specific map, name it: `[givemoney] 100 dollars virus`.

**Names in the player's language.** Write `{t:key}` in a menu — the text comes from `lang/<language>.yml`. Ready keys for your menus: `cmx-main` (Main menu), `cmx-classic` (IB Economy), `cmx-title-modes` (Choose a game mode), `cmx-title-hub`, `cmx-title-survival`, `cmx-title-anarchy`, `cmx-title-map` (Menu), `cmx-title-warps`, `cmx-title-metro`, `cmx-title-stations`, `cmx-title-cities`, `cmx-shop`, `cmx-spawn`, `cmx-hub`, `cmx-rtp`, `cmx-warps`, `cmx-go-world`, `cmx-click`, `cmx-click-go`, `cmx-back`, `cmx-close`, `cmx-sell-all`, `cmx-cat-ores`, `cmx-cat-farm`... (the full list is at the end of `lang/en.yml`, lines `cmx-`). Add your own key to `lang/<language>.yml` of every language.

→ [Settings](CONFIG.md#custom-menus)

<a id="jobs"></a>
## 24. Jobs

> [!TIP]
> **Easier with the mouse (1.5.7):** `/ibe editor` → "Quests, jobs, rewards" → Jobs. [Step by step](#editor-rewards).

A player takes a job and earns money and job XP for normal play: chopping trees, mining, harvesting, hunting, fishing. The pay grows with the level.

**Jobs out of the box**

| Job | Paid for | Example |
|---|---|---|
| Woodcutter (`woodcutter`) | breaking logs, stems, wood | oak 1.5$ |
| Miner (`miner`) | stone, deepslate, every ore | diamond ore 20$, deepslate 25$, debris 50$ |
| Farmer (`farmer`) | harvesting **ripe** crops: wheat, carrots, potatoes, beetroots, nether wart, cocoa, pumpkin, melon, sugar cane | pumpkin 1.5$ |
| Hunter (`hunter`) | killing hostile mobs | enderman 8$, evoker 25$, others 1$ |
| Fisher (`fisher`) | catching fish with a rod | tropical fish 12$ |
| Builder (`builder`) (1.5.4) | Build from planks, bricks, glass and concrete. The same place pays only once. | `BRICKS` 0.3$ |
| Terraformer (`terraformer`) (1.5.4) | Dig dirt, sand, gravel and clay. | `CLAY` 0.6$ |
| Weaponsmith (`weaponsmith`) (1.5.4) | Craft swords, bows, tools and armour. | `DIAMOND_SWORD` 12$ |
| Enchanter (`enchanter`) (1.5.4) | Enchant things at the enchanting table. The more levels it asks for, the higher the pay. | 1 level 0.4$ |

**How a player gets a job**
- `/jobs` — the jobs menu: what it pays, your level. **Left click** — join, **right click** on yours — quit.
- `/jobs join miner`, `/jobs quit miner`.
- **At an NPC.** The admin places an employer (standing on the spot): `/ibtrader create forester job-woodcutter` (also `job-miner`, `job-farmer`, `job-hunter`, `job-fisher`, `job-builder`, `job-terraformer`, `job-weaponsmith`, `job-enchanter`). The player clicks the NPC — hired. Clicks again — sees the level and "click again within 6 seconds to quit". `/ibtrader create jobs job-center` — a "Job centre" that opens the menu of every job. Your own NPC: `/ibtrader set <id> action job:farmer`.

**Money and levels**
- Money is the `jobs.currency` currency (empty — primary) on the map where the player works. It is paid once a minute as one history line (and on quit); the hotbar shows `Miner +20$ | XP 120/300`.
- XP: every 1$ of pay gives `xp-per-money` XP. Level 2 needs `xp-base` (100), then `xp-base × level^xp-power` (level 5 → 100 × 5^1.5 ≈ 1118). The cap is `max-level` (50).
- Every level adds **+5 %** pay (`level-bonus-percent`): at level 11 a miner earns 50 % more.
- Level rewards are commands:
```yaml
# plugins/IBEconomy/game/jobs.yml
jobs:
  list:
    miner:
      level-commands:
        10: ["give %player% diamond_pickaxe 1", "broadcast %player% is a level 10 miner!"]
        25: ["lp user %player% permission set kits.miner true"]
```
- Boosters (`applies-to: jobs`) and "money ×2" events multiply jobs too.

**Limits and protection**
- `max-jobs: 1` — jobs at once; more by permission: `max-jobs-permissions: {ibeconomy.jobs.vip: 2}`.
- `rejoin-cooldown-minutes: 30` — after quitting, a new job can be taken in 30 minutes (no hopping).
- `keep-level: true` — quit and come back — the level is kept.
- Not paid: blocks placed by players (no place-and-break), unripe crops, spawner and egg mobs, creative, maps in `disabled-maps` (hub).

**Your own job** — add it to `jobs.list`:
```yaml
    builder:
      name: "&e&lBuilder"
      description: "&7Place blocks — get money"
      icon: BRICKS
      place:
        "*": 0.05          # any block
        "*_CONCRETE": 0.2  # any concrete
```
Kinds of work: `break`, `harvest`, `kill`, `fish`, `place`. The key is an item/block/mob; `*_LOG` — a mask, `*` — everything else.

Placeholders: `%ibeco_jobs%` — the player's jobs, `%ibeco_job_miner_level%` — the level, `%ibeco_job_miner%` — works there (true/false).

→ [Settings](CONFIG.md#jobs)

<a id="boosters"></a>
## 25. Boosters

A booster is "earnings ×2 for 30 minutes". It works on mob/ore money, `/sell` and jobs (`applies-to: [earnings, sell, jobs]`).

**Players:** `/booster` — a menu: what's on now, every booster with its price and time, click to buy. `/booster buy x2`.

**Ready boosters** (change them as you like):

| id | Multiplier | Time | Price |
|---|---|---|---|
| `x1_5` | ×1.5 | 30 min | 5000 normal money |
| `x2` | ×2 | 30 min | 15000 normal money |
| `x2-rubies` | ×2 | 60 min | 30 rubies |

**Your own booster** — in `boosters.list`:
```yaml
# plugins/IBEconomy/game/boosters.yml
boosters:
  list:
    x5-global:
      name: "&6&lBooster ×5 for everyone"
      multiplier: 5           # any: 1.5, 2, 3, 5, 10
      minutes: 15
      price: 500
      currency: rubies        # empty — the primary currency (the money of the player's map)
      global: true            # for the whole server: every player, announced in chat
      icon: NETHER_STAR
      permission: ""          # needed to buy (empty — everyone)
```
**Rules:** the same multiplier again — the time adds up; a bigger one replaces; a smaller one can't be bought while a bigger one runs. `stack: true` — personal and global multiply (×2 × ×2 = ×4), `false` — the bigger one wins. `to-treasury: true` — money for boosters goes to the treasury.

**Admins:** `/booster give <player> <id> [minutes]` — give one (a vote reward, a donation: `booster give %player% x2 60`), `/booster clear <player>` — remove.

Placeholders: `%ibeco_booster%` (×2 or empty), `%ibeco_booster_left%`, `%ibeco_booster_global%`, `%ibeco_booster_global_left%`, `%ibeco_booster_total%`. Hologram, NPC, button: the action `boosters`.

→ [Settings](CONFIG.md#boosters)

<a id="top-statues"></a>
## 26. Top statues

Armour stands with the skins of the richest players and a label: place, name, amount. They update themselves when the top changes.

**Placing a podium of three statues**
1. Stand where **1st place** will be and **look towards where players come from** (the statues will face the same way).
2. Type `/ibstatue podium spawn`.
3. Three statues appear: 1st place where you stand (gold armour), 2nd on its left (iron), 3rd on its right (bronze), as seen facing them. The distance is `podium-spacing` (2 blocks), the lift of each — `podium-heights: [0.5, 0.25, 0]` (e.g. when 1st place stands a block higher).

**Other commands** (permission `ibeconomy.statues.admin`)

| Command | What it does |
|---|---|
| `/ibstatue podium <name> [currency] [map\|-] [stand\|head]` | three statues at once (named `<name>-1`, `-2`, `-3`) |
| `/ibstatue set <name> <place> [currency] [map\|-] [stand\|head]` | one statue of any place: `/ibstatue set fourth 4` |
| `/ibstatue move <name>` | move a statue to where you stand |
| `/ibstatue remove <name>` | remove a statue (a podium — all three) |
| `/ibstatue list` · `/ibstatue update` | the list · update now |

Examples: `/ibstatue podium rich rubies` — the rubies top; `/ibstatue podium anarchy dollars anarchy` — the anarchy dollars top even when the statues stand in the hub; `/ibstatue podium heads - - head` — big heads instead of stands.

**Look** (`top-statues` in holograms/top-statues.yml): `style: stand` (an armour stand with a sword) or `head` (a big head, `head-scale`), `armor: false` — no armour, `lines` — the label (`{color}`, `{place}`, `{name}`, `{amount}`, `{currency}`, `{map}`), `colors` — each place's colour. Skins come from `heads.yml` — the plugin remembers a skin when the player joins, so offline servers show real faces too. An empty place shows a skull and "nobody yet".

**A statue in the hub.** On a map without its own money (`no-income-maps`, the hub) name whose top to show: `/ibstatue podium spawn dollars virus`. Without a map the command lists the maps.

**As many podiums as you like, on any maps.** Every trio has its own name; new ones never remove old ones (like holograms). The simplest is no name: `/ibstatue podium` — the name and the money come from the map you stand on. In the hub (a map without its own money) say whose map to show and put `-` instead of a name: `/ibstatue podium - dollars virus`, `/ibstatue podium - dollars old` — ten trios in different places of the hub if you like, each with its own map. Name taken — the new statues get a number (`virus_2`, `virus_3`), the old ones stay; the plugin tells you the new name. Move a podium: stand on the new spot and `/ibstatue move <name>`; remove: `/ibstatue remove <name>`; list: `/ibstatue list`.

<a id="whole-server"></a>
**Statues and tops of every map together (1.5.7).** The map button on top of the "Place top statues" and "Place a hologram or a button" windows switches: where you stand → **the whole server** → every map. In the hub "the whole server" is chosen at once.

- **The whole server:** dollars are added up from every map, kills, playtime and clans too. What can show one map only (the map's treasury, market prices, jackpot…) turns grey: choose a map for it.
- **Where you stand**, in the hub: grey is what doesn't exist there, such as dollars.
- **Rubies** and any currency with one balance for the server (`per-world-group: false`) always show the whole server, wherever the statue stands.
- **A statue that stands already:** `/ibe editor` → "Top statues" → click it → map. It changes for the whole podium at once.
- With a command: `/ibstatue podium rich dollars all`.

→ [Settings](CONFIG.md#top-statues)


---

<a id="menu-items"></a>
## 27. Menu items (an ItemJoin replacement)

> [!TIP]
> **Easier with the mouse (1.5.7):** `/ibe editor` → "Menus" → "The menu item in the hand". [Step by step](#editor-menus).

IB Economy gives players a hotbar item that opens a menu — like the ItemJoin plugin. Every map can have its own item: in the hub a clock opens the hub menu, on survival — the survival menu, on anarchy — the anarchy menu. A right click, left click or a click in the inventory opens the menu. You can remove ItemJoin after that.

**What works at once, with no setup**
- In the worlds `hub`, `lobby`, `spawn` the player has a **"Hub menu"** clock in the last (9th) hotbar slot — it opens `menus/hub.yml` (`/hubmenu`).
- On the Anarchy maps — an **"Anarchy"** clock, on the Survival maps — a **"Survival"** clock (1.5.4): they open `menus/anarchy.yml` and `menus/survival.yml`. On an update they are added or switched to these menus by themselves; items of your other maps are not touched.
- In every other world — a clock that opens the hub menu.
- **It is given** on join, on world change and after respawn. If the player already has it, no second one is given: it stays where they put it, on every map and after death too.
- **It can be moved** around the player's own inventory. It can't be put into a chest, a crafting table, an item frame, and it can't be placed. In the inventory a right click opens the menu.
- **Q hides it** — in hand or in the inventory: the item is gone, the slot is free, nothing falls to the ground. The menu still opens with `/ibm`, and the item comes back by itself on every entry to a map (1.5.6).
- **Slot 9 is taken?** It goes to any free slot. No free slots — the player's things are not touched: only that player gets a message in the chat, and the item appears by itself once a slot is free (1.5.6).
- Names and lore are in the player's language (`{t:key}`).

This is how it looks in `interface/menu-items.yml` (the `menu-items` section is added by itself when you update to 1.4.5):
```yaml
# plugins/IBEconomy/interface/menu-items.yml
menu-items:
  enabled: true
  items:
    hub:
      worlds: [hub, lobby, spawn]
      slot: 8
      material: CLOCK
      name: "&b&l{t:cmx-title-hub}"
      lore: ["{t:mi-lore-hub}", "", "{t:mi-click}"]
      open: hub
    anarchy:
      worlds: [anarchy]
      slot: 8
      material: CLOCK
      name: "{t:cmx-title-anarchy}"
      lore: ["{t:mi-lore-anarchy}", "", "{t:mi-click}"]
      open: anarchy
    survival:
      worlds: [survival, survival1]
      slot: 8
      material: CLOCK
      name: "{t:cmx-title-survival}"
      lore: ["{t:mi-lore-survival}", "", "{t:mi-click}"]
      open: survival
    main:
      worlds: ["*"]
      slot: 8
      material: COMPASS
      name: "&e&l{t:cmx-main}"
      lore: ["{t:mi-lore-main}", "", "{t:mi-click}"]
      action: menu
```

**Step 1. Find the world names.** Items are tied to **worlds**, not to IB Economy maps. A world's name is its folder name on the server (`hub`, `world`, `survival_nether`...). To see them: `/mv list` (Multiverse), the server folder list, or click a world button for a world that doesn't exist — the plugin lists all the server's worlds. A map usually has 3 worlds: normal, `_nether` and `_the_end` — list all three. Since 1.5.4 the name of a map is enough: `worlds: [anarchy]` covers its nether, end and hub too.

**Step 2. Your own item for every map.** An example for a server with a hub, survival and anarchy. Every item is its own block in `items:`; name the block (`hub`, `survival`...) however you like. The menus `survival` and `anarchy` are ready files in `menus/`.
```yaml
# plugins/IBEconomy/interface/menu-items.yml
menu-items:
  enabled: true
  items:
    hub:
      worlds: [hub]
      slot: 8
      material: CLOCK
      name: "&b&lHub"
      open: hub
    survival:
      worlds: [survival, survival_nether, survival_the_end]
      slot: 8
      material: CLOCK
      name: "&a&lSurvival"
      lore: ["&7Shop, jobs, warps"]
      open: survival        # menus/survival.yml
    anarchy:
      worlds: [anarchy, anarchy_nether, anarchy_the_end]
      slot: 8
      material: CLOCK
      name: "&c&lAnarchy"
      open: anarchy         # menus/anarchy.yml
    main:
      worlds: ["*"]              # every other world
      slot: 8
      material: COMPASS
      name: "&e&lMain menu"
      action: menu
```
Save the file and type `/ibe reload` (or restart) — players get the new items at once.

**How the plugin picks an item**
- For every slot it first looks for an item whose `worlds` names the player's world directly.
- If there is none, it takes the item with `worlds: ["*"]` for the same slot. So `"*"` means "every other world".
- `except-worlds` — the item is never given in these worlds (even with `"*"`).
- Items in different slots don't interfere: give a star in slot 9 and a compass in slot 1.
- Moved to another world — the old item is removed and the new world's item is given.

**Settings of one item (`menu-items.items.<name>`)**

| Setting | What it does |
|---|---|
| `worlds` | worlds where it's given; `"*"` — every other world |
| `except-worlds` | worlds where it isn't given |
| `slot` | slot: 0–8 — hotbar (8 — the last), 9–35 — inventory |
| `material` | the item: `CLOCK`, `COMPASS`, `NETHER_STAR`... |
| `name` · `lore` | name and lore: `&` colours, `&#FF8800`, `{t:key}`, placeholders |
| `glow` · `model-data` | glow · resource pack CustomModelData |
| `open` | which menu to open: a file name from `menus/` without `.yml` |
| `action` | instead of `open` — any action: `menu` (`/ibmenu`), `jobs`, `bank`, `"command: spawn"`, `world:survival` |
| `permission` | give only with this permission (empty — everyone) |
| `enabled` | `false` — switch this item off for now |

**General settings (`menu-items`)**

| Setting | Default | What it does |
|---|---|---|
| `enabled` | `true` | switch the whole feature on/off |
| `give-on` | `[join, world-change, respawn]` | when to give |
| `delay-ticks` | `4` | delay after join (20 = 1 s) |
| `held-slot` | `-1` | which slot to select after giving (`-1` — leave it) |
| `protect` | `true` | can't be put into a chest or placed; isn't lost on death |
| `movable` | `true` | it can be moved around the player's own inventory; `false` — always in its slot |
| `hide-on-drop` | `true` | the Q key hides the item, nothing falls to the ground; `false` — it can't be dropped |
| `hidden-until` | `world-change` | when a hidden item comes back: `world-change` — on every entry to a map, `join` — only on the next join (1.5.6) |
| `left-click` | `true` | a left click opens too |
| `open-from-inventory` | `true` | a right click on the item in the inventory opens the menu (`movable: false` — any click) |
| `replace-old-items` | `true` | replace an old ItemJoin item (same material with a name) in that slot |
| `disabled-gamemodes` | `[SPECTATOR]` | game modes that get no items |

**More examples (add them to `items:`).** A compass with a warps command, a chest only for VIPs, a gold ingot with the economy menu everywhere except the event world:
```yaml
    # a compass in slot 1 that runs a command, in every world
    warps:
      worlds: ["*"]
      slot: 0
      material: COMPASS
      name: "&6Warps"
      action: "command: warp"
    # an item only VIPs get
    vip-kit:
      worlds: ["*"]
      slot: 7
      material: CHEST
      name: "&d&lVIP kit"
      permission: group.vip
      glow: true
      action: "command: kit vip"
    # the IB Economy menu (/ibmenu) in the hub, but not in the event world
    economy:
      worlds: ["*"]
      except-worlds: [event]
      slot: 4
      material: GOLD_INGOT
      name: "&6&lIB Economy"
      action: menu
```

**What of ItemJoin is replaced.** Menu items fully (this section): any item, name, lore, glow, model, slot, worlds, permission, what it opens or does, protection. Ordinary items the player keeps (first-join kits, daily gifts) — since 1.4.6 in [join kits](#join-kits). **Not replaced:** item cooldowns and rare ItemJoin features.

**Moving from ItemJoin — step by step**
1. Open `plugins/ItemJoin/items.yml` (or ItemJoin's `config.yml`). Make a block in `menu-items.items` for every item using the table below.
2. Copy the menus ItemJoin opened (DeluxeMenus) into `plugins/IBEconomy/menus/` — they work as they are.
3. Remove ItemJoin and restart. Old stars in players' inventories are replaced by themselves (`replace-old-items`).

What goes where: `id` → `material`; `slot` → `slot`; `name` → `name`; `lore` → `lore`; `enabled-worlds` → `worlds` (a list); `interact` with a menu-open command → `open: <menu name>`; another command → `action: "command: <command>"`; `permission-node` → `permission`; `itemflags` (restrictions) — already on (`protect: true`).

Was in ItemJoin → now in IB Economy:
```yaml
# plugins/ItemJoin/items.yml (before)
items:
  hub-star:
    id: NETHER_STAR
    slot: 8
    name: '&b&lHub menu'
    lore: ['&7Right click']
    enabled-worlds: hub
    interact:
      player: 'dm open hub_menu'
    itemflags: inventory-modify, death-keep
```
```yaml
# plugins/IBEconomy/interface/menu-items.yml (after)
menu-items:
  items:
    hub-star:
      worlds: [hub]
      slot: 8
      material: NETHER_STAR
      name: '&b&lHub menu'
      lore: ['&7Right click']
      open: hub_menu           # the DeluxeMenus file copied to menus/hub_menu.yml
```

**Common questions**
- **The item didn't appear.** Check the world name in `worlds` (spelling; case doesn't matter), that `menu-items.enabled: true`, and type `/ibe reload`. Spectators get no item.
- **The player already has something in that slot.** The plugin doesn't touch it — the item goes to the first free slot.
- **The menu doesn't open.** The name in `open` must match a file name in `menus/` (without `.yml`). List of menus: `/ibmenus list`.
- **I need two items in one world.** Give them different `slot`s.
- **Remove the item in one world.** Add the world to `except-worlds` or remove it from `worlds`.
- **Switch everything off.** `menu-items.enabled: false` — the items disappear for everyone on the next join or world change.

→ [Settings](CONFIG.md#menu-items)


---

<a id="join-kits"></a>
## 28. Kits: on join, by command and by click

Ordinary items **the player keeps**: a starter kit, a daily kit, a VIP kit, a paid kit. Kits live in a separate file `plugins/IBEconomy/game/kits.yml` — every option is described there, with 4 ready examples (off). `config.yml` (the `join-kits` section) has only the general switches: on/off, delay, money to the treasury. After editing `game/kits.yml` — `/ibkits reload`.

**Three ways to get a kit**
- **By itself on join** to the server or a world — `on-join: true` (a starter kit).
- **By command** `/ibkit <kit>`; just `/ibkit` — the player's kits and how long to wait. Permission `ibeconomy.kit` (everyone).
- **By click** on a hologram, NPC or menu button — the action `kit:<kit>`: `/ibholo set welcome click kit:daily`, `/ibtrader set kits action kit:daily`, `[action] kit:daily` in a menu.

**Kit settings**
- `repeat-hours` — cooldown: `0` — once forever, `24` — once a day, `0.5` — every 30 minutes, `-1` — no limit (usually a paid kit).
- `per-map: true` — separately on every map; `false` — once for the whole server.
- `price` + `currency` — a price (the money of the player's map; goes to the treasury). A paid kit is never given on join.
- `permission` — who (`group.vip` — the LuckPerms VIP group). `worlds` / `except-worlds` — where it can be got.
- `on-join` / `claim` — give on join / can be claimed by command and click.
- `items` — like menu buttons: `material`, `amount`, `name`, `lore`, `enchantments`, **`color`** (leather armour: `10511680`, `"#A06540"`, `"160,101,64"`), `glow`, `unbreakable`, `model-data`, `slot`, heads. A full inventory — the rest drops at the feet.
- `actions` — actions as in menus (`[console] …`, `[givemoney] 500`); `message` — your own message (`{kit}` — the name).
- The "taken" mark is in the plugin's database: it survives restarts and works with MySQL across servers.

**Example `game/kits.yml`**
```yaml
# plugins/IBEconomy/game/kits.yml
daily:                       # /ibkit daily, kit:daily — once every 24 hours
  name: "&eDaily kit"
  on-join: false
  claim: true
  repeat-hours: 24
  permission: ""             # group.vip — VIPs only
  worlds: ["*"]
  except-worlds: [hub]
  items:
    pickaxe: {material: STONE_PICKAXE}
    boots: {material: LEATHER_BOOTS, color: 10511680}
    sword:
      material: DIAMOND_SWORD
      enchantments: ["sharpness;5"]
    beef: {material: COOKED_BEEF, amount: 64}
  actions: ["[message] &aEnjoy!"]
daily-pay:                   # the same for 1000$, no waiting
  claim: true
  repeat-hours: -1           # -1 — no limit
  price: 1000
  items:
    beef: {material: COOKED_BEEF, amount: 64}
starter:                     # given by itself once on every map
  on-join: true
  claim: false
  per-map: true
  repeat-hours: 0
  except-worlds: [hub]
  items:
    food: {material: BREAD, amount: 16}
```

**Countdown placeholder.** `%ibeco_kit_<kit>%` — time left (`23h 14m`), "Ready" when it can be taken, or "Taken" for a one-time kit. `%ibeco_kit_<kit>_ready%` — `true` / `false` (for menu requirements). They work in IB Economy holograms and through PlaceholderAPI. A hologram board example:
```yaml
# a hologram: click — the kit, the last line — the countdown
click: kit:daily
text:
- '&b{t:hs-kit-click}'
- '%ibeco_kit_daily%'
- '&#F0B318{t:hs-kit-buy} - /ibkit daily-pay'
```

**Moving from CMI kits**
1. Type `/ibkits import cmi` — the plugin finds `plugins/CMI/Kits` by itself (or give a file: `/ibkits import cmi <path>`).
2. Every CMI kit becomes a kit in `game/kits.yml`: items, enchantments, leather colours, `Delay` → `repeat-hours`, `MoneyCost` → `price`, `Conditions` (permission) → `permission`, `Commands` → `actions` (`asConsole!` → `[console]`, `msg!` → `[message]`). Claimed by command and click, like in CMI.
3. Kits with the same name are not overwritten; to replace — `/ibkits import cmi overwrite`.
4. In holograms replace `command:kit startib` → `kit:startib`, `%cmi_user_kitcd_startib%` → `%ibeco_kit_startib%`, `/kit startpay` → `/ibkit startpay`. CMI kits can be turned off afterwards.

**Admin commands (permission `ibeconomy.kits.admin`)**
- `/ibkits list` — every kit; `/ibkits reload` — reread `game/kits.yml`.
- `/ibkits give <player> <kit>` — give it now, no checks.
- `/ibkits reset <player> <kit>` — clear the mark (on every map): the kit is available again.
- `/ibkits import cmi [file] [overwrite]` — move CMI kits over.

**Updating from 1.4.6.** If you wrote kits in `config.yml` (`join-kits.kits`), 1.4.7 moves them to `game/kits.yml` by itself on the first start. The `config.yml` section stays (we never touch your values) but is no longer read.

→ [Settings](CONFIG.md#join-kits)

<a id="setup-wizard"></a>
## 29. Setup wizard: `/ibe setup`

<p align="center"><img src="images/gallery/1.5.0-setup-editor.png" alt="Setup wizard, in-game editor, feature switches, kits, paid commands (1.5.0)" width="800"></p>

The plugin has many settings, but you don't have to read them all to start. **The wizard asks seven questions in one window**, you answer with the mouse.

| # | Question | Answers | What it writes |
|---|---|---|---|
| 1 | Currency | $ Dollars, € Euros, ₽, ₴, coins or your own (right-click) | name and symbol in `currencies/dollars.yml` |
| 2 | Money for a newcomer | 0, 100, 500, 1000, 5000 or your own number | `starting-balance` |
| 3 | Balance | one for the server / own on every map | `per-world-group`; worlds are grouped into maps by themselves |
| 4 | Taxes | none / light (2% on transfers) / strict (5% + income and wealth tax) | `pay.tax-percent`, `income-tax`, `wealth-tax` |
| 5 | Hub | which world is the hub, or none | `no-income-maps`: nothing can be earned there |
| 6 | Language | everyone their own (as in their Minecraft) / one of 10 for all | `use-player-language`, `language` |
| 7 | Features | a list of 60+ features with a short explanation of each: click — on or off. Casino, auction, jobs, money loss on death… | `enabled` of the chosen features; if none of the `death-loss.maps` exist, the loss works on every map |

**It is safe:**
- nothing changes until you press **Done**; **Cancel** changes nothing;
- the feature list opens in its own window: what you choose is remembered, **Back** returns to the questions, and it is written only after **Done** (in `/ibe editor` a switch works at once);
- every question starts at **Leave as is** — a question you skip keeps its setting;
- before writing, `config.yml` and the currency file are copied to `backups/setup-<date>/`;
- if players already have money, question 3 is locked: switching it would make balances look lost.

**Example.** A new server with the worlds `hub`, `survival`, `survival_nether`, `survival_the_end`. Answers: 3 — own on every map, 5 — `hub`. After Done the config has:

```yaml
world-groups:
  hub_group: ["hub"]
  survival_group: ["survival", "survival_nether", "survival_the_end"]
no-income-maps: ["hub"]
```

**How own money on every map works.** The server has Survival and Anarchy, each with its nether and end. You choose "own on every map" and press Done — the plugin looks at the worlds and writes:

```yaml
world-groups:
  survival_group: ["survival", "survival_nether", "survival_the_end"]
  anarchy_group: ["anarchy", "anarchy_nether", "anarchy_the_end"]
```

The Anarchy overworld, nether and end now share one wallet, Survival has another. A player with 5000 on Survival comes to Anarchy with the starting money, not with 5000.

- The plugin **doesn't create worlds**, it only groups the ones that exist and are loaded. No `anarchy_nether` — it won't be in the list.
- The nether and the end are recognised **by name**: `_nether`, `_the_end`, `_end`. If the Anarchy nether is called `hell`, it becomes a separate map `hell_group`; move it into `anarchy_group` by hand and run `/ibe reload`.
- The hub becomes a map of its own, `hub_group`. To stop earning there, choose it in question 5.
- Choose **"own on every map"** exactly. With "Leave as is" no groups are written and all worlds count as one map.
- If `world-groups` is already filled in, the wizard doesn't touch it.

After a fresh install admins see a hint about the wizard when they join. You can run it again at any time. Needs `ibeconomy.admin`.

<a id="editor"></a>
## 30. In-game editor: `/ibe editor`

<p align="center"><a href="images/gallery/1.5.6-editor.png"><img src="images/gallery/1.5.6-editor.png" alt="The editor and Undo: the last steps, one click takes the last one back" width="800"></a><br><sub>The editor and Undo: the last steps, one click takes the last one back</sub></p>

Prices, goods and kits **with the mouse, without opening yml files**. The changes work at once, comments in the files stay. There is also a button in `/ibmenu admin`. Needs `ibeconomy.admin`.

**The quick way** (1.5.6). Look at a hologram, a villager, a statue or a case, hold **Shift** and right-click: its card opens at once. Always the right button, with anything in hand: holograms, buttons, villagers, statues, cases and house labels. Delete something this way and the window simply closes. Only OP and those with `ibeconomy.quickedit` can do it; players see no change. Off switch: `config.yml` → `quick-edit.enabled: false`.

| Section | What you can do |
|---|---|
| Sale prices | Every item of the game with a search. Click — new price, right-click — don't buy, Shift+right-click — remove the line. The map button switches between "all maps" and one map's own prices |
| Trader goods | Preset shops and traders with their own goods: buy and sell price, pieces, stock, restock, limit per player, permission. "Add the item in your hand" sets a price of twice `/sell` at once. The villagers themselves are in "All traders" |
| All traders (1.5.6) | Every placed trader and helper: map, coordinates and distance, the nearest first. Click — the card: teleport, move here, name, mob, shop, delete. The lime button at the top places a new one. Permission `ibeconomy.trader.admin` |
| Holograms (1.5.6) | Every hologram with its map, coordinates and the distance to you, the nearest first. Click — open: teleport to it, Shift+click — move it here or delete it. The same list: `/ibholo menu`; in `/ibholo list` every line has a [✖ delete] button. Permission `ibeconomy.holo` |
| Top statues (1.5.6) | Every statue with its place in the top, map, coordinates and distance. Click — open: teleport to it, Shift+click — delete this one or the whole podium. Permission `ibeconomy.statues.admin`. Can also be moved here: Shift+left click — the whole podium, Shift+right click — one statue |
| Place a hologram or a button (1.5.6) | Every ready hologram, then every button (another frame colour, button icon). Stand in the right place and press Shift+left click — it appears above you, the name is made up by itself: `top-1`, `top-2`. They stand by sections, each on a new row with an icon on the left: money tops, kills and playtime, clans, quests, mines, shops, auction, economy, casino, signs and RTP. The map button at the top chooses whose map to show: left click — next, right click — previous. Hover to read what each one does |
| Place a trader (1.5.6) | Every ready trader and helper. Stand in the right place, look where the villager should look, Shift+left click. The name is made up by itself: `farmer-1`, `farmer-2`. Hover to read what each one does |
| Place top statues (1.5.6) | A podium of three (1st, 2nd, 3rd place): the richest players in each currency, clans by level, money, kills and war wins. Stand in the right place, look where the statues should look: Shift+left click — figures, Shift+right click — big heads. The map button at the top chooses whose top to show |
| Change a hologram (1.5.6) | Every button and what it does: [the hologram card](#editor-holo), [own lines and styles](#editor-lines), [recipes](#editor-recipes) |
| Change a villager (1.5.6) | Every button and what it does: [the villager card](#editor-villager) |
| Cases on the map and Place a case (1.5.6) | Look at a chest or any block, open Place a case, Shift+left click — the block becomes the case, the name is made up by itself: `donate-1`. In the list of placed ones: teleport, another case, the map whose money it uses, move to another block, remove. Permission `ibeconomy.case.admin` |
| Mines and sawmills (1.5.6) | Take [the plugin's golden axe](#golden-axe), mark two corners, New mine → a ready mix, a copy of your build or a sawmill, Shift+left click. Then with clicks: refill now, the timer, the percent dug out, ores and their shares (click a block in your inventory to add it), delete. Permission `ibeconomy.mine.admin` |
| Realty (1.5.6) | Mark two corners with [the plugin's golden axe](#golden-axe), choose sale or rent, the price and the currency. The list of all houses with a teleport, the owner, price and priority: [step by step](#editor-realty) |
| Copy a map here (1.5.7) | Several identical hubs: everything placed in one appears in another with one click, on another server too — [step by step](#editor-copy) |
| Moving items (1.5.8) | Players take their items to another Anarchy for rubies. Here you add the maps, set the prices and place the villager — [step by step](#item-transfer) |
| Menus (1.5.7) | Menus of the maps and the clock in slot 9: move a button, change its icon, name and action, add your own — [step by step](#editor-menus) |
| Quests, jobs, rewards (1.5.7) | Quests, jobs, privileges, prizes for tops and the newbie path — [step by step](#editor-rewards) |
| Search the settings (1.5.7) | Type a word and see every setting about it, change it with a click — [details](#editor-search) |
| Change the size (1.5.7) | New corners with [the plugin's golden axe](#golden-axe) for an existing house, mine or sawmill — [step by step](#editor-resize) |
| What is nearby (1.5.6) | Everything within 15, 30, 60 or 120 blocks of you in one list: holograms, traders, statues, cases, mines. A click opens the one you need |
| Undo (1.5.6) | The clock at the top: brings back what was deleted, moved, changed or placed — by mouse or by commands. Up to 30 last actions, each admin has an own list, kept until the server restarts. After a deletion there is also a [↩ Bring back] button in the chat, the same as `/ibe editor undo`. What it does not bring back: blocks replaced by a new mine and edits of a shop's goods. Where a right-click removes something (a subtitle, a price, a permission, the item above a hologram), one more right-click brings it back |
| Kits | Click an item in your inventory — it is added to the kit with its enchantments and name, you keep it. On a kit item: click +1, right-click −1, Shift+click — a number, Shift+right-click — remove. Or take your whole inventory with armour. Price, cooldown, permission, “on join”, “separately on every map” |
| Cases | Prizes, chances and rarity, own prizes for every map, the price and the key — [button by button](#case-editor) |
| Contracts | Create, start now, save as a preset, stop — [details](#contracts) |
| Collections | Your own item sets and the ready ones — [details](#collections) |
| Market goods | Add, remove, set the base price |
| Paid commands | A price for any command: `50` or `5 rubies` |
| Features on / off | Every feature of the plugin with a switch |
| Plugin language | Everyone their own (as in their Minecraft) or one of 10 for all; one click. The same by command: `/ibe language ru`, back — `/ibe language auto` |
| Check settings | `/ibe doctor`: finds mistakes, changes nothing |
| Next page (1.6.0) | the pass, events, achievements, clans, the casino and everything new: [Editor, page 2](#editor-page-2) |

**Example: a VIP kit in a minute.** Put on the armour and take the items → `/ibe editor` → Kits → New kit → type `vip` → Shift+click "Take my whole inventory" → permission `group.vip` → cooldown `24`. Players claim it with `/ibkit vip`. Enchantments and names are kept.

When the plugin asks for a number, type it in chat; `cancel` leaves everything as it was.

**Back and forward (1.5.7).** On the "Undo" button the left click takes a step back, the right click a step forward, that is, does again what you have just undone. The tooltip shows both. A new action clears the way forward. The same in the chat: `/ibe editor undo` and `/ibe editor redo`.

<a id="editor-place"></a>
### Place it: step by step (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-place.png"><img src="images/gallery/1.5.6-place.png" alt="Holograms, traders, top statues and cases to place, sorted into sections" width="800"></a><br><sub>Holograms, traders, top statues and cases to place, sorted into sections</sub></p>

1. Type `/ibe editor` and choose what to place: a hologram or a button, a trader, a top statue, a case.
2. Point at an icon and read what it does. The map button on top chooses whose money and tops it shows; handy in the hub.
3. Stand where it should be. A villager or a statue looks where you look; for a case, look at a chest or any block first.
4. **Shift+left click** the icon. It appears at once, its name is made up by itself: `top-1`, `farmer-1`.
5. Now look at it, hold **Shift** and right-click: its card opens. Wrong place? The card has "Move it here" and "Teleport".
6. Made a mistake? "Undo", the clock on top of the editor, brings it back.

> **The whole server (1.5.7):** In the hub choose "the whole server" with the map button: tops then count every map together. [→](#whole-server)

> **What is of no use here is grey (1.5.7).** Standing in the hub, you see at once which villagers and buttons do nothing there: the hub has no dollars, no auction, no cases. Choose a map with the button at the top (for example Anarchy), and the auction, quests, pass, cases, casino and lottery become active: a click in the hub opens those of Anarchy. Traders, the banker, the storage and the smith stay grey: they work with the money and items of the map they stand on, so place them on that map.

<a id="editor-lists"></a>
### How the lists are arranged (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-lists.png"><img src="images/gallery/1.5.6-lists.png" alt="All traders and &quot;What is nearby&quot;" width="800"></a><br><sub>All traders and "What is nearby"</sub></p>

- Every section starts on a new row. The icon at the left edge is its name: point at it. A long section goes on in the next row with the same icon; the arrows at the bottom turn the page.
- Tops for a day, a week and all time stand side by side.
- On top of "Holograms to place": the name tag shows holograms, the wooden button shows buttons, the map chooses whose money and tops the new hologram will show.
- "Holograms" are the ones already placed. The hopper on top switches the order: "nearest first" or "by sections".
- "Top statues": the 1st, 2nd and 3rd place of one podium go together, and it says which top it is.
- "All traders" and "What is nearby" show the nearest first. The compass on top of "What is nearby" changes the distance: 15, 30, 60 or 120 blocks.
- Point at any icon and read what it does and its short name for commands, for example `online-top-week`.

**Holograms**

| Section | What is in it |
|---|---|
| Money tops | The richest `top` · Earned today `day` · Earned this week `week` · Money top: 3 pages `tops` · Prizes of the money top `toprewards` · Hall of fame `halloffame` · Hall of fame: whole server `halloffame-server` |
| Kills and playtime | Kills top: 3 pages `kills-top` · Kills top: today `kills-top-day` · Kills top: week `kills-top-week` · Kills top: all time `kills-top-all` · Bounties `bounties` · Rewards for the tops `awards` · Playtime top: 3 pages `online-top` · Playtime top: today `online-top-day` · Playtime top: week `online-top-week` · Playtime top: all time `online-top-all` |
| Clans | Clans: by level `clans-top` · Clans: the richest `clans-money` · Clans: by kills `clans-kills` · Clans: by war wins `clans-wins` · Clan wars now `clan-wars` · Clans: last season's best `clans-fame` |
| Quests and rewards | Daily reward `daily` · Quests `quests` · Best players in quests `quests-top` · Season pass `pass` · Contracts `contracts` · Achievements top `achievements` |
| Mines and sawmills | Mine `mine` · Mine with player's level `mine-level` · Sawmill `sawmill` |
| Donation shops | Donation shop `shop` · VIP shop `shop-vip` · Legend shop `shop-legend` · Shop for everyone `shop-mixed` · Battle items `shop-battle` |
| Auction and market | Auction `auction` · Best sellers of the auction `auction-top` · Live auction `liveauction` · Market prices `market` · Buy orders `orders` · Donation market `dmarket` |
| Economy and realty | Your money `balance` · Economy of the map `economy` · Treasury `treasury` · Exchange rates `exchange` · Houses for sale `realty` · Server goal `goal` · Economy event `eco-event` |
| Casino and lottery | Casino: best players `casino` · Coinflip `coinflip` · Jackpot `jackpot` · Crash `crash` · Roulette `roulette` · Lottery `lottery` |
| Signs, portals, RTP | Random teleport (RTP) `rtp` · Hub sign `world-hub` · Portal: Survival `world-survival` · Portal: Anarchy `world-anarchy` · Welcome `welcome` · Info board `info` · Countdown to an event `event` |
| Your own | Your own hologram `custom` |

**Buttons**

| Section | What is in it |
|---|---|
| Money and bank | `bank` · `deposits` · `pay` · `exchange` · `history` · `account` · `mapmoney` · `moveitems` · `insurance` · `loan` · `lend` · `coins` · `banknote` · `payrequest` · `promo` · `sell` · `sellchest` · `buyer` |
| Shops | `shop` · `store` · `ranks` · `rankperks` · `kits` · `kit` · `privat-shop` · `privats` · `stickers` · `smith` · `drinks` · `realty` |
| Auction and market | `auction` · `liveauction` · `dmarket` · `market` · `orders` · `findshop` · `myshops` · `mail` · `trade` |
| Tops and statistics | `top` · `tops` · `topkills` · `toponline` · `clantop` · `toprewards` · `halloffame` · `mystats` |
| Quests and rewards | `daily` · `quests` · `pass` · `contracts` · `achievements` · `collections` · `goals` · `events` · `boosters` · `bounty` · `referral` · `vote` |
| Jobs | `jobs` · `job` |
| Cases | `case` |
| Casino and lottery | `casino` · `lottery` |
| Menus and teleports | `menu` · `clan` · `storage` · `helper` · `spawn` · `hub` · `world` · `rtp` · `open` · `arena` · `arenaleave` · `duel` · `mapevents` · `contest` · `boss` · `courier` · `battleitems` |
| Traders' shops | `trader` |
| Your own | `command` · `console` |

**Traders**

| Section | What is in it |
|---|---|
| Shops with goods | Ore buyer `ore-buyer` · Farmer `farmer` · Fisherman `fisher` · Hunter `hunter` · Lumberjack `lumberjack` · Blacksmith `blacksmith` · Builder `builder` · Home goods `home-goods` |
| Open a menu | Banker `banker` · Money changer `exchanger` · Realtor `realtor` · Private blocks `privat-seller` · Lottery `lottery` · Croupier `croupier` · Coin merchant `coin-merchant` · Auctioneer `auctioneer` · Postman `postman` · Guide `guide` · Clans `clan-keeper` · Privileges `rank-seller` · Moving items `item-mover` (1.5.8) · Quest giver `quest-giver` · Season pass `pass-keeper` · Herald `event-herald` · Donation shop `shop-clerk` · Shop `store-seller` · Case keeper `case-keeper` · Buyer `buyer` · Resource buyer `resource-buyer` · Storekeeper `storekeeper` · Smith `enchanter-smith` · Bartender `bartender` · Bounty hunter `bounty-hunter` · Insurance agent `insurance-agent` · Daily gift `daily-gift` · PvP arena `arena-keeper` · Exit `arena-exit` · Duels `duelist` · Events `event-keeper` · Courier `courier` (1.6.0) |
| Give quests | Miner Gleb `quest-miner` · Forester Yefim `quest-forester` · Farmer Marfa `quest-farmer` · Fisher Nazar `quest-fisher` · Hunter Zakhar `quest-hunter` |
| Take on for a job | Job centre `job-center` · Forester `job-woodcutter` · Mine foreman `job-miner` · Farm owner `job-farmer` · Gamekeeper `job-hunter` · Old fisherman `job-fisher` · Foreman `job-builder` · Digging master `job-terraformer` · Forge master `job-weaponsmith` · Old mage `job-enchanter` |

<a id="editor-holo"></a>
### The hologram card: every button (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-cards.png"><img src="images/gallery/1.5.6-cards.png" alt="The hologram card and the villager card" width="800"></a><br><sub>The hologram card and the villager card</sub></p>

Buttons are holograms too, so they have the same card. Click changes a value forward, right click changes it back.

| Button | What it does |
|---|---|
| Text | Change the title, add, edit, move and delete lines. In a top the lines go under the title. Click — open |
| Rows in the top | How many places to show, 1 to 30. Only for tops and lists. Click — more, right click — less |
| Size | The whole hologram bigger or smaller, 0.3 to 5. Usually 1. Click — more, right click — less |
| Map | Whose money and tops to show. Click — next, right click — previous |
| Currency | For money tops: which currency to show. Click — next, right click — previous |
| Item above | Click an item in your inventory — it will float above the text. Click — as in the template; Right click — no item; Right click once more — bring it back |
| On click | What opens when a player clicks the hologram. Click — choose from a list; Right click — as in the template; Shift+right click — nothing; Right click once more — bring it back |
| The button opens | What happens when a player clicks it. Click — choose from a list |
| Looks | Turns to the player, stands still or looks north, south, east or west. Fixed — looks at where you stand now. Click — next, right click — previous; Shift+click — stand still at once |
| Text on both sides | A still hologram can't be seen from behind. Turn it on: the text reads correctly from the back too. Click — switch |
| Title style | Shimmer, gradient, wave, rainbow or none. Works for a ready title and for your own. Click — choose from a list |
| Background colour | Dark, blue, red, green, purple or none. Click — next, right click — previous |
| Background kind | Solid — one background under all the text. By lines — every line has its own strip, as wide as its text. Personal holograms can only have a solid one. Click — next, right click — previous |
| Gap between lines | A clear stripe between the lines, in parts of a line. 0.1–0.2 looks best. Click — next, right click — previous |
| Side padding | Empty background left and right of the text, in pixels. Click — next, right click — previous |
| Top padding | Raises the background above the text, in lines. 0.3 covers the marks of tall letters such as Ä, É, Ü. Click — next, right click — previous |
| Bottom padding | Continues the background below the text, in lines. Click — next, right click — previous |
| The item moves | What the item above the text does. Click — next, right click — previous |
| Running text | Shimmering titles and other text animation. Click — switch |
| "Click" hint | The line "Click to open" at the bottom. The click itself keeps working. Click — switch |
| Time of the event | What the countdown runs to. Click — write in the chat |
| Shows | Which mine or server goal. Click — next, right click — previous |
| Move it here | It will stand where you are now. Shift+click — move |
| Delete the hologram | Disappears from the map. Can be brought back with Undo. Shift+click — delete |
| Undo | Holograms, traders, statues, cases, mines. Kept until the server restarts. Click — undo the last one |

<a id="editor-lines"></a>
### Own lines, colours and styles (1.5.6)

- Open the card → "Text". "Add a line" adds a line: type it in the chat. The line you added can be edited, moved up and deleted, the tip on it says how.
- **Colours** are written in the text: `&aGreen`, `&c&lRed bold`, `&#FF8800Orange`. The format goes after the colour: `&e&l`, not `&l&e`.
- **Several lines at once:** `First line\nSecond line`.
- **A style for one line:** right-click it and choose: plain white, gold, ice, fire, rainbow, the red pulse of Anarchy and others. Every line has its own.
- A line shows either your colours or a style. Type a new text with colours, and the colours win.
- The title is the first line, its style is "Title style".

<a id="editor-villager"></a>
### The villager card: every button (1.5.6)

The background, padding, size and direction buttons work the same as in the hologram card.

| Button | What it does |
|---|---|
| Name | A ready name is translated for every player, your own is the same in every language. Click — write in the chat |
| Under the name | The line under the name above the head. Click — write in the chat; Right click — remove; Right click once more — bring it back |
| Mob | A villager, a piglin, a fox — any mob. Click — choose from a list |
| Profession | Only the clothes, the goods stay the same. Click — choose from a list |
| Clothes from | Plains, desert, jungle, snow and others. Click — next, right click — previous |
| Baby | A small villager or mob. Click — switch |
| Looks at players | Turns its head to the nearest player. Click — switch |
| Above the head | The whole label; the name only, with its shimmer and background; the game's own nametag (one colour, no background) or nothing. Click — next, right click — previous |
| Hint "click" | The last line above the head. Click — switch |
| Name style | Shimmer, gradient, wave, rainbow or none. Works for a ready name and for your own. Click — choose from a list |
| Opens | What happens when a player clicks the villager. Click — choose from a list |
| Move it here | It will stand where you are now. Shift+click — move |
| Undo | Holograms, traders, statues, cases, mines. Kept until the server restarts. Click — undo the last one |

<a id="editor-recipes"></a>
### Ready recipes (1.5.6)

- **A sign in the middle of a square, readable from both sides.** "Looks" → north → "Text on both sides" → on.
- **A rules board.** Place the `info` hologram → "Text" → write the title and the lines, for example `&eNo griefing\n&eBe polite` → right-click a line to give it a style.
- **Only a pretty name above a villager.** Villager card → "Above the head" → click until it says "the name only, styled" → "Name style".
- **A strip under every line with a gap between them.** "Background kind" → by lines → "Gap between lines" → 0.1 or 0.2 → "Side padding" → 4.
- **Letters stick out of the background, or the text touches its edges.** "Top padding" → 0.3, "Side padding" → 8.
- **No "Click to open" line.** the "Click" hint button → off. The click still works.
- **Three playtime tops side by side.** Place `online-top-day`, `online-top-week` and `online-top-all`.
- **Three kills tops side by side (1.5.7).** Place `kills-top-day`, `kills-top-week` and `kills-top-all`.
- **A second hub just like the first (1.5.7).** Go to it → "Copy a map here" → the first hub → Shift+click. [Details](#editor-copy).
- **A mine with a buyer next to it.** [The golden axe](#golden-axe) → two corners → [Mine or sawmill] → a mix, Shift+left click. Stand where the sign should be: the card of the mine → "Place a hologram". Then stand beside the mine: "Place a trader" → "Resource buyer". Players dig and sell on the spot.
- **A square with tops.** Place `top`, `kills-top`, `online-top`, and `awards` between them: it shows what the first places get. In each card "Looks" → the side it should face. Then "Place top statues": a podium in front of each board.
- **A random teleport zone.** Stand above the pit or by the portal and place `rtp`. It is a sign only: the teleport itself is done by your RTP plugin.
- **A top of another map in the hub.** "Place a hologram or a button" → the map on top → choose the map → Shift+left click. The hologram stands in the hub and shows the money and tops of the map you chose.
- **Find a hologram you lost.** "Holograms" → the hopper → "by sections" → click it → "Teleport to it".

<p align="center"><a href="images/gallery/1.5.6-tops.png"><img src="images/gallery/1.5.6-tops.png" alt="Podiums of the richest and of clans; tops with the prizes for them" width="800"></a><br><sub>Podiums of the richest and of clans; tops with the prizes for them</sub></p>

<p align="center"><a href="images/gallery/1.5.6-hub.png"><img src="images/gallery/1.5.6-hub.png" alt="The hub sign, a trader in a stall, the RTP zone" width="800"></a><br><sub>The hub sign, a trader in a stall, the RTP zone</sub></p>

<a id="editor-mines"></a>
### Mines and sawmills: step by step (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-mine.png"><img src="images/gallery/1.5.6-mine.png" alt="A mine with a buyer; holograms of the mine and the sawmill with the player's own level" width="800"></a><br><sub>A mine with a buyer; holograms of the mine and the sawmill with the player's own level</sub></p>

<a id="golden-axe"></a>
> **The plugin's golden axe — how to get it.** Two ways, the axe is the same:
>
> - the quickest: type `/ibmine wand`;
> - or with the mouse: `/ibe editor` → "Mines and sawmills" or "Realty" → "Get the plugin's golden axe".
>
> It is named "Marking axe · IB Economy". An ordinary wooden or golden axe from a chest does nothing: only this one marks corners. **Left click** a block — corner 1, **right click** — corner 2. A WorldEdit selection works as well. Who may take it: operators, or give the permission `ibeconomy.mine.admin` for the command and `ibeconomy.admin` for the editor. Another look for the axe — `mines.wand-item` in `game/mines-settings.yml`.

1. `/ibe editor` → Get [the plugin's golden axe](#golden-axe): the command `/ibmine wand`, or here "Mines and sawmills" → "Get the plugin's golden axe". Left click a block marks one corner, right click the opposite one. The two corners are a box: everything between them becomes the mine.
2. Once both corners are marked, the chat asks what goes here: press [Mine or sawmill]. The same window is in the editor: "New mine".
3. Point at a mix and read what is in it. **Shift+left click** creates the mine, the name is made up by itself: `mine-1`.
4. You built the mine by hand? Choose the copy: every block is remembered and put back exactly as it was.
5. For a sawmill mark the place **with the trees already standing** and choose the forest. The plugin finds the trees itself.
6. The list shows every mine and sawmill, how many blocks away it is and how much is left. The "Show" button leaves only mines or only sawmills. Click one to open its card.
7. The teleport puts you on solid ground 2 blocks beside it, facing it.

**The hub or spawn is protected with WorldGuard?** Nothing to set up by hand. A mine placed inside another region opens only itself: players can break blocks in the mine, but not place them, and everything around stays protected. The plugin makes its own region `ibe-mine-<name>` with a priority above the one around. A mine that already stood there and did not work: open its card and turn on "Works inside a claim". A sawmill works in any claim by itself. Don't want it: `mines.open-in-regions: false` in `game/mines-settings.yml`.

| Button | What it does |
|---|---|
| Refill now | Puts all the ore back, players inside are lifted to the top. |
| Place a hologram (1.5.6) | Shift+left click — a hologram of this mine appears where you stand: ore left, the timer and the player's own level. Shift+right click — the same without the level. A sawmill's card has this button too |
| Refills every, min | 0 — never by time. Click — +5, right click — −5; With Shift — by 1 |
| Refills when dug out | Together with the timer: whichever comes first. 0 — only by the timer. Click — +5, right click — −5; With Shift — by 1 |
| Ores and blocks | What the mine is made of and how much of each. Click — open |
| Remember the build again | Changed the mine by hand — let the plugin remember it as it is now. Shift+click |
| Works inside a claim | On — players may break blocks in this mine even if the hub or spawn is protected. Placing is forbidden, around it nothing changes. Click — switch |
| Priority | It must be higher than the region around. Click — +5, right click — −5; With Shift — by 1 |
| Delete the mine | The blocks stay, it just stops refilling. Can be brought back with Undo. Shift+click — delete |

<a id="editor-realty"></a>
### Realty: sale and rent with the mouse (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-realty.png"><img src="images/gallery/1.5.6-realty.png" alt="A new house for sale and the label on its side" width="800"></a><br><sub>A new house for sale and the label on its side</sub></p>

1. You need the WorldGuard 7 plugin: it protects the house and lets only the buyer build there.
2. Take [the plugin's golden axe](#golden-axe) (`/ibmine wand`) and mark two opposite corners of the house. For a flat mark it from floor to ceiling; for a plot two corners on the ground are enough, then set "Height" to "from the bottom to the sky".
3. In the chat press [Realty], or `/ibe editor` → "Create realty".
4. Choose sale or rent. For rent also set the number of days: the price is for all of them at once.
5. Choose the currency: dollars, rubies or any other you have. Each currency has its own price here, so 10,000 dollars never turn into 10,000 rubies.
6. Set the price with the red and green buttons. "Price step" is how much one click adds: 1, 5, 10, 50, 100, 500, 1000 and so on. Shift+click makes ten steps. Or click the price and type any number.
7. Press the green block to create. Players see the house in `/realty` at once and buy it there.
8. To change it later: `/ibe editor` → "Realty" → the house. Players see the old price until you press "Save".

- **"For sale" on every side.** A new house gets four labels by itself: in the middle of each side, facing out, at the height of the second block, with the name and the price. If a neighbour's wall is in the way, the label moves aside. A player's click buys or rents, an admin's Shift+right click opens the card. While the house is taken, there are no labels. One house: "Labels on the sides" in its card; all at once: the sign on top of the list. Houses listed before 1.5.6 get no labels until you turn them on. Sides, height and look: `land/realty.yml` → `realty.label`, the template `house` in `holograms-templates.yml`.
- **Inside another claim** (the hub, a town, someone's private). With priority 0 it is not placed there: the window shows which region is in the way and what number is enough. Raise "Priority" and it stands right inside. One click is 5, with Shift 1.
- **Flats in a building.** The building can stay a plain protected region with priority 25, it doesn't have to be for sale. Mark one flat from floor to ceiling, set the priority to 30 and create it, then the next one: the price, the currency and the priority stay. The buyer builds only in his flat.
- **Someone has bought it.** The price of a house bought for good no longer changes. "Take back from" makes it free again; the money is not returned by itself.
- **Deleting** also removes the WorldGuard region that the editor made. The blocks stay, your own regions stay too. "Undo" brings everything back.

| Button | What it does |
|---|---|
| Sale or rent | Sale — bought once, for good. Rent — paid for a number of days, then free again. Click — switch |
| Currency | Every currency has its own price here. Click — next, right click — previous |
| Price | Change it with the buttons on both sides or type your own number. Click — write in the chat |
| Price step | How much one click adds or takes: 1, 5, 10, 50, 100, 500, 1000, 5000… Click — more, right click — less |
| Rent for | The price is for all these days at once. A player can extend the rent. Click — +1, right click — −1; With Shift — by 7 |
| Priority | Which region wins when they overlap: the bigger number does. Click — +5, right click — −5; With Shift — by 1 |
| Height | As marked — for a flat or a floor. From the bottom to the sky — for a plot: it's enough to mark two corners on the ground. Click — switch |
| Name | Players see it in the list. Picked by itself, or write your own. Click — write in the chat |
| Labels on the sides | "For sale" and the price in the middle of every side, facing out. A click buys. Taken — they go, free again — they are back. Click — switch |
| Take back from | The house is free again. The money is not returned: give it yourself if you need to — /eco give. Shift+click |
| Save | Until you press it, players see the old price and terms. |
| Delete | The listing and its WorldGuard region go, the blocks stay. Undo brings everything back. Shift+click — delete |

<a id="editor-resize"></a>
### Change the size of a house, mine or sawmill (1.5.7)

Built the house higher or dug the mine wider? No need to delete it and start over.

1. `/ibe editor` → "Realty" or "Mines and sawmills" → the house or mine you need → "Change the size". The plugin's golden axe is now in your hand.
2. Mark two **new** opposite corners: left click — the first, right click — the second.
3. The button **[Change the size of …]** appears in the chat. Press it and the size changes. The same from the card: Shift+left click on "Change the size".

| What | What stays and what changes |
|---|---|
| A house | The name, price, owner, rent term and WorldGuard flags stay. The "For sale" labels move to the new walls by themselves. If the house is taken, its owner's land changes too |
| A mine from a ready mix | Everything inside the new corners becomes ore. What stays outside is not touched |
| A mine that is a copy of your building | Remembers the blocks inside the new corners as they are now |
| A sawmill | Finds the trees inside the new corners anew |

- It says another region is in the way? Raise the house's "Priority" above that region's, press "Save" and try again.
- Changed your mind — "Undo", the clock at the top of the editor.
- Undoing a mine's new size brings the blocks back too: the new place looks as it did before.

<a id="editor-copy"></a>
### Several identical hubs: copy a map (1.5.7)

One hub is furnished, and two more just like it stand empty? Holograms, buttons, traders, statues, cases, mines and sawmills appear there with one click.

<p align="center"><a href="images/gallery/1.5.7-copy.png"><img src="images/gallery/1.5.7-copy.png" alt="Which hub to copy · What to copy and where" width="700"></a><br><sub>Which hub to copy · What to copy and where</sub></p>

**On one server**

1. Go to the **empty** hub — the one where everything should be placed.
2. `/ibe editor` → "Copy a map here". Choose the hub to copy from: under each one it says what is placed there.
3. Don't need some of it? Click its icon and it switches off.
4. "Where to": choose how the buildings match (the table below).
5. **Shift+click** on "Paste into …". Done.

| Where to | When to choose it |
|---|---|
| "the same coordinates" | The second hub's world was copied as a folder: everything has the same coordinates |
| "from spawn to spawn" | The building is the same but pasted in another place, and the spawn is at the same spot of the building |
| "from where you stand" | The spawn is different. Stand where the first hub's spawn is, only in the new building, and open the window |

**Names adapt by themselves.** You copy `Anarchy_Hub` to `Anarchy_Hub3` — a hologram tied to `Anarchy_Hub` becomes tied to `Anarchy_Hub3`, and so does a "go to the world" button. Anarchy's shared tops and money stay shared: a map group is written there, not the hub. For commands the plugin takes the next free name: `top-1` → `top-2`.

- What already stands in the same place of the new hub is not placed twice. When you add something to the first hub, simply press it again.
- Houses are not copied: they have owners.
- A sawmill doesn't place trees: it finds those already standing in the new hub. No trees there — the plugin says so and doesn't create the sawmill.
- "Undo" removes the whole copy at once. Where the mines were, the former blocks come back, even chests with their items. Works until the server restarts.
- All five permissions are needed: `ibeconomy.holo`, `ibeconomy.trader.admin`, `ibeconomy.statues.admin`, `ibeconomy.case.admin`, `ibeconomy.mine.admin`.

**Hubs on different servers** (a Velocity or BungeeCord network)

1. On the server with the finished hub stand in it, open the same window and **Shift+click** "Save a copy of … to a file". The file `plugins/IBEconomy/copies/<world>.yml` appears.
2. Put this file into the folder `plugins/IBEconomy/copies` of the second server. No such folder — create it. No restart is needed.
3. On the second server go to the new hub and open "Copy a map here". The file is in the list after the worlds.
4. The rest is as on one server: choose it, what to copy, where to, paste.

- Both servers need version 1.5.7 or newer.
- Made **your own** cases or hologram templates? Copy the files `cases/cases-templates.yml` and `holograms/holograms-templates.yml` too, otherwise the plugin says in the chat what it didn't find and skips only that.
- Tops and money are shared when the servers use one database: [how to do it](NETWORK.md).

<a id="editor-menus"></a>
### Menus and the clock in slot 9 with the mouse (1.5.7)

You no longer have to open the files in the `menus/` folder.

<p align="center"><a href="images/gallery/1.5.7-menus.png"><img src="images/gallery/1.5.7-menus.png" alt="The hub menu in the editor, its settings, the title colour and the fill of empty cells" width="700"></a><br><sub>The hub menu in the editor, its settings, the title colour and the fill of empty cells</sub></p>

1. `/ibe editor` → "Menus". All menus are here: `hub`, `anarchy`, `survival`, the server choice and your own. Click — edit, right click — open it as a player.
2. The menu opens **the way players see it**. Change it right there:

| Action | What happens |
|---|---|
| Click a button | Its card |
| Click an empty cell | A new button in this place |
| Shift+click a button, then click another cell | Move it. If there is a button already, they swap |
| Shift+right click | Remove the button from this cell |
| "The menu itself" | Title, Rows, [Where this menu opens](#menu-maps), Frame, Fill of empty cells |
| "Look as a player" | The real menu, to check |

3. In a button's card: "Name", "Lines under the name", "Icon", "Any click", "Permission", "Amount", "Glows". To change the icon **click an item in your own inventory** under the window.
4. "Any click" is what the button does: a list of all the plugin's actions with descriptions. The first one is "An own command": a command of any plugin goes there. Icon, name and description come with the action: [in detail](#menu-buttons).
5. "A new menu": write a short name in Latin letters and get an empty menu. Open it with `/ibmenus open <name>`, or with any button, hologram or villager with the action `open:<name>`.

**Example: a warp button.** Click an empty cell → click a diamond sword in your inventory → "Name": `&cArena` → "Any click" → "An own command" → `warp pvp`. The menu closes by itself when a player clicks.

**The clock in slot 9.** "Menus" → "The menu item in the hand": every map has its own item. You can change the icon, slot, name, on which maps it is given and which menu it opens. "Common settings": whether Q hides it, whether it can be moved and opened with a left click.

- Everything works a second after the last click, comments in the files stay, "Undo" takes back any step.
- A six-row menu doesn't fit whole: the button "The lower rows" shows the rest.
- One cell can hold several buttons for different permissions and maps: a click shows the list. A red line means you don't see this button now.
- Goods with prices inside your own menus (`shop:`) and conditions (`requirement`) are edited only in the file. Permission — `ibeconomy.menus.admin`.
- **A copy of a ready menu.** After the name of a new menu choose: "Empty menu" or any menu of the list. Inside a menu there is also the button "Copy from another menu": the buttons, title, rows and frame become as there, while the maps, the command and the hand item stay its own.
- **Deleting a menu.** Shift+right click in the list deletes a menu you have added. The plugin's own menus (`hub`, `anarchy`, `survival`, the server choice, `traders`, the examples) can only be edited.
- **Maps with a click.** The line "Where this menu opens" shows all maps of the server: a click chooses one, another click removes it. A map that isn't in the list: "Own value".

<a id="menu-buttons"></a>
#### A button of the plugin names itself: icon, name and description (1.5.8)

1. `/ibe editor` → "Menus" → your menu → click an empty cell.
2. "Any click" → choose what the button opens, for example "Boosters".
3. Done: the button has an experience bottle, the name "Boosters" and a description. Nothing to type.

<p align="center"><a href="images/gallery/1.5.8-button.png"><img src="images/gallery/1.5.8-button.png" alt="A new button, the lines that the plugin translates, and the button that sets the look of the plugin" width="700"></a><br><sub>A new button, the lines that the plugin translates, and the button that sets the look of the plugin</sub></p>

**The name and the description are in 10 languages.** A player with the English game sees `Boosters`, with the Russian one `Бустеры`, with the Turkish one `Güçlendiriciler`. The card marks such a line with "✔ Text of the plugin". A line without the mark is your own, and everybody sees it as you wrote it.

**Want it your way?** Change anything in the same card:

| What to change | How |
|---|---|
| Icon | Click any item in your inventory below the window |
| Name | "Name" → write it in the chat |
| Description | "Lines under the name" → click a line → write it in the chat. A long text splits into lines by itself |

- Your own text looks the same to all players, in the language you wrote it in. Want it translated too? Add your own key to `lang/en.yml` (`my-pyramid: "Pyramid station"`), to `lang/de.yml` (`my-pyramid: "Station Pyramide"`) and other languages, run `/ibe reload` and put `{t:my-pyramid}` into the line of the button.
- Another action chosen for the button changes only what the plugin has set. Your own name, description and icon stay.
- **"Look as in the plugin"** at the bottom of the card sets the plugin's icon, name and description again. It is good for buttons you named by hand earlier, too: open the button, click, and it speaks every language. The clock (undo) brings the former look back.
- A button of the plugin that used to open something else (you copied the Anarchy menu and changed the jobs button to boosters) changes completely: both the icon and the text.
- For "An own command" the plugin doesn't know a name: set the icon and the name yourself.

**In the menu file** these are two tags. You can type them by hand too, with any action of the list: `bank`, `daily`, `case:common`, `store:survival:food`, `open:hub`.

```yaml
  boosters:
    slot: 13
    material: EXPERIENCE_BOTTLE
    name: "&e{action-name:boosters}"
    lore: ["{action-about:boosters}", "", "{t:look-open}"]
    actions:
      any: ["[sound] UI_BUTTON_CLICK", "[action] boosters"]
```

`{action-name:action}` is the name, `{action-about:action}` is the description.

<a id="menu-maps"></a>
#### On which maps a menu opens

A menu → "The menu itself" → "Where this menu opens". The setting keeps the menu of one map from being opened on another. The Anarchy menu has the RTP of Anarchy and the donation market, they have no business on Survival.

| Chosen | Where it opens |
|---|---|
| No map | Everywhere. Leave it so if there is nothing to limit |
| Anarchy | Only on Anarchy |
| Anarchy and the hub | On both |

- On other maps nothing opens the menu: no command, clock, button, hologram or villager. The player is told in the chat on which maps it works.
- **One icon is a whole map group** from `world-groups` in `config.yml`: the hub of that map, the map itself, its Nether and End. A single world is chosen only if it belongs to no group.
- A click chooses a map (it turns green), another click removes it.
- **Example.** You have a menu `old` for the map Old: choose Old. If a button in the main hub opens it too, choose the hub as well.
- Which menu the clock in the hand opens is set elsewhere: "Menus" → "The menu item in the hand".

<a id="menu-frame"></a>
#### The frame, the fill and texts on them (1.5.8)

<p align="center"><a href="images/gallery/1.5.7-shop.png"><img src="images/gallery/1.5.7-shop.png" alt="The donation shop, the privileges and the choice of a map, decorated in the editor. It is an example, make yours look as you like" width="700"></a><br><sub>The donation shop, the privileges and the choice of a map, decorated in the editor. It is an example, make yours look as you like</sub></p>

No need to place glass cell by cell. A menu → "The menu itself":

| Button | Click | Shift+right click |
|---|---|---|
| "Title colour" | Choose one of 16 colours or your own | Back to the former one |
| "Frame": glass around the edges of the window | Choose one of 16 colours | Remove |
| "Fill of empty cells": glass on all cells without a button | Choose one of 16 colours | Remove |
| "Text on the frame" | Lines one by one | — |
| "Text on empty cells" | Lines one by one | — |

**Example: a red frame with a text.** "Frame" → "Red". Then "Text on the frame" → "A new line" → in the chat `&6&lMy server`, once more "A new line" → `&7Sales every Friday`. Point at the frame and you see the title with the text below.

- **"Title colour"** changes only the colour: the words and the 10 translations stay. The name itself is "Title": click and write in the chat, for example `&4My menu`. Your own name looks the same to everybody.
- The first line is the title, the rest go below, as many as you like. A long text splits into lines by itself.
- Buttons stay in place: the frame and the fill take only empty cells. Put a new button right on the glass.
- Any item can replace the glass: in the list of colours click a thing in your inventory.
- Every menu has its own frame. The donation shop, the private block shop and the "which map?" windows of the hub have the same settings; for those windows press "Window where a map is chosen" on top of the list of shops or of the list of private maps. In the privileges window it is the button "Decoration" at the bottom; a click on a filled cell there adds a privilege at once.
- In the Anarchy and Survival menus the coloured corners are an ordinary button, not a frame. Click a corner to change its icon or write a text; Shift+right click removes it.
- In the file: `frame: RED_STAINED_GLASS_PANE`, `fill: ""`, `frame-lore: ["&6&lMy server", "&7Text"]`, `fill-lore: []`. Empty means no glass and no text.

<a id="editor-shops"></a>
### Donation shop and private block shop with the mouse (1.5.7)

Both shops are the first two entries of the `/ibe editor` → "Menus" list. Permission — `ibeconomy.admin`.

**Donation shop.** "Menus" → "Donation shop". The list shows the common one (for maps without their own), the shops of maps and the shops with a name (`vip`, `legend`…). Click one and it opens the way players see it.

| Action | What happens |
|---|---|
| Click an item | Its card: which key, price, currency, name, lines, icon, command, sale |
| Click an empty cell | A new item: a key of any case from the list or "Own item with a command" |
| Shift+click an item, then another cell | Move it. If something is there, they swap places |
| Shift+right click | Remove from the shop |
| "The shop itself" | Title, rows, discount of the day, who can open the shop |

- **Another key:** card → "Which key" → choose the case. The command and the name change by themselves. Shift+click there — two, three keys at once.
- **Price:** click +10, right click −10, Shift+click — type the number. "Currency" next to it — rubies, dollars or any other of yours.
- **Icon:** open the card and click any thing in your own inventory below.
- **A shop of its own for one map:** "Own shop for a map" in the list of shops. It starts as a copy of the common one, then you change it separately.

**Private block shop.** "Menus" → "Private block shop" → choose the map. All kinds of blocks are here. **Grey means price 0: not on sale.**

1. Click a grey block, for example iron.
2. "Price": Shift+click and type `500`. Go back: the block is in colour, and players already see it in `/privat shop`.
3. "Currency": empty in the file means the map's ordinary money (dollars). Netherite is sold for rubies.
4. "What works as a private": "any block" — both a bought and a crafted one work; "only bought" — only the one from the shop.

To take a block off sale, set the price to 0. Each map has its own prices: Anarchy and Survival are changed separately.

- Size and hearts apply to new privates, those already standing stay as they were. Which block it is can be changed only in `config.yml`: privates with the former block would stop working.
- Any step is taken back by "Undo".

**More for the private blocks:**

- **Your own block.** "Own private block" on top of the list: choose a ready one or click any full block in your own inventory (mod blocks too), type its name — and set the price. Such a block protects only when it is bought in the shop, so stone bricks in a wall stay ordinary bricks. Shift+right click deletes a kind while no such private stands on the map.
- **A free private that players craft.** Click your block and switch "What works as a private" to "any block", price 0: it is not in the shop, but anyone who crafts or mines such a block and places it gets a private. Building with it: hold Shift and an ordinary block is placed. Better take a block nobody builds with, such as a hay bale or a sponge.
- **The window where a map is chosen** has its own title, frame and fill: the "Window where a map is chosen" button on top of the list of maps. The colours of a map stay in that map's window. The button at the bottom centre is Close when a villager or a hologram opened the shop, and Back when the player came from a menu.
- **The same prices on another map.** Open the map that should change → "As on another map" → choose the map you have set up. Click — prices only, missing blocks are added. Shift+click — everything: sizes, height, hearts and the window too.
- **The shop window.** "The shop window": Shift+click a block, then a cell — it moves. "Rows, frame, title" — from 1 to 6 rows, a glass frame, a fill, your own title.
- **A map is missing?** Maps without privates are grey in the list ("Privates are not turned on here"): click and choose which map to copy. To turn a map off: "Common settings" → "Privates on this map".
- **Many maps of one kind** (anarchy1, anarchy2…) are under one button, both for you and for players in the hub; others have their own buttons. Your own grouping — "Together with maps" in "Common settings".

**A button of the editor in a menu.** The card of a button → "Any click" → "IB Economy editor": the permission `ibeconomy.menu.admin`, the name and the icon are set by themselves, players don't see it.

**Donation shop and privileges are two different things (1.5.7).** "Donation shop" — keys to all cases and sets: the starter one is free and only once, the miner's, builder's, farmer's and warrior's are for rubies. "Privileges" — the window of all privileges (`game/ranks.yml`, `/ranks`). Each has its own button, hologram (`shop` and `ranks`) and villager (`shop-clerk` and `rank-seller`), and its own entry in `/ibe editor` → "Menus".

**In the hub** there are no dollars, so the donation shop first asks which map the purchase goes to; it waits for the player there. With one map the shop opens at once.

**Editing privileges.** Shift+click moves one, a click on an empty cell adds your own: type its id, create the LuckPerms group with the commands from the chat, set the price and what it gives.

**Which shop is where.** The common one opens on every map without its own. `vip`, `legend`, `mixed` are extra examples: they stand nowhere by themselves and open only with a hologram, a button or a villager with the action `shop:vip`, or `/donateshop vip`. Not needed — Shift+right click deletes them. When adding an item, your kits from `game/kits.yml` are in the list too.

**After the update.** The hub, Anarchy and Survival menus become new for everyone; yours are kept in `menus/before-1.5.7/`, and the lines `maps`, `command` and `hand-item` are carried over. The hub shop with the stock privileges is removed, own prices stay (a copy: `shops/shop-before-1.5.7.yml`).

**The shop not on every map.** "Menus" → "Donation shop" → "On which maps the shop is": a click turns a map off. There is no shop on it any more, and the hub doesn't offer it. In the file: `donation-shop.disabled-maps`.

<a id="editor-rewards"></a>
### Quests, jobs, privileges and prizes with the mouse (1.5.7)

`/ibe editor` → "Quests, jobs, rewards".

| Section | What you change |
|---|---|
| Quests | What to do, how many times, every day or week, on which maps, the reward: money, currency, commands, pass XP. "Common settings": how many quests a day and a week |
| Jobs | The name, description, icon and the pay for every block, mob, crop and fish. "Common settings": jobs at once, the highest level, the bonus per level |
| Privileges | Price, currency, days, salary, how many privates, lots, homes and jobs, auction tax, smith discount, the "what it gives" lines, purchase commands |
| Prizes for tops | How much each place gets: the richest of the week and month, kills and playtime of the day, week and wipe |
| Newbie path | First steps for new players — [its own chapter](#newbie-path) |

**How a card works.** A number: click — more, right click — less, Shift+click — write your own. Text is written in the chat, the old one can be inserted with a button. An icon — click an item in your inventory. Lists (commands, maps, lines) open line by line: rewrite, raise, remove, add. "Add a new one" makes an entry, Shift+right click in the list deletes it.

- **Your own quest "Chop 20 trees".** Quests → "Add a new one" → `wood-20` → "What to do": "Chop trees at the sawmill" → "How many": 20 → "Reward: money": 500 → "Name".
- **Pay the miner more for diamonds.** Jobs → the miner → "Pay for breaking" → click the diamond ore. No such block? Click it in your inventory. For a mob click its spawn egg.
- **A privilege for 60 days instead of 30.** Change "Days" **and** the term in the purchase command: `… addtemp vip 60d`.
- **Prizes for kills.** Prizes for tops → the period → "For kills, by place" → write with spaces `5000 3000 1000`: the first, second and third place. As many numbers, as many places.
- Who has a privilege is decided by the LuckPerms group: the group itself must exist.

Permission — `ibeconomy.admin`.

<a id="editor-search"></a>
### Search the settings (1.5.7)

There are many settings and finding one in a file takes time. `/ibe editor` → "Search the settings", or at once `/ibe search tax`.

<p align="center"><a href="images/gallery/1.5.7-search.png"><img src="images/gallery/1.5.7-search.png" alt="/ibe search tax" width="560"></a><br><sub>/ibe search tax</sub></p>

1. Type a word in English or Russian: `tax`, `auction`, `hologram`. Two words work too: `auction tax`.
2. A list opens: the setting's name, what it does, its value now and by default, which file it is in.
3. A click switches it or asks for a new value. A right click brings back the default. It works at once.

- Passwords, links and webhooks are hidden with dots and changed only in the file.
- The database and the network are also changed only in the file: they need a restart.
- A mistake — "Undo". A shorter command: `/ibe find`. Permission — `ibeconomy.admin`, players don't see the search.

<a id="orders"></a>
## 31. Buy orders: `/orders`

An auction the other way round: a player writes **what they need and for how much**, others bring it. Useful for builders ("I need 2000 stone bricks") and for newcomers, who see what to earn on.

```text
/orders create diamond 64 60
/orders create hand 1 2500
/orders create netherite_scrap 16 3 rubies
```

1. The first line: "I buy 64 diamonds at 60 each". The plugin asks to confirm and **freezes 3840** — so a seller is always paid.
2. Someone opens `/orders`, clicks the order and hands over 10 diamonds. They get 600 minus the tax at once, even if the buyer is offline.
3. The 10 diamonds go to the buyer's `/ibmail`. The order still wants 54.
4. Shift+click on your own order closes it: the money for what wasn't delivered returns. The same happens by itself after `duration-hours` (7 days).

- `hand` orders exactly the item in your hand — with its enchantments and name.
- Every map has its own orders. From the hub open them with `/orders anarchy`: you can look and create an order there, but hand items over only on the map itself. The menu has sorting, search and My orders; there is a button in `/ah` too.
- `orders.tax` and `orders.limits` are [permission ladders](#auction-ranks) like in the auction. The tax goes to the treasury.
- An admin (`ibeconomy.orders.admin`) closes any order with Shift+click, the money returns to the buyer.

**The buy orders hologram (1.5.0):** `/ibholo create wanted orders` on a map or `/ibholo create wanted orders anarchy` in the hub. Five orders with the biggest sum, for example "Steve buys 64 × Diamond at 60$", and the number of all orders. A click opens the list. In your own templates: `{orders:5}`, `{orders:total}`, `{orders:map}`.

<p align="center"><img src="images/gallery/1.5.0-holograms.png" alt="Holograms: market prices and buy orders of a map, open from the hub too (1.5.0)" width="800"></p>

<a id="market"></a>
## 32. Market and price history: `/market`

<p align="center"><img src="images/gallery/1.5.0-market-orders-shops.png" alt="Market, buy orders, player shop search, price history and a shop showcase (1.5.0)" width="800"></p>

**The market** — the server buys and sells items at a price that lives: many buy — it rises, many sell — it falls, then it slowly returns to normal. The menu shows the price, the change over a day and a chart; click a good to buy or sell 1, 16, 64 or everything.

```yaml
# shops/exchange-market.yml
goods:
  IRON_INGOT: auto
  DIAMOND: 90
  NETHERITE_INGOT: {price: 900, min-percent: 70, max-percent: 130, step: 32}
```

- `auto` — the base price is the `/sell` price × `market.sell-price-multiplier` (1.65). A number is your own base price.
- An item with its own price in this map's `/shop` is never cheaper on the market (1.6.0): with pearls at 2 200 for 16 in the shop, the market asks 137.50 for one. Selling to the market is at the former price, otherwise mob farms would print money. Switch: `market.shop-floor` or the button in `/ibe editor` → «Market goods».
- `step` — how many items move the price by `market.move-percent` (5%). `min-percent` / `max-percent` — how far it can go from the base.

**Why it doesn't print money:** the buy and sell prices differ by `spread-percent`, so buying and selling right back always loses. The market never sells below the player's own `/sell` price, even with a booster. `daily-sell-limit` caps a player's daily earnings. With the default settings the market sells dearer than the traders buy and buys cheaper than they sell. If you set your own prices, check them against your traders.

**Example.** Iron costs 4 in `/sell`, so its base is 6.60. Players buy 512 ingots for a big build — the price climbs to about 7.28, and those who kept iron sell it for more than usual. A few days later it is back near 6.60.

**Price history** is in the auction: the clock button in `/ah` or `/ah prices diamond`. It shows what items really sold for in 1, 7 and 30 days, and a lot's description shows the usual price per item. Only plain items count, without names and enchantments.

**The market hologram (1.5.0):** `/ibholo create prices market` on a map or `/ibholo create prices market anarchy` in the hub. It shows the price to buy and to sell and an arrow for the day. Your own goods — in the `market` template: `{market:DIAMOND,EMERALD,COAL}`, or `{market:5}` — the five that changed most. A click opens that map's market **even from the hub**: you pay with that map's money and the goods arrive in its `/ibmail`. Selling works only on the map itself, so items of one map can't become money of another. Without a hologram: `/market anarchy`, action `market:anarchy`.

<a id="player-shops"></a>
## 33. Player shops: showcase and search

A shop is still a `[Trade]` sign on a chest ([shop signs](#signs)):

```text
[Trade]
64
diamond
B 500 : S 400
```

`B` — the owner sells 64 diamonds for 500, `S` — buys 64 for 400. New in 1.5.0:

- **Showcase** — the item floats above the chest with its price. An empty shop is not shown. Several signs on one chest take turns.
- `/findshop diamond` — where diamonds are sold on this map: cheap and stocked shops first, with stock, coordinates and distance. `/findshop hand` — for the item in your hand.
- `/myshops` — your shops and how much is left; empty ones first.
- **Server signs** — `[Buy]` and `[Sell]` signs made by admins are in `/findshop` too, marked **Server shop**, with the map and coordinates. Turn off: `player-shops.server-signs: false`. A sign placed before the update joins after one click.

Shops placed before the update join the list when someone clicks their sign for the first time. Teleporting to a shop is off by default, because on PvP maps it would be an escape route:

```yaml
# plugins/IBEconomy/shops/player-shops.yml
player-shops:
  teleport:
    enabled: true
    cooldown-seconds: 60
```

Give players `ibeconomy.findshop.teleport` as well. The plugin looks for a safe place next to the shop.

<a id="sell-chests"></a>
## 34. Seller chest and sell wand

<p align="center"><img src="images/gallery/1.5.0-menus.png" alt="The admin section and the seller chest window (1.5.0)" width="800"></p>

**The seller chest** sells what is inside at `/sell` prices once a minute. Put items in yourself or bring them with hoppers. **The sell wand** sells the contents of any chest you may open with a right-click. Both work only while the owner is online.

`/sellchest` (or the button in `/ibmenu`) opens a window: how it works, how much you can still earn today, and the chest and the wand to buy with a click. `/sellchest info` prints the same limit in chat.

```text
/sellchest
/sellchest buy
/sellwand buy
/sellchest give Steve 2
/sellwand give Steve 100
/sellwand give Steve 0
```

`give` is for admins (`ibeconomy.sellchest.admin`); the number is chests or wand uses, `0` — an unlimited wand.

**The daily limit is hard.** All chests and the wand of a player share it, and there is no "unlimited" on purpose: otherwise an iron farm running overnight would ruin the economy. Items above the limit simply stay in the chest until tomorrow.

```yaml
# plugins/IBEconomy/shops/sell-chests.yml
sell-chests:
  daily-limit:
    default: 10000
    "group.vip": 15000
  chest:
    interval-seconds: 60
    price-percent: 100
    max-per-player: {default: 3, "group.vip": 5}
    price: 25000
```

**Example.** A farm brings 3000 iron ingots a day, 4 each — that is 12000. With a limit of 10000 the chest sells 2500 ingots, 500 wait for the next day. A VIP sells everything.

- Only the owner can open and break the chest, explosions don't damage it. Broken, it drops as a seller chest again.
- **The wand is safe for other players' chests.** In claims (private blocks and WorldGuard regions) it works only for the claim's owner — `wand.claims: owner`. Other values: `members` — members too, `never` — in no claim, `any` — only the protection plugin decides. It also never works on a chest you can't open, on another player's shop or seller chest; both halves of a double chest are checked. The rule applies to admins too.
- **The wand needs the permission** `ibeconomy.sellwand.use`, for buying and for using; by default only operators have it. Example for donors: `/lp group vip permission set ibeconomy.sellwand.use true`.
- Boosters don't raise this income (`use-boosters: false`), and even if you allow them, the limit stays.
- Sale prices are changed in [the editor](#editor) or in `shops/prices.yml`.

<a id="command-costs"></a>
## 35. Paid commands

Take money for commands of **any plugin**: `/home`, `/rtp`, `/fly`, `/repair`... About 60 popular commands are already listed with a price of 0 — that is, free. Set a sum and the command becomes paid.

```yaml
# plugins/IBEconomy/economy/command-costs.yml
command-costs:
  confirm-from: 1000
  commands:
    home: 0
    rtp: 100
    fly: "5 rubies"
    "kit vip": 1000
```

- `100` — the primary currency, `"5 rubies"` — another one, by its file name in `currencies/`.
- `"kit vip"` charges only for `/kit vip`; other kits stay free.
- Other names of the same command are recognised: a price for `tpa` also works for its aliases.
- Not enough money — the command doesn't run. No permission for the command — nothing is charged.
- `confirm-from: 1000` — for an expensive command the plugin first shows the price and asks to repeat it.
- The command's own plugin may refuse after payment (a cooldown, for example); that money is not returned, so don't set high prices for commands with long cooldowns.
- Menu buttons that run a command as the player are not charged: set the price in the menu itself.
- Free for some: `ibeconomy.commandcost.bypass` — everything, `ibeconomy.commandcost.free.home` — one command.

Players see the list with `/cmdprices`. The easiest way to change prices is [the editor](#editor).

<a id="votes"></a>
## 36. Vote rewards

Players vote for your server on server lists and get gifts. You need **Votifier** or **NuVotifier** — it receives votes from the sites. Install it, enter its key and port on the site, and IB Economy connects by itself.

```yaml
# plugins/IBEconomy/game/votes.yml
votes:
  money: 250
  commands: ["ibcase givekey %player% common 1"]
  streak:
    "7": {money: 1500}
    "30": {money: 5, currency: rubies, commands: ["ibcase givekey %player% donate 1"]}
  party: {enabled: true, votes: 50, money: 1000}
  sites:
    - {name: "TopServers", url: "https://example.com/vote/my-server"}
```

- `money` and `commands` — for every vote. `streak` — an extra gift for days in a row. `party` — a shared goal: 50 votes together, and everyone online gets a gift.
- Player offline — the reward waits until they join.
- `/vote` — clickable sites, your votes and streak; `/vote top` — the best.
- **Check without a site:** `/vote test <player>` (permission `ibeconomy.vote.admin`).
- With VotingPlugin installed, `/vote` stays with it.

<a id="auto-balance"></a>
## 37. Auto-balance (off by default)

On an old server money piles up and prices grow. The auto-balance looks once a day how fast the money supply grows, and slightly changes **income**: `/sell` prices, jobs, money for mobs and ore. It never touches players' balances.

```yaml
# plugins/IBEconomy/economy/auto-balance.yml
auto-balance:
  enabled: true
  report-only: true
  target-growth-percent: 1
  max-step-percent: 5
  min-percent: 60
  max-percent: 130
```

**Example.** The goal is 1% growth a day, but money grew by 4%. Tomorrow income is 95%, the day after 90.3%, and so on until growth is back to normal, but never below 60%. If money becomes scarce, income rises up to 130%.

Start with `report-only: true`: for a few days you only get a report (`/autobalance`), nothing changes. If the numbers look right, set `false`. `/autobalance run` — count now, `/autobalance reset` — back to 100%.

<a id="dupe-watch"></a>
## 38. Dupe watch

Duplicated diamonds kill an economy in a day. Every two minutes the plugin counts valuables: inventory, ender chest, shulker boxes and bundles inside them. If a player has gained more than could come from the ground, chests, the auction, traders and shops, the staff sees an alert with coordinates.

```yaml
# plugins/IBEconomy/admin/dupe-watch.yml
dupe-watch:
  interval-minutes: 2
  items:
    DIAMOND: 192
    NETHERITE_INGOT: 16
    ELYTRA: 3
```

The number is how many items "from nowhere" are already suspicious. A diamond block counts as 9 diamonds.

- `/dupecheck` — recent alerts, `/dupecheck <player>` — how many valuables a player has.
- **An alert is a reason to look, not proof.** Items from other plugins' shops and kits can cause one too. The plugin takes nothing away by itself.
- Alerts go to players with `ibeconomy.protection.alerts`. `freeze: true` also freezes the player's money until `/ibe unfreeze`.
- It can't see everything: for example, items duplicated on the ground and then picked up look like an ordinary pickup.
- `mark-items` puts a hidden number on elytras, tridents and netherite gear; two items with one number are certainly a dupe. It is off by default: another plugin that compares whole items may stop recognising a marked one.

<a id="v150-actions"></a>
### Buttons, holograms and NPCs for the new features

```text
[action] orders
[action] orders:anarchy
[action] market
[action] market:anarchy
[action] findshop:diamond
[action] myshops
[action] sellchest
[action] vote
/ibholo set market1 click market
/npc command add ibeconomy open <p> orders
```

The first eight lines are for [custom menus](#custom-menus), then a hologram and a Citizens NPC. The stock `/ibm` and `/ibmenu` get the new buttons by themselves; your old versions are kept in `menus/before-1.5.0/` and `config.yml.before-1.5.0`.

<a id="v150-placeholders"></a>
### Placeholders for the new features

| Placeholder | What it shows |
|---|---|
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Your orders · orders on the map · all orders |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Price of an item, change over a day, buy and sell price |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Your shops · empty ones · all shops |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Seller chest: left today, limit, sold (also `_formatted`, `_short`), number of chests |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Votes · days in a row · shared goal: now, goal, left |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Price of a command · income after auto-balance, % |

For TAB, a scoreboard, holograms and menus. Money ones also take `_formatted` and `_short`. Example:

```text
&f%ibeco_market_diamond% %ibeco_market_diamond_change%
&f%ibeco_orders_mine% / %ibeco_orders_total%
&f%ibeco_sellchest_left_formatted% / %ibeco_sellchest_limit_formatted%
&f%ibeco_votes_party% / %ibeco_votes_party_goal%
&f/home: %ibeco_command_price_home%
```

<!-- 1.5.1 -->
<a id="achievements"></a>
## 39. Achievements: `/achievements` (1.5.1)

One-time goals with a reward, **separate on every map**: what is earned on Anarchy doesn't count on Survival, and nothing counts in the hub. Ten are ready and switched on; the prize comes the moment the goal is reached. The list is in `game/achievements.yml`:

```yaml
achievements:
  diamonds:
    type: mine
    filter: DIAMOND
    target: 100
    icon: DIAMOND
    name: "&bDiamond hunter &7— %target%"
    maps: [survival]
    title: "&b[Miner]"
    reward:
      money: 1500
      items: ["GOLDEN_APPLE:3"]
      commands: ["ibcase givekey %player% rare 1"]
      text: "{key:rare}"
```

- `type` — what counts: `earn-money`, `sell-items`, `sell-money`, `mine`, `kill`, `quest`, `case-open`, `auction-sell`, `auction-buy`, `daily-streak`, `collection`, `contract`. Transfers, player trades and the casino are not earnings. `filter: DIAMOND` counts only that ore, mob or case.
- `reward` — money of this map, `currency`, `items: ["DIAMOND:5"]` and console `commands` (`%player%`, `%map%`); `text` is how the commands are called in the menu. The player is offline or on another map — the money comes at once, items and commands are given when they enter this map.
- `title` — a title: the player puts it on in the menu, and `%ibeco_title%` shows it in chat, tab or above the head through your chat plugin.
- Only what happens after the update counts. `/achievements reset Steve anarchy` starts a player over; `reset-on-wipe: true` starts everyone over after that map's money wipe.

<a id="collections"></a>
## 40. Collections: `/collections` (1.5.1)

Gather a set of items, hand it in (in parts if you like) and get money and a case key. Five ready collections are for Anarchy (raider's kit, ores, the Nether, monsters, the End) and five for Survival (fish, crops, flowers, ores, wood). Your own one, `game/collections.yml`:

```yaml
collections:
  virus-food:
    maps: [virus]
    icon: BREAD
    name: "&6Baker"
    items: ["BREAD:64", "CAKE:4", "PUMPKIN_PIE:16", "COOKIE:64"]
    reward: {money: 800, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- **How it is counted:** nothing by itself. The player opens the collection and presses “Hand in all” (or clicks one item): the items leave the inventory and are counted, extra ones stay. Progress is saved, so 20 today and 44 tomorrow is fine. When everything is handed in, the money and the key come at once. One reward per map. (Achievements are the opposite: they count by themselves and take nothing.)
- **With the mouse:** `/ibe editor` → Collections → New collection. Click items in your inventory — they are added with their amount (you keep them); on an item: click +1, right-click −1, Shift+click — a number, Shift+right-click — remove. On top: the name, the map, the icon, money and the case key. Save — players see it at once. The ready collections are changed, switched off and deleted there too.
- A click on an item hands in only that item, "Hand in all" takes everything that is still needed. Only plain items are accepted — nothing enchanted or renamed is taken by mistake.
- From the hub `/collections survival` shows that map's collections, but items are handed in on the map itself.
- No maps called `anarchy` or `survival` on your server? On the first start the Survival collections are set to every map.

<p align="center"><img src="images/gallery/1.5.1-achievements-collections.png" alt="Achievements and collections (1.5.1)" width="800"></p>

<a id="contracts"></a>
## 41. Server contracts: `/contracts` (1.5.1)

"Hand in 5000 iron in 24 hours": the whole map works together and the reward is split by contribution. Example: the reward is 30000, Alex brought 3000 iron and Steve 2000 — Alex gets 18000, Steve 12000. Those with at least 5% also get the bonus, a case key.

```yaml
# plugins/IBEconomy/game/contracts-settings.yml
contracts:
  iron:
    item: IRON_INGOT
    amount: 5000
    hours: 24
    maps: []
    auto: true
    reward: {money: auto, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

```text
/contracts
/contracts start iron anarchy
/contracts start random
/contracts stop 3
```

- **With the mouse:** `/ibe editor` → Contracts → New contract. Click an item in your inventory, set the amount, hours, reward and map, then "Start now" or "Save as a preset".
- **By themselves:** when a contract ends, an hour later the plugin picks a random preset from `game/contracts.yml` for that map. Off: `contracts.auto.enabled: false`.
- `money: auto` — the `/sell` price × amount × 1.5, so it is always better to bring items here than to sell them.
- Out of time? The part that was handed in is paid (`pay-partial`). A contract stopped by an admin is paid the same way.
- Players: click — hand in 64, Shift+click — everything. `max-share-percent: 40` stops one player from doing the whole contract alone.

**Example: first come, first served.** An admin wants a Sharpness V enchanted book and offers 50,000 for it:

1. Put exactly such a book into your inventory — it is a sample, you keep it.
2. `/ibe editor` → Contracts → New contract → click the book in your inventory.
3. Amount — Shift+click → `1`. Set the hours, the map and the reward `50000`.
4. "Start now". The first player to hand the book in with `/contracts` gets the whole reward.

The item must match exactly: a book with Sharpness V and one more enchantment doesn't fit. The item handed in disappears. Such an item can't be saved as a preset, only started now.

**Want to get the item yourself or pay with rubies?** That's a [buy order](#orders): hold the sample and type `/orders create hand 1 100 rubies`. 100 rubies are taken from you and wait; the first one to bring the same item gets them, and the item comes to your `/ibmail`. Ordinary players can create orders too.

<a id="live-auction"></a>
## 42. Live auction: `/bid` (1.5.1)

Once an hour the server itself puts up a rare lot on a random map where at least two players are online. Bids are seen in chat; the ordinary `/ah` is not affected. Lots are in `shops/live-auction.yml`:

```yaml
lots:
  netherite:
    items: ["NETHERITE_INGOT:2"]
    start: 800
    weight: 8
  rare-key:
    commands: ["ibcase givekey %player% rare 1"]
    name: "{key:rare}"
    icon: TRIPWIRE_HOOK
    start: 1500
    maps: [survival, anarchy]
```

```text
/bid
/bid 1200
/bid start random
/bid start netherite anarchy
/bid stop
```

- The window opens with `/bid` or a click on the hologram: bid buttons (the smallest, +10%, +25%, +50%) and your own sum. You can bid from the hub too (`auction.live.bids-from-hub`): the money is taken from the auction's map, the prize is handed over as soon as the winner enters that map.
- A bid takes the money at once; as soon as someone bids more, it returns. The winner's money goes to the server treasury, so the auction takes money out of circulation.
- A bid in the last 10 seconds extends the auction, nobody wins by a last-second click.
- `weight` — how often a lot comes up (`0` — only by hand), `maps` — where. A lot can be items or commands: a key, a rank, a pet.
- The server went down in the middle? The bid is returned on the next start.

<p align="center"><img src="images/gallery/1.5.1-contracts-auction.png" alt="Contracts, live auction, gifts (1.5.1)" width="800"></p>

<a id="my-stats"></a>
## 43. My stats: `/mystats` (1.5.1)

Where the money came from and where it went: today, 7 or 30 days, with bars and the biggest sources and expenses. Buttons switch the currency and the map. Every single operation is still in `/history`.

- Refunds don't count as income: an outbid bid or a closed buy order only reduces the expense.
- Admins see anyone: `/mystats Steve month anarchy` (`ibeconomy.mystats.others`).

<p align="center"><img src="images/gallery/1.5.1-stats.png" alt="My stats for a day, a week and a month (1.5.1)" width="800"></p>

<a id="gifts"></a>
## 44. Gifts from the donation shop (1.5.1)

Right-click an item in `/donateshop`, or press "Give to a friend" in the purchase window, then pick a player's head or type a name. You pay, the friend gets it.

- The friend is offline — the gift comes on join. The item is tied to a map — it waits there.
- The friend already owns the rank, or the item isn't for their rank — the money returns to the giver.
- Items that can't be gifts: `donation-shop.gifts.not-for-gift: [vip-30]`.

<a id="case-editor"></a>
## 45. Cases with the mouse: `/ibe editor` → Cases (1.5.1)

Every case you already have opens at once; it writes to the same `cases/cases-templates.yml` as the commands. **Example:** open the case → the map button on top → Anarchy → "Own prizes: start empty" → click a netherite ingot in your inventory → the button "+ Money" → `5000`. Anarchy now has its own two prizes, the key and the price stay shared.

- A click on an item in your inventory adds it with its enchantments and name; you keep the item.
- On a prize: click +1, right-click −1 to the weight, Shift+click — another rarity, Shift+right-click — an exact number or delete. The real chance in % is shown at once.
- Buttons on top: money, rank, key, totem, levels, a command. Below: the price without a key and whether a key is needed.
- A new case is made there too; to place it on a block: `/ibcase create spawn1 event`.

**The map button in plain words.** Imagine a case has a sheet with its prizes. Usually there is one sheet for the whole server: the window calls it **“all maps”**. Change it and the prizes change everywhere. If you don't need different prizes on different maps, never touch this button.

But one map can have a sheet of its own. **Example:** the case holds a diamond and an elytra, and on Anarchy you want TNT.

1. Open the case and press the map button until it says “Anarchy”. The frame turns grey: Anarchy has no sheet yet, the same drops there as everywhere.
2. Press “Own prizes for Anarchy: start empty” below. The frame turns purple — this sheet is for Anarchy only.
3. Click TNT in your inventory. Done.

| Where the case is opened | What drops |
|---|---|
| Anarchy | TNT |
| Survival, Virus and all the others | the diamond or the elytra |

The key and the price are the same on every map.

**Remove one prize on one map only.** For example, the golden apple shouldn't drop on Virus but should stay on the other maps:

1. Open the case and press the map button until it says “Virus”.
2. Press the green button below, “Own prizes for Virus: take a copy”. Virus now has the same prizes, but they can be changed separately; the frame turns purple.
3. Shift+right-click the apple → “Delete” (Shift+click).
4. That's all, close the window. **Nothing to save: every click is written at once.** Check: Virus has no apple, “all maps” still has it.

Which button to choose: the **green “take a copy”** — to change or remove a few prizes; **“start empty”** — when the map needs completely different prizes.

**Every button of the case window**

| Button | What it does |
|---|---|
| **Map** | Whose sheet of prizes is open. **All maps** — the same prizes everywhere; a map by name — prizes only there. Click — the next one, after the last “all maps” again |
| **Own prizes: take a copy / start empty** (grey frame) | Gives the map its own sheet: with the same prizes, to change a few, or an empty one. While it is empty, the same drops as everywhere |
| **The same prizes as everywhere again** | Shift+click deletes this map's own sheet |
| **+ Money, + Rank, + Key, + Totem, + Levels, + Command** | Adds a prize that isn't an item; type the value in chat: `500`, `25 rubies`, `7d`. A command may have a name after a line: `give %player% diamond 5 \| &b5 diamonds` |
| **A prize** | The weight and the real chance: the weights 60 + 30 + 10 give 60%, 30% and 10% |
| **Price without a key** | What it costs to open without a key. `0` — not for money |
| **Opens with a key: on** | A key opens the case, and money too if there is a price |
| **Opens with a key: off** | Keys don't fit at all: only money or free by the timer (`free-every-hours`) |

<p align="center"><img src="images/gallery/1.5.1-case-editor.png" alt="The editor and cases with the mouse (1.5.1)" width="800"></p>

<a id="doctor"></a>
## 46. Checking the settings: `/ibe doctor` (1.5.1)

Reads your settings and tells what is wrong and how to fix it. **It changes nothing.** Also a button in the editor.

- Money loops: an item is bought cheaper than it sells, on every map, between NPC traders, menus and `/sell` — and through crafting too.
- Worlds that belong to no map, wrong map names in lists, broken yml files with the line number.
- Case prizes and rewards that don't work: a missing key, rank, currency, item or command.

<a id="shop-import"></a>
## 47. Shops from ShopGUI+ and EconomyShopGUI (1.5.1)

Put their folder into `plugins/` (the plugin itself may be removed) and run the command: first a preview, nothing is written until you confirm. Every section becomes a page menu in `menus/`, plus one menu with all sections.

```text
/ibe import shopgui
/ibe import economyshopgui
/ibe confirm
/ibmenus open shopgui
```

- Prices are recalculated for one item and rounded against the player. Goods that sell for more than they cost are listed in red — fix them before opening the shop.
- Enchanted and named items, potions, spawners and commands are skipped and listed.
- Your `prices.yml`, traders and menus stay as they are. To open the shop with `/shop`, add `command: shop` to `menus/shopgui.yml`.

<a id="web-manage"></a>
## 48. Managing from the site and the Discord report (1.5.1)

**Both are off by default.** `web-panel.manage.enabled: true` adds the page "Manage" to the web panel: give or take money, change `/sell` prices, switch features.

- Anyone who learns the token could change the economy: keep the panel behind HTTPS or a firewall. `max-amount` limits one operation.
- Every action is written to `admin-actions.log` with the IP address and appears in a player's `/history`.

**Daily report** (`daily-report.enabled: true`, needs the Discord webhook): once a day — how much money there is, how much was created and destroyed, the main sources and the richest players. `/ibe report` shows it now, `/ibe report discord` sends it.

<a id="wipe-schedule"></a>
## 49. Scheduled money wipe (1.5.1)

**Off by default. It resets balances, not worlds or items.** It is the same wipe as `/ibe reset`: a backup, the season saved to the hall of fame (the hologram of past seasons keeps working), the reset, and only then the prizes for the best.

```yaml
# plugins/IBEconomy/admin/wipe-schedule.yml
wipe-schedule:
  enabled: true
  when: "monthly 1 18:00"
  maps: [anarchy]
  warn-minutes: [1440, 60, 10, 1]
  rewards:
    1: {money: 5000, commands: ["ibcase givekey %player% donate 1"], text: "{key:donate}"}
    2: {money: 3000}
    3: {money: 1500}
```

- Players are warned a day, an hour, 10 minutes and a minute before (`warn-minutes`).
- Money can't be carried through: orders, bids, term deposits and bounties are returned first and reset with the rest, and banknotes of that map written before the wipe stop working (`seasons.clear-frozen`). It works for a manual `/ibe reset` too.
- The server was off at that hour — the wipe is done if less than 6 hours passed, otherwise it waits for the next date.
- Try it first on a copy of the server. The date is shown by `%ibeco_wipe_date%` and `%ibeco_wipe_time%`.

<a id="v151-files"></a>
## 50. Files in folders, holograms, placeholders

Since 1.5.1 the plugin's files are sorted into folders. **They move by themselves** on the first start, nothing inside changes; `FILES.txt` in the plugin folder tells what is where.

**Nothing to do by hand and nothing gets lost.** You replace the jar and start the server; the plugin creates the folders and puts every file into its place. Your prices, traders, cases, kits, holograms and any lines you edited stay exactly as you wrote them — only the place changes. Balances (`data.db`), `config.yml`, `currencies/`, `lang/` and `menus/` don't move at all. From now on edit the files in the new places.

```text
plugins/IBEconomy/
  config.yml  currencies/  lang/  menus/
  shops/      prices.yml  shop.yml  traders.yml  traders-templates.yml  exchange-market.yml  live-auction.yml
  cases/      cases.yml  cases-templates.yml
  holograms/  holograms.yml  holograms-templates.yml  statues.yml
  game/       kits.yml  achievements.yml  collections.yml  contracts.yml  goals.yml  mines.yml
  events/     airdrop.yml  secret-trader.yml  contests.yml  boss.yml  courier.yml   (1.6.0)
  pvp/        arenas.yml  duels.yml  combat.yml   (1.6.0)
  data/
  backups/
```

A file put into the old place by an old guide is moved too. If the file is in both places, the new one is used and the console says so. To go back to 1.5.0, restore a copy of the folder.

New holograms and buttons. In the hub add a map — the hologram shows and opens that map:

```text
/ibholo create ct contracts anarchy
/ibholo create ac achievements survival
/ibholo create la liveauction
/ibholo create b1 button collections:survival
/npc command add ibeconomy open <p> contracts:anarchy
[action] achievements   [action] collections:survival   [action] contracts   [action] liveauction   [action] mystats
```

<p align="center"><img src="images/gallery/1.5.1-holograms.png" alt="Holograms: contracts, achievements, live auction (1.5.1)" width="800"></p>

| Placeholder | What it shows |
|---|---|
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Achievements done and how many there are; a map at the end — that map |
| `%ibeco_title%` · `%ibeco_title_<map>%` | The chosen title |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | The first running contract: item, done, amount, percent, time, reward, your part (`mine`) |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | The live auction: lot, bid, leader, time, map, time to the next one |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Money for a day, week or month: `in`, `out`, `net` (also `_formatted`, `_short`) |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | The date of the next scheduled wipe and the time to it |

<a id="all-lists"></a>
## 51. All commands, permissions and placeholders

The full lists of the plugin in one place.

<details>
<summary><b>Player commands</b></summary>

| Command | Aliases | What it does | Permission |
|---|---|---|---|
| `/balance [player] [currency]` | `bal`, `money` | Balance on the current map; with a currency, on every map | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <player> <amount> [currency]` | | Transfer. Large amounts ask for confirmation | `ibeconomy.pay` |
| `/pay * <amount>` | | Pay every online player | `ibeconomy.pay.all` |
| `/baltop [currency] [map] [page] [text]` | `balancetop`, `moneytop` | Richest players (menu or chat). Any order: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — in chat instead of the menu | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Accept or refuse transfers | `ibeconomy.paytoggle` |
| `/withdraw <amount> [currency]` | `banknote` | Write a banknote | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <amount\|all>\|upgrade\|info]` | | Bank; without arguments opens the menu | `ibeconomy.bank` |
| `/exchange <from> <to> <amount> [map]` | `convert` | Exchange currencies | `ibeconomy.exchange` |
| `/payrequest <player> <amount> [currency]` | `requestmoney` | Ask a player to pay (clickable Pay / Decline) | `ibeconomy.payrequest` |
| `/history [currency] [page] [pay\|bank\|shop\|earn\|game\|admin\|other] [chat]` | `transactions` | Own operation history in a menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Shared accounts: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Command of an extra currency (set in its file) | `ibeconomy.balance` |
| `/withdraw <amount> [currency] <player>` | | Personal banknote: only that player can cash it | `ibeconomy.banknote.personal` |
| `/loan [take <amount>\|repay [amount\|all]]` | `credit` | Loan | `ibeconomy.loan` |
| `/termdeposit [open <plan> <amount>\|close <id>]` | `term` | Term deposits | `ibeconomy.termdeposit` |
| `/ibmenu` · `/ibmenu admin` | — | Main menu with every feature (a window on 1.21.6+, a chest otherwise) · Admin section of the main menu | `ibeconomy.menu` · `ibeconomy.menu.admin` |
| `/ibmenus [open <menu> [player]\|list\|reload]` | `cmenu` | Custom menus from `menus/`: open, list, reload | `ibeconomy.menus.admin` |
| `/jobs [join\|quit <job>]` | `job` | Jobs: menu, join, quit | `ibeconomy.jobs` |
| `/booster [buy <id>]` · `/booster give\|clear <player>` | `boosters`, `boost` | Earning boosters: menu, buy; admin give/clear | `ibeconomy.booster` · `ibeconomy.booster.admin` |
| `/ibstatue podium\|set\|move\|remove\|list` | `ibstatues` | Top statues: podium, set, move, remove, list | `ibeconomy.statues.admin` |
| `/ibkit [kit]` | — | Claim a kit; without a name — your kits and cooldowns | `ibeconomy.kit` |
| `/ibkits list\|give\|reset\|reload\|import` | `joinkits` | Kits: list, give, reset, reload, import cmi | `ibeconomy.kits.admin` |
| `/daily` | `reward` | Daily reward | `ibeconomy.daily` |
| `/lottery [buy [count] [map]]` | `lotto` | Lottery | `ibeconomy.lottery` |
| `/bounty [list\|set <player> <amount>\|<player>]` | `hunt` | Bounties | `ibeconomy.bounty` |
| `/casino [<game>\|stats [player]]` | | The casino menu: nine games, a click opens one; `stats` — your results | `ibeconomy.casino` |
| `/coinflip [<amount> [heads\|tails]]` · `<player> <amount>` · `accept\|deny <player>` · `cancel` · `toggle` · `stats` | `cf` | Coin flip: a board of bets and challenges | `ibeconomy.casino.coinflip` |
| `/jackpot [amount]` · `/rps <player> <amount>` · `accept\|deny <player>` | `jp` | Jackpot (a shared pot), rock-paper-scissors | `ibeconomy.casino.jackpot`, `.rps` |
| `/crash [amount [auto]]` · `cashout` · `/roulette [<red\|black\|green> <amount>]` | | Crash, roulette | `ibeconomy.casino.crash`, `.roulette` |
| `/mines [amount [mines]]` · `/tower [amount [easy\|medium\|hard]]` · `/blackjack [amount]` | `bj` | Mines, tower, blackjack against the server | `ibeconomy.casino.mines`, `.tower`, `.blackjack` |
| `/sell [hand\|all\|<item>]` · `/worth [item]` | | Sell items to the server, see prices | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop [map\|shop [map]]` | `dshop` | Donation shop | `ibeconomy.shop` |
| `/subscriptions` | `subs` | Own recurring payments | `ibeconomy.subscriptions` |
| `/coins withdraw <amount>` · `deposit [hand\|all]` | `coin` | Physical coins | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <amount>]` | `cbank` | Clan bank (withdraw: leader only) | `ibeconomy.clanbank` |
| `/pay` |  | Without arguments: menu with online players' heads → amount → confirmation | `ibeconomy.pay` |
| `/trade <player>` · `accept` · `deny` | `ibtrade` | Safe trade of items and money | `ibeconomy.trade` |
| `/halloffame <map> [season]` · `/baltop <map> season [n]` | `hof`, `seasons` | Top players of past seasons | `ibeconomy.halloffame` |
| `/mapmoney [<from>] <to> <amount>` | `movemoney` | Move your own money to another map (fee, one way) | `ibeconomy.mapmoney` |
| `/realty [list\|buy\|rent\|extend\|my\|info\|sell\|tp] <region>` | `estate`, `houses` | Buy or rent WorldGuard regions | `ibeconomy.realty` |
| `/goal` · `give <goal> <amount>` | `goals`, `crowdfund` | Server goals | `ibeconomy.goal` |
| `/referral <player>` | `ref`, `invitedby` | Name who invited you | `ibeconomy.referral` |
| `/insurance [buy <days>]` | `insure` | Insurance against death loss | `ibeconomy.insurance` |
| `/lend <player> <amount> <percent> <days>` · `accept` · `deny` · `repay` · `list` | `p2ploan` | Loans between players | `ibeconomy.lend` |
| `/promo <code>` | `promocode` | Redeem a promo code | `ibeconomy.promo` |
| `/ibcase [keys\|history]` | `cases`, `crates` | Your case keys and last prizes | `ibeconomy.case.use` |
| `/ah` | `auction` | The auction of your map (menu) | `ibeconomy.auction` |
| `/ah sell <price> [amount] [currency]` · `/ah bid <start> [currency]` | | List the item in your hand · an auction with bids | `ibeconomy.auction` |
| `/ah player <name>` · `/ah search <text>` · `/ah my` · `/ah help` | | A player's lots · search · your lots · help | `ibeconomy.auction` |
| `/ibmail` · `/ibmail send <player> [note]` | `mail`, `parcels` | Mailbox · send the item in your hand | `ibeconomy.auction` |
| `/orders [map]` · `/orders create <item\|hand> <amount> <price> [currency]` · `my` · `search <text>` | `order` | Buy orders: menu · create · yours · search | `ibeconomy.orders` |
| `/market [map]` · `/market buy <item> <n>` · `/market sell <item> <n\|all>` |  | Market with charts · buy · sell | `ibeconomy.market` |
| `/clan` · `create <name> <tag>` · `list` · `join` · `leave` · `invite` · `accept` · `deny` · `kick` · `role` · `transfer` · `bank` · `chest` · `home` · `sethome` · `delhome` · `chat` · `tag` · `levels` · `settings` · `rename` · `desc` · `log` · `top` · `disband` · `base` · `tasks` · `boost` · `salary` · `bonus` · `ally` · `unally` · `war` · `fame` | `clans` | Clans: menu, creating, joining, roles, bank, storage, home, tag, tops | `ibeconomy.clan` |
| `/cc [text]` | `clanchat` | Clan chat | `ibeconomy.clan` |
| `/ac <text>` | — | Message to the clan and its allies | `ibeconomy.clan` |
| `/dmarket [map]` · `player` · `search` · `my` | `rubymarket` | Donation market: items for rubies | `ibeconomy.dmarket` |
| `/dmarket sell <price> [amount]` |  | List the item in hand for rubies | `ibeconomy.dmarket` |
| `/topkills [day\|week\|wipe\|all] [map\|server]` · `/toponline` | `killtop`, `playtop` | Top kills · top playtime | `ibeconomy.playertops` |
| `/ah prices [item]` |  | Auction price history | `ibeconomy.auction` |
| `/findshop [item\|hand]` · `/myshops` | `shops` | Find a shop on your map · your shops | `ibeconomy.findshop` |
| `/sellchest` · `/sellchest buy` · `/sellwand buy` |  | Your limit and chests · buy a chest or a wand | `ibeconomy.sellchest` |
| `/cmdprices` |  | Paid commands and their prices | `ibeconomy.commandcost.list` |
| `/vote` · `/vote top` |  | Vote sites, your votes · top voters | `ibeconomy.vote` |
| `/achievements [map]` | `ach` | Goals with rewards on your map | `ibeconomy.achievements` |
| `/collections [map]` | `collection` | Collections of your map: hand items in | `ibeconomy.collections` |
| `/contracts [map]` | `contract` | Server contracts of your map | `ibeconomy.contracts` |
| `/bid` · `/bid <amount>` | `liveauction` | The live auction: open, bid | `ibeconomy.auction.live` |
| `/mystats [day\|week\|month] [map]` | `moneystats` | Your income and expenses with bars | `ibeconomy.mystats` |
| `/quests` | `tasks` | Daily and weekly quests | `ibeconomy.quests` |
| `/path [map]` (1.5.7) | `newbie` | The newbie path: steps and rewards | `ibeconomy.path` |
| `/moveitems [map]` (1.5.8) | `itemmove` | Moving items between Anarchies | `ibeconomy.moveitems` |
| `/arena [id]` (1.6.0) | | the window of arenas; `/arena pvp-1` — straight into this one | `ibeconomy.arena` |
| `/arena leave` (1.6.0) | | leave the arena | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` (1.6.0) | | the top of arena fighters | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | | the same as `/arena`: the window of arenas; `/pvp pvp-1` — straight into this one, `/pvp leave` — out | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` (1.6.0) | | duels: the window or a challenge at once | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | | a duel with the server's kit: own things are put away and come back | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | | a duel for money with own things, both keep the inventory | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | | a duel for everything: the stake and the loser's whole inventory | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` (1.6.0) | | accept a challenge, refuse it | `ibeconomy.duel` |
| `/duel test [arena]` (1.6.0) | | an admin tries the duel arena alone: the points and the sidebar, no stakes; `/arena leave` — out | `ibeconomy.admin` |
| `/pvpmode` (1.6.0) | | whether you are in a fight, the newbie protection | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` (1.6.0) | | turn PvP off and on for yourself | `ibeconomy.pvp.toggle` |
| `/mapevents` (1.6.0) | | events of the map: what is on and when the next one is | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` (1.6.0) | | start or stop an event | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` (1.6.0) | | teleport to the place, about 10 blocks from it | `ibeconomy.mapevents.admin` |
| `/contest` (1.6.0) | | the current contest and your score | `ibeconomy.contest` |
| `/courier` (1.6.0) | | take a parcel | `ibeconomy.courier` |
| `/battleitems` (1.6.0) | | the list of battle items and their recipes | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` (1.6.0) | | give a battle item to a player | `ibeconomy.battleitems.admin` |
| `/trap` (1.6.0) | | the recipe and how to use the trap | `ibeconomy.trap` |
| `/trap give <player> [amount]` (1.6.0) | | give the trap to a player | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` (1.6.0) | | bring a full copy back; cancel it | `ibeconomy.admin` |
| `/ibe restore mysql [name]` (1.6.0) | | bring the files back from the copy in MySQL; without a name — the list | `ibeconomy.admin` |
| `/pass` | `battlepass` | Season pass | `ibeconomy.pass` |
| `/events` | `ecoevents` | Economy events: running, schedule, bonuses | `ibeconomy.events` |
| `/ah <map>` · `/quests <map>` · `/pass <map>` | | Open that map's auction, quests, pass (from the hub too) | |

</details>

<details>
<summary><b>Admin commands</b></summary>

| Command | What it does |
|---|---|
| `/eco give\|take\|set <player> <amount> [currency] [map]` | Change a balance. Add `order:<id>` for donation stores: the same order is never delivered twice |
| `/eco reset <player> [currency] [map]` | Reset a player to the starting balance |
| `/eco history <player> [pay\|bank\|shop\|earn\|game\|admin] [page] [currency]` | Operation history |
| `/eco audit [24h] [pay\|bank\|shop\|earn\|game\|admin\|other] [>sum] [currency] [page]` (1.6.2) | The latest operations of **every player**: for a time, of one kind (`pay` `bank` `shop` `earn` `game` `admin` `other`), from a sum. A click opens the player's history |
| `/eco audit top [24h] [currency]` (1.6.2) | Who has received the most money from the server |
| `/rubies give\|take\|set <player> <amount>` | The same for an extra currency |
| `/ibeconomy reload` | Reload config, currencies and texts |
| `/ibeconomy info` · `currencies` · `groups` | Status, currency list, map list |
| `/ibeconomy network` | The network: which servers are running |
| `/ibeconomy reset <currency> <map\|all> <amount> [--force]` | Wipe a currency on a map. Protected currencies need `--force` |
| `/ibeconomy startbalance <currency> <map> <amount\|default>` | Starting balance for new players on a map |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Import balances (CMI, XConomy and TNE from their SQLite database) |
| `/ibeconomy import sqlite` | Move everything from `data.db` to MySQL |
| `/contracts start <preset\|random> [map]` · `/contracts stop <id>` · `/bid start <lot\|random> [map]` · `/bid stop` · `/achievements reset <player> [map]` | Start or stop a contract, a live auction; reset achievements |
| `/ibeconomy doctor` · `/ibeconomy report [discord]` · `/ibeconomy import shopgui\|economyshopgui` | Check the settings; the economy report; import shops |
| `/ibeconomy hide\|unhide <player>` | Hide a player from the top |
| `/ibeconomy players` | Admin menu: players → balances, click to give or take; ← Back returns to the player list; the map button picks where dollars go (never the hub) |
| `/ibeconomy menu` (1.6.2) | Open the menu of the map you are on, the same as `/ibm` |
| `/ibeconomy update` | Check for a new version right now |
| `/ibeconomy welcome [player]` | Show the join greeting |
| `/ibeconomy backup` · `backups` · `restore <file>` | Backups |
| `/ibeconomy freeze\|unfreeze <player>` · `frozen` | Protection: freeze a player's money |
| `/ibeconomy confirm` · `cancel` | Confirm or cancel a wipe, import or restore |
| `/eco undo <id>` | Undo an operation (the `#id` from `/eco history`); a transfer is returned to the sender. `/eco undo <player>` shows the player's latest operations; lines in `/eco history` are clickable |
| `/eco stats [days]` | Economy statistics: totals, money created and removed by type |
| `/treasury` · `give <player> <amount> [currency] [map]` · `take <amount> [currency] [map]` · `add <amount> [currency] [map]` | Server treasury |
| `/toprewards` | Top rewards: periods, prizes, time left |
| `/toprewards payout <period>` | Pay the top rewards now and start a new period |
| `/ibtrader holo <id\|all> <setting> <value>` · `/ibcase holo` · `/ibstatue holo` | The label above a placed NPC, case or statue |
| `/clanadmin list \| info \| rename \| leader \| kick \| xp \| bank \| vault \| log \| freeze \| delete \| spy \| base <tag> [remove] [map] \| point create\|delete\|list` | Manage any clan |
| `/privat` · `info` · `add\|remove <player>` · `list` · `view` · `menu` · `toggle` | Block privates |
| `/privat repair` · `upgrade` · `shield <hours>` · `hide` · `holo [on\|off]` · `effects` · `shop` · `sethome` | Private: repair, shield, hidden private, effects, shop |
| `/phome [n]` · `/privat home [n]` | Teleport to your private |
| `/privat give <player> <type> [amount]` · `delete` · `list <player>` · `cleanup [180] [map] [confirm]` | Admin: privates |
| `/lottery draw` | Draw the lottery now |
| `/loan info <player>` · `forgive <player>` | See or forgive a player's loan |
| `/ibeconomy open <player> <action>` | Open a menu for a player: `bank`, `top`, `shop`, `daily`, `lottery`, `realty`, `exchange`, `trader:<id>`, `case:<id>`, `casino:<game>`, `command:...` and more (NPC of other plugins, buttons) |
| `/ibholo create [name] <template> [argument]` · `templates` · `set` · `text` · `move` · `delete` · `list` · `refresh` | Holograms from 67 templates: tops, mine, goal, lottery, treasury, event, info board, personal balance, buttons; animations, size, background, click action (also `/ibe holo`) |
| `/ibtrader create <id> [preset\|mob] [map]` · `presets` · `additem` · `addcommand` · `addtrade` · `set` · `move` · `list` · `info` · `open` · `delete` | NPC traders: shop for money, villager window, clerks that open menus |
| `/ibcase create <id> <template> [map]` · `delete` · `list` · `templates` · `givekey <player> <template> [n] [virtual\|item]` · `takekey` · `givetotem` · `additem` · `open` · `addprize` · `template create\|set\|map\|removeitem\|delete\|info` | Cases: place on a block, give keys and totems, add prizes |
| `/slots create <id>` · `delete <id>` · `list` | Slot machines: the block you look at becomes a machine |
| `ibtopup <player> <amount> [payment-id]` | Donation top-up from the console or a website; the same payment id is never delivered twice |
| `/ibeconomy reset ...` (1.2.0) | Before the wipe: a backup of all balances and the map's top saved as a season |
| `/realty add <region> sale <price> [currency] [world]` · `add <region> rent <price> <days> ...` · `remove\|free <region>` · `cleanup [180] [map] [confirm]` | Put WorldGuard regions on the market, take them off, evict |
| `/ibmine wand\|pos1\|pos2\|create <name> [ore...\|copy]\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Refilling mines |
| `/goal create <id> <amount> [name]` · `addcmd <id> <command>` · `clearcmd` · `delete` · `reset <goal>` | Start a server goal from the game (game/goals.yml), add commands, delete, start again |
| `/ah admin list [player]` · `/ah admin remove <id>` · `/ah admin clear <player>` | Auction lots: list · remove one · remove all of a player |
| `/pass addxp <player> <xp>` | Give season pass XP |
| `/ibe setup` · `/ibe editor` · `/ibe language <auto\|ru\|en…>` | Setup wizard · editor |
| `/ibe search <word>` · `/ibe find` (1.5.7) | Search the settings |
| `/path start\|stop [player]` (1.5.7) | Start the path anew or take it away |
| `/sellchest give <player> [n]` · `/sellwand give <player> [uses]` | Give a seller chest · a wand (0 uses — unlimited) |
| `/vote test <player>` | Test vote |
| `/autobalance` · `run` · `reset` | Auto-balance: report · count now · back to 100% |
| `/dupecheck` · `/dupecheck <player>` | Dupe alerts · a player's valuables |

`/ibeconomy` can also be written as `/ibe` or `/ibeco`. Every admin action is written to `admin-actions.log`.

</details>

<details>
<summary><b>All permissions</b></summary>

| Permission | Default | Meaning |
|---|---|---|
| `ibeconomy.balance` | everyone | `/balance` |
| `ibeconomy.balance.others` | everyone | See other players' balances |
| `ibeconomy.pay` | everyone | `/pay` |
| `ibeconomy.baltop` | everyone | `/baltop` |
| `ibeconomy.paytoggle` | everyone | `/paytoggle` |
| `ibeconomy.banknote` | everyone | `/withdraw` |
| `ibeconomy.bank` | everyone | `/bank` |
| `ibeconomy.exchange` | everyone | `/exchange` |
| `ibeconomy.payrequest` | everyone | `/payrequest` |
| `ibeconomy.history` | everyone | `/history` |
| `ibeconomy.account` | everyone | `/account` |
| `ibeconomy.pay.all` | op | `/pay *` |
| `ibeconomy.eco` | op | `/eco` and admin subcommands of currency commands |
| `ibeconomy.eco.history` | op | `/eco history` |
| `ibeconomy.eco.audit` | op | `/eco audit` (1.6.2) |
| `ibeconomy.admin` | op | `/ibeconomy` and everything above |
| `ibeconomy.protection.alerts` | op | Receive protection alerts |
| `ibeconomy.protection.bypass` | nobody | Never frozen automatically |
| `ibeconomy.bypass.tax` | nobody | No transfer tax |
| `ibeconomy.bypass.cooldown` | nobody | No transfer cooldown |
| `ibeconomy.bypass.playtime` | op | Can send money before `pay.min-playtime-minutes` |
| `ibeconomy.top.exempt` | nobody | Never shown in the top |
| `ibeconomy.banknote.personal` | everyone | Personal banknotes |
| `ibeconomy.loan` · `termdeposit` · `daily` · `lottery` · `bounty` · `coinflip` | everyone | 1.1 player commands |
| `ibeconomy.sell` · `worth` · `shop` · `subscriptions` · `coins` · `clanbank` | everyone | 1.1 player commands |
| `ibeconomy.eco.undo` · `eco.stats` | op | `/eco undo`, `/eco stats` |
| `ibeconomy.treasury` · `treasury.manage` | op | View and manage the treasury |
| `ibeconomy.loan.admin` · `lottery.admin` | op | `/loan info\|forgive`, `/lottery draw` |
| `ibeconomy.open` | op | `/ibeconomy open` |
| `ibeconomy.tax.exempt` | nobody | No wealth tax |
| `ibeconomy.deathloss.exempt` | nobody | No money loss on death |
| `ibeconomy.bounty.exempt` | nobody | Cannot be targeted by bounties |
| `ibeconomy.bypass.paylimit` | nobody | No daily transfer limit |
| `ibeconomy.daily.vip` · `daily.premium` | nobody | Daily reward multipliers (`daily.multipliers`, any permission can be added) |
| `ibeconomy.trade` | everyone | `/trade` |
| `ibeconomy.sign.use` | everyone | Use shop signs |
| `ibeconomy.sign.create.trade` | everyone | Create your own `[Trade]` sign |
| `ibeconomy.sign.create.buy` · `sign.create.sell` | op | Create server `[Buy]` and `[Sell]` signs |
| `ibeconomy.sign.create.sellall` | op | Create `[SellAll]` signs (sell everything with one click) |
| `ibeconomy.sign.admin` | op | Open and break other players' shop chests and signs |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.trader.admin` | op | `/ibtrader` |
| `ibeconomy.trader.remote` | false | 1.4.8: open traders from menu buttons without walking to the NPC (`…remote.<shop>` — one shop) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.trader.use` | everyone | Trade with NPC traders |
| `ibeconomy.case.admin` | op | `/ibcase` |
| `ibeconomy.case.use` | everyone | Open cases |
| `ibeconomy.casino` · `casino.<game>` | everyone | The casino menu and each game (`coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`); the old `ibeconomy.coinflip` still works |
| `ibeconomy.casino.admin` | op | `/slots create\|delete` |
| `ibeconomy.casino.unlimited` | nobody | No daily play limit in the casino |
| `ibeconomy.jobs.vip` | nobody | More jobs at once |
| `ibeconomy.dupewatch.bypass` | nobody | Not checked by the dupe watch |
| `ibeconomy.update.notify` | op | Told on join about a new IB Economy version |
| `ibeconomy.topup` | nobody | `ibtopup` from a player (only with `donations.console-only: false`); the console never needs it |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | everyone | 1.2.0 player commands and earnings |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free\|cleanup`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | everyone | `/toprewards` (1.2.1) |
| `ibeconomy.clan` | everyone | `/clan`, `/cc` — clans and clan chat |
| `ibeconomy.clan.admin` | OP | `/clanadmin` — manage any clan, read clan chats |
| `ibeconomy.dmarket` | everyone | `/dmarket` — donation market |
| `ibeconomy.playertops` | everyone | `/topkills`, `/toponline` — top kills and top playtime |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | everyone | privates, `/phome` |
| `ibeconomy.privat.admin` | op | give, delete, open and break any private |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | nobody | more privates: `privat.limit.5` — 5 per map |
| Any permission from `playtime-rewards.rewards.<name>.permission` (example `ibeconomy.reward.vip`) | nobody | That playtime reward (the biggest one wins with `mode: best`) |
| `ibeconomy.earn.vip` | nobody | Bonus to mob and ore money (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | nobody | Not checked by alt protection |
| `ibeconomy.realty.unlimited` | nobody | No limit on owned regions |
| `ibeconomy.referral.late` | nobody | `/referral` after `claim-within-minutes` |
| `ibeconomy.auction` | everyone | `/ah` and `/ibmail` |
| `ibeconomy.auction.admin` | op | `/ah admin` |
| `ibeconomy.orders.admin` | op | Close other players' orders |
| `ibeconomy.findshop.teleport` | op | Teleport to a shop from `/findshop` |
| `ibeconomy.sellchest` | everyone | Buy and use the seller chest and wand |
| `ibeconomy.sellwand.use` | operators | Buy and use the sell wand |
| `ibeconomy.sellchest.admin` | op | Give, open and break any seller chest |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | false | All paid commands free · one command free |
| `ibeconomy.vote.admin` · `ibeconomy.autobalance` · `ibeconomy.dupewatch` | op | Test votes · auto-balance · dupe watch |
| `ibeconomy.achievements` · `ibeconomy.collections` · `ibeconomy.contracts` · `ibeconomy.auction.live` · `ibeconomy.mystats` | everyone | Commands of 1.5.1 for players |
| `ibeconomy.contracts.admin` · `ibeconomy.achievements.admin` · `ibeconomy.mystats.others` | op | Contracts, resetting achievements, other players' stats |
| `ibeconomy.quests` | everyone | `/quests` |
| `ibeconomy.path` | everyone | `/path` |
| `ibeconomy.moveitems` | everyone | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | nobody | `/moveitems`: no daily limit, nobody has it |
| `ibeconomy.arena` | everyone | arenas: enter, leave, the top |
| `ibeconomy.arena.bypass` | nobody | walk into a closed arena without the entrance |
| `ibeconomy.duel` | everyone | duels for a stake |
| `ibeconomy.pvp` | everyone | `/pvpmode`: the fight and the newbie protection |
| `ibeconomy.pvp.toggle` | nobody | `/pvpmode on` and `/pvpmode off`, `toggle.enabled` is needed too |
| `ibeconomy.combat.bypass` | admins | commands work during a fight |
| `ibeconomy.mapevents` | everyone | the window of events |
| `ibeconomy.mapevents.admin` | admins | `/mapevents start`, `stop` and `tp`, the "Teleport" button in the chat |
| `ibeconomy.contest` | everyone | the contest window |
| `ibeconomy.courier` | everyone | take parcels |
| `ibeconomy.battleitems` | everyone | craft, see and use battle items |
| `ibeconomy.battleitems.admin` | admins | give battle items |
| `ibeconomy.trap` | everyone | craft, see and use the trap |
| `ibeconomy.trap.admin` | admins | give the trap |
| `ibeconomy.pass` | everyone | `/pass` |
| `ibeconomy.pass.admin` | op | `/pass addxp` |
| `ibeconomy.events` | everyone | `/events` |

`ibeconomy.protection.alerts` (op) also gets alt alerts; `ibeconomy.tax.exempt` also frees from income tax.

All 1.1 admin permissions are included in `ibeconomy.admin`. LuckPerms examples: `/lp group default permission set ibeconomy.coinflip false` (turn a command off for players), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Regular players cannot change other players' balances: every command that does needs `ibeconomy.eco` or `ibeconomy.admin`.

**Hiding admins from the top.** Give a player or a group `ibeconomy.top.exempt` and they disappear from every top: `/baltop`, the top menu, the top placeholders and the web panel. Their money is not touched, and their own balance commands work as before. Example for LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Take the permission away (or set it to `false`) and the player is back in the top as soon as they join or open `/baltop`. Note: `*` includes this permission too, so an owner with `*` is hidden; to stay in the top, set it explicitly: `/lp group owner permission set ibeconomy.top.exempt false`.

</details>

<a id="all-placeholders"></a>

<details>
<summary><b>All placeholders</b></summary>

| Placeholder | Value | Example |
|---|---|---|
| `%ibeco_balance%` | Primary currency on the current map | `%ibeco_balance%` → 1500.5 |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` | `%ibeco_balance_formatted%` → 1 500.50$<br>`%ibeco_balance_short%` → 1.5k$ |
| `%ibeco_balance_<currency>%` | Another currency, e.g. `%ibeco_balance_rubies%` | `%ibeco_balance_rubies%` → 25<br>`%ibeco_balance_rubies_formatted%` → 25♦ |
| `%ibeco_balance_<currency>_<map>%` | Balance on a given map | `%ibeco_balance_dollars_anarchy_formatted%` → 3 120.00$ |
| `%ibeco_top_<currency>_<n>_name%` · `_value` · `_value_formatted` | Place `n` in the top | `%ibeco_top_dollars_1_name%` → Steve<br>`%ibeco_top_dollars_1_value%` → 98000<br>`%ibeco_top_dollars_1_value_formatted%` → 98 000.00$ |
| `%ibeco_top_<currency>_position%` | The player's place | `%ibeco_top_dollars_position%` → 4 |
| `%ibeco_currency_<currency>_symbol%` · `_name` · `_plural` | Currency names | `%ibeco_currency_dollars_symbol%` → $<br>`%ibeco_currency_dollars_name%`<br>`%ibeco_currency_dollars_plural%` |
| `%ibeco_group%` | Current map | `%ibeco_group%` → Survival |
| `%ibeco_server_total_<currency>%` | All money of a currency on the server | `%ibeco_server_total_dollars_short%` → 2.4M$ |
| `%ibeco_paytoggle%` | Whether transfers are accepted | `%ibeco_paytoggle%` → true |
| `%ibeco_treasury%` · `%ibeco_treasury_<currency>[_<map>]%` | Treasury balance | `%ibeco_treasury_formatted%` → 54 000.00$<br>`%ibeco_treasury_dollars%`<br>`%ibeco_treasury_dollars_anarchy%` |
| `%ibeco_toprewards_<period>_left%` | Time until the top rewards payout (`week`, `month`) | `%ibeco_toprewards_week_left%` → 2d 5h<br>`%ibeco_toprewards_month_left%` |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Privates: count, limit, raid right now | `%ibeco_privat_count%` → 2<br>`%ibeco_privat_limit%` → 3<br>`%ibeco_privat_raid%` → false |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | The private where the player stands | `%ibeco_privat_here_owner%` → Steve<br>`%ibeco_privat_here_type%`<br>`%ibeco_privat_here_hp%` → 8<br>`%ibeco_privat_here_max%` → 10<br>`%ibeco_privat_here_shield%` → 1h 20m |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Loan: debt, time left, `true/false` | `%ibeco_loan_debt%` → 550<br>`%ibeco_loan_due%` → 2d 5h<br>`%ibeco_loan_overdue%` → false |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Term deposits: count and total | `%ibeco_terms_count%` → 1<br>`%ibeco_terms_total%` → 5000 |
| `%ibeco_bounty%` | Bounty on the player | `%ibeco_bounty_formatted%` → 1 000.00$ |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Daily reward | `%ibeco_daily_streak%` → 5<br>`%ibeco_daily_ready%` → true<br>`%ibeco_daily_next%` → 3h 10m |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Lottery | `%ibeco_lottery_pot_formatted%` → 12 000.00$<br>`%ibeco_lottery_tickets%` → 5<br>`%ibeco_lottery_next%` → 6h 15m |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Clan bank | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_balance_formatted%` → 250 000.00$ |
| `%ibeco_pay_left[_<currency>]%` | How much can still be sent today | `%ibeco_pay_left%` → 40000<br>`%ibeco_pay_left_rubies%` → ∞ |
| `%ibeco_balances%` · `%ibeco_balances_<currency>%` | Money on every map in one line (without `join-message.hide-maps`) | `%ibeco_balances%` → Survival: 12 450$ · Anarchy: 3 120$<br>`%ibeco_balances_dollars%`<br>`%ibeco_balances_short%` → Survival: 12.4k$ · Anarchy: 3.1k$ |
| `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` | Players online: total · every map in one line (without `no-income-maps`) · on one map | `%ibeco_online%` → 17<br>`%ibeco_online_maps%` → Anarchy 5 • Survival 12<br>`%ibeco_online_anarchy%` → 5 |
| `%ibeco_bank%` · `%ibeco_bank_<map>%` | Bank savings | `%ibeco_bank_formatted%` → 5 000.00$<br>`%ibeco_bank_survival_formatted%` |
| `%ibeco_season_<map>%` · `%ibeco_hof_<map>_<place>_name%` · `_value` | Seasons: last number; the last season's top | `%ibeco_season_anarchy%` → 3<br>`%ibeco_hof_anarchy_1_name%` → Steve<br>`%ibeco_hof_anarchy_1_value_formatted%` → 98 000.00$<br>`%ibeco_season_all%`<br>`%ibeco_hof_all_1_name%`<br>`%ibeco_hof_all_1_value%` |
| `%ibeco_mine_<mine>_reset%` · `%ibeco_mine_<mine>_left%` | Mine: time to refill, % left | `%ibeco_mine_iron_reset%` → 12m<br>`%ibeco_mine_iron_left%` → 64 |
| `%ibeco_earned_hour%` | Earned from mobs and ore this hour | `%ibeco_earned_hour%` → 350 |
| `%ibeco_goal_<goal>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Server goal | `%ibeco_goal_fountain_percent%` → 40<br>`%ibeco_goal_fountain_collected%` → 40000<br>`%ibeco_goal_fountain_target%` → 100000<br>`%ibeco_goal_fountain_left%` → 60000<br>`%ibeco_goal_fountain_name%`<br>`%ibeco_goal_fountain_mine%` → 500 |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Invited, counted | `%ibeco_referrals%` → 3<br>`%ibeco_referrals_paid%` → 2 |
| `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` · `%ibeco_cases_opened%` | All virtual case keys / key items in the inventory / both; `_<template>` at the end — one case: `%ibeco_case_keys_legendary%`. Cases opened | `%ibeco_case_keys%` → 4<br>`%ibeco_case_keys_items%` → 1<br>`%ibeco_case_keys_total%` → 5<br>`%ibeco_case_keys_legendary%` → 2<br>`%ibeco_case_keys_items_legendary%`<br>`%ibeco_case_keys_total_legendary%`<br>`%ibeco_cases_opened%` → 31 |
| `%ibeco_insurance%` · `%ibeco_insured%` | Insurance: time left, `true/false` | `%ibeco_insurance%` → 3d 4h<br>`%ibeco_insured%` → true |
| `%ibeco_debt%` · `%ibeco_lent%` | Owed to players, owed to you | `%ibeco_debt%` → 0<br>`%ibeco_lent%` → 1000 |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Own regions, free listings | `%ibeco_realty_owned%` → 1<br>`%ibeco_realty_free%` → 6 |
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Casino, all games: rounds, wins, losses, % of wins, money bet, profit | `%ibeco_casino_played%` → 120<br>`%ibeco_casino_won%` → 55<br>`%ibeco_casino_lost%` → 65<br>`%ibeco_casino_winrate%` → 45<br>`%ibeco_casino_wagered%` → 24000<br>`%ibeco_casino_profit%` → -1500 |
| `%ibeco_casino_<game>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | The same for one game | `%ibeco_casino_crash_played%`<br>`%ibeco_casino_crash_won%`<br>`%ibeco_casino_crash_lost%`<br>`%ibeco_casino_crash_winrate%`<br>`%ibeco_casino_crash_wagered%`<br>`%ibeco_casino_crash_profit%` |
| `%ibeco_casino_<game>_plays_left%` · `%ibeco_casino_loss_left%` | Plays left today in a game · money that can still be lost today (`∞` — no limit) | `%ibeco_casino_crash_plays_left%` → 12<br>`%ibeco_casino_loss_left%` → ∞ |
| `%ibeco_casino_top_<game\|all>_<n>_name%` · `_value` | Casino top by profit | `%ibeco_casino_top_crash_1_name%` → Steve<br>`%ibeco_casino_top_crash_1_value%`<br>`%ibeco_casino_top_all_1_name%`<br>`%ibeco_casino_top_all_1_value%` |
| `%ibeco_casino_top_map_<map\|all>_<n>_name%` · `_value` | Top of one map by profit (all games together); `all` — every map | `%ibeco_casino_top_map_anarchy_1_name%`<br>`%ibeco_casino_top_map_anarchy_1_value%`<br>`%ibeco_casino_top_map_all_1_name%` |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Open coin-flip bets, the biggest one | `%ibeco_coinflip_open%` → 3<br>`%ibeco_coinflip_biggest%` → 5000 |
| `%ibeco_jackpot_pot[_<map>]%` · `_players` · `_left` · `_chance` · `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Jackpot: pot, players, seconds to the draw, your chance %; the last winner and pot | `%ibeco_jackpot_pot%` → 4500<br>`%ibeco_jackpot_pot_anarchy%`<br>`%ibeco_jackpot_players%` → 3<br>`%ibeco_jackpot_left%` → 25<br>`%ibeco_jackpot_chance%` → 33<br>`%ibeco_jackpot_last_winner%` → Steve<br>`%ibeco_jackpot_last_pot%` |
| `%ibeco_crash_multiplier[_<map>]%` · `_state` · `_players` · `_left` · `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: multiplier, state, players, seconds to start; last results | `%ibeco_crash_multiplier%` → 1.84<br>`%ibeco_crash_multiplier_anarchy%`<br>`%ibeco_crash_state%`<br>`%ibeco_crash_players%` → 2<br>`%ibeco_crash_left%` → 8<br>`%ibeco_crash_history%`<br>`%ibeco_crash_last%` → 2.31 |
| `%ibeco_roulette_left[_<map>]%` · `_players` · `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Roulette: seconds to the spin, players; last numbers, the last number and color | `%ibeco_roulette_left%` → 20<br>`%ibeco_roulette_left_anarchy%`<br>`%ibeco_roulette_players%` → 4<br>`%ibeco_roulette_history%`<br>`%ibeco_roulette_last%` → 17<br>`%ibeco_roulette_last_color%` |
| `%ibeco_auction_lots%` · `%ibeco_auction_limit%` | Your auction lots · your lot limit | `%ibeco_auction_lots%` → 2<br>`%ibeco_auction_limit%` → 5 |
| `%ibeco_clan_tag%` · `%ibeco_clan_tag_%` · `%ibeco_clan_tag_plain%` | Clan tag in the chosen style; with a space after it; without colours | `%ibeco_clan_tag%` → [WOLF]<br>`%ibeco_clan_tag_%` → [WOLF]<br>`%ibeco_clan_tag_plain%` → WOLF |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` · `_level%` · `_members%` · `_online%` · `_xp%` · `_place%` · `_kills%` · `_rubies%` | Clan name, role, level, members, online, XP, place, kills, rubies | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_role%`<br>`%ibeco_clan_level%` → 3<br>`%ibeco_clan_members%` → 8<br>`%ibeco_clan_online%` → 2<br>`%ibeco_clan_xp%` → 3400<br>`%ibeco_clan_place%` → 1<br>`%ibeco_clan_kills%` → 57<br>`%ibeco_clan_rubies%` → 120 |
| `%ibeco_clan_wins%` · `_losses%` · `_allies%` · `_war%` · `_war_score%` · `_booster%` · `_base_level%` · `_base_hp%` · `_points%` | War wins and losses, allies, current enemy, war score, booster, base level and strength, capture points | `%ibeco_clan_wins%` → 4<br>`%ibeco_clan_losses%` → 1<br>`%ibeco_clan_allies%` → 2<br>`%ibeco_clan_war%` → FOX<br>`%ibeco_clan_war_score%`<br>`%ibeco_clan_booster%`<br>`%ibeco_clan_base_level%` → 2<br>`%ibeco_clan_base_hp%`<br>`%ibeco_clan_points%` → 1 |
| `%ibeco_clantop_<level\|money\|kills\|wins>_<n>_<name\|tag\|value>[_<map>\|_all]%` | place 1 in a clan top: `level`, `money`, `kills`, `wins`; a map or `all` at the end | `%ibeco_clantop_level_1_name%` → Wolves<br>`%ibeco_clantop_level_1_tag%`<br>`%ibeco_clantop_level_1_value%`<br>`%ibeco_clantop_money_1_name_anarchy%`<br>`%ibeco_clantop_kills_2_name_all%`<br>`%ibeco_clantop_wins_1_value%` |
| `%ibeco_dmarket_lots%` · `%ibeco_dmarket_limit%` · `%ibeco_dmarket_total%` (`_<map>`, `_all`) | Your lots on the donation market · your limit · lots on the map (with a map at the end — that map, `all` — every map) | `%ibeco_dmarket_lots%` → 1<br>`%ibeco_dmarket_limit%` → 5<br>`%ibeco_dmarket_total%` → 14<br>`%ibeco_dmarket_total_anarchy%`<br>`%ibeco_dmarket_total_all%` |
| `%ibeco_kills_day%` · `%ibeco_playtime_day%` | Your kills and playtime: `day`, `week`, `wipe`, `all` (a map may go at the end) | `%ibeco_kills_day%`<br>`%ibeco_kills_week%`<br>`%ibeco_kills_wipe%`<br>`%ibeco_kills_all%`<br>`%ibeco_kills_week_anarchy%`<br>`%ibeco_kills_all_server%`<br>`%ibeco_playtime_day%`<br>`%ibeco_playtime_week%`<br>`%ibeco_playtime_wipe%`<br>`%ibeco_playtime_all%`<br>`%ibeco_playtime_all_server%` |
| `%ibeco_topkills_week_1_name%` · `%ibeco_topkills_week_1_value%` · `%ibeco_toponline_week_1_name%` · `_value%` | A place in the top: the name or the value (a map may go at the end) | `%ibeco_topkills_week_1_name%` → Steve<br>`%ibeco_topkills_week_1_value%` → 34<br>`%ibeco_topkills_week_1_name_anarchy%`<br>`%ibeco_toponline_week_1_name%` → Alex<br>`%ibeco_toponline_week_1_value%`<br>`%ibeco_toponline_all_1_name_server%` |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Items in your mail · `true`/`false` | `%ibeco_auction_mail%` → 3<br>`%ibeco_auction_has_mail%` → true |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Lots on your map · on all maps | `%ibeco_auction_total%` → 42<br>`%ibeco_auction_all%` → 80 |
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` · `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Quests done · given (daily, weekly) | `%ibeco_quests_daily_done%` → 2<br>`%ibeco_quests_daily_total%` → 3<br>`%ibeco_quests_weekly_done%` → 1<br>`%ibeco_quests_weekly_total%` → 3 |
| `%ibeco_pass_level%` · `%ibeco_pass_max%` · `%ibeco_pass_xp%` · `%ibeco_pass_season%` | Season pass: level · last level · XP · season | `%ibeco_pass_level%` → 12<br>`%ibeco_pass_max%` → 30<br>`%ibeco_pass_xp%`<br>`%ibeco_pass_season%` → 1 |
| `%ibeco_event_active%` · `%ibeco_event_on%` · `%ibeco_event_left%` · `%ibeco_event_next%` · `%ibeco_event_next_in%` | Economy event: running · `true`/`false` · time left · next · time to it | `%ibeco_event_active%`<br>`%ibeco_event_on%` → true<br>`%ibeco_event_left%` → 45m<br>`%ibeco_event_next%`<br>`%ibeco_event_next_in%` → 3h |
| `%ibeco_auction_total_<map>%` · `%ibeco_auction_map_<map>%` · `%ibeco_quests_daily_done_<map>%` · `%ibeco_pass_level_<map>%` (also `_xp_`, `_max_`) · `%ibeco_quests_map%` · `%ibeco_pass_map%` | The same for a given map; the map name | `%ibeco_auction_total_anarchy%`<br>`%ibeco_auction_map_anarchy%` → Anarchy<br>`%ibeco_quests_daily_done_anarchy%`<br>`%ibeco_pass_level_anarchy%`<br>`%ibeco_pass_xp_anarchy%`<br>`%ibeco_pass_max_anarchy%`<br>`%ibeco_quests_map%`<br>`%ibeco_pass_map%` |
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Your orders · orders on the map · all orders | `%ibeco_orders_mine%` → 2<br>`%ibeco_orders_total%` → 15<br>`%ibeco_orders_all%` → 30 |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Price of an item, change over a day, buy and sell price | `%ibeco_market_diamond%` → 100<br>`%ibeco_market_diamond_change%` → +4.2%<br>`%ibeco_market_diamond_buy%`<br>`%ibeco_market_diamond_sell%` |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Your shops · empty ones · all shops | `%ibeco_shops_mine%` → 3<br>`%ibeco_shops_empty%` → 1<br>`%ibeco_shops_total%` → 25 |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Seller chest: left today, limit, sold (also `_formatted`, `_short`), number of chests | `%ibeco_sellchest_left_formatted%`<br>`%ibeco_sellchest_limit_formatted%`<br>`%ibeco_sellchest_sold_formatted%`<br>`%ibeco_sellchest_count%` → 1 |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Votes · days in a row · shared goal: now, goal, left | `%ibeco_votes_total%` → 12<br>`%ibeco_votes_streak%` → 3<br>`%ibeco_votes_party%` → 20<br>`%ibeco_votes_party_goal%` → 50<br>`%ibeco_votes_party_left%` → 30 |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Price of a command · income after auto-balance, % | `%ibeco_command_price_home%` → 50<br>`%ibeco_autobalance%` → 90 |
| `%ibeco_jobs%` · `%ibeco_job_<job>_level%` · `%ibeco_job_<job>%` | Your jobs · level in a job · `true` if you have it | `%ibeco_jobs%`<br>`%ibeco_job_miner_level%` → 4<br>`%ibeco_job_miner%` → true |
| `%ibeco_booster%` · `%ibeco_booster_left%` · `%ibeco_booster_global%` · `%ibeco_booster_global_left%` · `%ibeco_booster_total%` | Your booster, time left · the server-wide one · the total multiplier | `%ibeco_booster%` → x2<br>`%ibeco_booster_left%` → 40m<br>`%ibeco_booster_global%`<br>`%ibeco_booster_global_left%`<br>`%ibeco_booster_total%` → x2 |
| `%ibeco_kit_<kit>%` · `%ibeco_kit_<kit>_ready%` | Time until the kit can be taken · `true`/`false` | `%ibeco_kit_starter%` → 5h 20m<br>`%ibeco_kit_starter_ready%` → false |
| `%ibeco_daily_next_milestone%` | The next day with a streak bonus | `%ibeco_daily_next_milestone%` → 7 |
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Achievements done and how many there are; a map at the end — that map | `%ibeco_achievements_done%` → 4<br>`%ibeco_achievements_total%` → 10<br>`%ibeco_achievements_done_anarchy%`<br>`%ibeco_collections_done%` → 1<br>`%ibeco_collections_total%`<br>`%ibeco_collections_done_anarchy%` |
| `%ibeco_title%` · `%ibeco_title_<map>%` | The chosen title | `%ibeco_title%`<br>`%ibeco_title_anarchy%` |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | The first running contract: item, done, amount, percent, time, reward, your part (`mine`) | `%ibeco_contract_item%`<br>`%ibeco_contract_done%`<br>`%ibeco_contract_amount%`<br>`%ibeco_contract_percent%`<br>`%ibeco_contract_time%`<br>`%ibeco_contract_reward%`<br>`%ibeco_contract_mine%`<br>`%ibeco_contract_percent_anarchy%` |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | The live auction: lot, bid, leader, time, map, time to the next one | `%ibeco_live_auction_item%`<br>`%ibeco_live_auction_price%`<br>`%ibeco_live_auction_player%`<br>`%ibeco_live_auction_time%`<br>`%ibeco_live_auction_map%`<br>`%ibeco_live_auction_next%`<br>`%ibeco_live_auction_active%` |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Money for a day, week or month: `in`, `out`, `net` (also `_formatted`, `_short`) | `%ibeco_mystats_day_in%`<br>`%ibeco_mystats_day_out%`<br>`%ibeco_mystats_day_net%`<br>`%ibeco_mystats_week_in%`<br>`%ibeco_mystats_week_out%`<br>`%ibeco_mystats_week_net%`<br>`%ibeco_mystats_month_in%`<br>`%ibeco_mystats_month_out%`<br>`%ibeco_mystats_month_net%`<br>`%ibeco_mystats_week_net_formatted%` |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | The date of the next scheduled wipe and the time to it | `%ibeco_wipe_date%`<br>`%ibeco_wipe_time%` → 5d 3h |

Money placeholders also accept `_formatted` and `_short` at the end.

</details>

---

---

---

---

---

<a id="v152"></a>
## 52. Donation market, top kills and playtime, labels (1.5.2)

<a id="donation-market"></a>
### Donation market: `/dmarket`

Players sell items to each other for the donation currency (rubies). The auction `/ah` stays for game money, so prices never mix.

```
/dmarket
/dmarket sell 50
/dmarket sell 50 16
/dmarket my
/ibholo create dmarket
/ibholo create button dmarket
```

Fixed prices only, no bids. Every map has its own market: items don't cross maps. Bought and unsold items wait in `/ibmail`. Ruby lots that were on the auction move here by themselves. To sell for rubies on the auction again: `donation-market.enabled: false` and `rubies` in `auction.currencies`.

**Same items don't pile up.** Every item is shown once with the number of lots and the prices per item. A click opens a window with all offers of that item from different players, cheapest first if you choose that sorting; Back returns to the same page. `group-items: false` in `auction` or `donation-market` shows all lots mixed, and a click on a repeated item opens the same window. A player can switch the view for themselves with a button in the menu.

<p align="center"><a href="images/gallery/1.5.2-dmarket.png"><img src="images/gallery/1.5.2-dmarket.png" alt="The donation market: menu, hologram and button" width="800"></a><br><sub>The donation market: menu, hologram and button</sub></p>

<a id="player-tops"></a>
### Top kills and top playtime

Every map counts its own: today, this week, since the last wipe and all time. Counting starts when 1.5.2 is installed.

```
/topkills
/topkills week
/toponline day anarchy
/ibholo create kills-top
/ibholo create online-top anarchy
```

Not counted: the same victim again within 30 minutes, players on one IP, time spent AFK for over 5 minutes, the hub. All of it is set in `player-tops`.

**The whole server.** Add `all` instead of a map and the hologram joins every map: kills and playtime for all time are never reset by wipes; money is the sum on all maps now, so a wiped map drops out of it. The hall of fame of the whole server counts how many times a player was 1st, 2nd and 3rd in all seasons on every map. Prizes stay per map. Placeholders: `server` instead of a map (`%ibeco_kills_all_server%`), `%ibeco_hof_all_1_name%`, `%ibeco_hof_all_1_value%`, `%ibeco_season_all%`.

```
/ibholo create kills-top all
/ibholo create online-top all
/ibholo create top all
/ibholo create halloffame all
/baltop all
/topkills all server
/halloffame all
```

**[→ Holograms of the whole server (all)](#holo-all)**

<a id="activity-rewards"></a>
### Rewards for these tops

For the day (at midnight), the week (Sunday to Monday night) and at the end of a map's wipe: both scheduled and by `/ibe reset`. The first three places win; the board hologram shows the first-place prize and follows the config.

```yaml
# plugins/IBEconomy/holograms/top-rewards.yml
top-rewards:
  activity:
    enabled: true
    day:
      currency: ""
      kills: [10000, 5000, 2500]
      online: [15000, 7500, 3500]
    week:
      currency: rubies
      kills: [40, 20, 10]
      online: [45, 25, 15]
    wipe:
      currency: rubies
      kills: [1000, 500, 250]
      online: [1500, 750, 350]
```

```
/ibholo create awards
/toprewards
/toprewards payout activity-day
```

**Updated from an older version?** These rewards are off at first, so the plugin doesn't start giving away rubies without you. Check the numbers, set `top-rewards.activity.enabled: true` and run `/ibe reload` (or `/ibe editor` → Features).

<p align="center"><a href="images/gallery/1.5.2-tops.png"><img src="images/gallery/1.5.2-tops.png" alt="Prize board, top playtime, hall of fame, clan tops" width="800"></a><br><sub>Prize board, top playtime, hall of fame, clan tops</sub></p>

<a id="labels"></a>
### Labels above NPCs, cases and statues

Any label can be changed or hidden, even above an NPC placed long ago. Everything keeps working without it. Names: `/ibtrader list`, `/ibcase list`, `/ibstatue list`.

```
/ibtrader holo miner off                      # nothing above the NPC
/ibtrader holo miner title                    # the name only, with shimmer and background (1.5.6)
/ibtrader holo miner name                     # the plain game nametag (one colour)
/ibtrader holo miner height 0.5               # higher (a minus — lower)
/ibtrader holo miner scale 1.3                # bigger
/ibtrader holo miner background #A0103010     # own background; none — without it
/ibtrader holo miner text &6&lORE\n&7SELL ME  # own text, \n — a new line
/ibtrader holo miner default                  # the usual look again
/ibcase holo spawn off
/ibstatue holo anarchy height 0.3
```

All at once: `all` instead of the name. Cases and statues take the same settings (except `name`): `on`, `off`, `height`, `x`, `z`, `scale`, `background`, `width`, `text`, `default`. In the case editor there is a button with a sign. For traders all of `/ibholo set` works too: `icon`, `padding`, `facing`, `line-spacing`...

<a id="progress-bar"></a>
### Progress bar

`▰▰▰▰▰▰▱▱▱▱ 60%` — One look everywhere: quests, achievements, contracts, collections, the pass, goals and holograms. Symbols, colours and length are in `progress-bar`.

<a id="clan-system"></a>
## 53. Clans (1.5.2 → 1.5.3)

Players unite in clans. A clan is one for the whole server: members, roles, level and rubies are shared. The bank, storage and homes are separate on every map, so money and items never cross maps.

Clans are switched on or off as a whole: `clan-system.enabled` in `config.yml`, or `/ibe editor` → Features → Clans. Everything else (prices, roles, levels, tags, wipe) is in `clans/clans.yml`; after editing run `/ibe reload`.

> [!NOTE]
> **Another clan plugin on the server?** With SimpleClans, UltimateClans, Towny, Factions, Lands and others own clans stay off by themselves, and `/clanbank` works with that plugin as before. To use own clans anyway: `clan-system.provider: own`.

### How to start

```
/clan create Wolves WOLF                # create a clan: name, then a short tag
/clan list                              # find a clan and join
/clan invite Steve                      # invite a player
/clan accept                            # who wants to join
/clan                                   # the menu: everything is here
/cc Hello!                              # one message to the clan; just `/cc` — all messages go there
/clan home · /clan sethome              # teleport to the clan home / set it
/clan transfer · leave · disband        # hand over the clan / leave / disband
```

<p align="center"><a href="images/gallery/1.5.2-clans.png"><img src="images/gallery/1.5.2-clans.png" alt="The clan menu, storage and bank" width="800"></a><br><sub>The clan menu, storage and bank</sub></p>

<a id="clan-first-steps"></a>
### Your first clan, step by step

1. Go to a game map (not the hub) and type `/clan create Wolves WOLF`. The name comes first, the short tag second. It costs 10 000 $ of this map.
2. Invite a friend: `/clan invite Steve`. Steve types `/clan join Wolves`. Other players find you in `/clan list` and send a request; see it in `/clan` → Requests.
3. Put money in the bank: `/clan bank deposit 1000`. It stays on this map.
4. Stand where the clan home should be and type `/clan sethome`. Now everyone can use `/clan home`.
5. Open the storage with `/clan chest` and put items in, like into a normal chest.
6. Put rubies in with `/clan bank rubies 100`, then choose a colour in `/clan tag`. Done: the tag is ready for TAB and chat.

<a id="clan-menu"></a>
### Every button of the `/clan` menu

| | |
|---|---|
| **Clan (top icon)** | Leader, your role, level, XP and place in the top |
| **Members** | Who is in the clan and online. The leader clicks a player: change the role, make leader, kick |
| **Clan bank** | Put in, take out, weekly fee, percent of earnings, journal |
| **Clan storage** | The shared chest of this map |
| **Clan home** | Left click: teleport. Right click: set it here. With Shift: the second home |
| **Clan levels** | What each level gives and what XP is given for |
| **Tag and decorations** | Tag style, clan icon, new name, second home, all for rubies |
| **Clan tops** | By level, money and kills |
| **Clan chat** | Switches your chat to the clan and back, same as `/cc` |
| **Requests** | Left click: who wants to join. Right click: invite a player |
| **Clan settings** | How people join, description, damage between clanmates, roles and permissions, journal |
| **Base** | the clan's own protected land on a map. [→](#clan-base) |
| **Tasks** | 3 tasks a week for the whole clan. [→](#clan-tasks) |
| **Boosters** | more money for all members for an hour. [→](#clan-boost) |
| **Alliances** | up to 3 friendly clans and a shared chat. [→](#clan-allies) |
| **Wars** | a war with money at stake. [→](#clan-war) |

### Roles

| | Deputy | Officer | Member | Novice |
|---|:---:|:---:|:---:|:---:|
| Move items in the storage | ✔ | ✔ | ✔ | — |
| Invite and accept | ✔ | ✔ | — | — |
| Kick lower roles | ✔ | ✔ | — | — |
| Take money from the bank | ✔ | ✔ | — | — |
| Set the clan home | ✔ | — | — | — |
| Clan settings | ✔ | — | — | — |
| Change lower roles | ✔ | — | — | — |
| `withdraw-per-day` | 50 000 $ | 5 000 $ | 0 $ | 0 $ |

A leader can rename roles, change permissions and daily limits for their own clan: `/clan settings` → Roles. A novice becomes a member in 3 days.

```
/clan role Steve officer
/clan kick Steve
```

### Levels

| Level | XP needed | Members | Storage | Bank ceiling per map |
|---|---|---|---|---|
| 1 | 0 | 5 | 9 | 250 000 $ |
| 2 | 1 000 | 7 | 18 | 500 000 $ |
| 3 | 3 000 | 10 | 27 | 1 000 000 $ |
| 4 | 7 000 | 12 | 36 | 2 000 000 $ |
| 5 | 15 000 | 15 | 45 | 4 000 000 $ |
| 6 | 30 000 | 20 | 54 | 10 000 000 $ |

XP comes from quests, kills, sales, ores, mobs and playtime, at most 100 a day from one player. Several players on one IP count as one. The level is never reset by a wipe.

<a id="clan-bank"></a>
### Bank

Put money in and take it out on the map you are on. Every role has a daily limit, and every movement is in the journal. Money taken out counts towards the `/pay` limit.

```
/clan bank
/clan bank deposit 1000
/clan bank withdraw 1000
/clan bank pay Steve 500
/clan bank fee 200
/clan bank percent 5
/clan bank log
```

The leader may set a weekly fee on a map and a percent of earnings (0–10%). Players see the percent before joining.

### Rubies of the clan

Anyone in the clan can put in rubies, but **nobody can take them out**, not even the leader. They pay for tag styles, the clan icon, a new name and a second home. If the clan is disbanded, the rest goes back to those who gave it.

```
/clan bank rubies 100
/clan tag
/clan rename Wolves WOLF
```

### Storage

A shared chest, one per map. While one person moves items, the others can only look, so items can't be duplicated. The journal shows who put and took what. Banknotes and case keys can't be stored.

```
/clan chest
```

<a id="clan-privat"></a>
### Open your private to the clan

Stand in your private, open its menu and click the clan button. You get a table: clan roles on top (with the players' names), actions on the left — doors, chests, building. Green means allowed, red means denied; a click switches it. A click on a role changes its whole column, a click on an action changes the whole row. If chests are denied, that role can't break them either. Anyone who leaves the clan loses access at once. The private stays yours. It works where your private block stands, not at the clan home.

<p align="center"><a href="images/gallery/1.5.2-clan-privat.png"><img src="images/gallery/1.5.2-clan-privat.png" alt="Green: allowed, red: denied, separately for each role" width="480"></a><br><sub>Green: allowed, red: denied, separately for each role</sub></p>

```
/privat clan
/privat clan doors
/privat clan chests officer
/privat clan build
/privat clan off
```

`doors` / `chests` / `build` / `off` — doors only / also chests / everything / close

<a id="clan-tags"></a>
### Clan tags

<p align="center"><a href="images/gallery/1.5.2-clan-tags.png"><img src="images/gallery/1.5.2-clan-tags.png" alt="Tag styles, the clan icon and the top in chat" width="800"></a><br><sub>Tag styles, the clan icon and the top in chat</sub></p>

The leader picks a style in `/clan tag`. A bought style stays with the clan forever.

| id | | `format` | `price` |
|---|---|---|---|
| `plain` | Plain | `&8[&f%tag%&8]` | 0 |
| `green` | Green | `&8[&a%tag%&8]` | 0 |
| `blue` | Blue | `&8[&b%tag%&8]` | 0 |
| `red` | Red | `&8[&#FF0000%tag%&8]` | 0 |
| `yellow` | Yellow | `&8[&e%tag%&8]` | 0 |
| `orange` | Orange | `&8[&#FF8800%tag%&8]` | 50 |
| `pink` | Pink | `&8[&#FF6EC7%tag%&8]` | 50 |
| `purple` | Purple | `&8[&#A020F0%tag%&8]` | 50 |
| `lime` | Lime | `&8[&#7CFF00%tag%&8]` | 50 |
| `navy` | Deep blue | `&8[&#3B5BFF%tag%&8]` | 50 |
| `gold` | Gold | `&8[{gradient:#FFE29A,#FFB300}%tag%&8]` | 100 |
| `fire` | Fire | `&8[{gradient:#FFD166,#FF3D00}%tag%&8]` | 100 |
| `ocean` | Ocean | `&8[{gradient:#67E8F9,#2563EB}%tag%&8]` | 100 |
| `emerald` | Emerald | `&8[{gradient:#BBF7D0,#16A34A}%tag%&8]` | 100 |
| `amethyst` | Amethyst | `&8[{gradient:#F0ABFC,#7C3AED}%tag%&8]` | 100 |
| `ruby` | Ruby | `&8[{gradient:#FF8A8A,#C00000}%tag%&8]` | 100 |
| `sunset` | Sunset | `&8[{gradient:#FFB347,#FF3E8A}%tag%&8]` | 100 |
| `candy` | Candy | `&8[{gradient:#FF9AD5,#9AD5FF}%tag%&8]` | 100 |
| `ice` | Ice | `&8[{gradient:#FFFFFF,#38BDF8}%tag%&8]` | 100 |
| `toxic` | Toxic | `&8[{gradient:#EAFF00,#2ECC40}%tag%&8]` | 100 |
| `silver` | Silver | `&8[{gradient:#FFFFFF,#8A8A8A}%tag%&8]` | 100 |
| `rainbow` | Rainbow (running) | `&8[{wave:#FF5A5A,#FFD93D,#4ADE80,#38BDF8,#C084FC}%tag%&8]` | 200 |
| `shine` | Shine (running) | `&8[{wave:#FFC93C,#FFF7D1}%tag%&8]` | 200 |
| `redrun` | Red (running) | `&8[{wave:#FF0000,#FF9A9A}%tag%&8]` | 200 |
| `lava` | Lava (running) | `&8[{wave:#FF0000,#FF8800,#FFD93D}%tag%&8]` | 200 |
| `wave` | Sea wave (running) | `&8[{wave:#67E8F9,#2563EB}%tag%&8]` | 200 |
| `poison` | Poison (running) | `&8[{wave:#EAFF00,#2ECC40}%tag%&8]` | 200 |
| `neon` | Neon (running) | `&8[{wave:#FF00C8,#00E5FF}%tag%&8]` | 200 |
| `galaxy` | Galaxy (running) | `&8[{wave:#7C3AED,#F0ABFC,#38BDF8}%tag%&8]` | 200 |

**Your own style.** Open `clans/clans.yml`, section `tag-styles`, copy a line, change the id, `name`, `format` and `price`, then `/ibe reload`. `%tag%` is the tag itself.

`&a` and `&#FF8800` — a colour, `{gradient:#FFE29A,#FFB300}` — from one colour to another, `{wave:#FF5A5A,#38BDF8}` — the colour runs (in TAB and holograms). In chat a sent line does not move, but every new message shows other colours.

```yaml
tag-styles:
  mint: {name: "&aMint", format: "&8[{gradient:#D9FFF0,#34D399}%tag%&8]", price: 50}
```

<a id="clan-placeholders"></a>
**Placeholders for TAB, chat and holograms**

| | |
|---|---|
| `%ibeco_clan_tag%` | the tag in the chosen style, empty without a clan |
| `%ibeco_clan_tag_%` | the tag with a space after it — put it right before the nickname |
| `%ibeco_clan_tag_plain%` | the tag without colours |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` | clan name and the player's role |
| `%ibeco_clan_level%` · `%ibeco_clan_xp%` · `%ibeco_clan_place%` | level, XP, place among clans |
| `%ibeco_clan_members%` · `%ibeco_clan_online%` · `%ibeco_clan_kills%` | members, online, players killed |
| `%ibeco_clan_balance_formatted%` · `%ibeco_clan_rubies%` | bank of the map the player is on; clan rubies |
| `%ibeco_clantop_money_1_name%` · `_tag%` · `_value%` · `%ibeco_clantop_kills_1_name_anarchy%` | place 1 in a clan top: `level`, `money`, `kills`; a map or `all` at the end |

<a id="clan-tab-chat"></a>
### Tag in TAB and chat, step by step

1. Install PlaceholderAPI. Nothing to download for it: IB Economy adds its placeholders by itself.
2. **TAB:** open `plugins/TAB/groups.yml`, write the lines below and run `/tab reload`. If your ranks have LuckPerms prefixes, keep both: the rank first, the clan second.

   ```yaml
   _DEFAULT_:
     tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
     tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
   ```

3. **CMI:** open `plugins/CMI/Settings/Chat.yml`. Put `%ibeco_clan_tag_%` right before `{displayName}` in `GeneralFormat` and in every line of `GroupFormat`, then run `/cmi reload`. Only add the tag, leave the rest of your line as it is:

   ```yaml
   GeneralFormat: '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   GroupFormat:
     '1': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
     '2': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   ```

   If the tag is only in `GeneralFormat`, players from the groups in `GroupFormat` won't have it. That is the most common mistake.
4. **No chat plugin:** set `tag.in-chat: true` in `clans/clans.yml` and run `/ibe reload`. With CMI or another chat plugin leave `false`, or the tag may appear twice.
5. **Check:** `/papi parse me %ibeco_clan_tag_%` must show your tag. A player without a clan has an empty line there, with no extra space.

### Clan tops

By level, bank and kills. `all` instead of a map — the whole server.

```
/clan top level
/clan top money anarchy
/clan top kills all
/clan top wins all
/ibholo create clans-top
/ibholo create clans-money anarchy
/ibholo create clans-kills all
/ibholo create button clan
```

### What a wipe does

A map's wipe (`/ibe reset` or by schedule) empties the clan bank, storage and homes of that map. A copy of the storage is kept in `backups/clans`. The clan, level, rubies and purchases stay, other maps are untouched. All of it is set in `wipe`.

<a id="clan-153"></a>
### Base, tasks, wars and alliances (1.5.3)

Everything below opens from `/clan`, the second row of buttons. Each part has its own switch: `/ibe editor` → Features → "Clans: …", or `clan-system.<part>.enabled` in `clans/clan-system.yml`. Prices and times are in `clans/clans.yml`.

<p align="center"><a href="images/gallery/1.5.3-clan-menu.png"><img src="images/gallery/1.5.3-clan-menu.png" alt="Clan menu, roles, weekly tasks and boosters" width="800"></a><br><sub>Clan menu, roles, weekly tasks and boosters</sub></p>

| | | |
|---|---|---|
| **Base** | `/clan base` | the clan's own protected land on a map |
| **Tasks** | `/clan tasks` | 3 tasks a week for the whole clan |
| **Boosters** | `/clan boost` | more money for all members for an hour |
| **Salaries and bonuses** | `/clan salary` · `/clan bonus 500` | pay from the clan bank |
| **Alliances** | `/clan ally FOX` · `/ac Hi!` | up to 3 friendly clans and a shared chat |
| **Wars** | `/clan war FOX 20000` | a war with money at stake |
| **Capture points** | `/clanadmin point create` | hold a place and earn for the clan |
| **Clan hall of fame** | `/clan fame` | the best clans of past seasons |

<a id="clan-windows"></a>
### Input windows on Minecraft 1.21.6+

On 1.21.6+ (server and client) amounts and names are typed in a Minecraft window instead of the chat. The current value is already in the field, **Back** returns to the clan menu.

| | |
|---|---|
| **A window opens for** | create and rename a clan (name and tag at once), description, role name and daily limit, deposit, withdraw, fee, percent, rubies, salary, bonus, war stake |
| **Always a chest, whatever is set** | the clan menu, storage, tags, role permissions, base, tasks, boosters, tops, choosing a player or a clan |

On older versions, on Bedrock and with an old client everything works as before: a chest and the chat. To type in chat everywhere, set this in `interface/menu.yml`, then `/ibe reload`:

```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  clan-dialogs: false
```

<a id="clan-base"></a>
### The base: the Heart of the Clan

The Heart is a lodestone block with protected land around it, from bedrock to the sky. A clan can have one base on each map. WorldGuard 7 is needed.

<p align="center"><a href="images/gallery/1.5.3-clan-base.png"><img src="images/gallery/1.5.3-clan-base.png" alt="The Heart with its label, buying a base and the shield" width="800"></a><br><sub>The Heart with its label, buying a base and the shield</sub></p>

1. Collect 250 000 $ in the bank of this map: `/clan bank deposit 250000`. Money from another map doesn't count.
2. Stand on flat ground where the Heart should be. There must be no other regions within 15 blocks.
3. Type `/clan base`, click "Place the Heart here" and confirm. Only the leader and deputies can do it.
4. Done: strangers can't build or open chests here. If the clan had no home, it is set here too.

| Level | Land | Price | Upkeep a day | Strength |
|---|---|---|---|---|
| 1 | 31×31 | 250 000 $ | 5 000 $ | 10 |
| 2 | 41×41 | 500 000 $ | 8 000 $ | 15 |
| 3 | 51×51 | 1 000 000 $ | 12 000 $ | 20 |
| 4 | 61×61 | 2 000 000 $ | 20 000 $ | 25 |

- **Upkeep** is taken from the bank once a day. If the bank is empty, protection stays for 7 more days and the clan is warned. After that the land is open until there is money again.
- **Raids** happen only on maps from `raid-maps` (Anarchy by default). TNT, creepers, crystals and withers within 4 blocks take 1 point of strength from the Heart. Nobody from the clan is online: half a point. On other maps the base can't be destroyed. The shield and repair buttons are hidden there. Maps named `anarchy1`, `anarchy2` are recognised by the word. [→](#several-anarchies)
- **Repair** costs 10 000 $ and gives back full strength. It can't be done during a raid.
- **Shield**: 5 000 $ an hour. Explosions do nothing under it, and a wall keeps strangers out; its particles show next to it. By default a clan has 12 hours of shield a day and may take them in parts. [Two modes and examples](#clan-shield)
- **Heart destroyed**: the land is no longer protected and the clan can't place a new base on this map for 24 hours. Buildings stay.
- **Who may do what**: "Permissions" opens a table of roles × doors, chests, building. Green is allowed, red is forbidden. There are also buttons for PvP, entry for the clan only, and rights for allies. "Clan only" entry works on peaceful maps; on raid maps everyone may walk in. PvP is always on there, so the clan can fight raiders back.
- **Running label** above the base: 150 clan rubies, bought once in `/clan tag`.

<a id="clan-shield"></a>
**The label above the base** (1.5.6). Open the menu with a click on the Heart or `/clan base`; the bottom row sets up the label. Only those who may manage the base see it.

1. Click the sign: it goes through the lines, "Line 2 of 4". Right click — back.
2. The dye next to it shows or hides that line.
3. The purple dye changes its style: usual, white or 13 shimmers.
4. The emerald adds your own line: type the text in the chat. The book changes it, Shift+right click deletes it.
5. The compass turns the label: at the player, north, south, east or west. The map next to the edge shows the text on both sides, so it reads correctly from behind too.

The first line, the tag and the name, is always shown. Only its running colours can be turned off, if the clan bought them. The admin sets the limits in `clans/clans.yml` → `base.label`: `own-lines` (how many own lines), `line-length`, `can-hide` (what may be hidden), `styles`, `can-turn`.

### Shield: in parts or strict

The shield is bought in `/clan base` with bank money: left click 1 hour, right click 6, Shift+click everything left. It can't be bought during a raid. The admin chooses the mode in `clans/clans.yml`:

| | `mode: parts` — In parts | `mode: strict` — Strict |
|---|---|---|
| How much | 12 hours a day, in any parts: 1 hour now, 6 later | one purchase, up to 12 hours |
| Prolong a working shield | yes, while hours are left | no |
| When it can be bought again | 24 hours after the first purchase the 12 hours are full again | after a pause of 24 hours from the end of the shield |
| Longest shield without a break | 12 hours, then at least 3 hours of break | 12 hours, then at least 3 hours of break |

The 3-hour break is there so that nobody gets a 24-hour shield where two days meet: 12 hours before midnight and 12 more right after.

**Ready settings.** The default, 12 hours a day in parts:

```yaml
base:
  shield:
    mode: parts
    price-per-hour: 5000
    max-hours: 12
    refill-hours: 24
    min-pause-hours: 3
```

12 hours of shield, 8 hours of pause, 12 hours again:

```yaml
base:
  shield:
    mode: strict
    price-per-hour: 5000
    max-hours: 12
    cooldown-hours: 8
    min-pause-hours: 3
```

Then `/ibe reload`. `refill-hours` works only in `parts`, `cooldown-hours` only in `strict`, `min-pause-hours` in both.

<a id="clan-tasks"></a>
### Tasks

Every Monday each map gets 3 new tasks: sell, mine, kill mobs, finish quests, play together and so on. Progress is shared: everything members do on this map counts. The reward goes to the bank of this map, and the clan gets XP. The list and rewards are in `tasks.list`.

<a id="clan-own-tasks"></a>
**Write your own tasks.** Open `clans/clans.yml`, section `tasks`. Eight tasks are ready; change them, delete them or add a line of your own, then `/ibe reload`. Every Monday the plugin picks `per-week` tasks from the list for each map.

```yaml
tasks:
  per-week: 3
  list:
    - {type: mine, amount: 1000, money: 20000, xp: 150}
    - {type: player-kill, amount: 15, money: 15000, xp: 150, maps: [anarchy]}
```

`amount` is how much the whole clan does together, `money` goes to the bank of that map, `xp` goes to the clan. `maps` is optional: without it the task may appear on any map.

| `type` | What the clan has to do (`amount: 100`) |
|---|---|
| `sell-money` | Sell for 100 |
| `sell-items` | Sell items: 100 |
| `mine` | Mine ore: 100 |
| `kill` | Kill mobs: 100 |
| `player-kill` | Kill players: 100 |
| `quest` | Finish quests: 100 |
| `online` | Minutes in the game together: 100 |
| `case-open` | Open cases: 100 |
| `auction-sell` | Sell at the auction: 100 |
| `auction-buy` | Buy at the auction: 100 |
| `casino-play` | Play in the casino: 100 |
| `daily` | Take daily rewards: 100 |

<a id="clan-boost"></a>
### Boosters

All members earn more on this map: mobs, ores, `/sell` and jobs. It adds up with the usual `/booster`. The leader and deputies buy with bank money, only the leader with rubies.

| | | |
|---|---|---|
| ×1.25 | 60 min | 20 000 $ |
| ×1.5 | 60 min | 50 000 $ |
| ×1.5 | 60 min | 60 rubies |

<a id="clan-salary"></a>
### Salaries and bonuses

The leader sets a salary for each role in `/clan bank` → Salaries. It is paid once every 7 days from the bank of this map. Whoever hasn't played for 7 days gets nothing. If there isn't enough money, the plugin tries again the next day.

```
/clan salary                            # the salary menu
/clan salary officer 5000               # officers get 5 000 $ each payday, 0 removes it
/clan bonus 500                         # 500 $ to every member right now
```

<a id="clan-allies"></a>
### Alliances

Allies can't hurt each other and talk in `/ac`. The leader can let them into the base: doors, chests or everything. Up to 3 allies. Both clans must agree.

```
/clan ally FOX                          # offer an alliance; the other clan types the same with your tag
/clan unally FOX                        # break the alliance
/ac Hi!                                 # a message to your clan and all allies
```

<a id="clan-war"></a>
### Wars

<p align="center"><a href="images/gallery/1.5.3-clan-wars.png"><img src="images/gallery/1.5.3-clan-wars.png" alt="Wars, alliances, clan top and hall of fame" width="800"></a><br><sub>Wars, alliances, clan top and hall of fame</sub></p>

1. Go to Anarchy and challenge a clan: `/clan war FOX 20000`. 20 000 $ is the stake. The bank of this map must have it.
2. The other clan has 24 hours to accept or refuse in `/clan war`. After accepting, both stakes are frozen and nobody can take them.
3. 24 hours of preparation, then 3 days of fights. A killed enemy is 1 point, but the same victim counts once in 10 minutes. Only those who were in the clans when the war was accepted take part.
4. First to 50 points, or whoever has more at the end, takes both stakes minus 5% tax. A draw returns the money.

```
/clan war                               # current wars and challenges
/clan war FOX 20000                     # challenge clan FOX, stake 20 000 $
/clan war surrender                     # give up, the enemy takes both stakes
```

A clan younger than 3 days can't be challenged. The next war with the same clan is possible after 3 days. If the map is wiped, stakes go back.

<a id="clan-points"></a>
### Capture points

An admin places a point on Anarchy. A clan stands in the circle for 5 minutes and takes it. While the point is theirs and someone from the clan is online, the bank gets 1 000 $ an hour. If two clans are in the circle, the capture stops.

```
/clanadmin point create Center 6        # stand in the centre; 6 is the radius in blocks
/clanadmin point list
/clanadmin point delete Center
```

Permission: `ibeconomy.clan.admin`. One clan can hold 1 point (`points.per-clan`).

<a id="clan-fame"></a>
### Clan hall of fame

When a map's season ends (wipe), the three richest clans get a place here forever and money in their new bank: 50 000, 25 000 and 10 000 $.

```
/clan fame
/ibholo create clans-fame anarchy
/ibholo create clans-wins all
/ibholo create clan-wars anarchy
```

<p align="center"><a href="images/gallery/1.5.3-clan-holograms.png"><img src="images/gallery/1.5.3-clan-holograms.png" alt="Holograms clan-wars, clans-wins, clans-fame" width="800"></a><br><sub>Holograms <code>clan-wars</code>, <code>clans-wins</code>, <code>clans-fame</code></sub></p>

### Signs and statues of clan leaders

**Sign:** write `[Clan]` on the first line. The sign shows your clan's tag, name, level and leader.

**Statues:** `/ibstatue podium clans clans` puts three statues: the leaders of the top 3 clans. Instead of the last `clans`: `clans:money`, `clans:kills`, `clans:wins`.

<a id="clan-config"></a>
### What you can change in `clans/clans.yml`

| | | |
|---|---|---|
| `create.price` | `10000` | price of a new clan (0 is free) |
| `rejoin-hours` | `24` | hours before a player who left can join another clan |
| `novice-days` | `3` | days until a novice becomes a member |
| `roles.<role>.withdraw-per-day` | `50000 / 5000 / 0 / 0` | how much a role may take from the bank per day |
| `levels` | `6` | XP, places, storage slots and bank ceiling of every level |
| `xp.daily-limit-per-player` | `100` | how much XP one player brings per day at most |
| `bank.fee.max`, `bank.percent.max` | `100000, 10` | the highest weekly fee and the highest percent a leader can set |
| `friendly-fire.protect` | `true` | `true`: clanmates can't hurt each other |
| `rubies.rename-price`, `icon-price`, `second-home-price` | `100, 50, 150` | prices in rubies: new name, icon, second home |

`/ibe reload`

<a id="clan-help"></a>
### If something doesn't work

| | |
|---|---|
| The storage is "View only" | You are in creative mode, your role may only look, or another member has it open right now |
| The tag is in TAB but not in chat | Add it to every line of `GroupFormat`, see above |
| Chat shows `%ibeco_clan_tag_%` as text | PlaceholderAPI is not installed |
| A running tag doesn't move in chat | That is how Minecraft works: a sent line can't change. It runs in TAB, menus and holograms |
| "Stand inside your private" | Stand where your private block is. The clan home is only a teleport point |

### For admins

`/clanadmin` works with any clan: look into the bank, storage and journal, rename, change the leader, freeze (nothing can be taken out), delete.

```
/clanadmin list
/clanadmin info WOLF
/clanadmin vault WOLF anarchy
/clanadmin bank WOLF add 1000 anarchy
/clanadmin rename WOLF Wolves WLF
/clanadmin leader WOLF Steve
/clanadmin xp WOLF 500
/clanadmin freeze WOLF
/clanadmin delete WOLF
/clanadmin spy
/clanadmin base WOLF
/clanadmin base WOLF remove anarchy
```

`clans/clans.yml` · `data/clans-data.yml`, `clans-vaults.yml`, `clans-log.yml`, `clans-bases.yml`, `clans-tasks.yml`, `clans-wars.yml`, `clans-points.yml`, `clans-fame.yml` — clan data; edit only `clans.yml`.

---

<a id="all-holograms"></a>
## 54. All holograms and their commands

Copy the command, stand where the hologram should be and send it. Placing needs `ibeconomy.holo`. In game: `/ibholo templates`.

**How to choose a map.** One example for all of them, the kills top:

```
/ibholo create kills-top                # you are on the map itself: it shows this map
/ibholo create kills-top anarchy        # you are in the hub: add the map's name at the end
/ibholo create kills-top all            # the whole server at once, all such holograms are below
```

**[→ Holograms of the whole server (all)](#holo-all)**

Replace the words in `<...>` with your own.

| Command | What it shows |
|---|---|
| `/ibholo create top` | the richest players (click — the top menu) |
| `/ibholo create week` | top earners of the week |
| `/ibholo create day` | top earners of the day |
| `/ibholo create tops` | flips through the all-time, week and day tops |
| `/ibholo create mine <mine name>` | a mine: ore left, refill timer |
| `/ibholo create goal <goal id>` | a server goal: progress bar, collected and left |
| `/ibholo create lottery` | lottery jackpot and draw timer (click — buy a ticket) |
| `/ibholo create casino` | top casino winners (click — the casino menu) |
| `/ibholo create coinflip` | open coin-flip bets and the biggest one (click — the board) |
| `/ibholo create jackpot` | jackpot pot, players and draw timer on a map (click — join) |
| `/ibholo create crash` | current crash multiplier and recent results (click — play) |
| `/ibholo create roulette` | roulette spin timer and recent colors (click — bet) |
| `/ibholo create toprewards` | top prizes of the week and month, time to payout |
| `/ibholo create halloffame` | top 3 of the last season of a map |
| `/ibholo create clans-top` | clans by level, the whole server (click — the clan top) |
| `/ibholo create clans-money` | the richest clans of a map or of the server (all) |
| `/ibholo create clans-kills` | clans by players killed on a map or on the server (all) |
| `/ibholo create clans-wins` | clans by war wins on a map or on the server (all) |
| `/ibholo create clans-fame` | the best three clans of the last season |
| `/ibholo create clan-wars` | current clan wars with the score and time left |
| `/ibholo create arena-top` (1.6.0) | the best arena fighters: pages for the day, the week, all time |
| `/ibholo create arena-top-day` (1.6.0) | the best fighters of the day; also `arena-top-week`, `arena-top-all` |
| `/ibholo create duels-top` (1.6.0) | the best duelists: pages; also `duels-top-day`, `duels-top-week`, `duels-top-all` |
| `/ibholo create arena-enter` (1.6.0) | the arena entrance: how many fighters, a click — `/arena` |
| `/ibholo create map-events` (1.6.0) | all events of the map and when the next one is |
| `/ibholo create airdrop` (1.6.0) | the airdrop: where and when |
| `/ibholo create secret-trader` (1.6.0) | the secret trader: here or in how long |
| `/ibholo create contest` (1.6.0) | the contest: the time and the first three |
| `/ibholo create boss` (1.6.0) | the boss: health and damage |
| `/ibholo create courier` (1.6.0) | the courier: a click — take a parcel |
| `/ibholo create halloffame-server` | the whole server's hall of fame: most 1st, 2nd, 3rd places |
| `/ibholo create bounties` | the biggest bounties |
| `/ibholo create treasury` | money in the server treasury |
| `/ibholo create economy` | the map's economy: all money, the richest, earned today |
| `/ibholo create exchange` | exchange rates |
| `/ibholo create realty` | houses for sale (click — choose a house) |
| `/ibholo create event <date and time> <title>` | an event countdown |
| `/ibholo create info <title>` | an info board with your own lines |
| `/ibholo create balance` | your money on every map and bank — *personal: each player sees their own numbers* |
| `/ibholo create daily` | your daily reward streak (click — claim) — *personal: each player sees their own numbers* |
| `/ibholo create welcome` | a greeting with the player's name and money — *personal: each player sees their own numbers* |
| `/ibholo create shop` | the donation shop (with a map — that map's shop) |
| `/ibholo create shop-vip` | the VIP shop from shops/shop.yml (click — shop:vip) |
| `/ibholo create shop-legend` | the Legend shop from shops/shop.yml (click — shop:legend) |
| `/ibholo create shop-mixed` | the shop for everyone from shops/shop.yml, some items for ranks (click — shop:mixed) |
| `/ibholo create shop-battle` (1.6.0) | battle items: prices and recipes (click — shop:battle) |
| `/ibholo create auction` | the auction (with a map — that map's auction even in the hub; click — /ah) — *personal: each player sees their own numbers* |
| `/ibholo create quests` | quests of the player's map or of the given map (click — /quests) — *personal: each player sees their own numbers* |
| `/ibholo create pass` | season pass of the player's map or of the given map (click — /pass) — *personal: each player sees their own numbers* |
| `/ibholo create quests-top` | the map's best players at quests this month (with a map — that map; click — its quests) |
| `/ibholo create auction-top` | the map's top auction sellers this month (with a map — that map; click — its auction) |
| `/ibholo create eco-event` | the running or next economy event (click — the event list) |
| `/ibholo create kills-top` | a map's top kills: all time, week, day (in the hub give a map) |
| `/ibholo create kills-top-day` (1.5.7) | a map's top kills today only, no switching |
| `/ibholo create kills-top-week` (1.5.7) | a map's top kills this week only, no switching |
| `/ibholo create kills-top-all` (1.5.7) | a map's top kills of all time only, no switching |
| `/ibholo create online-top` | a map's top playtime: all time, week, day (in the hub give a map) |
| `/ibholo create sawmill` (1.5.6) | a sawmill: every player sees their own level, trees cut and earnings |
| `/ibholo create mine-level dig` (1.5.6) | a mine with the player's own level (`dig` — the mine's name) |
| `/ibholo create rtp` (1.5.6) | a sign for a random teleport zone: a pit, a portal |
| `/ibholo create online-top-day` (1.5.6) | a map's top playtime today only, no switching |
| `/ibholo create online-top-week` (1.5.6) | a map's top playtime this week only, no switching |
| `/ibholo create online-top-all` (1.5.6) | a map's top playtime of all time only, no switching |
| `/ibholo create awards` | the board of prizes for the tops: day, week, end of the wipe (no click) |
| `/ibholo create dmarket` | the donation market: how many lots (click — /dmarket) |
| `/ibholo create market` | market prices with arrows; in the hub give a map (click — /market) — *personal: each player sees their own numbers* |
| `/ibholo create orders` | the map's most valuable buy orders; in the hub give a map (click — /orders) — *personal: each player sees their own numbers* |
| `/ibholo create contracts` | the server contracts of a map: what to hand in and how much is done (click — /contracts) — *personal: each player sees their own numbers* |
| `/ibholo create achievements` | who has the most achievements on a map (click — /achievements) — *personal: each player sees their own numbers* |
| `/ibholo create liveauction` | the live auction: the lot, the bid and the time left (click — bid) — *personal: each player sees their own numbers* |
| `/ibholo create custom` | your own hologram: /ibholo text <name> title\|add, any colours and animations |
| `/ibholo create world-survival` | a sign above the Survival portal (green) |
| `/ibholo create world-anarchy` | a sign above the Anarchy portal (red) |
| `/ibholo create world-hub` | the hub sign: greeting, online on every map (personal) |

Templates `shop-<name>` appear by themselves for every named shop in `shops/shop.yml`.

<a id="holo-all"></a>
### Holograms of the whole server (all)

Add `all` instead of a map name, and the hologram joins all the maps. These are all the holograms that can do it:

**Money**

```
/ibholo create top all                  # the richest: the sum of money on all maps
/ibholo create week all                 # who earned the most this week
/ibholo create day all                  # who earned the most today
/ibholo create tops all                 # turns the pages: all time, week, day
/ibholo create top rubies               # rubies are shared by the whole server anyway, all is not needed
```

**Kills and playtime**

```
/ibholo create kills-top all            # kills: all time, week, day
/ibholo create online-top all           # playtime: all time, week, day
/ibholo create online-top-week anarchy  # playtime for one period: today, this week, all time (online-top-day, online-top-week, online-top-all)
```

**Hall of fame**

```
/ibholo create halloffame all           # who was 1st, 2nd and 3rd most often in all seasons
```

**Clans**

```
/ibholo create clans-top                # clans by level, always the whole server, all is not needed
/ibholo create clans-money all          # the richest clans
/ibholo create clans-kills all          # clans by kills
/ibholo create clans-wins all           # clans by war wins
/ibholo create clans-fame all           # the best clans of the last finished season, whichever map it was on
/ibholo create clan-wars all            # current wars on all maps
```

The other holograms (treasury, lottery, mine, quests, auction, market) belong to one map: give them a map name, not `all`.

### Buttons

A button opens a menu. A map may go at the end, for example `/ibholo create button auction:anarchy`.

| Command | Opens |
|---|---|
| `/ibholo create button bank` | Bank |
| `/ibholo create button top` | Top players |
| `/ibholo create button history` | History |
| `/ibholo create button shop` | Donation shop |
| `/ibholo create button pay` | Send money |
| `/ibholo create button daily` | Daily reward |
| `/ibholo create button lottery` | Lottery |
| `/ibholo create button goals` | Server goals |
| `/ibholo create button realty` | Real estate |
| `/ibholo create button privat-shop` | Private blocks |
| `/ibholo create button exchange` | Exchange |
| `/ibholo create button toprewards` | Top prizes |
| `/ibholo create button bounty` | Bounties |
| `/ibholo create button sell` | Sell all |
| `/ibholo create button halloffame` | Hall of fame |
| `/ibholo create button mapmoney` | Money between maps |
| `/ibholo create button account` | Shared accounts |
| `/ibholo create button insurance` | Insurance |
| `/ibholo create button referral` | Invite a friend |
| `/ibholo create button auction` | Auction |
| `/ibholo create button mail` | Mail |
| `/ibholo create button quests` | Quests |
| `/ibholo create button pass` | Season pass |
| `/ibholo create button events` | Economy events |
| `/ibholo create button menu` | Main menu |
| `/ibholo create button deposits` | Term deposits |
| `/ibholo create button boosters` | Boosters |
| `/ibholo create button jobs` | Jobs |
| `/ibholo create button orders` | Buy orders |
| `/ibholo create button market` | Market |
| `/ibholo create button dmarket` | Donation market |
| `/ibholo create button findshop` | Shop search |
| `/ibholo create button myshops` | My shops |
| `/ibholo create button vote` | Votes |
| `/ibholo create button sellchest` | Seller chest |
| `/ibholo create button achievements` | Achievements |
| `/ibholo create button collections` | Collections |
| `/ibholo create button contracts` | Contracts |
| `/ibholo create button liveauction` | Live auction |
| `/ibholo create button mystats` | My stats |
| `/ibholo create button topkills` | Top kills |
| `/ibholo create button toponline` | Top playtime |
| `/ibholo create button clan` | Clan |
| `/ibholo create button clantop` | Clan top |
| `/ibholo create button case:<id>` · `casino:crash` · `trader:<id>` · `open:<menu>` · `command:<...>` | case, casino game, NPC shop, own menu, any command |

### Move, change, remove

```
/ibholo list                            # the names of all holograms
/ibholo menu                            # the same list in a window: teleport, move, delete
/ibholo move kills-top-1                # move it to where you stand
/ibholo delete kills-top-1              # remove
/ibholo text kills-top-1 title &6TOP    # your own title
/ibholo set kills-top-1 map anarchy     # change the map
/ibholo text kills-top-1 clear          # back to the template's look
```

---

<a id="command-examples"></a>
## 55. Every command with an example

Copy a command and change the name and the numbers. The admin commands need OP or the permission from the next section.

<a id="player-commands"></a>
### Commands for players

**Nobody has to be given anything:** all these commands work for every player right away. If a feature is off in `config.yml`, its command isn't there either.

**Money**

```
/balance                      # how much money you have
/balance Steve                # how much another player has
/pay Steve 100                # send 100
/pay Steve 10 rubies          # send another currency
/pay                          # choose a player in a menu
/payrequest Steve 500         # ask a player for money
/paytoggle                    # stop or allow transfers to you
/history                      # where your money came from and went
/mystats week                 # income and expenses over a week
/baltop anarchy               # the richest on a map
/withdraw 1000                # turn money into a paper banknote
/coins withdraw 100           # turn money into coins
/exchange rubies dollars 10   # exchange currencies
/mapmoney anarchy 500         # move money to another map
/moveitems                    # moving items between anarchies
/arena                        # the window of arenas; /arena pvp-1 — straight into this one
/arena leave                  # leave the arena
/arena top week               # the top of arena fighters
/duel Steve 5000              # duels: the window or a challenge at once
/duel accept                  # accept a challenge, refuse it
/pvp                          # the same as /arena: the window of arenas; /pvp pvp-1 — straight into this one, /pvp leave — out
/pvpmode                      # whether you are in a fight, the newbie protection
/mapevents                    # events of the map: what is on and when the next one is
/mapevents start boss all     # start or stop an event
/contest                      # the current contest and your score
/courier                      # take a parcel
```

**Bank and loans**

```
/bank                         # open the bank
/bank deposit 5000            # put money in, interest grows
/bank withdraw all            # take everything out
/bank upgrade                 # next bank level
/loan take 1000               # take a loan
/loan repay all               # pay the loan back
/termdeposit open week 5000   # deposit for 7 days at a higher rate
/insurance buy 7              # insure your money for 7 days
/lend Steve 1000 10 7         # lend 1000 at 10 % for 7 days
/account create home          # a shared account called home
/account deposit home 500     # put 500 on it
```

**Trade and shops**

```
/trade Steve                   # safe exchange of items and money
/sell hand                     # sell what you hold
/sell all                      # sell everything that can be sold
/worth diamond                 # what an item costs
/ah                            # open the auction
/ah sell 500                   # sell the item in your hand for 500
/ah bid 100                    # start bidding from 100
/ah search diamond             # find lots
/ibmail                          # collect items and purchases
/ibmail send Steve Hi!           # send the item in your hand
/orders create diamond 64 60   # buy 64 diamonds at 60 each
/market buy diamond 10         # buy on the market
/dmarket sell 50               # sell the item in your hand for 50 rubies
/findshop diamond              # where players sell diamonds
/myshops                       # your shops and their stock
/donateshop                    # the donation shop
/sellchest buy                 # a chest that sells what is inside
/sellwand buy                  # a wand that sells a chest's contents
```

**Rewards and tasks**

```
/daily                    # the daily reward
/quests                   # daily and weekly quests
/pass                     # the season pass
/achievements             # achievements and titles
/collections              # hand in item sets
/contracts                # tasks for the whole server
/jobs join miner          # become a miner
/booster                  # earning boosters
/ibkit starter            # take a kit
/ibcase keys              # your case keys
/vote                     # vote for the server
/referral Steve           # say who invited you
/promo CODE               # enter a promo code
/goal give fountain 100   # chip in for a server goal
/events                   # what events are running
/toprewards               # prizes for the best earners
```

**Games**

```
/casino                  # all games in one menu
/coinflip 100 heads      # a bet of 100 on heads
/coinflip Steve 100      # challenge a player
/jackpot 500             # join the shared pot
/rps Steve 100           # rock paper scissors
/crash 100 2             # bet 100, take the money at x2
/roulette red 100        # 100 on red
/mines 100 5             # a field with 5 mines
/tower 100 easy          # climb the tower
/blackjack 100           # cards against the dealer
/lottery buy 5           # 5 lottery tickets
/bid 1000                # a bid in the live auction
/bounty set Steve 1000   # a reward for a player's head
```

**Private land**

```
/privat               # your private in a menu
/privat add Steve     # let a friend in
/privat shield 2      # a 2-hour shield against explosions
/privat clan chests   # open the chests to your clan
/phome 1              # teleport to private number 1
/realty               # houses for sale and rent
```

**Tops and menus**

```
/ibmenu                  # all features in one menu
/topkills week           # who killed the most this week
/toponline day anarchy   # who played the most today on Anarchy
/halloffame all          # the best of all seasons
/cmdprices               # which commands cost money
/subscriptions           # your regular payments
```

**Clan**

```
/clan create Wolves WOLF    # create a clan: name and tag
/clan invite Steve          # invite a player
/clan join Wolves           # join a clan
/clan role Steve officer    # change a role
/clan bank deposit 1000     # put money into the clan bank
/clan chest                 # the shared storage
/clan sethome               # set the clan home here
/clan home                  # go to the clan home
/clan tag                   # the look of the tag
/clan base                  # the clan base
/clan tasks                 # tasks of the week
/clan boost                 # more money for everyone for an hour
/clan salary officer 5000   # a weekly salary for officers
/clan bonus 500             # 500 to every member now
/clan ally FOX              # offer an alliance
/clan war FOX 20000         # a war with a stake
/clan top wins all          # clans by war wins
/clan fame                  # the clan hall of fame
/cc Hi!                     # a message to the clan
/ac Hi!                     # a message to the clan and allies
/clan leave                 # leave the clan
/clan info WOLF             # about any clan
/clan shop                  # the clan shop
/clan help                  # all clan commands
/clanbank info              # money in the clan bank
/helpers miner              # the miner helper at once
/buyer farm                 # the farm section of the buyer
/sellchest info             # what the selling chest does and its price
/sellwand info              # what the selling wand does and its price
```

<a id="admin-commands"></a>
### Commands for admins

**First setup**

```
/ibe setup               # setup by mouse, seven questions
/ibe editor              # prices, shops and switches in a menu
/ibe language en         # the plugin language; auto: every player their own
/ibe reload              # apply the changes in the files
/ibe doctor              # find mistakes in the settings
/ibe info                # version, database, status
/ibe backup              # make a copy of the balances
/ibe backups             # the list of copies
/ibe update              # check for a new version
/ibe network             # which servers of the network are running
/ibe import essentials   # bring balances from another plugin
/ibe confirm             # confirm a wipe, import or restore
```

**Players' money**

```
/ibe players                             # players and balances by mouse
/eco give Steve 1000                    # give money
/eco give Steve 50 rubies               # give another currency
/eco give Steve 1000 dollars anarchy    # give money on a certain map
/eco take Steve 500                     # take money
/eco set Steve 0                        # set an exact balance
/eco reset Steve                        # back to the starting balance
/eco history Steve                      # all operations of a player
/eco undo 125                           # undo operation number 125
/eco stats 7                            # the economy over 7 days
/ibe freeze Steve                       # freeze the money of a suspect
/ibe unfreeze Steve                     # unfreeze it
/ibe hide Steve                         # hide a player from the tops
/ibe startbalance dollars anarchy 500   # starting money of newcomers on a map
/ibe reset dollars anarchy 0            # wipe the money of a map
/treasury                               # the server treasury
/treasury give Steve 1000               # pay from the treasury
/dupecheck Steve                        # count a player's valuables
ibtopup Steve 100 order-1               # top-up from a website or the console
```

**Put it in the world**

```
/ibholo create top                 # a hologram with the richest players
/ibholo templates                  # all kinds of holograms
/ibholo delete top-1               # remove a hologram
/ibtrader presets                  # ready traders
/ibtrader create ore ore-buyer     # a trader who buys ore
/ibtrader holo all height 0.5      # raise the labels of all traders
/ibcase create box1 common         # a case on the block you look at
/ibcase givekey Steve common 3     # give 3 keys
/ibstatue podium                   # statues of the three richest
/slots create slot1                # a slot machine on the block you look at
/ibmine wand                       # The plugin's golden axe
/ibmine create iron                # a mine in the marked area
/ibmine interval iron 30           # refill it every 30 minutes
/realty add house1 sale 50000      # put a region up for sale
/clanadmin point create Center 6   # a capture point, radius 6
```

**Events and gifts**

```
/ibe open Steve bank           # open a menu for a player
/ibkits give Steve starter     # give a kit
/booster give Steve x2 60      # a x2 booster for 60 minutes
/goal create fountain 100000   # start a fundraiser
/contracts start random        # start a random contract
/bid start random              # start the live auction
/lottery draw                  # draw the lottery now
/toprewards payout week        # pay the weekly prizes now
/pass addxp Steve 100          # season pass XP
/achievements reset Steve      # start a player's achievements over
/sellchest give Steve          # give a seller chest
/sellwand give Steve 0         # a wand without a limit
/vote test Steve               # test the vote reward
/autobalance                   # the auto-balance report
```

**Order on the server**

```
/privat list Steve            # a player's privates
/privat delete                # delete the private you stand in
/privat cleanup 180           # privates of those away for 180 days
/realty free house1           # evict the owner
/ah admin list Steve          # a player's lots
/ah admin remove 15           # remove lot number 15
/loan forgive Steve           # forgive a loan
/clanadmin info WOLF          # everything about a clan
/clanadmin freeze WOLF        # freeze the clan bank
/clanadmin base WOLF remove   # remove a clan base
/clanadmin spy                # read clan chats
/ibmenus list                 # your own menus
/rubies help                  # the commands of this currency
/rubies history Steve         # the player's operations in this currency
/rubies reset Steve           # the starting balance again
```

<a id="every-command"></a>
### Every command: other names and what can follow it

All commands of the plugin. The other names work the same way. `rubies` stands for the command of any currency of yours. Names can be changed in the settings, see [custom command names](CONFIG.md#command-names). `give`, `reset`, `start` and the like are for admins, players do not see them in the hints.

| Command | Other names | Subcommands | Permission |
|---|---|---|---|
| `/ac` | `/allychat` | — | `ibeconomy.clan` |
| `/account` | `/sharedaccount` | `create` `deposit` `withdraw` `add` `remove` `delete` `list` | `ibeconomy.account` |
| `/achievements` | `/ach` | `reset` | `ibeconomy.achievements` |
| `/ah` | `/auction` | `sell` `sellinv` `bid` `player` `search` `my` `sales` `mail` `prices` `admin` | `ibeconomy.auction` |
| `/anarchymenu` | `/amenu` | — | — |
| `/anarchyservers` | `/anarchies` | — | — |
| `/announce` | `/obyava` | — | `ibeconomy.announce` |
| `/arena` | — | `leave` `top` | `ibeconomy.arena` |
| `/balance` | `/bal` `/money` | — | `ibeconomy.balance` |
| `/baltop` | `/balancetop` `/moneytop` | — | `ibeconomy.baltop` |
| `/bank` | — | `deposit` `withdraw` `upgrade` `info` | `ibeconomy.bank` |
| `/battleitems` | `/bitems` | `give` | `ibeconomy.battleitems` |
| `/bid` | `/liveauction` | `start` `stop` | `ibeconomy.auction.live` |
| `/blackjack` | `/bj` | — | — |
| `/booster` | `/boosters` `/boost` | `buy` `give` `clear` | `ibeconomy.booster` |
| `/bounty` | `/hunt` | `list` `set` | `ibeconomy.bounty` |
| `/buyer` | `/skup` | `put` `auto` `ores` `wood` `farm` `mobs` `fish` `blocks` `other` | `ibeconomy.buyer` |
| `/casino` | — | `coinflip` `jackpot` `rps` `crash` `roulette` `mines` `tower` `slots` `blackjack` `stats` | `ibeconomy.casino` |
| `/cc` | `/clanchat` | — | `ibeconomy.clan` |
| `/clan` | `/clans` | `create` `info` `list` `top` `join` `leave` `invite` `accept` `deny` `kick` `role` `transfer` `bank` `chest` `home` `sethome` `delhome` `chat` `tag` `shop` `levels` `settings` `rename` `desc` `rules` `mute` `unmute` `kit` `log` `disband` `help` `base` `tasks` `boost` `salary` `bonus` `ally` `unally` `war` `fame` | `ibeconomy.clan` |
| `/clanadmin` | — | `list` `info` `rename` `leader` `kick` `xp` `bank` `vault` `log` `freeze` `delete` `spy` `base` `point` | `ibeconomy.clan.admin` |
| `/clanbank` | `/cbank` | `info` `deposit` `withdraw` | `ibeconomy.clanbank` |
| `/cmdprices` | — | — | `ibeconomy.commandcost.list` |
| `/coinflip` | `/cf` | `accept` `deny` `cancel` `toggle` `stats` | — |
| `/coins` | `/coin` | `withdraw` `deposit` | `ibeconomy.coins` |
| `/collections` | `/collection` | — | `ibeconomy.collections` |
| `/contest` | — | — | `ibeconomy.contest` |
| `/contracts` | `/contract` | `start` `stop` | `ibeconomy.contracts` |
| `/courier` | — | — | `ibeconomy.courier` |
| `/crash` | — | `cashout` | — |
| `/daily` | `/reward` | — | `ibeconomy.daily` |
| `/dmarket` | `/rubymarket` | `sell` `sellinv` `player` `search` `my` `sales` `mail` `admin` | `ibeconomy.dmarket` |
| `/donateshop` | `/dshop` | `battle` `vip` `legend` `mixed` | `ibeconomy.shop` |
| `/drinks` | `/bar` | — | `ibeconomy.drinks` |
| `/duel` | `/duels` | `accept` `deny` `test` | `ibeconomy.duel` |
| `/dupecheck` | — | — | `ibeconomy.dupewatch` |
| `/eco` | `/economy` | `give` `take` `set` `reset` `history` `undo` `stats` | `ibeconomy.eco` |
| `/events` | `/ecoevents` | — | `ibeconomy.events` |
| `/exchange` | `/convert` | — | `ibeconomy.exchange` |
| `/findshop` | `/shops` | — | `ibeconomy.findshop` |
| `/goal` | `/goals` `/crowdfund` | `give` `create` `delete` `reset` `addcmd` `clearcmd` | `ibeconomy.goal` |
| `/halloffame` | `/hof` `/seasons` | — | `ibeconomy.halloffame` |
| `/helpers` | `/helper` | `miner` `forester` `farmer` `fisher` `hunter` | `ibeconomy.helpers` |
| `/history` | `/transactions` | — | `ibeconomy.history` |
| `/hubmenu` | — | — | — |
| `/ibcase` | `/cases` `/crates` | `keys` `history` `open` `create` `delete` `list` `templates` `template` `holo` `givekey` `takekey` `givetotem` `additem` `addprize` | — |
| `/ibeconomy` | `/ibe` `/ibeco` | `help` `reload` `info` `network` `currencies` `groups` `reset` `confirm` `cancel` `startbalance` `import` `history` `hide` `unhide` `menu` `backup` `backups` `restore` `freeze` `unfreeze` `frozen` `open` `holo` `update` `welcome` `editor` `search` `setup` `language` `doctor` `report` | `ibeconomy.admin` |
| `/ibholo` | `/ibhologram` | `create` `templates` `set` `text` `move` `delete` `list` `menu` `refresh` | `ibeconomy.holo` |
| `/ibkit` | — | — | `ibeconomy.kit` |
| `/ibkits` | `/joinkits` | `give` `reset` `list` `import` `reload` | `ibeconomy.kits.admin` |
| `/ibmenu` | `/ibm` | `admin` | `ibeconomy.menu` |
| `/ibmenus` | `/cmenu` | `open` `list` `reload` | — |
| `/ibmine` | `/mine` | `wand` `pos1` `pos2` `create` `copy` `set` `unset` `interval` `percent` `reset` `info` `list` `trees` `delete` | `ibeconomy.mine.admin` |
| `/ibstatue` | `/ibstatues` `/topstatue` | `podium` `set` `move` `remove` `list` `update` `holo` | `ibeconomy.statues.admin` |
| `/ibtool` | — | `give` | `ibeconomy.bigtools.admin` |
| `/ibtopup` | `/ibdonate` | — | — |
| `/ibtrader` | `/ibnpc` `/traders` | `create` `presets` `list` `info` `set` `additem` `addcommand` `removeitem` `items` `addtrade` `removetrade` `holo` `move` `open` `delete` | `ibeconomy.trader.admin` |
| `/insurance` | `/insure` | `buy` | `ibeconomy.insurance` |
| `/jackpot` | `/jp` | — | — |
| `/jobs` | `/job` | `join` `quit` | `ibeconomy.jobs` |
| `/lend` | `/p2ploan` | `accept` `deny` `repay` `list` | `ibeconomy.lend` |
| `/loan` | `/credit` | `info` `take` `repay` `forgive` | `ibeconomy.loan` |
| `/lottery` | `/lotto` | `info` `buy` `draw` | `ibeconomy.lottery` |
| `/mail` | `/parcels` `/ibmail` | `send` | `ibeconomy.auction` |
| `/mapevents` | — | `start` `stop` `tp` | `ibeconomy.mapevents` |
| `/mapmoney` | `/movemoney` | — | `ibeconomy.mapmoney` |
| `/market` | — | — | `ibeconomy.market` |
| `/mines` | — | — | — |
| `/moveitems` | `/itemmove` | — | `ibeconomy.moveitems` |
| `/myshops` | — | — | `ibeconomy.findshop` |
| `/mystats` | `/moneystats` | `day` `week` `month` | `ibeconomy.mystats` |
| `/orders` | `/order` | `create` `my` `search` `mail` | `ibeconomy.orders` |
| `/pass` | `/battlepass` | `addxp` | `ibeconomy.pass` |
| `/path` | `/newbie` | `start` `stop` | `ibeconomy.path` |
| `/pay` | — | — | `ibeconomy.pay` |
| `/payrequest` | `/requestmoney` | — | `ibeconomy.payrequest` |
| `/paytoggle` | `/togglepay` | — | `ibeconomy.paytoggle` |
| `/phome` | `/privathome` | — | `ibeconomy.privat.home` |
| `/privat` | `/privates` | `info` `list` `add` `remove` `view` `toggle` `shop` `home` `sethome` `repair` `upgrade` `shield` `hide` `holo` `effects` `menu` `clan` `give` `delete` `cleanup` | `ibeconomy.privat` |
| `/promo` | `/promocode` | — | `ibeconomy.promo` |
| `/pvp` | — | `leave` `top` | `ibeconomy.arena` |
| `/pvpmode` | — | `on` `off` | `ibeconomy.pvp` |
| `/quests` | `/tasks` | — | `ibeconomy.quests` |
| `/ranks` | `/privileges` | `my` `prefix` `removeprefix` `removejoin` | `ibeconomy.ranks` |
| `/realty` | `/estate` `/houses` | `list` `buy` `rent` `extend` `my` `info` `sell` `tp` `add` `remove` `free` `cleanup` | `ibeconomy.realty` |
| `/referral` | `/ref` `/invitedby` | — | `ibeconomy.referral` |
| `/roulette` | — | `red` `black` `green` | — |
| `/rps` | — | `accept` `deny` | — |
| `/rubies` | `/ruby` | `pay` `top` `help` `give` `take` `set` `reset` `history` | — |
| `/sell` | — | `hand` | `ibeconomy.sell` |
| `/sellchest` | — | `info` `buy` `give` | `ibeconomy.sellchest` |
| `/sellwand` | — | `info` `buy` `give` | `ibeconomy.sellchest` |
| `/shop` | `/store` | — | `ibeconomy.shop.use` |
| `/slots` | — | `create` `delete` `list` | — |
| `/smith` | — | — | `ibeconomy.smith` |
| `/stickers` | `/sticker` | `off` `give` | `ibeconomy.stickers` |
| `/storage` | `/sklad` | — | `ibeconomy.storage` |
| `/survivalmenu` | `/smenu` | — | — |
| `/survivalservers` | `/survivals` | — | — |
| `/termdeposit` | `/term` | `list` `open` `close` | `ibeconomy.termdeposit` |
| `/topkills` | `/killtop` | `day` `week` `wipe` | `ibeconomy.playertops` |
| `/toponline` | `/playtop` | `day` `week` `wipe` | `ibeconomy.playertops` |
| `/toprewards` | `/topprizes` | `info` `payout` | `ibeconomy.toprewards` |
| `/tops` | `/stats` | — | `ibeconomy.tops` |
| `/tower` | — | — | — |
| `/trade` | `/ibtrade` | `accept` `deny` | `ibeconomy.trade` |
| `/trap` | `/trapka` | `give` | `ibeconomy.trap` |
| `/treasury` | — | `info` `give` `take` `add` | `ibeconomy.treasury` |
| `/vote` | — | `top` `test` | `ibeconomy.vote` |
| `/withdraw` | `/banknote` | — | `ibeconomy.banknote` |
| `/worth` | — | — | `ibeconomy.worth` |

---

<a id="all-permissions"></a>
## 56. All permissions: who has what

Ordinary players already have everything they need. Permissions are needed when you want to give more, or take a command away. With LuckPerms:

```
/lp group vip permission set ibeconomy.daily.vip true             # give a permission to a rank
/lp group default permission set ibeconomy.casino false           # take a command away from everyone
/lp user Steve permission set ibeconomy.holo true                 # give one player a permission
```

**Everyone has them at once, nothing to give**

| Permission | Command |
|---|---|
| `ibeconomy.balance` | `/balance` |
| `ibeconomy.balance.others` | `/balance <player>` |
| `ibeconomy.pay` | `/pay` |
| `ibeconomy.baltop` | `/baltop` |
| `ibeconomy.paytoggle` | `/paytoggle` |
| `ibeconomy.banknote` | `/withdraw` |
| `ibeconomy.bank` | `/bank` |
| `ibeconomy.exchange` | `/exchange` |
| `ibeconomy.payrequest` | `/payrequest` |
| `ibeconomy.history` | `/history` |
| `ibeconomy.account` | `/account` |
| `ibeconomy.banknote.personal` | `/withdraw <amount> [currency] <player>` |
| `ibeconomy.loan` | `/loan` |
| `ibeconomy.termdeposit` | `/termdeposit` |
| `ibeconomy.menu` | `/ibmenu` |
| `ibeconomy.daily` | `/daily` |
| `ibeconomy.lottery` | `/lottery` |
| `ibeconomy.bounty` | `/bounty` |
| `ibeconomy.casino` | `/casino` |
| `ibeconomy.casino.coinflip` | `/coinflip` |
| `ibeconomy.casino.jackpot` | `/jackpot` |
| `ibeconomy.casino.rps` | `/rps` |
| `ibeconomy.casino.crash` | `/crash` |
| `ibeconomy.casino.roulette` | `/roulette` |
| `ibeconomy.casino.mines` | `/mines` |
| `ibeconomy.casino.tower` | `/tower` |
| `ibeconomy.casino.blackjack` | `/blackjack` |
| `ibeconomy.casino.slots` | `/slots` |
| `ibeconomy.coinflip` | `/coinflip` |
| `ibeconomy.sell` | `/sell` |
| `ibeconomy.worth` | `/worth` |
| `ibeconomy.shop` | `/donateshop` |
| `ibeconomy.subscriptions` | `/subscriptions` |
| `ibeconomy.coins` | `/coins` |
| `ibeconomy.clanbank` | `/clanbank` |
| `ibeconomy.trade` | `/trade` |
| `ibeconomy.trader.use` | Trade with NPC traders |
| `ibeconomy.case.use` | Open cases |
| `ibeconomy.sign.use` | Use shop signs |
| `ibeconomy.sign.create.trade` | Create your own `[Trade]` sign |
| `ibeconomy.halloffame` | `/halloffame` |
| `ibeconomy.mapmoney` | `/mapmoney` |
| `ibeconomy.realty` | `/realty` |
| `ibeconomy.realty.tp` | `/realty tp <region>` |
| `ibeconomy.earn` | `earnings` |
| `ibeconomy.goal` | `/goal` |
| `ibeconomy.referral` | `/referral` |
| `ibeconomy.insurance` | `/insurance` |
| `ibeconomy.lend` | `/lend` |
| `ibeconomy.promo` | `/promo` |
| `ibeconomy.toprewards` | `/toprewards` |
| `ibeconomy.privat` | `/privat` |
| `ibeconomy.privat.home` | `/phome` |
| `ibeconomy.auction` | `/ah` · `/ibmail` |
| `ibeconomy.clan` | `/clan` · `/cc` · `/ac` |
| `ibeconomy.dmarket` | `/dmarket` |
| `ibeconomy.playertops` | `/topkills` · `/toponline` |
| `ibeconomy.orders` | `/orders` |
| `ibeconomy.market` | `/market` |
| `ibeconomy.findshop` | `/findshop` · `/myshops` |
| `ibeconomy.sellchest` | `/sellchest` · `/sellwand` |
| `ibeconomy.commandcost.list` | `/cmdprices` |
| `ibeconomy.vote` | `/vote` |
| `ibeconomy.achievements` | `/achievements` |
| `ibeconomy.collections` | `/collections` |
| `ibeconomy.contracts` | `/contracts` |
| `ibeconomy.auction.live` | `/bid` |
| `ibeconomy.mystats` | `/mystats` |
| `ibeconomy.quests` | `/quests` |
| `ibeconomy.path` | `/path` |
| `ibeconomy.moveitems` | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | no daily limit, nobody has it |
| `ibeconomy.arena` | arenas: enter, leave, the top |
| `ibeconomy.arena.bypass` | walk into a closed arena without the entrance |
| `ibeconomy.duel` | duels for a stake |
| `ibeconomy.pvp` | `/pvpmode`: the fight and the newbie protection |
| `ibeconomy.pvp.toggle` | `/pvpmode on` and `/pvpmode off`, `toggle.enabled` is needed too |
| `ibeconomy.combat.bypass` | commands work during a fight |
| `ibeconomy.mapevents` | the window of events |
| `ibeconomy.mapevents.admin` | `/mapevents start`, `stop` and `tp`, the "Teleport" button in the chat |
| `ibeconomy.contest` | the contest window |
| `ibeconomy.courier` | take parcels |
| `ibeconomy.battleitems` | craft, see and use battle items |
| `ibeconomy.battleitems.admin` | give battle items |
| `ibeconomy.trap` | craft, see and use the trap |
| `ibeconomy.trap.admin` | give the trap |
| `ibeconomy.pass` | `/pass` |
| `ibeconomy.jobs` | `/jobs` |
| `ibeconomy.kit` | `/ibkit` |
| `ibeconomy.booster` | `/booster` |
| `ibeconomy.events` | `/events` |

**OP has them. To give one to a moderator, use the commands above**

| Permission | Command |
|---|---|
| `ibeconomy.bypass.playtime` | Can send money before `pay.min-playtime-minutes` |
| `ibeconomy.pay.all` | `/pay * <amount>` |
| `ibeconomy.eco` | `/eco give\|take\|set\|reset` |
| `ibeconomy.eco.history` | `/eco history <player>` |
| `ibeconomy.eco.audit` | `/eco audit` (1.6.2) |
| `ibeconomy.protection.alerts` | Receive protection alerts |
| `ibeconomy.eco.undo` | `/eco undo <id>` |
| `ibeconomy.eco.stats` | `/eco stats [days]` |
| `ibeconomy.treasury` | `/treasury` |
| `ibeconomy.treasury.manage` | `/treasury give\|take\|add` |
| `ibeconomy.loan.admin` | `/loan info\|forgive <player>` |
| `ibeconomy.lottery.admin` | `/lottery draw` |
| `ibeconomy.open` | `/ibeconomy open <player> <menu>` |
| `ibeconomy.holo` | `/ibholo` |
| `ibeconomy.trader.admin` | `/ibtrader` |
| `ibeconomy.case.admin` | `/ibcase` |
| `ibeconomy.casino.admin` | `/slots create\|delete` |
| `ibeconomy.update.notify` | Told on join about a new IB Economy version |
| `ibeconomy.sign.create.buy` | `[Buy]` |
| `ibeconomy.sign.create.sell` | `[Sell]` |
| `ibeconomy.sign.create.sellall` | Create `[SellAll]` signs (sell everything with one click) |
| `ibeconomy.sign.admin` | Open and break other players' shop chests and signs |
| `ibeconomy.realty.admin` | `/realty add\|remove\|free\|cleanup` |
| `ibeconomy.mine.admin` | `/ibmine` |
| `ibeconomy.goal.admin` | `/goal reset <goal>` |
| `ibeconomy.toprewards.admin` | `/toprewards payout` |
| `ibeconomy.privat.admin` | `/privat give\|delete\|list <player>\|cleanup` |
| `ibeconomy.auction.admin` | `/ah admin list\|remove\|clear` · `/bid start\|stop` |
| `ibeconomy.clan.admin` | `/clanadmin` |
| `ibeconomy.contracts.admin` | `/contracts start\|stop` |
| `ibeconomy.achievements.admin` | `/achievements reset` |
| `ibeconomy.mystats.others` | `/mystats <player>` |
| `ibeconomy.orders.admin` | Close other players' orders |
| `ibeconomy.findshop.teleport` | Teleport to a shop from `/findshop` |
| `ibeconomy.sellchest.admin` | Give, open and break any seller chest |
| `ibeconomy.vote.admin` | `/vote test` |
| `ibeconomy.autobalance` | `/autobalance` |
| `ibeconomy.dupewatch` | `/dupecheck` |
| `ibeconomy.pass.admin` | `/pass addxp` |
| `ibeconomy.menus.admin` | `/ibmenus` |
| `ibeconomy.statues.admin` | `/ibstatue` |
| `ibeconomy.kits.admin` | `/ibkits` |
| `ibeconomy.booster.admin` | `/booster give\|clear` |
| `ibeconomy.admin` | `/ibeconomy` |
| `ibeconomy.menu.admin` | `/ibmenu admin` |
| `ibeconomy.quickedit` | Shift+right click on a hologram, villager, statue or case opens its editor card (1.5.6) |
| `ibeconomy.sellwand.use` | `/sellwand` |

**Nobody has them. Give them to ranks yourself**

| Permission | What it gives |
|---|---|
| `ibeconomy.protection.bypass` | Never frozen automatically |
| `ibeconomy.bypass.tax` | No transfer tax |
| `ibeconomy.bypass.cooldown` | No transfer cooldown |
| `ibeconomy.top.exempt` | Never shown in the top |
| `ibeconomy.tax.exempt` | No wealth tax |
| `ibeconomy.deathloss.exempt` | No money loss on death |
| `ibeconomy.bounty.exempt` | Cannot be targeted by bounties |
| `ibeconomy.bypass.paylimit` | No daily transfer limit |
| `ibeconomy.daily.vip` · `ibeconomy.daily.premium` | Daily reward multipliers (`daily.multipliers`, any permission can be added) |
| `ibeconomy.trader.remote` | 1.4.8: open traders from menu buttons without walking to the NPC (`…remote.<shop>` — one shop) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.casino.unlimited` | No daily play limit in the casino |
| `ibeconomy.jobs.vip` | More jobs at once |
| `ibeconomy.dupewatch.bypass` | Not checked by the dupe watch |
| `ibeconomy.topup` | `ibtopup` from a player (only with `donations.console-only: false`); the console never needs it |
| `ibeconomy.privat.unlimited` · `ibeconomy.privat.limit.<n>` | more privates: `privat.limit.5` — 5 per map |
| Any permission from `playtime-rewards.rewards.<name>.permission` (example `ibeconomy.reward.vip`) | That playtime reward (the biggest one wins with `mode: best`) |
| `ibeconomy.earn.vip` | Bonus to mob and ore money (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | Not checked by alt protection |
| `ibeconomy.realty.unlimited` | No limit on owned regions |
| `ibeconomy.referral.late` | `/referral` after `claim-within-minutes` |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | All paid commands free · one command free |

---

<a id="where-placeholders"></a>
## 57. Placeholders and tags: where to put them

A placeholder is a word like `%ibeco_balance_short%`. The game shows a number or a text instead of it. PlaceholderAPI must be installed; the plugin adds its placeholders by itself.

| Where it appears | Where to write it | Then |
|---|---|---|
| nickname in TAB and above the head | `plugins/TAB/groups.yml`: `tabprefix`, `tagprefix`, `tabsuffix`, `tagsuffix` | `/tab reload` |
| scoreboard on the right | `plugins/TAB/config.yml`: `scoreboard` | `/tab reload` |
| text above and below the player list | `plugins/TAB/config.yml`: `header-footer` | `/tab reload` |
| chat with CMI | `plugins/CMI/Settings/Chat.yml`: `GeneralFormat`, `GroupFormat` | `/cmi reload` |
| your own hologram | `/ibholo create info1 custom`<br>`/ibholo text info1 add &7Online: &a%ibeco_online%` | — |
| your own menu | `plugins/IBEconomy/menus/*.yml`: `title`, `name`, `lore` | `/ibmenus reload` |

**Check it in game:** the command shows what the player sees. If you see the placeholder itself, there is a mistake in it, PlaceholderAPI is missing, or its feature is off in `config.yml`.

```
/papi parse me %ibeco_balance_short%
```

All placeholders in full with examples are [in the list](#all-placeholders).

<a id="name-tags"></a>
### For the nickname

| | | |
|---|---|---|
| `%ibeco_clan_tag_%` | [WOLF] | the clan tag in its colours, with a space after it |
| `%ibeco_clan_tag%` | [WOLF] | the same without the space |
| `%ibeco_clan_tag_plain%` | WOLF | the tag without colours |
| `%ibeco_title%` |  | the achievement title the player chose |

All 29 clan tag styles with their codes are [here](#clan-tags), step by step for TAB and chat: [here](#clan-tab-chat).

**Example.** Rank, clan, name and title in TAB:

```yaml
_DEFAULT_:
  tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tabsuffix: " %ibeco_title%"
```

<a id="hologram-tags"></a>
### Tags for holograms

They work only inside holograms: in `/ibholo text` and in `holograms/holograms-templates.yml`.

| | |
|---|---|
| `{line}` | a dividing line |
| `{map}` | the map of the hologram |
| `{player}` | the player's name, for personal holograms |
| `{online}` | how many players are online |
| `{balances}` | the player's money on every map, for personal holograms |
| `{rows:top}` · `{rows:week}` · `{rows:day}` | the richest; who earned the most in a week, in a day |
| `{clans:level:10}` · `{clans:money:10}` · `{clans:kills:10}` · `{clans:wins:10}` | ten best clans |
| `{clans:fame:3}` · `{clanwars:5}` | the clan hall of fame; current wars |
| `{stats:kills-week:10}` · `{stats:online-day:10}` | top kills and playtime |
| `{bounties:5}` · `{orders:5}` · `{market:5}` | the biggest bounties, the best orders, market prices |
| `{treasury}` · `{total}` · `{richest}` · `{earned-today}` | the treasury, all money, the richest player, earned today |
| `{prizes:week}` · `{rates}` | prizes of the week; exchange rates |
| `{countdown}` | time left until the event |
| `{bar:40}` · `{bar:3/10}` | a progress bar |
| `{if:%ibeco_daily_ready%?Yes\|No}` | one text or the other |
| `{t:ht-top-title}` | a text from the language file |
| `{anim:shimmer,#FFD36E,#FFFFFF,bold:TEXT}` | a glint runs over the text |
| `{anim:gradient,#34D399,#60A5FA:TEXT}` | two flowing colours |
| `{anim:wave,#C084FC,#F0ABFC:TEXT}` | a wave |
| `{anim:rainbow:TEXT}` | a rainbow |
| `{anim:pulse,#8B0000,#FF3B3B:TEXT}` | pulsing |
| `{anim:blink,&a:TEXT}` | blinking |
| `{anim:type:TEXT}` | a typewriter |
| `{anim:scroll:TEXT}` | a running line |
| `&a` · `&l` · `&#FF8800` | colour, bold, any colour by its code |

```
/ibholo create sign1 custom
/ibholo text sign1 title {anim:shimmer,#FFD36E,#FFFFFF,bold:SURVIVAL}
/ibholo text sign1 add {line}\n&7Online: &a%ibeco_online_survival%
```

<a id="command-words"></a>
### Commands in prizes and goods: which words you can use

Prizes, goods, quests, kits, votes and promo codes can run **console commands**. Write them without `/` (with it works too). Words in `%…%` are replaced with the real values:

| Word | What it becomes | Where it works |
|---|---|---|
| `%player%` | the name of the player | everywhere |
| `%uuid%` | his UUID | everywhere |
| `%ibeco_balance%` and any other | any [placeholder of the plugin](#all-placeholders) or of PlaceholderAPI (1.6.0) | everywhere, while the player is online |
| `%map%` | the map of the prize | boss, contests, arenas, achievements, collections, contracts, the live auction, hall of fame |
| `%place%` | the place | prizes for tops |
| `%level%` · `%job%` | the level and the job | commands for a job level |
| `%streak%` | days in a row | `/daily` |
| `%inviter%` | who invited the player | invitations |
| `%amount%` | how much was paid | regular payments |
| `%time%` | for how long | a rank from a case |
| `%goal%` | the name of the goal | server goals |

**Ready commands**

```
lp user %player% parent addtemp vip 3d  # VIP for 3 days (LuckPerms)
lp user %player% parent add vip         # VIP forever (LuckPerms)
ibcase givekey %player% donate 1        # a case key
ibkits give %player% starter            # a kit
rubies give %player% 50                 # 50 rubies
eco give %player% 1000                  # 1000 dollars
ibtool give %player% drill              # a 3×3 tool
stickers give %player% heroes           # a sticker pack
say %player% has beaten the boss! Balance: %ibeco_balance_formatted%  # write to everyone, with a placeholder
```

> [!WARNING]
> Do not put placeholders whose text players write themselves (their own prefix, a nickname from another plugin) into console commands: a player could add something extra to the command.

---

<!-- 1.5.4 -->
<a id="v154"></a>
## 58. New in 1.5.4: shops, privileges, sawmill, buyer, storage

Every feature here has its own file, so `config.yml` stays short. In every file `enabled: false` switches the feature off. After editing type `/ibe reload`. The files are created on the first start of 1.5.4; nothing you changed before is touched.

| What it is | How to open | File in `plugins/IBEconomy/` |
|---|---|---|
| [Shop by category](#server-shop) | `/shop` | `shops/server-shops.yml` |
| [3×3 tools](#big-tools) | `/ibtool give` | `game/big-tools.yml` |
| [Menus of a map](#map-menus) | `/anarchymenu` · `/survivalmenu` | `menus/anarchy.yml` · `menus/survival.yml` |
| [Privileges](#ranks) | `/ranks` | `game/ranks.yml` |
| [Kits window](#kits-window) | `/ibkit` | `game/kits.yml` |
| [Stickers](#stickers) | `/stickers` | `game/stickers.yml` |
| [Mine and sawmill](#sawmill) | `/ibmine` | `game/zones.yml` |
| [Buyer](#buyer) | `/buyer` | `shops/buyer.yml` |
| [Personal storage](#personal-storage) | `/storage` | `shops/storage.yml` |
| [Smith](#smith) | `/smith` | `shops/smith.yml` |
| [Drinks](#drinks) | `/drinks` | `shops/drinks.yml` |
| [Paid announcements](#announce) | `/announce` | `shops/announce.yml` |
| [Tops window](#tops-window) | `/tops` | `game/tops.yml` |
| [Win screen](#win-screen) | — | `game/win-screen.yml` |
| [Quest villagers](#quest-npcs) | `/helpers` | `game/quest-npcs.yml` |
| [Clan kit, rules and mute](#clan-extras) | `/clan kit` | `clans/clans.yml` |
| [Whole inventory and sales history](#sale-history) | `/ah sellinv` · `/ah sales` | — |
| [The editor: traders, kits, cases](#editor-154) | `/ibe editor` | `game/kits.yml`, `cases/cases-templates.yml` |
| [The site in tooltips](#server-site) | — | `config.yml` |

<a id="v154-maps"></a>
### First of all: put your own maps there

Many of the files have a `maps:` line. The feature works only on the maps written there, on others the player sees "works only on maps …". The plugin does not know how your worlds are called, so write them yourself. A group from `world-groups` in `config.yml` means all its worlds at once, the Nether and the End too. A world name means that world only.

```yaml
maps: [anarchy]                                # the group: overworld, Nether and End
maps: [anarchy, anarchy2]                      # two groups
maps: [anarchy2, anarchy2_nether, anarchy2_the_end]   # single worlds that are in no group
maps: []                                       # every map
```

The world names are the folder names on the server. An admin who opens such a menu on a wrong map also sees which file to edit.

<a id="server-shop"></a>
### Shop by category

`/shop` opens the shop of the map the player stands on. The plugin sorts every Minecraft item into categories by itself, so you don't have to list thousands of items. Items of newer versions appear only where they exist.

Easier with the mouse (1.6.0): `/ibe editor` → page 2 → «Map shops». Choose the shop of a map: the categories stand where players see them. A click opens the goods: click an item to change its price, currency, amount or enchantments. A right click on a category changes its name, icon and multiplier. To add a good, click an item in your own inventory. Every change can be undone.

The categories "Stickers", "Kits", "Boosters" and "Sell" are buttons: a left click opens what is inside (packs, kits, prices), a right click opens the button itself: name, icon, on/off.

1. Open `shops/server-shops.yml`, find your shop and put your maps into its `maps:`.
2. The buy price is counted by itself: the price from `shops/prices.yml` × `markup`. With `markup: 5` buying is five times dearer than selling.
3. Want another price for one item — write it in `prices` of the category, in coins or rubies. `0` takes the item off sale.
4. Type `/ibe reload` and `/shop`.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
shops:
  survival:
    maps: [survival]        # YOUR maps
    markup: 5               # buying is 5 times dearer than selling
    categories:
      ores:
        slot: 5
        icon: DIAMOND
        name: "&bOres"
        auto: ores          # the plugin collects ores and ingots itself
        prices:
          DIAMOND: 400                             # own price for one item
          ELYTRA: {buy: 500, currency: rubies}     # for rubies
          TNT: 0                                   # not for sale
```

In the window a left click buys, a right click sells one item, Shift + right click sells everything. Weapons, armour with enchantments, books, potions, spawners and 3×3 tools are written in `items`: the file has a ready example of each. A bought spawner remembers its mob and can be picked up with a Silk Touch pickaxe.

**Price `0` and `remove`.** With the price `0` players can't buy the item, but can still sell it right there; a red line says "Not for sale here, we only buy it from you". To hide the item from the category completely, write `remove: [ELYTRA]` in it. So on Survival the elytra is only in "Gear": the plain one for coins, the enchanted ones for rubies.

`guard: 1.4` protects you from "bought and sold dearer": the buy price is never below what the server pays for this item right now, with all boosters and events.

<p align="center"><a href="images/gallery/1.5.4-shop.png"><img src="images/gallery/1.5.4-shop.png" alt="Shop by categories: Survival, Anarchy, blocks, prices, spawners" width="800"></a><br><sub>Shop by categories: Survival, Anarchy, blocks, prices, spawners</sub></p>

<p align="center"><a href="images/gallery/1.5.4-shop-sections.png"><img src="images/gallery/1.5.4-shop-sections.png" alt="Gear: armour, weapons, tools, battle, potions, books" width="800"></a><br><sub>Gear: armour, weapons, tools, battle, potions, books</sub></p>

<a id="big-tools"></a>
### 3×3 tools

A pickaxe or a shovel that breaks a 3×3×3 cube with one blow, 27 blocks: 3 high, 3 wide, 3 deep. It is sold in the Anarchy shop, or you give it yourself:

```
/ibtool give Steve drill
```

Claims are safe: each of the 27 blocks is broken by the player's own ordinary break, so WorldGuard, private blocks and other claim plugins allow or deny every block. Chests, spawners, signs and clan hearts never break. In a mine and in the sawmill it breaks one block. Shift breaks one block too. Jobs pay for one block, not for all 27. `maps` and `disabled-maps` in `game/big-tools.yml` say where it works.

<p align="center"><a href="images/gallery/1.5.4-big-tools.png"><img src="images/gallery/1.5.4-big-tools.png" alt="3×3 tools" width="800"></a><br><sub>3×3 tools</sub></p>

<a id="multi-tools"></a>
#### Multi-tools (1.6.2)

A pickaxe, a shovel, an axe and a hoe in one item: **Shift + right click** turns it into the next one, enchantments and durability stay. Efficiency X, Unbreaking V, Fortune III. There are two: the ordinary one and the 3×3 one. In the shop the picture changes every second.

<p align="center"><a href="images/gallery/1.6.2-multi-tool.png"><img src="images/gallery/1.6.2-multi-tool.png" alt="The 3×3 multi-tool: four tools in one" width="640"></a><br><sub>The 3×3 multi-tool: four tools in one</sub></p>

```
/ibtool give Steve multi
/ibtool give Steve multi-3x3
```

Sold in the Anarchy shop: "Gear" → "Tools" and "3×3 tools". The prices are in `shops/server-shops.yml`, the enchantments and the list of tools (`modes`) in `game/big-tools.yml`. On updating they are added by themselves; shop lines you changed yourself stay as they are.

<a id="special-goods"></a>
### Runes, totems and special goods (1.6.2)

In the Anarchy shop, "Gear" has two new tabs after the weapons, and the armour tab has four unbreakable shields.

<p align="center"><a href="images/gallery/1.6.2-shop-gear.png"><img src="images/gallery/1.6.2-shop-gear.png" alt="Gear in the Anarchy shop: shields, runes and totems, special goods" width="800"></a><br><sub>Gear in the Anarchy shop: shields, runes and totems, special goods</sub></p>

**Runes, totems and shields** work while they are in the second hand; what each one gives is written on it in the language of the player's game. A totem still saves from death once and is used up then.

| Name | What it gives | Rubies |
|---|---|---|
| Rune of Strength | +30% damage, −30% speed | 139 |
| Rune of Resistance | +1 knockback resistance, +10% speed, +10% damage, −4 health | 179 |
| Rune of Speed | +6 health, +20% speed, +20% attack speed, −15% damage | 79 |
| Rune of Absorption | −50% health, +20% speed, +50% damage | 479 |
| Heavenly Rune | +4 health, +120% attack speed | 479 |
| Supplementing Rune | +20 health, +20% damage | 479 |
| Rune of Luck | +1 luck, +2 health | 199 |
| Totem - strong health I | +4 health | 49 |
| Totem - strong health II | +20 health | 119 |
| Totem - strength | +4 damage, −4 health | 79 |
| Totem - fortification | +10% speed, +4 armour, +4 armour toughness | 99 |
| Totem - speed | +6 health, +20% speed, +20% attack speed, −15% damage | 99 |
| Totem - brute | +30% damage, −30% speed | 119 |
| Totem - balance | +4 health, +8% speed, +8% damage | 119 |
| Unbreakable shield | — | 79 |
| Unbreakable shield - strong health | +10 health | 179 |
| Unbreakable shield - strength | +20% damage | 239 |
| Unbreakable shield - hunter | +10% speed, +10% attack speed, −2 armour | 199 |

**Special** has unbreakable netherite armour and elytra, the wanderer's armour, divine tools that break 3×3×3, the farm sword, the driller's shard (digs twice as fast from the second hand), a bow, a crossbow, a trident, a spear (on versions that have spears) and self-igniting TNT. The powerful TNT breaks obsidian with a chance of 10%. Claims stay safe: TNT can't be placed or explode where it is not allowed.

```
/ibtool give Steve god-pickaxe
```

**Your own item with properties** in `shops/server-shops.yml`: where it works (`offhand`, `hand`, `head`, `chest`, `legs`, `feet`), what and how much.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
my-rune: {item: AMETHYST_SHARD, item-name: "&eMy rune", attributes: ["offhand attack_damage +10%", "offhand max_health +4"], shine: true, max-stack: 1, price: 100, currency: rubies}
```

<a id="power-blocks"></a>
### Upgraded blocks (1.6.2)

Sold in the Anarchy shop, the category "Upgraded blocks". Put such a block down and use it as an ordinary one; break it with a pickaxe and it drops with the same properties. An explosion knocks it out whole, with everything inside.

<p align="center"><a href="images/gallery/1.6.2-power-blocks.png"><img src="images/gallery/1.6.2-power-blocks.png" alt="Upgraded blocks: the category in the shop, the chunk loader and the super furnace" width="800"></a><br><sub>Upgraded blocks: the category in the shop, the chunk loader and the super furnace</sub></p>

| Block | What it does | Rubies |
|---|---|---|
| Efficient furnace | Works 3 times faster than an ordinary furnace! | 12 |
| Furnace of luck | Smelts 2 times more than you put in (32 ore = 64 ingots) | 29 |
| Fuel furnace | Fuel lasts 3 times longer than in an ordinary furnace | 9 |
| Combo furnace | Can do everything 2 furnaces can: Efficient + Luck | 39 |
| Super furnace | Can do everything all 3 furnaces can: Efficient + Luck + Fuel | 44 |
| Efficient brewing stand | Works 3 times faster than an ordinary brewing stand! | 13 |
| Fuel brewing stand | Uses 3 times less fuel than an ordinary one | 11 |
| Combo brewing stand | Can do everything both stands can: Efficient + Fuel | 19 |
| Everlasting anvil | This anvil never breaks when it is used | 9 |
| Chunk loader | Keeps chunks loaded even when you are not near! | 1299 |

**The chunk loader** keeps 4 chunks around itself loaded (81 chunks), also after a restart: hoppers, furnaces and redstone go on working while nobody is near. Right click it once in 24 hours; an hour before the end the owner gets a message. One player may have 2 loaders, 20 work on the whole server: many loaders make a server slower. Plants grow and mobs appear only next to players, that is how Minecraft works.

Give one yourself:

```
/ibtool give Steve super-furnace
/ibtool give Steve chunk-loader
```

Speed, luck, fuel, radius and limits: `/ibe editor` → page 2 → "Upgraded blocks", or `game/power-blocks.yml`. Luck doesn't multiply a wet sponge (`no-luck`), otherwise it could be copied endlessly.

<a id="map-menus"></a>
### Menus of a map

Two ready menus: Anarchy and Survival. Each opens only on its own maps, on every other map it does not open at all: not by a command, not by the item in the hand, not by a button or a hologram.

Your maps are called differently (say, `anarchy2` and its End)? Write them in `maps:` of the menu file. On a map without its own menu the item in the hand opens the main menu, as before.

```yaml
# plugins/IBEconomy/menus/anarchy.yml
maps: [anarchy]
hand-item: true
command: [anarchymenu, amenu]
```

**How a player gets to a map.** Hub menu → ANARCHY → choosing a server → "Anarchy 1" → the Anarchy hub, where the Anarchy menu already works. SURVIVAL is the same, but goes straight to the map. "Back" in the choice returns to the hub menu. The choice windows are `menus/anarchy-servers.yml` and `menus/survival-servers.yml`: by default the button leads to the first world that exists: `anarchy_hub`, `anarchy`, `anarchy1`; for Survival — `survival`, `survival1`.

```yaml
# plugins/IBEconomy/menus/anarchy-servers.yml
  anarchy1:
    slot: 13
    name: "&c&l{t:srv-anarchy} 1"
    actions:
      any: ["[close]", "[action] world:anarchy_hub|anarchy|anarchy1"]
```

**A second server.** In the same file a ready button `anarchy2` is hidden behind `#`. Remove the `#`, write your world and the slots: two buttons — 12 and 14, three — 11, 13, 15. Don't forget to add the new map to `maps:` of `menus/anarchy.yml`.

**The RTP button** in the Anarchy menu works from the hub too: `[action] rtp:anarchy_hub>anarchy` sends a player from the world `anarchy_hub` to a random place of `anarchy`, and on the map itself it is a plain `/rtp`. Other names — the same way: `hub>map`, several pairs with a comma. A plugin with `/rtp` is needed: with BetterRTP and CMI the player goes there at once, with another one — first to the map, then `/rtp`. If BetterRTP has its own `Overrides` for this world, they are used.

**Back.** "Back" in every window returns to the window you came from: Anarchy menu → shop → stickers → back to the shop → back to the menu. The hand item and `/ibm` open the menu of your map. Don't want that — `hand-item: false`. The "Admin" buttons are seen only with the permission `ibeconomy.menu.admin`.

Some buttons run a command of another plugin: `/rtp`, `/warp pvp`, `/warp mine`, `/warp forest`. No such command on your server? Put yours in the line `[player] …` or delete the button's block.

**Hub and Spawn are different buttons.** "Hub" always leads to the server hub. "Spawn" runs `/spawn` (CMI, EssentialsX): it leads where the command leads from this map, for example from the Anarchy map to the Anarchy hub. The server has no `/spawn` — the button goes to the spawn point of the world. Want your own place? Write it instead of `[action] spawn`:

```yaml
# plugins/IBEconomy/menus/anarchy.yml → spawn
    actions:
      any: ["[close]", "[action] world:anarchy_hub 5"]   # 5 s
```

**Auction and donation market.** Both buttons are in the Anarchy menu. On Survival the donation market (players sell to each other for rubies) is off: there people earn everything themselves. An updated server gets this too if its list was the stock `[hub]`; a list with your own maps stays, we recommend adding `survival` yourself. A map where it is off has no market button in the auction either. To turn it on or off on a map — the map's name in `config.yml`:

```yaml
# plugins/IBEconomy/shops/donation-market.yml
donation-market:
  disabled-maps: [hub, survival]
```

**Rename the hub buttons for your server.** VIRUS, OLD, PARTY GAMES, ANARCHY and SURVIVAL in `menus/hub.yml` are an example of ours. Change `name` and the world in `world:`, delete the blocks you don't need, then `/ibmenus reload`. For example, VIRUS becomes your creative map:

```yaml
# plugins/IBEconomy/menus/hub.yml
  virus:
    slot: 20
    material: GRASS_BLOCK
    name: "&a&lCREATIVE"
    actions:
      any: ["[close]", "[action] world:creative"]
```

**After the update** all stock menus of the plugin become new once, edited ones too. Your old files are in `menus/before-1.5.4/`; menus with your own names stay.

<p align="center"><a href="images/gallery/1.5.4-map-menus.png"><img src="images/gallery/1.5.4-map-menus.png" alt="Menus of the hub, Anarchy and Survival decorated in the editor. It is an example: choose your own colours, frames and buttons" width="800"></a><br><sub>Menus of the hub, Anarchy and Survival decorated in the editor. It is an example: choose your own colours, frames and buttons</sub></p>

<a id="ranks"></a>
### Privileges

> [!TIP]
> **Easier with the mouse (1.5.7):** `/ibe editor` → "Quests, jobs, rewards" → Privileges. [Step by step](#editor-rewards).

`/ranks` shows ten ready privileges: VIP, VIP+, Premium, Deluxe, Legend, Ultra, Warden, Dragon, Thunder, ABSOLUTE. A player sees what each one gives, how much it costs and buys it right in the menu. Privileges you have already are green.

A privilege is a group in LuckPerms. Whoever is in the group has the privilege. So create the groups first ([all commands ready to paste](#tab-cmi-lp)). Then a purchase in the menu puts the player into the group for 30 days by itself. By hand it is done like this:

```
/lp creategroup vip
/lp group vip setweight 30
/lp user Steve parent addtemp vip 30d
/lp user Steve parent add vip
/lp user Steve parent remove vip
```

More claims, auction lots, a lower auction tax, a salary for playing, several jobs at once and the smith discount are read from `game/ranks.yml`: no permissions are needed for them. Every next privilege includes the previous one. Our own perks are switched on by the `flags` line:

| `flags` | What it gives |
|---|---|
| `own-prefix` | own prefix before the nick: `/ranks prefix &6King`. Bad words in Russian and English don't pass, also written with look-alike letters or digits |
| `trail` | a trail of particles, chosen in `/ranks my` |
| `lightning` | harmless lightning when the player joins |
| `join-text` | own join message |
| `instant-home` | `/phome` to the own private at once; not for 15 seconds after a fight |
| `free-stickers` | every sticker for free |
| `kits-no-wait` | kits once an hour instead of once in two days |
| `auto-sell` | [auto-sell](#buyer) of the loot |

**Which privilege has which perk.** Legend — `auto-sell`, Griefer's Bane — `instant-home`, Dragon — `trail`, Thunderer — `lightning`, `join-text`, `free-stickers`, ABSOLUTE — `own-prefix`, `kits-no-wait`. A higher privilege includes the perks of the lower ones. A player without a privilege sees grey buttons in `/ranks my` with the privilege that opens them. When the 30 days are over the perks stop, but the text, the prefix and the trail are remembered. Lightning is on by itself; a player turns it off in `/ranks my`.

**Where a player uses them:**

- `/buyer auto` — `auto-sell`. Off after purchase: the player opens it and picks categories
- `/phome` — `instant-home`
- `/ranks my` — `trail`, `lightning`, `join-text`, `own-prefix`
- `/stickers` — `free-stickers`

These commands are also written in the description of each privilege in `/ranks`.

**Move a perk to another privilege.** Write it in the `flags` line of the privilege you want and remove it from the old one. For example, the particle trail already from Premium:

```yaml
# plugins/IBEconomy/game/ranks.yml → ranks
  premium:
    flags: [trail]                         # +
    perks: ["{t:rk-p-kit-knight}", "{t:rk-p-fly}", "{t:rk-p-chatcolor}", "{t:rk-p-trail}"]   # /ranks: text
  dragon:
    flags: []                              # - trail
    perks: ["{t:rk-p-rainbow}"]
```

`/ibe reload`

One perk can be given alone: `/lp user Steve permission set ibeconomy.rank.trail true`. To sell privileges only on your site, set `price: 0`.

> [!WARNING]
> Never give players `/give`, `/eco give`, creative mode, `/more`, `/enchant`, `/fix`, WorldEdit or the permission `*`, even for the dearest privilege: that prints money and breaks the economy.

<p align="center"><a href="images/gallery/1.5.4-privileges.png"><img src="images/gallery/1.5.4-privileges.png" alt="Privileges: what each one gives and its price" width="800"></a><br><sub>Privileges: what each one gives and its price</sub></p>

<a id="kits-window"></a>
### Kits window

`/ibkit` opens a window with all kits: green — take it, a clock — wait, red — a privilege is needed. "Seeker" is for everyone, once in two days; the others belong to privileges (`rank:` in `game/kits.yml`). `instant-price` sells a kit without waiting. `maps:` of a kit says where it can be taken: put your maps there.

<p align="center"><a href="images/gallery/1.5.4-kits.png"><img src="images/gallery/1.5.4-kits.png" alt="Kits in a window" width="800"></a><br><sub>Kits in a window</sub></p>

<a id="stickers"></a>
### Stickers

A sticker is a word after the nick: "Steve Dragon". The player buys a pack once and puts on any sticker of it, changing it whenever they like. The colour of the word is its rarity. To see it in the chat and in TAB, [insert the placeholder](#tab-cmi-lp). Give a pack as a prize:

```
/stickers give Steve heroes
/stickers give Steve all
```

**Your own stickers with the mouse (1.6.0).** `/ibe editor` → page 2 → "Stickers" (or "Map shops" → a shop → "Stickers").

1. "New pack" → write a name. It is your category with its own colour, icon, price and currency.
2. Open the pack → "Stickers of this pack" → "Add a sticker" → write a word → choose one of 16 colours or your own.
3. A click on your sticker changes its text and colour, Shift+right click deletes it. You can add your own stickers to the ready packs too.

The plugin's packs and stickers can't be deleted, but a pack can be switched off. Players don't see an empty pack. Everyone sees your stickers as you wrote them, without a translation.

<p align="center"><a href="images/gallery/1.5.4-perks-stickers.png"><img src="images/gallery/1.5.4-perks-stickers.png" alt="My perks, stickers and how one looks in the chat" width="800"></a><br><sub>My perks, stickers and how one looks in the chat</sub></p>

Every button and every setting: [EDITOR](EDITOR.md#stickers).

<a id="sawmill"></a>
### Mine and sawmill

**A mine from a ready mix**

1. `/ibmine wand` gives [the plugin's golden axe](#golden-axe) (an ordinary axe won't do). Left click a block — the first corner, right click — the second.
2. `/ibmine create mine1 rich` fills the place with the mix. It refills by itself every 15 minutes, players inside are lifted to the top.
3. Every 250 blocks pay a bonus, a level raises it. Your own mix: add it to `mine-presets` in `game/zones.yml`.

```
/ibmine wand
/ibmine create mine1 rich
```

| Mix | Inside |
|---|---|
| `starter` | for beginners: stone, coal, copper, iron, a little lapis |
| `rich` | deepslate, ores and rare blocks of gold, emerald and diamond |
| `nether` | netherrack, quartz, gold, rare ancient debris |
| `gems` | amethyst, lapis, redstone, diamonds, emeralds: good for a privilege |

**A sawmill**

1. Put up trees: ordinary, big or your own. Leaves are only for beauty.
2. Select the place with the same golden axe, with room above the highest leaves.
3. `/ibmine create forest1 forest`: the plugin finds the trees itself and says how many. Changed the trees — `/ibmine trees forest1`.

```
/ibmine create forest1 forest
/ibmine trees forest1
/ibmine delete forest1
/ibtrader create buyer1 resource-buyer
```

A tree is cut with five axe hits, falls and grows back at once. Only the player sees it fall, the world never changes, so nothing is lost even after a crash. Logs don't drop, money comes instead; every 12th tree pays a bonus. A tree has no cooldown: it grew back — cut it again. Want one — `forest.tree-rest-seconds` in `game/zones.yml` (for example 20). Nothing else inside can be broken; an admin edits the place in creative mode.

**The sidebar inside**

`board.mode: own` (default) — our plugin draws it. TAB hides its own sidebar while the player is inside and brings it back after. Nothing to set up.

`board.mode: placeholders` — TAB draws it. Put this scoreboard ABOVE your usual one, TAB shows the first one that fits; for the mine do the same with `=mine`:

```yaml
# plugins/TAB/config.yml  →  scoreboard: scoreboards:
    forest:
      display-condition: "%ibeco_zone%=forest"
      title: "&a&lSawmill"
      lines:
        - "&eLevel %ibeco_zone_level%"
        - "%ibeco_zone_bar% &7%ibeco_zone_percent%%"
        - "&fIncome: &a%ibeco_zone_income%"
        - "&fBonus: &e%ibeco_zone_bonus%"
```

<p align="center"><a href="images/gallery/1.5.4-mine-sawmill.png"><img src="images/gallery/1.5.4-mine-sawmill.png" alt="The mine and the sawmill: a sidebar, tree hits, pay" width="800"></a><br><sub>The mine and the sawmill: a sidebar, tree hits, pay</sub></p>

<a id="buyer"></a>
### Buyer

`/buyer` opens the buyer. "Put the items in" is a window like a chest: move items into any cell, the green button in the middle shows the sum and how many items are refused. Press it — the money comes. Everything that was not sold returns: when the window is closed, on death, on leaving, on a server stop.

Prices and the daily limit are the same as for `/sell`: `shops/prices.yml` and `sell.daily-limit` in `shops/sell.yml`. A left click on a category shows its price list, a right click raises the prices: every level gives +3 %, up to 10 levels, separately on every map.

`upgrades.owner: clan` makes the upgrade common for the whole clan. Don't raise the percent much: the shop sells five times dearer than the buyer pays, and boosters add to it.

Auto-sell takes the loot of chosen categories from the inventory every 15 seconds. The hotbar, items with a name or enchantments are never touched. It needs the perk `auto-sell` and works only on the maps from `auto-sell.maps` (Survival by default).

**How a player turns auto-sell on.** `/buyer` → "Auto-sell" (or `/buyer auto` at once) → click the categories. Each one is switched separately: ores are on — ores are sold by themselves, while wood and fish stay in the inventory. Categories that are on glow; a second click turns one off. Everyone has their own choice, and it is remembered.

Building blocks and "other" can't be sold automatically, so that nobody loses a building material by accident. When the daily limit is reached, auto-sell waits for the next day. **Set up in `shops/buyer.yml`:**

```yaml
# plugins/IBEconomy/shops/buyer.yml
auto-sell:
  enabled: true
  maps: [survival, survival1]   # [] = all
  every-seconds: 15
  hotbar: false
categories:
  blocks:
    auto-sell: false
```

**A villager by the mine or the sawmill.** Stand where it should be and type the first command. A click on the villager opens the sell window at once: drag items in, the price is recounted every time. The green button sells what is in the window, the emerald one, "Sell all from the inventory", sells everything that has a price, even if you put nothing in. Items with enchantments or their own name are never touched.

Want the villager to open the full menu with categories and upgrades, as `/buyer` does? The second command. Back to the window — the third.

```
/ibtrader create buyer1 resource-buyer
/ibtrader set buyer1 action buyer
/ibtrader set buyer1 action buyer:put
```

<p align="center"><a href="images/gallery/1.5.4-buyer.png"><img src="images/gallery/1.5.4-buyer.png" alt="The buyer: categories, upgrades, the sell window" width="800"></a><br><sub>The buyer: categories, upgrades, the sell window</sub></p>

<p align="center"><a href="images/gallery/1.5.4-villagers.png"><img src="images/gallery/1.5.4-villagers.png" alt="Ready villagers: the buyer, bartender, foreman and storekeeper" width="800"></a><br><sub>Ready villagers: the buyer, bartender, foreman and storekeeper</sub></p>

<a id="personal-storage"></a>
### Personal storage

`/storage` is a personal chest that is always with the player: 45 cells on a page, own on every map. More pages are bought in the window itself. Items are kept in the plugin's database and survive death. The prices are in `pages`:

```yaml
# plugins/IBEconomy/shops/storage.yml
pages:
  - {price: 0}                        # the first page is free
  - {price: 5000}                     # the second for coins
  - {price: 120, currency: rubies}    # the third for rubies
```

Never delete the line of a page players have bought: they won't see their items until the line is back (the items themselves stay). `gift-pages` gives privileges extra pages. `clear-on-wipe: true` empties the storages of a map on its wipe.

**Where it doesn't work.** `disabled-maps: [hub, lobby, spawn, anarchy]`: by default there is no storage in the hub or on Anarchy — there loot should be risked in raids, not hidden in a safe place. Want it on Anarchy — remove `anarchy` and type `/ibe reload`.

> [!TIP]
> **We recommend forbidding shulkers.** By default anything can be stored, shulkers with their contents too. One page is 45 cells, but with shulkers it holds 45 × 27 = 1215 stacks, so players hardly need to buy more pages. Open `plugins/IBEconomy/shops/storage.yml`, find the line `blocked: []` near the end and **replace** it (don't add a second one):
>
> ```yaml
> blocked: ["*SHULKER_BOX"]
> ```
>
> Then `/ibe reload`. Shulkers that are already inside don't disappear: they can be taken out, but not put back. `*` means any letters, so all colours are covered; more items go into the same list with commas, for example `"SPAWNER"`. If your server has wipes, also set `clear-on-wipe: true` in the same file, otherwise items from the storage move into the new season.

<a id="smith"></a>
### Smith

`/smith` repairs the item in hand or everything at once and enchants: a click — one level up, Shift + click — the highest level. The repair price depends on the material and on how much is worn, the enchantment price on the level. Prices are in `shops/smith.yml`; `0` — the enchantment is not sold. The privilege discount is `smith-discount` in `game/ranks.yml`.

Since 1.5.5 the blacksmith's button is in the Anarchy and Survival menus. You can also put a villager: `/ibtrader create smith1 enchanter-smith`. Don't mix it up with the preset `blacksmith`: that one is an ordinary trader who sells tools and armour.

<p align="center"><img src="images/gallery/1.5.5-smith.png" alt="The blacksmith: repair one item, repair everything, enchantments" width="480"><br><sub>The blacksmith: repair one item, repair everything, enchantments</sub></p>

<a id="drinks"></a>
### Drinks

`/drinks`: the player pays and gets the effect at once. No item goes to the inventory, so there is nothing to copy or resell. The same drink again adds time, three portions at most. Your own drink: copy a block in `shops/drinks.yml`, the line is `"effect;level;seconds"`. Vapes are in the file too but switched off (`vapes: enabled: false`); with children on the server leave them off.

Vapes (1.6.0): turn on «Vapes are sold» in `/ibe editor` → page 2 → «Drinks» → Vapes, and the Survival `/shop` gets the category «Vapes» with five kinds: mint (speed), mango (jump, night vision), berry (haste), ice (fire resistance, water breathing), cherry (regeneration, resistance). A right click is a puff, 20 in one (`puffs`). Effects, names and puffs are changed there, prices — in `/ibe editor` → page 2 → «Map shops». `in-drinks: true` shows them in `/drinks` too.

> [!IMPORTANT]
> **Vapes are off by default.** They are for servers with adult players only (18+). If children play on your server, leave them off.

<p align="center"><a href="images/gallery/1.6.0-vapes.png"><img src="images/gallery/1.6.0-vapes.png" alt="Vapes: the category in the Survival shop, the switch and the /drinks menu. Off at first" width="700"></a><br><sub>Vapes: the category in the Survival shop, the switch and the /drinks menu. Off at first</sub></p>

<a id="announce"></a>
### Paid announcements

The player types the text, sees how it will look and presses "Send"; only then the money is taken. Bad words, links and server addresses don't pass. One player — once in 10 minutes, any two announcements — at least a minute apart. Price, looks and limits are in `shops/announce.yml`.

```
/announce Selling diamonds, /ah
```

<a id="tops-window"></a>
### Tops window

Money, earnings, kills, play time and clans in one window. The clock switches the period (today, week, since the wipe, all time), the map button switches the map, at the bottom is the player's own place and how much is left to the next one. At once the needed top: `/tops kills week`. Hubs are hidden by `skip-maps`.

<a id="win-screen"></a>
### Win screen

A big caption in the middle of the screen in the player's language: a crate prize, casino, lottery, a big sale, the daily reward, an achievement, a place in a top. Every place is set up on its own: from what amount, own text, colour, sound, seconds, and whether to write in the chat too.

```yaml
# plugins/IBEconomy/game/win-screen.yml
places:
  casino:
    enabled: true
    min-amount: 1000          # only from 1000
    title: "&a&lYOU WON"      # own text and colour
    subtitle: "&e+%prize%"
    chat: false               # no chat message then
```

<a id="quest-npcs"></a>
### Quest villagers

The miner, forester, farmer, fisher and hunter ask for items every day, pay and start to trust the player. Trust has five levels: the pay grows, dearer tasks open and every level brings a gift. Stand on the spot and place them:

```
/ibtrader create ivan quest-miner
/ibtrader create efim quest-forester
/ibtrader create marfa quest-farmer
/ibtrader create nazar quest-fisher
/ibtrader create zahar quest-hunter
```

Without villagers it works too: `/helpers`, `/helpers miner`, the action `helper:miner`. The pay is the `/sell` price × `pay-factor` (1.6); don't set more than 3, otherwise buying items in the shop for them pays off. Items with a name or enchantments are not taken. Your own villager: copy a block in `npcs`, create it with `/ibtrader create petr villager`, then `/ibtrader set petr action helper:your_block`.

Villagers work on Survival and Anarchy, trust is separate on every map. In the hub they are off (`disabled-maps: [hub, lobby, spawn]`), so that the pay doesn't go to the hub's balance. Good places: the spawn of the map or next to the mine, together with the buyer.

<p align="center"><a href="images/gallery/1.5.4-quest-drinks.png"><img src="images/gallery/1.5.4-quest-drinks.png" alt="A quest villager, drinks with effects and the blacksmith" width="800"></a><br><sub>A quest villager, drinks with effects and the blacksmith</sub></p>

<a id="clan-extras"></a>
### Clan kit, rules and mute

- `/clan kit` — a kit for every member once a day on every map; the clan level decides what is inside (`kit` in `clans/clans.yml`). A newcomer waits 24 hours. What every level gives is shown in `/clan` → "Clan levels"; until level 2 the kit button is grey.
- `/clan rules <text>` — the clan rules, lines are split by `;`. A newcomer sees them at once, `/clan rules` shows them again, `/clan rules -` removes.
- `/clan mute <player> [minutes]` · `/clan unmute <player>` — the player can't write in the clan chat. For those who may kick; also a button in the member's window.

<a id="sale-history"></a>
### Whole inventory and sales history

- `/ah sellinv <price>` — every stack of the inventory becomes its own lot for this price. The hotbar stays with the player, with `all` at the end it is sold too. Works on the ruby market as well: `/dmarket sellinv 5`.
- `/ah sales` — the last 45 deals: what, for how much, to whom, on which map and when. Also a button in "My lots".

<a id="editor-154"></a>
### The editor: traders, kits, cases

`/ibe editor` → **All traders**: every trader you placed, with the place where it stands. Open yours and press "Delete the trader" with Shift: it disappears from the map with its goods. Even quicker: look at the trader, Shift+right click. The built-in shops are in "Trader goods" and can't be deleted.

**Kits** are shown with the same names as in `/ibkit`; the grey line is the name in `game/kits.yml`. A built-in kit can be switched off but not deleted. "Price: free" means free once per cooldown; "Price without waiting" is what a player pays to take it earlier.

**Who may take a kit.** The "Privilege" button is a LuckPerms group: players of that group or a higher one get the kit, no separate permission is needed. "Permission: -" is normal: it is an extra permission for your own kits. All kits at once — `ibeconomy.kit.all`.

**A kit as a case prize.** The whole kit, without a privilege or cooldown. The stock cases already have kits and new privileges; the update puts them in on every server, the old file is `backups/old-files/cases-templates.yml.before-1.5.4`; cases with your own names stay. To add one yourself:

```
/ibcase addprize legendary epic 10 kit hero
```

<a id="server-site"></a>
### The site in tooltips

Write the address of your site once and it becomes the first grey line of every description in every window, a line in the mine and sawmill sidebar and a "Top up" link when a player is short of rubies. Empty — it is shown nowhere. In one menu of yours it can be hidden: `site: false` in its file.

```yaml
# plugins/IBEconomy/config.yml
server-site: "shop.example.com"
site-show:
  menus: true
  zone-board: true
```

---

<a id="tab-cmi-lp"></a>
## 59. TAB, CMI and LuckPerms: what to write where

PlaceholderAPI has to be installed. Make a copy of a file before editing it.

**TAB: the privilege before the nick, the sticker after it.** `plugins/TAB/groups.yml`

```yaml
_DEFAULT_:
  tabprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  tagprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  customtabname: "%player%"
  tabsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
  tagsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
```

What is what: `%ibeco_prefix%` — the player's own prefix (from `/ranks my`), `%ibeco_clan_tag_%` — the clan tag, `%luckperms-prefix%` — the privilege's prefix from LuckPerms, `%rel_ibeco_sticker%` — the sticker in the language of the one who looks. The player has none of it — nothing is shown, no extra space. Don't add spaces between them: they are already inside. Then `/tab reload`. Result: `[Max] [WOLF] [Dragon] Steve`.

**The order in the TAB list** is set apart, in `plugins/TAB/config.yml`. A group missing there goes to the very end. Write your groups from the highest to the lowest, then `/tab reload`:

```yaml
  sorting-types:
    - "GROUPS:owner,admin,builder,absolute,thunder,dragon,warden,ultra,legend,deluxe,premium,vipplus,vip,default"
    - "PLACEHOLDER_A_TO_Z:%player%"
```

**The chat of CMI.** `plugins/CMI/Settings/Chat.yml`

```yaml
  GeneralFormat: '%ibeco_prefix%%ibeco_clan_tag_%{prefix}{displayName}%ibeco_sticker%&7: &r{message}'
  GroupFormat:
    '1': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&f: &r{message}'
    '2': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&7: &r{message}'
    '3': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&8: &r{message}'
```

`GroupFormat` is for players with the permission `cmi.chatgroup.1`, `.2`, `.3`. Forget it — and they won't have the prefix and the sticker in the chat. Then `/cmi reload`. `%rel_…%` doesn't work in the chat, only in TAB. If another plugin draws your chat (LPC, for example), put the same placeholders into its format, not into CMI.

**Check:** `/papi parse me %ibeco_prefix%` shows your own prefix, `/papi parse me %luckperms_prefix%` — the one from LuckPerms.

**Another way: the privilege's name in every player's language.** `%rel_ibeco_rank_prefix%` in TAB and `%ibeco_rank_prefix%` in the chat show the own prefix, and without it — the translated name of the privilege (without brackets). Then don't give the ten groups a LuckPerms prefix, or the privilege is shown twice: `Dragon[Dragon]`.

**LuckPerms: the ten privileges, ready to paste into the console.**

In the console write without the slash. The commands (`/hat`, `/fly`, homes) come from CMI; with EssentialsX the permissions are called differently (`essentials.hat`, `essentials.fly`), but the groups are the same.

```
/lp creategroup vip
/lp group vip setweight 30
/lp group vip meta setprefix 30 "&a[VIP] &f"
/lp group vip permission set cmi.command.hat true
/lp group vip permission set cmi.command.workbench true
/lp group vip permission set cmi.command.ender true
/lp group vip permission set cmi.command.sethome.2 true

/lp creategroup vipplus
/lp group vipplus setweight 35
/lp group vipplus meta setprefix 35 "&b[VIP+] &f"
/lp group vipplus parent add vip
/lp group vipplus permission set cmi.command.feed true
/lp group vipplus permission set cmi.command.dback true
/lp group vipplus permission set cmi.command.sethome.3 true

/lp creategroup premium
/lp group premium setweight 40
/lp group premium meta setprefix 40 "&9[Premium] &f"
/lp group premium parent add vipplus
/lp group premium permission set cmi.command.fly true world=survival
/lp group premium permission set cmi.colors.publicmessage.* true
/lp group premium permission set cmi.command.sethome.4 true

/lp creategroup deluxe
/lp group deluxe setweight 45
/lp group deluxe meta setprefix 45 "&d[Deluxe] &f"
/lp group deluxe parent add premium
/lp group deluxe permission set cmi.command.pweather true
/lp group deluxe permission set cmi.command.ptime true
/lp group deluxe permission set cmi.command.sethome.5 true

/lp creategroup legend
/lp group legend setweight 50
/lp group legend meta setprefix 50 "&6[Legend] &f"
/lp group legend parent add deluxe
/lp group legend permission set cmi.command.glow true
/lp group legend permission set cmi.command.sethome.6 true

/lp creategroup ultra
/lp group ultra setweight 55
/lp group ultra meta setprefix 55 "&c[Ultra] &f"
/lp group ultra parent add legend
/lp group ultra permission set cmi.command.nick true
/lp group ultra permission set cmi.fullserver.bypass true
/lp group ultra permission set cmi.command.sethome.8 true

/lp creategroup warden
/lp group warden setweight 60
/lp group warden meta setprefix 60 "&2[Griefer's Bane] &f"
/lp group warden parent add ultra
/lp group warden permission set cmi.command.sethome.10 true

/lp creategroup dragon
/lp group dragon setweight 65
/lp group dragon meta setprefix 65 "&5[Dragon] &f"
/lp group dragon parent add warden
/lp group dragon permission set cmi.colors.nickname.* true
/lp group dragon permission set cmi.command.sethome.12 true

/lp creategroup thunder
/lp group thunder setweight 70
/lp group thunder meta setprefix 70 "&e[Thunderer] &f"
/lp group thunder parent add dragon
/lp group thunder permission set cmi.command.sethome.15 true

/lp creategroup absolute
/lp group absolute setweight 75
/lp group absolute meta setprefix 75 "&#ff2d55[ABSOLUTE] &f"
/lp group absolute parent add thunder
/lp group absolute permission set cmi.command.sethome.20 true
```

**The weight (`setweight`)** says which group is higher. A player in several groups gets the prefix of the one with the bigger weight. Without a weight the new groups lie at the very bottom of `/lp editor`, below `default`. The number after `setprefix` is the prefix's priority, keep it equal to the weight. Keep the staff above the privileges, for example: builder 78, admin 80, owner 99.

| Group | vip | vipplus | premium | deluxe | legend | ultra | warden | dragon | thunder | absolute |
|---|---|---|---|---|---|---|---|---|---|---|
| Weight | 30 | 35 | 40 | 45 | 50 | 55 | 60 | 65 | 70 | 75 |

The groups exist already? Take only the `setweight` and `setprefix` lines and remove the old prefix of the group first, two prefixes get in each other's way. The letters `&#ff2d55` in the chat instead of a colour — your chat doesn't know such colours, write `&4`.

Not sure about a permission of your CMI version? In the game: `/cmi checkperm hat`. Claims, lots, the salary, jobs and discounts need no commands at all: the plugin takes them from `game/ranks.yml` by the group.

> [!WARNING]
> `/fly` for players: allow it only on Survival, otherwise Anarchy loses its meaning. In LuckPerms a permission can be given for one world: `/lp group premium permission set cmi.command.fly true world=survival`. `survival` is the name of your world folder, put your own.

---

<a id="v154-lists"></a>
## 60. 1.5.4: all commands, permissions, placeholders, actions and villagers

**Commands**

| | | |
|---|---|---|
| `/shop [category]` | shop of this map | `ibeconomy.shop.use` |
| `/ranks` · `/ranks my` · `/ranks prefix <text>` | privileges; own perks; own prefix | `ibeconomy.ranks` |
| `/ranks removeprefix\|removejoin <player>` | remove a player's prefix or join message | `ibeconomy.ranks.admin` |
| `/ibkit` | kits window | `ibeconomy.kit` |
| `/stickers` · `/stickers off` | stickers; take off | `ibeconomy.stickers` |
| `/stickers give <player> <pack\|all>` | give a pack | `ibeconomy.stickers.admin` |
| `/buyer [put\|auto\|category]` | buyer, sell window, auto-sell | `ibeconomy.buyer` |
| `/storage [page]` | personal storage | `ibeconomy.storage` |
| `/smith` | repair and enchantments | `ibeconomy.smith` |
| `/drinks` | drinks with effects | `ibeconomy.drinks` |
| `/announce <text>` | paid announcement | `ibeconomy.announce` |
| `/tops [kind] [period] [map]` | tops window | `ibeconomy.tops` |
| `/helpers [name]` | quest villagers | `ibeconomy.helpers` |
| `/ah sellinv <price> [all]` · `/ah sales` | the whole inventory; sales history | `ibeconomy.auction` |
| `/clan kit\|rules\|mute\|unmute` | clan kit, rules, mute | `ibeconomy.clan` |
| `/ibtool give <player> <tool>` | give a 3×3 tool | `ibeconomy.bigtools.admin` |
| `/ibmine create <name> starter\|rich\|nether\|gems\|forest` · `/ibmine trees <name>` | a ready mine or a sawmill; find the trees again | `ibeconomy.mine.admin` |

**Other permissions**

| | |
|---|---|
| `ibeconomy.kit.all` | every privilege kit without the privilege |
| `ibeconomy.announce.color` | colours in announcements |
| `ibeconomy.announce.bypass` | announcements without waiting |
| `ibeconomy.rank.<flag>` | one perk without a privilege, for example `ibeconomy.rank.trail` |

**Placeholders (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_rank%` · `%ibeco_rank_own%` · `%rel_ibeco_rank%` | the privilege: in the server language (chat), in the player's own, in the viewer's (TAB) |
| `%ibeco_rank_id%` · `%ibeco_rank_stars%` | its id; stars |
| `%ibeco_prefix%` · `%ibeco_rank_prefix%` · `%rel_ibeco_rank_prefix%` | own prefix or empty; own prefix, otherwise the privilege |
| `%ibeco_sticker%` · `%ibeco_sticker_own%` · `%ibeco_sticker_raw%` · `%rel_ibeco_sticker%` | the sticker; empty when there is none |
| `%ibeco_zone%` · `%ibeco_zone_name%` | `mine`, `forest` or empty; the name of the place |
| `%ibeco_zone_level%` · `_bar` · `_percent` · `_xp` · `_need` | level, bar, percent, XP and how much is needed |
| `%ibeco_zone_income%` · `%ibeco_zone_today%` · `%ibeco_zone_bonus%` | income of this visit, of today, trees or blocks to the bonus (2/12) |
| `%ibeco_zone_reset%` · `%ibeco_zone_left%` | the mine: when it refills, how many % are left |
| `%ibeco_zone_forest_level%` · `%ibeco_zone_mine_level%` | the player's levels, work anywhere |
| `%ibeco_zone_forest_percent%` · `_count%` · `_total%` (1.5.6) | progress to the next level, trees cut and money earned; for a mine — `zone_mine_…`, blocks dug. Anywhere |
| `%ibeco_buyer_today%` · `%ibeco_buyer_limit%` · `%ibeco_buyer_auto%` | sold today, the limit, is auto-sell on |
| `%ibeco_buyer_level_<category>%` | the level of a category: ores, wood, farm, mobs, fish, blocks, other |
| `%ibeco_storage_pages%` · `%ibeco_storage_max%` | the player's pages on this map; the most possible |
| `%ibeco_npc_<name>_level%` · `_trust` · `_left` | trust level, trust points, tasks left today: miner, forester, farmer, fisher, hunter |
| `%ibeco_path%` · `%ibeco_path_step%` (1.5.7) | Newbie path |
| `%ibeco_moveitems_left%` · `%ibeco_moveitems_price%` (1.5.8) | how many moves are left today, `∞` — no limit; the common price |
| `%ibeco_arena%` · `%ibeco_arena_name%` (1.6.0) | the id of the arena the player is in, or empty; its name |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` (1.6.0) | fighters in his arena; in the arena with this id, works from anywhere |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` (1.6.0) | for this visit: kills, deaths, the streak, the money earned |
| `%ibeco_arena_combat%` (1.6.0) | the line "in a fight" or "you can leave" |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` (1.6.0) | the place in the top of the week, kills in all, the leader and his kills |
| `%ibeco_arenakills_week%` (1.6.0) | own kills in arenas: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` (1.6.0) | a place in the arena top |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` (1.6.0) | kills in duels: `day`, `week`, `wipe`, `all`; the place in the duel top |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` (1.6.0) | whether the player is in a fight (`true`/`false`), how many seconds, with whom |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` (1.6.0) | whether the player is in a duel, the rival, his health, the stake, the time |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | the way of the duel and the kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` (1.6.0) | duels won and lost |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` (1.6.0) | what is on now and when the next one is; the same with `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` (1.6.0) | the contest: points, the place, the first three |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` (1.6.0) | the boss: its name, health, full health, your damage |
| `%ibeco_boss_tier%` (1.6.2) | the tier of the boss |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` (1.6.0) | the best by damage |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` (1.6.0) | the courier: metres to the receiver, the time, parcels left today |
| `%ibeco_jobs_count%` · `%ibeco_jobs_max%` · `%ibeco_jobs_level%` · `%ibeco_jobs_workers%` · `%ibeco_job_<job>_workers%` | how many jobs the player has, how many are allowed, the sum of levels, workers on the server |
| `%ibeco_site%` | the address from `server-site` |

**Actions for buttons, holograms and villagers**

In a menu file: `[action] buyer`. A hologram button and a click on any hologram:

```
store · store:<category> · ranks · rankperks · kits · stickers · buyer · buyer:put · buyer:auto
storage · smith · drinks · tops · tops:kills:week · helper · helper:miner
rtp:anarchy_hub>anarchy · world:anarchy_hub|anarchy
```

```
/ibholo create shop1 button store
/ibholo set mytop click tops:kills:week
```

**Ready villagers**

```
/ibtrader create a1 resource-buyer
/ibtrader create a2 storekeeper
/ibtrader create a3 enchanter-smith
/ibtrader create a4 bartender
/ibtrader create a5 job-builder        (job-terraformer, job-weaponsmith, job-enchanter)
/ibtrader create a6 quest-miner        (quest-forester, quest-farmer, quest-fisher, quest-hunter)
```

<a id="newbie-path"></a>
## 61. Newbie path: `/path` (1.5.7)

A new player joins and doesn't know what to do. The plugin leads them: a step, a hint and the button **[Open]** appear in the chat. Done — a reward and the next step. At the end — a big prize.

<p align="center"><a href="images/gallery/1.5.7-path.png"><img src="images/gallery/1.5.7-path.png" alt="/path: the newbie path window" width="480"></a><br><sub>/path: the newbie path window</sub></p>

**Who sees it.** Only those who joined the server for the first time, and only once. Old players see nothing, even after a wipe. You don't have to turn it on for each one: a new person joins — the path starts by itself.

| Server | At first |
|---|---|
| Installed 1.5.7 as the first version | On |
| Updated from an older version | Off: look at the steps and turn it on yourself |

**Turn it on and try it**

1. `/ibe editor` → "Quests, jobs, rewards" → "Newbie path" → "The path".
2. "Try it yourself" or the command `/path start`: you become a newcomer and see everything with their eyes. Finished — `/path stop`.
3. Give it to an old player: `/path start <name>`.

**Where it works.** Anarchy and Survival have different steps, each map keeps its own progress. The hub has no steps: there the newcomer is told which maps to go to and gets the buttons.

**Anarchy**

| | Step | Hint | Reward |
|---|---|---|---|
| 1 | Open the menu | Everything is there: money, shop, jobs, privates. Right click with the clock in slot 9 or the button below. | 100 |
| 2 | Take a kit | Armour, tools and food for free. The free kits are marked in the window. | 100 |
| 3 | Mine 15 ore | Money comes for every ore at once. Look for the mine or dig down. | 200 |
| 4 | Earn 300 by selling | Hold an item and type /sell, or put a whole pile into the selling window. | 200 |
| 5 | Place your first private | Buy a private block, stand where your house will be and place it. Others can't break inside until they destroy the block. | 200 + a case key |
| 6 | Open a case | You got a key for the private. Spend it: anything can drop out! | 150 |
| 7 | Kill 15 mobs | Every hostile mob pays. The easiest is to hunt at night, in the armour from your kit. | 250 |
| 8 | Join a clan or create your own | Together it is easier: a shared base, vault and wars. The list of clans is in the window. | 300 |
| 9 | Put something up for auction | Hold an item and type /ah sell and a price. Players pay more than the shop! | 250 |
| | **The big prize** | | **2500 + a case key** |

**Survival**

| | Step | Hint | Reward |
|---|---|---|---|
| 1 | Open the menu | Everything is there: money, shop, jobs, privates. Right click with the clock in slot 9 or the button below. | 100 |
| 2 | Get a job | A miner is paid for ore, a farmer for the harvest, a hunter for mobs. The higher the level, the bigger the pay. | 200 |
| 3 | Chop down 5 trees at the sawmill | Hit a trunk with an axe a few times — the tree falls and you get paid. The trees grow back. | 200 |
| 4 | Earn 500 by selling | Hold an item and type /sell, or put a whole pile into the selling window. | 200 |
| 5 | Buy something in the shop | Blocks, food, tools — sorted by category. Click an item to choose how many. | 150 |
| 6 | Place your first private | Buy a private block and place it where your house will be. It is forever: nobody breaks or takes anything inside. | 200 + a case key |
| 7 | Take the daily reward | Come every day: the longer the streak, the bigger the reward. | 100 |
| 8 | Help a villager | Bring what a villager asks for: they pay and begin to trust you. More trust — better pay. | 250 |
| 9 | Put money into the bank | Money in the bank grows by itself and isn't lost when you die. | 200 |
| 10 | Put something up for auction | Hold an item and type /ah sell and a price. Players pay more than the shop! | 250 |
| | **The big prize** | | **2500 + a case key** |

**Change the steps.** "Newbie path" → the map. The steps go from top to bottom: Shift+click raises a step, Shift+right click deletes it, "Add a new one" adds one. In a step's card: "Name", "Hint", "What to do", "How many", "What it opens" and the reward. "Common settings" — the big prize, the maps and where the button "Go to this map" leads. "A path for one more map" makes a path for any other map.

**What can be a step** (and a quest in `/quests`)

| Type | What to do |
|---|---|
| `sell-money` | Earn by selling |
| `sell-items` | Sell items |
| `mine` | Mine ore |
| `kill` | Kill mobs |
| `chop` | Chop trees at the sawmill |
| `auction-lot` | Put a lot up for auction |
| `auction-sell` | Sell on the auction |
| `auction-buy` | Buy on the auction |
| `case-open` | Open a case |
| `casino-play` | Play in the casino |
| `daily` | Take the daily reward |
| `helper` | Do a villager's task |
| `job-join` | Get a job |
| `clan-join` | Join or create a clan |
| `privat-place` | Place a private |
| `shop-buy` | Buy in the shop or from a trader |
| `kit` | Take a kit |
| `menu` | Open the menu |
| `bank` | Put money into the bank |
| `pay` | Send money to a player |
| `order` | Make a purchase order |
| `realty` | Buy or rent a house |
| `map-visit` | Go to a map |

- A step's feature is off (no auction, no sawmill, no WorldGuard) — the step is skipped by itself.
- What the newcomer did ahead of time counts at once when its turn comes.
- A step can be skipped: `/path` → Shift+right click. Then there is no reward for it and no big prize at the end. Forbid it: `allow-skip: false`.
- "Remind every": the current step is repeated in the chat, 0 — never.
- Placeholders for TAB and a scoreboard: `%ibeco_path%` — the current step, `%ibeco_path_step%` — `3/9`. Empty for those who don't walk the path.
- **The button "Go to this map"** (1.5.8) takes the newcomer to the map of this path. Nothing to set up: the place comes from the maps chosen for the path, whatever their names are.
  - If the group of that map has a hub or a lobby (`hub`, `lobby` or `spawn` in the world name), the player gets there. If not, to the normal world of the map: `anarchy: [Anarchy, Anarchy_Hub]` leads to `Anarchy_Hub`, `survival: [survival1, survival1_nether]` to `survival1`.
  - From the main hub it works at once. From another map the player stands still for 5 seconds, so that nobody escapes from a fight this way.
  - Want another place: the path → "Common settings" → **"Go to this map" button** → choose a world from the list. "By itself" brings it back. If the maps of the path are on another server of the network, the hub menu opens, the button of that map is there.
- The same in the file `game/newbie-path.yml`. The command `/path`, the permission `ibeconomy.path` (everyone has it).

<a id="item-transfer"></a>
## 62. Moving items between Anarchies: `/moveitems` (1.5.8)

A server has several Anarchies, and a player wants to move to another one with their things. They come to the villager "Moving items", choose an Anarchy, put the items into a window and pay rubies. The items leave the inventory and wait on the other Anarchy in `/ibmail`. One price for the whole move: one sword or 45 stacks cost the same.

<p align="center"><a href="images/gallery/1.5.8-moving.png"><img src="images/gallery/1.5.8-moving.png" alt="Moving items: the villager, the items with the price, the choice of an Anarchy" width="700"></a><br><sub>Moving items: the villager, the items with the price, the choice of an Anarchy</sub></p>

Works on one server with several maps and in a server network. Inventories of Multiverse-Inventories and similar plugins are not touched.

**What a player does**

1. Goes to the Anarchy where the items are. Clicks the villager or types `/moveitems`.
2. Sees all the other Anarchies: the price and how many players are there now. Clicks the one they need.
3. Puts items into the cells above, or presses "Put everything in": it takes everything that can be moved, the armour being worn stays on.
4. If they wish, presses "Take money along": 25%, 50%, 75% or all the money of this map. No extra rubies for it.
5. Presses the green button "Move", then once more: "Sure?". Only now are the rubies taken.
6. Goes to that Anarchy. The chat shows the button **[Open the mail]**: one click, then "Take all". The button "Your items are here" in the `/moveitems` window and the command `/ibmail` open the same.

Changed their mind before paying — closed the window, left the server, died, teleported — the items come back (after a death they drop with the rest).

**Setting it up: one server, several Anarchies**

1. One Anarchy is one line in `world-groups` in `config.yml`, together with its hub: `anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]`. The names can be anything. [How to make several Anarchies](#several-anarchies).
2. Go to the first Anarchy or its hub, stand where the villager should be. `/ibe editor` → "Moving items" → "Place the villager" with Shift+left click. This map joins the list by itself.
3. "Add a map" → choose the other maps, one by one or "Add all Anarchies". They are taken from `world-groups`, there is nothing to type. Nothing to confirm either: items can now be moved between all the maps of the list, both ways.
4. Place a villager on the other maps too, or let players type `/moveitems` there. Then press "Open as a player" and look at the window.

**The list decides everything, not the names.** A map is not in the list — nothing is moved to it. That is why Survival is simply not added. The hub and its Anarchy are one group, so one line in the list: a player sends the items from the hub of one Anarchy and takes them with `/ibmail` right in the hub of the other.

<a id="item-transfer-example"></a>
### An example: 4 Anarchies from start to finish

Say you have 4 identical Anarchies. Each has its own hub, and from the hub a player is teleported to the map itself. Use your own world names, these are only an example.

**Step 1. Map groups.** The file `plugins/IBEconomy/config.yml`, the section `world-groups`. One Anarchy is one line: the group's name on the left, its hub, the map itself, the Nether and the End in the brackets.

```yaml
world-groups:
  anarchy: [Anarchy_Hub, Anarchy, Anarchy_nether, Anarchy_the_end]
  anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]
  anarchy3: [Anarchy_Hub3, Anarchy3, Anarchy3_nether, Anarchy3_the_end]
  anarchy4: [Anarchy_Hub4, Anarchy4, Anarchy4_nether, Anarchy4_the_end]
```

**Step 2. Nice names.** The section `group-names` of the same file. This is how players see the Anarchies in windows. Not needed — skip it.

```yaml
group-names:
  anarchy: "Anarchy"
  anarchy2: "Anarchy 2"
  anarchy3: "Anarchy 3"
  anarchy4: "Anarchy 4"
```

Save the file and run `/ibe reload`.

**Step 3. One inventory for a hub and its Anarchy.** If Multiverse-Inventories splits inventories, the hub and the map of one Anarchy must be in one group there (the command `/mvinv group`). Otherwise the items taken from the mail in the hub stay in the hub. Inventories are not split — skip it.

**Step 4. The villager.** Go to the hub of the first Anarchy and stand where he should be. `/ibe editor` → "Moving items" → Shift+left click on "Place the villager". "Anarchy" appears in the list at once.

**Step 5. The other Anarchies.** In the same window: "Add a map" → "Anarchy 2". Then "Anarchy 3" and "Anarchy 4". Don't add the hubs separately: they are already inside their groups.

**Step 6. Villagers in the other hubs.** Go to hubs 2, 3 and 4 and place a villager in each, as in step 4.

**What you should get.** Four icons in the "Moving items" window: Anarchy, Anarchy 2, Anarchy 3, Anarchy 4, and the switch says "Works, maps to move to: 4". In the file `game/item-transfer.yml` it looks like this:

```yaml
maps:
  anarchy:
    opened: "2026-12-28"
  anarchy2:
    opened: "2026-12-28"
  anarchy3:
    opened: "2026-12-28"
  anarchy4:
    opened: "2026-12-28"
```

**Check it.** In the hub of the first Anarchy click the villager → "Anarchy 2" → put an item in → the green button twice. Go to hub 2 and type `/ibmail`: the item is there. Send it back the same way.

**Five Anarchies, ten, more** — all the same: one more line in `world-groups`, `/ibe reload`, "Add a map", a villager in the new hub.

**Anarchies on different servers.** Their worlds may have the same names, but the group's name on the left must differ on every server: `anarchy: [Anarchy_Hub, Anarchy]` on the first, `anarchy2: [Anarchy_Hub, Anarchy]` on the second. Then see "A server network" below.

**A new Anarchy has opened**

`/ibe editor` → "Moving items" → "Add a map" → the new one. That's all: every player sees it in the window, with the common price of 50 rubies. If you wish, give it its own price, name and icon, and place a villager there. There can be any number of Anarchies, ten or more.

**The buttons of a map**

Click a map in the list to open its card.

| Button | What it does |
|---|---|
| Price of a move here | Click +5, right click −5, Shift+click — type a number. 0 — free. Not touched — the common price works |
| Open for moves | Off — nothing can be moved here, but players can still take their items away from here. That is how to make a one-way move: from Anarchy 1 to Anarchy 2, and not back |
| Name | How the map is called in the window: `&c&lAnarchy 2`. Empty — the name from `config.yml` |
| Icon | Click any item in your inventory below |
| Opening day | Needed only for "New map closed, days" |
| Delete | Shift+click. The clock "Undo" brings it back |

In the list: Shift+click — one place earlier, Shift+right click — delete.

**Common settings**

`/ibe editor` → "Moving items" → "Common settings". The same is in the file `game/item-transfer.yml`.

| Setting | At first | What it means |
|---|---|---|
| `price` | `50` | the price of one move for maps without their own |
| `currency` | empty | empty — the donation currency (rubies); or the name of any other, for example `dollars` |
| `per-day` | `3` | how many moves a day a player has, 0 — no limit |
| `new-map-days` | `0` | a new Anarchy is closed for moves for this many days after its opening day, so that the rich don't take it over. 0 — open at once |
| `combat-seconds` | `15` | after a fight with a player no moves for this many seconds |
| `slots` | `45` | how many stacks fit into one move, 1–45 |
| `money.enabled` | `true` | the button "Take money along" |
| `money.fee-percent` | `0` | a fee on the money, % |
| `money.max` | `0` | no more than this in one move, 0 — no limit |
| `blocked` | shulkers, chests, barrels, bundles | what can't be moved; `*` — any letters: `"*SHULKER_BOX"` |
| `private-blocks` | `false` | `true` — private blocks ("Iron private block" and the others) can be moved. At first they can't: a private is crafted or bought anew on the new map. Plain iron, gold and diamond blocks are not private blocks and are moved |

Never moved, whatever the settings: banknotes and coins, the menu item, and anything with items inside. Placed privates always stay on their map.

**An example of the file**

```yaml
# plugins/IBEconomy/game/item-transfer.yml
price: 50
per-day: 3
maps:
  anarchy: {}                 # the common price
  anarchy2:
    price: 80                 # its own price
    name: "&c&lAnarchy 2"
    icon: TNT
  anarchy3:
    opened: "2026-12-28"      # for new-map-days
```

Edited by hand — `/ibe reload`.

**A server network (BungeeCord, Velocity)**

1. The network must already work: one MySQL database and `network.enabled: true` on every server. [How to connect servers](NETWORK.md).
2. On the first server fill the list in the editor. The Anarchy of another server is not among the ready maps: press "Write the name" and type its group from `world-groups` of that server, for example `anarchy2`.
3. Copy `game/item-transfer.yml` to every server and run `/ibe reload` there: the list and the prices must be the same everywhere.
4. Place a villager on every server.

A player moves the items, goes to the other server as usual and takes them there with `/ibmail`. The daily limit is common for the network. An item is handed out by one server only, so it can't be doubled.

**Commands, permissions, placeholders**

| What | For what |
|---|---|
| `/moveitems` · `/itemmove` | open the list of Anarchies |
| `/moveitems anarchy2` | open that Anarchy's window at once |
| `/ibtrader create mover item-mover` | place the villager with a command |
| `/ibholo create move1 button moveitems` | a hologram button |
| `[action] moveitems` | a button in your own menu |
| `ibeconomy.moveitems` | may move items, everyone has it |
| `ibeconomy.moveitems.unlimited` | no daily limit, nobody has it |
| `%ibeco_moveitems_left%` | how many moves are left today, `∞` — no limit |
| `%ibeco_moveitems_price%` | the common price |

**If something is wrong**

| What you see | Why |
|---|---|
| "There is nowhere to move items from here yet" | There is no other map in the list. Add one |
| "Items can be moved only from these maps" | The player stands on a map that is not in the list and has no villager, for example in the common hub or on Survival |
| "This item can't be moved" | A shulker, a chest or something else from `blocked` |
| "No moves left for today" | The daily limit. It starts anew at midnight |
| The items are not in the inventory after the move | They are in `/ibmail`, and only on the Anarchy they were moved to. They wait as long as needed |
| Typing `/mail` shows another plugin's mail | CMI and EssentialsX have a command with the same name. Click the button **[Open the mail]** in the chat or type `/ibmail`: that is always the mail of IB Economy |
| How to turn it off | `/ibe editor` → "Moving items" → the first button, or `enabled: false` |

---

<a id="v160"></a>
## 63. New in 1.6.0: where to start

This version brings PvP arenas and duel arenas, a combat mode (instead of DeluxeCombat), an airdrop, a secret trader, contests, a boss, a courier, a full backup and a second page of the editor. Everything is done with the mouse, you don't have to write anything in files.

After an update none of the new things turns on by itself: mark the maps first. Your players' menus stay as they were too, you add the new buttons yourself.

**Updating from 1.5.8?** Stop the server, replace the jar, start it. The plugin does the rest:

- money, holograms, villagers, cases, menus and your settings stay. The old `config.yml` is kept in `backups/config`;
- nothing new starts by itself: mark the maps first;
- a few `/shop` prices change: an enchanted golden apple 90 → 20 rubies, 16 golden apples 60 → 20 rubies, and in Anarchy apples, TNT and wind charges are a little cheaper. If you set your own price, yours stays;
- the goods "For fights" in Anarchy have two prices: left click — dollars, right click — rubies (or the other way round). Both are changed in "Map shops"; to remove the second one, set it to 0;
- the "PvP arena" button in the Anarchy and Survival menus opens the plugin's arena. While there is no arena, it runs `/warp pvp` as before. No such command either — the player reads that PvP is not set up yet.

| What is new | | |
|---|---|---|
| **[PvP arenas](#pvp-arena)** | `/arena` | a round or a rectangular arena, an invisible fence, its own rules, a reward for a kill, a sidebar and a top |
| **[Duels for a stake](#duels)** | `/duel` | a player calls a player, the winner takes the bank |
| **[Combat mode](#combat-mode)** | `/pvpmode` | after a hit nobody escapes with a command, whoever leaves the game is dead |
| **[Airdrop](#airdrop)** | `/mapevents` | a crate of items falls from the sky, the coordinates are in the chat |
| **[Secret trader](#secret-trader)** | `/mapevents` | comes for a short time with rare items |
| **[Contests](#contests)** | `/contest` | who catches more fish, mines more, chops more |
| **[Boss](#boss)** | `/mapevents` | everyone fights it together, the reward is shared by damage |
| **[Courier](#courier)** | `/courier` | carry a parcel for money |
| **[Compass](#event-compass)** | `/ibe editor` | an arrow to the airdrop, the secret trader and the courier's receiver; on and off separately. Admins get a teleport button |
| **[Battle items](#battle-items)** | `/battleitems` | the list of battle items and their recipes |
| **[Death chest](#death-chest)** | `/mapevents` | on a schedule in a PvP arena, whoever is first takes it |
| **[Map shops with the mouse](#server-shop)** | `/ibe editor` | the categories, goods, prices and currencies of every map's `/shop` |
| **[Your own stickers](#stickers)** | `/ibe editor` | own packs, own words and 16 colours |
| **[Trap: an obsidian cube](#trap)** | `/trap` | the recipe and how to use the trap |
| **[Full backup](#full-backup)** | `/ibe backup` | the whole database and all files in one archive |
| **[Editor, page 2](#editor-page-2)** | `/ibe editor` | the pass, events, achievements, clans, the casino and everything new |
| **[Prizes for the first three](#boss-prizes)** | `/ibe editor` | money, items and commands for places 1–3: boss and contests |
| **[Words in commands](#command-words)** | `/ibe editor` | `%player%`, any placeholder and ready examples |
| **[Every button of page 2](EDITOR.md)** | `/ibe editor` | what it does, the first value, the file key |
| **[Every command](#every-command)** | — | other names, subcommands, permissions |

<a id="work-maps"></a>
### Mark the maps first

Every new function works only on the maps that you picked. No map is marked — it works nowhere, even if the function is on.

1. Type `/ibe editor` and press "Next page" at the bottom.
2. Click the function you need, for example "Airdrop".
3. Press "Where it works". A list of all maps of your server opens.
4. Click the maps where it should work: the marked ones get a tick. Done, nothing has to be reloaded.

> [!IMPORTANT]
> A map is a group from `world-groups` in `config.yml`. The normal world, the Nether and the End of one Anarchy together with its hub are one map. If a map is not in the list, add it there first.
>
> No map groups yet (`world-groups: {}`, as after a fresh install)? Then the list shows the worlds themselves. Mark your normal world, for example `world`: its Nether and its End come with it.

The same in a file:

```yaml
# plugins/IBEconomy/events/airdrop.yml
maps: [anarchy, anarchy2]
```

**"Where it works" and "In which world (optional)": what is the difference**

| Button | What it shows | What it does |
|---|---|---|
| "Where it works" | maps | **turns the function on**. None marked — it works nowhere |
| "In which world (optional)" | the real worlds of the marked maps: the hub, the normal world, the Nether, the End | only says in which of them. It turns nothing on |

The airdrop, the secret trader, contests and the courier have the second button, and you don't have to touch it. Nothing marked — the crate and the trader appear in the map's normal world, not in its hub. The plugin knows a hub by the word `hub`, `lobby` or `spawn` in the name of the world's folder. Is your hub called something else? Mark the right world in "In which world (optional)" and nothing can go wrong. Several worlds marked — a random one each time.

**Example.** The map "Anarchy" consists of the worlds `anarchy_lobby`, `anarchy` and `anarchy_nether`. In "Where it works" you mark "Anarchy". The airdrop falls in the world `anarchy`. If you want it in the Nether too, mark `anarchy` and `anarchy_nether` in "In which world (optional)".

<a id="editor-page-2"></a>
### Editor, page 2

The button "Next page" at the bottom of `/ibe editor`. Every window works the same way: a click on an icon changes the value, a right click makes a number smaller, Shift + click — type your own. Made a mistake — the clock at the top brings everything back.

Every button of this page, what it is at first and where it is in the file: **[the full list](EDITOR.md)**.

<p align="center"><a href="images/gallery/1.6.0-editor.png"><img src="images/gallery/1.6.0-editor.png" alt="Page 2 of the editor, the shops of the maps and the settings of the courier" width="800"></a><br><sub>Page 2 of the editor, the shops of the maps and the settings of the courier</sub></p>

| Button | What you change |
|---|---|
| Season pass | season pass levels: experience, free and paid rewards |
| Economy events | days and hours of events, money multipliers, discounts, maps |
| Achievements | goals and rewards, you can add your own |
| Stickers | stickers in the chat and the tab list: packs, prices, your own signs |
| Boosters | the price of a booster, how strong it is and for how many minutes |
| Promo codes | your codes: money, items, how many times a code can be used |
| Paid announcements | the price and the pause of paid announcements |
| Smith | prices of repairs and enchantments, what is not sold |
| Drinks | drinks and vapes: effects, price, time |
| Personal storage | storage pages and their price |
| Casino | stakes and the pictures of the slot machines |
| Clans | the creation price, money, roles, levels, experience, tasks, boosters, wars, bases |
| Map shops | `/shop` of every map: categories, goods, prices, gear, books, potions |
| Airdrop · Secret trader · Contests · Boss · Courier | map events: the schedule, places, items and prizes. "Start now" starts it at once, "Stop" ends it |
| PvP arenas and duel arenas · Duels for a stake · Combat mode | the golden axe, a new arena, the fence, villagers, stakes, combat rules |
| Battle items | recipes, time, radius and effects, the maps for all items and the trap |
| Death chest | in which arenas, the schedule, items and chances |

To turn a new thing on or off as a whole: `/ibe editor` → "Features on / off". All functions of the plugin are there, the new ones too.

<a id="window-looks"></a>
### Your own look of the new windows

The windows of the arena, duels, events, the airdrop, the secret trader, the contest, the boss and the courier have a title and its colour, glass along the edge (the frame), glass inside (the fill) and texts on the glass. You can change all of them.

With the mouse: `/ibe editor` → "Menus" → the window. Or the button "The window's look" right in the card of the function.

In a file it is `game/windows.yml`. An empty `title` means the ready title that every player sees in his own language. Your own title is the same for everyone.

---

<a id="pvp-arena"></a>
## 64. PvP arenas: `/arena` (1.6.0)

A place where everyone fights everyone. On any death, from a player, a boss, mobs or a fall, your items drop and whoever picks them up keeps them; levels stay, and a kill is paid. Nobody gets in or out by accident.

<p align="center"><a href="images/gallery/1.6.0-arena.png"><img src="images/gallery/1.6.0-arena.png" alt="A PvP arena: the invisible fence with a dome, the entrance and exit villagers, the sidebar and the top" width="800"></a><br><sub>A PvP arena: the invisible fence with a dome, the entrance and exit villagers, the sidebar and the top</sub></p>

**What a player sees**

1. He clicks a villager or a hologram, or types `/arena`. The window shows all arenas of the map: how many fighters are inside, what happens to the items, the reward and the best fighters.
2. He clicks an arena and appears at a random place inside. For the first 5 seconds he is protected: nobody can hit him and he can't hit anyone either.
3. A sidebar appears by itself: fighters, kills, deaths, the streak, the money earned, the place in the top.
4. He dies — he is outside at once. If a player killed him, the items lie in the arena and anyone there can take them. He can go in again.
5. To leave he clicks the villager at the exit or types `/arena leave` and is out at once. The arena itself never throws anyone out. There is no way out during a fight. Leaving the game during a fight is a death.

There are two kinds of arenas. **A PvP arena** — everyone against everyone, free to enter. **A duel arena** — only two are inside, the others can't enter; it is for [`/duel`](#duels). Both can be fenced.

The "PvP arena" button in a map's menu opens the same window as `/arena`. If there is no arena yet, it runs `/warp pvp`, if you have such a warp. If not, the player sees that PvP is not set up yet.

Every button and every setting: [EDITOR](EDITOR.md#arenas).

<a id="arena-make"></a>
### Make an arena in a minute

1. Build a place for fighting or pick a ready one. Stand there.
2. `/ibe editor` → "Next page" → "PvP arenas and duel arenas" → "Take the golden axe". It is the golden axe of the plugin, an ordinary golden axe won't do.
3. A round arena: a left click on the block in the centre, a right click on a block at the edge. A rectangular one: two opposite corners.
4. Go back to the same window, press "New PvP arena" or "New duel arena" and pick the shape. The plugin creates the WorldGuard region itself and marks the map itself.
5. Open the arena in the list and press "Fence the arena". The plugin puts invisible blocks along the border and on top — only where there is air, your walls are not touched. The same button removes the fence.
6. "Place a villager" → "Villager: entrance": stand outside where the entrance should be and click. Then "Villager: exit" — it goes inside, near the edge.
7. Go in yourself and check. The reward for a kill is changed in the arena's card.

<p align="center"><a href="images/gallery/1.6.0-arena-editor.png"><img src="images/gallery/1.6.0-arena-editor.png" alt="Arenas in the editor: the list, the buttons of a PvP arena and of a duel arena" width="800"></a><br><sub>Arenas in the editor: the list, the buttons of a PvP arena and of a duel arena</sub></p>

> [!TIP]
> You already have a WorldGuard region with an old arena? Mark the same place with the axe and create an arena of the plugin. Its region has priority 15 and wins over the old one. If the old one has a higher priority, raise "Priority of the WorldGuard region" in the card.

The height: an arena takes everything between the two marked blocks plus some space on top. If players jump higher, click the second point higher up.

WorldGuard is not required: without it the plugin itself protects the arena's blocks.

<a id="arena-settings"></a>
### All buttons of an arena

A click on an arena in the list opens its card. You can change it at any moment, even while people fight inside.

| Button | What it does |
|---|---|
| Teleport there · Show the border | takes you to the middle; shows the border with particles for 15 seconds, only you see it |
| Fence the arena | invisible blocks around and on top, a second click removes only them |
| Roof of the fence · Height of the dome | a flat roof is at the height of the walls. A dome starts at the top of the walls and rises smoothly to the middle: walls up to 85, dome height 16 — 101 in the middle. 0 — the height is counted for you. A standing fence is rebuilt by itself in a few seconds |
| Mark the place anew | new points of the golden axe for a ready arena; remove the old fence first |
| Where to go out | where a player goes after leaving or dying: to the place where you stand or to where he came from |
| Where one appears | at a random place inside or at the points that you marked |
| Protection after entering, seconds | how many seconds a newcomer in the arena can't be hit; 0 — no protection |
| Items stay after death · Levels stay after death | `keep-items`: off — the items go to the one who killed, on — they always stay; `keep-levels`: the same for levels |
| Price of entering | 0 — free; the money goes to the treasury |
| What is allowed | pearls, apples, potions, drinks, totems, shields, bows, crystals, tridents, maces, fishing rods. Chorus fruit, elytra and flying are forbidden at first |
| Other forbidden items | any items, for example `NETHERITE_*` or `FIREWORK_ROCKET` |
| Commands forbidden in an arena | don't work in an arena even without a fight: a home (`sethome`), calling friends (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, repairs. The list is yours; `sethome` also stops `/cmi sethome`. In the common arena settings |
| Only through the entrance | nobody walks in, only through the entrance |
| `reward` | the reward for a kill: money, another currency, items, commands |
| The same victim counts, times a day · Count players of one IP | protection from boosting: the same victim counts 10 times a day, players from one address don't count at all |

<a id="arena-help"></a>
**If something is wrong**

| What you see | What to do |
|---|---|
| You can't see whether there is a fence | Open the arena → **Show the border**. Or `/gamemode creative`, take a barrier (`/minecraft:give @s barrier`) in the main hand and come closer: the invisible blocks will show |
| Players get out over the top | Click **Fence the arena**. The button **Roof of the fence** is there too: flat or a dome. Is the arena too low? Mark it again with a higher second point |
| Players can't hit each other | The first 5 seconds after entering are protected. While the boss is alive, they fight only him: `no-pvp: true` in the boss's common settings |
| No boss or death chest comes | They come only to PvP arenas, not to duel arenas. Check "In which arenas" and the difficulty of the world: there are no mobs on peaceful |

<a id="arena-board"></a>
### The arena's sidebar and TAB

The sidebar appears when a player enters and goes away when he leaves: the former one comes back by itself. If you have TAB, it gives way to ours for that time. Nothing has to be set up.

The lines, the title and a separate look for a duel are changed in "PvP arenas and duel arenas" → "Common settings" or in the file. At the bottom is the address from `server-site`.

**The duel's sidebar (1.6.2):** the rival and his hearts, your ping and his, the stake and how soon it ends. The lines: `board.duel-lines`; new values: `%enemy_hearts%`, `%ping%`, `%enemy_ping%`.

```yaml
# plugins/IBEconomy/pvp/arenas.yml
board:
  enabled: true
  mode: own            # own · off
```

Do you want TAB to draw the sidebar? Set `mode: off` and add two scoreboards to TAB. They must stand ABOVE the ordinary one: TAB shows the first that fits.

```yaml
# plugins/TAB/config.yml  →  scoreboard: scoreboards:
    ibeco-duel:
      display-condition: "%ibeco_duel%=true"
      title: "&b&lDUEL"
      lines:
        - "&7Rival: &f%ibeco_duel_enemy%"
        - "&7Health: &c%ibeco_duel_enemy_health% ❤"
        - "&7Stake: &6%ibeco_duel_stake%"
        - "&7Time: &e%ibeco_duel_time%"
    ibeco-arena:
      display-condition: "%ibeco_arena%!="
      title: "&c&lARENA"
      lines:
        - "%ibeco_arena_name%"
        - "&7Fighters: &f%ibeco_arena_fighters%"
        - "&7Kills: &a%ibeco_arena_kills% &7Deaths: &c%ibeco_arena_deaths%"
        - "&7Streak: &e%ibeco_arena_streak%"
        - "&7Earned: &6%ibeco_arena_earned%"
        - "%ibeco_arena_combat%"
        - "&7Your place: &e#%ibeco_arena_place%"
        - "&7Leader: &f%ibeco_arena_leader% &7(%ibeco_arena_leader_kills%)"
```

These placeholders work in any plugin with PlaceholderAPI: in the chat, the tab list, holograms. Outside an arena they are empty.

<a id="arena-tops"></a>
### The top, holograms and statues

Kills in an arena count both in the general top of kills (`/tops kills`) and in the arena's own top (`/tops arena`). There are tops for a day, a week, a wipe and all time.

```
/arena top                         # the best fighters: a click switches the period
/ibholo create a1 arena-top        # the hologram of the top, it turns its pages
/ibholo create a2 arena-top-week   # only for the week; there are also arena-top-day and arena-top-all
/ibholo create a3 arena-enter      # a hologram entrance: a click opens the arenas
/ibstatue podium arena top:arena   # a podium of the three best fighters
/ibholo create a4 duels-top
/ibstatue podium duels top:duels
```

All of this is there with the mouse too: `/ibe editor` → "Place a hologram or a button", "Place a trader", "Place top statues". Change any text later as usual: Shift + right click on it. You updated from an old version and want the arena tab in `/tops`? Add `arena` to `kinds` in the file `game/tops.yml`.

**If something is wrong**

| What you see | What to do |
|---|---|
| `/arena` says "This isn't open on any map yet." | Mark the map: "PvP arenas and duel arenas" → "Common settings" → "Where it works" |
| Players can't hit each other | `server.properties` must have `pvp=true`. Look for another WorldGuard region with a higher priority and `pvp deny`. Members of one clan don't hit each other if the clan settings say so |
| A kill didn't count | The same victim more than 10 times a day, or players from one address: the chat says so |
| Someone walked through the fence | The arena was changed after the fence. Remove the fence and put it again |
| The sidebar blinks | Two plugins draw it at once. Leave one: `mode: own` or the lines in TAB |

---

<a id="duels"></a>
## 65. Duels for a stake: `/duel` (1.6.0)

A player calls another player and picks one of **three duels**: with the server's kits, for money, or for everything. Both agree, the stakes are taken from both, and the winner takes the bank. The stake may be 0.

<p align="center"><a href="images/gallery/1.6.0-duels.png"><img src="images/gallery/1.6.0-duels.png" alt="Duels: an arena under a dome, the villager, the start of a fight, the sidebar and the window" width="800"></a><br><sub>Duels: an arena under a dome, the villager, the start of a fight, the sidebar and the window</sub></p>

Changed your mind? While nobody has landed a hit, the "Exit" villager inside the arena or `/arena leave` calls the duel off: in 5 seconds (`leave-seconds`) both stakes go back, and you can move meanwhile. After the first hit there is no exit. To look at the arena and the sidebar alone, use `/duel test` or the spyglass in the arena's card.

How long a duel lasts is `max-minutes`: 5 at first, `0` — until one wins, and the sidebar says so. If nobody hits anyone for `idle-minutes` (2), it is a draw: the stakes go back and the arena is free for others. A warning comes 30 seconds before. Both are in `/ibe editor` → page 2 → «Duels for a stake».

**How it goes**

1. `/duel` opens a window with the players' heads. Click a head and pick one of the three duels; the stake is set there too, `0` means no stake. Faster: `/duel Steve money 5000`.
2. The rival sees the buttons "accept" and "refuse" in the chat. There are 60 seconds to answer. Commands work too: `/duel accept` or `/duel deny`.
3. Both are moved to a duel arena, 5 seconds of countdown — and the fight starts.
4. The winner gets the bank, both are taken back to where they stood.

| How it ended | What happens to the stakes |
|---|---|
| A duelist killed the rival himself | He gets the whole bank minus 5% for the treasury |
| There are other players in the arena | They can't hurt the duelists and the duelists can't hurt them: not with a sword, an arrow, a potion or a crystal. The others fight each other as usual |
| The time is over (5 minutes) | A draw, both stakes are returned |
| A player left the game | He lost, the rival gets the bank |
| A kick or a server restart | Both stakes are returned |

**How to turn it on**

1. Make an arena: "PvP arenas and duel arenas" → "New duel arena" — [step by step](#arena-make). Make two if there will be many duels: one arena takes one pair.
2. "Duels for a stake" → "Where it works" → mark the map.
3. Place a villager: "Villager: duels". It is optional, `/duel` works anyway.

No duel arena — the pair fights in an ordinary PvP arena among the others. Don't want that? Switch off "No duel arena — fight in a common one".

```yaml
# plugins/IBEconomy/pvp/duels.yml
maps: [anarchy]
currency: ""            # empty — the map's money, rubies are fine too
min-stake: 0
max-stake: 100000
tax-percent: 5          # how much goes to the treasury
modes: {kit: true, money: true, all: true}
kit-reward: 0
kit-reward-per-day: 10
accept-seconds: 60
start-seconds: 5
max-minutes: 5
on-common-arena: true   # no duel arena — in a common one
allow-same-ip: false
protect: true           # strangers can't hurt duelists; false — they can, and if they kill, the stakes come back
```

Every button and every setting: [EDITOR](EDITOR.md#duels).

<a id="duel-modes"></a>
### Three kinds of duels (1.6.2)

<p align="center"><a href="images/gallery/1.6.2-duel-modes.png"><img src="images/gallery/1.6.2-duel-modes.png" alt="The three kinds of duels and the sidebar of the fight" width="800"></a><br><sub>The three kinds of duels and the sidebar of the fight</sub></p>

| Duel | What they fight with | What the loser loses |
|---|---|---|
| **With server kits** | both get the same kit from the server; own things are put away and come back after the fight | only the stake |
| **For money** | own things; the inventory stays with both | the stake and what he used up in the fight: apples, potions, arrows |
| **For everything** | own things | the stake and the whole inventory: it drops, the winner picks it up |

Pick a rival in the `/duel` window, at the "Duels" villager or with a hologram (`/ibholo set <hologram> click duel`), and the window with the three duels opens. With commands it is faster, `Tab` suggests every word in the player's language:

```
/duel Steve                      # the three duels to choose from
/duel Steve kits swordsman       # the server's kit, no stake
/duel Steve kits swordsman 1000  # the same kit and 1000 from each
/duel Steve money 1000           # own things, they stay with both
/duel Steve all 1000             # money and the whole inventory
/duel Steve all 0                # only the inventory, no money
```

- The words `kit`, `money` and `all` work in any language.
- **Left the game during the fight — lost.** The win and the stakes go to the rival. With kits and for money the inventory stays with the one who left; for everything it drops.
- In a duel for everything the winner has 10 seconds (`return-seconds`) to pick the items up, then he is brought back.
- Don't need one of the duels? `/ibe editor` → page 2 → "Duels": switch it off. Only one left — the choice window isn't shown.
- If the arena has "Items stay after death" on, it is for ordinary fights: a duel follows its own rule.

<a id="duel-kits"></a>
### Duel kits: ready ones and your own (1.6.2)

Five kits are ready: **Swordsman**, **Axeman** (a shield and a crossbow), **Archer**, **Potions** (strength, speed, healing) and **Netherite** (totems and enchanted apples). A kit exists only during the fight: it can't be dropped, put into a chest or sold, and when the fight is over it vanishes. Own things, experience and effects come back, even if the server crashed in the middle of the fight. In every ready kit there are splash potions of Strength II, Swiftness II and Fire Resistance, 99 of each in one slot, and 3 stacks of ender pearls (48).

**How to make your own kit**

1. Put the things into your own inventory just as they should be in the fight: armour on, a shield or a totem in the second hand, the sword, potions and food in their slots.
2. `/ibe editor` → page 2 → "Duels" → "Duel kits". Click a ready kit, or press "Add".
3. Press "Save my inventory as the kit" with **Shift+click**. Your things stay with you.
4. Set the name, the icon and, if you like, the effects for the whole fight. "Permission" makes a kit for the chosen ones, for example `group.vip`.
5. Call a friend: `/duel Steve kit`.

To change a ready kit: "Take the kit", move things around and save again.

**Amounts and items by mouse.** Open the kit's card and click "What is in the kit" (the book). The window shows the kit by slots: armour and the second hand on top, the hotbar at the bottom.

- Click an item: one more. Right click: one less. With Shift: by 16. At 0 the item is gone from the kit.
- Up to 99 of an item fit into one slot, potions too. Armour and weapons are always one by one.
- Click a thing in your own inventory below: a copy is added to the kit, yours stays with you.

<p align="center"><a href="images/gallery/1.6.2-duel-kit.png"><img src="images/gallery/1.6.2-duel-kit.png" alt="What is in the kit: click — one more, right click — one less" width="420"></a><br><sub>What is in the kit: click — one more, right click — one less</sub></p>

**A reward from the server** for a win with kits is off at first. "Reward for a win with kits" sets the sum, "Rewards a day, at most" is 10, so that two friends can't farm it.

```yaml
# plugins/IBEconomy/pvp/duel-kits.yml
kits:
  sword:
    name: "{t:dkn-sword}"
    icon: DIAMOND_SWORD
    enabled: true
    permission: ""
    effects: []                 # "speed:1:600"
    items:
      "helmet": {item: DIAMOND_HELMET, enchants: ["protection:2"]}
      "offhand": {item: SHIELD}
      "0": {item: DIAMOND_SWORD, enchants: ["sharpness:3"]}
      "1": {item: GOLDEN_APPLE, amount: 8}
      "2": {item: SPLASH_POTION, potion: STRONG_STRENGTH, amount: 99, max-stack: 99}   # 99 / slot
      "3-5": {item: ENDER_PEARL, amount: 16}
      "6-21": {item: SPLASH_POTION, potion: STRONG_HEALING}
```

---

<a id="combat-mode"></a>
## 66. Combat mode: `/pvpmode` (1.6.0)

Someone hits a player — a fight starts for both for 15 seconds. While it lasts nobody can escape with a command, and whoever leaves the game dies and drops his items. Every new hit starts the count again.

**What happens in a fight**

- Commands don't work, except messages: `/msg`, `/r`, `/tell`, `/w`, `/pm`. Add your own in "Commands still allowed".
- Teleports of the plugin (the spawn, the hub, home, clan bases, shops) wait for the end of the fight too.
- Flying is turned off. The time runs above the hotbar, the rival's health is at the top.
- After a kill the fight ends at once if you fought nobody else.
- A kick and a server restart are not an escape: the player doesn't die.

Every button and every setting: [EDITOR](EDITOR.md#combat).

<a id="replace-deluxecombat"></a>
### Replacing DeluxeCombat

While DeluxeCombat, CombatLogX, PvPManager or a similar plugin is on the server, our combat mode is silent and touches nothing. The two don't get in each other's way.

1. Stop the server and take the DeluxeCombat file out of `plugins`. Its settings folder may stay.
2. Start the server. `/ibe editor` → "Next page" → "Combat mode" → "Where it works" → mark the maps where PvP is allowed.
3. Call a second player and hit him: the time should run above the hotbar. Try `/spawn` — it is refused. Test it as an ordinary player, an admin's commands work in a fight.
4. Leave the game during a fight and come back: you are dead, the items lie where you were.

In the plugin's PvP arenas the combat mode always works, even if no map is marked.

### Settings

| Setting | What it is |
|---|---|
| `seconds` | how many seconds a fight lasts |
| `block-commands` · `allowed-commands` | forbid commands; which are allowed |
| `no-flight` · `no-elytra` | turn flying off; forbid elytra |
| `action-bar` · `health-bar` | the time above the hotbar; after your hit for `hit-seconds` seconds: the name, hearts and damage, `Steve ❤❤❤❤❤ (-3.5)` |
| `top-bar` | the rival's health also as a bar at the top; off at first, the top is for the boss |
| `quit-is-death` | left during a fight — dead |
| `kill-messages` · `messages` | your own kill messages: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `newbie-minutes` | a newbie can't be hit for the first 30 minutes of his play time; he takes the protection off with `/pvpmode on`; 0 — off |
| `cooldowns` | the pause between enchanted apples is 20 seconds, between golden ones there is none; in a fight with a boss there is no pause (`at-boss`) |
| `toggle.enabled` | a player turns PvP off for himself with `/pvpmode off`. It is off, and the permission `ibeconomy.pvp.toggle` is needed too |
| `enchanted-apple-recipe` | a recipe of the enchanted golden apple: an apple and 8 gold blocks. The game has no such recipe, so it is off at first |

`/pvpmode` without words tells a player whether he is in a fight and how much newbie protection is left.

<a id="trap"></a>
### Trap: an obsidian cube: `/trap` (1.6.0)

An item for fights. A right click — and a closed obsidian cube grows around the player: walls, a roof and a floor. It stands for 10 seconds, nobody can break it, blow it up or push it. Then it is gone and every block is back in its place, even if the server crashed meanwhile. One use takes one trap, the next one works in 30 seconds.

**How to craft it:** in the centre a netherite scrap, above and below it diamond blocks, on the left and on the right ender pearls, obsidian in the four corners. Players see the recipe with `/trap`.

```text
[obsidian]     [diamond block]    [obsidian]
[ender pearl]  [netherite scrap]  [ender pearl]
[obsidian]     [diamond block]    [obsidian]
```

1. Turn it on: `/ibe editor` → page 2 → «Battle items» → «Common settings» → «Where it works» → mark the map. On other maps it can't be crafted, bought or used.
2. It is also in the donation shop of the marked maps for 50 rubies. Change the price in `/ibe editor` → Menus → Donation shop. To give one: `/trap give Steve 4`.
3. Your own recipe: «Battle items» → «Trap» → «Recipe». Click a cell, then an item in your inventory. The time, the cooldown, the size and the cube's block are there too.

It works in players' privates, and everything comes back. It works in PvP arenas and duels too, a little away from the wall. It doesn't work where a WorldGuard region forbids fights (a spawn). Chests, beds and doors are left alone.

Every button and every setting: [EDITOR](EDITOR.md#trap).

<a id="battle-items"></a>
### Battle items: `/battleitems` (1.6.0)

They are got only three ways: crafted, bought in the donation shop for rubies, or bought from players at the auction. They aren't in `/shop`, the market or airdrops. Players sell them to each other only at the auction; the buyer (`/sell`, `/buyer`) never takes them. The setting is «Sell only at the auction». Players find the recipes without a command too: `/ibmenu` → «Battle items and recipes».

<p align="center"><a href="images/gallery/1.6.0-battle-items.png"><img src="images/gallery/1.6.0-battle-items.png" alt="Battle items: the hologram, the window, the trap and its recipe, the donation shop" width="800"></a><br><sub>Battle items: the hologram, the window, the trap and its recipe, the donation shop</sub></p>

| Item | What it does | Corners | Above and below | Left and right | Centre | Rubies |
|---|---|---|---|---|---|---|
| Disorientation | enemies within 10 blocks get blindness, nausea and weakness | amethyst shard | fermented spider eye | diamond | ender eye | 40 |
| Revealing dust | enemies within 15 blocks lose invisibility and are seen through walls for 15 s | glowstone dust | gold block | diamond | sugar | 30 |
| Divine aura | takes bad effects off you and clanmates within 5 blocks, gives regeneration, resistance and speed | gold block | ghast tear | diamond | phantom membrane | 60 |
| Fire tornado | enemies within 8 blocks burn for 8 s, blocks don't burn | blaze rod | magma cream | diamond | fire charge | 40 |
| Freezing snowball | throw it: enemies within 3 blocks of where it lands can't move for 3 s | blue ice | diamond | packed ice | snowball | 45 |
| Talisman of Power | +2 damage, −4 health | diamond block | netherite ingot | blaze rod | totem of undying | 400 |
| Talisman of the Titan | +3 armour, +2 armour toughness, −10% speed | obsidian | netherite ingot | diamond block | totem of undying | 450 |
| Talisman of the Wind | −2 armour, +15% speed | phantom membrane | netherite ingot | rabbit foot | totem of undying | 350 |
| Sphere of Life | −1 damage, +4 health | gold block | enchanted golden apple | diamond block | heart of the sea | 500 |
| Sphere of Rage | +3 damage, −3 armour, +10% attack speed | blaze rod | wither skeleton skull | netherite ingot | heart of the sea | 600 |
| Sphere of the Abyss | +2 damage, +2 health, +2 armour, −15% attack speed | echo shard | nether star | netherite ingot | heart of the sea | 900 |

Talismans and spheres are held in the left hand (key F) and work while they are there; one at a time.

1. Turn it on: `/ibe editor` → page 2 → «Battle items» → «Common settings» → «Where it works» → mark the map. The trap works there too.
2. Every item opens on its own there: the recipe cell by cell, the time, the radius, the effects, what a talisman gives. An edit works on the items already given out too. «Add» makes a new talisman. Prices: `/ibe editor` → Menus → Donation shop → battle.

Clanmates, newbies under protection and people in someone else's duel aren't hurt. In PvP arenas and duels the items and the trap work at once, even if the arena is on another map; to forbid them, turn off «Battle items» in the arena's card. At a spawn with `pvp: deny` they don't work.

**How to use them**

| What is in the hand | What to press |
|---|---|
| Disorientation, Revealing dust, Divine aura, Fire tornado | right click — works at once around you |
| Freezing snowball | right click — throw it |
| Talismans and spheres | nothing: move them to the left hand (the F key), they work while they are there |
| Trap | right click — the cube grows around you and everyone near |

**If an item is missing or doesn't work**

| What you see | What to do |
|---|---|
| No "Battle items" button in the donation shop | The map isn't marked: "Battle items" → "Common settings" → "Where it works". Check on the map itself: the common hub has no donation shop of its own |
| The button is there, but one item is missing | It is off: open it in "Battle items" and press "Enabled" |
| An item can't be crafted | You are on another map, or its recipe is off in the item's card |
| "You can't fight here" | A WorldGuard region with `pvp: deny`, usually the spawn. To allow it: "Common settings" → where fights are forbidden |

The trap is set up in the same place, first in the list. The maps are marked once for all items and the trap together. The button "Take one for yourself" in a card gives you one item to test.

Every button and every setting: [EDITOR](EDITOR.md#battle).

---

<a id="airdrop"></a>
## 67. Events: airdrop (1.6.0)

Every two hours a crate of items falls from the sky. There are eight kinds: the common "Airdrop", "War airdrop", "Treasure airdrop", "Magic airdrop" and the rare "Legendary airdrop". And the mystic chest of three levels: common, rich and elite. Each has its own crate and items, and the same one never falls twice in a row. The chat tells the coordinates, a beam and a timer stand above the crate. In 5 minutes it opens and the items go to whoever is there first. Then the crate disappears and the place is as it was.

<p align="center"><a href="images/gallery/1.6.0-airdrop-trader.png"><img src="images/gallery/1.6.0-airdrop-trader.png" alt="An open airdrop and what is inside, the secret trader and his goods" width="700"></a><br><sub>An open airdrop and what is inside, the secret trader and his goods</sub></p>

The crate never falls into water, someone's private or a region.

**Turn it on in a minute**

1. `/ibe editor` → "Next page" → "Airdrop" → "Where it works" → mark the map.
2. Click a kind and put the items: a click on an item in your inventory adds it to the list with its enchantments and name. Every item has its own chance, and there are always at least five different items in the crate. The name, the crate's block and how often this kind falls are there too; kinds can be added, copied and deleted. Start one: `/mapevents start airdrop anarchy war`.
3. Press "Start now" to see it right away. "Stop" removes it.
4. From then on it comes by itself. The window `/mapevents` shows players what is on and when the next one is.

Every button and every setting: [EDITOR](EDITOR.md#airdrop).

<a id="event-schedule"></a>
### The schedule: the same for the airdrop, the trader, contests and the boss

Every event has its own settings, but they all work alike:

<p align="center"><a href="images/gallery/1.6.0-events.png"><img src="images/gallery/1.6.0-events.png" alt="Events: the hologram of the map, the settings of the airdrop, contests and the secret trader, the contest bar" width="800"></a><br><sub>Events: the hologram of the map, the settings of the airdrop, contests and the secret trader, the contest bar</sub></p>

| Setting | What it is |
|---|---|
| `schedule` | come by itself; `false` — only with the admin's button and command |
| `every-minutes` · `spread-minutes` | once in how many minutes and how much to add at random so that nobody guesses the time |
| `min-players` | how many players must be on the map; fewer — the event waits |
| `days` · `from` · `to` | days of the week and hours in the server's time; empty — every day |
| `worlds` | in which worlds of the map (names of their folders); empty — the normal world for the airdrop and the trader, all worlds of the map for contests |

```
/mapevents                              # the window of the map's events
/mapevents start airdrop anarchy        # start now on this map
/mapevents stop airdrop anarchy         # stop
/ibholo create e1 map-events            # a hologram with all events
/ibholo create e2 airdrop               # a hologram only about the airdrop
/ibtrader create e3 event-keeper        # a villager who opens the window of events
```

**Which villager to place.** The airdrop, the secret trader, contests, the boss and the death chest share **one villager** — "Villager: events". The button is in the settings of every event, but it places the same villager, so one per map is enough. He shows the events that are on for this map: what is on now and when the next one is. The airdrop, the trader and the chest themselves appear without a villager. Only the arena (entrance and exit), duels and the courier have villagers of their own.

| What you see | What to do |
|---|---|
| Not all events are in the window | The missing ones are not marked on this map: open the event → "Where it works". The boss and the death chest are turned on by arenas, not by maps |
| An event doesn't come by itself | Too few players (`min-players`), the wrong hours or `schedule: false`. To check at once: "Start now" |
| The crate fell too far away | Lower `max-distance` or raise `open-after-seconds` so that players have time to get there |
| The airdrop fell in the hub | Mark the map's normal world in "In which world (optional)" |

<a id="event-compass"></a>
### The compass and the teleport for admins

**The compass** is a bar at the top of the screen: an arrow to the place, the metres and the time. The arrow moves as the player turns. It is switched on and off separately for every function:

| Function | At first | What changes |
|---|---|---|
| Airdrop | off | on — everyone on the map sees the way to the crate, even with `tell-place: false` |
| Secret trader | off | on — nobody has to look for him by the hint any more, the arrow leads right to him |
| Courier | on | off — instead of the bar the player gets the coordinates of the receiver in the chat |

**Since 1.6.2 the bars of events at the top of the screen are off at first**, on updated servers too: several events at once covered the screen. Players see events in the chat, on the event hologram, at the events villager and in `/mapevents`. Want a bar back? Airdrop and secret trader: "Compass at the top of the screen"; contests: "Contests" → "Common settings" → "A bar at the top" (`boss-bar` in `events/contests.yml`). Once you switch it on, it stays on.

**How to switch it:** `/ibe editor` → "Next page" → "Airdrop" ("Common settings"), "Secret trader" ("Settings") or "Courier" → **"Compass at the top of the screen"**. One click — on, one more — off. It works at once, even if the crate has already fallen. The colour of the bar is next to it.

```yaml
# plugins/IBEconomy/events/airdrop.yml · secret-trader.yml · courier.yml
compass: true
bar-color: YELLOW
admin-teleport: true
```

**The teleport for admins.** When an airdrop falls, the secret trader comes or a courier's receiver appears, admins get a line in the chat with the button **`[Teleport]`**. Players don't see it.

<p align="center"><a href="images/gallery/1.6.0-teleport.png"><img src="images/gallery/1.6.0-teleport.png" alt="The &quot;Teleport&quot; button that only admins see" width="560"></a><br><sub>The "Teleport" button that only admins see</sub></p>

- It puts you on safe ground about 10 blocks away, facing the place. So the parcel isn't delivered by itself, and you can look around, check or take a picture.
- If you carry a parcel yourself, this button doesn't lose it. An ordinary teleport does.
- The same by command: `/mapevents tp airdrop anarchy`, `/mapevents tp trader anarchy`, `/mapevents tp courier Steve`.
- Too many lines in the chat? Switch off **"Teleport button for admins"** in the same settings, separately for every function.
- The permission is `ibeconomy.mapevents.admin`; operators have it.
- There is no such button for the boss and the death chest: they are always in the arena.

### Airdrop settings

| Setting | What it is |
|---|---|
| `min-distance` · `max-distance` | how far from the world's spawn it falls, in blocks |
| `open-after-seconds` · `stay-minutes` | in how long it opens and how long it stays open |
| `tell-place` · `beam` | tell the coordinates in the chat; the beam above the crate. Turn the first off and players will search for the beam |
| `compass` · `bar-color` | the compass at the top of the screen and its colour. [In detail](#event-compass) |
| `admin-teleport` | the "Teleport" button in the chat for admins |
| `items` · `max-items` | for every kind: what is inside, with what chance, how many different items (`min-items`, `max-items`) |
| `call` | a player calls an airdrop for rubies with a button in `/mapevents`. Off at first |

| Kind | `weight` | How often | Different items |
|---|---|---|---|
| Airdrop | 40 | 31% | 5–9 |
| War airdrop | 25 | 19% | 5–9 |
| Treasure airdrop | 20 | 15% | 5–9 |
| Magic airdrop | 20 | 15% | 5–9 |
| Legendary airdrop | 6 | 5% | 5–9 |
| Mystic chest | 12 | 9% | 5–8 |
| Rich mystic chest | 6 | 5% | 6–9 |
| Elite mystic chest | 2 | 2% | 7–10 |

The share is counted from the sum of the `weight` numbers: raise one kind and the others come less often. Switch a kind off in its card if you don't need it.

---

<a id="secret-trader"></a>
## 68. Events: secret trader (1.6.0)

Every three hours a villager with rare items comes to the map. He stays for 15 minutes, has few items and has to be found: the chat tells only roughly where he is.

**How to turn it on**

1. "Secret trader" → "Settings" → "Where it works" → mark the map.
2. "Goods": there are 8 ready goods. Change the price, the currency and the amount, or add your own item from the inventory.
3. Press "Start now" and find him.

| Setting | What it is |
|---|---|
| `place` | `random` — a random place, `spots` — one of yours |
| `spots` | your places: stand there and press the button, as many times as you like |
| `hint` | what the chat says: `exact` — the exact place, `area` — roughly, `none` — nothing |
| `compass` · `bar-color` | the compass at the top of the screen and its colour. [In detail](#event-compass) |
| `admin-teleport` | the "Teleport" button in the chat for admins |
| `stay-minutes` | how many minutes he stays |
| `goods-count` | how many different goods he brings out of the whole list |
| `goods` | `stock` — how many he has in all, `per-player` — how many one player can buy, `weight` — the bigger, the more often it comes up |

```yaml
# plugins/IBEconomy/events/secret-trader.yml
goods:
  totem: {item: TOTEM_OF_UNDYING, price: 15000, currency: "", stock: 3, per-player: 1, weight: 10}
  star:  {item: NETHER_STAR, price: 20, currency: rubies, stock: 1, per-player: 1, weight: 2}
```

Every button and every setting: [EDITOR](EDITOR.md#trader).

---

<a id="contests"></a>
## 69. Events: contests: `/contest` (1.6.0)

Every hour and a half everyone on the map competes for 10 minutes. `/contest` shows the time, your score and the leader. The first three places get prizes; just playing is enough to take part.

| Type | What gives points |
|---|---|
| `fish` | caught fish |
| `ore` | mined ore |
| `wood` | felled wood |
| `mobs` | killed mobs |
| `harvest` | harvested ripe crops |

Blocks placed by hand and mobs from spawners don't count.

**How to turn it on**

1. "Contests" → "Contests and the schedule" → "Common settings" → "Where it works" → mark the map.
2. The same list has five ready contests. Turn off those you don't need, change the time and the name.
3. "Prizes for three places": money, items and commands for every place.

A player's command `/contest` shows the score and the first three. To start a certain one: `/mapevents start contest anarchy fishing`. A prize can be a command too:

```yaml
# plugins/IBEconomy/events/contests.yml
prizes:
  1: {money: 5000, currency: "", items: ["DIAMOND:8"], commands: ["ibcase givekey %player% donate 1"]}
```

Every button and every setting: [EDITOR](EDITOR.md#contest).

---

<a id="boss"></a>
## 70. Events: boss (1.6.0)

Every four hours a boss comes out and everyone fights it together. Its health and your damage are at the top of the screen. The reward is shared: more damage — more money. The first three places get items on top. Bosses come out only in PvP arenas, whatever map the arena is on. A boss walks around the arena until it is killed or its time is up, even with nobody on the server, and it is seen from outside.

<p align="center"><a href="images/gallery/1.6.0-boss.png"><img src="images/gallery/1.6.0-boss.png" alt="Two bosses in the arena with their helpers, the boss hologram and the death chest" width="700"></a><br><sub>Two bosses in the arena with their helpers, the boss hologram and the death chest</sub></p>

There are five ready bosses, from a weak one to a very strong one. Every time **a random one** comes out: not the one who was in this arena last time, and different arenas get different bosses at once. The tier is seen in the name and in the colour of the bar. Each has its own tricks and prizes, and you can add your own bosses. A boss breaks no blocks.

Updated from 1.6.0 or 1.6.1? The new bosses are added by themselves, and "Wither King" and "Sand Giant" get the new strength and pool. Bosses you made yourself are not touched.

**How to turn it on**

1. The boss comes out in a PvP arena. [Make one](#arena-make), and the boss will come there on schedule at once.
2. Several arenas? "Boss" → "Bosses and the schedule" → "Common settings" → "Which arenas": mark one, several or "All PvP arenas".
3. Press "Start now" and check. On the peaceful difficulty there are no mobs, so there is no boss either.

| Setting | What it is |
|---|---|
| `arenas` | in which arenas: `[all]` — in all, `[pvp-1, pvp-2]` — in these, empty — nowhere |
| `tier` · `chance` | tier and chance: `common`, `rare`, `epic`, `legendary`, `mythic`; twice the chance — comes out twice as often, `0` — only with "Start now" |
| `mob` · `health` · `damage` · `speed` · `size` | which mob, how much health, how hard it hits, how fast it walks and how big it is. [How to make a boss stronger or weaker](#boss-strength) |
| `money` | the money for everyone, shared by damage |
| `min-damage-percent` | whoever dealt less than this percent gets no reward |
| `start-on` | `all` — in all the marked ones at once, `random` — in one of them each time |
| `no-pvp` | while the boss is alive, players in the arena can't hit each other, so that they fight it together; `false` — they can, as always |
| `abilities` | tricks: lightning, throw back, pull in, set on fire, poison, call minions, rage at the end of the fight; the helpers come out together with the boss |
| `ability-seconds` | once in how many seconds it does a trick |

The hologram `/ibholo create b1 boss` shows the boss's health and the best by damage, and when there is no boss — how long to wait. Commands: `/mapevents start boss all`, `/mapevents start boss pvp-1`, `/mapevents stop boss all`.

| Boss | Tier | Health | Damage | Minutes | Money for all |
|---|---|---|---|---|---|
| Rotten Brute | Common | 200 | 10 | 8 | 1000 |
| Spider Queen | Rare | 400 | 15 | 8 | 4000 |
| Axe Chief | Epic | 1000 | 20 | 10 | 10000 |
| Sand Giant | Legendary | 1500 | 30 | 12 | 20000 |
| Wither King | Mythic | 2000 | 40 | 12 | 40000 |

<p align="center"><a href="images/gallery/1.6.2-bosses.png"><img src="images/gallery/1.6.2-bosses.png" alt="Five bosses: the tier, the health and the damage of each one" width="800"></a><br><sub>Five bosses: the tier, the health and the damage of each one</sub></p>

Damage 40 kills a player without armour with one hit; in netherite with Protection IV one hit takes about 4 hearts. An ability hurts less than a hit, so it never kills a well-armoured player from afar.

New in 1.6.2: `leap` jumps and hits the ground, `dash` rushes at a player, `freeze` for 3 seconds, `blind` for 4, `heal` 5% of its health, `shield` for 4 seconds (5 times less damage), `fireballs`, `blink` appears behind the back. Every one is switched on and off with a click: the boss's card → "Abilities".

<p align="center"><a href="images/gallery/1.6.2-boss-card.png"><img src="images/gallery/1.6.2-boss-card.png" alt="The card of a boss: everything is changed by mouse" width="420"></a><br><sub>The card of a boss: everything is changed by mouse</sub></p>

Every button and every setting: [EDITOR](EDITOR.md#boss).

<a id="boss-cmi-bar"></a>
### Health bar of CMI at the top: how to switch it off

Have CMI on the server? It shows its own health bar at the top for everyone you hit: players, mobs and bosses. So at a boss there are two bars with the same name: ours and the one from CMI, with a number in brackets, like in the picture. In duels and PvP our plugin shows nothing at the top: the rival's health is above the hotbar and on the sidebar.

<p align="center"><img src="images/gallery/1.6.2-two-bars.png" alt="The bar of CMI at the top of the screen" width="640"><br><sub>The bar of CMI at the top of the screen</sub></p>

**How to switch it off**

1. Open the file `plugins/CMI/config.yml`.
2. Press Ctrl+F and find `HpBarEnabled`. It is in the `BossBar` section.
3. Change `true` to `false` and save the file.
4. Type `/cmi reload` on the server.

```yaml
# plugins/CMI/config.yml
BossBar:
  HpBarEnabled: false
```

The bar of CMI goes away everywhere, ours stays. Want to keep CMI's bar for ordinary mobs? Leave `true` and add the mobs of the bosses to `HpBarBlackList`: `Zombie`, `Spider`, `Vindicator`, `Husk`, `Wither_skeleton`. In duels the bar of CMI will stay then: that list is only for mobs.

<a id="boss-prizes"></a>
### Prizes for the boss: the common pool and three places

Two different prizes are given for a boss, and they add up:

| Prize | Who gets it | Where to change it |
|---|---|---|
| **The common pool** | everyone who dealt at least 1% of the damage (`min-damage-percent`). Shared by damage | the card of the boss → "Money for everyone, by damage" |
| **Prizes for places** | the first three by damage, on top of their share | the boss's card → **Prizes for three places** |

**Example.** The pool is 30,000. You dealt half of all the damage and came first: you get 15,000 from the pool plus the prize for first place.

**How to set the prizes for places**

1. `/ibe editor` → **Next page** → **Boss** → the boss's card → **Prizes for three places**.
2. Click first, second or third place.
3. Fill in what you need, the rest may stay empty:

| Button | What it gives |
|---|---|
| **Reward: money** | money for this place. Shift + click — type the amount |
| **Currency** | in which currency: rubies are possible too. Empty — the main one |
| **Prize: items** | click items in your own inventory, with enchantments and names |
| **Commands** | anything else: a privilege, a case key, a kit. Run by the console, `%player%` is the winner |
| **What to call the prize** | if the prize is a command, say it in words, for example "VIP for 3 days": this is what the chat shows. Empty — the chat says "bonus" |

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  wither-king:
    prizes:
      1: {money: 10000, currency: "", items: ["NETHERITE_INGOT:2"], commands: ["lp user %player% parent addtemp vip 3d"], text: "VIP for 3 days"}
      2: {money: 50, currency: rubies, items: ["GOLDEN_APPLE:4"], commands: []}
      3: {money: 2000, currency: "", items: [], commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- Every boss has its own prizes, ready ones and your own alike. A place left empty gives nothing; the money from the pool comes anyway.
- Updated from an older version? The common prizes of all bosses have moved into the card of every boss that had none of its own, nothing is lost.
- The winner has left the server or the map? The money comes at once, items and commands wait until he is back on the map of the arena. No room in the inventory — the items go to `/ibmail`.
- Prizes of [contests](#contests) are set in the same way: **Contests** → **Prizes for three places**.
- Which words commands understand and ready examples: [here](#command-words).

Every button and every setting: [EDITOR](EDITOR.md#contest-prizes).

<a id="boss-strength"></a>
### How to make a boss stronger or weaker

Every boss has its own settings, all of them with the mouse. Are 15 people fighting and he falls too fast? Give him more health. Nobody can beat him? Take some damage away.

1. `/ibe editor` → **Next page** → **Boss** → **Bosses and the schedule**.
2. Click the boss you want, for example "Sand Giant".
3. Click a button: left click — more, right click — less. **Shift + click — type your own number in the chat**, this is faster for big numbers.
4. New numbers work from the next time he comes out. Is he in the arena now? Click **Stop**, then **Start now**.
5. Went too far? **Undo** at the bottom takes the last change back.

| Button | What it does |
|---|---|
| **Health** | how long he is beaten; up to 1,000,000 |
| **Damage of a hit** | how hard he hits with his hand. His abilities take about half of it. When less than 30% of his health is left, he hits 1.25 times harder |
| **Speed, a zombie's is 0.23** | how fast he runs; above 0.35 it is hard to get away |
| **Size, 1 — normal** | how big he is; the name above his head rises by itself |
| **Abilities** | what he can do: lightning, throws back, pulls, sets on fire, poisons, calls helpers, rage at the end. Click — choose the ones you need |
| **An ability once in, seconds** | the smaller the number, the more often he uses them |
| **Helpers: which mob** · **Helpers: how many** | who helps him and how many of them, up to 20; 0 — nobody |
| **Minutes** | how long he stays. Gave him much health? Add minutes too, or he will leave alive |
| **Money for everyone, by damage** | the prize for everybody, it is shared by damage |

**Where to start.** These are rough numbers. Try them and change them for your players:

| Who is in the arena | Health | Damage |
|---|---|---|
| 1–3 players, ordinary armour | 600–1000 | 9–12 |
| 4–8 players | 2000–4000 | 12–18 |
| 10–15 players, enchanted netherite | 5000–10000 | 25–40 |

The game counts about two hits a second on one mob, however many players beat him. So with good swords 900 health is about half a minute of hits in a row, and 6000 is 4–5 minutes. Really it takes longer: people run away, heal and fight the helpers.

**Your own boss:** in the list of bosses click **Add a new one**, choose the mob, the name, the health and the damage. To let only him come out, switch off **Works** in the others. Press "Add" and write the name in any language: it becomes the boss's name, and the plugin makes the inner name for the file itself. The colour of the name is a separate button.

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  sand-giant:
    health: 6000
    damage: 20
    minutes: 20
    minions: {mob: HUSK, count: 6}
```

<a id="death-chest"></a>
### Death chest (1.6.0)

On a schedule a chest with a countdown appears in a PvP arena. Time is up — it opens, and the items go to whoever is first. Only those inside the arena can take them, and fighting at the chest is allowed: that is the whole point.

**How to turn it on**

1. Make a [PvP arena](#arena-make). Without one the chest has nowhere to appear.
2. `/ibe editor` → page 2 → "Death chest" → "Common settings" → the arenas: all of them or only the ones you need.
3. Click a kind of the chest and put in items from your inventory, each with its own chance.
4. "Start now" — and see for yourself.

| Setting | What it is | At first |
|---|---|---|
| `arenas` | in which arenas; empty — nowhere | `[all]` |
| `start-on` | `random` — in one of them, `all` — in all at once | `random` |
| `every-minutes` · `spread-minutes` | once in how many minutes and how much to add at random | `180` · `30` |
| `min-players` | how many players must be online on the maps of these arenas | `2` |
| `open-after-seconds` | in how many seconds it opens | `120` |
| `stay-minutes` | how many minutes it stands open | `5` |

Commands: `/mapevents start deathchest all`, `/mapevents start deathchest pvp-1`, `/mapevents stop deathchest all`.

**How it differs from the airdrop:** an airdrop falls at a random place of the map and has to be found. The death chest stands in an arena and has to be fought for.

Every button and every setting: [EDITOR](EDITOR.md#deathchest).

---

<a id="courier"></a>
## 71. Courier: `/courier` (1.6.0)

Simple work for newbies. A player takes a parcel and carries it to a receiver. The longer the way, the better the pay.

<p align="center"><a href="images/gallery/1.6.0-courier.png"><img src="images/gallery/1.6.0-courier.png" alt="The courier: the villager, the receiver, the window, the compass and the pay" width="800"></a><br><sub>The courier: the villager, the receiver, the window, the compass and the pay</sub></p>

1. He clicks the courier villager or types `/courier`. A second click confirms.
2. At the top of the screen are an arrow, the metres and the time left.
3. He reaches the receiver, clicks him and gets the money.

The receiver appears by himself at a random place of the map and then disappears. A teleport or a death — the parcel is lost. By default it is 5 parcels a day.

**How to turn it on**

1. "Courier" → "Where it works" → mark the map.
2. "Villager: courier" is there too. One villager per map is enough. The same with a command: `/ibtrader create kurier courier`.

**The courier in a map's hub.** The villager may stand both in the Anarchy hub and on Anarchy itself; the two worlds must be in one group in `world-groups` in config.yml. The player takes a parcel in the hub, and the top of the screen says which world to go to. When he gets there (a portal, a pit, `/rtp`), the receiver appears not far from him and the arrow turns on. For the first minute a teleport in that world doesn't lose the parcel: the receiver will appear near the new place.

| Setting | What it is |
|---|---|
| `pay` | `base` is always paid, `per-100-blocks` — for every 100 blocks, `max` — never more than this |
| `min-distance` · `max-distance` | how far the receiver can be |
| `time` | how much time there is: `base-seconds` plus `seconds-per-100-blocks` |
| `worlds` | in which worlds the receiver appears; empty — the plugin chooses by itself |
| `per-day` | how many parcels a day; 0 — no limit |
| `lose-on-teleport` · `lose-on-death` | lose the parcel on a teleport and on a death |
| `compass` · `bar-color` | the compass at the top of the screen and its colour. [In detail](#event-compass) |
| `admin-teleport` | the "Teleport" button in the chat for admins |

Every button and every setting: [EDITOR](EDITOR.md#courier).

---

<a id="full-backup"></a>
## 72. Full backup: `/ibe backup` (1.6.0)

Only balances used to be copied. Now a full copy is saved next to them once a day: the whole database and every file of the plugin. That is the mail, the auction, clans, privates, cases, quests, holograms, villagers, statues, arenas, tops and settings.

It works the same with MySQL and without it. It lies in `plugins/IBEconomy/backups/full-….zip`.

**How to bring everything back**

1. Type `/ibe backups` and find the copy you need by its date.
2. `/ibe restore full-….zip` and confirm.
3. Restart the server. Everything comes back at the start, and what was there before is saved as `before-restore-….zip`.
4. Changed your mind before the restart — `/ibe restore cancel`.

```
/ibe backup                                     # make a copy now
/ibe backups                                    # the list of copies
/ibe restore full-2026-12-29_03-00-00.zip       # bring everything back, then restart
/ibe restore cancel                             # cancel it
```

> [!WARNING]
> A full copy holds your settings together with the MySQL password and Discord links. Don't send it to anyone. The plugin doesn't copy worlds and player inventories: for them you need an ordinary copy of the server folder.

In a network with a shared MySQL bring a copy back while the other servers are off.

```yaml
# plugins/IBEconomy/config.yml
backups:
  every-hours: 24
  keep: 7
  full: true            # a full copy along with the balances
  full-keep: 5          # how many of them to keep
  history-days: 30      # how many days of the operation history to take, 0 — all
  files-in-mysql: true  # a copy of the files in the MySQL database itself
```

<a id="mysql-files"></a>
### Copy of the files inside MySQL (1.6.0)

With `storage.type: mysql` the plugin keeps a fresh copy of its own files in the database: clans, the auction, shops, villagers, holograms, arenas and settings. It lies in the `ibeco_files` table and is updated every 10 minutes, on shutdown and after `/ibe backup`. So a dump of the database alone (from your host or phpMyAdmin) is enough to bring everything back.

**The plugin folder is lost, or you moved to another server**

1. Install the plugin again, enter the same MySQL database in `config.yml` (in a network also the `network` section) and start the server. The money is already there.
2. `/ibe restore mysql` lists the copies: the date, the number of files and a ready command.
3. Type the command from the list, for example `/ibe restore mysql server-1a2b3c`, confirm with `/ibe confirm` and restart the server.
4. Enter the site token and the Discord link again: there are no passwords, tokens or webhooks in the copy.

- Money and everything else in the database stay as they are. The present files are first saved to `backups/before-restore-files-….zip`.
- Every plugin folder has its own copy, so a new install never overwrites the old one. In a network the name starts with the server name.
- With SQLite there is nothing to do: `data.db` lies in the same plugin folder. Copy the whole folder while the server is off, or use `/ibe backup`.

---

<a id="v160-lists"></a>
## 73. 1.6.0: commands, permissions, placeholders, holograms and villagers

**Commands**

| | | |
|---|---|---|
| `/arena [id]` | the window of arenas; `/arena pvp-1` — straight into this one | `ibeconomy.arena` |
| `/arena leave` | leave the arena | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` | the top of arena fighters | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | the same as `/arena`: the window of arenas; `/pvp pvp-1` — straight into this one, `/pvp leave` — out | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` | duels: the window or a challenge at once | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | a duel with the server's kit: own things are put away and come back | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | a duel for money with own things, both keep the inventory | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | a duel for everything: the stake and the loser's whole inventory | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` | accept a challenge, refuse it | `ibeconomy.duel` |
| `/duel test [arena]` | an admin tries the duel arena alone: the points and the sidebar, no stakes; `/arena leave` — out | `ibeconomy.admin` |
| `/pvpmode` | whether you are in a fight, the newbie protection | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` | turn PvP off and on for yourself | `ibeconomy.pvp.toggle` |
| `/mapevents` | events of the map: what is on and when the next one is | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` | start or stop an event | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` | teleport to the place, about 10 blocks from it | `ibeconomy.mapevents.admin` |
| `/contest` | the current contest and your score | `ibeconomy.contest` |
| `/courier` | take a parcel | `ibeconomy.courier` |
| `/battleitems` | the list of battle items and their recipes | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` | give a battle item to a player | `ibeconomy.battleitems.admin` |
| `/trap` | the recipe and how to use the trap | `ibeconomy.trap` |
| `/trap give <player> [amount]` | give the trap to a player | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` | bring a full copy back; cancel it | `ibeconomy.admin` |
| `/ibe restore mysql [name]` | bring the files back from the copy in MySQL; without a name — the list | `ibeconomy.admin` |

**Permissions**

| | | |
|---|---|---|
| `ibeconomy.arena` | everyone | arenas: enter, leave, the top |
| `ibeconomy.arena.bypass` | nobody | walk into a closed arena without the entrance |
| `ibeconomy.duel` | everyone | duels for a stake |
| `ibeconomy.pvp` | everyone | `/pvpmode`: the fight and the newbie protection |
| `ibeconomy.pvp.toggle` | nobody | `/pvpmode on` and `/pvpmode off`, `toggle.enabled` is needed too |
| `ibeconomy.combat.bypass` | admins | commands work during a fight |
| `ibeconomy.mapevents` | everyone | the window of events |
| `ibeconomy.mapevents.admin` | admins | `/mapevents start`, `stop` and `tp`, the "Teleport" button in the chat |
| `ibeconomy.contest` | everyone | the contest window |
| `ibeconomy.courier` | everyone | take parcels |
| `ibeconomy.battleitems` | everyone | craft, see and use battle items |
| `ibeconomy.battleitems.admin` | admins | give battle items |
| `ibeconomy.trap` | everyone | craft, see and use the trap |
| `ibeconomy.trap.admin` | admins | give the trap |

**Placeholders (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_arena%` · `%ibeco_arena_name%` | the id of the arena the player is in, or empty; its name |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` | fighters in his arena; in the arena with this id, works from anywhere |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` | for this visit: kills, deaths, the streak, the money earned |
| `%ibeco_arena_combat%` | the line "in a fight" or "you can leave" |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` | the place in the top of the week, kills in all, the leader and his kills |
| `%ibeco_arenakills_week%` | own kills in arenas: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` | a place in the arena top |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` | kills in duels: `day`, `week`, `wipe`, `all`; the place in the duel top |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` | whether the player is in a fight (`true`/`false`), how many seconds, with whom |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` | whether the player is in a duel, the rival, his health, the stake, the time |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | the way of the duel and the kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` | duels won and lost |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` | what is on now and when the next one is; the same with `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` | the contest: points, the place, the first three |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` | the boss: its name, health, full health, your damage |
| `%ibeco_boss_tier%` (1.6.2) | the tier of the boss |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` | the best by damage |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` | the courier: metres to the receiver, the time, parcels left today |

For another map add it at the end: `%ibeco_boss_next_anarchy%`, `%ibeco_toparena_week_1_name_anarchy%`.

**Holograms**

```
/ibholo create h1 arena-top            /ibholo create h2 arena-top-day
/ibholo create h3 arena-top-week       /ibholo create h4 arena-top-all
/ibholo create h5 arena-enter          /ibholo create h6 map-events
/ibholo create h7 airdrop              /ibholo create h8 secret-trader
/ibholo create h9 contest              /ibholo create h10 boss
/ibholo create h11 courier             /ibholo create h12 duels-top
```

Your own lines in any hologram:

```
{stats:arena-week:10}  {stats:duels-week:10}
{event:airdrop}  {event:trader}  {event:contest}  {event:boss}  {event:arena}
{event:contest:top:3}  {event:boss:top:3}
```

**Villagers and statues**

```
/ibtrader create n1 arena-keeper       # the entrance: the window of all arenas
/ibtrader create n2 arena-exit         # the way out of the arena
/ibtrader create n3 duelist            # duels
/ibtrader create n4 event-keeper       # events of the map
/ibtrader create n5 courier            # the courier
/ibstatue podium s1 top:kills          # most kills
/ibstatue podium s2 top:arena          # the best in the arena
/ibstatue podium s3 top:online         # the longest in the game
```

**Actions for menu buttons, holograms and villagers**

```
arena · arena:pvp-1 · arenaleave · duel · mapevents · contest · boss · courier · battleitems · tops:arena · tops:duels
```

New conditions for quests, achievements and the newbie path (the field `type`):

```
arena-kill · duel-win · airdrop · contest · boss · courier
```

<!-- /1.5.4 -->
<p align="center"><a href="#contents">↑ Back to contents</a> · <a href="CONFIG.md">Configuration guide</a> · <a href="../README.md">README</a></p>
