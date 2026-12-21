<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.4.8" alt="IB Economy"></p>

## IB Economy 1.4.8

**English**

`/sell` now knows every item of Minecraft, traders became one shared shop with one economy, and there are two new traders: a builder and home goods. Replace the jar and restart.

> ⚠ **Important update — please read before installing.** 1.4.8 builds one economy for every server. On the first start it changes these files **once** (your old copies are kept next to them):
> - `prices.yml` → the full price list for every vanilla item (old: `prices.yml.before-1.4.8`);
> - trader prices and offers → one shared shop per preset, buy-back = `/sell` × 1.3 (old: `traders-templates.yml.before-1.4.8`, `traders.yml.before-1.4.8`, `traders.yml.before-shops`);
> - stock menus `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml`, `traders.yml` → the 1.4.8 defaults (old: `menus/before-1.4.8/`);
> - the economy menu `/ibmenu` and the admin menu buttons in `config.yml` → the 1.4.8 defaults (old: `config.yml.before-1.4.8`).
>
> Why: so that every server has the same fair prices, the new Traders buttons and no half-updated menus. Your own menus with other names and every other setting are not touched. After the update you can edit everything again — it won't be reset any more.

**Sell prices for every vanilla item**
- `prices.yml` now lists about 1200 items: planks, stairs, glass, concrete, food, tools, furniture, redstone — `/sell all` sells everything that has a price.
- The prices are worked out from raw materials (log 0.5, iron 4, gold 5, diamond 50, netherite scrap 120): a crafted item is worth 90% of its ingredients, so crafting never makes money. Blocks of 9 are worth exactly 9 items.
- Things farms make easily (stone, bamboo, cactus, string, bones, pearls, gunpowder) pay pennies; emeralds and food are cheap so villager trades can't be resold for profit.
- Not bought: command blocks, barriers, spawn eggs, spawners, bedrock, potions, enchanted books, shulker boxes, bundles, drawn maps, written books.
- **Your old `prices.yml` is replaced automatically** on the first start of 1.4.8 (once), whatever you had in it. The old file is kept as `prices.yml.before-1.4.8` — copy your own prices back from it if you need them.

**Worn items**
- New `sell.damaged-items`: `scaled` (default) — price × durability left (a pickaxe at half durability pays half), `full` — the full price, `none` — worn items are not bought.
- A shulker box or bundle with items inside is never bought — the items would be lost.

**Two new trader presets**
- `builder` — 44 building blocks (stone bricks, deepslate, sandstone, quartz, glass, concrete, planks...).
- `home-goods` — 44 home goods (torches, lanterns, chests, furnaces, anvil, enchanting table, beds, doors...).
- They buy back at `/sell` prices and sell for more. They work without an NPC too:
```text
[action] trader:builder                        # a custom menu button
/ibholo set shopsign click trader:home-goods   # a hologram
/ibtrader create build builder                 # an NPC
```
- In Tab completion `trader:` now lists the presets as well.

**One economy: trader prices follow `/sell`**
- Buyers now pay **1.3 × the `/sell` price** (before: up to 13 × — an emerald was worth 40 at the ore buyer and 3 with `/sell`). Traders still sell for much more than they buy, so buying and reselling never pays.
- On the first start of 1.4.8 the prices of **every preset and every placed trader** are recalculated once, whatever was set before: buy-back = `/sell` × 1.3, a sale to players — never below `/sell` × 2. Presets from the plugin get their new offers as a whole. The old files are kept as `traders-templates.yml.before-1.4.8` and `traders.yml.before-1.4.8`.
- Items with their own name or enchantments and command offers are not touched.

**One shop for every NPC, menu button and hologram**
- A trader made from a preset is now **one shared shop**. An NPC placed with `/ibtrader create <id> <preset>` no longer copies the offers — it links to the preset. Every NPC, menu button (`trader:ore-buyer`) and hologram of that preset opens the same shop: the same offers and prices, **one daily limit**, one stock, one floating price.
- The shop works even when no NPC stands anywhere yet: a menu button opens it, and an NPC placed later opens the same shop.
- Editing the goods of any NPC of a shop (`/ibtrader additem`, `removeitem`, prices) edits the shop for all of them — the change is saved to `traders-templates.yml`.
- **Your NPCs placed earlier** are linked to their presets on the first start of 1.4.8 when their goods match (old file: `traders.yml.before-shops`). An NPC with its own goods stays its own shop.
- Before: the menu button and the NPC were two different traders with separate daily limits — a player could sell the daily limit twice.

