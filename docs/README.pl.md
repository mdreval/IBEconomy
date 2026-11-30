<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · **Polski** · [Português](README.pt.md) · [Türkçe](README.tr.md) · [中文](README.zh.md)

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
- **Import** z EasyEco, EssentialsX, PlayerPoints i dowolnej ekonomii Vault.
- **10 języków**: angielski, rosyjski, ukraiński, niemiecki, hiszpański, francuski, polski, portugalski, turecki, chiński. Każdy gracz może widzieć wiadomości w języku swojej gry.
- **Folia** od pierwszego dnia.
- **Sieci serwerów** (BungeeCord, Velocity, Waterfall): jedno ustawienie włącza wspólne pieniądze na wszystkich serwerach. Domyślnie wyłączone — pojedynczy serwer nie potrzebuje MySQL.

## Zrzuty ekranu

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Saldo na każdej mapie"><br><sub>Saldo na każdej mapie</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Nagroda za czas gry"><br><sub>Nagroda za czas gry</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Najbogatsi gracze"><br><sub>Najbogatsi gracze</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Bank"><br><sub>Bank</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Czek"><br><sub>Czek</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Realizacja czeku"><br><sub>Realizacja czeku</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="Historia transakcji"><br><sub>Historia transakcji</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Kursy wymiany"><br><sub>Kursy wymiany</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Menu admina"><br><sub>Menu admina</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Wspólne konta"><br><sub>Wspólne konta</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Informacje o pluginie"><br><sub>Informacje o pluginie</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Placeholdery na scoreboardzie"><br><sub>Placeholdery na scoreboardzie</sub></td></tr>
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

## Komendy

### Gracze

| Komenda | Aliasy | Działanie | Uprawnienie |
|---|---|---|---|
| `/balance [gracz] [waluta]` | `bal`, `money` | Saldo na obecnej mapie; z walutą — na wszystkich mapach | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <gracz> <kwota> [waluta]` | | Przelew. Duże kwoty wymagają potwierdzenia | `ibeconomy.pay` |
| `/pay * <kwota>` | | Zapłać każdemu graczowi online | `ibeconomy.pay.all` |
| `/baltop [waluta] [mapa]` | `balancetop`, `moneytop` | Najbogatsi gracze (menu lub czat) | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Przyjmuj lub odrzucaj przelewy | `ibeconomy.paytoggle` |
| `/withdraw <kwota> [waluta]` | `banknote` | Wystaw czek | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <kwota\|all>\|upgrade\|info]` | | Bank; bez argumentów otwiera menu | `ibeconomy.bank` |
| `/exchange <z> <na> <kwota>` | `convert` | Wymiana walut | `ibeconomy.exchange` |
| `/payrequest <gracz> <kwota> [waluta]` | `requestmoney` | Poproś o zapłatę (przyciski Zapłać / Odrzuć) | `ibeconomy.payrequest` |
| `/history [waluta] [strona]` | `transactions` | Własna historia w menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Konta wspólne: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Komenda dodatkowej waluty (ustawiana w jej pliku) | `ibeconomy.balance` |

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
| `/ibeconomy import easyeco\|essentials\|playerpoints\|vault ...` | Import sald |
| `/ibeconomy hide\|unhide <gracz>` | Ukryj gracza w rankingu |
| `/ibeconomy menu` | Menu admina: gracze → salda, kliknij, aby dać lub zabrać |
| `/ibeconomy backup` · `backups` · `restore <plik>` | Kopie zapasowe |
| `/ibeconomy freeze\|unfreeze <gracz>` · `frozen` | Ochrona: zamroź pieniądze gracza |
| `/ibeconomy confirm` · `cancel` | Potwierdź lub anuluj wipe, import albo przywrócenie |

Zamiast `/ibeconomy` można pisać `/ibe` lub `/ibeco`. Każda akcja admina trafia do `admin-actions.log`.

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

Sklep z dotacjami wydaje walutę komendą konsoli, np. `rubies give {name} 100` albo `eco give {name} 100 rubies order:{id}`.

## Panel WWW

Ustaw `web-panel.enabled: true` i zrestartuj. Token tworzy się w `plugins/IBEconomy/web-token.txt`. Otwórz `http://<serwer>:8765/` i wpisz token. Panel tylko pokazuje dane i nie może zmieniać sald. Do dostępu z internetu postaw przed nim HTTPS (nginx, Cloudflare Tunnel) albo zostaw `bind: 127.0.0.1` i używaj tunelu SSH.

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
