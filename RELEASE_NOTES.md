<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.4.5" alt="IB Economy"></p>

## IB Economy 1.4.5

**English**

Custom menus (DeluxeMenus files work as they are), jobs with NPC hiring, boosters, top statues, daily streak bonuses and floating prices — plus pages in the chest main menu and personal holograms with the player's own head. Replace the jar and restart: the new settings are added to `config.yml` by themselves (`config-version` 19), your values stay as they are.

**Custom menus — a DeluxeMenus replacement**
- Every file in `plugins/IBEconomy/menus/` is a menu: any item in any slot, name and lore with colours, gradients, `{t:key}` and placeholders, own open command, permission, frame and fill, auto-refresh, pages with `[next-page]` / `[prev-page]`, a `[back]` button that returns to the menu you came from.
- Different actions on left / right / shift / middle click: `[player]`, `[console]`, `[message]`, `[sound]`, `[open]`, `[close]`, `[refresh]`, `[takemoney]` / `[givemoney]` (any currency and map), `[action] bank|jobs|boosters|auction|casino:crash|case:…` and more; `<delay=20>` and `<chance=50>`.
- Requirements like DeluxeMenus: `has permission`, `has money`, `has item`, `has exp`, `string equals`, `>= <= ==`, `regex matches`; deny / success commands; icons that change by a requirement (priority).
- **Shop goods** in one line: `shop: {buy: 500, sell: 350}` — left click buy 1, shift buy a stack, right click sell 1, shift sell a stack, middle click sell all; price lines are written into the lore by themselves.
- **DeluxeMenus files work as they are** — copy them into `menus/` (menu_title, open_command, left_click_commands, view_requirement, basehead-…). `%ibeco_…%` placeholders work without PlaceholderAPI. Not supported (rewrite them): menu arguments (`args`), `[connect]` (BungeeCord) and javascript requirements.
- Permissions with LuckPerms or any permission plugin: `permission: menu.vip` on a whole menu (only players with it can open it), `permission:` on a button (only they see it), `"!group.vip"` — only players without it.
- Ready menus on first start: `main` (`/ibm` — the server main menu: jobs, quests, rewards, shop, auction, casino, spawn; the rest of the economy is one click away in `/ibmenu`), `shop-example`, `example` (every option explained). Holograms, NPCs and `/ibmenu` buttons open them: `open:<menu>`. Commands: `/ibmenus open|list|reload`.
- Two menus, easy to tell apart: **Main menu** (`/ibm`) and **IB Economy menu** (`/ibmenu`) link to each other; the "≡ Main menu" button in the bank, boosters, jobs and other menus leads to the Main menu (`menu.home-menu`). Titles and buttons use `{t:key}` texts in the player's language; ready `cmx-…` keys for map menus, warps and shops.
- Menus never pay out money on no-income maps (the hub).
- The ready menus are templates: change, move or delete any button, add your own — `/ibmenus reload` and it's live.
- `[back]` also works after turning pages and leads to the Main menu when the menu was opened by a command. New actions `[action] spawn`, `[action] hub`, `[action] world:<name>` work without other plugins (`/spawn` and `/hub` are used when they exist; `menu.hub-world`); requirement `has command`. Stock menus you haven't edited update with the plugin; `example` and `shop-example` are for admins only.
- Ready `hub` menu (`/hubmenu`): game-mode buttons for your worlds, daily reward, Main menu and IB Economy menu.
- Buyers without an NPC: `[action] trader:ore-buyer` (also `farmer`, `fisher`, `hunter`, `lumberjack`, `blacksmith`) opens a trader preset's shop right from any menu, on the player's map.

**Menu items per world — an ItemJoin replacement**
- A hotbar item in the last slot that opens a menu. Out of the box: a star with the Hub menu in the worlds `hub`, `lobby`, `spawn`, a compass with the Main menu everywhere else.
- Your own item for every map in `menu-items.items`: `worlds` (or `"*"`), `slot`, `material`, `name`, `lore`, `open: <menu>` or `action`, `permission`. Can't be dropped or moved, stays on death, comes back after respawn; old ItemJoin stars are replaced by themselves. Not covered: giving ordinary items to keep (first-join kits) and item cooldowns — keep ItemJoin or a kit plugin for those.

```yaml
# config.yml — one star per map (world names, "*" = every other world)
menu-items:
  items:
    hub:
      worlds: [hub]
      slot: 8
      material: NETHER_STAR
      name: "&b&lHub menu"
      open: hub                  # menus/hub.yml
    survival:
      worlds: [survival, survival_nether, survival_the_end]
      slot: 8
      material: NETHER_STAR
      name: "&a&lSurvival"
      open: survival-menu        # your own menus/survival-menu.yml
    main:
      worlds: ["*"]
      slot: 8
      material: COMPASS
      name: "&e&lMain menu"
      open: main
```

