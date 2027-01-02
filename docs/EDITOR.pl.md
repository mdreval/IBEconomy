[English](EDITOR.md) · [Русский](EDITOR.ru.md) · [Українська](EDITOR.uk.md) · [Deutsch](EDITOR.de.md) · [Español](EDITOR.es.md) · [Français](EDITOR.fr.md) · **Polski** · [Português](EDITOR.pt.md) · [Türkçe](EDITOR.tr.md) · [中文](EDITOR.zh.md)

# Edytor, strona 2: każdy przycisk

Tu jest **każdy przycisk** drugiej strony `/ibe editor` (1.6.0): jak go zmienić, co jest na początku i gdzie to jest w pliku. Co robi każda funkcja i jak ją uruchomić — w [poradniku](GUIDE.pl.md#v160).

**Jak otworzyć:** `/ibe editor` → **Następna strona**. Uprawnienie: `ibeconomy.admin`.

- **Liczba:** klik dodaje, prawy klik odejmuje, **Shift + klik** — wpisz własną liczbę na czacie. Granice są w tabeli.
- **Wł. / wył.:** jeden klik.
- **Tekst i listy:** klik, potem pisz na czacie. `cancel` — nic nie zmieniaj.
- **Przedmioty:** otwórz przycisk i klikaj przedmioty w swoim ekwipunku na dole, zostaną u ciebie.
- **Cofanie:** zegar u góry cofa do 30 zmian.
- Wszystko zapisuje się od razu, `/ibe reload` nie jest potrzebny. Jest potrzebny, gdy zmieniasz plik ręcznie.

| | |
|---|---|
| [Areny PvP i pojedynków](#arenas) | [Pojedynki o stawkę](#duels) |
| [Tryb walki](#combat) | [Przedmioty bojowe](#battle) |
| [Przedmioty bojowe → Pułapka](#trap) | [Zrzut](#airdrop) |
| [Tajemniczy kupiec → Ustawienia](#trader) | [Tajemniczy kupiec → Towary](#trader-goods) |
| [Zawody → Zawody i plan](#contest) | [Boss → Bossowie i plan](#boss) |
| [Zawody / Boss → Nagrody za trzy miejsca](#contest-prizes) | [Skrzynia śmierci](#deathchest) |
| [Kurier](#courier) | [Karnet sezonowy](#pass) |
| [Eventy ekonomiczne](#events) | [Osiągnięcia](#achievements) |
| [Naklejki](#stickers) | [Naklejki → zestaw → własne naklejki](#sticker) |
| [Boostery](#boosters) | [Kody promocyjne](#promo) |
| [Płatne ogłoszenia](#announce) | [Kowal](#smith) |
| [Napoje → Napoje](#drinks) | [Napoje → Vape'y](#vapes) |
| [Osobisty magazyn](#storage) | [Kasyno](#casino) |
| [Kasyno → Automaty: symbole](#slots) | [Klany → Ustawienia główne](#clan-common) |
| [Klany → Pieniądze i wipe](#clan-money) | [Klany → Role](#clan-roles) |
| [Klany → Poziomy](#clan-levels) | [Klany → Doświadczenie](#clan-xp) |
| [Klany → Zadania](#clan-tasks) | [Klany → Boostery klanu](#clan-boosters) |
| [Klany → Style tagu](#clan-styles) | [Klany → Baza i tarcza](#clan-base) |
| [Klany → Poziomy bazy](#clan-base-levels) | [Klany → Wojny, punkty, sława](#clan-wars) |
| [Klany → Zestawy klanu](#clan-kits) |  |

<a id="arenas"></a>
## Areny PvP i pojedynków

Plik: `plugins/IBEconomy/pvp/arenas.yml` → `arenas`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | — | `name` |
| **Ikona** | kliknij przedmiot w swoim ekwipunku na dole | `IRON_SWORD` | `icon` |
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Jaka** | klik — wybierz z listy: `pvp` — Arena PvP; `duel` — Arena pojedynków | `pvp` | `type` |
| **Promień, bloków** | od 3 do 500 | — | `radius` |
| **Dół, Y** | od -64 do 2000 | — | `min-y` |
| **Góra, Y** | od -64 do 2000 | — | `max-y` |
| **Gdzie się pojawia gracz** | klik — wybierz z listy: `random` — W losowym miejscu w środku; `points` — W zaznaczonych punktach | `random` | `entry` |
| **Punkty pojawiania** | Klik — miejsca na mapie | `[]` | `points` |
| **Ochrona po wejściu, sekund** | od 0 do 600 | `5` | `protect-seconds` |
| **Stać do wyjścia, sekund**<br>0 — wyjście od razu. W walce nigdy | od 0 do 600 | `0` | `leave-seconds` |
| **Rzeczy zostają po śmierci**<br>Wył. — rzeczy wypadają przy każdej śmierci: od gracza, bossa, mobów lub upadku | wł. lub wył. | `false` | `keep-items` |
| **Poziomy zostają po śmierci** | wł. lub wył. | `true` | `keep-levels` |
| **Zabójstwo leczy** | wł. lub wył. | `false` | `heal-on-kill` |
| **Graczy maksymalnie** | od 0 do 1000 | `0` | `max-players` |
| **Cena wejścia** | liczba | `0` | `entry-price` |
| **Co wolno** | otwórz, klik włącza każdy: `pearl` — Perły Endu; `golden-apple` — Złote jabłka; `enchanted-apple` — Zaklęte złote jabłka; `potion` — Mikstury; `drinks` — Napoje /drinks; `totem` — Totemy; `shield` — Tarcze; `bow` — Łuki i kusze; `crystal` — Kryształy i kotwice; `trident` — Trójzęby; `mace` — Buzdygany; `wind-charge` — Ładunki wiatru; `fishing-rod` — Wędki; `battle-items` — Przedmioty bojowe; `chorus` — Owoce chorusu; `elytra`; … | — | `allow` |
| **Inne zakazane rzeczy**<br>Na przykład NETHERITE_* lub FIREWORK_ROCKET | Klik — wiersz po wierszu | `[]` | `forbidden` |
| **Tylko przez wejście**<br>Pieszo nie wejdziesz | wł. lub wył. | `true` | `closed` |
| **Dach ogrodzenia**<br>Kopuła zaczyna się od góry ścian i wznosi się ku środkowi areny. Gotowe ogrodzenie przebuduje się samo kilka sekund po kliknięciu | klik — wybierz z listy: `flat` — Płaski; `dome` — Kopuła | `flat` | `roof` |
| **Wysokość kopuły**<br>O ile bloków środek jest wyżej niż ściany. 0 — policzy się z rozmiaru areny | od 0 do 300 | `0` | `dome-height` |
| **Priorytet regionu WorldGuard**<br>Musi być wyższy niż w regionach dookoła, inaczej wygrają ich zasady | od 0 do 1000 | `15` | `priority` |
| **Nagroda: pieniądze** | liczba | `100` | `reward.money` |
| **Waluta** | wybierz walutę z listy | `""` | `reward.currency` |
| **Nagroda: przedmioty** | otwórz i klikaj przedmioty w swoim ekwipunku; Shift + klik — ilość (i szansa) | `[]` | `reward.items` |
| **Komendy**<br>Wykonuje konsola, %player% to gracz: ibcase givekey %player% common 1 | Klik — wiersz po wierszu | `[]` | `reward.commands` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Gdzie działa**<br>Brak map — nigdzie nie działa | Klik — wybierz mapy | `[]` | `maps` |
| **Ta sama ofiara liczona, razy dziennie**<br>Ile zabójstw tego samego gracza dziennie daje pieniądze i liczy się w topie. 0 — wszystkie | od 0 do 10000 | `10` | `same-victim-per-day` |
| **Liczyć graczy z jednego IP**<br>Wył. — zabicie własnego drugiego konta nic nie daje | wł. lub wył. | `false` | `count-same-ip` |
| **Komendy zabronione na arenie**<br>Nie działają nawet bez walki. Na przykład sethome: blokuje też /cmi sethome | Klik — wiersz po wierszu | … | `blocked-commands` |
| **Tablica z prawej na arenie** | wł. lub wył. | `true` | `board.enabled` |
| **Czyja tablica** | klik — wybierz z listy: `own` — Pluginu; `off` — Brak (pokazuje TAB) | `own` | `board.mode` |
| **Tytuł tablicy** | napisz na czacie | `&c&l⚔ {t:ar-b-title} ⚔` | `board.title` |
| **Linie tablicy**<br>Jakich słów można użyć: [w poradniku](GUIDE.pl.md#arena-board) | Klik — wiersz po wierszu | … | `board.lines` |
| **Tytuł w pojedynku** | napisz na czacie | `&b&l⚔ {t:ar-b-duel} ⚔` | `board.duel-title` |
| **Linie w pojedynku** | Klik — wiersz po wierszu | … | `board.duel-lines` |

<a id="duels"></a>
## Pojedynki o stawkę

Plik: `plugins/IBEconomy/pvp/duels.yml`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Gdzie działa**<br>Brak map — nigdzie nie działa | Klik — wybierz mapy | `[]` | `maps` |
| **Waluta** | wybierz walutę z listy | `""` | `currency` |
| **Najmniejsza stawka**<br>Dla pojedynków o pieniądze. 0 (bez stawki) można wybrać zawsze | liczba | `0` | `min-stake` |
| **Największa stawka** | liczba | `100000` | `max-stake` |
| **Stawka na początku**<br>Co na początku pokazuje okno /duel | liczba | `0` | `default-stake` |
| **Krok przycisków**<br>O ile jeden klik „więcej” lub „mniej” zmienia stawkę | liczba | `500` | `step` |
| **Do skarbca, %** | od 0 do 100 | `5` | `tax-percent` |
| **Czas na odpowiedź, sekund** | od 10 do 3600 | `60` | `accept-seconds` |
| **Odliczanie przed walką, sekund** | od 0 do 600 | `5` | `start-seconds` |
| **Najdłuższa walka, minut**<br>Potem remis, stawki wracają. 0 — bez limitu, do zwycięstwa | od 0 do 1000 | `5` | `max-minutes` |
| **Nikt nie bije: remis po, minut**<br>Aby dwóch, którzy nie walczą, nie zajmowało areny. Stawki wracają. 0 — nie pilnować | od 0 do 1000 | `2` | `idle-minutes` |
| **Powrót z areny po, sekund**<br>Tyle czasu ma zwycięzca, by zebrać rzeczy rywala, potem wraca | od 0 do 600 | `10` | `return-seconds` |
| **Sekund na wyjście przed walką**<br>Wieśniak „Wyjście” lub /arena leave. Stawki wrócą do obu. Po pierwszym ciosie wyjścia nie ma | od 0 do 600 | `5` | `leave-seconds` |
| **Brak areny pojedynków — zwykła**<br>Nie ma wolnej areny pojedynków — walka będzie na arenie PvP | wł. lub wył. | `true` | `on-common-arena` |
| **Obcy się nie wtrącają**<br>Na arenie PvP dwaj w pojedynku ranią tylko siebie. Inni nie ranią ich, a oni innych | wł. lub wył. | `true` | `protect` |
| **Zezwól na ten sam adres**<br>Wył. — dwa konta z jednego adresu nie przekażą sobie pieniędzy pojedynkiem | wł. lub wył. | `false` | `allow-same-ip` |
| **Pojedynki z zestawami serwera**<br>Własne rzeczy są chowane i wracają | wł. lub wył. | `true` | `modes.kit` |
| **Pojedynki o pieniądze**<br>Własny sprzęt, obaj zachowują ekwipunek | wł. lub wył. | `true` | `modes.money` |
| **Pojedynki o wszystko**<br>Przegranemu wypada cały ekwipunek | wł. lub wył. | `true` | `modes.all` |
| **Nagroda za zwycięstwo z zestawem**<br>Płaci serwer, 0 — brak | liczba | `0` | `kit-reward` |
| **Nagród dziennie, najwyżej** | od 0 do 10000 | `10` | `kit-reward-per-day` |
| **Komendy dozwolone z zestawem** | Klik — wiersz po wierszu | `[duel, duels, arena, arenas, msg, m, tell, w, r, reply]` | `kit-commands` |

**Zestawy do pojedynków** (`plugins/IBEconomy/pvp/duel-kits.yml`): Załóż i ułóż rzeczy na miejscach: zbroja, druga ręka, mikstury, jedzenie. Dokładnie tak wyda je pojedynek, twoje rzeczy zostają u ciebie. [GUIDE](GUIDE.pl.md#duel-kits)

**Ilości i przedmioty myszką.** Otwórz kartę zestawu i kliknij książkę z zawartością. Okno pokazuje zestaw według miejsc: u góry zbroja i druga ręka, na dole pasek szybkiego dostępu.

- Kliknięcie przedmiotu: o jeden więcej. PPM: o jeden mniej. Z Shift: po 16. Przy 0 znika z zestawu.
- W jednym polu mieści się do 99 sztuk, mikstury też. Zbroja i broń zawsze pojedynczo.
- Kliknięcie rzeczy we własnym ekwipunku na dole: kopia trafia do zestawu, twoja zostaje u ciebie.

<a id="combat"></a>
## Tryb walki

Plik: `plugins/IBEconomy/pvp/combat.yml`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Gdzie działa**<br>Brak map — nigdzie nie działa | Klik — wybierz mapy | `[]` | `maps` |
| **Walka trwa, sekund** | od 1 do 600 | `15` | `seconds` |
| **Bez komend w walce** | wł. lub wył. | `true` | `block-commands` |
| **Dozwolone komendy** | Klik — wiersz po wierszu | … | `allowed-commands` |
| **Bez latania w walce** | wł. lub wył. | `true` | `no-flight` |
| **Bez elytry w walce** | wł. lub wył. | `false` | `no-elytra` |
| **Czas nad paskiem** | wł. lub wył. | `true` | `action-bar` |
| **Zdrowie rywala po ciosie** | wł. lub wył. | `true` | `health-bar` |
| **Jak długo pokazywać, sekundy** | od 1 do 30 | `2` | `hit-seconds` |
| **Zdrowie rywala na pasku u góry** | wł. lub wył. | `false` | `top-bar` |
| **Wyjście z gry to śmierć** | wł. lub wył. | `true` | `quit-is-death` |
| **Zabity przez gracza: rzeczy zawsze wypadają**<br>Nawet gdy świat zachowuje ekwipunek (keepInventory). Nie dotyczy aren i pojedynków: mają swoje zasady | wł. lub wył. | `false` | `always-drop` |
| **Własne komunikaty zabójstw** | wł. lub wył. | `true` | `kill-messages` |
| **Teksty zabójstw**<br>%killer%, %victim%, %weapon%, %health% | Klik — wiersz po wierszu | `[{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | `messages` |
| **Ochrona nowicjusza, minut** | od 0 do 100000 | `30` | `newbie-minutes` |
| **Przerwa zaklętego jabłka, sekund** | od 0 do 3600 | `20` | `cooldowns.enchanted-apple` |
| **Przerwa złotego jabłka, sekund** | od 0 do 3600 | `0` | `cooldowns.golden-apple` |
| **Przerwa tylko w walce i na arenach** | wł. lub wył. | `true` | `cooldowns.only-in-combat` |
| **Przerwa także w walce z bossem** | wł. lub wył. | `false` | `cooldowns.at-boss` |
| **Receptura zaklętego jabłka**<br>Jabłko i 8 bloków złota wokół | wł. lub wył. | `false` | `enchanted-apple-recipe` |
| **Gracze wyłączają PvP: /pvpmode**<br>Potrzebne też uprawnienie ibeconomy.pvp.toggle | wł. lub wył. | `false` | `toggle.enabled` |
| **Przełączyć ponownie po, minut** | od 0 do 100000 | `30` | `toggle.cooldown-minutes` |

<a id="powerblocks"></a>
## Ulepszone bloki

Plik: `plugins/IBEconomy/game/power-blocks.yml` → `blocks`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:pb-super-furnace}` | `name` |
| **Blok** | kliknij przedmiot w swoim ekwipunku na dole | `FURNACE` | `item` |
| **Ile razy szybciej** | od 1 do 100 | `3` | `speed` |
| **Ile razy więcej** | od 1 do 16 | `2` | `luck` |
| **Paliwo starcza dłużej, razy** | od 1 do 100 | `3` | `fuel` |
| **Promień, chunki** | od 0 do 8 | `4` | `radius` |
| **Działa po kliknięciu, godz.** | od 1 do 100000 | `24` | `hours` |
| **Ładowaczy na gracza** | od 0 do 1000 | `2` | `loaders.per-player` |
| **Ładowaczy na serwerze** | od 0 do 10000 | `20` | `loaders.per-server` |
| **Czego szczęście nie mnoży** | Klik — wiersz po wierszu | `[WET_SPONGE]` | `no-luck` |

[GUIDE](GUIDE.pl.md#power-blocks)

<a id="battle"></a>
## Przedmioty bojowe

Plik: `plugins/IBEconomy/pvp/battle-items.yml` → `items`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `disorientation`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:bi-disorientation}` | `name` |
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Przedmiot w ręce** | kliknij przedmiot w swoim ekwipunku na dole | `ENDER_EYE` | `item` |
| **Świeci** | wł. lub wył. | `true` | `glow` |
| **Ponownie za, sekund** | od 0 do 100000 | `45` | `cooldown-seconds` |
| **Promień, bloków** | od 1 do 50 | `10` | `radius` |
| **Efekty** | otwórz: wybierz efekty, poziomy i sekundy | `[blindness;1;5, nausea;1;8, weakness;1;5]` | `effects` |
| **Płoną, sekund** | od 1 do 60 | — | `fire-seconds` |
| **Zamarzają na, sekund** | od 1 do 30 | — | `freeze-seconds` |
| **Obrażenia** | od -20 do 100 | — | `stats.attack_damage` |
| **Zdrowie, 2 = serce** | od -19 do 200 | — | `stats.max_health` |
| **Pancerz** | od -30 do 30 | — | `stats.armor` |
| **Twardość pancerza** | od -20 do 20 | — | `stats.armor_toughness` |
| **Szybkość, %** | od -90 do 300 | — | `stats.movement_speed` |
| **Szybkość ataku, %** | od -90 do 300 | — | `stats.attack_speed` |
| **Można wytworzyć** | wł. lub wył. | `true` | `recipe.enabled` |
| **Ile wychodzi** | od 1 do 64 | `1` | `recipe.amount` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Gdzie działa**<br>Brak map — nigdzie nie działa | Klik — wybierz mapy | `[]` | `maps` |
| **Tam, gdzie walka zabroniona**<br>Wł. — działa też na spawnie z pvp: deny. W prywatach graczy działa zawsze | wł. lub wył. | `false` | `in-safe-zones` |
| **Sprzedaż tylko na aukcji**<br>Wł. — nie w sklepach z tabliczką ani przez zamówienia. Skup nigdy ich nie bierze | wł. lub wył. | `true` | `auction-only` |

<a id="trap"></a>
## Przedmioty bojowe → Pułapka

Plik: `plugins/IBEconomy/pvp/trap.yml`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Ile sekund stoi** | od 1 do 600 | `10` | `seconds` |
| **Ponownie za, sekund** | od 0 do 100000 | `30` | `cooldown-seconds` |
| **Bok sześcianu, bloków**<br>5 — w środku 3×3, 7 — w środku 5×5 | od 3 do 11 | `5` | `size` |
| **Blok sześcianu** | kliknij przedmiot w swoim ekwipunku na dole | `OBSIDIAN` | `block` |
| **Przedmiot w ręce** | kliknij przedmiot w swoim ekwipunku na dole | `NETHERITE_SCRAP` | `item` |
| **Nazwa** | napisz na czacie | `{t:tp-name}` | `name` |
| **Świeci** | wł. lub wył. | `true` | `glow` |
| **Można wytworzyć** | wł. lub wył. | `true` | `recipe.enabled` |
| **Ile wychodzi** | od 1 do 64 | `1` | `recipe.amount` |

<a id="airdrop"></a>
## Zrzut

Plik: `plugins/IBEconomy/events/airdrop.yml` → `list`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `common`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:adn-common}` | `name` |
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Blok skrzyni** | kliknij przedmiot w swoim ekwipunku na dole | `CHEST` | `block` |
| **Jak często się trafia**<br>Więcej niż inne — częściej | od 0 do 10000 | `40` | `weight` |
| **Różnych rzeczy, co najmniej** | od 1 do 27 | `5` | `min-items` |
| **Rzeczy najwyżej** | od 1 do 27 | `9` | `max-items` |
| **Co w środku**<br>Rzeczy, każda ze swoją szansą | otwórz i klikaj przedmioty w swoim ekwipunku; Shift + klik — ilość (i szansa) | … | `items` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Gdzie działa**<br>Brak map — nigdzie nie działa | Klik — wybierz mapy | `[]` | `maps` |
| **Według planu**<br>Wyłączone — tylko „Rozpocznij teraz” | wł. lub wył. | `true` | `schedule` |
| **Co ile minut** | od 1 do 100000 | `120` | `every-minutes` |
| **Plus losowo, minut**<br>Co 90 i plus 30 — następne za 90–120 minut | od 0 do 100000 | `30` | `spread-minutes` |
| **Graczy na mapie, co najmniej** | od 1 do 1000 | `2` | `min-players` |
| **Dni**<br>Nic nie wybrano — codziennie | otwórz, klik włącza każdy: `MON` — poniedziałek; `TUE` — wtorek; `WED` — środa; `THU` — czwartek; `FRI` — piątek; `SAT` — sobota; `SUN` — niedziela | `[]` | `days` |
| **Początek**<br>Czas serwera: 18:00 | napisz na czacie | `00:00` | `from` |
| **Koniec**<br>Czas serwera: 22:00 | napisz na czacie | `23:59` | `to` |
| **W jakim świecie (nieobowiązkowe)**<br>Żaden — zwykły świat mapy, nie hub | Klik — wybierz mapy | `[]` | `worlds` |
| **Nie bliżej niż, bloków**<br>Od spawnu świata | od 0 do 1000000 | `100` | `min-distance` |
| **Nie dalej niż, bloków** | od 1 do 1000000 | `1500` | `max-distance` |
| **Otworzy się po, sekund**<br>Wcześniej nie da się otworzyć, odliczanie jest nad nią | od 0 do 100000 | `300` | `open-after-seconds` |
| **Zostaje, minut** | od 1 do 10000 | `10` | `stay-minutes` |
| **Podawać współrzędne** | wł. lub wył. | `true` | `tell-place` |
| **Promień nad skrzynią** | wł. lub wył. | `true` | `beam` |
| **Kompas u góry ekranu**<br>Strzałka i odległość do miejsca dla graczy mapy | wł. lub wył. | `false` | `compass` |
| **Kolor paska** | klik — wybierz z listy: `PINK` — Różowy; `BLUE` — Niebieski; `RED` — Czerwony; `GREEN` — Zielony; `YELLOW` — Żółty; `PURPLE` — Fioletowy; `WHITE` — Biały | `YELLOW` | `bar-color` |
| **Przycisk teleportu dla adminów**<br>Admini widzą na czacie przycisk teleportu, gracze nie | wł. lub wył. | `true` | `admin-teleport` |
| **Gracze wzywają za pieniądze**<br>Przycisk jest w /mapevents: gracz płaci i zrzut spada na jego mapie | wł. lub wył. | `false` | `call.enabled` |
| **Cena wezwania** | liczba | `100` | `call.price` |
| **Waluta wezwania** | wybierz walutę z listy | `rubies` | `call.currency` |
| **Przerwa między wezwaniami, minut** | liczba | `60` | `call.cooldown-minutes` |

<a id="trader"></a>
## Tajemniczy kupiec → Ustawienia

Plik: `plugins/IBEconomy/events/secret-trader.yml`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Gdzie działa**<br>Brak map — nigdzie nie działa | Klik — wybierz mapy | `[]` | `maps` |
| **Według planu**<br>Wyłączone — tylko „Rozpocznij teraz” | wł. lub wył. | `true` | `schedule` |
| **Co ile minut** | od 1 do 100000 | `180` | `every-minutes` |
| **Plus losowo, minut**<br>Co 90 i plus 30 — następne za 90–120 minut | od 0 do 100000 | `60` | `spread-minutes` |
| **Graczy na mapie, co najmniej** | od 1 do 1000 | `1` | `min-players` |
| **Dni**<br>Nic nie wybrano — codziennie | otwórz, klik włącza każdy: `MON` — poniedziałek; `TUE` — wtorek; `WED` — środa; `THU` — czwartek; `FRI` — piątek; `SAT` — sobota; `SUN` — niedziela | `[]` | `days` |
| **Początek**<br>Czas serwera: 18:00 | napisz na czacie | `00:00` | `from` |
| **Koniec**<br>Czas serwera: 22:00 | napisz na czacie | `23:59` | `to` |
| **W jakim świecie (nieobowiązkowe)**<br>Żaden — zwykły świat mapy, nie hub | Klik — wybierz mapy | `[]` | `worlds` |
| **Imię nad głową** | napisz na czacie | `{t:sc-name}` | `name` |
| **Gdzie** | klik — wybierz z listy: `random` — W losowym miejscu; `spots` — W zaznaczonych miejscach | `random` | `place` |
| **Zaznaczone miejsca** | Klik — miejsca na mapie | `[]` | `spots` |
| **Nie bliżej niż, bloków**<br>Od spawnu świata | od 0 do 1000000 | `50` | `min-distance` |
| **Nie dalej niż, bloków** | od 1 do 1000000 | `800` | `max-distance` |
| **Co pisać na czacie** | klik — wybierz z listy: `exact` — Dokładne współrzędne; `area` — Mniej więcej gdzie; `none` — Szukajcie sami | `area` | `hint` |
| **Kompas u góry ekranu**<br>Strzałka i odległość do miejsca dla graczy mapy | wł. lub wył. | `false` | `compass` |
| **Kolor paska** | klik — wybierz z listy: `PINK` — Różowy; `BLUE` — Niebieski; `RED` — Czerwony; `GREEN` — Zielony; `YELLOW` — Żółty; `PURPLE` — Fioletowy; `WHITE` — Biały | `PURPLE` | `bar-color` |
| **Przycisk teleportu dla adminów**<br>Admini widzą na czacie przycisk teleportu, gracze nie | wł. lub wył. | `true` | `admin-teleport` |
| **Zostaje, minut** | od 1 do 10000 | `15` | `stay-minutes` |
| **Ile towarów ze sobą**<br>Za każdym razem bierze tyle losowych towarów z listy | od 1 do 21 | `5` | `goods-count` |
| **Strój** | klik — wybierz z listy: `CARTOGRAPHER` — Kartograf; `CLERIC` — Kapłan; `LIBRARIAN` — Bibliotekarz; `WEAPONSMITH` — Zbrojmistrz; `ARMORER` — Płatnerz; `BUTCHER` — Rzeźnik; `FARMER` — Rolnik; `FISHERMAN` — Rybak; `FLETCHER` — Łucznik; `LEATHERWORKER` — Garbarz; `MASON` — Murarz; `SHEPHERD` — Pasterz; `TOOLSMITH` — Narzędziarz; `NITWIT` — Głupek | `CARTOGRAPHER` | `profession` |

<a id="trader-goods"></a>
## Tajemniczy kupiec → Towary

Plik: `plugins/IBEconomy/events/secret-trader.yml` → `goods`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

We wpisie z pliku, na przykład `totem`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Przedmiot** | kliknij przedmiot w swoim ekwipunku na dole | `TOTEM_OF_UNDYING` | `item` |
| **Cena** | liczba | `15000` | `price` |
| **Waluta** | wybierz walutę z listy | `""` | `currency` |
| **Ile ma sztuk** | od 1 do 10000 | `3` | `stock` |
| **Na gracza, 0 — bez limitu** | od 0 do 10000 | `1` | `per-player` |
| **Jak często się trafia**<br>Więcej niż inne — częściej | od 0 do 10000 | `10` | `weight` |
| **Działa** | wł. lub wył. | `true` | `enabled` |

<a id="contest"></a>
## Zawody → Zawody i plan

Plik: `plugins/IBEconomy/events/contests.yml` → `list`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `fishing`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:ctn-fishing}` | `name` |
| **Co się liczy** | klik — wybierz z listy: `fish` — Ryby; `ore` — Ruda; `wood` — Drewno; `mobs` — Moby; `harvest` — Dojrzałe plony | `fish` | `type` |
| **Minut** | od 1 do 10000 | `10` | `minutes` |
| **Działa** | wł. lub wył. | `true` | `enabled` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Gdzie działa**<br>Brak map — nigdzie nie działa | Klik — wybierz mapy | `[]` | `maps` |
| **Według planu**<br>Wyłączone — tylko „Rozpocznij teraz” | wł. lub wył. | `true` | `schedule` |
| **Co ile minut** | od 1 do 100000 | `90` | `every-minutes` |
| **Plus losowo, minut**<br>Co 90 i plus 30 — następne za 90–120 minut | od 0 do 100000 | `20` | `spread-minutes` |
| **Graczy na mapie, co najmniej** | od 1 do 1000 | `2` | `min-players` |
| **Dni**<br>Nic nie wybrano — codziennie | otwórz, klik włącza każdy: `MON` — poniedziałek; `TUE` — wtorek; `WED` — środa; `THU` — czwartek; `FRI` — piątek; `SAT` — sobota; `SUN` — niedziela | `[]` | `days` |
| **Początek**<br>Czas serwera: 18:00 | napisz na czacie | `00:00` | `from` |
| **Koniec**<br>Czas serwera: 22:00 | napisz na czacie | `23:59` | `to` |
| **W jakim świecie (nieobowiązkowe)**<br>Żaden — we wszystkich światach mapy | Klik — wybierz mapy | `[]` | `worlds` |
| **Pasek u góry**<br>Zdrowie lub wynik u góry ekranu | wł. lub wył. | `false` | `boss-bar` |
| **Kolor paska** | klik — wybierz z listy: `PINK` — Różowy; `BLUE` — Niebieski; `RED` — Czerwony; `GREEN` — Zielony; `YELLOW` — Żółty; `PURPLE` — Fioletowy; `WHITE` — Biały | `YELLOW` | `bar-color` |
| **Punktów na nagrodę, co najmniej**<br>Kto ma mniej punktów, nie dostanie nagrody nawet na pierwszym miejscu | od 1 do 100000 | `1` | `min-score` |

<a id="boss"></a>
## Boss → Bossowie i plan

Plik: `plugins/IBEconomy/events/boss.yml` → `list`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `wither-king`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:bon-wither-king}` | `name` |
| **Kolor nazwy**<br>Nic nie wybrano — jak w samej nazwie | klik — wybierz z listy | — | `color` |
| **Ikona** | kliknij przedmiot w swoim ekwipunku na dole | `WITHER_SKELETON_SKULL` | `icon` |
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Poziom**<br>Widać go w nazwie i kolorze paska. Siłę ustawia się osobno | klik — wybierz z listy: `common` — Zwykły; `rare` — Rzadki; `epic` — Epicki; `legendary` — Legendarny; `mythic` — Mityczny | `mythic` | `tier` |
| **Szansa na wyjście**<br>Za każdym razem wychodzi losowy boss. Dwa razy większa liczba — dwa razy częściej, 0 — tylko przyciskiem „Zacznij teraz” | od 0 do 1000 | `10` | `chance` |
| **Jaki mob** | klik — wybierz z listy: `ZOMBIE`; `HUSK` — Posuch; `SKELETON` — Szkielet; `STRAY` — Tułacz; `WITHER_SKELETON` — Witherowy szkielet; `PIGLIN_BRUTE` — Brutalny piglin; `VINDICATOR` — Obrońca; `IRON_GOLEM` — Żelazny golem; `RAVAGER` — Pustoszyciel; `BLAZE` — Płomyk; `SPIDER` — Pająk; `ZOGLIN`; `WARDEN` — Strażnik | `WITHER_SKELETON` | `mob` |
| **Zdrowie** | od 1 do 1000000 | `2000` | `health` |
| **Obrażenia ciosu** | od 0 do 1000 | `40` | `damage` |
| **Szybkość, zombie: 0.23** | od 0.05 do 1 | `0.28` | `speed` |
| **Rozmiar, 1 — zwykły** | od 0.3 do 8 | `2` | `size` |
| **Świeci** | wł. lub wył. | `true` | `glow` |
| **Minut** | od 1 do 10000 | `12` | `minutes` |
| **Pieniądze dla wszystkich, wg obrażeń**<br>Wspólna pula. Połowa obrażeń — połowa pieniędzy. Nagrody za miejsca są dodatkowe | liczba | `40000` | `money` |
| **Waluta** | wybierz walutę z listy | `""` | `currency` |
| **Umiejętności** | otwórz, klik włącza każdy: `lightning` — Pioruny; `shockwave` — Odrzuca; `pull` — Przyciąga; `fire` — Podpala; `poison` — Trucizna; `minions` — Wzywa sługi; `rage` — Szał pod koniec; `leap` — Skacze i uderza w ziemię; `dash` — Szarżuje na gracza; `freeze` — Zamraża, 3 s; `blind` — Oślepia, 4 s; `heal` — Leczy się o 5%; `shield` — Tarcza, 4 s; `fireballs` — Kule ognia; `blink` — Pojawia się za plecami | `[lightning, shockwave, fireballs, blink, shield, heal, minions, rage]` | `abilities` |
| **Umiejętność co, sekund**<br>Im mniejsza liczba, tym częściej sztuczki | od 3 do 600 | `8` | `ability-seconds` |
| **Sługi: jaki mob** | klik — wybierz z listy: `ZOMBIE`; `HUSK` — Posuch; `SKELETON` — Szkielet; `STRAY` — Tułacz; `WITHER_SKELETON` — Witherowy szkielet; `PIGLIN_BRUTE` — Brutalny piglin; `VINDICATOR` — Obrońca; `IRON_GOLEM` — Żelazny golem; `RAVAGER` — Pustoszyciel; `BLAZE` — Płomyk; `SPIDER` — Pająk; `ZOGLIN`; `WARDEN` — Strażnik | `SKELETON` | `minions.mob` |
| **Sługi: ile** | od 0 do 20 | `3` | `minions.count` |
| **Co ma w ręce**<br>Tylko wygląd, obrażenia bez zmian | klik — wybierz z listy: `AIR`, `IRON_SWORD`, `IRON_AXE`, `MACE`… | `AIR` | `weapon` |
| **Nagrody za trzy miejsca**<br>[GUIDE](GUIDE.pl.md#boss-prizes) | otwórz | — | `prizes` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Na których arenach**<br>Boss wychodzi tylko na arenach PvP, na dowolnej mapie. Żadna niezaznaczona — nigdzie | Klik — wybierz mapy | `[all]` | `arenas` |
| **Gdy aren jest kilka** | klik — wybierz z listy: `all` — Na wszystkich naraz; `random` — Na jednej, losowo | `all` | `start-on` |
| **Według planu**<br>Wyłączone — tylko „Rozpocznij teraz” | wł. lub wył. | `true` | `schedule` |
| **Co ile minut** | od 1 do 100000 | `240` | `every-minutes` |
| **Plus losowo, minut**<br>Co 90 i plus 30 — następne za 90–120 minut | od 0 do 100000 | `60` | `spread-minutes` |
| **Graczy online, co najmniej**<br>0 — nawet na pustym serwerze | od 0 do 1000 | `0` | `min-players` |
| **Dni**<br>Nic nie wybrano — codziennie | otwórz, klik włącza każdy: `MON` — poniedziałek; `TUE` — wtorek; `WED` — środa; `THU` — czwartek; `FRI` — piątek; `SAT` — sobota; `SUN` — niedziela | `[]` | `days` |
| **Początek**<br>Czas serwera: 18:00 | napisz na czacie | `00:00` | `from` |
| **Koniec**<br>Czas serwera: 22:00 | napisz na czacie | `23:59` | `to` |
| **Gracze się wtedy nie biją** | wł. lub wył. | `false` | `no-pvp` |
| **Pasek u góry**<br>Zdrowie lub wynik u góry ekranu | wł. lub wył. | `true` | `boss-bar` |
| **Kolor paska** | klik — wybierz z listy: `PINK` — Różowy; `BLUE` — Niebieski; `RED` — Czerwony; `GREEN` — Zielony; `YELLOW` — Żółty; `PURPLE` — Fioletowy; `WHITE` — Biały | `PURPLE` | `bar-color` |
| **Obrażeń na nagrodę, co najmniej, %**<br>Kto zadał mniej, nie dostanie ani udziału, ani nagrody | od 0 do 100 | `1` | `min-damage-percent` |

<a id="contest-prizes"></a>
## Zawody / Boss → Nagrody za trzy miejsca

Plik: `plugins/IBEconomy/events/contests.yml` → `prizes`

U bossa te same przyciski, plik `plugins/IBEconomy/events/boss.yml` → `list.<id>.prizes`. [Jak to działa, przykłady](GUIDE.pl.md#boss-prizes), [słowa do komend](GUIDE.pl.md#command-words).

We wpisie z pliku, na przykład `1`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nagroda: pieniądze** | liczba | `5000` | `money` |
| **Waluta** | wybierz walutę z listy | `""` | `currency` |
| **Nagroda: przedmioty** | otwórz i klikaj przedmioty w swoim ekwipunku; Shift + klik — ilość (i szansa) | `[]` | `items` |
| **Komendy**<br>Wykonuje konsola, %player% to gracz: ibcase givekey %player% common 1 | Klik — wiersz po wierszu | `[]` | `commands` |
| **Nazwa nagrody**<br>Gdy nagrodą jest komenda: {key:rare} | napisz na czacie | — | `text` |

<a id="deathchest"></a>
## Skrzynia śmierci

Plik: `plugins/IBEconomy/events/death-chest.yml` → `list`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `death`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:dcn-death}` | `name` |
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Blok skrzyni** | kliknij przedmiot w swoim ekwipunku na dole | `CHEST` | `block` |
| **Jak często się trafia**<br>Więcej niż inne — częściej | od 0 do 10000 | `10` | `weight` |
| **Różnych rzeczy, co najmniej** | od 1 do 27 | `6` | `min-items` |
| **Rzeczy najwyżej** | od 1 do 27 | `10` | `max-items` |
| **Co w środku**<br>Rzeczy, każda ze swoją szansą | otwórz i klikaj przedmioty w swoim ekwipunku; Shift + klik — ilość (i szansa) | … | `items` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Na których arenach**<br>Skrzynia pojawia się tylko na arenach PvP. Żadna niezaznaczona — nigdzie | Klik — wybierz mapy | `[all]` | `arenas` |
| **Gdy aren jest kilka** | klik — wybierz z listy: `all` — Na wszystkich naraz; `random` — Na jednej, losowo | `random` | `start-on` |
| **Według planu**<br>Wyłączone — tylko „Rozpocznij teraz” | wł. lub wył. | `true` | `schedule` |
| **Co ile minut** | od 1 do 100000 | `180` | `every-minutes` |
| **Plus losowo, minut**<br>Co 90 i plus 30 — następne za 90–120 minut | od 0 do 100000 | `30` | `spread-minutes` |
| **Graczy online, co najmniej**<br>0 — nawet na pustym serwerze | od 0 do 1000 | `2` | `min-players` |
| **Dni**<br>Nic nie wybrano — codziennie | otwórz, klik włącza każdy: `MON` — poniedziałek; `TUE` — wtorek; `WED` — środa; `THU` — czwartek; `FRI` — piątek; `SAT` — sobota; `SUN` — niedziela | `[]` | `days` |
| **Początek**<br>Czas serwera: 18:00 | napisz na czacie | `00:00` | `from` |
| **Koniec**<br>Czas serwera: 22:00 | napisz na czacie | `23:59` | `to` |
| **Otworzy się po, sekund**<br>Wcześniej nie da się otworzyć, odliczanie jest nad nią | od 0 do 100000 | `120` | `open-after-seconds` |
| **Zostaje, minut** | od 1 do 10000 | `5` | `stay-minutes` |
| **Promień nad skrzynią** | wł. lub wył. | `true` | `beam` |

<a id="courier"></a>
## Kurier

Plik: `plugins/IBEconomy/events/courier.yml`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Gdzie działa**<br>Brak map — nigdzie nie działa | Klik — wybierz mapy | `[]` | `maps` |
| **W jakim świecie (nieobowiązkowe)**<br>Gdzie pojawia się odbiorca. Żaden — plugin wybierze sam | Klik — wybierz mapy | `[]` | `worlds` |
| **Waluta** | wybierz walutę z listy | `""` | `currency` |
| **Zapłata podstawowa** | liczba | `100` | `pay.base` |
| **Plus za każde 100 bloków** | liczba | `200` | `pay.per-100-blocks` |
| **Najwyżej, 0 — bez limitu** | liczba | `5000` | `pay.max` |
| **Nie bliżej niż, bloków**<br>Od gracza, który wziął paczkę | od 1 do 1000000 | `150` | `min-distance` |
| **Nie dalej niż, bloków** | od 1 do 1000000 | `600` | `max-distance` |
| **Czas podstawowy, sekund** | od 0 do 100000 | `60` | `time.base-seconds` |
| **Plus sekund za 100 bloków** | od 0 do 100000 | `30` | `time.seconds-per-100-blocks` |
| **Paczek dziennie, 0 — bez limitu** | od 0 do 100000 | `5` | `per-day` |
| **Teleport — przepada** | wł. lub wył. | `true` | `lose-on-teleport` |
| **Śmierć — przepada** | wł. lub wył. | `true` | `lose-on-death` |
| **Kompas u góry ekranu**<br>Strzałka i odległość do miejsca dla graczy mapy | wł. lub wył. | `true` | `compass` |
| **Kolor paska** | klik — wybierz z listy: `PINK` — Różowy; `BLUE` — Niebieski; `RED` — Czerwony; `GREEN` — Zielony; `YELLOW` — Żółty; `PURPLE` — Fioletowy; `WHITE` — Biały | `GREEN` | `bar-color` |
| **Przycisk teleportu dla adminów**<br>Admini widzą na czacie przycisk teleportu, gracze nie | wł. lub wył. | `true` | `admin-teleport` |

<a id="pass"></a>
## Karnet sezonowy

Plik: `plugins/IBEconomy/game/pass.yml` → `pass.levels`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `1`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Dla wszystkich: pieniądze** | liczba | `200` | `free.money` |
| **Dla wszystkich: waluta** | wybierz walutę z listy | — | `free.currency` |
| **Dla wszystkich: przedmioty** | otwórz i klikaj przedmioty w swoim ekwipunku; Shift + klik — ilość (i szansa) | — | `free.items` |
| **Dla wszystkich: komendy** | Klik — wiersz po wierszu | — | `free.commands` |
| **Dla wszystkich: tekst w menu** | napisz na czacie | — | `free.text` |
| **Premium: pieniądze** | liczba | `10` | `premium.money` |
| **Premium: waluta** | wybierz walutę z listy | `rubies` | `premium.currency` |
| **Premium: przedmioty** | otwórz i klikaj przedmioty w swoim ekwipunku; Shift + klik — ilość (i szansa) | — | `premium.items` |
| **Premium: komendy** | Klik — wiersz po wierszu | — | `premium.commands` |
| **Premium: tekst w menu** | napisz na czacie | — | `premium.text` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Wspólny czy osobny dla mapy** | klik — wybierz z listy: `per-map` — każda mapa ma swój; `server` — jeden na serwer | `per-map` | `mode` |
| **Mapy**<br>Grupy z world-groups albo światy. Puste — na wszystkich mapach | Klik — wybierz mapy | `[]` | `maps` |
| **Nie na tych mapach** | Klik — wybierz mapy | `[hub]` | `disabled-maps` |
| **Nowy sezon** | klik — wybierz z listy: `monthly` — co miesiąc; `weekly` — co tydzień; `never` — nigdy | `monthly` | `reset` |
| **XP na poziom** | od 1 do 1000000 | `100` | `xp-per-level` |
| **Uprawnienie premium**<br>Kto je ma, dostaje nagrody premium: group.vip | napisz na czacie | `group.vip` | `premium-permission` |
| **Nazwa premium** | napisz na czacie | `VIP` | `premium-name` |

<a id="events"></a>
## Eventy ekonomiczne

Plik: `plugins/IBEconomy/economy/economy-events.yml` → `economy-events.list`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `double-weekend`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:ev-name-weekend}` | `name` |
| **Działa** | wł. lub wył. | `false` | `enabled` |
| **Dni**<br>Nic nie wybrano — codziennie | otwórz, klik włącza każdy: `MON` — poniedziałek; `TUE` — wtorek; `WED` — środa; `THU` — czwartek; `FRI` — piątek; `SAT` — sobota; `SUN` — niedziela | `[SAT, SUN]` | `days` |
| **Początek**<br>Czas serwera: 18:00 | napisz na czacie | `00:00` | `from` |
| **Koniec**<br>Czas serwera: 22:00 | napisz na czacie | `23:59` | `to` |
| **Pieniądze za moby i rudę ×** | liczba | `2` | `earnings-multiplier` |
| **Ceny sprzedaży ×** | liczba | — | `sell-multiplier` |
| **XP karnetu za zadania ×** | liczba | `2` | `quest-xp-multiplier` |
| **Zniżka w sklepie, %** | od 0 do 100 | — | `shop-discount` |
| **Kasyno bierze mniej o, %** | od 0 do 100 | — | `casino-edge-minus` |
| **Mapy**<br>Grupy z world-groups albo światy. Puste — na wszystkich mapach | Klik — wybierz mapy | `[]` | `maps` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Pisać na czacie** | wł. lub wył. | `true` | `announce` |

<a id="achievements"></a>
## Osiągnięcia

Plik: `plugins/IBEconomy/game/achievements.yml` → `achievements`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

We wpisie z pliku, na przykład `first-money`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:ach-first-money}` | `name` |
| **Ikona** | kliknij przedmiot w swoim ekwipunku na dole | `GOLD_NUGGET` | `icon` |
| **Co zrobić** | klik — wybierz z listy: `earn-money` — Zarobić pieniądze; `sell-items` — Sprzedać przedmioty; `sell-money` — Zarobić na sprzedaży; `mine` — Wykopać rudę; `kill` — Zabić moby; `quest` — Ukończyć zadania; `case-open` — Otworzyć skrzynkę; `auction-sell` — Sprzedać na aukcji; `auction-buy` — Kupić na aukcji; `daily-streak` — Dni /daily z rzędu; `collection` — Ukończyć kolekcje; `contract` — Udział w kontraktach; `arena-kill` — Pokonać graczy na arenie PvP; `duel-win` — Wygrać pojedynki; `airdrop` — Opróżnić zrzuty; `contest` — Zająć nagradzane miejsce w zawodach; … | `earn-money` | `type` |
| **Ile**<br>W nazwie {target} to ta liczba | liczba | `1000` | `target` |
| **Tylko to**<br>Blok, mob albo skrzynka: DIAMOND, ZOMBIE, common. Puste — liczy się wszystko | napisz na czacie | — | `filter` |
| **Tytuł**<br>Gracz ustawia go w menu. Pokazuje %ibeco_title%. Puste — brak | napisz na czacie | — | `title` |
| **Mapy**<br>Grupy z world-groups albo światy. Puste — na wszystkich mapach | Klik — wybierz mapy | — | `maps` |
| **Nagroda: pieniądze** | liczba | `100` | `reward.money` |
| **Waluta** | wybierz walutę z listy | — | `reward.currency` |
| **Nagroda: przedmioty** | otwórz i klikaj przedmioty w swoim ekwipunku; Shift + klik — ilość (i szansa) | — | `reward.items` |
| **Komendy**<br>Wykonuje konsola, %player% to gracz: ibcase givekey %player% common 1 | Klik — wiersz po wierszu | — | `reward.commands` |
| **Nazwa nagrody**<br>Gdy nagrodą jest komenda: {key:rare} | napisz na czacie | — | `reward.text` |

<a id="stickers"></a>
## Naklejki

Plik: `plugins/IBEconomy/game/stickers.yml` → `packs`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `heroes`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:stp-heroes}` | `name` |
| **Kolor** | jeden z 16 kolorów albo własny | `&b` | `color` |
| **Ikona** | kliknij przedmiot w swoim ekwipunku na dole | `SHIELD` | `icon` |
| **Cena** | liczba | `80` | `price` |
| **Waluta** | wybierz walutę z listy | `rubies` | `currency` |
| **Działa** | wł. lub wył. | `true` | `enabled` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Nie na tych mapach** | Klik — wybierz mapy | `[]` | `disabled-maps` |
| **Wygląd po nicku**<br>%sticker% — sama naklejka | napisz na czacie | ` %sticker%` | `format` |
| **Kolor: zwykłe** | jeden z 16 kolorów albo własny | `&7` | `rarities.common` |
| **Kolor: niezwykłe** | jeden z 16 kolorów albo własny | `&b` | `rarities.uncommon` |
| **Kolor: rzadkie** | jeden z 16 kolorów albo własny | `&a` | `rarities.rare` |
| **Kolor: epickie** | jeden z 16 kolorów albo własny | `&e` | `rarities.epic` |
| **Kolor: legendarne** | jeden z 16 kolorów albo własny | `&6` | `rarities.legendary` |

<a id="sticker"></a>
## Naklejki → zestaw → własne naklejki

Plik: `plugins/IBEconomy/game/stickers.yml` → `packs.heroes.own`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | — | `name` |
| **Kolor** | jeden z 16 kolorów albo własny | — | `color` |
| **Działa** | wł. lub wył. | `true` | `enabled` |

<a id="boosters"></a>
## Boostery

Plik: `plugins/IBEconomy/game/boosters.yml` → `boosters.list`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `x1_5`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:booster-name-x1_5}` | `name` |
| **Ikona** | kliknij przedmiot w swoim ekwipunku na dole | `LIME_DYE` | `icon` |
| **Pieniędzy ×** | od 1 do 100 | `1.5` | `multiplier` |
| **Minut** | od 1 do 100000 | `30` | `minutes` |
| **Cena** | liczba | `5000` | `price` |
| **Waluta** | wybierz walutę z listy | `""` | `currency` |
| **Dla całej mapy** | wł. lub wył. | `false` | `global` |
| **Uprawnienie**<br>Widzą tylko ci, którzy je mają. ! na początku — tylko ci bez niego. Puste — wszyscy | napisz na czacie | — | `permission` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Co zwiększa** | otwórz, klik włącza każdy: `earnings` — moby i ruda; `sell` — /sell; `jobs` — prace | `[earnings, sell, jobs]` | `applies-to` |
| **Własny i wspólny się sumują** | wł. lub wył. | `true` | `stack` |
| **Pieniądze do skarbca** | wł. lub wył. | `true` | `to-treasury` |

<a id="promo"></a>
## Kody promocyjne

Plik: `plugins/IBEconomy/config.yml` → `promo-codes.codes`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nagroda: pieniądze** | liczba | — | `amount` |
| **Waluta** | wybierz walutę z listy | — | `currency` |
| **Nagroda: przedmioty** | otwórz i klikaj przedmioty w swoim ekwipunku; Shift + klik — ilość (i szansa) | — | `items` |
| **Komendy**<br>Wykonuje konsola, %player% to gracz: ibcase givekey %player% common 1 | Klik — wiersz po wierszu | — | `commands` |
| **Użyć łącznie**<br>0 — bez limitu | liczba | — | `uses` |
| **Na gracza, 0 — bez limitu** | od 1 do 1000 | — | `per-player` |
| **Do którego dnia**<br>Na przykład 2027-01-31. Puste — zawsze | napisz na czacie | — | `expires` |
| **Uprawnienie**<br>Widzą tylko ci, którzy je mają. ! na początku — tylko ci bez niego. Puste — wszyscy | napisz na czacie | — | `permission` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |

<a id="announce"></a>
## Płatne ogłoszenia

Plik: `plugins/IBEconomy/shops/announce.yml`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Mapy**<br>Grupy z world-groups albo światy. Puste — na wszystkich mapach | Klik — wybierz mapy | `[]` | `maps` |
| **Nie na tych mapach** | Klik — wybierz mapy | `[hub, lobby, spawn]` | `disabled-maps` |
| **Cena** | liczba | `1500` | `price` |
| **Waluta** | wybierz walutę z listy | `""` | `currency` |
| **Jeden gracz co, min** | liczba | `10` | `cooldown-minutes` |
| **Między dwoma, s** | liczba | `60` | `pause-seconds` |
| **Liter, minimum** | liczba | `5` | `min-length` |
| **Liter, maksimum** | liczba | `120` | `max-length` |
| **Linki dozwolone** | wł. lub wył. | `false` | `links` |
| **Dźwięk** | napisz na czacie | `BLOCK_NOTE_BLOCK_PLING` | `sound` |
| **Wygląd**<br>%player% — kto, %text% — tekst | Klik — wiersz po wierszu | … | `format` |

<a id="smith"></a>
## Kowal

Plik: `plugins/IBEconomy/shops/smith.yml`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Mapy**<br>Grupy z world-groups albo światy. Puste — na wszystkich mapach | Klik — wybierz mapy | `[]` | `maps` |
| **Nie na tych mapach** | Klik — wybierz mapy | `[hub, lobby, spawn]` | `disabled-maps` |
| **Waluta** | wybierz walutę z listy | `""` | `currency` |
| **Naprawa** | wł. lub wył. | `true` | `repair.enabled` |
| **Ceny naprawy**<br>Pełna naprawa wg materiału: IRON, DIAMOND, ELYTRA | otwórz: własna wartość dla każdego przywileju | … | `repair.prices` |
| **Drożej za poziom zaklęcia, %** | liczba | `5` | `repair.percent-per-enchant-level` |
| **Nie taniej niż** | liczba | `10` | `repair.min-price` |
| **Zaklinanie** | wł. lub wył. | `true` | `enchant.enabled` |
| **Ceny zaklęć**<br>Cena poziomu 1; poziom 2 — dwa razy więcej. 0 — nie do kupienia | otwórz: własna wartość dla każdego przywileju | … | `enchant.prices` |
| **Najwyższe poziomy**<br>sharpness 7 — wyżej niż w grze. Brak — jak w Minecraft | otwórz: własna wartość dla każdego przywileju | `[]` | `enchant.max-level` |
| **Nie do kupienia** | Klik — wiersz po wierszu | `[binding_curse, vanishing_curse]` | `enchant.disabled` |

<a id="drinks"></a>
## Napoje → Napoje

Plik: `plugins/IBEconomy/shops/drinks.yml` → `sections.drinks.items`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `lemonade`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:dr-lemonade}` | `name` |
| **Kolor** | jeden z 16 kolorów albo własny | `&e` | `color` |
| **Ikona** | kliknij przedmiot w swoim ekwipunku na dole | `POTION` | `icon` |
| **Cena** | liczba | `150` | `price` |
| **Waluta** | wybierz walutę z listy | — | `currency` |
| **Przerwa, s** | liczba | `30` | `cooldown-seconds` |
| **Efekty** | otwórz: wybierz efekty, poziomy i sekundy | `[speed;1;480]` | `effects` |
| **Działa** | wł. lub wył. | `true` | `enabled` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Mapy**<br>Grupy z world-groups albo światy. Puste — na wszystkich mapach | Klik — wybierz mapy | `[]` | `maps` |
| **Nie na tych mapach** | Klik — wybierz mapy | `[hub, lobby, spawn]` | `disabled-maps` |
| **Ten dział działa** | wł. lub wył. | `true` | `sections.drinks.enabled` |

<a id="vapes"></a>
## Napoje → Vape'y

Plik: `plugins/IBEconomy/shops/drinks.yml` → `sections.vapes.items`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `mint`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:dr-vape-mint}` | `name` |
| **Kolor** | jeden z 16 kolorów albo własny | `&b` | `color` |
| **Ikona** | kliknij przedmiot w swoim ekwipunku na dole | `BREEZE_ROD` | `icon` |
| **Cena** | liczba | `300` | `price` |
| **Buchów w jednym** | od 1 do 10000 | `20` | `puffs` |
| **Waluta** | wybierz walutę z listy | — | `currency` |
| **Przerwa, s** | liczba | `60` | `cooldown-seconds` |
| **Efekty** | otwórz: wybierz efekty, poziomy i sekundy | `[speed;1;300, slow_falling;1;30]` | `effects` |
| **Działa** | wł. lub wył. | `true` | `enabled` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Mapy**<br>Grupy z world-groups albo światy. Puste — na wszystkich mapach | Klik — wybierz mapy | `[]` | `maps` |
| **Nie na tych mapach** | Klik — wybierz mapy | `[hub, lobby, spawn]` | `disabled-maps` |
| **Vape są w sprzedaży**<br>Wł. — w /shop na Survivalu pojawi się kategoria „Vape”. Lepiej nie na serwerach z dziećmi | wł. lub wył. | `false` | `sections.vapes.enabled` |
| **Także w menu /drinks** | wł. lub wył. | `false` | `sections.vapes.in-drinks` |

<a id="storage"></a>
## Osobisty magazyn

Plik: `plugins/IBEconomy/shops/storage.yml` → `pages`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Cena** | liczba | — | `price` |
| **Waluta** | wybierz walutę z listy | — | `currency` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Mapy**<br>Grupy z world-groups albo światy. Puste — na wszystkich mapach | Klik — wybierz mapy | `[]` | `maps` |
| **Nie na tych mapach** | Klik — wybierz mapy | `[hub, lobby, spawn, anarchy]` | `disabled-maps` |
| **Nie wolno wkładać**<br>SPAWNER, *SHULKER_BOX (* — dowolne litery) | Klik — wiersz po wierszu | `[]` | `blocked` |
| **Strony gratis dla rang** | otwórz: własna wartość dla każdego przywileju | … | `gift-pages` |
| **Czyścić przy wipe** | wł. lub wył. | `false` | `clear-on-wipe` |

<a id="casino"></a>
## Kasyno

Plik: `plugins/IBEconomy/game/casino.yml` → `casino`

**Karta jednego wpisu**

We wpisie z pliku, na przykład `enabled`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Waluta** | wybierz walutę z listy | — | `currency` |
| **Najmniejsza stawka** | liczba | — | `min` |
| **Największa stawka** | liczba | — | `max` |
| **Prowizja od pieniędzy, %**<br>Trafia do skarbca. 0 — brak | od 0 do 100 | — | `fee-percent` |
| **Kasyno zatrzymuje, %** | od 0 do 100 | — | `house-edge` |
| **Gier dziennie**<br>0 — bez limitu | liczba | — | `daily-plays` |
| **Własnych zakładów naraz** | liczba | — | `max-open` |
| **Zakład czeka, min** | liczba | — | `expire-minutes` |
| **Wyzwanie czeka, s** | liczba | — | `expire-seconds` |
| **Runda, s** | liczba | — | `duration-seconds` |
| **Czekać na drugiego, min** | liczba | — | `wait-minutes` |
| **Graczy maksymalnie** | liczba | — | `max-players` |
| **Czas na wybór, s** | liczba | — | `pick-seconds` |
| **Czas na stawki, s** | liczba | — | `betting-seconds` |
| **Między rundami, s** | liczba | — | `round-seconds` |
| **Szybkość wzrostu** | liczba | — | `speed` |
| **Największy mnożnik** | liczba | — | `max-multiplier` |
| **Czerwone płaci ×** | liczba | — | `payout-red` |
| **Czarne płaci ×** | liczba | — | `payout-black` |
| **Zielone płaci ×** | liczba | — | `payout-green` |
| **Min na start** | od 1 do 24 | — | `default-mines` |
| **Ogłaszać stawki od** | liczba | — | `broadcast-bet` |
| **Przyciski stawek** | Klik — wiersz po wierszu | — | `quick-bets` |
| **Grać też komendą** | wł. lub wył. | — | `play-by-command` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Limit strat dziennie**<br>0 — bez limitu | liczba | `0` | `daily-loss-limit` |
| **Ogłaszać wygrane od** | liczba | `10000` | `broadcast-win` |
| **Multikonta nie grają ze sobą** | wł. lub wył. | `true` | `block-alts` |
| **Można stawiać rubiny** | wł. lub wył. | `false` | `allow-extra-currencies` |
| **Nie na tych mapach** | Klik — wybierz mapy | `[hub]` | `disabled-maps` |

<a id="slots"></a>
## Kasyno → Automaty: symbole

Plik: `plugins/IBEconomy/game/casino.yml` → `casino.slots.symbols`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Przedmiot** | kliknij przedmiot w swoim ekwipunku na dole | — | `item` |
| **Jak często (waga)**<br>Więcej niż inne — wypada częściej | liczba | — | `weight` |
| **Trzy takie same: stawka ×** | liczba | — | `pay3` |
| **Dwa takie same: stawka ×** | liczba | — | `pay2` |

<a id="clan-common"></a>
## Klany → Ustawienia główne

Plik: `plugins/IBEconomy/clans/clans.yml`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Cena klanu** | liczba | `10000` | `create.price` |
| **Nazwa: minimum** | od 1 do 32 | `3` | `create.name-min` |
| **Nazwa: maksimum** | od 1 do 32 | `16` | `create.name-max` |
| **Tag: minimum** | od 1 do 16 | `2` | `create.tag-min` |
| **Tag: maksimum** | od 1 do 16 | `5` | `create.tag-max` |
| **Zakazane słowa** | Klik — wiersz po wierszu | … | `create.banned-words` |
| **Pisać na czacie** | wł. lub wył. | `true` | `create.announce` |
| **Nie na tych mapach** | Klik — wybierz mapy | `[hub]` | `disabled-maps` |
| **Po wyjściu czekać, h** | liczba | `24` | `rejoin-hours` |
| **Nowicjusz, dni** | liczba | `3` | `novice-days` |
| **Zaproszenie ważne, h** | liczba | `48` | `invite-hours` |
| **Swoi się nie biją** | wł. lub wył. | `true` | `friendly-fire.protect` |
| **Lider może przełączyć** | wł. lub wył. | `true` | `friendly-fire.allow-toggle` |
| **Czat klanu** | wł. lub wył. | `true` | `chat.enabled` |
| **Wygląd czatu** | napisz na czacie | `&8[%tag%&8] &7%role% &f%player%&8: &a%message%` | `chat.format` |
| **Dom klanu** | wł. lub wył. | `true` | `home.enabled` |
| **Stać w miejscu, s** | liczba | `5` | `home.warmup-seconds` |
| **Przerwa, s** | liczba | `60` | `home.cooldown-seconds` |
| **Nowy lider po, dni** | liczba | `30` | `inactive.leader-days` |
| **Rozwiązać po, dni**<br>0 — nigdy | liczba | `0` | `inactive.disband-days` |
| **Sojuszników maksymalnie** | liczba | `3` | `alliances.max` |

<a id="clan-money"></a>
## Klany → Pieniądze i wipe

Plik: `plugins/IBEconomy/clans/clans.yml`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Skarbiec klanu** | wł. lub wył. | `true` | `bank.enabled` |
| **Składki** | wł. lub wył. | `true` | `bank.fee.enabled` |
| **Składka co, dni** | liczba | `7` | `bank.fee.every-days` |
| **Największa składka** | liczba | `100000` | `bank.fee.max` |
| **Procent z zarobków** | wł. lub wył. | `true` | `bank.percent.enabled` |
| **Największy procent** | od 0 do 100 | `10` | `bank.percent.max` |
| **Magazyn klanu** | wł. lub wył. | `true` | `vault.enabled` |
| **Nie wolno wkładać**<br>SPAWNER, *SHULKER_BOX (* — dowolne litery) | Klik — wiersz po wierszu | `[]` | `vault.blocked` |
| **Pensje co, dni** | liczba | `7` | `salaries.every-days` |
| **Największa pensja** | liczba | `50000` | `salaries.max` |
| **Rubiny klanu** | wł. lub wył. | `true` | `rubies.enabled` |
| **Zmiana nazwy, rubiny** | liczba | `100` | `rubies.rename-price` |
| **Własna ikona, rubiny** | liczba | `50` | `rubies.icon-price` |
| **Drugi dom, rubiny** | liczba | `150` | `rubies.second-home-price` |
| **Wipe: zostaje w skarbcu, %** | od 0 do 100 | `0` | `wipe.keep-bank-percent` |
| **Wipe: czyścić magazyn** | wł. lub wył. | `true` | `wipe.clear-vault` |
| **Wipe: usunąć domy** | wł. lub wył. | `true` | `wipe.clear-homes` |

<a id="clan-roles"></a>
## Klany → Role

Plik: `plugins/IBEconomy/clans/clans.yml` → `roles`

We wpisie z pliku, na przykład `deputy`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Co wolno** | otwórz, klik włącza każdy: `vault` — magazyn; `invite` — zapraszać; `kick` — wyrzucać; `withdraw` — wypłacać ze skarbca; `sethome` — ustawiać dom; `settings` — ustawienia; `roles` — nadawać role; `upgrade` — kupować ulepszenia | … | `perms` |
| **Ze skarbca dziennie** | liczba | `50000` | `withdraw-per-day` |

<a id="clan-levels"></a>
## Klany → Poziomy

Plik: `plugins/IBEconomy/clans/clans.yml` → `levels`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Potrzebne doświadczenie** | liczba | — | `xp` |
| **Członków** | liczba | — | `members` |
| **Pól magazynu** | od 0 do 54 | — | `vault` |
| **Skarbiec mieści** | liczba | — | `bank` |
| **Domów** | liczba | — | `homes` |

<a id="clan-xp"></a>
## Klany → Doświadczenie

Plik: `plugins/IBEconomy/clans/clans.yml` → `xp.sources`

**Karta jednego wpisu**

We wpisie z pliku, na przykład `sell-money`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Za każde** | liczba | `1000` | `each` |
| **Daje doświadczenie** | liczba | `1` | `xp` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Od gracza dziennie, maks.** | liczba | `100` | `daily-limit-per-player` |
| **Liczyć graczy z jednego IP**<br>Wył. — zabicie własnego drugiego konta nic nie daje | wł. lub wył. | `false` | `count-same-ip` |

<a id="clan-tasks"></a>
## Klany → Zadania

Plik: `plugins/IBEconomy/clans/clans.yml` → `tasks.list`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Co zrobić** | klik — wybierz z listy: `sell-money` — Zarobić na sprzedaży; `kill` — Zabić moby; `mine` — Wykopać rudę; `quest` — Ukończyć zadania; `online` — Minut online; `player-kill` — Zabić graczy; `auction-sell` — Sprzedać na aukcji; `daily` — Odebrać codzienną nagrodę | — | `type` |
| **Ilość** | liczba | — | `amount` |
| **Nagroda: pieniądze** | liczba | — | `money` |
| **Daje doświadczenie** | liczba | — | `xp` |
| **Mapy**<br>Grupy z world-groups albo światy. Puste — na wszystkich mapach | Klik — wybierz mapy | — | `maps` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Zadań tygodniowo** | liczba | `3` | `per-week` |

<a id="clan-boosters"></a>
## Klany → Boostery klanu

Plik: `plugins/IBEconomy/clans/clans.yml` → `boosters.list`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `small`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Ikona** | kliknij przedmiot w swoim ekwipunku na dole | `GLASS_BOTTLE` | `icon` |
| **Pieniędzy ×** | od 1 do 100 | `1.25` | `multiplier` |
| **Minut** | od 1 do 100000 | `60` | `minutes` |
| **Cena** | liczba | `20000` | `price` |
| **Waluta** | wybierz walutę z listy | `""` | `currency` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Godzin maksymalnie** | liczba | `24` | `max-hours` |

<a id="clan-styles"></a>
## Klany → Style tagu

Plik: `plugins/IBEconomy/clans/clans.yml` → `tag-styles`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

We wpisie z pliku, na przykład `plain`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Nazwa** | napisz na czacie | `{t:cl-style-plain}` | `name` |
| **Wygląd tagu**<br>%tag% — sam tag | napisz na czacie | `&8[&f%tag%&8]` | `format` |
| **Cena** | liczba | `0` | `price` |

<a id="clan-base"></a>
## Klany → Baza i tarcza

Plik: `plugins/IBEconomy/clans/clans.yml` → `base`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Blok bazy** | kliknij przedmiot w swoim ekwipunku na dole | `LODESTONE` | `block` |
| **Rajdy na mapach** | Klik — wybierz mapy | `[anarchy]` | `raid-maps` |
| **Obcy nie wejdą** | wł. lub wył. | `false` | `closed-on-raid-maps` |
| **PvP w bazie** | wł. lub wył. | `true` | `pvp-on-raid-maps` |
| **Dług tolerowany, dni** | liczba | `7` | `grace-days` |
| **Po zniszczeniu czekać, h** | liczba | `24` | `destroyed-hours` |
| **Zasięg wybuchu, bloków** | liczba | `4.0` | `damage-radius` |
| **Obrażenia, gdy nikogo nie ma ×** | od 0 do 1 | `0.5` | `offline-damage` |
| **Rajd trwa, s** | liczba | `120` | `raid-seconds` |
| **Cena naprawy** | liczba | `10000` | `repair-price` |
| **Jak działa tarcza** | klik — wybierz z listy: `parts` — częściami; `strict` — ściśle | `parts` | `shield.mode` |
| **Cena godziny** | liczba | `5000` | `shield.price-per-hour` |
| **Godzin maksymalnie** | liczba | `12` | `shield.max-hours` |
| **Zapas wraca po, h** | liczba | `24` | `shield.refill-hours` |
| **Przerwa po tarczy, h** | liczba | `24` | `shield.cooldown-hours` |
| **Najkrótsza przerwa, h** | liczba | `3` | `shield.min-pause-hours` |
| **Tarcza zamyka wejście** | wł. lub wył. | `true` | `shield.closes-entry` |
| **Ruchomy napis, rubiny** | liczba | `150` | `animated-label-price` |

<a id="clan-base-levels"></a>
## Klany → Poziomy bazy

Plik: `plugins/IBEconomy/clans/clans.yml` → `base.levels`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Rozmiar, bloków szerokości** | od 3 do 501 | — | `size` |
| **Wytrzymałość** | liczba | — | `hp` |
| **Cena** | liczba | — | `price` |
| **Utrzymanie tygodniowo** | liczba | — | `upkeep` |

<a id="clan-wars"></a>
## Klany → Wojny, punkty, sława

Plik: `plugins/IBEconomy/clans/clans.yml`

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Wojny na mapach** | Klik — wiersz po wierszu | `[anarchy]` | `wars.maps` |
| **Najmniejsza stawka** | liczba | `10000` | `wars.min-stake` |
| **Największa stawka** | liczba | `1000000` | `wars.max-stake` |
| **Do skarbca, %** | od 0 do 100 | `5` | `wars.tax-percent` |
| **Przygotowanie, h** | liczba | `24` | `wars.prepare-hours` |
| **Wojna trwa, h** | liczba | `72` | `wars.fight-hours` |
| **Zabójstw do wygranej** | liczba | `50` | `wars.points-to-win` |
| **Ta sama ofiara co, min** | liczba | `10` | `wars.same-victim-minutes` |
| **Nowa wojna po, h** | liczba | `72` | `wars.again-hours` |
| **Punkty przejęcia na mapach** | Klik — wiersz po wierszu | `[anarchy]` | `points.maps` |
| **Przejęcie trwa, s** | liczba | `300` | `points.capture-seconds` |
| **Dochód na godzinę** | liczba | `1000` | `points.income-per-hour` |
| **Punktów na klan** | liczba | `1` | `points.per-clan` |
| **Promień, bloków** | liczba | `6` | `points.radius` |
| **Galeria sław** | wł. lub wył. | `true` | `fame.enabled` |
| **Nagrody wg miejsc** | otwórz: pieniądze za każde miejsce | `[50000, 25000, 10000]` | `fame.prizes` |

<a id="clan-kits"></a>
## Klany → Zestawy klanu

Plik: `plugins/IBEconomy/clans/clans.yml` → `kit.levels`

To lista: klik we wpis otwiera jego kartę, „Dodaj” tworzy nowy.

**Karta jednego wpisu**

We wpisie z pliku, na przykład `2`:

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Przedmioty** | otwórz i klikaj przedmioty w swoim ekwipunku; Shift + klik — ilość (i szansa) | … | `items` |

**Ustawienia ogólne**

| Przycisk | Jak zmienić | Na początku | W pliku |
|---|---|---|---|
| **Działa** | wł. lub wył. | `true` | `enabled` |
| **Co, h** | liczba | `24` | `every-hours` |
| **W klanie co najmniej, h** | liczba | `24` | `member-hours` |
| **Mapy**<br>Grupy z world-groups albo światy. Puste — na wszystkich mapach | Klik — wybierz mapy | `[]` | `maps` |
