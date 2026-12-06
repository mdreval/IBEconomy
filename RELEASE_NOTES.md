<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.2.2b" alt="IB Economy"></p>

## IB Economy 1.2.2

**English**

Replace the jar and restart the server. New settings (`mines.auto-pickup`, `hologram.lines` in every privat map) are added to `config.yml` by themselves; your values stay as they are.

[SellAll] sign
- One click sells everything in the inventory at `prices.yml` prices, like `/sell all` (put it next to a mine). Line 2: empty (everything) or one item (`iron_ingot`). Admins create it (`ibeconomy.sign.create.sellall`); works even with the `/sell` command off.

Mine auto-pickup
- In mines everything that drops from a block goes straight into the breaker's inventory, so nobody nearby can take it. What doesn't fit stays on the ground, but only that player can pick it up. Ore experience goes to them too. `mines.auto-pickup` / `auto-pickup-exp` (on by default).

Privates on survival maps
- `hologram.lines` per map picks the hologram lines (`type, owner, size, durability, shield, id`); the survival template shows type, owner, size and ID only. Without durability (`damaged-by: []`) repair and upgrade leave the menu; effects, shield and hidden privates turn off per map with `enabled: false`.

Privat height
- Anarchy privates are now cubes: `height` = (`size` − 1) / 2 — `height` blocks down, the block's own layer, `height` blocks up (2 + 1 + 2 = 5; iron 5x5x5, gold 7x7x7, diamond 11x11x11, emerald 15x15x15, netherite 31x31x31) — the block is hidden underground and raiders dig to it. Survival keeps `height: 0` (full world height). `height` is set per type in `types`; a new height applies to new privates.
- On the first start anarchy types with `height: 0` in your `config.yml` become cubes once. Types with another height are left alone.

Fixes
- Copy mines (`/ibmine create <name> copy`) of any shape now refill at `reset-percent`: only the real blocks of the shape count, not the air around it.
- One-time config upgrade: on the first start `hologram.lines` is added to every map of `private-blocks.maps` that has none (your own map names too), and `config-version: 1` is written at the top of `config.yml`. Nothing else is changed; if you later remove or edit `lines`, they are not brought back.
- Any section or top-level setting removed from `config.yml` by mistake (including those from 1.0) comes back with its defaults at the end of the file on the next start. Before, only sections added since 1.1 came back. Maps removed from `private-blocks.maps` stay removed.
- `durability` and `shield` lines are hidden on a map without durability or with the shield off, even if `hologram.lines` lists them.

New permission: `ibeconomy.sign.create.sellall` (op, part of `ibeconomy.admin`).

**Русский**

Замените jar и перезапустите сервер. Новые настройки (`mines.auto-pickup`, `hologram.lines` в каждой карте приватов) сами допишутся в `config.yml`, ваши значения не меняются.

Табличка [SellAll]
- Один клик продаёт всё из инвентаря по ценам `prices.yml`, как `/sell all` (поставьте у шахты). Строка 2: пусто (всё) или один предмет (`iron_ingot`). Создают админы (`ibeconomy.sign.create.sellall`); работает, даже если команда `/sell` выключена.

Автоподбор в шахтах
- В шахтах всё, что выпало из блока, сразу попадает в инвентарь тому, кто его сломал, — стоящие рядом не заберут. Не влезло — лежит на земле, но поднять может только он. Опыт из руды тоже сразу ему. `mines.auto-pickup` / `auto-pickup-exp` (включено).

Приваты на картах выживания
- `hologram.lines` для каждой карты выбирает строки голограммы (`type, owner, size, durability, shield, id`); в заготовке выживания — только вид, владелец, размер и ID. Без прочности (`damaged-by: []`) починка и улучшение пропадают из меню; эффекты, щит и скрытый приват выключаются для карты через `enabled: false`.

Высота привата
- Приваты анархии теперь кубы: `height` = (`size` − 1) / 2 — `height` блоков вниз, слой самого блока, `height` блоков вверх (2 + 1 + 2 = 5; железный 5x5x5, золотой 7x7x7, алмазный 11x11x11, изумрудный 15x15x15, незеритовый 31x31x31) — блок прячут под землёй, рейдеры докапываются до него. На выживании остаётся `height: 0` (на всю высоту мира). `height` задаётся у каждого вида в `types`; новая высота действует на новые приваты.
- При первом запуске виды анархии с `height: 0` в вашем `config.yml` один раз станут кубами. Виды с другой высотой не трогаются.

Исправления
- Шахты в режиме копии (`/ibmine create <имя> copy`) любой формы теперь обновляются по `reset-percent`: считаются только настоящие блоки фигуры, а не воздух вокруг.
- Разовое обновление конфига: при первом запуске в каждую карту `private-blocks.maps`, где нет `hologram.lines`, дописывается эта строка (в том числе в карты с вашими названиями), а в начало `config.yml` — `config-version: 1`. Больше ничего не меняется; если потом удалить или изменить `lines`, они не вернутся.
- Любой раздел или настройка верхнего уровня, случайно удалённые из `config.yml` (в том числе из 1.0), при следующем запуске возвращаются в конец файла со значениями по умолчанию. Раньше возвращались только разделы, добавленные начиная с 1.1. Удалённые карты из `private-blocks.maps` не возвращаются.
- Строки `durability` и `shield` не показываются на карте без прочности или с выключенным щитом, даже если они есть в `hologram.lines`.

Новое право: `ibeconomy.sign.create.sellall` (op, входит в `ibeconomy.admin`).

## IB Economy 1.2.1

**English**

Replace the jar and restart the server. The `top-rewards` and `private-blocks` sections are added to the end of `config.yml` by themselves; your settings stay.

<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/headers/new-1.2.1.png" alt="New in 1.2.1"></p>

