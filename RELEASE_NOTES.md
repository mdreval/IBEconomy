<p align="center"><img src="https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/banner.png?v=1.5.3" alt="IB Economy"></p>

## IB Economy 1.5.3

**English**

**The big clan update.** Everything opens from `/clan`. Every part has its own switch: `/ibe editor` → Features → "Clans: …".

- **Heart of the Clan, `/clan base`.** The clan's own protected land on a map, 31×31 to 61×61, bought from the clan bank, with a daily upkeep. An empty bank keeps protection for 7 more days. WorldGuard 7 is needed.
- **Raids** only on maps from `raid-maps` (Anarchy). Explosions hurt the Heart, half as much when nobody from the clan is online. Repair, a shield, and 24 hours before a new base after destruction.
- **Rights on the base:** doors, chests and building for each role and for allies, PvP and entry switches. On raid maps PvP on a base is always on, and strangers are stopped only while the shield works.
- **Shield in two modes.** `parts`: 12 hours a day, taken in any parts and prolonged. `strict`: one purchase, then a pause. Hours, pauses and the price are in `clans/clans.yml` → `base.shield`, for example 12 hours of shield and 8 of pause. After 12 hours in a row there is always a break, 3 hours by default. [How it works](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#clan-shield)
- **Clan wars, `/clan war`.** Equal stakes are frozen, the winner takes both minus the tax. Preparation, up to 50 points or 3 days, draw, surrender.
- **Alliances, `/clan ally` and `/ac`.** Up to 3, no damage between allies, a shared chat.
- **Clan tasks:** 3 a week on every map, write your own in `clans/clans.yml` → `tasks`. **Boosters:** ×1.25 and ×1.5 for all members. **Salaries** by role once a week and a **bonus** to everyone.
- **Capture points:** `/clanadmin point create <name> [radius]`; the clan that holds a point earns every hour.
- **Clan hall of fame,** a top by war wins, holograms `clan-wars`, `clans-wins`, `clans-fame`, statues of clan leaders, `[Clan]` signs.
- **Input windows on Minecraft 1.21.6+.** Clan amounts, names and descriptions are typed in a window instead of the chat. Storage, tags, roles and lists stay chests. `menu.clan-dialogs: false` brings the chat back. [Details](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#clan-windows)
- New placeholders: `%ibeco_clan_wins%`, `_losses`, `_allies`, `_war`, `_war_score`, `_booster`, `_points`, `_base_level`, `_base_hp`.
- Fixed: buying from the hub said "inventory full" although the item simply waits in `/mail` on its map.
- **Fixed, important:** a Shift+click in a plugin menu could leave the menu icon (an anvil, a compass...) in the player's inventory. It concerned all menus, also in older versions, so please update.
- Fixed: a lottery hologram of another map sold tickets for the map the player stood on. Now `/lottery buy 5 anarchy` works from the hub.

![Clan base](https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.3-clan-base.png)

**After the update** the new parts are on if clans are on. Your values stay; new sections are added to `clans/clans.yml`. On a server network update all servers together.

**[Step by step with examples](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#clan-153)** · **[All holograms with commands](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.md#all-holograms)**

---

**Русский**

**Большое обновление кланов.** Всё открывается из `/clan`. У каждой части свой выключатель: `/ibe editor` → Функции → «Кланы: …».

- **«Сердце клана», `/clan base`.** Своя защищённая земля клана на карте, от 31×31 до 61×61, покупается из казны, каждый день берётся содержание. Казна пуста — защита держится ещё 7 дней. Нужен WorldGuard 7.
- **Рейды** только на картах из `raid-maps` (Анархия). Взрывы ранят Сердце, а если никого из клана нет в сети — вдвое слабее. Есть ремонт и щит; после разрушения новую базу можно поставить через 24 часа.
- **Права на базе:** двери, сундуки и стройка для каждой роли и для союзников, выключатели PvP и входа. На картах с рейдами PvP на базе включён всегда, а чужих не пускает только включённый щит.
- **Щит в двух режимах.** `parts`: 12 часов в сутки, берутся любыми частями, включённый щит можно продлить. `strict`: одна покупка, потом пауза. Часы, паузы и цена — в `clans/clans.yml` → `base.shield`, например 12 часов щит и 8 часов пауза. После 12 часов подряд всегда есть перерыв, по умолчанию 3 часа. [Как это работает](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#clan-shield)
- **Войны кланов, `/clan war`.** Равные ставки замораживаются, победитель забирает обе минус налог. Подготовка, бои до 50 очков или 3 дня, ничья, сдача.
- **Союзы, `/clan ally` и `/ac`.** До 3 союзников, без урона друг другу, с общим чатом.
- **Задания клана:** 3 в неделю на каждой карте, свои пишутся в `clans/clans.yml` → `tasks`. **Усилители:** ×1.25 и ×1.5 всем участникам. **Зарплаты** ролям раз в неделю и **премия** всем сразу.
- **Точки захвата:** `/clanadmin point create <имя> [радиус]`; клан, который держит точку, зарабатывает каждый час.
- **Зал славы кланов,** топ по победам в войнах, голограммы `clan-wars`, `clans-wins`, `clans-fame`, статуи лидеров кланов, таблички `[Clan]`.
- **Окна ввода на Minecraft 1.21.6+.** Суммы, названия и описание клана вписываются в окно, а не в чат. Склад, теги, роли и списки остаются сундуками. `menu.clan-dialogs: false` — снова чат. [Подробнее](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#clan-windows)
- Новые плейсхолдеры: `%ibeco_clan_wins%`, `_losses`, `_allies`, `_war`, `_war_score`, `_booster`, `_points`, `_base_level`, `_base_hp`.
- Исправлено: при покупке из хаба писалось «инвентарь полон», хотя вещь просто ждёт в `/mail` на своей карте.
- **Исправлено, важно:** Shift+клик в меню плагина мог оставить значок меню (наковальню, компас...) в инвентаре игрока. Это касалось всех меню, в том числе в прошлых версиях, поэтому обновитесь.
- Исправлено: голограмма лотереи другой карты продавала билеты той карты, где стоит игрок. Теперь `/lottery buy 5 anarchy` работает и из хаба.

![База клана](https://raw.githubusercontent.com/mdreval/IBEconomy/main/docs/images/gallery/1.5.3-clan-base.png)

**После обновления** новые части включены, если включены кланы. Ваши значения остаются, новые разделы добавляются в `clans/clans.yml`. В сети серверов обновите все серверы вместе.

**[Шаг за шагом с примерами](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#clan-153)** · **[Все голограммы с командами](https://github.com/mdreval/IBEconomy/blob/main/docs/GUIDE.ru.md#all-holograms)**
