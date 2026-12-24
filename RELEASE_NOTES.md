<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png" alt="IB Economy"></p>

## IB Economy 1.5.5

**English**

### A new server with one world: try everything at once

Installed the plugin and only have `world`? Before, the Anarchy and Survival menus and shops answered "works only on these maps". Now they open, and the chat says what to do next.

- **The clock in slot 9 and `/ibm`** open the hub menu; **ANARCHY** and **SURVIVAL** in it open the menus of these maps, even if the maps don't exist yet.
- **`/shop`, `/buyer`, `/storage`, `/smith`, `/drinks`, `/ibkit`** work in your world. After the Anarchy menu `/shop` opens its shop, after the Survival menu — the Survival one.
- **Hints in the chat:** everyone sees that the map doesn't exist yet; the admin also sees which worlds to create, which file and line to put them in.
- **VIRUS and OLD** are example buttons, the chat says so and names the file.
- **Turns itself off** when a second normal world appears or your world is in `maps` of a map menu.

Set it up: create the worlds → `world-groups` in `config.yml` → the line `maps:` in `menus/survival.yml`, `menus/anarchy.yml`, `shops/server-shops.yml` → `/ibe reload`. Step by step: [the guide](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md).

### The menu item is no longer in the way

The same on every map:

- **Q hides it**, in hand or in the inventory. The slot is free, nothing falls to the ground. The menu still opens with `/ibm`, the item comes back on the next join.
- **It can be moved** anywhere in the player's own inventory and stays there on every map, after death and after rejoining; a second one is not given. A right click on it in the inventory opens the menu. Not into chests, crafting tables or item frames.
- **Slot 9 is taken?** It goes to any free slot; no free slots — it is not given.
- **A clock instead of a nether star**, changed by itself. An item with your own name stays.
- Locked as before: `movable: false` and `hide-on-drop: false` in `menu-items`.

### Note if your server is already running

- **One world and no maps set up:** these shops and menus open for players too. Don't want that — `menu.one-world-preview: false`.
- **Menus are normal chests now**, also where `menu.style` was `auto`. Want the dialog windows of 1.21.6+ back — `menu.style: auto` or the button in `/ibe editor`.
- **The hub menu instead of the economy menu:** on maps without a menu of their own the item in slot 9 and `/ibm` open the hub menu; the economy menu is a button in it and `/ibmenu`. An item you changed is not touched. The old `/ibm` — `menu.home-menu: ""`.

### Also

- **Blacksmith button in the Anarchy and Survival menus:** repairs and enchants for money, the same as `/smith`. Added to menus you edited too, your buttons stay. Delete the block `smith:` and it won't come back.
- **Items of other Minecraft versions are hidden** in jobs, shops, traders, menu shops, kits and cases. After you update Minecraft they appear by themselves.
- **Join greeting:** a long line with big sums no longer breaks the player's head.
- **Dupe watch:** no false alarm when a player takes many valuables out of `/storage` or the clan storage.
- **Hint for admins:** the buyer on a map where selling is off says which setting turns it on.

**How to update:** stop the server, replace the jar, start it. The settings update by themselves.

The plugin is ready to use, but this is not the final version. Suggestions are welcome in [Issues](https://github.com/mdreval/IBEconomy/issues) and in the Spigot comments. **Merry Christmas!**

---

**Русский**

### Новый сервер с одним миром: всё можно попробовать сразу

Поставили плагин, а мир один — `world`? Раньше меню и магазины Анархии и Выживания отвечали «работает только на этих картах». Теперь они открываются, а чат пишет, что делать дальше.

- **Часы в 9-й ячейке и `/ibm`** открывают меню хаба; **ANARCHY** и **SURVIVAL** в нём — меню этих карт, даже если самих карт ещё нет.
- **`/shop`, `/buyer`, `/storage`, `/smith`, `/drinks`, `/ibkit`** работают в вашем мире. После меню Анархии `/shop` открывает её магазин, после меню Выживания — магазин Выживания.
- **Подсказки в чате:** все видят, что карты пока нет; админ — ещё и какие миры создать, в какой файл и в какую строку их вписать.
- **VIRUS и OLD** — кнопки для примера, чат об этом скажет и назовёт файл.
- **Выключается само**, когда появится второй обычный мир или ваш мир вписан в `maps` меню карты.

Как настроить: создайте миры → `world-groups` в `config.yml` → строка `maps:` в `menus/survival.yml`, `menus/anarchy.yml`, `shops/server-shops.yml` → `/ibe reload`. По шагам: [гайд](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md).

### Предмет меню больше не мешает

Одинаково на всех картах:

- **Q его убирает**, в руке или в инвентаре. Ячейка свободна, на землю ничего не падает. Меню всё равно открывается командой `/ibm`, а предмет вернётся при следующем входе.
- **Его можно двигать** по своему инвентарю, и он остаётся там на любой карте, после смерти и после перезахода; второй не выдаётся. Правый клик по нему в инвентаре открывает меню. В сундук, верстак и рамку не положить.
- **9-я ячейка занята?** Ляжет в любую свободную; свободных нет — не выдаётся.
- **Часы вместо звезды**, меняются сами. Предмет с вашим названием остаётся.
- Закрепить, как раньше: `movable: false` и `hide-on-drop: false` в `menu-items`.

### Важно, если сервер уже работает

- **Мир один, карты не настроены:** эти магазины и меню откроются и у игроков. Не нужно — `menu.one-world-preview: false`.
- **Меню теперь обычные сундуки**, и там, где в `menu.style` стояло `auto`. Вернуть окна-диалоги 1.21.6+ — `menu.style: auto` или кнопка в `/ibe editor`.
- **Меню хаба вместо меню экономики:** на картах без своего меню предмет в 9-й ячейке и `/ibm` открывают меню хаба; меню экономики — кнопка в нём и `/ibmenu`. Предмет, который вы меняли сами, не трогается. Прежний `/ibm` — `menu.home-menu: ""`.

### Ещё

- **Кнопка кузнеца в меню Анархии и Выживания:** чинит и накладывает чары за деньги, то же, что `/smith`. Появится и в меню, которые вы правили, ваши кнопки останутся. Удалите блок `smith:` — она не вернётся.
- **Предметы других версий Minecraft скрыты** в работах, магазинах, у торговцев, в меню-магазинах, наборах и кейсах. Обновите Minecraft — появятся сами.
- **Приветствие при входе:** длинная строка с большими суммами больше не разрывает голову.
- **Защита от дюпа:** нет ложной тревоги, когда игрок забирает много ценного из `/storage` или со склада клана.
- **Подсказка админам:** скупщик на карте, где продажа выключена, пишет, какая настройка её включает.

**Как обновить:** остановите сервер, замените jar, запустите. Настройки обновятся сами.

Плагин готов к работе, но это ещё не окончательная версия. Предложения пишите в [Issues](https://github.com/mdreval/IBEconomy/issues) или в комментариях на Spigot. **С Рождеством!**