Block privates (WorldGuard 7)
- A player places a private block (crafted iron, gold, diamond, emerald or netherite block: 5x5 … 31x31) and a WorldGuard region with priority 10 appears around it. Only in the worlds you list; every map has its own settings (`private-blocks.maps`): anarchy — raids, survival — a template for fair permanent privates (off).
- Hologram: type, owner, size, durability in hearts, anti-raid status, ID. Shift — a normal block; inside your own private — always a normal block; `/privat toggle`.
- Durability: explosions near the block take 1; at zero the block vanishes (no drop). The block can't be blown up, pushed or taken by a wither. TNT breaks blocks inside (`explosions-break-blocks`).
- Raid: title, sound and message to the owner and members; 2 minutes without removing, repairing or shielding.
- `/privat shield <hours>` — paid anti-raid shield; `/privat hide` — hidden private for rubies; effects inside (invisibility and resistance for rubies, haste, speed, regeneration, night vision for money); repair and upgrade. All money to the treasury.
- Messages on entering and leaving your own private; `/phome [n]` — teleport to your private; `/privat shop` — private blocks for money; click the block — menu.
- Placeholders `%ibeco_privat_count%`, `_limit`, `_raid`, `_here_owner|type|hp|max|shield`.

Startup logo
- The console shows the IB Economy logo in a frame with the version, server, storage, currencies and start time; `startup-banner: false` — one line.

Top rewards of the week and month
- Every 7 days the 3 players who earned the most on each map get 5000 / 3000 / 1000; every 30 days — the top of the month (15000 / 9000 / 3000). Change days, prizes and the number of places in `top-rewards.periods`.
- Paid from the treasury (if it has less, the prize is cut to what is there); `from-treasury: false` — new money.
- Ranked by income from the game (selling, jobs, mobs, ore, daily bonus, lottery, referrals...), not by transfers from other players; `by: balance` — by the balance at the end of the period.
- Every map has its own top; `maps`, `skip-maps`. Winners are announced in chat and Discord; `commands` per place.
- `/toprewards` — periods, prizes and time left; `/toprewards payout <week|month>` — pay out now (admin). Placeholder `%ibeco_toprewards_<period>_left%`.

Treasury
- `/treasury add <amount> [currency] [map]` — admins put money into the treasury (for prizes or tests). Players can't.
- The treasury of a global currency is shown as "the whole server" instead of "-".

New permissions: `ibeconomy.toprewards`, `ibeconomy.privat`, `ibeconomy.privat.home` (everyone); `ibeconomy.toprewards.admin`, `ibeconomy.privat.admin` (op, part of `ibeconomy.admin`); `ibeconomy.privat.unlimited`, `ibeconomy.privat.limit.<n>` (nobody).

**Русский**

Замените jar и перезапустите сервер. Разделы `top-rewards` и `private-blocks` сами допишутся в конец `config.yml`, ваши настройки остаются.

Приваты блоками (WorldGuard 7)
- Игрок ставит блок привата (скрафченный железный, золотой, алмазный, изумрудный или незеритовый блок: 5x5 … 31x31) — вокруг появляется регион WorldGuard с приоритетом 10. Только в указанных мирах; у каждой карты свои настройки (`private-blocks.maps`): анархия — рейды, выживание — заготовка честных вечных приватов (выключена).
- Голограмма: вид, владелец, размер, прочность сердечками, анти-рейд, ID. Shift — обычный блок; внутри своего привата — всегда обычный; `/privat toggle`.
- Прочность: взрывы рядом с блоком снимают 1; на нуле блок пропадает (не выпадает). Блок нельзя взорвать, сдвинуть, сломать визером. Динамит ломает блоки внутри (`explosions-break-blocks`).
- Рейд: надпись, звук и сообщение хозяину и участникам; 2 минуты нельзя снять приват, чинить и включить щит.
- `/privat shield <часы>` — платный анти-рейд щит; `/privat hide` — скрытый приват за рубины; эффекты внутри (невидимость и сопротивление за рубины, спешка, скорость, регенерация, ночное зрение за деньги); починка и улучшение. Все деньги — в казну.
- Сообщения при входе в свой приват и выходе; `/phome [n]` — телепорт в свой приват; `/privat shop` — блоки привата за деньги; клик по блоку — меню.
- Плейсхолдеры `%ibeco_privat_count%`, `_limit`, `_raid`, `_here_owner|type|hp|max|shield`.

Логотип при запуске
- В консоли логотип IB Economy в рамке: версия, сервер, хранилище, валюты, время запуска; `startup-banner: false` — одна строка.

Награды за топ недели и месяца
- Каждые 7 дней 3 игрока, которые больше всех заработали на каждой карте, получают 5000 / 3000 / 1000; каждые 30 дней — топ месяца (15000 / 9000 / 3000). Дни, призы и число мест меняются в `top-rewards.periods`.
- Платится из казны (если там меньше, приз урезается до того, что есть); `from-treasury: false` — новыми деньгами.
- Считается доход из игры (продажа, работа, мобы, руда, ежедневная награда, лотерея, рефералы...), а не переводы от других игроков; `by: balance` — по балансу в конце периода.
- У каждой карты свой топ; `maps`, `skip-maps`. Победители объявляются в чате и Discord; `commands` за каждое место.
- `/toprewards` — периоды, призы и сколько осталось; `/toprewards payout <week|month>` — выдать сейчас (админ). Плейсхолдер `%ibeco_toprewards_<период>_left%`.

Казна
- `/treasury add <сумма> [валюта] [карта]` — админ кладёт деньги в казну (на призы или для тестов). Игроки так не могут.
- Казна общей валюты показывается как «весь сервер», а не «-».

Новые права: `ibeconomy.toprewards`, `ibeconomy.privat`, `ibeconomy.privat.home` (всем); `ibeconomy.toprewards.admin`, `ibeconomy.privat.admin` (op, входят в `ibeconomy.admin`); `ibeconomy.privat.unlimited`, `ibeconomy.privat.limit.<n>` (никому).

## IB Economy 1.2.0

**English**

Replace the jar and restart the server. 13 new sections are added to the end of `config.yml` by themselves; your settings stay. Every feature has `enabled: true/false`. Off by default: earnings, income tax, promo codes. The rest is on but does nothing until you set it up.

<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/headers/new-1.2.0.png" alt="New in 1.2.0"></p>

Seasons and hall of fame
- `/ibeconomy reset <currency> <map> <amount>` now first backs up all balances and saves the map's top as a season.
- `/halloffame <map> [season]` or `/baltop <map> season [n]`; placeholders `%ibeco_season_<map>%`, `%ibeco_hof_<map>_<place>_name|value%`.

Money between maps
- `/mapmoney [<from>] <to> <amount>` along routes from `map-transfer.routes` with `fee-percent` (to the treasury).
- `no-return: true` — after Anarchy → Survival the player can never move Survival → Anarchy; `once`, `min`, `daily-limit`.

