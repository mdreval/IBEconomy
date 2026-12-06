<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · **中文**

**配置指南，每项设置详解：** [English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a></p>

<p align="center">
  <a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" alt="每张地图的余额" height="110"></a>
  <a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" alt="交易记录" height="110"></a>
  <br>
  <a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" alt="银行" height="190"></a>
  <a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" alt="支票" height="190"></a>
  <a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" alt="富豪榜" height="190"></a>
</p>

# IB Economy

面向 Minecraft 服务器的多货币经济插件。一种用于商店和职业的主货币，任意数量的附加货币（例如赞助货币），每张地图独立余额，带利息的银行，支票，货币兑换，共享账户，防刷钱保护，备份和网页面板。免费使用；源代码可供阅读，但复制和修改须经作者许可。

## 功能

- **多种货币。** 每种货币是 `currencies/` 中的一个文件：名称、符号、小数位、初始余额、上限、转账税、冷却时间、专属命令（`/rubies`）。
- **按地图分余额。** 世界被分组成地图（生存、无政府、大厅……）。货币可以在每张地图有独立余额，也可以全服共用一个余额。每张地图的钱留在该地图：转账、银行、共享账户和支票都只在同一地图内生效，在无政府地图赚的钱不能拿到生存地图花。
- **Vault 和 VaultUnlocked。** 商店、职业、拍卖和市场通过 Vault 使用主货币；VaultUnlocked 插件能看到所有货币。
- **在线时长奖励。** 每活跃游戏 N 分钟，玩家获得金钱（挂机不计）。可按权限设置不同金额。
- **带利息的银行。** 存款与钱包分开，等级决定容量和利率。可以关闭。 AFK 玩家不获得利息。
- **支票。** `/withdraw 1000` 把钱变成物品。每张支票只能兑现一次，复制出来的副本毫无用处。
- **兑换。** `/exchange rubies dollars 5` 按你设定的汇率，只在允许的方向兑换。
- **共享账户。** 有所有者和成员的公会或城镇账户。
- **异常保护。** 玩家在短时间内收到过多金钱时提醒管理员；可选自动冻结。
- **防小号。** 新玩家需游玩满 `pay.min-playtime-minutes` 分钟（默认 60）才能送出金钱（`/pay`、支票、共享账户），小号无法给大号输送金钱。
- **备份。** 自动将所有余额备份为 CSV，一条命令恢复：`/ibeconomy restore`。
- **网页面板。** 浏览器只读视图：总额、排行榜、玩家余额和记录。使用令牌登录。
- **Discord。** 通过 webhook 把大额转账和管理员操作发到频道。
- **可与 CMI、EssentialsX 等共存。** 见[兼容模式](#兼容模式)。
- 从 CMI、XConomy、TheNewEconomy、EasyEco、EssentialsX、PlayerPoints 和任何 Vault 经济**导入**。
- **10 种语言**：英语、俄语、乌克兰语、德语、西班牙语、法语、波兰语、葡萄牙语、土耳其语、中文。每个玩家都可以看到自己游戏语言的消息。
- 首日即支持 **Folia**。
- **服务器网络**（BungeeCord、Velocity、Waterfall）：一个设置即可让所有服务器共用资金。默认关闭 — 单服务器不需要 MySQL。
- **服务器国库（1.1）。** 税费、手续费和损失不再凭空消失，而是进入国库；管理员从国库发放奖品和贷款。
- **金融（1.1）。** 带利息和逾期罚款的贷款、定期存款、财富税、不活跃税、`/eco undo` 和经济统计。
- **游戏机制（1.1）。** 指定地图上的死亡掉钱、悬赏、连续签到的每日奖励、彩票、抛硬币。
- **交易（1.1）。** 按地图定价并有每日上限的 `/sell` 和 `/worth`、捐赠货币商店、定期付款（领地租金、VIP 会费）、记名支票、防复制的实体硬币。
- **集成（1.1）。** 公会和城镇金库（SimpleClans、Towny 等）、通过 DiscordSRV 的 Discord 机器人命令、供 NPC 和全息图使用的 `/ibe open`、多语言地图名、到账时的 ActionBar 和音效、每日转账上限。
- **交易（1.1.2）。** 安全的 `/trade` 物品与金钱交易窗口，EssentialsX 风格的 `[Buy]` `[Sell]` `[Trade]` 商店告示牌，带玩家头颅的 `/pay` 菜单，`/sell` 浮动价格。
- **捐赠（1.1.2）。** 网站充值：你的商店只出售捐赠货币并执行控制台命令；玩家无法使用，同一笔付款绝不会发放两次。
- **排行榜（1.1.2）。** 内置排行榜全息图（总榜、本周、今日），独立端口的公开排行榜页面，网页面板图表。
- **赛季（1.2.0）。** 地图清档前，插件会备份所有余额，并把该地图的排行榜保存为一个赛季：`/halloffame anarchy`、`/baltop anarchy season 1`。
- **地图间转移资金（1.2.0）。** `/mapmoney` 按你允许的路线把自己的钱转到另一张地图，收取手续费（例如 30%），只能单向。
- **区域商店（1.2.0）。** 用区域所在地图的钱出售或出租 WorldGuard 区域（房屋）：`/realty`。
- **收入与矿场（1.2.0）。** 击杀怪物和挖矿赚钱并防刷，自动刷新的矿场，所得税。
- **社区（1.2.0）。** 服务器目标（众筹）、带 IP 检查的邀请系统、死亡损失保险、玩家间借款、小号保护、兑换码（已就绪，默认关闭）。
- **基岩版（1.2.0）。** Geyser/Floodgate 玩家看到的是带按钮的表单，而不是箱子菜单。
- **排行奖励（1.2.1）。** 每周和每月，每张地图上收入最高的前 3 名玩家会自动从国库获得奖金（默认 5000 / 3000 / 1000）；管理员可用 `/treasury add` 充实国库。
- **方块领地（1.2.1）。** 放下金块或钻石块，周围就会出现一个 WorldGuard 区域。全息文字、耐久、突袭、付费防突袭护盾、用红宝石购买的隐藏领地和效果、`/phome`；无政府和生存地图各有设置。
- **[SellAll] 告示牌 (1.2.2).** 一键按 `prices.yml` 的价格卖出背包里的全部物品，就像 `/sell all`——放在矿场旁边。
- **矿场自动拾取 (1.2.2).** 在矿场里，方块掉落的所有东西会直接进入挖掉它的玩家的背包——旁边的人拿不走。

## 截图

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="每张地图的余额"><br><sub>每张地图的余额</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="在线时长奖励"><br><sub>在线时长奖励</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="富豪榜"><br><sub>富豪榜</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="银行"><br><sub>银行</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="支票"><br><sub>支票</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="兑现支票"><br><sub>兑现支票</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="交易记录"><br><sub>交易记录</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="汇率"><br><sub>汇率</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="管理员菜单"><br><sub>管理员菜单</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="共享账户"><br><sub>共享账户</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="插件信息"><br><sub>插件信息</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="计分板上的占位符"><br><sub>计分板上的占位符</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/14-discord-bot.png" alt="Discord 机器人：!balance 和 !top"><br><sub>Discord 机器人：!balance 和 !top</sub></td><td align="center" width="50%"><img src="images/screenshots/13-discord-notifications.png" alt="Discord：大额转账和管理员操作"><br><sub>Discord：大额转账和管理员操作</sub><br><br><img src="images/screenshots/15-pay-confirm.png" alt="大额转账确认"><br><sub>大额转账确认</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/16-eco-stats.png" alt="经济统计：/eco stats"><br><sub>经济统计：/eco stats</sub></td><td align="center" width="50%"><img src="images/screenshots/17-discord-top-maps.png" alt="Discord：多张地图的 !top"><br><sub>Discord：多张地图的 !top</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/18-history-undo.png" alt="历史记录：点击某行即可撤销"><br><sub>历史记录：点击某行即可撤销</sub></td><td align="center" width="50%"><img src="images/screenshots/21-term-deposits.png" alt="带 [提前支取] 按钮的定期存款"><br><sub>带 [提前支取] 按钮的定期存款</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/19-donation-shop.png" alt="捐赠商店"><br><sub>捐赠商店</sub></td><td align="center" width="50%"><img src="images/screenshots/20-personal-banknote.png" alt="记名支票"><br><sub>记名支票</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/22-loan.png" alt="贷款"><br><sub>贷款</sub></td><td align="center" width="50%"><img src="images/screenshots/23-lottery.png" alt="彩票"><br><sub>彩票</sub><br><br><img src="images/screenshots/24-daily-sell.png" alt="每日奖励和 /sell"><br><sub>每日奖励和 /sell</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/26-trade-window.png" alt="安全交易：窗口的两半"><br><sub>安全交易：窗口的两半</sub></td><td align="center" width="50%"><img src="images/screenshots/25-trade-request.png" alt="带按钮的交易请求"><br><sub>带按钮的交易请求</sub><br><br><img src="images/screenshots/27-trade-amount.png" alt="输入自定义金额"><br><sub>输入自定义金额</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/28-hologram-top.png" alt="全息图：富豪榜"><br><sub>全息图：富豪榜</sub></td><td align="center" width="50%"><img src="images/screenshots/29-hologram-week.png" alt="全息图：本周收入榜"><br><sub>全息图：本周收入榜</sub><br><br><img src="images/screenshots/30-hologram-day.png" alt="全息图：今日收入榜"><br><sub>全息图：今日收入榜</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/31-sign-buy.png" alt="[Buy] 告示牌"><br><sub>[Buy] 告示牌</sub></td><td align="center" width="50%"><img src="images/screenshots/32-sign-trade.png" alt="箱子上的 [Trade] 告示牌"><br><sub>箱子上的 [Trade] 告示牌</sub></td></tr>
</table>

## 要求

| | |
|---|---|
| 服务端 | Spigot、Bukkit、Paper、Purpur、Folia、Youer（及其他兼容 Bukkit 的混合端） |
| Minecraft | 1.21.x 和 26.x — 每次构建都会自动在 Paper 1.21.11 和最新的 Paper 26.x 上启动测试 |
| Java | 21 或更高（Minecraft 26.x 服务器使用 Java 25） |
| 可选 | Vault 或 VaultUnlocked、PlaceholderAPI |

## 安装

1. 把 `IBEconomy-<版本>.jar` 放进 `plugins/`。
2. 如果商店和职业插件使用 Vault（几乎都用），安装 Vault 或 VaultUnlocked。
3. 启动服务器。插件会创建 `plugins/IBEconomy/`，内含 `config.yml`、`currencies/` 和 `lang/`。
4. 在 `world-groups` 中设置地图，在 `language` 中设置语言，然后执行 `/ibeconomy reload`。

如果装有其他经济插件（CMI、EssentialsX、EasyEco……），请先阅读[兼容模式](#兼容模式)。

## 从其他插件迁移

1. 把 IB Economy 和旧插件装在一起。
2. 启动服务器并执行以下之一：
   - `/ibe import easyeco` — 从 EasyEco 导入余额和地图（`world-groups` 为空时会复制地图）；
   - `/ibe import essentials` — 从 EssentialsX 的 `userdata` 导入；
   - `/ibe import playerpoints rubies` — 把 PlayerPoints 导入 rubies 货币；
   - `/ibe import vault CMI` — 从任何在 Vault 中注册的经济插件导入。
   - `/ibe import cmi`、`/ibe import xconomy`、`/ibe import tne` — 直接读取它们的 SQLite 数据库（自动找到数据表）。
3. 查看预览，并在 30 秒内用 `/ibe confirm` 确认。
4. 移除旧插件（或关闭它的经济功能）后重启。

## 兼容模式

`config.yml` 中的 `economy-provider` 决定谁保管**主**货币：

| 值 | 效果 |
|---|---|
| `ibeconomy` | 由 IB Economy 保管资金，注册到 Vault，并接管 `/balance`、`/pay`、`/baltop`。推荐。 |
| `CMI`、`Essentials`、`XConomy`…… | 由指定插件保管主货币。IB Economy 通过 Vault 读取和修改它，不注册自己的 `/balance` 和 `/pay`，但仍提供附加货币、银行、支票、奖励和变量。 |
| `auto` | 如果找到其他经济插件，由它保管主货币，否则由 IB Economy 保管。 |

同一份资金只能由一个插件保管，所以这里是一个值，而不是一组开关。

## 服务器网络（BungeeCord、Velocity）

单服务器无需在这里做任何事：网络模式默认关闭，也不需要 MySQL。

在 BungeeCord、Velocity 或 Waterfall 后面、需要共用资金的多个服务器：

1. 创建一个 MySQL 或 MariaDB 数据库。
2. 在每个服务器上设置 `storage.type: mysql` 和相同的连接信息。
3. 在每个服务器上设置 `network.enabled: true` 和唯一的 `network.server-name`（`survival`、`skyblock`……）。
4. 所有服务器使用相同的 `currencies/` 文件和 `world-groups`。
5. 重启服务器。`/ibeconomy info` 会显示「网络：开启」。

| 键 | 默认 | 含义 |
|---|---|---|
| `network.enabled` | `false` | 开启网络模式 |
| `network.server-name` | `""` | 本服务器的唯一名称 |
| `network.sync` | `database` | 服务器如何得知变化：`database` — 通过同一数据库中的 `ibeco_sync` 表，无需安装任何东西，约 0.5 秒延迟；`redis` — 通过 Redis Pub/Sub，即时，需要 Redis 服务器 |
| `network.poll-millis` | `500` | 使用 `sync: database` 时检查变化的频率 |
| `network.redis.host` · `port` · `username` · `password` · `channel` | `localhost` · `6379` · `""` · `""` · `ibeconomy` | Redis 连接 |

工作原理：每次余额变化都会以一条原子命令直接写入数据库，因此即使玩家同时使用两个服务器，资金也不会丢失或被花两次。其他服务器会收到一条简短的「余额已变化」消息并重新读取该余额。给另一服务器上的玩家转账可以正常进行，「你收到了钱」的消息会送达他所在的服务器。排行榜、记录、支票、共享账户和保护冻结也都是共用的。代理本身无需安装任何东西。

## 1.2.2 新功能

替换 jar 并重启服务器。`config.yml` 会自动更新一次：每张领地地图加上 `hologram.lines`，无政府地图上 `height: 0` 的领地变成立方体。之后的设置由你决定。误删的 `config.yml` 段落会以默认值恢复。

### [SellAll] 告示牌

像 `/sell all` 一样一次卖光所有东西的告示牌——放在矿场或农场旁边。第 1 行 `[SellAll]`，第 2 行留空（`prices.yml` 里的所有物品）或写一种物品（`iron_ingot`）。由管理员创建（`ibeconomy.sign.create.sellall`）；即使关闭了 `/sell` 命令也能用。

### 矿场掉落归挖方块的人

在矿场里，方块掉落的所有东西会直接进入挖掉它的玩家的背包——旁边的人拿不走。放不下的会留在地上，但只有这名玩家能捡起。矿石的经验也直接给他。`mines.auto-pickup: false` 和 `auto-pickup-exp: false` 可以关闭。

### 生存地图上的领地

`hologram.lines` 按地图选择全息文字的行：`type, owner, size, durability, shield, id`。生存模板只显示种类、主人、大小和 ID——没有爱心和防突袭。领地没有耐久的地方（`damaged-by: []`），菜单里的修复和提升会隐藏；效果、护盾和隐藏领地按地图用各自的 `enabled: false` 关闭。

领地高度是 `types` 中每种方块的 `height`：`0` —— 整个世界高度（生存默认），`N` —— 从方块向上和向下各 N 格。无政府地图上领地是立方体，`height` = (`size` − 1) / 2，因为区域向下 `height` 格、包含方块本身这一层、再向上 `height` 格（`size: 5, height: 2` → 2 + 1 + 2 = 5）：铁块 5x5x5、金块 7x7x7、钻石块 11x11x11、绿宝石块 15x15x15、下界合金块 31x31x31 —— 方块藏在地下，突袭者要挖到它。新的高度只对新领地生效。 详见：[size 和 height 如何计算](CONFIG.zh.md#size-和-height-如何计算)。

### 修复

任意形状的复制矿场（`/ibmine create <名称> copy`）现在会按 `reset-percent` 刷新：只计算形状里的真实方块，不计算周围的空气和空隙。


## 1.2.1 新功能

替换 jar 并重启服务器。`top-rewards` 和 `private-blocks` 段会自动追加到 `config.yml` 末尾，你的设置保持不变。

<p align="center"><img src="images/headers/new-1.2.1.png" alt="1.2.1 新功能" width="900"></p>

### 方块领地（WorldGuard）

玩家放下领地方块（默认是合成的铁块、金块、钻石块、绿宝石块或下界合金块），周围就会出现一个以他为主人的 WorldGuard 区域。只在你列出的世界生效，每张地图都有自己的设置：无政府 —— 突袭和爆炸；生存 —— 公平的永久领地（现成模板，默认关闭）。

| 方块 | 大小 | 耐久 | 商店价格 |
|---|---|---|---|
| 铁块 | 5x5x5 | 1 | 5,000 |
| 金块 | 7x7x7 | 1 | 10,000 |
| 钻石块 | 11x11x11 | 2 | 25,000 |
| 绿宝石块 | 15x15x15 | 3 | 50,000 |
| 下界合金块 | 31x31x31 | 5 | 150,000 |

<p align="center"><img src="images/gallery/1.2.1-privates.png" alt="Privates" width="900"></p>

<p align="center"><img src="images/gallery/1.2.1-privat-menus.png" alt="Private menus" width="900"></p>

- 方块上方的全息文字：种类、主人、大小、用爱心表示的耐久、防突袭状态、ID。
- 潜行放置 —— 普通方块。在自己的领地里方块始终是普通方块（可以用来建造）。`/privat toggle` —— 为自己关闭。
- 区域优先级 10：领地可以放在优先级更低的大区域内，永远不会和别人的领地或优先级 10+ 的区域（出生点、大厅）重叠。
- 耐久：方块附近的每次爆炸减 1。归零时方块消失（不掉落），领地被删除。方块本身不会被炸掉、被活塞推动或被凋灵拿走。
- 突袭：主人和成员会收到标题、声音和带坐标的消息；最后一次被击中后的 2 分钟内不能移除、修复领地或开启护盾。
- 防突袭护盾 `/privat shield <小时>` 需要花钱：爆炸不会伤害领地；两次护盾之间有冷却。
- 隐藏领地 `/privat hide` 需要红宝石：只有主人和成员能看到全息文字和信息。
- 在自己领地内 1 小时的效果：隐身和抗性提升用红宝石；急迫、速度、生命恢复、夜视用钱。
- 修复和提升耐久需要花钱；所有钱都进入国库。
- 进入或离开自己的领地时会有提示（别人的领地不会暴露）。
- `/phome [n]` —— 传送到你的领地（从允许的世界，站着不动 5 秒）；`/privat sethome` —— 设置传送点。
- `/privat shop` —— 购买领地方块（例如在无政府大厅用无政府的钱）；管理员：`/privat give`。
- 点击方块 —— 打开菜单（基岩版玩家看到表单）。

```yaml
private-blocks:
  command: privat
  home-command: phome
  maps:
    anarchy:
      worlds: [anarchy]
      explosions-break-blocks: true      # 突袭
      damaged-by: [TNT, CREEPER, END_CRYSTAL, WITHER, ...]
      shield: {price-per-hour: 2000, max-hours: 12, cooldown-hours: 24}
      hide: {currency: rubies, price: 100}
      home: {from-worlds: [anarchy_hub], warmup-seconds: 5}   # 示例
      shop: {worlds: [anarchy_hub], pay-map: anarchy}          # 示例
    survival:
      enabled: false                     # 开启后为公平领地
      worlds: [survival]
      explosions-break-blocks: false
      damaged-by: []                     # 永久
      flags: {pvp: deny, tnt: deny}
```

### 启动 Logo

启动时控制台会在边框中显示 IB Economy 的 Logo：版本、服务器、存储、货币、已开启的功能和启动耗时。`startup-banner: false` —— 只显示一行。

### 每周和每月排行奖励

每 7 天，在一张地图上赚得最多的三名玩家获得奖金：5000、3000 和 1000。每 30 天——月度排行（15000、9000、3000）。钱来自国库（税收、手续费、地图间转账……），所以奖金不会凭空造钱。

- “赚到的”是指游戏内收入：出售、工作、怪物和矿石、每日奖励、彩票、悬赏、利息、邀请。其他玩家转来的钱不计入，因此无法靠转账买到名次。`by: balance` —— 改为按周期结束时的余额排名。
- 每张地图有自己的排行和奖金（Survival、Anarchy、Virus 分开）。`maps` —— 哪些地图（留空 = 全部），`skip-maps` —— 跳过哪些（大厅）。
- 如果国库的钱少于奖金，奖金会减少到现有金额。`from-treasury: false` —— 奖金用新钱发放。
- 获奖者会在聊天和 Discord 中公布，每人都会收到私信。`commands` —— 每个名次的额外命令（头衔、物品）。
- `rewards` 里有几个数字就有几个名次；也可以添加自己的周期（例如 `day: {days: 1, ...}`）。
- 第一个周期在服务器以 1.2.1 启动时开始；第一次每周发放在 7 天后。
- 拥有 `ibeconomy.top.exempt` 的管理员和隐藏的玩家不参与排行。

```yaml
top-rewards:
  enabled: true
  by: earned            # earned | balance
  from-treasury: true
  maps: []              # 留空 = 所有地图
  skip-maps: [hub]
  periods:
    week:
      days: 7
      rewards: [5000, 3000, 1000]   # 第 1、2、3 名；数字越多名次越多
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:
        - ["lp user %player% parent addtemp top1 30d"]   # 第 1 名
```

命令：`/toprewards` —— 周期、奖金和剩余时间（所有人）；`/toprewards payout week` —— 立即发放本周奖金并开始新的一周（管理员）。占位符：`%ibeco_toprewards_week_left%` —— 距离每周发放的时间。

### 向国库存钱

`/treasury add <金额> [货币] [地图]` —— 管理员向国库存钱，例如用于第一批奖金或测试。玩家不能这样做。示例：`/treasury add 20000 dollars anarchy`。全局货币的国库现在显示为“整个服务器”，而不是“-”。


## 1.2.0 新功能

替换 jar 并重启服务器。13 个新配置段会自动添加到 `config.yml` 末尾，你的设置保持不变。所有功能都可用 `enabled: false` 关闭。**默认关闭：** 收入、所得税、兑换码。其余功能已开启，但在你配置（路线、区域、目标）之前不会做任何事。

<p align="center"><img src="images/headers/new-1.2.0.png" alt="1.2.0 新功能" width="900"></p>

### 赛季与名人堂

地图清档仍然只需一条命令：`/ibeconomy reset dollars anarchy 0`（或用 `all` 清所有地图）。现在清档前会：

- 备份**所有**余额（`backups/`，用 `/ibeconomy restore <文件>` 恢复）；
- 把该地图的排行榜（`seasons.keep-top`，默认 10）保存为一个赛季——第 1、2、3……赛季。

旧排行榜：`/halloffame anarchy`（上个赛季）、`/halloffame anarchy 2` 或 `/baltop anarchy season 1`。占位符：`%ibeco_season_anarchy%`（最新赛季编号）、`%ibeco_hof_anarchy_1_name%`、`%ibeco_hof_anarchy_1_value_formatted%`（最新赛季的排行）。

### 在地图之间转移资金

`/mapmoney` 显示开放的路线和手续费。`/mapmoney survival 5000` 把当前地图的 5000 转到 Survival，`/mapmoney anarchy virus 5000` —— 从任意地图转。手续费进入国库。

```yaml
map-transfer:
  no-return: true     # 完成 Anarchy → Survival 后，该玩家永远不能再 Survival → Anarchy
  once: false         # true —— 每条路线只能用一次
  min: 100
  daily-limit: 0      # 0 —— 不限
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: anarchy, to: virus, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" —— 任意地图
```

没有路线就不能转移。开启 `no-return: true` 后资金无法来回倒：转过 Anarchy → Survival 的人不能再转 Survival → Anarchy。

### 区域商店（WorldGuard）

需要 WorldGuard 7。像平常一样创建区域（`//wand`、`/rg define house1`），然后上架：

- `/realty add house1 sale 50000` —— 永久出售；
- `/realty add house1 rent 5000 7` —— 5000 出租 7 天（续租：`/realty extend house1`）；
- `/realty add house1 sale 50000 rubies` —— 用另一种货币。

价格以区域所在地图的钱计算：Virus 上的房子用 Virus 的钱购买（用 `/mapmoney` 把钱转过去）。玩家：`/realty` —— 菜单，`/realty list` —— 聊天列表，带 **[购买]** / **[租用]** 按钮，`/realty buy|rent|extend <区域>`、`/realty my`、`/realty info <区域>`、`/realty sell <区域>`（按 `sell-back-percent` 卖回，默认 50%）、`/realty tp <区域>`。站在区域内时可以省略名称。

买家成为该区域在 WorldGuard 中的所有者（成员会被清空）。租期结束后区域重新空出；提前 `warn-hours`（24）小时提醒所有者。`max-owned` —— 每位玩家可拥有的区域数（3）。管理员：`/realty free <区域>` —— 收回，`/realty remove <区域>` —— 下架。钱进入国库。

<p align="center"><img src="images/screenshots/39-realty-house.png" alt="/realty add house1 sale 50000" width="640"><br><sub>/realty add house1 sale 50000</sub></p>

<p align="center"><img src="images/screenshots/41-realty-menu.png" alt="/realty" width="380"><br><sub>/realty</sub></p>

<p align="center"><img src="images/screenshots/40-realty-list-info.png" alt="/realty list · /realty info house1" width="600"><br><sub>/realty list · /realty info house1</sub></p>

### 收入：怪物和矿石

`earnings.enabled: true` —— 击杀怪物和挖矿赚钱，价格在 `mobs` 和 `ores` 中。每分钟以一条历史记录发放；动作栏显示 `+2 (zombie)`。

- `maps` —— 在哪里发钱（留空 —— 所有地图），`disabled-maps` —— 永不发（默认 Survival）；
- `ores-only-in-mines: true` —— 只有矿场里的矿石才给钱；
- 防刷：刷怪笼和刷怪蛋生成的怪物、玩家放置的方块、精准采集、创造模式都不给钱；`hourly-cap`（2000）—— 每小时上限；
- 刷怪场：同一区块在 `chunk-window-minutes`（10）分钟内最多 `chunk-kill-limit`（30）只怪物给钱 —— 在同一地点的刷怪场或挂机很快就不再给钱，正常打猎照常给；繁殖出的生物、傀儡和分裂的史莱姆也不给钱；
- `ibeconomy.earn.vip` 可获得 `vip-bonus-percent` 加成。

挖到的矿石和怪物掉落物可以用 `/sell` 卖钱（`sell` 配置段，各地图价格在 `prices.yml`），或用 `[Sell]` 告示牌。

### 自动刷新的矿场

一个会自己重新填满矿石的区域 —— 例如无政府大厅里的矿场。

1. 用任意方式选区：`/ibmine wand` 给一把金斧（左键方块 —— 角点 1，右键 —— 角点 2）；或者 WorldEdit 斧 `//wand` —— 自动使用它的选区；如果不用斧头，也可以用 `/ibmine pos1` 和 `/ibmine pos2`（你看着的方块）；
2. `/ibmine create hub` —— 标准矿场，矿石按 config.yml 中 `mines.default-blocks` 混合（石头、煤、铁、金、钻石）；
   `/ibmine create iron iron_ore` —— 只有铁矿，100%；`/ibmine create ores iron_ore gold_ore` —— 各一半；`/ibmine create mix stone:70 iron_ore:30` —— 自定比例；模组矿石也可以：`/ibmine create rubies modid:ruby_ore`；
3. `/ibmine set hub diamond_ore 10`、`/ibmine unset hub coal_ore` —— 之后修改成分（权重 = 占比）；
4. `/ibmine interval hub 15` —— 每 15 分钟刷新，`/ibmine percent hub 70` —— 或挖掉 70% 时刷新；
5. `/ibmine reset hub`、`/ibmine info hub`、`/ibmine list`、`/ibmine delete hub`。

示例 —— 每个矿场一种矿石（每次都要重新选区；`create` 后的第一个词是矿场名称）：

```
/ibmine create iron iron_ore
/ibmine create gold gold_ore
/ibmine create emerald emerald_ore
/ibmine create diamond diamond_ore
/ibmine create diamondblock diamond_block
/ibmine create iron2 stone:70 iron_ore:30
/ibmine interval iron 15
```

**副本模式 —— 自己搭建的矿场。** 按你想要的样子摆放方块（任意方块，包括模组方块），选区后执行 `/ibmine create hub copy`。插件会记住每个方块的确切位置，每次刷新都会恢复成同样的样子：矿石在原位，石头也在原位。改了设计？重新搭建后执行 `/ibmine copy hub`，新的样子就会被保存。副本保存在 `mines/<名称>.copy`。只保存方块，不保存箱子里的物品。`/ibmine set` 对副本矿场无效。

只有管理员（`ibeconomy.mine.admin`，op）能创建矿场 —— 玩家手里的斧头没有任何作用。

矿场内的玩家会被移到顶部。矿场保存在 `mines.yml`。占位符：`%ibeco_mine_hub_reset%`（距刷新时间）、`%ibeco_mine_hub_left%`（剩余百分比）。

<p align="center"><img src="images/screenshots/43-mine-mixed.png" alt="/ibmine create hub" width="640"><br><sub>/ibmine create hub</sub></p>

<p align="center"><img src="images/screenshots/44-mine-diamond-blocks.png" alt="/ibmine create diamondblock diamond_block" width="640"><br><sub>/ibmine create diamondblock diamond_block</sub></p>

<p align="center"><img src="images/screenshots/45-mine-info.png" alt="/ibmine info diamondblock" width="600"><br><sub>/ibmine info diamondblock</sub></p>

### 所得税

`income-tax.enabled: true`、`percent: 5` —— 所选收入的 5% 进入国库。`types` —— 哪些收入：默认 `EARN, SELL, SIGN_SELL`；也可用 `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, INTEREST`……`min-income`、`disabled-maps`。免税：`ibeconomy.tax.exempt`。

### 服务器目标（众筹）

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

也可以不改 config.yml，直接在游戏里：`/goal create fountain 100000 出生点喷泉`，然后 `/goal addcmd fountain broadcast 喷泉建好了！`（保存在 `goals.yml`；`/goal delete fountain` 删除）。

`/goal` —— 进度条，`/goal give fountain 500` —— 出资。达成目标后所有人都会收到消息并执行命令。`/goal reset fountain` —— 重新开始。占位符：`%ibeco_goal_fountain_percent%`、`_collected`、`_target`、`_left`、`_name`、`_mine`（+ `_formatted`/`_short`）。

### 邀请系统

新玩家在前 `claim-within-minutes`（60）分钟内输入 `/referral <邀请人>`。新玩家游戏满 `required-minutes`（120）后，双方都获得奖励：`reward-referrer`（500）和 `reward-invitee`（250），并执行 `commands`。同一 IP 的账号不能互相邀请（`block-same-ip`）；每位玩家最多计入 `max-per-player`（20）个邀请。`/referral` —— 查看你邀请了多少人。占位符：`%ibeco_referrals%`、`%ibeco_referrals_paid%`。

### 保险

`/insurance` —— 状态和价格，`/insurance buy 7` —— 投保 7 天（`price-per-day` 100，最多 `max-days` 30）。保险有效期间，死亡不损失金钱（`death-loss` 配置段）或损失更少 —— `cover-percent`。占位符：`%ibeco_insurance%`（剩余时间）、`%ibeco_insured%`。

### 玩家间借款

- `/lend Steve 1000 10 7` —— 以 10% 利率借给 Steve 1000，期限 7 天（他归还 1100）；
- `/lend accept` · `/lend deny` —— 借款人回应（2 分钟）；
- `/lend` —— 我的欠款和谁欠我，`/lend repay [编号] [金额]` —— 还款，可分期。

到期后，欠款会自动从借款人的钱中扣除（有多少扣多少），还清之前他不能转账。限制：`max-active-per-borrower`（3 —— 不能向 30 个人借钱）、`max-percent`（30）、`max-days`（14）、`min-amount`、`max-amount`。占位符：`%ibeco_debt%`、`%ibeco_lent%`。

<p align="center"><img src="images/screenshots/42-insurance-loans.png" alt="/insurance buy 30 · /lend · /lend repay" width="600"><br><sub>/insurance buy 30 · /lend · /lend repay</sub></p>

### 小号保护

插件会记住每位玩家最近的 IP。当金钱或物品在来自同一 IP 的账号之间流动时（`/pay`、`/trade`、`/lend`、`/referral`）：

- `mode: notify`（默认）—— 放行，拥有 `ibeconomy.protection.alerts` 的管理员会收到消息；
- `mode: block` —— 拒绝。

`checks` —— 检查哪些操作。不检查：`ibeconomy.alts.bypass`。每次情况都会写入 `admin-actions.log`。

### 兑换码（已就绪，默认关闭）

```yaml
promo-codes:
  enabled: true
  codes:
    START2027: {amount: 500, uses: 100, per-player: 1, expires: "2027-01-31"}
```

`/promo START2027`。兑换码还可以设置 `currency`、`permission` 和 `commands`。

### 基岩版菜单

安装 Geyser + Floodgate 后，手机和主机玩家会把插件的每个菜单 —— 银行、`/pay`、排行榜、商店、区域、管理菜单 —— 看作带按钮的表单。无需任何设置；没有 Floodgate 时一切照旧。关闭：`bedrock-menus.enabled: false`。

## 1.1.5 新功能

替换 jar 并重启服务器。新的 `join-message` 部分会自动添加到 `config.yml`，并且默认**开启**。

- **进入欢迎信息。** 玩家进入时（使用 AuthMe 时在 `/login` 之后）会看到用方块画出的头像，旁边显示：每张地图上的资金、红宝石等全局货币、银行存款、排行名次、未还贷款、每日奖励，以及 **[银行] [每日奖励] [记录]** 按钮。文字使用 `language` 设置的语言，支持全部 10 种语言。
- **跳过没有资金的地图。** `hide-maps`（默认 `hub, lobby, spawn`）永远不显示，`maps` 可手动选择地图，`hide-empty-maps: true` 跳过玩家一无所有的地图。
- **头像：** 来自 `head.url` 的 8×8 图片（按名字从 mc-heads.net 获取）。加载失败时显示 Steve 的脸；`head.enabled: false` 时只显示文字。
- **每日奖励发到正确的地图。** 在大厅中，`/daily` 会显示地图按钮，由玩家选择奖励发到哪里；`/daily <地图>` 直接发到该地图。大厅：`daily.hub-maps`（默认 `hub, lobby, spawn`）；允许的地图：`daily.reward-maps`（留空 — `world-groups` 中的所有地图）。
- `/ibeconomy welcome [玩家]` — 无需重新进入即可查看欢迎信息。
- **新占位符：** `%ibeco_balances%` / `%ibeco_balances_<货币>%` — 一行显示所有地图的资金（`Survival: $12,450 · Anarchy: $3,120`），`%ibeco_bank%` / `%ibeco_bank_<地图>%` — 银行存款。即使 `join-message.enabled: false`，`%ibeco_balances%` 也可用。 地图：`join-message.maps`（留空 — `world-groups` 中的所有地图），不含 `join-message.hide-maps`；名称来自 `group-names`；余额为 0 的地图也会显示。

<p align="center"><img src="images/screenshots/36-join-greeting.png?v=2" alt="进入欢迎信息" width="640"><br><sub>进入欢迎信息</sub></p>

<p align="center"><img src="images/screenshots/37-daily-map-choice.png" alt="在大厅中，/daily 会询问奖励发到哪张地图" width="640"><br><sub>在大厅中，/daily 会询问奖励发到哪张地图</sub></p>

**使用 CMI？** CMI 也会欢迎玩家（`plugins/CMI/config.yml` 中的 `Motd: welcomeMessage`）；IB Economy 启动时会在控制台提醒。只保留一个欢迎信息：

- 使用 IB Economy 的 — 在 CMI 的 `config.yml` 中设置 `Motd: none` 并执行 `/cmi reload`；如果 `plugins/CMI/Settings/EventCommands.yml` 中的 `joinServer` 执行 `cmi ctext ...`，也在那里设置 `Enabled: false`；
- 使用 CMI 的 — 设置 `join-message.enabled: false`，并在 `plugins/CMI/CustomText.yml` 的 `welcomeMessage` 文本中使用 IB Economy 占位符，例如：

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## 1.1.4 新功能

替换 jar 并重启服务器。`config.yml` 会自动更新：`update-check` 中旧的 `interval-hours` 变为 `interval-seconds`，并新增 `github-fallback`，其他设置保持不变。

- **更新检查可在更多服务器上工作。** 现在用与其他插件相同的方式访问 Spigot；在 1.1.2–1.1.3 中，某些核心（例如 Youer）上请求可能静默失败，因此没有提示。
- **GitHub Releases 作为备用。** 如果 Spigot 没有响应，插件会检查 GitHub Releases（`github-fallback: true`）；此时 [下载] 按钮指向 GitHub。
- **显示错误。** 检查失败时，控制台会显示一次原因（HTTP 代码或错误），恢复正常时再提示一行。
- **`/ibeconomy update`** — 立即检查并查看结果（即使 `enabled: false` 也可用）。
- **以秒为单位的间隔：** `interval-seconds`（至少 60）：`600` = 10 分钟，`1800` = 30 分钟，`3600` = 1 小时（默认），`10800` = 3 小时。默认开启，即使 `config.yml` 中缺少该部分。
- **管理菜单：** 玩家余额界面有 **← 返回** 按钮回到玩家列表，从那里打开的操作历史也有返回余额的按钮。

## 1.1.2 新功能

每个功能在 `config.yml` 中都有自己的部分和 `enabled: true/false`。更新后新部分会**自动追加到你的 config.yml 末尾**，新文本追加到 `lang/*.yml`。请完整重启服务器（不要用 `/reload`）。

| 功能 | `config.yml` 部分 | 默认 | 命令 |
|---|---|---|---|
| 安全交易：物品和金钱的共享窗口，双方都确认，关闭或退出时物品退回 | `trade` | 开 | `/trade <玩家>` |
| EssentialsX 风格的商店告示牌：`[Buy]`、`[Sell]`（服务器）和 `[Trade]`（箱子上的玩家商店） | `signs` | 开 | — |
| `/pay` 菜单：玩家头颅 → 金额 → 确认 | `pay-menu` | 开 | `/pay` |
| `/sell` 浮动价格：某物品卖得多时降价，每小时恢复 | `sell.floating` | 关 | `/worth` |
| 网站充值捐赠货币（仅限控制台） | `donations` | 开 | `ibtopup` |
| 排行榜全息图：富豪榜、本周收入榜、今日收入榜 | `holograms` | 开 | `/ibholo` |
| 面向玩家的公开排行榜页面，独立端口 8156 | `public-top` | 开 | — |
| 更新检查：有新版本时会在控制台提示，并在管理员进入时附下载链接提醒（Spigot；Spigot 无响应时用 GitHub Releases）。手动：`/ibeconomy update` | `update-check` | 开 | — |
| 进入欢迎信息：头像、每张地图的资金（不含大厅）、银行、排行、贷款、每日奖励和按钮。查看：`/ibeconomy welcome` | `join-message` | 开 | — |
| 网页面板图表：日、周、月、半年 | `stats` | 开 | 网页面板 |
| 从 CMI、XConomy、TheNewEconomy 导入 | — | — | `/ibe import cmi\|xconomy\|tne` |

**商店告示牌。** 第 1 行 — `[Buy]`、`[Sell]` 或 `[Trade]`；第 2 行 — 数量；第 3 行 — 物品 id（`diamond`）或 `hand`（手中的物品，含附魔和名称）；第 4 行 — 价格，`[Trade]` 写作 `B 100 : S 60`（买入价和卖出价）。价格后可写货币：`100 rubies`。`[Trade]` 放在箱子或木桶上：右键从中购买，左键向其出售，钱归店主。其他玩家无法打开、破坏、炸毁或用漏斗抽空商店箱子。

**网站充值。** 在你的商店（Tebex、EasyDonate、自建网站）中设置控制台命令 `ibtopup {player} {amount} {payment_id}`。商店只卖货币；等级和礼包在游戏内的 `/donateshop` 购买。只有控制台或 RCON 能执行（`donations.console-only: true`）；`ibeconomy.topup` 不授予任何人，包括 OP。可选按金额赠送奖励（`donations.bonus`）和聊天公告。

**全息图。** 站到想放的位置并执行 `/ibholo create <名称> top`、`week` 或 `day`，可加货币和地图：`/ibholo create spawn top dollars survival`。还有 `move`、`delete`、`list`、`refresh`。无需全息图插件（TextDisplay）；保存在 `holograms.yml`，每分钟刷新。周从周一算起，日从午夜算起；哪些操作计入收入在 `holograms.earn-types` 中设置。 地图可以是任意地图，不必是你所在的地图：在大厅放一个显示无政府地图榜单的全息图 — `/ibholo create anarchy_top top anarchy`，或用 `/ibholo set <名称> map <地图>` 更改已有全息图的地图（`here` — 所在地图）。货币和地图可按任意顺序填写。 自 1.1.3 起没有数量限制：可在任意地图放置任意数量、任意类型的全息图。名称可省略 — `/ibholo create top` 会自动命名为 `top-1`、`top-2` 等；已占用的名称不再移动旧全息图，而是建议一个空闲名称。所有全息图每分钟刷新（`refresh-minutes`）。玩家之间的转账（`/pay`、`/trade`、`[Trade]` 告示牌）不计为收入；如需计入，请在 `earn-types` 中加入 `PAY_IN`。

**公开排行榜页面。** 独立运行，不需要管理面板：`http://<服务器IP>:8156/` — 总榜、周榜和日榜，货币和地图标签，玩家头颅。在主机商处开放端口即可分享链接；`public-top.enabled: false` 可关闭。

## 1.1 新功能

下面每个功能在 `config.yml` 中都有独立的部分和 `enabled: true/false`；关闭的功能不会注册命令，也不会做任何事。从 1.0 升级后，新部分会**自动追加到你的 config.yml 末尾**（你的设置和注释保持不变）。修改数值后执行 `/ibeconomy reload`。

| 功能 | `config.yml` 部分 | 默认 | 命令 |
|---|---|---|---|
| 服务器国库：收取税费和手续费，发放奖品和贷款 | `treasury` | 开 | `/treasury` |
| 财富税：对超过门槛的部分按比例征收 | `wealth-tax` | 关 | — |
| 对 N 天未上线玩家征收的不活跃税 | `inactive-tax` | 关 | — |
| 带利息、期限、逾期罚款和禁止转账的贷款 | `loans` | 关 | `/loan` |
| 定期存款：资金锁定 N 天，利率更高 | `term-deposits` | 关 | `/termdeposit` |
| 按历史记录中的编号撤销任意操作 | `undo` | 开 | `/eco undo <编号>` |
| 经济统计：按类型显示产生和回收的资金 | `stats` | 开 | `/eco stats [天数]`、网页面板 |
| 指定地图上的死亡掉钱（给击杀者、变成支票或进入国库） | `death-loss` | 关 | — |
| 玩家悬赏 | `bounty` | 关 | `/bounty` |
| 带连续奖励和权限倍率的每日奖励 | `daily` | 开 | `/daily` |
| 每张地图独立奖池的彩票 | `lottery` | 关 | `/lottery` |
| 两名玩家之间的抛硬币 | `coinflip` | 关 | `/coinflip` |
| 向服务器出售物品，`prices.yml` 中按地图定价，每日上限 | `sell` | 关 | `/sell`、`/worth` |
| 基于 `shop.yml` 的捐赠货币商店 | `donation-shop` | 关 | `/donateshop` |
| 定期付款：按领地方块数收租、VIP 会费 | `subscriptions` | 关 | `/subscriptions` |
| 带发行账本防复制的实体硬币 | `coins` | 关 | `/coins` |
| 公会或城镇金库（通过 PlaceholderAPI 支持任意公会插件） | `clans` | 关 | `/clanbank` |
| 通过 DiscordSRV 的 Discord 机器人命令 | `discord-bot` | 关 | `!balance`、`!top` |
| 到账时的 ActionBar 和音效 | `notifications` | 开 | — |
| 每种货币的每日转账上限 | `pay-limit` | 关 | — |

其他新内容：记名支票 `/withdraw <金额> [货币] <玩家>`（`banknotes.personal`）、`group-names` 中的多语言地图名（`survival_group: {en: Survival, zh: 生存}`）、`network.run-global-tasks`（服务器网络中只有一台服务器计算税、彩票和存款）、供 NPC 和全息图使用的 `/ibe open <玩家> <菜单>`（Citizens、FancyNpcs、DecentHolograms：作为控制台命令执行），以及每条历史记录开头供 `/eco undo` 使用的 `#编号`。

**不要混淆：** **支票**（`/withdraw`，1.0 起就有，开启）是一张固定金额的纸，右键兑现一次；**抛硬币**（`/coinflip`，关闭）不是物品，而是两名玩家之间 50/50 的赌注；**实体硬币**（`/coins`，关闭）是以可堆叠金质物品（1、10、100）形式存在的钱。记名支票默认开启（`banknotes.personal: true`）。

## 命令

### 玩家

| 命令 | 别名 | 作用 | 权限 |
|---|---|---|---|
| `/balance [玩家] [货币]` | `bal`, `money` | 当前地图的余额；指定货币时显示所有地图 | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <玩家> <金额> [货币]` | | 转账。大额需要确认 | `ibeconomy.pay` |
| `/pay * <金额>` | | 给所有在线玩家转账 | `ibeconomy.pay.all` |
| `/baltop [货币] [地图] [页码] [text]` | `balancetop`, `moneytop` | 富豪榜（菜单或聊天）。参数顺序任意：`/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`；`text` — 在聊天中显示而不是菜单 | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | 接受或拒绝转账 | `ibeconomy.paytoggle` |
| `/withdraw <金额> [货币]` | `banknote` | 开支票 | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <金额\|all>\|upgrade\|info]` | | 银行；不带参数打开菜单 | `ibeconomy.bank` |
| `/exchange <从> <到> <金额>` | `convert` | 兑换货币 | `ibeconomy.exchange` |
| `/payrequest <玩家> <金额> [货币]` | `requestmoney` | 请求付款（可点击的 支付 / 拒绝） | `ibeconomy.payrequest` |
| `/history [货币] [页]` | `transactions` | 在菜单中查看自己的记录 | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | 共享账户：`create`、`deposit`、`withdraw`、`add`、`remove`、`delete`、`list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | 附加货币的命令（在其文件中设置） | `ibeconomy.balance` |
| `/withdraw <金额> [货币] <玩家>` | | 记名支票：只有该玩家可以兑现 | `ibeconomy.banknote.personal` |
| `/loan [take <金额>\|repay [金额\|all]]` | `credit` | 贷款 | `ibeconomy.loan` |
| `/termdeposit [open <方案> <金额>\|close <编号>]` | `term` | 定期存款 | `ibeconomy.termdeposit` |
| `/daily` | `reward` | 每日奖励 | `ibeconomy.daily` |
| `/lottery [buy [数量]]` | `lotto` | 彩票 | `ibeconomy.lottery` |
| `/bounty [list\|set <玩家> <金额>\|<玩家>]` | `hunt` | 悬赏 | `ibeconomy.bounty` |
| `/coinflip <玩家> <金额>` · `accept\|deny <玩家>` | `cf` | 抛硬币 | `ibeconomy.coinflip` |
| `/sell [hand\|all\|<物品>]` · `/worth [物品]` | | 向服务器出售物品、查看价格 | `ibeconomy.sell`、`ibeconomy.worth` |
| `/donateshop` | `dshop` | 捐赠商店 | `ibeconomy.shop` |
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

### 管理员

| 命令 | 作用 |
|---|---|
| `/eco give\|take\|set <玩家> <金额> [货币] [地图]` | 修改余额。赞助商店可加 `order:<id>`：同一订单永远不会发放两次 |
| `/eco reset <玩家> [货币] [地图]` | 恢复为初始余额 |
| `/eco history <玩家> [页] [货币]` | 操作记录 |
| `/rubies give\|take\|set <玩家> <金额>` | 附加货币的同类操作 |
| `/ibeconomy reload` | 重新加载配置、货币和文本 |
| `/ibeconomy info` · `currencies` · `groups` | 状态、货币列表、地图列表 |
| `/ibeconomy reset <货币> <地图\|all> <金额> [--force]` | 清空某地图的货币。受保护的货币需要 `--force` |
| `/ibeconomy startbalance <货币> <地图> <金额\|default>` | 某地图新玩家的初始余额 |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | 导入余额（CMI、XConomy 和 TNE 读取其 SQLite 数据库） |
| `/ibeconomy hide\|unhide <玩家>` | 在排行榜中隐藏玩家 |
| `/ibeconomy menu` | 管理菜单：玩家 → 余额，点击给予或扣除；「← 返回」回到玩家列表 |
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
| `/privat` · `info` · `add\|remove <玩家>` · `list` · `view` · `menu` · `toggle` | 方块领地 |
| `/privat repair` · `upgrade` · `shield <小时>` · `hide` · `effects` · `shop` · `sethome` | 领地：修复、护盾、隐藏、效果、商店 |
| `/phome [n]` · `/privat home [n]` | 传送到你的领地 |
| `/privat give <玩家> <种类> [数量]` · `delete` · `list <玩家>` | 管理员：领地 |
| `/lottery draw` | 立即开奖 |
| `/loan info <玩家>` · `forgive <玩家>` | 查看或免除玩家的贷款 |
| `/ibeconomy open <玩家> <top\|history\|bank\|shop\|命令...>` | 为玩家打开菜单（NPC、全息图、按钮） |
| `/ibholo create [名称] top\|week\|day [货币] [地图]` · `move` · `delete` · `list` · `refresh` | 任意地图的排行榜全息图（也可用 `/ibe holo`）；`/ibholo set <名称> map\|currency\|type\|size <值>` 修改已有全息图 |
| `ibtopup <玩家> <数量> [支付编号]` | 从控制台或网站充值捐赠货币；同一支付编号绝不会发放两次 |
| `/ibeconomy reset ...`（1.2.0） | 清档前：备份所有余额，并把地图排行保存为赛季 |
| `/realty add <区域> sale <价格> [货币] [世界]` · `add <区域> rent <价格> <天数> ...` · `remove\|free <区域>` | 上架 WorldGuard 区域、下架、收回 |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | 自动刷新的矿场 |
| `/goal create <id> <金额> [名称]` · `addcmd <id> <命令>` · `clearcmd` · `delete` · `reset <目标>` | 在游戏中开启服务器目标（goals.yml）、添加命令、删除、重新开始 |

`/ibeconomy` 也可以写成 `/ibe` 或 `/ibeco`。每个管理员操作都会写入 `admin-actions.log`。

<p align="center"><img src="images/screenshots/38-baltop-text.png" alt="/baltop anarchy text — 在聊天中显示单张地图的排行" width="640"><br><sub>/baltop anarchy text — 在聊天中显示单张地图的排行</sub></p>

## 权限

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
| `ibeconomy.update.notify` | op | 进入时提示 IB Economy 新版本 |
| `ibeconomy.topup` | 无人 | 玩家使用 `ibtopup`（仅当 `donations.console-only: false`）；控制台从不需要 |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | 所有人 | 1.2.0 玩家命令和收入 |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free`、`/ibmine`、`/goal reset` |
| `ibeconomy.toprewards` | 所有人 | `/toprewards` (1.2.1) |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | 所有人 | 领地、`/phome` |
| `ibeconomy.privat.admin` | op | 给予、删除、打开和破坏任何领地 |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | 无人 | 更多领地：`privat.limit.5` —— 每张地图 5 个 |
| `playtime-rewards.rewards.<名称>.permission` 中的任意权限（示例 `ibeconomy.reward.vip`） | 无人 | 对应的在线奖励（`mode: best` 时取最大者） |
| `ibeconomy.earn.vip` | 无人 | 怪物和矿石收入加成（`earnings.vip-bonus-percent`） |
| `ibeconomy.alts.bypass` | 无人 | 不受小号保护检查 |
| `ibeconomy.realty.unlimited` | 无人 | 区域数量不限 |
| `ibeconomy.referral.late` | 无人 | 超过 `claim-within-minutes` 后仍可 `/referral` |

`ibeconomy.protection.alerts`（op）也会收到小号提醒；`ibeconomy.tax.exempt` 同时免除所得税。

1.1 的所有管理员权限都包含在 `ibeconomy.admin` 中。LuckPerms 示例：`/lp group default permission set ibeconomy.coinflip false`（对玩家关闭某个命令）、`/lp group vip permission set ibeconomy.daily.vip true`、`/lp group admin permission set ibeconomy.tax.exempt true`。

普通玩家无法修改他人余额：所有此类命令都需要 `ibeconomy.eco` 或 `ibeconomy.admin`。

**让管理员不出现在排行榜。** 给玩家或权限组 `ibeconomy.top.exempt`，他就会从所有排行榜中消失：`/baltop`、排行榜菜单、排行榜占位符和网页面板。他的钱不受影响，自己的余额命令照常可用。LuckPerms 示例：`/lp group admin permission set ibeconomy.top.exempt true`。收回该权限（或设为 `false`）后，玩家下次进服或打开 `/baltop` 时就会重新出现在排行榜。注意：`*` 也包含此权限，所以拥有 `*` 的服主会被隐藏；想留在排行榜中，请显式设置：`/lp group owner permission set ibeconomy.top.exempt false`。

## 变量（PlaceholderAPI）

| 变量 | 值 |
|---|---|
| `%ibeco_balance%` | 当前地图的主货币 |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` |
| `%ibeco_balance_<货币>%` | 其他货币，例如 `%ibeco_balance_rubies%` |
| `%ibeco_balance_<货币>_<地图>%` | 指定地图的余额 |
| `%ibeco_top_<货币>_<n>_name%` · `_value` · `_value_formatted` | 排行榜第 `n` 名 |
| `%ibeco_top_<货币>_position%` | 玩家的排名 |
| `%ibeco_currency_<货币>_symbol%` · `_name` · `_plural` | 货币名称 |
| `%ibeco_group%` | 当前地图 |
| `%ibeco_server_total_<货币>%` | 服务器上该货币的总额 |
| `%ibeco_paytoggle%` | 是否接受转账 |
| `%ibeco_treasury%` · `%ibeco_treasury_<货币>[_<地图>]%` | 国库余额 |
| `%ibeco_toprewards_<周期>_left%` | 距离排行奖励发放的时间（`week`、`month`） |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | 领地：数量、上限、是否正在被突袭 |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | 玩家所在的领地 |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | 贷款：欠款、剩余时间、`true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | 定期存款：数量和总额 |
| `%ibeco_bounty%` | 玩家的悬赏 |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | 每日奖励 |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | 彩票 |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | 公会金库 |
| `%ibeco_pay_left[_<货币>]%` | 今天还能转出多少 |
| `%ibeco_balances%` · `%ibeco_balances_<货币>%` | 一行显示所有地图的资金（不含 `join-message.hide-maps`） |
| `%ibeco_bank%` · `%ibeco_bank_<地图>%` | 银行存款 |
| `%ibeco_season_<地图>%` · `%ibeco_hof_<地图>_<名次>_name%` · `_value` | 赛季：最新编号；最新赛季的排行 |
| `%ibeco_mine_<矿场>_reset%` · `%ibeco_mine_<矿场>_left%` | 矿场：距刷新时间、剩余百分比 |
| `%ibeco_earned_hour%` | 本小时从怪物和矿石赚到的钱 |
| `%ibeco_goal_<目标>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | 服务器目标 |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | 已邀请、已计入 |
| `%ibeco_insurance%` · `%ibeco_insured%` | 保险：剩余时间、`true/false` |
| `%ibeco_debt%` · `%ibeco_lent%` | 欠玩家的钱、别人欠你的钱 |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | 自己的区域、空闲的出售/出租 |

金额类变量末尾也可以加 `_formatted` 和 `_short`。

## 配置

**每项设置都在[配置指南](CONFIG.zh.md)中详细说明** —— 按部分列出并附默认值：`config.yml`、货币文件、`prices.yml` 和 `shop.yml`。

赞助商店用控制台命令发放赞助货币，例如 `rubies give {name} 100` 或 `eco give {name} 100 rubies order:{id}`。

## 网页面板

设置 `web-panel.enabled: true` 并重启。令牌会生成在 `plugins/IBEconomy/web-token.txt`。打开 `http://<服务器>:8765/` 并输入令牌。面板只显示数据，不能修改余额。若要从公网访问，请在前面加 HTTPS（nginx、Cloudflare Tunnel），或保留 `bind: 127.0.0.1` 并通过 SSH 隧道访问。

**图表（1.1.2）。** 统计页面显示一天、一周、一个月和半年的图表。面向玩家的独立公开排行榜页面见“1.1.2 新功能”部分。

## 开发者

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "任务奖励");
```

事件：`IBTransactionEvent`（可取消，转账前）和 `IBBalanceChangeEvent`（任何变化后）。

## 构建

```
gradle build
```

jar 会出现在 `build/libs/`。版本只在一个地方设置：`gradle.properties` 中的 `version=`。GitHub Actions 会构建每次 push；标签 `v1.0.0` 会发布 release（标签必须与 `gradle.properties` 一致）。

## 许可证

Copyright © 2026 Igrobar。保留所有权利。IB Economy 免费使用，但**不是开源软件**。完整文本：[LICENSE](../LICENSE)。

- **允许：** 从 GitHub 或 SpigotMC 下载插件，并在任意数量的服务器上使用（包括收费服务器）；修改其配置、语言和货币文件；编写通过其 API、Vault 或 PlaceholderAPI 使用它的插件。
- **未经作者书面许可禁止：** 修改代码、制作分支或修改版、在任何地方重新上传或分发插件或其代码、出售插件或将其放入收费整合包、删除作者名称。
- **申请许可：** 提交 [issue](https://github.com/mdreval/IBEconomy/issues) 或在 SpigotMC 上联系作者。

本插件不提供任何担保。
