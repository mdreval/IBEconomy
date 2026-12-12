<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.3.1" alt="IB Economy"></p>

## IB Economy 1.3.1

**English**

Replace the jar and restart the server. The new `cases` section is added to `config.yml` by itself; your values stay as they are.

> [!IMPORTANT]
> **Traders now use two files.** On the first start an old `traders.yml` is split by itself: placed traders stay in `traders.yml` (position, mob, goods, actions are not touched), presets move to the new `traders-templates.yml`. A copy of the old file is kept as `traders.yml.1.3.0.bak`. The names and subtitles of traders made from presets become keys like `{t:trader-preset-farmer}` and follow `language` in `config.yml`, so switching the language translates them. Want your own wording? Change `trader-preset-*` / `trader-sub-*` in `lang/<language>.yml`, or write your own text in `traders.yml` (placed traders) or `traders-templates.yml` (presets).

Cases (no extra plugins)
- `/ibcase create <id> <template>` turns the block you look at into a case: its name and price above it, particles around it. Templates: `daily` (free once a day), `common` and `rare` (game money), `donate` and `legendary` (rubies).
- A right click shows every prize with its chance and buttons to open with a key, for money or for free. Keys are virtual (kept in the database) or items: `/ibcase givekey <player> <template> [amount] [virtual|item]`. `/ibcase keys`, `/ibcase history`.
- Prizes: items, money, timed LuckPerms ranks (Vip … Ultra, renamable), keys, magic totems, XP, commands. A rank lower than the player's own is re-rolled, or the cost is given back with `lower-rank: compensate`. Guarantee after N opens, daily limit, announcements in chat and Discord.
- 7 animations — `circle`, `spin`, `beam` (a column of light), `quad` (4 chests around the player), menus `roulette`, `wheel`, `blind` (pick a card) — and 7 particle effects: `helix`, `ring`, `vortex`, `beacon`, `sparkle`, `flame`, `none`. `config.yml` holds the default; each case can have its own `animation`, `effect`, `effect-color`, `above` and `hologram` in `cases-templates.yml` — a line in the case wins. The built-in cases each have their own animation and particles. The lid of a chest, shulker or barrel opens during the animation. A prize is saved before the animation and given on the next join if the player leaves.
- Magic totems with a time limit: luck (+20% for `/sell`), miner, night, wind, keeper (keeps items on death). The plain totem of undying is a prize too.
- Files: `cases-templates.yml` (what is inside, prices, ranks, totems), `cases.yml` (placed cases). A case without a block: `/ibholo create <name> button case:donate`, `/ibtrader set <id> action case:donate`, `/ibe open <player> case:donate`. The button and the NPC show the case name in the server language.
- The donation shop sells item keys to every case with a key; shop texts and key names follow the player's language. On the first start `shop.yml` is updated once: the old default key line becomes an item key (`ibcase givekey %player% donate 1 item`), keys to the other cases go into free slots. Your own goods and commands are not touched. A key won from a case is virtual, and the chat says so.

Holograms
- A fixed window: `box-width`, `box-rows`, inner `padding`, `padding-top`, `padding-bottom` — text wraps inside, the background no longer jumps when a line changes. `icon-offset` moves the top icon up or down. All are 0 by default and are added to every template in `holograms-templates.yml` by themselves.

Fixes
- Lottery messages name the map (draw postponed, `/lottery`, admin report).
- Traders and cases of a world that is not loaded yet are no longer erased from the file when it is saved.
- New permissions: `ibeconomy.case.admin` (op), `ibeconomy.case.use` (everyone). New history types `CASE_OPEN`, `CASE_WIN`, `CASE_REFUND`.

**Русский**

Замените jar и перезапустите сервер. Новый раздел `cases` добавится в `config.yml` сам; ваши значения не меняются.

