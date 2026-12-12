<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.3.4" alt="IB Economy"></p>

## IB Economy 1.3.4

**English**

> **Important update — recommended for every server with a hub.** In 1.3.3 and earlier, players could earn per-map money (dollars) in the hub, and the donation shop charged hub money and put keys into the hub inventory. 1.3.4 fixes this: the hub earns no dollars, and the donation shop works per map. Replace the jar and restart — `config.yml` and `shop.yml` are updated by themselves, your values and items stay.

**Fixed**
- Dollars were earned in the hub. Now `no-income-maps: [hub]` blocks there: `/sell`, sell all, sell signs, traders without their own map, mobs and ore, loans, cashing banknotes, dollar promo codes. Rubies are not limited. `[]` turns the limit off.
- The donation shop took hub money and gave keys and kits in the hub, where players can't use them. Now money is taken on the shop's map, and goods wait until the player enters that map.
- A hub case opened for another map (`case:donate:virus`) put items, totems and command prizes into the hub inventory. Now they wait until the player enters that map; money prizes go there at once, ranks are given at once (they are server-wide).
- `holograms-templates.yml` lacked the 1.3.3 casino templates (`casino`, `coinflip`, `jackpot`, `crash`, `roulette`). They are added on start and on `/ibe reload` with all their settings; your templates stay as they are.

**New**
- **A donation shop per map.** `shops.hub` — privileges only (VIP, VIP+, Premium, Deluxe, Legend, Ultra for rubies, given at once). `shops.default` — keys and kits for every map, titled with the map name. Add `shops.virus:` and so on for a map of its own. Works for whole map groups (world, Nether, End).
- `/donateshop [map]`, `shop:virus` buttons and a new `shop` hologram (`/ibholo create shop virus`) open a map's shop from the hub. Tab suggests the maps. `donation-shop.disabled-maps: [hub]`.
- An old `shop.yml` is converted on start: your items go to `shops.default`, the hub shop is added, the old file is kept as `shop-old.yml`.
- `/exchange` in the hub asks in chat which map gets the dollars (map buttons, like `/daily`); `exchange.credit-maps` sets the list. Or at once: `/exchange rubies dollars 5 virus`.
- Buttons and NPCs open a case for a map: `case:donate:virus` (like `casino:crash:virus`) — the price and prizes go to that map. Tab suggests the maps.
- `bounty.disabled-maps: [hub]` — no bounties in the hub. The `/bounty list` menu shows the map of each bounty.

To keep the old hub behaviour: `no-income-maps: []` and `donation-shop.disabled-maps: []`.

**Русский**

> **Важное обновление — рекомендуется всем серверам с хабом.** В 1.3.3 и раньше игроки могли зарабатывать деньги по картам (доллары) в хабе, а донат-магазин списывал деньги хаба и выдавал ключи в инвентарь хаба. 1.3.4 это исправляет: в хабе доллары не зарабатываются, донат-магазин свой на каждой карте. Замените jar и перезапустите сервер — `config.yml` и `shop.yml` обновятся сами, ваши значения и товары сохранятся.

**Исправлено**
- В хабе зарабатывались доллары. Теперь `no-income-maps: [hub]` закрывает там: `/sell`, sell all, таблички продажи, торговцев без своей карты, мобов и руду, кредит, обналичивание чеков, промокоды на доллары. Рубины не ограничиваются. `[]` — без ограничения.
- Донат-магазин списывал деньги хаба и выдавал ключи и наборы в хабе, где ими не воспользоваться. Теперь деньги списываются на карте магазина, а товар ждёт, пока игрок туда зайдёт.
- Кейс в хабе, открытый за другую карту (`case:donate:virus`), выдавал предметы, тотемы и призы-команды в инвентарь хаба. Теперь они ждут, пока игрок зайдёт на эту карту; денежные призы приходят туда сразу, ранги выдаются сразу (они общие на сервер).
- В `holograms-templates.yml` не хватало шаблонов казино из 1.3.3 (`casino`, `coinflip`, `jackpot`, `crash`, `roulette`). Они дописываются при запуске и по `/ibe reload` со всеми настройками; ваши шаблоны не меняются.

**Новое**
- **Свой донат-магазин на каждой карте.** `shops.hub` — только привилегии (VIP, VIP+, Premium, Deluxe, Legend, Ultra за рубины, выдаются сразу). `shops.default` — ключи и наборы для всех карт, в заголовке — название карты. Для своей карты добавьте `shops.virus:` и т. д. Работает на всю группу карты (мир, Незер, Энд).
- `/donateshop [карта]`, кнопки `shop:virus` и новая голограмма `shop` (`/ibholo create shop virus`) открывают магазин карты из хаба. Tab подсказывает карты. `donation-shop.disabled-maps: [hub]`.
- Старый `shop.yml` при запуске переводится сам: ваши товары — в `shops.default`, добавляется магазин хаба, старый файл сохраняется как `shop-old.yml`.
- `/exchange` в хабе спрашивает в чате, на какую карту зачислить доллары (кнопки карт, как в `/daily`); список — `exchange.credit-maps`. Или сразу: `/exchange rubies dollars 5 virus`.
- Кнопки и NPC открывают кейс за карту: `case:donate:virus` (как `casino:crash:virus`) — цена и призы идут на эту карту. Tab подсказывает карты.
- `bounty.disabled-maps: [hub]` — в хабе нельзя ставить награду за голову. В меню `/bounty list` видно карту каждой награды.

Чтобы оставить в хабе как было: `no-income-maps: []` и `donation-shop.disabled-maps: []`.