**Jobs**
- Woodcutter, miner, farmer, hunter, fisher (add your own): money and job XP for breaking blocks, ripe harvest, kills and fishing. Levels raise the pay (`level-bonus-percent`), level-up commands, protection from placed blocks and spawner mobs.
- `/jobs` — a menu (left click join, right click quit). NPCs: `/ibtrader create <id> job-center` (job centre) or `job-woodcutter`, `job-miner`… — click to get hired, click again to quit. Placeholders `%ibeco_jobs%`, `%ibeco_job_<job>_level%`.

**Boosters**
- `/booster` — buy ×1.5, ×2, ×3… earnings for N minutes, personal or for the whole server, for normal money or donation currency (rubies) — set any boosters in `boosters.list`. Three ready ones: ×1.5 and ×2 for money, ×2 for rubies. They multiply mob/ore money, `/sell` and jobs.

**Top statues**
- Stand on the spot: `/ibstatue podium <name>` — three armour stands (gold, iron, bronze) with the skins of the top 3 players and their amounts. `/ibstatue set <name> <place>` — any place; `stand` or `head` style; works in offline mode (skins from `heads.yml`). As many podiums as you like on any maps, each with its own map's top — new ones never remove old ones: `/ibstatue podium` without a name uses the map you stand on; in the hub `/ibstatue podium - dollars virus`, `/ibstatue podium - dollars old`… A taken name gets a number (`virus_2`).

**Daily streak bonuses and floating prices**
- `daily.milestones` — extra rewards for 7, 14, 30 days in a row (money, any currency, commands, broadcast).
- Floating prices: shop goods in menus (`custom-menus.dynamic-prices`) and traders (`price-rise-*` — the price grows when players buy a lot; `traders.floating-prices` switches them off).

**Main menu: pages in the chest**
- The chest version of `/ibmenu` (servers and clients below 1.21.6, Bedrock) shows 28 buttons per page (4 rows of 7). With more buttons, pages appear: "← Previous page" bottom-left, "Next page →" bottom-right, the page number in the title and on the arrows.
- 28 buttons or fewer — one page, no arrows, the menu looks as before. The admin section (`/ibmenu admin`) works the same way.
- Buttons keep the order of `menu.buttons` / `menu.admin.buttons`; add your own anywhere in the list, there are no slot numbers to set.
- The dialog window (1.21.6+) shows every button as before and scrolls when there are many.

