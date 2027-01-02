<p align="center"><img src="images/banner.png" alt="IB Economy" width="760"></p>

<h1 align="center">IB Economy — 使用指南</h1>

<p align="center">
<a href="GUIDE.md">English</a> · <a href="GUIDE.ru.md">Русский</a> · <a href="GUIDE.uk.md">Українська</a> · <a href="GUIDE.de.md">Deutsch</a> · <a href="GUIDE.es.md">Español</a> · <a href="GUIDE.fr.md">Français</a> · <a href="GUIDE.pl.md">Polski</a> · <a href="GUIDE.pt.md">Português</a> · <a href="GUIDE.tr.md">Türkçe</a> · <b>中文</b>
</p>

<p align="center">
每个功能如何运作、如何设置，一步一步说明。<br>
每项设置及其默认值：<a href="CONFIG.zh.md"><b>配置指南</b></a> · 概览：<a href="README.zh.md"><b>README</b></a>
</p>

---

<a id="contents"></a>
## 目录

| | | |
|---|---|---|
| **1. [入门](#getting-started)** | **6. [方块领地](#block-privates)** | **11. [排行榜、全息图与界面](#tops-and-screens)** |
| [安装](#installation) · [设置在哪里](#settings-files) · [迁移](#moving-in) | **7. [区域商店](#region-shop)** | [排行榜](#top) · [全息图](#holograms) · [登录欢迎](#join-greeting) |
| [谁来保管金钱](#economy-provider) · [群组服](#network) | **8. [国库与税收](#treasury-and-taxes)** | [公开排行榜](#public-top) · [Bedrock](#bedrock) · [占位符](#placeholders) |
| **2. [货币与地图](#currencies-and-maps)** | [国库](#treasury) · [税收](#taxes) · [死亡损失](#death-loss) | **12. [保护与管理工具](#protection-and-admin)** |
| [货币](#currencies) · [地图](#maps) · [大厅和关闭的地图](#map-limits) · [兑换](#exchange) | **9. [游戏与社区](#games-and-community)** | [防小号](#alt-protection) · [撤销与统计](#undo-and-stats) |
| [跨地图转账](#map-transfer) · [赛季](#seasons) | [悬赏](#bounties) · [彩票](#lottery) · [目标](#server-goals) | [备份](#backups) · [更新检查](#update-check) |
| **3. [付款与交易](#paying-and-trading)** | **10. [商店与捐赠](#shops-and-donations)** | **13. [Discord 与网页面板](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [告示牌](#signs) · [共享账户](#shared-accounts) | [捐赠商店](#donation-shop) · [网站充值](#website-top-up) | **14. [语言、命令、API](#languages-and-api)** |
| **4. [银行与金钱工具](#bank-and-money-tools)** | [订阅](#subscriptions) | **15. [商人（NPC）](#traders)** |
| [银行](#bank) · [纸币](#banknotes) · [贷款](#loans) · [保险](#insurance) | | [商店](#trader-shop) · [村民交易窗口](#trader-merchant) · [职员](#trader-clerks) |
| **5. [赚钱](#earning-money)** | | **16. [箱子和图腾](#cases)** |
| [在线奖励](#playtime-reward) · [每日奖励](#daily-reward) · [怪物与矿石](#mobs-and-ore) | | [钥匙](#case-keys) · [奖品](#case-prizes) · [图腾](#totems) |
| [矿场](#mines) · [/sell](#sell) · [排行奖励](#top-rewards) | | **17. [赌场](#casino)** · [游戏](#casino-games) · [限制](#casino-limits) · [老虎机](#casino-slots) |
| **18. [拍卖行和邮箱](#auction)** · [邮箱和包裹](#mail) | **19. [任务](#quests)** · **20. [赛季通行证](#season-pass)** | **21. [经济活动](#economy-events)** |
| **22. [主菜单](#main-menu)** · **23. [自定义菜单（替代 DeluxeMenus）](#custom-menus)** | **24. [职业](#jobs)** · **25. [加成](#boosters)** | **26. [排行雕像](#top-statues)** · **27. [菜单物品](#menu-items)** · **28. [礼包：进入时、命令和点击领取](#join-kits)** |
| **29. [设置向导](#setup-wizard)** · **30. [游戏内编辑器](#editor)** | **31. [求购单](#orders)** · **32. [交易所与价格历史](#market)** | **33. [玩家商店：橱窗与搜索](#player-shops)** · **34. [自动出售箱与魔杖](#sell-chests)** |
| **35. [付费命令](#command-costs)** · **36. [投票奖励](#votes)** | **37. [自动平衡](#auto-balance)** | **38. [刷物品检测](#dupe-watch)** |
| **39. [成就](#achievements)** · **40. [收藏](#collections)** | **41. [服务器合同](#contracts)** · **42. [现场拍卖](#live-auction)** | **43. [我的统计](#my-stats)** · **44. [赞助商店送礼](#gifts)** |
| **45. [用鼠标编辑箱子](#case-editor)** · **46. [检查设置](#doctor)** | **47. [来自 ShopGUI+ 和 EconomyShopGUI 的商店](#shop-import)** · **48. [网站管理与 Discord 报告](#web-manage)** | **49. [定时重置金钱](#wipe-schedule)** · **50. [文件夹、全息图、占位符](#v151-files)** |
| **51. [所有命令、权限和占位符](#all-lists)** | **52. [赞助市场、击杀与时长榜、头顶文字](#v152)** | **53. [公会](#clan-system)** |
| **54. [所有全息图及其命令](#all-holograms)** | **55. [所有命令及示例](#command-examples)** · **56. [所有权限：谁拥有什么](#all-permissions)** | **57. [占位符和标签：写在哪里](#where-placeholders)** |
| **58. [1.5.4 新内容：商店、特权、伐木场、收购商、仓库](#v154)** | **59. [TAB、CMI 和 LuckPerms：该写在哪里](#tab-cmi-lp)** | **60. [1.5.4：全部命令、权限、占位符、动作和村民](#v154-lists)** |
| **61. [新手之路](#newbie-path)** | [用鼠标编辑菜单和第 9 格的时钟](#editor-menus) · [用窗口代替命令](#windows) · [用鼠标编辑捐赠商店和领地方块商店](#editor-shops) · [用鼠标编辑任务、职业、特权和奖励](#editor-rewards) | [多个一样的大厅：复制地图](#editor-copy) · [搜索设置](#editor-search) · [修改房子、矿场或锯木场的大小](#editor-resize) |
| **62. [在无政府地图之间转移物品](#item-transfer)** | [示例：4 张无政府地图，从头到尾](#item-transfer-example) · [插件的金斧：怎么拿](#golden-axe) | |
| **63. [1.6.0 新功能：从哪里开始](#v160)** | [先勾选地图](#work-maps) · [编辑器，第 2 页](#editor-page-2) · [新窗口的外观](#window-looks) | **73. [1.6.0：命令、权限、占位符、全息图和村民](#v160-lists)** |
| **64. [PvP 竞技场](#pvp-arena)** | [一分钟做一个竞技场](#arena-make) · [竞技场的所有按钮](#arena-settings) · [竞技场记分板和 TAB](#arena-board) · [排行榜、全息图和雕像](#arena-tops) | **65. [押注决斗](#duels)** · [三种决斗](#duel-modes) · [决斗装备](#duel-kits) |
| **66. [战斗模式](#combat-mode)** | [代替 DeluxeCombat](#replace-deluxecombat) | **72. [完整备份](#full-backup)** |
| **67. [事件：空投](#airdrop)** · **68. [事件：神秘商人](#secret-trader)** | **69. [事件：比赛](#contests)** · **70. [事件：Boss](#boss)** · [时间表：空投、商人、比赛和 Boss 都一样](#event-schedule) | **71. [快递](#courier)** |

> [!TIP]
> 每个功能都在 `config.yml` 中开关（`enabled: true/false`）。从 1.6.1 起，大型功能的设置放在各自的文件里：[什么在哪里](#settings-files)。修改数值后执行 `/ibe reload`。关闭的功能不会注册其命令。

---

<a id="getting-started"></a>
## 1. 入门

<a id="installation"></a>
### 安装

1. 将 `IBEconomy-<版本>.jar` 放入 `plugins/`。
2. 如果你的商店和职业插件使用 Vault（几乎都会），请安装 **Vault** 或 **VaultUnlocked**。
3. 启动服务器 —— 会生成 `plugins/IBEconomy/`，内含 `config.yml`、`currencies/` 和 `lang/`。
4. 在 `world-groups` 中设置地图，在 `language` 中设置语言，然后 `/ibe reload`。

> [!NOTE]
> 已经装了其他经济插件（CMI、EssentialsX、EasyEco）？请先阅读[谁来保管金钱](#economy-provider)。

<a id="settings-files"></a>
### 设置在哪里

从 1.6.1 起，`config.yml` 的长度约为原来的三分之一，只保留通用设置、小功能和开关。每个大型功能在文件夹里都有自己的文件：

| 文件夹 | 内容 |
|---|---|
| `economy/` | 银行、贷款、定期存款、国库与税收、地图间转账、付费命令、收入 |
| `shops/` | `/sell`、交易所、拍卖、捐赠市场、求购、告示牌、商人、价格与商品 |
| `game/` | 职业、任务、赛季通行证、每日奖励、加成、矿场、赌场、投票、礼包 |
| `land/` | 领地方块和房屋 |
| `interface/` | 菜单外观、`/ibmenu` 按钮、菜单物品 |
| `holograms/` | 全息图、排行榜、雕像、排行奖励 |
| `cases/` | 箱子 |
| `clans/` | 公会 |
| `admin/` | 网页面板、复制监控、定时清档、进服欢迎、命令名称 |

逐个文件的完整列表：[设置参考](CONFIG.zh.md#config-files)。插件文件夹里的 `FILES.txt` 也有同样的列表。

**示例：修改银行利息**

1. 打开 `plugins/IBEconomy/config.yml`，找到 `bank:`。它上方箭头后面写着路径：`→ economy/bank.yml`。
2. 就在那里用 `enabled: true` 或 `false` 开启或关闭银行。
3. 其余设置都在 `plugins/IBEconomy/economy/bank.yml`。修改数字并保存文件。
4. 执行 `/ibe reload`。

**完全不碰文件：** `/ibe editor` 可以用鼠标修改同样的设置，`/ibe search bank` 会找到设置并显示它在哪个文件里。

- **从旧版本更新？** 什么都不用做：首次启动时插件会自动把您的设置分到各个文件。您的所有数值都会保留。完整的旧文件保存在 `backups/config/`。
- **习惯把所有设置写在 `config.yml`？** 仍然可以：写在那里的设置优先，并会在下次修改或启动时移到自己的文件。
- **要退回 1.6.0？** 停止服务器，从 `backups/config/` 取出最新的 `config-v53-<日期>.yml`，替换 `config.yml`。1.6.0 不会读取新文件。

<a id="moving-in"></a>
### 从其他插件迁移

1. 把 IB Economy 和旧插件一起安装，并启动服务器。
2. 执行一条导入命令：

| 命令 | 余额来源 |
|---|---|
| `/ibe import cmi` · `xconomy` · `tne` | CMI、XConomy、TheNewEconomy —— 直接读取它们的 SQLite 数据库 |
| `/ibe import easyeco` | EasyEco 及其地图 |
| `/ibe import essentials` | EssentialsX 的 `userdata` |
| `/ibe import playerpoints rubies` | PlayerPoints 导入到 rubies 货币 |
| `/ibe import vault <插件>` | Vault 中注册的任何经济（包括旧插件把钱存在 MySQL 中的情况） |

3. 查看预览，并在 30 秒内用 `/ibe confirm` 确认。可以指定货币和地图：`/ibe import cmi dollars survival`。
4. 移除旧插件（或关闭它的经济功能），然后重启。

<a id="economy-provider"></a>
### 谁来保管金钱

一个设置 `economy-provider` 决定由谁保管**主**货币：

| 值 | 效果 |
|---|---|
| `ibeconomy` | 由 IB Economy 保管金钱，注册到 Vault，并接管 `/balance`、`/pay`、`/baltop`。**推荐。** |
| `CMI`、`Essentials`、`XConomy`... | 由该插件保管主货币。IB Economy 通过 Vault 使用它，不注册自己的 `/balance` 和 `/pay`，但仍提供额外货币、银行、纸币、奖励和占位符。 |
| `auto` | 找到其他经济插件就用它，否则用 IB Economy。 |

<a id="network"></a>
### 群组服（BungeeCord、Velocity）

单台服务器在这里什么都不需要。如果地图位于不同的服务器（大厅一台、无政府另一台），金钱、拍卖行、`/ibmail`、求购单、合同、实时拍卖、市场价格、礼物和奖品都可以通过一个 MySQL 数据库共享。玩家可在大厅查看任意地图的拍卖行和合同、购买和出价；物品会在它自己的地图上等待。

**[一步一步的详细网络指南](NETWORK.zh.md)**：从哪里获得 MySQL、每台服务器写什么（大厅、无政府和生存的现成示例）、如何迁移旧数据、如何检查以及各种错误的含义。

在游戏中检查：`/ibe network` 显示所有服务器，`/ibe doctor` 找出错误。 → [CONFIG](CONFIG.zh.md#basics)

---

<a id="currencies-and-maps"></a>
## 2. 货币与地图

<a id="currencies"></a>
### 货币

`currencies/` 中的每个文件就是一种货币；文件名就是它的 id（`dollars`、`rubies`）。复制一个文件即可添加货币 —— 捐赠货币、代币、宝石。

<details>
<summary><b>示例：currencies/rubies.yml</b></summary>

```yaml
name: "Ruby"
name-plural: "Rubies"
symbol: "R"
format: "{amount} {symbol}"
decimals: 0
per-world-group: false     # 全服一个余额
starting-balance: 0
max-balance: -1            # -1 = 无上限
pay: {enabled: true, tax-percent: 0, minimum: 1, cooldown-seconds: 5}
protected-from-wipes: true # 清档需要 --force
command: {name: rubies, aliases: [ruby]}
```
</details>

- 恰好一种货币设置 `primary: true` —— Vault、商店和职业插件使用它。
- `per-world-group: true` —— 每张地图有独立余额；`false` —— 全服一个余额。
- 管理员：`/rubies give|take|set <玩家> <数额>` —— 每种货币都可以有自己的命令。→ [所有货币设置](CONFIG.zh.md#currency-files)

<a id="maps"></a>
### 地图

世界被分组为地图。每张地图有自己的余额和名称：

```yaml
world-groups:
  survival_group: [survival, survival_nether, survival_the_end]
  anarchy_group: [anarchy, anarchy_nether, anarchy_the_end]
group-names:
  survival_group: "生存"
  anarchy_group:          # 每种语言一个名称
    en: "Anarchy"
    zh: "无政府"
```

- 玩家会在聊天、菜单、纸币和占位符中看到 `group-names`。随时可以修改。
- 未列出的世界属于 `default` 地图。
- 已有金钱时**不要重命名组 id**（`survival_group`）—— 金钱以该 id 存储。

> [!IMPORTANT]
> **金钱留在自己的地图上。** `/pay`、付款请求、银行和共享账户都在同一地图内工作，纸币只能在开出它的地图兑现。在无政府地图赚的钱不能在生存地图花。

<a id="several-anarchies"></a>
### 多个无政府地图：各自的钱或共用的钱

大型服务器会开无政府 1、2、3 来分散玩家。规则很简单：**`world-groups` 中的一行就是一张拥有自己金钱的地图。**左边是地图名称，括号里是它的世界。

**每个无政府各自的钱：每个单独一行**

```yaml
world-groups:
  anarchy1: [anarchy1, anarchy1_nether, anarchy1_the_end]
  anarchy2: [anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

**所有无政府共用的钱：所有世界写在一行**

```yaml
world-groups:
  anarchy: [anarchy1, anarchy1_nether, anarchy1_the_end, anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

| | 分开的行 | 一行 |
|---|---|---|
| 玩家的钱 | 各自独立 | 共用 |
| 公会金库、仓库和家 | 各自独立 | 共用 |
| 公会基地 | 每张一个 | 共用一个 |
| `clans/clans.yml` 中的突袭、战争和据点 | 按单词 `anarchy` 识别 `anarchy1`、`anarchy2` | 写 `anarchy` 即可 |

如果地图叫 `anarchy`、`anarchy2`、`anarchy3`（第一个没有数字），请自己写入 `clans/clans.yml`，因为完全相同的名称优先：

```yaml
base:
  raid-maps: [anarchy, anarchy2, anarchy3]
wars:
  maps: [anarchy, anarchy2, anarchy3]
points:
  maps: [anarchy, anarchy2, anarchy3]
```

然后 `/ibe reload`。请在玩家到来前决定：分开的地图上已赚的钱合并后不会相加，改名的地图会从空余额开始。公会没有单独的设置，它跟随 `world-groups`。`per-world-group: false` 的货币（红宝石）本来就是全服共用。

**把物品从一张无政府地图带到另一张（1.5.8）。** 玩家可以在村民处用红宝石转移： [转移物品](#item-transfer) · [示例：4 张无政府地图，从头到尾](#item-transfer-example).

<a id="map-limits"></a>
### 大厅和关闭的地图：什么在哪里生效

地图上哪些功能可用由两类设置决定。两者中地图都可以写成组（`survival_group`）、简称（`survival`）或世界名。

**1. `no-income-maps` —— 整个插件只有一项**（在 `config.yml` 开头，默认 `[hub]`）。在这些地图上无论如何都赚不到地图货币（美元）：`/sell` 和全部出售、出售告示牌、没有指定地图的商人、怪物和矿石、兑换成美元、贷款、兑现支票、美元促销码、银行和定期存款。红宝石等全局货币不受限制。

**2. `disabled-maps` —— 每个功能各自的部分里都有。** 决定功能本身在某张地图上是否打开：

| 功能 | 设置 | 默认值 | 在列表中的地图上 |
|---|---|---|---|
| 拍卖行 | `auction.disabled-maps` | `[hub]` | 拍卖行不打开，玩家在聊天中收到地图按钮；邮箱可打开，物品要到各自地图领取 |
| 任务 | `quests.disabled-maps` | `[hub]` | 任务不计数；`/quests` 显示地图按钮 |
| 赛季通行证 | `pass.disabled-maps` | `[hub]` | 没有自己的通行证；显示地图按钮（`mode: server` 时玩家选择钱发到哪张地图） |
| 赌场 | `casino.disabled-maps` | `[hub]` | 任何人都不能用这张地图的钱玩 |
| 箱子 | `cases.disabled-maps` | `[hub]` | 箱子对这张地图无效；带地图放置的箱子（`/ibcase create <id> <箱子> <地图>`）付到那张地图 |
| 捐赠商店 | `donation-shop.disabled-maps` | `[hub]` | 没有自己的商店：玩家先选择物品送达的地图 |
| 在线时长奖励 | `playtime-rewards.disabled-maps` | `[hub]` | 游戏时间不计 |
| 悬赏 | `bounty.disabled-maps` | `[hub]` | 不能发布悬赏 |
| 每日奖励 | `daily.disabled-maps` | `[]` | 可用：在大厅玩家用聊天按钮选择地图；列表中的地图不会出现在按钮里 |
| /sell | `sell.disabled-maps` | `[]` | 大厅的出售本来就被 `no-income-maps` 关闭 |
| 怪物和矿石 | `earnings.disabled-maps` | `[survival]` | 含义不同：这张地图上怪物和矿石永远不给钱（一张没有这种收入的普通地图） |
| 所得税 | `income-tax.disabled-maps` | `[]` | 不收所得税 |

**为什么有两项设置。** `no-income-maps` 是安全网：无论发生什么，大厅里都不会出现美元。`disabled-maps` 是为了方便，按功能分别设置，因为地图各不相同：生存服可以不给怪物钱但拍卖行照常开放；捐赠商店可以在大厅开放而赌场不开。

**如果你的大厅或等候区叫别的名字**（例如 `lobby`）：

1. `no-income-maps: [lobby]` —— 那里赚不到钱。
2. 在每个需要在那里关闭的功能中，把 `disabled-maps` 里的 `hub` 改成 `lobby`：`auction`、`quests`、`pass`、`casino`、`cases`、`donation-shop`、`playtime-rewards`、`bounty`。
3. `/ibe reload`。

> [!IMPORTANT]
> 如果只做第 1 步，拍卖行、任务、通行证和赌场在等候区仍会打开。那里没人能拿到钱，但玩家会看到在那里不计数的菜单和任务。

<a id="exchange"></a>
### 货币兑换

`/exchange rubies dollars 5` 按你设定的汇率，仅限允许的方向：

```yaml
exchange:
  fee-percent: 0
  rates:
    rubies-dollars: 100   # 1 红宝石 = 100 美元，仅此方向
```

不要允许按地图货币与全服货币之间双向兑换，否则金钱会借此在地图之间流动。

<p align="center"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="420"></a><br><sub>/exchange —— 汇率</sub></p>

<a id="map-transfer"></a>
### 跨地图转账

玩家可以通过允许的路线把**自己的**钱转到另一张地图。手续费进入国库。

| 命令 | 作用 |
|---|---|
| `/mapmoney` | 显示路线 |
| `/mapmoney survival 5000` | 从当前地图转到生存 |
| `/mapmoney anarchy virus 5000` | 从任意地图 |

```yaml
# plugins/IBEconomy/economy/map-transfer.yml
map-transfer:
  no-return: true     # 无政府 → 生存 之后，永远不能 生存 → 无政府
  once: false         # true = 每条路线只能用一次
  min: 100
  daily-limit: 0
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" = 任意地图
```

没有路线就不能转账。→ [设置](CONFIG.zh.md#seasons-maps-realty)

<a id="seasons"></a>
### 赛季与名人堂

清档地图只需一条命令：`/ibe reset dollars anarchy 0`（或用 `all` 清所有地图）。清档前插件会：

- 把**所有**余额备份到 `backups/`（`/ibe restore <文件>` 可恢复）；
- 把该地图的排行榜保存为赛季 —— 第 1、2、3... 赛季。

旧排行榜：`/halloffame anarchy`、`/halloffame anarchy 2`、`/baltop anarchy season 1`。计分板上：`%ibeco_hof_anarchy_1_name%`、`%ibeco_hof_anarchy_1_value_formatted%`。

---

<a id="paying-and-trading"></a>
## 3. 付款与交易

<a id="pay"></a>
### /pay、付款请求与头像菜单

- `/pay <玩家> <数额> [货币]`；`/pay * <数额>` —— 发给所有在线玩家。
- 达到 `pay.confirm-above`（10 000）的数额需要在确认菜单中点击。
- **不带参数**的 `/pay` 打开在线玩家头像 → 数额按钮或“其他数额” → 确认。有一个按钮可切换货币。
- `/payrequest <玩家> <数额>` —— 带 **付款 / 拒绝** 按钮的收款请求。`/paytoggle` —— 拒收转账。
- 登录时，玩家会看到离线期间收到了多少钱。
- 每种货币的每日 `/pay` 上限：`pay-limit`（默认开启）。

<p align="center">
<a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="380"></a>
<a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="380"></a><br>
<sub>大额转账确认 · /history</sub>
</p>

<a id="trade"></a>
### 安全的 /trade

1. `/trade <玩家>` 发送带 **[接受] / [拒绝]** 按钮的请求（60 秒）。
2. 在共享窗口中每人各有一半：点击背包中的物品放入，点击自己那半边取回。金钱 —— 用 `+数额` 按钮或自定义数额。
3. 红/绿羊毛是你的确认；任何改动都会重置双方确认。
4. 只有**双方**都确认才会交换。关闭窗口、下线或服务器停止都会把各自的东西退回。

交换时会再次检查金钱；与 `/pay` 相同的保护同样适用。`trade.max-distance: 32`（`0` —— 同一地图任意位置）。

`trade.same-map: true` —— 双方必须在同一地图。若一方前往其他地图，交易取消，物品在原地图归还。

<p align="center"><a href="images/gallery/1.1.2-trade.png"><img src="images/gallery/1.1.2-trade.png" width="620"></a><br><sub>带按钮的请求，窗口两半，双方确认</sub></p>

<a id="signs"></a>
### 商店告示牌

写法与 EssentialsX 相同：

```text
[Buy]      [Sell]     [Trade]        [SellAll]   <- 第 1 行
1          16         4                          <- 数量
diamond    wheat      hand                       <- 物品 id，或 hand = 手中物品
100        5          B 100 : S 60               <- 价格
```

| 告示牌 | 谁来创建 | 作用 |
|---|---|---|
| `[Buy]` / `[Sell]` | 管理员（`ibeconomy.sign.create.buy` / `.sell`） | 向服务器购买 / 卖给服务器，无需箱子 |
| `[Trade]` | 玩家 | 箱子或木桶上的商店：右键买，左键卖；店主收钱或付钱 |
| `[SellAll]` | 管理员（`ibeconomy.sign.create.sellall`） | 按 `shops/prices.yml` 价格卖掉整个背包；第 2 行为空 = 全部，或指定一种物品。即使 `/sell` 关闭也能用 |

- 价格后可以跟货币：`100 rubies`。
- 店主点击即可查看库存，**Shift + 左键** 拆除告示牌。
- 告示牌已涂蜡；其他人无法打开、破坏、炸毁商店箱子，也无法用漏斗抽空。

<p align="center"><a href="images/gallery/1.1.2-signs.png"><img src="images/gallery/1.1.2-signs.png" width="620"></a><br><sub>服务器 [Buy] 告示牌 · 箱子上的玩家 [Trade] 商店</sub></p>

<a id="shared-accounts"></a>
### 共享账户与公会银行

- `/account create <名称>`、`add <玩家>`、`deposit`、`withdraw` —— 公会、城镇或队伍的账户，有所有者和成员（每个所有者最多 `shared-accounts.max-per-player` 个）。
- `/clanbank` —— 通过 PlaceholderAPI 支持**任何**公会插件的公会或城镇银行。SimpleClans：`%simpleclans_clan_tag%` / `%simpleclans_is_leader%`；Towny：`%townyadvanced_town%` / `%townyadvanced_is_mayor%`。只有首领可以取款；可选的定期公会税。

<p align="center"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="420"></a><br><sub>/account —— 共享账户</sub></p>

---

<a id="bank-and-money-tools"></a>
## 4. 银行与金钱工具

<a id="windows"></a>
### 用窗口代替命令（1.5.7）

以前部分命令只在聊天中回复：“现在请输入某某命令”。现在不带参数的命令会打开窗口，一切点击选择。命令本身仍然保留：喜欢输入的人照旧输入。

| 命令 | 窗口里有什么 | 聊天中的写法 |
|---|---|---|
| `/termdeposit` | 期限和自己的存款、金额、提前取出 | `/termdeposit open week 5000` · `/termdeposit list` |
| `/exchange` | 选择货币和金额，能看到会得到多少 | `/exchange rubies dollars 5` |
| `/loan` | 借款、还款 | `/loan take 1000` · `/loan repay all` |
| `/lend` | 借钱给玩家、接受、归还 | `/lend Steve 1000 10 7` · `/lend repay` |
| `/lottery` | 奖金，购买 1、5 或 10 张票 | `/lottery buy 5` · `/lottery info` |
| `/insurance` | 每种天数的价格 | `/insurance buy 7` |
| `/account` | 账户、成员、存入、取出 | `/account create fam` · `/account deposit fam 100` |
| `/goal` | 出钱；管理员也在这里创建、清零和删除目标 | `/goal give goal1 500` · `/goal create arena 50000 Arena` |
| `/bounty` | 按钮“发布悬赏”：头像 → 金额 | `/bounty set Steve 500` |
| `/referral` | 选择谁邀请了你，查看奖励 | `/referral Steve` |
| `/mapmoney` | 从哪里、到哪里、到账多少 | `/mapmoney virus old 500` |
| `/halloffame` · `/toprewards` | 过去的赛季；奖励和剩余时间 | `/halloffame survival 2` |
| `/coins` · `/withdraw` | 把钱变成硬币或纸质支票，也可换回 | `/coins withdraw 500` · `/withdraw 500` |
| `/payrequest` · `/trade` | 点击头像选择玩家 | `/payrequest Steve 100` · `/trade Steve` |
| `/privat` | 自己的领地：回家、好友、购买方块 | `/privat add Steve` · `/privat help` |
| `/topkills` · `/toponline` | 带周期和地图的排行 | `/topkills week server` |
| `/treasury` · `/eco` | 管理员：从国库付款，玩家及其余额 | `/treasury give Steve 500` · `/eco give Steve 500` |
| `/promo` | 在聊天中询问兑换码 | `/promo NEWYEAR` |

<p align="center"><a href="images/gallery/1.5.7-windows.png"><img src="images/gallery/1.5.7-windows.png" alt="窗口：服务器目标、邀请好友、地图间转账、国库、我的领地" width="700"></a><br><sub>窗口：服务器目标、邀请好友、地图间转账、国库、我的领地</sub></p>

**如何选择金额。** 有现成的金额：最低、四分之一、一半和全部。需要别的：“自定金额”，在聊天中输入数字。`-` 取消。玩家不在线且不在列表中：“输入名字”。

- **地图**仍用聊天中的按钮选择，例如 `/daily` 和在大厅使用 `/exchange` 时：这样更快。
- **用于你自己菜单的按钮。** `/ibe editor` → “菜单” → 按钮 → “任意点击”：新增 `loan`、`lend`、`coins`、`banknote`、`payrequest`、`promo`、`trade` 和 `privats`（我的领地）。
- **领地好友**也可点击添加：`/privat` → 右键领地，或在领地菜单中点“成员”。
- **不需要窗口？** 在 `interface/menu.yml` 中设置 `menu.windows: false`，然后 `/ibe reload`：回复会重新出现在聊天中。

<a id="bank-or-deposit"></a>
### 银行还是定期存款？

| | 银行 `/bank` | 定期存款 `/termdeposit` |
|---|---|---|
| 用途 | 保管：死亡不丢失 | 赚更多 |
| 取回 | 随时 | 到期时；可以提前，但没有奖励 |
| 利息 | 少，每小时一次，需在线且未挂机 | 多，到期一次：一周 +3%，一个月 +15% |
| 能存多少 | 按银行等级：10,000 · 50,000 · 250,000 | 一周：最多 100,000，一个月：最多 500,000；同时三笔 |

银行窗口显示利率和下次利息。**银行满了就没有收益**：没有空间放利息，请升级或取出一些。右下角的时钟通往定期存款。

<a id="bank"></a>
### 带利息的银行

`/bank` —— 与钱包分开的储蓄。商店和 `/pay` 无法动用它。

- 每 `interest-interval-minutes` 分钟计息：储蓄 × `interest-percent`，但不超过 `max-interest`。
- 挂机玩家拿不到利息，所以挂机农场没用。按默认值，3 级每小时最多 400。
- `/bank upgrade` 购买下一级（更大容量、更高利息）。

```yaml
# plugins/IBEconomy/economy/bank.yml
bank:
  levels:
    1: {capacity: 10000, interest-percent: 0.2, max-interest: 20, upgrade-cost: 0}
    2: {capacity: 50000, interest-percent: 0.3, max-interest: 150, upgrade-cost: 5000}
    3: {capacity: 250000, interest-percent: 0.4, max-interest: 400, upgrade-cost: 25000}
```

<p align="center"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="420"></a><br><sub>/bank —— 银行菜单</sub></p>

<a id="banknotes"></a>
### 纸币与硬币

| | 纸币 `/withdraw` | 硬币 `/coins` |
|---|---|---|
| 是什么 | 固定面额的纸物品 | 可堆叠的金质物品形式的金钱 |
| 兑现 | 右键 | `/coins deposit [hand\|all]` 或右键 |
| 防刷 | 每张纸币只能用一次 | 服务器统计发出的硬币，绝不多收 |
| 默认 | 开启 | 关闭 |

- **记名纸币：**`/withdraw <数额> [货币] <玩家>` —— 只有该玩家能兑现。
- 两者都只能在创建它们的地图兑现。

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>定期存款：返还多少、何时返还 · 记名纸币</sub></p>

<a id="loans"></a>
### 贷款与存款

**服务器贷款** —— `/loan take <数额>`、`/loan repay [数额|all]`。欠款 = 数额 + `interest-percent`。逾期：一次罚款，`/pay` 和纸币被锁定，欠款自动从钱包扣除。银行等级越高，可贷越多；`from-treasury: true` 从国库放贷。

**定期存款** —— `/termdeposit open week 5000`：钱会锁定几天，到期连本带息返还。提前 `close <id>` —— 无利息。

**玩家间借贷** —— `/lend Steve 1000 10 7` 向 Steve 提供 1000，利率 10%，期限 7 天（他还 1100）。

1. Steve 在 2 分钟内通过 **[接受] / [拒绝]** 或 `/lend accept|deny` 回应。
2. `/lend` 列出双向的债务，并带 **[还款]** 按钮；`/lend repay <编号> [数额]` 可分期还款。
3. 到期后欠款自动扣除；在此之前借款人不能转出金钱。

<a id="insurance"></a>
### 保险

`/insurance buy 7` —— 投保期间死亡不损失金钱（见[死亡损失](#death-loss)），或按 `cover-percent` 减少损失。保费进入国库。

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance · 玩家间 /lend</sub></p>

→ [设置：贷款、存款、保险](CONFIG.zh.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. 赚钱

**大厅不产出美元。** `config.yml` 中的 `no-income-maps: [hub]` —— 这些地图上无法赚取按地图的货币：`/sell` 和全部出售、出售告示牌、没有指定地图的商人、怪物和矿石、兑换成美元、贷款、兑现支票、美元促销码、银行和定期存款。红宝石（全局货币）不受限制。`[]` —— 不限制。在大厅 `/exchange` 会在聊天中显示地图按钮（`exchange.credit-maps`）。 → [大厅和关闭的地图](#map-limits)

<a id="playtime-reward"></a>
### 在线奖励

每 `interval-minutes` 分钟的**活跃**游戏时间，玩家获得金钱。闲置超过 `afk-minutes` 不计入。

```yaml
# plugins/IBEconomy/game/playtime-rewards.yml
playtime-rewards:
  interval-minutes: 30
  disabled-maps: [hub]
  mode: best                 # best = 只发最大的奖励；all = 所有符合的都发
  rewards:
    default: {permission: "", amount: 50}
    vip: {permission: "ibeconomy.reward.vip", amount: 100, maps: [survival]}
```

每个奖励：权限（空 = 所有人）、货币、数额、控制台命令（`%player%`）和地图。

<a id="daily-reward"></a>
### 每日奖励

`/daily` —— 带连签奖励（每连续一天 +50，最多 7 天）和按权限倍率（`ibeconomy.daily.vip: 1.5`）的奖励。

- 对按地图货币，奖励发到玩家所在的地图。
- **在大厅**没地方花钱，所以 `/daily` 为每张地图显示一个按钮，由玩家选择。`/daily <地图>` 直接发到那里。
- `reward-maps` 限制地图；`choose-map: false` 则显示“此处不可用”。

**连签奖励（1.4.5）。** `daily.milestones`——在连签第 N 天额外发放的奖励：默认 7 天——1000，14 天——3000，30 天——50 红宝石并全服公告。每天可设：`amount`、`currency`（留空为 /daily 的货币）、`commands`（`%player%`、`%streak%`）、`broadcast: true`。断签超过 `reset-after-hours`——连签从 1 重新开始，奖励可再次获得。占位符 `%ibeco_daily_next_milestone%`——下一个奖励的天数。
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
<sub>在大厅 /daily 询问地图 · 彩票、每日奖励和 /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### 怪物与矿石收入

默认开启。击杀每种怪物、挖每种矿石都有钱，每分钟以一条历史记录结算；动作栏显示 `+数额`。

- **永不支付：**创造模式、刷怪笼/刷怪蛋/繁殖的怪物、傀儡、分裂的史莱姆、玩家放置的矿石、精准采集。
- 每 10 分钟 `chunk-kill-limit: 30` —— 刷怪塔和挂机刷取不再有收入。
- `hourly-cap: 2000`、`ores-only-in-mines`、支付的地图、VIP 加成（`ibeconomy.earn.vip`）。

<a id="mines"></a>
### 自动重置的矿场

一个会自动填满矿石的方块区域，例如在无政府大厅。仅限管理员（`ibeconomy.mine.admin`）。

**用鼠标更简单（1.5.6）：** `/ibe editor`，在受保护的大厅内也可以。[一步一步来](#editor-mines)

**1. 选择区域** —— 任选一种方式：

| 方式 | 做法 |
|---|---|
| `/ibmine wand` | 插件的[金斧](#golden-axe)：左键 —— 角 1，右键 —— 角 2 |
| WorldEdit `//wand` | 自动使用其选区 |
| `/ibmine pos1` / `pos2` | 你注视的方块 |

**2. 创建矿场**（`create` 后的第一个词是它的名称）：

```text
/ibmine create hub                      # mines.default-blocks 中的标准混合
/ibmine create iron iron_ore            # 只有铁矿
/ibmine create ores iron_ore gold_ore   # 各占一半
/ibmine create mix stone:70 iron_ore:30 # 自定义比例
/ibmine create rubies modid:ruby_ore    # 模组矿石也可以
/ibmine create hub copy                 # 复制模式 —— 手工建造的矿场
```

**3. 设置重置：**

```text
/ibmine interval hub 15        # 每 15 分钟（0 = 不定时）
/ibmine percent hub 70         # 或挖掉 70% 时
/ibmine set hub diamond_ore 10 / unset hub coal_ore
/ibmine reset hub | info hub | list | delete hub
```

> [!TIP]
> **复制模式** —— 手工建造矿场（任意方块，模组方块也行），选中后执行 `/ibmine create hub copy`。每次重置都会恢复同样的样子。改了设计？重新建造后 `/ibmine copy hub`。复制矿场中的空气仍是空气，不计为方块。

- 矿场创建后立刻填满；每次重置前，里面的玩家会被抬到上方。
- **自动拾取：**掉落物直接进入破坏方块的玩家背包 —— 旁边的人拿不走；放不下的掉在地上，只有他能捡。
- 占位符：`%ibeco_mine_hub_reset%`、`%ibeco_mine_hub_left%`。
- 在矿场旁放一个 `[SellAll]` [告示牌](#signs) —— 一键卖出矿石。

<p align="center">
<a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="380"></a>
<a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="380"></a><br>
<sub>混合矿场 · 单一方块矿场</sub>
</p>

→ [设置：收入与矿场](CONFIG.zh.md#earnings-and-mines)

<a id="sell"></a>
### /sell 与 /worth

`/sell hand|all|<物品>`、`/worth [物品]` —— 把物品卖给服务器。默认开启。

- 价格在 `shops/prices.yml` 中：通用价格，以及每张地图自己的价格（`0` —— 该地图不收购）。
- **1.4.8：所有 Minecraft 物品的价格。** `shops/prices.yml` 包含约 1200 种物品：木板、方块、食物、工具、家具。价格由原材料推算（原木 0.5、铁 4、金 5、钻石 50）：合成物品价值为原料的 90%，因此无法合成后高价卖出。农场容易产出的东西（石头、竹子、线、骨头、珍珠）只值很少的钱。命令方块、刷怪蛋、药水、附魔书和潜影盒不收购。更新时旧的 `shops/prices.yml` 会自动（仅一次）替换为这份列表；旧文件保存为 `prices.yml.before-1.4.8`。
- **磨损物品**（1.4.8，`sell.damaged-items`）：`scaled` —— 价格 × 剩余耐久，`full` —— 按新品价格，`none` —— 不收购。装有物品的潜影盒或收纳袋不收购。
- 有名称或附魔的物品不收购；`daily-limit` 限制每日收入。
- **浮动价格**（默认关闭）：每卖出 `step` 个物品，价格下降 `drop-percent`，不低于 `min-percent`；价格每小时回升。
- **每张地图有自己的浮动价格**（1.4.0，`floating.per-map: true`）：在无政府地图卖出的小麦只在无政府地图降价。[经济活动](#economy-events)可以提高 `/sell` 价格（`sell-multiplier`）。

<a id="referrals"></a>
### 推荐与兑换码

- **推荐：**新玩家在第一小时内输入 `/referral <邀请人>`。游玩 2 小时后，双方都获得奖励，并执行你的命令。同一 IP 的账号不能互相邀请。
- **兑换码**（默认开启，添加前没有兑换码）：`/promo START2027` —— 数额、使用次数、每人次数、有效期、权限、命令。→ [设置](CONFIG.zh.md#more-features)

<a id="top-rewards"></a>
### 周榜与月榜奖励

> [!TIP]
> **用鼠标更简单（1.5.7）：** `/ibe editor` → “任务、职业、奖励” → 排行奖励。[逐步说明](#editor-rewards)。

每 7 天，在某地图**赚得**最多的三名玩家获得 5000 / 3000 / 1000；每 30 天获得 15000 / 9000 / 3000。每张地图分别计算。

- **赚得** = 出售、怪物与矿石、每日奖励、奖励、彩票、悬赏、利息、推荐。玩家转账不计入，名次买不到。`by: balance` 则按期末余额排名。
- 奖金**来自国库** —— 不够时奖金减少。补充：`/treasury add 20000 dollars anarchy`。
- 更多名次：`rewards: [10000, 5000, 3000, 1000, 500]`；每日奖：`day: {days: 1, rewards: [500]}`；按名次执行的命令可发放头衔或物品。
- `/toprewards` —— 周期、奖金和剩余时间；`/toprewards payout week` 立即发放（管理员）。占位符 `%ibeco_toprewards_week_left%`。

<details>
<summary><b>示例：top-rewards</b></summary>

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
      commands:            # 每个名次一个列表：%player%、%place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. 方块领地

> 需要 **WorldGuard 7**。命令：`/privat`、`/phome`。

玩家放置领地方块 —— 周围就会生成一个 WorldGuard 区域，玩家为所有者（优先级 10）。`private-blocks.maps` 中的每张地图有自己的设置和世界；在其他地方，这个方块就是普通方块。

<p align="center"><a href="images/gallery/1.5.2-privates.png"><img src="images/gallery/1.5.2-privates.png" width="640"></a><br><sub>各种领地：所有者、大小、心形耐久、防突袭状态、编号</sub></p>

### 无政府与生存

| | 无政府 | 生存 |
|---|---|---|
| 大小 | 立方体：5×5×5 ... 71×71×71 | 整个世界高度 |
| 爆炸 | TNT 会炸毁内部方块（突袭） | 内部任何东西都不会损坏 |
| 耐久 | 心形，附近每次爆炸扣 1 | 无 —— 领地永久存在 |
| 突袭警报、护盾、隐藏领地 | 开启 | 关闭 |
| WorldGuard 标记 | `pvp: allow` | `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` |

每项附加功能（`shield`、`hide`、`effects`、耐久）都可按地图单独开关。

### 大小与高度

方块是中心。`size` 是宽和长：方块本身加上每侧 `(size − 1) / 2` 格。`height` 同样向上和向下延伸：

| 类型 | `size` | `height` | 向下 + 方块 + 向上 | 区域 |
|---|---|---|---|---|
| 铁 | 5 | 2 | 2 + 1 + 2 | 5×5×5 |
| 金 | 7 | 3 | 3 + 1 + 3 | 7×7×7 |
| 钻石 | 11 | 5 | 5 + 1 + 5 | 11×11×11 |
| 绿宝石 | 15 | 7 | 7 + 1 + 7 | 15×15×15 |
| 下界合金 | 71 | 35 | 35 + 1 + 35 | 71×71×71 |

**出售什么。** 在新服务器上（1.5.7），`/privat shop` 中铁 500、金 1500、钻石 5000、绿宝石 15000（该地图的货币）；合成的和挖到的也有效。**更新的服务器保留原来的价格**：这些方块价格为 0，在编辑器中显示为灰色，直到您设置价格——[用鼠标](#editor-shops)。下界合金（71×71）只能在 `/privat shop` 用 20 红宝石购买；合成的只是普通方块。地图开关：`/ibe editor` → 功能 → 领地：Anarchy / Survival。世界名称在 `worlds` 中。

`height: 0` —— 从基岩到天空（生存）。可以添加你自己的方块类型及其大小和价格。新的大小只对新领地生效。

### 放置与游玩

- **潜行** —— 放置普通方块。在自己的领地内，这个方块始终是普通方块（用于建筑）。`/privat toggle` —— 为自己关闭领地。
- 领地永远不会与其他领地或优先级 10+ 的区域重叠（给出生点和大厅设 10 或更高）。在优先级更低的区域里可以放。
- **点击方块** —— 打开领地菜单（Bedrock 上为表单）。
- 自己领地的**进入与离开提示** —— 在聊天或动作栏中。

### 耐久与突袭（无政府）

- 方块 `damage-radius`（4）格内来自 `damaged-by` 的爆炸扣 1。归零时方块消失（无掉落），区域被删除。
- 方块本身绝不会被爆炸、活塞、凋灵或末影人破坏。
- 一次命中会开始 2 分钟的**突袭**：所有者和成员收到标题、声音和带坐标的消息；突袭结束前不能移除、修复或开启护盾。
- `/privat repair` 和 `/privat upgrade` —— 需要花钱，进入国库。

### 护盾、隐藏领地、效果

| 命令 | 效果 |
|---|---|
| `/privat shield 6` | 防突袭护盾：6 小时内爆炸无效（付费，护盾之间有冷却） |
| `/privat hide` | 隐藏领地：只有成员能看到全息图和信息（花费红宝石） |
| `/privat holo off` · `on` | 隐藏或恢复方块上方的文字。`/privat holo` — 选择显示行的窗口（领主、大小、心数…） |
| `/privat effects` | 隐身、抗性（红宝石）、急迫、速度、再生、夜视（金钱）—— 在领地内持续 1 小时 |
| `/privat add\|remove <玩家>` | 成员 |
| `/phome [n]` · `/privat sethome` | 传送到自己的领地（原地不动 5 秒）。传送到领地方块旁边，在地下也会到同一个房间（1.5.7）。`/privat sethome` — 自己的传送点 |
| `/privat shop` | 购买领地方块，例如在无政府大厅；从大厅购买：先选择地图，方块在该地图的 `/ibmail` 中等待 |
| `/privat give <玩家> <类型>` | 管理员：发放领地方块 |

<p align="center"><a href="images/gallery/1.5.2-privat-menus.png"><img src="images/gallery/1.5.2-privat-menus.png" width="640"></a><br><sub>领地商店 · 领地菜单 · 标签行 · 对公会开放 · 防突袭</sub></p>

> **用鼠标更简单（1.5.7）：** `/ibe editor` → “菜单” → “领地方块商店”。[分步说明](#editor-shops)。

### 全息图行

每张地图的 `hologram.lines`：`type, owner, size, durability, shield, id`。耐久和护盾只在该地图启用时显示。没有 `lines` —— 自动生成。

<a id="privat-cleanup"></a>
### 清理不活跃玩家的领地（1.4.4）

地图很大，早已离开的玩家的领地占着地方。管理员不需要去找方块 —— 一条命令全部找到。

```text
/privat cleanup                 # 180+ 天（半年）未上线玩家的领地 —— 只显示列表
/privat cleanup 90              # 90+ 天未上线 —— 列表
/privat cleanup 365 survival    # 一年以上未上线，只限生存服 —— 列表
/privat cleanup 180 confirm     # 真正删除
```

- **先列表，再删除。** 不加 `confirm` 不会删除任何东西：可以看到找到多少领地、属于谁、在哪里（世界和坐标）以及房主多少天没上线。点击列表末尾的命令即可删除。
- **删除内容：** 领地方块、它的 WorldGuard 区域和记录 —— 即使在未加载的区块中。在线玩家和服务器从未见过的玩家永远不会被处理。
- **报告：** 每个被删除的领地都记录在 `plugins/IBEconomy/cleanup/privates.log`。
- **自动清理** —— 默认关闭。`private-blocks.cleanup.auto: true` —— 每天自动删除 `auto-days` 天（365 = 一年）未上线玩家的领地。
- 权限：`ibeconomy.privat.admin`。

```yaml
# plugins/IBEconomy/land/private-blocks.yml
private-blocks:
  cleanup:
    command-days: 180    # /privat cleanup 不写天数 = 180
    auto: false          # true —— 每天自动清理
    auto-days: 365       # 自动：一年未上线玩家的领地
```

→ [所有领地设置](CONFIG.zh.md#block-privates)

---

<a id="region-shop"></a>
## 7. 区域商店

> 需要 **WorldGuard 7**（用 WorldEdit 选区）。

**用鼠标更简单（1.5.6）：** 用[插件的金斧](#golden-axe)标记房屋，在编辑器中选择价格，无需 WorldGuard 命令。[一步一步来](#editor-realty)

用所在地图的金钱出售或出租现成区域（房屋）：

```text
//wand                                    （选中房屋）
/rg define house1
/realty add house1 sale 50000             # 永久出售
/realty add house2 rent 5000 7            # 出租：7 天 5000
/realty add house3 sale 300 rubies        # 其他货币
```

| 谁 | 命令 |
|---|---|
| 玩家 | `/realty` —— 菜单（绿色 —— 出售，黄色 —— 出租，黄绿色 —— 你的）；`/realty list`；`buy\|rent\|extend <区域>`；`my`、`info`、`tp`、`sell` |
| 管理员 | `/realty free <区域>` —— 收回；`/realty remove <区域>` —— 下架 |

- 买家成为 WorldGuard 中的唯一所有者；正常的 WG 保护生效。
- 租期自动结束；提前 `warn-hours` 小时发送提醒。出售和出租的钱进入国库。

<p align="center">
<a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="380"></a>
<a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="380"></a><br>
<sub>/realty 菜单 · /realty list 与 info</sub>
</p>


<a id="realty-cleanup"></a>
### 不活跃房主的房屋（1.4.4）

购买的房屋永久归房主所有。但如果房主半年或更久没有上线，管理员可以收回房屋并重新出售 —— 房主会拿回部分价格。

```text
/realty cleanup                 # 180+ 天未上线房主的已购房屋 —— 只显示列表
/realty cleanup 365             # 一年以上未上线 —— 列表
/realty cleanup 200 virus       # 200+ 天，只限 Virus —— 列表
/realty cleanup 180 confirm     # 真正收回
/realty cleanup 90              # 拒绝：至少 min-days（180）
```

- **不少于半年。** 少于 `min-days`（180）天的命令会被拒绝。
- **先列表，再收回。** 不加 `confirm` 只显示区域、房主、未上线天数和退款。
- **会发生什么：** 房屋按原价重新出售，房主不再是 WorldGuard 区域的所有者，**价格的 `refund-percent` %（默认 75）** 会存入他在房屋所在地图的余额。`refund-percent: 50`、`40`、`0` —— 任意数字。
- **租用的房屋不受影响** —— 租期到了自然结束。
- **报告：** `plugins/IBEconomy/cleanup/realty.log`。
- **自动清理** —— 默认关闭。`realty.cleanup.auto: true` —— 每天自动收回 `auto-days` 天（365 = 一年）未上线房主的房屋。
- 权限：`ibeconomy.realty.admin`。

```yaml
# plugins/IBEconomy/land/realty.yml
realty:
  cleanup:
    command-days: 180    # /realty cleanup 不写天数 = 180
    min-days: 180        # 不能更少
    refund-percent: 75   # 房主拿回价格的百分比（0 —— 不退）
    auto: false          # true —— 每天自动清理
    auto-days: 365       # 自动：一年未上线房主的房屋
```

---

<a id="treasury-and-taxes"></a>
## 8. 国库与税收

<a id="treasury"></a>
### 国库

税收、手续费和损失会汇入国库，而不是消失。可以从中支付奖金和贷款。

| 命令 | 作用 |
|---|---|
| `/treasury` | 各地图的国库金额 |
| `/treasury give <玩家> <数额>` | 发放奖金（管理员） |
| `/treasury take <数额>` | 取出金钱（管理员） |
| `/treasury add <数额> [货币] [地图]` | 存入金钱（管理员） |

`collect.<来源>: false` —— 这部分钱直接离开经济系统。→ [设置](CONFIG.zh.md#treasury-and-taxes)

<a id="taxes"></a>
### 税收

| 税种 | 如何运作 | 默认 |
|---|---|---|
| **所得税** | 选定收入的一定比例（怪物、矿石、出售...） | 关闭 |
| **财富税** | 超过门槛部分的一定比例（门槛 1 000 000、税率 0.5% → 余额 3 000 000 交 10 000） | 关闭 |
| **闲置税** | 60 天未上线者每天损失 5%，不低于 1000 | 关闭 |
| **转账税** | 按货币设置，`pay.tax-percent` | 0% |

免税：`ibeconomy.tax.exempt`。

<a id="death-loss"></a>
### 死亡损失金钱

默认关闭，仅在指定地图生效（无政府！）。玩家损失钱包的 `percent`：给**击杀者**、作为**纸币**掉在地上、进入**国库**，或直接消失。不损失：`ibeconomy.deathloss.exempt` 和已投保者。

---

<a id="games-and-community"></a>
## 9. 游戏与社区

<a id="bounties"></a>
### 悬赏

`/bounty set <玩家> <数额>` —— 击杀目标者获得悬赏金。手续费进入国库；7 天后未领取的悬赏退还给发布者。`/bounty list` —— 菜单。

<a id="lottery"></a>
### 彩票与抛硬币

- **彩票** —— `/lottery buy [数量]`，每 24 小时开奖一次，每张地图一个奖池，一部分进入国库。少于 2 名玩家 —— 奖池滚存。
- **抛硬币** —— 1.3.3 起移入[赌场](#casino)：下注面板、挑战，还有奖池、崩盘、轮盘等游戏。

<a id="server-goals"></a>
### 服务器目标

玩家一起出资：`/goal` 显示进度条，`/goal give fountain 500` 捐款。达成目标时，所有人收到消息并执行你的命令。

```text
/goal create fountain 100000 &b出生点喷泉
/goal addcmd fountain broadcast 喷泉建好了！谢谢大家！
/goal reset fountain | clearcmd fountain | delete fountain
```

---

<a id="shops-and-donations"></a>
## 10. 商店与捐赠

<a id="donation-shop"></a>
### 捐赠商店

> **用鼠标更简单（1.5.7）：** `/ibe editor` → “菜单” → “捐赠商店”。[分步说明](#editor-shops)。

`/donateshop` —— 来自 `shops/shop.yml` 的菜单。每件商品：槽位、图标、名称、描述（`%price%`）、价格、货币、控制台命令（`%player%`、`%uuid%`）、权限和 `once`（每位玩家限购一次）。 跟随玩家语言的文字：`{t:键}`——来自 `lang/*.yml` 的一行，`{key:<模板>}`——该箱子钥匙的名称。商店里的箱子钥匙是实体钥匙（`... 1 item`）。

**每张地图各有商店（1.3.4）。** `shops/shop.yml` 中的 `shops:` 为每张地图保存一个商店：`shops.default` —— 没有自己分区的所有地图的钥匙和礼包，标题显示地图名；需要单独的地图商店就添加 `shops.virus:` 等。扣款在商店所属地图。`/donateshop virus`、按钮 `shop:virus` 或 `/ibholo create shop virus` 可在任何地方打开 Virus 的商店；在大厅为其他地图购买的商品会等玩家进入该地图后发放（`delivery: map`，特权为 `delivery: now`）。`donation-shop.disabled-maps: [hub]` —— 那里不打开 `shops.default`。旧的 `shops/shop.yml`（只有 `items`）会在启动时自动转换：你的商品放入 `shops.default`，添加大厅商店，旧文件保存为 `shop-old.yml`。

**自定义商店、特权专属商品和折扣（1.3.5）。** 除地图商店外，`shops:` 还可以有任意名称的商店：带 `map: anarchy` 的 `shops.vip:` 是 Anarchy 上的第二个商店（没有 `map:` —— 玩家所在的地图）。用 `/donateshop vip`、按钮或 NPC `shop:vip`（`/ibtrader set <id> action shop:vip`，Citizens 中 `ibe open %player% shop:vip`）或全息图 `/ibholo create shop vip` 打开。Tab 只提示玩家能打开的商店。
- 商店的 `permission` / `permission-name` —— 谁能打开；其他人看到“此商店仅限 VIP”。
- 商品的 `permission` / `permission-name` —— 商品可见，描述中显示“🔒 仅限 Legend”，无法购买。商店上的 `hide-locked: true` 则会隐藏这些商品（默认关闭）。
- `owned-permission: "group.vip"` —— 已拥有该权限的玩家看到“✔ 你已拥有”，不会重复付款（大厅的特权已设置）。
- `once: true` —— 购买后商品显示“✔ 已购买”。
- 商店或商品上的 `discounts: {"group.vip": 5, "group.legend": 15}` —— 按玩家最大的折扣计算，原价划线。在大厅中这是升级到下一级特权的折扣。
新的 `shops/shop.yml` 附带示例：`vip`（仅限 VIP，内含仅限 Legend 的商品）、`legend`（一次性商品）、`mixed`（所有人可开，混合 VIP、Premium、Legend 商品，按特权折扣）。示例也会自动一次性加入已有的 `shops/shop.yml`（`vip` 和 `mixed` 在 `anarchy`，`legend` 在 `survival` —— 把 `map:` 改成你的地图或删除）；你自己的商店保持不变，删除的示例不会再出现。如果大厅商店出售标准特权，也会一次性加入下一级特权折扣和“你已拥有”；你的价格不变。

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>特权商店：每个特权都有自己的商品</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>全息图模板 shop-vip、shop-legend 和 shop-mixed</sub></p>

**4 步创建自己的商店（1.3.6）。**
1. 在 `shops/shop.yml` 的 `shops:` 下复制任意一个有名称的商店（例如 `mixed`），改成你的名字，例如 `prizes:`；设置 `map:`、`title: "&a奖品 · %map%"` 和你的商品。
2. `/ibe reload` —— 插件会自动在 `holograms/holograms-templates.yml` 中生成全息图模板 `shop-prizes`（标题取自商店，点击打开它）。颜色、图标和行像其他模板一样在那里修改。
3. 放置：`/ibholo create shop-prizes`。
4. 没有自己 `map:` 的商店会在玩家所在的地图打开。要在大厅为指定地图出售，请加上地图：`/ibholo create shop-prizes anarchy` — 全息图显示无政府地图，并以无政府地图的钱打开商店（购买的物品在无政府地图发放）。也可以用命令 `/donateshop prizes anarchy` 或按钮 `shop:prizes:anarchy`。
4. 或者用其他方式连接商店：按钮 `/ibholo create button shop:prizes`（显示“奖品”）、NPC `/ibtrader set <id> action shop:prizes`、Citizens 等 NPC 插件 —— 控制台命令 `ibe open %player% shop:prizes`，或命令 `/donateshop prizes`。
模板只生成一次：删除后不会再出现（列表在 `holograms/holograms-templates.yml` 末尾的 `shop-templates-made`；从中删除名字即可重新生成）。

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>捐赠商店 · 贷款</sub></p>

**促销（1.4.0）。** 在 `shops/shop.yml` 的商品上：

- `sale: {percent: 30, until: "2026-12-31 23:59"}` — 到该时间为止的促销（没有 `until` — 一直有效）；描述中显示“促销 -30%（剩余 …）”。
- `stock: 100` — 全服只有 100 件；描述中显示“剩余：37/100”，之后显示“已售罄”。

在商店上：`daily-deal: {percent: 20}` — 每天商店中的一件商品（所有人相同）成为 8 折的 **每日特惠**。

玩家获得以下中最大的折扣：等级折扣、促销、每日特惠、[经济活动](#economy-events)的 `shop-discount`。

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
### 网站充值

你的商店（Tebex、EasyDonate、自建网站）只出售捐赠货币；头衔和礼包在游戏内的 `/donateshop` 购买。设置控制台命令：

```text
ibtopup {player} {amount} {payment_id}
```

- 只有控制台或 RCON 可以执行；没有人拥有 `ibeconomy.topup`，OP 也没有。
- 同一付款 id **绝不会发放两次**。
- `bonus: {1000: 10, 5000: 20}` —— 1000 起 +10%，5000 起 +20%。
- 另一种写法：`eco give {name} 100 rubies order:{id}`。

<a id="subscriptions"></a>
### 定期付款

每 `every-days` 天，拥有 `permission`（留空 —— 所有人）的玩家支付 `amount` + `per-unit` × 占位符中的数字 —— 例如 **每个方块领地的税**（`%ibeco_privat_count%`，无需 PlaceholderAPI）或 VIP 会费。没有要付的（0 个领地）—— 不扣款也不提示。钱不够 —— 玩家会收到其语言的消息，执行 `on-fail` 命令（例如移除等级），并在 `retry-hours` 后重试。`name: "{t:sub-name-privat-tax}"` —— 使用 lang 中玩家语言的名称（“领地税”），也可以自己写。`/subscriptions` 显示将扣除什么。领地是永久购买的 —— 这是可选的税，默认关闭。

<details>
<summary><b>示例：方块领地税</b></summary>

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
玩家每个方块领地每周 50$；没有领地 —— 无需付款。
</details>

**1.4.3：从哪张地图扣款。** 在大厅（`no-income-maps`）里不扣款，也不显示“未支付”——等玩家进入地图后再扣。`maps: [survival]` —— 无论玩家在哪，总是从生存服的余额扣款。写两张地图（`maps: [survival, anarchy]`）时仍只扣一次：从玩家当前所在的地图扣，否则从第一张扣。不同地图上有不同领地、价格不同 —— 创建两笔付款，每笔各用一张地图：

<details>
<summary><b>示例：两张地图不同的税</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
subscriptions:
  enabled: true
  list:
    tax-survival:
      name: "领地税（生存）"
      amount: 100
      every-days: 7
      maps: [survival]
    tax-anarchy:
      name: "领地税（无政府）"
      amount: 50
      every-days: 7
      maps: [anarchy]
```
每 7 天分别从生存服余额扣 100$、从无政府服余额扣 50$，互不影响。
</details>

---

<a id="tops-and-screens"></a>
## 11. 排行榜、全息图与界面

<a id="top"></a>
### 排行榜

`/baltop [货币] [地图]` —— 带头像的菜单（或在聊天中用 `text`）。本周和今日最佳显示在[全息图](#holograms)上。

> [!TIP]
> **在排行榜中隐藏管理员：**给予 `ibeconomy.top.exempt` —— 他们会从 `/baltop`、占位符和网页面板中消失；他们的钱不受影响。`*` 包含此权限，所以拥有 `*` 的服主要显式设为 `false` 才能留在榜上。

<p align="center">
<a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="380"></a>
<a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="380"></a><br>
<sub>/baltop · /baltop anarchy text</sub>
</p>

<a id="holograms"></a>
### 全息图

内置（TextDisplay，无需全息图插件），数量不限，任何地图均可。站到想放的位置，选一个模板即可。

<a id="hologram-templates"></a>

➡ [所有全息图及其命令](#all-holograms)
**模板** — `/ibholo templates` 列出全部：

| 模板 | 显示内容 | 示例 |
|---|---|---|
| `top` · `week` · `day` | 首富榜 · 本周收入榜 · 今日收入榜 | `/ibholo create top` |
| `tops` | 每 8 秒在三个榜单间切换 | `/ibholo create tops anarchy` |
| `mine` | 剩余矿石进度条、重置倒计时 | `/ibholo create mine hub` |
| `goal` | 服务器目标：进度条、已筹集、剩余 | `/ibholo create goal fountain` |
| `lottery` | 奖池和开奖倒计时；点击 — 买彩票 | `/ibholo create lottery` |
| `casino` | 赌场前三名：不带地图 —— 所有地图，带地图 —— 该地图（`/ibholo create casino virus`）；点击 —— 赌场菜单 | `/ibholo create casino` |
| `coinflip` · `jackpot` · `crash` · `roulette` | 赌场游戏：下注、奖池、倍数、转动倒计时（[详情](#casino-holograms)） | `/ibholo create jackpot anarchy` |
| `shop` | 捐赠商店；带地图 —— 在任何地方（包括大厅）打开该地图的商店，点击 —— 打开 | `/ibholo create shop virus` |
| `shop-vip` · `shop-legend` · `shop-mixed` | `shops/shop.yml` 中的示例商店，各有颜色：金色 VIP、紫色 Legend、蓝色所有人的商店；点击 —— 打开该商店（`shop:vip` …） | `/ibholo create shop-vip` |
| `toprewards` | 周榜和月榜奖励、距发放时间 | `/ibholo create toprewards` |
| `halloffame` | 上赛季前 3 名 | `/ibholo create halloffame anarchy` |
| `bounties` | 最高的 5 个悬赏 | `/ibholo create bounties` |
| `treasury` · `economy` | 国库 · 总货币量、首富、今日收入 | `/ibholo create economy` |
| `exchange` · `realty` | 汇率 · 出售中的房屋 | `/ibholo create realty` |
| `event` | 倒计时，结束后显示“已开始！” | `/ibholo create event 2026-12-31 20:00 新年` |
| `info` | 自定义文字：规则、公告 | `/ibholo create rules info 规则` |
| `custom` | 自定义全息图：只有你的标题和行，颜色、动画、背景随意 | `/ibholo create old custom` |
| `world-survival` · `world-anarchy` | 传送门上方的现成标牌：绿色生存 · 红色无政府，文字支持所有语言 | `/ibholo create surv world-survival` |
| `world-hub` | **个人**大厅标牌：问候、总在线和各地图在线人数 | `/ibholo create hubinfo world-hub` |
| `market` | 5 种商品的交易所价格：买入、卖出、日变化；指定地图则在大厅也显示该地图价格；点击 — 交易所 | `/ibholo create prices market anarchy` |
| `orders` | 地图上最有价值的 5 个求购单及总数；点击 — 该地图的求购单，大厅也可 | `/ibholo create wanted orders anarchy` |
| `balance` · `daily` · `welcome` | **个人**：每人看到自己的余额、连签、名字 | `/ibholo create balance` |
| `button` | 打开菜单的按钮 | `/ibholo create button shop` |

所有按钮都使用这一个模板；文字来自动作（`casino:jackpot` → “Jackpot”，`shop:prizes` → 商店名称），图标自动选择（`icon: auto`）。修改 `holograms/holograms-templates.yml` 中的 `button` 会改变所有按钮；如果只想让某个按钮换风格，把 `button` 复制成新名字（`button-gold`，`needs: action`），然后用 `/ibholo create button-gold casino:jackpot` 放置。

示例 —— 金色按钮：把下面内容加到 `holograms/holograms-templates.yml` 的 `templates:` 中，`/ibe reload`，然后 `/ibholo create button-gold casino:jackpot`（或任何其他动作）。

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

**在任何全息图上使用自己的文字（1.3.6）。** 无需修改模板：
- `/ibholo text <名称> title <文字>` —— 替换第一行（支持颜色 `&6`、`&#FFD700` 和 `{anim:...}`），例如 `/ibholo text button-12 title &6&l传奇箱子 &7· Anarchy`；`/ibholo text <名称> title` 不带文字 —— 恢复模板的行。
- `/ibholo text <名称> add <文字>` —— 标题下方的一行；`set <n> <文字>`、`remove <n>`、`clear` —— 修改或删除。
为某张地图设置的箱子或游戏按钮会自动加上地图名：`case:legendary:anarchy` → “传奇箱子 · Anarchy”。

- 自定义名称放在最前：`/ibholo create spawn_top top dollars survival`。榜单可显示任意地图 —— 甚至在大厅显示无政府地图的榜单。
- 活动时间：`2026-12-31 20:00`、`20:00`（下一个）、`+2h30m`、`+1d`。
- 公告板文字：`/ibholo text rules add &f禁止破坏`，然后 `set 2 <文本>`、`remove 2`、`clear`、`title <文本>`。支持颜色和任意占位符。
- 修改单个：`/ibholo set <名称> map|currency|size|template|arg|time <值>`；还有 `move <名称>`、`delete <名称>`、`list`、`refresh`。名称被占用也没关系：新全息图会自动获得空闲名称（`top-3`），所以同样的全息图和按钮可以放在任意多处、任意地图。

<a id="hologram-look"></a>
**外观与动画**

每个模板都有渐变标题、分隔线、顶部旋转的物品、背景和尺寸。动画：`shimmer`（闪光扫过文字）、`gradient`、`wave`、`rainbow`、`pulse`、`blink`、`type`（打字机）、`scroll`；`tops` 翻页，倒计时每秒跳动，物品旋转（`spin`）、上下浮动（`bob`）或摇摆（`swing`）。

```text
/ibholo set mine-1 animation off            # 此全息图关闭动画
/ibholo set mine-1 scale 1.5                # 放大
/ibholo set mine-1 background #B0000000     # 或 none / default
/ibholo set mine-1 icon DIAMOND             # 或 none；  motion spin|bob|swing|none
/ibholo set mine-1 width 320                # 更宽的行
/ibholo set mine-1 box-width 300          # 固定 300 像素宽的背景：文字自动换行，背景不再跳动
/ibholo set mine-1 box-rows 6   ·   padding 12   ·   padding-top 1   ·   padding-bottom 1   # 固定行数高度和内边距
/ibholo set mine-1 icon-offset 0.3        # 图标更高（-0.3 为更低）
/ibholo set mine-1 scale default            # 恢复模板设置
```

**自定义全息图与背景（1.4.1）。** 无需 CMI 或 DecentHolograms：

```text
/ibholo create old custom                               # 一个放你自己文字的空全息图
/ibholo text old title {anim:shimmer,#FF9800,#FFE0B2,bold:OLD WORLD}
/ibholo text old add &fA small map for experiments      # 行数不限
/ibholo text old add &7Survival: &a%ibeco_online_survival%   # 生存地图上的玩家
/ibholo text old add &7Online: &a%ibeco_online%           # 总在线玩家
/ibholo set old background #A0202020                     # 颜色（#AARRGGBB）、none、default
/ibholo set old background-mode lines                    # block —— 一个背景，lines —— 每行一条，none —— 无背景
/ibholo set old line-spacing 0.2                         # 行间透明条（lines 模式）；0.1 — 紧贴
/ibholo set old hint off                                # 不显示“点击打开”一行，点击仍有效（1.5.6）
/ibholo set old two-sided on                            # 固定全息图双面可读 (1.5.6)
/ibholo set old padding-top 0.5                          # 可用小数：0.3、0.5、1.5（padding-bottom 同理）
```

`world-survival`、`world-anarchy` 和 `world-hub` 是传送门上方的现成标牌：动画标题、彩色背景、服务器语言的文字。`world-hub` 是个人的：按名字问候每个玩家，并显示总在线和各地图在线人数（`%ibeco_online_maps%`）。在 `holograms/holograms-templates.yml` 里用你自己的名字复制任何一个，就能为你的世界做一个。在 `lines` 模式下每行是一条独立的背景条；个人全息图始终只有一个背景。

**一次多行与固定全息图（1.4.2）。** `/ibholo text virus add &f探索一个新世界！\n&e火车 • 船 • 交通\n&a你的冒险从这里开始！` 一条命令添加三行（行之间用 `\n`）。一条命令设置多项：`/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`。聊天消息最多 256 个字符 —— 长列表请分成两条命令。默认全息图会转向每个玩家；`/ibholo set <名称> facing fixed` 将其固定为面向你所站的位置（站到它前面再输入命令），`facing north|south|east|west` 或角度数 —— 按方位，`facing vertical` —— 只左右转，`facing player` —— 恢复跟随。

**个人全息图与玩家自己的头颅（1.4.5）。** `/ibholo set <name> personal on` — 每个玩家看到自己语言的全息图（`{t:键}` 文本）和自己的 PlaceholderAPI 数值。`off` — 所有人共用一个，`default` — 按模板。设置 `icon PLAYER_HEAD` 后，每个人在上方看到**自己的头颅**。出生点欢迎牌示例：
```
/ibholo create hello custom
/ibholo set hello personal on icon PLAYER_HEAD icon-motion none facing fixed click command:kit start
/ibholo text hello title &a{t:hs-welcome} MyServer
/ibholo text hello add &6%player_name%
/ibholo text hello add &f{t:hs-deaths} = %statistic_deaths%
/ibholo text hello add &b{t:hs-kit-click}
```
`facing fixed` — 全息图固定不动，朝向你输入命令时所站的位置。现成文本在 `lang/<语言>.yml`： `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc` — 可修改或添加自己的键。

关闭全部动画：`holograms.animations: false`。文字、颜色、图标和自定义模板都在 `holograms/holograms-templates.yml` 中 —— 每行可使用 `{anim:…}`、`{bar:…}`、`{if:…}` 和 `%占位符%`；文件内有完整说明。

<a id="personal-holograms"></a>
**个人全息图**

`balance`、`daily`、`welcome` 以及任何设置了 `personal: true` 的模板，会向每位玩家显示他自己的数据：同一个全息图，每人看到自己的余额、连签和名字。任何玩家占位符都可用，包括其他插件的 PlaceholderAPI 占位符。

**1.4.5：任何全息图都可以设为个人全息图**——`/ibholo set <名称> personal on`（`off`——所有人看到同一个，`default`——按模板）。每个人都以自己的语言、自己的占位符看到它。配合 `icon PLAYER_HEAD`，每位玩家都会看到带自己皮肤的 **自己的头**。即使 `animation: false`，图标仍按 `icon-motion` 运动。出生点看板的 10 语言现成文本：`hs-welcome`、`hs-deaths`、`hs-kit-click`、`hs-kit-buy`、`hs-click`、`hs-play-friends`、`hs-back-spawn`、`hs-scoreboard`、`hs-auction`、`hs-auction-desc`。

<a id="hologram-buttons"></a>
**可点击全息图与按钮**

右键打开菜单：`top` 全息图打开排行榜，`lottery` — 买彩票，`daily` — 领取奖励。任意全息图：`/ibholo set <名称> click <动作>`；单独的按钮：`/ibholo create button <动作>`。排行榜会打开它所显示地图的排行榜（大厅里的无政府榜单打开无政府排行榜）。点击兑换、目标、彩票、保险和悬赏时，还会在聊天中发送按钮，把命令填入聊天栏 —— `/exchange rubies dollars `、`/goal give fountain `、`/lottery buy 1`、`/insurance buy 7`、`/bounty set ` —— 玩家补全后按回车。

动作：`bank`、`top`、`history`、`shop[:<map|shop>]`、`pay`、`daily`、`lottery`、`goals`、`realty[:<region>]`、`privat-shop`、`exchange`、`toprewards`、`bounty`、`sell`、`halloffame`、`mapmoney`, `moveitems`、`account`、`insurance`、`referral`、`loan`、`lend`、`coins`、`banknote`、`payrequest`、`promo`、`trade`、`privats`、`trader:<id>`、`case:<id>[:<地图>]`、`casino`、`casino:<游戏>[:<地图>]`、`command:<玩家命令>`、`console:<含 %player% 的控制台命令>`。其他插件的 NPC 也能用同样的动作打开菜单：`ibe open %player% <动作>`。

> [!NOTE]
> 基岩版（Geyser）玩家可能无法点击全息图 —— 在旁边放一个[商人](#traders)作为备用。

<p align="center"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="620"></a><br><sub>全息图模板：个人余额、经济、活动、汇率、目标、名人堂、公告板、彩票、矿场、房产、排行榜、国库、欢迎</sub></p>

<p align="center"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="620"></a><br><sub>按钮：邀请好友、全部出售、赞助商店、保险、转账、领地方块、悬赏、历史、共享账户、银行</sub></p>

<a id="join-greeting"></a>
### 登录欢迎

登录时（配合 AuthMe —— 在 `/login` 之后），玩家会看到用方块画出的自己的头像，旁边是：各地图的金钱、全局货币、银行、排名、未还贷款、今日奖励，以及 **[银行] [每日] [历史]** 按钮。`/ibe welcome [玩家]` 无需重新登录即可显示。

> [!NOTE]
> **在用 CMI？**只保留一个欢迎界面。用我们的：在 CMI 的 `config.yml` 中设 `Motd: none` 并 `/cmi reload`。用 CMI 的：设 `join-message.enabled: false`，并在 CMI 的 `welcomeMessage` 中加入 `%ibeco_balances%`。

<p align="center"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="560"></a><br><sub>登录欢迎</sub></p>

**离线服务器上的真实皮肤头像（1.4.5）。** 欢迎语中的头像使用玩家在服务器上的皮肤（CMI、SkinsRestorer）——不再是史蒂夫。欢迎语最多等待 `join-message.head.wait-seconds`（5）秒获取皮肤；没有皮肤则用 `join-message.head.url` 的图片，再不行用史蒂夫。

<a id="public-top"></a>
### 公开排行榜与通知

- **公开排行榜** —— 面向玩家的 `http://<服务器-ip>:8156/`：总榜、周榜和日榜，货币和地图标签页，头像。无需登录，只显示名字和金额。
- **通知** —— 收到钱时在快捷栏上方显示 `+500$` 并播放声音。
- **NPC 与按钮** —— 在 Citizens、FancyNpcs 或 DecentHolograms 中用控制台命令 `ibe open %player% bank|top|shop|daily`。
- **排行页面上的头像（1.4.5）**——`public-top.head-source: skin`：按玩家皮肤生成头像，由页面自行提供（`/head/<uuid>.png`）并记在 `heads.yml` 中。`url`——与以前一样只用 `head-url`。

<a id="bedrock"></a>
### Bedrock 菜单

配合 Geyser + Floodgate，手机和主机玩家会把每个菜单 —— 银行、`/pay`、排行榜、历史、商店、`/realty`、领地、管理菜单 —— 看作带按钮的表单。无需任何设置。

<a id="placeholders"></a>
### 占位符

完整列表见 [README](README.zh.md#placeholders)。通用规则：

- 所有金钱占位符都支持 `_formatted` 或 `_short`：`%ibeco_treasury_formatted%`、`%ibeco_bounty_short%`。
- `<货币>` —— `dollars`、`rubies`；`<地图>` —— `survival_group`、`survival` 或某个世界；`<n>` —— 排名位置。
- `%ibeco_balances%` —— 一行显示所有地图的金钱：`生存: $12,450 · 无政府: $3,200`。
- `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` — 在线玩家：总数 · 各地图一行显示（不含 `no-income-maps`）· 某一地图.

<p align="center"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="420"></a><br><sub>计分板上的占位符</sub></p>

---

<a id="protection-and-admin"></a>
## 12. 保护与管理工具

<a id="alt-protection"></a>
### 防小号与异常检测

- **游戏时长门槛** —— 新玩家需游玩满 `pay.min-playtime-minutes`（60）分钟后才能转出金钱。小号无法把初始资金集中到主号。
- **同一 IP** —— 同一 IP 账号之间的转账、交易、借贷和推荐会通知管理员（`mode: notify`）或被拒绝（`block`）。免检：`ibeconomy.alts.bypass`。
- **异常** —— 有人在 10 分钟内收到超过上限的金额时触发警报；`freeze: true` 会冻结其账户直到 `/ibe unfreeze`。
- 一切都写入 `admin-actions.log`。

<a id="undo-and-stats"></a>
### 撤销与统计

- `/history`（1.6.1）：收入为绿色并带 +，支出为红色并带 −。底部的漏斗选择显示内容：转账、银行、商店、工作与奖励、游戏、管理员、税费。也可用命令：`/history shop`。
- `/eco history <玩家>` 在每行显示 `#id` —— 点击或 `/eco undo <id>` 可撤销（转账会退回给发送者）。
- `/eco stats 7` —— 按类型统计产生和移除的金钱；网页面板有日、周、月和半年图表。
- `/ibe players` —— 管理菜单：玩家、余额、历史，一键给予和扣除。

聊天中每笔操作占一行：日期、带符号的金额、类型、对方、之后余额。悬停可见其余内容：地图、备注、编号。列表下方有上一页、下一页和显示内容。

**钱从哪里来？`/eco audit`（1.6.2）**

`/eco history` 显示一名玩家，`/eco audit` 一次显示所有玩家。只用于查看，不会更改任何内容。

```
/eco audit                 # 最近一天的全部
/eco audit 7d admin        # 一周内管理员的发放和扣除
/eco audit 24h >100000     # 仅大额
/eco audit top 7d          # 谁从服务器获得最多
/eco history Steve shop 2  # 单个玩家；类型和页码
```

<p align="center"><a href="images/gallery/1.6.2-audit.png"><img src="images/gallery/1.6.2-audit.png" alt="/eco audit：所有玩家的最新操作" width="640"></a><br><sub>/eco audit：所有玩家的最新操作</sub></p>

<p align="center"><a href="images/gallery/1.6.2-history.png"><img src="images/gallery/1.6.2-history.png" alt="聊天中的 /eco history 及筛选：商店、转账、银行、工作、游戏、管理员、税" width="800"></a><br><sub>聊天中的 /eco history 及筛选：商店、转账、银行、工作、游戏、管理员、税</sub></p>

  - 每次点击的数额为 `admin-menu.step`（默认 100）：左键 — 给予，右键 — 扣除，按住 Shift — ×10。
  - **地图**按钮（右下角，1.4.4）：选择在哪张地图上给予和扣除美元及其他分地图货币。左键 — 下一张，右键 — 上一张；按钮说明中会标出当前地图。菜单中的余额就是该地图的余额。
  - 大厅（`no-income-maps`）不会出现在选项中：玩家在大厅时，自动选择第一张有钱的地图。红宝石等全局货币在所有地图都一样。
  - 例子：玩家在大厅，需要在 Anarchy 上得到 1000$ → `/ibe players` → 他的头颅 → 点 **地图** 直到「Anarchy」→ 在美元上 Shift + 左键。

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history —— 点击撤销 · /ibe players</sub>
</p>

<a id="backups"></a>
### 备份

> [!TIP]
> [完整备份](#full-backup)（1.6.0）: 整个数据库和所有文件打成一个压缩包.

余额每 24 小时（保留最近 7 份）以及每次地图清档前保存到 `backups/*.csv`。

| 命令 | 作用 |
|---|---|
| `/ibe backup` | 立即备份 |
| `/ibe backups` | 备份列表 |
| `/ibe restore <文件>` | 恢复 —— 会先保存当前状态；用 `/ibe confirm` 确认 |

备份只包含余额。其他内容（领地、矿场、历史）在 `data.db` 中 —— 要全部回滚，请停服并替换 `data.db`。

<a id="update-check"></a>
### 更新检查

启动 10 秒后以及之后每小时，插件会检查新版本（先 Spigot，再 GitHub）。管理员登录时会收到带 **[下载]** 按钮的消息。`/ibe update` 立即检查。不会自动安装任何东西。

---

<a id="discord-and-web"></a>
## 13. Discord 与网页面板

**Discord Webhook** —— 大额转账、管理员操作、购买、悬赏和彩票中奖者会发送到频道。频道设置 → 整合 → Webhook → 复制 URL → `discord.webhook-url`。无需机器人。

**Discord 机器人**（需要 DiscordSRV）—— `!balance`、`!balance <玩家>`、`!top`、`!top <货币> <地图>`。请使用单独的频道。

**网页面板** —— `web-panel.enabled: true`，重启，令牌在 `web-token.txt` 中，打开 `http://<服务器>:8765/`。只读：总计、排行榜、玩家搜索、历史、图表。若需从互联网访问，请在前面加 HTTPS，或使用 `bind: 127.0.0.1` 配合 SSH 隧道。

<p align="center"><a href="images/gallery/discord.png?v=1.1.3"><img src="images/gallery/discord.png?v=1.1.3" width="620"></a><br><sub>Discord Webhook · 通过 DiscordSRV 的 !balance 与 !top</sub></p>

---

<a id="languages-and-api"></a>
## 14. 语言、命令、API

- **语言：**`language: en | ru | uk | de | es | fr | pl | pt | tr | zh`。设置 `use-player-language: true` 后，每位玩家看到自己客户端的语言。所有文本都在 `lang/*.yml` 中。
- **自定义命令：**任何命令都可以重命名、关闭或添加别名 —— 在 `commands` 部分，或功能部分中的 `command` / `aliases`。→ [命令名称](CONFIG.zh.md#command-names)
- **面向开发者：**

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

事件：`IBTransactionEvent`（可取消）和 `IBBalanceChangeEvent`。

**[面向开发者：API](API.md)**


<a id="template-texts"></a>
### 模板文本和 `{t:…}` 键

全息图、商人和箱子的模板通过 `{t:ht-top-title}` 这样的键显示文本。键是服务器语言（`language`；个人全息图为玩家语言）的 `lang/<语言>.yml` 中的一行，所以切换语言后一切会同时翻译。模板文件中每个键旁边都有显示其文本的提示：`{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`。

| 键 | 位置 |
|---|---|
| `ht-*` | 全息图（`holograms/holograms-templates.yml`） |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | 商人名称、副标题和"点击"行（`shops/traders-templates.yml`） |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | 箱子名称、稀有度、魔法图腾（`cases/cases-templates.yml`） |

- **全部修改：** 在 `plugins/IBEconomy/lang/<语言>.yml` 中找到该键，修改文本，`/ibe reload`。所有使用此键的全息图、商人和箱子都会改变。
- **只改一处：** 在模板中用自己的文本代替键，例如 `name: "&e&l矿工老王"`。自己的文本在任何语言下都一样。
- 更新永远不会覆盖你的文本：插件只会补上缺少的新键。

---

<a id="traders"></a>
## 15. 商人（NPC）

自带商人，无需 Citizens 或其他插件：一个生物 —— 任意职业和群系的村民、流浪商人、猪灵…… —— 站在原地，转向玩家，无敌，头顶有动画名字。点击即打开它的窗口。基岩版玩家照常点击。

即使 WorldGuard 或其他保护禁止生物（大厅的 `mob-spawning deny`），商人也会出现。它们无法被移动、推动或伤害；若被挪开会自动回到原位。 任何生物都可以当商人（`/ibtrader create <id> <生物>`，按 Tab 显示完整列表：zombie、witch、pig、panda……），首领和盔甲架除外。商人不会在阳光下燃烧（僵尸、骷髅），不会变成别的生物（僵尸变溺尸、猪灵变僵尸、村民变女巫），也不会传送（末影人）。

**商人头顶的标签**（1.4.1）是一个全息图模板 —— `holograms/holograms-templates.yml` 中的 `trader`，每项设置都在那里说明。改了它，所有商人都会跟着变：行、颜色、动画、宽度、背景、大小、边框，甚至带占位符的个人行。给部分商人自己的外观：复制 `trader` 块，改名（`trader-vip`），`/ibe reload` 后 `/ibtrader set <id> label trader-vip`（`label default` —— 改回，`label off` —— 简单标签）。行中可用：`{trader-name}`、`{trader-name-plain}`、`{trader-subtitle}`、`{trader-hint}`。底部提示：`/ibtrader set <id> hint off` —— 不显示，`hint <文本>` —— 自定义，`hint on` —— 按模式。所有商人的模板 —— `shops/traders-settings.yml` 中的 `traders.label-template`。

```text
/ibtrader create miner ore-buyer       # 矿石收购商，自带商品
/ibtrader set miner name &b&l矿工老王  # 自定义名字
/ibtrader create shop1 VILLAGER        # 不带商品的空商人 —— 之后用 additem / addcommand / addtrade / set
```

模板（`/ibtrader presets`）：

| 模板 | 作用 | 模式 |
|---|---|---|
| `ore-buyer` · `farmer` · `fisher` · `hunter` | 收购矿石、作物、鱼、怪物掉落（有每日上限） | shop |
| `lumberjack` · `blacksmith` | 收购和出售木材 · 出售工具和盔甲 | shop |
| `builder` · `home-goods`（1.4.8） | 出售建筑方块 · 家居用品（家具、照明、工作台）；按 `/sell` 价格回收 | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | 打开银行、兑换、`/realty`、领地方块、彩票 | action |
| `croupier` | 打开[赌场](#casino)菜单（或单个游戏：`action casino:<游戏>`） | action |
| `coin-merchant` | 在村民交易窗口用[硬币](#banknotes)换物品 | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | 打开[拍卖行](#auction)、[邮箱](#mail)、[任务](#quests)、[赛季通行证](#season-pass)、[活动列表](#economy-events)；带地图：`/ibtrader set <id> action auction:anarchy` | action |
| `store-seller` (1.6.0) | 打开本地图的商店（`/shop`）；名字里显示地图：“商店 · Anarchy” | action |
| `shop-clerk` · 商店 `store-seller` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | 打开捐赠商店、箱子（`case:common` — 改成你的）、`/sell`、悬赏、保险、每日奖励 | action |

**无需 NPC 的预设** —— 通过菜单按钮、全息图或你自己的 NPC（1.4.8：建筑商和家居用品）：

```text
[action] trader:builder                        # 自定义菜单按钮
/ibholo set shopsign click trader:home-goods   # 全息图
/ibtrader create build builder                 # 建筑商 NPC
```

在末尾加地图，职员会直接打开该地图的菜单：`/ibtrader create auk auctioneer anarchy`（quest-giver、pass-keeper、shop-clerk、case-keeper、croupier 同样适用）。

<a id="trader-shop"></a>
### 商店 —— 用钱买卖

手持物品：`/ibtrader additem <id> <售价> <收购价> [数量] [库存]`（`0` — 不卖 / 不收；物品完整保存，包括名称和附魔）。`/ibtrader addcommand <id> <价格> <命令>` 出售一条命令 —— 称号、礼包；图标为手中物品。

- 左键买一份，Shift — 一次 8 份；右键卖出，Shift — 全部。底部按钮切换购买 / 出售（基岩版方便）。
- 收购商（`ore-buyer`、`hunter`……）只收购：玩家右键出售自己的矿石或掉落物；左键点击此类商品会提示。
- 使用商人所在地图的货币。购买的钱进入国库（`buy-to-treasury`）；收购付出的是新货币或由国库支付（`sell-from-treasury`）。
- `shops/traders.yml` 中每件商品可设：`stock` 和 `restock-minutes`、每位玩家的 `daily-limit`、`permission`、浮动收购价（每卖出 `price-drop-step` 件降 `price-drop-percent`，不低于 `price-min-percent`，每小时回升）。
- **1.4.5：** 大量购买时售价上涨：每买入 `price-rise-step` 个上涨 `price-rise-percent`，最高 `price-max-percent`（默认 200%），每小时恢复。`traders.floating-prices: false`——所有商人价格固定。
- **1.4.8：统一经济。** 收购商按 `shops/prices.yml` 中 `/sell` 价格的 1.3 倍付款；卖给玩家的价格不低于 `/sell` × 2。更新到 1.4.8 时，所有预设和已放置的商人会重新计算一次（旧文件：`*.before-1.4.8`）。
- **1.4.8：一家商店，多个入口。** 从预设放置的 NPC 不再复制商品，而是链接到预设。该预设的所有 NPC、菜单按钮和全息图打开同一家商店：相同的商品和价格、共享的每日限额、共享的库存。即使还没有放置 NPC，商店也能使用；修改其任一 NPC 的商品会对所有入口生效（保存到 `shops/traders-templates.yml`）。之前放置且商品相同的 NPC 会在更新时自动链接（旧文件：`traders.yml.before-shops`）。
- **从菜单打开——所有人可用（1.5.4）。** 任何玩家都可用菜单按钮（`trader:ore-buyer`）打开商人，无需走到 NPC。只给特权？在 `shops/traders-settings.yml` 写 `traders.remote-permission: "ibeconomy.trader.remote"`（单个商店：`ibeconomy.trader.remote.ore-buyer`）并授予该组。左键购买，右键出售。
- **1.4.8：商人菜单** —— `menus/traders.yml`（`/ibmenus open traders`，`/menu` 中有按钮）：服务器所有商人都在一个菜单里。 从菜单打开的商人带有**返回**按钮；在 `/ibmenu` 中，“商人”按钮替换了“排行奖励”（它们仍在 `/top` 中）。

**示例：到处都是同一个矿石收购商。** 下面每一行都打开同一家商店——商品、价格和每日限额共享。带玩家皮肤的 NPC（Citizens、FancyNpcs…）点击时执行控制台命令；NPC 和全息图不需要权限。付款使用玩家所在地图的货币。

```text
/ibtrader create miner ore-buyer                          # NPC (mob) at spawn
/ibtrader create miner2 ore-buyer                         # one more on another map — the same shop
/ibholo set shopsign click trader:ore-buyer               # hologram
[action] trader:ore-buyer                                 # custom menu button
/npc command add ibeconomy open <p> trader:ore-buyer     # Citizens NPC with a player skin
```

**1.4.8 会一次性重置自带菜单。** `main.yml`、`hub.yml`、`example.yml`、`shop-example.yml` 和 `shops/traders.yml` 恢复为 1.4.8 默认，`/ibmenu` 按钮（`config.yml` 中的 `menu.buttons`, `menu.admin.buttons`）也一样。旧文件：`menus/before-1.4.8/` 和 `config.yml.before-1.4.8`。其他名称的自定义菜单不受影响；更新后可以再次随意修改。

**示例：拥有自己商品的 NPC（不是共享商店）。** 创建商人时**不使用预设**——`villager`、`zombie`、`piglin` 或任何其他生物。它的商品保存在 `shops/traders.yml` 中，只属于这个 NPC。手持物品后添加；回收价不要高于 `/sell` × 1.3，以保持经济公平。每日限额、补货和浮动价格在 `shops/traders.yml` 中按商品设置。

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
### 村民交易窗口 —— 以物换物

手持玩家将获得的物品：`/ibtrader addtrade <id> <价格> [价格2] [上限]`。价格可以是 `DIAMOND:2`、`EMERALD:5` 或 IB Economy 硬币 `coin:10x5` —— 商人所在地图的 5 枚面值 10 的硬币。 **金币只在商人所在地图有效**（1.4.1）：金币商人只接受它所在地图（地图组）的金币，因此 `/ibtrader create` 不需要指定地图。在 `no-income-maps`（大厅）上以及 `coins.enabled: false` 时，金币交易不会打开，玩家会看到商人在哪些地图可用；管理员在那里放置时会收到警告。请把金币商人放在各地图上。交给商人的金币会从已发行金币数中扣除，防刷保护保持准确。

<a id="trader-clerks"></a>
### 职员 —— 打开菜单

`/ibtrader set <id> action bank` — 点击打开银行（任意[动作](#hologram-buttons)）：银行家、兑换商、房产中介、彩票销售员。


```text
/ibtrader create casedonate villager                # 打开捐赠箱子的 NPC
/ibtrader set casedonate action case:donate
```

### 外观与管理

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7名字下方的文字
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [玩家]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

全息图或按钮可以打开商人：`/ibholo set <名称> click trader:<id>`。已放置的商人保存在 `shops/traders.yml`，模板保存在 `shops/traders-templates.yml`，库存保存在 `traders-state.yml`。→ [设置](CONFIG.zh.md#traders) · [模板文本](#template-texts)

<p align="center"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="620"></a><br><sub>模板商人：商店、职员、硬币商人——名称跟随玩家语言</sub></p>

---

<a id="cases"></a>
## 16. 箱子和图腾

自带箱子，无需 CrateReloaded 或其他插件。看向任意方块——箱子、末影箱、潜影盒、木桶——即可把它变成箱子。上方显示名称和价格，周围环绕粒子。右键打开菜单，显示**所有奖品及其概率**，并有「用钥匙开启」「花钱开启」「免费开启」按钮。

```text
/ibcase create spawn1 donate          # 你看着的方块变成捐赠箱子
/ibcase create spawn2 common          # 模板：daily、common、rare、donate、legendary（/ibcase templates）
/ibcase givekey Steve donate 3        # 3 把虚拟钥匙；末尾加 item —— 物品钥匙
/ibcase delete spawn1   ·   list   ·   additem <模板> <稀有度> <权重>   ·   givetotem <玩家> <图腾> [天数]
```

| 模板 | 开启方式 | 内容 |
|---|---|---|
| `daily` | 每天免费一次 | 食物、钱、矿物，偶尔有钥匙 |
| `common` · `rare` | 钥匙或游戏货币 | 矿物、钱、不死图腾、1–3 天 Vip、捐赠钥匙 |
| `donate` | 钥匙或红宝石 | 3–7 天的 Vip、Vip+、Premium、Deluxe，魔法图腾，返还红宝石 |
| `legendary` | 钥匙或红宝石 | Premium、Deluxe、Legend、Ultra；小概率永久 Legend |

<p align="center"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="820"></a><br><sub>五个内置箱子：上方文字、周围粒子——各有不同</sub></p>

**计入哪张地图。** 箱子的价格和金钱奖品计入箱子所在的地图。大厅里的箱子可以为其他地图付款：`/ibcase create spawn1 donate virus` —— 在大厅打开，价格和金钱都走「Virus」。`cases.disabled-maps: [hub]` —— 这些地图的箱子不工作：大厅里没有地图的旧箱子会提示玩家，管理员会看到如何重新放置（`/ibcase delete spawn1`，然后 `/ibcase create spawn1 donate virus`）。`/ibcase list` 显示每个箱子的地图。 按钮或 NPC 也能为某张地图打开箱子：`/ibholo create donatebtn button case:donate:virus`、`/ibtrader set <id> action case:donate:virus`（Tab 会提示地图）。此类箱子的物品、图腾、经验和命令会等玩家进入该地图后发放（各地图背包不同）；金钱立即存入该地图。

<a id="case-animations"></a>
### 动画

`cases/cases-settings.yml` 保存所有箱子的**默认值**：方块上为 `cases.animation`，无方块时（全息图、NPC、`/ibe open`）为 `cases.menu-animation`。每个箱子都可以在 `cases/cases-templates.yml` 中设置**自己的** `animation:`——此时使用它，其他箱子保持默认。内置箱子：`daily` — `spin`、`common` — `roulette`、`rare` — `beam`、`donate` — `wheel`、`legendary` — `quad`。无方块打开时，`roulette`、`wheel`、`blind` 和 `quad` 同样可用；`circle`、`spin` 和 `beam` 改用 `menu-animation`。史诗和传说奖品会放烟花，并在聊天和 Discord 中公告。

| 动画 | 玩家看到什么 |
|---|---|
| `circle`（默认） | 奖品在方块上方环绕并逐个消失，开出的奖品升到中间 |
| `spin` | 方块上方的物品快速切换，逐渐变慢并停在奖品上 |
| `beam` | 箱子升起一道光柱，奖品伴随闪光飞上天 |
| `quad` | 箱子周围出现 4 个宝箱并依次打开，奖品在离玩家最近的一个里。无方块打开时出现在玩家周围 |
| `roulette` | 像 CS:GO 那样的轮盘菜单（`menu-animation` 的默认值） |
| `wheel` | 奖品在菜单中排成一圈，光点绕圈跑动并停在奖品上 |
| `blind` | 7 张盖着的卡——玩家自己选一张（20 秒后会自动翻开） |

方块上播放动画时，箱子、末影箱、潜影盒或木桶的盖子会打开，然后重新合上。

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>箱子菜单、转盘、选牌、方块上开启、商店里的实体钥匙和 /ibcase keys</sub></p>

<a id="case-look"></a>
### 箱子的外观

下面每项设置都位于 `config.yml` 的 `cases` 部分（所有箱子的默认值），也可以在 `cases/cases-templates.yml` 中为单个箱子设置。箱子里的设置优先；没有该行则使用 `config.yml` 的默认值。两个文件不会以其他方式互相覆盖。

| 设置 | 取值 |
|---|---|
| `effect` | 箱子周围的粒子：`helix`（螺旋）· `ring`（光环）· `vortex`（漩涡）· `beacon`（光柱）· `sparkle`（闪光）· `flame`（火焰）· `none`。默认 `ring`；内置：`daily` sparkle、`common` ring、`rare` vortex、`donate` helix、`legendary` beacon |
| `effect-color` | 粒子颜色 `"#RRGGBB"`；留空——使用效果自带颜色 |
| `above` | 箱子上方显示：`none`（仅文字，默认）· `key`（箱子的钥匙）· `preview`（奖品轮流显示） |
| `hologram` | 箱子上方的文字：`true`（默认）/ `false` |
| `animation` | 开启动画，见上表 |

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

**箱子上方的文字。** 每个新箱子放置时都带有文字。去掉单个箱子的：Shift + 右键点击箱子 → 文字按钮。去掉某一种类全部的：`/ibe editor` → 箱子 → 种类 → 右下角的告示牌，Shift + 点击。

<a id="case-buttons"></a>
### 作为全息按钮或 NPC 的箱子

箱子不一定需要方块：全息按钮、商人或其他插件的 NPC 都能打开它的菜单。美元箱子和红宝石箱子只是两个模板：

```text
/ibholo create case-dollars button case:common      # 美元箱子的按钮
/ibholo create case-donate button case:donate       # 捐赠箱子的按钮
/ibtrader create casedollars villager               # 打开美元箱子的 NPC
/ibtrader set casedollars action case:common
/ibtrader create casedonate villager                # 打开捐赠箱子的 NPC
/ibtrader set casedonate action case:donate
/ibe open <玩家> case:donate                         # 用于其他插件的 NPC（Citizens、ZNPCs…）
```

按钮和 NPC 会用服务器语言显示自己箱子的名称（「普通箱子」「捐赠箱子」）；自定义名称用 `/ibholo set <名称> title …` 或 `/ibtrader set <id> name …`。游戏货币从玩家所在的地图扣除。

<a id="case-editing"></a>
### 编辑箱子

- 所有内容都在 `cases/cases-templates.yml` 的 `cases` 部分：`price` 和 `currency`（`dollars` 或 `rubies`）、`key`、`free-every-hours`、`daily-limit`、`pity` 和 `rewards` 列表。修改后 —— `/ibe reload`。
- 新箱子——把模板复制成新名称（`vip-case:`），修改后放置：`/ibcase create spawn3 vip-case`。
- 添加手中的物品（含名称和附魔）：`/ibcase additem <模板> <稀有度> <权重>`；权重越大掉落越频繁——玩家在菜单中能看到百分比。
- 已放置的箱子在 `cases/cases.yml`（世界、方块、模板）；`/ibcase delete <id>` 移除箱子，方块保持为普通方块。

<a id="case-own"></a>
### 自建箱子

1. 在 `cases/cases-templates.yml`（`cases` 部分）中把任意模板复制为新 id，例如 `vip-case:`。id 用于命令和占位符；`name` 是玩家看到的名称。
2. 设置 `name`、`icon`、开启方式（`key`、`price` + `currency`、`free-every-hours`），也可以设置自己的 `animation`、`effect`、`above`。然后执行 `/ibe reload`。
3. 看向 6 格内的**任意方块**——箱子、潜影盒、木桶、信标、装饰方块——输入 `/ibcase create vipspawn vip-case`。
4. 手持**任意物品**——附魔、改名、带描述、强化过的都行——输入 `/ibcase additem vip-case epic 5`。物品会被完整保存；每个奖品重复一次。金钱、权限组、钥匙、图腾和命令需手动写入 `rewards`。 也可以用命令 `/ibcase addprize`，见[示例](#case-maps)。
5. 钥匙：`/ibcase givekey <玩家> vip-case 1 item`，商店中为 `ibcase givekey %player% vip-case 1 item`。占位符使用同一个 id：`%ibeco_case_keys_vip-case%`、`%ibeco_case_keys_items_vip-case%`、`%ibeco_case_keys_total_vip-case%`。

也可以完全在游戏里创建箱子，无需打开文件——所有内容会立即保存到 `cases/cases-templates.yml`，无需重载：

```text
/ibcase template create vip-case                                                               # 空箱子
/ibcase template create vip-case donate                                                        # 复制 donate
/ibcase template set vip-case name &d&lVIP case                                                # 玩家看到的名称
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # 图标、价格、钥匙、动画、粒子……
/ibcase template set vip-case animation default                                                # 恢复为 cases/cases-settings.yml 的值
/ibcase template info vip-case                                                                 # 查看设置和带编号的奖品
/ibcase template removeitem vip-case 3                                                         # 移除 3 号奖品（管理员在箱子菜单中也能看到编号）
/ibcase template delete vip-case                                                               # 删除（仅当它没有放在任何方块上时）
```

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  vip-case:                      # id: 字母、数字、- 和 _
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

`items` 和 `total` 这两个名称属于占位符：命令会拒绝它们；如果手动在文件里写了这样的箱子，启动时会自动改名为 `items1` / `total1`（已放置的箱子会随之更新）。一个箱子可以放在多个方块上：`/ibcase create vipspawn2 vip-case`。空箱子在添加奖品前无法开启。

<a id="case-maps"></a>
### 同一个箱子，每张地图有自己的奖品（1.5.0）

箱子和钥匙在所有地图都相同，但每张地图可以有自己的奖品。玩家购买一把捐赠钥匙，自己决定在哪里打开：在 Survival 得到一种奖品，在 Anarchy 得到另一种。不需要第二个模板。只有拥有 `ibeconomy.case.admin` 的管理员可以操作（默认为 OP）。

**复制并尝试。** 先在 Survival：

```text
/ibcase template map donate here empty               # 前往 Survival，为它建立自己的列表，暂时为空
/ibcase addprize donate common 40 money 5000         # 该地图的金钱
/ibcase addprize donate common 25 item DIAMOND:16    # 物品
/ibcase addprize donate rare 15 money 50 rubies      # 红宝石
/ibcase addprize donate rare 10 rank vip 7d          # 7 天的等级
/ibcase addprize donate epic 6 totem keeper 7        # 7 天的魔法图腾
/ibcase addprize donate epic 3 key legendary 1       # 另一个箱子的钥匙
/ibcase create survival1 donate                      # 看着一个箱子：它会变成奖品箱（已放置则跳过）
```

然后在 Anarchy：

```text
/ibcase template map donate here empty               # 前往 Anarchy：同一个箱子，不同的奖品
/ibcase addprize donate common 40 money 2000
/ibcase addprize donate common 25 item GOLDEN_APPLE:8
/ibcase addprize donate rare 15 xp 30                # 经验等级
/ibcase addprize donate rare 10 item TOTEM_OF_UNDYING
/ibcase addprize donate epic 6 item NETHERITE_INGOT:2
/ibcase addprize donate epic 3 money 100 rubies
/ibcase addprize donate legendary 1 command give %player% elytra 1 | &dElytra # 控制台命令，| 后面是菜单中的名称
/ibcase create anarchy1 donate
```

检查：

```text
/ibcase givekey Steve donate 2                       # 给自己两把钥匙，打开两个箱子
```

- 地图有了自己的列表后，命令修改的是**你所在地图**的列表。也可以在末尾写明地图：`@anarchy`、`@here`（当前地图）或 `@all`（通用奖品）。这样在大厅也能完成全部设置。
- `/ibcase template map donate here copy` — 从通用奖品的副本开始，而不是空列表；`reset` — 删除地图的列表，恢复通用奖品。
- `/ibcase template info donate` — 当前地图的奖品及编号；`/ibcase template removeitem donate 3` — 删除 3 号奖品；`/ibcase additem donate epic 5` — 添加手中的物品，保留名称和附魔。
- 没有自己列表的地图（或列表仍为空）使用 `rewards` 中的通用奖品。
- 价格、钥匙、外观、保底和每日上限在所有地图通用。大厅中为某张地图放置的箱子（`/ibcase create hub1 donate anarchy`）给出该地图的奖品，物品在玩家进入该地图时送达。
- 修改立即生效，无需重载。

**在文件中也一样：** `cases/cases-templates.yml`。命令写入的正是这些内容，你也可以手动编辑，然后 `/ibe reload`：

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
    rewards:             # 用于 maps 中没有的地图
      - {rarity: common, weight: 25, money: 25, currency: rubies}
```

更新时，每个箱子会一次性加入 `maps: {}` 一行。空表示所有地图使用通用奖品，与以前完全相同；你的奖品和价格不会改变，旧文件保存为 `cases-templates.yml.before-1.5.0`。

<a id="case-prize-types"></a>
### 箱子里可以放什么

任何箱子——美元的或红宝石的——都可以放下面任意内容。`rewards` 中一行就是一个奖品；`weight` 是概率，`rarity` 是颜色和公告：

```yaml
rewards:
  - {rarity: common, weight: 30, item: "DIAMOND:3"}                # 物品（或手中物品：/ibcase additem）
  - {rarity: common, weight: 25, money: 1000, currency: dollars}   # 任意货币
  - {rarity: rare, weight: 10, rank: vip, time: 7d}                # 7 天的等级（不写 time —— 永久）
  - {rarity: epic, weight: 5, key: donate, amount: 1}              # 其他箱子的钥匙
  - {rarity: epic, weight: 5, totem: luck, days: 3}                # 3 天的魔法图腾
  - {rarity: rare, weight: 8, xp: 15}                              # 经验等级
  - {rarity: legendary, weight: 1, name: "&bFly 3d", icon: FEATHER, commands: ["lp user %player% permission settemp essentials.fly true 3d"]}
    # 任意控制台命令，可自定义名称和图标
  - {rarity: epic, weight: 3, rank: vip, time: 3d, money: 1000, currency: dollars}
    # 一个奖品包含多样东西
```

自定义魔法图腾写在 `totems` 部分（`effects`、`sell-bonus`、`keep-inventory`、`days`），自定义等级写在 `ranks`（`weight`、`give`、`give-forever`）。

<a id="case-keys"></a>
### 钥匙

- **虚拟**钥匙存在数据库中：不会丢失，也不会被偷。**物品**钥匙可以赠送、出售、放进箱子；不能放置，也无法伪造。
- `/ibcase keys` —— 你的钥匙，`/ibcase history` —— 最近的奖品。手持该箱子的钥匙右键箱子会立即开启。
- **赞助商店出售实体钥匙**，覆盖所有需要钥匙的箱子：`shops/shop.yml` 中的 `ibcase givekey %player% <模板> 1 item`。钥匙名称和商店文字跟随玩家语言（`{key:donate}`、`{t:shop-price}`）。不加 `item` 时命令发放虚拟钥匙——适合管理员、排行奖励、兑换码和网站充值。
- 从箱子里开出的钥匙是**虚拟**的：聊天会写明「虚拟钥匙」并提示位置（`/ibcase keys`、箱子菜单）。
- 按钮、全息图或 NPC 可以打开箱子菜单：`/ibholo set <名称> click case:donate`、`/ibe open <玩家> case:donate`。

<a id="case-prizes"></a>
### 奖品、等级与公平

- 奖品可以是物品（从手中保存，含名称和附魔）、任意货币、限时等级（`{rank: vip, time: 7d}`）、其他箱子的钥匙、魔法图腾、经验等级或任意命令。
- 等级是 `cases/cases-templates.yml` 中（`ranks`）的 LuckPerms 组：Vip、Vip+、Premium、Deluxe、Legend、Ultra，权重 30–55。可以改名或添加自己的；限时等级用 `parent addtemp ... accumulate`，会延长玩家已有的等级。
- 如果开出的等级**低于**玩家已有的，会重新抽取（`lower-rank: reroll`，默认）。设为 `lower-rank: compensate` 时，退还玩家所花的钥匙或钱，可以再开一次。
- 自 1.3.6 起，玩家**已拥有**的等级也一样：不会重复掉落。箱子菜单中这类等级显示“✔ 你已拥有”（或“✔ 你有更高的特权”）以及“会改为掉落其他奖品”（使用 `compensate` 时 —— 退还钥匙或金钱）。
- 保底（`pity`）：连续 N 次没有史诗奖品后，下一次必定是史诗或更好。`daily-limit` —— 每日开启次数，`free-every-hours` —— 免费开启。
- 奖品在动画前就已记录：玩家离线或服务器停止，下次进入时会补发。

<a id="totems"></a>
### 图腾

普通的**不死图腾**是普通奖品。**魔法图腾**放在副手时生效，期限到后消失（`cases/cases-templates.yml` 中的 `totems`）：

| 图腾 | 效果 |
|---|---|
| `luck` | 幸运，`/sell` 多得 **20% 的钱** |
| `miner` | 急迫 II |
| `night` | 夜视 |
| `speed` | 速度 II 和跳跃提升 |
| `keeper` | 放在背包任意位置：死亡时保留物品和经验，图腾损坏 |

图腾不能投掷或放置。手动发放：`/ibcase givetotem <玩家> luck 3`。

已放置的箱子保存在 `cases/cases.yml`，内容和价格保存在 `cases/cases-templates.yml`。→ [设置](CONFIG.zh.md#cases) · [模板文本](#template-texts)

---

<a id="casino"></a>
## 17. 赌场

一个菜单里有九种游戏：`/casino` 打开一个窗口，每种游戏都有漂亮的图标——点击即可进入游戏。赌场**默认开启**（`casino.enabled: true`）：这是博彩游戏，规则不允许时请关闭（`false`）。每种游戏都可以单独关闭，各有自己的命令、别名、货币、下注上下限和快速下注按钮。

<a id="casino-games"></a>
### 游戏

| 游戏 | 命令 | 对手 | 玩法 |
|---|---|---|---|
| **抛硬币** | `/coinflip`（`/cf`） | 玩家 | 公开下注面板：`/cf 1000 heads` 把下注放上面板，任何人都能在 `/cf` 中接受。直接挑战：`/cf <玩家> <金额>`，对方收到 **[接受] [拒绝]** 按钮。50/50，硬币在菜单里旋转。 |
| **奖池** | `/jackpot`（`/jp`） | 玩家 | 大家把钱投入所在地图的同一个奖池。第二位玩家加入后开始倒计时（`duration-seconds`，60）。胜率 = 你在奖池中的份额：1000 中占 750 — 75%。由头像转盘选出赢家。 |
| **石头剪刀布** | `/rps <玩家> <金额>` | 玩家 | 挑战 → 接受 → 双方在菜单中选择（`pick-seconds`，超时随机）。平局退回双方下注。 |
| **崩盘** | `/crash` | 服务器 | 下注 `betting-seconds`（10）秒，然后倍数上涨 ×1.00、×1.20、×2.50……在崩盘前点按钮或 `/crash cashout` 兑现。`/crash 1000 2` — 到 ×2 自动兑现。 |
| **轮盘** | `/roulette` | 服务器 | 每 `round-seconds`（30）秒转一次。15 格：7 红 ×2、7 黑 ×2、1 绿 ×14。在菜单中下注或 `/roulette red 500`。 |
| **扫雷** | `/mines` | 服务器 | 5×5 格，1–24 颗雷（`/mines 500 5`）。每翻开一个安全格倍数就上升，随时可兑现。踩雷 — 下注输掉。关闭菜单即兑现。 |
| **高塔** | `/tower` | 服务器 | 5 层，每层有一块是陷阱。简单 — 4 块，普通 — 3 块，困难 — 2 块（扣除优势前顶层 ×32）。每层之后都可兑现。 |
| **老虎机** | 点击老虎机 | 服务器 | 三个转轴，三个相同或一对即中奖（赔付表在菜单里）。老虎机放在方块上：看向方块，`/slots create <id>`。 |
| **二十一点** | `/blackjack`（`/bj`） | 服务器 | 要牌、停牌、加倍。庄家要牌到 17。获胜赔 ×2，黑杰克 3:2，平局退回下注。 |

不带参数的命令会打开游戏菜单，其中有快速下注按钮（`quick-bets`）和「自定义金额…」——金额在聊天中输入。

<a id="casino-limits"></a>
### 限制、税费与公平

- **计入哪张地图。** 下注和奖金计入玩家所在的地图。带地图的全息图、按钮、NPC 或老虎机即使在大厅也为该地图游戏：`/ibholo create casino virus`、`/ibholo create jackpot virus`、按钮或 NPC 动作 `casino:crash:virus`、`/slots create lucky1 virus`、`/casino crash virus`。赌场菜单会显示地图。`casino.disabled-maps: [hub]` 关闭这些地图的赌场。
- **每日次数。** 每个对服务器的游戏都有 `daily-plays: 10` — 每位玩家每天 10 局。`0` — 不限。玩家之间的游戏默认 `0`。`ibeconomy.casino.unlimited` 可为玩家或组取消限制。
- **每日亏损上限。** `casino.daily-loss-limit` — 一位玩家每天在所有游戏中合计最多能输多少。`0`（默认）— 关闭。
- **税费。** 玩家之间的游戏中，赢家拿到奖池减去 `fee-percent`（5%）；税费进入[国库](#treasury)（抛硬币为 `treasury.collect.coinflip`，奖池和石头剪刀布为 `treasury.collect.casino`）。
- **服务器优势。** 崩盘、扫雷和高塔有 `house-edge`（10%）；轮盘按 `payout-red|black|green` 赔付；老虎机赔付表长期返还约 94.8%（数值显示在老虎机菜单中）。符号和赔率在 `casino.slots.symbols` 中修改。
- **货币。** 默认只用主货币。红宝石等额外货币只有在 `casino.allow-extra-currencies: true` 且游戏的 `currency` 设为该货币时才可用。
- **小号。** `block-alts: true` — 不能和自己的第二个账号对赌（同一 IP）。
- **大奖。** 超过 `broadcast-win`（10 000）的奖金会在聊天中公告。
- **安全。** 下注在开局前扣除，奖金立即发放。如果服务器在一局中途停止，下注会在下次进入时退回。赌场资金在历史中记为 `CASINO_BET`、`CASINO_WIN`、`CASINO_REFUND`（玩家）和 `HOUSE_BET`、`HOUSE_WIN`（服务器）。

<a id="casino-slots"></a>
### 老虎机

1. 在老虎机的位置放任意方块：发射器、音符盒、饰纹陶罐。
2. 看向它并输入 `/slots create lucky1`。玩家右键点击即可游戏。
3. `/slots list` — 全部老虎机，`/slots delete lucky1` — 移除。老虎机存在时方块无法破坏。数据保存在 `casino-slots.yml`。

`play-by-command: true` — 玩家可在任何地方用 `/slots` 打开老虎机。

<a id="casino-holograms"></a>
### 全息图、按钮和 NPC

| 模板 | 显示 | 示例 |
|---|---|---|
| `casino` | 赌场前三名：不带地图 —— 所有地图，带地图 —— 该地图（`/ibholo create casino virus`）；点击 —— 赌场菜单 | `/ibholo create casino` |
| `coinflip` | 公开下注和最大一注；点击 — 面板 | `/ibholo create coinflip` |
| `jackpot` | 某地图的奖池、玩家、倒计时和上一位赢家；点击 — 参与 | `/ibholo create jackpot anarchy` |
| `crash` | 当前倍数和最近结果；点击 — 游戏 | `/ibholo create crash survival` |
| `roulette` | 距离转动的时间和最近颜色；点击 — 下注 | `/ibholo create roulette survival` |

- **任意游戏的按钮：** `/ibholo create crashbtn button casino:crash` — 标题会变成玩家语言中的游戏名。不带游戏的 `casino` — 整个菜单。
- **NPC 荷官：** `/ibtrader create dealer croupier` — `croupier` 预设打开赌场菜单。单个游戏：`/ibtrader set dealer action casino:blackjack` — 荷官会显示玩家语言中的游戏名（除非你给它起了自己的名字）。
- **其他插件**（Citizens、FancyNpcs、菜单）：`/ibe open %player% casino:roulette`。

<a id="casino-commands"></a>
### 命令、权限、占位符

| 命令 | 作用 |
|---|---|
| `/casino` · `/casino <游戏>` | 赌场菜单 · 打开某个游戏 |
| `/casino stats [玩家]` | 每个游戏的局数、胜、负、下注额、盈利 |
| `/coinflip [<金额> [heads\|tails]] \| <玩家> <金额> [一面] \| accept\|deny <玩家> \| cancel \| toggle \| stats` | 抛硬币；`cancel` — 取回自己的下注，`toggle` — 拒绝挑战 |
| `/jackpot [金额]` · `/rps <玩家> <金额>` · `accept\|deny <玩家>` | 奖池、石头剪刀布 |
| `/crash [金额 [自动]] \| cashout` · `/roulette [<red\|black\|green> <金额>]` | 崩盘、轮盘 |
| `/mines [金额 [雷数]]` · `/tower [金额 [easy\|medium\|hard]]` · `/blackjack [金额]` | 扫雷、高塔、二十一点 |
| `/slots create <id> [地图]` · `delete <id>` · `list` | 老虎机（管理员） |

权限：`ibeconomy.casino` — 菜单；`ibeconomy.casino.<游戏>` — 单个游戏（默认全部 `true`；抛硬币也接受旧的 `ibeconomy.coinflip`）；`ibeconomy.casino.admin`（op）— `/slots create|delete`；`ibeconomy.casino.unlimited`（无人）— 无每日次数限制。

占位符（`<游戏>`：`coinflip`、`jackpot`、`rps`、`crash`、`roulette`、`mines`、`tower`、`slots`、`blackjack`）：

| 占位符 | 值 |
|---|---|
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` | 全部游戏：局数、胜、负、胜率 % |
| `%ibeco_casino_wagered%` · `%ibeco_casino_profit%` | 全部游戏：下注金额、盈利（可为负） |
| `%ibeco_casino_<游戏>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | 单个游戏的同类数据 |
| `%ibeco_casino_<游戏>_plays_left%` | 今天剩余次数（`∞` — 不限） |
| `%ibeco_casino_loss_left%` | 今天还能输多少（`∞` — 不限） |
| `%ibeco_casino_top_<游戏\|all>_<n>_name%` · `_value` | 按盈利排名，第 `n` 名 |
| `%ibeco_casino_top_map_<地图\|all>_<n>_name%` · `_value` | 单张地图按盈利排名（全部游戏合计）；`all` —— 所有地图 |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | 面板上的公开下注、最大一注 |
| `%ibeco_jackpot_pot[_<地图>]%` · `_players` · `_left` · `_chance` | 某地图（或你所在地图）的奖池：金额、玩家、秒数、你的胜率 % |
| `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | 上一位赢家和奖池 |
| `%ibeco_crash_multiplier[_<地图>]%` · `_state` · `_players` · `_left` | 崩盘：倍数、状态、玩家、开始倒计时 |
| `%ibeco_crash_history%` · `%ibeco_crash_last%` | 崩盘：最近结果、上一次崩盘点 |
| `%ibeco_roulette_left[_<地图>]%` · `_players` | 轮盘：转动倒计时、玩家 |
| `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | 轮盘：最近数字、上一个数字和颜色 |

金额占位符支持 `_formatted` 和 `_short`。→ [设置](CONFIG.zh.md#casino)

> [!NOTE]
> **从 1.3.2 升级。** 旧的 `coinflip:` 部分在首次启动时会移入 `casino.coinflip`（命令、货币、上下限、税费、别名）。如果之前开启了抛硬币，赌场会开启但只有抛硬币；其他游戏请自行开启。

<a id="auction"></a>
## 18. 拍卖行和邮箱

`/ah`（也可 `/auction`）— 玩家市场，类似 GlobalMarketPlus，但 **每张地图都有自己的拍卖行**：无政府地图的拍品用无政府地图的钱、只在无政府地图上出售，税款进入该地图的[金库](#treasury)。在大厅（`auction.disabled-maps: [hub]`）拍卖行不会打开 — 玩家会看到它在哪些地图可用。

<p align="center"><a href="images/gallery/1.4.0-auction.png"><img src="images/gallery/1.4.0-auction.png" width="720"></a><br><sub>一张地图的拍卖行：分类、排序、我的拍品、邮箱</sub></p>

<a id="auction-selling"></a>
### 出售

把物品拿在手上并输入：

| 命令 | 结果 |
|---|---|
| `/ah sell 500` | 以 `currencies` 中第一种货币（美元）500 上架，持续 `duration-hours`（48 小时）。 |
| `/ah sell 500 32` | 只上架手中堆叠的 32 个。 |
| `/dmarket sell 40` · `/dmarket sell 40 16` | [用红宝石出售手中物品](#donation-market) |
| `/ah bid 1000` | 竞拍：起拍价 1000，持续 `bid-duration-hours`（24 小时）。 |

- **价格** 在 `price-limits.<货币>.min` 到 `max` 之间（`0` — 不限）。
- **上架费** `listing-fee-percent`（默认 0）在上架和改价时支付，进入金库。
- **税** 按[等级阶梯](#auction-ranks)从卖家所得中扣除。
- **禁止的物品** — `blacklist`（基岩、屏障、命令方块、刷怪笼等）。它们也不能邮寄。
- **大额拍品聊天公告：** `announce: true` 和 `announce-from: 1000` — 1000 以上的拍品在其地图公告。

<a id="auction-buying"></a>
### 购买和出价

`/ah` 打开你所在地图的市场。拍品在中间，按钮在四周：

| 位置 | 按钮 | 作用 |
|---|---|---|
| 左上 | 书 | 使用说明、你的税率和上限 |
| 上方中间 | 分类 · 排序 · 搜索 | 分类：全部、方块、工具、武器、盔甲、食物、药水、附魔、其他（点击 — 下一个，右键 — 上一个）。排序：最新、最便宜、最贵、即将结束。搜索 — 在聊天中输入名称的一部分；右键 — 清除。 |
| 右上 | 屏障 | 关闭 |
| 下方 | 箭头 | 翻页；Shift+点击 — 第一页或最后一页 |
| 下方 | 你的头颅 | 我的拍品 |
| 下方中间 | 纸 | 页码和拍品数；点击 — 刷新 |
| 下方 | 矿车 | 邮箱（有物品等待时为运输矿车和绿色边框） |

- **一口价：** 点击拍品 → 确认 → 扣款，物品进入背包（背包满则进入邮箱）。卖家立即收到扣税后的钱，即使离线。
- **出价：** 点击竞拍品 — 菜单给出下一次出价（`bid-step-percent`，高 5%）；右键 — 在聊天中输入自己的出价。出价的钱会被冻结；被超过时立即退回并通知。
- **防狙击：** 在最后 `anti-snipe-seconds`（60）秒内出价会把竞拍延长这么久。
- **竞拍结束：** 赢家在该地图的邮箱收到物品，卖家收到扣税后的钱。没人出价 — 物品退回卖家的邮箱。
- `/ah player <玩家>` — 某个玩家的拍品，`/ah search <文字>` — 按名称搜索。

<a id="auction-my"></a>
### 我的拍品

`/ah my`（或头颅按钮）— 你在所有地图上的拍品。点击 — 下架（物品进入邮箱），Shift+点击 — 改价（仅一口价）。有出价的拍品不能下架或改价。

<a id="auction-ranks"></a>
### 按等级的上限和税率

`limits`（同时可上架几件）和 `tax`（%）是权限阶梯。任何权限和组都可用，不只是自带的：拥有多个的玩家取 **最高** 上限和 **最低** 税率；`default` 适用于其他所有人。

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
    "group.mycustom": 30     # 你自己的组
  tax:
    default: 5
    "group.vip": 4
    "group.legend": 2
    "group.ultra": 1
```

带点的键要加引号。`group.<名称>` 是 LuckPerms 的组权限；任何其他权限也可以（`"myserver.trader": 10`）。

<a id="mail"></a>
### 邮箱和包裹

`/ibmail`（也可 `/mail`, `/parcels`）— 邮箱。放不下的购买物、下架和过期的拍品、赢得的竞拍和包裹都会到这里。每件物品属于一张地图：只能在那里领取（在大厅可以看到它在哪等待）。点击 — 领取，漏斗 — 全部领取，便条用右键丢弃。进入服务器时玩家会看到有几件物品在等待。

`/ibmail send <玩家> [便条]` — 在你所在的地图把手中物品寄给某个玩家（离线也可以）。`parcels: false` 关闭包裹。

<a id="auction-admin"></a>
### 管理、全息图和 NPC

| 命令 | 作用 |
|---|---|
| `/ah admin list [玩家]` | 拍品（带编号） |
| `/ah admin remove <id>` | 下架一个拍品：物品退回卖家邮箱，出价退还 |
| `/ah admin clear <玩家>` | 下架某个玩家的所有拍品 |

- **全息图：** `/ibholo create auction` — 地图上的拍品、你的拍品和上限、邮箱；点击 — `/ah`。
- **按钮 / NPC / 其他插件：** 动作 `auction`（市场）或 `mail`（邮箱）：`/ibholo create button auction`、`/ibtrader set <id> action auction`、`/ibe open %player% mail`。
- 拍品和邮箱保存在 `auction-data.yml`；资金记录为 `AUCTION_BUY`、`AUCTION_SELL`、`AUCTION_BID`、`AUCTION_REFUND`、`AUCTION_FEE`。

权限：`ibeconomy.auction`（所有人）— `/ah` 和 `/ibmail`；`ibeconomy.auction.admin`（op）— `/ah admin`。

| 占位符 | 值 |
|---|---|
| `%ibeco_auction_lots%` | 你当前的拍品 |
| `%ibeco_auction_limit%` | 你的拍品上限 |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | 邮箱中的物品 · `true`/`false` |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | 你所在地图的拍品 · 所有地图 |

**在大厅打开其他地图的拍卖行。** `/ah anarchy`、全息图 `/ibholo create auction anarchy`、按钮或 NPC 动作 `auction:anarchy` 可在任何地方打开无政府地图的拍卖行：用无政府地图的钱浏览、购买和出价；买到的物品进入无政府地图的邮箱。上架只能在该地图本身进行。在大厅 `/ah` 会在聊天中显示地图按钮。带地图的全息图显示该地图的拍品（`%ibeco_auction_total_anarchy%`），不带地图 — 全部拍品。

**最佳卖家全息图：** `/ibholo create auction-top anarchy` — 无政府地图本月最佳卖家（已售拍品），点击 — 无政府地图拍卖行。自定义模板中：`{stats:auction-month:5}` 或 `{stats:auction-all:10}`（全部时间）。

→ [设置](CONFIG.zh.md#auction)

<a id="quests"></a>
## 19. 任务

> [!TIP]
> **用鼠标更简单（1.5.7）：** `/ibe editor` → “任务、职业、奖励” → 任务。[逐步说明](#editor-rewards)。

`/quests`（也可 `/tasks`）— 玩家每天从 `game/quests.yml` 的任务池获得 `daily-count`（3）个任务，每周获得 `weekly-count`（2）个。每个玩家有自己的一组；一整天或一整周不变。完成任务立即发奖：在完成任务的地图上发钱、执行命令、给赛季通行证经验。

| 类型 | 计数 | `filter` |
|---|---|---|
| `sell-money` | 通过 `/sell` 赚的钱 | — |
| `sell-items` | 通过 `/sell` 卖出的物品 | — |
| `mine` | 挖到的矿石（会给钱的方块） | 材料，如 `DIAMOND`（任何钻石矿） |
| `kill` | 击杀的生物（会给钱的） | 生物，如 `ZOMBIE` |
| `case-open` | 打开的箱子 | 箱子 id |
| `auction-sell` · `auction-buy` | 在拍卖行卖出 · 买入 | — |
| `casino-play` · `casino-win` | 赌场玩过 · 赢过的局数 | 游戏：`crash`、`mines`… |
| `daily` | 领取每日奖励 | — |
| `chop` · `auction-lot` · `helper` · `job-join` · `clan-join` · `privat-place` · `shop-buy` · `kit` · `menu` · `bank` · `pay` · `order` · `realty` · `map-visit` (1.5.7) | [做什么](#newbie-path) | — |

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
      name: "挖 8 颗钻石"      # 或 lang 中的 {t:键}
      icon: DIAMOND
      maps: [anarchy, survival] # 留空 — 任意地图
      reward:
        money: 400            # 在完成任务的地图
        currency: ""          # "" — quests.currency 或主货币
        xp: 25                # 赛季通行证经验
        commands: ["ibcase givekey %player% rare 1"]
```

- 任务在 `disabled-maps`（大厅）和其 `maps` 之外不计数。
- 菜单显示进度条、奖励和新任务的刷新时间；星形按钮打开[赛季通行证](#season-pass)。
- 全息图 `/ibholo create quests`，按钮或 NPC 动作 `quests`。
- 资金记录为 `QUEST`。权限 `ibeconomy.quests`（所有人）。

| 占位符 | 值 |
|---|---|
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` | 每日任务完成数 · 总数 |
| `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | 每周任务完成数 · 总数 |

**每张地图有自己的任务。** 玩家在每张地图上有独立的任务和进度：无政府地图的任务只在无政府地图计数，钱也发到无政府地图。`quests.maps` — 有任务的地图（留空 — 全部），`disabled-maps` — 没有任务（大厅）。带 `maps:` 的任务只在这些地图出现。`/quests anarchy`、全息图 `/ibholo create quests anarchy` 或动作 `quests:anarchy` 可在大厅打开该地图的任务；在大厅 `/quests` 会给出地图按钮。占位符可在末尾加地图：`%ibeco_quests_daily_done_anarchy%`，`%ibeco_quests_map%` — 地图名称。

**任务达人全息图：** `/ibholo create quests-top anarchy` — 本月在无政府地图完成任务最多的玩家，点击 — 无政府地图的任务。自定义模板中：`{stats:quests-month:5}` 或 `{stats:quests-all:10}`（全部时间）。不带地图时显示全息图所在的地图。

→ [设置](CONFIG.zh.md#quests)

<a id="season-pass"></a>
## 20. 赛季通行证

`/pass`（也可 `/battlepass`）— 任务经验提升通行证等级：每 `xp-per-level`（100）经验升一级。每级有两份奖励：所有人的 **免费** 奖励，以及拥有 `premium-permission` 的玩家的 **高级** 奖励（`group.vip` — VIP 及继承它的所有等级）。一个赛季持续一个月（`reset: monthly`，也可 `weekly` 或 `never`）；之后经验和已领奖励重新开始。

**玩家如何逐步提升通行证：**
1. 在地图上完成任务（`/quests`）：每个任务给予通行证经验（`reward.xp`），带 `quest-xp-multiplier` 的活动给得更多。
2. 每 `xp-per-level` 经验升一级；菜单和全息图显示等级和经验。
3. 打开 `/pass`（或任务菜单里的星星），点击已达到的奖励。免费奖励人人可领，高级奖励需要 `premium-permission`：其他人看到它是锁定的，在赛季内购买等级后仍可领取。
4. 每个奖励每赛季只能领一次。新赛季开始时，经验和已领奖励重新开始。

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

- 奖励：`money` + `currency`（`""` — 主货币）、`commands`（控制台，`%player%`）、`text`（菜单中的显示，支持 `{t:键}` 和 `{key:<箱子>}`）、`icon`。
- 在菜单中点击领取奖励。钱发到哪里取决于 `pass.mode`（见下文）。
- `/pass addxp <玩家> <经验>` — 给予经验（管理员；例如来自商店商品或投票插件）。
- 全息图 `/ibholo create pass`，按钮或 NPC 动作 `pass`。资金记录为 `PASS`。

权限：`ibeconomy.pass`（所有人）、`ibeconomy.pass.admin`（op）。

| 占位符 | 值 |
|---|---|
| `%ibeco_pass_level%` · `%ibeco_pass_max%` | 等级 · 最高等级 |
| `%ibeco_pass_xp%` | 本赛季经验 |
| `%ibeco_pass_season%` | 赛季（`2026-12`） |

**每张地图一个或全服一个**（`pass.mode`）：

- `per-map`（默认）— `pass.maps` 中的每张地图（留空 — 除 `disabled-maps` 外全部）有自己的通行证：自己的经验（只来自该地图的任务）、自己已领的奖励、该地图的钱。只在无政府地图 — `maps: [anarchy]`。地图专属奖励：`map-levels.anarchy.<等级>.free/premium`（否则用通用 `levels`）。
- `server` — 一个通行证：任何地图的任务都给经验；钱发到玩家点击奖励时所在的地图，在大厅则通过聊天按钮选择地图。

`/pass anarchy`、全息图 `/ibholo create pass anarchy` 或动作 `pass:anarchy` 可在大厅打开该地图的通行证。`/pass addxp <玩家> <经验> [地图]` — 不填地图则为玩家当前地图。占位符可在末尾加地图：`%ibeco_pass_level_anarchy%`、`%ibeco_pass_map%`。

<p align="center"><a href="images/gallery/1.4.0-quests-pass-events.png"><img src="images/gallery/1.4.0-quests-pass-events.png" width="720"></a><br><sub>一张地图的任务和赛季通行证 · 菜单和聊天中的活动列表</sub></p>

→ [设置](CONFIG.zh.md#season-pass)

<a id="economy-events"></a>
## 21. 经济活动

按计划进行的活动：在指定的日期和时间段内倍率生效。开始和结束会在聊天中公告。`economy/economy-events.yml` 中的示例默认关闭 — 打开你需要的。

| 活动设置 | 作用 |
|---|---|
| `days` | `[SAT, SUN]`、`[FRI]`… 留空 — 每天 |
| `from` · `to` | `"18:00"` · `"22:00"`（服务器时间；`"22:00"`–`"02:00"` 跨越午夜） |
| `earnings-multiplier` | 生物和矿石收入 ×N |
| `sell-multiplier` | `/sell` 价格 ×N |
| `quest-xp-multiplier` | 任务的通行证经验 ×N |
| `shop-discount` | 捐赠商店折扣 %（取玩家的最大折扣） |
| `casino-edge-minus` | 赌场庄家优势降低这么多 %（“欢乐时光”） |
| `maps` | 只在这些地图；留空 — 所有地图 |

```yaml
# plugins/IBEconomy/economy/economy-events.yml
economy-events:
  list:
    double-weekend:
      enabled: true
      name: "双倍周末"
      days: [SAT, SUN]
      from: "00:00"
      to: "23:59"
      earnings-multiplier: 2
      quest-xp-multiplier: 2
    friday-sale:
      enabled: true
      name: "周五特卖"
      days: [FRI]
      from: "18:00"
      to: "22:00"
      shop-discount: 20
```

全息图 `/ibholo create eco-event` — 进行中的活动及其剩余时间，或下一个活动。

| 占位符 | 值 |
|---|---|
| `%ibeco_event_active%` · `%ibeco_event_on%` | 进行中的活动（没有则为空）· `true`/`false` |
| `%ibeco_event_left%` | 距结束的时间 |
| `%ibeco_event_next%` · `%ibeco_event_next_in%` | 下一个活动 · 距它的时间 |

**活动列表：** `/events`（`/ecoevents`，权限 `ibeconomy.events`）、点击 `eco-event` 全息图或动作 `events` 会显示所有活动：哪个正在进行、剩余多久、日期、时间、地图和加成。`economy-events.click: chat` — 在聊天中，`menu` — 带图标的菜单。

<p align="center"><a href="images/gallery/1.4.0-holograms.png"><img src="images/gallery/1.4.0-holograms.png" width="720"></a><br><sub>全息图：两张地图的拍卖行、赛季通行证、任务、经济活动、本月任务达人和最佳卖家</sub></p>

→ [设置](CONFIG.zh.md#economy-events)

<a id="main-menu"></a>
## 22. 主菜单

`/ibmenu`在一个窗口中打开所有功能：银行、定期存款、转账、记录、商店、拍卖、任务、赛季通行证、赌场、排行、每日奖励、邮件、房产、兑换、悬赏、彩票。顶部显示玩家余额和地图；已关闭功能的按钮会被隐藏。 菜单中还有：保险、共享账户、服务器目标、/sell、活动、地图间转账、邀请、排行奖励、名人堂。

<p align="center"><a href="images/gallery/1.5.2-ibmenu.png"><img src="images/gallery/1.5.2-ibmenu.png" alt="/ibmenu 菜单的两页" width="800"></a><br><sub><code>/ibmenu</code> 菜单的两页</sub></p>

**玩家看到什么**
- **服务器和客户端都是 1.21.6 或更新** —— 真正的 Minecraft 窗口（对话框），按钮分列排列。**转账** 会打开一个带“玩家名”和“金额”输入框以及 **确认** 按钮的表单。不需要资源包。
- **其他玩家** —— 服务器低于 1.21.6、通过 ViaVersion 的旧客户端、基岩版玩家 —— 会看到按钮相同的箱子菜单。带输入框的按钮会把命令放进聊天栏。
- 支持 Paper、Purpur、Folia、Spigot 以及混合端（Youer、Mohist、Arclight）：窗口通过原版 `/dialog` 命令打开。

**功能窗口。** 在 1.21.6+ 上按钮也会打开窗口：**银行**（等级、存款、利息、带金额输入框的存入 / 取出、全部、升级）、**定期存款**（方案、开设 —— 从列表选方案并输入金额、关闭）、**兑换**（从列表选货币对并输入金额）、**彩票**、**保险**、**悬赏**、**共享账户**、**服务器目标**、**每日奖励**、**排行**。`/bank` 也会打开银行窗口。带物品的界面仍是箱子菜单。`menu.dialog-screens: false` —— 使用旧菜单。

**管理员部分** —— `/ibmenu admin` 或底部的 **管理** 按钮（权限 `ibeconomy.menu.admin`，OP 默认拥有）：玩家、发放 / 扣除 / 设置金钱（表单）、玩家记录、国库、全息图、商人、备份、检查更新、重载。每个按钮还需要各自的权限。

**“返回”按钮（1.5.4）。** 每个箱子窗口底部只有一个按钮：逐步回到之前的窗口。用命令或 NPC 打开时，返回本地图主菜单，没有则返回经济菜单。管理窗口返回管理区。关闭：`menu.home-button: false`。

**按钮顺序与分页（1.4.5）。** 没有格子编号：按钮按 `menu.buttons`（以及 `menu.admin.buttons`）中的顺序排列，隐藏的按钮不占位置。想让你的按钮排第三？就把它写在列表第三位。对话窗口显示所有按钮并可滚动。箱子每页显示 28 个按钮（4 行 × 7）；更多时会出现分页：左下角「← 上一页」，右下角「下一页 →」，标题中显示页码。28 个及以下没有箭头。例子：25 个标准按钮 + 5 个自定义 = 30 → 第 1 页 28 个，第 2 页 2 个。

**管理按钮与权限.** 首先需要 `ibeconomy.menu.admin`（没有它就没有 **管理** 按钮，`/ibmenu admin` 也打不开），然后每个按钮各有权限 —— 没有权限就看不到按钮。`ibeconomy.admin` 包含全部（和 OP 一样）。

| 按钮 | 权限 |
|---|---|
| 玩家、备份、检查更新、重载配置 | `ibeconomy.admin` |
| 发放、扣除、设置余额 | `ibeconomy.eco` |
| 玩家记录 | `ibeconomy.eco.history` |
| 国库 | `ibeconomy.treasury` |
| 全息图 | `ibeconomy.holo` |
| 商人 | `ibeconomy.trader.admin` |

示例：只能发放金钱和查看记录的管理员（LuckPerms）：
```
/lp group moder permission set ibeconomy.menu.admin true
/lp group moder permission set ibeconomy.eco true
/lp group moder permission set ibeconomy.eco.history true
```
他能看到 **管理**，里面只有 发放 / 扣除 / 设置余额 和 玩家记录。想自己测试：取消 OP（控制台 `deop <名字>`）再给自己权限。按钮的权限在 `menu.admin.buttons.<按钮>.permission` 中修改。

**自定义按钮** —— 在 `interface/menu.yml` → `menu.buttons`（以及 `menu.admin.buttons`）：
```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  buttons:
    spawn:
      command: "spawn"
      icon: COMPASS
      title: "&a回到出生点"
    gift:
      command: "pay {player} {amount}"
      inputs: [player, amount]
      title: "&d赠送金钱"
```

**仅 VIP 可见的按钮** —— 给按钮加 `permission`（例如 `permission: "group.vip"`，用 LuckPerms 授予：`/lp group vip permission set group.vip true`）：没有该权限的玩家在窗口和箱子菜单中都看不到这个按钮。其他插件的 NPC（Citizens、ZNPCs……）可以用控制台命令 `ibe open %player% menu` 打开菜单。
`action` —— 任意点击动作（与全息图相同），`command` —— 玩家命令，`inputs` —— 窗口输入框。`style: chest` —— 所有人都用箱子菜单。全息图、商人或 NPC 可以用动作 `menu` 打开菜单。资源包可选。

**窗口还是箱子？** 从 1.5.5 起所有菜单都是普通箱子：`menu.style: chest`。想用 Minecraft 对话框窗口（1.21.6+）—— `menu.style: auto`，或 `/ibe editor` → “对话框窗口”。

**只有一个世界的新服务器。** 刚装好插件，只有 `world`：第 9 格的时钟和 `/ibm` 打开大厅菜单，其中的 ANARCHY 和 SURVIVAL 打开这些地图的菜单，`/shop`、`/ibkit`、`/storage`、`/smith` 也能在你的世界使用，方便查看一切。聊天会提示该地图尚不存在。准备好之后：

1. 创建世界，例如 `/mv create survival normal`（Multiverse 插件）。
2. 写入 `config.yml` 的 `world-groups`：`survival: [survival, survival_nether, survival_the_end]`。
3. 地图名称不同 —— 写入 `menus/survival.yml`、`menus/anarchy.yml`、`shops/server-shops.yml` 的 `maps:` 行。
4. `/ibe reload`。此后一切只在各自的地图上生效。

始终只有一个世界？把它写入 `menus/survival.yml` 和生存商店的 `maps`：`maps: [world]`。不需要预览 —— `menu.one-world-preview: false`。

想要更短的命令？设置 `menu.command: menu` 或 `menu.aliases: [menu, m]` —— 这样 `/menu` 也能用（前提是没有其他插件占用）。

→ [设置](CONFIG.zh.md#main-menu)


---

<a id="custom-menus"></a>
## 23. 自定义菜单（替代 DeluxeMenus）

> [!TIP]
> **用鼠标更简单（1.5.7）：** `/ibe editor` → “菜单”。[逐步说明](#editor-menus)。

自定义菜单就是你自己设计的箱子窗口：哪个格子放什么物品、写什么字、点击后做什么。不再需要 DeluxeMenus——**它的文件在这里可以直接使用**。

**存放位置。** `plugins/IBEconomy/menus/` 文件夹。一个文件 = 一个菜单，菜单名 = 文件名：`menus/donate.yml` → 菜单 `donate`。支持子文件夹：`menus/shop/ores.yml` → 菜单 `ores`。1.4.5 首次启动时会生成四个现成菜单：

| 文件 | 内容 | 打开方式 |
|---|---|---|
| `hub.yml` | 大厅菜单：VIRUS、OLD、PARTY GAMES 是示例，请改为你的名称和世界或删除；ANARCHY 和 SURVIVAL 打开[服务器选择](#map-menus)。大厅的时钟可打开。 | `/hubmenu` |
| `shop-example.yml` | 2 页商店示例：矿物、食物、用红宝石购买的物品。 | `/ibmenus open shop-example` |
| `example.yml` | **教程**：每个选项都有英文和俄文注释。从这里开始。 | `/ibexample` |

**现成菜单就是你的模板。** 插件只在 `menus/` 中放一次；之后就是普通文件——随意修改。每次修改后——`/ibmenus reload`。
- **删除按钮**——删掉整个块：按钮名那一行（如 `lottery:`）及其下所有缩进行。
- **移动按钮**——改 `slot:`（0–53，第一行 0–8）。
- **改文字**——用自己的文字替换 `{t:键}`，或在 `lang/<语言>.yml` 中改键的内容。
- **改图标**——`material: DIAMOND` 或 `basehead-...` 头颅。
- **添加按钮**——复制任意按钮，起新名并给空的 `slot`。
- **自己的菜单**——在 `menus/` 新建文件（见下方步骤）或复制 `example.yml`。

**插件如何跟踪现成菜单（`menus/.installed` 文件）。** 这是服务列表，不用动。**未修改**的菜单会随插件更新自动替换；**修改过**的不再被动；**删除**的不会再出现。恢复出厂版本：删除菜单文件及其在 `.installed` 中的那一行，然后 `/ibmenus reload`。

**菜单和按钮权限（LuckPerms 或任意权限插件）。**
- **整个菜单**——在菜单文件中写 `permission: menu.vip`：只有拥有该权限的玩家能打开（`/lp group vip permission set menu.vip true`）。`permission-message`——自定义拒绝文字。
- **单个按钮**——按钮上的 `permission:`：仅有权限者可见。加 `!` 则相反，仅 **没有** 权限者可见。
- **条件**——按金钱、物品、经验、占位符决定按钮显示、点击或打开菜单。
- 管理员可用 `/ibmenus open <菜单> [玩家]` 打开任意菜单（`ibeconomy.menus.admin`）。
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

**命令**

| 命令 | 作用 | 权限 |
|---|---|---|
| `/ibmenus open <菜单>` | 为自己打开菜单 | 菜单自身的 `permission:` |
| `/ibmenus open <菜单> <玩家>` | 为玩家打开菜单（控制台、其他插件的 NPC） | `ibeconomy.menus.admin` |
| `/ibmenus list` | 菜单及其命令列表 | `ibeconomy.menus.admin` |
| `/ibmenus reload` | 编辑后重新加载文件（并注册新命令） | `ibeconomy.menus.admin` |

全息图、商人 NPC、`/ibmenu` 按钮：动作 `open:<菜单>`——例如 `/ibholo set welcome click open:hub`、`/ibtrader set bob action open:donate`。Citizens NPC：控制台命令 `ibmenus open donate %player%`。

**第 1 步：空菜单。** 创建 `menus/donate.yml`：
```yaml
command: donate            # /donate opens the menu (a list works too: [donate, d])
title: "&6&lDonate"        # window title: &colours, &#FF8800, <gradient:#ff0000:#ffff00>text</gradient>
rows: 3                    # 1-6 rows (or size: 27)
frame: ORANGE_STAINED_GLASS_PANE   # a frame around the edges (or "" — none)
items: {}
```
输入 `/ibmenus reload`，然后 `/donate`——会打开一个带边框的空窗口。

**第 2 步：按钮。** 格子从 0 开始计数：第一行 0–8，第二行 9–17，第三行 18–26，依此类推直到 53。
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
红宝石不够时，玩家会收到提示，什么都不会执行。

**不同的点击。** 在 `actions:` 中可设置 `left`（左键）、`right`（右键）、`shift-left`、`shift-right`、`middle`（中键）和 `any`（其他所有）：
```yaml
  warp:
    slot: 11
    material: COMPASS
    name: "&aTeleports"
    actions:
      left: ["[player] spawn", "[close]"]
      right: ["[open] warps"]
```

**所有动作**

| 动作 | 作用 |
|---|---|
| `[player] 命令` | 以玩家身份执行命令 |
| `[console] 命令` | 以控制台执行命令（`%player%` 为玩家名） |
| `[message] 文本` · `[broadcast] 文本` | 发给玩家 · 发给所有人 |
| `[actionbar] 文本` · `[title] 标题;副标题` | 快捷栏上方文字 · 屏幕标题 |
| `[sound] 声音 [音量] [音调]` | 播放声音（`UI_BUTTON_CLICK`、`ENTITY_PLAYER_LEVELUP`……） |
| `[open] 菜单` | 打开另一个菜单（等同 DeluxeMenus 的 `[openguimenu]`） |
| `[back]` | 返回上一个菜单 |
| `[next-page]` · `[prev-page]` | 下一页 · 上一页 |
| `[close]` · `[refresh]` | 关闭 · 重绘（刷新余额） |
| `[action] 动作` | 任意 IB Economy 动作：`bank`、`pay`、`history`、`auction`、`mail`、`jobs`、`boosters`、`daily`、`quests`、`pass`、`top`、`casino:crash`、`case:donate`、`trader:<id>`、`job:<职业>`、`menu`…… |
| `[takemoney] 500 [货币] [地图]` · `[givemoney] 500 [货币] [地图]` | 扣钱 · 给钱（不写货币为主货币，不写地图为玩家所在地图） |
| `[giveexp] 100` · `[takeexp] 5L` | 经验（`L` 表示等级） |
| `[chat] 文本` | 让玩家在聊天中发言 |

动作前可以加 `<delay=20>`（等待 20 tick = 1 秒）和 `<chance=50>`（50% 概率执行）：`"<delay=40><chance=10>[givemoney] 1000"`。

**占位符。** 名称、描述和动作中可用 `%player%` 及任意 PlaceholderAPI 占位符。我们的 `%ibeco_…%` **即使没有 PlaceholderAPI 也能用**：`%ibeco_balances%`、`%ibeco_balance_rubies_formatted%`、`%ibeco_daily_streak%`、`%ibeco_jobs%`、`%ibeco_booster%`……`{t:键}` 文本来自玩家语言的 `lang/<语言>.yml`——一个菜单同时支持 10 种语言。`update-interval: 10`——每 10 秒重绘窗口。

**物品与头颅**
- `material: DIAMOND`——任意物品；`amount: 16`——数量。
- `head-self`——玩家自己的头颅**带皮肤**（离线服务器也可以），`head-Notch`——按玩家名，`basehead-<base64>`——来自头颅网站（minecraft-heads.com 的「Value」字段），`texture-<id>`——按纹理 id。
- `enchantments: ["sharpness;5"]`、`glow: true`、`hide-attributes: true`、`hide-flags: true`、`model-data: 1001`（资源包 CustomModelData）、`item-model: "mypack:coin"`（1.21.4+）。
- `slots: [0, 8, "45-53"]`——一个图标放在多个格子（边框、条纹）。

**谁能看到按钮**
- `permission: group.vip`——有权限才显示；`permission: "!group.vip"`——**没有**权限才显示（例如购买后消失的「购买 VIP」按钮）。
- `feature: jobs`——仅当该 IB Economy 功能在 config.yml 中开启时显示。
- 同一格两个图标——显示第一个符合条件的，顺序由 `priority` 决定（越小越优先）。参见 `example.yml` 中的 `daily-ready` 和 `daily-wait`。

**条件（同 DeluxeMenus）。** `view-requirement`——是否显示图标，`click-requirement`（或 `left-click-requirement`……）——能否点击，`open-requirement`——能否打开菜单：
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
类型：`has permission`、`has money`（`amount`、`currency`）、`has item`（`material`、`amount`）、`has exp`（`amount`、`level: true`）、`string equals`、`string equals ignorecase`、`string contains`、`regex matches`、比较 `>=` `<=` `==` `!=` `>` `<`（字段 `input` 和 `output`）。类型前加 `!` 表示取反：`"!has permission"`。`deny-commands`——失败时，`success-commands`——成功时，`optional: true`，`minimum-requirements: 2`。

**商店商品。** 带 `shop:` 的图标自动成为商品——价格说明会自动加到描述里：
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
左键——买 1 个，Shift+左键——买一组（`stack`，默认 64），右键——卖 1 个，Shift+右键——卖一组，中键——卖出背包里**全部**该物品。`buy: 0`——不出售，`sell: 0`——不收购。钱来自玩家所在地图（分地图货币）或共享余额（红宝石）。带名字或附魔的物品不收购。

**浮动价格**（interface/custom-menus.yml 中 `custom-menus.dynamic-prices.enabled: true`）：每买入 `step`（64）个，价格上涨 `change-percent`（5%），最高 `max-percent`（200%）；每卖出 64 个下降，最低 `min-percent`（50%）。每小时按 `recover-percent-per-hour`（10%）恢复。描述中显示「▲ 价格 +10%（需求旺）」。`per-map: true`——每张地图价格独立。

**分页。** 图标设 `page: 2` 即在第 2 页，`page: 0`——每页都显示。翻页按钮使用 `[prev-page]` 和 `[next-page]`。标题中可用 `{page}` 和 `{pages}`。现成示例——`shop-example.yml`。

**从 DeluxeMenus 迁移——3 步**
1. 把 `plugins/DeluxeMenus/gui_menus/` 里的文件复制到 `plugins/IBEconomy/menus/`。
2. 删除 DeluxeMenus（否则两者会争夺相同命令），重启（或 `/ibmenus reload`）。
3. 用原来的命令（`open_command`）打开菜单。支持：`menu_title`、`open_command`、`size`、`items`、`material`（及 `basehead-`）、`slot`/`slots`、`display_name`、`lore`、`left_click_commands`、`right_click_commands`、`shift_*`、`middle_click_commands`、`*_requirement`、`view_requirement`、`open_requirement`、`priority`、`[player]`、`[console]`、`[message]`、`[openguimenu]`、`[close]`、`[refresh]`、`[sound]`、`[takemoney]`、`[givemoney]`、`<delay=>`。自 1.4.6 起 `args` 和 `[connect]` 也可用。不支持：只有 `javascript` 条件——请改用普通条件。建议：用 `[takemoney]`/`[console] give`/`checkitem` 做的「收购」商品改成 `shop: {buy, sell}`——1 行代替 60 行。

**无需 NPC 的收购商。** 动作 `trader:<模板>` 可直接从菜单打开商人模板的商店，无需 NPC，按玩家所在地图结算：`[action] trader:ore-buyer`、`trader:farmer`、`trader:fisher`、`trader:hunter`、`trader:lumberjack`、`trader:blacksmith`。价格和商品来自 `shops/traders-templates.yml`。

**返回、命令检查与现成菜单更新。** `[back]` 返回来源菜单，翻页后也一样；用命令打开的菜单则返回主菜单 (地图菜单或经济菜单)。条件 `type: has command` + `command: hub` 仅在服务器有该命令时显示按钮——例如仅在存在 `/warp` 时显示传送点按钮。

**无需其他插件的出生点、大厅和世界。** `[action] spawn`——有 `/spawn` 命令（CMI、EssentialsX）就用它，否则传送到当前世界出生点（用 `/setworldspawn` 设置）。`[action] hub`——有 `/hub` 就用它，否则传送到 `menu.hub-world` 中的世界（默认 `hub`，不区分大小写）。`[action] world:survival`——前往任意世界；`hub.yml` 的世界按钮即如此。按钮命令不存在时，管理员会在聊天中看到提示。未修改的现成菜单会随插件更新；修改或删除的不会被动。`example` 与 `shop-example` 仅对管理员开放（`ibeconomy.menus.admin`）。

**菜单参数（1.4.6）——一个菜单代替十个。** 参数是玩家在菜单命令后输入的词。它会替换菜单中的 `{名称}`：窗口标题、按钮名称和描述、动作和条件。一个文件即可服务多个相同的菜单：`/shop ore-buyer`、`/shop farmer`。
- `args: [category]`——参数名列表。`/shop farmer` → `{category}` = `farmer`。
- 多个参数：`args: [target, amount]` → `/gift Steve 100`。最后一个参数取该行剩余部分。
- 词数不够——玩家会看到正确用法；`args-usage-message`——自定义提示。
- 带参数打开：其他菜单中的 `[open] shop farmer`、全息图或 NPC 上的 `open:shop farmer`、菜单物品的 `open: shop farmer`、`/ibmenus open shop <玩家|-> farmer`。
- 翻页和 `[back]` 会记住参数。不要把参数命名为 `player`——`{player}` 已表示玩家名。
- **注意：** 玩家可以输入任何内容。只在管理员菜单中把参数放进 `[console]`，或用条件（`regex matches`）检查。

示例 1——一个商店对应所有收购商：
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

示例 2——带两个参数的菜单（仅管理员）：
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

**前往网络中的其他服务器（1.4.6）。** 菜单中的 `[connect] lobby`（或全息图、NPC、菜单物品上的 `connect:lobby` 动作）会把玩家送到 BungeeCord 或 Velocity 网络中的 `lobby` 服务器。无需任何设置。

**示例：出生点打开菜单的 NPC。** 出生点周围三个 NPC：僵尸打开传送点菜单（`menus/warps.yml`），苦力怕打开主菜单（`main`），村民打开商店（`menus/shop.yml`）。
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
- 站在 NPC 的位置并面向出生点中心——NPC 会朝同一方向。`look off`——不随玩家转头。
- 移动：`/ibtrader move <id>`。多余提示——`/ibtrader set <id> hint off`。
- 玩家皮肤 NPC——用 Citizens 或 FancyNpcs，点击命令 `ibmenus open shop <p>` (Citizens; FancyNpcs: `{player}`)。
- 用全息图代替 NPC：`/ibholo set <名称> click open:shop`；点击领礼包：`action kit:daily`。

**Bedrock。** Bedrock 玩家（Geyser）会以带按钮的表单形式看到同样的菜单。

**经济一个菜单，每张地图一个菜单。** 从 1.5.4 起不再有公共“主菜单”（`menus/main.yml`）。`/ibmenu` — 全部经济功能。`/ibm` — 你所在地图的菜单（无政府、生存或带 `hand-item: true` 的自定义菜单）；没有则打开大厅菜单。旧的 `main.yml` 在 `menus/before-1.5.4/`：想恢复就换个名字（如 `my.yml`）移回 `menus/`，并在 `config.yml` 写 `home-menu: my`。带 `[open] main` 的按钮仍然有效：打开地图菜单或大厅菜单。

**只在某些世界显示的按钮。** 按钮写 `worlds: [anarchy, anarchy_nether]` — 只在那里可见；`if-world: anarchy_hub` — 仅当存在该世界时可见。两个按钮可以共用一格：`priority` 小的优先。`[action] world:anarchy_hub 5` — 站立 5 秒后传送；移动或受伤则取消。

**大厅与金钱。** 在无收入地图（`no-income-maps`，通常是大厅）菜单不会发放该地图的货币：未指定地图的 `[givemoney]` 和出售 `shop:` 商品会提示「此处无法赚钱」。指定地图发放：`[givemoney] 100 dollars virus`。

**按玩家语言显示名称。** 在菜单中写 `{t:键}`——文本来自 `lang/<语言>.yml`。现成的键：`cmx-main`、`cmx-classic`、`cmx-title-modes`、`cmx-title-hub`、`cmx-title-survival`、`cmx-title-anarchy`、`cmx-title-map`、`cmx-title-warps`、`cmx-shop`、`cmx-spawn`、`cmx-hub`、`cmx-rtp`、`cmx-go-world`、`cmx-click-go`、`cmx-back`、`cmx-close`……（完整列表见 `lang/zh.yml` 末尾的 `cmx-` 行）。

→ [设置](CONFIG.zh.md#custom-menus)

<a id="jobs"></a>
## 24. 职业

> [!TIP]
> **用鼠标更简单（1.5.7）：** `/ibe editor` → “任务、职业、奖励” → 职业。[逐步说明](#editor-rewards)。

玩家入职后，正常游戏即可获得金钱和职业经验：砍树、挖矿、收割、打猎、钓鱼。等级越高，报酬越高。

**内置职业**

| 职业 | 付费项目 | 示例 |
|---|---|---|
| 伐木工（`woodcutter`） | 破坏原木、菌柄、木头 | 橡木 1.5$ |
| 矿工（`miner`） | 石头、深板岩、所有矿石 | 钻石矿 20$，深层钻石矿 25$，远古残骸 50$ |
| 农夫（`farmer`） | 收割**成熟**作物：小麦、胡萝卜、马铃薯、甜菜、下界疣、可可、南瓜、西瓜、甘蔗 | 南瓜 1.5$ |
| 猎人（`hunter`） | 击杀敌对生物 | 末影人 8$，唤魔者 25$，其他 1$ |
| 渔夫（`fisher`） | 用钓竿钓鱼 | 热带鱼 12$ |
| 建筑工（`builder`）(1.5.4) | 用木板、砖、玻璃和混凝土建造。 同一位置只付一次。 | `BRICKS` 0.3$ |
| 挖土工（`terraformer`）(1.5.4) | 挖掘泥土、沙子、沙砾和黏土。 | `CLAY` 0.6$ |
| 武器匠（`weaponsmith`）(1.5.4) | 制作剑、弓、工具和盔甲。 | `DIAMOND_SWORD` 12$ |
| 附魔师（`enchanter`）(1.5.4) | 在附魔台上附魔物品。 所需等级越高，报酬越多。 | 1 级 0.4$ |

**玩家如何入职**
- `/jobs`——职业菜单：报酬和你的等级。**左键**——入职，对自己的职业**右键**——辞职。
- `/jobs join miner`、`/jobs quit miner`。
- **通过 NPC。** 管理员站在原地放置雇主：`/ibtrader create forester job-woodcutter`（还有 `job-miner`、`job-farmer`、`job-hunter`、`job-fisher`、`job-builder`、`job-terraformer`、`job-weaponsmith`、`job-enchanter`）。玩家点击 NPC——入职。再次点击——显示等级和「6 秒内再次点击即可辞职」。`/ibtrader create jobs job-center`——「职业介绍所」，打开所有职业的菜单。自己的 NPC：`/ibtrader set <id> action job:farmer`。

**金钱与等级**
- 金钱为 `jobs.currency` 货币（留空为主货币），发放到玩家工作所在地图。每分钟以一条历史记录结算一次（退出时也结算），快捷栏上方显示 `矿工 +20$ | 经验 120/300`。
- 经验：每 1$ 报酬获得 `xp-per-money` 经验。升到 2 级需要 `xp-base`（100），之后为 `xp-base × 等级^xp-power`。上限 `max-level`（50）。
- 每级增加 **+5%** 报酬（`level-bonus-percent`）：11 级矿工多赚 50%。
- 升级奖励为命令：
```yaml
# plugins/IBEconomy/game/jobs.yml
jobs:
  list:
    miner:
      level-commands:
        10: ["give %player% diamond_pickaxe 1", "broadcast %player% is a level 10 miner!"]
        25: ["lp user %player% permission set kits.miner true"]
```
- 加成（`applies-to: jobs`）和「金钱 ×2」活动同样作用于职业。

**限制与保护**
- `max-jobs: 1`——同时可有的职业数；按权限增加：`max-jobs-permissions: {ibeconomy.jobs.vip: 2}`。
- `rejoin-cooldown-minutes: 30`——辞职后 30 分钟才能入职新职业。
- `keep-level: true`——辞职后回来等级保留。
- 不付费：玩家放置的方块、未成熟作物、刷怪笼和刷怪蛋生物、创造模式、`disabled-maps` 中的地图（大厅）。

**自定义职业**——加入 `jobs.list`：
```yaml
    builder:
      name: "&e&lBuilder"
      description: "&7Place blocks — get money"
      icon: BRICKS
      place:
        "*": 0.05          # any block
        "*_CONCRETE": 0.2  # any concrete
```
工作类型：`break`、`harvest`、`kill`、`fish`、`place`。键为物品/方块/生物；`*_LOG` 为通配，`*` 为其他所有。

占位符：`%ibeco_jobs%`、`%ibeco_job_miner_level%`、`%ibeco_job_miner%`（true/false）。

→ [设置](CONFIG.zh.md#jobs)

<a id="boosters"></a>
## 25. 加成

加成就是「30 分钟内收益 ×2」。作用于刷怪/挖矿收入、`/sell` 和职业（`applies-to: [earnings, sell, jobs]`）。

**玩家：** `/booster`——菜单：当前生效的加成、所有加成的价格和时长，点击购买。`/booster buy x2`。

**现成加成：**

| id | 倍率 | 时长 | 价格 |
|---|---|---|---|
| `x1_5` | ×1.5 | 30 分钟 | 5000 普通货币 |
| `x2` | ×2 | 30 分钟 | 15000 普通货币 |
| `x2-rubies` | ×2 | 60 分钟 | 30 红宝石 |

**自定义加成**——在 `boosters.list` 中：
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
**规则：** 再次购买相同倍率——时长叠加；更大的——替换；更大的生效期间不能买更小的。`stack: true`——个人与全服相乘（×2 × ×2 = ×4），`false`——取较大者。`to-treasury: true`——加成收入进入国库。

**管理员：** `/booster give <玩家> <id> [分钟]`——发放（投票奖励、赞助），`/booster clear <玩家>`——移除。

占位符：`%ibeco_booster%`、`%ibeco_booster_left%`、`%ibeco_booster_global%`、`%ibeco_booster_global_left%`、`%ibeco_booster_total%`。全息图、NPC、按钮：动作 `boosters`。

→ [设置](CONFIG.zh.md#boosters)

<a id="top-statues"></a>
## 26. 排行雕像

带有最富玩家皮肤的盔甲架，并显示名次、名字、金额。排行变化时自动更新。

**放置三座雕像的领奖台**
1. 站在**第 1 名**的位置，**面向玩家走来的方向**（雕像会朝同一方向）。
2. 输入 `/ibstatue podium spawn`。
3. 出现三座雕像：第 1 名在你站的位置（金甲），第 2 名在其左侧（铁甲），第 3 名在右侧（青铜），以正面观看为准。间距——`podium-spacing`（2 格），各自高度——`podium-heights: [0.5, 0.25, 0]`。

**其他命令**（权限 `ibeconomy.statues.admin`）

| 命令 | 作用 |
|---|---|
| `/ibstatue podium <名称> [货币] [地图\|-] [stand\|head]` | 一次放三座（`<名称>-1`、`-2`、`-3`） |
| `/ibstatue set <名称> <名次> [货币] [地图\|-] [stand\|head]` | 任意名次的一座雕像：`/ibstatue set fourth 4` |
| `/ibstatue move <名称>` | 把雕像移到你站的位置 |
| `/ibstatue remove <名称>` | 移除雕像（领奖台——三座都移除） |
| `/ibstatue list` · `/ibstatue update` | 列表 · 立即更新 |

示例：`/ibstatue podium rich rubies`——红宝石排行；`/ibstatue podium anarchy dollars anarchy`——即使雕像在大厅也显示无政府地图的美元排行；`/ibstatue podium heads - - head`——用大头颅代替盔甲架。

**外观**（holograms/top-statues.yml 中的 `top-statues`）：`style: stand` 或 `head`（`head-scale`），`armor: false`——不穿盔甲，`lines`——文字（`{color}`、`{place}`、`{name}`、`{amount}`、`{currency}`、`{map}`），`colors`——各名次颜色。皮肤来自 `heads.yml`——玩家进服时插件会记住皮肤，因此离线服务器也能显示真实面孔。空名次显示骷髅头和「暂无」。

**大厅里的雕像。** 在没有自己货币的地图（大厅）需指定显示哪张地图的排行：`/ibstatue podium spawn dollars virus`。不写地图时命令会列出地图。

**领奖台数量不限，任何地图都可以。** 每组三座雕像有自己的名称；新建的永远不会移除旧的（和全息图一样）。最简单是不写名称：`/ibstatue podium`——名称和货币取自你所在的地图。在大厅中指定要显示哪张地图，并用 `-` 代替名称：`/ibstatue podium - dollars virus`、`/ibstatue podium - dollars old`。名称已被占用——新雕像会加编号（`virus_2`），旧的保持原位；插件会告知新名称。移动：`/ibstatue move <名称>`；删除：`/ibstatue remove <名称>`；列表：`/ibstatue list`。

<a id="whole-server"></a>
**一次统计所有地图的雕像和排行（1.5.7）。** “放置排行雕像”和“放置全息图或按钮”窗口顶部的地图按钮依次切换：你所在的地方 → **整个服务器** → 每张地图。在大厅会直接选中“整个服务器”。

- **整个服务器：** 各地图的美元相加，击杀、在线时间和公会也一样。只能显示单张地图的（地图金库、市场价格、头奖……）会变灰：请为它选择一张地图。
- **你所在的地方**（在大厅）：那里不存在的会变灰，例如美元。
- **红宝石**以及全服共用一个余额的货币（`per-world-group: false`）始终显示整个服务器，无论雕像放在哪里。
- **雕像已经放好：** `/ibe editor` → “排行雕像” → 点击它 → 地图。整个领奖台一起更改。
- 用命令：`/ibstatue podium rich dollars all`。

→ [设置](CONFIG.zh.md#top-statues)


---

<a id="menu-items"></a>
## 27. 菜单物品（替代 ItemJoin）

> [!TIP]
> **用鼠标更简单（1.5.7）：** `/ibe editor` → “菜单” → “手中的菜单物品”。[逐步说明](#editor-menus)。

IB Economy 会自己给玩家一个快捷栏物品，用来打开菜单——就像 ItemJoin 插件。每张地图都可以有自己的物品：大厅里的时钟打开大厅菜单，生存服打开生存菜单，无政府服打开无政府菜单。右键、左键或在背包中点击都能打开菜单。之后可以删除 ItemJoin。

**开箱即用，无需设置**
- 在 `hub`、`lobby`、`spawn` 世界，玩家快捷栏最后一格（第 9 格）有 **「大厅菜单」** 时钟——打开 `menus/hub.yml`（`/hubmenu`）。
- 无政府地图上是 **“无政府”** 时钟，生存地图上是 **“生存”** 时钟（1.5.4）：打开 `menus/anarchy.yml` 和 `menus/survival.yml`。更新时会自动添加或切换；你其他地图的物品不受影响。
- 其他所有世界 — 时钟，打开大厅菜单。
- **发放时机：** 进入、切换世界和重生后。玩家已有该物品时不会再发第二个：它留在玩家放的位置，任何地图、死亡后也一样。
- **可以移动：** 在自己的背包内。不能放进箱子、工作台、物品展示框，也不能放置。在背包中右键打开菜单。
- **Q 键隐藏** —— 手持或在背包中：物品消失，格子空出，地上不会掉落任何东西。仍可用 `/ibm` 打开菜单，每次进入地图时物品会自动回来（1.5.6）。
- **第 9 格被占用？** 放到任意空格。没有空格时玩家的物品不受影响：只有该玩家在聊天中收到一条提示，一旦有空格，物品会自动出现（1.5.6）。
- 名称和描述使用玩家的语言（`{t:键}`）。

`interface/menu-items.yml` 中是这样写的（升级到 1.4.5 时 `menu-items` 段会自动添加）：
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

**第 1 步：查出世界名.** 物品绑定的是 **世界**，不是 IB Economy 的地图。世界名就是它的文件夹名（`hub`、`world`、`survival_nether`……）。查看方式：`/mv list`（Multiverse）、服务器文件夹，或点一个不存在的世界按钮——插件会列出全部世界。一张地图通常有 3 个世界：普通、`_nether`、`_the_end`——三个都写上。自 1.5.4 起写地图名即可：`worlds: [anarchy]` 也包含它的下界、末地和大厅。

**第 2 步：每张地图一个物品.** 下面是有大厅、生存和无政府的服务器示例。每个物品是 `items:` 下的一个块，块名随意。`survival` 和 `anarchy` 菜单是 `menus/` 中的现成文件。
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
保存后输入 `/ibe reload`（或重启）——玩家立刻获得新物品。

**插件如何选择物品**
- 对每个格子，先找 `worlds` 中直接写了玩家所在世界的物品。
- 没有的话，取同一格子 `worlds: ["*"]` 的物品。所以 `"*"` 表示「其他所有世界」。
- `except-worlds`——这些世界永远不发。
- 不同格子的物品互不影响。
- 切换世界——旧物品被收回，发放新世界的物品。

**单个物品的设置（`menu-items.items.<名称>`）**

| 设置 | 作用 |
|---|---|
| `worlds` | 发放的世界；`"*"`——其他世界 |
| `except-worlds` | 不发放的世界 |
| `slot` | 0–8 快捷栏（8 为最后一格），9–35 背包 |
| `material` | `NETHER_STAR`、`COMPASS`、`CLOCK`…… |
| `name` · `lore` | 名称与描述：`&` 颜色、`&#FF8800`、`{t:键}`、占位符 |
| `glow` · `model-data` | 发光 · 资源包 CustomModelData |
| `open` | 打开哪个菜单：`menus/` 中的文件名，不带 `.yml` |
| `action` | 代替 `open`——任意动作：`menu`、`jobs`、`bank`、`"command: spawn"`、`world:survival` |
| `permission` | 仅拥有此权限者获得 |
| `enabled` | `false`——暂时关闭 |

**通用设置（`menu-items`）**

| 设置 | 默认 | 作用 |
|---|---|---|
| `enabled` | `true` | 开/关 |
| `give-on` | `[join, world-change, respawn]` | 何时发放 |
| `delay-ticks` | `4` | 进入后延迟（20 = 1 秒） |
| `held-slot` | `-1` | 发放后选中的格子（`-1` 不动） |
| `protect` | `true` | 不能放进箱子或放置；死亡不丢失 |
| `movable` | `true` | 可在自己的背包内移动；`false` —— 始终在固定格子 |
| `hide-on-drop` | `true` | Q 键隐藏物品，地上不掉落；`false` —— 无法丢弃 |
| `hidden-until` | `world-change` | 隐藏的物品何时回来：`world-change` —— 每次进入地图时，`join` —— 仅在下次进入服务器时 (1.5.6) |
| `left-click` | `true` | 左键也能打开 |
| `open-from-inventory` | `true` | 在背包中右键点击物品打开菜单（`movable: false` —— 任意点击） |
| `replace-old-items` | `true` | 替换该格中 ItemJoin 的旧物品 |
| `disabled-gamemodes` | `[SPECTATOR]` | 不发放的游戏模式 |

**更多示例（加到 `items:` 下）.** 带传送点命令的指南针、仅 VIP 的箱子、除活动世界外到处都有的经济菜单金锭：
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

**替代了 ItemJoin 的哪些功能。** 菜单物品完全替代（本节）。留在玩家身上的普通物品（首次进入礼包、每日礼物）——自 1.4.6 起见[进入礼包](#join-kits)。**不替代：** 冷却及 ItemJoin 的少见功能。

**从 ItemJoin 迁移——逐步说明**
1. 打开 `plugins/ItemJoin/items.yml`，按下表为每个物品在 `menu-items.items` 中建一个块。
2. 把 ItemJoin 打开的菜单（DeluxeMenus）复制到 `plugins/IBEconomy/menus/`——原样可用。
3. 删除 ItemJoin 并重启。玩家背包里的旧星星会自动替换（`replace-old-items`）。

对应关系：`id` → `material`；`slot` → `slot`；`name` → `name`；`lore` → `lore`；`enabled-worlds` → `worlds`；打开菜单命令的 `interact` → `open: <菜单>`；其他命令 → `action: "command: <命令>"`；`permission-node` → `permission`；`itemflags`——已默认开启（`protect: true`）。

ItemJoin 中的写法 → IB Economy 中的写法：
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

**常见问题**
- **物品没出现。** 检查 `worlds` 中的世界名、`menu-items.enabled: true`，然后输入 `/ibe reload`。旁观者不发放。
- **该格已有玩家物品。** 不会动它——物品放到第一个空格。
- **菜单打不开。** `open` 中的名称须与 `menus/` 中的文件名一致。列表：`/ibmenus list`。
- **同一世界两个物品。** 用不同的 `slot`。
- **某个世界不要。** 把世界加入 `except-worlds`。
- **全部关闭。** `menu-items.enabled: false`。

→ [设置](CONFIG.zh.md#menu-items)


---

<a id="join-kits"></a>
## 28. 礼包：进入时、命令和点击领取

**留在玩家身上**的普通物品：新手、每日、VIP、付费礼包。礼包放在单独的文件 `plugins/IBEconomy/game/kits.yml` 中（每项设置都有说明，附 4 个关闭的示例）。`config.yml`（`join-kits`）只保留通用开关。修改后——`/ibkits reload`。

**领取礼包的三种方式**
- **进入时自动发放**——`on-join: true`。
- **命令** `/ibkit <礼包>`；`/ibkit`——列表和等待时间。权限 `ibeconomy.kit`。
- **点击**全息图、NPC 或菜单按钮——动作 `kit:<礼包>`（`/ibholo set welcome click kit:daily`）。

**礼包设置**
- `repeat-hours`——冷却：`0`——一次，`24`——每天，`-1`——不限。
- `per-map`——每张地图分别计。
- `price` + `currency`——价格（玩家所在地图的钱，进入国库）。
- `permission`、`worlds`、`except-worlds`、`on-join`、`claim`。
- `items`——写法同菜单按钮，另有皮革盔甲的 `color` 和 `unbreakable`。
- `actions`、`message`。标记存于插件数据库。

**`game/kits.yml` 示例**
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

**倒计时占位符.** `%ibeco_kit_<礼包>%`——剩余时间、「可领取」或「已领取」；`%ibeco_kit_<礼包>_ready%`——true/false。全息图示例：
```yaml
# a hologram: click — the kit, the last line — the countdown
click: kit:daily
text:
- '&b{t:hs-kit-click}'
- '%ibeco_kit_daily%'
- '&#F0B318{t:hs-kit-buy} - /ibkit daily-pay'
```

**从 CMI 礼包迁移**
1. `/ibkits import cmi`——自动找到 `plugins/CMI/Kits`（或 `/ibkits import cmi <路径>`）。
2. 每个 CMI 礼包都会成为礼包：物品、附魔、颜色、`Delay` → `repeat-hours`、`MoneyCost` → `price`、权限、命令 → 动作。
3. 已存在的不会被覆盖；替换——`overwrite`。
4. 全息图中：`command:kit startib` → `kit:startib`，`%cmi_user_kitcd_startib%` → `%ibeco_kit_startib%`，`/kit startpay` → `/ibkit startpay`。

**管理员命令（`ibeconomy.kits.admin`）**
- `/ibkits list`、`/ibkits reload`。
- `/ibkits give <玩家> <礼包>`。
- `/ibkits reset <玩家> <礼包>`。
- `/ibkits import cmi [文件] [overwrite]`。

**从 1.4.6 升级。** `config.yml` 中的礼包（`join-kits.kits`）会在 1.4.7 首次启动时自动移到 `game/kits.yml`。

→ [设置](CONFIG.zh.md#join-kits)

<a id="setup-wizard"></a>
## 29. 设置向导：`/ibe setup`

<p align="center"><img src="images/gallery/1.5.0-setup-editor.png" alt="设置向导、游戏内编辑器、功能开关、礼包、付费命令（1.5.0）" width="800"></p>

插件的设置很多，但开始使用时不必全部读完。**向导在一个窗口里提出七个问题**，用鼠标回答即可。

| 序号 | 问题 | 答案 | 写入的设置 |
|---|---|---|---|
| 1 | 货币 | $ 美元、€ 欧元、₽、₴、硬币或自定义（右键） | `currencies/dollars.yml` 中的名称和符号 |
| 2 | 新玩家资金 | 0、100、500、1000、5000 或自定义 | `starting-balance` |
| 3 | 余额 | 全服共用 / 每个地图独立 | `per-world-group`；世界会自动分组为地图 |
| 4 | 税收 | 无 / 轻（转账 2%）/ 严（5% + 所得税和财富税） | `pay.tax-percent`、`income-tax`、`wealth-tax` |
| 5 | 大厅 | 哪个世界是大厅，或没有大厅 | `no-income-maps`：那里不能赚钱 |
| 6 | 语言 | 各用各的（跟随玩家的 Minecraft）/ 10 种语言之一，全服统一 | `use-player-language`、`language` |
| 7 | 功能 | 60 多项功能的列表，每项都有说明：点击即可开启或关闭。赌场、拍卖行、职业、死亡掉钱…… | 所选功能的 `enabled`；若 `death-loss.maps` 中的地图都不存在，则在所有地图掉钱 |

**很安全：**
- 按下**「完成」**之前什么都不会改变；**「取消」**不做任何修改；
- 功能列表在单独的窗口中打开：选择会被记住，**「返回」**回到问题，只有点**「完成」**后才写入（在 `/ibe editor` 中开关立即生效）；
- 每个问题默认是**「保持不变」**，跳过的问题保留原设置；
- 写入前会把 `config.yml` 和货币文件复制到 `backups/setup-<日期>/`；
- 如果玩家已经有钱，第 3 题会锁定：切换后余额会看起来像丢失了。

**示例。** 新服务器有 `hub`、`survival`、`survival_nether`、`survival_the_end` 四个世界。答案：3 — 每个地图独立，5 — `hub`。点「完成」后配置为：

```yaml
world-groups:
  hub_group: ["hub"]
  survival_group: ["survival", "survival_nether", "survival_the_end"]
no-income-maps: ["hub"]
```

**每个地图独立余额如何运作。** 服务器有 Survival 和 Anarchy，各自有下界和末地。选择「每个地图独立」并点「完成」，插件会查看世界并写入：

```yaml
world-groups:
  survival_group: ["survival", "survival_nether", "survival_the_end"]
  anarchy_group: ["anarchy", "anarchy_nether", "anarchy_the_end"]
```

现在 Anarchy 的主世界、下界和末地共用一个钱包，Survival 用另一个。在 Survival 有 5000 的玩家来到 Anarchy 时只有初始资金，而不是 5000。

- 插件**不会创建世界**，只会把已存在并已加载的世界分组。没有 `anarchy_nether`，列表中就不会有它。
- 下界和末地**按名称**识别：`_nether`、`_the_end`、`_end`。如果 Anarchy 的下界叫 `hell`，它会成为单独的地图 `hell_group`；请手动把它写入 `anarchy_group`，然后执行 `/ibe reload`。
- 大厅会成为单独的地图 `hub_group`。若不想让人在那里赚钱，请在第 5 题选择它。
- 请务必选择**「每个地图独立」**。选「保持不变」不会写入分组，所有世界会算作同一个地图。
- 如果 `world-groups` 已经填写，向导不会改动它。

首次安装后，管理员进入服务器会看到向导提示。之后可随时再次打开。权限：`ibeconomy.admin`。

<a id="editor"></a>
## 30. 游戏内编辑器：`/ibe editor`

<p align="center"><a href="images/gallery/1.5.6-editor.png"><img src="images/gallery/1.5.6-editor.png" alt="编辑器和撤销：最近的操作，点击一次撤销最后一步" width="800"></a><br><sub>编辑器和撤销：最近的操作，点击一次撤销最后一步</sub></p>

**用鼠标修改价格、商品和礼包，无需打开 yml 文件**。修改立即生效，文件中的注释会保留。`/ibmenu admin` 里也有按钮。权限：`ibeconomy.admin`。

**快捷方式**（1.5.6）。看向全息图、村民、雕像或箱子，按住 **Shift** 并右键点击：其卡片会立即打开。始终使用右键，手里拿什么都可以：全息图、按钮、村民、雕像、箱子和房屋标牌。这样删除后窗口会直接关闭。只有 OP 和拥有 `ibeconomy.quickedit` 权限的人可以使用；玩家不受影响。关闭方法：`config.yml` → `quick-edit.enabled: false`。

| 部分 | 可以做什么 |
|---|---|
| 出售价格 | 游戏中的所有物品，可搜索。点击 — 新价格，右键 — 不收购，Shift+右键 — 删除此行。地图按钮在「所有地图」和单个地图的价格之间切换 |
| 商人商品 | 模板商店和有自己商品的商人：价格、数量、库存、补货、限制、权限。「添加手中的物品」会直接设为 `/sell` 价格的两倍。村民本身在“所有商人”中 |
| 所有商人（1.5.6） | 所有已放置的商人和帮手：地图、坐标和距离，最近的在前。点击打开卡片：传送、移到这里、名称、生物、商店、删除。顶部的黄绿色按钮放置新的。权限 `ibeconomy.trader.admin` |
| 全息图（1.5.6） | 所有全息图：地图、坐标及与你的距离，最近的在前。点击打开：传送过去，Shift+点击 —— 移到这里或删除。同一列表：`/ibholo menu`；`/ibholo list` 每行都有 [✖ 删除] 按钮。权限 `ibeconomy.holo` |
| 排行雕像（1.5.6） | 所有雕像：名次、地图、坐标和距离。点击打开：传送过去，Shift+点击 —— 删除一个或整个领奖台。权限 `ibeconomy.statues.admin`。也可以移动到这里：Shift+左键 —— 整个领奖台，Shift+右键 —— 一个雕像 |
| 放置全息图或按钮（1.5.6） | 所有现成的全息图，之后是所有按钮（边框颜色不同，按钮图标）。站到合适的位置，按 Shift+左键 —— 它会出现在你上方，名称自动生成：`top-1`、`top-2`。按分类排列，每类另起一行，左侧有图标：财富、击杀与时长、公会、任务、矿场、商店、拍卖、经济、赌场、标牌与 RTP。顶部的地图按钮选择显示哪张地图：左键 —— 下一个，右键 —— 上一个。把鼠标移上去即可查看各自的作用 |
| 放置商人（1.5.6） | 所有现成的商人和帮手。站到合适的位置，看向村民应该面朝的方向，按 Shift+左键。名称自动生成：`farmer-1`、`farmer-2`。把鼠标移上去即可查看各自的作用 |
| 放置排行雕像（1.5.6） | 三人领奖台（第一、二、三名）：每种货币最富有的玩家，以及按等级、金钱、击杀、战争胜场排名的公会。站到合适的位置，看向雕像应该面朝的方向：Shift+左键 —— 人像，Shift+右键 —— 大头像。顶部的地图按钮选择显示哪张地图的排行 |
| 修改全息图（1.5.6） | 所有按钮一览：[全息图卡片](#editor-holo), [自定义行和样式](#editor-lines), [现成做法](#editor-recipes) |
| 修改村民（1.5.6） | 所有按钮一览：[村民卡片](#editor-villager) |
| 地图上的箱子与放置箱子（1.5.6） | 看着箱子或任意方块，打开“放置箱子”，Shift+左键 —— 方块变成抽奖箱，名称自动生成：`donate-1`。在已放置列表中：传送、换成另一种箱子、使用哪张地图的金钱、移动到另一个方块、移除。权限 `ibeconomy.case.admin` |
| 矿场和伐木场（1.5.6） | 领取[插件的金斧](#golden-axe)，标记两个角，“新矿场” → 现成配方、你的建筑副本或伐木场，Shift+左键。之后用点击操作：立即刷新、计时、挖掘百分比、矿石及占比（点击背包中的方块即可添加）、删除。权限 `ibeconomy.mine.admin` |
| 房产（1.5.6） | 用[插件的金斧](#golden-axe)标记两个角，选择出售或出租、价格和货币。所有房屋的列表，带传送、所有者、价格和优先级：[一步一步来](#editor-realty) |
| 复制地图到这里（1.5.7） | 多个一样的大厅：一个大厅里的所有东西，一键出现在另一个大厅，换服务器也行——[逐步说明](#editor-copy) |
| 转移物品（1.5.8） | 玩家用红宝石把物品带到另一张无政府地图。在这里添加地图、设置价格、放置村民 — [逐步说明](#item-transfer) |
| 菜单（1.5.7） | 地图菜单和第 9 格的时钟：移动按钮，改图标、名称和动作，添加自己的——[逐步说明](#editor-menus) |
| 任务、职业、奖励（1.5.7） | 任务、职业、特权、排行奖励和新手之路——[逐步说明](#editor-rewards) |
| 搜索设置（1.5.7） | 输入一个词，看到所有相关设置，点击即可修改——[详情](#editor-search) |
| 更改大小（1.5.7） | 用[插件的金斧](#golden-axe)为已有的房子、矿场或锯木场标记新角点——[逐步说明](#editor-resize) |
| 附近有什么（1.5.6） | 你周围 15、30、60 或 120 格内的一切都在一个列表中：全息图、商人、雕像、箱子、矿场。点击打开需要的 |
| 撤销（1.5.6） | 顶部的时钟可恢复被删除、移动、修改或放置的内容，无论用鼠标还是命令。最多 30 步，每位管理员有自己的列表，保留到服务器重启。删除后聊天中还有 [↩ 恢复] 按钮，等同于 `/ibe editor undo`。不会恢复：被新矿场替换的方块和商店商品的修改。凡是右键会移除内容的地方（副标题、价格、权限、全息图上方的物品），再次右键即可恢复 |
| 礼包 | 点击背包中的物品，会连同附魔和名称加入礼包，物品仍归你。在礼包物品上：点击 +1，右键 −1，Shift+点击 输入数字，Shift+右键 移除。也可复制整个背包（含盔甲）。设置价格、冷却、权限、「加入时发放」、「每个地图单独计算」 |
| 箱子 | 奖品、概率和稀有度、每张地图的独立奖品、价格和钥匙 — [逐个按钮说明](#case-editor) |
| 合同 | 创建、立即开始、保存为模板、停止 — [详情](#contracts) |
| 收藏 | 自己的和现成的物品组 — [详情](#collections) |
| 交易所商品 | 添加、移除、设置基础价 |
| 付费命令 | 任意命令的价格：`50` 或 `5 rubies` |
| 功能开关 | 插件的所有功能，一键开关 |
| 插件语言 | 各用各的（跟随玩家的 Minecraft）或 10 种之一全服统一，一键切换。命令：`/ibe language zh`，恢复 — `/ibe language auto` |
| 检查设置 | `/ibe doctor`：找出错误，不做任何修改 |
| 下一页（1.6.0） | 通行证、活动、成就、公会、赌场和所有新功能: [编辑器，第 2 页](#editor-page-2) |

**示例：一分钟做好 VIP 礼包。** 穿上盔甲、拿好物品 → `/ibe editor` → 礼包 → 新建礼包 → 输入 `vip` → Shift+点击「使用我的整个背包」→ 权限 `group.vip` → 冷却 `24`。玩家用 `/ibkit vip` 领取。附魔和名称都会保留。

插件要求输入数字时，在聊天中输入即可；`cancel` 保持原样。

**后退与前进（1.5.7）。** 在“撤销”按钮上，左键后退一步，右键前进一步，也就是重做刚才撤销的操作。提示中两者都会显示。新的操作会清除前进的步骤。聊天中同样可用：`/ibe editor undo` 和 `/ibe editor redo`。

<a id="editor-place"></a>
### 放置：分步说明（1.5.6）

<p align="center"><a href="images/gallery/1.5.6-place.png"><img src="images/gallery/1.5.6-place.png" alt="按分类排列的全息图、商人、排行雕像和箱子" width="800"></a><br><sub>按分类排列的全息图、商人、排行雕像和箱子</sub></p>

1. 输入 `/ibe editor` 并选择要放置的内容：全息图或按钮、商人、排行雕像、箱子。
2. 将鼠标移到图标上，查看它的作用。上方的地图按钮选择显示哪张地图的金钱和排行，在大厅里很方便。
3. 站到要放置的位置。村民和雕像的朝向与您相同；放置箱子前，请先看向一个箱子或任意方块。
4. 对图标 **Shift+左键**。它会立即出现，名称自动生成：`top-1`、`farmer-1`。
5. 现在看向它，按住 **Shift** 并右键：卡片会打开。位置不对？卡片里有“移到这里”和“传送”。
6. 弄错了？编辑器上方的时钟“撤销”会恢复一切。

> **整个服务器（1.5.7）：** 在大厅用地图按钮选择“整个服务器”：排行会把所有地图合在一起统计。[→](#whole-server)

> **在这里没用的显示为灰色（1.5.7）。** 站在大厅时，一眼就能看出哪些村民和按钮在那里不起作用：大厅没有美元、拍卖行和箱子。用上方按钮选择地图（例如无政府），拍卖行、任务、通行证、箱子、赌场和彩票就会变为可用：在大厅点击会打开无政府的。商人、银行家、仓库和铁匠仍为灰色：它们使用所在地图的货币和物品，请放在那张地图上。

<a id="editor-lists"></a>
### 列表是怎样排列的（1.5.6）

<p align="center"><a href="images/gallery/1.5.6-lists.png"><img src="images/gallery/1.5.6-lists.png" alt="所有商人和“附近有什么”" width="800"></a><br><sub>所有商人和“附近有什么”</sub></p>

- 每个分类都从新的一行开始。最左边的图标就是分类名称：把鼠标移上去即可看到。较长的分类会用相同的图标延续到下一行，底部的箭头用来翻页。
- 今日、本周和全部时间的排行榜并排放在一起。
- “放置：全息图”窗口顶部：命名牌显示全息图，木按钮显示按钮，地图选择新全息图显示哪张地图的金钱和排行榜。
- “全息图”是已经放置的。顶部的漏斗切换排序：“最近的在前”或“按分类”。
- “排行雕像”：同一领奖台的第 1、2、3 名排在一起，并写明是哪个排行榜。
- “所有商人”和“附近有什么”都是最近的在前。“附近有什么”顶部的指南针切换距离：15、30、60 或 120 格。
- 把鼠标移到任意图标上，可以看到它的作用和命令中使用的短名称，例如 `online-top-week`。

**全息图**

| 分类 | 里面有什么 |
|---|---|
| 财富榜 | 最富有的玩家 `top` · 今日收入榜 `day` · 本周收入榜 `week` · 财富榜：3 页 `tops` · 财富榜奖励 `toprewards` · 名人堂 `halloffame` · 全服名人堂 `halloffame-server` |
| 击杀与在线时长 | 击杀榜：3 页 `kills-top` · 击杀榜：今日 `kills-top-day` · 击杀榜：本周 `kills-top-week` · 击杀榜：总计 `kills-top-all` · 悬赏 `bounties` · 排行榜奖励 `awards` · 在线时长榜：3 页 `online-top` · 在线时长榜：今日 `online-top-day` · 在线时长榜：本周 `online-top-week` · 在线时长榜：总计 `online-top-all` |
| 公会 | 公会：等级榜 `clans-top` · 公会：财富榜 `clans-money` · 公会：击杀榜 `clans-kills` · 公会：战争胜场榜 `clans-wins` · 进行中的公会战 `clan-wars` · 公会：上赛季最佳 `clans-fame` |
| 任务与奖励 | 每日奖励 `daily` · 任务 `quests` · 任务排行榜 `quests-top` · 赛季通行证 `pass` · 合同 `contracts` · 成就榜 `achievements` |
| 矿场和伐木场 | 矿场 `mine` · 带玩家等级的矿场 `mine-level` · 伐木场 `sawmill` |
| 捐赠商店 | 捐赠商店 `shop` · VIP 商店 `shop-vip` · Legend 商店 `shop-legend` · 通用商店 `shop-mixed` · 战斗物品 `shop-battle` |
| 拍卖与交易所 | 拍卖行 `auction` · 拍卖最佳卖家 `auction-top` · 实时拍卖 `liveauction` · 交易所价格 `market` · 求购订单 `orders` · 捐赠市场 `dmarket` |
| 经济与房产 | 你的余额 `balance` · 地图经济 `economy` · 国库 `treasury` · 汇率 `exchange` · 待售房屋 `realty` · 服务器目标 `goal` · 经济活动 `eco-event` |
| 赌场与彩票 | 赌场：最佳玩家 `casino` · 抛硬币 `coinflip` · 大奖池 `jackpot` · 崩盘 `crash` · 轮盘 `roulette` · 彩票 `lottery` |
| 标牌、传送门、随机传送 | 随机传送 (RTP) `rtp` · 大厅标牌 `world-hub` · 传送门：生存 `world-survival` · 传送门：无政府 `world-anarchy` · 欢迎 `welcome` · 信息板 `info` · 活动倒计时 `event` |
| 自定义 | 自定义全息图 `custom` |

**按钮**

| 分类 | 里面有什么 |
|---|---|
| 金钱与银行 | `bank` · `deposits` · `pay` · `exchange` · `history` · `account` · `mapmoney` · `moveitems` · `insurance` · `loan` · `lend` · `coins` · `banknote` · `payrequest` · `promo` · `sell` · `sellchest` · `buyer` |
| 商店 | `shop` · `store` · `ranks` · `rankperks` · `kits` · `kit` · `privat-shop` · `privats` · `stickers` · `smith` · `drinks` · `realty` |
| 拍卖与交易所 | `auction` · `liveauction` · `dmarket` · `market` · `orders` · `findshop` · `myshops` · `mail` · `trade` |
| 排行与统计 | `top` · `tops` · `topkills` · `toponline` · `clantop` · `toprewards` · `halloffame` · `mystats` |
| 任务与奖励 | `daily` · `quests` · `pass` · `contracts` · `achievements` · `collections` · `goals` · `events` · `boosters` · `bounty` · `referral` · `vote` |
| 职业 | `jobs` · `job` |
| 箱子 | `case` |
| 赌场与彩票 | `casino` · `lottery` |
| 菜单与传送 | `menu` · `clan` · `storage` · `helper` · `spawn` · `hub` · `world` · `rtp` · `open` · `arena` · `arenaleave` · `duel` · `mapevents` · `contest` · `boss` · `courier` · `battleitems` |
| 商人商店 | `trader` |
| 自定义 | `command` · `console` |

**商人**

| 分类 | 里面有什么 |
|---|---|
| 有商品的商店 | 矿石收购商 `ore-buyer` · 农夫 `farmer` · 渔夫 `fisher` · 猎人 `hunter` · 伐木工 `lumberjack` · 铁匠 `blacksmith` · 建筑商 `builder` · 家居用品 `home-goods` |
| 打开菜单 | 银行家 `banker` · 兑换商 `exchanger` · 房产经纪 `realtor` · 领地方块 `privat-seller` · 彩票 `lottery` · 荷官 `croupier` · 硬币商人 `coin-merchant` · 拍卖师 `auctioneer` · 邮差 `postman` · 向导 `guide` · 战队 `clan-keeper` · 特权 `rank-seller` · 转移物品 `item-mover`（1.5.8） · 任务 `quest-giver` · 赛季通行证 `pass-keeper` · 传令官 `event-herald` · 捐赠商店 `shop-clerk` · 商店 `store-seller` · 箱子守护者 `case-keeper` · 收购商 `buyer` · 资源收购商 `resource-buyer` · 仓库管理员 `storekeeper` · 铁匠 `enchanter-smith` · 酒保 `bartender` · 赏金猎人 `bounty-hunter` · 保险员 `insurance-agent` · 每日礼物 `daily-gift` · PvP 竞技场 `arena-keeper` · 出口 `arena-exit` · 决斗 `duelist` · 活动 `event-keeper` · 快递员 `courier`（1.6.0） |
| 发布任务 | 矿工格列布 `quest-miner` · 护林员叶菲姆 `quest-forester` · 农妇玛尔法 `quest-farmer` · 渔夫纳扎尔 `quest-fisher` · 猎人扎哈尔 `quest-hunter` |
| 招募职业 | 职业介绍所 `job-center` · 护林员 `job-woodcutter` · 矿场工头 `job-miner` · 农场主 `job-farmer` · 猎场看守 `job-hunter` · 老渔夫 `job-fisher` · 工头 `job-builder` · 挖掘大师 `job-terraformer` · 锻造大师 `job-weaponsmith` · 老法师 `job-enchanter` |

<a id="editor-holo"></a>
### 全息图卡片：所有按钮（1.5.6）

<p align="center"><a href="images/gallery/1.5.6-cards.png"><img src="images/gallery/1.5.6-cards.png" alt="全息图卡片和村民卡片" width="800"></a><br><sub>全息图卡片和村民卡片</sub></p>

按钮也是全息图，卡片相同。点击切换到下一个值，右键切换到上一个。

| 按钮 | 作用 |
|---|---|
| 文本 | 修改标题，添加、编辑、移动和删除行。排行中，这些行位于标题下方。点击 — 打开 |
| 排行行数 | 显示多少名，1 到 30。仅用于排行和列表。点击 — 增加，右键 — 减少 |
| 大小 | 整个全息图放大或缩小，0.3 到 5，通常为 1。点击 — 增加，右键 — 减少 |
| 地图 | 显示哪张地图的金钱和排行。点击 — 下一个，右键 — 上一个 |
| 货币 | 用于金钱排行：显示哪种货币。点击 — 下一个，右键 — 上一个 |
| 上方物品 | 点击你背包中的物品 —它会悬浮在文本上方。点击 — 按模板; 右键 — 无物品; 再次右键 — 恢复 |
| 点击时 | 点击全息图时打开什么。点击 — 从列表选择; 右键 — 按模板; Shift+右键 — 无; 再次右键 — 恢复 |
| 按钮打开 | 玩家点击后会发生什么。点击 — 从列表选择 |
| 朝向 | 转向玩家、保持不动，或面向北、南、东、西。固定 — 面向你现在站的位置。点击 — 下一个，右键 — 上一个; Shift+点击 — 直接固定 |
| 双面文字 | 固定的全息图从背面看不见。开启后，从背面也能正确阅读文字。点击 — 切换 |
| 标题样式 | 流光、渐变、波浪、彩虹或无。适用于现成标题和自定义标题。点击 — 从列表选择 |
| 背景颜色 | 深色、蓝、红、绿、紫或无背景。点击 — 下一个，右键 — 上一个 |
| 背景类型 | 整块 — 全部文本共用一个背景。逐行 — 每行有自己的背景条，宽度与文字相同。个人全息图只能用整块。点击 — 下一个，右键 — 上一个 |
| 行间空隙 | 行与行之间的透明条，以行高的比例计。0.1–0.2 最好看。点击 — 下一个，右键 — 上一个 |
| 左右边距 | 文字左右两侧的空白背景，单位为像素。点击 — 下一个，右键 — 上一个 |
| 上边距 | 将背景抬高到文字上方，单位为行。0.3 可遮住较高字符的顶部。点击 — 下一个，右键 — 上一个 |
| 下边距 | 将背景延伸到文字下方，单位为行。点击 — 下一个，右键 — 上一个 |
| 物品动作 | 文本上方物品的动作。点击 — 下一个，右键 — 上一个 |
| 动态颜色 | 标题流光和其他文字动画。点击 — 切换 |
| “点击”提示 | 底部的“点击打开”一行。点击功能仍然有效。点击 — 切换 |
| 活动时间 | 倒计时的目标时间。点击 — 在聊天中输入 |
| 显示 | 哪个矿场或服务器目标。点击 — 下一个，右键 — 上一个 |
| 移到这里 | 会移到你现在的位置。Shift+点击 — 移动 |
| 删除全息图 | 会从地图上消失。可用“撤销”恢复。Shift+点击 — 删除 |
| 撤销 | 全息图、商人、雕像、箱子、矿场。保留到服务器重启。点击 — 撤销最后一步 |

<a id="editor-lines"></a>
### 自定义行、颜色和样式（1.5.6）

- 打开卡片 → “文本”。“添加一行”会添加一行：在聊天中输入。添加的行可以修改、上移和删除，提示会说明方法。
- **颜色**直接写在文字中：`&a绿色`、`&c&l红色粗体`、`&#FF8800橙色`。格式写在颜色之后：`&e&l`，而不是 `&l&e`。
- **一次添加多行：** `第一行\n第二行`。
- **单行样式：** 右键点击该行并选择：纯白、金色、冰、火焰、彩虹、无政府的红色闪动等。每行都有自己的样式。
- 一行只显示您的颜色或一种样式。输入带颜色的新文字后，将保留颜色。
- 标题是第一行，其样式由“标题样式”更改。

<a id="editor-villager"></a>
### 村民卡片：所有按钮（1.5.6）

背景、边距、大小和朝向按钮的用法与全息图卡片相同。

| 按钮 | 作用 |
|---|---|
| 名字 | 现成名字会为每位玩家翻译，自定义名字在所有语言中相同。点击 — 在聊天中输入 |
| 名字下方 | 头顶名字下方的一行。点击 — 在聊天中输入; 右键 — 移除; 再次右键 — 恢复 |
| 生物 | 村民、猪灵、狐狸 — 任何生物。点击 — 从列表选择 |
| 职业 | 只改变服装，商品不变。点击 — 从列表选择 |
| 服装生物群系 | 平原、沙漠、丛林、雪地等。点击 — 下一个，右键 — 上一个 |
| 幼年 | 小型村民或生物。点击 — 切换 |
| 看向玩家 | 把头转向最近的玩家。点击 — 切换 |
| 头顶 | 完整标签；仅名称（带流光和背景）；游戏自带名牌（单色、无背景）或不显示。点击 — 下一个，右键 — 上一个 |
| “点击”提示 | 头顶的最后一行。点击 — 切换 |
| 名称样式 | 流光、渐变、波浪、彩虹或无。预设名称和自定义名称均可使用。点击 — 从列表选择 |
| 打开 | 点击村民时会发生什么。点击 — 从列表选择 |
| 移到这里 | 会移到你现在的位置。Shift+点击 — 移动 |
| 撤销 | 全息图、商人、雕像、箱子、矿场。保留到服务器重启。点击 — 撤销最后一步 |

<a id="editor-recipes"></a>
### 现成做法（1.5.6）

- **广场中央双面可读的牌子。**“朝向” → 北 → “双面文字” → 开。
- **规则公告板。** 放置 `info` 全息图 → “文本” → 输入标题和各行，例如 `&e禁止破坏\n&e保持礼貌` → 右键点击某行设置样式。
- **村民头顶只显示漂亮的名字。** 村民卡片 → “头顶” → 一直点击到“仅名称，带样式” → “名称样式”。
- **每行一条背景，行间留空隙。**“背景类型” → 逐行 → “行间空隙” → 0.1 或 0.2 → “左右边距” → 4。
- **字母超出背景，或文字紧贴边缘。**“上边距” → 0.3，“左右边距” → 8。
- **不显示“点击打开”一行。**“点击”提示 → 关。点击仍然有效。
- **并排三个时长榜。** 放置 `online-top-day`、`online-top-week` 和 `online-top-all`。
- **三个击杀排行并排（1.5.7）。** 放置 `kills-top-day`、`kills-top-week` 和 `kills-top-all`。
- **第二个一样的大厅（1.5.7）。** 进入它 → “复制地图到这里” → 第一个大厅 → Shift+点击。[详情](#editor-copy)。
- **矿场和旁边的收购商。** [金斧](#golden-axe) → 两个角 → [矿场或伐木场] → 选配方，Shift+左键。站到需要牌子的位置：矿场卡片 → “放置全息图”。再站到矿场旁边：“放置商人” → “资源收购商”。玩家挖完当场出售。
- **排行榜广场。** 放置 `top`、`kills-top`、`online-top`，中间放 `awards`：它显示前几名能得到什么。在每张卡片中 “朝向” → 需要的方向。然后 “放置排行雕像”：每块牌子前放一个领奖台。
- **随机传送（RTP）区域。** 站在坑的上方或传送门旁，放置 `rtp`。它只是一块牌子：传送由你的 RTP 插件完成。
- **在大厅显示其他地图的排行榜。** “放置全息图或按钮” → 顶部的地图 → 选择地图 → Shift+左键。全息图在大厅里，显示的是所选地图的金钱和排行榜。
- **找回丢失的全息图。** “全息图” → 漏斗 → “按分类” → 点击它 → “传送过去”。

<p align="center"><a href="images/gallery/1.5.6-tops.png"><img src="images/gallery/1.5.6-tops.png" alt="最富有玩家和公会的领奖台；排行榜及其奖励" width="800"></a><br><sub>最富有玩家和公会的领奖台；排行榜及其奖励</sub></p>

<p align="center"><a href="images/gallery/1.5.6-hub.png"><img src="images/gallery/1.5.6-hub.png" alt="大厅牌子、摊位里的商人、RTP 区域" width="800"></a><br><sub>大厅牌子、摊位里的商人、RTP 区域</sub></p>

<a id="editor-mines"></a>
### 矿场和伐木场：一步一步来（1.5.6）

<p align="center"><a href="images/gallery/1.5.6-mine.png"><img src="images/gallery/1.5.6-mine.png" alt="矿场和收购商；显示玩家自己等级的矿场与伐木场全息图" width="800"></a><br><sub>矿场和收购商；显示玩家自己等级的矿场与伐木场全息图</sub></p>

<a id="golden-axe"></a>
> **插件的金斧——怎么拿。** 两种办法，斧头是同一把：
>
> - 最快：输入 `/ibmine wand`；
> - 或用鼠标：`/ibe editor` → “矿场和伐木场” 或 “房产” → “领取插件的金斧”。
>
> 它的名字是 “标记斧 · IB Economy”。箱子里的普通木斧或金斧什么都标记不了：只有这一把能设角点。**左键** 点方块 — 角 1，**右键** — 角 2。WorldEdit 选区也可以。谁能领取：管理员（OP）；也可以授予命令权限 `ibeconomy.mine.admin` 和编辑器权限 `ibeconomy.admin`。想换外观 — `game/mines-settings.yml` 里的 `mines.wand-item`。

1. `/ibe editor` → 领取[插件的金斧](#golden-axe)：用命令 `/ibmine wand`，或在这里 “矿场和伐木场” → “领取插件的金斧”。左键方块标记一个角，右键标记对角。两个角构成一个长方体：中间的一切都会成为矿场。
2. 两个角都标记后，聊天会询问这里放什么：点击 [矿场或伐木场]。编辑器里也有同样的窗口：“新矿场”。
3. 把鼠标移到配方上，查看里面有什么。**Shift+左键** 创建矿场，名称自动选择：`mine-1`。
4. 矿场是手工建造的？选择复制：每个方块都会被记住，并原样恢复。
5. 伐木场请标记 **已经有树的地方**，然后选择森林。插件会自己找到树。
6. 列表显示所有矿场和伐木场、距离以及剩余量。“显示” 按钮只保留矿场或只保留伐木场。点击可打开卡片。
7. 传送会把你放在旁边 2 格处的坚实地面上，面向它。

**大厅或出生点受 WorldGuard 保护？** 无需手动设置。放在其他区域内的矿场只开放自己：玩家可以在矿场里破坏方块，但不能放置，周围仍受保护。插件会自己创建区域 `ibe-mine-<名称>`，优先级高于周围的区域。那里早已有一个不起作用的矿场：打开它的卡片并开启 “在保护区内可用”。伐木场在任何保护区内都能自动工作。不需要的话：在 `game/mines-settings.yml` 中设置 `mines.open-in-regions: false`。

| 按钮 | 作用 |
|---|---|
| 立即刷新 | 恢复所有矿石，里面的玩家会被移到上方。 |
| 放置全息图（1.5.6） | Shift+左键：在你站的位置出现此矿场的全息图，显示剩余矿石、倒计时和玩家自己的等级。Shift+右键：不带等级。伐木场的卡片也有此按钮 |
| 刷新间隔（分钟） | 0 — 不按时间刷新。点击 — +5，右键 — −5; 按住 Shift — 每次 1 |
| 挖掘达到时刷新 | 与计时器同时生效：先到先刷新。0 — 仅按计时器。点击 — +5，右键 — −5; 按住 Shift — 每次 1 |
| 矿石和方块 | 矿场由什么组成以及各占多少。点击 — 打开 |
| 重新记录建筑 | 手动修改了矿场 —让插件记住现在的样子。 |
| 在保护区内可用 | 开启 — 即使大厅或出生点受保护，玩家也能在此矿场破坏方块。不能放置，周围不变。点击 — 切换 |
| 优先级 | 必须高于周围的区域。点击 — +5，右键 — −5; 按住 Shift — 每次 1 |
| 删除矿场 | 方块保留，只是不再刷新。可用“撤销”恢复。Shift+点击 — 删除 |

<a id="editor-realty"></a>
### 房产：用鼠标出售和出租（1.5.6）

<p align="center"><a href="images/gallery/1.5.6-realty.png"><img src="images/gallery/1.5.6-realty.png" alt="新的待售房屋和墙上的牌子" width="800"></a><br><sub>新的待售房屋和墙上的牌子</sub></p>

1. 需要 WorldGuard 7 插件：它保护房屋，只允许买家在里面建造。
2. 拿起[插件的金斧](#golden-axe)（`/ibmine wand`），标记房屋的两个对角。公寓从地板标到天花板；地块只需在地面标记两个角，然后把 “高度” 设为“从底到天空”。
3. 在聊天中点击 [房产]，或 `/ibe editor` → “创建房产”。
4. 选择出售或出租。出租还要设置天数：价格是这些天的总价。
5. 选择货币：美元、红宝石或你的其他货币。每种货币在这里有各自的价格，所以 10,000 美元不会变成 10,000 红宝石。
6. 用红色和绿色按钮更改价格。“价格步长” 是每次点击改变的数值：1、5、10、50、100、500、1000 等。Shift+点击为十步。也可以点击价格并输入数字。
7. 点击绿色方块创建。玩家会立即在 `/realty` 中看到房屋并在那里购买。
8. 以后修改：`/ibe editor` → “房产” → 该房屋。在你点击 “保存” 之前，玩家看到的是旧价格。

- **每一侧都有“出售”。** 新房屋会自动获得四块标牌：位于每一侧中间，朝外，在第二个方块的高度，显示名称和价格。如果邻居的墙挡住，标牌会向旁边移动。玩家点击即可购买或租用，管理员 Shift+右键打开卡片。房屋被占用时没有标牌。单个房屋：卡片中的 “侧面标牌”；全部：列表顶部的告示牌。1.5.6 之前上架的房屋在你开启之前没有标牌。方向、高度和外观：`land/realty.yml` → `realty.label`，以及 `holograms-templates.yml` 中的模板 `house`。
- **在其他保护区内**（大厅、城市、别人的领地）。优先级为 0 时无法放置：窗口会显示哪个区域阻挡以及多大的数字足够。提高 “优先级”，就能放在里面。每次点击 5，按住 Shift 为 1。
- **楼里的公寓。** 大楼本身可以是优先级 25 的普通保护区，无需出售。从地板到天花板标记一套公寓，把优先级设为 30 并创建，然后是下一套：价格、货币和优先级会保留。买家只能在自己的公寓里建造。
- **已经被购买。** 永久购买的房屋价格不再改变。“收回自” 会使其重新空闲；钱不会自动退还。
- **删除** 也会移除编辑器创建的 WorldGuard 区域。方块和你自己的区域会保留。“撤销” 可恢复一切。

| 按钮 | 作用 |
|---|---|
| 出售或出租 | 出售 — 一次购买，永久拥有。出租 — 按天数付费，到期后重新空闲。点击 — 切换 |
| 货币 | 每种货币在这里有各自的价格。点击 — 下一个，右键 — 上一个 |
| 价格 | 用两侧的按钮更改，或输入自己的数字。点击 — 在聊天中输入 |
| 价格步长 | 每次点击改变多少：1, 5, 10, 50, 100, 500, 1000, 5000…点击 — 增加，右键 — 减少 |
| 租期 | 价格为这些天数的总价。玩家可以续租。点击 — +1，右键 — −1; 按住 Shift — 每次 7 |
| 优先级 | 区域重叠时谁优先：数字更大的。点击 — +5，右键 — −5; 按住 Shift — 每次 1 |
| 高度 | 按标记 — 适合公寓或楼层。从底到天空 — 适合地块：在地面标记两个角即可。点击 — 切换 |
| 名称 | 玩家在列表中看到它。自动选择，也可自行输入。点击 — 在聊天中输入 |
| 侧面标牌 | 每一侧中间朝外显示“出售”和价格。点击即可购买。被占用时消失，空闲时恢复。点击 — 切换 |
| 收回自 | 房屋重新空闲。钱不会退还：如有需要请自行发放 — /eco give。 |
| 保存 | 点击之前，玩家看到的仍是旧价格。 |
| 删除 | 条目及其 WorldGuard 区域会消失，方块保留。可以撤销。Shift+点击 — 删除 |

<a id="editor-resize"></a>
### 修改房子、矿场或锯木场的大小（1.5.7）

房子加高了，或矿场挖宽了？不用删掉重建。

1. `/ibe editor` → “房产” 或 “矿场和伐木场” → 选中房子或矿场 → “更改大小”。插件的金斧已在你手中。
2. 标记两个**新的**对角：左键是第一个，右键是第二个。
3. 聊天栏出现按钮 **[更改大小：…]**，点它，大小就改好了。在卡片里也行：Shift+左键点 “更改大小”。

| 对象 | 什么保留，什么改变 |
|---|---|
| 房子 | 名称、价格、主人、租期和 WorldGuard 标志保留。“出售”牌子会自动移到新墙面。房子已有主人时，主人的地盘也会改变 |
| 现成配方的矿场 | 新角点内的一切变成矿石，外面的不动 |
| 复制你建筑的矿场 | 按现在的样子记住新角点内的方块 |
| 锯木场 | 重新寻找新角点内的树 |

- 提示被别的区域挡住？把房子的 “优先级” 调得比它高，点 “保存”，再试一次。
- 改主意了？用 “撤销”，就是编辑器顶部的时钟。
- 撤销矿场的新大小时，方块也会恢复，和以前一样。

<a id="editor-copy"></a>
### 多个一样的大厅：复制地图（1.5.7）

一个大厅布置好了，旁边还有两个一样的空大厅？全息图、按钮、商人、雕像、箱子、矿场和锯木场，一键全部出现。

<p align="center"><a href="images/gallery/1.5.7-copy.png"><img src="images/gallery/1.5.7-copy.png" alt="复制哪个大厅 · 复制什么、放到哪里" width="700"></a><br><sub>复制哪个大厅 · 复制什么、放到哪里</sub></p>

**在同一台服务器上**

1. 进入**空的**大厅——东西要放到的那个。
2. `/ibe editor` → “复制地图到这里”。选择来源大厅：每个下面都写着那里有多少东西。
3. 有些不需要？点它的图标就关掉了。
4. “放在哪里”：选择两座建筑怎样对应（见下表）。
5. **Shift+点击** “粘贴到…”。完成。

| 放到哪里 | 什么时候选 |
|---|---|
| “相同坐标” | 第二个大厅的世界是整个文件夹复制的：坐标完全相同 |
| “从出生点到出生点” | 建筑一样，但粘贴在别处，出生点在建筑的同一位置 |
| “从你站的位置” | 出生点不同。站到新建筑中对应第一个大厅出生点的位置，再打开窗口 |

**名称会自动适应。** 把 `Anarchy_Hub` 复制到 `Anarchy_Hub3`：绑定 `Anarchy_Hub` 的全息图会改绑 `Anarchy_Hub3`，“前往世界”按钮也一样。无政府的共同排行和金钱仍然共同：那里写的是地图组，不是大厅。命令用的名字取下一个空号：`top-1` → `top-2`。

- 新大厅同一位置已经有的东西不会放第二次。第一个大厅加了新东西？再点一次就行。
- 房子不复制：它们有主人。
- 锯木场不会种树：它只寻找新大厅里已有的树。那里没有树时，插件会提示，并且不创建锯木场。
- “撤销” 一次撤掉整个副本。矿场所在处会恢复原来的方块，连装着物品的箱子也会恢复。在服务器重启前有效。
- 需要全部五个权限：`ibeconomy.holo`、`ibeconomy.trader.admin`、`ibeconomy.statues.admin`、`ibeconomy.case.admin`、`ibeconomy.mine.admin`。

**大厅在不同服务器上**（Velocity 或 BungeeCord 群组）

1. 在大厅已完成的服务器上站在里面，打开同一窗口，**Shift+点击** “将 … 的副本保存为文件”。会生成文件 `plugins/IBEconomy/copies/<世界>.yml`。
2. 把这个文件放到第二台服务器的 `plugins/IBEconomy/copies` 文件夹。没有就新建。不用重启。
3. 在第二台服务器进入新大厅，打开 “复制地图到这里”。文件排在列表中世界的后面。
4. 其余和同一台服务器一样：选它、选复制什么、放到哪里、粘贴。

- 两台服务器都需要 1.5.7 或更新版本。
- 做过**自己的**箱子或全息图模板？把 `cases/cases-templates.yml` 和 `holograms/holograms-templates.yml` 也带过去，否则插件会在聊天栏说明缺什么，并且只跳过那些。
- 服务器连接同一个数据库时，排行和金钱是共同的：[设置方法](NETWORK.zh.md)。

<a id="editor-menus"></a>
### 用鼠标编辑菜单和第 9 格的时钟（1.5.7）

不用再打开 `menus/` 文件夹里的文件了。

<p align="center"><a href="images/gallery/1.5.7-menus.png"><img src="images/gallery/1.5.7-menus.png" alt="编辑器中的大厅菜单、它的设置、标题颜色和空格填充" width="700"></a><br><sub>编辑器中的大厅菜单、它的设置、标题颜色和空格填充</sub></p>

1. `/ibe editor` → “菜单”。所有菜单都在这里：`hub`、`anarchy`、`survival`、服务器选择和你自己的。点击——编辑，右键——以玩家身份打开。
2. 菜单会**按玩家看到的样子**打开，直接在里面改：

| 操作 | 结果 |
|---|---|
| 点击按钮 | 打开它的卡片 |
| 点击空格 | 在这里新建按钮 |
| Shift+点击按钮，再点另一格 | 移动。那里已有按钮时两者互换 |
| Shift+右键 | 从这一格移除按钮 |
| “菜单本身” | 标题、行数、[此菜单在哪里打开](#menu-maps)、边框、空格填充 |
| “以玩家身份查看” | 打开真正的菜单检查 |

3. 按钮卡片里有：“名称”、“名称下的说明”、“图标”、“任意点击”、“权限”、“数量”、“发光”。要换图标，**点击窗口下方自己背包里的物品**。
4. “任意点击” 是按钮的作用：插件所有动作的列表，都有说明。第一项是 “自定义命令”：可写任何插件的命令。图标、名称和说明会随动作一起设置：[详细说明](#menu-buttons)。
5. “新菜单”：用拉丁字母输入短名称，得到一个空菜单。用 `/ibmenus open <名称>` 打开，或用任何动作为 `open:<名称>` 的按钮、全息图、村民打开。

**例子：传送按钮。** 点空格 → 点背包里的钻石剑 → “名称”：`&c竞技场` → “任意点击” → “自定义命令” → `warp pvp`。玩家点击后菜单自动关闭。

**第 9 格的时钟。** “菜单” → “手中的菜单物品”：每张地图都有自己的物品。可改图标、位置、名称、在哪些地图发放、打开哪个菜单。“通用设置”：能否用 Q 隐藏、能否移动、能否左键打开。

- 最后一次点击后一秒生效，文件里的注释保留，“撤销” 可撤销任何一步。
- 六行的菜单放不下：按钮 “下面几行” 显示其余部分。
- 一格里可能有多个按钮，对应不同权限和地图：点击会显示列表。红字表示你现在看不到这个按钮。
- 自己菜单里带价格的商品（`shop:`）和条件（`requirement`）只能在文件里改。权限——`ibeconomy.menus.admin`。
- **复制现成的菜单。** 输入新菜单名称后，选择“空菜单”或列表中的任意菜单。菜单里还有“从其他菜单复制”按钮：按钮、标题、行数和边框变得与那个相同，地图、命令和手持物品保持自己的。
- **删除菜单。** 在列表中 Shift+右键可删除你自己添加的菜单。插件自带菜单（`hub`、`anarchy`、`survival`、服务器选择、`traders`、示例）只能编辑。
- **点击选择地图。** “此菜单在哪里打开”一行显示服务器的所有地图：点击选择，再次点击移除。列表中没有的地图：“自定义”。

<a id="menu-buttons"></a>
#### 插件按钮自动带上图标、名称和说明（1.5.8）

1. `/ibe editor` → “菜单” → 你的菜单 → 点击空格。
2. “任意点击” → 选择按钮打开什么，例如 “加成”。
3. 完成：按钮已有经验瓶图标、名称 “加成” 和说明，什么都不用写。

<p align="center"><a href="images/gallery/1.5.8-button.png"><img src="images/gallery/1.5.8-button.png" alt="新按钮、由插件翻译的行，以及“使用插件外观”" width="700"></a><br><sub>新按钮、由插件翻译的行，以及“使用插件外观”</sub></p>

**名称和说明有 10 种语言。** 中文客户端的玩家看到 `加成`，英文看到 `Boosters`，俄文看到 `Бустеры`。卡片会用“✔ 插件文本”标出这样的行。没有标记的行是你自己写的，所有人看到的都一样。

**想自己改？** 在同一张卡片里随意修改：

| 改什么 | 怎么改 |
|---|---|
| 图标 | 点击窗口下方自己背包里的任意物品 |
| 名称 | “名称” → 在聊天中输入 |
| 说明 | “名称下的说明” → 点击一行 → 在聊天中输入。长文本会自动分行 |

- 自己写的文本，所有玩家看到的都一样，就是你写的那种语言。也想翻译它？在 `lang/zh.yml`（`my-pyramid: "金字塔站"`）、`lang/en.yml`（`my-pyramid: "Pyramid station"`）和其他语言文件中加入自己的键，执行 `/ibe reload`，然后在按钮的行里写 `{t:my-pyramid}`。
- 给按钮换另一个动作时，只有插件设置的内容会变。你自己的名称、说明和图标保留。
- 卡片底部的 **“使用插件外观”** 会重新设置插件的图标、名称和说明。以前手动命名的按钮也适用：打开按钮，点一下，它就支持所有语言。时钟（撤销）可以恢复原样。
- 如果插件按钮以前打开的是别的内容（例如复制了无政府菜单，把工作改成加成），它会整体更换：图标和文本都变。
- 对于 “自定义命令”，插件不知道名称：图标和名称请自己设置。

**在菜单文件中** 这是两个标签。也可以手写，动作可以是列表中的任意一个：`bank`、`daily`、`case:common`、`store:survival:food`、`open:hub`。

```yaml
  boosters:
    slot: 13
    material: EXPERIENCE_BOTTLE
    name: "&e{action-name:boosters}"
    lore: ["{action-about:boosters}", "", "{t:look-open}"]
    actions:
      any: ["[sound] UI_BUTTON_CLICK", "[action] boosters"]
```

`{action-name:动作}` 是名称，`{action-about:动作}` 是说明。

<a id="menu-maps"></a>
#### 菜单在哪些地图打开

菜单 → “菜单本身” → “此菜单在哪里打开”。这个设置防止一张地图的菜单在另一张地图上打开。无政府菜单里有无政府的 RTP 和捐赠市场，在生存地图上用不着。

| 选择了 | 在哪里打开 |
|---|---|
| 没有选地图 | 到处都能打开。不需要限制就保持这样 |
| 无政府 | 只在无政府 |
| 无政府和大厅 | 两处都可以 |

- 在其他地图上，命令、时钟、按钮、全息图和村民都打不开这个菜单。玩家会在聊天中看到它在哪些地图可用。
- **一个图标代表整个地图组**，来自 `config.yml` 的 `world-groups`：该地图的大厅、地图本身、它的下界和末地。只有不属于任何组的世界才单独选择。
- 点击选择地图（变绿），再次点击移除。
- **例子。** 你有给 Old 地图用的菜单 `old`：选择 Old。如果公共大厅的按钮也会打开它，就把大厅也选上。
- 手中的时钟打开哪个菜单在别处设置：“菜单” → “手中的菜单物品”。

<a id="menu-frame"></a>
#### 边框、填充以及上面的文字（1.5.8）

<p align="center"><a href="images/gallery/1.5.7-shop.png"><img src="images/gallery/1.5.7-shop.png" alt="在编辑器中装饰过的捐赠商店、特权和地图选择。这只是示例，你可以随意设计自己的" width="700"></a><br><sub>在编辑器中装饰过的捐赠商店、特权和地图选择。这只是示例，你可以随意设计自己的</sub></p>

不用一格一格地放玻璃。菜单 → “菜单本身”：

| 按钮 | 点击 | Shift+右键 |
|---|---|---|
| “标题颜色” | 从 16 种颜色或自定义中选择 | 恢复原来的 |
| “边框”：窗口边缘的玻璃 | 从 16 种颜色中选择 | 移除 |
| “空格填充”：所有没有按钮的格子上的玻璃 | 从 16 种颜色中选择 | 移除 |
| “边框上的文字” | 逐行编辑 | — |
| “空格上的文字” | 逐行编辑 | — |

**例子：带文字的红色边框。** “边框” → “红色”。然后 “边框上的文字” → “新的一行” → 在聊天中输入 `&6&l我的服务器`，再点 “新的一行” → `&7每周五打折`。指向边框就能看到标题和下面的文字。

- **“标题颜色”** 只改变颜色：文字和 10 种翻译保持不变。名称本身是 “标题”：点击并在聊天中输入，例如 `&4我的菜单`。自己写的名称所有人看到的都一样。
- 第一行是标题，其余在下面，行数不限。长文本会自动分行。
- 按钮留在原处：边框和填充只占空格。新按钮直接放在玻璃上。
- 可以用任意物品代替玻璃：在颜色列表中点击自己背包里的物品。
- 每个菜单都有自己的边框。捐赠商店、领地方块商店和大厅的“哪张地图？”窗口也有同样的设置；这些窗口使用商店列表和地图列表顶部的 “选择地图的窗口” 按钮。特权窗口中是底部的 “装饰” 按钮；点击填充的格子会立即添加特权。
- 无政府和生存菜单中的彩色角落是普通按钮，不是边框。点击角落可更换图标或文字；Shift+右键移除。
- 文件中：`frame: RED_STAINED_GLASS_PANE`、`fill: ""`、`frame-lore: ["&6&l我的服务器", "&7文字"]`、`fill-lore: []`。留空则没有玻璃和文字。

<a id="editor-shops"></a>
### 用鼠标编辑捐赠商店和领地方块商店（1.5.7）

两个商店都在 `/ibe editor` → “菜单” 列表的最前面。权限：`ibeconomy.admin`。

**捐赠商店。** “菜单” → “捐赠商店”。列表里有通用商店（用于没有自己商店的地图）、各地图的商店，以及有名字的商店（`vip`、`legend`……）。点击后，商店会按玩家看到的样子打开。

| 操作 | 结果 |
|---|---|
| 点击商品 | 打开卡片：哪种钥匙、价格、货币、名称、说明行、图标、命令、折扣 |
| 点击空格 | 新商品：从列表中选任意箱子的钥匙，或“带命令的自定义商品” |
| Shift+点击商品，再点另一格 | 移动。如果那里已有商品，两者互换位置 |
| Shift+右键 | 从商店移除 |
| “商店本身” | 标题、行数、每日折扣、谁能打开商店 |

- **换钥匙：** 卡片 → “哪种钥匙” → 选择箱子。命令和名称会自动更改。在同一处 Shift+点击，可一次给两把、三把钥匙。
- **价格：** 点击 +10，右键 −10，Shift+点击可输入数字。旁边是“货币”：红宝石、美元或您自己的货币。
- **图标：** 打开卡片，点击下方自己背包里的任意物品。
- **为某张地图单独开店：** 商店列表中的“为某张地图单独开店”。最初是通用商店的副本，之后可单独修改。

**领地方块商店。** “菜单” → “领地方块商店” → 选择地图。这里有所有种类的方块。**灰色表示价格为 0：不出售。**

1. 点击灰色方块，例如铁块。
2. “价格”：Shift+点击并输入 `500`。返回后方块变为彩色，玩家在 `/privat shop` 里已经能看到它。
3. “货币”：不改就是该地图的普通货币（美元）。下界合金块用红宝石出售。
4. “什么可作为领地”：“任意方块”——购买的和合成的都有效；“仅购买”——只有商店里的方块有效。

要停止出售，把价格设为 0。每张地图价格独立：无政府和生存分别修改。

- 大小和心数只对新领地生效，已放置的保持不变。方块种类只能在 `config.yml` 中更改：使用原方块的领地会失效。
- 任何一步都可用“撤销”撤销。

**领地方块的更多功能：**

- **自己的方块。** 列表顶部的“自己的领地方块”：选择现成的，或点击自己背包里的任意完整方块（模组方块也可以），输入名称并设置价格。只有在商店购买的才会成为领地，所以墙上的石砖仍是普通方块。地图上没有这种领地时，Shift+右键可删除该种类。
- **可合成的免费领地。** 点击你的方块，把“什么可作为领地”切换为“任意方块”，价格设为 0：商店里没有它，但谁合成或挖到这种方块并放置，就会得到领地。建筑时按住 Shift 会放置普通方块。最好选没人用来建筑的方块，例如干草捆或海绵。
- **选择地图的窗口**单独设置：地图列表顶部的“选择地图的窗口”按钮，里面有标题、边框和填充。某张地图的颜色只在它自己的窗口里。底部中间的按钮：由村民或全息图打开时是“关闭”，从菜单进入时是“返回”。
- **另一张地图使用相同价格。** 打开要修改的地图 → “与另一张地图相同” → 选择已经设置好的地图。点击——只复制价格，缺少的方块会添加。Shift+点击——全部：大小、高度、心数和窗口样式。
- **商店窗口。** “商店窗口”：Shift+点击方块，再点格子即可移动。“行数、边框、标题”——1 到 6 行、玻璃边框、填充、自定义标题。
- **缺少某张地图？** 没有启用领地的地图在列表中显示为灰色：点击并选择从哪张地图复制设置。关闭地图：“通用设置” → “此地图的领地”。
- **许多同类地图**（anarchy1、anarchy2……）合并为一个按钮，您和大厅里的玩家看到的都一样；其他地图有自己的按钮。自定义分组：“通用设置”中的“与哪些地图归为一组”。

**菜单中的编辑器按钮。** 按钮卡片 → “任意点击” → “IB Economy 编辑器”：权限 `ibeconomy.menu.admin`、名称和图标会自动设置，玩家看不到它。

**捐赠商店和特权是两回事（1.5.7）。** “捐赠商店”——所有箱子的钥匙和套装：新手套装免费且仅限一次，矿工、建筑师、农夫和战士套装用红宝石购买。“特权”——全部特权的窗口（`game/ranks.yml`、`/ranks`）。两者各有自己的按钮、全息图（`shop` 和 `ranks`）、村民（`shop-clerk` 和 `rank-seller`），以及 `/ibe editor` → “菜单” 中的条目。

**在大厅**没有美元，所以商店会先询问物品送到哪张地图，物品在那里等玩家。只有一张地图时商店直接打开。

**编辑特权。** Shift+点击移动，点击空格添加自己的特权：输入名称，用聊天中的命令创建 LuckPerms 组，设置价格和内容。

**哪个商店在哪里。** 通用商店在每张没有自己商店的地图打开。`vip`、`legend`、`mixed` 是附加示例：默认不放在任何地方，只能通过动作为 `shop:vip` 的全息图、按钮或村民，或 `/donateshop vip` 打开。不需要的话，Shift+右键删除。添加商品时，列表中也有 `game/kits.yml` 里的礼包。

**更新之后。** 大厅、无政府和生存菜单对所有人都会换新；旧菜单保存在 `menus/before-1.5.7/`，`maps`、`command` 和 `hand-item` 会保留。出售默认特权的大厅商店会移除，自己的价格保留（副本：`shops/shop-before-1.5.7.yml`）。

**商店不在所有地图上。** “菜单” → “捐赠商店” → “哪些地图有商店”：点击即可关闭某张地图。那里不再有商店，大厅也不会提供它。文件中为 `donation-shop.disabled-maps`。

<a id="editor-rewards"></a>
### 用鼠标编辑任务、职业、特权和奖励（1.5.7）

`/ibe editor` → “任务、职业、奖励”。

| 部分 | 可以改什么 |
|---|---|
| 任务 | 做什么、几次、每天还是每周、哪些地图，奖励：金钱、货币、命令、通行证经验。“通用设置”：每天和每周几个任务 |
| 职业 | 名称、描述、图标，以及每种方块、怪物、作物和鱼的报酬。“通用设置”：同时职业数、最高等级、每级加成 |
| 特权 | 价格、货币、天数、工资，领地、拍卖、家和职业的数量，拍卖税、铁匠折扣、“特权内容”、购买命令 |
| 排行奖励 | 每个名次拿多少：每周和每月的财富榜，每天、每周和整个周期的击杀与在线 |
| 新手之路 | 新玩家的最初几步——[单独一章](#newbie-path) |

**卡片怎么用。** 数字：点击增加，右键减少，Shift+点击自己输入。文字写在聊天栏，旧文字可用按钮插入。图标：点击背包里的物品。列表（命令、地图、文字行）逐行打开：重写、上移、移除、添加。“添加” 新建条目，列表里 Shift+右键删除。

- **自己的任务“砍 20 棵树”。** 任务 → “添加” → `wood-20` → “要做什么”：“在锯木场砍树” → “数量”：20 → “奖励：金钱”：500 → “名称”。
- **给矿工的钻石加钱。** 职业 → 矿工 → “挖掘报酬” → 点击钻石矿石。没有这个方块？在背包里点它。怪物则点它的刷怪蛋。
- **特权从 30 天改成 60 天。** 改 “天数”，**同时**改购买命令里的期限：`… addtemp vip 60d`。
- **击杀奖励。** 排行奖励 → 选周期 → “击杀，按名次” → 用空格输入 `5000 3000 1000`：第一、第二、第三名。几个数字就是几个名次。
- 谁拥有特权由 LuckPerms 的组决定：组本身必须存在。

权限——`ibeconomy.admin`。

<a id="editor-search"></a>
### 搜索设置（1.5.7）

设置很多，在文件里找很费时间。`/ibe editor` → “搜索设置”，或直接 `/ibe search tax`。

<p align="center"><a href="images/gallery/1.5.7-search.png"><img src="images/gallery/1.5.7-search.png" alt="/ibe search tax：有关税收的设置" width="560"></a><br><sub>/ibe search tax：有关税收的设置</sub></p>

1. 用英语或俄语输入一个词：`tax`、`auction`、`hologram`。两个词也行：`auction tax`。
2. 打开列表：设置名称、作用、当前值和默认值、在哪个文件里。
3. 点击开关，或按提示输入新值。右键恢复默认。立即生效。

- 密码、链接和 webhook 用圆点遮住，只能在文件里改。
- 数据库和群组设置也只能在文件里改：需要重启。
- 改错了？用 “撤销”。更短的命令：`/ibe find`。权限——`ibeconomy.admin`，玩家看不到搜索。

<a id="orders"></a>
## 31. 求购单：`/orders`

反过来的拍卖：玩家写下**需要什么、出价多少**，其他人送来。适合建筑玩家（「需要 2000 块石砖」），新玩家也能看到靠什么赚钱。

```text
/orders create diamond 64 60
/orders create hand 1 2500
/orders create netherite_scrap 16 3 rubies
```

1. 第一行：「以单价 60 求购 64 颗钻石」。插件会要求确认并**冻结 3840**，因此卖家一定能收到钱。
2. 有人打开 `/orders`，点击求购单，交出 10 颗钻石。即使买家不在线，他也会立刻得到 600 减去税。
3. 这 10 颗钻石进入买家的 `/ibmail`。还需要 54 颗。
4. Shift+点击自己的求购单可关闭它：未送达部分的钱会退回。超过 `duration-hours`（7 天）也会自动关闭。

- `hand` 求购与手中完全相同的物品，包括附魔和名称。
- 每个地图有自己的求购单。在大厅用 `/orders anarchy` 打开：可以查看和创建求购单，但交付物品只能在地图本身进行。菜单有排序、搜索和「我的求购单」；`/ah` 里也有按钮。
- `orders.tax` 和 `orders.limits` 与拍卖行一样是[权限阶梯](#auction-ranks)。税进入国库。
- 管理员（`ibeconomy.orders.admin`）可用 Shift+点击关闭任意求购单，钱退给买家。

**求购单全息图（1.5.0）：** 在地图上用 `/ibholo create wanted orders`，在大厅用 `/ibholo create wanted orders anarchy`。显示总额最大的五个求购单，例如「Steve 求购 64 × 钻石 单价 60$」，以及总数。点击打开列表。自定义模板中：`{orders:5}`、`{orders:total}`、`{orders:map}`。

<p align="center"><img src="images/gallery/1.5.0-holograms.png" alt="全息图：地图的市场价格和求购单，也可从大厅打开（1.5.0）" width="800"></p>

<a id="market"></a>
## 32. 交易所与价格历史：`/market`

<p align="center"><img src="images/gallery/1.5.0-market-orders-shops.png" alt="交易所、求购、玩家商店搜索、价格历史和商店展示（1.5.0）" width="800"></p>

**交易所** — 服务器按浮动价格买卖物品：买的人多就涨，卖的人多就跌，之后慢慢恢复正常。菜单显示价格、一天内的变化和图表；点击商品可买卖 1、16、64 个或全部。

```yaml
# shops/exchange-market.yml
goods:
  IRON_INGOT: auto
  DIAMOND: 90
  NETHERITE_INGOT: {price: 900, min-percent: 70, max-percent: 130, step: 32}
```

- `auto` — 基础价为 `/sell` 价格 × `market.sell-price-multiplier`（1.65）。填数字则为自定义基础价。
- 在本地图 `/shop` 有单独价格的物品，市场不会卖得更便宜（1.6.0）：商店 16 颗珍珠卖 2 200，市场一颗就是 137.50。向市场出售仍按原价，否则刷怪场会刷钱。开关：`market.shop-floor`，或 `/ibe editor` → «交易所商品» 里的按钮。
- `step` — 多少个物品使价格变动 `market.move-percent`（5%）。`min-percent` / `max-percent` — 价格可偏离基础价的范围。

**为什么不会凭空印钱：** 买入价和卖出价相差 `spread-percent`，买入后立刻卖出一定亏钱。交易所绝不会低于该玩家自己的 `/sell` 价格出售，即使他有加成。`daily-sell-limit` 限制每日收入。默认设置下，它的售价高于商人的收购价，收购价低于商人的售价。如果自定义价格，请与你的商人对照。

**示例。** 铁在 `/sell` 中为 4，因此基础价是 6.60。玩家为大型建筑买走 512 个铁锭，价格涨到约 7.28，囤铁的人能卖得更贵。几天后又回到 6.60 左右。

**价格历史**在拍卖行里：`/ah` 中的时钟按钮或 `/ah prices diamond`。它显示物品在 1、7、30 天内的真实成交价，拍品说明中会显示通常的单价。只统计没有名称和附魔的普通物品。

**交易所全息图（1.5.0）：** 在地图上用 `/ibholo create prices market`，在大厅用 `/ibholo create prices market anarchy`。显示买入价、卖出价和当日箭头。自定义商品在 `market` 模板中：`{market:DIAMOND,EMERALD,COAL}`，或 `{market:5}` — 变化最大的五种。点击即可**从大厅也能**打开该地图的交易所：用该地图的钱付款，物品送到该地图的 `/ibmail`。出售只能在地图本身进行，以免一个地图的物品变成另一个地图的钱。不用全息图：`/market anarchy`，动作 `market:anarchy`。

<a id="player-shops"></a>
## 33. 玩家商店：橱窗与搜索

商店仍然是箱子上的 `[Trade]` 告示牌（[商店告示牌](#signs)）：

```text
[Trade]
64
diamond
B 500 : S 400
```

`B` — 店主以 500 出售 64 颗钻石，`S` — 以 400 收购 64 颗。1.5.0 新增：

- **橱窗** — 商品连同价格悬浮在箱子上方。空商店不显示。同一箱子上的多个告示牌轮流显示。
- `/findshop diamond` — 本地图哪里卖钻石：便宜且有货的排在前面，显示库存、坐标和距离。`/findshop hand` — 搜索手中的物品。
- `/myshops` — 你的商店和剩余库存；空的排在前面。
- **服务器告示牌** — 管理员放置的 `[Buy]` 和 `[Sell]` 也会出现在 `/findshop` 中，标注**服务器商店**，并显示地图和坐标。关闭：`player-shops.server-signs: false`。更新前的告示牌点击一次后进入列表。

更新前放置的商店，在有人第一次点击其告示牌后会加入列表。传送到商店默认关闭，因为在 PvP 地图上会成为逃跑手段。

```yaml
# plugins/IBEconomy/shops/player-shops.yml
player-shops:
  teleport:
    enabled: true
    cooldown-seconds: 60
```

还需要给玩家 `ibeconomy.findshop.teleport`。插件会在商店旁寻找安全的位置。

<a id="sell-chests"></a>
## 34. 自动出售箱与出售魔杖

<p align="center"><img src="images/gallery/1.5.0-menus.png" alt="管理区与自动出售箱窗口（1.5.0）" width="800"></p>

**自动出售箱**每分钟按 `/sell` 价格出售一次箱内物品。可手动放入，也可用漏斗运入。**出售魔杖**右键点击即可出售任意你能打开的箱子中的物品。两者都只在主人在线时工作。

`/sellchest`（或 `/ibmenu` 中的按钮）会打开窗口：使用说明、今天还能赚多少，以及点击即可购买的箱子和魔杖。`/sellchest info` 会在聊天中显示上限。

```text
/sellchest
/sellchest buy
/sellwand buy
/sellchest give Steve 2
/sellwand give Steve 100
/sellwand give Steve 0
```

`give` 供管理员使用（`ibeconomy.sellchest.admin`）；数字表示箱子数量或魔杖次数，`0` — 无限魔杖。

**每日上限是硬性的。** 玩家的所有箱子和魔杖共用它，并且特意不提供「无限」：否则一座刷铁机一夜之间就会让货币贬值。超出上限的物品会留在箱子里等到明天。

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

**示例。** 一座农场每天产 3000 个铁锭，每个 4，共 12000。上限为 10000 时，箱子出售 2500 个，剩下 500 个等到第二天。VIP 可全部卖出。

- 只有主人能打开和破坏箱子，爆炸不会损坏它。破坏后仍掉落为自动出售箱。
- **魔杖无法用来偷别人的箱子。** 在领地内（私有方块和 WorldGuard 区域），只有领地主人能使用 — `wand.claims: owner`。其他值：`members` — 成员也可以，`never` — 任何领地都不行，`any` — 仅由保护插件决定。对你无法打开的箱子、他人的商店和自动出售箱也无效；大箱子会检查两半。该规则对管理员同样有效。
- **魔杖需要权限** `ibeconomy.sellwand.use`，购买和使用都需要；默认只有管理员（OP）拥有。赞助者示例：`/lp group vip permission set ibeconomy.sellwand.use true`。
- 加成不会提高这项收入（`use-boosters: false`）；即使允许，上限仍然有效。
- 出售价格在[编辑器](#editor)或 `shops/prices.yml` 中修改。

<a id="command-costs"></a>
## 35. 付费命令

为**任意插件**的命令收费：`/home`、`/rtp`、`/fly`、`/repair`…… 约 60 个常用命令已列出，价格为 0，即免费。填上金额，命令就变为付费。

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

- `100` — 主要货币，`"5 rubies"` — 其他货币，按 `currencies/` 中的文件名。
- `"kit vip"` 只对 `/kit vip` 收费，其他礼包仍免费。
- 能识别同一命令的其他名称：`tpa` 的价格对其别名同样有效。
- 钱不够，命令不会执行。没有该命令的权限，则不扣费。
- `confirm-from: 1000` — 对昂贵的命令先显示价格并要求再次输入。
- 命令所属插件可能在付款后拒绝执行（例如冷却中）；这笔钱不会退回，因此不要给冷却时间长的命令定高价。
- 以玩家身份执行命令的菜单按钮不收费：请在菜单本身设置价格。
- 对某些人免费：`ibeconomy.commandcost.bypass` — 全部，`ibeconomy.commandcost.free.home` — 单个命令。

玩家用 `/cmdprices` 查看列表。修改价格最简单的方式是[编辑器](#editor)。

<a id="votes"></a>
## 36. 投票奖励

玩家在服务器列表网站为你的服务器投票并获得礼物。需要 **Votifier** 或 **NuVotifier** 来接收网站的投票。安装后在网站填写其密钥和端口，IB Economy 会自动连接。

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

- `money` 和 `commands` — 每次投票。`streak` — 连续多天的额外礼物。`party` — 共同目标：一起达到 50 票，所有在线玩家都有礼物。
- 玩家不在线时，奖励会等他上线。
- `/vote` — 可点击的网站、你的票数和连续天数；`/vote top` — 排行。
- **无需网站的测试：** `/vote test <名字>`（权限 `ibeconomy.vote.admin`）。
- 如果安装了 VotingPlugin，`/vote` 仍归它使用。

<a id="auto-balance"></a>
## 37. 自动平衡（默认关闭）

老服务器上钱越积越多，物价上涨。自动平衡每天查看一次货币增长速度，并略微调整**收入**：`/sell` 价格、职业、击杀怪物和挖矿的收入。它绝不会改动玩家余额。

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

**示例。** 目标是每天增长 1%，而实际增长了 4%。明天收入为 95%，后天 90.3%，依此类推，直到增长恢复正常，但不会低于 60%。如果钱变少，收入会上升，最高 130%。

建议先用 `report-only: true`：几天内只有报告（`/autobalance`），不做任何改变。数据看起来合理后再设为 `false`。`/autobalance run` — 立即计算，`/autobalance reset` — 恢复 100%。

<a id="dupe-watch"></a>
## 38. 刷物品检测

复制出来的钻石一天就能毁掉经济。插件每两分钟统计一次贵重物品：背包、末影箱，以及其中的潜影盒和收纳袋。如果玩家增加的数量超过了从地面、箱子、拍卖行、商人和商店可能获得的数量，管理人员会看到带坐标的警报。

```yaml
# plugins/IBEconomy/admin/dupe-watch.yml
dupe-watch:
  interval-minutes: 2
  items:
    DIAMOND: 192
    NETHERITE_INGOT: 16
    ELYTRA: 3
```

数字表示「凭空出现」多少个就可疑。一个钻石块按 9 颗钻石计算。

- `/dupecheck` — 最近的警报，`/dupecheck <名字>` — 玩家拥有多少贵重物品。
- **警报是检查的理由，不是证据。** 其他插件的商店和礼包给的物品也可能触发。插件本身不会没收任何东西。
- 拥有 `ibeconomy.protection.alerts` 的玩家能看到警报。`freeze: true` 还会冻结玩家的钱，直到 `/ibe unfreeze`。
- 它看不到一切：例如在地上复制后再捡起的物品，看起来就像普通拾取。
- `mark-items` 会给鞘翅、三叉戟和下界合金装备加上隐藏编号；两个编号相同的物品必定是复制品。默认关闭：其他会完整比较物品的插件可能无法再识别带标记的物品。

<a id="v150-actions"></a>
### 新功能的按钮、全息图和 NPC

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

前八行用于[自定义菜单](#custom-menus)，后面是全息图和 Citizens NPC。默认的 `/ibm` 和 `/ibmenu` 会自动加入新按钮；你的旧版本保存在 `menus/before-1.5.0/` 和 `config.yml.before-1.5.0`。

<a id="v150-placeholders"></a>
### 新功能的占位符

| Placeholder | 显示内容 |
|---|---|
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | 你的求购单 · 本地图的 · 全部 |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | 物品价格、一天内变化、买入价和卖出价 |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | 你的商店 · 空的 · 全部 |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | 自动出售箱：今天剩余、上限、已售（也有 `_formatted`、`_short`）、箱子数量 |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | 票数 · 连续天数 · 共同目标：当前、目标、还差 |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | 命令价格 · 自动平衡后的收入，% |

用于 TAB、计分板、全息图和菜单。示例：

```text
&f%ibeco_market_diamond% %ibeco_market_diamond_change%
&f%ibeco_orders_mine% / %ibeco_orders_total%
&f%ibeco_sellchest_left_formatted% / %ibeco_sellchest_limit_formatted%
&f%ibeco_votes_party% / %ibeco_votes_party_goal%
&f/home: %ibeco_command_price_home%
```

<!-- 1.5.1 -->
<a id="achievements"></a>
## 39. 成就：`/achievements` (1.5.1)

带奖励的一次性目标，**每张地图独立**：在无政府地图完成的不计入生存地图，大厅中什么都不计。已内置并启用十个；达成后立即发奖。列表在 `game/achievements.yml`：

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

- `type` — 统计内容：`earn-money`、`sell-items`、`sell-money`、`mine`、`kill`、`quest`、`case-open`、`auction-sell`、`auction-buy`、`daily-streak`、`collection`、`contract`。转账、玩家交易和赌场不算收入。`filter: DIAMOND` 只统计该矿石、怪物或箱子。
- `reward` — 本地图金钱、`currency`、`items: ["DIAMOND:5"]` 以及控制台命令 `commands`（`%player%`、`%map%`）；`text` 是它们在菜单中的名称。玩家离线或在其他地图时，金钱立即到账，物品和命令在其进入本地图时发放。
- `title` — 称号：玩家在菜单中佩戴，`%ibeco_title%` 通过你的聊天插件显示在聊天、Tab 或头顶。
- 只统计更新之后的行为。`/achievements reset Steve anarchy` 重置一名玩家；`reset-on-wipe: true` 在该地图金钱重置后让所有人重新开始。

<a id="collections"></a>
## 40. 收藏：`/collections` (1.5.1)

集齐一套物品并上交（可分批），获得金钱和箱子钥匙。无政府地图有五套（掠夺者、矿石、下界、怪物、末地），生存地图有五套（鱼、作物、花、矿石、木材）。自定义在 `game/collections.yml`：

```yaml
collections:
  virus-food:
    maps: [virus]
    icon: BREAD
    name: "&6Baker"
    items: ["BREAD:64", "CAKE:4", "PUMPKIN_PIE:16", "COOKIE:64"]
    reward: {money: 800, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- **如何计数：** 不会自动计数。玩家打开收藏并点击「全部上交」（或单个物品）：物品从背包中扣除并计入，多余的保留。进度会保存：今天 20，明天 44。全部上交后立即获得金钱和钥匙。每张地图一次奖励。（成就相反：自动计数，不收取任何物品。）
- **用鼠标：** `/ibe editor` → 收藏 → 新建收藏。点击背包中的物品即可连同数量添加（物品仍归你）；在物品上：点击 +1，右键 −1，Shift+点击 输入数字，Shift+右键 移除。上方：名称、地图、图标、金钱和箱子钥匙。保存后玩家立即可见。现成的收藏也可在此修改、关闭和删除。
- 点击某个物品只上交它，「全部上交」取走所有还缺的物品。只接受普通物品，附魔或改名的不会被误收。
- 在大厅 `/collections survival` 可查看该地图的收藏，但必须在该地图上交。
- 没有名为 `anarchy` 和 `survival` 的地图？首次启动时，生存收藏会对所有地图生效。

<p align="center"><img src="images/gallery/1.5.1-achievements-collections.png" alt="成就和收藏 (1.5.1)" width="800"></p>

<a id="contracts"></a>
## 41. 服务器合同：`/contracts` (1.5.1)

「24 小时内上交 5000 铁」：整张地图一起完成，奖励按贡献分配。例如奖励 30000，Alex 交 3000 铁，Steve 交 2000 —— Alex 得 18000，Steve 得 12000。贡献达 5% 者还可获得额外奖励：箱子钥匙。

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

- **用鼠标：** `/ibe editor` → 合同 → 新合同。点击背包中的物品，设置数量、小时、奖励和地图，然后「立即开始」或「保存为模板」。
- **自动：** 合同结束一小时后，插件会为该地图从 `game/contracts.yml` 随机选取模板。关闭：`contracts.auto.enabled: false`。
- `money: auto` — `/sell` 价格 × 数量 × 1.5，因此上交总比直接出售划算。
- 时间到了？已上交部分会付款（`pay-partial`）。管理员停止的合同同样付款。
- 玩家：点击 — 上交 64，Shift+点击 — 全部。`max-share-percent: 40` 防止一人包揽整个合同。

**示例：先到先得。** 管理员想要一本锋利 V 附魔书，出价 50,000：

1. 把一本完全相同的书放进背包 — 这只是样品，仍归你所有。
2. `/ibe editor` → 合同 → 新合同 → 点击背包中的书。
3. 数量 — Shift+点击 → `1`。设置小时数、地图和奖励 `50000`。
4. 「立即开始」。第一个在 `/contracts` 上交这本书的玩家获得全部奖励。

物品必须完全一致：锋利 V 加上另一个附魔的书不算。上交的物品会消失。这样的物品不能保存为模板，只能立即开始。

**想自己得到物品，或用红宝石付款？** 请用[求购单](#orders)：手持样品输入 `/orders create hand 1 100 rubies`。100 红宝石会先从你这里扣除并保留；第一个带来相同物品的人得到它们，物品会送到你的 `/ibmail`。普通玩家也可以创建求购单。

<a id="live-auction"></a>
## 42. 现场拍卖：`/bid` (1.5.1)

服务器每小时在至少有两名玩家的随机地图上拍卖一件稀有物品。出价显示在聊天中；普通 `/ah` 不受影响。拍品在 `shops/live-auction.yml`：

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

- 用 `/bid` 或点击全息打开窗口：出价按钮（最低、+10%、+25%、+50%）和自定义金额。也可在大厅出价（`auction.live.bids-from-hub`）：钱从拍卖所在地图扣除，获胜者进入该地图后立即获得奖品。
- 出价立即扣款；一旦有人出价更高，钱立刻退还。获胜者的钱进入国库，因此拍卖会回收流通中的货币。
- 最后 10 秒内的出价会延长拍卖，无法靠最后一秒点击获胜。
- `weight` — 拍品出现频率（`0` — 仅手动），`maps` — 地点。拍品可以是物品或命令：钥匙、头衔、宠物。
- 服务器中途崩溃？出价会在下次启动时退还。

<p align="center"><img src="images/gallery/1.5.1-contracts-auction.png" alt="合同、现场拍卖、礼物 (1.5.1)" width="800"></p>

<a id="my-stats"></a>
## 43. 我的统计：`/mystats` (1.5.1)

钱从哪来、到哪去：今天、7 天或 30 天，带柱状图和主要来源与支出。按钮可切换货币和地图。每笔操作仍在 `/history` 中。

- 退款不算收入：被超过的出价或关闭的求购单只会减少支出。
- 管理员可查看任何人：`/mystats Steve month anarchy`（`ibeconomy.mystats.others`）。

<p align="center"><img src="images/gallery/1.5.1-stats.png" alt="我的统计：日、周、月 (1.5.1)" width="800"></p>

<a id="gifts"></a>
## 44. 赞助商店送礼 (1.5.1)

在 `/donateshop` 中右键商品，或在购买窗口点击「送给朋友」，然后选择头像或输入名字。你付款，朋友收到。

- 朋友离线 — 上线时收到。商品绑定地图 — 在那里等待。
- 朋友已拥有该头衔，或商品不适合其头衔 — 钱退还给赠送者。
- 不可赠送的商品：`donation-shop.gifts.not-for-gift: [vip-30]`。

<a id="case-editor"></a>
## 45. 用鼠标编辑箱子：`/ibe editor` → 箱子 (1.5.1)

你的所有箱子都能立即打开；编辑器写入与命令相同的 `cases/cases-templates.yml`。**示例：** 打开箱子 → 上方地图按钮 → 无政府 → 「独立奖品：从空列表开始」→ 点击背包中的下界合金锭 → 「+ 金钱」→ `5000`。现在该地图有两个独立奖品，钥匙和价格仍共用。

- 点击背包中的物品会连同附魔和名称一起加入；物品仍归你。
- 对奖品：点击 +1、右键 −1 权重，Shift+点击 — 更换稀有度，Shift+右键 — 输入准确数字或删除。真实概率（%）立即显示。
- 上方按钮：金钱、头衔、钥匙、图腾、等级、命令。下方：无钥匙价格以及是否需要钥匙。
- 新箱子也在此创建；放到方块上：`/ibcase create spawn1 event`。

**用简单的话解释地图按钮。** 想象箱子有一张奖品清单。通常整个服务器只有一张：窗口中叫 **「所有地图」**。改了它，各处的奖品都会改变。如果不需要每张地图奖品不同，就不用碰这个按钮。

但一张地图也可以有自己的清单。**示例：** 箱子里有钻石和鞘翅，而在无政府地图想掉落 TNT。

1. 打开箱子，点击地图按钮直到显示「无政府」。边框变灰：它还没有自己的清单，掉落与其他地方相同。
2. 点击下方「无政府 的独立奖品：从空列表开始」。边框变紫：这张清单只用于无政府地图。
3. 点击背包中的 TNT。完成。

| 在哪里打开箱子 | 掉落什么 |
|---|---|
| 无政府 | TNT |
| 生存、Virus 和其他所有地图 | 钻石或鞘翅 |

钥匙和价格在所有地图上相同。

**只在一张地图移除一个奖品。** 例如金苹果不应在 Virus 掉落，但在其他地图保留：

1. 打开箱子，点击地图按钮直到显示「Virus」。
2. 点击下方绿色按钮「Virus 的独立奖品：复制一份」。Virus 现在有相同的奖品，但可以单独修改；边框变紫。
3. Shift+右键 点击苹果 → 「删除」（Shift+点击）。
4. 完成，关闭窗口即可。**无需保存：每次点击都会立即写入。** 检查：Virus 没有苹果，「所有地图」中仍然有。

选择哪个按钮：**绿色「复制一份」** — 修改或移除少量奖品；**「从空列表开始」** — 该地图需要完全不同的奖品时。

**箱子窗口的所有按钮**

| 按钮 | 作用 |
|---|---|
| **地图** | 打开的是谁的奖品清单。**所有地图** — 各处奖品相同；具体地图 — 只用于该地图。点击切换下一张，最后一张之后回到「所有地图」 |
| **独立奖品：复制一份 / 从空列表开始**（灰色边框） | 给地图建立自己的清单：带相同奖品以便修改几个，或空清单。为空时掉落与其他地方相同 |
| **恢复为与其他地方相同的奖品** | Shift+点击 删除该地图自己的清单 |
| **+ 金钱、+ 头衔、+ 钥匙、+ 图腾、+ 等级、+ 命令** | 添加非物品奖品；在聊天中输入数值：`500`、`25 rubies`、`7d`。命令可在竖线后加名称：`give %player% diamond 5 \| &b5 颗钻石` |
| **奖品** | 权重和真实概率：权重 60 + 30 + 10 即 60%、30% 和 10% |
| **无钥匙价格** | 没有钥匙时打开的费用。`0` — 不能用钱打开 |
| **用钥匙打开：开** | 钥匙可打开箱子，有价格时也可用钱 |
| **用钥匙打开：关** | 钥匙完全无效：只能用钱或按时间免费打开（`free-every-hours`） |

<p align="center"><img src="images/gallery/1.5.1-case-editor.png" alt="编辑器和鼠标编辑箱子 (1.5.1)" width="800"></p>

<a id="doctor"></a>
## 46. 检查设置：`/ibe doctor` (1.5.1)

读取你的设置，指出问题及修复方法。**不做任何修改。** 编辑器中也有按钮。

- 刷钱漏洞：物品买价低于卖价 — 检查每张地图上的商人、菜单和 `/sell`，也包括合成。
- 不属于任何地图的世界、列表中错误的地图名、损坏的 yml 及行号。
- 无效的箱子奖品和奖励：缺少钥匙、头衔、货币、物品或命令。

<a id="shop-import"></a>
## 47. 来自 ShopGUI+ 和 EconomyShopGUI 的商店 (1.5.1)

把它们的文件夹放入 `plugins/`（插件本身可移除）并运行命令：先预览，确认前不写入任何内容。每个分类成为 `menus/` 中的分页菜单，另有一个包含所有分类的菜单。

```text
/ibe import shopgui
/ibe import economyshopgui
/ibe confirm
/ibmenus open shopgui
```

- 价格换算为单件，并按不利于玩家的方向取整。卖价高于买价的商品以红色列出 — 请在开店前修正。
- 附魔和命名物品、药水、刷怪笼和命令会被跳过并列出。
- 你的 `prices.yml`、商人和菜单不变。若要用 `/shop` 打开，在 `menus/shopgui.yml` 中加入 `command: shop`。

<a id="web-manage"></a>
## 48. 网站管理与 Discord 报告 (1.5.1)

**两者默认关闭。** `web-panel.manage.enabled: true` 会在网页面板加入「管理」页：给予或扣除金钱、修改 `/sell` 价格、开关功能。

- 知道令牌的人可以修改经济：请将面板置于 HTTPS 或防火墙之后。`max-amount` 限制单次金额。
- 每个操作都会连同 IP 写入 `admin-actions.log`，并出现在玩家的 `/history` 中。

**每日报告**（`daily-report.enabled: true`，需要 Discord webhook）：每天一次 — 金钱总量、产生与消失的数量、主要来源和最富有的玩家。`/ibe report` 立即显示，`/ibe report discord` 发送。

<a id="wipe-schedule"></a>
## 49. 定时重置金钱 (1.5.1)

**默认关闭。清零余额，不影响世界和物品。** 与 `/ibe reset` 相同：备份、赛季存入名人堂（往季全息图照常工作）、清零，最后才给优胜者发奖。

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

- 提前一天、一小时、10 分钟和一分钟提醒玩家（`warn-minutes`）。
- 无法把钱带过重置：求购单、出价、定期存款和悬赏会先退还并一起清零，该地图的旧支票失效（`seasons.clear-frozen`）。手动 `/ibe reset` 也同样适用。
- 若当时服务器关闭，未超过 6 小时则执行，否则等待下一个日期。
- 请先在服务器副本上测试。日期由 `%ibeco_wipe_date%` 和 `%ibeco_wipe_time%` 显示。

<a id="v151-files"></a>
## 50. 文件夹、全息图、占位符

从 1.5.1 起，插件文件按文件夹整理。首次启动时**自动迁移**，内容不变；插件目录中的 `FILES.txt` 说明各文件位置。

**无需手动操作，也不会丢失任何内容。** 你只需更换 jar 并启动服务器，插件会自动创建文件夹并把每个文件放到位。你的价格、商人、箱子、礼包、全息以及修改过的所有内容都保持原样，只是位置改变。余额（`data.db`）、`config.yml`、`currencies/`、`lang/` 和 `menus/` 完全不会移动。以后请在新位置编辑文件。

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

按旧教程放在旧位置的文件也会被迁移。若两处都有，使用新的，控制台会提示。要回到 1.5.0，请恢复文件夹备份。

新的全息图和按钮。在大厅加上地图名，全息图就显示并打开该地图：

```text
/ibholo create ct contracts anarchy
/ibholo create ac achievements survival
/ibholo create la liveauction
/ibholo create b1 button collections:survival
/npc command add ibeconomy open <p> contracts:anarchy
[action] achievements   [action] collections:survival   [action] contracts   [action] liveauction   [action] mystats
```

<p align="center"><img src="images/gallery/1.5.1-holograms.png" alt="全息：合同、成就、现场拍卖 (1.5.1)" width="800"></p>

| Placeholder | 显示内容 |
|---|---|
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | 已获得成就数与总数；末尾加地图则为该地图 |
| `%ibeco_title%` · `%ibeco_title_<map>%` | 所选称号 |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | 第一个进行中的合同：物品、已上交、数量、百分比、时间、奖励、你的贡献（`mine`） |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | 现场拍卖：拍品、出价、领先者、时间、地图、距下一场时间 |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | 一天、一周或一月的金钱：`in`、`out`、`net`（也支持 `_formatted`、`_short`） |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | 下次定时重置的日期与剩余时间 |

<a id="all-lists"></a>
## 51. 所有命令、权限和占位符

插件的完整列表集中在一处。

<details>
<summary><b>玩家命令</b></summary>

| 命令 | 别名 | 作用 | 权限 |
|---|---|---|---|
| `/balance [玩家] [货币]` | `bal`, `money` | 当前地图的余额；指定货币时显示所有地图 | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <玩家> <金额> [货币]` | | 转账。大额需要确认 | `ibeconomy.pay` |
| `/pay * <金额>` | | 给所有在线玩家转账 | `ibeconomy.pay.all` |
| `/baltop [货币] [地图] [页码] [text]` | `balancetop`, `moneytop` | 富豪榜（菜单或聊天）。参数顺序任意：`/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`；`text` — 在聊天中显示而不是菜单 | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | 接受或拒绝转账 | `ibeconomy.paytoggle` |
| `/withdraw <金额> [货币]` | `banknote` | 开支票 | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <金额\|all>\|upgrade\|info]` | | 银行；不带参数打开菜单 | `ibeconomy.bank` |
| `/exchange <从> <到> <金额> [地图]` | `convert` | 兑换货币 | `ibeconomy.exchange` |
| `/payrequest <玩家> <金额> [货币]` | `requestmoney` | 请求付款（可点击的 支付 / 拒绝） | `ibeconomy.payrequest` |
| `/history [货币] [页] [pay\|bank\|shop\|earn\|game\|admin\|other] [chat]` | `transactions` | 在菜单中查看自己的记录 | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | 共享账户：`create`、`deposit`、`withdraw`、`add`、`remove`、`delete`、`list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | 附加货币的命令（在其文件中设置） | `ibeconomy.balance` |
| `/withdraw <金额> [货币] <玩家>` | | 记名支票：只有该玩家可以兑现 | `ibeconomy.banknote.personal` |
| `/loan [take <金额>\|repay [金额\|all]]` | `credit` | 贷款 | `ibeconomy.loan` |
| `/termdeposit [open <方案> <金额>\|close <编号>]` | `term` | 定期存款 | `ibeconomy.termdeposit` |
| `/ibmenu` · `/ibmenu admin` | — | 包含所有功能的主菜单（1.21.6+ 为窗口，否则为箱子） · 主菜单的管理员部分 | `ibeconomy.menu` · `ibeconomy.menu.admin` |
| `/ibmenus [open <menu> [player]\|list\|reload]` | `cmenu` | `menus/` 中的自定义菜单：open、list、reload | `ibeconomy.menus.admin` |
| `/jobs [join\|quit <job>]` | `job` | 职业：菜单、入职、辞职 | `ibeconomy.jobs` |
| `/booster [buy <id>]` · `/booster give\|clear <player>` | `boosters`, `boost` | 收益加成：菜单、购买；管理员 give/clear | `ibeconomy.booster` · `ibeconomy.booster.admin` |
| `/ibstatue podium\|set\|move\|remove\|list` | `ibstatues` | 排行雕像：podium、set、move、remove、list | `ibeconomy.statues.admin` |
| `/ibkit [kit]` | — | 领取礼包；不写名称——你的礼包与冷却 | `ibeconomy.kit` |
| `/ibkits list\|give\|reset\|reload\|import` | `joinkits` | 礼包：list、give、reset、reload、import cmi | `ibeconomy.kits.admin` |
| `/daily` | `reward` | 每日奖励 | `ibeconomy.daily` |
| `/lottery [buy [数量] [地图]]` | `lotto` | 彩票 | `ibeconomy.lottery` |
| `/bounty [list\|set <玩家> <金额>\|<玩家>]` | `hunt` | 悬赏 | `ibeconomy.bounty` |
| `/casino [<游戏>\|stats [玩家]]` | | 赌场菜单：九种游戏，点击打开；`stats` —— 你的战绩 | `ibeconomy.casino` |
| `/coinflip [<金额> [heads\|tails]]` · `<玩家> <金额>` · `accept\|deny <玩家>` · `cancel` · `toggle` · `stats` | `cf` | 抛硬币：下注面板和挑战 | `ibeconomy.casino.coinflip` |
| `/jackpot [金额]` · `/rps <玩家> <金额>` · `accept\|deny <玩家>` | `jp` | 奖池（共同奖池）、石头剪刀布 | `ibeconomy.casino.jackpot`、`.rps` |
| `/crash [金额 [自动]]` · `cashout` · `/roulette [<red\|black\|green> <金额>]` | | 崩盘、轮盘 | `ibeconomy.casino.crash`、`.roulette` |
| `/mines [金额 [雷数]]` · `/tower [金额 [easy\|medium\|hard]]` · `/blackjack [金额]` | `bj` | 对服务器的扫雷、高塔、二十一点 | `ibeconomy.casino.mines`、`.tower`、`.blackjack` |
| `/sell [hand\|all\|<物品>]` · `/worth [物品]` | | 向服务器出售物品、查看价格 | `ibeconomy.sell`、`ibeconomy.worth` |
| `/donateshop [地图|商店 [地图]]` | `dshop` | 捐赠商店 | `ibeconomy.shop` |
| `/subscriptions` | `subs` | 自己的定期付款 | `ibeconomy.subscriptions` |
| `/coins withdraw <金额>` · `deposit [hand\|all]` | `coin` | 实体硬币 | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <金额>]` | `cbank` | 公会金库（取款：仅首领） | `ibeconomy.clanbank` |
| `/pay` |  | 不带参数：在线玩家头颅菜单 → 金额 → 确认 | `ibeconomy.pay` |
| `/trade <玩家>` · `accept` · `deny` | `ibtrade` | 安全交易物品和金钱 | `ibeconomy.trade` |
| `/halloffame <地图> [赛季]` · `/baltop <地图> season [n]` | `hof`, `seasons` | 往届赛季排行榜 | `ibeconomy.halloffame` |
| `/mapmoney [<来源>] <目标> <金额>` | `movemoney` | 把自己的钱转到另一张地图（手续费，单向） | `ibeconomy.mapmoney` |
| `/realty [list\|buy\|rent\|extend\|my\|info\|sell\|tp] <区域>` | `estate`, `houses` | 购买或租用 WorldGuard 区域 | `ibeconomy.realty` |
| `/goal` · `give <目标> <金额>` | `goals`, `crowdfund` | 服务器目标 | `ibeconomy.goal` |
| `/referral <玩家>` | `ref`, `invitedby` | 填写邀请人 | `ibeconomy.referral` |
| `/insurance [buy <天数>]` | `insure` | 死亡损失保险 | `ibeconomy.insurance` |
| `/lend <玩家> <金额> <利率> <天数>` · `accept` · `deny` · `repay` · `list` | `p2ploan` | 玩家间借款 | `ibeconomy.lend` |
| `/promo <兑换码>` | `promocode` | 使用兑换码 | `ibeconomy.promo` |
| `/ibcase [keys\|history]` | `cases`, `crates` | 你的箱子钥匙和最近的奖品 | `ibeconomy.case.use` |
| `/ah` | `auction` | 你所在地图的拍卖行（菜单） | `ibeconomy.auction` |
| `/ah sell <价格> [数量] [货币]` · `/ah bid <起拍价> [货币]` | | 上架手中物品 · 竞拍 | `ibeconomy.auction` |
| `/ah player <玩家>` · `/ah search <文字>` · `/ah my` · `/ah help` | | 某玩家的拍品 · 搜索 · 你的拍品 · 帮助 | `ibeconomy.auction` |
| `/ibmail` · `/ibmail send <玩家> [便条]` | `mail`, `parcels` | 邮箱 · 寄出手中物品 | `ibeconomy.auction` |
| `/orders [map]` · `/orders create <item\|hand> <amount> <price> [currency]` · `my` · `search <text>` | `order` | 求购单：菜单 · 创建 · 我的 · 搜索 | `ibeconomy.orders` |
| `/market [map]` · `/market buy <item> <n>` · `/market sell <item> <n\|all>` |  | 带图表的交易所 · 买 · 卖 | `ibeconomy.market` |
| `/clan` · `create <name> <tag>` · `list` · `join` · `leave` · `invite` · `accept` · `deny` · `kick` · `role` · `transfer` · `bank` · `chest` · `home` · `sethome` · `delhome` · `chat` · `tag` · `levels` · `settings` · `rename` · `desc` · `log` · `top` · `disband` · `base` · `tasks` · `boost` · `salary` · `bonus` · `ally` · `unally` · `war` · `fame` | `clans` | 公会：菜单、创建、加入、职位、金库、仓库、家、标签、排行榜 | `ibeconomy.clan` |
| `/cc [text]` | `clanchat` | 公会聊天 | `ibeconomy.clan` |
| `/ac <text>` | — | 发送给公会和盟友 | `ibeconomy.clan` |
| `/dmarket [map]` · `player` · `search` · `my` | `rubymarket` | 赞助市场：用红宝石买物品 | `ibeconomy.dmarket` |
| `/dmarket sell <price> [amount]` |  | 用红宝石出售手中物品 | `ibeconomy.dmarket` |
| `/topkills [day\|week\|wipe\|all] [map\|server]` · `/toponline` | `killtop`, `playtop` | 击杀榜 · 时长榜 | `ibeconomy.playertops` |
| `/ah prices [item]` |  | 拍卖行价格历史 | `ibeconomy.auction` |
| `/findshop [item\|hand]` · `/myshops` | `shops` | 在本地图找商店 · 我的商店 | `ibeconomy.findshop` |
| `/sellchest` · `/sellchest buy` · `/sellwand buy` |  | 你的上限和箱子 · 购买箱子或魔杖 | `ibeconomy.sellchest` |
| `/cmdprices` |  | 付费命令及价格 | `ibeconomy.commandcost.list` |
| `/vote` · `/vote top` |  | 投票网站、你的票数 · 排行 | `ibeconomy.vote` |
| `/achievements [map]` | `ach` | 你所在地图的奖励目标 | `ibeconomy.achievements` |
| `/collections [map]` | `collection` | 你所在地图的收藏：上交物品 | `ibeconomy.collections` |
| `/contracts [map]` | `contract` | 你所在地图的服务器合同 | `ibeconomy.contracts` |
| `/bid` · `/bid <amount>` | `liveauction` | 现场拍卖：打开、出价 | `ibeconomy.auction.live` |
| `/mystats [day\|week\|month] [map]` | `moneystats` | 你的收支，带柱状图 | `ibeconomy.mystats` |
| `/quests` | `tasks` | 每日和每周任务 | `ibeconomy.quests` |
| `/path [地图]`（1.5.7） | `newbie` | 新手之路：步骤和奖励 | `ibeconomy.path` |
| `/moveitems [地图]`（1.5.8） | `itemmove` | 在无政府地图之间转移物品 | `ibeconomy.moveitems` |
| `/arena [id]`（1.6.0） | | 竞技场窗口；`/arena pvp-1` 直接进这个 | `ibeconomy.arena` |
| `/arena leave`（1.6.0） | | 离开竞技场 | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]`（1.6.0） | | 竞技场战士排行榜 | `ibeconomy.arena` |
| `/pvp [id]`（1.6.2） | | 与 `/arena` 相同：竞技场窗口；`/pvp pvp-1` 直接进这个，`/pvp leave` 离开 | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]`（1.6.0） | | 决斗：窗口或直接挑战 | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | | 使用服务器装备决斗：自己的物品先保管再归还 | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | | 用自己的物品进行金钱对决，双方保留物品 | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | | 全部押上：赌注和败者的全部物品 | `ibeconomy.duel` |
| `/duel accept` · `/duel deny`（1.6.0） | | 接受挑战，拒绝 | `ibeconomy.duel` |
| `/duel test [arena]`（1.6.0） | | 管理员单人试用决斗场：出生点和侧边栏，无赌注；退出：`/arena leave` | `ibeconomy.admin` |
| `/pvpmode`（1.6.0） | | 是否在战斗中，新手保护 | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off`（1.6.0） | | 关闭和打开自己的 PvP | `ibeconomy.pvp.toggle` |
| `/mapevents`（1.6.0） | | 地图事件：现在有什么，下一个什么时候 | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]`（1.6.0） | | 开始或停止事件 | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]`（1.6.0） | | 传送到该地点附近约 10 格处 | `ibeconomy.mapevents.admin` |
| `/contest`（1.6.0） | | 正在进行的比赛和您的分数 | `ibeconomy.contest` |
| `/courier`（1.6.0） | | 拿包裹 | `ibeconomy.courier` |
| `/battleitems` (1.6.0) | | 战斗物品列表和配方 | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` (1.6.0) | | 给玩家战斗物品 | `ibeconomy.battleitems.admin` |
| `/trap` (1.6.0) | | 陷阱的配方和用法 | `ibeconomy.trap` |
| `/trap give <player> [amount]` (1.6.0) | | 给玩家陷阱 | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel`（1.6.0） | | 恢复完整备份；取消 | `ibeconomy.admin` |
| `/ibe restore mysql [名称]`（1.6.0） | | 从 MySQL 副本恢复文件；不写名称则显示列表 | `ibeconomy.admin` |
| `/pass` | `battlepass` | 赛季通行证 | `ibeconomy.pass` |
| `/events` | `ecoevents` | 经济活动：进行中、时间表、加成 | `ibeconomy.events` |
| `/ah <地图>` · `/quests <地图>` · `/pass <地图>` | | 打开该地图的拍卖行、任务、通行证（大厅也可） | |

</details>

<details>
<summary><b>管理员命令</b></summary>

| 命令 | 作用 |
|---|---|
| `/eco give\|take\|set <玩家> <金额> [货币] [地图]` | 修改余额。赞助商店可加 `order:<id>`：同一订单永远不会发放两次 |
| `/eco reset <玩家> [货币] [地图]` | 恢复为初始余额 |
| `/eco history <玩家> [pay\|bank\|shop\|earn\|game\|admin] [页] [货币]` | 操作记录 |
| `/eco audit [24h] [pay\|bank\|shop\|earn\|game\|admin\|other] [>sum] [currency] [page]` (1.6.2) | **所有玩家**的最近操作：按时间、按类型（`pay` `bank` `shop` `earn` `game` `admin` `other`）、按最低金额。点击打开该玩家的记录 |
| `/eco audit top [24h] [currency]` (1.6.2) | 谁从服务器获得的钱最多 |
| `/rubies give\|take\|set <玩家> <金额>` | 附加货币的同类操作 |
| `/ibeconomy reload` | 重新加载配置、货币和文本 |
| `/ibeconomy info` · `currencies` · `groups` | 状态、货币列表、地图列表 |
| `/ibeconomy network` | 网络：哪些服务器正在运行 |
| `/ibeconomy reset <货币> <地图\|all> <金额> [--force]` | 清空某地图的货币。受保护的货币需要 `--force` |
| `/ibeconomy startbalance <货币> <地图> <金额\|default>` | 某地图新玩家的初始余额 |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | 导入余额（CMI、XConomy 和 TNE 读取其 SQLite 数据库） |
| `/ibeconomy import sqlite` | 把 `data.db` 的全部内容移到 MySQL |
| `/contracts start <preset\|random> [map]` · `/contracts stop <id>` · `/bid start <lot\|random> [map]` · `/bid stop` · `/achievements reset <player> [map]` | 开始或停止合同、现场拍卖；重置成就 |
| `/ibeconomy doctor` · `/ibeconomy report [discord]` · `/ibeconomy import shopgui\|economyshopgui` | 检查设置；经济报告；导入商店 |
| `/ibeconomy hide\|unhide <玩家>` | 在排行榜中隐藏玩家 |
| `/ibeconomy players` | 管理菜单：玩家 → 余额，点击给予或扣除；「← 返回」回到玩家列表；地图按钮选择美元发放到哪张地图（不会是大厅） |
| `/ibeconomy menu` (1.6.2) | 打开你所在地图的菜单，与 `/ibm` 相同 |
| `/ibeconomy update` | 立即检查新版本 |
| `/ibeconomy welcome [玩家]` | 显示进入欢迎信息 |
| `/ibeconomy backup` · `backups` · `restore <文件>` | 备份 |
| `/ibeconomy freeze\|unfreeze <玩家>` · `frozen` | 保护：冻结玩家的资金 |
| `/ibeconomy confirm` · `cancel` | 确认或取消清档、导入或恢复 |
| `/eco undo <编号>` | 撤销操作（`/eco history` 中的 `#编号`）；转账会退还给付款人. `/eco undo <玩家>` 显示该玩家最近的操作；`/eco history` 中的行可点击 |
| `/eco stats [天数]` | 经济统计：总额、按类型产生和回收的资金 |
| `/treasury` · `give <玩家> <金额> [货币] [地图]` · `take <金额> [货币] [地图]` · `add <金额> [货币] [地图]` | 服务器国库 |
| `/toprewards` | 排行奖励：周期、奖金、剩余时间 |
| `/toprewards payout <周期>` | 立即发放排行奖励并开始新周期 |
| `/ibtrader holo <id\|all> <setting> <value>` · `/ibcase holo` · `/ibstatue holo` | 已放置的 NPC、箱子、雕像的文字 |
| `/clanadmin list \| info \| rename \| leader \| kick \| xp \| bank \| vault \| log \| freeze \| delete \| spy \| base <tag> [remove] [map] \| point create\|delete\|list` | 管理任何公会 |
| `/privat` · `info` · `add\|remove <玩家>` · `list` · `view` · `menu` · `toggle` | 方块领地 |
| `/privat repair` · `upgrade` · `shield <小时>` · `hide` · `holo [on\|off]` · `effects` · `shop` · `sethome` | 领地：修复、护盾、隐藏、效果、商店 |
| `/phome [n]` · `/privat home [n]` | 传送到你的领地 |
| `/privat give <玩家> <种类> [数量]` · `delete` · `list <玩家>` · `cleanup [180] [map] [confirm]` | 管理员：领地 |
| `/lottery draw` | 立即开奖 |
| `/loan info <玩家>` · `forgive <玩家>` | 查看或免除玩家的贷款 |
| `/ibeconomy open <玩家> <动作>` | 为玩家打开菜单：`bank`、`top`、`shop`、`daily`、`lottery`、`realty`、`exchange`、`trader:<id>`, `case:<id>`、`casino:<游戏>`、`command:...` 等（其他插件的 NPC、按钮） |
| `/ibholo create [名称] <模板> [参数]` · `templates` · `set` · `text` · `move` · `delete` · `list` · `refresh` | 67 种模板的全息图：排行榜、矿场、目标、彩票、国库、活动、公告板、个人余额、按钮；动画、尺寸、背景、点击动作（也可用 `/ibe holo`） |
| `/ibtrader create <id> [模板\|生物] [地图]` · `presets` · `additem` · `addcommand` · `addtrade` · `set` · `move` · `list` · `info` · `open` · `delete` | NPC 商人：用钱买卖的商店、村民交易窗口、打开菜单的职员 |
| `/ibcase create <id> <template> [地图]` · `delete` · `list` · `templates` · `givekey <player> <template> [n] [virtual\|item]` · `takekey` · `givetotem` · `additem` · `open` · `addprize` · `template create\|set\|map\|removeitem\|delete\|info` | 箱子：放在方块上、发放钥匙和图腾、添加奖品 |
| `/slots create <id>` · `delete <id>` · `list` | 老虎机：你看着的方块变成老虎机 |
| `ibtopup <玩家> <数量> [支付编号]` | 从控制台或网站充值捐赠货币；同一支付编号绝不会发放两次 |
| `/ibeconomy reset ...`（1.2.0） | 清档前：备份所有余额，并把地图排行保存为赛季 |
| `/realty add <区域> sale <价格> [货币] [世界]` · `add <区域> rent <价格> <天数> ...` · `remove\|free <区域>` · `cleanup [180] [map] [confirm]` | 上架 WorldGuard 区域、下架、收回 |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | 自动刷新的矿场 |
| `/goal create <id> <金额> [名称]` · `addcmd <id> <命令>` · `clearcmd` · `delete` · `reset <目标>` | 在游戏中开启服务器目标（game/goals.yml）、添加命令、删除、重新开始 |
| `/ah admin list [玩家]` · `/ah admin remove <id>` · `/ah admin clear <玩家>` | 拍卖行拍品：列表 · 下架一个 · 下架某玩家的全部 |
| `/pass addxp <玩家> <经验>` | 给予赛季通行证经验 |
| `/ibe setup` · `/ibe editor` · `/ibe language <auto\|ru\|en…>` | 设置向导 · 编辑器 |
| `/ibe search <词>` · `/ibe find`（1.5.7） | 搜索设置 |
| `/path start\|stop [玩家]`（1.5.7） | 重新开始或取消新手之路 |
| `/sellchest give <player> [n]` · `/sellwand give <player> [uses]` | 给予自动出售箱 · 魔杖（0 — 无限） |
| `/vote test <player>` | 测试投票 |
| `/autobalance` · `run` · `reset` | 自动平衡：报告 · 立即计算 · 恢复 100% |
| `/dupecheck` · `/dupecheck <player>` | 刷物品警报 · 玩家的贵重物品 |

`/ibeconomy` 也可以写成 `/ibe` 或 `/ibeco`。每个管理员操作都会写入 `admin-actions.log`。

</details>

<details>
<summary><b>全部权限</b></summary>

| 权限 | 默认 | 含义 |
|---|---|---|
| `ibeconomy.balance` | 所有人 | `/balance` |
| `ibeconomy.balance.others` | 所有人 | 查看他人余额 |
| `ibeconomy.pay` | 所有人 | `/pay` |
| `ibeconomy.baltop` | 所有人 | `/baltop` |
| `ibeconomy.paytoggle` | 所有人 | `/paytoggle` |
| `ibeconomy.banknote` | 所有人 | `/withdraw` |
| `ibeconomy.bank` | 所有人 | `/bank` |
| `ibeconomy.exchange` | 所有人 | `/exchange` |
| `ibeconomy.payrequest` | 所有人 | `/payrequest` |
| `ibeconomy.history` | 所有人 | `/history` |
| `ibeconomy.account` | 所有人 | `/account` |
| `ibeconomy.pay.all` | op | `/pay *` |
| `ibeconomy.eco` | op | `/eco` 及货币命令的管理子命令 |
| `ibeconomy.eco.history` | op | `/eco history` |
| `ibeconomy.eco.audit` | op | `/eco audit` (1.6.2) |
| `ibeconomy.admin` | op | `/ibeconomy` 及以上全部 |
| `ibeconomy.protection.alerts` | op | 接收保护提醒 |
| `ibeconomy.protection.bypass` | 无人 | 永不被自动冻结 |
| `ibeconomy.bypass.tax` | 无人 | 免转账税 |
| `ibeconomy.bypass.cooldown` | 无人 | 无转账冷却 |
| `ibeconomy.bypass.playtime` | op | 可在满足 `pay.min-playtime-minutes` 之前转账 |
| `ibeconomy.top.exempt` | 无人 | 永不显示在排行榜 |
| `ibeconomy.banknote.personal` | 所有人 | 记名支票 |
| `ibeconomy.loan` · `termdeposit` · `daily` · `lottery` · `bounty` · `coinflip` | 所有人 | 1.1 玩家命令 |
| `ibeconomy.sell` · `worth` · `shop` · `subscriptions` · `coins` · `clanbank` | 所有人 | 1.1 玩家命令 |
| `ibeconomy.eco.undo` · `eco.stats` | op | `/eco undo`、`/eco stats` |
| `ibeconomy.treasury` · `treasury.manage` | op | 查看和管理国库 |
| `ibeconomy.loan.admin` · `lottery.admin` | op | `/loan info\|forgive`、`/lottery draw` |
| `ibeconomy.open` | op | `/ibeconomy open` |
| `ibeconomy.tax.exempt` | 无人 | 免财富税 |
| `ibeconomy.deathloss.exempt` | 无人 | 死亡不掉钱 |
| `ibeconomy.bounty.exempt` | 无人 | 不能被悬赏 |
| `ibeconomy.bypass.paylimit` | 无人 | 无每日转账上限 |
| `ibeconomy.daily.vip` · `daily.premium` | 无人 | 每日奖励倍率（`daily.multipliers`，可添加任意权限） |
| `ibeconomy.trade` | 所有人 | `/trade` |
| `ibeconomy.sign.use` | 所有人 | 使用商店告示牌 |
| `ibeconomy.sign.create.trade` | 所有人 | 创建自己的 `[Trade]` 告示牌 |
| `ibeconomy.sign.create.buy` · `sign.create.sell` | op | 创建服务器 `[Buy]` 和 `[Sell]` 告示牌 |
| `ibeconomy.sign.create.sellall` | op | 创建 `[SellAll]` 告示牌（一键卖出全部） |
| `ibeconomy.sign.admin` | op | 打开和破坏他人的商店箱子与告示牌 |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.trader.admin` | op | `/ibtrader` |
| `ibeconomy.trader.remote` | false | 1.4.8：不走到 NPC 而用菜单按钮打开商人（`…remote.<商店>` —— 单个商店） · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.trader.use` | 所有人 | 与 NPC 商人交易 |
| `ibeconomy.case.admin` | op | `/ibcase` |
| `ibeconomy.case.use` | 所有人 | 开启箱子 |
| `ibeconomy.casino` · `casino.<游戏>` | 所有人 | 赌场菜单和每个游戏（`coinflip`、`jackpot`、`rps`、`crash`、`roulette`、`mines`、`tower`、`slots`、`blackjack`）；旧的 `ibeconomy.coinflip` 依然有效 |
| `ibeconomy.casino.admin` | op | `/slots create\|delete` |
| `ibeconomy.casino.unlimited` | 无人 | 赌场无每日次数限制 |
| `ibeconomy.jobs.vip` | 无人 | 可同时拥有更多职业 |
| `ibeconomy.dupewatch.bypass` | 无人 | 不受防复制监控检查 |
| `ibeconomy.update.notify` | op | 进入时提示 IB Economy 新版本 |
| `ibeconomy.topup` | 无人 | 玩家使用 `ibtopup`（仅当 `donations.console-only: false`）；控制台从不需要 |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | 所有人 | 1.2.0 玩家命令和收入 |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free\|cleanup`、`/ibmine`、`/goal reset` |
| `ibeconomy.toprewards` | 所有人 | `/toprewards` (1.2.1) |
| `ibeconomy.clan` | 所有人 | `/clan`, `/cc` — 公会与公会聊天 |
| `ibeconomy.clan.admin` | OP | `/clanadmin` — 管理任何公会，查看公会聊天 |
| `ibeconomy.dmarket` | 所有人 | `/dmarket` — 赞助市场 |
| `ibeconomy.playertops` | 所有人 | `/topkills`, `/toponline` — 击杀榜和时长榜 |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | 所有人 | 领地、`/phome` |
| `ibeconomy.privat.admin` | op | 给予、删除、打开和破坏任何领地 |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | 无人 | 更多领地：`privat.limit.5` —— 每张地图 5 个 |
| `playtime-rewards.rewards.<名称>.permission` 中的任意权限（示例 `ibeconomy.reward.vip`） | 无人 | 对应的在线奖励（`mode: best` 时取最大者） |
| `ibeconomy.earn.vip` | 无人 | 怪物和矿石收入加成（`earnings.vip-bonus-percent`） |
| `ibeconomy.alts.bypass` | 无人 | 不受小号保护检查 |
| `ibeconomy.realty.unlimited` | 无人 | 区域数量不限 |
| `ibeconomy.referral.late` | 无人 | 超过 `claim-within-minutes` 后仍可 `/referral` |
| `ibeconomy.auction` | 所有人 | `/ah` 和 `/ibmail` |
| `ibeconomy.auction.admin` | op | `/ah admin` |
| `ibeconomy.orders.admin` | op | 关闭他人的求购单 |
| `ibeconomy.findshop.teleport` | op | 从 `/findshop` 传送到商店 |
| `ibeconomy.sellchest` | 所有人 | 购买和使用自动出售箱与魔杖 |
| `ibeconomy.sellwand.use` | OP | 购买和使用出售魔杖 |
| `ibeconomy.sellchest.admin` | op | 给予、打开和破坏任意自动出售箱 |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | false | 所有命令免费 · 单个命令免费 |
| `ibeconomy.vote.admin` · `ibeconomy.autobalance` · `ibeconomy.dupewatch` | op | 测试投票 · 自动平衡 · 刷物品检测 |
| `ibeconomy.achievements` · `ibeconomy.collections` · `ibeconomy.contracts` · `ibeconomy.auction.live` · `ibeconomy.mystats` | 所有人 | 面向玩家的 1.5.1 命令 |
| `ibeconomy.contracts.admin` · `ibeconomy.achievements.admin` · `ibeconomy.mystats.others` | op | 合同、重置成就、查看他人统计 |
| `ibeconomy.quests` | 所有人 | `/quests` |
| `ibeconomy.path` | 所有人 | `/path` |
| `ibeconomy.moveitems` | 所有人 | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | 无人 | `/moveitems`: 没有每日上限，默认无人拥有 |
| `ibeconomy.arena` | 所有人 | 竞技场：进入、离开、排行榜 |
| `ibeconomy.arena.bypass` | 没有人 | 不走入口进入封闭的竞技场 |
| `ibeconomy.duel` | 所有人 | 押注决斗 |
| `ibeconomy.pvp` | 所有人 | `/pvpmode`：战斗和新手保护 |
| `ibeconomy.pvp.toggle` | 没有人 | `/pvpmode on` 和 `/pvpmode off`，还需要 `toggle.enabled` |
| `ibeconomy.combat.bypass` | 管理员 | 战斗中也能用命令 |
| `ibeconomy.mapevents` | 所有人 | 事件窗口 |
| `ibeconomy.mapevents.admin` | 管理员 | `/mapevents start`、`stop` 和 `tp`，聊天中的传送按钮 |
| `ibeconomy.contest` | 所有人 | 比赛窗口 |
| `ibeconomy.courier` | 所有人 | 拿包裹 |
| `ibeconomy.battleitems` | 所有人 | 合成、查看和使用战斗物品 |
| `ibeconomy.battleitems.admin` | 管理员 | 给予战斗物品 |
| `ibeconomy.trap` | 所有人 | 合成、查看和使用陷阱 |
| `ibeconomy.trap.admin` | 管理员 | 给予陷阱 |
| `ibeconomy.pass` | 所有人 | `/pass` |
| `ibeconomy.pass.admin` | op | `/pass addxp` |
| `ibeconomy.events` | 所有人 | `/events` |

`ibeconomy.protection.alerts`（op）也会收到小号提醒；`ibeconomy.tax.exempt` 同时免除所得税。

1.1 的所有管理员权限都包含在 `ibeconomy.admin` 中。LuckPerms 示例：`/lp group default permission set ibeconomy.coinflip false`（对玩家关闭某个命令）、`/lp group vip permission set ibeconomy.daily.vip true`、`/lp group admin permission set ibeconomy.tax.exempt true`。

普通玩家无法修改他人余额：所有此类命令都需要 `ibeconomy.eco` 或 `ibeconomy.admin`。

**让管理员不出现在排行榜。** 给玩家或权限组 `ibeconomy.top.exempt`，他就会从所有排行榜中消失：`/baltop`、排行榜菜单、排行榜占位符和网页面板。他的钱不受影响，自己的余额命令照常可用。LuckPerms 示例：`/lp group admin permission set ibeconomy.top.exempt true`。收回该权限（或设为 `false`）后，玩家下次进服或打开 `/baltop` 时就会重新出现在排行榜。注意：`*` 也包含此权限，所以拥有 `*` 的服主会被隐藏；想留在排行榜中，请显式设置：`/lp group owner permission set ibeconomy.top.exempt false`。

</details>

<a id="all-placeholders"></a>

<details>
<summary><b>全部占位符</b></summary>

| 变量 | 值 | 示例 |
|---|---|---|
| `%ibeco_balance%` | 当前地图的主货币 | `%ibeco_balance%` → 1500.5 |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` | `%ibeco_balance_formatted%` → 1 500.50$<br>`%ibeco_balance_short%` → 1.5k$ |
| `%ibeco_balance_<货币>%` | 其他货币，例如 `%ibeco_balance_rubies%` | `%ibeco_balance_rubies%` → 25<br>`%ibeco_balance_rubies_formatted%` → 25♦ |
| `%ibeco_balance_<货币>_<地图>%` | 指定地图的余额 | `%ibeco_balance_dollars_anarchy_formatted%` → 3 120.00$ |
| `%ibeco_top_<货币>_<n>_name%` · `_value` · `_value_formatted` | 排行榜第 `n` 名 | `%ibeco_top_dollars_1_name%` → Steve<br>`%ibeco_top_dollars_1_value%` → 98000<br>`%ibeco_top_dollars_1_value_formatted%` → 98 000.00$ |
| `%ibeco_top_<货币>_position%` | 玩家的排名 | `%ibeco_top_dollars_position%` → 4 |
| `%ibeco_currency_<货币>_symbol%` · `_name` · `_plural` | 货币名称 | `%ibeco_currency_dollars_symbol%` → $<br>`%ibeco_currency_dollars_name%`<br>`%ibeco_currency_dollars_plural%` |
| `%ibeco_group%` | 当前地图 | `%ibeco_group%` → Survival |
| `%ibeco_server_total_<货币>%` | 服务器上该货币的总额 | `%ibeco_server_total_dollars_short%` → 2.4M$ |
| `%ibeco_paytoggle%` | 是否接受转账 | `%ibeco_paytoggle%` → true |
| `%ibeco_treasury%` · `%ibeco_treasury_<货币>[_<地图>]%` | 国库余额 | `%ibeco_treasury_formatted%` → 54 000.00$<br>`%ibeco_treasury_dollars%`<br>`%ibeco_treasury_dollars_anarchy%` |
| `%ibeco_toprewards_<周期>_left%` | 距离排行奖励发放的时间（`week`、`month`） | `%ibeco_toprewards_week_left%` → 2d 5h<br>`%ibeco_toprewards_month_left%` |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | 领地：数量、上限、是否正在被突袭 | `%ibeco_privat_count%` → 2<br>`%ibeco_privat_limit%` → 3<br>`%ibeco_privat_raid%` → false |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | 玩家所在的领地 | `%ibeco_privat_here_owner%` → Steve<br>`%ibeco_privat_here_type%`<br>`%ibeco_privat_here_hp%` → 8<br>`%ibeco_privat_here_max%` → 10<br>`%ibeco_privat_here_shield%` → 1h 20m |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | 贷款：欠款、剩余时间、`true/false` | `%ibeco_loan_debt%` → 550<br>`%ibeco_loan_due%` → 2d 5h<br>`%ibeco_loan_overdue%` → false |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | 定期存款：数量和总额 | `%ibeco_terms_count%` → 1<br>`%ibeco_terms_total%` → 5000 |
| `%ibeco_bounty%` | 玩家的悬赏 | `%ibeco_bounty_formatted%` → 1 000.00$ |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | 每日奖励 | `%ibeco_daily_streak%` → 5<br>`%ibeco_daily_ready%` → true<br>`%ibeco_daily_next%` → 3h 10m |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | 彩票 | `%ibeco_lottery_pot_formatted%` → 12 000.00$<br>`%ibeco_lottery_tickets%` → 5<br>`%ibeco_lottery_next%` → 6h 15m |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | 公会金库 | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_balance_formatted%` → 250 000.00$ |
| `%ibeco_pay_left[_<货币>]%` | 今天还能转出多少 | `%ibeco_pay_left%` → 40000<br>`%ibeco_pay_left_rubies%` → ∞ |
| `%ibeco_balances%` · `%ibeco_balances_<货币>%` | 一行显示所有地图的资金（不含 `join-message.hide-maps`） | `%ibeco_balances%` → Survival: 12 450$ · Anarchy: 3 120$<br>`%ibeco_balances_dollars%`<br>`%ibeco_balances_short%` → Survival: 12.4k$ · Anarchy: 3.1k$ |
| `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` | 在线玩家：总数 · 各地图一行显示（不含 `no-income-maps`）· 某一地图 | `%ibeco_online%` → 17<br>`%ibeco_online_maps%` → Anarchy 5 • Survival 12<br>`%ibeco_online_anarchy%` → 5 |
| `%ibeco_bank%` · `%ibeco_bank_<地图>%` | 银行存款 | `%ibeco_bank_formatted%` → 5 000.00$<br>`%ibeco_bank_survival_formatted%` |
| `%ibeco_season_<地图>%` · `%ibeco_hof_<地图>_<名次>_name%` · `_value` | 赛季：最新编号；最新赛季的排行 | `%ibeco_season_anarchy%` → 3<br>`%ibeco_hof_anarchy_1_name%` → Steve<br>`%ibeco_hof_anarchy_1_value_formatted%` → 98 000.00$<br>`%ibeco_season_all%`<br>`%ibeco_hof_all_1_name%`<br>`%ibeco_hof_all_1_value%` |
| `%ibeco_mine_<矿场>_reset%` · `%ibeco_mine_<矿场>_left%` | 矿场：距刷新时间、剩余百分比 | `%ibeco_mine_iron_reset%` → 12m<br>`%ibeco_mine_iron_left%` → 64 |
| `%ibeco_earned_hour%` | 本小时从怪物和矿石赚到的钱 | `%ibeco_earned_hour%` → 350 |
| `%ibeco_goal_<目标>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | 服务器目标 | `%ibeco_goal_fountain_percent%` → 40<br>`%ibeco_goal_fountain_collected%` → 40000<br>`%ibeco_goal_fountain_target%` → 100000<br>`%ibeco_goal_fountain_left%` → 60000<br>`%ibeco_goal_fountain_name%`<br>`%ibeco_goal_fountain_mine%` → 500 |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | 已邀请、已计入 | `%ibeco_referrals%` → 3<br>`%ibeco_referrals_paid%` → 2 |
| `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` · `%ibeco_cases_opened%` | 全部虚拟钥匙 / 背包里的实体钥匙 / 两者合计；末尾加 `_<模板>` 只算一个箱子：`%ibeco_case_keys_legendary%`。已开启箱子数 | `%ibeco_case_keys%` → 4<br>`%ibeco_case_keys_items%` → 1<br>`%ibeco_case_keys_total%` → 5<br>`%ibeco_case_keys_legendary%` → 2<br>`%ibeco_case_keys_items_legendary%`<br>`%ibeco_case_keys_total_legendary%`<br>`%ibeco_cases_opened%` → 31 |
| `%ibeco_insurance%` · `%ibeco_insured%` | 保险：剩余时间、`true/false` | `%ibeco_insurance%` → 3d 4h<br>`%ibeco_insured%` → true |
| `%ibeco_debt%` · `%ibeco_lent%` | 欠玩家的钱、别人欠你的钱 | `%ibeco_debt%` → 0<br>`%ibeco_lent%` → 1000 |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | 自己的区域、空闲的出售/出租 | `%ibeco_realty_owned%` → 1<br>`%ibeco_realty_free%` → 6 |
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | 赌场全部游戏：局数、胜、负、胜率 %、下注额、盈利 | `%ibeco_casino_played%` → 120<br>`%ibeco_casino_won%` → 55<br>`%ibeco_casino_lost%` → 65<br>`%ibeco_casino_winrate%` → 45<br>`%ibeco_casino_wagered%` → 24000<br>`%ibeco_casino_profit%` → -1500 |
| `%ibeco_casino_<游戏>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | 单个游戏的同类数据 | `%ibeco_casino_crash_played%`<br>`%ibeco_casino_crash_won%`<br>`%ibeco_casino_crash_lost%`<br>`%ibeco_casino_crash_winrate%`<br>`%ibeco_casino_crash_wagered%`<br>`%ibeco_casino_crash_profit%` |
| `%ibeco_casino_<游戏>_plays_left%` · `%ibeco_casino_loss_left%` | 今天剩余次数 · 今天还能输多少（`∞` —— 不限） | `%ibeco_casino_crash_plays_left%` → 12<br>`%ibeco_casino_loss_left%` → ∞ |
| `%ibeco_casino_top_<游戏\|all>_<n>_name%` · `_value` | 按盈利的赌场排行 | `%ibeco_casino_top_crash_1_name%` → Steve<br>`%ibeco_casino_top_crash_1_value%`<br>`%ibeco_casino_top_all_1_name%`<br>`%ibeco_casino_top_all_1_value%` |
| `%ibeco_casino_top_map_<地图\|all>_<n>_name%` · `_value` | 单张地图按盈利排名（全部游戏合计）；`all` —— 所有地图 | `%ibeco_casino_top_map_anarchy_1_name%`<br>`%ibeco_casino_top_map_anarchy_1_value%`<br>`%ibeco_casino_top_map_all_1_name%` |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | 抛硬币公开下注、最大一注 | `%ibeco_coinflip_open%` → 3<br>`%ibeco_coinflip_biggest%` → 5000 |
| `%ibeco_jackpot_pot[_<地图>]%` · `_players` · `_left` · `_chance` · `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | 奖池：金额、玩家、开奖秒数、你的胜率 %；上一位赢家和奖池 | `%ibeco_jackpot_pot%` → 4500<br>`%ibeco_jackpot_pot_anarchy%`<br>`%ibeco_jackpot_players%` → 3<br>`%ibeco_jackpot_left%` → 25<br>`%ibeco_jackpot_chance%` → 33<br>`%ibeco_jackpot_last_winner%` → Steve<br>`%ibeco_jackpot_last_pot%` |
| `%ibeco_crash_multiplier[_<地图>]%` · `_state` · `_players` · `_left` · `%ibeco_crash_history%` · `%ibeco_crash_last%` | 崩盘：倍数、状态、玩家、开始倒计时；最近结果 | `%ibeco_crash_multiplier%` → 1.84<br>`%ibeco_crash_multiplier_anarchy%`<br>`%ibeco_crash_state%`<br>`%ibeco_crash_players%` → 2<br>`%ibeco_crash_left%` → 8<br>`%ibeco_crash_history%`<br>`%ibeco_crash_last%` → 2.31 |
| `%ibeco_roulette_left[_<地图>]%` · `_players` · `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | 轮盘：转动倒计时、玩家；最近数字、上一个数字和颜色 | `%ibeco_roulette_left%` → 20<br>`%ibeco_roulette_left_anarchy%`<br>`%ibeco_roulette_players%` → 4<br>`%ibeco_roulette_history%`<br>`%ibeco_roulette_last%` → 17<br>`%ibeco_roulette_last_color%` |
| `%ibeco_auction_lots%` · `%ibeco_auction_limit%` | 你的拍品 · 你的上限 | `%ibeco_auction_lots%` → 2<br>`%ibeco_auction_limit%` → 5 |
| `%ibeco_clan_tag%` · `%ibeco_clan_tag_%` · `%ibeco_clan_tag_plain%` | 所选样式的公会标签；后带空格；无颜色 | `%ibeco_clan_tag%` → [WOLF]<br>`%ibeco_clan_tag_%` → [WOLF]<br>`%ibeco_clan_tag_plain%` → WOLF |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` · `_level%` · `_members%` · `_online%` · `_xp%` · `_place%` · `_kills%` · `_rubies%` | 公会名称、职位、等级、成员、在线、经验、排名、击杀、红宝石 | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_role%`<br>`%ibeco_clan_level%` → 3<br>`%ibeco_clan_members%` → 8<br>`%ibeco_clan_online%` → 2<br>`%ibeco_clan_xp%` → 3400<br>`%ibeco_clan_place%` → 1<br>`%ibeco_clan_kills%` → 57<br>`%ibeco_clan_rubies%` → 120 |
| `%ibeco_clan_wins%` · `_losses%` · `_allies%` · `_war%` · `_war_score%` · `_booster%` · `_base_level%` · `_base_hp%` · `_points%` | 战争胜负、盟友数、当前敌人、战争比分、增益、基地等级与耐久、据点 | `%ibeco_clan_wins%` → 4<br>`%ibeco_clan_losses%` → 1<br>`%ibeco_clan_allies%` → 2<br>`%ibeco_clan_war%` → FOX<br>`%ibeco_clan_war_score%`<br>`%ibeco_clan_booster%`<br>`%ibeco_clan_base_level%` → 2<br>`%ibeco_clan_base_hp%`<br>`%ibeco_clan_points%` → 1 |
| `%ibeco_clantop_<level\|money\|kills\|wins>_<n>_<name\|tag\|value>[_<map>\|_all]%` | 排行榜第 1 名：`level`、`money`、`kills`, `wins`；末尾可加地图或 `all` | `%ibeco_clantop_level_1_name%` → Wolves<br>`%ibeco_clantop_level_1_tag%`<br>`%ibeco_clantop_level_1_value%`<br>`%ibeco_clantop_money_1_name_anarchy%`<br>`%ibeco_clantop_kills_2_name_all%`<br>`%ibeco_clantop_wins_1_value%` |
| `%ibeco_dmarket_lots%` · `%ibeco_dmarket_limit%` · `%ibeco_dmarket_total%` (`_<map>`, `_all`) | 你在赞助市场的拍品 · 你的上限 · 地图上的拍品数（末尾加地图则为该地图，`all` 为全部） | `%ibeco_dmarket_lots%` → 1<br>`%ibeco_dmarket_limit%` → 5<br>`%ibeco_dmarket_total%` → 14<br>`%ibeco_dmarket_total_anarchy%`<br>`%ibeco_dmarket_total_all%` |
| `%ibeco_kills_day%` · `%ibeco_playtime_day%` | 你的击杀和时长：`day`、`week`、`wipe`、`all`（末尾可加地图） | `%ibeco_kills_day%`<br>`%ibeco_kills_week%`<br>`%ibeco_kills_wipe%`<br>`%ibeco_kills_all%`<br>`%ibeco_kills_week_anarchy%`<br>`%ibeco_kills_all_server%`<br>`%ibeco_playtime_day%`<br>`%ibeco_playtime_week%`<br>`%ibeco_playtime_wipe%`<br>`%ibeco_playtime_all%`<br>`%ibeco_playtime_all_server%` |
| `%ibeco_topkills_week_1_name%` · `%ibeco_topkills_week_1_value%` · `%ibeco_toponline_week_1_name%` · `_value%` | 榜上名次：名字或数值（末尾可加地图） | `%ibeco_topkills_week_1_name%` → Steve<br>`%ibeco_topkills_week_1_value%` → 34<br>`%ibeco_topkills_week_1_name_anarchy%`<br>`%ibeco_toponline_week_1_name%` → Alex<br>`%ibeco_toponline_week_1_value%`<br>`%ibeco_toponline_all_1_name_server%` |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | 邮箱中的物品 · `true`/`false` | `%ibeco_auction_mail%` → 3<br>`%ibeco_auction_has_mail%` → true |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | 你所在地图的拍品 · 所有地图 | `%ibeco_auction_total%` → 42<br>`%ibeco_auction_all%` → 80 |
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` · `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | 任务完成数 · 总数（每日、每周） | `%ibeco_quests_daily_done%` → 2<br>`%ibeco_quests_daily_total%` → 3<br>`%ibeco_quests_weekly_done%` → 1<br>`%ibeco_quests_weekly_total%` → 3 |
| `%ibeco_pass_level%` · `%ibeco_pass_max%` · `%ibeco_pass_xp%` · `%ibeco_pass_season%` | 通行证：等级 · 最高等级 · 经验 · 赛季 | `%ibeco_pass_level%` → 12<br>`%ibeco_pass_max%` → 30<br>`%ibeco_pass_xp%`<br>`%ibeco_pass_season%` → 1 |
| `%ibeco_event_active%` · `%ibeco_event_on%` · `%ibeco_event_left%` · `%ibeco_event_next%` · `%ibeco_event_next_in%` | 经济活动：进行中 · `true`/`false` · 剩余时间 · 下一个 · 距它的时间 | `%ibeco_event_active%`<br>`%ibeco_event_on%` → true<br>`%ibeco_event_left%` → 45m<br>`%ibeco_event_next%`<br>`%ibeco_event_next_in%` → 3h |
| `%ibeco_auction_total_<地图>%` · `%ibeco_auction_map_<地图>%` · `%ibeco_quests_daily_done_<地图>%` · `%ibeco_pass_level_<地图>%`（以及 `_xp_`、`_max_`）· `%ibeco_quests_map%` · `%ibeco_pass_map%` | 指定地图的同类数据；地图名称 | `%ibeco_auction_total_anarchy%`<br>`%ibeco_auction_map_anarchy%` → Anarchy<br>`%ibeco_quests_daily_done_anarchy%`<br>`%ibeco_pass_level_anarchy%`<br>`%ibeco_pass_xp_anarchy%`<br>`%ibeco_pass_max_anarchy%`<br>`%ibeco_quests_map%`<br>`%ibeco_pass_map%` |
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | 你的求购单 · 本地图的 · 全部 | `%ibeco_orders_mine%` → 2<br>`%ibeco_orders_total%` → 15<br>`%ibeco_orders_all%` → 30 |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | 物品价格、一天内变化、买入价和卖出价 | `%ibeco_market_diamond%` → 100<br>`%ibeco_market_diamond_change%` → +4.2%<br>`%ibeco_market_diamond_buy%`<br>`%ibeco_market_diamond_sell%` |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | 你的商店 · 空的 · 全部 | `%ibeco_shops_mine%` → 3<br>`%ibeco_shops_empty%` → 1<br>`%ibeco_shops_total%` → 25 |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | 自动出售箱：今天剩余、上限、已售（也有 `_formatted`、`_short`）、箱子数量 | `%ibeco_sellchest_left_formatted%`<br>`%ibeco_sellchest_limit_formatted%`<br>`%ibeco_sellchest_sold_formatted%`<br>`%ibeco_sellchest_count%` → 1 |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | 票数 · 连续天数 · 共同目标：当前、目标、还差 | `%ibeco_votes_total%` → 12<br>`%ibeco_votes_streak%` → 3<br>`%ibeco_votes_party%` → 20<br>`%ibeco_votes_party_goal%` → 50<br>`%ibeco_votes_party_left%` → 30 |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | 命令价格 · 自动平衡后的收入，% | `%ibeco_command_price_home%` → 50<br>`%ibeco_autobalance%` → 90 |
| `%ibeco_jobs%` · `%ibeco_job_<job>_level%` · `%ibeco_job_<job>%` | 你的职业 · 职业等级 · 拥有该职业时为 `true` | `%ibeco_jobs%`<br>`%ibeco_job_miner_level%` → 4<br>`%ibeco_job_miner%` → true |
| `%ibeco_booster%` · `%ibeco_booster_left%` · `%ibeco_booster_global%` · `%ibeco_booster_global_left%` · `%ibeco_booster_total%` | 你的加成、剩余时间 · 全服加成 · 总倍率 | `%ibeco_booster%` → x2<br>`%ibeco_booster_left%` → 40m<br>`%ibeco_booster_global%`<br>`%ibeco_booster_global_left%`<br>`%ibeco_booster_total%` → x2 |
| `%ibeco_kit_<kit>%` · `%ibeco_kit_<kit>_ready%` | 距离可领取礼包的时间 · `true`/`false` | `%ibeco_kit_starter%` → 5h 20m<br>`%ibeco_kit_starter_ready%` → false |
| `%ibeco_daily_next_milestone%` | 下一个连续签到奖励日 | `%ibeco_daily_next_milestone%` → 7 |
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | 已获得成就数与总数；末尾加地图则为该地图 | `%ibeco_achievements_done%` → 4<br>`%ibeco_achievements_total%` → 10<br>`%ibeco_achievements_done_anarchy%`<br>`%ibeco_collections_done%` → 1<br>`%ibeco_collections_total%`<br>`%ibeco_collections_done_anarchy%` |
| `%ibeco_title%` · `%ibeco_title_<map>%` | 所选称号 | `%ibeco_title%`<br>`%ibeco_title_anarchy%` |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | 第一个进行中的合同：物品、已上交、数量、百分比、时间、奖励、你的贡献（`mine`） | `%ibeco_contract_item%`<br>`%ibeco_contract_done%`<br>`%ibeco_contract_amount%`<br>`%ibeco_contract_percent%`<br>`%ibeco_contract_time%`<br>`%ibeco_contract_reward%`<br>`%ibeco_contract_mine%`<br>`%ibeco_contract_percent_anarchy%` |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | 现场拍卖：拍品、出价、领先者、时间、地图、距下一场时间 | `%ibeco_live_auction_item%`<br>`%ibeco_live_auction_price%`<br>`%ibeco_live_auction_player%`<br>`%ibeco_live_auction_time%`<br>`%ibeco_live_auction_map%`<br>`%ibeco_live_auction_next%`<br>`%ibeco_live_auction_active%` |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | 一天、一周或一月的金钱：`in`、`out`、`net`（也支持 `_formatted`、`_short`） | `%ibeco_mystats_day_in%`<br>`%ibeco_mystats_day_out%`<br>`%ibeco_mystats_day_net%`<br>`%ibeco_mystats_week_in%`<br>`%ibeco_mystats_week_out%`<br>`%ibeco_mystats_week_net%`<br>`%ibeco_mystats_month_in%`<br>`%ibeco_mystats_month_out%`<br>`%ibeco_mystats_month_net%`<br>`%ibeco_mystats_week_net_formatted%` |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | 下次定时重置的日期与剩余时间 | `%ibeco_wipe_date%`<br>`%ibeco_wipe_time%` → 5d 3h |

金额类变量末尾也可以加 `_formatted` 和 `_short`。

</details>

---

---

---

---

---

<a id="v152"></a>
## 52. 赞助市场、击杀与时长榜、头顶文字（1.5.2）

<a id="donation-market"></a>
### 赞助市场：`/dmarket`

玩家之间用赞助货币（红宝石）买卖物品。拍卖行 `/ah` 仍用游戏币，价格不会混在一起。

```
/dmarket
/dmarket sell 50
/dmarket sell 50 16
/dmarket my
/ibholo create dmarket
/ibholo create button dmarket
```

只有固定价格，没有竞拍。每张地图有自己的市场：物品不会跨地图。买到的和未售出的物品在 `/ibmail` 等候。拍卖行里原有的红宝石拍品会自动移到这里。想重新在拍卖行用红宝石：`donation-market.enabled: false`，并在 `auction.currencies` 中加入 `rubies`。

**相同物品不再堆在一起.** 每种物品只显示一次，并列出拍品数和单价。点击会打开窗口，显示不同玩家对该物品的所有报价；“返回”会回到同一页。在 `auction` 或 `donation-market` 中设置 `group-items: false` 则混合显示全部拍品，点击重复的物品也会打开同样的窗口。玩家可以用菜单按钮为自己切换视图。

<p align="center"><a href="images/gallery/1.5.2-dmarket.png"><img src="images/gallery/1.5.2-dmarket.png" alt="捐赠市场：菜单、全息和按钮" width="800"></a><br><sub>捐赠市场：菜单、全息和按钮</sub></p>

<a id="player-tops"></a>
### 击杀榜和在线时长榜

每张地图单独统计：今天、本周、上次清档以来和总计。从安装 1.5.2 开始计数。

```
/topkills
/topkills week
/toponline day anarchy
/ibholo create kills-top
/ibholo create online-top anarchy
```

不计入：30 分钟内的同一受害者、同一 IP 的玩家、超过 5 分钟的挂机、大厅。都可在 `player-tops` 中设置。

**全服.** 用 `all` 代替地图，全息图会合并所有地图：总击杀和总时长不会被清档重置；金钱是当前所有地图的总和，被清档的地图会从中去掉。全服名人堂统计玩家在所有地图的所有赛季中获得第 1、2、3 名的次数。奖励仍按地图发放。占位符：用 `server` 代替地图（`%ibeco_kills_all_server%`）、`%ibeco_hof_all_1_name%`、`%ibeco_hof_all_1_value%`、`%ibeco_season_all%`。

```
/ibholo create kills-top all
/ibholo create online-top all
/ibholo create top all
/ibholo create halloffame all
/baltop all
/topkills all server
/halloffame all
```

**[→ 全服全息图（all）](#holo-all)**

<a id="activity-rewards"></a>
### 这些排行榜的奖励

每日（午夜）、每周（周日到周一的夜里）以及地图清档时发放：定时清档和 `/ibe reset` 都可以。前三名获奖；全息看板显示第一名的奖励，并随设置变化。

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

**从旧版本升级？** 这些奖励起初是关闭的，以免插件在你不知情时发放红宝石。检查数额，设置 `top-rewards.activity.enabled: true`，然后输入 `/ibe reload`（或 `/ibe editor` → 功能）。

<p align="center"><a href="images/gallery/1.5.2-tops.png"><img src="images/gallery/1.5.2-tops.png" alt="奖励板、在线排行、名人堂、公会排行" width="800"></a><br><sub>奖励板、在线排行、名人堂、公会排行</sub></p>

<a id="labels"></a>
### NPC、箱子和雕像头顶的文字

任何文字都可以更改或隐藏，早已放置的 NPC 也行。没有文字一切照常工作。名称：`/ibtrader list`、`/ibcase list`、`/ibstatue list`。

```
/ibtrader holo miner off                      # NPC 头顶什么都没有
/ibtrader holo miner title                    # 仅名称，带流光和背景（1.5.6）
/ibtrader holo miner name                     # 游戏自带名牌（单色）
/ibtrader holo miner height 0.5               # 更高（负数则更低）
/ibtrader holo miner scale 1.3                # 更大
/ibtrader holo miner background #A0103010     # 自定义背景；none — 无背景
/ibtrader holo miner text &6&lORE\n&7SELL ME  # 自定义文字，\n — 换行
/ibtrader holo miner default                  # 恢复默认外观
/ibcase holo spawn off
/ibstatue holo anarchy height 0.3
```

一次改全部：用 `all` 代替名称。箱子和雕像有相同的设置（除 `name` 外）：`on`、`off`、`height`、`x`、`z`、`scale`、`background`、`width`、`text`、`default`。箱子编辑器里有一个告示牌按钮。商人还可使用 `/ibholo set` 的全部设置：`icon`、`padding`、`facing`、`line-spacing`……

<a id="progress-bar"></a>
### 进度条

`▰▰▰▰▰▰▱▱▱▱ 60%` — 全插件统一：任务、成就、合同、收藏、通行证、目标和全息图。符号、颜色和长度在 `progress-bar` 中。

<a id="clan-system"></a>
## 53. 公会（1.5.2 → 1.5.3）

玩家可以组成公会。公会全服唯一：成员、职位、等级和红宝石共用。金库、仓库和家按地图独立，因此金钱和物品不会跨地图。

公会整体开关：`config.yml` 中的 `clan-system.enabled`，或 `/ibe editor` → 功能 → 公会。其余设置（价格、职位、等级、标签、清档）都在 `clans/clans.yml`；修改后执行 `/ibe reload`。

> [!NOTE]
> **服务器已有其他公会插件？** 如果安装了 SimpleClans、UltimateClans、Towny、Factions、Lands 等，自带公会会自动保持关闭，`/clanbank` 仍与该插件配合。若仍想使用自带公会：`clan-system.provider: own`。

### 如何开始

```
/clan create Wolves WOLF                # 创建公会：名称，然后是短标签
/clan list                              # 查找并加入公会
/clan invite Steve                      # 邀请玩家
/clan accept                            # 谁想加入
/clan                                   # 菜单：所有功能都在这里
/cc Hello!                              # 向公会发一条消息；只输入 `/cc` — 之后的消息都发到公会
/clan home · /clan sethome              # 传送到公会的家 / 设置家
/clan transfer · leave · disband        # 转让 / 退出 / 解散公会
```

<p align="center"><a href="images/gallery/1.5.2-clans.png"><img src="images/gallery/1.5.2-clans.png" alt="公会菜单、仓库和金库" width="800"></a><br><sub>公会菜单、仓库和金库</sub></p>

<a id="clan-first-steps"></a>
### 第一个公会，一步一步来

1. 前往游戏地图（不是大厅），输入 `/clan create Wolves WOLF`。先写名称，再写短标签。花费该地图的 10 000 $。
2. 邀请朋友：`/clan invite Steve`。对方输入 `/clan join Wolves`。其他玩家可在 `/clan list` 找到你们并发送申请，在 `/clan` → 申请 中查看。
3. 把钱存入金库：`/clan bank deposit 1000`。钱留在这张地图。
4. 站在公会之家的位置，输入 `/clan sethome`。之后所有人都能使用 `/clan home`。
5. 用 `/clan chest` 打开仓库，像普通箱子一样放入物品。
6. 用 `/clan bank rubies 100` 存入红宝石，再在 `/clan tag` 选择颜色。完成，标签可用于 TAB 和聊天。

<a id="clan-menu"></a>
### `/clan` 菜单的所有按钮

| | |
|---|---|
| **公会（顶部图标）** | 会长、你的职位、等级、经验和排名 |
| **成员** | 公会里有谁、谁在线。会长点击玩家：更改职位、转让会长、踢出 |
| **公会金库** | 存入、取出、每周会费、收入百分比、记录 |
| **公会仓库** | 这张地图的共用箱子 |
| **公会之家** | 左键：传送。右键：设在这里。按住 Shift：第二个家 |
| **公会等级** | 每级的好处以及经验来源 |
| **标签与装饰** | 标签样式、公会图标、新名称、第二个家，均用红宝石 |
| **公会排行** | 按等级、金钱和击杀 |
| **公会聊天** | 把聊天切换到公会或切回，与 `/cc` 相同 |
| **申请** | 左键：谁想加入。右键：邀请玩家 |
| **公会设置** | 加入方式、简介、成员间伤害、职位与权限、记录 |
| **基地** | 公会在地图上的受保护土地 [→](#clan-base) |
| **任务** | 每周 3 个全公会任务 [→](#clan-tasks) |
| **增益** | 全体成员一小时内赚更多钱 [→](#clan-boost) |
| **联盟** | 最多 3 个友好公会和共用聊天 [→](#clan-allies) |
| **战争** | 以金钱为赌注的战争 [→](#clan-war) |

### 职位

| | 副会长 | 官员 | 成员 | 新人 |
|---|:---:|:---:|:---:|:---:|
| 存取仓库物品 | ✔ | ✔ | ✔ | — |
| 邀请与接受 | ✔ | ✔ | — | — |
| 踢出低职位成员 | ✔ | ✔ | — | — |
| 从金库取钱 | ✔ | ✔ | — | — |
| 设置公会的家 | ✔ | — | — | — |
| 公会设置 | ✔ | — | — | — |
| 更改低职位 | ✔ | — | — | — |
| `withdraw-per-day` | 50 000 $ | 5 000 $ | 0 $ | 0 $ |

会长可以为自己的公会修改职位名称、权限和每日上限：`/clan settings` → 职位。新人 3 天后自动成为成员。

```
/clan role Steve officer
/clan kick Steve
```

### 等级

| 等级 | 所需经验 | 成员 | 仓库 | 每张地图金库上限 |
|---|---|---|---|---|
| 1 | 0 | 5 | 9 | 250 000 $ |
| 2 | 1 000 | 7 | 18 | 500 000 $ |
| 3 | 3 000 | 10 | 27 | 1 000 000 $ |
| 4 | 7 000 | 12 | 36 | 2 000 000 $ |
| 5 | 15 000 | 15 | 45 | 4 000 000 $ |
| 6 | 30 000 | 20 | 54 | 10 000 000 $ |

经验来自任务、击杀、出售、矿石、怪物和在线时间，每名玩家每天最多 100。同一 IP 的多名玩家只算一人。清档不会重置等级。

<a id="clan-bank"></a>
### 金库

在所处地图存取金钱。每个职位有每日上限，所有变动都有日志。取出的金额计入 `/pay` 上限。

```
/clan bank
/clan bank deposit 1000
/clan bank withdraw 1000
/clan bank pay Steve 500
/clan bank fee 200
/clan bank percent 5
/clan bank log
```

会长可以为地图设置每周会费以及收入分成（0–10%）。玩家加入前就能看到分成比例。

### 公会红宝石

任何成员都可以存入红宝石，但**没有人能取出**，会长也不行。可用于购买标签样式、公会图标、改名和第二个家。公会解散时，余额退还给存入者。

```
/clan bank rubies 100
/clan tag
/clan rename Wolves WOLF
```

### 仓库

每张地图一个共享箱子。有人移动物品时其他人只能查看，因此物品不会被复制。日志显示谁存取了什么。支票和箱子钥匙不能存放。

```
/clan chest
```

<a id="clan-privat"></a>
### 向公会开放你的领地

站在您的领地内，打开领地菜单并点击公会按钮。会出现一张表：上方是公会职位和玩家名字，左侧是操作——门、箱子、建造。绿色为允许，红色为禁止，点击即可切换。点击职位会改变整列，点击操作会改变整行。若禁止箱子，该职位也不能破坏箱子。退出公会者立即失去权限。领地仍归您所有。此功能在领地方块所在处有效，而不是公会的家。

<p align="center"><a href="images/gallery/1.5.2-clan-privat.png"><img src="images/gallery/1.5.2-clan-privat.png" alt="绿色：允许，红色：禁止，每个职位单独设置" width="480"></a><br><sub>绿色：允许，红色：禁止，每个职位单独设置</sub></p>

```
/privat clan
/privat clan doors
/privat clan chests officer
/privat clan build
/privat clan off
```

`doors` / `chests` / `build` / `off` — 只能开门 / 还可开箱子 / 全部 / 关闭

<a id="clan-tags"></a>
### 公会标签

<p align="center"><a href="images/gallery/1.5.2-clan-tags.png"><img src="images/gallery/1.5.2-clan-tags.png" alt="标签样式、公会图标和聊天中的排行" width="800"></a><br><sub>标签样式、公会图标和聊天中的排行</sub></p>

会长在 `/clan tag` 中选择样式。买过的样式永久归公会。

| id | | `format` | `price` |
|---|---|---|---|
| `plain` | 普通 | `&8[&f%tag%&8]` | 0 |
| `green` | 绿色 | `&8[&a%tag%&8]` | 0 |
| `blue` | 蓝色 | `&8[&b%tag%&8]` | 0 |
| `red` | 红色 | `&8[&#FF0000%tag%&8]` | 0 |
| `yellow` | 黄色 | `&8[&e%tag%&8]` | 0 |
| `orange` | 橙色 | `&8[&#FF8800%tag%&8]` | 50 |
| `pink` | 粉色 | `&8[&#FF6EC7%tag%&8]` | 50 |
| `purple` | 紫色 | `&8[&#A020F0%tag%&8]` | 50 |
| `lime` | 黄绿色 | `&8[&#7CFF00%tag%&8]` | 50 |
| `navy` | 深蓝色 | `&8[&#3B5BFF%tag%&8]` | 50 |
| `gold` | 黄金 | `&8[{gradient:#FFE29A,#FFB300}%tag%&8]` | 100 |
| `fire` | 火焰 | `&8[{gradient:#FFD166,#FF3D00}%tag%&8]` | 100 |
| `ocean` | 海洋 | `&8[{gradient:#67E8F9,#2563EB}%tag%&8]` | 100 |
| `emerald` | 绿宝石 | `&8[{gradient:#BBF7D0,#16A34A}%tag%&8]` | 100 |
| `amethyst` | 紫水晶 | `&8[{gradient:#F0ABFC,#7C3AED}%tag%&8]` | 100 |
| `ruby` | 红宝石 | `&8[{gradient:#FF8A8A,#C00000}%tag%&8]` | 100 |
| `sunset` | 日落 | `&8[{gradient:#FFB347,#FF3E8A}%tag%&8]` | 100 |
| `candy` | 糖果 | `&8[{gradient:#FF9AD5,#9AD5FF}%tag%&8]` | 100 |
| `ice` | 冰霜 | `&8[{gradient:#FFFFFF,#38BDF8}%tag%&8]` | 100 |
| `toxic` | 剧毒 | `&8[{gradient:#EAFF00,#2ECC40}%tag%&8]` | 100 |
| `silver` | 白银 | `&8[{gradient:#FFFFFF,#8A8A8A}%tag%&8]` | 100 |
| `rainbow` | 彩虹（流动） | `&8[{wave:#FF5A5A,#FFD93D,#4ADE80,#38BDF8,#C084FC}%tag%&8]` | 200 |
| `shine` | 闪光（流动） | `&8[{wave:#FFC93C,#FFF7D1}%tag%&8]` | 200 |
| `redrun` | 红色（流动） | `&8[{wave:#FF0000,#FF9A9A}%tag%&8]` | 200 |
| `lava` | 熔岩（流动） | `&8[{wave:#FF0000,#FF8800,#FFD93D}%tag%&8]` | 200 |
| `wave` | 海浪（流动） | `&8[{wave:#67E8F9,#2563EB}%tag%&8]` | 200 |
| `poison` | 毒药（流动） | `&8[{wave:#EAFF00,#2ECC40}%tag%&8]` | 200 |
| `neon` | 霓虹（流动） | `&8[{wave:#FF00C8,#00E5FF}%tag%&8]` | 200 |
| `galaxy` | 银河（流动） | `&8[{wave:#7C3AED,#F0ABFC,#38BDF8}%tag%&8]` | 200 |

**自定义样式。** 打开 `clans/clans.yml` 的 `tag-styles` 部分，复制一行，修改 id、`name`、`format` 和 `price`，然后 `/ibe reload`。`%tag%` 就是标签本身。

`&a` 和 `&#FF8800` — 颜色，`{gradient:#FFE29A,#FFB300}` — 渐变，`{wave:#FF5A5A,#38BDF8}` — 流动颜色（TAB 和全息图中）。聊天中已发送的消息不会动，但每条新消息的颜色都不同。

```yaml
tag-styles:
  mint: {name: "&aMint", format: "&8[{gradient:#D9FFF0,#34D399}%tag%&8]", price: 50}
```

<a id="clan-placeholders"></a>
**用于 TAB、聊天和全息图的占位符**

| | |
|---|---|
| `%ibeco_clan_tag%` | 所选样式的标签，没有公会则为空 |
| `%ibeco_clan_tag_%` | 后面带空格的标签 — 放在昵称前面 |
| `%ibeco_clan_tag_plain%` | 无颜色的标签 |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` | 公会名称和玩家职位 |
| `%ibeco_clan_level%` · `%ibeco_clan_xp%` · `%ibeco_clan_place%` | 等级、经验、公会排名 |
| `%ibeco_clan_members%` · `%ibeco_clan_online%` · `%ibeco_clan_kills%` | 成员、在线、击杀玩家数 |
| `%ibeco_clan_balance_formatted%` · `%ibeco_clan_rubies%` | 玩家所在地图的金库；公会红宝石 |
| `%ibeco_clantop_money_1_name%` · `_tag%` · `_value%` · `%ibeco_clantop_kills_1_name_anarchy%` | 排行榜第 1 名：`level`、`money`、`kills`；末尾可加地图或 `all` |

<a id="clan-tab-chat"></a>
### TAB 和聊天中的标签，一步一步来

1. 安装 PlaceholderAPI。无需另外下载扩展：IB Economy 会自动添加自己的占位符。
2. **TAB：** 打开 `plugins/TAB/groups.yml`，写入下面的内容并执行 `/tab reload`。如果权限组有 LuckPerms 前缀，两个都保留：先权限组，后公会。

   ```yaml
   _DEFAULT_:
     tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
     tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
   ```

3. **CMI：** 打开 `plugins/CMI/Settings/Chat.yml`。在 `GeneralFormat` 以及 `GroupFormat` 的每一行中，把 `%ibeco_clan_tag_%` 放在 `{displayName}` 之前，然后执行 `/cmi reload`。只加标签，其余内容保持不变：

   ```yaml
   GeneralFormat: '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   GroupFormat:
     '1': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
     '2': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   ```

   如果只写在 `GeneralFormat`，`GroupFormat` 各组的玩家就看不到标签。这是最常见的错误。
4. **没有聊天插件：** 在 `clans/clans.yml` 设置 `tag.in-chat: true` 并执行 `/ibe reload`。若有 CMI 或其他聊天插件，请保持 `false`，否则标签可能出现两次。
5. **检查：** `/papi parse me %ibeco_clan_tag_%` 应显示你的标签。没有公会的玩家显示为空，也没有多余空格。

### 公会排行榜

按等级、金库和击杀。用 `all` 代替地图 — 全服。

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

### 清档的影响

地图清档（`/ibe reset` 或定时）会清空公会在该地图的金库、仓库和家。仓库副本保存在 `backups/clans`。公会、等级、红宝石和已购内容保留，其他地图不受影响。均可在 `wipe` 中设置。

<a id="clan-153"></a>
### 基地、任务、战争与联盟（1.5.3）

全部从 `/clan` 第二排按钮打开。每部分都有独立开关：`/ibe editor` → 功能 →“公会：…”，或 `clans/clan-system.yml` 中的 `clan-system.<部分>.enabled`。价格和时间在 `clans/clans.yml`。

<p align="center"><a href="images/gallery/1.5.3-clan-menu.png"><img src="images/gallery/1.5.3-clan-menu.png" alt="公会菜单、职位、每周任务和增益" width="800"></a><br><sub>公会菜单、职位、每周任务和增益</sub></p>

| | | |
|---|---|---|
| **基地** | `/clan base` | 公会在地图上的受保护土地 |
| **任务** | `/clan tasks` | 每周 3 个全公会任务 |
| **增益** | `/clan boost` | 全体成员一小时内赚更多钱 |
| **工资与奖金** | `/clan salary` · `/clan bonus 500` | 从公会金库发放 |
| **联盟** | `/clan ally FOX` · `/ac Hi!` | 最多 3 个友好公会和共用聊天 |
| **战争** | `/clan war FOX 20000` | 以金钱为赌注的战争 |
| **据点** | `/clanadmin point create` | 占住一处，为公会赚钱 |
| **公会名人堂** | `/clan fame` | 往届赛季最佳公会 |

<a id="clan-windows"></a>
### Minecraft 1.21.6+ 的输入窗口

在 1.21.6+（服务器和客户端）上，金额和名称在 Minecraft 窗口中输入，而不是聊天栏。当前值已填在输入框里，**返回**会回到公会菜单。

| | |
|---|---|
| **打开窗口的操作** | 创建和重命名公会（名称和标签一起填）、简介、职位名称和每日限额、存入、取出、会费、百分比、红宝石、工资、奖金、战争赌注 |
| **无论如何设置都用箱子** | 公会菜单、仓库、标签、职位权限、基地、任务、增益、排行榜、选择玩家或公会 |

在旧版本、Bedrock 或旧客户端上一切照旧：箱子和聊天。若想始终在聊天栏输入，请在 `interface/menu.yml` 中设置，然后执行 `/ibe reload`：

```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  clan-dialogs: false
```

<a id="clan-base"></a>
### 基地：公会之心

公会之心是一块磁石，周围从基岩到天空都是受保护的土地。每个公会在每张地图可有一个基地。需要 WorldGuard 7。

<p align="center"><a href="images/gallery/1.5.3-clan-base.png"><img src="images/gallery/1.5.3-clan-base.png" alt="公会之心与文字、购买基地和护盾" width="800"></a><br><sub>公会之心与文字、购买基地和护盾</sub></p>

1. 在本地图金库中凑齐 250 000 $：`/clan bank deposit 250000`。其他地图的钱不算。
2. 站在要放置公会之心的平地上。15 格内不能有他人的区域。
3. 输入 `/clan base`，点击“在此放置公会之心”并确认。只有会长和副会长可以操作。
4. 完成：外人不能在此建造或开箱。如果公会没有家，也会设在这里。

| 等级 | 土地 | 价格 | 每日维护费 | 耐久 |
|---|---|---|---|---|
| 1 | 31×31 | 250 000 $ | 5 000 $ | 10 |
| 2 | 41×41 | 500 000 $ | 8 000 $ | 15 |
| 3 | 51×51 | 1 000 000 $ | 12 000 $ | 20 |
| 4 | 61×61 | 2 000 000 $ | 20 000 $ | 25 |

- **维护费**每天从金库扣一次。金库为空时保护再维持 7 天，公会会收到提醒。之后土地开放，直到金库有钱。
- **突袭**只在 `raid-maps` 中的地图发生（默认无政府）。4 格内的 TNT、苦力怕、水晶和凋灵会扣 1 点耐久。公会无人在线时只扣半点。其他地图的基地无法摧毁。那里没有护盾和修复按钮。名为 `anarchy1`、`anarchy2` 的地图会按单词识别。 [→](#several-anarchies)
- **修复**花费 10 000 $，恢复全部耐久。突袭期间不能修复。
- **护盾**：每小时 5 000 $。期间爆炸无效，并有一道墙阻止外人进入，靠近时可看到粒子。默认公会每天有 12 小时护盾，可分次使用。[两种模式与示例](#clan-shield)
- **公会之心被毁**：土地不再受保护，24 小时后才能在此地图放新基地。建筑保留。
- **权限**：按钮打开“职位 × 门、箱子、建造”表格。绿色允许，红色禁止。旁边还有 PvP、仅公会可进入和盟友权限按钮。“仅公会可进入”只在和平地图有效；突袭地图上任何人都能进入。那里 PvP 始终开启，公会可以反击。
- **流动文字**显示在基地上方：150 公会红宝石，在 `/clan tag` 中一次购买。

<a id="clan-shield"></a>
**基地上方的文字**（1.5.6）。点击公会之心或输入 `/clan base` 打开菜单，最下面一排用来设置文字。只有能管理基地的人才能看到。

1. 点击告示牌：依次切换各行，“第 2 行，共 4 行”。右键 — 返回上一行。
2. 旁边的染料显示或隐藏该行。
3. 品红色染料更改样式：普通、白色或 13 种流光。
4. 绿宝石添加自定义行：在聊天中输入文字。书可修改文字，Shift+右键删除该行。
5. 指南针可转动文字：面向玩家、北、南、东或西。右侧的地图可开启双面文字：从背面也能正确阅读。

第一行（标签和名称）始终显示。如果公会购买了流动颜色，只能关闭这一项。限制由管理员在 `clans/clans.yml` → `base.label` 中设置：`own-lines`（自定义行数）、`line-length`（长度）、`can-hide`（可隐藏的行）、`styles`（样式）、`can-turn`。

### 护盾：分次或严格

护盾在 `/clan base` 用金库的钱购买：左键 1 小时，右键 6 小时，Shift+点击购买全部剩余。突袭期间不能购买。管理员在 `clans/clans.yml` 中选择模式：

| | `mode: parts` — 分次 | `mode: strict` — 严格 |
|---|---|---|
| 可用多少 | 每天 12 小时，可任意拆分：现在 1 小时，之后 6 小时 | 一次购买，最多 12 小时 |
| 延长已开启的护盾 | 可以，只要还有剩余小时 | 不可以 |
| 何时能再买 | 首次购买 24 小时后恢复为 12 小时 | 护盾结束后等待 24 小时 |
| 不间断的最长护盾 | 12 小时，之后至少间隔 3 小时 | 12 小时，之后至少间隔 3 小时 |

间隔 3 小时是为了避免跨日时出现 24 小时护盾：午夜前 12 小时，紧接着再 12 小时。

**现成设置。**默认，每天 12 小时分次使用：

```yaml
base:
  shield:
    mode: parts
    price-per-hour: 5000
    max-hours: 12
    refill-hours: 24
    min-pause-hours: 3
```

护盾 12 小时，间隔 8 小时，再 12 小时：

```yaml
base:
  shield:
    mode: strict
    price-per-hour: 5000
    max-hours: 12
    cooldown-hours: 8
    min-pause-hours: 3
```

然后 `/ibe reload`。`refill-hours` 只在 `parts` 有效，`cooldown-hours` 只在 `strict` 有效，`min-pause-hours` 两者都有效。

<a id="clan-tasks"></a>
### 任务

每周一每张地图有 3 个新任务：出售、采矿、击杀生物、完成任务、一起游玩等。进度共享：成员在本地图所做的都算。奖励进入本地图金库，公会获得经验。列表和奖励在 `tasks.list`。

<a id="clan-own-tasks"></a>
**自定义任务.** 打开 `clans/clans.yml` 的 `tasks` 部分。已有八个任务：可以修改、删除或添加自己的一行，然后 `/ibe reload`。每周一插件会为每张地图从列表中选出 `per-week` 个任务。

```yaml
tasks:
  per-week: 3
  list:
    - {type: mine, amount: 1000, money: 20000, xp: 150}
    - {type: player-kill, amount: 15, money: 15000, xp: 150, maps: [anarchy]}
```

`amount` 是全公会共同完成的数量，`money` 进入该地图金库，`xp` 归公会。`maps` 可省略：省略时任务可出现在任何地图。

| `type` | 公会需要做什么 (`amount: 100`) |
|---|---|
| `sell-money` | 出售总额 100 |
| `sell-items` | 出售物品：100 |
| `mine` | 开采矿石：100 |
| `kill` | 击杀生物：100 |
| `player-kill` | 击杀玩家：100 |
| `quest` | 完成任务：100 |
| `online` | 全公会在线分钟：100 |
| `case-open` | 开启箱子：100 |
| `auction-sell` | 拍卖售出：100 |
| `auction-buy` | 拍卖购入：100 |
| `casino-play` | 玩赌场：100 |
| `daily` | 领取每日奖励：100 |

<a id="clan-boost"></a>
### 增益

全体成员在本地图赚得更多：生物、矿石、`/sell` 和职业。可与普通 `/booster` 叠加。会长和副会长可用金库的钱购买，红宝石仅会长可用。

| | | |
|---|---|---|
| ×1.25 | 60 min | 20 000 $ |
| ×1.5 | 60 min | 50 000 $ |
| ×1.5 | 60 min | 60 红宝石 |

<a id="clan-salary"></a>
### 工资与奖金

会长为每个职位设置工资：`/clan bank` → 工资。每 7 天从本地图金库发放。7 天未上线者不发。钱不够时插件会在第二天重试。

```
/clan salary                            # 工资菜单
/clan salary officer 5000               # 每位官员 5 000 $，0 为取消
/clan bonus 500                         # 立即给每位成员 500 $
```

<a id="clan-allies"></a>
### 联盟

盟友不能互相伤害，可用 `/ac` 聊天。会长可对盟友开放基地：门、箱子或全部。最多 3 个盟友，双方都需同意。

```
/clan ally FOX                          # 提议结盟；对方输入同样命令并写上您的标签
/clan unally FOX                        # 解除联盟
/ac Hi!                                 # 发消息给自己公会和所有盟友
```

<a id="clan-war"></a>
### 战争

<p align="center"><a href="images/gallery/1.5.3-clan-wars.png"><img src="images/gallery/1.5.3-clan-wars.png" alt="战争、联盟、公会排行和名人堂" width="800"></a><br><sub>战争、联盟、公会排行和名人堂</sub></p>

1. 前往无政府地图发起挑战：`/clan war FOX 20000`。20 000 $ 是押注，必须在本地图金库中。
2. 对方有 24 小时在 `/clan war` 中接受或拒绝。接受后双方押注被冻结，无人能取。
3. 准备 24 小时，然后战斗 3 天。击杀敌人得 1 分，同一受害者 10 分钟内只算一次。只有接受战争时在公会中的成员才算。
4. 先到 50 分或结束时领先者获得双方押注，扣除 5% 税。平局则退还。

```
/clan war                               # 当前战争与挑战
/clan war FOX 20000                     # 挑战公会 FOX，押注 20 000 $
/clan war surrender                     # 投降，双方押注归敌方
```

成立不足 3 天的公会不能被挑战。与同一公会再战需等 3 天。地图重置时押注退还。

<a id="clan-points"></a>
### 据点

管理员在无政府地图放置据点。公会在圈内站 5 分钟即可占领。占领期间只要有成员在线，金库每小时得到 1 000 $。圈内有两个公会时占领停止。

```
/clanadmin point create Center 6        # 站在中心；6 是半径（格）
/clanadmin point list
/clanadmin point delete Center
```

权限：`ibeconomy.clan.admin`。一个公会可占 1 个据点（`points.per-clan`）。

<a id="clan-fame"></a>
### 公会名人堂

地图赛季结束（重置）时，最富有的三个公会永久进入此处，并在新金库中获得 50 000、25 000 和 10 000 $。

```
/clan fame
/ibholo create clans-fame anarchy
/ibholo create clans-wins all
/ibholo create clan-wars anarchy
```

<p align="center"><a href="images/gallery/1.5.3-clan-holograms.png"><img src="images/gallery/1.5.3-clan-holograms.png" alt="全息图 clan-wars、clans-wins、clans-fame" width="800"></a><br><sub>全息图 <code>clan-wars</code>、<code>clans-wins</code>、<code>clans-fame</code></sub></p>

### 告示牌与会长雕像

**告示牌：**第一行写 `[Clan]`，会显示您公会的标签、名称、等级和会长。

**雕像：**`/ibstatue podium clans clans` 放置三座：前三公会的会长。最后的 `clans` 可换成 `clans:money`、`clans:kills`、`clans:wins`。

<a id="clan-config"></a>
### `clans/clans.yml` 中可以修改什么

| | | |
|---|---|---|
| `create.price` | `10000` | 创建公会的价格（0 为免费） |
| `rejoin-hours` | `24` | 退出者多少小时后可加入其他公会 |
| `novice-days` | `3` | 新人多少天后成为成员 |
| `roles.<role>.withdraw-per-day` | `50000 / 5000 / 0 / 0` | 某职位每天可从金库取出的金额 |
| `levels` | `6` | 每级的经验、人数、仓库格数和金库上限 |
| `xp.daily-limit-per-player` | `100` | 一名玩家每天最多带来的经验 |
| `bank.fee.max`, `bank.percent.max` | `100000, 10` | 会长可设置的最高会费和最高百分比 |
| `friendly-fire.protect` | `true` | `true`：成员之间不能互相伤害 |
| `rubies.rename-price`, `icon-price`, `second-home-price` | `100, 50, 150` | 红宝石价格：新名称、图标、第二个家 |

`/ibe reload`

<a id="clan-help"></a>
### 如果有问题

| | |
|---|---|
| 仓库“仅可查看” | 你处于创造模式、你的职位只能查看，或其他成员正打开着仓库 |
| TAB 有标签但聊天没有 | 把它加到 `GroupFormat` 的每一行，见上文 |
| 聊天显示文字 `%ibeco_clan_tag_%` | 没有安装 PlaceholderAPI |
| 流动标签在聊天中不动 | Minecraft 就是这样：已发送的行不会变化。在 TAB、菜单和全息中会流动 |
| “请站在您的领地内” | 站到您的领地方块所在处。公会之家只是传送点 |

### 管理员

`/clanadmin` 可管理任何公会：查看金库、仓库和日志，改名，更换会长，冻结（无法取出任何东西），删除。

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

`clans/clans.yml` · `data/clans-data.yml`, `clans-vaults.yml`, `clans-log.yml`, `clans-bases.yml`, `clans-tasks.yml`, `clans-wars.yml`, `clans-points.yml`, `clans-fame.yml` — 公会数据；只需编辑 `clans.yml`.

---

<a id="all-holograms"></a>
## 54. 所有全息图及其命令

复制命令，站到想放置全息图的位置并发送。需要权限 `ibeconomy.holo`。游戏内：`/ibholo templates`。

**如何选择地图。** 以击杀榜为例，其他相同：

```
/ibholo create kills-top                # 您就在该地图上：显示此地图
/ibholo create kills-top anarchy        # 您在大厅：在末尾加上地图名
/ibholo create kills-top all            # 一次显示全服，所有此类全息图见下方
```

**[→ 全服全息图（all）](#holo-all)**

请将 `<...>` 中的词替换为您自己的。

| 命令 | 显示内容 |
|---|---|
| `/ibholo create top` | 最富有的玩家（点击 —— 排行榜菜单） |
| `/ibholo create week` | 本周收入最高 |
| `/ibholo create day` | 今日收入最高 |
| `/ibholo create tops` | 轮流显示总榜、周榜和日榜 |
| `/ibholo create mine <矿场名称>` | 矿场：剩余矿石，重置倒计时 |
| `/ibholo create goal <目标 id>` | 服务器目标：进度条，已筹集和剩余 |
| `/ibholo create lottery` | 彩票奖池和开奖倒计时（点击 —— 买彩票） |
| `/ibholo create casino` | 赌场赢家排行（点击 —— 赌场菜单） |
| `/ibholo create coinflip` | 公开的抛硬币下注和最大一注（点击 —— 面板） |
| `/ibholo create jackpot` | 某地图的奖池、玩家和开奖倒计时（点击 —— 参与） |
| `/ibholo create crash` | 当前崩盘倍数和最近结果（点击 —— 游戏） |
| `/ibholo create roulette` | 轮盘倒计时和最近颜色（点击 —— 下注） |
| `/ibholo create toprewards` | 周榜和月榜奖金，距发放时间 |
| `/ibholo create halloffame` | 某地图上一赛季前三名 |
| `/ibholo create clans-top` | 公会等级榜，全服（点击 — 公会排行榜） |
| `/ibholo create clans-money` | 某地图或全服（all）最富有的公会 |
| `/ibholo create clans-kills` | 某地图或全服（all）公会击杀榜 |
| `/ibholo create clans-wins` | 公会战争胜场，地图或全服（all） |
| `/ibholo create clans-fame` | 上赛季最佳三个公会 |
| `/ibholo create clan-wars` | 进行中的公会战争：比分与剩余时间 |
| `/ibholo create arena-top`（1.6.0） | 竞技场最强：日、周、总榜的页面 |
| `/ibholo create arena-top-day`（1.6.0） | 今日最强；还有 `arena-top-week`、`arena-top-all` |
| `/ibholo create duels-top`（1.6.0） | 最强决斗者：分页；还有 `duels-top-day`、`duels-top-week`、`duels-top-all` |
| `/ibholo create arena-enter`（1.6.0） | 竞技场入口：多少人，点击为 `/arena` |
| `/ibholo create map-events`（1.6.0） | 地图所有事件和下一个的时间 |
| `/ibholo create airdrop`（1.6.0） | 空投：在哪里、什么时候 |
| `/ibholo create secret-trader`（1.6.0） | 神秘商人：在这里或多久后来 |
| `/ibholo create contest`（1.6.0） | 比赛：时间和前三名 |
| `/ibholo create boss`（1.6.0） | Boss：血量和伤害 |
| `/ibholo create courier`（1.6.0） | 快递：点击拿包裹 |
| `/ibholo create halloffame-server` | 全服名人堂：获得第1、2、3名最多的玩家 |
| `/ibholo create bounties` | 最高的悬赏 |
| `/ibholo create treasury` | 服务器国库中的金钱 |
| `/ibholo create economy` | 地图经济：全部金钱、最富有者、今日收入 |
| `/ibholo create exchange` | 汇率 |
| `/ibholo create realty` | 出售中的房屋（点击 —— 选择房屋） |
| `/ibholo create event <日期和时间> <标题>` | 活动倒计时 |
| `/ibholo create info <标题>` | 自定义行的信息板 |
| `/ibholo create balance` | 你在每张地图和银行中的金钱 — *个人：每位玩家看到自己的数据* |
| `/ibholo create daily` | 你的每日奖励连签（点击 —— 领取） — *个人：每位玩家看到自己的数据* |
| `/ibholo create welcome` | 带玩家名字和金钱的欢迎 — *个人：每位玩家看到自己的数据* |
| `/ibholo create shop` | 捐赠商店（带地图 — 该地图的商店） |
| `/ibholo create shop-vip` | shops/shop.yml 中的 VIP 商店（点击 —— shop:vip） |
| `/ibholo create shop-legend` | shops/shop.yml 中的 Legend 商店（点击 —— shop:legend） |
| `/ibholo create shop-mixed` | shops/shop.yml 中所有人可用的商店，部分商品仅限特权（点击 —— shop:mixed） |
| `/ibholo create shop-battle` (1.6.0) | 战斗物品：价格和配方（点击 — shop:battle） |
| `/ibholo create auction` | 拍卖行（带地图 — 该地图的拍卖行，大厅也可；点击 — /ah） — *个人：每位玩家看到自己的数据* |
| `/ibholo create quests` | 玩家所在地图或指定地图的任务（点击 — /quests） — *个人：每位玩家看到自己的数据* |
| `/ibholo create pass` | 玩家所在地图或指定地图的赛季通行证（点击 — /pass） — *个人：每位玩家看到自己的数据* |
| `/ibholo create quests-top` | 地图本月任务最佳玩家（带地图 — 该地图；点击 — 其任务） |
| `/ibholo create auction-top` | 地图本月拍卖行最佳卖家（带地图 — 该地图；点击 — 其拍卖行） |
| `/ibholo create eco-event` | 进行中或下一个经济活动（点击 — 活动列表） |
| `/ibholo create kills-top` | 地图击杀榜：总榜、本周、今天（在大厅请指定地图） |
| `/ibholo create kills-top-day` (1.5.7) | 地图击杀榜：仅今天，不切换 |
| `/ibholo create kills-top-week` (1.5.7) | 地图击杀榜：仅本周，不切换 |
| `/ibholo create kills-top-all` (1.5.7) | 地图击杀榜：仅总榜，不切换 |
| `/ibholo create online-top` | 地图时长榜：总榜、本周、今天（在大厅请指定地图） |
| `/ibholo create sawmill`（1.5.6） | 伐木场：每位玩家看到自己的等级、砍树数和收入 |
| `/ibholo create mine-level dig`（1.5.6） | 带玩家等级的矿场（`dig` — 矿场名称） |
| `/ibholo create rtp`（1.5.6） | 随机传送区标牌：深坑、传送门 |
| `/ibholo create online-top-day` (1.5.6) | 地图时长榜：仅今天，不切换 |
| `/ibholo create online-top-week` (1.5.6) | 地图时长榜：仅本周，不切换 |
| `/ibholo create online-top-all` (1.5.6) | 地图时长榜：仅总榜，不切换 |
| `/ibholo create awards` | 排行榜奖励看板：每日、每周、清档时（不可点击） |
| `/ibholo create dmarket` | 赞助市场：在售数量（点击 — /dmarket） |
| `/ibholo create market` | 带箭头的交易所价格；在大厅请指定地图（点击 — /market） — *个人：每位玩家看到自己的数据* |
| `/ibholo create orders` | 该地图最有价值的求购单；在大厅请指定地图（点击 — /orders） — *个人：每位玩家看到自己的数据* |
| `/ibholo create contracts` | 地图的服务器合约：需要提交什么及进度（点击 — /contracts） — *个人：每位玩家看到自己的数据* |
| `/ibholo create achievements` | 地图上成就最多的玩家（点击 — /achievements） — *个人：每位玩家看到自己的数据* |
| `/ibholo create liveauction` | 实时拍卖：拍品、出价和剩余时间（点击 — 出价） — *个人：每位玩家看到自己的数据* |
| `/ibholo create custom` | 自定义全息图：/ibholo text <名称> title\|add，可用任意颜色和动画 |
| `/ibholo create world-survival` | 生存传送门上方的标牌（绿色） |
| `/ibholo create world-anarchy` | 无政府传送门上方的标牌（红色） |
| `/ibholo create world-hub` | 大厅标牌：问候、各地图在线人数（个人） |

`shops/shop.yml` 中每个有名称的商店会自动生成 `shop-<名称>` 模板。

<a id="holo-all"></a>
### 全服全息图（all）

用 `all` 代替地图名，全息图会合并所有地图。支持此功能的全部全息图：

**金钱**

```
/ibholo create top all                  # 最富有的玩家：所有地图金钱之和
/ibholo create week all                 # 本周赚得最多的玩家
/ibholo create day all                  # 今天赚得最多的玩家
/ibholo create tops all                 # 自动翻页：总计、本周、今天
/ibholo create top rubies               # 红宝石本来就是全服通用，不需要 all
```

**击杀和在线时长**

```
/ibholo create kills-top all            # 击杀：总计、本周、今天
/ibholo create online-top all           # 在线时长：总计、本周、今天
/ibholo create online-top-week anarchy  # 单一时段的时长：今天、本周、总计 (online-top-day, online-top-week, online-top-all)
```

**名人堂**

```
/ibholo create halloffame all           # 所有赛季中获得第 1、2、3 名次数最多的玩家
```

**公会**

```
/ibholo create clans-top                # 按等级排列的公会，始终为全服，不需要 all
/ibholo create clans-money all          # 最富有的公会
/ibholo create clans-kills all          # 按击杀排列的公会
/ibholo create clans-wins all           # 按战争胜场排列的公会
/ibholo create clans-fame all           # 最近一个已结束赛季的最佳公会，不论在哪张地图
/ibholo create clan-wars all            # 所有地图上正在进行的战争
```

其他全息图（国库、彩票、矿场、任务、拍卖行、市场）只属于一张地图：请写地图名，而不是 `all`。

### 按钮

按钮会打开菜单。末尾可加地图，例如 `/ibholo create button auction:anarchy`。

| 命令 | 打开 |
|---|---|
| `/ibholo create button bank` | 银行 |
| `/ibholo create button top` | 玩家排行 |
| `/ibholo create button history` | 历史 |
| `/ibholo create button shop` | 捐赠商店 |
| `/ibholo create button pay` | 转账 |
| `/ibholo create button daily` | 每日奖励 |
| `/ibholo create button lottery` | 彩票 |
| `/ibholo create button goals` | 服务器目标 |
| `/ibholo create button realty` | 房地产 |
| `/ibholo create button privat-shop` | 领地方块 |
| `/ibholo create button exchange` | 兑换 |
| `/ibholo create button toprewards` | 排行奖励 |
| `/ibholo create button bounty` | 悬赏 |
| `/ibholo create button sell` | 全部出售 |
| `/ibholo create button halloffame` | 名人堂 |
| `/ibholo create button mapmoney` | 跨地图转账 |
| `/ibholo create button account` | 共享账户 |
| `/ibholo create button insurance` | 保险 |
| `/ibholo create button referral` | 邀请好友 |
| `/ibholo create button auction` | 拍卖行 |
| `/ibholo create button mail` | 邮箱 |
| `/ibholo create button quests` | 任务 |
| `/ibholo create button pass` | 赛季通行证 |
| `/ibholo create button events` | 经济活动 |
| `/ibholo create button menu` | 主菜单 |
| `/ibholo create button deposits` | 定期存款 |
| `/ibholo create button boosters` | 加成 |
| `/ibholo create button jobs` | 职业 |
| `/ibholo create button orders` | 求购单 |
| `/ibholo create button market` | 交易所 |
| `/ibholo create button dmarket` | 赞助市场 |
| `/ibholo create button findshop` | 搜索商店 |
| `/ibholo create button myshops` | 我的商店 |
| `/ibholo create button vote` | 投票 |
| `/ibholo create button sellchest` | 自动出售箱 |
| `/ibholo create button achievements` | 成就 |
| `/ibholo create button collections` | 收藏 |
| `/ibholo create button contracts` | 合同 |
| `/ibholo create button liveauction` | 现场拍卖 |
| `/ibholo create button mystats` | 我的统计 |
| `/ibholo create button topkills` | 击杀榜 |
| `/ibholo create button toponline` | 在线时长榜 |
| `/ibholo create button clan` | 公会 |
| `/ibholo create button clantop` | 公会排行榜 |
| `/ibholo create button case:<id>` · `casino:crash` · `trader:<id>` · `open:<menu>` · `command:<...>` | 箱子、赌场游戏、NPC 商店、自定义菜单、任意命令 |

### 移动、修改、删除

```
/ibholo list                            # 所有全息图的名称
/ibholo menu                            # 同一列表的窗口：传送、移动、删除
/ibholo move kills-top-1                # 移动到您所在位置
/ibholo delete kills-top-1              # 删除
/ibholo text kills-top-1 title &6TOP    # 自定义标题
/ibholo set kills-top-1 map anarchy     # 更换地图
/ibholo text kills-top-1 clear          # 恢复模板外观
```

---

<a id="command-examples"></a>
## 55. 所有命令及示例

复制命令并修改名称和数字。管理员命令需要 OP 或下一节中的权限。

<a id="player-commands"></a>
### 玩家命令

**无需给任何人授权：** 这些命令对每位玩家立即可用。如果某功能在 `config.yml` 中关闭，对应命令也不存在。

**金钱**

```
/balance                      # 您有多少钱
/balance Steve                # 其他玩家有多少钱
/pay Steve 100                # 转账 100
/pay Steve 10 rubies          # 转另一种货币
/pay                          # 在菜单中选择玩家
/payrequest Steve 500         # 向玩家索要钱款
/paytoggle                    # 关闭或允许别人向您转账
/history                      # 钱从哪来、到哪去
/mystats week                 # 一周的收入和支出
/baltop anarchy               # 某地图最富有的玩家
/withdraw 1000                # 把钱变成纸币
/coins withdraw 100           # 把钱变成硬币
/exchange rubies dollars 10   # 兑换货币
/mapmoney anarchy 500         # 把钱转到另一张地图
/moveitems                    # 在无政府地图之间转移物品
/arena                        # 竞技场窗口；/arena pvp-1 直接进这个
/arena leave                  # 离开竞技场
/arena top week               # 竞技场战士排行榜
/duel Steve 5000              # 决斗：窗口或直接挑战
/duel accept                  # 接受挑战，拒绝
/pvp                          # 与 /arena 相同：竞技场窗口；/pvp pvp-1 直接进这个，/pvp leave 离开
/pvpmode                      # 是否在战斗中，新手保护
/mapevents                    # 地图事件：现在有什么，下一个什么时候
/mapevents start boss all     # 开始或停止事件
/contest                      # 正在进行的比赛和您的分数
/courier                      # 拿包裹
```

**银行和贷款**

```
/bank                         # 打开银行
/bank deposit 5000            # 存钱，可得利息
/bank withdraw all            # 全部取出
/bank upgrade                 # 升级银行
/loan take 1000               # 贷款
/loan repay all               # 还清贷款
/termdeposit open week 5000   # 7 天定期，利率更高
/insurance buy 7              # 为您的钱投保 7 天
/lend Steve 1000 10 7         # 以 10% 借出 1000，为期 7 天
/account create home          # 名为 home 的共享账户
/account deposit home 500     # 向其存入 500
```

**交易和商店**

```
/trade Steve                   # 安全交换物品和金钱
/sell hand                     # 出售手中物品
/sell all                      # 出售所有可卖物品
/worth diamond                 # 物品的价格
/ah                            # 打开拍卖行
/ah sell 500                   # 以 500 上架手中物品
/ah bid 100                    # 从 100 开始竞拍
/ah search diamond             # 搜索拍品
/ibmail                          # 领取物品和购买的东西
/ibmail send Steve Hi!           # 寄出手中物品
/orders create diamond 64 60   # 以每个 60 收购 64 颗钻石
/market buy diamond 10         # 在市场购买
/dmarket sell 50               # 以 50 红宝石上架手中物品
/findshop diamond              # 哪里有玩家卖钻石
/myshops                       # 您的商店和库存
/donateshop                    # 捐赠商店
/sellchest buy                 # 自动出售内容的箱子
/sellwand buy                  # 出售箱子内容的魔杖
```

**奖励和任务**

```
/daily                    # 每日奖励
/quests                   # 每日和每周任务
/pass                     # 赛季通行证
/achievements             # 成就和称号
/collections              # 提交成套物品
/contracts                # 全服共同任务
/jobs join miner          # 成为矿工
/booster                  # 收入增益
/ibkit starter            # 领取礼包
/ibcase keys              # 您的箱子钥匙
/vote                     # 为服务器投票
/referral Steve           # 说明是谁邀请了您
/promo CODE               # 输入优惠码
/goal give fountain 100   # 为服务器目标出资
/events                   # 正在进行的活动
/toprewards               # 给收入最高者的奖品
```

**游戏**

```
/casino                  # 所有游戏在一个菜单
/coinflip 100 heads      # 押 100 在正面
/coinflip Steve 100      # 挑战玩家
/jackpot 500             # 加入公共奖池
/rps Steve 100           # 石头剪刀布
/crash 100 2             # 押 100，在 x2 时提现
/roulette red 100        # 押 100 在红色
/mines 100 5             # 有 5 颗地雷的场地
/tower 100 easy          # 攀登高塔
/blackjack 100           # 与庄家玩牌
/lottery buy 5           # 5 张彩票
/bid 1000                # 在实时拍卖中出价
/bounty set Steve 1000   # 悬赏某玩家
```

**自己的领地**

```
/privat               # 在菜单中查看您的领地
/privat add Steve     # 让朋友进入
/privat shield 2      # 2 小时防爆护盾
/privat clan chests   # 向公会开放箱子
/phome 1              # 传送到 1 号领地
/realty               # 出售和出租的房屋
```

**排行榜和菜单**

```
/ibmenu                  # 所有功能在一个菜单
/topkills week           # 本周击杀最多的人
/toponline day anarchy   # 今天在 Anarchy 玩得最久的人
/halloffame all          # 所有赛季的最佳玩家
/cmdprices               # 哪些命令收费
/subscriptions           # 您的定期付款
```

**公会**

```
/clan create Wolves WOLF    # 创建公会：名称和标签
/clan invite Steve          # 邀请玩家
/clan join Wolves           # 加入公会
/clan role Steve officer    # 更改职位
/clan bank deposit 1000     # 向公会金库存钱
/clan chest                 # 公共仓库
/clan sethome               # 在此设置公会之家
/clan home                  # 前往公会之家
/clan tag                   # 标签外观
/clan base                  # 公会基地
/clan tasks                 # 本周任务
/clan boost                 # 一小时内所有人赚更多
/clan salary officer 5000   # 给军官的每周工资
/clan bonus 500             # 立即给每位成员 500
/clan ally FOX              # 提议结盟
/clan war FOX 20000         # 有赌注的战争
/clan top wins all          # 按战争胜场排列的公会
/clan fame                  # 公会名人堂
/cc Hi!                     # 给公会的消息
/ac Hi!                     # 给公会和盟友的消息
/clan leave                 # 离开公会
/clan info WOLF             # 查看任意公会
/clan shop                  # 公会商店
/clan help                  # 公会全部命令
/clanbank info              # 公会金库的钱
/helpers miner              # 直接打开矿工助手
/buyer farm                 # 直接打开收购商的农场分类
/sellchest info             # 出售箱的作用和价格
/sellwand info              # 出售魔杖的作用和价格
```

<a id="admin-commands"></a>
### 管理员命令

**首次设置**

```
/ibe setup               # 用鼠标设置，七个问题
/ibe editor              # 在菜单中设置价格、商店和开关
/ibe language en         # 插件语言；auto：每位玩家用自己的语言
/ibe reload              # 应用文件中的更改
/ibe doctor              # 查找设置中的错误
/ibe info                # 版本、数据库、状态
/ibe backup              # 备份余额
/ibe backups             # 备份列表
/ibe update              # 检查新版本
/ibe network             # 网络中哪些服务器在运行
/ibe import essentials   # 从其他插件导入余额
/ibe confirm             # 确认清档、导入或恢复
```

**玩家的钱**

```
/ibe players                             # 用鼠标管理玩家和余额
/eco give Steve 1000                    # 给钱
/eco give Steve 50 rubies               # 给另一种货币
/eco give Steve 1000 dollars anarchy    # 在指定地图给钱
/eco take Steve 500                     # 扣钱
/eco set Steve 0                        # 设置准确余额
/eco reset Steve                        # 恢复初始余额
/eco history Steve                      # 玩家的所有操作
/eco undo 125                           # 撤销 125 号操作
/eco stats 7                            # 7 天的经济情况
/ibe freeze Steve                       # 冻结可疑玩家的钱
/ibe unfreeze Steve                     # 解冻
/ibe hide Steve                         # 在排行榜中隐藏玩家
/ibe startbalance dollars anarchy 500   # 某地图新玩家的初始金钱
/ibe reset dollars anarchy 0            # 清空某地图的钱
/treasury                               # 服务器国库
/treasury give Steve 1000               # 从国库付款
/dupecheck Steve                        # 清点玩家的贵重物品
ibtopup Steve 100 order-1               # 从网站或控制台充值
```

**放置到世界中**

```
/ibholo create top                 # 最富有玩家的全息图
/ibholo templates                  # 所有全息图类型
/ibholo delete top-1               # 移除全息图
/ibtrader presets                  # 现成的商人
/ibtrader create ore ore-buyer     # 收购矿石的商人
/ibtrader holo all height 0.5      # 抬高所有商人的标签
/ibcase create box1 common         # 在您看向的方块上放箱子
/ibcase givekey Steve common 3     # 给 3 把钥匙
/ibstatue podium                   # 三位最富有者的雕像
/slots create slot1                # 在您看向的方块上放老虎机
/ibmine wand                       # 插件的金斧
/ibmine create iron                # 在标记区域建矿场
/ibmine interval iron 30           # 每 30 分钟补充一次
/realty add house1 sale 50000      # 出售区域
/clanadmin point create Center 6   # 占领点，半径 6
```

**活动和礼物**

```
/ibe open Steve bank           # 为玩家打开菜单
/ibkits give Steve starter     # 给礼包
/booster give Steve x2 60      # 60 分钟 x2 增益
/goal create fountain 100000   # 开始筹款
/contracts start random        # 启动随机合约
/bid start random              # 启动实时拍卖
/lottery draw                  # 立即开奖
/toprewards payout week        # 立即发放本周奖品
/pass addxp Steve 100          # 赛季通行证经验
/achievements reset Steve      # 重置玩家的成就
/sellchest give Steve          # 给出售箱
/sellwand give Steve 0         # 无限次魔杖
/vote test Steve               # 测试投票奖励
/autobalance                   # 自动平衡报告
```

**服务器秩序**

```
/privat list Steve            # 玩家的领地
/privat delete                # 删除您所在的领地
/privat cleanup 180           # 180 天未上线者的领地
/realty free house1           # 驱逐业主
/ah admin list Steve          # 玩家的拍品
/ah admin remove 15           # 移除 15 号拍品
/loan forgive Steve           # 免除贷款
/clanadmin info WOLF          # 公会的全部信息
/clanadmin freeze WOLF        # 冻结公会金库
/clanadmin base WOLF remove   # 移除公会基地
/clanadmin spy                # 查看公会聊天
/ibmenus list                 # 您自己的菜单
/rubies help                  # 该货币的命令
/rubies history Steve         # 玩家在该货币中的操作
/rubies reset Steve           # 恢复初始余额
```

<a id="every-command"></a>
### 全部命令：别名和可接的子命令

插件的全部命令。别名效果相同。`rubies` 代表您任意货币的命令。名称可在设置中修改，见[自定义命令名](CONFIG.zh.md#command-names)。`give`、`reset`、`start` 等供管理员使用，玩家在提示中看不到。

| 命令 | 别名 | 子命令 | 权限 |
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
## 56. 所有权限：谁拥有什么

普通玩家已拥有所需的一切。只有想给更多或收回某个命令时才需要设置权限。使用 LuckPerms：

```
/lp group vip permission set ibeconomy.daily.vip true             # 给某个组权限
/lp group default permission set ibeconomy.casino false           # 收回所有人的某个命令
/lp user Steve permission set ibeconomy.holo true                 # 给单个玩家权限
```

**所有人默认拥有，无需授权**

| 权限 | 命令 |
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
| `ibeconomy.trader.use` | 与 NPC 商人交易 |
| `ibeconomy.case.use` | 开启箱子 |
| `ibeconomy.sign.use` | 使用商店告示牌 |
| `ibeconomy.sign.create.trade` | 创建自己的 `[Trade]` 告示牌 |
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
| `ibeconomy.moveitems.unlimited` | 没有每日上限，默认无人拥有 |
| `ibeconomy.arena` | 竞技场：进入、离开、排行榜 |
| `ibeconomy.arena.bypass` | 不走入口进入封闭的竞技场 |
| `ibeconomy.duel` | 押注决斗 |
| `ibeconomy.pvp` | `/pvpmode`：战斗和新手保护 |
| `ibeconomy.pvp.toggle` | `/pvpmode on` 和 `/pvpmode off`，还需要 `toggle.enabled` |
| `ibeconomy.combat.bypass` | 战斗中也能用命令 |
| `ibeconomy.mapevents` | 事件窗口 |
| `ibeconomy.mapevents.admin` | `/mapevents start`、`stop` 和 `tp`，聊天中的传送按钮 |
| `ibeconomy.contest` | 比赛窗口 |
| `ibeconomy.courier` | 拿包裹 |
| `ibeconomy.battleitems` | 合成、查看和使用战斗物品 |
| `ibeconomy.battleitems.admin` | 给予战斗物品 |
| `ibeconomy.trap` | 合成、查看和使用陷阱 |
| `ibeconomy.trap.admin` | 给予陷阱 |
| `ibeconomy.pass` | `/pass` |
| `ibeconomy.jobs` | `/jobs` |
| `ibeconomy.kit` | `/ibkit` |
| `ibeconomy.booster` | `/booster` |
| `ibeconomy.events` | `/events` |

**OP 拥有。要给管理人员，请用上面的命令**

| 权限 | 命令 |
|---|---|
| `ibeconomy.bypass.playtime` | 可在满足 `pay.min-playtime-minutes` 之前转账 |
| `ibeconomy.pay.all` | `/pay * <amount>` |
| `ibeconomy.eco` | `/eco give\|take\|set\|reset` |
| `ibeconomy.eco.history` | `/eco history <player>` |
| `ibeconomy.eco.audit` | `/eco audit` (1.6.2) |
| `ibeconomy.protection.alerts` | 接收保护提醒 |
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
| `ibeconomy.update.notify` | 进入时提示 IB Economy 新版本 |
| `ibeconomy.sign.create.buy` | `[Buy]` |
| `ibeconomy.sign.create.sell` | `[Sell]` |
| `ibeconomy.sign.create.sellall` | 创建 `[SellAll]` 告示牌（一键卖出全部） |
| `ibeconomy.sign.admin` | 打开和破坏他人的商店箱子与告示牌 |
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
| `ibeconomy.orders.admin` | 关闭他人的求购单 |
| `ibeconomy.findshop.teleport` | 从 `/findshop` 传送到商店 |
| `ibeconomy.sellchest.admin` | 给予、打开和破坏任意自动出售箱 |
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
| `ibeconomy.quickedit` | Shift+右键点击全息图、村民、雕像或箱子打开其卡片（1.5.6） |
| `ibeconomy.sellwand.use` | `/sellwand` |

**默认无人拥有。请自行授予各组**

| 权限 | 作用 |
|---|---|
| `ibeconomy.protection.bypass` | 永不被自动冻结 |
| `ibeconomy.bypass.tax` | 免转账税 |
| `ibeconomy.bypass.cooldown` | 无转账冷却 |
| `ibeconomy.top.exempt` | 永不显示在排行榜 |
| `ibeconomy.tax.exempt` | 免财富税 |
| `ibeconomy.deathloss.exempt` | 死亡不掉钱 |
| `ibeconomy.bounty.exempt` | 不能被悬赏 |
| `ibeconomy.bypass.paylimit` | 无每日转账上限 |
| `ibeconomy.daily.vip` · `ibeconomy.daily.premium` | 每日奖励倍率（`daily.multipliers`，可添加任意权限） |
| `ibeconomy.trader.remote` | 1.4.8：不走到 NPC 而用菜单按钮打开商人（`…remote.<商店>` —— 单个商店） · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.casino.unlimited` | 赌场无每日次数限制 |
| `ibeconomy.jobs.vip` | 可同时拥有更多职业 |
| `ibeconomy.dupewatch.bypass` | 不受防复制监控检查 |
| `ibeconomy.topup` | 玩家使用 `ibtopup`（仅当 `donations.console-only: false`）；控制台从不需要 |
| `ibeconomy.privat.unlimited` · `ibeconomy.privat.limit.<n>` | 更多领地：`privat.limit.5` —— 每张地图 5 个 |
| `playtime-rewards.rewards.<名称>.permission` 中的任意权限（示例 `ibeconomy.reward.vip`） | 对应的在线奖励（`mode: best` 时取最大者） |
| `ibeconomy.earn.vip` | 怪物和矿石收入加成（`earnings.vip-bonus-percent`） |
| `ibeconomy.alts.bypass` | 不受小号保护检查 |
| `ibeconomy.realty.unlimited` | 区域数量不限 |
| `ibeconomy.referral.late` | 超过 `claim-within-minutes` 后仍可 `/referral` |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | 所有命令免费 · 单个命令免费 |

---

<a id="where-placeholders"></a>
## 57. 占位符和标签：写在哪里

占位符是像 `%ibeco_balance_short%` 这样的词，游戏会把它显示为数字或文字。需要安装 PlaceholderAPI；插件会自动添加自己的占位符。

| 显示位置 | 写在哪里 | 之后 |
|---|---|---|
| TAB 和头顶的名称 | `plugins/TAB/groups.yml`: `tabprefix`, `tagprefix`, `tabsuffix`, `tagsuffix` | `/tab reload` |
| 右侧计分板 | `plugins/TAB/config.yml`: `scoreboard` | `/tab reload` |
| 玩家列表上方和下方的文字 | `plugins/TAB/config.yml`: `header-footer` | `/tab reload` |
| CMI 聊天 | `plugins/CMI/Settings/Chat.yml`: `GeneralFormat`, `GroupFormat` | `/cmi reload` |
| 您自己的全息图 | `/ibholo create info1 custom`<br>`/ibholo text info1 add &7Online: &a%ibeco_online%` | — |
| 您自己的菜单 | `plugins/IBEconomy/menus/*.yml`: `title`, `name`, `lore` | `/ibmenus reload` |

**游戏内检查：** 该命令显示玩家看到的内容。如果看到占位符本身，说明写错了、缺少 PlaceholderAPI，或该功能在 `config.yml` 中已关闭。

```
/papi parse me %ibeco_balance_short%
```

所有占位符的完整写法和示例见[列表](#all-placeholders)。

<a id="name-tags"></a>
### 用于名称

| | | |
|---|---|---|
| `%ibeco_clan_tag_%` | [WOLF] | 带颜色的公会标签，后面有空格 |
| `%ibeco_clan_tag%` | [WOLF] | 同上，但没有空格 |
| `%ibeco_clan_tag_plain%` | WOLF | 无颜色的标签 |
| `%ibeco_title%` |  | 玩家选择的成就称号 |

全部 29 种公会标签样式及代码见[此处](#clan-tags)，TAB 和聊天的分步说明见[此处](#clan-tab-chat)。

**示例。** TAB 中的组、公会、名称和称号：

```yaml
_DEFAULT_:
  tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tabsuffix: " %ibeco_title%"
```

<a id="hologram-tags"></a>
### 全息图标签

仅在全息图中有效：`/ibholo text` 和 `holograms/holograms-templates.yml`。

| | |
|---|---|
| `{line}` | 分隔线 |
| `{map}` | 全息图所属地图 |
| `{player}` | 玩家名称，用于个人全息图 |
| `{online}` | 在线玩家数 |
| `{balances}` | 玩家在每张地图的钱，用于个人全息图 |
| `{rows:top}` · `{rows:week}` · `{rows:day}` | 最富有者；本周、今天赚得最多者 |
| `{clans:level:10}` · `{clans:money:10}` · `{clans:kills:10}` · `{clans:wins:10}` | 十个最佳公会 |
| `{clans:fame:3}` · `{clanwars:5}` | 公会名人堂；进行中的战争 |
| `{stats:kills-week:10}` · `{stats:online-day:10}` | 击杀和在线时长榜 |
| `{bounties:5}` · `{orders:5}` · `{market:5}` | 最高悬赏、最佳收购单、市场价格 |
| `{treasury}` · `{total}` · `{richest}` · `{earned-today}` | 国库、全部金钱、最富有者、今日收入 |
| `{prizes:week}` · `{rates}` | 本周奖品；汇率 |
| `{countdown}` | 距活动的剩余时间 |
| `{bar:40}` · `{bar:3/10}` | 进度条 |
| `{if:%ibeco_daily_ready%?Yes\|No}` | 显示其中一段文字 |
| `{t:ht-top-title}` | 语言文件中的文字 |
| `{anim:shimmer,#FFD36E,#FFFFFF,bold:TEXT}` | 光泽掠过文字 |
| `{anim:gradient,#34D399,#60A5FA:TEXT}` | 两种流动的颜色 |
| `{anim:wave,#C084FC,#F0ABFC:TEXT}` | 波浪 |
| `{anim:rainbow:TEXT}` | 彩虹 |
| `{anim:pulse,#8B0000,#FF3B3B:TEXT}` | 脉动 |
| `{anim:blink,&a:TEXT}` | 闪烁 |
| `{anim:type:TEXT}` | 打字机 |
| `{anim:scroll:TEXT}` | 滚动文字 |
| `&a` · `&l` · `&#FF8800` | 颜色、粗体、用代码指定任意颜色 |

```
/ibholo create sign1 custom
/ibholo text sign1 title {anim:shimmer,#FFD36E,#FFFFFF,bold:SURVIVAL}
/ibholo text sign1 add {line}\n&7Online: &a%ibeco_online_survival%
```

<a id="command-words"></a>
### 奖品和商品中的命令：可以使用哪些词

奖品、商品、任务、礼包、投票和兑换码都可以执行**控制台命令**。写的时候不加 `/`（加了也能用）。`%…%` 中的词会被替换成真实数值：

| 词 | 变成什么 | 在哪里有效 |
|---|---|---|
| `%player%` | 玩家名称 | 所有地方 |
| `%uuid%` | 玩家 UUID | 所有地方 |
| `%ibeco_balance%` 及其他 | 任何[插件占位符](#all-placeholders)或 PlaceholderAPI 占位符（1.6.0） | 所有地方，玩家在线时 |
| `%map%` | 奖品所属地图 | 首领、比赛、竞技场、成就、收藏、合同、实时拍卖、名人堂 |
| `%place%` | 名次 | 排行榜奖励 |
| `%level%` · `%job%` | 等级和职业 | 职业等级命令 |
| `%streak%` | 连续天数 | `/daily` |
| `%inviter%` | 邀请该玩家的人 | 邀请 |
| `%amount%` | 支付金额 | 定期付款 |
| `%time%` | 时长 | 箱子里的等级 |
| `%goal%` | 目标名称 | 服务器目标 |

**现成命令**

```
lp user %player% parent addtemp vip 3d  # 3 天 VIP（LuckPerms）
lp user %player% parent add vip         # 永久 VIP（LuckPerms）
ibcase givekey %player% donate 1        # 箱子钥匙
ibkits give %player% starter            # 礼包
rubies give %player% 50                 # 50 红宝石
eco give %player% 1000                  # 1000 美元
ibtool give %player% drill              # 3×3 工具
stickers give %player% heroes           # 贴纸包
say %player% 击败了首领！余额：%ibeco_balance_formatted%  # 向所有人发消息，带占位符
```

> [!WARNING]
> 不要在控制台命令中使用玩家可以自己填写文字的占位符（自定义前缀、其他插件的昵称）：玩家可能借此在命令里加入多余内容。

---

<!-- 1.5.4 -->
<a id="v154"></a>
## 58. 1.5.4 新内容：商店、特权、伐木场、收购商、仓库

这里每个功能都有独立文件，`config.yml` 保持简短。每个文件中 `enabled: false` 可关闭功能。修改后输入 `/ibe reload`。文件在 1.5.4 首次启动时生成，你以前的修改不会被改动。

| 功能 | 打开方式 | `plugins/IBEconomy/` 中的文件 |
|---|---|---|
| [分类商店](#server-shop) | `/shop` | `shops/server-shops.yml` |
| [3×3 工具](#big-tools) | `/ibtool give` | `game/big-tools.yml` |
| [地图菜单](#map-menus) | `/anarchymenu` · `/survivalmenu` | `menus/anarchy.yml` · `menus/survival.yml` |
| [特权](#ranks) | `/ranks` | `game/ranks.yml` |
| [礼包窗口](#kits-window) | `/ibkit` | `game/kits.yml` |
| [贴纸](#stickers) | `/stickers` | `game/stickers.yml` |
| [矿场与伐木场](#sawmill) | `/ibmine` | `game/zones.yml` |
| [收购商](#buyer) | `/buyer` | `shops/buyer.yml` |
| [个人仓库](#personal-storage) | `/storage` | `shops/storage.yml` |
| [铁匠](#smith) | `/smith` | `shops/smith.yml` |
| [饮品](#drinks) | `/drinks` | `shops/drinks.yml` |
| [付费公告](#announce) | `/announce` | `shops/announce.yml` |
| [排行榜窗口](#tops-window) | `/tops` | `game/tops.yml` |
| [获奖屏幕](#win-screen) | — | `game/win-screen.yml` |
| [任务村民](#quest-npcs) | `/helpers` | `game/quest-npcs.yml` |
| [公会：礼包、规则、禁言](#clan-extras) | `/clan kit` | `clans/clans.yml` |
| [整包出售与交易记录](#sale-history) | `/ah sellinv` · `/ah sales` | — |
| [编辑器：商人、礼包、箱子](#editor-154) | `/ibe editor` | `game/kits.yml`, `cases/cases-templates.yml` |
| [提示中的网站](#server-site) | — | `config.yml` |

<a id="v154-maps"></a>
### 首先：填写你自己的地图

许多文件里有 `maps:` 一行。功能只在写明的地图上生效，其他地图的玩家会看到“仅在这些地图可用……”。插件不知道你的世界叫什么，请自己填写。`config.yml` 中 `world-groups` 的组代表其所有世界，包括下界和末地；世界名只代表该世界。

```yaml
maps: [anarchy]                                # 组：主世界、下界和末地
maps: [anarchy, anarchy2]                      # 两个组
maps: [anarchy2, anarchy2_nether, anarchy2_the_end]   # 不属于任何组的单独世界
maps: []                                       # 所有地图
```

世界名就是服务器上的文件夹名。管理员在错误地图打开此类菜单时，还会看到应编辑哪个文件。

<a id="server-shop"></a>
### 分类商店

`/shop` 打开玩家所在地图的商店。插件会自动把所有 Minecraft 物品分类，无需手动列出。新版本物品只在存在的版本中出现。

用鼠标更简单（1.6.0）：`/ibe editor` → 第 2 页 → «地图商店»。选择某张地图的商店：分类就在玩家看到的位置。点击打开商品：点商品即可修改价格、货币、数量和附魔。右键分类可改名称、图标和倍率。要添加商品，点击自己背包里的物品。所有修改都能撤销。

贴纸、礼包、加成和出售这几个分类是按钮：左键打开里面的内容（贴纸包、礼包、价格），右键打开按钮本身：名称、图标、开关。

1. 打开 `shops/server-shops.yml`，找到商店，在 `maps:` 中填写你的地图。
2. 购买价自动计算：`shops/prices.yml` 的价格 × `markup`。`markup: 5` 表示买入价是卖出价的五倍。
3. 想单独定价？写在该分类的 `prices` 中，可用金币或红宝石。`0` 表示不出售。
4. 输入 `/ibe reload` 和 `/shop`。

```yaml
# plugins/IBEconomy/shops/server-shops.yml
shops:
  survival:
    maps: [survival]        # 你的地图
    markup: 5               # 买入价为卖出价 5 倍
    categories:
      ores:
        slot: 5
        icon: DIAMOND
        name: "&bOres"
        auto: ores          # 插件自动收集矿石和锭
        prices:
          DIAMOND: 400                             # 单独定价
          ELYTRA: {buy: 500, currency: rubies}     # 用红宝石
          TNT: 0                                   # 不出售
```

窗口中左键购买，右键出售一个，Shift + 右键全部出售。附魔武器和盔甲、书、药水、刷怪笼和 3×3 工具写在 `items` 中，文件里各有现成示例。买来的刷怪笼会记住生物，可用精准采集镐取回。

**价格 `0` 与 `remove`。** 价格为 `0` 时不能购买该物品，但仍可在此出售；红字提示“此处不出售，仅向您收购”。若要将其完全移出类别，请写 `remove: [ELYTRA]`。因此生存地图的鞘翅只在装备页：普通的用金币，附魔的用红宝石。

`guard: 1.4` 防止“低买高卖”：购买价永远不会低于服务器此刻（含加成和活动）的收购价。

<p align="center"><a href="images/gallery/1.5.4-shop.png"><img src="images/gallery/1.5.4-shop.png" alt="分类商店：生存、无政府、方块、价格、刷怪笼" width="800"></a><br><sub>分类商店：生存、无政府、方块、价格、刷怪笼</sub></p>

<p align="center"><a href="images/gallery/1.5.4-shop-sections.png"><img src="images/gallery/1.5.4-shop-sections.png" alt="装备：护甲、武器、工具、战斗、药水、附魔书" width="800"></a><br><sub>装备：护甲、武器、工具、战斗、药水、附魔书</sub></p>

<a id="big-tools"></a>
### 3×3 工具

一次破坏 3×3×3 立方体（27 个方块：高 3、宽 3、深 3）的镐或铲。在无政府商店出售，也可自己发放：

```
/ibtool give Steve drill
```

领地是安全的：27 个方块都以玩家名义正常破坏，因此 WorldGuard、保护方块和其他插件会逐个判定。箱子、刷怪笼、告示牌和公会之心永不破坏。在矿场和伐木场只破坏一个方块，按 Shift 也是。职业只按一个方块付钱。生效地图见 `game/big-tools.yml` 的 `maps` 和 `disabled-maps`。

<p align="center"><a href="images/gallery/1.5.4-big-tools.png"><img src="images/gallery/1.5.4-big-tools.png" alt="3×3 工具" width="800"></a><br><sub>3×3 工具</sub></p>

<a id="multi-tools"></a>
#### 多功能工具（1.6.2）

镐、锹、斧、锄合为一件：**Shift + 右键** 切换成下一种，附魔和耐久保留。效率 X、耐久 V、时运 III。共两种：普通款和 3×3 款。商店里图标每秒变换。

<p align="center"><a href="images/gallery/1.6.2-multi-tool.png"><img src="images/gallery/1.6.2-multi-tool.png" alt="3×3 多功能工具：四种工具合一" width="640"></a><br><sub>3×3 多功能工具：四种工具合一</sub></p>

```
/ibtool give Steve multi
/ibtool give Steve multi-3x3
```

在无政府商店出售：装备的工具页，以及 3×3 工具。价格在 `shops/server-shops.yml`，附魔和工具列表（`modes`）在 `game/big-tools.yml`。更新时自动添加；您改过的商店行保持不变。

<a id="special-goods"></a>
### 符文、图腾和特殊商品（1.6.2）

无政府商店的装备在武器之后新增两个标签，护甲页新增四面不可破坏的盾牌。

<p align="center"><a href="images/gallery/1.6.2-shop-gear.png"><img src="images/gallery/1.6.2-shop-gear.png" alt="无政府商店的装备：盾牌、符文与图腾、特殊商品" width="800"></a><br><sub>无政府商店的装备：盾牌、符文与图腾、特殊商品</sub></p>

**符文、图腾和盾牌** 放在副手时生效；效果会以玩家游戏的语言写在物品上。图腾仍可救命一次，随后消失。

| 名称 | 效果 | 红宝石 |
|---|---|---|
| 力量符文 | +30% 伤害, −30% 速度 | 139 |
| 抗性符文 | +1 击退抗性, +10% 速度, +10% 伤害, −4 生命 | 179 |
| 速度符文 | +6 生命, +20% 速度, +20% 攻击速度, −15% 伤害 | 79 |
| 吸收符文 | −50% 生命, +20% 速度, +50% 伤害 | 479 |
| 天空符文 | +4 生命, +120% 攻击速度 | 479 |
| 补充符文 | +20 生命, +20% 伤害 | 479 |
| 幸运符文 | +1 幸运, +2 生命 | 199 |
| 图腾 - 强健 I | +4 生命 | 49 |
| 图腾 - 强健 II | +20 生命 | 119 |
| 图腾 - 力量 | +4 伤害, −4 生命 | 79 |
| 图腾 - 强化 | +10% 速度, +4 护甲, +4 护甲韧性 | 99 |
| 图腾 - 速度 | +6 生命, +20% 速度, +20% 攻击速度, −15% 伤害 | 99 |
| 图腾 - 巨力 | +30% 伤害, −30% 速度 | 119 |
| 图腾 - 平衡 | +4 生命, +8% 速度, +8% 伤害 | 119 |
| 不可破坏的盾牌 | — | 79 |
| 不可破坏的盾牌 - 强健 | +10 生命 | 179 |
| 不可破坏的盾牌 - 力量 | +20% 伤害 | 239 |
| 不可破坏的盾牌 - 猎人 | +10% 速度, +10% 攻击速度, −2 护甲 | 199 |

**特殊**：不可破坏的下界合金护甲和鞘翅、流浪者护甲、可破坏 3×3×3 的神圣工具、刷怪之剑、钻工碎片（放副手挖掘快一倍）、弓、弩、三叉戟、矛（仅限有矛的版本）以及自燃 TNT。强力 TNT 有 10% 几率炸毁黑曜石。领地是安全的：禁止 TNT 的地方无法放置也不会爆炸。

```
/ibtool give Steve god-pickaxe
```

**自定义带属性的物品** 写在 `shops/server-shops.yml`：生效位置（`offhand`、`hand`、`head`、`chest`、`legs`、`feet`）、属性和数值。

```yaml
# plugins/IBEconomy/shops/server-shops.yml
my-rune: {item: AMETHYST_SHARD, item-name: "&eMy rune", attributes: ["offhand attack_damage +10%", "offhand max_health +4"], shine: true, max-stack: 1, price: 100, currency: rubies}
```

<a id="power-blocks"></a>
### 强化方块（1.6.2）

在无政府商店的“强化方块”分类出售。放下后像普通方块一样使用；用镐挖掉会带着相同属性掉落。爆炸会把它连同里面的东西完整炸出。

<p align="center"><a href="images/gallery/1.6.2-power-blocks.png"><img src="images/gallery/1.6.2-power-blocks.png" alt="强化方块：商店中的分类、区块加载器与超级熔炉" width="800"></a><br><sub>强化方块：商店中的分类、区块加载器与超级熔炉</sub></p>

| 方块 | 作用 | 红宝石 |
|---|---|---|
| 高效熔炉 | 比普通熔炉快 3 倍！ | 12 |
| 幸运熔炉 | 产出是放入的 2 倍（32 矿石 = 64 锭） | 29 |
| 省燃料熔炉 | 燃料比普通熔炉耐用 3 倍 | 9 |
| 组合熔炉 | 集 2 种熔炉于一身：高效 + 幸运 | 39 |
| 超级熔炉 | 集全部 3 种熔炉于一身：高效 + 幸运 + 省燃料 | 44 |
| 高效酿造台 | 比普通酿造台快 3 倍！ | 13 |
| 省燃料酿造台 | 燃料消耗仅为普通的 1/3 | 11 |
| 组合酿造台 | 集全部 2 种酿造台于一身：高效 + 省燃料 | 19 |
| 永固铁砧 | 此铁砧使用时永不损坏 | 9 |
| 区块加载器 | 即使您不在附近也保持区块加载！每 %hours% 小时点击一次 | 1299 |

**区块加载器** 保持周围 4 个区块加载（共 81 个），重启后依然有效：附近没人时漏斗、熔炉和红石照常工作。每 24 小时右键一次；结束前一小时主人会收到消息。每位玩家最多 2 个，全服同时工作 20 个：加载器太多会拖慢服务器。植物生长和生物生成只在玩家附近发生，这是 Minecraft 的机制。

自行发放：

```
/ibtool give Steve super-furnace
/ibtool give Steve chunk-loader
```

速度、幸运、燃料、半径和上限：`/ibe editor` → 第 2 页 → “强化方块”，或 `game/power-blocks.yml`。幸运不会翻倍湿海绵（`no-luck`），否则可以无限复制。

<a id="map-menus"></a>
### 地图菜单

两个现成菜单：无政府和生存。各自只在自己的地图打开，其他地图用命令、手中物品、按钮或全息图都无法打开。

你的地图名称不同（例如 `anarchy2` 及其末地）？写进菜单文件的 `maps:`。没有专属菜单的地图上，手中物品仍打开主菜单。

```yaml
# plugins/IBEconomy/menus/anarchy.yml
maps: [anarchy]
hand-item: true
command: [anarchymenu, amenu]
```

**玩家如何进入地图。** 大厅菜单 → ANARCHY → 选择服务器 → “无政府 1” → 无政府大厅，那里已可使用无政府菜单。SURVIVAL 相同，但直接进入地图。选择窗口中的“返回”回到大厅菜单。窗口文件为 `menus/anarchy-servers.yml` 和 `menus/survival-servers.yml`：按钮默认前往第一个存在的世界：`anarchy_hub`、`anarchy`、`anarchy1`；生存为 `survival`、`survival1`。

```yaml
# plugins/IBEconomy/menus/anarchy-servers.yml
  anarchy1:
    slot: 13
    name: "&c&l{t:srv-anarchy} 1"
    actions:
      any: ["[close]", "[action] world:anarchy_hub|anarchy|anarchy1"]
```

**第二个服务器。** 同一文件中有被 `#` 隐藏的现成按钮 `anarchy2`。去掉 `#`，填写世界和格子：两个按钮用 12 和 14，三个用 11、13、15。别忘了把新地图加入 `menus/anarchy.yml` 的 `maps:`。

**RTP 按钮**在大厅也可用：`[action] rtp:anarchy_hub>anarchy` 把玩家从 `anarchy_hub` 送到 `anarchy` 的随机位置；在地图本身则是普通 `/rtp`。其他名称同理：`大厅>地图`，多对用逗号分隔。需要带 `/rtp` 的插件：BetterRTP 和 CMI 直接到达，其他插件先到地图再执行 `/rtp`。若 BetterRTP 对该世界有自己的 `Overrides`，则使用它。

**返回。** 任何窗口的“返回”都回到上一个窗口：无政府菜单 → 商店 → 贴纸 → 商店 → 菜单。手持物品和 `/ibm` 打开你所在地图的菜单。不需要就写 `hand-item: false`。管理按钮只有拥有 `ibeconomy.menu.admin` 权限才可见。

有些按钮执行其他插件的命令：`/rtp`、`/warp pvp`、`/warp mine`、`/warp forest`。没有这些命令？在 `[player] …` 行写上你的命令，或删除该按钮。

**大厅与出生点是两个按钮。** “大厅”始终前往服务器大厅。“出生点”执行 `/spawn`（CMI、EssentialsX）：命令从该地图去哪里，按钮就去哪里，例如从无政府地图到无政府大厅。没有 `/spawn` 时前往世界出生点。想去别处？把 `[action] spawn` 换成：

```yaml
# plugins/IBEconomy/menus/anarchy.yml → spawn
    actions:
      any: ["[close]", "[action] world:anarchy_hub 5"]   # 5 s
```

**拍卖行与充值市场。** 两个按钮都在无政府菜单中。生存地图的充值市场（玩家间用红宝石交易）默认关闭：那里一切靠自己。更新时若列表是默认的 `[hub]` 也会自动关闭；自定义列表不变，建议自行加入 `survival`。关闭的地图在拍卖行里也没有市场按钮。开关方法：在 `config.yml` 中写地图名：

```yaml
# plugins/IBEconomy/shops/donation-market.yml
donation-market:
  disabled-maps: [hub, survival]
```

**按你的服务器重命名大厅按钮。** `menus/hub.yml` 中的 VIRUS、OLD、PARTY GAMES、ANARCHY、SURVIVAL 是我们的示例。修改 `name` 和 `world:` 中的世界，删除不需要的区块，然后 `/ibmenus reload`。例如把 VIRUS 改成你的创造地图：

```yaml
# plugins/IBEconomy/menus/hub.yml
  virus:
    slot: 20
    material: GRASS_BLOCK
    name: "&a&lCREATIVE"
    actions:
      any: ["[close]", "[action] world:creative"]
```

**更新后**，插件自带的所有菜单会重置一次为新版，修改过的也一样。旧文件在 `menus/before-1.5.4/`；你自己命名的菜单保留。

<p align="center"><a href="images/gallery/1.5.4-map-menus.png"><img src="images/gallery/1.5.4-map-menus.png" alt="在编辑器中装饰过的大厅、无政府和生存菜单。这只是示例：颜色、边框和按钮由你决定" width="800"></a><br><sub>在编辑器中装饰过的大厅、无政府和生存菜单。这只是示例：颜色、边框和按钮由你决定</sub></p>

<a id="ranks"></a>
### 特权

> [!TIP]
> **用鼠标更简单（1.5.7）：** `/ibe editor` → “任务、职业、奖励” → 特权。[逐步说明](#editor-rewards)。

`/ranks` 显示十种现成特权：VIP、VIP+、Premium、Deluxe、Legend、Ultra、Warden、Dragon、Thunder、ABSOLUTE。玩家可看到内容与价格并直接购买，已拥有的显示为绿色。

特权就是 LuckPerms 的一个组，在组内即拥有特权。请先创建组（[可直接粘贴的全部命令](#tab-cmi-lp)）。之后在菜单购买会自动把玩家加入该组 30 天。手动方式：

```
/lp creategroup vip
/lp group vip setweight 30
/lp user Steve parent addtemp vip 30d
/lp user Steve parent add vip
/lp user Steve parent remove vip
```

更多领地与拍品、更低拍卖税、在线工资、多份职业和铁匠折扣都读取自 `game/ranks.yml`，无需权限。每个特权包含前一个。插件自带特性由 `flags` 行开启：

| `flags` | 作用 |
|---|---|
| `own-prefix` | 昵称前的自定义前缀：`/ranks prefix &6King`。俄语和英语脏话无法通过，用相似字符也不行 |
| `trail` | 粒子尾迹，在 `/ranks my` 选择 |
| `lightning` | 进服时的无害闪电 |
| `join-text` | 自定义进服消息 |
| `instant-home` | `/phome` 立即传送；战斗后需等 15 秒 |
| `free-stickers` | 所有贴纸免费 |
| `kits-no-wait` | 礼包每小时一次，而非两天一次 |
| `auto-sell` | 战利品[自动出售](#buyer) |

**各特权拥有的特效。** legend — `auto-sell`，warden — `instant-home`，dragon — `trail`，thunder — `lightning`、`join-text`、`free-stickers`，absolute — `own-prefix`、`kits-no-wait`。高级特权包含低级的全部特效。没有特权的玩家在 `/ranks my` 中看到灰色按钮及所需特权。30 天到期后特效停止，但文字、前缀和轨迹会保留。闪电默认开启，可在 `/ranks my` 关闭。

**玩家在哪里使用：**

- `/buyer auto` — `auto-sell`. 购买后默认关闭：玩家打开并选择类别
- `/phome` — `instant-home`
- `/ranks my` — `trail`, `lightning`, `join-text`, `own-prefix`
- `/stickers` — `free-stickers`

这些命令也写在 `/ranks` 中每个特权的说明里。

**把特效移到其他特权。** 写入目标特权的 `flags` 行，并从原特权删除。例如粒子轨迹从 Premium 开始：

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

可单独给予某个特性：`/lp user Steve permission set ibeconomy.rank.trail true`。只想在网站出售特权，请设 `price: 0`。

> [!WARNING]
> 即使最贵的特权也绝不要给玩家 `/give`、`/eco give`、创造模式、`/more`、`/enchant`、`/fix`、WorldEdit 或 `*` 权限：这等于印钱，会毁掉经济。

<p align="center"><a href="images/gallery/1.5.4-privileges.png"><img src="images/gallery/1.5.4-privileges.png" alt="特权：各自的内容与价格" width="800"></a><br><sub>特权：各自的内容与价格</sub></p>

<a id="kits-window"></a>
### 礼包窗口

`/ibkit` 打开所有礼包窗口：绿色可领取，时钟需等待，红色需要特权。“探索者”人人可领，两天一次；其余由特权提供（`game/kits.yml` 的 `rank:`）。`instant-price` 可免等待购买。礼包的 `maps:` 决定在哪里领取：填写你的地图。

<p align="center"><a href="images/gallery/1.5.4-kits.png"><img src="images/gallery/1.5.4-kits.png" alt="礼包窗口" width="800"></a><br><sub>礼包窗口</sub></p>

<a id="stickers"></a>
### 贴纸

贴纸是昵称后的一个词：“Steve 巨龙”。购买一次贴纸包后可随意佩戴其中任意贴纸，颜色代表稀有度。要在聊天和 TAB 中显示，请[插入占位符](#tab-cmi-lp)。赠送贴纸包：

```
/stickers give Steve heroes
/stickers give Steve all
```

**用鼠标制作自己的贴纸（1.6.0）。** `/ibe editor` → 第 2 页 → “贴纸”。

1. “新贴纸包” → 写名字。这是你自己的分类，有自己的颜色、图标、价格和货币。
2. 打开贴纸包 → “此包的贴纸” → “添加贴纸” → 写一个词 → 从 16 种颜色中选择或自定义。
3. 点击自己的贴纸可修改文字和颜色，Shift+右键删除。自己的贴纸也可以放进现成的贴纸包。

插件自带的贴纸包和贴纸不能删除，但贴纸包可以关闭。空的贴纸包玩家看不到。你的贴纸对所有人都按你写的文字显示，不翻译。

<p align="center"><a href="images/gallery/1.5.4-perks-stickers.png"><img src="images/gallery/1.5.4-perks-stickers.png" alt="我的特效、贴纸及其聊天效果" width="800"></a><br><sub>我的特效、贴纸及其聊天效果</sub></p>

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#stickers)。

<a id="sawmill"></a>
### 矿场与伐木场

**用现成配方建矿场**

1. `/ibmine wand` 给你[插件的金斧](#golden-axe)（普通斧头不行）。左键第一个角，右键第二个角。
2. `/ibmine create mine1 rich` 用配方填充。每 15 分钟自动刷新，并把里面的玩家传到顶部。
3. 每 250 个方块有奖金，等级越高越多。自定义配方写在 `game/zones.yml` 的 `mine-presets`。

```
/ibmine wand
/ibmine create mine1 rich
```

| 配方 | 内容 |
|---|---|
| `starter` | 新手：石头、煤、铜、铁、少量青金石 |
| `rich` | 深板岩、矿石及稀有金块、绿宝石块、钻石块 |
| `nether` | 下界岩、石英、金、稀有远古残骸 |
| `gems` | 紫水晶、青金石、红石、钻石、绿宝石：适合特权玩家 |

**伐木场**

1. 种下树木：普通、大型或自建。树叶只是装饰。
2. 用同一把金斧选区，在最高树叶上方留出空间。
3. `/ibmine create forest1 forest`：插件会自动找到树并告知数量。改动树木后用 `/ibmine trees forest1`。

```
/ibmine create forest1 forest
/ibmine trees forest1
/ibmine delete forest1
/ibtrader create buyer1 resource-buyer
```

五下斧头砍倒一棵树，立刻重新长出。只有玩家自己看到倒下，世界不变，即使崩服也不会丢失。不掉原木，直接给钱；每 12 棵有奖金。没有冷却；需要的话在 `game/zones.yml` 设置 `forest.tree-rest-seconds`（例如 20）。里面其他方块无法破坏，管理员在创造模式修改。

**区域内侧边栏**

`board.mode: own`（默认）由本插件绘制。玩家在区域内时 TAB 会隐藏自己的侧边栏，离开后恢复，无需设置。

`board.mode: placeholders` 由 TAB 绘制。把此侧边栏放在普通侧边栏之上，TAB 显示第一个符合条件的；矿场同理用 `=mine`：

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

<p align="center"><a href="images/gallery/1.5.4-mine-sawmill.png"><img src="images/gallery/1.5.4-mine-sawmill.png" alt="矿场与伐木场：计分板、砍树、报酬" width="800"></a><br><sub>矿场与伐木场：计分板、砍树、报酬</sub></p>

<a id="buyer"></a>
### 收购商

`/buyer` 打开收购商。“放入物品”像箱子一样：把物品放到任意格，绿色按钮显示总额和不收数量，点击即得钱。未售物品会退回：关闭窗口、死亡、离开或关服时。

价格和每日上限与 `/sell` 相同：`shops/prices.yml` 和 `shops/sell.yml` 的 `sell.daily-limit`。左键分类看价格表，右键提高价格：每级 +3 %，最多 10 级，每张地图独立。

`upgrades.owner: clan` 让升级由全公会共享。不要把百分比设太高：商店售价是收购价的五倍，加成还会叠加。

自动出售每 15 秒卖掉背包中所选分类的战利品，不动快捷栏、有名称或附魔的物品。需要 `auto-sell` 特性，且仅在 `auto-sell.maps` 的地图生效（默认生存）。

**玩家如何开启自动出售。** `/buyer` → “自动出售”（或直接 `/buyer auto`）→ 点击类别。每个类别单独开关：开启矿石后矿石会自动出售，木材和渔获留在背包。已开启的会发光，再次点击关闭。每位玩家的选择独立并会保存。

建筑方块和“其他”不会自动出售，以免误卖建材。达到每日上限后，自动出售会等到第二天。**在 `shops/buyer.yml` 中设置：**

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

**矿场或伐木场旁的村民。** 站到位置并输入第一条命令。点击村民会立即打开出售窗口：拖入物品，价格实时重算。绿色按钮出售窗口内的物品，绿宝石按钮“出售背包全部物品”会出售所有有价格的物品，即使什么都没放。附魔或自定义名称的物品不会动。

想让村民像 `/buyer` 一样打开带分类和等级的完整菜单？用第二条命令。恢复窗口用第三条。

```
/ibtrader create buyer1 resource-buyer
/ibtrader set buyer1 action buyer
/ibtrader set buyer1 action buyer:put
```

<p align="center"><a href="images/gallery/1.5.4-buyer.png"><img src="images/gallery/1.5.4-buyer.png" alt="收购商：类别、升级、出售窗口" width="800"></a><br><sub>收购商：类别、升级、出售窗口</sub></p>

<p align="center"><a href="images/gallery/1.5.4-villagers.png"><img src="images/gallery/1.5.4-villagers.png" alt="现成村民：收购商、酒保、工头、仓库管理员" width="800"></a><br><sub>现成村民：收购商、酒保、工头、仓库管理员</sub></p>

<a id="personal-storage"></a>
### 个人仓库

`/storage` 是随身个人箱：每页 45 格，每张地图独立。更多页可在窗口中购买。物品存于插件数据库，死亡不丢。价格在 `pages`：

```yaml
# plugins/IBEconomy/shops/storage.yml
pages:
  - {price: 0}                        # 第一页免费
  - {price: 5000}                     # 第二页用金币
  - {price: 120, currency: rubies}    # 第三页用红宝石
```

切勿删除玩家已购买页的那一行：恢复前他们看不到物品（物品仍在）。`gift-pages` 给特权赠送页数。`clear-on-wipe: true` 会在地图重置时清空该图仓库。

**哪里不可用。** `disabled-maps: [hub, lobby, spawn, anarchy]`：默认大厅和无政府地图没有仓库——那里的战利品应在突袭中冒险，而不是藏到安全处。想在无政府启用，请删除 `anarchy` 并执行 `/ibe reload`。

> [!TIP]
> **建议禁止存放潜影盒。** 默认可以存放任何物品，包括装满的潜影盒。每页 45 格，但用潜影盒可装 45 × 27 = 1215 组，玩家几乎不需要购买新页。打开 `plugins/IBEconomy/shops/storage.yml`，在接近末尾处找到 `blocked: []` 并**替换**它（不要再添加一行）：
>
> ```yaml
> blocked: ["*SHULKER_BOX"]
> ```
>
> 然后执行 `/ibe reload`。已存放的潜影盒不会消失：可以取出，但不能再放回。`*` 表示任意字母，因此涵盖所有颜色；其他物品用逗号加入同一列表，例如 `"SPAWNER"`。如果服务器会清档，请在同一文件中设置 `clear-on-wipe: true`，否则仓库物品会带入新赛季。

<a id="smith"></a>
### 铁匠

`/smith` 修理手中物品或全部并附魔：点击升一级，Shift + 点击升满。修理价取决于材料与磨损，附魔价取决于等级。价格在 `shops/smith.yml`；`0` 表示不出售。特权折扣为 `game/ranks.yml` 的 `smith-discount`。

自 1.5.5 起，无政府与生存菜单中有铁匠按钮。也可放置村民：`/ibtrader create smith1 enchanter-smith`。不要与模板 `blacksmith` 混淆：那只是出售工具和护甲的普通商人。

<p align="center"><img src="images/gallery/1.5.5-smith.png" alt="铁匠：修理一件、修理全部、附魔" width="480"><br><sub>铁匠：修理一件、修理全部、附魔</sub></p>

<a id="drinks"></a>
### 饮品

`/drinks`：付款立即获得效果，不给物品，因此无法复制或转卖。重复饮用会叠加时间，最多三份。自定义饮品：在 `shops/drinks.yml` 复制一块，格式 `"效果;等级;秒数"`。电子烟也在文件里但默认关闭（`vapes: enabled: false`），服务器有儿童时请保持关闭。

电子烟（1.6.0）：在 `/ibe editor` → 第 2 页 → «饮品» → 电子烟 中开启 «出售电子烟»，生存的 `/shop` 就会出现 «电子烟» 分类，共五种：薄荷（速度）、芒果（跳跃、夜视）、浆果（急迫）、冰爽（抗火、水下呼吸）、樱桃（生命恢复、抗性）。右键吸一口，每支 20 口（`puffs`）。效果、名称和口数在那里修改，价格在 `/ibe editor` → 第 2 页 → «地图商店»。`in-drinks: true` 会让它们也出现在 `/drinks`。

> [!IMPORTANT]
> **电子烟默认关闭。** 仅适合成年玩家的服务器（18+）。如果您的服务器有儿童玩家，请不要开启。

<p align="center"><a href="images/gallery/1.6.0-vapes.png"><img src="images/gallery/1.6.0-vapes.png" alt="电子烟：生存商店中的类别、开关和 /drinks 菜单。初始关闭" width="700"></a><br><sub>电子烟：生存商店中的类别、开关和 /drinks 菜单。初始关闭</sub></p>

<a id="announce"></a>
### 付费公告

玩家输入文本、预览效果后点击“发送”，此时才扣费。脏话、链接和服务器地址无法通过。每人 10 分钟一次，任意两条至少相隔一分钟。价格、样式和限制在 `shops/announce.yml`。

```
/announce Selling diamonds, /ah
```

<a id="tops-window"></a>
### 排行榜窗口

财富、收入、击杀、游戏时长和公会集中在一个窗口。时钟切换时段（今日、本周、重置以来、全部），地图按钮切换地图，底部是自己的名次和与上一名的差距。直接打开：`/tops kills week`。`skip-maps` 隐藏大厅。

<a id="win-screen"></a>
### 获奖屏幕

屏幕中央以玩家语言显示大字：箱子奖品、赌场、彩票、大额出售、每日奖励、成就、榜单名次。每处可单独设置：起始金额、文本、颜色、声音、秒数以及是否也发到聊天。

```yaml
# plugins/IBEconomy/game/win-screen.yml
places:
  casino:
    enabled: true
    min-amount: 1000          # 仅 1000 起
    title: "&a&lYOU WON"      # 自定义文字和颜色
    subtitle: "&e+%prize%"
    chat: false               # 不再发聊天消息
```

<a id="quest-npcs"></a>
### 任务村民

矿工、护林员、农妇、渔夫和猎人每天索要物品、付钱并逐渐信任玩家。信任共五级：报酬增加、开放更贵的委托、每级送礼物。站到位置上放置他们：

```
/ibtrader create ivan quest-miner
/ibtrader create efim quest-forester
/ibtrader create marfa quest-farmer
/ibtrader create nazar quest-fisher
/ibtrader create zahar quest-hunter
```

没有村民也可用：`/helpers`、`/helpers miner`、动作 `helper:miner`。报酬 = `/sell` 价 × `pay-factor`（1.6）；不要超过 3，否则从商店买来交付会获利。不收有名称或附魔的物品。自定义：在 `npcs` 复制一块，`/ibtrader create petr villager`，再 `/ibtrader set petr action helper:你的块`。

村民在生存与无政府地图工作，每张地图的信任独立。大厅中关闭（`disabled-maps: [hub, lobby, spawn]`），避免报酬进入大厅余额。合适位置：地图出生点或矿场旁，与收购商放在一起。

<p align="center"><a href="images/gallery/1.5.4-quest-drinks.png"><img src="images/gallery/1.5.4-quest-drinks.png" alt="任务村民、带效果的饮品与铁匠" width="800"></a><br><sub>任务村民、带效果的饮品与铁匠</sub></p>

<a id="clan-extras"></a>
### 公会：礼包、规则、禁言

- `/clan kit` — 每名成员每张地图每天一份礼包，内容由公会等级决定（`clans/clans.yml` 的 `kit`）。新成员需等 24 小时。每个等级的奖励见 `/clan` → “公会等级”；2 级前礼包按钮为灰色。
- `/clan rules <text>` — 公会规则，用 `;` 分行。新成员立即看到，`/clan rules` 再次显示，`/clan rules -` 删除。
- `/clan mute <player> [minutes]` · `/clan unmute <player>` — 该玩家无法在公会频道发言。有踢人权限者可用，成员窗口也有按钮。

<a id="sale-history"></a>
### 整包出售与交易记录

- `/ah sellinv <price>` — 背包每组物品按此价格成为独立拍品。快捷栏保留，末尾加 `all` 则一并出售。红宝石市场同样可用：`/dmarket sellinv 5`。
- `/ah sales` — 最近 45 笔交易：物品、价格、对象、地图和时间。“我的拍品”中也有按钮。

<a id="editor-154"></a>
### 编辑器：商人、礼包、箱子

`/ibe editor` → **所有商人**：你放置的所有商人及其位置。打开自己的商人，按住 Shift 点击“删除商人”，它会连同商品消失。更快的方法：看向商人，Shift+右键。内置商店在“商人商品”中，不可删除。

**礼包**名称与 `/ibkit` 相同；灰字是 `game/kits.yml` 中的名称。内置礼包可关闭，不可删除。“价格：免费”指每次冷却免费一次；“免等待价格”是提前领取的费用。

**谁能领取礼包。** “特权”按钮对应 LuckPerms 组：该组及更高组的玩家可领取，无需单独权限。“权限：-”是正常的：那是给你自建礼包的额外权限。全部礼包 — `ibeconomy.kit.all`。

**礼包作为箱子奖品。** 整个礼包，无需特权和冷却。默认箱子已加入礼包和新特权；更新会应用到所有服务器，旧文件为 `backups/old-files/cases-templates.yml.before-1.5.4`；自定义名称的箱子不变。自己添加：

```
/ibcase addprize legendary epic 10 kit hero
```

<a id="server-site"></a>
### 提示中的网站

只需填写一次网址，它就会成为所有说明的第一行灰字、矿场与伐木场侧边栏的一行，以及红宝石不足时的“充值”链接。留空则不显示。要在某个菜单隐藏：在其文件写 `site: false`。

```yaml
# plugins/IBEconomy/config.yml
server-site: "shop.example.com"
site-show:
  menus: true
  zone-board: true
```

---

<a id="tab-cmi-lp"></a>
## 59. TAB、CMI 和 LuckPerms：该写在哪里

需要安装 PlaceholderAPI。编辑前请备份文件。

**TAB：昵称前显示特权，后面显示贴纸。** `plugins/TAB/groups.yml`

```yaml
_DEFAULT_:
  tabprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  tagprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  customtabname: "%player%"
  tabsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
  tagsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
```

各部分含义：`%ibeco_prefix%` —— 玩家自定义前缀（来自 `/ranks my`），`%ibeco_clan_tag_%` —— 公会标签，`%luckperms-prefix%` —— LuckPerms 中的特权前缀，`%rel_ibeco_sticker%` —— 以观看者语言显示的贴纸。玩家没有的部分不显示，也不会多出空格。它们之间不要加空格：空格已包含在内。然后 `/tab reload`。结果：`[Max] [WOLF] [Dragon] Steve`。

**TAB 列表中的顺序**在 `plugins/TAB/config.yml` 中单独设置。未写入的组会排到最后。按从高到低写入你的组，然后 `/tab reload`：

```yaml
  sorting-types:
    - "GROUPS:owner,admin,builder,absolute,thunder,dragon,warden,ultra,legend,deluxe,premium,vipplus,vip,default"
    - "PLACEHOLDER_A_TO_Z:%player%"
```

**CMI 聊天。** `plugins/CMI/Settings/Chat.yml`

```yaml
  GeneralFormat: '%ibeco_prefix%%ibeco_clan_tag_%{prefix}{displayName}%ibeco_sticker%&7: &r{message}'
  GroupFormat:
    '1': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&f: &r{message}'
    '2': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&7: &r{message}'
    '3': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&8: &r{message}'
```

`GroupFormat` 用于拥有 `cmi.chatgroup.1`、`.2`、`.3` 权限的玩家。忘了改它，这些玩家在聊天中就没有前缀和贴纸。然后 `/cmi reload`。`%rel_…%` 在聊天中无效，仅在 TAB 有效。如果聊天由其他插件（如 LPC）绘制，请把同样的占位符写入该插件的格式，而不是 CMI。

**检查：** `/papi parse me %ibeco_prefix%` 显示你的自定义前缀，`/papi parse me %luckperms_prefix%` 显示 LuckPerms 的前缀。

**另一种方式：以每位玩家的语言显示特权名称。** TAB 中的 `%rel_ibeco_rank_prefix%` 和聊天中的 `%ibeco_rank_prefix%` 显示自定义前缀，没有时显示翻译后的特权名称（不带括号）。这时不要给这十个组设置 LuckPerms 前缀，否则特权会显示两次：`龙[Dragon]`。

**LuckPerms：十个特权，可直接粘贴到控制台。**

在控制台输入时不带斜杠。命令（`/hat`、`/fly`、家）来自 CMI；EssentialsX 的权限名不同（`essentials.hat`、`essentials.fly`），组相同。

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

**权重（`setweight`）** 决定哪个组更高。玩家属于多个组时，显示权重较大的组的前缀。没有权重的新组会排在 `/lp editor` 最底部，低于 `default`。`setprefix` 后的数字是前缀优先级，请与权重保持一致。管理团队应高于特权，例如：builder 78、admin 80、owner 99。

| 组 | vip | vipplus | premium | deluxe | legend | ultra | warden | dragon | thunder | absolute |
|---|---|---|---|---|---|---|---|---|---|---|
| 权重 | 30 | 35 | 40 | 45 | 50 | 55 | 60 | 65 | 70 | 75 |

组已经存在？只使用 `setweight` 和 `setprefix` 两行，并先删除该组的旧前缀：两个前缀会互相干扰。如果聊天中显示的是 `&#ff2d55` 字符而不是颜色，说明你的聊天不支持这种颜色，请写 `&4`。

不确定你的 CMI 版本权限名？游戏内输入 `/cmi checkperm hat`。领地、拍品、工资、职业和折扣无需命令：插件按组从 `game/ranks.yml` 读取。

> [!WARNING]
> 只在生存允许 `/fly`，否则无政府失去意义。LuckPerms 可只对一个世界授权：`/lp group premium permission set cmi.command.fly true world=survival`。`survival` 是你的世界文件夹名，请改成自己的。

---

<a id="v154-lists"></a>
## 60. 1.5.4：全部命令、权限、占位符、动作和村民

**命令**

| | | |
|---|---|---|
| `/shop [category]` | 本地图商店 | `ibeconomy.shop.use` |
| `/ranks` · `/ranks my` · `/ranks prefix <text>` | 特权；自己的特性；自定义前缀 | `ibeconomy.ranks` |
| `/ranks removeprefix\|removejoin <player>` | 移除玩家前缀或进服消息 | `ibeconomy.ranks.admin` |
| `/ibkit` | 礼包窗口 | `ibeconomy.kit` |
| `/stickers` · `/stickers off` | 贴纸；取下 | `ibeconomy.stickers` |
| `/stickers give <player> <pack\|all>` | 赠送贴纸包 | `ibeconomy.stickers.admin` |
| `/buyer [put\|auto\|category]` | 收购商、出售窗口、自动出售 | `ibeconomy.buyer` |
| `/storage [page]` | 个人仓库 | `ibeconomy.storage` |
| `/smith` | 修理与附魔 | `ibeconomy.smith` |
| `/drinks` | 带效果的饮品 | `ibeconomy.drinks` |
| `/announce <text>` | 付费公告 | `ibeconomy.announce` |
| `/tops [kind] [period] [map]` | 排行榜窗口 | `ibeconomy.tops` |
| `/helpers [name]` | 任务村民 | `ibeconomy.helpers` |
| `/ah sellinv <price> [all]` · `/ah sales` | 整包出售；交易记录 | `ibeconomy.auction` |
| `/clan kit\|rules\|mute\|unmute` | 礼包、规则、禁言 | `ibeconomy.clan` |
| `/ibtool give <player> <tool>` | 发放 3×3 工具 | `ibeconomy.bigtools.admin` |
| `/ibmine create <name> starter\|rich\|nether\|gems\|forest` · `/ibmine trees <name>` | 现成矿场或伐木场；重新查找树木 | `ibeconomy.mine.admin` |

**其他权限**

| | |
|---|---|
| `ibeconomy.kit.all` | 无需特权即可领取全部特权礼包 |
| `ibeconomy.announce.color` | 公告中使用颜色 |
| `ibeconomy.announce.bypass` | 公告无需等待 |
| `ibeconomy.rank.<flag>` | 无特权单独给予一个特性，如 `ibeconomy.rank.trail` |

**占位符（PlaceholderAPI）**

| | |
|---|---|
| `%ibeco_rank%` · `%ibeco_rank_own%` · `%rel_ibeco_rank%` | 特权：服务器语言（聊天）、玩家语言、观看者语言（TAB） |
| `%ibeco_rank_id%` · `%ibeco_rank_stars%` | ID；星标 |
| `%ibeco_prefix%` · `%ibeco_rank_prefix%` · `%rel_ibeco_rank_prefix%` | 自定义前缀或空；有前缀显示前缀，否则显示特权 |
| `%ibeco_sticker%` · `%ibeco_sticker_own%` · `%ibeco_sticker_raw%` · `%rel_ibeco_sticker%` | 贴纸；没有则为空 |
| `%ibeco_zone%` · `%ibeco_zone_name%` | `mine`、`forest` 或空；地点名称 |
| `%ibeco_zone_level%` · `_bar` · `_percent` · `_xp` · `_need` | 等级、进度条、百分比、经验和所需 |
| `%ibeco_zone_income%` · `%ibeco_zone_today%` · `%ibeco_zone_bonus%` | 本次收入、今日收入、距奖金（2/12） |
| `%ibeco_zone_reset%` · `%ibeco_zone_left%` | 矿场：何时刷新、剩余百分比 |
| `%ibeco_zone_forest_level%` · `%ibeco_zone_mine_level%` | 玩家等级，任何地方可用 |
| `%ibeco_zone_forest_percent%` · `_count%` · `_total%` (1.5.6) | 升级进度、已砍树木和赚取金额；矿场用 `zone_mine_…`，为已挖方块。任何地方可用 |
| `%ibeco_buyer_today%` · `%ibeco_buyer_limit%` · `%ibeco_buyer_auto%` | 今日已售、上限、自动出售是否开启 |
| `%ibeco_buyer_level_<category>%` | 分类等级：ores、wood、farm、mobs、fish、blocks、other |
| `%ibeco_storage_pages%` · `%ibeco_storage_max%` | 玩家在本地图的页数；最大页数 |
| `%ibeco_npc_<name>_level%` · `_trust` · `_left` | 信任等级、点数、今日剩余委托：miner、forester、farmer、fisher、hunter |
| `%ibeco_path%` · `%ibeco_path_step%` (1.5.7) | 新手之路 |
| `%ibeco_moveitems_left%` · `%ibeco_moveitems_price%`（1.5.8） | 今天还剩几次，`∞` — 不限; 通用价格 |
| `%ibeco_arena%` · `%ibeco_arena_name%`（1.6.0） | 玩家所在竞技场的 id，不在则为空；它的名字 |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%`（1.6.0） | 他所在竞技场的人数；指定 id 竞技场的人数，哪里都能看 |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%`（1.6.0） | 这次进入：击杀、死亡、连杀、收入 |
| `%ibeco_arena_combat%`（1.6.0） | “战斗中”或“可以离开”的一行 |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%`（1.6.0） | 周榜名次、总击杀、第一名和他的击杀 |
| `%ibeco_arenakills_week%`（1.6.0） | 自己在竞技场的击杀：`day`、`week`、`wipe`、`all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%`（1.6.0） | 竞技场排行榜的名次 |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%`（1.6.0） | 决斗击杀：`day`、`week`、`wipe`、`all`；决斗榜名次 |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%`（1.6.0） | 玩家是否在战斗中（`true`/`false`）、还剩几秒、和谁 |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%`（1.6.0） | 玩家是否在决斗、对手、对手血量、赌注、时间 |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | 决斗方式和装备 |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%`（1.6.0） | 赢和输的决斗次数 |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%`（1.6.0） | 现在有什么、下一个多久后；`trader`、`contest`、`boss`、`deathchest` 也一样 |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%`（1.6.0） | 比赛：分数、名次、前三名 |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%`（1.6.0） | Boss：名字、血量、满血、您的伤害 |
| `%ibeco_boss_tier%` (1.6.2) | 首领等级 |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%`（1.6.0） | 伤害最高的人 |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%`（1.6.0） | 快递：离收件人多少米、时间、今天还剩几个包裹 |
| `%ibeco_jobs_count%` · `%ibeco_jobs_max%` · `%ibeco_jobs_level%` · `%ibeco_jobs_workers%` · `%ibeco_job_<job>_workers%` | 玩家职业数、允许数、等级总和、服务器从业人数 |
| `%ibeco_site%` | `server-site` 中的网址 |

**按钮、全息图和村民的动作**

菜单文件中：`[action] buyer`。全息按钮和任意全息图点击：

```
store · store:<category> · ranks · rankperks · kits · stickers · buyer · buyer:put · buyer:auto
storage · smith · drinks · tops · tops:kills:week · helper · helper:miner
rtp:anarchy_hub>anarchy · world:anarchy_hub|anarchy
```

```
/ibholo create shop1 button store
/ibholo set mytop click tops:kills:week
```

**现成村民**

```
/ibtrader create a1 resource-buyer
/ibtrader create a2 storekeeper
/ibtrader create a3 enchanter-smith
/ibtrader create a4 bartender
/ibtrader create a5 job-builder        (job-terraformer, job-weaponsmith, job-enchanter)
/ibtrader create a6 quest-miner        (quest-forester, quest-farmer, quest-fisher, quest-hunter)
```

<a id="newbie-path"></a>
## 61. 新手之路: `/path`（1.5.7）

新玩家进来，不知道做什么。插件会带着他：聊天栏出现步骤、提示和按钮 **[打开]**。完成就有奖励和下一步，最后还有大奖。

<p align="center"><a href="images/gallery/1.5.7-path.png"><img src="images/gallery/1.5.7-path.png" alt="/path：新手之路窗口" width="480"></a><br><sub>/path：新手之路窗口</sub></p>

**谁能看到。** 只有第一次进服的人，而且只有一次。老玩家什么都看不到，清档后也一样。不用给每个人单独开启：新人进来，新手之路就自动开始。

| 服务器 | 一开始 |
|---|---|
| 第一次安装就是 1.5.7 | 开启 |
| 从旧版本更新 | 关闭：先看看步骤，再自己开启 |

**开启并试用**

1. `/ibe editor` → “任务、职业、奖励” → “新手之路” → “新手之路”。
2. “自己试试” 或命令 `/path start`：你变成新手，用他的眼睛看一遍。结束用 `/path stop`。
3. 给老玩家：`/path start <玩家>`。

**在哪里有效。** 无政府和生存的步骤不同，每张地图单独记录进度。大厅没有步骤：那里会告诉新手去哪些地图，并给出按钮。

**无政府**

| | 步骤 | 提示 | 奖励 |
|---|---|---|---|
| 1 | 打开菜单 | 那里什么都有：钱、商店、职业、领地。手持第 9 格的时钟右键，或点下面的按钮。 | 100 |
| 2 | 领取一个礼包 | 免费的盔甲、工具和食物。免费礼包在窗口里有标注。 | 100 |
| 3 | 挖矿石：15 | 每块矿石都会立刻给钱。去找矿场或往下挖。 | 200 |
| 4 | 通过出售赚到：300 | 手持物品输入 /sell，或把战利品放进出售窗口。 | 200 |
| 5 | 放置第一个领地 | 买一个领地方块，放在你要建家的地方。只要方块还在，别人就无法破坏里面的东西。 | 200 + 箱子钥匙 |
| 6 | 开一个箱子 | 放置领地时你得到了一把钥匙。用掉它：什么都可能开出来！ | 150 |
| 7 | 击杀怪物：15 | 每只敌对怪物都给钱。最容易的是晚上穿着礼包里的盔甲去打。 | 250 |
| 8 | 加入氏族或创建自己的 | 一起更轻松：共同的基地、仓库和战争。氏族列表在窗口里。 | 300 |
| 9 | 在拍卖行上架一件物品 | 手持物品输入 /ah sell 和价格。玩家给的比商店多！ | 250 |
| | **大奖** | | **2500 + 箱子钥匙** |

**生存**

| | 步骤 | 提示 | 奖励 |
|---|---|---|---|
| 1 | 打开菜单 | 那里什么都有：钱、商店、职业、领地。手持第 9 格的时钟右键，或点下面的按钮。 | 100 |
| 2 | 找一份职业 | 矿工靠矿石、农夫靠收成、猎人靠怪物赚钱。等级越高，报酬越多。 | 200 |
| 3 | 在锯木场砍树：5 | 用斧头砍几下树干，树倒下你就拿到钱。树会重新长出来。 | 200 |
| 4 | 通过出售赚到：500 | 手持物品输入 /sell，或把战利品放进出售窗口。 | 200 |
| 5 | 在商店买点东西 | 方块、食物、工具，按类别摆放。点击物品选择数量。 | 150 |
| 6 | 放置第一个领地 | 买一个领地方块，放在你要建家的地方。永久有效：里面的东西没人能破坏或拿走。 | 200 + 箱子钥匙 |
| 7 | 领取每日奖励 | 每天都来：连续天数越多，奖励越大。 | 100 |
| 8 | 帮助一位村民 | 带来村民要的东西：他会付钱并开始信任你。信任越高，报酬越好。 | 250 |
| 9 | 把钱存进银行 | 银行里的钱会自己增长，死亡也不会丢失。 | 200 |
| 10 | 在拍卖行上架一件物品 | 手持物品输入 /ah sell 和价格。玩家给的比商店多！ | 250 |
| | **大奖** | | **2500 + 箱子钥匙** |

**修改步骤。** “新手之路” → 选地图。步骤从上到下：Shift+点击上移，Shift+右键删除，“添加” 添加。步骤卡片里有：“名称”、“提示”、“要做什么”、“数量”、“打开什么” 和奖励。“通用设置”：大奖、地图，以及按钮 “前往这张地图” 通向哪里。“再为一张地图创建” 可为任何其他地图创建。

**可以作为步骤的事**（也可用于 `/quests` 任务）

| 类型 | 做什么 |
|---|---|
| `sell-money` | 靠出售赚钱 |
| `sell-items` | 出售物品 |
| `mine` | 挖矿石 |
| `kill` | 击杀怪物 |
| `chop` | 在锯木场砍树 |
| `auction-lot` | 上架拍卖 |
| `auction-sell` | 在拍卖行卖出 |
| `auction-buy` | 在拍卖行购买 |
| `case-open` | 开箱子 |
| `casino-play` | 玩赌场 |
| `daily` | 领取每日奖励 |
| `helper` | 完成村民的请求 |
| `job-join` | 找一份职业 |
| `clan-join` | 加入或创建氏族 |
| `privat-place` | 放置领地 |
| `shop-buy` | 在商店或商人处购买 |
| `kit` | 领取礼包 |
| `menu` | 打开菜单 |
| `bank` | 存入银行 |
| `pay` | 给玩家转账 |
| `order` | 发布收购订单 |
| `realty` | 购买或租房 |
| `map-visit` | 前往地图 |

- 步骤对应的功能关闭时（没有拍卖行、锯木场或 WorldGuard），会自动跳过。
- 新手提前做过的事，轮到时立刻算完成。
- 可以跳过步骤：`/path` → Shift+右键。那样没有这一步的奖励，最后也没有大奖。禁止跳过：`allow-skip: false`。
- “提醒间隔”：聊天栏重复当前步骤，0——不提醒。
- 用于 TAB 和计分板的占位符：`%ibeco_path%`——当前步骤，`%ibeco_path_step%`——`3/9`。没有走新手之路的人为空。
- **“前往这张地图”按钮**（1.5.8）把新手带到这条路线的地图。无需设置：目的地取自为路线选择的地图，不管它们叫什么名字。
  - 如果该地图的组里有大厅（世界名含 `hub`、`lobby` 或 `spawn`），玩家会到那里；没有则去地图的普通世界：`anarchy: [Anarchy, Anarchy_Hub]` 去 `Anarchy_Hub`，`survival: [survival1, survival1_nether]` 去 `survival1`。
  - 从公共大厅立即传送；从其他地图需要原地站 5 秒，防止借此逃离战斗。
  - 想去别的地方：路线 → “通用设置” → **“前往这张地图”按钮** → 从列表选择世界。“自动”恢复原样。如果地图在网络的另一台服务器上，会打开大厅菜单，里面有该地图的按钮。
- 同样的内容在文件 `game/newbie-path.yml`。命令 `/path`，权限 `ibeconomy.path`（所有人都有）。

<a id="item-transfer"></a>
## 62. 在无政府地图之间转移物品: `/moveitems` (1.5.8)

服务器有多张无政府地图，玩家想带着自己的东西去另一张。他找到村民 “转移物品”，选择一张无政府地图，把物品放进窗口并支付红宝石。物品离开背包，在另一张无政府地图的 `/ibmail` 中等待。整次转移只有一个价格：一把剑和 45 组物品的价钱一样。

<p align="center"><a href="images/gallery/1.5.8-moving.png"><img src="images/gallery/1.5.8-moving.png" alt="转移物品：村民、放物品并显示价格的窗口、选择无政府地图" width="700"></a><br><sub>转移物品：村民、放物品并显示价格的窗口、选择无政府地图</sub></p>

在有多张地图的单个服务器上和服务器网络中都能用。不会改动 Multiverse-Inventories 及类似插件的背包。

**玩家怎么做**

1. 进入物品所在的无政府地图。点击村民或输入 `/moveitems`。
2. 看到所有其他无政府地图：价格以及那里现在有多少玩家。点击需要的那张。
3. 把物品放进上方的格子，或点击 “全部放入”：所有能转移的都会放进去，身上穿的盔甲保留。
4. 如果愿意，点击 “带上金钱”：这张地图金钱的 25%、50%、75% 或全部。不再另收红宝石。
5. 点击绿色按钮 “转移”，再点一次：“确定吗？”。此时才扣除红宝石。
6. 前往那张无政府地图。聊天栏会出现按钮 **[打开邮箱]**：点一下，然后全部领取。`/moveitems` 窗口里的 “您的物品在这里” 和命令 `/ibmail` 打开的也是它。

付款前改变主意——关闭窗口、退出服务器、死亡、传送——物品都会退回（死亡时与其他物品一起掉落）。

**设置：一个服务器，多张无政府地图**

1. 一张无政府地图在 `config.yml` 的 `world-groups` 中占一行，连同它的大厅：`anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]`。名字可以随意。[如何建立多张无政府地图](#several-anarchies)。
2. 进入第一张无政府地图或它的大厅，站在村民应在的位置。`/ibe editor` → “转移物品” → 用 Shift+左键点击 “放置村民”。这张地图会自动加入列表。
3. “添加地图” → 选择其他地图，可以逐张选，也可以 “添加所有无政府地图”。地图取自 `world-groups`，无需输入，也无需确认：列表中的所有地图之间已经可以来回转移。
4. 在其他地图上也放置村民，或让玩家在那里输入 `/moveitems`。然后点击 “以玩家身份打开”，看看窗口。

**决定一切的是列表，不是名字。** 不在列表中的地图无法转入。所以生存地图不添加就行。大厅和它的无政府地图是一个组，也就是列表中的一行：玩家从一张无政府地图的大厅寄出物品，在另一张的大厅里直接用 `/ibmail` 领取。

<a id="item-transfer-example"></a>
### 示例：4 张无政府地图，从头到尾

假设您有 4 张相同的无政府地图。每张都有自己的大厅，玩家从大厅传送到地图本身。请使用您自己的世界名称，这里只是示例。

**第 1 步：地图组。** 文件 `plugins/IBEconomy/config.yml` 的 `world-groups` 部分。一张无政府地图占一行：左边是组名，方括号里是它的大厅、地图本身、下界和末地。

```yaml
world-groups:
  anarchy: [Anarchy_Hub, Anarchy, Anarchy_nether, Anarchy_the_end]
  anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]
  anarchy3: [Anarchy_Hub3, Anarchy3, Anarchy3_nether, Anarchy3_the_end]
  anarchy4: [Anarchy_Hub4, Anarchy4, Anarchy4_nether, Anarchy4_the_end]
```

**第 2 步：好看的名字。** 同一文件的 `group-names` 部分。玩家在窗口中看到的就是这些名字。不需要就跳过。

```yaml
group-names:
  anarchy: "无政府"
  anarchy2: "无政府 2"
  anarchy3: "无政府 3"
  anarchy4: "无政府 4"
```

保存文件并输入 `/ibe reload`。

**第 3 步：大厅和它的无政府地图共用背包。** 如果用 Multiverse-Inventories 分隔背包，同一张无政府地图的大厅和地图必须在同一个组里（命令 `/mvinv group`）。否则在大厅从邮件取出的物品会留在大厅。没有分隔背包就跳过。

**第 4 步：村民。** 进入第一张无政府地图的大厅，站在他应在的位置。`/ibe editor` → “转移物品” → Shift+左键点击 “放置村民”。列表中立刻出现 “无政府”。

**第 5 步：其他无政府地图。** 在同一窗口：“添加地图” → “无政府 2”。同样添加 “无政府 3” 和 “无政府 4”。不要单独添加大厅：它们已经在各自的组里。

**第 6 步：其他大厅的村民。** 进入 2、3、4 号大厅，像第 4 步那样各放一个村民。

**应该得到的结果。** “转移物品” 窗口里有四个图标：无政府、无政府 2、无政府 3、无政府 4，开关上写着 “已生效，目标地图：4”。在文件 `game/item-transfer.yml` 中是这样：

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

**检查。** 在第一张无政府地图的大厅点击村民 → “无政府 2” → 放入一件物品 → 点两次绿色按钮。前往 2 号大厅输入 `/ibmail`：物品就在那里。用同样的方法寄回来。

**五张、十张或更多** — 完全一样：在 `world-groups` 中再加一行，`/ibe reload`，“添加地图”，在新大厅放一个村民。

**无政府地图在不同服务器上。** 世界名称可以相同，但左边的组名在每台服务器上必须不同：第一台 `anarchy: [Anarchy_Hub, Anarchy]`，第二台 `anarchy2: [Anarchy_Hub, Anarchy]`。接着看下面的 “服务器网络”。

**开放了新的无政府地图**

`/ibe editor` → “转移物品” → “添加地图” → 新地图。就这么简单：所有玩家都会在窗口中看到它，通用价格为 50 红宝石。愿意的话，可以给它单独的价格、名称和图标，并在那里放一个村民。无政府地图数量不限，十张或更多都可以。

**地图的按钮**

点击列表中的地图，打开它的卡片。

| 按钮 | 作用 |
|---|---|
| 转移到这里的价格 | 点击 +5，右键 −5，Shift+点击 — 输入数字。0 — 免费。未改动 — 使用通用价格 |
| 可转移 | 关闭 — 不能转移到这里，但可以从这里转出。这样就能做单向转移：从无政府 1 到无政府 2，不能返回 |
| 名称 | 地图在窗口中的名字：`&c&l无政府 2`。留空 — 使用 `config.yml` 中的名字 |
| 图标 | 点击下方自己背包里的任意物品 |
| 开放日 | 只有 “新地图关闭天数” 需要它 |
| 删除 | Shift+点击。用时钟（撤销）可以恢复 |

在列表中：Shift+点击 — 前移一位，Shift+右键 — 删除。

**通用设置**

`/ibe editor` → “转移物品” → “通用设置”。文件 `game/item-transfer.yml` 中也是同样内容。

| 设置 | 初始值 | 含义 |
|---|---|---|
| `price` | `50` | 没有单独价格的地图，一次转移的价格 |
| `currency` | 空 | 空 — 捐赠货币（红宝石）；或其他货币的名称，例如 `dollars` |
| `per-day` | `3` | 每位玩家每天可转移几次，0 — 不限 |
| `new-map-days` | `0` | 新无政府地图从开放日起这么多天内不能转入，以免富人占领。0 — 立即开放 |
| `combat-seconds` | `15` | 与玩家战斗后这么多秒内不能转移 |
| `slots` | `45` | 一次转移能放多少组，1–45 |
| `money.enabled` | `true` | “带上金钱” 按钮 |
| `money.fee-percent` | `0` | 金钱手续费，% |
| `money.max` | `0` | 一次不能超过这个数额，0 — 不限 |
| `blocked` | 潜影盒、箱子、木桶、收纳袋 | 不能转移的物品；`*` — 任意字母：`"*SHULKER_BOX"` |
| `private-blocks` | `false` | `true` — 可以转移领地方块。初始为不可以：在新地图上需要重新合成或购买。普通的铁块、金块、钻石块不算领地方块，可以转移 |

无论怎么设置都不会转移：支票和硬币、菜单物品，以及里面装有物品的任何东西。已放置的领地始终留在原来的地图。

**文件示例**

```yaml
# plugins/IBEconomy/game/item-transfer.yml
price: 50
per-day: 3
maps:
  anarchy: {}                 # 通用价格
  anarchy2:
    price: 80                 # 单独价格
    name: "&c&l无政府 2"
    icon: TNT
  anarchy3:
    opened: "2026-12-28"      # 用于 new-map-days
```

手动修改后 — `/ibe reload`。

**服务器网络（BungeeCord、Velocity）**

1. 网络必须已经能用：一个 MySQL 数据库，并且每台服务器都设置 `network.enabled: true`。[如何连接服务器](NETWORK.zh.md)。
2. 在第一台服务器的编辑器中填好列表。其他服务器的无政府地图不在现成地图中：点击 “输入名称”，填写那台服务器 `world-groups` 中的组名，例如 `anarchy2`。
3. 把 `game/item-transfer.yml` 复制到所有服务器，并在那里输入 `/ibe reload`：列表和价格必须处处一致。
4. 在每台服务器上放一个村民。

玩家转移物品后，照常前往另一台服务器，在那里用 `/ibmail` 领取。每日上限由整个网络共用。每件物品只由一台服务器发放，因此无法复制。

**命令、权限、占位符**

| 内容 | 用途 |
|---|---|
| `/moveitems` · `/itemmove` | 打开无政府地图列表 |
| `/moveitems anarchy2` | 直接打开那张地图的窗口 |
| `/ibtrader create mover item-mover` | 用命令放置村民 |
| `/ibholo create move1 button moveitems` | 全息按钮 |
| `[action] moveitems` | 自己菜单中的按钮 |
| `ibeconomy.moveitems` | 可以转移物品，所有人都有 |
| `ibeconomy.moveitems.unlimited` | 没有每日上限，默认无人拥有 |
| `%ibeco_moveitems_left%` | 今天还剩几次，`∞` — 不限 |
| `%ibeco_moveitems_price%` | 通用价格 |

**如果出了问题**

| 看到的情况 | 原因 |
|---|---|
| “从这里暂时没有可转移的地图” | 列表中没有其他地图。请添加一张 |
| “只能从这些地图转移物品” | 该地图不在列表中，也没有村民，例如公共大厅或生存地图 |
| 提示这件物品不能转移 | 潜影盒、箱子或 `blocked` 中的其他物品 |
| “今天的转移次数已用完” | 每日上限。午夜重新计算 |
| 转移后背包里没有物品 | 它们在 `/ibmail` 中，而且只在转移到的那张无政府地图上。需要多久就等多久 |
| 输入 `/mail` 却打开了别的插件的邮箱 | CMI 和 EssentialsX 有同名命令。点击聊天中的 **[打开邮箱]** 按钮，或输入 `/ibmail`：打开的始终是 IB Economy 的邮箱 |
| 如何关闭 | `/ibe editor` → “转移物品” → 第一个按钮，或 `enabled: false` |

---

<a id="v160"></a>
## 63. 1.6.0 新功能：从哪里开始

这个版本加入了 PvP 竞技场和决斗场、战斗模式（代替 DeluxeCombat）、空投、神秘商人、比赛、Boss、快递、完整备份，以及编辑器的第二页。全部用鼠标完成，不用在文件里写任何东西。

更新后，新功能不会自己打开：请先勾选地图。玩家的菜单也保持原样，新按钮由您自己添加。

**从 1.5.8 升级？** 停止服务器，替换 jar，再启动。其余由插件完成：

- 金钱、全息图、村民、箱子、菜单和您的设置都会保留。旧的 `config.yml` 保存在 `backups/config`；
- 新功能不会自己启动：请先选择地图；
- `/shop` 中有几个价格变化：附魔金苹果 90 → 20 红宝石，16 个金苹果 60 → 20 红宝石，无政府地图的苹果、TNT 和风弹略微便宜。如果您设过自己的价格，则保留您的；
- 无政府地图的战斗商品有两个价格：左键用美元，右键用红宝石（或相反）。两者都在“地图商店”中修改；想去掉第二个价格，就设为 0；
- 无政府和生存菜单中的“PvP 竞技场”按钮会打开插件的竞技场。没有竞技场时，它像以前一样执行 `/warp pvp`。连这个命令也没有时，玩家会看到 PvP 尚未设置。

| 新内容 | | |
|---|---|---|
| **[PvP 竞技场](#pvp-arena)** | `/arena` | 圆形或矩形竞技场、隐形围栏、自己的规则、击杀奖励、记分板和排行榜 |
| **[押注决斗](#duels)** | `/duel` | 玩家向玩家发起挑战，胜者拿走全部赌注 |
| **[战斗模式](#combat-mode)** | `/pvpmode` | 被打后不能用命令逃跑，退出游戏就算死亡 |
| **[空投](#airdrop)** | `/mapevents` | 装着物品的箱子从天而降，坐标写在聊天里 |
| **[神秘商人](#secret-trader)** | `/mapevents` | 带着稀有物品短暂出现 |
| **[比赛](#contests)** | `/contest` | 看谁钓得多、挖得多、砍得多 |
| **[Boss](#boss)** | `/mapevents` | 大家一起打，奖励按伤害分 |
| **[快递](#courier)** | `/courier` | 送包裹赚钱 |
| **[指南针](#event-compass)** | `/ibe editor` | 指向空投、神秘商人和包裹收件人的箭头，可单独开关。管理员会收到传送按钮 |
| **[战斗物品](#battle-items)** | `/battleitems` | 战斗物品列表和配方 |
| **[死亡宝箱](#death-chest)** | `/mapevents` | 按时间表出现在 PvP 竞技场，先到先得 |
| **[用鼠标编辑地图商店](#server-shop)** | `/ibe editor` | 每张地图 `/shop` 的分类、商品、价格和货币 |
| **[自己的贴纸](#stickers)** | `/ibe editor` | 自己的贴纸包、自己的文字和 16 种颜色 |
| **[陷阱：黑曜石方块](#trap)** | `/trap` | 陷阱的配方和用法 |
| **[完整备份](#full-backup)** | `/ibe backup` | 整个数据库和所有文件打成一个压缩包 |
| **[编辑器，第 2 页](#editor-page-2)** | `/ibe editor` | 通行证、活动、成就、公会、赌场和所有新功能 |
| **[前三名奖品](#boss-prizes)** | `/ibe editor` | 第 1–3 名的金钱、物品和命令：Boss 与竞赛 |
| **[命令中的词](#command-words)** | `/ibe editor` | `%player%`、任意占位符和现成示例 |
| **[第 2 页的每个按钮](EDITOR.zh.md)** | `/ibe editor` | 作用、初始值、文件中的键 |
| **[每条命令](#every-command)** | — | 别名、子命令、权限 |

<a id="work-maps"></a>
### 先勾选地图

每个新功能只在您选中的地图上工作。一张地图都没勾选，即使功能开着，也哪里都不工作。

1. 输入 `/ibe editor`，点底部的“下一页”。
2. 点需要的功能，例如“空投”。
3. 点“在哪里生效”。会打开服务器所有地图的列表。
4. 点击要启用的地图：选中的会有对勾。完成，不需要重载。

> [!IMPORTANT]
> 地图就是 `config.yml` 里 `world-groups` 的一个组。一个 Anarchy 的主世界、下界、末地和它的大厅算一张地图。列表里没有某张地图时，先把它加到那里。
>
> 还没有地图组（`world-groups: {}`，刚安装时就是这样）？这时列表显示的是世界本身。勾选您的普通世界，例如 `world`，它的下界和末地会一起生效。

在文件里也一样：

```yaml
# plugins/IBEconomy/events/airdrop.yml
maps: [anarchy, anarchy2]
```

**“在哪里生效”和“在哪个世界（可选）”有什么区别**

| 按钮 | 显示什么 | 作用 |
|---|---|---|
| “在哪里生效” | 地图 | **开启**该功能。一个都没选就哪里都不生效 |
| “在哪个世界（可选）” | 已选地图的真实世界：大厅、普通世界、下界、末地 | 只说明在其中哪个世界。它本身不开启任何东西 |

空投、神秘商人、比赛和快递员有第二个按钮，可以不动它。什么都不选时，箱子和商人出现在地图的普通世界，而不是大厅。插件通过世界文件夹名中的 `hub`、`lobby` 或 `spawn` 识别大厅。您的大厅叫别的名字？在“在哪个世界（可选）”中选好正确的世界，就不会出错。选了多个世界时，每次随机一个。

**例子。** 地图“无政府”由 `anarchy_lobby`、`anarchy` 和 `anarchy_nether` 三个世界组成。在“在哪里生效”中选择“无政府”，空投会落在 `anarchy`。如果也想落在下界，就在“在哪个世界（可选）”中选择 `anarchy` 和 `anarchy_nether`。

<a id="editor-page-2"></a>
### 编辑器，第 2 页

“下一页”按钮在 `/ibe editor` 底部。每个窗口都一样：点图标改值，右键减小数字，Shift + 点击自己输入。弄错了？上方的时钟可以恢复原样。

本页的每个按钮、初始值及其在文件中的位置：**[完整列表](EDITOR.zh.md)**。

<p align="center"><a href="images/gallery/1.6.0-editor.png"><img src="images/gallery/1.6.0-editor.png" alt="编辑器第 2 页、各地图商店和快递员设置" width="800"></a><br><sub>编辑器第 2 页、各地图商店和快递员设置</sub></p>

| 按钮 | 可以改什么 |
|---|---|
| 赛季通行证 | 赛季通行证的等级：经验、免费和付费奖励 |
| 经济活动 | 活动的日期和时间、金钱倍率、折扣、地图 |
| 成就 | 目标和奖励，可以加自己的 |
| 贴纸 | 聊天和玩家列表里的贴纸：套装、价格、自己的符号 |
| 加成 | 加速器的价格、倍数和分钟数 |
| 兑换码 | 您的兑换码：金钱、物品、可用次数 |
| 付费公告 | 付费公告的价格和间隔 |
| 铁匠 | 修理和附魔的价格、不出售的内容 |
| 饮品 | 饮料和电子烟：效果、价格、时间 |
| 个人仓库 | 仓库页数和价格 |
| 赌场 | 赌注和老虎机图案 |
| 公会 | 创建价格、金钱、职位、等级、经验、任务、加速器、战争、基地 |
| 地图商店 | 每张地图的 `/shop`：分类、商品、价格、装备、书、药水 |
| 空投 · 神秘商人 · 竞赛 · 首领 · 快递员 | 地图事件：时间表、地点、物品和奖品。“立即开始”立即开始，“停止”停止 |
| PvP 竞技场与决斗场 · 赌注决斗 · 战斗模式 | 金斧头、新竞技场、围栏、村民、赌注、战斗规则 |
| 战斗物品 | 配方、时间、半径和效果，以及所有物品和陷阱的地图 |
| 死亡宝箱 | 在哪些竞技场、时间表、物品和几率 |

整个打开或关闭某个新功能：`/ibe editor` →“功能开关”。插件的所有功能都在那里，新的也在。

<a id="window-looks"></a>
### 新窗口的外观

竞技场、决斗、事件、空投、神秘商人、比赛、Boss 和快递的窗口都可以改标题和颜色、边缘的玻璃（边框）、里面的玻璃（填充）以及玻璃上的文字。

用鼠标：`/ibe editor` →“菜单”→ 对应窗口。或者点功能卡片里的“窗口外观”。

在文件里是 `game/windows.yml`。`title` 留空就是现成标题，每个玩家看到自己语言的版本。自己写的标题对所有人都一样。

---

<a id="pvp-arena"></a>
## 64. PvP 竞技场: `/arena` (1.6.0)

所有人互相对战的地方。无论被玩家、首领、怪物击杀还是摔死，物品都会掉落，归拾取者所有；等级保留，击杀有奖金。不会误入，也不会误出。

<p align="center"><a href="images/gallery/1.6.0-arena.png"><img src="images/gallery/1.6.0-arena.png" alt="PvP 竞技场：带穹顶的隐形围栏、入口和出口村民、计分板和排行榜" width="800"></a><br><sub>PvP 竞技场：带穹顶的隐形围栏、入口和出口村民、计分板和排行榜</sub></p>

**玩家看到什么**

1. 点村民或全息图，或者输入 `/arena`。窗口里有这张地图的所有竞技场：里面有多少人、物品会怎样、奖励是什么、谁最强。
2. 点一个竞技场，就出现在里面的随机位置。前 5 秒受保护：别人打不了他，他也打不了别人。
3. 右边自动出现记分板：人数、击杀、死亡、连杀、收入、排行榜名次。
4. 死亡后立刻回到外面。若被玩家击杀，物品留在竞技场里，里面的人都能捡。可以再进去。
5. 要离开，就点出口的村民或输入 `/arena leave`，立刻离开。竞技场不会主动把人赶走。战斗中不能离开。战斗中退出游戏就算死亡。

竞技场有两种。**PvP 竞技场**：所有人互打，自由进入。**决斗场**：里面只有两个人，别人进不去，用于 [`/duel`](#duels)。两种都可以加围栏。

地图菜单中的“PvP 竞技场”按钮打开与 `/arena` 相同的窗口。还没有竞技场时，如果您有这个传送点，它会执行 `/warp pvp`。如果也没有，玩家会看到 PvP 尚未设置。

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#arenas)。

<a id="arena-make"></a>
### 一分钟做一个竞技场

1. 建一个战斗场地，或者选现成的。站到那里。
2. `/ibe editor` →“下一页”→“PvP 竞技场与决斗场”→“领取金斧”。这是插件的金斧头，普通金斧头不行。
3. 圆形：左键点中心的方块，右键点边缘的方块。矩形：两个对角。
4. 回到同一个窗口，点“新 PvP 竞技场”或“新决斗场”，选择形状。WorldGuard 区域由插件自动创建，地图也会自动勾选。
5. 在列表里打开竞技场，点“围起竞技场”。插件会沿边界和顶部放隐形方块，只放在空气处，不碰您的墙。同一个按钮可以撤掉围栏。
6. “放置村民”→“村民：入口”：站在外面入口的位置点击。然后是“村民：出口”，它放在里面靠边的地方。
7. 自己进去检查一下。击杀奖励在竞技场卡片里改。

<p align="center"><a href="images/gallery/1.6.0-arena-editor.png"><img src="images/gallery/1.6.0-arena-editor.png" alt="编辑器中的竞技场：列表、PvP 竞技场和决斗竞技场的按钮" width="800"></a><br><sub>编辑器中的竞技场：列表、PvP 竞技场和决斗竞技场的按钮</sub></p>

> [!TIP]
> 已经有旧竞技场的 WorldGuard 区域？用斧头标记同一个地方，创建插件的竞技场。它的区域优先级是 15，会压过旧的。旧的更高时，在卡片里调高“WorldGuard 区域优先级”。

高度：竞技场包含两个标记方块之间的全部空间，上面再留一些。玩家跳得更高时，把第二个点标得更高。

WorldGuard 不是必需的：没有它，插件自己保护竞技场的方块。

<a id="arena-settings"></a>
### 竞技场的所有按钮

点列表里的竞技场就打开它的卡片。随时可以改，里面正在打也可以。

| 按钮 | 作用 |
|---|---|
| 传送过去 · 显示边界 | 把您带到中间；用粒子显示边界 15 秒，只有您能看到 |
| 围起竞技场 | 四周和顶部的隐形方块，再点一次只撤掉它们 |
| 围栏的顶 · 圆顶高度 | 平顶和墙一样高。圆顶从墙的顶部开始，平滑地向中间升高：墙到 85，圆顶高度 16，中间就是 101。0 为自动计算高度。已有的围栏几秒后自动重建 |
| 重新标记位置 | 给现成竞技场用金斧头重新标点；先撤掉旧围栏 |
| 离开后的位置 | 玩家离开或死亡后去哪里：您站的位置，或者他来的地方 |
| 出现位置 | 里面的随机位置，或您标记的点 |
| 进入后保护（秒） | 新进来的人多少秒内不能被打；0 为没有保护 |
| 死亡保留物品 · 死亡保留等级 | `keep-items`：关闭 — 物品归击杀者，开启 — 始终保留；`keep-levels`：等级同理 |
| 入场费 | 0 为免费；钱进国库 |
| 允许的内容 | 珍珠、苹果、药水、饮料、图腾、盾牌、弓、水晶、三叉戟、重锤、钓鱼竿。紫颂果、鞘翅和飞行一开始是禁止的 |
| 其他禁用物品 | 任何物品，例如 `NETHERITE_*` 或 `FIREWORK_ROCKET` |
| 竞技场内禁用的命令 | 在竞技场里即使没有战斗也不能用：设家（`sethome`）、叫朋友（`tpa`、`tpahere`）、`back`、`fly`、`god`、`heal`、`feed`、修理。列表可以改；`sethome` 也会禁止 `/cmi sethome`。在竞技场的通用设置里 |
| 只能从入口进入 | 不能走进去，只能从入口进 |
| `reward` | 击杀奖励：金钱、其他货币、物品、命令 |
| 同一受害者每日计数 · 计入同 IP 玩家 | 防刷：同一个受害者每天只算 10 次，同一地址的玩家完全不算 |

<a id="arena-help"></a>
**如果出了问题**

| 看到的情况 | 怎么办 |
|---|---|
| 看不出有没有围栏 | 打开竞技场 → **显示边界**。或者使用 `/gamemode creative`，把屏障（`/minecraft:give @s barrier`）拿在主手并靠近：隐形方块就会显示 |
| 玩家从上面出去 | 点击 **围起竞技场**。同一处还有 **围栏的顶** 按钮：平顶或穹顶。竞技场太矮？重新标记，把第二个点选高一些 |
| 玩家不能互相攻击 | 进入后的前 5 秒有保护。Boss 活着时，大家只能打他：Boss 通用设置中的 `no-pvp: true` |
| Boss 或死亡宝箱不出现 | 它们只出现在 PvP 竞技场，不会出现在决斗竞技场。请检查勾选了哪些竞技场以及世界难度：和平难度没有生物 |

<a id="arena-board"></a>
### 竞技场记分板和 TAB

玩家进入时出现，离开时消失，原来的记分板会自动回来。装了 TAB 时，它在这段时间会让位给我们的。不用设置。

行、标题和决斗的单独样式在“PvP 竞技场与决斗场”→“通用设置”里改，也可以在文件里改。底部是 `server-site` 的地址。

**决斗侧边栏（1.6.2）：** 对手及其爱心、双方延迟、赌注和剩余时间。行：`board.duel-lines`；新的值：`%enemy_hearts%`、`%ping%`、`%enemy_ping%`。

```yaml
# plugins/IBEconomy/pvp/arenas.yml
board:
  enabled: true
  mode: own            # own · off
```

想让 TAB 来画记分板？设置 `mode: off`，在 TAB 里加两个记分板。它们必须放在普通记分板的上面：TAB 显示第一个符合条件的。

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

这些占位符在任何支持 PlaceholderAPI 的插件里都能用：聊天、玩家列表、全息图。不在竞技场时是空的。

<a id="arena-tops"></a>
### 排行榜、全息图和雕像

竞技场的击杀既算入总击杀榜（`/tops kills`），也算入竞技场自己的榜（`/tops arena`）。有日榜、周榜、本次重置榜和总榜。

```
/arena top                         # 最强战士：点击切换时间段
/ibholo create a1 arena-top        # 排行榜全息图，自动翻页
/ibholo create a2 arena-top-week   # 只看一周；还有 arena-top-day 和 arena-top-all
/ibholo create a3 arena-enter      # 入口全息图：点击打开竞技场
/ibstatue podium arena top:arena   # 前三名战士的领奖台
/ibholo create a4 duels-top
/ibstatue podium duels top:duels
```

这些用鼠标也能做：`/ibe editor` →“放置全息图或按钮”、“放置商人”、“放置排行雕像”。之后照常修改任何文字：对着它 Shift + 右键。从旧版本更新，并想在 `/tops` 里有竞技场标签？在 `game/tops.yml` 的 `kinds` 里加上 `arena`。

**如果有问题**

| 看到什么 | 怎么办 |
|---|---|
| `/arena` 显示“目前没有任何地图开放此功能。” | 勾选地图：“PvP 竞技场与决斗场”→“通用设置”→“在哪里生效” |
| 玩家互相打不了 | `server.properties` 里必须是 `pvp=true`。看看有没有优先级更高且 `pvp deny` 的其他 WorldGuard 区域。如果公会这样设置，同一公会成员不能互打 |
| 击杀没算 | 同一受害者一天超过 10 次，或者同一地址的玩家：聊天里会提示 |
| 有人穿过围栏 | 围栏之后竞技场改过。撤掉围栏再放一次 |
| 记分板在闪 | 两个插件同时在画。只留一个：`mode: own` 或 TAB 里的行 |

---

<a id="duels"></a>
## 65. 押注决斗: `/duel` (1.6.0)

玩家向另一名玩家发起挑战，并从**三种决斗**中选择一种：服务器装备、金钱对决或全部押上。双方同意后各扣赌注，胜者拿走全部奖池。赌注也可以是 0。

<p align="center"><a href="images/gallery/1.6.0-duels.png"><img src="images/gallery/1.6.0-duels.png" alt="决斗：穹顶下的竞技场、村民、战斗开始、计分板和窗口" width="800"></a><br><sub>决斗：穹顶下的竞技场、村民、战斗开始、计分板和窗口</sub></p>

改变主意了？在有人打中之前，竞技场内的“出口”村民或 `/arena leave` 可以取消决斗：5 秒（`leave-seconds`）后可自由移动，赌注退还双方。第一次命中后不能离开。想单独查看竞技场和侧边栏：用 `/duel test`，或竞技场卡片里的望远镜。

决斗时长由 `max-minutes` 决定：默认 5，`0` 表示直到分出胜负，侧边栏也会这样显示。若 `idle-minutes` 分钟（2）内无人命中则平局：赌注退还，竞技场空出。提前 30 秒会有提醒。都在 `/ibe editor` → 第 2 页 → «赌注决斗»。

**过程**

1. `/duel` 打开显示玩家头像的窗口。点击头像并选择三种决斗之一；赌注也在那里设置，`0` 表示无赌注。更快的方法：`/duel Steve 金钱 5000`。
2. 对手在聊天里看到“接受”和“拒绝”按钮。有 60 秒回答。也可以用命令：`/duel accept` 或 `/duel deny`。
3. 两人被送到决斗场，倒计时 5 秒，然后开打。
4. 胜者拿到全部赌注，两人都回到原来的位置。

| 结局 | 赌注怎么办 |
|---|---|
| 决斗者亲手杀了对手 | 他拿到全部赌注，其中 5% 进国库 |
| 竞技场里有其他玩家 | 他们伤不到决斗双方，决斗双方也伤不到他们：剑、箭、药水、水晶都不行。其他人之间照常对战 |
| 时间到（5 分钟） | 平局，赌注退还双方 |
| 玩家退出游戏 | 他输了，赌注归对手 |
| 被踢或服务器重启 | 赌注退还双方 |

**怎么打开**

1. 做一个竞技场：“PvP 竞技场与决斗场”→“新决斗场”，[一步一步](#arena-make)。决斗多的话做两个：一个场地一次打一对。
2. “赌注决斗”→“在哪里生效”→ 勾选地图。
3. 放村民：“村民：决斗”。不是必需的，`/duel` 照样能用。

没有决斗竞技场时，双方会在普通 PvP 竞技场中与其他人一起战斗。不想这样就关闭 `on-common-arena`。

```yaml
# plugins/IBEconomy/pvp/duels.yml
maps: [anarchy]
currency: ""            # 留空为地图的钱，也可以是 rubies
min-stake: 0
max-stake: 100000
tax-percent: 5          # 进国库的比例
modes: {kit: true, money: true, all: true}
kit-reward: 0
kit-reward-per-day: 10
accept-seconds: 60
start-seconds: 5
max-minutes: 5
on-common-arena: true   # 没有决斗场就用普通的
allow-same-ip: false
protect: true           # 旁人伤不到决斗双方；false 为可以，被旁人杀死则退还赌注
```

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#duels)。

<a id="duel-modes"></a>
### 三种决斗（1.6.2）

<p align="center"><a href="images/gallery/1.6.2-duel-modes.png"><img src="images/gallery/1.6.2-duel-modes.png" alt="三种决斗与战斗侧边栏" width="800"></a><br><sub>三种决斗与战斗侧边栏</sub></p>

| 决斗 | 用什么战斗 | 败者失去什么 |
|---|---|---|
| **服务器装备** | 双方获得相同装备；自己的物品先保管，战斗后归还 | 只有赌注 |
| **金钱对决** | 自己的物品；双方都保留物品栏 | 赌注以及战斗中用掉的苹果、药水、箭 |
| **全部押上** | 自己的物品 | 赌注和全部物品：掉落后由胜者拾取 |

在 `/duel` 窗口、决斗村民或全息图（`/ibholo set <全息图> click duel`）中选择对手，就会打开三种决斗的窗口。用命令更快，`Tab` 会以玩家的语言提示每个词：

```
/duel Steve             # 从三种决斗中选择
/duel Steve 装备 剑士       # 服务器装备，无赌注
/duel Steve 装备 剑士 1000  # 同样的装备，每人 1000
/duel Steve 金钱 1000     # 自己的物品，双方保留
/duel Steve 全部 1000     # 金钱和全部物品
/duel Steve 全部 0        # 只赌物品，不赌钱
```

- `kit`、`money` 和 `all` 在任何语言下都有效。
- **战斗中退出游戏即为失败。** 胜利和赌注归对手。装备决斗和金钱决斗中，退出者保留自己的物品；全部押上时物品会掉落。
- 全部押上时，胜者有 10 秒（`return-seconds`）拾取物品，随后返回。
- 不需要某种决斗？`/ibe editor` → 第 2 页 → 决斗：将其关闭。只剩一种时不再显示选择窗口。
- 竞技场的“死亡保留物品”按钮只用于普通战斗，决斗遵循自己的规则。

<a id="duel-kits"></a>
### 决斗装备：现成的与自制的（1.6.2）

现成装备有五套：**剑士**、**斧手**（盾牌和弩）、**弓箭手**、**药水**（力量、速度、治疗）和**下界合金**（图腾和附魔金苹果）。装备只在战斗期间存在：不能丢弃、放进箱子或出售，战斗结束即消失。自己的物品、经验和效果都会归还，即使服务器在战斗中崩溃也一样。每个现成套装都有喷溅型力量 II、迅捷 II 和抗火药水，每种 99 瓶放在一格里，还有 3 组末影珍珠（48 个）。

**制作自己的装备**

1. 按战斗时的样子在自己的物品栏摆好物品：穿上盔甲，副手放盾牌或图腾，剑、药水和食物放到位。
2. `/ibe editor` → 第 2 页 → 决斗 → “决斗装备”。点击现成装备或新增一套。
3. 用 **Shift+点击**“将我的物品栏存为装备”。你的物品仍归你。
4. 设置名称、图标，以及需要时的整场效果。权限可让装备只给特定玩家，例如 `group.vip`。
5. 挑战朋友：`/duel Steve 装备`。

修改现成装备：先“取出装备”，调整后再保存。

**用鼠标改数量和物品。** 打开套装卡片，点击显示内容的书。窗口按格子显示套装：上面是护甲和副手，下面是快捷栏。

- 点击物品：加 1。右键：减 1。按住 Shift：每次 16。减到 0 就从套装中移除。
- 一格最多放 99 个，药水也可以。护甲和武器始终一件一格。
- 点击下方自己背包里的物品：副本会加入套装，你的物品不变。

<p align="center"><a href="images/gallery/1.6.2-duel-kit.png"><img src="images/gallery/1.6.2-duel-kit.png" alt="套装内容：点击加一个，右键减一个" width="420"></a><br><sub>套装内容：点击加一个，右键减一个</sub></p>

装备决斗的**服务器奖励**默认关闭。“装备决斗胜利奖励”设置金额，“每天最多奖励次数”为 10，防止两个朋友互相刷钱。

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
## 66. 战斗模式: `/pvpmode` (1.6.0)

玩家被打，双方就进入 15 秒战斗。这段时间不能用命令逃跑，退出游戏的人会死亡并掉落物品。每次新的攻击都重新计时。

**战斗中会怎样**

- 除私信外，命令都不能用：`/msg`、`/r`、`/tell`、`/w`、`/pm`。自己的命令加到“允许的命令”。
- 插件的传送（出生点、大厅、家、公会基地、商店）也要等战斗结束。
- 飞行被关闭。快捷栏上方显示时间，屏幕顶部显示对手血量。
- 击杀后，如果没有和别人打，战斗立刻结束。
- 被踢和服务器重启不算逃跑：玩家不会死。

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#combat)。

<a id="replace-deluxecombat"></a>
### 代替 DeluxeCombat

只要服务器上还有 DeluxeCombat、CombatLogX、PvPManager 或类似插件，我们的战斗模式就保持安静，什么都不动。两者互不影响。

1. 关闭服务器，从 `plugins` 里拿走 DeluxeCombat 文件。它的设置文件夹可以留着。
2. 启动服务器。`/ibe editor` →“下一页”→“战斗模式”→“在哪里生效”→ 勾选允许 PvP 的地图。
3. 找第二个玩家打他一下：快捷栏上方应该开始计时。试试 `/spawn`，会被拒绝。请用普通玩家测试，管理员在战斗中可以用命令。
4. 战斗中退出游戏再进来：您已经死了，物品掉在原地。

在插件的 PvP 竞技场里，战斗模式始终有效，即使没有勾选任何地图。

### 设置

| 设置 | 说明 |
|---|---|
| `seconds` | 一场战斗持续多少秒 |
| `block-commands` · `allowed-commands` | 禁止命令；允许哪些 |
| `no-flight` · `no-elytra` | 关闭飞行；禁止鞘翅 |
| `action-bar` · `health-bar` | 快捷栏上方的时间；命中后 `hit-seconds` 秒内显示名字、爱心和伤害：`Steve ❤❤❤❤❤ (-3.5)` |
| `top-bar` | 顶部也用血条显示对手生命；默认关闭，顶部留给首领 |
| `quit-is-death` | 战斗中退出就死亡 |
| `kill-messages` · `messages` | 自己的击杀消息：`%killer%`、`%victim%`、`%weapon%`、`%health%` |
| `newbie-minutes` | 新手在服务器上游戏的前 30 分钟不会被打；用 `/pvpmode on` 自己取消保护；0 为关闭 |
| `cooldowns` | 附魔金苹果间隔 20 秒，金苹果没有间隔；与首领战斗时没有间隔 (`at-boss`) |
| `toggle.enabled` | 玩家用 `/pvpmode off` 关闭自己的 PvP。默认关闭，还需要权限 `ibeconomy.pvp.toggle` |
| `enchanted-apple-recipe` | 附魔金苹果的合成：一个苹果和 8 个金块。游戏本身没有这个配方，所以一开始是关闭的 |

只输入 `/pvpmode` 会告诉玩家是否在战斗中、新手保护还剩多久。

<a id="trap"></a>
### 陷阱：黑曜石方块: `/trap` (1.6.0)

战斗用物品。右键后，玩家周围会生成封闭的黑曜石方块：墙壁、屋顶和地板。持续 10 秒，谁也不能破坏、炸开或推动。之后方块消失，所有方块恢复原样，即使期间服务器崩溃也一样。每次使用消耗一个陷阱，下一个要等 30 秒。

**合成方法:** 中间放下界合金碎片，上下放钻石块，左右放末影珍珠，四角放黑曜石。玩家输入 `/trap` 可查看配方。

```text
[obsidian]     [diamond block]    [obsidian]
[ender pearl]  [netherite scrap]  [ender pearl]
[obsidian]     [diamond block]    [obsidian]
```

1. 开启：`/ibe editor` → 第 2 页 → «战斗物品» → «通用设置» → «在哪里生效» → 选择地图。在其他地图上不能合成、购买或使用。
2. 所选地图的捐赠商店也有出售，50 红宝石。价格在 `/ibe editor` → 菜单 → 捐赠商店修改。直接给予：`/trap give Steve 4`。
3. 自定义配方：«战斗物品» → «陷阱» → «配方»。先点格子，再点背包里的物品。持续时间、冷却、大小和方块材料也在那里。

在玩家领地内可以使用，之后一切恢复原样。在 PvP 竞技场和决斗中也能用，需离墙远一点。在 WorldGuard 禁止战斗的区域（出生点）不能使用。箱子、床和门不受影响。

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#trap)。

<a id="battle-items"></a>
### 战斗物品: `/battleitems` (1.6.0)

只有三种获取方式：合成、在捐赠商店用红宝石购买、在拍卖行向玩家购买。`/shop`、市场和空投里都没有。 玩家之间只能在拍卖行出售；收购商（`/sell`、`/buyer`）从不收购。设置项：«只能在拍卖行出售»。 玩家不用这个命令也能看到配方：`/ibmenu` → «战斗物品：配方»。

<p align="center"><a href="images/gallery/1.6.0-battle-items.png"><img src="images/gallery/1.6.0-battle-items.png" alt="战斗物品：全息图、窗口、陷阱及其配方、捐赠商店" width="800"></a><br><sub>战斗物品：全息图、窗口、陷阱及其配方、捐赠商店</sub></p>

| 物品 | 效果 | 四角 | 上下 | 左右 | 中间 | 红宝石 |
|---|---|---|---|---|---|---|
| 迷失 | 10 格内的敌人获得失明、反胃和虚弱 | amethyst shard | fermented spider eye | diamond | ender eye | 40 |
| 显形之尘 | 15 格内的敌人失去隐身，15 秒内隔墙可见 | glowstone dust | gold block | diamond | sugar | 30 |
| 神圣光环 | 清除你和 5 格内战队成员的负面效果，给予生命恢复、抗性和速度 | gold block | ghast tear | diamond | phantom membrane | 60 |
| 火焰旋风 | 8 格内的敌人燃烧 8 秒，方块不燃烧 | blaze rod | magma cream | diamond | fire charge | 40 |
| 冰冻雪球 | 投掷：落点 3 格内的敌人 3 秒无法移动 | blue ice | diamond | packed ice | snowball | 45 |
| 力量护符 | +2 伤害, −4 生命值 | diamond block | netherite ingot | blaze rod | totem of undying | 400 |
| 泰坦护符 | +3 护甲, +2 护甲韧性, −10% 移动速度 | obsidian | netherite ingot | diamond block | totem of undying | 450 |
| 疾风护符 | −2 护甲, +15% 移动速度 | phantom membrane | netherite ingot | rabbit foot | totem of undying | 350 |
| 生命之球 | −1 伤害, +4 生命值 | gold block | enchanted golden apple | diamond block | heart of the sea | 500 |
| 狂怒之球 | +3 伤害, −3 护甲, +10% 攻击速度 | blaze rod | wither skeleton skull | netherite ingot | heart of the sea | 600 |
| 深渊之球 | +2 伤害, +2 生命值, +2 护甲, −15% 攻击速度 | echo shard | nether star | netherite ingot | heart of the sea | 900 |

护符和球拿在左手（F 键），在手中时生效，同时只能一个。

1. 开启：`/ibe editor` → 第 2 页 → «战斗物品» → «通用设置» → «在哪里生效» → 选择地图。陷阱也在那里生效。
2. 每件物品单独打开：逐格配方、时间、半径、效果、护符属性。修改对已发出的物品也生效。“添加”可新建护符。价格：`/ibe editor` → 菜单 → 捐赠商店 → battle。

不会伤害战队成员、受保护的新手和他人决斗中的人。在 PvP 竞技场和决斗中，物品和陷阱直接可用，即使竞技场在别的地图；要禁止，请在竞技场卡片里关闭 «战斗物品»。在 `pvp: deny` 的出生点无效。

**如何使用**

| 手中物品 | 按什么 |
|---|---|
| 迷失, 显形之尘, 神圣光环, 火焰旋风 | 右键：立即在您周围生效 |
| 冰冻雪球 | 右键：投掷 |
| 护符和法球 | 不用按：放到左手（F 键），在那里时一直生效 |
| 陷阱 | 右键：方块在您和附近的人周围升起 |

**如果物品没有出现或不起作用**

| 看到的情况 | 怎么办 |
|---|---|
| 捐赠商店里没有“战斗物品”按钮 | 没有选择地图：“战斗物品” → “通用设置” → “在哪里生效”。请在该地图上检查：公共大厅没有自己的捐赠商店 |
| 有按钮，但缺一件物品 | 它被关闭了：在“战斗物品”中打开并启用 |
| 无法合成 | 您在另一张地图上，或该物品卡片中关闭了配方 |
| “这里不能战斗” | WorldGuard 区域设有 `pvp: deny`，通常是出生点。要允许：“通用设置” → 禁止战斗的地方 |

陷阱也在那里设置，位于列表第一位。所有物品和陷阱的地图只需选择一次。卡片中的“给自己拿一个”按钮会给您一件用于测试。

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#battle)。

---

<a id="airdrop"></a>
## 67. 事件：空投 (1.6.0)

每两小时从天上掉下一个装着物品的箱子。共有八种：普通的“空投”、“战斗空投”、“宝藏空投”、“魔法空投”和稀有的“传说空投”。还有三个等级的神秘宝箱：普通、富裕和精英。每种都有自己的箱子和物品，不会连续两次落下同一种。聊天里写出坐标，箱子上方有光柱和计时器。5 分钟后打开，谁先到谁拿。之后箱子消失，地方恢复原样。

<p align="center"><a href="images/gallery/1.6.0-airdrop-trader.png"><img src="images/gallery/1.6.0-airdrop-trader.png" alt="打开的空投及其内容、神秘商人和他的商品" width="700"></a><br><sub>打开的空投及其内容、神秘商人和他的商品</sub></p>

箱子不会掉进水里、别人的领地或区域里。

**一分钟打开**

1. `/ibe editor` →“下一页”→“空投”→“在哪里生效”→ 勾选地图。
2. 点击一种并放入物品：点击自己背包里的物品，就会连同附魔和名称加入列表。每件物品有自己的几率，箱子里总有至少五种不同物品。名称、箱子方块和出现频率也在那里修改；可以添加、复制、删除种类。启动指定的一种：`/mapevents start airdrop anarchy war`。
3. 点“立即开始”立刻看到。“停止”撤掉。
4. 之后它会自己来。`/mapevents` 窗口告诉玩家现在有什么、下一个什么时候。

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#airdrop)。

<a id="event-schedule"></a>
### 时间表：空投、商人、比赛和 Boss 都一样

每个事件有自己的设置，但结构相同：

<p align="center"><a href="images/gallery/1.6.0-events.png"><img src="images/gallery/1.6.0-events.png" alt="活动：地图全息图，空投、比赛和神秘商人的设置，比赛进度条" width="800"></a><br><sub>活动：地图全息图，空投、比赛和神秘商人的设置，比赛进度条</sub></p>

| 设置 | 说明 |
|---|---|
| `schedule` | 自动出现；`false` 为只能用管理员按钮和命令 |
| `every-minutes` · `spread-minutes` | 每隔多少分钟，再随机加多少，免得被猜到时间 |
| `min-players` | 地图上至少要有多少玩家；不够就等 |
| `days` · `from` · `to` | 星期几和服务器时间的小时；留空为每天 |
| `worlds` | 在地图的哪些世界（文件夹名）；留空：空投和商人为普通世界，比赛为所有世界 |

```
/mapevents                              # 地图事件窗口
/mapevents start airdrop anarchy        # 现在就在这张地图开始
/mapevents stop airdrop anarchy         # 停止
/ibholo create e1 map-events            # 显示所有事件的全息图
/ibholo create e2 airdrop               # 只显示空投的全息图
/ibtrader create e3 event-keeper        # 打开事件窗口的村民
```

**该放哪个村民。** 空投、神秘商人、比赛、首领和死亡宝箱**共用一个村民**：“村民：活动”。每个活动的设置里都有这个按钮，但放置的是同一个村民，所以每张地图一个就够。他显示该地图上已开启的活动：现在有什么，下一个在什么时候。空投、商人和箱子本身不需要村民就会出现。只有竞技场（入口和出口）、决斗和快递员有自己的村民。

| 看到的情况 | 怎么办 |
|---|---|
| 活动窗口里缺少一些活动 | 它们没有在这张地图上选中：打开该活动 → “在哪里生效”。首领和死亡宝箱由竞技场开启，而不是地图 |
| 活动不会自己出现 | 玩家太少（`min-players`）、时间不对或 `schedule: false`。立即测试：“立即开始” |
| 箱子落得太远 | 减小 `max-distance` 或增大 `open-after-seconds`，让玩家来得及赶到 |
| 空投落在大厅 | 在“在哪个世界（可选）”中选择地图的普通世界 |

<a id="event-compass"></a>
### 指南针与管理员传送

**指南针**是屏幕上方的一条提示栏：指向地点的箭头、距离和时间。玩家转身时箭头会移动。每个功能可以单独开关：

| 功能 | 初始 | 会有什么变化 |
|---|---|---|
| 空投 | 关闭 | 开启后，整张地图的玩家都能看到通往箱子的路，即使 `tell-place: false` |
| 神秘商人 | 关闭 | 开启后，不必再按提示寻找，箭头直接指向他 |
| 快递员 | 开启 | 关闭后，玩家不再看到提示栏，而是在聊天中收到收件人的坐标 |

**从 1.6.2 起，屏幕顶部的活动提示栏默认关闭**，更新后的服务器也一样：多个活动同时进行会遮挡屏幕。玩家可以在聊天、活动全息图、活动村民和 `/mapevents` 中看到活动。想要提示栏？空投和神秘商人：`compass`；比赛：“顶部进度条”（`events/contests.yml` 中的 `boss-bar`）。开启后会一直保持开启。

**在哪里切换：** `/ibe editor` → 下一页 → 空投（通用设置）、神秘商人（设置）或快递员 → **“屏幕上方的指南针”**。点一下开启，再点一下关闭。立即生效，即使箱子已经落下。旁边是提示栏的颜色。

```yaml
# plugins/IBEconomy/events/airdrop.yml · secret-trader.yml · courier.yml
compass: true
bar-color: YELLOW
admin-teleport: true
```

**管理员传送。** 当空投落下、神秘商人到来或包裹收件人出现时，管理员会在聊天中收到一行带有 **`[传送]`** 按钮的消息。玩家看不到它。

<p align="center"><a href="images/gallery/1.6.0-teleport.png"><img src="images/gallery/1.6.0-teleport.png" alt="只有管理员能看到的传送按钮" width="560"></a><br><sub>只有管理员能看到的传送按钮</sub></p>

- 它会把您放到约 10 格外的安全地面，面向该地点。这样包裹不会自动送达，您可以从容查看、检查或截图。
- 如果您自己带着包裹，用这个按钮不会丢失包裹；普通传送则会丢失。
- 也可以用命令：`/mapevents tp airdrop anarchy`、`/mapevents tp trader anarchy`、`/mapevents tp courier Steve`。
- 聊天中的消息太多？在同一设置里关闭 **“管理员传送按钮”**，每个功能单独设置。
- 权限是 `ibeconomy.mapevents.admin`，OP 默认拥有。
- Boss 和死亡宝箱没有这个按钮：它们总是在竞技场里。

### 空投设置

| 设置 | 说明 |
|---|---|
| `min-distance` · `max-distance` | 离世界出生点多远，单位方块 |
| `open-after-seconds` · `stay-minutes` | 多久后打开，打开后停多久 |
| `tell-place` · `beam` | 在聊天里写坐标；箱子上方的光柱。关掉前者，玩家就要找光柱 |
| `compass` · `bar-color` | 屏幕上方的指南针及其颜色。[详细说明](#event-compass) |
| `admin-teleport` | 管理员聊天中的传送按钮 |
| `items` · `max-items` | 每一种：里面有什么、几率多少、多少种不同物品（`min-items`、`max-items`） |
| `call` | 玩家用 `/mapevents` 里的按钮花红宝石叫空投。一开始关闭 |

| 种类 | `weight` | 出现频率 | 不同物品数 |
|---|---|---|---|
| 空投 | 40 | 31% | 5–9 |
| 战斗空投 | 25 | 19% | 5–9 |
| 宝藏空投 | 20 | 15% | 5–9 |
| 魔法空投 | 20 | 15% | 5–9 |
| 传说空投 | 6 | 5% | 5–9 |
| 神秘宝箱 | 12 | 9% | 5–8 |
| 富裕神秘宝箱 | 6 | 5% | 6–9 |
| 精英神秘宝箱 | 2 | 2% | 7–10 |

比例按 `weight` 数字之和计算：调高一种，其他就会变少。不需要的种类可在其卡片中关闭。

---

<a id="secret-trader"></a>
## 68. 事件：神秘商人 (1.6.0)

每三小时有一个带稀有物品的村民来到地图。他停留 15 分钟，东西不多，要自己找：聊天只说大概位置。

**怎么打开**

1. “神秘商人”→“设置”→“在哪里生效”→ 勾选地图。
2. “商品”：已有 8 种现成商品。改价格、货币和数量，或从背包添加自己的物品。
3. 点“立即开始”，去找他。

| 设置 | 说明 |
|---|---|
| `place` | `random` 为随机位置，`spots` 为您标记的地方之一 |
| `spots` | 您的地点：站在那里点按钮，次数不限 |
| `hint` | 聊天说什么：`exact` 精确，`area` 大概，`none` 不说 |
| `compass` · `bar-color` | 屏幕上方的指南针及其颜色。[详细说明](#event-compass) |
| `admin-teleport` | 管理员聊天中的传送按钮 |
| `stay-minutes` | 停留多少分钟 |
| `goods-count` | 从整个列表里带几种商品 |
| `goods` | `stock` 为他一共有几件，`per-player` 为一个玩家能买几件，`weight` 越大越常出现 |

```yaml
# plugins/IBEconomy/events/secret-trader.yml
goods:
  totem: {item: TOTEM_OF_UNDYING, price: 15000, currency: "", stock: 3, per-player: 1, weight: 10}
  star:  {item: NETHER_STAR, price: 20, currency: rubies, stock: 1, per-player: 1, weight: 2}
```

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#trader)。

---

<a id="contests"></a>
## 69. 事件：比赛: `/contest` (1.6.0)

每一个半小时，地图上所有人比赛 10 分钟。用 `/contest` 查看时间、自己的分数和第一名。前三名有奖品；正常玩就算参加。

| 类型 | 什么得分 |
|---|---|
| `fish` | 钓到的鱼 |
| `ore` | 挖到的矿石 |
| `wood` | 砍下的木头 |
| `mobs` | 杀死的怪物 |
| `harvest` | 收获的成熟作物 |

手放的方块和刷怪笼的怪物不算。

**怎么打开**

1. “竞赛”→“竞赛与时间表”→“通用设置”→“在哪里生效”→ 勾选地图。
2. 同一个列表里有五个现成比赛。不需要的关掉，时间和名字可以改。
3. “前三名奖励”：每个名次的金钱、物品和命令。

玩家命令 `/contest` 显示分数和前三名。启动指定的比赛：`/mapevents start contest anarchy fishing`。奖品也可以是命令：

```yaml
# plugins/IBEconomy/events/contests.yml
prizes:
  1: {money: 5000, currency: "", items: ["DIAMOND:8"], commands: ["ibcase givekey %player% donate 1"]}
```

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#contest)。

---

<a id="boss"></a>
## 70. 事件：Boss (1.6.0)

每四小时出现一个 Boss，大家一起打。屏幕顶部是它的血量和您的伤害。奖励按伤害分：伤害越多，钱越多。前三名还有物品。首领只在 PvP 竞技场出现，不论竞技场在哪张地图。首领会在竞技场里走动，直到被击败或时间结束，服务器没人也一样，从外面也能看到。

<p align="center"><a href="images/gallery/1.6.0-boss.png"><img src="images/gallery/1.6.0-boss.png" alt="竞技场中的两个 Boss 及其仆从、Boss 全息图和死亡宝箱" width="700"></a><br><sub>竞技场中的两个 Boss 及其仆从、Boss 全息图和死亡宝箱</sub></p>

现成首领有五个，从弱到极强。每次出现**随机一个**：不会是该竞技场上次的那个，不同竞技场同时出现不同首领。等级显示在名字和血条颜色中。每个首领都有自己的招式和奖品，你也可以添加自己的首领。首领不会破坏方块。

从 1.6.0 或 1.6.1 更新？新首领会自动加入，原有两个首领获得新的强度和奖池。你自己制作的首领不受影响。

**怎么打开**

1. 首领在 PvP 竞技场出现。[先建一个](#arena-make)，首领就会按时间表来。
2. 有多个竞技场？“首领” → “首领与时间表” → “通用设置” → “在哪些竞技场”：选一个、几个或“所有 PvP 竞技场”。
3. 点“立即开始”检查。和平难度没有怪物，也就没有 Boss。

| 设置 | 说明 |
|---|---|
| `arenas` | 在哪些竞技场：`[all]` — 全部，`[pvp-1, pvp-2]` — 这些，留空 — 都不出现 |
| `tier` · `chance` | 等级和几率：`common`、`rare`、`epic`、`legendary`、`mythic`；几率翻倍则出现翻倍，`0` 只能手动开始 |
| `mob` · `health` · `damage` · `speed` · `size` | 是什么怪物、多少血量、多痛、走多快、多大. [如何让 Boss 更强或更弱](#boss-strength) |
| `money` | 给所有人的钱，按伤害分 |
| `min-damage-percent` | 伤害低于这个百分比的人没有奖励 |
| `start-on` | `all` — 同时在所有选中的竞技场，`random` — 每次随机一个 |
| `no-pvp` | Boss 活着时，竞技场里的玩家不能互打，好一起打它；`false` 则照常可以互打 |
| `abilities` | 招式：闪电、击退、拉近、点燃、中毒、召唤随从、最后的狂暴；仆从会与 Boss 一起出现 |
| `ability-seconds` | 每隔多少秒用一次招式 |

全息图 `/ibholo create b1 boss` 显示 Boss 的血量和伤害最高的人，它不在时显示还要等多久。 命令：`/mapevents start boss all`、`/mapevents start boss pvp-1`、`/mapevents stop boss all`。

| 首领 | 等级 | 生命 | 伤害 | 分钟 | 全体奖金 |
|---|---|---|---|---|---|
| 腐烂暴徒 | 普通 | 200 | 10 | 8 | 1000 |
| 蜘蛛女王 | 稀有 | 400 | 15 | 8 | 4000 |
| 战斧首领 | 史诗 | 1000 | 20 | 10 | 10000 |
| 沙漠巨人 | 传说 | 1500 | 30 | 12 | 20000 |
| 凋灵之王 | 神话 | 2000 | 40 | 12 | 40000 |

<p align="center"><a href="images/gallery/1.6.2-bosses.png"><img src="images/gallery/1.6.2-bosses.png" alt="五个首领：各自的等级、生命与伤害" width="800"></a><br><sub>五个首领：各自的等级、生命与伤害</sub></p>

40 点伤害能一击击杀无甲玩家；穿保护 IV 下界合金甲时，一击约损失 4 颗心。技能伤害低于普通攻击，不会从远处一下击杀装备精良的玩家。

1.6.2 新增：`leap` 跳跃砸地，`dash` 冲向玩家，`freeze` 冰冻 3 秒，`blind` 致盲 4 秒，`heal` 自我治疗 5%，`shield` 4 秒护盾（伤害降为五分之一），`fireballs` 火球，`blink` 出现在背后。每项都可在首领卡片中点击开关。

<p align="center"><a href="images/gallery/1.6.2-boss-card.png"><img src="images/gallery/1.6.2-boss-card.png" alt="首领卡片：一切都用鼠标修改" width="420"></a><br><sub>首领卡片：一切都用鼠标修改</sub></p>

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#boss)。

<a id="boss-cmi-bar"></a>
### 顶部的 CMI 血条：如何关闭

服务器装了 CMI？它会在顶部为你攻击的每个目标显示自己的血条：玩家、怪物和首领。因此首领战中会有两条同名血条：我们的，以及 CMI 的（括号里带数字，如图所示）。在决斗和 PvP 中，我们的插件不在顶部显示任何内容：对手生命显示在快捷栏上方和侧边栏。

<p align="center"><img src="images/gallery/1.6.2-two-bars.png" alt="屏幕顶部的 CMI 血条" width="640"><br><sub>屏幕顶部的 CMI 血条</sub></p>

**如何关闭**

1. 打开 `plugins/CMI/config.yml`。
2. 按 Ctrl+F 查找 `HpBarEnabled`，它在 `BossBar` 部分。
3. 把 `true` 改为 `false` 并保存。
4. 在服务器输入 `/cmi reload`。

```yaml
# plugins/CMI/config.yml
BossBar:
  HpBarEnabled: false
```

CMI 的血条会全部消失，我们的保留。想给普通怪物保留 CMI 血条？保持 `true`，把首领的生物加入 `HpBarBlackList`：`Zombie`、`Spider`、`Vindicator`、`Husk`、`Wither_skeleton`。但决斗中 CMI 的血条会保留：该列表只对怪物有效。

<a id="boss-prizes"></a>
### 首领奖励：公共奖池和前三名奖品

击败首领有两种奖励，可以叠加：

| 奖励 | 谁能得到 | 在哪里修改 |
|---|---|---|
| **公共奖池** | 所有造成至少 1% 伤害的玩家（`min-damage-percent`），按伤害分配 | 首领卡片 → “全体奖金（按伤害）” |
| **名次奖品** | 伤害前三名，在分成之外另外发放 | 首领卡片 → **前三名奖励** |

**例子。** 奖池 30 000。您造成了一半伤害并获得第一名：从奖池得到 15 000，另外还有第一名的奖品。

**如何设置名次奖品**

1. `/ibe editor` → **下一页** → **首领** → 首领卡片 → **前三名奖励**。
2. 点击第一、第二或第三名。
3. 填写需要的内容，其余可以留空：

| 按钮 | 给什么 |
|---|---|
| **奖励：金钱** | 该名次的金钱。Shift + 点击输入金额 |
| **货币** | 使用哪种货币：也可以是红宝石。留空为主货币 |
| **奖励：物品** | 点击自己背包里的物品，保留附魔和名称 |
| **命令** | 其他任何东西：特权、箱子钥匙、礼包。由控制台执行，`%player%` 是获胜者 |
| **奖励名称** | 如果奖品是命令，请用文字说明，例如“3 天 VIP”：聊天中会显示它。留空则显示“奖励” |

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  wither-king:
    prizes:
      1: {money: 10000, currency: "", items: ["NETHERITE_INGOT:2"], commands: ["lp user %player% parent addtemp vip 3d"], text: "3 天 VIP"}
      2: {money: 50, currency: rubies, items: ["GOLDEN_APPLE:4"], commands: []}
      3: {money: 2000, currency: "", items: [], commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- 每个首领都有自己的奖品，现成的和自制的都一样。留空的名次不发奖品；奖池的钱照常发放。
- 从旧版本更新？原来的公共奖品已移入每个没有单独奖品的首领卡片，不会丢失。
- 获胜者下线或去了别的地图？金钱立即到账，物品和命令会等他回到竞技场所在地图。背包满了，物品会进入 `/ibmail`。
- [比赛](#contests)的奖品设置方法相同：**比赛** → **前三名奖励**。
- 命令可以使用哪些词以及现成例子：[见这里](#command-words)。

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#contest-prizes)。

<a id="boss-strength"></a>
### 如何让 Boss 更强或更弱

每个 Boss 都有自己的设置，全部用鼠标修改。15 个人一起打，倒得太快？增加生命值。没人打得过？降低伤害。

1. `/ibe editor` → **下一页** → **首领** → **首领与时间表**。
2. 点击要修改的 Boss，例如沙漠巨人。
3. 点击按钮：左键增加，右键减少。**Shift + 点击可在聊天中输入自己的数字**，数字较大时更快。
4. 新数值从 Boss 下一次出现时生效。他正在竞技场里？点击 **停止**，再点击 **立即开始**。
5. 改过头了？下方的 **撤销** 会撤销最后一次修改。

| 按钮 | 作用 |
|---|---|
| **生命值** | 需要打多久；最高 1,000,000 |
| **每击伤害** | 他打人有多重。技能造成的伤害约为它的一半。生命低于 30% 时，伤害提高到 1.25 倍 |
| **速度，僵尸为 0.23** | 跑得多快；超过 0.35 就很难逃脱 |
| **体型，1 为正常** | 体型大小；头顶的名字会自动升高 |
| **技能** | 会什么技能：闪电、击退、拉近、点燃、中毒、召唤仆从、最后的狂暴。点击选择需要的 |
| **技能间隔（秒）** | 数字越小，使用技能越频繁 |
| **随从种类** · **随从数量** | 谁来帮他、有几个，最多 20；0 为没有 |
| **分钟** | 停留多久。生命值加得多，也要增加分钟数，否则他会活着离开 |
| **全体奖金（按伤害）** | 所有人的奖励，按伤害分配 |

**从哪里开始。** 这些是大致数值，请试一试，再按您的玩家调整：

| 竞技场里有谁 | 生命值 | 伤害 |
|---|---|---|
| 1–3 名玩家，普通盔甲 | 600–1000 | 9–12 |
| 4–8 名玩家 | 2000–4000 | 12–18 |
| 10–15 名玩家，附魔下界合金 | 5000–10000 | 25–40 |

无论有多少玩家攻击，游戏对同一个生物每秒大约只计算两次攻击。用好剑连续攻击，900 生命值约需半分钟，6000 约需 4–5 分钟。实际会更久：玩家会跑开、治疗，还要对付仆从。

**自己的 Boss：** 在 Boss 列表中点击 **添加**，选择生物、名称、生命值和伤害。如果只想让他出现，请在其他 Boss 中关闭 **启用**。添加时可用任意语言输入名称：它就是首领的名字，文件中的内部名由插件自动生成。名字颜色有单独的按钮。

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
### 死亡宝箱 (1.6.0)

按照时间表，PvP 竞技场中会出现一个带倒计时的箱子。时间一到它就打开，物品归最先赶到的人。只有竞技场里的人能拿，而且可以在箱子旁战斗：这正是它的意义。

**如何开启**

1. 先做一个 [PvP 竞技场](#arena-make)。没有竞技场，箱子就无处出现。
2. `/ibe editor` → 第 2 页 → “死亡宝箱” → “通用设置” → 竞技场：全部或只选需要的。
3. 点击一种箱子，从背包放入物品，每件都有自己的几率。
4. 点“立即开始”，自己看看。

| 设置 | 含义 | 初始值 |
|---|---|---|
| `arenas` | 在哪些竞技场；留空则都不出现 | `[all]` |
| `start-on` | `random`：其中一个；`all`：同时在全部 | `random` |
| `every-minutes` · `spread-minutes` | 每隔多少分钟，以及随机增加多少 | `180` · `30` |
| `min-players` | 这些竞技场所在地图需要多少在线玩家 | `2` |
| `open-after-seconds` | 多少秒后打开 | `120` |
| `stay-minutes` | 打开后保留多少分钟 | `5` |

命令：`/mapevents start deathchest all`、`/mapevents start deathchest pvp-1`、`/mapevents stop deathchest all`。

**与空投的区别：** 空投落在地图的随机位置，需要去找。死亡宝箱在竞技场里，需要为它战斗。

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#deathchest)。

---

<a id="courier"></a>
## 71. 快递: `/courier` (1.6.0)

适合新手的简单工作。玩家拿包裹送给收件人。路越远，钱越多。

<p align="center"><a href="images/gallery/1.6.0-courier.png"><img src="images/gallery/1.6.0-courier.png" alt="快递员：村民、收件人、窗口、指南针和报酬" width="800"></a><br><sub>快递员：村民、收件人、窗口、指南针和报酬</sub></p>

1. 点快递村民或输入 `/courier`。再点一次确认。
2. 屏幕顶部有箭头、还剩多少米和多少时间。
3. 走到收件人那里，点他，拿到钱。

收件人自动出现在地图的随机位置，之后消失。传送或死亡，包裹就丢了。默认每天 5 个包裹。

**怎么打开**

1. “快递员”→“在哪里生效”→ 勾选地图。
2. “快递员村民”也在那里。每张地图一个村民就够。用命令也一样：`/ibtrader create kurier courier`。

**放在地图大厅里的快递员。** 村民既可以放在无政府大厅，也可以放在无政府地图本身；两个世界必须在 config.yml 的 `world-groups` 里属于同一组。玩家在大厅接包裹，屏幕上方会写明要去哪个世界。到达后（传送门、深坑、`/rtp`），收件人出现在他附近，箭头随之亮起。最初一分钟内在该世界传送不会丢失包裹：收件人会出现在新位置附近。

| 设置 | 说明 |
|---|---|
| `pay` | `base` 固定支付，`per-100-blocks` 为每 100 格，`max` 为最多不超过 |
| `min-distance` · `max-distance` | 收件人有多远 |
| `time` | 给多少时间：`base-seconds` 再加 `seconds-per-100-blocks` |
| `worlds` | 收件人出现在哪些世界；留空由插件决定 |
| `per-day` | 每天多少个包裹；0 为不限 |
| `lose-on-teleport` · `lose-on-death` | 传送和死亡时丢失包裹 |
| `compass` · `bar-color` | 屏幕上方的指南针及其颜色。[详细说明](#event-compass) |
| `admin-teleport` | 管理员聊天中的传送按钮 |

每个按钮与每项设置：[EDITOR](EDITOR.zh.md#courier)。

---

<a id="full-backup"></a>
## 72. 完整备份: `/ibe backup` (1.6.0)

以前只备份余额。现在旁边每天还保存一份完整备份：整个数据库和插件的所有文件。包括邮件、拍卖、公会、领地、箱子、任务、全息图、村民、雕像、竞技场、排行榜和设置。

有没有 MySQL 都一样。文件在 `plugins/IBEconomy/backups/full-….zip`。

**怎么全部恢复**

1. 输入 `/ibe backups`，按日期找到需要的备份。
2. `/ibe restore full-….zip`，然后确认。
3. 重启服务器。启动时全部恢复，之前的状态保存在 `before-restore-….zip`。
4. 重启前改变主意，输入 `/ibe restore cancel`。

```
/ibe backup                                     # 现在备份
/ibe backups                                    # 备份列表
/ibe restore full-2026-12-29_03-00-00.zip       # 全部恢复，然后重启
/ibe restore cancel                             # 取消恢复
```

> [!WARNING]
> 完整备份里有您的设置，包括 MySQL 密码和 Discord 链接。不要发给任何人。插件不备份世界和玩家背包：那需要普通的服务器文件夹备份。

在共用 MySQL 的网络里，请在其他服务器关闭时恢复备份。

```yaml
# plugins/IBEconomy/config.yml
backups:
  every-hours: 24
  keep: 7
  full: true            # 余额之外的完整备份
  full-keep: 5          # 保留多少份
  history-days: 30      # 带上多少天的操作记录，0 为全部
  files-in-mysql: true  # MySQL 数据库中的文件副本
```

<a id="mysql-files"></a>
### MySQL 中的文件副本 (1.6.0)

使用 `storage.type: mysql` 时，插件会在数据库中保存一份自己文件的最新副本：公会、拍卖、商店、商人、全息图、竞技场和设置。它位于 `ibeco_files` 表，每 10 分钟、关服时以及执行 `/ibe backup` 后更新。因此只备份数据库（通过主机商或 phpMyAdmin）就足以恢复一切。

**插件文件夹丢失，或搬到了另一台服务器**

1. 重新安装插件，在 `config.yml` 中填写同一个 MySQL 数据库（网络模式还要填 `network` 部分），然后启动服务器。金钱已经在了。
2. `/ibe restore mysql` 会列出副本：日期、文件数和现成的命令。
3. 输入列表中的命令，例如 `/ibe restore mysql server-1a2b3c`，用 `/ibe confirm` 确认并重启服务器。
4. 重新填写网站令牌和 Discord 链接：副本中没有密码、令牌和 webhook。

- 金钱和数据库中的其他数据不变。当前文件会先保存到 `backups/before-restore-files-….zip`。
- 每个插件文件夹都有自己的副本，新安装绝不会覆盖旧的。网络模式下副本名称以服务器名开头。
- SQLite 无需任何操作：`data.db` 就在插件文件夹里。请在关服时复制整个文件夹，或使用 `/ibe backup`。

---

<a id="v160-lists"></a>
## 73. 1.6.0：命令、权限、占位符、全息图和村民

**命令**

| | | |
|---|---|---|
| `/arena [id]` | 竞技场窗口；`/arena pvp-1` 直接进这个 | `ibeconomy.arena` |
| `/arena leave` | 离开竞技场 | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` | 竞技场战士排行榜 | `ibeconomy.arena` |
| `/pvp [id]`（1.6.2） | 与 `/arena` 相同：竞技场窗口；`/pvp pvp-1` 直接进这个，`/pvp leave` 离开 | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` | 决斗：窗口或直接挑战 | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | 使用服务器装备决斗：自己的物品先保管再归还 | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | 用自己的物品进行金钱对决，双方保留物品 | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | 全部押上：赌注和败者的全部物品 | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` | 接受挑战，拒绝 | `ibeconomy.duel` |
| `/duel test [arena]` | 管理员单人试用决斗场：出生点和侧边栏，无赌注；退出：`/arena leave` | `ibeconomy.admin` |
| `/pvpmode` | 是否在战斗中，新手保护 | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` | 关闭和打开自己的 PvP | `ibeconomy.pvp.toggle` |
| `/mapevents` | 地图事件：现在有什么，下一个什么时候 | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` | 开始或停止事件 | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` | 传送到该地点附近约 10 格处 | `ibeconomy.mapevents.admin` |
| `/contest` | 正在进行的比赛和您的分数 | `ibeconomy.contest` |
| `/courier` | 拿包裹 | `ibeconomy.courier` |
| `/battleitems` | 战斗物品列表和配方 | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` | 给玩家战斗物品 | `ibeconomy.battleitems.admin` |
| `/trap` | 陷阱的配方和用法 | `ibeconomy.trap` |
| `/trap give <player> [amount]` | 给玩家陷阱 | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` | 恢复完整备份；取消 | `ibeconomy.admin` |
| `/ibe restore mysql [名称]` | 从 MySQL 副本恢复文件；不写名称则显示列表 | `ibeconomy.admin` |

**权限**

| | | |
|---|---|---|
| `ibeconomy.arena` | 所有人 | 竞技场：进入、离开、排行榜 |
| `ibeconomy.arena.bypass` | 没有人 | 不走入口进入封闭的竞技场 |
| `ibeconomy.duel` | 所有人 | 押注决斗 |
| `ibeconomy.pvp` | 所有人 | `/pvpmode`：战斗和新手保护 |
| `ibeconomy.pvp.toggle` | 没有人 | `/pvpmode on` 和 `/pvpmode off`，还需要 `toggle.enabled` |
| `ibeconomy.combat.bypass` | 管理员 | 战斗中也能用命令 |
| `ibeconomy.mapevents` | 所有人 | 事件窗口 |
| `ibeconomy.mapevents.admin` | 管理员 | `/mapevents start`、`stop` 和 `tp`，聊天中的传送按钮 |
| `ibeconomy.contest` | 所有人 | 比赛窗口 |
| `ibeconomy.courier` | 所有人 | 拿包裹 |
| `ibeconomy.battleitems` | 所有人 | 合成、查看和使用战斗物品 |
| `ibeconomy.battleitems.admin` | 管理员 | 给予战斗物品 |
| `ibeconomy.trap` | 所有人 | 合成、查看和使用陷阱 |
| `ibeconomy.trap.admin` | 管理员 | 给予陷阱 |

**占位符 (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_arena%` · `%ibeco_arena_name%` | 玩家所在竞技场的 id，不在则为空；它的名字 |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` | 他所在竞技场的人数；指定 id 竞技场的人数，哪里都能看 |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` | 这次进入：击杀、死亡、连杀、收入 |
| `%ibeco_arena_combat%` | “战斗中”或“可以离开”的一行 |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` | 周榜名次、总击杀、第一名和他的击杀 |
| `%ibeco_arenakills_week%` | 自己在竞技场的击杀：`day`、`week`、`wipe`、`all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` | 竞技场排行榜的名次 |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` | 决斗击杀：`day`、`week`、`wipe`、`all`；决斗榜名次 |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` | 玩家是否在战斗中（`true`/`false`）、还剩几秒、和谁 |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` | 玩家是否在决斗、对手、对手血量、赌注、时间 |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | 决斗方式和装备 |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` | 赢和输的决斗次数 |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` | 现在有什么、下一个多久后；`trader`、`contest`、`boss`、`deathchest` 也一样 |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` | 比赛：分数、名次、前三名 |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` | Boss：名字、血量、满血、您的伤害 |
| `%ibeco_boss_tier%` (1.6.2) | 首领等级 |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` | 伤害最高的人 |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` | 快递：离收件人多少米、时间、今天还剩几个包裹 |

其他地图加在末尾：`%ibeco_boss_next_anarchy%`、`%ibeco_toparena_week_1_name_anarchy%`。

**全息图**

```
/ibholo create h1 arena-top            /ibholo create h2 arena-top-day
/ibholo create h3 arena-top-week       /ibholo create h4 arena-top-all
/ibholo create h5 arena-enter          /ibholo create h6 map-events
/ibholo create h7 airdrop              /ibholo create h8 secret-trader
/ibholo create h9 contest              /ibholo create h10 boss
/ibholo create h11 courier             /ibholo create h12 duels-top
```

在任何全息图里写自己的行：

```
{stats:arena-week:10}  {stats:duels-week:10}
{event:airdrop}  {event:trader}  {event:contest}  {event:boss}  {event:arena}
{event:contest:top:3}  {event:boss:top:3}
```

**村民和雕像**

```
/ibtrader create n1 arena-keeper       # 入口：所有竞技场的窗口
/ibtrader create n2 arena-exit         # 竞技场出口
/ibtrader create n3 duelist            # 决斗
/ibtrader create n4 event-keeper       # 地图事件
/ibtrader create n5 courier            # 快递
/ibstatue podium s1 top:kills          # 击杀最多
/ibstatue podium s2 top:arena          # 竞技场最强
/ibstatue podium s3 top:online         # 在线最久
```

**菜单按钮、全息图和村民的动作**

```
arena · arena:pvp-1 · arenaleave · duel · mapevents · contest · boss · courier · battleitems · tops:arena · tops:duels
```

任务、成就和新手之路的新条件（`type` 字段）：

```
arena-kill · duel-win · airdrop · contest · boss · courier
```

<!-- /1.5.4 -->
<p align="center"><a href="#contents">↑ 返回目录</a> · <a href="CONFIG.zh.md">配置指南</a> · <a href="README.zh.md">README</a></p>
