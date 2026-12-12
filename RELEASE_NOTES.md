<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.3.2" alt="IB Economy"></p>

## IB Economy 1.3.2

**English**

Replace the jar and restart the server.

- New placeholders for case keys, handy for TAB and scoreboards: `%ibeco_case_keys%` — all virtual keys, `%ibeco_case_keys_items%` — all key items in the inventory, `%ibeco_case_keys_total%` — both together. Add `_<template>` for one case: `%ibeco_case_keys_legendary%`, `%ibeco_case_keys_items_legendary%`, `%ibeco_case_keys_total_legendary%`.
- Your own cases in game, without editing the file: `/ibcase template create <id> [copy-from]`, `set <id> <setting> <value>` (name, icon, price, currency, key, free-every-hours, daily-limit, animation, effect, effect-color, above, hologram; `default` — back to `config.yml`), `removeitem <id> <number>`, `delete <id>`, `info <id>`. Prizes from your hand — `/ibcase additem` as before. Admins see prize numbers in the case menu.
- The names `items` and `total` belong to the placeholders: the command refuses them, and a case named so by hand in `cases-templates.yml` is renamed to `items1` / `total1` on start (placed cases follow). A case without prizes can't be opened and says so.

**Русский**

Замените jar и перезапустите сервер.

- Новые плейсхолдеры ключей от кейсов — для TAB и скорборда: `%ibeco_case_keys%` — все виртуальные ключи, `%ibeco_case_keys_items%` — все ключи-предметы в инвентаре, `%ibeco_case_keys_total%` — всё вместе. С `_<шаблон>` в конце — один кейс: `%ibeco_case_keys_legendary%`, `%ibeco_case_keys_items_legendary%`, `%ibeco_case_keys_total_legendary%`.
- Свои кейсы прямо в игре, без правки файла: `/ibcase template create <id> [копия-из]`, `set <id> <настройка> <значение>` (name, icon, price, currency, key, free-every-hours, daily-limit, animation, effect, effect-color, above, hologram; `default` — вернуть как в `config.yml`), `removeitem <id> <номер>`, `delete <id>`, `info <id>`. Призы из руки — `/ibcase additem`, как раньше. Админы видят номера призов в меню кейса.
- Имена `items` и `total` заняты плейсхолдерами: команда их не примет, а кейс с таким именем, вписанный в `cases-templates.yml` руками, при запуске переименуется в `items1` / `total1` (поставленные кейсы переедут вместе с ним). Кейс без призов не открывается и пишет об этом.