Region shop (WorldGuard 7)
- `/realty add <region> sale <price>` or `rent <price> <days>`; the price is in the money of the region's map.
- Players: `/realty` menu, `/realty list` with [Buy]/[Rent] buttons, `buy`, `rent`, `extend`, `my`, `info`, `sell` (back for `sell-back-percent`), `tp`.
- The buyer becomes the WorldGuard owner; rent ends by itself with a reminder `warn-hours` before; `max-owned`.

Earnings, mines, income tax
- `earnings`: money for mobs and ore, paid once a minute; no money for spawner/egg mobs, placed blocks, silk touch, creative; `hourly-cap`; off on Survival by default.
- `/ibmine` (admins only): select with the `/ibmine wand` axe, the WorldEdit axe or `pos1`/`pos2`; `/ibmine create hub` — mixed ore from `mines.default-blocks`, `/ibmine create iron iron_ore` — one ore only, `/ibmine create hub copy` — remembers a hand-built mine block by block; refills by timer or by % dug out; players inside are lifted to the top; `mines.yml`.
- `income-tax`: a percent of chosen income types to the treasury.

Community
- `/goal` — server goals with progress bars, commands and a broadcast when reached; admins start them in game: `/goal create <id> <amount> [name]`, `/goal addcmd <id> <command>`, `/goal delete <id>`.
- `/referral <player>` — both get a reward after `required-minutes`; not from the same IP.
- `/insurance buy <days>` — no (or less) money loss on death.
- `/lend <player> <amount> <percent> <days>` — loans between players; overdue debts are collected automatically; `max-active-per-borrower`.
- Alt protection: transfers, trades and loans between accounts from one IP — `notify` admins or `block`.
- `/promo <code>` — ready, off by default.

Bedrock
- With Geyser + Floodgate every plugin menu becomes a form with buttons.

New permissions: `ibeconomy.halloffame`, `mapmoney`, `realty`, `realty.tp`, `earn`, `goal`, `referral`, `insurance`, `lend`, `promo` (everyone); `realty.admin`, `mine.admin`, `goal.admin` (op); `earn.vip`, `alts.bypass`, `realty.unlimited`, `referral.late` (nobody).

**Русский**

Замените jar и перезапустите сервер. 13 новых разделов сами допишутся в конец `config.yml`, ваши настройки остаются. У каждой функции есть `enabled: true/false`. Выключены по умолчанию: заработок, подоходный налог, промокоды. Остальное включено, но ничего не делает, пока не настроите.

Сезоны и зал славы
- `/ibeconomy reset <валюта> <карта> <сумма>` теперь сначала делает резервную копию всех балансов и сохраняет топ карты как сезон.
- `/halloffame <карта> [сезон]` или `/baltop <карта> season [n]`; плейсхолдеры `%ibeco_season_<карта>%`, `%ibeco_hof_<карта>_<место>_name|value%`.

Деньги между картами
- `/mapmoney [<откуда>] <куда> <сумма>` по маршрутам из `map-transfer.routes` с `fee-percent` (в казну).
- `no-return: true` — после Anarchy → Survival перевести Survival → Anarchy уже нельзя; `once`, `min`, `daily-limit`.

Магазин регионов (WorldGuard 7)
- `/realty add <регион> sale <цена>` или `rent <цена> <дни>`; цена — в деньгах карты региона.
- Игрокам: меню `/realty`, `/realty list` с кнопками [Купить]/[Арендовать], `buy`, `rent`, `extend`, `my`, `info`, `sell` (обратно за `sell-back-percent`), `tp`.
- Покупатель становится владельцем в WorldGuard; аренда кончается сама, за `warn-hours` приходит напоминание; `max-owned`.

Заработок, шахты, подоходный налог
- `earnings`: деньги за мобов и руду раз в минуту; не платят мобы со спавнеров и яиц, поставленные блоки, шёлковое касание, творческий режим; `hourly-cap`; на Survival по умолчанию выключено.
- `/ibmine` (только админы): выделение топориком `/ibmine wand`, топориком WorldEdit или `pos1`/`pos2`; `/ibmine create hub` — смешанная руда из `mines.default-blocks`, `/ibmine create iron iron_ore` — только одна руда, `/ibmine create hub copy` — запоминает шахту, построенную руками, блок в блок; обновление по таймеру или по % выкопанного; игроков внутри поднимает наверх; `mines.yml`.
- `income-tax`: процент с выбранных доходов в казну.

Сообщество
- `/goal` — цели сервера с полосками прогресса, командами и объявлением при наборе; админ запускает их в игре: `/goal create <id> <сумма> [название]`, `/goal addcmd <id> <команда>`, `/goal delete <id>`.
- `/referral <игрок>` — после `required-minutes` награду получают оба; не с одного IP.
- `/insurance buy <дни>` — без потери денег при смерти (или с меньшей).
- `/lend <игрок> <сумма> <процент> <дни>` — займы между игроками; просрочка списывается сама; `max-active-per-borrower`.
- Защита от твинков: переводы, обмены и займы между аккаунтами с одного IP — `notify` админам или `block`.
- `/promo <код>` — готово, выключено по умолчанию.

Bedrock
- С Geyser + Floodgate каждое меню плагина становится формой с кнопками.

Новые права: `ibeconomy.halloffame`, `mapmoney`, `realty`, `realty.tp`, `earn`, `goal`, `referral`, `insurance`, `lend`, `promo` (всем); `realty.admin`, `mine.admin`, `goal.admin` (op); `earn.vip`, `alts.bypass`, `realty.unlimited`, `referral.late` (никому).

## IB Economy 1.1.5

**English**

Replace the jar and restart the server. The new `join-message` section is added to `config.yml` automatically and is **on**.

Join greeting
- When a player joins (with AuthMe — after `/login`) they see their head drawn with blocks and next to it: money on every map, rubies and other global currencies, bank savings, place in the top, an unpaid loan, the daily reward and buttons **[Bank] [Daily] [History]**.
- The hub has no money, so it is skipped: `hide-maps: [hub, lobby, spawn]`. `maps` chooses maps by hand, `hide-empty-maps: true` skips maps where the player has nothing.
- All 10 languages; the text follows `language`.
- The head comes from mc-heads.net by name (`head.url`); Steve's face if it can't be loaded; `head.enabled: false` — text only.
- `/ibeconomy welcome [player]` shows the greeting without rejoining.