**Opening a trader from a menu needs a permission**
- New `traders.remote-permission: "ibeconomy.trader.remote"`. Opening a trader with a menu button without walking to the NPC needs it; for one shop only — `ibeconomy.trader.remote.ore-buyer`. Nobody has it by default. `""` — anyone may open it.
- At an NPC or a hologram everyone can trade without it. Without the permission a menu button says: find the trader at spawn.
```text
/lp group vip permission set ibeconomy.trader.remote true            # VIPs open every trader from the menu
/lp group vip permission set ibeconomy.trader.remote.ore-buyer true  # or only the ore buyer
```

**New menu: Traders**

![Traders menu](https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.4.8-traders.png)

- `menus/traders.yml` — all traders of the server in one menu (ore buyer, lumberjack, farmer, fisher, hunter, blacksmith, builder, home goods), with a button in the main menu `/menu`. It appears on new and updated servers; open it with `/ibmenus open traders` or `[open] traders`.
- A trader opened from a menu has a **Back** button that returns to that menu.
- In the economy menu `/ibmenu` the **Top prizes** button is replaced by **Traders** (top prizes stay in `/top`). On updated servers this happens by itself (see the reset below).

**Stock menus, /ibmenu and admin menu buttons are reset once (1.4.8)**
- So that every server gets the new buttons (Traders) and nothing is left half-updated, 1.4.8 resets the stock menus **once**: `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml`, `traders.yml` become the 1.4.8 defaults, and the economy menu `/ibmenu` and admin menu buttons (`menu.buttons`, `menu.admin.buttons` in `config.yml`) too — Holograms get their own icon (a name tag).
- Your old files are kept: `plugins/IBEconomy/menus/before-1.4.8/` and `config.yml.before-1.4.8`. Your own menus with other names (`shop.yml`, warps…) and every other setting are not touched. After the update you can edit everything again — it won't be reset any more.

**Examples: one shop — NPCs, holograms, menus, skinned NPCs**
```text
/ibtrader create miner ore-buyer                          # an NPC (mob) at spawn
/ibtrader create miner2 ore-buyer                         # one more on another map — the same shop
/ibholo set shopsign click trader:ore-buyer               # a hologram
[action] trader:ore-buyer                                 # a custom menu button (needs ibeconomy.trader.remote)
/npc command add ibeconomy open <p> trader:ore-buyer     # a Citizens NPC with a player skin
/lp group vip permission set ibeconomy.trader.remote true # VIPs open traders from menus
```
Every line opens the same shop: offers, prices and daily limits are shared. NPCs and holograms need no permission. Money is paid in the currency of the map where the player trades.

**Example: an NPC with its own goods (not a shared shop)**
Create the trader **without a preset** (`villager`, `zombie`, `piglin` or any mob) — its goods belong to this NPC only and live in `traders.yml`. Hold the item in your hand and add it. Keep the buy-back price no higher than `/sell` × 1.3 so the economy stays fair.
```text
/ibtrader create gems villager                 # stand where the NPC should be: a villager WITHOUT a preset = its own shop
/ibtrader set gems name &d&l▸ GEMS ◂
/ibtrader set gems profession CLERIC
/ibtrader set gems look off
# hold a diamond:
/ibtrader additem gems 120 0 1                 # sells 1 diamond for 120, buys nothing (0)
# hold iron ingots:
/ibtrader additem gems 200 83 16 64            # sells 16 for 200, buys 16 back for 83, stock 64
# hold any icon (a paper, a name tag…):
/ibtrader addcommand gems 5000 lp user %player% parent add vip   # sells a VIP rank for 5000
/ibtrader info gems                            # numbered list of its goods
/ibtrader removeitem gems 2                    # remove good #2
```

**New installs: everything on**
- On a fresh install `config.yml` now has every game feature on: `/sell`, casino, lottery, loans, term deposits, bounties, coins, clans, the donation shop, money for mobs and ore, promo codes, the daily `/pay` limit. Taxes, money loss on death and recurring payments stay off — see the table below. Servers updating from an older version keep their own settings.

