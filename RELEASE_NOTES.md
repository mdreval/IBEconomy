<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.3.3" alt="IB Economy"></p>

## IB Economy 1.3.3

**English**

Replace the jar and restart the server.

- **Casino** — nine games in one `/casino` menu: coin flip, jackpot, rock-paper-scissors (between players), crash, roulette, mines, tower, slots on blocks and blackjack (against the server). **Off by default:** `casino.enabled: true` in `config.yml`.
- Every server game has a daily limit (`daily-plays: 10`), plus an optional daily loss limit, the server's edge (`house-edge: 10` in crash, mines, tower) and a fee from player games to the treasury. Only the primary currency unless `allow-extra-currencies: true`. `ibeconomy.casino.unlimited` removes the play limit.
- Slot machines on any block: `/slots create <id>`. Hologram templates `casino`, `coinflip`, `jackpot`, `crash`, `roulette`; buttons and NPCs with `casino` / `casino:<game>`; a new `croupier` trader preset. New placeholders: stats, plays left, tops, live rounds — full list in the [guide](docs/GUIDE.md#casino).
- A hologram, button, NPC or slot machine with a map plays for that map even in the hub (`/ibholo create jackpot virus`, `casino:crash:virus`, `/slots create lucky1 virus`). `casino.disabled-maps: [hub]` (default) closes the casino for chosen maps.
- **Cases for any map:** the price and money prizes go to the case's map. A case in the hub can pay to another map: `/ibcase create spawn1 donate virus`. `cases.disabled-maps: [hub]` — an old hub case without a map says it doesn't work there; place it again with a map.
- The old `coinflip:` section moves into `casino.coinflip` by itself (command, limits, fee, aliases). If the coin flip was on, the casino turns on with only the coin flip.

**Русский**

Замените jar и перезапустите сервер.

- **Казино** — девять игр в одном меню `/casino`: монетка, джекпот, камень-ножницы-бумага (между игроками), краш, рулетка, мины, башня, слоты на блоках и блэкджек (против сервера). **По умолчанию выключено:** `casino.enabled: true` в `config.yml`.
- У каждой игры против сервера дневной лимит (`daily-plays: 10`), а ещё дневной лимит проигрыша (по желанию), преимущество сервера (`house-edge: 10` в краше, минах, башне) и налог с игр между игроками в казну. Только основная валюта, пока не включено `allow-extra-currencies: true`. `ibeconomy.casino.unlimited` снимает лимит игр.
- Игровые автоматы на любом блоке: `/slots create <id>`. Шаблоны голограмм `casino`, `coinflip`, `jackpot`, `crash`, `roulette`; кнопки и NPC через `casino` / `casino:<игра>`; новая заготовка торговца `croupier`. Новые плейсхолдеры: статистика, остаток игр, топы, текущие раунды — полный список в [гайде](docs/GUIDE.ru.md#casino).
- Голограмма, кнопка, NPC или автомат с картой играют за эту карту даже в хабе (`/ibholo create jackpot virus`, `casino:crash:virus`, `/slots create lucky1 virus`). `casino.disabled-maps: [hub]` (по умолчанию) закрывает казино на выбранных картах.
- **Кейсы за любую карту:** цена и денежные призы идут на карту кейса. Кейс в хабе может платить на другую карту: `/ibcase create spawn1 donate virus`. `cases.disabled-maps: [hub]` — старый кейс в хабе без карты пишет, что там не работает; поставьте его заново с картой.
- Старый раздел `coinflip:` сам переносится в `casino.coinflip` (команда, пределы, налог, псевдонимы). Если монетка была включена, казино включится только с монеткой.
