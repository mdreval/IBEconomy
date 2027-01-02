# IB Economy — przewodnik po konfiguracji

[English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · **Polski** · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

Każde ustawienie pluginu, sekcja po sekcji, prostymi słowami. Powrót do [README](README.pl.md).

## Spis treści

- [Zanim zaczniesz](#before-you-start)
- [Pliki pluginu](#files-of-the-plugin)
- [Podstawy: język, kto trzyma pieniądze, mapy, przechowywanie](#basics)
- [Przelewy, top, nagrody](#transfers-top-rewards)
- [Banknoty, bank, wymiana](#banknotes-bank-exchange)
- [Discord, kopie zapasowe, menu admina, wspólne konta, ochrona, panel WWW](#service)
- [Skarbiec i podatki](#treasury-and-taxes)
- [Pożyczki, lokaty, cofanie, statystyki](#loans-deposits-undo-stats)
- [Utrata przy śmierci, nagrody za głowę, nagroda dzienna, loteria, rzut monetą](#pvp-and-games)
- [Sprzedaż, sklep z dotacjami, subskrypcje, monety, klany](#selling-and-shops)
- [Bot Discord, powiadomienia, limity, dotacje, menu płatności, wymiana](#bot-notifications-trade)
- [Tabliczki, hologramy, publiczny top, powitanie, aktualizacje](#signs-holograms-greeting)
- [Nazwy komend](#command-names)
- [Sezony, pieniądze między mapami, sklep z regionami](#seasons-maps-realty)
- [Zarobki i kopalnie](#earnings-and-mines)
- [Podatek dochodowy, cele, polecenia, ubezpieczenie, pożyczki między graczami, ochrona przed multikontami, kody promo, Bedrock](#more-features)
- [Nagrody za top](#top-rewards)
- [Działki z bloków](#block-privates)
- [Handlarze (NPC)](#traders)
- [Skrzynie](#cases)
- [Kasyno](#casino)
- [Aukcja i poczta](#auction)
- [Zadania](#quests)
- [Przepustka sezonowa](#season-pass)
- [Wydarzenia ekonomiczne](#economy-events)
- [Menu główne](#main-menu)
- [Nowe w 1.5.0: zlecenia, giełda, sklepy, skrzynia sprzedająca, płatne komendy, głosy](#v150)
- [Nowości 1.5.4: ustawienia w osobnych plikach](#v154)
- [Promocje sklepu i ceny /sell](#promotions)
- [Pliki walut](#currency-files)
- [shops/prices.yml i shops/shop.yml](#prices-and-shop)

<a id="before-you-start"></a>
## Zanim zaczniesz

- Ustawienia ogólne i przełączniki wszystkich funkcji są w `plugins/IBEconomy/config.yml`. Ustawienia dużych funkcji mają własne pliki: [lista](#config-files). Otwieraj je dowolnym edytorem tekstu (Notepad++, VS Code) i zapisuj w UTF-8.
- Po edycji wpisz `/ibe reload` (albo zrestartuj serwer). Ustawienia sieci i nazwy komend wymagają restartu.
- **Zasady YAML.** Wcięcia tylko spacjami, nigdy tabulatorem; trzymaj wcięcie sąsiednich linii. Tekst ze znakami specjalnymi w cudzysłowie: `name: "&6Moneta"`. Lista to `[a, b, c]` albo jedno `- coś` na linię. `{}` i `[]` znaczą „pusto".
- **Mapy.** Wiele ustawień przyjmuje mapę. Możesz wpisać grupę (`survival_group`), krótką nazwę (`survival`) lub dowolny świat tej mapy.
- **Waluta.** `currency: ""` to główna waluta (zwykle dolary). W innym wypadku wpisz id waluty — nazwę pliku w `currencies/` (`rubies`).
- **Kolory.** `&a`, `&6`, `&l` itd. działają w nazwach i tekstach.
- **Każdą funkcję można wyłączyć** przez `enabled: false` w jej sekcji.
- **Aktualizacje same naprawiają plik.** Jeśli przypadkiem usuniesz całą sekcję, przy następnym starcie wróci z domyślnymi wartościami na koniec pliku. Usunięte mapy działek, rodzaje bloków, efekty i własne waluty nie wracają — to twoja decyzja.
- `config-version` na górze to wersja pliku. Nie zmieniaj jej: plugin używa jej do jednorazowych aktualizacji (np. jednorazowo dopisuje nowe ustawienia).
- Chcesz przywrócić sekcji wartości domyślne? Usuń jej plik (na przykład `economy/bank.yml`) i zrestartuj serwer: powstanie nowy, z wartościami domyślnymi i komentarzami. Jeśli zniknie sam `config.yml`, plugin przywróci go z ostatniej dobrej kopii w `backups/config/`.

<a id="files-of-the-plugin"></a>
## Pliki pluginu

| Plik | Co to jest |
|---|---|
| `config.yml` | Ustawienia ogólne, małe funkcje, przełączniki wszystkich funkcji. |
| `currencies/*.yml` | Jeden plik na walutę: `dollars.yml`, `rubies.yml`. Zobacz [Pliki walut](#currency-files). |
| `lang/*.yml` | Wszystkie wiadomości w 10 językach. Każdy tekst można zmienić; brakujące linie dopisują się przy starcie. |
| `shops/prices.yml` | Ceny dla `/sell` i tabliczek `[SellAll]`. |
| `shops/shop.yml` | Towary sklepu z dotacjami `/donateshop`. |
| `game/mines.yml`, `holograms/holograms.yml`, `game/goals.yml` | Kopalnie, hologramy i cele serwera stworzone w grze. Można je edytować ręcznie i zrobić `/ibe reload`. |
| `holograms/holograms-templates.yml`, `shops/traders-templates.yml`, `shops/traders.yml` | Szablony hologramów (teksty, kolory, animacje) · handlarze, ich towary i szablony. `traders-state.yml` przechowuje zapas. Szablony: `shops/traders-templates.yml`, postawieni handlarze: `shops/traders.yml`. |
| `cases/cases-templates.yml`, `cases/cases.yml` | Szablony skrzyń (nagrody, ceny, rangi, magiczne totemy) · postawione skrzynie. |
| `data.db` | Baza SQLite (salda, historia, działki...). Nie edytować. |
| `backups/` | Kopie sald `balances-<data>.csv`. |
| `backups/full-….zip` | Pełna kopia zapasowa (1.6.0). [→](GUIDE.pl.md#full-backup) |
| `events/*.yml`, `pvp/*.yml` | Nowe w 1.6.0: od czego zacząć. [→](GUIDE.pl.md#v160) |
| `web-token.txt` | Token logowania do panelu WWW. |
| `admin-actions.log` | Dziennik działań adminów, zamrożeń i alarmów o multikontach. |

<a id="config-files"></a>
### Gdzie jest każda sekcja

W tym opisie ustawienie jest zapisane razem z sekcją: `bank.afk-minutes` to linia `afk-minutes` w sekcji `bank`. Pierwsze słowo mówi, który plik otworzyć. Przełącznik sekcji, na przykład `bank.enabled`, jest w `config.yml`. Sekcje, których nie ma w tabeli, też są w `config.yml`.

| Sekcja | Plik | Co to jest |
|---|---|---|
| `bank` | `economy/bank.yml` | Bank |
| `loans` | `economy/loans.yml` | Kredyty |
| `term-deposits` | `economy/term-deposits.yml` | Lokaty |
| `treasury` | `economy/treasury.yml` | Skarbiec serwera |
| `auto-balance` | `economy/auto-balance.yml` | Autobalans |
| `economy-events` | `economy/economy-events.yml` | Eventy ekonomiczne |
| `map-transfer` | `economy/map-transfer.yml` | Pieniądze między mapami |
| `earnings` | `economy/earnings.yml` | Pieniądze za moby i rudy |
| `command-costs` | `economy/command-costs.yml` | Płatne komendy |
| `subscriptions` | `economy/subscriptions.yml` | Opłaty cykliczne |
| `auction` | `shops/auction.yml` | Aukcja |
| `market` | `shops/market.yml` | Giełda |
| `donation-market` | `shops/donation-market.yml` | Rynek donatów |
| `orders` | `shops/orders.yml` | Zamówienia |
| `sell` | `shops/sell.yml` | Sprzedaż serwerowi |
| `sell-chests` | `shops/sell-chests.yml` | Skrzynia sprzedająca i różdżka |
| `signs` | `shops/signs.yml` | Tabliczki sklepów |
| `player-shops` | `shops/player-shops.yml` | Witryna i wyszukiwarka |
| `donations` | `shops/donations.yml` | Doładowanie ze strony |
| `traders` | `shops/traders-settings.yml` | Handlarze |
| `jobs` | `game/jobs.yml` | Zawody |
| `quests` | `game/quests.yml` | Zadania |
| `pass` | `game/pass.yml` | Przepustka sezonowa |
| `daily` | `game/daily.yml` | Nagroda dnia |
| `playtime-rewards` | `game/playtime-rewards.yml` | Nagroda za czas gry |
| `boosters` | `game/boosters.yml` | Boostery |
| `mines` | `game/mines-settings.yml` | Kopalnie |
| `casino` | `game/casino.yml` | Kasyno |
| `contracts` | `game/contracts-settings.yml` | Kontrakty serwera |
| `votes` | `game/votes.yml` | Nagrody za głosy |
| `private-blocks` | `land/private-blocks.yml` | Bloki prywatne |
| `realty` | `land/realty.yml` | Nieruchomości |
| `menu` | `interface/menu.yml` | Menu główne |
| `menu-items` | `interface/menu-items.yml` | Przedmioty-menu |
| `custom-menus` | `interface/custom-menus.yml` | Własne menu |
| `holograms` | `holograms/holograms-settings.yml` | Hologramy |
| `player-tops` | `holograms/player-tops.yml` | Top zabójstw i czasu gry |
| `top-statues` | `holograms/top-statues.yml` | Posągi topki |
| `top-rewards` | `holograms/top-rewards.yml` | Nagrody topki |
| `public-top` | `holograms/public-top.yml` | Topka na stronie |
| `cases` | `cases/cases-settings.yml` | Skrzynki |
| `clan-system` | `clans/clan-system.yml` | Klany |
| `web-panel` | `admin/web-panel.yml` | Panel web |
| `dupe-watch` | `admin/dupe-watch.yml` | Wykrywanie duplikacji |
| `wipe-schedule` | `admin/wipe-schedule.yml` | Zaplanowany wipe pieniędzy |
| `join-message` | `admin/join-message.yml` | Powitanie |
| `commands` | `admin/commands.yml` | Nazwy komend |

<a id="basics"></a>
## Podstawy: język, kto trzyma pieniądze, mapy, przechowywanie

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `config-version` | `1` | Wersja pliku. Nie zmieniać. |
| `language` | `en` | Język wiadomości: `en ru uk de es fr pl pt tr zh`. |
| `use-player-language` | `true` | Każdy gracz widzi wiadomości w języku swojego klienta Minecraft; konsola używa `language`. |
| `startup-banner` | `true` | Logo IB Economy z wersją, przechowywaniem, walutami i funkcjami w konsoli przy starcie. `false` — jedna krótka linia. |
| `economy-provider` | `ibeconomy` | Kto trzyma pieniądze. `ibeconomy` — ten plugin (zalecane), rejestruje się w Vault i przejmuje `/balance /pay /baltop`. Nazwa pluginu (`CMI`, `Essentials`, `XConomy`...) — ten plugin trzyma główną walutę, IB Economy dodaje przez Vault własne waluty i funkcje. `auto` — inny plugin ekonomii, jeśli zostanie znaleziony. |
| `external-mode.disable-own-balance-commands` | `true` | Gdy pieniądze trzyma inny plugin, nasze `/balance /pay /baltop /paytoggle /eco` nie są rejestrowane, żeby się nie gryzły. |
| `world-groups` | `{}` | Mapy. Światy jednej grupy mają wspólne saldo: `survival_group: [survival, survival_nether, survival_the_end]`. Światy spoza listy należą do `default`. Nie zmieniaj nazwy grupy, na której są już pieniądze. |
| `group-names` | `{}` | Nazwy map dla graczy: `survival_group: "Survival"` albo po jednej na język (`en: "Anarchy"`, `pl: "Anarchia"`). |
| `no-income-maps` | `[hub]` | na tych mapach nie zarobisz pieniędzy mapy: `/sell` i sell all, tabliczki sprzedaży, handlarze bez własnej mapy, moby i ruda, wymiana na dolary, kredyty, realizacja czeków, kody promo na dolary, bank i lokaty terminowe. Rubiny (waluta wspólna) nie są ograniczone. `[]` — bez limitu. [Hub i zamknięte mapy](GUIDE.pl.md#map-limits) |
| `storage.type` | `sqlite` | `sqlite` — plik `data.db`, nic do ustawiania. `mysql` — MySQL/MariaDB (potrzebne do sieci serwerów). |
| `storage.mysql.host / port / database / user / password` | `localhost / 3306 / minecraft / root / ""` | Połączenie MySQL. |
| `storage.mysql.parameters` | `useSSL=false&characterEncoding=utf8` | Dodatkowe opcje połączenia. |
| `storage.mysql.pool-size` | `4` | Ile połączeń trzymać otwartych. |
| `storage.table-prefix` | `ibeco_` | Prefiks tabel pluginu. |
| `storage.autosave-seconds` | `5` | Jak często zmienione salda zapisują się do bazy. Przy wyłączaniu zapisuje się wszystko. |
| `storage.offline-cache-minutes` | `5` | Jak długo salda graczy offline zostają w pamięci po użyciu. |
| `history.enabled` | `true` | Zapisywać każdą operację (kto, ile, gdzie, za co) dla `/history` i `/eco history`. |
| `history.keep-days` | `90` | Ile dni trzymać historię. |
| `format.thousands-separator` | `" "` | Separator tysięcy: `1 500`. |
| `format.decimal-separator` | `"."` | Separator dziesiętny: `1 500.50`. |

**Sieć serwerów** (`network`). Jeden serwer — zostaw `enabled: false` i nic nie ruszaj. Kilka serwerów za BungeeCord/Velocity ze wspólnymi pieniędzmi: na każdym `storage.type: mysql` z tą samą bazą, `network.enabled: true`, unikalne `server-name`, te same `currencies/` i `world-groups`. Wymaga restartu. Krok po kroku, z gotowymi przykładami na trzy serwery: [poradnik sieci](NETWORK.pl.md).

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `network.enabled` | `false` | Włączyć tryb sieci. |
| `network.server-name` | `""` | Unikalna nazwa tego serwera (`survival`, `skyblock`). |
| `network.sync` | `database` | Jak serwery dowiadują się o zmianach: `database` (tabela `ibeco_sync`, nic do instalowania, opóźnienie ok. `poll-millis`) albo `redis` (natychmiast, potrzebny Redis). |
| `network.poll-millis` | `500` | Jak często sprawdzać bazę w trybie `database`. |
| `network.run-global-tasks` | `true` | Podatki, loteria, lokaty i inne wspólne zadania. Zostaw wszędzie `true`: jeden serwer wybiera się sam, a gdy się wyłączy, zastąpi go inny. `false` — ten serwer nigdy ich nie robi. |
| `network.redis.host / port / username / password / channel` | `localhost / 6379 / "" / "" / ibeconomy` | Połączenie Redis; `username` tylko dla Redis 6+ z ACL. |

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `hooks.vault` | `true` | Rejestrować się w Vault (główna waluta). |
| `hooks.vault-unlocked` | `true` | Rejestrować się w VaultUnlocked (wszystkie waluty). |
| `hooks.route-transfers-to-sender-group` | `true` | Gdy sklep lub rynek przenosi pieniądze między graczami przez Vault, odbiorca dostaje je na mapie nadawcy. |

<a id="transfers-top-rewards"></a>
## Przelewy, top, nagrody

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `pay.offline-income-message` | `true` | Po wejściu powiedzieć, ile pieniędzy przyszło pod nieobecność. |
| `pay.confirm-above` | `10000` | Przelewy od tej kwoty wymagają potwierdzenia w menu. `0` — nigdy. |
| `pay.requests` | `true` | `/payrequest` — poprosić gracza o pieniądze (przyciski Zapłać / Odrzuć). |
| `pay.min-playtime-minutes` | `60` | Oddawać pieniądze (`/pay`, banknoty, wspólne konta) można dopiero po tylu minutach gry. Zatrzymuje świeże multikonta. `0` — bez limitu. `ibeconomy.bypass.playtime` to pomija. |
| `top.size` | `100` | Ilu graczy trzyma top. |
| `top.refresh-seconds` | `60` | Jak często przeliczać top. |
| `top.menu` | `true` | `/baltop` otwiera menu z głowami; `false` — tekst na czacie. |

**Nagroda za czas gry** (`playtime-rewards`): pieniądze co N minut aktywnej gry; czas AFK się nie liczy.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `enabled` | `true` | Wł./wył. |
| `interval-minutes` | `30` | Jak często wypłacana jest nagroda. |
| `disabled-maps` | `[hub]` | Mapy, gdzie czas się nie liczy. |
| `afk-minutes` | `5` | Kto dłużej nic nie robi, jest AFK. |
| `mode` | `best` | `best` — tylko największa nagroda, do której gracz ma uprawnienie; `all` — wszystkie pasujące. |
| `rewards.<nazwa>.permission` | `""` / `ibeconomy.reward.vip` | Kto dostaje tę nagrodę. Pusto — wszyscy. Działa dowolna nazwa uprawnienia. |
| `rewards.<nazwa>.currency` | `""` | Waluta nagrody. |
| `rewards.<nazwa>.amount` | `50` / `100` | Kwota. |
| `rewards.<nazwa>.commands` | `[]` | Komendy konsoli przy wypłacie, `%player%` to nick. |
| `rewards.<nazwa>.maps` | `[]` | Tylko na tych mapach (pusto — wszędzie). Mapy mogą płacić różne kwoty. |

<a id="banknotes-bank-exchange"></a>
## Banknoty, bank, wymiana

**Banknoty** — `/withdraw <kwota> [waluta]` zamienia pieniądze w przedmiot; prawy klik go realizuje. Każdy banknot działa raz, zduplikowana kopia nie.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `banknotes.enabled` | `true` | Wł./wył. |
| `banknotes.material` | `PAPER` | Przedmiot banknotu. |
| `banknotes.minimum` | `1` | Najmniejszy banknot. |
| `banknotes.same-map-only` | `true` | Realizowany tylko na mapie, gdzie go wypisano — pieniądze z anarchii nie trafią na survival. |
| `banknotes.personal` | `true` | `/withdraw <kwota> [waluta] <gracz>` — tylko ten gracz może go zrealizować (`ibeconomy.banknote.personal`). |

**Bank** — `/bank`: oszczędności z odsetkami. Sklepy i `/pay` nie wydają pieniędzy z banku.

Pliki: `economy/bank.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `bank.enabled` | `true` | Wł./wył. |
| `bank.currency` | `""` | Waluta banku. |
| `bank.interest-interval-minutes` | `60` | Jak często naliczane są odsetki. |
| `bank.interest-only-online` | `true` | Odsetki tylko dla graczy online. |
| `bank.afk-minutes` | `5` | Gracze AFK nie dostają odsetek. `0` — dostają wszyscy. |
| `bank.levels.<n>.capacity` | `10000 / 50000 / 250000` | Ile mieści poziom. |
| `bank.levels.<n>.interest-percent` | `0.2 / 0.3 / 0.4` | Odsetki za jedną wypłatę. |
| `bank.levels.<n>.max-interest` | `20 / 150 / 400` | Limit jednej wypłaty (`0` — brak). |
| `bank.levels.<n>.upgrade-cost` | `0 / 5000 / 25000` | Cena poziomu (`/bank upgrade`). Kolejne poziomy dodaje się tak samo. |

**Wymiana** — `/exchange <z> <na> <kwota>`.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `exchange.enabled` | `true` | Wł./wył. |
| `exchange.fee-percent` | `0` | Prowizja w procentach (do skarbca). |
| `exchange.rates` | `rubies-dollars: 100` | `a-b: N` znaczy 1 a = N b. Działają tylko wymienione kierunki. Nie pozwalaj na wymianę w obie strony między walutą „na mapę" a walutą całego serwera, bo pieniądze przejdą między mapami. |
| `exchange.credit-maps` | `[]` | Mapy przycisków przy wymianie w hubie (`no-income-maps`): `/exchange` pyta tam na czacie, na którą mapę wpłacić dolary, jak `/daily`; także od razu `/exchange rubies dollars 5 virus`. `[]` — wszystkie mapy poza `no-income-maps`. |

<a id="service"></a>
## Discord, kopie zapasowe, menu admina, wspólne konta, ochrona, panel WWW

Pliki: `admin/web-panel.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `discord.enabled` | `false` | Powiadomienia na kanał Discord przez webhook. |
| `discord.webhook-url` | `""` | Ustawienia kanału → Integracje → Webhooki → skopiuj URL. |
| `discord.large-transfer` | `10000` | Zgłaszać przelewy od tej kwoty. |
| `discord.admin-actions` | `true` | Zgłaszać give/take/set adminów, wipe'y, importy. |
| `discord.donations` | `true` | Zgłaszać doładowania dotacji. |
| `backups.every-hours` | `24` | Automatyczna kopia sald co N godzin (`0` — tylko ręcznie, `/ibe backup`). |
| `backups.keep` | `7` | Ile ostatnich kopii trzymać. Przywrócić: `/ibe restore <plik>`. |
| `backups.full` | `true` | pełna kopia razem z saldami (1.6.0). [→](GUIDE.pl.md#full-backup) |
| `backups.full-keep` | `5` | ile takich trzymać |
| `backups.history-days` | `30` | z ilu dni brać historię operacji, 0 — całą |
| `backups.files-in-mysql` | `true` | trzymać kopię plików pluginu w samej bazie MySQL (1.6.0). [→](GUIDE.pl.md#mysql-files) |
| `admin-menu.step` | `100` | `/ibe players`: kwota jednego kliknięcia; Shift — ×10. |
| `shared-accounts.enabled` | `true` | `/account` — konto klanu, miasta lub drużyny; członkowie wpłacają i wypłacają. |
| `shared-accounts.max-per-player` | `3` | Ile kont może mieć jeden gracz. |
| `protection.enabled` | `true` | Pilnuje graczy, którzy za szybko dostają za dużo pieniędzy, i ostrzega adminów (`ibeconomy.protection.alerts`) oraz Discord. |
| `protection.window-minutes` | `10` | Okno czasowe sprawdzania. |
| `protection.freeze` | `false` | `true` — od razu zamrozić takiego gracza (bez przelewów, banknotów, wymiany i wypłat z banku) do `/ibe unfreeze <gracz>`. |
| `protection.limits.<waluta>` | `dollars: 100000`, `rubies: 1000` | Limit na okno. Waluty bez linii nie są sprawdzane. |
| `web-panel.enabled` | `false` | Strona admina w przeglądarce (tylko podgląd): sumy, top, wyszukiwanie gracza, historia, statystyki. |
| `web-panel.bind` | `0.0.0.0` | `127.0.0.1` — tylko ta maszyna (przez tunel SSH). |
| `web-panel.port` | `8765` | Port; otwórz go u hostingu. |
| `web-panel.token` | `""` | Token logowania; pusto — tworzy się w `web-token.txt`. Do dostępu z internetu postaw przed panelem HTTPS. |

<a id="treasury-and-taxes"></a>
## Skarbiec i podatki

**Skarbiec** — podatki, prowizje i straty nie znikają, tylko trafiają tutaj; z niego można płacić nagrody i pożyczki. `/treasury` — podgląd; admini: `give`, `take`, `add`.

Pliki: `economy/treasury.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `treasury.enabled` | `true` | Wł./wył. |
| `treasury.command` / `aliases` | `treasury` / `[]` | Nazwa komendy i aliasy. |
| `treasury.collect.<źródło>` | `true` | Co idzie do skarbca: `pay-tax`, `exchange-fee`, `wealth-tax`, `inactive-tax`, `loans`, `lottery`, `bounty`, `coinflip`, `casino`, `death`, `shop`, `subscriptions`, `map-transfer`, `realty`, `income-tax`, `insurance`, `private-blocks`. `false` — te pieniądze po prostu opuszczają ekonomię. |

**Podatek od majątku** — co `interval-hours` pobierany jest procent od kwoty powyżej `threshold`. Przykład: próg 1 000 000, 0.5%, saldo 3 000 000 → podatek 10 000.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `wealth-tax.enabled` | `false` | Wł./wył. |
| `wealth-tax.interval-hours` | `24` | Jak często. |
| `wealth-tax.threshold` | `1000000` | Pieniądze poniżej nie są opodatkowane. |
| `wealth-tax.percent` | `0.5` | Procent od części powyżej progu. |
| `wealth-tax.currencies` / `maps` | `[]` | Tylko te waluty / mapy (pusto — wszystkie). |
| `wealth-tax.exempt-players` | `[]` | Nicki zwolnione (oraz uprawnienie `ibeconomy.tax.exempt`). |

**Podatek od nieaktywnych** — gracze nieobecni `after-days` dni tracą procent co `interval-hours`; ich pieniądze wracają do ekonomii.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `inactive-tax.enabled` | `false` | Wł./wył. |
| `inactive-tax.after-days` | `60` | Dni bez wejścia. |
| `inactive-tax.interval-hours` | `24` | Jak często. |
| `inactive-tax.percent` | `5` | Procent salda. |
| `inactive-tax.min-balance` | `1000` | Nigdy poniżej tego. |
| `inactive-tax.currencies` / `maps` | `[]` | Tylko te (pusto — wszystkie). |

<a id="loans-deposits-undo-stats"></a>
## Pożyczki, lokaty, cofanie, statystyki

**Pożyczki od serwera** — `/loan take <kwota>`, `/loan repay [kwota|all]`.

Pliki: `economy/loans.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `loans.enabled` | `true` | Wł./wył. |
| `loans.command` / `aliases` | `loan` / `[credit]` | Komenda. |
| `loans.currency` | `""` | Waluta. |
| `loans.min-amount` / `max-amount` | `100` / `5000` | Wielkość pożyczki. |
| `loans.max-by-bank-level.<poziom>` | `2: 10000`, `3: 25000` | Większe pożyczki przy wyższych poziomach banku. |
| `loans.interest-percent` | `10` | Dług = kwota + ten procent. |
| `loans.term-days` | `7` | Dni na spłatę. |
| `loans.min-playtime-hours` | `5` | Ile godzin gry trzeba, żeby pożyczyć. |
| `loans.from-treasury` | `false` | `true` — pożyczki idą ze skarbca (pusty skarbiec — brak pożyczek). |
| `loans.overdue.fine-percent` | `5` | Jednorazowa kara za zwłokę. |
| `loans.overdue.block-transfers` | `true` | Zalegający nie mogą `/pay` ani wypisywać banknotów. |
| `loans.overdue.auto-collect` | `true` | Dług sam pobiera się z salda. |

**Lokaty terminowe** — `/termdeposit open <plan> <kwota>`: pieniądze są zablokowane na kilka dni i wracają z odsetkami; `close <id>` wcześniej — bez odsetek.

Pliki: `economy/term-deposits.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `term-deposits.enabled` | `true` | Wł./wył. |
| `term-deposits.command` / `aliases` | `termdeposit` / `[term]` | Komenda. |
| `term-deposits.currency` | `""` | Waluta. |
| `term-deposits.max-active` | `3` | Lokat naraz na gracza. |
| `term-deposits.interest-from-treasury` | `false` | `true` — odsetki płaci skarbiec (brak, gdy brakuje środków). |
| `term-deposits.plans.<plan>.days / percent / min / max` | `week: 7 / 3 / 1000 / 100000`, `month: 30 / 15 / 5000 / 500000` | Plany: długość, odsetki, najmniejsza i największa kwota. Dodaj własne. |
| `undo.enabled` | `true` | `/eco undo <id>` cofa operację z `/eco history`; przelew wraca do nadawcy. |
| `stats.enabled` | `true` | `/eco stats [dni]` i strona statystyk panelu WWW: ile pieniędzy powstało i ubyło. |
| `stats.keep-days` | `200` | Ile dni dziennych migawek trzymać. |

<a id="pvp-and-games"></a>
## Utrata przy śmierci, nagrody za głowę, nagroda dzienna, loteria, rzut monetą

**Utrata przy śmierci** — gracze tracą część salda przy śmierci (tylko na wymienionych mapach).

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `death-loss.enabled` | `false` | Wł./wył. |
| `death-loss.maps` | `[anarchy]` | Gdzie działa. |
| `death-loss.only-pvp` | `true` | Tylko gdy zabił gracz. |
| `death-loss.percent` | `10` | Procent salda. |
| `death-loss.max` | `0` | Limit (`0` — brak). |
| `death-loss.min-balance` | `0` | Poniżej nic się nie traci. |
| `death-loss.to` | `killer` | Dokąd idą pieniądze: `killer`, `banknote` (wypada jako banknot), `treasury`, `none`. |
| `death-loss.no-killer` | `banknote` | To samo, gdy nie zabił gracz (`only-pvp: false`). |

Nie dotyczy: `ibeconomy.deathloss.exempt`; ubezpieczenie może pokryć stratę.

**Nagroda za głowę** — `/bounty set <gracz> <kwota>`; zabij cel, żeby ją dostać.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `bounty.enabled` | `true` | Wł./wył. |
| `bounty.command` / `aliases` | `bounty` / `[hunt]` | Komenda. |
| `bounty.currency` | `""` | Waluta. |
| `bounty.min` / `max` | `100` / `0` | Limity (`0` — bez maksimum). |
| `bounty.fee-percent` | `5` | Prowizja przy wystawieniu (do skarbca). |
| `bounty.expire-days` | `7` | Nieodebrane nagrody wracają do wystawiających. |
| `bounty.maps` | `[]` | Tylko na tych mapach. |
| `bounty.disabled-maps` | `[hub]` | Tu nie można wystawić nagrody (hub); nagrodę odbiera się na mapie, na której ją wystawiono. |
| `bounty.menu` | `true` | `/bounty list` jako menu. |
| `bounty.discord` | `true` | Ogłaszać na Discordzie. |

**Nagroda dzienna** — `/daily`.

Pliki: `game/daily.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `daily.enabled` | `true` | Wł./wył. |
| `daily.command` / `aliases` | `daily` / `[reward]` | Komenda. |
| `daily.currency` | `""` | Waluta. |
| `daily.amount` | `100` | Nagroda podstawowa. |
| `daily.streak-bonus` | `50` | Dodatek za każdy dzień z rzędu. |
| `daily.max-streak` | `7` | Dalej seria nie rośnie. |
| `daily.cooldown-hours` | `20` | Godzin między nagrodami. |
| `daily.reset-after-hours` | `48` | Opuszczona dłużej — seria od nowa. |
| `daily.multipliers.<uprawnienie>` | `ibeconomy.daily.vip: 1.5`, `ibeconomy.daily.premium: 2` | Mnożnik wg uprawnienia; wygrywa największy. Działa dowolna nazwa uprawnienia. |
| `daily.disabled-maps` | `[]` | Tam bez `/daily`. |
| `daily.remind-on-join` | `true` | Przypominać po wejściu, że nagroda czeka. |
| `daily.hub-maps` | `[hub, lobby, spawn]` | W hubie `/daily` pokazuje przyciski map — gracz wybiera, gdzie ją dostać. |
| `daily.reward-maps` | `[]` | Mapy, na które może trafić nagroda (pusto — wszystkie). `/daily <mapa>` — od razu tam. |
| `daily.choose-map` | `true` | `false` — „niedostępne tutaj" zamiast przycisków. |

**Loteria** — `/lottery buy [ilość]`.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `lottery.enabled` | `true` | Wł./wył. |
| `lottery.command` / `aliases` | `lottery` / `[lotto]` | Komenda. |
| `lottery.currency` | `""` | Waluta. |
| `lottery.ticket-price` | `100` | Cena losu. |
| `lottery.max-tickets` | `10` | Losów na gracza w losowaniu. |
| `lottery.draw-every-hours` | `24` | Jak często losowanie. |
| `lottery.treasury-percent` | `10` | Część puli dla skarbca. |
| `lottery.min-players` | `2` | Mniej graczy — pula przechodzi dalej. |
| `lottery.broadcast` / `discord` | `true` | Ogłaszać zwycięzcę. |

**Rzut monetą** — od 1.3.3 w [kasynie](#casino) (`casino.coinflip`); stara sekcja `coinflip:` przenosi się sama.

<a id="selling-and-shops"></a>
## Sprzedaż, sklep z dotacjami, subskrypcje, monety, klany

**Sprzedaż serwerowi** — `/sell hand|all|<przedmiot>`, `/worth [przedmiot]`. Ceny są w `shops/prices.yml`.

Pliki: `shops/sell.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `sell.enabled` | `true` | Wł./wył. (ceny i tak działają dla tabliczek `[SellAll]`). |
| `sell.command` / `aliases` | `sell` / `[]` | Komenda. |
| `sell.worth-command` | `worth` | Nazwa komendy cen (pusto — brak). |
| `sell.currency` | `""` | Waluta. |
| `sell.daily-limit` | `50000` | Ile pieniędzy gracz może zarobić sprzedażą dziennie (`0` — bez limitu). |
| `sell.plain-items-only` | `true` | Przedmioty z nazwą lub zaklęciami nie są kupowane. |
| `sell.damaged-items` | `scaled` | 1.4.8: zużyte narzędzia i zbroja: `scaled` — cena × pozostała wytrzymałość, `full` — pełna cena, `none` — nieskupowane. |
| `sell.disabled-maps` | `[]` | Tam bez sprzedaży. |
| `sell.floating.enabled` | `false` | Pływające ceny: dużo sprzedaży obniża cenę. |
| `sell.floating.step` | `640` | Co tyle sprzedanych przedmiotów... |
| `sell.floating.drop-percent` | `5` | ...cena spada o ten procent... |
| `sell.floating.min-percent` | `30` | ...ale nie poniżej tego procentu ceny bazowej. |
| `sell.floating.recover-percent-per-hour` | `10` | Ceny odrabiają co godzinę. |

**Sklep z dotacjami** — `/donateshop`, menu z `shops/shop.yml`, które uruchamia komendy konsoli.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `donation-shop.enabled` | `true` | Wł./wył. |
| `donation-shop.command` / `aliases` | `donateshop` / `[dshop]` | Komenda. |
| `donation-shop.currency` | `rubies` | Domyślna waluta towarów. |
| `donation-shop.disabled-maps` | `[hub]` | Mapy, gdzie `shops.default` się nie otwiera (własna sekcja mapy, `shops.hub`, działa). |

**Subskrypcje** — regularne płatności: podatek od działki, opłata VIP, cokolwiek. `/subscriptions` — co i kiedy zostanie pobrane.

Pliki: `economy/subscriptions.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `subscriptions.enabled` | `false` | Wł./wył. |
| `subscriptions.command` / `aliases` | `subscriptions` / `[subs]` | Komenda. |
| `list.<id>.enabled` | `true` / `false` | 1.4.4: `false` — ta płatność jest wyłączona (przykłady są wyłączone). |
| `list.<id>.name` | `"{t:sub-name-vip}"` | Nazwa dla graczy. `{t:klucz}` — tekst z lang w języku gracza (`{t:sub-name-privat-tax}` — „Podatek od działki”). |
| `list.<id>.permission` | `group.vip` | Kto płaci (gracze z tym uprawnieniem). Puste — wszyscy. |
| `list.<id>.currency` | `""` | Waluta. |
| `list.<id>.amount` | `1000` | Stała kwota. |
| `list.<id>.unit-placeholder` | `""` / `%ibeco_privat_count%` | Liczba z placeholdera: `%ibeco_privat_count%` — działki z bloków gracza (bez PlaceholderAPI), albo z PlaceholderAPI (`%griefprevention_claims%`). |
| `list.<id>.per-unit` | `0` / `50` | ...każda jednostka kosztuje tyle. |
| `list.<id>.every-days` | `30` | Jak często. |
| `list.<id>.to` | `treasury` | `treasury` lub `none`. |
| `list.<id>.retry-hours` | `24` | Za mało pieniędzy — ponowna próba po tym czasie. |
| `list.<id>.maps` | `[]` | 1.4.3: z salda której mapy pobierać (np. `[survival]` — gdzie są działki), gdziekolwiek jest gracz. Puste — z mapy, na której gracz jest, ale nigdy w hubie (`no-income-maps`): tam nic nie jest pobierane i nie ma komunikatu „nie zapłacono”, płatność czeka, aż gracz wejdzie na mapę. |
| `list.<id>.on-success` / `on-fail` | `[]` / komendy | Komendy konsoli po zapłacie / gdy gracz nie może zapłacić (np. zdjąć rangę). |

**Monety** — `/coins withdraw <kwota>` daje monety-przedmioty, `/coins deposit [hand|all]` przyjmuje je z powrotem. Serwer liczy wydane monety, więc duplikaty są odrzucane.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `coins.enabled` | `true` | Wł./wył. |
| `coins.command` / `aliases` | `coins` / `[coin]` | Komenda. |
| `coins.currency` | `""` | Waluta. |
| `coins.name` | `"&6Coin %value%"` | Nazwa przedmiotu. |
| `coins.same-map-only` | `true` | Wpłata tylko na mapie, gdzie je wzięto. |
| `coins.right-click-deposit` | `true` | Prawy klik na monetę ją wpłaca. |
| `coins.denominations.<nominał>` | `1: GOLD_NUGGET`, `10: GOLD_INGOT`, `100: GOLD_BLOCK` | Nominał → przedmiot. |

**Bank klanu** — `/clanbank`, działa z dowolnym pluginem klanów przez PlaceholderAPI.

Pliki: `clans/clan-system.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `clan-system.enabled / provider / other-plugins / command / aliases / chat-command / admin-command / ally-command` | `true / auto / [SimpleClans, …] / clan / [clans] / cc / clanadmin / ac` | Własne klany: wł./wył., własne lub z innego pluginu (`auto`, `own`, `other`), lista innych pluginów klanów, komendy. Pozostałe ustawienia klanów są w `clans/clans.yml`. [→](GUIDE.pl.md#clan-system) |
| `clan-system.base / tasks / boosters / salaries / alliances / wars / points: enabled` | `true` | Przełączniki części klanów: baza, zadania, wzmacniacze, pensje, sojusze, wojny, punkty. [→](GUIDE.pl.md#clan-153) |
| `clans/clans.yml`: `create`, `disabled-maps`, `rejoin-hours`, `novice-days`, `invite-hours`, `roles`, `levels`, `xp`, `bank`, `vault`, `home`, `chat`, `friendly-fire`, `tag`, `tag-styles`, `rubies`, `wipe`, `inactive`, `base`, `tasks`, `boosters`, `salaries`, `alliances`, `wars`, `points`, `fame` | | Każde ustawienie jest opisane w pliku. [→](GUIDE.pl.md#clan-system) |
| `clans.enabled` | `true` | Wł./wył. |
| `clans.command` / `aliases` | `clanbank` / `[cbank]` | Komenda. |
| `clans.currency` | `""` | Waluta. |
| `clans.clan-placeholder` | `%simpleclans_clan_tag%` | Daje nazwę klanu (Towny: `%townyadvanced_town%`). |
| `clans.leader-placeholder` | `%simpleclans_is_leader%` | Czy gracz jest liderem (Towny: `%townyadvanced_is_mayor%`). |
| `clans.leader-values` | `["yes", "true"]` | Wartości oznaczające „lider". Wypłacają tylko liderzy. |
| `clans.show-in-top` | `false` | Banki klanów w topie. |
| `clans.tax.enabled / amount / every-days` | `false / 100 / 7` | Członkowie regularnie płacą do banku klanu. |

<a id="bot-notifications-trade"></a>
## Bot Discord, powiadomienia, limity, dotacje, menu płatności, wymiana

Pliki: `shops/donations.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `discord-bot.enabled` | `false` | `!balance [gracz]` i `!top [waluta]` na Discordzie (potrzebny DiscordSRV; konto łączy się przez `/discord link`). |
| `discord-bot.prefix` | `!` | Prefiks komend. |
| `discord-bot.channels` | `[]` | Id kanałów, gdzie bot odpowiada (pusto — wszędzie). |
| `discord-bot.top-map` | `default` | Mapy pokazywane przez `!top`: jedna, lista albo `all`. |
| `discord-bot.top-size` | `10` | Miejsca w `!top`. |
| `discord-bot.commands.balance / top` | `balance / top` | Nazwy komend bota. |
| `notifications.enabled` | `true` | „+500$" nad paskiem szybkiego dostępu i dźwięk, gdy przychodzą pieniądze. |
| `notifications.actionbar` | `true` | Pokazywać na pasku akcji. |
| `notifications.sound` | `entity.experience_orb.pickup` | Dźwięk (pusto — brak). |
| `notifications.volume` / `pitch` | `0.6` / `1.4` | Głośność i wysokość dźwięku. |
| `notifications.income-only` | `true` | Tylko przychodzące pieniądze. |
| `notifications.min-amount` | `0` | Mniejsze kwoty bez powiadomienia. |
| `notifications.types` | `[]` | Tylko te typy operacji (pusto — wszystkie). |
| `pay-limit.enabled` | `true` | Dzienny limit `/pay` (przeciw sprzedaży pieniędzy z gry). |
| `pay-limit.limits.<waluta>` | `dollars: 100000`, `rubies: 500` | Limit na dzień. Bez limitu: `ibeconomy.bypass.paylimit`. |
| `donations.enabled` | `true` | `ibtopup <gracz> <kwota> <id-płatności>` dla sklepów z dotacjami (Tebex, EasyDonate). Jedno id płatności nigdy nie jest wydane dwa razy. |
| `donations.command` / `aliases` | `ibtopup` / `[ibdonate]` | Komenda. |
| `donations.console-only` | `true` | Uruchamiać może tylko konsola/RCON; `false` — też gracze z `ibeconomy.topup`. |
| `donations.currency` | `rubies` | Waluta dotacji. |
| `donations.broadcast` | `false` | Ogłaszać doładowania na czacie. |
| `donations.bonus` | `{}` | Bonus do doładowania: `1000: 10` — od 1000, +10%. |
| `pay-menu.enabled` | `true` | `/pay` bez argumentów otwiera menu głów graczy → kwota → potwierdzenie. |
| `pay-menu.amounts` | `[10, 100, 1000, 10000, 100000]` | Przyciski kwot; „Inna kwota" wpisuje się na czacie. |
| `pay-menu.all-currencies` | `true` | Przycisk zmiany waluty. |
| `pay-menu.hide-vanished` | `true` | Ukrywać niewidzialnych adminów. |
| `trade.enabled` | `true` | `/trade <gracz>` — bezpieczne okno na przedmioty i pieniądze; obaj potwierdzają. |
| `trade.command` / `aliases` | `trade` / `[ibtrade]` | Komenda. |
| `trade.max-distance` | `32` | Jak blisko muszą stać gracze (`0` — gdziekolwiek na tej samej mapie). |
| `trade.same-map` | `true` | Wymiana tylko na tej samej mapie: przedmioty i pieniądze nie przejdą na inną mapę, nawet przy `max-distance: 0`. |
| `trade.currency` | `""` | Waluta. |
| `trade.money-buttons` | `[100, 1000, 10000]` | Przyciski „+kwota". |

<a id="signs-holograms-greeting"></a>
## Tabliczki, hologramy, publiczny top, powitanie, aktualizacje

**Tabliczki.** Linia 1 to tag. `[Buy]` — kupić od serwera, `[Sell]` — sprzedać serwerowi (tworzą admini). `[Trade]` na skrzyni — sklep gracza. `[SellAll]` — sprzedaje cały ekwipunek po cenach z `shops/prices.yml`. Linia 2 — ilość, linia 3 — przedmiot (`hand` — ten w ręce), linia 4 — cena (`100`, `100 rubies`, dla `[Trade]` `B 100 : S 60`).

Pliki: `shops/signs.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `signs.enabled` | `true` | Wł./wył. |
| `signs.currency` | `""` | Domyślna waluta. |
| `signs.tags.buy / sell / trade / sellall` | `[Buy] / [Sell] / [Trade] / [SellAll]` | Tagi w linii 1. |
| `signs.colors.*` | `&1` | Kolor tagu. |

**Hologramy** — wbudowane (TextDisplay, 1.19.4+). `/ibholo create [nazwa] <szablon> [argument]`, `templates`, `set`, `text`, `move`, `delete`, `list`, `refresh`. Szablony, teksty, kolory i animacje są w `holograms/holograms-templates.yml` (plik wyjaśnia każdą opcję); postawione hologramy w `holograms/holograms.yml`.

Pliki: `holograms/holograms-settings.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `holograms.enabled` | `true` | Wł./wył. |
| `holograms.command` / `aliases` | `ibholo` / `[ibhologram]` | Komenda. |
| `holograms.size` | `10` | Miejsca w nowym topie (`/ibholo set <nazwa> size` zmienia jeden). |
| `holograms.animations` | `true` | Animacje wszystkich hologramów (jednego: `/ibholo set <nazwa> animation on/off`). |
| `holograms.animation-ticks` | `2` | Szybkość klatek: `2` — 10 klatek na sekundę, więcej — wolniej. |
| `holograms.clicks` | `true` | Kliknięcia w hologramy i przyciski. |
| `holograms.click-cooldown-ms` | `600` | Przerwa między kliknięciami jednego gracza. |
| `holograms.view-distance` | `48` | Z jakiej odległości hologram się odświeża i osobisty hologram się pokazuje. |
| `holograms.height` | `1.2` | Ile bloków nad stopami stawiany jest nowy hologram. |
| `holograms.separator` | `"&8&m       …"` | Linia `{line}` w szablonach. |
| `holograms.earn-types` | `[DEPOSIT, REWARD, SELL, ...]` | Które operacje liczą się jako zarobek dla `week` i `day`. Dodaj `PAY_IN`, by liczyć też przelewy. |
| `holograms/holograms-templates.yml`: `background-mode` · `line-spacing` | `block` · `0.1` | 1.4.1: `block` — jedno tło pod tekstem, `lines` — pasek na każdą linię, `none` — bez tła; odstęp między paskami w częściach linii. `padding-top`/`padding-bottom` mogą być ułamkowe (0.5). Dla jednego hologramu: `/ibholo set <nazwa> background-mode|line-spacing|padding-top <wartość>`. [Własne hologramy](GUIDE.pl.md#holograms). |

**Publiczny top** — strona dla graczy: top wszech czasów, tygodnia i dnia. Bez logowania.

Pliki: `holograms/public-top.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `public-top.enabled` | `true` | Wł./wył. |
| `public-top.bind` / `port` | `0.0.0.0` / `8156` | Adres i port. |
| `public-top.title` | `""` | Tytuł strony (pusto — standardowy z `lang/`). |
| `public-top.language` | `""` | Język strony (pusto — `language`). |
| `public-top.size` | `25` | Ile miejsc pokazywać. |
| `public-top.currencies` / `maps` | `[]` | Które (pusto — wszystkie). |
| `public-top.head-url` | `https://mc-heads.net/avatar/{name}/32` | Obrazki głów (pusto — bez nich). |
| `public-top.head-source` | `skin` | `skin` — głowy ze skina gracza na serwerze (CMI, SkinsRestorer, także offline; strona sama serwuje `/head/<uuid>.png`); `url` — tylko `head-url`, jak dawniej. 1.4.5. |
| `public-top.accent-color` | `#f2c14e` | Główny kolor strony. |
| `public-top.refresh-seconds` / `cache-seconds` | `60` / `60` | Jak często odświeżają się dane. |

**Powitanie po wejściu** — głowa narysowana z bloków i pieniądze na każdej mapie, bank, miejsce w topie, pożyczka, nagroda dnia i przyciski. Test: `/ibe welcome [gracz]`.

Pliki: `admin/join-message.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `join-message.enabled` | `true` | Wł./wył. |
| `join-message.delay-ticks` | `20` | Opóźnienie po wejściu (20 ticków = 1 s). |
| `join-message.wait-for-login` | `true` | Z AuthMe — pokazać po `/login`. |
| `join-message.cmi-hint` | `true` | Podpowiedź w konsoli, jeśli CMI też wita graczy. |
| `join-message.head.enabled` / `url` | `true` / `mc-heads.net/avatar/{name}/8` | Głowa 8×8. |
| `join-message.head.wait-seconds` | `5` | Ile sekund czekać na skin przed powitaniem (pluginy skinów ustawiają go 1–3 s po wejściu). 1.4.5. |
| `join-message.maps` | `[]` | Które mapy pokazywać (pusto — wszystkie). |
| `join-message.hide-maps` | `[hub, lobby, spawn]` | Nigdy nie pokazywane. |
| `join-message.chat-width` | `320` | Szerokość czatu w pikselach: dłuższa linia powitania zawija się i zostaje obok głowy. |
| `join-message.hide-empty-maps` | `false` | Pomijać mapy, gdzie nic nie ma. |
| `join-message.show.balances / bank / top / loan / daily / buttons` | `true` | Które linie pokazywać. |
| `join-message.buttons.bank / daily / history` | `/bank`, `/daily`, `/history` | Komendy przycisków (pusto — bez przycisku). |
| `join-message.extra-lines` | `[]` | Własne linie (działają kolory i placeholdery). |

**Sprawdzanie aktualizacji** — szuka nowej wersji i informuje adminów (`ibeconomy.update.notify`). Nic nie instaluje się samo. `/ibe update` sprawdza teraz.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `update-check.enabled` | `true` | Wł./wył. |
| `update-check.notify-admins` | `true` | Informować adminów po wejściu. |
| `update-check.interval-seconds` | `3600` | Jak często (co najmniej 60). |
| `update-check.source` | `auto` | `auto` — Spigot, potem GitHub; `spigot`; `github`. |
| `update-check.github-fallback` | `true` | Użyć GitHuba, gdy Spigot nie odpowiada. |
| `update-check.spigot-resource-id` | `141083` | Strona pluginu na Spigot. |
| `metrics` | `true` | Anonimowe statystyki [bStats](https://bstats.org): liczba serwerów, gracze online, wersje, kraj. Od 1.5.4 także: funkcje używane w tygodniu, co jest wyłączone i włączone, język, liczba map i walut, typ bazy, sąsiednie pluginy, łączna liczba graczy, klanów, hologramów, handlarzy i operacji. Tylko liczby i nazwy funkcji: bez IP, nicków, nazw serwera, map i walut, bez kwot. Wyłączyć: `false` tutaj lub `enabled: false` w `plugins/bStats/config.yml`. |

<a id="command-names"></a>
## Nazwy komend

`commands` zmienia nazwy głównych komend. Każda ma `enabled`, `name`, `aliases`; `enabled: false` — komenda nie jest rejestrowana. Wymaga restartu.

Pliki: `economy/bank.yml`

| Komenda | Nazwa domyślna | Domyślne aliasy |
|---|---|---|
| `balance` | `balance` | `bal, money` |
| `pay` | `pay` | — |
| `baltop` | `baltop` | `balancetop, moneytop` |
| `paytoggle` | `paytoggle` | `togglepay` |
| `eco` | `eco` | `economy` |
| `main` | `ibeconomy` | `ibe, ibeco` |
| `withdraw` | `withdraw` | `banknote` |
| `bank` | `bank` | — |
| `exchange` | `exchange` | `convert` |
| `payrequest` | `payrequest` | `requestmoney` |
| `history` | `history` | `transactions` |
| `account` | `account` | `sharedaccount` |

`commands.override-other-plugins: true` — zabrać te nazwy, nawet jeśli zarejestrował je CMI albo EssentialsX. Pozostałe funkcje mają `command` i `aliases` we własnej sekcji.

<a id="seasons-maps-realty"></a>
## Sezony, pieniądze między mapami, sklep z regionami

Pliki: `economy/map-transfer.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `seasons.enabled` | `true` | Przed wipe'em mapy (`/ibe reset`) top mapy zapisuje się jako sezon; `/halloffame <mapa> [n]`. |
| `seasons.command` / `aliases` | `halloffame` / `[hof, seasons]` | Komenda. |
| `seasons.keep-top` | `10` | Ile miejsc zapisywać. |
| `seasons.backup-before-wipe` | `true` | Pełna kopia sald przed każdym wipe'em. |
| `map-transfer.enabled` | `true` | `/mapmoney <dokąd> <kwota>` — przenieść własne pieniądze na inną mapę, z prowizją. |
| `map-transfer.command` / `aliases` | `mapmoney` / `[movemoney]` | Komenda. |
| `map-transfer.currency` | `""` | Waluta. |
| `map-transfer.no-return` | `true` | Po Anarchia → Survival już nigdy Survival → Anarchia (bez ping-ponga). |
| `map-transfer.once` | `false` | Każda trasa tylko raz. |
| `map-transfer.min` | `100` | Najmniejsza kwota. |
| `map-transfer.daily-limit` | `0` | Na dzień (`0` — bez limitu). |
| `map-transfer.routes` | `[]` | Dozwolone trasy: `- {from: anarchy, to: survival, fee-percent: 30}`; `*` — dowolna mapa. Brak trasy — nie wolno. |

**Sklep z regionami** (wymaga WorldGuard 7). Utwórz region (`/rg define house1`), potem `/realty add house1 sale 50000` lub `rent 5000 7`.

Pliki: `land/realty.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `realty.enabled` | `true` | Wł./wył. |
| `realty.command` / `aliases` | `realty` / `[estate, houses]` | Komenda. |
| `realty.currency` | `""` | Domyślna waluta. |
| `realty.max-owned` | `3` | Regionów na gracza (`0` — bez limitu; `ibeconomy.realty.unlimited`). |
| `realty.sell-back-percent` | `50` | `/realty sell` zwraca ten procent. |
| `realty.warn-hours` | `24` | Przypomnienie przed końcem najmu. |
| `realty.confirm-menu` | `true` | Potwierdzać zakupy w menu. |
| `realty.label.enabled` | `true` | Napisy „Na sprzedaż” na bokach domów. |
| `realty.label.new-houses` | `true` | Czy nowe domy je dostają. |
| `realty.label.sides` | `[north, south, east, west]` | Po których stronach. |
| `realty.label.height` | `1.2` | Dół napisu nad ziemią, w blokach. |
| `realty.label.template` | `house` | Szablon z `holograms-templates.yml`. |
| `realty.cleanup.command-days` | `180` | `/realty cleanup` bez dni. |
| `realty.cleanup.min-days` | `180` | Mniej nie można (pół roku). |
| `realty.cleanup.refund-percent` | `75` | 1.4.4: ile % ceny wraca do właściciela, gdy dom zostaje odebrany za nieaktywność (`0` — nic). |
| `realty.cleanup.auto` | `false` | 1.4.4: raz dziennie odbierać domy właścicieli nieobecnych `auto-days` dni. |
| `realty.cleanup.auto-days` | `365` | Termin automatycznego czyszczenia (rok). [Jak to działa](GUIDE.pl.md#realty-cleanup). |

<a id="earnings-and-mines"></a>
## Zarobki i kopalnie

**Zarobki** — pieniądze za moby i rudy, wypłacane raz na minutę.

Pliki: `economy/earnings.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `earnings.enabled` | `true` | Wł./wył. |
| `earnings.currency` | `""` | Waluta. |
| `earnings.maps` / `disabled-maps` | `[]` / `[survival]` | Gdzie płaci / gdzie nigdy. |
| `earnings.ores-only-in-mines` | `false` | Rudy płacą tylko w kopalniach. |
| `earnings.action-bar` | `true` | Pokazywać „+kwota". |
| `earnings.vip-bonus-percent` | `0` | Dodatek dla `ibeconomy.earn.vip`. |
| `earnings.chunk-kill-limit` | `30` | Ile mobów płaci w jednym chunku na okno — farmy mobów przestają płacić. `0` — bez limitu. |
| `earnings.chunk-window-minutes` | `10` | Okno w minutach. |
| `earnings.anti-abuse.no-spawner-mobs` | `true` | Moby ze spawnerów, jajek, rozmnażania, golemy i dzielone szlamy nie płacą. |
| `earnings.anti-abuse.no-placed-blocks` | `true` | Bloki postawione przez graczy nie płacą. |
| `earnings.anti-abuse.no-silk-touch` | `true` | Jedwabny dotyk nie płaci. |
| `earnings.anti-abuse.hourly-cap` | `2000` | Najwięcej, ile gracz zarobi na godzinę (`0` — bez limitu). |
| `earnings.mobs.<MOB>` | `ZOMBIE: 2`, `ENDERMAN: 5`... | Pieniądze za moba. |
| `earnings.ores.<BLOK>` | `DIAMOND_ORE: 15`... | Pieniądze za rudę. |

**Kopalnie** — obszary, które same napełniają się rudą. Zaznacz `/ibmine wand` (albo WorldEdit, albo `pos1`/`pos2`), potem `/ibmine create <nazwa> [bloki|copy]`.

Pliki: `game/mines-settings.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `mines.enabled` | `true` | Wł./wył. |
| `mines.command` / `aliases` | `ibmine` / `[mine]` | Komenda. |
| `mines.default-blocks` | `{STONE: 60, COAL_ORE: 20, IRON_ORE: 15, GOLD_ORE: 5, DIAMOND_ORE: 3}` | Mieszanka dla `/ibmine create <nazwa>` (blok: waga). |
| `mines.wand-item` | `GOLDEN_AXE` | Siekierka do zaznaczania. |
| `mines.auto-pickup` | `true` | Łup trafia od razu do ekwipunku kopiącego; co się nie zmieści, leży na ziemi tylko dla niego. |
| `mines.auto-pickup-exp` | `true` | Doświadczenie z rudy też od razu dla niego. |
| `mines.open-in-regions` | `true` | Nowa kopalnia w innym regionie WorldGuard (hub, spawn) pozwala graczom kopać tylko w samej kopalni |

Każda kopalnia w `game/mines.yml`: `world`, `min`, `max`, `blocks`, `interval-minutes` (`0` — bez timera), `reset-percent` (napełnić, gdy tyle wykopano).

<a id="more-features"></a>
## Podatek dochodowy, cele, polecenia, ubezpieczenie, pożyczki między graczami, ochrona przed multikontami, kody promo, Bedrock

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `income-tax.enabled` | `false` | Procent dochodu idzie do skarbca. |
| `income-tax.currency` | `""` | Waluta. |
| `income-tax.percent` | `5` | Procent. |
| `income-tax.min-income` | `0` | Mniejszy dochód nie jest opodatkowany. |
| `income-tax.types` | `[EARN, SELL, SIGN_SELL]` | Opodatkowany dochód: też `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, CASINO_WIN, HOUSE_WIN, INTEREST`. |
| `income-tax.disabled-maps` | `[]` | Tam bez podatku. |
| `server-goals.enabled` | `true` | Gracze zrzucają się razem: `/goal give <cel> <kwota>`; po osiągnięciu celu uruchamiają się twoje komendy. |
| `server-goals.command` / `aliases` | `goal` / `[goals, crowdfund]` | Komenda. |
| `server-goals.announce-from` | `1000` | Ogłaszać wpłaty od tej kwoty (`0` — nigdy). |
| `server-goals.goals.<id>` | `{}` | `name`, `currency`, `target`, `commands`. Albo utwórz w grze: `/goal create`. |
| `referrals.enabled` | `true` | Nowy gracz wpisuje `/referral <zapraszający>`; obaj dostają nagrodę po czasie gry. |
| `referrals.command` / `aliases` | `referral` / `[ref, invitedby]` | Komenda. |
| `referrals.currency` | `""` | Waluta. |
| `referrals.claim-within-minutes` | `60` | Nowy musi podać zapraszającego w tym czasie gry. |
| `referrals.required-minutes` | `120` | Czas gry przed wypłatą. |
| `referrals.reward-referrer` / `reward-invitee` | `500` / `250` | Nagrody. |
| `referrals.max-per-player` | `20` | Ile zaproszeń liczy się jednemu graczowi. |
| `referrals.block-same-ip` | `true` | Nie zaprosisz własnego multikonta. |
| `referrals.commands` | `[]` | Komendy (`%player%` — nowy, `%inviter%`). |
| `insurance.enabled` | `true` | `/insurance buy <dni>` — z ubezpieczeniem nie tracisz pieniędzy przy śmierci. |
| `insurance.command` / `aliases` | `insurance` / `[insure]` | Komenda. |
| `insurance.currency` | `""` | Waluta. |
| `insurance.price-per-day` | `100` | Cena. |
| `insurance.max-days` | `30` | Najdłuższe ubezpieczenie. |
| `insurance.cover-percent` | `100` | Jaką część straty pokrywa. |
| `player-loans.enabled` | `true` | `/lend <gracz> <kwota> <procent> <dni>` — pożyczki między graczami. |
| `player-loans.command` / `aliases` | `lend` / `[p2ploan]` | Komenda. |
| `player-loans.currency` | `""` | Waluta. |
| `player-loans.max-active-per-borrower` | `3` | Pożyczek naraz na dłużnika. |
| `player-loans.max-percent` / `max-days` | `30` / `14` | Granice oferty. |
| `player-loans.min-amount` / `max-amount` | `10` / `0` | Granice kwoty (`0` — brak). |
| `player-loans.overdue-blocks-transfers` | `true` | Zalegający dłużnicy nie mogą przesyłać pieniędzy, dopóki nie spłacą. |
| `alt-protection.enabled` | `true` | Sprawdza przelewy między graczami z tego samego IP. |
| `alt-protection.mode` | `notify` | `notify` — przepuścić i powiadomić adminów; `block` — odrzucić. |
| `alt-protection.remember-ips` | `5` | Ile ostatnich IP pamiętać na gracza. |
| `alt-protection.checks` | `[pay, trade, lend, referral]` | Co sprawdzać. Bez sprawdzania: `ibeconomy.alts.bypass`. |
| `promo-codes.enabled` | `true` | `/promo <kod>`. |
| `promo-codes.command` / `aliases` | `promo` / `[promocode]` | Komenda. |
| `promo-codes.codes.<KOD>` | `{}` | `amount`, `currency`, `uses` (`0` — bez limitu), `per-player`, `expires` (`RRRR-MM-DD`), `permission`, `commands`. |
| `bedrock-menus.enabled` | `true` | Gracze Bedrock (Geyser + Floodgate) widzą formularze zamiast menu-skrzyń. |
| `bedrock-menus.max-buttons` | `54` | Przycisków w formularzu. |

<a id="top-rewards"></a>
## Nagrody za top

Nagrody dla najlepszych graczy okresu, osobno na każdej mapie.

Pliki: `holograms/top-rewards.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `top-rewards.enabled` | `true` | Wł./wył. |
| `top-rewards.command` / `aliases` | `toprewards` / `[topprizes]` | Komenda. |
| `top-rewards.currency` | `""` | Waluta. |
| `top-rewards.by` | `earned` | `earned` — kto najwięcej zarobił w okresie (przelewy się nie liczą); `balance` — kto ma najwięcej na końcu. |
| `top-rewards.from-treasury` | `true` | Nagrody ze skarbca; gdy brakuje, nagroda maleje (`/treasury add`). `false` — nowe pieniądze. |
| `top-rewards.maps` / `skip-maps` | `[]` / `[hub]` | Które mapy (pusto — wszystkie) / które pominąć. |
| `top-rewards.broadcast` / `discord` | `true` | Ogłaszać zwycięzców. |
| `periods.<nazwa>.enabled` | `true` | Okres wł./wył. (`week`, `month` lub własny). |
| `periods.<nazwa>.days` | `7` / `30` | Długość. |
| `periods.<nazwa>.rewards` | `[5000, 3000, 1000]` / `[15000, 9000, 3000]` | Nagroda za 1., 2., 3.... miejsce. |
| `periods.<nazwa>.commands` | `[]` | Komendy za miejsca: lista na miejsce, `%player%`, `%place%`. |

<a id="block-privates"></a>
## Działki z bloków

Gracz stawia blok działki i wokół pojawia się region WorldGuard (wymaga WorldGuard 7). Każda mapa ma swoje ustawienia w `maps`. Komendy: `/privat`, `/phome`.

Pliki: `land/private-blocks.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `private-blocks.enabled` | `true` | Wł./wył. |
| `private-blocks.command` / `aliases` | `privat` / `[privates]` | Komenda. |
| `private-blocks.home-command-enabled` | `true` | `/phome` wł./wył. |
| `private-blocks.home-command` / `home-aliases` | `phome` / `[privathome]` | Komenda teleportu. |
| `private-blocks.cleanup.command-days` | `180` | 1.4.4: `/privat cleanup` bez dni. |
| `private-blocks.cleanup.auto` | `false` | 1.4.4: raz dziennie usuwać działki graczy nieobecnych `auto-days` dni. |
| `private-blocks.cleanup.auto-days` | `365` | Termin automatycznego czyszczenia (rok). [Jak to działa](GUIDE.pl.md#privat-cleanup). |
| `maps.<mapa>` | `anarchy`, `survival` | Mapa działek, dowolna nazwa. Skopiuj blok, żeby dodać kolejną. |

### Jak działają `size` i `height`

Blok działki to środek. Region sięga tyle samo bloków w każdą stronę:

- **Szerokość i długość** — `size`. Sam blok plus `(size − 1) / 2` bloków w każdą stronę: `size: 5` to 2 + 1 + 2 = 5 bloków. Używaj nieparzystych rozmiarów (5, 7, 11...), żeby blok stał dokładnie pośrodku.
- **Wysokość** — `height` bloków **w dół** od bloku, warstwa samego bloku i `height` bloków **w górę**. Cała wysokość = `height` + 1 + `height`.
- **Sześcian** (anarchia) wymaga `height = (size − 1) / 2`:

| Rodzaj | `size` | `height` | Dół + blok + góra | Region |
|---|---|---|---|---|
| żelazo | 5 | 2 | 2 + 1 + 2 = 5 | 5×5×5 |
| złoto | 7 | 3 | 3 + 1 + 3 = 7 | 7×7×7 |
| diament | 11 | 5 | 5 + 1 + 5 = 11 | 11×11×11 |
| szmaragd | 15 | 7 | 7 + 1 + 7 = 15 | 15×15×15 |
| netheryt | 71 | 35 | 35 + 1 + 35 = 71 | 71×71×71 |

- **`height: 0`** — cała wysokość świata, od skały macierzystej do nieba (domyślnie na survivalu). Działka nigdy nie jest wyższa niż świat.
- Można zrobić dowolny kształt: `size: 11, height: 10` to 11×11 i 21 bloków wysokości.
- Nowe `height` lub `size` działają tylko dla działek postawionych po zmianie; postawione zachowują swój rozmiar.
- 1.2.2 jednorazowo zamieniło rodzaje anarchii z `height: 0` w sześciany. Dalej wartości należą do ciebie.

Ustawienia w każdej mapie (wartość anarchii / wartość survivalu):

Pliki: `land/private-blocks.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `enabled` | `true` / `true` | Mapa wł./wył. |
| `worlds` | `[anarchy]` / `[survival]` | Światy mapy, nazwy jak w folderze serwera (nether i end to osobne światy). Gdzie indziej blok jest zwykły. |
| `source` | `any` | `any` — każdy taki blok staje się działką (wycraftowany, wykopany); `item` — tylko bloki z `/privat give` lub `/privat shop`. |
| `sneak-places-normal-block` | `true` | Ze Shiftem stawia się zwykły blok. |
| `limit` | `3` | Działek na gracza na mapie. Więcej: `ibeconomy.privat.limit.<n>` albo `ibeconomy.privat.unlimited`. |
| `max-members` | `10` | Graczy na działkę (`/privat add`). |
| `priority` | `10` | Priorytet regionu. Daj spawnowi i hubowi 10+, a działki nigdy na nie nie wejdą. |
| `allow-inside-lower-priority` | `true` | Działka może stać w większych strefach z niższym priorytetem; tam rządzą jej zasady. |
| `currency` | `""` | Waluta sklepu, napraw i tarczy. |
| `flags` | `pvp: allow` / `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` | Flagi WorldGuard każdej nowej działki. Działa dowolna flaga (`use: deny`, `greeting: "tekst"`). |
| `types.<rodzaj>.block` | `IRON_BLOCK`... | Blok, który staje się działką. Dodaj własne rodzaje. |
| `types.<rodzaj>.name` | `""` | Nazwa dla graczy (pusto — `privat-type-<rodzaj>` z `lang/`). |
| `types.<rodzaj>.size` | `5 / 7 / 11 / 15 / 71` | Szerokość i długość. |
| `types.<rodzaj>.height` | anarchia `2 / 3 / 5 / 7 / 35`, survival `0` | `0` — cała wysokość świata. `N` — N bloków w górę i N w dół, patrz wyżej. Nowa wysokość — tylko dla nowych działek. |
| `types.<rodzaj>.durability` / `max-durability` | `1 / 3` ... `5 / 8` | Życia na start / po ulepszeniach. |
| `types.<rodzaj>.price` | `500 / 1500 / 5000 / 15000`, netherite `20` | Cena w `/privat shop`. `0` — nie jest sprzedawany. Nowy serwer: żelazo, złoto, diament, szmaragd. Po aktualizacji: `0`. |
| `shop.title / rows / frame / fill` | `"" / 3 / GRAY_STAINED_GLASS_PANE / ""` | Wygląd okna sklepu: tytuł, rzędy (`0` — ile trzeba), szkło ramki i wypełnienia. Miejsce bloku — `types.<rodzaj>.slot`. |
| `private-blocks.choose.title / frame / fill` | `"" / GRAY_STAINED_GLASS_PANE / ""` | Okno wyboru mapy w hubie: tytuł (puste — zwykły), szkło ramki i wypełnienia. `shop.frame` map go nie zmienia. |
| `shop.group` | `""` | Mapy z tym samym słowem są pod jednym przyciskiem przy wyborze mapy. Puste — samo: `anarchy1`, `anarchy2` → anarchy. |
| `types.<rodzaj>.repair-price` / `upgrade-price` | `500 / 5000` ... | Naprawa za punkt / ulepszenie za poziom. |
| `types.<rodzaj>.hidden` | — | `true` — rodzaj jest ukryty od początku. |
| `types.<rodzaj>.source` | `""`, netherite `item` | Skąd jest blok: `any` — także wytworzony, `item` — tylko kupiony lub wydany; puste — jak `source` mapy. |
| `types.<rodzaj>.currency` | `""`, netherite `rubies` | Waluta ceny w `/privat shop` (`rubies` — rubiny); puste — jak `currency` mapy. |
| `damaged-by` | anarchia `[TNT, CREEPER, END_CRYSTAL, WITHER, ...]`, survival `[]` | Co odbiera wytrzymałość. `[]` — działki wieczne: bez serduszek, bez naprawy i ulepszeń w menu. |
| `damage-radius` | `4.0` | Wybuch bliżej niż to odbiera 1. Przy 0 blok znika, a działka jest usuwana. |
| `damage-when-cancelled` | `true` | Odbierać wytrzymałość, nawet gdy flaga WorldGuard anulowała wybuch. |
| `explosions-break-blocks` | `true` / `false` | TNT niszczy bloki w cudzej działce (rajdy). |
| `raid.seconds` | `120` | Tryb rajdu po trafieniu: nie można usunąć, naprawić ani włączyć tarczy. |
| `raid.notify` | `true` / `false` | Napis, dźwięk i wiadomość dla właściciela i członków. |
| `repair-delay-minutes` | `10` | Naprawa dopiero po tym czasie od ostatniego wybuchu. |
| `shield.enabled` | `true` / `false` | Płatna tarcza anty-rajd: wybuchy nic nie robią. |
| `shield.currency / price-per-hour / max-hours / cooldown-hours / options` | `"" / 2000 / 12 / 24 / [1, 3, 6, 12]` | Waluta, cena, najdłuższa tarcza, przerwa między tarczami, opcje w menu. |
| `hide.enabled` | `true` / `false` | Ukryta działka: hologram widzą tylko członkowie. |
| `hide.currency` / `price` | `rubies` / `100` | Jej cena. |
| `effects.enabled` | `true` | Efekty dla członków w ich działce. |
| `effects.minutes` | `60` | Jak długo trwa kupiony efekt. |
| `effects.list.<efekt>` | `invisibility, resistance, haste, speed, regeneration, night_vision` | `price`, `currency` (`""` — pieniądze, `rubies`), `level`, `types` (pusto — wszystkie rodzaje), `icon`. |
| `enter-leave-message` | `chat` | Wiadomość przy wejściu do swojej działki i wyjściu: `chat`, `actionbar`, `off`. |
| `hologram.enabled` | `true` | Hologram nad blokiem. |
| `hologram.lines` | `[type, owner, size, durability, shield, id]` / `[type, owner, size, id]` | Linie: `type, owner, size, durability` (serduszka), `shield`, `id`. Wytrzymałość i tarcza pojawiają się tylko tam, gdzie mapa je ma. Bez `lines` — automatycznie. |
| `hologram.height` | `1.3` | Wysokość nad blokiem. |
| `hologram.view-range` | `0.5` | Zasięg widzenia (`1.0` ≈ 64 bloki). |
| `hologram.owner-toggle` | `true` | `/privat holo off` — usuń lub przywróć napis nad swoim blokiem. |
| `border-seconds` | `5` | Granica z cząsteczek po postawieniu. |
| `lightning-on-place` | `false` | Nieszkodliwy piorun przy postawieniu. |
| `sounds.create` / `raid` | `block.beacon.activate` / `entity.wither.spawn` | Dźwięki. |
| `home.enabled` | `true` | `/phome [n]`. |
| `home.members` | `true` | Członkowie też mogą się teleportować. |
| `home.from-worlds` | `[]` | Skąd można (pusto — zewsząd). |
| `home.warmup-seconds` | `5` | Stać bez ruchu przed teleportem (admini — od razu). |
| `home.cooldown-seconds` | `60` | Przerwa między teleportami. |
| `shop.enabled` | `true` | `/privat shop` — kupić bloki działek. |
| `shop.worlds` | `[]` | Gdzie jeszcze się otwiera (np. hub). |
| `shop.pay-map` | `""` | Pieniędzmi której mapy (pusto — mapy, gdzie stoi gracz). |

<a id="traders"></a>
## Handlarze (NPC)

Własni handlarze bez innych pluginów: `/ibtrader create <id> [szablon|mob]`. Handlarze i towary zapisują się w `shops/traders.yml` — tam opisano każde ustawienie towaru (`buy`, `sell`, `amount`, `stock`, `restock-minutes`, `daily-limit`, `permission`, `commands`, `price-drop-percent`...). Szablony leżą w `shops/traders-templates.yml`: nazwy i podpisy to tam klucze typu `{t:trader-preset-farmer}`, wyświetlane w języku serwera (`language`), więc po zmianie języka handlarze tłumaczą się sami. Od 1.3.1 stary `shops/traders.yml` dzieli się sam przy starcie: postawieni handlarze zostają, własne i zmienione szablony trafiają do `shops/traders-templates.yml`, kopia zostaje jako `shops/traders.yml.1.3.0.bak`.

Pliki: `shops/traders-settings.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `traders.enabled` | `true` | Wł./wył. |
| `traders.command` / `aliases` | `ibtrader` / `[ibnpc, traders]` | Komenda admina. |
| `traders.look-at-players` | `true` | Nowi handlarze odwracają się do najbliższego gracza. |
| `traders.remote-permission` | `""` | **Z menu — dla wszystkich (1.5.4).** Każdy gracz otwiera handlarza przyciskiem menu (`trader:ore-buyer`) bez podchodzenia do NPC. Tylko dla rang? Wpisz w `shops/traders-settings.yml`: `traders.remote-permission: "ibeconomy.trader.remote"` (jeden sklep: `ibeconomy.trader.remote.ore-buyer`) i nadaj grupie. Lewy klik kupuje, prawy sprzedaje. |
| `traders.animations` | `true` | Animowana nazwa nad głową. |
| `traders.name-animation` | `"shimmer,#FFD36E,#FFFFFF,bold"` | Animacja nazwy (`none` — nieruchoma). |
| `traders.label-background` | `"#90101018"` | Tło nazwy (`#AARRGGBB`, `none`). |
| `traders.label-template` | `trader` | 1.4.1: szablon hologramu dla napisu nad handlarzami (`holograms/holograms-templates.yml`): linie, szerokość, tło, rozmiar, ramka, linie osobiste. Własny handlarza: `/ibtrader set <id> label <szablon>`. `""` — prosty napis (dwa ustawienia wyżej). |
| `traders.buy-to-treasury` | `true` | Pieniądze z zakupów idą do skarbca. |
| `traders.sell-from-treasury` | `false` | `true` — skarbiec płaci za skup (brak pieniędzy — brak transakcji); `false` — nowe pieniądze, jak `/sell`. |

Uprawnienia: `ibeconomy.trader.admin` (OP) — `/ibtrader`; `ibeconomy.trader.use` (wszyscy) — handel. W historii i statystykach operacje to `TRADER_BUY` / `TRADER_SELL`.

<a id="cases"></a>
## Skrzynie

Własne skrzynie bez innych pluginów: `/ibcase create <id> <szablon>` zamienia blok, na który patrzysz, w skrzynię. Postawione skrzynie zapisują się w `cases/cases.yml`; szablony w `cases/cases-templates.yml`: zawartość (`rewards` z `weight`, `rarity`, `item`, `money`, `rank` + `time`, `key`, `totem`, `xp`, `commands`), cena (`price`, `currency`), `key`, `free-every-hours`, `daily-limit`, `pity` oraz sekcje `rarities`, `ranks` (grupy LuckPerms z `weight`) i magiczne `totems`. Nazwy `{t:key}` wyświetlają się w języku serwera (`language`). Klucze: `/ibcase givekey <gracz> <szablon> [ilość] [virtual|item]`.

Pliki: `cases/cases-settings.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `cases.enabled` | `true` | Wł./wył. |
| `cases.disabled-maps` | `[hub]` | Mapy, dla których skrzynki nie działają. Skrzynka z mapą (`/ibcase create <id> <szablon> <mapa>`) płaci na tę mapę nawet w hubie. |
| `cases.command` / `aliases` | `ibcase` / `[cases, crates]` | Komenda. |
| `cases.animation` | `circle` | Na bloku: `circle` (domyślnie) · `spin` · `beam` · `quad` · `roulette` · `wheel` · `blind` — zob. [poradnik](GUIDE.pl.md#case-animations). |
| `cases.menu-animation` | `roulette` | Bez bloku (hologram, NPC, `/ibe open`): `roulette` (domyślnie) · `wheel` · `blind` · `quad`. |
| `cases.lower-rank` | `reroll` | Wypadła ranga, którą gracz już ma, lub niższa: `reroll` — inna nagroda; `compensate` — zwrot klucza lub pieniędzy. |
| `cases.show-chances` | `true` | Procenty w menu. |
| `cases.broadcast` / `discord` | `true` / `true` | Ogłaszać nagrody rzadkości z `broadcast: true` na czacie / w Discordzie. |
| `cases.command-open` | `false` | Gracze mogą otworzyć menu każdej skrzyni komendą `/ibcase open <szablon>`. |
| `cases.hologram` / `animations` | `true` / `true` | Napis nad blokiem / jego animacja. |
| `cases.fireworks` | `true` | Fajerwerki przy epickich i legendarnych nagrodach. |
| `cases.name-animation` | `"gradient,#FFB347,#FF5E62,bold"` | Animacja nazwy (`none` — bez niej). |
| `cases.label-background` | `"#90101018"` | Tło hologramu (`#AARRGGBB`). |
| `cases.hologram-height` / `icon-height` / `view-distance` | `1.15` / `0.45` / `48` | Wysokości nad blokiem i z jakiej odległości widać hologram. |
| `cases.key-item` | `TRIPWIRE_HOOK` | Jak wygląda klucz-przedmiot. |
| `cases.history-size` | `20` | Ile ostatnich nagród pamięta `/ibcase history`. |
| `cases.above` | `none` | Nad skrzynką: `none` (tylko napis) · `key` · `preview` (nagrody po kolei). |
| `cases.effect` / `effect-color` | `ring` / `""` | Cząsteczki wokół skrzynki: `helix` · `ring` · `vortex` · `beacon` · `sparkle` · `flame` · `none`; kolor `#RRGGBB`. |

`animation`, `menu-animation` to wartości domyślne; `animation`, `effect`, `effect-color`, `above` i `hologram` można ustawić każdej skrzynce w `cases/cases-templates.yml` — linia skrzynki wygrywa.

**Własne nagrody mapy (1.5.0):** `maps` wewnątrz skrzyni w `cases/cases-templates.yml`. `maps: {}` — wszędzie wspólne nagrody. Nazwa mapy to grupa z `world-groups`, jej krótka nazwa lub nazwa świata; o nieznanej nazwie ostrzeże konsola. Komendami: `/ibcase template map donate here copy|empty|reset` i `/ibcase addprize`. → [Jedna skrzynia, własne nagrody na każdej mapie (1.5.0)](GUIDE.pl.md#case-maps)

Uprawnienia: `ibeconomy.case.admin` (OP) — tworzenie skrzyń, klucze i totemy; `ibeconomy.case.use` (wszyscy) — otwieranie. Operacje pieniężne w historii: `CASE_OPEN` / `CASE_WIN` / `CASE_REFUND`. Placeholdery: `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` (+ `_<szablon>`), `%ibeco_cases_opened%`.

<a id="currency-files"></a>
## Pliki walut

Każdy plik w `currencies/` to jedna waluta; nazwa pliku to jej id (`dollars`, `rubies`). Skopiuj plik, żeby dodać walutę.

| Ustawienie | Domyślnie (dollars / rubies) | Co robi |
|---|---|---|
| `primary` | `true` / `false` | Główna waluta (Vault, sklepy, prace). Dokładnie jedna. |
| `enabled` | `true` | Wł./wył. |
| `name` / `name-plural` | `Dollar / Dollars`, `Ruby / Rubies` | Nazwy. |
| `symbol` | `$` / `♦` | Symbol. |
| `format` | `{amount}{symbol}` / `{amount} {symbol}` | Jak wyglądają kwoty. |
| `decimals` | `2` / `0` | Miejsca po przecinku. |
| `icon` | `GOLD_INGOT` / `EMERALD` | Przedmiot w menu. |
| `per-world-group` | `true` / `false` | `true` — własne saldo na każdej mapie; `false` — jedno na serwer. |
| `starting-balance` | `500` / `0` | Pieniądze nowego gracza. |
| `starting-balance-per-group` | `{}` | Na mapę: `hub_group: 0` (albo `/ibe startbalance`). |
| `max-balance` | `-1` | Maksimum (`-1` — brak). |
| `allow-negative` / `min-balance` | `false` / `0` | Czy wolno na minus i jak nisko. |
| `pay.enabled` | `true` | Można przelewać przez `/pay`. |
| `pay.tax-percent` | `0` | Podatek od przelewu. |
| `pay.minimum` | `1` | Najmniejszy przelew. |
| `pay.cooldown-seconds` | `0` / `5` | Przerwa między przelewami. |
| `protected-from-wipes` | `false` / `true` | Wipe wymaga `--force`. |
| `permission` | `""` | Kto ją widzi i używa (pusto — wszyscy). |
| `command.name` / `aliases` | `""` / `rubies [ruby]` | Własna komenda: `/rubies give|take|set`. |
| `show-in-top` | `true` | Pokazywana w `/baltop`. |

<a id="casino"></a>
## Kasyno

Dziewięć gier i menu `/casino` — [jak działają](GUIDE.pl.md#casino). Domyślnie wyłączone. `<gra>` — `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`.

Pliki: `game/casino.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `casino.enabled` | `true` | Wł./wył. całego kasyna (hazard). |
| `casino.command` / `aliases` | `casino` / `[]` | Komenda menu. |
| `casino.allow-extra-currencies` | `false` | Można stawiać rubiny i inne dodatkowe waluty (`false` — tylko główna, cokolwiek jest w `currency`). |
| `casino.daily-loss-limit` | `0` | Ile gracz może przegrać dziennie we wszystkich grach razem; `0` — bez limitu. |
| `casino.broadcast-win` | `10000` | Ogłaszaj na czacie wygrane powyżej tej kwoty; `0` — nigdy. |
| `casino.block-alts` | `true` | Bez gry przeciw własnemu multikontu (to samo IP). |
| `casino.disabled-maps` | `[hub]` | Mapy, za które nie można grać, np. `[hub]`. Hologram, przycisk, NPC lub automat z mapą gra za swoją mapę nawet w hubie. |
| `casino.<gra>.enabled` | `true` | Wł./wył. jednej gry. |
| `casino.<gra>.command` / `aliases` | — | Komenda gry (`/coinflip` `[cf]`, `/jackpot` `[jp]`, `/rps`, `/crash`, `/roulette`, `/mines`, `/tower`, `/slots`, `/blackjack` `[bj]`). |
| `casino.<gra>.currency` | `""` | Waluta; `""` — główna. |
| `casino.<gra>.min` / `max` | `10` / `100000` · `50000` · `10000` | Limity stawek (gry między graczami 100000, przeciw serwerowi 50000, automaty 10000). |
| `casino.<gra>.daily-plays` | `10` · `0` | Gier dziennie na gracza: przeciw serwerowi `10`, między graczami `0`; `0` — bez limitu. `ibeconomy.casino.unlimited` go pomija. |
| `casino.<gra>.quick-bets` | `[100, 1000, 5000, 10000]` | Przyciski stawek w menu gry. |
| `casino.coinflip\|jackpot\|rps.fee-percent` | `5` | Opłata z puli graczy do skarbca, %. |
| `casino.coinflip.max-open` / `expire-minutes` | `3` / `10` | Otwarte zakłady na gracza na tablicy · jak długo czekają. |
| `casino.coinflip.expire-seconds` | `60` | Jak długo czeka bezpośrednie wyzwanie. |
| `casino.coinflip.broadcast-bet` | `10000` | Ogłaszaj na czacie zakłady powyżej tej kwoty; `0` — nigdy. |
| `casino.jackpot.duration-seconds` / `wait-minutes` / `max-players` | `60` / `5` / `20` | Długość rundy po drugim graczu · zwrot, gdy nikt nie dołączy · graczy w rundzie. |
| `casino.rps.expire-seconds` / `pick-seconds` | `60` / `20` | Jak długo czeka wyzwanie · czas na wybór. |
| `casino.crash\|mines\|tower.house-edge` | `10` | Przewaga serwera, %. |
| `casino.crash.betting-seconds` / `speed` / `max-multiplier` | `10` / `0.08` / `50` | Czas zakładów · tempo wzrostu mnożnika · najwyższy punkt. |
| `casino.roulette.round-seconds` | `30` | Czas między obrotami. |
| `casino.roulette.payout-red` / `payout-black` / `payout-green` | `2` / `2` / `14` | Wypłaty (× stawka) za czerwone, czarne, zielone. |
| `casino.mines.default-mines` | `3` | Miny, gdy podano tylko kwotę. |
| `casino.tower.default-mode` | `medium` | `easy` (4 płytki) · `medium` (3) · `hard` (2). |
| `casino.slots.play-by-command` | `false` | `/slots` otwiera automaty wszędzie (bez automatu). |
| `casino.slots.symbols` | 6 symboli | Symbole: `item`, `weight` (jak często), `pay3` (trzy takie same, × stawka), `pay2` (para). Menu automatów pokazuje % zwrotu. |

Także: `treasury.collect.casino` (`true`) — opłata jackpota i KPN trafia do skarbca (dla monety `treasury.collect.coinflip`). Typy w historii: `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND`, `HOUSE_BET`, `HOUSE_WIN`. Automaty są zapisane w `casino-slots.yml`. Uprawnienia: `ibeconomy.casino`, `ibeconomy.casino.<gra>`, `ibeconomy.casino.admin`, `ibeconomy.casino.unlimited`.

<a id="auction"></a>
## Aukcja i poczta

`/ah` i `/ibmail` — [jak to działa](GUIDE.pl.md#auction). Każda mapa ma własną aukcję.

Pliki: `shops/auction.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `auction.enabled` | `true` | Wł./wył. |
| `auction.command` / `aliases` | `ah` / `[auction]` | Komenda aukcji. |
| `auction.mail-command` / `mail-aliases` | `mail` / `[parcels]` | Komenda poczty. |
| `auction.disabled-maps` | `[hub]` | Tu aukcja się nie otwiera; gracz widzi, gdzie działa. Poczta działa wszędzie. |
| `auction.currencies` | `[dollars]` | Waluty sprzedaży; pierwsza, gdy żadnej nie podano. |
| `auction.duration-hours` / `bid-duration-hours` | `48` / `24` | Ile trwa oferta ze stałą ceną · licytacja. |
| `auction.bid-step-percent` | `5` | Kolejna oferta jest wyższa co najmniej o tyle %. |
| `auction.anti-snipe-seconds` | `60` | Oferta w ostatnich sekundach przedłuża o ten czas. |
| `auction.listing-fee-percent` | `0` | Opłata za wystawienie i zmianę ceny, % ceny, do skarbca. |
| `auction.tax` | `default: 5`, VIP 4 … Ultra 1 | Podatek od sprzedaży % według uprawnień; liczy się najmniejszy. Każde uprawnienie i grupa. |
| `auction.limits` | `default: 5`, VIP 7 … Ultra 20 | Ofert naraz według uprawnień; liczy się największy. |
| `auction.price-limits.<waluta>.min` / `max` | `1` / `0` | Granice ceny; `0` — bez limitu. |
| `auction.blacklist` | bedrock, bariera, bloki poleceń, spawner… | Czego nie można sprzedać ani wysłać. |
| `auction.parcels` | `true` | `/ibmail send`. |
| `auction.mail-own-command` | `ibmail` | nasza poczta pod własną nazwą: `/mail` często zajmują CMI i EssentialsX, a `/ibmail` jest zawsze nasza; używają jej wiadomości pluginu. `""` — niepotrzebna (1.5.8) |
| `auction.announce` / `announce-from` | `false` / `1000` | Ogłaszać nowe oferty od tej ceny na ich mapie. |

Też: `treasury.collect.auction` (`true`) — podatek i opłaty idą do skarbca mapy. Oferty i poczta są w `auction-data.yml`. Historia: `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`. Uprawnienia: `ibeconomy.auction`, `ibeconomy.auction.admin`.

<a id="quests"></a>
## Zadania

`/quests` — [jak to działa](GUIDE.pl.md#quests).

Pliki: `game/quests.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `quests.enabled` | `true` | Wł./wył. |
| `quests.command` / `aliases` | `quests` / `[tasks]` | Komenda. |
| `quests.disabled-maps` | `[hub]` | Tu zadania się nie liczą. |
| `quests.maps` | `[]` | Mapy z własnymi zadaniami i postępem; pusto — wszystkie oprócz `disabled-maps`. |
| `quests.currency` | `""` | Waluta nagród; `""` — główna. |
| `quests.daily-count` / `weekly-count` | `3` / `2` | Zadań na dzień · na tydzień. |
| `quests.pool.<id>.period` | `daily` | `daily` lub `weekly`. |
| `quests.pool.<id>.type` | — | `sell-money`, `sell-items`, `mine`, `kill`, `case-open`, `auction-sell`, `auction-buy`, `casino-play`, `casino-win`, `daily`; 1.5.7: `chop`, `auction-lot`, `helper`, `job-join`, `clan-join`, `privat-place`, `shop-buy`, `kit`, `menu`, `bank`, `pay`, `order`, `realty`, `map-visit`. |
| `quests.pool.<id>.filter` | `""` | Materiał, mob, skrzynka lub gra (wystarczy część nazwy: `DIAMOND`). |
| `quests.pool.<id>.target` | — | Ile trzeba. |
| `quests.pool.<id>.name` / `icon` | — | Nazwa (działa `{t:klucz}`) · ikona. |
| `quests.pool.<id>.maps` | `[]` | Tylko te mapy; pusto — każda. |
| `quests.pool.<id>.reward` | — | `money`, `currency`, `xp` (przepustka), `commands`. |

<a id="season-pass"></a>
## Przepustka sezonowa

`/pass` — [jak to działa](GUIDE.pl.md#season-pass).

Pliki: `game/pass.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `pass.enabled` | `true` | Wł./wył. |
| `pass.command` / `aliases` | `pass` / `[battlepass]` | Komenda. |
| `pass.reset` | `monthly` | Nowy sezon: `monthly`, `weekly`, `never`. |
| `pass.mode` | `per-map` | `per-map` — własna przepustka na każdej mapie; `server` — jedna na serwer, pieniądze na wybraną mapę. |
| `pass.maps` / `disabled-maps` | `[]` / `[hub]` | Mapy z przepustką (per-map); pusto — wszystkie oprócz `disabled-maps`. |
| `pass.map-levels.<mapa>` | `{}` | Własne poziomy i nagrody dla mapy (inaczej `levels`). |
| `pass.xp-per-level` | `100` | XP na poziom. |
| `pass.premium-permission` / `premium-name` | `group.vip` / `VIP` | Kto ma gałąź premium · jak nazywa się w menu. |
| `pass.levels.<n>.free` / `premium` | 10 poziomów | Nagroda: `money`, `currency`, `commands`, `text`, `icon`. |

<a id="economy-events"></a>
## Wydarzenia ekonomiczne

[Jak to działa](GUIDE.pl.md#economy-events).

Pliki: `economy/economy-events.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `economy-events.enabled` | `true` | Wł./wył. wszystkich wydarzeń. |
| `economy-events.announce` | `true` | Ogłaszać początek i koniec na czacie. |
| `economy-events.click` | `chat` | `/events` i klik w hologram: `chat` — lista na czacie, `menu` — menu. |
| `economy-events.command` / `aliases` | `events` / `[ecoevents]` | Komenda listy wydarzeń. |
| `economy-events.list.<id>.enabled` | `false` (przykłady) | Wł./wył. jednego wydarzenia. |
| `economy-events.list.<id>.name` | — | Nazwa (działa `{t:klucz}`). |
| `economy-events.list.<id>.days` | `[]` | `MON`…`SUN`; pusto — codziennie. |
| `economy-events.list.<id>.from` / `to` | `"00:00"` / `"23:59"` | Czas (serwera); może przechodzić przez północ. |
| `economy-events.list.<id>.earnings-multiplier` | `1` | Pieniądze za moby i rudę ×N. |
| `economy-events.list.<id>.sell-multiplier` | `1` | Ceny `/sell` ×N. |
| `economy-events.list.<id>.quest-xp-multiplier` | `1` | XP przepustki za zadania ×N. |
| `economy-events.list.<id>.shop-discount` | `0` | Zniżka w sklepie donacji, %. |
| `economy-events.list.<id>.casino-edge-minus` | `0` | Obniżyć przewagę kasyna o tyle %. |
| `economy-events.list.<id>.maps` | `[]` | Tylko te mapy; pusto — wszystkie. |

<a id="main-menu"></a>
## Menu główne

[Jak to wygląda](GUIDE.pl.md#main-menu).

Pliki: `interface/menu.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `menu.enabled` | `true` | Wł./wył. |
| `menu.command` / `aliases` | `ibmenu` / `[]` | Komenda. |
| `menu.style` | `chest` | `auto` — okno dialogowe Minecrafta na serwerze i kliencie 1.21.6+, skrzynia dla pozostałych; `dialog` — zawsze próbuj okna; `chest` — zawsze skrzynia (domyślnie od 1.5.5, zwykła skrzynia dla wszystkich). |
| `menu.columns` | `2` | Przycisków w rzędzie okna (1-4). |
| `menu.button-width` | `150` | Szerokość przycisku w oknie. |
| `menu.hide-unavailable` | `true` | Ukrywaj przyciski wyłączonych funkcji. |
| `menu.home-button` | `true` | „Wstecz” na dole okien: do poprzedniego okna; `false` — bez przycisku |
| `menu.home-menu` | `hub` | Własne menu „główne” z `menus/` (nazwa pliku bez `.yml`) dla map bez własnego menu (`hand-item: true`). `hub` — menu huba (domyślnie), `""` — menu ekonomii |
| `menu.one-world-preview` | `true` | Nowy serwer z jednym światem, mapy nieustawione: menu, sklepy, zestawy, magazyn i kowal map Anarchii i Survivalu otwierają się do obejrzenia, a czat pisze, co ustawić. Wyłączy się samo, gdy twój świat jest w `maps` menu mapy. `false` — nigdy nie otwierać |
| `menu.hub-world` / `menu.hub-use-command` | `hub` / `true` | Świat dla `[action] hub`, gdy nie ma komendy `/hub` (wielkość liter bez znaczenia). `hub-use-command: false` — zawsze do tego świata. 1.4.5. |
| `menu.windows` | `true` | 1.5.7: `/termdeposit`, `/exchange`, `/loan`, `/lottery` i inne bez słów otwierają [okno z przyciskami](GUIDE.pl.md#windows). `false` – odpowiadają na czacie jak dawniej. Komendy ze słowami działają zawsze |
| `menu.dialog-screens` | `true` | Okna także dla funkcji (1.21.6+): bank, lokaty, wymiana, loteria, ubezpieczenie, nagrody, wspólne konta, cele, nagroda dzienna, top. `false` — stare skrzynie i czat. |
| `menu.clan-dialogs` | `true` | Klany: kwoty, nazwa, tag i opis wpisuje się w oknie (1.21.6+). `false` — na czacie. Same menu klanów to zawsze skrzynie. |
| `menu.extra-lines` | `[]` | Własne linie pod saldem (kolory `&`, PlaceholderAPI). |
| `menu.buttons.<id>.action` | id przycisku | Akcja kliknięcia jak `click` hologramów: `bank`, `deposits`, `pay`, `history`, `shop`, `auction`, `quests`, `pass`, `casino:menu`, `top`, `daily`, `mail`, `realty`, `privat-shop`, `clan`, `exchange`, `bounty`, `lottery`, `trader:<id>`, `case:<szablon>`... |
| `menu.buttons.<id>.command` | — | Komenda gracza zamiast akcji; `{player}`, `{amount}`, `{text}` pochodzą z `inputs`. |
| `menu.buttons.<id>.inputs` | `[]` | Pola okna (`player`, `amount`, `text`). W skrzyni komenda trafia do linii czatu. |
| `menu.buttons.<id>.icon` / `color` / `title` / `symbol` / `permission` | — | Przedmiot w skrzyni, kolor nazwy, własna nazwa (puste — z lang), uprawnienie (bez uprawnienia — brak przycisku). `symbol` — znak przed nazwą (`""` — brak). |
| `menu.admin.enabled` / `permission` | `true` / `ibeconomy.menu.admin` | Sekcja admina (`/ibmenu admin`). |
| `menu.admin.buttons.<id>` | players, give, take, set, history, treasury, holograms, traders, backup, update, reload | Te same pola co przyciski; każdy ma własne uprawnienie. |

<a id="custom-menus"></a>
## Własne menu (1.4.5)

[Jak to wygląda](GUIDE.pl.md#custom-menus).

Pliki: `interface/custom-menus.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `custom-menus.enabled` | `true` | Wł./wył. |
| `custom-menus.command / aliases` | `ibmenus / [cmenu]` | Komenda: open, list, reload. |
| `custom-menus.folder` | `menus` | Folder plików menu w plugins/IBEconomy. |
| `custom-menus.buy-sound / sell-sound` | `ENTITY_EXPERIENCE_ORB_PICKUP` | Dźwięk po kupnie / sprzedaży. |
| `custom-menus.dynamic-prices.enabled` | `false` | Pływające ceny towarów shop:. |
| `custom-menus.dynamic-prices.step / change-percent` | `64 / 5` | Co step kupionych/sprzedanych sztuk cena zmienia się o change-percent %. |
| `custom-menus.dynamic-prices.min-percent / max-percent` | `50 / 200` | Granice ceny w % ceny bazowej. |
| `custom-menus.dynamic-prices.recover-percent-per-hour` | `10` | Jak szybko cena wraca do normy. |
| `custom-menus.dynamic-prices.per-map` | `true` | Każda mapa ma swoją cenę. |

<a id="jobs"></a>
## Prace (1.4.5)

[Jak to wygląda](GUIDE.pl.md#jobs).

Pliki: `game/jobs.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `jobs.enabled / command / aliases` | `true / jobs / [job]` | Wł./wył. i komenda. |
| `jobs.currency` | `""` | Waluta płacy (puste — główna, z mapy). |
| `jobs.max-jobs / max-jobs-permissions` | `1 / {ibeconomy.jobs.vip: 2}` | Prac naraz; więcej przez uprawnienie. |
| `jobs.rejoin-cooldown-minutes / keep-level` | `30 / true` | Przerwa po odejściu; poziom zostaje. |
| `jobs.max-level / level-bonus-percent` | `50 / 5` | Maks. poziom; +% płacy na poziom. |
| `jobs.xp-base / xp-power / xp-per-money` | `100 / 1.5 / 1` | XP do poziomu = xp-base × poziom^xp-power; XP za 1 płacy. |
| `jobs.action-bar / disabled-maps` | `true / [hub, lobby, spawn]` | Płaca nad paskiem; mapy bez płacy. |
| `jobs.anti-abuse.no-placed-blocks / no-spawner-mobs` | `true / true` | Bez płacy za postawione bloki i moby ze spawnerów. |
| `jobs.list.<job>` | `woodcutter, miner, farmer, hunter, fisher, builder, terraformer, weaponsmith, enchanter` | name, description, icon, permission, break / harvest / kill / fish / place: {KLUCZ: płaca}, level-commands: {N: [...]}. |

<a id="boosters"></a>
## Boostery (1.4.5)

[Jak to wygląda](GUIDE.pl.md#boosters).

Pliki: `game/boosters.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `boosters.enabled / command / aliases` | `true / booster / [boosters, boost]` | Wł./wył. i komenda. |
| `boosters.applies-to` | `[earnings, sell, jobs]` | Co mnożą boostery. |
| `boosters.stack` | `true` | Osobisty × globalny; false — większy. |
| `boosters.to-treasury` | `true` | Pieniądze do skarbca. |
| `boosters.list.<id>` | `x1_5, x2, x2-rubies` | name, multiplier, minutes, price, currency (puste — główna; rubies), global, icon, permission, enabled. |

<a id="top-statues"></a>
## Posągi topki (1.4.5)

[Jak to wygląda](GUIDE.pl.md#top-statues).

Pliki: `holograms/top-statues.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `top-statues.enabled / command / aliases` | `true / ibstatue / [ibstatues, topstatue]` | Wł./wył. i komenda. |
| `top-statues.style / armor / marker` | `stand / true / true` | stand lub head; zbroja wg miejsca; bez hitboxa. |
| `top-statues.check-seconds` | `5` | Jak często są sprawdzane. |
| `top-statues.label-height / head-scale / background-alpha` | `2.35 / 1.6 / 64` | Wysokość napisu, rozmiar głowy, tło. |
| `top-statues.podium-spacing / podium-heights` | `2.0 / [0, 0, 0]` | Odstęp posągów podium i ich wysokość. |
| `top-statues.colors / lines` | `1 &6, 2 &f, 3 &#CD7F32` | Kolory miejsc i napis ({color} {place} {name} {amount} {currency} {map}). |

Pliki: `game/daily.yml` · `shops/traders-settings.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `daily.milestones` | `7: 1000, 14: 3000, 30: 50 rubies` | Dzień serii → amount, currency, commands, broadcast (1.4.5). |
| `traders.floating-prices` | `true` | Pływające ceny handlarzy; false — stałe (1.4.5). |
| `traders.shop-floor` | `true` | `true` – handlarz monet nigdy nie sprzedaje taniej niż `/shop` mapy, na której stoi |

<a id="menu-items"></a>
## Przedmioty-menu (1.4.5)

[Jak to wygląda](GUIDE.pl.md#menu-items).

Pliki: `interface/menu-items.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `menu-items.enabled` | `true` | Wł./wył. |
| `menu-items.give-on` | `[join, world-change, respawn]` | Kiedy wydawać. |
| `menu-items.held-slot / delay-ticks` | `-1 / 4` | Które pole wybrać (-1 — nie); opóźnienie. |
| `menu-items.protect / left-click / open-from-inventory` | `true / true / true` | Nie do skrzyni; LPM też otwiera; prawy klik w ekwipunku otwiera. |
| `menu-items.movable / hide-on-drop / hidden-until` | `true / true / world-change` | Przesuwa się po własnym ekwipunku; Q ukrywa go, a przy każdym wejściu na mapę wraca (`join` — dopiero przy następnym wejściu na serwer). |
| `menu-items.replace-old-items / disabled-gamemodes` | `true / [SPECTATOR]` | Zastępuj stare przedmioty ItemJoin; tryby bez przedmiotów. |
| `menu-items.items.<id>` | `hub, anarchy, survival, main` | worlds ("*" — pozostałe), except-worlds, slot, material, name, lore, glow, model-data, open (menu) lub action, permission. |

<a id="join-kits"></a>
## Zestawy (kity): przy wejściu, komendą i kliknięciem (1.4.6–1.4.7)

[Jak to wygląda](GUIDE.pl.md#join-kits). Same zestawy są w `plugins/IBEconomy/game/kits.yml` — każda opcja jest opisana na początku pliku.

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `join-kits.enabled` | `true` | Wł./wył. |
| `join-kits.on-world-change / delay-ticks` | `true / 20` | Sprawdzaj też przy zmianie świata; opóźnienie po wejściu. |
| `join-kits.to-treasury` | `true` | Pieniądze za płatne zestawy idą do skarbca. |

<a id="promotions"></a>
## Promocje sklepu i ceny /sell

Pliki: `shops/sell.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `sell.floating.per-map` | `true` | Każda mapa ma własną zmienną cenę `/sell`: pszenica sprzedana na Anarchii tanieje tylko na Anarchii. `false` — jedna cena dla wszystkich map. |
| `shops/shop.yml`: `sale: {percent, until}` | — | Zniżka na jeden przedmiot do daty (`"2026-12-31 23:59"`, puste — bez końca); stara cena jest przekreślona. |
| `shops/shop.yml`: `stock` | — | Ile sztuk może kupić cały serwer; opis pokazuje, ile zostało, potem „Wyprzedane”. |
| `shops/shop.yml`: `daily-deal: {percent}` | — | Jeden przedmiot sklepu dziennie (taki sam dla wszystkich) to przedmiot dnia z tą zniżką. |

Zniżki się nie sumują: liczy się największa z promocji, przedmiotu dnia, zniżki rangi i zniżki [wydarzenia](#economy-events). [Jak to wygląda](GUIDE.pl.md#donation-shop).

**Aktualizacja z 1.3.x.** `config-version` to teraz `12` (1.4.0). Przy pierwszym starcie do `config.yml` dodawane są z komentarzami sekcje `auction`, `quests`, `pass`, `economy-events`, `sell.floating.per-map` i `treasury.collect.auction`; twoje wartości nie są ruszane. Nowe szablony hologramów (`auction`, `quests`, `pass`, `eco-event`, `auction-top`, `quests-top`) i handlarzy trafiają do `holograms/holograms-templates.yml` i `shops/traders-templates.yml` przy starcie i `/ibe reload`. Aby dostać nową wersję szablonu, który już masz, usuń go z pliku i wykonaj `/ibe reload`. **Od 1.4.1** (`config-version: 13`) pierwszy start dodatkowo raz naprawia pliki: `config.yml`, `shops/shop.yml`, `holograms/holograms-templates.yml`, `shops/traders-templates.yml` i `cases/cases-templates.yml` dostają kolejność i komentarze nowej instalacji, każde brakujące ustawienie jest dopisywane (twoje listy — mapy, zadania, poziomy, wydarzenia, drabiny rang, sklepy — nie są ruszane), puste wartości tam, gdzie powinno być `false`, znów dostają `false`, stara sekcja `coinflip:` jest usuwana. Twoje wartości zostają; kopia każdego zmienionego pliku to `*.before-1.4.1`.

<a id="v150"></a>
## Nowe w 1.5.0: zlecenia, giełda, sklepy, skrzynia sprzedająca, płatne komendy, głosy

[Kreator ustawień](GUIDE.pl.md#setup-wizard) · [Edytor w grze](GUIDE.pl.md#editor) · [Zlecenia kupna](GUIDE.pl.md#orders) · [Giełda i historia cen](GUIDE.pl.md#market) · [Sklepy graczy: witryna i wyszukiwanie](GUIDE.pl.md#player-shops) · [Skrzynia sprzedająca i różdżka](GUIDE.pl.md#sell-chests) · [Płatne komendy](GUIDE.pl.md#command-costs) · [Nagrody za głosy](GUIDE.pl.md#votes) · [Autobalans](GUIDE.pl.md#auto-balance) · [Wykrywanie dupe](GUIDE.pl.md#dupe-watch)

Pliki: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Wł/wył, komenda i jej aliasy. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Waluty zleceń; mapy bez zleceń. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Po ilu godzinach zlecenie się zamknie i zwróci pieniądze; maksimum sztuk w zleceniu. |
| `orders.tax / limits` | `5 / 5` | Podatek sprzedawcy, % i ile zleceń naraz – drabinki uprawnień. |
| `orders.announce / blacklist` | `false / []` | Ogłaszać nowe zlecenia na mapie; przedmioty, których nie można zamówić. |
| `auction.price-history.enabled / days` | `true / 30` | Historia cen w `/ah`; ile dni przechowywać. |
| `market.sell-price-multiplier` | `1.65` | Cena bazowa towarów `auto` = cena `/sell` × ta liczba. Poniżej 1.5 gracze mogą odsprzedawać z zyskiem. |
| `market.shop-floor` | `true` | `true` – rzecz z własną ceną w `/shop` mapy nigdy nie jest tańsza na giełdzie |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Jak daleko cena odchodzi od bazowej; różnica między kupnem a sprzedażą. |
| `market.step / move-percent` | `256 / 5` | Ile sztuk przesuwa cenę i o ile %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Jak szybko cena wraca do bazowej; losowe wahania na godzinę. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Dzienny zarobek gracza na giełdzie (drabinka uprawnień, 0 – bez limitu); maksimum sztuk na transakcję. |
| `market.per-map / disabled-maps` | `true / [hub]` | Własne ceny na każdej mapie; mapy bez giełdy. |
| `shops/exchange-market.yml`: `goods` | `auto` | Towary: `auto`, liczba lub `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Witryna nad skrzynią: wł/wył, napis z ceną, ukrywanie pustych, wysokość, rozmiar, zasięg. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Teleport z `/findshop` (potrzebne też uprawnienie); odnowienie. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Współrzędne w `/findshop`; komenda z własnymi sklepami. |
| `player-shops.server-signs` | `true` | Pokazywać w `/findshop` tabliczki serwera `[Buy]` / `[Sell]` z oznaczeniem „Sklep serwera”. |
| `sell-chests.daily-limit` | `10000` | Twardy dzienny limit, wspólny dla wszystkich skrzyń i różdżki gracza. Opcji „bez limitu” nie ma. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Jak często skrzynia sprzedaje, % ceny `/sell`, skrzyń na gracza, cena `/sellchest buy` (0 – nie na sprzedaż). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Przedmiot-różdżka, użycia (0 – bez limitu), % ceny `/sell`, cena `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Gdzie różdżka działa na chronionym terenie: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Czy boostery i wydarzenia zwiększają ten dochód (limit zostaje). |
| `command-costs.commands.<command>` | `0` | Cena komendy: `0` – za darmo, `50`, `"5 rubies"`; `"kit vip"` – tylko z tym argumentem. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | Od jakiej kwoty prosić o powtórzenie (0 – nigdy); pisać, ile pobrano; pieniądze do skarbca. |
| `votes.money / currency / commands` | `250 / "" / []` | Pieniądze i komendy konsoli za każdy głos. |
| `votes.streak / party` | `3, 7 / 50` | Prezenty za dni z rzędu; wspólny cel dla wszystkich online. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Strony w `/vote`; mapa dla dolarów z huba; ile głosów czeka na gracza offline. |
| `auto-balance.enabled / report-only` | `false / false` | Domyślnie wyłączony; `report-only: true` – tylko raport, nic się nie zmienia. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Cel wzrostu, % dziennie; tolerancja; największy krok na dzień; granice zmiany dochodu. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Co zmienia; z ilu dni liczyć wzrost; godzina sprawdzania. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Ile sztuk „znikąd” wywołuje alert; jak często sprawdzać. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Zamrozić pieniądze gracza przy alercie; ukryte numery na cennych rzeczach, które się nie stackują. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Opodatkowane są teraz też płaca z zawodów i skrzynia sprzedająca (dopisane do twojej listy automatycznie). |

<a id="v151"></a>
## Nowe w 1.5.1: osiągnięcia, kolekcje, kontrakty, aukcja na żywo, prezenty, wipe

[Osiągnięcia](GUIDE.pl.md#achievements) · [Kolekcje](GUIDE.pl.md#collections) · [Kontrakty serwera](GUIDE.pl.md#contracts) · [Aukcja na żywo](GUIDE.pl.md#live-auction) · [Moje statystyki](GUIDE.pl.md#my-stats) · [Prezenty ze sklepu dla wspierających](GUIDE.pl.md#gifts) · [Skrzynki myszką](GUIDE.pl.md#case-editor) · [Sprawdzanie ustawień](GUIDE.pl.md#doctor) · [Sklepy z ShopGUI+ i EconomyShopGUI](GUIDE.pl.md#shop-import) · [Zarządzanie ze strony i raport na Discord](GUIDE.pl.md#web-manage) · [Zaplanowany wipe pieniędzy](GUIDE.pl.md#wipe-schedule) · [Pliki w folderach, hologramy, placeholdery](GUIDE.pl.md#v151-files)

Pliki: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml` · `game/contracts-settings.yml` · `admin/web-panel.yml` · `admin/wipe-schedule.yml` · `shops/donation-market.yml` · `holograms/player-tops.yml` · `holograms/top-rewards.yml` · `shops/traders-settings.yml`

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Wł/wył, komenda i jej aliasy. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Waluty zleceń; mapy bez zleceń. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Po ilu godzinach zlecenie się zamknie i zwróci pieniądze; maksimum sztuk w zleceniu. |
| `orders.tax / limits` | `5 / 5` | Podatek sprzedawcy, % i ile zleceń naraz – drabinki uprawnień. |
| `orders.announce / blacklist` | `false / []` | Ogłaszać nowe zlecenia na mapie; przedmioty, których nie można zamówić. |
| `auction.price-history.enabled / days` | `true / 30` | Historia cen w `/ah`; ile dni przechowywać. |
| `market.sell-price-multiplier` | `1.65` | Cena bazowa towarów `auto` = cena `/sell` × ta liczba. Poniżej 1.5 gracze mogą odsprzedawać z zyskiem. |
| `market.shop-floor` | `true` | `true` – rzecz z własną ceną w `/shop` mapy nigdy nie jest tańsza na giełdzie |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Jak daleko cena odchodzi od bazowej; różnica między kupnem a sprzedażą. |
| `market.step / move-percent` | `256 / 5` | Ile sztuk przesuwa cenę i o ile %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Jak szybko cena wraca do bazowej; losowe wahania na godzinę. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Dzienny zarobek gracza na giełdzie (drabinka uprawnień, 0 – bez limitu); maksimum sztuk na transakcję. |
| `market.per-map / disabled-maps` | `true / [hub]` | Własne ceny na każdej mapie; mapy bez giełdy. |
| `shops/exchange-market.yml`: `goods` | `auto` | Towary: `auto`, liczba lub `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Witryna nad skrzynią: wł/wył, napis z ceną, ukrywanie pustych, wysokość, rozmiar, zasięg. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Teleport z `/findshop` (potrzebne też uprawnienie); odnowienie. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Współrzędne w `/findshop`; komenda z własnymi sklepami. |
| `player-shops.server-signs` | `true` | Pokazywać w `/findshop` tabliczki serwera `[Buy]` / `[Sell]` z oznaczeniem „Sklep serwera”. |
| `sell-chests.daily-limit` | `10000` | Twardy dzienny limit, wspólny dla wszystkich skrzyń i różdżki gracza. Opcji „bez limitu” nie ma. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Jak często skrzynia sprzedaje, % ceny `/sell`, skrzyń na gracza, cena `/sellchest buy` (0 – nie na sprzedaż). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Przedmiot-różdżka, użycia (0 – bez limitu), % ceny `/sell`, cena `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Gdzie różdżka działa na chronionym terenie: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Czy boostery i wydarzenia zwiększają ten dochód (limit zostaje). |
| `command-costs.commands.<command>` | `0` | Cena komendy: `0` – za darmo, `50`, `"5 rubies"`; `"kit vip"` – tylko z tym argumentem. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | Od jakiej kwoty prosić o powtórzenie (0 – nigdy); pisać, ile pobrano; pieniądze do skarbca. |
| `votes.money / currency / commands` | `250 / "" / []` | Pieniądze i komendy konsoli za każdy głos. |
| `votes.streak / party` | `3, 7 / 50` | Prezenty za dni z rzędu; wspólny cel dla wszystkich online. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Strony w `/vote`; mapa dla dolarów z huba; ile głosów czeka na gracza offline. |
| `auto-balance.enabled / report-only` | `false / false` | Domyślnie wyłączony; `report-only: true` – tylko raport, nic się nie zmienia. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Cel wzrostu, % dziennie; tolerancja; największy krok na dzień; granice zmiany dochodu. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Co zmienia; z ilu dni liczyć wzrost; godzina sprawdzania. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Ile sztuk „znikąd” wywołuje alert; jak często sprawdzać. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Zamrozić pieniądze gracza przy alercie; ukryte numery na cennych rzeczach, które się nie stackują. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Opodatkowane są teraz też płaca z zawodów i skrzynia sprzedająca (dopisane do twojej listy automatycznie). |
| `achievements.enabled / command / aliases / disabled-maps` | `true / achievements / [ach] / [hub]` | Wł/wył, komenda, aliasy, mapy, gdzie nic się nie liczy. Lista: `game/achievements.yml`. |
| `achievements.broadcast / reset-on-wipe` | `true / false` | Powiadomić graczy mapy o osiągnięciu; zaczynać od nowa po wipe pieniędzy mapy. |
| `collections.*` | `[hub]` | To samo dla kolekcji. Lista: `game/collections.yml`. |
| `contracts.enabled / command / disabled-maps / max-active` | `true / contracts / [hub] / 3` | Wł/wył, komenda, mapy bez kontraktów, ile naraz na mapie. |
| `contracts.auto.enabled / pause-minutes / min-players` | `true / 60 / 1` | Sam uruchamia losowe szablony; przerwa między kontraktami; ilu graczy musi być na mapie. |
| `contracts.auto-reward-multiplier` | `1.5` | Nagroda `auto` = cena `/sell` × ilość × ta liczba. |
| `contracts.pay-partial / bonus-min-percent` | `true / 5` | Płacić za oddaną część, gdy minie czas; od jakiego wkładu, %, są przedmioty i komendy. |
| `contracts.max-share-percent / announce / warn-minutes` | `100 / true / 60` | Ile % może oddać jeden gracz; wiadomości na czacie; przypomnienie przed końcem. |
| `auction.live.enabled / command / aliases` | `true / bid / [liveauction]` | Wł/wył, komenda ofert, aliasy. |
| `auction.live.maps / disabled-maps / currency` | `[] / [hub] / ""` | Gdzie może być aukcja na żywo; waluta (puste — główna). |
| `auction.live.every-minutes / min-players / duration-seconds` | `60 / 2 / 120` | Jak często; ilu graczy trzeba; jak długo trwa. |
| `auction.live.step-percent / extend-seconds / announce-everywhere` | `5 / 10 / true` | Krok oferty; o ile późna oferta przedłuża; powiadomić inne mapy. |
| `auction.live.bids-from-hub` | `true` | Okno otwiera `/bid` lub kliknięcie hologramu: przyciski ofert (najmniejsza, +10%, +25%, +50%) i własna kwota. Można też z hubu (`auction.live.bids-from-hub`): pieniądze są z mapy aukcji, nagroda jest wydawana, gdy zwycięzca wejdzie na tę mapę. |
| `my-stats.enabled / command / aliases` | `true / mystats / [moneystats]` | Wł/wył, komenda, aliasy. |
| `donation-shop.gifts.enabled / not-for-gift` | `true / []` | Prezenty w sklepie; id towarów, których nie można podarować. |
| `web-panel.manage.enabled` | `false` | Zmiany przez panel WWW. Domyślnie wyłączone. |
| `web-panel.manage.money / prices / features / max-amount` | `true / true / true / 1000000` | Co można zmieniać ze strony; najwięcej na raz (0 — bez limitu). |
| `daily-report.enabled / at / currencies / top` | `false / 21:00 / [] / 3` | Raport Discord: domyślnie wyłączony, godzina, waluty (puste — wszystkie), ilu najbogatszych. |
| `wipe-schedule.enabled / when / maps` | `false / monthly 1 18:00 / [anarchy]` | Domyślnie wyłączony; data: `monthly 1 18:00`, `weekly friday 18:00`, `once 2027-01-15 18:00`; mapy. |
| `wipe-schedule.currency / amount / warn-minutes` | `"" / 0 / [1440, 60, 10, 1]` | Waluta (puste — główna); ile zostaje każdemu; ostrzeżenia, minut przed. |
| `wipe-schedule.rewards` | `1, 2, 3` | Nagrody za miejsca: `money`, `currency`, `items`, `commands`, `text`. |
| `auction.group-items` · `donation-market.group-items` | `true` | Każdy przedmiot raz z oknem wszystkich ofert (`true`) albo wszystkie oferty wymieszane (`false`). [→](GUIDE.pl.md#donation-market) |
| `donation-market.enabled / command / aliases / disabled-maps / currencies / duration-hours / listing-fee-percent / tax / limits / price-limits / announce / announce-from` | `true / dmarket / [rubymarket] / [hub, survival] / [rubies] / 72 / 0 / 5 / 5 / 1–∞ / false / 100` | Rynek donatów: wł./wył., komenda, waluty, zamknięte mapy, czas oferty, opłata, podatek i limity wg uprawnień, granice ceny, ogłoszenia. [→](GUIDE.pl.md#donation-market) |
| `player-tops.enabled / command / aliases / online-command / online-aliases / disabled-maps / size / same-victim-minutes / count-same-ip / afk-minutes` | `true / topkills / [killtop] / toponline / [playtop] / [hub] / 10 / 30 / false / 5` | Top zabójstw i czasu: wł./wył., komendy, mapy bez liczenia, miejsc na czacie, minut do tej samej ofiary, czy liczyć jedno IP, minut AFK. [→](GUIDE.pl.md#player-tops) |
| `top-rewards.activity.enabled / skip-maps / min-kills / min-minutes / broadcast / discord` · `day`, `week`, `wipe`: `enabled / currency / from-treasury / kills / online / commands` | `true / [] / 1 / 30 / true / true` | Nagrody za te topy: wł./wył., minimum zabójstw i minut, a dla każdego okresu waluta, ze skarbca czy nie, nagrody za 1., 2., 3. miejsce. [→](GUIDE.pl.md#activity-rewards) |
| `traders.hologram` | `true` | Napisy nad wszystkimi handlarzami: `true` — każdy swój, `name` — same nazwy, `none` — nic. [→](GUIDE.pl.md#labels) |
| `quick-edit.enabled` | `true` | Shift+prawy klik na hologram, wieśniaka, posąg lub skrzynkę otwiera kartę edytora (OP lub `ibeconomy.quickedit`) |
| `progress-bar.full / empty / full-color / empty-color / length / percent` | `▰ / ▱ / &a / &8 / 10 / true` | Pasek postępu: znaki, kolory, długość, procenty. [→](GUIDE.pl.md#progress-bar) |
| `seasons.clear-frozen` | `true` | Przed każdym wipe zwrócić pieniądze ze zleceń, ofert, lokat i nagród za głowę, unieważnić stare czeki. |

<!-- 1.5.4 -->
<a id="v154"></a>
## Nowości 1.5.4: ustawienia w osobnych plikach

Każdy plik zaczyna się od objaśnienia i przykładów po angielsku i rosyjsku. W każdym: `enabled` — włącz lub wyłącz, `command` i `aliases` — nazwy komend, `maps` — [gdzie działa](GUIDE.pl.md#v154-maps).

| | Ustawienie | Domyślnie | Co robi |
|---|---|---|---|
| `config.yml` | `server-site / site-show` | `""` / `menus, zone-board: true` | adres strony; gdzie go pokazać |
| `game/jobs.yml` | `jobs.anti-abuse.no-rebuild` | `true` | budowniczy: miejsce płaci raz; zniszczony własny blok kasuje kolejny |
| `config.yml` | `join-kits.window` | `true` | `/ibkit` otwiera okno |
| `shops/server-shops.yml` | `guard` | `1.4` | cena zakupu nie niższa niż sprzedaży × ta liczba |
| `shops/server-shops.yml` | `shops.<shop>.markup` | `5` | ile razy kupno jest droższe |
| `game/big-tools.yml` | `work-in-mines / sneak-breaks-one / harder-by` | `false / true / 1.5` | 3×3 w kopalniach; Shift niszczy jeden; o ile twardszy może być sąsiad |
| `game/ranks.yml` | `salary.enabled / every-minutes` | `true / 30` | pensja: włączona, co ile minut gry |
| `game/ranks.yml` | `prefix.min-length / max-length / format` | `2 / 12` | długość i wygląd prefiksu |
| `game/ranks.yml` | `words.bad / allowed / reserved` |  | wulgaryzmy, wyjątki, słowa zastrzeżone |
| `game/zones.yml` | `daily-limit` | `30000` | ile dziennie płacą kopalnia i tartak |
| `game/zones.yml` | `forest.hits / hit-delay-ms / tree-rest-seconds` | `5 / 250 / 0` | ciosy na drzewo, najkrótsza przerwa, odpoczynek drzewa w sekundach |
| `game/zones.yml` | `forest.pay` | `3 … 5` | zapłata według gatunku |
| `game/zones.yml` | `forest.bonus · mine.bonus` | `12, 25 · 250, 40` | premia: co ile drzew (bloków), ile |
| `game/zones.yml` | `board.mode` | `own` | kto rysuje tablicę: `own`, `placeholders`, `off` |
| `shops/buyer.yml` | `upgrades.owner / max-level / percent-per-level / price / price-factor` | `player / 10 / 3 / 2500 / 1.7` | ulepszenia: czyje, ile poziomów, % na poziom, pierwsza cena, wzrost |
| `shops/buyer.yml` | `auto-sell.maps / every-seconds / hotbar` | `[survival, survival1] / 15 / false` | autosprzedaż: mapy, jak często, czy pasek też |
| `shops/storage.yml` | `pages / gift-pages / clear-on-wipe` | `6 / … / false` | cena każdej strony; strony w prezencie; czyścić przy wipe |
| `shops/storage.yml` | `disabled-maps` | `[hub, lobby, spawn, anarchy]` | mapy, na których nie działa |
| `game/quest-npcs.yml · shops/smith.yml · shops/drinks.yml · shops/announce.yml` | `disabled-maps` | `[hub, lobby, spawn]` | mapy, na których nie działa |
| `shops/smith.yml` | `repair.prices / percent-per-enchant-level` | `40 … 5000 / 5` | cena pełnej naprawy według materiału; dopłata za poziom zaklęcia, % |
| `shops/smith.yml` | `enchant.prices / max-level / disabled` | `900 … / {} / curses` | cena 1. poziomu; własny limit; nie na sprzedaż |
| `shops/drinks.yml` | `sections.drinks / sections.vapes` | `true / false` | napoje i vape; vape wyłączone |
| `shops/announce.yml` | `price / cooldown-minutes / pause-seconds / links` | `1500 / 10 / 60 / false` | cena, minuty na gracza, sekundy między dwoma, linki |
| `game/tops.yml` | `kinds / skip-maps` | `[money, earned, kills, arena, online, clans] / [hub, lobby, spawn]` | zakładki; ukryte mapy |
| `game/win-screen.yml` | `places` |  | `case`, `casino`, `lottery`, `buyer`, `daily`, `achievement`, `top`: każde osobno |
| `game/quest-npcs.yml` | `tasks-per-day / pay-factor / percent-per-level / levels` | `4 / 1.6 / 10 / [0, 10, 30, 70, 140]` | zlecenia dziennie, zapłata = cena `/sell` × to, dodatek za poziom, %, zaufanie na poziomy |
| `game/newbie-path.yml` | `enabled / command / hub-hint / join-delay-seconds / remind-minutes / allow-skip` | `true / path / true / 8 / 10 / true` | Ścieżka nowicjusza: włączona, komenda, podpowiedź w hubie, ile sekund po wejściu, jak często przypominać, czy można pomijać kroki. [→](GUIDE.pl.md#newbie-path) |
| `game/newbie-path.yml` | `paths.<map>` |  | Ścieżka mapy: mapy, kroki (`type`, `target`, `filter`, `name`, `hint`, `icon`, `open`, `reward`) i wielka nagroda `finish` |
| `game/item-transfer.yml` | `enabled / command / aliases` | `true / moveitems / [itemmove]` | Przenoszenie rzeczy między Anarchiami (1.5.8). [→](GUIDE.pl.md#item-transfer) |
| `game/item-transfer.yml` | `price / currency` | `50 / ""` | cena jednego przeniesienia dla map bez własnej ceny; puste — waluta darowizn (rubiny); albo nazwa innej, na przykład `dollars` |
| `game/item-transfer.yml` | `per-day` | `3` | ile przeniesień dziennie ma gracz, 0 — bez limitu |
| `game/item-transfer.yml` | `new-map-days` | `0` | nowa Anarchia jest zamknięta dla przenoszenia tyle dni od otwarcia, żeby bogaci jej nie przejęli. 0 — otwarta od razu |
| `game/item-transfer.yml` | `combat-seconds / slots` | `15 / 45` | po walce z graczem tyle sekund nie można przenosić; ile stosów mieści jedno przeniesienie, 1–45 |
| `game/item-transfer.yml` | `money.enabled / fee-percent / max` | `true / 0 / 0` | przycisk „Zabierz pieniądze”; prowizja od pieniędzy, %; więcej na raz nie można, 0 — bez limitu |
| `game/item-transfer.yml` | `blocked` | `*SHULKER_BOX, *CHEST, BARREL, *BUNDLE` | czego nie wolno przenosić; `*` — dowolne litery: `"*SHULKER_BOX"` |
| `game/item-transfer.yml` | `private-blocks` | `false` | `true` — bloki ochrony można przenosić. Na początku nie: na nowej mapie wytwarza się je lub kupuje od nowa. Zwykłe bloki żelaza, złota i diamentu nimi nie są i przechodzą |
| `game/item-transfer.yml` | `maps.<map>` | `{}` | `price`, `enabled`, `name`, `icon`, `opened` |
| `pvp/arenas.yml` | `enabled / command / maps` | `true / arena / []` | Areny PvP; `maps` — Gdzie działa (1.6.0). [→](GUIDE.pl.md#pvp-arena) |
| `pvp/arenas.yml` | `arenas.<id>.reward` | `money: 100` | nagroda za zabójstwo: pieniądze, inna waluta, rzeczy, komendy |
| `pvp/arenas.yml` | `arenas.<id>.entry / points` | `random / []` | Gdzie się pojawia gracz: w losowym miejscu albo w punktach, które sam zaznaczyłeś |
| `pvp/arenas.yml` | `arenas.<id>.protect-seconds` | `5` | Ochrona po wejściu, sekund: ile sekund nowego na arenie nie można bić; 0 — bez ochrony |
| `pvp/arenas.yml` | `arenas.<id>.keep-items / keep-levels` | `false / true` | Rzeczy zostają po śmierci · Poziomy zostają po śmierci: `keep-items`: wyłączone — rzeczy dostaje ten, kto zabił, włączone — zawsze zostają; `keep-levels`: to samo dla poziomów |
| `pvp/arenas.yml` | `arenas.<id>.entry-price` | `0` | Cena wejścia: 0 — za darmo; pieniądze idą do skarbca |
| `pvp/arenas.yml` | `arenas.<id>.allow` | `[pearl, golden-apple, …]` | Co wolno: perły, jabłka, mikstury, napoje, totemy, tarcze, łuki, kryształy, trójzęby, buławy, wędki. Owoce refrenusu, elytra i latanie są na początku zabronione |
| `pvp/arenas.yml` | `arenas.<id>.forbidden` | `[]` | Inne zakazane rzeczy: dowolne przedmioty, na przykład `NETHERITE_*` lub `FIREWORK_ROCKET` |
| `pvp/arenas.yml` | `arenas.<id>.closed` | `true` | Tylko przez wejście: pieszo się nie wejdzie, tylko przez wejście |
| `pvp/arenas.yml` | `blocked-commands` | `[sethome, tpa, back, …]` | Komendy zabronione na arenie: nie działają na arenie nawet bez walki: dom (`sethome`), wzywanie znajomych (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, naprawa. Listę można zmienić; `sethome` blokuje też `/cmi sethome`. We wspólnych ustawieniach aren |
| `pvp/arenas.yml` | `arenas.<id>.roof / dome-height` | `flat / 0` | Dach ogrodzenia · Wysokość kopuły: płaski dach jest na wysokości ścian. Kopuła zaczyna się od góry ścian i łagodnie wznosi się ku środkowi: ściany do 85, wysokość kopuły 16 — pośrodku 101. 0 — wysokość policzy się sama. Gotowe ogrodzenie przebuduje się samo w kilka sekund |
| `pvp/arenas.yml` | `same-victim-per-day / count-same-ip` | `10 / false` | ochrona przed nabijaniem: ta sama ofiara liczy się 10 razy dziennie, gracze z jednego adresu wcale |
| `pvp/arenas.yml` | `board.enabled / mode / title / lines / duel-title / duel-lines` | `true / own / …` | Tablica areny i TAB. [→](GUIDE.pl.md#arena-board) |
| `pvp/duels.yml` | `enabled / command / maps` | `true / duel / []` | Pojedynki o stawkę; `maps` — Gdzie działa (1.6.0). [→](GUIDE.pl.md#duels) |
| `pvp/duels.yml` | `currency / min-stake / max-stake / default-stake / step / tax-percent` | `"" / 0 / 100000 / 0 / 500 / 5` | Najmniejsza stawka; Największa stawka; Stawka na początku; Krok przycisków; Do skarbca, % |
| `pvp/duels.yml` | `accept-seconds / start-seconds / max-minutes / return-seconds / on-common-arena / allow-same-ip / protect` | `60 / 5 / 5 / 10 / true / false / true` | Czas na odpowiedź, sekund; Odliczanie przed walką, sekund; Najdłuższa walka, minut; Powrót z areny po, sekund; Brak areny pojedynków — zwykła; Zezwól na ten sam adres; Obcy się nie wtrącają |
| `pvp/duels.yml` | `idle-minutes / leave-seconds` | `2 / 5` | Nikt nie bije: remis po, minut; Sekund na wyjście przed walką |
| `pvp/trap.yml` | `enabled / command` | `true / trap` | Pułapka: sześcian z obsydianu (1.6.0). [→](GUIDE.pl.md#trap) |
| `pvp/trap.yml` | `seconds / cooldown-seconds / size` | `10 / 30 / 5` | Ile sekund stoi; Ponownie za, sekund; Bok sześcianu, bloków (5 — w środku 3×3, 7 — w środku 5×5) |
| `pvp/trap.yml` | `block / item / glow` | `OBSIDIAN / NETHERITE_SCRAP / true` | Blok sześcianu; Przedmiot w ręce; Świeci |
| `pvp/trap.yml` | `recipe.enabled / amount / grid` | `true / 1 / 9 × item` | na środku odłamek netherytu, nad nim i pod nim bloki diamentu, po lewej i prawej perły Endu, w czterech rogach obsydian. Gracze widzą recepturę po komendzie `/trap`. |
| `pvp/battle-items.yml` | `enabled / command / maps / in-safe-zones` | `true / battleitems / [] / false` | Przedmioty bojowe; `maps` — Gdzie działa; Tam, gdzie walka zabroniona (1.6.0). [→](GUIDE.pl.md#battle-items) |
| `pvp/battle-items.yml` | `auction-only` | `true` | Sprzedaż tylko na aukcji |
| `pvp/battle-items.yml` | `items.<id>.item / name / glow / cooldown-seconds / radius` | `ENDER_EYE / … / true / 45 / 10` | Przedmiot w ręce; Nazwa; Świeci; Ponownie za, sekund; Promień, bloków |
| `pvp/battle-items.yml` | `items.<id>.effects / fire-seconds / freeze-seconds` | `[…] / 8 / 3` | Efekty; Płoną, sekund; Zamarzają na, sekund |
| `pvp/battle-items.yml` | `items.<id>.stats` | `attack_damage, max_health, armor, armor_toughness, movement_speed, attack_speed` | Talizmany i sfery trzyma się w lewej ręce (klawisz F), działają, dopóki tam są; jeden naraz. |
| `pvp/battle-items.yml` | `items.<id>.recipe.enabled / amount / grid` | `true / 1 / 9 × item` | Można wytworzyć; Ile wychodzi |
| `pvp/combat.yml` | `enabled / command / maps` | `true / pvp / []` | Tryb walki; `maps` — Gdzie działa (1.6.0). [→](GUIDE.pl.md#combat-mode) |
| `pvp/combat.yml` | `seconds` | `15` | ile sekund trwa walka |
| `pvp/combat.yml` | `block-commands / allowed-commands` | `true / [msg, m, r, reply, tell, w, pm]` | zakaz komend; które są dozwolone |
| `pvp/combat.yml` | `no-flight / no-elytra` | `true / false` | wyłączać latanie; zakazać elytry |
| `pvp/combat.yml` | `action-bar / health-bar` | `true / true` | czas nad paskiem; po twoim ciosie przez `hit-seconds` sekund: nick, serca i obrażenia, `Steve ❤❤❤❤❤ (-3.5)` |
| `pvp/combat.yml` | `hit-seconds` | `2` | Jak długo pokazywać, sekundy |
| `pvp/combat.yml` | `top-bar` | `false` | zdrowie rywala także na pasku u góry; na początku wyłączone, góra jest dla bossa |
| `pvp/combat.yml` | `quit-is-death` | `true` | wyszedł w walce — zginął |
| `pvp/combat.yml` | `kill-messages / messages` | `true / [{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | własne wiadomości o zabójstwie: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `pvp/combat.yml` | `newbie-minutes` | `30` | nowicjusza nie biją przez pierwsze 30 minut jego gry; sam zdejmuje ochronę komendą `/pvpmode on`; 0 — wyłączone |
| `pvp/combat.yml` | `cooldowns` | `only-in-combat: true · enchanted-apple: 20 · golden-apple: 0` | przerwa między zaklętymi jabłkami 20 sekund, między złotymi żadna |
| `pvp/combat.yml` | `toggle.enabled` | `false` | gracz sam wyłącza sobie PvP komendą `/pvpmode off`. Wyłączone, potrzebne też uprawnienie `ibeconomy.pvp.toggle` |
| `pvp/combat.yml` | `enchanted-apple-recipe` | `false` | przepis na zaklęte złote jabłko: jabłko i 8 bloków złota. W grze go nie ma, więc na początku wyłączone |
| `events/airdrop.yml` | `enabled / maps` | `true / []` | Wydarzenia: zrzut; `maps` — Gdzie działa (1.6.0). [→](GUIDE.pl.md#airdrop) |
| `events/airdrop.yml` | `schedule` | `true` | przychodzić samo; `false` — tylko przyciskiem admina i komendą |
| `events/airdrop.yml` | `every-minutes / spread-minutes` | `120 / 30` | co ile minut i ile losowo dodać, żeby nikt nie zgadł czasu |
| `events/airdrop.yml` | `min-players` | `2` | ilu graczy musi być na mapie; mniej — wydarzenie poczeka |
| `events/airdrop.yml` | `days / from / to` | `[] / 00:00 / 23:59` | dni tygodnia i godziny według czasu serwera; puste — codziennie |
| `events/airdrop.yml` | `worlds` | `[]` | w których światach mapy; puste — w zwykłym |
| `events/airdrop.yml` | `min-distance / max-distance` | `100 / 1500` | jak daleko od spawnu świata spada, w blokach |
| `events/airdrop.yml` | `open-after-seconds / stay-minutes` | `300 / 10` | po jakim czasie się otworzy i jak długo stoi otwarty |
| `events/airdrop.yml` | `tell-place / beam` | `true / true` | pisać współrzędne na czacie; promień nad skrzynią. Bez pierwszego gracze będą szukać promienia |
| `events/airdrop.yml` | `list.<id>.items / max-items` | `… / 9` | w każdym rodzaju: co leży, z jaką szansą, ile różnych rzeczy (`min-items`, `max-items`) |
| `events/airdrop.yml` | `call` | `enabled: false · currency: rubies · price: 100 · cooldown-minutes: 60` | gracz sam wzywa zrzut za rubiny przyciskiem w `/mapevents`. Na początku wyłączone |
| `events/secret-trader.yml` | `enabled / maps` | `true / []` | Wydarzenia: tajny handlarz; `maps` — Gdzie działa (1.6.0). [→](GUIDE.pl.md#secret-trader) |
| `events/secret-trader.yml` | `place` | `random` | `random` — losowe miejsce, `spots` — jedno z twoich |
| `events/secret-trader.yml` | `spots` | `[]` | twoje miejsca: stań i naciśnij przycisk, ile razy chcesz |
| `events/secret-trader.yml` | `hint` | `area` | co pisze czat: `exact` — dokładnie, `area` — w przybliżeniu, `none` — nic |
| `events/secret-trader.yml` | `stay-minutes` | `15` | ile minut stoi |
| `events/secret-trader.yml` | `goods-count` | `5` | ile różnych towarów bierze ze sobą z całej listy |
| `events/secret-trader.yml` | `goods` | `…` | `stock` — ile ma w sumie, `per-player` — ile może kupić jeden gracz, `weight` — im więcej, tym częściej się trafia |
| `events/contests.yml` | `enabled / command / maps` | `true / contest / []` | Wydarzenia: zawody; `maps` — Gdzie działa (1.6.0). [→](GUIDE.pl.md#contests) |
| `events/contests.yml` | `list.<id>.type: fish` | | złowione ryby |
| `events/contests.yml` | `list.<id>.type: ore` | | wykopana ruda |
| `events/contests.yml` | `list.<id>.type: wood` | | ścięte drewno |
| `events/contests.yml` | `list.<id>.type: mobs` | | zabite moby |
| `events/contests.yml` | `list.<id>.type: harvest` | | zebrane dojrzałe plony |
| `events/contests.yml` | `boss-bar / bar-color / min-score / prizes` | `false / YELLOW / 1 / …` | Pasek u góry; Nagrody za trzy miejsca |
| `events/boss.yml` | `enabled / min-players` | `true / 0` | Wydarzenia: boss; Graczy online, co najmniej. [→](GUIDE.pl.md#boss) |
| `events/boss.yml` | `arenas` | `[all]` | na których arenach: `[all]` – na wszystkich, `[pvp-1, pvp-2]` – na tych, puste – nigdzie |
| `events/boss.yml` | `list.<id>.mob / health / damage / speed / size` | `WITHER_SKELETON / 600 / 9 / 0.28 / 2` | jaki mob, ile zdrowia, jak bije, jak szybko chodzi i jaki jest duży |
| `events/boss.yml` | `list.<id>.money` | `20000` | pieniądze dla wszystkich, dzielone według obrażeń |
| `events/boss.yml` | `min-damage-percent` | `1` | kto zadał mniej niż ten procent, nagrody nie dostanie |
| `events/boss.yml` | `start-on` | `all` | `all` – na wszystkich zaznaczonych naraz, `random` – za każdym razem na jednej z nich |
| `events/boss.yml` | `no-pvp` | `false` | póki boss żyje, gracze na arenie się nie biją, żeby walczyć z nim razem; `false` — mogą, jak zawsze |
| `events/boss.yml` | `list.<id>.abilities` | `[lightning, shockwave, minions, rage]` | sztuczki: pioruny, odrzut, przyciąganie, podpalenie, trucizna, słudzy, szał pod koniec walki |
| `events/boss.yml` | `list.<id>.ability-seconds` | `10` | co ile sekund sztuczka |
| `events/death-chest.yml` | `enabled / arenas / start-on / min-players` | `true / [all] / random / 2` | Skrzynia śmierci; Na których arenach (1.6.0). [→](GUIDE.pl.md#death-chest) |
| `events/death-chest.yml` | `every-minutes / open-after-seconds / stay-minutes / list` | `180 / 120 / 5 / …` | Co ile minut; Otworzy się po, sekund; Zostaje, minut |
| `events/courier.yml` | `enabled / command / maps` | `true / courier / []` | Kurier; `maps` — Gdzie działa (1.6.0). [→](GUIDE.pl.md#courier) |
| `events/courier.yml` | `pay` | `base: 100 · per-100-blocks: 200 · max: 5000` | `base` płacą zawsze, `per-100-blocks` — za każde 100 bloków, `max` — nigdy więcej niż to |
| `events/courier.yml` | `min-distance / max-distance` | `150 / 600` | jak daleko bywa odbiorca |
| `events/courier.yml` | `time` | `base-seconds: 60 · seconds-per-100-blocks: 30` | ile jest czasu: `base-seconds` i jeszcze `seconds-per-100-blocks` |
| `events/courier.yml` | `per-day` | `5` | ile paczek dziennie; 0 — bez limitu |
| `events/courier.yml` | `lose-on-teleport / lose-on-death` | `true / true` | tracić paczkę przy teleporcie i przy śmierci |
| `game/windows.yml` | `<window>.title / title-color / frame / frame-lore / fill / fill-lore` | `…` | Własny wygląd nowych okien (1.6.0). [→](GUIDE.pl.md#window-looks) |
| `config.yml` | `map-events.enabled / command / aliases` | `true / mapevents / []` | wyłączyć i włączyć sobie PvP (1.6.0). [→](GUIDE.pl.md#event-schedule) |
| `clans/clans.yml` | `kit.every-hours / member-hours / levels` | `24 / 24 / 2, 3, 5, 6` | zestaw klanu: jak często, godziny w klanie, rzeczy według poziomu |

<!-- /1.5.4 -->
<a id="prices-and-shop"></a>
## shops/prices.yml i shops/shop.yml

**shops/prices.yml** — `default:` ceny na wszystkich mapach (`WHEAT: 2`); `maps: <mapa>:` własne ceny dla mapy, `0` — tam nie kupowane. Przedmioty spoza listy nie są kupowane. Nazwy: materiały Minecraft.

**shops/shop.yml** — `rows` menu, potem `items.<id>`: `slot`, `icon`, `name`, `lore`, `price`, `currency` (`""` — `donation-shop.currency`), `commands` (konsola, `%player%`), `permission` (kto może kupić), `once` (`true` — jeden zakup na gracza). Teksty w języku gracza: `{t:klucz}` — linia z `lang/*.yml`, `{key:<szablon>}` — nazwa klucza do tej skrzynki. Klucze do skrzynek w sklepie są przedmiotami (`... 1 item`). Od 1.3.4 to samo jest pogrupowane według map w `shops.<mapa>` (`hub`, `default`, własne), każdy sklep ma `title`, `rows` i `delivery` (`map` / `now`); towar może mieć własne `delivery`. Od 1.3.5: sklepy o dowolnej nazwie (`map:`, `permission`, `permission-name`, `hide-locked`, `discounts`) i pola towaru `permission-name`, `owned-permission`, `discounts` — zob. poradnik.