**What is on by default** — every feature has its own switch `<feature>.enabled` in `config.yml`; an update never changes yours.

> **Updating from 1.4.7, 1.4.6 or older?** Your `config.yml` stays exactly as it was: what you had on stays on, what you had off stays off. The new defaults below are only for a fresh install (no `plugins/IBEconomy` folder yet). Want a feature from the table? Set `<feature>.enabled: true` yourself and run `/ibeconomy reload`.

| Feature | Key in config.yml | Default |
|---|---|---|
| Transaction history | `history.enabled` | ✅ on |
| Playtime rewards | `playtime-rewards.enabled` | ✅ on |
| Banknotes | `banknotes.enabled` | ✅ on |
| Bank | `bank.enabled` | ✅ on |
| Currency exchange | `exchange.enabled` | ✅ on |
| Shared accounts | `shared-accounts.enabled` | ✅ on |
| Big transfer protection | `protection.enabled` | ✅ on |
| Treasury | `treasury.enabled` | ✅ on |
| Bank loans | `loans.enabled` | ✅ on |
| Term deposits | `term-deposits.enabled` | ✅ on |
| Undo of admin actions | `undo.enabled` | ✅ on |
| Statistics | `stats.enabled` | ✅ on |
| Bounties | `bounty.enabled` | ✅ on |
| Daily reward and streaks | `daily.enabled` | ✅ on |
| Lottery | `lottery.enabled` | ✅ on |
| Casino (9 games) | `casino.enabled` | ✅ on |
| /sell and /worth | `sell.enabled` | ✅ on |
| Donation shop | `donation-shop.enabled` | ✅ on |
| Coins | `coins.enabled` | ✅ on |
| Clan banks | `clans.enabled` | ✅ on |
| Notifications | `notifications.enabled` | ✅ on |
| Daily /pay limit | `pay-limit.enabled` | ✅ on |
| Donation currency top-ups | `donations.enabled` | ✅ on |
| Pay menu | `pay-menu.enabled` | ✅ on |
| Safe /trade | `trade.enabled` | ✅ on |
| Shop signs | `signs.enabled` | ✅ on |
| Holograms | `holograms.enabled` | ✅ on |
| NPC traders | `traders.enabled` | ✅ on |
| Cases and totems | `cases.enabled` | ✅ on |
| Public top web page | `public-top.enabled` | ✅ on |
| Join greeting | `join-message.enabled` | ✅ on |
| Update check | `update-check.enabled` | ✅ on |
| Seasons and hall of fame | `seasons.enabled` | ✅ on |
| Money between maps | `map-transfer.enabled` | ✅ on |
| Region shop (WorldGuard) | `realty.enabled` | ✅ on |
| Money for mobs and ore | `earnings.enabled` | ✅ on |
| Refilling mines | `mines.enabled` | ✅ on |
| Server goals | `server-goals.enabled` | ✅ on |
| Referrals | `referrals.enabled` | ✅ on |
| Insurance | `insurance.enabled` | ✅ on |
| Loans between players | `player-loans.enabled` | ✅ on |
| Alt protection | `alt-protection.enabled` | ✅ on |
| Promo codes | `promo-codes.enabled` | ✅ on |
| Bedrock menus | `bedrock-menus.enabled` | ✅ on |
| Weekly and monthly top prizes | `top-rewards.enabled` | ✅ on |
| Block privates and raids | `private-blocks.enabled` | ✅ on |
| Auction | `auction.enabled` | ✅ on |
| Quests | `quests.enabled` | ✅ on |
| Season pass | `pass.enabled` | ✅ on |
| Economy events | `economy-events.enabled` | ✅ on |
| Main menu /menu | `menu.enabled` | ✅ on |
| Custom menus | `custom-menus.enabled` | ✅ on |
| Boosters | `boosters.enabled` | ✅ on |
| Jobs | `jobs.enabled` | ✅ on |
| Top statues | `top-statues.enabled` | ✅ on |
| Menu items in the inventory | `menu-items.enabled` | ✅ on |
| Kits | `join-kits.enabled` | ✅ on |
| Shared money on a server network | `network.enabled` | ⛔ off — for several servers behind a proxy: needs MySQL shared by all of them |
| Discord webhook logs | `discord.enabled` | ⛔ off — needs your webhook URL |
| Web panel | `web-panel.enabled` | ⛔ off — opens a web port on your host |
| Wealth tax | `wealth-tax.enabled` | ⛔ off — takes money from players |
| Inactivity tax | `inactive-tax.enabled` | ⛔ off — takes money from players |
| Money loss on death | `death-loss.enabled` | ⛔ off — takes money from players |
| Recurring payments (privat tax, VIP fee) | `subscriptions.enabled` | ⛔ off — takes money from players |
| Discord bot | `discord-bot.enabled` | ⛔ off — needs your bot token |
| Income tax | `income-tax.enabled` | ⛔ off — takes money from players |

