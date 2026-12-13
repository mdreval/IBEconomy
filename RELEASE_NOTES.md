<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.3.6" alt="IB Economy"></p>

## IB Economy 1.3.6

**English**

Replace the jar and restart the server.

<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.3.6-shop-holograms.png" width="720"></p>

- **Your own shop with its own hologram — no template writing.** Create a shop in `shop.yml` and the plugin makes its hologram template:
  1. Copy a named shop under `shops:` and give it your name, for example `prizes:` with `map: anarchy`, `title: "&aPrizes · %map%"` and your items.
  2. `/ibe reload` — the template `shop-prizes` appears in `holograms-templates.yml` (title from the shop, click opens it); change colours and lines there.
  3. `/ibholo create shop-prizes` — the hologram is placed.
  4. The same shop on a button `/ibholo create button shop:prizes` (it shows "Prizes"), on an NPC `/ibtrader set <id> action shop:prizes`, from Citizens `ibe open %player% shop:prizes`, by command `/donateshop prizes`.
  A template is made once; a deleted one doesn't come back (`shop-templates-made` at the end of `holograms-templates.yml`).
- **Hologram templates for the example shops** — each in its own colour and with its own texts: `shop-vip` (gold, "VIP shop · Only for VIP"), `shop-legend` (purple, "Legend shop · Only for Legend"), `shop-mixed` (blue, "Shop for everyone · Some items are for ranks"). A click opens that shop: `/ibholo create shop-vip`. They are added to your `holograms-templates.yml` by themselves; if you rename a shop in `shop.yml`, change `click: shop:<name>`.
- **Cases: "you already have it".** A rank the player already has no longer drops again (before, only lower ranks were skipped) — another prize drops instead, or with `lower-rank: compensate` the key or money comes back. In the case menu such a rank shows "✔ You already have it" or "✔ You have a higher rank".
- **Your own text on any hologram:** `/ibholo text <name> title <text>` replaces the first line (colours and `{anim:...}` work), `/ibholo text <name> add <text>` adds lines under it — without editing the template. Example: `/ibholo text button-12 title &6&lLegendary case &7· Anarchy`. Buttons of a case or game for a map show the map by themselves: `case:legendary:anarchy` → "Legendary case · Anarchy".
- **Buttons:** all buttons use one template `button` in `holograms-templates.yml`; the text comes from the action (`casino:jackpot` → "Jackpot", `shop:prizes` → the shop name). A button in its own style: copy `button` as `button-gold` (keep `needs: action`), change the colours, then `/ibholo create button-gold casino:jackpot`. The guide has a ready gold button.
- The example shop `mixed` is now called "Shop for everyone" instead of "Rank shop": everyone can buy in it, only some items are for ranks. Your lang files get the new names by themselves (only if you didn't change them).

**Full example: a case button for Anarchy in the hub**
1. Stand where the button should be and place it: `/ibholo create button case:legendary:anarchy` — it shows "Legendary case · Anarchy", the price and prizes go to Anarchy.
2. Your own title: `/ibholo text button-12 title &6&lLegendary case &7· Anarchy` (the name of the hologram is in the chat after step 1 or in `/ibholo list`).
3. A line under it: `/ibholo text button-12 add &7Prizes go to Anarchy`.
4. A gold look for one button: copy the `button` template in `holograms-templates.yml` as `button-gold` (keep `needs: action`, set `background: "#B0403008"` and gold colours in the lines), `/ibe reload`, then `/ibholo create button-gold case:legendary:anarchy`. The guide has the ready template.
5. Back to the template text: `/ibholo text button-12 title` (empty) and `/ibholo text button-12 clear`.

**Русский**

Замените jar и перезапустите сервер.

- **Свой магазин со своей голограммой — шаблон писать не нужно.** Создаёте магазин в `shop.yml`, а шаблон голограммы плагин делает сам:
  1. Скопируйте магазин с именем внутри `shops:` и назовите по-своему, например `prizes:` с `map: anarchy`, `title: "&aПризы · %map%"` и своими товарами.
  2. `/ibe reload` — в `holograms-templates.yml` появится шаблон `shop-prizes` (заголовок из магазина, клик открывает его); цвета и строки меняйте там.
  3. `/ibholo create shop-prizes` — голограмма поставлена.
  4. Тот же магазин на кнопке `/ibholo create button shop:prizes` (на ней будет «Призы»), на NPC `/ibtrader set <id> action shop:prizes`, из Citizens `ibe open %player% shop:prizes`, командой `/donateshop prizes`.
  Шаблон делается один раз; удалённый не возвращается (`shop-templates-made` в конце `holograms-templates.yml`).
- **Шаблоны голограмм для магазинов-примеров** — у каждого свой цвет и свои надписи: `shop-vip` (золотой, «VIP-магазин · Только для VIP»), `shop-legend` (фиолетовый, «Магазин Legend · Только для Legend»), `shop-mixed` (синий, «Магазин для всех · Есть товары для привилегий»). Клик открывает этот магазин: `/ibholo create shop-vip`. В ваш `holograms-templates.yml` они дописываются сами; если переименуете магазин в `shop.yml`, поменяйте `click: shop:<имя>`.
- **Кейсы: «у вас уже есть».** Привилегия, которая у игрока уже есть, больше не выпадает повторно (раньше пропускались только ранги ниже) — выпадает другой приз, а с `lower-rank: compensate` возвращаются ключ или деньги. В меню кейса у такой привилегии написано «✔ У вас уже есть» или «✔ У вас привилегия выше».
- **Свой текст на любой голограмме:** `/ibholo text <имя> title <текст>` заменяет первую строку (работают цвета и `{anim:...}`), `/ibholo text <имя> add <текст>` добавляет строки под ней — без правки шаблона. Пример: `/ibholo text button-12 title &6&lЛегендарный кейс &7· Анархия`. Кнопки кейса или игры за карту сами показывают карту: `case:legendary:anarchy` → «Легендарный кейс · Анархия».
- **Кнопки:** все кнопки используют один шаблон `button` в `holograms-templates.yml`; текст берётся из действия (`casino:jackpot` → «Джекпот», `shop:prizes` → название магазина). Кнопка в своём стиле: скопируйте `button` как `button-gold` (оставьте `needs: action`), поменяйте цвета и ставьте `/ibholo create button-gold casino:jackpot`. В гайде есть готовая золотая кнопка.
- Магазин-пример `mixed` теперь называется «Магазин для всех», а не «Магазин привилегий»: покупать в нём могут все, только часть товаров — для привилегий. Названия в ваших lang-файлах обновятся сами (если вы их не меняли).

**Полный пример: кнопка кейса за Анархию в хабе**
1. Встаньте, где будет кнопка, и поставьте её: `/ibholo create button case:legendary:anarchy` — на ней «Легендарный кейс · Анархия», цена и призы идут на Анархию.
2. Свой заголовок: `/ibholo text button-12 title &6&lЛегендарный кейс &7· Анархия` (имя голограммы — в чате после шага 1 или в `/ibholo list`).
3. Строка под ним: `/ibholo text button-12 add &7Призы зачисляются на Анархию`.
4. Золотой вид для одной кнопки: скопируйте шаблон `button` в `holograms-templates.yml` как `button-gold` (оставьте `needs: action`, поставьте `background: "#B0403008"` и золотые цвета в строках), `/ibe reload`, затем `/ibholo create button-gold case:legendary:anarchy`. Готовый шаблон есть в гайде.
5. Вернуть текст шаблона: `/ibholo text button-12 title` (без текста) и `/ibholo text button-12 clear`.
