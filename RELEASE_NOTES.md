<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.5.2" alt="IB Economy"></p>

## IB Economy 1.5.2

**English**

**Clans.** Players unite in clans, no extra plugin needed. `/clan` opens everything in one menu.

- One clan for the whole server; the bank, storage and homes are separate on every map, so money and items never cross maps.
- Roles with rights and daily limits, invites and requests, clan chat `/cc`, homes, 6 levels, tops and holograms `clans-top`, `clans-money`, `clans-kills`.
- Bank with a weekly fee, a percent of earnings and a journal. Storage: one person moves items, the others look, so nothing is duplicated.
- Clan rubies: anyone puts them in, nobody takes them out. They buy tag styles, an icon, a new name, a second home.
- `/privat clan`: open your private to the clan: a table of roles and actions (doors, chests, building), green is allowed, red is denied. Who leaves the clan loses access at once.
- Tags in TAB and chat: `%ibeco_clan_tag_%`, 29 styles, add your own in `clans/clans.yml`.
- `/clanadmin` for admins. One switch turns clans on or off: `/ibe editor` → Features → Clans, or `clan-system.enabled`.
- With SimpleClans, Towny, Factions, Lands and others own clans stay off by themselves and `/clanbank` works as before.

![Clans](https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.2-clans.png)

