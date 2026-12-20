<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.4.4" alt="IB Economy"></p>

## IB Economy 1.4.4

**English**

Cleanup of inactive players, a private tax instead of "claim rent", a map choice and a Main menu button in admin menus, and a safer config.yml. Replace the jar and restart: the new settings are added to `config.yml` by themselves (`config-version: 16`), your values are kept.

**Privates of inactive players — `/privat cleanup`**
- `/privat cleanup` shows the block privates of players who haven't been online for 180+ days (half a year): owner, world, coordinates, days away. Nothing is removed yet.
- `/privat cleanup 180 confirm` removes them: the block, the WorldGuard region and the record, even in unloaded chunks — no need to search a huge map.
- Any number of days (`/privat cleanup 90`, `365`) and one map only (`/privat cleanup 365 survival`).
- Online players and players the server has never seen are never touched. Report: `plugins/IBEconomy/cleanup/privates.log`.
- Automatic cleanup, off by default: `private-blocks.cleanup.auto: true` — once a day privates of players away a year (`auto-days: 365`) are removed.
- Permission `ibeconomy.privat.admin`.

**Homes of inactive owners — `/realty cleanup`**
- `/realty cleanup` shows bought (not rented) homes of owners away 180+ days and how much each gets back; `/realty cleanup 180 confirm` takes them.
- Not less than half a year: fewer than `realty.cleanup.min-days` (180) days is refused.
- The home goes back on sale at its price, and the owner gets `refund-percent` % of the price back (75 by default — 50, 40, 0, any number) on the home map's balance.
- Rentals are not touched — they end by themselves. Report: `plugins/IBEconomy/cleanup/realty.log`.
- Automatic cleanup, off by default: `realty.cleanup.auto: true` — once a day homes of owners away a year are taken.
- Permission `ibeconomy.realty.admin`.

**Recurring payments: a private tax instead of "claim rent"**
- Privates are bought forever, so the example is now an optional **private tax**: `privat-tax` — 50$ a week for every block private (`%ibeco_privat_count%`, works without PlaceholderAPI). Off by default.
- Payment names in the player's language: `name: "{t:sub-name-privat-tax}"` ("Private tax"), `{t:sub-name-vip}` ("VIP fee"), or any own text.
- Every payment has its own `enabled`. Nothing to pay (0 privates) — nothing is charged and there's no message.
- On the first 1.4.4 start the section updates itself, your values stay:
  - the unchanged `claim-rent` example (GriefPrevention) → `privat-tax`, off; the section description is updated;
  - a `claim-rent` you changed keeps its settings but gets the "Private tax" name in the player's language, and its old "Claim rent is not paid" msg line is removed (the plugin tells the player itself, in their language);
  - `vip-fee`: a translated name; unchanged (1000, `group.vip`, 30 days) — `enabled: false`, changed — `enabled: true`;
  - every payment without an `enabled` line gets `enabled: true` — your payments keep working.

**Admin menu: dollars on the right map**
- In `/ibeconomy menu` → player the new **Map** button (bottom right) picks where per-map money (dollars) is given and taken: left click — next map, right click — previous. Balances are shown for that map.
- The hub (`no-income-maps`) is never offered: if the player is in the hub, the first map with money is picked. Global currencies (rubies) work as before.

**"≡ Main menu" button in chest menus**
- Bank, history, the admin player list and every feature chest menu (shops, lists...) get a compass bottom-left: back to the main menu, to the same section (normal or admin) the player came from.
- The button is only put into a free slot. Off: `menu.home-button: false`.

**Safer config.yml**
- Settings files are written safely: first to a temp file, then replaced in one step, so a server stop in the middle can no longer leave an empty file.
- Before every one-time upgrade a copy is kept in `plugins/IBEconomy/backups/config/` (`config-v<version>-<date>.yml`), and every start keeps `config-last-good.yml`. If `config.yml` is ever missing or empty, it is restored from that copy instead of becoming the default config.

**Русский**

Очистка за неактивность, налог на приват вместо «аренды привата», выбор карты и кнопка «Главное меню» в меню админа, надёжнее config.yml. Замените jar и перезапустите сервер: новые настройки допишутся в `config.yml` сами (`config-version: 16`), ваши значения сохранятся.

