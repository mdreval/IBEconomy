<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png" alt="IB Economy"></p>

## IB Economy 1.5.6

<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.6-hub.png" alt="IB Economy 1.5.6" width="800"></p>
<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.6-editor.png" alt="IB Economy 1.5.6" width="800"></p>
<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.6-place.png" alt="IB Economy 1.5.6" width="800"></p>

**English**

- **Holograms in the editor.** `/ibe editor` → Holograms: the list of all holograms with the map, coordinates and distance, the nearest first. Teleport to one, move it here or delete it (Shift+click). The same list: `/ibholo menu`; in the chat (`/ibholo list`) every line got a [✖ delete] button.
- **Top statues in the editor.** The same kind of list: teleport to a statue, move here or delete one or the whole podium.
- **Place holograms and buttons from the editor.** `/ibe editor` → Place a hologram or a button: every ready hologram, then every button. Stand in the right place, Shift+left click — done, the name is made up by itself (`top-1`, `top-2`). The map button at the top chooses whose map to show, handy in the hub.
- **Place traders from the editor.** The same way: every ready trader and helper, Shift+left click places the villager where you stand.
- **Place top statues from the editor.** A podium of three for the richest players in any currency and for clans (level, money, kills, war wins). Shift+left click — figures, Shift+right click — big heads.
- **A description for each one.** Point at a trader, a button, a hologram or a statue in these lists and read what it does, in 10 languages.
- **All traders in one list.** `/ibe editor` → "All traders": every villager you placed, the nearest first, with a teleport, "Move here", the card and delete. "What is nearby" is now in the bottom right corner.
- **Holograms in order.** The lists of holograms, buttons, traders and statues are split into sections, each on its own row with an icon: money tops, playtime, clans, mines, shops and so on; day, week and all time stand side by side. Plain names instead of `mine`, `top`, `week`, in 10 languages. Placed holograms can be sorted by sections too, statues of one podium stay together and say which top it is.
- **Sections and ready recipes in the guide:** [every section with every hologram and villager](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#editor-lists), [a mine with a buyer, a square with tops, an RTP zone](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#editor-recipes).
- **New holograms:** a sawmill and a mine where every player sees their own level (`sawmill`, `mine-level`), a sign for a random teleport zone (`rtp`). The card of a mine or a sawmill has a "Place a hologram" button.
- **Change a hologram with the mouse.** Open it in the list: own title and lines, rows, size, map, currency, the item above, what a click opens, which way it looks, background.
- **Shift+right click to edit.** An OP looks at a hologram, a button, a villager, a statue, a case or a house label, holds Shift and right-clicks: its card opens at once, whatever is in hand. Delete the thing there and the window closes. Permission `ibeconomy.quickedit`, switch `quick-edit.enabled`.
- **Title styles.** Your own title now keeps the shimmer of the hologram instead of turning plain white. 13 more looks to choose from (gold, ice, fire, rainbow…) or "no shimmer". Every own line of a hologram can have its own look: right-click the line.
- **Background and direction.** The background colour is now named in words, not only by its code. The background can be a strip under every line; a hologram can look north, south, east or west. A still hologram can be readable from both sides ("Text on both sides"). Villagers' labels and the label above a clan base can be turned and shown on both sides too. "Gap between lines" leaves a clear stripe between the strips. Padding at the sides, on top and at the bottom is set with buttons too, for holograms and villagers.
- **Turn off "Click to open".** The hint line of any hologram can be hidden, the click keeps working.
- **Clans set up the label above their base.** `/clan base` or a click on the Heart → the bottom row: hide or show the lines, give each a style, add up to two own lines. The tag and the name are always shown; bought running colours can be turned off. Limits: `clans/clans.yml` → `base.label`.
- **Three playtime tops, one period each:** `online-top-day`, `online-top-week`, `online-top-all`. They don't switch, so all three can stand side by side. The old one with three pages stays.
- **Buttons that don't depend on the map** (the bank, selling, jobs) now say so in the editor. Case and private shop buttons open the map chosen for the hologram.
- **Change a villager with the mouse.** Name, line under the name, any mob, profession, clothes, the label above the head, what it opens. The villager is first in the list of mobs. "The name only" can now keep its shimmer and background; there are name styles, a background and a size.
- **Place cases from the editor.** Look at a chest → Place a case → Shift+left click. The list of placed ones: teleport, move, another case, remove.
- **Mines and sawmills in the editor.** Take the axe, mark two corners, choose a mix. Refill now, timer, ores and their shares — with clicks.
- **Realty in the editor.** Mark two corners with the axe → `Create realty`: sale or rent, the price with buttons (step 1, 5, 10, 50, 100, 500, 1000…) or your own number, the currency — dollars, rubies or any other. The plugin makes the WorldGuard region itself. The list of all houses: teleport, owner, price, take back, delete. [Step by step](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#editor-realty)
- **"For sale" on every side of a house.** Four labels by themselves: in the middle of each side, facing out, at the height of the second block, with the price. A click buys, an admin's Shift+click opens the card. Taken — they go, free again — they are back. A switch for one house or for all; houses listed earlier don't change until you turn them on. Settings: `realty.label`.
- **Priority of a territory.** Realty can stand inside another protected region: raise the priority with a button (by 5, with Shift by 1), the window shows which region is in the way and what number is enough.
- **Mines inside a protected hub work.** A new mine placed inside another WorldGuard region lets players break blocks only in the mine itself, nothing changes around it. A mine that already stands there and doesn't work: its card → "Works inside a claim". Setting: `mines.open-in-regions`.
- **One axe for everything.** Once both corners are marked, the chat asks what goes here: a mine, a sawmill or realty.
- **Teleports beside, not on top.** To a mine, a sawmill, a house (`/realty tp` too) and the clan base: 2 blocks to the side, on solid ground, facing it.
- **`/realty`** showed "global" instead of the map for houses sold for rubies, and "click to buy" on rentals. Fixed.
- **What is nearby.** Everything placed around you in one list, the nearest first.
- **Undo.** Deleted, moved or changed something by accident — bring it back with the clock at the top of the editor or the [↩ Bring back] button in the chat. Up to 30 last actions until the server restarts; commands count too. Where a right-click removes something, one more right-click brings it back.
- **The menu item always comes back.** Thrown away with Q on one map, the clock used to stay gone on every map until the player rejoined. Now every entry to a map gives it back. It is in the inventory already — no second one. The inventory is full — nothing is touched, only that player gets a message, and the item appears by itself once a slot is free. Setting: `menu-items.hidden-until`.
- **Colour codes in case names** (`&a&l…`) no longer show in the case editor.
- **Holograms of a map that isn't loaded are no longer lost.** If a world was off and you changed any other hologram, its holograms disappeared from `holograms.yml`. Now they stay.
- **Click tips.** The auction (category, sorting, your own bid) and the tops now say that a right click works too.
- **Holograms with a blinking line** ("Click to buy") no longer get wider and narrower: the line fades to grey, the background keeps its size.
- **Buttons `job:` and `open:`** showed `action-job` and `action-open` instead of the job's or the menu's name. Fixed.
- **`/ibe doctor`:** no more false errors "prize doesn't work: ?" for kits in cases. If a case names a kit that doesn't exist, it says so: `kit: name`.
- **Guides: TAB, CMI and LuckPerms** in 10 languages. The TAB and chat formats now keep the clan tag and the LuckPerms prefix, `GroupFormat` and the order of groups in TAB are added, and every privilege has a weight and a prefix ready to paste. [Open](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#tab-cmi-lp)

**How to update:** stop the server, replace the jar, start it. The settings update by themselves.

<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.6-cards.png" alt="IB Economy 1.5.6" width="800"></p>
<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.6-tops.png" alt="IB Economy 1.5.6" width="800"></p>
<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.6-mine.png" alt="IB Economy 1.5.6" width="800"></p>
<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.6-realty.png" alt="IB Economy 1.5.6" width="800"></p>

---

**Русский**

- **Голограммы в редакторе.** `/ibe editor` → «Голограммы»: список всех голограмм с картой, координатами и расстоянием, ближние первыми. К любой можно телепортироваться, перенести её сюда или удалить (Shift+клик). Тот же список: `/ibholo menu`; в чате (`/ibholo list`) у каждой строки появилась кнопка [✖ удалить].
- **Статуи топа в редакторе.** Такой же список: телепорт к статуе, перенести сюда или удалить одну или весь пьедестал.
- **Голограммы и кнопки ставятся из редактора.** `/ibe editor` → «Поставить голограмму или кнопку»: все готовые голограммы, за ними все кнопки. Встаньте в нужное место, Shift+левый клик — готово, имя подберётся само (`top-1`, `top-2`). Кнопка карты сверху выбирает, чью карту показывать, — удобно в хабе.
- **Торговцы ставятся из редактора.** Так же: все готовые торговцы и помощники, Shift+левый клик ставит жителя там, где вы стоите.
- **Статуи топа ставятся из редактора.** Пьедестал из трёх: самые богатые игроки по любой валюте и кланы (уровень, деньги, убийства, победы в войнах). Shift+левый клик — фигуры, Shift+правый — большие головы.
- **Описание у каждого.** Наведите курсор на торговца, кнопку, голограмму или статую в этих списках — прочитаете, что она делает, на 10 языках.
- **Все торговцы одним списком.** `/ibe editor` → «Все торговцы»: каждый поставленный житель, ближние первыми, с телепортом, «Перенести сюда», карточкой и удалением. «Что рядом» теперь в правом нижнем углу.
- **Голограммы по порядку.** Списки голограмм, кнопок, торговцев и статуй разложены по разделам, каждый с новой строки и со значком: топы денег, онлайн, кланы, шахты, магазины и так далее; день, неделя и всё время стоят рядом. Вместо `mine`, `top`, `week` — понятные названия на 10 языках. Поставленные голограммы тоже можно смотреть по разделам, статуи одного пьедестала идут вместе и подписаны, какой это топ.
- **Разделы и готовые рецепты в гайде:** [все разделы со всеми голограммами и жителями](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#editor-lists), [шахта со скупщиком, площадь с топами, зона РТП](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#editor-recipes).
- **Новые голограммы:** лесопилка и шахта, где каждый видит свой уровень (`sawmill`, `mine-level`), и табличка для зоны РТП (`rtp`). В карточке шахты и лесопилки есть кнопка «Поставить голограмму».
- **Голограмма меняется мышкой.** Откройте её в списке: свой заголовок и строки, число строк, размер, карта, валюта, предмет сверху, что открывает клик, куда смотрит, фон.
- **Shift+правый клик открывает редактор.** OP смотрит на голограмму, кнопку, жителя, статую, кейс или надпись дома, зажимает Shift и нажимает правую кнопку: карточка открывается сразу, что бы ни было в руке. Удалили там вещь — окно закрылось. Право `ibeconomy.quickedit`, выключатель `quick-edit.enabled`.
- **Стили заголовка.** Свой заголовок теперь сохраняет переливы голограммы, а не становится просто белым. На выбор ещё 13 видов (золотой, ледяной, огненный, радуга…) или «без переливов». У каждой своей строки голограммы может быть свой стиль: ПКМ по строке.
- **Фон и направление.** Цвет фона теперь написан словами, а не только кодом. Фон можно сделать полосой под каждой строкой; голограмма может смотреть на север, юг, восток или запад. Неподвижная голограмма может читаться с двух сторон («Текст с двух сторон»). Надписи жителей и надпись над базой клана тоже поворачиваются и показываются с двух сторон. «Просвет между строками» оставляет между полосами прозрачную полоску. Отступы по бокам, сверху и снизу тоже ставятся кнопками, у голограмм и у жителей.
- **«Нажми, чтобы открыть» можно выключить.** Строка-подсказка скрывается у любой голограммы, клик продолжает работать.
- **Кланы сами настраивают надпись над базой.** `/clan base` или клик по Сердцу → нижний ряд: убрать или показать строки, дать каждой свой стиль, добавить до двух своих строк. Тег и название видны всегда; купленный бегущий перелив можно выключить. Границы: `clans/clans.yml` → `base.label`.
- **Три топа онлайна, каждый за одно время:** `online-top-day`, `online-top-week`, `online-top-all`. Они не переключаются, можно поставить все три рядом. Прежняя голограмма с тремя страницами остаётся.
- **Кнопки, которым карта не важна** (банк, продажа, профессии), теперь так и пишут об этом в редакторе. Кнопки кейса и магазина приватов открывают карту, выбранную у голограммы.
- **Житель меняется мышкой.** Имя, подпись, любой моб, профессия, одежда, надпись над головой, что он открывает. В списке мобов житель первый. «Только имя» теперь может оставаться с переливом и фоном; есть стиль имени, фон и размер.
- **Кейсы ставятся из редактора.** Посмотрите на сундук → «Поставить кейс» → Shift+левый клик. Список поставленных: телепорт, перенос, другой кейс, убрать.
- **Шахты и лесопилки в редакторе.** Возьмите топорик, отметьте два угла, выберите смесь. Обновить сейчас, таймер, руды и их доли — кликами.
- **Недвижимость в редакторе.** Отметьте два угла топориком → «Создать недвижимость»: продажа или аренда, цена кнопками (шаг 1, 5, 10, 50, 100, 500, 1000…) или своим числом, валюта — доллары, рубины или любая другая. Регион WorldGuard плагин делает сам. Список всех домов: телепорт, владелец, цена, забрать, удалить. [По шагам](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#editor-realty)
- **«Продаётся» с каждой стороны дома.** Четыре надписи ставятся сами: посередине каждой грани, лицом наружу, на высоте второго блока, с ценой. Клик — купить, Shift+клик админа — карточка. Дом заняли — пропадают, освободился — возвращаются. Выключатель для одного дома и сразу для всех; выставленные раньше дома не изменятся, пока вы не включите. Настройки: `realty.label`.
- **Приоритет территории.** Недвижимость может стоять внутри другого привата: поднимите приоритет кнопкой (по 5, с Shift по 1), окно покажет, какой регион мешает и какого числа хватит.
- **Шахты внутри заприваченного хаба работают.** Новая шахта внутри чужого региона WorldGuard даёт игрокам ломать блоки только в самой шахте, вокруг ничего не меняется. Шахта уже стоит там и не работает: её карточка → «Работает внутри привата». Настройка: `mines.open-in-regions`.
- **Один топорик на всё.** Когда отмечены оба угла, чат спрашивает, что здесь поставить: шахту, лесопилку или недвижимость.
- **Телепорт рядом, а не на голову.** К шахте, лесопилке, дому (и `/realty tp`) и базе клана: в 2 блоках сбоку, на твёрдой земле, лицом к ним.
- **`/realty`** показывал «global» вместо карты у домов за рубины и «нажмите, чтобы купить» у аренды. Исправлено.
- **«Что рядом».** Всё, что стоит вокруг вас, одним списком, ближние первыми.
- **«Вернуть как было».** Случайно удалили, перенесли или изменили — верните часами вверху редактора или кнопкой [↩ Вернуть] в чате. До 30 последних действий до перезапуска сервера; команды тоже считаются. Где правая кнопка что-то убирает, ещё один клик ею возвращает это обратно.
- **Предмет меню всегда возвращается.** Раньше часы, выброшенные клавишей Q на одной карте, пропадали на всех до нового входа на сервер. Теперь они возвращаются при каждом входе на карту. Уже лежат в инвентаре — вторые не выдаются. Инвентарь полон — вещи не трогаются, сообщение получит только сам игрок, а предмет появится, как только освободится ячейка. Настройка: `menu-items.hidden-until`.
- **Коды цветов в названиях кейсов** (`&a&l…`) больше не видны в редакторе кейсов.
- **Голограммы незагруженной карты больше не пропадают.** Если мир был выключен, а вы меняли любую другую голограмму, его голограммы исчезали из `holograms.yml`. Теперь остаются.
- **Подсказки по кликам.** Аукцион (категория, сортировка, своя ставка) и топы теперь пишут, что работает и правый клик.
- **Голограммы с мигающей строкой** («Нажми, чтобы купить») больше не становятся то шире, то уже: строка гаснет до серого, фон не меняет размер.
- **Кнопки `job:` и `open:`** показывали `action-job` и `action-open` вместо названия профессии или меню. Исправлено.
- **`/ibe doctor`:** больше нет ложных ошибок «приз не работает: ?» у наборов в кейсах. Если в кейсе указан набор, которого нет, проверка так и напишет: `kit: имя`.
- **Гайды: TAB, CMI и LuckPerms** на 10 языках. В форматах TAB и чата теперь есть тег клана и префикс LuckPerms, добавлены `GroupFormat` и порядок групп в TAB, у каждой привилегии есть вес и префикс, готовые для вставки. [Открыть](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#tab-cmi-lp)

**Как обновить:** остановите сервер, замените jar, запустите. Настройки обновятся сами.
