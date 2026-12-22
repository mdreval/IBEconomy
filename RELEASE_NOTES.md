<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.5.1" alt="IB Economy"></p>

## IB Economy 1.5.1

**English**

Achievements, collections, server contracts, a live auction, personal stats, gifts to friends and cases edited with the mouse. Replace the jar and restart: your settings, prices and cases stay as they are, new sections are added to `config.yml` with comments.

**The plugin's files are now sorted into folders — by the plugin itself.** Replace the jar and start the server: on the first start it makes `shops/`, `cases/`, `holograms/`, `game/`, `data/` and moves every file to its place.
- Nothing to do by hand, nothing gets lost: edited prices, traders, cases, kits and holograms stay exactly as you wrote them, only the place changes.
- Balances (`data.db`), `config.yml`, `currencies/`, `lang/` and `menus/` don't move at all.
- Texts in `lang/` you never changed are refreshed to the new wording, your own texts stay.
- `FILES.txt` in the plugin folder tells what is where. Going back to 1.5.0 needs a copy of `plugins/IBEconomy` made before the update: the old version doesn't know the new places.

**Achievements — `/achievements`**
- Ten ready goals, separate on every map, nothing counts in the hub: earn 1 000 / 50 000 / 1 000 000, sell 500 items, mine 1 000 ore, kill 500 mobs, 20 quests, 10 auction deals, 25 cases, 30 days of `/daily` in a row. Rewards: money, case keys and the title "Tycoon" (`%ibeco_title%`). Your own goals: `game/achievements.yml`.

**Collections — `/collections`**
- Hand in a set of items, in parts if needed, and get money and a key. Ten ready collections: five for Anarchy, five for Survival. Your own with the mouse: `/ibe editor` → Collections. File: `game/collections.yml`.

**Server contracts — `/contracts`**
- "5000 iron in 24 hours": the whole map works together, the reward is split by contribution, time ran out — the handed-in part is paid. The plugin starts random contracts itself, or you create one with the mouse: `/ibe editor` → Contracts.
```text
/contracts start iron anarchy
/contracts stop 3
```

**Live auction — `/bid`**
- Once an hour the server sells a rare lot on a random map with players. Bids with buttons in chat and in the window, from the hub too, outbid money returns at once, the winner's money goes to the treasury. Lots: `shops/live-auction.yml`. The ordinary `/ah` is not changed.

**My stats — `/mystats`** — where the money came from and went today, in 7 or 30 days, with bars. `/history` stays.

**Gifts** — right-click an item in `/donateshop` or press "Give to a friend". An offline friend gets it on join; already owned — the money returns.

**Cases with the mouse — `/ibe editor` → Cases** — click an item in your inventory to add it, clicks change the chance and rarity, money, ranks, keys and totems are buttons, the map is chosen on top. Your existing cases open at once. Kits are filled the same way.

**`/ibe doctor`** — finds money loops (buy cheap, sell dear, through crafting too), worlds without a map, broken prizes and yml files. Changes nothing.

**Shops from ShopGUI+ and EconomyShopGUI** — `/ibe import shopgui` or `/ibe import economyshopgui`, a preview, then `/ibe confirm`: every section becomes a menu.

**Off until you turn them on**
- `web-panel.manage` — money, `/sell` prices and features from the web panel, every action is logged.
- `daily-report` — a daily economy summary in Discord; `/ibe report` shows it now.
- `wipe-schedule` — a money wipe by date with warnings, a backup, the season saved to the hall of fame and prizes for the best.

**Safer wipes** — before any wipe money from orders, bids, term deposits and bounties is returned and reset with the rest, and old banknotes of that map stop working (`seasons.clear-frozen`), so money can't be carried through.

**In the hub** the new holograms show and open the chosen map: `/ibholo create ct contracts anarchy`, `/ibholo create ac achievements survival`, `/ibholo create la liveauction`. The feature list in `/ibe setup` and `/ibe editor` has every new feature, each with its own icon.

**Back buttons** in the new menus and in the auction, market, orders and top: back where you came from and to the main menu. The Nether and the End of the main world (`DIM-1`, `DIM1` on Forge/NeoForge servers) belong to its map by themselves.