Daily reward
- In the hub `/daily` shows map buttons and the player picks where the reward goes; `/daily <map>` sends it straight there. Before, a reward taken in the hub landed on the hub. Settings: `daily.hub-maps` (default `hub, lobby, spawn`), `daily.reward-maps` (empty — every map from `world-groups`), `daily.choose-map`. They are added to `config.yml` by themselves.

<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/screenshots/37-daily-map-choice.png" alt="In the hub /daily asks which map gets the reward" width="640"></p>

<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/screenshots/36-join-greeting.png?v=2" alt="Join greeting" width="640"></p>

New placeholders
- `%ibeco_balances%` / `%ibeco_balances_<currency>%` — money on every map in one line (`Survival: $12,450 · Anarchy: $3,120`), without `hide-maps`. Works even with `join-message.enabled: false`.
- `%ibeco_bank%` / `%ibeco_bank_<map>%` — bank savings.

Using CMI?
CMI greets players too (`Motd: welcomeMessage` in `plugins/CMI/config.yml`); on startup IB Economy reminds you about it in the console. Keep one greeting:
- ours — set `Motd: none` in CMI's `config.yml` and run `/cmi reload`; if `joinServer` in `plugins/CMI/Settings/EventCommands.yml` runs `cmi ctext ...`, set `Enabled: false` there too;
- CMI's — set `join-message.enabled: false` and put IB Economy placeholders into `welcomeMessage` in `plugins/CMI/CustomText.yml`:

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

**Русский**

Замените jar и перезапустите сервер. Новый раздел `join-message` сам допишется в `config.yml` и будет **включён**.

Приветствие при входе
- Когда игрок заходит (с AuthMe — после `/login`), он видит свою голову из квадратиков и рядом: деньги на каждой карте, рубины и другие общие валюты, вклад в банке, место в топе, непогашенный кредит, награду дня и кнопки **[Банк] [Награда] [История]**.
- В хабе денег нет, поэтому он не показывается: `hide-maps: [hub, lobby, spawn]`. `maps` — выбрать карты вручную, `hide-empty-maps: true` — не показывать карты, где у игрока ничего нет.
- Все 10 языков; текст — на языке из `language`.
- Голова берётся с mc-heads.net по нику (`head.url`); если не загрузилась — лицо Стива; `head.enabled: false` — только текст.
- `/ibeconomy welcome [игрок]` показывает приветствие без перезахода.

Награда дня
- В хабе `/daily` показывает кнопки с картами, и игрок выбирает, куда получить награду; `/daily <карта>` — сразу на карту. Раньше награда, взятая в хабе, падала на хаб. Настройки: `daily.hub-maps` (по умолчанию `hub, lobby, spawn`), `daily.reward-maps` (пусто — все карты из `world-groups`), `daily.choose-map`. Они сами допишутся в `config.yml`.

<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/screenshots/37-daily-map-choice.png" alt="В хабе /daily спрашивает, на какую карту получить награду" width="640"></p>

Новые плейсхолдеры
- `%ibeco_balances%` / `%ibeco_balances_<валюта>%` — деньги на всех картах одной строкой (`Выживание: $12,450 · Анархия: $3,120`), без `hide-maps`. Работает и при `join-message.enabled: false`.
- `%ibeco_bank%` / `%ibeco_bank_<карта>%` — вклад в банке.

Стоит CMI?
CMI тоже приветствует игроков (`Motd: welcomeMessage` в `plugins/CMI/config.yml`); при запуске IB Economy напомнит об этом в консоли. Оставьте одно приветствие:
- наше — в `config.yml` CMI поставьте `Motd: none` и выполните `/cmi reload`; если `joinServer` в `plugins/CMI/Settings/EventCommands.yml` выполняет `cmi ctext ...`, поставьте там тоже `Enabled: false`;
- от CMI — поставьте `join-message.enabled: false` и вставьте плейсхолдеры IB Economy в `welcomeMessage` в `plugins/CMI/CustomText.yml`:

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## IB Economy 1.1.4

**English**

Replace the jar and restart the server. `config.yml` is updated by itself: in `update-check` the old `interval-hours` becomes `interval-seconds` and `github-fallback` is added; your other settings stay.

Update check
- Spigot is now asked the same way other plugins do it. In 1.1.2–1.1.3 the request could fail silently on some server cores (for example Youer), so no "new version" notice appeared.
- If Spigot does not answer, GitHub Releases is checked (`github-fallback: true`); the [Download] button then leads to GitHub. `source: spigot` or `source: github` uses only one of them.
- If a check fails, the console gets the reason once (HTTP code or error), and one line when the check works again.
- `/ibeconomy update` — check right now and see the answer in chat or the console. Works even with `enabled: false`. Admins only (`ibeconomy.admin`).
- The interval is now in seconds: `interval-seconds` (at least 60) — `600` = 10 minutes, `1800` = 30 minutes, `3600` = 1 hour (default), `10800` = 3 hours. An old `interval-hours: 12` becomes `3600`, other values are converted exactly.
- The check is on by default, even if the `update-check` section is missing from `config.yml`.

Admin menu
- A player's balances (`/ibeconomy menu` → player) have a **← Back** button to the player list.
- The operation history opened from there has a Back button to that player's balances.

Texts
- `/ibeconomy` help lists `/ibeconomy update` in all 10 languages; old `lang/*.yml` files are updated automatically.

**Русский**

Замените jar и перезапустите сервер. `config.yml` обновится сам: в `update-check` старое `interval-hours` станет `interval-seconds` и добавится `github-fallback`; остальные ваши настройки останутся.

Проверка обновлений
- Spigot теперь опрашивается так же, как это делают другие плагины. В 1.1.2–1.1.3 на некоторых ядрах (например, Youer) запрос мог молча не проходить, и сообщение о новой версии не появлялось.
- Если Spigot не ответил, проверяется GitHub Releases (`github-fallback: true`); кнопка [Скачать] тогда ведёт на GitHub. `source: spigot` или `source: github` — только один источник.
- Если проверка не удалась, причина (код ответа или ошибка) один раз пишется в консоль, а когда проверка снова работает — одна строка об этом.
- `/ibeconomy update` — проверить прямо сейчас и увидеть ответ в чате или консоли. Работает даже при `enabled: false`. Только для админов (`ibeconomy.admin`).
- Интервал теперь в секундах: `interval-seconds` (минимум 60) — `600` = 10 минут, `1800` = 30 минут, `3600` = 1 час (по умолчанию), `10800` = 3 часа. Старое `interval-hours: 12` станет `3600`, другие значения пересчитываются точно.
- Проверка включена сразу, даже если раздела `update-check` нет в `config.yml`.

