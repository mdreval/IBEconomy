<p align="center"><img src="images/banner.png" alt="IB Economy" width="760"></p>

<h1 align="center">IB Economy — Poradnik</h1>

<p align="center">
<a href="GUIDE.md">English</a> · <a href="GUIDE.ru.md">Русский</a> · <a href="GUIDE.uk.md">Українська</a> · <a href="GUIDE.de.md">Deutsch</a> · <a href="GUIDE.es.md">Español</a> · <a href="GUIDE.fr.md">Français</a> · <b>Polski</b> · <a href="GUIDE.pt.md">Português</a> · <a href="GUIDE.tr.md">Türkçe</a> · <a href="GUIDE.zh.md">中文</a>
</p>

<p align="center">
Jak działa każda funkcja i jak ją ustawić — krok po kroku.<br>
Każde ustawienie z wartością domyślną: <a href="CONFIG.pl.md"><b>poradnik konfiguracji</b></a> · Przegląd: <a href="README.pl.md"><b>README</b></a>
</p>

---

<a id="contents"></a>
## Spis treści

| | | |
|---|---|---|
| **1. [Pierwsze kroki](#getting-started)** | **6. [Działki z bloku](#block-privates)** | **11. [Top, hologramy i ekrany](#tops-and-screens)** |
| [Instalacja](#installation) · [Gdzie są ustawienia](#settings-files) · [Przeprowadzka](#moving-in) | **7. [Sklep z regionami](#region-shop)** | [Top](#top) · [Hologramy](#holograms) · [Powitanie](#join-greeting) |
| [Kto trzyma pieniądze](#economy-provider) · [Sieć](#network) | **8. [Skarbiec i podatki](#treasury-and-taxes)** | [Publiczny top](#public-top) · [Bedrock](#bedrock) · [Placeholdery](#placeholders) |
| **2. [Waluty i mapy](#currencies-and-maps)** | [Skarbiec](#treasury) · [Podatki](#taxes) · [Strata przy śmierci](#death-loss) | **12. [Ochrona i narzędzia admina](#protection-and-admin)** |
| [Waluty](#currencies) · [Mapy](#maps) · [Hub i zamknięte mapy](#map-limits) · [Wymiana](#exchange) | **9. [Gry i społeczność](#games-and-community)** | [Ochrona przed multikontami](#alt-protection) · [Cofanie i statystyki](#undo-and-stats) |
| [Pieniądze między mapami](#map-transfer) · [Sezony](#seasons) | [Nagrody za głowę](#bounties) · [Loteria](#lottery) · [Cele](#server-goals) | [Kopie zapasowe](#backups) · [Aktualizacje](#update-check) |
| **3. [Płatności i handel](#paying-and-trading)** | **10. [Sklepy i dotacje](#shops-and-donations)** | **13. [Discord i panel web](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Tabliczki](#signs) · [Konta](#shared-accounts) | [Sklep dotacji](#donation-shop) · [Doładowanie](#website-top-up) | **14. [Języki, komendy, API](#languages-and-api)** |
| **4. [Bank i narzędzia finansowe](#bank-and-money-tools)** | [Subskrypcje](#subscriptions) | **15. [Handlarze (NPC)](#traders)** |
| [Bank](#bank) · [Banknoty](#banknotes) · [Pożyczki](#loans) · [Ubezpieczenie](#insurance) | | [Sklep](#trader-shop) · [Okno wieśniaka](#trader-merchant) · [Urzędnicy](#trader-clerks) |
| **5. [Zarabianie](#earning-money)** | | **16. [Skrzynie i totemy](#cases)** |
| [Za czas gry](#playtime-reward) · [Dzienna](#daily-reward) · [Moby i ruda](#mobs-and-ore) | | [Klucze](#case-keys) · [Nagrody](#case-prizes) · [Totemy](#totems) |
| [Kopalnie](#mines) · [/sell](#sell) · [Nagrody za top](#top-rewards) | | **17. [Kasyno](#casino)** · [Gry](#casino-games) · [Limity](#casino-limits) · [Automaty](#casino-slots) |
| **18. [Aukcja i poczta](#auction)** · [Poczta i paczki](#mail) | **19. [Zadania](#quests)** · **20. [Przepustka sezonowa](#season-pass)** | **21. [Wydarzenia ekonomiczne](#economy-events)** |
| **22. [Menu główne](#main-menu)** · **23. [Własne menu (zamiennik DeluxeMenus)](#custom-menus)** | **24. [Prace](#jobs)** · **25. [Boostery](#boosters)** | **26. [Posągi topki](#top-statues)** · **27. [Przedmioty-menu](#menu-items)** · **28. [Zestawy (kity): przy wejściu, komendą i kliknięciem](#join-kits)** |
| **29. [Kreator ustawień](#setup-wizard)** · **30. [Edytor w grze](#editor)** | **31. [Zlecenia kupna](#orders)** · **32. [Giełda i historia cen](#market)** | **33. [Sklepy graczy: witryna i wyszukiwanie](#player-shops)** · **34. [Skrzynia sprzedająca i różdżka](#sell-chests)** |
| **35. [Płatne komendy](#command-costs)** · **36. [Nagrody za głosy](#votes)** | **37. [Autobalans](#auto-balance)** | **38. [Wykrywanie dupe](#dupe-watch)** |
| **39. [Osiągnięcia](#achievements)** · **40. [Kolekcje](#collections)** | **41. [Kontrakty serwera](#contracts)** · **42. [Aukcja na żywo](#live-auction)** | **43. [Moje statystyki](#my-stats)** · **44. [Prezenty ze sklepu dla wspierających](#gifts)** |
| **45. [Skrzynki myszką](#case-editor)** · **46. [Sprawdzanie ustawień](#doctor)** | **47. [Sklepy z ShopGUI+ i EconomyShopGUI](#shop-import)** · **48. [Zarządzanie ze strony i raport na Discord](#web-manage)** | **49. [Zaplanowany wipe pieniędzy](#wipe-schedule)** · **50. [Pliki w folderach, hologramy, placeholdery](#v151-files)** |
| **51. [Wszystkie komendy, uprawnienia i placeholdery](#all-lists)** | **52. [Rynek donatów, top zabójstw i czasu gry, napisy](#v152)** | **53. [Klany](#clan-system)** |
| **54. [Wszystkie hologramy i ich komendy](#all-holograms)** | **55. [Wszystkie komendy z przykładami](#command-examples)** · **56. [Wszystkie uprawnienia: kto co ma](#all-permissions)** | **57. [Placeholdery i tagi: gdzie je wpisać](#where-placeholders)** |
| **58. [Nowości 1.5.4: sklepy, rangi, tartak, skup, magazyn](#v154)** | **59. [TAB, CMI i LuckPerms: co gdzie wpisać](#tab-cmi-lp)** | **60. [1.5.4: wszystkie komendy, uprawnienia, placeholdery, akcje i wieśniacy](#v154-lists)** |
| **61. [Ścieżka nowicjusza](#newbie-path)** | [Menu i zegar w slocie 9 myszką](#editor-menus) · [Okna zamiast komend](#windows) · [Sklep premium i sklep z blokami ochrony myszką](#editor-shops) · [Zadania, prace, rangi i nagrody myszką](#editor-rewards) | [Kilka takich samych hubów: skopiuj mapę](#editor-copy) · [Szukanie w ustawieniach](#editor-search) · [Zmień rozmiar domu, kopalni lub tartaku](#editor-resize) |
| **62. [Przenoszenie rzeczy między Anarchiami](#item-transfer)** | [Przykład: 4 Anarchie od początku do końca](#item-transfer-example) · [Złoty toporek pluginu: jak go zdobyć](#golden-axe) | |
| **63. [Nowe w 1.6.0: od czego zacząć](#v160)** | [Najpierw zaznacz mapy](#work-maps) · [Edytor, strona 2](#editor-page-2) · [Własny wygląd nowych okien](#window-looks) | **73. [1.6.0: komendy, uprawnienia, placeholdery, hologramy i mieszkańcy](#v160-lists)** |
| **64. [Areny PvP](#pvp-arena)** | [Arena w minutę](#arena-make) · [Wszystkie przyciski areny](#arena-settings) · [Tablica areny i TAB](#arena-board) · [Top, hologramy i posągi](#arena-tops) | **65. [Pojedynki o stawkę](#duels)** · [Trzy pojedynki](#duel-modes) · [Zestawy do pojedynków](#duel-kits) |
| **66. [Tryb walki](#combat-mode)** | [Zamiana DeluxeCombat](#replace-deluxecombat) | **72. [Pełna kopia zapasowa](#full-backup)** |
| **67. [Wydarzenia: zrzut](#airdrop)** · **68. [Wydarzenia: tajny handlarz](#secret-trader)** | **69. [Wydarzenia: zawody](#contests)** · **70. [Wydarzenia: boss](#boss)** · [Harmonogram: taki sam dla zrzutu, handlarza, zawodów i bossa](#event-schedule) | **71. [Kurier](#courier)** |

> [!TIP]
> Każdą funkcję włącza się i wyłącza w `config.yml` (`enabled: true/false`). Od 1.6.1 ustawienia dużych funkcji są we własnych plikach: [co gdzie leży](#settings-files). Zmień wartość, potem `/ibe reload`. Wyłączona funkcja nie rejestruje swoich komend.

---

<a id="getting-started"></a>
## 1. Pierwsze kroki

<a id="installation"></a>
### Instalacja

1. Wrzuć `IBEconomy-<wersja>.jar` do `plugins/`.
2. Zainstaluj **Vault** lub **VaultUnlocked**, jeśli twoje sklepy i prace używają Vault (prawie wszystkie).
3. Uruchom serwer — pojawi się `plugins/IBEconomy/` z `config.yml`, `currencies/` i `lang/`.
4. Ustaw mapy w `world-groups` i język w `language`, potem `/ibe reload`.

> [!NOTE]
> Masz już inny plugin ekonomii (CMI, EssentialsX, EasyEco)? Najpierw przeczytaj [Kto trzyma pieniądze](#economy-provider).

<a id="settings-files"></a>
### Gdzie są ustawienia

Od 1.6.1 `config.yml` jest mniej więcej trzy razy krótszy. Zawiera ustawienia ogólne, małe funkcje i przełączniki. Każda duża funkcja ma swój plik w folderze:

| Folder | Co tam jest |
|---|---|
| `economy/` | bank, kredyty, lokaty, skarbiec i podatki, pieniądze między mapami, płatne komendy, zarobki |
| `shops/` | `/sell`, giełda, aukcja, rynek donacji, zlecenia, tabliczki, handlarze, ceny i towary |
| `game/` | zawody, zadania, przepustka sezonowa, nagroda dzienna, boostery, kopalnie, kasyno, głosy, zestawy |
| `land/` | bloki ochronne i domy |
| `interface/` | wygląd menu, przyciski `/ibmenu`, przedmioty menu |
| `holograms/` | hologramy, topki, posągi, nagrody za top |
| `cases/` | skrzynie |
| `clans/` | klany |
| `admin/` | panel web, wykrywanie duplikacji, zaplanowany wipe, powitanie, nazwy komend |

Pełna lista, plik po pliku: [opis ustawień](CONFIG.pl.md#config-files). Ta sama lista leży obok pluginu w `FILES.txt`.

**Przykład: zmiana odsetek banku**

1. Otwórz `plugins/IBEconomy/config.yml` i znajdź `bank:`. Nad nim po strzałce jest ścieżka: `→ economy/bank.yml`.
2. `enabled: true` lub `false` w tym miejscu włącza albo wyłącza bank.
3. Cała reszta jest w `plugins/IBEconomy/economy/bank.yml`. Zmień liczbę i zapisz plik.
4. Wpisz `/ibe reload`.

**Bez plików:** `/ibe editor` zmienia te same ustawienia myszką, a `/ibe search bank` znajduje ustawienie i podaje jego plik.

- **Aktualizujesz ze starszej wersji?** Nic nie rób: przy pierwszym starcie plugin sam rozłoży Twoje ustawienia do plików. Wszystkie wartości zostają. Stary plik w całości zostaje w `backups/config/`.
- **Przyzwyczajenie do pisania wszystkiego w `config.yml`?** Nadal działa: ustawienie wpisane tam ma pierwszeństwo i przenosi się do swojego pliku przy następnej zmianie lub starcie.
- **Powrót do 1.6.0?** Zatrzymaj serwer, weź najnowszy `config-v53-<data>.yml` z `backups/config/` i połóż w miejsce `config.yml`. Wersja 1.6.0 nie czyta nowych plików.

<a id="moving-in"></a>
### Przeprowadzka z innego pluginu

1. Zainstaluj IB Economy obok starego pluginu i uruchom serwer.
2. Wykonaj jedną komendę importu:

| Komenda | Skąd bierze salda |
|---|---|
| `/ibe import cmi` · `xconomy` · `tne` | CMI, XConomy, TheNewEconomy — prosto z ich bazy SQLite |
| `/ibe import easyeco` | EasyEco razem z jego mapami |
| `/ibe import essentials` | `userdata` EssentialsX |
| `/ibe import playerpoints rubies` | PlayerPoints do waluty rubies |
| `/ibe import vault <plugin>` | dowolna ekonomia w Vault (także gdy stary plugin trzyma pieniądze w MySQL) |

3. Sprawdź podgląd i potwierdź `/ibe confirm` w ciągu 30 sekund. Można podać walutę i mapę: `/ibe import cmi dollars survival`.
4. Usuń stary plugin (lub wyłącz jego ekonomię) i zrestartuj serwer.

<a id="economy-provider"></a>
### Kto trzyma pieniądze

Jedno ustawienie, `economy-provider`, decyduje, kto trzyma **główną** walutę:

| Wartość | Co się dzieje |
|---|---|
| `ibeconomy` | Pieniądze trzyma IB Economy, rejestruje się w Vault i przejmuje `/balance`, `/pay`, `/baltop`. **Zalecane.** |
| `CMI`, `Essentials`, `XConomy`... | Główną walutę trzyma ten plugin. IB Economy pracuje z nią przez Vault, nie rejestruje własnych `/balance` i `/pay`, a mimo to daje dodatkowe waluty, bank, banknoty, nagrody i placeholdery. |
| `auto` | Inny plugin ekonomii, jeśli jest; w przeciwnym razie IB Economy. |

<a id="network"></a>
### Sieć serwerów (BungeeCord, Velocity)

Jeden serwer niczego tu nie potrzebuje. Jeśli mapy są na różnych serwerach (hub na jednym, Anarchia na drugim), pieniądze, aukcja, `/ibmail`, zamówienia, kontrakty, aukcja na żywo, ceny giełdy, prezenty i nagrody mogą być wspólne przez jedną bazę MySQL. Z hubu gracze oglądają aukcję i kontrakty każdej mapy, kupują i licytują; przedmiot czeka na swojej mapie.

**[Szczegółowy poradnik sieci, krok po kroku](NETWORK.pl.md)**: skąd wziąć MySQL, co wpisać na każdym serwerze (gotowe przykłady dla hubu, Anarchii i Survivalu), jak przenieść stare dane, jak sprawdzić i co znaczą błędy.

Sprawdzenie w grze: `/ibe network` pokazuje wszystkie serwery, `/ibe doctor` znajduje błędy. → [CONFIG](CONFIG.pl.md#basics)

---

<a id="currencies-and-maps"></a>
## 2. Waluty i mapy

<a id="currencies"></a>
### Waluty

Każdy plik w `currencies/` to jedna waluta; nazwa pliku to jej id (`dollars`, `rubies`). Skopiuj plik, aby dodać walutę — dotacyjną, żetony, klejnoty.

<details>
<summary><b>Przykład: currencies/rubies.yml</b></summary>

```yaml
name: "Ruby"
name-plural: "Rubies"
symbol: "R"
format: "{amount} {symbol}"
decimals: 0
per-world-group: false     # jedno saldo na cały serwer
starting-balance: 0
max-balance: -1            # -1 = bez limitu
pay: {enabled: true, tax-percent: 0, minimum: 1, cooldown-seconds: 5}
protected-from-wipes: true # wipe wymaga --force
command: {name: rubies, aliases: [ruby]}
```
</details>

- Dokładnie jedna waluta ma `primary: true` — używają jej Vault, sklepy i prace.
- `per-world-group: true` — własne saldo na każdej mapie; `false` — jedno na cały serwer.
- Admini: `/rubies give|take|set <gracz> <kwota>` — każda waluta może mieć własną komendę. → [Wszystkie ustawienia waluty](CONFIG.pl.md#currency-files)

<a id="maps"></a>
### Mapy

Światy łączy się w mapy. Każda mapa ma własne saldo i własną nazwę:

```yaml
world-groups:
  survival_group: [survival, survival_nether, survival_the_end]
  anarchy_group: [anarchy, anarchy_nether, anarchy_the_end]
group-names:
  survival_group: "Survival"
  anarchy_group:          # nazwa w każdym języku
    en: "Anarchy"
    pl: "Anarchia"
```

- Gracze widzą `group-names` na czacie, w menu, na banknotach i w placeholderach. Zmieniaj kiedy chcesz.
- Światy spoza listy należą do mapy `default`.
- **Nie zmieniaj id grupy** (`survival_group`), gdy są na niej już pieniądze — pieniądze są zapisane pod tym id.

> [!IMPORTANT]
> **Pieniądze zostają na swojej mapie.** `/pay`, prośby o zapłatę, bank i wspólne konta działają na tej samej mapie, a banknot da się zrealizować tylko tam, gdzie go wystawiono. Zarobionego na anarchii nie wydasz na survivalu.

<a id="several-anarchies"></a>
### Kilka Anarchii: osobne pieniądze na każdej albo wspólne

Duże serwery otwierają Anarchię 1, 2 i 3, żeby rozdzielić graczy. Zasada jest prosta: **jedna linia w `world-groups` to jedna mapa z własnymi pieniędzmi.** Po lewej nazwa mapy, w nawiasach jej światy.

**Osobne pieniądze na każdej Anarchii: każda w osobnej linii**

```yaml
world-groups:
  anarchy1: [anarchy1, anarchy1_nether, anarchy1_the_end]
  anarchy2: [anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

**Wspólne pieniądze na wszystkich Anarchiach: wszystkie światy w jednej linii**

```yaml
world-groups:
  anarchy: [anarchy1, anarchy1_nether, anarchy1_the_end, anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

| | Osobne linie | Jedna linia |
|---|---|---|
| Pieniądze gracza | osobne na każdej | wspólne |
| Bank, magazyn i dom klanu | osobne na każdej | wspólne |
| Baza klanu | po jednej na każdej | jedna na wszystkie |
| Rajdy, wojny i punkty w `clans/clans.yml` | `anarchy1`, `anarchy2` są rozpoznawane po słowie `anarchy` | wystarczy `anarchy` |

Jeśli mapy nazywają się `anarchy`, `anarchy2`, `anarchy3` (pierwsza bez numeru), wpisz je sam do `clans/clans.yml`, bo dokładna nazwa ma pierwszeństwo:

```yaml
base:
  raid-maps: [anarchy, anarchy2, anarchy3]
wars:
  maps: [anarchy, anarchy2, anarchy3]
points:
  maps: [anarchy, anarchy2, anarchy3]
```

Potem `/ibe reload`. Zdecyduj, zanim przyjdą gracze: pieniądze zebrane na osobnych mapach nie zsumują się po połączeniu, a przemianowana mapa zaczyna z pustymi kontami. Klany nie mają osobnego ustawienia: idą za `world-groups`. Waluty z `per-world-group: false` (rubiny) i tak są wspólne dla całego serwera.

**Rzeczy z jednej Anarchii na drugą (1.5.8).** Gracze przenoszą je za rubiny u wieśniaka: [Przenoszenie rzeczy](#item-transfer) · [Przykład: 4 Anarchie od początku do końca](#item-transfer-example).

<a id="map-limits"></a>
### Hub i zamknięte mapy: co gdzie działa

O tym, co działa na mapie, decydują ustawienia dwóch rodzajów. W obu mapę można wpisać jako grupę (`survival_group`), krótko (`survival`) lub nazwą świata.

**1. `no-income-maps` — jedno ustawienie dla całego pluginu** (na początku `config.yml`, domyślnie `[hub]`). Na tych mapach pieniędzy mapy (dolarów) nie da się zarobić w żaden sposób: `/sell` i sell all, tabliczki sprzedaży, handlarze bez własnej mapy, moby i ruda, wymiana na dolary, kredyty, realizacja czeków, kody promo na dolary, bank i lokaty terminowe. Rubiny i inne wspólne waluty nie są ograniczane.

**2. `disabled-maps` — w sekcji każdej funkcji.** Decyduje, czy sama funkcja otwiera się na mapie:

| Funkcja | Ustawienie | Domyślnie | Na mapie z listy |
|---|---|---|---|
| Aukcja | `auction.disabled-maps` | `[hub]` | aukcja się nie otwiera, gracz dostaje na czacie przyciski map; poczta się otwiera, przedmioty odbiera się na ich mapie |
| Zadania | `quests.disabled-maps` | `[hub]` | zadania się nie liczą; `/quests` pokazuje przyciski map |
| Przepustka sezonowa | `pass.disabled-maps` | `[hub]` | brak własnej przepustki; przyciski map (w `mode: server` gracz wybiera, dokąd idą pieniądze) |
| Kasyno | `casino.disabled-maps` | `[hub]` | nie można grać o pieniądze tej mapy |
| Skrzynki | `cases.disabled-maps` | `[hub]` | skrzynki nie działają dla tej mapy; skrzynka postawiona z mapą (`/ibcase create <id> <skrzynka> <mapa>`) płaci na tę mapę |
| Sklep donacji | `donation-shop.disabled-maps` | `[hub]` | nie ma własnego sklepu: gracz najpierw wybiera mapę, na którą trafi zakup |
| Nagroda za czas gry | `playtime-rewards.disabled-maps` | `[hub]` | czas gry się nie liczy |
| Nagrody za głowę | `bounty.disabled-maps` | `[hub]` | nie można wyznaczać nagród za głowę |
| Codzienna nagroda | `daily.disabled-maps` | `[]` | działa: w hubie gracz wybiera mapę przyciskami na czacie; mapy z listy nigdy nie pojawiają się w przyciskach |
| /sell | `sell.disabled-maps` | `[]` | w hubie sprzedaż i tak zamyka `no-income-maps` |
| Moby i ruda | `earnings.disabled-maps` | `[survival]` | inne znaczenie: moby i ruda nigdy nie płacą na tej mapie (zwykła mapa bez tego dochodu) |
| Podatek dochodowy | `income-tax.disabled-maps` | `[]` | brak podatku dochodowego |

**Dlaczego dwa ustawienia.** `no-income-maps` to zabezpieczenie: cokolwiek się stanie, w hubie nie pojawią się dolary. `disabled-maps` jest dla wygody i ustawia się je dla każdej funkcji osobno, bo mapy są różne: na Survivalu moby mogą nic nie dawać, a aukcja działać; sklep donacji może być otwarty w hubie, a kasyno nie.

**Jeśli twój hub lub lobby nazywa się inaczej** (np. `lobby`):

1. `no-income-maps: [lobby]` — tam nie zarabia się pieniędzy.
2. W każdej funkcji, która ma być tam zamknięta, zamień `hub` w `disabled-maps` na `lobby`: `auction`, `quests`, `pass`, `casino`, `cases`, `donation-shop`, `playtime-rewards`, `bounty`.
3. `/ibe reload`.

> [!IMPORTANT]
> Jeśli zrobisz tylko krok 1, aukcja, zadania, przepustka i kasyno i tak otworzą się w lobby. Nikt nie dostanie tam pieniędzy, ale gracze zobaczą menu i zadania, które się tam nie liczą.

<a id="exchange"></a>
### Wymiana walut

`/exchange rubies dollars 5` po twoich kursach, tylko w dozwolonych kierunkach:

```yaml
exchange:
  fee-percent: 0
  rates:
    rubies-dollars: 100   # 1 rubin = 100 dolarów, tylko w tę stronę
```

Nie pozwalaj na wymianę w obie strony między walutą „na mapę" a walutą całego serwera — inaczej pieniądze przejdą przez nią między mapami.

<p align="center"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="420"></a><br><sub>/exchange — kursy wymiany</sub></p>

<a id="map-transfer"></a>
### Pieniądze między mapami

Gracze przenoszą **własne** pieniądze na inną mapę dozwolonymi trasami. Opłata trafia do skarbca.

| Komenda | Co robi |
|---|---|
| `/mapmoney` | pokazuje trasy |
| `/mapmoney survival 5000` | z bieżącej mapy na Survival |
| `/mapmoney anarchy virus 5000` | z dowolnej mapy |

```yaml
# plugins/IBEconomy/economy/map-transfer.yml
map-transfer:
  no-return: true     # po Anarchia → Survival już nigdy Survival → Anarchia
  once: false         # true = każda trasa tylko raz
  min: 100
  daily-limit: 0
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" = dowolna mapa
```

Nie ma trasy — nie ma przelewu. → [Ustawienia](CONFIG.pl.md#seasons-maps-realty)

<a id="seasons"></a>
### Sezony i galeria sław

Wipe mapy to jedna komenda: `/ibe reset dollars anarchy 0` (lub `all` dla wszystkich map). Przed wipem plugin:

- robi kopię **wszystkich** sald w `backups/` (`/ibe restore <plik>` je przywraca);
- zapisuje top mapy jako sezon — sezon 1, 2, 3...

Stare topy: `/halloffame anarchy`, `/halloffame anarchy 2`, `/baltop anarchy season 1`. Na tablicy: `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%`.

---

<a id="paying-and-trading"></a>
## 3. Płatności i handel

<a id="pay"></a>
### /pay, prośby i menu z głowami

- `/pay <gracz> <kwota> [waluta]`; `/pay * <kwota>` — wszystkim online.
- Kwoty od `pay.confirm-above` (10 000) wymagają kliknięcia w menu potwierdzenia.
- `/pay` **bez argumentów** otwiera głowy graczy online → przyciski kwot lub „Inna kwota" → potwierdzenie. Przycisk zmienia walutę.
- `/payrequest <gracz> <kwota>` — poproś o pieniądze z przyciskami **Zapłać / Odmów**. `/paytoggle` — zablokuj przychodzące przelewy.
- Przy wejściu gracz widzi, ile pieniędzy przyszło pod jego nieobecność.
- Dzienny limit `/pay` na walutę: `pay-limit` (domyślnie włączony).

<p align="center">
<a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="380"></a>
<a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="380"></a><br>
<sub>Potwierdzenie dużego przelewu · /history</sub>
</p>

<a id="trade"></a>
### Bezpieczny /trade

1. `/trade <gracz>` wysyła prośbę z przyciskami **[Akceptuj] / [Odrzuć]** (60 sekund).
2. We wspólnym oknie każdy ma swoją połowę: kliknięcie przedmiotu w ekwipunku kładzie go, kliknięcie w swojej połowie zabiera. Pieniądze — przyciski `+kwota` lub własna kwota.
3. Czerwona/zielona wełna to twoje potwierdzenie; każda zmiana resetuje oba.
4. Wymiana następuje tylko, gdy potwierdzą **obaj**. Zamknięcie okna, wyjście lub zatrzymanie serwera zwraca każdemu jego rzeczy.

Pieniądze są ponownie sprawdzane w chwili wymiany; działają te same zabezpieczenia co w `/pay`. `trade.max-distance: 32` (`0` — gdziekolwiek na tej samej mapie).

`trade.same-map: true` — obaj gracze muszą być na tej samej mapie. Gdy jeden przejdzie na inną mapę, wymiana jest anulowana, a przedmioty wracają na swojej mapie.

<p align="center"><a href="images/gallery/1.1.2-trade.png"><img src="images/gallery/1.1.2-trade.png" width="620"></a><br><sub>Prośba z przyciskami, obie połowy okna, obaj potwierdzają</sub></p>

<a id="signs"></a>
### Tabliczki-sklepy

Pisze się je jak w EssentialsX:

```text
[Buy]      [Sell]     [Trade]        [SellAll]   <- linia 1
1          16         4                          <- ilość
diamond    wheat      hand                       <- id przedmiotu lub hand = przedmiot w ręce
100        5          B 100 : S 60               <- cena
```

| Tabliczka | Kto tworzy | Co robi |
|---|---|---|
| `[Buy]` / `[Sell]` | admini (`ibeconomy.sign.create.buy` / `.sell`) | kupno od serwera / sprzedaż serwerowi, bez skrzyni |
| `[Trade]` | gracze | sklep na skrzyni lub beczce: PPM kupuje, LPM sprzedaje; właściciel dostaje lub płaci pieniądze |
| `[SellAll]` | admini (`ibeconomy.sign.create.sellall`) | sprzedaje cały ekwipunek po cenach z `shops/prices.yml`; linia 2 pusta = wszystko, albo jeden przedmiot. Działa nawet z wyłączonym `/sell` |

- Po cenie można podać walutę: `100 rubies`.
- Właściciel widzi zapas po kliknięciu i zdejmuje tabliczkę **Shift + LPM**.
- Tabliczki są zawoskowane; inni nie otworzą, nie zniszczą, nie wysadzą skrzyni ani nie opróżnią jej lejem.

<p align="center"><a href="images/gallery/1.1.2-signs.png"><img src="images/gallery/1.1.2-signs.png" width="620"></a><br><sub>Tabliczka serwera [Buy] · sklep gracza [Trade] na skrzyni</sub></p>

<a id="shared-accounts"></a>
### Wspólne konta i banki klanów

- `/account create <nazwa>`, `add <gracz>`, `deposit`, `withdraw` — konto klanu, miasta lub drużyny z właścicielem i członkami (do `shared-accounts.max-per-player` na właściciela).
- `/clanbank` — bank klanu lub miasta dla **dowolnego** pluginu klanów przez PlaceholderAPI. SimpleClans: `%simpleclans_clan_tag%` / `%simpleclans_is_leader%`; Towny: `%townyadvanced_town%` / `%townyadvanced_is_mayor%`. Wypłacają tylko liderzy; opcjonalny regularny podatek klanu.

<p align="center"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="420"></a><br><sub>/account — wspólne konta</sub></p>

---

<a id="bank-and-money-tools"></a>
## 4. Bank i narzędzia finansowe

<a id="windows"></a>
### Okna zamiast komend (1.5.7)

Kiedyś część komend odpowiadała na czacie: „teraz wpisz taką komendę”. Teraz komenda bez słów otwiera okno i wszystko wybiera się kliknięciem. Same komendy zostały: kto woli pisać, pisze jak dawniej.

| Komenda | W oknie | To samo na czacie |
|---|---|---|
| `/termdeposit` | okresy i swoje lokaty, kwota, odbiór wcześniej | `/termdeposit open week 5000` · `/termdeposit list` |
| `/exchange` | wybór walut i kwoty, widać, ile dostaniesz | `/exchange rubies dollars 5` |
| `/loan` | wziąć kredyt, oddać go | `/loan take 1000` · `/loan repay all` |
| `/lend` | pożyczyć graczowi, przyjąć, oddać | `/lend Steve 1000 10 7` · `/lend repay` |
| `/lottery` | nagroda, kup 1, 5 lub 10 losów | `/lottery buy 5` · `/lottery info` |
| `/insurance` | cena za każdą liczbę dni | `/insurance buy 7` |
| `/account` | konta, uczestnicy, wpłata, wypłata | `/account create fam` · `/account deposit fam 100` |
| `/goal` | dorzucić się; admin tu tworzy, zeruje i usuwa cele | `/goal give goal1 500` · `/goal create arena 50000 Arena` |
| `/bounty` | przycisk „Wyznacz nagrodę”: głowa → kwota | `/bounty set Steve 500` |
| `/referral` | zaznacz, kto cię zaprosił, zobacz nagrody | `/referral Steve` |
| `/mapmoney` | skąd, dokąd i ile dotrze | `/mapmoney virus old 500` |
| `/halloffame` · `/toprewards` | poprzednie sezony; nagrody i ile zostało | `/halloffame survival 2` |
| `/coins` · `/withdraw` | zamień pieniądze na monety lub banknot i z powrotem | `/coins withdraw 500` · `/withdraw 500` |
| `/payrequest` · `/trade` | gracza wybiera się kliknięciem głowy | `/payrequest Steve 100` · `/trade Steve` |
| `/privat` | swoje działki: do domu, znajomi, kup blok | `/privat add Steve` · `/privat help` |
| `/topkills` · `/toponline` | top z okresami i mapami | `/topkills week server` |
| `/treasury` · `/eco` | dla adminów: wypłata ze skarbca, gracze i ich salda | `/treasury give Steve 500` · `/eco give Steve 500` |
| `/promo` | zapyta o kod na czacie | `/promo NEWYEAR` |

<p align="center"><a href="images/gallery/1.5.7-windows.png"><img src="images/gallery/1.5.7-windows.png" alt="Okna: cele serwera, zapraszanie znajomych, pieniądze między mapami, skarbiec, moje działki" width="700"></a><br><sub>Okna: cele serwera, zapraszanie znajomych, pieniądze między mapami, skarbiec, moje działki</sub></p>

**Jak wybrać kwotę.** Są gotowe: najmniejsza, ćwierć, połowa i wszystko. Inna: „Własna kwota”, wpisz liczbę na czacie. `-` anuluje. Gracza nie ma w grze ani na liście: „Wpisz nick”.

- **Mapę** nadal wybiera się przyciskami na czacie, jak w `/daily` i `/exchange` z huba: tam tak jest szybciej.
- **Przyciski do twoich menu.** `/ibe editor` → „Menu” → przycisk → „Dowolny klik”: nowe to `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade` i `privats` (moje działki).
- **Znajomych na działce** też dodaje się kliknięciem: `/privat` → prawy klik na działce albo „Członkowie” w menu działki.
- **Nie chcesz okien?** `menu.windows: false` w `interface/menu.yml` i `/ibe reload`: odpowiedzi wrócą na czat.

<a id="bank-or-deposit"></a>
### Bank czy lokata?

| | Bank `/bank` | Lokata terminowa `/termdeposit` |
|---|---|---|
| Po co | przechować: nie giną po śmierci | zarobić więcej |
| Odebrać | w każdej chwili | na koniec; wcześniej można, ale bez premii |
| Odsetki | małe, co godzinę, gdy gracz jest w grze i nie jest AFK | duże, raz na koniec: +3% za tydzień, +15% za miesiąc |
| Ile się mieści | według poziomu: 10 000 · 50 000 · 250 000 | tydzień: do 100 000, miesiąc: do 500 000; trzy lokaty naraz |

Okno banku pokazuje odsetki i następną wypłatę. **Pełny bank nic nie daje**: nie ma miejsca na odsetki, więc ulepsz go albo coś wypłać. Zegar po prawej na dole prowadzi do lokat.

<a id="bank"></a>
### Bank z odsetkami

`/bank` — oszczędności oddzielnie od portfela. Sklepy i `/pay` ich nie wydadzą.

- Odsetki co `interest-interval-minutes`: oszczędności × `interest-percent`, ale nie więcej niż `max-interest`.
- Gracze AFK nic nie dostają, więc farmy AFK nie działają. Przy ustawieniach domyślnych poziom 3 daje najwyżej 400 na godzinę.
- `/bank upgrade` kupuje kolejny poziom (większa pojemność i odsetki).

```yaml
# plugins/IBEconomy/economy/bank.yml
bank:
  levels:
    1: {capacity: 10000, interest-percent: 0.2, max-interest: 20, upgrade-cost: 0}
    2: {capacity: 50000, interest-percent: 0.3, max-interest: 150, upgrade-cost: 5000}
    3: {capacity: 250000, interest-percent: 0.4, max-interest: 400, upgrade-cost: 25000}
```

<p align="center"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="420"></a><br><sub>/bank — menu banku</sub></p>

<a id="banknotes"></a>
### Banknoty i monety

| | Banknot `/withdraw` | Monety `/coins` |
|---|---|---|
| Co to jest | papierowy przedmiot ze stałą kwotą | pieniądze jako stakowalne złote przedmioty |
| Realizacja | PPM | `/coins deposit [hand\|all]` lub PPM |
| Ochrona przed dupem | każdy banknot działa raz | serwer liczy wydane monety i nie przyjmie więcej |
| Domyślnie | włączone | wyłączone |

- **Banknot imienny:** `/withdraw <kwota> [waluta] <gracz>` — zrealizować może tylko ten gracz.
- Oba realizuje się tylko na mapie, na której powstały.

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Lokata: ile wróci i kiedy · banknot imienny</sub></p>

<a id="loans"></a>
### Pożyczki i lokaty

**Pożyczka od serwera** — `/loan take <kwota>`, `/loan repay [kwota|all]`. Dług = kwota + `interest-percent`. Po terminie: jednorazowa kara, `/pay` i banknoty zablokowane, dług sam schodzi z portfela. Wyższy poziom banku — większa pożyczka; `from-treasury: true` pożycza pieniądze ze skarbca.

**Lokaty terminowe** — `/termdeposit open week 5000`: pieniądze są zamrożone na kilka dni i wracają z odsetkami. `close <id>` przed terminem — bez odsetek.

**Pożyczki między graczami** — `/lend Steve 1000 10 7` proponuje Steve'owi 1000 na 10% na 7 dni (odda 1100).

1. Steve odpowiada przyciskami **[Akceptuj] / [Odmów]** lub `/lend accept|deny` w ciągu 2 minut.
2. `/lend` pokazuje długi w obie strony z przyciskiem **[Spłać]**; `/lend repay <numer> [kwota]` spłaca w częściach.
3. Po terminie dług schodzi sam; do tego czasu pożyczkobiorca nie może przesyłać pieniędzy.

<a id="insurance"></a>
### Ubezpieczenie

`/insurance buy 7` — z ubezpieczeniem śmierć nie kosztuje pieniędzy (zob. [Strata przy śmierci](#death-loss)) lub kosztuje mniej z `cover-percent`. Składka idzie do skarbca.

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance · /lend między graczami</sub></p>

→ [Ustawienia: pożyczki, lokaty, ubezpieczenie](CONFIG.pl.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Zarabianie

**Brak dolarów w hubie.** `no-income-maps: [hub]` w `config.yml` — na tych mapach nie zarobisz pieniędzy mapy: `/sell` i sell all, tabliczki sprzedaży, handlarze bez własnej mapy, moby i ruda, wymiana na dolary, kredyty, realizacja czeków, kody promo na dolary, bank i lokaty terminowe. Rubiny (waluta wspólna) nie są ograniczone. `[]` — bez limitu. W hubie `/exchange` pokazuje na czacie przyciski map (`exchange.credit-maps`). → [Hub i zamknięte mapy](#map-limits)

<a id="playtime-reward"></a>
### Nagroda za czas gry

Co `interval-minutes` **aktywnej** gry gracz dostaje pieniądze. Bezczynność dłuższa niż `afk-minutes` się nie liczy.

```yaml
# plugins/IBEconomy/game/playtime-rewards.yml
playtime-rewards:
  interval-minutes: 30
  disabled-maps: [hub]
  mode: best                 # best = tylko największa nagroda; all = wszystkie pasujące
  rewards:
    default: {permission: "", amount: 50}
    vip: {permission: "ibeconomy.reward.vip", amount: 100, maps: [survival]}
```

Każda nagroda: uprawnienie (puste — wszyscy), waluta, kwota, komendy konsoli (`%player%`) i mapy.

<a id="daily-reward"></a>
### Nagroda dzienna

`/daily` — nagroda z bonusem za serię (+50 za każdy dzień z rzędu, do 7 dni) i mnożnikami za uprawnienia (`ibeconomy.daily.vip: 1.5`).

- Przy walucie „na mapę" nagroda trafia na mapę, na której stoi gracz.
- **W hubie** nie ma czego wydawać, więc `/daily` pokazuje przycisk każdej mapy i gracz wybiera. `/daily <mapa>` — od razu tam.
- `reward-maps` ogranicza mapy; `choose-map: false` — „tu niedostępne" zamiast przycisków.

**Bonusy za serię (1.4.5).** `daily.milestones` — dodatkowe nagrody w N-tym dniu serii, ponad zwykłą: domyślnie 7 dni — 1000, 14 dni — 3000, 30 dni — 50 rubinów i ogłoszenie. Każdy dzień: `amount`, `currency` (puste — waluta /daily), `commands` (`%player%`, `%streak%`), `broadcast: true`. Przerwa dłuższa niż `reset-after-hours` — seria od 1, bonusy można zdobyć znowu. Placeholder `%ibeco_daily_next_milestone%` — dzień następnego bonusu.
```yaml
# plugins/IBEconomy/game/daily.yml
daily:
  milestones:
    7: {amount: 1000}
    30: {amount: 50, currency: rubies, commands: ["lp user %player% permission settemp kits.streak true 7d"], broadcast: true}
```

<p align="center">
<a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="380"></a>
<a href="images/gallery/1.1-lottery-daily.png"><img src="images/gallery/1.1-lottery-daily.png" width="380"></a><br>
<sub>W hubie /daily pyta o mapę · loteria, nagroda dzienna i /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Pieniądze za moby i rudę

Domyślnie włączone. Pieniądze za każdego moba i każdą rudę, wypłata raz na minutę jedną linią historii; actionbar pokazuje `+kwota`.

- **Nigdy nie płaci:** tryb kreatywny, moby ze spawnerów/jaj/rozmnażania, golemy, podzielone slime'y, ruda postawiona przez gracza, jedwabny dotyk.
- `chunk-kill-limit: 30` na 10 minut — farmy mobów i AFK-grind przestają płacić.
- `hourly-cap: 2000`, `ores-only-in-mines`, mapy, na których płaci, bonus VIP (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Odnawiające się kopalnie

Prostopadłościan, który sam wypełnia się rudą, np. w hubie anarchii. Tylko dla adminów (`ibeconomy.mine.admin`).

**Prościej myszką (1.5.6):** `/ibe editor`, także w chronionym hubie. [Krok po kroku](#editor-mines)

**1. Zaznacz obszar** — dowolnym sposobem:

| Sposób | Jak |
|---|---|
| `/ibmine wand` | [złoty toporek](#golden-axe) pluginu: LPM — róg 1, PPM — róg 2 |
| WorldEdit `//wand` | jego zaznaczenie przejmie się samo |
| `/ibmine pos1` / `pos2` | blok, na który patrzysz |

**2. Utwórz kopalnię** (pierwsze słowo po `create` to jej nazwa):

```text
/ibmine create hub                      # standardowa mieszanka z mines.default-blocks
/ibmine create iron iron_ore            # tylko żelazo
/ibmine create ores iron_ore gold_ore   # pół na pół
/ibmine create mix stone:70 iron_ore:30 # własne proporcje
/ibmine create rubies modid:ruby_ore    # rudy z modów też działają
/ibmine create hub copy                 # tryb kopii — kopalnia zbudowana ręcznie
```

**3. Ustaw odnawianie:**

```text
/ibmine interval hub 15        # co 15 minut (0 = bez timera)
/ibmine percent hub 70         # lub gdy wykopano 70%
/ibmine set hub diamond_ore 10 / unset hub coal_ore
/ibmine reset hub | info hub | list | delete hub
```

> [!TIP]
> **Tryb kopii** — zbuduj kopalnię ręcznie (dowolne bloki, także z modów), zaznacz ją i wpisz `/ibmine create hub copy`. Każde odnowienie przywraca ten sam obraz. Zmieniłeś wygląd? Przebuduj i `/ibmine copy hub`. Powietrze w kopalni-kopii zostaje powietrzem i nie liczy się jako blok.

- Kopalnia napełnia się od razu po utworzeniu; gracze w środku są podnoszeni na górę przed każdym odnowieniem.
- **Autozbieranie:** urobek trafia prosto do ekwipunku tego, kto zniszczył blok — nikt obok go nie zabierze; co się nie zmieści, leży na ziemi tylko dla niego.
- Placeholdery: `%ibeco_mine_hub_reset%`, `%ibeco_mine_hub_left%`.
- Postaw obok kopalni [tabliczkę](#signs) `[SellAll]` — jedno kliknięcie sprzedaje rudę.

<p align="center">
<a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="380"></a>
<a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="380"></a><br>
<sub>Kopalnia mieszana · kopalnia z jednego bloku</sub>
</p>

→ [Ustawienia: zarobki i kopalnie](CONFIG.pl.md#earnings-and-mines)

<a id="sell"></a>
### /sell i /worth

`/sell hand|all|<przedmiot>`, `/worth [przedmiot]` — sprzedaż przedmiotów serwerowi. Domyślnie włączone.

- Ceny w `shops/prices.yml`: ogólne oraz własne dla każdej mapy (`0` — na tej mapie nieskupowane).
- **1.4.8: ceny wszystkich przedmiotów Minecrafta.** `shops/prices.yml` ma około 1200 przedmiotów: deski, bloki, jedzenie, narzędzia, meble. Ceny liczone od surowców (kłoda 0.5, żelazo 4, złoto 5, diament 50): wytworzony przedmiot jest wart 90% składników, więc nie da się wytworzyć i sprzedać drożej. To, co łatwo farmić (kamień, bambus, nici, kości, perły), kosztuje grosze. Bloki poleceń, jaja spawnu, mikstury, zaklęte książki i shulkery nie są skupowane. Przy aktualizacji stary `shops/prices.yml` jest sam zastępowany tą listą (raz); stary plik zostaje jako `prices.yml.before-1.4.8`.
- **Zużyte przedmioty** (1.4.8, `sell.damaged-items`): `scaled` — cena × pozostała wytrzymałość, `full` — jak nowy, `none` — nieskupowane. Shulker lub worek z przedmiotami w środku nie jest skupowany.
- Przedmioty z nazwą lub zaklęte nie są skupowane; `daily-limit` ogranicza pieniądze na dzień.
- **Zmienne ceny** (domyślnie wyłączone): co `step` sprzedanych przedmiotów cena spada o `drop-percent`, nigdy poniżej `min-percent`; ceny wracają co godzinę.
- **Każda mapa ma własną zmienną cenę** (1.4.0, `floating.per-map: true`): pszenica sprzedana na Anarchii tanieje tylko na Anarchii. [Wydarzenie ekonomiczne](#economy-events) może podnieść ceny `/sell` (`sell-multiplier`).

<a id="referrals"></a>
### Polecenia i kody promocyjne

- **Polecenia:** nowy gracz wpisuje `/referral <zapraszający>` w pierwszej godzinie. Po 2 godzinach gry obaj dostają nagrodę i uruchamiają się twoje komendy. Konta z jednego IP nie mogą się wzajemnie zapraszać.
- **Kody promocyjne** (domyślnie włączone, bez kodów, dopóki ich nie dodasz): `/promo START2027` — kwota, liczba użyć, na gracza, ważność, uprawnienie, komendy. → [Ustawienia](CONFIG.pl.md#more-features)

<a id="top-rewards"></a>
### Nagrody za top tygodnia i miesiąca

> [!TIP]
> **Prościej myszką (1.5.7):** `/ibe editor` → „Zadania, prace, nagrody” → Nagrody za topy. [Krok po kroku](#editor-rewards).

Co 7 dni trzech graczy, którzy najwięcej **zarobili** na mapie, dostaje 5000 / 3000 / 1000; co 30 dni — 15000 / 9000 / 3000. Osobno na każdej mapie.

- **Zarobek** = sprzedaż, moby i ruda, nagroda dzienna, nagrody, loteria, nagrody za głowę, odsetki, polecenia. Przelewy od graczy się nie liczą — miejsca nie da się kupić. `by: balance` ustala kolejność według pieniędzy na koniec okresu.
- Nagrody idą **ze skarbca** — jeśli brakuje, nagroda maleje. Doładuj: `/treasury add 20000 dollars anarchy`.
- Więcej miejsc: `rewards: [10000, 5000, 3000, 1000, 500]`; nagroda dnia: `day: {days: 1, rewards: [500]}`; komendy za miejsca dają rangi lub przedmioty.
- `/toprewards` — okresy, nagrody i pozostały czas; `/toprewards payout week` — wypłać teraz (admin). Placeholder `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Przykład: top-rewards</b></summary>

```yaml
# plugins/IBEconomy/holograms/top-rewards.yml
top-rewards:
  by: earned              # earned | balance
  from-treasury: true
  skip-maps: [hub]
  periods:
    week:  {days: 7,  rewards: [5000, 3000, 1000]}
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:            # lista na każde miejsce: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Działki z bloku

> Wymaga **WorldGuard 7**. Komendy: `/privat`, `/phome`.

Gracz stawia blok działki — wokół powstaje region WorldGuard z graczem jako właścicielem (priorytet 10). Każda mapa w `private-blocks.maps` ma własne ustawienia i światy; gdzie indziej blok jest zwykłym blokiem.

<p align="center"><a href="images/gallery/1.5.2-privates.png"><img src="images/gallery/1.5.2-privates.png" width="640"></a><br><sub>Działki wszystkich rodzajów: właściciel, rozmiar, wytrzymałość w serduszkach, antyrajd, numer</sub></p>

### Anarchia i survival

| | Anarchia | Survival |
|---|---|---|
| Rozmiar | sześcian: 5×5×5 ... 71×71×71 | cała wysokość świata |
| Wybuchy | TNT niszczy bloki w środku (rajdy) | w środku nic się nie niszczy |
| Wytrzymałość | serduszka, każdy wybuch obok zabiera 1 | brak — działki są wieczne |
| Alarm rajdu, tarcza, ukryta działka | włączone | wyłączone |
| Flagi WorldGuard | `pvp: allow` | `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` |

Każdy dodatek (`shield`, `hide`, `effects`, wytrzymałość) włącza się i wyłącza osobno dla mapy.

### Rozmiar i wysokość

Blok jest środkiem. `size` to szerokość i długość: sam blok plus `(size − 1) / 2` bloków w każdą stronę. `height` działa tak samo w górę i w dół:

| Rodzaj | `size` | `height` | W dół + blok + w górę | Region |
|---|---|---|---|---|
| żelazny | 5 | 2 | 2 + 1 + 2 | 5×5×5 |
| złoty | 7 | 3 | 3 + 1 + 3 | 7×7×7 |
| diamentowy | 11 | 5 | 5 + 1 + 5 | 11×11×11 |
| szmaragdowy | 15 | 7 | 7 + 1 + 7 | 15×15×15 |
| netherytowy | 71 | 35 | 35 + 1 + 35 | 71×71×71 |

**Co jest w sprzedaży.** Na nowym serwerze (1.5.7) w `/privat shop` żelazo kosztuje 500, złoto 1500, diament 5000, a szmaragd 15000 w pieniądzach mapy; wytworzone i wydobyte też działają. **Serwer po aktualizacji zostaje przy swoich cenach**: te bloki mają tam cenę 0 i są szare w edytorze, dopóki nie ustawisz ceny — [myszką](#editor-shops). Netheryt (71×71) można tylko kupić za 20 rubinów w `/privat shop`; wytworzony to zwykły blok. Mapy włączasz w `/ibe editor` → Funkcje → Prywaty: Anarchy / Survival. Nazwy światów są w `worlds`.

`height: 0` — od bedrocka do nieba (survival). Możesz dodać własne rodzaje bloków z własnymi rozmiarami i cenami. Nowy rozmiar dotyczy nowych działek.

### Stawianie i gra

- **Kucanie** — stawia zwykły blok. Wewnątrz własnej działki blok jest zawsze zwykły (do budowania). `/privat toggle` — działki wyłączone dla ciebie.
- Działka nie nachodzi na inne działki ani regiony z priorytetem 10+ (daj spawnowi i hubowi 10 lub więcej). W strefach o niższym priorytecie się zmieści.
- **Kliknięcie bloku** — menu działki (na Bedrock — formularze).
- **Komunikat wejścia i wyjścia** dla własnych działek — na czacie lub w actionbarze.

### Wytrzymałość i rajdy (anarchia)

- Wybuch z `damaged-by` w odległości `damage-radius` (4) od bloku zabiera 1. Przy zerze blok znika (bez dropu), a region jest usuwany.
- Sam blok nie niszczy się od wybuchu, tłoków, witherów ani endermanów.
- Trafienie uruchamia **rajd** na 2 minuty: właściciel i członkowie dostają tytuł, dźwięk i wiadomość ze współrzędnymi; do końca rajdu nie można usunąć, naprawić ani włączyć tarczy.
- `/privat repair` i `/privat upgrade` — za pieniądze, do skarbca.

### Tarcza, ukryte działki, efekty

| Komenda | Co daje |
|---|---|
| `/privat shield 6` | tarcza antyrajdowa: przez 6 godzin wybuchy nic nie robią (płatna, przerwa między tarczami) |
| `/privat hide` | ukryta działka: hologram i informacje widzą tylko członkowie (za rubiny) |
| `/privat holo off` · `on` | Usuń lub przywróć napis nad swoim blokiem. `/privat holo` — okno wyboru linii (właściciel, rozmiar, serca...) |
| `/privat effects` | niewidzialność, odporność (rubiny), pośpiech, szybkość, regeneracja, widzenie w ciemności (pieniądze) — na 1 godzinę w działce |
| `/privat add\|remove <gracz>` | członkowie |
| `/phome [n]` · `/privat sethome` | teleport do własnej działki (5 s bez ruchu). Obok bloku działki, także pod ziemią: w tym samym pomieszczeniu (1.5.7). `/privat sethome` — własny punkt |
| `/privat shop` | kup bloki działek, np. w hubie anarchii. Z huba: wybierz mapę, blok czeka tam w `/ibmail` |
| `/privat give <gracz> <rodzaj>` | admin: daj bloki działek |

<p align="center"><a href="images/gallery/1.5.2-privat-menus.png"><img src="images/gallery/1.5.2-privat-menus.png" width="640"></a><br><sub>Sklep prywatów · menu prywatu · linie napisu · dostęp klanu · antyrajd</sub></p>

> **Łatwiej myszką (1.5.7):** `/ibe editor` → „Menu” → „Sklep z blokami ochrony”. [Krok po kroku](#editor-shops).

### Linie hologramu

`hologram.lines` dla każdej mapy: `type, owner, size, durability, shield, id`. Wytrzymałość i tarcza pokazują się tylko tam, gdzie mapa je ma. Bez `lines` — automatycznie.

<a id="privat-cleanup"></a>
### Czyszczenie działek nieaktywnych graczy (1.4.4)

Mapa jest duża, a działki dawno nieobecnych graczy zajmują miejsce. Admin nie musi szukać bloków — jedna komenda znajduje wszystkie.

```text
/privat cleanup                 # działki graczy nieobecnych 180+ dni (pół roku) — tylko lista
/privat cleanup 90              # nieobecni 90+ dni — lista
/privat cleanup 365 survival    # nieobecni rok+, tylko na Survival — lista
/privat cleanup 180 confirm     # usunąć naprawdę
```

- **Najpierw lista, potem usuwanie.** Bez `confirm` nic nie jest usuwane: widać, ile działek znaleziono, czyje, gdzie (świat i współrzędne) i ile dni właściciel jest nieobecny. Kliknij komendę na końcu listy, aby usunąć.
- **Co jest usuwane:** blok działki, jego region WorldGuard i wpis — nawet w niezaładowanych chunkach. Gracze online i ci, których serwer nigdy nie widział, nie są ruszani.
- **Raport:** każda usunięta działka trafia do `plugins/IBEconomy/cleanup/privates.log`.
- **Automatyczne czyszczenie** — domyślnie wyłączone. `private-blocks.cleanup.auto: true` — raz dziennie usuwane są działki graczy nieobecnych `auto-days` dni (365 = rok).
- Uprawnienie: `ibeconomy.privat.admin`.

```yaml
# plugins/IBEconomy/land/private-blocks.yml
private-blocks:
  cleanup:
    command-days: 180    # /privat cleanup bez dni = 180
    auto: false          # true — automatyczne czyszczenie raz dziennie
    auto-days: 365       # automatycznie: działki graczy nieobecnych rok
```

→ [Wszystkie ustawienia działek](CONFIG.pl.md#block-privates)

---

<a id="region-shop"></a>
## 7. Sklep z regionami

> Wymaga **WorldGuard 7** (WorldEdit do zaznaczania).

**Prościej myszką (1.5.6):** zaznacz dom [złotym toporkiem pluginu](#golden-axe) i wybierz cenę w edytorze, bez komend WorldGuard. [Krok po kroku](#editor-realty)

Sprzedawaj lub wynajmuj gotowe regiony (domy) za pieniądze ich mapy:

```text
//wand                                    (zaznacz dom)
/rg define house1
/realty add house1 sale 50000             # sprzedaż na zawsze
/realty add house2 rent 5000 7            # najem: 5000 za 7 dni
/realty add house3 sale 300 rubies        # inna waluta
```

| Kto | Komendy |
|---|---|
| Gracze | `/realty` — menu (zielony — na sprzedaż, żółty — na wynajem, limonkowy — twój); `/realty list`; `buy\|rent\|extend <region>`; `my`, `info`, `tp`, `sell` |
| Admini | `/realty free <region>` — eksmisja; `/realty remove <region>` — zdjęcie z rynku |

- Kupujący zostaje jedynym właścicielem w WorldGuard; działa zwykła ochrona WG.
- Najem kończy się sam; `warn-hours` wcześniej przychodzi przypomnienie. Pieniądze ze sprzedaży i najmu idą do skarbca.

<p align="center">
<a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="380"></a>
<a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="380"></a><br>
<sub>Menu /realty · /realty list i info</sub>
</p>


<a id="realty-cleanup"></a>
### Domy nieaktywnych właścicieli (1.4.4)

Kupiony dom należy do właściciela na zawsze. Ale jeśli właściciel nie wchodził pół roku lub dłużej, admin może go odebrać i znów wystawić na sprzedaż — właściciel odzyska część ceny.

```text
/realty cleanup                 # kupione domy właścicieli nieobecnych 180+ dni — tylko lista
/realty cleanup 365             # nieobecni rok+ — lista
/realty cleanup 200 virus       # 200+ dni, tylko na Virus — lista
/realty cleanup 180 confirm     # odebrać naprawdę
/realty cleanup 90              # odmowa: co najmniej min-days (180)
```

- **Nie mniej niż pół roku.** Komenda odrzuci mniej niż `min-days` (180) dni.
- **Najpierw lista, potem odebranie.** Bez `confirm` widać region, właściciela, dni nieobecności i zwrot.
- **Co się dzieje:** dom wraca na sprzedaż za swoją cenę, właściciel przestaje być właścicielem regionu WorldGuard, a **`refund-percent` % ceny (domyślnie 75)** trafia na jego saldo mapy domu. `refund-percent: 50`, `40`, `0` — dowolna liczba.
- **Domy wynajęte nie są ruszane** — najem kończy się sam.
- **Raport:** `plugins/IBEconomy/cleanup/realty.log`.
- **Automatyczne czyszczenie** — domyślnie wyłączone. `realty.cleanup.auto: true` — raz dziennie odbierane są domy właścicieli nieobecnych `auto-days` dni (365 = rok).
- Uprawnienie: `ibeconomy.realty.admin`.

```yaml
# plugins/IBEconomy/land/realty.yml
realty:
  cleanup:
    command-days: 180    # /realty cleanup bez dni = 180
    min-days: 180        # mniej nie można
    refund-percent: 75   # ile % ceny wraca do właściciela (0 — nic)
    auto: false          # true — automatyczne czyszczenie raz dziennie
    auto-days: 365       # automatycznie: domy właścicieli nieobecnych rok
```

---

<a id="treasury-and-taxes"></a>
## 8. Skarbiec i podatki

<a id="treasury"></a>
### Skarbiec

Podatki, opłaty i straty trafiają do skarbca zamiast znikać. Można z niego wypłacać nagrody i pożyczki.

| Komenda | Co robi |
|---|---|
| `/treasury` | pieniądze w skarbcu na każdej mapie |
| `/treasury give <gracz> <kwota>` | wypłać nagrodę (admin) |
| `/treasury take <kwota>` | zabierz pieniądze (admin) |
| `/treasury add <kwota> [waluta] [mapa]` | wpłać pieniądze (admin) |

`collect.<źródło>: false` — te pieniądze po prostu wychodzą z ekonomii. → [Ustawienia](CONFIG.pl.md#treasury-and-taxes)

<a id="taxes"></a>
### Podatki

| Podatek | Jak działa | Domyślnie |
|---|---|---|
| **Dochodowy** | procent od wybranych dochodów (moby, ruda, sprzedaż...) | wyłączony |
| **Od majątku** | procent od części powyżej progu (1 000 000 przy 0.5% → saldo 3 000 000 płaci 10 000) | wyłączony |
| **Od nieaktywnych** | kto nie wchodził 60 dni, traci 5% dziennie, nigdy poniżej 1000 | wyłączony |
| **Od przelewów** | dla każdej waluty, `pay.tax-percent` | 0% |

Bez podatków: `ibeconomy.tax.exempt`.

<a id="death-loss"></a>
### Strata pieniędzy przy śmierci

Domyślnie wyłączona, tylko na wskazanych mapach (anarchia!). Gracz traci `percent` portfela: dla **zabójcy**, jako **banknot** na ziemi, do **skarbca** lub nigdzie. Nie tracą: `ibeconomy.deathloss.exempt` i ubezpieczeni.

---

<a id="games-and-community"></a>
## 9. Gry i społeczność

<a id="bounties"></a>
### Nagrody za głowę

`/bounty set <gracz> <kwota>` — kto zabije cel, dostaje nagrodę. Opłata idzie do skarbca; nieodebrane nagrody wracają do wystawiających po 7 dniach. `/bounty list` — menu.

<a id="lottery"></a>
### Loteria i rzut monetą

- **Loteria** — `/lottery buy [ilość]`, losowanie co 24 godziny, pula na każdej mapie, część do skarbca. Mniej niż 2 graczy — pula przechodzi dalej.
- **Rzut monetą** — od 1.3.3 w [kasynie](#casino): tablica zakładów, wyzwania, a do tego jackpot, crash, ruletka i więcej.

<a id="server-goals"></a>
### Cele serwera

Gracze składają się razem: `/goal` pokazuje paski postępu, `/goal give fountain 500` — wpłata. Gdy cel zostanie osiągnięty, wszyscy dostają wiadomość i uruchamiają się twoje komendy.

```text
/goal create fountain 100000 &bFontanna na spawnie
/goal addcmd fountain broadcast Fontanna zbudowana! Dziękujemy!
/goal reset fountain | clearcmd fountain | delete fountain
```

---

<a id="shops-and-donations"></a>
## 10. Sklepy i dotacje

<a id="donation-shop"></a>
### Sklep dotacji

> **Łatwiej myszką (1.5.7):** `/ibe editor` → „Menu” → „Sklep premium”. [Krok po kroku](#editor-shops).

`/donateshop` — menu z `shops/shop.yml`. Każdy towar: slot, ikona, nazwa, opis (`%price%`), cena, waluta, komendy konsoli (`%player%`, `%uuid%`), uprawnienie i `once` (jeden zakup na gracza). Teksty w języku gracza: `{t:klucz}` — linia z `lang/*.yml`, `{key:<szablon>}` — nazwa klucza do tej skrzynki. Klucze do skrzynek w sklepie są przedmiotami (`... 1 item`).

**Własny sklep na każdej mapie (1.3.4).** `shops:` w `shops/shop.yml` trzyma sklep każdej mapy: `shops.default` — klucze i zestawy dla każdej mapy bez własnej sekcji, z nazwą mapy w tytule; dla własnej mapy dodaj `shops.virus:` itd. Pieniądze pobiera się na mapie sklepu. `/donateshop virus`, przycisk `shop:virus` lub `/ibholo create shop virus` otwierają sklep Virusa skądkolwiek; towar kupiony w hubie dla innej mapy czeka, aż gracz na nią wejdzie (`delivery: map`, rangi — `delivery: now`). `donation-shop.disabled-maps: [hub]` — tam `shops.default` się nie otwiera. Stary `shops/shop.yml` (samo `items`) przy starcie zmienia się sam: twoje towary trafiają do `shops.default`, dochodzi sklep huba, stary plik zostaje jako `shop-old.yml`.

**Własne sklepy, towary dla rang i zniżki (1.3.5).** Oprócz sklepów map `shops:` może mieć sklepy o dowolnej nazwie: `shops.vip:` z `map: anarchy` to drugi sklep na Anarchii (bez `map:` — mapa, na której stoi gracz). Otwiera się `/donateshop vip`, przyciskiem lub NPC `shop:vip` (`/ibtrader set <id> action shop:vip`, z Citizens `ibe open %player% shop:vip`) albo hologramem `/ibholo create shop vip`. Tab podpowiada tylko sklepy, które gracz może otworzyć.
- `permission` / `permission-name` sklepu — kto może go otworzyć; inni widzą „Ten sklep jest tylko dla VIP”.
- `permission` / `permission-name` towaru — towar widać z „🔒 Tylko dla Legend” w opisie, kupić się nie da. `hide-locked: true` w sklepie zamiast tego ukrywa takie towary (domyślnie wyłączone).
- `owned-permission: "group.vip"` — kto już to ma, widzi „✔ Już to masz” i nie zapłaci dwa razy (rangi huba to mają).
- `once: true` — po zakupie towar pokazuje „✔ Kupiono”.
- `discounts: {"group.vip": 5, "group.legend": 15}` w sklepie lub towarze — liczy się największa zniżka gracza, stara cena jest przekreślona. W hubie to zniżka na kolejną rangę.
Nowy `shops/shop.yml` ma gotowe przykłady: `vip` (tylko VIP, w środku towar tylko dla Legend), `legend` (rzeczy jednorazowe), `mixed` (dla wszystkich, towary dla VIP, Premium, Legend, zniżki rang). Przykłady raz same dopisują się też do istniejącego `shops/shop.yml` (`vip` i `mixed` na `anarchy`, `legend` na `survival` — zmień `map:` na swoje mapy albo usuń); twoje sklepy zostają, usunięte przykłady nie wracają. Sklep huba też raz dostaje zniżkę na kolejną rangę i „Już to masz”, jeśli sprzedaje standardowe rangi; twoje ceny zostają.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Sklep rang: dla każdej rangi własny towar</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Szablony hologramów shop-vip, shop-legend i shop-mixed</sub></p>

**Własny sklep w 4 krokach (1.3.6).**
1. W `shops/shop.yml` skopiuj dowolny sklep z nazwą (np. `mixed`) w `shops:` i nazwij po swojemu, np. `prizes:`; ustaw `map:`, `title: "&aNagrody · %map%"` i swoje towary.
2. `/ibe reload` — plugin sam zrobi szablon hologramu `shop-prizes` w `holograms/holograms-templates.yml` (tytuł brany ze sklepu, klik go otwiera). Kolory, ikonę i linie zmieniaj tam jak w każdym szablonie.
3. Postaw hologram: `/ibholo create shop-prizes`.
4. Sklep bez własnego `map:` otwiera się na mapie, na której stoi gracz. Aby sprzedawać go z huba dla wybranej mapy, dodaj mapę: `/ibholo create shop-prizes anarchy` — hologram pokaże Anarchię i otworzy sklep za pieniądze Anarchii (zakupy są wydawane na Anarchii). Tak samo komendą `/donateshop prizes anarchy` lub przyciskiem `shop:prizes:anarchy`.
4. Albo podepnij sklep inaczej: przycisk `/ibholo create button shop:prizes` (pokaże „Nagrody”), NPC `/ibtrader set <id> action shop:prizes`, Citizens i inne pluginy NPC — komenda z konsoli `ibe open %player% shop:prizes`, albo `/donateshop prizes`.
Szablon tworzy się raz: usunięty nie wraca (lista `shop-templates-made` na końcu `holograms/holograms-templates.yml`; usuń stamtąd nazwę, by zrobić go znowu).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Sklep dotacji · pożyczki</sub></p>

**Promocje (1.4.0).** Przy produkcie w `shops/shop.yml`:

- `sale: {percent: 30, until: "2026-12-31 23:59"}` — promocja do tej chwili (bez `until` — zawsze); opis pokazuje „Promocja -30% (koniec za …)".
- `stock: 100` — tylko 100 sztuk na cały serwer; opis pokazuje „Zostało: 37/100", potem „Wyprzedane".

Przy sklepie: `daily-deal: {percent: 20}` — każdego dnia jeden produkt sklepu (ten sam dla wszystkich) jest **ofertą dnia** ze zniżką 20%.

Gracz dostaje największą z: zniżki za rangę, promocji, oferty dnia, `shop-discount` [wydarzenia ekonomicznego](#economy-events).

```yaml
shops:
  anarchy:
    daily-deal:
      percent: 20
    items:
      kit:
        price: 300
        sale: {percent: 30, until: "2026-12-31 23:59"}
      legendary-key:
        price: 900
        stock: 50
```

<a id="website-top-up"></a>
### Doładowanie ze strony

Twój sklep (Tebex, EasyDonate, własna strona) sprzedaje tylko walutę dotacji, a rangi i zestawy kupuje się w grze w `/donateshop`. Ustaw komendę konsoli:

```text
ibtopup {player} {amount} {payment_id}
```

- Uruchomić może tylko konsola lub RCON; `ibeconomy.topup` nie ma nikt, nawet OP.
- To samo id płatności **nigdy nie zostanie wydane dwa razy**.
- `bonus: {1000: 10, 5000: 20}` — +10% od 1000, +20% od 5000.
- Wariant: `eco give {name} 100 rubies order:{id}`.

<a id="subscriptions"></a>
### Regularne płatności

Co `every-days` dni gracze z `permission` (puste — wszyscy) płacą `amount` + `per-unit` × liczba z placeholdera — np. **podatek za każdą działkę z bloku** (`%ibeco_privat_count%`, działa bez PlaceholderAPI) lub opłata VIP. Nie ma czego płacić (0 działek) — nic nie jest pobierane i nie ma komunikatu. Za mało pieniędzy — gracz dostaje komunikat w swoim języku, wykonują się komendy `on-fail` (np. zdjęcie rangi), ponowna próba po `retry-hours`. `name: "{t:sub-name-privat-tax}"` — nazwa z lang w języku gracza („Podatek od działki”), albo własna. `/subscriptions` pokazuje, co zostanie pobrane. Działki kupuje się na zawsze — to opcjonalny podatek, domyślnie wyłączony.

<details>
<summary><b>Przykład: podatek od działek z bloków</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
subscriptions:
  enabled: true
  list:
    privat-tax:
      name: "{t:sub-name-privat-tax}"
      permission: ""
      unit-placeholder: "%ibeco_privat_count%"
      per-unit: 50
      every-days: 7
```
50$ tygodniowo za każdą działkę gracza; brak działek — nic do zapłaty.
</details>

**1.4.3: z której mapy pobierać.** W hubie (`no-income-maps`) nic nie jest pobierane i nie ma komunikatu „nie zapłacono” — płatność czeka, aż gracz wejdzie na mapę. `maps: [survival]` — zawsze pobieraj z salda Survival, gdziekolwiek jest gracz. Przy dwóch mapach (`maps: [survival, anarchy]`) płatność i tak jest jedna: z mapy, na której jest gracz, inaczej z pierwszej. Różne działki na różnych mapach i różne ceny — zrób dwie płatności, każdą ze swoją mapą:

<details>
<summary><b>Przykład: różny podatek na dwóch mapach</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
subscriptions:
  enabled: true
  list:
    tax-survival:
      name: "Podatek od działki (Survival)"
      amount: 100
      every-days: 7
      maps: [survival]
    tax-anarchy:
      name: "Podatek od działki (Anarchy)"
      amount: 50
      every-days: 7
      maps: [anarchy]
```
Co 7 dni pobierze się 100$ z salda Survival i 50$ z salda Anarchy, niezależnie.
</details>

---

<a id="tops-and-screens"></a>
## 11. Top, hologramy i ekrany

<a id="top"></a>
### Top

`/baltop [waluta] [mapa]` — menu z głowami (lub `text` na czacie). Najlepsi tygodnia i dnia są na [hologramach](#holograms).

> [!TIP]
> **Ukryj adminów w topie:** nadaj `ibeconomy.top.exempt` — znikną z `/baltop`, placeholderów i panelu web; ich pieniądze pozostają nietknięte. `*` zawiera to uprawnienie, więc właściciel z `*` ustawia je jawnie na `false`, by zostać w topie.

<p align="center">
<a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="380"></a>
<a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="380"></a><br>
<sub>/baltop · /baltop anarchy text</sub>
</p>

<a id="holograms"></a>
### Hologramy

Wbudowane (TextDisplay, bez pluginu hologramów), dowolnie wiele, na każdej mapie. Stań w wybranym miejscu i wybierz szablon.

<a id="hologram-templates"></a>

➡ [Wszystkie hologramy i ich komendy](#all-holograms)
**Szablony** — `/ibholo templates` pokaże wszystkie:

| Szablon | Co pokazuje | Przykład |
|---|---|---|
| `top` · `week` · `day` | najbogatsi · najwięcej zarobili w tygodniu · w dniu | `/ibholo create top` |
| `tops` | przewija wszystkie trzy co 8 sekund | `/ibholo create tops anarchy` |
| `mine` | pozostała ruda z paskiem, licznik odnowienia | `/ibholo create mine hub` |
| `goal` | cel serwera: pasek, zebrano, pozostało | `/ibholo create goal fountain` |
| `lottery` | pula i licznik losowania; klik — kup los | `/ibholo create lottery` |
| `casino` | top 3 zwycięzców: bez mapy — wszystkie mapy, z mapą — ta mapa (`/ibholo create casino virus`); klik — menu kasyna | `/ibholo create casino` |
| `coinflip` · `jackpot` · `crash` · `roulette` | gry kasyna: zakłady, pula, mnożnik, licznik obrotu ([więcej](#casino-holograms)) | `/ibholo create jackpot anarchy` |
| `shop` | sklep za donate; z mapą — sklep tej mapy skądkolwiek (też z huba), klik — otwórz | `/ibholo create shop virus` |
| `shop-vip` · `shop-legend` · `shop-mixed` | przykładowe sklepy z `shops/shop.yml` we własnych kolorach: złoty VIP, fioletowy Legend, niebieski sklep dla wszystkich; klik — ten sklep (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | nagrody tygodnia i miesiąca, czas do wypłaty | `/ibholo create toprewards` |
| `halloffame` | top 3 ostatniego sezonu | `/ibholo create halloffame anarchy` |
| `bounties` | 5 najwyższych nagród za głowę | `/ibholo create bounties` |
| `treasury` · `economy` | skarbiec · wszystkie pieniądze, najbogatszy, zarobione dziś | `/ibholo create economy` |
| `exchange` · `realty` | kursy wymiany · domy na sprzedaż | `/ibholo create realty` |
| `event` | odliczanie, potem „Zaczęło się!" | `/ibholo create event 2026-12-31 20:00 Nowy Rok` |
| `info` | własne linie: zasady, nowości | `/ibholo create rules info Zasady` |
| `custom` | własny hologram: tylko twój tytuł i linie, dowolne kolory, animacje i tła | `/ibholo create old custom` |
| `world-survival` · `world-anarchy` | gotowe tablice nad portalami: zielone Przetrwanie · czerwona Anarchia, teksty w każdym języku | `/ibholo create surv world-survival` |
| `world-hub` | **osobista** tablica huba: powitanie, gracze online łącznie i na każdej mapie | `/ibholo create hubinfo world-hub` |
| `market` | ceny giełdy 5 towarów: kupno, sprzedaż, zmiana na dobę; z mapą – jej ceny nawet na hubie; klik – giełda | `/ibholo create prices market anarchy` |
| `orders` | 5 najcenniejszych zleceń mapy i ich liczba; klik – zlecenia tej mapy, także z huba | `/ibholo create wanted orders anarchy` |
| `balance` · `daily` · `welcome` | **osobiste**: każdy widzi swoje pieniądze, serię, nick | `/ibholo create balance` |
| `button` | przycisk otwierający menu | `/ibholo create button shop` |

Wszystkie przyciski używają tego jednego szablonu; tekst bierze się z akcji (`casino:jackpot` → „Jackpot”, `shop:prizes` → nazwa sklepu), ikona dobiera się sama (`icon: auto`). Zmień `button` w `holograms/holograms-templates.yml` — zmienią się wszystkie przyciski; dla jednego przycisku w innym stylu skopiuj `button` pod nową nazwą (`button-gold`, `needs: action`) i stawiaj `/ibholo create button-gold casino:jackpot`.

Przykład — złoty przycisk: dodaj to do `templates:` w `holograms/holograms-templates.yml`, `/ibe reload`, potem `/ibholo create button-gold casino:jackpot` (albo dowolna inna akcja).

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

**Własny tekst na dowolnym hologramie (1.3.6).** Bez ruszania szablonu:
- `/ibholo text <nazwa> title <tekst>` — zastępuje pierwszą linię (działają kolory `&6`, `&#FFD700` i `{anim:...}`), np. `/ibholo text button-12 title &6&lLegendarna skrzynia &7· Anarchia`; `/ibholo text <nazwa> title` bez tekstu — powrót do linii szablonu.
- `/ibholo text <nazwa> add <tekst>` — linia pod tytułem; `set <n> <tekst>`, `remove <n>`, `clear` — zmienić lub usunąć.
Przyciski skrzyni lub gry za mapę same dopisują mapę: `case:legendary:anarchy` → „Legendarna skrzynia · Anarchia”.

- Własna nazwa jako pierwsze słowo: `/ibholo create spawn_top top dollars survival`. Top może pokazywać dowolną mapę — nawet top Anarchii w hubie.
- Czas eventu: `2026-12-31 20:00`, `20:00` (najbliższa), `+2h30m`, `+1d`.
- Linie tablicy: `/ibholo text rules add &fBez griefowania`, potem `set 2 <tekst>`, `remove 2`, `clear`, `title <tekst>`. Działają kolory i dowolne placeholdery.
- Zmiana jednego: `/ibholo set <nazwa> map|currency|size|template|arg|time <wartość>`; także `move <nazwa>`, `delete <nazwa>`, `list`, `refresh`. Zajęta nazwa nie przeszkadza: nowy hologram dostaje wolną (`top-3`), więc te same hologramy i przyciski można stawiać ile się chce, gdziekolwiek i na dowolnych mapach.

<a id="hologram-look"></a>
**Wygląd i animacje**

Każdy szablon ma tytuł z gradientem, linię oddzielającą, kręcący się przedmiot u góry, tło i rozmiar. Animacje: `shimmer` (po tekście biegnie błysk), `gradient`, `wave`, `rainbow`, `pulse`, `blink`, `type` (maszyna do pisania), `scroll`; `tops` przewija strony, liczniki tykają co sekundę, przedmiot się kręci (`spin`), unosi (`bob`) lub kołysze (`swing`).

```text
/ibholo set mine-1 animation off            # ten hologram bez animacji
/ibholo set mine-1 scale 1.5                # większy
/ibholo set mine-1 background #B0000000     # albo none / default
/ibholo set mine-1 icon DIAMOND             # albo none;  motion spin|bob|swing|none
/ibholo set mine-1 width 320                # szersze linie
/ibholo set mine-1 box-width 300          # tło o stałej szerokości 300 px: tekst się zawija, tło nie skacze
/ibholo set mine-1 box-rows 6   ·   padding 12   ·   padding-top 1   ·   padding-bottom 1   # stała wysokość w liniach i wewnętrzne marginesy
/ibholo set mine-1 icon-offset 0.3        # ikona wyżej (-0.3 — niżej)
/ibholo set mine-1 scale default            # wróć do szablonu
```

**Własne hologramy i tła (1.4.1).** Bez CMI i DecentHolograms:

```text
/ibholo create old custom                               # pusty hologram na twój tekst
/ibholo text old title {anim:shimmer,#FF9800,#FFE0B2,bold:OLD WORLD}
/ibholo text old add &fA small map for experiments      # dowolnie wiele linii
/ibholo text old add &7Survival: &a%ibeco_online_survival%   # gracze na Przetrwaniu
/ibholo text old add &7Online: &a%ibeco_online%           # gracze online łącznie
/ibholo set old background #A0202020                     # kolor (#AARRGGBB), none, default
/ibholo set old background-mode lines                    # block — jedno tło, lines — pasek na każdą linię, none — bez tła
/ibholo set old line-spacing 0.2                         # przezroczysty pasek między liniami (tryb lines); 0.1 — bez przerwy
/ibholo set old hint off                                # bez linii „Kliknij, aby otworzyć”, klik działa (1.5.6)
/ibholo set old two-sided on                            # nieruchomy hologram czytelny z obu stron (1.5.6)
/ibholo set old padding-top 0.5                          # można ułamkowo: 0.3, 0.5, 1.5 (też padding-bottom)
```

`world-survival`, `world-anarchy` i `world-hub` to gotowe tablice nad portalami: animowany tytuł, kolorowe tło, teksty w języku serwera. `world-hub` jest osobista: wita każdego gracza po nicku i pokazuje, kto jest online łącznie i na każdej mapie (`%ibeco_online_maps%`). Skopiuj dowolną w `holograms/holograms-templates.yml` pod własną nazwą dla swojego świata. W trybie `lines` każda linia to osobny pasek; osobiste hologramy zawsze mają jedno tło.

**Wiele linii naraz i nieruchomy hologram (1.4.2).** `/ibholo text virus add &fOdkryj nowy świat!\n&ePociągi • Łodzie • Transport\n&aTwoje przygody zaczynają się tutaj!` dodaje trzy linie jedną komendą (`\n` między nimi). Kilka ustawień jedną komendą: `/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`. Wiadomość czatu mieści 256 znaków — długą listę podziel na dwie komendy. Domyślnie hologram obraca się do każdego gracza; `/ibholo set <nazwa> facing fixed` zamraża go przodem do miejsca, w którym stoisz (stań przed nim i wpisz komendę), `facing north|south|east|west` lub liczba stopni — według stron świata, `facing vertical` — obraca się tylko w lewo i w prawo, `facing player` — znów podąża.

**Osobisty hologram i głowa gracza (1.4.5).** `/ibholo set <name> personal on` — każdy gracz widzi hologram w swoim języku (teksty `{t:klucz}`) i ze swoimi wartościami PlaceholderAPI. `off` — jeden dla wszystkich, `default` — jak w szablonie. Z `icon PLAYER_HEAD` każdy widzi **swoją głowę** nad nim. Tablica powitalna na spawnie:
```
/ibholo create hello custom
/ibholo set hello personal on icon PLAYER_HEAD icon-motion none facing fixed click command:kit start
/ibholo text hello title &a{t:hs-welcome} MyServer
/ibholo text hello add &6%player_name%
/ibholo text hello add &f{t:hs-deaths} = %statistic_deaths%
/ibholo text hello add &b{t:hs-kit-click}
```
`facing fixed` — stoi nieruchomo i patrzy tam, gdzie stoisz podczas komendy. Gotowe teksty w `lang/<język>.yml`: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc` — zmieniaj je lub dodawaj własne klucze.

Wszystkie animacje wyłączone: `holograms.animations: false`. Teksty, kolory, ikony i własne szablony są w `holograms/holograms-templates.yml` — każda linia może używać `{anim:…}`, `{bar:…}`, `{if:…}` i `%placeholderów%`; plik wszystko wyjaśnia.

<a id="personal-holograms"></a>
**Osobiste hologramy**

`balance`, `daily`, `welcome` i każdy szablon z `personal: true` pokazują każdemu graczowi jego liczby: jeden hologram, a każdy widzi swoje saldo, swoją serię i swój nick. Działa każdy placeholder gracza, także placeholdery PlaceholderAPI z innych pluginów.

**1.4.5: każdy hologram może być osobisty** — `/ibholo set <nazwa> personal on` (`off` — jeden dla wszystkich, `default` — jak w szablonie). Każdy widzi go w swoim języku i ze swoimi placeholderami. Z `icon PLAYER_HEAD` każdy widzi **swoją głowę** ze swoim skinem. Ikona rusza się wg `icon-motion` nawet przy `animation: false`. Gotowe teksty na spawn w 10 językach: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc`.

<a id="hologram-buttons"></a>
**Klikalne hologramy i przyciski**

Prawy klik otwiera menu: hologram `top` — top, `lottery` — zakup losu, `daily` — nagrodę. Dowolny hologram: `/ibholo set <nazwa> click <akcja>`; osobny przycisk: `/ibholo create button <akcja>`. Top otwiera top mapy, którą pokazuje (top Anarchii w hubie otwiera top Anarchii). Kliknięcia w wymianę, cel, loterię, ubezpieczenie i nagrody za głowę wysyłają też przyciski na czat, które wstawiają komendę do linii czatu — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` — gracz ją uzupełnia i naciska Enter.

Akcje: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty[:<region>]`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `moveitems`, `account`, `insurance`, `referral`, `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade`, `privats`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<komenda gracza>`, `console:<komenda konsoli z %player%>`. Te same akcje otwierają menu z NPC innych pluginów: `ibe open %player% <akcja>`.

> [!NOTE]
> Gracze Bedrock (Geyser) mogą nie móc kliknąć hologramu — postaw obok [handlarza](#traders) jako zapas.

<p align="center"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="620"></a><br><sub>Szablony hologramów: osobiste saldo, ekonomia, event, kursy, cel, galeria sław, tablica, loteria, kopalnia, nieruchomości, topki, skarbiec, powitanie</sub></p>

<p align="center"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="620"></a><br><sub>Przyciski: zaproś znajomego, sprzedaj wszystko, sklep dotacji, ubezpieczenie, przelew, bloki działek, nagrody za głowę, historia, konta wspólne, bank</sub></p>

<a id="join-greeting"></a>
### Powitanie przy wejściu

Przy wejściu (z AuthMe — po `/login`) gracz widzi swoją głowę narysowaną z bloków, a obok: pieniądze na każdej mapie, waluty globalne, bank, miejsce w topie, niespłaconą pożyczkę, nagrodę dnia i przyciski **[Bank] [Dzienna] [Historia]**. `/ibe welcome [gracz]` — pokaż bez ponownego wejścia.

> [!NOTE]
> **Masz CMI?** Zostaw jedno powitanie. Nasze: `Motd: none` w `config.yml` CMI i `/cmi reload`. CMI: `join-message.enabled: false` i `%ibeco_balances%` w `welcomeMessage` CMI.

<p align="center"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="560"></a><br><sub>Powitanie przy wejściu</sub></p>

**Głowa z prawdziwym skinem na serwerach offline (1.4.5).** Głowa w powitaniu bierze skin gracza z serwera (CMI, SkinsRestorer) — koniec ze Steve'em. Powitanie czeka na skin do `join-message.head.wait-seconds` (5) s; bez skina — obraz z `join-message.head.url`, potem Steve.

<a id="public-top"></a>
### Publiczny top i powiadomienia

- **Publiczny top** — `http://<ip-serwera>:8156/` dla graczy: top wszech czasów, tygodnia i dnia, zakładki walut i map, głowy. Bez logowania, tylko nicki i kwoty.
- **Powiadomienia** — `+500$` nad paskiem i dźwięk, gdy przychodzą pieniądze.
- **NPC i przyciski** — `ibe open %player% bank|top|shop|daily` jako komenda konsoli z Citizens, FancyNpcs lub DecentHolograms.
- **Głowy na stronie topki (1.4.5)** — `public-top.head-source: skin`: twarze ze skinów, serwowane przez stronę (`/head/<uuid>.png`) i zapamiętane w `heads.yml`. `url` — tylko `head-url`, jak dawniej.

<a id="bedrock"></a>
### Menu dla Bedrock

Z Geyser + Floodgate gracze na telefonach i konsolach widzą każde menu — bank, `/pay`, top, historię, sklepy, `/realty`, działki, menu admina — jako formularz z przyciskami. Nic nie trzeba ustawiać.

<a id="placeholders"></a>
### Placeholdery

Pełna lista jest w [README](README.pl.md#placeholders). Zasady dla wszystkich:

- Każdy placeholder pieniędzy przyjmuje `_formatted` lub `_short`: `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<waluta>` — `dollars`, `rubies`; `<mapa>` — `survival_group`, `survival` lub świat; `<n>` — miejsce w topie.
- `%ibeco_balances%` — pieniądze na wszystkich mapach w jednej linii: `Survival: $12,450 · Anarchia: $3,200`.
- `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` — Gracze online: łącznie · każda mapa w jednej linii (bez `no-income-maps`) · na jednej mapie.

<p align="center"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="420"></a><br><sub>Placeholdery na tablicy wyników</sub></p>

---

<a id="protection-and-admin"></a>
## 12. Ochrona i narzędzia admina

<a id="alt-protection"></a>
### Ochrona przed multikontami i anomaliami

- **Próg czasu gry** — nowy gracz może oddawać pieniądze dopiero po `pay.min-playtime-minutes` (60) gry. Multikonta nie zbiorą pieniędzy startowych na konto główne.
- **To samo IP** — przelewy, wymiany, pożyczki i polecenia między kontami z jednego IP powiadamiają adminów (`mode: notify`) lub są blokowane (`block`). Bez sprawdzania: `ibeconomy.alts.bypass`.
- **Anomalie** — kto dostanie więcej niż limit w 10 minut, wywołuje alarm; `freeze: true` zamraża go do `/ibe unfreeze`.
- Wszystko trafia do `admin-actions.log`.

<a id="undo-and-stats"></a>
### Cofanie i statystyki

- `/history` (1.6.1): pieniądze, które przyszły, są zielone ze znakiem +, a wydane czerwone ze znakiem −. Lej na dole wybiera, co pokazać: przelewy, bank, sklepy, pracę i nagrody, gry, admina, podatki. To samo komendą: `/history shop`.
- `/eco history <gracz>` pokazuje `#id` przy każdej linii — kliknięcie lub `/eco undo <id>` cofa operację (przelew wraca do nadawcy).
- `/eco stats 7` — ile pieniędzy powstało i zniknęło według typu; panel web ma wykresy za dzień, tydzień, miesiąc i pół roku.
- `/ibe players` — menu admina: gracze, salda, historia, dawanie i zabieranie jednym kliknięciem.

Na czacie operacja zajmuje jeden wiersz: data, kwota ze znakiem, rodzaj, z kim, saldo po. Najedź, by zobaczyć resztę: mapę, notatkę, numer. Pod listą: wstecz, dalej i co pokazać.

**Skąd wzięły się pieniądze? `/eco audit` (1.6.2)**

`/eco history` pokazuje jednego gracza, `/eco audit` wszystkich naraz. Komenda tylko pokazuje i niczego nie zmienia.

```
/eco audit                 # wszystko z ostatniej doby
/eco audit 7d admin        # co admini dali i zabrali przez tydzień
/eco audit 24h >100000     # tylko duże kwoty
/eco audit top 7d          # kto dostał najwięcej od serwera
/eco history Steve shop 2  # jeden gracz; rodzaj i strona
```

<p align="center"><a href="images/gallery/1.6.2-audit.png"><img src="images/gallery/1.6.2-audit.png" alt="/eco audit: ostatnie operacje wszystkich graczy" width="640"></a><br><sub>/eco audit: ostatnie operacje wszystkich graczy</sub></p>

<p align="center"><a href="images/gallery/1.6.2-history.png"><img src="images/gallery/1.6.2-history.png" alt="/eco history na czacie i filtry: sklepy, przelewy, bank, prace, gry, admin, podatki" width="800"></a><br><sub>/eco history na czacie i filtry: sklepy, przelewy, bank, prace, gry, admin, podatki</sub></p>

  - Kwota za kliknięcie to `admin-menu.step` (domyślnie 100): LPM — daj, PPM — zabierz, z Shift — ×10.
  - Przycisk **Mapa** (prawy dolny róg, 1.4.4): na której mapie dolary i inne pieniądze map są dawane i zabierane. LPM — następna mapa, PPM — poprzednia; opis zaznacza wybraną. Salda w menu są dla tej mapy.
  - Hub (`no-income-maps`) nigdy nie jest proponowany: jeśli gracz jest w hubie, wybierana jest pierwsza mapa z pieniędzmi. Rubiny i inne waluty globalne są wszędzie takie same.
  - Przykład: gracz jest w hubie i potrzebuje 1000$ na Anarchy → `/ibe players` → jego głowa → **Mapa**, aż będzie „Anarchy” → Shift + LPM na dolarach.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — kliknięcie cofa · /ibe players</sub>
</p>

<a id="backups"></a>
### Kopie zapasowe

> [!TIP]
> [Pełna kopia zapasowa](#full-backup) (1.6.0): cała baza i wszystkie pliki w jednym archiwum.

Salda zapisują się w `backups/*.csv` co 24 godziny (zostaje ostatnich 7) i przed każdym wipem mapy.

| Komenda | Co robi |
|---|---|
| `/ibe backup` | zrób kopię teraz |
| `/ibe backups` | lista kopii |
| `/ibe restore <plik>` | przywróć — najpierw zapisuje się stan bieżący; potwierdź `/ibe confirm` |

Kopia zawiera salda. Reszta (działki, kopalnie, historia) jest w `data.db` — aby cofnąć wszystko, zatrzymaj serwer i podmień `data.db`.

<a id="update-check"></a>
### Sprawdzanie aktualizacji

10 sekund po starcie, a potem co godzinę plugin szuka nowej wersji (Spigot, potem GitHub). Admini przy wejściu dostają wiadomość z przyciskiem **[Pobierz]**. `/ibe update` — sprawdź teraz. Nic nie instaluje się samo.

---

<a id="discord-and-web"></a>
## 13. Discord i panel web

**Webhook Discord** — duże przelewy, działania adminów, zakupy, nagrody za głowę i zwycięzcy loterii trafiają na kanał. Ustawienia kanału → Integracje → Webhooki → skopiuj URL → `discord.webhook-url`. Bot nie jest potrzebny.

**Bot Discord** (wymaga DiscordSRV) — `!balance`, `!balance <gracz>`, `!top`, `!top <waluta> <mapa>`. Używaj osobnego kanału.

**Panel web** — `web-panel.enabled: true`, restart, token jest w `web-token.txt`, otwórz `http://<serwer>:8765/`. Tylko podgląd: sumy, top, wyszukiwanie graczy, historia, wykresy. Dla dostępu z internetu postaw HTTPS z przodu lub `bind: 127.0.0.1` z tunelem SSH.

<p align="center"><a href="images/gallery/discord.png?v=1.1.3"><img src="images/gallery/discord.png?v=1.1.3" width="620"></a><br><sub>Webhook Discord · !balance i !top przez DiscordSRV</sub></p>

---

<a id="languages-and-api"></a>
## 14. Języki, komendy, API

- **Języki:** `language: en | ru | uk | de | es | fr | pl | pt | tr | zh`. Z `use-player-language: true` każdy gracz widzi język swojego klienta. Wszystkie teksty są w `lang/*.yml`.
- **Własne komendy:** każdą komendę można przemianować, wyłączyć lub dodać aliasy — sekcja `commands` albo `command` / `aliases` w sekcji funkcji. → [Nazwy komend](CONFIG.pl.md#command-names)
- **Dla deweloperów:**

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

Zdarzenia: `IBTransactionEvent` (anulowalne) i `IBBalanceChangeEvent`.

**[Dla programistów: API](API.md)**


<a id="template-texts"></a>
### Teksty szablonów i klucze `{t:…}`

Szablony hologramów, handlarzy i skrzyń pokazują teksty przez klucze typu `{t:ht-top-title}`. Klucz to linia z `lang/<język>.yml` w języku serwera (`language`; hologramy osobiste — w języku gracza), więc zmiana języka tłumaczy wszystko naraz. W plikach szablonów przy każdym kluczu jest podpowiedź z jego tekstem: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Klucze | Gdzie |
|---|---|
| `ht-*` | hologramy (`holograms/holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | imiona handlarzy, podpisy i linia „kliknij” (`shops/traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | nazwy skrzyń, rzadkości, magiczne totemy (`cases/cases-templates.yml`) |

- **Zmienić wszędzie:** znajdź klucz w `plugins/IBEconomy/lang/<język>.yml`, popraw tekst, `/ibe reload`. Zmienią się wszystkie hologramy, handlarze i skrzynie z tym kluczem.
- **Zmienić tylko w jednym miejscu:** wpisz w szablonie własny tekst zamiast klucza, np. `name: "&e&lGórnik Jan"`. Własny tekst jest taki sam w każdym języku.
- Aktualizacje nigdy nie nadpisują twoich tekstów: plugin tylko dopisuje brakujące nowe klucze.

---

<a id="traders"></a>
## 15. Handlarze (NPC)

Własni handlarze, bez Citizens i innych pluginów: mob — wieśniak dowolnego zawodu i biomu, wędrowny handlarz, piglin... — stoi w miejscu, odwraca się do graczy, jest nieśmiertelny i ma nad głową animowaną nazwę. Kliknięcie otwiera jego okno. Gracze Bedrock klikają jak zwykle.

Handlarze pojawiają się nawet tam, gdzie WorldGuard lub inna ochrona zabrania mobów (`mob-spawning deny` w hubie). Nie da się ich przesunąć, popchnąć ani zranić; jeśli coś przesunie handlarza, wraca na miejsce. Handlarzem może być każdy mob (`/ibtrader create <id> <mob>`, Tab pokazuje całą listę: zombie, witch, pig, panda...), poza bossami i stojakami na zbroję. Handlarz nie płonie w słońcu (zombie, szkielety), nie zmienia się w innego moba (zombie w topielca, piglin w zombie, wieśniak w wiedźmę) i się nie teleportuje (endermany).

**Napis nad handlarzem** (1.4.1) to szablon hologramu — `trader` w `holograms/holograms-templates.yml`, każde ustawienie jest tam opisane. Zmień go, a zmienią się wszyscy handlarze: linie, kolory, animacje, szerokość, tło, rozmiar, ramka, nawet linie osobiste z placeholderami. Własny wygląd dla części handlarzy: skopiuj blok `trader`, zmień nazwę (`trader-vip`), `/ibe reload` i `/ibtrader set <id> label trader-vip` (`label default` — z powrotem, `label off` — prosty napis). W liniach: `{trader-name}`, `{trader-name-plain}`, `{trader-subtitle}`, `{trader-hint}`. Podpowiedź na dole: `/ibtrader set <id> hint off` — brak, `hint <tekst>` — własna, `hint on` — wg trybu. Szablon dla wszystkich — `traders.label-template` w `shops/traders-settings.yml`.

```text
/ibtrader create miner ore-buyer       # skupujący rudy, od razu z towarami
/ibtrader set miner name &b&lGórnik Janek  # własna nazwa
/ibtrader create shop1 VILLAGER        # pusty handlarz bez towarów — potem additem / addcommand / addtrade / set
```

Szablony (`/ibtrader presets`):

| Szablon | Co robi | Tryb |
|---|---|---|
| `ore-buyer` · `farmer` · `fisher` · `hunter` | skupuje rudę, plony, ryby, łupy z mobów (z dziennymi limitami) | shop |
| `lumberjack` · `blacksmith` | kupuje i sprzedaje drewno · sprzedaje narzędzia i zbroje | shop |
| `builder` · `home-goods` (1.4.8) | sprzedaje bloki budowlane · wszystko do domu (meble, światło, stoły); skupuje je po cenach `/sell` | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | otwiera bank, wymianę, `/realty`, bloki działek, loterię | action |
| `croupier` | otwiera menu [kasyna](#casino) (lub jedną grę: `action casino:<gra>`) | action |
| `coin-merchant` | przedmioty za [monety](#banknotes) w oknie wieśniaka | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | otwiera [aukcję](#auction), [pocztę](#mail), [zadania](#quests), [przepustkę](#season-pass), [listę wydarzeń](#economy-events); z mapą: `/ibtrader set <id> action auction:anarchy` | action |
| `store-seller` (1.6.0) | otwiera sklep mapy (`/shop`); w nazwie widać mapę: «Sklep · Anarchy» | action |
| `shop-clerk` · Sklep `store-seller` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | otwiera sklep donacji, skrzynkę (`case:common` — zmień na swoją), `/sell`, nagrody za głowy, ubezpieczenie, dzienną nagrodę | action |

**Szablon bez NPC** — przyciskiem menu, hologramem albo własnym NPC (1.4.8: budowniczy i dom):

```text
[action] trader:builder                        # przycisk własnego menu
/ibholo set shopsign click trader:home-goods   # hologram
/ibtrader create build builder                 # NPC budowniczy
```

Z mapą na końcu urzędnik od razu otwiera menu tej mapy: `/ibtrader create auk auctioneer anarchy` (także quest-giver, pass-keeper, shop-clerk, case-keeper, croupier).

<a id="trader-shop"></a>
### Sklep — kupuje i sprzedaje za pieniądze

Weź przedmiot do ręki: `/ibtrader additem <id> <cena sprzedaży> <cena skupu> [ilość] [zapas]` (`0` — nie sprzedaje / nie skupuje; przedmiot zapisuje się w całości, z nazwą i zaklęciami). `/ibtrader addcommand <id> <cena> <komenda>` sprzedaje komendę — rangę, zestaw; ikona to przedmiot w ręce.

- Lewy klik kupuje lot, Shift — od razu 8; prawy sprzedaje, Shift — wszystko. Przycisk na dole przełącza kupno / sprzedaż (wygodne na Bedrock).
- Skupujący (`ore-buyer`, `hunter`...) tylko kupuje: gracz sprzedaje swoją rudę lub łup prawym kliknięciem; lewy klik na takim towarze podpowie to.
- Pieniądze mapy, na której stoi handlarz. Zakupy idą do skarbca (`buy-to-treasury`); skup to nowe pieniądze albo płaci skarbiec (`sell-from-treasury`).
- Dla towaru w `shops/traders.yml`: `stock` i `restock-minutes`, `daily-limit` na gracza, `permission`, zmienna cena skupu (`price-drop-percent` na każde `price-drop-step` sprzedanych, nie niżej niż `price-min-percent`, wraca co godzinę).
- **1.4.5:** cena sprzedaży rośnie, gdy dużo kupują: `price-rise-percent` co `price-rise-step` kupionych, maksymalnie `price-max-percent` (domyślnie 200 %), co godzinę wraca. `traders.floating-prices: false` — wszystkie ceny handlarzy stałe.
- **1.4.8: jedna ekonomia.** Skupujący płacą 1.3 × cenę `/sell` z `shops/prices.yml`; sprzedaż graczom nigdy poniżej `/sell` × 2. Przy aktualizacji do 1.4.8 wszystkie szablony i wszyscy postawieni handlarze są przeliczani raz (stare pliki: `*.before-1.4.8`).
- **1.4.8: jeden sklep, wiele wejść.** NPC postawiony z szablonu nie kopiuje towarów, tylko odwołuje się do szablonu. Wszystkie NPC, przyciski menu i hologramy tego szablonu otwierają ten sam sklep: te same towary i ceny, wspólny limit dzienny, wspólny zapas. Sklep działa nawet bez postawionego NPC; zmiana towarów u dowolnego jego NPC zmienia sklep dla wszystkich (zapis w `shops/traders-templates.yml`). Postawione wcześniej NPC z tymi samymi towarami łączą się same przy aktualizacji (stary plik: `traders.yml.before-shops`).
- **Z menu — dla wszystkich (1.5.4).** Każdy gracz otwiera handlarza przyciskiem menu (`trader:ore-buyer`) bez podchodzenia do NPC. Tylko dla rang? Wpisz w `shops/traders-settings.yml`: `traders.remote-permission: "ibeconomy.trader.remote"` (jeden sklep: `ibeconomy.trader.remote.ore-buyer`) i nadaj grupie. Lewy klik kupuje, prawy sprzedaje.
- **1.4.8: menu Handlarze** — `menus/traders.yml` (`/ibmenus open traders`, przycisk w `/menu`): wszyscy handlarze serwera w jednym menu. Handlarz otwarty z menu ma przycisk **Wstecz**; w `/ibmenu` przycisk Handlarze zastąpił Nagrody topu (zostają w `/top`).

**Przykład: jeden skupujący rudy wszędzie.** Każda linia otwiera ten sam sklep — towary, ceny i limity dzienne są wspólne. NPC ze skinem gracza (Citizens, FancyNpcs…) po kliknięciu wykonuje komendę konsoli; NPC i hologramy nie potrzebują uprawnień. Płatność w walucie mapy, na której gracz handluje.

```text
/ibtrader create miner ore-buyer                          # NPC (mob) at spawn
/ibtrader create miner2 ore-buyer                         # one more on another map — the same shop
/ibholo set shopsign click trader:ore-buyer               # hologram
[action] trader:ore-buyer                                 # custom menu button
/npc command add ibeconomy open <p> trader:ore-buyer     # Citizens NPC with a player skin
```

**1.4.8 jednorazowo resetuje gotowe menu.** `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml` i `shops/traders.yml` stają się domyślne z 1.4.8, przyciski `/ibmenu` (`menu.buttons`, `menu.admin.buttons` w `config.yml`) też. Stare pliki: `menus/before-1.4.8/` i `config.yml.before-1.4.8`. Twoje menu o innych nazwach nie są ruszane; po aktualizacji wszystko można znowu edytować.

**Przykład: NPC z własnymi towarami (nie wspólny sklep).** Utwórz handlarza **bez szablonu** — `villager`, `zombie`, `piglin` lub dowolny inny mob. Jego towary są w `shops/traders.yml` i należą tylko do tego NPC. Weź przedmiot do ręki i dodaj go; cenę skupu trzymaj nie wyżej niż `/sell` × 1.3, żeby ekonomia była uczciwa. Limity dzienne, uzupełnianie zapasu i ceny pływające ustawia się przy towarze w `shops/traders.yml`.

```text
/ibtrader create gems villager                 # stand where the NPC should be: a villager WITHOUT a preset = its own shop
/ibtrader set gems name &d&l▸ GEMS ◂
/ibtrader set gems profession CLERIC
/ibtrader set gems look off
# hold a diamond:
/ibtrader additem gems 120 0 1                 # sells 1 diamond for 120, buys nothing (0)
# hold iron ingots:
/ibtrader additem gems 200 83 16 64            # sells 16 for 200, buys 16 back for 83, stock 64
# hold any icon (a paper, a name tag…):
/ibtrader addcommand gems 5000 lp user %player% parent add vip   # sells a VIP rank for 5000
/ibtrader info gems                            # numbered list of its goods
/ibtrader removeitem gems 2                    # remove good #2
```

<a id="trader-merchant"></a>
### Okno wieśniaka — rzecz za rzecz

Weź do ręki to, co dostanie gracz: `/ibtrader addtrade <id> <cena> [cena2] [limit]`. Cena to `DIAMOND:2`, `EMERALD:5` lub monety IB Economy `coin:10x5` — 5 monet po 10 z mapy handlarza. **Monety działają tylko na mapie handlarza** (1.4.1): handlarz monet przyjmuje monety mapy (grupy map), na której stoi, więc `/ibtrader create` nie potrzebuje mapy. Na `no-income-maps` (hub) i przy `coins.enabled: false` wymiany za monety się nie otwierają, gracz widzi, na jakich mapach handlarz działa; admin przy stawianiu go tam dostaje ostrzeżenie. Stawiaj handlarzy monet na mapach. Monety oddane handlarzowi są odejmowane od licznika wydanych monet, więc ochrona przed dupem pozostaje dokładna.

<a id="trader-clerks"></a>
### Urzędnicy — otwierają menu

`/ibtrader set <id> action bank` — kliknięcie otwiera bank (dowolna [akcja](#hologram-buttons)): bankier, kantor, agent nieruchomości, sprzedawca losów.


```text
/ibtrader create casedonate villager                # NPC, który otwiera skrzynię donate
/ibtrader set casedonate action case:donate
```

### Wygląd i zarządzanie

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7Linia pod nazwą
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [gracz]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

Hologram lub przycisk może otworzyć handlarza: `/ibholo set <nazwa> click trader:<id>`. Postawieni handlarze zapisują się w `shops/traders.yml`, szablony w `shops/traders-templates.yml`, zapas w `traders-state.yml`. → [Ustawienia](CONFIG.pl.md#traders) · [Teksty szablonów](#template-texts)

<p align="center"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="620"></a><br><sub>Handlarze z szablonów: sklepy, urzędnicy, handlarz za monety — nazwy w języku gracza</sub></p>

---

<a id="cases"></a>
## 16. Skrzynie i totemy

Własne skrzynki, bez CrateReloaded i innych pluginów. Spójrz na dowolny blok — skrzynię, skrzynię Endu, shulkera, beczkę — i zrób z niego skrzynkę. Nad nim pojawią się nazwa i cena, wokół — cząsteczki. PPM otwiera menu z **wszystkimi nagrodami i szansami** oraz przyciskami „otwórz kluczem”, „otwórz za pieniądze”, „otwórz za darmo”.

```text
/ibcase create spawn1 donate          # blok, na który patrzysz, staje się skrzynią donate
/ibcase create spawn2 common          # szablony: daily, common, rare, donate, legendary (/ibcase templates)
/ibcase givekey Steve donate 3        # 3 wirtualne klucze; z item na końcu — klucze jako przedmiot
/ibcase delete spawn1   ·   list   ·   additem <szablon> <rzadkość> <waga>   ·   givetotem <gracz> <totem> [dni]
```

| Szablon | Otwieranie | Zawartość |
|---|---|---|
| `daily` | za darmo raz dziennie | jedzenie, pieniądze, ruda, czasem klucz |
| `common` · `rare` | klucz lub pieniądze z gry | ruda, pieniądze, totem nieśmiertelności, Vip na 1–3 dni, klucz donate |
| `donate` | klucz lub rubiny | Vip, Vip+, Premium, Deluxe na 3–7 dni, magiczne totemy, zwrot rubinów |
| `legendary` | klucz lub rubiny | Premium, Deluxe, Legend, Ultra; Legend na zawsze z małą szansą |

<p align="center"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="820"></a><br><sub>Pięć wbudowanych skrzynek: napis u góry, cząsteczki wokół — każda ma swoje</sub></p>

**Za jaką mapę.** Cena i nagrody pieniężne skrzynki idą na mapę, na której stoi. Skrzynka w hubie może płacić na inną mapę: `/ibcase create spawn1 donate virus` — otwierana w hubie, a cena i pieniądze idą na «Virus». `cases.disabled-maps: [hub]` — skrzynki nie działają dla tych map: stara skrzynka w hubie bez mapy mówi o tym graczom, a admin widzi, jak ją postawić ponownie (`/ibcase delete spawn1`, potem `/ibcase create spawn1 donate virus`). `/ibcase list` pokazuje mapę każdej skrzynki. Przycisk lub NPC też otwiera skrzynkę za mapę: `/ibholo create donatebtn button case:donate:virus`, `/ibtrader set <id> action case:donate:virus` (Tab podpowiada mapy). Przedmioty, totemy, doświadczenie i komendy z takiej skrzyni czekają, aż gracz wejdzie na tę mapę (ekwipunki map są osobne); pieniądze trafiają tam od razu.

<a id="case-animations"></a>
### Animacje

W `cases/cases-settings.yml` jest animacja **domyślna** dla wszystkich skrzynek: `cases.animation` na bloku, `cases.menu-animation` bez bloku (hologram, NPC, `/ibe open`). Każda skrzynka może mieć **własną** `animation:` w `cases/cases-templates.yml` — wtedy liczy się ona, reszta skrzynek zostaje domyślna. Wbudowane skrzynki: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Bez bloku `roulette`, `wheel`, `blind` i `quad` działają i tam, a `circle`, `spin` i `beam` zmieniają się na `menu-animation`. Epickie i legendarne nagrody mają fajerwerki i ogłoszenie na czacie i w Discordzie.

| Animacja | Co widzą gracze |
|---|---|
| `circle` (domyślnie) | nagrody krążą nad blokiem i znikają po jednej; wylosowana unosi się do środka |
| `spin` | przedmiot nad blokiem szybko się zmienia, zwalnia i zatrzymuje na nagrodzie |
| `beam` | ze skrzyni wznosi się słup światła, nagroda wylatuje w górę z błyskiem |
| `quad` | wokół skrzyni pojawiają się 4 skrzynki i otwierają się po kolei; nagroda jest w najbliższej graczowi. Bez bloku — wokół gracza |
| `roulette` | menu-ruletka jak w CS:GO (domyślnie dla `menu-animation`) |
| `wheel` | nagrody stoją w kole w menu, światło biegnie dookoła i zatrzymuje się na nagrodzie |
| `blind` | 7 zakrytych kart — gracz sam wybiera jedną (po 20 sekundach odkryje się sama) |

Podczas animacji na bloku wieko skrzyni, skrzyni Endu, shulkera lub beczki otwiera się i znów zamyka.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Menu skrzynek, koło, wybór karty, otwieranie na bloku, klucze-przedmioty w sklepie i /ibcase keys</sub></p>

<a id="case-look"></a>
### Wygląd skrzynki

Każde ustawienie poniżej jest w sekcji `cases` w `config.yml` (domyślnie dla wszystkich skrzynek) i można je ustawić jednej skrzynce w `cases/cases-templates.yml`. Linia skrzynki wygrywa; brak linii — wartość z `config.yml`. Inaczej te pliki się nie nadpisują.

| Ustawienie | Wartości |
|---|---|
| `effect` | cząsteczki wokół skrzynki: `helix` (spirala) · `ring` (pierścień) · `vortex` (wir) · `beacon` (słup) · `sparkle` (iskry) · `flame` · `none`. Domyślnie `ring`; wbudowane: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | kolor cząsteczek `"#RRGGBB"`; puste — własny kolor efektu |
| `above` | co wisi nad skrzynką: `none` (tylko napis, domyślnie) · `key` (klucz) · `preview` (nagrody po kolei) |
| `hologram` | napis nad skrzynką: `true` (domyślnie) / `false` |
| `animation` | animacja otwierania, patrz tabela wyżej |

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  legendary:
    animation: quad
    effect: beacon
    effect-color: "#FFC93C"
    above: none
    hologram: true
```

**Napis nad skrzynią.** Każda nowa skrzynia staje z napisem. By usunąć go z jednej: Shift + prawy klik na skrzyni → przycisk napisu. Ze wszystkich danego rodzaju: `/ibe editor` → skrzynie → rodzaj → tabliczka w prawym dolnym rogu, Shift + klik.

<a id="case-buttons"></a>
### Skrzynia jako przycisk-hologram lub NPC

Skrzynia nie potrzebuje bloku: jej menu otwiera przycisk-hologram, handlarz albo NPC innego pluginu. Osobna skrzynia za dolary i osobna za rubiny to po prostu dwa szablony:

```text
/ibholo create case-dollars button case:common      # przycisk skrzyni za dolary
/ibholo create case-donate button case:donate       # przycisk skrzyni donate
/ibtrader create casedollars villager               # NPC, który otwiera skrzynię za dolary
/ibtrader set casedollars action case:common
/ibtrader create casedonate villager                # NPC, który otwiera skrzynię donate
/ibtrader set casedonate action case:donate
/ibe open <gracz> case:donate                       # dla NPC innych pluginów (Citizens, ZNPCs…)
```

Przycisk i NPC pokazują nazwę swojej skrzyni („Zwykła skrzynia”, „Skrzynia donate”) w języku serwera; własną nazwę ustawia `/ibholo set <nazwa> title …` lub `/ibtrader set <id> name …`. Pieniądze z gry pobierane są z mapy, na której stoi gracz.

<a id="case-editing"></a>
### Edycja skrzyń

- Cała zawartość jest w `cases/cases-templates.yml`, sekcja `cases`: `price` i `currency` (`dollars` lub `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` i lista `rewards`. Potem — `/ibe reload`.
- Nowa skrzynia — skopiuj szablon pod nową nazwą (`vip-case:`), zmień i postaw: `/ibcase create spawn3 vip-case`.
- Dodaj przedmiot z ręki z nazwą i zaklęciami: `/ibcase additem <szablon> <rzadkość> <waga>`; im większa waga, tym częściej wypada — gracze widzą procenty w menu.
- Postawione skrzynie są w `cases/cases.yml` (świat, blok, szablon); `/ibcase delete <id>` usuwa skrzynię, blok zostaje zwykłym blokiem.

<a id="case-own"></a>
### Własna skrzynka

1. Skopiuj dowolny szablon w `cases/cases-templates.yml` (sekcja `cases`) pod nowym id, np. `vip-case:`. Id wpisujesz w komendach i placeholderach; `name` widzą gracze.
2. Ustaw `name`, `icon`, sposób otwierania (`key`, `price` + `currency`, `free-every-hours`) i jeśli chcesz własne `animation`, `effect`, `above`. Potem `/ibe reload`.
3. Spójrz na **dowolny blok** w zasięgu 6 bloków — skrzynię, shulkera, beczkę, latarnię, blok-posąg — i wpisz `/ibcase create vipspawn vip-case`.
4. Weź do ręki **dowolny przedmiot** — zaklęty, przemianowany, z opisem, ulepszony — i wpisz `/ibcase additem vip-case epic 5`. Przedmiot zapisuje się w całości; powtórz dla każdej nagrody. Pieniądze, rangi, klucze, totemy i komendy dopisujesz w `rewards` ręcznie. Albo komendą `/ibcase addprize`, zobacz [przykład](#case-maps).
5. Klucze: `/ibcase givekey <gracz> vip-case 1 item`, w sklepie — `ibcase givekey %player% vip-case 1 item`. Placeholdery używają tego samego id: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Albo zbuduj całą skrzynkę w grze, bez otwierania pliku — wszystko od razu zapisuje się w `cases/cases-templates.yml`, bez przeładowania:

```text
/ibcase template create vip-case                                                               # pusta skrzynka
/ibcase template create vip-case donate                                                        # kopia donate
/ibcase template set vip-case name &d&lVIP case                                                # to, co widzą gracze
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # ikona, cena, klucz, animacja, cząsteczki...
/ibcase template set vip-case animation default                                                # wróć do wartości z cases/cases-settings.yml
/ibcase template info vip-case                                                                 # ustawienia i ponumerowane nagrody
/ibcase template removeitem vip-case 3                                                         # usuń nagrodę nr 3 (admini widzą numery także w menu skrzynki)
/ibcase template delete vip-case                                                               # usuń (tylko gdy nie stoi na żadnym bloku)
```

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  vip-case:                      # id: litery, cyfry, - i _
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

Nazwy `items` i `total` należą do placeholderów: komenda ich nie przyjmie, a skrzynka tak nazwana ręcznie w pliku przy starcie zmieni nazwę na `items1` / `total1` (postawione skrzynki pójdą za nią). Jedną skrzynkę można postawić na kilku blokach: `/ibcase create vipspawn2 vip-case`. Pustej skrzynki nie da się otworzyć, dopóki nie ma nagród.

<a id="case-maps"></a>
### Jedna skrzynia, własne nagrody na każdej mapie (1.5.0)

Skrzynia i klucz są wszędzie takie same, ale każda mapa może mieć własne nagrody. Gracz kupuje jeden klucz donacyjny i sam decyduje, gdzie go użyć: na Survival wypadnie jedno, na Anarchy drugie. Drugi szablon nie jest potrzebny. Robią to tylko admini z `ibeconomy.case.admin` (domyślnie operatorzy).

**Skopiuj i wypróbuj.** Najpierw na Survival:

```text
/ibcase template map donate here empty               # wejdź na Survival i daj jej własną listę, na razie pustą
/ibcase addprize donate common 40 money 5000         # pieniądze mapy
/ibcase addprize donate common 25 item DIAMOND:16    # przedmiot
/ibcase addprize donate rare 15 money 50 rubies      # rubiny
/ibcase addprize donate rare 10 rank vip 7d          # ranga na 7 dni
/ibcase addprize donate epic 6 totem keeper 7        # magiczny totem na 7 dni
/ibcase addprize donate epic 3 key legendary 1       # klucz do innej skrzyni
/ibcase create survival1 donate                      # spójrz na skrzynię: stanie się skrzynią z nagrodami (już stoi — pomiń)
```

Potem na Anarchy:

```text
/ibcase template map donate here empty               # wejdź na Anarchy — ta sama skrzynia, inne nagrody
/ibcase addprize donate common 40 money 2000
/ibcase addprize donate common 25 item GOLDEN_APPLE:8
/ibcase addprize donate rare 15 xp 30                # poziomy XP
/ibcase addprize donate rare 10 item TOTEM_OF_UNDYING
/ibcase addprize donate epic 6 item NETHERITE_INGOT:2
/ibcase addprize donate epic 3 money 100 rubies
/ibcase addprize donate legendary 1 command give %player% elytra 1 | &dElytra # komenda konsoli, po | nazwa w menu
/ibcase create anarchy1 donate
```

Sprawdź:

```text
/ibcase givekey Steve donate 2                       # daj sobie dwa klucze i otwórz obie skrzynie
```

- Gdy mapa ma własną listę, komendy zmieniają listę **mapy, na której stoisz**. Mapę można podać wprost: dopisz na końcu `@anarchy`, `@here` (ta mapa) albo `@all` (wspólne nagrody). Dzięki temu wszystko ustawisz też z huba.
- `/ibcase template map donate here copy` — zacznij od kopii wspólnych nagród zamiast pustej listy; `reset` — usuń listę mapy, znów wspólne nagrody.
- `/ibcase template info donate` — ponumerowane nagrody tej mapy; `/ibcase template removeitem donate 3` — usuń nagrodę 3; `/ibcase additem donate epic 5` — dodaj przedmiot z ręki z nazwą i zaklęciami.
- Mapy bez własnej listy (lub gdy jest pusta) używają wspólnych nagród z `rewards`.
- Cena, klucz, wygląd, gwarancja i limit dzienny są wspólne dla wszystkich map. Skrzynia w hubie postawiona dla mapy (`/ibcase create hub1 donate anarchy`) daje nagrody tej mapy, a przedmioty przychodzą, gdy gracz na nią wejdzie.
- Zmiany działają od razu, bez przeładowania.

**To samo w pliku** `cases/cases-templates.yml`. Komendy zapisują dokładnie to, możesz też edytować ręcznie, potem `/ibe reload`:

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  donate:
    maps:
      survival:
        rewards:
          - {rarity: common, weight: 40, money: 5000, currency: dollars}
          - {rarity: rare, weight: 15, money: 50, currency: rubies}
          - {rarity: rare, weight: 10, rank: vip, time: 7d}
      anarchy:
        rewards:
          - {rarity: common, weight: 25, item: "GOLDEN_APPLE:8"}
          - {rarity: epic, weight: 6, item: "NETHERITE_INGOT:2"}
    rewards:             # dla map, których nie ma w maps
      - {rarity: common, weight: 25, money: 25, currency: rubies}
```

Przy aktualizacji każda skrzynia raz dostaje linię `maps: {}`. Puste oznacza wspólne nagrody wszędzie, jak dotąd; twoje nagrody i ceny się nie zmieniają, stary plik zostaje jako `cases-templates.yml.before-1.5.0`.

<a id="case-prize-types"></a>
### Co można włożyć do skrzyni

Każda skrzynia — za dolary czy za rubiny — może zawierać dowolną z tych rzeczy. Jedna linia w `rewards` to jedna nagroda; `weight` to jej szansa, `rarity` — kolor i ogłoszenie:

```yaml
rewards:
  - {rarity: common, weight: 30, item: "DIAMOND:3"}                # przedmiot (albo z ręki: /ibcase additem)
  - {rarity: common, weight: 25, money: 1000, currency: dollars}   # pieniądze dowolnej waluty
  - {rarity: rare, weight: 10, rank: vip, time: 7d}                # ranga na 7 dni (bez time — na zawsze)
  - {rarity: epic, weight: 5, key: donate, amount: 1}              # klucz do innej skrzyni
  - {rarity: epic, weight: 5, totem: luck, days: 3}                # magiczny totem na 3 dni
  - {rarity: rare, weight: 8, xp: 15}                              # poziomy doświadczenia
  - {rarity: legendary, weight: 1, name: "&bFly 3d", icon: FEATHER, commands: ["lp user %player% permission settemp essentials.fly true 3d"]}
    # dowolne komendy konsoli z własną nazwą i ikoną
  - {rarity: epic, weight: 3, rank: vip, time: 3d, money: 1000, currency: dollars}
    # kilka rzeczy w jednej nagrodzie
```

Własne magiczne totemy dodaj w sekcji `totems` (`effects`, `sell-bonus`, `keep-inventory`, `days`), własne rangi — w `ranks` (`weight`, `give`, `give-forever`).

<a id="case-keys"></a>
### Klucze

- **Wirtualne** klucze są w bazie danych: nie zgubisz ich i nikt ich nie ukradnie. **Klucze-przedmioty** można dać, sprzedać i schować do skrzyni; nie da się ich postawić ani podrobić.
- `/ibcase keys` — twoje klucze, `/ibcase history` — ostatnie nagrody. PPM na skrzynię z jej kluczem w ręce otwiera ją od razu.
- **Sklep z dotacjami sprzedaje klucze-przedmioty** do każdej skrzynki z kluczem: `ibcase givekey %player% <szablon> 1 item` w `shops/shop.yml`. Nazwa klucza i teksty sklepu są w języku gracza (`{key:donate}`, `{t:shop-price}`). Bez `item` komenda daje klucz wirtualny — wygodne dla adminów, nagród za topkę, kodów promocyjnych i doładowań na stronie.
- Klucz wylosowany ze skrzynki jest **wirtualny**: czat pisze „wirtualny klucz” i podpowiada, gdzie go szukać (`/ibcase keys`, menu skrzynki).
- Przycisk, hologram lub NPC otwiera menu skrzyni: `/ibholo set <nazwa> click case:donate`, `/ibe open <gracz> case:donate`.

<a id="case-prizes"></a>
### Nagrody, rangi i uczciwość

- Nagroda to przedmiot (zapisany z ręki z nazwą i zaklęciami), pieniądze dowolnej waluty, ranga na czas (`{rank: vip, time: 7d}`), klucz do innej skrzyni, magiczny totem, poziomy doświadczenia albo dowolne komendy.
- Rangi to grupy LuckPerms w `cases/cases-templates.yml` (`ranks`): Vip, Vip+, Premium, Deluxe, Legend, Ultra z wagami 30–55. Zmień ich nazwy i dodaj własne; ranga na czas używa `parent addtemp ... accumulate`, więc przedłuża tę, którą gracz już ma.
- Jeśli wypadnie ranga **niższa** od tej, którą gracz ma, nagroda jest losowana ponownie (`lower-rank: reroll`, domyślnie). Z `lower-rank: compensate` gracz dostaje zwrot wydanego — klucz albo pieniądze — i może otworzyć jeszcze raz.
- Od 1.3.6 tak samo z rangą, którą gracz **już ma**: nie wypada drugi raz. W menu skrzyni przy takiej randze jest „✔ Już to masz” (albo „✔ Masz wyższą rangę”) i „Zamiast niej wypadnie inna nagroda” (z `compensate` — zwrot klucza lub pieniędzy).
- Gwarancja (`pity`): po N otwarciach z rzędu bez epickiej nagrody następna jest epicka lub lepsza. `daily-limit` — otwarć dziennie, `free-every-hours` — darmowe otwarcie.
- Nagroda jest zapisywana przed animacją: jeśli gracz wyjdzie albo serwer się zatrzyma, dostanie ją przy następnym wejściu.

<a id="totems"></a>
### Totemy

Zwykły **totem nieśmiertelności** to prosta nagroda. **Magiczne totemy** działają, gdy są w drugiej ręce, i znikają po upływie swoich dni (`totems` w `cases/cases-templates.yml`):

| Totem | Działanie |
|---|---|
| `luck` | Szczęście i **+20% pieniędzy** za `/sell` |
| `miner` | Pośpiech II |
| `night` | Noktowizja |
| `speed` | Szybkość II i zwiększony skok |
| `keeper` | wystarczy w ekwipunku: po śmierci rzeczy i doświadczenie zostają, totem pęka |

Totemów nie da się rzucić ani postawić. Daj ręcznie: `/ibcase givetotem <gracz> luck 3`.

Postawione skrzynie zapisują się w `cases/cases.yml`, zawartość i ceny — w `cases/cases-templates.yml`. → [Ustawienia](CONFIG.pl.md#cases) · [Teksty szablonów](#template-texts)

---

<a id="casino"></a>
## 17. Kasyno

Dziewięć gier w jednym menu: `/casino` otwiera okno z ładną ikoną każdej gry — kliknięcie otwiera grę. Kasyno jest **domyślnie włączone** (`casino.enabled: true`): to hazard, wyłącz je (`false`), jeśli twoje zasady na to nie pozwalają. Każdą grę można wyłączyć osobno, każda ma swoją komendę, aliasy, walutę, limity stawek i przyciski szybkich stawek.

<a id="casino-games"></a>
### Gry

| Gra | Komenda | Przeciwko | Jak grać |
|---|---|---|---|
| **Rzut monetą** | `/coinflip` (`/cf`) | graczom | Tablica otwartych zakładów: `/cf 1000 heads` wystawia zakład, każdy może go przyjąć w `/cf`. Bezpośrednie wyzwanie: `/cf <gracz> <kwota>`, drugi dostaje **[Przyjmij] [Odrzuć]**. 50/50, moneta kręci się w menu. |
| **Jackpot** | `/jackpot` (`/jp`) | graczom | Wszyscy wpłacają do wspólnej puli swojej mapy. Gdy dołącza drugi gracz, rusza licznik (`duration-seconds`, 60). Szansa = udział w puli: 750 z 1000 — 75%. Zwycięzcę wybiera koło z głów. |
| **Kamień, papier, nożyce** | `/rps <gracz> <kwota>` | graczom | Wyzwanie → przyjęcie → obaj wybierają w menu (`pick-seconds`, inaczej losowo). Remis zwraca obie stawki. |
| **Crash** | `/crash` | serwerowi | Zakłady przez `betting-seconds` (10), potem mnożnik rośnie ×1.00, ×1.20, ×2.50… Wypłać przyciskiem lub `/crash cashout`, zanim spadnie. `/crash 1000 2` — automatyczna wypłata przy ×2. |
| **Ruletka** | `/roulette` | serwerowi | Obrót co `round-seconds` (30). 15 pól: 7 czerwonych ×2, 7 czarnych ×2, 1 zielone ×14. Obstawiaj w menu lub `/roulette red 500`. |
| **Miny** | `/mines` | serwerowi | Pole 5×5, od 1 do 24 min (`/mines 500 5`). Każde bezpieczne pole podnosi mnożnik; wypłać w dowolnej chwili. Mina — stawka przepada. Zamknięcie menu wypłaca. |
| **Wieża** | `/tower` | serwerowi | 5 pięter; na każdym jedna płytka to pułapka. Łatwy — 4 płytki, średni — 3, trudny — 2 (szczyt ×32 przed przewagą). Wypłać po dowolnym piętrze. |
| **Automaty** | kliknięcie automatu | serwerowi | Trzy bębny, płacą trzy takie same lub para (tabela wypłat w menu). Automaty stoją na blokach: spójrz na blok, `/slots create <id>`. |
| **Blackjack** | `/blackjack` (`/bj`) | serwerowi | Dobierz, stój, podwój. Krupier dobiera do 17. Wygrana płaci ×2, blackjack 3:2, remis zwraca stawkę. |

Każda komenda bez argumentów otwiera menu gry z przyciskami szybkich stawek (`quick-bets`) i «Własna kwota…» — kwotę wpisuje się na czacie.

<a id="casino-limits"></a>
### Limity, podatek i uczciwość

- **Za jaką mapę.** Stawki i wygrane idą na mapę, na której stoi gracz. Hologram, przycisk, NPC lub automat z mapą gra za tę mapę nawet w hubie: `/ibholo create casino virus`, `/ibholo create jackpot virus`, akcja przycisku lub NPC `casino:crash:virus`, `/slots create lucky1 virus`, `/casino crash virus`. Menu kasyna pokazuje mapę. `casino.disabled-maps: [hub]` zamyka kasyno dla tych map.
- **Gier dziennie.** Każda gra przeciw serwerowi ma `daily-plays: 10` — 10 rund dziennie na gracza. `0` — bez limitu. Gry między graczami mają domyślnie `0`. `ibeconomy.casino.unlimited` znosi limit graczowi lub grupie.
- **Dzienny limit strat.** `casino.daily-loss-limit` — ile gracz może przegrać dziennie we wszystkich grach razem. `0` (domyślnie) — wyłączony.
- **Podatek.** W grach między graczami zwycięzca dostaje pulę minus `fee-percent` (5%); opłata trafia do [skarbca](#treasury) (`treasury.collect.coinflip` dla monety, `treasury.collect.casino` dla jackpota i KPN).
- **Przewaga serwera.** `house-edge` (10%) w crash, minach i wieży; ruletka płaci według `payout-red|black|green`; tabela automatów zwraca ≈ 94,8% w długim okresie (liczba jest w menu). Symbole i wypłaty w `casino.slots.symbols`.
- **Waluty.** Domyślnie tylko główna. Rubiny i inne dodatkowe waluty tylko z `casino.allow-extra-currencies: true` i walutą w `currency` gry.
- **Multikonta.** `block-alts: true` — nie można grać przeciw własnemu drugiemu kontu (to samo IP).
- **Duże wygrane.** Wygrana powyżej `broadcast-win` (10 000) jest ogłaszana na czacie.
- **Bezpieczeństwo.** Stawka jest pobierana przed rundą, wygrana wypłacana od razu. Jeśli serwer stanie w środku rundy, stawka wróci przy następnym wejściu. Pieniądze kasyna są w historii jako `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND` (gracze) i `HOUSE_BET`, `HOUSE_WIN` (serwer).

<a id="casino-slots"></a>
### Automaty do gry

1. Postaw dowolny blok tam, gdzie ma stać automat: dozownik, blok nutowy, zdobiona waza.
2. Spójrz na niego i wpisz `/slots create lucky1`. Gracze klikają prawym przyciskiem i grają.
3. `/slots list` — wszystkie automaty, `/slots delete lucky1` — usunąć. Dopóki automat istnieje, bloku nie da się zniszczyć. Zapis w `casino-slots.yml`.

`play-by-command: true` — gracze otwierają automaty komendą `/slots` wszędzie.

<a id="casino-holograms"></a>
### Hologramy, przyciski i NPC

| Szablon | Pokazuje | Przykład |
|---|---|---|
| `casino` | top 3 zwycięzców: bez mapy — wszystkie mapy, z mapą — ta mapa (`/ibholo create casino virus`); klik — menu kasyna | `/ibholo create casino` |
| `coinflip` | otwarte zakłady i największy; klik — tablica | `/ibholo create coinflip` |
| `jackpot` | pula, gracze i licznik mapy, ostatni zwycięzca; klik — dołącz | `/ibholo create jackpot anarchy` |
| `crash` | mnożnik teraz i ostatnie wyniki; klik — graj | `/ibholo create crash survival` |
| `roulette` | czas do obrotu i ostatnie kolory; klik — obstaw | `/ibholo create roulette survival` |

- **Przycisk do dowolnej gry:** `/ibholo create crashbtn button casino:crash` — tytuł staje się nazwą gry w języku gracza. `casino` bez gry — całe menu.
- **NPC-krupier:** `/ibtrader create dealer croupier` — szablon `croupier` otwiera menu kasyna. Dla jednej gry: `/ibtrader set dealer action casino:blackjack` — krupier dostaje nazwę gry w języku gracza (chyba że nadałeś mu własną nazwę).
- **Inne pluginy** (Citizens, FancyNpcs, menu): `/ibe open %player% casino:roulette`.

<a id="casino-commands"></a>
### Komendy, uprawnienia, placeholdery

| Komenda | Co robi |
|---|---|
| `/casino` · `/casino <gra>` | Menu kasyna · otwórz grę |
| `/casino stats [gracz]` | Rozegrane, wygrane, przegrane, postawione, zysk w każdej grze |
| `/coinflip [<kwota> [heads\|tails]] \| <gracz> <kwota> [strona] \| accept\|deny <gracz> \| cancel \| toggle \| stats` | Rzut monetą; `cancel` — zabierz swoje zakłady, `toggle` — odrzucaj wyzwania |
| `/jackpot [kwota]` · `/rps <gracz> <kwota>` · `accept\|deny <gracz>` | Jackpot, kamień-papier-nożyce |
| `/crash [kwota [auto]] \| cashout` · `/roulette [<red\|black\|green> <kwota>]` | Crash, ruletka |
| `/mines [kwota [miny]]` · `/tower [kwota [easy\|medium\|hard]]` · `/blackjack [kwota]` | Miny, wieża, blackjack |
| `/slots create <id> [mapa]` · `delete <id>` · `list` | Automaty (admin) |

Uprawnienia: `ibeconomy.casino` — menu; `ibeconomy.casino.<gra>` — jedna gra (domyślnie wszystkie `true`; dla monety działa też stare `ibeconomy.coinflip`); `ibeconomy.casino.admin` (op) — `/slots create|delete`; `ibeconomy.casino.unlimited` (nikt) — bez dziennego limitu.

Placeholdery (`<gra>`: `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`):

| Placeholder | Wartość |
|---|---|
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` | Wszystkie gry: rundy, wygrane, przegrane, % wygranych |
| `%ibeco_casino_wagered%` · `%ibeco_casino_profit%` | Wszystkie gry: postawione pieniądze, zysk (może być ujemny) |
| `%ibeco_casino_<gra>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | To samo dla jednej gry |
| `%ibeco_casino_<gra>_plays_left%` | Ile gier zostało dziś (`∞` — bez limitu) |
| `%ibeco_casino_loss_left%` | Ile jeszcze można dziś przegrać (`∞` — bez limitu) |
| `%ibeco_casino_top_<gra\|all>_<n>_name%` · `_value` | Top według zysku, miejsce `n` |
| `%ibeco_casino_top_map_<mapa\|all>_<n>_name%` · `_value` | Top jednej mapy według zysku (wszystkie gry); `all` — wszystkie mapy |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Otwarte zakłady na tablicy, największy |
| `%ibeco_jackpot_pot[_<mapa>]%` · `_players` · `_left` · `_chance` | Jackpot mapy (lub twojej): pula, gracze, sekundy, twoja szansa % |
| `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Ostatni zwycięzca i pula |
| `%ibeco_crash_multiplier[_<mapa>]%` · `_state` · `_players` · `_left` | Crash: mnożnik, stan, gracze, sekundy do startu |
| `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: ostatnie wyniki, ostatni punkt spadku |
| `%ibeco_roulette_left[_<mapa>]%` · `_players` | Ruletka: sekundy do obrotu, gracze |
| `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Ruletka: ostatnie liczby, ostatnia liczba i kolor |

Placeholdery pieniędzy przyjmują `_formatted` i `_short`. → [Ustawienia](CONFIG.pl.md#casino)

> [!NOTE]
> **Przejście z 1.3.2.** Stara sekcja `coinflip:` jest przy pierwszym starcie przenoszona do `casino.coinflip` (komenda, waluta, limity, opłata, aliasy). Jeśli moneta była włączona, kasyno włącza się tylko z monetą; resztę gier włącz sam.

<a id="auction"></a>
## 18. Aukcja i poczta

`/ah` (też `/auction`) — rynek graczy, jak GlobalMarketPlus, ale **każda mapa ma własną aukcję**: oferty z Anarchii sprzedają się za pieniądze Anarchii i tylko na Anarchii, podatek idzie do [skarbca](#treasury) tej mapy. W hubie (`auction.disabled-maps: [hub]`) aukcja się nie otwiera — gracz widzi, na których mapach działa.

<p align="center"><a href="images/gallery/1.4.0-auction.png"><img src="images/gallery/1.4.0-auction.png" width="720"></a><br><sub>Aukcja mapy: kategorie, sortowanie, moje oferty, poczta</sub></p>

<a id="auction-selling"></a>
### Sprzedaż

Weź przedmiot do ręki i napisz:

| Komenda | Co się dzieje |
|---|---|
| `/ah sell 500` | Przedmiot wystawiony za 500 pierwszej waluty z `currencies` (dolary) na `duration-hours` (48 h). |
| `/ah sell 500 32` | Tylko 32 sztuki ze stosu w ręce. |
| `/dmarket sell 40` · `/dmarket sell 40 16` | [Wystaw przedmiot z ręki za rubiny](#donation-market) |
| `/ah bid 1000` | Licytacja: cena startowa 1000, trwa `bid-duration-hours` (24 h). |

- **Cena** — od `price-limits.<waluta>.min` do `max` (`0` — bez limitu).
- **Opłata za wystawienie** `listing-fee-percent` (domyślnie 0) płacona przy wystawieniu i zmianie ceny; idzie do skarbca.
- **Podatek** pobierany z pieniędzy sprzedawcy według [drabiny rang](#auction-ranks).
- **Zakazane przedmioty** — `blacklist` (bedrock, bariery, bloki poleceń, spawnery itd.). Nie można ich też wysłać pocztą.
- **Duże oferty na czacie:** `announce: true` i `announce-from: 1000` — oferta od 1000 jest ogłaszana na swojej mapie.

<a id="auction-buying"></a>
### Kupno i licytacja

`/ah` otwiera rynek mapy, na której stoisz. Oferty są pośrodku, przyciski dookoła:

| Gdzie | Przycisk | Co robi |
|---|---|---|
| u góry z lewej | książka | Jak to działa, twój podatek i limit |
| u góry pośrodku | kategoria · sortowanie · szukaj | Kategoria: wszystko, bloki, narzędzia, broń, zbroja, jedzenie, mikstury, zaklęte, inne (klik — następna, PPM — wstecz). Sortowanie: najnowsze, najtańsze, najdroższe, kończą się. Szukaj — napisz część nazwy na czacie; PPM — wyczyść. |
| u góry z prawej | bariera | Zamknij |
| na dole | strzałki | Strony; Shift+klik — pierwsza lub ostatnia |
| na dole | twoja głowa | Moje oferty |
| na dole pośrodku | papier | Strona i liczba ofert; klik — odśwież |
| na dole | wagonik | Poczta (wagonik ze skrzynią i zielona ramka, gdy coś czeka) |

- **Stała cena:** klik na ofertę → potwierdź → pieniądze pobrane, przedmiot w ekwipunku (gdy pełny — w poczcie). Sprzedawca od razu dostaje pieniądze minus podatek, nawet offline.
- **Licytacja:** klik na ofertę z licytacją — menu proponuje kolejną ofertę (`bid-step-percent`, o 5% więcej); PPM — własna oferta na czacie. Pieniądze oferty są wstrzymane; gdy ktoś cię przebije, wracają od razu z wiadomością.
- **Anti-snipe:** oferta w ostatnich `anti-snipe-seconds` (60) przedłuża licytację o ten czas.
- **Koniec licytacji:** zwycięzca dostaje przedmiot do poczty tej mapy, sprzedawca pieniądze minus podatek. Brak ofert — przedmiot wraca do poczty sprzedawcy.
- `/ah player <nick>` — oferty jednego gracza, `/ah search <tekst>` — szukanie po nazwie.

<a id="auction-my"></a>
### Moje oferty

`/ah my` (lub przycisk z głową) — wszystkie twoje oferty na wszystkich mapach. Klik — zdejmij ofertę (przedmiot trafi do poczty), Shift+klik — nowa cena (tylko stała cena). Oferty z licytacją nie można zdjąć ani przecenić.

<a id="auction-ranks"></a>
### Limity i podatek według rangi

`limits` (ile ofert naraz) i `tax` (%) to drabiny uprawnień. Działa każde uprawnienie i grupa, nie tylko domyślne: gracz z kilkoma dostaje **najwyższy** limit i **najniższy** podatek; `default` — dla wszystkich innych.

```yaml
# plugins/IBEconomy/shops/auction.yml
auction:
  limits:
    default: 5
    "group.vip": 7
    "group.vipplus": 9
    "group.premium": 11
    "group.deluxe": 13
    "group.legend": 16
    "group.ultra": 20
    "group.mycustom": 30     # twoja własna grupa
  tax:
    default: 5
    "group.vip": 4
    "group.legend": 2
    "group.ultra": 1
```

Klucze z kropką pisze się w cudzysłowie. `group.<nazwa>` to uprawnienie grupy LuckPerms; pasuje też każde inne uprawnienie (`"myserver.trader": 10`).

<a id="mail"></a>
### Poczta i paczki

`/ibmail` (też `/mail`, `/parcels`) — skrzynka pocztowa. Trafiają tu zakupy, które się nie zmieściły, zdjęte i wygasłe oferty, wygrane licytacje i paczki. Każdy przedmiot należy do mapy: odebrać go można tylko tam (w hubie widać, gdzie czeka). Klik — weź, lejek — weź wszystko, notkę PPM wyrzuca. Po wejściu gracz widzi, ile przedmiotów czeka.

`/ibmail send <gracz> [notka]` — wyślij przedmiot z ręki graczowi (także offline) na mapie, na której stoisz. `parcels: false` wyłącza paczki.

<a id="auction-admin"></a>
### Admin, hologramy i NPC

| Komenda | Co robi |
|---|---|
| `/ah admin list [gracz]` | Oferty (z numerami) |
| `/ah admin remove <id>` | Zdejmij ofertę: przedmiot wraca do poczty sprzedawcy, oferty licytacji są zwracane |
| `/ah admin clear <gracz>` | Zdejmij wszystkie oferty gracza |

- **Hologram:** `/ibholo create auction` — oferty na mapie, twoje oferty i limit, poczta; klik — `/ah`.
- **Przycisk / NPC / inne pluginy:** akcja `auction` (rynek) lub `mail` (poczta): `/ibholo create button auction`, `/ibtrader set <id> action auction`, `/ibe open %player% mail`.
- Oferty i poczta są w `auction-data.yml`; pieniądze trafiają do historii jako `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`.

Uprawnienia: `ibeconomy.auction` (wszyscy) — `/ah` i `/ibmail`; `ibeconomy.auction.admin` (op) — `/ah admin`.

| Placeholder | Wartość |
|---|---|
| `%ibeco_auction_lots%` | Twoje oferty teraz |
| `%ibeco_auction_limit%` | Twój limit ofert |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Przedmioty w poczcie · `true`/`false` |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Oferty na twojej mapie · na wszystkich mapach |

**Aukcja innej mapy z huba.** `/ah anarchy`, hologram `/ibholo create auction anarchy`, akcja przycisku lub NPC `auction:anarchy` otwierają aukcję Anarchii z każdego miejsca: oglądać, kupować i licytować za pieniądze Anarchii; zakupy trafiają do poczty Anarchii. Wystawiać można tylko na samej mapie. W hubie `/ah` pokazuje przyciski map na czacie. Hologram z mapą pokazuje jej oferty (`%ibeco_auction_total_anarchy%`), bez mapy — wszystkie.

**Hologram najlepszych sprzedawców:** `/ibholo create auction-top anarchy` — najlepsi sprzedawcy Anarchii w tym miesiącu (sprzedane oferty), klik — aukcja Anarchii. We własnych szablonach: `{stats:auction-month:5}` lub `{stats:auction-all:10}` (od zawsze).

→ [Ustawienia](CONFIG.pl.md#auction)

<a id="quests"></a>
## 19. Zadania

> [!TIP]
> **Prościej myszką (1.5.7):** `/ibe editor` → „Zadania, prace, nagrody” → Zadania. [Krok po kroku](#editor-rewards).

`/quests` (też `/tasks`) — każdego dnia gracz dostaje `daily-count` (3) zadań i co tydzień `weekly-count` (2) z puli w `game/quests.yml`. Każdy gracz ma własny zestaw; nie zmienia się przez cały dzień lub tydzień. Wykonane zadanie płaci od razu: pieniądze na mapie, gdzie je wykonano, komendy i XP przepustki sezonowej.

| Typ | Co się liczy | `filter` |
|---|---|---|
| `sell-money` | pieniądze zarobione `/sell` | — |
| `sell-items` | przedmioty sprzedane `/sell` | — |
| `mine` | wykopana ruda (bloki, za które się płaci) | materiał, np. `DIAMOND` (każda ruda diamentu) |
| `kill` | zabite moby (za które się płaci) | mob, np. `ZOMBIE` |
| `case-open` | otwarte skrzynki | id skrzynki |
| `auction-sell` · `auction-buy` | sprzedane · kupione na aukcji | — |
| `casino-play` · `casino-win` | rundy w kasynie zagrane · wygrane | gra: `crash`, `mines`… |
| `daily` | odebrana dzienna nagroda | — |
| `chop` · `auction-lot` · `helper` · `job-join` · `clan-join` · `privat-place` · `shop-buy` · `kit` · `menu` · `bank` · `pay` · `order` · `realty` · `map-visit` (1.5.7) | [Co zrobić](#newbie-path) | — |

```yaml
# plugins/IBEconomy/game/quests.yml
quests:
  daily-count: 3
  weekly-count: 2
  disabled-maps: [hub]
  pool:
    diamonds-daily:
      period: daily          # daily | weekly
      type: mine
      filter: DIAMOND
      target: 8
      name: "Wykop 8 diamentów"  # lub {t:klucz} z lang
      icon: DIAMOND
      maps: [anarchy, survival] # pusto — każda mapa
      reward:
        money: 400            # na mapie, gdzie wykonano
        currency: ""          # "" — quests.currency lub główna
        xp: 25                # XP przepustki sezonowej
        commands: ["ibcase givekey %player% rare 1"]
```

- Zadania nie liczą się na `disabled-maps` (hub) ani poza swoimi `maps`.
- Menu pokazuje paski postępu, nagrody i kiedy przyjdą nowe zadania; przycisk z gwiazdą otwiera [przepustkę sezonową](#season-pass).
- Hologram `/ibholo create quests`, akcja przycisku lub NPC `quests`.
- Pieniądze trafiają do historii jako `QUEST`. Uprawnienie `ibeconomy.quests` (wszyscy).

| Placeholder | Wartość |
|---|---|
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` | Dzienne wykonane · dane |
| `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Tygodniowe wykonane · dane |

**Każda mapa ma własne zadania.** Gracz ma osobny zestaw i postęp na każdej mapie: zadania Anarchii liczą się tylko na Anarchii, pieniądze — na Anarchii. `quests.maps` — mapy z zadaniami (pusto — wszystkie), `disabled-maps` — bez nich (hub). Zadanie z `maps:` jest dawane tylko na tych mapach. `/quests anarchy`, hologram `/ibholo create quests anarchy` lub akcja `quests:anarchy` otwierają zadania mapy z huba; w hubie `/quests` proponuje przyciski map. Placeholdery przyjmują mapę na końcu: `%ibeco_quests_daily_done_anarchy%`, `%ibeco_quests_map%` — nazwa mapy.

**Hologram najlepszych w zadaniach:** `/ibholo create quests-top anarchy` — kto wykonał najwięcej zadań Anarchii w tym miesiącu, klik — zadania Anarchii. We własnych szablonach: `{stats:quests-month:5}` lub `{stats:quests-all:10}` (od zawsze). Bez mapy hologram pokazuje mapę, na której stoi.

→ [Ustawienia](CONFIG.pl.md#quests)

<a id="season-pass"></a>
## 20. Przepustka sezonowa

`/pass` (też `/battlepass`) — XP za zadania podnosi poziom przepustki: co `xp-per-level` (100) XP jeden poziom. Każdy poziom ma dwie nagrody: **darmową** dla wszystkich i **premium** dla graczy z `premium-permission` (`group.vip` — VIP i każda ranga, która to dziedziczy). Sezon trwa miesiąc (`reset: monthly`, też `weekly` lub `never`); potem XP i odebrane nagrody zaczynają się od nowa.

**Jak gracz podnosi przepustkę, krok po kroku:**
1. Wykonuje zadania na mapie (`/quests`): każde daje XP przepustki (`reward.xp`), wydarzenie z `quest-xp-multiplier` daje więcej.
2. Co `xp-per-level` XP — nowy poziom; menu i hologram pokazują poziom i XP.
3. Otwiera `/pass` (lub gwiazdę w menu zadań) i klika osiągniętą nagrodę. Darmowa jest dla wszystkich, premium tylko z `premium-permission`: inni widzą ją zablokowaną i mogą odebrać później, po kupnie rangi, dopóki trwa sezon.
4. Każdą nagrodę odbiera się raz na sezon. W nowym sezonie XP i odebrane nagrody liczą się od nowa.

```yaml
# plugins/IBEconomy/game/pass.yml
pass:
  reset: monthly
  xp-per-level: 100
  premium-permission: "group.vip"
  premium-name: "VIP"
  levels:
    1:
      free: {money: 200}
      premium: {money: 10, currency: rubies, icon: EMERALD}
    5:
      free: {commands: ["ibcase givekey %player% rare 1"], text: "{key:rare}", icon: TRIPWIRE_HOOK}
      premium: {commands: ["ibcase givekey %player% rare 2"], text: "2 × {key:rare}", icon: TRIPWIRE_HOOK}
```

- Nagroda: `money` + `currency` (`""` — główna), `commands` (konsola, `%player%`), `text` (jak pokazać w menu, działają `{t:klucz}` i `{key:<skrzynka>}`), `icon`.
- Nagrody odbiera się kliknięciem w menu. Gdzie trafiają pieniądze, zależy od `pass.mode` (niżej).
- `/pass addxp <gracz> <xp>` — daj XP (admin; np. z produktu sklepu lub pluginu głosowań).
- Hologram `/ibholo create pass`, akcja przycisku lub NPC `pass`. Pieniądze trafiają do historii jako `PASS`.

Uprawnienia: `ibeconomy.pass` (wszyscy), `ibeconomy.pass.admin` (op).

| Placeholder | Wartość |
|---|---|
| `%ibeco_pass_level%` · `%ibeco_pass_max%` | Poziom · ostatni poziom |
| `%ibeco_pass_xp%` | XP w sezonie |
| `%ibeco_pass_season%` | Sezon (`2026-12`) |

**Na każdej mapie lub jedna na serwer** (`pass.mode`):

- `per-map` (domyślnie) — każda mapa z `pass.maps` (pusto — wszystkie oprócz `disabled-maps`) ma własną przepustkę: własne XP (tylko z zadań tej mapy), własne odebrane nagrody, pieniądze tej mapy. Tylko na Anarchii — `maps: [anarchy]`. Własne nagrody dla mapy: `map-levels.anarchy.<poziom>.free/premium` (inaczej wspólne `levels`).
- `server` — jedna przepustka: XP z zadań na dowolnej mapie; pieniądze idą na mapę, gdzie gracz kliknie nagrodę, w hubie wybiera mapę przyciskiem na czacie.

`/pass anarchy`, hologram `/ibholo create pass anarchy` lub akcja `pass:anarchy` otwierają przepustkę mapy z huba. `/pass addxp <gracz> <xp> [mapa]` — bez mapy obecna mapa gracza. Placeholdery przyjmują mapę na końcu: `%ibeco_pass_level_anarchy%`, `%ibeco_pass_map%`.

<p align="center"><a href="images/gallery/1.4.0-quests-pass-events.png"><img src="images/gallery/1.4.0-quests-pass-events.png" width="720"></a><br><sub>Zadania i przepustka sezonowa mapy · lista wydarzeń w menu i na czacie</sub></p>

→ [Ustawienia](CONFIG.pl.md#season-pass)

<a id="economy-events"></a>
## 21. Wydarzenia ekonomiczne

Wydarzenia według harmonogramu: w wybrane dni i godziny działają mnożniki. Początek i koniec ogłaszane są na czacie. Przykłady w `economy/economy-events.yml` są wyłączone — włącz potrzebne.

| Ustawienie wydarzenia | Co robi |
|---|---|
| `days` | `[SAT, SUN]`, `[FRI]`… pusto — codziennie |
| `from` · `to` | `"18:00"` · `"22:00"` (czas serwera; `"22:00"`–`"02:00"` przechodzi przez północ) |
| `earnings-multiplier` | pieniądze za moby i rudę ×N |
| `sell-multiplier` | ceny `/sell` ×N |
| `quest-xp-multiplier` | XP przepustki za zadania ×N |
| `shop-discount` | zniżka % w sklepie donacji (liczy się największa zniżka gracza) |
| `casino-edge-minus` | przewaga kasyna mniejsza o tyle % („szczęśliwa godzina") |
| `maps` | tylko te mapy; pusto — wszystkie |

```yaml
# plugins/IBEconomy/economy/economy-events.yml
economy-events:
  list:
    double-weekend:
      enabled: true
      name: "Podwójny weekend"
      days: [SAT, SUN]
      from: "00:00"
      to: "23:59"
      earnings-multiplier: 2
      quest-xp-multiplier: 2
    friday-sale:
      enabled: true
      name: "Piątkowa wyprzedaż"
      days: [FRI]
      from: "18:00"
      to: "22:00"
      shop-discount: 20
```

Hologram `/ibholo create eco-event` — trwające wydarzenie i jego czas albo następne.

| Placeholder | Wartość |
|---|---|
| `%ibeco_event_active%` · `%ibeco_event_on%` | Trwające wydarzenie (pusto, gdy brak) · `true`/`false` |
| `%ibeco_event_left%` | Czas do końca |
| `%ibeco_event_next%` · `%ibeco_event_next_in%` | Następne wydarzenie · czas do niego |

**Lista wydarzeń:** `/events` (`/ecoevents`, uprawnienie `ibeconomy.events`), klik w hologram `eco-event` lub akcja `events` pokazują wszystkie wydarzenia: które trwa i ile zostało, dni, godziny, mapy i bonusy. `economy-events.click: chat` — na czacie, `menu` — menu z ikonami.

<p align="center"><a href="images/gallery/1.4.0-holograms.png"><img src="images/gallery/1.4.0-holograms.png" width="720"></a><br><sub>Hologramy: aukcja dwóch map, przepustka sezonowa, zadania, wydarzenie ekonomiczne, najlepsi w zadaniach i sprzedawcy miesiąca</sub></p>

→ [Ustawienia](CONFIG.pl.md#economy-events)

<a id="main-menu"></a>
## 22. Menu główne

`/ibmenu` otwiera wszystkie funkcje w jednym oknie: bank, lokaty, przelew, historia, sklep, aukcja, zadania, przepustka sezonowa, kasyno, top, nagroda dzienna, poczta, nieruchomości, wymiana, nagrody za głowę, loteria. Na górze saldo i mapa; przyciski wyłączonych funkcji są ukryte. Też w menu: ubezpieczenie, wspólne konta, cele, /sell, wydarzenia, pieniądze między mapami, polecenia, nagrody topu, galeria sław.

<p align="center"><a href="images/gallery/1.5.2-ibmenu.png"><img src="images/gallery/1.5.2-ibmenu.png" alt="Menu /ibmenu, obie strony" width="800"></a><br><sub>Menu <code>/ibmenu</code>, obie strony</sub></p>

**Co widzą gracze**
- **Serwer i klient 1.21.6 lub nowsze** — prawdziwe okno Minecrafta (dialog) z przyciskami w kolumnach. **Przelej pieniądze** otwiera formularz z polami „Nick gracza” i „Kwota” oraz przyciskiem **Potwierdź**. Paczka zasobów nie jest potrzebna.
- **Pozostali** — serwer poniżej 1.21.6, stary klient przez ViaVersion, gracz Bedrock — dostają menu-skrzynię z tymi samymi przyciskami. Przycisk z polami wstawia komendę do linii czatu.
- Działa na Paper, Purpur, Folia, Spigot i hybrydach (Youer, Mohist, Arclight): okno otwiera waniliowa komenda `/dialog`.

**Okna funkcji.** Na 1.21.6+ przyciski też otwierają okna: **bank** (poziom, oszczędności, odsetki, wpłać / wypłać z polem kwoty, wszystko, podnieś poziom), **lokaty** (plany, otwórz — plan z listy i kwota, zamknij), **wymiana** (para z listy i kwota), **loteria**, **ubezpieczenie**, **nagrody za głowę**, **wspólne konta**, **cele**, **nagroda dzienna**, **top**. `/bank` też otwiera okno banku. Ekrany z przedmiotami zostają skrzyniami. `menu.dialog-screens: false` — stare menu.

**Sekcja admina** — `/ibmenu admin` lub przycisk **Zarządzanie** na dole (uprawnienie `ibeconomy.menu.admin`, OP mają): gracze, daj / zabierz / ustaw pieniądze (formularz), historia gracza, skarbiec, hologramy, handlarze, kopia zapasowa, aktualizacje, przeładowanie. Każdy przycisk wymaga też własnego uprawnienia.

**Przycisk „Wstecz” (1.5.4).** Na dole każdego okna jest jeden przycisk: krok po kroku do poprzedniego okna. Otwarte komendą lub przez NPC — do menu głównego tej mapy, a gdy go brak, do menu ekonomii. Z okien admina — do działu admina. Wyłączyć: `menu.home-button: false`.

**Kolejność przycisków i strony (1.4.5).** Nie ma numerów pól: przyciski idą w kolejności `menu.buttons` (i `menu.admin.buttons`), ukryte nie zajmują miejsca. Chcesz swój przycisk jako trzeci? Wpisz go jako trzeci na liście. Okno dialogowe pokazuje wszystkie przyciski i przewija się. Skrzynia pokazuje 28 przycisków na stronę (4 rzędy po 7); gdy jest ich więcej, pojawiają się strony: „← Poprzednia strona” w lewym dolnym rogu, „Następna strona →” w prawym dolnym, numer strony w tytule. Przy 28 lub mniej strzałek nie ma. Przykład: 25 standardowych + 5 własnych = 30 → na stronie 1 jest 28, na stronie 2 są 2.

**Przyciski admina i uprawnienia.** Najpierw potrzebne jest `ibeconomy.menu.admin` (bez niego nie ma przycisku **Zarządzanie** i `/ibmenu admin` się nie otworzy), potem każdy przycisk ma swoje uprawnienie — brak uprawnienia, brak przycisku. `ibeconomy.admin` zawiera wszystkie (jak OP).

| Przycisk | Uprawnienie |
|---|---|
| Gracze, Kopia zapasowa, Sprawdź aktualizacje, Przeładuj config | `ibeconomy.admin` |
| Daj, Zabierz, Ustaw saldo | `ibeconomy.eco` |
| Historia gracza | `ibeconomy.eco.history` |
| Skarbiec | `ibeconomy.treasury` |
| Hologramy | `ibeconomy.holo` |
| Handlarze | `ibeconomy.trader.admin` |

Przykład: moderator, który może tylko dawać pieniądze i oglądać historię (LuckPerms):
```
/lp group moder permission set ibeconomy.menu.admin true
/lp group moder permission set ibeconomy.eco true
/lp group moder permission set ibeconomy.eco.history true
```
Zobaczy **Zarządzanie**, a w nim tylko Daj / Zabierz / Ustaw saldo i Historię gracza. Aby sprawdzić samemu, zdejmij OP (`deop <nick>` w konsoli) i nadaj sobie uprawnienia. Uprawnienie przycisku zmienia się w `menu.admin.buttons.<przycisk>.permission`.

**Własne przyciski** — w `interface/menu.yml` → `menu.buttons` (i `menu.admin.buttons`):
```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  buttons:
    spawn:
      command: "spawn"
      icon: COMPASS
      title: "&aNa spawn"
    gift:
      command: "pay {player} {amount}"
      inputs: [player, amount]
      title: "&dPodaruj pieniądze"
```

**Przyciski tylko dla VIP** — dodaj przyciskowi `permission` (np. `permission: "group.vip"` i nadaj je przez LuckPerms: `/lp group vip permission set group.vip true`): bez uprawnienia przycisku nie widać ani w oknie, ani w skrzyni. NPC innych pluginów (Citizens, ZNPCs...) otwierają menu komendą konsoli `ibe open %player% menu`.
`action` — dowolna akcja kliknięcia (jak w hologramach), `command` — komenda gracza, `inputs` — pola okna. `style: chest` — skrzynia dla wszystkich. Hologramy, handlarze lub NPC otwierają menu akcją `menu`. Paczka zasobów jest opcjonalna.

**Okna czy skrzynie?** Od 1.5.5 wszystkie menu to zwykłe skrzynie: `menu.style: chest`. Chcesz okna dialogowe Minecrafta (1.21.6+) — `menu.style: auto` albo `/ibe editor` → „Okna dialogowe”.

**Nowy serwer z jednym światem.** Plugin dopiero zainstalowany i jest tylko `world`: zegar w polu 9 i `/ibm` otwierają menu huba, ANARCHY i SURVIVAL w nim — menu tych map, a `/shop`, `/ibkit`, `/storage`, `/smith` działają też w twoim świecie, żeby wszystko obejrzeć. Czat napisze, że mapy jeszcze nie ma. Gdy będziesz gotowy:

1. Utwórz światy, np. `/mv create survival normal` (plugin Multiverse).
2. Wpisz je w `world-groups` w `config.yml`: `survival: [survival, survival_nether, survival_the_end]`.
3. Mapy nazywają się inaczej — wpisz je w linii `maps:` plików `menus/survival.yml`, `menus/anarchy.yml`, `shops/server-shops.yml`.
4. `/ibe reload`. Od teraz wszystko działa tylko na swoich mapach.

Zostaje jeden świat? Wpisz go w `maps` pliku `menus/survival.yml` i sklepu Survivalu: `maps: [world]`. Podgląd niepotrzebny — `menu.one-world-preview: false`.

Krócej? `menu.command: menu` lub `menu.aliases: [menu, m]` — wtedy działa też `/menu` (jeśli nie zajął jej inny plugin).

→ [Ustawienia](CONFIG.pl.md#main-menu)


---

<a id="custom-menus"></a>
## 23. Własne menu (zamiennik DeluxeMenus)

> [!TIP]
> **Prościej myszką (1.5.7):** `/ibe editor` → „Menu”. [Krok po kroku](#editor-menus).

Własne menu to dowolne okna-skrzynie, które rysujesz sam: jaki przedmiot w którym polu, co jest napisane, co robi kliknięcie. DeluxeMenus nie jest już potrzebny — **jego pliki działają u nas bez zmian**.

**Gdzie leżą.** Folder `plugins/IBEconomy/menus/`. Jeden plik = jedno menu, nazwa menu = nazwa pliku: `menus/donate.yml` → menu `donate`. Podfoldery też działają: `menus/shop/ores.yml` → menu `ores`. Przy pierwszym starcie 1.4.5 pojawią się cztery gotowe menu:

| Plik | Co to jest | Jak otworzyć |
|---|---|---|
| `hub.yml` | Menu huba: VIRUS, OLD, PARTY GAMES to przykład — zmień nazwy i światy albo usuń bloki; ANARCHY i SURVIVAL otwierają [wybór serwera](#map-menus). Otwiera je zegar w hubie. | `/hubmenu` |
| `shop-example.yml` | Przykład sklepu na 2 strony: rudy, jedzenie, towar za rubiny. | `/ibmenus open shop-example` |
| `example.yml` | **Podręcznik**: każda opcja z komentarzami po angielsku i rosyjsku. Zacznij od niego. | `/ibexample` |

**Gotowe menu to twoje szablony.** Plugin kładzie je do `menus/` raz; potem to zwykłe pliki — zmieniaj je jak chcesz. Po każdej zmianie — `/ibmenus reload`.
- **Usuń przycisk** — skasuj cały blok: linię z nazwą (np. `lottery:`) i wszystkie wcięte linie pod nią.
- **Przenieś** — zmień `slot:` (0–53, górny rząd 0–8).
- **Zmień tekst** — wpisz swój zamiast `{t:klucz}` albo zmień klucz w `lang/<język>.yml`.
- **Zmień ikonę** — `material: DIAMOND` lub głowa `basehead-...`.
- **Dodaj przycisk** — skopiuj dowolny, nadaj nową nazwę i wolny `slot`.
- **Własne menu** — nowy plik w `menus/` (kroki niżej) lub kopia `example.yml`.

**Jak plugin pilnuje gotowych menu (plik `menus/.installed`).** Lista serwisowa, nie ruszaj. Menu **niezmienione** zaktualizuje się samo z pluginem; **zmienione** nie będzie ruszane; **usunięte** nie wróci. Przywrócić fabryczne: usuń plik i jego linię w `.installed`, potem `/ibmenus reload`.

**Uprawnienia do menu i przycisków (LuckPerms lub dowolny plugin uprawnień).**
- **Całe menu** — `permission: menu.vip` w pliku menu: otworzy je tylko gracz z tym uprawnieniem (`/lp group vip permission set menu.vip true`). `permission-message` — własny tekst odmowy.
- **Jeden przycisk** — `permission:` przy przycisku: widoczny tylko z uprawnieniem. Z `!` — odwrotnie, tylko **bez** niego.
- **Warunki** — pokazanie przycisku, klik lub otwarcie menu zależnie od pieniędzy, przedmiotów, XP, placeholderów.
- Admini otwierają każde menu: `/ibmenus open <menu> [gracz]` (`ibeconomy.menus.admin`).
```yaml
# menus/vip.yml — the whole menu only for VIPs
command: vipmenu
title: "&d&lVIP"
rows: 3
permission: menu.vip                 # /lp group vip permission set menu.vip true
permission-message: "&cVIP only: /donate"
items:
  fly:
    slot: 11
    material: FEATHER
    name: "&bFly"
    permission: group.vip            # the button is seen only with this permission
    actions:
      any: ["[player] fly", "[close]"]
  buy-vip:
    slot: 13
    material: DIAMOND
    name: "&eBuy VIP"
    permission: "!group.vip"         # "!" — seen only WITHOUT the permission
    actions:
      any: ["[open] donate"]
```

**Komendy**

| Komenda | Co robi | Uprawnienie |
|---|---|---|
| `/ibmenus open <menu>` | otwórz menu sobie | `permission:` samego menu |
| `/ibmenus open <menu> <gracz>` | otwórz menu graczowi (konsola, NPC innych pluginów) | `ibeconomy.menus.admin` |
| `/ibmenus list` | lista menu i ich komend | `ibeconomy.menus.admin` |
| `/ibmenus reload` | przeładuj pliki po edycji (i zarejestruj nowe komendy) | `ibeconomy.menus.admin` |

Hologram, NPC-handlarz, przycisk `/ibmenu`: akcja `open:<menu>` — np. `/ibholo set welcome click open:hub`, `/ibtrader set bob action open:donate`. NPC z Citizens: komenda konsoli `ibmenus open donate %player%`.

**Krok 1. Puste menu.** Utwórz `menus/donate.yml`:
```yaml
command: donate            # /donate opens the menu (a list works too: [donate, d])
title: "&6&lDonate"        # window title: &colours, &#FF8800, <gradient:#ff0000:#ffff00>text</gradient>
rows: 3                    # 1-6 rows (or size: 27)
frame: ORANGE_STAINED_GLASS_PANE   # a frame around the edges (or "" — none)
items: {}
```
Wpisz `/ibmenus reload`, potem `/donate` — otworzy się puste okno z ramką.

**Krok 2. Przycisk.** Pola liczymy od zera: górny rząd 0–8, drugi 9–17, trzeci 18–26 i tak dalej do 53.
```yaml
items:
  vip:
    slot: 13
    material: DIAMOND
    name: "&b&lVIP for 30 days"
    lore:
      - "&7Prefix, /fly, /kit vip"
      - ""
      - "&ePrice: &f300 rubies"
    glow: true
    price: "300 rubies"          # taken before the actions; "500" — the primary currency
    actions:
      any:
        - "[console] lp user %player% parent addtemp vip 30d"
        - "[message] &aYou bought VIP!"
        - "[sound] ENTITY_PLAYER_LEVELUP"
        - "[close]"
```
Za mało rubinów — gracz dostaje wiadomość, nic się nie wykonuje.

**Różne kliknięcia.** W `actions:`: `left`, `right`, `shift-left`, `shift-right`, `middle` (kółko) i `any` (wszystko inne):
```yaml
  warp:
    slot: 11
    material: COMPASS
    name: "&aTeleports"
    actions:
      left: ["[player] spawn", "[close]"]
      right: ["[open] warps"]
```

**Wszystkie akcje**

| Akcja | Co robi |
|---|---|
| `[player] komenda` | komenda jako gracz |
| `[console] komenda` | komenda jako konsola (`%player%` — nick) |
| `[message] tekst` · `[broadcast] tekst` | wiadomość do gracza · do wszystkich |
| `[actionbar] tekst` · `[title] tytuł;podtytuł` | tekst nad paskiem · na ekranie |
| `[sound] DŹWIĘK [głośność] [wysokość]` | dźwięk (`UI_BUTTON_CLICK`, `ENTITY_PLAYER_LEVELUP`...) |
| `[open] menu` | otwórz inne menu (jak `[openguimenu]` w DeluxeMenus) |
| `[back]` | wróć do poprzedniego menu |
| `[next-page]` · `[prev-page]` | następna · poprzednia strona |
| `[close]` · `[refresh]` | zamknij · przerysuj (odśwież salda) |
| `[action] akcja` | dowolna akcja IB Economy: `bank`, `pay`, `history`, `auction`, `mail`, `jobs`, `boosters`, `daily`, `quests`, `pass`, `top`, `casino:crash`, `case:donate`, `trader:<id>`, `job:<praca>`, `menu`... |
| `[takemoney] 500 [waluta] [mapa]` · `[givemoney] 500 [waluta] [mapa]` | zabierz · daj pieniądze (bez waluty — główna, bez mapy — mapa gracza) |
| `[giveexp] 100` · `[takeexp] 5L` | doświadczenie (`L` — poziomy) |
| `[chat] tekst` | gracz pisze na czacie |

Przed akcją możesz dać `<delay=20>` (czekaj 20 ticków = 1 sekundę) i `<chance=50>` (wykona się z szansą 50 %): `"<delay=40><chance=10>[givemoney] 1000"`.

**Placeholdery.** W nazwach, opisach i akcjach działają `%player%` i każdy placeholder PlaceholderAPI. Nasze `%ibeco_…%` działają **nawet bez PlaceholderAPI**: `%ibeco_balances%`, `%ibeco_balance_rubies_formatted%`, `%ibeco_daily_streak%`, `%ibeco_jobs%`, `%ibeco_booster%`... Teksty `{t:klucz}` pochodzą z `lang/<język>.yml` w języku gracza — jedno menu od razu w 10 językach. `update-interval: 10` — przerysuj co 10 sekund.

**Przedmioty i głowy**
- `material: DIAMOND` — dowolny przedmiot; `amount: 16` — ilość.
- `head-self` — głowa gracza **z jego skinem** (działa też na serwerze offline), `head-Notch` — po nicku, `basehead-<base64>` — ze strony z głowami (minecraft-heads.com, pole „Value”), `texture-<id>` — po id tekstury.
- `enchantments: ["sharpness;5"]`, `glow: true`, `hide-attributes: true`, `hide-flags: true`, `model-data: 1001` (CustomModelData), `item-model: "mypack:coin"` (1.21.4+).
- `slots: [0, 8, "45-53"]` — jedna ikona w wielu polach (ramki, paski).

**Kto widzi przycisk**
- `permission: group.vip` — tylko z uprawnieniem; `permission: "!group.vip"` — tylko **bez** niego (np. „Kup VIP”, który znika po zakupie).
- `feature: jobs` — tylko gdy ta funkcja IB Economy jest włączona w config.yml.
- Dwie ikony w jednym polu — pokazuje się pierwsza pasująca, `priority` ustala kolejność (mniej — wcześniej). Zobacz `daily-ready` i `daily-wait` w `example.yml`.

**Warunki (jak w DeluxeMenus).** `view-requirement` — pokazać ikonę czy nie, `click-requirement` (lub `left-click-requirement`...) — czy można kliknąć, `open-requirement` — czy można otworzyć menu:
```yaml
  trade:
    slot: 15
    material: EMERALD
    name: "&a10 emeralds → 1000$"
    click-requirement:
      requirements:
        emeralds:
          type: has item
          material: EMERALD
          amount: 10
          deny-commands: ["[message] &cYou need 10 emeralds"]
    actions:
      any: ["[console] clear %player% emerald 10", "[givemoney] 1000"]
```
Typy: `has permission`, `has money` (`amount`, `currency`), `has item` (`material`, `amount`), `has exp` (`amount`, `level: true`), `string equals`, `string equals ignorecase`, `string contains`, `regex matches`, porównania `>=` `<=` `==` `!=` `>` `<` (pola `input` i `output`). `!` przed typem odwraca: `"!has permission"`. `deny-commands` — przy odmowie, `success-commands` — przy sukcesie, `optional: true`, `minimum-requirements: 2`.

**Towary sklepu.** Ikona z `shop:` sama staje się towarem — linie z cenami dopiszą się same:
```yaml
  diamond:
    slot: 22
    material: DIAMOND
    shop: {buy: 500, sell: 350}           # buy for 500, sell back for 350
  totem:
    slot: 31
    material: TOTEM_OF_UNDYING
    shop: {buy: 25, sell: 0, currency: rubies, stack: 1}   # only sold, for rubies, one at a time
```
LPM — kup 1, Shift+LPM — kup stack (`stack`, domyślnie 64), PPM — sprzedaj 1, Shift+PPM — sprzedaj stack, środkowy — sprzedaj **wszystko** z ekwipunku. `buy: 0` — nie na sprzedaż, `sell: 0` — nie skupowane. Pieniądze — z mapy gracza lub wspólne saldo (rubiny). Przedmioty z nazwą lub zaklęciami nie są skupowane.

**Pływające ceny** (`custom-menus.dynamic-prices.enabled: true`): co `step` (64) kupionych sztuk cena rośnie o `change-percent` (5 %), maksymalnie do `max-percent` (200 %); co 64 sprzedane — spada, minimalnie do `min-percent` (50 %). Co godzinę wraca o `recover-percent-per-hour` (10 %). Opis pokazuje „▲ Cena +10% (duży popyt)”. `per-map: true` — każda mapa ma swoją cenę.

**Strony.** Ikona z `page: 2` jest na stronie 2, `page: 0` — na wszystkich. Przyciski przewijania: `[prev-page]` i `[next-page]`. `{page}` i `{pages}` w tytule. Gotowy przykład — `shop-example.yml`.

**Przeprowadzka z DeluxeMenus — 3 kroki**
1. Skopiuj pliki z `plugins/DeluxeMenus/gui_menus/` do `plugins/IBEconomy/menus/`.
2. Usuń DeluxeMenus (inaczej oba chcą tych samych komend) i zrestartuj (lub `/ibmenus reload`).
3. Otwieraj menu zwykłymi komendami (`open_command`). Działa: `menu_title`, `open_command`, `size`, `items`, `material` (i `basehead-`), `slot`/`slots`, `display_name`, `lore`, `left_click_commands`, `right_click_commands`, `shift_*`, `middle_click_commands`, `*_requirement`, `view_requirement`, `open_requirement`, `priority`, `[player]`, `[console]`, `[message]`, `[openguimenu]`, `[close]`, `[refresh]`, `[sound]`, `[takemoney]`, `[givemoney]`, `<delay=>`. Od 1.4.6 działają też `args` i `[connect]`. Nie działa: tylko warunki `javascript` — zamień je na zwykłe warunki. Rada: „skupy” zrobione z `[takemoney]`/`[console] give`/`checkitem` zamień na `shop: {buy, sell}` — 1 linia zamiast 60.

**Skupy bez NPC.** Akcja `trader:<szablon>` otwiera sklep szablonu handlarza prosto z menu, bez NPC, na mapie gracza: `[action] trader:ore-buyer`, `trader:farmer`, `trader:fisher`, `trader:hunter`, `trader:lumberjack`, `trader:blacksmith`. Ceny i towary z `shops/traders-templates.yml`.

**Wstecz, sprawdzanie komend i aktualizacja gotowych menu.** `[back]` wraca do poprzedniego menu, także po przewijaniu stron; otwarte komendą — do Menu głównego (`menu.home-menu`). Warunek `type: has command` + `command: hub` pokazuje przycisk tylko, gdy serwer ma tę komendę — np. pokazać przycisk warpów tylko, gdy jest `/warp`.

**Spawn, hub i światy bez innych pluginów.** `[action] spawn` — komenda `/spawn`, jeśli jest (CMI, EssentialsX), inaczej punkt odrodzenia bieżącego świata (`/setworldspawn`). `[action] hub` — `/hub`, jeśli jest, inaczej teleport do świata z `menu.hub-world` (domyślnie `hub`, wielkość liter bez znaczenia). `[action] world:survival` — do dowolnego świata; tak działają przyciski w `hub.yml`. Brak komendy — admin zobaczy podpowiedź na czacie. Gotowe menu, których nie edytowałeś, aktualizują się z pluginem; edytowane i usunięte zostają. `example` i `shop-example` otwierają się tylko adminom (`ibeconomy.menus.admin`).

**Argumenty menu (1.4.6) — jedno menu zamiast dziesięciu.** Argument to słowo, które gracz pisze po komendzie menu. Trafia do menu w miejsce `{nazwa}`: tytuł, nazwy i opisy przycisków, akcje i warunki. Jeden plik na wiele takich samych menu: `/shop ore-buyer`, `/shop farmer`.
- `args: [category]` — lista nazw. `/shop farmer` → `{category}` = `farmer`.
- Kilka: `args: [target, amount]` → `/gift Steve 100`. Ostatni bierze resztę linii.
- Za mało słów — gracz zobaczy poprawne użycie; `args-usage-message` — własny komunikat.
- Otwieranie z argumentami: `[open] shop farmer`, `open:shop farmer` na hologramie lub NPC, `open: shop farmer` przy przedmiocie-menu, `/ibmenus open shop <gracz|-> farmer`.
- Strony i `[back]` pamiętają argumenty. Nie nazywaj argumentu `player` — `{player}` to już nick gracza.
- **Uwaga:** gracz może wpisać cokolwiek. Argument w `[console]` tylko w menu dla adminów albo sprawdzony warunkiem (`regex matches`).

Przykład 1 — jeden sklep dla wszystkich skupów:
```yaml
# menus/shop.yml — /shop ore-buyer, /shop farmer, /shop fisher
command: shop
args: [category]                          # the word after /shop
args-usage-message: "&c/shop <ore-buyer|farmer|fisher|hunter>"
title: "&a&lShop: {category}"
rows: 3
items:
  open:
    slot: 13
    material: CHEST
    name: "&eOpen: {category}"
    actions:
      any: ["[action] trader:{category}"]
  back:
    slot: 22
    material: ARROW
    name: "&7Back"
    actions:
      any: ["[back]"]
```

Przykład 2 — menu z dwoma argumentami (tylko admini):
```yaml
# menus/gift.yml — /gift Steve 100  ({target} = Steve, {amount} = 100)
command: gift
args: [target, amount]
permission: ibeconomy.admin
title: "&6Gift {amount}$ to {target}?"
rows: 3
items:
  yes:
    slot: 11
    material: LIME_WOOL
    name: "&aYes"
    actions:
      any: ["[console] eco give {target} {amount}", "[close]"]
  no:
    slot: 15
    material: RED_WOOL
    name: "&cNo"
    actions:
      any: ["[close]"]
```

**Na inny serwer sieci (1.4.6).** `[connect] lobby` w menu (lub akcja `connect:lobby` na hologramie, NPC, przedmiocie-menu) przenosi gracza na serwer `lobby` sieci BungeeCord lub Velocity. Nic nie trzeba ustawiać.

**Przykład: NPC na spawnie otwierające menu.** Trzy NPC wokół spawnu: zombie otwiera menu warpów (`menus/warps.yml`), creeper — menu główne (`main`), wieśniak — sklep (`menus/shop.yml`).
```
# stand on the spot and face the centre of the spawn (an exact angle: /tp @s ~ ~ ~ 45 0), then:
/ibtrader create warps zombie
/ibtrader set warps name &c&l▸ SERVER WARPS ◂
/ibtrader set warps subtitle &f&lCLICK
/ibtrader set warps action open:warps
/ibtrader set warps look off

/ibtrader create servermenu creeper
/ibtrader set servermenu name &c&l▸ SERVER MENU ◂
/ibtrader set servermenu subtitle &f&lCLICK
/ibtrader set servermenu action open:hub
/ibtrader set servermenu look off

/ibtrader create servershop villager
/ibtrader set servershop name &c&l▸ SERVER SHOP ◂
/ibtrader set servershop subtitle &f&lCLICK
/ibtrader set servershop action open:shop
/ibtrader set servershop look off
/ibtrader set servershop profession NONE
```
- Stań w miejscu NPC i patrz na środek spawnu — NPC patrzy tak samo. `look off` — nie obraca głowy.
- Przenieść: `/ibtrader move <id>`. Zbędna podpowiedź — `/ibtrader set <id> hint off`.
- NPC ze skinem gracza — Citizens lub FancyNpcs z komendą `ibmenus open shop <p>` (Citizens; FancyNpcs: `{player}`).
- Hologram zamiast NPC: `/ibholo set <nazwa> click open:shop`; zestaw kliknięciem: `action kit:daily`.

**Bedrock.** Gracze Bedrock (Geyser) dostają te same menu jako formularz z przyciskami.

**Jedno menu ekonomii i po jednym na mapę.** Od 1.5.4 nie ma wspólnego „Menu głównego” (`menus/main.yml`). `/ibmenu` — wszystkie funkcje ekonomii. `/ibm` — menu mapy, na której stoisz (Anarchia, Survival lub twoje z `hand-item: true`); gdy go nie ma — menu huba. Stary `main.yml` leży w `menus/before-1.5.4/`: aby go przywrócić, przenieś go do `menus/` pod inną nazwą, np. `my.yml`, i wpisz `home-menu: my` w `config.yml`. Przyciski z `[open] main` nadal działają: otworzą menu mapy lub huba.

**Przycisk tylko w niektórych światach.** `worlds: [anarchy, anarchy_nether]` przy przycisku — widać go tylko tam; `if-world: anarchy_hub` — tylko gdy taki świat istnieje. Dwa przyciski mogą mieć ten sam slot: wygrywa mniejsze `priority`. `[action] world:anarchy_hub 5` — teleport po 5 sekundach bez ruchu; ruch lub obrażenia przerywają.

**Hub i pieniądze.** Na mapach bez zarobku (`no-income-maps`, zwykle hub) menu nie wypłacają pieniędzy tej mapy: `[givemoney]` bez mapy i sprzedaż towarów `shop:` piszą „tu nie można zarobić”. Na konkretną mapę: `[givemoney] 100 dollars virus`.

**Nazwy w języku gracza.** Pisz w menu `{t:klucz}` — tekst pochodzi z `lang/<język>.yml`. Gotowe klucze: `cmx-main`, `cmx-classic`, `cmx-title-modes`, `cmx-title-hub`, `cmx-title-survival`, `cmx-title-anarchy`, `cmx-title-map`, `cmx-title-warps`, `cmx-shop`, `cmx-spawn`, `cmx-hub`, `cmx-rtp`, `cmx-go-world`, `cmx-click-go`, `cmx-back`, `cmx-close`... (pełna lista na końcu `lang/pl.yml`, linie `cmx-`).

→ [Ustawienia](CONFIG.pl.md#custom-menus)

<a id="jobs"></a>
## 24. Prace

> [!TIP]
> **Prościej myszką (1.5.7):** `/ibe editor` → „Zadania, prace, nagrody” → Prace. [Krok po kroku](#editor-rewards).

Gracz bierze pracę i zarabia pieniądze oraz doświadczenie zawodu za zwykłą grę: ścinanie drzew, kopanie, zbiory, polowanie, łowienie. Z poziomem rośnie płaca.

**Prace w zestawie**

| Praca | Płacą za | Przykład |
|---|---|---|
| Drwal (`woodcutter`) | niszczenie pni, łodyg, drewna | dąb 1.5$ |
| Górnik (`miner`) | kamień, łupek, wszystkie rudy | ruda diamentu 20$, łupkowa 25$, pradawne szczątki 50$ |
| Rolnik (`farmer`) | zbiór **dojrzałych** plonów: pszenica, marchew, ziemniaki, buraki, brodawki, kakao, dynia, arbuz, trzcina | dynia 1.5$ |
| Myśliwy (`hunter`) | zabicie wrogiego moba | enderman 8$, przywoływacz 25$, inne 1$ |
| Rybak (`fisher`) | złowienie ryby wędką | ryba tropikalna 12$ |
| Budowniczy (`builder`) (1.5.4) | Buduj z desek, cegieł, szkła i betonu. To samo miejsce płaci tylko raz. | `BRICKS` 0.3$ |
| Kopacz (`terraformer`) (1.5.4) | Kop ziemię, piasek, żwir i glinę. | `CLAY` 0.6$ |
| Płatnerz (`weaponsmith`) (1.5.4) | Wytwarzaj miecze, łuki, narzędzia i zbroje. | `DIAMOND_SWORD` 12$ |
| Zaklinacz (`enchanter`) (1.5.4) | Zaklinaj rzeczy na stole zaklęć. Im więcej poziomów wymaga, tym większa płaca. | 1 poziom 0.4$ |

**Jak gracz bierze pracę**
- `/jobs` — menu prac: ile płacą, twój poziom. **LPM** — zatrudnij się, **PPM** na swojej — odejdź.
- `/jobs join miner`, `/jobs quit miner`.
- **U NPC.** Admin stawia pracodawcę (stojąc w miejscu): `/ibtrader create forester job-woodcutter` (także `job-miner`, `job-farmer`, `job-hunter`, `job-fisher`, `job-builder`, `job-terraformer`, `job-weaponsmith`, `job-enchanter`). Gracz klika NPC — zatrudniony. Klika ponownie — widzi poziom i „kliknij ponownie w ciągu 6 sekund, aby odejść”. `/ibtrader create jobs job-center` — „Urząd pracy”, który otwiera menu wszystkich prac. Własny NPC: `/ibtrader set <id> action job:farmer`.

**Pieniądze i poziomy**
- Pieniądze to waluta `jobs.currency` (puste — główna) na mapie, gdzie się pracuje. Wypłata raz na minutę jedną linią historii (i przy wyjściu); nad paskiem widać `Górnik +20$ | XP 120/300`.
- Doświadczenie: każdy 1$ płacy daje `xp-per-money` XP. Poziom 2 wymaga `xp-base` (100), potem `xp-base × poziom^xp-power`. Maksimum `max-level` (50).
- Każdy poziom daje **+5 %** płacy (`level-bonus-percent`): na poziomie 11 górnik zarabia o 50 % więcej.
- Nagrody za poziom to komendy:
```yaml
# plugins/IBEconomy/game/jobs.yml
jobs:
  list:
    miner:
      level-commands:
        10: ["give %player% diamond_pickaxe 1", "broadcast %player% is a level 10 miner!"]
        25: ["lp user %player% permission set kits.miner true"]
```
- Boostery (`applies-to: jobs`) i eventy „pieniądze ×2” działają też na prace.

**Limity i ochrona**
- `max-jobs: 1` — prac naraz; więcej przez uprawnienie: `max-jobs-permissions: {ibeconomy.jobs.vip: 2}`.
- `rejoin-cooldown-minutes: 30` — po odejściu nowa praca za 30 minut.
- `keep-level: true` — odszedłeś i wróciłeś — poziom zostaje.
- Nie płacą: bloki postawione przez graczy, niedojrzałe plony, moby ze spawnerów i jaj, kreatyw, mapy z `disabled-maps` (hub).

**Własna praca** — dodaj w `jobs.list`:
```yaml
    builder:
      name: "&e&lBuilder"
      description: "&7Place blocks — get money"
      icon: BRICKS
      place:
        "*": 0.05          # any block
        "*_CONCRETE": 0.2  # any concrete
```
Rodzaje pracy: `break`, `harvest`, `kill`, `fish`, `place`. Klucz to przedmiot/blok/mob; `*_LOG` — maska, `*` — wszystko inne.

Placeholdery: `%ibeco_jobs%`, `%ibeco_job_miner_level%`, `%ibeco_job_miner%` (true/false).

→ [Ustawienia](CONFIG.pl.md#jobs)

<a id="boosters"></a>
## 25. Boostery

Booster to „zarobek ×2 przez 30 minut”. Działa na pieniądze za moby i rudy, `/sell` i prace (`applies-to: [earnings, sell, jobs]`).

**Gracz:** `/booster` — menu: co jest aktywne, wszystkie boostery z ceną i czasem, klik — kup. `/booster buy x2`.

**Gotowe boostery:**

| id | Mnożnik | Czas | Cena |
|---|---|---|---|
| `x1_5` | ×1.5 | 30 min | 5000 zwykłych pieniędzy |
| `x2` | ×2 | 30 min | 15000 zwykłych pieniędzy |
| `x2-rubies` | ×2 | 60 min | 30 rubinów |

**Własny booster** — w `boosters.list`:
```yaml
# plugins/IBEconomy/game/boosters.yml
boosters:
  list:
    x5-global:
      name: "&6&lBooster ×5 for everyone"
      multiplier: 5           # any: 1.5, 2, 3, 5, 10
      minutes: 15
      price: 500
      currency: rubies        # empty — the primary currency (the money of the player's map)
      global: true            # for the whole server: every player, announced in chat
      icon: NETHER_STAR
      permission: ""          # needed to buy (empty — everyone)
```
**Zasady:** ten sam mnożnik ponownie — czas się sumuje; większy — zastępuje; mniejszego nie kupisz, póki działa większy. `stack: true` — osobisty i globalny się mnożą (×2 × ×2 = ×4), `false` — liczy się większy. `to-treasury: true` — pieniądze idą do skarbca.

**Admin:** `/booster give <gracz> <id> [minuty]` — daj (nagroda za głos, donacja), `/booster clear <gracz>` — usuń.

Placeholdery: `%ibeco_booster%`, `%ibeco_booster_left%`, `%ibeco_booster_global%`, `%ibeco_booster_global_left%`, `%ibeco_booster_total%`. Hologram, NPC, przycisk: akcja `boosters`.

→ [Ustawienia](CONFIG.pl.md#boosters)

<a id="top-statues"></a>
## 26. Posągi topki

Stojaki na zbroję ze skinami najbogatszych graczy i napisem: miejsce, nick, kwota. Same się odświeżają, gdy zmienia się topka.

**Postaw podium z trzech posągów**
1. Stań tam, gdzie ma być **1 miejsce**, i **spójrz tam, skąd przychodzą gracze** (posągi będą patrzeć tak samo).
2. Wpisz `/ibstatue podium spawn`.
3. Pojawią się trzy posągi: 1 miejsce tam, gdzie stoisz (złota zbroja), 2 — po jego lewej (żelazna), 3 — po prawej (brązowa), patrząc na nie. Odstęp — `podium-spacing` (2 bloki), wysokość każdego — `podium-heights: [0.5, 0.25, 0]`.

**Inne komendy** (uprawnienie `ibeconomy.statues.admin`)

| Komenda | Co robi |
|---|---|
| `/ibstatue podium <nazwa> [waluta] [mapa\|-] [stand\|head]` | trzy posągi naraz (`<nazwa>-1`, `-2`, `-3`) |
| `/ibstatue set <nazwa> <miejsce> [waluta] [mapa\|-] [stand\|head]` | jeden posąg dowolnego miejsca: `/ibstatue set fourth 4` |
| `/ibstatue move <nazwa>` | przenieś posąg tam, gdzie stoisz |
| `/ibstatue remove <nazwa>` | usuń posąg (podium — wszystkie trzy) |
| `/ibstatue list` · `/ibstatue update` | lista · odśwież teraz |

Przykłady: `/ibstatue podium rich rubies` — topka rubinów; `/ibstatue podium anarchy dollars anarchy` — topka dolarów anarchii, nawet gdy posągi stoją w hubie; `/ibstatue podium heads - - head` — duże głowy zamiast stojaków.

**Wygląd** (`top-statues` w holograms/top-statues.yml): `style: stand` lub `head` (`head-scale`), `armor: false` — bez zbroi, `lines` — napis (`{color}`, `{place}`, `{name}`, `{amount}`, `{currency}`, `{map}`), `colors` — kolor każdego miejsca. Skiny są z `heads.yml` — plugin zapamiętuje skin, gdy gracz wchodzi, więc na serwerze offline też będą prawdziwe twarze. Puste miejsce — czaszka i „jeszcze nikt”.

**Posąg w hubie.** Na mapie bez własnych pieniędzy (hub) podaj, czyją topkę pokazać: `/ibstatue podium spawn dollars virus`. Bez mapy komenda pokaże listę map.

**Ile chcesz podiów, na dowolnych mapach.** Każda trójka ma swoją nazwę; nowe nigdy nie usuwają starych (jak hologramy). Najprościej bez nazwy: `/ibstatue podium` — nazwa i pieniądze z mapy, na której stoisz. W hubie podaj, którą mapę pokazać, a zamiast nazwy wpisz `-`: `/ibstatue podium - dollars virus`, `/ibstatue podium - dollars old`. Nazwa zajęta — nowe dostaną numer (`virus_2`), stare zostaną; plugin poda nową nazwę. Przenieść: `/ibstatue move <nazwa>`; usunąć: `/ibstatue remove <nazwa>`; lista: `/ibstatue list`.

<a id="whole-server"></a>
**Statuy i rankingi ze wszystkich map naraz (1.5.7).** Przycisk mapy u góry okien „Postaw posągi topki” i „Postaw hologram lub przycisk” przełącza: gdzie stoisz → **cały serwer** → każda mapa. W hubie „cały serwer” jest wybrany od razu.

- **Cały serwer:** dolary sumują się ze wszystkich map, zabójstwa, czas gry i klany też. To, co umie pokazać tylko jedną mapę (skarbiec mapy, ceny giełdy, jackpot…), robi się szare: wybierz dla niego mapę.
- **Gdzie stoisz**, w hubie: szare jest to, czego tam nie ma, na przykład dolary.
- **Rubiny** i każda waluta z jednym saldem na serwer (`per-world-group: false`) zawsze pokazują cały serwer, gdziekolwiek stoi statua.
- **Statua już stoi:** `/ibe editor` → „Posągi topki” → klik na nią → mapa. Zmienia się od razu cały cokół.
- Komendą: `/ibstatue podium rich dollars all`.

→ [Ustawienia](CONFIG.pl.md#top-statues)


---

<a id="menu-items"></a>
## 27. Przedmioty-menu (zamiennik ItemJoin)

> [!TIP]
> **Prościej myszką (1.5.7):** `/ibe editor` → „Menu” → „Przedmiot menu w ręce”. [Krok po kroku](#editor-menus).

IB Economy sam daje graczom przedmiot na pasku, który otwiera menu — jak plugin ItemJoin. Każda mapa może mieć własny: w hubie zegar otwiera menu huba, na survivalu menu survivalu, na anarchii menu anarchii. Kliknięcie prawym, lewym lub w ekwipunku otwiera menu. Potem można usunąć ItemJoin.

**Co działa od razu, bez ustawień**
- W światach `hub`, `lobby`, `spawn` gracz ma w ostatnim (9.) polu zegar **„Menu huba”** — otwiera `menus/hub.yml` (`/hubmenu`).
- Na mapach Anarchii zegar **„Anarchia”**, na mapach Przetrwania **„Przetrwanie”** (1.5.4): otwierają `menus/anarchy.yml` i `menus/survival.yml`. Przy aktualizacji same się dodadzą lub przełączą; przedmioty innych map zostają bez zmian.
- We wszystkich innych światach — zegar otwierający menu huba.
- **Wydawany** przy wejściu, zmianie świata i po odrodzeniu. Jeśli gracz już go ma, drugi się nie pojawi: zostaje tam, gdzie go położył, na każdej mapie i po śmierci też.
- **Można go przesuwać** po własnym ekwipunku. Nie da się go włożyć do skrzyni, stołu rzemieślniczego ani ramki, ani postawić. W ekwipunku menu otwiera prawy przycisk.
- **Q go ukrywa** — w ręce lub w ekwipunku: przedmiot znika, pole jest wolne, nic nie spada na ziemię. Menu nadal otwiera `/ibm`, a przedmiot wróci sam przy każdym wejściu na mapę (1.5.6).
- **Pole 9 zajęte?** Trafi do dowolnego wolnego. Brak miejsca — rzeczy gracza zostają nietknięte: tylko on dostanie wiadomość na czacie, a przedmiot pojawi się sam, gdy zwolni się pole (1.5.6).
- Nazwy i opisy w języku gracza (`{t:klucz}`).

Tak to wygląda w `interface/menu-items.yml` (sekcja `menu-items` dopisuje się sama przy aktualizacji do 1.4.5):
```yaml
# plugins/IBEconomy/interface/menu-items.yml
menu-items:
  enabled: true
  items:
    hub:
      worlds: [hub, lobby, spawn]
      slot: 8
      material: CLOCK
      name: "&b&l{t:cmx-title-hub}"
      lore: ["{t:mi-lore-hub}", "", "{t:mi-click}"]
      open: hub
    anarchy:
      worlds: [anarchy]
      slot: 8
      material: CLOCK
      name: "{t:cmx-title-anarchy}"
      lore: ["{t:mi-lore-anarchy}", "", "{t:mi-click}"]
      open: anarchy
    survival:
      worlds: [survival, survival1]
      slot: 8
      material: CLOCK
      name: "{t:cmx-title-survival}"
      lore: ["{t:mi-lore-survival}", "", "{t:mi-click}"]
      open: survival
    main:
      worlds: ["*"]
      slot: 8
      material: COMPASS
      name: "&e&l{t:cmx-main}"
      lore: ["{t:mi-lore-main}", "", "{t:mi-click}"]
      action: menu
```

**Krok 1. Sprawdź nazwy światów.** Przedmioty są przypisane do **światów**, nie do map IB Economy. Nazwa świata to nazwa jego folderu (`hub`, `world`, `survival_nether`...). Podgląd: `/mv list` (Multiverse), foldery serwera albo kliknij przycisk nieistniejącego świata — plugin wypisze wszystkie. Mapa ma zwykle 3 światy: zwykły, `_nether` i `_the_end` — wpisz wszystkie. Od 1.5.4 wystarczy nazwa mapy: `worlds: [anarchy]` obejmuje też jej Nether, End i hub.

**Krok 2. Własny przedmiot na każdą mapę.** Przykład dla serwera z hubem, survivalem i anarchią. Każdy przedmiot to osobny blok w `items:`; nazwa bloku dowolna. Menu `survival` i `anarchy` to gotowe pliki w `menus/`.
```yaml
# plugins/IBEconomy/interface/menu-items.yml
menu-items:
  enabled: true
  items:
    hub:
      worlds: [hub]
      slot: 8
      material: CLOCK
      name: "&b&lHub"
      open: hub
    survival:
      worlds: [survival, survival_nether, survival_the_end]
      slot: 8
      material: CLOCK
      name: "&a&lSurvival"
      lore: ["&7Shop, jobs, warps"]
      open: survival        # menus/survival.yml
    anarchy:
      worlds: [anarchy, anarchy_nether, anarchy_the_end]
      slot: 8
      material: CLOCK
      name: "&c&lAnarchy"
      open: anarchy         # menus/anarchy.yml
    main:
      worlds: ["*"]              # every other world
      slot: 8
      material: COMPASS
      name: "&e&lMain menu"
      action: menu
```
Zapisz i wpisz `/ibe reload` (lub zrestartuj) — gracze od razu dostaną nowe przedmioty.

**Jak plugin wybiera przedmiot**
- Dla każdego pola najpierw przedmiot, którego `worlds` wprost wymienia świat gracza.
- Jeśli takiego nie ma — przedmiot z `worlds: ["*"]` dla tego pola. `"*"` znaczy „wszystkie pozostałe światy”.
- `except-worlds` — tam nigdy.
- Przedmioty w różnych polach sobie nie przeszkadzają.
- Zmiana świata — stary znika, wydawany jest przedmiot nowego świata.

**Ustawienia przedmiotu (`menu-items.items.<nazwa>`)**

| Ustawienie | Co robi |
|---|---|
| `worlds` | światy; `"*"` — pozostałe |
| `except-worlds` | światy bez przedmiotu |
| `slot` | 0–8 — pasek (8 — ostatnie), 9–35 — ekwipunek |
| `material` | `CLOCK`, `COMPASS`, `NETHER_STAR`... |
| `name` · `lore` | nazwa i opis: kolory `&`, `&#FF8800`, `{t:klucz}`, placeholdery |
| `glow` · `model-data` | poświata · CustomModelData |
| `open` | które menu: nazwa pliku z `menus/` bez `.yml` |
| `action` | zamiast `open` — dowolna akcja: `menu`, `jobs`, `bank`, `"command: spawn"`, `world:survival` |
| `permission` | tylko z tym uprawnieniem |
| `enabled` | `false` — chwilowo wyłącz |

**Ustawienia ogólne (`menu-items`)**

| Ustawienie | Domyślnie | Co robi |
|---|---|---|
| `enabled` | `true` | włącz/wyłącz |
| `give-on` | `[join, world-change, respawn]` | kiedy wydawać |
| `delay-ticks` | `4` | opóźnienie po wejściu (20 = 1 s) |
| `held-slot` | `-1` | które pole wybrać (`-1` — nie) |
| `protect` | `true` | nie do skrzyni i nie do postawienia; nie ginie przy śmierci |
| `movable` | `true` | można przesuwać po własnym ekwipunku; `false` — zawsze w swoim polu |
| `hide-on-drop` | `true` | klawisz Q ukrywa przedmiot, nic nie spada; `false` — nie da się wyrzucić |
| `hidden-until` | `world-change` | kiedy wraca ukryty przedmiot: `world-change` — przy każdym wejściu na mapę, `join` — dopiero przy następnym wejściu na serwer (1.5.6) |
| `left-click` | `true` | LPM też otwiera |
| `open-from-inventory` | `true` | prawy klik na przedmiocie w ekwipunku otwiera menu (`movable: false` — dowolny klik) |
| `replace-old-items` | `true` | zastąp stary przedmiot ItemJoin w tym polu |
| `disabled-gamemodes` | `[SPECTATOR]` | tryby bez przedmiotów |

**Więcej przykładów (dodaj do `items:`).** Kompas z komendą warpów, skrzynia tylko dla VIP, sztabka złota z menu ekonomii wszędzie poza światem eventu:
```yaml
    # a compass in slot 1 that runs a command, in every world
    warps:
      worlds: ["*"]
      slot: 0
      material: COMPASS
      name: "&6Warps"
      action: "command: warp"
    # an item only VIPs get
    vip-kit:
      worlds: ["*"]
      slot: 7
      material: CHEST
      name: "&d&lVIP kit"
      permission: group.vip
      glow: true
      action: "command: kit vip"
    # the IB Economy menu (/ibmenu) in the hub, but not in the event world
    economy:
      worlds: ["*"]
      except-worlds: [event]
      slot: 4
      material: GOLD_INGOT
      name: "&6&lIB Economy"
      action: menu
```

**Co z ItemJoin jest zastąpione.** Przedmioty-menu w całości (ta sekcja). Zwykłe przedmioty, które zostają u gracza (kity przy pierwszym wejściu, codzienne prezenty) — od 1.4.6 w [zestawach przy wejściu](#join-kits). **Nie zastępuje:** cooldownów i rzadkich funkcji ItemJoin.

**Przejście z ItemJoin — krok po kroku**
1. Otwórz `plugins/ItemJoin/items.yml` i dla każdego przedmiotu zrób blok w `menu-items.items` (tabela niżej).
2. Menu, które otwierał ItemJoin (DeluxeMenus), skopiuj do `plugins/IBEconomy/menus/` — działają bez zmian.
3. Usuń ItemJoin, zrestartuj. Stare gwiazdy zostaną zastąpione same (`replace-old-items`).

Co gdzie: `id` → `material`; `slot` → `slot`; `name` → `name`; `lore` → `lore`; `enabled-worlds` → `worlds`; `interact` z komendą otwarcia menu → `open: <menu>`; inna komenda → `action: "command: <komenda>"`; `permission-node` → `permission`; `itemflags` — już włączone (`protect: true`).

Było w ItemJoin → jest w IB Economy:
```yaml
# plugins/ItemJoin/items.yml (before)
items:
  hub-star:
    id: NETHER_STAR
    slot: 8
    name: '&b&lHub menu'
    lore: ['&7Right click']
    enabled-worlds: hub
    interact:
      player: 'dm open hub_menu'
    itemflags: inventory-modify, death-keep
```
```yaml
# plugins/IBEconomy/interface/menu-items.yml (after)
menu-items:
  items:
    hub-star:
      worlds: [hub]
      slot: 8
      material: NETHER_STAR
      name: '&b&lHub menu'
      lore: ['&7Right click']
      open: hub_menu           # the DeluxeMenus file copied to menus/hub_menu.yml
```

**Częste pytania**
- **Nie ma przedmiotu.** Sprawdź nazwę świata w `worlds`, `menu-items.enabled: true`, wpisz `/ibe reload`. Obserwatorzy nie dostają.
- **Pole jest zajęte.** Nie jest ruszane — przedmiot trafi do pierwszego wolnego.
- **Menu się nie otwiera.** Nazwa w `open` musi pasować do pliku w `menus/`. Lista: `/ibmenus list`.
- **Dwa przedmioty w jednym świecie.** Różne `slot`.
- **Usunąć w jednym świecie.** Dodaj świat do `except-worlds`.
- **Wyłączyć wszystko.** `menu-items.enabled: false`.

→ [Ustawienia](CONFIG.pl.md#menu-items)


---

<a id="join-kits"></a>
## 28. Zestawy (kity): przy wejściu, komendą i kliknięciem

Zwykłe przedmioty, które **zostają u gracza**: startowy, dzienny, VIP, płatny. Zestawy są w osobnym pliku `plugins/IBEconomy/game/kits.yml` (każda opcja opisana, 4 przykłady wyłączone). W `config.yml` (`join-kits`) tylko ogólne. Po zmianie — `/ibkits reload`.

**Trzy sposoby na zestaw**
- **Sam przy wejściu** — `on-join: true`.
- **Komendą** `/ibkit <zestaw>`; `/ibkit` — lista i czas. Uprawnienie `ibeconomy.kit`.
- **Kliknięciem** w hologram, NPC lub przycisk menu — akcja `kit:<zestaw>` (`/ibholo set welcome click kit:daily`).

**Ustawienia zestawu**
- `repeat-hours` — odnowienie: `0` — raz, `24` — dziennie, `-1` — bez limitu.
- `per-map` — osobno na mapie.
- `price` + `currency` — cena (pieniądze mapy, do skarbca).
- `permission`, `worlds`, `except-worlds`, `on-join`, `claim`.
- `items` — jak przyciski menu, plus `color` dla skórzanej zbroi i `unbreakable`.
- `actions`, `message`. Znacznik jest w bazie pluginu.

**Przykład `game/kits.yml`**
```yaml
# plugins/IBEconomy/game/kits.yml
daily:                       # /ibkit daily, kit:daily — once every 24 hours
  name: "&eDaily kit"
  on-join: false
  claim: true
  repeat-hours: 24
  permission: ""             # group.vip — VIPs only
  worlds: ["*"]
  except-worlds: [hub]
  items:
    pickaxe: {material: STONE_PICKAXE}
    boots: {material: LEATHER_BOOTS, color: 10511680}
    sword:
      material: DIAMOND_SWORD
      enchantments: ["sharpness;5"]
    beef: {material: COOKED_BEEF, amount: 64}
  actions: ["[message] &aEnjoy!"]
daily-pay:                   # the same for 1000$, no waiting
  claim: true
  repeat-hours: -1           # -1 — no limit
  price: 1000
  items:
    beef: {material: COOKED_BEEF, amount: 64}
starter:                     # given by itself once on every map
  on-join: true
  claim: false
  per-map: true
  repeat-hours: 0
  except-worlds: [hub]
  items:
    food: {material: BREAD, amount: 16}
```

**Placeholder odliczania.** `%ibeco_kit_<zestaw>%` — ile czekać, „Gotowe” lub „Odebrany”; `%ibeco_kit_<zestaw>_ready%` — true/false. Przykład hologramu:
```yaml
# a hologram: click — the kit, the last line — the countdown
click: kit:daily
text:
- '&b{t:hs-kit-click}'
- '%ibeco_kit_daily%'
- '&#F0B318{t:hs-kit-buy} - /ibkit daily-pay'
```

**Przejście z kitów CMI**
1. `/ibkits import cmi` — sam znajdzie `plugins/CMI/Kits` (lub `/ibkits import cmi <ścieżka>`).
2. Każdy kit CMI stanie się zestawem: przedmioty, zaklęcia, kolory, `Delay` → `repeat-hours`, `MoneyCost` → `price`, uprawnienie, komendy → akcje.
3. Istniejące nie są nadpisywane; zastąpić — `overwrite`.
4. W hologramach: `command:kit startib` → `kit:startib`, `%cmi_user_kitcd_startib%` → `%ibeco_kit_startib%`, `/kit startpay` → `/ibkit startpay`.

**Komendy admina (`ibeconomy.kits.admin`)**
- `/ibkits list`, `/ibkits reload`.
- `/ibkits give <gracz> <zestaw>`.
- `/ibkits reset <gracz> <zestaw>`.
- `/ibkits import cmi [plik] [overwrite]`.

**Aktualizacja z 1.4.6.** Zestawy z `config.yml` (`join-kits.kits`) same przejdą do `game/kits.yml` przy pierwszym starcie 1.4.7.

→ [Ustawienia](CONFIG.pl.md#join-kits)

<a id="setup-wizard"></a>
## 29. Kreator ustawień: `/ibe setup`

<p align="center"><img src="images/gallery/1.5.0-setup-editor.png" alt="Kreator ustawień, edytor w grze, przełączniki funkcji, zestawy, płatne komendy (1.5.0)" width="800"></p>

Plugin ma wiele ustawień, ale na start nie trzeba czytać ich wszystkich. **Kreator zadaje siedem pytań w jednym oknie**, a ty odpowiadasz myszką.

| Nr | Pytanie | Odpowiedzi | Co się zapisuje |
|---|---|---|---|
| 1 | Waluta | $ dolary, € euro, ₽, ₴, monety lub własna (PPM) | nazwa i symbol w `currencies/dollars.yml` |
| 2 | Pieniądze dla nowego | 0, 100, 500, 1000, 5000 lub własna liczba | `starting-balance` |
| 3 | Saldo | jedno na serwer / osobne na każdej mapie | `per-world-group`; światy same grupują się w mapy |
| 4 | Podatki | brak / lekkie (2% od przelewów) / surowe (5% + dochodowy i od bogactwa) | `pay.tax-percent`, `income-tax`, `wealth-tax` |
| 5 | Hub | który świat to hub albo brak huba | `no-income-maps`: tam nie da się zarobić |
| 6 | Język | każdy swój (jak w jego Minecrafcie) / jeden z 10 dla wszystkich | `use-player-language`, `language` |
| 7 | Funkcje | lista ponad 60 funkcji, każda z opisem: klik – włącz lub wyłącz. Kasyno, aukcja, zawody, pieniądze po śmierci… | `enabled` wybranych funkcji; gdy nie ma żadnej z map `death-loss.maps`, strata działa na wszystkich |

**To bezpieczne:**
- dopóki nie klikniesz **„Gotowe”**, nic się nie zmienia; **„Anuluj”** nie zmienia niczego;
- lista funkcji otwiera się w osobnym oknie: wybór jest zapamiętany, **„Wstecz”** wraca do pytań, a zapis następuje dopiero po **„Gotowe”** (w `/ibe editor` przełącznik działa od razu);
- każde pytanie zaczyna od **„Zostaw jak jest”** – pominięte zachowuje ustawienie;
- przed zapisem `config.yml` i plik waluty są kopiowane do `backups/setup-<data>/`;
- jeśli gracze mają już pieniądze, pytanie 3 jest zablokowane: po zmianie salda wyglądałyby na utracone.

**Przykład.** Nowy serwer ze światami `hub`, `survival`, `survival_nether`, `survival_the_end`. Odpowiedzi: 3 – osobne na każdej mapie, 5 – `hub`. Po „Gotowe” w configu będzie:

```yaml
world-groups:
  hub_group: ["hub"]
  survival_group: ["survival", "survival_nether", "survival_the_end"]
no-income-maps: ["hub"]
```

**Jak działają osobne pieniądze na każdej mapie.** Serwer ma Survival i Anarchię, każda z własnym netherem i endem. Wybierasz „osobne na każdej mapie” i klikasz „Gotowe” – plugin patrzy na światy i zapisuje:

```yaml
world-groups:
  survival_group: ["survival", "survival_nether", "survival_the_end"]
  anarchy_group: ["anarchy", "anarchy_nether", "anarchy_the_end"]
```

Teraz zwykły świat, nether i end Anarchii mają wspólny portfel, a Survival inny. Gracz z 5000 na Survivalu przyjdzie na Anarchię z pieniędzmi startowymi, a nie z 5000.

- Plugin **nie tworzy światów**, tylko grupuje istniejące i załadowane. Nie ma `anarchy_nether` – nie będzie go na liście.
- Nether i end są rozpoznawane **po nazwie**: `_nether`, `_the_end`, `_end`. Jeśli nether Anarchii nazywa się `hell`, stanie się osobną mapą `hell_group`; wpisz go ręcznie do `anarchy_group` i wykonaj `/ibe reload`.
- Hub będzie osobną mapą `hub_group`. Żeby nie dało się tam zarabiać, wybierz go w pytaniu 5.
- Wybierz dokładnie **„osobne na każdej mapie”**. Przy „Zostaw jak jest” grupy się nie zapiszą i wszystkie światy będą jedną mapą.
- Jeśli `world-groups` jest już wypełnione, kreator go nie rusza.

Po pierwszej instalacji admin zobaczy przy wejściu podpowiedź o kreatorze. Możesz uruchomić go ponownie w każdej chwili. Uprawnienie: `ibeconomy.admin`.

<a id="editor"></a>
## 30. Edytor w grze: `/ibe editor`

<p align="center"><a href="images/gallery/1.5.6-editor.png"><img src="images/gallery/1.5.6-editor.png" alt="Edytor i Cofnij: ostatnie działania, jeden klik cofa ostatnie" width="800"></a><br><sub>Edytor i Cofnij: ostatnie działania, jeden klik cofa ostatnie</sub></p>

Ceny, towary i zestawy **myszką, bez plików yml**. Zmiany działają od razu, komentarze w plikach zostają. Przycisk jest też w `/ibmenu admin`. Uprawnienie: `ibeconomy.admin`.

**Szybki sposób** (1.5.6). Spójrz na hologram, wieśniaka, posąg lub skrzynkę, przytrzymaj **Shift** i kliknij prawym: karta otworzy się od razu. Zawsze prawy przycisk, z czymkolwiek w ręce: hologramy, przyciski, wieśniacy, posągi, skrzynki i napisy domów. Usuniesz coś w ten sposób — okno po prostu się zamknie. Działa tylko u OP i osób z uprawnieniem `ibeconomy.quickedit`; u graczy nic się nie zmienia. Wyłącznik: `config.yml` → `quick-edit.enabled: false`.

| Sekcja | Co można |
|---|---|
| Ceny sprzedaży | Wszystkie przedmioty gry z wyszukiwaniem. Klik – nowa cena, PPM – nie kupuj, Shift+PPM – usuń wiersz. Przycisk mapy przełącza „wszystkie mapy” i ceny jednej mapy |
| Towary handlarzy | Sklepy-szablony i handlarze z własnymi towarami: ceny, sztuki, zapas, uzupełnianie, limit, uprawnienie. „Dodaj przedmiot z ręki” od razu ustawia dwukrotność ceny `/sell`. Sami wieśniacy są w „Wszyscy handlarze” |
| Wszyscy handlarze (1.5.6) | Wszyscy postawieni handlarze i pomocnicy: mapa, współrzędne i odległość, najbliżsi na początku. Klik — karta: teleport, przenieś tutaj, nazwa, mob, sklep, usuń. Limonkowy przycisk u góry stawia nowego. Uprawnienie `ibeconomy.trader.admin` |
| Hologramy (1.5.6) | Wszystkie hologramy z mapą, współrzędnymi i odległością, najbliższe na początku. Klik — otwórz: teleport do niego, Shift+klik — przenieś tutaj lub usuń. Ta sama lista: `/ibholo menu`; w `/ibholo list` każda linia ma przycisk [✖ usuń]. Uprawnienie `ibeconomy.holo` |
| Posągi topki (1.5.6) | Wszystkie posągi: miejsce, mapa, współrzędne i odległość. Klik — otwórz: teleport do niego, Shift+klik — usuń jeden lub całe podium. Uprawnienie `ibeconomy.statues.admin`. Można je też przenieść tutaj: Shift+lewy klik — całe podium, Shift+prawy — jeden posąg |
| Postaw hologram lub przycisk (1.5.6) | Wszystkie gotowe hologramy, potem wszystkie przyciski (ramka innego koloru, ikona przycisku). Stań w odpowiednim miejscu i naciśnij Shift+lewy klik — pojawi się nad tobą, nazwa dobierze się sama: `top-1`, `top-2`. Są ułożone w działach, każdy od nowego rzędu z ikoną po lewej: pieniądze, zabójstwa i czas gry, klany, zadania, kopalnie, sklepy, aukcja, ekonomia, kasyno, tablice i RTP. Przycisk mapy u góry wybiera, którą mapę pokazać: lewy klik — następna, prawy — poprzednia. Najedź kursorem, by przeczytać, co robi każdy |
| Postaw handlarza (1.5.6) | Wszyscy gotowi handlarze i pomocnicy. Stań w odpowiednim miejscu, patrz tam, gdzie ma patrzeć wieśniak, i naciśnij Shift+lewy klik. Nazwa dobierze się sama: `farmer-1`, `farmer-2`. Najedź kursorem, by przeczytać, co robi każdy |
| Postaw posągi topki (1.5.6) | Podium z trzech (1., 2., 3. miejsce): najbogatsi gracze w każdej walucie, klany według poziomu, pieniędzy, zabójstw i wygranych wojen. Stań w odpowiednim miejscu i patrz tam, gdzie mają patrzeć posągi: Shift+lewy klik — figury, Shift+prawy — duże głowy. Przycisk mapy u góry wybiera, czyją topkę pokazać |
| Zmień hologram (1.5.6) | Wszystkie przyciski po kolei: [karta hologramu](#editor-holo), [własne linie i style](#editor-lines), [gotowe przepisy](#editor-recipes) |
| Zmień wieśniaka (1.5.6) | Wszystkie przyciski po kolei: [karta wieśniaka](#editor-villager) |
| Skrzynki na mapie i Postaw skrzynkę (1.5.6) | Spójrz na skrzynię lub dowolny blok, otwórz „Postaw skrzynkę”, Shift+lewy klik — blok stanie się skrzynką, nazwa dobierze się sama: `donate-1`. Na liście postawionych: teleport, inna skrzynka, mapa, której pieniędzy używa, przenieś na inny blok, usuń. Uprawnienie `ibeconomy.case.admin` |
| Kopalnie i tartaki (1.5.6) | Weź [złoty toporek pluginu](#golden-axe), zaznacz dwa rogi, „Nowa kopalnia” → gotowy skład, kopia twojej budowli lub tartak, Shift+lewy klik. Dalej klikaniem: odnów teraz, czas, procent wykopania, rudy i ich udział (kliknij blok w swoim ekwipunku, aby go dodać), usuń. Uprawnienie `ibeconomy.mine.admin` |
| Nieruchomości (1.5.6) | Zaznacz dwa rogi [złotym toporkiem pluginu](#golden-axe), wybierz sprzedaż lub wynajem, cenę i walutę. Lista wszystkich domów z teleportem, właścicielem, ceną i priorytetem: [krok po kroku](#editor-realty) |
| Skopiuj mapę tutaj (1.5.7) | Kilka takich samych hubów: wszystko, co stoi w jednym, pojawi się w drugim jednym kliknięciem, także na innym serwerze — [krok po kroku](#editor-copy) |
| Przenoszenie rzeczy (1.5.8) | Gracze zabierają rzeczy na inną Anarchię za rubiny. Tu dodajesz mapy, ceny i wieśniaka — [krok po kroku](#item-transfer) |
| Menu (1.5.7) | Menu map i zegar w slocie 9: przestaw przycisk, zmień ikonę, nazwę i akcję, dodaj własny — [krok po kroku](#editor-menus) |
| Zadania, prace, nagrody (1.5.7) | Zadania, prace, rangi, nagrody za topy i ścieżka nowicjusza — [krok po kroku](#editor-rewards) |
| Szukaj w ustawieniach (1.5.7) | Wpisz słowo, a zobaczysz wszystkie ustawienia na ten temat, zmienisz je kliknięciem — [szczegóły](#editor-search) |
| Zmień rozmiar (1.5.7) | Nowe rogi [złotym toporkiem pluginu](#golden-axe) dla gotowego domu, kopalni lub tartaku — [krok po kroku](#editor-resize) |
| Co jest obok (1.5.6) | Wszystko w promieniu 15, 30, 60 lub 120 bloków od ciebie na jednej liście: hologramy, handlarze, posągi, skrzynki, kopalnie. Klik otworzy właściwe |
| Cofnij (1.5.6) | Zegar u góry przywraca to, co usunięto, przeniesiono, zmieniono lub postawiono — myszką albo komendą. Do 30 ostatnich czynności, każdy admin ma swoją listę, pamiętaną do restartu serwera. Po usunięciu na czacie jest też przycisk [↩ Przywróć], to samo co `/ibe editor undo`. Nie wracają: bloki zastąpione przez nową kopalnię i zmiany towarów w sklepie. Tam, gdzie prawy klik coś usuwa (podpis, cenę, uprawnienie, przedmiot nad hologramem), kolejny prawy klik to przywraca |
| Zestawy | Kliknij rzecz w swoim ekwipunku — doda się do zestawu z zaklęciami i nazwą, a ty ją zachowasz. Na rzeczy w zestawie: klik +1, prawy −1, Shift+klik — liczba, Shift+prawy — usuń. Albo cały ekwipunek ze zbroją. Cena, odnowienie, uprawnienie, „przy wejściu”, „osobno na każdej mapie” |
| Skrzynki | Nagrody, szanse i rzadkość, własne nagrody dla każdej mapy, cena i klucz — [przycisk po przycisku](#case-editor) |
| Kontrakty | Utwórz, zacznij teraz, zapisz jako szablon, zatrzymaj — [szczegóły](#contracts) |
| Kolekcje | Własne i gotowe zestawy rzeczy — [szczegóły](#collections) |
| Towary giełdy | Dodaj, usuń, ustaw cenę bazową |
| Płatne komendy | Cena dowolnej komendy: `50` lub `5 rubies` |
| Funkcje: wł / wył | Wszystkie funkcje pluginu z przełącznikiem |
| Język pluginu | Każdy swój (jak w jego Minecrafcie) lub jeden z 10 dla wszystkich, jednym klikiem. Komendą: `/ibe language pl`, z powrotem – `/ibe language auto` |
| Sprawdź ustawienia | `/ibe doctor`: znajduje błędy, niczego nie zmienia |
| Następna strona (1.6.0) | przepustka, wydarzenia, osiągnięcia, klany, kasyno i wszystko nowe: [Edytor, strona 2](#editor-page-2) |

**Przykład: zestaw VIP w minutę.** Załóż zbroję, weź rzeczy → `/ibe editor` → Zestawy → Nowy zestaw → napisz `vip` → Shift+klik „Weź cały mój ekwipunek” → uprawnienie `group.vip` → odnowienie `24`. Gracze odbierają go komendą `/ibkit vip`. Zaklęcia i nazwy zostają.

Gdy plugin prosi o liczbę, wpisz ją na czacie; `cancel` zostawia wszystko bez zmian.

**Wstecz i naprzód (1.5.7).** Na przycisku „Cofnij” lewy klik to krok wstecz, prawy — krok naprzód: ponawia to, co właśnie cofnięto. Podpowiedź pokazuje jedno i drugie. Nowe działanie kasuje drogę naprzód. Na czacie: `/ibe editor undo` i `/ibe editor redo`.

<a id="editor-place"></a>
### Stawianie: krok po kroku (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-place.png"><img src="images/gallery/1.5.6-place.png" alt="Hologramy, handlarze, posągi topu i skrzynki ułożone działami" width="800"></a><br><sub>Hologramy, handlarze, posągi topu i skrzynki ułożone działami</sub></p>

1. Wpisz `/ibe editor` i wybierz, co postawić: hologram lub przycisk, handlarza, posąg topki, skrzynkę.
2. Najedź na ikonę i przeczytaj, co robi. Przycisk mapy u góry wybiera, czyje pieniądze i topki pokazywać; wygodne w hubie.
3. Stań tam, gdzie ma to stać. Wieśniak i posąg patrzą tam, gdzie ty; przy skrzynce najpierw spójrz na skrzynię lub dowolny blok.
4. **Shift+lewy klik** na ikonie. Wszystko pojawia się od razu, nazwa tworzy się sama: `top-1`, `farmer-1`.
5. Teraz spójrz na to, przytrzymaj **Shift** i kliknij prawym: otworzy się karta. Złe miejsce? W karcie są „Przenieś tutaj” i „Teleport”.
6. Pomyłka? „Cofnij”, zegar u góry edytora, przywróci wszystko.

> **Cały serwer (1.5.7):** W hubie wybierz przyciskiem mapy „cały serwer”: rankingi policzą wszystkie mapy razem. [→](#whole-server)

> **To, co tu bezużyteczne, jest szare (1.5.7).** W hubie od razu widać, którzy osadnicy i które przyciski nic tam nie robią: nie ma tam dolarów, aukcji ani skrzyń. Wybierz mapę przyciskiem u góry (np. Anarchię), a aukcja, zadania, przepustka, skrzynie, kasyno i loteria staną się aktywne: klik w hubie otworzy te z Anarchii. Handlarze, bankier, magazyn i kowal pozostaną szarzy: działają z pieniędzmi i rzeczami mapy, na której stoją, więc stawiaj ich na tej mapie.

<a id="editor-lists"></a>
### Jak ułożone są listy (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-lists.png"><img src="images/gallery/1.5.6-lists.png" alt="Wszyscy handlarze i „Co jest obok”" width="800"></a><br><sub>Wszyscy handlarze i „Co jest obok”</sub></p>

- Każdy dział zaczyna się od nowego rzędu. Ikona przy lewej krawędzi to jego nazwa: najedź na nią. Długi dział ciągnie się w następnym rzędzie z tą samą ikoną, strzałki na dole zmieniają stronę.
- Topy dnia, tygodnia i całego czasu stoją obok siebie.
- U góry okna „Hologramy: postaw”: przywieszka pokazuje hologramy, drewniany przycisk — przyciski, a mapa wybiera, czyje pieniądze i topy pokaże nowy hologram.
- „Hologramy” to te już postawione. Lej u góry zmienia kolejność: „najbliższe pierwsze” albo „według działów”.
- „Posągi topki”: 1., 2. i 3. miejsce jednego podium stoją razem i jest podpisane, który to top.
- „Wszyscy handlarze” i „Co jest obok” pokazują najbliższe jako pierwsze. Kompas u góry okna „Co jest obok” zmienia odległość: 15, 30, 60 lub 120 bloków.
- Najedź na dowolną ikonę: przeczytasz, co robi, i krótką nazwę do komend, na przykład `online-top-week`.

**Hologramy**

| Dział | Co w nim jest |
|---|---|
| Topki pieniędzy | Najbogatsi `top` · Zarobki dnia `day` · Zarobki tygodnia `week` · Topka pieniędzy: 3 strony `tops` · Nagrody topki pieniędzy `toprewards` · Galeria sław `halloffame` · Galeria sław całego serwera `halloffame-server` |
| Zabójstwa i czas gry | Topka zabójstw: 3 strony `kills-top` · Topka zabójstw: dziś `kills-top-day` · Topka zabójstw: tydzień `kills-top-week` · Topka zabójstw: cały czas `kills-top-all` · Nagrody za głowy `bounties` · Nagrody za topki `awards` · Topka czasu gry: 3 strony `online-top` · Topka czasu gry: dziś `online-top-day` · Topka czasu gry: tydzień `online-top-week` · Topka czasu gry: cały czas `online-top-all` |
| Klany | Klany: poziom `clans-top` · Klany: najbogatsze `clans-money` · Klany: zabójstwa `clans-kills` · Klany: wygrane wojny `clans-wins` · Trwające wojny klanów `clan-wars` · Klany: najlepsi zeszłego sezonu `clans-fame` |
| Zadania i nagrody | Codzienna nagroda `daily` · Zadania `quests` · Najlepsi w zadaniach `quests-top` · Karnet sezonowy `pass` · Kontrakty `contracts` · Topka osiągnięć `achievements` |
| Kopalnie i tartaki | Kopalnia `mine` · Kopalnia z poziomem gracza `mine-level` · Tartak `sawmill` |
| Sklepy donacyjne | Sklep donacyjny `shop` · Sklep VIP `shop-vip` · Sklep Legend `shop-legend` · Sklep dla wszystkich `shop-mixed` · Przedmioty bojowe `shop-battle` |
| Aukcja i giełda | Aukcja `auction` · Najlepsi sprzedawcy aukcji `auction-top` · Aukcja na żywo `liveauction` · Ceny giełdy `market` · Zlecenia kupna `orders` · Rynek donacyjny `dmarket` |
| Ekonomia i domy | Twoje pieniądze `balance` · Ekonomia mapy `economy` · Skarbiec `treasury` · Kursy walut `exchange` · Domy na sprzedaż `realty` · Cel serwera `goal` · Wydarzenie ekonomiczne `eco-event` |
| Kasyno i loteria | Kasyno: najlepsi gracze `casino` · Rzut monetą `coinflip` · Jackpot `jackpot` · Crash `crash` · Ruletka `roulette` · Loteria `lottery` |
| Tablice, portale, RTP | Losowy teleport (RTP) `rtp` · Tablica huba `world-hub` · Portal: Survival `world-survival` · Portal: Anarchia `world-anarchy` · Powitanie `welcome` · Tablica informacyjna `info` · Odliczanie do wydarzenia `event` |
| Własne | Własny hologram `custom` |

**Przyciski**

| Dział | Co w nim jest |
|---|---|
| Pieniądze i bank | `bank` · `deposits` · `pay` · `exchange` · `history` · `account` · `mapmoney` · `moveitems` · `insurance` · `loan` · `lend` · `coins` · `banknote` · `payrequest` · `promo` · `sell` · `sellchest` · `buyer` |
| Sklepy | `shop` · `store` · `ranks` · `rankperks` · `kits` · `kit` · `privat-shop` · `privats` · `stickers` · `smith` · `drinks` · `realty` |
| Aukcja i giełda | `auction` · `liveauction` · `dmarket` · `market` · `orders` · `findshop` · `myshops` · `mail` · `trade` |
| Topki i statystyki | `top` · `tops` · `topkills` · `toponline` · `clantop` · `toprewards` · `halloffame` · `mystats` |
| Zadania i nagrody | `daily` · `quests` · `pass` · `contracts` · `achievements` · `collections` · `goals` · `events` · `boosters` · `bounty` · `referral` · `vote` |
| Prace | `jobs` · `job` |
| Skrzynki | `case` |
| Kasyno i loteria | `casino` · `lottery` |
| Menu i teleporty | `menu` · `clan` · `storage` · `helper` · `spawn` · `hub` · `world` · `rtp` · `open` · `arena` · `arenaleave` · `duel` · `mapevents` · `contest` · `boss` · `courier` · `battleitems` |
| Sklepy handlarzy | `trader` |
| Własne | `command` · `console` |

**Handlarze**

| Dział | Co w nim jest |
|---|---|
| Sklepy z towarami | Skupujący rudy `ore-buyer` · Rolnik `farmer` · Rybak `fisher` · Myśliwy `hunter` · Drwal `lumberjack` · Kowal `blacksmith` · Budowniczy `builder` · Wszystko do domu `home-goods` |
| Otwierają menu | Bankier `banker` · Kantor `exchanger` · Agent nieruchomości `realtor` · Bloki działek `privat-seller` · Loteria `lottery` · Krupier `croupier` · Handlarz monetami `coin-merchant` · Licytator `auctioneer` · Listonosz `postman` · Przewodnik `guide` · Klany `clan-keeper` · Przywileje `rank-seller` · Przenoszenie rzeczy `item-mover` (1.5.8) · Zadania `quest-giver` · Przepustka sezonowa `pass-keeper` · Herold `event-herald` · Sklep donacji `shop-clerk` · Sklep `store-seller` · Strażnik skrzynek `case-keeper` · Skupujący `buyer` · Skup surowców `resource-buyer` · Magazynier `storekeeper` · Kowal `enchanter-smith` · Barman `bartender` · Łowca nagród `bounty-hunter` · Ubezpieczyciel `insurance-agent` · Dzienny prezent `daily-gift` · Arena PvP `arena-keeper` · Wyjście `arena-exit` · Pojedynki `duelist` · Wydarzenia `event-keeper` · Kurier `courier` (1.6.0) |
| Dają zadania | Górnik Gleb `quest-miner` · Leśnik Jefim `quest-forester` · Farmerka Marfa `quest-farmer` · Rybak Nazar `quest-fisher` · Łowca Zachar `quest-hunter` |
| Zatrudniają | Urząd pracy `job-center` · Leśniczy `job-woodcutter` · Sztygar `job-miner` · Gospodarz `job-farmer` · Gajowy `job-hunter` · Stary rybak `job-fisher` · Brygadzista `job-builder` · Mistrz kopaczy `job-terraformer` · Mistrz kuźni `job-weaponsmith` · Stary mag `job-enchanter` |

<a id="editor-holo"></a>
### Karta hologramu: wszystkie przyciski (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-cards.png"><img src="images/gallery/1.5.6-cards.png" alt="Karta hologramu i karta wieśniaka" width="800"></a><br><sub>Karta hologramu i karta wieśniaka</sub></p>

Przyciski to też hologramy i mają taką samą kartę. Klik zmienia wartość w przód, prawy klik w tył.

| Przycisk | Co robi |
|---|---|
| Tekst | Zmień tytuł, dodaj, edytuj, przesuń i usuń linie. W topce linie są pod tytułem. Klik — otwórz |
| Wierszy w topce | Ile miejsc pokazać, od 1 do 30. Tylko dla topek i list. Klik — więcej, prawy — mniej |
| Rozmiar | Cały hologram większy lub mniejszy, od 0.3 do 5. Zwykle 1. Klik — więcej, prawy — mniej |
| Mapa | Czyje pieniądze i topki pokazać. Klik — następne, prawy — poprzednie |
| Waluta | Dla topek pieniędzy: którą walutę pokazać. Klik — następne, prawy — poprzednie |
| Przedmiot u góry | Kliknij rzecz w swoim ekwipunku — zawiśnie nad tekstem. Klik — jak w szablonie; Prawy klik — bez przedmiotu; Jeszcze raz prawy klik — przywróć |
| Po kliknięciu | Co się otworzy po kliknięciu hologramu. Klik — wybierz z listy; Prawy klik — jak w szablonie; Shift+prawy klik — nic; Jeszcze raz prawy klik — przywróć |
| Przycisk otwiera | Co się stanie, gdy gracz kliknie. Klik — wybierz z listy |
| Patrzy | Obraca się do gracza, stoi nieruchomo lub patrzy na północ, południe, wschód, zachód. Nieruchomo — zwrócony tam, gdzie stoisz. Klik — następne, prawy — poprzednie; Shift+klik — od razu nieruchomo |
| Tekst z obu stron | Nieruchomego hologramu nie widać z tyłu. Włącz, a tekst będzie czytelny także od tyłu. Klik – przełącz |
| Styl tytułu | Połysk, gradient, fala, tęcza lub nic. Dla gotowego i własnego tytułu. Klik — wybierz z listy |
| Kolor tła | Ciemne, niebieskie, czerwone, zielone, fioletowe lub brak. Klik — następne, prawy — poprzednie |
| Rodzaj tła | Jednolite — jedno tło pod całym tekstem. Wierszami — każda linia ma swój pasek o szerokości tekstu. Osobiste hologramy tylko jednolite. Klik — następne, prawy — poprzednie |
| Przerwa między liniami | Przezroczysty pasek między liniami, w częściach linii. Najlepiej 0.1–0.2. Klik — następne, prawy — poprzednie |
| Odstęp po bokach | Puste tło po lewej i prawej stronie tekstu, w pikselach. Klik — następne, prawy — poprzednie |
| Odstęp u góry | Podnosi tło nad tekstem, w liniach. 0.3 zakryje znaki wysokich liter: Ó, Ż, Ś. Klik — następne, prawy — poprzednie |
| Odstęp u dołu | Przedłuża tło pod tekstem, w liniach. Klik — następne, prawy — poprzednie |
| Ruch przedmiotu | Co robi przedmiot nad tekstem. Klik — następne, prawy — poprzednie |
| Ruchome kolory | Mieniące się tytuły i inna animacja tekstu. Klik – przełącz |
| Podpowiedź „kliknij” | Linia „Kliknij, aby otworzyć” na dole. Samo kliknięcie nadal działa. Klik – przełącz |
| Czas wydarzenia | Do kiedy trwa odliczanie. Klik — napisz na czacie |
| Pokazuje | Którą kopalnię lub cel serwera. Klik — następne, prawy — poprzednie |
| Przenieś tutaj | Stanie tam, gdzie teraz jesteś. Shift+klik — przenieś |
| Usuń hologram | Zniknie z mapy. Można przywrócić przyciskiem „Cofnij”. Shift+klik — usuń |
| Cofnij | Hologramy, handlarze, posągi, skrzynki, kopalnie. Pamięta do restartu serwera. Klik — cofnij ostatnie |

<a id="editor-lines"></a>
### Własne linie, kolory i style (1.5.6)

- Otwórz kartę → „Tekst”. „Dodaj linię” dodaje linię: napisz ją na czacie. Dodaną linię można zmienić, przesunąć wyżej i usunąć; podpowiedź na niej mówi jak.
- **Kolory** pisze się w tekście: `&aZielony`, `&c&lCzerwony gruby`, `&#FF8800Pomarańczowy`. Format stoi po kolorze: `&e&l`, nie `&l&e`.
- **Kilka linii naraz:** `Pierwsza linia\nDruga linia`.
- **Styl jednej linii:** kliknij ją prawym i wybierz: zwykła biała, złota, lodowa, ognista, tęcza, czerwone pulsowanie jak na Anarchii i inne. Każda linia ma swój.
- Linia pokazuje albo twoje kolory, albo styl. Wpiszesz nowy tekst z kolorami, to zostaną kolory.
- Tytuł to pierwsza linia, jego styl zmienia „Styl tytułu”.

<a id="editor-villager"></a>
### Karta wieśniaka: wszystkie przyciski (1.5.6)

Przyciski tła, odstępów, rozmiaru i kierunku działają tak samo jak w karcie hologramu.

| Przycisk | Co robi |
|---|---|
| Imię | Gotowe imię jest tłumaczone dla każdego, własne jest takie samo w każdym języku. Klik — napisz na czacie |
| Podpis | Linia pod imieniem nad głową. Klik — napisz na czacie; Prawy klik — usuń; Jeszcze raz prawy klik — przywróć |
| Mob | Wieśniak, piglin, lis — dowolny mob. Klik — wybierz z listy |
| Zawód | Tylko ubranie, towary bez zmian. Klik — wybierz z listy |
| Strój z biomu | Równiny, pustynia, dżungla, śnieg i inne. Klik — następne, prawy — poprzednie |
| Dziecko | Mały wieśniak lub mob. Klik – przełącz |
| Patrzy na graczy | Obraca głowę do najbliższego gracza. Klik – przełącz |
| Nad głową | Cały napis; tylko nazwa z połyskiem i tłem; plakietka z gry (jeden kolor, bez tła) albo nic. Klik — następne, prawy — poprzednie |
| Podpowiedź „kliknij” | Ostatnia linia nad głową. Klik – przełącz |
| Styl nazwy | Połysk, gradient, fala, tęcza albo nic. Działa z gotową nazwą i z własną. Klik — wybierz z listy |
| Otwiera | Co się stanie po kliknięciu wieśniaka. Klik — wybierz z listy |
| Przenieś tutaj | Stanie tam, gdzie teraz jesteś. Shift+klik — przenieś |
| Cofnij | Hologramy, handlarze, posągi, skrzynki, kopalnie. Pamięta do restartu serwera. Klik — cofnij ostatnie |

<a id="editor-recipes"></a>
### Gotowe przepisy (1.5.6)

- **Tabliczka na środku placu czytelna z obu stron.** „Patrzy” → na północ → „Tekst z obu stron” → wł.
- **Tablica z zasadami.** Postaw hologram `info` → „Tekst” → wpisz tytuł i linie, na przykład `&eNie niszcz\n&eBądź miły` → prawym klikiem nadaj linii styl.
- **Nad wieśniakiem tylko ładna nazwa.** Karta wieśniaka → „Nad głową” → klikaj, aż będzie „tylko nazwa, ze stylem” → „Styl nazwy”.
- **Pasek pod każdą linią z przerwą między nimi.** „Rodzaj tła” → wierszami → „Przerwa między liniami” → 0.1 lub 0.2 → „Odstęp po bokach” → 4.
- **Litery wystają poza tło albo tekst dotyka krawędzi.** „Odstęp u góry” → 0.3, „Odstęp po bokach” → 8.
- **Bez linii „Kliknij, aby otworzyć”.** „Podpowiedź „kliknij”” → wył. Kliknięcie nadal działa.
- **Trzy topki czasu gry obok siebie.** Postaw `online-top-day`, `online-top-week` i `online-top-all`.
- **Trzy topy zabójstw obok siebie (1.5.7).** Postaw `kills-top-day`, `kills-top-week` i `kills-top-all`.
- **Drugi taki sam hub (1.5.7).** Wejdź do niego → „Skopiuj mapę tutaj” → pierwszy hub → Shift+klik. [Szczegóły](#editor-copy).
- **Kopalnia ze skupem obok.** [Złoty toporek](#golden-axe) → dwa rogi → [Kopalnia lub tartak] → mieszanka, Shift+lewy klik. Stań tam, gdzie ma być tabliczka: karta kopalni → „Postaw hologram”. Potem stań obok kopalni: „Postaw handlarza” → „Skup surowców”. Gracze kopią i od razu sprzedają.
- **Plac z topami.** Postaw `top`, `kills-top`, `online-top`, a między nimi `awards`: pokazuje, co dostają pierwsze miejsca. W każdej karcie „Patrzy” → właściwa strona. Potem „Postaw posągi topki”: podium przed każdą tablicą.
- **Strefa losowej teleportacji (RTP).** Stań nad dołem lub przy portalu i postaw `rtp`. To tylko tabliczka: teleportuje twój plugin RTP.
- **Top innej mapy w hubie.** „Postaw hologram lub przycisk” → mapa u góry → wybierz mapę → Shift+lewy klik. Hologram stoi w hubie, a pokazuje pieniądze i topy wybranej mapy.
- **Znaleźć zgubiony hologram.** „Hologramy” → lej → „według działów” → kliknij go → „Teleportuj się”.

<p align="center"><a href="images/gallery/1.5.6-tops.png"><img src="images/gallery/1.5.6-tops.png" alt="Podia najbogatszych i klanów; topy i nagrody za nie" width="800"></a><br><sub>Podia najbogatszych i klanów; topy i nagrody za nie</sub></p>

<p align="center"><a href="images/gallery/1.5.6-hub.png"><img src="images/gallery/1.5.6-hub.png" alt="Tablica huba, handlarz na straganie, strefa RTP" width="800"></a><br><sub>Tablica huba, handlarz na straganie, strefa RTP</sub></p>

<a id="editor-mines"></a>
### Kopalnie i tartaki: krok po kroku (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-mine.png"><img src="images/gallery/1.5.6-mine.png" alt="Kopalnia ze skupem; hologramy kopalni i tartaku z poziomem samego gracza" width="800"></a><br><sub>Kopalnia ze skupem; hologramy kopalni i tartaku z poziomem samego gracza</sub></p>

<a id="golden-axe"></a>
> **Złoty toporek pluginu — jak go zdobyć.** Dwa sposoby, toporek jest ten sam:
>
> - najszybszy: wpisz `/ibmine wand`;
> - albo myszką: `/ibe editor` → „Kopalnie i tartaki” lub „Nieruchomości” → „Weź złoty toporek pluginu”.
>
> Nazywa się „Toporek do zaznaczania · IB Economy”. Zwykła drewniana albo złota siekiera ze skrzyni niczego nie zaznaczy: rogi stawia tylko ten. **Lewy klik** na blok — róg 1, **prawy** — róg 2. Działa też zaznaczenie WorldEdit. Kto może go wziąć: operatorzy albo nadaj uprawnienie `ibeconomy.mine.admin` do komendy i `ibeconomy.admin` do edytora. Inny wygląd — `mines.wand-item` w `game/mines-settings.yml`.

1. `/ibe editor` → Weź [złoty toporek pluginu](#golden-axe): komendą `/ibmine wand` albo tutaj „Kopalnie i tartaki” → „Weź złoty toporek pluginu”. Lewy klik na blok zaznacza jeden róg, prawy — przeciwległy. Dwa rogi tworzą pudełko: wszystko między nimi stanie się kopalnią.
2. Gdy oba rogi są zaznaczone, czat zapyta, co tu postawić: kliknij [Kopalnia lub tartak]. To samo okno jest w edytorze: „Nowa kopalnia”.
3. Najedź na mieszankę i przeczytaj, co w niej jest. **Shift+lewy klik** tworzy kopalnię, nazwa dobiera się sama: `mine-1`.
4. Kopalnia zbudowana ręcznie? Wybierz kopię: każdy blok zostanie zapamiętany i przywrócony dokładnie tak samo.
5. Dla tartaku zaznacz miejsce, **gdzie drzewa już stoją**, i wybierz las. Drzewa plugin znajdzie sam.
6. Lista pokazuje wszystkie kopalnie i tartaki, odległość i ile zostało. Przycisk „Pokaż” zostawia tylko kopalnie albo tylko tartaki. Klik otwiera kartę.
7. Teleport stawia cię na twardym gruncie, 2 bloki obok, twarzą do kopalni.

**Hub lub spawn jest chroniony przez WorldGuard?** Nic nie trzeba ustawiać ręcznie. Kopalnia wewnątrz innego regionu otwiera tylko siebie: gracze mogą w niej kopać, ale nie stawiać, a wszystko wokół pozostaje chronione. Plugin sam tworzy region `ibe-mine-<nazwa>` z priorytetem wyższym niż region wokół. Kopalnia już tam stała i nie działała: otwórz jej kartę i włącz „Działa na chronionym terenie”. Tartak działa sam na każdym chronionym terenie. Nie chcesz tego: `mines.open-in-regions: false` w `game/mines-settings.yml`.

| Przycisk | Co robi |
|---|---|
| Odnów teraz | Przywraca całą rudę, gracze w środku trafią na górę. |
| Postaw hologram (1.5.6) | Shift+lewy klik — hologram tej kopalni pojawi się tam, gdzie stoisz: pozostała ruda, licznik i własny poziom gracza. Shift+prawy klik — to samo bez poziomu. Karta tartaku ma taki sam przycisk |
| Odnawia się co, min | 0 — nigdy według czasu. Klik — +5, prawy — −5; Z Shift — po 1 |
| Odnawia się po wykopaniu | Razem z czasem: co nastąpi wcześniej. 0 — tylko według czasu. Klik — +5, prawy — −5; Z Shift — po 1 |
| Rudy i bloki | Z czego składa się kopalnia i ile czego. Klik — otwórz |
| Zapamiętaj ponownie | Zmieniono kopalnię ręcznie — plugin zapamięta ją taką, jaka jest. Shift+klik |
| Działa na chronionym terenie | Wł. — gracze kopią w tej kopalni, nawet gdy hub lub spawn jest chroniony. Stawiać nie wolno, wokół bez zmian. Klik – przełącz |
| Priorytet | Musi być wyższy niż regionu wokół. Klik — +5, prawy — −5; Z Shift — po 1 |
| Usuń kopalnię | Bloki zostaną, tylko przestanie się odnawiać. Można przywrócić przyciskiem „Cofnij”. Shift+klik — usuń |

<a id="editor-realty"></a>
### Nieruchomości: sprzedaż i wynajem myszką (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-realty.png"><img src="images/gallery/1.5.6-realty.png" alt="Nowy dom na sprzedaż i napis na jego ścianie" width="800"></a><br><sub>Nowy dom na sprzedaż i napis na jego ścianie</sub></p>

1. Potrzebny jest plugin WorldGuard 7: chroni dom i pozwala budować w nim tylko kupującemu.
2. Weź [złoty toporek pluginu](#golden-axe) (`/ibmine wand`) i zaznacz dwa przeciwległe rogi domu. Mieszkanie — od podłogi do sufitu; dla działki wystarczą dwa rogi na ziemi, potem ustaw „Wysokość” na „od dołu do nieba”.
3. Na czacie kliknij [Nieruchomość] albo `/ibe editor` → „Utwórz nieruchomość”.
4. Wybierz sprzedaż lub wynajem. Przy wynajmie ustaw też liczbę dni: cena obejmuje je wszystkie.
5. Wybierz walutę: dolary, rubiny lub inną swoją. Każda waluta ma tu własną cenę, więc 10 000 dolarów nigdy nie zmieni się w 10 000 rubinów.
6. Cenę zmieniasz czerwonym i zielonym przyciskiem. „Krok ceny” to ile zmienia jeden klik: 1, 5, 10, 50, 100, 500, 1000 i dalej. Shift+klik to dziesięć kroków. Możesz też kliknąć cenę i wpisać liczbę.
7. Kliknij zielony blok, aby utworzyć. Gracze od razu zobaczą dom w `/realty` i tam go kupią.
8. Późniejsza zmiana: `/ibe editor` → „Nieruchomości” → dom. Dopóki nie klikniesz „Zapisz”, gracze widzą starą cenę.

- **„Na sprzedaż” z każdej strony.** Nowy dom sam dostaje cztery napisy: pośrodku każdego boku, na zewnątrz, na wysokości drugiego bloku, z nazwą i ceną. Gdy przeszkadza ściana sąsiada, napis przesuwa się w bok. Klik gracza kupuje lub wynajmuje, Shift+prawy klik admina otwiera kartę. Dopóki dom jest zajęty, napisów nie ma. Jeden dom: „Napisy na bokach” w jego karcie; wszystkie: tabliczka u góry listy. Domy sprzed 1.5.6 nie mają napisów, póki ich nie włączysz. Strony, wysokość i wygląd: `land/realty.yml` → `realty.label`, szablon `house` w `holograms-templates.yml`.
- **Wewnątrz innego chronionego terenu** (hub, miasto, czyjaś działka). Z priorytetem 0 tam nie stanie: okno pokaże, który region przeszkadza i jaka liczba wystarczy. Podnieś „Priorytet”, a stanie w środku. Jeden klik to 5, z Shift 1.
- **Mieszkania w bloku.** Sam budynek może pozostać zwykłym chronionym regionem z priorytetem 25, nie trzeba go sprzedawać. Zaznacz jedno mieszkanie od podłogi do sufitu, ustaw priorytet 30 i utwórz, potem następne: cena, waluta i priorytet zostają. Kupujący buduje tylko w swoim mieszkaniu.
- **Dom już kupiono.** Cena domu kupionego na zawsze już się nie zmienia. „Odbierz właścicielowi” zwalnia go; pieniądze same nie wracają.
- **Usunięcie** zabiera też region WorldGuard zrobiony przez edytor. Bloki i twoje własne regiony zostają. „Cofnij” przywraca wszystko.

| Przycisk | Co robi |
|---|---|
| Sprzedaż czy wynajem | Sprzedaż — kupione raz na zawsze. Wynajem — płaci się za kilka dni, potem znów wolne. Klik – przełącz |
| Waluta | Każda waluta ma tu własną cenę. Klik — następne, prawy — poprzednie |
| Cena | Zmieniaj przyciskami po bokach albo wpisz własną liczbę. Klik — napisz na czacie |
| Krok ceny | O ile zmienia jeden klik: 1, 5, 10, 50, 100, 500, 1000, 5000… Klik — więcej, prawy — mniej |
| Wynajem na | Cena obejmuje wszystkie te dni. Gracz może przedłużyć wynajem. Klik — +1, prawy — −1; Z Shift — po 7 |
| Priorytet | Który region wygrywa przy nakładaniu: ten z większą liczbą. Klik — +5, prawy — −5; Z Shift — po 1 |
| Wysokość | Jak zaznaczono — dla mieszkania lub piętra. Od dołu do nieba — dla działki: wystarczą dwa rogi na ziemi. Klik – przełącz |
| Nazwa | Gracze widzą ją na liście. Dobiera się sama, można wpisać własną. Klik — napisz na czacie |
| Napisy na bokach | „Na sprzedaż” i cena pośrodku każdego boku, na zewnątrz. Klik kupuje. Zajęty — znikają, wolny — wracają. Klik – przełącz |
| Odbierz właścicielowi | Dom znów będzie wolny. Pieniądze nie wracają: w razie potrzeby daj sam — /eco give. Shift+klik |
| Zapisz | Dopóki nie naciśniesz, gracze widzą starą cenę. |
| Usuń | Znikną ogłoszenie i jego region WorldGuard, bloki zostaną. Można to cofnąć. Shift+klik — usuń |

<a id="editor-resize"></a>
### Zmień rozmiar domu, kopalni lub tartaku (1.5.7)

Dom urósł albo kopalnia jest szersza? Nie trzeba usuwać i tworzyć od nowa.

1. `/ibe editor` → „Nieruchomości” albo „Kopalnie i tartaki” → właściwy dom lub kopalnia → „Zmień rozmiar”. Złoty toporek pluginu jest już w twojej ręce.
2. Zaznacz dwa **nowe** przeciwległe rogi: lewy klik — pierwszy, prawy — drugi.
3. Na czacie pojawi się przycisk **[Zmień rozmiar: …]**. Kliknij go, a rozmiar się zmieni. To samo z karty: Shift+lewy klik w „Zmień rozmiar”.

| Co | Co zostaje, a co się zmienia |
|---|---|
| Dom | Zostają nazwa, cena, właściciel, czas wynajmu i flagi WorldGuard. Tabliczki „Na sprzedaż” same przejdą na nowe ściany. Jeśli dom jest zajęty, zmieni się też teren właściciela |
| Kopalnia z gotowej mieszanki | Wszystko wewnątrz nowych rogów stanie się rudą. Co zostało na zewnątrz, jest nietknięte |
| Kopalnia jako kopia twojej budowli | Zapamięta bloki wewnątrz nowych rogów takie, jakie są teraz |
| Tartak | Znajdzie drzewa wewnątrz nowych rogów od nowa |

- Przeszkadza inny region? Podnieś „Priorytet” domu powyżej niego, kliknij „Zapisz” i spróbuj ponownie.
- Zmiana zdania — „Cofnij”, zegar na górze edytora.
- Cofnięcie nowego rozmiaru kopalni przywraca też bloki: wszystko wygląda jak przedtem.

<a id="editor-copy"></a>
### Kilka takich samych hubów: skopiuj mapę (1.5.7)

Jeden hub jest urządzony, a obok stoją dwa takie same i puste? Hologramy, przyciski, kupcy, posągi, skrzynki, kopalnie i tartaki pojawią się tam jednym kliknięciem.

<p align="center"><a href="images/gallery/1.5.7-copy.png"><img src="images/gallery/1.5.7-copy.png" alt="Który hub kopiować · Co i gdzie" width="700"></a><br><sub>Który hub kopiować · Co i gdzie</sub></p>

**Na jednym serwerze**

1. Wejdź do **pustego** huba — tam, gdzie wszystko ma stanąć.
2. `/ibe editor` → „Skopiuj mapę tutaj”. Wybierz hub, z którego kopiujesz: pod każdym jest napisane, ile czego tam stoi.
3. Coś jest niepotrzebne? Kliknij ikonę, a się wyłączy.
4. „Gdzie”: wybierz, jak pasują do siebie budowle (tabela niżej).
5. **Shift+klik** w „Wklej do …”. Gotowe.

| Gdzie postawić | Kiedy wybrać |
|---|---|
| „te same współrzędne” | Świat drugiego huba skopiowano jako folder: wszystko ma te same współrzędne |
| „od spawnu do spawnu” | Budowla ta sama, ale wklejona gdzie indziej, a spawn jest w tym samym punkcie budowli |
| „od miejsca, gdzie stoisz” | Spawn jest inny. Stań tam, gdzie w pierwszym hubie jest spawn, tylko w nowej budowli, i otwórz okno |

**Nazwy dopasowują się same.** Kopiujesz `Anarchy_Hub` do `Anarchy_Hub3` — hologram przypisany do `Anarchy_Hub` będzie przypisany do `Anarchy_Hub3`, przycisk „idź do świata” też. Wspólne topy i pieniądze Anarchii zostają wspólne: jest tam wpisana grupa map, a nie hub. Dla komend plugin weźmie następną wolną nazwę: `top-1` → `top-2`.

- Co już stoi w tym samym miejscu nowego huba, nie zostanie postawione drugi raz. Dodałeś coś w pierwszym hubie — po prostu kliknij jeszcze raz.
- Domy nie są kopiowane: mają właścicieli.
- Tartak nie stawia drzew: znajduje te, które już stoją w nowym hubie. Nie ma ich tam — plugin o tym napisze i nie utworzy tartaku.
- „Cofnij” usuwa całą kopię naraz. Tam, gdzie były kopalnie, wrócą dawne bloki, nawet skrzynie z zawartością. Działa do restartu serwera.
- Potrzebne jest wszystkie pięć uprawnień: `ibeconomy.holo`, `ibeconomy.trader.admin`, `ibeconomy.statues.admin`, `ibeconomy.case.admin`, `ibeconomy.mine.admin`.

**Huby na różnych serwerach** (sieć Velocity lub BungeeCord)

1. Na serwerze z gotowym hubem stań w nim, otwórz to samo okno i zrób **Shift+klik** w „Zapisz kopię … do pliku”. Powstanie plik `plugins/IBEconomy/copies/<świat>.yml`.
2. Przenieś ten plik na drugi serwer do folderu `plugins/IBEconomy/copies`. Nie ma go — utwórz. Restart nie jest potrzebny.
3. Na drugim serwerze wejdź do nowego huba i otwórz „Skopiuj mapę tutaj”. Plik jest na liście po światach.
4. Dalej jak na jednym serwerze: wybierz go, co kopiować, gdzie postawić, wklej.

- Oba serwery muszą mieć wersję 1.5.7 lub nowszą.
- Masz **własne** skrzynki albo szablony hologramów? Przenieś też `cases/cases-templates.yml` i `holograms/holograms-templates.yml`, inaczej plugin napisze na czacie, czego nie znalazł, i pominie tylko to.
- Topy i pieniądze są wspólne, jeśli serwery korzystają z jednej bazy: [jak to zrobić](NETWORK.pl.md).

<a id="editor-menus"></a>
### Menu i zegar w slocie 9 myszką (1.5.7)

Plików w folderze `menus/` nie trzeba już otwierać.

<p align="center"><a href="images/gallery/1.5.7-menus.png"><img src="images/gallery/1.5.7-menus.png" alt="Menu huba w edytorze, jego ustawienia, kolor tytułu i wypełnienie pustych pól" width="700"></a><br><sub>Menu huba w edytorze, jego ustawienia, kolor tytułu i wypełnienie pustych pól</sub></p>

1. `/ibe editor` → „Menu”. Są tu wszystkie menu: `hub`, `anarchy`, `survival`, wybór serwera i twoje. Klik — edytuj, prawy klik — otwórz jak gracz.
2. Menu otwiera się **takie, jakie widzą gracze**. Zmieniaj je na miejscu:

| Działanie | Co się stanie |
|---|---|
| Klik w przycisk | Jego karta |
| Klik w puste pole | Nowy przycisk w tym miejscu |
| Shift+klik w przycisk, potem klik w inne pole | Przestawienie. Jeśli jest tam już przycisk, zamienią się miejscami |
| Shift+prawy klik | Usunięcie przycisku z tego pola |
| „Samo menu” | Tytuł, Rzędy, [Gdzie otwiera się to menu](#menu-maps), Ramka, Wypełnienie pustych pól |
| „Zobacz jak gracz” | Prawdziwe menu, żeby sprawdzić |

3. W karcie przycisku: „Nazwa”, „Wiersze pod nazwą”, „Ikona”, „Dowolny klik”, „Uprawnienie”, „Ilość”, „Świeci”. Żeby zmienić ikonę, **kliknij przedmiot w swoim ekwipunku** pod oknem.
4. „Dowolny klik” — co robi przycisk: lista wszystkich akcji pluginu z opisami. Pierwsza to „Własna komenda”: wpisujesz tam komendę dowolnego pluginu. Ikona, nazwa i opis przychodzą razem z akcją: [szczegóły](#menu-buttons).
5. „Nowe menu”: wpisz krótką nazwę literami łacińskimi i masz puste menu. Otworzysz je przez `/ibmenus open <nazwa>` albo dowolnym przyciskiem, hologramem czy wieśniakiem z akcją `open:<nazwa>`.

**Przykład: przycisk warpu.** Klik w puste pole → klik w diamentowy miecz w ekwipunku → „Nazwa”: `&cArena` → „Dowolny klik” → „Własna komenda” → `warp pvp`. Menu samo się zamknie, gdy gracz kliknie.

**Zegar w slocie 9.** „Menu” → „Przedmiot menu w ręce”: każda mapa ma swój przedmiot. Zmienisz ikonę, slot, nazwę, na których mapach jest dawany i jakie menu otwiera. „Ustawienia ogólne” — czy Q go chowa, czy można go przesuwać i otwierać lewym klikiem.

- Wszystko działa sekundę po ostatnim kliknięciu, komentarze w plikach zostają, „Cofnij” cofa każdy krok.
- Menu z sześcioma rzędami nie mieści się w całości: przycisk „Dolne rzędy” pokaże resztę.
- Na jednym polu może być kilka przycisków dla różnych uprawnień i map: klik pokaże listę. Czerwony napis — teraz nie widzisz tego przycisku.
- Towary z cenami we własnych menu (`shop:`) i warunki (`requirement`) zmienia się tylko w pliku. Uprawnienie — `ibeconomy.menus.admin`.
- **Kopia gotowego menu.** Po nazwie nowego menu wybierz „Puste menu” albo dowolne menu z listy. W samym menu jest też przycisk „Skopiuj z innego menu”: przyciski, tytuł, rzędy i ramka będą jak tam, a mapy, komenda i przedmiot w ręce zostają własne.
- **Usuwanie menu.** Shift+prawy klik na liście usuwa menu, które sam dodałeś. Menu pluginu (`hub`, `anarchy`, `survival`, wybór serwera, `traders`, przykłady) można tylko edytować.
- **Mapy kliknięciem.** Wiersz „Gdzie otwiera się to menu” pokazuje wszystkie mapy serwera: klik wybiera, drugi usuwa. Mapy nie ma na liście — „Własny wariant”.

<a id="menu-buttons"></a>
#### Przycisk pluginu sam się podpisuje: ikona, nazwa i opis (1.5.8)

1. `/ibe editor` → „Menu” → twoje menu → klik w puste pole.
2. „Dowolny klik” → wybierz, co przycisk otwiera, na przykład „Boostery”.
3. Gotowe: na przycisku jest butelka doświadczenia, nazwa „Boostery” i opis. Nic nie trzeba pisać.

<p align="center"><a href="images/gallery/1.5.8-button.png"><img src="images/gallery/1.5.8-button.png" alt="Nowy przycisk, wiersze tłumaczone przez plugin i „Wygląd jak w pluginie”" width="700"></a><br><sub>Nowy przycisk, wiersze tłumaczone przez plugin i „Wygląd jak w pluginie”</sub></p>

**Nazwa i opis są w 10 językach.** Gracz z polską grą widzi `Boostery`, z angielską `Boosters`, z rosyjską `Бустеры`. Karta oznacza taki wiersz znakiem „✔ Tekst pluginu”. Wiersz bez znaku jest twój, wszyscy widzą go tak, jak go napisałeś.

**Wolisz po swojemu?** W tej samej karcie zmienisz wszystko:

| Co zmienić | Jak |
|---|---|
| Ikona | Klik w dowolny przedmiot w swoim ekwipunku pod oknem |
| Nazwa | „Nazwa” → napisać na czacie |
| Opis | „Wiersze pod nazwą” → klik w wiersz → napisać na czacie. Długi tekst sam podzieli się na wiersze |

- Własny tekst wszyscy gracze widzą tak samo, w języku, w którym go napisałeś. Też ma być przetłumaczony? Dopisz własny klucz w `lang/pl.yml` (`my-pyramid: "Stacja Piramida"`), w `lang/en.yml` (`my-pyramid: "Pyramid station"`) i w innych językach, wykonaj `/ibe reload` i wpisz `{t:my-pyramid}` w wierszu przycisku.
- Gdy wybierzesz dla przycisku inną akcję, zmieni się tylko to, co ustawił plugin. Twoja nazwa, opis i ikona zostają.
- **„Wygląd jak w pluginie”** na dole karty znów ustawia ikonę, nazwę i opis pluginu. Przyda się też do przycisków podpisanych wcześniej ręcznie: otwórz przycisk, kliknij, a przemówi we wszystkich językach. Zegar (cofanie) przywróci poprzedni wygląd.
- Przycisk pluginu, który wcześniej otwierał coś innego (skopiowałeś menu Anarchii i zamieniłeś pracę na boostery), zmienia się cały: ikona i tekst.
- Dla „Własna komenda” plugin nie zna nazwy: ikonę i nazwę ustaw sam.

**W pliku menu** to dwa znaczniki. Możesz je też wpisać ręcznie, z dowolną akcją z listy: `bank`, `daily`, `case:common`, `store:survival:food`, `open:hub`.

```yaml
  boosters:
    slot: 13
    material: EXPERIENCE_BOTTLE
    name: "&e{action-name:boosters}"
    lore: ["{action-about:boosters}", "", "{t:look-open}"]
    actions:
      any: ["[sound] UI_BUTTON_CLICK", "[action] boosters"]
```

`{action-name:akcja}` to nazwa, `{action-about:akcja}` to opis.

<a id="menu-maps"></a>
#### Na których mapach otwiera się menu

Menu → „Samo menu” → „Gdzie otwiera się to menu”. Dzięki temu ustawieniu menu jednej mapy nie otworzy się na innej. W menu Anarchii jest RTP Anarchii i rynek premium, na Survivalu nie mają czego szukać.

| Wybrano | Gdzie się otworzy |
|---|---|
| Żadnej mapy | Wszędzie. Zostaw tak, jeśli nie chcesz ograniczać |
| Anarchia | Tylko na Anarchii |
| Anarchia i hub | I tu, i tu |

- Na innych mapach nic nie otworzy menu: ani komenda, ani zegar, przycisk, hologram czy wieśniak. Gracz zobaczy na czacie, na których mapach ono działa.
- **Jedna ikona to cała grupa map** z `world-groups` w `config.yml`: hub tej mapy, ona sama, jej Nether i End. Pojedynczy świat wybiera się tylko wtedy, gdy nie należy do żadnej grupy.
- Klik wybiera mapę (robi się zielona), drugi klik usuwa.
- **Przykład.** Masz menu `old` dla mapy Old: wybierz Old. Jeśli otwiera je też przycisk we wspólnym hubie, wybierz dodatkowo hub.
- Które menu otwiera zegar w ręce, ustawia się gdzie indziej: „Menu” → „Przedmiot menu w ręce”.

<a id="menu-frame"></a>
#### Ramka, wypełnienie i napisy na nich (1.5.8)

<p align="center"><a href="images/gallery/1.5.7-shop.png"><img src="images/gallery/1.5.7-shop.png" alt="Sklep premium, rangi i wybór mapy ozdobione w edytorze. To przykład, swoje zrób, jak lubisz" width="700"></a><br><sub>Sklep premium, rangi i wybór mapy ozdobione w edytorze. To przykład, swoje zrób, jak lubisz</sub></p>

Nie trzeba układać szkła pole po polu. Menu → „Samo menu”:

| Przycisk | Klik | Shift+prawy klik |
|---|---|---|
| „Kolor tytułu” | Wybierz jeden z 16 kolorów lub własny | Przywróć poprzedni |
| „Ramka”: szkło na brzegach okna | Wybierz jeden z 16 kolorów | Usuń |
| „Wypełnienie pustych pól”: szkło na polach bez przycisku | Wybierz jeden z 16 kolorów | Usuń |
| „Napis na ramce” | Wiersz po wierszu | — |
| „Napis na pustych polach” | Wiersz po wierszu | — |

**Przykład: czerwona ramka z tekstem.** „Ramka” → „Czerwony”. Potem „Napis na ramce” → „Nowy wiersz” → na czacie `&6&lMój serwer`, jeszcze raz „Nowy wiersz” → `&7Zniżki w każdy piątek`. Po najechaniu na ramkę widać tytuł, a pod nim tekst.

- **„Kolor tytułu”** zmienia tylko kolor: słowa i 10 tłumaczeń zostają. Sama nazwa to „Tytuł”: kliknij i napisz na czacie, na przykład `&4Moje menu`. Własną nazwę wszyscy widzą tak samo.
- Pierwszy wiersz to tytuł, reszta pod nim, ile chcesz. Długi tekst sam dzieli się na wiersze.
- Przyciski zostają na miejscu: ramka i wypełnienie zajmują tylko puste pola. Nowy przycisk stawiasz prosto na szkle.
- Zamiast szkła może być dowolny przedmiot: na liście kolorów kliknij rzecz w swoim ekwipunku.
- Każde menu ma własną ramkę. To samo jest w sklepie premium, w sklepie z blokami ochrony i w oknach „która mapa?” w hubie: przycisk „Okno wyboru mapy” u góry listy sklepów i listy map. W oknie rang to przycisk „Ozdoby” na dole; klik w wypełnione pole od razu dodaje tam rangę.
- W menu Anarchii i Survivalu kolorowe rogi to zwykły przycisk, a nie ramka. Kliknij róg, by zmienić ikonę lub tekst; Shift+prawy klik go usuwa.
- W pliku: `frame: RED_STAINED_GLASS_PANE`, `fill: ""`, `frame-lore: ["&6&lMój serwer", "&7Tekst"]`, `fill-lore: []`. Puste — bez szkła i bez napisu.

<a id="editor-shops"></a>
### Sklep premium i sklep z blokami ochrony myszką (1.5.7)

Oba sklepy są na początku listy `/ibe editor` → „Menu”. Uprawnienie — `ibeconomy.admin`.

**Sklep premium.** „Menu” → „Sklep premium”. Na liście jest wspólny (dla map bez własnego), sklepy map i sklepy z nazwą (`vip`, `legend`…). Kliknij, a otworzy się taki, jakim widzą go gracze.

| Działanie | Co się stanie |
|---|---|
| Klik na towar | Jego karta: jaki klucz, cena, waluta, nazwa, linie, ikona, komenda, promocja |
| Klik na puste pole | Nowy towar: klucz do dowolnej skrzyni z listy albo „Własny towar z komendą” |
| Shift+klik na towar, potem na inne pole | Przestawić. Jeśli coś tam jest, zamienią się miejscami |
| Shift+prawy klik | Usunąć ze sklepu |
| „Sam sklep” | Tytuł, liczba rzędów, zniżka dnia, komu otwiera się sklep |

- **Inny klucz:** karta → „Jaki klucz” → wybierz skrzynię. Komenda i nazwa zmienią się same. Shift+klik w tym samym miejscu — od razu dwa, trzy klucze.
- **Cena:** klik +10, prawy klik −10, Shift+klik — wpisać liczbę. Obok „Waluta”: rubiny, dolary albo dowolna twoja.
- **Ikona:** otwórz kartę i kliknij dowolną rzecz w swoim ekwipunku na dole.
- **Własny sklep dla jednej mapy:** „Własny sklep dla mapy” na liście sklepów. Najpierw to kopia wspólnego, potem zmieniasz go osobno.

**Sklep z blokami ochrony.** „Menu” → „Sklep z blokami ochrony” → wybierz mapę. Są tu wszystkie bloki. **Szary to cena 0: nie na sprzedaż.**

1. Kliknij szary blok, na przykład żelazny.
2. „Cena”: Shift+klik i wpisz `500`. Wróć: blok jest kolorowy, a gracze już widzą go w `/privat shop`.
3. „Waluta”: bez zmian to zwykłe pieniądze mapy (dolary). Netherit sprzedaje się za rubiny.
4. „Co działa jako ochrona”: „dowolny blok” — działa kupiony i wytworzony; „tylko kupiony” — tylko blok ze sklepu.

Aby zdjąć blok ze sprzedaży, ustaw cenę 0. Każda mapa ma swoje ceny: Anarchię i Survival zmienia się osobno.

- Rozmiar i serca dotyczą nowych terenów, już stojące zostają takie same. Sam blok zmienia się tylko w `config.yml`: tereny z poprzednim blokiem przestałyby działać.
- Każdy krok cofa „Cofnij”.

**Jeszcze o blokach ochrony:**

- **Własny blok.** „Własny blok ochrony” u góry listy: wybierz gotowy albo kliknij dowolny pełny blok w swoim ekwipunku (także z modów), wpisz nazwę i ustaw cenę. Chroni tylko kupiony w sklepie, więc kamienne cegły w ścianie pozostają zwykłe. Shift+prawy klik usuwa rodzaj, dopóki na mapie nie stoi taki teren.
- **Darmowa działka z craftingu.** Kliknij swój blok i przełącz „Co działa jako ochrona” na „dowolny blok”, cena 0: w sklepie go nie ma, ale kto wytworzy lub wykopie taki blok i go postawi, dostanie działkę. Do budowania przytrzymaj Shift, wtedy stanie zwykły blok. Lepiej wybrać coś, czym się nie buduje, np. belę siana lub gąbkę.
- **Okno wyboru mapy** ustawia się osobno: przycisk „Okno wyboru mapy” u góry listy map, tam tytuł, ramka i wypełnienie. Kolory mapy zostają tylko w jej oknie. Przycisk na dole pośrodku to „Zamknij”, gdy sklep otworzył osadnik lub hologram, i „Wstecz”, gdy gracz przyszedł z menu.
- **Takie same ceny na innej mapie.** Otwórz mapę, którą chcesz zmienić → „Jak na innej mapie” → wybierz tę już ustawioną. Klik — tylko ceny, brakujące bloki dojdą. Shift+klik — wszystko: też rozmiary, wysokość, serca i wygląd okna.
- **Okno sklepu.** „Okno sklepu”: Shift+klik na blok, potem na pole — blok się przeniesie. „Rzędy, ramka, tytuł” — od 1 do 6 rzędów, ramka ze szkła, wypełnienie, własny tytuł.
- **Brakuje mapy?** Mapy bez ochrony są na liście szare: kliknij i wybierz, z której mapy wziąć ustawienia. Wyłączyć mapę: „Ustawienia ogólne” → „Ochrona na tej mapie”.
- **Wiele takich samych map** (anarchy1, anarchy2…) jest pod jednym przyciskiem, u ciebie i u graczy w hubie; pozostałe mają swoje. Własna grupa — „Razem z mapami” w „Ustawienia ogólne”.

**Przycisk edytora w menu.** Karta przycisku → „Dowolny klik” → „Edytor IB Economy”: uprawnienie `ibeconomy.menu.admin`, nazwa i ikona ustawią się same, gracze go nie zobaczą.

**Sklep premium i rangi to dwie różne rzeczy (1.5.7).** „Sklep dotacji” — klucze do wszystkich skrzyń i zestawy: startowy jest za darmo i tylko raz, górnika, budowniczego, rolnika i wojownika — za rubiny. „Przywileje” — okno wszystkich rang (`game/ranks.yml`, `/ranks`). Każde ma swój przycisk, hologram (`shop` i `ranks`), osadnika (`shop-clerk` i `rank-seller`) i wpis w `/ibe editor` → „Menu”.

**W hubie** nie ma dolarów, więc sklep najpierw pyta, na którą mapę trafi zakup; tam poczeka na gracza. Przy jednej mapie sklep otwiera się od razu.

**Edycja rang.** Shift+klik przestawia, klik na puste pole dodaje własną: wpisz nazwę, utwórz grupę LuckPerms komendami z czatu, ustaw cenę i co daje.

**Który sklep gdzie jest.** Wspólny otwiera się na każdej mapie bez własnego. `vip`, `legend`, `mixed` to dodatkowe przykłady: same nigdzie nie stoją, otwiera je tylko hologram, przycisk lub osadnik z akcją `shop:vip` albo `/donateshop vip`. Niepotrzebne — usuń przez Shift+prawy klik. Przy dodawaniu towaru na liście są też twoje kity z `game/kits.yml`.

**Po aktualizacji.** Menu huba, Anarchii i Survivalu są nowe u wszystkich; twoje zostają w `menus/before-1.5.7/`, a linie `maps`, `command` i `hand-item` są przenoszone. Sklep huba z fabrycznymi rangami znika, własne ceny zostają (kopia: `shops/shop-before-1.5.7.yml`).

**Sklep nie na każdej mapie.** „Menu” → „Sklep dotacji” → „Na których mapach jest sklep”: klik wyłącza mapę. Sklepu tam nie będzie, a hub jej nie zaproponuje. W pliku: `donation-shop.disabled-maps`.

<a id="editor-rewards"></a>
### Zadania, prace, rangi i nagrody myszką (1.5.7)

`/ibe editor` → „Zadania, prace, nagrody”.

| Dział | Co zmieniasz |
|---|---|
| Zadania | Co zrobić, ile razy, codziennie czy co tydzień, na których mapach, nagroda: pieniądze, waluta, komendy, XP przepustki. „Ustawienia ogólne”: ile zadań dziennie i tygodniowo |
| Prace | Nazwa, opis, ikona i płaca za każdy blok, moba, plon i rybę. „Ustawienia ogólne”: ile prac naraz, najwyższy poziom, dodatek za poziom |
| Rangi | Cena, waluta, dni, pensja, ile działek, lotów, domów i prac, podatek aukcji, zniżka u kowala, wiersze „co daje”, komendy zakupu |
| Nagrody za topy | Ile dostaje każde miejsce: najbogatsi tygodnia i miesiąca, zabójstwa i czas gry za dzień, tydzień i wipe |
| Ścieżka nowicjusza | Pierwsze kroki nowych graczy — [osobny rozdział](#newbie-path) |

**Jak działa karta.** Liczba: klik — więcej, prawy klik — mniej, Shift+klik — wpisz własną. Tekst piszesz na czacie, stary wstawisz przyciskiem. Ikona — klik w przedmiot w ekwipunku. Listy (komendy, mapy, wiersze) otwierają się po wierszu: przepisz, podnieś, usuń, dodaj. „Dodaj” tworzy wpis, Shift+prawy klik na liście go usuwa.

- **Własne zadanie „Zetnij 20 drzew”.** Zadania → „Dodaj” → `wood-20` → „Co zrobić”: „Zetnij drzewa w tartaku” → „Ile”: 20 → „Nagroda: pieniądze”: 500 → „Nazwa”.
- **Płacić górnikowi więcej za diamenty.** Prace → górnik → „Płaca za kopanie” → klik w rudę diamentu. Brakuje bloku? Kliknij go w ekwipunku. Dla moba kliknij jego jajko przywołania.
- **Ranga na 60 dni zamiast 30.** Zmień „Dni” **i** czas w komendzie zakupu: `… addtemp vip 60d`.
- **Nagrody za zabójstwa.** Nagrody za topy → okres → „Za zabójstwa, według miejsc” → wpisz ze spacjami `5000 3000 1000`: pierwsze, drugie i trzecie miejsce. Ile liczb, tyle miejsc.
- Kto ma rangę, decyduje grupa LuckPerms: sama grupa musi istnieć.

Uprawnienie — `ibeconomy.admin`.

<a id="editor-search"></a>
### Szukanie w ustawieniach (1.5.7)

Ustawień jest dużo, a znalezienie właściwego w pliku trwa. `/ibe editor` → „Szukaj w ustawieniach” albo od razu `/ibe search tax`.

<p align="center"><a href="images/gallery/1.5.7-search.png"><img src="images/gallery/1.5.7-search.png" alt="/ibe search tax: ustawienia podatków" width="560"></a><br><sub>/ibe search tax: ustawienia podatków</sub></p>

1. Wpisz słowo po angielsku lub rosyjsku: `tax`, `auction`, `hologram`. Mogą być dwa: `auction tax`.
2. Otworzy się lista: nazwa ustawienia, co robi, wartość teraz i domyślna, w którym jest pliku.
3. Klik włącza i wyłącza albo prosi o nową wartość. Prawy klik przywraca domyślną. Działa od razu.

- Hasła, linki i webhooki są zakryte kropkami i zmienia się je tylko w pliku.
- Baza danych i sieć też tylko w pliku: wymagają restartu.
- Pomyłka — „Cofnij”. Krócej: `/ibe find`. Uprawnienie — `ibeconomy.admin`, gracze nie widzą wyszukiwarki.

<a id="orders"></a>
## 31. Zlecenia kupna: `/orders`

Aukcja na odwrót: gracz pisze, **czego potrzebuje i za ile**, a inni przynoszą. Wygodne dla budowniczych („potrzebuję 2000 kamiennych cegieł”) i dla nowych, którzy widzą, na czym zarobić.

```text
/orders create diamond 64 60
/orders create hand 1 2500
/orders create netherite_scrap 16 3 rubies
```

1. Pierwszy wiersz: „kupię 64 diamenty po 60 za sztukę”. Plugin poprosi o potwierdzenie i **zamrozi 3840** – dlatego sprzedawca zawsze dostanie zapłatę.
2. Ktoś otwiera `/orders`, klika zlecenie i oddaje 10 diamentów. Od razu dostaje 600 minus podatek, nawet gdy kupujący jest offline.
3. 10 diamentów trafia do `/ibmail` kupującego. Potrzeba jeszcze 54.
4. Shift+klik na własnym zleceniu zamyka je: pieniądze za niedostarczone wracają. To samo dzieje się po `duration-hours` (7 dni).

- `hand` zamawia dokładnie taki przedmiot jak w ręce, z zaklęciami i nazwą.
- Każda mapa ma własne zlecenia. Z huba otwiera je `/orders anarchy`: można oglądać i utworzyć zlecenie, a oddać rzeczy tylko na samej mapie. Menu ma sortowanie, wyszukiwanie i „Moje zlecenia”; przycisk jest też w `/ah`.
- `orders.tax` i `orders.limits` to [drabinki uprawnień](#auction-ranks) jak w aukcji. Podatek idzie do skarbca.
- Admin (`ibeconomy.orders.admin`) zamyka dowolne zlecenie Shift+klikiem, pieniądze wracają do kupującego.

**Hologram zleceń (1.5.0):** `/ibholo create zlecenia orders` na mapie lub `/ibholo create zlecenia orders anarchy` na hubie. Pięć zleceń o największej sumie, np. „Steve kupi 64 × Diament po 60$”, i liczba wszystkich. Klik otwiera listę. We własnych szablonach: `{orders:5}`, `{orders:total}`, `{orders:map}`.

<p align="center"><img src="images/gallery/1.5.0-holograms.png" alt="Hologramy: ceny giełdy i zlecenia mapy, także z huba (1.5.0)" width="800"></p>

<a id="market"></a>
## 32. Giełda i historia cen: `/market`

<p align="center"><img src="images/gallery/1.5.0-market-orders-shops.png" alt="Giełda, zamówienia, wyszukiwarka sklepów graczy, historia cen i witryna sklepu (1.5.0)" width="800"></p>

**Giełda** – serwer kupuje i sprzedaje przedmioty po żywej cenie: dużo kupują – rośnie, dużo sprzedają – spada, potem powoli wraca do normy. Menu pokazuje cenę, zmianę w ciągu doby i wykres; klik na towar pozwala kupić lub sprzedać 1, 16, 64 albo wszystko.

```yaml
# shops/exchange-market.yml
goods:
  IRON_INGOT: auto
  DIAMOND: 90
  NETHERITE_INGOT: {price: 900, min-percent: 70, max-percent: 130, step: 32}
```

- `auto` – cena bazowa to cena `/sell` × `market.sell-price-multiplier` (1.65). Liczba – twoja własna cena bazowa.
- Rzecz z własną ceną w `/shop` mapy nigdy nie jest tańsza na giełdzie (1.6.0): jeśli 16 pereł kosztuje w sklepie 2 200, jedna na giełdzie kosztuje 137.50. Sprzedaż na giełdę zostaje po dawnej cenie, inaczej farmy mobów drukowałyby pieniądze. Przełącznik: `market.shop-floor` lub przycisk w `/ibe editor` → «Towary giełdy».
- `step` – ile sztuk przesuwa cenę o `market.move-percent` (5%). `min-percent` / `max-percent` – jak daleko może odejść od bazowej.

**Dlaczego nie drukuje pieniędzy:** ceny kupna i sprzedaży różnią się o `spread-percent`, więc kupić i od razu sprzedać to zawsze strata. Giełda nigdy nie sprzedaje poniżej ceny `/sell` danego gracza, nawet z boosterem. `daily-sell-limit` ogranicza dzienny zarobek. Przy domyślnych ustawieniach sprzedaje drożej, niż skupują handlarze, i kupuje taniej, niż oni sprzedają. Ustawiając własne ceny, porównaj je z handlarzami.

**Przykład.** Żelazo w `/sell` kosztuje 4, więc cena bazowa to 6.60. Gracze wykupili 512 sztabek na dużą budowę – cena wzrosła do około 7.28, a kto trzymał żelazo, sprzedaje je drożej. Po kilku dniach cena znów jest bliska 6.60.

**Historia cen** jest w aukcji: przycisk zegara w `/ah` lub `/ah prices diamond`. Widać, za ile przedmioty naprawdę się sprzedawały w 1, 7 i 30 dni, a w opisie oferty – zwykłą cenę za sztukę. Liczą się tylko zwykłe przedmioty, bez nazw i zaklęć.

**Hologram giełdy (1.5.0):** `/ibholo create prices market` na mapie lub `/ibholo create prices market anarchy` na hubie. Pokazuje cenę kupna i sprzedaży oraz strzałkę dnia. Własne towary w szablonie `market`: `{market:DIAMOND,EMERALD,COAL}` albo `{market:5}` – pięć o największej zmianie. Klik otwiera giełdę tej mapy **nawet z huba**: płacisz pieniędzmi tej mapy, a rzeczy trafiają do jej `/ibmail`. Sprzedawać można tylko na samej mapie, żeby rzeczy z jednej mapy nie stawały się pieniędzmi innej. Bez hologramu: `/market anarchy`, akcja `market:anarchy`.

<a id="player-shops"></a>
## 33. Sklepy graczy: witryna i wyszukiwanie

Sklep to nadal tabliczka `[Trade]` na skrzyni ([tabliczki sklepów](#signs)):

```text
[Trade]
64
diamond
B 500 : S 400
```

`B` – właściciel sprzedaje 64 diamenty za 500, `S` – kupuje 64 za 400. Nowe w 1.5.0:

- **Witryna** – towar unosi się nad skrzynią razem z ceną. Pusty sklep się nie pokazuje. Kilka tabliczek na jednej skrzyni pokazuje się na zmianę.
- `/findshop diamond` – gdzie na tej mapie sprzedają diamenty: najpierw tanie i z towarem, ze stanem, współrzędnymi i odległością. `/findshop hand` – dla przedmiotu w ręce.
- `/myshops` – twoje sklepy i ile w nich zostało; puste jako pierwsze.
- **Tabliczki serwera** – `[Buy]` i `[Sell]` postawione przez adminów też są w `/findshop`, oznaczone **Sklep serwera**, z mapą i współrzędnymi. Wyłączyć: `player-shops.server-signs: false`. Starsza tabliczka trafi na listę po jednym kliknięciu.

Sklepy postawione przed aktualizacją trafią na listę, gdy ktoś pierwszy raz kliknie ich tabliczkę. Teleport jest domyślnie wyłączony: na mapach PvP byłby sposobem ucieczki.

```yaml
# plugins/IBEconomy/shops/player-shops.yml
player-shops:
  teleport:
    enabled: true
    cooldown-seconds: 60
```

Daj graczom także `ibeconomy.findshop.teleport`. Plugin szuka bezpiecznego miejsca przy sklepie.

<a id="sell-chests"></a>
## 34. Skrzynia sprzedająca i różdżka sprzedaży

<p align="center"><img src="images/gallery/1.5.0-menus.png" alt="Sekcja admina i okno skrzyni sprzedającej (1.5.0)" width="800"></p>

**Skrzynia sprzedająca** raz na minutę sama sprzedaje zawartość po cenach `/sell`. Wkładaj rzeczy ręcznie lub lejami. **Różdżka sprzedaży** sprzedaje zawartość każdej skrzyni, którą możesz otworzyć – PPM. Obie działają tylko, gdy właściciel jest online.

`/sellchest` (lub przycisk w `/ibmenu`) otwiera okno: jak to działa, ile jeszcze możesz dziś zarobić, skrzynia i różdżka do kupienia kliknięciem. `/sellchest info` wypisuje limit na czacie.

```text
/sellchest
/sellchest buy
/sellwand buy
/sellchest give Steve 2
/sellwand give Steve 100
/sellwand give Steve 0
```

`give` jest dla adminów (`ibeconomy.sellchest.admin`); liczba to skrzynie lub użycia różdżki, `0` – różdżka bez limitu.

**Dzienny limit jest twardy.** Dzielą go wszystkie skrzynie i różdżka gracza, a opcji „bez limitu” celowo nie ma: inaczej farma żelaza przez noc zniszczyłaby wartość pieniędzy. Rzeczy ponad limit zostają w skrzyni do jutra.

```yaml
# plugins/IBEconomy/shops/sell-chests.yml
sell-chests:
  daily-limit:
    default: 10000
    "group.vip": 15000
  chest:
    interval-seconds: 60
    price-percent: 100
    max-per-player: {default: 3, "group.vip": 5}
    price: 25000
```

**Przykład.** Farma daje 3000 sztabek dziennie po 4 – to 12000. Przy limicie 10000 skrzynia sprzeda 2500 sztabek, 500 poczeka do następnego dnia. VIP sprzeda wszystko.

- Tylko właściciel może otworzyć i zniszczyć skrzynię, wybuchy jej nie ruszają. Zniszczona wypada znów jako skrzynia sprzedająca.
- **Różdżką nie okradniesz cudzej skrzyni.** Na chronionym terenie (bloki prywatne i regiony WorldGuard) działa tylko u właściciela – `wand.claims: owner`. Inne wartości: `members` – także u członków, `never` – na żadnym terenie, `any` – decyduje tylko plugin ochrony. Nie działa też na skrzyni, której nie możesz otworzyć, na cudzym sklepie i cudzej skrzyni sprzedającej; w podwójnej skrzyni sprawdzane są obie połowy. Dotyczy to też adminów.
- **Różdżka wymaga uprawnienia** `ibeconomy.sellwand.use`, do zakupu i używania; domyślnie mają je tylko operatorzy. Przykład dla donatorów: `/lp group vip permission set ibeconomy.sellwand.use true`.
- Boostery nie zwiększają tego dochodu (`use-boosters: false`), a jeśli pozwolisz – limit i tak zostaje.
- Ceny sprzedaży zmienisz w [edytorze](#editor) lub w `shops/prices.yml`.

<a id="command-costs"></a>
## 35. Płatne komendy

Pobieraj pieniądze za komendy **dowolnych pluginów**: `/home`, `/rtp`, `/fly`, `/repair`... Około 60 popularnych komend jest już wpisanych z ceną 0, czyli za darmo. Wpisz kwotę, a komenda stanie się płatna.

```yaml
# plugins/IBEconomy/economy/command-costs.yml
command-costs:
  confirm-from: 1000
  commands:
    home: 0
    rtp: 100
    fly: "5 rubies"
    "kit vip": 1000
```

- `100` – główna waluta, `"5 rubies"` – inna, według nazwy pliku w `currencies/`.
- `"kit vip"` – płatny tylko `/kit vip`, inne zestawy są darmowe.
- Inne nazwy tej samej komendy są rozpoznawane: cena dla `tpa` działa też na jej aliasy.
- Brakuje pieniędzy – komenda się nie wykona. Brak uprawnienia do komendy – nic nie zostanie pobrane.
- `confirm-from: 1000` – przy drogiej komendzie plugin najpierw pokaże cenę i poprosi o powtórzenie.
- Plugin komendy może odmówić już po zapłacie (np. odnowienie); te pieniądze nie wracają, więc nie dawaj wysokich cen komendom z długim odnowieniem.
- Przyciski menu wykonujące komendę jako gracz nie są płatne: cenę ustaw w samym menu.
- Dla niektórych za darmo: `ibeconomy.commandcost.bypass` – wszystko, `ibeconomy.commandcost.free.home` – jedna komenda.

Gracze widzą listę przez `/cmdprices`. Najłatwiej zmieniać ceny w [edytorze](#editor).

<a id="votes"></a>
## 36. Nagrody za głosy

Gracze głosują na serwer na listach serwerów i dostają prezenty. Potrzebny jest **Votifier** lub **NuVotifier** – odbiera głosy ze stron. Zainstaluj go, podaj na stronie jego klucz i port, a IB Economy połączy się sam.

```yaml
# plugins/IBEconomy/game/votes.yml
votes:
  money: 250
  commands: ["ibcase givekey %player% common 1"]
  streak:
    "7": {money: 1500}
    "30": {money: 5, currency: rubies, commands: ["ibcase givekey %player% donate 1"]}
  party: {enabled: true, votes: 50, money: 1000}
  sites:
    - {name: "TopServers", url: "https://example.com/vote/my-server"}
```

- `money` i `commands` – za każdy głos. `streak` – dodatkowy prezent za dni z rzędu. `party` – wspólny cel: razem 50 głosów i prezent dostają wszyscy online.
- Gracz offline – nagroda na niego poczeka.
- `/vote` – klikalne strony, twoje głosy i seria; `/vote top` – najlepsi.
- **Test bez strony:** `/vote test <nick>` (uprawnienie `ibeconomy.vote.admin`).
- Jeśli jest VotingPlugin, komenda `/vote` zostaje przy nim.

<a id="auto-balance"></a>
## 37. Autobalans (domyślnie wyłączony)

Na starym serwerze pieniądze się gromadzą, a ceny rosną. Autobalans raz dziennie sprawdza, jak szybko przybywa pieniędzy, i lekko zmienia **dochody**: ceny `/sell`, zawody, pieniądze za moby i rudy. Sald graczy nigdy nie rusza.

```yaml
# plugins/IBEconomy/economy/auto-balance.yml
auto-balance:
  enabled: true
  report-only: true
  target-growth-percent: 1
  max-step-percent: 5
  min-percent: 60
  max-percent: 130
```

**Przykład.** Cel to 1% wzrostu dziennie, a pieniędzy przybyło 4%. Jutro dochody wynoszą 95%, pojutrze 90.3% i tak dalej, aż wzrost wróci do normy, ale nie mniej niż 60%. Gdy pieniędzy zabraknie, dochody wzrosną do 130%.

Zacznij od `report-only: true`: przez kilka dni będzie tylko raport (`/autobalance`), nic się nie zmieni. Jeśli liczby wyglądają dobrze, ustaw `false`. `/autobalance run` – policz teraz, `/autobalance reset` – wróć do 100%.

<a id="dupe-watch"></a>
## 38. Wykrywanie dupe

Powielone diamenty zabijają ekonomię w jeden dzień. Co dwie minuty plugin liczy cenne rzeczy: ekwipunek, skrzynię endu, shulkery i sakwy w środku. Jeśli graczowi przybyło więcej, niż mogło przyjść z ziemi, skrzyń, aukcji, od handlarzy i ze sklepów, ekipa widzi alert ze współrzędnymi.

```yaml
# plugins/IBEconomy/admin/dupe-watch.yml
dupe-watch:
  interval-minutes: 2
  items:
    DIAMOND: 192
    NETHERITE_INGOT: 16
    ELYTRA: 3
```

Liczba mówi, ile sztuk „znikąd” jest już podejrzane. Blok diamentu liczy się jako 9 diamentów.

- `/dupecheck` – ostatnie alerty, `/dupecheck <nick>` – ile cennych rzeczy ma gracz.
- **Alert to powód, by sprawdzić, a nie dowód.** Mogą go wywołać też przedmioty ze sklepów i zestawów innych pluginów. Plugin sam niczego nie zabiera.
- Alerty widzą gracze z `ibeconomy.protection.alerts`. `freeze: true` dodatkowo zamraża pieniądze gracza do `/ibe unfreeze`.
- Nie widzi wszystkiego: rzeczy powielone na ziemi i potem podniesione wyglądają jak zwykłe podniesienie.
- `mark-items` nadaje ukryty numer elytrom, trójzębom i rzeczom z netherytu; dwa przedmioty z tym samym numerem to na pewno dupe. Domyślnie wyłączone: inny plugin porównujący całe przedmioty może przestać rozpoznawać oznaczony.

<a id="v150-actions"></a>
### Przyciski, hologramy i NPC dla nowych funkcji

```text
[action] orders
[action] orders:anarchy
[action] market
[action] market:anarchy
[action] findshop:diamond
[action] myshops
[action] sellchest
[action] vote
/ibholo set market1 click market
/npc command add ibeconomy open <p> orders
```

Pierwsze osiem wierszy jest do [własnych menu](#custom-menus), dalej hologram i NPC Citizens. Standardowe `/ibm` i `/ibmenu` dostaną nowe przyciski same; twoje poprzednie wersje zostaną w `menus/before-1.5.0/` i `config.yml.before-1.5.0`.

<a id="v150-placeholders"></a>
### Placeholdery nowych funkcji

| Placeholder | Co pokazuje |
|---|---|
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Twoje zlecenia · zlecenia na mapie · wszystkie |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Cena przedmiotu, zmiana w ciągu doby, kupno i sprzedaż |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Twoje sklepy · puste · wszystkie |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Skrzynia sprzedająca: zostało dziś, limit, sprzedano (też `_formatted`, `_short`), liczba skrzyń |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Głosy · dni z rzędu · wspólny cel: teraz, cel, brakuje |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Cena komendy · dochód po autobalansie, % |

Do TAB, scoreboardu, hologramów i menu. Przykład:

```text
&f%ibeco_market_diamond% %ibeco_market_diamond_change%
&f%ibeco_orders_mine% / %ibeco_orders_total%
&f%ibeco_sellchest_left_formatted% / %ibeco_sellchest_limit_formatted%
&f%ibeco_votes_party% / %ibeco_votes_party_goal%
&f/home: %ibeco_command_price_home%
```

<!-- 1.5.1 -->
<a id="achievements"></a>
## 39. Osiągnięcia: `/achievements` (1.5.1)

Jednorazowe cele z nagrodą, **osobne na każdej mapie**: to, co zrobiono na Anarchii, nie liczy się na Survivalu, a w hubie nie liczy się nic. Dziesięć jest gotowych i włączonych; nagroda przychodzi od razu. Lista jest w `game/achievements.yml`:

```yaml
achievements:
  diamonds:
    type: mine
    filter: DIAMOND
    target: 100
    icon: DIAMOND
    name: "&bDiamond hunter &7— %target%"
    maps: [survival]
    title: "&b[Miner]"
    reward:
      money: 1500
      items: ["GOLDEN_APPLE:3"]
      commands: ["ibcase givekey %player% rare 1"]
      text: "{key:rare}"
```

- `type` — co się liczy: `earn-money`, `sell-items`, `sell-money`, `mine`, `kill`, `quest`, `case-open`, `auction-sell`, `auction-buy`, `daily-streak`, `collection`, `contract`. Przelewy, handel między graczami i kasyno to nie zarobek. `filter: DIAMOND` liczy tylko tę rudę, moba lub skrzynkę.
- `reward` — pieniądze tej mapy, `currency`, `items: ["DIAMOND:5"]` i komendy konsoli `commands` (`%player%`, `%map%`); `text` to ich nazwa w menu. Gracz offline lub na innej mapie — pieniądze przychodzą od razu, rzeczy i komendy, gdy wejdzie na tę mapę.
- `title` — tytuł: gracz zakłada go w menu, a `%ibeco_title%` pokazuje go na czacie, w tabie lub nad głową przez twój plugin czatu.
- Liczy się tylko to, co zrobiono po aktualizacji. `/achievements reset Steve anarchy` zeruje gracza; `reset-on-wipe: true` zeruje wszystkich po wipe pieniędzy tej mapy.

<a id="collections"></a>
## 40. Kolekcje: `/collections` (1.5.1)

Zbierz zestaw przedmiotów, oddaj go (także częściami) i odbierz pieniądze oraz klucz. Gotowych jest pięć kolekcji dla Anarchii (rajdowiec, rudy, Nether, potwory, End) i pięć dla Survivalu (ryby, plony, kwiaty, rudy, drewno). Własna — w `game/collections.yml`:

```yaml
collections:
  virus-food:
    maps: [virus]
    icon: BREAD
    name: "&6Baker"
    items: ["BREAD:64", "CAKE:4", "PUMPKIN_PIE:16", "COOKIE:64"]
    reward: {money: 800, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- **Jak to się liczy:** nie samo. Gracz otwiera kolekcję i naciska „Oddaj wszystko” (albo jedną rzecz): rzeczy znikają z ekwipunku i są zaliczane, nadmiar zostaje. Postęp się zapisuje: dziś 20, jutro 44. Gdy oddano wszystko, pieniądze i klucz przychodzą od razu. Jedna nagroda na mapę. (Osiągnięcia odwrotnie: liczą się same i niczego nie zabierają.)
- **Myszką:** `/ibe editor` → Kolekcje → Nowa kolekcja. Klikaj rzeczy w swoim ekwipunku — dodadzą się z ilością (zostają u ciebie); na rzeczy: klik +1, PPM −1, Shift+klik — liczba, Shift+PPM — usuń. U góry: nazwa, mapa, ikona, pieniądze i klucz. Zapisz — gracze widzą od razu. Tam też zmienia się, wyłącza i usuwa gotowe.
- Klik na przedmiot oddaje tylko jego, „Oddaj wszystko” zabiera wszystko, czego brakuje. Przyjmowane są tylko zwykłe przedmioty — nic zaklętego ani nazwanego nie zniknie przez pomyłkę.
- Z hubu `/collections survival` pokazuje kolekcje tej mapy, ale oddaje się je na samej mapie.
- Nie masz map `anarchy` i `survival`? Przy pierwszym starcie kolekcje Survivalu włączą się na wszystkich mapach.

<p align="center"><img src="images/gallery/1.5.1-achievements-collections.png" alt="Osiągnięcia i kolekcje (1.5.1)" width="800"></p>

<a id="contracts"></a>
## 41. Kontrakty serwera: `/contracts` (1.5.1)

„Oddać 5000 żelaza w 24 godziny”: pracuje cała mapa, nagroda dzielona jest według wkładu. Przykład: nagroda 30000, Alex przyniósł 3000 żelaza, Steve 2000 — Alex dostaje 18000, Steve 12000. Od 5% jest też bonus, klucz do skrzynki.

```yaml
# plugins/IBEconomy/game/contracts-settings.yml
contracts:
  iron:
    item: IRON_INGOT
    amount: 5000
    hours: 24
    maps: []
    auto: true
    reward: {money: auto, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

```text
/contracts
/contracts start iron anarchy
/contracts start random
/contracts stop 3
```

- **Myszką:** `/ibe editor` → Kontrakty → Nowy kontrakt. Kliknij przedmiot w swoim ekwipunku, ustaw ilość, godziny, nagrodę i mapę, potem „Uruchom teraz” lub „Zapisz jako szablon”.
- **Same:** godzinę po końcu kontraktu plugin bierze losowy szablon z `game/contracts.yml` dla tej mapy. Wyłączenie: `contracts.auto.enabled: false`.
- `money: auto` — cena `/sell` × ilość × 1,5, więc oddać tutaj zawsze opłaca się bardziej niż sprzedać.
- Czas minął? Oddana część jest opłacana (`pay-partial`). Kontrakt zatrzymany przez admina opłaca się tak samo.
- Gracze: klik — oddaj 64, Shift+klik — wszystko. `max-share-percent: 40` nie pozwoli jednemu graczowi zrobić całości.

**Przykład: kto pierwszy, ten bierze nagrodę.** Admin chce zaklętą księgę Ostrość V i daje za nią 50 000:

1. Włóż do ekwipunku dokładnie taką księgę — to wzór, zostaje u ciebie.
2. `/ibe editor` → Kontrakty → Nowy kontrakt → klik na księgę w swoim ekwipunku.
3. Ilość — Shift+klik → `1`. Podaj godziny, mapę i nagrodę `50000`.
4. „Uruchom teraz”. Kto pierwszy odda księgę w `/contracts`, dostaje całą nagrodę.

Rzecz musi się zgadzać dokładnie: księga z Ostrością V i jeszcze jednym zaklęciem nie pasuje. Oddana rzecz znika. Takiej rzeczy nie da się zapisać jako szablonu, można tylko zacząć od razu.

**Chcesz dostać rzecz dla siebie albo zapłacić rubinami?** To [zamówienie](#orders): weź wzór do ręki i wpisz `/orders create hand 1 100 rubies`. 100 rubinów zostanie pobranych i poczeka; pierwszy, kto przyniesie taką samą rzecz, dostanie je, a rzecz trafi do twojego `/ibmail`. Zamówienia mogą składać też zwykli gracze.

<a id="live-auction"></a>
## 42. Aukcja na żywo: `/bid` (1.5.1)

Raz na godzinę serwer sam wystawia rzadki lot na losowej mapie, gdzie jest co najmniej dwóch graczy. Oferty widać na czacie; zwykłe `/ah` się nie zmienia. Loty są w `shops/live-auction.yml`:

```yaml
lots:
  netherite:
    items: ["NETHERITE_INGOT:2"]
    start: 800
    weight: 8
  rare-key:
    commands: ["ibcase givekey %player% rare 1"]
    name: "{key:rare}"
    icon: TRIPWIRE_HOOK
    start: 1500
    maps: [survival, anarchy]
```

```text
/bid
/bid 1200
/bid start random
/bid start netherite anarchy
/bid stop
```

- Okno otwiera `/bid` lub kliknięcie hologramu: przyciski ofert (najmniejsza, +10%, +25%, +50%) i własna kwota. Można też z hubu (`auction.live.bids-from-hub`): pieniądze są z mapy aukcji, nagroda jest wydawana, gdy zwycięzca wejdzie na tę mapę.
- Oferta od razu pobiera pieniądze; gdy ktoś przebije, wracają. Pieniądze zwycięzcy trafiają do skarbca, więc aukcja zdejmuje pieniądze z obiegu.
- Oferta w ostatnich 10 sekundach przedłuża aukcję — nikt nie wygra klikiem w ostatniej sekundzie.
- `weight` — jak często trafia się lot (`0` — tylko ręcznie), `maps` — gdzie. Lotem mogą być przedmioty lub komendy: klucz, ranga, zwierzak.
- Serwer padł w trakcie? Oferta wróci przy następnym starcie.

<p align="center"><img src="images/gallery/1.5.1-contracts-auction.png" alt="Kontrakty, aukcja na żywo, prezenty (1.5.1)" width="800"></p>

<a id="my-stats"></a>
## 43. Moje statystyki: `/mystats` (1.5.1)

Skąd przyszły i dokąd poszły pieniądze: dziś, 7 lub 30 dni, ze słupkami oraz głównymi źródłami i wydatkami. Przyciski zmieniają walutę i mapę. Każda operacja nadal jest w `/history`.

- Zwroty to nie dochód: przebita oferta czy zamknięte zlecenie tylko zmniejsza wydatki.
- Admin widzi każdego: `/mystats Steve month anarchy` (`ibeconomy.mystats.others`).

<p align="center"><img src="images/gallery/1.5.1-stats.png" alt="Moje statystyki: dzień, tydzień, miesiąc (1.5.1)" width="800"></p>

<a id="gifts"></a>
## 44. Prezenty ze sklepu dla wspierających (1.5.1)

Prawy klik na towar w `/donateshop` lub „Podaruj znajomemu” w oknie zakupu, potem głowa gracza albo nick. Ty płacisz, znajomy dostaje.

- Znajomy offline — prezent przyjdzie po wejściu. Towar przypisany do mapy — poczeka tam.
- Ma już tę rangę lub towar nie jest dla jego rangi — pieniądze wracają do darczyńcy.
- Czego nie można podarować: `donation-shop.gifts.not-for-gift: [vip-30]`.

<a id="case-editor"></a>
## 45. Skrzynki myszką: `/ibe editor` → Skrzynki (1.5.1)

Wszystkie twoje skrzynki otwierają się od razu; edytor pisze do tego samego `cases/cases-templates.yml` co komendy. **Przykład:** otwórz skrzynkę → przycisk mapy u góry → Anarchia → „Własne nagrody: pusta lista” → klik na sztabkę netherytu w swoim ekwipunku → „+ Pieniądze” → `5000`. Anarchia ma teraz dwie własne nagrody, klucz i cena są wspólne.

- Klik na przedmiot w swoim ekwipunku dodaje go z zaklęciami i nazwą; przedmiot zostaje u ciebie.
- Na nagrodzie: klik +1, prawy −1 do wagi, Shift+klik — inna rzadkość, Shift+prawy — dokładna liczba lub usunięcie. Prawdziwa szansa w % jest od razu widoczna.
- Przyciski u góry: pieniądze, ranga, klucz, totem, poziomy, komenda. Na dole: cena bez klucza i czy klucz jest potrzebny.
- Nową skrzynkę tworzy się tam samo; na blok: `/ibcase create spawn1 event`.

**Przycisk mapy prostymi słowami.** Wyobraź sobie, że skrzynka ma kartkę z nagrodami. Zwykle jest jedna na cały serwer: w oknie nazywa się **„wszystkie mapy”**. Zmienisz ją — nagrody zmienią się wszędzie. Jeśli nie potrzebujesz różnych nagród na różnych mapach, nie ruszaj tego przycisku.

Jedna mapa może jednak mieć własną kartkę. **Przykład:** w skrzynce jest diament i elytry, a na Anarchii ma wypadać TNT.

1. Otwórz skrzynkę i naciskaj przycisk mapy, aż pojawi się „Anarchia”. Ramka robi się szara: Anarchia nie ma jeszcze kartki, wypada tam to samo co wszędzie.
2. Naciśnij na dole „Własne nagrody dla Anarchia: pusta lista”. Ramka robi się fioletowa — ta kartka jest tylko dla Anarchii.
3. Kliknij TNT w swoim ekwipunku. Gotowe.

| Gdzie otwarto skrzynkę | Co wypada |
|---|---|
| Anarchia | TNT |
| Survival, Virus i wszystkie inne | diament albo elytry |

Klucz i cena są takie same na wszystkich mapach.

**Usunąć jedną nagrodę tylko na jednej mapie.** Na przykład złote jabłko nie ma wypadać na Virus, a na innych mapach ma zostać:

1. Otwórz skrzynkę i naciskaj przycisk mapy, aż pojawi się „Virus”.
2. Naciśnij na dole zielony przycisk „Własne nagrody dla Virus: weź kopię”. Virus ma teraz te same nagrody, ale zmienia się je osobno; ramka robi się fioletowa.
3. Shift+prawy klik na jabłku → „Usuń” (Shift+klik).
4. To wszystko, zamknij okno. **Nie trzeba zapisywać: każdy klik zapisuje się od razu.** Sprawdź: na Virus nie ma jabłka, w „wszystkie mapy” nadal jest.

Który przycisk wybrać: **zielony „weź kopię”** — by zmienić lub usunąć kilka nagród; **„pusta lista”** — gdy mapa potrzebuje zupełnie innych nagród.

**Wszystkie przyciski okna skrzynki**

| Przycisk | Co robi |
|---|---|
| **Mapa** | Czyja kartka z nagrodami jest otwarta. **Wszystkie mapy** — wszędzie te same nagrody; mapa z nazwy — tylko na niej. Klik — następna, po ostatniej znów „wszystkie mapy” |
| **Własne nagrody: weź kopię / pusta lista** (szara ramka) | Daje mapie własną kartkę: z tymi samymi nagrodami, by zmienić kilka, albo pustą. Dopóki jest pusta, wypada to samo co wszędzie |
| **Znowu te same nagrody co wszędzie** | Shift+klik usuwa własną kartkę mapy |
| **+ Pieniądze, + Ranga, + Klucz, + Totem, + Poziomy, + Komenda** | Dodaje nagrodę, która nie jest rzeczą; wartość wpisuje się na czacie: `500`, `25 rubies`, `7d`. Komenda może mieć nazwę po kresce: `give %player% diamond 5 \| &b5 diamentów` |
| **Nagroda** | Waga i prawdziwa szansa: 60 + 30 + 10 to 60%, 30% i 10% |
| **Cena bez klucza** | Ile kosztuje otwarcie bez klucza. `0` — nie za pieniądze |
| **Otwierana kluczem: wł.** | Skrzynkę otwiera klucz, a gdy jest cena — także pieniądze |
| **Otwierana kluczem: wył.** | Klucze nie pasują: tylko pieniądze albo darmowo co jakiś czas (`free-every-hours`) |

<p align="center"><img src="images/gallery/1.5.1-case-editor.png" alt="Edytor i skrzynki myszką (1.5.1)" width="800"></p>

<a id="doctor"></a>
## 46. Sprawdzanie ustawień: `/ibe doctor` (1.5.1)

Czyta ustawienia i mówi, co jest źle i jak naprawić. **Niczego nie zmienia.** Jest też przyciskiem w edytorze.

- Pętle pieniędzy: przedmiot kupuje się taniej, niż sprzedaje — na każdej mapie, między handlarzami, menu i `/sell`, także przez crafting.
- Światy bez mapy, błędne nazwy map na listach, zepsute pliki yml z numerem linii.
- Niedziałające nagrody: brak klucza, rangi, waluty, przedmiotu lub komendy.

<a id="shop-import"></a>
## 47. Sklepy z ShopGUI+ i EconomyShopGUI (1.5.1)

Włóż ich folder do `plugins/` (sam plugin można usunąć) i wykonaj komendę: najpierw podgląd, przed potwierdzeniem nic nie jest zapisywane. Każdy dział stanie się menu ze stronami w `menus/`, plus jedno menu ze wszystkimi.

```text
/ibe import shopgui
/ibe import economyshopgui
/ibe confirm
/ibmenus open shopgui
```

- Ceny są przeliczane na sztukę i zaokrąglane na niekorzyść gracza. Towary droższe w sprzedaży niż w kupnie są na czerwono — popraw je przed otwarciem.
- Zaklęte i nazwane przedmioty, mikstury, spawnery i komendy są pomijane i wypisywane.
- Twoje `prices.yml`, handlarze i menu się nie zmieniają. Aby otwierać przez `/shop`, dodaj `command: shop` w `menus/shopgui.yml`.

<a id="web-manage"></a>
## 48. Zarządzanie ze strony i raport na Discord (1.5.1)

**Oba są domyślnie wyłączone.** `web-panel.manage.enabled: true` dodaje w panelu stronę „Zarządzaj”: dać lub zabrać pieniądze, zmienić ceny `/sell`, przełączyć funkcje.

- Kto pozna token, może zmieniać ekonomię: trzymaj panel za HTTPS lub zaporą. `max-amount` ogranicza jedną operację.
- Każda akcja jest w `admin-actions.log` z adresem IP i w `/history` gracza.

**Raport dzienny** (`daily-report.enabled: true`, potrzebny webhook Discord): raz dziennie — ile jest pieniędzy, ile powstało i zniknęło, główne źródła i najbogatsi. `/ibe report` pokaże teraz, `/ibe report discord` wyśle.

<a id="wipe-schedule"></a>
## 49. Zaplanowany wipe pieniędzy (1.5.1)

**Domyślnie wyłączony. Zeruje salda, nie światy ani rzeczy.** To ten sam wipe co `/ibe reset`: kopia, sezon do galerii sław (hologram dawnych sezonów działa), zerowanie i dopiero potem nagrody dla najlepszych.

```yaml
# plugins/IBEconomy/admin/wipe-schedule.yml
wipe-schedule:
  enabled: true
  when: "monthly 1 18:00"
  maps: [anarchy]
  warn-minutes: [1440, 60, 10, 1]
  rewards:
    1: {money: 5000, commands: ["ibcase givekey %player% donate 1"], text: "{key:donate}"}
    2: {money: 3000}
    3: {money: 1500}
```

- Gracze są ostrzegani dzień, godzinę, 10 minut i minutę wcześniej (`warn-minutes`).
- Pieniędzy nie da się przenieść: zlecenia, oferty, lokaty i nagrody za głowę są najpierw zwracane i zerowane z resztą, a stare czeki tej mapy tracą ważność (`seasons.clear-frozen`). Działa też przy ręcznym `/ibe reset`.
- Serwer był wtedy wyłączony — wipe wykona się, jeśli minęło mniej niż 6 godzin, inaczej poczeka na następną datę.
- Najpierw wypróbuj na kopii serwera. Datę pokazują `%ibeco_wipe_date%` i `%ibeco_wipe_time%`.

<a id="v151-files"></a>
## 50. Pliki w folderach, hologramy, placeholdery

Od 1.5.1 pliki pluginu są w folderach. **Przenoszą się same** przy pierwszym starcie, zawartość się nie zmienia; `FILES.txt` mówi, co gdzie jest.

**Niczego nie robisz ręcznie i nic nie ginie.** Podmieniasz jar i uruchamiasz serwer, a plugin sam tworzy foldery i układa pliki. Twoje ceny, handlarze, skrzynki, zestawy, hologramy i wszystkie zmienione linie zostają takie, jak je napisałeś — zmienia się tylko miejsce. Salda (`data.db`), `config.yml`, `currencies/`, `lang/` i `menus/` w ogóle się nie przenoszą. Odtąd edytuj pliki w nowych miejscach.

```text
plugins/IBEconomy/
  config.yml  currencies/  lang/  menus/
  shops/      prices.yml  shop.yml  traders.yml  traders-templates.yml  exchange-market.yml  live-auction.yml
  cases/      cases.yml  cases-templates.yml
  holograms/  holograms.yml  holograms-templates.yml  statues.yml
  game/       kits.yml  achievements.yml  collections.yml  contracts.yml  goals.yml  mines.yml
  events/     airdrop.yml  secret-trader.yml  contests.yml  boss.yml  courier.yml   (1.6.0)
  pvp/        arenas.yml  duels.yml  combat.yml   (1.6.0)
  data/
  backups/
```

Plik włożony w stare miejsce też się przeniesie. Jeśli jest w obu miejscach, używany jest nowy, a konsola to zgłosi. Aby wrócić do 1.5.0, przywróć kopię folderu.

Nowe hologramy i przyciski. W hubie dodaj mapę — hologram pokaże i otworzy właśnie ją:

```text
/ibholo create ct contracts anarchy
/ibholo create ac achievements survival
/ibholo create la liveauction
/ibholo create b1 button collections:survival
/npc command add ibeconomy open <p> contracts:anarchy
[action] achievements   [action] collections:survival   [action] contracts   [action] liveauction   [action] mystats
```

<p align="center"><img src="images/gallery/1.5.1-holograms.png" alt="Hologramy: kontrakty, osiągnięcia, aukcja na żywo (1.5.1)" width="800"></p>

| Placeholder | Co pokazuje |
|---|---|
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Zdobyte osiągnięcia i ich liczba; mapa na końcu — dla tej mapy |
| `%ibeco_title%` · `%ibeco_title_<map>%` | Wybrany tytuł |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | Pierwszy trwający kontrakt: przedmiot, oddano, ilość, procent, czas, nagroda, twój wkład (`mine`) |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Aukcja na żywo: lot, oferta, lider, czas, mapa, czas do następnej |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Pieniądze za dzień, tydzień lub miesiąc: `in`, `out`, `net` (także `_formatted`, `_short`) |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Data następnego zaplanowanego wipe i czas do niego |

<a id="all-lists"></a>
## 51. Wszystkie komendy, uprawnienia i placeholdery

Pełne listy pluginu w jednym miejscu.

<details>
<summary><b>Komendy graczy</b></summary>

| Komenda | Aliasy | Działanie | Uprawnienie |
|---|---|---|---|
| `/balance [gracz] [waluta]` | `bal`, `money` | Saldo na obecnej mapie; z walutą — na wszystkich mapach | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <gracz> <kwota> [waluta]` | | Przelew. Duże kwoty wymagają potwierdzenia | `ibeconomy.pay` |
| `/pay * <kwota>` | | Zapłać każdemu graczowi online | `ibeconomy.pay.all` |
| `/baltop [waluta] [mapa] [strona] [text]` | `balancetop`, `moneytop` | Najbogatsi gracze (menu lub czat). W dowolnej kolejności: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — na czacie zamiast menu | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Przyjmuj lub odrzucaj przelewy | `ibeconomy.paytoggle` |
| `/withdraw <kwota> [waluta]` | `banknote` | Wystaw czek | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <kwota\|all>\|upgrade\|info]` | | Bank; bez argumentów otwiera menu | `ibeconomy.bank` |
| `/exchange <z> <na> <kwota> [mapa]` | `convert` | Wymiana walut | `ibeconomy.exchange` |
| `/payrequest <gracz> <kwota> [waluta]` | `requestmoney` | Poproś o zapłatę (przyciski Zapłać / Odrzuć) | `ibeconomy.payrequest` |
| `/history [waluta] [strona] [pay\|bank\|shop\|earn\|game\|admin\|other] [chat]` | `transactions` | Własna historia w menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Konta wspólne: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Komenda dodatkowej waluty (ustawiana w jej pliku) | `ibeconomy.balance` |
| `/withdraw <kwota> [waluta] <gracz>` | | Czek imienny: zrealizować go może tylko ten gracz | `ibeconomy.banknote.personal` |
| `/loan [take <kwota>\|repay [kwota\|all]]` | `credit` | Pożyczka | `ibeconomy.loan` |
| `/termdeposit [open <plan> <kwota>\|close <nr>]` | `term` | Lokaty terminowe | `ibeconomy.termdeposit` |
| `/ibmenu` · `/ibmenu admin` | — | Menu główne ze wszystkimi funkcjami (okno na 1.21.6+, inaczej skrzynia) · Sekcja admina menu głównego | `ibeconomy.menu` · `ibeconomy.menu.admin` |
| `/ibmenus [open <menu> [player]\|list\|reload]` | `cmenu` | Własne menu z `menus/`: open, list, reload | `ibeconomy.menus.admin` |
| `/jobs [join\|quit <job>]` | `job` | Prace: menu, zatrudnij, odejdź | `ibeconomy.jobs` |
| `/booster [buy <id>]` · `/booster give\|clear <player>` | `boosters`, `boost` | Boostery zarobku: menu, kup; admin give/clear | `ibeconomy.booster` · `ibeconomy.booster.admin` |
| `/ibstatue podium\|set\|move\|remove\|list` | `ibstatues` | Posągi topki: podium, set, move, remove, list | `ibeconomy.statues.admin` |
| `/ibkit [kit]` | — | Odbierz zestaw; bez nazwy — twoje zestawy | `ibeconomy.kit` |
| `/ibkits list\|give\|reset\|reload\|import` | `joinkits` | Zestawy: list, give, reset, reload, import cmi | `ibeconomy.kits.admin` |
| `/daily` | `reward` | Codzienna nagroda | `ibeconomy.daily` |
| `/lottery [buy [ilość] [mapa]]` | `lotto` | Loteria | `ibeconomy.lottery` |
| `/bounty [list\|set <gracz> <kwota>\|<gracz>]` | `hunt` | Nagrody za głowy | `ibeconomy.bounty` |
| `/casino [<gra>\|stats [gracz]]` | | Menu kasyna: dziewięć gier, kliknięcie otwiera grę; `stats` — twoje wyniki | `ibeconomy.casino` |
| `/coinflip [<kwota> [heads\|tails]]` · `<gracz> <kwota>` · `accept\|deny <gracz>` · `cancel` · `toggle` · `stats` | `cf` | Rzut monetą: tablica zakładów i wyzwania | `ibeconomy.casino.coinflip` |
| `/jackpot [kwota]` · `/rps <gracz> <kwota>` · `accept\|deny <gracz>` | `jp` | Jackpot (wspólna pula), kamień-papier-nożyce | `ibeconomy.casino.jackpot`, `.rps` |
| `/crash [kwota [auto]]` · `cashout` · `/roulette [<red\|black\|green> <kwota>]` | | Crash, ruletka | `ibeconomy.casino.crash`, `.roulette` |
| `/mines [kwota [miny]]` · `/tower [kwota [easy\|medium\|hard]]` · `/blackjack [kwota]` | `bj` | Miny, wieża, blackjack przeciw serwerowi | `ibeconomy.casino.mines`, `.tower`, `.blackjack` |
| `/sell [hand\|all\|<przedmiot>]` · `/worth [przedmiot]` | | Sprzedaj przedmioty serwerowi, sprawdź ceny | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop [mapa|sklep [mapa]]` | `dshop` | Sklep dotacji | `ibeconomy.shop` |
| `/subscriptions` | `subs` | Twoje płatności cykliczne | `ibeconomy.subscriptions` |
| `/coins withdraw <kwota>` · `deposit [hand\|all]` | `coin` | Fizyczne monety | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <kwota>]` | `cbank` | Skarbiec klanu (wypłata: tylko lider) | `ibeconomy.clanbank` |
| `/pay` |  | Bez argumentów: menu z głowami graczy online → kwota → potwierdzenie | `ibeconomy.pay` |
| `/trade <gracz>` · `accept` · `deny` | `ibtrade` | Bezpieczna wymiana przedmiotów i pieniędzy | `ibeconomy.trade` |
| `/halloffame <mapa> [sezon]` · `/baltop <mapa> season [n]` | `hof`, `seasons` | Topy minionych sezonów | `ibeconomy.halloffame` |
| `/mapmoney [<skąd>] <dokąd> <kwota>` | `movemoney` | Przenieś własne pieniądze na inną mapę (prowizja, w jedną stronę) | `ibeconomy.mapmoney` |
| `/realty [list\|buy\|rent\|extend\|my\|info\|sell\|tp] <region>` | `estate`, `houses` | Kup lub wynajmij region WorldGuard | `ibeconomy.realty` |
| `/goal` · `give <cel> <kwota>` | `goals`, `crowdfund` | Cele serwera | `ibeconomy.goal` |
| `/referral <gracz>` | `ref`, `invitedby` | Podaj, kto cię zaprosił | `ibeconomy.referral` |
| `/insurance [buy <dni>]` | `insure` | Ubezpieczenie od utraty przy śmierci | `ibeconomy.insurance` |
| `/lend <gracz> <kwota> <procent> <dni>` · `accept` · `deny` · `repay` · `list` | `p2ploan` | Pożyczki między graczami | `ibeconomy.lend` |
| `/promo <kod>` | `promocode` | Użyj kodu promocyjnego | `ibeconomy.promo` |
| `/ibcase [keys\|history]` | `cases`, `crates` | Twoje klucze do skrzyń i ostatnie nagrody | `ibeconomy.case.use` |
| `/ah` | `auction` | Aukcja twojej mapy (menu) | `ibeconomy.auction` |
| `/ah sell <cena> [ilość] [waluta]` · `/ah bid <start> [waluta]` | | Wystaw przedmiot z ręki · licytacja | `ibeconomy.auction` |
| `/ah player <nick>` · `/ah search <tekst>` · `/ah my` · `/ah help` | | Oferty gracza · szukaj · twoje oferty · pomoc | `ibeconomy.auction` |
| `/ibmail` · `/ibmail send <gracz> [notka]` | `mail`, `parcels` | Skrzynka · wyślij przedmiot z ręki | `ibeconomy.auction` |
| `/orders [map]` · `/orders create <item\|hand> <amount> <price> [currency]` · `my` · `search <text>` | `order` | Zlecenia kupna: menu · utwórz · twoje · szukaj | `ibeconomy.orders` |
| `/market [map]` · `/market buy <item> <n>` · `/market sell <item> <n\|all>` |  | Giełda z wykresami · kup · sprzedaj | `ibeconomy.market` |
| `/clan` · `create <name> <tag>` · `list` · `join` · `leave` · `invite` · `accept` · `deny` · `kick` · `role` · `transfer` · `bank` · `chest` · `home` · `sethome` · `delhome` · `chat` · `tag` · `levels` · `settings` · `rename` · `desc` · `log` · `top` · `disband` · `base` · `tasks` · `boost` · `salary` · `bonus` · `ally` · `unally` · `war` · `fame` | `clans` | Klany: menu, zakładanie, dołączanie, role, bank, magazyn, dom, tag, topy | `ibeconomy.clan` |
| `/cc [text]` | `clanchat` | Czat klanu | `ibeconomy.clan` |
| `/ac <text>` | — | Wiadomość do klanu i sojuszników | `ibeconomy.clan` |
| `/dmarket [map]` · `player` · `search` · `my` | `rubymarket` | Rynek donatów: przedmioty za rubiny | `ibeconomy.dmarket` |
| `/dmarket sell <price> [amount]` |  | Wystaw przedmiot z ręki za rubiny | `ibeconomy.dmarket` |
| `/topkills [day\|week\|wipe\|all] [map\|server]` · `/toponline` | `killtop`, `playtop` | Top zabójstw · top czasu gry | `ibeconomy.playertops` |
| `/ah prices [item]` |  | Historia cen aukcji | `ibeconomy.auction` |
| `/findshop [item\|hand]` · `/myshops` | `shops` | Znajdź sklep na mapie · twoje sklepy | `ibeconomy.findshop` |
| `/sellchest` · `/sellchest buy` · `/sellwand buy` |  | Twój limit i skrzynie · kup skrzynię lub różdżkę | `ibeconomy.sellchest` |
| `/cmdprices` |  | Płatne komendy i ceny | `ibeconomy.commandcost.list` |
| `/vote` · `/vote top` |  | Strony do głosowania, twoje głosy · najlepsi | `ibeconomy.vote` |
| `/achievements [map]` | `ach` | Cele z nagrodami na twojej mapie | `ibeconomy.achievements` |
| `/collections [map]` | `collection` | Kolekcje twojej mapy: oddawanie rzeczy | `ibeconomy.collections` |
| `/contracts [map]` | `contract` | Kontrakty serwera na twojej mapie | `ibeconomy.contracts` |
| `/bid` · `/bid <amount>` | `liveauction` | Aukcja na żywo: otwórz, licytuj | `ibeconomy.auction.live` |
| `/mystats [day\|week\|month] [map]` | `moneystats` | Twoje przychody i wydatki ze słupkami | `ibeconomy.mystats` |
| `/quests` | `tasks` | Zadania dzienne i tygodniowe | `ibeconomy.quests` |
| `/path [mapa]` (1.5.7) | `newbie` | Ścieżka nowicjusza: kroki i nagrody | `ibeconomy.path` |
| `/moveitems [mapa]` (1.5.8) | `itemmove` | Przenoszenie rzeczy między Anarchiami | `ibeconomy.moveitems` |
| `/arena [id]` (1.6.0) | | okno aren; `/arena pvp-1` — od razu na tę | `ibeconomy.arena` |
| `/arena leave` (1.6.0) | | wyjść z areny | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` (1.6.0) | | top wojowników areny | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | | to samo co `/arena`: okno aren; `/pvp pvp-1` — od razu na tę, `/pvp leave` — wyjście | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` (1.6.0) | | pojedynki: okno albo od razu wyzwanie | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | | pojedynek z zestawem serwera: własne rzeczy są chowane i wracają | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | | pojedynek o pieniądze własnymi rzeczami, obaj zachowują ekwipunek | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | | pojedynek o wszystko: stawka i cały ekwipunek przegranego | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` (1.6.0) | | przyjąć wyzwanie, odmówić | `ibeconomy.duel` |
| `/duel test [arena]` (1.6.0) | | admin próbuje areny pojedynków sam: punkty i tablica, bez stawek; wyjście: `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` (1.6.0) | | czy jesteś w walce, ochrona nowicjusza | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` (1.6.0) | | wyłączyć i włączyć sobie PvP | `ibeconomy.pvp.toggle` |
| `/mapevents` (1.6.0) | | wydarzenia mapy: co trwa i kiedy następne | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` (1.6.0) | | uruchomić lub zatrzymać wydarzenie | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` (1.6.0) | | teleport do miejsca, około 10 bloków od niego | `ibeconomy.mapevents.admin` |
| `/contest` (1.6.0) | | trwające zawody i twój wynik | `ibeconomy.contest` |
| `/courier` (1.6.0) | | wziąć paczkę | `ibeconomy.courier` |
| `/battleitems` (1.6.0) | | lista przedmiotów bojowych i ich receptury | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` (1.6.0) | | daj przedmiot graczowi | `ibeconomy.battleitems.admin` |
| `/trap` (1.6.0) | | receptura i jak używać pułapki | `ibeconomy.trap` |
| `/trap give <player> [amount]` (1.6.0) | | daj pułapkę graczowi | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` (1.6.0) | | przywrócić pełną kopię; anulować | `ibeconomy.admin` |
| `/ibe restore mysql [nazwa]` (1.6.0) | | przywrócić pliki z kopii w MySQL; bez nazwy — lista | `ibeconomy.admin` |
| `/pass` | `battlepass` | Przepustka sezonowa | `ibeconomy.pass` |
| `/events` | `ecoevents` | Wydarzenia ekonomiczne: trwające, harmonogram, bonusy | `ibeconomy.events` |
| `/ah <mapa>` · `/quests <mapa>` · `/pass <mapa>` | | Otwórz aukcję, zadania, przepustkę tej mapy (także z huba) | |

</details>

<details>
<summary><b>Komendy adminów</b></summary>

| Komenda | Działanie |
|---|---|
| `/eco give\|take\|set <gracz> <kwota> [waluta] [mapa]` | Zmień saldo. Dodaj `order:<id>` dla sklepów z dotacjami: to samo zamówienie nigdy nie zostanie wydane dwa razy |
| `/eco reset <gracz> [waluta] [mapa]` | Przywróć saldo startowe |
| `/eco history <gracz> [pay\|bank\|shop\|earn\|game\|admin] [strona] [waluta]` | Historia operacji |
| `/eco audit [24h] [pay\|bank\|shop\|earn\|game\|admin\|other] [>sum] [currency] [page]` (1.6.2) | Ostatnie operacje **wszystkich graczy**: za czas, jednego rodzaju (`pay` `bank` `shop` `earn` `game` `admin` `other`), od kwoty. Kliknięcie otwiera historię gracza |
| `/eco audit top [24h] [currency]` (1.6.2) | Kto dostał najwięcej pieniędzy od serwera |
| `/rubies give\|take\|set <gracz> <kwota>` | To samo dla dodatkowej waluty |
| `/ibeconomy reload` | Przeładuj konfigurację, waluty i teksty |
| `/ibeconomy info` · `currencies` · `groups` | Stan, lista walut, lista map |
| `/ibeconomy network` | Sieć: które serwery działają |
| `/ibeconomy reset <waluta> <mapa\|all> <kwota> [--force]` | Wipe waluty na mapie. Chronione waluty wymagają `--force` |
| `/ibeconomy startbalance <waluta> <mapa> <kwota\|default>` | Saldo startowe nowych graczy na mapie |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Import sald (CMI, XConomy i TNE z ich bazy SQLite) |
| `/ibeconomy import sqlite` | Przenieść wszystko z `data.db` do MySQL |
| `/contracts start <preset\|random> [map]` · `/contracts stop <id>` · `/bid start <lot\|random> [map]` · `/bid stop` · `/achievements reset <player> [map]` | Uruchom lub zatrzymaj kontrakt, aukcję na żywo; wyzeruj osiągnięcia |
| `/ibeconomy doctor` · `/ibeconomy report [discord]` · `/ibeconomy import shopgui\|economyshopgui` | Sprawdź ustawienia; raport ekonomii; import sklepów |
| `/ibeconomy hide\|unhide <gracz>` | Ukryj gracza w rankingu |
| `/ibeconomy players` | Menu admina: gracze → salda, kliknij, aby dać lub zabrać; „← Wstecz” wraca do listy graczy; przycisk mapy wybiera, gdzie trafiają dolary (nigdy do huba) |
| `/ibeconomy menu` (1.6.2) | Otwiera menu mapy, na której stoisz, to samo co `/ibm` |
| `/ibeconomy update` | Sprawdź nową wersję od razu |
| `/ibeconomy welcome [gracz]` | Pokaż powitanie przy wejściu |
| `/ibeconomy backup` · `backups` · `restore <plik>` | Kopie zapasowe |
| `/ibeconomy freeze\|unfreeze <gracz>` · `frozen` | Ochrona: zamroź pieniądze gracza |
| `/ibeconomy confirm` · `cancel` | Potwierdź lub anuluj wipe, import albo przywrócenie |
| `/eco undo <nr>` | Cofnij operację (`#nr` z `/eco history`); przelew wraca do nadawcy. `/eco undo <gracz>` pokaże ostatnie operacje gracza; wiersze `/eco history` są klikalne |
| `/eco stats [dni]` | Statystyki gospodarki: sumy, pieniądze utworzone i usunięte według typu |
| `/treasury` · `give <gracz> <kwota> [waluta] [mapa]` · `take <kwota> [waluta] [mapa]` · `add <kwota> [waluta] [mapa]` | Skarbiec serwera |
| `/toprewards` | Nagrody za top: okresy, nagrody, pozostały czas |
| `/toprewards payout <okres>` | Wypłać nagrody za top teraz i zacznij nowy okres |
| `/ibtrader holo <id\|all> <setting> <value>` · `/ibcase holo` · `/ibstatue holo` | Napis nad postawionym NPC, skrzynią, posągiem |
| `/clanadmin list \| info \| rename \| leader \| kick \| xp \| bank \| vault \| log \| freeze \| delete \| spy \| base <tag> [remove] [map] \| point create\|delete\|list` | Zarządzanie dowolnym klanem |
| `/privat` · `info` · `add\|remove <gracz>` · `list` · `view` · `menu` · `toggle` | Działki z bloków |
| `/privat repair` · `upgrade` · `shield <godziny>` · `hide` · `holo [on\|off]` · `effects` · `shop` · `sethome` | Działka: naprawa, tarcza, ukryta, efekty, sklep |
| `/phome [n]` · `/privat home [n]` | Teleport na własną działkę |
| `/privat give <gracz> <rodzaj> [ilość]` · `delete` · `list <gracz>` · `cleanup [180] [map] [confirm]` | Admin: działki |
| `/lottery draw` | Rozlosuj loterię teraz |
| `/loan info <gracz>` · `forgive <gracz>` | Zobacz lub umorz pożyczkę gracza |
| `/ibeconomy open <gracz> <akcja>` | Otwórz menu graczowi: `bank`, `top`, `shop`, `daily`, `lottery`, `realty`, `exchange`, `trader:<id>`, `case:<id>`, `casino:<gra>`, `command:...` i inne (NPC innych pluginów, przyciski) |
| `/ibholo create [nazwa] <szablon> [argument]` · `templates` · `set` · `text` · `move` · `delete` · `list` · `refresh` | Hologramy z 67 szablonów: topki, kopalnia, cel, loteria, skarbiec, event, tablica, osobiste saldo, przyciski; animacje, rozmiar, tło, akcja po kliknięciu (także `/ibe holo`) |
| `/ibtrader create <id> [szablon\|mob] [mapa]` · `presets` · `additem` · `addcommand` · `addtrade` · `set` · `move` · `list` · `info` · `open` · `delete` | Handlarze NPC: sklep za pieniądze, okno wieśniaka, urzędnicy otwierający menu |
| `/ibcase create <id> <template> [mapa]` · `delete` · `list` · `templates` · `givekey <player> <template> [n] [virtual\|item]` · `takekey` · `givetotem` · `additem` · `open` · `addprize` · `template create\|set\|map\|removeitem\|delete\|info` | Skrzynie: postaw na bloku, daj klucze i totemy, dodaj nagrody |
| `/slots create <id>` · `delete <id>` · `list` | Automaty: blok, na który patrzysz, staje się automatem |
| `ibtopup <gracz> <kwota> [id-płatności]` | Doładowanie dotacji z konsoli lub strony; ten sam id płatności nigdy nie jest wydany dwa razy |
| `/ibeconomy reset ...` (1.2.0) | Przed wipem: kopia wszystkich sald i top mapy zapisany jako sezon |
| `/realty add <region> sale <cena> [waluta] [świat]` · `add <region> rent <cena> <dni> ...` · `remove\|free <region>` · `cleanup [180] [map] [confirm]` | Wystaw regiony WorldGuard, zdejmij, eksmituj |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Odnawiające się kopalnie |
| `/goal create <id> <kwota> [nazwa]` · `addcmd <id> <komenda>` · `clearcmd` · `delete` · `reset <cel>` | Uruchom cel serwera z gry (game/goals.yml), dodaj komendy, usuń, zacznij od nowa |
| `/ah admin list [gracz]` · `/ah admin remove <id>` · `/ah admin clear <gracz>` | Oferty aukcji: lista · zdejmij jedną · zdejmij wszystkie gracza |
| `/pass addxp <gracz> <xp>` | Daj XP przepustki |
| `/ibe setup` · `/ibe editor` · `/ibe language <auto\|ru\|en…>` | Kreator ustawień · edytor |
| `/ibe search <słowo>` · `/ibe find` (1.5.7) | Szukanie w ustawieniach |
| `/path start\|stop [gracz]` (1.5.7) | Zacząć ścieżkę od nowa albo zabrać |
| `/sellchest give <player> [n]` · `/sellwand give <player> [uses]` | Daj skrzynię sprzedającą · różdżkę (0 – bez limitu) |
| `/vote test <player>` | Głos próbny |
| `/autobalance` · `run` · `reset` | Autobalans: raport · policz teraz · wróć do 100% |
| `/dupecheck` · `/dupecheck <player>` | Alerty o dupe · cenne rzeczy gracza |

Zamiast `/ibeconomy` można pisać `/ibe` lub `/ibeco`. Każda akcja admina trafia do `admin-actions.log`.

</details>

<details>
<summary><b>Wszystkie uprawnienia</b></summary>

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
| `ibeconomy.eco.audit` | op | `/eco audit` (1.6.2) |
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
| `ibeconomy.sign.create.sellall` | op | Tworzenie tabliczek `[SellAll]` (sprzedaż wszystkiego jednym klikiem) |
| `ibeconomy.sign.admin` | op | Otwieranie i niszczenie cudzych skrzyń i tabliczek sklepów |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.trader.admin` | op | `/ibtrader` |
| `ibeconomy.trader.remote` | false | 1.4.8: otwieranie handlarzy przyciskami menu bez podchodzenia do NPC (`…remote.<sklep>` — jeden sklep) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.trader.use` | wszyscy | Handel z handlarzami NPC |
| `ibeconomy.case.admin` | op | `/ibcase` |
| `ibeconomy.case.use` | wszyscy | Otwierać skrzynie |
| `ibeconomy.casino` · `casino.<gra>` | wszyscy | Menu kasyna i każda gra (`coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`); stare `ibeconomy.coinflip` dalej działa |
| `ibeconomy.casino.admin` | op | `/slots create\|delete` |
| `ibeconomy.casino.unlimited` | nikt | Bez dziennego limitu w kasynie |
| `ibeconomy.jobs.vip` | nikt | Więcej zawodów naraz |
| `ibeconomy.dupewatch.bypass` | nikt | Nie sprawdzane przez ochronę przed duplikacją |
| `ibeconomy.update.notify` | op | Informacja przy wejściu o nowej wersji IB Economy |
| `ibeconomy.topup` | nikt | `ibtopup` od gracza (tylko przy `donations.console-only: false`); konsola go nie potrzebuje |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | wszyscy | Komendy graczy 1.2.0 i zarobki |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free\|cleanup`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | wszyscy | `/toprewards` (1.2.1) |
| `ibeconomy.clan` | wszyscy | `/clan`, `/cc` — klany i czat klanu |
| `ibeconomy.clan.admin` | OP | `/clanadmin` — zarządzanie dowolnym klanem, czytanie czatów |
| `ibeconomy.dmarket` | wszyscy | `/dmarket` — rynek donatów |
| `ibeconomy.playertops` | wszyscy | `/topkills`, `/toponline` — top zabójstw i top czasu gry |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | wszyscy | działki, `/phome` |
| `ibeconomy.privat.admin` | op | dawać, usuwać, otwierać i niszczyć każdą działkę |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | nikt | więcej działek: `privat.limit.5` — 5 na mapę |
| Dowolne uprawnienie z `playtime-rewards.rewards.<nazwa>.permission` (przykład `ibeconomy.reward.vip`) | nikt | Ta nagroda za czas gry (przy `mode: best` wygrywa największa) |
| `ibeconomy.earn.vip` | nikt | Bonus do pieniędzy za moby i rudy (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | nikt | Nie sprawdzany przez ochronę przed multikontami |
| `ibeconomy.realty.unlimited` | nikt | Bez limitu regionów |
| `ibeconomy.referral.late` | nikt | `/referral` po `claim-within-minutes` |
| `ibeconomy.auction` | wszyscy | `/ah` i `/ibmail` |
| `ibeconomy.auction.admin` | op | `/ah admin` |
| `ibeconomy.orders.admin` | op | Zamykanie cudzych zleceń |
| `ibeconomy.findshop.teleport` | op | Teleport do sklepu z `/findshop` |
| `ibeconomy.sellchest` | wszyscy | Kupno i używanie skrzyni sprzedającej i różdżki |
| `ibeconomy.sellwand.use` | operatorzy | Kupno i używanie różdżki sprzedaży |
| `ibeconomy.sellchest.admin` | op | Dawanie, otwieranie i niszczenie każdej skrzyni sprzedającej |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | false | Wszystkie komendy za darmo · jedna komenda za darmo |
| `ibeconomy.vote.admin` · `ibeconomy.autobalance` · `ibeconomy.dupewatch` | op | Głosy próbne · autobalans · wykrywanie dupe |
| `ibeconomy.achievements` · `ibeconomy.collections` · `ibeconomy.contracts` · `ibeconomy.auction.live` · `ibeconomy.mystats` | wszyscy | Komendy 1.5.1 dla graczy |
| `ibeconomy.contracts.admin` · `ibeconomy.achievements.admin` · `ibeconomy.mystats.others` | op | Kontrakty, zerowanie osiągnięć, statystyki innych |
| `ibeconomy.quests` | wszyscy | `/quests` |
| `ibeconomy.path` | wszyscy | `/path` |
| `ibeconomy.moveitems` | wszyscy | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | nikt | `/moveitems`: bez dziennego limitu, nie ma nikt |
| `ibeconomy.arena` | wszyscy | areny: wejście, wyjście, top |
| `ibeconomy.arena.bypass` | nikt | wejść na zamkniętą arenę bez wejścia |
| `ibeconomy.duel` | wszyscy | pojedynki o stawkę |
| `ibeconomy.pvp` | wszyscy | `/pvpmode`: walka i ochrona nowicjusza |
| `ibeconomy.pvp.toggle` | nikt | `/pvpmode on` i `/pvpmode off`, potrzebne też `toggle.enabled` |
| `ibeconomy.combat.bypass` | admini | komendy działają też w walce |
| `ibeconomy.mapevents` | wszyscy | okno wydarzeń |
| `ibeconomy.mapevents.admin` | admini | `/mapevents start`, `stop` i `tp`, przycisk teleportu na czacie |
| `ibeconomy.contest` | wszyscy | okno zawodów |
| `ibeconomy.courier` | wszyscy | brać paczki |
| `ibeconomy.battleitems` | wszyscy | wytwarzać, oglądać i używać przedmiotów bojowych |
| `ibeconomy.battleitems.admin` | admini | dawać przedmioty bojowe |
| `ibeconomy.trap` | wszyscy | wytwarzać, oglądać i stawiać pułapkę |
| `ibeconomy.trap.admin` | admini | dawać pułapkę |
| `ibeconomy.pass` | wszyscy | `/pass` |
| `ibeconomy.pass.admin` | op | `/pass addxp` |
| `ibeconomy.events` | wszyscy | `/events` |

`ibeconomy.protection.alerts` (op) dostaje też alerty o multikontach; `ibeconomy.tax.exempt` zwalnia też z podatku dochodowego.

Wszystkie uprawnienia administracyjne 1.1 są w `ibeconomy.admin`. Przykłady dla LuckPerms: `/lp group default permission set ibeconomy.coinflip false` (wyłączyć komendę graczom), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Zwykli gracze nie mogą zmieniać cudzych sald: każda taka komenda wymaga `ibeconomy.eco` lub `ibeconomy.admin`.

**Ukrywanie adminów w rankingu.** Daj graczowi lub grupie `ibeconomy.top.exempt`, a zniknie ze wszystkich rankingów: `/baltop`, menu rankingu, placeholderów rankingu i panelu WWW. Jego pieniądze pozostają nietknięte, a własne komendy salda działają normalnie. Przykład dla LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Po odebraniu uprawnienia (lub ustawieniu `false`) gracz wraca do rankingu, gdy tylko wejdzie na serwer lub otworzy `/baltop`. Uwaga: `*` obejmuje też to uprawnienie, więc właściciel z `*` jest ukryty; aby zostać w rankingu, ustaw je jawnie: `/lp group owner permission set ibeconomy.top.exempt false`.

</details>

<a id="all-placeholders"></a>

<details>
<summary><b>Wszystkie placeholdery</b></summary>

| Placeholder | Wartość | Przykład |
|---|---|---|
| `%ibeco_balance%` | Waluta główna na obecnej mapie | `%ibeco_balance%` → 1500.5 |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` | `%ibeco_balance_formatted%` → 1 500.50$<br>`%ibeco_balance_short%` → 1.5k$ |
| `%ibeco_balance_<waluta>%` | Inna waluta, np. `%ibeco_balance_rubies%` | `%ibeco_balance_rubies%` → 25<br>`%ibeco_balance_rubies_formatted%` → 25♦ |
| `%ibeco_balance_<waluta>_<mapa>%` | Saldo na wskazanej mapie | `%ibeco_balance_dollars_anarchy_formatted%` → 3 120.00$ |
| `%ibeco_top_<waluta>_<n>_name%` · `_value` · `_value_formatted` | Miejsce `n` w rankingu | `%ibeco_top_dollars_1_name%` → Steve<br>`%ibeco_top_dollars_1_value%` → 98000<br>`%ibeco_top_dollars_1_value_formatted%` → 98 000.00$ |
| `%ibeco_top_<waluta>_position%` | Miejsce gracza | `%ibeco_top_dollars_position%` → 4 |
| `%ibeco_currency_<waluta>_symbol%` · `_name` · `_plural` | Nazwy waluty | `%ibeco_currency_dollars_symbol%` → $<br>`%ibeco_currency_dollars_name%`<br>`%ibeco_currency_dollars_plural%` |
| `%ibeco_group%` | Obecna mapa | `%ibeco_group%` → Survival |
| `%ibeco_server_total_<waluta>%` | Wszystkie pieniądze waluty na serwerze | `%ibeco_server_total_dollars_short%` → 2.4M$ |
| `%ibeco_paytoggle%` | Czy gracz przyjmuje przelewy | `%ibeco_paytoggle%` → true |
| `%ibeco_treasury%` · `%ibeco_treasury_<waluta>[_<mapa>]%` | Pieniądze w skarbcu | `%ibeco_treasury_formatted%` → 54 000.00$<br>`%ibeco_treasury_dollars%`<br>`%ibeco_treasury_dollars_anarchy%` |
| `%ibeco_toprewards_<okres>_left%` | Czas do wypłaty nagród za top (`week`, `month`) | `%ibeco_toprewards_week_left%` → 2d 5h<br>`%ibeco_toprewards_month_left%` |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Działki: liczba, limit, czy trwa rajd | `%ibeco_privat_count%` → 2<br>`%ibeco_privat_limit%` → 3<br>`%ibeco_privat_raid%` → false |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | Działka, na której stoi gracz | `%ibeco_privat_here_owner%` → Steve<br>`%ibeco_privat_here_type%`<br>`%ibeco_privat_here_hp%` → 8<br>`%ibeco_privat_here_max%` → 10<br>`%ibeco_privat_here_shield%` → 1h 20m |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Pożyczka: dług, pozostały czas, `true/false` | `%ibeco_loan_debt%` → 550<br>`%ibeco_loan_due%` → 2d 5h<br>`%ibeco_loan_overdue%` → false |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Lokaty: liczba i suma | `%ibeco_terms_count%` → 1<br>`%ibeco_terms_total%` → 5000 |
| `%ibeco_bounty%` | Nagroda za głowę gracza | `%ibeco_bounty_formatted%` → 1 000.00$ |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Codzienna nagroda | `%ibeco_daily_streak%` → 5<br>`%ibeco_daily_ready%` → true<br>`%ibeco_daily_next%` → 3h 10m |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Loteria | `%ibeco_lottery_pot_formatted%` → 12 000.00$<br>`%ibeco_lottery_tickets%` → 5<br>`%ibeco_lottery_next%` → 6h 15m |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Skarbiec klanu | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_balance_formatted%` → 250 000.00$ |
| `%ibeco_pay_left[_<waluta>]%` | Ile jeszcze można dziś przelać | `%ibeco_pay_left%` → 40000<br>`%ibeco_pay_left_rubies%` → ∞ |
| `%ibeco_balances%` · `%ibeco_balances_<waluta>%` | Pieniądze na wszystkich mapach w jednej linii (bez `join-message.hide-maps`) | `%ibeco_balances%` → Survival: 12 450$ · Anarchy: 3 120$<br>`%ibeco_balances_dollars%`<br>`%ibeco_balances_short%` → Survival: 12.4k$ · Anarchy: 3.1k$ |
| `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` | Gracze online: łącznie · każda mapa w jednej linii (bez `no-income-maps`) · na jednej mapie | `%ibeco_online%` → 17<br>`%ibeco_online_maps%` → Anarchy 5 • Survival 12<br>`%ibeco_online_anarchy%` → 5 |
| `%ibeco_bank%` · `%ibeco_bank_<mapa>%` | Oszczędności w banku | `%ibeco_bank_formatted%` → 5 000.00$<br>`%ibeco_bank_survival_formatted%` |
| `%ibeco_season_<mapa>%` · `%ibeco_hof_<mapa>_<miejsce>_name%` · `_value` | Sezony: ostatni numer; top ostatniego sezonu | `%ibeco_season_anarchy%` → 3<br>`%ibeco_hof_anarchy_1_name%` → Steve<br>`%ibeco_hof_anarchy_1_value_formatted%` → 98 000.00$<br>`%ibeco_season_all%`<br>`%ibeco_hof_all_1_name%`<br>`%ibeco_hof_all_1_value%` |
| `%ibeco_mine_<kopalnia>_reset%` · `%ibeco_mine_<kopalnia>_left%` | Kopalnia: czas do odnowienia, ile % zostało | `%ibeco_mine_iron_reset%` → 12m<br>`%ibeco_mine_iron_left%` → 64 |
| `%ibeco_earned_hour%` | Zarobione na mobach i rudach w tej godzinie | `%ibeco_earned_hour%` → 350 |
| `%ibeco_goal_<cel>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Cel serwera | `%ibeco_goal_fountain_percent%` → 40<br>`%ibeco_goal_fountain_collected%` → 40000<br>`%ibeco_goal_fountain_target%` → 100000<br>`%ibeco_goal_fountain_left%` → 60000<br>`%ibeco_goal_fountain_name%`<br>`%ibeco_goal_fountain_mine%` → 500 |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Zaproszeni, zaliczeni | `%ibeco_referrals%` → 3<br>`%ibeco_referrals_paid%` → 2 |
| `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` · `%ibeco_cases_opened%` | Wszystkie wirtualne klucze / klucze-przedmioty w ekwipunku / razem; `_<szablon>` na końcu — jedna skrzynka: `%ibeco_case_keys_legendary%`. Otwarte skrzynki | `%ibeco_case_keys%` → 4<br>`%ibeco_case_keys_items%` → 1<br>`%ibeco_case_keys_total%` → 5<br>`%ibeco_case_keys_legendary%` → 2<br>`%ibeco_case_keys_items_legendary%`<br>`%ibeco_case_keys_total_legendary%`<br>`%ibeco_cases_opened%` → 31 |
| `%ibeco_insurance%` · `%ibeco_insured%` | Ubezpieczenie: pozostały czas, `true/false` | `%ibeco_insurance%` → 3d 4h<br>`%ibeco_insured%` → true |
| `%ibeco_debt%` · `%ibeco_lent%` | Winien graczom, winni tobie | `%ibeco_debt%` → 0<br>`%ibeco_lent%` → 1000 |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Własne regiony, wolne oferty | `%ibeco_realty_owned%` → 1<br>`%ibeco_realty_free%` → 6 |
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Kasyno, wszystkie gry: rundy, wygrane, przegrane, % wygranych, postawione, zysk | `%ibeco_casino_played%` → 120<br>`%ibeco_casino_won%` → 55<br>`%ibeco_casino_lost%` → 65<br>`%ibeco_casino_winrate%` → 45<br>`%ibeco_casino_wagered%` → 24000<br>`%ibeco_casino_profit%` → -1500 |
| `%ibeco_casino_<gra>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | To samo dla jednej gry | `%ibeco_casino_crash_played%`<br>`%ibeco_casino_crash_won%`<br>`%ibeco_casino_crash_lost%`<br>`%ibeco_casino_crash_winrate%`<br>`%ibeco_casino_crash_wagered%`<br>`%ibeco_casino_crash_profit%` |
| `%ibeco_casino_<gra>_plays_left%` · `%ibeco_casino_loss_left%` | Ile gier zostało dziś · ile jeszcze można dziś przegrać (`∞` — bez limitu) | `%ibeco_casino_crash_plays_left%` → 12<br>`%ibeco_casino_loss_left%` → ∞ |
| `%ibeco_casino_top_<gra\|all>_<n>_name%` · `_value` | Top kasyna według zysku | `%ibeco_casino_top_crash_1_name%` → Steve<br>`%ibeco_casino_top_crash_1_value%`<br>`%ibeco_casino_top_all_1_name%`<br>`%ibeco_casino_top_all_1_value%` |
| `%ibeco_casino_top_map_<mapa\|all>_<n>_name%` · `_value` | Top jednej mapy według zysku (wszystkie gry); `all` — wszystkie mapy | `%ibeco_casino_top_map_anarchy_1_name%`<br>`%ibeco_casino_top_map_anarchy_1_value%`<br>`%ibeco_casino_top_map_all_1_name%` |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Otwarte zakłady monety, największy | `%ibeco_coinflip_open%` → 3<br>`%ibeco_coinflip_biggest%` → 5000 |
| `%ibeco_jackpot_pot[_<mapa>]%` · `_players` · `_left` · `_chance` · `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Jackpot: pula, gracze, sekundy do losowania, twoja szansa %; ostatni zwycięzca i pula | `%ibeco_jackpot_pot%` → 4500<br>`%ibeco_jackpot_pot_anarchy%`<br>`%ibeco_jackpot_players%` → 3<br>`%ibeco_jackpot_left%` → 25<br>`%ibeco_jackpot_chance%` → 33<br>`%ibeco_jackpot_last_winner%` → Steve<br>`%ibeco_jackpot_last_pot%` |
| `%ibeco_crash_multiplier[_<mapa>]%` · `_state` · `_players` · `_left` · `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: mnożnik, stan, gracze, sekundy do startu; ostatnie wyniki | `%ibeco_crash_multiplier%` → 1.84<br>`%ibeco_crash_multiplier_anarchy%`<br>`%ibeco_crash_state%`<br>`%ibeco_crash_players%` → 2<br>`%ibeco_crash_left%` → 8<br>`%ibeco_crash_history%`<br>`%ibeco_crash_last%` → 2.31 |
| `%ibeco_roulette_left[_<mapa>]%` · `_players` · `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Ruletka: sekundy do obrotu, gracze; ostatnie liczby, ostatnia liczba i kolor | `%ibeco_roulette_left%` → 20<br>`%ibeco_roulette_left_anarchy%`<br>`%ibeco_roulette_players%` → 4<br>`%ibeco_roulette_history%`<br>`%ibeco_roulette_last%` → 17<br>`%ibeco_roulette_last_color%` |
| `%ibeco_auction_lots%` · `%ibeco_auction_limit%` | Twoje oferty · twój limit | `%ibeco_auction_lots%` → 2<br>`%ibeco_auction_limit%` → 5 |
| `%ibeco_clan_tag%` · `%ibeco_clan_tag_%` · `%ibeco_clan_tag_plain%` | Tag w wybranym stylu; ze spacją po nim; bez kolorów | `%ibeco_clan_tag%` → [WOLF]<br>`%ibeco_clan_tag_%` → [WOLF]<br>`%ibeco_clan_tag_plain%` → WOLF |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` · `_level%` · `_members%` · `_online%` · `_xp%` · `_place%` · `_kills%` · `_rubies%` | Nazwa, rola, poziom, członkowie, online, XP, miejsce, zabójstwa, rubiny klanu | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_role%`<br>`%ibeco_clan_level%` → 3<br>`%ibeco_clan_members%` → 8<br>`%ibeco_clan_online%` → 2<br>`%ibeco_clan_xp%` → 3400<br>`%ibeco_clan_place%` → 1<br>`%ibeco_clan_kills%` → 57<br>`%ibeco_clan_rubies%` → 120 |
| `%ibeco_clan_wins%` · `_losses%` · `_allies%` · `_war%` · `_war_score%` · `_booster%` · `_base_level%` · `_base_hp%` · `_points%` | Wygrane i przegrane wojny, sojusznicy, obecny wróg, wynik wojny, wzmacniacz, poziom i wytrzymałość bazy, punkty | `%ibeco_clan_wins%` → 4<br>`%ibeco_clan_losses%` → 1<br>`%ibeco_clan_allies%` → 2<br>`%ibeco_clan_war%` → FOX<br>`%ibeco_clan_war_score%`<br>`%ibeco_clan_booster%`<br>`%ibeco_clan_base_level%` → 2<br>`%ibeco_clan_base_hp%`<br>`%ibeco_clan_points%` → 1 |
| `%ibeco_clantop_<level\|money\|kills\|wins>_<n>_<name\|tag\|value>[_<map>\|_all]%` | miejsce 1 w topie: `level`, `money`, `kills`, `wins`; na końcu mapa lub `all` | `%ibeco_clantop_level_1_name%` → Wolves<br>`%ibeco_clantop_level_1_tag%`<br>`%ibeco_clantop_level_1_value%`<br>`%ibeco_clantop_money_1_name_anarchy%`<br>`%ibeco_clantop_kills_2_name_all%`<br>`%ibeco_clantop_wins_1_value%` |
| `%ibeco_dmarket_lots%` · `%ibeco_dmarket_limit%` · `%ibeco_dmarket_total%` (`_<map>`, `_all`) | Twoje oferty na rynku donatów · twój limit · ofert na mapie (z mapą na końcu — tam, `all` — wszędzie) | `%ibeco_dmarket_lots%` → 1<br>`%ibeco_dmarket_limit%` → 5<br>`%ibeco_dmarket_total%` → 14<br>`%ibeco_dmarket_total_anarchy%`<br>`%ibeco_dmarket_total_all%` |
| `%ibeco_kills_day%` · `%ibeco_playtime_day%` | Twoje zabójstwa i czas: `day`, `week`, `wipe`, `all` (na końcu może być mapa) | `%ibeco_kills_day%`<br>`%ibeco_kills_week%`<br>`%ibeco_kills_wipe%`<br>`%ibeco_kills_all%`<br>`%ibeco_kills_week_anarchy%`<br>`%ibeco_kills_all_server%`<br>`%ibeco_playtime_day%`<br>`%ibeco_playtime_week%`<br>`%ibeco_playtime_wipe%`<br>`%ibeco_playtime_all%`<br>`%ibeco_playtime_all_server%` |
| `%ibeco_topkills_week_1_name%` · `%ibeco_topkills_week_1_value%` · `%ibeco_toponline_week_1_name%` · `_value%` | Miejsce w topie: nick lub wartość (na końcu może być mapa) | `%ibeco_topkills_week_1_name%` → Steve<br>`%ibeco_topkills_week_1_value%` → 34<br>`%ibeco_topkills_week_1_name_anarchy%`<br>`%ibeco_toponline_week_1_name%` → Alex<br>`%ibeco_toponline_week_1_value%`<br>`%ibeco_toponline_all_1_name_server%` |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Przedmioty w poczcie · `true`/`false` | `%ibeco_auction_mail%` → 3<br>`%ibeco_auction_has_mail%` → true |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Oferty na twojej mapie · na wszystkich mapach | `%ibeco_auction_total%` → 42<br>`%ibeco_auction_all%` → 80 |
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` · `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Zadania wykonane · dane (dzień, tydzień) | `%ibeco_quests_daily_done%` → 2<br>`%ibeco_quests_daily_total%` → 3<br>`%ibeco_quests_weekly_done%` → 1<br>`%ibeco_quests_weekly_total%` → 3 |
| `%ibeco_pass_level%` · `%ibeco_pass_max%` · `%ibeco_pass_xp%` · `%ibeco_pass_season%` | Przepustka: poziom · ostatni poziom · XP · sezon | `%ibeco_pass_level%` → 12<br>`%ibeco_pass_max%` → 30<br>`%ibeco_pass_xp%`<br>`%ibeco_pass_season%` → 1 |
| `%ibeco_event_active%` · `%ibeco_event_on%` · `%ibeco_event_left%` · `%ibeco_event_next%` · `%ibeco_event_next_in%` | Wydarzenie ekonomiczne: trwające · `true`/`false` · pozostały czas · następne · czas do niego | `%ibeco_event_active%`<br>`%ibeco_event_on%` → true<br>`%ibeco_event_left%` → 45m<br>`%ibeco_event_next%`<br>`%ibeco_event_next_in%` → 3h |
| `%ibeco_auction_total_<mapa>%` · `%ibeco_auction_map_<mapa>%` · `%ibeco_quests_daily_done_<mapa>%` · `%ibeco_pass_level_<mapa>%` (też `_xp_`, `_max_`) · `%ibeco_quests_map%` · `%ibeco_pass_map%` | To samo dla podanej mapy; nazwa mapy | `%ibeco_auction_total_anarchy%`<br>`%ibeco_auction_map_anarchy%` → Anarchy<br>`%ibeco_quests_daily_done_anarchy%`<br>`%ibeco_pass_level_anarchy%`<br>`%ibeco_pass_xp_anarchy%`<br>`%ibeco_pass_max_anarchy%`<br>`%ibeco_quests_map%`<br>`%ibeco_pass_map%` |
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Twoje zlecenia · zlecenia na mapie · wszystkie | `%ibeco_orders_mine%` → 2<br>`%ibeco_orders_total%` → 15<br>`%ibeco_orders_all%` → 30 |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Cena przedmiotu, zmiana w ciągu doby, kupno i sprzedaż | `%ibeco_market_diamond%` → 100<br>`%ibeco_market_diamond_change%` → +4.2%<br>`%ibeco_market_diamond_buy%`<br>`%ibeco_market_diamond_sell%` |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Twoje sklepy · puste · wszystkie | `%ibeco_shops_mine%` → 3<br>`%ibeco_shops_empty%` → 1<br>`%ibeco_shops_total%` → 25 |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Skrzynia sprzedająca: zostało dziś, limit, sprzedano (też `_formatted`, `_short`), liczba skrzyń | `%ibeco_sellchest_left_formatted%`<br>`%ibeco_sellchest_limit_formatted%`<br>`%ibeco_sellchest_sold_formatted%`<br>`%ibeco_sellchest_count%` → 1 |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Głosy · dni z rzędu · wspólny cel: teraz, cel, brakuje | `%ibeco_votes_total%` → 12<br>`%ibeco_votes_streak%` → 3<br>`%ibeco_votes_party%` → 20<br>`%ibeco_votes_party_goal%` → 50<br>`%ibeco_votes_party_left%` → 30 |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Cena komendy · dochód po autobalansie, % | `%ibeco_command_price_home%` → 50<br>`%ibeco_autobalance%` → 90 |
| `%ibeco_jobs%` · `%ibeco_job_<job>_level%` · `%ibeco_job_<job>%` | Twoje zawody · poziom w zawodzie · `true`, jeśli go masz | `%ibeco_jobs%`<br>`%ibeco_job_miner_level%` → 4<br>`%ibeco_job_miner%` → true |
| `%ibeco_booster%` · `%ibeco_booster_left%` · `%ibeco_booster_global%` · `%ibeco_booster_global_left%` · `%ibeco_booster_total%` | Twój booster, ile zostało · booster serwera · łączny mnożnik | `%ibeco_booster%` → x2<br>`%ibeco_booster_left%` → 40m<br>`%ibeco_booster_global%`<br>`%ibeco_booster_global_left%`<br>`%ibeco_booster_total%` → x2 |
| `%ibeco_kit_<kit>%` · `%ibeco_kit_<kit>_ready%` | Ile czekać na zestaw · `true`/`false` | `%ibeco_kit_starter%` → 5h 20m<br>`%ibeco_kit_starter_ready%` → false |
| `%ibeco_daily_next_milestone%` | Następny dzień z nagrodą za serię | `%ibeco_daily_next_milestone%` → 7 |
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Zdobyte osiągnięcia i ich liczba; mapa na końcu — dla tej mapy | `%ibeco_achievements_done%` → 4<br>`%ibeco_achievements_total%` → 10<br>`%ibeco_achievements_done_anarchy%`<br>`%ibeco_collections_done%` → 1<br>`%ibeco_collections_total%`<br>`%ibeco_collections_done_anarchy%` |
| `%ibeco_title%` · `%ibeco_title_<map>%` | Wybrany tytuł | `%ibeco_title%`<br>`%ibeco_title_anarchy%` |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | Pierwszy trwający kontrakt: przedmiot, oddano, ilość, procent, czas, nagroda, twój wkład (`mine`) | `%ibeco_contract_item%`<br>`%ibeco_contract_done%`<br>`%ibeco_contract_amount%`<br>`%ibeco_contract_percent%`<br>`%ibeco_contract_time%`<br>`%ibeco_contract_reward%`<br>`%ibeco_contract_mine%`<br>`%ibeco_contract_percent_anarchy%` |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Aukcja na żywo: lot, oferta, lider, czas, mapa, czas do następnej | `%ibeco_live_auction_item%`<br>`%ibeco_live_auction_price%`<br>`%ibeco_live_auction_player%`<br>`%ibeco_live_auction_time%`<br>`%ibeco_live_auction_map%`<br>`%ibeco_live_auction_next%`<br>`%ibeco_live_auction_active%` |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Pieniądze za dzień, tydzień lub miesiąc: `in`, `out`, `net` (także `_formatted`, `_short`) | `%ibeco_mystats_day_in%`<br>`%ibeco_mystats_day_out%`<br>`%ibeco_mystats_day_net%`<br>`%ibeco_mystats_week_in%`<br>`%ibeco_mystats_week_out%`<br>`%ibeco_mystats_week_net%`<br>`%ibeco_mystats_month_in%`<br>`%ibeco_mystats_month_out%`<br>`%ibeco_mystats_month_net%`<br>`%ibeco_mystats_week_net_formatted%` |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Data następnego zaplanowanego wipe i czas do niego | `%ibeco_wipe_date%`<br>`%ibeco_wipe_time%` → 5d 3h |

Placeholdery pieniędzy przyjmują też `_formatted` i `_short` na końcu.

</details>

---

---

---

---

---

<a id="v152"></a>
## 52. Rynek donatów, top zabójstw i czasu gry, napisy (1.5.2)

<a id="donation-market"></a>
### Rynek donatów: `/dmarket`

Gracze sprzedają sobie przedmioty za walutę donacyjną (rubiny). Aukcja `/ah` zostaje za pieniądze z gry, ceny się nie mieszają.

```
/dmarket
/dmarket sell 50
/dmarket sell 50 16
/dmarket my
/ibholo create dmarket
/ibholo create button dmarket
```

Tylko stała cena, bez licytacji. Każda mapa ma własny rynek: przedmioty nie przechodzą między mapami. Kupione i niesprzedane czeka w `/ibmail`. Rubinowe oferty z aukcji przenoszą się tu same. Aby znów sprzedawać za rubiny na aukcji: `donation-market.enabled: false` i `rubies` w `auction.currencies`.

**Takie same przedmioty się nie mieszają.** Każdy przedmiot widać raz: liczba ofert i ceny za sztukę. Klik otwiera okno ze wszystkimi ofertami tego przedmiotu od różnych graczy; Wstecz wraca na tę samą stronę. `group-items: false` w `auction` lub `donation-market` pokazuje wszystkie oferty wymieszane, a klik w powtarzający się przedmiot otwiera takie samo okno. Gracz może przełączyć widok u siebie przyciskiem w menu.

<p align="center"><a href="images/gallery/1.5.2-dmarket.png"><img src="images/gallery/1.5.2-dmarket.png" alt="Rynek donacyjny: menu, hologram i przycisk" width="800"></a><br><sub>Rynek donacyjny: menu, hologram i przycisk</sub></p>

<a id="player-tops"></a>
### Top zabójstw i top czasu gry

Każda mapa liczy swoje: dziś, w tym tygodniu, od ostatniego wipe'u i cały czas. Liczenie zaczyna się od instalacji 1.5.2.

```
/topkills
/topkills week
/toponline day anarchy
/ibholo create kills-top
/ibholo create online-top anarchy
```

Nie liczą się: ta sama ofiara przez 30 minut, gracze z jednego IP, ponad 5 minut AFK, hub. Wszystko ustawisz w `player-tops`.

**Cały serwer.** Wpisz `all` zamiast mapy, a hologram połączy wszystkie mapy: zabójstw i czasu gry z całego okresu wipe'y nie zerują; pieniądze to obecna suma ze wszystkich map, wyzerowana mapa z niej wypada. Galeria sław całego serwera liczy, ile razy gracz był 1., 2. i 3. we wszystkich sezonach na wszystkich mapach. Nagrody zostają osobne dla każdej mapy. Placeholdery: `server` zamiast mapy (`%ibeco_kills_all_server%`), `%ibeco_hof_all_1_name%`, `%ibeco_hof_all_1_value%`, `%ibeco_season_all%`.

```
/ibholo create kills-top all
/ibholo create online-top all
/ibholo create top all
/ibholo create halloffame all
/baltop all
/topkills all server
/halloffame all
```

**[→ Hologramy całego serwera (all)](#holo-all)**

<a id="activity-rewards"></a>
### Nagrody za te topy

Za dzień (o północy), za tydzień (w nocy na poniedziałek) i na koniec wipe'u mapy: z harmonogramu i przez `/ibe reset`. Wygrywają trzy pierwsze miejsca; tablica-hologram pokazuje pierwszą nagrodę i zmienia się z konfiguracją.

```yaml
# plugins/IBEconomy/holograms/top-rewards.yml
top-rewards:
  activity:
    enabled: true
    day:
      currency: ""
      kills: [10000, 5000, 2500]
      online: [15000, 7500, 3500]
    week:
      currency: rubies
      kills: [40, 20, 10]
      online: [45, 25, 15]
    wipe:
      currency: rubies
      kills: [1000, 500, 250]
      online: [1500, 750, 350]
```

```
/ibholo create awards
/toprewards
/toprewards payout activity-day
```

**Aktualizacja ze starszej wersji?** Te nagrody są najpierw wyłączone, by plugin nie rozdawał rubinów bez ciebie. Sprawdź kwoty, ustaw `top-rewards.activity.enabled: true` i wpisz `/ibe reload` (albo `/ibe editor` → Funkcje).

<p align="center"><a href="images/gallery/1.5.2-tops.png"><img src="images/gallery/1.5.2-tops.png" alt="Tablica nagród, top czasu gry, sala sław, topy klanów" width="800"></a><br><sub>Tablica nagród, top czasu gry, sala sław, topy klanów</sub></p>

<a id="labels"></a>
### Napisy nad NPC, skrzyniami i posągami

Każdy napis można zmienić lub ukryć, nawet nad dawno postawionym NPC. Wszystko działa bez niego. Nazwy: `/ibtrader list`, `/ibcase list`, `/ibstatue list`.

```
/ibtrader holo miner off                      # nic nad NPC
/ibtrader holo miner title                    # tylko nazwa, z połyskiem i tłem (1.5.6)
/ibtrader holo miner name                     # zwykła plakietka z gry (jeden kolor)
/ibtrader holo miner height 0.5               # wyżej (z minusem niżej)
/ibtrader holo miner scale 1.3                # większy
/ibtrader holo miner background #A0103010     # własne tło; none — bez tła
/ibtrader holo miner text &6&lORE\n&7SELL ME  # własny tekst, \n — nowa linia
/ibtrader holo miner default                  # znów zwykły wygląd
/ibcase holo spawn off
/ibstatue holo anarchy height 0.3
```

Wszystkie naraz: `all` zamiast nazwy. Skrzynie i posągi mają te same ustawienia (oprócz `name`): `on`, `off`, `height`, `x`, `z`, `scale`, `background`, `width`, `text`, `default`. W edytorze skrzyń jest przycisk z tabliczką. Handlarzom pasuje też wszystko z `/ibholo set`: `icon`, `padding`, `facing`, `line-spacing`...

<a id="progress-bar"></a>
### Pasek postępu

`▰▰▰▰▰▰▱▱▱▱ 60%` — Jeden wszędzie: zadania, osiągnięcia, kontrakty, kolekcje, karnet, cele i hologramy. Znaki, kolory i długość są w `progress-bar`.

<a id="clan-system"></a>
## 53. Klany (1.5.2 → 1.5.3)

Gracze łączą się w klany. Klan jest jeden na cały serwer: członkowie, role, poziom i rubiny są wspólne. Bank, magazyn i domy każda mapa ma osobne, więc pieniądze i rzeczy nigdy nie przechodzą między mapami.

Klany włącza się i wyłącza w całości: `clan-system.enabled` w `config.yml` albo `/ibe editor` → Funkcje → Klany. Cała reszta (ceny, role, poziomy, tagi, wipe) jest w `clans/clans.yml`; potem `/ibe reload`.

> [!NOTE]
> **Inny plugin klanów na serwerze?** Przy SimpleClans, UltimateClans, Towny, Factions, Lands i innych własne klany same pozostają wyłączone, a `/clanbank` działa z tamtym pluginem jak dawniej. Aby mimo to użyć własnych: `clan-system.provider: own`.

### Od czego zacząć

```
/clan create Wolves WOLF                # załóż klan: nazwa, potem krótki tag
/clan list                              # znajdź klan i dołącz
/clan invite Steve                      # zaproś gracza
/clan accept                            # kto chce dołączyć
/clan                                   # menu: tu jest wszystko
/cc Hello!                              # jedna wiadomość do klanu; samo `/cc` — idą tam wszystkie
/clan home · /clan sethome              # teleport do domu klanu / ustaw go
/clan transfer · leave · disband        # przekaż klan / opuść / rozwiąż
```

<p align="center"><a href="images/gallery/1.5.2-clans.png"><img src="images/gallery/1.5.2-clans.png" alt="Menu klanu, magazyn i bank" width="800"></a><br><sub>Menu klanu, magazyn i bank</sub></p>

<a id="clan-first-steps"></a>
### Pierwszy klan krok po kroku

1. Wejdź na mapę gry (nie do huba) i wpisz `/clan create Wolves WOLF`. Najpierw nazwa, potem krótki tag. Kosztuje 10 000 $ tej mapy.
2. Zaproś znajomego: `/clan invite Steve`. On wpisuje `/clan join Wolves`. Inni znajdą was w `/clan list` i wyślą prośbę, widać ją w `/clan` → Prośby.
3. Wpłać pieniądze do banku: `/clan bank deposit 1000`. Zostają na tej mapie.
4. Stań tam, gdzie ma być dom klanu, i wpisz `/clan sethome`. Teraz każdy może użyć `/clan home`.
5. Otwórz magazyn przez `/clan chest` i wkładaj rzeczy jak do zwykłej skrzyni.
6. Wpłać rubiny: `/clan bank rubies 100`, a potem wybierz kolor w `/clan tag`. Gotowe, tag można pokazać w TAB i na czacie.

<a id="clan-menu"></a>
### Wszystkie przyciski menu `/clan`

| | |
|---|---|
| **Klan (ikona u góry)** | Lider, twoja rola, poziom, XP i miejsce w topie |
| **Członkowie** | Kto jest w klanie i online. Lider klika gracza: zmiana roli, przekazanie lidera, wyrzucenie |
| **Bank klanu** | Wpłata, wypłata, składka tygodniowa, procent od zarobku, dziennik |
| **Magazyn klanu** | Wspólna skrzynia tej mapy |
| **Dom klanu** | Lewy klik: teleport. Prawy: ustaw tutaj. Z Shift: drugi dom |
| **Poziomy klanu** | Co daje każdy poziom i za co jest XP |
| **Tag i ozdoby** | Styl tagu, ikona klanu, nowa nazwa, drugi dom, wszystko za rubiny |
| **Topy klanów** | Według poziomu, pieniędzy i zabójstw |
| **Czat klanu** | Przełącza twój czat na klan i z powrotem, jak `/cc` |
| **Prośby** | Lewy klik: kto chce dołączyć. Prawy: zaproś gracza |
| **Ustawienia klanu** | Sposób dołączania, opis, obrażenia między swoimi, role i uprawnienia, dziennik |
| **Baza** | własna chroniona ziemia klanu na mapie. [→](#clan-base) |
| **Zadania** | 3 zadania na tydzień dla całego klanu. [→](#clan-tasks) |
| **Wzmacniacze** | więcej pieniędzy dla wszystkich przez godzinę. [→](#clan-boost) |
| **Sojusze** | do 3 zaprzyjaźnionych klanów i wspólny czat. [→](#clan-allies) |
| **Wojny** | wojna o pieniądze. [→](#clan-war) |

### Role

| | Zastępca | Oficer | Członek | Nowicjusz |
|---|:---:|:---:|:---:|:---:|
| Ruszanie rzeczy w magazynie | ✔ | ✔ | ✔ | — |
| Zapraszanie i przyjmowanie | ✔ | ✔ | — | — |
| Wyrzucanie niższych ról | ✔ | ✔ | — | — |
| Wypłacanie z banku | ✔ | ✔ | — | — |
| Ustawianie domu klanu | ✔ | — | — | — |
| Ustawienia klanu | ✔ | — | — | — |
| Zmiana niższych ról | ✔ | — | — | — |
| `withdraw-per-day` | 50 000 $ | 5 000 $ | 0 $ | 0 $ |

Lider może zmienić nazwy ról, uprawnienia i limity dzienne swojego klanu: `/clan settings` → Role. Nowicjusz staje się członkiem po 3 dniach.

```
/clan role Steve officer
/clan kick Steve
```

### Poziomy

| Poziom | Potrzeba XP | Członkowie | Magazyn | Limit banku na mapę |
|---|---|---|---|---|
| 1 | 0 | 5 | 9 | 250 000 $ |
| 2 | 1 000 | 7 | 18 | 500 000 $ |
| 3 | 3 000 | 10 | 27 | 1 000 000 $ |
| 4 | 7 000 | 12 | 36 | 2 000 000 $ |
| 5 | 15 000 | 15 | 45 | 4 000 000 $ |
| 6 | 30 000 | 20 | 54 | 10 000 000 $ |

XP dają zadania, zabójstwa, sprzedaż, rudy, moby i czas gry, najwyżej 100 dziennie od gracza. Kilku graczy z jednego IP liczy się jako jeden. Wipe nigdy nie zeruje poziomu.

<a id="clan-bank"></a>
### Bank

Pieniądze wpłaca się i wypłaca na mapie, na której stoisz. Każda rola ma limit dzienny, a wszystko trafia do dziennika. Wypłaty liczą się do limitu `/pay`.

```
/clan bank
/clan bank deposit 1000
/clan bank withdraw 1000
/clan bank pay Steve 500
/clan bank fee 200
/clan bank percent 5
/clan bank log
```

Lider może ustalić tygodniową składkę na mapie i procent z zarobku (0–10%). Procent widać przed dołączeniem.

### Rubiny klanu

Rubiny może wpłacić każdy członek, ale **nikt nie może ich wypłacić**, nawet lider. Kupuje się za nie style tagu, ikonę, nową nazwę i drugi dom. Po rozwiązaniu klanu reszta wraca do wpłacających.

```
/clan bank rubies 100
/clan tag
/clan rename Wolves WOLF
```

### Magazyn

Wspólna skrzynia, osobna na każdej mapie. Gdy jedna osoba przekłada rzeczy, inni mogą tylko patrzeć, więc nic się nie duplikuje. Dziennik pokazuje, kto co włożył i wyjął. Banknotów i kluczy do skrzynek nie można wkładać.

```
/clan chest
```

<a id="clan-privat"></a>
### Otwórz swój prywat dla klanu

Stań w swoim prywacie, otwórz jego menu i kliknij przycisk klanu. Otworzy się tabela: u góry role klanu z nickami graczy, po lewej czynności — drzwi, skrzynie, budowanie. Zielone oznacza dozwolone, czerwone zabronione; kliknięcie przełącza. Kliknięcie roli zmienia całą jej kolumnę, kliknięcie czynności cały wiersz. Jeśli skrzynie są zabronione, ta rola nie może ich też zniszczyć. Kto opuści klan, od razu traci dostęp. Prywat zostaje twój. Działa tam, gdzie stoi twój blok prywatu, a nie przy domu klanu.

<p align="center"><a href="images/gallery/1.5.2-clan-privat.png"><img src="images/gallery/1.5.2-clan-privat.png" alt="Zielone: dozwolone, czerwone: zabronione, osobno dla każdej roli" width="480"></a><br><sub>Zielone: dozwolone, czerwone: zabronione, osobno dla każdej roli</sub></p>

```
/privat clan
/privat clan doors
/privat clan chests officer
/privat clan build
/privat clan off
```

`doors` / `chests` / `build` / `off` — tylko drzwi / także skrzynie / wszystko / zamknij

<a id="clan-tags"></a>
### Tagi klanu

<p align="center"><a href="images/gallery/1.5.2-clan-tags.png"><img src="images/gallery/1.5.2-clan-tags.png" alt="Style tagu, ikona klanu i top na czacie" width="800"></a><br><sub>Style tagu, ikona klanu i top na czacie</sub></p>

Lider wybiera styl w `/clan tag`. Kupiony styl zostaje na zawsze.

| id | | `format` | `price` |
|---|---|---|---|
| `plain` | Zwykły | `&8[&f%tag%&8]` | 0 |
| `green` | Zielony | `&8[&a%tag%&8]` | 0 |
| `blue` | Niebieski | `&8[&b%tag%&8]` | 0 |
| `red` | Czerwony | `&8[&#FF0000%tag%&8]` | 0 |
| `yellow` | Żółty | `&8[&e%tag%&8]` | 0 |
| `orange` | Pomarańczowy | `&8[&#FF8800%tag%&8]` | 50 |
| `pink` | Różowy | `&8[&#FF6EC7%tag%&8]` | 50 |
| `purple` | Fioletowy | `&8[&#A020F0%tag%&8]` | 50 |
| `lime` | Limonkowy | `&8[&#7CFF00%tag%&8]` | 50 |
| `navy` | Granatowy | `&8[&#3B5BFF%tag%&8]` | 50 |
| `gold` | Złoto | `&8[{gradient:#FFE29A,#FFB300}%tag%&8]` | 100 |
| `fire` | Ogień | `&8[{gradient:#FFD166,#FF3D00}%tag%&8]` | 100 |
| `ocean` | Ocean | `&8[{gradient:#67E8F9,#2563EB}%tag%&8]` | 100 |
| `emerald` | Szmaragd | `&8[{gradient:#BBF7D0,#16A34A}%tag%&8]` | 100 |
| `amethyst` | Ametyst | `&8[{gradient:#F0ABFC,#7C3AED}%tag%&8]` | 100 |
| `ruby` | Rubin | `&8[{gradient:#FF8A8A,#C00000}%tag%&8]` | 100 |
| `sunset` | Zachód słońca | `&8[{gradient:#FFB347,#FF3E8A}%tag%&8]` | 100 |
| `candy` | Cukierek | `&8[{gradient:#FF9AD5,#9AD5FF}%tag%&8]` | 100 |
| `ice` | Lód | `&8[{gradient:#FFFFFF,#38BDF8}%tag%&8]` | 100 |
| `toxic` | Toksyczny | `&8[{gradient:#EAFF00,#2ECC40}%tag%&8]` | 100 |
| `silver` | Srebro | `&8[{gradient:#FFFFFF,#8A8A8A}%tag%&8]` | 100 |
| `rainbow` | Tęcza (ruchoma) | `&8[{wave:#FF5A5A,#FFD93D,#4ADE80,#38BDF8,#C084FC}%tag%&8]` | 200 |
| `shine` | Blask (ruchomy) | `&8[{wave:#FFC93C,#FFF7D1}%tag%&8]` | 200 |
| `redrun` | Czerwony (w ruchu) | `&8[{wave:#FF0000,#FF9A9A}%tag%&8]` | 200 |
| `lava` | Lawa (w ruchu) | `&8[{wave:#FF0000,#FF8800,#FFD93D}%tag%&8]` | 200 |
| `wave` | Morska fala (w ruchu) | `&8[{wave:#67E8F9,#2563EB}%tag%&8]` | 200 |
| `poison` | Trucizna (w ruchu) | `&8[{wave:#EAFF00,#2ECC40}%tag%&8]` | 200 |
| `neon` | Neon (w ruchu) | `&8[{wave:#FF00C8,#00E5FF}%tag%&8]` | 200 |
| `galaxy` | Galaktyka (w ruchu) | `&8[{wave:#7C3AED,#F0ABFC,#38BDF8}%tag%&8]` | 200 |

**Własny styl.** Otwórz `clans/clans.yml`, sekcja `tag-styles`, skopiuj linię, zmień id, `name`, `format` i `price`, potem `/ibe reload`. `%tag%` to sam tag.

`&a` i `&#FF8800` — kolor, `{gradient:#FFE29A,#FFB300}` — przejście kolorów, `{wave:#FF5A5A,#38BDF8}` — kolor płynie (w TAB i hologramach). Na czacie wysłana linia się nie rusza, ale każda nowa wiadomość ma inne kolory.

```yaml
tag-styles:
  mint: {name: "&aMint", format: "&8[{gradient:#D9FFF0,#34D399}%tag%&8]", price: 50}
```

<a id="clan-placeholders"></a>
**Placeholdery do TAB, czatu i hologramów**

| | |
|---|---|
| `%ibeco_clan_tag%` | tag w wybranym stylu, bez klanu pusto |
| `%ibeco_clan_tag_%` | tag ze spacją po nim — wstaw tuż przed nickiem |
| `%ibeco_clan_tag_plain%` | tag bez kolorów |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` | nazwa klanu i rola gracza |
| `%ibeco_clan_level%` · `%ibeco_clan_xp%` · `%ibeco_clan_place%` | poziom, XP, miejsce wśród klanów |
| `%ibeco_clan_members%` · `%ibeco_clan_online%` · `%ibeco_clan_kills%` | członkowie, online, zabici gracze |
| `%ibeco_clan_balance_formatted%` · `%ibeco_clan_rubies%` | bank mapy, na której jest gracz; rubiny klanu |
| `%ibeco_clantop_money_1_name%` · `_tag%` · `_value%` · `%ibeco_clantop_kills_1_name_anarchy%` | miejsce 1 w topie: `level`, `money`, `kills`; na końcu mapa lub `all` |

<a id="clan-tab-chat"></a>
### Tag w TAB i na czacie krok po kroku

1. Zainstaluj PlaceholderAPI. Nic więcej nie trzeba pobierać: IB Economy sam dodaje swoje placeholdery.
2. **TAB:** otwórz `plugins/TAB/groups.yml`, wpisz poniższe linie i wykonaj `/tab reload`. Jeśli rangi mają prefiksy LuckPerms, zostaw oba: najpierw ranga, potem klan.

   ```yaml
   _DEFAULT_:
     tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
     tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
   ```

3. **CMI:** otwórz `plugins/CMI/Settings/Chat.yml`. Wstaw `%ibeco_clan_tag_%` tuż przed `{displayName}` w `GeneralFormat` i w każdej linii `GroupFormat`, potem `/cmi reload`. Dodaj tylko tag, resztę swojej linii zostaw:

   ```yaml
   GeneralFormat: '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   GroupFormat:
     '1': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
     '2': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   ```

   Jeśli tag jest tylko w `GeneralFormat`, gracze z grup w `GroupFormat` go nie będą mieć. To najczęstszy błąd.
4. **Bez pluginu czatu:** ustaw `tag.in-chat: true` w `clans/clans.yml` i wykonaj `/ibe reload`. Z CMI lub innym pluginem czatu zostaw `false`, inaczej tag może pojawić się dwa razy.
5. **Sprawdzenie:** `/papi parse me %ibeco_clan_tag_%` ma pokazać twój tag. Gracz bez klanu ma tam pusto, bez zbędnej spacji.

### Topy klanów

Według poziomu, banku i zabójstw. `all` zamiast mapy — cały serwer.

```
/clan top level
/clan top money anarchy
/clan top kills all
/clan top wins all
/ibholo create clans-top
/ibholo create clans-money anarchy
/ibholo create clans-kills all
/ibholo create button clan
```

### Co robi wipe

Wipe mapy (`/ibe reset` lub według planu) zeruje bank, magazyn i domy klanu na tej mapie. Kopia magazynu zostaje w `backups/clans`. Klan, poziom, rubiny i zakupy zostają, inne mapy bez zmian. Wszystko ustawisz w `wipe`.

<a id="clan-153"></a>
### Baza, zadania, wojny i sojusze (1.5.3)

Wszystko otwiera się z `/clan`, drugi rząd przycisków. Każda część ma swój przełącznik: `/ibe editor` → Funkcje → „Klany: …” albo `clan-system.<część>.enabled` w `clans/clan-system.yml`. Ceny i czasy są w `clans/clans.yml`.

<p align="center"><a href="images/gallery/1.5.3-clan-menu.png"><img src="images/gallery/1.5.3-clan-menu.png" alt="Menu klanu, role, zadania tygodnia i wzmacniacze" width="800"></a><br><sub>Menu klanu, role, zadania tygodnia i wzmacniacze</sub></p>

| | | |
|---|---|---|
| **Baza** | `/clan base` | własna chroniona ziemia klanu na mapie |
| **Zadania** | `/clan tasks` | 3 zadania na tydzień dla całego klanu |
| **Wzmacniacze** | `/clan boost` | więcej pieniędzy dla wszystkich przez godzinę |
| **Pensje i premie** | `/clan salary` · `/clan bonus 500` | wypłaty z banku klanu |
| **Sojusze** | `/clan ally FOX` · `/ac Hi!` | do 3 zaprzyjaźnionych klanów i wspólny czat |
| **Wojny** | `/clan war FOX 20000` | wojna o pieniądze |
| **Punkty do zajęcia** | `/clanadmin point create` | trzymaj miejsce i zarabiaj dla klanu |
| **Sala sław klanów** | `/clan fame` | najlepsze klany minionych sezonów |

<a id="clan-windows"></a>
### Okna wpisywania w Minecraft 1.21.6+

Na 1.21.6+ (serwer i klient) kwoty i nazwy wpisuje się w oknie Minecrafta, a nie na czacie. Obecna wartość jest już w polu, **Wstecz** wraca do menu klanu.

| | |
|---|---|
| **Okno otwiera się dla** | założenie klanu i zmiana nazwy (nazwa i tag razem), opis, nazwa roli i jej limit dzienny, wpłata, wypłata, składka, procent, rubiny, pensja, premia, stawka wojny |
| **Zawsze skrzynia, przy każdym ustawieniu** | menu klanu, magazyn, tagi, uprawnienia ról, baza, zadania, wzmocnienia, topki, wybór gracza lub klanu |

Na starszych wersjach, na Bedrocku i ze starym klientem wszystko jak dawniej: skrzynia i czat. Aby wszędzie wpisywać na czacie, ustaw w `interface/menu.yml` i wykonaj `/ibe reload`:

```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  clan-dialogs: false
```

<a id="clan-base"></a>
### Baza: Serce klanu

Serce to blok magnetytu, wokół którego jest chroniona ziemia od bedrocka po niebo. Na każdej mapie klan może mieć jedną bazę. Potrzebny jest WorldGuard 7.

<p align="center"><a href="images/gallery/1.5.3-clan-base.png"><img src="images/gallery/1.5.3-clan-base.png" alt="Serce z napisem, zakup bazy i tarcza" width="800"></a><br><sub>Serce z napisem, zakup bazy i tarcza</sub></p>

1. Zbierzcie 250 000 $ w banku tej mapy: `/clan bank deposit 250000`. Pieniądze z innej mapy się nie liczą.
2. Stań na równym miejscu, gdzie ma być Serce. W promieniu 15 bloków nie może być obcych regionów.
3. Wpisz `/clan base`, kliknij „Postaw Serce tutaj” i potwierdź. Mogą to tylko lider i zastępcy.
4. Gotowe: obcy tu nie budują i nie otwierają skrzyń. Jeśli klan nie miał domu, pojawi się tutaj.

| Poziom | Ziemia | Cena | Utrzymanie dziennie | Wytrzymałość |
|---|---|---|---|---|
| 1 | 31×31 | 250 000 $ | 5 000 $ | 10 |
| 2 | 41×41 | 500 000 $ | 8 000 $ | 15 |
| 3 | 51×51 | 1 000 000 $ | 12 000 $ | 20 |
| 4 | 61×61 | 2 000 000 $ | 20 000 $ | 25 |

- **Utrzymanie** jest pobierane z banku raz dziennie. Gdy bank jest pusty, ochrona trwa jeszcze 7 dni, a klan dostaje ostrzeżenia. Potem ziemia jest otwarta, aż znów będą pieniądze.
- **Rajdy** są tylko na mapach z `raid-maps` (domyślnie Anarchia). TNT, creepery, kryształy i withery bliżej niż 4 bloki zabierają Sercu 1 punkt. Gdy nikogo z klanu nie ma online — pół punktu. Na innych mapach bazy nie da się zniszczyć. Przycisków tarczy i naprawy tam nie ma. Mapy `anarchy1`, `anarchy2` są rozpoznawane po słowie. [→](#several-anarchies)
- **Naprawa** kosztuje 10 000 $ i przywraca całą wytrzymałość. W czasie rajdu nie można naprawiać.
- **Tarcza**: 5 000 $ za godzinę. Wybuchy wtedy nic nie robią, a ściana nie wpuszcza obcych; z bliska widać jej cząsteczki. Domyślnie klan ma 12 godzin tarczy na dobę i może brać je w częściach. [Dwa tryby i przykłady](#clan-shield)
- **Serce zniszczone**: ziemia nie jest już chroniona, nową bazę na tej mapie można postawić po 24 godzinach. Budowle zostają.
- **Kto co może**: przycisk otwiera tabelę „role × drzwi, skrzynie, budowa”. Zielone — wolno, czerwone — nie. Obok są przyciski PvP, wejście tylko dla klanu i prawa sojuszników. Wejście tylko dla klanu działa na spokojnych mapach; na mapach z rajdami może wejść każdy. PvP jest tam zawsze włączone, by klan mógł się bronić.
- **Animowany napis** nad bazą: 150 rubinów klanu, jednorazowo w `/clan tag`.

<a id="clan-shield"></a>
**Napis nad bazą** (1.5.6). Otwórz menu kliknięciem w Serce lub `/clan base`; dolny rząd ustawia napis. Widzą go tylko ci, którzy mogą zarządzać bazą.

1. Klikaj tabliczkę: przechodzi po liniach, „Linia 2 z 4”. Prawy klik — wstecz.
2. Barwnik obok pokazuje lub ukrywa tę linię.
3. Karmazynowy barwnik zmienia jej styl: zwykły, biały albo 13 z połyskiem.
4. Szmaragd dodaje własną linię: napisz tekst na czacie. Książka go zmienia, Shift+prawy klik usuwa linię.
5. Kompas obraca napis: na gracza, na północ, południe, wschód lub zachód. Mapa po prawej pokazuje tekst z obu stron: z tyłu też czyta się poprawnie.

Pierwsza linia, tag i nazwa, jest zawsze widoczna. Można w niej wyłączyć tylko płynące kolory, jeśli klan je kupił. Granice ustawia admin w `clans/clans.yml` → `base.label`: `own-lines` (ile własnych linii), `line-length` (długość), `can-hide` (co można ukryć), `styles` (style), `can-turn`.

### Tarcza: w częściach albo ściśle

Tarczę kupuje się w `/clan base` za pieniądze banku: lewy klik 1 godzina, prawy 6, Shift+klik wszystko, co zostało. W czasie rajdu nie można. Tryb wybiera admin w `clans/clans.yml`:

| | `mode: parts` — W częściach | `mode: strict` — Ściśle |
|---|---|---|
| Ile można | 12 godzin na dobę w dowolnych częściach: teraz 1 godzina, potem 6 | jeden zakup, do 12 godzin |
| Przedłużenie działającej tarczy | tak, póki zostały godziny | nie |
| Kiedy znów można kupić | 24 godziny po pierwszym zakupie znów jest 12 godzin | po przerwie 24 godzin od końca tarczy |
| Najdłuższa tarcza bez przerwy | 12 godzin, potem co najmniej 3 godziny przerwy | 12 godzin, potem co najmniej 3 godziny przerwy |

Przerwa 3 godzin jest po to, by na styku dób nie wyszła tarcza na 24 godziny: 12 godzin przed północą i 12 zaraz po niej.

**Gotowe ustawienia.** Domyślnie, 12 godzin na dobę w częściach:

```yaml
base:
  shield:
    mode: parts
    price-per-hour: 5000
    max-hours: 12
    refill-hours: 24
    min-pause-hours: 3
```

12 godzin tarczy, 8 godzin przerwy i znów 12 godzin:

```yaml
base:
  shield:
    mode: strict
    price-per-hour: 5000
    max-hours: 12
    cooldown-hours: 8
    min-pause-hours: 3
```

Potem `/ibe reload`. `refill-hours` działa tylko w `parts`, `cooldown-hours` tylko w `strict`, `min-pause-hours` w obu.

<a id="clan-tasks"></a>
### Zadania

W każdy poniedziałek na każdej mapie są 3 nowe zadania: sprzedać, wydobyć, zabić moby, zrobić questy, grać razem i inne. Postęp jest wspólny: liczy się wszystko, co członkowie robią na tej mapie. Nagroda trafia do banku tej mapy, a klan dostaje XP. Lista i nagrody: `tasks.list`.

<a id="clan-own-tasks"></a>
**Własne zadania.** Otwórz `clans/clans.yml`, sekcja `tasks`. Osiem zadań jest gotowych: zmień je, usuń albo dopisz własną linię, potem `/ibe reload`. W każdy poniedziałek plugin wybiera z listy `per-week` zadań dla każdej mapy.

```yaml
tasks:
  per-week: 3
  list:
    - {type: mine, amount: 1000, money: 20000, xp: 150}
    - {type: player-kill, amount: 15, money: 15000, xp: 150, maps: [anarchy]}
```

`amount` to ile robi cały klan razem, `money` trafia do banku tej mapy, `xp` do klanu. `maps` jest opcjonalne: bez niego zadanie może być na każdej mapie.

| `type` | Co klan ma zrobić (`amount: 100`) |
|---|---|
| `sell-money` | Sprzedaj za 100 |
| `sell-items` | Sprzedaj przedmiotów: 100 |
| `mine` | Wydobądź rudy: 100 |
| `kill` | Zabij moby: 100 |
| `player-kill` | Zabij graczy: 100 |
| `quest` | Ukończ zadania: 100 |
| `online` | Minut w grze łącznie: 100 |
| `case-open` | Otwórz skrzynki: 100 |
| `auction-sell` | Sprzedaj na aukcji: 100 |
| `auction-buy` | Kup na aukcji: 100 |
| `casino-play` | Zagraj w kasynie: 100 |
| `daily` | Odbierz nagrody dzienne: 100 |

<a id="clan-boost"></a>
### Wzmacniacze

Wszyscy członkowie zarabiają na tej mapie więcej: moby, rudy, `/sell` i prace. Sumuje się ze zwykłym `/booster`. Za pieniądze banku kupują lider i zastępcy, za rubiny — tylko lider.

| | | |
|---|---|---|
| ×1.25 | 60 min | 20 000 $ |
| ×1.5 | 60 min | 50 000 $ |
| ×1.5 | 60 min | 60 rubinów |

<a id="clan-salary"></a>
### Pensje i premie

Lider ustala pensję dla każdej roli: `/clan bank` → Pensje. Co 7 dni jest wypłacana z banku tej mapy. Kto nie grał 7 dni, nic nie dostaje. Gdy brakuje pieniędzy, plugin spróbuje następnego dnia.

```
/clan salary                            # menu pensji
/clan salary officer 5000               # oficerowie dostają po 5 000 $, 0 — usuń
/clan bonus 500                         # 500 $ dla każdego członka od razu
```

<a id="clan-allies"></a>
### Sojusze

Sojusznicy się nie ranią i piszą na `/ac`. Lider może wpuścić ich do bazy: drzwi, skrzynie albo wszystko. Do 3 sojuszników, zgodzić się muszą oba klany.

```
/clan ally FOX                          # zaproponuj sojusz; drugi klan wpisuje to samo z waszym tagiem
/clan unally FOX                        # zerwij sojusz
/ac Hi!                                 # wiadomość do swojego klanu i wszystkich sojuszników
```

<a id="clan-war"></a>
### Wojny

<p align="center"><a href="images/gallery/1.5.3-clan-wars.png"><img src="images/gallery/1.5.3-clan-wars.png" alt="Wojny, sojusze, top i sala sław klanów" width="800"></a><br><sub>Wojny, sojusze, top i sala sław klanów</sub></p>

1. Wejdź na Anarchię i rzuć wyzwanie: `/clan war FOX 20000`. 20 000 $ to stawka, musi być w banku tej mapy.
2. Drugi klan ma 24 godziny, by przyjąć lub odmówić w `/clan war`. Potem obie stawki są zamrożone i nikt ich nie wyjmie.
3. 24 godziny przygotowań, potem 3 dni walk. Zabity wróg to 1 punkt, ale ta sama ofiara liczy się raz na 10 minut. Liczą się tylko ci, którzy byli w klanach przy przyjęciu wojny.
4. Kto pierwszy zdobędzie 50 punktów albo ma więcej na końcu, bierze obie stawki minus 5% podatku. Przy remisie pieniądze wracają.

```
/clan war                               # trwające wojny i wyzwania
/clan war FOX 20000                     # wyzwij klan FOX, stawka 20 000 $
/clan war surrender                     # poddaj się, obie stawki bierze wróg
```

Klanu młodszego niż 3 dni nie można wyzwać. Następna wojna z tym samym klanem — po 3 dniach. Przy wipie mapy stawki wracają.

<a id="clan-points"></a>
### Punkty do zajęcia

Punkt na Anarchii stawia admin. Klan stoi w kręgu 5 minut i go zajmuje. Dopóki punkt jest wasz i ktoś z klanu jest online, do banku wpływa 1 000 $ na godzinę. Gdy w kręgu są dwa klany, zajmowanie staje.

```
/clanadmin point create Center 6        # stań na środku; 6 to promień w blokach
/clanadmin point list
/clanadmin point delete Center
```

Uprawnienie: `ibeconomy.clan.admin`. Jeden klan trzyma 1 punkt (`points.per-clan`).

<a id="clan-fame"></a>
### Sala sław klanów

Gdy kończy się sezon mapy (wipe), trzy najbogatsze klany trafiają tu na zawsze i dostają pieniądze do nowego banku: 50 000, 25 000 i 10 000 $.

```
/clan fame
/ibholo create clans-fame anarchy
/ibholo create clans-wins all
/ibholo create clan-wars anarchy
```

<p align="center"><a href="images/gallery/1.5.3-clan-holograms.png"><img src="images/gallery/1.5.3-clan-holograms.png" alt="Hologramy clan-wars, clans-wins, clans-fame" width="800"></a><br><sub>Hologramy <code>clan-wars</code>, <code>clans-wins</code>, <code>clans-fame</code></sub></p>

### Tabliczki i posągi liderów

**Tabliczka:** wpisz `[Clan]` w pierwszej linii. Pokaże tag, nazwę, poziom i lidera twojego klanu.

**Posągi:** `/ibstatue podium clans clans` stawia trzy: liderów trzech najlepszych klanów. Zamiast ostatniego `clans`: `clans:money`, `clans:kills`, `clans:wins`.

<a id="clan-config"></a>
### Co można zmienić w `clans/clans.yml`

| | | |
|---|---|---|
| `create.price` | `10000` | cena nowego klanu (0 — za darmo) |
| `rejoin-hours` | `24` | po ilu godzinach gracz, który wyszedł, może dołączyć do innego klanu |
| `novice-days` | `3` | po ilu dniach nowicjusz zostaje członkiem |
| `roles.<role>.withdraw-per-day` | `50000 / 5000 / 0 / 0` | ile rola może wypłacić z banku dziennie |
| `levels` | `6` | XP, miejsca, sloty magazynu i limit banku każdego poziomu |
| `xp.daily-limit-per-player` | `100` | ile XP dziennie najwyżej przynosi jeden gracz |
| `bank.fee.max`, `bank.percent.max` | `100000, 10` | najwyższa składka i najwyższy procent, jakie może ustawić lider |
| `friendly-fire.protect` | `true` | `true` — członkowie klanu nie ranią się nawzajem |
| `rubies.rename-price`, `icon-price`, `second-home-price` | `100, 50, 150` | ceny w rubinach: nowa nazwa, ikona, drugi dom |

`/ibe reload`

<a id="clan-help"></a>
### Jeśli coś nie działa

| | |
|---|---|
| Magazyn jest „Tylko podgląd” | Jesteś w kreatywnym, twoja rola może tylko patrzeć albo inny członek ma go teraz otwarty |
| Tag jest w TAB, ale nie na czacie | Wpisz go w każdej linii `GroupFormat`, patrz wyżej |
| Na czacie widać tekst `%ibeco_clan_tag_%` | PlaceholderAPI nie jest zainstalowane |
| Biegnący tag nie rusza się na czacie | Tak działa Minecraft: wysłana linia się nie zmienia. Tag biegnie w TAB, menu i hologramach |
| „Stań w swoim prywacie” | Stań tam, gdzie stoi twój blok prywatu. Dom klanu to tylko punkt teleportu |

### Dla adminów

`/clanadmin` działa na każdym klanie: podgląd banku, magazynu i dziennika, zmiana nazwy i lidera, zamrożenie (nic nie można wyjąć), usunięcie.

```
/clanadmin list
/clanadmin info WOLF
/clanadmin vault WOLF anarchy
/clanadmin bank WOLF add 1000 anarchy
/clanadmin rename WOLF Wolves WLF
/clanadmin leader WOLF Steve
/clanadmin xp WOLF 500
/clanadmin freeze WOLF
/clanadmin delete WOLF
/clanadmin spy
/clanadmin base WOLF
/clanadmin base WOLF remove anarchy
```

`clans/clans.yml` · `data/clans-data.yml`, `clans-vaults.yml`, `clans-log.yml`, `clans-bases.yml`, `clans-tasks.yml`, `clans-wars.yml`, `clans-points.yml`, `clans-fame.yml` — dane klanów; edytuj tylko `clans.yml`.

---

<a id="all-holograms"></a>
## 54. Wszystkie hologramy i ich komendy

Skopiuj komendę, stań tam, gdzie ma być hologram, i wyślij. Potrzebne jest `ibeconomy.holo`. W grze: `/ibholo templates`.

**Jak wybrać mapę.** Jeden przykład dla wszystkich, top zabójstw:

```
/ibholo create kills-top                # jesteś na samej mapie: pokaże tę mapę
/ibholo create kills-top anarchy        # jesteś w hubie: dopisz na końcu nazwę mapy
/ibholo create kills-top all            # od razu cały serwer, wszystkie takie hologramy są niżej
```

**[→ Hologramy całego serwera (all)](#holo-all)**

Słowa w `<...>` zastąp swoimi.

| Komenda | Co pokazuje |
|---|---|
| `/ibholo create top` | najbogatsi (klik — menu topu) |
| `/ibholo create week` | najwięcej zarobili w tym tygodniu |
| `/ibholo create day` | najwięcej zarobili dziś |
| `/ibholo create tops` | przewija top wszech czasów, tygodnia i dnia |
| `/ibholo create mine <nazwa kopalni>` | kopalnia: pozostała ruda, licznik odnowienia |
| `/ibholo create goal <id celu>` | cel serwera: pasek, zebrano i pozostało |
| `/ibholo create lottery` | pula loterii i licznik losowania (klik — kup los) |
| `/ibholo create casino` | najlepsi zwycięzcy kasyna (klik — menu kasyna) |
| `/ibholo create coinflip` | otwarte zakłady rzutu monetą i największy (klik — tablica) |
| `/ibholo create jackpot` | pula jackpota, gracze i licznik na mapie (klik — dołącz) |
| `/ibholo create crash` | bieżący mnożnik crash i ostatnie wyniki (klik — graj) |
| `/ibholo create roulette` | licznik ruletki i ostatnie kolory (klik — obstaw) |
| `/ibholo create toprewards` | nagrody topu tygodnia i miesiąca, czas do wypłaty |
| `/ibholo create halloffame` | top 3 ostatniego sezonu mapy |
| `/ibholo create clans-top` | klany według poziomu, cały serwer (klik — top klanów) |
| `/ibholo create clans-money` | najbogatsze klany mapy lub całego serwera (all) |
| `/ibholo create clans-kills` | klany według zabójstw na mapie lub serwerze (all) |
| `/ibholo create clans-wins` | klany według wygranych wojen, mapa lub serwer (all) |
| `/ibholo create clans-fame` | trzy najlepsze klany ostatniego sezonu |
| `/ibholo create clan-wars` | trwające wojny klanów z wynikiem i czasem |
| `/ibholo create arena-top` (1.6.0) | najlepsi wojownicy areny: strony za dzień, tydzień, cały czas |
| `/ibholo create arena-top-day` (1.6.0) | najlepsi za dzień; tak samo `arena-top-week`, `arena-top-all` |
| `/ibholo create duels-top` (1.6.0) | najlepsi w pojedynkach: strony; też `duels-top-day`, `duels-top-week`, `duels-top-all` |
| `/ibholo create arena-enter` (1.6.0) | wejście na arenę: ilu wojowników, klik — `/arena` |
| `/ibholo create map-events` (1.6.0) | wszystkie wydarzenia mapy i kiedy następne |
| `/ibholo create airdrop` (1.6.0) | zrzut: gdzie i kiedy |
| `/ibholo create secret-trader` (1.6.0) | tajny handlarz: tu albo za ile |
| `/ibholo create contest` (1.6.0) | zawody: czas i pierwsza trójka |
| `/ibholo create boss` (1.6.0) | boss: zdrowie i obrażenia |
| `/ibholo create courier` (1.6.0) | kurier: klik — wziąć paczkę |
| `/ibholo create halloffame-server` | galeria sław całego serwera: najwięcej miejsc 1., 2., 3. |
| `/ibholo create bounties` | najwyższe nagrody za głowę |
| `/ibholo create treasury` | pieniądze w skarbcu serwera |
| `/ibholo create economy` | ekonomia mapy: wszystkie pieniądze, najbogatszy, zarobione dziś |
| `/ibholo create exchange` | kursy wymiany |
| `/ibholo create realty` | domy na sprzedaż (klik — wybierz dom) |
| `/ibholo create event <data i czas> <tytuł>` | odliczanie do eventu |
| `/ibholo create info <tytuł>` | tablica informacyjna z własnymi liniami |
| `/ibholo create balance` | twoje pieniądze na każdej mapie i w banku — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create daily` | twoja seria nagrody dziennej (klik — odbierz) — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create welcome` | powitanie z nickiem i pieniędzmi gracza — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create shop` | sklep za donate (z mapą — sklep tej mapy) |
| `/ibholo create shop-vip` | sklep VIP z shops/shop.yml (klik — shop:vip) |
| `/ibholo create shop-legend` | sklep Legend z shops/shop.yml (klik — shop:legend) |
| `/ibholo create shop-mixed` | sklep dla wszystkich z shops/shop.yml, część towarów dla rang (klik — shop:mixed) |
| `/ibholo create shop-battle` (1.6.0) | przedmioty bojowe: ceny i receptury (klik — shop:battle) |
| `/ibholo create auction` | aukcja (z mapą — aukcja tej mapy, nawet w hubie; klik — /ah) — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create quests` | zadania mapy gracza lub podanej mapy (klik — /quests) — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create pass` | przepustka mapy gracza lub podanej mapy (klik — /pass) — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create quests-top` | najlepsi gracze mapy w zadaniach w tym miesiącu (z mapą — tej mapy; klik — jej zadania) |
| `/ibholo create auction-top` | najlepsi sprzedawcy aukcji mapy w tym miesiącu (z mapą — tej mapy; klik — jej aukcja) |
| `/ibholo create eco-event` | trwające lub następne wydarzenie ekonomiczne (klik — lista wydarzeń) |
| `/ibholo create kills-top` | top zabójstw mapy: cały czas, tydzień, dzień (na hubie podaj mapę) |
| `/ibholo create kills-top-day` (1.5.7) | top zabójstw mapy tylko za dziś, bez przełączania |
| `/ibholo create kills-top-week` (1.5.7) | top zabójstw mapy tylko za ten tydzień, bez przełączania |
| `/ibholo create kills-top-all` (1.5.7) | top zabójstw mapy tylko za cały czas, bez przełączania |
| `/ibholo create online-top` | top czasu gry mapy: cały czas, tydzień, dzień (na hubie podaj mapę) |
| `/ibholo create sawmill` (1.5.6) | tartak: każdy widzi swój poziom, ścięte drzewa i zarobek |
| `/ibholo create mine-level dig` (1.5.6) | kopalnia z poziomem gracza (`dig` — nazwa kopalni) |
| `/ibholo create rtp` (1.5.6) | tablica strefy RTP: dół, portal |
| `/ibholo create online-top-day` (1.5.6) | top czasu gry mapy tylko za dziś, bez przełączania |
| `/ibholo create online-top-week` (1.5.6) | top czasu gry mapy tylko za ten tydzień, bez przełączania |
| `/ibholo create online-top-all` (1.5.6) | top czasu gry mapy tylko za cały czas, bez przełączania |
| `/ibholo create awards` | tablica nagród: dzień, tydzień, koniec wipe'u (bez klikania) |
| `/ibholo create dmarket` | rynek donatów: ile ofert (klik — /dmarket) |
| `/ibholo create market` | ceny giełdy ze strzałkami; na hubie podaj mapę (klik — /market) — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create orders` | najcenniejsze zlecenia mapy; na hubie podaj mapę (klik — /orders) — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create contracts` | kontrakty serwera na mapie: co oddać i ile już jest (klik — /contracts) — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create achievements` | kto ma najwięcej osiągnięć na mapie (klik — /achievements) — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create liveauction` | aukcja na żywo: przedmiot, oferta i pozostały czas (klik — licytuj) — *osobisty: każdy widzi swoje liczby* |
| `/ibholo create custom` | własny hologram: /ibholo text <nazwa> title\|add, dowolne kolory i animacje |
| `/ibholo create world-survival` | tablica nad portalem Przetrwania (zielona) |
| `/ibholo create world-anarchy` | tablica nad portalem Anarchii (czerwona) |
| `/ibholo create world-hub` | tablica huba: powitanie, online na mapach (osobista) |

Szablony `shop-<nazwa>` pojawiają się same dla każdego nazwanego sklepu z `shops/shop.yml`.

<a id="holo-all"></a>
### Hologramy całego serwera (all)

Wpisz `all` zamiast nazwy mapy, a hologram połączy wszystkie mapy. Oto wszystkie hologramy, które to potrafią:

**Pieniądze**

```
/ibholo create top all                  # najbogatsi: suma pieniędzy na wszystkich mapach
/ibholo create week all                 # kto najwięcej zarobił w tym tygodniu
/ibholo create day all                  # kto najwięcej zarobił dzisiaj
/ibholo create tops all                 # przewija: cały czas, tydzień, dzień
/ibholo create top rubies               # rubiny i tak są wspólne dla całego serwera, all nie jest potrzebne
```

**Zabójstwa i czas gry**

```
/ibholo create kills-top all            # zabójstwa: cały czas, tydzień, dzień
/ibholo create online-top all           # czas gry: cały czas, tydzień, dzień
/ibholo create online-top-week anarchy  # czas gry za jeden okres: dziś, tydzień, cały czas (online-top-day, online-top-week, online-top-all)
```

**Galeria sław**

```
/ibholo create halloffame all           # kto najczęściej był 1., 2. i 3. we wszystkich sezonach
```

**Klany**

```
/ibholo create clans-top                # klany według poziomu, zawsze cały serwer, all nie jest potrzebne
/ibholo create clans-money all          # najbogatsze klany
/ibholo create clans-kills all          # klany według zabójstw
/ibholo create clans-wins all           # klany według wygranych wojen
/ibholo create clans-fame all           # najlepsze klany ostatniego zakończonego sezonu, niezależnie od mapy
/ibholo create clan-wars all            # trwające wojny na wszystkich mapach
```

Pozostałe hologramy (skarbiec, loteria, kopalnia, zadania, aukcja, giełda) dotyczą jednej mapy: podaj im nazwę mapy, nie `all`.

### Przyciski

Przycisk otwiera menu. Na końcu może być mapa, np. `/ibholo create button auction:anarchy`.

| Komenda | Co otwiera |
|---|---|
| `/ibholo create button bank` | Bank |
| `/ibholo create button top` | Top graczy |
| `/ibholo create button history` | Historia |
| `/ibholo create button shop` | Sklep dotacji |
| `/ibholo create button pay` | Wyślij pieniądze |
| `/ibholo create button daily` | Nagroda dzienna |
| `/ibholo create button lottery` | Loteria |
| `/ibholo create button goals` | Cele serwera |
| `/ibholo create button realty` | Nieruchomości |
| `/ibholo create button privat-shop` | Bloki działek |
| `/ibholo create button exchange` | Wymiana |
| `/ibholo create button toprewards` | Nagrody topu |
| `/ibholo create button bounty` | Nagrody za głowę |
| `/ibholo create button sell` | Sprzedaj wszystko |
| `/ibholo create button halloffame` | Galeria sław |
| `/ibholo create button mapmoney` | Pieniądze między mapami |
| `/ibholo create button account` | Wspólne konta |
| `/ibholo create button insurance` | Ubezpieczenie |
| `/ibholo create button referral` | Zaproś znajomego |
| `/ibholo create button auction` | Aukcja |
| `/ibholo create button mail` | Poczta |
| `/ibholo create button quests` | Zadania |
| `/ibholo create button pass` | Przepustka sezonowa |
| `/ibholo create button events` | Wydarzenia ekonomiczne |
| `/ibholo create button menu` | Menu główne |
| `/ibholo create button deposits` | Lokaty |
| `/ibholo create button boosters` | Boostery |
| `/ibholo create button jobs` | Prace |
| `/ibholo create button orders` | Zlecenia |
| `/ibholo create button market` | Giełda |
| `/ibholo create button dmarket` | Rynek donatów |
| `/ibholo create button findshop` | Szukaj sklepów |
| `/ibholo create button myshops` | Moje sklepy |
| `/ibholo create button vote` | Głosy |
| `/ibholo create button sellchest` | Skrzynia sprzedająca |
| `/ibholo create button achievements` | Osiągnięcia |
| `/ibholo create button collections` | Kolekcje |
| `/ibholo create button contracts` | Kontrakty |
| `/ibholo create button liveauction` | Aukcja na żywo |
| `/ibholo create button mystats` | Moje statystyki |
| `/ibholo create button topkills` | Top zabójstw |
| `/ibholo create button toponline` | Top czasu gry |
| `/ibholo create button clan` | Klan |
| `/ibholo create button clantop` | Top klanów |
| `/ibholo create button case:<id>` · `casino:crash` · `trader:<id>` · `open:<menu>` · `command:<...>` | skrzynka, gra kasyna, sklep NPC, własne menu, dowolna komenda |

### Przenieś, zmień, usuń

```
/ibholo list                            # nazwy wszystkich hologramów
/ibholo menu                            # ta sama lista w oknie: teleport, przeniesienie, usunięcie
/ibholo move kills-top-1                # przenieś tam, gdzie stoisz
/ibholo delete kills-top-1              # usuń
/ibholo text kills-top-1 title &6TOP    # własny tytuł
/ibholo set kills-top-1 map anarchy     # zmień mapę
/ibholo text kills-top-1 clear          # przywróć wygląd szablonu
```

---

<a id="command-examples"></a>
## 55. Wszystkie komendy z przykładami

Skopiuj komendę i zmień nick oraz liczby. Komendy admina wymagają OP lub uprawnienia z następnego rozdziału.

<a id="player-commands"></a>
### Komendy dla graczy

**Nikomu nic nie trzeba nadawać:** wszystkie te komendy działają od razu u każdego gracza. Jeśli funkcja jest wyłączona w `config.yml`, jej komendy też nie ma.

**Pieniądze**

```
/balance                      # ile masz pieniędzy
/balance Steve                # ile ma inny gracz
/pay Steve 100                # wyślij 100
/pay Steve 10 rubies          # wyślij inną walutę
/pay                          # wybierz gracza w menu
/payrequest Steve 500         # poproś gracza o pieniądze
/paytoggle                    # zablokuj lub zezwól na przelewy do ciebie
/history                      # skąd przyszły i dokąd poszły pieniądze
/mystats week                 # przychody i wydatki z tygodnia
/baltop anarchy               # najbogatsi na mapie
/withdraw 1000                # zamień pieniądze na banknot
/coins withdraw 100           # zamień pieniądze na monety
/exchange rubies dollars 10   # wymień walutę
/mapmoney anarchy 500         # przenieś pieniądze na inną mapę
/moveitems                    # przenoszenie rzeczy między anarchiami
/arena                        # okno aren; /arena pvp-1 — od razu na tę
/arena leave                  # wyjść z areny
/arena top week               # top wojowników areny
/duel Steve 5000              # pojedynki: okno albo od razu wyzwanie
/duel accept                  # przyjąć wyzwanie, odmówić
/pvp                          # to samo co /arena: okno aren; /pvp pvp-1 — od razu na tę, /pvp leave — wyjście
/pvpmode                      # czy jesteś w walce, ochrona nowicjusza
/mapevents                    # wydarzenia mapy: co trwa i kiedy następne
/mapevents start boss all     # uruchomić lub zatrzymać wydarzenie
/contest                      # trwające zawody i twój wynik
/courier                      # wziąć paczkę
```

**Bank i kredyty**

```
/bank                         # otwórz bank
/bank deposit 5000            # wpłać pieniądze, rosną odsetki
/bank withdraw all            # wypłać wszystko
/bank upgrade                 # następny poziom banku
/loan take 1000               # weź kredyt
/loan repay all               # spłać kredyt
/termdeposit open week 5000   # lokata na 7 dni na wyższy procent
/insurance buy 7              # ubezpiecz pieniądze na 7 dni
/lend Steve 1000 10 7         # pożycz komuś 1000 na 10 % na 7 dni
/account create home          # wspólne konto o nazwie home
/account deposit home 500     # wpłać na nie 500
```

**Handel i sklepy**

```
/trade Steve                   # bezpieczna wymiana rzeczy i pieniędzy
/sell hand                     # sprzedaj to, co trzymasz
/sell all                      # sprzedaj wszystko, co się da
/worth diamond                 # ile kosztuje przedmiot
/ah                            # otwórz aukcję
/ah sell 500                   # wystaw przedmiot z ręki za 500
/ah bid 100                    # licytacja od 100
/ah search diamond             # szukaj ofert
/ibmail                          # odbierz rzeczy i zakupy
/ibmail send Steve Hi!           # wyślij przedmiot z ręki
/orders create diamond 64 60   # kupię 64 diamenty po 60 za sztukę
/market buy diamond 10         # kup na giełdzie
/dmarket sell 50               # wystaw przedmiot z ręki za 50 rubinów
/findshop diamond              # gdzie gracze sprzedają diamenty
/myshops                       # twoje sklepy i ich zapasy
/donateshop                    # sklep donacyjny
/sellchest buy                 # skrzynia, która sprzedaje zawartość
/sellwand buy                  # różdżka, która sprzedaje zawartość skrzyni
```

**Nagrody i zadania**

```
/daily                    # nagroda dzienna
/quests                   # zadania dzienne i tygodniowe
/pass                     # przepustka sezonowa
/achievements             # osiągnięcia i tytuły
/collections              # oddawaj zestawy rzeczy
/contracts                # zadania dla całego serwera
/jobs join miner          # zostań górnikiem
/booster                  # wzmocnienia zarobków
/ibkit starter            # weź zestaw
/ibcase keys              # twoje klucze do skrzyń
/vote                     # zagłosuj na serwer
/referral Steve           # powiedz, kto cię zaprosił
/promo CODE               # wpisz kod promocyjny
/goal give fountain 100   # dołóż się do celu serwera
/events                   # jakie trwają wydarzenia
/toprewards               # nagrody dla najlepiej zarabiających
```

**Gry**

```
/casino                  # wszystkie gry w jednym menu
/coinflip 100 heads      # zakład 100 na orła
/coinflip Steve 100      # wyzwij gracza
/jackpot 500             # dołącz do wspólnej puli
/rps Steve 100           # papier, kamień, nożyce
/crash 100 2             # postaw 100, wypłać przy x2
/roulette red 100        # 100 na czerwone
/mines 100 5             # pole z 5 minami
/tower 100 easy          # wspinaj się na wieżę
/blackjack 100           # karty przeciw krupierowi
/lottery buy 5           # 5 losów loterii
/bid 1000                # oferta w aukcji na żywo
/bounty set Steve 1000   # nagroda za głowę gracza
```

**Własny teren**

```
/privat               # twój teren w menu
/privat add Steve     # wpuść przyjaciela
/privat shield 2      # tarcza przed wybuchami na 2 godziny
/privat clan chests   # otwórz skrzynie dla klanu
/phome 1              # teleport do terenu numer 1
/realty               # domy na sprzedaż i wynajem
```

**Topki i menu**

```
/ibmenu                  # wszystkie funkcje w jednym menu
/topkills week           # kto zabił najwięcej w tygodniu
/toponline day anarchy   # kto dziś najdłużej grał na Anarchy
/halloffame all          # najlepsi ze wszystkich sezonów
/cmdprices               # które komendy są płatne
/subscriptions           # twoje stałe opłaty
```

**Klan**

```
/clan create Wolves WOLF    # załóż klan: nazwa i tag
/clan invite Steve          # zaproś gracza
/clan join Wolves           # dołącz do klanu
/clan role Steve officer    # zmień rolę
/clan bank deposit 1000     # wpłać pieniądze do skarbca klanu
/clan chest                 # wspólny magazyn
/clan sethome               # ustaw dom klanu tutaj
/clan home                  # idź do domu klanu
/clan tag                   # wygląd tagu
/clan base                  # baza klanu
/clan tasks                 # zadania tygodnia
/clan boost                 # więcej pieniędzy dla wszystkich na godzinę
/clan salary officer 5000   # tygodniowa pensja oficerów
/clan bonus 500             # 500 dla każdego członka od razu
/clan ally FOX              # zaproponuj sojusz
/clan war FOX 20000         # wojna ze stawką
/clan top wins all          # klany według wygranych wojen
/clan fame                  # galeria sław klanów
/cc Hi!                     # wiadomość do klanu
/ac Hi!                     # wiadomość do klanu i sojuszników
/clan leave                 # opuść klan
/clan info WOLF             # o dowolnym klanie
/clan shop                  # sklep klanu
/clan help                  # wszystkie komendy klanu
/clanbank info              # pieniądze w banku klanu
/helpers miner              # od razu pomocnik górnik
/buyer farm                 # od razu dział farma u skupu
/sellchest info             # co robi skrzynia sprzedaży i ile kosztuje
/sellwand info              # co robi różdżka sprzedaży i ile kosztuje
```

<a id="admin-commands"></a>
### Komendy dla adminów

**Pierwsza konfiguracja**

```
/ibe setup               # konfiguracja myszką, siedem pytań
/ibe editor              # ceny, sklepy i przełączniki w menu
/ibe language en         # język pluginu; auto: każdy gracz ma swój
/ibe reload              # zastosuj zmiany w plikach
/ibe doctor              # znajdź błędy w ustawieniach
/ibe info                # wersja, baza danych, stan
/ibe backup              # zrób kopię sald
/ibe backups             # lista kopii
/ibe update              # sprawdź nową wersję
/ibe network             # które serwery sieci działają
/ibe import essentials   # przenieś salda z innego pluginu
/ibe confirm             # potwierdź wipe, import lub przywrócenie
```

**Pieniądze graczy**

```
/ibe players                             # gracze i salda myszką
/eco give Steve 1000                    # daj pieniądze
/eco give Steve 50 rubies               # daj inną walutę
/eco give Steve 1000 dollars anarchy    # daj pieniądze na wybranej mapie
/eco take Steve 500                     # zabierz pieniądze
/eco set Steve 0                        # ustaw dokładne saldo
/eco reset Steve                        # wróć do salda startowego
/eco history Steve                      # wszystkie operacje gracza
/eco undo 125                           # cofnij operację numer 125
/eco stats 7                            # gospodarka z 7 dni
/ibe freeze Steve                       # zamroź pieniądze podejrzanego
/ibe unfreeze Steve                     # odmroź je
/ibe hide Steve                         # ukryj gracza w topkach
/ibe startbalance dollars anarchy 500   # pieniądze startowe nowych graczy na mapie
/ibe reset dollars anarchy 0            # wyzeruj pieniądze mapy
/treasury                               # skarbiec serwera
/treasury give Steve 1000               # wypłać ze skarbca
/dupecheck Steve                        # policz cenne rzeczy gracza
ibtopup Steve 100 order-1               # doładowanie ze strony lub konsoli
```

**Postaw w świecie**

```
/ibholo create top                 # hologram z najbogatszymi
/ibholo templates                  # wszystkie rodzaje hologramów
/ibholo delete top-1               # usuń hologram
/ibtrader presets                  # gotowi handlarze
/ibtrader create ore ore-buyer     # handlarz skupujący rudę
/ibtrader holo all height 0.5      # podnieś napisy wszystkich handlarzy
/ibcase create box1 common         # skrzynia na bloku, na który patrzysz
/ibcase givekey Steve common 3     # daj 3 klucze
/ibstatue podium                   # posągi trzech najbogatszych
/slots create slot1                # automat na bloku, na który patrzysz
/ibmine wand                       # Złoty toporek pluginu
/ibmine create iron                # kopalnia w zaznaczonym miejscu
/ibmine interval iron 30           # odnawiaj ją co 30 minut
/realty add house1 sale 50000      # wystaw region na sprzedaż
/clanadmin point create Center 6   # punkt przejęcia, promień 6
```

**Wydarzenia i prezenty**

```
/ibe open Steve bank           # otwórz graczowi menu
/ibkits give Steve starter     # daj zestaw
/booster give Steve x2 60      # wzmocnienie x2 na 60 minut
/goal create fountain 100000   # rozpocznij zbiórkę
/contracts start random        # uruchom losowy kontrakt
/bid start random              # uruchom aukcję na żywo
/lottery draw                  # losuj loterię teraz
/toprewards payout week        # wypłać nagrody tygodnia teraz
/pass addxp Steve 100          # doświadczenie przepustki sezonowej
/achievements reset Steve      # zacznij osiągnięcia gracza od nowa
/sellchest give Steve          # daj skrzynię skupującą
/sellwand give Steve 0         # różdżka bez limitu
/vote test Steve               # przetestuj nagrodę za głos
/autobalance                   # raport autobalansu
```

**Porządek na serwerze**

```
/privat list Steve            # tereny gracza
/privat delete                # usuń teren, na którym stoisz
/privat cleanup 180           # tereny nieobecnych od 180 dni
/realty free house1           # wyeksmituj właściciela
/ah admin list Steve          # oferty gracza
/ah admin remove 15           # usuń ofertę numer 15
/loan forgive Steve           # umorz kredyt
/clanadmin info WOLF          # wszystko o klanie
/clanadmin freeze WOLF        # zamroź skarbiec klanu
/clanadmin base WOLF remove   # usuń bazę klanu
/clanadmin spy                # czytaj czaty klanów
/ibmenus list                 # twoje własne menu
/rubies help                  # komendy tej waluty
/rubies history Steve         # operacje gracza w tej walucie
/rubies reset Steve           # znowu saldo początkowe
```

<a id="every-command"></a>
### Wszystkie komendy: inne nazwy i co można dopisać

Wszystkie komendy pluginu. Inne nazwy działają tak samo. `rubies` to komenda dowolnej twojej waluty. Nazwy zmienia się w ustawieniach, zobacz [własne nazwy komend](CONFIG.pl.md#command-names). `give`, `reset`, `start` i podobne są dla adminów, gracze nie widzą ich w podpowiedziach.

| Komenda | Inne nazwy | Podkomendy | Uprawnienie |
|---|---|---|---|
| `/ac` | `/allychat` | — | `ibeconomy.clan` |
| `/account` | `/sharedaccount` | `create` `deposit` `withdraw` `add` `remove` `delete` `list` | `ibeconomy.account` |
| `/achievements` | `/ach` | `reset` | `ibeconomy.achievements` |
| `/ah` | `/auction` | `sell` `sellinv` `bid` `player` `search` `my` `sales` `mail` `prices` `admin` | `ibeconomy.auction` |
| `/anarchymenu` | `/amenu` | — | — |
| `/anarchyservers` | `/anarchies` | — | — |
| `/announce` | `/obyava` | — | `ibeconomy.announce` |
| `/arena` | — | `leave` `top` | `ibeconomy.arena` |
| `/balance` | `/bal` `/money` | — | `ibeconomy.balance` |
| `/baltop` | `/balancetop` `/moneytop` | — | `ibeconomy.baltop` |
| `/bank` | — | `deposit` `withdraw` `upgrade` `info` | `ibeconomy.bank` |
| `/battleitems` | `/bitems` | `give` | `ibeconomy.battleitems` |
| `/bid` | `/liveauction` | `start` `stop` | `ibeconomy.auction.live` |
| `/blackjack` | `/bj` | — | — |
| `/booster` | `/boosters` `/boost` | `buy` `give` `clear` | `ibeconomy.booster` |
| `/bounty` | `/hunt` | `list` `set` | `ibeconomy.bounty` |
| `/buyer` | `/skup` | `put` `auto` `ores` `wood` `farm` `mobs` `fish` `blocks` `other` | `ibeconomy.buyer` |
| `/casino` | — | `coinflip` `jackpot` `rps` `crash` `roulette` `mines` `tower` `slots` `blackjack` `stats` | `ibeconomy.casino` |
| `/cc` | `/clanchat` | — | `ibeconomy.clan` |
| `/clan` | `/clans` | `create` `info` `list` `top` `join` `leave` `invite` `accept` `deny` `kick` `role` `transfer` `bank` `chest` `home` `sethome` `delhome` `chat` `tag` `shop` `levels` `settings` `rename` `desc` `rules` `mute` `unmute` `kit` `log` `disband` `help` `base` `tasks` `boost` `salary` `bonus` `ally` `unally` `war` `fame` | `ibeconomy.clan` |
| `/clanadmin` | — | `list` `info` `rename` `leader` `kick` `xp` `bank` `vault` `log` `freeze` `delete` `spy` `base` `point` | `ibeconomy.clan.admin` |
| `/clanbank` | `/cbank` | `info` `deposit` `withdraw` | `ibeconomy.clanbank` |
| `/cmdprices` | — | — | `ibeconomy.commandcost.list` |
| `/coinflip` | `/cf` | `accept` `deny` `cancel` `toggle` `stats` | — |
| `/coins` | `/coin` | `withdraw` `deposit` | `ibeconomy.coins` |
| `/collections` | `/collection` | — | `ibeconomy.collections` |
| `/contest` | — | — | `ibeconomy.contest` |
| `/contracts` | `/contract` | `start` `stop` | `ibeconomy.contracts` |
| `/courier` | — | — | `ibeconomy.courier` |
| `/crash` | — | `cashout` | — |
| `/daily` | `/reward` | — | `ibeconomy.daily` |
| `/dmarket` | `/rubymarket` | `sell` `sellinv` `player` `search` `my` `sales` `mail` `admin` | `ibeconomy.dmarket` |
| `/donateshop` | `/dshop` | `battle` `vip` `legend` `mixed` | `ibeconomy.shop` |
| `/drinks` | `/bar` | — | `ibeconomy.drinks` |
| `/duel` | `/duels` | `accept` `deny` `test` | `ibeconomy.duel` |
| `/dupecheck` | — | — | `ibeconomy.dupewatch` |
| `/eco` | `/economy` | `give` `take` `set` `reset` `history` `undo` `stats` | `ibeconomy.eco` |
| `/events` | `/ecoevents` | — | `ibeconomy.events` |
| `/exchange` | `/convert` | — | `ibeconomy.exchange` |
| `/findshop` | `/shops` | — | `ibeconomy.findshop` |
| `/goal` | `/goals` `/crowdfund` | `give` `create` `delete` `reset` `addcmd` `clearcmd` | `ibeconomy.goal` |
| `/halloffame` | `/hof` `/seasons` | — | `ibeconomy.halloffame` |
| `/helpers` | `/helper` | `miner` `forester` `farmer` `fisher` `hunter` | `ibeconomy.helpers` |
| `/history` | `/transactions` | — | `ibeconomy.history` |
| `/hubmenu` | — | — | — |
| `/ibcase` | `/cases` `/crates` | `keys` `history` `open` `create` `delete` `list` `templates` `template` `holo` `givekey` `takekey` `givetotem` `additem` `addprize` | — |
| `/ibeconomy` | `/ibe` `/ibeco` | `help` `reload` `info` `network` `currencies` `groups` `reset` `confirm` `cancel` `startbalance` `import` `history` `hide` `unhide` `menu` `backup` `backups` `restore` `freeze` `unfreeze` `frozen` `open` `holo` `update` `welcome` `editor` `search` `setup` `language` `doctor` `report` | `ibeconomy.admin` |
| `/ibholo` | `/ibhologram` | `create` `templates` `set` `text` `move` `delete` `list` `menu` `refresh` | `ibeconomy.holo` |
| `/ibkit` | — | — | `ibeconomy.kit` |
| `/ibkits` | `/joinkits` | `give` `reset` `list` `import` `reload` | `ibeconomy.kits.admin` |
| `/ibmenu` | `/ibm` | `admin` | `ibeconomy.menu` |
| `/ibmenus` | `/cmenu` | `open` `list` `reload` | — |
| `/ibmine` | `/mine` | `wand` `pos1` `pos2` `create` `copy` `set` `unset` `interval` `percent` `reset` `info` `list` `trees` `delete` | `ibeconomy.mine.admin` |
| `/ibstatue` | `/ibstatues` `/topstatue` | `podium` `set` `move` `remove` `list` `update` `holo` | `ibeconomy.statues.admin` |
| `/ibtool` | — | `give` | `ibeconomy.bigtools.admin` |
| `/ibtopup` | `/ibdonate` | — | — |
| `/ibtrader` | `/ibnpc` `/traders` | `create` `presets` `list` `info` `set` `additem` `addcommand` `removeitem` `items` `addtrade` `removetrade` `holo` `move` `open` `delete` | `ibeconomy.trader.admin` |
| `/insurance` | `/insure` | `buy` | `ibeconomy.insurance` |
| `/jackpot` | `/jp` | — | — |
| `/jobs` | `/job` | `join` `quit` | `ibeconomy.jobs` |
| `/lend` | `/p2ploan` | `accept` `deny` `repay` `list` | `ibeconomy.lend` |
| `/loan` | `/credit` | `info` `take` `repay` `forgive` | `ibeconomy.loan` |
| `/lottery` | `/lotto` | `info` `buy` `draw` | `ibeconomy.lottery` |
| `/mail` | `/parcels` `/ibmail` | `send` | `ibeconomy.auction` |
| `/mapevents` | — | `start` `stop` `tp` | `ibeconomy.mapevents` |
| `/mapmoney` | `/movemoney` | — | `ibeconomy.mapmoney` |
| `/market` | — | — | `ibeconomy.market` |
| `/mines` | — | — | — |
| `/moveitems` | `/itemmove` | — | `ibeconomy.moveitems` |
| `/myshops` | — | — | `ibeconomy.findshop` |
| `/mystats` | `/moneystats` | `day` `week` `month` | `ibeconomy.mystats` |
| `/orders` | `/order` | `create` `my` `search` `mail` | `ibeconomy.orders` |
| `/pass` | `/battlepass` | `addxp` | `ibeconomy.pass` |
| `/path` | `/newbie` | `start` `stop` | `ibeconomy.path` |
| `/pay` | — | — | `ibeconomy.pay` |
| `/payrequest` | `/requestmoney` | — | `ibeconomy.payrequest` |
| `/paytoggle` | `/togglepay` | — | `ibeconomy.paytoggle` |
| `/phome` | `/privathome` | — | `ibeconomy.privat.home` |
| `/privat` | `/privates` | `info` `list` `add` `remove` `view` `toggle` `shop` `home` `sethome` `repair` `upgrade` `shield` `hide` `holo` `effects` `menu` `clan` `give` `delete` `cleanup` | `ibeconomy.privat` |
| `/promo` | `/promocode` | — | `ibeconomy.promo` |
| `/pvp` | — | `leave` `top` | `ibeconomy.arena` |
| `/pvpmode` | — | `on` `off` | `ibeconomy.pvp` |
| `/quests` | `/tasks` | — | `ibeconomy.quests` |
| `/ranks` | `/privileges` | `my` `prefix` `removeprefix` `removejoin` | `ibeconomy.ranks` |
| `/realty` | `/estate` `/houses` | `list` `buy` `rent` `extend` `my` `info` `sell` `tp` `add` `remove` `free` `cleanup` | `ibeconomy.realty` |
| `/referral` | `/ref` `/invitedby` | — | `ibeconomy.referral` |
| `/roulette` | — | `red` `black` `green` | — |
| `/rps` | — | `accept` `deny` | — |
| `/rubies` | `/ruby` | `pay` `top` `help` `give` `take` `set` `reset` `history` | — |
| `/sell` | — | `hand` | `ibeconomy.sell` |
| `/sellchest` | — | `info` `buy` `give` | `ibeconomy.sellchest` |
| `/sellwand` | — | `info` `buy` `give` | `ibeconomy.sellchest` |
| `/shop` | `/store` | — | `ibeconomy.shop.use` |
| `/slots` | — | `create` `delete` `list` | — |
| `/smith` | — | — | `ibeconomy.smith` |
| `/stickers` | `/sticker` | `off` `give` | `ibeconomy.stickers` |
| `/storage` | `/sklad` | — | `ibeconomy.storage` |
| `/survivalmenu` | `/smenu` | — | — |
| `/survivalservers` | `/survivals` | — | — |
| `/termdeposit` | `/term` | `list` `open` `close` | `ibeconomy.termdeposit` |
| `/topkills` | `/killtop` | `day` `week` `wipe` | `ibeconomy.playertops` |
| `/toponline` | `/playtop` | `day` `week` `wipe` | `ibeconomy.playertops` |
| `/toprewards` | `/topprizes` | `info` `payout` | `ibeconomy.toprewards` |
| `/tops` | `/stats` | — | `ibeconomy.tops` |
| `/tower` | — | — | — |
| `/trade` | `/ibtrade` | `accept` `deny` | `ibeconomy.trade` |
| `/trap` | `/trapka` | `give` | `ibeconomy.trap` |
| `/treasury` | — | `info` `give` `take` `add` | `ibeconomy.treasury` |
| `/vote` | — | `top` `test` | `ibeconomy.vote` |
| `/withdraw` | `/banknote` | — | `ibeconomy.banknote` |
| `/worth` | — | — | `ibeconomy.worth` |

---

<a id="all-permissions"></a>
## 56. Wszystkie uprawnienia: kto co ma

Zwykli gracze mają już wszystko, co potrzebne. Uprawnienia nadaje się, by dać więcej lub zabrać komendę. Z LuckPerms:

```
/lp group vip permission set ibeconomy.daily.vip true             # nadaj uprawnienie randze
/lp group default permission set ibeconomy.casino false           # zabierz komendę wszystkim
/lp user Steve permission set ibeconomy.holo true                 # nadaj uprawnienie jednemu graczowi
```

**Mają je wszyscy od razu, nic nie trzeba nadawać**

| Uprawnienie | Komenda |
|---|---|
| `ibeconomy.balance` | `/balance` |
| `ibeconomy.balance.others` | `/balance <player>` |
| `ibeconomy.pay` | `/pay` |
| `ibeconomy.baltop` | `/baltop` |
| `ibeconomy.paytoggle` | `/paytoggle` |
| `ibeconomy.banknote` | `/withdraw` |
| `ibeconomy.bank` | `/bank` |
| `ibeconomy.exchange` | `/exchange` |
| `ibeconomy.payrequest` | `/payrequest` |
| `ibeconomy.history` | `/history` |
| `ibeconomy.account` | `/account` |
| `ibeconomy.banknote.personal` | `/withdraw <amount> [currency] <player>` |
| `ibeconomy.loan` | `/loan` |
| `ibeconomy.termdeposit` | `/termdeposit` |
| `ibeconomy.menu` | `/ibmenu` |
| `ibeconomy.daily` | `/daily` |
| `ibeconomy.lottery` | `/lottery` |
| `ibeconomy.bounty` | `/bounty` |
| `ibeconomy.casino` | `/casino` |
| `ibeconomy.casino.coinflip` | `/coinflip` |
| `ibeconomy.casino.jackpot` | `/jackpot` |
| `ibeconomy.casino.rps` | `/rps` |
| `ibeconomy.casino.crash` | `/crash` |
| `ibeconomy.casino.roulette` | `/roulette` |
| `ibeconomy.casino.mines` | `/mines` |
| `ibeconomy.casino.tower` | `/tower` |
| `ibeconomy.casino.blackjack` | `/blackjack` |
| `ibeconomy.casino.slots` | `/slots` |
| `ibeconomy.coinflip` | `/coinflip` |
| `ibeconomy.sell` | `/sell` |
| `ibeconomy.worth` | `/worth` |
| `ibeconomy.shop` | `/donateshop` |
| `ibeconomy.subscriptions` | `/subscriptions` |
| `ibeconomy.coins` | `/coins` |
| `ibeconomy.clanbank` | `/clanbank` |
| `ibeconomy.trade` | `/trade` |
| `ibeconomy.trader.use` | Handel z handlarzami NPC |
| `ibeconomy.case.use` | Otwierać skrzynie |
| `ibeconomy.sign.use` | Korzystanie z tabliczek sklepu |
| `ibeconomy.sign.create.trade` | Tworzenie własnej tabliczki `[Trade]` |
| `ibeconomy.halloffame` | `/halloffame` |
| `ibeconomy.mapmoney` | `/mapmoney` |
| `ibeconomy.realty` | `/realty` |
| `ibeconomy.realty.tp` | `/realty tp <region>` |
| `ibeconomy.earn` | `earnings` |
| `ibeconomy.goal` | `/goal` |
| `ibeconomy.referral` | `/referral` |
| `ibeconomy.insurance` | `/insurance` |
| `ibeconomy.lend` | `/lend` |
| `ibeconomy.promo` | `/promo` |
| `ibeconomy.toprewards` | `/toprewards` |
| `ibeconomy.privat` | `/privat` |
| `ibeconomy.privat.home` | `/phome` |
| `ibeconomy.auction` | `/ah` · `/ibmail` |
| `ibeconomy.clan` | `/clan` · `/cc` · `/ac` |
| `ibeconomy.dmarket` | `/dmarket` |
| `ibeconomy.playertops` | `/topkills` · `/toponline` |
| `ibeconomy.orders` | `/orders` |
| `ibeconomy.market` | `/market` |
| `ibeconomy.findshop` | `/findshop` · `/myshops` |
| `ibeconomy.sellchest` | `/sellchest` · `/sellwand` |
| `ibeconomy.commandcost.list` | `/cmdprices` |
| `ibeconomy.vote` | `/vote` |
| `ibeconomy.achievements` | `/achievements` |
| `ibeconomy.collections` | `/collections` |
| `ibeconomy.contracts` | `/contracts` |
| `ibeconomy.auction.live` | `/bid` |
| `ibeconomy.mystats` | `/mystats` |
| `ibeconomy.quests` | `/quests` |
| `ibeconomy.path` | `/path` |
| `ibeconomy.moveitems` | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | bez dziennego limitu, nie ma nikt |
| `ibeconomy.arena` | areny: wejście, wyjście, top |
| `ibeconomy.arena.bypass` | wejść na zamkniętą arenę bez wejścia |
| `ibeconomy.duel` | pojedynki o stawkę |
| `ibeconomy.pvp` | `/pvpmode`: walka i ochrona nowicjusza |
| `ibeconomy.pvp.toggle` | `/pvpmode on` i `/pvpmode off`, potrzebne też `toggle.enabled` |
| `ibeconomy.combat.bypass` | komendy działają też w walce |
| `ibeconomy.mapevents` | okno wydarzeń |
| `ibeconomy.mapevents.admin` | `/mapevents start`, `stop` i `tp`, przycisk teleportu na czacie |
| `ibeconomy.contest` | okno zawodów |
| `ibeconomy.courier` | brać paczki |
| `ibeconomy.battleitems` | wytwarzać, oglądać i używać przedmiotów bojowych |
| `ibeconomy.battleitems.admin` | dawać przedmioty bojowe |
| `ibeconomy.trap` | wytwarzać, oglądać i stawiać pułapkę |
| `ibeconomy.trap.admin` | dawać pułapkę |
| `ibeconomy.pass` | `/pass` |
| `ibeconomy.jobs` | `/jobs` |
| `ibeconomy.kit` | `/ibkit` |
| `ibeconomy.booster` | `/booster` |
| `ibeconomy.events` | `/events` |

**Ma je OP. Dla moderatora użyj komend powyżej**

| Uprawnienie | Komenda |
|---|---|
| `ibeconomy.bypass.playtime` | Może przelewać przed `pay.min-playtime-minutes` |
| `ibeconomy.pay.all` | `/pay * <amount>` |
| `ibeconomy.eco` | `/eco give\|take\|set\|reset` |
| `ibeconomy.eco.history` | `/eco history <player>` |
| `ibeconomy.eco.audit` | `/eco audit` (1.6.2) |
| `ibeconomy.protection.alerts` | Otrzymuj ostrzeżenia ochrony |
| `ibeconomy.eco.undo` | `/eco undo <id>` |
| `ibeconomy.eco.stats` | `/eco stats [days]` |
| `ibeconomy.treasury` | `/treasury` |
| `ibeconomy.treasury.manage` | `/treasury give\|take\|add` |
| `ibeconomy.loan.admin` | `/loan info\|forgive <player>` |
| `ibeconomy.lottery.admin` | `/lottery draw` |
| `ibeconomy.open` | `/ibeconomy open <player> <menu>` |
| `ibeconomy.holo` | `/ibholo` |
| `ibeconomy.trader.admin` | `/ibtrader` |
| `ibeconomy.case.admin` | `/ibcase` |
| `ibeconomy.casino.admin` | `/slots create\|delete` |
| `ibeconomy.update.notify` | Informacja przy wejściu o nowej wersji IB Economy |
| `ibeconomy.sign.create.buy` | `[Buy]` |
| `ibeconomy.sign.create.sell` | `[Sell]` |
| `ibeconomy.sign.create.sellall` | Tworzenie tabliczek `[SellAll]` (sprzedaż wszystkiego jednym klikiem) |
| `ibeconomy.sign.admin` | Otwieranie i niszczenie cudzych skrzyń i tabliczek sklepów |
| `ibeconomy.realty.admin` | `/realty add\|remove\|free\|cleanup` |
| `ibeconomy.mine.admin` | `/ibmine` |
| `ibeconomy.goal.admin` | `/goal reset <goal>` |
| `ibeconomy.toprewards.admin` | `/toprewards payout` |
| `ibeconomy.privat.admin` | `/privat give\|delete\|list <player>\|cleanup` |
| `ibeconomy.auction.admin` | `/ah admin list\|remove\|clear` · `/bid start\|stop` |
| `ibeconomy.clan.admin` | `/clanadmin` |
| `ibeconomy.contracts.admin` | `/contracts start\|stop` |
| `ibeconomy.achievements.admin` | `/achievements reset` |
| `ibeconomy.mystats.others` | `/mystats <player>` |
| `ibeconomy.orders.admin` | Zamykanie cudzych zleceń |
| `ibeconomy.findshop.teleport` | Teleport do sklepu z `/findshop` |
| `ibeconomy.sellchest.admin` | Dawanie, otwieranie i niszczenie każdej skrzyni sprzedającej |
| `ibeconomy.vote.admin` | `/vote test` |
| `ibeconomy.autobalance` | `/autobalance` |
| `ibeconomy.dupewatch` | `/dupecheck` |
| `ibeconomy.pass.admin` | `/pass addxp` |
| `ibeconomy.menus.admin` | `/ibmenus` |
| `ibeconomy.statues.admin` | `/ibstatue` |
| `ibeconomy.kits.admin` | `/ibkits` |
| `ibeconomy.booster.admin` | `/booster give\|clear` |
| `ibeconomy.admin` | `/ibeconomy` |
| `ibeconomy.menu.admin` | `/ibmenu admin` |
| `ibeconomy.quickedit` | Shift+prawy klik na hologram, wieśniaka, posąg lub skrzynkę otwiera kartę (1.5.6) |
| `ibeconomy.sellwand.use` | `/sellwand` |

**Nie ma ich nikt. Nadaj je rangom samodzielnie**

| Uprawnienie | Co daje |
|---|---|
| `ibeconomy.protection.bypass` | Nigdy nie jest zamrażany automatycznie |
| `ibeconomy.bypass.tax` | Bez podatku od przelewu |
| `ibeconomy.bypass.cooldown` | Bez odstępu między przelewami |
| `ibeconomy.top.exempt` | Nigdy nie widać w rankingu |
| `ibeconomy.tax.exempt` | Bez podatku od bogactwa |
| `ibeconomy.deathloss.exempt` | Bez utraty pieniędzy po śmierci |
| `ibeconomy.bounty.exempt` | Nie można wyznaczyć nagrody za głowę |
| `ibeconomy.bypass.paylimit` | Bez dziennego limitu przelewów |
| `ibeconomy.daily.vip` · `ibeconomy.daily.premium` | Mnożniki codziennej nagrody (`daily.multipliers`, można dodać dowolne uprawnienie) |
| `ibeconomy.trader.remote` | 1.4.8: otwieranie handlarzy przyciskami menu bez podchodzenia do NPC (`…remote.<sklep>` — jeden sklep) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.casino.unlimited` | Bez dziennego limitu w kasynie |
| `ibeconomy.jobs.vip` | Więcej zawodów naraz |
| `ibeconomy.dupewatch.bypass` | Nie sprawdzane przez ochronę przed duplikacją |
| `ibeconomy.topup` | `ibtopup` od gracza (tylko przy `donations.console-only: false`); konsola go nie potrzebuje |
| `ibeconomy.privat.unlimited` · `ibeconomy.privat.limit.<n>` | więcej działek: `privat.limit.5` — 5 na mapę |
| Dowolne uprawnienie z `playtime-rewards.rewards.<nazwa>.permission` (przykład `ibeconomy.reward.vip`) | Ta nagroda za czas gry (przy `mode: best` wygrywa największa) |
| `ibeconomy.earn.vip` | Bonus do pieniędzy za moby i rudy (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | Nie sprawdzany przez ochronę przed multikontami |
| `ibeconomy.realty.unlimited` | Bez limitu regionów |
| `ibeconomy.referral.late` | `/referral` po `claim-within-minutes` |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | Wszystkie komendy za darmo · jedna komenda za darmo |

---

<a id="where-placeholders"></a>
## 57. Placeholdery i tagi: gdzie je wpisać

Placeholder to słowo takie jak `%ibeco_balance_short%`. Gra pokazuje zamiast niego liczbę lub tekst. Potrzebny jest PlaceholderAPI; swoje placeholdery plugin dodaje sam.

| Gdzie się pojawi | Gdzie wpisać | Potem |
|---|---|---|
| nick w TAB i nad głową | `plugins/TAB/groups.yml`: `tabprefix`, `tagprefix`, `tabsuffix`, `tagsuffix` | `/tab reload` |
| tablica po prawej | `plugins/TAB/config.yml`: `scoreboard` | `/tab reload` |
| tekst nad i pod listą graczy | `plugins/TAB/config.yml`: `header-footer` | `/tab reload` |
| czat z CMI | `plugins/CMI/Settings/Chat.yml`: `GeneralFormat`, `GroupFormat` | `/cmi reload` |
| własny hologram | `/ibholo create info1 custom`<br>`/ibholo text info1 add &7Online: &a%ibeco_online%` | — |
| własne menu | `plugins/IBEconomy/menus/*.yml`: `title`, `name`, `lore` | `/ibmenus reload` |

**Sprawdzenie w grze:** komenda pokazuje, co zobaczy gracz. Jeśli widać sam placeholder, jest w nim błąd, brakuje PlaceholderAPI albo funkcja jest wyłączona w `config.yml`.

```
/papi parse me %ibeco_balance_short%
```

Wszystkie placeholdery w pełnej postaci i z przykładami są [na liście](#all-placeholders).

<a id="name-tags"></a>
### Do nicku

| | | |
|---|---|---|
| `%ibeco_clan_tag_%` | [WOLF] | tag klanu w jego kolorach, ze spacją po nim |
| `%ibeco_clan_tag%` | [WOLF] | to samo bez spacji |
| `%ibeco_clan_tag_plain%` | WOLF | tag bez kolorów |
| `%ibeco_title%` |  | tytuł za osiągnięcie wybrany przez gracza |

Wszystkie 29 stylów tagu klanu z kodami są [tutaj](#clan-tags), krok po kroku dla TAB i czatu [tutaj](#clan-tab-chat).

**Przykład.** Ranga, klan, nick i tytuł w TAB:

```yaml
_DEFAULT_:
  tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tabsuffix: " %ibeco_title%"
```

<a id="hologram-tags"></a>
### Tagi do hologramów

Działają tylko w hologramach: w `/ibholo text` i w `holograms/holograms-templates.yml`.

| | |
|---|---|
| `{line}` | linia oddzielająca |
| `{map}` | mapa hologramu |
| `{player}` | nick gracza, dla osobistych hologramów |
| `{online}` | ilu graczy jest online |
| `{balances}` | pieniądze gracza na każdej mapie, dla osobistych hologramów |
| `{rows:top}` · `{rows:week}` · `{rows:day}` | najbogatsi; kto najwięcej zarobił w tygodniu, w dniu |
| `{clans:level:10}` · `{clans:money:10}` · `{clans:kills:10}` · `{clans:wins:10}` | dziesięć najlepszych klanów |
| `{clans:fame:3}` · `{clanwars:5}` | galeria sław klanów; trwające wojny |
| `{stats:kills-week:10}` · `{stats:online-day:10}` | topka zabójstw i czasu gry |
| `{bounties:5}` · `{orders:5}` · `{market:5}` | najwyższe nagrody za głowę, najlepsze zamówienia, ceny giełdy |
| `{treasury}` · `{total}` · `{richest}` · `{earned-today}` | skarbiec, wszystkie pieniądze, najbogatszy, zarobione dziś |
| `{prizes:week}` · `{rates}` | nagrody tygodnia; kursy wymiany |
| `{countdown}` | ile zostało do wydarzenia |
| `{bar:40}` · `{bar:3/10}` | pasek postępu |
| `{if:%ibeco_daily_ready%?Yes\|No}` | jeden tekst albo drugi |
| `{t:ht-top-title}` | tekst z pliku językowego |
| `{anim:shimmer,#FFD36E,#FFFFFF,bold:TEXT}` | błysk biegnie po tekście |
| `{anim:gradient,#34D399,#60A5FA:TEXT}` | dwa przelewające się kolory |
| `{anim:wave,#C084FC,#F0ABFC:TEXT}` | fala |
| `{anim:rainbow:TEXT}` | tęcza |
| `{anim:pulse,#8B0000,#FF3B3B:TEXT}` | pulsowanie |
| `{anim:blink,&a:TEXT}` | miganie |
| `{anim:type:TEXT}` | maszyna do pisania |
| `{anim:scroll:TEXT}` | przewijany tekst |
| `&a` · `&l` · `&#FF8800` | kolor, pogrubienie, dowolny kolor według kodu |

```
/ibholo create sign1 custom
/ibholo text sign1 title {anim:shimmer,#FFD36E,#FFFFFF,bold:SURVIVAL}
/ibholo text sign1 add {line}\n&7Online: &a%ibeco_online_survival%
```

<a id="command-words"></a>
### Komendy w nagrodach i towarach: jakich słów można użyć

Nagrody, towary, zadania, kity, głosowania i kody promocyjne mogą wykonywać **komendy konsoli**. Pisz je bez `/` (z nim też zadziała). Słowa w `%…%` plugin zamienia na prawdziwe wartości:

| Słowo | Czym się stanie | Gdzie działa |
|---|---|---|
| `%player%` | nick gracza | wszędzie |
| `%uuid%` | jego UUID | wszędzie |
| `%ibeco_balance%` i każdy inny | dowolny [placeholder pluginu](#all-placeholders) lub PlaceholderAPI (1.6.0) | wszędzie, dopóki gracz jest online |
| `%map%` | mapa nagrody | boss, konkursy, areny, osiągnięcia, kolekcje, kontrakty, aukcja na żywo, galeria sław |
| `%place%` | miejsce | nagrody za topy |
| `%level%` · `%job%` | poziom i praca | komendy za poziom pracy |
| `%streak%` | dni z rzędu | `/daily` |
| `%inviter%` | kto zaprosił gracza | zaproszenia |
| `%amount%` | ile zapłacono | płatności cykliczne |
| `%time%` | na jak długo | ranga ze skrzyni |
| `%goal%` | nazwa celu | cele serwera |

**Gotowe komendy**

```
lp user %player% parent addtemp vip 3d  # VIP na 3 dni (LuckPerms)
lp user %player% parent add vip         # VIP na zawsze (LuckPerms)
ibcase givekey %player% donate 1        # klucz do skrzyni
ibkits give %player% starter            # kit
rubies give %player% 50                 # 50 rubinów
eco give %player% 1000                  # 1000 dolarów
ibtool give %player% drill              # narzędzie 3×3
stickers give %player% heroes           # zestaw naklejek
say %player% pokonał bossa! Saldo: %ibeco_balance_formatted%  # napisać do wszystkich, z placeholderem
```

> [!WARNING]
> Nie wstawiaj do komend konsoli placeholderów z tekstem, który gracz pisze sam (własny prefiks, nick z innego pluginu): mógłby dopisać do komendy coś więcej.

---

<!-- 1.5.4 -->
<a id="v154"></a>
## 58. Nowości 1.5.4: sklepy, rangi, tartak, skup, magazyn

Każda funkcja ma tu własny plik, więc `config.yml` pozostaje krótki. W każdym pliku `enabled: false` wyłącza funkcję. Po zmianie wpisz `/ibe reload`. Pliki powstają przy pierwszym starcie 1.5.4; wcześniejsze zmiany zostają.

| Co to jest | Jak otworzyć | Plik w `plugins/IBEconomy/` |
|---|---|---|
| [Sklep według kategorii](#server-shop) | `/shop` | `shops/server-shops.yml` |
| [Narzędzia 3×3](#big-tools) | `/ibtool give` | `game/big-tools.yml` |
| [Menu mapy](#map-menus) | `/anarchymenu` · `/survivalmenu` | `menus/anarchy.yml` · `menus/survival.yml` |
| [Rangi](#ranks) | `/ranks` | `game/ranks.yml` |
| [Okno zestawów](#kits-window) | `/ibkit` | `game/kits.yml` |
| [Naklejki](#stickers) | `/stickers` | `game/stickers.yml` |
| [Kopalnia i tartak](#sawmill) | `/ibmine` | `game/zones.yml` |
| [Skup](#buyer) | `/buyer` | `shops/buyer.yml` |
| [Magazyn osobisty](#personal-storage) | `/storage` | `shops/storage.yml` |
| [Kowal](#smith) | `/smith` | `shops/smith.yml` |
| [Napoje](#drinks) | `/drinks` | `shops/drinks.yml` |
| [Płatne ogłoszenia](#announce) | `/announce` | `shops/announce.yml` |
| [Okno topek](#tops-window) | `/tops` | `game/tops.yml` |
| [Ekran wygranej](#win-screen) | — | `game/win-screen.yml` |
| [Wieśniacy z zadaniami](#quest-npcs) | `/helpers` | `game/quest-npcs.yml` |
| [Klan: zestaw, zasady, wyciszenie](#clan-extras) | `/clan kit` | `clans/clans.yml` |
| [Cały ekwipunek i historia sprzedaży](#sale-history) | `/ah sellinv` · `/ah sales` | — |
| [Edytor: handlarze, zestawy, skrzynie](#editor-154) | `/ibe editor` | `game/kits.yml`, `cases/cases-templates.yml` |
| [Strona w podpowiedziach](#server-site) | — | `config.yml` |

<a id="v154-maps"></a>
### Najpierw wpisz swoje mapy

W wielu plikach jest wiersz `maps:`. Funkcja działa tylko na wpisanych tam mapach, na innych gracz zobaczy „działa tylko na mapach …”. Wtyczka nie zna nazw twoich światów, wpisz je sam. Grupa z `world-groups` w `config.yml` to wszystkie jej światy, także Nether i End. Nazwa świata to tylko ten świat.

```yaml
maps: [anarchy]                                # grupa: świat, Nether i End
maps: [anarchy, anarchy2]                      # dwie grupy
maps: [anarchy2, anarchy2_nether, anarchy2_the_end]   # pojedyncze światy bez grupy
maps: []                                       # wszystkie mapy
```

Nazwy światów to nazwy folderów na serwerze. Admin, który otworzy takie menu na złej mapie, zobaczy też, który plik zmienić.

<a id="server-shop"></a>
### Sklep według kategorii

`/shop` otwiera sklep mapy, na której stoi gracz. Wtyczka sama układa wszystkie przedmioty Minecraft w kategorie, nie trzeba wypisywać tysięcy. Przedmioty nowszych wersji pojawiają się tylko tam, gdzie istnieją.

Prościej myszką (1.6.0): `/ibe editor` → strona 2 → «Sklepy map». Wybierz sklep mapy: kategorie stoją tam, gdzie widzą je gracze. Klik otwiera towary: kliknij towar i zmień cenę, walutę, ilość lub zaklęcia. Prawy klik na kategorii zmienia nazwę, ikonę i mnożnik. Aby dodać towar, kliknij rzecz w swoim ekwipunku. Każdą zmianę można cofnąć.

Kategorie z naklejkami, kitami, boosterami i sprzedażą to przyciski: lewy klik otwiera zawartość (zestawy, kity, ceny), prawy sam przycisk: nazwę, ikonę, wł./wył.

1. Otwórz `shops/server-shops.yml`, znajdź sklep i wpisz swoje mapy w jego `maps:`.
2. Cena zakupu liczy się sama: cena z `shops/prices.yml` × `markup`. Przy `markup: 5` kupno jest pięć razy droższe niż sprzedaż.
3. Inna cena jednego przedmiotu? Wpisz ją w `prices` kategorii, w monetach lub rubinach. `0` zdejmuje przedmiot ze sprzedaży.
4. Wpisz `/ibe reload` i `/shop`.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
shops:
  survival:
    maps: [survival]        # TWOJE mapy
    markup: 5               # kupno 5 razy droższe niż sprzedaż
    categories:
      ores:
        slot: 5
        icon: DIAMOND
        name: "&bOres"
        auto: ores          # wtyczka sama zbierze rudy i sztabki
        prices:
          DIAMOND: 400                             # własna cena
          ELYTRA: {buy: 500, currency: rubies}     # za rubiny
          TNT: 0                                   # nie na sprzedaż
```

W oknie lewy klik kupuje, prawy sprzedaje sztukę, Shift + prawy wszystko. Zaklęta broń i zbroja, książki, mikstury, spawnery i narzędzia 3×3 są w `items`: jest gotowy przykład każdego. Kupiony spawner pamięta moba i da się go zabrać kilofem z Jedwabnym dotykiem.

**Cena `0` i `remove`.** Przy cenie `0` przedmiotu nie można kupić, ale nadal można go tam sprzedać; czerwona linia mówi „Tu nie do kupienia, tylko skup od ciebie”. Aby całkiem zniknął z kategorii, wpisz w niej `remove: [ELYTRA]`. Dlatego na Survivalu elytra jest tylko w ekwipunku: zwykła za monety, zaklęte za rubiny.

`guard: 1.4` chroni przed „kupił i sprzedał drożej”: cena zakupu nigdy nie jest niższa niż to, co serwer teraz płaci, z boosterami i eventami.

<p align="center"><a href="images/gallery/1.5.4-shop.png"><img src="images/gallery/1.5.4-shop.png" alt="Sklep według kategorii: Survival, Anarchia, bloki, ceny, spawnery" width="800"></a><br><sub>Sklep według kategorii: Survival, Anarchia, bloki, ceny, spawnery</sub></p>

<p align="center"><a href="images/gallery/1.5.4-shop-sections.png"><img src="images/gallery/1.5.4-shop-sections.png" alt="Ekwipunek: zbroje, broń, narzędzia, walka, mikstury, księgi" width="800"></a><br><sub>Ekwipunek: zbroje, broń, narzędzia, walka, mikstury, księgi</sub></p>

<a id="big-tools"></a>
### Narzędzia 3×3

Kilof lub łopata, która jednym uderzeniem kopie sześcian 3×3×3, 27 bloków: 3 w górę, 3 wszerz i 3 w głąb. Do kupienia w sklepie Anarchii albo daj sam:

```
/ibtool give Steve drill
```

Działki są bezpieczne: każdy z 27 bloków jest niszczony zwyczajnie w imieniu gracza, więc WorldGuard, bloki ochrony i inne wtyczki decydują o każdym bloku. Skrzynie, spawnery, tabliczki i serca klanów nigdy się nie niszczą. W kopalni i tartaku niszczy jeden blok, z Shiftem też. Prace płacą za jeden blok, nie za wszystkie 27. Gdzie działa: `maps` i `disabled-maps` w `game/big-tools.yml`.

<p align="center"><a href="images/gallery/1.5.4-big-tools.png"><img src="images/gallery/1.5.4-big-tools.png" alt="Narzędzia 3×3" width="800"></a><br><sub>Narzędzia 3×3</sub></p>

<a id="multi-tools"></a>
#### Multinarzędzia (1.6.2)

Kilof, łopata, siekiera i motyka w jednym przedmiocie: **Shift + PPM** zmienia go w następny, zaklęcia i wytrzymałość zostają. Wydajność X, Niezniszczalność V, Szczęście III. Są dwa: zwykły i 3×3. W sklepie obrazek zmienia się co sekundę.

<p align="center"><a href="images/gallery/1.6.2-multi-tool.png"><img src="images/gallery/1.6.2-multi-tool.png" alt="Multinarzędzie 3×3: cztery narzędzia w jednym" width="640"></a><br><sub>Multinarzędzie 3×3: cztery narzędzia w jednym</sub></p>

```
/ibtool give Steve multi
/ibtool give Steve multi-3x3
```

W sklepie Anarchii: w ekwipunku wśród narzędzi oraz w narzędziach 3×3. Ceny w `shops/server-shops.yml`, zaklęcia i lista narzędzi (`modes`) w `game/big-tools.yml`. Przy aktualizacji dodadzą się same; zmienione przez ciebie wiersze sklepu zostaną.

<a id="special-goods"></a>
### Runy, totemy i specjalne towary (1.6.2)

W sklepie Anarchii ekwipunek ma po broni dwie nowe zakładki, a w zbroi są cztery niezniszczalne tarcze.

<p align="center"><a href="images/gallery/1.6.2-shop-gear.png"><img src="images/gallery/1.6.2-shop-gear.png" alt="Ekwipunek w sklepie Anarchii: tarcze, runy i totemy, towary specjalne" width="800"></a><br><sub>Ekwipunek w sklepie Anarchii: tarcze, runy i totemy, towary specjalne</sub></p>

**Runy, totemy i tarcze** działają, póki są w drugiej ręce; co daje każda z nich, jest na niej napisane w języku gry gracza. Totem nadal raz ratuje przed śmiercią i wtedy znika.

| Nazwa | Co daje | Rubiny |
|---|---|---|
| Runa siły | +30% obrażenia, −30% szybkość | 139 |
| Runa odporności | +1 odporność na odrzut, +10% szybkość, +10% obrażenia, −4 zdrowie | 179 |
| Runa szybkości | +6 zdrowie, +20% szybkość, +20% szybkość ataku, −15% obrażenia | 79 |
| Runa absorpcji | −50% zdrowie, +20% szybkość, +50% obrażenia | 479 |
| Niebiańska runa | +4 zdrowie, +120% szybkość ataku | 479 |
| Runa dopełniająca | +20 zdrowie, +20% obrażenia | 479 |
| Runa szczęścia | +1 szczęście, +2 zdrowie | 199 |
| Totem - mocne zdrowie I | +4 zdrowie | 49 |
| Totem - mocne zdrowie II | +20 zdrowie | 119 |
| Totem - siła | +4 obrażenia, −4 zdrowie | 79 |
| Totem - umocnienie | +10% szybkość, +4 pancerz, +4 twardość pancerza | 99 |
| Totem - szybkość | +6 zdrowie, +20% szybkość, +20% szybkość ataku, −15% obrażenia | 99 |
| Totem - siłacz | +30% obrażenia, −30% szybkość | 119 |
| Totem - równowaga | +4 zdrowie, +8% szybkość, +8% obrażenia | 119 |
| Niezniszczalna tarcza | — | 79 |
| Niezniszczalna tarcza - mocne zdrowie | +10 zdrowie | 179 |
| Niezniszczalna tarcza - siła | +20% obrażenia | 239 |
| Niezniszczalna tarcza - łowca | +10% szybkość, +10% szybkość ataku, −2 pancerz | 199 |

**Specjalne**: niezniszczalna netherytowa zbroja i elytry, zbroja wędrowca, boskie narzędzia niszczące 3×3×3, miecz do farmienia, odłamek wiertacza (z drugiej ręki kopie dwa razy szybciej), łuk, kusza, trójząb, włócznia (w wersjach, które ją mają) i samozapalające się TNT. Potężne TNT niszczy obsydian z szansą 10%. Działki są bezpieczne: gdzie TNT jest zabronione, nie da się go postawić ani wysadzić.

```
/ibtool give Steve god-pickaxe
```

**Własny przedmiot z właściwościami** w `shops/server-shops.yml`: gdzie działa (`offhand`, `hand`, `head`, `chest`, `legs`, `feet`), co i ile.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
my-rune: {item: AMETHYST_SHARD, item-name: "&eMy rune", attributes: ["offhand attack_damage +10%", "offhand max_health +4"], shine: true, max-stack: 1, price: 100, currency: rubies}
```

<a id="power-blocks"></a>
### Ulepszone bloki (1.6.2)

Do kupienia w sklepie Anarchii, kategoria „Ulepszone bloki”. Postaw blok i używaj jak zwykłego; zniszczony kilofem wypada z tymi samymi właściwościami. Wybuch wyrzuca go całego, z całą zawartością.

<p align="center"><a href="images/gallery/1.6.2-power-blocks.png"><img src="images/gallery/1.6.2-power-blocks.png" alt="Ulepszone bloki: kategoria w sklepie, ładowarka chunków i superpiec" width="800"></a><br><sub>Ulepszone bloki: kategoria w sklepie, ładowarka chunków i superpiec</sub></p>

| Blok | Co robi | Rubiny |
|---|---|---|
| Wydajny piec | Działa 3 razy szybciej niż zwykły piec! | 12 |
| Piec szczęścia | Przetapia 2 razy więcej, niż włożysz (32 rudy = 64 sztabki) | 29 |
| Oszczędny piec | Paliwo starcza na 3 razy dłużej niż w zwykłym piecu | 9 |
| Piec combo | Łączy możliwości 2 pieców: Wydajny + Szczęście | 39 |
| Super piec | Łączy możliwości wszystkich 3 pieców: Wydajny + Szczęście + Oszczędny | 44 |
| Wydajny statyw alchemiczny | Działa 3 razy szybciej niż zwykły statyw! | 13 |
| Oszczędny statyw alchemiczny | Zużywa 3 razy mniej paliwa niż zwykły | 11 |
| Statyw alchemiczny combo | Łączy możliwości obu statywów: Wydajny + Oszczędny | 19 |
| Niezniszczalne kowadło | To kowadło nigdy się nie zepsuje podczas używania | 9 |
| Ładowacz chunków | Trzyma chunki załadowane, nawet gdy nie ma cię w pobliżu! | 1299 |

**Ładowacz chunków** trzyma załadowane 4 chunki wokół siebie (razem 81), także po restarcie: leje, piece i redstone działają, gdy nikogo nie ma w pobliżu. Kliknij go prawym przyciskiem raz na 24 godziny; godzinę przed końcem właściciel dostanie wiadomość. Gracz może mieć 2 ładowacze, na całym serwerze działa 20: wiele ładowaczy spowalnia serwer. Rośliny rosną i moby pojawiają się tylko blisko graczy, tak działa Minecraft.

Aby dać samemu:

```
/ibtool give Steve super-furnace
/ibtool give Steve chunk-loader
```

Szybkość, szczęście, paliwo, promień i limity: `/ibe editor` → strona 2 → „Ulepszone bloki” albo `game/power-blocks.yml`. Szczęście nie mnoży mokrej gąbki (`no-luck`), inaczej można by ją kopiować bez końca.

<a id="map-menus"></a>
### Menu mapy

Dwa gotowe menu: Anarchia i Przetrwanie. Każde otwiera się tylko na swoich mapach, na innych wcale: ani komendą, ani przedmiotem w ręce, ani przyciskiem, ani hologramem.

Twoje mapy nazywają się inaczej (np. `anarchy2` i jej End)? Wpisz je w `maps:` pliku menu. Na mapie bez własnego menu przedmiot w ręce otwiera menu główne, jak dotąd.

```yaml
# plugins/IBEconomy/menus/anarchy.yml
maps: [anarchy]
hand-item: true
command: [anarchymenu, amenu]
```

**Jak gracz trafia na mapę.** Menu huba → ANARCHY → wybór serwera → „Anarchia 1” → hub Anarchii, gdzie działa już jej menu. SURVIVAL tak samo, ale od razu na mapę. „Wstecz” w wyborze wraca do menu huba. Okna wyboru to `menus/anarchy-servers.yml` i `menus/survival-servers.yml`: przycisk prowadzi do pierwszego istniejącego świata: `anarchy_hub`, `anarchy`, `anarchy1`; dla Przetrwania `survival`, `survival1`.

```yaml
# plugins/IBEconomy/menus/anarchy-servers.yml
  anarchy1:
    slot: 13
    name: "&c&l{t:srv-anarchy} 1"
    actions:
      any: ["[close]", "[action] world:anarchy_hub|anarchy|anarchy1"]
```

**Drugi serwer.** W tym samym pliku gotowy przycisk `anarchy2` jest ukryty za `#`. Usuń `#`, wpisz swój świat i pola: dwa przyciski — 12 i 14, trzy — 11, 13, 15. Dodaj też nową mapę do `maps:` w `menus/anarchy.yml`.

**Przycisk RTP** w menu Anarchii działa też z huba: `[action] rtp:anarchy_hub>anarchy` wysyła ze świata `anarchy_hub` w losowe miejsce `anarchy`, a na samej mapie to zwykłe `/rtp`. Inne nazwy tak samo: `hub>mapa`, kilka par po przecinku. Potrzebna wtyczka z `/rtp`: z BetterRTP i CMI od razu, z inną najpierw na mapę, potem `/rtp`. Jeśli BetterRTP ma własne `Overrides` dla tego świata, działają one.

**Wstecz.** „Wstecz” w każdym oknie wraca tam, skąd przyszedłeś: menu Anarchii → sklep → naklejki → sklep → menu. Przedmiot w ręce i `/ibm` otwierają menu twojej mapy. Nie chcesz — `hand-item: false`. Przyciski admina widać tylko z uprawnieniem `ibeconomy.menu.admin`.

Niektóre przyciski uruchamiają komendę innej wtyczki: `/rtp`, `/warp pvp`, `/warp mine`, `/warp forest`. Nie masz takiej? Wpisz swoją w wierszu `[player] …` albo usuń blok przycisku.

**Hub i Spawn to różne przyciski.** „Hub” zawsze prowadzi do huba serwera. „Spawn” wykonuje `/spawn` (CMI, EssentialsX): prowadzi tam, gdzie komenda z tej mapy, np. z mapy Anarchii do jej huba. Bez `/spawn` — do punktu odrodzenia świata. Inne miejsce? Wpisz je zamiast `[action] spawn`:

```yaml
# plugins/IBEconomy/menus/anarchy.yml → spawn
    actions:
      any: ["[close]", "[action] world:anarchy_hub 5"]   # 5 s
```

**Aukcja i rynek premium.** Oba przyciski są w menu Anarchii. Na Survivalu rynek premium (gracze sprzedają sobie za rubiny) jest wyłączony: tam wszystko zdobywa się samemu. Aktualizacja zrobi to też u ciebie, jeśli lista była standardowa `[hub]`; własna lista zostaje, radzimy dopisać `survival`. Gdzie jest wyłączony, nie ma go też w aukcji. Włączenie lub wyłączenie — nazwa mapy w `config.yml`:

```yaml
# plugins/IBEconomy/shops/donation-market.yml
donation-market:
  disabled-maps: [hub, survival]
```

**Zmień nazwy przycisków huba na swoje.** VIRUS, OLD, PARTY GAMES, ANARCHY i SURVIVAL w `menus/hub.yml` to nasz przykład. Zmień `name` i świat w `world:`, zbędne bloki usuń, potem `/ibmenus reload`. Np. VIRUS staje się twoją mapą Creative:

```yaml
# plugins/IBEconomy/menus/hub.yml
  virus:
    slot: 20
    material: GRASS_BLOCK
    name: "&a&lCREATIVE"
    actions:
      any: ["[close]", "[action] world:creative"]
```

**Po aktualizacji** wszystkie gotowe menu wtyczki raz staną się nowe, także edytowane. Stare pliki są w `menus/before-1.5.4/`; menu o własnych nazwach zostają.

<p align="center"><a href="images/gallery/1.5.4-map-menus.png"><img src="images/gallery/1.5.4-map-menus.png" alt="Menu huba, Anarchii i Survivalu ozdobione w edytorze. To przykład: kolory, ramki i przyciski ustawiasz, jak chcesz" width="800"></a><br><sub>Menu huba, Anarchii i Survivalu ozdobione w edytorze. To przykład: kolory, ramki i przyciski ustawiasz, jak chcesz</sub></p>

<a id="ranks"></a>
### Rangi

> [!TIP]
> **Prościej myszką (1.5.7):** `/ibe editor` → „Zadania, prace, nagrody” → Rangi. [Krok po kroku](#editor-rewards).

`/ranks` pokazuje dziesięć gotowych rang: VIP, VIP+, Premium, Deluxe, Legend, Ultra, Warden, Dragon, Thunder, ABSOLUTE. Gracz widzi, co daje każda i ile kosztuje, i kupuje w menu. Posiadane są zielone.

Ranga to grupa w LuckPerms. Kto jest w grupie, ma rangę. Najpierw więc utwórz grupy ([wszystkie komendy do wklejenia](#tab-cmi-lp)). Potem zakup w menu sam doda gracza do grupy na 30 dni. Ręcznie robi się to tak:

```
/lp creategroup vip
/lp group vip setweight 30
/lp user Steve parent addtemp vip 30d
/lp user Steve parent add vip
/lp user Steve parent remove vip
```

Więcej działek i ofert, niższy podatek aukcji, pensja za grę, kilka prac naraz i zniżka u kowala są w `game/ranks.yml`: nie trzeba uprawnień. Każda ranga zawiera poprzednią. Nasze dodatki włącza wiersz `flags`:

| `flags` | Co daje |
|---|---|
| `own-prefix` | własny prefiks przed nickiem: `/ranks prefix &6Krol`. Wulgaryzmy (rosyjskie, angielskie) nie przejdą, nawet zamaskowane |
| `trail` | ślad cząsteczek, wybór w `/ranks my` |
| `lightning` | niegroźny piorun przy wejściu |
| `join-text` | własna wiadomość przy wejściu |
| `instant-home` | `/phome` od razu; po walce dopiero po 15 sekundach |
| `free-stickers` | wszystkie naklejki za darmo |
| `kits-no-wait` | zestawy co godzinę zamiast co dwa dni |
| `auto-sell` | [autosprzedaż](#buyer) łupów |

**Która ranga ma jaki bonus.** legend — `auto-sell`, warden — `instant-home`, dragon — `trail`, thunder — `lightning`, `join-text`, `free-stickers`, absolute — `own-prefix`, `kits-no-wait`. Wyższa ranga zawiera bonusy niższych. Bez rangi w `/ranks my` przyciski są szare i pokazują wymaganą rangę. Po 30 dniach bonusy przestają działać, ale tekst, prefiks i ślad są zapamiętane. Piorun jest od razu włączony, wyłącza się go w `/ranks my`.

**Gdzie gracz ich używa:**

- `/buyer auto` — `auto-sell`. Po zakupie wyłączona: gracz otwiera i wybiera kategorie
- `/phome` — `instant-home`
- `/ranks my` — `trail`, `lightning`, `join-text`, `own-prefix`
- `/stickers` — `free-stickers`

Te komendy są też w opisie każdej rangi w `/ranks`.

**Przenieść bonus do innej rangi.** Wpisz go w linii `flags` wybranej rangi i usuń z poprzedniej. Np. ślad cząsteczek już od Premium:

```yaml
# plugins/IBEconomy/game/ranks.yml → ranks
  premium:
    flags: [trail]                         # +
    perks: ["{t:rk-p-kit-knight}", "{t:rk-p-fly}", "{t:rk-p-chatcolor}", "{t:rk-p-trail}"]   # /ranks: text
  dragon:
    flags: []                              # - trail
    perks: ["{t:rk-p-rainbow}"]
```

`/ibe reload`

Jeden dodatek można dać osobno: `/lp user Steve permission set ibeconomy.rank.trail true`. Sprzedaż tylko na stronie: `price: 0`.

> [!WARNING]
> Nigdy nie dawaj graczom `/give`, `/eco give`, trybu kreatywnego, `/more`, `/enchant`, `/fix`, WorldEdit ani uprawnienia `*`, nawet za najdroższą rangę: to drukuje pieniądze i psuje ekonomię.

<p align="center"><a href="images/gallery/1.5.4-privileges.png"><img src="images/gallery/1.5.4-privileges.png" alt="Rangi: co daje każda i ile kosztuje" width="800"></a><br><sub>Rangi: co daje każda i ile kosztuje</sub></p>

<a id="kits-window"></a>
### Okno zestawów

`/ibkit` otwiera okno ze wszystkimi zestawami: zielony — bierz, zegar — czekaj, czerwony — potrzebna ranga. „Poszukiwacz” jest dla wszystkich, raz na dwa dni; resztę daje ranga (`rank:` w `game/kits.yml`). `instant-price` sprzedaje zestaw bez czekania. `maps:` zestawu mówi, gdzie go wziąć: wpisz swoje mapy.

<p align="center"><a href="images/gallery/1.5.4-kits.png"><img src="images/gallery/1.5.4-kits.png" alt="Zestawy w oknie" width="800"></a><br><sub>Zestawy w oknie</sub></p>

<a id="stickers"></a>
### Naklejki

Naklejka to słowo po nicku: „Steve Smok”. Paczkę kupuje się raz i nosi dowolną naklejkę z niej. Kolor to rzadkość. Aby była widoczna na czacie i w TAB, [wstaw placeholder](#tab-cmi-lp). Podarować paczkę:

```
/stickers give Steve heroes
/stickers give Steve all
```

**Własne naklejki myszką (1.6.0).** `/ibe editor` → strona 2 → „Naklejki”.

1. „Nowy zestaw” → napisz nazwę. To twoja kategoria z własnym kolorem, ikoną, ceną i walutą.
2. Otwórz zestaw → „Naklejki tego zestawu” → „Dodaj naklejkę” → napisz słowo → wybierz jeden z 16 kolorów albo własny.
3. Klik w twoją naklejkę zmienia tekst i kolor, Shift+prawy klik ją usuwa. Własne naklejki można dodać też do gotowych zestawów.

Zestawów i naklejek pluginu nie można usunąć, ale zestaw można wyłączyć. Pustego zestawu gracze nie widzą. Twoje naklejki wszyscy widzą tak, jak je napisałeś, bez tłumaczenia.

<p align="center"><a href="images/gallery/1.5.4-perks-stickers.png"><img src="images/gallery/1.5.4-perks-stickers.png" alt="Moje bonusy, naklejki i ich wygląd na czacie" width="800"></a><br><sub>Moje bonusy, naklejki i ich wygląd na czacie</sub></p>

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#stickers).

<a id="sawmill"></a>
### Kopalnia i tartak

**Kopalnia z gotowej mieszanki**

1. `/ibmine wand` daje [złoty toporek pluginu](#golden-axe) (zwykły nie działa). LPM — pierwszy róg, PPM — drugi.
2. `/ibmine create mine1 rich` wypełnia miejsce. Odnawia się co 15 minut, a graczy wewnątrz przenosi na górę.
3. Co 250 bloków premia, poziom ją zwiększa. Własna mieszanka: `mine-presets` w `game/zones.yml`.

```
/ibmine wand
/ibmine create mine1 rich
```

| Mieszanka | Zawartość |
|---|---|
| `starter` | dla początkujących: kamień, węgiel, miedź, żelazo, trochę lazurytu |
| `rich` | łupek, rudy i rzadkie bloki złota, szmaragdu i diamentu |
| `nether` | netherrack, kwarc, złoto, rzadkie prastare zgliszcza |
| `gems` | ametyst, lazuryt, redstone, diamenty, szmaragdy: dobra dla rangi |

**Tartak**

1. Postaw drzewa: zwykłe, duże albo własne. Liście są tylko dla ozdoby.
2. Zaznacz miejsce tym samym złotym toporkiem, z zapasem nad najwyższymi liśćmi.
3. `/ibmine create forest1 forest`: wtyczka sama znajdzie drzewa i poda ich liczbę. Po zmianie drzew: `/ibmine trees forest1`.

```
/ibmine create forest1 forest
/ibmine trees forest1
/ibmine delete forest1
/ibtrader create buyer1 resource-buyer
```

Drzewo pada po pięciu ciosach i od razu odrasta. Widzi to tylko gracz, świat się nie zmienia, więc nic nie zginie nawet po awarii. Zamiast kłód są pieniądze, co 12. drzewo premia. Nie ma przerwy; chcesz ją — `forest.tree-rest-seconds` w `game/zones.yml` (np. 20). Nic innego w środku nie da się zniszczyć; admin zmienia miejsce w trybie kreatywnym.

**Tablica w środku**

`board.mode: own` (domyślnie) — rysuje nasza wtyczka. TAB chowa swoją, gdy gracz jest w środku, i potem przywraca. Nic nie trzeba ustawiać.

`board.mode: placeholders` — rysuje TAB. Wstaw tę tablicę NAD zwykłą, TAB pokazuje pierwszą pasującą; dla kopalni to samo z `=mine`:

```yaml
# plugins/TAB/config.yml  →  scoreboard: scoreboards:
    forest:
      display-condition: "%ibeco_zone%=forest"
      title: "&a&lSawmill"
      lines:
        - "&eLevel %ibeco_zone_level%"
        - "%ibeco_zone_bar% &7%ibeco_zone_percent%%"
        - "&fIncome: &a%ibeco_zone_income%"
        - "&fBonus: &e%ibeco_zone_bonus%"
```

<p align="center"><a href="images/gallery/1.5.4-mine-sawmill.png"><img src="images/gallery/1.5.4-mine-sawmill.png" alt="Kopalnia i tartak: tablica, uderzenia w drzewo, zapłata" width="800"></a><br><sub>Kopalnia i tartak: tablica, uderzenia w drzewo, zapłata</sub></p>

<a id="buyer"></a>
### Skup

`/buyer` otwiera skup. „Włóż rzeczy” to okno jak skrzynia: przełóż rzeczy w dowolne pola, zielony przycisk pokaże sumę i ile nie przyjmuje. Kliknij — pieniądze są. Niesprzedane wraca: po zamknięciu, śmierci, wyjściu i zatrzymaniu serwera.

Ceny i dzienny limit jak w `/sell`: `shops/prices.yml` i `sell.daily-limit` w `shops/sell.yml`. LPM na kategorii — lista cen, PPM — podniesienie cen: +3 % za poziom, do 10 poziomów, osobno na każdej mapie.

`upgrades.owner: clan` daje wspólne ulepszenie dla całego klanu. Nie podnoś mocno procentu: sklep sprzedaje pięć razy drożej, a boostery się dodają.

Autosprzedaż co 15 sekund zabiera z ekwipunku łupy wybranych kategorii. Paska szybkiego dostępu, rzeczy nazwanych i zaklętych nie rusza. Potrzebny dodatek `auto-sell`, działa tylko na mapach z `auto-sell.maps` (domyślnie Przetrwanie).

**Jak gracz włącza autosprzedaż.** `/buyer` → „Autosprzedaż” (albo od razu `/buyer auto`) → kliknąć kategorie. Każdą włącza się osobno: włączone rudy — rudy sprzedają się same, a drewno i ryby zostają w ekwipunku. Włączone świecą, drugie kliknięcie wyłącza. Każdy ma własny wybór, który jest zapamiętany.

Bloki budowlane i „inne” nie sprzedają się same, by nikt przypadkiem nie stracił materiałów. Po osiągnięciu dziennego limitu autosprzedaż czeka do następnego dnia. **Ustawienia w `shops/buyer.yml`:**

```yaml
# plugins/IBEconomy/shops/buyer.yml
auto-sell:
  enabled: true
  maps: [survival, survival1]   # [] = all
  every-seconds: 15
  hotbar: false
categories:
  blocks:
    auto-sell: false
```

**Wieśniak przy kopalni lub tartaku.** Stań w miejscu i wpisz pierwszą komendę. Kliknięcie od razu otwiera okno sprzedaży: przeciągaj rzeczy, cena przelicza się za każdym razem. Zielony przycisk sprzedaje zawartość okna, szmaragdowy „Sprzedaj wszystko z ekwipunku” — wszystko, co ma cenę, nawet gdy nic nie włożysz. Rzeczy zaklęte i nazwane zostają.

Chcesz pełnego menu z kategoriami i poziomami, jak `/buyer`? Druga komenda. Powrót do okna — trzecia.

```
/ibtrader create buyer1 resource-buyer
/ibtrader set buyer1 action buyer
/ibtrader set buyer1 action buyer:put
```

<p align="center"><a href="images/gallery/1.5.4-buyer.png"><img src="images/gallery/1.5.4-buyer.png" alt="Skupujący: kategorie, ulepszenia, okno sprzedaży" width="800"></a><br><sub>Skupujący: kategorie, ulepszenia, okno sprzedaży</sub></p>

<p align="center"><a href="images/gallery/1.5.4-villagers.png"><img src="images/gallery/1.5.4-villagers.png" alt="Gotowi wieśniacy: skupujący, barman, brygadzista i magazynier" width="800"></a><br><sub>Gotowi wieśniacy: skupujący, barman, brygadzista i magazynier</sub></p>

<a id="personal-storage"></a>
### Magazyn osobisty

`/storage` to osobista skrzynia zawsze przy graczu: 45 pól na stronie, osobna na każdej mapie. Kolejne strony kupuje się w oknie. Rzeczy są w bazie wtyczki i nie giną po śmierci. Ceny w `pages`:

```yaml
# plugins/IBEconomy/shops/storage.yml
pages:
  - {price: 0}                        # pierwsza strona za darmo
  - {price: 5000}                     # druga za monety
  - {price: 120, currency: rubies}    # trzecia za rubiny
```

Nie usuwaj wiersza kupionej strony: gracze nie zobaczą rzeczy, póki nie wróci (same rzeczy zostają). `gift-pages` daje strony rangom. `clear-on-wipe: true` czyści magazyny mapy przy jej wipe.

**Gdzie nie działa.** `disabled-maps: [hub, lobby, spawn, anarchy]`: domyślnie magazynu nie ma w hubie ani na Anarchii — tam łupem ryzykuje się w rajdach, a nie chowa w bezpiecznym miejscu. Chcesz na Anarchii — usuń `anarchy` i wpisz `/ibe reload`.

> [!TIP]
> **Zalecamy zakazać shulkerów.** Domyślnie można schować wszystko, także shulkery z zawartością. Strona ma 45 pól, ale z shulkerami mieści 45 × 27 = 1215 stacków, więc gracze prawie nie potrzebują kolejnych stron. Otwórz `plugins/IBEconomy/shops/storage.yml`, znajdź pod koniec linię `blocked: []` i **zamień** ją (nie dodawaj drugiej):
>
> ```yaml
> blocked: ["*SHULKER_BOX"]
> ```
>
> Potem `/ibe reload`. Shulkery, które już leżą w środku, nie znikną: można je wyjąć, ale nie odłożyć. `*` to dowolne litery, więc obejmuje wszystkie kolory; inne przedmioty dopisz do tej samej listy po przecinku, np. `"SPAWNER"`. Jeśli serwer ma wipe'y, ustaw w tym samym pliku `clear-on-wipe: true`, inaczej rzeczy z magazynu przejdą do nowego sezonu.

<a id="smith"></a>
### Kowal

`/smith` naprawia rzecz w ręce lub wszystko i zaklina: klik — poziom, Shift + klik — najwyższy. Cena naprawy zależy od materiału i zużycia, zaklęcia od poziomu. Ceny w `shops/smith.yml`; `0` — nie na sprzedaż. Zniżka rangi: `smith-discount` w `game/ranks.yml`.

Od 1.5.5 przycisk kowala jest w menu Anarchii i Survivalu. Można też postawić wieśniaka: `/ibtrader create smith1 enchanter-smith`. Nie myl go z szablonem `blacksmith`: to zwykły handlarz narzędziami i zbroją.

<p align="center"><img src="images/gallery/1.5.5-smith.png" alt="Kowal: naprawa przedmiotu, naprawa wszystkiego, zaklęcia" width="480"><br><sub>Kowal: naprawa przedmiotu, naprawa wszystkiego, zaklęcia</sub></p>

<a id="drinks"></a>
### Napoje

`/drinks`: gracz płaci i od razu ma efekt. Przedmiotu nie ma, więc nie ma co kopiować ani odsprzedawać. Ten sam napój dodaje czas, najwyżej trzy porcje. Własny napój: skopiuj blok w `shops/drinks.yml`, wiersz `"efekt;poziom;sekundy"`. Vape są w pliku, ale wyłączone (`vapes: enabled: false`); gdy grają dzieci, tak zostaw.

Vape (1.6.0): włącz «Vape są w sprzedaży» w `/ibe editor` → strona 2 → «Napoje» → Vape, a w `/shop` na Survivalu pojawi się kategoria «Vape» z pięcioma rodzajami: mięta (szybkość), mango (skok, widzenie w ciemności), jagoda (pośpiech), lód (odporność na ogień, oddychanie pod wodą), wiśnia (regeneracja, odporność). Prawy klik to buch, w jednym jest ich 20 (`puffs`). Efekty, nazwy i buchy zmienisz tam, ceny w `/ibe editor` → strona 2 → «Sklepy map». `in-drinks: true` pokazuje je też w `/drinks`.

> [!IMPORTANT]
> **Vape są domyślnie wyłączone.** Są tylko dla serwerów z dorosłymi graczami (18+). Jeśli grają u ciebie dzieci, nie włączaj ich.

<p align="center"><a href="images/gallery/1.6.0-vapes.png"><img src="images/gallery/1.6.0-vapes.png" alt="Vape: kategoria w sklepie Survival, przełącznik i menu /drinks. Na początku wyłączone" width="700"></a><br><sub>Vape: kategoria w sklepie Survival, przełącznik i menu /drinks. Na początku wyłączone</sub></p>

<a id="announce"></a>
### Płatne ogłoszenia

Gracz pisze tekst, widzi podgląd i klika „Wyślij”; dopiero wtedy płaci. Wulgaryzmy, linki i adresy serwerów nie przejdą. Jeden gracz co 10 minut, między ogłoszeniami minuta. Ustawienia w `shops/announce.yml`.

```
/announce Selling diamonds, /ah
```

<a id="tops-window"></a>
### Okno topek

Pieniądze, zarobki, zabójstwa, czas gry i klany w jednym oknie. Zegar zmienia okres (dziś, tydzień, od wipe, całość), mapa zmienia mapę, na dole własne miejsce i ile brakuje do następnego. Od razu: `/tops kills week`. Huby ukrywa `skip-maps`.

<a id="win-screen"></a>
### Ekran wygranej

Duży napis na środku ekranu w języku gracza: nagroda ze skrzyni, kasyno, loteria, duża sprzedaż, nagroda dnia, osiągnięcie, miejsce w topie. Każde ustawia się osobno: od jakiej sumy, tekst, kolor, dźwięk, sekundy i czy pisać też na czacie.

```yaml
# plugins/IBEconomy/game/win-screen.yml
places:
  casino:
    enabled: true
    min-amount: 1000          # dopiero od 1000
    title: "&a&lYOU WON"      # własny tekst i kolor
    subtitle: "&e+%prize%"
    chat: false               # wtedy bez wiadomości na czacie
```

<a id="quest-npcs"></a>
### Wieśniacy z zadaniami

Górnik, leśnik, farmerka, rybak i łowca codziennie proszą o rzeczy, płacą i nabierają zaufania. Pięć poziomów: rośnie zapłata, otwierają się droższe zlecenia, za każdy poziom prezent. Stań w miejscu i postaw ich:

```
/ibtrader create ivan quest-miner
/ibtrader create efim quest-forester
/ibtrader create marfa quest-farmer
/ibtrader create nazar quest-fisher
/ibtrader create zahar quest-hunter
```

Działa też bez wieśniaków: `/helpers`, `/helpers miner`, akcja `helper:miner`. Zapłata = cena `/sell` × `pay-factor` (1.6); nie więcej niż 3, bo opłaci się kupować w sklepie. Rzeczy nazwanych i zaklętych nie biorą. Własny: skopiuj blok w `npcs`, `/ibtrader create petr villager`, potem `/ibtrader set petr action helper:twoj_blok`.

Wieśniacy pracują na Survivalu i Anarchii, zaufanie jest osobne na każdej mapie. W hubie są wyłączeni (`disabled-maps: [hub, lobby, spawn]`), by zapłata nie trafiała na saldo huba. Dobre miejsca: spawn mapy albo obok kopalni, razem ze skupującym.

<p align="center"><a href="images/gallery/1.5.4-quest-drinks.png"><img src="images/gallery/1.5.4-quest-drinks.png" alt="Wieśniak z zadaniami, napoje z efektami i kowal" width="800"></a><br><sub>Wieśniak z zadaniami, napoje z efektami i kowal</sub></p>

<a id="clan-extras"></a>
### Klan: zestaw, zasady, wyciszenie

- `/clan kit` — zestaw dla każdego raz dziennie na każdej mapie; zawartość zależy od poziomu klanu (`kit` w `clans/clans.yml`). Nowy czeka 24 godziny. Co daje każdy poziom, widać w `/clan` → „Poziomy klanu”; do 2 poziomu przycisk zestawu jest szary.
- `/clan rules <text>` — zasady klanu, linie oddzielone `;`. Nowy widzi je od razu, `/clan rules` pokaże ponownie, `/clan rules -` usunie.
- `/clan mute <player> [minutes]` · `/clan unmute <player>` — gracz nie może pisać na czacie klanu. Dla tych, którzy mogą wyrzucać; jest też przycisk w oknie członka.

<a id="sale-history"></a>
### Cały ekwipunek i historia sprzedaży

- `/ah sellinv <price>` — każdy stos to osobna oferta w tej cenie. Pasek szybkiego dostępu zostaje, z `all` na końcu też idzie na sprzedaż. Działa też na rynku rubinów: `/dmarket sellinv 5`.
- `/ah sales` — ostatnie 45 transakcji: co, za ile, komu, na jakiej mapie i kiedy. Jest też przycisk w „Moich ofertach”.

<a id="editor-154"></a>
### Edytor: handlarze, zestawy, skrzynie

`/ibe editor` → **Wszyscy handlarze**: wszyscy postawieni przez ciebie handlarze z miejscem. Otwórz swojego i kliknij „Usuń handlarza” z Shiftem: zniknie z mapy z towarami. Jeszcze szybciej: spójrz na handlarza, Shift+prawy klik. Wbudowane sklepy są w „Towary handlarzy” i nie można ich usunąć.

**Zestawy** mają te same nazwy co w `/ibkit`; szara linia to nazwa w `game/kits.yml`. Wbudowany można wyłączyć, nie usunąć. „Cena: za darmo” — raz na odnowienie; „Cena bez czekania” — koszt wzięcia wcześniej.

**Kto może wziąć zestaw.** Przycisk „Ranga” to grupa LuckPerms: biorą gracze tej grupy i wyższych, osobne uprawnienie niepotrzebne. „Uprawnienie: -” jest w porządku: to dodatek dla własnych zestawów. Wszystkie zestawy — `ibeconomy.kit.all`.

**Zestaw jako nagroda ze skrzyni.** Cały zestaw, bez rangi i odnowienia. Standardowe skrzynie mają już zestawy i nowe rangi; aktualizacja wstawia je na każdym serwerze, stary plik: `backups/old-files/cases-templates.yml.before-1.5.4`; własne skrzynie się nie zmieniają. Aby dodać samemu:

```
/ibcase addprize legendary epic 10 kit hero
```

<a id="server-site"></a>
### Strona w podpowiedziach

Wpisz adres raz, a stanie się pierwszą szarą linią wszystkich opisów, linią tablicy kopalni i tartaku oraz linkiem „Doładuj”, gdy brakuje rubinów. Puste — nigdzie. W jednym swoim menu ukryjesz go przez `site: false` w pliku.

```yaml
# plugins/IBEconomy/config.yml
server-site: "shop.example.com"
site-show:
  menus: true
  zone-board: true
```

---

<a id="tab-cmi-lp"></a>
## 59. TAB, CMI i LuckPerms: co gdzie wpisać

Potrzebny jest PlaceholderAPI. Przed zmianą zrób kopię pliku.

**TAB: ranga przed nickiem, naklejka po.** `plugins/TAB/groups.yml`

```yaml
_DEFAULT_:
  tabprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  tagprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  customtabname: "%player%"
  tabsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
  tagsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
```

Co jest czym: `%ibeco_prefix%` — własny prefiks gracza (z `/ranks my`), `%ibeco_clan_tag_%` — tag klanu, `%luckperms-prefix%` — prefiks rangi z LuckPerms, `%rel_ibeco_sticker%` — naklejka w języku patrzącego. Czego gracz nie ma, tego nie widać, bez zbędnej spacji. Nie wstawiaj między nimi spacji: są już w środku. Potem `/tab reload`. Wynik: `[Max] [WOLF] [Dragon] Steve`.

**Kolejność na liście TAB** ustawia się osobno, w `plugins/TAB/config.yml`. Grupa, której tam nie ma, trafia na sam koniec. Wpisz swoje grupy od najwyższej do najniższej, potem `/tab reload`:

```yaml
  sorting-types:
    - "GROUPS:owner,admin,builder,absolute,thunder,dragon,warden,ultra,legend,deluxe,premium,vipplus,vip,default"
    - "PLACEHOLDER_A_TO_Z:%player%"
```

**Czat CMI.** `plugins/CMI/Settings/Chat.yml`

```yaml
  GeneralFormat: '%ibeco_prefix%%ibeco_clan_tag_%{prefix}{displayName}%ibeco_sticker%&7: &r{message}'
  GroupFormat:
    '1': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&f: &r{message}'
    '2': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&7: &r{message}'
    '3': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&8: &r{message}'
```

`GroupFormat` dotyczy graczy z uprawnieniem `cmi.chatgroup.1`, `.2`, `.3`. Jeśli o nim zapomnisz, nie będą mieć na czacie prefiksu i naklejki. Potem `/cmi reload`. `%rel_…%` nie działa na czacie, tylko w TAB. Jeśli czat rysuje inna wtyczka (np. LPC), wpisz te placeholdery w jej format, nie w CMI.

**Sprawdzenie:** `/papi parse me %ibeco_prefix%` pokazuje twój własny prefiks, `/papi parse me %luckperms_prefix%` — ten z LuckPerms.

**Inny sposób: nazwa rangi w języku każdego gracza.** `%rel_ibeco_rank_prefix%` w TAB i `%ibeco_rank_prefix%` na czacie pokazują własny prefiks, a gdy go brak — przetłumaczoną nazwę rangi (bez nawiasów). Wtedy nie dawaj tym dziesięciu grupom prefiksu w LuckPerms, bo ranga pokaże się dwa razy: `Smok[Dragon]`.

**LuckPerms: dziesięć rang, gotowe do wklejenia w konsoli.**

W konsoli bez ukośnika. Komendy (`/hat`, `/fly`, domy) daje CMI; w EssentialsX uprawnienia nazywają się inaczej (`essentials.hat`, `essentials.fly`), grupy te same.

```
/lp creategroup vip
/lp group vip setweight 30
/lp group vip meta setprefix 30 "&a[VIP] &f"
/lp group vip permission set cmi.command.hat true
/lp group vip permission set cmi.command.workbench true
/lp group vip permission set cmi.command.ender true
/lp group vip permission set cmi.command.sethome.2 true

/lp creategroup vipplus
/lp group vipplus setweight 35
/lp group vipplus meta setprefix 35 "&b[VIP+] &f"
/lp group vipplus parent add vip
/lp group vipplus permission set cmi.command.feed true
/lp group vipplus permission set cmi.command.dback true
/lp group vipplus permission set cmi.command.sethome.3 true

/lp creategroup premium
/lp group premium setweight 40
/lp group premium meta setprefix 40 "&9[Premium] &f"
/lp group premium parent add vipplus
/lp group premium permission set cmi.command.fly true world=survival
/lp group premium permission set cmi.colors.publicmessage.* true
/lp group premium permission set cmi.command.sethome.4 true

/lp creategroup deluxe
/lp group deluxe setweight 45
/lp group deluxe meta setprefix 45 "&d[Deluxe] &f"
/lp group deluxe parent add premium
/lp group deluxe permission set cmi.command.pweather true
/lp group deluxe permission set cmi.command.ptime true
/lp group deluxe permission set cmi.command.sethome.5 true

/lp creategroup legend
/lp group legend setweight 50
/lp group legend meta setprefix 50 "&6[Legend] &f"
/lp group legend parent add deluxe
/lp group legend permission set cmi.command.glow true
/lp group legend permission set cmi.command.sethome.6 true

/lp creategroup ultra
/lp group ultra setweight 55
/lp group ultra meta setprefix 55 "&c[Ultra] &f"
/lp group ultra parent add legend
/lp group ultra permission set cmi.command.nick true
/lp group ultra permission set cmi.fullserver.bypass true
/lp group ultra permission set cmi.command.sethome.8 true

/lp creategroup warden
/lp group warden setweight 60
/lp group warden meta setprefix 60 "&2[Griefer's Bane] &f"
/lp group warden parent add ultra
/lp group warden permission set cmi.command.sethome.10 true

/lp creategroup dragon
/lp group dragon setweight 65
/lp group dragon meta setprefix 65 "&5[Dragon] &f"
/lp group dragon parent add warden
/lp group dragon permission set cmi.colors.nickname.* true
/lp group dragon permission set cmi.command.sethome.12 true

/lp creategroup thunder
/lp group thunder setweight 70
/lp group thunder meta setprefix 70 "&e[Thunderer] &f"
/lp group thunder parent add dragon
/lp group thunder permission set cmi.command.sethome.15 true

/lp creategroup absolute
/lp group absolute setweight 75
/lp group absolute meta setprefix 75 "&#ff2d55[ABSOLUTE] &f"
/lp group absolute parent add thunder
/lp group absolute permission set cmi.command.sethome.20 true
```

**Waga (`setweight`)** mówi, która grupa jest wyżej. Gdy gracz ma kilka grup, widać prefiks tej o większej wadze. Bez wagi nowe grupy leżą w `/lp editor` na samym dole, pod `default`. Liczba po `setprefix` to priorytet prefiksu, wpisz taką samą jak waga. Ekipę trzymaj nad rangami, na przykład: builder 78, admin 80, owner 99.

| Grupa | vip | vipplus | premium | deluxe | legend | ultra | warden | dragon | thunder | absolute |
|---|---|---|---|---|---|---|---|---|---|---|
| Waga | 30 | 35 | 40 | 45 | 50 | 55 | 60 | 65 | 70 | 75 |

Grupy już istnieją? Weź tylko linie `setweight` i `setprefix`, a stary prefiks grupy najpierw usuń: dwa prefiksy sobie przeszkadzają. Jeśli na czacie zamiast koloru widać litery `&#ff2d55`, twój czat nie zna takich kolorów: wpisz `&4`.

Nie wiesz, jak nazywa się uprawnienie w twoim CMI? W grze: `/cmi checkperm hat`. Działki, oferty, pensja, prace i zniżki nie wymagają komend: wtyczka bierze je z `game/ranks.yml` według grupy.

> [!WARNING]
> `/fly` tylko na Przetrwaniu, inaczej Anarchia traci sens. W LuckPerms można dać je na jeden świat: `/lp group premium permission set cmi.command.fly true world=survival`. `survival` to nazwa folderu twojego świata, wpisz swoją.

---

<a id="v154-lists"></a>
## 60. 1.5.4: wszystkie komendy, uprawnienia, placeholdery, akcje i wieśniacy

**Komendy**

| | | |
|---|---|---|
| `/shop [category]` | sklep tej mapy | `ibeconomy.shop.use` |
| `/ranks` · `/ranks my` · `/ranks prefix <text>` | rangi; swoje dodatki; własny prefiks | `ibeconomy.ranks` |
| `/ranks removeprefix\|removejoin <player>` | usuń prefiks lub wiadomość wejścia | `ibeconomy.ranks.admin` |
| `/ibkit` | okno zestawów | `ibeconomy.kit` |
| `/stickers` · `/stickers off` | naklejki; zdejmij | `ibeconomy.stickers` |
| `/stickers give <player> <pack\|all>` | podaruj paczkę | `ibeconomy.stickers.admin` |
| `/buyer [put\|auto\|category]` | skup, okno sprzedaży, autosprzedaż | `ibeconomy.buyer` |
| `/storage [page]` | magazyn osobisty | `ibeconomy.storage` |
| `/smith` | naprawa i zaklęcia | `ibeconomy.smith` |
| `/drinks` | napoje z efektami | `ibeconomy.drinks` |
| `/announce <text>` | płatne ogłoszenie | `ibeconomy.announce` |
| `/tops [kind] [period] [map]` | okno topek | `ibeconomy.tops` |
| `/helpers [name]` | wieśniacy z zadaniami | `ibeconomy.helpers` |
| `/ah sellinv <price> [all]` · `/ah sales` | cały ekwipunek; historia sprzedaży | `ibeconomy.auction` |
| `/clan kit\|rules\|mute\|unmute` | zestaw, zasady, wyciszenie | `ibeconomy.clan` |
| `/ibtool give <player> <tool>` | daj narzędzie 3×3 | `ibeconomy.bigtools.admin` |
| `/ibmine create <name> starter\|rich\|nether\|gems\|forest` · `/ibmine trees <name>` | gotowa kopalnia lub tartak; znajdź drzewa ponownie | `ibeconomy.mine.admin` |

**Inne uprawnienia**

| | |
|---|---|
| `ibeconomy.kit.all` | wszystkie zestawy rang bez rangi |
| `ibeconomy.announce.color` | kolory w ogłoszeniach |
| `ibeconomy.announce.bypass` | ogłoszenia bez czekania |
| `ibeconomy.rank.<flag>` | jeden dodatek bez rangi, np. `ibeconomy.rank.trail` |

**Placeholdery (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_rank%` · `%ibeco_rank_own%` · `%rel_ibeco_rank%` | ranga: język serwera (czat), gracza, patrzącego (TAB) |
| `%ibeco_rank_id%` · `%ibeco_rank_stars%` | id; gwiazdki |
| `%ibeco_prefix%` · `%ibeco_rank_prefix%` · `%rel_ibeco_rank_prefix%` | własny prefiks lub pusto; prefiks, a gdy brak — ranga |
| `%ibeco_sticker%` · `%ibeco_sticker_own%` · `%ibeco_sticker_raw%` · `%rel_ibeco_sticker%` | naklejka; brak — pusto |
| `%ibeco_zone%` · `%ibeco_zone_name%` | `mine`, `forest` lub pusto; nazwa miejsca |
| `%ibeco_zone_level%` · `_bar` · `_percent` · `_xp` · `_need` | poziom, pasek, procent, XP i ile trzeba |
| `%ibeco_zone_income%` · `%ibeco_zone_today%` · `%ibeco_zone_bonus%` | dochód z tej wizyty, dzisiaj, do premii (2/12) |
| `%ibeco_zone_reset%` · `%ibeco_zone_left%` | kopalnia: kiedy odnowi się, ile % zostało |
| `%ibeco_zone_forest_level%` · `%ibeco_zone_mine_level%` | poziomy gracza, wszędzie |
| `%ibeco_zone_forest_percent%` · `_count%` · `_total%` (1.5.6) | postęp poziomu, ścięte drzewa i zarobek; dla kopalni `zone_mine_…`, wykopane bloki. Wszędzie |
| `%ibeco_buyer_today%` · `%ibeco_buyer_limit%` · `%ibeco_buyer_auto%` | sprzedano dziś, limit, czy autosprzedaż działa |
| `%ibeco_buyer_level_<category>%` | poziom kategorii: ores, wood, farm, mobs, fish, blocks, other |
| `%ibeco_storage_pages%` · `%ibeco_storage_max%` | strony gracza na tej mapie; maksimum |
| `%ibeco_npc_<name>_level%` · `_trust` · `_left` | poziom zaufania, punkty, zlecenia na dziś: miner, forester, farmer, fisher, hunter |
| `%ibeco_path%` · `%ibeco_path_step%` (1.5.7) | Ścieżka nowicjusza |
| `%ibeco_moveitems_left%` · `%ibeco_moveitems_price%` (1.5.8) | ile przeniesień zostało dziś, `∞` — bez limitu; wspólna cena |
| `%ibeco_arena%` · `%ibeco_arena_name%` (1.6.0) | id areny gracza albo puste; jej nazwa |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` (1.6.0) | wojownicy na jego arenie; na arenie z tym id, widać zewsząd |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` (1.6.0) | za tę wizytę: zabójstwa, śmierci, seria, zarobek |
| `%ibeco_arena_combat%` (1.6.0) | wiersz „w walce” albo „można wyjść” |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` (1.6.0) | miejsce w topie tygodnia, zabójstwa razem, lider i jego zabójstwa |
| `%ibeco_arenakills_week%` (1.6.0) | własne zabójstwa na arenach: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` (1.6.0) | miejsce w topie areny |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` (1.6.0) | zabójstwa w pojedynkach: `day`, `week`, `wipe`, `all`; miejsce w topie pojedynków |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` (1.6.0) | czy gracz jest w walce (`true`/`false`), ile sekund, z kim |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` (1.6.0) | czy gracz jest w pojedynku, rywal, jego zdrowie, stawka, czas |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | rodzaj pojedynku i zestaw |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` (1.6.0) | wygrane i przegrane pojedynki |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` (1.6.0) | co trwa i kiedy następne; tak samo `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` (1.6.0) | zawody: punkty, miejsce, pierwsza trójka |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` (1.6.0) | boss: nazwa, zdrowie, pełne zdrowie, twoje obrażenia |
| `%ibeco_boss_tier%` (1.6.2) | poziom bossa |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` (1.6.0) | najlepsi w obrażeniach |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` (1.6.0) | kurier: metry do odbiorcy, czas, ile paczek jeszcze dziś |
| `%ibeco_jobs_count%` · `%ibeco_jobs_max%` · `%ibeco_jobs_level%` · `%ibeco_jobs_workers%` · `%ibeco_job_<job>_workers%` | ile prac ma gracz, ile wolno, suma poziomów, pracownicy na serwerze |
| `%ibeco_site%` | adres z `server-site` |

**Akcje dla przycisków, hologramów i wieśniaków**

W pliku menu: `[action] buyer`. Hologram-przycisk i klik w dowolny hologram:

```
store · store:<category> · ranks · rankperks · kits · stickers · buyer · buyer:put · buyer:auto
storage · smith · drinks · tops · tops:kills:week · helper · helper:miner
rtp:anarchy_hub>anarchy · world:anarchy_hub|anarchy
```

```
/ibholo create shop1 button store
/ibholo set mytop click tops:kills:week
```

**Gotowi wieśniacy**

```
/ibtrader create a1 resource-buyer
/ibtrader create a2 storekeeper
/ibtrader create a3 enchanter-smith
/ibtrader create a4 bartender
/ibtrader create a5 job-builder        (job-terraformer, job-weaponsmith, job-enchanter)
/ibtrader create a6 quest-miner        (quest-forester, quest-farmer, quest-fisher, quest-hunter)
```

<a id="newbie-path"></a>
## 61. Ścieżka nowicjusza: `/path` (1.5.7)

Nowy gracz wchodzi i nie wie, co robić. Plugin go prowadzi: na czacie pojawia się krok, podpowiedź i przycisk **[Otwórz]**. Zrobione — nagroda i następny krok. Na końcu wielka nagroda.

<p align="center"><a href="images/gallery/1.5.7-path.png"><img src="images/gallery/1.5.7-path.png" alt="/path: ścieżka nowicjusza" width="480"></a><br><sub>/path: ścieżka nowicjusza</sub></p>

**Kto ją widzi.** Tylko ci, którzy weszli na serwer pierwszy raz, i tylko raz. Starzy gracze nie zobaczą nic, nawet po wipe. Nie trzeba jej nikomu włączać: wchodzi nowa osoba — ścieżka zaczyna się sama.

| Serwer | Na początku |
|---|---|
| 1.5.7 to pierwsza zainstalowana wersja | Włączona |
| Aktualizacja ze starszej wersji | Wyłączona: obejrzyj kroki i włącz sam |

**Włącz i sprawdź**

1. `/ibe editor` → „Zadania, prace, nagrody” → „Ścieżka nowicjusza” → „Ścieżka”.
2. „Wypróbuj na sobie” albo komenda `/path start`: stajesz się nowicjuszem i widzisz wszystko jego oczami. Koniec — `/path stop`.
3. Dla starego gracza: `/path start <nick>`.

**Gdzie działa.** Anarchia i Survival mają różne kroki, każda mapa liczy osobno. W hubie kroków nie ma: tam nowicjusz czyta, na które mapy iść, i dostaje przyciski.

**Anarchia**

| | Krok | Podpowiedź | Nagroda |
|---|---|---|---|
| 1 | Otwórz menu | Jest tam wszystko: pieniądze, sklep, prace, działki. Prawy klik zegarem w slocie 9 albo przycisk niżej. | 100 |
| 2 | Weź zestaw | Zbroja, narzędzia i jedzenie za darmo. Darmowe zestawy są oznaczone w oknie. | 100 |
| 3 | Wykop rudę: 15 | Za każdą rudę od razu są pieniądze. Znajdź kopalnię albo kop w dół. | 200 |
| 4 | Zarób na sprzedaży: 300 | Weź przedmiot do ręki i wpisz /sell albo włóż wszystko do okna sprzedaży. | 200 |
| 5 | Postaw pierwszą działkę | Kup blok działki, stań tam, gdzie będzie dom, i go postaw. Inni nic w środku nie zniszczą, dopóki blok stoi. | 200 + klucz do skrzynki |
| 6 | Otwórz skrzynkę | Za działkę dostałeś klucz. Użyj go: może wypaść wszystko! | 150 |
| 7 | Zabij moby: 15 | Za każdego wrogiego moba są pieniądze. Najłatwiej nocą, w zbroi z zestawu. | 250 |
| 8 | Dołącz do klanu albo załóż własny | Razem łatwiej: wspólna baza, skarbiec i wojny. Lista klanów jest w oknie. | 300 |
| 9 | Wystaw coś na aukcję | Weź przedmiot do ręki i wpisz /ah sell i cenę. Gracze płacą więcej niż sklep! | 250 |
| | **Wielka nagroda** | | **2500 + klucz do skrzynki** |

**Survival**

| | Krok | Podpowiedź | Nagroda |
|---|---|---|---|
| 1 | Otwórz menu | Jest tam wszystko: pieniądze, sklep, prace, działki. Prawy klik zegarem w slocie 9 albo przycisk niżej. | 100 |
| 2 | Znajdź pracę | Górnik zarabia na rudzie, rolnik na plonach, łowca na mobach. Im wyższy poziom, tym większa płaca. | 200 |
| 3 | Zetnij drzewa w tartaku: 5 | Uderz pień siekierą kilka razy — drzewo upadnie, a ty dostaniesz zapłatę. Drzewa odrastają. | 200 |
| 4 | Zarób na sprzedaży: 500 | Weź przedmiot do ręki i wpisz /sell albo włóż wszystko do okna sprzedaży. | 200 |
| 5 | Kup coś w sklepie | Bloki, jedzenie, narzędzia — w działach. Kliknij przedmiot i wybierz ilość. | 150 |
| 6 | Postaw pierwszą działkę | Kup blok działki i postaw go tam, gdzie będzie dom. To na zawsze: nikt w środku nic nie zniszczy ani nie zabierze. | 200 + klucz do skrzynki |
| 7 | Odbierz codzienną nagrodę | Wchodź codziennie: im dłuższa seria, tym większa nagroda. | 100 |
| 8 | Pomóż wieśniakowi | Przynieś to, o co prosi wieśniak: zapłaci i zacznie ci ufać. Więcej zaufania — lepsza zapłata. | 250 |
| 9 | Wpłać pieniądze do banku | Pieniądze w banku same rosną i nie przepadają po śmierci. | 200 |
| 10 | Wystaw coś na aukcję | Weź przedmiot do ręki i wpisz /ah sell i cenę. Gracze płacą więcej niż sklep! | 250 |
| | **Wielka nagroda** | | **2500 + klucz do skrzynki** |

**Zmień kroki.** „Ścieżka nowicjusza” → mapa. Kroki idą z góry na dół: Shift+klik podnosi krok, Shift+prawy klik usuwa, „Dodaj” dodaje. W karcie kroku: „Nazwa”, „Podpowiedź”, „Co zrobić”, „Ile”, „Co otwiera” i nagroda. „Ustawienia ogólne” — wielka nagroda, mapy i dokąd prowadzi przycisk „Na tę mapę”. „Ścieżka dla kolejnej mapy” tworzy ścieżkę dla dowolnej innej mapy.

**Co może być krokiem** (i zadaniem w `/quests`)

| Typ | Co zrobić |
|---|---|
| `sell-money` | Zarobić na sprzedaży |
| `sell-items` | Sprzedać przedmioty |
| `mine` | Wykopać rudę |
| `kill` | Zabić moby |
| `chop` | Zetnij drzewa w tartaku |
| `auction-lot` | Wystawić lot na aukcję |
| `auction-sell` | Sprzedać na aukcji |
| `auction-buy` | Kupić na aukcji |
| `case-open` | Otworzyć skrzynkę |
| `casino-play` | Zagrać w kasynie |
| `daily` | Odebrać codzienną nagrodę |
| `helper` | Prośba wieśniaka |
| `job-join` | Znaleźć pracę |
| `clan-join` | Dołączyć lub założyć klan |
| `privat-place` | Postawić działkę |
| `shop-buy` | Kupić w sklepie lub u kupca |
| `kit` | Wziąć zestaw |
| `menu` | Otworzyć menu |
| `bank` | Wpłacić do banku |
| `pay` | Wysłać pieniądze graczowi |
| `order` | Złożyć zamówienie |
| `realty` | Kupić lub wynająć dom |
| `map-visit` | Odwiedzić mapę |

- Funkcja kroku jest wyłączona (brak aukcji, tartaku, WorldGuard) — krok pominie się sam.
- To, co nowicjusz zrobił wcześniej, zaliczy się od razu, gdy przyjdzie kolej.
- Krok można pominąć: `/path` → Shift+prawy klik. Wtedy nie ma za niego nagrody ani wielkiej nagrody na końcu. Zabroń: `allow-skip: false`.
- „Przypominaj co”: obecny krok jest powtarzany na czacie, 0 — nigdy.
- Placeholdery do TAB i tablicy: `%ibeco_path%` — obecny krok, `%ibeco_path_step%` — `3/9`. Puste u tych, którzy nie idą ścieżką.
- **Przycisk „Na tę mapę”** (1.5.8) przenosi nowicjusza na mapę tej ścieżki. Nic nie trzeba ustawiać: miejsce bierze się z map wybranych dla ścieżki, jakkolwiek się nazywają.
  - Jeśli w grupie tej mapy jest hub lub lobby (`hub`, `lobby` albo `spawn` w nazwie świata), gracz trafi tam. Jeśli nie — do zwykłego świata mapy: `anarchy: [Anarchy, Anarchy_Hub]` prowadzi do `Anarchy_Hub`, `survival: [survival1, survival1_nether]` do `survival1`.
  - Ze wspólnego huba dzieje się to od razu. Z innej mapy trzeba postać 5 sekund, żeby nikt tak nie uciekał z walki.
  - Inne miejsce: ścieżka → „Ustawienia ogólne” → **Przycisk „Na tę mapę”** → wybierz świat z listy. „Samo” przywraca poprzednie. Gdy mapy są na innym serwerze sieci, otworzy się menu huba z przyciskiem tej mapy.
- To samo w pliku `game/newbie-path.yml`. Komenda `/path`, uprawnienie `ibeconomy.path` (mają wszyscy).

<a id="item-transfer"></a>
## 62. Przenoszenie rzeczy między Anarchiami: `/moveitems` (1.5.8)

Serwer ma kilka Anarchii, a gracz chce przejść na inną ze swoimi rzeczami. Podchodzi do wieśniaka „Przenoszenie rzeczy”, wybiera Anarchię, wkłada rzeczy do okna i płaci rubinami. Rzeczy znikają z ekwipunku i czekają na drugiej Anarchii w `/ibmail`. Jedna cena za całe przeniesienie: jeden miecz albo 45 stosów kosztują tyle samo.

<p align="center"><a href="images/gallery/1.5.8-moving.png"><img src="images/gallery/1.5.8-moving.png" alt="Przenoszenie rzeczy: wieśniak, okno z rzeczami i ceną, wybór Anarchii" width="700"></a><br><sub>Przenoszenie rzeczy: wieśniak, okno z rzeczami i ceną, wybór Anarchii</sub></p>

Działa na jednym serwerze z kilkoma mapami i w sieci serwerów. Ekwipunki Multiverse-Inventories i podobnych pluginów nie są ruszane.

**Co robi gracz**

1. Wchodzi na Anarchię, na której ma rzeczy. Klika wieśniaka albo wpisuje `/moveitems`.
2. Widzi wszystkie pozostałe Anarchie: cenę i ilu graczy tam teraz jest. Klika tę, której potrzebuje.
3. Wkłada rzeczy w górne pola albo naciska „Włóż wszystko”: trafi tam wszystko, co wolno, a założona zbroja zostanie.
4. Jeśli chce, naciska „Zabierz pieniądze”: 25%, 50%, 75% albo wszystkie pieniądze tej mapy. Dodatkowych rubinów za to nie ma.
5. Naciska zielony przycisk „Przenieś”, potem jeszcze raz: „Na pewno?”. Dopiero teraz schodzą rubiny.
6. Idzie na tamtą Anarchię. Na czacie pojawi się przycisk **[Otwórz pocztę]**: jedno kliknięcie i odbierz wszystko. To samo otwiera przycisk „Twoje rzeczy są tutaj” w oknie `/moveitems` i komenda `/ibmail`.

Rozmyślił się przed zapłatą — zamknął okno, wyszedł z serwera, zginął, teleportował się — rzeczy wrócą (po śmierci wypadną razem z resztą).

**Ustawienie: jeden serwer, kilka Anarchii**

1. Jedna Anarchia to jedna linia w `world-groups` w `config.yml`, razem ze swoim hubem: `anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]`. Nazwy mogą być dowolne. [Jak zrobić kilka Anarchii](#several-anarchies).
2. Wejdź na pierwszą Anarchię albo do jej huba, stań tam, gdzie ma być wieśniak. `/ibe editor` → „Przenoszenie rzeczy” → „Postaw wieśniaka” z Shift+lewy klik. Ta mapa sama trafi na listę.
3. „Dodaj mapę” → wybierz pozostałe mapy, po jednej albo „Dodaj wszystkie Anarchie”. Pochodzą z `world-groups`, nic nie trzeba wpisywać. Ani potwierdzać: między wszystkimi mapami listy można już przenosić, w obie strony.
4. Postaw wieśniaka także na pozostałych mapach albo niech gracze wpisują tam `/moveitems`. Potem naciśnij „Otwórz jak gracz” i obejrzyj okno.

**Decyduje lista, nie nazwy.** Mapy nie ma na liście — nic się na nią nie przeniesie. Dlatego Survivalu po prostu nie dodawaj. Hub i jego Anarchia to jedna grupa, czyli jedna pozycja listy: gracz wysyła rzeczy z huba jednej Anarchii i odbiera je przez `/ibmail` prosto w hubie drugiej.

<a id="item-transfer-example"></a>
### Przykład: 4 Anarchie od początku do końca

Załóżmy, że masz 4 jednakowe Anarchie. Każda ma swój hub, a z huba gracz trafia na samą mapę. Użyj własnych nazw światów, te są tylko przykładem.

**Krok 1. Grupy map.** Plik `plugins/IBEconomy/config.yml`, sekcja `world-groups`. Jedna Anarchia to jedna linia: po lewej nazwa grupy, w nawiasach jej hub, sama mapa, Nether i End.

```yaml
world-groups:
  anarchy: [Anarchy_Hub, Anarchy, Anarchy_nether, Anarchy_the_end]
  anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]
  anarchy3: [Anarchy_Hub3, Anarchy3, Anarchy3_nether, Anarchy3_the_end]
  anarchy4: [Anarchy_Hub4, Anarchy4, Anarchy4_nether, Anarchy4_the_end]
```

**Krok 2. Ładne nazwy.** Sekcja `group-names` w tym samym pliku. Tak gracze zobaczą Anarchie w oknach. Niepotrzebne — pomiń.

```yaml
group-names:
  anarchy: "Anarchia"
  anarchy2: "Anarchia 2"
  anarchy3: "Anarchia 3"
  anarchy4: "Anarchia 4"
```

Zapisz plik i wpisz `/ibe reload`.

**Krok 3. Wspólny ekwipunek huba i jego Anarchii.** Jeśli ekwipunki rozdziela Multiverse-Inventories, hub i mapa jednej Anarchii muszą tam być w jednej grupie (komenda `/mvinv group`). Inaczej rzeczy odebrane z poczty w hubie zostaną w hubie. Ekwipunki nie są rozdzielone — pomiń.

**Krok 4. Wieśniak.** Wejdź do huba pierwszej Anarchii i stań tam, gdzie ma stać. `/ibe editor` → „Przenoszenie rzeczy” → Shift+lewy klik na „Postaw wieśniaka”. Na liście od razu pojawi się „Anarchia”.

**Krok 5. Pozostałe Anarchie.** W tym samym oknie: „Dodaj mapę” → „Anarchia 2”. Tak samo „Anarchia 3” i „Anarchia 4”. Hubów osobno nie dodawaj: są już w swoich grupach.

**Krok 6. Wieśniacy w pozostałych hubach.** Wejdź do hubów 2, 3 i 4 i postaw po jednym, jak w kroku 4.

**Co powinno wyjść.** Cztery ikony w oknie „Przenoszenie rzeczy”: Anarchia, Anarchia 2, Anarchia 3, Anarchia 4, a przy włączniku napis „Działa, map docelowych: 4”. W pliku `game/item-transfer.yml` wygląda to tak:

```yaml
maps:
  anarchy:
    opened: "2026-12-28"
  anarchy2:
    opened: "2026-12-28"
  anarchy3:
    opened: "2026-12-28"
  anarchy4:
    opened: "2026-12-28"
```

**Sprawdź.** W hubie pierwszej Anarchii kliknij wieśniaka → „Anarchia 2” → włóż rzecz → dwa razy zielony przycisk. Przejdź do huba 2 i wpisz `/ibmail`: rzecz tam jest. Odeślij ją tak samo.

**Pięć Anarchii, dziesięć, więcej** — to samo: jeszcze jedna linia w `world-groups`, `/ibe reload`, „Dodaj mapę”, wieśniak w nowym hubie.

**Anarchie na różnych serwerach.** Światy mogą się tam nazywać tak samo, ale nazwa grupy po lewej musi być na każdym serwerze inna: na pierwszym `anarchy: [Anarchy_Hub, Anarchy]`, na drugim `anarchy2: [Anarchy_Hub, Anarchy]`. Dalej patrz niżej „Sieć serwerów”.

**Otwarto nową Anarchię**

`/ibe editor` → „Przenoszenie rzeczy” → „Dodaj mapę” → nowa. To wszystko: każdy gracz zobaczy ją w oknie, ze wspólną ceną 50 rubinów. Jeśli chcesz, daj jej własną cenę, nazwę i ikonę i postaw tam wieśniaka. Anarchii może być dowolnie dużo, nawet dziesięć i więcej.

**Przyciski mapy**

Kliknij mapę na liście, otworzy się jej karta.

| Przycisk | Co robi |
|---|---|
| Cena przeniesienia tutaj | Klik +5, prawy klik −5, Shift+klik — wpisz liczbę. 0 — za darmo. Nieruszane — działa wspólna cena |
| Przenoszenie otwarte | Wyłączone — tutaj nic nie przeniesiesz, ale stąd rzeczy zabierać można. Tak robi się przenoszenie w jedną stronę: z Anarchii 1 na Anarchię 2, bez powrotu |
| Nazwa | Jak mapa nazywa się w oknie: `&c&lAnarchia 2`. Puste — nazwa z `config.yml` |
| Ikona | Kliknij dowolną rzecz w swoim ekwipunku na dole |
| Dzień otwarcia | Potrzebny tylko do „Nowa mapa zamknięta, dni” |
| Usuń | Shift+klik. Zegar (cofnij) ją przywróci |

Na liście: Shift+klik — o jedno miejsce wcześniej, Shift+prawy klik — usuń.

**Ustawienia ogólne**

`/ibe editor` → „Przenoszenie rzeczy” → „Ustawienia ogólne”. To samo jest w pliku `game/item-transfer.yml`.

| Ustawienie | Na początku | Co znaczy |
|---|---|---|
| `price` | `50` | cena jednego przeniesienia dla map bez własnej ceny |
| `currency` | puste | puste — waluta darowizn (rubiny); albo nazwa innej, na przykład `dollars` |
| `per-day` | `3` | ile przeniesień dziennie ma gracz, 0 — bez limitu |
| `new-map-days` | `0` | nowa Anarchia jest zamknięta dla przenoszenia tyle dni od otwarcia, żeby bogaci jej nie przejęli. 0 — otwarta od razu |
| `combat-seconds` | `15` | po walce z graczem tyle sekund nie można przenosić |
| `slots` | `45` | ile stosów mieści jedno przeniesienie, 1–45 |
| `money.enabled` | `true` | przycisk „Zabierz pieniądze” |
| `money.fee-percent` | `0` | prowizja od pieniędzy, % |
| `money.max` | `0` | więcej na raz nie można, 0 — bez limitu |
| `blocked` | shulkery, skrzynie, beczki, sakwy | czego nie wolno przenosić; `*` — dowolne litery: `"*SHULKER_BOX"` |
| `private-blocks` | `false` | `true` — bloki ochrony można przenosić. Na początku nie: na nowej mapie wytwarza się je lub kupuje od nowa. Zwykłe bloki żelaza, złota i diamentu nimi nie są i przechodzą |

Nigdy nie przechodzą, niezależnie od ustawień: banknoty i monety, przedmiot menu oraz wszystko, w czym leżą rzeczy. Postawione działki zawsze zostają na swojej mapie.

**Przykład pliku**

```yaml
# plugins/IBEconomy/game/item-transfer.yml
price: 50
per-day: 3
maps:
  anarchy: {}                 # wspólna cena
  anarchy2:
    price: 80                 # własna cena
    name: "&c&lAnarchia 2"
    icon: TNT
  anarchy3:
    opened: "2026-12-28"      # dla new-map-days
```

Zmienione ręcznie — `/ibe reload`.

**Sieć serwerów (BungeeCord, Velocity)**

1. Sieć musi już działać: jedna baza MySQL i `network.enabled: true` na każdym serwerze. [Jak połączyć serwery](NETWORK.pl.md).
2. Na pierwszym serwerze wypełnij listę w edytorze. Anarchii z innego serwera nie ma wśród gotowych map: naciśnij „Wpisz nazwę” i podaj jej grupę z `world-groups` tamtego serwera, na przykład `anarchy2`.
3. Skopiuj `game/item-transfer.yml` na wszystkie serwery i wpisz tam `/ibe reload`: lista i ceny muszą być wszędzie takie same.
4. Postaw wieśniaka na każdym serwerze.

Gracz przenosi rzeczy, przechodzi na drugi serwer jak zwykle i odbiera je tam przez `/ibmail`. Dzienny limit jest wspólny dla całej sieci. Rzecz wydaje tylko jeden serwer, więc nie da się jej podwoić.

**Komendy, uprawnienia, placeholdery**

| Co | Do czego |
|---|---|
| `/moveitems` · `/itemmove` | otwórz listę Anarchii |
| `/moveitems anarchy2` | od razu okno tej Anarchii |
| `/ibtrader create mover item-mover` | postaw wieśniaka komendą |
| `/ibholo create move1 button moveitems` | przycisk-hologram |
| `[action] moveitems` | przycisk we własnym menu |
| `ibeconomy.moveitems` | może przenosić rzeczy, mają wszyscy |
| `ibeconomy.moveitems.unlimited` | bez dziennego limitu, nie ma nikt |
| `%ibeco_moveitems_left%` | ile przeniesień zostało dziś, `∞` — bez limitu |
| `%ibeco_moveitems_price%` | wspólna cena |

**Jeśli coś nie działa**

| Co widać | Dlaczego |
|---|---|
| „Stąd nie ma jeszcze dokąd przenosić rzeczy” | Na liście nie ma innej mapy. Dodaj ją |
| „Rzeczy przenosi się tylko z tych map” | Mapy nie ma na liście i nie ma na niej wieśniaka, na przykład wspólny hub albo Survival |
| Wiadomość, że tej rzeczy nie można przenieść | Shulker, skrzynia albo coś innego z `blocked` |
| „Na dziś koniec przeniesień” | Dzienny limit. O północy liczy się od nowa |
| Po przeniesieniu rzeczy nie ma w ekwipunku | Są w `/ibmail`, i tylko na Anarchii, na którą je przeniesiono. Czekają tak długo, jak trzeba |
| Wpisujesz `/mail`, a otwiera się poczta innego pluginu | CMI i EssentialsX mają taką samą komendę. Kliknij **[Otwórz pocztę]** na czacie albo wpisz `/ibmail`: to zawsze poczta IB Economy |
| Jak wyłączyć | `/ibe editor` → „Przenoszenie rzeczy” → pierwszy przycisk albo `enabled: false` |

---

<a id="v160"></a>
## 63. Nowe w 1.6.0: od czego zacząć

Ta wersja przynosi areny PvP i areny pojedynków, tryb walki (zamiast DeluxeCombat), zrzut, tajnego handlarza, zawody, bossa, kuriera, pełną kopię zapasową i drugą stronę edytora. Wszystko robi się myszką, w plikach nie trzeba nic pisać.

Po aktualizacji żadna nowość nie włączy się sama: najpierw zaznacz mapy. Menu twoich graczy też zostaną takie, jak były, nowe przyciski dodajesz sam.

**Aktualizujesz z 1.5.8?** Zatrzymaj serwer, podmień jar, uruchom. Resztę plugin zrobi sam:

- pieniądze, hologramy, wieśniacy, skrzynie, menu i twoje ustawienia zostają. Stary `config.yml` jest w `backups/config`;
- nic nowego nie zacznie się samo: najpierw zaznacz mapy;
- zmienia się kilka cen w `/shop`: zaczarowane złote jabłko 90 → 20 rubinów, 16 złotych jabłek 60 → 20 rubinów, a na Anarchii trochę tańsze są jabłka, TNT i ładunki wiatru. Jeśli ustawiłeś własną cenę, zostaje twoja;
- towary do walki na Anarchii mają dwie ceny: lewy klik — dolary, prawy — rubiny (albo odwrotnie). Obie zmienisz w „Sklepy map”; by usunąć drugą, ustaw 0;
- przycisk „Arena PvP” w menu Anarchii i Survivalu otwiera arenę pluginu. Dopóki areny nie ma, wykonuje `/warp pvp`, jak dawniej. Nie ma też takiej komendy — gracz przeczyta, że PvP nie jest jeszcze ustawione.

| Co nowego | | |
|---|---|---|
| **[Areny PvP](#pvp-arena)** | `/arena` | okrągła lub prostokątna arena, niewidzialne ogrodzenie, własne zasady, nagroda za zabójstwo, tablica i top |
| **[Pojedynki o stawkę](#duels)** | `/duel` | gracz wyzywa gracza, zwycięzca zabiera pulę |
| **[Tryb walki](#combat-mode)** | `/pvpmode` | po ciosie nie uciekniesz komendą, kto wyszedł z gry — zginął |
| **[Zrzut](#airdrop)** | `/mapevents` | skrzynia z rzeczami spada z nieba, współrzędne na czacie |
| **[Tajny handlarz](#secret-trader)** | `/mapevents` | przychodzi na krótko z rzadkimi rzeczami |
| **[Zawody](#contests)** | `/contest` | kto złowi, wykopie, zetnie więcej |
| **[Boss](#boss)** | `/mapevents` | wszyscy biją razem, nagroda dzielona według obrażeń |
| **[Kurier](#courier)** | `/courier` | zanieść paczkę za pieniądze |
| **[Kompas](#event-compass)** | `/ibe editor` | strzałka do zrzutu, tajemnego kupca i odbiorcy paczki; włączana osobno. Admini dostają przycisk teleportu |
| **[Przedmioty bojowe](#battle-items)** | `/battleitems` | lista przedmiotów bojowych i ich receptury |
| **[Skrzynia śmierci](#death-chest)** | `/mapevents` | według harmonogramu na arenie PvP, bierze ten, kto zdążył |
| **[Sklepy map myszką](#server-shop)** | `/ibe editor` | kategorie, towary, ceny i waluty `/shop` każdej mapy |
| **[Własne naklejki](#stickers)** | `/ibe editor` | własne zestawy, własne słowa i 16 kolorów |
| **[Pułapka: sześcian z obsydianu](#trap)** | `/trap` | receptura i jak używać pułapki |
| **[Pełna kopia zapasowa](#full-backup)** | `/ibe backup` | cała baza i wszystkie pliki w jednym archiwum |
| **[Edytor, strona 2](#editor-page-2)** | `/ibe editor` | przepustka, wydarzenia, osiągnięcia, klany, kasyno i wszystko nowe |
| **[Nagrody dla pierwszej trójki](#boss-prizes)** | `/ibe editor` | pieniądze, przedmioty i komendy za miejsca 1–3: boss i zawody |
| **[Słowa w komendach](#command-words)** | `/ibe editor` | `%player%`, dowolny placeholder i gotowe przykłady |
| **[Każdy przycisk strony 2](EDITOR.pl.md)** | `/ibe editor` | co robi, wartość początkowa, klucz w pliku |
| **[Każda komenda](#every-command)** | — | inne nazwy, podkomendy, uprawnienia |

<a id="work-maps"></a>
### Najpierw zaznacz mapy

Każda nowa funkcja działa tylko na mapach, które wybrałeś. Nie zaznaczono żadnej mapy — nie działa nigdzie, nawet gdy funkcja jest włączona.

1. Napisz `/ibe editor` i naciśnij na dole „Następna strona”.
2. Kliknij potrzebną funkcję, na przykład „Zrzut”.
3. Naciśnij „Gdzie działa”. Otworzy się lista wszystkich map twojego serwera.
4. Kliknij mapy, na których ma to działać: zaznaczone dostaną ptaszka. Gotowe, niczego nie trzeba przeładowywać.

> [!IMPORTANT]
> Mapa to grupa z `world-groups` w `config.yml`. Zwykły świat, Nether i Kres jednej Anarchii razem z jej hubem to jedna mapa. Jeśli mapy nie ma na liście, najpierw dodaj ją tam.
>
> Nie ma jeszcze grup map (`world-groups: {}`, jak zaraz po instalacji)? Wtedy na liście są same światy. Zaznacz swój zwykły świat, na przykład `world`: jego Nether i Kres włączą się razem z nim.

To samo w pliku:

```yaml
# plugins/IBEconomy/events/airdrop.yml
maps: [anarchy, anarchy2]
```

**„Gdzie działa” i „W jakim świecie (nieobowiązkowe)”: różnica**

| Przycisk | Co pokazuje | Co robi |
|---|---|---|
| „Gdzie działa” | mapy | **włącza** funkcję. Żadna niezaznaczona — nie działa nigdzie |
| „W jakim świecie (nieobowiązkowe)” | prawdziwe światy zaznaczonych map: hub, zwykły świat, Nether, End | tylko mówi, w którym z nich. Niczego nie włącza |

Drugi przycisk mają zrzut, tajny handlarz, zawody i kurier; nie trzeba go ruszać. Nic niezaznaczone — skrzynia i handlarz pojawiają się w zwykłym świecie mapy, a nie w hubie. Hub plugin poznaje po słowie `hub`, `lobby` lub `spawn` w nazwie folderu świata. Twój hub nazywa się inaczej? Zaznacz właściwy świat w „W jakim świecie (nieobowiązkowe)”, wtedy nie da się pomylić. Zaznaczonych kilka światów — za każdym razem losowy.

**Przykład.** Mapa „Anarchia” składa się ze światów `anarchy_lobby`, `anarchy` i `anarchy_nether`. W „Gdzie działa” zaznaczasz „Anarchia”. Zrzut spada w świecie `anarchy`. Chcesz, żeby spadał też w Netherze, zaznacz w „W jakim świecie (nieobowiązkowe)” `anarchy` i `anarchy_nether`.

<a id="editor-page-2"></a>
### Edytor, strona 2

Przycisk „Następna strona” jest na dole `/ibe editor`. W każdym oknie jest tak samo: klik w ikonę zmienia wartość, prawy klik zmniejsza liczbę, Shift + klik — wpisz własną. Pomyłka? Zegar na górze cofa wszystko.

Każdy przycisk tej strony, co jest na początku i gdzie to jest w pliku: **[pełna lista](EDITOR.pl.md)**.

<p align="center"><a href="images/gallery/1.6.0-editor.png"><img src="images/gallery/1.6.0-editor.png" alt="Druga strona edytora, sklepy map i ustawienia kuriera" width="800"></a><br><sub>Druga strona edytora, sklepy map i ustawienia kuriera</sub></p>

| Przycisk | Co się zmienia |
|---|---|
| Karnet sezonowy | poziomy przepustki sezonowej: doświadczenie, darmowe i płatne nagrody |
| Eventy ekonomiczne | dni i godziny wydarzeń, mnożniki pieniędzy, zniżki, mapy |
| Osiągnięcia | cele i nagrody, możesz dodać własne |
| Naklejki | naklejki na czacie i liście graczy: pakiety, ceny, własne znaki |
| Boostery | cena boostera, ile razy i na ile minut |
| Kody promocyjne | twoje kody: pieniądze, rzeczy, ile razy można użyć |
| Płatne ogłoszenia | cena i przerwa płatnych ogłoszeń |
| Kowal | ceny napraw i zaklęć, czego się nie sprzedaje |
| Napoje | napoje i vape: efekty, cena, czas |
| Osobisty magazyn | strony magazynu i ich cena |
| Kasyno | stawki i obrazki automatów |
| Klany | cena założenia, pieniądze, role, poziomy, doświadczenie, zadania, boostery, wojny, bazy |
| Sklepy map | `/shop` każdej mapy: kategorie, towary, ceny, ekwipunek, książki, mikstury |
| Zrzut · Tajemniczy kupiec · Zawody · Boss · Kurier | wydarzenia mapy: harmonogram, miejsca, rzeczy i nagrody. „Rozpocznij teraz” uruchamia od razu, „Zatrzymaj” zatrzymuje |
| Areny PvP i pojedynków · Pojedynki o stawkę · Tryb walki | złota siekiera, nowa arena, ogrodzenie, mieszkańcy, stawki, zasady walki |
| Przedmioty bojowe | przepisy, czas, promień i efekty, mapy dla wszystkich przedmiotów i pułapki |
| Skrzynia śmierci | na których arenach, harmonogram, rzeczy i szanse |

Włączyć lub wyłączyć nowość w całości: `/ibe editor` → „Funkcje: wł / wył”. Są tam wszystkie funkcje pluginu, nowe też.

<a id="window-looks"></a>
### Własny wygląd nowych okien

W oknach areny, pojedynków, wydarzeń, zrzutu, tajnego handlarza, zawodów, bossa i kuriera zmienia się tytuł i jego kolor, szkło na brzegu (ramka), szkło w środku (wypełnienie) oraz napisy na szkle.

Myszką: `/ibe editor` → „Menu” → okno. Albo przycisk „Wygląd okna” w karcie funkcji.

W pliku to `game/windows.yml`. Pusty `title` to gotowy tytuł, który każdy gracz widzi w swoim języku. Własny tytuł jest dla wszystkich taki sam.

---

<a id="pvp-arena"></a>
## 64. Areny PvP: `/arena` (1.6.0)

Miejsce, gdzie wszyscy walczą ze wszystkimi. Przy każdej śmierci, od gracza, bossa, mobów czy upadku, rzeczy wypadają i należą do tego, kto je zbierze; poziomy zostają, a za zabójstwo płaci się pieniądze. Przypadkiem nikt nie wejdzie ani nie wyjdzie.

<p align="center"><a href="images/gallery/1.6.0-arena.png"><img src="images/gallery/1.6.0-arena.png" alt="Arena PvP: niewidzialne ogrodzenie z kopułą, wieśniacy przy wejściu i wyjściu, tablica i ranking" width="800"></a><br><sub>Arena PvP: niewidzialne ogrodzenie z kopułą, wieśniacy przy wejściu i wyjściu, tablica i ranking</sub></p>

**Co widzi gracz**

1. Klika mieszkańca, hologram albo pisze `/arena`. Okno pokazuje wszystkie areny mapy: ilu wojowników w środku, co z rzeczami, jaka nagroda i najlepsi.
2. Klika arenę i pojawia się w losowym miejscu w środku. Przez pierwsze 5 sekund jest chroniony: nikt go nie uderzy i on też nie może bić.
3. Po prawej sama pojawia się tablica: wojownicy, zabójstwa, śmierci, seria, zarobek, miejsce w topie.
4. Zginął — od razu jest na zewnątrz. Zabił gracz — rzeczy leżą na arenie i każdy tam może je zabrać. Może wejść znowu.
5. Żeby wyjść, klika mieszkańca przy wyjściu albo pisze `/arena leave` i wychodzi od razu. Sama arena nikogo nie wyrzuca. W trakcie walki wyjść nie można. Wyjście z gry w walce to śmierć.

Są dwa rodzaje aren. **Arena PvP** — wszyscy na wszystkich, wstęp wolny. **Arena pojedynków** — w środku tylko dwóch, inni nie wejdą; służy do [`/duel`](#duels). Obie można ogrodzić.

Przycisk „Arena PvP” w menu mapy otwiera to samo okno co `/arena`. Gdy nie ma jeszcze areny, wykonuje `/warp pvp`, jeśli masz taki warp. Gdy i jego nie ma, gracz widzi, że PvP nie jest jeszcze ustawione.

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#arenas).

<a id="arena-make"></a>
### Arena w minutę

1. Zbuduj miejsce do walki albo wybierz gotowe. Stań tam.
2. `/ibe editor` → „Następna strona” → „Areny PvP i pojedynków” → „Weź złotą siekierę”. To złota siekiera pluginu, zwykła złota siekiera nie zadziała.
3. Okrągła arena: lewy klik w blok na środku, prawy klik w blok na brzegu. Prostokątna: dwa przeciwległe rogi.
4. Wróć do tego samego okna, naciśnij „Nowa arena PvP” lub „Nowa arena pojedynków” i wybierz kształt. Region WorldGuard plugin utworzy sam, mapa zaznaczy się sama.
5. Otwórz arenę na liście i naciśnij „Ogrodź arenę”. Plugin postawi niewidzialne bloki na granicy i u góry — tylko tam, gdzie jest powietrze, twoich ścian nie ruszy. Ten sam przycisk usuwa ogrodzenie.
6. „Postaw wieśniaka” → „Wieśniak: wejście”: stań na zewnątrz, gdzie ma być wejście, i kliknij. Potem „Wieśniak: wyjście” — stawia się go w środku, przy brzegu.
7. Wejdź sam i sprawdź. Nagrodę za zabójstwo zmienia się w karcie areny.

<p align="center"><a href="images/gallery/1.6.0-arena-editor.png"><img src="images/gallery/1.6.0-arena-editor.png" alt="Areny w edytorze: lista, przyciski areny PvP i areny pojedynków" width="800"></a><br><sub>Areny w edytorze: lista, przyciski areny PvP i areny pojedynków</sub></p>

> [!TIP]
> Masz już region WorldGuard ze starą areną? Zaznacz siekierą to samo miejsce i utwórz arenę pluginu. Jej region ma priorytet 15 i wygra ze starym. Jeśli stary ma wyższy, podnieś „Priorytet regionu WorldGuard” w karcie.

Wysokość: arena bierze wszystko między dwoma zaznaczonymi blokami i zapas u góry. Jeśli gracze skaczą wyżej, kliknij drugi punkt wyżej.

WorldGuard nie jest konieczny: bez niego bloki areny chroni sam plugin.

<a id="arena-settings"></a>
### Wszystkie przyciski areny

Klik w arenę na liście otwiera jej kartę. Zmieniać można w każdej chwili, nawet gdy w środku trwa walka.

| Przycisk | Co robi |
|---|---|
| Teleportuj tam · Pokaż granicę | przenosi cię na środek; pokazuje granicę cząsteczkami przez 15 sekund, widzisz tylko ty |
| Ogrodź arenę | niewidzialne bloki dookoła i u góry, drugi klik usuwa tylko je |
| Dach ogrodzenia · Wysokość kopuły | płaski dach jest na wysokości ścian. Kopuła zaczyna się od góry ścian i łagodnie wznosi się ku środkowi: ściany do 85, wysokość kopuły 16 — pośrodku 101. 0 — wysokość policzy się sama. Gotowe ogrodzenie przebuduje się samo w kilka sekund |
| Zaznacz miejsce na nowo | nowe punkty złotej siekiery dla gotowej areny; stare ogrodzenie najpierw usuń |
| Dokąd wychodzić | gdzie gracz trafi po wyjściu i śmierci: tam, gdzie stoisz, albo tam, skąd przyszedł |
| Gdzie się pojawia gracz | w losowym miejscu albo w punktach, które sam zaznaczyłeś |
| Ochrona po wejściu, sekund | ile sekund nowego na arenie nie można bić; 0 — bez ochrony |
| Rzeczy zostają po śmierci · Poziomy zostają po śmierci | `keep-items`: wyłączone — rzeczy dostaje ten, kto zabił, włączone — zawsze zostają; `keep-levels`: to samo dla poziomów |
| Cena wejścia | 0 — za darmo; pieniądze idą do skarbca |
| Co wolno | perły, jabłka, mikstury, napoje, totemy, tarcze, łuki, kryształy, trójzęby, buławy, wędki. Owoce refrenusu, elytra i latanie są na początku zabronione |
| Inne zakazane rzeczy | dowolne przedmioty, na przykład `NETHERITE_*` lub `FIREWORK_ROCKET` |
| Komendy zabronione na arenie | nie działają na arenie nawet bez walki: dom (`sethome`), wzywanie znajomych (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, naprawa. Listę można zmienić; `sethome` blokuje też `/cmi sethome`. We wspólnych ustawieniach aren |
| Tylko przez wejście | pieszo się nie wejdzie, tylko przez wejście |
| `reward` | nagroda za zabójstwo: pieniądze, inna waluta, rzeczy, komendy |
| Ta sama ofiara liczona, razy dziennie · Liczyć graczy z jednego IP | ochrona przed nabijaniem: ta sama ofiara liczy się 10 razy dziennie, gracze z jednego adresu wcale |

<a id="arena-help"></a>
**Jeśli coś jest nie tak**

| Co widać | Co zrobić |
|---|---|
| Nie widać, czy jest ogrodzenie | Otwórz arenę → **Pokaż granicę**. Albo `/gamemode creative`, weź barierę (`/minecraft:give @s barrier`) do głównej ręki i podejdź bliżej: niewidzialne bloki się pokażą |
| Gracze wychodzą górą | Kliknij **Ogrodź arenę**. Tam też jest przycisk **Dach ogrodzenia**: płaski albo kopuła. Arena jest za niska? Zaznacz miejsce od nowa, drugi punkt wyżej |
| Gracze nie mogą się uderzyć | Przez pierwsze 5 sekund po wejściu działa ochrona. Póki boss żyje, wszyscy walczą tylko z nim: `no-pvp: true` we wspólnych ustawieniach bossa |
| Boss albo skrzynia śmierci nie przychodzi | Pojawiają się tylko na arenach PvP, nie na arenach pojedynków. Sprawdź, które areny są zaznaczone, i poziom trudności świata: na pokojowym nie ma mobów |

<a id="arena-board"></a>
### Tablica areny i TAB

Tablica pojawia się przy wejściu i znika przy wyjściu: poprzednia wraca sama. Jeśli masz TAB, na ten czas ustępuje naszej. Niczego nie trzeba ustawiać.

Wiersze, tytuł i osobny wygląd pojedynku zmienia się w „Areny PvP i pojedynków” → „Ustawienia ogólne” albo w pliku. Na dole jest adres z `server-site`.

**Tablica pojedynku (1.6.2):** rywal i jego serca, twój ping i jego, stawka i za ile koniec. Linie: `board.duel-lines`; nowe wartości: `%enemy_hearts%`, `%ping%`, `%enemy_ping%`.

```yaml
# plugins/IBEconomy/pvp/arenas.yml
board:
  enabled: true
  mode: own            # own · off
```

Chcesz, żeby tablicę rysował TAB? Ustaw `mode: off` i dodaj w TAB dwie tablice. Muszą stać NAD zwykłą: TAB pokazuje pierwszą pasującą.

```yaml
# plugins/TAB/config.yml  →  scoreboard: scoreboards:
    ibeco-duel:
      display-condition: "%ibeco_duel%=true"
      title: "&b&lDUEL"
      lines:
        - "&7Rival: &f%ibeco_duel_enemy%"
        - "&7Health: &c%ibeco_duel_enemy_health% ❤"
        - "&7Stake: &6%ibeco_duel_stake%"
        - "&7Time: &e%ibeco_duel_time%"
    ibeco-arena:
      display-condition: "%ibeco_arena%!="
      title: "&c&lARENA"
      lines:
        - "%ibeco_arena_name%"
        - "&7Fighters: &f%ibeco_arena_fighters%"
        - "&7Kills: &a%ibeco_arena_kills% &7Deaths: &c%ibeco_arena_deaths%"
        - "&7Streak: &e%ibeco_arena_streak%"
        - "&7Earned: &6%ibeco_arena_earned%"
        - "%ibeco_arena_combat%"
        - "&7Your place: &e#%ibeco_arena_place%"
        - "&7Leader: &f%ibeco_arena_leader% &7(%ibeco_arena_leader_kills%)"
```

Te placeholdery działają w każdym pluginie z PlaceholderAPI: na czacie, liście graczy, hologramach. Poza areną są puste.

<a id="arena-tops"></a>
### Top, hologramy i posągi

Zabójstwa na arenie liczą się w ogólnym topie (`/tops kills`) i w osobnym topie areny (`/tops arena`). Jest top dnia, tygodnia, wipe'u i wszech czasów.

```
/arena top                         # najlepsi wojownicy: klik zmienia okres
/ibholo create a1 arena-top        # hologram topu, przewraca strony
/ibholo create a2 arena-top-week   # tylko za tydzień; jest też arena-top-day i arena-top-all
/ibholo create a3 arena-enter      # hologram-wejście: klik otwiera areny
/ibstatue podium arena top:arena   # podium trzech najlepszych wojowników
/ibholo create a4 duels-top
/ibstatue podium duels top:duels
```

Wszystko to jest też pod myszką: `/ibe editor` → „Postaw hologram lub przycisk”, „Postaw handlarza”, „Postaw posągi topki”. Każdy napis zmieniasz potem jak zwykle: Shift + prawy klik na nim. Aktualizacja ze starej wersji, a chcesz zakładkę areny w `/tops`? Dopisz `arena` do `kinds` w pliku `game/tops.yml`.

**Jeśli coś jest nie tak**

| Co widać | Co zrobić |
|---|---|
| `/arena` pisze „To nie jest jeszcze otwarte na żadnej mapie.” | Zaznacz mapę: „Areny PvP i pojedynków” → „Ustawienia ogólne” → „Gdzie działa” |
| Gracze nie mogą się bić | W `server.properties` musi być `pvp=true`. Sprawdź, czy nie ma innego regionu WorldGuard o wyższym priorytecie z `pvp deny`. Członkowie jednego klanu się nie biją, jeśli tak ustawiono w klanach |
| Zabójstwo się nie zaliczyło | Ta sama ofiara ponad 10 razy dziennie albo gracze z jednego adresu: czat o tym pisze |
| Ktoś przeszedł przez ogrodzenie | Arenę zmieniono po ogrodzeniu. Usuń ogrodzenie i postaw znowu |
| Tablica miga | Rysują ją dwa pluginy naraz. Zostaw jeden: `mode: own` albo wiersze w TAB |

---

<a id="duels"></a>
## 65. Pojedynki o stawkę: `/duel` (1.6.0)

Gracz wyzywa innego gracza i wybiera jeden z **trzech pojedynków**: z zestawami serwera, o pieniądze albo o wszystko. Obaj się zgadzają, stawki są pobierane od obu, a zwycięzca bierze bank. Stawka może wynosić 0.

<p align="center"><a href="images/gallery/1.6.0-duels.png"><img src="images/gallery/1.6.0-duels.png" alt="Pojedynki: arena pod kopułą, wieśniak, początek walki, tablica i okno" width="800"></a><br><sub>Pojedynki: arena pod kopułą, wieśniak, początek walki, tablica i okno</sub></p>

Zmieniłeś zdanie? Dopóki nikt nikogo nie uderzył, wieśniak „Wyjście” w arenie lub `/arena leave` odwołuje pojedynek: po 5 sekundach (`leave-seconds`) stawki wrócą do obu, a ruszać się można. Po pierwszym ciosie wyjścia nie ma. Obejrzeć arenę i tablicę samemu: `/duel test` lub luneta w karcie areny.

Czas pojedynku to `max-minutes`: na początku 5, `0` — do zwycięstwa, i tak pisze na tablicy. Jeśli przez `idle-minutes` minut (2) nikt nikogo nie uderzy, jest remis: stawki wracają, arena jest wolna. Ostrzeżenie przychodzi 30 sekund wcześniej. Wszystko w `/ibe editor` → strona 2 → «Pojedynki o stawkę».

**Jak to wygląda**

1. `/duel` otwiera okno z głowami graczy. Kliknij głowę i wybierz jeden z trzech pojedynków; stawkę ustawia się tam samo, `0` — bez stawki. Szybciej: `/duel Steve kasa 5000`.
2. Rywal widzi na czacie przyciski „przyjmij” i „odmów”. Ma 60 sekund. Można też komendą: `/duel accept` lub `/duel deny`.
3. Obaj trafiają na arenę pojedynków, 5 sekund odliczania — i walka.
4. Zwycięzca dostaje pulę, obaj wracają tam, gdzie stali.

| Jak się skończyło | Co ze stawkami |
|---|---|
| Rywala zabił sam uczestnik pojedynku | Dostaje całą pulę minus 5% do skarbca |
| Na arenie są inni gracze | Nie mogą zranić uczestników pojedynku, a oni ich: ani mieczem, ani strzałą, ani miksturą, ani kryształem. Inni walczą między sobą jak zwykle |
| Czas minął (5 minut) | Remis, obie stawki wracają |
| Gracz wyszedł z gry | Przegrał, pula dla rywala |
| Wyrzucenie lub restart serwera | Obie stawki wracają |

**Jak włączyć**

1. Zrób arenę: „Areny PvP i pojedynków” → „Nowa arena pojedynków” — [krok po kroku](#arena-make). Zrób dwie, jeśli pojedynków będzie dużo: na jednej arenie walczy jedna para.
2. „Pojedynki o stawkę” → „Gdzie działa” → zaznacz mapę.
3. Postaw mieszkańca: „Wieśniak: pojedynki”. Niekonieczne, `/duel` działa i tak.

Nie ma areny pojedynków — para walczy na zwykłej arenie PvP wśród innych. Nie chcesz tak? Wyłącz `on-common-arena`.

```yaml
# plugins/IBEconomy/pvp/duels.yml
maps: [anarchy]
currency: ""            # puste — pieniądze mapy, może być rubies
min-stake: 0
max-stake: 100000
tax-percent: 5          # ile idzie do skarbca
modes: {kit: true, money: true, all: true}
kit-reward: 0
kit-reward-per-day: 10
accept-seconds: 60
start-seconds: 5
max-minutes: 5
on-common-arena: true   # nie ma areny pojedynków — na zwykłej
allow-same-ip: false
protect: true           # obcy nie ranią uczestników; false — mogą, a gdy zabiją, stawki wracają
```

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#duels).

<a id="duel-modes"></a>
### Trzy rodzaje pojedynków (1.6.2)

<p align="center"><a href="images/gallery/1.6.2-duel-modes.png"><img src="images/gallery/1.6.2-duel-modes.png" alt="Trzy rodzaje pojedynków i tablica walki" width="800"></a><br><sub>Trzy rodzaje pojedynków i tablica walki</sub></p>

| Pojedynek | Czym walczą | Co traci przegrany |
|---|---|---|
| **Zestawy serwera** | obaj dostają taki sam zestaw; własne rzeczy są chowane i po walce wracają | tylko stawkę |
| **O pieniądze** | własne rzeczy; obaj zachowują ekwipunek | stawkę i to, co zużył w walce: jabłka, mikstury, strzały |
| **O wszystko** | własne rzeczy | stawkę i cały ekwipunek: wypada, a zwycięzca go zbiera |

Wybierz rywala w oknie `/duel`, u wieśniaka od pojedynków albo przez hologram (`/ibholo set <hologram> click duel`), a otworzy się okno z trzema pojedynkami. Komendą szybciej, `Tab` podpowiada każde słowo w języku gracza:

```
/duel Steve                        # wybrać jeden z trzech pojedynków
/duel Steve zestawy miecznik       # zestaw serwera, bez stawki
/duel Steve zestawy miecznik 1000  # ten sam zestaw i po 1000 od każdego
/duel Steve kasa 1000              # własne rzeczy, obaj je zachowują
/duel Steve wszystko 1000          # pieniądze i cały ekwipunek
/duel Steve wszystko 0             # tylko ekwipunek, bez pieniędzy
```

- Słowa `kit`, `money` i `all` działają w każdym języku.
- **Wyjście z gry podczas walki to przegrana.** Zwycięstwo i stawki dostaje rywal. Z zestawami i o pieniądze ekwipunek zostaje u wychodzącego, o wszystko — wypada.
- W pojedynku o wszystko zwycięzca ma 10 sekund (`return-seconds`) na zebranie rzeczy, potem wraca.
- Któryś pojedynek jest zbędny? `/ibe editor` → strona 2 → pojedynki: wyłącz go. Został jeden — okna wyboru nie będzie.
- Przycisk areny zachowujący rzeczy dotyczy zwykłych walk: pojedynek ma własną zasadę.

<a id="duel-kits"></a>
### Zestawy do pojedynków: gotowe i własne (1.6.2)

Gotowych zestawów jest pięć: **Miecznik**, **Topornik** (tarcza i kusza), **Łucznik**, **Mikstury** (siła, szybkość, leczenie) i **Netheryt** (totemy i zaklęte jabłka). Zestaw istnieje tylko podczas walki: nie można go wyrzucić, włożyć do skrzyni ani sprzedać, a po walce znika. Własne rzeczy, doświadczenie i efekty wracają, nawet jeśli serwer padnie w środku walki. W każdym gotowym zestawie są miotane mikstury Siły II, Szybkości II i Odporności na ogień, po 99 w jednym polu, oraz 3 stosy pereł Endera (48).

**Jak zrobić własny zestaw**

1. Ułóż rzeczy w swoim ekwipunku tak, jak mają być w walce: zbroja założona, tarcza lub totem w drugiej ręce, miecz, mikstury i jedzenie na miejscach.
2. `/ibe editor` → strona 2 → pojedynki → „Zestawy do pojedynków”. Kliknij gotowy zestaw albo dodaj nowy.
3. „Zapisz mój ekwipunek jako zestaw” przez **Shift+klik**. Twoje rzeczy zostają u ciebie.
4. Ustaw nazwę, ikonę i, jeśli chcesz, efekty na całą walkę. Uprawnienie robi zestaw tylko dla wybranych, na przykład `group.vip`.
5. Wyzwij znajomego: `/duel Steve zestawy`.

Zmiana gotowego zestawu: „Weź zestaw”, przełóż rzeczy i zapisz ponownie.

**Ilości i przedmioty myszką.** Otwórz kartę zestawu i kliknij książkę z zawartością. Okno pokazuje zestaw według miejsc: u góry zbroja i druga ręka, na dole pasek szybkiego dostępu.

- Kliknięcie przedmiotu: o jeden więcej. PPM: o jeden mniej. Z Shift: po 16. Przy 0 znika z zestawu.
- W jednym polu mieści się do 99 sztuk, mikstury też. Zbroja i broń zawsze pojedynczo.
- Kliknięcie rzeczy we własnym ekwipunku na dole: kopia trafia do zestawu, twoja zostaje u ciebie.

<p align="center"><a href="images/gallery/1.6.2-duel-kit.png"><img src="images/gallery/1.6.2-duel-kit.png" alt="Co jest w zestawie: klik — o jeden więcej, prawy klik — o jeden mniej" width="420"></a><br><sub>Co jest w zestawie: klik — o jeden więcej, prawy klik — o jeden mniej</sub></p>

**Nagroda od serwera** za zwycięstwo z zestawem jest na początku wyłączona. „Nagroda za zwycięstwo z zestawem” ustala kwotę, „Nagród dziennie, najwyżej” to 10, żeby dwaj znajomi nie nabijali pieniędzy.

```yaml
# plugins/IBEconomy/pvp/duel-kits.yml
kits:
  sword:
    name: "{t:dkn-sword}"
    icon: DIAMOND_SWORD
    enabled: true
    permission: ""
    effects: []                 # "speed:1:600"
    items:
      "helmet": {item: DIAMOND_HELMET, enchants: ["protection:2"]}
      "offhand": {item: SHIELD}
      "0": {item: DIAMOND_SWORD, enchants: ["sharpness:3"]}
      "1": {item: GOLDEN_APPLE, amount: 8}
      "2": {item: SPLASH_POTION, potion: STRONG_STRENGTH, amount: 99, max-stack: 99}   # 99 / slot
      "3-5": {item: ENDER_PEARL, amount: 16}
      "6-21": {item: SPLASH_POTION, potion: STRONG_HEALING}
```

---

<a id="combat-mode"></a>
## 66. Tryb walki: `/pvpmode` (1.6.0)

Uderzono gracza — u obu zaczyna się walka na 15 sekund. Póki trwa, nie uciekniesz komendą, a kto wyszedł z gry, ten ginie i traci rzeczy. Każdy nowy cios zaczyna odliczanie od nowa.

**Co się dzieje w walce**

- Komendy nie działają, oprócz wiadomości: `/msg`, `/r`, `/tell`, `/w`, `/pm`. Własne dodaj w „Dozwolone komendy”.
- Teleporty pluginu (spawn, hub, dom, bazy klanów, sklepy) też czekają na koniec walki.
- Latanie się wyłącza. Nad paskiem biegnie czas, na górze widać zdrowie rywala.
- Po zabójstwie walka kończy się od razu, jeśli z nikim innym nie walczyłeś.
- Wyrzucenie i restart serwera to nie ucieczka: gracz nie zginie.

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#combat).

<a id="replace-deluxecombat"></a>
### Zamiana DeluxeCombat

Dopóki na serwerze jest DeluxeCombat, CombatLogX, PvPManager lub podobny plugin, nasz tryb walki milczy i niczego nie rusza. Oba sobie nie przeszkadzają.

1. Wyłącz serwer i usuń plik DeluxeCombat z `plugins`. Folder z ustawieniami może zostać.
2. Włącz serwer. `/ibe editor` → „Następna strona” → „Tryb walki” → „Gdzie działa” → zaznacz mapy, gdzie PvP jest dozwolone.
3. Poproś drugiego gracza i uderz go: nad paskiem powinien ruszyć czas. Spróbuj `/spawn` — nie puści. Sprawdzaj zwykłym graczem, adminowi komendy w walce działają.
4. Wyjdź z gry w trakcie walki i wejdź znowu: zginąłeś, rzeczy leżą na miejscu.

Na arenach PvP pluginu tryb walki działa zawsze, nawet gdy nie zaznaczono żadnej mapy.

### Ustawienia

| Ustawienie | Co to jest |
|---|---|
| `seconds` | ile sekund trwa walka |
| `block-commands` · `allowed-commands` | zakaz komend; które są dozwolone |
| `no-flight` · `no-elytra` | wyłączać latanie; zakazać elytry |
| `action-bar` · `health-bar` | czas nad paskiem; po twoim ciosie przez `hit-seconds` sekund: nick, serca i obrażenia, `Steve ❤❤❤❤❤ (-3.5)` |
| `top-bar` | zdrowie rywala także na pasku u góry; na początku wyłączone, góra jest dla bossa |
| `quit-is-death` | wyszedł w walce — zginął |
| `kill-messages` · `messages` | własne wiadomości o zabójstwie: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `newbie-minutes` | nowicjusza nie biją przez pierwsze 30 minut jego gry; sam zdejmuje ochronę komendą `/pvpmode on`; 0 — wyłączone |
| `cooldowns` | przerwa między zaklętymi jabłkami 20 sekund, między złotymi żadna; w walce z bossem przerwy nie ma (`at-boss`) |
| `toggle.enabled` | gracz sam wyłącza sobie PvP komendą `/pvpmode off`. Wyłączone, potrzebne też uprawnienie `ibeconomy.pvp.toggle` |
| `enchanted-apple-recipe` | przepis na zaklęte złote jabłko: jabłko i 8 bloków złota. W grze go nie ma, więc na początku wyłączone |

`/pvpmode` bez słów pokazuje graczowi, czy jest w walce i ile zostało ochrony nowicjusza.

<a id="trap"></a>
### Pułapka: sześcian z obsydianu: `/trap` (1.6.0)

Przedmiot do walki. Prawy klik i wokół gracza wyrasta zamknięty sześcian z obsydianu: ściany, dach i podłoga. Stoi 10 sekund, nikt nie może go zniszczyć, wysadzić ani przesunąć. Potem znika, a każdy blok wraca na miejsce, nawet jeśli serwer w tym czasie padł. Jedno użycie to jedna pułapka, następna zadziała po 30 sekundach.

**Jak ją zrobić:** na środku odłamek netherytu, nad nim i pod nim bloki diamentu, po lewej i prawej perły Endu, w czterech rogach obsydian. Gracze widzą recepturę po komendzie `/trap`.

```text
[obsidian]     [diamond block]    [obsidian]
[ender pearl]  [netherite scrap]  [ender pearl]
[obsidian]     [diamond block]    [obsidian]
```

1. Włączanie: `/ibe editor` → strona 2 → «Przedmioty bojowe» → «Ustawienia ogólne» → «Gdzie działa» → zaznacz mapę. Na innych mapach nie da się jej zrobić, kupić ani użyć.
2. Jest też w sklepie donacyjnym zaznaczonych map za 50 rubinów. Cenę zmienisz w `/ibe editor` → Menu → Sklep donacyjny. Żeby dać: `/trap give Steve 4`.
3. Własna receptura: «Przedmioty bojowe» → «Pułapka» → «Receptura». Kliknij pole, potem rzecz w swoim ekwipunku. Tam też są czas, odnowienie, rozmiar i blok sześcianu.

Działa w prywatach graczy i wszystko wraca na miejsce. Na arenach PvP i w pojedynkach też działa, trochę dalej od ściany. Nie działa tam, gdzie region WorldGuard zabrania walki (spawn). Skrzyń, łóżek i drzwi nie rusza.

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#trap).

<a id="battle-items"></a>
### Przedmioty bojowe: `/battleitems` (1.6.0)

Zdobywa się je tylko na trzy sposoby: wytworzyć, kupić w sklepie donacyjnym za rubiny albo od graczy na aukcji. Nie ma ich w `/shop`, na giełdzie ani w airdropach. Gracze sprzedają je sobie tylko na aukcji; skup (`/sell`, `/buyer`) nigdy ich nie bierze. Ustawienie — «Sprzedaż tylko na aukcji». Gracze znajdą receptury także bez tej komendy: `/ibmenu` → «Przedmioty bojowe: receptury».

<p align="center"><a href="images/gallery/1.6.0-battle-items.png"><img src="images/gallery/1.6.0-battle-items.png" alt="Przedmioty bojowe: hologram, okno, pułapka i jej przepis, sklep donacyjny" width="800"></a><br><sub>Przedmioty bojowe: hologram, okno, pułapka i jej przepis, sklep donacyjny</sub></p>

| Przedmiot | Co robi | Rogi | Góra i dół | Lewo i prawo | Środek | Rubiny |
|---|---|---|---|---|---|---|
| Dezorientacja | wrogowie w promieniu 10 bloków dostają ślepotę, nudności i osłabienie | amethyst shard | fermented spider eye | diamond | ender eye | 40 |
| Odkrywający pył | wrogowie w promieniu 15 bloków tracą niewidzialność i 15 s widać ich przez ściany | glowstone dust | gold block | diamond | sugar | 30 |
| Boska aura | zdejmuje złe efekty z ciebie i klanowiczów w promieniu 5 bloków, daje regenerację, odporność i szybkość | gold block | ghast tear | diamond | phantom membrane | 60 |
| Ogniste tornado | wrogowie w promieniu 8 bloków płoną 8 s, bloki nie płoną | blaze rod | magma cream | diamond | fire charge | 40 |
| Mrożąca śnieżka | rzuć: wrogowie w promieniu 3 bloków od miejsca upadku stoją 3 s | blue ice | diamond | packed ice | snowball | 45 |
| Talizman Siły | +2 obrażeń, −4 zdrowia | diamond block | netherite ingot | blaze rod | totem of undying | 400 |
| Talizman Tytana | +3 pancerza, +2 twardości pancerza, −10% szybkości | obsidian | netherite ingot | diamond block | totem of undying | 450 |
| Talizman Wiatru | −2 pancerza, +15% szybkości | phantom membrane | netherite ingot | rabbit foot | totem of undying | 350 |
| Sfera Życia | −1 obrażeń, +4 zdrowia | gold block | enchanted golden apple | diamond block | heart of the sea | 500 |
| Sfera Furii | +3 obrażeń, −3 pancerza, +10% szybkości ataku | blaze rod | wither skeleton skull | netherite ingot | heart of the sea | 600 |
| Sfera Otchłani | +2 obrażeń, +2 zdrowia, +2 pancerza, −15% szybkości ataku | echo shard | nether star | netherite ingot | heart of the sea | 900 |

Talizmany i sfery trzyma się w lewej ręce (klawisz F), działają, dopóki tam są; jeden naraz.

1. Włączanie: `/ibe editor` → strona 2 → «Przedmioty bojowe» → «Ustawienia ogólne» → «Gdzie działa» → zaznacz mapę. Pułapka też tam działa.
2. Każdy przedmiot otwiera się tam osobno: receptura pole po polu, czas, promień, efekty, co daje talizman. Zmiana działa też na już rozdane. «Dodaj» tworzy nowy talizman. Ceny: `/ibe editor` → Menu → Sklep donacyjny → battle.

Nie szkodzą klanowiczom, chronionym nowicjuszom ani osobom w cudzym pojedynku. Na arenach PvP i w pojedynkach przedmioty i pułapka działają od razu, nawet gdy arena stoi na innej mapie; aby zabronić, wyłącz «Przedmioty bojowe» w karcie areny. Na spawnie z `pvp: deny` nie działają.

**Jak ich używać**

| Co w ręce | Co nacisnąć |
|---|---|
| Dezorientacja, Odkrywający pył, Boska aura, Ogniste tornado | prawy klik — działa od razu wokół ciebie |
| Mrożąca śnieżka | prawy klik — rzuć |
| Talizmany i sfery | nic: przełóż do lewej ręki (klawisz F), działają, póki tam są |
| Pułapka | prawy klik — kostka wyrośnie wokół ciebie i tych, co są blisko |

**Gdy przedmiotu brak albo nie działa**

| Co widać | Co zrobić |
|---|---|
| W sklepie donacyjnym nie ma przycisku „Przedmioty bojowe” | Mapa niezaznaczona: „Przedmioty bojowe” → „Ustawienia ogólne” → „Gdzie działa”. Sprawdzaj na samej mapie: wspólny hub nie ma własnego sklepu donacyjnego |
| Przycisk jest, ale brakuje jednego przedmiotu | Jest wyłączony: otwórz go w „Przedmioty bojowe” i włącz |
| Przedmiotu nie da się zrobić | Jesteś na innej mapie albo przepis jest wyłączony w jego karcie |
| „Tu nie wolno walczyć” | Region WorldGuard z `pvp: deny`, zwykle spawn. By pozwolić: „Ustawienia ogólne” → tam, gdzie walka jest zakazana |

Pułapkę ustawia się tam samo, jest pierwsza na liście. Mapy zaznaczasz raz dla wszystkich przedmiotów i pułapki. Przycisk „Weź jedną dla siebie” w karcie daje jeden przedmiot do sprawdzenia.

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#battle).

---

<a id="airdrop"></a>
## 67. Wydarzenia: zrzut (1.6.0)

Co dwie godziny z nieba spada skrzynia z rzeczami. Jest osiem rodzajów: zwykły „Airdrop”, „Airdrop bojowy”, „Airdrop ze skarbem”, „Airdrop magiczny” i rzadki „Airdrop legendarny”. A także mistyczna skrzynia trzech poziomów: zwykła, bogata i elitarna. Każdy ma swoją skrzynię i swoje rzeczy, a ten sam nie spada dwa razy z rzędu. Czat podaje współrzędne, nad skrzynią jest promień i licznik. Po 5 minutach się otwiera, a rzeczy bierze ten, kto zdążył. Potem skrzynia znika, a miejsce wygląda jak wcześniej.

<p align="center"><a href="images/gallery/1.6.0-airdrop-trader.png"><img src="images/gallery/1.6.0-airdrop-trader.png" alt="Otwarty zrzut i jego zawartość, tajemny kupiec i jego towary" width="700"></a><br><sub>Otwarty zrzut i jego zawartość, tajemny kupiec i jego towary</sub></p>

Skrzynia nie spada do wody, na cudzy teren prywatny ani do regionu.

**Włączyć w minutę**

1. `/ibe editor` → „Następna strona” → „Zrzut” → „Gdzie działa” → zaznacz mapę.
2. Kliknij rodzaj i włóż rzeczy: klik w rzecz w swoim ekwipunku doda ją do listy z zaklęciami i nazwą. Każda rzecz ma swoją szansę, a różnych rzeczy w skrzyni jest zawsze co najmniej pięć. Tam też zmienisz nazwę, blok skrzyni i częstość; rodzaje można dodawać, kopiować i usuwać. Uruchom wybrany: `/mapevents start airdrop anarchy war`.
3. Naciśnij „Rozpocznij teraz”, żeby zobaczyć go od razu. „Zatrzymaj” usuwa.
4. Dalej przychodzi sam. Okno `/mapevents` pokazuje graczom, co trwa i kiedy następne.

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#airdrop).

<a id="event-schedule"></a>
### Harmonogram: taki sam dla zrzutu, handlarza, zawodów i bossa

Każde wydarzenie ma swoje ustawienia, ale zbudowane są tak samo:

<p align="center"><a href="images/gallery/1.6.0-events.png"><img src="images/gallery/1.6.0-events.png" alt="Wydarzenia: hologram mapy, ustawienia zrzutu, konkursów i tajemnego kupca, pasek konkursu" width="800"></a><br><sub>Wydarzenia: hologram mapy, ustawienia zrzutu, konkursów i tajemnego kupca, pasek konkursu</sub></p>

| Ustawienie | Co to jest |
|---|---|
| `schedule` | przychodzić samo; `false` — tylko przyciskiem admina i komendą |
| `every-minutes` · `spread-minutes` | co ile minut i ile losowo dodać, żeby nikt nie zgadł czasu |
| `min-players` | ilu graczy musi być na mapie; mniej — wydarzenie poczeka |
| `days` · `from` · `to` | dni tygodnia i godziny według czasu serwera; puste — codziennie |
| `worlds` | w których światach mapy (nazwy folderów); puste — zwykły świat dla zrzutu i handlarza, wszystkie światy dla zawodów |

```
/mapevents                              # okno wydarzeń mapy
/mapevents start airdrop anarchy        # zacząć teraz na tej mapie
/mapevents stop airdrop anarchy         # zatrzymać
/ibholo create e1 map-events            # hologram ze wszystkimi wydarzeniami
/ibholo create e2 airdrop               # hologram tylko o zrzucie
/ibtrader create e3 event-keeper        # mieszkaniec, który otwiera okno wydarzeń
```

**Którego wieśniaka postawić.** Zrzut, tajny handlarz, zawody, boss i skrzynia śmierci mają **jednego wspólnego** — „Wieśniak: wydarzenia”. Przycisk jest w ustawieniach każdego wydarzenia, ale stawia tego samego wieśniaka, więc wystarczy jeden na mapę. Pokazuje wydarzenia włączone na tej mapie: co trwa teraz i kiedy następne. Sam zrzut, handlarz i skrzynia pojawiają się bez wieśniaka. Własnych mają tylko arena (wejście i wyjście), pojedynki i kurier.

| Co widać | Co zrobić |
|---|---|
| W oknie brakuje wydarzeń | Nie są zaznaczone na tej mapie: otwórz wydarzenie → „Gdzie działa”. Bossa i skrzynię śmierci włącza się arenami, nie mapami |
| Wydarzenie nie przychodzi samo | Za mało graczy (`min-players`), nie te godziny albo `schedule: false`. Sprawdź od razu: „Rozpocznij teraz” |
| Skrzynia spadła za daleko | Zmniejsz `max-distance` albo zwiększ `open-after-seconds`, żeby gracze zdążyli dojść |
| Zrzut spadł w hubie | Zaznacz w „W jakim świecie (nieobowiązkowe)” zwykły świat mapy |

<a id="event-compass"></a>
### Kompas i teleport dla adminów

**Kompas** to pasek u góry ekranu: strzałka do miejsca, metry i czas. Strzałka przesuwa się, gdy gracz się obraca. Włącza się go i wyłącza osobno dla każdej funkcji:

| Funkcja | Na początku | Co się zmieni |
|---|---|---|
| Zrzut | wyłączony | włącz — cała mapa widzi drogę do skrzyni, nawet przy `tell-place: false` |
| Tajemny kupiec | wyłączony | włącz — nie trzeba go już szukać po wskazówce, strzałka prowadzi prosto do niego |
| Kurier | włączony | wyłącz — zamiast paska gracz dostanie na czacie współrzędne odbiorcy |

**Od 1.6.2 paski wydarzeń u góry ekranu są na początku wyłączone**, także na zaktualizowanych serwerach: kilka wydarzeń naraz zasłaniało ekran. Gracze widzą wydarzenia na czacie, na hologramie wydarzeń, u wieśniaka wydarzeń i w `/mapevents`. Chcesz pasek? Zrzut i tajny handlarz: `compass`; zawody: „Pasek u góry” (`boss-bar` w `events/contests.yml`). Raz włączony, zostaje włączony.

**Gdzie to przełączyć:** `/ibe editor` → następna strona → zrzut (wspólne ustawienia), tajemny kupiec (ustawienia) albo kurier → **„Kompas u góry ekranu”**. Klik — włączony, drugi klik — wyłączony. Działa od razu, nawet gdy skrzynia już spadła. Obok jest kolor paska.

```yaml
# plugins/IBEconomy/events/airdrop.yml · secret-trader.yml · courier.yml
compass: true
bar-color: YELLOW
admin-teleport: true
```

**Teleport dla adminów.** Gdy spada zrzut, przychodzi tajemny kupiec albo pojawia się odbiorca paczki, admini dostają na czacie wiersz z przyciskiem **`[Teleportuj]`**. Gracze go nie widzą.

<p align="center"><a href="images/gallery/1.6.0-teleport.png"><img src="images/gallery/1.6.0-teleport.png" alt="Przycisk teleportu, który widzą tylko admini" width="560"></a><br><sub>Przycisk teleportu, który widzą tylko admini</sub></p>

- Stawia cię na bezpiecznym gruncie około 10 bloków dalej, twarzą do miejsca. Paczka nie zaliczy się więc sama, a ty możesz się rozejrzeć, sprawdzić albo zrobić zdjęcie.
- Jeśli sam niesiesz paczkę, ten przycisk jej nie zabierze. Zwykły teleport — tak.
- To samo komendą: `/mapevents tp airdrop anarchy`, `/mapevents tp trader anarchy`, `/mapevents tp courier Steve`.
- Za dużo wierszy na czacie? Wyłącz **„Przycisk teleportu dla adminów”** w tych samych ustawieniach, osobno dla każdej funkcji.
- Uprawnienie to `ibeconomy.mapevents.admin`; operatorzy je mają.
- Dla bossa i skrzyni śmierci tego przycisku nie ma: są zawsze na arenie.

### Ustawienia zrzutu

| Ustawienie | Co to jest |
|---|---|
| `min-distance` · `max-distance` | jak daleko od spawnu świata spada, w blokach |
| `open-after-seconds` · `stay-minutes` | po jakim czasie się otworzy i jak długo stoi otwarty |
| `tell-place` · `beam` | pisać współrzędne na czacie; promień nad skrzynią. Bez pierwszego gracze będą szukać promienia |
| `compass` · `bar-color` | kompas u góry ekranu i jego kolor. [Szczegóły](#event-compass) |
| `admin-teleport` | przycisk teleportu na czacie dla adminów |
| `items` · `max-items` | w każdym rodzaju: co leży, z jaką szansą, ile różnych rzeczy (`min-items`, `max-items`) |
| `call` | gracz sam wzywa zrzut za rubiny przyciskiem w `/mapevents`. Na początku wyłączone |

| Rodzaj | `weight` | Jak często | Różnych rzeczy |
|---|---|---|---|
| Airdrop | 40 | 31% | 5–9 |
| Airdrop bojowy | 25 | 19% | 5–9 |
| Airdrop ze skarbem | 20 | 15% | 5–9 |
| Airdrop magiczny | 20 | 15% | 5–9 |
| Airdrop legendarny | 6 | 5% | 5–9 |
| Mistyczna skrzynia | 12 | 9% | 5–8 |
| Bogata mistyczna skrzynia | 6 | 5% | 6–9 |
| Elitarna mistyczna skrzynia | 2 | 2% | 7–10 |

Udział liczy się z sumy liczb `weight`: zwiększysz jeden rodzaj, reszta trafi się rzadziej. Niepotrzebny rodzaj wyłącz w jego karcie.

---

<a id="secret-trader"></a>
## 68. Wydarzenia: tajny handlarz (1.6.0)

Co trzy godziny na mapę przychodzi mieszkaniec z rzadkimi rzeczami. Stoi 15 minut, ma mało rzeczy i trzeba go znaleźć: czat podaje tylko przybliżone miejsce.

**Jak włączyć**

1. „Tajemniczy kupiec” → „Ustawienia” → „Gdzie działa” → zaznacz mapę.
2. „Towary”: jest już 8 gotowych towarów. Zmień cenę, walutę i ilość albo dodaj własną rzecz z ekwipunku.
3. Naciśnij „Rozpocznij teraz” i znajdź go.

| Ustawienie | Co to jest |
|---|---|
| `place` | `random` — losowe miejsce, `spots` — jedno z twoich |
| `spots` | twoje miejsca: stań i naciśnij przycisk, ile razy chcesz |
| `hint` | co pisze czat: `exact` — dokładnie, `area` — w przybliżeniu, `none` — nic |
| `compass` · `bar-color` | kompas u góry ekranu i jego kolor. [Szczegóły](#event-compass) |
| `admin-teleport` | przycisk teleportu na czacie dla adminów |
| `stay-minutes` | ile minut stoi |
| `goods-count` | ile różnych towarów bierze ze sobą z całej listy |
| `goods` | `stock` — ile ma w sumie, `per-player` — ile może kupić jeden gracz, `weight` — im więcej, tym częściej się trafia |

```yaml
# plugins/IBEconomy/events/secret-trader.yml
goods:
  totem: {item: TOTEM_OF_UNDYING, price: 15000, currency: "", stock: 3, per-player: 1, weight: 10}
  star:  {item: NETHER_STAR, price: 20, currency: rubies, stock: 1, per-player: 1, weight: 2}
```

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#trader).

---

<a id="contests"></a>
## 69. Wydarzenia: zawody: `/contest` (1.6.0)

Co półtorej godziny wszyscy na mapie rywalizują przez 10 minut. Czas, twój wynik i lidera pokazuje `/contest`. Pierwsze trzy miejsca dostają nagrody; żeby brać udział, wystarczy grać.

| Rodzaj | Za co punkty |
|---|---|
| `fish` | złowione ryby |
| `ore` | wykopana ruda |
| `wood` | ścięte drewno |
| `mobs` | zabite moby |
| `harvest` | zebrane dojrzałe plony |

Bloki postawione ręcznie i moby ze spawnerów się nie liczą.

**Jak włączyć**

1. „Zawody” → „Zawody i plan” → „Ustawienia ogólne” → „Gdzie działa” → zaznacz mapę.
2. Na tej samej liście jest pięć gotowych zawodów. Niepotrzebne wyłącz, czas i nazwę zmień.
3. „Nagrody za trzy miejsca”: pieniądze, rzeczy i komendy za każde miejsce.

Komenda gracza `/contest` pokazuje wynik i pierwszą trójkę. Uruchomić konkretne: `/mapevents start contest anarchy fishing`. Nagrodą może być też komenda:

```yaml
# plugins/IBEconomy/events/contests.yml
prizes:
  1: {money: 5000, currency: "", items: ["DIAMOND:8"], commands: ["ibcase givekey %player% donate 1"]}
```

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#contest).

---

<a id="boss"></a>
## 70. Wydarzenia: boss (1.6.0)

Co cztery godziny wychodzi boss i wszyscy biją go razem. Na górze ekranu jest jego zdrowie i twoje obrażenia. Nagroda jest dzielona: więcej obrażeń — więcej pieniędzy. Pierwsze trzy miejsca dostają jeszcze rzeczy. Bossy wychodzą tylko na arenach PvP, na dowolnej mapie. Boss chodzi po arenie, dopóki nie zginie albo nie minie jego czas, nawet gdy na serwerze nikogo nie ma, i widać go z zewnątrz.

<p align="center"><a href="images/gallery/1.6.0-boss.png"><img src="images/gallery/1.6.0-boss.png" alt="Dwaj bossowie na arenie z pomocnikami, hologram bossa i skrzynia śmierci" width="700"></a><br><sub>Dwaj bossowie na arenie z pomocnikami, hologram bossa i skrzynia śmierci</sub></p>

Gotowych bossów jest pięciu, od słabego do bardzo silnego. Za każdym razem wychodzi **losowy**: nie ten, który był na tej arenie ostatnio, a na różnych arenach naraz — różni. Poziom widać w nazwie i kolorze paska. Każdy ma swoje sztuczki i nagrody, możesz dodać własnych. Boss nie niszczy bloków.

Aktualizacja z 1.6.0 lub 1.6.1? Nowi bossowie dodadzą się sami, a dwaj starzy dostaną nową siłę i pulę. Twoich własnych bossów aktualizacja nie rusza.

**Jak włączyć**

1. Boss wychodzi na arenie PvP. [Zrób ją](#arena-make), a będzie tam przychodził według harmonogramu.
2. Kilka aren? „Boss” → „Bossowie i plan” → „Ustawienia ogólne” → „Na których arenach”: zaznacz jedną, kilka lub „Wszystkie areny PvP”.
3. Naciśnij „Rozpocznij teraz” i sprawdź. Na poziomie pokojowym nie ma mobów, więc bossa też nie będzie.

| Ustawienie | Co to jest |
|---|---|
| `arenas` | na których arenach: `[all]` – na wszystkich, `[pvp-1, pvp-2]` – na tych, puste – nigdzie |
| `tier` · `chance` | poziom i szansa: `common`, `rare`, `epic`, `legendary`, `mythic`; dwa razy większa — dwa razy częściej, `0` — tylko przyciskiem startu |
| `mob` · `health` · `damage` · `speed` · `size` | jaki mob, ile zdrowia, jak bije, jak szybko chodzi i jaki jest duży. [Jak wzmocnić albo osłabić bossa](#boss-strength) |
| `money` | pieniądze dla wszystkich, dzielone według obrażeń |
| `min-damage-percent` | kto zadał mniej niż ten procent, nagrody nie dostanie |
| `start-on` | `all` – na wszystkich zaznaczonych naraz, `random` – za każdym razem na jednej z nich |
| `no-pvp` | póki boss żyje, gracze na arenie się nie biją, żeby walczyć z nim razem; `false` — mogą, jak zawsze |
| `abilities` | sztuczki: pioruny, odrzut, przyciąganie, podpalenie, trucizna, słudzy, szał pod koniec walki; słudzy wychodzą razem z bossem |
| `ability-seconds` | co ile sekund sztuczka |

Hologram `/ibholo create b1 boss` pokazuje zdrowie bossa i najlepszych w obrażeniach, a gdy go nie ma — ile czekać. Komendy: `/mapevents start boss all`, `/mapevents start boss pvp-1`, `/mapevents stop boss all`.

| Boss | Poziom | Zdrowie | Obrażenia | Minuty | Pieniądze dla wszystkich |
|---|---|---|---|---|---|
| Zgniły osiłek | Zwykły | 200 | 10 | 8 | 1000 |
| Królowa pająków | Rzadki | 400 | 15 | 8 | 4000 |
| Wódz z toporem | Epicki | 1000 | 20 | 10 | 10000 |
| Piaskowy olbrzym | Legendarny | 1500 | 30 | 12 | 20000 |
| Król witherów | Mityczny | 2000 | 40 | 12 | 40000 |

<p align="center"><a href="images/gallery/1.6.2-bosses.png"><img src="images/gallery/1.6.2-bosses.png" alt="Pięciu bossów: ranga, zdrowie i obrażenia każdego" width="800"></a><br><sub>Pięciu bossów: ranga, zdrowie i obrażenia każdego</sub></p>

Obrażenia 40 zabijają gracza bez zbroi jednym ciosem; w netherycie z Ochroną IV jeden cios zabiera około 4 serc. Sztuczka bije słabiej niż cios, więc dobrze uzbrojonego gracza nie zabije od razu z daleka.

Nowość w 1.6.2: `leap` skacze i uderza w ziemię, `dash` szarżuje, `freeze` zamraża na 3 sekundy, `blind` oślepia na 4, `heal` leczy się o 5%, `shield` tarcza na 4 sekundy (5 razy mniej obrażeń), `fireballs` kule ognia, `blink` pojawia się za plecami. Każdą włącza się kliknięciem w karcie bossa.

<p align="center"><a href="images/gallery/1.6.2-boss-card.png"><img src="images/gallery/1.6.2-boss-card.png" alt="Karta bossa: wszystko zmienia się myszką" width="420"></a><br><sub>Karta bossa: wszystko zmienia się myszką</sub></p>

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#boss).

<a id="boss-cmi-bar"></a>
### Pasek zdrowia CMI u góry: jak go wyłączyć

Masz CMI na serwerze? Pokazuje u góry własny pasek zdrowia każdego, kogo bijesz: graczy, mobów i bossów. Dlatego przy bossie są dwa paski z tą samą nazwą: nasz i z CMI, z liczbą w nawiasie, jak na obrazku. W pojedynkach i PvP nasz plugin nic u góry nie pokazuje: zdrowie rywala jest nad paskiem szybkiego dostępu i na tablicy.

<p align="center"><img src="images/gallery/1.6.2-two-bars.png" alt="Pasek CMI u góry ekranu" width="640"><br><sub>Pasek CMI u góry ekranu</sub></p>

**Jak go wyłączyć**

1. Otwórz plik `plugins/CMI/config.yml`.
2. Naciśnij Ctrl+F i znajdź `HpBarEnabled`. To sekcja `BossBar`.
3. Zmień `true` na `false` i zapisz.
4. Wpisz na serwerze `/cmi reload`.

```yaml
# plugins/CMI/config.yml
BossBar:
  HpBarEnabled: false
```

Pasek CMI zniknie wszędzie, nasz zostanie. Chcesz zostawić go przy zwykłych mobach? Zostaw `true` i dopisz moby bossów do `HpBarBlackList`: `Zombie`, `Spider`, `Vindicator`, `Husk`, `Wither_skeleton`. W pojedynkach pasek CMI zostanie: ta lista dotyczy tylko mobów.

<a id="boss-prizes"></a>
### Nagrody za bossa: wspólna pula i trzy miejsca

Za bossa są dwie różne nagrody i się sumują:

| Nagroda | Dla kogo | Gdzie zmienić |
|---|---|---|
| **Wspólna pula** | wszyscy, którzy zadali co najmniej 1% obrażeń (`min-damage-percent`). Dzielona według obrażeń | karta bossa → „Pieniądze dla wszystkich, wg obrażeń” |
| **Nagrody za miejsca** | pierwsza trójka w obrażeniach, dodatkowo do ich części | karta bossa → **Nagrody za trzy miejsca** |

**Przykład.** W puli jest 30 000. Zadałeś połowę obrażeń i jesteś pierwszy: dostajesz 15 000 z puli i jeszcze nagrodę za pierwsze miejsce.

**Jak ustawić nagrody za miejsca**

1. `/ibe editor` → **Następna strona** → **Boss** → karta bossa → **Nagrody za trzy miejsca**.
2. Kliknij pierwsze, drugie albo trzecie miejsce.
3. Wypełnij to, czego potrzebujesz, reszta może zostać pusta:

| Przycisk | Co daje |
|---|---|
| **Nagroda: pieniądze** | pieniądze za to miejsce. Shift + klik — wpisz kwotę |
| **Waluta** | w jakiej walucie: mogą być też rubiny. Puste — główna |
| **Nagroda: przedmioty** | klikaj przedmioty w swoim ekwipunku, z zaklęciami i nazwami |
| **Komendy** | wszystko inne: przywilej, klucz do skrzyni, kit. Wykonuje konsola, `%player%` to zwycięzca |
| **Nazwa nagrody** | gdy nagrodą jest komenda, napisz to słowami, na przykład „VIP na 3 dni”: to zobaczą na czacie. Puste — na czacie będzie „bonus” |

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  wither-king:
    prizes:
      1: {money: 10000, currency: "", items: ["NETHERITE_INGOT:2"], commands: ["lp user %player% parent addtemp vip 3d"], text: "VIP na 3 dni"}
      2: {money: 50, currency: rubies, items: ["GOLDEN_APPLE:4"], commands: []}
      3: {money: 2000, currency: "", items: [], commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- Każdy boss ma własne nagrody, gotowy i zrobiony przez ciebie. Puste miejsce nic nie daje; pieniądze z puli i tak przychodzą.
- Aktualizacja ze starszej wersji? Wspólne nagrody trafiły do karty każdego bossa, który nie miał własnych, nic nie zginęło.
- Zwycięzca wyszedł albo jest na innej mapie? Pieniądze przyjdą od razu, przedmioty i komendy poczekają na niego na mapie areny. Brak miejsca w ekwipunku — przedmioty trafią do `/ibmail`.
- Nagrody [konkursów](#contests) ustawia się tak samo: **Konkursy** → **Nagrody za trzy miejsca**.
- Jakie słowa rozumieją komendy i gotowe przykłady: [tutaj](#command-words).

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#contest-prizes).

<a id="boss-strength"></a>
### Jak wzmocnić albo osłabić bossa

Każdy boss ma własne ustawienia i wszystko zmienia się myszką. Bije go 15 osób i pada za szybko? Dodaj mu zdrowia. Nikt nie może go pokonać? Zmniejsz obrażenia.

1. `/ibe editor` → **Następna strona** → **Boss** → **Bossowie i plan**.
2. Kliknij bossa, na przykład Piaskowego olbrzyma.
3. Klikaj przycisk: lewy — więcej, prawy — mniej. **Shift + klik — wpisz własną liczbę na czacie**, przy dużych liczbach tak jest szybciej.
4. Nowe liczby działają od następnego wyjścia bossa. Jest teraz na arenie? Kliknij **Zatrzymaj**, potem **Rozpocznij teraz**.
5. Przesadziłeś? **Cofnij** na dole cofa ostatnią zmianę.

| Przycisk | Co zmienia |
|---|---|
| **Zdrowie** | jak długo trzeba go bić; do 1 000 000 |
| **Obrażenia ciosu** | jak mocno uderza. Umiejętności zabierają mniej więcej połowę. Gdy ma mniej niż 30% zdrowia, bije 1,25 raza mocniej |
| **Szybkość, zombie: 0.23** | jak szybko biega; powyżej 0.35 trudno uciec |
| **Rozmiar, 1 — zwykły** | jak jest duży; imię nad głową podniesie się samo |
| **Umiejętności** | co potrafi: pioruny, odrzuca, przyciąga, podpala, zatruwa, wzywa pomocników, szał pod koniec. Klik — wybierz potrzebne |
| **Umiejętność co, sekund** | im mniejsza liczba, tym częściej ich używa |
| **Sługi: jaki mob** · **Sługi: ile** | kto mu pomaga i ilu ich jest, do 20; 0 — nikt |
| **Minut** | jak długo stoi na arenie. Dodałeś dużo zdrowia — dodaj też minut, inaczej odejdzie żywy |
| **Pieniądze dla wszystkich, wg obrażeń** | nagroda dla wszystkich, dzielona według obrażeń |

**Od czego zacząć.** To przybliżone liczby. Wypróbuj je i dopasuj do swoich graczy:

| Kto jest na arenie | Zdrowie | Obrażenia |
|---|---|---|
| 1–3 graczy, zwykła zbroja | 600–1000 | 9–12 |
| 4–8 graczy | 2000–4000 | 12–18 |
| 10–15 graczy, zaklęty netheryt | 5000–10000 | 25–40 |

Gra zalicza na jednym mobie około dwóch uderzeń na sekundę, bez względu na liczbę graczy. Z dobrymi mieczami 900 zdrowia to więc około pół minuty ciągłych uderzeń, a 6000 to 4–5 minut. W praktyce trwa to dłużej: ludzie odbiegają, leczą się i walczą z pomocnikami.

**Własny boss:** na liście bossów kliknij **Dodaj**, wybierz moba, imię, zdrowie i obrażenia. Żeby wychodził tylko on, u pozostałych wyłącz **Działa**. Przy dodawaniu wpisz nazwę w dowolnym języku: tak będzie nazywał się boss, a wewnętrzną nazwę do pliku plugin zrobi sam. Kolor nazwy to osobny przycisk.

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  sand-giant:
    health: 6000
    damage: 20
    minutes: 20
    minions: {mob: HUSK, count: 6}
```

<a id="death-chest"></a>
### Skrzynia śmierci (1.6.0)

Według harmonogramu na arenie PvP pojawia się skrzynia z odliczaniem. Czas minął — otwiera się, a rzeczy bierze ten, kto zdążył. Brać może tylko ktoś na arenie i wolno się bić przy skrzyni: o to właśnie chodzi.

**Jak włączyć**

1. Zrób [arenę PvP](#arena-make). Bez niej skrzynia nie ma gdzie się pojawić.
2. `/ibe editor` → strona 2 → „Skrzynia śmierci” → „Ustawienia ogólne” → areny: wszystkie albo tylko wybrane.
3. Kliknij rodzaj skrzyni i włóż rzeczy ze swojego ekwipunku, każda ma własną szansę.
4. „Rozpocznij teraz” — i zobacz sam.

| Ustawienie | Co to | Na początku |
|---|---|---|
| `arenas` | na których arenach; puste — nigdzie | `[all]` |
| `start-on` | `random` — na jednej z nich, `all` — na wszystkich naraz | `random` |
| `every-minutes` · `spread-minutes` | co ile minut i ile dodać losowo | `180` · `30` |
| `min-players` | ilu graczy musi być online na mapach tych aren | `2` |
| `open-after-seconds` | po ilu sekundach się otworzy | `120` |
| `stay-minutes` | ile minut stoi otwarta | `5` |

Komendy: `/mapevents start deathchest all`, `/mapevents start deathchest pvp-1`, `/mapevents stop deathchest all`.

**Czym różni się od zrzutu:** zrzut spada w losowym miejscu mapy i trzeba go znaleźć. Skrzynia śmierci stoi na arenie i trzeba o nią walczyć.

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#deathchest).

---

<a id="courier"></a>
## 71. Kurier: `/courier` (1.6.0)

Prosta praca dla nowicjuszy. Gracz bierze paczkę i niesie ją odbiorcy. Im dalej, tym więcej płacą.

<p align="center"><a href="images/gallery/1.6.0-courier.png"><img src="images/gallery/1.6.0-courier.png" alt="Kurier: wieśniak, odbiorca, okno, kompas i zapłata" width="800"></a><br><sub>Kurier: wieśniak, odbiorca, okno, kompas i zapłata</sub></p>

1. Klika mieszkańca-kuriera albo pisze `/courier`. Drugi klik potwierdza.
2. Na górze ekranu strzałka, ile metrów i ile czasu zostało.
3. Dochodzi do odbiorcy, klika go i dostaje pieniądze.

Odbiorca pojawia się sam w losowym miejscu mapy i potem znika. Teleport lub śmierć — paczka przepadła. Domyślnie 5 paczek dziennie.

**Jak włączyć**

1. „Kurier” → „Gdzie działa” → zaznacz mapę.
2. Tam też „Wieśniak kurier”. Wystarczy jeden mieszkaniec na mapę. To samo komendą: `/ibtrader create kurier courier`.

**Kurier w hubie mapy.** Wieśniak może stać i w hubie Anarchii, i na samej Anarchii; oba światy muszą być w jednej grupie `world-groups` w config.yml. Gracz bierze paczkę w hubie, a u góry ekranu widzi, do jakiego świata iść. Gdy tam trafi (portal, dół, `/rtp`), odbiorca pojawia się niedaleko niego i włącza się strzałka. Przez pierwszą minutę teleport w tym świecie nie gubi paczki: odbiorca pojawi się przy nowym miejscu.

| Ustawienie | Co to jest |
|---|---|
| `pay` | `base` płacą zawsze, `per-100-blocks` — za każde 100 bloków, `max` — nigdy więcej niż to |
| `min-distance` · `max-distance` | jak daleko bywa odbiorca |
| `time` | ile jest czasu: `base-seconds` i jeszcze `seconds-per-100-blocks` |
| `worlds` | w których światach pojawia się odbiorca; puste — plugin wybierze sam |
| `per-day` | ile paczek dziennie; 0 — bez limitu |
| `lose-on-teleport` · `lose-on-death` | tracić paczkę przy teleporcie i przy śmierci |
| `compass` · `bar-color` | kompas u góry ekranu i jego kolor. [Szczegóły](#event-compass) |
| `admin-teleport` | przycisk teleportu na czacie dla adminów |

Każdy przycisk i każde ustawienie: [EDITOR](EDITOR.pl.md#courier).

---

<a id="full-backup"></a>
## 72. Pełna kopia zapasowa: `/ibe backup` (1.6.0)

Wcześniej kopiowano tylko salda. Teraz obok nich raz na dobę zapisuje się pełna kopia: cała baza i wszystkie pliki pluginu. To poczta, aukcja, klany, tereny prywatne, skrzynki, zadania, hologramy, mieszkańcy, posągi, areny, topy i ustawienia.

Działa tak samo z MySQL i bez niego. Leży w `plugins/IBEconomy/backups/full-….zip`.

**Jak wszystko przywrócić**

1. Napisz `/ibe backups` i znajdź kopię po dacie.
2. `/ibe restore full-….zip` i potwierdź.
3. Zrestartuj serwer. Wszystko wróci przy starcie, a to, co było wcześniej, zapisze się w `before-restore-….zip`.
4. Zmieniłeś zdanie przed restartem — `/ibe restore cancel`.

```
/ibe backup                                     # zrobić kopię teraz
/ibe backups                                    # lista kopii
/ibe restore full-2026-12-29_03-00-00.zip       # przywrócić wszystko, potem restart
/ibe restore cancel                             # anulować przywracanie
```

> [!WARNING]
> W pełnej kopii są twoje ustawienia z hasłem MySQL i linkami Discord. Nikomu jej nie wysyłaj. Światów i ekwipunków graczy plugin nie kopiuje: do tego potrzebna jest zwykła kopia folderu serwera.

W sieci ze wspólnym MySQL przywracaj kopię, gdy pozostałe serwery są wyłączone.

```yaml
# plugins/IBEconomy/config.yml
backups:
  every-hours: 24
  keep: 7
  full: true            # pełna kopia razem z saldami
  full-keep: 5          # ile takich trzymać
  history-days: 30      # z ilu dni brać historię operacji, 0 — całą
  files-in-mysql: true  # kopia plików w samej bazie MySQL
```

<a id="mysql-files"></a>
### Kopia plików w MySQL (1.6.0)

Przy `storage.type: mysql` plugin sam trzyma w bazie świeżą kopię swoich plików: klany, aukcję, sklepy, handlarzy, hologramy, areny i ustawienia. Leży w tabeli `ibeco_files` i odświeża się co 10 minut, przy wyłączaniu serwera i po `/ibe backup`. Dlatego kopia samej bazy (z hostingu lub phpMyAdmin) wystarczy, żeby przywrócić wszystko.

**Folder pluginu przepadł albo przeniosłeś się na inny serwer**

1. Zainstaluj plugin od nowa, wpisz w `config.yml` tę samą bazę MySQL (w sieci także sekcję `network`) i uruchom serwer. Pieniądze już są na miejscu.
2. `/ibe restore mysql` pokaże kopie: data, liczba plików i gotowa komenda.
3. Wpisz komendę z listy, na przykład `/ibe restore mysql server-1a2b3c`, potwierdź `/ibe confirm` i zrestartuj serwer.
4. Token strony i link Discord wpisz ponownie: w kopii nie ma haseł, tokenów ani webhooków.

- Pieniądze i wszystko, co już jest w bazie, się nie zmienią. Obecne pliki najpierw trafią do `backups/before-restore-files-….zip`.
- Każdy folder pluginu ma własną kopię, więc nowa instalacja nigdy nie nadpisze starej. W sieci nazwa zaczyna się od nazwy serwera.
- Przy SQLite nic nie trzeba robić: `data.db` leży w tym samym folderze pluginu. Kopiuj cały folder przy wyłączonym serwerze albo użyj `/ibe backup`.

---

<a id="v160-lists"></a>
## 73. 1.6.0: komendy, uprawnienia, placeholdery, hologramy i mieszkańcy

**Komendy**

| | | |
|---|---|---|
| `/arena [id]` | okno aren; `/arena pvp-1` — od razu na tę | `ibeconomy.arena` |
| `/arena leave` | wyjść z areny | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` | top wojowników areny | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | to samo co `/arena`: okno aren; `/pvp pvp-1` — od razu na tę, `/pvp leave` — wyjście | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` | pojedynki: okno albo od razu wyzwanie | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | pojedynek z zestawem serwera: własne rzeczy są chowane i wracają | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | pojedynek o pieniądze własnymi rzeczami, obaj zachowują ekwipunek | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | pojedynek o wszystko: stawka i cały ekwipunek przegranego | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` | przyjąć wyzwanie, odmówić | `ibeconomy.duel` |
| `/duel test [arena]` | admin próbuje areny pojedynków sam: punkty i tablica, bez stawek; wyjście: `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` | czy jesteś w walce, ochrona nowicjusza | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` | wyłączyć i włączyć sobie PvP | `ibeconomy.pvp.toggle` |
| `/mapevents` | wydarzenia mapy: co trwa i kiedy następne | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` | uruchomić lub zatrzymać wydarzenie | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` | teleport do miejsca, około 10 bloków od niego | `ibeconomy.mapevents.admin` |
| `/contest` | trwające zawody i twój wynik | `ibeconomy.contest` |
| `/courier` | wziąć paczkę | `ibeconomy.courier` |
| `/battleitems` | lista przedmiotów bojowych i ich receptury | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` | daj przedmiot graczowi | `ibeconomy.battleitems.admin` |
| `/trap` | receptura i jak używać pułapki | `ibeconomy.trap` |
| `/trap give <player> [amount]` | daj pułapkę graczowi | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` | przywrócić pełną kopię; anulować | `ibeconomy.admin` |
| `/ibe restore mysql [nazwa]` | przywrócić pliki z kopii w MySQL; bez nazwy — lista | `ibeconomy.admin` |

**Uprawnienia**

| | | |
|---|---|---|
| `ibeconomy.arena` | wszyscy | areny: wejście, wyjście, top |
| `ibeconomy.arena.bypass` | nikt | wejść na zamkniętą arenę bez wejścia |
| `ibeconomy.duel` | wszyscy | pojedynki o stawkę |
| `ibeconomy.pvp` | wszyscy | `/pvpmode`: walka i ochrona nowicjusza |
| `ibeconomy.pvp.toggle` | nikt | `/pvpmode on` i `/pvpmode off`, potrzebne też `toggle.enabled` |
| `ibeconomy.combat.bypass` | admini | komendy działają też w walce |
| `ibeconomy.mapevents` | wszyscy | okno wydarzeń |
| `ibeconomy.mapevents.admin` | admini | `/mapevents start`, `stop` i `tp`, przycisk teleportu na czacie |
| `ibeconomy.contest` | wszyscy | okno zawodów |
| `ibeconomy.courier` | wszyscy | brać paczki |
| `ibeconomy.battleitems` | wszyscy | wytwarzać, oglądać i używać przedmiotów bojowych |
| `ibeconomy.battleitems.admin` | admini | dawać przedmioty bojowe |
| `ibeconomy.trap` | wszyscy | wytwarzać, oglądać i stawiać pułapkę |
| `ibeconomy.trap.admin` | admini | dawać pułapkę |

**Placeholdery (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_arena%` · `%ibeco_arena_name%` | id areny gracza albo puste; jej nazwa |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` | wojownicy na jego arenie; na arenie z tym id, widać zewsząd |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` | za tę wizytę: zabójstwa, śmierci, seria, zarobek |
| `%ibeco_arena_combat%` | wiersz „w walce” albo „można wyjść” |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` | miejsce w topie tygodnia, zabójstwa razem, lider i jego zabójstwa |
| `%ibeco_arenakills_week%` | własne zabójstwa na arenach: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` | miejsce w topie areny |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` | zabójstwa w pojedynkach: `day`, `week`, `wipe`, `all`; miejsce w topie pojedynków |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` | czy gracz jest w walce (`true`/`false`), ile sekund, z kim |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` | czy gracz jest w pojedynku, rywal, jego zdrowie, stawka, czas |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | rodzaj pojedynku i zestaw |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` | wygrane i przegrane pojedynki |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` | co trwa i kiedy następne; tak samo `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` | zawody: punkty, miejsce, pierwsza trójka |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` | boss: nazwa, zdrowie, pełne zdrowie, twoje obrażenia |
| `%ibeco_boss_tier%` (1.6.2) | poziom bossa |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` | najlepsi w obrażeniach |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` | kurier: metry do odbiorcy, czas, ile paczek jeszcze dziś |

Dla innej mapy dodaj ją na końcu: `%ibeco_boss_next_anarchy%`, `%ibeco_toparena_week_1_name_anarchy%`.

**Hologramy**

```
/ibholo create h1 arena-top            /ibholo create h2 arena-top-day
/ibholo create h3 arena-top-week       /ibholo create h4 arena-top-all
/ibholo create h5 arena-enter          /ibholo create h6 map-events
/ibholo create h7 airdrop              /ibholo create h8 secret-trader
/ibholo create h9 contest              /ibholo create h10 boss
/ibholo create h11 courier             /ibholo create h12 duels-top
```

Własne wiersze w dowolnym hologramie:

```
{stats:arena-week:10}  {stats:duels-week:10}
{event:airdrop}  {event:trader}  {event:contest}  {event:boss}  {event:arena}
{event:contest:top:3}  {event:boss:top:3}
```

**Mieszkańcy i posągi**

```
/ibtrader create n1 arena-keeper       # wejście: okno wszystkich aren
/ibtrader create n2 arena-exit         # wyjście z areny
/ibtrader create n3 duelist            # pojedynki
/ibtrader create n4 event-keeper       # wydarzenia mapy
/ibtrader create n5 courier            # kurier
/ibstatue podium s1 top:kills          # najwięcej zabójstw
/ibstatue podium s2 top:arena          # najlepsi na arenie
/ibstatue podium s3 top:online         # najdłużej w grze
```

**Akcje dla przycisków menu, hologramów i mieszkańców**

```
arena · arena:pvp-1 · arenaleave · duel · mapevents · contest · boss · courier · battleitems · tops:arena · tops:duels
```

Nowe warunki dla zadań, osiągnięć i ścieżki nowicjusza (pole `type`):

```
arena-kill · duel-win · airdrop · contest · boss · courier
```

<!-- /1.5.4 -->
<p align="center"><a href="#contents">↑ Do spisu treści</a> · <a href="CONFIG.pl.md">Poradnik konfiguracji</a> · <a href="README.pl.md">README</a></p>
