<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.4.7" alt="IB Economy"></p>

## IB Economy 1.4.7

**English**

Kits grow up: their own file, claiming by command and click, cooldowns, prices, a countdown placeholder and import from CMI — IB Economy can now replace CMI kits. Replace the jar and restart: kits you wrote in `config.yml` in 1.4.6 move to `kits.yml` by themselves.

**Kits in their own file — `kits.yml`**
- Every kit lives in `plugins/IBEconomy/kits.yml`, with every option described at the top and 4 ready examples (off): a starter kit, a daily kit, the same kit for money, a VIP kit. `/ibkits reload` after editing.
- `config.yml` (`join-kits`) keeps only the general switches. Kits from 1.4.6 (`join-kits.kits`) move to `kits.yml` on the first start; the old section stays untouched but is no longer read.

**Three ways to get a kit**
- By itself on join — `on-join: true` (as in 1.4.6).
- By command — `/ibkit <kit>`; `/ibkit` alone lists your kits and how long to wait (permission `ibeconomy.kit`, everyone).
- By click on a hologram, NPC or menu button — the new action `kit:<kit>`: `/ibholo set welcome click kit:daily`, `/ibtrader set kits action kit:daily`, `[action] kit:daily`.

**Cooldowns, prices, colours**
- `repeat-hours`: `0` — once forever, `24` — once a day, `-1` — no limit. `per-map` — separately on every map.
- `price` + `currency` — a paid kit (the player's map money, goes to the treasury).
- Items: `color` for leather armour (`10511680`, `"#A06540"`, `"160,101,64"`) and `unbreakable` — in kits and in custom menus.

**Countdown placeholder**
- `%ibeco_kit_<kit>%` — time left (`23h 14m`), "Ready" or "Taken"; `%ibeco_kit_<kit>_ready%` — true/false. Works in IB Economy holograms and through PlaceholderAPI.

```yaml
# kits.yml
daily:
  claim: true
  repeat-hours: 24
  items:
    pickaxe: {material: STONE_PICKAXE}
    boots: {material: LEATHER_BOOTS, color: 10511680}
    beef: {material: COOKED_BEEF, amount: 64}
daily-pay:
  claim: true
  repeat-hours: -1
  price: 1000
  items:
    beef: {material: COOKED_BEEF, amount: 64}
```

**Import from CMI**
- `/ibkits import cmi` reads `plugins/CMI/Kits` (or `/ibkits import cmi <file>`): items, enchantments, leather colours, `Delay` → `repeat-hours`, `MoneyCost` → `price`, the permission from `Conditions`, `Commands` → actions. Existing kits are kept; `overwrite` replaces them.
- In holograms: `command:kit startib` → `kit:startib`, `%cmi_user_kitcd_startib%` → `%ibeco_kit_startib%`, `/kit startpay` → `/ibkit startpay`.

**Fixes**
- Holograms and NPCs now accept the actions `spawn`, `hub`, `world:<name>`, `connect:<server>` (they worked in menus, but `/ibholo set … click` and `/ibtrader set … action` refused them).

**Русский**

Наборы выросли: свой файл, получение командой и кликом, перезарядка, цена, плейсхолдер отсчёта и импорт из CMI — IB Economy теперь может заменить киты CMI. Замените jar и перезапустите: наборы, прописанные в `config.yml` в 1.4.6, сами переедут в `kits.yml`.

**Наборы в своём файле — `kits.yml`**
- Все наборы — в `plugins/IBEconomy/kits.yml`: каждая настройка описана в начале, 4 готовых примера (выключены): набор новичка, ежедневный, тот же за деньги, VIP. После правки — `/ibkits reload`.
- В `config.yml` (`join-kits`) — только общие настройки. Наборы из 1.4.6 (`join-kits.kits`) переезжают в `kits.yml` при первом запуске; старый раздел не трогается, но больше не читается.

**Три способа получить набор**
- Сам при входе — `on-join: true` (как в 1.4.6).
- Командой — `/ibkit <набор>`; просто `/ibkit` — ваши наборы и сколько ждать (право `ibeconomy.kit`, у всех).
- Кликом по голограмме, NPC или кнопке меню — новое действие `kit:<набор>`: `/ibholo set welcome click kit:daily`, `/ibtrader set kits action kit:daily`, `[action] kit:daily`.

**Перезарядка, цена, цвета**
- `repeat-hours`: `0` — один раз навсегда, `24` — раз в сутки, `-1` — без ограничения. `per-map` — отдельно на каждой карте.
- `price` + `currency` — платный набор (деньги карты игрока, уходят в казну).
- Предметы: `color` для кожаной брони (`10511680`, `"#A06540"`, `"160,101,64"`) и `unbreakable` — в наборах и в своих меню.

**Плейсхолдер отсчёта**
- `%ibeco_kit_<набор>%` — сколько ждать (`23h 14m`), «Готово» или «Уже получен»; `%ibeco_kit_<набор>_ready%` — true/false. Работают в голограммах IB Economy и через PlaceholderAPI.

```yaml
# kits.yml
daily:
  claim: true
  repeat-hours: 24
  items:
    pickaxe: {material: STONE_PICKAXE}
    boots: {material: LEATHER_BOOTS, color: 10511680}
    beef: {material: COOKED_BEEF, amount: 64}
daily-pay:
  claim: true
  repeat-hours: -1
  price: 1000
  items:
    beef: {material: COOKED_BEEF, amount: 64}
```

**Импорт из CMI**
- `/ibkits import cmi` читает `plugins/CMI/Kits` (или `/ibkits import cmi <файл>`): предметы, чары, цвет кожаной брони, `Delay` → `repeat-hours`, `MoneyCost` → `price`, право из `Conditions`, `Commands` → действия. Уже существующие наборы сохраняются; `overwrite` — заменить.
- В голограммах: `command:kit startib` → `kit:startib`, `%cmi_user_kitcd_startib%` → `%ibeco_kit_startib%`, `/kit startpay` → `/ibkit startpay`.

**Исправления**
- Голограммы и NPC теперь принимают действия `spawn`, `hub`, `world:<мир>`, `connect:<сервер>` (в меню они работали, а `/ibholo set … click` и `/ibtrader set … action` их отклоняли).
