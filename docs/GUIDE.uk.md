<p align="center"><img src="images/banner.png" alt="IB Economy" width="760"></p>

<h1 align="center">IB Economy — Посібник</h1>

<p align="center">
<a href="GUIDE.md">English</a> · <a href="GUIDE.ru.md">Русский</a> · <b>Українська</b> · <a href="GUIDE.de.md">Deutsch</a> · <a href="GUIDE.es.md">Español</a> · <a href="GUIDE.fr.md">Français</a> · <a href="GUIDE.pl.md">Polski</a> · <a href="GUIDE.pt.md">Português</a> · <a href="GUIDE.tr.md">Türkçe</a> · <a href="GUIDE.zh.md">中文</a>
</p>

<p align="center">
Як працює кожна функція і як її налаштувати — крок за кроком.<br>
Кожне налаштування зі значенням за замовчуванням: <a href="CONFIG.uk.md"><b>довідник з налаштувань</b></a> · Огляд: <a href="README.uk.md"><b>README</b></a>
</p>

---

<a id="contents"></a>
## Зміст

| | | |
|---|---|---|
| **1. [Початок роботи](#getting-started)** | **6. [Привати блоками](#block-privates)** | **11. [Топ, голограми та екрани](#tops-and-screens)** |
| [Встановлення](#installation) · [Переїзд](#moving-in) | **7. [Продаж регіонів](#region-shop)** | [Топ](#top) · [Голограми](#holograms) · [Привітання](#join-greeting) |
| [Хто зберігає гроші](#economy-provider) · [Мережа](#network) | **8. [Скарбниця і податки](#treasury-and-taxes)** | [Публічний топ](#public-top) · [Bedrock](#bedrock) · [Плейсхолдери](#placeholders) |
| **2. [Валюти і карти](#currencies-and-maps)** | [Скарбниця](#treasury) · [Податки](#taxes) · [Втрата при смерті](#death-loss) | **12. [Захист та інструменти адміна](#protection-and-admin)** |
| [Валюти](#currencies) · [Карти](#maps) · [Обмін](#exchange) | **9. [Ігри та спільнота](#games-and-community)** | [Захист від твінків](#alt-protection) · [Скасування і статистика](#undo-and-stats) |
| [Гроші між картами](#map-transfer) · [Сезони](#seasons) | [Нагороди за голову](#bounties) · [Лотерея](#lottery) · [Цілі](#server-goals) | [Резервні копії](#backups) · [Оновлення](#update-check) |
| **3. [Перекази і торгівля](#paying-and-trading)** | **10. [Магазини і донат](#shops-and-donations)** | **13. [Discord і веб-панель](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Таблички](#signs) · [Рахунки](#shared-accounts) | [Донат-магазин](#donation-shop) · [Поповнення](#website-top-up) | **14. [Мови, команди, API](#languages-and-api)** |
| **4. [Банк і грошові інструменти](#bank-and-money-tools)** | [Підписки](#subscriptions) | **15. [Торговці (NPC)](#traders)** |
| [Банк](#bank) · [Банкноти](#banknotes) · [Кредити](#loans) · [Страховка](#insurance) | | [Магазин](#trader-shop) · [Вікно жителя](#trader-merchant) · [Службовці](#trader-clerks) |
| **5. [Заробіток](#earning-money)** | | **16. [Кейси й тотеми](#cases)** |
| [За онлайн](#playtime-reward) · [Щоденна](#daily-reward) · [Моби і руда](#mobs-and-ore) | | [Ключі](#case-keys) · [Призи](#case-prizes) · [Тотеми](#totems) |
| [Шахти](#mines) · [/sell](#sell) · [Нагороди за топ](#top-rewards) | | **17. [Казино](#casino)** · [Ігри](#casino-games) · [Ліміти](#casino-limits) · [Слоти](#casino-slots) |

> [!TIP]
> Кожна функція має свій розділ у `config.yml` з `enabled: true/false`. Змінили значення — введіть `/ibe reload`. Вимкнена функція не реєструє команди.

---

<a id="getting-started"></a>
## 1. Початок роботи

<a id="installation"></a>
### Встановлення

1. Покладіть `IBEconomy-<версія>.jar` у `plugins/`.
2. Встановіть **Vault** або **VaultUnlocked**, якщо ваші магазини й роботи використовують Vault (майже всі).
3. Запустіть сервер — з'явиться `plugins/IBEconomy/` з `config.yml`, `currencies/` і `lang/`.
4. Вкажіть карти в `world-groups` і мову в `language`, потім `/ibe reload`.

> [!NOTE]
> Стоїть інший плагін економіки (CMI, EssentialsX, EasyEco)? Спершу прочитайте [Хто зберігає гроші](#economy-provider).

<a id="moving-in"></a>
### Переїзд з іншого плагіна

1. Встановіть IB Economy поруч зі старим плагіном і запустіть сервер.
2. Виконайте одну команду імпорту:

| Команда | Звідки бере баланси |
|---|---|
| `/ibe import cmi` · `xconomy` · `tne` | CMI, XConomy, TheNewEconomy — прямо з їхньої бази SQLite |
| `/ibe import easyeco` | EasyEco разом з його картами |
| `/ibe import essentials` | `userdata` EssentialsX |
| `/ibe import playerpoints rubies` | PlayerPoints у валюту rubies |
| `/ibe import vault <плагін>` | будь-яка економіка у Vault (зокрема коли старий плагін зберігає гроші в MySQL) |

3. Перевірте попередній перегляд і підтвердьте `/ibe confirm` протягом 30 секунд. Можна вказати валюту й карту: `/ibe import cmi dollars survival`.
4. Приберіть старий плагін (або вимкніть його економіку) і перезапустіть сервер.

<a id="economy-provider"></a>
### Хто зберігає гроші

Одне налаштування `economy-provider` вирішує, хто зберігає **основну** валюту:

| Значення | Що відбувається |
|---|---|
| `ibeconomy` | Гроші зберігає IB Economy, реєструється у Vault і бере `/balance`, `/pay`, `/baltop`. **Рекомендовано.** |
| `CMI`, `Essentials`, `XConomy`... | Основну валюту зберігає цей плагін. IB Economy працює з нею через Vault, свої `/balance` і `/pay` не реєструє, але дає дод. валюти, банк, банкноти, нагороди й плейсхолдери. |
| `auto` | Якщо знайдено інший плагін економіки — він, інакше IB Economy. |

<a id="network"></a>
### Мережа серверів (BungeeCord, Velocity)

Одному серверу тут нічого не потрібно. Для кількох серверів зі спільними грошима:

1. Створіть одну базу MySQL або MariaDB.
2. На кожному сервері: `storage.type: mysql` з однаковим підключенням, `network.enabled: true` і своє `network.server-name`.
3. Скрізь однакові файли `currencies/` і `world-groups`.
4. `network.run-global-tasks: true` — **рівно на одному** сервері: він веде податки, лотерею, вклади й перевірку кредитів.
5. Перезапустіть. `/ibe info` покаже «Network: on».

Кожна зміна балансу — один атомарний запис у базу, тож гроші не губляться й не витрачаються двічі навіть на двох серверах одночасно. `sync: database` нічого не потребує, `sync: redis` — миттєво. На проксі нічого ставити не треба. → [Налаштування](CONFIG.uk.md#basics)

---

<a id="currencies-and-maps"></a>
## 2. Валюти і карти

<a id="currencies"></a>
### Валюти

Кожен файл у `currencies/` — одна валюта; ім'я файлу — її id (`dollars`, `rubies`). Скопіюйте файл, щоб додати валюту: донатну, жетони, кристали.

<details>
<summary><b>Приклад: currencies/rubies.yml</b></summary>

```yaml
name: "Ruby"
name-plural: "Rubies"
symbol: "R"
format: "{amount} {symbol}"
decimals: 0
per-world-group: false     # один баланс на весь сервер
starting-balance: 0
max-balance: -1            # -1 = без межі
pay: {enabled: true, tax-percent: 0, minimum: 1, cooldown-seconds: 5}
protected-from-wipes: true # для вайпу потрібен --force
command: {name: rubies, aliases: [ruby]}
```
</details>

- Рівно в однієї валюти `primary: true` — її використовують Vault, магазини й роботи.
- `per-world-group: true` — свій баланс на кожній карті; `false` — один на весь сервер.
- Адмінам: `/rubies give|take|set <гравець> <сума>` — кожна валюта може мати свою команду. → [Усі налаштування валюти](CONFIG.uk.md#currency-files)

<a id="maps"></a>
### Карти

Світи об'єднуються в карти. Кожна карта має свій баланс і свою назву:

```yaml
world-groups:
  survival_group: [survival, survival_nether, survival_the_end]
  anarchy_group: [anarchy, anarchy_nether, anarchy_the_end]
group-names:
  survival_group: "Виживання"
  anarchy_group:          # назва кожною мовою
    en: "Anarchy"
    uk: "Анархія"
```

- Гравці бачать `group-names` у чаті, меню, на банкнотах і в плейсхолдерах. Змінюйте коли завгодно.
- Світи не зі списку належать до карти `default`.
- **Не перейменовуйте id групи** (`survival_group`), якщо на ньому вже є гроші — гроші зберігаються за цим id.

> [!IMPORTANT]
> **Гроші лишаються на своїй карті.** `/pay`, запити оплати, банк і спільні рахунки працюють на тій самій карті, а банкноту можна обготівкувати лише там, де її виписали. Зароблене на анархії не витратити на виживанні.

<a id="exchange"></a>
### Обмін валют

`/exchange rubies dollars 5` за вашими курсами і лише в дозволених напрямках:

```yaml
exchange:
  fee-percent: 0
  rates:
    rubies-dollars: 100   # 1 рубін = 100 доларів, лише в цей бік
```

Не дозволяйте обмін в обидва боки між валютою «за картами» і спільною — інакше через неї гроші підуть між картами.

<p align="center"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="420"></a><br><sub>/exchange — курси обміну</sub></p>

<a id="map-transfer"></a>
### Гроші між картами

Гравці переносять **свої** гроші з карти на карту дозволеними маршрутами. Комісія йде до скарбниці.

| Команда | Що робить |
|---|---|
| `/mapmoney` | показує маршрути |
| `/mapmoney survival 5000` | з поточної карти на Виживання |
| `/mapmoney anarchy virus 5000` | з будь-якої карти |

```yaml
map-transfer:
  no-return: true     # після Анархія → Виживання вже ніколи Виживання → Анархія
  once: false         # true = кожен маршрут один раз
  min: 100
  daily-limit: 0
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" = будь-яка карта
```

Немає маршруту — немає переказу. → [Налаштування](CONFIG.uk.md#seasons-maps-realty)

<a id="seasons"></a>
### Сезони і зала слави

Вайп карти — одна команда: `/ibe reset dollars anarchy 0` (або `all` для всіх карт). Перед вайпом плагін:

- робить копію **всіх** балансів у `backups/` (`/ibe restore <файл>` поверне їх);
- зберігає топ карти як сезон — сезон 1, 2, 3...

Старі топи: `/halloffame anarchy`, `/halloffame anarchy 2`, `/baltop anarchy season 1`. На табло: `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%`.

---

<a id="paying-and-trading"></a>
## 3. Перекази і торгівля

<a id="pay"></a>
### /pay, запити і меню з головами

- `/pay <гравець> <сума> [валюта]`; `/pay * <сума>` — усім онлайн.
- Суми від `pay.confirm-above` (10 000) потребують кліку в меню підтвердження.
- `/pay` **без аргументів** відкриває голови гравців онлайн → кнопки сум або «Інша сума» → підтвердження. Кнопка змінює валюту.
- `/payrequest <гравець> <сума>` — попросити грошей з кнопками **Оплатити / Відмовити**. `/paytoggle` — заборонити вхідні перекази.
- Під час входу гравець бачить, скільки грошей надійшло, поки його не було.
- Денний ліміт `/pay` за валютами: `pay-limit` (за замовчуванням вимкнено).

<p align="center">
<a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="380"></a>
<a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="380"></a><br>
<sub>Підтвердження великого переказу · /history</sub>
</p>

<a id="trade"></a>
### Безпечний /trade

1. `/trade <гравець>` надсилає запит з кнопками **[Прийняти] / [Відхилити]** (60 секунд).
2. У спільному вікні в кожного своя половина: клік по предмету в інвентарі кладе його, клік у своїй половині — забирає. Гроші — кнопки `+сума` або своя сума.
3. Червона/зелена вовна — ваше підтвердження; будь-яка зміна скидає обидва.
4. Обмін відбувається, лише коли підтвердили **обидва**. Закрили вікно, вийшли чи сервер зупинився — кожному повертається своє.

Гроші перевіряються ще раз у момент обміну; діють ті самі захисти, що й у `/pay`. `trade.max-distance: 32` (0 — будь-де, для грошей потрібна одна карта).

<p align="center"><a href="images/gallery/1.1.2-trade.png"><img src="images/gallery/1.1.2-trade.png" width="620"></a><br><sub>Запит з кнопками, обидві половини вікна, підтверджують обидва</sub></p>

<a id="signs"></a>
### Таблички-магазини

Пишуться як в EssentialsX:

```text
[Buy]      [Sell]     [Trade]        [SellAll]   <- рядок 1
1          16         4                          <- кількість
diamond    wheat      hand                       <- id предмета або hand = предмет у руці
100        5          B 100 : S 60               <- ціна
```

| Табличка | Хто створює | Що робить |
|---|---|---|
| `[Buy]` / `[Sell]` | адміни (`ibeconomy.sign.create.buy` / `.sell`) | купити в сервера / продати серверу, без скрині |
| `[Trade]` | гравці | магазин на скрині або бочці: ПКМ купує, ЛКМ продає; власник отримує або платить гроші |
| `[SellAll]` | адміни (`ibeconomy.sign.create.sellall`) | продає весь інвентар за цінами `prices.yml`; рядок 2 порожній = усе, або один предмет. Працює навіть з вимкненим `/sell` |

- Після ціни можна вказати валюту: `100 rubies`.
- Власник бачить запас по кліку і знімає табличку **Shift + ЛКМ**.
- Таблички вкриті воском; чужі не відкриють, не зламають, не підірвуть скриню і не спорожнять її лійкою.

<p align="center"><a href="images/gallery/1.1.2-signs.png"><img src="images/gallery/1.1.2-signs.png" width="620"></a><br><sub>Табличка [Buy] сервера · магазин гравця [Trade] на скрині</sub></p>

<a id="shared-accounts"></a>
### Спільні рахунки і банки кланів

- `/account create <ім'я>`, `add <гравець>`, `deposit`, `withdraw` — рахунок клану, міста або команди з власником і учасниками (до `shared-accounts.max-per-player` в одного власника).
- `/clanbank` — банк клану чи міста для **будь-якого** плагіна кланів через PlaceholderAPI. SimpleClans: `%simpleclans_clan_tag%` / `%simpleclans_is_leader%`; Towny: `%townyadvanced_town%` / `%townyadvanced_is_mayor%`. Знімають лише лідери; є регулярний податок клану.

<p align="center"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="420"></a><br><sub>/account — спільні рахунки</sub></p>

---

<a id="bank-and-money-tools"></a>
## 4. Банк і грошові інструменти

<a id="bank"></a>
### Банк з відсотками

`/bank` — заощадження окремо від гаманця. Магазини й `/pay` їх не витрачають.

- Відсотки кожні `interest-interval-minutes`: заощадження × `interest-percent`, але не більше `max-interest`.
- AFK-гравці нічого не отримують, тож AFK-ферми не працюють. З налаштуваннями за замовчуванням 3-й рівень дає максимум 400 на годину.
- `/bank upgrade` купує наступний рівень (більше місткість і відсоток).

```yaml
bank:
  levels:
    1: {capacity: 10000, interest-percent: 0.2, max-interest: 20, upgrade-cost: 0}
    2: {capacity: 50000, interest-percent: 0.3, max-interest: 150, upgrade-cost: 5000}
    3: {capacity: 250000, interest-percent: 0.4, max-interest: 400, upgrade-cost: 25000}
```

<p align="center"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="420"></a><br><sub>/bank — меню банку</sub></p>

<a id="banknotes"></a>
### Банкноти і монети

| | Банкнота `/withdraw` | Монети `/coins` |
|---|---|---|
| Що це | паперовий предмет із сумою | гроші у вигляді золотих предметів, складаються в стак |
| Обготівкувати | ПКМ | `/coins deposit [hand\|all]` або ПКМ |
| Проти дюпу | кожна банкнота спрацьовує один раз | сервер рахує видані монети і більше не прийме |
| За замовчуванням | увімкнено | вимкнено |

- **Іменна банкнота:** `/withdraw <сума> [валюта] <гравець>` — обготівкувати може лише цей гравець.
- Обидві обготівковуються лише на тій карті, де створені.

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Строкові вклади з кнопкою [Закрити достроково] · Іменна банкнота</sub></p>

<a id="loans"></a>
### Кредити і вклади

**Кредит у сервера** — `/loan take <сума>`, `/loan repay [сума|all]`. Борг = сума + `interest-percent`. Прострочення: разовий штраф, `/pay` і банкноти заблоковано, борг сам списується з гаманця. Що вищий рівень банку, то більший кредит; `from-treasury: true` — кредити зі скарбниці.

**Строкові вклади** — `/termdeposit open week 5000`: гроші заморожені на строк і повертаються з відсотками. `close <id>` достроково — без відсотків.

**Позики між гравцями** — `/lend Steve 1000 10 7` пропонує Стіву 1000 під 10% на 7 днів (він поверне 1100).

1. Стів відповідає кнопками **[Прийняти] / [Відмовити]** або `/lend accept|deny` протягом 2 хвилин.
2. `/lend` показує борги в обидва боки з кнопкою **[Повернути]**; `/lend repay <номер> [сума]` — частинами.
3. Після строку борг списується сам; поки не повернув — позичальник не може переказувати гроші.

<a id="insurance"></a>
### Страховка

`/insurance buy 7` — поки застрахований, смерть не коштує грошей (див. [Втрата при смерті](#death-loss)) або коштує менше з `cover-percent`. Внесок іде до скарбниці.

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance buy · /lend між гравцями</sub></p>

→ [Налаштування: кредити, вклади, страховка](CONFIG.uk.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Заробіток

**У хабі долари не заробляються.** `no-income-maps: [hub]` у `config.yml` — на цих картах гроші за картами не заробити: `/sell` і sell all, таблички продажу, торговці без своєї карти, моби й руда, обмін у долари, кредит, обготівкування чеків, промокоди на долари. Рубіни (спільна валюта) не обмежуються. `[]` — без обмеження. У хабі `/exchange` пропонує в чаті кнопки карт (`exchange.credit-maps`).

<a id="playtime-reward"></a>
### Нагорода за онлайн

Кожні `interval-minutes` **активної** гри гравець отримує гроші. Бездіяльність довше `afk-minutes` не рахується.

```yaml
playtime-rewards:
  interval-minutes: 30
  disabled-maps: [hub]
  mode: best                 # best = лише найбільша нагорода; all = усі відповідні
  rewards:
    default: {permission: "", amount: 50}
    vip: {permission: "ibeconomy.reward.vip", amount: 100, maps: [survival]}
```

У кожної нагороди: право (порожньо — всім), валюта, сума, команди консолі (`%player%`) і карти.

<a id="daily-reward"></a>
### Щоденна нагорода

`/daily` — нагорода з бонусом за серію (+50 за кожен день поспіль, до 7 днів) і множниками за правами (`ibeconomy.daily.vip: 1.5`).

- Для валюти «за картами» нагорода приходить на карту, де стоїть гравець.
- **У хабі** витрачати нічого, тому `/daily` показує кнопку кожної карти, і гравець обирає. `/daily <карта>` — одразу туди.
- `reward-maps` обмежує карти; `choose-map: false` — «тут недоступно» замість кнопок.

<p align="center">
<a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="380"></a>
<a href="images/gallery/1.1-lottery-daily.png"><img src="images/gallery/1.1-lottery-daily.png" width="380"></a><br>
<sub>У хабі /daily питає карту · Лотерея, щоденна нагорода і /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Гроші за мобів і руду

За замовчуванням вимкнено. Ціна за моба і за руду, виплата раз на хвилину одним рядком історії; над хотбаром `+сума`.

- **Ніколи не платять:** креатив, моби зі спавнерів/яєць/розмноження, ґолеми, поділені слизні, руда, поставлена гравцем, шовковий дотик.
- `chunk-kill-limit: 30` за 10 хвилин — мобоферми й AFK-фарм перестають платити.
- `hourly-cap: 2000`, `ores-only-in-mines`, карти, де платить, бонус VIP (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Шахти з оновленням руди

Короб, що сам заповнюється рудою, наприклад у хабі анархії. Лише для адмінів (`ibeconomy.mine.admin`).

**1. Виділіть місце** — будь-яким способом:

| Спосіб | Як |
|---|---|
| `/ibmine wand` | золота сокира: ЛКМ — кут 1, ПКМ — кут 2 |
| WorldEdit `//wand` | його виділення підхопиться саме |
| `/ibmine pos1` / `pos2` | блок, на який дивитесь |

**2. Створіть шахту** (перше слово після `create` — її ім'я):

```text
/ibmine create hub                      # стандартна суміш з mines.default-blocks
/ibmine create iron iron_ore            # лише залізо
/ibmine create ores iron_ore gold_ore   # навпіл
/ibmine create mix stone:70 iron_ore:30 # свої частки
/ibmine create rubies modid:ruby_ore    # моди теж працюють
/ibmine create hub copy                 # режим копії — шахта, збудована вручну
```

**3. Налаштуйте оновлення:**

```text
/ibmine interval hub 15        # кожні 15 хвилин (0 = без таймера)
/ibmine percent hub 70         # або коли викопано 70%
/ibmine set hub diamond_ore 10 / unset hub coal_ore
/ibmine reset hub | info hub | list | delete hub
```

> [!TIP]
> **Режим копії** — збудуйте шахту вручну (будь-які блоки, моди теж), виділіть і введіть `/ibmine create hub copy`. Кожне оновлення повертає ту саму картинку. Змінили дизайн? Перебудуйте і `/ibmine copy hub`. Повітря всередині копії лишається повітрям і не рахується блоком.

- Шахта заповнюється одразу після створення; гравців усередині піднімає нагору перед кожним оновленням.
- **Автопідбір:** видобуток одразу потрапляє в інвентар тому, хто зламав блок — ніхто поруч не забере; що не влізло, лежить на землі лише для нього.
- Плейсхолдери: `%ibeco_mine_hub_reset%`, `%ibeco_mine_hub_left%`.
- Поставте поруч [табличку](#signs) `[SellAll]` — один клік продає руду.

<p align="center">
<a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="380"></a>
<a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="380"></a><br>
<sub>Змішана шахта · шахта з одного блока</sub>
</p>

→ [Налаштування: заробіток і шахти](CONFIG.uk.md#earnings-and-mines)

<a id="sell"></a>
### /sell і /worth

`/sell hand|all|<предмет>`, `/worth [предмет]` — продати предмети серверу. За замовчуванням вимкнено.

- Ціни в `prices.yml`: загальні й свої для кожної карти (`0` — на цій карті не купується).
- Предмети з назвою або чарами не купуються; `daily-limit` обмежує гроші на день.
- **Плаваючі ціни** (за замовчуванням вимкнено): кожні `step` проданих предметів знижують ціну на `drop-percent`, не нижче `min-percent`; ціни відновлюються щогодини.

<a id="referrals"></a>
### Реферали і промокоди

- **Реферали:** новачок пише `/referral <запросивший>` у першу годину. Через 2 години гри обидва отримують нагороду і запускаються ваші команди. Акаунти з одного IP не можуть запрошувати один одного.
- **Промокоди** (за замовчуванням вимкнено): `/promo START2027` — сума, кількість використань, на гравця, строк, право, команди. → [Налаштування](CONFIG.uk.md#more-features)

<a id="top-rewards"></a>
### Нагороди за топ тижня і місяця

Кожні 7 днів троє, хто **заробив** найбільше на карті, отримують 5000 / 3000 / 1000; кожні 30 днів — 15000 / 9000 / 3000. Окремо на кожній карті.

- **Заробіток** = продаж, моби й руда, щоденна нагорода, нагороди, лотерея, нагороди за голову, відсотки, реферали. Перекази від гравців не рахуються — місце не купити. `by: balance` — за грошима наприкінці періоду.
- Призи йдуть **зі скарбниці** — якщо не вистачає, приз зменшується. Поповнити: `/treasury add 20000 dollars anarchy`.
- Більше місць: `rewards: [10000, 5000, 3000, 1000, 500]`; приз дня: `day: {days: 1, rewards: [500]}`; команди за місцями дають ранги чи предмети.
- `/toprewards` — періоди, призи і скільки лишилося; `/toprewards payout week` — виплатити зараз (адмін). Плейсхолдер `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Приклад: top-rewards</b></summary>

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
      commands:            # список на кожне місце: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Привати блоками

> Потрібен **WorldGuard 7**. Команди: `/privat`, `/phome`.

Гравець ставить блок привату — навколо з'являється регіон WorldGuard, власник — гравець (пріоритет 10). Кожна карта в `private-blocks.maps` має свої налаштування і світи; в інших світах блок звичайний.

<p align="center"><a href="images/gallery/1.2.1-privates.png"><img src="images/gallery/1.2.1-privates.png" width="640"></a><br><sub>Привати всіх видів: власник, розмір, міцність у сердечках, антирейд, номер</sub></p>

### Анархія і виживання

| | Анархія | Виживання |
|---|---|---|
| Розмір | куб: 5×5×5 ... 31×31×31 | на всю висоту світу |
| Вибухи | динаміт ламає блоки всередині (рейди) | усередині нічого не ламається |
| Міцність | сердечка, кожен вибух поруч знімає 1 | немає — привати вічні |
| Сповіщення про рейд, щит, прихований приват | увімкнено | вимкнено |
| Прапорці WorldGuard | `pvp: allow` | `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` |

Кожна додаткова функція (`shield`, `hide`, `effects`, міцність) вмикається й вимикається окремо для карти.

### Розмір і висота

Блок — центр. `size` — ширина й довжина: сам блок плюс `(size − 1) / 2` блоків у кожен бік. `height` — так само вгору і вниз:

| Вид | `size` | `height` | Униз + блок + угору | Регіон |
|---|---|---|---|---|
| залізний | 5 | 2 | 2 + 1 + 2 | 5×5×5 |
| золотий | 7 | 3 | 3 + 1 + 3 | 7×7×7 |
| алмазний | 11 | 5 | 5 + 1 + 5 | 11×11×11 |
| смарагдовий | 15 | 7 | 7 + 1 + 7 | 15×15×15 |
| незеритовий | 31 | 15 | 15 + 1 + 15 | 31×31×31 |

`height: 0` — від бедроку до неба (виживання). Можна додати свої види блоків зі своїми розмірами й цінами. Новий розмір діє на нові привати.

### Встановлення і гра

- **Shift** — ставиться звичайний блок. Усередині свого привату блок завжди звичайний (з нього можна будувати). `/privat toggle` — вимкнути привати для себе.
- Приват не залізає на інші привати й регіони з пріоритетом 10+ (поставте спавну й хабу 10 або більше). У зони з нижчим пріоритетом стає.
- **Клік по блоку** — меню привату (на Bedrock — форми).
- **Повідомлення про вхід і вихід** для своїх приватів — у чат або над хотбаром.

### Міцність і рейди (анархія)

- Вибух із `damaged-by` ближче `damage-radius` (4) до блока знімає 1. На нулі блок зникає (без дропу), регіон видаляється.
- Сам блок не ламається ні вибухом, ні поршнями, ні візерами, ні ендерменами.
- Влучання запускає **рейд** на 2 хвилини: власник і учасники отримують напис, звук і повідомлення з координатами; поки йде рейд — не можна зняти, полагодити й увімкнути щит.
- `/privat repair` і `/privat upgrade` — за гроші, до скарбниці.

### Щит, приховані привати, ефекти

| Команда | Що дає |
|---|---|
| `/privat shield 6` | антирейд-щит: 6 годин вибухи нічого не роблять (платно, перерва між щитами) |
| `/privat hide` | прихований приват: голограму й інформацію бачать лише учасники (за рубіни) |
| `/privat effects` | невидимість, опір (рубіни), поспіх, швидкість, регенерація, нічний зір (гроші) — на 1 годину всередині привату |
| `/privat add\|remove <гравець>` | учасники |
| `/phome [n]` · `/privat sethome` | телепорт у свій приват (5 с не рухаючись) |
| `/privat shop` | купити блоки привату, наприклад у хабі анархії |
| `/privat give <гравець> <вид>` | адмін: видати блоки привату |

<p align="center"><a href="images/gallery/1.2.1-privat-menus.png"><img src="images/gallery/1.2.1-privat-menus.png" width="640"></a><br><sub>/privat shop · меню привату · антирейд-щит · повідомлення про вхід і вихід</sub></p>

### Рядки голограми

`hologram.lines` для кожної карти: `type, owner, size, durability, shield, id`. Міцність і щит видно, лише якщо вони є на карті. Без `lines` — автоматично.

→ [Усі налаштування приватів](CONFIG.uk.md#block-privates)

---

<a id="region-shop"></a>
## 7. Продаж регіонів

> Потрібен **WorldGuard 7** (WorldEdit для виділення).

Продавайте або здавайте в оренду готові регіони (будинки) за гроші їхньої карти:

```text
//wand                                    (виділіть будинок)
/rg define house1
/realty add house1 sale 50000             # продаж назавжди
/realty add house2 rent 5000 7            # оренда: 5000 за 7 днів
/realty add house3 sale 300 rubies        # інша валюта
```

| Хто | Команди |
|---|---|
| Гравці | `/realty` — меню (зелений — продається, жовтий — оренда, лаймовий — ваш); `/realty list`; `buy\|rent\|extend <регіон>`; `my`, `info`, `tp`, `sell` |
| Адміни | `/realty free <регіон>` — виселити; `/realty remove <регіон>` — зняти з продажу |

- Покупець стає єдиним власником у WorldGuard, звичайний захист WG працює.
- Оренда закінчується сама; за `warn-hours` приходить нагадування. Гроші від продажів і оренди йдуть до скарбниці.

<p align="center">
<a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="380"></a>
<a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="380"></a><br>
<sub>Меню /realty · /realty list та info</sub>
</p>

---

<a id="treasury-and-taxes"></a>
## 8. Скарбниця і податки

<a id="treasury"></a>
### Скарбниця

Податки, комісії й втрати збираються до скарбниці, а не зникають. З неї можна платити призи й кредити.

| Команда | Що робить |
|---|---|
| `/treasury` | гроші у скарбниці на кожній карті |
| `/treasury give <гравець> <сума>` | виплатити приз (адмін) |
| `/treasury take <сума>` | забрати гроші (адмін) |
| `/treasury add <сума> [валюта] [карта]` | покласти гроші (адмін) |

`collect.<джерело>: false` — ці гроші просто йдуть з економіки. → [Налаштування](CONFIG.uk.md#treasury-and-taxes)

<a id="taxes"></a>
### Податки

| Податок | Як працює | За замовчуванням |
|---|---|---|
| **На дохід** | відсоток від вибраного доходу (моби, руда, продаж...) | вимкнено |
| **На багатство** | відсоток із частини вище порогу (1 000 000 при 0.5% → баланс 3 000 000 платить 10 000) | вимкнено |
| **На неактивних** | хто не заходив 60 днів, втрачає 5% на день, не нижче 1000 | вимкнено |
| **На переказ** | за валютами, `pay.tax-percent` | 0% |

Без податків: `ibeconomy.tax.exempt`.

<a id="death-loss"></a>
### Втрата грошей при смерті

За замовчуванням вимкнено, лише на вказаних картах (анархія!). Гравець втрачає `percent` гаманця: **вбивці**, **банкнотою** на землю, до **скарбниці** або нікуди. Не втрачають: `ibeconomy.deathloss.exempt` і застраховані.

---

<a id="games-and-community"></a>
## 9. Ігри та спільнота

<a id="bounties"></a>
### Нагороди за голову

`/bounty set <гравець> <сума>` — хто вб'є ціль, отримає нагороду. Комісія йде до скарбниці; незатребувані нагороди через 7 днів повертаються тим, хто призначив. `/bounty list` — меню.

<a id="lottery"></a>
### Лотерея і монетка

- **Лотерея** — `/lottery buy [к-сть]`, розіграш раз на 24 години, банк на кожній карті, частина — до скарбниці. Менше 2 гравців — банк переноситься.
- **Монетка** — у 1.3.3 переїхала в [казино](#casino): дошка ставок, виклики, а ще джекпот, краш, рулетка та інші ігри.

<a id="server-goals"></a>
### Цілі сервера

Гравці скидаються разом: `/goal` показує смуги прогресу, `/goal give fountain 500` — внесок. Коли ціль досягнуто, усі отримують повідомлення і запускаються ваші команди.

```text
/goal create fountain 100000 &bФонтан на спавні
/goal addcmd fountain broadcast Фонтан збудовано! Дякуємо!
/goal reset fountain | clearcmd fountain | delete fountain
```

---

<a id="shops-and-donations"></a>
## 10. Магазини і донат

<a id="donation-shop"></a>
### Донат-магазин

`/donateshop` — меню з `shop.yml`. Кожен товар: слот, іконка, назва, опис (`%price%`), ціна, валюта, команди консолі (`%player%`, `%uuid%`), право і `once` (одна покупка на гравця). Тексти мовою гравця: `{t:ключ}` — рядок із `lang/*.yml`, `{key:<шаблон>}` — назва ключа від цього кейса. Ключі від кейсів у магазині — предметом (`... 1 item`).

**Свій магазин на кожній карті (1.3.4).** У `shop.yml` розділ `shops:` зберігає магазин кожної карти: `shops.hub` — лише привілеї (VIP, VIP+, Premium, Deluxe, Legend, Ultra за рубіни, видаються одразу), `shops.default` — ключі та набори для всіх карт без свого розділу, у заголовку — назва карти; для своєї карти додайте `shops.virus:` тощо. Гроші списуються на карті магазину. `/donateshop virus`, кнопка `shop:virus` або `/ibholo create shop virus` відкривають магазин Вірусу звідусіль; товар, куплений із хабу для іншої карти, чекає, поки гравець туди зайде (`delivery: map`, привілеї — `delivery: now`). `donation-shop.disabled-maps: [hub]` — там `shops.default` не відкривається. Старий `shop.yml` (просто `items`) під час запуску перетворюється сам: ваші товари — у `shops.default`, додається магазин хабу, старий файл зберігається як `shop-old.yml`.

**Власні магазини, товари для привілеїв і знижки (1.3.5).** Крім магазинів карт, у `shops:` можна робити магазини з будь-якою назвою: `shops.vip:` з `map: anarchy` — другий магазин на Анархії (без `map:` — карта, де стоїть гравець). Відкривається `/donateshop vip`, кнопкою або NPC `shop:vip` (`/ibtrader set <id> action shop:vip`, з Citizens — `ibe open %player% shop:vip`) або голограмою `/ibholo create shop vip`. Tab підказує лише магазини, які гравець може відкрити.
- `permission` / `permission-name` у магазину — хто може його відкрити; іншим — «Цей магазин лише для VIP».
- `permission` / `permission-name` у товару — товар видно, в описі «🔒 Лише для Legend», купити не можна. `hide-locked: true` у магазину натомість ховає такі товари (за замовчуванням вимкнено).
- `owned-permission: "group.vip"` — хто вже має це право, бачить «✔ У вас уже є» і не заплатить двічі (у рангів хабу стоїть).
- `once: true` — після покупки в товару «✔ Куплено».
- `discounts: {"group.vip": 5, "group.legend": 15}` у магазину чи товару — діє найбільша знижка гравця, стара ціна закреслена. У хабі це знижка на наступний ранг.
У новому `shop.yml` є готові приклади: `vip` (лише для VIP, усередині товар лише для Legend), `legend` (речі на один раз), `mixed` (для всіх, упереміш товари для VIP, Premium, Legend, знижки за рангами). Приклади один раз самі дописуються й до наявного `shop.yml` (`vip` і `mixed` — на `anarchy`, `legend` — на `survival`; змініть `map:` на свої карти або приберіть); ваші магазини не змінюються, видалені приклади не повертаються. Магазину хабу так само один раз дописуються знижка на наступний ранг і «✔ У вас уже є», якщо в ньому стандартні ранги; ваші ціни не змінюються.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Магазин привілеїв: у кожного привілею свій товар</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Шаблони голограм shop-vip, shop-legend і shop-mixed</sub></p>

**Свій магазин за 4 кроки (1.3.6).**
1. У `shop.yml` скопіюйте будь-який магазин з назвою (наприклад `mixed`) усередині `shops:` і назвіть по-своєму, наприклад `prizes:`; задайте `map:`, `title: "&aПризи · %map%"` і свої товари.
2. `/ibe reload` — плагін сам зробить шаблон голограми `shop-prizes` у `holograms-templates.yml` (заголовок береться з магазину, клік відкриває його). Кольори, значок і рядки змінюйте там, як у будь-якого шаблону.
3. Поставте голограму: `/ibholo create shop-prizes`.
4. Або прикріпіть магазин до іншого: кнопка `/ibholo create button shop:prizes` (на ній буде «Призи»), NPC `/ibtrader set <id> action shop:prizes`, Citizens та інші плагіни NPC — команда з консолі `ibe open %player% shop:prizes`, або команда `/donateshop prizes`.
Шаблон робиться один раз: видаліть його — він не повернеться (список — `shop-templates-made` наприкінці `holograms-templates.yml`; приберіть назву звідти, щоб зробити знову).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Донат-магазин · кредити</sub></p>

<a id="website-top-up"></a>
### Поповнення з сайту

Ваш магазин (Tebex, EasyDonate, свій сайт) продає лише донат-валюту, а ранги й кіти купуються в грі в `/donateshop`. Вкажіть команду консолі:

```text
ibtopup {player} {amount} {payment_id}
```

- Запустити може лише консоль або RCON; `ibeconomy.topup` не видано нікому, навіть OP.
- Один id платежу **ніколи не видається двічі**.
- `bonus: {1000: 10, 5000: 20}` — +10% від 1000, +20% від 5000.
- Варіант: `eco give {name} 100 rubies order:{id}`.

<a id="subscriptions"></a>
### Регулярні платежі

Кожні `every-days` днів гравці з правом платять `amount` + `per-unit` × число з PlaceholderAPI — оренда привату за розміром, плата за VIP. Не вистачило грошей — команди `on-fail` (зняти ранг) і повтор. `/subscriptions` показує, що спишеться.

<details>
<summary><b>Приклад: оренда привату</b></summary>

```yaml
subscriptions:
  enabled: true
  list:
    claim-rent:
      name: "Оренда привату"
      permission: "griefprevention.createclaims"
      unit-placeholder: "%griefprevention_claims%"
      per-unit: 50
      every-days: 7
      on-fail: ["msg %player% Оренду привату не сплачено!"]
```
</details>

---

<a id="tops-and-screens"></a>
## 11. Топ, голограми та екрани

<a id="top"></a>
### Топ

`/baltop [валюта] [карта]` — меню з головами (або `text` у чат). Найкращі за тиждень і день — на [голограмах](#holograms).

> [!TIP]
> **Приховати адмінів з топу:** видайте `ibeconomy.top.exempt` — вони зникнуть із `/baltop`, плейсхолдерів і веб-панелі; гроші не чіпаються. `*` містить це право, тому власник із `*` ставить його у `false` явно, щоб лишитися в топі.

<p align="center">
<a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="380"></a>
<a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="380"></a><br>
<sub>/baltop · /baltop anarchy text</sub>
</p>

<a id="holograms"></a>
### Голограми

Вбудовані (TextDisplay, без плагіна голограм), скільки завгодно, на будь-яких картах. Станьте в потрібне місце і виберіть шаблон.

<a id="hologram-templates"></a>
**Шаблони** — `/ibholo templates` покаже всі:

| Шаблон | Що показує | Приклад |
|---|---|---|
| `top` · `week` · `day` | найбагатші · хто найбільше заробив за тиждень · за день | `/ibholo create top` |
| `tops` | гортає всі три кожні 8 секунд | `/ibholo create tops anarchy` |
| `mine` | скільки руди лишилося (смуга), таймер оновлення | `/ibholo create mine hub` |
| `goal` | ціль сервера: смуга, зібрано, лишилося | `/ibholo create goal fountain` |
| `lottery` | банк і таймер розіграшу; клік — купити квиток | `/ibholo create lottery` |
| `casino` | топ-3 переможців казино: без карти — усі карти, з картою — ця карта (`/ibholo create casino virus`); клік — меню казино | `/ibholo create casino` |
| `coinflip` · `jackpot` · `crash` · `roulette` | ігри казино: ставки, банк, множник, таймер обертання ([докладніше](#casino-holograms)) | `/ibholo create jackpot anarchy` |
| `shop` | донат-магазин; з картою — магазин цієї карти звідусіль (і з хабу), клік — відкрити | `/ibholo create shop virus` |
| `shop-vip` · `shop-legend` · `shop-mixed` | магазини-приклади з `shop.yml` у своїх кольорах: золотий VIP, фіолетовий Legend, синій магазин для всіх; клік — цей магазин (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | призи тижня і місяця, час до виплати | `/ibholo create toprewards` |
| `halloffame` | топ-3 минулого сезону | `/ibholo create halloffame anarchy` |
| `bounties` | 5 найдорожчих голів | `/ibholo create bounties` |
| `treasury` · `economy` | скарбниця · усі гроші, найбагатший, зароблено сьогодні | `/ibholo create economy` |
| `exchange` · `realty` | курси обміну · будинки в продажу | `/ibholo create realty` |
| `event` | відлік, потім «Почався!» | `/ibholo create event 2026-12-31 20:00 Новий рік` |
| `info` | свої рядки: правила, новини | `/ibholo create rules info Правила` |
| `balance` · `daily` · `welcome` | **особисті**: кожен бачить свої гроші, серію, нік | `/ibholo create balance` |
| `button` | кнопка, що відкриває меню | `/ibholo create button shop` |

Усі кнопки використовують цей один шаблон; текст береться з дії (`casino:jackpot` → «Джекпот», `shop:prizes` → назва магазину), значок підбирається сам (`icon: auto`). Змініть `button` у `holograms-templates.yml` — зміняться всі кнопки; для однієї кнопки в іншому стилі скопіюйте `button` під новою назвою (`button-gold`, `needs: action`) і ставте `/ibholo create button-gold casino:jackpot`.

Приклад — золота кнопка: додайте це в `templates:` у `holograms-templates.yml`, `/ibe reload`, потім `/ibholo create button-gold casino:jackpot` (або будь-яка інша дія).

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

**Свій текст на будь-якій голограмі (1.3.6).** Шаблон чіпати не треба:
- `/ibholo text <назва> title <текст>` — замінює перший рядок (працюють кольори `&6`, `&#FFD700` і `{anim:...}`), наприклад `/ibholo text button-12 title &6&lЛегендарний кейс &7· Анархія`; `/ibholo text <назва> title` без тексту — повернути рядок шаблону.
- `/ibholo text <назва> add <текст>` — рядок під заголовком; `set <n> <текст>`, `remove <n>`, `clear` — змінити або прибрати.
Кнопки кейса чи гри за карту самі дописують карту: `case:legendary:anarchy` → «Легендарний кейс · Анархія».

- Своє ім'я — першим словом: `/ibholo create spawn_top top dollars survival`. Топ може показувати будь-яку карту — навіть топ Анархії в хабі.
- Час івенту: `2026-12-31 20:00`, `20:00` (найближчий), `+2h30m`, `+1d`.
- Рядки інфо-дошки: `/ibholo text rules add &fНе гриферити`, далі `set 2 <текст>`, `remove 2`, `clear`, `title <текст>`. Працюють кольори і будь-які плейсхолдери.
- Змінити одну: `/ibholo set <ім'я> map|currency|size|template|arg|time <значення>`; ще `move <ім'я>`, `delete <ім'я>`, `list`, `refresh`. Зайняте ім'я не заважає: нова голограма отримує вільне (`top-3`), тому однакові голограми й кнопки можна ставити скільки завгодно, у будь-яких місцях і на будь-яких картах.

<a id="hologram-look"></a>
**Оформлення та анімації**

У кожного шаблону заголовок із градієнтом, розділювач, предмет, що крутиться згори, фон і розмір. Анімації: `shimmer` (по тексту біжить відблиск), `gradient`, `wave`, `rainbow`, `pulse`, `blink`, `type` (друкарська машинка), `scroll`; `tops` гортає сторінки, таймери цокають щосекунди, предмет крутиться (`spin`), гойдається (`bob`) або повертається (`swing`).

```text
/ibholo set mine-1 animation off            # ця голограма без анімацій
/ibholo set mine-1 scale 1.5                # більша
/ibholo set mine-1 background #B0000000     # або none / default
/ibholo set mine-1 icon DIAMOND             # або none;  motion spin|bob|swing|none
/ibholo set mine-1 width 320                # ширші рядки
/ibholo set mine-1 box-width 300          # фон завширшки 300 px закріплено: текст переноситься, фон не стрибає
/ibholo set mine-1 box-rows 6   ·   padding 12   ·   padding-top 1   ·   padding-bottom 1   # висота в рядках і внутрішні відступи
/ibholo set mine-1 icon-offset 0.3        # значок вище (-0.3 — нижче)
/ibholo set mine-1 scale default            # повернути як у шаблоні
```

Вимкнути всі анімації: `holograms.animations: false`. Тексти, кольори, значки і свої шаблони — у `holograms-templates.yml`: у кожному рядку можна використовувати `{anim:…}`, `{bar:…}`, `{if:…}` і `%плейсхолдери%`, у файлі все розписано.

<a id="personal-holograms"></a>
**Особисті голограми**

`balance`, `daily`, `welcome` і будь-який шаблон із `personal: true` показують кожному гравцеві його цифри: голограма одна, а кожен бачить свій баланс, свою серію і свій нік. Працює будь-який плейсхолдер гравця, зокрема плейсхолдери PlaceholderAPI з інших плагінів.

<a id="hologram-buttons"></a>
**Клікабельні голограми й кнопки**

Правий клік відкриває меню: голограма `top` — топ, `lottery` — купівлю квитка, `daily` — нагороду. Будь-якій голограмі: `/ibholo set <ім'я> click <дія>`; окрема кнопка: `/ibholo create button <дія>`. Топ відкриває топ тієї карти, яку показує (топ анархії на хабі відкриває топ анархії). Клік по обміну, цілі, лотереї, страховці й нагородах за голову ще надсилає в чат кнопки, що вставляють команду в рядок чату — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set `, — гравець дописує й тисне Enter.

Дії: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `account`, `insurance`, `referral`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<команда гравця>`, `console:<команда консолі з %player%>`. Ті самі дії відкривають меню з NPC інших плагінів: `ibe open %player% <дія>`.

> [!NOTE]
> Гравці Bedrock (Geyser) можуть не змогти клікнути по голограмі — поставте поруч [торговця](#traders) як запасний варіант.

<p align="center"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="620"></a><br><sub>Шаблони голограм: особистий баланс, економіка, подія, курси, ціль, зала слави, інфодошка, лотерея, шахта, нерухомість, топи, скарбниця, привітання</sub></p>

<p align="center"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="620"></a><br><sub>Кнопки: запросити друга, продати все, донат-магазин, страховка, переказ, блоки привату, нагороди за голову, історія, спільні рахунки, банк</sub></p>

<a id="join-greeting"></a>
### Привітання під час входу

Під час входу (з AuthMe — після `/login`) гравець бачить свою голову з блоків, а поруч: гроші на кожній карті, спільні валюти, банк, місце в топі, непогашений кредит, нагороду дня і кнопки **[Банк] [Нагорода] [Історія]**. `/ibe welcome [гравець]` — показати без перезаходу.

> [!NOTE]
> **Стоїть CMI?** Залиште одне привітання. Наше: `Motd: none` у `config.yml` CMI і `/cmi reload`. Привітання CMI: `join-message.enabled: false` і `%ibeco_balances%` у `welcomeMessage` CMI.

<p align="center"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="560"></a><br><sub>Привітання під час входу</sub></p>

<a id="public-top"></a>
### Публічний топ і сповіщення

- **Публічний топ** — `http://<ip-сервера>:8156/` для гравців: топ за весь час, тиждень і день, вкладки валют і карт, голови. Без входу, лише ніки й суми.
- **Сповіщення** — `+500$` над хотбаром і звук, коли надходять гроші.
- **NPC і кнопки** — `ibe open %player% bank|top|shop|daily` командою консолі з Citizens, FancyNpcs або DecentHolograms.

<a id="bedrock"></a>
### Меню для Bedrock

З Geyser + Floodgate гравці з телефонів і консолей бачать кожне меню — банк, `/pay`, топ, історію, магазини, `/realty`, привати, меню адміна — як форму з кнопками. Нічого налаштовувати не треба.

<a id="placeholders"></a>
### Плейсхолдери

Повний список — у [README](README.uk.md#placeholders). Правила для всіх:

- Будь-який грошовий плейсхолдер приймає `_formatted` або `_short`: `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<валюта>` — `dollars`, `rubies`; `<карта>` — `survival_group`, `survival` або світ; `<n>` — місце в топі.
- `%ibeco_balances%` — гроші на всіх картах одним рядком: `Виживання: $12,450 · Анархія: $3,200`.

<p align="center"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="420"></a><br><sub>Плейсхолдери на табло</sub></p>

---

<a id="protection-and-admin"></a>
## 12. Захист та інструменти адміна

<a id="alt-protection"></a>
### Захист від твінків і аномалій

- **Поріг за часом гри** — новачок може віддавати гроші лише після `pay.min-playtime-minutes` (60) гри. Твінки не зберуть стартові гроші на основний акаунт.
- **Один IP** — перекази, обміни, позики й реферали між акаунтами з одного IP повідомляються адмінам (`mode: notify`) або забороняються (`block`). Без перевірки: `ibeconomy.alts.bypass`.
- **Аномалії** — якщо гравець отримав більше ліміту за 10 хвилин, адміни отримують тривогу; `freeze: true` заморожує його до `/ibe unfreeze`.
- Усе пишеться в `admin-actions.log`.

<a id="undo-and-stats"></a>
### Скасування і статистика

- `/eco history <гравець>` показує `#id` у кожного рядка — клік або `/eco undo <id>` скасовує операцію (переказ повертається відправнику).
- `/eco stats 7` — скільки грошей створено й прибрано за типами; у веб-панелі графіки за день, тиждень, місяць і пів року.
- `/ibe menu` — меню адміна: гравці, баланси, історія, видати й забрати в один клік.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — клік скасовує · /ibe menu</sub>
</p>

<a id="backups"></a>
### Резервні копії

Баланси зберігаються в `backups/*.csv` кожні 24 години (зберігаються останні 7) і перед кожним вайпом карти.

| Команда | Що робить |
|---|---|
| `/ibe backup` | зробити копію зараз |
| `/ibe backups` | список копій |
| `/ibe restore <файл>` | відновити — спершу зберігається поточне; підтвердити `/ibe confirm` |

У копії лише баланси. Решта (привати, шахти, історія) — у `data.db`: щоб відкотити все, зупиніть сервер і замініть `data.db`.

<a id="update-check"></a>
### Перевірка оновлень

Через 10 секунд після запуску і потім щогодини плагін шукає нову версію (Spigot, потім GitHub). Адміни під час входу отримують повідомлення з кнопкою **[Завантажити]**. `/ibe update` — перевірити зараз. Нічого не встановлюється саме.

---

<a id="discord-and-web"></a>
## 13. Discord і веб-панель

**Вебхук Discord** — великі перекази, дії адмінів, покупки, нагороди за голову і переможці лотереї йдуть у канал. Налаштування каналу → Інтеграції → Вебхуки → скопіювати URL → `discord.webhook-url`. Бот не потрібен.

**Бот Discord** (потрібен DiscordSRV) — `!balance`, `!balance <гравець>`, `!top`, `!top <валюта> <карта>`. Використовуйте окремий канал.

**Веб-панель** — `web-panel.enabled: true`, перезапуск, токен у `web-token.txt`, відкрийте `http://<сервер>:8765/`. Лише перегляд: підсумки, топ, пошук гравця, історія, графіки. Для доступу з інтернету — HTTPS попереду або `bind: 127.0.0.1` з SSH-тунелем.

<p align="center"><a href="images/gallery/discord.png?v=1.1.3"><img src="images/gallery/discord.png?v=1.1.3" width="620"></a><br><sub>Вебхук Discord · !balance і !top через DiscordSRV</sub></p>

---

<a id="languages-and-api"></a>
## 14. Мови, команди, API

- **Мови:** `language: en | ru | uk | de | es | fr | pl | pt | tr | zh`. З `use-player-language: true` кожен гравець бачить мову свого клієнта. Усі тексти — у `lang/*.yml`.
- **Свої команди:** будь-яку команду можна перейменувати, вимкнути або додати синоніми — розділ `commands` або `command` / `aliases` у розділі функції. → [Назви команд](CONFIG.uk.md#command-names)
- **Для розробників:**

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

Події: `IBTransactionEvent` (скасовувана) і `IBBalanceChangeEvent`.


<a id="template-texts"></a>
### Тексти шаблонів і ключі `{t:…}`

Шаблони голограм, торговців і кейсів показують тексти через ключі на кшталт `{t:ht-top-title}`. Ключ — це рядок із `lang/<мова>.yml` мовою сервера (`language`; в особистих голограмах — мовою гравця), тож після зміни мови все перекладається одразу. У файлах шаблонів біля кожного ключа є підказка з його текстом: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Ключі | Де |
|---|---|
| `ht-*` | голограми (`holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | імена торговців, підписи й рядок «натисни» (`traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | назви кейсів, рідкості, магічні тотеми (`cases-templates.yml`) |

- **Змінити всюди:** знайдіть ключ у `plugins/IBEconomy/lang/<мова>.yml`, виправте текст, `/ibe reload`. Зміняться всі голограми, торговці й кейси з цим ключем.
- **Змінити лише в одному місці:** впишіть у шаблон свій текст замість ключа, наприклад `name: "&e&lШахтар Джо"`. Свій текст однаковий будь-якою мовою.
- Оновлення не перезаписують ваші тексти: плагін лише дописує нові ключі, яких немає.

---

<a id="traders"></a>
## 15. Торговці (NPC)

Свої торговці, без Citizens та інших плагінів: моб — житель будь-якої професії та біому, мандрівний торговець, піглін... — стоїть на місці, повертається до гравців, невразливий, над головою анімоване ім'я. Клік відкриває його вікно. Гравці Bedrock клікають як зазвичай.

Торговці з'являються навіть там, де мобів забороняє WorldGuard чи інший захист (`mob-spawning deny` на хабі). Їх не можна зсунути, штовхнути чи вдарити; якщо щось змістить торговця, він повернеться на місце.

```text
/ibtrader create miner ore-buyer       # скупник руди, уже з товарами
/ibtrader set miner name &b&lШахтар Петро  # своє ім'я
/ibtrader create shop1 VILLAGER        # порожній торговець без товарів — далі additem / addcommand / addtrade / set
```

Заготовки (`/ibtrader presets`):

| Заготовка | Що робить | Режим |
|---|---|---|
| `ore-buyer` · `farmer` · `fisher` · `hunter` | скуповує руду, урожай, рибу, лут із мобів (з денними лімітами) | shop |
| `lumberjack` · `blacksmith` | купує і продає дерево · продає інструменти та броню | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | відкриває банк, обмін, `/realty`, блоки приватів, лотерею | action |
| `croupier` | відкриває меню [казино](#casino) (або одну гру: `action casino:<гра>`) | action |
| `coin-merchant` | речі за [монети](#banknotes) у вікні жителя | merchant |

<a id="trader-shop"></a>
### Магазин — купує і продає за гроші

Візьміть предмет у руку: `/ibtrader additem <id> <ціна покупки> <ціна скупки> [штук] [запас]` (`0` — не продає / не скуповує; предмет зберігається повністю, з назвою і чарами). `/ibtrader addcommand <id> <ціна> <команда>` продає команду — ранг, кит; значок — предмет у руці.

- Лівий клік — купити лот, Shift — одразу 8; правий — продати, Shift — усе. Кнопка внизу перемикає покупку / продаж (зручно на Bedrock).
- Скупник (`ore-buyer`, `hunter`...) лише купує: гравець продає свою руду чи лут правим кліком; на лівий клік по такому товару торговець підкаже.
- Гроші — тієї карти, де стоїть торговець. Гроші за покупки йдуть до скарбниці (`buy-to-treasury`); скупка — нові гроші або зі скарбниці (`sell-from-treasury`).
- У товару в `traders.yml`: `stock` і `restock-minutes`, `daily-limit` на гравця, `permission`, плаваюча ціна скупки (`price-drop-percent` на кожні `price-drop-step` проданих, не нижче `price-min-percent`, відновлюється щогодини).

<a id="trader-merchant"></a>
### Вікно жителя — річ за річ

Візьміть у руку те, що отримає гравець: `/ibtrader addtrade <id> <ціна> [ціна2] [ліміт]`. Ціна — `DIAMOND:2`, `EMERALD:5` або монети IB Economy `coin:10x5` — 5 монет по 10 карти торговця.

<a id="trader-clerks"></a>
### Службовці — відкривають меню

`/ibtrader set <id> action bank` — клік відкриває банк (будь-яка [дія](#hologram-buttons)): банкір, міняйло, рієлтор, продавець лотереї.


```text
/ibtrader create casedonate villager                # NPC, що відкриває донатний кейс
/ibtrader set casedonate action case:donate
```

### Вигляд і керування

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7Рядок під ім'ям
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [гравець]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

Голограма або кнопка може відкрити торговця: `/ibholo set <ім'я> click trader:<id>`. Поставлені торговці зберігаються в `traders.yml`, заготовки — у `traders-templates.yml`, запас — у `traders-state.yml`. → [Налаштування](CONFIG.uk.md#traders) · [Тексти шаблонів](#template-texts)

<p align="center"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="620"></a><br><sub>Торговці з шаблонів: крамниці, службовці, торговець за монети — імена мовою гравця</sub></p>

---

<a id="cases"></a>
## 16. Кейси й тотеми

Власні кейси, без CrateReloaded та інших плагінів. Подивіться на будь-який блок — скриню, скриню Енду, шалкер, бочку — і зробіть його кейсом. Над ним з'являться назва й ціна, довкола — частинки. ПКМ відкриває меню з **усіма призами та шансами** і кнопками «відкрити ключем», «відкрити за гроші», «відкрити безкоштовно».

```text
/ibcase create spawn1 donate          # блок, на який дивитеся, стає донатним кейсом
/ibcase create spawn2 common          # шаблони: daily, common, rare, donate, legendary (/ibcase templates)
/ibcase givekey Steve donate 3        # 3 віртуальні ключі; у кінці item — ключі предметом
/ibcase delete spawn1   ·   list   ·   additem <шаблон> <рідкість> <вага>   ·   givetotem <гравець> <тотем> [днів]
```

| Шаблон | Як відкрити | Що всередині |
|---|---|---|
| `daily` | безкоштовно раз на день | їжа, гроші, руда, іноді ключ |
| `common` · `rare` | ключем або за ігрові гроші | руда, гроші, тотем безсмертя, Vip на 1–3 дні, донатний ключ |
| `donate` | ключем або за рубіни | Vip, Vip+, Premium, Deluxe на 3–7 днів, магічні тотеми, рубіни назад |
| `legendary` | ключем або за рубіни | Premium, Deluxe, Legend, Ultra; Legend назавжди з малим шансом |

<p align="center"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="820"></a><br><sub>П'ять вбудованих кейсів: напис зверху, частинки довкола — у кожного свої</sub></p>

**За яку карту.** Ціна кейса й грошові призи йдуть на карту, де стоїть кейс. Кейс у хабі може платити на іншу карту: `/ibcase create spawn1 donate virus` — відкривають у хабі, а ціна списується й гроші приходять на «Вірус». `cases.disabled-maps: [hub]` — кейси за ці карти не працюють: старий кейс у хабі без карти пише про це гравцям, а адмін бачить, як поставити його заново (`/ibcase delete spawn1`, потім `/ibcase create spawn1 donate virus`). `/ibcase list` показує карту кожного кейса. Кнопка або NPC теж відкривають кейс за карту: `/ibholo create donatebtn button case:donate:virus`, `/ibtrader set <id> action case:donate:virus` (карти підказує Tab). Предмети, тотеми, досвід і команди з такого кейса чекають, поки гравець зайде на цю карту (інвентарі карт різні); гроші надходять туди одразу.

<a id="case-animations"></a>
### Анімації

У `config.yml` — анімація **за замовчуванням** для всіх кейсів: `cases.animation` на блоці, `cases.menu-animation` без блоку (голограма, NPC, `/ibe open`). Кожен кейс може мати **свою** `animation:` у `cases-templates.yml` — тоді береться вона, решта кейсів лишається за замовчуванням. Вбудовані кейси: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Без блоку `roulette`, `wheel`, `blind` і `quad` працюють і там, а `circle`, `spin` і `beam` замінюються на `menu-animation`. Епічні та легендарні призи — з феєрверком і оголошенням у чат і Discord.

| Анімація | Що бачать гравці |
|---|---|
| `circle` (за замовчуванням) | призи кружляють над блоком і по одному зникають, той, що випав, піднімається в центр |
| `spin` | предмет над блоком швидко змінюється, сповільнюється й зупиняється на призі |
| `beam` | з кейса піднімається стовп світла, приз вилітає вгору зі спалахом |
| `quad` | навколо гравця з'являються 4 скрині й відкриваються по черзі, в останній — приз |
| `roulette` | рулетка в меню, як у CS:GO (за замовчуванням для `menu-animation`) |
| `wheel` | призи стоять колом у меню, підсвітка біжить по колу й зупиняється на призі |
| `blind` | 7 закритих карт — гравець сам обирає одну (за 20 секунд відкриється сама) |

Під час анімації на блоці кришка скрині, скрині Енду, шалкера чи бочки відчиняється й знову зачиняється.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Меню кейсів, колесо, вибір карти, відкриття на блоці, ключі-предмети в магазині та /ibcase keys</sub></p>

<a id="case-look"></a>
### Вигляд кейса

Усі налаштування нижче є в розділі `cases` у `config.yml` (за замовчуванням для всіх кейсів) і задаються для одного кейса в `cases-templates.yml`. Рядок у кейса важливіший; немає рядка — береться з `config.yml`. Більше ці файли один одного не перебивають.

| Налаштування | Значення |
|---|---|
| `effect` | частинки довкола кейса: `helix` (спіраль) · `ring` (кільце) · `vortex` (вихор) · `beacon` (стовп) · `sparkle` (іскри) · `flame` (вогники) · `none`. За замовчуванням `ring`; вбудовані: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | колір частинок `"#RRGGBB"`; порожньо — власний колір ефекту |
| `above` | що висить над кейсом: `none` (лише напис, за замовчуванням) · `key` (ключ кейса) · `preview` (призи по черзі) |
| `hologram` | напис над кейсом: `true` (за замовчуванням) / `false` |
| `animation` | анімація відкриття, див. таблицю вище |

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
### Кейс як кнопка-голограма або NPC

Кейсу не обов'язковий блок: його меню відкривають кнопка-голограма, торговець або NPC іншого плагіна. Окремий кейс за долари й окремий за рубіни — це просто два шаблони:

```text
/ibholo create case-dollars button case:common      # кнопка кейса за долари
/ibholo create case-donate button case:donate       # кнопка донатного кейса
/ibtrader create casedollars villager               # NPC, що відкриває кейс за долари
/ibtrader set casedollars action case:common
/ibtrader create casedonate villager                # NPC, що відкриває донатний кейс
/ibtrader set casedonate action case:donate
/ibe open <гравець> case:donate                     # для NPC інших плагінів (Citizens, ZNPCs…)
```

Кнопка й NPC показують назву свого кейса («Звичайний кейс», «Донатний кейс») мовою сервера; свою назву — `/ibholo set <ім'я> title …` або `/ibtrader set <id> name …`. Ігрові гроші беруться з карти, де стоїть гравець.

<a id="case-editing"></a>
### Як редагувати кейси

- Увесь вміст кейсів — у `cases-templates.yml`, розділ `cases`: `price` і `currency` (`dollars` або `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` і список `rewards`. Після правки — `/ibe reload`.
- Новий кейс — скопіюйте шаблон під новим ім'ям (`vip-case:`), змініть і поставте: `/ibcase create spawn3 vip-case`.
- Додати предмет із руки з назвою й чарами: `/ibcase additem <шаблон> <рідкість> <вага>`; що більша вага, то частіше випадає — гравці бачать відсотки в меню.
- Поставлені кейси — у `cases.yml` (світ, блок, шаблон); `/ibcase delete <id>` прибирає кейс, блок лишається звичайним.

<a id="case-own"></a>
### Свій кейс

1. Скопіюйте будь-який шаблон у `cases-templates.yml` (розділ `cases`) під новим id, наприклад `vip-case:`. Id — це те, що ви пишете в командах і плейсхолдерах; `name` — те, що бачать гравці.
2. Задайте `name`, `icon`, як він відкривається (`key`, `price` + `currency`, `free-every-hours`) і, за бажання, свої `animation`, `effect`, `above`. Потім `/ibe reload`.
3. Подивіться на **будь-який блок** у межах 6 блоків — скриню, шалкер, бочку, маяк, блок-статую — і введіть `/ibcase create vipspawn vip-case`.
4. Візьміть у руку **будь-який предмет** — зачарований, перейменований, з описом, прокачаний — і введіть `/ibcase additem vip-case epic 5`. Предмет зберігається повністю; повторіть для кожного призу. Гроші, привілеї, ключі, тотеми й команди дописуються в `rewards` вручну.
5. Ключі: `/ibcase givekey <гравець> vip-case 1 item`, у магазині — `ibcase givekey %player% vip-case 1 item`. У плейсхолдерах той самий id: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Або зберіть кейс повністю в грі, не відкриваючи файл — усе одразу зберігається в `cases-templates.yml`, перезавантаження не потрібне:

```text
/ibcase template create vip-case                                                               # порожній кейс
/ibcase template create vip-case donate                                                        # копія донатного
/ibcase template set vip-case name &d&lVIP case                                                # що бачать гравці
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # значок, ціна, ключ, анімація, частинки...
/ibcase template set vip-case animation default                                                # повернути значення з config.yml
/ibcase template info vip-case                                                                 # налаштування й призи з номерами
/ibcase template removeitem vip-case 3                                                         # прибрати приз №3 (адміни бачать номери й у меню кейса)
/ibcase template delete vip-case                                                               # видалити (якщо він не стоїть на жодному блоці)
```

```yaml
cases:
  vip-case:                      # id: літери, цифри, - і _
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

Імена `items` і `total` зайняті плейсхолдерами: команда їх не прийме, а кейс із таким ім'ям, вписаний у файл вручну, під час запуску перейменується на `items1` / `total1` (поставлені кейси переїдуть разом із ним). Один кейс можна поставити на кілька блоків: `/ibcase create vipspawn2 vip-case`. Порожній кейс не відкрити, доки в ньому немає призів.

<a id="case-prize-types"></a>
### Що можна покласти в кейс

У будь-який кейс — за долари чи за рубіни — можна покласти будь-що з цього. Один рядок у `rewards` — один приз; `weight` — його шанс, `rarity` — колір і оголошення:

```yaml
rewards:
  - {rarity: common, weight: 30, item: "DIAMOND:3"}                # предмет (або з руки: /ibcase additem)
  - {rarity: common, weight: 25, money: 1000, currency: dollars}   # гроші будь-якої валюти
  - {rarity: rare, weight: 10, rank: vip, time: 7d}                # привілей на 7 днів (без time — назавжди)
  - {rarity: epic, weight: 5, key: donate, amount: 1}              # ключ від іншого кейса
  - {rarity: epic, weight: 5, totem: luck, days: 3}                # магічний тотем на 3 дні
  - {rarity: rare, weight: 8, xp: 15}                              # рівні досвіду
  - {rarity: legendary, weight: 1, name: "&bFly 3d", icon: FEATHER, commands: ["lp user %player% permission settemp essentials.fly true 3d"]}
    # будь-які команди консолі зі своєю назвою й значком
  - {rarity: epic, weight: 3, rank: vip, time: 3d, money: 1000, currency: dollars}
    # кілька речей в одному призі
```

Свої магічні тотеми — у розділі `totems` (`effects`, `sell-bonus`, `keep-inventory`, `days`), свої привілеї — у `ranks` (`weight`, `give`, `give-forever`).

<a id="case-keys"></a>
### Ключі

- **Віртуальні** ключі зберігаються в базі: їх не загубити й не вкрасти. **Ключі-предмети** можна передати, продати, покласти в скриню; їх не можна поставити чи підробити.
- `/ibcase keys` — ваші ключі, `/ibcase history` — останні призи. ПКМ по кейсу з його ключем у руці відкриває одразу.
- **Донат-магазин продає ключі-предмети** від усіх кейсів із ключем: `ibcase givekey %player% <шаблон> 1 item` у `shop.yml`. Назви ключа й тексти магазину — мовою гравця (`{key:donate}`, `{t:shop-price}`). Без `item` команда дає віртуальний ключ — зручно для адмінів, нагород за топ, промокодів і поповнення на сайті.
- Ключ, що випав із кейса, — **віртуальний**: чат так і пише «віртуальний ключ» і підказує, де він (`/ibcase keys`, меню кейса).
- Кнопка, голограма або NPC відкривають меню кейса: `/ibholo set <ім'я> click case:donate`, `/ibe open <гравець> case:donate`.

<a id="case-prizes"></a>
### Призи, привілеї та чесність

- Приз — предмет (зберігається з руки з назвою й чарами), гроші будь-якої валюти, привілей на час (`{rank: vip, time: 7d}`), ключ від іншого кейса, магічний тотем, рівні досвіду або будь-які команди.
- Привілеї — групи LuckPerms у `cases-templates.yml` (`ranks`): Vip, Vip+, Premium, Deluxe, Legend, Ultra з вагами 30–55. Перейменуйте їх і додайте свої; на час видається через `parent addtemp ... accumulate`, тож строк наявного привілею продовжується.
- Якщо випав привілей **нижчий** за наявний у гравця, приз перекручується (`lower-rank: reroll`, за замовчуванням). З `lower-rank: compensate` гравцеві повертається витрачене — ключ або гроші, — і він може відкрити ще раз.
- З 1.3.6 так само з привілеєм, який у гравця **вже є**: повторно він не випадає. У меню кейса в такого привілею написано «✔ У вас уже є» (або «✔ У вас привілей вищий») і «Замість нього випаде інший приз» (з `compensate` — «повернемо ключ або гроші»).
- Гарантія (`pity`): після N відкриттів поспіль без епічного призу наступний — епічний або кращий. `daily-limit` — відкриттів на день, `free-every-hours` — безкоштовне відкриття.
- Приз записується до анімації: якщо гравець вийшов або сервер зупинився, він отримає приз під час наступного входу.

<a id="totems"></a>
### Тотеми

Звичайний **тотем безсмертя** — простий приз. **Магічні тотеми** працюють, поки лежать у другій руці, і зникають, коли скінчиться строк (`totems` у `cases-templates.yml`):

| Тотем | Дія |
|---|---|
| `luck` | Удача й **+20% грошей** за `/sell` |
| `miner` | Квапливість II |
| `night` | Нічне бачення |
| `speed` | Швидкість II і стрибучість |
| `keeper` | досить тримати в інвентарі: після смерті речі й досвід лишаються, тотем ламається |

Тотеми не можна кинути чи поставити. Видати вручну: `/ibcase givetotem <гравець> luck 3`.

Поставлені кейси зберігаються в `cases.yml`, що всередині й ціни — у `cases-templates.yml`. → [Налаштування](CONFIG.uk.md#cases) · [Тексти шаблонів](#template-texts)

---

<a id="casino"></a>
## 17. Казино

Дев'ять ігор в одному меню: `/casino` відкриває вікно з гарним значком кожної гри — клік відкриває гру. Казино **вимкнене за замовчуванням** (`casino.enabled: false`): це азартні ігри, вмикайте лише там, де це дозволяють ваші правила. Кожну гру можна вимкнути окремо, у кожної своя команда, псевдоніми, валюта, межі ставок і кнопки швидких ставок.

<a id="casino-games"></a>
### Ігри

| Гра | Команда | Проти кого | Як грати |
|---|---|---|---|
| **Монетка** | `/coinflip` (`/cf`) | гравців | Дошка відкритих ставок: `/cf 1000 heads` виставляє ставку, будь-хто може прийняти її в `/cf`. Прямий виклик: `/cf <гравець> <сума>`, другий отримує кнопки **[Прийняти] [Відмовити]**. 50/50, монета крутиться в меню. |
| **Джекпот** | `/jackpot` (`/jp`) | гравців | Усі кладуть гроші в спільний банк своєї карти. Коли входить другий гравець, запускається таймер (`duration-seconds`, 60). Шанс = частка в банку: 750 з 1000 — 75%. Переможця обирає колесо з голів. |
| **Камінь, ножиці, папір** | `/rps <гравець> <сума>` | гравців | Виклик → прийняття → обидва обирають у меню (`pick-seconds`, не встиг — випадковий вибір). Нічия повертає обидві ставки. |
| **Краш** | `/crash` | сервера | Ставки `betting-seconds` (10), потім множник росте ×1.00, ×1.20, ×2.50… Заберіть кнопкою або `/crash cashout`, поки не обвалилося. `/crash 1000 2` — автоматично забере на ×2. |
| **Рулетка** | `/roulette` | сервера | Обертання кожні `round-seconds` (30). 15 комірок: 7 червоних ×2, 7 чорних ×2, 1 зелена ×14. Ставка в меню або `/roulette red 500`. |
| **Міни** | `/mines` | сервера | Поле 5×5, від 1 до 24 мін (`/mines 500 5`). Кожна безпечна клітинка підвищує множник, забрати можна будь-коли. Міна — ставка згорає. Закрили меню — виграш забирається. |
| **Вежа** | `/tower` | сервера | 5 поверхів, на кожному одна плитка — пастка. Легкий — 4 плитки, середній — 3, складний — 2 (вершина ×32 до вирахування переваги). Забрати можна після будь-якого поверху. |
| **Слоти** | клік по автомату | сервера | Три барабани, платять три однакових або пара (таблиця виплат — у меню). Автомати стоять на блоках: подивіться на блок, `/slots create <id>`. |
| **Блекджек** | `/blackjack` (`/bj`) | сервера | Ще, досить, подвоїти. Дилер добирає до 17. Перемога платить ×2, блекджек — 3:2, нічия повертає ставку. |

Будь-яка команда без аргументів відкриває меню гри з кнопками швидких ставок (`quick-bets`) і кнопкою «Своя сума…» — сума вводиться в чат.

<a id="casino-limits"></a>
### Ліміти, податок і чесність

- **За яку карту.** Ставки й виграші йдуть на карту, де стоїть гравець. Голограма, кнопка, NPC або автомат з картою грають за цю карту навіть у хабі: `/ibholo create casino virus`, `/ibholo create jackpot virus`, дія кнопки чи NPC `casino:crash:virus`, `/slots create lucky1 virus`, `/casino crash virus`. Карту видно в меню казино. `casino.disabled-maps: [hub]` закриває казино для перелічених карт.
- **Ігор на день.** У кожної гри проти сервера `daily-plays: 10` — 10 раундів на день на гравця. `0` — без ліміту. В ігор між гравцями за замовчуванням `0`. Право `ibeconomy.casino.unlimited` знімає ліміт з гравця чи групи.
- **Денний ліміт програшу.** `casino.daily-loss-limit` — скільки один гравець може програти за день в усіх іграх разом. `0` (за замовчуванням) — вимкнено.
- **Податок.** В іграх між гравцями переможець отримує банк мінус `fee-percent` (5%); податок іде до [скарбниці](#treasury) (`treasury.collect.coinflip` для монетки, `treasury.collect.casino` для джекпоту й КНП).
- **Перевага сервера.** `house-edge` (10%) у краші, мінах і вежі; рулетка платить за `payout-red|black|green`; таблиця слотів повертає ≈ 94,8% на довгій дистанції (число видно в меню слотів). Символи й виплати змінюються в `casino.slots.symbols`.
- **Валюти.** За замовчуванням лише основна. Рубіни й інші дод. валюти працюють лише з `casino.allow-extra-currencies: true` і валютою, вказаною в `currency` гри.
- **Твінки.** `block-alts: true` — не можна грати проти свого другого акаунта (той самий IP).
- **Великі виграші.** Виграш більше `broadcast-win` (10 000) оголошується в чат.
- **Надійність.** Ставка списується до раунду, виграш виплачується одразу. Якщо сервер зупинився посеред раунду, ставка повернеться при наступному вході. Гроші казино пишуться в історію як `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND` (гравці) і `HOUSE_BET`, `HOUSE_WIN` (сервер).

<a id="casino-slots"></a>
### Ігрові автомати

1. Поставте будь-який блок, де має стояти автомат: роздавач, нотний блок, розписний горщик.
2. Подивіться на нього й введіть `/slots create lucky1`. Гравці клікають по ньому правою кнопкою й грають.
3. `/slots list` — усі автомати, `/slots delete lucky1` — прибрати. Поки автомат існує, блок не можна зламати. Автомати зберігаються в `casino-slots.yml`.

`play-by-command: true` — гравці можуть відкрити слоти командою `/slots` будь-де.

<a id="casino-holograms"></a>
### Голограми, кнопки й NPC

| Шаблон | Показує | Приклад |
|---|---|---|
| `casino` | топ-3 переможців казино: без карти — усі карти, з картою — ця карта (`/ibholo create casino virus`); клік — меню казино | `/ibholo create casino` |
| `coinflip` | відкриті ставки й найбільша; клік — дошка | `/ibholo create coinflip` |
| `jackpot` | банк, гравці й таймер карти, останній переможець; клік — увійти | `/ibholo create jackpot anarchy` |
| `crash` | множник просто зараз і останні результати; клік — грати | `/ibholo create crash survival` |
| `roulette` | час до обертання й останні кольори; клік — ставка | `/ibholo create roulette survival` |

- **Кнопка будь-якої гри:** `/ibholo create crashbtn button casino:crash` — заголовок стане назвою гри мовою гравця. `casino` без гри — усе меню.
- **NPC-круп'є:** `/ibtrader create dealer croupier` — заготовка `croupier` відкриває меню казино. Для однієї гри: `/ibtrader set dealer action casino:blackjack` — круп'є отримає назву гри мовою гравця (якщо ви не дали йому своє ім'я).
- **Інші плагіни** (Citizens, FancyNpcs, меню): `/ibe open %player% casino:roulette`.

<a id="casino-commands"></a>
### Команди, права, плейсхолдери

| Команда | Що робить |
|---|---|
| `/casino` · `/casino <гра>` | Меню казино · відкрити гру |
| `/casino stats [гравець]` | Зіграно, виграно, програно, поставлено, прибуток за кожною грою |
| `/coinflip [<сума> [heads\|tails]] \| <гравець> <сума> [сторона] \| accept\|deny <гравець> \| cancel \| toggle \| stats` | Монетка; `cancel` — забрати свої ставки, `toggle` — не приймати виклики |
| `/jackpot [сума]` · `/rps <гравець> <сума>` · `accept\|deny <гравець>` | Джекпот, камінь-ножиці-папір |
| `/crash [сума [авто]] \| cashout` · `/roulette [<red\|black\|green> <сума>]` | Краш, рулетка |
| `/mines [сума [міни]]` · `/tower [сума [easy\|medium\|hard]]` · `/blackjack [сума]` | Міни, вежа, блекджек |
| `/slots create <id> [карта]` · `delete <id>` · `list` | Ігрові автомати (адмін) |

Права: `ibeconomy.casino` — меню; `ibeconomy.casino.<гра>` — одна гра (за замовчуванням усі `true`; для монетки працює й старе `ibeconomy.coinflip`); `ibeconomy.casino.admin` (op) — `/slots create|delete`; `ibeconomy.casino.unlimited` (ніхто) — без денного ліміту ігор.

Плейсхолдери (`<гра>`: `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`):

| Плейсхолдер | Значення |
|---|---|
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` | Усі ігри: раунди, перемоги, поразки, % перемог |
| `%ibeco_casino_wagered%` · `%ibeco_casino_profit%` | Усі ігри: поставлено грошей, прибуток (може бути від'ємним) |
| `%ibeco_casino_<гра>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Те саме для однієї гри |
| `%ibeco_casino_<гра>_plays_left%` | Скільки ігор лишилося сьогодні (`∞` — без ліміту) |
| `%ibeco_casino_loss_left%` | Скільки ще можна програти сьогодні (`∞` — без ліміту) |
| `%ibeco_casino_top_<гра\|all>_<n>_name%` · `_value` | Топ за прибутком, місце `n` |
| `%ibeco_casino_top_map_<карта\|all>_<n>_name%` · `_value` | Топ однієї карти за прибутком (усі ігри разом); `all` — усі карти |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Відкриті ставки на дошці, найбільша |
| `%ibeco_jackpot_pot[_<карта>]%` · `_players` · `_left` · `_chance` | Джекпот карти (або вашої карти): банк, гравці, секунди, ваш шанс % |
| `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Останній переможець і банк |
| `%ibeco_crash_multiplier[_<карта>]%` · `_state` · `_players` · `_left` | Краш: множник, стан, гравці, секунди до старту |
| `%ibeco_crash_history%` · `%ibeco_crash_last%` | Краш: останні результати, остання точка обвалу |
| `%ibeco_roulette_left[_<карта>]%` · `_players` | Рулетка: секунди до обертання, гравці |
| `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Рулетка: останні числа, останнє число й колір |

Грошові плейсхолдери приймають `_formatted` і `_short`. → [Налаштування](CONFIG.uk.md#casino)

> [!NOTE]
> **Перехід з 1.3.2.** Старий розділ `coinflip:` під час першого запуску переноситься в `casino.coinflip` (команда, валюта, межі, податок, псевдоніми). Якщо монетка була ввімкнена, казино вмикається лише з монеткою; інші ігри ввімкніть самі.

---

<p align="center"><a href="#contents">↑ До змісту</a> · <a href="CONFIG.uk.md">Довідник з налаштувань</a> · <a href="README.uk.md">README</a></p>