**Holograms: personal for any hologram, the player's own head**
- `/ibholo set <name> personal on` — any hologram (also `custom`) becomes personal: every player sees it in their language (`{t:key}`) and with their own placeholders (`%player_name%`, `%statistic_deaths%`, kit cooldowns...). `off` — one for everyone, `default` — as in the template.
- A personal hologram with `icon PLAYER_HEAD` shows every player **their own head** above it.
- The icon moves by `icon-motion` alone (spin, bob, swing, none): `animation: false` now stills only the text effects, the icon keeps moving.
- Ready texts for welcome/spawn boards in all 10 languages: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc` (`lang/<language>.yml`).

**Player heads on offline servers**
- The head above a personal hologram (`icon PLAYER_HEAD`) and the head in the join greeting now take the skin the player really has on the server (set by CMI, SkinsRestorer and similar) — no more Steve on offline-mode servers. The greeting falls back to `join-message.head.url`, then to Steve.
- The public top web page (`public-top`) shows the same skin faces (served by the page itself at `/head/<uuid>.png`, remembered in `heads.yml` so offline players have faces too). New option `public-top.head-source`: `skin` (default) or `url` (only `head-url`, as before).
- The join greeting waits for the skin (skin plugins often apply it 1–3 s after joining): new option `join-message.head.wait-seconds` (default 5).
- Both new options are added to existing configs automatically (`config-version` 19); your own values are not changed.

**Русский**

Свои меню (файлы DeluxeMenus работают как есть), профессии с наймом у NPC, бустеры, статуи топа, бонусы за серию /daily и плавающие цены — плюс страницы в главном меню-сундуке и личные голограммы с головой игрока. Замените jar и перезапустите: новые настройки допишутся в `config.yml` сами (`config-version` 19), ваши значения не меняются.

**Свои меню — замена DeluxeMenus**
- Каждый файл в `plugins/IBEconomy/menus/` — меню: любой предмет в любой ячейке, название и описание с цветами, градиентами, `{t:ключ}` и плейсхолдерами, своя команда открытия, право, рамка и заливка, автообновление, страницы с `[next-page]` / `[prev-page]`, кнопка `[back]` — назад в меню, откуда пришли.
- Разные действия на ЛКМ / ПКМ / Shift / колёсико: `[player]`, `[console]`, `[message]`, `[sound]`, `[open]`, `[close]`, `[refresh]`, `[takemoney]` / `[givemoney]` (любая валюта и карта), `[action] bank|jobs|boosters|auction|casino:crash|case:…` и другие; `<delay=20>` и `<chance=50>`.
- Условия как в DeluxeMenus: `has permission`, `has money`, `has item`, `has exp`, `string equals`, `>= <= ==`, `regex matches`; команды при отказе и успехе; иконки, которые меняются по условию (priority).
- **Товары магазина** одной строкой: `shop: {buy: 500, sell: 350}` — ЛКМ купить 1, Shift купить стак, ПКМ продать 1, Shift продать стак, колёсико продать всё; строки цен в описании пишутся сами.
- **Файлы DeluxeMenus работают как есть** — скопируйте их в `menus/` (menu_title, open_command, left_click_commands, view_requirement, basehead-…). Плейсхолдеры `%ibeco_…%` работают и без PlaceholderAPI. Не переносится (перепишите): аргументы меню (`args`), `[connect]` (BungeeCord) и условия на javascript.
- Права через LuckPerms или любой плагин прав: `permission: menu.vip` на всё меню (открыть может только тот, у кого право), `permission:` на кнопку (видят только с правом), `"!group.vip"` — только без права.
- Готовые меню при первом запуске: `main` (`/ibm` — главное меню сервера: профессии, задания, награды, магазин, аукцион, казино, спавн; остальная экономика — в один клик в `/ibmenu`), `shop-example`, `example` (каждая возможность с объяснением). Голограммы, NPC и кнопки `/ibmenu` открывают их: `open:<меню>`. Команды: `/ibmenus open|list|reload`.
- Два меню, которые не перепутать: **Главное меню** (`/ibm`) и **IB Economy menu** (`/ibmenu`) ссылаются друг на друга; кнопка «≡ Главное меню» в банке, бустерах, профессиях и других меню ведёт в Главное меню (`menu.home-menu`). Названия и кнопки — тексты `{t:ключ}` на языке игрока; готовые ключи `cmx-…` для меню карт, варпов и магазинов.
- Меню никогда не выдают деньги на картах без заработка (хаб).
- Готовые меню — заготовки: меняйте, переставляйте, удаляйте любые кнопки, добавляйте свои — `/ibmenus reload`, и всё работает.
- `[back]` работает и после листания страниц, а если меню открыли командой — ведёт в Главное меню. Новые действия `[action] spawn`, `[action] hub`, `[action] world:<мир>` работают без других плагинов (`/spawn` и `/hub` используются, если есть; `menu.hub-world`); условие `has command`. Готовые меню, которые вы не правили, обновляются с плагином; `example` и `shop-example` — только для админов.
- Готовое меню `hub` (`/hubmenu`): кнопки игровых режимов под ваши миры, награда дня, Главное меню и Меню IB Economy.
- Скупщики без NPC: `[action] trader:ore-buyer` (а также `farmer`, `fisher`, `hunter`, `lumberjack`, `blacksmith`) открывает магазин заготовки торговца прямо из любого меню, на карте игрока.

**Предметы-меню в каждом мире — замена ItemJoin**
- Предмет в последней ячейке хотбара, который открывает меню. Из коробки: звезда с Меню хаба в мирах `hub`, `lobby`, `spawn`, компас с Главным меню во всех остальных.
- Свой предмет для каждой карты в `menu-items.items`: `worlds` (или `"*"`), `slot`, `material`, `name`, `lore`, `open: <меню>` или `action`, `permission`. Нельзя выбросить и переложить, не выпадает при смерти, возвращается после возрождения; старые звёзды ItemJoin заменяются сами. Не заменяется: выдача обычных предметов насовсем (наборы при первом входе) и перезарядки — для этого оставьте ItemJoin или плагин китов.

```yaml
# config.yml — своя звезда на каждой карте (имена миров, "*" — все остальные миры)
menu-items:
  items:
    hub:
      worlds: [hub]
      slot: 8
      material: NETHER_STAR
      name: "&b&lМеню хаба"
      open: hub                  # menus/hub.yml
    survival:
      worlds: [survival, survival_nether, survival_the_end]
      slot: 8
      material: NETHER_STAR
      name: "&a&lSurvival"
      open: survival-menu        # ваш menus/survival-menu.yml
    main:
      worlds: ["*"]
      slot: 8
      material: COMPASS
      name: "&e&lГлавное меню"
      open: main