**Fixes**
- `join-kits.to-treasury` is now added to `config.yml` on servers that came from 1.4.6.

---

**Русский**

`/sell` теперь знает каждый предмет Minecraft, торговцы стали одним общим магазином с единой экономикой, и появились два новых торговца: строитель и «всё для дома». Замените jar и перезапустите сервер.

> ⚠ **Важное обновление — прочитайте перед установкой.** 1.4.8 выстраивает единую экономику на всех серверах. При первом запуске она **один раз** заменяет эти файлы (старые копии сохраняются рядом):
> - `prices.yml` → полный список цен на все ванильные предметы (старый: `prices.yml.before-1.4.8`);
> - цены и товары торговцев → один общий магазин на заготовку, скупка = `/sell` × 1.3 (старые: `traders-templates.yml.before-1.4.8`, `traders.yml.before-1.4.8`, `traders.yml.before-shops`);
> - готовые меню `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml`, `traders.yml` → стандартные из 1.4.8 (старые: `menus/before-1.4.8/`);
> - кнопки меню экономики `/ibmenu` и админ-меню в `config.yml` → стандартные из 1.4.8 (старый: `config.yml.before-1.4.8`).
>
> Зачем: чтобы на всех серверах были одинаковые честные цены, новые кнопки «Торговцы» и не было наполовину обновлённых меню. Ваши меню с другими именами и все остальные настройки не трогаются. После обновления всё снова можно править — больше не сбросится.

**Цены продажи на все ванильные предметы**
- В `prices.yml` около 1200 предметов: доски, ступеньки, стекло, бетон, еда, инструменты, мебель, редстоун — `/sell all` продаёт всё, у чего есть цена.
- Цены посчитаны от сырья (бревно 0.5, железо 4, золото 5, алмаз 50, незеритовый лом 120): крафт стоит 90% от того, из чего сделан, поэтому крафт никогда не приносит прибыли. Блоки из 9 штук стоят ровно 9 штук.
- То, что легко фармить (камень, бамбук, кактус, нитки, кости, жемчуг, порох), — копейки; изумруды и еда дешёвые, чтобы не зарабатывали перепродажей товаров жителей.
- Не продаются: командные блоки, барьеры, яйца призыва, спавнеры, бедрок, зелья, зачарованные книги, шалкеры, мешки, карты с рисунком, книги с текстом.
- **Старый `prices.yml` заменяется сам** при первом запуске 1.4.8 (один раз), что бы в нём ни было. Старый файл сохраняется как `prices.yml.before-1.4.8` — если нужны свои цены, перенесите их оттуда.

**Поношенные вещи**
- Новая настройка `sell.damaged-items`: `scaled` (по умолчанию) — цена × оставшаяся прочность (кирка с половиной прочности — полцены), `full` — полная цена, `none` — поношенные не покупаются.
- Шалкер или мешок с вещами внутри не покупается никогда — вещи бы пропали.

**Две новые заготовки торговцев**
- `builder` — 44 строительных блока (каменные кирпичи, глубинный сланец, песчаник, кварц, стекло, бетон, доски...).
- `home-goods` — 44 товара для дома (факелы, фонари, сундуки, печи, наковальня, стол зачарований, кровати, двери...).
- Скупают по ценам `/sell`, продают дороже. Работают и без NPC:
```text
[action] trader:builder                        # кнопка своего меню
/ibholo set shopsign click trader:home-goods   # голограмма
/ibtrader create build builder                 # NPC
```
- В подсказках Tab для `trader:` теперь видны и заготовки.