**[Tags in TAB and CMI chat](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#clan-tab-chat)** · **[Clans step by step](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#clan-system)** · **[All holograms with commands](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#all-holograms)**

**Your maps on different servers, one economy.** The hub on one server, Anarchy on another, Survival on a third: now they share more than money.

- Shared by all servers: the auction and `/mail`, parcels, buy orders, contracts, the live auction, market prices and price history, floating `/sell` prices, gifts, prizes, global boosters.
- From the hub players look at any map's auction, orders, market and contracts, buy and bid. The money is that map's, the item waits on that map.
- Nothing is doubled or lost: exactly one server takes a lot, a letter or a prize from the database. If the database is down, deals stop and money and items stay with the player.
- Taxes, the lottery and wipes are done by one server, chosen by itself; if it stops, another takes over. Leave `network.run-global-tasks: true` everywhere.
- `/ibe network` shows all servers, `/ibe doctor` checks names, versions, currencies and maps of the whole network, `/ibe import sqlite` moves everything from `data.db` to MySQL.

One server? Nothing changes: no MySQL, files as before. Already on a network? Update all servers together: lots, mail, orders and contracts move into the database on the first start.

**[Step-by-step network guide](https://github.com/mdreval/IBEconomy/blob/main/docs/NETWORK.md)** with ready examples for three servers.

**Donation market, top kills and playtime.**

- `/dmarket`: players sell items to each other for rubies. The auction `/ah` is for game money now; ruby lots that were there move to the market by themselves.
- The auction and the market show every item once; a click opens all offers of that item from different players. `group-items: false` — all lots mixed.
- Top kills and top playtime for every map: day, week, since the wipe, all time. `/topkills`, `/toponline`, holograms `kills-top` and `online-top`. The same victim again, one IP and AFK time don't count.
- Tops of the whole server: kills, playtime and money of all maps together, and a hall of fame of all seasons. `/ibholo create kills-top all`, `online-top all`, `top all`, `halloffame all`.
- Rewards for these tops: day, week and the end of the wipe, each with its own currency. The board: `/ibholo create awards`. **After an update they are off:** check the numbers and set `top-rewards.activity.enabled: true`.
- Labels above NPCs, cases and statues can be hidden, moved, scaled or rewritten, even above old ones: `/ibtrader holo`, `/ibcase holo`, `/ibstatue holo`. In the case editor there is a button.
- One new progress bar `▰▰▰▱▱▱` everywhere, set in `progress-bar`. Buyers no longer have the useless Buy/Sell switch: any click sells.
- **Private blocks, the new standard for everyone.** The strongest one, netherite, is 71×71 now and is only bought for 20 rubies in `/privat shop`; a crafted one is a normal block. Iron, gold, diamond and emerald are no longer sold: they are crafted or bought from players. This happens once on every server, whatever the prices were. Placed privates keep their size.
- From the hub `/privat shop` asks for a map and the block waits in `/mail` there. `/ibmenu` has a Private blocks button. Anarchy and Survival have their own switches in `/ibe editor` → Features. If a block did not make a private, the player is told why.
- `/privat holo off` or the button in the private's menu: an owner removes the label above their block or picks its lines (owner, size, hearts...), free of charge.
- Fixed: `/ibholo create button shop` (auction, quests, market...) placed the full hologram instead of a button.

**Coming in 1.5.3: a big clan update** (planned, details may change). Heart of the Clan, a base with upgrades and upkeep; raids on Anarchy; clan quests, boosters and salaries; clan wars with stakes, alliances, capture points, a clan hall of fame.

**[Details](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#v152)**

---

**Русский**

**Кланы.** Игроки объединяются в кланы, отдельный плагин не нужен. `/clan` открывает всё в одном меню.

- Клан один на весь сервер; казна, склад и дома у каждой карты свои, поэтому деньги и вещи между картами не переходят.
- Роли с правами и дневными лимитами, приглашения и заявки, чат клана `/cc`, дома, 6 уровней, топы и голограммы `clans-top`, `clans-money`, `clans-kills`.
- Казна со взносом раз в неделю, процентом с заработка и журналом. Склад: вещи перекладывает один, остальные смотрят, поэтому ничего не двоится.
- Рубины клана: кладёт любой, снять не может никто. На них покупают стили тега, значок, новое название, второй дом.
- `/privat clan`: откройте свой приват клану: таблица ролей и действий (двери, сундуки, стройка), зелёное — разрешено, красное — запрещено. Кто вышел из клана, сразу теряет доступ.
- Теги в TAB и чате: `%ibeco_clan_tag_%`, 29 стилей, свои добавляются в `clans/clans.yml`.
- `/clanadmin` для админов. Кланы включаются и выключаются одним переключателем: `/ibe editor` → Функции → Кланы или `clan-system.enabled`.
- Если стоит SimpleClans, Towny, Factions, Lands и другие, свои кланы сами не включаются, а `/clanbank` работает как раньше.

![Кланы](https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.2-clans.png)

**[Теги в табе и чате CMI](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#clan-tab-chat)** · **[Кланы шаг за шагом](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#clan-system)** · **[Все голограммы с командами](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#all-holograms)**

**Карты на разных серверах, экономика одна.** Хаб на одном сервере, Анархия на другом, Выживание на третьем: теперь у них общие не только деньги.

- Общие для всех серверов: аукцион и `/mail`, посылки, заявки, контракты, живой аукцион, цены биржи и история цен, плавающие цены `/sell`, подарки, призы, общие бустеры.
- Из хаба игроки смотрят аукцион, заявки, биржу и контракты любой карты, покупают и делают ставки. Деньги — той карты, вещь ждёт на той карте.
- Ничего не удваивается и не теряется: лот, письмо или приз забирает из базы ровно один сервер. База недоступна — сделки останавливаются, деньги и вещи остаются у игрока.
- Налоги, лотерею и вайп делает один сервер, он выбирается сам; если он выключится, его заменит другой. Оставьте `network.run-global-tasks: true` везде.
- `/ibe network` показывает все серверы, `/ibe doctor` проверяет имена, версии, валюты и карты всей сети, `/ibe import sqlite` переносит всё из `data.db` в MySQL.

Один сервер? Ничего не меняется: MySQL не нужен, файлы как раньше. Уже есть сеть? Обновите все серверы вместе: лоты, почта, заявки и контракты переедут в базу при первом запуске.

**[Гайд по сети шаг за шагом](https://github.com/mdreval/IBEconomy/blob/main/docs/NETWORK.ru.md)** с готовыми примерами на три сервера.

**Донатный маркет, топ убийств и онлайна.**

- `/dmarket`: игроки продают вещи друг другу за рубины. Аукцион `/ah` теперь за игровые деньги; рубиновые лоты, которые там стояли, сами переезжают на маркет.
- На аукционе и маркете каждый предмет показан один раз; клик открывает все предложения этого предмета от разных игроков. `group-items: false` — все лоты вперемешку.
- Топ убийств и топ онлайна у каждой карты: день, неделя, с вайпа, всё время. `/topkills`, `/toponline`, голограммы `kills-top` и `online-top`. Та же жертва подряд, один IP и время AFK не считаются.
- Топы всего сервера: убийства, онлайн и деньги всех карт вместе и зал славы за все сезоны. `/ibholo create kills-top all`, `online-top all`, `top all`, `halloffame all`.
- Награды за эти топы: за день, неделю и в конце вайпа, у каждого срока своя валюта. Табло: `/ibholo create awards`. **После обновления они выключены:** проверьте суммы и поставьте `top-rewards.activity.enabled: true`.
- Надписи над NPC, кейсами и статуями можно убрать, сдвинуть, увеличить или переписать, даже над давно стоящими: `/ibtrader holo`, `/ibcase holo`, `/ibstatue holo`. В редакторе кейсов есть кнопка.
- Новая шкала прогресса `▰▰▰▱▱▱` везде, настраивается в `progress-bar`. У скупщиков больше нет ненужного переключателя «покупка / продажа»: любой клик продаёт.
- **Блоки приватов: новый стандарт у всех.** Самый сильный, незеритовый, теперь 71×71 и только покупается за 20 рубинов в `/privat shop`; скрафченный — обычный блок. Железо, золото, алмаз и изумруд больше не продаются: их крафтят или покупают у игроков. Это происходит один раз на каждом сервере, какие бы цены там ни стояли. Уже стоящие приваты остаются прежнего размера.
- Из хаба `/privat shop` спрашивает карту, блок ждёт в `/mail` на ней. В `/ibmenu` есть кнопка «Блоки приватов». У Анархии и Выживания свои выключатели в `/ibe editor` → Функции. Если блок не создал приват, игрок видит почему.
- `/privat holo off` или кнопка в меню привата: хозяин бесплатно убирает надпись над своим блоком или выбирает строки (хозяин, размер, сердечки...).
- Исправлено: `/ibholo create button shop` (auction, quests, market...) ставила полную голограмму вместо кнопки.

**В 1.5.3 ждите большое обновление кланов** (планы, детали могут измениться). «Сердце клана» — база с улучшениями и содержанием; рейды на Анархии; задания клана, усилители и зарплаты; войны кланов со ставками, союзы, точки захвата, зал славы кланов.

**[Подробнее](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#v152)**
