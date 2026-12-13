<p align="center"><img src="images/banner.png" alt="IB Economy" width="760"></p>

<h1 align="center">IB Economy — Руководство</h1>

<p align="center">
<a href="GUIDE.md">English</a> · <b>Русский</b> · <a href="GUIDE.uk.md">Українська</a> · <a href="GUIDE.de.md">Deutsch</a> · <a href="GUIDE.es.md">Español</a> · <a href="GUIDE.fr.md">Français</a> · <a href="GUIDE.pl.md">Polski</a> · <a href="GUIDE.pt.md">Português</a> · <a href="GUIDE.tr.md">Türkçe</a> · <a href="GUIDE.zh.md">中文</a>
</p>

<p align="center">
Как работает каждая функция и как её настроить — по шагам.<br>
Каждая настройка со значением по умолчанию: <a href="CONFIG.ru.md"><b>справочник по настройкам</b></a> · Обзор: <a href="README.ru.md"><b>README</b></a>
</p>

---

<a id="contents"></a>
## Содержание

| | | |
|---|---|---|
| **1. [Начало работы](#getting-started)** | **6. [Приваты блоками](#block-privates)** | **11. [Топ, голограммы и экраны](#tops-and-screens)** |
| [Установка](#installation) · [Переезд](#moving-in) | **7. [Продажа регионов](#region-shop)** | [Топ](#top) · [Голограммы](#holograms) · [Приветствие](#join-greeting) |
| [Кто хранит деньги](#economy-provider) · [Сеть](#network) | **8. [Казна и налоги](#treasury-and-taxes)** | [Публичный топ](#public-top) · [Bedrock](#bedrock) · [Плейсхолдеры](#placeholders) |
| **2. [Валюты и карты](#currencies-and-maps)** | [Казна](#treasury) · [Налоги](#taxes) · [Потеря при смерти](#death-loss) | **12. [Защита и инструменты админа](#protection-and-admin)** |
| [Валюты](#currencies) · [Карты](#maps) · [Обмен](#exchange) | **9. [Игры и сообщество](#games-and-community)** | [Защита от твинков](#alt-protection) · [Отмена и статистика](#undo-and-stats) |
| [Деньги между картами](#map-transfer) · [Сезоны](#seasons) | [Награды за голову](#bounties) · [Лотерея](#lottery) · [Цели](#server-goals) | [Резервные копии](#backups) · [Обновления](#update-check) |
| **3. [Переводы и торговля](#paying-and-trading)** | **10. [Магазины и донат](#shops-and-donations)** | **13. [Discord и веб-панель](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Таблички](#signs) · [Счета](#shared-accounts) | [Донат-магазин](#donation-shop) · [Пополнение](#website-top-up) | **14. [Языки, команды, API](#languages-and-api)** |
| **4. [Банк и денежные инструменты](#bank-and-money-tools)** | [Подписки](#subscriptions) | **15. [Торговцы (NPC)](#traders)** |
| [Банк](#bank) · [Банкноты](#banknotes) · [Кредиты](#loans) · [Страховка](#insurance) | | [Магазин](#trader-shop) · [Окно жителя](#trader-merchant) · [Служащие](#trader-clerks) |
| **5. [Заработок](#earning-money)** | | **16. [Кейсы и тотемы](#cases)** |
| [За онлайн](#playtime-reward) · [Ежедневная](#daily-reward) · [Мобы и руда](#mobs-and-ore) | | [Ключи](#case-keys) · [Призы](#case-prizes) · [Тотемы](#totems) |
| [Шахты](#mines) · [/sell](#sell) · [Награды за топ](#top-rewards) | | **17. [Казино](#casino)** · [Игры](#casino-games) · [Лимиты](#casino-limits) · [Слоты](#casino-slots) |

> [!TIP]
> У каждой функции свой раздел в `config.yml` с `enabled: true/false`. Поменяли значение — введите `/ibe reload`. Выключенная функция не регистрирует команды.

---

<a id="getting-started"></a>
## 1. Начало работы

<a id="installation"></a>
### Установка

1. Положите `IBEconomy-<версия>.jar` в `plugins/`.
2. Поставьте **Vault** или **VaultUnlocked**, если ваши магазины и работы используют Vault (почти все используют).
3. Запустите сервер — появится `plugins/IBEconomy/` с `config.yml`, `currencies/` и `lang/`.
4. Укажите карты в `world-groups` и язык в `language`, затем `/ibe reload`.

> [!NOTE]
> Стоит другой плагин экономики (CMI, EssentialsX, EasyEco)? Сначала прочитайте [Кто хранит деньги](#economy-provider).

<a id="moving-in"></a>
### Переезд с другого плагина

1. Поставьте IB Economy рядом со старым плагином и запустите сервер.
2. Выполните одну команду импорта:

| Команда | Откуда берёт балансы |
|---|---|
| `/ibe import cmi` · `xconomy` · `tne` | CMI, XConomy, TheNewEconomy — прямо из их базы SQLite |
| `/ibe import easyeco` | EasyEco вместе с его картами |
| `/ibe import essentials` | `userdata` EssentialsX |
| `/ibe import playerpoints rubies` | PlayerPoints в валюту rubies |
| `/ibe import vault <плагин>` | любая экономика в Vault (в том числе если старый плагин хранит деньги в MySQL) |

3. Проверьте предпросмотр и подтвердите `/ibe confirm` в течение 30 секунд. Можно указать валюту и карту: `/ibe import cmi dollars survival`.
4. Уберите старый плагин (или выключите его экономику) и перезапустите сервер.

<a id="economy-provider"></a>
### Кто хранит деньги

Одна настройка `economy-provider` решает, кто хранит **основную** валюту:

| Значение | Что происходит |
|---|---|
| `ibeconomy` | Деньги хранит IB Economy, регистрируется в Vault и берёт `/balance`, `/pay`, `/baltop`. **Рекомендуется.** |
| `CMI`, `Essentials`, `XConomy`... | Основную валюту хранит этот плагин. IB Economy работает с ней через Vault, свои `/balance` и `/pay` не регистрирует, но даёт доп. валюты, банк, банкноты, награды и плейсхолдеры. |
| `auto` | Если найден другой плагин экономики — он, иначе IB Economy. |

<a id="network"></a>
### Сеть серверов (BungeeCord, Velocity)

Одному серверу здесь ничего не нужно. Для нескольких серверов с общими деньгами:

1. Создайте одну базу MySQL или MariaDB.
2. На каждом сервере: `storage.type: mysql` с одинаковым подключением, `network.enabled: true` и своё `network.server-name`.
3. Везде одинаковые файлы `currencies/` и `world-groups`.
4. `network.run-global-tasks: true` — **ровно на одном** сервере: он ведёт налоги, лотерею, вклады и проверку кредитов.
5. Перезапустите. `/ibe info` покажет «Network: on».

Каждое изменение баланса — одна атомарная запись в базу, поэтому деньги не теряются и не тратятся дважды даже на двух серверах сразу. `sync: database` ничего не требует, `sync: redis` — мгновенно. На прокси ничего ставить не нужно. → [Настройки](CONFIG.ru.md#basics)

---

<a id="currencies-and-maps"></a>
## 2. Валюты и карты

<a id="currencies"></a>
### Валюты

Каждый файл в `currencies/` — одна валюта; имя файла — её id (`dollars`, `rubies`). Скопируйте файл, чтобы добавить валюту: донатную, жетоны, кристаллы.

<details>
<summary><b>Пример: currencies/rubies.yml</b></summary>

```yaml
name: "Ruby"
name-plural: "Rubies"
symbol: "R"
format: "{amount} {symbol}"
decimals: 0
per-world-group: false     # один баланс на весь сервер
starting-balance: 0
max-balance: -1            # -1 = без предела
pay: {enabled: true, tax-percent: 0, minimum: 1, cooldown-seconds: 5}
protected-from-wipes: true # для вайпа нужен --force
command: {name: rubies, aliases: [ruby]}
```
</details>

- Ровно у одной валюты `primary: true` — её используют Vault, магазины и работы.
- `per-world-group: true` — свой баланс на каждой карте; `false` — один на весь сервер.
- Админам: `/rubies give|take|set <игрок> <сумма>` — у каждой валюты может быть своя команда. → [Все настройки валюты](CONFIG.ru.md#currency-files)

<a id="maps"></a>
### Карты

Миры объединяются в карты. У каждой карты свой баланс и своё название:

```yaml
world-groups:
  survival_group: [survival, survival_nether, survival_the_end]
  anarchy_group: [anarchy, anarchy_nether, anarchy_the_end]
group-names:
  survival_group: "Выживание"
  anarchy_group:          # название на каждом языке
    en: "Anarchy"
    ru: "Анархия"
```

- Игроки видят `group-names` в чате, меню, на банкнотах и в плейсхолдерах. Меняйте когда угодно.
- Миры не из списка относятся к карте `default`.
- **Не переименовывайте id группы** (`survival_group`), если на нём уже есть деньги — деньги хранятся по этому id.

> [!IMPORTANT]
> **Деньги остаются на своей карте.** `/pay`, запросы оплаты, банк и общие счета работают на той же карте, а банкноту можно обналичить только там, где её выписали. Заработанное на анархии не потратить на выживании.

<a id="exchange"></a>
### Обмен валют

`/exchange rubies dollars 5` по вашим курсам и только в разрешённых направлениях:

```yaml
exchange:
  fee-percent: 0
  rates:
    rubies-dollars: 100   # 1 рубин = 100 долларов, только в эту сторону
```

Не разрешайте обмен в обе стороны между валютой «по картам» и общей — иначе через неё деньги уйдут между картами.

<p align="center"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="420"></a><br><sub>/exchange — курсы обмена</sub></p>

<a id="map-transfer"></a>
### Деньги между картами

Игроки переносят **свои** деньги с карты на карту по разрешённым маршрутам. Комиссия идёт в казну.

| Команда | Что делает |
|---|---|
| `/mapmoney` | показывает маршруты |
| `/mapmoney survival 5000` | с текущей карты на Выживание |
| `/mapmoney anarchy virus 5000` | с любой карты |

```yaml
map-transfer:
  no-return: true     # после Анархия → Выживание уже никогда Выживание → Анархия
  once: false         # true = каждый маршрут один раз
  min: 100
  daily-limit: 0
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" = любая карта
```

Нет маршрута — нет перевода. → [Настройки](CONFIG.ru.md#seasons-maps-realty)

<a id="seasons"></a>
### Сезоны и зал славы

Вайп карты — одна команда: `/ibe reset dollars anarchy 0` (или `all` для всех карт). Перед вайпом плагин:

- делает копию **всех** балансов в `backups/` (`/ibe restore <файл>` вернёт их);
- сохраняет топ карты как сезон — сезон 1, 2, 3...

Старые топы: `/halloffame anarchy`, `/halloffame anarchy 2`, `/baltop anarchy season 1`. На табло: `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%`.

---

<a id="paying-and-trading"></a>
## 3. Переводы и торговля

<a id="pay"></a>
### /pay, запросы и меню с головами

- `/pay <игрок> <сумма> [валюта]`; `/pay * <сумма>` — всем онлайн.
- Суммы от `pay.confirm-above` (10 000) требуют клика в меню подтверждения.
- `/pay` **без аргументов** открывает головы игроков онлайн → кнопки сумм или «Другая сумма» → подтверждение. Кнопка меняет валюту.
- `/payrequest <игрок> <сумма>` — попросить денег с кнопками **Оплатить / Отказать**. `/paytoggle` — запретить входящие переводы.
- При входе игрок видит, сколько денег пришло, пока его не было.
- Дневной лимит `/pay` по валютам: `pay-limit` (по умолчанию выключен).

<p align="center">
<a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="380"></a>
<a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="380"></a><br>
<sub>Подтверждение крупного перевода · /history</sub>
</p>

<a id="trade"></a>
### Безопасный /trade

1. `/trade <игрок>` отправляет запрос с кнопками **[Принять] / [Отклонить]** (60 секунд).
2. В общем окне у каждого своя половина: клик по предмету в инвентаре кладёт его, клик в своей половине — забирает. Деньги — кнопки `+сумма` или своя сумма.
3. Красная/зелёная шерсть — ваше подтверждение; любое изменение сбрасывает оба.
4. Обмен проходит, только когда подтвердили **оба**. Закрыли окно, вышли или сервер остановился — каждому возвращается своё.

Деньги проверяются ещё раз в момент обмена; действуют те же защиты, что у `/pay`. `trade.max-distance: 32` (0 — где угодно, для денег нужна одна карта).

<p align="center"><a href="images/gallery/1.1.2-trade.png"><img src="images/gallery/1.1.2-trade.png" width="620"></a><br><sub>Запрос с кнопками, обе половины окна, подтверждают оба</sub></p>

<a id="signs"></a>
### Таблички-магазины

Пишутся как в EssentialsX:

```text
[Buy]      [Sell]     [Trade]        [SellAll]   <- строка 1
1          16         4                          <- количество
diamond    wheat      hand                       <- id предмета или hand = предмет в руке
100        5          B 100 : S 60               <- цена
```

| Табличка | Кто создаёт | Что делает |
|---|---|---|
| `[Buy]` / `[Sell]` | админы (`ibeconomy.sign.create.buy` / `.sell`) | купить у сервера / продать серверу, без сундука |
| `[Trade]` | игроки | магазин на сундуке или бочке: ПКМ покупает, ЛКМ продаёт; владелец получает или платит деньги |
| `[SellAll]` | админы (`ibeconomy.sign.create.sellall`) | продаёт весь инвентарь по ценам `prices.yml`; строка 2 пустая = всё, или один предмет. Работает даже с выключенным `/sell` |

- После цены можно указать валюту: `100 rubies`.
- Владелец видит запас по клику и снимает табличку **Shift + ЛКМ**.
- Таблички покрыты воском; чужие не откроют, не сломают, не взорвут сундук и не опустошат его воронкой.

<p align="center"><a href="images/gallery/1.1.2-signs.png"><img src="images/gallery/1.1.2-signs.png" width="620"></a><br><sub>Табличка [Buy] сервера · магазин игрока [Trade] на сундуке</sub></p>

<a id="shared-accounts"></a>
### Общие счета и банки кланов

- `/account create <имя>`, `add <игрок>`, `deposit`, `withdraw` — счёт клана, города или команды с владельцем и участниками (до `shared-accounts.max-per-player` у одного владельца).
- `/clanbank` — банк клана или города для **любого** плагина кланов через PlaceholderAPI. SimpleClans: `%simpleclans_clan_tag%` / `%simpleclans_is_leader%`; Towny: `%townyadvanced_town%` / `%townyadvanced_is_mayor%`. Снимают только лидеры; есть регулярный налог клана.

<p align="center"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="420"></a><br><sub>/account — общие счета</sub></p>

---

<a id="bank-and-money-tools"></a>
## 4. Банк и денежные инструменты

<a id="bank"></a>
### Банк с процентами

`/bank` — накопления отдельно от кошелька. Магазины и `/pay` их не тратят.

- Проценты каждые `interest-interval-minutes`: накопления × `interest-percent`, но не больше `max-interest`.
- AFK-игроки ничего не получают, поэтому AFK-фермы не работают. С настройками по умолчанию 3-й уровень даёт максимум 400 в час.
- `/bank upgrade` покупает следующий уровень (больше вместимость и процент).

```yaml
bank:
  levels:
    1: {capacity: 10000, interest-percent: 0.2, max-interest: 20, upgrade-cost: 0}
    2: {capacity: 50000, interest-percent: 0.3, max-interest: 150, upgrade-cost: 5000}
    3: {capacity: 250000, interest-percent: 0.4, max-interest: 400, upgrade-cost: 25000}
```

<p align="center"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="420"></a><br><sub>/bank — меню банка</sub></p>

<a id="banknotes"></a>
### Банкноты и монеты

| | Банкнота `/withdraw` | Монеты `/coins` |
|---|---|---|
| Что это | бумажный предмет с суммой | деньги в виде золотых предметов, складываются в стак |
| Обналичить | ПКМ | `/coins deposit [hand\|all]` или ПКМ |
| Против дюпа | каждая банкнота срабатывает один раз | сервер считает выданные монеты и больше не примет |
| По умолчанию | включено | выключено |

- **Именная банкнота:** `/withdraw <сумма> [валюта] <игрок>` — обналичить может только этот игрок.
- Обе обналичиваются только на той карте, где созданы.

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Срочные вклады с кнопкой [Закрыть досрочно] · Именная банкнота</sub></p>

<a id="loans"></a>
### Кредиты и вклады

**Кредит у сервера** — `/loan take <сумма>`, `/loan repay [сумма|all]`. Долг = сумма + `interest-percent`. Просрочка: разовый штраф, `/pay` и банкноты заблокированы, долг сам списывается с кошелька. Чем выше уровень банка, тем больше кредит; `from-treasury: true` — кредиты из казны.

**Срочные вклады** — `/termdeposit open week 5000`: деньги заморожены на срок и возвращаются с процентами. `close <id>` досрочно — без процентов.

**Займы между игроками** — `/lend Steve 1000 10 7` предлагает Стиву 1000 под 10% на 7 дней (он вернёт 1100).

1. Стив отвечает кнопками **[Принять] / [Отказать]** или `/lend accept|deny` в течение 2 минут.
2. `/lend` показывает долги в обе стороны с кнопкой **[Вернуть]**; `/lend repay <номер> [сумма]` — частями.
3. После срока долг списывается сам; пока не вернул — заёмщик не может переводить деньги.

<a id="insurance"></a>
### Страховка

`/insurance buy 7` — пока застрахован, смерть не стоит денег (см. [Потеря при смерти](#death-loss)) или стоит меньше с `cover-percent`. Взнос идёт в казну.

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance buy · /lend между игроками</sub></p>

→ [Настройки: кредиты, вклады, страховка](CONFIG.ru.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Заработок

**В хабе доллары не зарабатываются.** `no-income-maps: [hub]` в `config.yml` — на этих картах деньги по картам не заработать: `/sell` и sell all, таблички продажи, торговцы без своей карты, мобы и руда, обмен в доллары, кредит, обналичивание чеков, промокоды на доллары. Рубины (общая валюта) не ограничиваются. `[]` — без ограничения. В хабе `/exchange` предлагает в чате кнопки карт (`exchange.credit-maps`).

<a id="playtime-reward"></a>
### Награда за онлайн

Каждые `interval-minutes` **активной** игры игрок получает деньги. Бездействие дольше `afk-minutes` не считается.

```yaml
playtime-rewards:
  interval-minutes: 30
  disabled-maps: [hub]
  mode: best                 # best = только самая большая награда; all = все подходящие
  rewards:
    default: {permission: "", amount: 50}
    vip: {permission: "ibeconomy.reward.vip", amount: 100, maps: [survival]}
```

У каждой награды: право (пусто — всем), валюта, сумма, команды консоли (`%player%`) и карты.

<a id="daily-reward"></a>
### Ежедневная награда

`/daily` — награда с бонусом за серию (+50 за каждый день подряд, до 7 дней) и множителями по правам (`ibeconomy.daily.vip: 1.5`).

- Для валюты «по картам» награда приходит на карту, где стоит игрок.
- **В хабе** тратить нечего, поэтому `/daily` показывает кнопку каждой карты, и игрок выбирает. `/daily <карта>` — сразу туда.
- `reward-maps` ограничивает карты; `choose-map: false` — «здесь недоступно» вместо кнопок.

<p align="center">
<a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="380"></a>
<a href="images/gallery/1.1-lottery-daily.png"><img src="images/gallery/1.1-lottery-daily.png" width="380"></a><br>
<sub>В хабе /daily спрашивает карту · Лотерея, ежедневная награда и /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Деньги за мобов и руду

По умолчанию выключено. Цена за моба и за руду, выплата раз в минуту одной строкой истории; над хотбаром `+сумма`.

- **Никогда не платят:** креатив, мобы из спавнеров/яиц/размножения, големы, делёные слизни, руда, поставленная игроком, шёлковое касание.
- `chunk-kill-limit: 30` за 10 минут — мобофермы и AFK-фарм перестают платить.
- `hourly-cap: 2000`, `ores-only-in-mines`, карты, где платит, бонус VIP (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Шахты с обновлением руды

Короб, который сам заполняется рудой, например в хабе анархии. Только для админов (`ibeconomy.mine.admin`).

**1. Выделите место** — любым способом:

| Способ | Как |
|---|---|
| `/ibmine wand` | золотой топорик: ЛКМ — угол 1, ПКМ — угол 2 |
| WorldEdit `//wand` | его выделение подхватится само |
| `/ibmine pos1` / `pos2` | блок, на который смотрите |

**2. Создайте шахту** (первое слово после `create` — её имя):

```text
/ibmine create hub                      # стандартная смесь из mines.default-blocks
/ibmine create iron iron_ore            # только железо
/ibmine create ores iron_ore gold_ore   # пополам
/ibmine create mix stone:70 iron_ore:30 # свои доли
/ibmine create rubies modid:ruby_ore    # моды тоже работают
/ibmine create hub copy                 # режим копии — шахта, построенная вручную
```

**3. Настройте обновление:**

```text
/ibmine interval hub 15        # каждые 15 минут (0 = без таймера)
/ibmine percent hub 70         # или когда выкопано 70%
/ibmine set hub diamond_ore 10 / unset hub coal_ore
/ibmine reset hub | info hub | list | delete hub
```

> [!TIP]
> **Режим копии** — постройте шахту вручную (любые блоки, моды тоже), выделите и введите `/ibmine create hub copy`. Каждое обновление возвращает ту же картинку. Поменяли дизайн? Перестройте и `/ibmine copy hub`. Воздух внутри копии остаётся воздухом и не считается блоком.

- Шахта заполняется сразу после создания; игроков внутри поднимает наверх перед каждым обновлением.
- **Автоподбор:** добыча сразу попадает в инвентарь тому, кто сломал блок — никто рядом не заберёт; что не влезло, лежит на земле только для него.
- Плейсхолдеры: `%ibeco_mine_hub_reset%`, `%ibeco_mine_hub_left%`.
- Поставьте рядом [табличку](#signs) `[SellAll]` — один клик продаёт руду.

<p align="center">
<a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="380"></a>
<a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="380"></a><br>
<sub>Смешанная шахта · шахта из одного блока</sub>
</p>

→ [Настройки: заработок и шахты](CONFIG.ru.md#earnings-and-mines)

<a id="sell"></a>
### /sell и /worth

`/sell hand|all|<предмет>`, `/worth [предмет]` — продать предметы серверу. По умолчанию выключено.

- Цены в `prices.yml`: общие и свои для каждой карты (`0` — на этой карте не покупается).
- Предметы с названием или чарами не покупаются; `daily-limit` ограничивает деньги в день.
- **Плавающие цены** (по умолчанию выключены): каждые `step` проданных предметов снижают цену на `drop-percent`, не ниже `min-percent`; цены восстанавливаются каждый час.

<a id="referrals"></a>
### Рефералы и промокоды

- **Рефералы:** новичок пишет `/referral <пригласивший>` в первый час. Через 2 часа игры оба получают награду и запускаются ваши команды. Аккаунты с одного IP не могут приглашать друг друга.
- **Промокоды** (по умолчанию выключены): `/promo START2027` — сумма, число использований, на игрока, срок, право, команды. → [Настройки](CONFIG.ru.md#more-features)

<a id="top-rewards"></a>
### Награды за топ недели и месяца

Каждые 7 дней трое, кто **заработал** больше всех на карте, получают 5000 / 3000 / 1000; каждые 30 дней — 15000 / 9000 / 3000. Отдельно на каждой карте.

- **Заработок** = продажа, мобы и руда, ежедневная награда, награды, лотерея, награды за голову, проценты, рефералы. Переводы от игроков не считаются — место нельзя купить. `by: balance` — по деньгам в конце периода.
- Призы идут **из казны** — если не хватает, приз уменьшается. Пополнить: `/treasury add 20000 dollars anarchy`.
- Больше мест: `rewards: [10000, 5000, 3000, 1000, 500]`; приз дня: `day: {days: 1, rewards: [500]}`; команды по местам дают ранги или предметы.
- `/toprewards` — периоды, призы и сколько осталось; `/toprewards payout week` — выплатить сейчас (админ). Плейсхолдер `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Пример: top-rewards</b></summary>

```yaml
top-rewards:
  by: earned              # earned | balance
  from-treasury: true
  skip-maps: [hub]
  periods:
    week:  {days: 7,  rewards: [5000, 3000, 1000]}
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:            # список на каждое место: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Приваты блоками

> Нужен **WorldGuard 7**. Команды: `/privat`, `/phome`.

Игрок ставит блок привата — вокруг появляется регион WorldGuard, владелец — игрок (приоритет 10). У каждой карты в `private-blocks.maps` свои настройки и миры; в других мирах блок обычный.

<p align="center"><a href="images/gallery/1.2.1-privates.png"><img src="images/gallery/1.2.1-privates.png" width="640"></a><br><sub>Приваты всех видов: владелец, размер, прочность в сердечках, антирейд, номер</sub></p>

### Анархия и выживание

| | Анархия | Выживание |
|---|---|---|
| Размер | куб: 5×5×5 ... 31×31×31 | на всю высоту мира |
| Взрывы | динамит ломает блоки внутри (рейды) | внутри ничего не ломается |
| Прочность | сердечки, каждый взрыв рядом снимает 1 | нет — приваты вечные |
| Оповещение о рейде, щит, скрытый приват | включены | выключены |
| Флаги WorldGuard | `pvp: allow` | `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` |

Каждая доп. функция (`shield`, `hide`, `effects`, прочность) включается и выключается отдельно для карты.

### Размер и высота

Блок — центр. `size` — ширина и длина: сам блок плюс `(size − 1) / 2` блоков в каждую сторону. `height` — так же вверх и вниз:

| Вид | `size` | `height` | Вниз + блок + вверх | Регион |
|---|---|---|---|---|
| железный | 5 | 2 | 2 + 1 + 2 | 5×5×5 |
| золотой | 7 | 3 | 3 + 1 + 3 | 7×7×7 |
| алмазный | 11 | 5 | 5 + 1 + 5 | 11×11×11 |
| изумрудный | 15 | 7 | 7 + 1 + 7 | 15×15×15 |
| незеритовый | 31 | 15 | 15 + 1 + 15 | 31×31×31 |

`height: 0` — от бедрока до неба (выживание). Можно добавить свои виды блоков со своими размерами и ценами. Новый размер действует на новые приваты.

### Установка и игра

- **Shift** — ставится обычный блок. Внутри своего привата блок всегда обычный (из него можно строить). `/privat toggle` — выключить приваты для себя.
- Приват не залезает на другие приваты и регионы с приоритетом 10+ (поставьте спавну и хабу 10 или больше). В зоны с меньшим приоритетом встаёт.
- **Клик по блоку** — меню привата (на Bedrock — формы).
- **Сообщение о входе и выходе** для своих приватов — в чат или над хотбаром.

### Прочность и рейды (анархия)

- Взрыв из `damaged-by` ближе `damage-radius` (4) к блоку снимает 1. На нуле блок пропадает (без дропа), регион удаляется.
- Сам блок не ломается ни взрывом, ни поршнями, ни визерами, ни эндерменами.
- Попадание запускает **рейд** на 2 минуты: хозяин и участники получают надпись, звук и сообщение с координатами; пока идёт рейд — нельзя снять, починить и включить щит.
- `/privat repair` и `/privat upgrade` — за деньги, в казну.

### Щит, скрытые приваты, эффекты

| Команда | Что даёт |
|---|---|
| `/privat shield 6` | антирейд-щит: 6 часов взрывы ничего не делают (платно, перерыв между щитами) |
| `/privat hide` | скрытый приват: голограмму и информацию видят только участники (за рубины) |
| `/privat effects` | невидимость, сопротивление (рубины), спешка, скорость, регенерация, ночное зрение (деньги) — на 1 час внутри привата |
| `/privat add\|remove <игрок>` | участники |
| `/phome [n]` · `/privat sethome` | телепорт в свой приват (5 с не двигаясь) |
| `/privat shop` | купить блоки привата, например в хабе анархии |
| `/privat give <игрок> <вид>` | админ: выдать блоки привата |

<p align="center"><a href="images/gallery/1.2.1-privat-menus.png"><img src="images/gallery/1.2.1-privat-menus.png" width="640"></a><br><sub>/privat shop · меню привата · антирейд-щит · сообщение о входе и выходе</sub></p>

### Строки голограммы

`hologram.lines` для каждой карты: `type, owner, size, durability, shield, id`. Прочность и щит видны, только если они есть на карте. Без `lines` — автоматически.

→ [Все настройки приватов](CONFIG.ru.md#block-privates)

---

<a id="region-shop"></a>
## 7. Продажа регионов

> Нужен **WorldGuard 7** (WorldEdit для выделения).

Продавайте или сдавайте в аренду готовые регионы (дома) за деньги их карты:

```text
//wand                                    (выделите дом)
/rg define house1
/realty add house1 sale 50000             # продажа навсегда
/realty add house2 rent 5000 7            # аренда: 5000 за 7 дней
/realty add house3 sale 300 rubies        # другая валюта
```

| Кто | Команды |
|---|---|
| Игроки | `/realty` — меню (зелёный — продаётся, жёлтый — аренда, лаймовый — ваш); `/realty list`; `buy\|rent\|extend <регион>`; `my`, `info`, `tp`, `sell` |
| Админы | `/realty free <регион>` — выселить; `/realty remove <регион>` — снять с продажи |

- Покупатель становится единственным владельцем в WorldGuard, обычная защита WG работает.
- Аренда заканчивается сама; за `warn-hours` приходит напоминание. Деньги от продаж и аренды идут в казну.

<p align="center">
<a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="380"></a>
<a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="380"></a><br>
<sub>Меню /realty · /realty list и info</sub>
</p>

---

<a id="treasury-and-taxes"></a>
## 8. Казна и налоги

<a id="treasury"></a>
### Казна

Налоги, комиссии и потери собираются в казну, а не исчезают. Из неё можно платить призы и кредиты.

| Команда | Что делает |
|---|---|
| `/treasury` | деньги в казне на каждой карте |
| `/treasury give <игрок> <сумма>` | выплатить приз (админ) |
| `/treasury take <сумма>` | забрать деньги (админ) |
| `/treasury add <сумма> [валюта] [карта]` | положить деньги (админ) |

`collect.<источник>: false` — эти деньги просто уходят из экономики. → [Настройки](CONFIG.ru.md#treasury-and-taxes)

<a id="taxes"></a>
### Налоги

| Налог | Как работает | По умолчанию |
|---|---|---|
| **Подоходный** | процент от выбранного дохода (мобы, руда, продажа...) | выключен |
| **На богатство** | процент с части выше порога (1 000 000 при 0.5% → баланс 3 000 000 платит 10 000) | выключен |
| **На неактивных** | кто не заходил 60 дней, теряет 5% в день, не ниже 1000 | выключен |
| **На перевод** | по валютам, `pay.tax-percent` | 0% |

Без налогов: `ibeconomy.tax.exempt`.

<a id="death-loss"></a>
### Потеря денег при смерти

По умолчанию выключено, только на указанных картах (анархия!). Игрок теряет `percent` кошелька: **убийце**, **банкнотой** на землю, в **казну** или никуда. Не теряют: `ibeconomy.deathloss.exempt` и застрахованные.

---

<a id="games-and-community"></a>
## 9. Игры и сообщество

<a id="bounties"></a>
### Награды за голову

`/bounty set <игрок> <сумма>` — кто убьёт цель, получит награду. Комиссия идёт в казну; невостребованные награды через 7 дней возвращаются назначившим. `/bounty list` — меню.

<a id="lottery"></a>
### Лотерея и монетка

- **Лотерея** — `/lottery buy [кол-во]`, розыгрыш раз в 24 часа, банк на каждой карте, часть — в казну. Меньше 2 игроков — банк переносится.
- **Монетка** — в 1.3.3 переехала в [казино](#casino): доска ставок, вызовы, а ещё джекпот, краш, рулетка и другие игры.

<a id="server-goals"></a>
### Цели сервера

Игроки скидываются вместе: `/goal` показывает полоски прогресса, `/goal give fountain 500` — взнос. При достижении цели все получают сообщение и запускаются ваши команды.

```text
/goal create fountain 100000 &bФонтан на спавне
/goal addcmd fountain broadcast Фонтан построен! Спасибо!
/goal reset fountain | clearcmd fountain | delete fountain
```

---

<a id="shops-and-donations"></a>
## 10. Магазины и донат

<a id="donation-shop"></a>
### Донат-магазин

`/donateshop` — меню из `shop.yml`. У каждого товара: слот, иконка, название, описание (`%price%`), цена, валюта, команды консоли (`%player%`, `%uuid%`), право и `once` (одна покупка на игрока). Тексты на языке игрока: `{t:ключ}` — строка из `lang/*.yml`, `{key:<шаблон>}` — название ключа от этого кейса. Ключи от кейсов в магазине — предметом (`... 1 item`).

**Свой магазин на каждой карте (1.3.4).** В `shop.yml` раздел `shops:` хранит магазин каждой карты: `shops.hub` — только привилегии (VIP, VIP+, Premium, Deluxe, Legend, Ultra за рубины, выдаются сразу), `shops.default` — ключи и наборы для всех карт без своего раздела, в заголовке — название карты; для своей карты добавьте `shops.virus:` и т. д. Деньги списываются на карте магазина. `/donateshop virus`, кнопка `shop:virus` или `/ibholo create shop virus` открывают магазин Вируса откуда угодно; товар, купленный из хаба для другой карты, ждёт, пока игрок туда зайдёт (`delivery: map`, привилегии — `delivery: now`). `donation-shop.disabled-maps: [hub]` — там `shops.default` не открывается. Старый `shop.yml` (просто `items`) при запуске переводится сам: ваши товары — в `shops.default`, добавляется магазин хаба, старый файл сохраняется как `shop-old.yml`.

**Свои магазины, товары для привилегий и скидки (1.3.5).** Кроме магазинов карт, в `shops:` можно делать магазины с любым именем: `shops.vip:` с `map: anarchy` — второй магазин на Анархии (без `map:` — карта, где стоит игрок). Открывается `/donateshop vip`, кнопкой или NPC `shop:vip` (`/ibtrader set <id> action shop:vip`, из Citizens — `ibe open %player% shop:vip`) или голограммой `/ibholo create shop vip`. Tab подсказывает только магазины, которые игрок может открыть.
- `permission` / `permission-name` у магазина — кто может его открыть; остальным — «Этот магазин только для VIP».
- `permission` / `permission-name` у товара — товар виден, в описании «🔒 Только для Legend», купить нельзя. `hide-locked: true` у магазина вместо этого прячет такие товары (по умолчанию выключено).
- `owned-permission: "group.vip"` — у кого это право уже есть, видит «✔ У вас уже есть» и не заплатит дважды (у рангов хаба стоит).
- `once: true` — после покупки у товара «✔ Куплено».
- `discounts: {"group.vip": 5, "group.legend": 15}` у магазина или товара — действует самая большая скидка игрока, старая цена зачёркнута. В хабе это скидка на следующий ранг.
В новом `shop.yml` есть готовые примеры: `vip` (только для VIP, внутри товар только для Legend), `legend` (вещи на один раз), `mixed` (для всех, вперемешку товары для VIP, Premium, Legend, скидки по рангам). Примеры один раз сами дописываются и в существующий `shop.yml` (`vip` и `mixed` — на `anarchy`, `legend` — на `survival`; поменяйте `map:` на свои карты или уберите); ваши магазины не трогаются, удалённые примеры не возвращаются. Магазину хаба так же один раз дописываются скидка на следующий ранг и «✔ У вас уже есть», если в нём стандартные ранги; ваши цены не меняются.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Магазин привилегий: у каждой привилегии свой товар</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Шаблоны голограмм shop-vip, shop-legend и shop-mixed</sub></p>

**Свой магазин за 4 шага (1.3.6).**
1. В `shop.yml` скопируйте любой магазин с именем (например `mixed`) внутри `shops:` и назовите по-своему, например `prizes:`; задайте `map:`, `title: "&aПризы · %map%"` и свои товары.
2. `/ibe reload` — плагин сам сделает шаблон голограммы `shop-prizes` в `holograms-templates.yml` (заголовок берётся из магазина, клик открывает его). Цвета, значок и строки меняйте там, как у любого шаблона.
3. Поставьте голограмму: `/ibholo create shop-prizes`.
4. Или прикрепите магазин к другому: кнопка `/ibholo create button shop:prizes` (на ней будет «Призы»), NPC `/ibtrader set <id> action shop:prizes`, Citizens и другие плагины NPC — команда от консоли `ibe open %player% shop:prizes`, или команда `/donateshop prizes`.
Шаблон делается один раз: удалите его — он не вернётся (список — `shop-templates-made` в конце `holograms-templates.yml`; уберите имя оттуда, чтобы сделать снова).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Донат-магазин · кредиты</sub></p>

<a id="website-top-up"></a>
### Пополнение с сайта

Ваш магазин (Tebex, EasyDonate, свой сайт) продаёт только донат-валюту, а ранги и киты покупаются в игре в `/donateshop`. Укажите команду консоли:

```text
ibtopup {player} {amount} {payment_id}
```

- Запустить может только консоль или RCON; `ibeconomy.topup` не выдан никому, даже OP.
- Один id платежа **никогда не выдаётся дважды**.
- `bonus: {1000: 10, 5000: 20}` — +10% от 1000, +20% от 5000.
- Вариант: `eco give {name} 100 rubies order:{id}`.

<a id="subscriptions"></a>
### Регулярные платежи

Каждые `every-days` дней игроки с правом платят `amount` + `per-unit` × число из PlaceholderAPI — аренда привата по размеру, плата за VIP. Не хватило денег — команды `on-fail` (снять ранг) и повтор. `/subscriptions` показывает, что спишется.

<details>
<summary><b>Пример: аренда привата</b></summary>

```yaml
subscriptions:
  enabled: true
  list:
    claim-rent:
      name: "Аренда привата"
      permission: "griefprevention.createclaims"
      unit-placeholder: "%griefprevention_claims%"
      per-unit: 50
      every-days: 7
      on-fail: ["msg %player% Аренда привата не оплачена!"]
```
</details>

---

<a id="tops-and-screens"></a>
## 11. Топ, голограммы и экраны

<a id="top"></a>
### Топ

`/baltop [валюта] [карта]` — меню с головами (или `text` в чат). Лучшие за неделю и день — на [голограммах](#holograms).

> [!TIP]
> **Скрыть админов из топа:** выдайте `ibeconomy.top.exempt` — они пропадут из `/baltop`, плейсхолдеров и веб-панели; деньги не трогаются. `*` включает это право, поэтому владелец с `*` ставит его в `false` явно, чтобы остаться в топе.

<p align="center">
<a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="380"></a>
<a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="380"></a><br>
<sub>/baltop · /baltop anarchy text</sub>
</p>

<a id="holograms"></a>
### Голограммы

Встроенные (TextDisplay, без плагина голограмм), сколько угодно, на любых картах. Встаньте в нужное место и выберите шаблон.

<a id="hologram-templates"></a>
**Шаблоны** — `/ibholo templates` покажет все:

| Шаблон | Что показывает | Пример |
|---|---|---|
| `top` · `week` · `day` | самые богатые · кто больше заработал за неделю · за день | `/ibholo create top` |
| `tops` | листает все три каждые 8 секунд | `/ibholo create tops anarchy` |
| `mine` | сколько руды осталось (полоса), таймер обновления | `/ibholo create mine hub` |
| `goal` | цель сервера: полоса, собрано, осталось | `/ibholo create goal fountain` |
| `lottery` | банк и таймер розыгрыша; клик — купить билет | `/ibholo create lottery` |
| `casino` | топ-3 победителей казино: без карты — все карты, с картой — эта карта (`/ibholo create casino virus`); клик — меню казино | `/ibholo create casino` |
| `coinflip` · `jackpot` · `crash` · `roulette` | игры казино: ставки, банк, множитель, таймер вращения ([подробнее](#casino-holograms)) | `/ibholo create jackpot anarchy` |
| `shop` | донат-магазин; с картой — магазин этой карты откуда угодно (и из хаба), клик — открыть | `/ibholo create shop virus` |
| `shop-vip` · `shop-legend` · `shop-mixed` | магазины-примеры из `shop.yml` в своих цветах: золотой VIP, фиолетовый Legend, синий магазин для всех; клик — этот магазин (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | призы недели и месяца, время до выплаты | `/ibholo create toprewards` |
| `halloffame` | топ-3 прошлого сезона | `/ibholo create halloffame anarchy` |
| `bounties` | 5 самых дорогих голов | `/ibholo create bounties` |
| `treasury` · `economy` | казна · все деньги, самый богатый, заработано сегодня | `/ibholo create economy` |
| `exchange` · `realty` | курсы обмена · дома в продаже | `/ibholo create realty` |
| `event` | отсчёт, потом «Начался!» | `/ibholo create event 2026-12-31 20:00 Новый год` |
| `info` | свои строки: правила, новости | `/ibholo create rules info Правила` |
| `balance` · `daily` · `welcome` | **личные**: каждый видит свои деньги, серию, ник | `/ibholo create balance` |
| `button` | кнопка, открывающая меню | `/ibholo create button shop` |

Все кнопки используют этот один шаблон; текст берётся из действия (`casino:jackpot` → «Джекпот», `shop:prizes` → название магазина), значок подбирается сам (`icon: auto`). Поменяйте `button` в `holograms-templates.yml` — изменятся все кнопки; для одной кнопки в другом стиле скопируйте `button` под новым именем (`button-gold`, `needs: action`) и ставьте `/ibholo create button-gold casino:jackpot`.

Пример — золотая кнопка: добавьте это в `templates:` в `holograms-templates.yml`, `/ibe reload`, затем `/ibholo create button-gold casino:jackpot` (или любое другое действие).

```yaml
  button-gold:
    needs: action
    icon: auto
    icon-motion: bob
    scale: 1.1
    background: "#B0403008"
    width: 200
    refresh-seconds: 60
    lines:
      - "{anim:shimmer,#FFD700,#FFF6C2,bold:★ {action-title} ★}"
      - "{line}"
      - "{anim:pulse,#FFB300,#FFFFFF:{t:ht-click}}"
```

**Свой текст на любой голограмме (1.3.6).** Шаблон трогать не нужно:
- `/ibholo text <имя> title <текст>` — заменяет первую строку (работают цвета `&6`, `&#FFD700` и `{anim:...}`), например `/ibholo text button-12 title &6&lЛегендарный кейс &7· Анархия`; `/ibholo text <имя> title` без текста — вернуть строку шаблона.
- `/ibholo text <имя> add <текст>` — строка под заголовком; `set <n> <текст>`, `remove <n>`, `clear` — поменять или убрать.
Кнопки кейса или игры за карту сами дописывают карту: `case:legendary:anarchy` → «Легендарный кейс · Анархия».

- Своё имя — первым словом: `/ibholo create spawn_top top dollars survival`. Топ может показывать любую карту — даже топ Анархии в хабе.
- Время ивента: `2026-12-31 20:00`, `20:00` (ближайшее), `+2h30m`, `+1d`.
- Строки инфо-доски: `/ibholo text rules add &fНе гриферить`, дальше `set 2 <текст>`, `remove 2`, `clear`, `title <текст>`. Работают цвета и любые плейсхолдеры.
- Изменить одну: `/ibholo set <имя> map|currency|size|template|arg|time <значение>`; ещё `move <имя>`, `delete <имя>`, `list`, `refresh`. Занятое имя не мешает: новая голограмма получает свободное (`top-3`), поэтому одинаковые голограммы и кнопки можно ставить сколько угодно, в любых местах и на любых картах.

<a id="hologram-look"></a>
**Оформление и анимации**

У каждого шаблона заголовок с градиентом, разделитель, крутящийся предмет сверху, фон и размер. Анимации: `shimmer` (по тексту бежит блик), `gradient`, `wave`, `rainbow`, `pulse`, `blink`, `type` (печатная машинка), `scroll`; `tops` листает страницы, таймеры тикают каждую секунду, предмет крутится (`spin`), качается (`bob`) или поворачивается (`swing`).

```text
/ibholo set mine-1 animation off            # эта голограмма без анимаций
/ibholo set mine-1 scale 1.5                # крупнее
/ibholo set mine-1 background #B0000000     # или none / default
/ibholo set mine-1 icon DIAMOND             # или none;  motion spin|bob|swing|none
/ibholo set mine-1 width 320                # строки шире
/ibholo set mine-1 box-width 300          # фон шириной 300 px закреплён: текст переносится, фон не прыгает
/ibholo set mine-1 box-rows 6   ·   padding 12   ·   padding-top 1   ·   padding-bottom 1   # высота в строках и внутренние отступы
/ibholo set mine-1 icon-offset 0.3        # значок выше (-0.3 — ниже)
/ibholo set mine-1 scale default            # вернуть как в шаблоне
```

Выключить все анимации: `holograms.animations: false`. Тексты, цвета, значки и свои шаблоны — в `holograms-templates.yml`: в каждой строке можно использовать `{anim:…}`, `{bar:…}`, `{if:…}` и `%плейсхолдеры%`, в файле всё расписано.

<a id="personal-holograms"></a>
**Личные голограммы**

`balance`, `daily`, `welcome` и любой шаблон с `personal: true` показывают каждому игроку его цифры: голограмма одна, а каждый видит свой баланс, свою серию и свой ник. Работает любой плейсхолдер игрока, включая плейсхолдеры PlaceholderAPI из других плагинов.

<a id="hologram-buttons"></a>
**Кликабельные голограммы и кнопки**

Правый клик открывает меню: голограмма `top` — топ, `lottery` — покупку билета, `daily` — награду. Любой голограмме: `/ibholo set <имя> click <действие>`; отдельная кнопка: `/ibholo create button <действие>`. Топ открывает топ той карты, которую показывает (топ анархии на хабе открывает топ анархии). Клик по обмену, цели, лотерее, страховке и наградам за голову ещё присылает в чат кнопки, которые вставляют команду в строку чата — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set `, — игрок дописывает и жмёт Enter.

Действия: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `account`, `insurance`, `referral`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<команда игрока>`, `console:<команда консоли с %player%>`. Те же действия открывают меню из NPC других плагинов: `ibe open %player% <действие>`.

> [!NOTE]
> Игроки Bedrock (Geyser) могут не суметь кликнуть по голограмме — поставьте рядом [торговца](#traders) как запасной вариант.

<p align="center"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="620"></a><br><sub>Шаблоны голограмм: личный баланс, экономика, событие, курсы, цель, зал славы, инфодоска, лотерея, шахта, недвижимость, топы, казна, приветствие</sub></p>

<p align="center"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="620"></a><br><sub>Кнопки: пригласить друга, продать всё, донат-магазин, страховка, перевод, блоки привата, награды за голову, история, общие счета, банк</sub></p>

<a id="join-greeting"></a>
### Приветствие при входе

При входе (с AuthMe — после `/login`) игрок видит свою голову из блоков, а рядом: деньги на каждой карте, общие валюты, банк, место в топе, непогашенный кредит, награду дня и кнопки **[Банк] [Награда] [История]**. `/ibe welcome [игрок]` — показать без перезахода.

> [!NOTE]
> **Стоит CMI?** Оставьте одно приветствие. Наше: `Motd: none` в `config.yml` CMI и `/cmi reload`. Приветствие CMI: `join-message.enabled: false` и `%ibeco_balances%` в `welcomeMessage` CMI.

<p align="center"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="560"></a><br><sub>Приветствие при входе</sub></p>

<a id="public-top"></a>
### Публичный топ и уведомления

- **Публичный топ** — `http://<ip-сервера>:8156/` для игроков: топ за всё время, неделю и день, вкладки валют и карт, головы. Без входа, только ники и суммы.
- **Уведомления** — `+500$` над хотбаром и звук, когда приходят деньги.
- **NPC и кнопки** — `ibe open %player% bank|top|shop|daily` командой консоли из Citizens, FancyNpcs или DecentHolograms.

<a id="bedrock"></a>
### Меню для Bedrock

С Geyser + Floodgate игроки с телефонов и консолей видят каждое меню — банк, `/pay`, топ, историю, магазины, `/realty`, приваты, меню админа — как форму с кнопками. Ничего настраивать не нужно.

<a id="placeholders"></a>
### Плейсхолдеры

Полный список — в [README](README.ru.md#placeholders). Правила для всех:

- Любой денежный плейсхолдер принимает `_formatted` или `_short`: `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<валюта>` — `dollars`, `rubies`; `<карта>` — `survival_group`, `survival` или мир; `<n>` — место в топе.
- `%ibeco_balances%` — деньги на всех картах одной строкой: `Выживание: $12,450 · Анархия: $3,200`.

<p align="center"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="420"></a><br><sub>Плейсхолдеры на табло</sub></p>

---

<a id="protection-and-admin"></a>
## 12. Защита и инструменты админа

<a id="alt-protection"></a>
### Защита от твинков и аномалий

- **Порог по времени игры** — новичок может отдавать деньги только после `pay.min-playtime-minutes` (60) игры. Твинки не соберут стартовые деньги на основной аккаунт.
- **Один IP** — переводы, обмены, займы и рефералы между аккаунтами с одного IP сообщаются админам (`mode: notify`) или запрещаются (`block`). Без проверки: `ibeconomy.alts.bypass`.
- **Аномалии** — если игрок получил больше лимита за 10 минут, админы получают тревогу; `freeze: true` замораживает его до `/ibe unfreeze`.
- Всё пишется в `admin-actions.log`.

<a id="undo-and-stats"></a>
### Отмена и статистика

- `/eco history <игрок>` показывает `#id` у каждой строки — клик или `/eco undo <id>` отменяет операцию (перевод возвращается отправителю).
- `/eco stats 7` — сколько денег создано и убрано по типам; в веб-панели графики за день, неделю, месяц и полгода.
- `/ibe menu` — меню админа: игроки, балансы, история, выдать и забрать в один клик.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — клик отменяет · /ibe menu</sub>
</p>

<a id="backups"></a>
### Резервные копии

Балансы сохраняются в `backups/*.csv` каждые 24 часа (хранятся последние 7) и перед каждым вайпом карты.

| Команда | Что делает |
|---|---|
| `/ibe backup` | сделать копию сейчас |
| `/ibe backups` | список копий |
| `/ibe restore <файл>` | восстановить — сначала сохраняется текущее; подтвердить `/ibe confirm` |

В копии только балансы. Остальное (приваты, шахты, история) — в `data.db`: чтобы откатить всё, остановите сервер и замените `data.db`.

<a id="update-check"></a>
### Проверка обновлений

Через 10 секунд после запуска и затем каждый час плагин ищет новую версию (Spigot, потом GitHub). Админы при входе получают сообщение с кнопкой **[Скачать]**. `/ibe update` — проверить сейчас. Ничего не ставится само.

---

<a id="discord-and-web"></a>
## 13. Discord и веб-панель

**Вебхук Discord** — крупные переводы, действия админов, покупки, награды за голову и победители лотереи уходят в канал. Настройки канала → Интеграции → Вебхуки → скопировать URL → `discord.webhook-url`. Бот не нужен.

**Бот Discord** (нужен DiscordSRV) — `!balance`, `!balance <игрок>`, `!top`, `!top <валюта> <карта>`. Используйте отдельный канал.

**Веб-панель** — `web-panel.enabled: true`, перезапуск, токен в `web-token.txt`, откройте `http://<сервер>:8765/`. Только просмотр: итоги, топ, поиск игрока, история, графики. Для доступа из интернета — HTTPS спереди или `bind: 127.0.0.1` с SSH-туннелем.

<p align="center"><a href="images/gallery/discord.png?v=1.1.3"><img src="images/gallery/discord.png?v=1.1.3" width="620"></a><br><sub>Вебхук Discord · !balance и !top через DiscordSRV</sub></p>

---

<a id="languages-and-api"></a>
## 14. Языки, команды, API

- **Языки:** `language: en | ru | uk | de | es | fr | pl | pt | tr | zh`. С `use-player-language: true` каждый игрок видит язык своего клиента. Все тексты — в `lang/*.yml`.
- **Свои команды:** любую команду можно переименовать, выключить или добавить синонимы — раздел `commands` или `command` / `aliases` в разделе функции. → [Названия команд](CONFIG.ru.md#command-names)
- **Для разработчиков:**

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

События: `IBTransactionEvent` (отменяемое) и `IBBalanceChangeEvent`.


<a id="template-texts"></a>
### Тексты шаблонов и ключи `{t:…}`

Шаблоны голограмм, торговцев и кейсов показывают тексты через ключи вида `{t:ht-top-title}`. Ключ — это строка из `lang/<язык>.yml` на языке сервера (`language`; у личных голограмм — на языке игрока), поэтому при смене языка всё переводится сразу. В файлах шаблонов у каждого ключа есть подсказка с его текстом: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Ключи | Где |
|---|---|
| `ht-*` | голограммы (`holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | имена торговцев, подписи и строка «нажми» (`traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | названия кейсов, редкости, магические тотемы (`cases-templates.yml`) |

- **Изменить везде:** найдите ключ в `plugins/IBEconomy/lang/<язык>.yml`, поправьте текст, `/ibe reload`. Изменятся все голограммы, торговцы и кейсы с этим ключом.
- **Изменить только в одном месте:** впишите в шаблон свой текст вместо ключа, например `name: "&e&lШахтёр Джо"`. Свой текст одинаков на любом языке.
- Обновления не перезаписывают ваши тексты: плагин только дописывает новые ключи, которых нет.

---

<a id="traders"></a>
## 15. Торговцы (NPC)

Свои торговцы, без Citizens и других плагинов: моб — житель любой профессии и биома, странствующий торговец, пиглин... — стоит на месте, поворачивается к игрокам, неуязвим, над головой анимированное имя. Клик открывает его окно. Игроки Bedrock кликают как обычно.

Торговцы появляются даже там, где мобов запрещает WorldGuard или другая защита (`mob-spawning deny` на хабе). Их нельзя сдвинуть, толкнуть или ударить; если что-то сместит торговца, он вернётся на место.

```text
/ibtrader create miner ore-buyer       # скупщик руды, уже с товарами
/ibtrader set miner name &b&lШахтёр Вася  # своё имя
/ibtrader create shop1 VILLAGER        # пустой торговец без товаров — дальше additem / addcommand / addtrade / set
```

Заготовки (`/ibtrader presets`):

| Заготовка | Что делает | Режим |
|---|---|---|
| `ore-buyer` · `farmer` · `fisher` · `hunter` | скупает руду, урожай, рыбу, лут с мобов (с дневными лимитами) | shop |
| `lumberjack` · `blacksmith` | покупает и продаёт дерево · продаёт инструменты и броню | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | открывает банк, обмен, `/realty`, блоки приватов, лотерею | action |
| `croupier` | открывает меню [казино](#casino) (или одну игру: `action casino:<игра>`) | action |
| `coin-merchant` | вещи за [монеты](#banknotes) в окне жителя | merchant |

<a id="trader-shop"></a>
### Магазин — покупает и продаёт за деньги

Возьмите предмет в руку: `/ibtrader additem <id> <цена покупки> <цена скупки> [штук] [запас]` (`0` — не продаёт / не скупает; предмет сохраняется целиком, с названием и чарами). `/ibtrader addcommand <id> <цена> <команда>` продаёт команду — ранг, кит; значок — предмет в руке.

- Левый клик — купить лот, Shift — сразу 8; правый — продать, Shift — всё. Кнопка внизу переключает покупку / продажу (удобно на Bedrock).
- Скупщик (`ore-buyer`, `hunter`...) только покупает: игрок продаёт свою руду или лут правым кликом; на левый клик по такому товару торговец подскажет.
- Деньги — той карты, где стоит торговец. Деньги за покупки идут в казну (`buy-to-treasury`); скупка — новые деньги или из казны (`sell-from-treasury`).
- У товара в `traders.yml`: `stock` и `restock-minutes`, `daily-limit` на игрока, `permission`, плавающая цена скупки (`price-drop-percent` на каждые `price-drop-step` проданных, не ниже `price-min-percent`, восстанавливается каждый час).

<a id="trader-merchant"></a>
### Окно жителя — вещь за вещь

Возьмите в руку то, что получит игрок: `/ibtrader addtrade <id> <цена> [цена2] [лимит]`. Цена — `DIAMOND:2`, `EMERALD:5` или монеты IB Economy `coin:10x5` — 5 монет по 10 карты торговца.

<a id="trader-clerks"></a>
### Служащие — открывают меню

`/ibtrader set <id> action bank` — клик открывает банк (любое [действие](#hologram-buttons)): банкир, меняла, риелтор, продавец лотереи.


```text
/ibtrader create casedonate villager                # NPC, который открывает донатный кейс
/ibtrader set casedonate action case:donate
```

### Вид и управление

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7Строка под именем
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [игрок]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

Голограмма или кнопка может открыть торговца: `/ibholo set <имя> click trader:<id>`. Поставленные торговцы сохраняются в `traders.yml`, заготовки — в `traders-templates.yml`, запас — в `traders-state.yml`. → [Настройки](CONFIG.ru.md#traders) · [Тексты шаблонов](#template-texts)

<p align="center"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="620"></a><br><sub>Торговцы из шаблонов: магазины, служащие, торговец за монеты — имена на языке игрока</sub></p>

---

<a id="cases"></a>
## 16. Кейсы и тотемы

Свои кейсы, без CrateReloaded и других плагинов. Посмотрите на любой блок — сундук, эндер-сундук, шалкер, бочку — и сделайте его кейсом. Над ним появятся название и цена, вокруг — частицы. ПКМ открывает меню со **всеми призами и шансами** и кнопками «открыть ключом», «открыть за деньги», «открыть бесплатно».

```text
/ibcase create spawn1 donate          # блок, на который смотрите, становится донатным кейсом
/ibcase create spawn2 common          # шаблоны: daily, common, rare, donate, legendary (/ibcase templates)
/ibcase givekey Steve donate 3        # 3 виртуальных ключа; в конце item — ключи предметом
/ibcase delete spawn1   ·   list   ·   additem <шаблон> <редкость> <вес>   ·   givetotem <игрок> <тотем> [дней]
```

| Шаблон | Как открыть | Что внутри |
|---|---|---|
| `daily` | бесплатно раз в день | еда, деньги, руда, иногда ключ |
| `common` · `rare` | ключом или за игровые деньги | руда, деньги, тотем бессмертия, Vip на 1–3 дня, донатный ключ |
| `donate` | ключом или за рубины | Vip, Vip+, Premium, Deluxe на 3–7 дней, магические тотемы, рубины назад |
| `legendary` | ключом или за рубины | Premium, Deluxe, Legend, Ultra; Legend навсегда с маленьким шансом |

<p align="center"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="820"></a><br><sub>Пять встроенных кейсов: надпись сверху, частицы вокруг — у каждого свои</sub></p>

**За какую карту.** Цена кейса и денежные призы идут на карту, где стоит кейс. Кейс в хабе может платить на другую карту: `/ibcase create spawn1 donate virus` — открывают в хабе, а цена списывается и деньги приходят на «Вирус». `cases.disabled-maps: [hub]` — кейсы за эти карты не работают: старый кейс в хабе без карты пишет об этом игрокам, а админ видит, как поставить его заново (`/ibcase delete spawn1`, затем `/ibcase create spawn1 donate virus`). `/ibcase list` показывает карту каждого кейса. Кнопка или NPC тоже открывают кейс за карту: `/ibholo create donatebtn button case:donate:virus`, `/ibtrader set <id> action case:donate:virus` (карты подсказывает Tab). Предметы, тотемы, опыт и команды из такого кейса ждут, пока игрок зайдёт на эту карту (инвентари карт разные); деньги приходят туда сразу.

<a id="case-animations"></a>
### Анимации

В `config.yml` — анимация **по умолчанию** для всех кейсов: `cases.animation` на блоке, `cases.menu-animation` без блока (голограмма, NPC, `/ibe open`). У каждого кейса может быть **своя** `animation:` в `cases-templates.yml` — тогда берётся она, остальные кейсы остаются по умолчанию. Встроенные кейсы: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Без блока `roulette`, `wheel`, `blind` и `quad` работают и там, а `circle`, `spin` и `beam` заменяются на `menu-animation`. Эпические и легендарные призы — с фейерверком и объявлением в чат и Discord.

| Анимация | Что видят игроки |
|---|---|
| `circle` (по умолчанию) | призы кружат над блоком и по одному исчезают, выпавший поднимается в центр |
| `spin` | предмет над блоком быстро сменяется, замедляется и останавливается на призе |
| `beam` | из кейса поднимается столб света, приз вылетает вверх со вспышкой |
| `quad` | вокруг игрока появляются 4 сундука и открываются по очереди, в последнем — приз |
| `roulette` | рулетка в меню, как в CS:GO (по умолчанию для `menu-animation`) |
| `wheel` | призы стоят кругом в меню, подсветка бежит по кругу и останавливается на призе |
| `blind` | 7 закрытых карт — игрок сам выбирает одну (через 20 секунд откроется сама) |

Во время анимации на блоке крышка сундука, эндер-сундука, шалкера или бочки открывается и снова закрывается.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Меню кейсов, колесо, выбор карты, открытие на блоке, ключи-предметы в магазине и /ibcase keys</sub></p>

<a id="case-look"></a>
### Вид кейса

Все настройки ниже есть в разделе `cases` в `config.yml` (по умолчанию для всех кейсов) и задаются для одного кейса в `cases-templates.yml`. Строка у кейса важнее; нет строки — берётся из `config.yml`. Больше эти файлы друг друга не перебивают.

| Настройка | Значения |
|---|---|
| `effect` | частицы вокруг кейса: `helix` (спираль) · `ring` (кольцо) · `vortex` (вихрь) · `beacon` (столб) · `sparkle` (искры) · `flame` (огоньки) · `none`. По умолчанию `ring`; встроенные: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | цвет частиц `"#RRGGBB"`; пусто — свой цвет эффекта |
| `above` | что висит над кейсом: `none` (только надпись, по умолчанию) · `key` (ключ кейса) · `preview` (призы по очереди) |
| `hologram` | надпись над кейсом: `true` (по умолчанию) / `false` |
| `animation` | анимация открытия, см. таблицу выше |

```yaml
cases:
  legendary:
    animation: quad
    effect: beacon
    effect-color: "#FFC93C"
    above: none
    hologram: true
```

<a id="case-buttons"></a>
### Кейс как кнопка-голограмма или NPC

Кейсу не обязателен блок: его меню открывают кнопка-голограмма, торговец или NPC другого плагина. Отдельный кейс за доллары и отдельный за рубины — это просто два шаблона:

```text
/ibholo create case-dollars button case:common      # кнопка кейса за доллары
/ibholo create case-donate button case:donate       # кнопка донатного кейса
/ibtrader create casedollars villager               # NPC, который открывает кейс за доллары
/ibtrader set casedollars action case:common
/ibtrader create casedonate villager                # NPC, который открывает донатный кейс
/ibtrader set casedonate action case:donate
/ibe open <игрок> case:donate                       # для NPC других плагинов (Citizens, ZNPCs…)
```

Кнопка и NPC показывают название своего кейса («Обычный кейс», «Донатный кейс») на языке сервера; своё название — `/ibholo set <имя> title …` или `/ibtrader set <id> name …`. Игровые деньги берутся с карты, где стоит игрок.

<a id="case-editing"></a>
### Как редактировать кейсы

- Всё содержимое кейсов — в `cases-templates.yml`, раздел `cases`: `price` и `currency` (`dollars` или `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` и список `rewards`. После правки — `/ibe reload`.
- Новый кейс — скопируйте шаблон под новым именем (`vip-case:`), измените и поставьте: `/ibcase create spawn3 vip-case`.
- Добавить предмет из руки с названием и чарами: `/ibcase additem <шаблон> <редкость> <вес>`; чем больше вес, тем чаще выпадает — игроки видят проценты в меню.
- Поставленные кейсы — в `cases.yml` (мир, блок, шаблон); `/ibcase delete <id>` убирает кейс, блок остаётся обычным.

<a id="case-own"></a>
### Свой кейс

1. Скопируйте любой шаблон в `cases-templates.yml` (раздел `cases`) под новым id, например `vip-case:`. Id — это то, что вы пишете в командах и плейсхолдерах; `name` — то, что видят игроки.
2. Задайте `name`, `icon`, как он открывается (`key`, `price` + `currency`, `free-every-hours`) и, если хотите, свои `animation`, `effect`, `above`. Затем `/ibe reload`.
3. Посмотрите на **любой блок** в пределах 6 блоков — сундук, шалкер, бочку, маяк, блок-статую — и введите `/ibcase create vipspawn vip-case`.
4. Возьмите в руку **любой предмет** — зачарованный, переименованный, с описанием, прокачанный — и введите `/ibcase additem vip-case epic 5`. Предмет сохраняется целиком; повторите для каждого приза. Деньги, привилегии, ключи, тотемы и команды дописываются в `rewards` вручную.
5. Ключи: `/ibcase givekey <игрок> vip-case 1 item`, в магазине — `ibcase givekey %player% vip-case 1 item`. В плейсхолдерах тот же id: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Или соберите кейс целиком в игре, не открывая файл — всё сразу сохраняется в `cases-templates.yml`, перезагрузка не нужна:

```text
/ibcase template create vip-case                                                               # пустой кейс
/ibcase template create vip-case donate                                                        # копия донатного
/ibcase template set vip-case name &d&lVIP case                                                # что видят игроки
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # значок, цена, ключ, анимация, частицы...
/ibcase template set vip-case animation default                                                # вернуть значение из config.yml
/ibcase template info vip-case                                                                 # настройки и призы с номерами
/ibcase template removeitem vip-case 3                                                         # убрать приз №3 (админы видят номера и в меню кейса)
/ibcase template delete vip-case                                                               # удалить (если он не стоит ни на одном блоке)
```

```yaml
cases:
  vip-case:                      # id: буквы, цифры, - и _
    name: "&d&lVIP case"
    icon: AMETHYST_CLUSTER
    key: true
    price: 0
    animation: wheel
    effect: helix
    effect-color: "#FF55FF"
    rewards:
      - {rarity: rare, weight: 20, item: "DIAMOND:5"}
```

Имена `items` и `total` заняты плейсхолдерами: команда их не примет, а кейс с таким именем, вписанный в файл руками, при запуске переименуется в `items1` / `total1` (поставленные кейсы переедут вместе с ним). Один кейс можно поставить на несколько блоков: `/ibcase create vipspawn2 vip-case`. Пустой кейс нельзя открыть, пока в нём нет призов.

<a id="case-prize-types"></a>
### Что можно положить в кейс

В любой кейс — за доллары или за рубины — можно положить любое из этого. Одна строка в `rewards` — один приз; `weight` — его шанс, `rarity` — цвет и объявление:

```yaml
rewards:
  - {rarity: common, weight: 30, item: "DIAMOND:3"}                # предмет (или из руки: /ibcase additem)
  - {rarity: common, weight: 25, money: 1000, currency: dollars}   # деньги любой валюты
  - {rarity: rare, weight: 10, rank: vip, time: 7d}                # привилегия на 7 дней (без time — навсегда)
  - {rarity: epic, weight: 5, key: donate, amount: 1}              # ключ от другого кейса
  - {rarity: epic, weight: 5, totem: luck, days: 3}                # магический тотем на 3 дня
  - {rarity: rare, weight: 8, xp: 15}                              # уровни опыта
  - {rarity: legendary, weight: 1, name: "&bFly 3d", icon: FEATHER, commands: ["lp user %player% permission settemp essentials.fly true 3d"]}
    # любые команды консоли со своим названием и значком
  - {rarity: epic, weight: 3, rank: vip, time: 3d, money: 1000, currency: dollars}
    # несколько вещей в одном призе
```

Свои магические тотемы — в разделе `totems` (`effects`, `sell-bonus`, `keep-inventory`, `days`), свои привилегии — в `ranks` (`weight`, `give`, `give-forever`).

<a id="case-keys"></a>
### Ключи

- **Виртуальные** ключи хранятся в базе: их не потерять и не украсть. **Ключи-предметы** можно передать, продать, положить в сундук; их нельзя поставить или подделать.
- `/ibcase keys` — ваши ключи, `/ibcase history` — последние призы. ПКМ по кейсу с его ключом в руке открывает сразу.
- **Донат-магазин продаёт ключи-предметы** от всех кейсов с ключом: `ibcase givekey %player% <шаблон> 1 item` в `shop.yml`. Названия ключа и тексты магазина — на языке игрока (`{key:donate}`, `{t:shop-price}`). Без `item` команда даёт виртуальный ключ — удобно для админов, наград за топ, промокодов и пополнения на сайте.
- Ключ, выпавший из кейса, — **виртуальный**: чат так и пишет «виртуальный ключ» и подсказывает, где он (`/ibcase keys`, меню кейса).
- Кнопка, голограмма или NPC открывают меню кейса: `/ibholo set <имя> click case:donate`, `/ibe open <игрок> case:donate`.

<a id="case-prizes"></a>
### Призы, привилегии и честность

- Приз — предмет (сохраняется из руки с названием и чарами), деньги любой валюты, привилегия на время (`{rank: vip, time: 7d}`), ключ от другого кейса, магический тотем, уровни опыта или любые команды.
- Привилегии — группы LuckPerms в `cases-templates.yml` (`ranks`): Vip, Vip+, Premium, Deluxe, Legend, Ultra с весами 30–55. Переименуйте их и добавьте свои; на время выдаётся через `parent addtemp ... accumulate`, поэтому срок уже имеющейся привилегии продлевается.
- Если выпала привилегия **ниже** той, что уже есть у игрока, приз перекручивается (`lower-rank: reroll`, по умолчанию). С `lower-rank: compensate` игроку возвращается потраченное — ключ или деньги, — и он может открыть ещё раз.
- С 1.3.6 так же и с привилегией, которая у игрока **уже есть**: повторно она не выпадает. В меню кейса у такой привилегии написано «✔ У вас уже есть» (или «✔ У вас привилегия выше») и «Вместо неё выпадет другой приз» (с `compensate` — «вернём ключ или деньги»).
- Гарантия (`pity`): после N открытий подряд без эпического приза следующий — эпический или лучше. `daily-limit` — открытий в день, `free-every-hours` — бесплатное открытие.
- Приз записывается до анимации: если игрок вышел или сервер остановился, он получит приз при следующем входе.

<a id="totems"></a>
### Тотемы

Обычный **тотем бессмертия** — простой приз. **Магические тотемы** работают, пока лежат во второй руке, и исчезают, когда кончится срок (`totems` в `cases-templates.yml`):

| Тотем | Действие |
|---|---|
| `luck` | Удача и **+20% денег** за `/sell` |
| `miner` | Спешка II |
| `night` | Ночное зрение |
| `speed` | Скорость II и прыгучесть |
| `keeper` | достаточно держать в инвентаре: при смерти вещи и опыт остаются, тотем ломается |

Тотемы нельзя бросить или поставить. Выдать вручную: `/ibcase givetotem <игрок> luck 3`.

Поставленные кейсы сохраняются в `cases.yml`, что внутри и цены — в `cases-templates.yml`. → [Настройки](CONFIG.ru.md#cases) · [Тексты шаблонов](#template-texts)

---

<a id="casino"></a>
## 17. Казино

Девять игр в одном меню: `/casino` открывает окно с красивым значком каждой игры — клик открывает игру. Казино **выключено по умолчанию** (`casino.enabled: false`): это азартные игры, включайте только там, где это разрешают ваши правила. Каждую игру можно выключить отдельно, у каждой своя команда, псевдонимы, валюта, пределы ставок и кнопки быстрых ставок.

<a id="casino-games"></a>
### Игры

| Игра | Команда | Против кого | Как играть |
|---|---|---|---|
| **Монетка** | `/coinflip` (`/cf`) | игроков | Доска открытых ставок: `/cf 1000 heads` выставляет ставку, любой может принять её в `/cf`. Прямой вызов: `/cf <игрок> <сумма>`, второй получает кнопки **[Принять] [Отказать]**. 50/50, монета крутится в меню. |
| **Джекпот** | `/jackpot` (`/jp`) | игроков | Все кладут деньги в общий банк своей карты. Когда входит второй игрок, запускается таймер (`duration-seconds`, 60). Шанс = доля в банке: 750 из 1000 — 75%. Победителя выбирает колесо из голов. |
| **Камень, ножницы, бумага** | `/rps <игрок> <сумма>` | игроков | Вызов → принятие → оба выбирают в меню (`pick-seconds`, не успел — случайный выбор). Ничья возвращает обе ставки. |
| **Краш** | `/crash` | сервера | Ставки `betting-seconds` (10), потом множитель растёт ×1.00, ×1.20, ×2.50… Заберите кнопкой или `/crash cashout`, пока не обвалилось. `/crash 1000 2` — автоматически заберёт на ×2. |
| **Рулетка** | `/roulette` | сервера | Вращение каждые `round-seconds` (30). 15 ячеек: 7 красных ×2, 7 чёрных ×2, 1 зелёная ×14. Ставка в меню или `/roulette red 500`. |
| **Мины** | `/mines` | сервера | Поле 5×5, от 1 до 24 мин (`/mines 500 5`). Каждая безопасная клетка повышает множитель, забрать можно в любой момент. Мина — ставка сгорает. Закрыли меню — выигрыш забирается. |
| **Башня** | `/tower` | сервера | 5 этажей, на каждом одна плитка — ловушка. Лёгкий — 4 плитки, средний — 3, сложный — 2 (вершина ×32 до вычета преимущества). Забрать можно после любого этажа. |
| **Слоты** | клик по автомату | сервера | Три барабана, платят три одинаковых или пара (таблица выплат — в меню). Автоматы стоят на блоках: посмотрите на блок, `/slots create <id>`. |
| **Блэкджек** | `/blackjack` (`/bj`) | сервера | Ещё, хватит, удвоить. Дилер добирает до 17. Победа платит ×2, блэкджек — 3:2, ничья возвращает ставку. |

Любая команда без аргументов открывает меню игры с кнопками быстрых ставок (`quick-bets`) и кнопкой «Своя сумма…» — сумма вводится в чат.

<a id="casino-limits"></a>
### Лимиты, налог и честность

- **За какую карту.** Ставки и выигрыши идут на карту, где стоит игрок. Голограмма, кнопка, NPC или автомат с картой играют за эту карту даже в хабе: `/ibholo create casino virus`, `/ibholo create jackpot virus`, действие кнопки или NPC `casino:crash:virus`, `/slots create lucky1 virus`, `/casino crash virus`. Карта видна в меню казино. `casino.disabled-maps: [hub]` закрывает казино для перечисленных карт.
- **Игр в день.** У каждой игры против сервера `daily-plays: 10` — 10 раундов в день на игрока. `0` — без лимита. У игр между игроками по умолчанию `0`. Право `ibeconomy.casino.unlimited` снимает лимит с игрока или группы.
- **Дневной лимит проигрыша.** `casino.daily-loss-limit` — сколько один игрок может проиграть за день во всех играх вместе. `0` (по умолчанию) — выключен.
- **Налог.** В играх между игроками победитель получает банк минус `fee-percent` (5%); налог идёт в [казну](#treasury) (`treasury.collect.coinflip` для монетки, `treasury.collect.casino` для джекпота и КНБ).
- **Преимущество сервера.** `house-edge` (10%) в краше, минах и башне; рулетка платит по `payout-red|black|green`; таблица слотов возвращает ≈ 94,8% на длинной дистанции (число видно в меню слотов). Символы и выплаты меняются в `casino.slots.symbols`.
- **Валюты.** По умолчанию только основная. Рубины и другие доп. валюты работают только с `casino.allow-extra-currencies: true` и валютой, указанной в `currency` игры.
- **Твинки.** `block-alts: true` — нельзя играть против своего второго аккаунта (тот же IP).
- **Крупные выигрыши.** Выигрыш больше `broadcast-win` (10 000) объявляется в чат.
- **Надёжность.** Ставка списывается до раунда, выигрыш выплачивается сразу. Если сервер остановился посреди раунда, ставка вернётся при следующем входе. Деньги казино пишутся в историю как `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND` (игроки) и `HOUSE_BET`, `HOUSE_WIN` (сервер).

<a id="casino-slots"></a>
### Игровые автоматы

1. Поставьте любой блок, где должен стоять автомат: раздатчик, нотный блок, расписной горшок.
2. Посмотрите на него и введите `/slots create lucky1`. Игроки кликают по нему правой кнопкой и играют.
3. `/slots list` — все автоматы, `/slots delete lucky1` — убрать. Пока автомат существует, блок нельзя сломать. Автоматы хранятся в `casino-slots.yml`.

`play-by-command: true` — игроки могут открыть слоты командой `/slots` где угодно.

<a id="casino-holograms"></a>
### Голограммы, кнопки и NPC

| Шаблон | Показывает | Пример |
|---|---|---|
| `casino` | топ-3 победителей казино: без карты — все карты, с картой — эта карта (`/ibholo create casino virus`); клик — меню казино | `/ibholo create casino` |
| `coinflip` | открытые ставки и самая крупная; клик — доска | `/ibholo create coinflip` |
| `jackpot` | банк, игроки и таймер карты, последний победитель; клик — войти | `/ibholo create jackpot anarchy` |
| `crash` | множитель прямо сейчас и последние результаты; клик — играть | `/ibholo create crash survival` |
| `roulette` | время до вращения и последние цвета; клик — ставка | `/ibholo create roulette survival` |

- **Кнопка любой игры:** `/ibholo create crashbtn button casino:crash` — заголовок станет названием игры на языке игрока. `casino` без игры — всё меню.
- **NPC-крупье:** `/ibtrader create dealer croupier` — заготовка `croupier` открывает меню казино. Для одной игры: `/ibtrader set dealer action casino:blackjack` — крупье получит название игры на языке игрока (если вы не дали ему своё имя).
- **Другие плагины** (Citizens, FancyNpcs, меню): `/ibe open %player% casino:roulette`.

<a id="casino-commands"></a>
### Команды, права, плейсхолдеры

| Команда | Что делает |
|---|---|
| `/casino` · `/casino <игра>` | Меню казино · открыть игру |
| `/casino stats [игрок]` | Сыграно, выиграно, проиграно, поставлено, прибыль по каждой игре |
| `/coinflip [<сумма> [heads\|tails]] \| <игрок> <сумма> [сторона] \| accept\|deny <игрок> \| cancel \| toggle \| stats` | Монетка; `cancel` — забрать свои ставки, `toggle` — не принимать вызовы |
| `/jackpot [сумма]` · `/rps <игрок> <сумма>` · `accept\|deny <игрок>` | Джекпот, камень-ножницы-бумага |
| `/crash [сумма [авто]] \| cashout` · `/roulette [<red\|black\|green> <сумма>]` | Краш, рулетка |
| `/mines [сумма [мины]]` · `/tower [сумма [easy\|medium\|hard]]` · `/blackjack [сумма]` | Мины, башня, блэкджек |
| `/slots create <id> [карта]` · `delete <id>` · `list` | Игровые автоматы (админ) |

Права: `ibeconomy.casino` — меню; `ibeconomy.casino.<игра>` — одна игра (по умолчанию все `true`; для монетки работает и старое `ibeconomy.coinflip`); `ibeconomy.casino.admin` (op) — `/slots create|delete`; `ibeconomy.casino.unlimited` (никто) — без дневного лимита игр.

Плейсхолдеры (`<игра>`: `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`):

| Плейсхолдер | Значение |
|---|---|
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` | Все игры: раунды, победы, поражения, % побед |
| `%ibeco_casino_wagered%` · `%ibeco_casino_profit%` | Все игры: поставлено денег, прибыль (может быть отрицательной) |
| `%ibeco_casino_<игра>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | То же для одной игры |
| `%ibeco_casino_<игра>_plays_left%` | Сколько игр осталось сегодня (`∞` — без лимита) |
| `%ibeco_casino_loss_left%` | Сколько ещё можно проиграть сегодня (`∞` — без лимита) |
| `%ibeco_casino_top_<игра\|all>_<n>_name%` · `_value` | Топ по прибыли, место `n` |
| `%ibeco_casino_top_map_<карта\|all>_<n>_name%` · `_value` | Топ одной карты по прибыли (все игры вместе); `all` — все карты |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Открытые ставки на доске, самая крупная |
| `%ibeco_jackpot_pot[_<карта>]%` · `_players` · `_left` · `_chance` | Джекпот карты (или вашей карты): банк, игроки, секунды, ваш шанс % |
| `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Последний победитель и банк |
| `%ibeco_crash_multiplier[_<карта>]%` · `_state` · `_players` · `_left` | Краш: множитель, состояние, игроки, секунды до старта |
| `%ibeco_crash_history%` · `%ibeco_crash_last%` | Краш: последние результаты, последняя точка обвала |
| `%ibeco_roulette_left[_<карта>]%` · `_players` | Рулетка: секунды до вращения, игроки |
| `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Рулетка: последние числа, последнее число и цвет |

Денежные плейсхолдеры принимают `_formatted` и `_short`. → [Настройки](CONFIG.ru.md#casino)

> [!NOTE]
> **Переход с 1.3.2.** Старый раздел `coinflip:` при первом запуске переносится в `casino.coinflip` (команда, валюта, пределы, налог, псевдонимы). Если монетка была включена, казино включается только с монеткой; остальные игры включите сами.

---

<p align="center"><a href="#contents">↑ К содержанию</a> · <a href="CONFIG.ru.md">Справочник по настройкам</a> · <a href="README.ru.md">README</a></p>