**Единая экономика: цены торговцев идут от `/sell`**
- Скупщики теперь платят **1.3 × цену `/sell`** (раньше — до 13 ×: изумруд у скупщика руды стоил 40, а в `/sell` — 3). Продают торговцы по-прежнему намного дороже, чем скупают, — купить и перепродать невыгодно.
- При первом запуске 1.4.8 цены **всех заготовок и всех поставленных торговцев** пересчитываются один раз, что бы ни стояло раньше: скупка = `/sell` × 1.3, продажа игроку — не дешевле `/sell` × 2. Заготовки из плагина получают новые товары целиком. Старые файлы сохраняются как `traders-templates.yml.before-1.4.8` и `traders.yml.before-1.4.8`.
- Предметы со своим названием или чарами и товары-команды не трогаются.

**Один магазин на все NPC, кнопки меню и голограммы**
- Торговец из заготовки теперь — **один общий магазин**. NPC, поставленный командой `/ibtrader create <id> <заготовка>`, больше не копирует товары себе, а ссылается на заготовку. Все NPC, кнопки меню (`trader:ore-buyer`) и голограммы этой заготовки открывают один магазин: те же товары и цены, **общий дневной лимит**, общий запас, общая плавающая цена.
- Магазин работает, даже если NPC ещё нигде не стоит: кнопка меню его открывает, а NPC, поставленный позже, откроет тот же магазин.
- Правка товаров у любого NPC магазина (`/ibtrader additem`, `removeitem`, цены) меняет магазин для всех — изменения сохраняются в `traders-templates.yml`.
- **Поставленные раньше NPC** при первом запуске 1.4.8 привязываются к своим заготовкам, если товары совпадают (старый файл: `traders.yml.before-shops`). NPC со своими товарами остаётся своим магазином.
- Раньше кнопка меню и NPC были двумя разными торговцами с раздельными дневными лимитами — игрок мог сдать дневной лимит дважды.

**Открыть торговца из меню — только по праву**
- Новая настройка `traders.remote-permission: "ibeconomy.trader.remote"`. Чтобы открыть торговца кнопкой меню, не подходя к NPC, нужно это право; на один магазин — `ibeconomy.trader.remote.ore-buyer`. По умолчанию его нет ни у кого. `""` — открыть может любой.
- У NPC и голограмм торговать могут все без права. Без права кнопка меню подскажет: найдите торговца на спауне.
```text
/lp group vip permission set ibeconomy.trader.remote true            # VIP открывают всех торговцев из меню
/lp group vip permission set ibeconomy.trader.remote.ore-buyer true  # или только скупщика руды
```

**Новое меню «Торговцы»**
- `menus/traders.yml` — все торговцы сервера в одном меню (скупщик руды, лесоруб, фермер, рыбак, охотник, кузнец, строитель, всё для дома), кнопка на него — в главном меню `/menu`. Появляется и на новых, и на обновлённых серверах; открыть: `/ibmenus open traders` или `[open] traders`.
- У торговца, открытого из меню, есть кнопка **«Назад»** — она возвращает в это меню.
- В меню экономики `/ibmenu` кнопка **«Призы топа»** заменена на **«Торговцы»** (призы топа остаются в `/top`). На обновлённых серверах это происходит само (см. сброс ниже).

**Готовые меню, кнопки /ibmenu и админ-меню сбрасываются один раз (1.4.8)**
- Чтобы у всех появились новые кнопки («Торговцы») и ничего не осталось обновлённым наполовину, 1.4.8 **один раз** сбрасывает готовые меню: `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml`, `traders.yml` становятся стандартными из 1.4.8, кнопки меню экономики `/ibmenu` и админ-меню (`menu.buttons`, `menu.admin.buttons` в `config.yml`) — тоже; у «Голограмм» своя иконка (бирка).
- Старые файлы сохраняются: `plugins/IBEconomy/menus/before-1.4.8/` и `config.yml.before-1.4.8`. Ваши меню с другими именами (`shop.yml`, варпы…) и все остальные настройки не трогаются. После обновления всё снова можно править — больше не сбросится.

