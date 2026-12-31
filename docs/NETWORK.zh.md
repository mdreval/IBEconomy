[English](NETWORK.md) · [Русский](NETWORK.ru.md) · [Українська](NETWORK.uk.md) · [Deutsch](NETWORK.de.md) · [Español](NETWORK.es.md) · [Français](NETWORK.fr.md) · [Polski](NETWORK.pl.md) · [Português](NETWORK.pt.md) · [Türkçe](NETWORK.tr.md) · **中文**

# 服务器网络：详细指南

适用于 1.5.2 及更新版本。当你的地图位于**不同**的服务器上（大厅一台、无政府一台、生存一台），玩家通过 BungeeCord、Velocity 或 Waterfall 往来时，需要阅读本指南。

> **所有地图都在一台服务器上？那么这些都不需要。** 保持 `storage.type: sqlite` 和 `network.enabled: false` 即可。不需要 MySQL，一切照旧使用文件。

**目录：** [1. 工作原理](#how) · [2. 需要准备什么](#need) · [3. MySQL 数据库](#mysql) · [4. 迁移旧数据](#move) · [5. 每台服务器的 config.yml](#config) · [6. 需要一致的文件](#files) · [7. 启动与检查](#check) · [8. 独立的大厅服务器](#hub) · [9. 哪些共享，哪些不共享](#shared) · [竞技场与事件（1.6.0）](#v160) · [10. 安全](#safety) · [备份与恢复（1.6.0）](#backup) · [11. Redis](#redis) · [12. 常见错误](#errors) · [13. 问答](#faq)

> [!TIP]
> **1.5.7.** 多个一样的大厅：一个大厅里的所有东西，一键出现在另一个大厅，换服务器也行——[逐步说明](GUIDE.zh.md#editor-copy)

<a id="how"></a>
## 1. 工作原理

所有服务器连接**同一个 MySQL 数据库**，金钱、拍卖品、邮件、求购单、合同都存在那里。有人在无政府上架物品，半秒后大厅和生存就能看到。

- **代理端（Velocity、BungeeCord）不需要安装任何东西。** 插件只装在游戏服务器上。
- 每张地图的钱仍然独立：无政府的美元不会变成生存的美元。
- 物品不会跨地图：在无政府拍卖行买到的东西只在无政府发放。

<a id="need"></a>
## 2. 需要准备什么

1. **所有服务器都装 IB Economy 1.5.2 或更新版本，且版本相同。**
2. 整个网络共用**一个 MySQL 或 MariaDB 数据库**，不是每台服务器一个。
3. 玩家已在使用的代理端。它必须转发真实 UUID（Velocity：`player-information-forwarding-mode`，BungeeCord：`ip_forward: true`），否则同一个玩家在不同服务器上会变成不同的人。
4. 每台服务器的 `plugins/IBEconomy` 文件夹备份，以防万一。

<a id="mysql"></a>
## 3. MySQL 数据库：从哪里来，怎么创建

**方案 A：服务器在托管商处。** 打开托管面板，进入“数据库”（Databases、MySQL），点击“创建”。面板会显示五个值：地址（host）、端口（通常 3306）、数据库名、用户名、密码。记下来，第 5 步要用。

**方案 B：自己的电脑或 VPS。**

1. 从官方网站 mariadb.org 下载并安装 MariaDB Server。安装时会要求为 `root` 设置密码，请记住。
2. 在开始菜单打开“MySQL Client (MariaDB)”（Linux：`sudo mariadb`），输入 `root` 密码。
3. 粘贴以下几行，把 `YOUR_PASSWORD` 换成你自己的长密码：

```sql
CREATE DATABASE ibeconomy CHARACTER SET utf8mb4;
CREATE USER 'ibeconomy'@'localhost' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'localhost';
FLUSH PRIVILEGES;
```

这样就有了数据库 `ibeconomy` 和只能访问它的用户 `ibeconomy`。不要在插件里使用 `root`。

**不需要手动建表**：插件首次启动时会自动创建。

**服务器在不同的机器上？** 那么 `localhost` 要换成发起连接的机器地址。例如内网地址为 `10.0.0.5` 的服务器：

```sql
CREATE USER 'ibeconomy'@'10.0.0.5' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'10.0.0.5';
FLUSH PRIVILEGES;
```

并在该服务器的 `config.yml` 中把 `localhost` 换成数据库机器的地址。防火墙的 3306 端口只对你自己的服务器地址开放，绝不要对整个互联网开放。

<a id="move"></a>
## 4. 迁移旧数据

网络是全新的，还没有钱？跳过这一步。

已经有一台有玩家和钱的服务器（文件 `data.db`）：

1. 停止服务器，把 `plugins/IBEconomy` 文件夹复制到安全的地方。
2. 在该服务器的 `config.yml` 中设置 `storage.type: mysql` 并填写数据库信息（第 5 步的 `storage` 部分）。
3. 启动服务器并输入：

```text
/ibe import sqlite
/ibe confirm
```

4. 重启服务器。

所有内容都会迁移：余额、历史、存款、贷款、领地、任务进度。要么全部迁移，要么完全不迁移。旧文件会改名为 `data.db.moved-to-mysql` 保留在原处。如果玩家在 MySQL 中已经有钱，则保留较大的余额。

拍卖品、邮件、求购单和合同会在首次以 `network.enabled: true` 启动时自动迁移。旧文件保留在 `data/` 中，结尾为 `.moved-to-mysql`。

**要把一台服务器拆成几台？** 先按上面的方法迁移数据，再把世界分到各服务器。不要修改 `world-groups` 中的地图名：钱是按地图名保存的。

<a id="config"></a>
## 5. 每台服务器的 config.yml

**`storage` 部分在所有服务器上相同：**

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

**`network` 和 `world-groups` 部分各不相同。** 下面是三台服务器的现成示例。

**大厅**服务器：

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

**无政府**服务器：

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

**生存**服务器：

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

两条最重要的规则：

- **每台服务器都有自己的 `server-name`。** 两个相同的名字是错误，插件会在控制台提示。
- **每台服务器的 `world-groups` 都要列出网络中的全部地图，但世界只写在它真正所在的服务器上。** `[]` 表示“这张地图存在，但在另一台服务器上”。因此各服务器的世界都叫 `world` 也没关系。

所有服务器都保留 `run-global-tasks: true`。税收、彩票和清档仍然只由一台服务器执行：它们会自行协商，如果那台关机，另一台会接手。只有永远不该做这些事的服务器才需要 `false`。

<a id="files"></a>
## 6. 所有服务器需要一致的文件

先配置好一台，再复制到其他服务器：

| 文件夹或文件 | 要复制吗？ |
|---|---|
| `currencies/` | **必须。** 货币必须一致 |
| `lang/`、`config.yml` 中的 `group-names` | 是，让地图名称处处相同 |
| `shops/prices.yml`、`shops/exchange-market.yml` | 是，如果大厅要显示该地图的市场 |
| `shops/shop.yml` | 是，如果大厅也能打开捐赠商店 |
| `game/contracts.yml`、`shops/live-auction.yml` | 地图所在的服务器需要；大厅没有这些文件也能显示 |
| `clans/clans.yml`、`game/ranks.yml`、`game/stickers.yml` | 是：玩家的公会、特权和贴纸在整个网络中相同 |
| `pvp/arenas.yml` | 否：其中是竞技场在各自服务器世界里的坐标 |
| `pvp/` 中的其他文件、`events/` 文件夹 | 可以，但之后请在每台服务器检查“在哪里生效” |
| `holograms/`、`cases/`、`game/mines/` | 否：全息图、箱子和矿场位于各自服务器的世界里 |
| `data/`、`data.db` | **绝对不要复制** |
| `economy/`、`land/`、`interface/`、`shops/sell.yml` 以及其他部分文件（[列表](CONFIG.zh.md#config-files)） | 可以，所有服务器规则相同。`admin/web-panel.yml`：同一台机器上的两个服务器需要不同的端口 |
| `config.yml` | 可以，但之后要改 `server-name` 和 `world-groups` |

<a id="check"></a>
## 7. 启动与检查

1. **重启所有服务器**（对网络来说 `/ibe reload` 不够）。
2. 在任意服务器输入 `/ibe network`，应当看到所有服务器：

```text
/ibe network

Server network: 3 running (messages: database)
● hub (this server) — v1.6.0, players: 4, maps: hub
● anarchy — v1.6.0, players: 21, maps: anarchy
● survival — v1.6.0, players: 17, maps: survival
Shared jobs (taxes, lottery, wipe) are done by another server.
```

3. 输入 `/ibe doctor`：它会检查所有服务器的名称、版本、货币和地图，并告诉你要改什么。
4. 手动试一下，只要两分钟：
   - 在无政府：`/eco give 你的名字 100`，去大厅，`/balance dollars` 会显示这笔钱；
   - 在无政府用 `/ah sell 10` 上架，在大厅打开 `/ah anarchy`：拍卖品就在那里；
   - 用第二个玩家在大厅买下它，再进入无政府：物品在 `/ibmail` 里等着。

<a id="hub"></a>
## 8. 独立的大厅服务器

大厅不需要无政府的世界。玩家在大厅可以：

- 查看任意地图的拍卖行、求购单、市场和合同：`/ah anarchy`、`/contracts anarchy`；
- 购买和出价：从那张地图的余额扣钱，物品进入那张地图的邮箱；
- 参加实时拍卖（`/bid`），即使拍卖在另一台服务器上进行。

合同和求购单的物品只能在地图本身提交。奖品会等玩家进入那张地图后自动发放。

在大厅为其他服务器上的地图放置全息图，方法和平时一样：

```text
/ibholo create ct contracts anarchy
/ibholo create la liveauction
/ibholo create ah auction anarchy
/ibholo create tops tops anarchy
```

<a id="shared"></a>
## 9. 哪些共享，哪些不共享

| 全网共享 | 每台服务器独立 |
|---|---|
| 余额、国库、历史、排行榜 | 设置和文件 |
| 拍卖行、邮件 `/ibmail`、包裹、价格历史 | 领地方块、房屋区域 |
| 求购单 `/orders` | 告示牌和箱子商店 |
| 合同和实时拍卖 | 出售箱 |
| 市场价格、`/sell` 和菜单的浮动价格 | 商人（NPC）及其库存 |
| 礼物、奖品、全局增益 | 全息图、雕像、抽奖箱、老虎机 |
| 存款、贷款、彩票、目标、任务、成就 | 矿场 |
| 冻结的玩家、发给其他服务器玩家的消息 | 背包（插件不会改动） |
| 公会及其金库、仓库和标签 | |
| 公会基地、任务、增益、战争、联盟、据点（只支付和计算一次） | |
| 竞技场和决斗胜场、贴纸（1.6.0） | 竞技场、地图事件、快递员、陷阱（1.6.0） |

<a id="v160"></a>
### 网络中的竞技场、决斗和地图事件（1.6.0）

这些都发生在某个世界里，所以要在对应地图的服务器上设置。请就在那台服务器的 `/ibe editor` 中，于“在哪里生效”勾选地图。大厅里无需勾选。

| 功能 | 在哪台服务器设置 | 整个网络共享什么 |
|---|---|---|
| PvP 竞技场和决斗 | 竞技场所在的服务器。只能向同一台服务器上的玩家发起决斗 | 胜场、战士排行榜、金钱 |
| 空投、神秘商人、比赛、首领、死亡宝箱 | 地图世界所在的服务器 | 奖励进入该地图的余额 |
| 快递员 | 地图世界所在的服务器 | 玩家今天接了多少包裹 |
| 战斗模式、战斗物品、陷阱 | 每台需要的服务器 | 新手保护和 `/pvp on` · `/pvp off` 的选择 |
| 贴纸 | 所有服务器用同一个 `game/stickers.yml` | 已购买的贴纸包和佩戴的贴纸 |

**一张地图在两台服务器上（anarchy-1 和 anarchy-2）？** 定时事件只由其中一台启动，另一台等待。竞技场各有各的。

事件全息图请放在地图所在的服务器：大厅看不到另一台服务器上正在发生什么。

<a id="safety"></a>
## 10. 安全

- **同一件拍卖品不会被买两次。** 拍卖品、信件、奖品和出价都通过一个动作从数据库取走，只有一台服务器能成功。第二个买家的钱会立即退回。
- **同一笔钱不会被花两次**，即使两台服务器在同一秒操作。
- **数据库没有响应**：交易不会进行（“网络数据库没有响应”），钱和物品留在玩家手里。正在寄往邮箱的物品会保存在 `data/network-outbox.txt`，数据库恢复后送达。不要删除这个文件。
- **某台服务器崩溃**：它的拍卖品和合同都完好，实时拍卖由另一台服务器结束。
- 不要把数据库密码给任何人看。分享 `config.yml` 或截图时请先删掉密码。
- 定期备份数据库，例如每天一次：

```text
mysqldump -u ibeconomy -p ibeconomy > ibeconomy-backup.sql
```

- **所有服务器同时更新插件**：全部停止，替换文件，再启动。
- 如果使用跨服同步背包的插件，请设置好，不要让无政府的物品进入生存。IB Economy 不会监管其他插件的背包。

<a id="backup"></a>
### 网络中的备份与恢复（1.6.0）

- **只备份数据库就够了。** 里面还有每台服务器文件的最新副本：`ibeco_files` 表，不含密码。每台服务器有自己的副本，名称以 `server-name` 开头。[详细说明](GUIDE.zh.md#mysql-files)
- **`/ibe backup`** 会保存整个共享数据库，以及您输入命令的那台服务器的文件。

**从完整备份恢复整个网络**

1. 在存有备份的服务器上输入 `/ibe restore full-….zip` 和 `/ibe confirm`。
2. 停止**所有**服务器。
3. 先启动这台服务器，等控制台出现 `Restore: the database was brought back`。
4. 再启动其他服务器。数据库已为整个网络恢复，文件只在第一台服务器上恢复。

**某台服务器的插件文件夹丢失**

1. 安装插件，在 `config.yml` 中填写 `storage`、`network` 和 `world-groups`，启动服务器。
2. `/ibe restore mysql` 会列出副本。选择以这台服务器名称开头的：`/ibe restore mysql anarchy-1a2b3c`，然后 `/ibe confirm`。
3. 只重启这台服务器，其他服务器可以继续运行。

<a id="redis"></a>
## 11. 需要 Redis 吗？

不需要。默认（`sync: database`）情况下，各服务器通过同一个数据库在半秒内得知变化。Redis 可以做到即时，适合已经有 Redis 的大型网络：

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

所有服务器上的设置必须相同。MySQL 仍然需要。如果启动时 Redis 没有响应，插件会自动改用数据库并给出提示。

<a id="errors"></a>
## 12. 常见错误

| 你看到的 | 原因和解决办法 |
|---|---|
| `/ibe network` 只显示本服务器 | 数据库不同。核对 `host`、`database` 和 `table-prefix`，重启两台服务器 |
| `Access denied for user` | 用户名或密码错误，或该用户是为另一个地址创建的（第 3 步） |
| `Communications link failure`、`Connection refused` | 数据库没有运行、地址错误或端口被防火墙关闭 |
| “两台服务器的 server-name 相同” | 给服务器取不同的名字并重启 |
| “network.enabled 为 true，但 storage.type 不是 mysql” | 在该服务器上设置 `storage.type: mysql` |
| `/ibe doctor`：world-groups 中缺少地图 | 添加一行 `地图名: []` |
| 玩家在不同服务器上的钱不同 | 代理端没有转发 UUID，或 `currencies/` 不一致 |
| 端口 8156 或 8765 被占用 | 一台电脑上有两台服务器。给 `public-top` 和 `web-panel` 设置不同的 `port`，或在多余的服务器上关闭它们 |
| 竞技场、箱子或首领没有出现 | 地图勾选在了错误的服务器上。请在该地图世界所在的服务器上，于“在哪里生效”勾选它 |
| 投票没有到账 | Votifier 只需把投票发给网络中任意一台服务器：奖励会到玩家所在的地方 |

<a id="faq"></a>
## 13. 问答

**同一张地图放在两台服务器上（anarchy-1 和 anarchy-2）？** 可以：`server-name` 不同，地图名相同。金钱、拍卖行和合同都共享。

**数据库可以和服务器放在同一台电脑上吗？** 可以，这是最简单的方式：`host: localhost`。

**配置低的机器够用吗？** 够。插件只在发生交易时写数据库。

**怎么回到一台服务器？** 在那台服务器上保留 `storage.type: mysql` 和 `network.enabled: true`，一切照常运行。如果只是关闭 `network`，拍卖品和邮件会留在数据库里，游戏中看不到。

**可以让部分服务器保持独立吗？** 可以，不要在那些服务器上开启 `network`，也不要填写这个数据库。