**Приваты неактивных игроков — `/privat cleanup`**
- `/privat cleanup` показывает блоки-приваты тех, кто не заходил 180+ дней (полгода): владелец, мир, координаты, сколько дней не заходил. Пока ничего не удаляется.
- `/privat cleanup 180 confirm` удаляет их: блок, регион WorldGuard и запись, даже в незагруженных чанках — искать по огромной карте не нужно.
- Любой срок (`/privat cleanup 90`, `365`) и одна карта (`/privat cleanup 365 survival`).
- Игроки в сети и те, кого сервер ни разу не видел, не трогаются. Отчёт: `plugins/IBEconomy/cleanup/privates.log`.
- Автоочистка, выключена по умолчанию: `private-blocks.cleanup.auto: true` — раз в сутки удаляются приваты тех, кто не заходил год (`auto-days: 365`).
- Право `ibeconomy.privat.admin`.

**Дома неактивных владельцев — `/realty cleanup`**
- `/realty cleanup` показывает купленные (не арендованные) дома тех, кто не заходил 180+ дней, и сколько каждому вернётся; `/realty cleanup 180 confirm` снимает их.
- Не меньше полугода: меньше `realty.cleanup.min-days` (180) дней команда не примет.
- Дом снова в продаже по своей цене, а владельцу возвращается `refund-percent` % цены (по умолчанию 75 — можно 50, 40, 0, любое число) на баланс карты дома.
- Аренда не трогается — она и так кончается по сроку. Отчёт: `plugins/IBEconomy/cleanup/realty.log`.
- Автоочистка, выключена по умолчанию: `realty.cleanup.auto: true` — раз в сутки снимаются дома тех, кто не заходил год.
- Право `ibeconomy.realty.admin`.

**Регулярные платежи: налог на приват вместо «аренды привата»**
- Приваты покупаются навсегда, поэтому пример теперь — необязательный **налог на приват**: `privat-tax` — 50$ в неделю за каждый блок-приват (`%ibeco_privat_count%`, работает без PlaceholderAPI). По умолчанию выключен.
- Названия платежей на языке игрока: `name: "{t:sub-name-privat-tax}"` («Налог на приват»), `{t:sub-name-vip}` («Взнос за VIP») или любой свой текст.
- У каждого платежа свой `enabled`. Если платить нечего (0 приватов), ничего не списывается и сообщения нет.
- При первом запуске 1.4.4 раздел обновляется сам, ваши значения остаются:
  - нетронутый пример `claim-rent` (GriefPrevention) → `privat-tax`, выключен; описание раздела обновляется;
  - изменённый вами `claim-rent` остаётся со своими настройками, но получает название «Налог на приват» на языке игрока, а старая строка msg «Аренда привата не оплачена» убирается (плагин сам пишет игроку на его языке);
  - `vip-fee`: переводимое название; нетронутый (1000, `group.vip`, 30 дней) — `enabled: false`, изменённый — `enabled: true`;
  - каждый платёж без строки `enabled` получает `enabled: true` — ваши платежи работают как раньше.

**Меню админа: доллары на нужную карту**
- В `/ibeconomy menu` → игрок новая кнопка **«Карта»** (внизу справа) выбирает, где выдавать и снимать деньги по картам (доллары): ЛКМ — следующая карта, ПКМ — предыдущая. Балансы показываются для этой карты.
- Хаб (`no-income-maps`) не предлагается: если игрок в хабе, сразу выбрана первая карта с деньгами. Общие валюты (рубины) — как раньше.

**Кнопка «≡ Главное меню» в меню-сундуках**
- В банке, истории, списке игроков админ-меню и во всех меню-сундуках функций (магазины, списки...) внизу слева компас: назад в главное меню, в тот же раздел (обычный или админский), откуда пришли.
- Кнопка ставится только в свободную ячейку. Выключить: `menu.home-button: false`.

**Надёжнее config.yml**
- Файлы настроек записываются безопасно: сначала во временный файл, потом замена одним действием — выключение сервера посреди записи больше не оставит пустой файл.
- Перед каждым разовым обновлением копия сохраняется в `plugins/IBEconomy/backups/config/` (`config-v<версия>-<дата>.yml`), а каждый запуск — `config-last-good.yml`. Если `config.yml` вдруг пропал или пустой, он восстанавливается из этой копии, а не становится стандартным.
