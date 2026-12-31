[English](NETWORK.md) · [Русский](NETWORK.ru.md) · [Українська](NETWORK.uk.md) · [Deutsch](NETWORK.de.md) · [Español](NETWORK.es.md) · [Français](NETWORK.fr.md) · **Polski** · [Português](NETWORK.pt.md) · [Türkçe](NETWORK.tr.md) · [中文](NETWORK.zh.md)

# Sieć serwerów: szczegółowy poradnik

Dla wersji 1.5.2 i nowszych. Potrzebny, gdy mapy są na **różnych** serwerach (hub na jednym, Anarchia na drugim, Survival na trzecim), a gracze przechodzą między nimi przez BungeeCord, Velocity lub Waterfall.

> **Wszystkie mapy na jednym serwerze? Nic z tego nie potrzebujesz.** Zostaw `storage.type: sqlite` i `network.enabled: false`. MySQL nie jest potrzebny, wszystko działa z plików jak dotąd.

**Spis treści:** [1. Jak to działa](#how) · [2. Czego potrzebujesz](#need) · [3. Baza MySQL](#mysql) · [4. Przeniesienie starych danych](#move) · [5. config.yml na każdym serwerze](#config) · [6. Jednakowe pliki](#files) · [7. Start i sprawdzenie](#check) · [8. Hub na osobnym serwerze](#hub) · [9. Co jest wspólne](#shared) · [Areny i wydarzenia (1.6.0)](#v160) · [10. Bezpieczeństwo](#safety) · [Kopia i przywracanie (1.6.0)](#backup) · [11. Redis](#redis) · [12. Błędy](#errors) · [13. Pytania](#faq)

> [!TIP]
> **1.5.7.** Kilka takich samych hubów: wszystko, co stoi w jednym, pojawi się w drugim jednym kliknięciem, także na innym serwerze — [krok po kroku](GUIDE.pl.md#editor-copy)

<a id="how"></a>
## 1. Jak to działa

Wszystkie serwery łączą się z **jedną bazą MySQL** i trzymają tam pieniądze, oferty, pocztę, zamówienia i kontrakty. Ktoś wystawia ofertę na Anarchii i po pół sekundy widać ją w hubie i na Survivalu.

- **Na proxy (Velocity, BungeeCord) niczego się nie instaluje.** Plugin jest tylko na serwerach gry.
- Każda mapa ma własne pieniądze: dolary Anarchii nie stają się dolarami Survivalu.
- Przedmioty nie zmieniają mapy: kupione na aukcji Anarchii wydawane są tylko na Anarchii.

<a id="need"></a>
## 2. Czego potrzebujesz

1. **IB Economy 1.5.2 lub nowszego na wszystkich serwerach, wszędzie ta sama wersja.**
2. **Jednej bazy MySQL lub MariaDB** na całą sieć, a nie po jednej na serwer.
3. Proxy, z którego gracze już korzystają. Musi przekazywać prawdziwe UUID (Velocity: `player-information-forwarding-mode`, BungeeCord: `ip_forward: true`), inaczej jeden gracz będzie dla serwerów różnymi osobami.
4. Kopii folderu `plugins/IBEconomy` z każdego serwera, na wszelki wypadek.

<a id="mysql"></a>
## 3. Baza MySQL: skąd ją wziąć i jak utworzyć

**Wariant A. Serwery są na hostingu.** Otwórz panel hostingu, dział „Bazy danych” (Databases, MySQL) i kliknij „Utwórz”. Panel pokaże pięć wartości: adres (host), port (zwykle 3306), nazwę bazy, użytkownika i hasło. Zapisz je na krok 5.

**Wariant B. Własny komputer lub VPS.**

1. Pobierz MariaDB Server z oficjalnej strony mariadb.org i zainstaluj. Instalator poprosi o hasło dla `root`: zapamiętaj je.
2. Otwórz „MySQL Client (MariaDB)” z menu Start (w Linuksie: `sudo mariadb`) i podaj hasło `root`.
3. Wklej te linie, zamieniając `YOUR_PASSWORD` na własne długie hasło:

```sql
CREATE DATABASE ibeconomy CHARACTER SET utf8mb4;
CREATE USER 'ibeconomy'@'localhost' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'localhost';
FLUSH PRIVILEGES;
```

Powstanie baza `ibeconomy` i użytkownik `ibeconomy`, który ma dostęp tylko do niej. Nie używaj w pluginie `root`.

**Tabel nie tworzysz**: plugin zrobi je przy pierwszym starcie.

**Serwery na różnych maszynach?** Wtedy zamiast `localhost` wpisz adres maszyny, która się łączy. Przykład dla serwera o wewnętrznym adresie `10.0.0.5`:

```sql
CREATE USER 'ibeconomy'@'10.0.0.5' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'10.0.0.5';
FLUSH PRIVILEGES;
```

W `config.yml` tego serwera zamiast `localhost` wpisz adres maszyny z bazą. Port 3306 otwieraj w zaporze tylko dla adresów swoich serwerów, nigdy dla całego internetu.

<a id="move"></a>
## 4. Przeniesienie starych danych

Nowa sieć, jeszcze bez pieniędzy? Pomiń ten krok.

Masz już serwer z graczami i pieniędzmi (plik `data.db`):

1. Zatrzymaj serwer i skopiuj folder `plugins/IBEconomy` w bezpieczne miejsce.
2. W `config.yml` tego serwera ustaw `storage.type: mysql` i dane bazy (sekcja `storage` z kroku 5).
3. Uruchom serwer i wpisz:

```text
/ibe import sqlite
/ibe confirm
```

4. Zrestartuj serwer.

Przenosi się wszystko: salda, historia, lokaty, kredyty, działki, postęp zadań. Albo wszystko, albo nic. Stary plik zostaje obok jako `data.db.moved-to-mysql`. Jeśli gracz ma już pieniądze w MySQL, zostaje większe saldo.

Oferty, poczta, zamówienia i kontrakty przeniosą się same przy pierwszym starcie z `network.enabled: true`. Ich stare pliki zostaną w `data/` z końcówką `.moved-to-mysql`.

**Dzielisz jeden serwer na kilka?** Najpierw przenieś dane jak wyżej, potem rozłóż światy po serwerach. Nie zmieniaj nazw map w `world-groups`: pieniądze są zapisane pod nazwą mapy.

<a id="config"></a>
## 5. config.yml na każdym serwerze

**Sekcja `storage` jest taka sama na wszystkich serwerach:**

```yaml
storage:
  type: mysql
  mysql:
    host: localhost
    port: 3306
    database: ibeconomy
    user: ibeconomy
    password: "YOUR_PASSWORD"
    parameters: "useSSL=false&characterEncoding=utf8"
    pool-size: 4
  table-prefix: "ibeco_"
```

**Sekcje `network` i `world-groups` są różne.** Gotowy przykład na trzy serwery.

Serwer **hubu**:

```yaml
network:
  enabled: true
  server-name: "hub"
  sync: database
  poll-millis: 500
  run-global-tasks: true

world-groups:
  hub: [world]
  anarchy: []
  survival: []
```

Serwer **Anarchii**:

```yaml
network:
  enabled: true
  server-name: "anarchy"
  sync: database
  poll-millis: 500
  run-global-tasks: true

world-groups:
  hub: []
  anarchy: [world, world_nether, world_the_end]
  survival: []
```

Serwer **Survivalu**:

```yaml
network:
  enabled: true
  server-name: "survival"
  sync: database
  poll-millis: 500
  run-global-tasks: true

world-groups:
  hub: []
  anarchy: []
  survival: [world, world_nether, world_the_end]
```

Dwie główne zasady:

- **Każdy serwer ma własne `server-name`.** Dwie takie same nazwy to błąd, plugin napisze o nim w konsoli.
- **W `world-groups` na każdym serwerze są wszystkie mapy sieci, a światy tylko tam, gdzie naprawdę są.** `[]` znaczy „taka mapa istnieje, ale na innym serwerze”. Dlatego nie szkodzi, że światy na różnych serwerach nazywają się tak samo: `world`.

`run-global-tasks: true` zostaw wszędzie. Podatki, loterię i wipe i tak robi jeden serwer: serwery same to uzgadniają, a gdy się wyłączy, zastąpi go inny. `false` jest potrzebne tylko dla serwera, który nie ma tego robić nigdy.

<a id="files"></a>
## 6. Jednakowe pliki na wszystkich serwerach

Ustaw jeden serwer, potem skopiuj na pozostałe:

| Folder lub plik | Kopiować? |
|---|---|
| `currencies/` | **Koniecznie.** Waluty muszą być takie same |
| `lang/`, `group-names` w `config.yml` | Tak, aby mapy wszędzie nazywały się tak samo |
| `shops/prices.yml`, `shops/exchange-market.yml` | Tak, jeśli hub pokazuje giełdę tej mapy |
| `shops/shop.yml` | Tak, jeśli sklep donacyjny otwiera się też w hubie |
| `game/contracts.yml`, `shops/live-auction.yml` | Potrzebne na serwerze swojej mapy; hub pokaże je bez plików |
| `clans/clans.yml`, `game/ranks.yml`, `game/stickers.yml` | Tak: klan, przywileje i naklejki gracza są te same w całej sieci |
| `pvp/arenas.yml` | Nie: są w nim współrzędne aren w świecie swojego serwera |
| reszta `pvp/`, folder `events/` | Można, ale potem sprawdź „Gdzie działa” na każdym serwerze |
| `holograms/`, `cases/`, `game/mines/` | Nie: hologramy, skrzynie i kopalnie stoją w świecie swojego serwera |
| `data/`, `data.db` | **Nigdy nie kopiuj** |
| `economy/`, `land/`, `interface/`, `shops/sell.yml` i pozostałe pliki sekcji ([lista](CONFIG.pl.md#config-files)) | Tak, te same zasady na wszystkich serwerach. `admin/web-panel.yml`: dwa serwery na jednej maszynie potrzebują różnych portów |
| `config.yml` | Można, potem popraw `server-name` i `world-groups` |

<a id="check"></a>
## 7. Start i sprawdzenie

1. **Zrestartuj wszystkie serwery** (`/ibe reload` dla sieci nie wystarczy).
2. Na dowolnym serwerze wpisz `/ibe network`. Muszą być widoczne wszystkie:

```text
/ibe network

Server network: 3 running (messages: database)
● hub (this server) — v1.6.0, players: 4, maps: hub
● anarchy — v1.6.0, players: 21, maps: anarchy
● survival — v1.6.0, players: 17, maps: survival
Shared jobs (taxes, lottery, wipe) are done by another server.
```

3. Wpisz `/ibe doctor`: sprawdzi nazwy, wersje, waluty i mapy wszystkich serwerów i powie, co poprawić.
4. Sprawdź ręcznie, to dwie minuty:
   - na Anarchii: `/eco give TwójNick 100`, przejdź do hubu, `/balance dollars` pokaże te pieniądze;
   - na Anarchii wystaw ofertę `/ah sell 10`, w hubie otwórz `/ah anarchy`: oferta tam jest;
   - kup ją w hubie drugim graczem i wejdź nim na Anarchię: przedmiot czeka w `/ibmail`.

<a id="hub"></a>
## 8. Hub na osobnym serwerze

Hub nie potrzebuje światów Anarchii. Z hubu gracz może:

- oglądać aukcję, zamówienia, giełdę i kontrakty dowolnej mapy: `/ah anarchy`, `/contracts anarchy`;
- kupować i licytować: pieniądze schodzą z salda tamtej mapy, przedmiot trafia do poczty tamtej mapy;
- licytować na żywo (`/bid`), nawet gdy aukcja trwa na innym serwerze.

Przedmioty do kontraktu lub zamówienia oddaje się tylko na samej mapie. Nagroda czeka, aż gracz tam wejdzie, i wydaje się sama.

Hologramy w hubie dla map z innych serwerów stawia się jak zwykle:

```text
/ibholo create ct contracts anarchy
/ibholo create la liveauction
/ibholo create ah auction anarchy
/ibholo create tops tops anarchy
```

<a id="shared"></a>
## 9. Co jest wspólne, a co osobne

| Wspólne dla całej sieci | Osobne na każdym serwerze |
|---|---|
| Salda, skarbiec, historia, rankingi | Ustawienia i pliki |
| Aukcja, poczta `/ibmail`, paczki, historia cen | Bloki działek, regiony domów |
| Zamówienia `/orders` | Sklepy na tabliczkach i skrzyniach |
| Kontrakty i aukcja na żywo | Skrzynie sprzedaży |
| Ceny giełdy, zmienne ceny `/sell` i menu | Handlarze (NPC) i ich zapasy |
| Prezenty, nagrody, wspólne boostery | Hologramy, posągi, skrzynki, automaty |
| Lokaty, kredyty, loteria, cele, zadania, osiągnięcia | Kopalnie |
| Zamrożeni gracze, wiadomości do gracza na innym serwerze | Ekwipunki (plugin ich nie rusza) |
| Klany, ich bank, magazyn i tagi | |
| Bazy klanów, zadania, wzmacniacze, wojny, sojusze, punkty (płacone i liczone raz) | |
| Zwycięstwa na arenach i w pojedynkach, naklejki (1.6.0) | Areny, wydarzenia mapy, kurier, pułapki (1.6.0) |

<a id="v160"></a>
### Areny, pojedynki i wydarzenia map w sieci (1.6.0)

To wszystko dzieje się w świecie, więc ustawia się to na serwerze swojej mapy. Zaznacz mapę w „Gdzie działa” w `/ibe editor` właśnie na nim. W hubie nie trzeba nic zaznaczać.

| Funkcja | Na którym serwerze ustawić | Co jest wspólne dla całej sieci |
|---|---|---|
| Areny PvP i pojedynki | tam, gdzie stoi arena. Na pojedynek można wyzwać gracza z tego samego serwera | zwycięstwa, topy wojowników, pieniądze |
| Zrzut, tajny handlarz, konkursy, boss, skrzynia śmierci | tam, gdzie są światy mapy | nagrody trafiają na saldo tej mapy |
| Kurier | tam, gdzie są światy mapy | ile paczek gracz wziął dzisiaj |
| Tryb walki, przedmioty do walki, pułapka | na każdym, gdzie są potrzebne | ochrona nowych i wybór `/pvp on` · `/pvp off` |
| Naklejki | wszędzie ten sam `game/stickers.yml` | kupione zestawy i noszona naklejka |

**Jedna mapa na dwóch serwerach (anarchy-1 i anarchy-2)?** Zaplanowane wydarzenie uruchamia tylko jeden z nich, drugi czeka. Areny każdy ma własne.

Hologramy wydarzeń stawiaj na serwerze mapy: hub nie widzi, co dzieje się na innym serwerze.

<a id="safety"></a>
## 10. Bezpieczeństwo

- **Jednej oferty nie da się kupić dwa razy.** Oferta, list, nagroda i licytacja są zabierane z bazy jednym działaniem i udaje się to tylko jednemu serwerowi. Drugi kupujący od razu dostaje pieniądze z powrotem.
- **Tych samych pieniędzy nie da się wydać dwa razy**, nawet na dwóch serwerach w tej samej sekundzie.
- **Baza nie odpowiada**: transakcje nie przechodzą („Baza danych sieci nie odpowiada”), pieniądze i przedmioty zostają u gracza. Przedmiot w drodze do poczty czeka w pliku `data/network-outbox.txt` i dotrze, gdy baza wróci. Nie usuwaj tego pliku.
- **Serwer padł**: jego oferty i kontrakty są całe, aukcję na żywo dokończy inny serwer.
- Nikomu nie pokazuj hasła do bazy. Wytnij je, gdy udostępniasz `config.yml` lub zrzut ekranu.
- Rób kopię bazy, na przykład raz dziennie:

```text
mysqldump -u ibeconomy -p ibeconomy > ibeconomy-backup.sql
```

- **Aktualizuj plugin na wszystkich serwerach naraz**: zatrzymaj wszystkie, podmień plik, uruchom.
- Pluginy przenoszące ekwipunek między serwerami ustaw tak, by przedmioty z Anarchii nie trafiały na Survival. IB Economy nie pilnuje cudzych ekwipunków.

<a id="backup"></a>
### Kopia i przywracanie w sieci (1.6.0)

- **Kopia samej bazy wystarczy.** Jest w niej też świeża kopia plików każdego serwera: tabela `ibeco_files`, bez haseł. Każdy serwer ma własną kopię, jej nazwa zaczyna się od `server-name`. [Szczegóły](GUIDE.pl.md#mysql-files)
- **`/ibe backup`** zapisuje całą wspólną bazę i pliki serwera, na którym go wpisałeś.

**Przywrócenie całej sieci z pełnej kopii**

1. Na serwerze z kopią wpisz `/ibe restore full-….zip` i `/ibe confirm`.
2. Zatrzymaj **wszystkie** serwery.
3. Uruchom najpierw ten serwer i poczekaj w konsoli na linię `Restore: the database was brought back`.
4. Uruchom pozostałe. Baza wróciła dla całej sieci, pliki tylko na pierwszym serwerze.

**Przepadł folder pluginu na jednym serwerze**

1. Zainstaluj plugin, wpisz w `config.yml` sekcje `storage`, `network` i `world-groups`, uruchom serwer.
2. `/ibe restore mysql` pokaże kopie. Wybierz tę, która zaczyna się od nazwy tego serwera: `/ibe restore mysql anarchy-1a2b3c`, potem `/ibe confirm`.
3. Zrestartuj tylko ten serwer, pozostałe mogą działać.

<a id="redis"></a>
## 11. Czy potrzebny jest Redis?

Nie. Domyślnie (`sync: database`) serwery dowiadują się o zmianach przez tę samą bazę w pół sekundy. Redis robi to natychmiast i przydaje się dużej sieci, która już go ma:

```yaml
network:
  sync: redis
  redis:
    host: localhost
    port: 6379
    username: ""
    password: "YOUR_REDIS_PASSWORD"
    channel: "ibeconomy"
```

Ustawienie musi być takie samo na wszystkich serwerach. MySQL nadal jest potrzebny. Jeśli Redis nie odpowie przy starcie, plugin sam przejdzie na bazę i o tym napisze.

<a id="errors"></a>
## 12. Częste błędy

| Co widzisz | Przyczyna i rozwiązanie |
|---|---|
| `/ibe network` pokazuje tylko ten serwer | Różne bazy. Porównaj `host`, `database` i `table-prefix`, zrestartuj oba serwery |
| `Access denied for user` | Zły login lub hasło albo użytkownik utworzony dla innego adresu (krok 3) |
| `Communications link failure`, `Connection refused` | Baza nie działa, zły adres albo port zamknięty zaporą |
| „DWA SERWERY MAJĄ TEN SAM server-name” | Nadaj serwerom różne nazwy i zrestartuj |
| „network.enabled jest true, ale storage.type to nie mysql” | Ustaw na tym serwerze `storage.type: mysql` |
| `/ibe doctor`: brak mapy w world-groups | Dopisz linię `nazwa_mapy: []` |
| Gracz ma różne pieniądze na różnych serwerach | Proxy nie przekazuje UUID albo różnią się `currencies/` |
| Port 8156 lub 8765 jest zajęty | Dwa serwery na jednym komputerze. Ustaw inny `port` w `public-top` i `web-panel` albo wyłącz je na pozostałych |
| Arena, skrzynia albo boss się nie pojawia | Mapa jest zaznaczona na złym serwerze. Zaznacz ją w „Gdzie działa” tam, gdzie są światy tej mapy |
| Głosy nie dochodzą | Votifier ma wysyłać głos na jeden dowolny serwer sieci: nagroda trafi tam, gdzie jest gracz |

<a id="faq"></a>
## 13. Pytania

**Ta sama mapa na dwóch serwerach (anarchy-1 i anarchy-2)?** Można: różne `server-name`, ta sama nazwa mapy. Pieniądze, aukcja i kontrakty będą wspólne.

**Czy baza może być na tym samym komputerze co serwery?** Tak, to najprostsze: `host: localhost`.

**Czy wystarczy słaba maszyna?** Tak. Plugin pisze do bazy tylko przy transakcjach.

**Jak wrócić do jednego serwera?** Zostaw na nim `storage.type: mysql` i `network.enabled: true`, wszystko będzie działać dalej. Jeśli tylko wyłączysz `network`, oferty i poczta zostaną w bazie i nie będzie ich widać w grze.

**Czy część serwerów może być osobno?** Tak, nie włączaj na nich `network` i nie podawaj tej bazy.