**Примеры: один магазин — NPC, голограммы, меню, NPC со скином**
```text
/ibtrader create miner ore-buyer                          # NPC (моб) на спауне
/ibtrader create miner2 ore-buyer                         # ещё один на другой карте — тот же магазин
/ibholo set shopsign click trader:ore-buyer               # голограмма
[action] trader:ore-buyer                                 # кнопка своего меню (нужно право ibeconomy.trader.remote)
/npc command add ibeconomy open <p> trader:ore-buyer     # NPC Citizens со скином игрока
/lp group vip permission set ibeconomy.trader.remote true # VIP открывают торговцев из меню
```
Каждая строка открывает один и тот же магазин: товары, цены и дневные лимиты общие. NPC и голограммам право не нужно. Деньги — в валюте карты, где игрок торгует.

**Пример: NPC со своими товарами (не общий магазин)**
Создайте торговца **без заготовки** (`villager`, `zombie`, `piglin` или любой моб) — его товары принадлежат только этому NPC и хранятся в `traders.yml`. Возьмите предмет в руку и добавьте его. Цену скупки держите не выше `/sell` × 1.3, чтобы экономика оставалась честной.
```text
/ibtrader create gems villager                 # встаньте, где будет NPC: житель БЕЗ заготовки = свой магазин
/ibtrader set gems name &d&l▸ GEMS ◂
/ibtrader set gems profession CLERIC
/ibtrader set gems look off
# держите в руке алмаз:
/ibtrader additem gems 120 0 1                 # продаёт 1 алмаз за 120, не скупает (0)
# держите в руке железные слитки:
/ibtrader additem gems 200 83 16 64            # продаёт 16 за 200, скупает 16 за 83, запас 64
# держите любую иконку (бумагу, бирку…):
/ibtrader addcommand gems 5000 lp user %player% parent add vip   # продаёт ранг VIP за 5000
/ibtrader info gems                            # список товаров с номерами
/ibtrader removeitem gems 2                    # убрать товар №2
```

**Новая установка: всё включено**
- При установке с нуля в `config.yml` теперь включены все игровые функции: `/sell`, казино, лотерея, займы, вклады, награды за головы, монеты, кланы, донат-магазин, деньги за мобов и руду, промокоды, дневной лимит `/pay`. Налоги, потеря денег при смерти и регулярные платежи остаются выключенными — см. таблицу ниже. На серверах, которые обновляются со старой версии, настройки остаются как были.

**Что включено по умолчанию** — у каждой функции свой выключатель `<функция>.enabled` в `config.yml`; обновление ваши значения не меняет.

> **Обновляетесь с 1.4.7, 1.4.6 или раньше?** Ваш `config.yml` остаётся ровно таким, как был: что у вас было включено — останется включённым, что было выключено — останется выключенным. Новые значения ниже — только для установки с нуля (когда папки `plugins/IBEconomy` ещё нет). Нужна функция из таблицы — поставьте `<функция>.enabled: true` сами и сделайте `/ibeconomy reload`.

