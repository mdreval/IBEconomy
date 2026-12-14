<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.4.2" alt="IB Economy"></p>

## IB Economy 1.4.2

**English**

Hologram improvements. Replace the jar and restart; nothing to change in the configs (works over 1.4.1 as it is).

**Many lines in one command** — `/ibholo text <name> add line one\nline two\nline three` adds every line at once (`\n` between them).

**Several settings in one command** — `/ibholo set <name> width 340 padding 6 padding-top 0.3 padding-bottom 0.3`.

**A hologram that doesn't turn** — `/ibholo set <name> facing fixed` freezes it facing the spot you stand on; `facing north|south|east|west` or degrees, `facing vertical` (turns only left and right), `facing player` (follows, as before).

**A complete hologram guide in holograms-templates.yml** — the description at the top of the file now lists every setting (background-mode, line-spacing, fractional padding, facing...), every line token and animation, background colours, icons, commands and a ready-to-copy template. On the first 1.4.2 start the old description is replaced once by itself; your templates are not touched. Every template now has `facing: player` (as before) — your templates get it automatically too, so you just change it to `north`, degrees or `vertical`.

**Fractional padding on personal holograms** — `padding-top` / `padding-bottom` of `0.3`, `0.5`, `1.5` now work on personal holograms too (`balance`, `daily`, `welcome`, `world-hub`): every player gets thin strips of the background above and below their own copy. Before, only the whole part counted there.

**Русский**

Улучшения голограмм. Замените jar и перезапустите сервер; в конфигах ничего менять не нужно (ставится поверх 1.4.1 как есть).

**Много строк одной командой** — `/ibholo text <имя> add первая\nвторая\nтретья` добавляет все строки сразу (`\n` между ними).

**Несколько настроек одной командой** — `/ibholo set <имя> width 340 padding 6 padding-top 0.3 padding-bottom 0.3`.

**Голограмма, которая не поворачивается** — `/ibholo set <имя> facing fixed` замораживает её лицом к месту, где вы стоите; `facing north|south|east|west` или градусы, `facing vertical` (только влево-вправо), `facing player` (следит, как раньше).

**Полное описание голограмм в holograms-templates.yml** — в шапке файла теперь все настройки (background-mode, line-spacing, дробные отступы, facing...), все вставки в строки и анимации, цвета фона, значки, команды и готовый шаблон для копирования. При первом запуске 1.4.2 старая шапка заменяется сама один раз; ваши шаблоны не трогаются. Во всех шаблонах теперь есть `facing: player` (как раньше) — в ваши шаблоны он тоже допишется сам, останется только поменять на `north`, градусы или `vertical`.

**Дробные отступы у личных голограмм** — `padding-top` / `padding-bottom` вида `0.3`, `0.5`, `1.5` теперь работают и у личных голограмм (`balance`, `daily`, `welcome`, `world-hub`): каждый игрок видит тонкие полосы фона над и под своей копией. Раньше там учитывалась только целая часть.
