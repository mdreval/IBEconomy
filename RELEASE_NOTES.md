<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.4.6" alt="IB Economy"></p>

## IB Economy 1.4.6

**English**

Menu arguments, `[connect]` to other servers and join kits — the rest of DeluxeMenus and ItemJoin. Replace the jar and restart: the new `join-kits` section is added to `config.yml` by itself (`config-version` 20, its examples are off), your values stay as they are. Unedited stock menus update themselves.

**Menu arguments — one menu instead of ten**
- `args: [category]` in a menu file: the words after the menu command go inside the menu as `{category}` — in the title, names, lore, actions and requirements. `/shop ores`, `/shop food` — one file.
- Several arguments: `args: [target, amount]` → `/gift Steve 100`; the last one takes the rest of the line. Not enough words — a message with the right usage (`args-usage-message` for your own).
- Open with arguments from anywhere: `[open] shop ores` in another menu, `open:shop ores` on a hologram, NPC or `/ibmenu` button, `open: shop ores` on a menu item, `/ibmenus open shop <player|-> ores` from the console.
- Pages and `[back]` keep the arguments. DeluxeMenus files with `args` work as they are.

```yaml
# menus/shop.yml — /shop ore-buyer, /shop farmer, /shop fisher
command: shop
args: [category]
args-usage-message: "&c/shop <ore-buyer|farmer|fisher|hunter>"
title: "&a&lShop: {category}"
rows: 3
items:
  buyer:
    slot: 13
    material: CHEST
    name: "&eOpen: {category}"
    actions:
      any: ["[action] trader:{category}"]
```

**`[connect]` — to another server of the network**
- `[connect] lobby` in a menu (or the action `connect:lobby` on a hologram, NPC, menu item) sends the player to another server of a BungeeCord or Velocity network. Nothing to set up.

**Join kits — ordinary items the player keeps**
- New `join-kits` section: a starter kit, food, tools — items that stay with the player (unlike the menu items of 1.4.5). Given on join and on world change in the worlds you choose (`worlds`, `except-worlds`), by permission (`group.vip`).
- `repeat-hours: 0` — once forever, `24` — once a day; `per-map: true` — separately on every map. Items with names, lore, enchantments, models and a slot; a full inventory — the rest drops at the feet; plus actions (`[console] …`, `[givemoney] 500`, `[message] …`).
- `/ibkits list | give <player> <kit> | reset <player> <kit>` (permission `ibeconomy.kits.admin`). Two examples ready (off): a starter kit on every map and a daily VIP gift.

```yaml
join-kits:
  kits:
    starter:
      enabled: true
      worlds: ["*"]
      except-worlds: [hub]
      per-map: true          # on every map once
      repeat-hours: 0
      items:
        sword: {material: STONE_SWORD, name: "&7Starter sword"}
        food: {material: BREAD, amount: 16}
```

**Русский**

Аргументы меню, `[connect]` на другие серверы и наборы при входе — оставшаяся часть DeluxeMenus и ItemJoin. Замените jar и перезапустите: новый раздел `join-kits` допишется в `config.yml` сам (`config-version` 20, примеры выключены), ваши значения не меняются. Готовые меню, которые вы не правили, обновятся сами.

**Аргументы меню — одно меню вместо десяти**
- `args: [category]` в файле меню: слова после команды меню попадают внутрь как `{category}` — в название, кнопки, описание, действия и условия. `/shop ores`, `/shop food` — один файл.
- Несколько аргументов: `args: [target, amount]` → `/gift Steve 100`; последний берёт остаток строки. Слов не хватает — сообщение с правильной командой (`args-usage-message` — своё).
- Открыть с аргументами откуда угодно: `[open] shop ores` в другом меню, `open:shop ores` на голограмме, NPC или кнопке `/ibmenu`, `open: shop ores` у предмета-меню, `/ibmenus open shop <игрок|-> ores` из консоли.
- Страницы и `[back]` сохраняют аргументы. Файлы DeluxeMenus с `args` работают как есть.

```yaml
# menus/shop.yml — /shop ore-buyer, /shop farmer, /shop fisher
command: shop
args: [category]
args-usage-message: "&c/shop <ore-buyer|farmer|fisher|hunter>"
title: "&a&lМагазин: {category}"
rows: 3
items:
  buyer:
    slot: 13
    material: CHEST
    name: "&eОткрыть: {category}"
    actions:
      any: ["[action] trader:{category}"]
```

**`[connect]` — на другой сервер сети**
- `[connect] lobby` в меню (или действие `connect:lobby` на голограмме, NPC, предмете-меню) отправляет игрока на другой сервер сети BungeeCord или Velocity. Настраивать ничего не нужно.

**Наборы при входе — обычные предметы, которые остаются у игрока**
- Новый раздел `join-kits`: набор новичка, еда, инструменты — предметы, которые остаются у игрока (в отличие от предметов-меню 1.4.5). Выдаются при входе и переходе в другой мир в нужных мирах (`worlds`, `except-worlds`), по праву (`group.vip`).
- `repeat-hours: 0` — один раз навсегда, `24` — раз в сутки; `per-map: true` — отдельно на каждой карте. Предметы с названием, описанием, чарами, моделью и ячейкой; полный инвентарь — лишнее падает под ноги; плюс действия (`[console] …`, `[givemoney] 500`, `[message] …`).
- `/ibkits list | give <игрок> <набор> | reset <игрок> <набор>` (право `ibeconomy.kits.admin`). Два готовых примера (выключены): набор новичка на каждой карте и ежедневный подарок VIP.

```yaml
join-kits:
  kits:
    starter:
      enabled: true
      worlds: ["*"]
      except-worlds: [hub]
      per-map: true          # на каждой карте один раз
      repeat-hours: 0
      items:
        sword: {material: STONE_SWORD, name: "&7Меч новичка"}
        food: {material: BREAD, amount: 16}
```