| Функция | Ключ в config.yml | По умолчанию |
|---|---|---|
| История операций | `history.enabled` | ✅ вкл |
| Награды за онлайн | `playtime-rewards.enabled` | ✅ вкл |
| Банкноты | `banknotes.enabled` | ✅ вкл |
| Банк | `bank.enabled` | ✅ вкл |
| Обмен валют | `exchange.enabled` | ✅ вкл |
| Общие счета | `shared-accounts.enabled` | ✅ вкл |
| Защита крупных переводов | `protection.enabled` | ✅ вкл |
| Казна | `treasury.enabled` | ✅ вкл |
| Кредиты банка | `loans.enabled` | ✅ вкл |
| Вклады | `term-deposits.enabled` | ✅ вкл |
| Отмена действий админа | `undo.enabled` | ✅ вкл |
| Статистика | `stats.enabled` | ✅ вкл |
| Награды за головы | `bounty.enabled` | ✅ вкл |
| Ежедневная награда и серии | `daily.enabled` | ✅ вкл |
| Лотерея | `lottery.enabled` | ✅ вкл |
| Казино (9 игр) | `casino.enabled` | ✅ вкл |
| /sell и /worth | `sell.enabled` | ✅ вкл |
| Донат-магазин | `donation-shop.enabled` | ✅ вкл |
| Монеты | `coins.enabled` | ✅ вкл |
| Банки кланов | `clans.enabled` | ✅ вкл |
| Уведомления | `notifications.enabled` | ✅ вкл |
| Дневной лимит /pay | `pay-limit.enabled` | ✅ вкл |
| Пополнение донат-валюты | `donations.enabled` | ✅ вкл |
| Меню перевода | `pay-menu.enabled` | ✅ вкл |
| Безопасный /trade | `trade.enabled` | ✅ вкл |
| Таблички-магазины | `signs.enabled` | ✅ вкл |
| Голограммы | `holograms.enabled` | ✅ вкл |
| NPC-торговцы | `traders.enabled` | ✅ вкл |
| Кейсы и тотемы | `cases.enabled` | ✅ вкл |
| Веб-страница топа | `public-top.enabled` | ✅ вкл |
| Приветствие при входе | `join-message.enabled` | ✅ вкл |
| Проверка обновлений | `update-check.enabled` | ✅ вкл |
| Сезоны и зал славы | `seasons.enabled` | ✅ вкл |
| Деньги между картами | `map-transfer.enabled` | ✅ вкл |
| Магазин регионов (WorldGuard) | `realty.enabled` | ✅ вкл |
| Деньги за мобов и руду | `earnings.enabled` | ✅ вкл |
| Шахты | `mines.enabled` | ✅ вкл |
| Цели сервера | `server-goals.enabled` | ✅ вкл |
| Рефералы | `referrals.enabled` | ✅ вкл |
| Страховка | `insurance.enabled` | ✅ вкл |
| Займы между игроками | `player-loans.enabled` | ✅ вкл |
| Защита от твинков | `alt-protection.enabled` | ✅ вкл |
| Промокоды | `promo-codes.enabled` | ✅ вкл |
| Меню для Bedrock | `bedrock-menus.enabled` | ✅ вкл |
| Награды за топ недели и месяца | `top-rewards.enabled` | ✅ вкл |
| Блоки-приваты и рейды | `private-blocks.enabled` | ✅ вкл |
| Аукцион | `auction.enabled` | ✅ вкл |
| Задания | `quests.enabled` | ✅ вкл |
| Сезонный пропуск | `pass.enabled` | ✅ вкл |
| Экономические ивенты | `economy-events.enabled` | ✅ вкл |
| Главное меню /menu | `menu.enabled` | ✅ вкл |
| Свои меню | `custom-menus.enabled` | ✅ вкл |
| Бустеры | `boosters.enabled` | ✅ вкл |
| Профессии | `jobs.enabled` | ✅ вкл |
| Статуи лучших | `top-statues.enabled` | ✅ вкл |
| Предметы-меню в инвентаре | `menu-items.enabled` | ✅ вкл |
| Киты (наборы) | `join-kits.enabled` | ✅ вкл |
| Общие деньги на сети серверов | `network.enabled` | ⛔ выкл — для нескольких серверов за прокси: нужна общая MySQL |
| Логи в Discord (webhook) | `discord.enabled` | ⛔ выкл — нужен ваш адрес webhook |
| Веб-панель | `web-panel.enabled` | ⛔ выкл — открывает веб-порт на хостинге |
| Налог на богатство | `wealth-tax.enabled` | ⛔ выкл — забирает деньги у игроков |
| Налог на неактивных | `inactive-tax.enabled` | ⛔ выкл — забирает деньги у игроков |
| Потеря денег при смерти | `death-loss.enabled` | ⛔ выкл — забирает деньги у игроков |
| Регулярные платежи (налог за приват, взнос VIP) | `subscriptions.enabled` | ⛔ выкл — забирает деньги у игроков |
| Discord-бот | `discord-bot.enabled` | ⛔ выкл — нужен токен вашего бота |
| Подоходный налог | `income-tax.enabled` | ⛔ выкл — забирает деньги у игроков |

**Исправления**
- `join-kits.to-treasury` теперь дописывается в `config.yml` на серверах, пришедших с 1.4.6.
