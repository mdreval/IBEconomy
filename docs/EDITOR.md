**English** · [Русский](EDITOR.ru.md) · [Українська](EDITOR.uk.md) · [Deutsch](EDITOR.de.md) · [Español](EDITOR.es.md) · [Français](EDITOR.fr.md) · [Polski](EDITOR.pl.md) · [Português](EDITOR.pt.md) · [Türkçe](EDITOR.tr.md) · [中文](EDITOR.zh.md)

# Editor, page 2: every button

This page lists **every button** of the second page of `/ibe editor` (1.6.0): how to change it, what it is at first and where it lies in the file. What each function does and how to start it is in the [guide](GUIDE.md#v160).

**How to open:** `/ibe editor` → **Next page**. The permission: `ibeconomy.admin`.

- **A number:** a click adds, a right click takes away, **Shift + click** lets you type your own number in the chat. Limits are given in the table.
- **On / off:** one click.
- **Text and lists:** a click, then type in the chat. `cancel` — nothing changes.
- **Items:** open the button and click items in your own inventory below, they stay with you.
- **Undo:** the clock at the top takes back up to 30 changes.
- Every change is saved at once, `/ibe reload` is not needed. It is needed when you edit the file by hand.

| | |
|---|---|
| [PvP arenas and duel arenas](#arenas) | [Duels for a stake](#duels) |
| [Combat mode](#combat) | [Battle items](#battle) |
| [Battle items → The trap](#trap) | [Airdrop](#airdrop) |
| [Secret trader → Settings](#trader) | [Secret trader → Goods](#trader-goods) |
| [Contests → Contests and the schedule](#contest) | [Boss → Bosses and the schedule](#boss) |
| [Contests / Boss → Prizes for three places](#contest-prizes) | [Death chest](#deathchest) |
| [Courier](#courier) | [Season pass](#pass) |
| [Economy events](#events) | [Achievements](#achievements) |
| [Stickers](#stickers) | [Stickers → a pack → own stickers](#sticker) |
| [Boosters](#boosters) | [Promo codes](#promo) |
| [Paid announcements](#announce) | [Smith](#smith) |
| [Drinks → Drinks](#drinks) | [Drinks → Vapes](#vapes) |
| [Personal storage](#storage) | [Casino](#casino) |
| [Casino → Slots: symbols](#slots) | [Clans → Main settings](#clan-common) |
| [Clans → Money and wipes](#clan-money) | [Clans → Roles](#clan-roles) |
| [Clans → Levels](#clan-levels) | [Clans → Experience](#clan-xp) |
| [Clans → Tasks](#clan-tasks) | [Clans → Clan boosters](#clan-boosters) |
| [Clans → Tag styles](#clan-styles) | [Clans → Base and shield](#clan-base) |
| [Clans → Base levels](#clan-base-levels) | [Clans → Wars, points, fame](#clan-wars) |
| [Clans → Clan kits](#clan-kits) |  |

<a id="arenas"></a>
## PvP arenas and duel arenas

File: `plugins/IBEconomy/pvp/arenas.yml` → `arenas`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | — | `name` |
| **Icon** | click an item in your inventory below | `IRON_SWORD` | `icon` |
| **Works** | on or off | `true` | `enabled` |
| **What kind** | a click picks from the list: `pvp` — PvP arena; `duel` — Duel arena | `pvp` | `type` |
| **Radius, blocks** | from 3 to 500 | — | `radius` |
| **Bottom, Y** | from -64 to 2000 | — | `min-y` |
| **Top, Y** | from -64 to 2000 | — | `max-y` |
| **Where one appears** | a click picks from the list: `random` — At a random place inside; `points` — At the marked points | `random` | `entry` |
| **Points of appearing** | Click — places on the map | `[]` | `points` |
| **Protection after entering, seconds** | from 0 to 600 | `5` | `protect-seconds` |
| **Stand still to leave, seconds**<br>0 — the exit works at once. Never during a fight | from 0 to 600 | `0` | `leave-seconds` |
| **Items stay after death**<br>Off — the items drop on any death: from a player, a boss, mobs or a fall | on or off | `false` | `keep-items` |
| **Levels stay after death** | on or off | `true` | `keep-levels` |
| **A kill restores health** | on or off | `false` | `heal-on-kill` |
| **Players at most** | from 0 to 1000 | `0` | `max-players` |
| **Price of entering** | a number | `0` | `entry-price` |
| **What is allowed** | open, a click switches each one: `pearl` — Ender pearls; `golden-apple` — Golden apples; `enchanted-apple` — Enchanted golden apples; `potion` — Potions; `drinks` — Drinks of /drinks; `totem` — Totems; `shield` — Shields; `bow` — Bows and crossbows; `crystal` — Crystals and anchors; `trident` — Tridents; `mace` — Maces; `wind-charge` — Wind charges; `fishing-rod` — Fishing rods; `battle-items` — Battle items; `chorus` — Chorus fruit; `elytra`; … | — | `allow` |
| **Other forbidden items**<br>For example NETHERITE_* or FIREWORK_ROCKET | Click — the lines one by one | `[]` | `forbidden` |
| **Only through the entrance**<br>Nobody walks in on foot | on or off | `true` | `closed` |
| **Roof of the fence**<br>A dome starts at the top of the walls and rises to the middle of the arena. A standing fence is rebuilt by itself a few seconds after the last click | a click picks from the list: `flat`; `dome` | `flat` | `roof` |
| **Height of the dome**<br>How many blocks the middle is above the walls. 0 — counted from the size of the arena | from 0 to 300 | `0` | `dome-height` |
| **Priority of the WorldGuard region**<br>Must be higher than that of the regions around, otherwise their rules win | from 0 to 1000 | `15` | `priority` |
| **Reward: money** | a number | `100` | `reward.money` |
| **Currency** | pick a currency from the list | `""` | `reward.currency` |
| **Prize: items** | open, then click items in your inventory; Shift + click — amount (and chance) | `[]` | `reward.items` |
| **Commands**<br>Run by the console, %player% is the player: ibcase givekey %player% common 1 | Click — the lines one by one | `[]` | `reward.commands` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Where it works**<br>No map — works nowhere | Click to choose the maps | `[]` | `maps` |
| **The same victim counts, times a day**<br>How many kills of one and the same player a day give money and count in the top. 0 — all of them | from 0 to 10000 | `10` | `same-victim-per-day` |
| **Count players of one IP**<br>Off — killing your own second account gives nothing | on or off | `false` | `count-same-ip` |
| **Commands forbidden in an arena**<br>They don't work even without a fight. For example sethome: also stops /cmi sethome | Click — the lines one by one | … | `blocked-commands` |
| **The sidebar in the arena** | on or off | `true` | `board.enabled` |
| **Whose sidebar** | a click picks from the list: `own` — The plugin's; `off` — None (TAB shows it) | `own` | `board.mode` |
| **The sidebar's title** | type in the chat | `&c&l⚔ {t:ar-b-title} ⚔` | `board.title` |
| **The sidebar's lines**<br>Which words can be used: [in the guide](GUIDE.md#arena-board) | Click — the lines one by one | … | `board.lines` |
| **The title in a duel** | type in the chat | `&b&l⚔ {t:ar-b-duel} ⚔` | `board.duel-title` |
| **The lines in a duel** | Click — the lines one by one | … | `board.duel-lines` |

<a id="duels"></a>
## Duels for a stake

File: `plugins/IBEconomy/pvp/duels.yml`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Where it works**<br>No map — works nowhere | Click to choose the maps | `[]` | `maps` |
| **Currency** | pick a currency from the list | `""` | `currency` |
| **The smallest stake**<br>For duels for money. 0 (no stake) can always be chosen | a number | `0` | `min-stake` |
| **The biggest stake** | a number | `100000` | `max-stake` |
| **The stake at first**<br>What the /duel window shows first | a number | `0` | `default-stake` |
| **The step of the buttons**<br>How much one click on "more" or "less" changes the stake | a number | `500` | `step` |
| **To the treasury, %** | from 0 to 100 | `5` | `tax-percent` |
| **Time to answer, seconds** | from 10 to 3600 | `60` | `accept-seconds` |
| **Countdown before the fight, seconds** | from 0 to 600 | `5` | `start-seconds` |
| **The longest fight, minutes**<br>Then it's a draw and the stakes go back. 0 — no limit, until one wins | from 0 to 1000 | `5` | `max-minutes` |
| **Nobody hits: a draw after, minutes**<br>So that two who don't fight don't hold the arena. The stakes go back. 0 — don't watch | from 0 to 1000 | `2` | `idle-minutes` |
| **Back from the arena after, seconds**<br>The winner has this time to pick up the loser's items, then goes back | from 0 to 600 | `10` | `return-seconds` |
| **Seconds to leave before the fight**<br>The "Exit" villager or /arena leave. The stakes go back to both. No exit after the first hit | from 0 to 600 | `5` | `leave-seconds` |
| **No duel arena — fight in a common one**<br>No duel arena is free — the fight goes on in a PvP arena | on or off | `true` | `on-common-arena` |
| **Strangers can't interfere**<br>In a PvP arena the two duelists hurt only each other. The others can't hurt them, and they can't hurt the others | on or off | `true` | `protect` |
| **Allow the same address**<br>Off — two accounts from one address cannot pass money to each other through a duel | on or off | `false` | `allow-same-ip` |
| **Duels with server kits**<br>Own things are put away and come back | on or off | `true` | `modes.kit` |
| **Duels for money**<br>Own gear, both keep the inventory | on or off | `true` | `modes.money` |
| **Duels for everything**<br>The loser drops the whole inventory | on or off | `true` | `modes.all` |
| **Reward for a win with kits**<br>Paid by the server, 0 — none | a number | `0` | `kit-reward` |
| **Rewards a day, at most** | from 0 to 10000 | `10` | `kit-reward-per-day` |
| **Commands allowed with a kit** | Click — the lines one by one | `[duel, duels, arena, arenas, msg, m, tell, w, r, reply]` | `kit-commands` |

**Duel kits** (`plugins/IBEconomy/pvp/duel-kits.yml`): Put the things on and into their places: armour, the second hand, potions, food. The same will be handed out in a duel, your own things stay with you. [GUIDE](GUIDE.md#duel-kits)

**Amounts and items by mouse.** Open the kit's card and click "What is in the kit" (the book). The window shows the kit by slots: armour and the second hand on top, the hotbar at the bottom.

- Click an item: one more. Right click: one less. With Shift: by 16. At 0 the item is gone from the kit.
- Up to 99 of an item fit into one slot, potions too. Armour and weapons are always one by one.
- Click a thing in your own inventory below: a copy is added to the kit, yours stays with you.

<a id="combat"></a>
## Combat mode

File: `plugins/IBEconomy/pvp/combat.yml`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Where it works**<br>No map — works nowhere | Click to choose the maps | `[]` | `maps` |
| **A fight lasts, seconds** | from 1 to 600 | `15` | `seconds` |
| **No commands in a fight** | on or off | `true` | `block-commands` |
| **Commands still allowed** | Click — the lines one by one | … | `allowed-commands` |
| **No flying in a fight** | on or off | `true` | `no-flight` |
| **No elytra in a fight** | on or off | `false` | `no-elytra` |
| **Time above the hotbar** | on or off | `true` | `action-bar` |
| **The rival's health after a hit** | on or off | `true` | `health-bar` |
| **How long to show it, seconds** | from 1 to 30 | `2` | `hit-seconds` |
| **The rival's health as a bar at the top** | on or off | `false` | `top-bar` |
| **Leaving the game is death** | on or off | `true` | `quit-is-death` |
| **A player's kill always drops items**<br>Even when the world keeps the inventory (keepInventory). Arenas and duels are not affected: they have their own rules | on or off | `false` | `always-drop` |
| **Own kill messages** | on or off | `true` | `kill-messages` |
| **Kill messages**<br>%killer%, %victim%, %weapon%, %health% | Click — the lines one by one | `[{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | `messages` |
| **Newcomer protection, minutes** | from 0 to 100000 | `30` | `newbie-minutes` |
| **Pause of the enchanted apple, seconds** | from 0 to 3600 | `20` | `cooldowns.enchanted-apple` |
| **Pause of the golden apple, seconds** | from 0 to 3600 | `0` | `cooldowns.golden-apple` |
| **The pause is only in a fight and in arenas** | on or off | `true` | `cooldowns.only-in-combat` |
| **The pause works in a fight with a boss too** | on or off | `false` | `cooldowns.at-boss` |
| **A recipe of the enchanted apple**<br>An apple and 8 gold blocks around | on or off | `false` | `enchanted-apple-recipe` |
| **Players turn PvP off: /pvpmode**<br>Needs the permission ibeconomy.pvp.toggle too | on or off | `false` | `toggle.enabled` |
| **Switch again after, minutes** | from 0 to 100000 | `30` | `toggle.cooldown-minutes` |

<a id="powerblocks"></a>
## Upgraded blocks

File: `plugins/IBEconomy/game/power-blocks.yml` → `blocks`

A list: click an entry to open its card, "Add" makes a new one.

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:pb-super-furnace}` | `name` |
| **The block** | click an item in your inventory below | `FURNACE` | `item` |
| **Times faster** | from 1 to 100 | `3` | `speed` |
| **Times more items** | from 1 to 16 | `2` | `luck` |
| **Fuel lasts times longer** | from 1 to 100 | `3` | `fuel` |
| **Radius, chunks** | from 0 to 8 | `4` | `radius` |
| **Works after a click, hours** | from 1 to 100000 | `24` | `hours` |
| **Chunk loaders per player** | from 0 to 1000 | `2` | `loaders.per-player` |
| **Chunk loaders on the server** | from 0 to 10000 | `20` | `loaders.per-server` |
| **What luck doesn't multiply** | Click — the lines one by one | `[WET_SPONGE]` | `no-luck` |

[GUIDE](GUIDE.md#power-blocks)

<a id="battle"></a>
## Battle items

File: `plugins/IBEconomy/pvp/battle-items.yml` → `items`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `disorientation`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:bi-disorientation}` | `name` |
| **Works** | on or off | `true` | `enabled` |
| **The item in the hand** | click an item in your inventory below | `ENDER_EYE` | `item` |
| **Glows** | on or off | `true` | `glow` |
| **Next use in, seconds** | from 0 to 100000 | `45` | `cooldown-seconds` |
| **Radius, blocks** | from 1 to 50 | `10` | `radius` |
| **Effects** | open: pick effects, levels and seconds | `[blindness;1;5, nausea;1;8, weakness;1;5]` | `effects` |
| **Burn for, seconds** | from 1 to 60 | — | `fire-seconds` |
| **Frozen for, seconds** | from 1 to 30 | — | `freeze-seconds` |
| **Damage** | from -20 to 100 | — | `stats.attack_damage` |
| **Health, 2 = a heart** | from -19 to 200 | — | `stats.max_health` |
| **Armour** | from -30 to 30 | — | `stats.armor` |
| **Armour toughness** | from -20 to 20 | — | `stats.armor_toughness` |
| **Speed, %** | from -90 to 300 | — | `stats.movement_speed` |
| **Attack speed, %** | from -90 to 300 | — | `stats.attack_speed` |
| **Can be crafted** | on or off | `true` | `recipe.enabled` |
| **How many come out** | from 1 to 64 | `1` | `recipe.amount` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Where it works**<br>No map — works nowhere | Click to choose the maps | `[]` | `maps` |
| **Where fights are forbidden**<br>On — works at a spawn with pvp: deny too. It always works in players' privates | on or off | `false` | `in-safe-zones` |
| **Sell only at the auction**<br>On — not in sign shops and not through orders. The buyer never takes them | on or off | `true` | `auction-only` |

<a id="trap"></a>
## Battle items → The trap

File: `plugins/IBEconomy/pvp/trap.yml`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **How many seconds it stands** | from 1 to 600 | `10` | `seconds` |
| **Next use in, seconds** | from 0 to 100000 | `30` | `cooldown-seconds` |
| **The cube's side, blocks**<br>5 — 3×3 inside, 7 — 5×5 inside | from 3 to 11 | `5` | `size` |
| **The cube's block** | click an item in your inventory below | `OBSIDIAN` | `block` |
| **The item in the hand** | click an item in your inventory below | `NETHERITE_SCRAP` | `item` |
| **Name** | type in the chat | `{t:tp-name}` | `name` |
| **Glows** | on or off | `true` | `glow` |
| **Can be crafted** | on or off | `true` | `recipe.enabled` |
| **How many come out** | from 1 to 64 | `1` | `recipe.amount` |

<a id="airdrop"></a>
## Airdrop

File: `plugins/IBEconomy/events/airdrop.yml` → `list`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `common`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:adn-common}` | `name` |
| **Works** | on or off | `true` | `enabled` |
| **The crate's block** | click an item in your inventory below | `CHEST` | `block` |
| **How often it comes up**<br>More than others — more often | from 0 to 10000 | `40` | `weight` |
| **Different items, at least** | from 1 to 27 | `5` | `min-items` |
| **Items inside, at most** | from 1 to 27 | `9` | `max-items` |
| **What is inside**<br>Items with a chance for each | open, then click items in your inventory; Shift + click — amount (and chance) | … | `items` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Where it works**<br>No map — works nowhere | Click to choose the maps | `[]` | `maps` |
| **By the schedule**<br>Off — only by "Start now" | on or off | `true` | `schedule` |
| **Once in, minutes** | from 1 to 100000 | `120` | `every-minutes` |
| **Plus a random part, minutes**<br>Every 90 and plus 30 — the next one comes in 90–120 minutes | from 0 to 100000 | `30` | `spread-minutes` |
| **Players on the map, at least** | from 1 to 1000 | `2` | `min-players` |
| **Days**<br>Nothing chosen — every day | open, a click switches each one: `MON` — Monday; `TUE` — Tuesday; `WED` — Wednesday; `THU` — Thursday; `FRI` — Friday; `SAT` — Saturday; `SUN` — Sunday | `[]` | `days` |
| **Starts at**<br>Server time: 18:00 | type in the chat | `00:00` | `from` |
| **Ends at**<br>Server time: 22:00 | type in the chat | `23:59` | `to` |
| **In which world (optional)**<br>None — the normal world, not the hub | Click to choose the maps | `[]` | `worlds` |
| **Not closer than, blocks**<br>From the spawn of the world | from 0 to 1000000 | `100` | `min-distance` |
| **Not further than, blocks** | from 1 to 1000000 | `1500` | `max-distance` |
| **Opens after, seconds**<br>Until then it cannot be opened, the countdown is above it | from 0 to 100000 | `300` | `open-after-seconds` |
| **Stays for, minutes** | from 1 to 10000 | `10` | `stay-minutes` |
| **Tell the coordinates** | on or off | `true` | `tell-place` |
| **A beam above it** | on or off | `true` | `beam` |
| **Compass at the top of the screen**<br>An arrow and the distance to the place for the players of the map | on or off | `false` | `compass` |
| **The bar's colour** | a click picks from the list: `PINK`; `BLUE`; `RED`; `GREEN`; `YELLOW`; `PURPLE`; `WHITE` | `YELLOW` | `bar-color` |
| **Teleport button for admins**<br>Admins see a "Teleport" button in the chat; players do not see it | on or off | `true` | `admin-teleport` |
| **Players call it for money**<br>The button is in /mapevents: a player pays, and an airdrop falls on his map | on or off | `false` | `call.enabled` |
| **The price of a call** | a number | `100` | `call.price` |
| **The currency of a call** | pick a currency from the list | `rubies` | `call.currency` |
| **A pause between calls, minutes** | a number | `60` | `call.cooldown-minutes` |

<a id="trader"></a>
## Secret trader → Settings

File: `plugins/IBEconomy/events/secret-trader.yml`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Where it works**<br>No map — works nowhere | Click to choose the maps | `[]` | `maps` |
| **By the schedule**<br>Off — only by "Start now" | on or off | `true` | `schedule` |
| **Once in, minutes** | from 1 to 100000 | `180` | `every-minutes` |
| **Plus a random part, minutes**<br>Every 90 and plus 30 — the next one comes in 90–120 minutes | from 0 to 100000 | `60` | `spread-minutes` |
| **Players on the map, at least** | from 1 to 1000 | `1` | `min-players` |
| **Days**<br>Nothing chosen — every day | open, a click switches each one: `MON` — Monday; `TUE` — Tuesday; `WED` — Wednesday; `THU` — Thursday; `FRI` — Friday; `SAT` — Saturday; `SUN` — Sunday | `[]` | `days` |
| **Starts at**<br>Server time: 18:00 | type in the chat | `00:00` | `from` |
| **Ends at**<br>Server time: 22:00 | type in the chat | `23:59` | `to` |
| **In which world (optional)**<br>None — the normal world, not the hub | Click to choose the maps | `[]` | `worlds` |
| **Name above the head** | type in the chat | `{t:sc-name}` | `name` |
| **Where** | a click picks from the list: `random` — At a random place; `spots` — At the marked places | `random` | `place` |
| **Marked places** | Click — places on the map | `[]` | `spots` |
| **Not closer than, blocks**<br>From the spawn of the world | from 0 to 1000000 | `50` | `min-distance` |
| **Not further than, blocks** | from 1 to 1000000 | `800` | `max-distance` |
| **What the chat says** | a click picks from the list: `exact` — Exact coordinates; `area` — Roughly where; `none` — Look for him | `area` | `hint` |
| **Compass at the top of the screen**<br>An arrow and the distance to the place for the players of the map | on or off | `false` | `compass` |
| **The bar's colour** | a click picks from the list: `PINK`; `BLUE`; `RED`; `GREEN`; `YELLOW`; `PURPLE`; `WHITE` | `PURPLE` | `bar-color` |
| **Teleport button for admins**<br>Admins see a "Teleport" button in the chat; players do not see it | on or off | `true` | `admin-teleport` |
| **Stays for, minutes** | from 1 to 10000 | `15` | `stay-minutes` |
| **Goods with him**<br>He takes this many random goods from the list each time | from 1 to 21 | `5` | `goods-count` |
| **Clothes** | a click picks from the list: `CARTOGRAPHER`; `CLERIC`; `LIBRARIAN`; `WEAPONSMITH`; `ARMORER` — Armourer; `BUTCHER`; `FARMER`; `FISHERMAN`; `FLETCHER`; `LEATHERWORKER`; `MASON`; `SHEPHERD`; `TOOLSMITH`; `NITWIT` | `CARTOGRAPHER` | `profession` |

<a id="trader-goods"></a>
## Secret trader → Goods

File: `plugins/IBEconomy/events/secret-trader.yml` → `goods`

A list: click an entry to open its card, "Add" makes a new one.

For the entry from the file, for example `totem`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Item** | click an item in your inventory below | `TOTEM_OF_UNDYING` | `item` |
| **Price** | a number | `15000` | `price` |
| **Currency** | pick a currency from the list | `""` | `currency` |
| **How many he has** | from 1 to 10000 | `3` | `stock` |
| **For one player, 0 — no limit** | from 0 to 10000 | `1` | `per-player` |
| **How often it comes up**<br>More than others — more often | from 0 to 10000 | `10` | `weight` |
| **Works** | on or off | `true` | `enabled` |

<a id="contest"></a>
## Contests → Contests and the schedule

File: `plugins/IBEconomy/events/contests.yml` → `list`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `fishing`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:ctn-fishing}` | `name` |
| **What is counted** | a click picks from the list: `fish`; `ore`; `wood`; `mobs`; `harvest` — Ripe crops | `fish` | `type` |
| **Minutes** | from 1 to 10000 | `10` | `minutes` |
| **Works** | on or off | `true` | `enabled` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Where it works**<br>No map — works nowhere | Click to choose the maps | `[]` | `maps` |
| **By the schedule**<br>Off — only by "Start now" | on or off | `true` | `schedule` |
| **Once in, minutes** | from 1 to 100000 | `90` | `every-minutes` |
| **Plus a random part, minutes**<br>Every 90 and plus 30 — the next one comes in 90–120 minutes | from 0 to 100000 | `20` | `spread-minutes` |
| **Players on the map, at least** | from 1 to 1000 | `2` | `min-players` |
| **Days**<br>Nothing chosen — every day | open, a click switches each one: `MON` — Monday; `TUE` — Tuesday; `WED` — Wednesday; `THU` — Thursday; `FRI` — Friday; `SAT` — Saturday; `SUN` — Sunday | `[]` | `days` |
| **Starts at**<br>Server time: 18:00 | type in the chat | `00:00` | `from` |
| **Ends at**<br>Server time: 22:00 | type in the chat | `23:59` | `to` |
| **In which world (optional)**<br>None — in all worlds of the map | Click to choose the maps | `[]` | `worlds` |
| **A bar at the top**<br>Health or the score at the top of the screen | on or off | `false` | `boss-bar` |
| **The bar's colour** | a click picks from the list: `PINK`; `BLUE`; `RED`; `GREEN`; `YELLOW`; `PURPLE`; `WHITE` | `YELLOW` | `bar-color` |
| **Points for a prize, at least**<br>Whoever has fewer points gets no prize even in first place | from 1 to 100000 | `1` | `min-score` |

<a id="boss"></a>
## Boss → Bosses and the schedule

File: `plugins/IBEconomy/events/boss.yml` → `list`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `wither-king`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:bon-wither-king}` | `name` |
| **Colour of the name**<br>Nothing chosen — as in the name itself | a click picks from the list | — | `color` |
| **Icon** | click an item in your inventory below | `WITHER_SKELETON_SKULL` | `icon` |
| **Works** | on or off | `true` | `enabled` |
| **Tier**<br>Seen in the name and the bar's colour. The strength is set separately | a click picks from the list: `common` — Common; `rare` — Rare; `epic` — Epic; `legendary` — Legendary; `mythic` — Mythic | `mythic` | `tier` |
| **Chance to come out**<br>Every time a random boss comes out. Twice the number — twice as often, 0 — only with the "Start now" button | from 0 to 1000 | `10` | `chance` |
| **Which mob** | a click picks from the list: `ZOMBIE`; `HUSK`; `SKELETON`; `STRAY`; `WITHER_SKELETON` — Wither skeleton; `PIGLIN_BRUTE` — Piglin brute; `VINDICATOR`; `IRON_GOLEM` — Iron golem; `RAVAGER`; `BLAZE`; `SPIDER`; `ZOGLIN`; `WARDEN` | `WITHER_SKELETON` | `mob` |
| **Health** | from 1 to 1000000 | `2000` | `health` |
| **Damage of a hit** | from 0 to 1000 | `40` | `damage` |
| **Speed, a zombie's is 0.23** | from 0.05 to 1 | `0.28` | `speed` |
| **Size, 1 — normal** | from 0.3 to 8 | `2` | `size` |
| **Glows** | on or off | `true` | `glow` |
| **Minutes** | from 1 to 10000 | `12` | `minutes` |
| **Money for everyone, by damage**<br>The common pool. Half of the damage — half of the money. Prizes for places are given on top | a number | `40000` | `money` |
| **Currency** | pick a currency from the list | `""` | `currency` |
| **Abilities** | open, a click switches each one: `lightning` — Lightning; `shockwave` — Throws back; `pull` — Pulls; `fire` — Sets on fire; `poison` — Poison; `minions` — Calls helpers; `rage` — Rage at the end; `leap` — Jumps and hits the ground; `dash` — Dashes at a player; `freeze` — Freezes, 3 s; `blind` — Blinds, 4 s; `heal` — Heals itself by 5%; `shield` — Shield, 4 s; `fireballs` — Fireballs; `blink` — Appears behind the back | `[lightning, shockwave, fireballs, blink, shield, heal, minions, rage]` | `abilities` |
| **An ability once in, seconds**<br>The smaller the number, the more often he does a trick | from 3 to 600 | `8` | `ability-seconds` |
| **Helpers: which mob** | a click picks from the list: `ZOMBIE`; `HUSK`; `SKELETON`; `STRAY`; `WITHER_SKELETON` — Wither skeleton; `PIGLIN_BRUTE` — Piglin brute; `VINDICATOR`; `IRON_GOLEM` — Iron golem; `RAVAGER`; `BLAZE`; `SPIDER`; `ZOGLIN`; `WARDEN` | `SKELETON` | `minions.mob` |
| **Helpers: how many** | from 0 to 20 | `3` | `minions.count` |
| **What is in the hand**<br>Looks only, the damage doesn't change | a click picks from the list: `AIR`, `IRON_SWORD`, `IRON_AXE`, `MACE`… | `AIR` | `weapon` |
| **Prizes for three places**<br>[GUIDE](GUIDE.md#boss-prizes) | open | — | `prizes` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Which arenas**<br>The boss comes out only in PvP arenas, whatever map they are on. None marked — nowhere | Click to choose the maps | `[all]` | `arenas` |
| **In several arenas** | a click picks from the list: `all` — In all at once; `random` — In one, by chance | `all` | `start-on` |
| **By the schedule**<br>Off — only by "Start now" | on or off | `true` | `schedule` |
| **Once in, minutes** | from 1 to 100000 | `240` | `every-minutes` |
| **Plus a random part, minutes**<br>Every 90 and plus 30 — the next one comes in 90–120 minutes | from 0 to 100000 | `60` | `spread-minutes` |
| **Players online, at least**<br>0 — even on an empty server | from 0 to 1000 | `0` | `min-players` |
| **Days**<br>Nothing chosen — every day | open, a click switches each one: `MON` — Monday; `TUE` — Tuesday; `WED` — Wednesday; `THU` — Thursday; `FRI` — Friday; `SAT` — Saturday; `SUN` — Sunday | `[]` | `days` |
| **Starts at**<br>Server time: 18:00 | type in the chat | `00:00` | `from` |
| **Ends at**<br>Server time: 22:00 | type in the chat | `23:59` | `to` |
| **Players don't hit each other meanwhile** | on or off | `false` | `no-pvp` |
| **A bar at the top**<br>Health or the score at the top of the screen | on or off | `true` | `boss-bar` |
| **The bar's colour** | a click picks from the list: `PINK`; `BLUE`; `RED`; `GREEN`; `YELLOW`; `PURPLE`; `WHITE` | `PURPLE` | `bar-color` |
| **Damage for a prize, at least, %**<br>Whoever dealt less gets neither a share nor a prize | from 0 to 100 | `1` | `min-damage-percent` |

<a id="contest-prizes"></a>
## Contests / Boss → Prizes for three places

File: `plugins/IBEconomy/events/contests.yml` → `prizes`

For the boss — the same buttons, the file is `plugins/IBEconomy/events/boss.yml` → `list.<id>.prizes`. [How it works, examples](GUIDE.md#boss-prizes), [words for commands](GUIDE.md#command-words).

For the entry from the file, for example `1`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Reward: money** | a number | `5000` | `money` |
| **Currency** | pick a currency from the list | `""` | `currency` |
| **Prize: items** | open, then click items in your inventory; Shift + click — amount (and chance) | `[]` | `items` |
| **Commands**<br>Run by the console, %player% is the player: ibcase givekey %player% common 1 | Click — the lines one by one | `[]` | `commands` |
| **What to call the prize**<br>When the prize is a command: {key:rare} — "Rare key" | type in the chat | — | `text` |

<a id="deathchest"></a>
## Death chest

File: `plugins/IBEconomy/events/death-chest.yml` → `list`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `death`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:dcn-death}` | `name` |
| **Works** | on or off | `true` | `enabled` |
| **The crate's block** | click an item in your inventory below | `CHEST` | `block` |
| **How often it comes up**<br>More than others — more often | from 0 to 10000 | `10` | `weight` |
| **Different items, at least** | from 1 to 27 | `6` | `min-items` |
| **Items inside, at most** | from 1 to 27 | `10` | `max-items` |
| **What is inside**<br>Items with a chance for each | open, then click items in your inventory; Shift + click — amount (and chance) | … | `items` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Which arenas**<br>The chest appears only in PvP arenas. None marked — nowhere | Click to choose the maps | `[all]` | `arenas` |
| **In several arenas** | a click picks from the list: `all` — In all at once; `random` — In one, by chance | `random` | `start-on` |
| **By the schedule**<br>Off — only by "Start now" | on or off | `true` | `schedule` |
| **Once in, minutes** | from 1 to 100000 | `180` | `every-minutes` |
| **Plus a random part, minutes**<br>Every 90 and plus 30 — the next one comes in 90–120 minutes | from 0 to 100000 | `30` | `spread-minutes` |
| **Players online, at least**<br>0 — even on an empty server | from 0 to 1000 | `2` | `min-players` |
| **Days**<br>Nothing chosen — every day | open, a click switches each one: `MON` — Monday; `TUE` — Tuesday; `WED` — Wednesday; `THU` — Thursday; `FRI` — Friday; `SAT` — Saturday; `SUN` — Sunday | `[]` | `days` |
| **Starts at**<br>Server time: 18:00 | type in the chat | `00:00` | `from` |
| **Ends at**<br>Server time: 22:00 | type in the chat | `23:59` | `to` |
| **Opens after, seconds**<br>Until then it cannot be opened, the countdown is above it | from 0 to 100000 | `120` | `open-after-seconds` |
| **Stays for, minutes** | from 1 to 10000 | `5` | `stay-minutes` |
| **A beam above it** | on or off | `true` | `beam` |

<a id="courier"></a>
## Courier

File: `plugins/IBEconomy/events/courier.yml`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Where it works**<br>No map — works nowhere | Click to choose the maps | `[]` | `maps` |
| **In which world (optional)**<br>Where the receiver appears. None — the plugin chooses by itself | Click to choose the maps | `[]` | `worlds` |
| **Currency** | pick a currency from the list | `""` | `currency` |
| **Pay for any parcel** | a number | `100` | `pay.base` |
| **Plus for every 100 blocks** | a number | `200` | `pay.per-100-blocks` |
| **Not more than, 0 — no limit** | a number | `5000` | `pay.max` |
| **Not closer than, blocks**<br>From the player who took the parcel | from 1 to 1000000 | `150` | `min-distance` |
| **Not further than, blocks** | from 1 to 1000000 | `600` | `max-distance` |
| **Time for any parcel, seconds** | from 0 to 100000 | `60` | `time.base-seconds` |
| **Plus seconds for every 100 blocks** | from 0 to 100000 | `30` | `time.seconds-per-100-blocks` |
| **Parcels a day, 0 — no limit** | from 0 to 100000 | `5` | `per-day` |
| **A teleport loses it** | on or off | `true` | `lose-on-teleport` |
| **A death loses it** | on or off | `true` | `lose-on-death` |
| **Compass at the top of the screen**<br>An arrow and the distance to the place for the players of the map | on or off | `true` | `compass` |
| **The bar's colour** | a click picks from the list: `PINK`; `BLUE`; `RED`; `GREEN`; `YELLOW`; `PURPLE`; `WHITE` | `GREEN` | `bar-color` |
| **Teleport button for admins**<br>Admins see a "Teleport" button in the chat; players do not see it | on or off | `true` | `admin-teleport` |

<a id="pass"></a>
## Season pass

File: `plugins/IBEconomy/game/pass.yml` → `pass.levels`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `1`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **For everyone: money** | a number | `200` | `free.money` |
| **For everyone: currency** | pick a currency from the list | — | `free.currency` |
| **For everyone: items** | open, then click items in your inventory; Shift + click — amount (and chance) | — | `free.items` |
| **For everyone: commands** | Click — the lines one by one | — | `free.commands` |
| **For everyone: what to write in the menu** | type in the chat | — | `free.text` |
| **Premium: money** | a number | `10` | `premium.money` |
| **Premium: currency** | pick a currency from the list | `rubies` | `premium.currency` |
| **Premium: items** | open, then click items in your inventory; Shift + click — amount (and chance) | — | `premium.items` |
| **Premium: commands** | Click — the lines one by one | — | `premium.commands` |
| **Premium: what to write in the menu** | type in the chat | — | `premium.text` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **One pass or per map** | a click picks from the list: `per-map` — every map has its own; `server` — one for the server | `per-map` | `mode` |
| **Maps**<br>Groups from world-groups or worlds. Empty — on every map | Click to choose the maps | `[]` | `maps` |
| **Not on these maps** | Click to choose the maps | `[hub]` | `disabled-maps` |
| **A new season** | a click picks from the list: `monthly` — every month; `weekly` — every week; `never` | `monthly` | `reset` |
| **XP for a level** | from 1 to 1000000 | `100` | `xp-per-level` |
| **Permission for premium**<br>Who has it gets the premium prizes: group.vip | type in the chat | `group.vip` | `premium-permission` |
| **What premium is called** | type in the chat | `VIP` | `premium-name` |

<a id="events"></a>
## Economy events

File: `plugins/IBEconomy/economy/economy-events.yml` → `economy-events.list`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `double-weekend`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:ev-name-weekend}` | `name` |
| **Works** | on or off | `false` | `enabled` |
| **Days**<br>Nothing chosen — every day | open, a click switches each one: `MON` — Monday; `TUE` — Tuesday; `WED` — Wednesday; `THU` — Thursday; `FRI` — Friday; `SAT` — Saturday; `SUN` — Sunday | `[SAT, SUN]` | `days` |
| **Starts at**<br>Server time: 18:00 | type in the chat | `00:00` | `from` |
| **Ends at**<br>Server time: 22:00 | type in the chat | `23:59` | `to` |
| **Money for mobs and ore ×** | a number | `2` | `earnings-multiplier` |
| **Sell prices ×** | a number | — | `sell-multiplier` |
| **Pass XP for quests ×** | a number | `2` | `quest-xp-multiplier` |
| **Donation shop discount, %** | from 0 to 100 | — | `shop-discount` |
| **The casino takes less by, %** | from 0 to 100 | — | `casino-edge-minus` |
| **Maps**<br>Groups from world-groups or worlds. Empty — on every map | Click to choose the maps | `[]` | `maps` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Tell in the chat** | on or off | `true` | `announce` |

<a id="achievements"></a>
## Achievements

File: `plugins/IBEconomy/game/achievements.yml` → `achievements`

A list: click an entry to open its card, "Add" makes a new one.

For the entry from the file, for example `first-money`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:ach-first-money}` | `name` |
| **Icon** | click an item in your inventory below | `GOLD_NUGGET` | `icon` |
| **What to do** | a click picks from the list: `earn-money` — Earn money; `sell-items` — Sell items; `sell-money` — Earn by selling; `mine` — Mine ore; `kill` — Kill mobs; `quest` — Finish quests; `case-open` — Open a case; `auction-sell` — Sell on the auction; `auction-buy` — Buy on the auction; `daily-streak` — Days of /daily in a row; `collection` — Finish collections; `contract` — Take part in contracts; `arena-kill` — Kill players in a PvP arena; `duel-win` — Win duels; `airdrop` — Empty airdrops; `contest` — Take a prize place in contests; … | `earn-money` | `type` |
| **How many**<br>In the name {target} is this number | a number | `1000` | `target` |
| **Only this**<br>A block, mob or case: DIAMOND, ZOMBIE, common. Empty — anything counts | type in the chat | — | `filter` |
| **Title after the nick**<br>The player puts it on in the menu. Shown by %ibeco_title%. Empty — none | type in the chat | — | `title` |
| **Maps**<br>Groups from world-groups or worlds. Empty — on every map | Click to choose the maps | — | `maps` |
| **Reward: money** | a number | `100` | `reward.money` |
| **Currency** | pick a currency from the list | — | `reward.currency` |
| **Prize: items** | open, then click items in your inventory; Shift + click — amount (and chance) | — | `reward.items` |
| **Commands**<br>Run by the console, %player% is the player: ibcase givekey %player% common 1 | Click — the lines one by one | — | `reward.commands` |
| **What to call the prize**<br>When the prize is a command: {key:rare} — "Rare key" | type in the chat | — | `reward.text` |

<a id="stickers"></a>
## Stickers

File: `plugins/IBEconomy/game/stickers.yml` → `packs`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `heroes`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:stp-heroes}` | `name` |
| **Colour** | one of 16 colours or your own | `&b` | `color` |
| **Icon** | click an item in your inventory below | `SHIELD` | `icon` |
| **Price** | a number | `80` | `price` |
| **Currency** | pick a currency from the list | `rubies` | `currency` |
| **Works** | on or off | `true` | `enabled` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Not on these maps** | Click to choose the maps | `[]` | `disabled-maps` |
| **How it looks after the nick**<br>%sticker% — the sticker itself | type in the chat | ` %sticker%` | `format` |
| **Colour: common** | one of 16 colours or your own | `&7` | `rarities.common` |
| **Colour: uncommon** | one of 16 colours or your own | `&b` | `rarities.uncommon` |
| **Colour: rare** | one of 16 colours or your own | `&a` | `rarities.rare` |
| **Colour: epic** | one of 16 colours or your own | `&e` | `rarities.epic` |
| **Colour: legendary** | one of 16 colours or your own | `&6` | `rarities.legendary` |

<a id="sticker"></a>
## Stickers → a pack → own stickers

File: `plugins/IBEconomy/game/stickers.yml` → `packs.heroes.own`

A list: click an entry to open its card, "Add" makes a new one.

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | — | `name` |
| **Colour** | one of 16 colours or your own | — | `color` |
| **Works** | on or off | `true` | `enabled` |

<a id="boosters"></a>
## Boosters

File: `plugins/IBEconomy/game/boosters.yml` → `boosters.list`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `x1_5`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:booster-name-x1_5}` | `name` |
| **Icon** | click an item in your inventory below | `LIME_DYE` | `icon` |
| **Money ×** | from 1 to 100 | `1.5` | `multiplier` |
| **Minutes** | from 1 to 100000 | `30` | `minutes` |
| **Price** | a number | `5000` | `price` |
| **Currency** | pick a currency from the list | `""` | `currency` |
| **For the whole map** | on or off | `false` | `global` |
| **Permission**<br>Only those who have it see it. ! in front — only those who don't. Empty — everybody | type in the chat | — | `permission` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **What it increases** | open, a click switches each one: `earnings` — mobs and ore; `sell` — /sell; `jobs` | `[earnings, sell, jobs]` | `applies-to` |
| **The own and the common add up** | on or off | `true` | `stack` |
| **Money to the treasury** | on or off | `true` | `to-treasury` |

<a id="promo"></a>
## Promo codes

File: `plugins/IBEconomy/config.yml` → `promo-codes.codes`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Reward: money** | a number | — | `amount` |
| **Currency** | pick a currency from the list | — | `currency` |
| **Prize: items** | open, then click items in your inventory; Shift + click — amount (and chance) | — | `items` |
| **Commands**<br>Run by the console, %player% is the player: ibcase givekey %player% common 1 | Click — the lines one by one | — | `commands` |
| **Uses in total**<br>0 — without a limit | a number | — | `uses` |
| **For one player, 0 — no limit** | from 1 to 1000 | — | `per-player` |
| **Until which day**<br>For example 2027-01-31. Empty — forever | type in the chat | — | `expires` |
| **Permission**<br>Only those who have it see it. ! in front — only those who don't. Empty — everybody | type in the chat | — | `permission` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |

<a id="announce"></a>
## Paid announcements

File: `plugins/IBEconomy/shops/announce.yml`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Maps**<br>Groups from world-groups or worlds. Empty — on every map | Click to choose the maps | `[]` | `maps` |
| **Not on these maps** | Click to choose the maps | `[hub, lobby, spawn]` | `disabled-maps` |
| **Price** | a number | `1500` | `price` |
| **Currency** | pick a currency from the list | `""` | `currency` |
| **One player once in, min** | a number | `10` | `cooldown-minutes` |
| **Between any two, sec** | a number | `60` | `pause-seconds` |
| **Letters, at least** | a number | `5` | `min-length` |
| **Letters, at most** | a number | `120` | `max-length` |
| **Links allowed** | on or off | `false` | `links` |
| **Sound** | type in the chat | `BLOCK_NOTE_BLOCK_PLING` | `sound` |
| **How it looks**<br>%player% — who, %text% — the words | Click — the lines one by one | … | `format` |

<a id="smith"></a>
## Smith

File: `plugins/IBEconomy/shops/smith.yml`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Maps**<br>Groups from world-groups or worlds. Empty — on every map | Click to choose the maps | `[]` | `maps` |
| **Not on these maps** | Click to choose the maps | `[hub, lobby, spawn]` | `disabled-maps` |
| **Currency** | pick a currency from the list | `""` | `currency` |
| **Repair** | on or off | `true` | `repair.enabled` |
| **Repair prices**<br>Full repair by material: IRON, DIAMOND, ELYTRA | open: a value for each privilege | … | `repair.prices` |
| **Dearer per enchantment level, %** | a number | `5` | `repair.percent-per-enchant-level` |
| **Not cheaper than** | a number | `10` | `repair.min-price` |
| **Enchanting** | on or off | `true` | `enchant.enabled` |
| **Enchantment prices**<br>The price of level 1; level 2 — twice as much. 0 — not sold | open: a value for each privilege | … | `enchant.prices` |
| **Highest levels**<br>sharpness 7 — higher than in the game. Not written — as in Minecraft | open: a value for each privilege | `[]` | `enchant.max-level` |
| **Not sold** | Click — the lines one by one | `[binding_curse, vanishing_curse]` | `enchant.disabled` |

<a id="drinks"></a>
## Drinks → Drinks

File: `plugins/IBEconomy/shops/drinks.yml` → `sections.drinks.items`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `lemonade`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:dr-lemonade}` | `name` |
| **Colour** | one of 16 colours or your own | `&e` | `color` |
| **Icon** | click an item in your inventory below | `POTION` | `icon` |
| **Price** | a number | `150` | `price` |
| **Currency** | pick a currency from the list | — | `currency` |
| **Wait before the next, sec** | a number | `30` | `cooldown-seconds` |
| **Effects** | open: pick effects, levels and seconds | `[speed;1;480]` | `effects` |
| **Works** | on or off | `true` | `enabled` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Maps**<br>Groups from world-groups or worlds. Empty — on every map | Click to choose the maps | `[]` | `maps` |
| **Not on these maps** | Click to choose the maps | `[hub, lobby, spawn]` | `disabled-maps` |
| **This section works** | on or off | `true` | `sections.drinks.enabled` |

<a id="vapes"></a>
## Drinks → Vapes

File: `plugins/IBEconomy/shops/drinks.yml` → `sections.vapes.items`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `mint`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:dr-vape-mint}` | `name` |
| **Colour** | one of 16 colours or your own | `&b` | `color` |
| **Icon** | click an item in your inventory below | `BREEZE_ROD` | `icon` |
| **Price** | a number | `300` | `price` |
| **Puffs in one** | from 1 to 10000 | `20` | `puffs` |
| **Currency** | pick a currency from the list | — | `currency` |
| **Wait before the next, sec** | a number | `60` | `cooldown-seconds` |
| **Effects** | open: pick effects, levels and seconds | `[speed;1;300, slow_falling;1;30]` | `effects` |
| **Works** | on or off | `true` | `enabled` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Maps**<br>Groups from world-groups or worlds. Empty — on every map | Click to choose the maps | `[]` | `maps` |
| **Not on these maps** | Click to choose the maps | `[hub, lobby, spawn]` | `disabled-maps` |
| **Vapes are sold**<br>On — the Survival /shop gets the category "Vapes". Not for servers with children | on or off | `false` | `sections.vapes.enabled` |
| **In the /drinks menu too** | on or off | `false` | `sections.vapes.in-drinks` |

<a id="storage"></a>
## Personal storage

File: `plugins/IBEconomy/shops/storage.yml` → `pages`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Price** | a number | — | `price` |
| **Currency** | pick a currency from the list | — | `currency` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Maps**<br>Groups from world-groups or worlds. Empty — on every map | Click to choose the maps | `[]` | `maps` |
| **Not on these maps** | Click to choose the maps | `[hub, lobby, spawn, anarchy]` | `disabled-maps` |
| **Can't be put in**<br>SPAWNER, *SHULKER_BOX (* — any letters) | Click — the lines one by one | `[]` | `blocked` |
| **Gift pages for privileges** | open: a value for each privilege | … | `gift-pages` |
| **Emptied by a map wipe** | on or off | `false` | `clear-on-wipe` |

<a id="casino"></a>
## Casino

File: `plugins/IBEconomy/game/casino.yml` → `casino`

**The card of one entry**

For the entry from the file, for example `enabled`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Currency** | pick a currency from the list | — | `currency` |
| **Smallest bet** | a number | — | `min` |
| **Biggest bet** | a number | — | `max` |
| **Fee on money, %**<br>Goes to the treasury. 0 — none | from 0 to 100 | — | `fee-percent` |
| **The casino keeps, %** | from 0 to 100 | — | `house-edge` |
| **Games a day for a player**<br>0 — without a limit | a number | — | `daily-plays` |
| **Own open bets at once** | a number | — | `max-open` |
| **The bet waits, min** | a number | — | `expire-minutes` |
| **The challenge waits, sec** | a number | — | `expire-seconds` |
| **Round, sec** | a number | — | `duration-seconds` |
| **Wait for a second player, min** | a number | — | `wait-minutes` |
| **Players at most** | a number | — | `max-players` |
| **Time to choose, sec** | a number | — | `pick-seconds` |
| **Time to bet, sec** | a number | — | `betting-seconds` |
| **Between rounds, sec** | a number | — | `round-seconds` |
| **Speed of growth** | a number | — | `speed` |
| **Highest multiplier** | a number | — | `max-multiplier` |
| **Red pays ×** | a number | — | `payout-red` |
| **Black pays ×** | a number | — | `payout-black` |
| **Green pays ×** | a number | — | `payout-green` |
| **Mines at first** | from 1 to 24 | — | `default-mines` |
| **Tell everyone about bets from** | a number | — | `broadcast-bet` |
| **Bet buttons** | Click — the lines one by one | — | `quick-bets` |
| **Play by the command too** | on or off | — | `play-by-command` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Loss limit a day**<br>0 — without a limit | a number | `0` | `daily-loss-limit` |
| **Tell everyone about wins from** | a number | `10000` | `broadcast-win` |
| **Alts don't play against each other** | on or off | `true` | `block-alts` |
| **Rubies can be bet** | on or off | `false` | `allow-extra-currencies` |
| **Not on these maps** | Click to choose the maps | `[hub]` | `disabled-maps` |

<a id="slots"></a>
## Casino → Slots: symbols

File: `plugins/IBEconomy/game/casino.yml` → `casino.slots.symbols`

A list: click an entry to open its card, "Add" makes a new one.

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Item** | click an item in your inventory below | — | `item` |
| **How often (weight)**<br>More than others — comes up more often | a number | — | `weight` |
| **Three alike: bet ×** | a number | — | `pay3` |
| **Two alike: bet ×** | a number | — | `pay2` |

<a id="clan-common"></a>
## Clans → Main settings

File: `plugins/IBEconomy/clans/clans.yml`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Price of a clan** | a number | `10000` | `create.price` |
| **Name: letters, at least** | from 1 to 32 | `3` | `create.name-min` |
| **Name: letters, at most** | from 1 to 32 | `16` | `create.name-max` |
| **Tag: letters, at least** | from 1 to 16 | `2` | `create.tag-min` |
| **Tag: letters, at most** | from 1 to 16 | `5` | `create.tag-max` |
| **Forbidden words** | Click — the lines one by one | … | `create.banned-words` |
| **Tell in the chat** | on or off | `true` | `create.announce` |
| **Not on these maps** | Click to choose the maps | `[hub]` | `disabled-maps` |
| **After leaving wait, h** | a number | `24` | `rejoin-hours` |
| **A novice for, days** | a number | `3` | `novice-days` |
| **The invitation lives, h** | a number | `48` | `invite-hours` |
| **Members don't hurt each other** | on or off | `true` | `friendly-fire.protect` |
| **The leader may switch it** | on or off | `true` | `friendly-fire.allow-toggle` |
| **Clan chat** | on or off | `true` | `chat.enabled` |
| **How the clan chat looks** | type in the chat | `&8[%tag%&8] &7%role% &f%player%&8: &a%message%` | `chat.format` |
| **Clan home** | on or off | `true` | `home.enabled` |
| **Stand still, sec** | a number | `5` | `home.warmup-seconds` |
| **Wait before the next, sec** | a number | `60` | `home.cooldown-seconds` |
| **Another leader after, days away** | a number | `30` | `inactive.leader-days` |
| **Disband after, days away**<br>0 — never | a number | `0` | `inactive.disband-days` |
| **Allies at most** | a number | `3` | `alliances.max` |

<a id="clan-money"></a>
## Clans → Money and wipes

File: `plugins/IBEconomy/clans/clans.yml`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Clan treasury** | on or off | `true` | `bank.enabled` |
| **Fees** | on or off | `true` | `bank.fee.enabled` |
| **A fee once in, days** | a number | `7` | `bank.fee.every-days` |
| **The biggest fee** | a number | `100000` | `bank.fee.max` |
| **A percent of earnings** | on or off | `true` | `bank.percent.enabled` |
| **The biggest percent** | from 0 to 100 | `10` | `bank.percent.max` |
| **Clan store** | on or off | `true` | `vault.enabled` |
| **Can't be put in**<br>SPAWNER, *SHULKER_BOX (* — any letters) | Click — the lines one by one | `[]` | `vault.blocked` |
| **Salaries once in, days** | a number | `7` | `salaries.every-days` |
| **The biggest salary** | a number | `50000` | `salaries.max` |
| **Clan rubies** | on or off | `true` | `rubies.enabled` |
| **Rename the clan, rubies** | a number | `100` | `rubies.rename-price` |
| **Own icon, rubies** | a number | `50` | `rubies.icon-price` |
| **Second home, rubies** | a number | `150` | `rubies.second-home-price` |
| **Wipe: keep the treasury, %** | from 0 to 100 | `0` | `wipe.keep-bank-percent` |
| **Wipe: empty the store** | on or off | `true` | `wipe.clear-vault` |
| **Wipe: remove homes** | on or off | `true` | `wipe.clear-homes` |

<a id="clan-roles"></a>
## Clans → Roles

File: `plugins/IBEconomy/clans/clans.yml` → `roles`

For the entry from the file, for example `deputy`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **What is allowed** | open, a click switches each one: `vault` — the store; `invite`; `kick` — kick out; `withdraw` — take from the treasury; `sethome` — set the home; `settings`; `roles` — give roles; `upgrade` — buy levels | … | `perms` |
| **From the treasury a day** | a number | `50000` | `withdraw-per-day` |

<a id="clan-levels"></a>
## Clans → Levels

File: `plugins/IBEconomy/clans/clans.yml` → `levels`

A list: click an entry to open its card, "Add" makes a new one.

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Experience needed** | a number | — | `xp` |
| **Members** | a number | — | `members` |
| **Store cells** | from 0 to 54 | — | `vault` |
| **The treasury holds** | a number | — | `bank` |
| **Homes** | a number | — | `homes` |

<a id="clan-xp"></a>
## Clans → Experience

File: `plugins/IBEconomy/clans/clans.yml` → `xp.sources`

**The card of one entry**

For the entry from the file, for example `sell-money`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **For every** | a number | `1000` | `each` |
| **Gives clan experience** | a number | `1` | `xp` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **From one player a day, at most** | a number | `100` | `daily-limit-per-player` |
| **Count players of one IP**<br>Off — killing your own second account gives nothing | on or off | `false` | `count-same-ip` |

<a id="clan-tasks"></a>
## Clans → Tasks

File: `plugins/IBEconomy/clans/clans.yml` → `tasks.list`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **What to do** | a click picks from the list: `sell-money` — Earn by selling; `kill` — Kill mobs; `mine` — Mine ore; `quest` — Finish quests; `online` — Minutes online; `player-kill` — Kill players; `auction-sell` — Sell on the auction; `daily` — Take the daily reward | — | `type` |
| **Amount** | a number | — | `amount` |
| **Reward: money** | a number | — | `money` |
| **Gives clan experience** | a number | — | `xp` |
| **Maps**<br>Groups from world-groups or worlds. Empty — on every map | Click to choose the maps | — | `maps` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Tasks a week** | a number | `3` | `per-week` |

<a id="clan-boosters"></a>
## Clans → Clan boosters

File: `plugins/IBEconomy/clans/clans.yml` → `boosters.list`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `small`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Icon** | click an item in your inventory below | `GLASS_BOTTLE` | `icon` |
| **Money ×** | from 1 to 100 | `1.25` | `multiplier` |
| **Minutes** | from 1 to 100000 | `60` | `minutes` |
| **Price** | a number | `20000` | `price` |
| **Currency** | pick a currency from the list | `""` | `currency` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Hours at most** | a number | `24` | `max-hours` |

<a id="clan-styles"></a>
## Clans → Tag styles

File: `plugins/IBEconomy/clans/clans.yml` → `tag-styles`

A list: click an entry to open its card, "Add" makes a new one.

For the entry from the file, for example `plain`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Name** | type in the chat | `{t:cl-style-plain}` | `name` |
| **How the tag looks**<br>%tag% — the tag itself | type in the chat | `&8[&f%tag%&8]` | `format` |
| **Price** | a number | `0` | `price` |

<a id="clan-base"></a>
## Clans → Base and shield

File: `plugins/IBEconomy/clans/clans.yml` → `base`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **The base block** | click an item in your inventory below | `LODESTONE` | `block` |
| **Raids on the maps** | Click to choose the maps | `[anarchy]` | `raid-maps` |
| **Strangers can't enter there** | on or off | `false` | `closed-on-raid-maps` |
| **PvP on the base** | on or off | `true` | `pvp-on-raid-maps` |
| **Debt is forgiven for, days** | a number | `7` | `grace-days` |
| **After destruction wait, h** | a number | `24` | `destroyed-hours` |
| **The blast reaches, blocks** | a number | `4.0` | `damage-radius` |
| **Damage when nobody is online ×** | from 0 to 1 | `0.5` | `offline-damage` |
| **A raid lasts, sec** | a number | `120` | `raid-seconds` |
| **Repair price** | a number | `10000` | `repair-price` |
| **How the shield works** | a click picks from the list: `parts` — in parts; `strict` — strictly | `parts` | `shield.mode` |
| **Price of an hour** | a number | `5000` | `shield.price-per-hour` |
| **Hours at most** | a number | `12` | `shield.max-hours` |
| **The supply returns in, h** | a number | `24` | `shield.refill-hours` |
| **Pause after the shield, h** | a number | `24` | `shield.cooldown-hours` |
| **The shortest pause, h** | a number | `3` | `shield.min-pause-hours` |
| **The shield closes the entrance** | on or off | `true` | `shield.closes-entry` |
| **Moving label, rubies** | a number | `150` | `animated-label-price` |

<a id="clan-base-levels"></a>
## Clans → Base levels

File: `plugins/IBEconomy/clans/clans.yml` → `base.levels`

A list: click an entry to open its card, "Add" makes a new one.

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Size, blocks across** | from 3 to 501 | — | `size` |
| **Strength** | a number | — | `hp` |
| **Price** | a number | — | `price` |
| **Upkeep a week** | a number | — | `upkeep` |

<a id="clan-wars"></a>
## Clans → Wars, points, fame

File: `plugins/IBEconomy/clans/clans.yml`

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Wars on the maps** | Click — the lines one by one | `[anarchy]` | `wars.maps` |
| **Smallest stake** | a number | `10000` | `wars.min-stake` |
| **Biggest stake** | a number | `1000000` | `wars.max-stake` |
| **To the treasury, %** | from 0 to 100 | `5` | `wars.tax-percent` |
| **Preparation, h** | a number | `24` | `wars.prepare-hours` |
| **The war lasts, h** | a number | `72` | `wars.fight-hours` |
| **Kills to win** | a number | `50` | `wars.points-to-win` |
| **The same victim counts once in, min** | a number | `10` | `wars.same-victim-minutes` |
| **A new war after, h** | a number | `72` | `wars.again-hours` |
| **Capture points on the maps** | Click — the lines one by one | `[anarchy]` | `points.maps` |
| **Capture takes, sec** | a number | `300` | `points.capture-seconds` |
| **Income an hour** | a number | `1000` | `points.income-per-hour` |
| **Points for one clan** | a number | `1` | `points.per-clan` |
| **Radius, blocks** | a number | `6` | `points.radius` |
| **Hall of fame** | on or off | `true` | `fame.enabled` |
| **Hall of fame prizes by place** | open: money for each place | `[50000, 25000, 10000]` | `fame.prizes` |

<a id="clan-kits"></a>
## Clans → Clan kits

File: `plugins/IBEconomy/clans/clans.yml` → `kit.levels`

A list: click an entry to open its card, "Add" makes a new one.

**The card of one entry**

For the entry from the file, for example `2`:

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Items** | open, then click items in your inventory; Shift + click — amount (and chance) | … | `items` |

**General settings**

| Button | How to change | At first | In the file |
|---|---|---|---|
| **Works** | on or off | `true` | `enabled` |
| **Once in, h** | a number | `24` | `every-hours` |
| **In the clan at least, h** | a number | `24` | `member-hours` |
| **Maps**<br>Groups from world-groups or worlds. Empty — on every map | Click to choose the maps | `[]` | `maps` |