```

**Профессии**
- Лесоруб, шахтёр, фермер, охотник, рыбак (можно добавить свои): деньги и опыт профессии за блоки, спелый урожай, мобов и рыбу. Уровни повышают оплату (`level-bonus-percent`), команды за уровень, защита от поставленных блоков и мобов из спавнеров.
- `/jobs` — меню (ЛКМ устроиться, ПКМ уволиться). NPC: `/ibtrader create <id> job-center` (биржа труда) или `job-woodcutter`, `job-miner`… — клик устроиться, ещё клик уволиться. Плейсхолдеры `%ibeco_jobs%`, `%ibeco_job_<профессия>_level%`.

**Бустеры**
- `/booster` — купить заработок ×1.5, ×2, ×3… на N минут, себе или на весь сервер, за обычные деньги или донат-валюту (рубины) — любые бустеры в `boosters.list`. Три готовых: ×1.5 и ×2 за деньги, ×2 за рубины. Умножают деньги за мобов и руду, `/sell` и профессии.

**Статуи топа**
- Встаньте на место: `/ibstatue podium <имя>` — три стойки (золото, железо, бронза) со скинами топ-3 игроков и их суммами. `/ibstatue set <имя> <место>` — любое место; вид `stand` или `head`; работает в оффлайн-режиме (скины из `heads.yml`). Пьедесталов сколько угодно на любых картах, у каждого топ своей карты — новые никогда не убирают старые: `/ibstatue podium` без имени берёт карту, где вы стоите; в хабе `/ibstatue podium - dollars virus`, `/ibstatue podium - dollars old`… Занятое имя получает номер (`virus_2`).

**Бонусы за серию /daily и плавающие цены**
- `daily.milestones` — доп. награды за 7, 14, 30 дней подряд (деньги, любая валюта, команды, объявление).
- Плавающие цены: товары в меню (`custom-menus.dynamic-prices`) и торговцы (`price-rise-*` — цена растёт, когда много покупают; `traders.floating-prices` выключает их).

**Главное меню: страницы в сундуке**
- Меню-сундук `/ibmenu` (сервер или клиент ниже 1.21.6, Bedrock) показывает 28 кнопок на страницу (4 ряда по 7). Если кнопок больше, появляются страницы: «← Предыдущая страница» внизу слева, «Следующая страница →» внизу справа, номер страницы — в заголовке и на стрелках.
- 28 кнопок и меньше — одна страница, стрелок нет, меню как раньше. Раздел админа (`/ibmenu admin`) — так же.
- Кнопки идут в порядке `menu.buttons` / `menu.admin.buttons`; свою можно дописать в любое место списка, номера ячеек задавать не нужно.
- Окно-диалог (1.21.6+) по-прежнему показывает все кнопки и прокручивается, если их много.

**Голограммы: личная у любой голограммы и голова игрока**
- `/ibholo set <имя> personal on` — любая голограмма (и `custom`) становится личной: каждый игрок видит её на своём языке (`{t:ключ}`) и со своими плейсхолдерами (`%player_name%`, `%statistic_deaths%`, откат кита...). `off` — одна для всех, `default` — как в шаблоне.
- Личная голограмма с `icon PLAYER_HEAD` показывает каждому **его собственную голову** сверху.
- Значок двигается только по `icon-motion` (spin, bob, swing, none): `animation: false` теперь останавливает лишь переливы текста, значок продолжает двигаться.
- Готовые тексты для табличек приветствия и спавна на 10 языках: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc` (`lang/<язык>.yml`).

**Головы игроков на оффлайн-серверах**
- Голова над личной голограммой (`icon PLAYER_HEAD`) и голова в приветствии при входе теперь берут скин, который у игрока на сервере на самом деле (от CMI, SkinsRestorer и т. п.) — больше не Стив на оффлайн-серверах. Приветствие при неудаче берёт `join-message.head.url`, потом Стива.
- Публичная страница топа в браузере (`public-top`) показывает те же лица из скинов (страница отдаёт их сама по `/head/<uuid>.png`, лица запоминаются в `heads.yml`, поэтому есть и у тех, кто не в сети). Новая настройка `public-top.head-source`: `skin` (по умолчанию) или `url` (только `head-url`, как раньше).
- Приветствие ждёт скин (плагины скинов часто ставят его через 1–3 с после входа): новая настройка `join-message.head.wait-seconds` (по умолчанию 5).
- Обе новые настройки дописываются в существующий конфиг автоматически (`config-version` 19), ваши значения не меняются.
