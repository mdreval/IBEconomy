<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · **中文**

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
| `/treasury` · `give <玩家> <金额> [货币] [地图]` · `take <金额> [货币] [地图]` | 服务器国库 |
| `/lottery draw` | 立即开奖 |
| `/loan info <玩家>` · `forgive <玩家>` | 查看或免除玩家的贷款 |
| `/ibeconomy open <玩家> <top\|history\|bank\|shop\|命令...>` | 为玩家打开菜单（NPC、全息图、按钮） |
| `/ibholo create [名称] top\|week\|day [货币] [地图]` · `move` · `delete` · `list` · `refresh` | 任意地图的排行榜全息图（也可用 `/ibe holo`）；`/ibholo set <名称> map\|currency\|type\|size <值>` 修改已有全息图 |
| `ibtopup <玩家> <数量> [支付编号]` | 从控制台或网站充值捐赠货币；同一支付编号绝不会发放两次 |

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
| `ibeconomy.sign.admin` | op | 打开和破坏他人的商店箱子与告示牌 |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.update.notify` | op | 进入时提示 IB Economy 新版本 |
| `ibeconomy.topup` | 无人 | 玩家使用 `ibtopup`（仅当 `donations.console-only: false`）；控制台从不需要 |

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
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | 贷款：欠款、剩余时间、`true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | 定期存款：数量和总额 |
| `%ibeco_bounty%` | 玩家的悬赏 |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | 每日奖励 |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | 彩票 |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | 公会金库 |
| `%ibeco_pay_left[_<货币>]%` | 今天还能转出多少 |
| `%ibeco_balances%` · `%ibeco_balances_<货币>%` | 一行显示所有地图的资金（不含 `join-message.hide-maps`） |
| `%ibeco_bank%` · `%ibeco_bank_<地图>%` | 银行存款 |

金额类变量末尾也可以加 `_formatted` 和 `_short`。

## 配置

`config.yml` 带俄语和英语注释。主要部分：

- `language`、`use-player-language` — 消息语言；
- `economy-provider`、`external-mode` — 谁保管资金；
- `world-groups`、`group-names` — 地图；
- `storage` — SQLite（默认）或 MySQL/MariaDB；
- `pay` — 超过金额时确认，付款请求；
- `playtime-rewards` — 在线时长奖励；
- `banknotes`、`bank`、`exchange` — 第 2 阶段功能，每项都可关闭；
- `shared-accounts`、`protection`、`web-panel`、`discord`、`backups`；
- `commands` — 所有命令的名称和别名，或 `enabled: false`。
- 1.1 功能——每个都有自己的部分（见上方“1.1 新功能”）；`prices.yml`——`/sell` 价格，`shop.yml`——捐赠商店商品。两个文件都会在启用对应功能时生成。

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
