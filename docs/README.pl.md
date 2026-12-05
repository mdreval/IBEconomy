<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · **Polski** · [Português](README.pt.md) · [Türkçe](README.tr.md) · [中文](README.zh.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a></p>

<p align="center">
  <a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" alt="Saldo na każdej mapie" height="110"></a>
  <a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" alt="Historia transakcji" height="110"></a>
  <br>
  <a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" alt="Bank" height="190"></a>
  <a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" alt="Czek" height="190"></a>
  <a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" alt="Najbogatsi gracze" height="190"></a>
</p>

# IB Economy

Plugin ekonomii z wieloma walutami dla serwerów Minecraft. Jedna waluta główna dla sklepów i prac, dowolna liczba dodatkowych (np. waluta za dotacje), osobne salda na każdej mapie, bank z odsetkami, czeki, wymiana walut, konta wspólne, ochrona przed dupem, kopie zapasowe i panel WWW. Darmowy; kod można czytać, ale kopiowanie i zmiany wymagają zgody autora.

## Funkcje

- **Wiele walut.** Każda waluta to plik w `currencies/`: nazwa, symbol, miejsca po przecinku, saldo startowe, limity, podatek od przelewu, odstęp, własna komenda (`/rubies`).
- **Salda na mapach.** Światy łączy się w mapy (Survival, Anarchia, Hub...). Waluta może mieć osobne saldo na każdej mapie albo jedno na cały serwer. Pieniądze zostają na swojej mapie: przelewy, bank, wspólne konta i czeki działają w obrębie jednej mapy, więc zarobionego na Anarchii nie wydasz na Survivalu.
- **Vault i VaultUnlocked.** Sklepy, prace, aukcje i rynki używają waluty głównej przez Vault; pluginy VaultUnlocked widzą wszystkie waluty.
- **Nagroda za czas gry.** Co N minut aktywnej gry gracz dostaje pieniądze (AFK się nie liczy). Różne kwoty według uprawnień.
- **Bank z odsetkami.** Oszczędności osobno od portfela, poziomy z pojemnością i odsetkami. Można wyłączyć. Gracze AFK nie dostają odsetek.
- **Czeki.** `/withdraw 1000` zamienia pieniądze w przedmiot. Każdy czek działa raz, więc zdupowana kopia jest bezwartościowa.
- **Wymiana.** `/exchange rubies dollars 5` po ustalonych kursach i tylko w dozwolonych kierunkach.
- **Konta wspólne.** Konta klanu lub miasta z właścicielem i członkami.
- **Ochrona przed anomaliami.** Admini dostają ostrzeżenie, gdy gracz w krótkim czasie dostanie za dużo; opcjonalne automatyczne zamrożenie.
- **Ochrona przed multikontami.** Nowy gracz może oddawać pieniądze (`/pay`, czeki, wspólne konta) dopiero po `pay.min-playtime-minutes` minutach gry (domyślnie 60), więc multikonta nie mogą zasilać konta głównego.
- **Kopie zapasowe.** Automatyczne kopie CSV wszystkich sald, przywracanie jedną komendą: `/ibeconomy restore`.
- **Panel WWW.** Podgląd w przeglądarce tylko do odczytu: sumy, ranking, salda i historia gracza. Logowanie tokenem.
- **Discord.** Duże przelewy i akcje adminów na kanał przez webhook.
- **Działa obok CMI, EssentialsX i innych.** Zobacz [Tryb zgodności](#tryb-zgodności).
- **Import** z CMI, XConomy, TheNewEconomy, EasyEco, EssentialsX, PlayerPoints i dowolnej ekonomii Vault.
- **10 języków**: angielski, rosyjski, ukraiński, niemiecki, hiszpański, francuski, polski, portugalski, turecki, chiński. Każdy gracz może widzieć wiadomości w języku swojej gry.
- **Folia** od pierwszego dnia.
- **Sieci serwerów** (BungeeCord, Velocity, Waterfall): jedno ustawienie włącza wspólne pieniądze na wszystkich serwerach. Domyślnie wyłączone — pojedynczy serwer nie potrzebuje MySQL.
- **Skarbiec serwera (1.1).** Podatki, opłaty i przegrane nie znikają, tylko trafiają do skarbca; z niego admini wypłacają nagrody i pożyczki.
- **Finanse (1.1).** Pożyczki z odsetkami i karą za zwłokę, lokaty terminowe, podatek od bogactwa, podatek za nieaktywność, `/eco undo` i statystyki gospodarki.
- **Mechaniki gry (1.1).** Utrata pieniędzy po śmierci na wybranych mapach, nagrody za głowy, codzienna nagroda z serią, loteria, rzut monetą.
- **Handel (1.1).** `/sell` i `/worth` z cenami na mapę i dziennym limitem, sklep za walutę dotacji, płatności cykliczne (czynsz za działkę, składka VIP), czeki imienne, fizyczne monety z ochroną przed dupowaniem.
- **Integracje (1.1).** Skarbiec klanu i miasta (SimpleClans, Towny...), komendy bota Discord przez DiscordSRV, `/ibe open` dla NPC i hologramów, nazwy map w wielu językach, ActionBar i dźwięk przy wpływach, dzienny limit przelewów.
- **Handel (1.1.2).** Bezpieczne okno `/trade` na przedmioty i pieniądze, tabliczki sklepu `[Buy]` `[Sell]` `[Trade]` jak w EssentialsX, menu `/pay` z głowami graczy, zmienne ceny `/sell`.
- **Dotacje (1.1.2).** Doładowanie ze strony: sklep sprzedaje tylko walutę dotacji i wykonuje komendę z konsoli; gracze nie mogą jej użyć, ta sama płatność nigdy nie zostanie wydana dwa razy.
- **Topki (1.1.2).** Wbudowane hologramy topki (ogólna, tydzień, dzień), publiczna strona topki na własnym porcie, wykresy w panelu WWW.

## Zrzuty ekranu

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Saldo na każdej mapie"><br><sub>Saldo na każdej mapie</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Nagroda za czas gry"><br><sub>Nagroda za czas gry</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Najbogatsi gracze"><br><sub>Najbogatsi gracze</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Bank"><br><sub>Bank</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Czek"><br><sub>Czek</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Realizacja czeku"><br><sub>Realizacja czeku</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="Historia transakcji"><br><sub>Historia transakcji</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Kursy wymiany"><br><sub>Kursy wymiany</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Menu admina"><br><sub>Menu admina</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Wspólne konta"><br><sub>Wspólne konta</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Informacje o pluginie"><br><sub>Informacje o pluginie</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Placeholdery na scoreboardzie"><br><sub>Placeholdery na scoreboardzie</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/14-discord-bot.png" alt="Bot Discord: !balance i !top"><br><sub>Bot Discord: !balance i !top</sub></td><td align="center" width="50%"><img src="images/screenshots/13-discord-notifications.png" alt="Discord: duże przelewy i działania adminów"><br><sub>Discord: duże przelewy i działania adminów</sub><br><br><img src="images/screenshots/15-pay-confirm.png" alt="Potwierdzenie dużego przelewu"><br><sub>Potwierdzenie dużego przelewu</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/16-eco-stats.png" alt="Statystyki gospodarki: /eco stats"><br><sub>Statystyki gospodarki: /eco stats</sub></td><td align="center" width="50%"><img src="images/screenshots/17-discord-top-maps.png" alt="Discord: !top dla kilku map"><br><sub>Discord: !top dla kilku map</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/18-history-undo.png" alt="Historia: kliknij wiersz, aby cofnąć"><br><sub>Historia: kliknij wiersz, aby cofnąć</sub></td><td align="center" width="50%"><img src="images/screenshots/21-term-deposits.png" alt="Lokaty z przyciskiem [Zamknij przed terminem]"><br><sub>Lokaty z przyciskiem [Zamknij przed terminem]</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/19-donation-shop.png" alt="Sklep dotacji"><br><sub>Sklep dotacji</sub></td><td align="center" width="50%"><img src="images/screenshots/20-personal-banknote.png" alt="Czek imienny"><br><sub>Czek imienny</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/22-loan.png" alt="Pożyczki"><br><sub>Pożyczki</sub></td><td align="center" width="50%"><img src="images/screenshots/23-lottery.png" alt="Loteria"><br><sub>Loteria</sub><br><br><img src="images/screenshots/24-daily-sell.png" alt="Codzienna nagroda i /sell"><br><sub>Codzienna nagroda i /sell</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/26-trade-window.png" alt="Bezpieczna wymiana: obie połowy okna"><br><sub>Bezpieczna wymiana: obie połowy okna</sub></td><td align="center" width="50%"><img src="images/screenshots/25-trade-request.png" alt="Prośba o wymianę z przyciskami"><br><sub>Prośba o wymianę z przyciskami</sub><br><br><img src="images/screenshots/27-trade-amount.png" alt="Wpisywanie własnej kwoty"><br><sub>Wpisywanie własnej kwoty</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/28-hologram-top.png" alt="Hologram: najbogatsi gracze"><br><sub>Hologram: najbogatsi gracze</sub></td><td align="center" width="50%"><img src="images/screenshots/29-hologram-week.png" alt="Hologram: najwięcej zarobili w tym tygodniu"><br><sub>Hologram: najwięcej zarobili w tym tygodniu</sub><br><br><img src="images/screenshots/30-hologram-day.png" alt="Hologram: najwięcej zarobili dziś"><br><sub>Hologram: najwięcej zarobili dziś</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/31-sign-buy.png" alt="Tabliczka [Buy]"><br><sub>Tabliczka [Buy]</sub></td><td align="center" width="50%"><img src="images/screenshots/32-sign-trade.png" alt="Tabliczka [Trade] na skrzyni"><br><sub>Tabliczka [Trade] na skrzyni</sub></td></tr>
</table>

## Wymagania

| | |
|---|---|
| Serwer | Spigot, Bukkit, Paper, Purpur, Folia, Youer (i inne hybrydy zgodne z Bukkit) |
| Minecraft | 1.21.x i 26.x — każda wersja jest automatycznie uruchamiana na Paper 1.21.11 i najnowszym Paper 26.x |
| Java | 21 lub nowsza (serwery Minecraft 26.x działają na Javie 25) |
| Opcjonalnie | Vault lub VaultUnlocked, PlaceholderAPI |

## Instalacja

1. Wrzuć `IBEconomy-<wersja>.jar` do `plugins/`.
2. Zainstaluj Vault lub VaultUnlocked, jeśli sklepy i prace używają Vault (prawie wszystkie).
3. Uruchom serwer. Plugin utworzy `plugins/IBEconomy/` z `config.yml`, `currencies/` i `lang/`.
4. Ustaw mapy w `world-groups` i język w `language`, potem `/ibeconomy reload`.

Jeśli masz inny plugin ekonomii (CMI, EssentialsX, EasyEco...), najpierw przeczytaj [Tryb zgodności](#tryb-zgodności).

## Przejście z innego pluginu

1. Zainstaluj IB Economy obok starego pluginu.
2. Uruchom serwer i wpisz jedną z komend:
   - `/ibe import easyeco` — salda i mapy z EasyEco (mapy są kopiowane, gdy `world-groups` jest puste);
   - `/ibe import essentials` — z `userdata` EssentialsX;
   - `/ibe import playerpoints rubies` — PlayerPoints do waluty rubies;
   - `/ibe import vault CMI` — z dowolnego pluginu ekonomii zarejestrowanego w Vault.
   - `/ibe import cmi`, `/ibe import xconomy`, `/ibe import tne` — prosto z ich bazy SQLite (tabela znajduje się sama).
3. Sprawdź podgląd i potwierdź `/ibe confirm` w ciągu 30 sekund.
4. Usuń stary plugin (lub wyłącz w nim ekonomię) i zrestartuj serwer.

## Tryb zgodności

Klucz `economy-provider` w `config.yml` decyduje, kto przechowuje **główne** pieniądze:

| Wartość | Co się dzieje |
|---|---|
| `ibeconomy` | Pieniądze trzyma IB Economy, rejestruje się w Vault i przejmuje `/balance`, `/pay`, `/baltop`. Zalecane. |
| `CMI`, `Essentials`, `XConomy`, ... | Walutę główną trzyma wskazany plugin. IB Economy czyta i zmienia ją przez Vault, nie rejestruje własnych `/balance` i `/pay`, ale nadal daje dodatkowe waluty, bank, czeki, nagrody i placeholdery. |
| `auto` | Jeśli znajdzie inny plugin ekonomii, to on trzyma walutę główną, w przeciwnym razie IB Economy. |

Te same pieniądze może trzymać tylko jeden plugin, dlatego to jedna wartość, a nie lista przełączników.

## Sieć serwerów (BungeeCord, Velocity)

Pojedynczy serwer nie musi tu nic robić: tryb sieci jest domyślnie wyłączony, MySQL nie jest potrzebny.

Dla kilku serwerów za BungeeCord, Velocity lub Waterfall ze wspólnymi pieniędzmi:

1. Utwórz jedną bazę MySQL lub MariaDB.
2. Na każdym serwerze ustaw `storage.type: mysql` i te same dane połączenia.
3. Na każdym serwerze ustaw `network.enabled: true` i unikalne `network.server-name` (`survival`, `skyblock`, ...).
4. Pliki `currencies/` i `world-groups` muszą być takie same na wszystkich serwerach.
5. Zrestartuj serwery. `/ibeconomy info` pokaże „Sieć: włączona”.

| Klucz | Domyślnie | Znaczenie |
|---|---|---|
| `network.enabled` | `false` | Włączyć tryb sieci |
| `network.server-name` | `""` | Unikalna nazwa tego serwera |
| `network.sync` | `database` | Jak serwery dowiadują się o zmianach: `database` — przez tabelę `ibeco_sync` w tej samej bazie, nic nie trzeba instalować, ok. 0,5 s opóźnienia; `redis` — przez Redis Pub/Sub, natychmiast, potrzebny serwer Redis |
| `network.poll-millis` | `500` | Jak często sprawdzać zmiany przy `sync: database` |
| `network.redis.host` · `port` · `username` · `password` · `channel` | `localhost` · `6379` · `""` · `""` · `ibeconomy` | Połączenie z Redis |

Jak to działa: każda zmiana salda od razu trafia do bazy jako jedno atomowe polecenie, więc pieniądze nie giną i nie da się ich wydać dwa razy, nawet gdy gracz używa dwóch serwerów jednocześnie. Pozostałe serwery dostają krótką wiadomość „saldo się zmieniło” i odczytują je ponownie. Przelew do gracza na innym serwerze działa, a wiadomość „otrzymałeś pieniądze” dotrze tam, gdzie on jest. Ranking, historia, czeki, konta wspólne i zamrożenia ochrony też są wspólne. Na samym proxy nic nie trzeba instalować.

## Nowości w 1.1.5

Podmień jar i zrestartuj serwer. Nowa sekcja `join-message` sama dopisze się do `config.yml` i będzie **włączona**.

- **Powitanie przy wejściu.** Gdy gracz wchodzi (z AuthMe — po `/login`), widzi swoją głowę z bloczków, a obok: pieniądze na każdej mapie, rubiny i inne wspólne waluty, oszczędności w banku, miejsce w topce, niespłaconą pożyczkę, nagrodę dnia i przyciski **[Bank] [Nagroda] [Historia]**. Tekst jest w języku z `language`, we wszystkich 10 językach.
- **Mapy bez pieniędzy są pomijane.** `hide-maps` (domyślnie `hub, lobby, spawn`) nie są nigdy pokazywane, `maps` wybiera mapy ręcznie, `hide-empty-maps: true` pomija mapy, na których gracz nic nie ma.
- **Głowa:** obrazek 8×8 z `head.url` (mc-heads.net po nicku). Jeśli się nie wczyta — twarz Steve'a; `head.enabled: false` — sam tekst.
- **Nagroda dnia na właściwą mapę.** W hubie `/daily` pokazuje przyciski map, a gracz wybiera, dokąd trafi nagroda; `/daily <mapa>` wysyła ją od razu. Hub: `daily.hub-maps` (domyślnie `hub, lobby, spawn`); dozwolone mapy: `daily.reward-maps` (puste — wszystkie mapy z `world-groups`).
- `/ibeconomy welcome [gracz]` — zobacz powitanie bez ponownego wejścia.
- **Nowe placeholdery:** `%ibeco_balances%` / `%ibeco_balances_<waluta>%` — pieniądze na wszystkich mapach w jednej linii (`Survival: $12,450 · Anarchy: $3,120`), `%ibeco_bank%` / `%ibeco_bank_<mapa>%` — oszczędności w banku. `%ibeco_balances%` działa też przy `join-message.enabled: false`. Mapy: `join-message.maps` (puste — wszystkie mapy z `world-groups`) bez `join-message.hide-maps`; nazwy z `group-names`; mapy z zerem też są pokazywane.

<p align="center"><img src="images/screenshots/36-join-greeting.png?v=2" alt="Powitanie przy wejściu" width="640"><br><sub>Powitanie przy wejściu</sub></p>

<p align="center"><img src="images/screenshots/37-daily-map-choice.png" alt="W hubie /daily pyta, na którą mapę trafi nagroda" width="640"><br><sub>W hubie /daily pyta, na którą mapę trafi nagroda</sub></p>

**Masz CMI?** CMI też wita graczy (`Motd: welcomeMessage` w `plugins/CMI/config.yml`); przy starcie IB Economy przypomni o tym w konsoli. Zostaw jedno powitanie:

- powitanie IB Economy — w `config.yml` CMI ustaw `Motd: none` i wykonaj `/cmi reload`; jeśli `joinServer` w `plugins/CMI/Settings/EventCommands.yml` wykonuje `cmi ctext ...`, ustaw tam też `Enabled: false`;
- powitanie CMI — ustaw `join-message.enabled: false` i wstaw placeholdery IB Economy do tekstu `welcomeMessage` w `plugins/CMI/CustomText.yml`, na przykład:

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## Nowości w 1.1.4

Podmień jar i zrestartuj serwer. `config.yml` zaktualizuje się sam: w `update-check` stare `interval-hours` zmieni się w `interval-seconds` i dojdzie `github-fallback`; pozostałe ustawienia zostają.

- **Sprawdzanie aktualizacji działa na większej liczbie serwerów.** Spigot jest odpytywany tak jak robią to inne pluginy; w 1.1.2–1.1.3 na niektórych silnikach (np. Youer) zapytanie mogło po cichu się nie udać i powiadomienie się nie pojawiało.
- **GitHub Releases jako zapas.** Jeśli Spigot nie odpowie, plugin sprawdza GitHub Releases (`github-fallback: true`); przycisk [Pobierz] prowadzi wtedy na GitHub.
- **Błędy są widoczne.** Gdy sprawdzanie się nie uda, konsola raz pokazuje przyczynę (kod HTTP lub błąd) i linię, gdy znów działa.
- **`/ibeconomy update`** — sprawdź od razu i zobacz odpowiedź (działa nawet przy `enabled: false`).
- **Interwał w sekundach:** `interval-seconds` (minimum 60): `600` = 10 minut, `1800` = 30 minut, `3600` = 1 godzina (domyślnie), `10800` = 3 godziny. Sprawdzanie jest domyślnie włączone, nawet gdy w `config.yml` brakuje sekcji.
- **Menu admina:** salda gracza mają przycisk **← Wstecz** do listy graczy, a historia otwarta stamtąd — przycisk Wstecz do sald.

## Nowości w 1.1.2

Każda funkcja ma własną sekcję w `config.yml` z `enabled: true/false`. Po aktualizacji nowe sekcje są **automatycznie dopisywane na końcu twojego config.yml**, a nowe teksty do `lang/*.yml`. Uruchom serwer ponownie w całości (nie `/reload`).

| Funkcja | Sekcja `config.yml` | Domyślnie | Komendy |
|---|---|---|---|
| Bezpieczna wymiana: wspólne okno na przedmioty i pieniądze, potwierdzają obaj, przedmioty wracają po zamknięciu lub wyjściu | `trade` | wł. | `/trade <gracz>` |
| Tabliczki sklepu jak w EssentialsX: `[Buy]`, `[Sell]` (serwer) i `[Trade]` (sklep gracza na skrzyni) | `signs` | wł. | — |
| Menu `/pay`: głowy graczy → kwota → potwierdzenie | `pay-menu` | wł. | `/pay` |
| Zmienne ceny `/sell`: spadają, gdy przedmiot dużo się sprzedaje, i wracają co godzinę | `sell.floating` | wył. | `/worth` |
| Doładowanie waluty dotacji ze strony (tylko konsola) | `donations` | wł. | `ibtopup` |
| Hologramy topki: najbogatsi, najwięcej zarobili w tygodniu, dziś | `holograms` | wł. | `/ibholo` |
| Publiczna strona topki dla graczy, własny port 8156 | `public-top` | wł. | — |
| Sprawdzanie aktualizacji: konsola i admini przy wejściu dostają informację o nowej wersji z linkiem do pobrania (Spigot; GitHub Releases, gdy Spigot nie odpowiada). Ręcznie: `/ibeconomy update` | `update-check` | wł. | — |
| Powitanie przy wejściu: głowa, pieniądze na każdej mapie (bez huba), bank, top, pożyczka, nagroda dnia i przyciski. Sprawdź: `/ibeconomy welcome` | `join-message` | wł. | — |
| Wykresy w panelu WWW: dzień, tydzień, miesiąc, pół roku | `stats` | wł. | panel WWW |
| Import z CMI, XConomy, TheNewEconomy | — | — | `/ibe import cmi\|xconomy\|tne` |

**Tabliczki sklepu.** Linia 1 — `[Buy]`, `[Sell]` lub `[Trade]`; linia 2 — ilość; linia 3 — id przedmiotu (`diamond`) lub `hand` (przedmiot z ręki, z zaklęciami i nazwą); linia 4 — cena, dla `[Trade]` `B 100 : S 60` (cena kupna i sprzedaży). Po cenie można podać walutę: `100 rubies`. `[Trade]` stawia się na skrzyni lub beczce: PPM kupuje z niej, LPM sprzedaje do niej, pieniądze dostaje właściciel. Cudzej skrzyni sklepu nie można otworzyć, zniszczyć, wysadzić ani opróżnić lejem.

**Doładowanie ze strony.** W sklepie (Tebex, EasyDonate, własna strona) ustaw komendę konsoli `ibtopup {player} {amount} {payment_id}`. Sklep sprzedaje tylko walutę; rangi i zestawy gracze kupują w grze w `/donateshop`. Wykonać ją może tylko konsola lub RCON (`donations.console-only: true`); nikt nie ma `ibeconomy.topup`, nawet OP. Opcjonalny bonus od kwoty (`donations.bonus`) i ogłoszenie na czacie.

**Hologramy.** Stań w wybranym miejscu i wpisz `/ibholo create <nazwa> top`, `week` lub `day`, opcjonalnie z walutą i mapą: `/ibholo create spawn top dollars survival`. Są też `move`, `delete`, `list`, `refresh`. Plugin hologramów nie jest potrzebny (TextDisplay); zapis w `holograms.yml`, odświeżanie co minutę. Tydzień liczy się od poniedziałku, dzień od północy; które operacje liczą się jako zarobek — w `holograms.earn-types`. Mapa może być dowolna, nie tylko ta, na której stoisz: postaw w hubie hologram z topką Anarchii — `/ibholo create anarchy_top top anarchy` — albo zmień mapę istniejącego przez `/ibholo set <nazwa> map <mapa>` (`here` — mapa, na której stoi). Walutę i mapę można podać w dowolnej kolejności. Od 1.1.3 nie ma limitu: stawiaj dowolnie wiele hologramów dowolnego rodzaju na dowolnych mapach. Nazwę można pominąć — `/ibholo create top` nada `top-1`, `top-2` itd.; zajęta nazwa nie przenosi już starego hologramu, tylko podpowiada wolną. Wszystkie hologramy odświeżają się co minutę (`refresh-minutes`). Przelewy między graczami (`/pay`, `/trade`, tabliczki `[Trade]`) nie liczą się jako zarobek; dodaj `PAY_IN` do `earn-types`, aby je liczyć.

**Publiczna strona topki.** Działa sama, bez panelu administratora: `http://<ip-serwera>:8156/` — topka ogólna, tygodniowa i dzienna, zakładki walut i map, głowy graczy. Otwórz port u hostingu, aby udostępnić link; `public-top.enabled: false` ją wyłącza.

## Nowości w 1.1

Każda funkcja poniżej ma własną sekcję w `config.yml` z `enabled: true/false`; wyłączona funkcja nie rejestruje komend i nic nie robi. Po aktualizacji z 1.0 nowe sekcje **są automatycznie dopisywane na końcu twojego config.yml** (twoje ustawienia i komentarze zostają). Zmień wartości i wykonaj `/ibeconomy reload`.

| Funkcja | Sekcja `config.yml` | Domyślnie | Komendy |
|---|---|---|---|
| Skarbiec serwera: zbiera podatki i opłaty, wypłaca nagrody i pożyczki | `treasury` | wł. | `/treasury` |
| Podatek od bogactwa: procent od nadwyżki ponad próg | `wealth-tax` | wył. | — |
| Podatek za nieaktywność dla graczy nieobecnych od N dni | `inactive-tax` | wył. | — |
| Pożyczki z odsetkami, terminem, karą za zwłokę i blokadą przelewów | `loans` | wył. | `/loan` |
| Lokaty terminowe: pieniądze zablokowane na N dni na wyższy procent | `term-deposits` | wył. | `/termdeposit` |
| Cofnięcie dowolnej operacji po numerze z historii | `undo` | wł. | `/eco undo <nr>` |
| Statystyki gospodarki: ile pieniędzy powstało i ubyło, według typu | `stats` | wł. | `/eco stats [dni]`, panel WWW |
| Utrata pieniędzy po śmierci na wybranych mapach (zabójcy, czekiem lub do skarbca) | `death-loss` | wył. | — |
| Nagrody za głowy graczy | `bounty` | wył. | `/bounty` |
| Codzienna nagroda z premią za serię i mnożnikami według uprawnień | `daily` | wł. | `/daily` |
| Loteria z osobną pulą na każdej mapie | `lottery` | wył. | `/lottery` |
| Rzut monetą między dwoma graczami | `coinflip` | wył. | `/coinflip` |
| Sprzedaż przedmiotów serwerowi, ceny na mapę w `prices.yml`, dzienny limit | `sell` | wył. | `/sell`, `/worth` |
| Sklep za walutę dotacji z `shop.yml` | `donation-shop` | wył. | `/donateshop` |
| Płatności cykliczne: czynsz za działkę według bloków, składka VIP | `subscriptions` | wył. | `/subscriptions` |
| Fizyczne monety z rejestrem emisji przeciw dupowaniu | `coins` | wył. | `/coins` |
| Skarbiec klanu lub miasta (dowolny plugin klanów przez PlaceholderAPI) | `clans` | wył. | `/clanbank` |
| Komendy bota Discord przez DiscordSRV | `discord-bot` | wył. | `!balance`, `!top` |
| ActionBar i dźwięk przy wpływach | `notifications` | wł. | — |
| Dzienny limit przelewów dla każdej waluty | `pay-limit` | wył. | — |

Ponadto nowe: czeki imienne `/withdraw <kwota> [waluta] <gracz>` (`banknotes.personal`), nazwy map w wielu językach w `group-names` (`survival_group: {en: Survival, pl: Przetrwanie}`), `network.run-global-tasks` (w sieci podatki, loterię i lokaty liczy tylko jeden serwer), `/ibe open <gracz> <menu>` dla NPC i hologramów (Citizens, FancyNpcs, DecentHolograms: uruchamiać jako komendę konsoli) oraz `#nr` na początku każdego wiersza historii dla `/eco undo`.

**Nie mylić:** **czek** (`/withdraw`, od 1.0, włączony) to kartka z kwotą, realizowana raz prawym kliknięciem; **rzut monetą** (`/coinflip`, wyłączony) to nie przedmiot, lecz zakład 50/50 między dwoma graczami; **fizyczne monety** (`/coins`, wyłączone) to pieniądze w postaci złotych przedmiotów (1, 10, 100), które układają się w stosy. Czeki imienne są domyślnie włączone (`banknotes.personal: true`).

## Komendy

### Gracze

| Komenda | Aliasy | Działanie | Uprawnienie |
|---|---|---|---|
| `/balance [gracz] [waluta]` | `bal`, `money` | Saldo na obecnej mapie; z walutą — na wszystkich mapach | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <gracz> <kwota> [waluta]` | | Przelew. Duże kwoty wymagają potwierdzenia | `ibeconomy.pay` |
| `/pay * <kwota>` | | Zapłać każdemu graczowi online | `ibeconomy.pay.all` |
| `/baltop [waluta] [mapa] [strona] [text]` | `balancetop`, `moneytop` | Najbogatsi gracze (menu lub czat). W dowolnej kolejności: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — na czacie zamiast menu | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Przyjmuj lub odrzucaj przelewy | `ibeconomy.paytoggle` |
| `/withdraw <kwota> [waluta]` | `banknote` | Wystaw czek | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <kwota\|all>\|upgrade\|info]` | | Bank; bez argumentów otwiera menu | `ibeconomy.bank` |
| `/exchange <z> <na> <kwota>` | `convert` | Wymiana walut | `ibeconomy.exchange` |
| `/payrequest <gracz> <kwota> [waluta]` | `requestmoney` | Poproś o zapłatę (przyciski Zapłać / Odrzuć) | `ibeconomy.payrequest` |
| `/history [waluta] [strona]` | `transactions` | Własna historia w menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Konta wspólne: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Komenda dodatkowej waluty (ustawiana w jej pliku) | `ibeconomy.balance` |
| `/withdraw <kwota> [waluta] <gracz>` | | Czek imienny: zrealizować go może tylko ten gracz | `ibeconomy.banknote.personal` |
| `/loan [take <kwota>\|repay [kwota\|all]]` | `credit` | Pożyczka | `ibeconomy.loan` |
| `/termdeposit [open <plan> <kwota>\|close <nr>]` | `term` | Lokaty terminowe | `ibeconomy.termdeposit` |
| `/daily` | `reward` | Codzienna nagroda | `ibeconomy.daily` |
| `/lottery [buy [ilość]]` | `lotto` | Loteria | `ibeconomy.lottery` |
| `/bounty [list\|set <gracz> <kwota>\|<gracz>]` | `hunt` | Nagrody za głowy | `ibeconomy.bounty` |
| `/coinflip <gracz> <kwota>` · `accept\|deny <gracz>` | `cf` | Rzut monetą | `ibeconomy.coinflip` |
| `/sell [hand\|all\|<przedmiot>]` · `/worth [przedmiot]` | | Sprzedaj przedmioty serwerowi, sprawdź ceny | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop` | `dshop` | Sklep dotacji | `ibeconomy.shop` |
| `/subscriptions` | `subs` | Twoje płatności cykliczne | `ibeconomy.subscriptions` |
| `/coins withdraw <kwota>` · `deposit [hand\|all]` | `coin` | Fizyczne monety | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <kwota>]` | `cbank` | Skarbiec klanu (wypłata: tylko lider) | `ibeconomy.clanbank` |
| `/pay` |  | Bez argumentów: menu z głowami graczy online → kwota → potwierdzenie | `ibeconomy.pay` |
| `/trade <gracz>` · `accept` · `deny` | `ibtrade` | Bezpieczna wymiana przedmiotów i pieniędzy | `ibeconomy.trade` |

### Admini

| Komenda | Działanie |
|---|---|
| `/eco give\|take\|set <gracz> <kwota> [waluta] [mapa]` | Zmień saldo. Dodaj `order:<id>` dla sklepów z dotacjami: to samo zamówienie nigdy nie zostanie wydane dwa razy |
| `/eco reset <gracz> [waluta] [mapa]` | Przywróć saldo startowe |
| `/eco history <gracz> [strona] [waluta]` | Historia operacji |
| `/rubies give\|take\|set <gracz> <kwota>` | To samo dla dodatkowej waluty |
| `/ibeconomy reload` | Przeładuj konfigurację, waluty i teksty |
| `/ibeconomy info` · `currencies` · `groups` | Stan, lista walut, lista map |
| `/ibeconomy reset <waluta> <mapa\|all> <kwota> [--force]` | Wipe waluty na mapie. Chronione waluty wymagają `--force` |
| `/ibeconomy startbalance <waluta> <mapa> <kwota\|default>` | Saldo startowe nowych graczy na mapie |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Import sald (CMI, XConomy i TNE z ich bazy SQLite) |
| `/ibeconomy hide\|unhide <gracz>` | Ukryj gracza w rankingu |
| `/ibeconomy menu` | Menu admina: gracze → salda, kliknij, aby dać lub zabrać; „← Wstecz” wraca do listy graczy |
| `/ibeconomy update` | Sprawdź nową wersję od razu |
| `/ibeconomy welcome [gracz]` | Pokaż powitanie przy wejściu |
| `/ibeconomy backup` · `backups` · `restore <plik>` | Kopie zapasowe |
| `/ibeconomy freeze\|unfreeze <gracz>` · `frozen` | Ochrona: zamroź pieniądze gracza |
| `/ibeconomy confirm` · `cancel` | Potwierdź lub anuluj wipe, import albo przywrócenie |
| `/eco undo <nr>` | Cofnij operację (`#nr` z `/eco history`); przelew wraca do nadawcy. `/eco undo <gracz>` pokaże ostatnie operacje gracza; wiersze `/eco history` są klikalne |
| `/eco stats [dni]` | Statystyki gospodarki: sumy, pieniądze utworzone i usunięte według typu |
| `/treasury` · `give <gracz> <kwota> [waluta] [mapa]` · `take <kwota> [waluta] [mapa]` | Skarbiec serwera |
| `/lottery draw` | Rozlosuj loterię teraz |
| `/loan info <gracz>` · `forgive <gracz>` | Zobacz lub umorz pożyczkę gracza |
| `/ibeconomy open <gracz> <top\|history\|bank\|shop\|komenda...>` | Otwórz menu graczowi (NPC, hologram, przycisk) |
| `/ibholo create [nazwa] top\|week\|day [waluta] [mapa]` · `move` · `delete` · `list` · `refresh` | Hologramy topki dowolnej mapy (także `/ibe holo`); `/ibholo set <nazwa> map\|currency\|type\|size <wartość>` zmienia istniejący |
| `ibtopup <gracz> <kwota> [id-płatności]` | Doładowanie dotacji z konsoli lub strony; ten sam id płatności nigdy nie jest wydany dwa razy |

Zamiast `/ibeconomy` można pisać `/ibe` lub `/ibeco`. Każda akcja admina trafia do `admin-actions.log`.

<p align="center"><img src="images/screenshots/38-baltop-text.png" alt="/baltop anarchy text — top jednej mapy na czacie" width="640"><br><sub>/baltop anarchy text — top jednej mapy na czacie</sub></p>

## Uprawnienia

| Uprawnienie | Domyślnie | Znaczenie |
|---|---|---|
| `ibeconomy.balance` | wszyscy | `/balance` |
| `ibeconomy.balance.others` | wszyscy | Podgląd sald innych |
| `ibeconomy.pay` | wszyscy | `/pay` |
| `ibeconomy.baltop` | wszyscy | `/baltop` |
| `ibeconomy.paytoggle` | wszyscy | `/paytoggle` |
| `ibeconomy.banknote` | wszyscy | `/withdraw` |
| `ibeconomy.bank` | wszyscy | `/bank` |
| `ibeconomy.exchange` | wszyscy | `/exchange` |
| `ibeconomy.payrequest` | wszyscy | `/payrequest` |
| `ibeconomy.history` | wszyscy | `/history` |
| `ibeconomy.account` | wszyscy | `/account` |
| `ibeconomy.pay.all` | op | `/pay *` |
| `ibeconomy.eco` | op | `/eco` i podkomendy admina w komendach walut |
| `ibeconomy.eco.history` | op | `/eco history` |
| `ibeconomy.admin` | op | `/ibeconomy` i wszystko powyżej |
| `ibeconomy.protection.alerts` | op | Otrzymuj ostrzeżenia ochrony |
| `ibeconomy.protection.bypass` | nikt | Nigdy nie jest zamrażany automatycznie |
| `ibeconomy.bypass.tax` | nikt | Bez podatku od przelewu |
| `ibeconomy.bypass.cooldown` | nikt | Bez odstępu między przelewami |
| `ibeconomy.bypass.playtime` | op | Może przelewać przed `pay.min-playtime-minutes` |
| `ibeconomy.top.exempt` | nikt | Nigdy nie widać w rankingu |
| `ibeconomy.banknote.personal` | wszyscy | Czeki imienne |
| `ibeconomy.loan` · `termdeposit` · `daily` · `lottery` · `bounty` · `coinflip` | wszyscy | Komendy graczy 1.1 |
| `ibeconomy.sell` · `worth` · `shop` · `subscriptions` · `coins` · `clanbank` | wszyscy | Komendy graczy 1.1 |
| `ibeconomy.eco.undo` · `eco.stats` | op | `/eco undo`, `/eco stats` |
| `ibeconomy.treasury` · `treasury.manage` | op | Podgląd i zarządzanie skarbcem |
| `ibeconomy.loan.admin` · `lottery.admin` | op | `/loan info\|forgive`, `/lottery draw` |
| `ibeconomy.open` | op | `/ibeconomy open` |
| `ibeconomy.tax.exempt` | nikt | Bez podatku od bogactwa |
| `ibeconomy.deathloss.exempt` | nikt | Bez utraty pieniędzy po śmierci |
| `ibeconomy.bounty.exempt` | nikt | Nie można wyznaczyć nagrody za głowę |
| `ibeconomy.bypass.paylimit` | nikt | Bez dziennego limitu przelewów |
| `ibeconomy.daily.vip` · `daily.premium` | nikt | Mnożniki codziennej nagrody (`daily.multipliers`, można dodać dowolne uprawnienie) |
| `ibeconomy.trade` | wszyscy | `/trade` |
| `ibeconomy.sign.use` | wszyscy | Korzystanie z tabliczek sklepu |
| `ibeconomy.sign.create.trade` | wszyscy | Tworzenie własnej tabliczki `[Trade]` |
| `ibeconomy.sign.create.buy` · `sign.create.sell` | op | Tworzenie tabliczek serwera `[Buy]` i `[Sell]` |
| `ibeconomy.sign.admin` | op | Otwieranie i niszczenie cudzych skrzyń i tabliczek sklepów |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.update.notify` | op | Informacja przy wejściu o nowej wersji IB Economy |
| `ibeconomy.topup` | nikt | `ibtopup` od gracza (tylko przy `donations.console-only: false`); konsola go nie potrzebuje |

Wszystkie uprawnienia administracyjne 1.1 są w `ibeconomy.admin`. Przykłady dla LuckPerms: `/lp group default permission set ibeconomy.coinflip false` (wyłączyć komendę graczom), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Zwykli gracze nie mogą zmieniać cudzych sald: każda taka komenda wymaga `ibeconomy.eco` lub `ibeconomy.admin`.

**Ukrywanie adminów w rankingu.** Daj graczowi lub grupie `ibeconomy.top.exempt`, a zniknie ze wszystkich rankingów: `/baltop`, menu rankingu, placeholderów rankingu i panelu WWW. Jego pieniądze pozostają nietknięte, a własne komendy salda działają normalnie. Przykład dla LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Po odebraniu uprawnienia (lub ustawieniu `false`) gracz wraca do rankingu, gdy tylko wejdzie na serwer lub otworzy `/baltop`. Uwaga: `*` obejmuje też to uprawnienie, więc właściciel z `*` jest ukryty; aby zostać w rankingu, ustaw je jawnie: `/lp group owner permission set ibeconomy.top.exempt false`.

## Placeholdery (PlaceholderAPI)

| Placeholder | Wartość |
|---|---|
| `%ibeco_balance%` | Waluta główna na obecnej mapie |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` |
| `%ibeco_balance_<waluta>%` | Inna waluta, np. `%ibeco_balance_rubies%` |
| `%ibeco_balance_<waluta>_<mapa>%` | Saldo na wskazanej mapie |
| `%ibeco_top_<waluta>_<n>_name%` · `_value` · `_value_formatted` | Miejsce `n` w rankingu |
| `%ibeco_top_<waluta>_position%` | Miejsce gracza |
| `%ibeco_currency_<waluta>_symbol%` · `_name` · `_plural` | Nazwy waluty |
| `%ibeco_group%` | Obecna mapa |
| `%ibeco_server_total_<waluta>%` | Wszystkie pieniądze waluty na serwerze |
| `%ibeco_paytoggle%` | Czy gracz przyjmuje przelewy |
| `%ibeco_treasury%` · `%ibeco_treasury_<waluta>[_<mapa>]%` | Pieniądze w skarbcu |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Pożyczka: dług, pozostały czas, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Lokaty: liczba i suma |
| `%ibeco_bounty%` | Nagroda za głowę gracza |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Codzienna nagroda |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Loteria |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Skarbiec klanu |
| `%ibeco_pay_left[_<waluta>]%` | Ile jeszcze można dziś przelać |
| `%ibeco_balances%` · `%ibeco_balances_<waluta>%` | Pieniądze na wszystkich mapach w jednej linii (bez `join-message.hide-maps`) |
| `%ibeco_bank%` · `%ibeco_bank_<mapa>%` | Oszczędności w banku |

Placeholdery pieniędzy przyjmują też `_formatted` i `_short` na końcu.

## Konfiguracja

`config.yml` ma komentarze po rosyjsku i angielsku. Główne sekcje:

- `language`, `use-player-language` — język wiadomości;
- `economy-provider`, `external-mode` — kto trzyma pieniądze;
- `world-groups`, `group-names` — mapy;
- `storage` — SQLite (domyślnie) lub MySQL/MariaDB;
- `pay` — potwierdzenie od kwoty, prośby o zapłatę;
- `playtime-rewards` — nagroda za czas online;
- `banknotes`, `bank`, `exchange` — funkcje etapu 2, każdą można wyłączyć;
- `shared-accounts`, `protection`, `web-panel`, `discord`, `backups`;
- `commands` — nazwy i aliasy wszystkich komend lub `enabled: false`.
- funkcje 1.1 — każda ma swoją sekcję (zob. „Nowości w 1.1” wyżej); `prices.yml` — ceny `/sell`, `shop.yml` — przedmioty sklepu dotacji. Oba pliki pojawiają się po włączeniu funkcji.

Sklep z dotacjami wydaje walutę komendą konsoli, np. `rubies give {name} 100` albo `eco give {name} 100 rubies order:{id}`.

## Panel WWW

Ustaw `web-panel.enabled: true` i zrestartuj. Token tworzy się w `plugins/IBEconomy/web-token.txt`. Otwórz `http://<serwer>:8765/` i wpisz token. Panel tylko pokazuje dane i nie może zmieniać sald. Do dostępu z internetu postaw przed nim HTTPS (nginx, Cloudflare Tunnel) albo zostaw `bind: 127.0.0.1` i używaj tunelu SSH.

**Wykresy (1.1.2).** Strona statystyk pokazuje wykresy za dzień, tydzień, miesiąc i pół roku. Osobna publiczna strona topki dla graczy jest opisana w „Nowości w 1.1.2”.

## Dla programistów

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "nagroda za zadanie");
```

Zdarzenia: `IBTransactionEvent` (można anulować, przed przelewem) i `IBBalanceChangeEvent` (po każdej zmianie).

## Budowanie

```
gradle build
```

Jar pojawi się w `build/libs/`. Wersję ustawia się w jednym miejscu: `version=` w `gradle.properties`. GitHub Actions buduje każdy push; tag `v1.0.0` publikuje wydanie (tag musi zgadzać się z `gradle.properties`).

## Licencja

Copyright © 2026 Igrobar. Wszelkie prawa zastrzeżone. IB Economy jest darmowy, ale **nie jest open source**. Pełny tekst: [LICENSE](../LICENSE).

- **Wolno:** pobierać plugin z GitHub lub SpigotMC i używać go na dowolnej liczbie serwerów, także płatnych; zmieniać jego konfigurację, pliki językowe i walut; pisać własne pluginy korzystające z jego API, Vault lub PlaceholderAPI.
- **Nie wolno bez pisemnej zgody autora:** zmieniać kodu, tworzyć forków ani przerobionych wersji, ponownie wrzucać ani rozpowszechniać pluginu lub jego kodu gdziekolwiek, sprzedawać go ani dołączać do płatnych paczek, usuwać nazwiska autora.
- **Zgoda:** otwórz [issue](https://github.com/mdreval/IBEconomy/issues) lub napisz do autora na SpigotMC.

Plugin jest dostarczany bez żadnych gwarancji.
