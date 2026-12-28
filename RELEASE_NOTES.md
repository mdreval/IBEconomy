<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png" alt="IB Economy"></p>

## IB Economy 1.5.8

**English**

- **Moving items between Anarchies — `/moveitems`.** A player clicks the villager "Moving items", picks another Anarchy, puts items into a window and pays rubies. The items wait there in `/ibmail`. One price for the whole move, 50 rubies at first; every Anarchy can have its own. The map's money can go along. Works on one server and in a server network, an item is handed out once, inventories of Multiverse-Inventories are not touched. [Step by step](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#item-transfer)
- **All set with the mouse.** `/ibe editor` → "Moving items": place the villager, and his map joins the list by itself, whatever its name; add the other maps, and moves between them work both ways. Change the price, name and icon, the order, moves a day, what can't be moved. A new Anarchy appears for players as soon as you add it; a map not in the list gets nothing. The file is `game/item-transfer.yml`. **Until you add maps, players can't move anything.**
- **Example: a server with 4 Anarchies, each with its own hub.** [With every detail](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#item-transfer-example)
  1. `plugins/IBEconomy/config.yml`: one Anarchy is one line, together with its hub. The names are your own. Then `/ibe reload`.
  ```yaml
  world-groups:
    anarchy: [Anarchy_Hub, Anarchy, Anarchy_nether, Anarchy_the_end]
    anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]
    anarchy3: [Anarchy_Hub3, Anarchy3, Anarchy3_nether, Anarchy3_the_end]
    anarchy4: [Anarchy_Hub4, Anarchy4, Anarchy4_nether, Anarchy4_the_end]
  ```
  2. If Multiverse-Inventories splits inventories, put the hub and the map of one Anarchy into one group there.
  3. In the hub of the first Anarchy: `/ibe editor` → "Moving items" → Shift+left click on "Place the villager". This Anarchy joins the list by itself.
  4. In the same window "Add a map" → the second, third and fourth Anarchy. Four icons in the window — done, moves work between all of them, both ways.
  5. Place a villager in the other hubs too. A player sends items from one hub and takes them with `/ibmail` right in the other.
  6. Five Anarchies or ten — one more line in the config, one more icon in the list, one more villager.
- **Safe for items.** Payment takes two clicks. The window closed, the player left, died or teleported before that — the items come back. Shulkers, chests, private blocks, banknotes and anything with items inside don't pass. No moves for 15 seconds after a fight. Three moves a day.
- **The button [Open the mail] in the chat.** Messages about the mail (moved items, the auction, parcels, orders) now have a button that always opens the mail of IB Economy, even if CMI or EssentialsX have their own `/mail`.
- **The command `/ibmail`** is our mail under its own name; the plugin's messages now write it instead of `/mail`. It is added to every config by itself: `auction.mail-own-command`. `/mail` and `/parcels` work as before.
- **Menu buttons name themselves.** `/ibe editor` → "Menus" → a button → "Any click" → pick an action of the plugin: the button takes its icon, name and description at once, and every player sees them in their own language (10 languages). Change any of it as you like, your own texts and icons are not overwritten. Buttons you named by hand earlier: "Look as in the plugin" at the bottom of the card. In the menu files these are `{action-name:boosters}` and `{action-about:boosters}`. [In detail](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#menu-buttons)
- **Title colour.** "The menu itself" → "Title colour": 16 colours or your own `#36D626`; the words and the translations stay. The same for the donation shop, the private block shop and the privileges window.
- **Your own translations.** A line with your own key in `lang/en.yml`, `lang/de.yml`… (`my-pyramid: "Pyramid station"`) works in menus as `{t:my-pyramid}`: everybody sees it in their language. In the editor the mark "✔ Text of the plugin" stands only at the lines that are translated.
- **The list of actions** now shows its own icon for every shop section, job, villager and casino game.
- **A frame and a fill for any menu, with the mouse.** "The menu itself" → "Frame" or "Fill of empty cells": click — one of 16 colours or any item, Shift+right click — remove. A text of any number of lines on hover, separately for the frame and the empty cells. The donation shop, the private block shop, the privileges window and the "which map?" windows of the hub have it too. [In detail](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#menu-frame)
- **"Where this menu opens"** is the new, clearer name of the line "Maps" in "The menu itself". [What it is for](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#menu-maps)
- **Newbie path: the button "Go to this map"** now really takes the player there: to the hub or lobby of the map chosen for the path, or to its normal world. It used to open the economy menu. No setup, names don't matter; another world can be chosen in the editor.
- **Private blocks** are not moved at first: a private is crafted or bought anew on the new map. A switch in the common settings allows it (`private-blocks`).
- **A new Anarchy can stay closed** for moves for the first days (`new-map-days`), off at first.
- **The plugin's golden axe.** Hints and the guide now say which axe marks the corners of mines, sawmills and houses and how to get it: `/ibmine wand`, or a button in `/ibe editor`. An ordinary axe does nothing. [Details](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#golden-axe)
- **Permissions** `ibeconomy.moveitems` (everyone) and `ibeconomy.moveitems.unlimited` (no daily limit, nobody). **Placeholders** `%ibeco_moveitems_left%` and `%ibeco_moveitems_price%`. The action `moveitems` for menu buttons, holograms and villagers, the villager preset `item-mover`.
- Everything new is in 10 languages. Your settings, menus and worlds are not touched by the update.

**Русский**

- **Перенос вещей между Анархиями — `/moveitems`.** Игрок кликает по жителю «Перенос вещей», выбирает другую Анархию, складывает вещи в окно и платит рубины. Вещи ждут его там в `/ibmail`. Цена одна за весь перенос, сначала 50 рубинов, у каждой Анархии может быть своя. Можно взять с собой и деньги карты. Работает на одном сервере и в сети серверов, вещь выдаётся один раз, инвентари Multiverse-Inventories не трогаются. [По шагам](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#item-transfer)
- **Всё настраивается мышкой.** `/ibe editor` → «Перенос вещей»: поставьте жителя, и его карта сама появится в списке, как бы она ни называлась; добавьте остальные карты, и перенос между ними работает туда и обратно. Там же меняются цена, название и значок, порядок, число переносов в день, что переносить нельзя. Новая Анархия появится у игроков, как только вы её добавите; на карту не из списка ничего не перенести. Файл — `game/item-transfer.yml`. **Пока карты не добавлены, игроки ничего перенести не могут.**
- **Пример: сервер с 4 Анархиями, у каждой свой хаб.** [Со всеми подробностями](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#item-transfer-example)
  1. `plugins/IBEconomy/config.yml`: одна Анархия — одна строка, вместе со своим хабом. Названия свои. Потом `/ibe reload`.
  ```yaml
  world-groups:
    anarchy: [Anarchy_Hub, Anarchy, Anarchy_nether, Anarchy_the_end]
    anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]
    anarchy3: [Anarchy_Hub3, Anarchy3, Anarchy3_nether, Anarchy3_the_end]
    anarchy4: [Anarchy_Hub4, Anarchy4, Anarchy4_nether, Anarchy4_the_end]
  ```
  2. Если инвентари разделяет Multiverse-Inventories, поместите там хаб и карту одной Анархии в одну группу.
  3. В хабе первой Анархии: `/ibe editor` → «Перенос вещей» → Shift+левый клик по «Поставить жителя». Эта Анархия сама появится в списке.
  4. В том же окне «Добавить карту» → вторая, третья и четвёртая Анархия. Четыре значка в окне — готово, перенос работает между всеми, туда и обратно.
  5. Поставьте жителя и в остальных хабах. Игрок отправляет вещи из одного хаба и забирает через `/ibmail` прямо в другом.
  6. Пять Анархий или десять — ещё одна строка в конфиге, ещё один значок в списке, ещё один житель.
- **Вещи не пропадут.** Оплата в два клика. Закрыл окно, вышел, умер или телепортировался до неё — вещи вернутся. Шалкеры, сундуки, блоки приватов, чеки и всё, внутри чего лежат вещи, не проходят. После боя 15 секунд переносить нельзя. Три переноса в день.
- **Кнопка [Открыть почту] в чате.** В сообщениях о почте (перенесённые вещи, аукцион, посылки, заявки) теперь есть кнопка, которая всегда открывает почту IB Economy, даже если у CMI или EssentialsX своя `/mail`.
- **Команда `/ibmail`** — наша почта своим именем; сообщения плагина теперь пишут её вместо `/mail`. Во все конфиги она добавится сама: `auction.mail-own-command`. `/mail` и `/parcels` работают как раньше.
- **Кнопки меню подписывают себя сами.** `/ibe editor` → «Меню» → кнопка → «Любой клик» → выберите действие плагина: кнопка сразу получит его значок, название и описание, и каждый игрок увидит их на своём языке (10 языков). Всё это можно поменять, свои тексты и значки не затираются. Для кнопок, которые вы раньше подписали руками, внизу карточки есть «Вид как в плагине». В файлах меню это `{action-name:boosters}` и `{action-about:boosters}`. [Подробно](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#menu-buttons)
- **Цвет заголовка.** «Само меню» → «Цвет заголовка»: 16 цветов или свой `#36D626`; слова и переводы остаются. То же для донат-магазина, магазина приватов и окна привилегий.
- **Свои переводы.** Строка со своим ключом в `lang/ru.yml`, `lang/en.yml`… (`my-pyramid: "Станция Пирамида"`) работает в меню как `{t:my-pyramid}`: каждый видит её на своём языке. В редакторе пометка «✔ Текст плагина» стоит только у тех строк, которые переводятся.
- **В списке действий** у каждого раздела магазина, работы, жителя и игры казино теперь свой значок.
- **Рамка и заливка для любого меню мышкой.** «Само меню» → «Рамка» или «Заливка пустых клеток»: клик — один из 16 цветов или любой предмет, Shift+правый клик — убрать. При наведении — надпись из скольких угодно строк, отдельно для рамки и пустых клеток. То же в донат-магазине, магазине приватов, окне привилегий и окнах «какая карта?» в хабе. [Подробно](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#menu-frame)
- **«Где открывается это меню»** — так понятнее теперь называется строка «Карты» в «Само меню». [Для чего она](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#menu-maps)
- **Путь новичка: кнопка «На эту карту»** теперь действительно переносит туда: в хаб или лобби карты, выбранной для пути, а нет их — в её обычный мир. Раньше открывалось меню экономики. Настраивать ничего не нужно, названия карт не важны; другой мир можно выбрать в редакторе.
- **Блоки приватов** сначала не переносятся: на новой карте приват крафтят или покупают заново. Разрешить можно кнопкой в общих настройках (`private-blocks`).
- **Новую Анархию можно закрыть** для переноса на первые дни (`new-map-days`), сначала выключено.
- **Золотой топорик плагина.** В подсказках и гайде теперь сказано, каким топориком отмечать углы шахт, лесопилок и домов и как его взять: `/ibmine wand` или кнопка в `/ibe editor`. Обычный топор ничего не отметит. [Подробно](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#golden-axe)
- **Права** `ibeconomy.moveitems` (у всех) и `ibeconomy.moveitems.unlimited` (без предела на день, ни у кого). **Плейсхолдеры** `%ibeco_moveitems_left%` и `%ibeco_moveitems_price%`. Действие `moveitems` для кнопок меню, голограмм и жителей, заготовка жителя `item-mover`.
- Всё новое на 10 языках. Ваши настройки, меню и миры обновление не трогает.
