[English](EDITOR.md) · [Русский](EDITOR.ru.md) · [Українська](EDITOR.uk.md) · [Deutsch](EDITOR.de.md) · [Español](EDITOR.es.md) · [Français](EDITOR.fr.md) · [Polski](EDITOR.pl.md) · [Português](EDITOR.pt.md) · [Türkçe](EDITOR.tr.md) · **中文**

# 编辑器第 2 页：每个按钮

这里列出 `/ibe editor` 第二页的**每个按钮**（1.6.0）：如何修改、初始值是什么、在文件的哪里。每个功能的作用和启用方法见[指南](GUIDE.zh.md#v160)。

**打开方法：** `/ibe editor` → **下一页**。权限：`ibeconomy.admin`。

- **数字：** 左键增加，右键减少，**Shift + 点击**可在聊天中输入自己的数字。上下限见表格。
- **开 / 关：** 点一下。
- **文字和列表：** 点击后在聊天中输入。`cancel` 表示不修改。
- **物品：** 打开按钮，点击下方自己背包里的物品，物品仍归您。
- **撤销：** 上方的时钟最多撤销 30 次修改。
- 所有修改立即保存，不需要 `/ibe reload`。手动编辑文件时才需要。

| | |
|---|---|
| [PvP 竞技场与决斗场](#arenas) | [赌注决斗](#duels) |
| [战斗模式](#combat) | [战斗物品](#battle) |
| [战斗物品 → 陷阱](#trap) | [空投](#airdrop) |
| [神秘商人 → 设置](#trader) | [神秘商人 → 商品](#trader-goods) |
| [竞赛 → 竞赛与时间表](#contest) | [首领 → 首领与时间表](#boss) |
| [竞赛 / 首领 → 前三名奖励](#contest-prizes) | [死亡宝箱](#deathchest) |
| [快递员](#courier) | [赛季通行证](#pass) |
| [经济活动](#events) | [成就](#achievements) |
| [贴纸](#stickers) | [贴纸 → 贴纸包 → 自己的贴纸](#sticker) |
| [加成](#boosters) | [兑换码](#promo) |
| [付费公告](#announce) | [铁匠](#smith) |
| [饮品 → 饮品](#drinks) | [饮品 → 电子烟](#vapes) |
| [个人仓库](#storage) | [赌场](#casino) |
| [赌场 → 老虎机：图案](#slots) | [公会 → 基本设置](#clan-common) |
| [公会 → 资金与重置](#clan-money) | [公会 → 职位](#clan-roles) |
| [公会 → 等级](#clan-levels) | [公会 → 经验](#clan-xp) |
| [公会 → 任务](#clan-tasks) | [公会 → 公会加成](#clan-boosters) |
| [公会 → 标签样式](#clan-styles) | [公会 → 基地与护盾](#clan-base) |
| [公会 → 基地等级](#clan-base-levels) | [公会 → 战争、据点、荣誉](#clan-wars) |
| [公会 → 公会礼包](#clan-kits) |  |

<a id="arenas"></a>
## PvP 竞技场与决斗场

文件: `plugins/IBEconomy/pvp/arenas.yml` → `arenas`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | — | `name` |
| **图标** | 点击下方自己背包里的物品 | `IRON_SWORD` | `icon` |
| **启用** | 开或关 | `true` | `enabled` |
| **类型** | 点击从列表中选择： `pvp` — PvP 竞技场; `duel` — 决斗场 | `pvp` | `type` |
| **半径（格）** | 3 到 500 | — | `radius` |
| **底部 Y** | -64 到 2000 | — | `min-y` |
| **顶部 Y** | -64 到 2000 | — | `max-y` |
| **出现位置** | 点击从列表中选择： `random` — 场内随机; `points` — 标记的点 | `random` | `entry` |
| **出现点** | 点击 — 地图上的位置 | `[]` | `points` |
| **进入后保护（秒）** | 0 到 600 | `5` | `protect-seconds` |
| **离开需站立（秒）**<br>0 — 立即离开。战斗中永远不行 | 0 到 600 | `0` | `leave-seconds` |
| **死亡保留物品**<br>关闭 — 任何死亡都会掉落物品：玩家、首领、怪物或坠落 | 开或关 | `false` | `keep-items` |
| **死亡保留等级** | 开或关 | `true` | `keep-levels` |
| **击杀回满生命** | 开或关 | `false` | `heal-on-kill` |
| **最多玩家** | 0 到 1000 | `0` | `max-players` |
| **入场费** | 数字 | `0` | `entry-price` |
| **允许的内容** | 打开，点击切换每一项： `pearl` — 末影珍珠; `golden-apple` — 金苹果; `enchanted-apple` — 附魔金苹果; `potion` — 药水; `drinks` — /drinks 饮料; `totem` — 不死图腾; `shield` — 盾牌; `bow` — 弓和弩; `crystal` — 水晶与重生锚; `trident` — 三叉戟; `mace` — 重锤; `wind-charge` — 风弹; `fishing-rod` — 钓鱼竿; `battle-items` — 战斗物品; `chorus` — 紫颂果; `elytra` — 鞘翅; … | — | `allow` |
| **其他禁用物品**<br>例如 NETHERITE_* 或 FIREWORK_ROCKET | 点击——逐行编辑 | `[]` | `forbidden` |
| **只能从入口进入**<br>不能步行进入 | 开或关 | `true` | `closed` |
| **围栏的顶**<br>圆顶从墙的顶部开始 向竞技场中间升高。 已有的围栏会在点击后几秒 自动重建 | 点击从列表中选择： `flat` — 平顶; `dome` — 圆顶 | `flat` | `roof` |
| **圆顶高度**<br>中间比墙高多少格。 0 为按竞技场大小自动计算 | 0 到 300 | `0` | `dome-height` |
| **WorldGuard 区域优先级**<br>必须高于周围区域，否则以它们的规则为准 | 0 到 1000 | `15` | `priority` |
| **奖励：金钱** | 数字 | `100` | `reward.money` |
| **货币** | 从列表中选择货币 | `""` | `reward.currency` |
| **奖励：物品** | 打开后点击自己背包里的物品；Shift + 点击设置数量（和概率） | `[]` | `reward.items` |
| **命令**<br>由控制台执行，%player% 是玩家： ibcase givekey %player% common 1 | 点击——逐行编辑 | `[]` | `reward.commands` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **在哪里生效**<br>没有地图则不生效 | 点击选择地图 | `[]` | `maps` |
| **同一受害者每日计数**<br>同一玩家每天被击杀多少次算钱并计入排行。0 表示全部 | 0 到 10000 | `10` | `same-victim-per-day` |
| **计入同 IP 玩家**<br>关闭——击杀自己的小号没有奖励 | 开或关 | `false` | `count-same-ip` |
| **竞技场内禁用的命令**<br>即使没有战斗也不能用。 例如 sethome：/cmi sethome 也会被禁止 | 点击——逐行编辑 | … | `blocked-commands` |
| **竞技场侧边计分板** | 开或关 | `true` | `board.enabled` |
| **计分板来源** | 点击从列表中选择： `own` — 插件自带; `off` — 无（由 TAB 显示） | `own` | `board.mode` |
| **计分板标题** | 在聊天中输入 | `&c&l⚔ {t:ar-b-title} ⚔` | `board.title` |
| **计分板行**<br>可用的占位词：[见指南](GUIDE.zh.md#arena-board) | 点击——逐行编辑 | … | `board.lines` |
| **决斗标题** | 在聊天中输入 | `&b&l⚔ {t:ar-b-duel} ⚔` | `board.duel-title` |
| **决斗行** | 点击——逐行编辑 | … | `board.duel-lines` |

<a id="duels"></a>
## 赌注决斗

文件: `plugins/IBEconomy/pvp/duels.yml`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **在哪里生效**<br>没有地图则不生效 | 点击选择地图 | `[]` | `maps` |
| **货币** | 从列表中选择货币 | `""` | `currency` |
| **最低赌注**<br>用于金钱决斗。0 （无赌注）始终可选 | 数字 | `0` | `min-stake` |
| **最高赌注** | 数字 | `100000` | `max-stake` |
| **初始赌注**<br>/duel 窗口最初显示的赌注 | 数字 | `0` | `default-stake` |
| **按钮步长**<br>每点一次“更多”或“更少”改变多少 | 数字 | `500` | `step` |
| **上缴国库 %** | 0 到 100 | `5` | `tax-percent` |
| **回应时间（秒）** | 10 到 3600 | `60` | `accept-seconds` |
| **开战倒计时（秒）** | 0 到 600 | `5` | `start-seconds` |
| **最长战斗（分钟）**<br>超时为平局,赌注退还。 0 — 不限时,直到分出胜负 | 0 到 1000 | `5` | `max-minutes` |
| **无人攻击:多少分钟后平局**<br>避免不战斗的两人占用竞技场。 赌注退还。0 — 不检查 | 0 到 1000 | `2` | `idle-minutes` |
| **返回时间（秒）**<br>胜者有这么多秒拾取 对手的物品,然后返回 | 0 到 600 | `10` | `return-seconds` |
| **开打前离开所需秒数**<br>“出口”村民或 /arena leave。赌注退还双方。 第一次命中后不能离开 | 0 到 600 | `5` | `leave-seconds` |
| **没有决斗场则用普通竞技场**<br>没有空闲的决斗场时在 PvP 竞技场进行 | 开或关 | `true` | `on-common-arena` |
| **旁人不能插手**<br>在 PvP 竞技场里，决斗双方 只能互相伤害。别人伤不到他们， 他们也伤不到别人 | 开或关 | `true` | `protect` |
| **允许同一地址**<br>关闭——同一地址的两个账号无法通过决斗转钱 | 开或关 | `false` | `allow-same-ip` |
| **服务器装备决斗**<br>自己的物品保管后归还 | 开或关 | `true` | `modes.kit` |
| **金钱决斗**<br>自己的装备，双方保留物品 | 开或关 | `true` | `modes.money` |
| **全部押上决斗**<br>败者掉落全部物品 | 开或关 | `true` | `modes.all` |
| **装备决斗胜利奖励**<br>由服务器支付，0 为无 | 数字 | `0` | `kit-reward` |
| **每天最多奖励次数** | 0 到 10000 | `10` | `kit-reward-per-day` |
| **持装备时允许的命令** | 点击——逐行编辑 | `[duel, duels, arena, arenas, msg, m, tell, w, r, reply]` | `kit-commands` |

**决斗装备** (`plugins/IBEconomy/pvp/duel-kits.yml`): 穿好并摆放物品： 盔甲、副手、药水、食物。 决斗会原样发放， 你的物品仍归你。 [GUIDE](GUIDE.zh.md#duel-kits)

**用鼠标改数量和物品。** 打开套装卡片，点击显示内容的书。窗口按格子显示套装：上面是护甲和副手，下面是快捷栏。

- 点击物品：加 1。右键：减 1。按住 Shift：每次 16。减到 0 就从套装中移除。
- 一格最多放 99 个，药水也可以。护甲和武器始终一件一格。
- 点击下方自己背包里的物品：副本会加入套装，你的物品不变。

<a id="combat"></a>
## 战斗模式

文件: `plugins/IBEconomy/pvp/combat.yml`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **在哪里生效**<br>没有地图则不生效 | 点击选择地图 | `[]` | `maps` |
| **战斗持续（秒）** | 1 到 600 | `15` | `seconds` |
| **战斗中禁用命令** | 开或关 | `true` | `block-commands` |
| **允许的命令** | 点击——逐行编辑 | … | `allowed-commands` |
| **战斗中禁止飞行** | 开或关 | `true` | `no-flight` |
| **战斗中禁止鞘翅** | 开或关 | `false` | `no-elytra` |
| **快捷栏上方显示时间** | 开或关 | `true` | `action-bar` |
| **命中后显示对手生命** | 开或关 | `true` | `health-bar` |
| **显示几秒** | 1 到 30 | `2` | `hit-seconds` |
| **顶部血条显示对手生命** | 开或关 | `false` | `top-bar` |
| **退出游戏即死亡** | 开或关 | `true` | `quit-is-death` |
| **被玩家击杀必掉落**<br>即使世界开启 keepInventory。 不影响竞技场和决斗：它们有自己的规则 | 开或关 | `false` | `always-drop` |
| **自定义击杀消息** | 开或关 | `true` | `kill-messages` |
| **击杀消息文本**<br>%killer%, %victim%, %weapon%, %health% | 点击——逐行编辑 | `[{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | `messages` |
| **新人保护（分钟）** | 0 到 100000 | `30` | `newbie-minutes` |
| **附魔金苹果间隔（秒）** | 0 到 3600 | `20` | `cooldowns.enchanted-apple` |
| **金苹果间隔（秒）** | 0 到 3600 | `0` | `cooldowns.golden-apple` |
| **仅战斗和竞技场内生效** | 开或关 | `true` | `cooldowns.only-in-combat` |
| **与首领战斗时也有间隔** | 开或关 | `false` | `cooldowns.at-boss` |
| **附魔金苹果配方**<br>苹果加周围 8 个金块 | 开或关 | `false` | `enchanted-apple-recipe` |
| **玩家可关闭 PvP：/pvpmode**<br>还需要权限 ibeconomy.pvp.toggle | 开或关 | `false` | `toggle.enabled` |
| **再次切换间隔（分钟）** | 0 到 100000 | `30` | `toggle.cooldown-minutes` |

<a id="powerblocks"></a>
## 强化方块

文件: `plugins/IBEconomy/game/power-blocks.yml` → `blocks`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:pb-super-furnace}` | `name` |
| **方块** | 点击下方自己背包里的物品 | `FURNACE` | `item` |
| **速度倍数** | 1 到 100 | `3` | `speed` |
| **产出倍数** | 1 到 16 | `2` | `luck` |
| **燃料耐用倍数** | 1 到 100 | `3` | `fuel` |
| **半径，区块** | 0 到 8 | `4` | `radius` |
| **点击后工作，小时** | 1 到 100000 | `24` | `hours` |
| **每位玩家的加载器** | 0 到 1000 | `2` | `loaders.per-player` |
| **服务器上的加载器** | 0 到 10000 | `20` | `loaders.per-server` |
| **幸运不翻倍的物品** | 点击——逐行编辑 | `[WET_SPONGE]` | `no-luck` |

[GUIDE](GUIDE.zh.md#power-blocks)

<a id="battle"></a>
## 战斗物品

文件: `plugins/IBEconomy/pvp/battle-items.yml` → `items`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `disorientation`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:bi-disorientation}` | `name` |
| **启用** | 开或关 | `true` | `enabled` |
| **手中物品** | 点击下方自己背包里的物品 | `ENDER_EYE` | `item` |
| **发光** | 开或关 | `true` | `glow` |
| **冷却秒数** | 0 到 100000 | `45` | `cooldown-seconds` |
| **半径 (格)** | 1 到 50 | `10` | `radius` |
| **效果** | 打开：选择效果、等级和秒数 | `[blindness;1;5, nausea;1;8, weakness;1;5]` | `effects` |
| **燃烧秒数** | 1 到 60 | — | `fire-seconds` |
| **冰冻秒数** | 1 到 30 | — | `freeze-seconds` |
| **伤害** | -20 到 100 | — | `stats.attack_damage` |
| **生命值,2 = 一颗心** | -19 到 200 | — | `stats.max_health` |
| **护甲** | -30 到 30 | — | `stats.armor` |
| **护甲韧性** | -20 到 20 | — | `stats.armor_toughness` |
| **移动速度 %** | -90 到 300 | — | `stats.movement_speed` |
| **攻击速度 %** | -90 到 300 | — | `stats.attack_speed` |
| **可以合成** | 开或关 | `true` | `recipe.enabled` |
| **一次合成数量** | 1 到 64 | `1` | `recipe.amount` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **在哪里生效**<br>没有地图则不生效 | 点击选择地图 | `[]` | `maps` |
| **禁止战斗的区域**<br>开启 — 在 pvp: deny 的出生点也能用。 玩家领地内始终可用 | 开或关 | `false` | `in-safe-zones` |
| **只能在拍卖行出售**<br>开启 — 不能在告示牌商店或订单中出售。 收购商从不收购 | 开或关 | `true` | `auction-only` |

<a id="trap"></a>
## 战斗物品 → 陷阱

文件: `plugins/IBEconomy/pvp/trap.yml`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **持续多少秒** | 1 到 600 | `10` | `seconds` |
| **冷却秒数** | 0 到 100000 | `30` | `cooldown-seconds` |
| **方块边长**<br>5 — 内部 3×3,7 — 内部 5×5 | 3 到 11 | `5` | `size` |
| **方块材料** | 点击下方自己背包里的物品 | `OBSIDIAN` | `block` |
| **手中物品** | 点击下方自己背包里的物品 | `NETHERITE_SCRAP` | `item` |
| **名称** | 在聊天中输入 | `{t:tp-name}` | `name` |
| **发光** | 开或关 | `true` | `glow` |
| **可以合成** | 开或关 | `true` | `recipe.enabled` |
| **一次合成数量** | 1 到 64 | `1` | `recipe.amount` |

<a id="airdrop"></a>
## 空投

文件: `plugins/IBEconomy/events/airdrop.yml` → `list`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `common`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:adn-common}` | `name` |
| **启用** | 开或关 | `true` | `enabled` |
| **箱子方块** | 点击下方自己背包里的物品 | `CHEST` | `block` |
| **出现频率**<br>比其他越大越常见 | 0 到 10000 | `40` | `weight` |
| **不同物品至少** | 1 到 27 | `5` | `min-items` |
| **最多物品数** | 1 到 27 | `9` | `max-items` |
| **内容物**<br>每件物品有各自概率 | 打开后点击自己背包里的物品；Shift + 点击设置数量（和概率） | … | `items` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **在哪里生效**<br>没有地图则不生效 | 点击选择地图 | `[]` | `maps` |
| **按时间表**<br>关闭则只能“立即开始” | 开或关 | `true` | `schedule` |
| **间隔分钟** | 1 到 100000 | `120` | `every-minutes` |
| **额外随机分钟**<br>每 90 分钟再加 30——下一次在 90–120 分钟后 | 0 到 100000 | `30` | `spread-minutes` |
| **地图最少玩家** | 1 到 1000 | `2` | `min-players` |
| **日期**<br>未选择则每天 | 打开，点击切换每一项： `MON` — 周一; `TUE` — 周二; `WED` — 周三; `THU` — 周四; `FRI` — 周五; `SAT` — 周六; `SUN` — 周日 | `[]` | `days` |
| **开始时间**<br>服务器时间：18:00 | 在聊天中输入 | `00:00` | `from` |
| **结束时间**<br>服务器时间：22:00 | 在聊天中输入 | `23:59` | `to` |
| **在哪个世界（可选）**<br>不选则为地图的普通世界，而不是大厅 | 点击选择地图 | `[]` | `worlds` |
| **最近距离（方块）**<br>以世界出生点计算 | 0 到 1000000 | `100` | `min-distance` |
| **最远距离（方块）** | 1 到 1000000 | `1500` | `max-distance` |
| **多少秒后打开**<br>在此之前无法打开，上方有倒计时 | 0 到 100000 | `300` | `open-after-seconds` |
| **停留分钟** | 1 到 10000 | `10` | `stay-minutes` |
| **公布坐标** | 开或关 | `true` | `tell-place` |
| **上方光柱** | 开或关 | `true` | `beam` |
| **屏幕上方的指南针**<br>为该地图玩家显示方向箭头和距离 | 开或关 | `false` | `compass` |
| **进度条颜色** | 点击从列表中选择： `PINK` — 粉色; `BLUE` — 蓝色; `RED` — 红色; `GREEN` — 绿色; `YELLOW` — 黄色; `PURPLE` — 紫色; `WHITE` — 白色 | `YELLOW` | `bar-color` |
| **管理员传送按钮**<br>管理员在聊天中看到传送按钮，玩家看不到 | 开或关 | `true` | `admin-teleport` |
| **玩家可付费呼叫**<br>按钮在 /mapevents：玩家付费，空投落在他的地图 | 开或关 | `false` | `call.enabled` |
| **呼叫价格** | 数字 | `100` | `call.price` |
| **呼叫货币** | 从列表中选择货币 | `rubies` | `call.currency` |
| **呼叫间隔（分钟）** | 数字 | `60` | `call.cooldown-minutes` |

<a id="trader"></a>
## 神秘商人 → 设置

文件: `plugins/IBEconomy/events/secret-trader.yml`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **在哪里生效**<br>没有地图则不生效 | 点击选择地图 | `[]` | `maps` |
| **按时间表**<br>关闭则只能“立即开始” | 开或关 | `true` | `schedule` |
| **间隔分钟** | 1 到 100000 | `180` | `every-minutes` |
| **额外随机分钟**<br>每 90 分钟再加 30——下一次在 90–120 分钟后 | 0 到 100000 | `60` | `spread-minutes` |
| **地图最少玩家** | 1 到 1000 | `1` | `min-players` |
| **日期**<br>未选择则每天 | 打开，点击切换每一项： `MON` — 周一; `TUE` — 周二; `WED` — 周三; `THU` — 周四; `FRI` — 周五; `SAT` — 周六; `SUN` — 周日 | `[]` | `days` |
| **开始时间**<br>服务器时间：18:00 | 在聊天中输入 | `00:00` | `from` |
| **结束时间**<br>服务器时间：22:00 | 在聊天中输入 | `23:59` | `to` |
| **在哪个世界（可选）**<br>不选则为地图的普通世界，而不是大厅 | 点击选择地图 | `[]` | `worlds` |
| **头顶名称** | 在聊天中输入 | `{t:sc-name}` | `name` |
| **地点** | 点击从列表中选择： `random` — 随机位置; `spots` — 标记的位置 | `random` | `place` |
| **标记的位置** | 点击 — 地图上的位置 | `[]` | `spots` |
| **最近距离（方块）**<br>以世界出生点计算 | 0 到 1000000 | `50` | `min-distance` |
| **最远距离（方块）** | 1 到 1000000 | `800` | `max-distance` |
| **聊天提示** | 点击从列表中选择： `exact` — 准确坐标; `area` — 大概位置; `none` — 自己寻找 | `area` | `hint` |
| **屏幕上方的指南针**<br>为该地图玩家显示方向箭头和距离 | 开或关 | `false` | `compass` |
| **进度条颜色** | 点击从列表中选择： `PINK` — 粉色; `BLUE` — 蓝色; `RED` — 红色; `GREEN` — 绿色; `YELLOW` — 黄色; `PURPLE` — 紫色; `WHITE` — 白色 | `PURPLE` | `bar-color` |
| **管理员传送按钮**<br>管理员在聊天中看到传送按钮，玩家看不到 | 开或关 | `true` | `admin-teleport` |
| **停留分钟** | 1 到 10000 | `15` | `stay-minutes` |
| **携带商品数**<br>每次从列表随机带这么多商品 | 1 到 21 | `5` | `goods-count` |
| **服装** | 点击从列表中选择： `CARTOGRAPHER` — 制图师; `CLERIC` — 牧师; `LIBRARIAN` — 图书管理员; `WEAPONSMITH` — 武器匠; `ARMORER` — 盔甲匠; `BUTCHER` — 屠夫; `FARMER` — 农民; `FISHERMAN` — 渔夫; `FLETCHER` — 制箭师; `LEATHERWORKER` — 皮匠; `MASON` — 石匠; `SHEPHERD` — 牧羊人; `TOOLSMITH` — 工具匠; `NITWIT` — 傻子 | `CARTOGRAPHER` | `profession` |

<a id="trader-goods"></a>
## 神秘商人 → 商品

文件: `plugins/IBEconomy/events/secret-trader.yml` → `goods`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

文件中的条目，例如 `totem`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **物品** | 点击下方自己背包里的物品 | `TOTEM_OF_UNDYING` | `item` |
| **价格** | 数字 | `15000` | `price` |
| **货币** | 从列表中选择货币 | `""` | `currency` |
| **库存数量** | 1 到 10000 | `3` | `stock` |
| **每人限购，0 为不限** | 0 到 10000 | `1` | `per-player` |
| **出现频率**<br>比其他越大越常见 | 0 到 10000 | `10` | `weight` |
| **启用** | 开或关 | `true` | `enabled` |

<a id="contest"></a>
## 竞赛 → 竞赛与时间表

文件: `plugins/IBEconomy/events/contests.yml` → `list`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `fishing`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:ctn-fishing}` | `name` |
| **计分内容** | 点击从列表中选择： `fish` — 钓鱼; `ore` — 矿石; `wood` — 木材; `mobs` — 怪物; `harvest` — 成熟作物 | `fish` | `type` |
| **分钟** | 1 到 10000 | `10` | `minutes` |
| **启用** | 开或关 | `true` | `enabled` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **在哪里生效**<br>没有地图则不生效 | 点击选择地图 | `[]` | `maps` |
| **按时间表**<br>关闭则只能“立即开始” | 开或关 | `true` | `schedule` |
| **间隔分钟** | 1 到 100000 | `90` | `every-minutes` |
| **额外随机分钟**<br>每 90 分钟再加 30——下一次在 90–120 分钟后 | 0 到 100000 | `20` | `spread-minutes` |
| **地图最少玩家** | 1 到 1000 | `2` | `min-players` |
| **日期**<br>未选择则每天 | 打开，点击切换每一项： `MON` — 周一; `TUE` — 周二; `WED` — 周三; `THU` — 周四; `FRI` — 周五; `SAT` — 周六; `SUN` — 周日 | `[]` | `days` |
| **开始时间**<br>服务器时间：18:00 | 在聊天中输入 | `00:00` | `from` |
| **结束时间**<br>服务器时间：22:00 | 在聊天中输入 | `23:59` | `to` |
| **在哪个世界（可选）**<br>不选则在地图的所有世界 | 点击选择地图 | `[]` | `worlds` |
| **顶部进度条**<br>屏幕上方显示血量或分数 | 开或关 | `false` | `boss-bar` |
| **进度条颜色** | 点击从列表中选择： `PINK` — 粉色; `BLUE` — 蓝色; `RED` — 红色; `GREEN` — 绿色; `YELLOW` — 黄色; `PURPLE` — 紫色; `WHITE` — 白色 | `YELLOW` | `bar-color` |
| **获奖最低分**<br>分数不足者即使第一名也没有奖励 | 1 到 100000 | `1` | `min-score` |

<a id="boss"></a>
## 首领 → 首领与时间表

文件: `plugins/IBEconomy/events/boss.yml` → `list`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `wither-king`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:bon-wither-king}` | `name` |
| **名字颜色**<br>未选择则与名称中的颜色一致 | 点击从列表中选择 | — | `color` |
| **图标** | 点击下方自己背包里的物品 | `WITHER_SKELETON_SKULL` | `icon` |
| **启用** | 开或关 | `true` | `enabled` |
| **等级**<br>显示在名字和血条颜色中。 强度单独设置 | 点击从列表中选择： `common` — 普通; `rare` — 稀有; `epic` — 史诗; `legendary` — 传说; `mythic` — 神话 | `mythic` | `tier` |
| **出现几率**<br>每次随机出现一个首领。 数字翻倍则出现翻倍， 0 — 只能用立即开始按钮 | 0 到 1000 | `10` | `chance` |
| **生物种类** | 点击从列表中选择： `ZOMBIE` — 僵尸; `HUSK` — 尸壳; `SKELETON` — 骷髅; `STRAY` — 流浪者; `WITHER_SKELETON` — 凋灵骷髅; `PIGLIN_BRUTE` — 猪灵蛮兵; `VINDICATOR` — 卫道士; `IRON_GOLEM` — 铁傀儡; `RAVAGER` — 劫掠兽; `BLAZE` — 烈焰人; `SPIDER` — 蜘蛛; `ZOGLIN` — 僵尸疣猪兽; `WARDEN` — 监守者 | `WITHER_SKELETON` | `mob` |
| **生命值** | 1 到 1000000 | `2000` | `health` |
| **每击伤害** | 0 到 1000 | `40` | `damage` |
| **速度，僵尸为 0.23** | 0.05 到 1 | `0.28` | `speed` |
| **体型，1 为正常** | 0.3 到 8 | `2` | `size` |
| **发光** | 开或关 | `true` | `glow` |
| **分钟** | 1 到 10000 | `12` | `minutes` |
| **全体奖金（按伤害）**<br>公共奖池。造成一半伤害得一半奖金，名次奖励另外发放 | 数字 | `40000` | `money` |
| **货币** | 从列表中选择货币 | `""` | `currency` |
| **技能** | 打开，点击切换每一项： `lightning` — 闪电; `shockwave` — 击退; `pull` — 拉近; `fire` — 点燃; `poison` — 中毒; `minions` — 召唤随从; `rage` — 残血狂暴; `leap` — 跳跃砸地; `dash` — 冲向玩家; `freeze` — 冰冻3秒; `blind` — 致盲4秒; `heal` — 自我治疗5%; `shield` — 护盾4秒; `fireballs` — 火球; `blink` — 出现在背后 | `[lightning, shockwave, fireballs, blink, shield, heal, minions, rage]` | `abilities` |
| **技能间隔（秒）**<br>数字越小招式越频繁 | 3 到 600 | `8` | `ability-seconds` |
| **随从种类** | 点击从列表中选择： `ZOMBIE` — 僵尸; `HUSK` — 尸壳; `SKELETON` — 骷髅; `STRAY` — 流浪者; `WITHER_SKELETON` — 凋灵骷髅; `PIGLIN_BRUTE` — 猪灵蛮兵; `VINDICATOR` — 卫道士; `IRON_GOLEM` — 铁傀儡; `RAVAGER` — 劫掠兽; `BLAZE` — 烈焰人; `SPIDER` — 蜘蛛; `ZOGLIN` — 僵尸疣猪兽; `WARDEN` — 监守者 | `SKELETON` | `minions.mob` |
| **随从数量** | 0 到 20 | `3` | `minions.count` |
| **手持物品**<br>仅外观，伤害不变 | 点击从列表中选择： `AIR`, `IRON_SWORD`, `IRON_AXE`, `MACE`… | `AIR` | `weapon` |
| **前三名奖励**<br>[GUIDE](GUIDE.zh.md#boss-prizes) | 打开 | — | `prizes` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **在哪些竞技场**<br>首领只在 PvP 竞技场出现, 不论在哪张地图。 都没选 — 哪里都不出现 | 点击选择地图 | `[all]` | `arenas` |
| **有多个竞技场时** | 点击从列表中选择： `all` — 同时在所有竞技场; `random` — 随机一个 | `all` | `start-on` |
| **按时间表**<br>关闭则只能“立即开始” | 开或关 | `true` | `schedule` |
| **间隔分钟** | 1 到 100000 | `240` | `every-minutes` |
| **额外随机分钟**<br>每 90 分钟再加 30——下一次在 90–120 分钟后 | 0 到 100000 | `60` | `spread-minutes` |
| **在线玩家至少**<br>0 — 服务器没人也会出现 | 0 到 1000 | `0` | `min-players` |
| **日期**<br>未选择则每天 | 打开，点击切换每一项： `MON` — 周一; `TUE` — 周二; `WED` — 周三; `THU` — 周四; `FRI` — 周五; `SAT` — 周六; `SUN` — 周日 | `[]` | `days` |
| **开始时间**<br>服务器时间：18:00 | 在聊天中输入 | `00:00` | `from` |
| **结束时间**<br>服务器时间：22:00 | 在聊天中输入 | `23:59` | `to` |
| **期间玩家互不攻击** | 开或关 | `false` | `no-pvp` |
| **顶部进度条**<br>屏幕上方显示血量或分数 | 开或关 | `true` | `boss-bar` |
| **进度条颜色** | 点击从列表中选择： `PINK` — 粉色; `BLUE` — 蓝色; `RED` — 红色; `GREEN` — 绿色; `YELLOW` — 黄色; `PURPLE` — 紫色; `WHITE` — 白色 | `PURPLE` | `bar-color` |
| **获奖最低伤害 %**<br>伤害不足者没有分成也没有奖品 | 0 到 100 | `1` | `min-damage-percent` |

<a id="contest-prizes"></a>
## 竞赛 / 首领 → 前三名奖励

文件: `plugins/IBEconomy/events/contests.yml` → `prizes`

Boss 的按钮相同，文件为 `plugins/IBEconomy/events/boss.yml` → `list.<id>.prizes`。[工作方式与示例](GUIDE.zh.md#boss-prizes)、[命令可用的词](GUIDE.zh.md#command-words)。

文件中的条目，例如 `1`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **奖励：金钱** | 数字 | `5000` | `money` |
| **货币** | 从列表中选择货币 | `""` | `currency` |
| **奖励：物品** | 打开后点击自己背包里的物品；Shift + 点击设置数量（和概率） | `[]` | `items` |
| **命令**<br>由控制台执行，%player% 是玩家： ibcase givekey %player% common 1 | 点击——逐行编辑 | `[]` | `commands` |
| **奖励名称**<br>奖励是命令时：{key:rare} | 在聊天中输入 | — | `text` |

<a id="deathchest"></a>
## 死亡宝箱

文件: `plugins/IBEconomy/events/death-chest.yml` → `list`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `death`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:dcn-death}` | `name` |
| **启用** | 开或关 | `true` | `enabled` |
| **箱子方块** | 点击下方自己背包里的物品 | `CHEST` | `block` |
| **出现频率**<br>比其他越大越常见 | 0 到 10000 | `10` | `weight` |
| **不同物品至少** | 1 到 27 | `6` | `min-items` |
| **最多物品数** | 1 到 27 | `10` | `max-items` |
| **内容物**<br>每件物品有各自概率 | 打开后点击自己背包里的物品；Shift + 点击设置数量（和概率） | … | `items` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **在哪些竞技场**<br>宝箱只在 PvP 竞技场出现。 都没选 — 哪里都不出现 | 点击选择地图 | `[all]` | `arenas` |
| **有多个竞技场时** | 点击从列表中选择： `all` — 同时在所有竞技场; `random` — 随机一个 | `random` | `start-on` |
| **按时间表**<br>关闭则只能“立即开始” | 开或关 | `true` | `schedule` |
| **间隔分钟** | 1 到 100000 | `180` | `every-minutes` |
| **额外随机分钟**<br>每 90 分钟再加 30——下一次在 90–120 分钟后 | 0 到 100000 | `30` | `spread-minutes` |
| **在线玩家至少**<br>0 — 服务器没人也会出现 | 0 到 1000 | `2` | `min-players` |
| **日期**<br>未选择则每天 | 打开，点击切换每一项： `MON` — 周一; `TUE` — 周二; `WED` — 周三; `THU` — 周四; `FRI` — 周五; `SAT` — 周六; `SUN` — 周日 | `[]` | `days` |
| **开始时间**<br>服务器时间：18:00 | 在聊天中输入 | `00:00` | `from` |
| **结束时间**<br>服务器时间：22:00 | 在聊天中输入 | `23:59` | `to` |
| **多少秒后打开**<br>在此之前无法打开，上方有倒计时 | 0 到 100000 | `120` | `open-after-seconds` |
| **停留分钟** | 1 到 10000 | `5` | `stay-minutes` |
| **上方光柱** | 开或关 | `true` | `beam` |

<a id="courier"></a>
## 快递员

文件: `plugins/IBEconomy/events/courier.yml`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **在哪里生效**<br>没有地图则不生效 | 点击选择地图 | `[]` | `maps` |
| **在哪个世界（可选）**<br>收件人出现的地方。 不选则由插件决定 | 点击选择地图 | `[]` | `worlds` |
| **货币** | 从列表中选择货币 | `""` | `currency` |
| **基础报酬** | 数字 | `100` | `pay.base` |
| **每 100 方块加** | 数字 | `200` | `pay.per-100-blocks` |
| **上限，0 为不限** | 数字 | `5000` | `pay.max` |
| **最近距离（方块）**<br>以接包裹的玩家计算 | 1 到 1000000 | `150` | `min-distance` |
| **最远距离（方块）** | 1 到 1000000 | `600` | `max-distance` |
| **基础时间（秒）** | 0 到 100000 | `60` | `time.base-seconds` |
| **每 100 方块加秒数** | 0 到 100000 | `30` | `time.seconds-per-100-blocks` |
| **每日包裹，0 为不限** | 0 到 100000 | `5` | `per-day` |
| **传送会丢失** | 开或关 | `true` | `lose-on-teleport` |
| **死亡会丢失** | 开或关 | `true` | `lose-on-death` |
| **屏幕上方的指南针**<br>为该地图玩家显示方向箭头和距离 | 开或关 | `true` | `compass` |
| **进度条颜色** | 点击从列表中选择： `PINK` — 粉色; `BLUE` — 蓝色; `RED` — 红色; `GREEN` — 绿色; `YELLOW` — 黄色; `PURPLE` — 紫色; `WHITE` — 白色 | `GREEN` | `bar-color` |
| **管理员传送按钮**<br>管理员在聊天中看到传送按钮，玩家看不到 | 开或关 | `true` | `admin-teleport` |

<a id="pass"></a>
## 赛季通行证

文件: `plugins/IBEconomy/game/pass.yml` → `pass.levels`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `1`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **所有人：金钱** | 数字 | `200` | `free.money` |
| **所有人：货币** | 从列表中选择货币 | — | `free.currency` |
| **所有人：物品** | 打开后点击自己背包里的物品；Shift + 点击设置数量（和概率） | — | `free.items` |
| **所有人：命令** | 点击——逐行编辑 | — | `free.commands` |
| **所有人：菜单文字** | 在聊天中输入 | — | `free.text` |
| **高级：金钱** | 数字 | `10` | `premium.money` |
| **高级：货币** | 从列表中选择货币 | `rubies` | `premium.currency` |
| **高级：物品** | 打开后点击自己背包里的物品；Shift + 点击设置数量（和概率） | — | `premium.items` |
| **高级：命令** | 点击——逐行编辑 | — | `premium.commands` |
| **高级：菜单文字** | 在聊天中输入 | — | `premium.text` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **全服统一或每图独立** | 点击从列表中选择： `per-map` — 每张地图独立; `server` — 全服统一 | `per-map` | `mode` |
| **地图**<br>world-groups 中的组或世界。 留空——所有地图 | 点击选择地图 | `[]` | `maps` |
| **这些地图除外** | 点击选择地图 | `[hub]` | `disabled-maps` |
| **新赛季** | 点击从列表中选择： `monthly` — 每月; `weekly` — 每周; `never` — 从不 | `monthly` | `reset` |
| **每级所需经验** | 1 到 1000000 | `100` | `xp-per-level` |
| **高级权限**<br>拥有者获得高级奖励：group.vip | 在聊天中输入 | `group.vip` | `premium-permission` |
| **高级名称** | 在聊天中输入 | `VIP` | `premium-name` |

<a id="events"></a>
## 经济活动

文件: `plugins/IBEconomy/economy/economy-events.yml` → `economy-events.list`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `double-weekend`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:ev-name-weekend}` | `name` |
| **启用** | 开或关 | `false` | `enabled` |
| **日期**<br>未选择则每天 | 打开，点击切换每一项： `MON` — 周一; `TUE` — 周二; `WED` — 周三; `THU` — 周四; `FRI` — 周五; `SAT` — 周六; `SUN` — 周日 | `[SAT, SUN]` | `days` |
| **开始时间**<br>服务器时间：18:00 | 在聊天中输入 | `00:00` | `from` |
| **结束时间**<br>服务器时间：22:00 | 在聊天中输入 | `23:59` | `to` |
| **怪物和矿石收入 ×** | 数字 | `2` | `earnings-multiplier` |
| **出售价格 ×** | 数字 | — | `sell-multiplier` |
| **任务通行证经验 ×** | 数字 | `2` | `quest-xp-multiplier` |
| **捐赠商店折扣 %** | 0 到 100 | — | `shop-discount` |
| **赌场抽成减少 %** | 0 到 100 | — | `casino-edge-minus` |
| **地图**<br>world-groups 中的组或世界。 留空——所有地图 | 点击选择地图 | `[]` | `maps` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **聊天公告** | 开或关 | `true` | `announce` |

<a id="achievements"></a>
## 成就

文件: `plugins/IBEconomy/game/achievements.yml` → `achievements`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

文件中的条目，例如 `first-money`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:ach-first-money}` | `name` |
| **图标** | 点击下方自己背包里的物品 | `GOLD_NUGGET` | `icon` |
| **要做什么** | 点击从列表中选择： `earn-money` — 赚钱; `sell-items` — 出售物品; `sell-money` — 靠出售赚钱; `mine` — 挖矿石; `kill` — 击杀怪物; `quest` — 完成任务; `case-open` — 开箱子; `auction-sell` — 在拍卖行卖出; `auction-buy` — 在拍卖行购买; `daily-streak` — 连续 /daily 天数; `collection` — 完成收藏; `contract` — 参与合约; `arena-kill` — 在 PvP 竞技场击败玩家; `duel-win` — 赢得决斗; `airdrop` — 清空空投; `contest` — 竞赛获得名次; … | `earn-money` | `type` |
| **数量**<br>名称里的 {target} 就是这个数字 | 数字 | `1000` | `target` |
| **仅限**<br>方块、怪物或箱子：DIAMOND、ZOMBIE、common。 留空——任何都算 | 在聊天中输入 | — | `filter` |
| **称号**<br>玩家在菜单中佩戴。 由 %ibeco_title% 显示。留空则无 | 在聊天中输入 | — | `title` |
| **地图**<br>world-groups 中的组或世界。 留空——所有地图 | 点击选择地图 | — | `maps` |
| **奖励：金钱** | 数字 | `100` | `reward.money` |
| **货币** | 从列表中选择货币 | — | `reward.currency` |
| **奖励：物品** | 打开后点击自己背包里的物品；Shift + 点击设置数量（和概率） | — | `reward.items` |
| **命令**<br>由控制台执行，%player% 是玩家： ibcase givekey %player% common 1 | 点击——逐行编辑 | — | `reward.commands` |
| **奖励名称**<br>奖励是命令时：{key:rare} | 在聊天中输入 | — | `reward.text` |

<a id="stickers"></a>
## 贴纸

文件: `plugins/IBEconomy/game/stickers.yml` → `packs`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `heroes`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:stp-heroes}` | `name` |
| **颜色** | 16 种颜色之一或自定义 | `&b` | `color` |
| **图标** | 点击下方自己背包里的物品 | `SHIELD` | `icon` |
| **价格** | 数字 | `80` | `price` |
| **货币** | 从列表中选择货币 | `rubies` | `currency` |
| **启用** | 开或关 | `true` | `enabled` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **这些地图除外** | 点击选择地图 | `[]` | `disabled-maps` |
| **昵称后的样式**<br>%sticker% 为贴纸本身 | 在聊天中输入 | ` %sticker%` | `format` |
| **颜色：普通** | 16 种颜色之一或自定义 | `&7` | `rarities.common` |
| **颜色：罕见** | 16 种颜色之一或自定义 | `&b` | `rarities.uncommon` |
| **颜色：稀有** | 16 种颜色之一或自定义 | `&a` | `rarities.rare` |
| **颜色：史诗** | 16 种颜色之一或自定义 | `&e` | `rarities.epic` |
| **颜色：传说** | 16 种颜色之一或自定义 | `&6` | `rarities.legendary` |

<a id="sticker"></a>
## 贴纸 → 贴纸包 → 自己的贴纸

文件: `plugins/IBEconomy/game/stickers.yml` → `packs.heroes.own`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | — | `name` |
| **颜色** | 16 种颜色之一或自定义 | — | `color` |
| **启用** | 开或关 | `true` | `enabled` |

<a id="boosters"></a>
## 加成

文件: `plugins/IBEconomy/game/boosters.yml` → `boosters.list`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `x1_5`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:booster-name-x1_5}` | `name` |
| **图标** | 点击下方自己背包里的物品 | `LIME_DYE` | `icon` |
| **金钱 ×** | 1 到 100 | `1.5` | `multiplier` |
| **分钟** | 1 到 100000 | `30` | `minutes` |
| **价格** | 数字 | `5000` | `price` |
| **货币** | 从列表中选择货币 | `""` | `currency` |
| **全图生效** | 开或关 | `false` | `global` |
| **权限**<br>只有拥有者能看到。前面加 !—— 只有没有的人能看到。留空——所有人 | 在聊天中输入 | — | `permission` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **增加内容** | 打开，点击切换每一项： `earnings` — 怪物和矿石; `sell` — /sell; `jobs` — 职业 | `[earnings, sell, jobs]` | `applies-to` |
| **个人与全图叠加** | 开或关 | `true` | `stack` |
| **收入归国库** | 开或关 | `true` | `to-treasury` |

<a id="promo"></a>
## 兑换码

文件: `plugins/IBEconomy/config.yml` → `promo-codes.codes`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **奖励：金钱** | 数字 | — | `amount` |
| **货币** | 从列表中选择货币 | — | `currency` |
| **奖励：物品** | 打开后点击自己背包里的物品；Shift + 点击设置数量（和概率） | — | `items` |
| **命令**<br>由控制台执行，%player% 是玩家： ibcase givekey %player% common 1 | 点击——逐行编辑 | — | `commands` |
| **总次数**<br>0 为不限 | 数字 | — | `uses` |
| **每人限购，0 为不限** | 1 到 1000 | — | `per-player` |
| **截止日期**<br>例如 2027-01-31，留空则永久 | 在聊天中输入 | — | `expires` |
| **权限**<br>只有拥有者能看到。前面加 !—— 只有没有的人能看到。留空——所有人 | 在聊天中输入 | — | `permission` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |

<a id="announce"></a>
## 付费公告

文件: `plugins/IBEconomy/shops/announce.yml`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **地图**<br>world-groups 中的组或世界。 留空——所有地图 | 点击选择地图 | `[]` | `maps` |
| **这些地图除外** | 点击选择地图 | `[hub, lobby, spawn]` | `disabled-maps` |
| **价格** | 数字 | `1500` | `price` |
| **货币** | 从列表中选择货币 | `""` | `currency` |
| **每人间隔（分钟）** | 数字 | `10` | `cooldown-minutes` |
| **任意两条间隔（秒）** | 数字 | `60` | `pause-seconds` |
| **最少字数** | 数字 | `5` | `min-length` |
| **最多字数** | 数字 | `120` | `max-length` |
| **允许链接** | 开或关 | `false` | `links` |
| **音效** | 在聊天中输入 | `BLOCK_NOTE_BLOCK_PLING` | `sound` |
| **外观**<br>%player% 为玩家，%text% 为内容 | 点击——逐行编辑 | … | `format` |

<a id="smith"></a>
## 铁匠

文件: `plugins/IBEconomy/shops/smith.yml`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **地图**<br>world-groups 中的组或世界。 留空——所有地图 | 点击选择地图 | `[]` | `maps` |
| **这些地图除外** | 点击选择地图 | `[hub, lobby, spawn]` | `disabled-maps` |
| **货币** | 从列表中选择货币 | `""` | `currency` |
| **修理** | 开或关 | `true` | `repair.enabled` |
| **修理价格**<br>按材质完全修理：IRON、DIAMOND、ELYTRA | 打开：为每个特权设置数值 | … | `repair.prices` |
| **每级附魔加价 %** | 数字 | `5` | `repair.percent-per-enchant-level` |
| **最低价格** | 数字 | `10` | `repair.min-price` |
| **附魔** | 开或关 | `true` | `enchant.enabled` |
| **附魔价格**<br>一级价格，二级翻倍。 0 为不出售 | 打开：为每个特权设置数值 | … | `enchant.prices` |
| **最高等级**<br>sharpness 7 高于原版。 未填写则同原版 | 打开：为每个特权设置数值 | `[]` | `enchant.max-level` |
| **不出售** | 点击——逐行编辑 | `[binding_curse, vanishing_curse]` | `enchant.disabled` |

<a id="drinks"></a>
## 饮品 → 饮品

文件: `plugins/IBEconomy/shops/drinks.yml` → `sections.drinks.items`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `lemonade`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:dr-lemonade}` | `name` |
| **颜色** | 16 种颜色之一或自定义 | `&e` | `color` |
| **图标** | 点击下方自己背包里的物品 | `POTION` | `icon` |
| **价格** | 数字 | `150` | `price` |
| **货币** | 从列表中选择货币 | — | `currency` |
| **冷却（秒）** | 数字 | `30` | `cooldown-seconds` |
| **效果** | 打开：选择效果、等级和秒数 | `[speed;1;480]` | `effects` |
| **启用** | 开或关 | `true` | `enabled` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **地图**<br>world-groups 中的组或世界。 留空——所有地图 | 点击选择地图 | `[]` | `maps` |
| **这些地图除外** | 点击选择地图 | `[hub, lobby, spawn]` | `disabled-maps` |
| **此分类启用** | 开或关 | `true` | `sections.drinks.enabled` |

<a id="vapes"></a>
## 饮品 → 电子烟

文件: `plugins/IBEconomy/shops/drinks.yml` → `sections.vapes.items`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `mint`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:dr-vape-mint}` | `name` |
| **颜色** | 16 种颜色之一或自定义 | `&b` | `color` |
| **图标** | 点击下方自己背包里的物品 | `BREEZE_ROD` | `icon` |
| **价格** | 数字 | `300` | `price` |
| **每支口数** | 1 到 10000 | `20` | `puffs` |
| **货币** | 从列表中选择货币 | — | `currency` |
| **冷却（秒）** | 数字 | `60` | `cooldown-seconds` |
| **效果** | 打开：选择效果、等级和秒数 | `[speed;1;300, slow_falling;1;30]` | `effects` |
| **启用** | 开或关 | `true` | `enabled` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **地图**<br>world-groups 中的组或世界。 留空——所有地图 | 点击选择地图 | `[]` | `maps` |
| **这些地图除外** | 点击选择地图 | `[hub, lobby, spawn]` | `disabled-maps` |
| **出售电子烟**<br>开启 — 生存的 /shop 会出现 “电子烟”分类。 有儿童的服务器请勿开启 | 开或关 | `false` | `sections.vapes.enabled` |
| **也显示在 /drinks 菜单** | 开或关 | `false` | `sections.vapes.in-drinks` |

<a id="storage"></a>
## 个人仓库

文件: `plugins/IBEconomy/shops/storage.yml` → `pages`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **价格** | 数字 | — | `price` |
| **货币** | 从列表中选择货币 | — | `currency` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **地图**<br>world-groups 中的组或世界。 留空——所有地图 | 点击选择地图 | `[]` | `maps` |
| **这些地图除外** | 点击选择地图 | `[hub, lobby, spawn, anarchy]` | `disabled-maps` |
| **禁止存放**<br>SPAWNER、*SHULKER_BOX（* 任意字符） | 点击——逐行编辑 | `[]` | `blocked` |
| **特权赠送页数** | 打开：为每个特权设置数值 | … | `gift-pages` |
| **地图重置时清空** | 开或关 | `false` | `clear-on-wipe` |

<a id="casino"></a>
## 赌场

文件: `plugins/IBEconomy/game/casino.yml` → `casino`

**单个条目的卡片**

文件中的条目，例如 `enabled`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **货币** | 从列表中选择货币 | — | `currency` |
| **最小下注** | 数字 | — | `min` |
| **最大下注** | 数字 | — | `max` |
| **金钱手续费 %**<br>进入国库。0 — 无 | 0 到 100 | — | `fee-percent` |
| **赌场抽成 %** | 0 到 100 | — | `house-edge` |
| **每日次数**<br>0 为不限 | 数字 | — | `daily-plays` |
| **同时开放赌局** | 数字 | — | `max-open` |
| **赌局等待（分钟）** | 数字 | — | `expire-minutes` |
| **挑战等待（秒）** | 数字 | — | `expire-seconds` |
| **每轮时长（秒）** | 数字 | — | `duration-seconds` |
| **等待第二人（分钟）** | 数字 | — | `wait-minutes` |
| **最多玩家** | 数字 | — | `max-players` |
| **选择时间（秒）** | 数字 | — | `pick-seconds` |
| **下注时间（秒）** | 数字 | — | `betting-seconds` |
| **轮次间隔（秒）** | 数字 | — | `round-seconds` |
| **增长速度** | 数字 | — | `speed` |
| **最高倍率** | 数字 | — | `max-multiplier` |
| **红色赔率 ×** | 数字 | — | `payout-red` |
| **黑色赔率 ×** | 数字 | — | `payout-black` |
| **绿色赔率 ×** | 数字 | — | `payout-green` |
| **默认地雷数** | 1 到 24 | — | `default-mines` |
| **公告下注起点** | 数字 | — | `broadcast-bet` |
| **快速下注** | 点击——逐行编辑 | — | `quick-bets` |
| **可用命令游玩** | 开或关 | — | `play-by-command` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **每日亏损上限**<br>0 为不限 | 数字 | `0` | `daily-loss-limit` |
| **公告赢钱起点** | 数字 | `10000` | `broadcast-win` |
| **小号不能互相对赌** | 开或关 | `true` | `block-alts` |
| **可用红宝石下注** | 开或关 | `false` | `allow-extra-currencies` |
| **这些地图除外** | 点击选择地图 | `[hub]` | `disabled-maps` |

<a id="slots"></a>
## 赌场 → 老虎机：图案

文件: `plugins/IBEconomy/game/casino.yml` → `casino.slots.symbols`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **物品** | 点击下方自己背包里的物品 | — | `item` |
| **频率（权重）**<br>比其他越大，出现越多 | 数字 | — | `weight` |
| **三个相同：赌注 ×** | 数字 | — | `pay3` |
| **两个相同：赌注 ×** | 数字 | — | `pay2` |

<a id="clan-common"></a>
## 公会 → 基本设置

文件: `plugins/IBEconomy/clans/clans.yml`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **公会价格** | 数字 | `10000` | `create.price` |
| **名称最少** | 1 到 32 | `3` | `create.name-min` |
| **名称最多** | 1 到 32 | `16` | `create.name-max` |
| **标签最少** | 1 到 16 | `2` | `create.tag-min` |
| **标签最多** | 1 到 16 | `5` | `create.tag-max` |
| **禁用词** | 点击——逐行编辑 | … | `create.banned-words` |
| **聊天公告** | 开或关 | `true` | `create.announce` |
| **这些地图除外** | 点击选择地图 | `[hub]` | `disabled-maps` |
| **退出后等待（小时）** | 数字 | `24` | `rejoin-hours` |
| **新人天数** | 数字 | `3` | `novice-days` |
| **邀请有效（小时）** | 数字 | `48` | `invite-hours` |
| **成员互不伤害** | 开或关 | `true` | `friendly-fire.protect` |
| **会长可切换** | 开或关 | `true` | `friendly-fire.allow-toggle` |
| **公会聊天** | 开或关 | `true` | `chat.enabled` |
| **公会聊天样式** | 在聊天中输入 | `&8[%tag%&8] &7%role% &f%player%&8: &a%message%` | `chat.format` |
| **公会之家** | 开或关 | `true` | `home.enabled` |
| **站立不动（秒）** | 数字 | `5` | `home.warmup-seconds` |
| **冷却（秒）** | 数字 | `60` | `home.cooldown-seconds` |
| **会长缺席换任（天）** | 数字 | `30` | `inactive.leader-days` |
| **无人后解散（天）**<br>0 为从不 | 数字 | `0` | `inactive.disband-days` |
| **最多盟友** | 数字 | `3` | `alliances.max` |

<a id="clan-money"></a>
## 公会 → 资金与重置

文件: `plugins/IBEconomy/clans/clans.yml`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **公会金库** | 开或关 | `true` | `bank.enabled` |
| **会费** | 开或关 | `true` | `bank.fee.enabled` |
| **会费间隔（天）** | 数字 | `7` | `bank.fee.every-days` |
| **最高会费** | 数字 | `100000` | `bank.fee.max` |
| **收入提成** | 开或关 | `true` | `bank.percent.enabled` |
| **最高百分比** | 0 到 100 | `10` | `bank.percent.max` |
| **公会仓库** | 开或关 | `true` | `vault.enabled` |
| **禁止存放**<br>SPAWNER、*SHULKER_BOX（* 任意字符） | 点击——逐行编辑 | `[]` | `vault.blocked` |
| **工资间隔（天）** | 数字 | `7` | `salaries.every-days` |
| **最高工资** | 数字 | `50000` | `salaries.max` |
| **公会红宝石** | 开或关 | `true` | `rubies.enabled` |
| **改名（红宝石）** | 数字 | `100` | `rubies.rename-price` |
| **自定义图标（红宝石）** | 数字 | `50` | `rubies.icon-price` |
| **第二个家（红宝石）** | 数字 | `150` | `rubies.second-home-price` |
| **重置保留金库 %** | 0 到 100 | `0` | `wipe.keep-bank-percent` |
| **重置清空仓库** | 开或关 | `true` | `wipe.clear-vault` |
| **重置移除家** | 开或关 | `true` | `wipe.clear-homes` |

<a id="clan-roles"></a>
## 公会 → 职位

文件: `plugins/IBEconomy/clans/clans.yml` → `roles`

文件中的条目，例如 `deputy`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **权限** | 打开，点击切换每一项： `vault` — 仓库; `invite` — 邀请; `kick` — 踢出; `withdraw` — 从金库取款; `sethome` — 设置家; `settings` — 设置; `roles` — 任命职位; `upgrade` — 购买升级 | … | `perms` |
| **每日取款上限** | 数字 | `50000` | `withdraw-per-day` |

<a id="clan-levels"></a>
## 公会 → 等级

文件: `plugins/IBEconomy/clans/clans.yml` → `levels`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **所需经验** | 数字 | — | `xp` |
| **成员数** | 数字 | — | `members` |
| **仓库格数** | 0 到 54 | — | `vault` |
| **金库上限** | 数字 | — | `bank` |
| **家的数量** | 数字 | — | `homes` |

<a id="clan-xp"></a>
## 公会 → 经验

文件: `plugins/IBEconomy/clans/clans.yml` → `xp.sources`

**单个条目的卡片**

文件中的条目，例如 `sell-money`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **每** | 数字 | `1000` | `each` |
| **给予公会经验** | 数字 | `1` | `xp` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **每人每日上限** | 数字 | `100` | `daily-limit-per-player` |
| **计入同 IP 玩家**<br>关闭——击杀自己的小号没有奖励 | 开或关 | `false` | `count-same-ip` |

<a id="clan-tasks"></a>
## 公会 → 任务

文件: `plugins/IBEconomy/clans/clans.yml` → `tasks.list`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **要做什么** | 点击从列表中选择： `sell-money` — 靠出售赚钱; `kill` — 击杀怪物; `mine` — 挖矿石; `quest` — 完成任务; `online` — 在线分钟; `player-kill` — 击杀玩家; `auction-sell` — 在拍卖行卖出; `daily` — 领取每日奖励 | — | `type` |
| **数量** | 数字 | — | `amount` |
| **奖励：金钱** | 数字 | — | `money` |
| **给予公会经验** | 数字 | — | `xp` |
| **地图**<br>world-groups 中的组或世界。 留空——所有地图 | 点击选择地图 | — | `maps` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **每周任务数** | 数字 | `3` | `per-week` |

<a id="clan-boosters"></a>
## 公会 → 公会加成

文件: `plugins/IBEconomy/clans/clans.yml` → `boosters.list`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `small`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **图标** | 点击下方自己背包里的物品 | `GLASS_BOTTLE` | `icon` |
| **金钱 ×** | 1 到 100 | `1.25` | `multiplier` |
| **分钟** | 1 到 100000 | `60` | `minutes` |
| **价格** | 数字 | `20000` | `price` |
| **货币** | 从列表中选择货币 | `""` | `currency` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **最多小时** | 数字 | `24` | `max-hours` |

<a id="clan-styles"></a>
## 公会 → 标签样式

文件: `plugins/IBEconomy/clans/clans.yml` → `tag-styles`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

文件中的条目，例如 `plain`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **名称** | 在聊天中输入 | `{t:cl-style-plain}` | `name` |
| **标签样式**<br>%tag% 为标签本身 | 在聊天中输入 | `&8[&f%tag%&8]` | `format` |
| **价格** | 数字 | `0` | `price` |

<a id="clan-base"></a>
## 公会 → 基地与护盾

文件: `plugins/IBEconomy/clans/clans.yml` → `base`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **基地方块** | 点击下方自己背包里的物品 | `LODESTONE` | `block` |
| **可突袭地图** | 点击选择地图 | `[anarchy]` | `raid-maps` |
| **外人不可进入** | 开或关 | `false` | `closed-on-raid-maps` |
| **基地内 PvP** | 开或关 | `true` | `pvp-on-raid-maps` |
| **欠费宽限（天）** | 数字 | `7` | `grace-days` |
| **被毁后等待（小时）** | 数字 | `24` | `destroyed-hours` |
| **爆炸范围（格）** | 数字 | `4.0` | `damage-radius` |
| **无人在线时伤害 ×** | 0 到 1 | `0.5` | `offline-damage` |
| **突袭时长（秒）** | 数字 | `120` | `raid-seconds` |
| **修理价格** | 数字 | `10000` | `repair-price` |
| **护盾方式** | 点击从列表中选择： `parts` — 分段; `strict` — 严格 | `parts` | `shield.mode` |
| **每小时价格** | 数字 | `5000` | `shield.price-per-hour` |
| **最多小时** | 数字 | `12` | `shield.max-hours` |
| **储备恢复（小时）** | 数字 | `24` | `shield.refill-hours` |
| **护盾后间隔（小时）** | 数字 | `24` | `shield.cooldown-hours` |
| **最短间隔（小时）** | 数字 | `3` | `shield.min-pause-hours` |
| **护盾封闭入口** | 开或关 | `true` | `shield.closes-entry` |
| **动态标签（红宝石）** | 数字 | `150` | `animated-label-price` |

<a id="clan-base-levels"></a>
## 公会 → 基地等级

文件: `plugins/IBEconomy/clans/clans.yml` → `base.levels`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **宽度（格）** | 3 到 501 | — | `size` |
| **耐久** | 数字 | — | `hp` |
| **价格** | 数字 | — | `price` |
| **每周维护费** | 数字 | — | `upkeep` |

<a id="clan-wars"></a>
## 公会 → 战争、据点、荣誉

文件: `plugins/IBEconomy/clans/clans.yml`

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **战争地图** | 点击——逐行编辑 | `[anarchy]` | `wars.maps` |
| **最小赌注** | 数字 | `10000` | `wars.min-stake` |
| **最大赌注** | 数字 | `1000000` | `wars.max-stake` |
| **归国库 %** | 0 到 100 | `5` | `wars.tax-percent` |
| **准备（小时）** | 数字 | `24` | `wars.prepare-hours` |
| **战争时长（小时）** | 数字 | `72` | `wars.fight-hours` |
| **获胜击杀数** | 数字 | `50` | `wars.points-to-win` |
| **同一受害者计数间隔（分钟）** | 数字 | `10` | `wars.same-victim-minutes` |
| **再次开战（小时）** | 数字 | `72` | `wars.again-hours` |
| **占领点地图** | 点击——逐行编辑 | `[anarchy]` | `points.maps` |
| **占领时长（秒）** | 数字 | `300` | `points.capture-seconds` |
| **每小时收入** | 数字 | `1000` | `points.income-per-hour` |
| **每公会据点数** | 数字 | `1` | `points.per-clan` |
| **半径（格）** | 数字 | `6` | `points.radius` |
| **荣誉殿堂** | 开或关 | `true` | `fame.enabled` |
| **荣誉殿堂名次奖** | 打开：每个名次的金钱 | `[50000, 25000, 10000]` | `fame.prizes` |

<a id="clan-kits"></a>
## 公会 → 公会礼包

文件: `plugins/IBEconomy/clans/clans.yml` → `kit.levels`

这是列表：点击条目打开它的卡片，“添加”会新建一个。

**单个条目的卡片**

文件中的条目，例如 `2`:

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **物品** | 打开后点击自己背包里的物品；Shift + 点击设置数量（和概率） | … | `items` |

**通用设置**

| 按钮 | 如何修改 | 初始值 | 文件中 |
|---|---|---|---|
| **启用** | 开或关 | `true` | `enabled` |
| **间隔（小时）** | 数字 | `24` | `every-hours` |
| **入会至少（小时）** | 数字 | `24` | `member-hours` |
| **地图**<br>world-groups 中的组或世界。 留空——所有地图 | 点击选择地图 | `[]` | `maps` |
