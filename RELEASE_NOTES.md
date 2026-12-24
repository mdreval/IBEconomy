<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png" alt="IB Economy"></p>

## IB Economy 1.5.4

**English**

The biggest update so far: shops, privileges, a sawmill, a buyer, a personal storage and much more. Every feature has its own file, its own switch and its own list of maps. Step by step, with examples: **[guide, chapter 58](docs/GUIDE.md#v154)**.

**Shops and selling**

- **Shop by categories: `/shop`.** Every item of Minecraft sorted into categories by the plugin itself. The buy price is counted from the sell price (five times dearer by default), any item can have its own price, in coins or rubies. Enchanted weapons, books, potions, spawners. Buying cheaper than selling is impossible.
- **Buyer: `/buyer`.** Put your loot in a window, see the sum, press the button. Seven categories, each can be upgraded to pay more. Auto-sell on the maps you choose. A villager by the mine: `/ibtrader create buyer1 resource-buyer`, a click opens the sell window at once.
- **`/ah sellinv <price>`** puts the whole inventory up for auction, **`/ah sales`** shows your last 45 deals.
- **3×3 tools.** A pickaxe or shovel that breaks nine blocks. Claims, chests, mines and the sawmill are safe.
- **Blacksmith `/smith`** (repair and enchantments), **drinks `/drinks`** with effects, **paid announcements `/announce`** with a preview and a word filter.
- **Personal storage: `/storage`.** Pages of 45 cells that survive death, separate on every map. Off in the hub and on Anarchy by default, so raids keep their point (`disabled-maps` in `shops/storage.yml`).

**Privileges and looks**

- **Ten ready privileges: `/ranks`.** The menu shows what each one gives; a purchase adds the player to the LuckPerms group for 30 days. More claims and auction lots, lower fees, several jobs, a salary for playing, discounts, a particle trail, an own prefix with a filter of bad words in Russian and English.
- **Kits in a window: `/ibkit`.** Green: take it, a clock: wait, red: a privilege is needed.
- **Stickers: `/stickers`.** A word after the nickname in the chat and in TAB.
- **Names in the language of the viewer** in TAB: `%rel_ibeco_rank_prefix%`, `%rel_ibeco_sticker%`.

**Places on the map**

- **Sawmill.** The trees fall after a few hits of an axe, pay money and grow back at once. The world doesn't change.
- **Mines from a ready mix:** `/ibmine create mine1 rich`. Both have levels, bonuses, a daily limit and a sidebar that gets along with TAB.
- **Five quest villagers: `/helpers`.** They ask for items every day, pay and trust the player more and more. They work on your maps, not in the hub.
- **Menus of a map.** Ready menus for Anarchy and Survival that open only on the maps you list. The old common main menu (`main.yml`) is gone: `/ibm` opens the menu of your map, or the economy menu.
- **Choosing a server in the hub.** ANARCHY and SURVIVAL in the hub menu open a small window with your servers. One is ready, the second is hidden behind `#`.
- **Random teleport from the map's hub:** the button in the Anarchy menu sends a player from `anarchy_hub` straight to a random place of `anarchy`.
- **"Back" returns exactly where you came from,** window by window: menu → shop → stickers → shop → menu.

**Also**

- **Win screen:** a big caption in the player's language for crates, casino, lottery, big sales, daily rewards, achievements and tops.
- **Tops window: `/tops`.** Money, earnings, kills, play time, clans, by day, week, wipe and all time.
- **Clans:** `/clan kit`, `/clan rules`, `/clan mute`.
- **A clear description on every button** of every window: what it does and what a click will do. For admins too, with example commands.
- **Your site in every description:** `server-site` in `config.yml`. Empty by default.
- **Cases:** kits and the new privileges among the prizes (`kit: hero`). The prizes of the five stock cases become new on every server, the old file is `backups/old-files/cases-templates.yml.before-1.5.4`; cases with your own names stay. The `quad` chests appear around the case, not the player.
- **Server traders in the menus are open to everyone,** no permission needed. The buy / sell switch is gone: left click buys, right click sells.
- **The donation market (`/dmarket`) turns off on Survival** if `donation-market.disabled-maps` in `config.yml` is the stock `[hub]`. A list with your own maps is not touched: we recommend adding `survival` there yourself, so that everyone earns things by playing. The ordinary auction stays; listed items return to `/mail` when their time runs out.
  ```yaml
  donation-market:
    disabled-maps: [hub, survival]   # recommended; want it on Survival — leave [hub]
  ```
- **Join greeting:** a long line with big sums wraps next to the head, not over it.
- **Editor:** delete a placed trader with Shift+click, see and change the privilege of a kit and its price without waiting. Built-in kits and shops can't be deleted by accident.
- **More jobs:** builder, terraformer, weaponsmith and enchanter, with protection against rebuilding for money.
- **More detailed anonymous bStats statistics.** It now shows which features servers really use, which ones are turned off, the language, the number of maps, neighbour plugins and totals of players, clans, holograms and traders. Only numbers and feature names are sent: no IPs, nicknames, names of the server, maps or currencies, no amounts of money. Turn it off: `metrics: false` in `config.yml`.

**How to update**

1. Replace the jar and restart. Your settings stay; new files are created next to them. **The stock menus become new once, edited ones too;** your old files are in `menus/before-1.5.4/`, menus with your own names stay. The hand items of the hub, Anarchy and Survival switch to the new menus by themselves. **The hub buttons VIRUS, OLD, PARTY GAMES are an example:** write your own names and worlds in `menus/hub.yml`.
2. **Write your maps.** In `menus/anarchy.yml`, `menus/survival.yml`, `shops/server-shops.yml`, `shops/buyer.yml` and `game/kits.yml` find `maps:` and put the names of your groups or worlds there. [How to do it](docs/GUIDE.md#v154-maps)
3. **Create the groups** if you want to sell privileges. [Ready commands for LuckPerms, and what to write in TAB and CMI](docs/GUIDE.md#tab-cmi-lp)
4. Look through the prices. Anything you don't need is turned off by `enabled: false` in its file or in `/ibe editor`.

[All new commands, permissions, placeholders and actions](docs/GUIDE.md#v154-lists)

---

**Русский**

Самое большое обновление плагина: магазины, привилегии, лесорубка, скупщик, личный склад и многое другое. У каждой функции свой файл, свой выключатель и свой список карт. По шагам, с примерами: **[гайд, глава 58](docs/GUIDE.ru.md#v154)**.

**Магазины и продажа**

- **Магазин по категориям: `/shop`.** Плагин сам раскладывает все предметы Minecraft по категориям. Цена покупки считается от цены сдачи (по умолчанию в пять раз дороже), любому предмету можно дать свою цену, в монетах или рубинах. Оружие с чарами, книги, зелья, спавнеры. Купить дешевле, чем сдать, невозможно.
- **Скупщик: `/buyer`.** Кладёте добычу в окно, видите сумму, нажимаете кнопку. Семь категорий, каждую можно прокачать, чтобы платили больше. Автопродажа на картах, которые вы выбрали. Житель у шахты: `/ibtrader create buyer1 resource-buyer`, клик сразу открывает окно продажи.
- **`/ah sellinv <цена>`** выставляет на аукцион весь инвентарь, **`/ah sales`** показывает последние 45 сделок.
- **Инструменты 3×3.** Кирка или лопата, которая ломает девять блоков сразу. Приваты, сундуки, шахты и лесорубка в безопасности.
- **Кузнец `/smith`** (починка и чары), **напитки `/drinks`** с эффектами, **платные объявления `/announce`** с просмотром и проверкой слов.
- **Личный склад: `/storage`.** Страницы по 45 ячеек, не пропадают при смерти, на каждой карте свои. В хабе и на Анархии по умолчанию выключен, чтобы в рейдах был смысл (`disabled-maps` в `shops/storage.yml`).

**Привилегии и внешний вид**

- **Десять готовых привилегий: `/ranks`.** Меню показывает, что даёт каждая; покупка добавляет игрока в группу LuckPerms на 30 дней. Больше приватов и лотов, меньше комиссии, несколько работ, зарплата за игру, скидки, след из частиц, свой префикс с проверкой плохих слов на русском и английском.
- **Киты в окне: `/ibkit`.** Зелёный — можно взять, часы — ждать, красный — нужна привилегия.
- **Стикеры: `/stickers`.** Слово после ника в чате и в TAB.
- **Названия на языке того, кто смотрит,** в TAB: `%rel_ibeco_rank_prefix%`, `%rel_ibeco_sticker%`.

**Места на карте**

- **Лесорубка.** Дерево падает после нескольких ударов топором, платит деньги и сразу вырастает. Мир не меняется.
- **Шахты из готовой смеси:** `/ibmine create mine1 rich`. У шахты и лесорубки есть уровни, премии, дневной предел и табло, которое уживается с TAB.
- **Пять квестовых жителей: `/helpers`.** Каждый день просят принести вещи, платят и всё больше доверяют игроку. Работают на ваших картах, не в хабе.
- **Меню карты.** Готовые меню Анархии и Выживания открываются только на картах, которые вы впишете. Прежнего общего главного меню (`main.yml`) больше нет: `/ibm` открывает меню вашей карты или меню экономики.
- **Выбор сервера в хабе.** ANARCHY и SURVIVAL в меню хаба открывают небольшое окно с вашими серверами. Один готов, второй спрятан за `#`.
- **Случайная телепортация из хаба карты:** кнопка в меню Анархии отправляет из `anarchy_hub` сразу в случайное место `anarchy`.
- **«Назад» возвращает ровно туда, откуда вы пришли,** окно за окном: меню → магазин → стикеры → магазин → меню.

**Ещё**

- **Экран выигрыша:** большая надпись на языке игрока для кейсов, казино, лотереи, крупных продаж, наград дня, достижений и топов.
- **Окно топов: `/tops`.** Деньги, заработок, убийства, время, кланы: за день, неделю, с вайпа и за всё время.
- **Кланы:** `/clan kit`, `/clan rules`, `/clan mute`.
- **Понятное описание на каждой кнопке** в каждом окне: что она делает и что будет по клику. И у админа, с примерами команд.
- **Ваш сайт в каждой подсказке:** `server-site` в `config.yml`. По умолчанию пусто.
- **Кейсы:** среди призов киты и новые привилегии (`kit: hero`). Призы пяти стандартных кейсов станут новыми на всех серверах, прежний файл — `backups/old-files/cases-templates.yml.before-1.5.4`; кейсы со своими названиями не меняются. Сундуки анимации `quad` появляются вокруг кейса, а не игрока.
- **Торговцы сервера в меню открыты всем,** право не нужно. Переключателя «покупка / продажа» больше нет: левый клик покупает, правый продаёт.
- **Донатный маркет (`/dmarket`) выключается на Выживании,** если в `config.yml` у `donation-market.disabled-maps` стоит стандартное `[hub]`. Список со своими картами не трогается: советуем самим дописать туда `survival`, чтобы на Выживании всё добывали игрой. Обычный аукцион остаётся; выставленные вещи вернутся в `/mail`, когда выйдет срок.
  ```yaml
  donation-market:
    disabled-maps: [hub, survival]   # советуем; нужен на Выживании — оставьте [hub]
  ```
- **Приветствие при входе:** длинная строка с большими суммами переносится справа от головы, а не на неё.
- **Редактор:** поставленного торговца можно удалить через Shift+клик, у кита видно и можно менять привилегию и цену без ожидания. Встроенные киты и магазины случайно не удалить.
- **Новые работы:** строитель, землекоп, оружейник и чародей, с защитой от перестройки одного и того же за деньги.
- **Подробнее анонимная статистика bStats.** Теперь видно, какими функциями на серверах пользуются на самом деле, какие выключены, язык, число карт, соседние плагины и сколько всего игроков, кланов, голограмм и торговцев. Отправляются только числа и названия функций: без IP, ников, названий сервера, карт и валют, без сумм денег. Выключить: `metrics: false` в `config.yml`.

**Как обновиться**

1. Замените jar и перезапустите сервер. Ваши настройки останутся, новые файлы появятся рядом. **Готовые меню один раз станут новыми, даже если вы их правили;** прежние файлы лежат в `menus/before-1.5.4/`, меню со своими названиями остаются. Предметы в руке хаба, Анархии и Выживания сами переключатся на новые меню. **Кнопки хаба VIRUS, OLD, PARTY GAMES — пример:** впишите свои названия и миры в `menus/hub.yml`.
2. **Впишите свои карты.** В `menus/anarchy.yml`, `menus/survival.yml`, `shops/server-shops.yml`, `shops/buyer.yml` и `game/kits.yml` найдите `maps:` и напишите туда названия своих групп или миров. [Как это сделать](docs/GUIDE.ru.md#v154-maps)
3. **Создайте группы**, если хотите продавать привилегии. [Готовые команды для LuckPerms и что вписать в TAB и CMI](docs/GUIDE.ru.md#tab-cmi-lp)
4. Просмотрите цены. Ненужное выключается строкой `enabled: false` в его файле или в `/ibe editor`.

[Все новые команды, права, плейсхолдеры и действия](docs/GUIDE.ru.md#v154-lists)
