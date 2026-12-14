<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.4.1" alt="IB Economy"></p>

## IB Economy 1.4.1

**English**

Advanced holograms and fixes. Replace the jar and restart the server: on the first start the plugin checks and repairs its files by itself.

**Advanced holograms — your own holograms without CMI or DecentHolograms**
- `/ibholo create <name> custom`, then `/ibholo text <name> title <text>` and `/ibholo text <name> add <line>` — any title and lines with colours, `{anim:...}` animations and placeholders.
- **Background modes:** `background-mode block` — one background under all the text (as before), `lines` — every line on its own strip, `none` — no background. `line-spacing` — the gap between strips.
- **Fractional padding:** `padding-top` / `padding-bottom` take `0.3`, `0.5`, `1.5` — no more jumping by a whole line.
- **Ready signs above portals:** `world-survival` (green), `world-anarchy` (red), `world-hub` (personal: greets every player, shows who is online on every map). The texts are in every server language.
- **New placeholders:** `%ibeco_online%`, `%ibeco_online_maps%`, `%ibeco_online_<map>%`.
- Every setting works per hologram: `/ibholo set <name> background-mode|line-spacing|padding-top|padding-bottom <value>`.

**One-time file repair** — on the first start 1.4.1 checks `config.yml`, `shop.yml`, `holograms-templates.yml`, `traders-templates.yml` and `cases-templates.yml`:
- sections and settings go in the order of a fresh 1.4.1 install, with fresh comments;
- every missing setting is added, at every level (for example `sell.floating`, new `treasury.collect` lines, `[SellAll]` signs), your own lists (maps, quests, levels, events, rank ladders, shops) are not touched;
- empty values where `false` should be (`enabled:` with nothing after it) get `false` again — before, an empty value could mean `true` (for example raids and the shield on Survival privates);
- the old `coinflip:` section (moved to `casino.coinflip` in 1.3.3) is removed;
- **your values are kept**; a copy of every changed file is saved next to it as `*.before-1.4.1`, the console lists what was done.

**The coin merchant works only on its own map**
- A coin merchant (the `coin-merchant` preset or any villager window with `coin:` costs) takes only the coins of the map (map group) where it stands. No map is needed in `/ibtrader create`.
- On `no-income-maps` (the hub) and with `coins.enabled: false` the coin trades don't open: before, the window opened but no trade went through. Now the player sees on which maps the merchant works.
- Placing a coin merchant in the hub, the admin gets a warning with the maps where coins work.
- Item-for-item trades (diamonds for emeralds) work everywhere as before.

**Traders from any mob** — Tab in `/ibtrader create <id> <mob>` and `/ibtrader set <id> entity` shows every mob (zombie, witch, pig, panda...), bosses and armor stands excluded. A trader no longer burns in the sun (zombies, skeletons), doesn't turn into another mob (a zombie into a drowned, a piglin into a zombie, a villager into a witch from lightning) and doesn't teleport (endermen).

**The label above a trader is a hologram template** — `trader` in `holograms-templates.yml` (every setting explained there): lines, colours, animations, width, background, scale, box, personal lines. All traders use it (`traders.label-template`); a trader's own: copy the block under another name and `/ibtrader set <id> label <template>`. The bottom hint: `/ibtrader set <id> hint off|on|<text>`. It looks the same as before until you change it.

**Dupe protection for coins** — coins given to a merchant are now taken off the count of issued coins, so `/coins deposit` stays exact.

**Русский**

Улучшенные голограммы и исправления. Замените jar и перезапустите сервер: при первом запуске плагин сам проверит и починит свои файлы.

**Улучшенные голограммы — свои голограммы без CMI и DecentHolograms**
- `/ibholo create <имя> custom`, затем `/ibholo text <имя> title <текст>` и `/ibholo text <имя> add <строка>` — любой заголовок и строки с цветами, анимациями `{anim:...}` и плейсхолдерами.
- **Режимы фона:** `background-mode block` — один фон под всем текстом (как раньше), `lines` — у каждой строки своя полоса, `none` — без фона. `line-spacing` — расстояние между полосами.
- **Дробные отступы:** `padding-top` / `padding-bottom` принимают `0.3`, `0.5`, `1.5` — больше не скачет сразу на целую строку.
- **Готовые таблички над порталами:** `world-survival` (зелёная), `world-anarchy` (красная), `world-hub` (личная: здоровается с каждым игроком, показывает онлайн на каждой карте). Тексты на всех языках сервера.
- **Новые плейсхолдеры:** `%ibeco_online%`, `%ibeco_online_maps%`, `%ibeco_online_<map>%`.
- Каждая настройка работает и у одной голограммы: `/ibholo set <имя> background-mode|line-spacing|padding-top|padding-bottom <значение>`.

**Разовая починка файлов** — при первом запуске 1.4.1 проверяет `config.yml`, `shop.yml`, `holograms-templates.yml`, `traders-templates.yml` и `cases-templates.yml`:
- разделы и настройки встают в порядке новой установки 1.4.1, со свежими комментариями;
- дописываются все недостающие настройки на всех уровнях (например `sell.floating`, новые строки `treasury.collect`, таблички `[SellAll]`); ваши списки (карты, задания, уровни, ивенты, лестницы рангов, магазины) не трогаются;
- пустые значения там, где должно быть `false` (`enabled:` без ничего), снова получают `false` — раньше пустое значение могло означать `true` (например, рейды и щит у приватов Выживания);
- удаляется старый раздел `coinflip:` (перенесён в `casino.coinflip` ещё в 1.3.3);
- **ваши значения сохраняются**; копия каждого изменённого файла лежит рядом как `*.before-1.4.1`, в консоли видно, что сделано.

**Монетный торговец работает только на своей карте**
- Монетный торговец (заготовка `coin-merchant` или любое окно жителя с ценой `coin:`) принимает только монеты той карты (группы карт), где стоит. Карта в `/ibtrader create` не нужна.
- На `no-income-maps` (хаб) и при `coins.enabled: false` сделки за монеты не открываются: раньше окно открывалось, но обмен не проходил. Теперь игрок видит, на каких картах торговец работает.
- Если поставить монетного торговца в хабе, админ получает предупреждение со списком карт, где работают монеты.
- Обмен вещь на вещь (алмазы на изумруды) работает везде, как раньше.

**Торговцы из любого моба** — Tab в `/ibtrader create <id> <моб>` и `/ibtrader set <id> entity` показывает всех мобов (zombie, witch, pig, panda...), кроме боссов и стоек для брони. Торговец больше не горит на солнце (зомби, скелеты), не превращается в другого моба (зомби в утопленника, пиглин в зомби, житель в ведьму от молнии) и не телепортируется (эндермены).

**Надпись над торговцем — шаблон голограммы** — `trader` в `holograms-templates.yml` (там расписана каждая настройка): строки, цвета, анимации, ширина, фон, размер, рамка, личные строки. Им пользуются все торговцы (`traders.label-template`); свой у торговца: скопируйте блок под другим именем и `/ibtrader set <id> label <шаблон>`. Подсказка внизу: `/ibtrader set <id> hint off|on|<текст>`. Пока шаблон не меняли, надпись выглядит как раньше.

**Защита монет от дюпа** — монеты, отданные торговцу, теперь вычитаются из счёта выпущенных монет, поэтому `/coins deposit` считает точно.
