# IB Economy —— 配置指南

[English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · **中文**

插件的每一项设置，按部分逐一用简单的话说明。返回 [README](README.zh.md)。

## 目录

- [开始之前](#before-you-start)
- [插件的文件](#files-of-the-plugin)
- [基础：语言、谁保管钱、地图、存储](#basics)
- [转账、排行榜、奖励](#transfers-top-rewards)
- [钞票、银行、兑换](#banknotes-bank-exchange)
- [Discord、备份、管理菜单、共享账户、保护、网页面板](#service)
- [国库与税收](#treasury-and-taxes)
- [贷款、定期存款、撤销、统计](#loans-deposits-undo-stats)
- [死亡损失、悬赏、每日奖励、彩票、抛硬币](#pvp-and-games)
- [出售、捐赠商店、订阅、硬币、公会](#selling-and-shops)
- [Discord 机器人、通知、限额、捐赠、付款菜单、交易](#bot-notifications-trade)
- [告示牌、全息图、公开排行榜、欢迎信息、更新](#signs-holograms-greeting)
- [命令名称](#command-names)
- [赛季、地图间转钱、区域商店](#seasons-maps-realty)
- [收入与矿场](#earnings-and-mines)
- [所得税、目标、推荐、保险、玩家借贷、小号防护、兑换码、Bedrock](#more-features)
- [排行榜奖励](#top-rewards)
- [方块领地](#block-privates)
- [商人（NPC）](#traders)
- [箱子](#cases)
- [赌场](#casino)
- [拍卖行和邮箱](#auction)
- [任务](#quests)
- [赛季通行证](#season-pass)
- [经济活动](#economy-events)
- [主菜单](#main-menu)
- [1.5.0 新增：求购单、交易所、商店、自动出售箱、付费命令、投票](#v150)
- [1.5.4 新内容：独立文件中的设置](#v154)
- [商店促销和 /sell 价格](#promotions)
- [货币文件](#currency-files)
- [shops/prices.yml 与 shops/shop.yml](#prices-and-shop)

<a id="before-you-start"></a>
## 开始之前

- 通用设置和所有功能的开关在 `plugins/IBEconomy/config.yml`。大型功能的设置在各自的文件里：[列表](#config-files)。用任意文本编辑器（Notepad++、VS Code）打开，并以 UTF-8 保存。
- 修改后输入 `/ibe reload`（或重启服务器）。网络设置和命令名称需要重启。
- **YAML 规则。** 只用空格缩进，不要用 Tab；保持与相邻行相同的缩进。含特殊字符的文本要加引号：`name: "&6硬币"`。列表写成 `[a, b, c]` 或每行一个 `- 项目`。`{}` 和 `[]` 表示"空"。
- **地图。** 很多设置接受地图。可以写组名（`survival_group`）、简称（`survival`）或该地图的任意世界。
- **货币。** `currency: ""` 表示主货币（通常是美元）。否则写货币 id，即 `currencies/` 中的文件名（`rubies`）。
- **颜色。** 名称和文本中可以用 `&a`、`&6`、`&l` 等。
- **任何功能都可以关闭**：在其部分中写 `enabled: false`。
- **更新会自动修复文件。** 如果误删了整个部分，下次启动时它会以默认值回到文件末尾。删除的领地地图、方块种类、效果和自己的货币不会回来——这是你的决定。
- 顶部的 `config-version` 是文件版本。不要修改：插件用它进行一次性更新（例如只添加一次新设置）。
- 想把某个部分恢复默认？删除它的文件（例如 `economy/bank.yml`）并重启：会生成带默认值和注释的新文件。如果 `config.yml` 本身丢失，插件会从 `backups/config/` 中最近的完好副本恢复它。

<a id="files-of-the-plugin"></a>
## 插件的文件

| 文件 | 说明 |
|---|---|
| `config.yml` | 通用设置、小功能、所有功能的开关。 |
| `currencies/*.yml` | 每种货币一个文件：`dollars.yml`、`rubies.yml`。见[货币文件](#currency-files)。 |
| `lang/*.yml` | 10 种语言的全部消息。任何文本都可修改；缺失的行在启动时补上。 |
| `shops/prices.yml` | `/sell` 和 `[SellAll]` 告示牌的价格。 |
| `shops/shop.yml` | 捐赠商店 `/donateshop` 的商品。 |
| `game/mines.yml`、`holograms/holograms.yml`、`game/goals.yml` | 游戏中创建的矿场、全息图和服务器目标。可以手动修改后 `/ibe reload`。 |
| `holograms/holograms-templates.yml`、`shops/traders-templates.yml`、`shops/traders.yml` | 全息图模板（文字、颜色、动画）· 商人及其商品和模板。`traders-state.yml` 保存库存。 模板：`shops/traders-templates.yml`，已放置的商人：`shops/traders.yml`。 |
| `cases/cases-templates.yml`、`cases/cases.yml` | 箱子模板（奖品、价格、等级、魔法图腾）· 已放置的箱子。 |
| `data.db` | SQLite 数据库（余额、历史、领地……）。不要编辑。 |
| `backups/` | 余额备份 `balances-<日期>.csv`。 |
| `backups/full-….zip` | 完整备份（1.6.0）. [→](GUIDE.zh.md#full-backup) |
| `events/*.yml`, `pvp/*.yml` | 1.6.0 新功能：从哪里开始. [→](GUIDE.zh.md#v160) |
| `web-token.txt` | 网页面板的登录令牌。 |
| `admin-actions.log` | 管理员操作、冻结和小号警报的日志。 |

<a id="config-files"></a>
### 每个部分在哪里

在本参考中，设置连同所在部分一起书写：`bank.afk-minutes` 就是 `bank` 部分里的 `afk-minutes` 一行。第一个词告诉您该打开哪个文件。部分的开关（例如 `bank.enabled`）在 `config.yml` 中。表中没有的部分也在 `config.yml` 中。

| 部分 | 文件 | 说明 |
|---|---|---|
| `bank` | `economy/bank.yml` | 银行 |
| `loans` | `economy/loans.yml` | 贷款 |
| `term-deposits` | `economy/term-deposits.yml` | 定期存款 |
| `treasury` | `economy/treasury.yml` | 服务器国库 |
| `auto-balance` | `economy/auto-balance.yml` | 自动平衡 |
| `economy-events` | `economy/economy-events.yml` | 经济活动 |
| `map-transfer` | `economy/map-transfer.yml` | 地图间转账 |
| `earnings` | `economy/earnings.yml` | 怪物和矿石收入 |
| `command-costs` | `economy/command-costs.yml` | 付费命令 |
| `subscriptions` | `economy/subscriptions.yml` | 定期付款 |
| `auction` | `shops/auction.yml` | 拍卖行 |
| `market` | `shops/market.yml` | 交易所 |
| `donation-market` | `shops/donation-market.yml` | 赞助市场 |
| `orders` | `shops/orders.yml` | 求购 |
| `sell` | `shops/sell.yml` | 卖给服务器 |
| `sell-chests` | `shops/sell-chests.yml` | 自动出售箱与魔杖 |
| `signs` | `shops/signs.yml` | 商店告示牌 |
| `player-shops` | `shops/player-shops.yml` | 商店展示与搜索 |
| `donations` | `shops/donations.yml` | 网站充值 |
| `traders` | `shops/traders-settings.yml` | 商人 |
| `jobs` | `game/jobs.yml` | 职业 |
| `quests` | `game/quests.yml` | 任务 |
| `pass` | `game/pass.yml` | 赛季通行证 |
| `daily` | `game/daily.yml` | 每日奖励 |
| `playtime-rewards` | `game/playtime-rewards.yml` | 在线时长奖励 |
| `boosters` | `game/boosters.yml` | 加成 |
| `mines` | `game/mines-settings.yml` | 矿场 |
| `casino` | `game/casino.yml` | 赌场 |
| `contracts` | `game/contracts-settings.yml` | 服务器合同 |
| `votes` | `game/votes.yml` | 投票奖励 |
| `private-blocks` | `land/private-blocks.yml` | 领地方块 |
| `realty` | `land/realty.yml` | 房产 |
| `menu` | `interface/menu.yml` | 主菜单 |
| `menu-items` | `interface/menu-items.yml` | 菜单物品 |
| `custom-menus` | `interface/custom-menus.yml` | 自定义菜单 |
| `holograms` | `holograms/holograms-settings.yml` | 全息图 |
| `player-tops` | `holograms/player-tops.yml` | 击杀榜和时长榜 |
| `top-statues` | `holograms/top-statues.yml` | 排行雕像 |
| `top-rewards` | `holograms/top-rewards.yml` | 排行奖励 |
| `public-top` | `holograms/public-top.yml` | 网页排行 |
| `cases` | `cases/cases-settings.yml` | 宝箱 |
| `clan-system` | `clans/clan-system.yml` | 公会 |
| `web-panel` | `admin/web-panel.yml` | 网页面板 |
| `dupe-watch` | `admin/dupe-watch.yml` | 刷物监控 |
| `wipe-schedule` | `admin/wipe-schedule.yml` | 定时重置金钱 |
| `join-message` | `admin/join-message.yml` | 进服问候 |
| `commands` | `admin/commands.yml` | 命令名称 |

<a id="basics"></a>
## 基础：语言、谁保管钱、地图、存储

| 设置 | 默认值 | 作用 |
|---|---|---|
| `config-version` | `1` | 文件版本。不要修改。 |
| `language` | `en` | 消息语言：`en ru uk de es fr pl pt tr zh`。 |
| `use-player-language` | `true` | 每位玩家看到其 Minecraft 客户端语言的消息；控制台用 `language`。 |
| `startup-banner` | `true` | 启动时在控制台显示 IB Economy 标志，含版本、存储、货币和功能。`false` —— 一行简短信息。 |
| `economy-provider` | `ibeconomy` | 谁保管钱。`ibeconomy` —— 本插件（推荐），它注册到 Vault 并接管 `/balance /pay /baltop`。插件名（`CMI`、`Essentials`、`XConomy`……）—— 由该插件保管主货币，IB Economy 通过 Vault 增加自己的货币和功能。`auto` —— 如找到其他经济插件则用它。 |
| `external-mode.disable-own-balance-commands` | `true` | 当其他插件保管钱时，不注册我们的 `/balance /pay /baltop /paytoggle /eco`，避免冲突。 |
| `world-groups` | `{}` | 地图。同组的世界共享余额：`survival_group: [survival, survival_nether, survival_the_end]`。未列出的世界属于 `default` 组。不要重命名已有钱的组。 |
| `group-names` | `{}` | 玩家看到的地图名称：`survival_group: "生存"`，或按语言分别写（`en: "Anarchy"`、`zh: "无政府"`）。 |
| `no-income-maps` | `[hub]` | 这些地图上无法赚取按地图的货币：`/sell` 和全部出售、出售告示牌、没有指定地图的商人、怪物和矿石、兑换成美元、贷款、兑现支票、美元促销码、银行和定期存款。红宝石（全局货币）不受限制。`[]` —— 不限制。 [大厅和关闭的地图](GUIDE.zh.md#map-limits) |
| `storage.type` | `sqlite` | `sqlite` —— `data.db` 文件，无需设置。`mysql` —— MySQL/MariaDB（服务器网络需要）。 |
| `storage.mysql.host / port / database / user / password` | `localhost / 3306 / minecraft / root / ""` | MySQL 连接。 |
| `storage.mysql.parameters` | `useSSL=false&characterEncoding=utf8` | 额外的连接参数。 |
| `storage.mysql.pool-size` | `4` | 保持打开的连接数。 |
| `storage.table-prefix` | `ibeco_` | 插件数据表的前缀。 |
| `storage.autosave-seconds` | `5` | 变更的余额写入数据库的频率。关服时全部写入。 |
| `storage.offline-cache-minutes` | `5` | 离线玩家的余额使用后在内存中保留多久。 |
| `history.enabled` | `true` | 记录每笔操作（谁、多少、在哪、为何），用于 `/history` 和 `/eco history`。 |
| `history.keep-days` | `90` | 历史保留天数。 |
| `format.thousands-separator` | `" "` | 千位分隔符：`1 500`。 |
| `format.decimal-separator` | `"."` | 小数分隔符：`1 500.50`。 |

**服务器网络**（`network`）。只有一个服务器 —— 保持 `enabled: false`，不要改动。多个服务器在 BungeeCord/Velocity 后共享钱：每个服务器都用同一个数据库的 `storage.type: mysql`、`network.enabled: true`、唯一的 `server-name`，以及相同的 `currencies/` 和 `world-groups`。需要重启。 一步一步，附三台服务器的现成示例：[网络指南](NETWORK.zh.md)。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `network.enabled` | `false` | 开启网络模式。 |
| `network.server-name` | `""` | 本服务器的唯一名称（`survival`、`skyblock`）。 |
| `network.sync` | `database` | 服务器如何得知变化：`database`（`ibeco_sync` 表，无需安装，约 `poll-millis` 延迟）或 `redis`（即时，需要 Redis）。 |
| `network.poll-millis` | `500` | `database` 模式下检查数据库的频率。 |
| `network.run-global-tasks` | `true` | 税收、彩票、存款等公共任务。所有服务器都保留 `true`：会自动选出一台服务器，如果它关机，由另一台接手。`false` — 本服务器永远不做这些。 |
| `network.redis.host / port / username / password / channel` | `localhost / 6379 / "" / "" / ibeconomy` | Redis 连接；`username` 仅用于带 ACL 的 Redis 6+。 |

| 设置 | 默认值 | 作用 |
|---|---|---|
| `hooks.vault` | `true` | 注册到 Vault（主货币）。 |
| `hooks.vault-unlocked` | `true` | 注册到 VaultUnlocked（所有货币）。 |
| `hooks.route-transfers-to-sender-group` | `true` | 商店或市场通过 Vault 在玩家之间转钱时，收款人在付款人的地图上收到。 |

<a id="transfers-top-rewards"></a>
## 转账、排行榜、奖励

| 设置 | 默认值 | 作用 |
|---|---|---|
| `pay.offline-income-message` | `true` | 进服时告诉玩家离线期间收到多少钱。 |
| `pay.confirm-above` | `10000` | 达到此金额的转账需在菜单中确认。`0` —— 从不。 |
| `pay.requests` | `true` | `/payrequest` —— 向玩家要钱（可点击"付款"/"拒绝"）。 |
| `pay.min-playtime-minutes` | `60` | 游戏满这么多分钟后才能给钱（`/pay`、钞票、共享账户）。阻止新小号。`0` —— 不限。`ibeconomy.bypass.playtime` 可跳过。 |
| `top.size` | `100` | 排行榜保存的玩家数。 |
| `top.refresh-seconds` | `60` | 重新计算排行榜的频率。 |
| `top.menu` | `true` | `/baltop` 打开带头像的菜单；`false` —— 在聊天中显示文字。 |

**在线奖励**（`playtime-rewards`）：每 N 分钟有效游戏时间给钱；挂机时间不算。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `enabled` | `true` | 开/关。 |
| `interval-minutes` | `30` | 发奖频率。 |
| `disabled-maps` | `[hub]` | 不计时的地图。 |
| `afk-minutes` | `5` | 超过此时间无操作即视为挂机。 |
| `mode` | `best` | `best` —— 只给玩家有权限的最大奖励；`all` —— 给所有符合的奖励。 |
| `rewards.<名称>.permission` | `""` / `ibeconomy.reward.vip` | 谁能领。空 —— 所有人。任意权限名都可以。 |
| `rewards.<名称>.currency` | `""` | 奖励的货币。 |
| `rewards.<名称>.amount` | `50` / `100` | 金额。 |
| `rewards.<名称>.commands` | `[]` | 发放时执行的控制台命令，`%player%` 为玩家名。 |
| `rewards.<名称>.maps` | `[]` | 只在这些地图（空 —— 全部）。各地图可发不同金额。 |

<a id="banknotes-bank-exchange"></a>
## 钞票、银行、兑换

**钞票** —— `/withdraw <金额> [货币]` 把钱变成物品；右键兑现。每张钞票只能用一次，复制品无效。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `banknotes.enabled` | `true` | 开/关。 |
| `banknotes.material` | `PAPER` | 钞票物品。 |
| `banknotes.minimum` | `1` | 最小面额。 |
| `banknotes.same-map-only` | `true` | 只能在开出的地图兑现，无政府的钱到不了生存。 |
| `banknotes.personal` | `true` | `/withdraw <金额> [货币] <玩家>` —— 只有该玩家能兑现（`ibeconomy.banknote.personal`）。 |

**银行** —— `/bank`：带利息的储蓄。银行里的钱不会被商店和 `/pay` 花掉。

文件: `economy/bank.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `bank.enabled` | `true` | 开/关。 |
| `bank.currency` | `""` | 银行货币。 |
| `bank.interest-interval-minutes` | `60` | 计息频率。 |
| `bank.interest-only-online` | `true` | 只给在线玩家利息。 |
| `bank.afk-minutes` | `5` | 挂机玩家没有利息。`0` —— 所有人都有。 |
| `bank.levels.<n>.capacity` | `10000 / 50000 / 250000` | 该等级的容量。 |
| `bank.levels.<n>.interest-percent` | `0.2 / 0.3 / 0.4` | 每次计息的利率。 |
| `bank.levels.<n>.max-interest` | `20 / 150 / 400` | 单次利息上限（`0` —— 无上限）。 |
| `bank.levels.<n>.upgrade-cost` | `0 / 5000 / 25000` | 等级价格（`/bank upgrade`）。照此添加更多等级。 |

**兑换** —— `/exchange <从> <到> <金额>`。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `exchange.enabled` | `true` | 开/关。 |
| `exchange.fee-percent` | `0` | 手续费百分比（进入国库）。 |
| `exchange.rates` | `rubies-dollars: 100` | `a-b: N` 表示 1 a = N b。只有列出的方向可用。不要在"按地图"货币和全服货币之间允许双向兑换，否则钱会在地图间流动。 |
| `exchange.credit-maps` | `[]` | 在大厅（`no-income-maps`）兑换时的地图按钮：那里 `/exchange` 会在聊天中询问美元存入哪张地图，与 `/daily` 相同；也可直接 `/exchange rubies dollars 5 virus`。`[]` —— 除 `no-income-maps` 外的所有地图。 |

<a id="service"></a>
## Discord、备份、管理菜单、共享账户、保护、网页面板

文件: `admin/web-panel.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `discord.enabled` | `false` | 通过 webhook 向 Discord 频道发送通知。 |
| `discord.webhook-url` | `""` | 频道设置 → 整合 → Webhooks → 复制 URL。 |
| `discord.large-transfer` | `10000` | 报告达到此金额的转账。 |
| `discord.admin-actions` | `true` | 报告管理员的 give/take/set、清空、导入。 |
| `discord.donations` | `true` | 报告捐赠充值。 |
| `backups.every-hours` | `24` | 每 N 小时自动备份余额（`0` —— 仅手动，`/ibe backup`）。 |
| `backups.keep` | `7` | 保留最近几个备份。恢复：`/ibe restore <文件>`。 |
| `backups.full` | `true` | 余额之外的完整备份（1.6.0）. [→](GUIDE.zh.md#full-backup) |
| `backups.full-keep` | `5` | 保留多少份 |
| `backups.history-days` | `30` | 带上多少天的操作记录，0 为全部 |
| `backups.files-in-mysql` | `true` | 在 MySQL 数据库中保存插件文件的副本 (1.6.0)。[→](GUIDE.zh.md#mysql-files) |
| `admin-menu.step` | `100` | `/ibe players`：一次点击的金额；Shift —— ×10。 |
| `shared-accounts.enabled` | `true` | `/account` —— 公会、城镇或团队的账户；成员可存可取。 |
| `shared-accounts.max-per-player` | `3` | 一名玩家可拥有的账户数。 |
| `protection.enabled` | `true` | 监视过快收到过多钱的玩家，并提醒管理员（`ibeconomy.protection.alerts`）和 Discord。 |
| `protection.window-minutes` | `10` | 检查的时间窗口。 |
| `protection.freeze` | `false` | `true` —— 立即冻结此类玩家（不能转账、开钞票、兑换、从银行取钱），直到 `/ibe unfreeze <玩家>`。 |
| `protection.limits.<货币>` | `dollars: 100000`、`rubies: 1000` | 每个窗口的限额。没有该行的货币不检查。 |
| `web-panel.enabled` | `false` | 浏览器中的管理页面（只读）：总额、排行榜、玩家查询、历史、统计。 |
| `web-panel.bind` | `0.0.0.0` | `127.0.0.1` —— 只限本机（通过 SSH 隧道）。 |
| `web-panel.port` | `8765` | 端口；在主机商处开放。 |
| `web-panel.token` | `""` | 登录令牌；空 —— 在 `web-token.txt` 中生成。从互联网访问请在前面加 HTTPS。 |

<a id="treasury-and-taxes"></a>
## 国库与税收

**国库** —— 税、手续费和损失不会消失，而是进入这里；奖金和贷款可以从中支付。`/treasury` —— 查看；管理员：`give`、`take`、`add`。

文件: `economy/treasury.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `treasury.enabled` | `true` | 开/关。 |
| `treasury.command` / `aliases` | `treasury` / `[]` | 命令名和别名。 |
| `treasury.collect.<来源>` | `true` | 哪些钱进国库：`pay-tax`、`exchange-fee`、`wealth-tax`、`inactive-tax`、`loans`、`lottery`、`bounty`、`coinflip`、`casino`、`death`、`shop`、`subscriptions`、`map-transfer`、`realty`、`income-tax`、`insurance`、`private-blocks`。`false` —— 这些钱直接离开经济。 |

**财富税** —— 每 `interval-hours` 小时对超过 `threshold` 的部分收取百分比。例：门槛 1 000 000、0.5%、余额 3 000 000 → 税 10 000。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `wealth-tax.enabled` | `false` | 开/关。 |
| `wealth-tax.interval-hours` | `24` | 频率。 |
| `wealth-tax.threshold` | `1000000` | 低于此的钱从不征税。 |
| `wealth-tax.percent` | `0.5` | 超出门槛部分的百分比。 |
| `wealth-tax.currencies` / `maps` | `[]` | 只对这些货币 / 地图（空 —— 全部）。 |
| `wealth-tax.exempt-players` | `[]` | 永不征税的玩家名（以及权限 `ibeconomy.tax.exempt`）。 |

**不活跃税** —— 超过 `after-days` 天未上线的玩家每 `interval-hours` 小时损失一定百分比；他们的钱回到经济中。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `inactive-tax.enabled` | `false` | 开/关。 |
| `inactive-tax.after-days` | `60` | 未上线天数。 |
| `inactive-tax.interval-hours` | `24` | 频率。 |
| `inactive-tax.percent` | `5` | 余额百分比。 |
| `inactive-tax.min-balance` | `1000` | 永不低于此值。 |
| `inactive-tax.currencies` / `maps` | `[]` | 只对这些（空 —— 全部）。 |

<a id="loans-deposits-undo-stats"></a>
## 贷款、定期存款、撤销、统计

**服务器贷款** —— `/loan take <金额>`、`/loan repay [金额|all]`。

文件: `economy/loans.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `loans.enabled` | `true` | 开/关。 |
| `loans.command` / `aliases` | `loan` / `[credit]` | 命令。 |
| `loans.currency` | `""` | 货币。 |
| `loans.min-amount` / `max-amount` | `100` / `5000` | 贷款大小。 |
| `loans.max-by-bank-level.<等级>` | `2: 10000`、`3: 25000` | 银行等级越高，可贷越多。 |
| `loans.interest-percent` | `10` | 欠款 = 金额 + 此百分比。 |
| `loans.term-days` | `7` | 还款天数。 |
| `loans.min-playtime-hours` | `5` | 借款所需游戏小时数。 |
| `loans.from-treasury` | `false` | `true` —— 贷款从国库发放（国库空 —— 无贷款）。 |
| `loans.overdue.fine-percent` | `5` | 逾期一次性罚款。 |
| `loans.overdue.block-transfers` | `true` | 逾期者不能 `/pay`，也不能开钞票。 |
| `loans.overdue.auto-collect` | `true` | 自动从余额扣还欠款。 |

**定期存款** —— `/termdeposit open <方案> <金额>`：钱锁定若干天后连本带息返还；提前 `close <id>` —— 没有利息。

文件: `economy/term-deposits.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `term-deposits.enabled` | `true` | 开/关。 |
| `term-deposits.command` / `aliases` | `termdeposit` / `[term]` | 命令。 |
| `term-deposits.currency` | `""` | 货币。 |
| `term-deposits.max-active` | `3` | 每名玩家同时存款数。 |
| `term-deposits.interest-from-treasury` | `false` | `true` —— 利息由国库支付（不足则无利息）。 |
| `term-deposits.plans.<方案>.days / percent / min / max` | `week: 7 / 3 / 1000 / 100000`、`month: 30 / 15 / 5000 / 500000` | 方案：期限、利率、最小和最大金额。可自行添加。 |
| `undo.enabled` | `true` | `/eco undo <id>` 撤销 `/eco history` 中的操作；转账退回给付款人。 |
| `stats.enabled` | `true` | `/eco stats [天数]` 和网页面板统计页：钱的产生与流出。 |
| `stats.keep-days` | `200` | 每日快照保留天数。 |

<a id="pvp-and-games"></a>
## 死亡损失、悬赏、每日奖励、彩票、抛硬币

**死亡损失** —— 玩家死亡时失去部分余额（仅在列出的地图）。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `death-loss.enabled` | `false` | 开/关。 |
| `death-loss.maps` | `[anarchy]` | 生效地图。 |
| `death-loss.only-pvp` | `true` | 只在被玩家杀死时。 |
| `death-loss.percent` | `10` | 余额百分比。 |
| `death-loss.max` | `0` | 上限（`0` —— 无）。 |
| `death-loss.min-balance` | `0` | 低于此值不再损失。 |
| `death-loss.to` | `killer` | 钱的去向：`killer`（凶手）、`banknote`（掉落为钞票）、`treasury`（国库）、`none`（消失）。 |
| `death-loss.no-killer` | `banknote` | 非玩家致死时同理（`only-pvp: false`）。 |

不受影响：`ibeconomy.deathloss.exempt`；保险可以抵消损失。

**悬赏** —— `/bounty set <玩家> <金额>`；杀死目标即可领取。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `bounty.enabled` | `true` | 开/关。 |
| `bounty.command` / `aliases` | `bounty` / `[hunt]` | 命令。 |
| `bounty.currency` | `""` | 货币。 |
| `bounty.min` / `max` | `100` / `0` | 限额（`0` —— 无上限）。 |
| `bounty.fee-percent` | `5` | 发布时的手续费（进入国库）。 |
| `bounty.expire-days` | `7` | 无人领取的悬赏退回给发布者。 |
| `bounty.maps` | `[]` | 只在这些地图。 |
| `bounty.disabled-maps` | `[hub]` | 不能在这些地图悬赏（大厅）；悬赏在发布它的地图领取。 |
| `bounty.menu` | `true` | `/bounty list` 以菜单显示。 |
| `bounty.discord` | `true` | 在 Discord 公告。 |

**每日奖励** —— `/daily`。

文件: `game/daily.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `daily.enabled` | `true` | 开/关。 |
| `daily.command` / `aliases` | `daily` / `[reward]` | 命令。 |
| `daily.currency` | `""` | 货币。 |
| `daily.amount` | `100` | 基础奖励。 |
| `daily.streak-bonus` | `50` | 每连续一天的额外奖励。 |
| `daily.max-streak` | `7` | 连续天数到此不再增长。 |
| `daily.cooldown-hours` | `20` | 两次奖励间隔小时数。 |
| `daily.reset-after-hours` | `48` | 超过此时间未领，连续天数重新开始。 |
| `daily.multipliers.<权限>` | `ibeconomy.daily.vip: 1.5`、`ibeconomy.daily.premium: 2` | 按权限的倍数；取最大者。任意权限名都可以。 |
| `daily.disabled-maps` | `[]` | 那里没有 `/daily`。 |
| `daily.remind-on-join` | `true` | 进服时提醒奖励已可领取。 |
| `daily.hub-maps` | `[hub, lobby, spawn]` | 在大厅中 `/daily` 显示地图按钮，由玩家选择。 |
| `daily.reward-maps` | `[]` | 奖励可以发往的地图（空 —— 全部）。`/daily <地图>` —— 直接发往该地图。 |
| `daily.choose-map` | `true` | `false` —— 显示"此处不可用"而不是按钮。 |

**彩票** —— `/lottery buy [数量]`。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `lottery.enabled` | `true` | 开/关。 |
| `lottery.command` / `aliases` | `lottery` / `[lotto]` | 命令。 |
| `lottery.currency` | `""` | 货币。 |
| `lottery.ticket-price` | `100` | 彩票价格。 |
| `lottery.max-tickets` | `10` | 每人每期彩票数。 |
| `lottery.draw-every-hours` | `24` | 开奖频率。 |
| `lottery.treasury-percent` | `10` | 奖池中归国库的部分。 |
| `lottery.min-players` | `2` | 人数不足 —— 奖池滚存。 |
| `lottery.broadcast` / `discord` | `true` | 公布中奖者。 |

**抛硬币** —— 1.3.3 起移入[赌场](#casino)（`casino.coinflip`）；旧的 `coinflip:` 部分会自动迁移。

<a id="selling-and-shops"></a>
## 出售、捐赠商店、订阅、硬币、公会

**卖给服务器** —— `/sell hand|all|<物品>`、`/worth [物品]`。价格在 `shops/prices.yml` 中。

文件: `shops/sell.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `sell.enabled` | `true` | 开/关（`[SellAll]` 告示牌仍使用价格）。 |
| `sell.command` / `aliases` | `sell` / `[]` | 命令。 |
| `sell.worth-command` | `worth` | 查价命令的名称（空 —— 无）。 |
| `sell.currency` | `""` | 货币。 |
| `sell.daily-limit` | `50000` | 玩家每天通过出售能赚的钱（`0` —— 不限）。 |
| `sell.plain-items-only` | `true` | 不收购改过名或附魔的物品。 |
| `sell.damaged-items` | `scaled` | 1.4.8：磨损的工具和盔甲：`scaled` —— 价格 × 剩余耐久，`full` —— 全价，`none` —— 不收购。 |
| `sell.disabled-maps` | `[]` | 那里不能出售。 |
| `sell.floating.enabled` | `false` | 浮动价格：卖得越多价格越低。 |
| `sell.floating.step` | `640` | 每卖出这么多件…… |
| `sell.floating.drop-percent` | `5` | ……价格下降此百分比…… |
| `sell.floating.min-percent` | `30` | ……但不低于基础价格的此百分比。 |
| `sell.floating.recover-percent-per-hour` | `10` | 价格每小时回升。 |

**捐赠商店** —— `/donateshop`，来自 `shops/shop.yml` 的菜单，执行控制台命令。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `donation-shop.enabled` | `true` | 开/关。 |
| `donation-shop.command` / `aliases` | `donateshop` / `[dshop]` | 命令。 |
| `donation-shop.currency` | `rubies` | 商品默认货币。 |
| `donation-shop.disabled-maps` | `[hub]` | 不打开 `shops.default` 的地图（地图自己的分区，如 `shops.hub`，仍然可用）。 |

**订阅** —— 定期付款：领地税、VIP 费用，什么都行。`/subscriptions` —— 查看扣什么、何时扣。

文件: `economy/subscriptions.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `subscriptions.enabled` | `false` | 开/关。 |
| `subscriptions.command` / `aliases` | `subscriptions` / `[subs]` | 命令。 |
| `list.<id>.enabled` | `true` / `false` | 1.4.4：`false` —— 该付款关闭（示例默认关闭）。 |
| `list.<id>.name` | `"{t:sub-name-vip}"` | 给玩家看的名称。 `{t:键}` —— 玩家语言的 lang 文本（`{t:sub-name-privat-tax}` —— “领地税”）。 |
| `list.<id>.permission` | `group.vip` | 谁付费（拥有此权限的玩家）。 留空 —— 所有人。 |
| `list.<id>.currency` | `""` | 货币。 |
| `list.<id>.amount` | `1000` | 固定金额。 |
| `list.<id>.unit-placeholder` | `""` / `%ibeco_privat_count%` | 占位符中的数字：`%ibeco_privat_count%` —— 玩家的方块领地数（无需 PlaceholderAPI），或 PlaceholderAPI 的（`%griefprevention_claims%`）。 |
| `list.<id>.per-unit` | `0` / `50` | ……每单位收这么多。 |
| `list.<id>.every-days` | `30` | 频率。 |
| `list.<id>.to` | `treasury` | `treasury` 或 `none`。 |
| `list.<id>.retry-hours` | `24` | 钱不够 —— 隔这么久再试。 |
| `list.<id>.maps` | `[]` | 1.4.3：从哪张地图的余额扣款（例如 `[survival]` —— 领地所在地图），无论玩家在哪。留空 —— 玩家当前所在地图，但大厅（`no-income-maps`）里永不扣款，也不显示“未支付”，等玩家进入地图后再扣。 |
| `list.<id>.on-success` / `on-fail` | `[]` / 命令 | 付款后 / 玩家付不起时的控制台命令（例如撤销头衔）。 |

**硬币** —— `/coins withdraw <金额>` 发放硬币物品，`/coins deposit [hand|all]` 收回。服务器统计已发放的硬币，所以复制品会被拒绝。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `coins.enabled` | `true` | 开/关。 |
| `coins.command` / `aliases` | `coins` / `[coin]` | 命令。 |
| `coins.currency` | `""` | 货币。 |
| `coins.name` | `"&6Coin %value%"` | 物品名称。 |
| `coins.same-map-only` | `true` | 只能在取出的地图存回。 |
| `coins.right-click-deposit` | `true` | 右键硬币即可存入。 |
| `coins.denominations.<面值>` | `1: GOLD_NUGGET`、`10: GOLD_INGOT`、`100: GOLD_BLOCK` | 面值 → 物品。 |

**公会银行** —— `/clanbank`，通过 PlaceholderAPI 与任何公会插件配合。

文件: `clans/clan-system.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `clan-system.enabled / provider / other-plugins / command / aliases / chat-command / admin-command / ally-command` | `true / auto / [SimpleClans, …] / clan / [clans] / cc / clanadmin / ac` | 自带公会：开关，自带或其他插件（`auto`、`own`、`other`），其他公会插件列表，命令。其余公会设置在 `clans/clans.yml`。 [→](GUIDE.zh.md#clan-system) |
| `clan-system.base / tasks / boosters / salaries / alliances / wars / points: enabled` | `true` | 公会各部分的开关：基地、任务、增益、工资、联盟、战争、据点。 [→](GUIDE.zh.md#clan-153) |
| `clans/clans.yml`: `create`, `disabled-maps`, `rejoin-hours`, `novice-days`, `invite-hours`, `roles`, `levels`, `xp`, `bank`, `vault`, `home`, `chat`, `friendly-fire`, `tag`, `tag-styles`, `rubies`, `wipe`, `inactive`, `base`, `tasks`, `boosters`, `salaries`, `alliances`, `wars`, `points`, `fame` | | 每项设置都在文件内有说明. [→](GUIDE.zh.md#clan-system) |
| `clans.enabled` | `true` | 开/关。 |
| `clans.command` / `aliases` | `clanbank` / `[cbank]` | 命令。 |
| `clans.currency` | `""` | 货币。 |
| `clans.clan-placeholder` | `%simpleclans_clan_tag%` | 给出公会名称（Towny：`%townyadvanced_town%`）。 |
| `clans.leader-placeholder` | `%simpleclans_is_leader%` | 判断玩家是否为首领（Towny：`%townyadvanced_is_mayor%`）。 |
| `clans.leader-values` | `["yes", "true"]` | 表示"首领"的值。只有首领能取钱。 |
| `clans.show-in-top` | `false` | 公会银行显示在排行榜中。 |
| `clans.tax.enabled / amount / every-days` | `false / 100 / 7` | 成员定期向公会银行付款。 |

<a id="bot-notifications-trade"></a>
## Discord 机器人、通知、限额、捐赠、付款菜单、交易

文件: `shops/donations.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `discord-bot.enabled` | `false` | Discord 中的 `!balance [玩家]` 和 `!top [货币]`（需要 DiscordSRV；用 `/discord link` 绑定账号）。 |
| `discord-bot.prefix` | `!` | 命令前缀。 |
| `discord-bot.channels` | `[]` | 机器人回复的频道 id（空 —— 全部）。 |
| `discord-bot.top-map` | `default` | `!top` 显示的地图：一个、一组或 `all`。 |
| `discord-bot.top-size` | `10` | `!top` 中的名次数。 |
| `discord-bot.commands.balance / top` | `balance / top` | 机器人命令名称。 |
| `notifications.enabled` | `true` | 收到钱时在快捷栏上方显示"+500$"并播放声音。 |
| `notifications.actionbar` | `true` | 在动作栏显示。 |
| `notifications.sound` | `entity.experience_orb.pickup` | 声音（空 —— 无）。 |
| `notifications.volume` / `pitch` | `0.6` / `1.4` | 音量和音调。 |
| `notifications.income-only` | `true` | 只提示收入。 |
| `notifications.min-amount` | `0` | 更小的金额不提示。 |
| `notifications.types` | `[]` | 只提示这些操作类型（空 —— 全部）。 |
| `pay-limit.enabled` | `true` | 每日 `/pay` 限额（防止出售游戏币）。 |
| `pay-limit.limits.<货币>` | `dollars: 100000`、`rubies: 500` | 每日限额。不限：`ibeconomy.bypass.paylimit`。 |
| `donations.enabled` | `true` | 供捐赠商店（Tebex、EasyDonate）使用的 `ibtopup <玩家> <金额> <支付id>`。同一支付 id 绝不发放两次。 |
| `donations.command` / `aliases` | `ibtopup` / `[ibdonate]` | 命令。 |
| `donations.console-only` | `true` | 只有控制台/RCON 能执行；`false` —— 拥有 `ibeconomy.topup` 的玩家也可以。 |
| `donations.currency` | `rubies` | 捐赠货币。 |
| `donations.broadcast` | `false` | 在聊天中公告充值。 |
| `donations.bonus` | `{}` | 充值奖励：`1000: 10` —— 满 1000 加 10%。 |
| `pay-menu.enabled` | `true` | 不带参数的 `/pay` 打开玩家头像菜单 → 金额 → 确认。 |
| `pay-menu.amounts` | `[10, 100, 1000, 10000, 100000]` | 金额按钮；"其他金额"在聊天中输入。 |
| `pay-menu.all-currencies` | `true` | 切换货币的按钮。 |
| `pay-menu.hide-vanished` | `true` | 隐藏隐身的管理员。 |
| `trade.enabled` | `true` | `/trade <玩家>` —— 安全的物品和金钱交易窗口；双方都要确认。 |
| `trade.command` / `aliases` | `trade` / `[ibtrade]` | 命令。 |
| `trade.max-distance` | `32` | 双方必须多近（`0` —— 同一地图任意位置）。 |
| `trade.same-map` | `true` | 仅限同一地图交易：即使 `max-distance: 0`，物品和金钱也不会跨地图。 |
| `trade.currency` | `""` | 货币。 |
| `trade.money-buttons` | `[100, 1000, 10000]` | "+金额"按钮。 |

<a id="signs-holograms-greeting"></a>
## 告示牌、全息图、公开排行榜、欢迎信息、更新

**告示牌。** 第 1 行是标签。`[Buy]` —— 从服务器购买，`[Sell]` —— 卖给服务器（由管理员创建）。箱子上的 `[Trade]` —— 玩家商店。`[SellAll]` —— 按 `shops/prices.yml` 价格卖出整个背包。第 2 行 —— 数量，第 3 行 —— 物品（`hand` —— 手中物品），第 4 行 —— 价格（`100`、`100 rubies`，`[Trade]` 写 `B 100 : S 60`）。

文件: `shops/signs.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `signs.enabled` | `true` | 开/关。 |
| `signs.currency` | `""` | 默认货币。 |
| `signs.tags.buy / sell / trade / sellall` | `[Buy] / [Sell] / [Trade] / [SellAll]` | 第 1 行写的标签。 |
| `signs.colors.*` | `&1` | 标签颜色。 |

**全息图** — 内置（TextDisplay，1.19.4+）。`/ibholo create [名称] <模板> [参数]`、`templates`、`set`、`text`、`move`、`delete`、`list`、`refresh`。模板、文字、颜色和动画在 `holograms/holograms-templates.yml` 中（文件内说明每个选项）；已放置的全息图在 `holograms/holograms.yml` 中。

文件: `holograms/holograms-settings.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `holograms.enabled` | `true` | 开/关。 |
| `holograms.command` / `aliases` | `ibholo` / `[ibhologram]` | 命令。 |
| `holograms.size` | `10` | 新榜单的名次数（`/ibholo set <名称> size` 修改单个）。 |
| `holograms.animations` | `true` | 所有全息图的动画（单个：`/ibholo set <名称> animation on/off`）。 |
| `holograms.animation-ticks` | `2` | 帧速：`2` — 每秒 10 帧，数值越大越慢。 |
| `holograms.clicks` | `true` | 全息图和按钮的点击。 |
| `holograms.click-cooldown-ms` | `600` | 同一玩家两次点击的间隔。 |
| `holograms.view-distance` | `48` | 在多远距离内更新全息图并显示个人全息图。 |
| `holograms.height` | `1.2` | 新全息图放在脚下上方多少格。 |
| `holograms.separator` | `"&8&m       …"` | 模板中的 `{line}` 分隔线。 |
| `holograms.earn-types` | `[DEPOSIT, REWARD, SELL, ...]` | `week` 和 `day` 统计哪些操作为收入。加入 `PAY_IN` 可把转账也算进去。 |
| `holograms/holograms-templates.yml`：`background-mode` · `line-spacing` | `block` · `0.1` | 1.4.1：`block` —— 文字下一个背景，`lines` —— 每行一条，`none` —— 无背景；条间距以行的比例计。`padding-top`/`padding-bottom` 可用小数（0.5）。单个全息图：`/ibholo set <名称> background-mode|line-spacing|padding-top <值>`。[自定义全息图](GUIDE.zh.md#holograms)。 |

**公开排行榜** —— 给玩家看的网页：总榜、周榜、日榜。无需登录。

文件: `holograms/public-top.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `public-top.enabled` | `true` | 开/关。 |
| `public-top.bind` / `port` | `0.0.0.0` / `8156` | 地址和端口。 |
| `public-top.title` | `""` | 页面标题（空 —— 使用 `lang/` 中的标准标题）。 |
| `public-top.language` | `""` | 页面语言（空 —— 使用 `language`）。 |
| `public-top.size` | `25` | 显示的名次数。 |
| `public-top.currencies` / `maps` | `[]` | 显示哪些（空 —— 全部）。 |
| `public-top.head-url` | `https://mc-heads.net/avatar/{name}/32` | 头像图片（空 —— 无）。 |
| `public-top.head-source` | `skin` | `skin`——使用服务器上玩家的皮肤头像（CMI、SkinsRestorer，离线模式也可用；页面自行提供 `/head/<uuid>.png`）；`url`——与以前一样只用 `head-url`。1.4.5。 |
| `public-top.accent-color` | `#f2c14e` | 页面主色。 |
| `public-top.refresh-seconds` / `cache-seconds` | `60` / `60` | 数据刷新频率。 |

**进服欢迎** —— 用方块画的头像，以及每张地图的钱、银行、排名、贷款、每日奖励和按钮。测试：`/ibe welcome [玩家]`。

文件: `admin/join-message.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `join-message.enabled` | `true` | 开/关。 |
| `join-message.delay-ticks` | `20` | 进服后的延迟（20 tick = 1 秒）。 |
| `join-message.wait-for-login` | `true` | 配合 AuthMe —— 在 `/login` 后显示。 |
| `join-message.cmi-hint` | `true` | 若 CMI 也发欢迎信息，在控制台提示。 |
| `join-message.head.enabled` / `url` | `true` / `mc-heads.net/avatar/{name}/8` | 8×8 头像。 |
| `join-message.head.wait-seconds` | `5` | 进入欢迎语前等待玩家皮肤的秒数（皮肤插件通常在进入后 1–3 秒应用）。1.4.5。 |
| `join-message.maps` | `[]` | 显示的地图（空 —— 全部）。 |
| `join-message.hide-maps` | `[hub, lobby, spawn]` | 永不显示。 |
| `join-message.chat-width` | `320` | 聊天宽度（像素）：过长的欢迎行会换行并保持在头像右侧。 |
| `join-message.hide-empty-maps` | `false` | 跳过没有钱的地图。 |
| `join-message.show.balances / bank / top / loan / daily / buttons` | `true` | 显示哪些行。 |
| `join-message.buttons.bank / daily / history` | `/bank`、`/daily`、`/history` | 按钮命令（空 —— 无按钮）。 |
| `join-message.extra-lines` | `[]` | 自定义行（颜色和占位符可用）。 |

**更新检查** —— 查找新版本并通知管理员（`ibeconomy.update.notify`）。不会自动安装任何东西。`/ibe update` 立即检查。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `update-check.enabled` | `true` | 开/关。 |
| `update-check.notify-admins` | `true` | 管理员进服时通知。 |
| `update-check.interval-seconds` | `3600` | 频率（至少 60）。 |
| `update-check.source` | `auto` | `auto` —— 先 Spigot 后 GitHub；`spigot`；`github`。 |
| `update-check.github-fallback` | `true` | Spigot 无响应时使用 GitHub。 |
| `update-check.spigot-resource-id` | `141083` | Spigot 上的插件页面。 |
| `metrics` | `true` | 匿名 [bStats](https://bstats.org) 统计：服务器数量、在线人数、版本、国家。1.5.4 起还包括：本周使用的功能、关闭和开启了哪些功能、语言、地图和货币数量、存储类型、相邻插件，以及玩家、公会、全息图、商人和操作的总数。只有数字和功能名称：不含 IP、昵称、服务器/地图/货币名称和金额。关闭：此处设 `false`，或在 `plugins/bStats/config.yml` 中设 `enabled: false`。 |

<a id="command-names"></a>
## 命令名称

`commands` 用于重命名主要命令。每个都有 `enabled`、`name`、`aliases`；`enabled: false` —— 不注册该命令。需要重启。

文件: `economy/bank.yml`

| 命令 | 默认名称 | 默认别名 |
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

`commands.override-other-plugins: true` —— 即使 CMI 或 EssentialsX 已注册这些名称也接管。其他功能的 `command` 和 `aliases` 在各自的部分中。

<a id="seasons-maps-realty"></a>
## 赛季、地图间转钱、区域商店

文件: `economy/map-transfer.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `seasons.enabled` | `true` | 清空地图前（`/ibe reset`）把该地图的排行榜保存为赛季；`/halloffame <地图> [n]`。 |
| `seasons.command` / `aliases` | `halloffame` / `[hof, seasons]` | 命令。 |
| `seasons.keep-top` | `10` | 保存的名次数。 |
| `seasons.backup-before-wipe` | `true` | 每次清空前完整备份余额。 |
| `map-transfer.enabled` | `true` | `/mapmoney <目标> <金额>` —— 把自己的钱转到另一张地图，收手续费。 |
| `map-transfer.command` / `aliases` | `mapmoney` / `[movemoney]` | 命令。 |
| `map-transfer.currency` | `""` | 货币。 |
| `map-transfer.no-return` | `true` | 无政府 → 生存之后，永远不能生存 → 无政府（防止来回倒腾）。 |
| `map-transfer.once` | `false` | 每条路线只能用一次。 |
| `map-transfer.min` | `100` | 最小金额。 |
| `map-transfer.daily-limit` | `0` | 每日（`0` —— 不限）。 |
| `map-transfer.routes` | `[]` | 允许的路线：`- {from: anarchy, to: survival, fee-percent: 30}`；`*` —— 任意地图。没有路线 —— 不允许。 |

**区域商店**（需要 WorldGuard 7）。先创建区域（`/rg define house1`），再 `/realty add house1 sale 50000` 或 `rent 5000 7`。

文件: `land/realty.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `realty.enabled` | `true` | 开/关。 |
| `realty.command` / `aliases` | `realty` / `[estate, houses]` | 命令。 |
| `realty.currency` | `""` | 默认货币。 |
| `realty.max-owned` | `3` | 每名玩家的区域数（`0` —— 不限；`ibeconomy.realty.unlimited`）。 |
| `realty.sell-back-percent` | `50` | `/realty sell` 退还此百分比。 |
| `realty.warn-hours` | `24` | 租期结束前提醒。 |
| `realty.confirm-menu` | `true` | 在菜单中确认购买。 |
| `realty.label.enabled` | `true` | 房屋侧面的“出售”标牌。 |
| `realty.label.new-houses` | `true` | 新房屋是否获得。 |
| `realty.label.sides` | `[north, south, east, west]` | 在哪些侧面。 |
| `realty.label.height` | `1.2` | 标牌底部离地面的高度（方块）。 |
| `realty.label.template` | `house` | 来自 `holograms-templates.yml` 的模板。 |
| `realty.cleanup.command-days` | `180` | `/realty cleanup` 不写天数时的默认值。 |
| `realty.cleanup.min-days` | `180` | 不能更少（半年）。 |
| `realty.cleanup.refund-percent` | `75` | 1.4.4：因不活跃收回房屋时退还房主的价格百分比（`0` —— 不退）。 |
| `realty.cleanup.auto` | `false` | 1.4.4：每天收回 `auto-days` 天未上线房主的房屋。 |
| `realty.cleanup.auto-days` | `365` | 自动清理期限（一年）。[原理](GUIDE.zh.md#realty-cleanup)。 |

<a id="earnings-and-mines"></a>
## 收入与矿场

**收入** —— 击杀怪物和挖矿得钱，每分钟结算一次。

文件: `economy/earnings.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `earnings.enabled` | `true` | 开/关。 |
| `earnings.currency` | `""` | 货币。 |
| `earnings.maps` / `disabled-maps` | `[]` / `[survival]` | 在哪里给钱 / 哪里永远不给。 |
| `earnings.ores-only-in-mines` | `false` | 矿石只在矿场内给钱。 |
| `earnings.action-bar` | `true` | 显示"+金额"。 |
| `earnings.vip-bonus-percent` | `0` | `ibeconomy.earn.vip` 的额外加成。 |
| `earnings.chunk-kill-limit` | `30` | 每个区块每个窗口内给钱的怪物数 —— 刷怪塔很快不再给钱。`0` —— 不限。 |
| `earnings.chunk-window-minutes` | `10` | 窗口时长。 |
| `earnings.anti-abuse.no-spawner-mobs` | `true` | 刷怪笼、刷怪蛋、繁殖的怪物、傀儡、分裂的史莱姆不给钱。 |
| `earnings.anti-abuse.no-placed-blocks` | `true` | 玩家放置的方块不给钱。 |
| `earnings.anti-abuse.no-silk-touch` | `true` | 精准采集不给钱。 |
| `earnings.anti-abuse.hourly-cap` | `2000` | 每小时最多能赚多少（`0` —— 无上限）。 |
| `earnings.mobs.<怪物>` | `ZOMBIE: 2`、`ENDERMAN: 5`…… | 每只怪物的钱。 |
| `earnings.ores.<方块>` | `DIAMOND_ORE: 15`…… | 每块矿石的钱。 |

**矿场** —— 会自动重新填满矿石的区域。用 `/ibmine wand`（或 WorldEdit，或 `pos1`/`pos2`）选区，然后 `/ibmine create <名称> [方块|copy]`。

文件: `game/mines-settings.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `mines.enabled` | `true` | 开/关。 |
| `mines.command` / `aliases` | `ibmine` / `[mine]` | 命令。 |
| `mines.default-blocks` | `{STONE: 60, COAL_ORE: 20, IRON_ORE: 15, GOLD_ORE: 5, DIAMOND_ORE: 3}` | `/ibmine create <名称>` 的混合（方块: 权重）。 |
| `mines.wand-item` | `GOLDEN_AXE` | 选区斧。 |
| `mines.auto-pickup` | `true` | 掉落物直接进入破坏者的背包；放不下的留在地上，只有他能捡。 |
| `mines.auto-pickup-exp` | `true` | 矿石经验也直接给他。 |
| `mines.open-in-regions` | `true` | 在其他 WorldGuard 区域（大厅、出生点）内的新矿场只允许玩家在矿场内破坏方块 |

`game/mines.yml` 中的每个矿场：`world`、`min`、`max`、`blocks`、`interval-minutes`（`0` —— 无定时）、`reset-percent`（挖掉这么多时重新填满）。

<a id="more-features"></a>
## 所得税、目标、推荐、保险、玩家借贷、小号防护、兑换码、Bedrock

| 设置 | 默认值 | 作用 |
|---|---|---|
| `income-tax.enabled` | `false` | 收入的一部分进入国库。 |
| `income-tax.currency` | `""` | 货币。 |
| `income-tax.percent` | `5` | 百分比。 |
| `income-tax.min-income` | `0` | 更小的收入不征税。 |
| `income-tax.types` | `[EARN, SELL, SIGN_SELL]` | 征税的收入：还有 `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, CASINO_WIN, HOUSE_WIN, INTEREST`。 |
| `income-tax.disabled-maps` | `[]` | 那里不征税。 |
| `server-goals.enabled` | `true` | 玩家一起凑钱：`/goal give <目标> <金额>`；达成后执行你的命令。 |
| `server-goals.command` / `aliases` | `goal` / `[goals, crowdfund]` | 命令。 |
| `server-goals.announce-from` | `1000` | 达到此金额的捐献会公告（`0` —— 从不）。 |
| `server-goals.goals.<id>` | `{}` | `name`、`currency`、`target`、`commands`。也可在游戏中创建：`/goal create`。 |
| `referrals.enabled` | `true` | 新玩家输入 `/referral <邀请人>`；游戏一段时间后双方都得到奖励。 |
| `referrals.command` / `aliases` | `referral` / `[ref, invitedby]` | 命令。 |
| `referrals.currency` | `""` | 货币。 |
| `referrals.claim-within-minutes` | `60` | 新玩家必须在这段游戏时间内填写邀请人。 |
| `referrals.required-minutes` | `120` | 发放奖励前需要的游戏时间。 |
| `referrals.reward-referrer` / `reward-invitee` | `500` / `250` | 奖励。 |
| `referrals.max-per-player` | `20` | 每名玩家计入的邀请数。 |
| `referrals.block-same-ip` | `true` | 不能邀请自己的小号。 |
| `referrals.commands` | `[]` | 命令（`%player%` —— 新玩家，`%inviter%`）。 |
| `insurance.enabled` | `true` | `/insurance buy <天数>` —— 投保期间死亡不丢钱。 |
| `insurance.command` / `aliases` | `insurance` / `[insure]` | 命令。 |
| `insurance.currency` | `""` | 货币。 |
| `insurance.price-per-day` | `100` | 价格。 |
| `insurance.max-days` | `30` | 最长保期。 |
| `insurance.cover-percent` | `100` | 损失的赔付比例。 |
| `player-loans.enabled` | `true` | `/lend <玩家> <金额> <利率> <天数>` —— 玩家之间借贷。 |
| `player-loans.command` / `aliases` | `lend` / `[p2ploan]` | 命令。 |
| `player-loans.currency` | `""` | 货币。 |
| `player-loans.max-active-per-borrower` | `3` | 每名借款人同时借款数。 |
| `player-loans.max-percent` / `max-days` | `30` / `14` | 借款要约的上限。 |
| `player-loans.min-amount` / `max-amount` | `10` / `0` | 金额限制（`0` —— 无）。 |
| `player-loans.overdue-blocks-transfers` | `true` | 逾期借款人还清前不能转出钱。 |
| `alt-protection.enabled` | `true` | 检查同一 IP 玩家之间的转账。 |
| `alt-protection.mode` | `notify` | `notify` —— 放行并通知管理员；`block` —— 拒绝。 |
| `alt-protection.remember-ips` | `5` | 每名玩家记住的最近 IP 数。 |
| `alt-protection.checks` | `[pay, trade, lend, referral]` | 检查哪些操作。不检查：`ibeconomy.alts.bypass`。 |
| `promo-codes.enabled` | `true` | `/promo <代码>`。 |
| `promo-codes.command` / `aliases` | `promo` / `[promocode]` | 命令。 |
| `promo-codes.codes.<代码>` | `{}` | `amount`、`currency`、`uses`（`0` —— 不限）、`per-player`、`expires`（`YYYY-MM-DD`）、`permission`、`commands`。 |
| `bedrock-menus.enabled` | `true` | Bedrock 玩家（Geyser + Floodgate）看到表单而不是箱子菜单。 |
| `bedrock-menus.max-buttons` | `54` | 每个表单的按钮数。 |

<a id="top-rewards"></a>
## 排行榜奖励

给某一时期最好的玩家发奖，每张地图单独计算。

文件: `holograms/top-rewards.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `top-rewards.enabled` | `true` | 开/关。 |
| `top-rewards.command` / `aliases` | `toprewards` / `[topprizes]` | 命令。 |
| `top-rewards.currency` | `""` | 货币。 |
| `top-rewards.by` | `earned` | `earned` —— 该时期赚得最多的人（转账不算）；`balance` —— 期末钱最多的人。 |
| `top-rewards.from-treasury` | `true` | 奖金从国库出；不够时奖金缩减（`/treasury add`）。`false` —— 新产生的钱。 |
| `top-rewards.maps` / `skip-maps` | `[]` / `[hub]` | 哪些地图（空 —— 全部）/ 跳过哪些。 |
| `top-rewards.broadcast` / `discord` | `true` | 公布获奖者。 |
| `periods.<名称>.enabled` | `true` | 时期开/关（`week`、`month` 或自定义）。 |
| `periods.<名称>.days` | `7` / `30` | 时长。 |
| `periods.<名称>.rewards` | `[5000, 3000, 1000]` / `[15000, 9000, 3000]` | 第 1、2、3……名的奖金。 |
| `periods.<名称>.commands` | `[]` | 按名次执行的命令：每个名次一个列表，`%player%`、`%place%`。 |

<a id="block-privates"></a>
## 方块领地

玩家放下领地方块，周围就会出现一个 WorldGuard 区域（需要 WorldGuard 7）。每张地图在 `maps` 中有自己的设置。命令：`/privat`、`/phome`。

文件: `land/private-blocks.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `private-blocks.enabled` | `true` | 开/关。 |
| `private-blocks.command` / `aliases` | `privat` / `[privates]` | 命令。 |
| `private-blocks.home-command-enabled` | `true` | `/phome` 开/关。 |
| `private-blocks.home-command` / `home-aliases` | `phome` / `[privathome]` | 传送命令。 |
| `private-blocks.cleanup.command-days` | `180` | 1.4.4：`/privat cleanup` 不写天数时的默认值。 |
| `private-blocks.cleanup.auto` | `false` | 1.4.4：每天删除 `auto-days` 天未上线玩家的领地。 |
| `private-blocks.cleanup.auto-days` | `365` | 自动清理期限（一年）。[原理](GUIDE.zh.md#privat-cleanup)。 |
| `maps.<地图>` | `anarchy`、`survival` | 一张领地地图，名称随意。复制一个块即可再加一张地图。 |

### `size` 和 `height` 如何计算

领地方块是中心。区域向各个方向延伸相同的格数：

- **宽和长** —— `size`。方块本身加上每侧 `(size − 1) / 2` 格：`size: 5` 就是 2 + 1 + 2 = 5 格。请用奇数（5、7、11……），让方块正好位于中间。
- **高度** —— 从方块**向下** `height` 格，加上方块本身这一层，再**向上** `height` 格。总高度 = `height` + 1 + `height`。
- **立方体**（无政府）需要 `height = (size − 1) / 2`：

| 种类 | `size` | `height` | 下 + 方块 + 上 | 区域 |
|---|---|---|---|---|
| 铁块 | 5 | 2 | 2 + 1 + 2 = 5 | 5×5×5 |
| 金块 | 7 | 3 | 3 + 1 + 3 = 7 | 7×7×7 |
| 钻石块 | 11 | 5 | 5 + 1 + 5 = 11 | 11×11×11 |
| 绿宝石块 | 15 | 7 | 7 + 1 + 7 = 15 | 15×15×15 |
| 下界合金块 | 71 | 35 | 35 + 1 + 35 = 71 | 71×71×71 |

- **`height: 0`** —— 整个世界高度，从基岩到天空（生存的默认值）。领地永远不会高于世界。
- 任何形状都可以：`size: 11, height: 10` 是 11×11、高 21 格。
- 新的 `height` 或 `size` 只对修改之后放下的领地生效；已有的领地保持原尺寸。
- 1.2.2 把 `height: 0` 的无政府种类一次性改成了立方体。之后数值由你决定。

每张地图内的设置（无政府值 / 生存值）：

文件: `land/private-blocks.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `enabled` | `true` / `true` | 地图开/关。 |
| `worlds` | `[anarchy]` / `[survival]` | 地图的世界，名称与服务器文件夹一致（下界和末地是独立的世界）。在其他世界方块就是普通方块。 |
| `source` | `any` | `any` —— 任何这种方块都会成为领地（合成的、挖到的）；`item` —— 只有来自 `/privat give` 或 `/privat shop` 的方块。 |
| `sneak-places-normal-block` | `true` | 潜行时放下普通方块。 |
| `limit` | `3` | 每名玩家在该地图的领地数。更多：`ibeconomy.privat.limit.<n>` 或 `ibeconomy.privat.unlimited`。 |
| `max-members` | `10` | 每个领地的玩家数（`/privat add`）。 |
| `priority` | `10` | 区域优先级。给出生点和大厅 10 以上，领地就永远不会与之重叠。 |
| `allow-inside-lower-priority` | `true` | 领地可以放在优先级更低的大区域内；在那里以领地规则为准。 |
| `currency` | `""` | 商店、修复和护盾的货币。 |
| `flags` | `pvp: allow` / `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` | 每个新领地的 WorldGuard 标志。任何标志都可以（`use: deny`、`greeting: "文本"`）。 |
| `types.<种类>.block` | `IRON_BLOCK`…… | 成为领地的方块。可以添加自己的种类。 |
| `types.<种类>.name` | `""` | 给玩家看的名称（空 —— 使用 `lang/` 中的 `privat-type-<种类>`）。 |
| `types.<种类>.size` | `5 / 7 / 11 / 15 / 71` | 宽和长。 |
| `types.<种类>.height` | 无政府 `2 / 3 / 5 / 7 / 35`，生存 `0` | `0` —— 整个世界高度。`N` —— 向上 N 格、向下 N 格，见上文。新高度只对新领地生效。 |
| `types.<种类>.durability` / `max-durability` | `1 / 3` …… `5 / 8` | 初始生命 / 升级后的上限。 |
| `types.<种类>.price` | `500 / 1500 / 5000 / 15000`, netherite `20` | `/privat shop` 中的价格。 `0` — 不出售。新服务器：铁、金、钻石、绿宝石。更新后：`0`。 |
| `shop.title / rows / frame / fill` | `"" / 3 / GRAY_STAINED_GLASS_PANE / ""` | 商店窗口外观：标题、行数（`0`——按需要）、边框和填充的玻璃。方块位置——`types.<种类>.slot`。 |
| `private-blocks.choose.title / frame / fill` | `"" / GRAY_STAINED_GLASS_PANE / ""` | 大厅里选择地图的窗口：标题（留空——默认）、边框和填充的玻璃。地图的 `shop.frame` 不会影响它。 |
| `shop.group` | `""` | 写有相同词语的地图在选择时合并为一个按钮。留空——自动：`anarchy1`、`anarchy2` → anarchy。 |
| `types.<种类>.repair-price` / `upgrade-price` | `500 / 5000` …… | 每点修复价 / 每级升级价。 |
| `types.<种类>.hidden` | — | `true` —— 该种类一开始就是隐藏的。 |
| `types.<种类>.source` | `""`, netherite `item` | 方块来源：`any` — 合成的也可以，`item` — 仅限购买或发放的；留空 — 与地图的 `source` 相同。 |
| `types.<种类>.currency` | `""`, netherite `rubies` | `/privat shop` 价格的货币（`rubies` — 红宝石）；留空 — 与地图的 `currency` 相同。 |
| `damaged-by` | 无政府 `[TNT, CREEPER, END_CRYSTAL, WITHER, ...]`，生存 `[]` | 什么会扣耐久。`[]` —— 领地永久：没有爱心，菜单中没有修复和升级。 |
| `damage-radius` | `4.0` | 比此距离更近的爆炸扣 1。耐久为 0 时方块消失，领地被删除。 |
| `damage-when-cancelled` | `true` | 即使 WorldGuard 标志取消了爆炸，也照样扣耐久。 |
| `explosions-break-blocks` | `true` / `false` | TNT 会炸掉他人领地内的方块（突袭）。 |
| `raid.seconds` | `120` | 被击中后的突袭模式：不能移除、修复或开启护盾。 |
| `raid.notify` | `true` / `false` | 向领主和成员显示标题、声音和消息。 |
| `repair-delay-minutes` | `10` | 距最后一次爆炸这么久后才能修复。 |
| `shield.enabled` | `true` / `false` | 付费防突袭护盾：爆炸毫无作用。 |
| `shield.currency / price-per-hour / max-hours / cooldown-hours / options` | `"" / 2000 / 12 / 24 / [1, 3, 6, 12]` | 货币、价格、最长护盾、两次护盾的间隔、菜单选项。 |
| `hide.enabled` | `true` / `false` | 隐藏领地：只有成员能看到全息图。 |
| `hide.currency` / `price` | `rubies` / `100` | 它的价格。 |
| `effects.enabled` | `true` | 成员在自己领地内获得效果。 |
| `effects.minutes` | `60` | 购买的效果持续多久。 |
| `effects.list.<效果>` | `invisibility, resistance, haste, speed, regeneration, night_vision` | `price`、`currency`（`""` —— 金钱，`rubies`）、`level`、`types`（空 —— 所有种类）、`icon`。 |
| `enter-leave-message` | `chat` | 进出自己领地时的消息：`chat`、`actionbar`、`off`。 |
| `hologram.enabled` | `true` | 方块上方的全息图。 |
| `hologram.lines` | `[type, owner, size, durability, shield, id]` / `[type, owner, size, id]` | 行：`type, owner, size, durability`（爱心）、`shield`、`id`。只有地图启用了耐久和护盾时才显示这两行。没有 `lines` —— 自动。 |
| `hologram.height` | `1.3` | 距方块的高度。 |
| `hologram.view-range` | `0.5` | 可见距离（`1.0` ≈ 64 格）。 |
| `hologram.owner-toggle` | `true` | `/privat holo off` — 隐藏或恢复方块上方的文字. |
| `border-seconds` | `5` | 放下后显示粒子边界。 |
| `lightning-on-place` | `false` | 放下时的无害闪电。 |
| `sounds.create` / `raid` | `block.beacon.activate` / `entity.wither.spawn` | 声音。 |
| `home.enabled` | `true` | `/phome [n]`。 |
| `home.members` | `true` | 成员也能传送。 |
| `home.from-worlds` | `[]` | 从哪里可以传送（空 —— 任何地方）。 |
| `home.warmup-seconds` | `5` | 传送前需站着不动（管理员 —— 立即）。 |
| `home.cooldown-seconds` | `60` | 两次传送的间隔。 |
| `shop.enabled` | `true` | `/privat shop` —— 购买领地方块。 |
| `shop.worlds` | `[]` | 还在哪里可以打开（例如大厅）。 |
| `shop.pay-map` | `""` | 用哪张地图的钱（空 —— 玩家所在地图）。 |

<a id="traders"></a>
## 商人（NPC）

无需其他插件的自带商人：`/ibtrader create <id> [模板|生物]`。商人及商品保存在 `shops/traders.yml` —— 其中说明了每个商品设置（`buy`、`sell`、`amount`、`stock`、`restock-minutes`、`daily-limit`、`permission`、`commands`、`price-drop-percent`……）。模板位于 `shops/traders-templates.yml`：其中的名称和副标题是 `{t:trader-preset-farmer}` 这样的键，按服务器语言（`language`）显示，因此切换语言后商人会自动翻译。从 1.3.1 起，旧的 `shops/traders.yml` 会在启动时自动拆分：已放置的商人保留，自建和改过的模板移到 `shops/traders-templates.yml`，旧文件副本保存为 `shops/traders.yml.1.3.0.bak`。

文件: `shops/traders-settings.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `traders.enabled` | `true` | 开/关。 |
| `traders.command` / `aliases` | `ibtrader` / `[ibnpc, traders]` | 管理员命令。 |
| `traders.look-at-players` | `true` | 新商人会转向最近的玩家。 |
| `traders.remote-permission` | `""` | **从菜单打开——所有人可用（1.5.4）。** 任何玩家都可用菜单按钮（`trader:ore-buyer`）打开商人，无需走到 NPC。只给特权？在 `shops/traders-settings.yml` 写 `traders.remote-permission: "ibeconomy.trader.remote"`（单个商店：`ibeconomy.trader.remote.ore-buyer`）并授予该组。左键购买，右键出售。 |
| `traders.animations` | `true` | 头顶动画名字。 |
| `traders.name-animation` | `"shimmer,#FFD36E,#FFFFFF,bold"` | 名字动画（`none` — 静止）。 |
| `traders.label-background` | `"#90101018"` | 名字背景（`#AARRGGBB`、`none`）。 |
| `traders.label-template` | `trader` | 1.4.1：商人头顶标签使用的全息图模板（`holograms/holograms-templates.yml`）：行、宽度、背景、大小、边框、个人行。单个商人自己的：`/ibtrader set <id> label <模板>`。`""` —— 简单标签（上面两项设置）。 |
| `traders.buy-to-treasury` | `true` | 购买的钱进入国库。 |
| `traders.sell-from-treasury` | `false` | `true` — 国库支付商人的收购（没钱则不交易）；`false` — 新货币，同 `/sell`。 |

权限：`ibeconomy.trader.admin`（OP）— `/ibtrader`；`ibeconomy.trader.use`（所有人）— 交易。历史和统计中这些操作为 `TRADER_BUY` / `TRADER_SELL`。

<a id="cases"></a>
## 箱子

无需其他插件的自带箱子：`/ibcase create <id> <模板>` 把你看着的方块变成箱子。已放置的箱子保存在 `cases/cases.yml`；模板保存在 `cases/cases-templates.yml`：内容（`rewards`，含 `weight`、`rarity`、`item`、`money`、`rank` + `time`、`key`、`totem`、`xp`、`commands`）、价格（`price`、`currency`）、`key`、`free-every-hours`、`daily-limit`、`pity`，以及 `rarities`、`ranks`（带 `weight` 的 LuckPerms 组）和魔法 `totems` 部分。`{t:key}` 名称按服务器语言（`language`）显示。钥匙：`/ibcase givekey <玩家> <模板> [数量] [virtual|item]`。

文件: `cases/cases-settings.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `cases.enabled` | `true` | 开/关。 |
| `cases.disabled-maps` | `[hub]` | 箱子不工作的地图。带地图的箱子（`/ibcase create <id> <模板> <地图>`）即使在大厅也为该地图付款。 |
| `cases.command` / `aliases` | `ibcase` / `[cases, crates]` | 命令。 |
| `cases.animation` | `circle` | 方块上：`circle`（默认）· `spin` · `beam` · `quad` · `roulette` · `wheel` · `blind` —— 见[指南](GUIDE.zh.md#case-animations)。 |
| `cases.menu-animation` | `roulette` | 无方块（全息图、NPC、`/ibe open`）：`roulette`（默认）· `wheel` · `blind` · `quad`。 |
| `cases.lower-rank` | `reroll` | 开出玩家已拥有或更低的等级：`reroll` —— 换一个奖品；`compensate` —— 退还钥匙或钱。 |
| `cases.show-chances` | `true` | 菜单中显示百分比。 |
| `cases.broadcast` / `discord` | `true` / `true` | 在聊天 / Discord 中公告 `broadcast: true` 稀有度的奖品。 |
| `cases.command-open` | `false` | 玩家可以用 `/ibcase open <模板>` 打开任意箱子菜单。 |
| `cases.hologram` / `animations` | `true` / `true` | 方块上方的文字 / 其动画。 |
| `cases.fireworks` | `true` | 史诗和传说奖品放烟花。 |
| `cases.name-animation` | `"gradient,#FFB347,#FF5E62,bold"` | 名称动画（`none` —— 静止）。 |
| `cases.label-background` | `"#90101018"` | 全息图背景（`#AARRGGBB`）。 |
| `cases.hologram-height` / `icon-height` / `view-distance` | `1.15` / `0.45` / `48` | 方块上方的高度和全息图显示距离。 |
| `cases.key-item` | `TRIPWIRE_HOOK` | 物品钥匙的外观。 |
| `cases.history-size` | `20` | `/ibcase history` 保留多少条最近奖品。 |
| `cases.above` | `none` | 箱子上方：`none`（仅文字）· `key` · `preview`（奖品轮流）。 |
| `cases.effect` / `effect-color` | `ring` / `""` | 箱子周围的粒子：`helix` · `ring` · `vortex` · `beacon` · `sparkle` · `flame` · `none`；颜色 `#RRGGBB`。 |

`animation`、`menu-animation` 为默认值；`animation`、`effect`、`effect-color`、`above` 和 `hologram` 可在 `cases/cases-templates.yml` 中为每个箱子单独设置——箱子里的设置优先。

**地图自己的奖品（1.5.0）：** `cases/cases-templates.yml` 中箱子里的 `maps`。`maps: {}` — 所有地图使用通用奖品。地图名称是 `world-groups` 中的组、其简称或世界名；未知名称会在控制台提示。命令：`/ibcase template map donate here copy|empty|reset` 和 `/ibcase addprize`。→ [同一个箱子，每张地图有自己的奖品（1.5.0）](GUIDE.zh.md#case-maps)

权限：`ibeconomy.case.admin`（OP）—— 创建箱子、钥匙和图腾；`ibeconomy.case.use`（所有人）—— 开启。历史中的资金操作：`CASE_OPEN` / `CASE_WIN` / `CASE_REFUND`。占位符：`%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` (+ `_<模板>`)、`%ibeco_cases_opened%`。

<a id="currency-files"></a>
## 货币文件

`currencies/` 中的每个文件是一种货币；文件名就是它的 id（`dollars`、`rubies`）。复制一个文件即可新增货币。

| 设置 | 默认值（dollars / rubies） | 作用 |
|---|---|---|
| `primary` | `true` / `false` | 主货币（Vault、商店、职业）。恰好一种。 |
| `enabled` | `true` | 开/关。 |
| `name` / `name-plural` | `Dollar / Dollars`、`Ruby / Rubies` | 名称。 |
| `symbol` | `$` / `♦` | 符号。 |
| `format` | `{amount}{symbol}` / `{amount} {symbol}` | 金额显示格式。 |
| `decimals` | `2` / `0` | 小数位数。 |
| `icon` | `GOLD_INGOT` / `EMERALD` | 菜单中的物品。 |
| `per-world-group` | `true` / `false` | `true` —— 每张地图各有余额；`false` —— 全服一个余额。 |
| `starting-balance` | `500` / `0` | 新玩家的钱。 |
| `starting-balance-per-group` | `{}` | 按地图设置：`hub_group: 0`（或 `/ibe startbalance`）。 |
| `max-balance` | `-1` | 上限（`-1` —— 无）。 |
| `allow-negative` / `min-balance` | `false` / `0` | 是否允许负数以及最低到多少。 |
| `pay.enabled` | `true` | 可用 `/pay` 转账。 |
| `pay.tax-percent` | `0` | 转账税。 |
| `pay.minimum` | `1` | 最小转账额。 |
| `pay.cooldown-seconds` | `0` / `5` | 两次转账的间隔。 |
| `protected-from-wipes` | `false` / `true` | 清空时需要 `--force`。 |
| `permission` | `""` | 谁能看到和使用（空 —— 所有人）。 |
| `command.name` / `aliases` | `""` / `rubies [ruby]` | 专属命令：`/rubies give|take|set`。 |
| `show-in-top` | `true` | 显示在 `/baltop` 中。 |

<a id="casino"></a>
## 赌场

九种游戏和 `/casino` 菜单 —— [玩法说明](GUIDE.zh.md#casino)。默认关闭。`<游戏>` —— `coinflip`、`jackpot`、`rps`、`crash`、`roulette`、`mines`、`tower`、`slots`、`blackjack`。

文件: `game/casino.yml`

| 设置 | 默认 | 作用 |
|---|---|---|
| `casino.enabled` | `true` | 整个赌场的开关（博彩游戏）。 |
| `casino.command` / `aliases` | `casino` / `[]` | 菜单命令。 |
| `casino.allow-extra-currencies` | `false` | 允许用红宝石等额外货币下注（`false` —— 无论 `currency` 写什么都只用主货币）。 |
| `casino.daily-loss-limit` | `0` | 一位玩家每天在所有游戏中合计最多能输多少；`0` —— 不限。 |
| `casino.broadcast-win` | `10000` | 超过此金额的奖金在聊天中公告；`0` —— 从不。 |
| `casino.block-alts` | `true` | 不能和自己的小号对赌（同一 IP）。 |
| `casino.disabled-maps` | `[hub]` | 不能游戏的地图，例如 `[hub]`。带地图的全息图、按钮、NPC 或老虎机即使在大厅也为其地图游戏。 |
| `casino.<游戏>.enabled` | `true` | 单个游戏的开关。 |
| `casino.<游戏>.command` / `aliases` | — | 游戏命令（`/coinflip` `[cf]`、`/jackpot` `[jp]`、`/rps`、`/crash`、`/roulette`、`/mines`、`/tower`、`/slots`、`/blackjack` `[bj]`）。 |
| `casino.<游戏>.currency` | `""` | 货币；`""` —— 主货币。 |
| `casino.<游戏>.min` / `max` | `10` / `100000` · `50000` · `10000` | 下注上下限（玩家游戏 100000，服务器游戏 50000，老虎机 10000）。 |
| `casino.<游戏>.daily-plays` | `10` · `0` | 每位玩家每天次数：服务器游戏 `10`，玩家游戏 `0`；`0` —— 不限。`ibeconomy.casino.unlimited` 不受限制。 |
| `casino.<游戏>.quick-bets` | `[100, 1000, 5000, 10000]` | 游戏菜单中的下注按钮。 |
| `casino.coinflip\|jackpot\|rps.fee-percent` | `5` | 从玩家奖池收取的国库税费，%。 |
| `casino.coinflip.max-open` / `expire-minutes` | `3` / `10` | 每位玩家在面板上的公开下注数 · 等待多久。 |
| `casino.coinflip.expire-seconds` | `60` | 直接挑战等待多久。 |
| `casino.coinflip.broadcast-bet` | `10000` | 超过此金额的下注在聊天中公告；`0` —— 从不。 |
| `casino.jackpot.duration-seconds` / `wait-minutes` / `max-players` | `60` / `5` / `20` | 第二位玩家加入后的回合时长 · 无人加入时退款 · 每回合人数。 |
| `casino.rps.expire-seconds` / `pick-seconds` | `60` / `20` | 挑战等待多久 · 选择时间。 |
| `casino.crash\|mines\|tower.house-edge` | `10` | 服务器优势，%。 |
| `casino.crash.betting-seconds` / `speed` / `max-multiplier` | `10` / `0.08` / `50` | 下注时间 · 倍数增长速度 · 最高点。 |
| `casino.roulette.round-seconds` | `30` | 两次转动之间的时间。 |
| `casino.roulette.payout-red` / `payout-black` / `payout-green` | `2` / `2` / `14` | 红、黑、绿的赔付（× 下注）。 |
| `casino.mines.default-mines` | `3` | 只给金额时的雷数。 |
| `casino.tower.default-mode` | `medium` | `easy`（4 块）· `medium`（3）· `hard`（2）。 |
| `casino.slots.play-by-command` | `false` | `/slots` 可在任何地方打开老虎机（无需机器）。 |
| `casino.slots.symbols` | 6 个符号 | 符号：`item`、`weight`（出现频率）、`pay3`（三个相同，× 下注）、`pay2`（一对）。老虎机菜单显示返还率 %。 |

另外：`treasury.collect.casino`（`true`）—— 奖池和石头剪刀布的税费进入国库（抛硬币为 `treasury.collect.coinflip`）。历史类型：`CASINO_BET`、`CASINO_WIN`、`CASINO_REFUND`、`HOUSE_BET`、`HOUSE_WIN`。老虎机保存在 `casino-slots.yml`。权限：`ibeconomy.casino`、`ibeconomy.casino.<游戏>`、`ibeconomy.casino.admin`、`ibeconomy.casino.unlimited`。

<a id="auction"></a>
## 拍卖行和邮箱

`/ah` 和 `/ibmail` — [使用说明](GUIDE.zh.md#auction)。每张地图都有自己的拍卖行。

文件: `shops/auction.yml`

| 设置 | 默认 | 作用 |
|---|---|---|
| `auction.enabled` | `true` | 开/关。 |
| `auction.command` / `aliases` | `ah` / `[auction]` | 拍卖行命令。 |
| `auction.mail-command` / `mail-aliases` | `mail` / `[parcels]` | 邮箱命令。 |
| `auction.disabled-maps` | `[hub]` | 这些地图上拍卖行不打开；玩家会看到它在哪可用。邮箱在任何地方都可用。 |
| `auction.currencies` | `[dollars]` | 可出售的货币；未指定时用第一个。 |
| `auction.duration-hours` / `bid-duration-hours` | `48` / `24` | 一口价拍品 · 竞拍的持续时间。 |
| `auction.bid-step-percent` | `5` | 下一次出价至少高出这么多 %。 |
| `auction.anti-snipe-seconds` | `60` | 最后几秒的出价延长这么长时间。 |
| `auction.listing-fee-percent` | `0` | 上架和改价费，价格的 %，进入金库。 |
| `auction.tax` | `default: 5`，VIP 4 … Ultra 1 | 按权限的销售税 %；取最小值。任何权限或组。 |
| `auction.limits` | `default: 5`，VIP 7 … Ultra 20 | 按权限的同时上架数；取最大值。 |
| `auction.price-limits.<货币>.min` / `max` | `1` / `0` | 价格范围；`0` — 不限。 |
| `auction.blacklist` | 基岩、屏障、命令方块、刷怪笼… | 不能出售和邮寄的物品。 |
| `auction.parcels` | `true` | `/ibmail send`。 |
| `auction.mail-own-command` | `ibmail` | 我们邮箱的专用命令：`/mail` 常被 CMI 和 EssentialsX 占用，`/ibmail` 始终属于我们；插件消息使用它。`""` — 不需要（1.5.8） |
| `auction.announce` / `announce-from` | `false` / `1000` | 在所在地图公告从这个价格起的新拍品。 |

另外：`treasury.collect.auction`（`true`）— 税和费用进入地图金库。拍品和邮箱保存在 `auction-data.yml`。历史：`AUCTION_BUY`、`AUCTION_SELL`、`AUCTION_BID`、`AUCTION_REFUND`、`AUCTION_FEE`。权限：`ibeconomy.auction`、`ibeconomy.auction.admin`。

<a id="quests"></a>
## 任务

`/quests` — [使用说明](GUIDE.zh.md#quests)。

文件: `game/quests.yml`

| 设置 | 默认 | 作用 |
|---|---|---|
| `quests.enabled` | `true` | 开/关。 |
| `quests.command` / `aliases` | `quests` / `[tasks]` | 命令。 |
| `quests.disabled-maps` | `[hub]` | 这里任务不计数。 |
| `quests.maps` | `[]` | 拥有独立任务和进度的地图；留空 — 除 `disabled-maps` 外全部。 |
| `quests.currency` | `""` | 金钱奖励的货币；`""` — 主货币。 |
| `quests.daily-count` / `weekly-count` | `3` / `2` | 每天 · 每周的任务数。 |
| `quests.pool.<id>.period` | `daily` | `daily` 或 `weekly`。 |
| `quests.pool.<id>.type` | — | `sell-money`、`sell-items`、`mine`、`kill`、`case-open`、`auction-sell`、`auction-buy`、`casino-play`、`casino-win`, `daily`; 1.5.7: `chop`, `auction-lot`, `helper`, `job-join`, `clan-join`, `privat-place`, `shop-buy`, `kit`, `menu`, `bank`, `pay`, `order`, `realty`, `map-visit`. |
| `quests.pool.<id>.filter` | `""` | 材料、生物、箱子或游戏（名称的一部分即可：`DIAMOND`）。 |
| `quests.pool.<id>.target` | — | 需要多少。 |
| `quests.pool.<id>.name` / `icon` | — | 名称（支持 `{t:键}`）· 图标。 |
| `quests.pool.<id>.maps` | `[]` | 只在这些地图；留空 — 任意。 |
| `quests.pool.<id>.reward` | — | `money`、`currency`、`xp`（赛季通行证）、`commands`。 |

<a id="season-pass"></a>
## 赛季通行证

`/pass` — [使用说明](GUIDE.zh.md#season-pass)。

文件: `game/pass.yml`

| 设置 | 默认 | 作用 |
|---|---|---|
| `pass.enabled` | `true` | 开/关。 |
| `pass.command` / `aliases` | `pass` / `[battlepass]` | 命令。 |
| `pass.reset` | `monthly` | 新赛季：`monthly`、`weekly`、`never`。 |
| `pass.mode` | `per-map` | `per-map` — 每张地图自己的通行证；`server` — 全服一个，钱发到选择的地图。 |
| `pass.maps` / `disabled-maps` | `[]` / `[hub]` | 有通行证的地图（per-map）；留空 — 除 `disabled-maps` 外全部。 |
| `pass.map-levels.<地图>` | `{}` | 地图专属等级和奖励（否则用 `levels`）。 |
| `pass.xp-per-level` | `100` | 每级经验。 |
| `pass.premium-permission` / `premium-name` | `group.vip` / `VIP` | 谁有高级路线 · 它在菜单中的名称。 |
| `pass.levels.<n>.free` / `premium` | 10 级 | 奖励：`money`、`currency`、`commands`、`text`、`icon`。 |

<a id="economy-events"></a>
## 经济活动

[使用说明](GUIDE.zh.md#economy-events)。

文件: `economy/economy-events.yml`

| 设置 | 默认 | 作用 |
|---|---|---|
| `economy-events.enabled` | `true` | 所有活动的开/关。 |
| `economy-events.announce` | `true` | 在聊天中公告开始和结束。 |
| `economy-events.click` | `chat` | `/events` 和点击全息图：`chat` — 聊天列表，`menu` — 菜单。 |
| `economy-events.command` / `aliases` | `events` / `[ecoevents]` | 活动列表命令。 |
| `economy-events.list.<id>.enabled` | `false`（示例） | 单个活动的开/关。 |
| `economy-events.list.<id>.name` | — | 名称（支持 `{t:键}`）。 |
| `economy-events.list.<id>.days` | `[]` | `MON`…`SUN`；留空 — 每天。 |
| `economy-events.list.<id>.from` / `to` | `"00:00"` / `"23:59"` | 时间（服务器）；可以跨越午夜。 |
| `economy-events.list.<id>.earnings-multiplier` | `1` | 生物和矿石收入 ×N。 |
| `economy-events.list.<id>.sell-multiplier` | `1` | `/sell` 价格 ×N。 |
| `economy-events.list.<id>.quest-xp-multiplier` | `1` | 任务的通行证经验 ×N。 |
| `economy-events.list.<id>.shop-discount` | `0` | 捐赠商店折扣，%。 |
| `economy-events.list.<id>.casino-edge-minus` | `0` | 赌场优势降低这么多 %。 |
| `economy-events.list.<id>.maps` | `[]` | 只在这些地图；留空 — 所有。 |

<a id="main-menu"></a>
## 主菜单

[效果](GUIDE.zh.md#main-menu).

文件: `interface/menu.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `menu.enabled` | `true` | 开/关。 |
| `menu.command` / `aliases` | `ibmenu` / `[]` | 命令。 |
| `menu.style` | `chest` | `auto` —— 服务器和客户端都是 1.21.6+ 时显示 Minecraft 对话窗口，其他人显示箱子菜单；`dialog` —— 总是尝试窗口；`chest` —— 总是箱子（1.5.5 起的默认值，所有人都是普通箱子）。 |
| `menu.columns` | `2` | 窗口中每行按钮数（1-4）。 |
| `menu.button-width` | `150` | 窗口中按钮宽度。 |
| `menu.hide-unavailable` | `true` | 隐藏已关闭功能的按钮。 |
| `menu.home-button` | `true` | 窗口底部“返回”：回到上一个窗口；`false` 无按钮 |
| `menu.home-menu` | `hub` | 为没有专属菜单（`hand-item: true`）的地图指定 `menus/` 中的“主”菜单（不带 `.yml`）。`hub` —— 大厅菜单（默认），`""` —— 经济菜单 |
| `menu.one-world-preview` | `true` | 只有一个世界、尚未设置地图的新服务器：无政府和生存地图的菜单、商店、礼包、仓库和铁匠会打开供查看，聊天会提示如何设置。把你的世界写入某个地图菜单的 `maps` 后自动关闭。`false` —— 从不打开 |
| `menu.hub-world` / `menu.hub-use-command` | `hub` / `true` | 没有 `/hub` 命令时 `[action] hub` 前往的世界（不区分大小写）。`hub-use-command: false`——总是传送到该世界。1.4.5。 |
| `menu.windows` | `true` | 1.5.7：`/termdeposit`、`/exchange`、`/loan`、`/lottery` 等不带参数时打开[带按钮的窗口](GUIDE.zh.md#windows)。`false` — 像以前一样在聊天中回复。带参数的命令始终可用 |
| `menu.dialog-screens` | `true` | 功能也使用窗口（1.21.6+）：银行、定期存款、兑换、彩票、保险、悬赏、共享账户、目标、每日奖励、排行。`false` —— 使用原来的箱子菜单和聊天。 |
| `menu.clan-dialogs` | `true` | 公会：金额、名称、标签和简介在窗口中输入（1.21.6+）。`false` —— 在聊天栏输入。公会菜单本身始终是箱子。 |
| `menu.extra-lines` | `[]` | 余额下方的自定义行（`&` 颜色、PlaceholderAPI）。 |
| `menu.buttons.<id>.action` | 按钮 id | 点击动作，与全息图的 `click` 相同：`bank`、`deposits`、`pay`、`history`、`shop`、`auction`、`quests`、`pass`、`casino:menu`、`top`、`daily`、`mail`、`realty`、`privat-shop`、`exchange`、`bounty`、`lottery`、`trader:<id>`、`case:<模板>`…… |
| `menu.buttons.<id>.command` | — | 用玩家命令代替动作；`{player}`、`{amount}`、`{text}` 来自 `inputs`。 |
| `menu.buttons.<id>.inputs` | `[]` | 窗口输入框（`player`、`amount`、`text`）。在箱子菜单中命令会放进聊天栏。 |
| `menu.buttons.<id>.icon` / `color` / `title` / `symbol` / `permission` | — | 箱子中的物品、名称颜色、自定义名称（留空 —— 来自 lang）、权限（没有权限 —— 看不到按钮）。 `symbol` —— 名称前的符号（`""` —— 无）。 |
| `menu.admin.enabled` / `permission` | `true` / `ibeconomy.menu.admin` | 管理员部分（`/ibmenu admin`）。 |
| `menu.admin.buttons.<id>` | players, give, take, set, history, treasury, holograms, traders, backup, update, reload | 与按钮相同的字段；每个都有自己的权限。 |

<a id="custom-menus"></a>
## 自定义菜单 (1.4.5)

[效果](GUIDE.zh.md#custom-menus).

文件: `interface/custom-menus.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `custom-menus.enabled` | `true` | 开/关。 |
| `custom-menus.command / aliases` | `ibmenus / [cmenu]` | 命令：open、list、reload。 |
| `custom-menus.folder` | `menus` | plugins/IBEconomy 内的菜单文件夹。 |
| `custom-menus.buy-sound / sell-sound` | `ENTITY_EXPERIENCE_ORB_PICKUP` | 买入/卖出后的声音。 |
| `custom-menus.dynamic-prices.enabled` | `false` | shop: 商品的浮动价格。 |
| `custom-menus.dynamic-prices.step / change-percent` | `64 / 5` | 每买入/卖出 step 个，价格变动 change-percent %。 |
| `custom-menus.dynamic-prices.min-percent / max-percent` | `50 / 200` | 价格上下限（基准价的 %）。 |
| `custom-menus.dynamic-prices.recover-percent-per-hour` | `10` | 价格恢复速度。 |
| `custom-menus.dynamic-prices.per-map` | `true` | 每张地图独立价格。 |

<a id="jobs"></a>
## 职业 (1.4.5)

[效果](GUIDE.zh.md#jobs).

文件: `game/jobs.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `jobs.enabled / command / aliases` | `true / jobs / [job]` | 开关与命令。 |
| `jobs.currency` | `""` | 报酬货币（留空为地图主货币）。 |
| `jobs.max-jobs / max-jobs-permissions` | `1 / {ibeconomy.jobs.vip: 2}` | 同时职业数；按权限增加。 |
| `jobs.rejoin-cooldown-minutes / keep-level` | `30 / true` | 辞职后冷却；保留等级。 |
| `jobs.max-level / level-bonus-percent` | `50 / 5` | 最高等级；每级报酬 +%。 |
| `jobs.xp-base / xp-power / xp-per-money` | `100 / 1.5 / 1` | 升级经验 = xp-base × 等级^xp-power；每 1 报酬的经验。 |
| `jobs.action-bar / disabled-maps` | `true / [hub, lobby, spawn]` | 快捷栏上方提示；不付费的地图。 |
| `jobs.anti-abuse.no-placed-blocks / no-spawner-mobs` | `true / true` | 放置的方块和刷怪笼生物不付费。 |
| `jobs.list.<job>` | `woodcutter, miner, farmer, hunter, fisher, builder, terraformer, weaponsmith, enchanter` | name、description、icon、permission、break / harvest / kill / fish / place: {键: 报酬}、level-commands: {N: [...]}。 |

<a id="boosters"></a>
## 加成 (1.4.5)

[效果](GUIDE.zh.md#boosters).

文件: `game/boosters.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `boosters.enabled / command / aliases` | `true / booster / [boosters, boost]` | 开关与命令。 |
| `boosters.applies-to` | `[earnings, sell, jobs]` | 加成作用范围。 |
| `boosters.stack` | `true` | 个人×全服相乘；false 取较大者。 |
| `boosters.to-treasury` | `true` | 收入进入国库。 |
| `boosters.list.<id>` | `x1_5, x2, x2-rubies` | name、multiplier、minutes、price、currency（留空为主货币；rubies）、global、icon、permission、enabled。 |

<a id="top-statues"></a>
## 排行雕像 (1.4.5)

[效果](GUIDE.zh.md#top-statues).

文件: `holograms/top-statues.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `top-statues.enabled / command / aliases` | `true / ibstatue / [ibstatues, topstatue]` | 开关与命令。 |
| `top-statues.style / armor / marker` | `stand / true / true` | stand 或 head；按名次穿甲；无碰撞箱。 |
| `top-statues.check-seconds` | `5` | 检查与更新间隔。 |
| `top-statues.label-height / head-scale / background-alpha` | `2.35 / 1.6 / 64` | 文字高度、头颅大小、背景。 |
| `top-statues.podium-spacing / podium-heights` | `2.0 / [0, 0, 0]` | 领奖台间距与高度。 |
| `top-statues.colors / lines` | `1 &6, 2 &f, 3 &#CD7F32` | 名次颜色与文字行（{color} {place} {name} {amount} {currency} {map}）。 |

文件: `game/daily.yml` · `shops/traders-settings.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `daily.milestones` | `7: 1000, 14: 3000, 30: 50 rubies` | 连签天数 → amount、currency、commands、broadcast（1.4.5）。 |
| `traders.floating-prices` | `true` | 商人浮动价格；false 为固定（1.4.5）。 |
| `traders.shop-floor` | `true` | `true` — 硬币商人不会比所在地图的 `/shop` 卖得更便宜 |

<a id="menu-items"></a>
## 菜单物品 (1.4.5)

[效果](GUIDE.zh.md#menu-items).

文件: `interface/menu-items.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `menu-items.enabled` | `true` | 开/关。 |
| `menu-items.give-on` | `[join, world-change, respawn]` | 何时发放。 |
| `menu-items.held-slot / delay-ticks` | `-1 / 4` | 发放后选中的格子（-1 不动）；延迟。 |
| `menu-items.protect / left-click / open-from-inventory` | `true / true / true` | 不能放进箱子；左键也能打开；背包中右键打开。 |
| `menu-items.movable / hide-on-drop / hidden-until` | `true / true / world-change` | 可在自己的背包内移动；Q 键隐藏，每次进入地图时会回来（`join` —— 仅在下次进入服务器时）。 |
| `menu-items.replace-old-items / disabled-gamemodes` | `true / [SPECTATOR]` | 替换旧的 ItemJoin 物品；不发放的游戏模式。 |
| `menu-items.items.<id>` | `hub, anarchy, survival, main` | worlds（"*" 其他）、except-worlds、slot、material、name、lore、glow、model-data、open（菜单）或 action、permission。 |

<a id="join-kits"></a>
## 礼包：进入时、命令和点击领取 (1.4.6–1.4.7)

[效果](GUIDE.zh.md#join-kits). 礼包本身在 `plugins/IBEconomy/game/kits.yml` 中——每项设置都在该文件开头说明。

| 设置 | 默认值 | 作用 |
|---|---|---|
| `join-kits.enabled` | `true` | 开/关。 |
| `join-kits.on-world-change / delay-ticks` | `true / 20` | 切换世界时也检查；进入后的延迟。 |
| `join-kits.to-treasury` | `true` | 付费礼包的钱进入国库。 |

<a id="promotions"></a>
## 商店促销和 /sell 价格

文件: `shops/sell.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `sell.floating.per-map` | `true` | 每张地图有自己的 `/sell` 浮动价格：在无政府地图卖出的小麦只在无政府地图降价。`false` —— 所有地图同一价格。 |
| `shops/shop.yml`: `sale: {percent, until}` | — | 某件商品在截止日期前打折（`"2026-12-31 23:59"`，留空 —— 不截止）；原价显示为划线价。 |
| `shops/shop.yml`: `stock` | — | 全服总共能买多少件；描述中显示剩余数量，售完后显示“已售罄”。 |
| `shops/shop.yml`: `daily-deal: {percent}` | — | 商店每天有一件商品（所有人相同）作为今日特惠，享受此折扣。 |

折扣不叠加：取促销、今日特惠、等级折扣和[活动](#economy-events)折扣中最大的一个。[效果展示](GUIDE.zh.md#donation-shop)。

**从 1.3.x 升级。** `config-version` 现在是 `12` (1.4.0)。首次启动时会把 `auction`、`quests`、`pass`、`economy-events`、`sell.floating.per-map` 和 `treasury.collect.auction` 连同注释加入 `config.yml`；你的值不会被改动。新的全息图模板（`auction`、`quests`、`pass`、`eco-event`、`auction-top`、`quests-top`）和商人预设会在启动和 `/ibe reload` 时加入 `holograms/holograms-templates.yml` 和 `shops/traders-templates.yml`。想要已有模板的新版本，把它从文件中删掉再 `/ibe reload`。 **自 1.4.1 起**（`config-version: 13`）首次启动还会一次性修复文件：`config.yml`、`shops/shop.yml`、`holograms/holograms-templates.yml`、`shops/traders-templates.yml` 和 `cases/cases-templates.yml` 按全新安装的顺序和注释排列，补上所有缺失的设置（你自己的列表 —— 地图、任务、等级、活动、等级阶梯、商店 —— 不会改动），本应为 `false` 的空值重新设为 `false`，旧的 `coinflip:` 部分被删除。你的值保持不变；每个被修改的文件都会保存一份 `*.before-1.4.1` 副本。

<a id="v150"></a>
## 1.5.0 新增：求购单、交易所、商店、自动出售箱、付费命令、投票

[设置向导](GUIDE.zh.md#setup-wizard) · [游戏内编辑器](GUIDE.zh.md#editor) · [求购单](GUIDE.zh.md#orders) · [交易所与价格历史](GUIDE.zh.md#market) · [玩家商店：橱窗与搜索](GUIDE.zh.md#player-shops) · [自动出售箱与魔杖](GUIDE.zh.md#sell-chests) · [付费命令](GUIDE.zh.md#command-costs) · [投票奖励](GUIDE.zh.md#votes) · [自动平衡](GUIDE.zh.md#auto-balance) · [刷物品检测](GUIDE.zh.md#dupe-watch)

文件: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | 开关、命令及其别名。 |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | 求购单可用的货币；没有求购单的地图。 |
| `orders.duration-hours / max-amount` | `168 / 2304` | 多少小时后关闭并退款；单个求购单的最大数量。 |
| `orders.tax / limits` | `5 / 5` | 卖家的税率 % 和同时存在的求购单数量 — 权限阶梯。 |
| `orders.announce / blacklist` | `false / []` | 在地图上公告新求购单；不能求购的物品。 |
| `auction.price-history.enabled / days` | `true / 30` | `/ah` 中的价格历史；保留多少天。 |
| `market.sell-price-multiplier` | `1.65` | `auto` 商品的基础价 = `/sell` 价格 × 此数字。低于 1.5 时玩家可能倒卖获利。 |
| `market.shop-floor` | `true` | `true` — 在地图 `/shop` 有单独价格的物品，市场不会卖得更便宜 |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | 价格可偏离基础价多远；买入价与卖出价之差。 |
| `market.step / move-percent` | `256 / 5` | 多少个物品会推动价格，以及推动多少 %。 |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | 价格回到基础价的速度；每小时的随机波动。 |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | 每位玩家每日在交易所的收入（权限阶梯，0 — 不限）；单次交易最大数量。 |
| `market.per-map / disabled-maps` | `true / [hub]` | 每个地图有自己的价格；没有交易所的地图。 |
| `shops/exchange-market.yml`: `goods` | `auto` | 商品：`auto`、数字或 `{price, min-percent, max-percent, step}`。 |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | 箱子上方的橱窗：开关、价格文字、隐藏空商店、高度、大小、可见距离。 |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | 从 `/findshop` 传送（还需要权限）；冷却。 |
| `player-shops.show-coordinates / my-command` | `true / myshops` | `/findshop` 中的坐标；查看自己商店的命令。 |
| `player-shops.server-signs` | `true` | 在 `/findshop` 中显示服务器的 `[Buy]` / `[Sell]` 告示牌，标注「服务器商店」。 |
| `sell-chests.daily-limit` | `10000` | 硬性每日上限，玩家的所有箱子和魔杖共用。没有「无限」选项。 |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | 箱子出售间隔、`/sell` 价格的 %、每位玩家的箱子数、`/sellchest buy` 的价格（0 — 不出售）。 |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | 魔杖物品、次数（0 — 无限）、`/sell` 价格的 %、`/sellwand buy` 的价格。 |
| `sell-chests.wand.claims` | `owner` | 魔杖在领地内的适用范围：`owner`、`members`、`never`、`any`。 |
| `sell-chests.use-boosters` | `false` | 加成和活动是否提高此收入（上限仍然有效）。 |
| `command-costs.commands.<command>` | `0` | 命令价格：`0` — 免费，`50`，`"5 rubies"`；`"kit vip"` — 仅限此参数。 |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | 从多少金额起要求再次输入（0 — 从不）；提示扣费；钱进入国库。 |
| `votes.money / currency / commands` | `250 / "" / []` | 每次投票的钱和控制台命令。 |
| `votes.streak / party` | `3, 7 / 50` | 连续多天的礼物；所有在线玩家的共同目标。 |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | `/vote` 中的网站；大厅中美元归属的地图；为离线玩家保留多少票。 |
| `auto-balance.enabled / report-only` | `false / false` | 默认关闭；`report-only: true` — 只有报告，不做改变。 |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | 每日增长目标 %；容差；每日最大步长；收入变化的范围。 |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | 改变什么；按多少天计算增长；检查的小时。 |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | 「凭空出现」多少个会触发警报；检查频率。 |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | 警报时冻结玩家的钱；给不可堆叠的贵重物品加隐藏编号。 |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | 应税收入现在包括职业工资和自动出售箱（会自动加入你的列表）。 |

<a id="v151"></a>
## 1.5.1 新增：成就、收藏、合同、现场拍卖、送礼、重置

[成就](GUIDE.zh.md#achievements) · [收藏](GUIDE.zh.md#collections) · [服务器合同](GUIDE.zh.md#contracts) · [现场拍卖](GUIDE.zh.md#live-auction) · [我的统计](GUIDE.zh.md#my-stats) · [赞助商店送礼](GUIDE.zh.md#gifts) · [用鼠标编辑箱子](GUIDE.zh.md#case-editor) · [检查设置](GUIDE.zh.md#doctor) · [来自 ShopGUI+ 和 EconomyShopGUI 的商店](GUIDE.zh.md#shop-import) · [网站管理与 Discord 报告](GUIDE.zh.md#web-manage) · [定时重置金钱](GUIDE.zh.md#wipe-schedule) · [文件夹、全息图、占位符](GUIDE.zh.md#v151-files)

文件: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml` · `game/contracts-settings.yml` · `admin/web-panel.yml` · `admin/wipe-schedule.yml` · `shops/donation-market.yml` · `holograms/player-tops.yml` · `holograms/top-rewards.yml` · `shops/traders-settings.yml`

| 设置 | 默认值 | 作用 |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | 开关、命令及其别名。 |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | 求购单可用的货币；没有求购单的地图。 |
| `orders.duration-hours / max-amount` | `168 / 2304` | 多少小时后关闭并退款；单个求购单的最大数量。 |
| `orders.tax / limits` | `5 / 5` | 卖家的税率 % 和同时存在的求购单数量 — 权限阶梯。 |
| `orders.announce / blacklist` | `false / []` | 在地图上公告新求购单；不能求购的物品。 |
| `auction.price-history.enabled / days` | `true / 30` | `/ah` 中的价格历史；保留多少天。 |
| `market.sell-price-multiplier` | `1.65` | `auto` 商品的基础价 = `/sell` 价格 × 此数字。低于 1.5 时玩家可能倒卖获利。 |
| `market.shop-floor` | `true` | `true` — 在地图 `/shop` 有单独价格的物品，市场不会卖得更便宜 |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | 价格可偏离基础价多远；买入价与卖出价之差。 |
| `market.step / move-percent` | `256 / 5` | 多少个物品会推动价格，以及推动多少 %。 |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | 价格回到基础价的速度；每小时的随机波动。 |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | 每位玩家每日在交易所的收入（权限阶梯，0 — 不限）；单次交易最大数量。 |
| `market.per-map / disabled-maps` | `true / [hub]` | 每个地图有自己的价格；没有交易所的地图。 |
| `shops/exchange-market.yml`: `goods` | `auto` | 商品：`auto`、数字或 `{price, min-percent, max-percent, step}`。 |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | 箱子上方的橱窗：开关、价格文字、隐藏空商店、高度、大小、可见距离。 |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | 从 `/findshop` 传送（还需要权限）；冷却。 |
| `player-shops.show-coordinates / my-command` | `true / myshops` | `/findshop` 中的坐标；查看自己商店的命令。 |
| `player-shops.server-signs` | `true` | 在 `/findshop` 中显示服务器的 `[Buy]` / `[Sell]` 告示牌，标注「服务器商店」。 |
| `sell-chests.daily-limit` | `10000` | 硬性每日上限，玩家的所有箱子和魔杖共用。没有「无限」选项。 |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | 箱子出售间隔、`/sell` 价格的 %、每位玩家的箱子数、`/sellchest buy` 的价格（0 — 不出售）。 |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | 魔杖物品、次数（0 — 无限）、`/sell` 价格的 %、`/sellwand buy` 的价格。 |
| `sell-chests.wand.claims` | `owner` | 魔杖在领地内的适用范围：`owner`、`members`、`never`、`any`。 |
| `sell-chests.use-boosters` | `false` | 加成和活动是否提高此收入（上限仍然有效）。 |
| `command-costs.commands.<command>` | `0` | 命令价格：`0` — 免费，`50`，`"5 rubies"`；`"kit vip"` — 仅限此参数。 |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | 从多少金额起要求再次输入（0 — 从不）；提示扣费；钱进入国库。 |
| `votes.money / currency / commands` | `250 / "" / []` | 每次投票的钱和控制台命令。 |
| `votes.streak / party` | `3, 7 / 50` | 连续多天的礼物；所有在线玩家的共同目标。 |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | `/vote` 中的网站；大厅中美元归属的地图；为离线玩家保留多少票。 |
| `auto-balance.enabled / report-only` | `false / false` | 默认关闭；`report-only: true` — 只有报告，不做改变。 |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | 每日增长目标 %；容差；每日最大步长；收入变化的范围。 |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | 改变什么；按多少天计算增长；检查的小时。 |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | 「凭空出现」多少个会触发警报；检查频率。 |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | 警报时冻结玩家的钱；给不可堆叠的贵重物品加隐藏编号。 |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | 应税收入现在包括职业工资和自动出售箱（会自动加入你的列表）。 |
| `achievements.enabled / command / aliases / disabled-maps` | `true / achievements / [ach] / [hub]` | 开关、命令、别名、不计数的地图。列表在 `game/achievements.yml`。 |
| `achievements.broadcast / reset-on-wipe` | `true / false` | 向该地图玩家通报成就；该地图金钱重置后重新开始。 |
| `collections.*` | `[hub]` | 收藏的相同设置。列表在 `game/collections.yml`。 |
| `contracts.enabled / command / disabled-maps / max-active` | `true / contracts / [hub] / 3` | 开关、命令、没有合同的地图、每张地图同时进行的数量。 |
| `contracts.auto.enabled / pause-minutes / min-players` | `true / 60 / 1` | 自动开始随机模板；合同间隔；地图上所需玩家数。 |
| `contracts.auto-reward-multiplier` | `1.5` | `auto` 奖励 = `/sell` 价格 × 数量 × 此数。 |
| `contracts.pay-partial / bonus-min-percent` | `true / 5` | 超时后为已上交部分付款；贡献达多少 % 可得物品和命令奖励。 |
| `contracts.max-share-percent / announce / warn-minutes` | `100 / true / 60` | 单个玩家最多上交 %；聊天消息；结束前提醒。 |
| `auction.live.enabled / command / aliases` | `true / bid / [liveauction]` | 开关、出价命令、别名。 |
| `auction.live.maps / disabled-maps / currency` | `[] / [hub] / ""` | 现场拍卖可举行的地图；出价货币（空 — 主货币）。 |
| `auction.live.every-minutes / min-players / duration-seconds` | `60 / 2 / 120` | 频率；所需玩家数；持续时间。 |
| `auction.live.step-percent / extend-seconds / announce-everywhere` | `5 / 10 / true` | 加价幅度；迟到出价延长多久；通知其他地图。 |
| `auction.live.bids-from-hub` | `true` | 用 `/bid` 或点击全息打开窗口：出价按钮（最低、+10%、+25%、+50%）和自定义金额。也可在大厅出价（`auction.live.bids-from-hub`）：钱从拍卖所在地图扣除，获胜者进入该地图后立即获得奖品。 |
| `my-stats.enabled / command / aliases` | `true / mystats / [moneystats]` | 开关、命令、别名。 |
| `donation-shop.gifts.enabled / not-for-gift` | `true / []` | 赞助商店送礼；不可赠送的商品 id。 |
| `web-panel.manage.enabled` | `false` | 通过网页面板修改。默认关闭。 |
| `web-panel.manage.money / prices / features / max-amount` | `true / true / true / 1000000` | 网站上可修改的内容；单次上限（0 — 无限）。 |
| `daily-report.enabled / at / currencies / top` | `false / 21:00 / [] / 3` | Discord 报告：默认关闭，时间、货币（空 — 全部）、显示多少名富豪。 |
| `wipe-schedule.enabled / when / maps` | `false / monthly 1 18:00 / [anarchy]` | 默认关闭；日期：`monthly 1 18:00`、`weekly friday 18:00`、`once 2027-01-15 18:00`；地图。 |
| `wipe-schedule.currency / amount / warn-minutes` | `"" / 0 / [1440, 60, 10, 1]` | 货币（空 — 主货币）；每人保留多少；提前多少分钟提醒。 |
| `wipe-schedule.rewards` | `1, 2, 3` | 按名次的奖品：`money`、`currency`、`items`、`commands`、`text`。 |
| `auction.group-items` · `donation-market.group-items` | `true` | 每种物品显示一次并可打开全部报价窗口（`true`），或混合显示全部拍品（`false`）。 [→](GUIDE.zh.md#donation-market) |
| `donation-market.enabled / command / aliases / disabled-maps / currencies / duration-hours / listing-fee-percent / tax / limits / price-limits / announce / announce-from` | `true / dmarket / [rubymarket] / [hub, survival] / [rubies] / 72 / 0 / 5 / 5 / 1–∞ / false / 100` | 赞助市场：开关、命令、货币、关闭的地图、上架时长、手续费、按权限的税率和上限、价格范围、公告。 [→](GUIDE.zh.md#donation-market) |
| `player-tops.enabled / command / aliases / online-command / online-aliases / disabled-maps / size / same-victim-minutes / count-same-ip / afk-minutes` | `true / topkills / [killtop] / toponline / [playtop] / [hub] / 10 / 30 / false / 5` | 击杀与时长榜：开关、命令、不计入的地图、聊天显示名次数、同一受害者间隔分钟、是否计入同一 IP、挂机分钟。 [→](GUIDE.zh.md#player-tops) |
| `top-rewards.activity.enabled / skip-maps / min-kills / min-minutes / broadcast / discord` · `day`, `week`, `wipe`: `enabled / currency / from-treasury / kills / online / commands` | `true / [] / 1 / 30 / true / true` | 这些榜的奖励：开关、最低击杀和分钟数，以及每个周期的货币、是否来自国库、第 1、2、3 名奖励。 [→](GUIDE.zh.md#activity-rewards) |
| `traders.hologram` | `true` | 所有商人的文字：`true` — 各自设置，`name` — 只有名字，`none` — 全部不显示。 [→](GUIDE.zh.md#labels) |
| `quick-edit.enabled` | `true` | Shift+右键点击全息图、村民、雕像或箱子可打开编辑器卡片（OP 或 `ibeconomy.quickedit`） |
| `progress-bar.full / empty / full-color / empty-color / length / percent` | `▰ / ▱ / &a / &8 / 10 / true` | 进度条：符号、颜色、长度、百分比。 [→](GUIDE.zh.md#progress-bar) |
| `seasons.clear-frozen` | `true` | 任何重置前退还求购单、出价、存款和悬赏的钱，并作废旧支票。 |

<!-- 1.5.4 -->
<a id="v154"></a>
## 1.5.4 新内容：独立文件中的设置

每个文件开头都有英语和俄语的说明与示例。通用项：`enabled` 开关，`command` 和 `aliases` 命令名，`maps` [生效地图](GUIDE.zh.md#v154-maps)。

| | 设置 | 默认值 | 作用 |
|---|---|---|---|
| `config.yml` | `server-site / site-show` | `""` / `menus, zone-board: true` | 网站地址；显示位置 |
| `game/jobs.yml` | `jobs.anti-abuse.no-rebuild` | `true` | 建筑师：同一位置只付一次；拆掉自己的方块会抵消之后的方块 |
| `config.yml` | `join-kits.window` | `true` | `/ibkit` 打开窗口 |
| `shops/server-shops.yml` | `guard` | `1.4` | 购买价不低于出售价 × 此数 |
| `shops/server-shops.yml` | `shops.<shop>.markup` | `5` | 买入价是卖出价的几倍 |
| `game/big-tools.yml` | `work-in-mines / sneak-breaks-one / harder-by` | `false / true / 1.5` | 矿场内 3×3；Shift 只破坏一个；邻块可硬多少 |
| `game/ranks.yml` | `salary.enabled / every-minutes` | `true / 30` | 工资：是否开启、每多少游戏分钟一次 |
| `game/ranks.yml` | `prefix.min-length / max-length / format` | `2 / 12` | 前缀长度和样式 |
| `game/ranks.yml` | `words.bad / allowed / reserved` |  | 脏话、例外、保留词 |
| `game/zones.yml` | `daily-limit` | `30000` | 矿场与伐木场每日上限 |
| `game/zones.yml` | `forest.hits / hit-delay-ms / tree-rest-seconds` | `5 / 250 / 0` | 每棵树斧击数、最短间隔、树木休息秒数 |
| `game/zones.yml` | `forest.pay` | `3 … 5` | 按树种付费 |
| `game/zones.yml` | `forest.bonus · mine.bonus` | `12, 25 · 250, 40` | 奖金：每多少棵树（方块）、金额 |
| `game/zones.yml` | `board.mode` | `own` | 由谁绘制侧边栏：`own`、`placeholders`、`off` |
| `shops/buyer.yml` | `upgrades.owner / max-level / percent-per-level / price / price-factor` | `player / 10 / 3 / 2500 / 1.7` | 升级：归属、等级数、每级 %、首价、涨幅 |
| `shops/buyer.yml` | `auto-sell.maps / every-seconds / hotbar` | `[survival, survival1] / 15 / false` | 自动出售：地图、频率、是否含快捷栏 |
| `shops/storage.yml` | `pages / gift-pages / clear-on-wipe` | `6 / … / false` | 每页价格；赠送页；重置时清空 |
| `shops/storage.yml` | `disabled-maps` | `[hub, lobby, spawn, anarchy]` | 不可用的地图 |
| `game/quest-npcs.yml · shops/smith.yml · shops/drinks.yml · shops/announce.yml` | `disabled-maps` | `[hub, lobby, spawn]` | 不可用的地图 |
| `shops/smith.yml` | `repair.prices / percent-per-enchant-level` | `40 … 5000 / 5` | 按材料的完全修理价；每级附魔加价 % |
| `shops/smith.yml` | `enchant.prices / max-level / disabled` | `900 … / {} / curses` | 1 级价格；自定上限；不出售项 |
| `shops/drinks.yml` | `sections.drinks / sections.vapes` | `true / false` | 饮品与电子烟；电子烟默认关闭 |
| `shops/announce.yml` | `price / cooldown-minutes / pause-seconds / links` | `1500 / 10 / 60 / false` | 价格、单人间隔分钟、任意两条间隔秒、链接 |
| `game/tops.yml` | `kinds / skip-maps` | `[money, earned, kills, arena, online, clans] / [hub, lobby, spawn]` | 标签页；不显示的地图 |
| `game/win-screen.yml` | `places` |  | `case`、`casino`、`lottery`、`buyer`、`daily`、`achievement`、`top`：分别设置 |
| `game/quest-npcs.yml` | `tasks-per-day / pay-factor / percent-per-level / levels` | `4 / 1.6 / 10 / [0, 10, 30, 70, 140]` | 每日委托数、报酬 = `/sell` 价 × 此数、每级加成 %、各级所需信任 |
| `game/newbie-path.yml` | `enabled / command / hub-hint / join-delay-seconds / remind-minutes / allow-skip` | `true / path / true / 8 / 10 / true` | 新手之路：是否开启、命令、大厅提示、进服后几秒、多久提醒一次、能否跳过步骤. [→](GUIDE.zh.md#newbie-path) |
| `game/newbie-path.yml` | `paths.<map>` |  | 某地图的新手之路：地图、步骤（`type`、`target`、`filter`、`name`、`hint`、`icon`、`open`、`reward`）和大奖 `finish` |
| `game/item-transfer.yml` | `enabled / command / aliases` | `true / moveitems / [itemmove]` | 在无政府地图之间转移物品（1.5.8）. [→](GUIDE.zh.md#item-transfer) |
| `game/item-transfer.yml` | `price / currency` | `50 / ""` | 没有单独价格的地图，一次转移的价格; 空 — 捐赠货币（红宝石）；或其他货币的名称，例如 `dollars` |
| `game/item-transfer.yml` | `per-day` | `3` | 每位玩家每天可转移几次，0 — 不限 |
| `game/item-transfer.yml` | `new-map-days` | `0` | 新无政府地图从开放日起这么多天内不能转入，以免富人占领。0 — 立即开放 |
| `game/item-transfer.yml` | `combat-seconds / slots` | `15 / 45` | 与玩家战斗后这么多秒内不能转移; 一次转移能放多少组，1–45 |
| `game/item-transfer.yml` | `money.enabled / fee-percent / max` | `true / 0 / 0` | “带上金钱” 按钮; 金钱手续费，%; 一次不能超过这个数额，0 — 不限 |
| `game/item-transfer.yml` | `blocked` | `*SHULKER_BOX, *CHEST, BARREL, *BUNDLE` | 不能转移的物品；`*` — 任意字母：`"*SHULKER_BOX"` |
| `game/item-transfer.yml` | `private-blocks` | `false` | `true` — 可以转移领地方块。初始为不可以：在新地图上需要重新合成或购买。普通的铁块、金块、钻石块不算领地方块，可以转移 |
| `game/item-transfer.yml` | `maps.<map>` | `{}` | `price`, `enabled`, `name`, `icon`, `opened` |
| `pvp/arenas.yml` | `enabled / command / maps` | `true / arena / []` | PvP 竞技场; `maps` — 在哪里生效（1.6.0）. [→](GUIDE.zh.md#pvp-arena) |
| `pvp/arenas.yml` | `arenas.<id>.reward` | `money: 100` | 击杀奖励：金钱、其他货币、物品、命令 |
| `pvp/arenas.yml` | `arenas.<id>.entry / points` | `random / []` | 出现位置: 里面的随机位置，或您标记的点 |
| `pvp/arenas.yml` | `arenas.<id>.protect-seconds` | `5` | 进入后保护（秒）: 新进来的人多少秒内不能被打；0 为没有保护 |
| `pvp/arenas.yml` | `arenas.<id>.keep-items / keep-levels` | `false / true` | 死亡保留物品 · 死亡保留等级: `keep-items`：关闭 — 物品归击杀者，开启 — 始终保留；`keep-levels`：等级同理 |
| `pvp/arenas.yml` | `arenas.<id>.entry-price` | `0` | 入场费: 0 为免费；钱进国库 |
| `pvp/arenas.yml` | `arenas.<id>.allow` | `[pearl, golden-apple, …]` | 允许的内容: 珍珠、苹果、药水、饮料、图腾、盾牌、弓、水晶、三叉戟、重锤、钓鱼竿。紫颂果、鞘翅和飞行一开始是禁止的 |
| `pvp/arenas.yml` | `arenas.<id>.forbidden` | `[]` | 其他禁用物品: 任何物品，例如 `NETHERITE_*` 或 `FIREWORK_ROCKET` |
| `pvp/arenas.yml` | `arenas.<id>.closed` | `true` | 只能从入口进入: 不能走进去，只能从入口进 |
| `pvp/arenas.yml` | `blocked-commands` | `[sethome, tpa, back, …]` | 竞技场内禁用的命令: 在竞技场里即使没有战斗也不能用：设家（`sethome`）、叫朋友（`tpa`、`tpahere`）、`back`、`fly`、`god`、`heal`、`feed`、修理。列表可以改；`sethome` 也会禁止 `/cmi sethome`。在竞技场的通用设置里 |
| `pvp/arenas.yml` | `arenas.<id>.roof / dome-height` | `flat / 0` | 围栏的顶 · 圆顶高度: 平顶和墙一样高。圆顶从墙的顶部开始，平滑地向中间升高：墙到 85，圆顶高度 16，中间就是 101。0 为自动计算高度。已有的围栏几秒后自动重建 |
| `pvp/arenas.yml` | `same-victim-per-day / count-same-ip` | `10 / false` | 防刷：同一个受害者每天只算 10 次，同一地址的玩家完全不算 |
| `pvp/arenas.yml` | `board.enabled / mode / title / lines / duel-title / duel-lines` | `true / own / …` | 竞技场记分板和 TAB. [→](GUIDE.zh.md#arena-board) |
| `pvp/duels.yml` | `enabled / command / maps` | `true / duel / []` | 押注决斗; `maps` — 在哪里生效（1.6.0）. [→](GUIDE.zh.md#duels) |
| `pvp/duels.yml` | `currency / min-stake / max-stake / default-stake / step / tax-percent` | `"" / 0 / 100000 / 0 / 500 / 5` | 最低赌注; 最高赌注; 初始赌注; 按钮步长; 上缴国库 % |
| `pvp/duels.yml` | `accept-seconds / start-seconds / max-minutes / return-seconds / on-common-arena / allow-same-ip / protect` | `60 / 5 / 5 / 10 / true / false / true` | 回应时间（秒）; 开战倒计时（秒）; 最长战斗（分钟）; 返回时间（秒）; 没有决斗场则用普通竞技场; 允许同一地址; 旁人不能插手 |
| `pvp/duels.yml` | `idle-minutes / leave-seconds` | `2 / 5` | 无人攻击:多少分钟后平局; 开打前离开所需秒数 |
| `pvp/trap.yml` | `enabled / command` | `true / trap` | 陷阱：黑曜石方块 (1.6.0). [→](GUIDE.zh.md#trap) |
| `pvp/trap.yml` | `seconds / cooldown-seconds / size` | `10 / 30 / 5` | 持续多少秒; 冷却秒数; 方块边长 (5 — 内部 3×3,7 — 内部 5×5) |
| `pvp/trap.yml` | `block / item / glow` | `OBSIDIAN / NETHERITE_SCRAP / true` | 方块材料; 手中物品; 发光 |
| `pvp/trap.yml` | `recipe.enabled / amount / grid` | `true / 1 / 9 × item` | 中间放下界合金碎片，上下放钻石块，左右放末影珍珠，四角放黑曜石。玩家输入 `/trap` 可查看配方。 |
| `pvp/battle-items.yml` | `enabled / command / maps / in-safe-zones` | `true / battleitems / [] / false` | 战斗物品; `maps` — 在哪里生效; 禁止战斗的区域 (1.6.0). [→](GUIDE.zh.md#battle-items) |
| `pvp/battle-items.yml` | `auction-only` | `true` | 只能在拍卖行出售 |
| `pvp/battle-items.yml` | `items.<id>.item / name / glow / cooldown-seconds / radius` | `ENDER_EYE / … / true / 45 / 10` | 手中物品; 名称; 发光; 冷却秒数; 半径 (格) |
| `pvp/battle-items.yml` | `items.<id>.effects / fire-seconds / freeze-seconds` | `[…] / 8 / 3` | 效果; 燃烧秒数; 冰冻秒数 |
| `pvp/battle-items.yml` | `items.<id>.stats` | `attack_damage, max_health, armor, armor_toughness, movement_speed, attack_speed` | 护符和球拿在左手（F 键），在手中时生效，同时只能一个。 |
| `pvp/battle-items.yml` | `items.<id>.recipe.enabled / amount / grid` | `true / 1 / 9 × item` | 可以合成; 一次合成数量 |
| `pvp/combat.yml` | `enabled / command / maps` | `true / pvp / []` | 战斗模式; `maps` — 在哪里生效（1.6.0）. [→](GUIDE.zh.md#combat-mode) |
| `pvp/combat.yml` | `seconds` | `15` | 一场战斗持续多少秒 |
| `pvp/combat.yml` | `block-commands / allowed-commands` | `true / [msg, m, r, reply, tell, w, pm]` | 禁止命令；允许哪些 |
| `pvp/combat.yml` | `no-flight / no-elytra` | `true / false` | 关闭飞行；禁止鞘翅 |
| `pvp/combat.yml` | `action-bar / health-bar` | `true / true` | 快捷栏上方的时间；命中后 `hit-seconds` 秒内显示名字、爱心和伤害：`Steve ❤❤❤❤❤ (-3.5)` |
| `pvp/combat.yml` | `hit-seconds` | `2` | 显示几秒 |
| `pvp/combat.yml` | `top-bar` | `false` | 顶部也用血条显示对手生命；默认关闭，顶部留给首领 |
| `pvp/combat.yml` | `quit-is-death` | `true` | 战斗中退出就死亡 |
| `pvp/combat.yml` | `kill-messages / messages` | `true / [{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | 自己的击杀消息：`%killer%`、`%victim%`、`%weapon%`、`%health%` |
| `pvp/combat.yml` | `newbie-minutes` | `30` | 新手在服务器上游戏的前 30 分钟不会被打；用 `/pvpmode on` 自己取消保护；0 为关闭 |
| `pvp/combat.yml` | `cooldowns` | `only-in-combat: true · enchanted-apple: 20 · golden-apple: 0` | 附魔金苹果间隔 20 秒，金苹果没有间隔 |
| `pvp/combat.yml` | `toggle.enabled` | `false` | 玩家用 `/pvpmode off` 关闭自己的 PvP。默认关闭，还需要权限 `ibeconomy.pvp.toggle` |
| `pvp/combat.yml` | `enchanted-apple-recipe` | `false` | 附魔金苹果的合成：一个苹果和 8 个金块。游戏本身没有这个配方，所以一开始是关闭的 |
| `events/airdrop.yml` | `enabled / maps` | `true / []` | 事件：空投; `maps` — 在哪里生效（1.6.0）. [→](GUIDE.zh.md#airdrop) |
| `events/airdrop.yml` | `schedule` | `true` | 自动出现；`false` 为只能用管理员按钮和命令 |
| `events/airdrop.yml` | `every-minutes / spread-minutes` | `120 / 30` | 每隔多少分钟，再随机加多少，免得被猜到时间 |
| `events/airdrop.yml` | `min-players` | `2` | 地图上至少要有多少玩家；不够就等 |
| `events/airdrop.yml` | `days / from / to` | `[] / 00:00 / 23:59` | 星期几和服务器时间的小时；留空为每天 |
| `events/airdrop.yml` | `worlds` | `[]` | 在地图的哪些世界；留空为普通世界 |
| `events/airdrop.yml` | `min-distance / max-distance` | `100 / 1500` | 离世界出生点多远，单位方块 |
| `events/airdrop.yml` | `open-after-seconds / stay-minutes` | `300 / 10` | 多久后打开，打开后停多久 |
| `events/airdrop.yml` | `tell-place / beam` | `true / true` | 在聊天里写坐标；箱子上方的光柱。关掉前者，玩家就要找光柱 |
| `events/airdrop.yml` | `list.<id>.items / max-items` | `… / 9` | 每一种：里面有什么、几率多少、多少种不同物品（`min-items`、`max-items`） |
| `events/airdrop.yml` | `call` | `enabled: false · currency: rubies · price: 100 · cooldown-minutes: 60` | 玩家用 `/mapevents` 里的按钮花红宝石叫空投。一开始关闭 |
| `events/secret-trader.yml` | `enabled / maps` | `true / []` | 事件：神秘商人; `maps` — 在哪里生效（1.6.0）. [→](GUIDE.zh.md#secret-trader) |
| `events/secret-trader.yml` | `place` | `random` | `random` 为随机位置，`spots` 为您标记的地方之一 |
| `events/secret-trader.yml` | `spots` | `[]` | 您的地点：站在那里点按钮，次数不限 |
| `events/secret-trader.yml` | `hint` | `area` | 聊天说什么：`exact` 精确，`area` 大概，`none` 不说 |
| `events/secret-trader.yml` | `stay-minutes` | `15` | 停留多少分钟 |
| `events/secret-trader.yml` | `goods-count` | `5` | 从整个列表里带几种商品 |
| `events/secret-trader.yml` | `goods` | `…` | `stock` 为他一共有几件，`per-player` 为一个玩家能买几件，`weight` 越大越常出现 |
| `events/contests.yml` | `enabled / command / maps` | `true / contest / []` | 事件：比赛; `maps` — 在哪里生效（1.6.0）. [→](GUIDE.zh.md#contests) |
| `events/contests.yml` | `list.<id>.type: fish` | | 钓到的鱼 |
| `events/contests.yml` | `list.<id>.type: ore` | | 挖到的矿石 |
| `events/contests.yml` | `list.<id>.type: wood` | | 砍下的木头 |
| `events/contests.yml` | `list.<id>.type: mobs` | | 杀死的怪物 |
| `events/contests.yml` | `list.<id>.type: harvest` | | 收获的成熟作物 |
| `events/contests.yml` | `boss-bar / bar-color / min-score / prizes` | `false / YELLOW / 1 / …` | 顶部进度条; 前三名奖励 |
| `events/boss.yml` | `enabled / min-players` | `true / 0` | 事件：Boss; 在线玩家至少. [→](GUIDE.zh.md#boss) |
| `events/boss.yml` | `arenas` | `[all]` | 在哪些竞技场：`[all]` — 全部，`[pvp-1, pvp-2]` — 这些，留空 — 都不出现 |
| `events/boss.yml` | `list.<id>.mob / health / damage / speed / size` | `WITHER_SKELETON / 600 / 9 / 0.28 / 2` | 是什么怪物、多少血量、多痛、走多快、多大 |
| `events/boss.yml` | `list.<id>.money` | `20000` | 给所有人的钱，按伤害分 |
| `events/boss.yml` | `min-damage-percent` | `1` | 伤害低于这个百分比的人没有奖励 |
| `events/boss.yml` | `start-on` | `all` | `all` — 同时在所有选中的竞技场，`random` — 每次随机一个 |
| `events/boss.yml` | `no-pvp` | `false` | Boss 活着时，竞技场里的玩家不能互打，好一起打它；`false` 则照常可以互打 |
| `events/boss.yml` | `list.<id>.abilities` | `[lightning, shockwave, minions, rage]` | 招式：闪电、击退、拉近、点燃、中毒、召唤随从、最后的狂暴 |
| `events/boss.yml` | `list.<id>.ability-seconds` | `10` | 每隔多少秒用一次招式 |
| `events/death-chest.yml` | `enabled / arenas / start-on / min-players` | `true / [all] / random / 2` | 死亡宝箱; 在哪些竞技场 (1.6.0). [→](GUIDE.zh.md#death-chest) |
| `events/death-chest.yml` | `every-minutes / open-after-seconds / stay-minutes / list` | `180 / 120 / 5 / …` | 间隔分钟; 多少秒后打开; 停留分钟 |
| `events/courier.yml` | `enabled / command / maps` | `true / courier / []` | 快递; `maps` — 在哪里生效（1.6.0）. [→](GUIDE.zh.md#courier) |
| `events/courier.yml` | `pay` | `base: 100 · per-100-blocks: 200 · max: 5000` | `base` 固定支付，`per-100-blocks` 为每 100 格，`max` 为最多不超过 |
| `events/courier.yml` | `min-distance / max-distance` | `150 / 600` | 收件人有多远 |
| `events/courier.yml` | `time` | `base-seconds: 60 · seconds-per-100-blocks: 30` | 给多少时间：`base-seconds` 再加 `seconds-per-100-blocks` |
| `events/courier.yml` | `per-day` | `5` | 每天多少个包裹；0 为不限 |
| `events/courier.yml` | `lose-on-teleport / lose-on-death` | `true / true` | 传送和死亡时丢失包裹 |
| `game/windows.yml` | `<window>.title / title-color / frame / frame-lore / fill / fill-lore` | `…` | 新窗口的外观（1.6.0）. [→](GUIDE.zh.md#window-looks) |
| `config.yml` | `map-events.enabled / command / aliases` | `true / mapevents / []` | 关闭和打开自己的 PvP（1.6.0）. [→](GUIDE.zh.md#event-schedule) |
| `clans/clans.yml` | `kit.every-hours / member-hours / levels` | `24 / 24 / 2, 3, 5, 6` | 公会礼包：频率、入会需满小时、按等级内容 |

<!-- /1.5.4 -->
<a id="prices-and-shop"></a>
## shops/prices.yml 与 shops/shop.yml

**shops/prices.yml** —— `default:` 所有地图的价格（`WHEAT: 2`）；`maps: <地图>:` 某张地图自己的价格，`0` —— 该地图不收购。未列出的物品不收购。名称为 Minecraft 材料名。

**shops/shop.yml** —— 菜单的 `rows`，然后是 `items.<id>`：`slot`、`icon`、`name`、`lore`、`price`、`currency`（`""` —— 使用 `donation-shop.currency`）、`commands`（控制台执行，`%player%`）、`permission`（谁可以购买）、`once`（`true` —— 每名玩家只能买一次）。 跟随玩家语言的文字：`{t:键}`——来自 `lang/*.yml` 的一行，`{key:<模板>}`——该箱子钥匙的名称。商店里的箱子钥匙是实体钥匙（`... 1 item`）。自 1.3.4 起，同样的内容按地图放在 `shops.<地图>` 下（`hub`、`default`、你自己的），每个商店有 `title`、`rows` 和 `delivery`（`map` / `now`）；单个商品可以覆盖 `delivery`。自 1.3.5 起：任意名称的商店（`map:`、`permission`、`permission-name`、`hide-locked`、`discounts`）以及商品字段 `permission-name`、`owned-permission`、`discounts` —— 见指南。
