<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png" alt="IB Economy"></p>

## IB Economy 1.6.2

**English**

- **Three kinds of duels.** With the server's kits (your own things are put away and come back), for money (both keep the inventory) and for everything. The stake may be 0 in all three; the smallest stake from the settings is only for those who play for money. `/duel Steve`, the villager and the hologram open the choice; `/duel Steve kits swordsman 1000`, `/duel Steve money 1000`, `/duel Steve all 1000` call at once.
- **Duel kits.** Five ready ones, each with 99 splash potions of Strength II, Swiftness II and Fire Resistance and 3 stacks of ender pearls. Amounts are changed by mouse, up to 99 in a slot, potions too. Make your own from your inventory with one button: `/ibe editor` → page 2 → Duels → Duel kits.
- **Five bosses**: common, rare, epic, legendary, mythic. A random one comes out every time, different ones in different arenas. 8 new abilities, own prizes for every boss. The two old bosses get the new strength and pool on updating; bosses you made yourself don't change.
- **Prizes for three places are in the card of every boss**: money, items, commands. Old common prizes move there by themselves. New entries in the editor can be named in any language; a boss has a colour of the name.
- **Multi-tools**: a pickaxe, a shovel, an axe and a hoe in one, Shift + right click switches. Efficiency X, Unbreaking V, Fortune III; the ordinary one and the 3×3 one. In the Anarchy shop: in Gear instead of the three 3×3 tools (if you haven't changed these lines), in "3×3 tools" next to them. `/ibtool give Steve multi`, `multi-3x3`.
- **New goods in the Anarchy shop**, in Gear: the tab "Runes and totems" (7 runes and 7 totems for the second hand), the tab "Special" (unbreakable netherite armour and elytra, the wanderer's armour, divine 3×3×3 tools, the farm sword, self-igniting TNT and more) and four unbreakable shields in Armour. Weaker goods cost less now. Lines you changed yourself stay. [List](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#special-goods).
- **Upgraded blocks**, a new category in the Anarchy shop: furnaces and brewing stands that are 3 times faster, give 2 times more or burn 3 times less fuel, an everlasting anvil and a chunk loader (4 chunks around, a click once in 24 hours). `/ibtool give Steve super-furnace`, settings in `game/power-blocks.yml` and `/ibe editor`. [List](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#power-blocks).
- **3×3 tools dig a 3×3×3 cube now**, 27 blocks at once instead of a flat wall of 9. Want the old way: `depth: 1` in `game/big-tools.yml`.
- **In arenas the items drop on any death**: from a player, a boss, mobs or a fall. To keep them: `/ibe editor` → the arena → Items stay after death.
- **"A player's kill always drops items"** in Combat mode works even with keepInventory in the world. Off at first.
- **Airdrops, death chests and cases open with an empty hand on every server.** On servers with mods that turn blocks by hand, a click on a barrel turned it instead of opening it.
- **No pause between enchanted apples in a fight with a boss.** In PvP it stays. Switch: Combat mode.
- **The rival's health is above the hotbar now**, for 2 seconds after your hit: the name, hearts and damage, `Steve ❤❤❤❤❤ (-3.5)`. The top of the screen is left to the boss; the bar there can be switched on in Combat mode. Hits into golden hearts or a shield count as a fight now.
- **The duel's sidebar** shows the rival with his hearts, both pings and how soon the duel ends.
- **Players can hit each other while a boss is in the arena**: that is the default for new servers. On an updated one: `/ibe editor` → page 2 → Boss → common settings → "Players don't hit each other meanwhile".
- **The bars of events at the top of the screen are off**: airdrop, secret trader and contests, on updated servers too, because several at once covered the screen. Events are seen in the chat, on the hologram, at the villager and in `/mapevents`. Back on: `/ibe editor` → page 2 → the event → "Compass at the top of the screen" or "A bar at the top". The courier's compass and the boss's health stay.
- **`/eco audit`**: operations of all players at once. `/eco audit 7d admin`, `/eco audit >100000`, `/eco audit top 7d`. Permission `ibeconomy.eco.audit`.
- **`/eco history` in the chat** is one short line per operation, with Back, Next and a filter under the list; the details are in the hover. Players have the same for their own operations: `/history chat` or the button in the `/history` window.
- **`/pvp` leads to the arenas**, the same as `/arena`. The fight status, the newbie protection and turning PvP off are `/pvpmode` now; `/pvp on` and `/pvp off` still work.
- **`/ibe menu`** opens the menu of the map you are on, the same as `/ibm`. The window of players and balances is `/ibe players` now.
- **A health bar of CMI at the top?** [How to switch it off](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#boss-cmi-bar).

**Русский**

- **Три вида дуэлей.** На китах сервера (свои вещи убираются и возвращаются), на деньги (инвентарь остаётся у обоих) и на всё. Ставка в любой может быть 0; наименьшая ставка из настроек — только для тех, кто играет на деньги. `/duel Steve`, житель и голограмма открывают выбор; `/duel Steve киты мечник 1000`, `/duel Steve деньги 1000`, `/duel Steve всё 1000` вызывают сразу.
- **Киты для дуэлей.** Пять готовых, в каждом по 99 взрывных зелий Силы II, Скорости II и Огнестойкости и 3 стака эндер-жемчуга. Количество меняется мышкой, до 99 в ячейке, зелья тоже. Свои киты делаются из вашего инвентаря одной кнопкой: `/ibe editor` → страница 2 → «Дуэли» → «Киты для дуэлей».
- **Пять боссов**: обычный, редкий, эпический, легендарный, мифический. Каждый раз выходит случайный, на разных аренах — разные. 8 новых приёмов, у каждого босса свои призы. Два прежних босса при обновлении получат новые силу и банк; боссы, которых сделали вы, не меняются.
- **Призы за три места — в карточке каждого босса**: деньги, вещи, команды. Старые общие призы переедут туда сами. Новое в редакторе можно назвать на любом языке; у босса есть цвет имени.
- **Мультиинструменты**: кирка, лопата, топор и мотыга в одном, Shift+ПКМ переключает. Эффективность X, Прочность V, Удача III; обычный и 3×3. В магазине Анархии: в «Снаряжении» вместо трёх инструментов 3×3 (если вы не меняли эти строки), в «Инструментах 3×3» — рядом с ними. `/ibtool give Steve multi`, `multi-3x3`.
- **Новые товары в магазине Анархии**, в «Снаряжении»: вкладка «Руны и тотемы» (7 рун и 7 тотемов для второй руки), вкладка «Особое» (неразрушаемые незеритовая броня и элитры, броня скитальца, божественные инструменты 3×3×3, фарм меч, самоподжигающийся динамит и другое) и четыре неразрушаемых щита в «Броне». Вещи слабее новых подешевели. Строки, которые вы меняли, остаются. [Список](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#special-goods).
- **Прокачанные блоки**, новая категория в магазине Анархии: печки и зельеварки в 3 раза быстрее, с двойным результатом или тройной экономией топлива, нерушимая наковальня и прогрузчик чанков (4 чанка вокруг, клик раз в 24 часа). `/ibtool give Steve super-furnace`, настройки в `game/power-blocks.yml` и `/ibe editor`. [Список](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#power-blocks).
- **Инструменты 3×3 теперь копают кубом 3×3×3**, 27 блоков сразу вместо плоской стенки из 9. Как раньше: `depth: 1` в `game/big-tools.yml`.
- **На аренах вещи выпадают при любой смерти**: от игрока, босса, мобов или падения. Чтобы оставались: `/ibe editor` → арена → «Вещи остаются после смерти».
- **«Убил игрок — вещи всегда выпадают»** в режиме боя работает даже с keepInventory в мире. Сначала выключено.
- **Аирдроп, сундук смерти и кейсы открываются пустой рукой на любом сервере.** Если на сервере мод, который поворачивает блоки рукой, клик по бочке поворачивал её, а не открывал.
- **В бою с боссом у зачарованных яблок нет паузы.** В PvP она остаётся. Переключатель: «Режим боя».
- **Здоровье соперника теперь над панелью**, 2 секунды после вашего удара: ник, сердечки и урон, `Steve ❤❤❤❤❤ (-3.5)`. Верх экрана остаётся боссу; полосу там можно включить в «Режиме боя». Удар в золотые сердца или в щит теперь тоже считается боем.
- **Табло дуэли** показывает соперника с сердечками, пинг обоих и через сколько конец.
- **Пока на арене босс, игроки могут бить друг друга**: так на новых серверах. На обновлённом: `/ibe editor` → страница 2 → «Босс» → общие настройки → «Игроки пока не бьют друг друга».
- **Полоски событий вверху экрана выключены**: аирдроп, тайный торговец и соревнования, на обновлённых серверах тоже, потому что несколько сразу закрывали экран. События видно в чате, на голограмме, у жителя и в `/mapevents`. Включить: `/ibe editor` → страница 2 → событие → «Компас вверху экрана» или «Полоса вверху экрана». Компас курьера и здоровье босса остались.
- **`/eco audit`**: операции всех игроков сразу. `/eco audit 7d admin`, `/eco audit >100000`, `/eco audit top 7d`. Право `ibeconomy.eco.audit`.
- **`/eco history` в чате** — одна короткая строка на операцию, под списком «Назад», «Дальше» и фильтр; подробности — при наведении. У игроков так же по своим операциям: `/history chat` или кнопка в окне `/history`.
- **`/pvp` ведёт на арены**, как `/arena`. Бой, защита новичка и отключение PvP теперь `/pvpmode`; `/pvp on` и `/pvp off` тоже работают.
- **`/ibe menu`** открывает меню карты, на которой вы стоите, как `/ibm`. Окно игроков и балансов теперь `/ibe players`.
- **Вверху полоска здоровья от CMI?** [Как её выключить](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#boss-cmi-bar).