Меню админа
- В балансах игрока (`/ibeconomy menu` → игрок) есть кнопка **← Назад** к списку игроков.
- В истории операций, открытой оттуда, есть кнопка «Назад» к балансам этого игрока.

Тексты
- В подсказке `/ibeconomy` есть `/ibeconomy update` на всех 10 языках; старые файлы `lang/*.yml` обновляются сами.

## IB Economy 1.1.3

**English**

Replace the jar and restart the server. Nothing to change in config.yml.

Holograms
- No limit on holograms any more. Creating a hologram with a name that was already used moved the old hologram instead of adding a new one, so it looked like only three holograms could exist. Now a taken name leaves the old hologram alone and suggests a free name.
- The name is optional: `/ibholo create top`, `/ibholo create day anarchy` — the name is given automatically (`top-1`, `top-2`, `day-1`...). `/ibholo create <name> <type>` still works.
- Holograms are refreshed reliably every minute (`holograms.refresh-minutes`). On some server cores the hologram was not found again after it was spawned, so the text stayed the same until a restart; holograms are now tracked directly and duplicates are removed.
- Identical holograms (same type, currency and map) share one database query per refresh.
- The `/ibholo` hint in old `lang/*.yml` files is updated automatically.

Documentation
- New Spigot layout: section headers, commands, permissions and placeholders in code boxes, screenshots in pairs.
- Compact Discord screenshots; the banner shows the version next to the title.

**Русский**

Замените jar и перезапустите сервер. В config.yml ничего менять не нужно.

Голограммы
- Ограничения на количество голограмм больше нет. Голограмма с уже занятым именем переносила старую вместо того, чтобы добавить новую, поэтому казалось, что голограмм может быть только три. Теперь занятое имя старую голограмму не трогает, а плагин предлагает свободное имя.
- Имя можно не писать: `/ibholo create top`, `/ibholo create day anarchy` — имя даётся само (`top-1`, `top-2`, `day-1`...). `/ibholo create <имя> <тип>` тоже работает.
- Голограммы надёжно обновляются каждую минуту (`holograms.refresh-minutes`). На некоторых ядрах плагин не находил голограмму после её появления, и текст не менялся до перезапуска; теперь голограммы отслеживаются напрямую, а дубли убираются.
- Одинаковые голограммы (тот же вид, валюта и карта) делают один запрос к базе за обновление.
- Подсказка `/ibholo` в старых файлах `lang/*.yml` обновляется сама.

Документация
- Новое оформление страницы Spigot: заголовки разделов, команды, права и плейсхолдеры в блоках кода, скриншоты парами.
- Компактные скриншоты Discord; на баннере версия рядом с названием.

## IB Economy 1.1.2

**English**

Replace the jar and restart the server (a full restart, not /reload). The new sections are appended to the end of your `config.yml` automatically; new texts are added to `lang/*.yml`.

Trading
- **Safe trade** (`trade`, on): `/trade <player>` sends a request with [Accept] / [Decline] buttons. A shared window: each player puts items and money into their own half. Any change clears both confirmations; the trade runs only when both have confirmed. Closing the window, leaving or a server stop returns everyone's own items. The same protections as `/pay` apply to money (alt protection, overdue loan, daily limit).
- **Shop signs in EssentialsX style** (`signs`, on): `[Buy]` and `[Sell]` — server shop without a chest (admins); `[Trade]` — a player shop on a chest or barrel: right click buys, left click sells to the owner, the owner gets the money. `hand` on the 3rd line takes the item from your hand with enchantments and name. Someone else's shop chest can't be opened, broken, blown up or emptied by a hopper.
- **`/pay` head menu** (`pay-menu`, on): `/pay` without arguments opens the heads of online players → amount buttons or your own amount in chat → confirmation. `/pay <player> <amount>` works as before.
- **Floating `/sell` prices** (`sell.floating`, off): the more of an item is sold, the lower its price (down to `min-percent`); the price recovers every hour. `/worth` shows the current price.

Donations
- **Website top-up** (`donations`, on): the site (Tebex, EasyDonate, your own store) sells only the donation currency and runs `ibtopup <player> <amount> [payment-id]` from the console. Only the console/RCON can run it (`console-only: true`; `ibeconomy.topup` is given to nobody, not even OPs). The payment id protects against double delivery. Optional bonus by amount, a chat announcement and a Discord notice. Ranks and kits are then bought in-game in `/donateshop`.

Tops and statistics
- **Top holograms** (`holograms`, on): `/ibholo create <name> top|week|day [currency] [map]` — the richest players, top earners this week or today. Built in (TextDisplay), no hologram plugin needed; refreshed every minute; `set`, `delete`, `move`, `list`, `refresh`. Also `/ibe holo`. A hologram can show any map, not only the one it stands on: `/ibholo create anarchy_top top anarchy` in the hub shows the Anarchy top; `/ibholo set <name> map <map>` changes it later.
- **Public top page** (`public-top`, on, port 8156): a separate page for players with all-time, weekly and daily tops, currency and map tabs, player heads. Works on its own, without the admin panel; open the port at your host to share the link.
- **Charts in the web panel**: the Stats page shows charts for a day, a week, a month and half a year — money on the server, money created and destroyed, and operations by type (instead of tables). `stats.keep-days` is now 200.
- **Update check** (`update-check`, on): on startup and every 12 hours the console is told when a new version is out; admins (`ibeconomy.update.notify`, OPs) get a message with a [Download] button on join. Nothing is installed automatically.

Import
- **Import from CMI, XConomy and TheNewEconomy**: `/ibe import cmi|xconomy|tne [currency] [map]` reads their SQLite database (the table is found automatically, several worlds are summed). For MySQL/H2, `/ibe import vault <plugin>` while the old plugin is installed.

Documentation
- New screenshots: `/trade` request and window, `[Buy]` and `[Trade]` signs, top holograms (all-time, week, day). New banner with version 1.1.2.

