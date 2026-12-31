**English** · [Русский](NETWORK.ru.md) · [Українська](NETWORK.uk.md) · [Deutsch](NETWORK.de.md) · [Español](NETWORK.es.md) · [Français](NETWORK.fr.md) · [Polski](NETWORK.pl.md) · [Português](NETWORK.pt.md) · [Türkçe](NETWORK.tr.md) · [中文](NETWORK.zh.md)

# Server network: the detailed guide

For version 1.5.2 and newer. You need it when your maps are on **different** servers (the hub on one, Anarchy on another, Survival on a third) and players move between them through BungeeCord, Velocity or Waterfall.

> **All maps on one server? You don't need any of this.** Keep `storage.type: sqlite` and `network.enabled: false`. No MySQL is needed, everything works from files as before.

**Contents:** [1. How it works](#how) · [2. What you need](#need) · [3. The MySQL database](#mysql) · [4. Moving old data](#move) · [5. config.yml on every server](#config) · [6. Files that must match](#files) · [7. Start and check](#check) · [8. The hub on its own server](#hub) · [9. What is shared and what isn't](#shared) · [Arenas and events (1.6.0)](#v160) · [10. Safety](#safety) · [Backup and restore (1.6.0)](#backup) · [11. Redis](#redis) · [12. Errors](#errors) · [13. Questions](#faq)

> [!TIP]
> **1.5.7.** Several identical hubs: everything placed in one appears in another with one click, on another server too — [step by step](GUIDE.md#editor-copy)

<a id="how"></a>
## 1. How it works

All servers connect to **one MySQL database** and keep money, lots, mail, orders and contracts there. Someone lists a lot on Anarchy, and half a second later it is seen in the hub and on Survival.

- **Nothing is installed on the proxy (Velocity, BungeeCord).** The plugin is only on the game servers.
- Every map keeps its own money: Anarchy dollars don't become Survival dollars.
- Items don't cross maps: what was bought at the Anarchy auction is given only on Anarchy.

<a id="need"></a>
## 2. What you need

1. **IB Economy 1.5.2 or newer on all servers, the same version everywhere.**
2. **One MySQL or MariaDB database** for the whole network, not one per server.
3. A proxy your players already use. It must forward real UUIDs (Velocity: `player-information-forwarding-mode`, BungeeCord: `ip_forward: true`), otherwise one player looks like different people to different servers.
4. A copy of the `plugins/IBEconomy` folder from every server, just in case.

<a id="mysql"></a>
## 3. The MySQL database: where to get it and how to create it

**Option A. Your servers are at a hosting company.** Open the hosting panel, the "Databases" or "MySQL" section, and press "Create". The panel shows five values: the address (host), the port (usually 3306), the database name, the user and the password. Write them down for step 5.

**Option B. Your own computer or VPS.**

1. Download MariaDB Server from the official site mariadb.org and install it. The installer asks you to choose a password for `root`: remember it.
2. Open "MySQL Client (MariaDB)" from the Start menu (on Linux: `sudo mariadb`) and enter the `root` password.
3. Paste these lines, replacing `YOUR_PASSWORD` with a long password of your own:

```sql
CREATE DATABASE ibeconomy CHARACTER SET utf8mb4;
CREATE USER 'ibeconomy'@'localhost' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'localhost';
FLUSH PRIVILEGES;
```

This makes a database `ibeconomy` and a user `ibeconomy` who can reach only that database. Don't use `root` in the plugin.

**You don't create any tables**: the plugin makes them on the first start.

**Servers on different machines?** Then use the address of the connecting machine instead of `localhost`. An example for a server with the internal address `10.0.0.5`:

```sql
CREATE USER 'ibeconomy'@'10.0.0.5' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'10.0.0.5';
FLUSH PRIVILEGES;
```

In that server's `config.yml` write the address of the database machine instead of `localhost`. Open port 3306 in the firewall only for the addresses of your servers, never for the whole internet.

<a id="move"></a>
## 4. Moving old data

A new network without any money yet? Skip this step.

You already have a server with players and money (the file `data.db`):

1. Stop the server and copy the folder `plugins/IBEconomy` to a safe place.
2. In this server's `config.yml` set `storage.type: mysql` and the database details (the `storage` section from step 5).
3. Start the server and type:

```text
/ibe import sqlite
/ibe confirm
```

4. Restart the server.

Everything moves: balances, history, deposits, loans, privates, quest progress. Either all of it moves or nothing does. The old file stays next to it as `data.db.moved-to-mysql`. If a player already has money in MySQL, the bigger balance stays.

Auction lots, mail, orders and contracts move by themselves on the first start with `network.enabled: true`. Their old files stay in `data/` with the ending `.moved-to-mysql`.

**Splitting one server into several?** Move the data first as described above, then spread the worlds over the servers. Don't rename maps in `world-groups`: money is stored by map name.

<a id="config"></a>
## 5. config.yml on every server

**The `storage` section is the same on all servers:**

```yaml
storage:
  type: mysql
  mysql:
    host: localhost
    port: 3306
    database: ibeconomy
    user: ibeconomy
    password: "YOUR_PASSWORD"
    parameters: "useSSL=false&characterEncoding=utf8"
    pool-size: 4
  table-prefix: "ibeco_"
```

**The `network` and `world-groups` sections differ.** A ready example for three servers.

The **hub** server:

```yaml
network:
  enabled: true
  server-name: "hub"
  sync: database
  poll-millis: 500
  run-global-tasks: true

world-groups:
  hub: [world]
  anarchy: []
  survival: []
```

The **Anarchy** server:

```yaml
network:
  enabled: true
  server-name: "anarchy"
  sync: database
  poll-millis: 500
  run-global-tasks: true

world-groups:
  hub: []
  anarchy: [world, world_nether, world_the_end]
  survival: []
```

The **Survival** server:

```yaml
network:
  enabled: true
  server-name: "survival"
  sync: database
  poll-millis: 500
  run-global-tasks: true

world-groups:
  hub: []
  anarchy: []
  survival: [world, world_nether, world_the_end]
```

The two main rules:

- **Every server has its own `server-name`.** Two equal names are a mistake, and the plugin says so in the console.
- **`world-groups` lists all maps of the network on every server, but worlds only where they really are.** `[]` means "this map exists, but on another server". That is why it doesn't matter that worlds on different servers are all called `world`.

Leave `run-global-tasks: true` everywhere. Taxes, the lottery and wipes are still done by one server only: the servers agree on it themselves, and if it stops, another one takes over. Use `false` only for a server that must never do this.

<a id="files"></a>
## 6. Files that must match

Set up one server, then copy to the others:

| Folder or file | Copy it? |
|---|---|
| `currencies/` | **Always.** The currencies must match |
| `lang/`, `group-names` in `config.yml` | Yes, so maps have the same names everywhere |
| `shops/prices.yml`, `shops/exchange-market.yml` | Yes, if the hub shows this map's market |
| `shops/shop.yml` | Yes, if the donation shop is opened in the hub too |
| `game/contracts.yml`, `shops/live-auction.yml` | Needed on the server of their map; the hub shows them without the files |
| `clans/clans.yml`, `game/ranks.yml`, `game/stickers.yml` | Yes: a player has the same clan, privileges and stickers in the whole network |
| `pvp/arenas.yml` | No: it holds the coordinates of arenas in the world of its own server |
| the rest of `pvp/`, the `events/` folder | You may, but then check "Where it works" on every server |
| `holograms/`, `cases/`, `game/mines/` | No: holograms, cases and mines stand in their own server's world |
| `data/`, `data.db` | **Never copy these** |
| `economy/`, `land/`, `interface/`, `shops/sell.yml` and the other section files ([list](CONFIG.md#config-files)) | Yes, the same rules on every server. `admin/web-panel.yml`: two servers on one machine need different ports |
| `config.yml` | You can, then fix `server-name` and `world-groups` |

<a id="check"></a>
## 7. Start and check

1. **Restart all servers** (`/ibe reload` is not enough for the network).
2. Type `/ibe network` on any server. All servers must be listed:

```text
/ibe network

Server network: 3 running (messages: database)
● hub (this server) — v1.6.0, players: 4, maps: hub
● anarchy — v1.6.0, players: 21, maps: anarchy
● survival — v1.6.0, players: 17, maps: survival
Shared jobs (taxes, lottery, wipe) are done by another server.
```

3. Type `/ibe doctor`: it checks names, versions, currencies and maps of all servers and tells you what to fix.
4. Try it by hand, it takes two minutes:
   - on Anarchy: `/eco give YourName 100`, go to the hub, and `/balance dollars` shows this money;
   - on Anarchy list a lot with `/ah sell 10`, open `/ah anarchy` in the hub: the lot is there;
   - buy it in the hub with a second player and go to Anarchy with them: the item waits in `/ibmail`.

<a id="hub"></a>
## 8. The hub on its own server

The hub doesn't need Anarchy's worlds. From the hub a player can:

- look at the auction, orders, market and contracts of any map: `/ah anarchy`, `/contracts anarchy`;
- buy and bid: the money is taken from that map's balance, the item goes to that map's mail;
- bid in the live auction (`/bid`) even when it runs on another server.

Items are handed in to contracts and orders only on the map itself. A prize waits until the player goes there and is then given automatically.

Holograms in the hub for maps on other servers are made as usual:

```text
/ibholo create ct contracts anarchy
/ibholo create la liveauction
/ibholo create ah auction anarchy
/ibholo create tops tops anarchy
```

<a id="shared"></a>
## 9. What is shared and what isn't

| Shared by the whole network | Separate on every server |
|---|---|
| Balances, treasury, history, tops | Settings and files |
| Auction, `/ibmail`, parcels, price history | Private blocks, house regions |
| Buy orders `/orders` | Sign and chest shops |
| Contracts and the live auction | Sell chests |
| Market prices, floating `/sell` and menu prices | Traders (NPCs) and their stock |
| Gifts, prizes, global boosters | Holograms, statues, cases, slot machines |
| Deposits, loans, lottery, goals, quests, achievements | Mines |
| Frozen players, messages to a player on another server | Inventories (the plugin doesn't touch them) |
| Clans, their bank, storage and tags | |
| Clan bases, tasks, boosters, wars, alliances, capture points (paid and counted once) | |
| Wins in arenas and duels, stickers (1.6.0) | Arenas, map events, the courier, traps (1.6.0) |

<a id="v160"></a>
### Arenas, duels and map events in a network (1.6.0)

All of this happens in a world, so it is set up on the server of its own map. Mark the map in "Where it works" in `/ibe editor` on that very server. Nothing has to be marked in the hub.

| Function | On which server to set it up | What the whole network shares |
|---|---|---|
| PvP arenas and duels | where the arena stands. Only a player on the same server can be called to a duel | wins, fighter tops, money |
| Airdrop, secret trader, contests, boss, death chest | where the worlds of the map are | rewards go to the balance of that map |
| Courier | where the worlds of the map are | how many parcels the player has taken today |
| Combat mode, battle items, the trap | on every server that needs them | newbie protection and the choice of `/pvp on` · `/pvp off` |
| Stickers | the same `game/stickers.yml` everywhere | bought packs and the worn sticker |

**One map on two servers (anarchy-1 and anarchy-2)?** Only one of them starts a scheduled event, the other waits. Each has its own arenas.

Place event holograms on the server of the map: the hub does not see what is going on on another server.

<a id="safety"></a>
## 10. Safety

- **One lot can't be bought twice.** A lot, a letter, a prize or a bid is taken from the database in one step, and only one server succeeds. The second buyer gets the money back at once.
- **The same money can't be spent twice**, even on two servers in the same second.
- **The database is down**: deals don't go through ("The network database doesn't answer"), money and items stay with the player. An item on its way to the mail waits in the file `data/network-outbox.txt` and arrives when the database is back. Don't delete that file.
- **A server crashed**: its lots and contracts are safe, another server finishes the live auction.
- Show the database password to nobody. Cut it out when you share `config.yml` or a screenshot.
- Back the database up, for example once a day:

```text
mysqldump -u ibeconomy -p ibeconomy > ibeconomy-backup.sql
```

- **Update the plugin on all servers together**: stop them all, replace the file, start.
- If you use a plugin that moves inventories between servers, set it up so that Anarchy items don't reach Survival. IB Economy doesn't watch other plugins' inventories.

<a id="backup"></a>
### Backup and restore in a network (1.6.0)

- **A dump of the database alone is enough.** It also holds a fresh copy of the files of every server: the `ibeco_files` table, without passwords. Every server has its own copy, its name starts with `server-name`. [In detail](GUIDE.md#mysql-files)
- **`/ibe backup`** saves the whole shared database and the files of the server where you typed it.

**Bring the whole network back from a full copy**

1. On the server that has the copy type `/ibe restore full-….zip` and `/ibe confirm`.
2. Stop **all** servers.
3. Start this server first and wait for the console line `Restore: the database was brought back`.
4. Start the others. The database is back for the whole network, the files — only on the first server.

**The plugin folder of one server is lost**

1. Install the plugin, fill in `storage`, `network` and `world-groups` in `config.yml`, start the server.
2. `/ibe restore mysql` lists the copies. Pick the one that starts with the name of this server: `/ibe restore mysql anarchy-1a2b3c`, then `/ibe confirm`.
3. Restart only this server, the others may keep running.

<a id="redis"></a>
## 11. Do you need Redis?

No. By default (`sync: database`) servers learn the news through the same database within half a second. Redis makes it instant and is useful for a big network that already has it:

```yaml
network:
  sync: redis
  redis:
    host: localhost
    port: 6379
    username: ""
    password: "YOUR_REDIS_PASSWORD"
    channel: "ibeconomy"
```

The setting must be the same on all servers. MySQL is still needed. If Redis doesn't answer at the start, the plugin switches to the database by itself and says so.

<a id="errors"></a>
## 12. Common errors

| What you see | Reason and fix |
|---|---|
| `/ibe network` shows only this server | Different databases. Compare `host`, `database` and `table-prefix`, restart both servers |
| `Access denied for user` | Wrong user or password, or the user was created for another address (step 3) |
| `Communications link failure`, `Connection refused` | The database isn't running, the address is wrong or a firewall closes the port |
| "TWO SERVERS HAVE THE SAME server-name" | Give the servers different names and restart |
| "network.enabled is true, but storage.type is not mysql" | Set `storage.type: mysql` on this server |
| `/ibe doctor`: a map is missing in world-groups | Add the line `map_name: []` |
| A player has different money on different servers | UUID forwarding is off on the proxy, or `currencies/` differ |
| Port 8156 or 8765 is in use | Two servers on one computer. Set a different `port` in `public-top` and `web-panel`, or turn them off on the extra servers |
| An arena, a crate or a boss does not appear | The map is marked on the wrong server. Mark it in "Where it works" where the worlds of this map are |
| Votes don't arrive | Votifier should send a vote to any one server of the network: the reward goes to where the player is |

<a id="faq"></a>
## 13. Questions

**The same map on two servers (anarchy-1 and anarchy-2)?** Yes: give the servers different `server-name`s and the map the same name. Money, the auction and contracts are shared.

**Can the database be on the same computer as the servers?** Yes, that is the simplest way: `host: localhost`.

**Is a weak machine enough?** Yes. The plugin writes to the database only when deals happen.

**How do I go back to one server?** Keep `storage.type: mysql` and `network.enabled: true` on that one server and everything goes on working. If you just turn `network` off, lots and mail stay in the database and aren't seen in the game.

**Can some servers stay separate?** Yes, just don't turn `network` on there and don't give them this database.
