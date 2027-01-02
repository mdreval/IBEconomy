<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · **中文**

**完整指南，每个功能如何运作：** [English](GUIDE.md) · [Русский](GUIDE.ru.md) · [Українська](GUIDE.uk.md) · [Deutsch](GUIDE.de.md) · [Español](GUIDE.es.md) · [Français](GUIDE.fr.md) · [Polski](GUIDE.pl.md) · [Português](GUIDE.pt.md) · [Türkçe](GUIDE.tr.md) · [中文](GUIDE.zh.md)

**配置指南，每项设置详解：** [English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

**编辑器第 2 页的每个按钮：** [English](EDITOR.md) · [Русский](EDITOR.ru.md) · [Українська](EDITOR.uk.md) · [Deutsch](EDITOR.de.md) · [Español](EDITOR.es.md) · [Français](EDITOR.fr.md) · [Polski](EDITOR.pl.md) · [Português](EDITOR.pt.md) · [Türkçe](EDITOR.tr.md) · [中文](EDITOR.zh.md)

[奖品中的命令：可用的词](GUIDE.zh.md#command-words) · [面向开发者：API](API.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a> · <a href="https://hangar.papermc.io/mdreval/IBEconomy"><b>Hangar</b></a></p>

<p align="center">
  <a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" alt="每张地图的余额" height="110"></a>
  <a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" alt="交易记录" height="110"></a>
  <br>
  <a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" alt="银行" height="190"></a>
  <a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" alt="支票" height="190"></a>
  <a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" alt="富豪榜" height="190"></a>
</p>

# IB Economy

面向 Minecraft 服务器的多货币经济插件。一种用于商店和职业的主货币，任意数量的附加货币（例如赞助货币），每张地图独立余额，带利息的银行，支票，货币兑换，共享账户，防刷钱保护，备份和网页面板。基于模板的动画全息图，带可点击按钮，以及无需其他插件的自带 NPC 商人。内置箱子，带钥匙、限时等级和魔法图腾。内置九种游戏的赌场：抛硬币、奖池、崩盘、轮盘、扫雷、高塔、老虎机、二十一点、石头剪刀布。 免费使用；源代码公开可读，但不得重新发布或作为自己的插件发布。

## 功能

每个功能在 `config.yml` 中都有自己的 `enabled: true/false`。点击功能即可打开[指南](GUIDE.zh.md)中的对应章节。

| 章节 | 包含内容 |
|---|---|
| **[1.6.2 新增：三种决斗与五个首领](GUIDE.zh.md#duel-modes)** | [三种决斗](GUIDE.zh.md#duel-modes) · [决斗装备](GUIDE.zh.md#duel-kits) · [首领](GUIDE.zh.md#boss) · [两条血条](GUIDE.zh.md#boss-cmi-bar) |
| **[1.6.1 新内容：设置放在各自的文件里](GUIDE.zh.md#settings-files)** | [什么在哪里](GUIDE.zh.md#settings-files) · [每个部分及其文件](CONFIG.zh.md#config-files) |
| **[1.6.0 新功能：从哪里开始](GUIDE.zh.md#v160)** | [先勾选地图](GUIDE.zh.md#work-maps) · [PvP 竞技场](GUIDE.zh.md#pvp-arena) · [押注决斗](GUIDE.zh.md#duels) · [战斗模式](GUIDE.zh.md#combat-mode) · [事件：空投](GUIDE.zh.md#airdrop) · [事件：神秘商人](GUIDE.zh.md#secret-trader) · [事件：比赛](GUIDE.zh.md#contests) · [事件：Boss](GUIDE.zh.md#boss) · [快递](GUIDE.zh.md#courier) · [完整备份](GUIDE.zh.md#full-backup) · [编辑器，第 2 页](GUIDE.zh.md#editor-page-2) · [1.6.0：命令、权限、占位符、全息图和村民](GUIDE.zh.md#v160-lists) |
| **[1.5.8 新功能：在无政府地图之间转移物品](GUIDE.zh.md#item-transfer)** | [在无政府地图之间转移物品](GUIDE.zh.md#item-transfer) · [示例：4 张无政府地图，从头到尾](GUIDE.zh.md#item-transfer-example) · [插件的金斧：怎么拿](GUIDE.zh.md#golden-axe) · [自带名称和图标的菜单按钮](GUIDE.zh.md#menu-buttons) |
| **[1.5.7 新增：全部用鼠标，还有新手之路](GUIDE.zh.md#editor-menus)** | [用鼠标编辑菜单和第 9 格的时钟](GUIDE.zh.md#editor-menus) · [用窗口代替命令](GUIDE.zh.md#windows) · [用鼠标编辑捐赠商店和领地方块商店](GUIDE.zh.md#editor-shops) · [用鼠标编辑任务、职业、特权和奖励](GUIDE.zh.md#editor-rewards) · [新手之路](GUIDE.zh.md#newbie-path) · [多个一样的大厅：复制地图](GUIDE.zh.md#editor-copy) · [搜索设置](GUIDE.zh.md#editor-search) · [修改房子、矿场或锯木场的大小](GUIDE.zh.md#editor-resize) |
| **[1.5.4 新内容：商店、特权、伐木场、收购商、仓库](GUIDE.zh.md#v154)** | [分类商店](GUIDE.zh.md#server-shop) · [3×3 工具](GUIDE.zh.md#big-tools) · [地图菜单](GUIDE.zh.md#map-menus) · [特权](GUIDE.zh.md#ranks) · [礼包窗口](GUIDE.zh.md#kits-window) · [贴纸](GUIDE.zh.md#stickers) · [矿场与伐木场](GUIDE.zh.md#sawmill) · [收购商](GUIDE.zh.md#buyer) · [个人仓库](GUIDE.zh.md#personal-storage) · [铁匠](GUIDE.zh.md#smith) · [饮品](GUIDE.zh.md#drinks) · [付费公告](GUIDE.zh.md#announce) · [排行榜窗口](GUIDE.zh.md#tops-window) · [获奖屏幕](GUIDE.zh.md#win-screen) · [任务村民](GUIDE.zh.md#quest-npcs) · [公会：礼包、规则、禁言](GUIDE.zh.md#clan-extras) · [整包出售与交易记录](GUIDE.zh.md#sale-history) · [提示中的网站](GUIDE.zh.md#server-site) · **[TAB, CMI, LuckPerms](GUIDE.zh.md#tab-cmi-lp)** |
| **[入门](GUIDE.zh.md#getting-started)** | [安装](GUIDE.zh.md#installation) · [从其他插件迁移](GUIDE.zh.md#moving-in) · [谁来保管金钱](GUIDE.zh.md#economy-provider) · [群组服（BungeeCord、Velocity）](NETWORK.zh.md) |
| **[货币与地图](GUIDE.zh.md#currencies-and-maps)** | [货币](GUIDE.zh.md#currencies) · [地图](GUIDE.zh.md#maps) · [多个无政府地图](GUIDE.zh.md#several-anarchies) · [货币兑换](GUIDE.zh.md#exchange) · [跨地图转账](GUIDE.zh.md#map-transfer) · [赛季与名人堂](GUIDE.zh.md#seasons) |
| **[付款与交易](GUIDE.zh.md#paying-and-trading)** | [/pay、付款请求与头像菜单](GUIDE.zh.md#pay) · [安全的 /trade](GUIDE.zh.md#trade) · [商店告示牌](GUIDE.zh.md#signs) · [共享账户与公会银行](GUIDE.zh.md#shared-accounts) |
| **[银行与金钱工具](GUIDE.zh.md#bank-and-money-tools)** | [带利息的银行](GUIDE.zh.md#bank) · [纸币与硬币](GUIDE.zh.md#banknotes) · [贷款与存款](GUIDE.zh.md#loans) · [保险](GUIDE.zh.md#insurance) |
| **[赚钱](GUIDE.zh.md#earning-money)** | [在线奖励](GUIDE.zh.md#playtime-reward) · [每日奖励](GUIDE.zh.md#daily-reward) · [怪物与矿石收入](GUIDE.zh.md#mobs-and-ore) · [自动重置的矿场](GUIDE.zh.md#mines) · [/sell 与 /worth](GUIDE.zh.md#sell) · [推荐与兑换码](GUIDE.zh.md#referrals) · [周榜与月榜奖励](GUIDE.zh.md#top-rewards) |
| **[方块领地](GUIDE.zh.md#block-privates)** | 放置方块即生成 WorldGuard 区域：无政府为立方体，生存为整个高度，耐久、突袭、防突袭护盾、隐藏领地、效果、`/phome` |
| **[区域商店](GUIDE.zh.md#region-shop)** | 用所在地图的金钱出售和出租 WorldGuard 区域（房屋）：`/realty` |
| **[国库与税收](GUIDE.zh.md#treasury-and-taxes)** | [国库](GUIDE.zh.md#treasury) · [税收](GUIDE.zh.md#taxes) · [死亡损失金钱](GUIDE.zh.md#death-loss) |
| **[游戏与社区](GUIDE.zh.md#games-and-community)** | [悬赏](GUIDE.zh.md#bounties) · [彩票与抛硬币](GUIDE.zh.md#lottery) · [服务器目标](GUIDE.zh.md#server-goals) |
| **[商店与捐赠](GUIDE.zh.md#shops-and-donations)** | [捐赠商店](GUIDE.zh.md#donation-shop) · [网站充值](GUIDE.zh.md#website-top-up) · [定期付款](GUIDE.zh.md#subscriptions) |
| **[排行榜、全息图与界面](GUIDE.zh.md#tops-and-screens)** | [排行榜](GUIDE.zh.md#top) · [全息图](GUIDE.zh.md#holograms) · [登录欢迎](GUIDE.zh.md#join-greeting) · [公开排行榜与通知](GUIDE.zh.md#public-top) · [Bedrock 菜单](GUIDE.zh.md#bedrock) · [占位符](GUIDE.zh.md#placeholders) |
| **[保护与管理工具](GUIDE.zh.md#protection-and-admin)** | [防小号与异常检测](GUIDE.zh.md#alt-protection) · [撤销与统计](GUIDE.zh.md#undo-and-stats) · [备份](GUIDE.zh.md#backups) · [更新检查](GUIDE.zh.md#update-check) |
| **[Discord 与网页面板](GUIDE.zh.md#discord-and-web)** | Discord Webhook，通过 DiscordSRV 的 `!balance` 和 `!top`，带图表的只读网页面板 |
| **[语言、命令、API](GUIDE.zh.md#languages-and-api)** | 10 种语言，自定义命令名称和别名，面向开发者的 API 和事件 |
| **[商人（NPC）](GUIDE.zh.md#traders)** | [商店](GUIDE.zh.md#trader-shop) · [村民交易窗口](GUIDE.zh.md#trader-merchant) · [职员](GUIDE.zh.md#trader-clerks) |
| **[箱子和图腾](GUIDE.zh.md#cases)** | [钥匙](GUIDE.zh.md#case-keys) · [自建箱子](GUIDE.zh.md#case-own) · [奖品](GUIDE.zh.md#case-prizes) · [图腾](GUIDE.zh.md#totems) |
| **[赌场](GUIDE.zh.md#casino)** | [游戏](GUIDE.zh.md#casino-games) · [限制和税费](GUIDE.zh.md#casino-limits) · [老虎机](GUIDE.zh.md#casino-slots) · [全息图和 NPC](GUIDE.zh.md#casino-holograms) |
| **[拍卖行和邮箱](GUIDE.zh.md#auction)** | 每张地图的 `/ah` 用游戏币，`/dmarket` 用红宝石，带防狙击的出价，按等级的上限和税率，`/ibmail` 和包裹 |
| **[任务、通行证、活动](GUIDE.zh.md#quests)** | [每日和每周任务](GUIDE.zh.md#quests) · [赛季通行证（免费和 VIP 路线）](GUIDE.zh.md#season-pass) · [按计划的经济活动](GUIDE.zh.md#economy-events) |
| **[菜单、职业、加成、雕像（1.4.5）](GUIDE.zh.md#custom-menus)** | [自定义菜单——DeluxeMenus 文件直接可用](GUIDE.zh.md#custom-menus) · [在 NPC 处入职的职业](GUIDE.zh.md#jobs) · [加成 ×2](GUIDE.zh.md#boosters) · [排行雕像](GUIDE.zh.md#top-statues) · [菜单物品](GUIDE.zh.md#menu-items) · [菜单参数 · [connect]](GUIDE.zh.md#custom-menus) · [进入礼包](GUIDE.zh.md#join-kits) |
| **[成就 (1.5.1)](GUIDE.zh.md#achievements)** | 十个现成目标，含金钱、钥匙和称号，每张地图独立进度 |
| **[收藏 (1.5.1)](GUIDE.zh.md#collections)** | 上交鱼、矿石或花，获得金钱和钥匙；无政府和生存已备好 |
| **[服务器合同 (1.5.1)](GUIDE.zh.md#contracts)** | 「24 小时 5000 铁」：整张地图一起，按贡献分奖励 |
| **[现场拍卖 (1.5.1)](GUIDE.zh.md#live-auction)** | 服务器每小时拍卖稀有物品，聊天出价，被超过立即退款 |
| **[我的统计 (1.5.1)](GUIDE.zh.md#my-stats)** | 玩家的钱从哪来到哪去，带柱状图 |
| **[赞助商店送礼 (1.5.1)](GUIDE.zh.md#gifts)** | 为朋友购买商品，离线也可以 |
| **[用鼠标编辑箱子 (1.5.1)](GUIDE.zh.md#case-editor)** | 点击设置奖品、概率和稀有度，每张地图独立 |
| **[检查设置 (1.5.1)](GUIDE.zh.md#doctor)** | 找出刷钱漏洞、未归类世界和无效奖品；不做修改 |
| **[来自 ShopGUI+ 和 EconomyShopGUI 的商店 (1.5.1)](GUIDE.zh.md#shop-import)** | 一条命令把它们的商店变成菜单，带预览 |
| **[网站管理与 Discord 报告 (1.5.1)](GUIDE.zh.md#web-manage)** | 网站上的金钱、价格和功能；Discord 每日摘要。默认关闭 |
| **[定时重置金钱 (1.5.1)](GUIDE.zh.md#wipe-schedule)** | 按日期重置，含提醒、赛季存档和奖品。默认关闭 |
| **[公会（1.5.2 → 1.5.3）](GUIDE.zh.md#clan-system)** | [基地：公会之心](GUIDE.zh.md#clan-base) · [任务](GUIDE.zh.md#clan-tasks) · [工资与奖金](GUIDE.zh.md#clan-salary) · [联盟](GUIDE.zh.md#clan-allies) · [战争](GUIDE.zh.md#clan-war) · [据点](GUIDE.zh.md#clan-points) · [第一个公会，一步一步来](GUIDE.zh.md#clan-first-steps) · [/clan 菜单的所有按钮](GUIDE.zh.md#clan-menu) · [金库](GUIDE.zh.md#clan-bank) · [向公会开放你的领地](GUIDE.zh.md#clan-privat) · [公会标签](GUIDE.zh.md#clan-tags) · [TAB 和聊天中的标签，一步一步来](GUIDE.zh.md#clan-tab-chat) · [clans/clans.yml 中可以修改什么](GUIDE.zh.md#clan-config) · [如果有问题](GUIDE.zh.md#clan-help) |
| **[赞助市场、击杀与时长榜、头顶文字（1.5.2）](GUIDE.zh.md#v152)** | [赞助市场：/dmarket](GUIDE.zh.md#donation-market) · [击杀榜和在线时长榜](GUIDE.zh.md#player-tops) · [这些排行榜的奖励](GUIDE.zh.md#activity-rewards) · [NPC、箱子和雕像头顶的文字](GUIDE.zh.md#labels) |
| **[所有全息图及其命令](GUIDE.zh.md#all-holograms)** | `/ibholo create ...` |
| **[设置向导 (1.5.0)](GUIDE.zh.md#setup-wizard)** | 为新服务器准备的七个鼠标问题；按「完成」前不做任何改变 |
| **[游戏内编辑器 (1.5.0)](GUIDE.zh.md#editor)** | 用鼠标修改价格、商人商品、礼包、付费命令和功能，无需 yml |
| **[就地放置和修改一切（1.5.6）](GUIDE.zh.md#editor-place)** | 用鼠标管理全息图、按钮、村民、雕像、箱子、矿场和房产：Shift+右键打开卡片，时钟可撤销错误 · [列表是怎样排列的](GUIDE.zh.md#editor-lists) · [现成做法](GUIDE.zh.md#editor-recipes) |
| **[求购单 (1.5.0)](GUIDE.zh.md#orders)** | 玩家写下需要什么、出价多少；资金冻结，可分批交付，物品进入 `/ibmail` |
| **[交易所与价格历史 (1.5.0)](GUIDE.zh.md#market)** | 带图表和上限的浮动价格；物品在拍卖行的真实成交价 |
| **[玩家商店：橱窗与搜索 (1.5.0)](GUIDE.zh.md#player-shops)** | 商品悬浮在商店箱子上方；`/findshop` 找到更便宜的地方 |
| **[自动出售箱与魔杖 (1.5.0)](GUIDE.zh.md#sell-chests)** | 按 `/sell` 价格出售，有硬性每日上限 |
| **[付费命令 (1.5.0)](GUIDE.zh.md#command-costs)** | 为任意插件的任意命令定价，可用任意货币 |
| **[投票奖励 (1.5.0)](GUIDE.zh.md#votes)** | 通过 Votifier 发放钱、钥匙、连续奖励和共同目标 |
| **[自动平衡 (1.5.0)](GUIDE.zh.md#auto-balance)** | 货币增长过快时略微调整收入；默认关闭 |
| **[刷物品检测 (1.5.0)](GUIDE.zh.md#dupe-watch)** | 提醒管理人员注意凭空出现的贵重物品 |

## 截图

<details>
<summary><b>显示 113 张截图</b></summary>

<table>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.2-duel-modes.png"><img src="images/gallery/1.6.2-duel-modes.png" width="560"></a><br><sub>三种决斗与战斗侧边栏 (1.6.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.2-bosses.png"><img src="images/gallery/1.6.2-bosses.png" width="560"></a><br><sub>五个首领：各自的等级、生命与伤害 (1.6.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.2-shop-gear.png"><img src="images/gallery/1.6.2-shop-gear.png" width="560"></a><br><sub>无政府商店的装备：盾牌、符文与图腾、特殊商品 (1.6.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.2-power-blocks.png"><img src="images/gallery/1.6.2-power-blocks.png" width="560"></a><br><sub>强化方块：商店中的分类、区块加载器与超级熔炉 (1.6.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.2-multi-tool.png"><img src="images/gallery/1.6.2-multi-tool.png" width="560"></a><br><sub>3×3 多功能工具：四种工具合一 (1.6.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.2-history.png"><img src="images/gallery/1.6.2-history.png" width="560"></a><br><sub>聊天中的 /eco history 及筛选：商店、转账、银行、工作、游戏、管理员、税 (1.6.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.2-audit.png"><img src="images/gallery/1.6.2-audit.png" width="560"></a><br><sub>/eco audit：所有玩家的最新操作 (1.6.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.2-duel-kit.png"><img src="images/gallery/1.6.2-duel-kit.png" width="380"></a><br><sub>套装内容：点击加一个，右键减一个 (1.6.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.2-boss-card.png"><img src="images/gallery/1.6.2-boss-card.png" width="380"></a><br><sub>首领卡片：一切都用鼠标修改 (1.6.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-arena.png"><img src="images/gallery/1.6.0-arena.png" width="560"></a><br><sub>PvP 竞技场：带穹顶的隐形围栏、入口和出口村民、计分板和排行榜 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-arena-editor.png"><img src="images/gallery/1.6.0-arena-editor.png" width="560"></a><br><sub>编辑器中的竞技场：列表、PvP 竞技场和决斗竞技场的按钮 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-duels.png"><img src="images/gallery/1.6.0-duels.png" width="560"></a><br><sub>决斗：穹顶下的竞技场、村民、战斗开始、计分板和窗口 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-battle-items.png"><img src="images/gallery/1.6.0-battle-items.png" width="560"></a><br><sub>战斗物品：全息图、窗口、陷阱及其配方、捐赠商店 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-events.png"><img src="images/gallery/1.6.0-events.png" width="560"></a><br><sub>活动：地图全息图，空投、比赛和神秘商人的设置，比赛进度条 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-airdrop-trader.png"><img src="images/gallery/1.6.0-airdrop-trader.png" width="560"></a><br><sub>打开的空投及其内容、神秘商人和他的商品 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-teleport.png"><img src="images/gallery/1.6.0-teleport.png" width="560"></a><br><sub>只有管理员能看到的传送按钮 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-boss.png"><img src="images/gallery/1.6.0-boss.png" width="560"></a><br><sub>竞技场中的两个 Boss 及其仆从、Boss 全息图和死亡宝箱 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-courier.png"><img src="images/gallery/1.6.0-courier.png" width="560"></a><br><sub>快递员：村民、收件人、窗口、指南针和报酬 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-editor.png"><img src="images/gallery/1.6.0-editor.png" width="560"></a><br><sub>编辑器第 2 页、各地图商店和快递员设置 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.6.0-vapes.png"><img src="images/gallery/1.6.0-vapes.png" width="560"></a><br><sub>电子烟：生存商店中的类别、开关和 /drinks 菜单。初始关闭 (1.6.0)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.8-moving.png"><img src="images/gallery/1.5.8-moving.png" width="560"></a><br><sub>转移物品：村民、放物品并显示价格的窗口、选择无政府地图 (1.5.8)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.8-button.png"><img src="images/gallery/1.5.8-button.png" width="560"></a><br><sub>新按钮、由插件翻译的行，以及“使用插件外观” (1.5.8)</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/gallery/1.5.7-path.png"><img src="images/gallery/1.5.7-path.png" width="280"></a><br><sub>/path：新手之路窗口 (1.5.7)</sub></td><td align="center" width="33%"><a href="images/gallery/1.5.7-menus.png"><img src="images/gallery/1.5.7-menus.png" width="280"></a><br><sub>编辑器中的大厅菜单、它的设置、标题颜色和空格填充 (1.5.8)</sub></td><td align="center" width="33%"><a href="images/gallery/1.5.7-shop.png"><img src="images/gallery/1.5.7-shop.png" width="280"></a><br><sub>在编辑器中装饰过的捐赠商店、特权和地图选择。这只是示例，你可以随意设计自己的 (1.5.8)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.7-windows.png"><img src="images/gallery/1.5.7-windows.png" width="560"></a><br><sub>窗口：服务器目标、邀请好友、地图间转账、国库、我的领地 (1.5.7)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.7-copy.png"><img src="images/gallery/1.5.7-copy.png" width="560"></a><br><sub>复制哪个大厅 · 复制什么、放到哪里 (1.5.7)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.7-search.png"><img src="images/gallery/1.5.7-search.png" width="560"></a><br><sub>/ibe search tax：有关税收的设置 (1.5.7)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.6-hub.png"><img src="images/gallery/1.5.6-hub.png" width="560"></a><br><sub>大厅牌子、摊位里的商人、RTP 区域 (1.5.6)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.6-editor.png"><img src="images/gallery/1.5.6-editor.png" width="560"></a><br><sub>编辑器和撤销：最近的操作，点击一次撤销最后一步 (1.5.6)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.6-place.png"><img src="images/gallery/1.5.6-place.png" width="560"></a><br><sub>按分类排列的全息图、商人、排行雕像和箱子 (1.5.6)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.6-lists.png"><img src="images/gallery/1.5.6-lists.png" width="560"></a><br><sub>所有商人和“附近有什么” (1.5.6)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.6-cards.png"><img src="images/gallery/1.5.6-cards.png" width="560"></a><br><sub>全息图卡片和村民卡片 (1.5.6)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.6-tops.png"><img src="images/gallery/1.5.6-tops.png" width="560"></a><br><sub>最富有玩家和公会的领奖台；排行榜及其奖励 (1.5.6)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.6-mine.png"><img src="images/gallery/1.5.6-mine.png" width="560"></a><br><sub>矿场和收购商；显示玩家自己等级的矿场与伐木场全息图 (1.5.6)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.6-realty.png"><img src="images/gallery/1.5.6-realty.png" width="560"></a><br><sub>新的待售房屋和墙上的牌子 (1.5.6)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-map-menus.png"><img src="images/gallery/1.5.4-map-menus.png" width="560"></a><br><sub>在编辑器中装饰过的大厅、无政府和生存菜单。这只是示例：颜色、边框和按钮由你决定 (1.5.8)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-shop.png"><img src="images/gallery/1.5.4-shop.png" width="560"></a><br><sub>分类商店：生存、无政府、方块、价格、刷怪笼 (1.5.4)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-shop-sections.png"><img src="images/gallery/1.5.4-shop-sections.png" width="560"></a><br><sub>装备：护甲、武器、工具、战斗、药水、附魔书 (1.5.4)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-big-tools.png"><img src="images/gallery/1.5.4-big-tools.png" width="560"></a><br><sub>3×3 工具 (1.5.4)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-privileges.png"><img src="images/gallery/1.5.4-privileges.png" width="560"></a><br><sub>特权：各自的内容与价格 (1.5.4)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-kits.png"><img src="images/gallery/1.5.4-kits.png" width="560"></a><br><sub>礼包窗口 (1.5.4)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-perks-stickers.png"><img src="images/gallery/1.5.4-perks-stickers.png" width="560"></a><br><sub>我的特效、贴纸及其聊天效果 (1.5.4)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-buyer.png"><img src="images/gallery/1.5.4-buyer.png" width="560"></a><br><sub>收购商：类别、升级、出售窗口 (1.5.4)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-villagers.png"><img src="images/gallery/1.5.4-villagers.png" width="560"></a><br><sub>现成村民：收购商、酒保、工头、仓库管理员 (1.5.4)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-quest-drinks.png"><img src="images/gallery/1.5.4-quest-drinks.png" width="560"></a><br><sub>任务村民、带效果的饮品与铁匠 (1.5.4)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.4-mine-sawmill.png"><img src="images/gallery/1.5.4-mine-sawmill.png" width="560"></a><br><sub>矿场与伐木场：计分板、砍树、报酬 (1.5.4)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.3-clan-base.png"><img src="images/gallery/1.5.3-clan-base.png" width="560"></a><br><sub>公会之心与文字、购买基地和护盾 (1.5.3)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.3-clan-menu.png"><img src="images/gallery/1.5.3-clan-menu.png" width="560"></a><br><sub>公会菜单、职位、每周任务和增益 (1.5.3)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.3-clan-wars.png"><img src="images/gallery/1.5.3-clan-wars.png" width="560"></a><br><sub>战争、联盟、公会排行和名人堂 (1.5.3)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.3-clan-holograms.png"><img src="images/gallery/1.5.3-clan-holograms.png" width="560"></a><br><sub>全息图 <code>clan-wars</code>、<code>clans-wins</code>、<code>clans-fame</code> (1.5.3)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.2-clans.png"><img src="images/gallery/1.5.2-clans.png" width="560"></a><br><sub>公会菜单、仓库和金库 (1.5.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.2-clan-tags.png"><img src="images/gallery/1.5.2-clan-tags.png" width="560"></a><br><sub>标签样式、公会图标和聊天中的排行 (1.5.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.2-tops.png"><img src="images/gallery/1.5.2-tops.png" width="560"></a><br><sub>奖励板、在线排行、名人堂、公会排行 (1.5.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.2-dmarket.png"><img src="images/gallery/1.5.2-dmarket.png" width="560"></a><br><sub>捐赠市场：菜单、全息和按钮 (1.5.2)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.1-achievements-collections.png"><img src="images/gallery/1.5.1-achievements-collections.png" width="560"></a><br><sub>成就和收藏 (1.5.1)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.1-contracts-auction.png"><img src="images/gallery/1.5.1-contracts-auction.png" width="560"></a><br><sub>合同、现场拍卖、礼物 (1.5.1)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.1-holograms.png"><img src="images/gallery/1.5.1-holograms.png" width="560"></a><br><sub>全息：合同、成就、现场拍卖 (1.5.1)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.1-case-editor.png"><img src="images/gallery/1.5.1-case-editor.png" width="560"></a><br><sub>编辑器和鼠标编辑箱子 (1.5.1)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.1-stats.png"><img src="images/gallery/1.5.1-stats.png" width="560"></a><br><sub>我的统计：日、周、月 (1.5.1)</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.0-setup-editor.png"><img src="images/gallery/1.5.0-setup-editor.png" width="560"></a><br><sub>设置向导、游戏内编辑器、功能开关、礼包、付费命令（1.5.0）</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.0-market-orders-shops.png"><img src="images/gallery/1.5.0-market-orders-shops.png" width="560"></a><br><sub>交易所、求购、玩家商店搜索、价格历史和商店展示（1.5.0）</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.0-holograms.png"><img src="images/gallery/1.5.0-holograms.png" width="560"></a><br><sub>全息图：地图的市场价格和求购单，也可从大厅打开（1.5.0）</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.5.0-menus.png"><img src="images/gallery/1.5.0-menus.png" width="560"></a><br><sub>管理区与自动出售箱窗口（1.5.0）</sub></td></tr>
<tr><td align="center" width="33%" colspan="3"><a href="images/gallery/1.4.8-traders.png"><img src="images/gallery/1.4.8-traders.png" width="560"></a><br><sub>商人菜单（1.4.8）：商人的所有按钮、NPC 和全息图都打开同一家共享商店</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/gallery/1.5.2-ibmenu.png"><img src="images/gallery/1.5.2-ibmenu.png" width="260"></a><br><sub>/ibmenu 菜单的两页</sub></td><td align="center" width="33%"><a href="images/gallery/1.4.5-jobs-boosters-statues.png"><img src="images/gallery/1.4.5-jobs-boosters-statues.png" width="260"></a><br><sub>领奖台上带玩家皮肤的排行雕像、按动作付费的职业、加成器</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/gallery/1.4.3-main-menu.png"><img src="images/gallery/1.4.3-main-menu.png" width="260"></a><br><sub>主菜单 /ibmenu：所有功能在一个窗口中（1.21.6+），管理员部分，转账与管理表单</sub></td><td align="center" width="33%"><a href="images/gallery/1.4.3-bank-deposits.png"><img src="images/gallery/1.4.3-bank-deposits.png" width="260"></a><br><sub>银行、兑换、每日奖励、定期存款和金额表单 —— 带输入框的窗口</sub></td><td align="center" width="33%"><a href="images/gallery/1.4.3-windows.png"><img src="images/gallery/1.4.3-windows.png" width="260"></a><br><sub>窗口：悬赏、保险、共享账户、排行、服务器目标、彩票</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/gallery/1.4.0-auction.png"><img src="images/gallery/1.4.0-auction.png" width="260"></a><br><sub>一张地图的拍卖行：分类、排序、我的拍品、邮箱</sub></td><td align="center" width="33%"><a href="images/gallery/1.4.0-quests-pass-events.png"><img src="images/gallery/1.4.0-quests-pass-events.png" width="260"></a><br><sub>一张地图的任务和赛季通行证 · 菜单和聊天中的活动列表</sub></td><td align="center" width="33%"><a href="images/gallery/1.4.0-holograms.png"><img src="images/gallery/1.4.0-holograms.png" width="260"></a><br><sub>全息图：两张地图的拍卖行、赛季通行证、任务、经济活动、本月任务达人和最佳卖家</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/gallery/1.3.3-casino-games.png"><img src="images/gallery/1.3.3-casino-games.png" width="260"></a><br><sub>赌场：九种游戏的菜单、老虎机、高塔、扫雷、轮盘、奖池、抛硬币面板</sub></td><td align="center" width="33%"><a href="images/gallery/1.3.3-casino-holograms.png"><img src="images/gallery/1.3.3-casino-holograms.png" width="260"></a><br><sub>任意地图的赌场全息图：排行、轮盘、崩盘、抛硬币、奖池</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="260"></a><br><sub>五个内置箱子：上方文字、周围粒子——各有不同</sub></td><td align="center" width="33%"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="260"></a><br><sub>箱子菜单、转盘、选牌、方块上开启、商店里的实体钥匙和 /ibcase keys</sub></td><td align="center" width="33%"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="260"></a><br><sub>模板商人：商店、职员、硬币商人——名称跟随玩家语言</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="260"></a><br><sub>全息图模板：个人余额、经济、活动、汇率、目标、名人堂、公告板、彩票、矿场、房产、排行榜、国库、欢迎</sub></td><td align="center" width="33%"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="260"></a><br><sub>按钮：邀请好友、全部出售、赞助商店、保险、转账、领地方块、悬赏、历史、共享账户、银行</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" width="260"></a><br><sub>每张地图的余额</sub></td><td align="center" width="33%"><a href="images/screenshots/02-playtime-reward.png"><img src="images/screenshots/02-playtime-reward.png" width="260"></a><br><sub>在线时长奖励</sub></td><td align="center" width="33%"><a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="260"></a><br><sub>富豪榜</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="260"></a><br><sub>银行</sub></td><td align="center" width="33%"><a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" width="260"></a><br><sub>支票</sub></td><td align="center" width="33%"><a href="images/screenshots/05-banknote-cash.png"><img src="images/screenshots/05-banknote-cash.png" width="260"></a><br><sub>兑现支票</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="260"></a><br><sub>交易记录</sub></td><td align="center" width="33%"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="260"></a><br><sub>汇率</sub></td><td align="center" width="33%"><a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="260"></a><br><sub>管理员菜单</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="260"></a><br><sub>共享账户</sub></td><td align="center" width="33%"><a href="images/screenshots/07-info.png"><img src="images/screenshots/07-info.png" width="260"></a><br><sub>插件信息</sub></td><td align="center" width="33%"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="260"></a><br><sub>计分板上的占位符</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/14-discord-bot.png"><img src="images/screenshots/14-discord-bot.png" width="260"></a><br><sub>Discord 机器人：!balance 和 !top</sub></td><td align="center" width="33%"><a href="images/screenshots/13-discord-notifications.png"><img src="images/screenshots/13-discord-notifications.png" width="260"></a><br><sub>Discord：大额转账和管理员操作</sub></td><td align="center" width="33%"><a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="260"></a><br><sub>大额转账确认</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/16-eco-stats.png"><img src="images/screenshots/16-eco-stats.png" width="260"></a><br><sub>经济统计：/eco stats</sub></td><td align="center" width="33%"><a href="images/screenshots/17-discord-top-maps.png"><img src="images/screenshots/17-discord-top-maps.png" width="260"></a><br><sub>Discord：多张地图的 !top</sub></td><td align="center" width="33%"><a href="images/screenshots/18-history-undo.png"><img src="images/screenshots/18-history-undo.png" width="260"></a><br><sub>历史记录：点击某行即可撤销</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/21-term-deposits.png"><img src="images/screenshots/21-term-deposits.png" width="260"></a><br><sub>定期存款：返还多少、何时返还</sub></td><td align="center" width="33%"><a href="images/screenshots/19-donation-shop.png"><img src="images/screenshots/19-donation-shop.png" width="260"></a><br><sub>捐赠商店</sub></td><td align="center" width="33%"><a href="images/screenshots/20-personal-banknote.png"><img src="images/screenshots/20-personal-banknote.png" width="260"></a><br><sub>记名支票</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/22-loan.png"><img src="images/screenshots/22-loan.png" width="260"></a><br><sub>贷款</sub></td><td align="center" width="33%"><a href="images/screenshots/23-lottery.png"><img src="images/screenshots/23-lottery.png" width="260"></a><br><sub>彩票</sub></td><td align="center" width="33%"><a href="images/screenshots/24-daily-sell.png"><img src="images/screenshots/24-daily-sell.png" width="260"></a><br><sub>每日奖励和 /sell</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/26-trade-window.png"><img src="images/screenshots/26-trade-window.png" width="260"></a><br><sub>安全交易：窗口的两半</sub></td><td align="center" width="33%"><a href="images/screenshots/25-trade-request.png"><img src="images/screenshots/25-trade-request.png" width="260"></a><br><sub>带按钮的交易请求</sub></td><td align="center" width="33%"><a href="images/screenshots/27-trade-amount.png"><img src="images/screenshots/27-trade-amount.png" width="260"></a><br><sub>输入自定义金额</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/28-hologram-top.png"><img src="images/screenshots/28-hologram-top.png" width="260"></a><br><sub>全息图：富豪榜</sub></td><td align="center" width="33%"><a href="images/screenshots/29-hologram-week.png"><img src="images/screenshots/29-hologram-week.png" width="260"></a><br><sub>全息图：本周收入榜</sub></td><td align="center" width="33%"><a href="images/screenshots/30-hologram-day.png"><img src="images/screenshots/30-hologram-day.png" width="260"></a><br><sub>全息图：今日收入榜</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/31-sign-buy.png"><img src="images/screenshots/31-sign-buy.png" width="260"></a><br><sub>[Buy] 告示牌</sub></td><td align="center" width="33%"><a href="images/screenshots/32-sign-trade.png"><img src="images/screenshots/32-sign-trade.png" width="260"></a><br><sub>箱子上的 [Trade] 告示牌</sub></td><td align="center" width="33%"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="260"></a><br><sub>/insurance · 玩家间 /lend</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="260"></a><br><sub>在大厅 /daily 询问地图</sub></td><td align="center" width="33%"><a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="260"></a><br><sub>混合矿场</sub></td><td align="center" width="33%"><a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="260"></a><br><sub>单一方块矿场</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/gallery/1.5.2-privates.png"><img src="images/gallery/1.5.2-privates.png" width="260"></a><br><sub>各种领地：所有者、大小、心形耐久、防突袭状态、编号</sub></td><td align="center" width="33%"><a href="images/gallery/1.5.2-privat-menus.png"><img src="images/gallery/1.5.2-privat-menus.png" width="260"></a><br><sub>领地商店 · 领地菜单 · 标签行 · 对公会开放 · 防突袭</sub></td><td align="center" width="33%"><a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="260"></a><br><sub>/realty 菜单</sub></td></tr>
<tr><td align="center" width="33%"><a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="260"></a><br><sub>/realty list 与 info</sub></td><td align="center" width="33%"><a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="260"></a><br><sub>/baltop anarchy text</sub></td><td align="center" width="33%"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="260"></a><br><sub>登录欢迎</sub></td></tr>
</table>

</details>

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

如果装有其他经济插件（CMI、EssentialsX、EasyEco……），请先阅读[兼容模式](GUIDE.zh.md#economy-provider)。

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

## 命令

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
| `/shop [category]` | | 本地图商店 | `ibeconomy.shop.use` |
| `/ranks` · `/ranks my` · `/ranks prefix <text>` | | 特权；自己的特性；自定义前缀 | `ibeconomy.ranks` |
| `/ranks removeprefix\|removejoin <player>` | | 移除玩家前缀或进服消息 | `ibeconomy.ranks.admin` |
| `/ibkit` | | 礼包窗口 | `ibeconomy.kit` |
| `/stickers` · `/stickers off` | | 贴纸；取下 | `ibeconomy.stickers` |
| `/stickers give <player> <pack\|all>` | | 赠送贴纸包 | `ibeconomy.stickers.admin` |
| `/buyer [put\|auto\|category]` | | 收购商、出售窗口、自动出售 | `ibeconomy.buyer` |
| `/storage [page]` | | 个人仓库 | `ibeconomy.storage` |
| `/smith` | | 修理与附魔 | `ibeconomy.smith` |
| `/drinks` | | 带效果的饮品 | `ibeconomy.drinks` |
| `/announce <text>` | | 付费公告 | `ibeconomy.announce` |
| `/tops [kind] [period] [map]` | | 排行榜窗口 | `ibeconomy.tops` |
| `/helpers [name]` | | 任务村民 | `ibeconomy.helpers` |
| `/ah sellinv <price> [all]` · `/ah sales` | | 整包出售；交易记录 | `ibeconomy.auction` |
| `/clan kit\|rules\|mute\|unmute` | | 礼包、规则、禁言 | `ibeconomy.clan` |
| `/ibtool give <player> <tool>` | | 发放 3×3 工具 | `ibeconomy.bigtools.admin` |
| `/ibmine create <name> starter\|rich\|nether\|gems\|forest` · `/ibmine trees <name>` | | 现成矿场或伐木场；重新查找树木 | `ibeconomy.mine.admin` |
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
| `/quests` | `tasks` | 每日和每周任务 | `ibeconomy.quests` |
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
| `/ibe search <词>` · `/ibe find`（1.5.7） | 搜索设置 |
| `/path start\|stop [玩家]`（1.5.7） | 重新开始或取消新手之路 |
| `/ibe setup` · `/ibe editor` · `/ibe language <auto\|ru\|en…>` | 设置向导 · 编辑器 |
| `/sellchest give <player> [n]` · `/sellwand give <player> [uses]` | 给予自动出售箱 · 魔杖（0 — 无限） |
| `/vote test <player>` | 测试投票 |
| `/autobalance` · `run` · `reset` | 自动平衡：报告 · 立即计算 · 恢复 100% |
| `/dupecheck` · `/dupecheck <player>` | 刷物品警报 · 玩家的贵重物品 |

`/ibeconomy` 也可以写成 `/ibe` 或 `/ibeco`。每个管理员操作都会写入 `admin-actions.log`。

</details>

## 权限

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
| `ibeconomy.trader.remote` | false | 1.4.8：不走到 NPC 而用菜单按钮打开商人（`…remote.<商店>` —— 单个商店） |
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
| `ibeconomy.quickedit` | op | Shift+右键点击全息图、村民、雕像或箱子打开其卡片（1.5.6） |
| `ibeconomy.announce.color` | op | 公告中使用颜色 |
| `ibeconomy.announce.bypass` | op | 公告无需等待 |
| `ibeconomy.quests` | 所有人 | `/quests` |
| `ibeconomy.pass` | 所有人 | `/pass` |
| `ibeconomy.pass.admin` | op | `/pass addxp` |
| `ibeconomy.events` | 所有人 | `/events` |

`ibeconomy.protection.alerts`（op）也会收到小号提醒；`ibeconomy.tax.exempt` 同时免除所得税。

1.1 的所有管理员权限都包含在 `ibeconomy.admin` 中。LuckPerms 示例：`/lp group default permission set ibeconomy.coinflip false`（对玩家关闭某个命令）、`/lp group vip permission set ibeconomy.daily.vip true`、`/lp group admin permission set ibeconomy.tax.exempt true`。

普通玩家无法修改他人余额：所有此类命令都需要 `ibeconomy.eco` 或 `ibeconomy.admin`。

**让管理员不出现在排行榜。** 给玩家或权限组 `ibeconomy.top.exempt`，他就会从所有排行榜中消失：`/baltop`、排行榜菜单、排行榜占位符和网页面板。他的钱不受影响，自己的余额命令照常可用。LuckPerms 示例：`/lp group admin permission set ibeconomy.top.exempt true`。收回该权限（或设为 `false`）后，玩家下次进服或打开 `/baltop` 时就会重新出现在排行榜。注意：`*` 也包含此权限，所以拥有 `*` 的服主会被隐藏；想留在排行榜中，请显式设置：`/lp group owner permission set ibeconomy.top.exempt false`。

</details>

<a id="placeholders"></a>

## 变量（PlaceholderAPI）

<details>
<summary><b>全部占位符</b></summary>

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
| `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` | 在线玩家：总数 · 各地图一行显示（不含 `no-income-maps`）· 某一地图 |
| `%ibeco_bank%` · `%ibeco_bank_<地图>%` | 银行存款 |
| `%ibeco_season_<地图>%` · `%ibeco_hof_<地图>_<名次>_name%` · `_value` | 赛季：最新编号；最新赛季的排行 |
| `%ibeco_mine_<矿场>_reset%` · `%ibeco_mine_<矿场>_left%` | 矿场：距刷新时间、剩余百分比 |
| `%ibeco_earned_hour%` | 本小时从怪物和矿石赚到的钱 |
| `%ibeco_goal_<目标>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | 服务器目标 |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | 已邀请、已计入 |
| `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` · `%ibeco_cases_opened%` | 全部虚拟钥匙 / 背包里的实体钥匙 / 两者合计；末尾加 `_<模板>` 只算一个箱子：`%ibeco_case_keys_legendary%`。已开启箱子数 |
| `%ibeco_insurance%` · `%ibeco_insured%` | 保险：剩余时间、`true/false` |
| `%ibeco_debt%` · `%ibeco_lent%` | 欠玩家的钱、别人欠你的钱 |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | 自己的区域、空闲的出售/出租 |
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | 赌场全部游戏：局数、胜、负、胜率 %、下注额、盈利 |
| `%ibeco_casino_<游戏>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | 单个游戏的同类数据 |
| `%ibeco_casino_<游戏>_plays_left%` · `%ibeco_casino_loss_left%` | 今天剩余次数 · 今天还能输多少（`∞` —— 不限） |
| `%ibeco_casino_top_<游戏\|all>_<n>_name%` · `_value` | 按盈利的赌场排行 |
| `%ibeco_casino_top_map_<地图\|all>_<n>_name%` · `_value` | 单张地图按盈利排名（全部游戏合计）；`all` —— 所有地图 |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | 抛硬币公开下注、最大一注 |
| `%ibeco_jackpot_pot[_<地图>]%` · `_players` · `_left` · `_chance` · `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | 奖池：金额、玩家、开奖秒数、你的胜率 %；上一位赢家和奖池 |
| `%ibeco_crash_multiplier[_<地图>]%` · `_state` · `_players` · `_left` · `%ibeco_crash_history%` · `%ibeco_crash_last%` | 崩盘：倍数、状态、玩家、开始倒计时；最近结果 |
| `%ibeco_roulette_left[_<地图>]%` · `_players` · `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | 轮盘：转动倒计时、玩家；最近数字、上一个数字和颜色 |
| `%ibeco_auction_lots%` · `%ibeco_auction_limit%` | 你的拍品 · 你的上限 |
| `%ibeco_clan_tag%` · `%ibeco_clan_tag_%` · `%ibeco_clan_tag_plain%` | 所选样式的公会标签；后带空格；无颜色 |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` · `_level%` · `_members%` · `_online%` · `_xp%` · `_place%` · `_kills%` · `_rubies%` | 公会名称、职位、等级、成员、在线、经验、排名、击杀、红宝石 |
| `%ibeco_clan_wins%` · `_losses%` · `_allies%` · `_war%` · `_war_score%` · `_booster%` · `_base_level%` · `_base_hp%` · `_points%` | 战争胜负、盟友数、当前敌人、战争比分、增益、基地等级与耐久、据点 |
| `%ibeco_clantop_<level\|money\|kills\|wins>_<n>_<name\|tag\|value>[_<map>\|_all]%` | 排行榜第 1 名：`level`、`money`、`kills`, `wins`；末尾可加地图或 `all` |
| `%ibeco_dmarket_lots%` · `%ibeco_dmarket_limit%` · `%ibeco_dmarket_total%` (`_<map>`, `_all`) | 你在赞助市场的拍品 · 你的上限 · 地图上的拍品数（末尾加地图则为该地图，`all` 为全部） |
| `%ibeco_kills_day%` · `%ibeco_playtime_day%` | 你的击杀和时长：`day`、`week`、`wipe`、`all`（末尾可加地图） |
| `%ibeco_topkills_week_1_name%` · `%ibeco_topkills_week_1_value%` · `%ibeco_toponline_week_1_name%` · `_value%` | 榜上名次：名字或数值（末尾可加地图） |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | 邮箱中的物品 · `true`/`false` |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | 你所在地图的拍品 · 所有地图 |
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` · `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | 任务完成数 · 总数（每日、每周） |
| `%ibeco_pass_level%` · `%ibeco_pass_max%` · `%ibeco_pass_xp%` · `%ibeco_pass_season%` | 通行证：等级 · 最高等级 · 经验 · 赛季 |
| `%ibeco_event_active%` · `%ibeco_event_on%` · `%ibeco_event_left%` · `%ibeco_event_next%` · `%ibeco_event_next_in%` | 经济活动：进行中 · `true`/`false` · 剩余时间 · 下一个 · 距它的时间 |
| `%ibeco_auction_total_<地图>%` · `%ibeco_auction_map_<地图>%` · `%ibeco_quests_daily_done_<地图>%` · `%ibeco_pass_level_<地图>%`（以及 `_xp_`、`_max_`）· `%ibeco_quests_map%` · `%ibeco_pass_map%` | 指定地图的同类数据；地图名称 |
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | 你的求购单 · 本地图的 · 全部 |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | 物品价格、一天内变化、买入价和卖出价 |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | 你的商店 · 空的 · 全部 |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | 自动出售箱：今天剩余、上限、已售（也有 `_formatted`、`_short`）、箱子数量 |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | 票数 · 连续天数 · 共同目标：当前、目标、还差 |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | 命令价格 · 自动平衡后的收入，% |
| `%ibeco_jobs%` · `%ibeco_job_<job>_level%` · `%ibeco_job_<job>%` | 你的职业 · 职业等级 · 拥有该职业时为 `true` |
| `%ibeco_booster%` · `%ibeco_booster_left%` · `%ibeco_booster_global%` · `%ibeco_booster_global_left%` · `%ibeco_booster_total%` | 你的加成、剩余时间 · 全服加成 · 总倍率 |
| `%ibeco_kit_<kit>%` · `%ibeco_kit_<kit>_ready%` | 距离可领取礼包的时间 · `true`/`false` |
| `%ibeco_daily_next_milestone%` | 下一个连续签到奖励日 |
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | 已获得成就数与总数；末尾加地图则为该地图 |
| `%ibeco_title%` · `%ibeco_title_<map>%` | 所选称号 |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | 第一个进行中的合同：物品、已上交、数量、百分比、时间、奖励、你的贡献（`mine`） |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | 现场拍卖：拍品、出价、领先者、时间、地图、距下一场时间 |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | 一天、一周或一月的金钱：`in`、`out`、`net`（也支持 `_formatted`、`_short`） |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | 下次定时重置的日期与剩余时间 |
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
| `%ibeco_buyer_today%` · `%ibeco_buyer_limit%` · `%ibeco_buyer_auto%` | 今日已售、上限、自动出售是否开启 |
| `%ibeco_buyer_level_<category>%` | 分类等级：ores、wood、farm、mobs、fish、blocks、other |
| `%ibeco_storage_pages%` · `%ibeco_storage_max%` | 玩家在本地图的页数；最大页数 |
| `%ibeco_npc_<name>_level%` · `_trust` · `_left` | 信任等级、点数、今日剩余委托：miner、forester、farmer、fisher、hunter |
| `%ibeco_jobs_count%` · `%ibeco_jobs_max%` · `%ibeco_jobs_level%` · `%ibeco_jobs_workers%` · `%ibeco_job_<job>_workers%` | 玩家职业数、允许数、等级总和、服务器从业人数 |
| `%ibeco_site%` | `server-site` 中的网址 |

金额类变量末尾也可以加 `_formatted` 和 `_short`。

</details>

## 配置

每项设置及其默认值：**[配置指南](CONFIG.zh.md)**。每个功能如何运作，一步一步：**[指南](GUIDE.zh.md)**。每个版本的变化：**[更新日志](../RELEASE_NOTES.md)**。

## 构建

```
gradle build
```

jar 会出现在 `build/libs/`。版本只在一个地方设置：`gradle.properties` 中的 `version=`。GitHub Actions 会构建每次 push；标签 `v1.0.0` 会发布 release（标签必须与 `gradle.properties` 一致）。

## 许可证

Copyright © 2026–2027 Igrobar。保留所有权利。IB Economy 免费使用，源代码公开：可以阅读、检查和学习。不得修改后作为自己的插件发布。完整文本：[LICENSE](../LICENSE)。

- **允许：** 从 GitHub、SpigotMC 或 Hangar 下载插件，并在任意数量的服务器上使用（包括收费服务器）；修改其配置、语言和货币文件；编写并出售通过其 [API](API.md)、Vault 或 PlaceholderAPI 使用它的插件；在 GitHub 上 fork 仓库，通过 pull request 提交修改建议。
- **未经作者书面许可禁止：** 在其他地方发布插件、其代码或修改版，冒充为自己的作品，出售或放入收费整合包，删除作者名称。
- **申请许可：** 提交 [issue](https://github.com/mdreval/IBEconomy/issues) 或在 SpigotMC 上联系作者。

本插件不提供任何担保。