**Русский**

Замените jar и перезапустите сервер (полный перезапуск, не /reload). Новые разделы автоматически дописываются в конец `config.yml`, новые тексты — в `lang/*.yml`.

Торговля
- **Безопасный обмен** (`trade`, вкл): `/trade <игрок>` — запрос с кнопками [Принять] / [Отклонить]. Общее окно: каждый кладёт вещи и деньги в свою половину. Любое изменение снимает оба подтверждения; обмен проходит, только когда подтвердили оба. Закрыли окно, вышли или сервер выключился — каждому возвращаются его вещи. На деньги действуют те же защиты, что и на `/pay` (твинки, просроченный кредит, лимит в сутки).
- **Таблички магазина как в EssentialsX** (`signs`, вкл): `[Buy]` и `[Sell]` — серверный магазин без сундука (админы); `[Trade]` — магазин игрока на сундуке или бочке: ПКМ — купить, ЛКМ — продать владельцу, деньги получает владелец. `hand` в 3-й строке — предмет из руки с чарами и названием. Чужой сундук магазина нельзя открыть, сломать, взорвать или опустошить воронкой.
- **Меню `/pay` с головами** (`pay-menu`, вкл): `/pay` без аргументов — головы игроков онлайн → кнопки сумм или своя сумма в чат → подтверждение. `/pay <игрок> <сумма>` работает как раньше.
- **Плавающие цены `/sell`** (`sell.floating`, выкл): чем больше продают предмет, тем ниже цена (до `min-percent`); каждый час цена восстанавливается. `/worth` показывает текущую цену.

Донат
- **Пополнение с сайта** (`donations`, вкл): сайт (Tebex, EasyDonate, свой магазин) продаёт только донат-валюту и выполняет из консоли `ibtopup <игрок> <сумма> [номер-платежа]`. Выполнить её может только консоль/RCON (`console-only: true`; право `ibeconomy.topup` нет ни у кого, даже у OP). Номер платежа защищает от двойной выдачи. Можно включить бонус от суммы и объявление в чат; в Discord приходит уведомление. Ранги и наборы игрок покупает уже в игре в `/donateshop`.

Топы и статистика
- **Голограммы топа** (`holograms`, вкл): `/ibholo create <имя> top|week|day [валюта] [карта]` — самые богатые, кто больше заработал за неделю или за день. Встроенные (TextDisplay), плагин голограмм не нужен; обновляются раз в минуту; `set`, `delete`, `move`, `list`, `refresh`. Также `/ibe holo`. Голограмма может показывать любую карту, а не только ту, где стоит: `/ibholo create anarchy_top top anarchy` в хабе покажет топ анархии; `/ibholo set <имя> map <карта>` меняет карту потом.
- **Публичная страница топа** (`public-top`, вкл, порт 8156): отдельная страница для игроков — топ за всё время, неделю и день, вкладки валют и карт, головы игроков. Работает сама по себе, без админ-панели; чтобы дать ссылку, откройте порт у хостинга.
- **Графики в веб-панели**: на странице статистики графики за день, неделю, месяц и полгода — деньги на сервере, создано и уничтожено, операции по видам (вместо таблиц). `stats.keep-days` теперь 200.
- **Проверка обновлений** (`update-check`, вкл): при запуске и раз в 12 часов в консоль пишется, что вышла новая версия; админам (`ibeconomy.update.notify`, OP) при входе приходит сообщение с кнопкой [Скачать]. Ничего не ставится само.

Импорт
- **Импорт из CMI, XConomy и TheNewEconomy**: `/ibe import cmi|xconomy|tne [валюта] [карта]` читает их базу SQLite (таблица находится сама, балансы нескольких миров складываются). Для MySQL/H2 — `/ibe import vault <плагин>`, пока старый плагин установлен.

Документация
- Новые скриншоты: запрос и окно `/trade`, таблички `[Buy]` и `[Trade]`, голограммы топа (за всё время, неделю, день). Новый баннер с версией 1.1.2.

## IB Economy 1.1.1

**English**

Discord
- The Discord bot (DiscordSRV) answered every command twice — fixed.
- `!top` shows which map the top is for and accepts a map: `!top survival`, `!top dollars anarchy`.
- `discord-bot.top-map` takes several maps (`[virus, anarchy, survival]`, `"virus, anarchy"`) or `all`; new `top-size`. Long answers are split to fit Discord's limit.

Startup and compatibility
- Plugins that check the Vault economy when they start (DeluxeCombat bounties, shops, auctions, GlobalMarketPlus, BetterRTP, DeluxeMenus...) no longer report "missing Vault/Economy plugin": IB Economy now starts before them.
- Command names taken by CMI after startup (for example `/worth`) are taken back a few seconds later when `commands.override-other-plugins: true`.
- Language files from an older version are updated on startup: new texts are added to `lang/*.yml`, and a text that misses a new placeholder (for example `%id%` in the history) is replaced. Your other edits stay.

Fixes and convenience
- `ibeconomy.top.exempt` changed in LuckPerms applies to online players within a minute, without a rejoin. `/ibe unhide <player>` warns when the player still has the permission (for example through `*`).
- `/eco undo <player>` shows the player's latest operations; every line in `/eco history` is clickable and puts `/eco undo <number>` into the chat.
- Term deposits: the number is shown when a deposit is opened; `/termdeposit` lists deposits with a [Close early] button; Tab suggests your deposit numbers.
- Lottery: with too few players the admin and the ticket holders are told that the pot is carried over (it used to say "drawn"); the time to the first draw is shown correctly.
- Operation names in `/eco stats` and the history are written in one style (capital letter) in all 10 languages.

Documentation
- New screenshots: Discord notifications and bot, `!top` for several maps, economy statistics, clickable history, transfer confirmation, donation shop, personal banknote, term deposits, loans, lottery, daily reward and `/sell`.

**Русский**

Discord
- Бот Discord (DiscordSRV) отвечал на каждую команду дважды — исправлено.
- `!top` пишет, по какой карте топ, и принимает карту: `!top survival`, `!top dollars anarchy`.
- `discord-bot.top-map` принимает несколько карт (`[virus, anarchy, survival]`, `"virus, anarchy"`) или `all`; новый `top-size`. Длинные ответы делятся под лимит Discord.