All commands, permissions and placeholders: [full lists](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#all-lists)

Guide with examples: [achievements](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#achievements) · [contracts](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#contracts) · [live auction](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#live-auction) · [cases with the mouse](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#case-editor) · [scheduled wipe](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#wipe-schedule) · [all settings](https://github.com/mdreval/IBEconomy/blob/main/docs/CONFIG.md#v151)

---

**Русский**

Достижения, коллекции, контракты сервера, живой аукцион, личная статистика, подарки друзьям и кейсы мышкой. Замените jar и перезапустите сервер: настройки, цены и кейсы останутся прежними, новые разделы сами допишутся в `config.yml` с пояснениями.

**Файлы плагина теперь разложены по папкам, и плагин делает это сам.** Замените jar и запустите сервер: при первом запуске он создаст `shops/`, `cases/`, `holograms/`, `game/`, `data/` и перенесёт каждый файл на место.
- Руками ничего делать не нужно, ничего не сломается: изменённые цены, торговцы, кейсы, наборы и голограммы остаются такими, как вы их написали, меняется только место.
- Балансы (`data.db`), `config.yml`, `currencies/`, `lang/` и `menus/` никуда не переезжают.
- Тексты в `lang/`, которые вы не меняли, обновятся до новых; свои тексты останутся вашими.
- `FILES.txt` в папке плагина подскажет, что где лежит. Чтобы вернуться на 1.5.0, нужна копия `plugins/IBEconomy`, сделанная до обновления: старая версия не знает новых мест.

**Достижения — `/achievements`**
- Десять готовых целей, отдельно на каждой карте, в хабе ничего не засчитывается: заработать 1 000 / 50 000 / 1 000 000, продать 500 предметов, добыть 1 000 руды, убить 500 мобов, 20 заданий, 10 сделок на аукционе, 25 кейсов, 30 дней `/daily` подряд. Награды: деньги, ключи и титул «Магнат» (`%ibeco_title%`). Свои цели — `game/achievements.yml`.

**Коллекции — `/collections`**
- Сдайте набор предметов, можно по частям, и получите деньги и ключ. Десять готовых: пять для Анархии, пять для Выживания. Свои — мышкой: `/ibe editor` → Коллекции. Файл `game/collections.yml`.

**Контракты сервера — `/contracts`**
- «5000 железа за 24 часа»: вся карта сдаёт вместе, награда делится по вкладу, не успели — сданное оплачивается. Плагин сам начинает случайные контракты, или создайте мышкой: `/ibe editor` → Контракты.
```text
/contracts start iron anarchy
/contracts stop 3
```

**Живой аукцион — `/bid`**
- Раз в час сервер продаёт редкий лот на случайной карте с игроками. Ставки кнопками в чате и в окне, даже из хаба, перебитая сразу возвращается, деньги победителя уходят в казну. Лоты — `shops/live-auction.yml`. Обычный `/ah` не меняется.

**Моя статистика — `/mystats`** — откуда пришли и куда ушли деньги за сегодня, 7 или 30 дней, со столбиками. `/history` остаётся.

**Подарки** — правый клик по товару в `/donateshop` или кнопка «Подарить другу». Друг не в сети — получит при входе; уже есть — деньги вернутся.

**Кейсы мышкой — `/ibe editor` → Кейсы** — клик по вещи в своём инвентаре добавляет её, клики меняют шанс и редкость, деньги, привилегии, ключи и тотемы — кнопками, карта выбирается сверху. Ваши кейсы открываются сразу. Наборы (киты) собираются так же.

**`/ibe doctor`** — находит печать денег (купил дёшево, продал дороже, в том числе через крафт), миры без карты, нерабочие призы и сломанные yml. Ничего не меняет.

**Магазины из ShopGUI+ и EconomyShopGUI** — `/ibe import shopgui` или `/ibe import economyshopgui`, предпросмотр, затем `/ibe confirm`: каждый раздел станет меню.

**Выключено, пока не включите сами**
- `web-panel.manage` — деньги, цены `/sell` и функции с веб-панели, каждое действие записывается.
- `daily-report` — ежедневная сводка экономики в Discord; `/ibe report` покажет сейчас.
- `wipe-schedule` — вайп денег по дате с предупреждениями, копией, сезоном в зале славы и призами лучшим.

**Вайп надёжнее** — перед любым вайпом деньги из заявок, ставок, вкладов и наград за голову возвращаются и обнуляются вместе с остальными, а старые чеки этой карты перестают действовать (`seasons.clear-frozen`): пронести деньги не получится.

**В хабе** новые голограммы показывают и открывают выбранную карту: `/ibholo create ct contracts anarchy`, `/ibholo create ac achievements survival`, `/ibholo create la liveauction`. В списке функций в `/ibe setup` и `/ibe editor` есть все новые функции, у каждой свой значок.

**Кнопки «Назад»** в новых меню, на аукционе, бирже, в заявках и топе: туда, откуда пришли, и в главное меню. Ад и край главного мира (`DIM-1`, `DIM1` на серверах Forge/NeoForge) сами относятся к его карте.

Все команды, права и плейсхолдеры: [полные списки](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#all-lists)

Гайд с примерами: [достижения](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#achievements) · [контракты](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#contracts) · [живой аукцион](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#live-auction) · [кейсы мышкой](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#case-editor) · [вайп по расписанию](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#wipe-schedule) · [все настройки](https://github.com/mdreval/IBEconomy/blob/main/docs/CONFIG.ru.md#v151)
