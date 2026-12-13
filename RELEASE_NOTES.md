<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.3.5" alt="IB Economy"></p>

## IB Economy 1.3.5

**English**

Replace the jar and restart the server. The example shops `vip`, `legend` and `mixed` are added to your `shop.yml` once by themselves (on `anarchy` and `survival` — change `map:` to your maps), and the hub shop gets the next-rank discount and "already owned" once; your own shops and prices stay.

**Donation shop: named shops, rank-only items, discounts**
- **Named shops.** Next to map shops, `shops:` can hold shops with any name: `shops.vip:` with `map: anarchy` is a second shop on Anarchy (without `map:` — the player's map). Open it with `/donateshop vip`, a `shop:vip` button or NPC, or `/ibholo create shop vip`. Tab suggests only shops the player may open.
- **Rank-only shop.** `permission` + `permission-name` on a shop: others get "This shop is only for VIP".
- **Rank-only items.** `permission` + `permission-name` on an item: the item stays visible with "🔒 Only for Legend" in its lore and can't be bought. `hide-locked: true` on the shop hides such items instead (off by default).
- **Already owned.** `owned-permission: "group.vip"` shows "✔ You already have it" and blocks paying twice; the hub ranks use it. Items with `once: true` show "✔ Bought" after the purchase.
- **Discounts.** `discounts: {"group.vip": 5, "group.legend": 15}` on a shop or an item: the biggest discount the player has counts, the old price is struck out. The default hub gives a discount on the next rank.
- **Examples**: `vip` (VIP only, one Legend-only item inside), `legend` (one-time items), `mixed` (for everyone, items for VIP, Premium and Legend mixed, rank discounts).

**Small fixes**
- The `/exchange` usage line shows the optional map: `/exchange <from> <to> <amount> [map]`. Your lang files get the new line by themselves.
- Prizes of a hub case opened for another map come with their own message when the player enters that map ("Case prizes opened for Virus were given: 1"), not "while you were away".

**Русский**

Замените jar и перезапустите сервер. Магазины-примеры `vip`, `legend` и `mixed` один раз сами дописываются в ваш `shop.yml` (на `anarchy` и `survival` — поменяйте `map:` на свои карты), а магазину хаба один раз дописываются скидка на следующий ранг и «✔ У вас уже есть»; ваши магазины и цены не трогаются.

**Донат-магазин: свои магазины, товары для привилегий, скидки**
- **Магазины с именем.** Рядом с магазинами карт в `shops:` можно делать магазины с любым именем: `shops.vip:` с `map: anarchy` — второй магазин на Анархии (без `map:` — карта игрока). Открывается `/donateshop vip`, кнопкой или NPC `shop:vip`, голограммой `/ibholo create shop vip`. Tab подсказывает только магазины, которые игрок может открыть.
- **Магазин для привилегии.** `permission` + `permission-name` у магазина: остальным — «Этот магазин только для VIP».
- **Товары для привилегии.** `permission` + `permission-name` у товара: товар виден, в описании «🔒 Только для Legend», купить нельзя. `hide-locked: true` у магазина вместо этого прячет такие товары (по умолчанию выключено).
- **Уже есть.** `owned-permission: "group.vip"` показывает «✔ У вас уже есть» и не даёт заплатить дважды; так сделано у рангов хаба. Товары с `once: true` после покупки показывают «✔ Куплено».
- **Скидки.** `discounts: {"group.vip": 5, "group.legend": 15}` у магазина или товара: действует самая большая скидка игрока, старая цена зачёркнута. В хабе по умолчанию — скидка на следующий ранг.
- **Примеры**: `vip` (только для VIP, внутри товар только для Legend), `legend` (вещи на один раз), `mixed` (для всех, вперемешку товары для VIP, Premium, Legend, скидки по рангам).

**Мелкие правки**
- Подсказка `/exchange` показывает необязательную карту: `/exchange <из> <в> <сумма> [карта]`. Строка в ваших lang-файлах обновится сама.
- Призы кейса из хаба, открытого за другую карту, при входе на эту карту приходят со своим сообщением («Выданы призы из кейсов, открытых за карту Вирус: 1»), а не «пока вас не было».