Запуск и совместимость
- Плагины, которые при запуске проверяют экономику в Vault (награды DeluxeCombat, магазины, аукционы, GlobalMarketPlus, BetterRTP, DeluxeMenus...), больше не пишут «missing Vault/Economy plugin»: IB Economy теперь запускается раньше них.
- Имена команд, которые CMI занимает уже после запуска (например, `/worth`), возвращаются через несколько секунд при `commands.override-other-plugins: true`.
- Языковые файлы от старой версии обновляются при запуске: новые тексты дописываются в `lang/*.yml`, а текст без нового плейсхолдера (например, `%id%` в истории) заменяется. Остальные ваши правки остаются.

Исправления и удобство
- Изменение права `ibeconomy.top.exempt` в LuckPerms применяется к игрокам онлайн в течение минуты, без перезахода. `/ibe unhide <игрок>` предупреждает, если право у игрока всё ещё есть (например, через `*`).
- `/eco undo <игрок>` показывает последние операции игрока; каждая строка `/eco history` кликабельна и подставляет `/eco undo <номер>` в чат.
- Срочные вклады: номер показывается при открытии; `/termdeposit` выводит вклады с кнопкой [Закрыть досрочно]; Tab подсказывает номера своих вкладов.
- Лотерея: если участников мало, админу и владельцам билетов сообщается, что банк перенесён (раньше писалось «разыграно»); время до первого розыгрыша показывается правильно.
- Названия операций в `/eco stats` и истории написаны в одном стиле (с большой буквы) на всех 10 языках.

Документация
- Новые скриншоты: уведомления и бот Discord, `!top` по нескольким картам, статистика экономики, кликабельная история, подтверждение перевода, донат-магазин, именной чек, срочные вклады, кредиты, лотерея, ежедневная награда и `/sell`.

## IB Economy 1.1.0

**English**

Every new feature has its own section in `config.yml` with `enabled: true/false`. After the update the new sections are appended to the end of your `config.yml` automatically; your settings and comments are not touched.

Finance
- **Server treasury** (`treasury`, on): transfer tax, exchange fee, taxes, lottery and bounty fees, death losses and shop purchases go to the treasury instead of vanishing. `/treasury`, `/treasury give|take`.
- **Loans** (`loans`): `/loan take|repay`, interest, term, limits by bank level, minimum playtime, one-time overdue fine, transfer block and automatic collection while overdue; can be paid from the treasury.
- **Term deposits** (`term-deposits`): `/termdeposit open <plan> <amount>`, plans with days, interest and limits; early close returns the money without interest.
- **Wealth tax** (`wealth-tax`) and **inactivity tax** (`inactive-tax`) against inflation.
- **Undo** (`undo`, on): `/eco undo <id>`; every history line now starts with `#id`. A transfer is returned to the sender; an operation cannot be undone twice.
- **Economy statistics** (`stats`, on): `/eco stats [days]` and a Stats page in the web panel — total money, money created and removed by type, daily snapshots.

Game mechanics
- **Money loss on death** (`death-loss`): per map, PvP only or any death, to the killer, as a banknote or to the treasury.
- **Bounties** (`bounty`): `/bounty set <player> <amount>`, menu, expiry with refund.
- **Daily reward** (`daily`, on): `/daily` with a streak bonus and multipliers by permission.
- **Lottery** (`lottery`): tickets, a pot per map, automatic draws.
- **Coin flip** (`coinflip`, off by default): a challenge with clickable Accept/Deny.

Trade
- **Selling items** (`sell`): `/sell hand|all|<item>`, `/worth`; prices in `prices.yml` with their own prices per map; daily earning limit; no selling in creative.
- **Donation shop** (`donation-shop`): `/donateshop`, a menu from `shop.yml`, console commands after payment, once-only items.
- **Recurring payments** (`subscriptions`): charge players with a permission every N days — for example claim rent by the number of claims (PlaceholderAPI) or a VIP fee; commands on success and on failure.
- **Personal banknotes**: `/withdraw <amount> [currency] <player>` — only that player can cash it (`banknotes.personal`).
- **Physical coins** (`coins`, off by default): `/coins withdraw|deposit`, right-click to deposit, an issue ledger per map against duplicated coins.

Integrations and convenience
- **Clan or town bank** (`clans`): `/clanbank`, works with any clan plugin through PlaceholderAPI (SimpleClans, Towny...), optional member fee.
- **Discord bot commands** (`discord-bot`): `!balance` and `!top` through DiscordSRV.
- **NPCs and holograms**: `/ibe open <player> <top|history|bank|shop|command...>` from the console.
- **Map names per language**: `group-names: {survival_group: {en: Survival, ru: Выживание}}`.
- **Notifications** (`notifications`, on): ActionBar `+500$` and a coin sound on income.
- **Daily transfer limit** (`pay-limit`) per currency, bypass `ibeconomy.bypass.paylimit`.
- **Networks**: `network.run-global-tasks` — taxes, lottery and deposits run on one server only.

New placeholders: `treasury`, `loan_debt|due|overdue`, `terms_count|total`, `bounty`, `daily_streak|ready|next`, `lottery_pot|tickets|next`, `clan_name|balance`, `pay_left`. New permissions with defaults for players, OP and nobody — see the documentation; all admin permissions are part of `ibeconomy.admin`. All texts are translated into 10 languages.

**Русский**

У каждой новой функции свой раздел в `config.yml` со строкой `enabled: true/false`. После обновления новые разделы дописываются в конец вашего `config.yml` автоматически; ваши настройки и комментарии не трогаются.

Финансы
- **Казна сервера** (`treasury`, вкл.): налог с переводов, комиссия обмена, налоги, взносы лотереи и наград, потери при смерти и покупки в магазине идут в казну, а не исчезают. `/treasury`, `/treasury give|take`.
- **Кредиты** (`loans`): `/loan take|repay`, проценты, срок, лимит по уровню банка, минимум наигранного времени, разовый штраф за просрочку, запрет переводов и автосписание при просрочке; можно выдавать из казны.
- **Срочные вклады** (`term-deposits`): `/termdeposit open <план> <сумма>`, планы со сроком, процентом и лимитами; досрочное закрытие возвращает деньги без процентов.
- **Налог на богатство** (`wealth-tax`) и **налог за неактивность** (`inactive-tax`) против инфляции.
- **Отмена операций** (`undo`, вкл.): `/eco undo <номер>`; каждая строка истории теперь начинается с `#номера`. Перевод возвращается отправителю; дважды отменить нельзя.
- **Статистика экономики** (`stats`, вкл.): `/eco stats [дни]` и страница «Статистика» в веб-панели — сколько денег всего, сколько создано и изъято по типам, снимки по дням.