> [!IMPORTANT]
> **Торговцы теперь в двух файлах.** При первом запуске старый `traders.yml` делится сам: поставленные торговцы остаются в `traders.yml` (место, моб, товары, действия не меняются), заготовки переезжают в новый `traders-templates.yml`. Копия старого файла сохраняется как `traders.yml.1.3.0.bak`. Названия и подписи торговцев из заготовок становятся ключами вида `{t:trader-preset-farmer}` и показываются на языке `language` из `config.yml` — при смене языка они переводятся. Хотите свои слова? Измените `trader-preset-*` / `trader-sub-*` в `lang/<язык>.yml` или впишите свой текст в `traders.yml` (поставленные торговцы) или `traders-templates.yml` (заготовки).

Кейсы (без сторонних плагинов)
- `/ibcase create <id> <шаблон>` превращает блок, на который вы смотрите, в кейс: сверху название и цена, вокруг частицы. Шаблоны: `daily` (бесплатно раз в день), `common` и `rare` (игровые деньги), `donate` и `legendary` (рубины).
- ПКМ показывает все призы с шансами и кнопки: открыть ключом, за деньги или бесплатно. Ключи — виртуальные (в базе) или предметом: `/ibcase givekey <игрок> <шаблон> [кол-во] [virtual|item]`. `/ibcase keys`, `/ibcase history`.
- Призы: предметы, деньги, привилегии LuckPerms на время (Vip … Ultra, можно переименовать), ключи, магические тотемы, опыт, команды. Привилегия ниже имеющейся перекручивается, а с `lower-rank: compensate` потраченное возвращается. Гарантия через N открытий, дневной лимит, объявления в чат и Discord.
- 7 анимаций — `circle`, `spin`, `beam` (столб света), `quad` (4 сундука вокруг игрока), меню `roulette`, `wheel`, `blind` (выбор карты) — и 7 эффектов частиц: `helix`, `ring`, `vortex`, `beacon`, `sparkle`, `flame`, `none`. В `config.yml` — значение по умолчанию; у каждого кейса в `cases-templates.yml` можно задать свои `animation`, `effect`, `effect-color`, `above` и `hologram` — строка у кейса важнее. У встроенных кейсов анимация и частицы свои. Во время анимации крышка сундука, шалкера или бочки открывается. Приз записывается до анимации и выдаётся при следующем входе, если игрок вышел.
- Магические тотемы со сроком: удачи (+20% за `/sell`), шахтёра, ночи, ветра, хранителя (вещи остаются при смерти). Обычный тотем бессмертия — тоже приз.
- Файлы: `cases-templates.yml` (что внутри, цены, привилегии, тотемы), `cases.yml` (поставленные кейсы). Кейс без блока: `/ibholo create <имя> button case:donate`, `/ibtrader set <id> action case:donate`, `/ibe open <игрок> case:donate`. Кнопка и NPC показывают название кейса на языке сервера.
- Донат-магазин продаёт ключи-предметы от всех кейсов с ключом; тексты магазина и названия ключей — на языке игрока. При первом запуске `shop.yml` обновляется один раз: старая строка ключа по умолчанию выдаёт ключ-предмет (`ibcase givekey %player% donate 1 item`), ключи от других кейсов встают в свободные слоты. Ваши товары и команды не трогаются. Ключ, выпавший из кейса, — виртуальный, и чат так и пишет.

Голограммы
- Фиксированное окно: `box-width`, `box-rows`, внутренние отступы `padding`, `padding-top`, `padding-bottom` — текст переносится внутри, фон больше не прыгает при смене строки. `icon-offset` поднимает или опускает значок сверху. По умолчанию всё 0 и само добавляется в каждый шаблон `holograms-templates.yml`.

Исправления
- Сообщения лотереи называют карту (перенос розыгрыша, `/lottery`, отчёт админу).
- Торговцы и кейсы мира, который ещё не загружен, больше не стираются из файла при сохранении.
- Новые права: `ibeconomy.case.admin` (op), `ibeconomy.case.use` (всем). Новые типы в истории `CASE_OPEN`, `CASE_WIN`, `CASE_REFUND`.
