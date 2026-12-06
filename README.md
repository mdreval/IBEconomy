<p align="center"><img src="docs/images/banner.png" alt="IB Economy" width="900"></p>

**English** · [Русский](docs/README.ru.md) · [Українська](docs/README.uk.md) · [Deutsch](docs/README.de.md) · [Español](docs/README.es.md) · [Français](docs/README.fr.md) · [Polski](docs/README.pl.md) · [Português](docs/README.pt.md) · [Türkçe](docs/README.tr.md) · [中文](docs/README.zh.md)

**Configuration guide, every setting explained:** [English](docs/CONFIG.md) · [Русский](docs/CONFIG.ru.md) · [Українська](docs/CONFIG.uk.md) · [Deutsch](docs/CONFIG.de.md) · [Español](docs/CONFIG.es.md) · [Français](docs/CONFIG.fr.md) · [Polski](docs/CONFIG.pl.md) · [Português](docs/CONFIG.pt.md) · [Türkçe](docs/CONFIG.tr.md) · [中文](docs/CONFIG.zh.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a></p>

<p align="center">
  <a href="docs/images/screenshots/01-balance.png"><img src="docs/images/screenshots/01-balance.png" alt="Balance on every map" height="110"></a>
  <a href="docs/images/screenshots/06-history.png"><img src="docs/images/screenshots/06-history.png" alt="Transaction history" height="110"></a>
  <br>
  <a href="docs/images/screenshots/03-bank.png"><img src="docs/images/screenshots/03-bank.png" alt="Bank" height="190"></a>
  <a href="docs/images/screenshots/04-banknote.png"><img src="docs/images/screenshots/04-banknote.png" alt="Banknote" height="190"></a>
  <a href="docs/images/screenshots/09-baltop.png"><img src="docs/images/screenshots/09-baltop.png" alt="Richest players" height="190"></a>
</p>

# IB Economy

A multi-currency economy plugin for Minecraft servers. One primary currency for shops and jobs, any number of extra currencies (for example a donation currency), separate balances per map, a bank with interest, banknotes, currency exchange, shared accounts, protection against dupes, backups and a web panel. Free to use; the source code is open for reading, but copying and changing it need the author's permission.

## Features

- **Several currencies.** Each currency is a file in `currencies/`: name, symbol, decimals, starting balance, limits, transfer tax, cooldown, own command (`/rubies`).
- **Balances per map.** Worlds are grouped into maps (Survival, Anarchy, Hub...). A currency can have its own balance on every map or one balance for the whole server. Money stays on its map: transfers, the bank, shared accounts and banknotes all work inside one map, so money earned on Anarchy cannot be spent on Survival.
- **Vault and VaultUnlocked.** Shops, jobs, auctions and markets work with the primary currency through Vault; VaultUnlocked plugins see every currency.
- **Playtime reward.** Every N minutes of active play the player gets money (AFK time does not count). Different amounts by permission.
- **Bank with interest.** Savings separate from the wallet, levels with capacity and interest. Can be turned off. AFK players get no interest.
- **Banknotes.** `/withdraw 1000` turns money into an item. Each banknote works once, so a duplicated copy is useless.
- **Exchange.** `/exchange rubies dollars 5` at rates you set, only in the directions you allow.
- **Shared accounts.** Clan or town accounts with an owner and members.
- **Anomaly protection.** Admins are warned when a player receives too much in a short time; optional automatic freeze.
- **Alt protection.** A new player can give money away (`/pay`, banknotes, shared accounts) only after `pay.min-playtime-minutes` of play (60 by default), so alt accounts cannot feed a main one.
- **Backups.** Automatic CSV backups of all balances, `/ibeconomy restore` in one command.
- **Web panel.** Read-only browser view: totals, top, player balances and history. Token login.
- **Discord.** Large transfers and admin actions to a channel through a webhook.
- **Works with CMI, EssentialsX and others.** See [Compatibility mode](#compatibility-mode).
- **Import** from CMI, XConomy, TheNewEconomy, EasyEco, EssentialsX, PlayerPoints and any Vault economy.
- **10 languages**: English, Russian, Ukrainian, German, Spanish, French, Polish, Portuguese, Turkish, Chinese. Each player can see messages in the language of their game.
- **Folia** support from day one.
- **Server networks** (BungeeCord, Velocity, Waterfall): one setting turns on shared money for all servers. Off by default — a single server needs no MySQL.
- **Server treasury (1.1).** Taxes, fees and losses go to the treasury instead of vanishing; admins pay prizes and loans from it.
- **Finance (1.1).** Loans with interest and overdue penalties, term deposits, wealth tax, inactivity tax, `/eco undo` and economy statistics.
- **Game mechanics (1.1).** Money loss on death per map, bounties, daily reward with streaks, lottery, coin flip.
- **Trade (1.1).** `/sell` and `/worth` with prices per map and a daily limit, donation-currency shop, recurring payments (claim rent, VIP fee), personal banknotes, physical coins with dupe protection.
- **Integrations (1.1).** Clan and town banks (SimpleClans, Towny...), Discord bot commands through DiscordSRV, `/ibe open` for NPCs and holograms, map names per language, ActionBar and sound on income, daily transfer limit.
- **Trading (1.1.2).** Safe `/trade` window for items and money, EssentialsX-style shop signs `[Buy]` `[Sell]` `[Trade]`, `/pay` menu with player heads, floating `/sell` prices.
- **Donations (1.1.2).** Website top-up: your store sells only the donation currency and runs a console command; players can't use it, the same payment is never delivered twice.
- **Tops (1.1.2).** Built-in top holograms (all-time, week, day), a public top page on its own port, charts in the web panel.
- **Seasons (1.2.0).** Before a map wipe the plugin backs up every balance and saves the map's top as a season: `/halloffame anarchy`, `/baltop anarchy season 1`.
- **Money between maps (1.2.0).** `/mapmoney` moves your own money to another map along the routes you allow, with a fee (for example 30%), one way only.
- **Region shop (1.2.0).** Sell or rent WorldGuard regions (houses) for the money of their map: `/realty`.
- **Earnings and mines (1.2.0).** Money for mobs and ore with anti-abuse, mines that refill by themselves, income tax.
- **Community (1.2.0).** Server goals (crowdfunding), referrals with an IP check, insurance against death loss, loans between players, alt protection, promo codes (ready, off).
- **Bedrock (1.2.0).** Geyser/Floodgate players get forms with buttons instead of chest menus.
- **Top rewards (1.2.1).** Every week and every month the top 3 earners of each map get prizes from the treasury automatically (5000 / 3000 / 1000 by default); admins can top up the treasury with `/treasury add`.
- **Block privates (1.2.1).** Place a gold or diamond block — a WorldGuard region appears around it. Holograms, durability, raids, a paid anti-raid shield, hidden privates and effects for rubies, `/phome`; separate settings for anarchy and survival maps.
- **[SellAll] sign (1.2.2).** One click sells everything in the inventory at `prices.yml` prices, like `/sell all` — put it next to a mine.
- **Mine auto-pickup (1.2.2).** In mines everything that drops from a block goes straight into the inventory of the player who broke it — nobody standing next to them can take it.

## Screenshots

<table>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/01-balance.png" alt="Balance on every map"><br><sub>Balance on every map</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/02-playtime-reward.png" alt="Playtime reward"><br><sub>Playtime reward</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/09-baltop.png" alt="Richest players"><br><sub>Richest players</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/03-bank.png" alt="Bank"><br><sub>Bank</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/04-banknote.png" alt="Banknote"><br><sub>Banknote</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/05-banknote-cash.png" alt="Cashing in a banknote"><br><sub>Cashing in a banknote</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/06-history.png" alt="Transaction history"><br><sub>Transaction history</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/11-exchange.png" alt="Exchange rates"><br><sub>Exchange rates</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/10-admin-menu.png" alt="Admin menu"><br><sub>Admin menu</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/12-shared-accounts.png" alt="Shared accounts"><br><sub>Shared accounts</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/07-info.png" alt="Plugin info"><br><sub>Plugin info</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/08-placeholders.png" alt="Placeholders on a scoreboard"><br><sub>Placeholders on a scoreboard</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/14-discord-bot.png" alt="Discord bot: !balance and !top"><br><sub>Discord bot: !balance and !top</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/13-discord-notifications.png" alt="Discord: large transfers and admin actions"><br><sub>Discord: large transfers and admin actions</sub><br><br><img src="docs/images/screenshots/15-pay-confirm.png" alt="Confirmation of a large transfer"><br><sub>Confirmation of a large transfer</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/16-eco-stats.png" alt="Economy statistics: /eco stats"><br><sub>Economy statistics: /eco stats</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/17-discord-top-maps.png" alt="Discord: !top for several maps"><br><sub>Discord: !top for several maps</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/18-history-undo.png" alt="History: click a line to undo"><br><sub>History: click a line to undo</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/21-term-deposits.png" alt="Term deposits with a [Close early] button"><br><sub>Term deposits with a [Close early] button</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/19-donation-shop.png" alt="Donation shop"><br><sub>Donation shop</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/20-personal-banknote.png" alt="Personal banknote"><br><sub>Personal banknote</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/22-loan.png" alt="Loans"><br><sub>Loans</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/23-lottery.png" alt="Lottery"><br><sub>Lottery</sub><br><br><img src="docs/images/screenshots/24-daily-sell.png" alt="Daily reward and /sell"><br><sub>Daily reward and /sell</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/26-trade-window.png" alt="Safe trade: both halves of the window"><br><sub>Safe trade: both halves of the window</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/25-trade-request.png" alt="Trade request with buttons"><br><sub>Trade request with buttons</sub><br><br><img src="docs/images/screenshots/27-trade-amount.png" alt="Typing your own amount"><br><sub>Typing your own amount</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/28-hologram-top.png" alt="Hologram: richest players"><br><sub>Hologram: richest players</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/29-hologram-week.png" alt="Hologram: top earners this week"><br><sub>Hologram: top earners this week</sub><br><br><img src="docs/images/screenshots/30-hologram-day.png" alt="Hologram: top earners today"><br><sub>Hologram: top earners today</sub></td></tr>
<tr><td align="center" width="50%"><img src="docs/images/screenshots/31-sign-buy.png" alt="[Buy] sign"><br><sub>[Buy] sign</sub></td><td align="center" width="50%"><img src="docs/images/screenshots/32-sign-trade.png" alt="[Trade] sign on a chest"><br><sub>[Trade] sign on a chest</sub></td></tr>
</table>

## Requirements

| | |
|---|---|
| Server | Spigot, Bukkit, Paper, Purpur, Folia, Youer (and other Bukkit-compatible hybrids) |
| Minecraft | 1.21.x and 26.x — every build is started on Paper 1.21.11 and the latest Paper 26.x automatically |
| Java | 21 or newer (Minecraft 26.x servers run on Java 25) |
| Optional | Vault or VaultUnlocked, PlaceholderAPI |

## Installation

1. Put `IBEconomy-<version>.jar` into `plugins/`.
2. Install Vault or VaultUnlocked if your shops and jobs use Vault (almost all do).
3. Start the server. The plugin creates `plugins/IBEconomy/` with `config.yml`, `currencies/` and `lang/`.
4. Set your maps in `world-groups` and the language in `language`, then run `/ibeconomy reload`.

If another economy plugin is installed (CMI, EssentialsX, EasyEco...), read [Compatibility mode](#compatibility-mode) first.

## Moving from another plugin

1. Install IB Economy next to the old plugin.
2. Start the server and run one of:
   - `/ibe import easyeco` — balances and maps from EasyEco (maps are copied when `world-groups` is empty);
   - `/ibe import essentials` — from EssentialsX `userdata`;
   - `/ibe import playerpoints rubies` — PlayerPoints into the rubies currency;
   - `/ibe import vault CMI` — from any economy plugin registered in Vault.
   - `/ibe import cmi`, `/ibe import xconomy`, `/ibe import tne` — straight from their SQLite database (the table is found automatically).
3. Check the preview and confirm with `/ibe confirm` within 30 seconds.
4. Remove the old plugin (or turn its economy off) and restart.

## Compatibility mode

The `economy-provider` key in `config.yml` decides who keeps the **primary** money:

| Value | What happens |
|---|---|
| `ibeconomy` | IB Economy keeps the money, registers in Vault and takes `/balance`, `/pay`, `/baltop`. Recommended. |
| `CMI`, `Essentials`, `XConomy`, ... | The named plugin keeps the primary currency. IB Economy reads and changes it through Vault, does not register its own `/balance` and `/pay`, and still provides its extra currencies, bank, banknotes, rewards and placeholders. |
| `auto` | If another economy plugin is found, it keeps the primary currency, otherwise IB Economy does. |

Only one plugin can keep the same money, so this is one value, not a list of switches.

## Server network (BungeeCord, Velocity)

A single server needs nothing here: network mode is off by default and MySQL is not required.

For several servers behind BungeeCord, Velocity or Waterfall that share money:

1. Create one MySQL or MariaDB database.
2. On every server set `storage.type: mysql` and the same connection details.
3. On every server set `network.enabled: true` and a unique `network.server-name` (`survival`, `skyblock`, ...).
4. Use the same `currencies/` files and `world-groups` on all servers.
5. Restart the servers. `/ibeconomy info` shows "Network: on".

| Key | Default | Meaning |
|---|---|---|
| `network.enabled` | `false` | Turn network mode on |
| `network.server-name` | `""` | Unique name of this server |
| `network.sync` | `database` | How servers learn about changes: `database` — the `ibeco_sync` table in the same database, nothing to install, about 0.5 s delay; `redis` — Redis Pub/Sub, instant, needs a Redis server |
| `network.poll-millis` | `500` | How often to check for changes with `sync: database` |
| `network.redis.host` · `port` · `username` · `password` · `channel` | `localhost` · `6379` · `""` · `""` · `ibeconomy` | Redis connection |

How it works: every balance change goes straight to the database as one atomic statement, so money cannot be lost or spent twice, even if a player uses two servers at once. The other servers get a short "balance changed" message and re-read that balance. Paying a player on another server works, and the "you received money" message reaches them there. The top, history, banknotes, shared accounts and protection freezes are shared too. Nothing has to be installed on the proxy itself.

## What's new in 1.2.2

Replace the jar and restart the server. `config.yml` updates itself once: `hologram.lines` is added to every privat map, and anarchy privates with `height: 0` become cubes. After that the settings are yours. Any section removed from `config.yml` by mistake comes back with its defaults.

### [SellAll] sign

A sign that sells everything at once, like `/sell all` — put it next to a mine or a farm. Line 1 `[SellAll]`, line 2 empty (everything listed in `prices.yml`) or one item (`iron_ingot`). Admins create it (`ibeconomy.sign.create.sellall`); it works even when the `/sell` command is off.

### Mine drops go to the one who broke the block

In mines everything that drops from a block goes straight into the inventory of the player who broke it — nobody standing next to them can take it. What doesn't fit stays on the ground, but only that player can pick it up. Ore experience goes to them too. `mines.auto-pickup: false` and `auto-pickup-exp: false` turn it off.

### Privates on survival maps

`hologram.lines` per map picks the hologram lines: `type, owner, size, durability, shield, id`. The survival template shows only type, owner, size and ID — no hearts and no anti-raid. Where privates have no durability (`damaged-by: []`) repair and upgrade leave the menu; effects, the shield and hidden privates are turned off per map with their own `enabled: false`.

Privat height is `height` of each type in `types`: `0` — full world height (the survival default), `N` — N blocks up and down from the block. On anarchy privates are cubes, `height` = (`size` − 1) / 2, because the region goes `height` blocks down, takes the block's own layer and goes `height` blocks up (`size: 5, height: 2` → 2 + 1 + 2 = 5): iron 5x5x5, gold 7x7x7, diamond 11x11x11, emerald 15x15x15, netherite 31x31x31 — the block is hidden underground and raiders dig to it. A new height applies to new privates. See [how size and height work](docs/CONFIG.md#how-size-and-height-work).

### Fixes

Copy mines (`/ibmine create <name> copy`) of any shape now refill at `reset-percent`: only the real blocks of the shape count, not the air and empty spots around it.


## What's new in 1.2.1

Replace the jar and restart the server. The `top-rewards` and `private-blocks` sections are added to the end of `config.yml` by themselves; your settings stay.

<p align="center"><img src="docs/images/headers/new-1.2.1.png" alt="New in 1.2.1" width="900"></p>

### Block privates (WorldGuard)

A player places a private block (by default a crafted iron, gold, diamond, emerald or netherite block) and a WorldGuard region with the player as the owner appears around it. It works only in the worlds you list, and every map has its own settings: anarchy — raids and explosions; survival — fair permanent privates (a ready template, off by default).

| Block | Size | Durability | Shop price |
|---|---|---|---|
| Iron block | 5x5x5 | 1 | 5,000 |
| Gold block | 7x7x7 | 1 | 10,000 |
| Diamond block | 11x11x11 | 2 | 25,000 |
| Emerald block | 15x15x15 | 3 | 50,000 |
| Netherite block | 31x31x31 | 5 | 150,000 |

<p align="center"><img src="docs/images/gallery/1.2.1-privates.png" alt="Privates" width="900"></p>

<p align="center"><img src="docs/images/gallery/1.2.1-privat-menus.png" alt="Private menus" width="900"></p>

- A hologram above the block: type, owner, size, durability in hearts, anti-raid status, ID.
- Sneak while placing — a normal block. Inside your own private the block is always normal (you can build with it). `/privat toggle` — off for yourself.
- Region priority 10: privates fit inside big zones with a lower priority and never overlap other privates or regions with priority 10+ (spawn, hub).
- Durability: every explosion near the block takes 1. At zero the block vanishes (no drop) and the private is gone. The block itself can't be blown up, pushed by pistons or taken by a wither.
- Raid: the owner and members get a title, a sound and a message with the coordinates; for 2 minutes after the last hit the private can't be removed, repaired or shielded.
- Anti-raid shield `/privat shield <hours>` for money: explosions don't hurt the private; a cooldown between shields.
- Hidden private `/privat hide` for rubies: only the owner and members see the hologram and the info.
- Effects inside your private for 1 hour: invisibility and resistance for rubies; haste, speed, regeneration, night vision for money.
- Repair and durability upgrades for money; all the money goes to the treasury.
- A message when you enter or leave your own private (other players' privates are not announced).
- `/phome [n]` — teleport to your private (5 s without moving, from the worlds you allow); `/privat sethome` — the point.
- `/privat shop` — buy private blocks (for example in the anarchy hub with anarchy money); admins: `/privat give`.
- Click the block — a menu (Bedrock players get a form).

```yaml
private-blocks:
  command: privat
  home-command: phome
  maps:
    anarchy:
      worlds: [anarchy]
      explosions-break-blocks: true      # raids
      damaged-by: [TNT, CREEPER, END_CRYSTAL, WITHER, ...]
      shield: {price-per-hour: 2000, max-hours: 12, cooldown-hours: 24}
      hide: {currency: rubies, price: 100}
      home: {from-worlds: [anarchy_hub], warmup-seconds: 5}   # example
      shop: {worlds: [anarchy_hub], pay-map: anarchy}          # example
    survival:
      enabled: false                     # turn on for fair privates
      worlds: [survival]
      explosions-break-blocks: false
      damaged-by: []                     # permanent
      flags: {pvp: deny, tnt: deny}
```

### Startup logo

On startup the console shows the IB Economy logo in a frame with the version, server, storage, currencies, enabled features and the start time. `startup-banner: false` — one short line instead.

### Top rewards of the week and month

Every 7 days the three players who earned the most on a map get prizes: 5000, 3000 and 1000. Every 30 days — the top of the month (15000, 9000, 3000). The money comes from the treasury (taxes, fees, map transfers...), so prizes don't print new money.

- "Earned" means income from the game: selling, jobs, mobs and ore, the daily bonus, lottery, bounties, interest, referrals. Money sent by other players doesn't count, so a place can't be bought with transfers. `by: balance` — rank by the balance at the end of the period instead.
- Every map has its own top and its own prizes (Survival, Anarchy, Virus separately). `maps` — which maps (empty = all), `skip-maps` — which to skip (hub).
- If the treasury has less than the prize, the prize is cut to what is there. `from-treasury: false` — prizes are new money.
- The winners are announced in chat and Discord; each winner gets a personal message. `commands` — extra commands per place (a rank, an item).
- Add or remove places by adding numbers to `rewards`; add your own periods (for example `day: {days: 1, ...}`).
- The first period starts when the server starts with 1.2.1; the first weekly payout is 7 days later.
- Admins with `ibeconomy.top.exempt` and hidden players are not in the top.

```yaml
top-rewards:
  enabled: true
  by: earned            # earned | balance
  from-treasury: true
  maps: []              # empty = every map
  skip-maps: [hub]
  periods:
    week:
      days: 7
      rewards: [5000, 3000, 1000]   # 1st, 2nd, 3rd place; more numbers = more places
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:
        - ["lp user %player% parent addtemp top1 30d"]   # 1st place
```

Commands: `/toprewards` — periods, prizes and time left (everyone); `/toprewards payout week` — pay the week's prizes now and start a new week (admin). Placeholder: `%ibeco_toprewards_week_left%` — time until the weekly payout.

### Putting money into the treasury

`/treasury add <amount> [currency] [map]` — an admin puts money into the treasury, for example to fund the first prizes or for tests. Players can't do it. Example: `/treasury add 20000 dollars anarchy`. The treasury of a global currency is now shown as "the whole server" instead of "-".


## What's new in 1.2.0

Replace the jar and restart the server. The 13 new sections are added to the end of `config.yml` by themselves; your settings stay. Everything can be turned off with `enabled: false`. **Off by default:** earnings, income tax, promo codes. The rest is on but does nothing until you set it up (routes, regions, goals).

<p align="center"><img src="docs/images/headers/new-1.2.0.png" alt="New in 1.2.0" width="900"></p>

### Seasons and hall of fame

The map wipe is still one command: `/ibeconomy reset dollars anarchy 0` (or `all` for every map). Now, before the wipe:

- a backup of **all** balances is made (`backups/`, restore with `/ibeconomy restore <file>`);
- the top of the map (`seasons.keep-top`, 10 by default) is saved as a season — season 1, 2, 3...

Old tops: `/halloffame anarchy` (last season), `/halloffame anarchy 2`, or `/baltop anarchy season 1`. Placeholders: `%ibeco_season_anarchy%` (number of the last season), `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%` (the last season's top).

### Moving money between maps

`/mapmoney` shows the open routes and fees. `/mapmoney survival 5000` moves 5000 from your current map to Survival, `/mapmoney anarchy virus 5000` — from any map. The fee goes to the treasury.

```yaml
map-transfer:
  no-return: true     # after Anarchy → Survival the player can never move Survival → Anarchy
  once: false         # true — each route only once
  min: 100
  daily-limit: 0      # 0 — no limit
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: anarchy, to: virus, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" — any map
```

No route — no transfer. With `no-return: true` money can't be pumped back and forth: whoever moved Anarchy → Survival can't move Survival → Anarchy.

### Region shop (WorldGuard)

Needs WorldGuard 7. Make a region as usual (`//wand`, `/rg define house1`) and put it on the market:

- `/realty add house1 sale 50000` — sell forever;
- `/realty add house1 rent 5000 7` — rent for 7 days for 5000 (extend: `/realty extend house1`);
- `/realty add house1 sale 50000 rubies` — for another currency.

The price is in the money of the region's map: a house on Virus is paid with Virus money (move money there with `/mapmoney`). Players: `/realty` — menu, `/realty list` — chat list with **[Buy]** / **[Rent]** buttons, `/realty buy|rent|extend <region>`, `/realty my`, `/realty info <region>`, `/realty sell <region>` (sell back for `sell-back-percent`, 50% by default), `/realty tp <region>`. Standing in a region, the name can be skipped.

The buyer becomes the WorldGuard owner of the region (members are cleared). When rent ends the region is free again; `warn-hours` (24) before that the owner gets a reminder. `max-owned` — regions per player (3). Admin: `/realty free <region>` — evict, `/realty remove <region>` — take off the market. The money goes to the treasury.

<p align="center"><img src="docs/images/screenshots/39-realty-house.png" alt="/realty add house1 sale 50000" width="640"><br><sub>/realty add house1 sale 50000</sub></p>

<p align="center"><img src="docs/images/screenshots/41-realty-menu.png" alt="/realty" width="380"><br><sub>/realty</sub></p>

<p align="center"><img src="docs/images/screenshots/40-realty-list-info.png" alt="/realty list · /realty info house1" width="600"><br><sub>/realty list · /realty info house1</sub></p>

### Earnings: mobs and ore

`earnings.enabled: true` — money for killing mobs and mining ore, prices in `mobs` and `ores`. It's paid once a minute as one history line; the action bar shows `+2 (zombie)`.

- `maps` — where it pays (empty — everywhere), `disabled-maps` — never (Survival by default);
- `ores-only-in-mines: true` — ore pays only inside mines;
- anti-abuse: no money for spawner and egg mobs, blocks placed by players, silk touch, creative mode; `hourly-cap` (2000) — the most per hour;
- mob farms: `chunk-kill-limit` (30) mobs per chunk per `chunk-window-minutes` (10) — a farm or AFK grinding in one spot soon stops paying, normal hunting pays; mobs from breeding, golems and split slimes don't pay either;
- `vip-bonus-percent` for `ibeconomy.earn.vip`.

Selling the ore and mob drops for money is `/sell` (the `sell` section, prices per map in `prices.yml`) or `[Sell]` shop signs.

### Refilling mines

A zone that refills with ore by itself — for example a mine in the Anarchy hub.

1. Select the area — any way: `/ibmine wand` gives a golden axe (left click a block — corner 1, right click — corner 2); or the WorldEdit axe `//wand` — its selection is used automatically; or `/ibmine pos1` and `/ibmine pos2` (the block you look at), if you don't use axes;
2. `/ibmine create hub` — the standard mixed mine from `mines.default-blocks` in config.yml (stone, coal, iron, gold, diamonds);
   `/ibmine create iron iron_ore` — only iron, 100%; `/ibmine create ores iron_ore gold_ore` — half and half; `/ibmine create mix stone:70 iron_ore:30` — your own shares; modded ores too: `/ibmine create rubies modid:ruby_ore`;
3. `/ibmine set hub diamond_ore 10`, `/ibmine unset hub coal_ore` — change the contents later (weight = share);
4. `/ibmine interval hub 15` — refill every 15 minutes, `/ibmine percent hub 70` — or when 70% is dug out;
5. `/ibmine reset hub`, `/ibmine info hub`, `/ibmine list`, `/ibmine delete hub`.

Examples — one ore per mine (select a new area before each one; the first word after `create` is the mine name):

```
/ibmine create iron iron_ore
/ibmine create gold gold_ore
/ibmine create emerald emerald_ore
/ibmine create diamond diamond_ore
/ibmine create diamondblock diamond_block
/ibmine create iron2 stone:70 iron_ore:30
/ibmine interval iron 15
```

**Copy mode — a mine you build yourself.** Place the blocks the way you want them (any blocks, modded ones too), select the area and run `/ibmine create hub copy`. The plugin remembers every block exactly where it stands, and each refill puts the same picture back: ore in the same places, stone in the same places. Changed the design? Rebuild it and run `/ibmine copy hub` — the new look is saved. The copy is kept in `mines/<name>.copy`. Only blocks are saved, not chest contents. `/ibmine set` does not apply to copy mines.

Only admins (`ibeconomy.mine.admin`, op) can make mines — the axe does nothing in players' hands.

Players inside are lifted to the top. Mines are kept in `mines.yml`. Placeholders: `%ibeco_mine_hub_reset%` (time to refill), `%ibeco_mine_hub_left%` (% left).

<p align="center"><img src="docs/images/screenshots/43-mine-mixed.png" alt="/ibmine create hub" width="640"><br><sub>/ibmine create hub</sub></p>

<p align="center"><img src="docs/images/screenshots/44-mine-diamond-blocks.png" alt="/ibmine create diamondblock diamond_block" width="640"><br><sub>/ibmine create diamondblock diamond_block</sub></p>

<p align="center"><img src="docs/images/screenshots/45-mine-info.png" alt="/ibmine info diamondblock" width="600"><br><sub>/ibmine info diamondblock</sub></p>

### Income tax

`income-tax.enabled: true`, `percent: 5` — 5% of chosen income goes to the treasury. `types` — which income: `EARN, SELL, SIGN_SELL` by default; also `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, INTEREST`... `min-income`, `disabled-maps`. No tax: `ibeconomy.tax.exempt`.

### Server goals (crowdfunding)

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

Or right in the game, without config.yml: `/goal create fountain 100000 Fountain at spawn`, then `/goal addcmd fountain broadcast The fountain is built!` (saved to `goals.yml`; `/goal delete fountain` removes it).

`/goal` — progress bars, `/goal give fountain 500` — chip in. When the goal is reached everyone gets a message and the commands run. `/goal reset fountain` — start again. Placeholders: `%ibeco_goal_fountain_percent%`, `_collected`, `_target`, `_left`, `_name`, `_mine` (+ `_formatted`/`_short`).

### Referrals

A newcomer types `/referral <inviter>` in the first `claim-within-minutes` (60) minutes. When the newcomer has played `required-minutes` (120), both get a reward: `reward-referrer` (500) and `reward-invitee` (250), plus `commands`. Accounts from one IP can't invite each other (`block-same-ip`), `max-per-player` (20) invites count per player. `/referral` — how many you invited. Placeholders: `%ibeco_referrals%`, `%ibeco_referrals_paid%`.

### Insurance

`/insurance` — status and price, `/insurance buy 7` — insure for 7 days (`price-per-day` 100, up to `max-days` 30). While insured, death costs no money (the `death-loss` section) or less — `cover-percent`. Placeholders: `%ibeco_insurance%` (time left), `%ibeco_insured%`.

### Loans between players

- `/lend Steve 1000 10 7` — offer Steve 1000 at 10% for 7 days (he returns 1100);
- `/lend accept` · `/lend deny` — the borrower answers (2 minutes);
- `/lend` — my debts and who owes me, `/lend repay [number] [amount]` — pay back, in parts too.

After the due date the debt is taken from the borrower's money automatically (as much as there is), and until it's paid the borrower can't send money. Limits: `max-active-per-borrower` (3 — you can't borrow from 30 people), `max-percent` (30), `max-days` (14), `min-amount`, `max-amount`. Placeholders: `%ibeco_debt%`, `%ibeco_lent%`.

<p align="center"><img src="docs/images/screenshots/42-insurance-loans.png" alt="/insurance buy 30 · /lend · /lend repay" width="600"><br><sub>/insurance buy 30 · /lend · /lend repay</sub></p>

### Alt protection

The plugin remembers each player's last IPs. When money or items go between accounts that joined from one IP (`/pay`, `/trade`, `/lend`, `/referral`):

- `mode: notify` (default) — it goes through, admins with `ibeconomy.protection.alerts` get a message;
- `mode: block` — it's refused.

`checks` — what to check. Not checked: `ibeconomy.alts.bypass`. Every case goes to `admin-actions.log`.

### Promo codes (ready, off)

```yaml
promo-codes:
  enabled: true
  codes:
    START2027: {amount: 500, uses: 100, per-player: 1, expires: "2027-01-31"}
```

`/promo START2027`. A code can also have `currency`, `permission` and `commands`.

### Bedrock menus

With Geyser + Floodgate, players from phones and consoles see every plugin menu — bank, `/pay`, top, shops, regions, admin menu — as a form with buttons. Nothing to set up; without Floodgate nothing changes. Off: `bedrock-menus.enabled: false`.

## What's new in 1.1.5

Replace the jar and restart the server. The new `join-message` section is added to `config.yml` automatically and is **on**.

- **Join greeting.** When a player joins (with AuthMe — after `/login`) they see their head drawn with blocks and next to it: money on every map, rubies and other global currencies, bank savings, place in the top, an unpaid loan, the daily reward and buttons **[Bank] [Daily] [History]**. The text follows `language`, in all 10 languages.
- **Maps without money are skipped.** `hide-maps` (default `hub, lobby, spawn`) are never listed, `maps` chooses the maps by hand, `hide-empty-maps: true` skips maps where the player has nothing.
- **Head:** an 8×8 picture from `head.url` (mc-heads.net by name). If it can't be loaded, Steve's face is shown; `head.enabled: false` — text only.
- **Daily reward on the right map.** In the hub `/daily` shows map buttons and the player picks where the reward goes; `/daily <map>` sends it straight there. Hub maps: `daily.hub-maps` (default `hub, lobby, spawn`); allowed maps: `daily.reward-maps` (empty — every map from `world-groups`).
- `/ibeconomy welcome [player]` — see the greeting without rejoining.
- **New placeholders:** `%ibeco_balances%` / `%ibeco_balances_<currency>%` — money on every map in one line (`Survival: $12,450 · Anarchy: $3,120`), `%ibeco_bank%` / `%ibeco_bank_<map>%` — bank savings. `%ibeco_balances%` works even with `join-message.enabled: false`. Maps: `join-message.maps` (empty — every map from `world-groups`) without `join-message.hide-maps`; names from `group-names`; maps with 0 are shown too.

<p align="center"><img src="docs/images/screenshots/36-join-greeting.png?v=2" alt="Join greeting" width="640"><br><sub>Join greeting</sub></p>

<p align="center"><img src="docs/images/screenshots/37-daily-map-choice.png" alt="In the hub /daily asks which map gets the reward" width="640"><br><sub>In the hub /daily asks which map gets the reward</sub></p>

**Using CMI?** CMI greets players too (`Motd: welcomeMessage` in `plugins/CMI/config.yml`); on startup IB Economy reminds you about it in the console. Keep one greeting:

- the IB Economy one — set `Motd: none` in CMI's `config.yml` and run `/cmi reload`; if `joinServer` in `plugins/CMI/Settings/EventCommands.yml` runs `cmi ctext ...`, set `Enabled: false` there too;
- the CMI one — set `join-message.enabled: false` and put IB Economy placeholders into the `welcomeMessage` text in `plugins/CMI/CustomText.yml`, for example:

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## What's new in 1.1.4

Replace the jar and restart the server. `config.yml` is updated by itself: in `update-check` the old `interval-hours` becomes `interval-seconds` and `github-fallback` is added, your other settings stay.

- **Update check works on more servers.** Spigot is asked the same way as other plugins do it; in 1.1.2–1.1.3 the request could fail silently on some cores (for example Youer), so no notice appeared.
- **GitHub Releases as a fallback.** If Spigot does not answer, the plugin checks GitHub Releases (`github-fallback: true`); the [Download] button then leads to GitHub.
- **Errors are shown.** If a check fails, the console gets the reason once (HTTP code or error) and a line when it works again.
- **`/ibeconomy update`** — check right now and see the answer (works even with `enabled: false`).
- **Interval in seconds:** `interval-seconds` (at least 60): `600` = 10 minutes, `1800` = 30 minutes, `3600` = 1 hour (default), `10800` = 3 hours. The check is on by default, even if the section is missing from `config.yml`.
- **Admin menu:** a player's balances have a **← Back** button to the player list, and the operation history opened from there has a Back button to the balances.

## What's new in 1.1.2

Every feature has its own section in `config.yml` with `enabled: true/false`. After the update the new sections are **appended to your config.yml automatically** and new texts are added to `lang/*.yml`. Restart the server fully (not `/reload`).

| Feature | `config.yml` section | Default | Commands |
|---|---|---|---|
| Safe trade: shared window for items and money, both confirm, items are returned on close or quit | `trade` | on | `/trade <player>` |
| Shop signs like EssentialsX: `[Buy]`, `[Sell]` (server) and `[Trade]` (player shop on a chest) | `signs` | on | — |
| `/pay` menu: player heads → amount → confirmation | `pay-menu` | on | `/pay` |
| Floating `/sell` prices: drop as an item is sold, recover every hour | `sell.floating` | off | `/worth` |
| Website top-up of the donation currency (console only) | `donations` | on | `ibtopup` |
| Top holograms: richest, top earners this week, today | `holograms` | on | `/ibholo` |
| Public top page for players, own port 8156 | `public-top` | on | — |
| Update check: console and admins on join are told when a new version is out, with a download link (Spigot, GitHub Releases if Spigot does not answer). Check by hand: `/ibeconomy update` | `update-check` | on | — |
| Join greeting: head, money on every map (without the hub), bank, top, loan, daily reward and buttons. Check it: `/ibeconomy welcome` | `join-message` | on | — |
| Web panel charts: day, week, month, half a year | `stats` | on | web panel |
| Import from CMI, XConomy, TheNewEconomy | — | — | `/ibe import cmi\|xconomy\|tne` |

**Shop signs.** Line 1 — `[Buy]`, `[Sell]` or `[Trade]`; line 2 — amount; line 3 — item id (`diamond`) or `hand` (the item in your hand, with enchantments and name); line 4 — price, for `[Trade]` `B 100 : S 60` (buy and sell price). A currency may follow the price: `100 rubies`. `[Trade]` must be on a chest or barrel: right click buys from it, left click sells into it, the owner gets the money. Other players can't open, break, blow up or empty a shop chest with a hopper.

**Website top-up.** In your store (Tebex, EasyDonate, your own site) set the console command `ibtopup {player} {amount} {payment_id}`. The store sells only the currency; ranks and kits are bought in-game in `/donateshop`. Only the console or RCON can run it (`donations.console-only: true`); `ibeconomy.topup` is not given to anyone, not even OPs. Optional bonus by amount (`donations.bonus`) and a chat announcement.

**Holograms.** Stand where you want it and run `/ibholo create <name> top`, `week` or `day`, optionally with a currency and a map: `/ibholo create spawn top dollars survival`. `move`, `delete`, `list`, `refresh`. No hologram plugin needed (TextDisplay); they are saved in `holograms.yml` and refreshed every minute. Week counts from Monday, day from midnight; which operations count as earnings is set in `holograms.earn-types`. The map can be any map, not only the one you stand on: put a hologram in the hub that shows the Anarchy top with `/ibholo create anarchy_top top anarchy`, or switch an existing one with `/ibholo set <name> map <map>` (`here` — the map it stands on). Currency and map can be given in any order. Since 1.1.3 there is no limit: put as many holograms of any kind on any maps as you like. The name can be left out — `/ibholo create top` names it `top-1`, `top-2` and so on; a name that is already taken never moves the old hologram, a free name is suggested instead. All holograms are refreshed every minute (`refresh-minutes`). Transfers between players (`/pay`, `/trade`, `[Trade]` signs) are not counted as earnings; add `PAY_IN` to `earn-types` to count them.

**Public top page.** Works on its own, without the admin panel: `http://<server-ip>:8156/` — all-time, weekly and daily tops, currency and map tabs, player heads. Open the port at your host to share the link; `public-top.enabled: false` turns it off.

## What's new in 1.1

Every feature below has its own section in `config.yml` with `enabled: true/false`; a disabled feature registers no commands and does nothing. After an update from 1.0 the new sections are **appended to your config.yml automatically** (your settings and comments stay as they are). Change values, then `/ibeconomy reload`.

| Feature | `config.yml` section | Default | Commands |
|---|---|---|---|
| Server treasury: taxes and fees are collected, prizes and loans are paid from it | `treasury` | on | `/treasury` |
| Wealth tax: a percentage of the part above a threshold | `wealth-tax` | off | — |
| Inactivity tax for players who have not joined for N days | `inactive-tax` | off | — |
| Loans with interest, term, overdue fine and transfer block | `loans` | off | `/loan` |
| Term deposits: money locked for N days at a higher rate | `term-deposits` | off | `/termdeposit` |
| Undo any operation by its number from the history | `undo` | on | `/eco undo <id>` |
| Economy statistics: money created and removed, by type | `stats` | on | `/eco stats [days]`, web panel |
| Money loss on death on chosen maps (to the killer, a banknote or the treasury) | `death-loss` | off | — |
| Bounties on players | `bounty` | off | `/bounty` |
| Daily reward with a streak bonus and permission multipliers | `daily` | on | `/daily` |
| Lottery with a pot per map | `lottery` | off | `/lottery` |
| Coin flip between two players | `coinflip` | off | `/coinflip` |
| Selling items to the server, prices per map in `prices.yml`, daily limit | `sell` | off | `/sell`, `/worth` |
| Donation-currency shop from `shop.yml` | `donation-shop` | off | `/donateshop` |
| Recurring payments: claim rent by claimed blocks, VIP fee | `subscriptions` | off | `/subscriptions` |
| Physical coins with an anti-dupe ledger | `coins` | off | `/coins` |
| Clan or town bank (any clan plugin through PlaceholderAPI) | `clans` | off | `/clanbank` |
| Discord bot commands through DiscordSRV | `discord-bot` | off | `!balance`, `!top` |
| ActionBar and sound on income | `notifications` | on | — |
| Daily transfer limit per currency | `pay-limit` | off | — |

Also new: personal banknotes `/withdraw <amount> [currency] <player>` (`banknotes.personal`), map names per language in `group-names` (`survival_group: {en: Survival, ru: Выживание}`), `network.run-global-tasks` (in a network only one server runs taxes, lottery and deposits), `/ibe open <player> <menu>` for NPCs and holograms (Citizens, FancyNpcs, DecentHolograms: run it as a console command), and `#id` at the start of every history line for `/eco undo`.

**Not to be confused:** a **banknote** (`/withdraw`, since 1.0, on) is a paper item with a fixed amount, cashed in once with a right click; **coin flip** (`/coinflip`, off) is not an item but a 50/50 bet between two players; **physical coins** (`/coins`, off) are money as stackable gold items (1, 10, 100). Personal banknotes are on by default (`banknotes.personal: true`).

## Commands

### Players

| Command | Aliases | What it does | Permission |
|---|---|---|---|
| `/balance [player] [currency]` | `bal`, `money` | Balance on the current map; with a currency, on every map | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <player> <amount> [currency]` | | Transfer. Large amounts ask for confirmation | `ibeconomy.pay` |
| `/pay * <amount>` | | Pay every online player | `ibeconomy.pay.all` |
| `/baltop [currency] [map] [page] [text]` | `balancetop`, `moneytop` | Richest players (menu or chat). Any order: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — in chat instead of the menu | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Accept or refuse transfers | `ibeconomy.paytoggle` |
| `/withdraw <amount> [currency]` | `banknote` | Write a banknote | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <amount\|all>\|upgrade\|info]` | | Bank; without arguments opens the menu | `ibeconomy.bank` |
| `/exchange <from> <to> <amount>` | `convert` | Exchange currencies | `ibeconomy.exchange` |
| `/payrequest <player> <amount> [currency]` | `requestmoney` | Ask a player to pay (clickable Pay / Decline) | `ibeconomy.payrequest` |
| `/history [currency] [page]` | `transactions` | Own operation history in a menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Shared accounts: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Command of an extra currency (set in its file) | `ibeconomy.balance` |
| `/withdraw <amount> [currency] <player>` | | Personal banknote: only that player can cash it | `ibeconomy.banknote.personal` |
| `/loan [take <amount>\|repay [amount\|all]]` | `credit` | Loan | `ibeconomy.loan` |
| `/termdeposit [open <plan> <amount>\|close <id>]` | `term` | Term deposits | `ibeconomy.termdeposit` |
| `/daily` | `reward` | Daily reward | `ibeconomy.daily` |
| `/lottery [buy [count]]` | `lotto` | Lottery | `ibeconomy.lottery` |
| `/bounty [list\|set <player> <amount>\|<player>]` | `hunt` | Bounties | `ibeconomy.bounty` |
| `/coinflip <player> <amount>` · `accept\|deny <player>` | `cf` | Coin flip | `ibeconomy.coinflip` |
| `/sell [hand\|all\|<item>]` · `/worth [item]` | | Sell items to the server, see prices | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop` | `dshop` | Donation shop | `ibeconomy.shop` |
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

### Admins

| Command | What it does |
|---|---|
| `/eco give\|take\|set <player> <amount> [currency] [map]` | Change a balance. Add `order:<id>` for donation stores: the same order is never delivered twice |
| `/eco reset <player> [currency] [map]` | Reset a player to the starting balance |
| `/eco history <player> [page] [currency]` | Operation history |
| `/rubies give\|take\|set <player> <amount>` | The same for an extra currency |
| `/ibeconomy reload` | Reload config, currencies and texts |
| `/ibeconomy info` · `currencies` · `groups` | Status, currency list, map list |
| `/ibeconomy reset <currency> <map\|all> <amount> [--force]` | Wipe a currency on a map. Protected currencies need `--force` |
| `/ibeconomy startbalance <currency> <map> <amount\|default>` | Starting balance for new players on a map |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Import balances (CMI, XConomy and TNE from their SQLite database) |
| `/ibeconomy hide\|unhide <player>` | Hide a player from the top |
| `/ibeconomy menu` | Admin menu: players → balances, click to give or take; ← Back returns to the player list |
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
| `/privat` · `info` · `add\|remove <player>` · `list` · `view` · `menu` · `toggle` | Block privates |
| `/privat repair` · `upgrade` · `shield <hours>` · `hide` · `effects` · `shop` · `sethome` | Private: repair, shield, hidden private, effects, shop |
| `/phome [n]` · `/privat home [n]` | Teleport to your private |
| `/privat give <player> <type> [amount]` · `delete` · `list <player>` | Admin: privates |
| `/lottery draw` | Draw the lottery now |
| `/loan info <player>` · `forgive <player>` | See or forgive a player's loan |
| `/ibeconomy open <player> <top\|history\|bank\|shop\|command...>` | Open a menu for a player (NPC, hologram, button) |
| `/ibholo create [name] top\|week\|day [currency] [map]` · `move` · `delete` · `list` · `refresh` | Top holograms of any map (also `/ibe holo`); `/ibholo set <name> map\|currency\|type\|size <value>` changes an existing one |
| `ibtopup <player> <amount> [payment-id]` | Donation top-up from the console or a website; the same payment id is never delivered twice |
| `/ibeconomy reset ...` (1.2.0) | Before the wipe: a backup of all balances and the map's top saved as a season |
| `/realty add <region> sale <price> [currency] [world]` · `add <region> rent <price> <days> ...` · `remove\|free <region>` | Put WorldGuard regions on the market, take them off, evict |
| `/ibmine wand\|pos1\|pos2\|create <name> [ore...\|copy]\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Refilling mines |
| `/goal create <id> <amount> [name]` · `addcmd <id> <command>` · `clearcmd` · `delete` · `reset <goal>` | Start a server goal from the game (goals.yml), add commands, delete, start again |

`/ibeconomy` can also be written as `/ibe` or `/ibeco`. Every admin action is written to `admin-actions.log`.

<p align="center"><img src="docs/images/screenshots/38-baltop-text.png" alt="/baltop anarchy text — the top of one map in chat" width="640"><br><sub>/baltop anarchy text — the top of one map in chat</sub></p>

## Permissions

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
| `ibeconomy.update.notify` | op | Told on join about a new IB Economy version |
| `ibeconomy.topup` | nobody | `ibtopup` from a player (only with `donations.console-only: false`); the console never needs it |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | everyone | 1.2.0 player commands and earnings |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | everyone | `/toprewards` (1.2.1) |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | everyone | privates, `/phome` |
| `ibeconomy.privat.admin` | op | give, delete, open and break any private |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | nobody | more privates: `privat.limit.5` — 5 per map |
| Any permission from `playtime-rewards.rewards.<name>.permission` (example `ibeconomy.reward.vip`) | nobody | That playtime reward (the biggest one wins with `mode: best`) |
| `ibeconomy.earn.vip` | nobody | Bonus to mob and ore money (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | nobody | Not checked by alt protection |
| `ibeconomy.realty.unlimited` | nobody | No limit on owned regions |
| `ibeconomy.referral.late` | nobody | `/referral` after `claim-within-minutes` |

`ibeconomy.protection.alerts` (op) also gets alt alerts; `ibeconomy.tax.exempt` also frees from income tax.

All 1.1 admin permissions are included in `ibeconomy.admin`. LuckPerms examples: `/lp group default permission set ibeconomy.coinflip false` (turn a command off for players), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Regular players cannot change other players' balances: every command that does needs `ibeconomy.eco` or `ibeconomy.admin`.

**Hiding admins from the top.** Give a player or a group `ibeconomy.top.exempt` and they disappear from every top: `/baltop`, the top menu, the top placeholders and the web panel. Their money is not touched, and their own balance commands work as before. Example for LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Take the permission away (or set it to `false`) and the player is back in the top as soon as they join or open `/baltop`. Note: `*` includes this permission too, so an owner with `*` is hidden; to stay in the top, set it explicitly: `/lp group owner permission set ibeconomy.top.exempt false`.

## Placeholders (PlaceholderAPI)

| Placeholder | Value |
|---|---|
| `%ibeco_balance%` | Primary currency on the current map |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` |
| `%ibeco_balance_<currency>%` | Another currency, e.g. `%ibeco_balance_rubies%` |
| `%ibeco_balance_<currency>_<map>%` | Balance on a given map |
| `%ibeco_top_<currency>_<n>_name%` · `_value` · `_value_formatted` | Place `n` in the top |
| `%ibeco_top_<currency>_position%` | The player's place |
| `%ibeco_currency_<currency>_symbol%` · `_name` · `_plural` | Currency names |
| `%ibeco_group%` | Current map |
| `%ibeco_server_total_<currency>%` | All money of a currency on the server |
| `%ibeco_paytoggle%` | Whether transfers are accepted |
| `%ibeco_treasury%` · `%ibeco_treasury_<currency>[_<map>]%` | Treasury balance |
| `%ibeco_toprewards_<period>_left%` | Time until the top rewards payout (`week`, `month`) |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Privates: count, limit, raid right now |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | The private where the player stands |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Loan: debt, time left, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Term deposits: count and total |
| `%ibeco_bounty%` | Bounty on the player |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Daily reward |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Lottery |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Clan bank |
| `%ibeco_pay_left[_<currency>]%` | How much can still be sent today |
| `%ibeco_balances%` · `%ibeco_balances_<currency>%` | Money on every map in one line (without `join-message.hide-maps`) |
| `%ibeco_bank%` · `%ibeco_bank_<map>%` | Bank savings |
| `%ibeco_season_<map>%` · `%ibeco_hof_<map>_<place>_name%` · `_value` | Seasons: last number; the last season's top |
| `%ibeco_mine_<mine>_reset%` · `%ibeco_mine_<mine>_left%` | Mine: time to refill, % left |
| `%ibeco_earned_hour%` | Earned from mobs and ore this hour |
| `%ibeco_goal_<goal>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Server goal |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Invited, counted |
| `%ibeco_insurance%` · `%ibeco_insured%` | Insurance: time left, `true/false` |
| `%ibeco_debt%` · `%ibeco_lent%` | Owed to players, owed to you |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Own regions, free listings |

Money placeholders also accept `_formatted` and `_short` at the end.

## Configuration

**Every setting is explained in the [configuration guide](docs/CONFIG.md)** — section by section, with default values, for `config.yml`, the currency files, `prices.yml` and `shop.yml`.

A donation store gives the donation currency with a console command, for example `rubies give {name} 100` or `eco give {name} 100 rubies order:{id}`.

## Web panel

Set `web-panel.enabled: true` and restart. The token is created in `plugins/IBEconomy/web-token.txt`. Open `http://<server>:8765/`, enter the token. The panel only shows data; it cannot change balances. For access from the internet, put HTTPS in front of it (nginx, Cloudflare Tunnel) or keep `bind: 127.0.0.1` and use an SSH tunnel.

**Charts (1.1.2).** The Stats page shows charts for a day, a week, a month and half a year. The separate public top page for players is described in [What's new in 1.1.2](#whats-new-in-112).

## For developers

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

Events: `IBTransactionEvent` (cancellable, before a transfer) and `IBBalanceChangeEvent` (after any change).

## Building

```
gradle build
```

The jar appears in `build/libs/`. The version is set in one place: `version=` in `gradle.properties`. GitHub Actions builds every push; a tag `v1.0.0` publishes a release (the tag must match `gradle.properties`).

## License

Copyright © 2026 Igrobar. All rights reserved. IB Economy is free to use, but it is **not open source**. Full text: [LICENSE](LICENSE).

- **Allowed:** download the plugin from GitHub or SpigotMC and run it on any number of servers, including paid ones; change its config, language and currency files; write your own plugins that use its API, Vault or PlaceholderAPI.
- **Not allowed without the author's written permission:** changing the code, making forks or edited builds, re-uploading or sharing the plugin or its code anywhere, selling it or putting it into paid packs, removing the author's name.
- **Permission:** open an [issue](https://github.com/mdreval/IBEconomy/issues) or write to the author on SpigotMC.

The plugin comes without any warranty.