Игровые механики
- **Потеря денег при смерти** (`death-loss`): по картам, только PvP или любая смерть, убийце, чеком или в казну.
- **Награды за голову** (`bounty`): `/bounty set <игрок> <сумма>`, меню, истечение срока с возвратом.
- **Ежедневная награда** (`daily`, вкл.): `/daily` с бонусом за серию и множителями по правам.
- **Лотерея** (`lottery`): билеты, банк на каждой карте, автоматический розыгрыш.
- **Монетка** (`coinflip`, по умолчанию выкл.): вызов с кнопками «Принять/Отказать».

Торговля
- **Продажа предметов** (`sell`): `/sell hand|all|<предмет>`, `/worth`; цены в `prices.yml`, на картах можно свои; лимит заработка в сутки; в творческом режиме продавать нельзя.
- **Донат-магазин** (`donation-shop`): `/donateshop`, меню из `shop.yml`, команды консоли после оплаты, товары «один раз».
- **Регулярные платежи** (`subscriptions`): списание с игроков с правом раз в N дней — например, аренда привата по числу приватов (PlaceholderAPI) или взнос VIP; команды при успехе и при неуплате.
- **Именные чеки**: `/withdraw <сумма> [валюта] <игрок>` — обналичить может только этот игрок (`banknotes.personal`).
- **Физические монеты** (`coins`, по умолчанию выкл.): `/coins withdraw|deposit`, сдача ПКМ, учёт выпуска на каждой карте против дюпа.

Интеграции и удобство
- **Казна клана или города** (`clans`): `/clanbank`, работает с любым плагином кланов через PlaceholderAPI (SimpleClans, Towny...), взносы участников по желанию.
- **Команды бота Discord** (`discord-bot`): `!balance` и `!top` через DiscordSRV.
- **NPC и голограммы**: `/ibe open <игрок> <top|history|bank|shop|команда...>` из консоли.
- **Названия карт на разных языках**: `group-names: {survival_group: {en: Survival, ru: Выживание}}`.
- **Уведомления** (`notifications`, вкл.): ActionBar `+500$` и звук монетки при поступлении денег.
- **Лимит переводов в сутки** (`pay-limit`) по валютам, обход — `ibeconomy.bypass.paylimit`.
- **Сети серверов**: `network.run-global-tasks` — налоги, лотерея и вклады считаются только на одном сервере.

Новые плейсхолдеры: `treasury`, `loan_debt|due|overdue`, `terms_count|total`, `bounty`, `daily_streak|ready|next`, `lottery_pot|tickets|next`, `clan_name|balance`, `pay_left`. Новые права с правильными значениями по умолчанию для игроков, OP и «никому» — см. документацию; все админские права входят в `ibeconomy.admin`. Все тексты переведены на 10 языков.

## IB Economy 1.0.0

**English**

First release.

- Several currencies, each in its own file in `currencies/`, with its own command, limits, tax and cooldown.
- Balances per map (world groups) or one per server, chosen per currency.
- Vault and VaultUnlocked; market transfers are credited on the sender's map.
- Compatibility mode: `economy-provider: ibeconomy | auto | CMI | Essentials | ...`.
- Playtime reward, bank with levels and interest, banknotes, currency exchange, shared accounts.
- Pay confirmation, `/pay *`, payment requests with clickable buttons, menus for top, bank, history and admins.
- Anomaly protection with optional freeze, CSV backups and restore, Discord webhook, read-only web panel.
- Import from EasyEco, EssentialsX, PlayerPoints and any Vault economy.
- 10 languages; per-player language from the game client.
- Server networks (BungeeCord, Velocity, Waterfall): `network.enabled: true` + shared MySQL, sync through the database or Redis. Off by default.
- Playtime reward per map: `disabled-maps` and `maps` for each reward.
- Balanced economy: modest bank interest by default, no interest for AFK players, and alt protection (`pay.min-playtime-minutes`: money can be given away only after an hour of play).
- Money stays on its map: banknotes can be cashed in only on the map where they were written (`banknotes.same-map-only`).
- Spigot, Bukkit, Paper, Purpur, Folia, Youer. Minecraft 1.21.x and 26.x (every build is started on Paper 1.21.11 and the latest Paper 26.x in GitHub Actions). Java 21+.

**Русский**

Первый выпуск.

- Несколько валют, каждая в своём файле в `currencies/`, со своей командой, лимитами, налогом и задержкой.
- Балансы по картам (группам миров) или один на сервер — выбирается для каждой валюты.
- Vault и VaultUnlocked; переводы через рынок зачисляются на карту отправителя.
- Режим совместимости: `economy-provider: ibeconomy | auto | CMI | Essentials | ...`.
- Награда за время в игре, банк с уровнями и процентами, чеки, обмен валют, общие счета.
- Подтверждение перевода, `/pay *`, запросы оплаты с кнопками, меню топа, банка, истории и админа.
- Защита от аномалий с заморозкой, резервные копии CSV и восстановление, Discord webhook, веб-панель для просмотра.
- Импорт из EasyEco, EssentialsX, PlayerPoints и любой экономики Vault.
- 10 языков; язык каждого игрока по его клиенту.
- Сети серверов (BungeeCord, Velocity, Waterfall): `network.enabled: true` + общий MySQL, синхронизация через базу или Redis. По умолчанию выключено.
- Награда за онлайн по картам: `disabled-maps` и `maps` у каждой награды.
- Сбалансированная экономика: скромные проценты банка по умолчанию, AFK-игрокам проценты не идут, защита от твинков (`pay.min-playtime-minutes`: отдавать деньги можно только после часа игры).
- Деньги не уходят со своей карты: чек обналичивается только на той карте, где выписан (`banknotes.same-map-only`).
- Spigot, Bukkit, Paper, Purpur, Folia, Youer. Minecraft 1.21.x и 26.x (каждая сборка запускается на Paper 1.21.11 и последнем Paper 26.x в GitHub Actions). Java 21+.
