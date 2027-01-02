<p align="center"><img src="images/banner.png" alt="IB Economy" width="760"></p>

<h1 align="center">IB Economy — Handbuch</h1>

<p align="center">
<a href="GUIDE.md">English</a> · <a href="GUIDE.ru.md">Русский</a> · <a href="GUIDE.uk.md">Українська</a> · <b>Deutsch</b> · <a href="GUIDE.es.md">Español</a> · <a href="GUIDE.fr.md">Français</a> · <a href="GUIDE.pl.md">Polski</a> · <a href="GUIDE.pt.md">Português</a> · <a href="GUIDE.tr.md">Türkçe</a> · <a href="GUIDE.zh.md">中文</a>
</p>

<p align="center">
Wie jede Funktion arbeitet und wie man sie einrichtet — Schritt für Schritt.<br>
Jede Einstellung mit Standardwert: <a href="CONFIG.de.md"><b>Konfigurationshandbuch</b></a> · Überblick: <a href="README.de.md"><b>README</b></a>
</p>

---

<a id="contents"></a>
## Inhalt

| | | |
|---|---|---|
| **1. [Erste Schritte](#getting-started)** | **6. [Grundstücke per Block](#block-privates)** | **11. [Top, Hologramme, Anzeigen](#tops-and-screens)** |
| [Installation](#installation) · [Wo die Einstellungen liegen](#settings-files) · [Umzug](#moving-in) | **7. [Regionsshop](#region-shop)** | [Top](#top) · [Hologramme](#holograms) · [Begrüßung](#join-greeting) |
| [Wer das Geld verwaltet](#economy-provider) · [Netzwerk](#network) | **8. [Staatskasse und Steuern](#treasury-and-taxes)** | [Öffentliches Top](#public-top) · [Bedrock](#bedrock) · [Platzhalter](#placeholders) |
| **2. [Währungen und Karten](#currencies-and-maps)** | [Staatskasse](#treasury) · [Steuern](#taxes) · [Verlust beim Tod](#death-loss) | **12. [Schutz und Admin-Werkzeuge](#protection-and-admin)** |
| [Währungen](#currencies) · [Karten](#maps) · [Hub und gesperrte Karten](#map-limits) · [Umtausch](#exchange) | **9. [Spiele und Community](#games-and-community)** | [Zweitaccount-Schutz](#alt-protection) · [Rückgängig, Statistik](#undo-and-stats) |
| [Geld zwischen Karten](#map-transfer) · [Saisons](#seasons) | [Kopfgeld](#bounties) · [Lotterie](#lottery) · [Ziele](#server-goals) | [Backups](#backups) · [Updates](#update-check) |
| **3. [Zahlen und Handeln](#paying-and-trading)** | **10. [Shops und Spenden](#shops-and-donations)** | **13. [Discord und Web-Panel](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Schilder](#signs) · [Konten](#shared-accounts) | [Spenden-Shop](#donation-shop) · [Aufladung](#website-top-up) | **14. [Sprachen, Befehle, API](#languages-and-api)** |
| **4. [Bank und Geldwerkzeuge](#bank-and-money-tools)** | [Abos](#subscriptions) | **15. [Händler (NPC)](#traders)** |
| [Bank](#bank) · [Banknoten](#banknotes) · [Kredite](#loans) · [Versicherung](#insurance) | | [Shop](#trader-shop) · [Dorfbewohner-Fenster](#trader-merchant) · [Angestellte](#trader-clerks) |
| **5. [Geld verdienen](#earning-money)** | | **16. [Kisten und Totems](#cases)** |
| [Spielzeit](#playtime-reward) · [Täglich](#daily-reward) · [Mobs und Erz](#mobs-and-ore) | | [Schlüssel](#case-keys) · [Preise](#case-prizes) · [Totems](#totems) |
| [Minen](#mines) · [/sell](#sell) · [Top-Belohnungen](#top-rewards) | | **17. [Casino](#casino)** · [Spiele](#casino-games) · [Limits](#casino-limits) · [Slots](#casino-slots) |
| **18. [Auktion und Post](#auction)** · [Post und Pakete](#mail) | **19. [Aufgaben](#quests)** · **20. [Saisonpass](#season-pass)** | **21. [Wirtschafts-Events](#economy-events)** |
| **22. [Hauptmenü](#main-menu)** · **23. [Eigene Menüs (Ersatz für DeluxeMenus)](#custom-menus)** | **24. [Berufe](#jobs)** · **25. [Booster](#boosters)** | **26. [Top-Statuen](#top-statues)** · **27. [Menü-Gegenstände](#menu-items)** · **28. [Kits: beim Betreten, per Befehl und per Klick](#join-kits)** |
| **29. [Einrichtungsassistent](#setup-wizard)** · **30. [Editor im Spiel](#editor)** | **31. [Kaufgesuche](#orders)** · **32. [Börse und Preisverlauf](#market)** | **33. [Spielerläden: Schaufenster und Suche](#player-shops)** · **34. [Verkaufstruhe und Stab](#sell-chests)** |
| **35. [Kostenpflichtige Befehle](#command-costs)** · **36. [Belohnungen für Stimmen](#votes)** | **37. [Auto-Balance](#auto-balance)** | **38. [Dupe-Suche](#dupe-watch)** |
| **39. [Erfolge](#achievements)** · **40. [Sammlungen](#collections)** | **41. [Server-Aufträge](#contracts)** · **42. [Live-Auktion](#live-auction)** | **43. [Meine Statistik](#my-stats)** · **44. [Geschenke aus dem Donation-Shop](#gifts)** |
| **45. [Kisten per Maus](#case-editor)** · **46. [Einstellungen prüfen](#doctor)** | **47. [Shops aus ShopGUI+ und EconomyShopGUI](#shop-import)** · **48. [Verwaltung über die Website und Discord-Bericht](#web-manage)** | **49. [Geplanter Geld-Wipe](#wipe-schedule)** · **50. [Dateien in Ordnern, Hologramme, Platzhalter](#v151-files)** |
| **51. [Alle Befehle, Rechte und Platzhalter](#all-lists)** | **52. [Spendenmarkt, Top-Kills und Spielzeit, Beschriftungen](#v152)** | **53. [Clans](#clan-system)** |
| **54. [Alle Hologramme und ihre Befehle](#all-holograms)** | **55. [Alle Befehle mit Beispielen](#command-examples)** · **56. [Alle Rechte: wer hat was](#all-permissions)** | **57. [Platzhalter und Tags: wohin damit](#where-placeholders)** |
| **58. [Neu in 1.5.4: Shops, Ränge, Sägewerk, Händler, Lager](#v154)** | **59. [TAB, CMI und LuckPerms: was wohin gehört](#tab-cmi-lp)** | **60. [1.5.4: alle Befehle, Rechte, Platzhalter, Aktionen und Dorfbewohner](#v154-lists)** |
| **61. [Weg für Neue](#newbie-path)** | [Menüs und die Uhr in Slot 9 mit der Maus](#editor-menus) · [Fenster statt Befehle](#windows) · [Spendenshop und Shop für Schutzblöcke mit der Maus](#editor-shops) · [Aufgaben, Jobs, Ränge und Preise mit der Maus](#editor-rewards) | [Mehrere gleiche Hubs: eine Karte kopieren](#editor-copy) · [Einstellungen durchsuchen](#editor-search) · [Größe von Haus, Mine oder Sägewerk ändern](#editor-resize) |
| **62. [Items zwischen Anarchys umziehen](#item-transfer)** | [Beispiel: 4 Anarchys von Anfang bis Ende](#item-transfer-example) · [Die goldene Axt des Plugins: so bekommst du sie](#golden-axe) | |
| **63. [Neu in 1.6.0: womit man anfängt](#v160)** | [Zuerst die Karten markieren](#work-maps) · [Editor, Seite 2](#editor-page-2) · [Eigenes Aussehen der neuen Fenster](#window-looks) | **73. [1.6.0: Befehle, Rechte, Platzhalter, Hologramme und Dorfbewohner](#v160-lists)** |
| **64. [PvP-Arenen](#pvp-arena)** | [Eine Arena in einer Minute](#arena-make) · [Alle Knöpfe einer Arena](#arena-settings) · [Die Tafel der Arena und TAB](#arena-board) · [Top, Hologramme und Statuen](#arena-tops) | **65. [Duelle um einen Einsatz](#duels)** · [Drei Duelle](#duel-modes) · [Duell-Kits](#duel-kits) |
| **66. [Kampfmodus](#combat-mode)** | [DeluxeCombat ersetzen](#replace-deluxecombat) | **72. [Volle Sicherung](#full-backup)** |
| **67. [Ereignisse: Airdrop](#airdrop)** · **68. [Ereignisse: geheimer Händler](#secret-trader)** | **69. [Ereignisse: Wettbewerbe](#contests)** · **70. [Ereignisse: Boss](#boss)** · [Der Zeitplan: gleich für Airdrop, Händler, Wettbewerbe und Boss](#event-schedule) | **71. [Kurier](#courier)** |

> [!TIP]
> Jede Funktion wird in `config.yml` ein- und ausgeschaltet (`enabled: true/false`). Seit 1.6.1 liegen die Einstellungen der großen Funktionen in eigenen Dateien: [was wo liegt](#settings-files). Wert ändern, dann `/ibe reload`. Eine ausgeschaltete Funktion registriert keine Befehle.

---

<a id="getting-started"></a>
## 1. Erste Schritte

<a id="installation"></a>
### Installation

1. `IBEconomy-<Version>.jar` in `plugins/` legen.
2. **Vault** oder **VaultUnlocked** installieren, wenn deine Shops und Jobs Vault nutzen (fast alle tun das).
3. Server starten — `plugins/IBEconomy/` mit `config.yml`, `currencies/` und `lang/` erscheint.
4. Karten in `world-groups` und die Sprache in `language` setzen, dann `/ibe reload`.

> [!NOTE]
> Ein anderes Economy-Plugin installiert (CMI, EssentialsX, EasyEco)? Lies zuerst [Wer das Geld verwaltet](#economy-provider).

<a id="settings-files"></a>
### Wo die Einstellungen liegen

Seit 1.6.1 ist `config.yml` nur noch etwa ein Drittel so lang. Darin stehen allgemeine Einstellungen, kleine Funktionen und die Schalter. Jede große Funktion hat eine eigene Datei in einem Ordner:

| Ordner | Was dort liegt |
|---|---|
| `economy/` | Bank, Kredite, Festgeld, Serverkasse und Steuern, Geld zwischen Karten, bezahlte Befehle, Verdienst |
| `shops/` | `/sell`, Börse, Auktion, Spendenmarkt, Kaufgesuche, Schilder, Händler, Preise und Waren |
| `game/` | Berufe, Aufgaben, Season-Pass, tägliche Belohnung, Booster, Minen, Casino, Votes, Kits |
| `land/` | Schutzblöcke und Häuser |
| `interface/` | Aussehen der Menüs, Tasten von `/ibmenu`, Menü-Items |
| `holograms/` | Hologramme, Toplisten, Statuen, Top-Preise |
| `cases/` | Kisten |
| `clans/` | Clans |
| `admin/` | Web-Panel, Dupe-Wache, geplanter Wipe, Begrüßung, Befehlsnamen |

Die ganze Liste, Datei für Datei: [Einstellungsreferenz](CONFIG.de.md#config-files). Dieselbe Liste liegt neben dem Plugin in `FILES.txt`.

**Beispiel: Bankzinsen ändern**

1. Öffne `plugins/IBEconomy/config.yml` und suche `bank:`. Darüber steht nach dem Pfeil der Pfad: `→ economy/bank.yml`.
2. `enabled: true` oder `false` direkt dort schaltet die Bank ein oder aus.
3. Alles andere steht in `plugins/IBEconomy/economy/bank.yml`. Zahl ändern und Datei speichern.
4. `/ibe reload` eingeben.

**Ganz ohne Dateien:** `/ibe editor` ändert dieselben Einstellungen mit der Maus, `/ibe search bank` findet eine Einstellung und nennt ihre Datei.

- **Update von einer älteren Version?** Nichts zu tun: Beim ersten Start verteilt das Plugin deine Einstellungen selbst auf die Dateien. Alle deine Werte bleiben. Die alte Datei bleibt vollständig in `backups/config/`.
- **Gewohnt, alles in `config.yml` zu schreiben?** Das geht weiterhin: Eine dort geschriebene Einstellung hat Vorrang und zieht bei der nächsten Änderung oder beim nächsten Start in ihre Datei um.
- **Zurück zu 1.6.0?** Server stoppen, die neueste `config-v53-<Datum>.yml` aus `backups/config/` nehmen und anstelle von `config.yml` ablegen. Version 1.6.0 liest die neuen Dateien nicht.

<a id="moving-in"></a>
### Umzug von einem anderen Plugin

1. IB Economy neben dem alten Plugin installieren und den Server starten.
2. Einen Import-Befehl ausführen:

| Befehl | Übernimmt Guthaben von |
|---|---|
| `/ibe import cmi` · `xconomy` · `tne` | CMI, XConomy, TheNewEconomy — direkt aus ihrer SQLite-Datenbank |
| `/ibe import easyeco` | EasyEco samt seinen Karten |
| `/ibe import essentials` | EssentialsX `userdata` |
| `/ibe import playerpoints rubies` | PlayerPoints in die Währung rubies |
| `/ibe import vault <plugin>` | jede in Vault registrierte Economy (auch wenn das alte Plugin Geld in MySQL hält) |

3. Vorschau prüfen und innerhalb von 30 Sekunden mit `/ibe confirm` bestätigen. Währung und Karte sind möglich: `/ibe import cmi dollars survival`.
4. Altes Plugin entfernen (oder seine Economy ausschalten) und neu starten.

<a id="economy-provider"></a>
### Wer das Geld verwaltet

Eine Einstellung, `economy-provider`, entscheidet, wer die **Hauptwährung** verwaltet:

| Wert | Was passiert |
|---|---|
| `ibeconomy` | IB Economy verwaltet das Geld, registriert sich in Vault und übernimmt `/balance`, `/pay`, `/baltop`. **Empfohlen.** |
| `CMI`, `Essentials`, `XConomy`... | Dieses Plugin verwaltet die Hauptwährung. IB Economy arbeitet über Vault damit, registriert kein eigenes `/balance` und `/pay` und bietet trotzdem Zusatzwährungen, Bank, Banknoten, Belohnungen und Platzhalter. |
| `auto` | Ein anderes Economy-Plugin, falls gefunden, sonst IB Economy. |

<a id="network"></a>
### Servernetzwerk (BungeeCord, Velocity)

Ein einzelner Server braucht hier nichts. Liegen deine Karten auf verschiedenen Servern (Hub auf einem, Anarchie auf dem anderen), können Geld, Auktion, `/ibmail`, Kaufaufträge, Verträge, Live-Auktion, Marktpreise, Geschenke und Preise über eine MySQL-Datenbank gemeinsam sein. Aus dem Hub sehen die Spieler Auktion und Verträge jeder Karte, kaufen und bieten; der Gegenstand wartet auf seiner Karte.

**[Die ausführliche Netzwerk-Anleitung, Schritt für Schritt](NETWORK.de.md)**: woher MySQL kommt, was auf jedem Server steht (fertige Beispiele für Hub, Anarchie und Survival), wie alte Daten umziehen, wie du prüfst und was Fehler bedeuten.

Prüfen im Spiel: `/ibe network` zeigt alle Server, `/ibe doctor` findet Fehler. → [CONFIG](CONFIG.de.md#basics)

---

<a id="currencies-and-maps"></a>
## 2. Währungen und Karten

<a id="currencies"></a>
### Währungen

Jede Datei in `currencies/` ist eine Währung; der Dateiname ist ihre ID (`dollars`, `rubies`). Datei kopieren, um eine Währung hinzuzufügen — Spendenwährung, Token, Edelsteine.

<details>
<summary><b>Beispiel: currencies/rubies.yml</b></summary>

```yaml
name: "Ruby"
name-plural: "Rubies"
symbol: "R"
format: "{amount} {symbol}"
decimals: 0
per-world-group: false     # ein Guthaben für den ganzen Server
starting-balance: 0
max-balance: -1            # -1 = keine Grenze
pay: {enabled: true, tax-percent: 0, minimum: 1, cooldown-seconds: 5}
protected-from-wipes: true # ein Wipe braucht --force
command: {name: rubies, aliases: [ruby]}
```
</details>

- Genau eine Währung hat `primary: true` — Vault, Shops und Jobs nutzen sie.
- `per-world-group: true` — eigenes Guthaben auf jeder Karte; `false` — eines für den ganzen Server.
- Admins: `/rubies give|take|set <Spieler> <Betrag>` — jede Währung kann einen eigenen Befehl haben. → [Alle Währungseinstellungen](CONFIG.de.md#currency-files)

<a id="maps"></a>
### Karten

Welten werden zu Karten gruppiert. Jede Karte hat ihr eigenes Guthaben und ihren eigenen Namen:

```yaml
world-groups:
  survival_group: [survival, survival_nether, survival_the_end]
  anarchy_group: [anarchy, anarchy_nether, anarchy_the_end]
group-names:
  survival_group: "Survival"
  anarchy_group:          # ein Name pro Sprache
    en: "Anarchy"
    de: "Anarchie"
```

- Spieler sehen `group-names` im Chat, in Menüs, auf Banknoten und in Platzhaltern. Jederzeit änderbar.
- Nicht aufgeführte Welten gehören zur Karte `default`.
- **Eine Gruppen-ID** (`survival_group`) **nicht umbenennen**, sobald Geld darauf liegt — das Geld wird unter dieser ID gespeichert.

> [!IMPORTANT]
> **Geld bleibt auf seiner Karte.** `/pay`, Zahlungsanfragen, Bank und gemeinsame Konten arbeiten auf derselben Karte, und eine Banknote ist nur auf der Karte einlösbar, auf der sie geschrieben wurde. In der Anarchie verdientes Geld lässt sich im Survival nicht ausgeben.

<a id="several-anarchies"></a>
### Mehrere Anarchien: eigenes Geld auf jeder oder gemeinsames

Große Server öffnen Anarchie 1, 2 und 3, um Spieler zu verteilen. Die Regel ist einfach: **Eine Zeile in `world-groups` ist eine Karte mit eigenem Geld.** Links steht der Name der Karte, in den Klammern ihre Welten.

**Eigenes Geld auf jeder Anarchie: jede in einer eigenen Zeile**

```yaml
world-groups:
  anarchy1: [anarchy1, anarchy1_nether, anarchy1_the_end]
  anarchy2: [anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

**Gemeinsames Geld für alle Anarchien: alle Welten in einer Zeile**

```yaml
world-groups:
  anarchy: [anarchy1, anarchy1_nether, anarchy1_the_end, anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

| | Getrennte Zeilen | Eine Zeile |
|---|---|---|
| Geld des Spielers | auf jeder eigenes | gemeinsam |
| Bank, Lager und Zuhause des Clans | auf jeder eigenes | gemeinsam |
| Clan-Basis | eine auf jeder | eine für alle |
| Raids, Kriege und Punkte in `clans/clans.yml` | `anarchy1`, `anarchy2` werden am Wort `anarchy` erkannt | `anarchy` genügt |

Heißen die Karten `anarchy`, `anarchy2`, `anarchy3` (die erste ohne Nummer), trage sie selbst in `clans/clans.yml` ein, denn der genaue Name geht vor:

```yaml
base:
  raid-maps: [anarchy, anarchy2, anarchy3]
wars:
  maps: [anarchy, anarchy2, anarchy3]
points:
  maps: [anarchy, anarchy2, anarchy3]
```

Danach `/ibe reload`. Entscheide das, bevor Spieler kommen: Geld von getrennten Karten wird beim Zusammenlegen nicht addiert, und eine umbenannte Karte beginnt mit leeren Konten. Für Clans gibt es keine eigene Einstellung: Sie folgen `world-groups`. Währungen mit `per-world-group: false` (Rubine) gelten ohnehin für den ganzen Server.

**Items von einer Anarchy zur anderen (1.5.8).** Spieler können sie bei einem Dorfbewohner für Rubine umziehen: [Items umziehen](#item-transfer) · [Beispiel: 4 Anarchys von Anfang bis Ende](#item-transfer-example).

<a id="map-limits"></a>
### Hub und gesperrte Karten: was wo funktioniert

Was auf einer Karte funktioniert, entscheiden zwei Arten von Einstellungen. In beiden kann eine Karte als Gruppe (`survival_group`), kurz (`survival`) oder als Weltname stehen.

**1. `no-income-maps` — eine Einstellung für das ganze Plugin** (oben in `config.yml`, standardmäßig `[hub]`). Auf diesen Karten lässt sich Kartengeld (Dollar) auf keine Weise verdienen: `/sell` und sell all, Verkaufsschilder, Händler ohne eigene Karte, Mobs und Erz, Umtausch in Dollar, Kredite, Einlösen von Schecks, Dollar-Promocodes, die Bank und Festgeldanlagen. Rubine und andere serverweite Währungen sind nicht betroffen.

**2. `disabled-maps` — im Abschnitt jeder Funktion.** Entscheidet, ob sich die Funktion selbst auf einer Karte öffnet:

| Funktion | Einstellung | Standard | Auf einer Karte aus der Liste |
|---|---|---|---|
| Auktionshaus | `auction.disabled-maps` | `[hub]` | das Auktionshaus öffnet sich nicht, der Spieler bekommt Kartenknöpfe im Chat; die Post öffnet sich, Gegenstände werden auf ihrer Karte abgeholt |
| Quests | `quests.disabled-maps` | `[hub]` | Quests zählen nicht; `/quests` bietet Kartenknöpfe |
| Season Pass | `pass.disabled-maps` | `[hub]` | kein eigener Pass; Kartenknöpfe (bei `mode: server` wählt der Spieler, wohin das Geld geht) |
| Casino | `casino.disabled-maps` | `[hub]` | niemand kann um das Geld dieser Karte spielen |
| Kisten | `cases.disabled-maps` | `[hub]` | Kisten funktionieren für diese Karte nicht; eine mit Karte gesetzte Kiste (`/ibcase create <id> <kiste> <karte>`) zahlt auf diese Karte |
| Spenden-Shop | `donation-shop.disabled-maps` | `[hub]` | kein eigener Shop: Der Spieler wählt zuerst die Karte, auf die der Kauf kommt |
| Spielzeit-Belohnung | `playtime-rewards.disabled-maps` | `[hub]` | Spielzeit zählt nicht |
| Kopfgeld | `bounty.disabled-maps` | `[hub]` | Kopfgelder können nicht gesetzt werden |
| Tägliche Belohnung | `daily.disabled-maps` | `[]` | funktioniert: im Hub wählt der Spieler die Karte über Chatknöpfe; Karten aus der Liste erscheinen nie in den Knöpfen |
| /sell | `sell.disabled-maps` | `[]` | im Hub sperrt `no-income-maps` den Verkauf ohnehin |
| Mobs und Erz | `earnings.disabled-maps` | `[survival]` | andere Bedeutung: Mobs und Erz zahlen auf dieser Karte nie (eine normale Karte ohne dieses Einkommen) |
| Einkommensteuer | `income-tax.disabled-maps` | `[]` | keine Einkommensteuer |

**Warum zwei Einstellungen.** `no-income-maps` ist ein Sicherheitsnetz: was auch passiert, im Hub entstehen keine Dollar. `disabled-maps` dient dem Komfort und wird pro Funktion gesetzt, weil Karten verschieden sind: auf Survival zahlen Mobs vielleicht nichts, während das Auktionshaus offen bleibt; der Spenden-Shop kann im Hub offen sein, das Casino nicht.

**Wenn Ihr Hub oder Lobby anders heißt** (zum Beispiel `lobby`):

1. `no-income-maps: [lobby]` — dort wird kein Geld verdient.
2. In jeder Funktion, die dort gesperrt sein soll, `hub` in `disabled-maps` durch `lobby` ersetzen: `auction`, `quests`, `pass`, `casino`, `cases`, `donation-shop`, `playtime-rewards`, `bounty`.
3. `/ibe reload`.

> [!IMPORTANT]
> Wenn Sie nur Schritt 1 machen, öffnen sich Auktionshaus, Quests, Pass und Casino in der Lobby trotzdem. Geld gibt es dort keins, aber Spieler sehen Menüs und Quests, die dort nicht zählen.

<a id="exchange"></a>
### Währungsumtausch

`/exchange rubies dollars 5` zu deinen Kursen, nur in erlaubten Richtungen:

```yaml
exchange:
  fee-percent: 0
  rates:
    rubies-dollars: 100   # 1 Rubin = 100 Dollar, nur in diese Richtung
```

Keinen Umtausch in beide Richtungen zwischen einer Pro-Karte- und einer serverweiten Währung erlauben, sonst wandert Geld darüber zwischen Karten.

<p align="center"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="420"></a><br><sub>/exchange — Umtauschkurse</sub></p>

<a id="map-transfer"></a>
### Geld zwischen Karten

Spieler bringen ihr **eigenes** Geld über erlaubte Routen auf eine andere Karte. Die Gebühr geht in die Staatskasse.

| Befehl | Was er tut |
|---|---|
| `/mapmoney` | zeigt die Routen |
| `/mapmoney survival 5000` | von der aktuellen Karte nach Survival |
| `/mapmoney anarchy virus 5000` | von jeder Karte |

```yaml
# plugins/IBEconomy/economy/map-transfer.yml
map-transfer:
  no-return: true     # nach Anarchie → Survival nie Survival → Anarchie
  once: false         # true = jede Route nur einmal
  min: 100
  daily-limit: 0
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" = jede Karte
```

Keine Route — keine Überweisung. → [Einstellungen](CONFIG.de.md#seasons-maps-realty)

<a id="seasons"></a>
### Saisons und Ruhmeshalle

Ein Karten-Wipe ist ein Befehl: `/ibe reset dollars anarchy 0` (oder `all` für alle Karten). Vor dem Wipe:

- sichert das Plugin **alle** Guthaben in `backups/` (`/ibe restore <Datei>` holt sie zurück);
- speichert es das Top der Karte als Saison — Saison 1, 2, 3...

Alte Tops: `/halloffame anarchy`, `/halloffame anarchy 2`, `/baltop anarchy season 1`. Auf dem Scoreboard: `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%`.

---

<a id="paying-and-trading"></a>
## 3. Zahlen und Handeln

<a id="pay"></a>
### /pay, Anfragen und Kopf-Menü

- `/pay <Spieler> <Betrag> [Währung]`; `/pay * <Betrag>` — an alle online.
- Beträge ab `pay.confirm-above` (10 000) brauchen einen Klick im Bestätigungsmenü.
- `/pay` **ohne Argumente** öffnet die Köpfe der Online-Spieler → Betrags-Buttons oder „Anderer Betrag" → Bestätigung. Ein Button wechselt die Währung.
- `/payrequest <Spieler> <Betrag>` — Geld anfordern mit **Bezahlen / Ablehnen**-Buttons. `/paytoggle` — eingehende Zahlungen sperren.
- Beim Beitritt sieht der Spieler, wie viel Geld in seiner Abwesenheit kam.
- Tägliches `/pay`-Limit pro Währung: `pay-limit` (standardmäßig an).

<p align="center">
<a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="380"></a>
<a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="380"></a><br>
<sub>Bestätigung einer großen Überweisung · /history</sub>
</p>

<a id="trade"></a>
### Sicheres /trade

1. `/trade <Spieler>` sendet eine Anfrage mit **[Annehmen] / [Ablehnen]**-Buttons (60 Sekunden).
2. Im gemeinsamen Fenster hat jeder eine Hälfte: Klick auf ein Item im Inventar legt es hinein, Klick in der eigenen Hälfte nimmt es zurück. Geld — die `+Betrag`-Buttons oder ein eigener Betrag.
3. Die rote/grüne Wolle ist deine Bestätigung; jede Änderung setzt beide zurück.
4. Der Handel läuft nur, wenn **beide** bestätigen. Fenster schließen, Server verlassen oder Serverstopp gibt jedem seine Items zurück.

Geld wird beim Handel erneut geprüft; es gelten dieselben Schutzmechanismen wie bei `/pay`. `trade.max-distance: 32` (`0` — überall auf derselben Karte).

`trade.same-map: true` — beide Spieler müssen auf derselben Karte sein. Wechselt einer die Karte, wird der Handel abgebrochen und die Gegenstände kommen auf ihrer Karte zurück.

<p align="center"><a href="images/gallery/1.1.2-trade.png"><img src="images/gallery/1.1.2-trade.png" width="620"></a><br><sub>Anfrage mit Buttons, beide Fensterhälften, beide bestätigen</sub></p>

<a id="signs"></a>
### Shop-Schilder

Geschrieben wie bei EssentialsX:

```text
[Buy]      [Sell]     [Trade]        [SellAll]   <- Zeile 1
1          16         4                          <- Menge
diamond    wheat      hand                       <- Item-ID oder hand = Item in der Hand
100        5          B 100 : S 60               <- Preis
```

| Schild | Wer erstellt es | Was es tut |
|---|---|---|
| `[Buy]` / `[Sell]` | Admins (`ibeconomy.sign.create.buy` / `.sell`) | vom Server kaufen / an den Server verkaufen, ohne Kiste |
| `[Trade]` | Spieler | ein Shop auf einer Kiste oder einem Fass: Rechtsklick kauft, Linksklick verkauft; der Besitzer bekommt oder zahlt das Geld |
| `[SellAll]` | Admins (`ibeconomy.sign.create.sellall`) | verkauft das ganze Inventar zu `shops/prices.yml`-Preisen; Zeile 2 leer = alles, oder ein Item. Funktioniert auch mit ausgeschaltetem `/sell` |

- Nach dem Preis kann eine Währung stehen: `100 rubies`.
- Der Besitzer sieht den Bestand per Klick und baut das Schild mit **Shift + Linksklick** ab.
- Schilder sind gewachst; andere können eine Shop-Kiste nicht öffnen, abbauen, sprengen oder per Trichter leeren.

<p align="center"><a href="images/gallery/1.1.2-signs.png"><img src="images/gallery/1.1.2-signs.png" width="620"></a><br><sub>[Buy]-Serverschild · [Trade]-Spielershop auf einer Kiste</sub></p>

<a id="shared-accounts"></a>
### Gemeinsame Konten und Clanbanken

- `/account create <Name>`, `add <Spieler>`, `deposit`, `withdraw` — ein Konto für Clan, Stadt oder Team mit Besitzer und Mitgliedern (bis `shared-accounts.max-per-player` pro Besitzer).
- `/clanbank` — eine Clan- oder Stadtbank für **jedes** Clan-Plugin über PlaceholderAPI. SimpleClans: `%simpleclans_clan_tag%` / `%simpleclans_is_leader%`; Towny: `%townyadvanced_town%` / `%townyadvanced_is_mayor%`. Nur Anführer heben ab; optional eine regelmäßige Clansteuer.

<p align="center"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="420"></a><br><sub>/account — gemeinsame Konten</sub></p>

---

<a id="bank-and-money-tools"></a>
## 4. Bank und Geldwerkzeuge

<a id="windows"></a>
### Fenster statt Befehle (1.5.7)

Früher antworteten manche Befehle im Chat: „jetzt diesen Befehl eingeben“. Jetzt öffnet ein Befehl ohne Zusätze ein Fenster, und alles wird angeklickt. Die Befehle selbst bleiben: Wer lieber tippt, tippt wie bisher.

| Befehl | Im Fenster | Dasselbe im Chat |
|---|---|---|
| `/termdeposit` | Laufzeiten und eigene Anlagen, Betrag, früher holen | `/termdeposit open week 5000` · `/termdeposit list` |
| `/exchange` | Währungen und Betrag wählen, sehen, was herauskommt | `/exchange rubies dollars 5` |
| `/loan` | Kredit nehmen, zurückzahlen | `/loan take 1000` · `/loan repay all` |
| `/lend` | einem Spieler leihen, annehmen, zurückzahlen | `/lend Steve 1000 10 7` · `/lend repay` |
| `/lottery` | der Gewinn, 1, 5 oder 10 Lose kaufen | `/lottery buy 5` · `/lottery info` |
| `/insurance` | der Preis für jede Zahl von Tagen | `/insurance buy 7` |
| `/account` | Konten, Mitglieder, einzahlen, abheben | `/account create fam` · `/account deposit fam 100` |
| `/goal` | etwas geben; Admins erstellen, leeren und löschen Ziele hier | `/goal give goal1 500` · `/goal create arena 50000 Arena` |
| `/bounty` | der Knopf „Kopfgeld aussetzen“: Kopf → Betrag | `/bounty set Steve 500` |
| `/referral` | angeben, wer dich eingeladen hat, Belohnungen sehen | `/referral Steve` |
| `/mapmoney` | von wo, wohin und was ankommt | `/mapmoney virus old 500` |
| `/halloffame` · `/toprewards` | frühere Saisons; Preise und die Restzeit | `/halloffame survival 2` |
| `/coins` · `/withdraw` | Geld in Münzen oder einen Geldschein verwandeln und zurück | `/coins withdraw 500` · `/withdraw 500` |
| `/payrequest` · `/trade` | den Spieler per Klick auf den Kopf wählen | `/payrequest Steve 100` · `/trade Steve` |
| `/privat` | eigene Grundstücke: nach Hause, Freunde, Block kaufen | `/privat add Steve` · `/privat help` |
| `/topkills` · `/toponline` | die Bestenliste mit Zeiträumen und Karten | `/topkills week server` |
| `/treasury` · `/eco` | für Admins: aus der Kasse auszahlen, Spieler und ihr Geld | `/treasury give Steve 500` · `/eco give Steve 500` |
| `/promo` | fragt im Chat nach dem Code | `/promo NEWYEAR` |

<p align="center"><a href="images/gallery/1.5.7-windows.png"><img src="images/gallery/1.5.7-windows.png" alt="Fenster: Serverziele, Freunde einladen, Geld zwischen Karten, Staatskasse, meine Grundstücke" width="700"></a><br><sub>Fenster: Serverziele, Freunde einladen, Geld zwischen Karten, Staatskasse, meine Grundstücke</sub></p>

**So wählst du den Betrag.** Es gibt fertige Beträge: das Minimum, ein Viertel, die Hälfte und alles. Ein anderer: „Eigener Betrag“, die Zahl in den Chat schreiben. `-` bricht ab. Der Spieler ist offline und nicht in der Liste: „Namen schreiben“.

- **Die Karte** wählt man weiter mit Knöpfen im Chat, wie bei `/daily` und `/exchange` aus dem Hub: das geht dort schneller.
- **Knöpfe für deine Menüs.** `/ibe editor` → „Menüs“ → ein Knopf → „Jeder Klick“: neu sind `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade` und `privats` (meine Grundstücke).
- **Freunde im Grundstück** fügt man auch per Klick hinzu: `/privat` → Rechtsklick auf das Grundstück, oder „Mitglieder“ im Menü des Grundstücks.
- **Keine Fenster gewünscht?** `menu.windows: false` in `interface/menu.yml`, dann `/ibe reload`: Die Antworten kommen wieder im Chat.

<a id="bank-or-deposit"></a>
### Bank oder Festgeld?

| | Bank `/bank` | Festgeld `/termdeposit` |
|---|---|---|
| Wofür | aufbewahren: beim Tod geht nichts verloren | mehr verdienen |
| Zurückholen | jederzeit | am Ende; früher geht, aber ohne Bonus |
| Zinsen | klein, jede Stunde, solange der Spieler online und nicht AFK ist | groß, einmal am Ende: +3 % pro Woche, +15 % pro Monat |
| Wie viel passt | nach Bankstufe: 10.000 · 50.000 · 250.000 | Woche: bis 100.000, Monat: bis 500.000; drei Anlagen zugleich |

Das Bankfenster zeigt die Zinsen und die nächste Auszahlung. **Eine volle Bank bringt nichts**: Für Zinsen ist kein Platz, also ausbauen oder etwas abheben. Die Uhr unten rechts führt zum Festgeld.

<a id="bank"></a>
### Bank mit Zinsen

`/bank` — Ersparnisse getrennt vom Guthaben. Shops und `/pay` können sie nicht ausgeben.

- Zinsen alle `interest-interval-minutes`: Ersparnisse × `interest-percent`, aber höchstens `max-interest`.
- AFK-Spieler bekommen nichts, daher funktionieren AFK-Farmen nicht. Mit den Standardwerten zahlt Stufe 3 höchstens 400 pro Stunde.
- `/bank upgrade` kauft die nächste Stufe (mehr Kapazität, mehr Zinsen).

```yaml
# plugins/IBEconomy/economy/bank.yml
bank:
  levels:
    1: {capacity: 10000, interest-percent: 0.2, max-interest: 20, upgrade-cost: 0}
    2: {capacity: 50000, interest-percent: 0.3, max-interest: 150, upgrade-cost: 5000}
    3: {capacity: 250000, interest-percent: 0.4, max-interest: 400, upgrade-cost: 25000}
```

<p align="center"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="420"></a><br><sub>/bank — Bankmenü</sub></p>

<a id="banknotes"></a>
### Banknoten und Münzen

| | Banknote `/withdraw` | Münzen `/coins` |
|---|---|---|
| Was es ist | ein Papier-Item mit festem Betrag | Geld als stapelbare Gold-Items |
| Einlösen | Rechtsklick | `/coins deposit [hand\|all]` oder Rechtsklick |
| Gegen Duplikate | jede Banknote funktioniert einmal | der Server zählt ausgegebene Münzen und nimmt nie mehr an |
| Standard | an | aus |

- **Persönliche Banknote:** `/withdraw <Betrag> [Währung] <Spieler>` — nur dieser Spieler kann sie einlösen.
- Beide werden nur auf der Karte eingelöst, auf der sie erstellt wurden.

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Festgeld: wie viel zurückkommt und wann · persönliche Banknote</sub></p>

<a id="loans"></a>
### Kredite und Festgeld

**Serverkredite** — `/loan take <Betrag>`, `/loan repay [Betrag|all]`. Schuld = Betrag + `interest-percent`. Bei Verzug: eine Strafe, `/pay` und Banknoten gesperrt, die Schuld wird automatisch vom Guthaben genommen. Höhere Bankstufen erlauben größere Kredite; `from-treasury: true` verleiht das Geld der Staatskasse.

**Festgeld** — `/termdeposit open week 5000`: Geld ist einige Tage gesperrt und kommt mit Zinsen zurück. Vorzeitig `close <id>` — ohne Zinsen.

**Kredite zwischen Spielern** — `/lend Steve 1000 10 7` bietet Steve 1000 zu 10% für 7 Tage an (er zahlt 1100 zurück).

1. Steve antwortet mit **[Annehmen] / [Ablehnen]** oder `/lend accept|deny` innerhalb von 2 Minuten.
2. `/lend` listet Schulden in beide Richtungen mit einem **[Zurückzahlen]**-Button; `/lend repay <Nummer> [Betrag]` zahlt in Teilen.
3. Nach dem Fälligkeitstag wird die Schuld automatisch genommen; bis dahin kann der Kreditnehmer kein Geld senden.

<a id="insurance"></a>
### Versicherung

`/insurance buy 7` — versichert kostet der Tod kein Geld (siehe [Verlust beim Tod](#death-loss)) oder weniger mit `cover-percent`. Der Beitrag geht in die Staatskasse.

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance · /lend zwischen Spielern</sub></p>

→ [Einstellungen: Kredite, Festgeld, Versicherung](CONFIG.de.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Geld verdienen

**Keine Dollar im Hub.** `no-income-maps: [hub]` in `config.yml` — auf diesen Karten lässt sich kartenbezogenes Geld nicht verdienen: `/sell` und sell all, Verkaufsschilder, Händler ohne eigene Karte, Mobs und Erz, Umtausch in Dollar, Kredite, Einlösen von Schecks, Dollar-Promocodes, die Bank und Festgeldanlagen. Rubine (globale Währung) sind nicht betroffen. `[]` — keine Grenze. Im Hub bietet `/exchange` Kartenknöpfe im Chat an (`exchange.credit-maps`). → [Hub und gesperrte Karten](#map-limits)

<a id="playtime-reward"></a>
### Spielzeit-Belohnung

Alle `interval-minutes` **aktiven** Spielens bekommt der Spieler Geld. Länger als `afk-minutes` nichts tun zählt nicht.

```yaml
# plugins/IBEconomy/game/playtime-rewards.yml
playtime-rewards:
  interval-minutes: 30
  disabled-maps: [hub]
  mode: best                 # best = nur die größte Belohnung; all = alle passenden
  rewards:
    default: {permission: "", amount: 50}
    vip: {permission: "ibeconomy.reward.vip", amount: 100, maps: [survival]}
```

Jede Belohnung: Recht (leer — alle), Währung, Betrag, Konsolenbefehle (`%player%`) und Karten.

<a id="daily-reward"></a>
### Tägliche Belohnung

`/daily` — eine Belohnung mit Serienbonus (+50 pro Tag in Folge, bis 7 Tage) und Multiplikatoren nach Recht (`ibeconomy.daily.vip: 1.5`).

- Bei einer Pro-Karte-Währung geht die Belohnung auf die Karte, auf der der Spieler steht.
- **Im Hub** gibt es nichts auszugeben, daher zeigt `/daily` einen Button pro Karte und der Spieler wählt. `/daily <Karte>` schickt sie direkt dorthin.
- `reward-maps` begrenzt die Karten; `choose-map: false` sagt stattdessen „hier nicht verfügbar".

**Serien-Boni (1.4.5).** `daily.milestones` — zusätzliche Belohnungen am Serientag N, zusätzlich zur normalen: standardmäßig 7 Tage — 1000, 14 Tage — 3000, 30 Tage — 50 Rubine und eine Ankündigung. Jeder Tag: `amount`, `currency` (leer — die /daily-Währung), `commands` (`%player%`, `%streak%`), `broadcast: true`. Mehr als `reset-after-hours` verpasst — die Serie beginnt bei 1, die Boni gibt es wieder. Platzhalter `%ibeco_daily_next_milestone%` — der Tag des nächsten Bonus.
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
<sub>Im Hub fragt /daily nach der Karte · Lotterie, tägliche Belohnung und /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Geld für Mobs und Erz

Standardmäßig an. Geld pro Mob und pro Erz, einmal pro Minute als eine Verlaufszeile; die Actionbar zeigt `+Betrag`.

- **Zahlt nie:** Kreativmodus, Mobs aus Spawnern/Eiern/Zucht, Golems, geteilte Schleime, von Spielern gesetztes Erz, Behutsamkeit.
- `chunk-kill-limit: 30` pro 10 Minuten — Mobfarmen und AFK-Grinding zahlen nicht mehr.
- `hourly-cap: 2000`, `ores-only-in-mines`, Karten, auf denen es zahlt, ein VIP-Bonus (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Minen, die sich auffüllen

Ein Quader, der sich selbst mit Erz füllt, z. B. im Anarchie-Hub. Nur für Admins (`ibeconomy.mine.admin`).

**Einfacher mit der Maus (1.5.6):** `/ibe editor`, auch in einem geschützten Hub. [Schritt für Schritt](#editor-mines)

**1. Bereich auswählen** — wie du willst:

| Weg | Wie |
|---|---|
| `/ibmine wand` | die [goldene Axt](#golden-axe) des Plugins: Linksklick — Ecke 1, Rechtsklick — Ecke 2 |
| WorldEdit `//wand` | ihre Auswahl wird automatisch übernommen |
| `/ibmine pos1` / `pos2` | der Block, auf den du schaust |

**2. Mine erstellen** (das erste Wort nach `create` ist ihr Name):

```text
/ibmine create hub                      # Standardmischung aus mines.default-blocks
/ibmine create iron iron_ore            # nur Eisen
/ibmine create ores iron_ore gold_ore   # halb und halb
/ibmine create mix stone:70 iron_ore:30 # eigene Anteile
/ibmine create rubies modid:ruby_ore    # Mod-Erze gehen auch
/ibmine create hub copy                 # Kopiermodus — eine von Hand gebaute Mine
```

**3. Auffüllen einstellen:**

```text
/ibmine interval hub 15        # alle 15 Minuten (0 = kein Timer)
/ibmine percent hub 70         # oder wenn 70% abgebaut sind
/ibmine set hub diamond_ore 10 / unset hub coal_ore
/ibmine reset hub | info hub | list | delete hub
```

> [!TIP]
> **Kopiermodus** — baue die Mine von Hand (beliebige Blöcke, auch Mods), wähle sie aus und führe `/ibmine create hub copy` aus. Jedes Auffüllen stellt dasselbe Bild wieder her. Design geändert? Neu bauen und `/ibmine copy hub`. Luft in einer Kopie-Mine bleibt Luft und zählt nicht als Block.

- Die Mine wird direkt nach dem Erstellen gefüllt; Spieler darin werden vor jedem Auffüllen nach oben gehoben.
- **Auto-Aufsammeln:** Drops gehen direkt ins Inventar des Spielers, der den Block abgebaut hat — niemand in der Nähe kann sie nehmen; was nicht passt, bleibt nur für ihn am Boden.
- Platzhalter: `%ibeco_mine_hub_reset%`, `%ibeco_mine_hub_left%`.
- Stelle ein `[SellAll]`-[Schild](#signs) neben die Mine — ein Klick verkauft das Erz.

<p align="center">
<a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="380"></a>
<a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="380"></a><br>
<sub>Gemischte Mine · Mine aus einem Block</sub>
</p>

→ [Einstellungen: Verdienst und Minen](CONFIG.de.md#earnings-and-mines)

<a id="sell"></a>
### /sell und /worth

`/sell hand|all|<Item>`, `/worth [Item]` — Items an den Server verkaufen. Standardmäßig an.

- Preise in `shops/prices.yml`: Standardpreise plus eigene Preise pro Karte (`0` — auf dieser Karte nicht gekauft).
- **1.4.8: Preise für alle Minecraft-Items.** `shops/prices.yml` enthält rund 1200 Items: Bretter, Blöcke, Essen, Werkzeuge, Möbel. Die Preise kommen von den Rohstoffen (Stamm 0.5, Eisen 4, Gold 5, Diamant 50): Gecraftetes ist 90 % seiner Zutaten wert — craften und teurer verkaufen geht nicht. Was Farmen leicht liefern (Stein, Bambus, Faden, Knochen, Perlen), bringt wenig. Befehlsblöcke, Spawn-Eier, Tränke, verzauberte Bücher und Shulker werden nicht gekauft. Beim Update wird die alte `shops/prices.yml` automatisch (einmal) durch diese Liste ersetzt; die alte Datei bleibt als `prices.yml.before-1.4.8`.
- **Abgenutzte Items** (1.4.8, `sell.damaged-items`): `scaled` — Preis × verbleibende Haltbarkeit, `full` — wie neu, `none` — nicht gekauft. Shulker oder Bündel mit Inhalt werden nicht gekauft.
- Benannte oder verzauberte Items werden nicht gekauft; `daily-limit` begrenzt das Geld pro Tag.
- **Schwankende Preise** (standardmäßig aus): alle `step` verkauften Items senken den Preis um `drop-percent`, nie unter `min-percent`; Preise erholen sich jede Stunde.
- **Jede Karte hat ihren eigenen schwankenden Preis** (1.4.0, `floating.per-map: true`): auf Anarchy verkaufter Weizen wird nur auf Anarchy billiger. Ein [Wirtschafts-Event](#economy-events) kann die `/sell`-Preise erhöhen (`sell-multiplier`).

<a id="referrals"></a>
### Empfehlungen und Promo-Codes

- **Empfehlungen:** ein Neuling tippt `/referral <Einlader>` in der ersten Stunde. Nach 2 Stunden Spielzeit bekommen beide eine Belohnung und deine Befehle laufen. Accounts von einer IP können sich nicht gegenseitig einladen.
- **Promo-Codes** (standardmäßig an, ohne Codes, bis Sie welche anlegen): `/promo START2027` — Betrag, Nutzungen, pro Spieler, Ablaufdatum, Recht, Befehle. → [Einstellungen](CONFIG.de.md#more-features)

<a id="top-rewards"></a>
### Top-Belohnungen der Woche und des Monats

> [!TIP]
> **Einfacher mit der Maus (1.5.7):** `/ibe editor` → „Aufgaben, Jobs, Belohnungen“ → Preise für Bestenlisten. [Schritt für Schritt](#editor-rewards).

Alle 7 Tage bekommen die drei Spieler, die auf einer Karte am meisten **verdient** haben, 5000 / 3000 / 1000; alle 30 Tage — 15000 / 9000 / 3000. Auf jeder Karte getrennt.

- **Verdient** = Verkauf, Mobs und Erz, tägliche Belohnung, Belohnungen, Lotterie, Kopfgelder, Zinsen, Empfehlungen. Überweisungen von Spielern zählen nicht, ein Platz lässt sich nicht kaufen. `by: balance` rangiert stattdessen nach dem Geld am Ende.
- Preise kommen **aus der Staatskasse** — reicht sie nicht, schrumpft der Preis. Auffüllen: `/treasury add 20000 dollars anarchy`.
- Mehr Plätze: `rewards: [10000, 5000, 3000, 1000, 500]`; ein Tagespreis: `day: {days: 1, rewards: [500]}`; Befehle pro Platz vergeben Ränge oder Items.
- `/toprewards` — Zeiträume, Preise und Restzeit; `/toprewards payout week` zahlt sofort (Admin). Platzhalter `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Beispiel: top-rewards</b></summary>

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
      commands:            # eine Liste pro Platz: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Grundstücke per Block

> Braucht **WorldGuard 7**. Befehle: `/privat`, `/phome`.

Ein Spieler setzt einen Grundstücksblock — um ihn entsteht eine WorldGuard-Region mit dem Spieler als Besitzer (Priorität 10). Jede Karte in `private-blocks.maps` hat eigene Einstellungen und Welten; anderswo ist der Block ein normaler Block.

<p align="center"><a href="images/gallery/1.5.2-privates.png"><img src="images/gallery/1.5.2-privates.png" width="640"></a><br><sub>Grundstücke aller Arten: Besitzer, Größe, Haltbarkeit in Herzen, Anti-Raid-Status, Nummer</sub></p>

### Anarchie und Survival

| | Anarchie | Survival |
|---|---|---|
| Größe | ein Würfel: 5×5×5 ... 71×71×71 | ganze Welthöhe |
| Explosionen | TNT zerstört Blöcke darin (Raids) | darin geht nichts kaputt |
| Haltbarkeit | Herzen, jede Explosion in der Nähe kostet 1 | keine — Grundstücke sind dauerhaft |
| Raid-Alarm, Schild, verstecktes Grundstück | an | aus |
| WorldGuard-Flags | `pvp: allow` | `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` |

Jedes Extra (`shield`, `hide`, `effects`, Haltbarkeit) wird pro Karte an- oder ausgeschaltet.

### Größe und Höhe

Der Block ist die Mitte. `size` ist Breite und Länge: der Block plus `(size − 1) / 2` Blöcke zu jeder Seite. `height` geht genauso nach oben und unten:

| Art | `size` | `height` | Unten + Block + oben | Region |
|---|---|---|---|---|
| Eisen | 5 | 2 | 2 + 1 + 2 | 5×5×5 |
| Gold | 7 | 3 | 3 + 1 + 3 | 7×7×7 |
| Diamant | 11 | 5 | 5 + 1 + 5 | 11×11×11 |
| Smaragd | 15 | 7 | 7 + 1 + 7 | 15×15×15 |
| Netherit | 71 | 35 | 35 + 1 + 35 | 71×71×71 |

**Was verkauft wird.** Auf einem neuen Server (1.5.7) kosten in `/privat shop` Eisen 500, Gold 1500, Diamant 5000 und Smaragd 15000 im Geld der Karte; hergestellte und abgebaute gelten auch. **Ein Server, der aktualisiert, behält seine Preise**: dort haben diese Blöcke Preis 0 und sind im Editor grau, bis du einen Preis setzt — [mit der Maus](#editor-shops). Netherit (71×71) gibt es nur für 20 Rubine in `/privat shop`; ein hergestellter ist ein normaler Block. Karten schaltest du in `/ibe editor` → Funktionen → Privates: Anarchy / Survival. Die Weltnamen stehen in `worlds`.

`height: 0` — vom Grundgestein bis zum Himmel (Survival). Füge eigene Blockarten mit eigenen Größen und Preisen hinzu. Eine neue Größe gilt für neue Grundstücke.

### Setzen und Spielen

- **Schleichen** — setzt einen normalen Block. Im eigenen Grundstück ist der Block immer normal (zum Bauen). `/privat toggle` — Grundstücke für dich aus.
- Ein Grundstück überschneidet nie andere Grundstücke oder Regionen mit Priorität 10+ (gib Spawn und Hub 10 oder mehr). In Zonen mit niedrigerer Priorität passt es hinein.
- **Klick auf den Block** — das Grundstücksmenü (auf Bedrock Formulare).
- **Betreten-/Verlassen-Nachricht** für eigene Grundstücke — im Chat oder in der Actionbar.

### Haltbarkeit und Raids (Anarchie)

- Eine Explosion aus `damaged-by` innerhalb von `damage-radius` (4) um den Block kostet 1. Bei null verschwindet der Block (kein Drop) und die Region wird entfernt.
- Der Block selbst wird nie durch die Explosion, Kolben, Wither oder Endermen zerstört.
- Ein Treffer startet einen **Raid** für 2 Minuten: Besitzer und Mitglieder bekommen Titel, Ton und eine Nachricht mit Koordinaten; bis zum Ende kein Entfernen, Reparieren oder Schild.
- `/privat repair` und `/privat upgrade` — gegen Geld, in die Staatskasse.

### Schild, versteckte Grundstücke, Effekte

| Befehl | Was er gibt |
|---|---|
| `/privat shield 6` | Anti-Raid-Schild: 6 Stunden bewirken Explosionen nichts (kostenpflichtig, Pause zwischen Schilden) |
| `/privat hide` | verstecktes Grundstück: nur Mitglieder sehen Hologramm und Infos (für Rubine) |
| `/privat holo off` · `on` | Text über deinem Block aus- oder einblenden. `/privat holo` — Fenster zur Wahl der Zeilen (Besitzer, Größe, Herzen...) |
| `/privat effects` | Unsichtbarkeit, Resistenz (Rubine), Eile, Tempo, Regeneration, Nachtsicht (Geld) — 1 Stunde im Grundstück |
| `/privat add\|remove <Spieler>` | Mitglieder |
| `/phome [n]` · `/privat sethome` | Teleport zum eigenen Grundstück (5 s stillstehen). Neben den Grundstücksblock, auch unter der Erde: in denselben Raum (1.5.7). `/privat sethome` — eigener Punkt |
| `/privat shop` | Grundstücksblöcke kaufen, z. B. im Anarchie-Hub. Vom Hub aus: Karte wählen, der Block wartet dort in `/ibmail` |
| `/privat give <Spieler> <Art>` | Admin: Grundstücksblöcke geben |

<p align="center"><a href="images/gallery/1.5.2-privat-menus.png"><img src="images/gallery/1.5.2-privat-menus.png" width="640"></a><br><sub>Privat-Shop · Privat-Menü · Zeilen der Beschriftung · für den Clan öffnen · Anti-Raid</sub></p>

> **Einfacher mit der Maus (1.5.7):** `/ibe editor` → „Menüs“ → „Shop für Schutzblöcke“. [Schritt für Schritt](#editor-shops).

### Hologrammzeilen

`hologram.lines` pro Karte: `type, owner, size, durability, shield, id`. Haltbarkeit und Schild erscheinen nur, wo die Karte sie hat. Ohne `lines` — automatisch.

<a id="privat-cleanup"></a>
### Aufräumen von Grundstücken inaktiver Spieler (1.4.4)

Die Karte ist groß, und Grundstücke längst verschwundener Spieler nehmen Platz weg. Der Admin muss die Blöcke nicht suchen — ein Befehl findet alle.

```text
/privat cleanup                 # Grundstücke von Spielern, die 180+ Tage (ein halbes Jahr) weg sind — nur eine Liste
/privat cleanup 90              # 90+ Tage weg — eine Liste
/privat cleanup 365 survival    # ein Jahr+ weg, nur Survival — eine Liste
/privat cleanup 180 confirm     # wirklich entfernen
```

- **Erst eine Liste, dann das Entfernen.** Ohne `confirm` wird nichts entfernt: man sieht, wie viele Grundstücke gefunden wurden, wem sie gehören, wo (Welt und Koordinaten) und wie viele Tage der Besitzer weg ist. Klick auf den Befehl am Ende der Liste entfernt sie.
- **Was entfernt wird:** der Grundstücksblock, seine WorldGuard-Region und der Eintrag — auch in nicht geladenen Chunks. Spieler online und nie gesehene Spieler werden nie angefasst.
- **Bericht:** jedes entfernte Grundstück steht in `plugins/IBEconomy/cleanup/privates.log`.
- **Automatisches Aufräumen** — standardmäßig aus. `private-blocks.cleanup.auto: true` — einmal am Tag werden Grundstücke von Spielern entfernt, die `auto-days` Tage (365 = ein Jahr) weg sind.
- Recht: `ibeconomy.privat.admin`.

```yaml
# plugins/IBEconomy/land/private-blocks.yml
private-blocks:
  cleanup:
    command-days: 180    # /privat cleanup ohne Tage = 180
    auto: false          # true — automatisches Aufräumen einmal am Tag
    auto-days: 365       # automatisch: Grundstücke von Spielern, die ein Jahr weg sind
```

→ [Alle Grundstückseinstellungen](CONFIG.de.md#block-privates)

---

<a id="region-shop"></a>
## 7. Regionsshop

> Braucht **WorldGuard 7** (WorldEdit für die Auswahl).

**Einfacher mit der Maus (1.5.6):** Haus mit der [goldenen Axt des Plugins](#golden-axe) markieren und den Preis im Editor wählen, ohne WorldGuard-Befehle. [Schritt für Schritt](#editor-realty)

Vorbereitete Regionen (Häuser) für das Geld ihrer Karte verkaufen oder vermieten:

```text
//wand                                    (Haus auswählen)
/rg define house1
/realty add house1 sale 50000             # für immer verkaufen
/realty add house2 rent 5000 7            # Miete: 5000 für 7 Tage
/realty add house3 sale 300 rubies        # andere Währung
```

| Wer | Befehle |
|---|---|
| Spieler | `/realty` — Menü (grün — zu verkaufen, gelb — zu vermieten, hellgrün — deins); `/realty list`; `buy\|rent\|extend <Region>`; `my`, `info`, `tp`, `sell` |
| Admins | `/realty free <Region>` — räumen; `/realty remove <Region>` — vom Markt nehmen |

- Der Käufer wird einziger WorldGuard-Besitzer, normaler WG-Schutz greift.
- Die Miete endet von selbst; `warn-hours` vorher kommt eine Erinnerung. Geld aus Verkauf und Miete geht in die Staatskasse.

<p align="center">
<a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="380"></a>
<a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="380"></a><br>
<sub>/realty-Menü · /realty list und info</sub>
</p>


<a id="realty-cleanup"></a>
### Häuser inaktiver Besitzer (1.4.4)

Ein gekauftes Haus gehört dem Besitzer für immer. Ist der Besitzer aber ein halbes Jahr oder länger nicht online, kann der Admin es zurücknehmen und wieder verkaufen — der Besitzer bekommt einen Teil des Preises zurück.

```text
/realty cleanup                 # gekaufte Häuser von Besitzern, die 180+ Tage weg sind — nur eine Liste
/realty cleanup 365             # ein Jahr+ weg — eine Liste
/realty cleanup 200 virus       # 200+ Tage, nur auf Virus — eine Liste
/realty cleanup 180 confirm     # wirklich zurücknehmen
/realty cleanup 90              # abgelehnt: mindestens min-days (180)
```

- **Nicht weniger als ein halbes Jahr.** Weniger als `min-days` (180) Tage lehnt der Befehl ab.
- **Erst eine Liste, dann das Zurücknehmen.** Ohne `confirm` sieht man Region, Besitzer, Tage weg und die Erstattung.
- **Was passiert:** das Haus ist wieder zum eigenen Preis im Verkauf, der Besitzer ist nicht mehr WorldGuard-Besitzer, und **`refund-percent` % des Preises (standardmäßig 75)** gehen auf sein Guthaben der Karte des Hauses. `refund-percent: 50`, `40`, `0` — jede Zahl.
- **Gemietete Häuser bleiben unberührt** — die Miete endet von selbst.
- **Bericht:** `plugins/IBEconomy/cleanup/realty.log`.
- **Automatisches Aufräumen** — standardmäßig aus. `realty.cleanup.auto: true` — einmal am Tag werden Häuser von Besitzern genommen, die `auto-days` Tage (365 = ein Jahr) weg sind.
- Recht: `ibeconomy.realty.admin`.

```yaml
# plugins/IBEconomy/land/realty.yml
realty:
  cleanup:
    command-days: 180    # /realty cleanup ohne Tage = 180
    min-days: 180        # weniger geht nicht
    refund-percent: 75   # wie viel % des Preises der Besitzer zurückbekommt (0 — nichts)
    auto: false          # true — automatisch einmal am Tag
    auto-days: 365       # automatisch: Häuser von Besitzern, die ein Jahr weg sind
```

---

<a id="treasury-and-taxes"></a>
## 8. Staatskasse und Steuern

<a id="treasury"></a>
### Staatskasse

Steuern, Gebühren und Verluste werden in der Staatskasse gesammelt, statt zu verschwinden. Preise und Kredite können daraus bezahlt werden.

| Befehl | Was er tut |
|---|---|
| `/treasury` | Geld in der Staatskasse auf jeder Karte |
| `/treasury give <Spieler> <Betrag>` | einen Preis zahlen (Admin) |
| `/treasury take <Betrag>` | Geld entnehmen (Admin) |
| `/treasury add <Betrag> [Währung] [Karte]` | Geld einzahlen (Admin) |

`collect.<Quelle>: false` — dieses Geld verlässt einfach die Wirtschaft. → [Einstellungen](CONFIG.de.md#treasury-and-taxes)

<a id="taxes"></a>
### Steuern

| Steuer | Wie sie funktioniert | Standard |
|---|---|---|
| **Einkommensteuer** | ein Prozentsatz ausgewählter Einnahmen (Mobs, Erz, Verkauf...) | aus |
| **Vermögenssteuer** | ein Prozentsatz vom Teil über einer Schwelle (1 000 000 bei 0.5% → Guthaben 3 000 000 zahlt 10 000) | aus |
| **Inaktivitätssteuer** | 60 Tage abwesende Spieler verlieren 5% pro Tag, nie unter 1000 | aus |
| **Überweisungssteuer** | pro Währung, `pay.tax-percent` | 0% |

Keine Steuern: `ibeconomy.tax.exempt`.

<a id="death-loss"></a>
### Geldverlust beim Tod

Standardmäßig aus, nur auf den genannten Karten (Anarchie!). Ein Spieler verliert `percent` des Guthabens: an den **Mörder**, als **Banknote** auf den Boden, an die **Staatskasse** oder nirgendwohin. Nicht betroffen: `ibeconomy.deathloss.exempt` und Versicherte.

---

<a id="games-and-community"></a>
## 9. Spiele und Community

<a id="bounties"></a>
### Kopfgelder

`/bounty set <Spieler> <Betrag>` — wer das Ziel tötet, bekommt die Belohnung. Eine Gebühr geht in die Staatskasse; nicht eingelöste Kopfgelder gehen nach 7 Tagen an die Aussetzer zurück. `/bounty list` — ein Menü.

<a id="lottery"></a>
### Lotterie und Münzwurf

- **Lotterie** — `/lottery buy [Anzahl]`, eine Ziehung alle 24 Stunden, ein Topf pro Karte, ein Teil an die Staatskasse. Weniger als 2 Spieler — der Topf wird übertragen.
- **Münzwurf** — seit 1.3.3 im [Casino](#casino): eine Wett-Tafel, Herausforderungen, dazu Jackpot, Crash, Roulette und mehr.

<a id="server-goals"></a>
### Serverziele

Spieler legen zusammen: `/goal` zeigt Fortschrittsbalken, `/goal give fountain 500` zahlt ein. Ist das Ziel erreicht, bekommen alle eine Nachricht und deine Befehle laufen.

```text
/goal create fountain 100000 &bBrunnen am Spawn
/goal addcmd fountain broadcast Der Brunnen ist gebaut! Danke!
/goal reset fountain | clearcmd fountain | delete fountain
```

---

<a id="shops-and-donations"></a>
## 10. Shops und Spenden

<a id="donation-shop"></a>
### Spenden-Shop

> **Einfacher mit der Maus (1.5.7):** `/ibe editor` → „Menüs“ → „Spendenshop“. [Schritt für Schritt](#editor-shops).

`/donateshop` — ein Menü aus `shops/shop.yml`. Jeder Artikel: Slot, Icon, Name, Beschreibung (`%price%`), Preis, Währung, Konsolenbefehle (`%player%`, `%uuid%`), Recht und `once` (ein Kauf pro Spieler). Texte in der Sprache des Spielers: `{t:key}` — eine Zeile aus `lang/*.yml`, `{key:<Vorlage>}` — der Name des Schlüssels dieser Kiste. Kistenschlüssel im Shop sind Items (`... 1 item`).

**Ein Shop pro Karte (1.3.4).** `shops:` in `shops/shop.yml` enthält einen Shop pro Karte: `shops.default` — Schlüssel und Kits für jede Karte ohne eigenen Abschnitt, mit dem Kartennamen im Titel; für eine eigene Karte `shops.virus:` usw. hinzufügen. Bezahlt wird auf der Karte des Shops. `/donateshop virus`, ein Button `shop:virus` oder `/ibholo create shop virus` öffnen den Virus-Shop von überall; im Hub für eine andere Karte gekaufte Ware wartet, bis der Spieler sie betritt (`delivery: map`, Ränge — `delivery: now`). `donation-shop.disabled-maps: [hub]` — dort öffnet `shops.default` nicht. Eine alte `shops/shop.yml` (nur `items`) wird beim Start selbst umgestellt: deine Artikel landen in `shops.default`, der Hub-Shop kommt dazu, die alte Datei bleibt als `shop-old.yml`.

**Eigene Shops, Rang-Artikel und Rabatte (1.3.5).** Neben Karten-Shops kann `shops:` Shops mit beliebigem Namen enthalten: `shops.vip:` mit `map: anarchy` ist ein zweiter Shop auf Anarchy (ohne `map:` — die Karte, auf der der Spieler steht). Öffnen mit `/donateshop vip`, einem Button oder NPC `shop:vip` (`/ibtrader set <id> action shop:vip`, aus Citizens `ibe open %player% shop:vip`) oder einem Hologramm `/ibholo create shop vip`. Tab schlägt nur Shops vor, die der Spieler öffnen darf.
- `permission` / `permission-name` am Shop — wer ihn öffnen darf; andere sehen „Dieser Shop ist nur für VIP“.
- `permission` / `permission-name` am Artikel — sichtbar mit „🔒 Nur für Legend“ in der Beschreibung, nicht kaufbar. `hide-locked: true` am Shop versteckt solche Artikel stattdessen (standardmäßig aus).
- `owned-permission: "group.vip"` — wer es schon hat, sieht „✔ Hast du schon“ und zahlt nicht doppelt (bei den Hub-Rängen gesetzt).
- `once: true` — nach dem Kauf zeigt der Artikel „✔ Gekauft“.
- `discounts: {"group.vip": 5, "group.legend": 15}` an Shop oder Artikel — der größte Rabatt des Spielers zählt, der alte Preis ist durchgestrichen. Im Hub ist das ein Rabatt auf den nächsten Rang.
Die neue `shops/shop.yml` enthält Beispiele: `vip` (nur VIP, darin ein Artikel nur für Legend), `legend` (einmalige Artikel), `mixed` (für alle, gemischt Artikel für VIP, Premium, Legend, Rang-Rabatte). Die Beispiele werden einmal von selbst in eine vorhandene `shops/shop.yml` eingetragen (`vip` und `mixed` auf `anarchy`, `legend` auf `survival` — `map:` an deine Karten anpassen oder entfernen); eigene Shops bleiben, gelöschte Beispiele kommen nicht zurück. Der Hub-Shop bekommt ebenso einmal den Rabatt auf den nächsten Rang und „Hast du schon“, wenn er die Standard-Ränge verkauft; deine Preise bleiben.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Rang-Shop: für jeden Rang ein eigener Artikel</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Hologramm-Vorlagen shop-vip, shop-legend und shop-mixed</sub></p>

**Eigener Shop in 4 Schritten (1.3.6).**
1. Kopiere in `shops/shop.yml` einen Shop mit Namen (z. B. `mixed`) unter `shops:` und benenne ihn um, z. B. `prizes:`; setze `map:`, `title: "&aPreise · %map%"` und deine Artikel.
2. `/ibe reload` — das Plugin erstellt die Hologramm-Vorlage `shop-prizes` in `holograms/holograms-templates.yml` von selbst (Titel aus dem Shop, Klick öffnet ihn). Farben, Icon und Zeilen änderst du dort wie bei jeder Vorlage.
3. Aufstellen: `/ibholo create shop-prizes`.
4. Ein Shop ohne eigenes `map:` öffnet sich auf der Karte, auf der der Spieler steht. Um ihn aus dem Hub für eine bestimmte Karte zu verkaufen, gib die Karte an: `/ibholo create shop-prizes anarchy` — das Hologramm zeigt Anarchy und öffnet den Shop für Anarchy-Geld (Gekauftes wird auf Anarchy geliefert). Ebenso mit `/donateshop prizes anarchy` oder einem Knopf `shop:prizes:anarchy`.
4. Oder den Shop anders anbinden: Button `/ibholo create button shop:prizes` (zeigt „Preise“), NPC `/ibtrader set <id> action shop:prizes`, Citizens und andere NPC-Plugins — Konsolenbefehl `ibe open %player% shop:prizes`, oder `/donateshop prizes`.
Eine Vorlage wird einmal erstellt: gelöscht kommt sie nicht zurück (Liste `shop-templates-made` am Ende von `holograms/holograms-templates.yml`; Namen dort entfernen, um sie neu zu erstellen).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Spenden-Shop · Kredite</sub></p>

**Aktionen (1.4.0).** An einem Artikel in `shops/shop.yml`:

- `sale: {percent: 30, until: "2026-12-31 23:59"}` — ein Sale bis zu dieser Zeit (ohne `until` — immer); die Beschreibung zeigt „Sale -30% (endet in …)".
- `stock: 100` — nur 100 Stück für den ganzen Server; die Beschreibung zeigt „Übrig: 37/100", danach „Ausverkauft".

An einem Shop: `daily-deal: {percent: 20}` — jeden Tag ist ein Artikel des Shops (für alle derselbe) das **Angebot des Tages** mit 20% Rabatt.

Der Spieler bekommt den größten von: Rang-Rabatt, Sale, Angebot des Tages, `shop-discount` eines [Wirtschafts-Events](#economy-events).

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
### Aufladung über die Website

Dein Store (Tebex, EasyDonate, eigene Seite) verkauft nur die Spendenwährung; Ränge und Kits werden im Spiel in `/donateshop` gekauft. Konsolenbefehl setzen:

```text
ibtopup {player} {amount} {payment_id}
```

- Nur Konsole oder RCON dürfen ihn ausführen; `ibeconomy.topup` hat niemand, nicht einmal OPs.
- Dieselbe Zahlungs-ID wird **nie doppelt geliefert**.
- `bonus: {1000: 10, 5000: 20}` — +10% ab 1000, +20% ab 5000.
- Alternative: `eco give {name} 100 rubies order:{id}`.

<a id="subscriptions"></a>
### Regelmäßige Zahlungen

Alle `every-days` Tage zahlen Spieler mit `permission` (leer — alle) `amount` + `per-unit` × eine Zahl aus einem Platzhalter — z. B. eine **Steuer für jedes Block-Grundstück** (`%ibeco_privat_count%`, geht ohne PlaceholderAPI) oder ein VIP-Beitrag. Nichts zu zahlen (0 Grundstücke) — es wird nichts abgebucht und keine Meldung gezeigt. Zu wenig Geld — der Spieler bekommt eine Meldung in seiner Sprache, die `on-fail`-Befehle laufen (z. B. Rang entfernen), erneuter Versuch nach `retry-hours`. `name: "{t:sub-name-privat-tax}"` — der Name aus lang in der Sprache des Spielers („Grundstückssteuer“), oder ein eigener. `/subscriptions` zeigt, was abgebucht wird. Grundstücke werden für immer gekauft — das ist eine freiwillige Steuer, standardmäßig aus.

<details>
<summary><b>Beispiel: Steuer auf Block-Grundstücke</b></summary>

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
50$ pro Woche für jedes Block-Grundstück des Spielers; keine Grundstücke — nichts zu zahlen.
</details>

**1.4.3: welche Karte zahlt.** Im Hub (`no-income-maps`) wird nichts abgebucht und keine „nicht bezahlt“-Meldung gezeigt — die Zahlung wartet, bis der Spieler eine Karte betritt. `maps: [survival]` — immer vom Survival-Guthaben abbuchen, egal wo der Spieler ist. Mit zwei Karten (`maps: [survival, anarchy]`) wird trotzdem einmal abgebucht: von der Karte, auf der der Spieler ist, sonst von der ersten. Verschiedene Grundstücke auf verschiedenen Karten mit verschiedenen Preisen — zwei Zahlungen anlegen, jede mit ihrer Karte:

<details>
<summary><b>Beispiel: verschiedene Steuer auf zwei Karten</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
subscriptions:
  enabled: true
  list:
    tax-survival:
      name: "Grundstückssteuer (Survival)"
      amount: 100
      every-days: 7
      maps: [survival]
    tax-anarchy:
      name: "Grundstückssteuer (Anarchy)"
      amount: 50
      every-days: 7
      maps: [anarchy]
```
Alle 7 Tage werden 100$ vom Survival-Guthaben und 50$ vom Anarchy-Guthaben abgebucht, unabhängig voneinander.
</details>

---

<a id="tops-and-screens"></a>
## 11. Top, Hologramme, Anzeigen

<a id="top"></a>
### Top

`/baltop [Währung] [Karte]` — ein Menü mit Köpfen (oder `text` im Chat). Die Besten der Woche und des Tages stehen auf [Hologrammen](#holograms).

> [!TIP]
> **Admins aus dem Top ausblenden:** `ibeconomy.top.exempt` geben — sie verschwinden aus `/baltop`, Platzhaltern und dem Web-Panel; ihr Geld bleibt unberührt. `*` enthält das Recht, also setzt ein Besitzer mit `*` es ausdrücklich auf `false`, um im Top zu bleiben.

<p align="center">
<a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="380"></a>
<a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="380"></a><br>
<sub>/baltop · /baltop anarchy text</sub>
</p>

<a id="holograms"></a>
### Hologramme

Eingebaut (TextDisplay, ohne Hologramm-Plugin), beliebig viele, auf jeder Karte. Stell dich an die Stelle und wähle eine Vorlage.

<a id="hologram-templates"></a>

➡ [Alle Hologramme und ihre Befehle](#all-holograms)
**Vorlagen** — `/ibholo templates` listet alle:

| Vorlage | Zeigt | Beispiel |
|---|---|---|
| `top` · `week` · `day` | die Reichsten · Top-Verdiener der Woche · des Tages | `/ibholo create top` |
| `tops` | blättert alle drei alle 8 Sekunden durch | `/ibholo create tops anarchy` |
| `mine` | restliches Erz mit Balken, Auffüll-Timer | `/ibholo create mine hub` |
| `goal` | ein Serverziel: Balken, gesammelt, offen | `/ibholo create goal fountain` |
| `lottery` | Jackpot und Ziehungs-Timer; Klick — Los kaufen | `/ibholo create lottery` |
| `casino` | Top 3 der Casino-Gewinner: ohne Karte — alle Karten, mit Karte — diese Karte (`/ibholo create casino virus`); Klick — Casino-Menü | `/ibholo create casino` |
| `coinflip` · `jackpot` · `crash` · `roulette` | Casino-Spiele: Wetten, Topf, Multiplikator, Dreh-Timer ([mehr](#casino-holograms)) | `/ibholo create jackpot anarchy` |
| `shop` | der Spendenshop; mit Karte — der Shop dieser Karte von überall (auch im Hub), Klick — öffnen | `/ibholo create shop virus` |
| `shop-vip` · `shop-legend` · `shop-mixed` | die Beispiel-Shops aus `shops/shop.yml` in eigenen Farben: goldener VIP-, violetter Legend-, blauer Shop für alle; Klick — dieser Shop (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | Preise der Woche und des Monats, Zeit bis zur Auszahlung | `/ibholo create toprewards` |
| `halloffame` | Top 3 der letzten Saison | `/ibholo create halloffame anarchy` |
| `bounties` | die 5 höchsten Kopfgelder | `/ibholo create bounties` |
| `treasury` · `economy` | Staatskasse · alles Geld, der Reichste, heute verdient | `/ibholo create economy` |
| `exchange` · `realty` | Wechselkurse · Häuser auf dem Markt | `/ibholo create realty` |
| `event` | ein Countdown, dann „Hat begonnen!" | `/ibholo create event 2026-12-31 20:00 Neujahr` |
| `info` | eigene Zeilen: Regeln, News | `/ibholo create rules info Regeln` |
| `custom` | eigenes Hologramm: nur Ihr Titel und Ihre Zeilen, beliebige Farben, Animationen und Hintergründe | `/ibholo create old custom` |
| `world-survival` · `world-anarchy` | fertige Schilder über Portalen: grünes Survival · rote Anarchie, Texte in jeder Sprache | `/ibholo create surv world-survival` |
| `world-hub` | **persönliches** Hub-Schild: Begrüßung, Spieler online gesamt und pro Karte | `/ibholo create hubinfo world-hub` |
| `market` | Börsenpreise für 5 Waren: Kauf, Verkauf, Änderung pro Tag; mit Karte – deren Preise auch im Hub; Klick – die Börse | `/ibholo create prices market anarchy` |
| `orders` | die 5 wertvollsten Kaufgesuche einer Karte und ihre Gesamtzahl; Klick – Gesuche dieser Karte, auch aus dem Hub | `/ibholo create wanted orders anarchy` |
| `balance` · `daily` · `welcome` | **persönlich**: jeder sieht sein Geld, seine Serie, seinen Namen | `/ibholo create balance` |
| `button` | ein Knopf, der ein Menü öffnet | `/ibholo create button shop` |

Alle Buttons nutzen diese eine Vorlage; der Text kommt aus der Aktion (`casino:jackpot` → „Jackpot“, `shop:prizes` → der Shop-Name), das Icon wird selbst gewählt (`icon: auto`). Ändere `button` in `holograms/holograms-templates.yml` und alle Buttons ändern sich; für einen Button in anderem Stil kopiere `button` unter neuem Namen (`button-gold`, `needs: action`) und stelle ihn mit `/ibholo create button-gold casino:jackpot` auf.

Beispiel — ein goldener Button: das unter `templates:` in `holograms/holograms-templates.yml` einfügen, `/ibe reload`, dann `/ibholo create button-gold casino:jackpot` (oder jede andere Aktion).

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

**Eigener Text auf jedem Hologramm (1.3.6).** Ohne die Vorlage anzufassen:
- `/ibholo text <name> title <text>` — ersetzt die erste Zeile (Farben `&6`, `&#FFD700` und `{anim:...}` gehen), z. B. `/ibholo text button-12 title &6&lLegendäre Kiste &7· Anarchy`; `/ibholo text <name> title` ohne Text — zurück zur Vorlagenzeile.
- `/ibholo text <name> add <text>` — eine Zeile unter dem Titel; `set <n> <text>`, `remove <n>`, `clear` — ändern oder entfernen.
Buttons einer Kiste oder eines Spiels für eine Karte zeigen die Karte von selbst: `case:legendary:anarchy` → „Legendäre Kiste · Anarchy“.

- Eigener Name zuerst: `/ibholo create spawn_top top dollars survival`. Ein Top kann jede Karte zeigen — sogar das Anarchie-Top im Hub.
- Event-Zeit: `2026-12-31 20:00`, `20:00` (die nächste), `+2h30m`, `+1d`.
- Zeilen der Infotafel: `/ibholo text rules add &fKein Griefing`, dann `set 2 <Text>`, `remove 2`, `clear`, `title <Text>`. Farben und alle Platzhalter funktionieren.
- Eines ändern: `/ibholo set <Name> map|currency|size|template|arg|time <Wert>`; dazu `move <Name>`, `delete <Name>`, `list`, `refresh`. Ein vergebener Name stört nicht: das neue Hologramm bekommt einen freien (`top-3`) — gleiche Hologramme und Knöpfe beliebig oft, an jedem Ort, auf jeder Karte.

<a id="hologram-look"></a>
**Aussehen und Animationen**

Jede Vorlage hat einen Titel mit Farbverlauf, eine Trennlinie, einen drehenden Gegenstand darüber, einen Hintergrund und eine Größe. Animationen: `shimmer` (ein Glanz läuft über den Text), `gradient`, `wave`, `rainbow`, `pulse`, `blink`, `type` (Schreibmaschine), `scroll`; `tops` blättert, Timer ticken jede Sekunde, der Gegenstand dreht sich (`spin`), wippt (`bob`) oder schwingt (`swing`).

```text
/ibholo set mine-1 animation off            # dieses Hologramm ohne Animationen
/ibholo set mine-1 scale 1.5                # größer
/ibholo set mine-1 background #B0000000     # oder none / default
/ibholo set mine-1 icon DIAMOND             # oder none;  motion spin|bob|swing|none
/ibholo set mine-1 width 320                # breitere Zeilen
/ibholo set mine-1 box-width 300          # feste Hintergrundbreite 300 px: Text bricht um, der Hintergrund springt nicht
/ibholo set mine-1 box-rows 6   ·   padding 12   ·   padding-top 1   ·   padding-bottom 1   # feste Höhe in Zeilen und Innenabstand
/ibholo set mine-1 icon-offset 0.3        # Symbol höher (-0.3 — tiefer)
/ibholo set mine-1 scale default            # zurück zur Vorlage
```

**Eigene Hologramme und Hintergründe (1.4.1).** Ohne CMI oder DecentHolograms:

```text
/ibholo create old custom                               # ein leeres Hologramm für Ihren Text
/ibholo text old title {anim:shimmer,#FF9800,#FFE0B2,bold:OLD WORLD}
/ibholo text old add &fA small map for experiments      # beliebig viele Zeilen
/ibholo text old add &7Survival: &a%ibeco_online_survival%   # Spieler auf Survival
/ibholo text old add &7Online: &a%ibeco_online%           # Spieler online gesamt
/ibholo set old background #A0202020                     # Farbe (#AARRGGBB), none, default
/ibholo set old background-mode lines                    # block — ein Hintergrund, lines — ein Streifen pro Zeile, none — keiner
/ibholo set old line-spacing 0.2                         # durchsichtiger Streifen zwischen den Zeilen (Modus lines); 0.1 — ohne Lücke
/ibholo set old hint off                                # ohne die Zeile „Klicken zum Öffnen“, der Klick geht (1.5.6)
/ibholo set old two-sided on                            # ein festes Hologramm von beiden Seiten lesbar (1.5.6)
/ibholo set old padding-top 0.5                          # Bruchteile gehen: 0.3, 0.5, 1.5 (auch padding-bottom)
```

`world-survival`, `world-anarchy` und `world-hub` sind fertige Schilder über Portalen: animierter Titel, farbiger Hintergrund, Texte in der Serversprache. `world-hub` ist persönlich: es begrüßt jeden Spieler mit Namen und zeigt, wer insgesamt und auf jeder Karte online ist (`%ibeco_online_maps%`). Kopieren Sie eines in `holograms/holograms-templates.yml` unter eigenem Namen für Ihre eigene Welt. Im Modus `lines` ist jede Zeile ein eigener Streifen; persönliche Hologramme haben immer einen Hintergrund.

**Viele Zeilen auf einmal und ein feststehendes Hologramm (1.4.2).** `/ibholo text virus add &fErkunde eine neue Welt!\n&eZüge • Boote • Transport\n&aDein Abenteuer beginnt hier!` fügt drei Zeilen mit einem Befehl hinzu (`\n` dazwischen). Mehrere Einstellungen mit einem Befehl: `/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`. Eine Chatnachricht fasst 256 Zeichen — eine lange Liste auf zwei Befehle verteilen. Standardmäßig dreht sich ein Hologramm zu jedem Spieler; `/ibholo set <Name> facing fixed` friert es mit Blick zu Ihrem Standort ein (davor stellen und Befehl eingeben), `facing north|south|east|west` oder eine Gradzahl — nach Himmelsrichtung, `facing vertical` — dreht sich nur nach links und rechts, `facing player` — folgt wieder.

**Persönliches Hologramm und der eigene Kopf (1.4.5).** `/ibholo set <name> personal on` — jeder Spieler sieht das Hologramm in seiner Sprache (`{t:key}`-Texte) und mit seinen eigenen PlaceholderAPI-Werten. `off` — ein Hologramm für alle, `default` — wie in der Vorlage. Mit `icon PLAYER_HEAD` sieht jeder **seinen eigenen Kopf** darüber. Ein Willkommensschild am Spawn:
```
/ibholo create hello custom
/ibholo set hello personal on icon PLAYER_HEAD icon-motion none facing fixed click command:kit start
/ibholo text hello title &a{t:hs-welcome} MyServer
/ibholo text hello add &6%player_name%
/ibholo text hello add &f{t:hs-deaths} = %statistic_deaths%
/ibholo text hello add &b{t:hs-kit-click}
```
`facing fixed` — steht still und schaut dorthin, wo du beim Befehl stehst. Fertige Texte in `lang/<sprache>.yml`: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc` — ändere sie oder füge eigene Schlüssel hinzu.

Alle Animationen aus: `holograms.animations: false`. Texte, Farben, Symbole und eigene Vorlagen stehen in `holograms/holograms-templates.yml` — jede Zeile kann `{anim:…}`, `{bar:…}`, `{if:…}` und `%Platzhalter%` nutzen; die Datei erklärt alles.

<a id="personal-holograms"></a>
**Persönliche Hologramme**

`balance`, `daily`, `welcome` und jede Vorlage mit `personal: true` zeigen jedem Spieler seine eigenen Zahlen: ein Hologramm, und jeder sieht seinen Kontostand, seine Serie und seinen Namen. Jeder Spieler-Platzhalter funktioniert, auch PlaceholderAPI-Platzhalter anderer Plugins.

**1.4.5: jedes Hologramm kann persönlich sein** — `/ibholo set <Name> personal on` (`off` — eins für alle, `default` — wie in der Vorlage). Jeder sieht es in seiner Sprache und mit seinen Platzhaltern. Mit `icon PLAYER_HEAD` sieht jeder **seinen eigenen Kopf** mit seinem Skin. Das Symbol bewegt sich per `icon-motion` auch bei `animation: false`. Fertige Spawn-Texte in 10 Sprachen: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc`.

<a id="hologram-buttons"></a>
**Klickbare Hologramme und Knöpfe**

Rechtsklick öffnet ein Menü: das Hologramm `top` öffnet das Top, `lottery` — ein Los, `daily` — die Belohnung. Jedes Hologramm: `/ibholo set <Name> click <Aktion>`; ein eigener Knopf: `/ibholo create button <Aktion>`. Ein Top öffnet das Top der Karte, die es zeigt (das Anarchie-Top im Hub öffnet das Anarchie-Top). Klicks auf Wechsel, Ziel, Lotterie, Versicherung und Kopfgeld schicken außerdem Chat-Knöpfe, die den Befehl in die Chatzeile setzen — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` —, der Spieler ergänzt ihn und drückt Enter.

Aktionen: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty[:<region>]`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `moveitems`, `account`, `insurance`, `referral`, `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade`, `privats`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<Spielerbefehl>`, `console:<Konsolenbefehl mit %player%>`. Dieselben Aktionen öffnen Menüs aus NPCs anderer Plugins: `ibe open %player% <Aktion>`.

> [!NOTE]
> Bedrock-Spieler (Geyser) können Hologramme eventuell nicht anklicken — stell einen [Händler](#traders) daneben als Ersatz.

<p align="center"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="620"></a><br><sub>Hologramm-Vorlagen: persönlicher Kontostand, Wirtschaft, Event, Kurse, Ziel, Ruhmeshalle, Infotafel, Lotterie, Mine, Immobilien, Tops, Staatskasse, Begrüßung</sub></p>

<p align="center"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="620"></a><br><sub>Knöpfe: Freund einladen, alles verkaufen, Spendenshop, Versicherung, Geld senden, Grundstücksblöcke, Kopfgelder, Verlauf, Gemeinschaftskonten, Bank</sub></p>

<a id="join-greeting"></a>
### Begrüßung beim Beitritt

Beim Beitritt (mit AuthMe — nach `/login`) sieht der Spieler seinen aus Blöcken gezeichneten Kopf und daneben: Geld auf jeder Karte, globale Währungen, Bank, Platz im Top, einen offenen Kredit, die Tagesbelohnung und **[Bank] [Täglich] [Verlauf]**-Buttons. `/ibe welcome [Spieler]` zeigt sie ohne Neuverbindung.

> [!NOTE]
> **CMI im Einsatz?** Behalte eine Begrüßung. Unsere: `Motd: none` in CMIs `config.yml` und `/cmi reload`. Die von CMI: `join-message.enabled: false` und `%ibeco_balances%` in CMIs `welcomeMessage`.

<p align="center"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="560"></a><br><sub>Begrüßung beim Beitritt</sub></p>

**Kopf mit echtem Skin auf Offline-Servern (1.4.5).** Der Kopf der Begrüßung nutzt den Skin des Spielers auf dem Server (CMI, SkinsRestorer) — kein Steve mehr. Die Begrüßung wartet bis zu `join-message.head.wait-seconds` (5) Sekunden auf den Skin; ohne Skin — Bild aus `join-message.head.url`, dann Steve.

<a id="public-top"></a>
### Öffentliches Top und Benachrichtigungen

- **Öffentliches Top** — `http://<Server-IP>:8156/` für Spieler: Top aller Zeiten, der Woche und des Tages, Währungs- und Kartentabs, Köpfe. Kein Login, nur Namen und Beträge.
- **Benachrichtigungen** — `+500$` über der Hotbar und ein Ton, wenn Geld eingeht.
- **NPCs und Buttons** — `ibe open %player% bank|top|shop|daily` als Konsolenbefehl aus Citizens, FancyNpcs oder DecentHolograms.
- **Köpfe auf der Top-Seite (1.4.5)** — `public-top.head-source: skin`: Gesichter aus den Skins, von der Seite selbst geliefert (`/head/<uuid>.png`) und in `heads.yml` gemerkt. `url` — nur `head-url`, wie bisher.

<a id="bedrock"></a>
### Bedrock-Menüs

Mit Geyser + Floodgate sehen Spieler auf Handys und Konsolen jedes Menü — Bank, `/pay`, Top, Verlauf, Shops, `/realty`, Grundstücke, Admin-Menü — als Formular mit Buttons. Nichts einzurichten.

<a id="placeholders"></a>
### Platzhalter

Die vollständige Liste steht in der [README](README.de.md#placeholders). Regeln für alle:

- Jeder Geld-Platzhalter akzeptiert `_formatted` oder `_short`: `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<Währung>` — `dollars`, `rubies`; `<Karte>` — `survival_group`, `survival` oder eine Welt; `<n>` — ein Platz im Top.
- `%ibeco_balances%` — Geld auf allen Karten in einer Zeile: `Survival: $12,450 · Anarchie: $3,200`.
- `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` — Spieler online: gesamt · jede Karte in einer Zeile (ohne `no-income-maps`) · auf einer Karte.

<p align="center"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="420"></a><br><sub>Platzhalter auf einem Scoreboard</sub></p>

---

<a id="protection-and-admin"></a>
## 12. Schutz und Admin-Werkzeuge

<a id="alt-protection"></a>
### Zweitaccount-Schutz und Anomalien

- **Spielzeit-Schwelle** — ein neuer Spieler kann Geld erst nach `pay.min-playtime-minutes` (60) Spielzeit weitergeben. Zweitaccounts können kein Startgeld für einen Hauptaccount sammeln.
- **Gleiche IP** — Überweisungen, Handel, Kredite und Empfehlungen zwischen Accounts einer IP benachrichtigen Admins (`mode: notify`) oder werden abgelehnt (`block`). Ausnahme: `ibeconomy.alts.bypass`.
- **Anomalien** — wer mehr als das Limit in 10 Minuten bekommt, löst einen Alarm aus; `freeze: true` sperrt ihn bis `/ibe unfreeze`.
- Alles wird in `admin-actions.log` geschrieben.

<a id="undo-and-stats"></a>
### Rückgängig und Statistik

- `/history` (1.6.1): Eingegangenes Geld ist grün mit +, ausgegebenes rot mit −. Der Trichter unten wählt, was angezeigt wird: Überweisungen, Bank, Läden, Berufe und Belohnungen, Spiele, Admin, Steuern. Dasselbe per Befehl: `/history shop`.
- `/eco history <Spieler>` zeigt `#id` in jeder Zeile — Klick oder `/eco undo <id>` macht sie rückgängig (eine Überweisung geht an den Absender zurück).
- `/eco stats 7` — erzeugtes und entferntes Geld nach Typ; das Web-Panel hat Diagramme für Tag, Woche, Monat und Halbjahr.
- `/ibe players` — Admin-Menü: Spieler, Guthaben, Verlauf, geben und nehmen mit einem Klick.

Im Chat steht ein Vorgang in einer Zeile: Datum, Summe mit Vorzeichen, Art, mit wem, Kontostand danach. Der Rest erscheint beim Zeigen: Karte, Notiz, Nummer. Darunter: zurück, weiter und was gezeigt wird.

**Woher kommt das Geld? `/eco audit` (1.6.2)**

`/eco history` zeigt einen Spieler, `/eco audit` alle auf einmal. Der Befehl zeigt nur an und ändert nichts.

```
/eco audit                 # alles vom letzten Tag
/eco audit 7d admin        # was Admins in einer Woche gaben und nahmen
/eco audit 24h >100000     # nur große Summen
/eco audit top 7d          # wer am meisten vom Server bekam
/eco history Steve shop 2  # ein Spieler; Art und Seite
```

<p align="center"><a href="images/gallery/1.6.2-audit.png"><img src="images/gallery/1.6.2-audit.png" alt="/eco audit: die letzten Vorgänge aller Spieler" width="640"></a><br><sub>/eco audit: die letzten Vorgänge aller Spieler</sub></p>

<p align="center"><a href="images/gallery/1.6.2-history.png"><img src="images/gallery/1.6.2-history.png" alt="/eco history im Chat und die Filter: Shops, Überweisungen, Bank, Jobs, Spiele, Admin, Steuern" width="800"></a><br><sub>/eco history im Chat und die Filter: Shops, Überweisungen, Bank, Jobs, Spiele, Admin, Steuern</sub></p>

  - Betrag pro Klick ist `admin-menu.step` (standardmäßig 100): Linksklick — geben, Rechtsklick — nehmen, mit Shift — ×10.
  - **Karte**-Taste (unten rechts, 1.4.4): auf welcher Karte Dollar und anderes Kartengeld gegeben und genommen werden. Linksklick — nächste Karte, Rechtsklick — vorherige; die Beschreibung markiert die gewählte. Die Guthaben im Menü gelten für diese Karte.
  - Der Hub (`no-income-maps`) wird nie angeboten: ist der Spieler im Hub, wird die erste Karte mit Geld gewählt. Rubine und andere globale Währungen sind auf allen Karten gleich.
  - Beispiel: Der Spieler ist im Hub und braucht 1000$ auf Anarchy → `/ibe players` → sein Kopf → **Karte**, bis „Anarchy“ steht → Shift + Linksklick auf die Dollar.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — Klick macht rückgängig · /ibe players</sub>
</p>

<a id="backups"></a>
### Backups

> [!TIP]
> [Volle Sicherung](#full-backup) (1.6.0): die ganze Datenbank und alle Dateien in einem Archiv.

Guthaben werden alle 24 Stunden (die letzten 7 bleiben) und vor jedem Karten-Wipe in `backups/*.csv` gesichert.

| Befehl | Was er tut |
|---|---|
| `/ibe backup` | jetzt ein Backup erstellen |
| `/ibe backups` | Liste der Backups |
| `/ibe restore <Datei>` | wiederherstellen — der aktuelle Stand wird zuerst gesichert; mit `/ibe confirm` bestätigen |

Ein Backup enthält Guthaben. Alles andere (Grundstücke, Minen, Verlauf) ist in `data.db` — um alles zurückzusetzen, Server stoppen und `data.db` ersetzen.

<a id="update-check"></a>
### Update-Prüfung

10 Sekunden nach dem Start und dann jede Stunde sucht das Plugin nach einer neuen Version (Spigot, dann GitHub). Admins bekommen beim Beitritt eine Nachricht mit **[Download]**-Button. `/ibe update` prüft sofort. Nichts wird automatisch installiert.

---

<a id="discord-and-web"></a>
## 13. Discord und Web-Panel

**Discord-Webhook** — große Überweisungen, Admin-Aktionen, Käufe, Kopfgelder und Lotteriegewinner gehen in einen Kanal. Kanaleinstellungen → Integrationen → Webhooks → URL kopieren → `discord.webhook-url`. Kein Bot nötig.

**Discord-Bot** (braucht DiscordSRV) — `!balance`, `!balance <Spieler>`, `!top`, `!top <Währung> <Karte>`. Einen eigenen Kanal nutzen.

**Web-Panel** — `web-panel.enabled: true`, neu starten, das Token steht in `web-token.txt`, `http://<Server>:8765/` öffnen. Nur lesen: Summen, Top, Spielersuche, Verlauf, Diagramme. Für Internetzugriff HTTPS davorschalten oder `bind: 127.0.0.1` mit SSH-Tunnel.

<p align="center"><a href="images/gallery/discord.png?v=1.1.3"><img src="images/gallery/discord.png?v=1.1.3" width="620"></a><br><sub>Discord-Webhook · !balance und !top über DiscordSRV</sub></p>

---

<a id="languages-and-api"></a>
## 14. Sprachen, Befehle, API

- **Sprachen:** `language: en | ru | uk | de | es | fr | pl | pt | tr | zh`. Mit `use-player-language: true` sieht jeder Spieler die Sprache seines Clients. Alle Texte stehen in `lang/*.yml`.
- **Eigene Befehle:** jeder Befehl lässt sich umbenennen, ausschalten oder um Aliase ergänzen — der Abschnitt `commands` oder `command` / `aliases` im Abschnitt einer Funktion. → [Befehlsnamen](CONFIG.de.md#command-names)
- **Für Entwickler:**

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

Events: `IBTransactionEvent` (abbrechbar) und `IBBalanceChangeEvent`.

**[Für Entwickler: API](API.md)**


<a id="template-texts"></a>
### Vorlagentexte und `{t:…}`-Schlüssel

Die Vorlagen von Hologrammen, Händlern und Kisten zeigen Texte über Schlüssel wie `{t:ht-top-title}`. Ein Schlüssel ist eine Zeile aus `lang/<Sprache>.yml` in der Serversprache (`language`; persönliche Hologramme — in der Sprache des Spielers), ein Sprachwechsel übersetzt also alles auf einmal. In den Vorlagendateien steht bei jedem Schlüssel ein Hinweis mit seinem Text: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Schlüssel | Wo |
|---|---|
| `ht-*` | Hologramme (`holograms/holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | Händlernamen, Untertitel und die „Klick“-Zeile (`shops/traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | Kistennamen, Seltenheiten, magische Totems (`cases/cases-templates.yml`) |

- **Überall ändern:** den Schlüssel in `plugins/IBEconomy/lang/<Sprache>.yml` suchen, den Text ändern, `/ibe reload`. Alle Hologramme, Händler und Kisten mit diesem Schlüssel ändern sich.
- **Nur an einer Stelle ändern:** statt des Schlüssels einen eigenen Text in die Vorlage schreiben, z. B. `name: "&e&lBergmann Jo"`. Ein eigener Text bleibt in jeder Sprache gleich.
- Updates überschreiben deine Texte nie: das Plugin ergänzt nur fehlende neue Schlüssel.

---

<a id="traders"></a>
## 15. Händler (NPC)

Eigene Händler, ohne Citizens oder andere Plugins: ein Mob — ein Dorfbewohner jedes Berufs und Bioms, ein fahrender Händler, ein Piglin... — steht still, dreht sich zu Spielern, ist unverwundbar und hat einen animierten Namen über dem Kopf. Ein Klick öffnet sein Fenster. Bedrock-Spieler klicken wie gewohnt.

Händler erscheinen auch dort, wo WorldGuard oder ein anderer Schutz Mobs verbietet (`mob-spawning deny` im Hub). Sie lassen sich nicht verschieben, schubsen oder verletzen; wird einer verschoben, kehrt er zurück. Jeder Mob kann Händler sein (`/ibtrader create <id> <Mob>`, Tab zeigt die ganze Liste: zombie, witch, pig, panda...), außer Bossen und Rüstungsständern. Ein Händler brennt nicht in der Sonne (Zombies, Skelette), verwandelt sich nicht in einen anderen Mob (Zombie in Ertrunkenen, Piglin in Zombie, Dorfbewohner in Hexe) und teleportiert sich nicht (Endermen).

**Die Beschriftung über einem Händler** (1.4.1) ist eine Hologramm-Vorlage — `trader` in `holograms/holograms-templates.yml`, dort ist jede Einstellung erklärt. Ändern Sie sie, ändern sich alle Händler: Zeilen, Farben, Animationen, Breite, Hintergrund, Größe, Rahmen, sogar persönliche Zeilen mit Platzhaltern. Eigenes Aussehen für einige Händler: den Block `trader` kopieren, umbenennen (`trader-vip`), `/ibe reload` und `/ibtrader set <id> label trader-vip` (`label default` — zurück, `label off` — einfache Beschriftung). In Zeilen: `{trader-name}`, `{trader-name-plain}`, `{trader-subtitle}`, `{trader-hint}`. Der Hinweis unten: `/ibtrader set <id> hint off` — keiner, `hint <Text>` — eigener, `hint on` — nach Modus. Die Vorlage für alle Händler — `traders.label-template` in `shops/traders-settings.yml`.

```text
/ibtrader create miner ore-buyer       # ein Erzhändler, schon mit Waren
/ibtrader set miner name &b&lBergmann Jo  # eigener Name
/ibtrader create shop1 VILLAGER        # ein leerer Händler ohne Waren — danach additem / addcommand / addtrade / set
```

Vorlagen (`/ibtrader presets`):

| Vorlage | Was er tut | Modus |
|---|---|---|
| `ore-buyer` · `farmer` · `fisher` · `hunter` | kauft Erz, Ernte, Fisch, Mob-Drops an (mit Tageslimits) | shop |
| `lumberjack` · `blacksmith` | kauft und verkauft Holz · verkauft Werkzeug und Rüstung | shop |
| `builder` · `home-goods` (1.4.8) | verkauft Baublöcke · Haushaltswaren (Möbel, Licht, Werkbänke); kauft sie zu `/sell`-Preisen zurück | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | öffnet Bank, Umtausch, `/realty`, Grundstücksblöcke, Lotterie | action |
| `croupier` | öffnet das [Casino](#casino)-Menü (oder ein Spiel: `action casino:<Spiel>`) | action |
| `coin-merchant` | Gegenstände für [Münzen](#banknotes) im Dorfbewohner-Fenster | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | öffnet [Auktion](#auction), [Post](#mail), [Aufgaben](#quests), [Saisonpass](#season-pass), [Event-Liste](#economy-events); mit Karte: `/ibtrader set <id> action auction:anarchy` | action |
| `store-seller` (1.6.0) | öffnet den Shop der Map (`/shop`); der Name zeigt die Map: «Shop · Anarchy» | action |
| `shop-clerk` · Shop `store-seller` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | öffnet den Spendenshop, eine Kiste (`case:common` — durch deine ersetzen), `/sell`, Kopfgelder, Versicherung, die tägliche Belohnung | action |

**Ein Preset ohne NPC** — per Menü-Button, Hologramm oder eigenem NPC (1.4.8: Baumeister und Haushaltswaren):

```text
[action] trader:builder                        # Button im eigenen Menü
/ibholo set shopsign click trader:home-goods   # Hologramm
/ibtrader create build builder                 # Baumeister-NPC
```

Mit einer Karte am Ende öffnet der Angestellte sofort das Menü dieser Karte: `/ibtrader create auk auctioneer anarchy` (auch quest-giver, pass-keeper, shop-clerk, case-keeper, croupier).

<a id="trader-shop"></a>
### Shop — kauft und verkauft für Geld

Gegenstand in die Hand: `/ibtrader additem <id> <Kaufpreis> <Ankaufpreis> [Anzahl] [Vorrat]` (`0` — wird nicht verkauft / nicht angekauft; der Gegenstand wird komplett gespeichert, mit Name und Verzauberungen). `/ibtrader addcommand <id> <Preis> <Befehl>` verkauft einen Befehl — Rang, Kit; Symbol ist der Gegenstand in der Hand.

- Linksklick kauft ein Los, Shift — 8 auf einmal; Rechtsklick verkauft, Shift — alles. Der Knopf unten schaltet Kaufen / Verkaufen um (praktisch auf Bedrock).
- Ein Aufkäufer (`ore-buyer`, `hunter`...) kauft nur an: der Spieler verkauft sein Erz oder seine Beute mit Rechtsklick; ein Linksklick auf so einen Artikel gibt einen Hinweis.
- Geld der Karte, auf der der Händler steht. Käufe gehen in die Staatskasse (`buy-to-treasury`); Ankäufe sind neues Geld oder aus der Staatskasse (`sell-from-treasury`).
- Pro Angebot in `shops/traders.yml`: `stock` und `restock-minutes`, `daily-limit` pro Spieler, `permission`, schwankender Ankaufpreis (`price-drop-percent` je `price-drop-step` verkauft, nie unter `price-min-percent`, erholt sich stündlich).
- **1.4.5:** der Verkaufspreis steigt, wenn viel gekauft wird: `price-rise-percent` je `price-rise-step` gekaufte, höchstens `price-max-percent` (standardmäßig 200 %), stündliche Erholung. `traders.floating-prices: false` — alle Händlerpreise bleiben fest.
- **1.4.8: eine Wirtschaft.** Ankäufer zahlen 1.3 × den `/sell`-Preis aus `shops/prices.yml`; ein Verkauf an Spieler nie unter `/sell` × 2. Beim Update auf 1.4.8 werden alle Presets und alle platzierten Händler einmal neu berechnet (alte Dateien: `*.before-1.4.8`).
- **1.4.8: ein Laden, viele Eingänge.** Ein NPC aus einem Preset kopiert die Waren nicht, er verweist auf das Preset. Alle NPCs, Menü-Buttons und Hologramme dieses Presets öffnen denselben Laden: dieselben Waren und Preise, ein gemeinsames Tageslimit, ein gemeinsamer Vorrat. Der Laden funktioniert auch ohne platzierten NPC; Änderungen an den Waren eines seiner NPCs gelten für alle (gespeichert in `shops/traders-templates.yml`). Früher platzierte NPCs mit denselben Waren werden beim Update von selbst verknüpft (alte Datei: `traders.yml.before-shops`).
- **Aus dem Menü — für alle (1.5.4).** Jeder öffnet einen Händler per Menü-Button (`trader:ore-buyer`), ohne zum NPC zu gehen. Nur für Ränge? Trage in `shops/traders-settings.yml` ein: `traders.remote-permission: "ibeconomy.trader.remote"` (ein Laden: `ibeconomy.trader.remote.ore-buyer`) und gib es der Gruppe. Linksklick kauft, Rechtsklick verkauft.
- **1.4.8: das Händler-Menü** — `menus/traders.yml` (`/ibmenus open traders`, ein Button in `/menu`): alle Händler des Servers in einem Menü. Ein aus einem Menü geöffneter Händler hat einen **Zurück**-Button; in `/ibmenu` ersetzt der Button Händler die Top-Preise (sie bleiben in `/top`).

**Beispiel: ein Erz-Ankäufer überall.** Jede Zeile unten öffnet denselben Laden — Waren, Preise und Tageslimits sind gemeinsam. Ein NPC mit Spieler-Skin (Citizens, FancyNpcs…) führt beim Klick den Konsolenbefehl aus; NPCs und Hologramme brauchen keine Berechtigung. Bezahlt wird in der Währung der Karte, auf der der Spieler handelt.

```text
/ibtrader create miner ore-buyer                          # NPC (mob) at spawn
/ibtrader create miner2 ore-buyer                         # one more on another map — the same shop
/ibholo set shopsign click trader:ore-buyer               # hologram
[action] trader:ore-buyer                                 # custom menu button
/npc command add ibeconomy open <p> trader:ore-buyer     # Citizens NPC with a player skin
```

**1.4.8 setzt die Standardmenüs einmal zurück.** `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml` und `shops/traders.yml` werden zu den 1.4.8-Standards, ebenso die `/ibmenu`-Buttons (`menu.buttons`, `menu.admin.buttons` in `config.yml`). Alte Dateien: `menus/before-1.4.8/` und `config.yml.before-1.4.8`. Eigene Menüs mit anderen Namen bleiben; nach dem Update kann alles wieder bearbeitet werden.

**Beispiel: ein NPC mit eigenen Waren (kein gemeinsamer Laden).** Erstelle den Händler **ohne Preset** — `villager`, `zombie`, `piglin` oder ein anderer Mob. Seine Waren liegen in `shops/traders.yml` und gehören nur diesem NPC. Nimm das Item in die Hand und füge es hinzu; halte den Ankaufspreis nicht über `/sell` × 1.3, damit die Wirtschaft fair bleibt. Tageslimits, Nachschub und gleitende Preise stehen pro Ware in `shops/traders.yml`.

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
### Dorfbewohner-Fenster — Ware gegen Ware

Nimm in die Hand, was der Spieler bekommt: `/ibtrader addtrade <id> <Preis> [Preis2] [Limit]`. Ein Preis ist `DIAMOND:2`, `EMERALD:5` oder IB-Economy-Münzen `coin:10x5` — 5 Münzen zu 10 der Karte des Händlers. **Münzen gelten nur auf der Karte des Händlers** (1.4.1): ein Münzhändler nimmt die Münzen der Karte (Kartengruppe), auf der er steht, daher braucht `/ibtrader create` keine Karte. Auf `no-income-maps` (Hub) und bei `coins.enabled: false` öffnen sich die Münzgeschäfte nicht, der Spieler sieht, auf welchen Karten der Händler arbeitet; der Admin bekommt beim Aufstellen dort eine Warnung. Stellen Sie Münzhändler auf die Karten. An einen Händler gegebene Münzen werden von der Zahl ausgegebener Münzen abgezogen, so bleibt der Dupe-Schutz genau.

<a id="trader-clerks"></a>
### Angestellte — öffnen ein Menü

`/ibtrader set <id> action bank` — ein Klick öffnet die Bank (jede [Aktion](#hologram-buttons)): Bankier, Geldwechsler, Makler, Lotterieverkäufer.


```text
/ibtrader create casedonate villager                # ein NPC, der die Spenden-Kiste öffnet
/ibtrader set casedonate action case:donate
```

### Aussehen und Verwaltung

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7Zeile unter dem Namen
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [Spieler]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

Ein Hologramm oder Knopf kann einen Händler öffnen: `/ibholo set <Name> click trader:<id>`. Aufgestellte Händler werden in `shops/traders.yml` gespeichert, Vorlagen in `shops/traders-templates.yml`, der Vorrat in `traders-state.yml`. → [Einstellungen](CONFIG.de.md#traders) · [Vorlagentexte](#template-texts)

<p align="center"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="620"></a><br><sub>Händler aus den Vorlagen: Läden, Angestellte, Münzhändler — Namen in der Sprache des Spielers</sub></p>

---

<a id="cases"></a>
## 16. Kisten und Totems

Eigene Kisten, ohne CrateReloaded oder andere Plugins. Schau auf einen beliebigen Block — Truhe, Endertruhe, Shulker, Fass — und mach ihn zur Kiste. Darüber erscheinen Name und Preis, ringsum Partikel. Ein Rechtsklick öffnet ein Menü mit **allen Preisen und Chancen** und den Knöpfen „mit Schlüssel öffnen“, „für Geld öffnen“, „kostenlos öffnen“.

```text
/ibcase create spawn1 donate          # der Block, auf den du schaust, wird eine Spenden-Kiste
/ibcase create spawn2 common          # Vorlagen: daily, common, rare, donate, legendary (/ibcase templates)
/ibcase givekey Steve donate 3        # 3 virtuelle Schlüssel; mit item am Ende — Schlüssel als Gegenstand
/ibcase delete spawn1   ·   list   ·   additem <Vorlage> <Seltenheit> <Gewicht>   ·   givetotem <Spieler> <Totem> [Tage]
```

| Vorlage | Geöffnet | Inhalt |
|---|---|---|
| `daily` | einmal am Tag kostenlos | Essen, Geld, Erz, manchmal ein Schlüssel |
| `common` · `rare` | Schlüssel oder Spielgeld | Erz, Geld, Totem der Unsterblichkeit, Vip für 1–3 Tage, ein Spenden-Schlüssel |
| `donate` | Schlüssel oder Rubine | Vip, Vip+, Premium, Deluxe für 3–7 Tage, magische Totems, Rubine zurück |
| `legendary` | Schlüssel oder Rubine | Premium, Deluxe, Legend, Ultra; Legend für immer mit kleiner Chance |

<p align="center"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="820"></a><br><sub>Fünf eingebaute Kisten: Text darüber, Partikel ringsum — jede mit eigenen</sub></p>

**Welche Karte.** Preis und Geldpreise eines Cases gehen auf die Karte, auf der er steht. Ein Case im Hub kann auf eine andere Karte zahlen: `/ibcase create spawn1 donate virus` — im Hub geöffnet, Preis und Geld laufen über «Virus». `cases.disabled-maps: [hub]` — für diese Karten funktionieren Cases nicht: ein alter Case im Hub ohne Karte sagt das den Spielern, ein Admin sieht, wie man ihn neu setzt (`/ibcase delete spawn1`, dann `/ibcase create spawn1 donate virus`). `/ibcase list` zeigt die Karte jedes Cases. Auch ein Knopf oder NPC öffnet einen Case für eine Karte: `/ibholo create donatebtn button case:donate:virus`, `/ibtrader set <id> action case:donate:virus` (Tab schlägt die Karten vor). Gegenstände, Totems, XP und Befehle aus so einer Kiste warten, bis der Spieler diese Karte betritt (Inventare der Karten sind getrennt); Geld kommt sofort dort an.

<a id="case-animations"></a>
### Animationen

`cases/cases-settings.yml` enthält den **Standard** für alle Kisten: `cases.animation` auf einem Block, `cases.menu-animation` ohne Block (Hologramm, NPC, `/ibe open`). Jede Kiste kann in `cases/cases-templates.yml` ihre **eigene** `animation:` haben — dann gilt diese, die anderen Kisten behalten den Standard. Die eingebauten Kisten: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Ohne Block funktionieren `roulette`, `wheel`, `blind` und `quad` auch dort; `circle`, `spin` und `beam` werden zu `menu-animation`. Epische und legendäre Preise bekommen ein Feuerwerk und eine Ansage im Chat und in Discord.

| Animation | Was Spieler sehen |
|---|---|
| `circle` (Standard) | Preise kreisen über dem Block und verschwinden nacheinander; der gezogene steigt in die Mitte |
| `spin` | der Gegenstand über dem Block wechselt schnell, wird langsamer und bleibt beim Preis stehen |
| `beam` | aus der Kiste steigt eine Lichtsäule, der Preis fliegt mit einem Blitz nach oben |
| `quad` | um die Kiste erscheinen 4 Truhen und öffnen sich nacheinander; der Preis ist in der dem Spieler nächsten. Ohne Block — um den Spieler |
| `roulette` | ein Roulette-Menü wie in CS:GO (Standard für `menu-animation`) |
| `wheel` | Preise stehen im Kreis im Menü, ein Licht läuft herum und hält beim Preis |
| `blind` | 7 verdeckte Karten — der Spieler wählt eine (nach 20 Sekunden öffnet sich eine von selbst) |

Während einer Animation auf dem Block öffnet sich der Deckel von Truhe, Endertruhe, Shulker oder Fass und schließt sich wieder.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Kistenmenüs, das Rad, Kartenwahl, Öffnen auf dem Block, Schlüssel-Items im Shop und /ibcase keys</sub></p>

<a id="case-look"></a>
### Aussehen einer Kiste

Jede Einstellung unten steht im Abschnitt `cases` der `config.yml` (Standard für alle Kisten) und lässt sich für eine Kiste in `cases/cases-templates.yml` setzen. Eine Zeile in der Kiste gewinnt; keine Zeile — der Standard aus `config.yml`. Sonst überschreiben sich die beiden Dateien nicht.

| Einstellung | Werte |
|---|---|
| `effect` | Partikel um die Kiste: `helix` (Spirale) · `ring` · `vortex` (Wirbel) · `beacon` (Säule) · `sparkle` (Funken) · `flame` · `none`. Standard `ring`; die eingebauten: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | Partikelfarbe `"#RRGGBB"`; leer — die eigene Farbe des Effekts |
| `above` | was über der Kiste schwebt: `none` (nur der Text, Standard) · `key` (der Schlüssel) · `preview` (Preise der Reihe nach) |
| `hologram` | der Text über der Kiste: `true` (Standard) / `false` |
| `animation` | die Öffnungsanimation, siehe Tabelle oben |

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

**Die Beschriftung über einer Kiste.** Jede neue Kiste wird mit Beschriftung gesetzt. Bei einer entfernen: Shift + Rechtsklick auf die Kiste → Knopf für die Beschriftung. Bei allen einer Art: `/ibe editor` → Kisten → die Art → Schild unten rechts, Shift + Klick.

<a id="case-buttons"></a>
### Eine Kiste als Hologramm-Knopf oder NPC

Eine Kiste braucht keinen Block: ein Hologramm-Knopf, ein Händler oder ein NPC eines anderen Plugins öffnet ihr Menü. Eine Kiste für Dollar und eine für Rubine — das sind einfach zwei Vorlagen:

```text
/ibholo create case-dollars button case:common      # ein Knopf für die Kiste für Dollar
/ibholo create case-donate button case:donate       # ein Knopf für die Spenden-Kiste
/ibtrader create casedollars villager               # ein NPC, der die Kiste für Dollar öffnet
/ibtrader set casedollars action case:common
/ibtrader create casedonate villager                # ein NPC, der die Spenden-Kiste öffnet
/ibtrader set casedonate action case:donate
/ibe open <Spieler> case:donate                     # für NPCs anderer Plugins (Citizens, ZNPCs…)
```

Knopf und NPC zeigen den Namen ihrer Kiste („Normale Kiste“, „Spenden-Kiste“) in der Serversprache; einen eigenen setzt `/ibholo set <Name> title …` oder `/ibtrader set <id> name …`. Spielgeld wird von der Karte genommen, auf der der Spieler steht.

<a id="case-editing"></a>
### Kisten bearbeiten

- Der ganze Inhalt steht in `cases/cases-templates.yml`, Abschnitt `cases`: `price` und `currency` (`dollars` oder `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` und die Liste `rewards`. Danach — `/ibe reload`.
- Eine neue Kiste — kopiere eine Vorlage unter neuem Namen (`vip-case:`), ändere sie und stelle sie auf: `/ibcase create spawn3 vip-case`.
- Einen Gegenstand aus der Hand mit Name und Verzauberungen hinzufügen: `/ibcase additem <Vorlage> <Seltenheit> <Gewicht>`; je größer das Gewicht, desto öfter fällt er — Spieler sehen die Prozente im Menü.
- Aufgestellte Kisten stehen in `cases/cases.yml` (Welt, Block, Vorlage); `/ibcase delete <id>` entfernt eine Kiste, der Block bleibt ein normaler Block.

<a id="case-own"></a>
### Eine eigene Kiste

1. Kopiere eine beliebige Vorlage in `cases/cases-templates.yml` (Abschnitt `cases`) unter einer neuen ID, z. B. `vip-case:`. Die ID schreibst du in Befehlen und Platzhaltern; `name` sehen die Spieler.
2. Setze `name`, `icon`, wie sie geöffnet wird (`key`, `price` + `currency`, `free-every-hours`) und nach Wunsch eigene `animation`, `effect`, `above`. Dann `/ibe reload`.
3. Schau auf **einen beliebigen Block** in 6 Blöcken Entfernung — Truhe, Shulker, Fass, Leuchtfeuer, Statuenblock — und tippe `/ibcase create vipspawn vip-case`.
4. Nimm **ein beliebiges Item** in die Hand — verzaubert, umbenannt, mit Beschreibung, aufgewertet — und tippe `/ibcase additem vip-case epic 5`. Das Item wird komplett gespeichert; wiederhole es für jeden Preis. Geld, Ränge, Schlüssel, Totems und Befehle trägst du in `rewards` von Hand ein. Oder per Befehl `/ibcase addprize`, siehe [Beispiel](#case-maps).
5. Schlüssel: `/ibcase givekey <Spieler> vip-case 1 item`, im Shop — `ibcase givekey %player% vip-case 1 item`. Platzhalter nutzen dieselbe ID: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Oder bau die ganze Kiste im Spiel, ohne die Datei zu öffnen — alles wird sofort in `cases/cases-templates.yml` gespeichert, kein Reload nötig:

```text
/ibcase template create vip-case                                                               # eine leere Kiste
/ibcase template create vip-case donate                                                        # eine Kopie von donate
/ibcase template set vip-case name &d&lVIP case                                                # was Spieler sehen
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # Symbol, Preis, Schlüssel, Animation, Partikel...
/ibcase template set vip-case animation default                                                # zurück zum Wert aus cases/cases-settings.yml
/ibcase template info vip-case                                                                 # Einstellungen und nummerierte Preise
/ibcase template removeitem vip-case 3                                                         # Preis #3 entfernen (Admins sehen die Nummern auch im Kistenmenü)
/ibcase template delete vip-case                                                               # löschen (nur wenn sie auf keinem Block steht)
```

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  vip-case:                      # id: Buchstaben, Ziffern, - und _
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

Die Namen `items` und `total` gehören den Platzhaltern: Der Befehl lehnt sie ab, und eine von Hand so benannte Kiste wird beim Start in `items1` / `total1` umbenannt (aufgestellte Kisten folgen). Eine Kiste kann auf mehreren Blöcken stehen: `/ibcase create vipspawn2 vip-case`. Eine leere Kiste lässt sich erst mit Preisen öffnen.

<a id="case-maps"></a>
### Eine Kiste, eigene Preise auf jeder Karte (1.5.0)

Kiste und Schlüssel sind überall gleich, aber jede Karte kann eigene Preise haben. Ein Spieler kauft einen Spendenschlüssel und entscheidet, wo er ihn öffnet: auf Survival gibt es das eine, auf Anarchy etwas anderes. Eine zweite Vorlage ist nicht nötig. Nur Admins mit `ibeconomy.case.admin` können das (standardmäßig Operatoren).

**Kopieren und ausprobieren.** Zuerst auf Survival:

```text
/ibcase template map donate here empty               # auf Survival gehen und der Karte eine eigene, noch leere Liste geben
/ibcase addprize donate common 40 money 5000         # Geld der Karte
/ibcase addprize donate common 25 item DIAMOND:16    # ein Gegenstand
/ibcase addprize donate rare 15 money 50 rubies      # Rubine
/ibcase addprize donate rare 10 rank vip 7d          # ein Rang für 7 Tage
/ibcase addprize donate epic 6 totem keeper 7        # ein magisches Totem für 7 Tage
/ibcase addprize donate epic 3 key legendary 1       # ein Schlüssel für eine andere Kiste
/ibcase create survival1 donate                      # eine Truhe ansehen: sie wird zur Kiste (steht sie schon, überspringen)
```

Dann auf Anarchy:

```text
/ibcase template map donate here empty               # auf Anarchy gehen — dieselbe Kiste, andere Preise
/ibcase addprize donate common 40 money 2000
/ibcase addprize donate common 25 item GOLDEN_APPLE:8
/ibcase addprize donate rare 15 xp 30                # XP-Level
/ibcase addprize donate rare 10 item TOTEM_OF_UNDYING
/ibcase addprize donate epic 6 item NETHERITE_INGOT:2
/ibcase addprize donate epic 3 money 100 rubies
/ibcase addprize donate legendary 1 command give %player% elytra 1 | &dElytra # ein Konsolenbefehl, nach | steht der Name im Menü
/ibcase create anarchy1 donate
```

Prüfen:

```text
/ibcase givekey Steve donate 2                       # zwei Schlüssel nehmen und beide Truhen öffnen
```

- Hat eine Karte ihre eigene Liste, ändern die Befehle die Liste **der Karte, auf der du stehst**. Karte ausdrücklich angeben: am Ende `@anarchy`, `@here` (diese Karte) oder `@all` (gemeinsame Preise). So lässt sich alles auch vom Hub aus einrichten.
- `/ibcase template map donate here copy` — nicht leer, sondern mit einer Kopie der gemeinsamen Preise beginnen; `reset` — die Liste der Karte entfernen, wieder gemeinsame Preise.
- `/ibcase template info donate` — nummerierte Preise dieser Karte; `/ibcase template removeitem donate 3` — Preis 3 entfernen; `/ibcase additem donate epic 5` — den Gegenstand aus der Hand mit Namen und Verzauberungen hinzufügen.
- Karten ohne eigene Liste (oder solange sie leer ist) nutzen die gemeinsamen Preise aus `rewards`.
- Preis, Schlüssel, Aussehen, Garantie und Tageslimit gelten für alle Karten. Eine Kiste im Hub, die für eine Karte steht (`/ibcase create hub1 donate anarchy`), gibt die Preise dieser Karte; Gegenstände kommen an, wenn der Spieler sie betritt.
- Änderungen gelten sofort, ein Neuladen ist nicht nötig.

**Dasselbe in der Datei** `cases/cases-templates.yml`. Die Befehle schreiben genau das; du kannst es von Hand ändern, danach `/ibe reload`:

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
    rewards:             # für Karten, die nicht in maps stehen
      - {rarity: common, weight: 25, money: 25, currency: rubies}
```

Beim Update bekommt jede Kiste einmalig die Zeile `maps: {}`. Leer heißt: überall gemeinsame Preise, genau wie bisher; deine Preise ändern sich nicht, die alte Datei bleibt als `cases-templates.yml.before-1.5.0`.

<a id="case-prize-types"></a>
### Was in eine Kiste kann

Jede Kiste — für Dollar oder für Rubine — kann all das enthalten. Eine Zeile in `rewards` ist ein Preis; `weight` ist seine Chance, `rarity` Farbe und Ansage:

```yaml
rewards:
  - {rarity: common, weight: 30, item: "DIAMOND:3"}                # ein Gegenstand (oder aus der Hand: /ibcase additem)
  - {rarity: common, weight: 25, money: 1000, currency: dollars}   # Geld jeder Währung
  - {rarity: rare, weight: 10, rank: vip, time: 7d}                # ein Rang für 7 Tage (ohne time — für immer)
  - {rarity: epic, weight: 5, key: donate, amount: 1}              # ein Schlüssel für eine andere Kiste
  - {rarity: epic, weight: 5, totem: luck, days: 3}                # ein magisches Totem für 3 Tage
  - {rarity: rare, weight: 8, xp: 15}                              # EP-Level
  - {rarity: legendary, weight: 1, name: "&bFly 3d", icon: FEATHER, commands: ["lp user %player% permission settemp essentials.fly true 3d"]}
    # beliebige Konsolenbefehle mit eigenem Namen und Symbol
  - {rarity: epic, weight: 3, rank: vip, time: 3d, money: 1000, currency: dollars}
    # mehrere Dinge in einem Preis
```

Eigene magische Totems gehören in den Abschnitt `totems` (`effects`, `sell-bonus`, `keep-inventory`, `days`), eigene Ränge in `ranks` (`weight`, `give`, `give-forever`).

<a id="case-keys"></a>
### Schlüssel

- **Virtuelle** Schlüssel liegen in der Datenbank: sie gehen nicht verloren und können nicht gestohlen werden. **Schlüssel-Gegenstände** kann man weitergeben, verkaufen und in eine Truhe legen; man kann sie nicht platzieren oder fälschen.
- `/ibcase keys` — deine Schlüssel, `/ibcase history` — deine letzten Preise. Ein Rechtsklick auf die Kiste mit ihrem Schlüssel in der Hand öffnet sie sofort.
- **Der Spenden-Shop verkauft Schlüssel-Items** für jede Kiste mit Schlüssel: `ibcase givekey %player% <Vorlage> 1 item` in `shops/shop.yml`. Schlüsselname und Shop-Texte folgen der Sprache des Spielers (`{key:donate}`, `{t:shop-price}`). Ohne `item` gibt der Befehl einen virtuellen Schlüssel — praktisch für Admins, Top-Belohnungen, Promo-Codes und Aufladungen auf der Website.
- Ein aus einer Kiste gewonnener Schlüssel ist **virtuell**: Der Chat schreibt „virtueller Schlüssel“ und sagt, wo er ist (`/ibcase keys`, das Kistenmenü).
- Ein Knopf, Hologramm oder NPC öffnet ein Kistenmenü: `/ibholo set <Name> click case:donate`, `/ibe open <Spieler> case:donate`.

<a id="case-prizes"></a>
### Preise, Ränge und Fairness

- Ein Preis ist ein Gegenstand (aus der Hand gespeichert, mit Name und Verzauberungen), Geld jeder Währung, ein Rang auf Zeit (`{rank: vip, time: 7d}`), ein Schlüssel für eine andere Kiste, ein magisches Totem, EP-Level oder beliebige Befehle.
- Ränge sind LuckPerms-Gruppen in `cases/cases-templates.yml` (`ranks`): Vip, Vip+, Premium, Deluxe, Legend, Ultra mit Gewichten 30–55. Benenne sie um und füge eigene hinzu; ein Rang auf Zeit nutzt `parent addtemp ... accumulate` und verlängert einen vorhandenen.
- Fällt ein Rang, der **niedriger** ist als der des Spielers, wird neu gezogen (`lower-rank: reroll`, Standard). Mit `lower-rank: compensate` bekommt der Spieler das Ausgegebene zurück — Schlüssel oder Geld — und kann noch einmal öffnen.
- Seit 1.3.6 gilt das auch für einen Rang, den der Spieler **schon hat**: er fällt nie doppelt. Im Kisten-Menü steht bei so einem Rang „✔ Hast du schon“ (oder „✔ Du hast einen höheren Rang“) und „Stattdessen gibt es einen anderen Preis“ (mit `compensate` — Schlüssel oder Geld zurück).
- Garantie (`pity`): nach N Öffnungen ohne epischen Preis ist der nächste episch oder besser. `daily-limit` — Öffnungen pro Tag, `free-every-hours` — eine kostenlose Öffnung.
- Der Preis wird vor der Animation gespeichert: verlässt der Spieler das Spiel oder stoppt der Server, bekommt er ihn beim nächsten Betreten.

<a id="totems"></a>
### Totems

Das normale **Totem der Unsterblichkeit** ist ein einfacher Preis. **Magische Totems** wirken, solange sie in der zweiten Hand liegen, und verschwinden nach ihren Tagen (`totems` in `cases/cases-templates.yml`):

| Totem | Wirkung |
|---|---|
| `luck` | Glück und **+20 % Geld** bei `/sell` |
| `miner` | Eile II |
| `night` | Nachtsicht |
| `speed` | Tempo II und Sprungkraft |
| `keeper` | irgendwo im Inventar: beim Tod bleiben Sachen und EP, das Totem zerbricht |

Totems kann man nicht werfen oder platzieren. Von Hand geben: `/ibcase givetotem <Spieler> luck 3`.

Aufgestellte Kisten werden in `cases/cases.yml` gespeichert, Inhalt und Preise in `cases/cases-templates.yml`. → [Einstellungen](CONFIG.de.md#cases) · [Vorlagentexte](#template-texts)

---

<a id="casino"></a>
## 17. Casino

Neun Spiele in einem Menü: `/casino` öffnet ein Fenster mit einem schönen Symbol für jedes Spiel — ein Klick öffnet das Spiel. Das Casino ist **standardmäßig an** (`casino.enabled: true`): Es ist Glücksspiel, schalte es aus (`false`), wo deine Regeln es nicht erlauben. Jedes Spiel lässt sich einzeln abschalten und hat eigenen Befehl, Aliase, Währung, Einsatzgrenzen und Schnelleinsatz-Knöpfe.

<a id="casino-games"></a>
### Die Spiele

| Spiel | Befehl | Gegen | So geht es |
|---|---|---|---|
| **Münzwurf** | `/coinflip` (`/cf`) | Spieler | Eine Tafel offener Wetten: `/cf 1000 heads` stellt eine Wette auf die Tafel, jeder kann sie in `/cf` annehmen. Direkte Herausforderung: `/cf <Spieler> <Betrag>`, der andere bekommt **[Annehmen] [Ablehnen]**. 50/50, die Münze dreht sich im Menü. |
| **Jackpot** | `/jackpot` (`/jp`) | Spieler | Alle zahlen in einen Topf ihrer Karte ein. Kommt der zweite Spieler, startet ein Timer (`duration-seconds`, 60). Deine Chance = dein Anteil am Topf: 750 von 1000 — 75%. Ein Rad aus Köpfen wählt den Gewinner. |
| **Schere, Stein, Papier** | `/rps <Spieler> <Betrag>` | Spieler | Herausforderung → Annahme → beide wählen im Menü (`pick-seconds`, sonst zufällig). Unentschieden gibt beide Einsätze zurück. |
| **Crash** | `/crash` | Server | Einsätze für `betting-seconds` (10), dann steigt der Multiplikator ×1.00, ×1.20, ×2.50… Auszahlen per Knopf oder `/crash cashout`, bevor es abstürzt. `/crash 1000 2` — automatisch bei ×2. |
| **Roulette** | `/roulette` | Server | Eine Drehung alle `round-seconds` (30). 15 Felder: 7 rot ×2, 7 schwarz ×2, 1 grün ×14. Wetten im Menü oder `/roulette red 500`. |
| **Minen** | `/mines` | Server | Ein 5×5-Feld, 1–24 Minen (`/mines 500 5`). Jedes sichere Feld erhöht den Multiplikator; jederzeit auszahlen. Eine Mine — der Einsatz ist weg. Menü schließen = auszahlen. |
| **Turm** | `/tower` | Server | 5 Etagen, auf jeder ist ein Feld eine Falle. Leicht — 4 Felder, mittel — 3, schwer — 2 (oben ×32 vor dem Vorteil). Nach jeder Etage auszahlen. |
| **Slots** | Klick auf einen Automaten | Server | Drei Walzen, drei gleiche oder ein Paar zahlen (Gewinntabelle im Menü). Automaten stehen auf Blöcken: Block ansehen, `/slots create <id>`. |
| **Blackjack** | `/blackjack` (`/bj`) | Server | Karte, Halten, Verdoppeln. Der Dealer zieht bis 17. Ein Sieg zahlt ×2, Blackjack 3:2, Unentschieden gibt den Einsatz zurück. |

Jeder Befehl ohne Argumente öffnet das Spielmenü mit Schnelleinsatz-Knöpfen (`quick-bets`) und «Eigener Betrag…» — der Betrag wird in den Chat geschrieben.

<a id="casino-limits"></a>
### Limits, Steuer und Fairness

- **Welche Karte.** Einsätze und Gewinne gehen auf die Karte, auf der der Spieler steht. Ein Hologramm, Knopf, NPC oder Automat mit Karte spielt auch im Hub für diese Karte: `/ibholo create casino virus`, `/ibholo create jackpot virus`, Knopf- oder NPC-Aktion `casino:crash:virus`, `/slots create lucky1 virus`, `/casino crash virus`. Das Casino-Menü zeigt die Karte. `casino.disabled-maps: [hub]` schließt das Casino für diese Karten.
- **Spiele pro Tag.** Jedes Spiel gegen den Server hat `daily-plays: 10` — 10 Runden am Tag pro Spieler. `0` — kein Limit. Spiele zwischen Spielern haben standardmäßig `0`. `ibeconomy.casino.unlimited` hebt das Limit für Spieler oder Gruppen auf.
- **Tägliches Verlustlimit.** `casino.daily-loss-limit` — wie viel ein Spieler am Tag in allen Spielen zusammen verlieren darf. `0` (Standard) — aus.
- **Steuer.** In Spielerspielen bekommt der Gewinner den Topf minus `fee-percent` (5%); die Gebühr geht in die [Staatskasse](#treasury) (`treasury.collect.coinflip` für den Münzwurf, `treasury.collect.casino` für Jackpot und SSP).
- **Vorteil des Servers.** `house-edge` (10%) bei Crash, Minen und Turm; Roulette zahlt nach `payout-red|black|green`; die Slot-Tabelle gibt langfristig ≈ 94,8% zurück (die Zahl steht im Slot-Menü). Symbole und Gewinne in `casino.slots.symbols`.
- **Währungen.** Standardmäßig nur die Hauptwährung. Rubine und andere Zusatzwährungen nur mit `casino.allow-extra-currencies: true` und der Währung in `currency` des Spiels.
- **Zweitkonten.** `block-alts: true` — man kann nicht gegen das eigene Zweitkonto spielen (gleiche IP).
- **Große Gewinne.** Ein Gewinn über `broadcast-win` (10 000) wird im Chat angekündigt.
- **Sicherheit.** Der Einsatz wird vor der Runde abgebucht, der Gewinn sofort gezahlt. Stoppt der Server mitten in einer Runde, kommt der Einsatz beim nächsten Login zurück. Casino-Geld steht im Verlauf als `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND` (Spieler) und `HOUSE_BET`, `HOUSE_WIN` (Server).

<a id="casino-slots"></a>
### Spielautomaten

1. Stell einen beliebigen Block hin, wo der Automat stehen soll: Werfer, Notenblock, verzierter Topf.
2. Sieh ihn an und tippe `/slots create lucky1`. Spieler klicken mit Rechtsklick und spielen.
3. `/slots list` — alle Automaten, `/slots delete lucky1` — entfernen. Solange der Automat existiert, lässt sich der Block nicht abbauen. Gespeichert in `casino-slots.yml`.

`play-by-command: true` — Spieler öffnen die Slots überall mit `/slots`.

<a id="casino-holograms"></a>
### Hologramme, Knöpfe und NPCs

| Vorlage | Zeigt | Beispiel |
|---|---|---|
| `casino` | Top 3 der Casino-Gewinner: ohne Karte — alle Karten, mit Karte — diese Karte (`/ibholo create casino virus`); Klick — Casino-Menü | `/ibholo create casino` |
| `coinflip` | offene Wetten und die größte; Klick — Tafel | `/ibholo create coinflip` |
| `jackpot` | Topf, Spieler und Timer einer Karte, letzter Gewinner; Klick — beitreten | `/ibholo create jackpot anarchy` |
| `crash` | aktueller Multiplikator und letzte Ergebnisse; Klick — spielen | `/ibholo create crash survival` |
| `roulette` | Zeit bis zur Drehung und letzte Farben; Klick — wetten | `/ibholo create roulette survival` |

- **Ein Knopf für jedes Spiel:** `/ibholo create crashbtn button casino:crash` — der Titel wird zum Spielnamen in der Sprache des Spielers. `casino` ohne Spiel — das ganze Menü.
- **Ein NPC-Croupier:** `/ibtrader create dealer croupier` — die Vorlage `croupier` öffnet das Casino-Menü. Für ein Spiel: `/ibtrader set dealer action casino:blackjack` — der Croupier trägt dann den Spielnamen in der Sprache des Spielers (außer du hast ihm einen eigenen Namen gegeben).
- **Andere Plugins** (Citizens, FancyNpcs, Menüs): `/ibe open %player% casino:roulette`.

<a id="casino-commands"></a>
### Befehle, Rechte, Platzhalter

| Befehl | Was er tut |
|---|---|
| `/casino` · `/casino <Spiel>` | Casino-Menü · ein Spiel öffnen |
| `/casino stats [Spieler]` | Gespielt, gewonnen, verloren, eingesetzt, Gewinn in jedem Spiel |
| `/coinflip [<Betrag> [heads\|tails]] \| <Spieler> <Betrag> [Seite] \| accept\|deny <Spieler> \| cancel \| toggle \| stats` | Münzwurf; `cancel` — eigene Wetten zurücknehmen, `toggle` — Herausforderungen ablehnen |
| `/jackpot [Betrag]` · `/rps <Spieler> <Betrag>` · `accept\|deny <Spieler>` | Jackpot, Schere-Stein-Papier |
| `/crash [Betrag [auto]] \| cashout` · `/roulette [<red\|black\|green> <Betrag>]` | Crash, Roulette |
| `/mines [Betrag [Minen]]` · `/tower [Betrag [easy\|medium\|hard]]` · `/blackjack [Betrag]` | Minen, Turm, Blackjack |
| `/slots create <id> [Karte]` · `delete <id>` · `list` | Spielautomaten (Admin) |

Rechte: `ibeconomy.casino` — das Menü; `ibeconomy.casino.<Spiel>` — ein Spiel (standardmäßig alle `true`; für den Münzwurf gilt auch das alte `ibeconomy.coinflip`); `ibeconomy.casino.admin` (op) — `/slots create|delete`; `ibeconomy.casino.unlimited` (niemand) — kein Tageslimit.

Platzhalter (`<Spiel>`: `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`):

| Platzhalter | Wert |
|---|---|
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` | Alle Spiele: Runden, Siege, Niederlagen, % Siege |
| `%ibeco_casino_wagered%` · `%ibeco_casino_profit%` | Alle Spiele: eingesetztes Geld, Gewinn (kann negativ sein) |
| `%ibeco_casino_<Spiel>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Dasselbe für ein Spiel |
| `%ibeco_casino_<Spiel>_plays_left%` | Übrige Spiele heute (`∞` — kein Limit) |
| `%ibeco_casino_loss_left%` | Wie viel heute noch verloren werden darf (`∞` — kein Limit) |
| `%ibeco_casino_top_<Spiel\|all>_<n>_name%` · `_value` | Top nach Gewinn, Platz `n` |
| `%ibeco_casino_top_map_<Karte\|all>_<n>_name%` · `_value` | Top einer Karte nach Gewinn (alle Spiele zusammen); `all` — alle Karten |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Offene Wetten auf der Tafel, die größte |
| `%ibeco_jackpot_pot[_<Karte>]%` · `_players` · `_left` · `_chance` | Jackpot einer Karte (oder deiner): Topf, Spieler, Sekunden, deine Chance % |
| `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Letzter Gewinner und Topf |
| `%ibeco_crash_multiplier[_<Karte>]%` · `_state` · `_players` · `_left` | Crash: Multiplikator, Zustand, Spieler, Sekunden bis Start |
| `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: letzte Ergebnisse, letzter Absturzpunkt |
| `%ibeco_roulette_left[_<Karte>]%` · `_players` | Roulette: Sekunden bis zur Drehung, Spieler |
| `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Roulette: letzte Zahlen, letzte Zahl und Farbe |

Geld-Platzhalter akzeptieren `_formatted` und `_short`. → [Einstellungen](CONFIG.de.md#casino)

> [!NOTE]
> **Umstieg von 1.3.2.** Der alte Abschnitt `coinflip:` wird beim ersten Start nach `casino.coinflip` verschoben (Befehl, Währung, Grenzen, Gebühr, Aliase). War der Münzwurf an, wird das Casino nur mit dem Münzwurf eingeschaltet; die anderen Spiele schaltest du selbst ein.

<a id="auction"></a>
## 18. Auktion und Post

`/ah` (auch `/auction`) — der Markt der Spieler, wie GlobalMarketPlus, aber **jede Karte hat ihre eigene Auktion**: Angebote auf Anarchy werden für Anarchy-Geld und nur auf Anarchy verkauft, die Steuer geht in die [Staatskasse](#treasury) dieser Karte. Im Hub (`auction.disabled-maps: [hub]`) öffnet sich die Auktion nicht — der Spieler sieht, auf welchen Karten sie läuft.

<p align="center"><a href="images/gallery/1.4.0-auction.png"><img src="images/gallery/1.4.0-auction.png" width="720"></a><br><sub>Das Auktionshaus einer Karte: Kategorien, Sortierung, meine Angebote, Post</sub></p>

<a id="auction-selling"></a>
### Verkaufen

Nimm den Gegenstand in die Hand und schreib:

| Befehl | Was passiert |
|---|---|
| `/ah sell 500` | Für 500 der ersten Währung aus `currencies` (Dollar) für `duration-hours` (48) eingestellt. |
| `/ah sell 500 32` | Nur 32 Stück vom Stapel in der Hand. |
| `/dmarket sell 40` · `/dmarket sell 40 16` | [Item in der Hand für Rubine anbieten](#donation-market) |
| `/ah bid 1000` | Eine Auktion mit Geboten: Startpreis 1000, läuft `bid-duration-hours` (24). |

- **Der Preis** liegt zwischen `price-limits.<Währung>.min` und `max` (`0` — ohne Grenze).
- **Die Einstellgebühr** `listing-fee-percent` (Standard 0) wird beim Einstellen und beim Ändern des Preises bezahlt und geht in die Staatskasse.
- **Die Steuer** wird vom Geld des Verkäufers nach der [Rang-Leiter](#auction-ranks) genommen.
- **Verbotene Gegenstände** — `blacklist` (Grundgestein, Barrieren, Befehlsblöcke, Spawner usw.). Sie lassen sich auch nicht per Post schicken.
- **Große Angebote im Chat:** `announce: true` und `announce-from: 1000` — ein Angebot ab 1000 wird auf seiner Karte angekündigt.

<a id="auction-buying"></a>
### Kaufen und bieten

`/ah` öffnet den Markt der Karte, auf der du stehst. Die Angebote liegen in der Mitte, die Knöpfe drumherum:

| Wo | Knopf | Was er tut |
|---|---|---|
| oben links | Buch | So funktioniert es, deine Steuer und dein Limit |
| oben Mitte | Kategorie · Sortierung · Suche | Kategorie: alles, Blöcke, Werkzeuge, Waffen, Rüstung, Essen, Tränke, Verzaubert, Sonstiges (Klick — weiter, Rechtsklick — zurück). Sortierung: neueste, günstigste, teuerste, endet bald. Suche — einen Teil des Namens in den Chat schreiben; Rechtsklick — zurücksetzen. |
| oben rechts | Barriere | Schließen |
| unten | Pfeile | Seiten; Shift+Klick — erste oder letzte Seite |
| unten | dein Kopf | Meine Angebote |
| unten Mitte | Papier | Seite und Zahl der Angebote; Klick — aktualisieren |
| unten | Lore | Post (Lore mit Truhe und grüner Rahmen, wenn etwas wartet) |

- **Festpreis:** Klick auf das Angebot → bestätigen → das Geld wird abgezogen, der Gegenstand kommt ins Inventar (wenn voll — in die Post). Der Verkäufer bekommt das Geld sofort, abzüglich Steuer, auch offline.
- **Gebote:** Klick auf ein Angebot mit Geboten — das Menü schlägt das nächste Gebot vor (`bid-step-percent`, 5% mehr); Rechtsklick — eigenes Gebot im Chat. Das Geld des Gebots wird zurückgehalten; wirst du überboten, kommt es sofort mit einer Nachricht zurück.
- **Anti-Snipe:** ein Gebot in den letzten `anti-snipe-seconds` (60) verlängert die Auktion um diese Zeit.
- **Ende der Auktion:** der Gewinner bekommt den Gegenstand in die Post dieser Karte, der Verkäufer das Geld abzüglich Steuer. Niemand hat geboten — der Gegenstand geht zurück in die Post des Verkäufers.
- `/ah player <Name>` — Angebote eines Spielers, `/ah search <Text>` — Suche nach Namen.

<a id="auction-my"></a>
### Meine Angebote

`/ah my` (oder der Kopf-Knopf) — alle deine Angebote auf allen Karten. Klick — Angebot entfernen (der Gegenstand geht in die Post), Shift+Klick — neuer Preis (nur Festpreis). Ein Angebot mit Geboten kann nicht entfernt oder neu bepreist werden.

<a id="auction-ranks"></a>
### Limits und Steuer nach Rang

`limits` (wie viele Angebote gleichzeitig) und `tax` (%) sind Leitern von Rechten. Alle Rechte und Gruppen funktionieren, nicht nur die mitgelieferten: ein Spieler mit mehreren bekommt das **größte** Limit und die **kleinste** Steuer; `default` gilt für alle anderen.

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
    "group.mycustom": 30     # deine eigene Gruppe
  tax:
    default: 5
    "group.vip": 4
    "group.legend": 2
    "group.ultra": 1
```

Schlüssel mit Punkt stehen in Anführungszeichen. `group.<Name>` ist das Gruppenrecht von LuckPerms; jedes andere Recht geht auch (`"myserver.trader": 10`).

<a id="mail"></a>
### Post und Pakete

`/ibmail` (auch `/mail`, `/parcels`) — der Briefkasten. Hierher kommen Gekauftes, das nicht passte, entfernte und abgelaufene Angebote, gewonnene Auktionen und Pakete. Jeder Gegenstand gehört zu einer Karte: abholen geht nur dort (im Hub siehst du, wo er wartet). Klick — nehmen, Trichter — alles nehmen, eine Notiz wirft der Rechtsklick weg. Beim Betreten sieht der Spieler, wie viele Gegenstände warten.

`/ibmail send <Spieler> [Notiz]` — den Gegenstand in deiner Hand einem Spieler (auch offline) auf der Karte schicken, auf der du stehst. `parcels: false` schaltet Pakete ab.

<a id="auction-admin"></a>
### Admin, Hologramme und NPCs

| Befehl | Was er tut |
|---|---|
| `/ah admin list [Spieler]` | Angebote (mit Nummern) |
| `/ah admin remove <id>` | Ein Angebot entfernen: der Gegenstand geht in die Post des Verkäufers, Gebote werden erstattet |
| `/ah admin clear <Spieler>` | Alle Angebote eines Spielers entfernen |

- **Hologramm:** `/ibholo create auction` — Angebote auf der Karte, deine Angebote und dein Limit, Post; Klick — `/ah`.
- **Knopf / NPC / andere Plugins:** Aktion `auction` (Markt) oder `mail` (Briefkasten): `/ibholo create button auction`, `/ibtrader set <id> action auction`, `/ibe open %player% mail`.
- Angebote und Post liegen in `auction-data.yml`; das Geld steht im Verlauf als `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`.

Rechte: `ibeconomy.auction` (alle) — `/ah` und `/ibmail`; `ibeconomy.auction.admin` (op) — `/ah admin`.

| Platzhalter | Wert |
|---|---|
| `%ibeco_auction_lots%` | Deine Angebote jetzt |
| `%ibeco_auction_limit%` | Dein Limit |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Gegenstände in der Post · `true`/`false` |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Angebote auf deiner Karte · auf allen Karten |

**Die Auktion einer anderen Karte aus dem Hub.** `/ah anarchy`, ein Hologramm `/ibholo create auction anarchy`, eine Knopf- oder NPC-Aktion `auction:anarchy` öffnen die Anarchy-Auktion von überall: ansehen, kaufen und bieten mit Anarchy-Geld; Gekauftes kommt in die Anarchy-Post. Einstellen geht nur auf der Karte selbst. Im Hub zeigt `/ah` Karten-Knöpfe im Chat. Das Hologramm mit Karte zeigt deren Angebote (`%ibeco_auction_total_anarchy%`), ohne Karte — alle.

**Hologramm der Top-Verkäufer:** `/ibholo create auction-top anarchy` — die besten Verkäufer auf Anarchy diesen Monat (verkaufte Angebote), Klick — die Anarchy-Auktion. In eigenen Vorlagen: `{stats:auction-month:5}` oder `{stats:auction-all:10}` (gesamt).

→ [Einstellungen](CONFIG.de.md#auction)

<a id="quests"></a>
## 19. Aufgaben

> [!TIP]
> **Einfacher mit der Maus (1.5.7):** `/ibe editor` → „Aufgaben, Jobs, Belohnungen“ → Aufgaben. [Schritt für Schritt](#editor-rewards).

`/quests` (auch `/tasks`) — jeden Tag bekommt ein Spieler `daily-count` (3) Aufgaben und jede Woche `weekly-count` (2) aus dem Pool in `game/quests.yml`. Jeder Spieler hat seine eigenen; sie bleiben den ganzen Tag oder die ganze Woche gleich. Eine erledigte Aufgabe zahlt sofort: Geld auf der Karte, auf der sie erledigt wurde, Befehle und Saisonpass-EP.

| Typ | Zählt | `filter` |
|---|---|---|
| `sell-money` | mit `/sell` verdientes Geld | — |
| `sell-items` | mit `/sell` verkaufte Gegenstände | — |
| `mine` | abgebautes Erz (Blöcke, die Geld bringen) | Material, z. B. `DIAMOND` (jedes Diamanterz) |
| `kill` | getötete Mobs (die Geld bringen) | Mob, z. B. `ZOMBIE` |
| `case-open` | geöffnete Kisten | ID der Kiste |
| `auction-sell` · `auction-buy` | in der Auktion verkauft · gekauft | — |
| `casino-play` · `casino-win` | Casino-Runden gespielt · gewonnen | Spiel: `crash`, `mines`… |
| `daily` | tägliche Belohnung abgeholt | — |
| `chop` · `auction-lot` · `helper` · `job-join` · `clan-join` · `privat-place` · `shop-buy` · `kit` · `menu` · `bank` · `pay` · `order` · `realty` · `map-visit` (1.5.7) | [Was zu tun ist](#newbie-path) | — |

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
      name: "8 Diamanten abbauen"  # oder {t:Schlüssel} aus lang
      icon: DIAMOND
      maps: [anarchy, survival] # leer — jede Karte
      reward:
        money: 400            # auf der Karte, wo erledigt
        currency: ""          # "" — quests.currency oder die Hauptwährung
        xp: 25                # Saisonpass-EP
        commands: ["ibcase givekey %player% rare 1"]
```

- Aufgaben zählen nicht auf `disabled-maps` (Hub) und außerhalb ihrer `maps`.
- Das Menü zeigt Fortschrittsbalken, Belohnungen und wann neue Aufgaben kommen; der Stern-Knopf öffnet den [Saisonpass](#season-pass).
- Hologramm `/ibholo create quests`, Knopf- oder NPC-Aktion `quests`.
- Geld steht im Verlauf als `QUEST`. Recht `ibeconomy.quests` (alle).

| Platzhalter | Wert |
|---|---|
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` | Tägliche erledigt · vergeben |
| `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Wöchentliche erledigt · vergeben |

**Jede Karte hat eigene Aufgaben.** Ein Spieler hat auf jeder Karte eigene Aufgaben und eigenen Fortschritt: Anarchy-Aufgaben zählen nur auf Anarchy, Geld kommt auf Anarchy. `quests.maps` — Karten mit Aufgaben (leer — alle), `disabled-maps` — ohne (Hub). Eine Aufgabe mit `maps:` gibt es nur auf diesen Karten. `/quests anarchy`, ein Hologramm `/ibholo create quests anarchy` oder die Aktion `quests:anarchy` öffnen die Aufgaben der Karte aus dem Hub; im Hub bietet `/quests` Karten-Knöpfe. Platzhalter nehmen eine Karte am Ende: `%ibeco_quests_daily_done_anarchy%`, `%ibeco_quests_map%` — der Kartenname.

**Hologramm der Besten bei Aufgaben:** `/ibholo create quests-top anarchy` — wer diesen Monat die meisten Anarchy-Aufgaben erledigt hat, Klick — die Anarchy-Aufgaben. In eigenen Vorlagen: `{stats:quests-month:5}` oder `{stats:quests-all:10}` (gesamt). Ohne Karte zeigt das Hologramm die Karte, auf der es steht.

→ [Einstellungen](CONFIG.de.md#quests)

<a id="season-pass"></a>
## 20. Saisonpass

`/pass` (auch `/battlepass`) — EP aus Aufgaben heben die Stufe: alle `xp-per-level` (100) EP eine Stufe. Jede Stufe hat zwei Belohnungen: die **kostenlose** für alle und die **Premium**-Belohnung für Spieler mit `premium-permission` (`group.vip` — VIP und jeder Rang, der es erbt). Eine Saison dauert einen Monat (`reset: monthly`, auch `weekly` oder `never`); danach beginnen EP und abgeholte Belohnungen von vorn.

**So steigt ein Spieler im Pass auf, Schritt für Schritt:**
1. Quests auf der Karte erledigen (`/quests`): jede Quest gibt Pass-XP (`reward.xp`), ein Event mit `quest-xp-multiplier` gibt mehr.
2. Alle `xp-per-level` XP gibt es eine neue Stufe; Menü und Hologramm zeigen Stufe und XP.
3. `/pass` öffnen (oder den Stern im Quest-Menü) und eine erreichte Belohnung anklicken. Die kostenlose gilt für alle, die Premium-Belohnung nur mit `premium-permission` — andere sehen sie gesperrt und können sie später nach dem Rangkauf holen, solange die Saison läuft.
4. Jede Belohnung gibt es einmal pro Saison. Mit einer neuen Saison beginnen XP und Belohnungen von vorn.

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

- Eine Belohnung: `money` + `currency` (`""` — Hauptwährung), `commands` (Konsole, `%player%`), `text` (Anzeige im Menü, `{t:Schlüssel}` und `{key:<Kiste>}` gehen), `icon`.
- Belohnungen werden im Menü per Klick abgeholt. Wohin das Geld geht, hängt von `pass.mode` ab (unten).
- `/pass addxp <Spieler> <EP>` — EP geben (Admin, z. B. aus einem Shop-Artikel oder einem Vote-Plugin).
- Hologramm `/ibholo create pass`, Knopf- oder NPC-Aktion `pass`. Geld steht im Verlauf als `PASS`.

Rechte: `ibeconomy.pass` (alle), `ibeconomy.pass.admin` (op).

| Platzhalter | Wert |
|---|---|
| `%ibeco_pass_level%` · `%ibeco_pass_max%` | Stufe · letzte Stufe |
| `%ibeco_pass_xp%` | EP in dieser Saison |
| `%ibeco_pass_season%` | Saison (`2026-12`) |

**Pro Karte oder einer für den Server** (`pass.mode`):

- `per-map` (Standard) — jede Karte aus `pass.maps` (leer — alle außer `disabled-maps`) hat ihren eigenen Pass: eigene EP (nur aus Aufgaben dieser Karte), eigene abgeholte Belohnungen, Geld dieser Karte. Nur auf Anarchy — `maps: [anarchy]`. Eigene Belohnungen für eine Karte: `map-levels.anarchy.<Stufe>.free/premium` (sonst die gemeinsamen `levels`).
- `server` — ein Pass: EP aus Aufgaben auf jeder Karte; Geld geht auf die Karte, auf der der Spieler die Belohnung anklickt, im Hub wählt er die Karte per Chat-Knopf.

`/pass anarchy`, ein Hologramm `/ibholo create pass anarchy` oder die Aktion `pass:anarchy` öffnen den Pass der Karte aus dem Hub. `/pass addxp <Spieler> <EP> [Karte]` — ohne Karte die aktuelle Karte des Spielers. Platzhalter nehmen eine Karte am Ende: `%ibeco_pass_level_anarchy%`, `%ibeco_pass_map%`.

<p align="center"><a href="images/gallery/1.4.0-quests-pass-events.png"><img src="images/gallery/1.4.0-quests-pass-events.png" width="720"></a><br><sub>Quests und Season Pass einer Karte · die Event-Liste im Menü und im Chat</sub></p>

→ [Einstellungen](CONFIG.de.md#season-pass)

<a id="economy-events"></a>
## 21. Wirtschafts-Events

Events nach Zeitplan: an bestimmten Tagen und Stunden wirken Multiplikatoren. Start und Ende werden im Chat angekündigt. Die Beispiele in `economy/economy-events.yml` sind aus — schalte die gewünschten ein.

| Einstellung eines Events | Was sie tut |
|---|---|
| `days` | `[SAT, SUN]`, `[FRI]`… leer — jeden Tag |
| `from` · `to` | `"18:00"` · `"22:00"` (Serverzeit; `"22:00"`–`"02:00"` geht über Mitternacht) |
| `earnings-multiplier` | Geld für Mobs und Erz ×N |
| `sell-multiplier` | `/sell`-Preise ×N |
| `quest-xp-multiplier` | Pass-EP aus Aufgaben ×N |
| `shop-discount` | Rabatt % im Spendenshop (der größte Rabatt des Spielers zählt) |
| `casino-edge-minus` | der Hausvorteil des Casinos ist um so viele % kleiner („Happy Hour") |
| `maps` | nur diese Karten; leer — alle |

```yaml
# plugins/IBEconomy/economy/economy-events.yml
economy-events:
  list:
    double-weekend:
      enabled: true
      name: "Doppeltes Wochenende"
      days: [SAT, SUN]
      from: "00:00"
      to: "23:59"
      earnings-multiplier: 2
      quest-xp-multiplier: 2
    friday-sale:
      enabled: true
      name: "Freitags-Sale"
      days: [FRI]
      from: "18:00"
      to: "22:00"
      shop-discount: 20
```

Hologramm `/ibholo create eco-event` — das laufende Event und seine Zeit oder das nächste.

| Platzhalter | Wert |
|---|---|
| `%ibeco_event_active%` · `%ibeco_event_on%` | Das laufende Event (leer, wenn keins) · `true`/`false` |
| `%ibeco_event_left%` | Zeit bis zum Ende |
| `%ibeco_event_next%` · `%ibeco_event_next_in%` | Das nächste Event · Zeit bis dahin |

**Die Event-Liste:** `/events` (`/ecoevents`, Recht `ibeconomy.events`), ein Klick auf das `eco-event`-Hologramm oder die Aktion `events` zeigen alle Events: welches läuft und wie lange noch, Tage, Stunden, Karten und Boni. `economy-events.click: chat` — im Chat, `menu` — ein Menü mit Symbolen.

<p align="center"><a href="images/gallery/1.4.0-holograms.png"><img src="images/gallery/1.4.0-holograms.png" width="720"></a><br><sub>Hologramme: Auktionshaus zweier Karten, Season Pass, Quests, Wirtschafts-Event, die besten Quest-Spieler und Verkäufer des Monats</sub></p>

→ [Einstellungen](CONFIG.de.md#economy-events)

<a id="main-menu"></a>
## 22. Hauptmenü

`/ibmenu` öffnet alle Funktionen in einem Fenster: Bank, Festgeld, Überweisung, Verlauf, Shop, Auktion, Aufgaben, Saisonpass, Casino, Top, tägliche Belohnung, Post, Immobilien, Umtausch, Kopfgelder, Lotterie. Oben stehen Kontostand und Karte; Tasten ausgeschalteter Funktionen sind ausgeblendet. Außerdem im Menü: Versicherung, Gemeinschaftskonten, Serverziele, /sell, Events, Geld zwischen Karten, Empfehlungen, Top-Preise, Ruhmeshalle.

<p align="center"><a href="images/gallery/1.5.2-ibmenu.png"><img src="images/gallery/1.5.2-ibmenu.png" alt="Das Menü /ibmenu, beide Seiten" width="800"></a><br><sub>Das Menü <code>/ibmenu</code>, beide Seiten</sub></p>

**Was Spieler sehen**
- **Server und Client 1.21.6 oder neuer** — ein echtes Minecraft-Fenster (Dialog) mit Tasten in Spalten. **Geld überweisen** öffnet ein Formular mit den Feldern „Spielername“ und „Betrag“ und der Taste **Bestätigen**. Kein Ressourcenpaket nötig.
- **Alle anderen** — Server unter 1.21.6, alter Client über ViaVersion, Bedrock-Spieler — bekommen ein Truhenmenü mit denselben Tasten. Eine Taste mit Feldern setzt den Befehl in die Chatzeile.
- Läuft auf Paper, Purpur, Folia, Spigot und Hybriden (Youer, Mohist, Arclight): das Fenster öffnet der Vanilla-Befehl `/dialog`.

**Funktionsfenster.** Ab 1.21.6 öffnen die Tasten auch Fenster: **Bank** (Stufe, Guthaben, Zinsen, einzahlen / abheben mit Betragsfeld, alles, Stufe erhöhen), **Festgeld** (Pläne, Einlage eröffnen — Plan aus Liste, Betrag eintippen, schließen), **Umtausch** (Paar aus Liste und Betrag), **Lotterie**, **Versicherung**, **Kopfgelder**, **Gemeinschaftskonten**, **Serverziele**, **tägliche Belohnung**, **Top**. `/bank` öffnet auch das Bankfenster. Bildschirme mit Items bleiben Truhen. `menu.dialog-screens: false` — alte Menüs.

**Admin-Bereich** — `/ibmenu admin` oder die Taste **Verwaltung** unten (Recht `ibeconomy.menu.admin`, OPs haben es): Spieler, Geld geben / abziehen / setzen (Formular), Spielerverlauf, Staatskasse, Hologramme, Händler, Sicherung, Update-Prüfung, Neuladen. Jede Taste braucht zusätzlich ihr eigenes Recht.

**Der Knopf „Zurück“ (1.5.4).** Unten in jedem Truhenfenster gibt es einen Knopf: Schritt für Schritt zurück ins vorige Fenster. Per Befehl oder NPC geöffnet — ins Hauptmenü dieser Karte, sonst ins Wirtschaftsmenü. Aus Admin-Fenstern in den Admin-Bereich. Aus: `menu.home-button: false`.

**Reihenfolge und Seiten (1.4.5).** Es gibt keine Slot-Nummern: Die Tasten folgen der Reihenfolge von `menu.buttons` (und `menu.admin.buttons`), ausgeblendete belegen keinen Platz. Soll deine Taste die dritte sein, setze sie an dritter Stelle in die Liste. Das Dialogfenster zeigt alle Tasten und scrollt. Die Truhe zeigt 28 Tasten pro Seite (4 Reihen à 7); bei mehr erscheinen Seiten: „← Vorherige Seite“ unten links, „Nächste Seite →“ unten rechts, die Seitenzahl im Titel. Bei 28 oder weniger gibt es keine Pfeile. Beispiel: 25 Standardtasten + 5 eigene = 30 → Seite 1 hat 28, Seite 2 hat 2.

**Admin-Tasten und Rechte.** Zuerst braucht der Spieler `ibeconomy.menu.admin` (sonst gibt es keine Taste **Verwaltung** und `/ibmenu admin` öffnet sich nicht), dann hat jede Taste ihr eigenes Recht — kein Recht, keine Taste. `ibeconomy.admin` enthält alle (wie ein OP).

| Taste | Recht |
|---|---|
| Spieler, Sicherung, Nach Updates suchen, Konfig neu laden | `ibeconomy.admin` |
| Geben, Abziehen, Kontostand setzen | `ibeconomy.eco` |
| Spielerverlauf | `ibeconomy.eco.history` |
| Staatskasse | `ibeconomy.treasury` |
| Hologramme | `ibeconomy.holo` |
| Händler | `ibeconomy.trader.admin` |

Beispiel: ein Moderator, der nur Geld geben und den Verlauf sehen darf (LuckPerms):
```
/lp group moder permission set ibeconomy.menu.admin true
/lp group moder permission set ibeconomy.eco true
/lp group moder permission set ibeconomy.eco.history true
```
Er sieht **Verwaltung** und darin nur Geben / Abziehen / Kontostand setzen und Spielerverlauf. Zum Testen OP entfernen (`deop <Name>` in der Konsole) und sich die Rechte geben. Das Recht einer Taste ändert man in `menu.admin.buttons.<Taste>.permission`.

**Eigene Tasten** — in `interface/menu.yml` → `menu.buttons` (und `menu.admin.buttons`):
```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  buttons:
    spawn:
      command: "spawn"
      icon: COMPASS
      title: "&aZum Spawn"
    gift:
      command: "pay {player} {amount}"
      inputs: [player, amount]
      title: "&dGeld schenken"
```

**Tasten nur für VIPs** — gib einer Taste `permission` (z. B. `permission: "group.vip"` und vergib es mit LuckPerms: `/lp group vip permission set group.vip true`): ohne das Recht ist die Taste weder im Fenster noch in der Truhe zu sehen. NPCs anderer Plugins (Citizens, ZNPCs...) öffnen das Menü mit dem Konsolenbefehl `ibe open %player% menu`.
`action` — jede Klickaktion (wie bei Hologrammen), `command` — ein Spielerbefehl, `inputs` — Fensterfelder. `style: chest` — Truhe für alle. Hologramme, Händler oder NPCs öffnen das Menü mit der Aktion `menu`. Ein Ressourcenpaket ist optional.

**Fenster oder Truhen?** Seit 1.5.5 sind alle Menüs normale Truhen: `menu.style: chest`. Für die Dialogfenster von Minecraft (1.21.6+) — `menu.style: auto` oder `/ibe editor` → „Dialogfenster“.

**Neuer Server mit einer Welt.** Plugin gerade installiert und nur `world` vorhanden: Die Uhr in Slot 9 und `/ibm` öffnen das Hub-Menü, ANARCHY und SURVIVAL darin die Menüs dieser Karten, und `/shop`, `/ibkit`, `/storage`, `/smith` gehen auch in deiner Welt, damit du alles ansehen kannst. Der Chat sagt, dass es die Karte noch nicht gibt. Wenn du so weit bist:

1. Welten erstellen, z. B. `/mv create survival normal` (Plugin Multiverse).
2. In `world-groups` in `config.yml` eintragen: `survival: [survival, survival_nether, survival_the_end]`.
3. Heißen deine Karten anders, trage sie in die Zeile `maps:` von `menus/survival.yml`, `menus/anarchy.yml`, `shops/server-shops.yml` ein.
4. `/ibe reload`. Ab jetzt geht alles nur auf den eigenen Karten.

Es bleibt bei einer Welt? Trage sie in `maps` von `menus/survival.yml` und des Survival-Shops ein: `maps: [world]`. Vorschau unnötig — `menu.one-world-preview: false`.

Kürzer gewünscht? `menu.command: menu` oder `menu.aliases: [menu, m]` — dann geht auch `/menu` (wenn kein anderes Plugin es nutzt).

→ [Einstellungen](CONFIG.de.md#main-menu)


---

<a id="custom-menus"></a>
## 23. Eigene Menüs (Ersatz für DeluxeMenus)

> [!TIP]
> **Einfacher mit der Maus (1.5.7):** `/ibe editor` → „Menüs“. [Schritt für Schritt](#editor-menus).

Eigene Menüs sind beliebige Truhenfenster, die du selbst gestaltest: welcher Gegenstand in welchem Slot, was darauf steht, was ein Klick tut. DeluxeMenus brauchst du dafür nicht mehr — **seine Dateien funktionieren bei uns unverändert**.

**Wo sie liegen.** Im Ordner `plugins/IBEconomy/menus/`. Eine Datei = ein Menü, Menüname = Dateiname: `menus/donate.yml` → Menü `donate`. Unterordner gehen auch: `menus/shop/ores.yml` → Menü `ores`. Beim ersten Start von 1.4.5 erscheinen vier fertige Menüs:

| Datei | Was es ist | Öffnen |
|---|---|---|
| `hub.yml` | Das Hub-Menü: VIRUS, OLD, PARTY GAMES sind Beispiele — Namen und Welten anpassen oder Blöcke löschen; ANARCHY und SURVIVAL öffnen die [Serverwahl](#map-menus). Die Uhr im Hub öffnet es. | `/hubmenu` |
| `shop-example.yml` | Ein Laden-Beispiel auf 2 Seiten: Erze, Essen, eine Ware für Rubine. | `/ibmenus open shop-example` |
| `example.yml` | **Ein Lehrbuch**: jede Option mit Kommentaren auf Englisch und Russisch. Fang hier an. | `/ibexample` |

**Die fertigen Menüs sind deine Vorlagen.** Das Plugin legt sie einmal in `menus/`; danach sind es normale Dateien — ändere sie, wie du willst. Nach jeder Änderung — `/ibmenus reload`.
- **Knopf entfernen** — den ganzen Block löschen: die Zeile mit dem Knopfnamen (z. B. `lottery:`) und alle eingerückten Zeilen darunter.
- **Verschieben** — `slot:` ändern (0–53, obere Reihe 0–8).
- **Text ändern** — eigenen Text statt `{t:key}` oder den Schlüssel in `lang/<Sprache>.yml` ändern.
- **Symbol ändern** — `material: DIAMOND` oder ein Kopf `basehead-...`.
- **Knopf hinzufügen** — einen Knopf kopieren, neuen Namen und freien `slot` geben.
- **Eigenes Menü** — neue Datei in `menus/` (Schritte unten) oder `example.yml` kopieren.

**Wie das Plugin die fertigen Menüs verfolgt (Datei `menus/.installed`).** Eine Dienstliste, nicht anfassen. Ein **unverändertes** Menü wird beim Plugin-Update selbst ersetzt; ein **geändertes** bleibt unangetastet; ein **gelöschtes** kommt nicht zurück. Werkszustand zurück: Menüdatei und ihre Zeile in `.installed` löschen, dann `/ibmenus reload`.

**Rechte für Menüs und Knöpfe (LuckPerms oder jedes Rechte-Plugin).**
- **Das ganze Menü** — `permission: menu.vip` in der Menüdatei: nur Spieler mit diesem Recht können es öffnen (`/lp group vip permission set menu.vip true`). `permission-message` — eigener Ablehnungstext.
- **Ein Knopf** — `permission:` am Knopf: nur mit Recht sichtbar. Mit `!` — umgekehrt, nur **ohne** Recht.
- **Bedingungen** — Knopf zeigen, Klick oder Öffnen nach Geld, Gegenständen, XP, Platzhaltern.
- Admins öffnen jedes Menü mit `/ibmenus open <Menü> [Spieler]` (`ibeconomy.menus.admin`).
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

**Befehle**

| Befehl | Was er tut | Recht |
|---|---|---|
| `/ibmenus open <Menü>` | Menü für dich öffnen | das `permission:` des Menüs |
| `/ibmenus open <Menü> <Spieler>` | Menü für einen Spieler öffnen (Konsole, NPCs anderer Plugins) | `ibeconomy.menus.admin` |
| `/ibmenus list` | Menüs und ihre Befehle | `ibeconomy.menus.admin` |
| `/ibmenus reload` | Dateien nach dem Bearbeiten neu laden (und neue Befehle registrieren) | `ibeconomy.menus.admin` |

Hologramm, Händler-NPC, `/ibmenu`-Knopf: die Aktion `open:<Menü>` — z. B. `/ibholo set welcome click open:hub`, `/ibtrader set bob action open:donate`. Citizens-NPCs: der Konsolenbefehl `ibmenus open donate %player%`.

**Schritt 1. Ein leeres Menü.** Erstelle `menus/donate.yml`:
```yaml
command: donate            # /donate opens the menu (a list works too: [donate, d])
title: "&6&lDonate"        # window title: &colours, &#FF8800, <gradient:#ff0000:#ffff00>text</gradient>
rows: 3                    # 1-6 rows (or size: 27)
frame: ORANGE_STAINED_GLASS_PANE   # a frame around the edges (or "" — none)
items: {}
```
Gib `/ibmenus reload` ein, dann `/donate` — ein leeres Fenster mit Rahmen öffnet sich.

**Schritt 2. Ein Knopf.** Slots zählen ab null: obere Reihe 0–8, zweite 9–17, dritte 18–26 und so weiter bis 53.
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
Zu wenig Rubine — der Spieler bekommt eine Nachricht, nichts wird ausgeführt.

**Verschiedene Klicks.** In `actions:` gibt es `left`, `right`, `shift-left`, `shift-right`, `middle` (Mausrad) und `any` (alles andere):
```yaml
  warp:
    slot: 11
    material: COMPASS
    name: "&aTeleports"
    actions:
      left: ["[player] spawn", "[close]"]
      right: ["[open] warps"]
```

**Alle Aktionen**

| Aktion | Was sie tut |
|---|---|
| `[player] Befehl` | Befehl als Spieler |
| `[console] Befehl` | Befehl als Konsole (`%player%` — der Name) |
| `[message] Text` · `[broadcast] Text` | Nachricht an den Spieler · an alle |
| `[actionbar] Text` · `[title] Titel;Untertitel` | Text über der Hotbar · auf dem Bildschirm |
| `[sound] SOUND [Lautstärke] [Tonhöhe]` | ein Sound (`UI_BUTTON_CLICK`, `ENTITY_PLAYER_LEVELUP`...) |
| `[open] Menü` | anderes Menü öffnen (wie `[openguimenu]` in DeluxeMenus) |
| `[back]` | zurück zum vorherigen Menü |
| `[next-page]` · `[prev-page]` | nächste · vorherige Seite |
| `[close]` · `[refresh]` | schließen · neu zeichnen (Kontostände aktualisieren) |
| `[action] Aktion` | jede IB-Economy-Aktion: `bank`, `pay`, `history`, `auction`, `mail`, `jobs`, `boosters`, `daily`, `quests`, `pass`, `top`, `casino:crash`, `case:donate`, `trader:<id>`, `job:<Beruf>`, `menu`... |
| `[takemoney] 500 [Währung] [Karte]` · `[givemoney] 500 [Währung] [Karte]` | Geld nehmen · geben (ohne Währung — Hauptwährung, ohne Karte — Karte des Spielers) |
| `[giveexp] 100` · `[takeexp] 5L` | Erfahrung (`L` — Level) |
| `[chat] Text` | der Spieler schreibt in den Chat |

Vor eine Aktion kannst du `<delay=20>` (20 Ticks = 1 Sekunde warten) und `<chance=50>` (läuft mit 50 % Chance) setzen: `"<delay=40><chance=10>[givemoney] 1000"`.

**Platzhalter.** In Namen, Beschreibung und Aktionen funktionieren `%player%` und alle PlaceholderAPI-Platzhalter. Unsere `%ibeco_…%` funktionieren **auch ohne PlaceholderAPI**: `%ibeco_balances%`, `%ibeco_balance_rubies_formatted%`, `%ibeco_daily_streak%`, `%ibeco_jobs%`, `%ibeco_booster%`... Texte `{t:key}` kommen aus `lang/<Sprache>.yml` in der Sprache des Spielers — ein Menü gleich in 10 Sprachen. `update-interval: 10` — das Fenster alle 10 Sekunden neu zeichnen.

**Gegenstände und Köpfe**
- `material: DIAMOND` — jeder Gegenstand; `amount: 16` — Anzahl.
- `head-self` — der eigene Kopf des Spielers **mit seinem Skin** (auch auf Offline-Servern), `head-Notch` — Kopf nach Name, `basehead-<base64>` — Kopf von einer Kopf-Seite (minecraft-heads.com, Feld „Value“), `texture-<id>` — nach Textur-ID.
- `enchantments: ["sharpness;5"]`, `glow: true`, `hide-attributes: true`, `hide-flags: true`, `model-data: 1001` (CustomModelData), `item-model: "mypack:coin"` (1.21.4+).
- `slots: [0, 8, "45-53"]` — ein Symbol in vielen Slots (Rahmen, Streifen).

**Wer einen Knopf sieht**
- `permission: group.vip` — nur mit dem Recht; `permission: "!group.vip"` — nur **ohne** (z. B. „VIP kaufen“, das nach dem Kauf verschwindet).
- `feature: jobs` — nur, wenn die IB-Economy-Funktion in der config.yml an ist.
- Zwei Symbole in einem Slot — das erste passende wird gezeigt, `priority` bestimmt die Reihenfolge (kleiner — zuerst). Siehe `daily-ready` und `daily-wait` in `example.yml`.

**Bedingungen (wie DeluxeMenus).** `view-requirement` — Symbol zeigen oder nicht, `click-requirement` (oder `left-click-requirement`...) — darf geklickt werden, `open-requirement` — darf das Menü geöffnet werden:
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
Typen: `has permission`, `has money` (`amount`, `currency`), `has item` (`material`, `amount`), `has exp` (`amount`, `level: true`), `string equals`, `string equals ignorecase`, `string contains`, `regex matches`, Vergleiche `>=` `<=` `==` `!=` `>` `<` (Felder `input` und `output`). `!` davor kehrt um: `"!has permission"`. `deny-commands` — bei Ablehnung, `success-commands` — bei Erfolg, `optional: true`, `minimum-requirements: 2`.

**Ladenwaren.** Ein Symbol mit `shop:` wird selbst zur Ware — die Preiszeilen werden automatisch angehängt:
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
Linksklick — 1 kaufen, Shift+Links — einen Stapel kaufen (`stack`, standardmäßig 64), Rechtsklick — 1 verkaufen, Shift+Rechts — einen Stapel verkaufen, Mittelklick — **alles** davon aus dem Inventar verkaufen. `buy: 0` — nicht im Verkauf, `sell: 0` — wird nicht angekauft. Das Geld ist das der Karte des Spielers oder das gemeinsame Guthaben (Rubine). Benannte oder verzauberte Gegenstände werden nicht angekauft.

**Schwankende Preise** (`custom-menus.dynamic-prices.enabled: true`): alle `step` (64) gekauften Stück steigt der Preis um `change-percent` (5 %), höchstens auf `max-percent` (200 %); alle 64 verkauften sinkt er, mindestens auf `min-percent` (50 %). Jede Stunde kehrt er um `recover-percent-per-hour` (10 %) zurück. Die Beschreibung zeigt „▲ Preis +10% (gefragt)“. `per-map: true` — jede Karte hat ihren eigenen Preis.

**Seiten.** Ein Symbol mit `page: 2` ist auf Seite 2, `page: 0` — auf allen Seiten. Blätterknöpfe nutzen `[prev-page]` und `[next-page]`. `{page}` und `{pages}` im Titel. Fertiges Beispiel — `shop-example.yml`.

**Umzug von DeluxeMenus — 3 Schritte**
1. Kopiere die Dateien aus `plugins/DeluxeMenus/gui_menus/` nach `plugins/IBEconomy/menus/`.
2. Entferne DeluxeMenus (sonst wollen beide dieselben Befehle) und starte neu (oder `/ibmenus reload`).
3. Öffne die Menüs mit ihren gewohnten Befehlen (`open_command`). Unterstützt: `menu_title`, `open_command`, `size`, `items`, `material` (und `basehead-`), `slot`/`slots`, `display_name`, `lore`, `left_click_commands`, `right_click_commands`, `shift_*`, `middle_click_commands`, `*_requirement`, `view_requirement`, `open_requirement`, `priority`, `[player]`, `[console]`, `[message]`, `[openguimenu]`, `[close]`, `[refresh]`, `[sound]`, `[takemoney]`, `[givemoney]`, `<delay=>`. Seit 1.4.6 funktionieren auch `args` und `[connect]`. Nicht unterstützt: nur `javascript`-Bedingungen — ersetze sie durch normale Bedingungen. Tipp: Ankäufer-Waren aus `[takemoney]`/`[console] give`/`checkitem` durch `shop: {buy, sell}` ersetzen — 1 Zeile statt 60.

**Ankäufer ohne NPC.** Die Aktion `trader:<Vorlage>` öffnet den Laden einer Händler-Vorlage direkt aus einem Menü, ohne NPC, auf der Karte des Spielers: `[action] trader:ore-buyer`, `trader:farmer`, `trader:fisher`, `trader:hunter`, `trader:lumberjack`, `trader:blacksmith`. Preise und Waren aus `shops/traders-templates.yml`.

**Zurück, Befehlsprüfung und Updates der fertigen Menüs.** `[back]` führt zum vorherigen Menü, auch nach dem Blättern; per Befehl geöffnet — ins Hauptmenü (Kartenmenü oder Wirtschaftsmenü). Die Bedingung `type: has command` + `command: hub` zeigt einen Knopf nur, wenn der Server den Befehl hat — z. B. einen Warp-Knopf nur zeigen, wenn es `/warp` gibt.

**Spawn, Hub und Welten ohne andere Plugins.** `[action] spawn` — der Befehl `/spawn`, falls vorhanden (CMI, EssentialsX), sonst der Spawnpunkt der aktuellen Welt (`/setworldspawn`). `[action] hub` — `/hub`, falls vorhanden, sonst Teleport in die Welt aus `menu.hub-world` (Standard `hub`, Groß-/Kleinschreibung egal). `[action] world:survival` — in jede Welt; so funktionieren die Welt-Knöpfe in `hub.yml`. Fehlt ein Befehl, sehen Admins einen Hinweis im Chat. Fertige Menüs, die du nicht bearbeitet hast, aktualisieren sich mit dem Plugin; bearbeitete und gelöschte bleiben. `example` und `shop-example` öffnen nur für Admins (`ibeconomy.menus.admin`).

**Menü-Argumente (1.4.6) — ein Menü statt zehn.** Ein Argument ist ein Wort, das der Spieler nach dem Menübefehl schreibt. Es landet im Menü anstelle von `{Name}`: im Titel, in Knopfnamen und Beschreibung, Aktionen und Bedingungen. Eine Datei für viele gleiche Menüs: `/shop ore-buyer`, `/shop farmer`.
- `args: [category]` — Liste der Argumentnamen. `/shop farmer` → `{category}` = `farmer`.
- Mehrere: `args: [target, amount]` → `/gift Steve 100`. Das letzte nimmt den Rest der Zeile.
- Zu wenige Wörter — der Spieler sieht die richtige Nutzung; `args-usage-message` — eigene Nachricht.
- Mit Argumenten öffnen: `[open] shop farmer`, `open:shop farmer` an Hologramm oder NPC, `open: shop farmer` am Menü-Gegenstand, `/ibmenus open shop <Spieler|-> farmer`.
- Seiten und `[back]` merken sich die Argumente. Nenne kein Argument `player` — `{player}` ist schon der Spielername.
- **Vorsicht:** Spieler können alles eintippen. Argumente in `[console]` nur in Admin-Menüs oder mit Bedingung prüfen (`regex matches`).

Beispiel 1 — ein Shop für alle Ankäufer:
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

Beispiel 2 — ein Menü mit zwei Argumenten (nur Admins):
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

**Auf einen anderen Server des Netzwerks (1.4.6).** `[connect] lobby` im Menü (oder die Aktion `connect:lobby` an Hologramm, NPC, Menü-Gegenstand) schickt den Spieler auf den Server `lobby` deines BungeeCord- oder Velocity-Netzwerks. Nichts einzurichten.

**Beispiel: NPCs am Spawn, die Menüs öffnen.** Drei NPCs um den Spawn: ein Zombie öffnet das Warp-Menü (`menus/warps.yml`), ein Creeper das Hauptmenü (`main`), ein Dorfbewohner den Shop (`menus/shop.yml`).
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
- Stell dich auf den Platz und schau zur Spawn-Mitte — der NPC schaut genauso. `look off` — kein Kopfdrehen.
- Verschieben: `/ibtrader move <id>`. Zusätzlicher Hinweis — `/ibtrader set <id> hint off`.
- NPCs mit Spieler-Skin — Citizens oder FancyNpcs mit dem Klickbefehl `ibmenus open shop <p>` (Citizens; FancyNpcs: `{player}`).
- Hologramm statt NPC: `/ibholo set <Name> click open:shop`; Kit per Klick: `action kit:daily`.

**Bedrock.** Bedrock-Spieler (Geyser) bekommen dieselben Menüs als Formular mit Knöpfen.

**Ein Menü für die Wirtschaft und eines je Karte.** Seit 1.5.4 gibt es kein gemeinsames „Hauptmenü" (`menus/main.yml`) mehr. `/ibmenu` — alle Wirtschaftsfunktionen. `/ibm` — das Menü der Karte, auf der du stehst (Anarchie, Survival oder dein eigenes mit `hand-item: true`); gibt es keins — das Hub-Menü. Deine alte `main.yml` liegt in `menus/before-1.5.4/`: Zurück? Verschiebe sie unter anderem Namen, z. B. `my.yml`, nach `menus/` und schreibe `home-menu: my` in die `config.yml`. Knöpfe mit `[open] main` funktionieren weiter: Sie öffnen das Kartenmenü oder das Hub-Menü.

**Ein Knopf nur in manchen Welten.** `worlds: [anarchy, anarchy_nether]` am Knopf — nur dort sichtbar; `if-world: anarchy_hub` — nur wenn es diese Welt gibt. Zwei Knöpfe dürfen denselben Platz haben: der mit kleinerer `priority` gewinnt. `[action] world:anarchy_hub 5` — Teleport nach 5 Sekunden Stillstehen; Bewegung oder Schaden bricht ab.

**Hub und Geld.** Auf Karten ohne Verdienst (`no-income-maps`, meist der Hub) zahlen Menüs kein Geld dieser Karte aus: `[givemoney]` ohne Karte und der Verkauf von `shop:`-Waren melden „hier kann man nichts verdienen“. Für eine bestimmte Karte: `[givemoney] 100 dollars virus`.

**Namen in der Sprache des Spielers.** Schreib `{t:key}` ins Menü — der Text kommt aus `lang/<Sprache>.yml`. Fertige Schlüssel: `cmx-main`, `cmx-classic`, `cmx-title-modes`, `cmx-title-hub`, `cmx-title-survival`, `cmx-title-anarchy`, `cmx-title-map`, `cmx-title-warps`, `cmx-shop`, `cmx-spawn`, `cmx-hub`, `cmx-rtp`, `cmx-go-world`, `cmx-click-go`, `cmx-back`, `cmx-close`... (vollständige Liste am Ende von `lang/de.yml`, Zeilen `cmx-`).

→ [Einstellungen](CONFIG.de.md#custom-menus)

<a id="jobs"></a>
## 24. Berufe

> [!TIP]
> **Einfacher mit der Maus (1.5.7):** `/ibe editor` → „Aufgaben, Jobs, Belohnungen“ → Jobs. [Schritt für Schritt](#editor-rewards).

Ein Spieler nimmt einen Job an und verdient Geld und Berufs-EP beim normalen Spielen: Bäume fällen, abbauen, ernten, jagen, angeln. Mit der Stufe steigt der Lohn.

**Berufe ab Werk**

| Beruf | Bezahlt für | Beispiel |
|---|---|---|
| Holzfäller (`woodcutter`) | Stämme, Stängel, Holz abbauen | Eiche 1.5$ |
| Bergarbeiter (`miner`) | Stein, Tiefenschiefer, alle Erze | Diamanterz 20$, Tiefenschiefer-Diamant 25$, Antiker Schrott 50$ |
| Bauer (`farmer`) | **reife** Pflanzen ernten: Weizen, Karotten, Kartoffeln, Rote Bete, Netherwarze, Kakao, Kürbis, Melone, Zuckerrohr | Kürbis 1.5$ |
| Jäger (`hunter`) | feindliche Mobs töten | Enderman 8$, Magier 25$, andere 1$ |
| Fischer (`fisher`) | Fische mit der Angel fangen | Tropenfisch 12$ |
| Bauarbeiter (`builder`) (1.5.4) | Baue mit Brettern, Ziegeln, Glas und Beton. Dieselbe Stelle zählt nur einmal. | `BRICKS` 0.3$ |
| Erdarbeiter (`terraformer`) (1.5.4) | Grabe Erde, Sand, Kies und Ton. | `CLAY` 0.6$ |
| Waffenschmied (`weaponsmith`) (1.5.4) | Stelle Schwerter, Bögen, Werkzeug und Rüstung her. | `DIAMOND_SWORD` 12$ |
| Verzauberer (`enchanter`) (1.5.4) | Verzaubere Dinge am Zaubertisch. Je mehr Level er verlangt, desto mehr Lohn. | 1 Level 0.4$ |

**So bekommt ein Spieler einen Job**
- `/jobs` — das Berufe-Menü: was es zahlt, deine Stufe. **Linksklick** — anfangen, **Rechtsklick** auf deinen — kündigen.
- `/jobs join miner`, `/jobs quit miner`.
- **Bei einem NPC.** Der Admin stellt einen Arbeitgeber auf (auf der Stelle stehend): `/ibtrader create forester job-woodcutter` (auch `job-miner`, `job-farmer`, `job-hunter`, `job-fisher`, `job-builder`, `job-terraformer`, `job-weaponsmith`, `job-enchanter`). Der Spieler klickt den NPC — eingestellt. Klickt er nochmal — er sieht seine Stufe und „innerhalb von 6 Sekunden erneut klicken zum Kündigen“. `/ibtrader create jobs job-center` — ein „Arbeitsamt“, das das Menü aller Berufe öffnet. Eigener NPC: `/ibtrader set <id> action job:farmer`.

**Geld und Stufen**
- Geld ist die Währung `jobs.currency` (leer — Hauptwährung) auf der Karte, auf der gearbeitet wird. Ausgezahlt einmal pro Minute als eine Verlaufszeile (und beim Verlassen); über der Hotbar steht `Bergarbeiter +20$ | EP 120/300`.
- EP: jeder 1$ Lohn gibt `xp-per-money` EP. Stufe 2 braucht `xp-base` (100), danach `xp-base × Stufe^xp-power`. Maximum `max-level` (50).
- Jede Stufe gibt **+5 %** Lohn (`level-bonus-percent`): auf Stufe 11 verdient ein Bergarbeiter 50 % mehr.
- Stufen-Belohnungen sind Befehle:
```yaml
# plugins/IBEconomy/game/jobs.yml
jobs:
  list:
    miner:
      level-commands:
        10: ["give %player% diamond_pickaxe 1", "broadcast %player% is a level 10 miner!"]
        25: ["lp user %player% permission set kits.miner true"]
```
- Booster (`applies-to: jobs`) und „Geld ×2“-Events gelten auch für Berufe.

**Grenzen und Schutz**
- `max-jobs: 1` — Berufe gleichzeitig; mehr per Recht: `max-jobs-permissions: {ibeconomy.jobs.vip: 2}`.
- `rejoin-cooldown-minutes: 30` — nach dem Kündigen gibt es erst nach 30 Minuten einen neuen Job.
- `keep-level: true` — kündigen und zurückkommen — die Stufe bleibt.
- Nicht bezahlt: von Spielern gesetzte Blöcke, unreife Pflanzen, Spawner- und Ei-Mobs, Kreativ, Karten in `disabled-maps` (Hub).

**Eigener Beruf** — in `jobs.list` hinzufügen:
```yaml
    builder:
      name: "&e&lBuilder"
      description: "&7Place blocks — get money"
      icon: BRICKS
      place:
        "*": 0.05          # any block
        "*_CONCRETE": 0.2  # any concrete
```
Arbeitsarten: `break`, `harvest`, `kill`, `fish`, `place`. Schlüssel ist Gegenstand/Block/Mob; `*_LOG` — eine Maske, `*` — alles andere.

Platzhalter: `%ibeco_jobs%`, `%ibeco_job_miner_level%`, `%ibeco_job_miner%` (true/false).

→ [Einstellungen](CONFIG.de.md#jobs)

<a id="boosters"></a>
## 25. Booster

Ein Booster ist „Verdienst ×2 für 30 Minuten“. Er wirkt auf Mob-/Erzgeld, `/sell` und Berufe (`applies-to: [earnings, sell, jobs]`).

**Spieler:** `/booster` — ein Menü: was gerade läuft, alle Booster mit Preis und Zeit, Klick zum Kaufen. `/booster buy x2`.

**Fertige Booster:**

| id | Faktor | Zeit | Preis |
|---|---|---|---|
| `x1_5` | ×1.5 | 30 min | 5000 normales Geld |
| `x2` | ×2 | 30 min | 15000 normales Geld |
| `x2-rubies` | ×2 | 60 min | 30 Rubine |

**Eigener Booster** — in `boosters.list`:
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
**Regeln:** derselbe Faktor nochmal — die Zeit addiert sich; ein größerer ersetzt; ein kleinerer kann nicht gekauft werden, solange ein größerer läuft. `stack: true` — persönlich und global multiplizieren sich (×2 × ×2 = ×4), `false` — der größere gilt. `to-treasury: true` — Geld für Booster geht in die Staatskasse.

**Admins:** `/booster give <Spieler> <id> [Minuten]` — vergeben (Vote-Belohnung, Spende), `/booster clear <Spieler>` — entfernen.

Platzhalter: `%ibeco_booster%`, `%ibeco_booster_left%`, `%ibeco_booster_global%`, `%ibeco_booster_global_left%`, `%ibeco_booster_total%`. Hologramm, NPC, Knopf: die Aktion `boosters`.

→ [Einstellungen](CONFIG.de.md#boosters)

<a id="top-statues"></a>
## 26. Top-Statuen

Rüstungsständer mit den Skins der reichsten Spieler und einer Beschriftung: Platz, Name, Betrag. Sie aktualisieren sich selbst, wenn sich die Rangliste ändert.

**Ein Podest aus drei Statuen aufstellen**
1. Stell dich dorthin, wo **Platz 1** sein soll, und **schau dorthin, woher die Spieler kommen** (die Statuen schauen genauso).
2. Gib `/ibstatue podium spawn` ein.
3. Drei Statuen erscheinen: Platz 1 an deiner Stelle (Goldrüstung), Platz 2 links davon (Eisen), Platz 3 rechts (Bronze), von vorne gesehen. Abstand — `podium-spacing` (2 Blöcke), Höhe jeder — `podium-heights: [0.5, 0.25, 0]`.

**Weitere Befehle** (Recht `ibeconomy.statues.admin`)

| Befehl | Was er tut |
|---|---|
| `/ibstatue podium <Name> [Währung] [Karte\|-] [stand\|head]` | drei Statuen auf einmal (`<Name>-1`, `-2`, `-3`) |
| `/ibstatue set <Name> <Platz> [Währung] [Karte\|-] [stand\|head]` | eine Statue für jeden Platz: `/ibstatue set fourth 4` |
| `/ibstatue move <Name>` | Statue an deine Stelle verschieben |
| `/ibstatue remove <Name>` | Statue entfernen (bei einem Podest — alle drei) |
| `/ibstatue list` · `/ibstatue update` | Liste · jetzt aktualisieren |

Beispiele: `/ibstatue podium rich rubies` — Rubin-Rangliste; `/ibstatue podium anarchy dollars anarchy` — Dollar-Rangliste der Anarchie, auch wenn die Statuen im Hub stehen; `/ibstatue podium heads - - head` — große Köpfe statt Ständer.

**Aussehen** (`top-statues` in der holograms/top-statues.yml): `style: stand` oder `head` (`head-scale`), `armor: false` — ohne Rüstung, `lines` — Beschriftung (`{color}`, `{place}`, `{name}`, `{amount}`, `{currency}`, `{map}`), `colors` — Farbe jedes Platzes. Skins kommen aus `heads.yml` — das Plugin merkt sich den Skin beim Betreten, also gibt es auch auf Offline-Servern echte Gesichter. Ein leerer Platz zeigt einen Schädel und „noch niemand“.

**Eine Statue im Hub.** Auf einer Karte ohne eigenes Geld (Hub) gib an, welche Rangliste: `/ibstatue podium spawn dollars virus`. Ohne Karte listet der Befehl die Karten auf.

**Beliebig viele Podeste auf allen Karten.** Jedes Trio hat seinen Namen; neue entfernen nie alte (wie Hologramme). Am einfachsten ohne Namen: `/ibstatue podium` — Name und Geld von der Karte, auf der du stehst. Im Hub sag, welche Karte gezeigt wird, und setz `-` statt eines Namens: `/ibstatue podium - dollars virus`, `/ibstatue podium - dollars old`. Name vergeben — die neuen bekommen eine Nummer (`virus_2`), die alten bleiben; das Plugin nennt den neuen Namen. Verschieben: `/ibstatue move <Name>`; entfernen: `/ibstatue remove <Name>`; Liste: `/ibstatue list`.

<a id="whole-server"></a>
**Statuen und Bestenlisten über alle Karten (1.5.7).** Der Kartenknopf oben in den Fenstern „Top-Statuen aufstellen“ und „Hologramm oder Knopf aufstellen“ schaltet um: wo Sie stehen → **ganzer Server** → jede Karte. Im Hub ist „ganzer Server“ gleich gewählt.

- **Ganzer Server:** Dollar werden über alle Karten addiert, Kills, Spielzeit und Clans auch. Was nur eine Karte zeigen kann (Kasse der Karte, Börsenpreise, Jackpot…), wird grau: dafür eine Karte wählen.
- **Wo Sie stehen**, im Hub: Grau ist, was es dort nicht gibt, zum Beispiel Dollar.
- **Rubine** und jede Währung mit einem Konto für den ganzen Server (`per-world-group: false`) zeigen immer den ganzen Server, egal wo die Statue steht.
- **Die Statue steht schon:** `/ibe editor` → „Top-Statuen“ → anklicken → Karte. Es ändert sich gleich für das ganze Podest.
- Per Befehl: `/ibstatue podium rich dollars all`.

→ [Einstellungen](CONFIG.de.md#top-statues)


---

<a id="menu-items"></a>
## 27. Menü-Gegenstände (Ersatz für ItemJoin)

> [!TIP]
> **Einfacher mit der Maus (1.5.7):** `/ibe editor` → „Menüs“ → „Das Menü-Item in der Hand“. [Schritt für Schritt](#editor-menus).

IB Economy gibt Spielern selbst einen Hotbar-Gegenstand, der ein Menü öffnet — wie das Plugin ItemJoin. Jede Karte kann ihren eigenen haben: im Hub öffnet eine Uhr das Hub-Menü, auf Survival das Survival-Menü, auf Anarchy das Anarchy-Menü. Rechtsklick, Linksklick oder ein Klick im Inventar öffnet das Menü. ItemJoin kann danach weg.

**Was sofort funktioniert, ohne Einstellungen**
- In den Welten `hub`, `lobby`, `spawn` hat der Spieler im letzten (9.) Hotbar-Slot eine Uhr **„Hub-Menü“** — sie öffnet `menus/hub.yml` (`/hubmenu`).
- Auf den Anarchie-Karten eine Uhr **„Anarchie“**, auf den Überleben-Karten **„Überleben“** (1.5.4): Sie öffnen `menus/anarchy.yml` und `menus/survival.yml`. Beim Update werden sie selbst ergänzt oder umgestellt; Gegenstände anderer Karten bleiben unberührt.
- In allen anderen Welten — eine Uhr, sie öffnet das Hub-Menü.
- **Gegeben** beim Betreten, beim Weltwechsel und nach dem Respawn. Hat der Spieler ihn schon, kommt kein zweiter: Er bleibt, wo der Spieler ihn hingelegt hat, auf jeder Karte und auch nach dem Tod.
- **Verschiebbar** im eigenen Inventar. Nicht in Truhe, Werkbank oder Rahmen, nicht platzierbar. Im Inventar öffnet ein Rechtsklick das Menü.
- **Q blendet ihn aus** — in der Hand oder im Inventar: Der Gegenstand ist weg, der Slot frei, nichts fällt auf den Boden. Das Menü öffnet weiter mit `/ibm`, und bei jedem Betreten einer Karte ist er von selbst wieder da (1.5.6).
- **Slot 9 belegt?** Er kommt in einen beliebigen freien Slot. Kein Platz — die Sachen des Spielers bleiben unangetastet: Nur er bekommt eine Nachricht im Chat, und der Gegenstand erscheint von selbst, sobald ein Slot frei ist (1.5.6).
- Namen und Beschreibungen in der Sprache des Spielers (`{t:key}`).

So steht es in der `interface/menu-items.yml` (der Abschnitt `menu-items` wird beim Update auf 1.4.5 selbst ergänzt):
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

**Schritt 1. Weltnamen herausfinden.** Gegenstände hängen an **Welten**, nicht an IB-Economy-Karten. Der Weltname ist ihr Ordnername (`hub`, `world`, `survival_nether`...). Anzeigen: `/mv list` (Multiverse), die Ordner des Servers, oder einen Welt-Knopf für eine fehlende Welt drücken — das Plugin listet alle Welten. Eine Karte hat meist 3 Welten: normal, `_nether`, `_the_end` — alle drei eintragen. Seit 1.5.4 genügt der Kartenname: `worlds: [anarchy]` umfasst auch Nether, Ende und Hub.

**Schritt 2. Ein eigener Gegenstand pro Karte.** Ein Beispiel für einen Server mit Hub, Survival und Anarchy. Jeder Gegenstand ist ein eigener Block in `items:`; den Blocknamen wählst du frei. Die Menüs `survival` und `anarchy` sind fertige Dateien in `menus/`.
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
Speichern und `/ibe reload` eingeben (oder neu starten) — die Spieler bekommen die neuen Gegenstände sofort.

**Wie das Plugin den Gegenstand wählt**
- Für jeden Slot zuerst ein Gegenstand, dessen `worlds` die Welt des Spielers direkt nennt.
- Gibt es keinen — der Gegenstand mit `worlds: ["*"]` für denselben Slot. `"*"` heißt also „alle anderen Welten“.
- `except-worlds` — dort nie.
- Gegenstände in verschiedenen Slots stören sich nicht.
- Weltwechsel — der alte wird entfernt, der der neuen Welt gegeben.

**Einstellungen eines Gegenstands (`menu-items.items.<name>`)**

| Einstellung | Was sie tut |
|---|---|
| `worlds` | Welten; `"*"` — alle anderen |
| `except-worlds` | Welten ohne Gegenstand |
| `slot` | 0–8 — Hotbar (8 — letzter), 9–35 — Inventar |
| `material` | `CLOCK`, `COMPASS`, `NETHER_STAR`... |
| `name` · `lore` | Name und Beschreibung: `&`-Farben, `&#FF8800`, `{t:key}`, Platzhalter |
| `glow` · `model-data` | Leuchten · CustomModelData |
| `open` | welches Menü: Dateiname aus `menus/` ohne `.yml` |
| `action` | statt `open` — jede Aktion: `menu`, `jobs`, `bank`, `"command: spawn"`, `world:survival` |
| `permission` | nur mit diesem Recht |
| `enabled` | `false` — vorübergehend aus |

**Allgemeine Einstellungen (`menu-items`)**

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `enabled` | `true` | Funktion an/aus |
| `give-on` | `[join, world-change, respawn]` | wann geben |
| `delay-ticks` | `4` | Verzögerung nach dem Betreten (20 = 1 s) |
| `held-slot` | `-1` | welchen Slot danach wählen (`-1` — nicht) |
| `protect` | `true` | nicht in Truhen, nicht platzierbar; bleibt beim Tod |
| `movable` | `true` | im eigenen Inventar verschiebbar; `false` — immer in seinem Slot |
| `hide-on-drop` | `true` | Q blendet den Gegenstand aus, nichts fällt zu Boden; `false` — nicht wegwerfbar |
| `hidden-until` | `world-change` | wann ein ausgeblendeter Gegenstand zurückkommt: `world-change` — bei jedem Betreten einer Karte, `join` — erst beim nächsten Beitritt (1.5.6) |
| `left-click` | `true` | auch Linksklick öffnet |
| `open-from-inventory` | `true` | Rechtsklick auf den Gegenstand im Inventar öffnet das Menü (`movable: false` — jeder Klick) |
| `replace-old-items` | `true` | alten ItemJoin-Gegenstand in diesem Slot ersetzen |
| `disabled-gamemodes` | `[SPECTATOR]` | Modi ohne Gegenstände |

**Weitere Beispiele (in `items:` einfügen).** Ein Kompass mit Warp-Befehl, eine Truhe nur für VIPs, ein Goldbarren mit dem Economy-Menü überall außer in der Event-Welt:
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

**Was von ItemJoin ersetzt wird.** Menü-Gegenstände vollständig (dieser Abschnitt). Normale Gegenstände zum Behalten (Kits beim ersten Betreten, tägliche Geschenke) — seit 1.4.6 in den [Kits beim Betreten](#join-kits). **Nicht ersetzt:** Abklingzeiten und seltene ItemJoin-Funktionen.

**Umzug von ItemJoin — Schritt für Schritt**
1. `plugins/ItemJoin/items.yml` öffnen und für jeden Gegenstand einen Block in `menu-items.items` anlegen (Tabelle unten).
2. Die Menüs, die ItemJoin öffnete (DeluxeMenus), nach `plugins/IBEconomy/menus/` kopieren — sie funktionieren unverändert.
3. ItemJoin entfernen, neu starten. Alte Sterne in den Inventaren werden selbst ersetzt (`replace-old-items`).

Was wohin: `id` → `material`; `slot` → `slot`; `name` → `name`; `lore` → `lore`; `enabled-worlds` → `worlds`; `interact` mit Menübefehl → `open: <Menüname>`; anderer Befehl → `action: "command: <Befehl>"`; `permission-node` → `permission`; `itemflags` — schon aktiv (`protect: true`).

Vorher in ItemJoin → jetzt in IB Economy:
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

**Häufige Fragen**
- **Kein Gegenstand.** Weltnamen in `worlds` prüfen, `menu-items.enabled: true`, dann `/ibe reload`. Zuschauer bekommen keinen.
- **Im Slot liegt schon etwas.** Bleibt liegen — der Gegenstand kommt in den ersten freien Slot.
- **Menü öffnet nicht.** Der Name in `open` muss einer Datei in `menus/` entsprechen. Liste: `/ibmenus list`.
- **Zwei Gegenstände in einer Welt.** Verschiedene `slot`.
- **In einer Welt entfernen.** Welt in `except-worlds`.
- **Alles aus.** `menu-items.enabled: false`.

→ [Einstellungen](CONFIG.de.md#menu-items)


---

<a id="join-kits"></a>
## 28. Kits: beim Betreten, per Befehl und per Klick

Normale Gegenstände, die **der Spieler behält**: Starter-, Tages-, VIP- und bezahltes Kit. Kits liegen in einer eigenen Datei `plugins/IBEconomy/game/kits.yml` (jede Option beschrieben, 4 Beispiele, aus). In `config.yml` (`join-kits`) nur Allgemeines. Nach Änderungen — `/ibkits reload`.

**Drei Wege zum Kit**
- **Von selbst beim Betreten** — `on-join: true`.
- **Per Befehl** `/ibkit <Kit>`; `/ibkit` — Liste und Wartezeit. Recht `ibeconomy.kit`.
- **Per Klick** auf Hologramm, NPC oder Menüknopf — Aktion `kit:<Kit>` (`/ibholo set welcome click kit:daily`).

**Kit-Einstellungen**
- `repeat-hours` — Abklingzeit: `0` — einmal, `24` — täglich, `-1` — unbegrenzt.
- `per-map` — getrennt pro Karte.
- `price` + `currency` — Preis (Geld der Karte, in die Staatskasse).
- `permission`, `worlds`, `except-worlds`, `on-join`, `claim`.
- `items` — wie Menüknöpfe, dazu `color` für Lederrüstung und `unbreakable`.
- `actions`, `message`. Die Markierung liegt in der Plugin-Datenbank.

**Beispiel `game/kits.yml`**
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

**Countdown-Platzhalter.** `%ibeco_kit_<Kit>%` — Wartezeit, „Bereit“ oder „Erhalten“; `%ibeco_kit_<Kit>_ready%` — true/false. Hologramm-Beispiel:
```yaml
# a hologram: click — the kit, the last line — the countdown
click: kit:daily
text:
- '&b{t:hs-kit-click}'
- '%ibeco_kit_daily%'
- '&#F0B318{t:hs-kit-buy} - /ibkit daily-pay'
```

**Umzug von CMI-Kits**
1. `/ibkits import cmi` — findet `plugins/CMI/Kits` selbst (oder `/ibkits import cmi <Pfad>`).
2. Jedes CMI-Kit wird ein Kit: Gegenstände, Verzauberungen, Farben, `Delay` → `repeat-hours`, `MoneyCost` → `price`, Recht, Befehle → Aktionen.
3. Vorhandene werden nicht überschrieben; ersetzen — `overwrite`.
4. In Hologrammen: `command:kit startib` → `kit:startib`, `%cmi_user_kitcd_startib%` → `%ibeco_kit_startib%`, `/kit startpay` → `/ibkit startpay`.

**Admin-Befehle (`ibeconomy.kits.admin`)**
- `/ibkits list`, `/ibkits reload`.
- `/ibkits give <Spieler> <Kit>`.
- `/ibkits reset <Spieler> <Kit>`.
- `/ibkits import cmi [Datei] [overwrite]`.

**Update von 1.4.6.** Kits aus `config.yml` (`join-kits.kits`) ziehen beim ersten Start von 1.4.7 selbst nach `game/kits.yml` um.

→ [Einstellungen](CONFIG.de.md#join-kits)

<a id="setup-wizard"></a>
## 29. Einrichtungsassistent: `/ibe setup`

<p align="center"><img src="images/gallery/1.5.0-setup-editor.png" alt="Einrichtungsassistent, Editor im Spiel, Funktionsschalter, Kits, kostenpflichtige Befehle (1.5.0)" width="800"></p>

Das Plugin hat viele Einstellungen, aber für den Anfang musst du sie nicht alle lesen. **Der Assistent stellt sieben Fragen in einem Fenster**, du antwortest mit der Maus.

| Nr. | Frage | Antworten | Was geschrieben wird |
|---|---|---|---|
| 1 | Währung | $ Dollar, € Euro, ₽, ₴, Münzen oder eigene (Rechtsklick) | Name und Symbol in `currencies/dollars.yml` |
| 2 | Startgeld | 0, 100, 500, 1000, 5000 oder eigene Zahl | `starting-balance` |
| 3 | Kontostand | einer für den Server / eigener auf jeder Karte | `per-world-group`; Welten werden selbst zu Karten gruppiert |
| 4 | Steuern | keine / leicht (2% auf Überweisungen) / streng (5% + Einkommen- und Vermögensteuer) | `pay.tax-percent`, `income-tax`, `wealth-tax` |
| 5 | Hub | welche Welt der Hub ist, oder keiner | `no-income-maps`: dort kann man nichts verdienen |
| 6 | Sprache | jeder seine eigene (wie in Minecraft) / eine von 10 für alle | `use-player-language`, `language` |
| 7 | Funktionen | Liste mit über 60 Funktionen, jede kurz erklärt: Klick – an oder aus. Casino, Auktion, Berufe, Geld beim Tod… | `enabled` der gewählten Funktionen; gibt es keine der `death-loss.maps`, gilt der Geldverlust auf allen Karten |

**Es ist sicher:**
- bis du **„Fertig“** drückst, ändert sich nichts; **„Abbrechen“** ändert gar nichts;
- die Funktionsliste öffnet sich in einem eigenen Fenster: die Auswahl wird gemerkt, **„Zurück“** führt zu den Fragen, geschrieben wird erst nach **„Fertig“** (in `/ibe editor` wirkt ein Schalter sofort);
- jede Frage steht zuerst auf **„Lassen, wie es ist“** – eine übersprungene Frage behält ihre Einstellung;
- vor dem Schreiben werden `config.yml` und die Währungsdatei nach `backups/setup-<Datum>/` kopiert;
- haben Spieler schon Geld, ist Frage 3 gesperrt: nach dem Umschalten würden Kontostände verloren wirken.

**Beispiel.** Ein neuer Server mit den Welten `hub`, `survival`, `survival_nether`, `survival_the_end`. Antworten: 3 – eigener auf jeder Karte, 5 – `hub`. Nach „Fertig“ steht in der Config:

```yaml
world-groups:
  hub_group: ["hub"]
  survival_group: ["survival", "survival_nether", "survival_the_end"]
no-income-maps: ["hub"]
```

**So funktioniert eigenes Geld auf jeder Karte.** Der Server hat Survival und Anarchy, jeweils mit Nether und End. Du wählst „eigener auf jeder Karte“ und drückst „Fertig“ – das Plugin schaut sich die Welten an und schreibt:

```yaml
world-groups:
  survival_group: ["survival", "survival_nether", "survival_the_end"]
  anarchy_group: ["anarchy", "anarchy_nether", "anarchy_the_end"]
```

Oberwelt, Nether und End von Anarchy teilen sich nun ein Guthaben, Survival hat ein anderes. Wer auf Survival 5000 hat, kommt mit dem Startgeld nach Anarchy, nicht mit 5000.

- Das Plugin **erstellt keine Welten**, es gruppiert nur vorhandene und geladene. Ohne `anarchy_nether` steht sie auch nicht in der Liste.
- Nether und End werden **am Namen** erkannt: `_nether`, `_the_end`, `_end`. Heißt der Anarchy-Nether `hell`, wird er eine eigene Karte `hell_group`; trage ihn von Hand in `anarchy_group` ein und führe `/ibe reload` aus.
- Der Hub wird eine eigene Karte `hub_group`. Soll man dort nichts verdienen, wähle ihn in Frage 5.
- Wähle wirklich **„eigener auf jeder Karte“**. Bei „Lassen, wie es ist“ werden keine Gruppen geschrieben und alle Welten gelten als eine Karte.
- Ist `world-groups` schon ausgefüllt, rührt der Assistent es nicht an.

Nach der ersten Installation sehen Admins beim Betreten einen Hinweis auf den Assistenten. Du kannst ihn jederzeit erneut starten. Recht: `ibeconomy.admin`.

<a id="editor"></a>
## 30. Editor im Spiel: `/ibe editor`

<p align="center"><a href="images/gallery/1.5.6-editor.png"><img src="images/gallery/1.5.6-editor.png" alt="Der Editor und Rückgängig: die letzten Schritte, ein Klick nimmt den letzten zurück" width="800"></a><br><sub>Der Editor und Rückgängig: die letzten Schritte, ein Klick nimmt den letzten zurück</sub></p>

Preise, Waren und Kits **mit der Maus, ohne yml-Dateien**. Änderungen wirken sofort, Kommentare in den Dateien bleiben. Der Knopf ist auch in `/ibmenu admin`. Recht: `ibeconomy.admin`.

**Der schnelle Weg** (1.5.6). Schau auf ein Hologramm, einen Dorfbewohner, eine Statue oder eine Kiste, halte **Shift** und klicke rechts: die Karte öffnet sich sofort. Immer die rechte Taste, egal was du in der Hand hast: Hologramme, Knöpfe, Dorfbewohner, Statuen, Kisten und Hausschilder. Löschst du so etwas, schließt sich das Fenster einfach. Das können nur OP und wer das Recht `ibeconomy.quickedit` hat; für Spieler ändert sich nichts. Ausschalten: `config.yml` → `quick-edit.enabled: false`.

| Bereich | Was geht |
|---|---|
| Verkaufspreise | Alle Gegenstände des Spiels mit Suche. Klick – neuer Preis, Rechtsklick – nicht kaufen, Shift+Rechtsklick – Zeile entfernen. Der Kartenknopf wechselt zwischen „alle Karten“ und eigenen Preisen einer Karte |
| Waren der Händler | Vorlagen-Läden und Händler mit eigenen Waren: Preise, Stück, Vorrat, Nachschub, Limit, Recht. „Gegenstand aus der Hand hinzufügen“ setzt gleich den doppelten `/sell`-Preis. Die Dorfbewohner selbst stehen in „Alle Händler“ |
| Alle Händler (1.5.6) | Alle aufgestellten Händler und Helfer: Karte, Koordinaten und Entfernung, die nächsten zuerst. Klick öffnet die Karte: Teleport, hierher versetzen, Name, Mob, Laden, löschen. Der hellgrüne Knopf oben stellt einen neuen auf. Recht `ibeconomy.trader.admin` |
| Hologramme (1.5.6) | Alle Hologramme mit Karte, Koordinaten und Entfernung, die nächsten zuerst. Klick öffnet: hinteleportieren, Shift+Klick — hierher holen oder löschen. Dieselbe Liste: `/ibholo menu`; in `/ibholo list` hat jede Zeile einen Knopf [✖ löschen]. Recht `ibeconomy.holo` |
| Top-Statuen (1.5.6) | Alle Statuen mit Platz, Karte, Koordinaten und Entfernung. Klick öffnet: hinteleportieren, Shift+Klick — eine oder das ganze Podest löschen. Recht `ibeconomy.statues.admin`. Auch hierher versetzbar: Shift+Linksklick — das ganze Podest, Shift+Rechtsklick — eine Statue |
| Hologramm oder Knopf aufstellen (1.5.6) | Alle fertigen Hologramme, danach alle Knöpfe (andere Rahmenfarbe, Knopf-Symbol). An die richtige Stelle stellen und Shift+Linksklick — es erscheint über dir, der Name wird automatisch vergeben: `top-1`, `top-2`. Sie sind nach Bereichen sortiert, jeder in einer neuen Reihe mit Symbol links: Geld, Kills und Spielzeit, Clans, Aufgaben, Minen, Shops, Auktion, Wirtschaft, Casino, Schilder und RTP. Der Karten-Knopf oben wählt, welche Karte gezeigt wird: Linksklick — nächste, Rechtsklick — vorige. Mit der Maus darüber steht, was jeder tut |
| Händler aufstellen (1.5.6) | Alle fertigen Händler und Helfer. An die richtige Stelle stellen, dorthin schauen, wohin der Dorfbewohner schauen soll, Shift+Linksklick. Der Name wird automatisch vergeben: `farmer-1`, `farmer-2`. Mit der Maus darüber steht, was jeder tut |
| Top-Statuen aufstellen (1.5.6) | Ein Podest mit drei Statuen (Platz 1, 2, 3): reichste Spieler je Währung, Clans nach Level, Geld, Kills und Kriegssiegen. An die richtige Stelle stellen und dorthin schauen, wohin die Statuen schauen sollen: Shift+Linksklick — Figuren, Shift+Rechtsklick — große Köpfe. Der Karten-Knopf oben wählt, wessen Bestenliste gezeigt wird |
| Hologramm ändern (1.5.6) | Alle Knöpfe der Reihe nach: [die Hologramm-Karte](#editor-holo), [eigene Zeilen und Stile](#editor-lines), [fertige Rezepte](#editor-recipes) |
| Dorfbewohner ändern (1.5.6) | Alle Knöpfe der Reihe nach: [die Dorfbewohner-Karte](#editor-villager) |
| Kisten auf der Karte und Kiste aufstellen (1.5.6) | Eine Truhe oder einen beliebigen Block ansehen, „Kiste aufstellen“ öffnen, Shift+Linksklick — der Block wird zur Kiste, der Name wird automatisch vergeben: `donate-1`. In der Liste: Teleport, andere Kiste, Karte, deren Geld sie nutzt, auf einen anderen Block versetzen, entfernen. Recht `ibeconomy.case.admin` |
| Minen und Sägewerke (1.5.6) | [Goldene Axt des Plugins](#golden-axe) nehmen, zwei Ecken markieren, „Neue Mine“ → fertige Mischung, Kopie deines Baus oder Sägewerk, Shift+Linksklick. Danach per Klick: jetzt auffüllen, Timer, abgebauter Anteil, Erze und ihre Anteile (Block im Inventar anklicken, um ihn hinzuzufügen), löschen. Recht `ibeconomy.mine.admin` |
| Immobilien (1.5.6) | Zwei Ecken mit der [goldenen Axt des Plugins](#golden-axe) markieren, Verkauf oder Miete, Preis und Währung wählen. Liste aller Häuser mit Teleport, Besitzer, Preis und Priorität: [Schritt für Schritt](#editor-realty) |
| Karte hierher kopieren (1.5.7) | Mehrere gleiche Hubs: Alles, was in einem steht, erscheint im anderen mit einem Klick, auch auf einem anderen Server — [Schritt für Schritt](#editor-copy) |
| Items umziehen (1.5.8) | Spieler nehmen ihre Items für Rubine auf eine andere Anarchy mit. Hier fügst du Karten hinzu, setzt Preise und stellst den Dorfbewohner auf — [Schritt für Schritt](#item-transfer) |
| Menüs (1.5.7) | Menüs der Karten und die Uhr in Slot 9: Knopf verschieben, Symbol, Name und Aktion ändern, eigene hinzufügen — [Schritt für Schritt](#editor-menus) |
| Aufgaben, Jobs, Belohnungen (1.5.7) | Aufgaben, Jobs, Ränge, Preise für Bestenlisten und der Weg für Neue — [Schritt für Schritt](#editor-rewards) |
| Einstellungen durchsuchen (1.5.7) | Ein Wort schreiben und alle Einstellungen dazu sehen, per Klick ändern — [Details](#editor-search) |
| Größe ändern (1.5.7) | Neue Ecken mit der [goldenen Axt des Plugins](#golden-axe) für ein fertiges Haus, eine Mine oder ein Sägewerk — [Schritt für Schritt](#editor-resize) |
| In der Nähe (1.5.6) | Alles im Umkreis von 15, 30, 60 oder 120 Blöcken in einer Liste: Hologramme, Händler, Statuen, Kisten, Minen. Ein Klick öffnet das Gewünschte |
| Rückgängig (1.5.6) | Die Uhr oben holt Gelöschtes, Versetztes, Geändertes oder Aufgestelltes zurück — per Maus oder per Befehl. Bis zu 30 letzte Aktionen, jeder Admin hat seine eigene Liste, gemerkt bis zum Neustart des Servers. Nach dem Löschen gibt es im Chat auch den Knopf [↩ Zurückholen], dasselbe wie `/ibe editor undo`. Nicht zurückgeholt werden Blöcke, die eine neue Mine ersetzt hat, und Änderungen an Ladenwaren. Wo ein Rechtsklick etwas entfernt (Untertitel, Preis, Recht, Gegenstand über dem Hologramm), holt ein weiterer Rechtsklick es zurück |
| Kits | Item im eigenen Inventar anklicken — es kommt mit Verzauberung und Namen ins Kit, du behältst es. Auf einem Kit-Item: Klick +1, Rechtsklick −1, Shift+Klick — Zahl, Shift+Rechtsklick — entfernen. Oder das ganze Inventar mit Rüstung. Preis, Abklingzeit, Recht, „beim Betreten“, „getrennt auf jeder Karte“ |
| Kisten | Preise, Chancen, Seltenheit, eigene Preise je Karte, Kosten und Schlüssel — [Knopf für Knopf](#case-editor) |
| Verträge | Erstellen, sofort starten, als Vorlage speichern, stoppen — [Details](#contracts) |
| Sammlungen | Eigene und fertige Item-Sätze — [Details](#collections) |
| Waren der Börse | Hinzufügen, entfernen, Grundpreis setzen |
| Kostenpflichtige Befehle | Preis für jeden Befehl: `50` oder `5 rubies` |
| Funktionen an / aus | Alle Funktionen des Plugins mit Schalter |
| Plugin-Sprache | Jeder seine eigene (wie in Minecraft) oder eine von 10 für alle, mit einem Klick. Per Befehl: `/ibe language de`, zurück – `/ibe language auto` |
| Einstellungen prüfen | `/ibe doctor`: findet Fehler, ändert nichts |
| Nächste Seite (1.6.0) | Saisonpass, Events, Erfolge, Clans, Casino und alles Neue: [Editor, Seite 2](#editor-page-2) |

**Beispiel: ein VIP-Kit in einer Minute.** Rüstung anziehen, Sachen nehmen → `/ibe editor` → Kits → Neues Kit → `vip` schreiben → Shift+Klick „Mein ganzes Inventar übernehmen“ → Recht `group.vip` → Abklingzeit `24`. Spieler holen es mit `/ibkit vip`. Verzauberungen und Namen bleiben.

Fragt das Plugin nach einer Zahl, schreibe sie in den Chat; `cancel` lässt alles, wie es war.

**Zurück und vor (1.5.7).** Auf dem Knopf „Rückgängig“ geht der Linksklick einen Schritt zurück, der Rechtsklick einen Schritt vor: Er macht noch einmal, was Sie eben rückgängig gemacht haben. Der Tooltip zeigt beides. Eine neue Aktion löscht den Weg nach vorn. Im Chat genauso: `/ibe editor undo` und `/ibe editor redo`.

<a id="editor-place"></a>
### Aufstellen: Schritt für Schritt (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-place.png"><img src="images/gallery/1.5.6-place.png" alt="Hologramme, Händler, Top-Statuen und Kisten, nach Bereichen geordnet" width="800"></a><br><sub>Hologramme, Händler, Top-Statuen und Kisten, nach Bereichen geordnet</sub></p>

1. Gib `/ibe editor` ein und wähle, was aufgestellt werden soll: ein Hologramm oder ein Knopf, ein Händler, eine Top-Statue, eine Kiste.
2. Zeige auf ein Symbol und lies, was es macht. Der Kartenknopf oben wählt, wessen Geld und Bestenlisten gezeigt werden; praktisch im Hub.
3. Stell dich an die gewünschte Stelle. Dorfbewohner und Statue schauen dorthin, wohin du schaust; für eine Kiste sieh zuerst eine Truhe oder einen Block an.
4. **Shift+Linksklick** auf das Symbol. Alles erscheint sofort, der Name entsteht von selbst: `top-1`, `farmer-1`.
5. Schau nun darauf, halte **Shift** und klicke rechts: die Karte öffnet sich. Falsche Stelle? In der Karte gibt es „Hierher holen“ und „Teleportieren“.
6. Vertan? „Rückgängig“, die Uhr oben im Editor, holt alles zurück.

> **Der ganze Server (1.5.7):** Im Hub mit dem Kartenknopf „ganzer Server“ wählen: Bestenlisten zählen dann alle Karten zusammen. [→](#whole-server)

> **Was hier nichts nützt, ist grau (1.5.7).** Im Hub sehen Sie sofort, welche Dorfbewohner und Knöpfe dort nichts tun: Der Hub hat keine Dollar, keine Auktion, keine Kisten. Wählen Sie oben eine Karte (zum Beispiel Anarchie), und Auktion, Aufgaben, Pass, Kisten, Kasino und Lotterie werden aktiv: Ein Klick im Hub öffnet die der Anarchie. Händler, Bankier, Lager und Schmied bleiben grau: Sie arbeiten mit Geld und Sachen der Karte, auf der sie stehen, also dort aufstellen.

<a id="editor-lists"></a>
### So sind die Listen aufgebaut (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-lists.png"><img src="images/gallery/1.5.6-lists.png" alt="Alle Händler und „In der Nähe“" width="800"></a><br><sub>Alle Händler und „In der Nähe“</sub></p>

- Jeder Bereich beginnt in einer neuen Reihe. Das Symbol am linken Rand ist sein Name: zeige darauf. Ein langer Bereich geht in der nächsten Reihe mit demselben Symbol weiter, die Pfeile unten blättern um.
- Toplisten für den Tag, die Woche und die gesamte Zeit stehen nebeneinander.
- Oben im Fenster „Hologramme aufstellen“: das Namensschild zeigt Hologramme, der Holzknopf zeigt Knöpfe, die Karte wählt, wessen Geld und Toplisten das neue Hologramm zeigt.
- „Hologramme“ sind die schon aufgestellten. Der Trichter oben wechselt die Reihenfolge: „die nächsten zuerst“ oder „nach Bereichen“.
- „Top-Statuen“: Platz 1, 2 und 3 eines Podests stehen zusammen, und es steht dabei, welche Topliste es ist.
- „Alle Händler“ und „In der Nähe“ zeigen die nächsten zuerst. Der Kompass oben in „In der Nähe“ ändert die Entfernung: 15, 30, 60 oder 120 Blöcke.
- Zeige auf ein Symbol und lies, was es macht, und den Kurznamen für Befehle, zum Beispiel `online-top-week`.

**Hologramme**

| Bereich | Was darin ist |
|---|---|
| Geld-Toplisten | Die Reichsten `top` · Verdienst des Tages `day` · Verdienst der Woche `week` · Geld-Top: 3 Seiten `tops` · Preise der Geld-Topliste `toprewards` · Ruhmeshalle `halloffame` · Ruhmeshalle: ganzer Server `halloffame-server` |
| Kills und Spielzeit | Kill-Top: 3 Seiten `kills-top` · Kill-Top: heute `kills-top-day` · Kill-Top: Woche `kills-top-week` · Kill-Top: gesamt `kills-top-all` · Kopfgelder `bounties` · Belohnungen für die Toplisten `awards` · Spielzeit-Top: 3 Seiten `online-top` · Spielzeit-Top: heute `online-top-day` · Spielzeit-Top: Woche `online-top-week` · Spielzeit-Top: gesamt `online-top-all` |
| Clans | Clans: nach Level `clans-top` · Clans: die reichsten `clans-money` · Clans: nach Kills `clans-kills` · Clans: nach Kriegssiegen `clans-wins` · Laufende Clankriege `clan-wars` · Clans: beste der letzten Saison `clans-fame` |
| Aufgaben und Belohnungen | Tägliche Belohnung `daily` · Aufgaben `quests` · Beste bei Aufgaben `quests-top` · Saisonpass `pass` · Verträge `contracts` · Erfolge-Top `achievements` |
| Minen und Sägewerke | Mine `mine` · Mine mit Spielerlevel `mine-level` · Sägewerk `sawmill` |
| Spendenshops | Spendenshop `shop` · VIP-Shop `shop-vip` · Legend-Shop `shop-legend` · Shop für alle `shop-mixed` · Kampfgegenstände `shop-battle` |
| Auktion und Börse | Auktion `auction` · Beste Auktionsverkäufer `auction-top` · Live-Auktion `liveauction` · Börsenpreise `market` · Kaufaufträge `orders` · Spendenmarkt `dmarket` |
| Wirtschaft und Häuser | Dein Geld `balance` · Wirtschaft der Karte `economy` · Staatskasse `treasury` · Wechselkurse `exchange` · Häuser zu verkaufen `realty` · Serverziel `goal` · Wirtschaftsevent `eco-event` |
| Casino und Lotterie | Casino: beste Spieler `casino` · Münzwurf `coinflip` · Jackpot `jackpot` · Crash `crash` · Roulette `roulette` · Lotterie `lottery` |
| Schilder, Portale, RTP | Zufallsteleport (RTP) `rtp` · Hub-Schild `world-hub` · Portal: Survival `world-survival` · Portal: Anarchie `world-anarchy` · Willkommen `welcome` · Infotafel `info` · Countdown bis zum Event `event` |
| Eigene | Eigenes Hologramm `custom` |

**Knöpfe**

| Bereich | Was darin ist |
|---|---|
| Geld und Bank | `bank` · `deposits` · `pay` · `exchange` · `history` · `account` · `mapmoney` · `moveitems` · `insurance` · `loan` · `lend` · `coins` · `banknote` · `payrequest` · `promo` · `sell` · `sellchest` · `buyer` |
| Shops | `shop` · `store` · `ranks` · `rankperks` · `kits` · `kit` · `privat-shop` · `privats` · `stickers` · `smith` · `drinks` · `realty` |
| Auktion und Börse | `auction` · `liveauction` · `dmarket` · `market` · `orders` · `findshop` · `myshops` · `mail` · `trade` |
| Toplisten und Statistik | `top` · `tops` · `topkills` · `toponline` · `clantop` · `toprewards` · `halloffame` · `mystats` |
| Aufgaben und Belohnungen | `daily` · `quests` · `pass` · `contracts` · `achievements` · `collections` · `goals` · `events` · `boosters` · `bounty` · `referral` · `vote` |
| Jobs | `jobs` · `job` |
| Kisten | `case` |
| Casino und Lotterie | `casino` · `lottery` |
| Menüs und Teleports | `menu` · `clan` · `storage` · `helper` · `spawn` · `hub` · `world` · `rtp` · `open` · `arena` · `arenaleave` · `duel` · `mapevents` · `contest` · `boss` · `courier` · `battleitems` |
| Läden der Händler | `trader` |
| Eigene | `command` · `console` |

**Händler**

| Bereich | Was darin ist |
|---|---|
| Läden mit Waren | Erzhändler `ore-buyer` · Bauer `farmer` · Fischer `fisher` · Jäger `hunter` · Holzfäller `lumberjack` · Schmied `blacksmith` · Baumeister `builder` · Haushaltswaren `home-goods` |
| Öffnen ein Menü | Bankier `banker` · Geldwechsler `exchanger` · Makler `realtor` · Grundstücksblöcke `privat-seller` · Lotterie `lottery` · Croupier `croupier` · Münzhändler `coin-merchant` · Auktionator `auctioneer` · Postbote `postman` · Wegweiser `guide` · Clans `clan-keeper` · Privilegien `rank-seller` · Items umziehen `item-mover` (1.5.8) · Aufgaben `quest-giver` · Saisonpass `pass-keeper` · Herold `event-herald` · Spenden-Shop `shop-clerk` · Shop `store-seller` · Kistenwächter `case-keeper` · Aufkäufer `buyer` · Rohstoffhändler `resource-buyer` · Lagerist `storekeeper` · Schmied `enchanter-smith` · Barkeeper `bartender` · Kopfgeldjäger `bounty-hunter` · Versicherer `insurance-agent` · Tagesgeschenk `daily-gift` · PvP-Arena `arena-keeper` · Ausgang `arena-exit` · Duelle `duelist` · Ereignisse `event-keeper` · Kurier `courier` (1.6.0) |
| Geben Aufgaben | Bergmann Gleb `quest-miner` · Förster Jefim `quest-forester` · Bäuerin Marfa `quest-farmer` · Fischer Nasar `quest-fisher` · Jäger Sachar `quest-hunter` |
| Vergeben Jobs | Arbeitsamt `job-center` · Förster `job-woodcutter` · Steiger `job-miner` · Gutsbesitzer `job-farmer` · Wildhüter `job-hunter` · Alter Fischer `job-fisher` · Bauleiter `job-builder` · Grabmeister `job-terraformer` · Schmiedemeister `job-weaponsmith` · Alter Magier `job-enchanter` |

<a id="editor-holo"></a>
### Die Hologramm-Karte: alle Knöpfe (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-cards.png"><img src="images/gallery/1.5.6-cards.png" alt="Die Karte eines Hologramms und die eines Dorfbewohners" width="800"></a><br><sub>Die Karte eines Hologramms und die eines Dorfbewohners</sub></p>

Knöpfe sind auch Hologramme und haben dieselbe Karte. Ein Klick schaltet den Wert weiter, ein Rechtsklick zurück.

| Knopf | Was er macht |
|---|---|
| Text | Titel ändern, Zeilen hinzufügen, ändern, verschieben und löschen. Bei einer Bestenliste stehen sie unter dem Titel. Klick — öffnen |
| Zeilen in der Liste | Wie viele Plätze, 1 bis 30. Nur für Bestenlisten. Klick — mehr, Rechtsklick — weniger |
| Größe | Das ganze Hologramm größer oder kleiner, 0.3 bis 5. Üblich 1. Klick — mehr, Rechtsklick — weniger |
| Karte | Wessen Geld und Bestenlisten. Klick — nächstes, Rechtsklick — voriges |
| Währung | Für Geld-Bestenlisten: welche Währung. Klick — nächstes, Rechtsklick — voriges |
| Gegenstand oben | Klicke einen Gegenstand im Inventar an — er schwebt dann über dem Text. Klick — wie in der Vorlage; Rechtsklick — kein Gegenstand; Noch ein Rechtsklick — zurückholen |
| Bei Klick | Was sich beim Klick auf das Hologramm öffnet. Klick — aus der Liste wählen; Rechtsklick — wie in der Vorlage; Shift+Rechtsklick — nichts; Noch ein Rechtsklick — zurückholen |
| Der Knopf öffnet | Was passiert, wenn ein Spieler klickt. Klick — aus der Liste wählen |
| Schaut | Dreht sich zum Spieler, steht still oder schaut nach Norden, Süden, Osten oder Westen. Fest — schaut dorthin, wo du jetzt stehst. Klick — nächstes, Rechtsklick — voriges; Shift+Klick — sofort unbeweglich |
| Text auf beiden Seiten | Ein unbewegliches Hologramm sieht man von hinten nicht. Eingeschaltet ist der Text auch von hinten richtig lesbar. Klick – umschalten |
| Stil des Titels | Glanz, Verlauf, Welle, Regenbogen oder nichts. Für fertige und eigene Titel. Klick — aus der Liste wählen |
| Hintergrundfarbe | Dunkel, blau, rot, grün, lila oder keiner. Klick — nächstes, Rechtsklick — voriges |
| Art des Hintergrunds | Durchgehend — ein Hintergrund unter dem ganzen Text. Zeilenweise — jede Zeile hat ihren Streifen, so breit wie ihr Text. Persönliche Hologramme nur durchgehend. Klick — nächstes, Rechtsklick — voriges |
| Lücke zwischen Zeilen | Ein durchsichtiger Streifen zwischen den Zeilen, in Teilen einer Zeile. Am schönsten 0.1–0.2. Klick — nächstes, Rechtsklick — voriges |
| Abstand an den Seiten | Leerer Hintergrund links und rechts vom Text, in Pixeln. Klick — nächstes, Rechtsklick — voriges |
| Abstand oben | Hebt den Hintergrund über den Text, in Zeilen. 0.3 deckt die Punkte hoher Buchstaben ab: Ä, Ö, Ü. Klick — nächstes, Rechtsklick — voriges |
| Abstand unten | Setzt den Hintergrund unter dem Text fort, in Zeilen. Klick — nächstes, Rechtsklick — voriges |
| Bewegung des Gegenstands | Was der Gegenstand über dem Text macht. Klick — nächstes, Rechtsklick — voriges |
| Laufende Farben | Schimmernde Titel und andere Textanimation. Klick – umschalten |
| Hinweis „Klicken“ | Die Zeile „Klicken zum Öffnen“ unten. Der Klick selbst funktioniert weiter. Klick – umschalten |
| Zeit des Events | Worauf der Countdown läuft. Klick — in den Chat schreiben |
| Zeigt | Welche Mine oder welches Serverziel. Klick — nächstes, Rechtsklick — voriges |
| Hierher holen | Steht dann da, wo du jetzt bist. Shift+Klick — verschieben |
| Hologramm löschen | Verschwindet von der Karte. Mit „Rückgängig“ zurückholbar. Shift+Klick — löschen |
| Rückgängig | Hologramme, Händler, Statuen, Kisten, Minen. Gemerkt bis zum Neustart des Servers. Klick — das Letzte zurücknehmen |

<a id="editor-lines"></a>
### Eigene Zeilen, Farben und Stile (1.5.6)

- Öffne die Karte → „Text“. „Zeile hinzufügen“ fügt eine Zeile hinzu: schreib sie in den Chat. Eine eigene Zeile lässt sich ändern, nach oben schieben und löschen, der Hinweis darauf sagt wie.
- **Farben** stehen direkt im Text: `&aGrün`, `&c&lRot fett`, `&#FF8800Orange`. Das Format kommt nach der Farbe: `&e&l`, nicht `&l&e`.
- **Mehrere Zeilen auf einmal:** `Erste Zeile\nZweite Zeile`.
- **Ein Stil für eine Zeile:** Rechtsklick darauf und wählen: einfach weiß, Gold, Eis, Feuer, Regenbogen, das rote Pulsieren von Anarchie und andere. Jede Zeile hat ihren eigenen.
- Eine Zeile zeigt entweder deine Farben oder einen Stil. Schreibst du neuen Text mit Farben, gelten die Farben.
- Der Titel ist die erste Zeile, seinen Stil ändert „Stil des Titels“.

<a id="editor-villager"></a>
### Die Dorfbewohner-Karte: alle Knöpfe (1.5.6)

Die Knöpfe für Hintergrund, Abstände, Größe und Richtung funktionieren wie in der Hologramm-Karte.

| Knopf | Was er macht |
|---|---|
| Name | Der fertige Name ist für jeden übersetzt, ein eigener ist in jeder Sprache gleich. Klick — in den Chat schreiben |
| Unter dem Namen | Die Zeile unter dem Namen über dem Kopf. Klick — in den Chat schreiben; Rechtsklick — entfernen; Noch ein Rechtsklick — zurückholen |
| Mob | Dorfbewohner, Piglin, Fuchs — jeder Mob. Klick — aus der Liste wählen |
| Beruf | Nur die Kleidung, die Waren bleiben. Klick — aus der Liste wählen |
| Kleidung aus | Ebene, Wüste, Dschungel, Schnee und mehr. Klick — nächstes, Rechtsklick — voriges |
| Baby | Ein kleiner Dorfbewohner oder Mob. Klick – umschalten |
| Schaut Spieler an | Dreht den Kopf zum nächsten Spieler. Klick – umschalten |
| Über dem Kopf | Ganze Beschriftung; nur der Name mit Schimmern und Hintergrund; das Namensschild des Spiels (eine Farbe, kein Hintergrund) oder nichts. Klick — nächstes, Rechtsklick — voriges |
| Hinweis „Klick“ | Die letzte Zeile über dem Kopf. Klick – umschalten |
| Stil des Namens | Glanz, Verlauf, Welle, Regenbogen oder nichts. Für fertige und eigene Namen. Klick — aus der Liste wählen |
| Öffnet | Was beim Klick auf den Dorfbewohner passiert. Klick — aus der Liste wählen |
| Hierher holen | Steht dann da, wo du jetzt bist. Shift+Klick — verschieben |
| Rückgängig | Hologramme, Händler, Statuen, Kisten, Minen. Gemerkt bis zum Neustart des Servers. Klick — das Letzte zurücknehmen |

<a id="editor-recipes"></a>
### Fertige Rezepte (1.5.6)

- **Ein Schild mitten auf dem Platz, von beiden Seiten lesbar.** „Schaut“ → nach Norden → „Text auf beiden Seiten“ → an.
- **Eine Regeltafel.** Stelle das Hologramm `info` auf → „Text“ → schreibe Titel und Zeilen, zum Beispiel `&eKein Griefing\n&eBleib höflich` → gib einer Zeile per Rechtsklick einen Stil.
- **Über dem Dorfbewohner nur ein schöner Name.** Dorfbewohner-Karte → „Über dem Kopf“ → klicken, bis „nur der Name, mit Stil“ dasteht → „Stil des Namens“.
- **Ein Streifen unter jeder Zeile mit Lücke dazwischen.** „Art des Hintergrunds“ → zeilenweise → „Lücke zwischen Zeilen“ → 0.1 oder 0.2 → „Abstand an den Seiten“ → 4.
- **Buchstaben ragen aus dem Hintergrund oder der Text klebt am Rand.** „Abstand oben“ → 0.3, „Abstand an den Seiten“ → 8.
- **Ohne die Zeile „Klicken zum Öffnen“.** „Hinweis „Klicken““ → aus. Der Klick funktioniert weiter.
- **Drei Spielzeit-Toplisten nebeneinander.** Stelle `online-top-day`, `online-top-week` und `online-top-all` auf.
- **Drei Kill-Bestenlisten nebeneinander (1.5.7).** Setz `kills-top-day`, `kills-top-week` und `kills-top-all`.
- **Ein zweiter, gleicher Hub (1.5.7).** Geh hinein → „Karte hierher kopieren“ → der erste Hub → Shift+Klick. [Details](#editor-copy).
- **Eine Mine mit Aufkäufer daneben.** [Goldene Axt](#golden-axe) → zwei Ecken → [Mine oder Sägewerk] → eine Mischung, Shift+Linksklick. Stell dich dorthin, wo das Schild stehen soll: Karte der Mine → „Hologramm aufstellen“. Dann stell dich neben die Mine: „Händler aufstellen“ → „Rohstoffhändler“. Spieler bauen ab und verkaufen gleich dort.
- **Ein Platz mit Toplisten.** Stelle `top`, `kills-top`, `online-top` auf und dazwischen `awards`: es zeigt, was die ersten Plätze bekommen. In jeder Karte „Schaut“ → die gewünschte Seite. Danach „Top-Statuen aufstellen“: ein Podest vor jeder Tafel.
- **Eine Zone für Zufallsteleport (RTP).** Stell dich über die Grube oder ans Portal und stelle `rtp` auf. Es ist nur ein Schild: den Teleport macht dein RTP-Plugin.
- **Topliste einer anderen Karte im Hub.** „Hologramm oder Knopf aufstellen“ → die Karte oben → gewünschte Karte wählen → Shift+Linksklick. Das Hologramm steht im Hub und zeigt Geld und Toplisten der gewählten Karte.
- **Ein verlorenes Hologramm finden.** „Hologramme“ → Trichter → „nach Bereichen“ → anklicken → „Hinteleportieren“.

<p align="center"><a href="images/gallery/1.5.6-tops.png"><img src="images/gallery/1.5.6-tops.png" alt="Podeste der Reichsten und der Clans; Toplisten und ihre Preise" width="800"></a><br><sub>Podeste der Reichsten und der Clans; Toplisten und ihre Preise</sub></p>

<p align="center"><a href="images/gallery/1.5.6-hub.png"><img src="images/gallery/1.5.6-hub.png" alt="Das Hub-Schild, ein Händler im Stand, die RTP-Zone" width="800"></a><br><sub>Das Hub-Schild, ein Händler im Stand, die RTP-Zone</sub></p>

<a id="editor-mines"></a>
### Minen und Sägewerke: Schritt für Schritt (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-mine.png"><img src="images/gallery/1.5.6-mine.png" alt="Eine Mine mit Aufkäufer; Hologramme der Mine und des Sägewerks mit dem eigenen Level des Spielers" width="800"></a><br><sub>Eine Mine mit Aufkäufer; Hologramme der Mine und des Sägewerks mit dem eigenen Level des Spielers</sub></p>

<a id="golden-axe"></a>
> **Die goldene Axt des Plugins — so bekommst du sie.** Zwei Wege, die Axt ist dieselbe:
>
> - am schnellsten: `/ibmine wand` eingeben;
> - oder mit der Maus: `/ibe editor` → „Minen und Sägewerke“ oder „Immobilien“ → „Goldene Axt des Plugins holen“.
>
> Sie heißt „Markier-Axt · IB Economy“. Eine normale Holz- oder Goldaxt aus der Truhe markiert nichts, nur diese setzt Ecken. **Linksklick** auf einen Block — Ecke 1, **Rechtsklick** — Ecke 2. Eine WorldEdit-Auswahl geht auch. Wer sie nehmen darf: Operatoren, oder gib das Recht `ibeconomy.mine.admin` für den Befehl und `ibeconomy.admin` für den Editor. Anderes Aussehen — `mines.wand-item` in `game/mines-settings.yml`.

1. `/ibe editor` → Hol dir die [goldene Axt des Plugins](#golden-axe): mit dem Befehl `/ibmine wand` oder hier „Minen und Sägewerke“ → „Goldene Axt des Plugins holen“. Linksklick auf einen Block markiert eine Ecke, Rechtsklick die gegenüberliegende. Zwei Ecken bilden einen Quader: alles dazwischen wird zur Mine.
2. Sind beide Ecken markiert, fragt der Chat, was hierher kommt: [Mine oder Sägewerk] drücken. Dasselbe Fenster gibt es im Editor: „Neue Mine“.
3. Zeige auf eine Mischung und lies, was drin ist. **Shift+Linksklick** legt die Mine an, der Name kommt von selbst: `mine-1`.
4. Mine von Hand gebaut? Wähle die Kopie: jeder Block wird gemerkt und genau so wiederhergestellt.
5. Für ein Sägewerk markiere den Platz, **auf dem die Bäume schon stehen**, und wähle den Wald. Die Bäume findet das Plugin selbst.
6. Die Liste zeigt alle Minen und Sägewerke, die Entfernung und wie viel noch übrig ist. Der Knopf „Anzeigen“ lässt nur Minen oder nur Sägewerke stehen. Ein Klick öffnet die Karte.
7. Der Teleport setzt dich auf festen Boden, 2 Blöcke daneben, mit Blick zur Mine.

**Hub oder Spawn ist mit WorldGuard geschützt?** Von Hand ist nichts einzustellen. Eine Mine in einer fremden Region öffnet nur sich selbst: Spieler dürfen in der Mine abbauen, aber nichts setzen, und alles ringsum bleibt geschützt. Das Plugin legt dafür die Region `ibe-mine-<Name>` an, mit höherer Priorität als die Region ringsum. Stand dort schon eine Mine, die nicht ging: Karte öffnen und „Funktioniert im Schutzgebiet“ einschalten. Ein Sägewerk läuft in jedem Schutzgebiet von selbst. Nicht gewünscht: `mines.open-in-regions: false` in `game/mines-settings.yml`.

| Knopf | Was er macht |
|---|---|
| Jetzt auffüllen | Setzt alles Erz zurück, Spieler darin kommen nach oben. |
| Hologramm aufstellen (1.5.6) | Shift+Linksklick — ein Hologramm dieser Mine erscheint, wo du stehst: restliches Erz, Timer und das eigene Level des Spielers. Shift+Rechtsklick — ohne Level. Die Karte eines Sägewerks hat denselben Knopf |
| Füllt sich alle, Min. | 0 — nie nach Zeit. Klick — +5, Rechtsklick — −5; Mit Shift — um 1 |
| Füllt sich bei Abbau von | Zusammen mit dem Timer: was zuerst kommt. 0 — nur nach Timer. Klick — +5, Rechtsklick — −5; Mit Shift — um 1 |
| Erze und Blöcke | Woraus die Mine besteht und wie viel wovon. Klick — öffnen |
| Bau neu merken | Mine von Hand geändert — das Plugin merkt sie sich, wie sie jetzt ist. Shift+Klick |
| Funktioniert im Schutzgebiet | An — Spieler dürfen in dieser Mine abbauen, auch wenn Hub oder Spawn geschützt ist. Setzen verboten, drumherum bleibt alles. Klick – umschalten |
| Priorität | Muss höher sein als die Region ringsum. Klick — +5, Rechtsklick — −5; Mit Shift — um 1 |
| Mine löschen | Die Blöcke bleiben, sie füllt sich nur nicht mehr. Mit „Rückgängig“ zurückholbar. Shift+Klick — löschen |

<a id="editor-realty"></a>
### Immobilien: Verkauf und Miete mit der Maus (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-realty.png"><img src="images/gallery/1.5.6-realty.png" alt="Ein neues Haus zum Verkauf und das Schild an seiner Seite" width="800"></a><br><sub>Ein neues Haus zum Verkauf und das Schild an seiner Seite</sub></p>

1. Du brauchst das Plugin WorldGuard 7: es schützt das Haus und lässt nur den Käufer darin bauen.
2. Nimm die [goldene Axt des Plugins](#golden-axe) (`/ibmine wand`) und markiere zwei gegenüberliegende Ecken des Hauses. Eine Wohnung vom Boden bis zur Decke; für ein Grundstück genügen zwei Ecken am Boden, dann „Höhe“ auf „von unten bis zum Himmel“ stellen.
3. Im Chat [Immobilie] drücken oder `/ibe editor` → „Immobilie anlegen“.
4. Verkauf oder Miete wählen. Bei Miete auch die Zahl der Tage: der Preis gilt für alle Tage zusammen.
5. Währung wählen: Dollar, Rubine oder eine andere. Jede Währung hat hier ihren eigenen Preis, aus 10.000 Dollar werden also nie 10.000 Rubine.
6. Den Preis mit dem roten und dem grünen Knopf ändern. „Preisschritt“ ist, wie viel ein Klick ändert: 1, 5, 10, 50, 100, 500, 1000 und weiter. Shift+Klick sind zehn Schritte. Oder auf den Preis klicken und eine Zahl schreiben.
7. Den grünen Block drücken, um anzulegen. Spieler sehen das Haus sofort in `/realty` und kaufen es dort.
8. Später ändern: `/ibe editor` → „Immobilien“ → das Haus. Bis du „Speichern“ drückst, sehen Spieler den alten Preis.

- **„Zu verkaufen“ an jeder Seite.** Ein neues Haus bekommt von selbst vier Schilder: mitten auf jeder Seite, nach außen, auf Höhe des zweiten Blocks, mit Name und Preis. Stört eine Nachbarwand, rückt das Schild zur Seite. Ein Klick kauft oder mietet, Shift+Rechtsklick eines Admins öffnet die Karte. Solange das Haus vergeben ist, gibt es keine Schilder. Einzeln: „Schilder an den Seiten“ in der Karte; für alle: das Schild oben in der Liste. Häuser von vor 1.5.6 bekommen sie erst, wenn du sie einschaltest. Seiten, Höhe und Aussehen: `land/realty.yml` → `realty.label`, Vorlage `house` in `holograms-templates.yml`.
- **In einem anderen Schutzgebiet** (Hub, Stadt, fremdes Grundstück). Mit Priorität 0 geht es dort nicht: das Fenster zeigt, welche Region im Weg ist und welche Zahl reicht. „Priorität“ erhöhen, dann steht sie mitten darin. Ein Klick ist 5, mit Shift 1.
- **Wohnungen in einem Haus.** Das Gebäude kann eine normale geschützte Region mit Priorität 25 bleiben und muss nicht zum Verkauf stehen. Eine Wohnung vom Boden bis zur Decke markieren, Priorität 30 setzen, anlegen, dann die nächste: Preis, Währung und Priorität bleiben. Der Käufer baut nur in seiner Wohnung.
- **Schon gekauft.** Der Preis eines für immer gekauften Hauses ändert sich nicht mehr. „Wegnehmen von“ macht es wieder frei; das Geld kommt nicht von selbst zurück.
- **Löschen** entfernt auch die WorldGuard-Region, die der Editor angelegt hat. Blöcke und deine eigenen Regionen bleiben. „Rückgängig“ holt alles zurück.

| Knopf | Was er macht |
|---|---|
| Verkauf oder Miete | Verkauf — einmal gekauft, für immer. Miete — für einige Tage bezahlt, danach wieder frei. Klick – umschalten |
| Währung | Jede Währung hat hier ihren eigenen Preis. Klick — nächstes, Rechtsklick — voriges |
| Preis | Mit den Knöpfen daneben ändern oder eine eigene Zahl schreiben. Klick — in den Chat schreiben |
| Preisschritt | Wie viel ein Klick ändert: 1, 5, 10, 50, 100, 500, 1000, 5000… Klick — mehr, Rechtsklick — weniger |
| Miete für | Der Preis gilt für alle Tage zusammen. Spieler können verlängern. Klick — +1, Rechtsklick — −1; Mit Shift — um 7 |
| Priorität | Welche Region bei Überlappung gewinnt: die mit der größeren Zahl. Klick — +5, Rechtsklick — −5; Mit Shift — um 1 |
| Höhe | Wie markiert — für Wohnung oder Etage. Von unten bis zum Himmel — für ein Grundstück: zwei Ecken am Boden genügen. Klick – umschalten |
| Name | Spieler sehen ihn in der Liste. Wird selbst gewählt, eigener geht auch. Klick — in den Chat schreiben |
| Schilder an den Seiten | „Zu verkaufen“ und der Preis mitten auf jeder Seite, nach außen. Klick kauft. Vergeben — weg, wieder frei — zurück. Klick – umschalten |
| Wegnehmen von | Das Haus ist wieder frei. Das Geld kommt nicht zurück: bei Bedarf selbst geben — /eco give. Shift+Klick |
| Speichern | Bis dahin sehen Spieler den alten Preis. |
| Löschen | Eintrag und WorldGuard-Region verschwinden, die Blöcke bleiben. Rückgängig machen ist möglich. Shift+Klick — löschen |

<a id="editor-resize"></a>
### Größe von Haus, Mine oder Sägewerk ändern (1.5.7)

Haus höher gebaut oder Mine breiter gegraben? Löschen und neu anlegen ist nicht nötig.

1. `/ibe editor` → „Immobilien“ oder „Minen und Sägewerke“ → das gewünschte Haus oder die Mine → „Größe ändern“. Die goldene Axt des Plugins liegt jetzt in deiner Hand.
2. Markiere zwei **neue** gegenüberliegende Ecken: Linksklick — die erste, Rechtsklick — die zweite.
3. Im Chat erscheint der Knopf **[Größe ändern: …]**. Drück ihn, und die Größe ändert sich. Genauso über die Karte: Shift+Linksklick auf „Größe ändern“.

| Was | Was bleibt und was sich ändert |
|---|---|
| Haus | Name, Preis, Besitzer, Mietdauer und WorldGuard-Flags bleiben. Die Schilder „Zu verkaufen“ ziehen selbst an die neuen Wände. Ist das Haus vergeben, ändert sich auch das Gebiet des Besitzers |
| Mine aus fertiger Mischung | Alles innerhalb der neuen Ecken wird Erz. Was außerhalb liegt, bleibt unberührt |
| Mine als Kopie deines Baus | Merkt sich die Blöcke in den neuen Ecken so, wie sie jetzt sind |
| Sägewerk | Sucht die Bäume in den neuen Ecken neu |

- Eine andere Region ist im Weg? Setz „Priorität“ des Hauses höher als bei ihr, drück „Speichern“ und versuch es noch einmal.
- Doch nicht? „Rückgängig“, die Uhr oben im Editor.
- Nimmst du die neue Größe einer Mine zurück, kommen auch die Blöcke zurück: Alles sieht aus wie vorher.

<a id="editor-copy"></a>
### Mehrere gleiche Hubs: eine Karte kopieren (1.5.7)

Ein Hub ist eingerichtet, daneben stehen zwei gleiche und leere? Hologramme, Knöpfe, Händler, Statuen, Kisten, Minen und Sägewerke stehen dort mit einem Klick.

<p align="center"><a href="images/gallery/1.5.7-copy.png"><img src="images/gallery/1.5.7-copy.png" alt="Welcher Hub · Was wohin kommt" width="700"></a><br><sub>Welcher Hub · Was wohin kommt</sub></p>

**Auf einem Server**

1. Geh in den **leeren** Hub — dorthin, wo alles stehen soll.
2. `/ibe editor` → „Karte hierher kopieren“. Wähle den Hub, aus dem kopiert wird: Unter jedem steht, was dort steht.
3. Etwas davon nicht nötig? Klick auf das Symbol, und es ist aus.
4. „Wohin“: Wähle, wie die Bauten zusammenpassen (Tabelle unten).
5. **Shift+Klick** auf „In … einfügen“. Fertig.

| Wohin | Wann wählen |
|---|---|
| „gleiche Koordinaten“ | Die Welt des zweiten Hubs wurde als Ordner kopiert: Alles hat dieselben Koordinaten |
| „von Spawn zu Spawn“ | Derselbe Bau, aber an anderer Stelle eingefügt, und der Spawn liegt am selben Punkt des Baus |
| „von deinem Standort“ | Der Spawn ist anders. Stell dich dorthin, wo im ersten Hub der Spawn ist, nur im neuen Bau, und öffne das Fenster |

**Namen passen sich selbst an.** Du kopierst `Anarchy_Hub` nach `Anarchy_Hub3` — ein Hologramm, das an `Anarchy_Hub` hängt, hängt dann an `Anarchy_Hub3`, ein Knopf „in die Welt gehen“ auch. Gemeinsame Bestenlisten und Geld der Anarchie bleiben gemeinsam: Dort steht eine Kartengruppe, nicht der Hub. Für Befehle nimmt das Plugin den nächsten freien Namen: `top-1` → `top-2`.

- Was im neuen Hub schon an derselben Stelle steht, wird nicht doppelt gesetzt. Kam im ersten Hub etwas dazu, drück einfach noch einmal.
- Häuser werden nicht kopiert: Sie haben Besitzer.
- Ein Sägewerk setzt keine Bäume: Es findet die, die im neuen Hub schon stehen. Gibt es dort keine, sagt das Plugin das und legt kein Sägewerk an.
- „Rückgängig“ entfernt die ganze Kopie auf einmal. Wo die Minen waren, kommen die früheren Blöcke zurück, sogar Truhen mit Inhalt. Das geht bis zum Neustart des Servers.
- Nötig sind alle fünf Rechte: `ibeconomy.holo`, `ibeconomy.trader.admin`, `ibeconomy.statues.admin`, `ibeconomy.case.admin`, `ibeconomy.mine.admin`.

**Hubs auf verschiedenen Servern** (Netzwerk mit Velocity oder BungeeCord)

1. Stell dich auf dem Server mit dem fertigen Hub in ihn, öffne dasselbe Fenster und mach **Shift+Klick** auf „Kopie von … in Datei speichern“. Es entsteht die Datei `plugins/IBEconomy/copies/<Welt>.yml`.
2. Leg diese Datei auf dem zweiten Server in den Ordner `plugins/IBEconomy/copies`. Gibt es ihn nicht, leg ihn an. Ein Neustart ist nicht nötig.
3. Geh auf dem zweiten Server in den neuen Hub und öffne „Karte hierher kopieren“. Die Datei steht in der Liste nach den Welten.
4. Weiter wie auf einem Server: auswählen, was, wohin, einfügen.

- Beide Server brauchen Version 1.5.7 oder neuer.
- **Eigene** Kisten oder Hologramm-Vorlagen? Nimm auch `cases/cases-templates.yml` und `holograms/holograms-templates.yml` mit, sonst schreibt das Plugin im Chat, was fehlt, und überspringt nur das.
- Bestenlisten und Geld sind gemeinsam, wenn die Server eine Datenbank nutzen: [so geht es](NETWORK.de.md).

<a id="editor-menus"></a>
### Menüs und die Uhr in Slot 9 mit der Maus (1.5.7)

Die Dateien im Ordner `menus/` musst du nicht mehr öffnen.

<p align="center"><a href="images/gallery/1.5.7-menus.png"><img src="images/gallery/1.5.7-menus.png" alt="Das Hub-Menü im Editor, seine Einstellungen, Titelfarbe und Füllung leerer Felder" width="700"></a><br><sub>Das Hub-Menü im Editor, seine Einstellungen, Titelfarbe und Füllung leerer Felder</sub></p>

1. `/ibe editor` → „Menüs“. Hier sind alle Menüs: `hub`, `anarchy`, `survival`, die Serverwahl und deine eigenen. Klick — bearbeiten, Rechtsklick — als Spieler öffnen.
2. Das Menü öffnet sich **so, wie Spieler es sehen**. Ändere es direkt dort:

| Aktion | Was passiert |
|---|---|
| Klick auf einen Knopf | Seine Karte |
| Klick auf ein leeres Feld | Neuer Knopf an dieser Stelle |
| Shift+Klick auf einen Knopf, dann Klick auf ein anderes Feld | Verschieben. Steht dort schon ein Knopf, tauschen sie |
| Shift+Rechtsklick | Knopf von diesem Feld entfernen |
| „Das Menü selbst“ | Titel, Reihen, [Wo sich dieses Menü öffnet](#menu-maps), Rahmen, Füllung leerer Felder |
| „Als Spieler ansehen“ | Das echte Menü zum Prüfen |

3. In der Karte des Knopfs: „Name“, „Zeilen unter dem Namen“, „Symbol“, „Jeder Klick“, „Recht“, „Anzahl“, „Leuchtet“. Für ein neues Symbol **klick ein Item in deinem Inventar** unter dem Fenster an.
4. „Jeder Klick“ — was der Knopf tut: eine Liste aller Aktionen des Plugins mit Beschreibung. Ganz vorn steht „Eigener Befehl“: dort kommt ein Befehl eines beliebigen Plugins hinein. Symbol, Name und Beschreibung kommen mit der Aktion: [im Detail](#menu-buttons).
5. „Neues Menü“: Schreib einen kurzen Namen in lateinischen Buchstaben und du hast ein leeres Menü. Öffnen: `/ibmenus open <Name>` oder jeder Knopf, jedes Hologramm, jeder Dorfbewohner mit der Aktion `open:<Name>`.

**Beispiel: ein Warp-Knopf.** Klick auf ein leeres Feld → Klick auf ein Diamantschwert in deinem Inventar → „Name“: `&cArena` → „Jeder Klick“ → „Eigener Befehl“ → `warp pvp`. Das Menü schließt sich von selbst, wenn ein Spieler klickt.

**Die Uhr in Slot 9.** „Menüs“ → „Das Menü-Item in der Hand“: Jede Karte hat ihr eigenes Item. Änderbar sind Symbol, Slot, Name, auf welchen Karten es sie gibt und welches Menü sie öffnet. „Allgemeine Einstellungen“: ob Q sie versteckt, ob man sie verschieben und mit Linksklick öffnen kann.

- Alles wirkt eine Sekunde nach dem letzten Klick, Kommentare in den Dateien bleiben, „Rückgängig“ nimmt jeden Schritt zurück.
- Ein Menü mit sechs Reihen passt nicht ganz: Der Knopf „Die unteren Reihen“ zeigt den Rest.
- Auf einem Feld können mehrere Knöpfe für verschiedene Rechte und Karten liegen: Ein Klick zeigt die Liste. Rote Zeile — du siehst diesen Knopf gerade nicht.
- Waren mit Preisen in eigenen Menüs (`shop:`) und Bedingungen (`requirement`) ändert man nur in der Datei. Recht — `ibeconomy.menus.admin`.
- **Kopie eines fertigen Menüs.** Nach dem Namen eines neuen Menüs wählen Sie „Leeres Menü“ oder ein Menü aus der Liste. Im Menü selbst gibt es auch den Knopf „Aus einem anderen Menü kopieren“: Knöpfe, Titel, Reihen und Rahmen werden wie dort, Karten, Befehl und Gegenstand in der Hand bleiben eigene.
- **Menü löschen.** Shift+Rechtsklick in der Liste löscht ein Menü, das Sie hinzugefügt haben. Die Menüs des Plugins (`hub`, `anarchy`, `survival`, die Serverauswahl, `traders`, die Beispiele) lassen sich nur bearbeiten.
- **Karten per Klick.** Die Zeile „Wo sich dieses Menü öffnet“ zeigt alle Karten des Servers: ein Klick wählt, ein zweiter entfernt. Fehlt eine Karte: „Eigener Wert“.

<a id="menu-buttons"></a>
#### Ein Knopf des Plugins benennt sich selbst: Symbol, Name und Beschreibung (1.5.8)

1. `/ibe editor` → „Menüs“ → dein Menü → Klick auf ein leeres Feld.
2. „Jeder Klick“ → wähle, was der Knopf öffnet, zum Beispiel „Booster“.
3. Fertig: Der Knopf hat eine Erfahrungsflasche, den Namen „Booster“ und eine Beschreibung. Du musst nichts schreiben.

<p align="center"><a href="images/gallery/1.5.8-button.png"><img src="images/gallery/1.5.8-button.png" alt="Ein neuer Knopf, die Zeilen, die das Plugin übersetzt, und „Aussehen wie im Plugin“" width="700"></a><br><sub>Ein neuer Knopf, die Zeilen, die das Plugin übersetzt, und „Aussehen wie im Plugin“</sub></p>

**Name und Beschreibung gibt es in 10 Sprachen.** Wer das Spiel auf Deutsch hat, sieht `Booster`, auf Englisch `Boosters`, auf Russisch `Бустеры`. Die Karte kennzeichnet so eine Zeile mit „✔ Text des Plugins“. Eine Zeile ohne Zeichen ist deine eigene, alle sehen sie so, wie du sie geschrieben hast.

**Lieber eigenes?** Ändere in derselben Karte, was du willst:

| Was ändern | Wie |
|---|---|
| Symbol | Klick auf ein beliebiges Item in deinem Inventar unter dem Fenster |
| Name | „Name“ → in den Chat schreiben |
| Beschreibung | „Zeilen unter dem Namen“ → Klick auf eine Zeile → in den Chat schreiben. Ein langer Text teilt sich selbst in Zeilen |

- Deinen eigenen Text sehen alle Spieler gleich, in der Sprache, in der du ihn geschrieben hast. Soll auch er übersetzt sein? Ergänze einen eigenen Schlüssel in `lang/de.yml` (`my-pyramid: "Station Pyramide"`), in `lang/en.yml` (`my-pyramid: "Pyramid station"`) und weiteren Sprachen, führe `/ibe reload` aus und schreibe `{t:my-pyramid}` in die Zeile des Knopfs.
- Wählst du für den Knopf eine andere Aktion, ändert sich nur, was das Plugin gesetzt hat. Dein Name, deine Beschreibung und dein Symbol bleiben.
- **„Aussehen wie im Plugin“** unten in der Karte setzt Symbol, Namen und Beschreibung des Plugins neu. Das hilft auch bei Knöpfen, die du früher von Hand benannt hast: Knopf öffnen, klicken, und er spricht alle Sprachen. Die Uhr (rückgängig) holt das Frühere zurück.
- Ein Plugin-Knopf, der vorher etwas anderes geöffnet hat (du hast das Anarchy-Menü kopiert und aus den Berufen die Booster gemacht), ändert sich ganz: Symbol und Text.
- Bei „Eigener Befehl“ kennt das Plugin keinen Namen: Symbol und Namen setzt du selbst.

**In der Menüdatei** sind das zwei Platzhalter. Du kannst sie auch von Hand schreiben, mit jeder Aktion der Liste: `bank`, `daily`, `case:common`, `store:survival:food`, `open:hub`.

```yaml
  boosters:
    slot: 13
    material: EXPERIENCE_BOTTLE
    name: "&e{action-name:boosters}"
    lore: ["{action-about:boosters}", "", "{t:look-open}"]
    actions:
      any: ["[sound] UI_BUTTON_CLICK", "[action] boosters"]
```

`{action-name:Aktion}` ist der Name, `{action-about:Aktion}` die Beschreibung.

<a id="menu-maps"></a>
#### Auf welchen Karten sich ein Menü öffnet

Menü → „Das Menü selbst“ → „Wo sich dieses Menü öffnet“. Damit öffnet niemand das Menü einer Karte auf einer anderen. Im Anarchy-Menü stehen das RTP der Anarchy und der Spendenmarkt, auf Survival haben sie nichts zu suchen.

| Gewählt | Wo es sich öffnet |
|---|---|
| Keine Karte | Überall. So lassen, wenn du nichts einschränken willst |
| Anarchy | Nur auf Anarchy |
| Anarchy und der Hub | Auf beiden |

- Auf anderen Karten öffnet nichts das Menü: weder Befehl noch Uhr, Knopf, Hologramm oder Dorfbewohner. Der Spieler liest im Chat, auf welchen Karten es geht.
- **Ein Symbol ist eine ganze Kartengruppe** aus `world-groups` in `config.yml`: der Hub dieser Karte, die Karte selbst, ihr Nether und End. Eine einzelne Welt wählst du nur, wenn sie zu keiner Gruppe gehört.
- Ein Klick wählt die Karte (sie wird grün), ein zweiter entfernt sie.
- **Beispiel.** Du hast ein Menü `old` für die Karte Old: wähle Old. Öffnet es auch ein Knopf im gemeinsamen Hub, wähle zusätzlich den Hub.
- Welches Menü die Uhr in der Hand öffnet, stellst du woanders ein: „Menüs“ → „Das Menü-Item in der Hand“.

<a id="menu-frame"></a>
#### Rahmen, Füllung und Texte darauf (1.5.8)

<p align="center"><a href="images/gallery/1.5.7-shop.png"><img src="images/gallery/1.5.7-shop.png" alt="Spendenshop, Ränge und Kartenwahl, im Editor verziert. Das ist ein Beispiel, gestalte deine, wie du magst" width="700"></a><br><sub>Spendenshop, Ränge und Kartenwahl, im Editor verziert. Das ist ein Beispiel, gestalte deine, wie du magst</sub></p>

Glas musst du nicht Feld für Feld setzen. Menü → „Das Menü selbst“:

| Knopf | Klick | Shift+Rechtsklick |
|---|---|---|
| „Farbe des Titels“ | Eine von 16 Farben oder eine eigene | Zurück zur früheren |
| „Rahmen“: Glas an den Rändern des Fensters | Eine von 16 Farben wählen | Entfernen |
| „Füllung leerer Felder“: Glas auf allen Feldern ohne Knopf | Eine von 16 Farben wählen | Entfernen |
| „Text auf dem Rahmen“ | Zeile für Zeile | — |
| „Text auf leeren Feldern“ | Zeile für Zeile | — |

**Beispiel: ein roter Rahmen mit Text.** „Rahmen“ → „Rot“. Dann „Text auf dem Rahmen“ → „Neue Zeile“ → im Chat `&6&lMein Server`, noch einmal „Neue Zeile“ → `&7Jeden Freitag Rabatte`. Zeigst du auf den Rahmen, siehst du den Titel und darunter den Text.

- **„Farbe des Titels“** ändert nur die Farbe: Wörter und die 10 Übersetzungen bleiben. Der Name selbst ist „Titel“: klicken und in den Chat schreiben, zum Beispiel `&4Mein Menü`. Einen eigenen Namen sehen alle gleich.
- Die erste Zeile ist der Titel, alle weiteren stehen darunter, so viele du willst. Ein langer Text teilt sich selbst in Zeilen.
- Knöpfe bleiben, wo sie sind: Rahmen und Füllung belegen nur leere Felder. Einen neuen Knopf setzt du direkt auf das Glas.
- Statt Glas geht jedes Item: Klick in der Farbliste ein Item in deinem Inventar an.
- Jedes Menü hat seinen eigenen Rahmen. Dasselbe gibt es im Spendenshop, im Shop für Schutzblöcke und in den Fenstern „welche Karte?“ im Hub: der Knopf „Fenster der Kartenauswahl“ oben in der Liste der Shops und der Schutzkarten. Im Fenster der Ränge ist es unten der Knopf „Verzierung“; ein Klick auf ein gefülltes Feld legt dort sofort einen Rang an.
- In den Menüs von Anarchy und Survival sind die farbigen Ecken ein normaler Knopf, kein Rahmen. Klick auf eine Ecke ändert Symbol oder Text, Shift+Rechtsklick entfernt sie.
- In der Datei: `frame: RED_STAINED_GLASS_PANE`, `fill: ""`, `frame-lore: ["&6&lMein Server", "&7Text"]`, `fill-lore: []`. Leer heißt: kein Glas, kein Text.

<a id="editor-shops"></a>
### Spendenshop und Shop für Schutzblöcke mit der Maus (1.5.7)

Beide Shops stehen ganz vorn in der Liste `/ibe editor` → „Menüs“. Berechtigung — `ibeconomy.admin`.

**Spendenshop.** „Menüs“ → „Spendenshop“. Die Liste zeigt den gemeinsamen (für Karten ohne eigenen), die Shops der Karten und die Shops mit Namen (`vip`, `legend`…). Ein Klick, und er öffnet sich so, wie Spieler ihn sehen.

| Aktion | Was passiert |
|---|---|
| Klick auf eine Ware | Ihre Karte: welcher Schlüssel, Preis, Währung, Name, Zeilen, Symbol, Befehl, Rabatt |
| Klick auf ein leeres Feld | Eine neue Ware: Schlüssel einer beliebigen Kiste aus der Liste oder „Eigene Ware mit Befehl“ |
| Shift+Klick auf eine Ware, dann auf ein anderes Feld | Verschieben. Liegt dort etwas, tauschen beide den Platz |
| Shift+Rechtsklick | Aus dem Shop nehmen |
| „Der Shop selbst“ | Titel, Reihen, Rabatt des Tages, für wen der Shop offen ist |

- **Anderer Schlüssel:** Karte → „Welcher Schlüssel“ → Kiste wählen. Befehl und Name ändern sich von selbst. Shift+Klick an derselben Stelle — gleich zwei, drei Schlüssel.
- **Preis:** Klick +10, Rechtsklick −10, Shift+Klick — Zahl schreiben. Daneben „Währung“: Rubine, Dollar oder eine eigene.
- **Symbol:** Karte öffnen und unten im eigenen Inventar auf einen Gegenstand klicken.
- **Eigener Shop für eine Karte:** „Eigener Shop für eine Karte“ in der Shopliste. Zuerst ist er eine Kopie des gemeinsamen, danach ändern Sie ihn getrennt.

**Shop für Schutzblöcke.** „Menüs“ → „Shop für Schutzblöcke“ → Karte wählen. Hier sind alle Arten von Blöcken. **Grau heißt Preis 0: nicht im Verkauf.**

1. Klicken Sie auf einen grauen Block, zum Beispiel Eisen.
2. „Preis“: Shift+Klick und `500` schreiben. Zurück: Der Block ist farbig, und Spieler sehen ihn schon in `/privat shop`.
3. „Währung“: ohne Änderung das normale Geld der Karte (Dollar). Netherit wird für Rubine verkauft.
4. „Was als Schutz gilt“: „jeder Block“ — gekaufte und hergestellte gelten; „nur gekauft“ — nur der Block aus dem Shop.

Um einen Block aus dem Verkauf zu nehmen, Preis 0 setzen. Jede Karte hat eigene Preise: Anarchie und Survival werden getrennt geändert.

- Größe und Herzen gelten für neue Bereiche, stehende bleiben, wie sie sind. Der Block selbst wird nur in `config.yml` geändert: Bereiche mit dem früheren Block würden aufhören zu wirken.
- Jeden Schritt nimmt „Rückgängig“ zurück.

**Mehr zu den Schutzblöcken:**

- **Eigener Block.** „Eigener Schutzblock“ oben in der Liste: einen fertigen wählen oder einen beliebigen vollen Block im eigenen Inventar anklicken (auch aus Mods), Namen schreiben und Preis setzen. Er schützt nur, wenn er im Shop gekauft wurde, Steinziegel in einer Wand bleiben also gewöhnlich. Shift+Rechtsklick löscht eine Art, solange kein solcher Bereich auf der Karte steht.
- **Ein kostenloser Schutzblock zum Craften.** Klicken Sie Ihren Block an und stellen Sie „Was als Schutz gilt“ auf „jeder Block“, Preis 0: Im Shop steht er nicht, aber wer so einen Block herstellt oder abbaut und setzt, bekommt einen Schutz. Zum Bauen Shift halten, dann wird ein normaler Block gesetzt. Am besten etwas, womit niemand baut, etwa Heuballen oder Schwamm.
- **Das Fenster der Kartenauswahl** wird für sich eingestellt: der Knopf „Fenster der Kartenauswahl“ oben in der Kartenliste, dort sind Titel, Rahmen und Füllung. Die Farben einer Karte bleiben in ihrem Fenster. Der Knopf unten in der Mitte ist „Schließen“, wenn ein Dorfbewohner oder Hologramm den Shop geöffnet hat, und „Zurück“, wenn der Spieler aus einem Menü kam.
- **Dieselben Preise auf einer anderen Karte.** Die Karte öffnen, die sich ändern soll → „Wie auf einer anderen Karte“ → die schon eingerichtete wählen. Klick — nur Preise, fehlende Blöcke kommen dazu. Shift+Klick — alles: Größen, Höhe, Herzen und das Fenster.
- **Das Shopfenster.** „Das Shopfenster“: Shift+Klick auf einen Block, dann auf ein Feld — er zieht um. „Reihen, Rahmen, Titel“ — 1 bis 6 Reihen, Glasrahmen, Füllung, eigener Titel.
- **Eine Karte fehlt?** Karten ohne Schutzblöcke stehen grau in der Liste: anklicken und wählen, von welcher Karte die Einstellungen kommen. Karte ausschalten: „Allgemeine Einstellungen“ → „Schutz auf dieser Karte“.
- **Viele gleiche Karten** (anarchy1, anarchy2…) stehen unter einem Knopf, bei dir und bei Spielern im Hub; andere haben eigene Knöpfe. Eigene Gruppe — „Zusammen mit Karten“ in „Allgemeine Einstellungen“.

**Ein Knopf für den Editor im Menü.** Karte des Knopfs → „Jeder Klick“ → „IB-Economy-Editor“: Berechtigung `ibeconomy.menu.admin`, Name und Symbol werden von selbst gesetzt, Spieler sehen ihn nicht.

**Spendenshop und Ränge sind zweierlei (1.5.7).** „Spenden-Shop“ — Schlüssel für alle Kisten und Sets: das Startset ist kostenlos und einmalig, die Sets für Bergmann, Bauen, Bauer und Krieger kosten Rubine. „Privilegien“ — das Fenster aller Ränge (`game/ranks.yml`, `/ranks`). Beide haben einen eigenen Knopf, ein Hologramm (`shop` und `ranks`), einen Dorfbewohner (`shop-clerk` und `rank-seller`) und einen Eintrag in `/ibe editor` → „Menüs“.

**Im Hub** gibt es keine Dollar, deshalb fragt der Spendenshop zuerst, auf welche Karte der Kauf kommt; dort wartet er auf den Spieler. Bei nur einer Karte öffnet sich der Shop sofort.

**Ränge bearbeiten.** Shift+Klick verschiebt, ein Klick auf ein leeres Feld fügt einen eigenen hinzu: Namen schreiben, die LuckPerms-Gruppe mit den Befehlen aus dem Chat anlegen, Preis und Vorteile setzen.

**Welcher Shop wo ist.** Der gemeinsame öffnet sich auf jeder Karte ohne eigenen. `vip`, `legend`, `mixed` sind zusätzliche Beispiele: von selbst stehen sie nirgends und öffnen sich nur mit Hologramm, Knopf oder Dorfbewohner mit der Aktion `shop:vip` oder mit `/donateshop vip`. Nicht nötig — mit Shift+Rechtsklick löschen. Beim Hinzufügen einer Ware stehen auch deine Kits aus `game/kits.yml` in der Liste.

**Nach dem Update.** Die Menüs von Hub, Anarchie und Survival werden bei allen neu; die alten liegen in `menus/before-1.5.7/`, die Zeilen `maps`, `command` und `hand-item` werden übernommen. Der Hub-Shop mit den Standardrängen verschwindet, eigene Preise bleiben (Kopie: `shops/shop-before-1.5.7.yml`).

**Shop nicht auf jeder Karte.** „Menüs“ → „Spenden-Shop“ → „Auf welchen Karten der Shop ist“: Ein Klick schaltet eine Karte aus. Dort gibt es keinen Shop mehr, und der Hub bietet sie nicht an. In der Datei: `donation-shop.disabled-maps`.

<a id="editor-rewards"></a>
### Aufgaben, Jobs, Ränge und Preise mit der Maus (1.5.7)

`/ibe editor` → „Aufgaben, Jobs, Belohnungen“.

| Bereich | Was du änderst |
|---|---|
| Aufgaben | Was, wie oft, jeden Tag oder jede Woche, auf welchen Karten, die Belohnung: Geld, Währung, Befehle, Pass-EP. „Allgemeine Einstellungen“: wie viele Aufgaben pro Tag und Woche |
| Jobs | Name, Beschreibung, Symbol und Lohn für jeden Block, Mob, jede Ernte und jeden Fisch. „Allgemeine Einstellungen“: Jobs gleichzeitig, höchstes Level, Zuschlag pro Level |
| Ränge | Preis, Währung, Tage, Gehalt, wie viele Schutzgebiete, Lose, Homes und Jobs, Auktionssteuer, Schmied-Rabatt, die Zeilen „was es bringt“, Kaufbefehle |
| Preise für Bestenlisten | Was jeder Platz bekommt: die Reichsten der Woche und des Monats, Kills und Spielzeit pro Tag, Woche und Wipe |
| Weg für Neue | Erste Schritte für neue Spieler — [eigenes Kapitel](#newbie-path) |

**So funktioniert eine Karte.** Zahl: Klick — mehr, Rechtsklick — weniger, Shift+Klick — selbst schreiben. Text schreibst du in den Chat, der alte lässt sich per Knopf einsetzen. Symbol — Klick auf ein Item in deinem Inventar. Listen (Befehle, Karten, Zeilen) öffnen sich zeilenweise: neu schreiben, hochschieben, entfernen, hinzufügen. „Neu hinzufügen“ legt einen Eintrag an, Shift+Rechtsklick in der Liste löscht ihn.

- **Eigene Aufgabe „Fälle 20 Bäume“.** Aufgaben → „Neu hinzufügen“ → `wood-20` → „Was zu tun ist“: „Bäume im Sägewerk fällen“ → „Wie viele“: 20 → „Belohnung: Geld“: 500 → „Name“.
- **Dem Bergmann mehr für Diamanten zahlen.** Jobs → Bergmann → „Lohn fürs Abbauen“ → Klick auf das Diamanterz. Der Block fehlt? Klick ihn in deinem Inventar an. Für einen Mob klick sein Spawn-Ei an.
- **Ein Rang für 60 statt 30 Tage.** Ändere „Tage“ **und** die Dauer im Kaufbefehl: `… addtemp vip 60d`.
- **Preise für Kills.** Preise für Bestenlisten → der Zeitraum → „Für Kills, nach Platz“ → schreib mit Leerzeichen `5000 3000 1000`: erster, zweiter und dritter Platz. So viele Zahlen, so viele Plätze.
- Wer einen Rang hat, entscheidet die LuckPerms-Gruppe: Die Gruppe selbst muss es geben.

Recht — `ibeconomy.admin`.

<a id="editor-search"></a>
### Einstellungen durchsuchen (1.5.7)

Es gibt viele Einstellungen, und die richtige in der Datei zu finden dauert. `/ibe editor` → „Einstellungen durchsuchen“ oder gleich `/ibe search tax`.

<p align="center"><a href="images/gallery/1.5.7-search.png"><img src="images/gallery/1.5.7-search.png" alt="/ibe search tax: Einstellungen zu Steuern" width="560"></a><br><sub>/ibe search tax: Einstellungen zu Steuern</sub></p>

1. Schreib ein Wort auf Englisch oder Russisch: `tax`, `auction`, `hologram`. Zwei Wörter gehen auch: `auction tax`.
2. Eine Liste öffnet sich: Name der Einstellung, was sie tut, jetziger Wert und Standard, in welcher Datei sie steht.
3. Ein Klick schaltet um oder fragt nach einem neuen Wert. Ein Rechtsklick holt den Standard zurück. Es wirkt sofort.

- Passwörter, Links und Webhooks sind mit Punkten verdeckt und nur in der Datei änderbar.
- Datenbank und Netzwerk auch nur in der Datei: Sie brauchen einen Neustart.
- Vertan? „Rückgängig“. Kürzer: `/ibe find`. Recht — `ibeconomy.admin`, Spieler sehen die Suche nicht.

<a id="orders"></a>
## 31. Kaufgesuche: `/orders`

Eine Auktion umgekehrt: ein Spieler schreibt, **was er braucht und zu welchem Preis**, andere bringen es. Praktisch für Bauende („ich brauche 2000 Steinziegel“) und für Neulinge, die sehen, womit man verdient.

```text
/orders create diamond 64 60
/orders create hand 1 2500
/orders create netherite_scrap 16 3 rubies
```

1. Die erste Zeile: „Ich kaufe 64 Diamanten zu je 60“. Das Plugin fragt nach und **friert 3840 ein** – so wird der Verkäufer immer bezahlt.
2. Jemand öffnet `/orders`, klickt das Gesuch an und gibt 10 Diamanten ab. Er bekommt sofort 600 minus Steuer, auch wenn der Käufer offline ist.
3. Die 10 Diamanten kommen in die `/ibmail` des Käufers. Gesucht sind noch 54.
4. Shift+Klick auf das eigene Gesuch schließt es: Geld für nicht Geliefertes kommt zurück. Dasselbe passiert nach `duration-hours` (7 Tage).

- `hand` sucht genau den Gegenstand in deiner Hand, mit Verzauberungen und Namen.
- Jede Karte hat eigene Gesuche. Aus dem Hub öffnet sie `/orders anarchy`: ansehen und erstellen geht, abgeben nur auf der Karte selbst. Das Menü hat Sortierung, Suche und „Meine Gesuche“; der Knopf ist auch in `/ah`.
- `orders.tax` und `orders.limits` sind [Rechte-Leitern](#auction-ranks) wie in der Auktion. Die Steuer geht in die Staatskasse.
- Ein Admin (`ibeconomy.orders.admin`) schließt jedes Gesuch mit Shift+Klick, das Geld geht an den Käufer zurück.

**Das Gesuche-Hologramm (1.5.0):** `/ibholo create gesuche orders` auf einer Karte oder `/ibholo create gesuche orders anarchy` im Hub. Fünf Gesuche mit der größten Summe, z. B. „Steve kauft 64 × Diamant zu 60$“, und die Gesamtzahl. Ein Klick öffnet die Liste. In eigenen Vorlagen: `{orders:5}`, `{orders:total}`, `{orders:map}`.

<p align="center"><img src="images/gallery/1.5.0-holograms.png" alt="Hologramme: Marktpreise und Kaufgesuche einer Karte, auch vom Hub aus (1.5.0)" width="800"></p>

<a id="market"></a>
## 32. Börse und Preisverlauf: `/market`

<p align="center"><img src="images/gallery/1.5.0-market-orders-shops.png" alt="Börse, Kaufgesuche, Spielershop-Suche, Preisverlauf und Shop-Vitrine (1.5.0)" width="800"></p>

**Die Börse** – der Server kauft und verkauft Gegenstände zu einem lebenden Preis: viele kaufen – er steigt, viele verkaufen – er fällt, dann kehrt er langsam zum Normalwert zurück. Das Menü zeigt Preis, Änderung in 24 Stunden und ein Diagramm; ein Klick auf eine Ware kauft oder verkauft 1, 16, 64 oder alles.

```yaml
# shops/exchange-market.yml
goods:
  IRON_INGOT: auto
  DIAMOND: 90
  NETHERITE_INGOT: {price: 900, min-percent: 70, max-percent: 130, step: 32}
```

- `auto` – der Grundpreis ist der `/sell`-Preis × `market.sell-price-multiplier` (1.65). Eine Zahl ist dein eigener Grundpreis.
- Ein Item mit eigenem Preis im `/shop` der Map ist auf dem Markt nie billiger (1.6.0): Kosten 16 Perlen im Shop 2 200, kostet eine auf dem Markt 137.50. Der Ankauf bleibt beim alten Preis, sonst würden Mobfarmen Geld drucken. Schalter: `market.shop-floor` oder der Knopf in `/ibe editor` → «Waren der Börse».
- `step` – wie viele Stück den Preis um `market.move-percent` (5%) bewegen. `min-percent` / `max-percent` – wie weit er vom Grundpreis abweichen darf.

**Warum sie kein Geld druckt:** Kauf- und Verkaufspreis unterscheiden sich um `spread-percent`, also ist Kaufen und sofort Verkaufen immer ein Verlust. Unter dem eigenen `/sell`-Preis des Spielers, auch mit Booster, verkauft die Börse nie. `daily-sell-limit` begrenzt die Tageseinnahmen. Mit den Standardwerten verkauft die Börse teurer, als Händler ankaufen, und kauft billiger, als sie verkaufen. Bei eigenen Preisen vergleiche sie mit deinen Händlern.

**Beispiel.** Eisen kostet in `/sell` 4, der Grundpreis ist also 6.60. Spieler kaufen 512 Barren für einen großen Bau – der Preis steigt auf etwa 7.28, und wer Eisen gelagert hat, verkauft es teurer. Einige Tage später liegt er wieder bei 6.60.

**Der Preisverlauf** ist in der Auktion: der Uhr-Knopf in `/ah` oder `/ah prices diamond`. Er zeigt, wofür Gegenstände in 1, 7 und 30 Tagen wirklich verkauft wurden; im Angebot steht der übliche Stückpreis. Gezählt werden nur einfache Gegenstände ohne Namen und Verzauberungen.

**Das Börsen-Hologramm (1.5.0):** `/ibholo create prices market` auf einer Karte oder `/ibholo create prices market anarchy` im Hub. Es zeigt Kauf- und Verkaufspreis und den Pfeil des Tages. Eigene Waren in der Vorlage `market`: `{market:DIAMOND,EMERALD,COAL}` oder `{market:5}` – die fünf mit der größten Änderung. Ein Klick öffnet die Börse dieser Karte **auch aus dem Hub**: bezahlt wird mit dem Geld dieser Karte, die Ware kommt in deren `/ibmail`. Verkaufen geht nur auf der Karte selbst, damit Items einer Karte nicht zu Geld einer anderen werden. Ohne Hologramm: `/market anarchy`, Aktion `market:anarchy`.

<a id="player-shops"></a>
## 33. Spielerläden: Schaufenster und Suche

Ein Laden ist weiterhin ein `[Trade]`-Schild an einer Truhe ([Ladenschilder](#signs)):

```text
[Trade]
64
diamond
B 500 : S 400
```

`B` – der Besitzer verkauft 64 Diamanten für 500, `S` – kauft 64 für 400. Neu in 1.5.0:

- **Schaufenster** – die Ware schwebt mit Preis über der Truhe. Ein leerer Laden wird nicht gezeigt. Mehrere Schilder an einer Truhe wechseln sich ab.
- `/findshop diamond` – wo es auf dieser Karte Diamanten gibt: günstige und gefüllte Läden zuerst, mit Lager, Koordinaten und Entfernung. `/findshop hand` – für den Gegenstand in der Hand.
- `/myshops` – deine Läden und was noch da ist; leere zuerst.
- **Server-Schilder** – `[Buy]`- und `[Sell]`-Schilder der Admins stehen auch in `/findshop`, markiert als **Server-Shop**, mit Karte und Koordinaten. Ausschalten: `player-shops.server-signs: false`. Ältere Schilder kommen nach einem Klick in die Liste.

Läden von vor dem Update kommen in die Liste, sobald jemand zum ersten Mal ihr Schild anklickt. Teleportieren ist standardmäßig aus, denn auf PvP-Karten wäre es ein Fluchtweg.

```yaml
# plugins/IBEconomy/shops/player-shops.yml
player-shops:
  teleport:
    enabled: true
    cooldown-seconds: 60
```

Gib den Spielern auch `ibeconomy.findshop.teleport`. Das Plugin sucht einen sicheren Platz beim Laden.

<a id="sell-chests"></a>
## 34. Verkaufstruhe und Verkaufsstab

<p align="center"><img src="images/gallery/1.5.0-menus.png" alt="Admin-Bereich und das Fenster der Verkaufstruhe (1.5.0)" width="800"></p>

**Die Verkaufstruhe** verkauft einmal pro Minute ihren Inhalt zu `/sell`-Preisen. Lege Sachen selbst hinein oder bringe sie mit Trichtern. **Der Verkaufsstab** verkauft per Rechtsklick den Inhalt jeder Truhe, die du öffnen darfst. Beide arbeiten nur, solange der Besitzer online ist.

`/sellchest` (oder der Button in `/ibmenu`) öffnet ein Fenster: wie es funktioniert, wie viel du heute noch verdienen kannst, Truhe und Stab per Klick kaufen. `/sellchest info` schreibt das Limit in den Chat.

```text
/sellchest
/sellchest buy
/sellwand buy
/sellchest give Steve 2
/sellwand give Steve 100
/sellwand give Steve 0
```

`give` ist für Admins (`ibeconomy.sellchest.admin`); die Zahl steht für Truhen oder Anwendungen, `0` – unbegrenzter Stab.

**Das Tageslimit ist hart.** Alle Truhen und der Stab eines Spielers teilen es, und „unbegrenzt“ gibt es absichtlich nicht: sonst würde eine Eisenfarm über Nacht das Geld entwerten. Was über dem Limit liegt, bleibt bis morgen in der Truhe.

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

**Beispiel.** Eine Farm bringt 3000 Eisenbarren am Tag zu je 4 – das sind 12000. Bei einem Limit von 10000 verkauft die Truhe 2500 Barren, 500 warten bis zum nächsten Tag. Ein VIP verkauft alles.

- Nur der Besitzer kann die Truhe öffnen und abbauen, Explosionen schaden ihr nicht. Abgebaut fällt sie wieder als Verkaufstruhe.
- **Mit dem Stab kann man keine fremden Truhen leeren.** In geschützten Gebieten (Privatblöcke und WorldGuard-Regionen) wirkt er nur für den Besitzer – `wand.claims: owner`. Andere Werte: `members` – auch Mitglieder, `never` – in keinem Gebiet, `any` – nur das Schutz-Plugin entscheidet. Er wirkt auch nicht bei Truhen, die du nicht öffnen darfst, fremden Läden und fremden Verkaufstruhen; bei Doppeltruhen werden beide Hälften geprüft. Das gilt auch für Admins.
- **Der Stab braucht das Recht** `ibeconomy.sellwand.use`, zum Kaufen und Benutzen; standardmäßig nur Operatoren. Beispiel für Spender: `/lp group vip permission set ibeconomy.sellwand.use true`.
- Booster erhöhen dieses Einkommen nicht (`use-boosters: false`); erlaubst du sie, bleibt das Limit trotzdem.
- Verkaufspreise änderst du im [Editor](#editor) oder in `shops/prices.yml`.

<a id="command-costs"></a>
## 35. Kostenpflichtige Befehle

Nimm Geld für Befehle **beliebiger Plugins**: `/home`, `/rtp`, `/fly`, `/repair`... Rund 60 beliebte Befehle stehen schon mit Preis 0 da, also kostenlos. Trage eine Summe ein, und der Befehl kostet etwas.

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

- `100` – Hauptwährung, `"5 rubies"` – eine andere, nach dem Dateinamen in `currencies/`.
- `"kit vip"` – nur `/kit vip` kostet, andere Kits bleiben kostenlos.
- Andere Namen desselben Befehls werden erkannt: ein Preis für `tpa` gilt auch für seine Aliase.
- Zu wenig Geld – der Befehl läuft nicht. Kein Recht auf den Befehl – nichts wird abgebucht.
- `confirm-from: 1000` – bei teuren Befehlen zeigt das Plugin erst den Preis und bittet um Wiederholung.
- Das Plugin des Befehls kann nach der Zahlung ablehnen (etwa wegen Abklingzeit); dieses Geld kommt nicht zurück, also keine hohen Preise bei langer Abklingzeit.
- Menüknöpfe, die einen Befehl als Spieler ausführen, kosten nichts: setze den Preis im Menü selbst.
- Für manche kostenlos: `ibeconomy.commandcost.bypass` – alles, `ibeconomy.commandcost.free.home` – ein Befehl.

Spieler sehen die Liste mit `/cmdprices`. Am einfachsten änderst du Preise im [Editor](#editor).

<a id="votes"></a>
## 36. Belohnungen für Stimmen

Spieler stimmen auf Serverlisten für deinen Server ab und bekommen Geschenke. Du brauchst **Votifier** oder **NuVotifier** – es empfängt die Stimmen der Seiten. Installiere es, trage Schlüssel und Port auf der Seite ein, und IB Economy verbindet sich selbst.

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

- `money` und `commands` – für jede Stimme. `streak` – ein Extrageschenk für Tage in Folge. `party` – ein gemeinsames Ziel: zusammen 50 Stimmen, und alle online bekommen ein Geschenk.
- Spieler offline – die Belohnung wartet auf ihn.
- `/vote` – anklickbare Seiten, deine Stimmen und Serie; `/vote top` – die Besten.
- **Test ohne Seite:** `/vote test <Name>` (Recht `ibeconomy.vote.admin`).
- Ist VotingPlugin installiert, bleibt `/vote` bei ihm.

<a id="auto-balance"></a>
## 37. Auto-Balance (standardmäßig aus)

Auf einem alten Server häuft sich Geld an und Preise steigen. Die Auto-Balance prüft einmal am Tag, wie schnell die Geldmenge wächst, und ändert leicht das **Einkommen**: `/sell`-Preise, Berufe, Geld für Mobs und Erz. Kontostände fasst sie nie an.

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

**Beispiel.** Ziel ist 1% Wachstum am Tag, das Geld wuchs aber um 4%. Morgen ist das Einkommen 95%, übermorgen 90.3% und so weiter, bis das Wachstum normal ist, aber nie unter 60%. Wird Geld knapp, steigt das Einkommen auf bis zu 130%.

Beginne mit `report-only: true`: einige Tage gibt es nur einen Bericht (`/autobalance`), nichts ändert sich. Sehen die Zahlen richtig aus, setze `false`. `/autobalance run` – jetzt rechnen, `/autobalance reset` – zurück auf 100%.

<a id="dupe-watch"></a>
## 38. Dupe-Suche

Vervielfältigte Diamanten zerstören eine Wirtschaft an einem Tag. Alle zwei Minuten zählt das Plugin Wertsachen: Inventar, Endertruhe, Shulkerkisten und Bündel darin. Hat ein Spieler mehr dazubekommen, als vom Boden, aus Truhen, Auktion, von Händlern und aus Läden kommen konnte, sieht das Team eine Warnung mit Koordinaten.

```yaml
# plugins/IBEconomy/admin/dupe-watch.yml
dupe-watch:
  interval-minutes: 2
  items:
    DIAMOND: 192
    NETHERITE_INGOT: 16
    ELYTRA: 3
```

Die Zahl sagt, wie viele Stück „aus dem Nichts“ schon verdächtig sind. Ein Diamantblock zählt als 9 Diamanten.

- `/dupecheck` – letzte Warnungen, `/dupecheck <Name>` – wie viele Wertsachen ein Spieler hat.
- **Eine Warnung ist ein Anlass zum Nachsehen, kein Beweis.** Auch Gegenstände aus Läden und Kits anderer Plugins können sie auslösen. Das Plugin nimmt selbst nichts weg.
- Warnungen sehen Spieler mit `ibeconomy.protection.alerts`. `freeze: true` friert zusätzlich das Geld des Spielers bis `/ibe unfreeze` ein.
- Es sieht nicht alles: am Boden vervielfältigte und dann aufgehobene Sachen wirken wie normales Aufheben.
- `mark-items` setzt eine versteckte Nummer auf Elytren, Dreizacke und Netheritausrüstung; zwei Gegenstände mit gleicher Nummer sind sicher ein Dupe. Standardmäßig aus: ein anderes Plugin, das ganze Gegenstände vergleicht, erkennt einen markierten vielleicht nicht mehr.

<a id="v150-actions"></a>
### Knöpfe, Hologramme und NPCs für die neuen Funktionen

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

Die ersten acht Zeilen sind für [eigene Menüs](#custom-menus), danach ein Hologramm und ein Citizens-NPC. Die Standardmenüs `/ibm` und `/ibmenu` bekommen die neuen Knöpfe von selbst; deine alten Versionen liegen in `menus/before-1.5.0/` und `config.yml.before-1.5.0`.

<a id="v150-placeholders"></a>
### Platzhalter der neuen Funktionen

| Placeholder | Was er zeigt |
|---|---|
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Deine Gesuche · Gesuche der Karte · alle Gesuche |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Preis eines Gegenstands, Änderung in 24 Std., Kauf- und Verkaufspreis |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Deine Läden · leere · alle Läden |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Verkaufstruhe: heute übrig, Limit, verkauft (auch `_formatted`, `_short`), Zahl der Truhen |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Stimmen · Tage in Folge · gemeinsames Ziel: jetzt, Ziel, übrig |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Preis eines Befehls · Einkommen nach Auto-Balance, % |

Für TAB, Scoreboard, Hologramme und Menüs. Beispiel:

```text
&f%ibeco_market_diamond% %ibeco_market_diamond_change%
&f%ibeco_orders_mine% / %ibeco_orders_total%
&f%ibeco_sellchest_left_formatted% / %ibeco_sellchest_limit_formatted%
&f%ibeco_votes_party% / %ibeco_votes_party_goal%
&f/home: %ibeco_command_price_home%
```

<!-- 1.5.1 -->
<a id="achievements"></a>
## 39. Erfolge: `/achievements` (1.5.1)

Einmalige Ziele mit Belohnung, **auf jeder Karte getrennt**: Was auf Anarchy erreicht wird, zählt nicht auf Survival, und im Hub zählt nichts. Zehn sind fertig und eingeschaltet; die Belohnung kommt sofort. Die Liste steht in `game/achievements.yml`:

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

- `type` — was zählt: `earn-money`, `sell-items`, `sell-money`, `mine`, `kill`, `quest`, `case-open`, `auction-sell`, `auction-buy`, `daily-streak`, `collection`, `contract`. Überweisungen, Handel zwischen Spielern und das Casino zählen nicht als Verdienst. `filter: DIAMOND` zählt nur dieses Erz, diesen Mob oder diese Kiste.
- `reward` — Geld dieser Karte, `currency`, `items: ["DIAMOND:5"]` und Konsolenbefehle `commands` (`%player%`, `%map%`); `text` ist ihr Name im Menü. Spieler offline oder auf einer anderen Karte — Geld kommt sofort, Items und Befehle, sobald er diese Karte betritt.
- `title` — ein Titel: Der Spieler legt ihn im Menü an, `%ibeco_title%` zeigt ihn über dein Chat-Plugin im Chat, Tab oder über dem Kopf.
- Nur was nach dem Update passiert, zählt. `/achievements reset Steve anarchy` setzt einen Spieler zurück; `reset-on-wipe: true` alle nach dem Geld-Wipe dieser Karte.

<a id="collections"></a>
## 40. Sammlungen: `/collections` (1.5.1)

Sammle ein Item-Set, gib es ab (auch in Teilen) und erhalte Geld und einen Kistenschlüssel. Fertig sind fünf Sammlungen für Anarchy (Plünderer-Set, Erze, Nether, Monster, Ende) und fünf für Survival (Fisch, Ernte, Blumen, Erze, Holz). Eine eigene in `game/collections.yml`:

```yaml
collections:
  virus-food:
    maps: [virus]
    icon: BREAD
    name: "&6Baker"
    items: ["BREAD:64", "CAKE:4", "PUMPKIN_PIE:16", "COOKIE:64"]
    reward: {money: 800, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- **So wird gezählt:** nicht von selbst. Der Spieler öffnet die Sammlung und drückt „Alles abgeben“ (oder klickt ein Item): Die Items verlassen das Inventar und zählen, Überschuss bleibt. Der Fortschritt wird gespeichert: heute 20, morgen 44. Ist alles abgegeben, kommen Geld und Schlüssel sofort. Eine Belohnung je Karte. (Erfolge zählen dagegen von selbst und nehmen nichts weg.)
- **Mit der Maus:** `/ibe editor` → Sammlungen → Neue Sammlung. Items im eigenen Inventar anklicken — sie kommen mit ihrer Menge dazu (du behältst sie); auf einem Item: Klick +1, Rechtsklick −1, Shift+Klick — Zahl, Shift+Rechtsklick — entfernen. Oben: Name, Karte, Symbol, Geld und Kistenschlüssel. Speichern — sofort sichtbar. Dort werden auch die fertigen Sammlungen geändert, abgeschaltet und gelöscht.
- Ein Klick auf ein Item gibt nur dieses ab, „Alles abgeben“ nimmt alles, was noch fehlt. Nur normale Items werden genommen — Verzaubertes oder Umbenanntes geht nicht versehentlich weg.
- Vom Hub aus zeigt `/collections survival` die Sammlungen dieser Karte, abgegeben wird aber auf der Karte selbst.
- Keine Karten namens `anarchy` und `survival`? Beim ersten Start gelten die Survival-Sammlungen für alle Karten.

<p align="center"><img src="images/gallery/1.5.1-achievements-collections.png" alt="Erfolge und Sammlungen (1.5.1)" width="800"></p>

<a id="contracts"></a>
## 41. Server-Aufträge: `/contracts` (1.5.1)

„5000 Eisen in 24 Stunden abgeben“: Die ganze Karte arbeitet zusammen, die Belohnung wird nach Anteil geteilt. Beispiel: Belohnung 30000, Alex bringt 3000 Eisen, Steve 2000 — Alex bekommt 18000, Steve 12000. Ab 5 % gibt es zusätzlich den Bonus, einen Kistenschlüssel.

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

- **Per Maus:** `/ibe editor` → Aufträge → Neuer Auftrag. Item im eigenen Inventar anklicken, Menge, Stunden, Belohnung und Karte wählen, dann „Jetzt starten“ oder „Als Vorlage speichern“.
- **Von selbst:** Eine Stunde nach dem Ende nimmt das Plugin eine zufällige Vorlage aus `game/contracts.yml` für diese Karte. Aus: `contracts.auto.enabled: false`.
- `money: auto` — `/sell`-Preis × Menge × 1,5; hier abzugeben lohnt sich also immer mehr als zu verkaufen.
- Zeit abgelaufen? Der abgegebene Teil wird bezahlt (`pay-partial`). Ein vom Admin gestoppter Auftrag wird genauso bezahlt.
- Für Spieler: Klick — 64 abgeben, Shift+Klick — alles. `max-share-percent: 40` verhindert, dass einer den ganzen Auftrag allein erledigt.

**Beispiel: Wer zuerst kommt, bekommt die Belohnung.** Ein Admin möchte ein verzaubertes Buch mit Schärfe V und bietet 50.000:

1. Lege genau so ein Buch in dein Inventar — es ist nur das Muster, du behältst es.
2. `/ibe editor` → Aufträge → Neuer Auftrag → das Buch im Inventar anklicken.
3. Menge — Shift+Klick → `1`. Stunden, Karte und Belohnung `50000` angeben.
4. „Jetzt starten“. Wer das Buch als Erster in `/contracts` abgibt, bekommt die ganze Belohnung.

Das Item muss genau passen: ein Buch mit Schärfe V und einer weiteren Verzauberung zählt nicht. Das abgegebene Item verschwindet. Als Vorlage lässt es sich nicht speichern, nur sofort starten.

**Willst du das Item selbst bekommen oder mit Rubinen zahlen?** Dann nimm einen [Kaufauftrag](#orders): Muster in die Hand und `/orders create hand 1 100 rubies`. 100 Rubine werden abgebucht und warten; wer zuerst das gleiche Item bringt, bekommt sie, das Item kommt in dein `/ibmail`. Auch normale Spieler können Aufträge erstellen.

<a id="live-auction"></a>
## 42. Live-Auktion: `/bid` (1.5.1)

Einmal pro Stunde bietet der Server selbst ein seltenes Los auf einer zufälligen Karte mit mindestens zwei Spielern an. Gebote stehen im Chat; das normale `/ah` bleibt unberührt. Lose stehen in `shops/live-auction.yml`:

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

- Das Fenster öffnet sich mit `/bid` oder per Klick auf das Hologramm: Gebotsknöpfe (kleinstes, +10%, +25%, +50%) und eigener Betrag. Auch vom Hub aus (`auction.live.bids-from-hub`): das Geld kommt von der Auktionskarte, den Preis gibt es, sobald der Gewinner diese Karte betritt.
- Ein Gebot zieht das Geld sofort ab; sobald jemand mehr bietet, kommt es zurück. Das Geld des Gewinners geht in die Serverkasse — die Auktion nimmt also Geld aus dem Umlauf.
- Ein Gebot in den letzten 10 Sekunden verlängert die Auktion, niemand gewinnt per Klick in letzter Sekunde.
- `weight` — wie oft ein Los kommt (`0` — nur von Hand), `maps` — wo. Ein Los können Items oder Befehle sein: Schlüssel, Rang, Haustier.
- Der Server ist mittendrin abgestürzt? Das Gebot kommt beim nächsten Start zurück.

<p align="center"><img src="images/gallery/1.5.1-contracts-auction.png" alt="Verträge, Live-Auktion, Geschenke (1.5.1)" width="800"></p>

<a id="my-stats"></a>
## 43. Meine Statistik: `/mystats` (1.5.1)

Woher das Geld kam und wohin es ging: heute, 7 oder 30 Tage, mit Balken und den größten Quellen und Ausgaben. Knöpfe wechseln Währung und Karte. Jede einzelne Buchung steht weiter in `/history`.

- Rückzahlungen sind kein Einkommen: Ein überbotenes Gebot oder ein geschlossenes Kaufgesuch senkt nur die Ausgaben.
- Admins sehen jeden: `/mystats Steve month anarchy` (`ibeconomy.mystats.others`).

<p align="center"><img src="images/gallery/1.5.1-stats.png" alt="Meine Statistik: Tag, Woche, Monat (1.5.1)" width="800"></p>

<a id="gifts"></a>
## 44. Geschenke aus dem Donation-Shop (1.5.1)

Rechtsklick auf eine Ware in `/donateshop` oder „Einem Freund schenken“ im Kauffenster, dann Kopf wählen oder Namen eingeben. Du zahlst, der Freund bekommt es.

- Freund offline — das Geschenk kommt beim Beitritt. Ware an eine Karte gebunden — sie wartet dort.
- Der Freund hat den Rang schon oder die Ware ist nicht für seinen Rang — das Geld geht an den Schenkenden zurück.
- Nicht verschenkbar: `donation-shop.gifts.not-for-gift: [vip-30]`.

<a id="case-editor"></a>
## 45. Kisten per Maus: `/ibe editor` → Kisten (1.5.1)

Alle vorhandenen Kisten öffnen sich sofort; geschrieben wird in dieselbe `cases/cases-templates.yml` wie bei den Befehlen. **Beispiel:** Kiste öffnen → Kartenknopf oben → Anarchy → „Eigene Preise: leer beginnen“ → Netheritbarren im eigenen Inventar anklicken → Knopf „+ Geld“ → `5000`. Anarchy hat nun zwei eigene Preise, Schlüssel und Kosten bleiben gemeinsam.

- Ein Klick auf ein Item im eigenen Inventar fügt es mit Verzauberung und Namen hinzu; du behältst es.
- Auf einem Preis: Klick +1, Rechtsklick −1 Gewicht, Shift+Klick — andere Seltenheit, Shift+Rechtsklick — genaue Zahl oder löschen. Die echte Chance in % ist sofort zu sehen.
- Knöpfe oben: Geld, Rang, Schlüssel, Totem, Level, Befehl. Unten: Preis ohne Schlüssel und ob ein Schlüssel nötig ist.
- Neue Kisten entstehen ebenfalls dort; auf einen Block setzen: `/ibcase create spawn1 event`.

**Der Kartenknopf einfach erklärt.** Stell dir vor, eine Kiste hat ein Blatt mit ihren Preisen. Meist gibt es ein Blatt für den ganzen Server: im Fenster heißt es **„alle Karten“**. Änderst du es, ändern sich die Preise überall. Brauchst du keine unterschiedlichen Preise, lass den Knopf in Ruhe.

Eine Karte kann aber ein eigenes Blatt haben. **Beispiel:** In der Kiste liegen Diamant und Elytren, auf Anarchy soll TNT fallen.

1. Öffne die Kiste und drücke den Kartenknopf, bis „Anarchy“ erscheint. Der Rahmen wird grau: Anarchy hat noch kein Blatt, dort fällt dasselbe wie überall.
2. Drücke unten „Eigene Preise für Anarchy: leer beginnen“. Der Rahmen wird lila — dieses Blatt gilt nur für Anarchy.
3. Klicke TNT in deinem Inventar an. Fertig.

| Wo die Kiste geöffnet wird | Was fällt |
|---|---|
| Anarchy | TNT |
| Survival, Virus und alle anderen | Diamant oder Elytren |

Schlüssel und Kosten sind auf allen Karten gleich.

**Einen Preis nur auf einer Karte entfernen.** Zum Beispiel soll der goldene Apfel auf Virus nicht fallen, auf den anderen Karten aber bleiben:

1. Öffne die Kiste und drücke den Kartenknopf, bis „Virus“ erscheint.
2. Drücke unten den grünen Knopf „Eigene Preise für Virus: Kopie nehmen“. Virus hat nun dieselben Preise, sie lassen sich aber getrennt ändern; der Rahmen wird lila.
3. Shift+Rechtsklick auf den Apfel → „Löschen“ (Shift+Klick).
4. Fertig, Fenster schließen. **Speichern ist nicht nötig: jeder Klick wird sofort geschrieben.** Prüfe: Auf Virus fehlt der Apfel, bei „alle Karten“ ist er noch da.

Welcher Knopf: der **grüne „Kopie nehmen“** — um ein paar Preise zu ändern oder zu entfernen; **„leer beginnen“** — wenn die Karte ganz andere Preise braucht.

**Alle Knöpfe des Kistenfensters**

| Knopf | Was er tut |
|---|---|
| **Karte** | Wessen Preisblatt offen ist. **Alle Karten** — überall dieselben Preise; eine Karte mit Namen — Preise nur dort. Klick — die nächste, nach der letzten wieder „alle Karten“ |
| **Eigene Preise: Kopie nehmen / leer beginnen** (grauer Rahmen) | Gibt der Karte ein eigenes Blatt: mit denselben Preisen, um einige zu ändern, oder leer. Solange es leer ist, fällt dasselbe wie überall |
| **Wieder dieselben Preise wie überall** | Shift+Klick löscht das eigene Blatt der Karte |
| **+ Geld, + Rang, + Schlüssel, + Totem, + Level, + Befehl** | Fügt einen Preis hinzu, der kein Item ist; der Wert kommt in den Chat: `500`, `25 rubies`, `7d`. Ein Befehl kann nach dem Strich einen Namen haben: `give %player% diamond 5 \| &b5 Diamanten` |
| **Ein Preis** | Gewicht und echte Chance: 60 + 30 + 10 ergeben 60%, 30% und 10% |
| **Preis ohne Schlüssel** | Was das Öffnen ohne Schlüssel kostet. `0` — nicht für Geld |
| **Öffnet mit Schlüssel: an** | Ein Schlüssel öffnet die Kiste, mit Preis auch Geld |
| **Öffnet mit Schlüssel: aus** | Schlüssel passen gar nicht: nur Geld oder gratis nach Zeit (`free-every-hours`) |

<p align="center"><img src="images/gallery/1.5.1-case-editor.png" alt="Editor und Kisten mit der Maus (1.5.1)" width="800"></p>

<a id="doctor"></a>
## 46. Einstellungen prüfen: `/ibe doctor` (1.5.1)

Liest deine Einstellungen und sagt, was falsch ist und wie man es behebt. **Ändert nichts.** Auch als Knopf im Editor.

- Geldschleifen: Ein Item ist billiger zu kaufen als zu verkaufen — auf jeder Karte, zwischen Händlern, Menüs und `/sell`, auch über Crafting.
- Welten ohne Karte, falsche Kartennamen in Listen, kaputte yml-Dateien mit Zeilennummer.
- Kistenpreise und Belohnungen, die nicht gehen: fehlender Schlüssel, Rang, Währung, Item oder Befehl.

<a id="shop-import"></a>
## 47. Shops aus ShopGUI+ und EconomyShopGUI (1.5.1)

Lege deren Ordner in `plugins/` (das Plugin selbst darf weg) und führe den Befehl aus: erst eine Vorschau, vor der Bestätigung wird nichts geschrieben. Jeder Bereich wird ein Seitenmenü in `menus/`, dazu ein Menü mit allen Bereichen.

```text
/ibe import shopgui
/ibe import economyshopgui
/ibe confirm
/ibmenus open shopgui
```

- Preise werden pro Stück umgerechnet und gegen den Spieler gerundet. Waren, die teurer verkauft als gekauft werden, erscheinen rot — vor dem Öffnen korrigieren.
- Verzauberte und benannte Items, Tränke, Spawner und Befehle werden übersprungen und aufgelistet.
- Deine `prices.yml`, Händler und Menüs bleiben. Für `/shop` trage `command: shop` in `menus/shopgui.yml` ein.

<a id="web-manage"></a>
## 48. Verwaltung über die Website und Discord-Bericht (1.5.1)

**Beides ist standardmäßig aus.** `web-panel.manage.enabled: true` fügt dem Web-Panel die Seite „Verwalten“ hinzu: Geld geben oder nehmen, `/sell`-Preise ändern, Funktionen schalten.

- Wer den Token kennt, kann die Wirtschaft ändern: Panel hinter HTTPS oder Firewall halten. `max-amount` begrenzt eine Aktion.
- Jede Aktion steht mit IP-Adresse in `admin-actions.log` und in der `/history` des Spielers.

**Tagesbericht** (`daily-report.enabled: true`, braucht den Discord-Webhook): einmal am Tag — wie viel Geld es gibt, wie viel entstand und verschwand, Hauptquellen und die Reichsten. `/ibe report` zeigt ihn sofort, `/ibe report discord` sendet ihn.

<a id="wipe-schedule"></a>
## 49. Geplanter Geld-Wipe (1.5.1)

**Standardmäßig aus. Setzt Konten zurück, nicht Welten oder Items.** Es ist derselbe Wipe wie `/ibe reset`: Sicherung, Saison in die Ruhmeshalle (das Hologramm früherer Saisons läuft weiter), Zurücksetzen und erst dann die Preise für die Besten.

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

- Spieler werden einen Tag, eine Stunde, 10 Minuten und eine Minute vorher gewarnt (`warn-minutes`).
- Geld lässt sich nicht durchschmuggeln: Kaufgesuche, Gebote, Festgeld und Kopfgelder werden zuerst zurückgegeben und mit zurückgesetzt, alte Schecks dieser Karte verfallen (`seasons.clear-frozen`). Das gilt auch für `/ibe reset` von Hand.
- War der Server zu der Stunde aus, läuft der Wipe, wenn weniger als 6 Stunden vergangen sind, sonst wartet er auf den nächsten Termin.
- Probiere ihn zuerst auf einer Serverkopie. Den Termin zeigen `%ibeco_wipe_date%` und `%ibeco_wipe_time%`.

<a id="v151-files"></a>
## 50. Dateien in Ordnern, Hologramme, Platzhalter

Seit 1.5.1 sind die Dateien in Ordner sortiert. **Sie ziehen von selbst um** beim ersten Start, der Inhalt bleibt gleich; `FILES.txt` im Plugin-Ordner sagt, was wo liegt.

**Nichts von Hand, und nichts geht verloren.** Du tauschst die Jar und startest den Server; das Plugin legt die Ordner an und sortiert jede Datei ein. Deine Preise, Händler, Kisten, Kits, Hologramme und alle geänderten Zeilen bleiben genau so — nur der Ort ändert sich. Kontostände (`data.db`), `config.yml`, `currencies/`, `lang/` und `menus/` ziehen gar nicht um. Bearbeite die Dateien ab jetzt am neuen Ort.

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

Eine nach alter Anleitung abgelegte Datei zieht ebenfalls um. Gibt es sie an beiden Orten, gilt die neue, und die Konsole meldet es. Zurück zu 1.5.0: eine Kopie des Ordners wiederherstellen.

Neue Hologramme und Knöpfe. Im Hub die Karte angeben — das Hologramm zeigt und öffnet genau sie:

```text
/ibholo create ct contracts anarchy
/ibholo create ac achievements survival
/ibholo create la liveauction
/ibholo create b1 button collections:survival
/npc command add ibeconomy open <p> contracts:anarchy
[action] achievements   [action] collections:survival   [action] contracts   [action] liveauction   [action] mystats
```

<p align="center"><img src="images/gallery/1.5.1-holograms.png" alt="Hologramme: Verträge, Erfolge, Live-Auktion (1.5.1)" width="800"></p>

| Placeholder | Was er zeigt |
|---|---|
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Erreichte Erfolge und Gesamtzahl; Karte am Ende — diese Karte |
| `%ibeco_title%` · `%ibeco_title_<map>%` | Der gewählte Titel |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | Der erste laufende Auftrag: Item, abgegeben, Menge, Prozent, Zeit, Belohnung, dein Anteil (`mine`) |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Live-Auktion: Los, Gebot, Führender, Zeit, Karte, Zeit bis zur nächsten |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Geld für Tag, Woche oder Monat: `in`, `out`, `net` (auch `_formatted`, `_short`) |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Datum des nächsten geplanten Wipes und die Zeit bis dahin |

<a id="all-lists"></a>
## 51. Alle Befehle, Rechte und Platzhalter

Die vollständigen Listen des Plugins an einem Ort.

<details>
<summary><b>Spielerbefehle</b></summary>

| Befehl | Aliase | Funktion | Berechtigung |
|---|---|---|---|
| `/balance [Spieler] [Währung]` | `bal`, `money` | Stand auf der aktuellen Karte; mit Währung auf allen Karten | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <Spieler> <Betrag> [Währung]` | | Überweisung. Große Beträge fragen nach Bestätigung | `ibeconomy.pay` |
| `/pay * <Betrag>` | | Allen Spielern online zahlen | `ibeconomy.pay.all` |
| `/baltop [Währung] [Karte] [Seite] [text]` | `balancetop`, `moneytop` | Reichste Spieler (Menü oder Chat). Beliebige Reihenfolge: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — im Chat statt im Menü | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Überweisungen annehmen oder ablehnen | `ibeconomy.paytoggle` |
| `/withdraw <Betrag> [Währung]` | `banknote` | Scheck ausstellen | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <Betrag\|all>\|upgrade\|info]` | | Bank; ohne Argumente öffnet sich das Menü | `ibeconomy.bank` |
| `/exchange <von> <nach> <Betrag> [Karte]` | `convert` | Währungen tauschen | `ibeconomy.exchange` |
| `/payrequest <Spieler> <Betrag> [Währung]` | `requestmoney` | Um Zahlung bitten (klickbar: Zahlen / Ablehnen) | `ibeconomy.payrequest` |
| `/history [Währung] [Seite] [pay\|bank\|shop\|earn\|game\|admin\|other] [chat]` | `transactions` | Eigener Verlauf im Menü | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Gemeinschaftskonten: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Befehl einer Zusatzwährung (in ihrer Datei festgelegt) | `ibeconomy.balance` |
| `/withdraw <Betrag> [Währung] <Spieler>` | | Persönlicher Scheck: nur dieser Spieler kann ihn einlösen | `ibeconomy.banknote.personal` |
| `/loan [take <Betrag>\|repay [Betrag\|all]]` | `credit` | Kredit | `ibeconomy.loan` |
| `/termdeposit [open <Plan> <Betrag>\|close <Nr>]` | `term` | Festgeld | `ibeconomy.termdeposit` |
| `/ibmenu` · `/ibmenu admin` | — | Hauptmenü mit allen Funktionen (Fenster ab 1.21.6, sonst Truhe) · Admin-Bereich des Hauptmenüs | `ibeconomy.menu` · `ibeconomy.menu.admin` |
| `/ibmenus [open <menu> [player]\|list\|reload]` | `cmenu` | Eigene Menüs aus `menus/`: open, list, reload | `ibeconomy.menus.admin` |
| `/jobs [join\|quit <job>]` | `job` | Berufe: Menü, anfangen, kündigen | `ibeconomy.jobs` |
| `/booster [buy <id>]` · `/booster give\|clear <player>` | `boosters`, `boost` | Verdienst-Booster: Menü, kaufen; Admin give/clear | `ibeconomy.booster` · `ibeconomy.booster.admin` |
| `/ibstatue podium\|set\|move\|remove\|list` | `ibstatues` | Top-Statuen: podium, set, move, remove, list | `ibeconomy.statues.admin` |
| `/ibkit [kit]` | — | Kit abholen; ohne Namen — deine Kits | `ibeconomy.kit` |
| `/ibkits list\|give\|reset\|reload\|import` | `joinkits` | Kits: list, give, reset, reload, import cmi | `ibeconomy.kits.admin` |
| `/daily` | `reward` | Tägliche Belohnung | `ibeconomy.daily` |
| `/lottery [buy [Anzahl] [Karte]]` | `lotto` | Lotterie | `ibeconomy.lottery` |
| `/bounty [list\|set <Spieler> <Betrag>\|<Spieler>]` | `hunt` | Kopfgelder | `ibeconomy.bounty` |
| `/casino [<Spiel>\|stats [Spieler]]` | | Das Casino-Menü: neun Spiele, ein Klick öffnet eins; `stats` — deine Ergebnisse | `ibeconomy.casino` |
| `/coinflip [<Betrag> [heads\|tails]]` · `<Spieler> <Betrag>` · `accept\|deny <Spieler>` · `cancel` · `toggle` · `stats` | `cf` | Münzwurf: eine Wett-Tafel und Herausforderungen | `ibeconomy.casino.coinflip` |
| `/jackpot [Betrag]` · `/rps <Spieler> <Betrag>` · `accept\|deny <Spieler>` | `jp` | Jackpot (gemeinsamer Topf), Schere-Stein-Papier | `ibeconomy.casino.jackpot`, `.rps` |
| `/crash [Betrag [auto]]` · `cashout` · `/roulette [<red\|black\|green> <Betrag>]` | | Crash, Roulette | `ibeconomy.casino.crash`, `.roulette` |
| `/mines [Betrag [Minen]]` · `/tower [Betrag [easy\|medium\|hard]]` · `/blackjack [Betrag]` | `bj` | Minen, Turm, Blackjack gegen den Server | `ibeconomy.casino.mines`, `.tower`, `.blackjack` |
| `/sell [hand\|all\|<Gegenstand>]` · `/worth [Gegenstand]` | | Gegenstände verkaufen, Preise ansehen | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop [Karte|Shop [Karte]]` | `dshop` | Spenden-Shop | `ibeconomy.shop` |
| `/subscriptions` | `subs` | Eigene wiederkehrende Zahlungen | `ibeconomy.subscriptions` |
| `/coins withdraw <Betrag>` · `deposit [hand\|all]` | `coin` | Physische Münzen | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <Betrag>]` | `cbank` | Clankasse (abheben: nur Anführer) | `ibeconomy.clanbank` |
| `/pay` |  | Ohne Argumente: Menü mit Köpfen der Online-Spieler → Betrag → Bestätigung | `ibeconomy.pay` |
| `/trade <Spieler>` · `accept` · `deny` | `ibtrade` | Sicherer Handel mit Items und Geld | `ibeconomy.trade` |
| `/halloffame <Karte> [Saison]` · `/baltop <Karte> season [n]` | `hof`, `seasons` | Ranglisten vergangener Saisons | `ibeconomy.halloffame` |
| `/mapmoney [<von>] <nach> <Betrag>` | `movemoney` | Eigenes Geld auf eine andere Karte verschieben (Gebühr, eine Richtung) | `ibeconomy.mapmoney` |
| `/realty [list\|buy\|rent\|extend\|my\|info\|sell\|tp] <Region>` | `estate`, `houses` | WorldGuard-Regionen kaufen oder mieten | `ibeconomy.realty` |
| `/goal` · `give <Ziel> <Betrag>` | `goals`, `crowdfund` | Serverziele | `ibeconomy.goal` |
| `/referral <Spieler>` | `ref`, `invitedby` | Angeben, wer dich eingeladen hat | `ibeconomy.referral` |
| `/insurance [buy <Tage>]` | `insure` | Versicherung gegen Geldverlust beim Tod | `ibeconomy.insurance` |
| `/lend <Spieler> <Betrag> <Prozent> <Tage>` · `accept` · `deny` · `repay` · `list` | `p2ploan` | Kredite zwischen Spielern | `ibeconomy.lend` |
| `/promo <Code>` | `promocode` | Promo-Code einlösen | `ibeconomy.promo` |
| `/ibcase [keys\|history]` | `cases`, `crates` | Deine Kistenschlüssel und letzten Preise | `ibeconomy.case.use` |
| `/ah` | `auction` | Die Auktion deiner Karte (Menü) | `ibeconomy.auction` |
| `/ah sell <Preis> [Anzahl] [Währung]` · `/ah bid <Start> [Währung]` | | Den Gegenstand in der Hand einstellen · Auktion mit Geboten | `ibeconomy.auction` |
| `/ah player <Name>` · `/ah search <Text>` · `/ah my` · `/ah help` | | Angebote eines Spielers · Suche · deine Angebote · Hilfe | `ibeconomy.auction` |
| `/ibmail` · `/ibmail send <Spieler> [Notiz]` | `mail`, `parcels` | Briefkasten · den Gegenstand in der Hand schicken | `ibeconomy.auction` |
| `/orders [map]` · `/orders create <item\|hand> <amount> <price> [currency]` · `my` · `search <text>` | `order` | Kaufgesuche: Menü · erstellen · eigene · suchen | `ibeconomy.orders` |
| `/market [map]` · `/market buy <item> <n>` · `/market sell <item> <n\|all>` |  | Börse mit Diagrammen · kaufen · verkaufen | `ibeconomy.market` |
| `/clan` · `create <name> <tag>` · `list` · `join` · `leave` · `invite` · `accept` · `deny` · `kick` · `role` · `transfer` · `bank` · `chest` · `home` · `sethome` · `delhome` · `chat` · `tag` · `levels` · `settings` · `rename` · `desc` · `log` · `top` · `disband` · `base` · `tasks` · `boost` · `salary` · `bonus` · `ally` · `unally` · `war` · `fame` | `clans` | Clans: Menü, Gründen, Beitreten, Rollen, Bank, Lager, Home, Tag, Tops | `ibeconomy.clan` |
| `/cc [text]` | `clanchat` | Clan-Chat | `ibeconomy.clan` |
| `/ac <text>` | — | Nachricht an den Clan und Verbündete | `ibeconomy.clan` |
| `/dmarket [map]` · `player` · `search` · `my` | `rubymarket` | Spendenmarkt: Items gegen Rubine | `ibeconomy.dmarket` |
| `/dmarket sell <price> [amount]` |  | Item in der Hand für Rubine anbieten | `ibeconomy.dmarket` |
| `/topkills [day\|week\|wipe\|all] [map\|server]` · `/toponline` | `killtop`, `playtop` | Top-Kills · Top-Spielzeit | `ibeconomy.playertops` |
| `/ah prices [item]` |  | Preisverlauf der Auktion | `ibeconomy.auction` |
| `/findshop [item\|hand]` · `/myshops` | `shops` | Laden auf deiner Karte finden · eigene Läden | `ibeconomy.findshop` |
| `/sellchest` · `/sellchest buy` · `/sellwand buy` |  | Dein Limit und deine Truhen · Truhe oder Stab kaufen | `ibeconomy.sellchest` |
| `/cmdprices` |  | Kostenpflichtige Befehle und Preise | `ibeconomy.commandcost.list` |
| `/vote` · `/vote top` |  | Abstimmungsseiten, deine Stimmen · die Besten | `ibeconomy.vote` |
| `/achievements [map]` | `ach` | Ziele mit Belohnung auf deiner Karte | `ibeconomy.achievements` |
| `/collections [map]` | `collection` | Sammlungen deiner Karte: Items abgeben | `ibeconomy.collections` |
| `/contracts [map]` | `contract` | Server-Aufträge deiner Karte | `ibeconomy.contracts` |
| `/bid` · `/bid <amount>` | `liveauction` | Live-Auktion: öffnen, bieten | `ibeconomy.auction.live` |
| `/mystats [day\|week\|month] [map]` | `moneystats` | Deine Einnahmen und Ausgaben mit Balken | `ibeconomy.mystats` |
| `/quests` | `tasks` | Tägliche und wöchentliche Aufgaben | `ibeconomy.quests` |
| `/path [Karte]` (1.5.7) | `newbie` | Der Weg für Neue: Schritte und Belohnungen | `ibeconomy.path` |
| `/moveitems [Karte]` (1.5.8) | `itemmove` | Items zwischen Anarchys umziehen | `ibeconomy.moveitems` |
| `/arena [id]` (1.6.0) | | Fenster der Arenen; `/arena pvp-1` — direkt in diese | `ibeconomy.arena` |
| `/arena leave` (1.6.0) | | Arena verlassen | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` (1.6.0) | | Top der Arena-Kämpfer | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | | dasselbe wie `/arena`: Fenster der Arenen; `/pvp pvp-1` — direkt in diese, `/pvp leave` — hinaus | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` (1.6.0) | | Duelle: Fenster oder gleich die Herausforderung | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | | Duell mit Server-Kit: eigene Sachen werden verwahrt und kommen zurück | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | | Duell um Geld mit eigenen Sachen, beide behalten das Inventar | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | | Duell um alles: der Einsatz und das ganze Inventar des Verlierers | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` (1.6.0) | | Herausforderung annehmen, ablehnen | `ibeconomy.duel` |
| `/duel test [arena]` (1.6.0) | | Admin probiert die Duell-Arena allein: Punkte und Anzeige, ohne Einsatz; raus mit `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` (1.6.0) | | ob Sie im Kampf sind, Neulingsschutz | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` (1.6.0) | | PvP für sich aus- und einschalten | `ibeconomy.pvp.toggle` |
| `/mapevents` (1.6.0) | | Ereignisse der Karte: was läuft und wann das Nächste kommt | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` (1.6.0) | | ein Ereignis starten oder stoppen | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` (1.6.0) | | Teleport zum Ort, etwa 10 Blöcke davon entfernt | `ibeconomy.mapevents.admin` |
| `/contest` (1.6.0) | | laufender Wettbewerb und Ihre Punkte | `ibeconomy.contest` |
| `/courier` (1.6.0) | | ein Paket nehmen | `ibeconomy.courier` |
| `/battleitems` (1.6.0) | | die Liste der Kampfgegenstände und ihre Rezepte | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` (1.6.0) | | einem Spieler einen Kampfgegenstand geben | `ibeconomy.battleitems.admin` |
| `/trap` (1.6.0) | | das Rezept und wie man die Falle benutzt | `ibeconomy.trap` |
| `/trap give <player> [amount]` (1.6.0) | | einem Spieler die Falle geben | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` (1.6.0) | | volle Kopie zurückholen; abbrechen | `ibeconomy.admin` |
| `/ibe restore mysql [Name]` (1.6.0) | | Dateien aus der Kopie in MySQL zurückholen; ohne Namen — die Liste | `ibeconomy.admin` |
| `/pass` | `battlepass` | Saisonpass | `ibeconomy.pass` |
| `/events` | `ecoevents` | Wirtschafts-Events: laufend, Zeitplan, Boni | `ibeconomy.events` |
| `/ah <Karte>` · `/quests <Karte>` · `/pass <Karte>` | | Auktion, Aufgaben, Pass dieser Karte öffnen (auch aus dem Hub) | |

</details>

<details>
<summary><b>Adminbefehle</b></summary>

| Befehl | Funktion |
|---|---|
| `/eco give\|take\|set <Spieler> <Betrag> [Währung] [Karte]` | Kontostand ändern. Mit `order:<id>` für Spenden-Shops: dieselbe Bestellung wird nie doppelt ausgeliefert |
| `/eco reset <Spieler> [Währung] [Karte]` | Auf das Startguthaben zurücksetzen |
| `/eco history <Spieler> [pay\|bank\|shop\|earn\|game\|admin] [Seite] [Währung]` | Verlauf |
| `/eco audit [24h] [pay\|bank\|shop\|earn\|game\|admin\|other] [>sum] [currency] [page]` (1.6.2) | Die letzten Vorgänge **aller Spieler**: für eine Zeit, einer Art (`pay` `bank` `shop` `earn` `game` `admin` `other`), ab einer Summe. Ein Klick öffnet den Verlauf des Spielers |
| `/eco audit top [24h] [currency]` (1.6.2) | Wer am meisten Geld vom Server bekommen hat |
| `/rubies give\|take\|set <Spieler> <Betrag>` | Dasselbe für eine Zusatzwährung |
| `/ibeconomy reload` | Konfiguration, Währungen und Texte neu laden |
| `/ibeconomy info` · `currencies` · `groups` | Status, Währungsliste, Kartenliste |
| `/ibeconomy network` | Netzwerk: welche Server laufen |
| `/ibeconomy reset <Währung> <Karte\|all> <Betrag> [--force]` | Wipe einer Währung auf einer Karte. Geschützte Währungen brauchen `--force` |
| `/ibeconomy startbalance <Währung> <Karte> <Betrag\|default>` | Startguthaben für neue Spieler auf einer Karte |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Kontostände importieren (CMI, XConomy und TNE aus ihrer SQLite-Datenbank) |
| `/ibeconomy import sqlite` | Alles aus `data.db` nach MySQL übernehmen |
| `/contracts start <preset\|random> [map]` · `/contracts stop <id>` · `/bid start <lot\|random> [map]` · `/bid stop` · `/achievements reset <player> [map]` | Auftrag oder Live-Auktion starten/stoppen; Erfolge zurücksetzen |
| `/ibeconomy doctor` · `/ibeconomy report [discord]` · `/ibeconomy import shopgui\|economyshopgui` | Einstellungen prüfen; Wirtschaftsbericht; Shops importieren |
| `/ibeconomy hide\|unhide <Spieler>` | Spieler in der Bestenliste ausblenden |
| `/ibeconomy players` | Admin-Menü: Spieler → Kontostände, Klick zum Geben oder Nehmen; „← Zurück“ führt zur Spielerliste; die Karten-Taste wählt, wohin Dollar gehen (nie in den Hub) |
| `/ibeconomy menu` (1.6.2) | Das Menü der Karte öffnen, auf der man steht, wie `/ibm` |
| `/ibeconomy update` | Sofort nach einer neuen Version suchen |
| `/ibeconomy welcome [Spieler]` | Begrüßung beim Betreten anzeigen |
| `/ibeconomy backup` · `backups` · `restore <Datei>` | Sicherungen |
| `/ibeconomy freeze\|unfreeze <Spieler>` · `frozen` | Schutz: Geld eines Spielers einfrieren |
| `/ibeconomy confirm` · `cancel` | Wipe, Import oder Wiederherstellung bestätigen oder abbrechen |
| `/eco undo <Nr>` | Vorgang rückgängig machen (`#Nr` aus `/eco history`); eine Überweisung geht an den Absender zurück. `/eco undo <Spieler>` zeigt die letzten Vorgänge des Spielers; Zeilen in `/eco history` sind anklickbar |
| `/eco stats [Tage]` | Wirtschaftsstatistik: Summen, erzeugtes und entferntes Geld nach Typ |
| `/treasury` · `give <Spieler> <Betrag> [Währung] [Karte]` · `take <Betrag> [Währung] [Karte]` · `add <Betrag> [Währung] [Karte]` | Serverkasse |
| `/toprewards` | Top-Belohnungen: Zeiträume, Preise, Restzeit |
| `/toprewards payout <Zeitraum>` | Top-Belohnungen jetzt auszahlen und einen neuen Zeitraum starten |
| `/ibtrader holo <id\|all> <setting> <value>` · `/ibcase holo` · `/ibstatue holo` | Schrift über gesetztem NPC, Kiste, Statue |
| `/clanadmin list \| info \| rename \| leader \| kick \| xp \| bank \| vault \| log \| freeze \| delete \| spy \| base <tag> [remove] [map] \| point create\|delete\|list` | Jeden Clan verwalten |
| `/privat` · `info` · `add\|remove <Spieler>` · `list` · `view` · `menu` · `toggle` | Grundstücke per Block |
| `/privat repair` · `upgrade` · `shield <Stunden>` · `hide` · `holo [on\|off]` · `effects` · `shop` · `sethome` | Grundstück: Reparatur, Schild, versteckt, Effekte, Shop |
| `/phome [n]` · `/privat home [n]` | Teleport zum eigenen Grundstück |
| `/privat give <Spieler> <Art> [Anzahl]` · `delete` · `list <Spieler>` · `cleanup [180] [map] [confirm]` | Admin: Grundstücke |
| `/lottery draw` | Lotterie jetzt ziehen |
| `/loan info <Spieler>` · `forgive <Spieler>` | Kredit eines Spielers ansehen oder erlassen |
| `/ibeconomy open <Spieler> <Aktion>` | Menü für einen Spieler öffnen: `bank`, `top`, `shop`, `daily`, `lottery`, `realty`, `exchange`, `trader:<id>`, `case:<id>`, `casino:<Spiel>`, `command:...` und mehr (NPCs anderer Plugins, Knöpfe) |
| `/ibholo create [Name] <Vorlage> [Argument]` · `templates` · `set` · `text` · `move` · `delete` · `list` · `refresh` | Hologramme aus 67 Vorlagen: Tops, Mine, Ziel, Lotterie, Staatskasse, Event, Infotafel, persönlicher Kontostand, Knöpfe; Animationen, Größe, Hintergrund, Klick-Aktion (auch `/ibe holo`) |
| `/ibtrader create <id> [Vorlage\|Mob] [Karte]` · `presets` · `additem` · `addcommand` · `addtrade` · `set` · `move` · `list` · `info` · `open` · `delete` | NPC-Händler: Laden für Geld, Dorfbewohner-Fenster, Angestellte, die Menüs öffnen |
| `/ibcase create <id> <template> [Karte]` · `delete` · `list` · `templates` · `givekey <player> <template> [n] [virtual\|item]` · `takekey` · `givetotem` · `additem` · `open` · `addprize` · `template create\|set\|map\|removeitem\|delete\|info` | Kisten: auf einen Block setzen, Schlüssel und Totems geben, Preise hinzufügen |
| `/slots create <id>` · `delete <id>` · `list` | Spielautomaten: der angesehene Block wird zum Automaten |
| `ibtopup <Spieler> <Betrag> [Zahlungs-ID]` | Spenden-Aufladung über Konsole oder Website; dieselbe Zahlungs-ID wird nie doppelt ausgezahlt |
| `/ibeconomy reset ...` (1.2.0) | Vor dem Wipe: Backup aller Kontostände und die Rangliste der Karte als Saison |
| `/realty add <Region> sale <Preis> [Währung] [Welt]` · `add <Region> rent <Preis> <Tage> ...` · `remove\|free <Region>` · `cleanup [180] [map] [confirm]` | WorldGuard-Regionen anbieten, entfernen, räumen |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Minen, die sich auffüllen |
| `/goal create <id> <Betrag> [Name]` · `addcmd <id> <Befehl>` · `clearcmd` · `delete` · `reset <Ziel>` | Serverziel im Spiel starten (game/goals.yml), Befehle hinzufügen, löschen, neu starten |
| `/ah admin list [Spieler]` · `/ah admin remove <id>` · `/ah admin clear <Spieler>` | Auktionsangebote: Liste · eins entfernen · alle eines Spielers entfernen |
| `/pass addxp <Spieler> <EP>` | Saisonpass-EP geben |
| `/ibe setup` · `/ibe editor` · `/ibe language <auto\|ru\|en…>` | Einrichtungsassistent · Editor |
| `/ibe search <Wort>` · `/ibe find` (1.5.7) | Einstellungen durchsuchen |
| `/path start\|stop [Spieler]` (1.5.7) | Weg neu beginnen oder wegnehmen |
| `/sellchest give <player> [n]` · `/sellwand give <player> [uses]` | Verkaufstruhe geben · Stab geben (0 – unbegrenzt) |
| `/vote test <player>` | Teststimme |
| `/autobalance` · `run` · `reset` | Auto-Balance: Bericht · jetzt rechnen · zurück auf 100% |
| `/dupecheck` · `/dupecheck <player>` | Dupe-Warnungen · Wertsachen eines Spielers |

Statt `/ibeconomy` geht auch `/ibe` oder `/ibeco`. Jede Admin-Aktion wird in `admin-actions.log` geschrieben.

</details>

<details>
<summary><b>Alle Berechtigungen</b></summary>

| Berechtigung | Standard | Bedeutung |
|---|---|---|
| `ibeconomy.balance` | alle | `/balance` |
| `ibeconomy.balance.others` | alle | Kontostände anderer sehen |
| `ibeconomy.pay` | alle | `/pay` |
| `ibeconomy.baltop` | alle | `/baltop` |
| `ibeconomy.paytoggle` | alle | `/paytoggle` |
| `ibeconomy.banknote` | alle | `/withdraw` |
| `ibeconomy.bank` | alle | `/bank` |
| `ibeconomy.exchange` | alle | `/exchange` |
| `ibeconomy.payrequest` | alle | `/payrequest` |
| `ibeconomy.history` | alle | `/history` |
| `ibeconomy.account` | alle | `/account` |
| `ibeconomy.pay.all` | op | `/pay *` |
| `ibeconomy.eco` | op | `/eco` und Admin-Unterbefehle der Währungsbefehle |
| `ibeconomy.eco.history` | op | `/eco history` |
| `ibeconomy.eco.audit` | op | `/eco audit` (1.6.2) |
| `ibeconomy.admin` | op | `/ibeconomy` und alles oben |
| `ibeconomy.protection.alerts` | op | Schutz-Warnungen erhalten |
| `ibeconomy.protection.bypass` | niemand | Wird nie automatisch eingefroren |
| `ibeconomy.bypass.tax` | niemand | Keine Überweisungsgebühr |
| `ibeconomy.bypass.cooldown` | niemand | Keine Wartezeit zwischen Überweisungen |
| `ibeconomy.bypass.playtime` | op | Darf Geld vor `pay.min-playtime-minutes` senden |
| `ibeconomy.top.exempt` | niemand | Nie in der Bestenliste |
| `ibeconomy.banknote.personal` | alle | Persönliche Schecks |
| `ibeconomy.loan` · `termdeposit` · `daily` · `lottery` · `bounty` · `coinflip` | alle | Spielerbefehle 1.1 |
| `ibeconomy.sell` · `worth` · `shop` · `subscriptions` · `coins` · `clanbank` | alle | Spielerbefehle 1.1 |
| `ibeconomy.eco.undo` · `eco.stats` | op | `/eco undo`, `/eco stats` |
| `ibeconomy.treasury` · `treasury.manage` | op | Kasse ansehen und verwalten |
| `ibeconomy.loan.admin` · `lottery.admin` | op | `/loan info\|forgive`, `/lottery draw` |
| `ibeconomy.open` | op | `/ibeconomy open` |
| `ibeconomy.tax.exempt` | niemand | Keine Vermögenssteuer |
| `ibeconomy.deathloss.exempt` | niemand | Kein Geldverlust beim Tod |
| `ibeconomy.bounty.exempt` | niemand | Kein Kopfgeld möglich |
| `ibeconomy.bypass.paylimit` | niemand | Kein tägliches Überweisungslimit |
| `ibeconomy.daily.vip` · `daily.premium` | niemand | Multiplikatoren der täglichen Belohnung (`daily.multipliers`, beliebige Rechte möglich) |
| `ibeconomy.trade` | alle | `/trade` |
| `ibeconomy.sign.use` | alle | Shop-Schilder benutzen |
| `ibeconomy.sign.create.trade` | alle | Eigenes `[Trade]`-Schild erstellen |
| `ibeconomy.sign.create.buy` · `sign.create.sell` | op | Server-Schilder `[Buy]` und `[Sell]` erstellen |
| `ibeconomy.sign.create.sellall` | op | `[SellAll]`-Schilder erstellen (alles mit einem Klick verkaufen) |
| `ibeconomy.sign.admin` | op | Fremde Shop-Kisten und -Schilder öffnen und abbauen |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.trader.admin` | op | `/ibtrader` |
| `ibeconomy.trader.remote` | false | 1.4.8: Händler per Menü-Button öffnen, ohne zum NPC zu gehen (`…remote.<Laden>` — ein Laden) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.trader.use` | alle | Mit NPC-Händlern handeln |
| `ibeconomy.case.admin` | op | `/ibcase` |
| `ibeconomy.case.use` | alle | Kisten öffnen |
| `ibeconomy.casino` · `casino.<Spiel>` | alle | Das Casino-Menü und jedes Spiel (`coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`); das alte `ibeconomy.coinflip` gilt weiter |
| `ibeconomy.casino.admin` | op | `/slots create\|delete` |
| `ibeconomy.casino.unlimited` | niemand | Kein Tageslimit im Casino |
| `ibeconomy.jobs.vip` | niemand | Mehr Berufe gleichzeitig |
| `ibeconomy.dupewatch.bypass` | niemand | Wird von der Dupe-Überwachung nicht geprüft |
| `ibeconomy.update.notify` | op | Beim Betreten über eine neue IB-Economy-Version informiert |
| `ibeconomy.topup` | niemand | `ibtopup` von einem Spieler (nur mit `donations.console-only: false`); die Konsole braucht es nie |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | alle | Spielerbefehle von 1.2.0 und Verdienst |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free\|cleanup`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | alle | `/toprewards` (1.2.1) |
| `ibeconomy.clan` | alle | `/clan`, `/cc` — Clans und Clan-Chat |
| `ibeconomy.clan.admin` | OP | `/clanadmin` — jeden Clan verwalten, Clan-Chats lesen |
| `ibeconomy.dmarket` | alle | `/dmarket` — Spendenmarkt |
| `ibeconomy.playertops` | alle | `/topkills`, `/toponline` — Top-Kills und Top-Spielzeit |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | alle | Grundstücke, `/phome` |
| `ibeconomy.privat.admin` | op | geben, löschen, jedes Grundstück öffnen und abbauen |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | niemand | mehr Grundstücke: `privat.limit.5` — 5 pro Karte |
| Jedes Recht aus `playtime-rewards.rewards.<name>.permission` (Beispiel `ibeconomy.reward.vip`) | niemand | Diese Spielzeit-Belohnung (bei `mode: best` gewinnt die größte) |
| `ibeconomy.earn.vip` | niemand | Bonus auf Geld für Mobs und Erz (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | niemand | Wird vom Zweitkonten-Schutz nicht geprüft |
| `ibeconomy.realty.unlimited` | niemand | Kein Limit für Regionen |
| `ibeconomy.referral.late` | niemand | `/referral` nach `claim-within-minutes` |
| `ibeconomy.auction` | alle | `/ah` und `/ibmail` |
| `ibeconomy.auction.admin` | op | `/ah admin` |
| `ibeconomy.orders.admin` | op | Fremde Gesuche schließen |
| `ibeconomy.findshop.teleport` | op | Teleport zu einem Laden aus `/findshop` |
| `ibeconomy.sellchest` | alle | Verkaufstruhe und Stab kaufen und benutzen |
| `ibeconomy.sellwand.use` | Operatoren | Verkaufsstab kaufen und benutzen |
| `ibeconomy.sellchest.admin` | op | Jede Verkaufstruhe geben, öffnen und abbauen |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | false | Alle Befehle kostenlos · ein Befehl kostenlos |
| `ibeconomy.vote.admin` · `ibeconomy.autobalance` · `ibeconomy.dupewatch` | op | Teststimmen · Auto-Balance · Dupe-Suche |
| `ibeconomy.achievements` · `ibeconomy.collections` · `ibeconomy.contracts` · `ibeconomy.auction.live` · `ibeconomy.mystats` | alle | Befehle von 1.5.1 für Spieler |
| `ibeconomy.contracts.admin` · `ibeconomy.achievements.admin` · `ibeconomy.mystats.others` | op | Aufträge, Erfolge zurücksetzen, Statistik anderer |
| `ibeconomy.quests` | alle | `/quests` |
| `ibeconomy.path` | alle | `/path` |
| `ibeconomy.moveitems` | alle | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | niemand | `/moveitems`: ohne Tagesgrenze, hat niemand |
| `ibeconomy.arena` | alle | Arenen: Eingang, Ausgang, Top |
| `ibeconomy.arena.bypass` | niemand | in eine geschlossene Arena ohne Eingang gehen |
| `ibeconomy.duel` | alle | Duelle um einen Einsatz |
| `ibeconomy.pvp` | alle | `/pvpmode`: Kampf und Neulingsschutz |
| `ibeconomy.pvp.toggle` | niemand | `/pvpmode on` und `/pvpmode off`, nötig ist auch `toggle.enabled` |
| `ibeconomy.combat.bypass` | Admins | Befehle gehen auch im Kampf |
| `ibeconomy.mapevents` | alle | Fenster der Ereignisse |
| `ibeconomy.mapevents.admin` | Admins | `/mapevents start`, `stop` und `tp`, der Teleport-Knopf im Chat |
| `ibeconomy.contest` | alle | Fenster des Wettbewerbs |
| `ibeconomy.courier` | alle | Pakete nehmen |
| `ibeconomy.battleitems` | alle | Kampfgegenstände herstellen, ansehen und benutzen |
| `ibeconomy.battleitems.admin` | Admins | Kampfgegenstände geben |
| `ibeconomy.trap` | alle | die Falle herstellen, ansehen und benutzen |
| `ibeconomy.trap.admin` | Admins | die Falle geben |
| `ibeconomy.pass` | alle | `/pass` |
| `ibeconomy.pass.admin` | op | `/pass addxp` |
| `ibeconomy.events` | alle | `/events` |

`ibeconomy.protection.alerts` (op) bekommt auch Zweitkonten-Meldungen; `ibeconomy.tax.exempt` befreit auch von der Einkommensteuer.

Alle Admin-Rechte von 1.1 sind in `ibeconomy.admin` enthalten. LuckPerms-Beispiele: `/lp group default permission set ibeconomy.coinflip false` (Befehl für Spieler abschalten), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Normale Spieler können keine fremden Kontostände ändern: Jeder Befehl dafür braucht `ibeconomy.eco` oder `ibeconomy.admin`.

**Admins aus der Bestenliste ausblenden.** Gib einem Spieler oder einer Gruppe `ibeconomy.top.exempt`, dann verschwindet er aus jeder Bestenliste: `/baltop`, dem Top-Menü, den Top-Platzhaltern und dem Webpanel. Sein Geld bleibt unberührt, seine eigenen Kontostand-Befehle funktionieren wie gewohnt. Beispiel für LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Wird die Berechtigung entzogen (oder auf `false` gesetzt), erscheint der Spieler wieder, sobald er joint oder `/baltop` öffnet. Achtung: `*` enthält auch diese Berechtigung, ein Owner mit `*` ist also ausgeblendet; um sichtbar zu bleiben, setze sie ausdrücklich: `/lp group owner permission set ibeconomy.top.exempt false`.

</details>

<a id="all-placeholders"></a>

<details>
<summary><b>Alle Platzhalter</b></summary>

| Platzhalter | Wert | Beispiel |
|---|---|---|
| `%ibeco_balance%` | Hauptwährung auf der aktuellen Karte | `%ibeco_balance%` → 1500.5 |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` | `%ibeco_balance_formatted%` → 1 500.50$<br>`%ibeco_balance_short%` → 1.5k$ |
| `%ibeco_balance_<Währung>%` | Andere Währung, z. B. `%ibeco_balance_rubies%` | `%ibeco_balance_rubies%` → 25<br>`%ibeco_balance_rubies_formatted%` → 25♦ |
| `%ibeco_balance_<Währung>_<Karte>%` | Stand auf einer bestimmten Karte | `%ibeco_balance_dollars_anarchy_formatted%` → 3 120.00$ |
| `%ibeco_top_<Währung>_<n>_name%` · `_value` · `_value_formatted` | Platz `n` der Bestenliste | `%ibeco_top_dollars_1_name%` → Steve<br>`%ibeco_top_dollars_1_value%` → 98000<br>`%ibeco_top_dollars_1_value_formatted%` → 98 000.00$ |
| `%ibeco_top_<Währung>_position%` | Platz des Spielers | `%ibeco_top_dollars_position%` → 4 |
| `%ibeco_currency_<Währung>_symbol%` · `_name` · `_plural` | Namen der Währung | `%ibeco_currency_dollars_symbol%` → $<br>`%ibeco_currency_dollars_name%`<br>`%ibeco_currency_dollars_plural%` |
| `%ibeco_group%` | Aktuelle Karte | `%ibeco_group%` → Survival |
| `%ibeco_server_total_<Währung>%` | Gesamtes Geld einer Währung auf dem Server | `%ibeco_server_total_dollars_short%` → 2.4M$ |
| `%ibeco_paytoggle%` | Ob Überweisungen angenommen werden | `%ibeco_paytoggle%` → true |
| `%ibeco_treasury%` · `%ibeco_treasury_<Währung>[_<Karte>]%` | Geld in der Kasse | `%ibeco_treasury_formatted%` → 54 000.00$<br>`%ibeco_treasury_dollars%`<br>`%ibeco_treasury_dollars_anarchy%` |
| `%ibeco_toprewards_<Zeitraum>_left%` | Zeit bis zur Auszahlung der Top-Belohnungen (`week`, `month`) | `%ibeco_toprewards_week_left%` → 2d 5h<br>`%ibeco_toprewards_month_left%` |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Grundstücke: Anzahl, Limit, Raid gerade | `%ibeco_privat_count%` → 2<br>`%ibeco_privat_limit%` → 3<br>`%ibeco_privat_raid%` → false |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | Das Grundstück, in dem der Spieler steht | `%ibeco_privat_here_owner%` → Steve<br>`%ibeco_privat_here_type%`<br>`%ibeco_privat_here_hp%` → 8<br>`%ibeco_privat_here_max%` → 10<br>`%ibeco_privat_here_shield%` → 1h 20m |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Kredit: Schulden, Restzeit, `true/false` | `%ibeco_loan_debt%` → 550<br>`%ibeco_loan_due%` → 2d 5h<br>`%ibeco_loan_overdue%` → false |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Festgeld: Anzahl und Summe | `%ibeco_terms_count%` → 1<br>`%ibeco_terms_total%` → 5000 |
| `%ibeco_bounty%` | Kopfgeld auf den Spieler | `%ibeco_bounty_formatted%` → 1 000.00$ |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Tägliche Belohnung | `%ibeco_daily_streak%` → 5<br>`%ibeco_daily_ready%` → true<br>`%ibeco_daily_next%` → 3h 10m |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Lotterie | `%ibeco_lottery_pot_formatted%` → 12 000.00$<br>`%ibeco_lottery_tickets%` → 5<br>`%ibeco_lottery_next%` → 6h 15m |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Clankasse | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_balance_formatted%` → 250 000.00$ |
| `%ibeco_pay_left[_<Währung>]%` | Wie viel heute noch überwiesen werden kann | `%ibeco_pay_left%` → 40000<br>`%ibeco_pay_left_rubies%` → ∞ |
| `%ibeco_balances%` · `%ibeco_balances_<Währung>%` | Geld auf jeder Map in einer Zeile (ohne `join-message.hide-maps`) | `%ibeco_balances%` → Survival: 12 450$ · Anarchy: 3 120$<br>`%ibeco_balances_dollars%`<br>`%ibeco_balances_short%` → Survival: 12.4k$ · Anarchy: 3.1k$ |
| `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` | Spieler online: gesamt · jede Karte in einer Zeile (ohne `no-income-maps`) · auf einer Karte | `%ibeco_online%` → 17<br>`%ibeco_online_maps%` → Anarchy 5 • Survival 12<br>`%ibeco_online_anarchy%` → 5 |
| `%ibeco_bank%` · `%ibeco_bank_<Map>%` | Bankguthaben | `%ibeco_bank_formatted%` → 5 000.00$<br>`%ibeco_bank_survival_formatted%` |
| `%ibeco_season_<Karte>%` · `%ibeco_hof_<Karte>_<Platz>_name%` · `_value` | Saisons: letzte Nummer; Rangliste der letzten Saison | `%ibeco_season_anarchy%` → 3<br>`%ibeco_hof_anarchy_1_name%` → Steve<br>`%ibeco_hof_anarchy_1_value_formatted%` → 98 000.00$<br>`%ibeco_season_all%`<br>`%ibeco_hof_all_1_name%`<br>`%ibeco_hof_all_1_value%` |
| `%ibeco_mine_<Mine>_reset%` · `%ibeco_mine_<Mine>_left%` | Mine: Zeit bis zum Auffüllen, % übrig | `%ibeco_mine_iron_reset%` → 12m<br>`%ibeco_mine_iron_left%` → 64 |
| `%ibeco_earned_hour%` | In dieser Stunde mit Mobs und Erz verdient | `%ibeco_earned_hour%` → 350 |
| `%ibeco_goal_<Ziel>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Serverziel | `%ibeco_goal_fountain_percent%` → 40<br>`%ibeco_goal_fountain_collected%` → 40000<br>`%ibeco_goal_fountain_target%` → 100000<br>`%ibeco_goal_fountain_left%` → 60000<br>`%ibeco_goal_fountain_name%`<br>`%ibeco_goal_fountain_mine%` → 500 |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Eingeladen, gezählt | `%ibeco_referrals%` → 3<br>`%ibeco_referrals_paid%` → 2 |
| `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` · `%ibeco_cases_opened%` | Alle virtuellen Kistenschlüssel / Schlüssel-Items im Inventar / beides; `_<Vorlage>` am Ende — eine Kiste: `%ibeco_case_keys_legendary%`. Geöffnete Kisten | `%ibeco_case_keys%` → 4<br>`%ibeco_case_keys_items%` → 1<br>`%ibeco_case_keys_total%` → 5<br>`%ibeco_case_keys_legendary%` → 2<br>`%ibeco_case_keys_items_legendary%`<br>`%ibeco_case_keys_total_legendary%`<br>`%ibeco_cases_opened%` → 31 |
| `%ibeco_insurance%` · `%ibeco_insured%` | Versicherung: Restzeit, `true/false` | `%ibeco_insurance%` → 3d 4h<br>`%ibeco_insured%` → true |
| `%ibeco_debt%` · `%ibeco_lent%` | Schulden bei Spielern, was dir geschuldet wird | `%ibeco_debt%` → 0<br>`%ibeco_lent%` → 1000 |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Eigene Regionen, freie Angebote | `%ibeco_realty_owned%` → 1<br>`%ibeco_realty_free%` → 6 |
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Casino, alle Spiele: Runden, Siege, Niederlagen, % Siege, Einsatz, Gewinn | `%ibeco_casino_played%` → 120<br>`%ibeco_casino_won%` → 55<br>`%ibeco_casino_lost%` → 65<br>`%ibeco_casino_winrate%` → 45<br>`%ibeco_casino_wagered%` → 24000<br>`%ibeco_casino_profit%` → -1500 |
| `%ibeco_casino_<Spiel>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Dasselbe für ein Spiel | `%ibeco_casino_crash_played%`<br>`%ibeco_casino_crash_won%`<br>`%ibeco_casino_crash_lost%`<br>`%ibeco_casino_crash_winrate%`<br>`%ibeco_casino_crash_wagered%`<br>`%ibeco_casino_crash_profit%` |
| `%ibeco_casino_<Spiel>_plays_left%` · `%ibeco_casino_loss_left%` | Übrige Spiele heute · was heute noch verloren werden darf (`∞` — kein Limit) | `%ibeco_casino_crash_plays_left%` → 12<br>`%ibeco_casino_loss_left%` → ∞ |
| `%ibeco_casino_top_<Spiel\|all>_<n>_name%` · `_value` | Casino-Top nach Gewinn | `%ibeco_casino_top_crash_1_name%` → Steve<br>`%ibeco_casino_top_crash_1_value%`<br>`%ibeco_casino_top_all_1_name%`<br>`%ibeco_casino_top_all_1_value%` |
| `%ibeco_casino_top_map_<Karte\|all>_<n>_name%` · `_value` | Top einer Karte nach Gewinn (alle Spiele zusammen); `all` — alle Karten | `%ibeco_casino_top_map_anarchy_1_name%`<br>`%ibeco_casino_top_map_anarchy_1_value%`<br>`%ibeco_casino_top_map_all_1_name%` |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Offene Münzwurf-Wetten, die größte | `%ibeco_coinflip_open%` → 3<br>`%ibeco_coinflip_biggest%` → 5000 |
| `%ibeco_jackpot_pot[_<Karte>]%` · `_players` · `_left` · `_chance` · `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Jackpot: Topf, Spieler, Sekunden bis zur Ziehung, deine Chance %; letzter Gewinner und Topf | `%ibeco_jackpot_pot%` → 4500<br>`%ibeco_jackpot_pot_anarchy%`<br>`%ibeco_jackpot_players%` → 3<br>`%ibeco_jackpot_left%` → 25<br>`%ibeco_jackpot_chance%` → 33<br>`%ibeco_jackpot_last_winner%` → Steve<br>`%ibeco_jackpot_last_pot%` |
| `%ibeco_crash_multiplier[_<Karte>]%` · `_state` · `_players` · `_left` · `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: Multiplikator, Zustand, Spieler, Sekunden bis Start; letzte Ergebnisse | `%ibeco_crash_multiplier%` → 1.84<br>`%ibeco_crash_multiplier_anarchy%`<br>`%ibeco_crash_state%`<br>`%ibeco_crash_players%` → 2<br>`%ibeco_crash_left%` → 8<br>`%ibeco_crash_history%`<br>`%ibeco_crash_last%` → 2.31 |
| `%ibeco_roulette_left[_<Karte>]%` · `_players` · `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Roulette: Sekunden bis zur Drehung, Spieler; letzte Zahlen, letzte Zahl und Farbe | `%ibeco_roulette_left%` → 20<br>`%ibeco_roulette_left_anarchy%`<br>`%ibeco_roulette_players%` → 4<br>`%ibeco_roulette_history%`<br>`%ibeco_roulette_last%` → 17<br>`%ibeco_roulette_last_color%` |
| `%ibeco_auction_lots%` · `%ibeco_auction_limit%` | Deine Angebote · dein Limit | `%ibeco_auction_lots%` → 2<br>`%ibeco_auction_limit%` → 5 |
| `%ibeco_clan_tag%` · `%ibeco_clan_tag_%` · `%ibeco_clan_tag_plain%` | Clan-Tag im gewählten Stil; mit Leerzeichen danach; ohne Farben | `%ibeco_clan_tag%` → [WOLF]<br>`%ibeco_clan_tag_%` → [WOLF]<br>`%ibeco_clan_tag_plain%` → WOLF |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` · `_level%` · `_members%` · `_online%` · `_xp%` · `_place%` · `_kills%` · `_rubies%` | Name, Rolle, Level, Mitglieder, online, XP, Platz, Kills, Rubine des Clans | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_role%`<br>`%ibeco_clan_level%` → 3<br>`%ibeco_clan_members%` → 8<br>`%ibeco_clan_online%` → 2<br>`%ibeco_clan_xp%` → 3400<br>`%ibeco_clan_place%` → 1<br>`%ibeco_clan_kills%` → 57<br>`%ibeco_clan_rubies%` → 120 |
| `%ibeco_clan_wins%` · `_losses%` · `_allies%` · `_war%` · `_war_score%` · `_booster%` · `_base_level%` · `_base_hp%` · `_points%` | Kriegssiege und Niederlagen, Verbündete, aktueller Feind, Kriegsstand, Booster, Level und Stärke der Basis, Punkte | `%ibeco_clan_wins%` → 4<br>`%ibeco_clan_losses%` → 1<br>`%ibeco_clan_allies%` → 2<br>`%ibeco_clan_war%` → FOX<br>`%ibeco_clan_war_score%`<br>`%ibeco_clan_booster%`<br>`%ibeco_clan_base_level%` → 2<br>`%ibeco_clan_base_hp%`<br>`%ibeco_clan_points%` → 1 |
| `%ibeco_clantop_<level\|money\|kills\|wins>_<n>_<name\|tag\|value>[_<map>\|_all]%` | Platz 1 im Clan-Top: `level`, `money`, `kills`, `wins`; am Ende eine Karte oder `all` | `%ibeco_clantop_level_1_name%` → Wolves<br>`%ibeco_clantop_level_1_tag%`<br>`%ibeco_clantop_level_1_value%`<br>`%ibeco_clantop_money_1_name_anarchy%`<br>`%ibeco_clantop_kills_2_name_all%`<br>`%ibeco_clantop_wins_1_value%` |
| `%ibeco_dmarket_lots%` · `%ibeco_dmarket_limit%` · `%ibeco_dmarket_total%` (`_<map>`, `_all`) | Deine Angebote auf dem Spendenmarkt · dein Limit · Angebote der Karte (mit Karte am Ende — dort, `all` — überall) | `%ibeco_dmarket_lots%` → 1<br>`%ibeco_dmarket_limit%` → 5<br>`%ibeco_dmarket_total%` → 14<br>`%ibeco_dmarket_total_anarchy%`<br>`%ibeco_dmarket_total_all%` |
| `%ibeco_kills_day%` · `%ibeco_playtime_day%` | Deine Kills und Spielzeit: `day`, `week`, `wipe`, `all` (am Ende ist eine Karte möglich) | `%ibeco_kills_day%`<br>`%ibeco_kills_week%`<br>`%ibeco_kills_wipe%`<br>`%ibeco_kills_all%`<br>`%ibeco_kills_week_anarchy%`<br>`%ibeco_kills_all_server%`<br>`%ibeco_playtime_day%`<br>`%ibeco_playtime_week%`<br>`%ibeco_playtime_wipe%`<br>`%ibeco_playtime_all%`<br>`%ibeco_playtime_all_server%` |
| `%ibeco_topkills_week_1_name%` · `%ibeco_topkills_week_1_value%` · `%ibeco_toponline_week_1_name%` · `_value%` | Platz im Top: Name oder Wert (am Ende ist eine Karte möglich) | `%ibeco_topkills_week_1_name%` → Steve<br>`%ibeco_topkills_week_1_value%` → 34<br>`%ibeco_topkills_week_1_name_anarchy%`<br>`%ibeco_toponline_week_1_name%` → Alex<br>`%ibeco_toponline_week_1_value%`<br>`%ibeco_toponline_all_1_name_server%` |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Gegenstände in der Post · `true`/`false` | `%ibeco_auction_mail%` → 3<br>`%ibeco_auction_has_mail%` → true |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Angebote auf deiner Karte · auf allen Karten | `%ibeco_auction_total%` → 42<br>`%ibeco_auction_all%` → 80 |
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` · `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Aufgaben erledigt · vergeben (Tag, Woche) | `%ibeco_quests_daily_done%` → 2<br>`%ibeco_quests_daily_total%` → 3<br>`%ibeco_quests_weekly_done%` → 1<br>`%ibeco_quests_weekly_total%` → 3 |
| `%ibeco_pass_level%` · `%ibeco_pass_max%` · `%ibeco_pass_xp%` · `%ibeco_pass_season%` | Saisonpass: Stufe · letzte Stufe · EP · Saison | `%ibeco_pass_level%` → 12<br>`%ibeco_pass_max%` → 30<br>`%ibeco_pass_xp%`<br>`%ibeco_pass_season%` → 1 |
| `%ibeco_event_active%` · `%ibeco_event_on%` · `%ibeco_event_left%` · `%ibeco_event_next%` · `%ibeco_event_next_in%` | Wirtschafts-Event: laufend · `true`/`false` · Restzeit · nächstes · Zeit bis dahin | `%ibeco_event_active%`<br>`%ibeco_event_on%` → true<br>`%ibeco_event_left%` → 45m<br>`%ibeco_event_next%`<br>`%ibeco_event_next_in%` → 3h |
| `%ibeco_auction_total_<Karte>%` · `%ibeco_auction_map_<Karte>%` · `%ibeco_quests_daily_done_<Karte>%` · `%ibeco_pass_level_<Karte>%` (auch `_xp_`, `_max_`) · `%ibeco_quests_map%` · `%ibeco_pass_map%` | Dasselbe für eine Karte; der Kartenname | `%ibeco_auction_total_anarchy%`<br>`%ibeco_auction_map_anarchy%` → Anarchy<br>`%ibeco_quests_daily_done_anarchy%`<br>`%ibeco_pass_level_anarchy%`<br>`%ibeco_pass_xp_anarchy%`<br>`%ibeco_pass_max_anarchy%`<br>`%ibeco_quests_map%`<br>`%ibeco_pass_map%` |
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Deine Gesuche · Gesuche der Karte · alle Gesuche | `%ibeco_orders_mine%` → 2<br>`%ibeco_orders_total%` → 15<br>`%ibeco_orders_all%` → 30 |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Preis eines Gegenstands, Änderung in 24 Std., Kauf- und Verkaufspreis | `%ibeco_market_diamond%` → 100<br>`%ibeco_market_diamond_change%` → +4.2%<br>`%ibeco_market_diamond_buy%`<br>`%ibeco_market_diamond_sell%` |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Deine Läden · leere · alle Läden | `%ibeco_shops_mine%` → 3<br>`%ibeco_shops_empty%` → 1<br>`%ibeco_shops_total%` → 25 |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Verkaufstruhe: heute übrig, Limit, verkauft (auch `_formatted`, `_short`), Zahl der Truhen | `%ibeco_sellchest_left_formatted%`<br>`%ibeco_sellchest_limit_formatted%`<br>`%ibeco_sellchest_sold_formatted%`<br>`%ibeco_sellchest_count%` → 1 |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Stimmen · Tage in Folge · gemeinsames Ziel: jetzt, Ziel, übrig | `%ibeco_votes_total%` → 12<br>`%ibeco_votes_streak%` → 3<br>`%ibeco_votes_party%` → 20<br>`%ibeco_votes_party_goal%` → 50<br>`%ibeco_votes_party_left%` → 30 |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Preis eines Befehls · Einkommen nach Auto-Balance, % | `%ibeco_command_price_home%` → 50<br>`%ibeco_autobalance%` → 90 |
| `%ibeco_jobs%` · `%ibeco_job_<job>_level%` · `%ibeco_job_<job>%` | Deine Berufe · Stufe im Beruf · `true`, wenn du ihn hast | `%ibeco_jobs%`<br>`%ibeco_job_miner_level%` → 4<br>`%ibeco_job_miner%` → true |
| `%ibeco_booster%` · `%ibeco_booster_left%` · `%ibeco_booster_global%` · `%ibeco_booster_global_left%` · `%ibeco_booster_total%` | Dein Booster, Restzeit · der serverweite · Gesamtmultiplikator | `%ibeco_booster%` → x2<br>`%ibeco_booster_left%` → 40m<br>`%ibeco_booster_global%`<br>`%ibeco_booster_global_left%`<br>`%ibeco_booster_total%` → x2 |
| `%ibeco_kit_<kit>%` · `%ibeco_kit_<kit>_ready%` | Wartezeit für das Kit · `true`/`false` | `%ibeco_kit_starter%` → 5h 20m<br>`%ibeco_kit_starter_ready%` → false |
| `%ibeco_daily_next_milestone%` | Der nächste Tag mit Serienbonus | `%ibeco_daily_next_milestone%` → 7 |
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Erreichte Erfolge und Gesamtzahl; Karte am Ende — diese Karte | `%ibeco_achievements_done%` → 4<br>`%ibeco_achievements_total%` → 10<br>`%ibeco_achievements_done_anarchy%`<br>`%ibeco_collections_done%` → 1<br>`%ibeco_collections_total%`<br>`%ibeco_collections_done_anarchy%` |
| `%ibeco_title%` · `%ibeco_title_<map>%` | Der gewählte Titel | `%ibeco_title%`<br>`%ibeco_title_anarchy%` |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | Der erste laufende Auftrag: Item, abgegeben, Menge, Prozent, Zeit, Belohnung, dein Anteil (`mine`) | `%ibeco_contract_item%`<br>`%ibeco_contract_done%`<br>`%ibeco_contract_amount%`<br>`%ibeco_contract_percent%`<br>`%ibeco_contract_time%`<br>`%ibeco_contract_reward%`<br>`%ibeco_contract_mine%`<br>`%ibeco_contract_percent_anarchy%` |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Live-Auktion: Los, Gebot, Führender, Zeit, Karte, Zeit bis zur nächsten | `%ibeco_live_auction_item%`<br>`%ibeco_live_auction_price%`<br>`%ibeco_live_auction_player%`<br>`%ibeco_live_auction_time%`<br>`%ibeco_live_auction_map%`<br>`%ibeco_live_auction_next%`<br>`%ibeco_live_auction_active%` |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Geld für Tag, Woche oder Monat: `in`, `out`, `net` (auch `_formatted`, `_short`) | `%ibeco_mystats_day_in%`<br>`%ibeco_mystats_day_out%`<br>`%ibeco_mystats_day_net%`<br>`%ibeco_mystats_week_in%`<br>`%ibeco_mystats_week_out%`<br>`%ibeco_mystats_week_net%`<br>`%ibeco_mystats_month_in%`<br>`%ibeco_mystats_month_out%`<br>`%ibeco_mystats_month_net%`<br>`%ibeco_mystats_week_net_formatted%` |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Datum des nächsten geplanten Wipes und die Zeit bis dahin | `%ibeco_wipe_date%`<br>`%ibeco_wipe_time%` → 5d 3h |

Geld-Platzhalter akzeptieren auch `_formatted` und `_short` am Ende.

</details>

---

---

---

---

---

<a id="v152"></a>
## 52. Spendenmarkt, Top-Kills und Spielzeit, Beschriftungen (1.5.2)

<a id="donation-market"></a>
### Spendenmarkt: `/dmarket`

Spieler verkaufen einander Items gegen die Spendenwährung (Rubine). Die Auktion `/ah` bleibt für Spielgeld, Preise vermischen sich nicht.

```
/dmarket
/dmarket sell 50
/dmarket sell 50 16
/dmarket my
/ibholo create dmarket
/ibholo create button dmarket
```

Nur Festpreise, keine Gebote. Jede Karte hat ihren eigenen Markt: Items wechseln die Karte nicht. Gekauftes und Unverkauftes wartet in `/ibmail`. Rubin-Angebote der Auktion ziehen von selbst hierher um. Wieder für Rubine auf der Auktion verkaufen: `donation-market.enabled: false` und `rubies` in `auction.currencies`.

**Gleiche Items stapeln sich nicht.** Jedes Item erscheint einmal mit Anzahl der Angebote und Stückpreisen. Ein Klick öffnet ein Fenster mit allen Angeboten dieses Items von verschiedenen Spielern; Zurück führt auf dieselbe Seite. `group-items: false` in `auction` oder `donation-market` zeigt alle Angebote gemischt, und ein Klick auf ein mehrfaches Item öffnet dasselbe Fenster. Spieler können die Ansicht per Knopf im Menü für sich umschalten.

<p align="center"><a href="images/gallery/1.5.2-dmarket.png"><img src="images/gallery/1.5.2-dmarket.png" alt="Der Spendenmarkt: Menü, Hologramm und Knopf" width="800"></a><br><sub>Der Spendenmarkt: Menü, Hologramm und Knopf</sub></p>

<a id="player-tops"></a>
### Top-Kills und Top-Spielzeit

Jede Karte zählt für sich: heute, diese Woche, seit dem letzten Wipe und insgesamt. Gezählt wird ab der Installation von 1.5.2.

```
/topkills
/topkills week
/toponline day anarchy
/ibholo create kills-top
/ibholo create online-top anarchy
```

Nicht gezählt: dasselbe Opfer innerhalb von 30 Minuten, Spieler mit gleicher IP, mehr als 5 Minuten AFK, der Hub. Alles einstellbar in `player-tops`.

**Der ganze Server.** Schreibe `all` statt einer Karte, und das Hologramm fasst alle Karten zusammen: Kills und Spielzeit insgesamt werden von Wipes nie zurückgesetzt; Geld ist die aktuelle Summe aller Karten, eine zurückgesetzte Karte fällt heraus. Die Ruhmeshalle des ganzen Servers zählt, wie oft ein Spieler in allen Saisons auf allen Karten 1., 2. und 3. war. Preise bleiben pro Karte. Platzhalter: `server` statt einer Karte (`%ibeco_kills_all_server%`), `%ibeco_hof_all_1_name%`, `%ibeco_hof_all_1_value%`, `%ibeco_season_all%`.

```
/ibholo create kills-top all
/ibholo create online-top all
/ibholo create top all
/ibholo create halloffame all
/baltop all
/topkills all server
/halloffame all
```

**[→ Hologramme für den ganzen Server (all)](#holo-all)**

<a id="activity-rewards"></a>
### Preise für diese Tops

Für den Tag (Mitternacht), die Woche (Nacht auf Montag) und am Ende eines Karten-Wipes: geplant und per `/ibe reset`. Die ersten drei Plätze gewinnen; die Hologramm-Tafel zeigt den ersten Preis und folgt der Config.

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

**Von einer älteren Version aktualisiert?** Diese Preise sind zuerst aus, damit das Plugin nicht ohne dich Rubine verschenkt. Prüfe die Beträge, setze `top-rewards.activity.enabled: true` und gib `/ibe reload` ein (oder `/ibe editor` → Funktionen).

<p align="center"><a href="images/gallery/1.5.2-tops.png"><img src="images/gallery/1.5.2-tops.png" alt="Preistafel, Top-Spielzeit, Ruhmeshalle, Clan-Tops" width="800"></a><br><sub>Preistafel, Top-Spielzeit, Ruhmeshalle, Clan-Tops</sub></p>

<a id="labels"></a>
### Schrift über NPCs, Kisten und Statuen

Jede Beschriftung lässt sich ändern oder ausblenden, auch über einem längst gesetzten NPC. Alles funktioniert ohne sie weiter. Namen: `/ibtrader list`, `/ibcase list`, `/ibstatue list`.

```
/ibtrader holo miner off                      # nichts über dem NPC
/ibtrader holo miner title                    # nur der Name, mit Schimmern und Hintergrund (1.5.6)
/ibtrader holo miner name                     # normales Namensschild (eine Farbe)
/ibtrader holo miner height 0.5               # höher (mit Minus tiefer)
/ibtrader holo miner scale 1.3                # größer
/ibtrader holo miner background #A0103010     # eigener Hintergrund; none — keiner
/ibtrader holo miner text &6&lORE\n&7SELL ME  # eigener Text, \n — neue Zeile
/ibtrader holo miner default                  # wieder normal
/ibcase holo spawn off
/ibstatue holo anarchy height 0.3
```

Alle auf einmal: `all` statt des Namens. Kisten und Statuen haben dieselben Einstellungen (außer `name`): `on`, `off`, `height`, `x`, `z`, `scale`, `background`, `width`, `text`, `default`. Im Kisten-Editor gibt es einen Knopf mit Schild. Für Händler geht auch alles aus `/ibholo set`: `icon`, `padding`, `facing`, `line-spacing`...

<a id="progress-bar"></a>
### Fortschrittsbalken

`▰▰▰▰▰▰▱▱▱▱ 60%` — Überall gleich: Quests, Erfolge, Verträge, Sammlungen, Pass, Ziele und Hologramme. Zeichen, Farben und Länge stehen in `progress-bar`.

<a id="clan-system"></a>
## 53. Clans (1.5.2 → 1.5.3)

Spieler schließen sich zu Clans zusammen. Ein Clan gilt für den ganzen Server: Mitglieder, Rollen, Level und Rubine sind gemeinsam. Bank, Lager und Homes hat jede Karte für sich, Geld und Items wechseln also nie die Karte.

Clans werden als Ganzes ein- oder ausgeschaltet: `clan-system.enabled` in `config.yml` oder `/ibe editor` → Funktionen → Clans. Alles andere (Preise, Rollen, Level, Tags, Wipe) steht in `clans/clans.yml`; danach `/ibe reload`.

> [!NOTE]
> **Ein anderes Clan-Plugin auf dem Server?** Mit SimpleClans, UltimateClans, Towny, Factions, Lands u. a. bleiben die eigenen Clans von selbst aus, und `/clanbank` arbeitet wie bisher mit jenem Plugin. Trotzdem eigene Clans: `clan-system.provider: own`.

### So geht es los

```
/clan create Wolves WOLF                # Clan gründen: Name, dann kurzes Tag
/clan list                              # einen Clan finden und beitreten
/clan invite Steve                      # einen Spieler einladen
/clan accept                            # wer beitreten will
/clan                                   # das Menü: hier ist alles
/cc Hello!                              # eine Nachricht an den Clan; nur `/cc` — alle Nachrichten gehen dorthin
/clan home · /clan sethome              # zum Clan-Home teleportieren / es setzen
/clan transfer · leave · disband        # Clan übergeben / verlassen / auflösen
```

<p align="center"><a href="images/gallery/1.5.2-clans.png"><img src="images/gallery/1.5.2-clans.png" alt="Clan-Menü, Lager und Bank" width="800"></a><br><sub>Clan-Menü, Lager und Bank</sub></p>

<a id="clan-first-steps"></a>
### Der erste Clan, Schritt für Schritt

1. Geh auf eine Spielkarte (nicht in den Hub) und schreibe `/clan create Wolves WOLF`. Zuerst der Name, dann das kurze Tag. Das kostet 10 000 $ dieser Karte.
2. Lade einen Freund ein: `/clan invite Steve`. Er schreibt `/clan join Wolves`. Andere finden euch in `/clan list` und senden eine Anfrage, zu sehen in `/clan` → Anfragen.
3. Zahle Geld in die Bank ein: `/clan bank deposit 1000`. Es bleibt auf dieser Karte.
4. Stelle dich dorthin, wo das Clan-Home sein soll, und schreibe `/clan sethome`. Jetzt können alle `/clan home` nutzen.
5. Öffne das Lager mit `/clan chest` und lege Items hinein wie in eine normale Truhe.
6. Zahle Rubine ein mit `/clan bank rubies 100` und wähle dann eine Farbe in `/clan tag`. Fertig, das Tag ist bereit für TAB und Chat.

<a id="clan-menu"></a>
### Alle Knöpfe im Menü `/clan`

| | |
|---|---|
| **Clan (Symbol oben)** | Anführer, deine Rolle, Level, XP und Platz in der Rangliste |
| **Mitglieder** | Wer im Clan und online ist. Der Anführer klickt auf einen Spieler: Rolle ändern, zum Anführer machen, rauswerfen |
| **Clan-Bank** | Einzahlen, abheben, Wochenbeitrag, Prozent vom Verdienst, Protokoll |
| **Clan-Lager** | Die gemeinsame Truhe dieser Karte |
| **Clan-Home** | Linksklick: Teleport. Rechtsklick: hier setzen. Mit Shift: das zweite Home |
| **Clan-Level** | Was jedes Level bringt und wofür es XP gibt |
| **Tag und Verzierungen** | Tag-Stil, Clan-Symbol, neuer Name, zweites Home, alles für Rubine |
| **Clan-Tops** | Nach Level, Geld und Kills |
| **Clan-Chat** | Schaltet deinen Chat auf den Clan und zurück, wie `/cc` |
| **Anfragen** | Linksklick: wer beitreten will. Rechtsklick: Spieler einladen |
| **Clan-Einstellungen** | Beitritt, Beschreibung, Schaden unter Mitgliedern, Rollen und Rechte, Protokoll |
| **Basis** | eigenes geschütztes Land des Clans auf einer Karte. [→](#clan-base) |
| **Aufgaben** | 3 Aufgaben pro Woche für den ganzen Clan. [→](#clan-tasks) |
| **Booster** | eine Stunde mehr Geld für alle Mitglieder. [→](#clan-boost) |
| **Allianzen** | bis zu 3 befreundete Clans und ein gemeinsamer Chat. [→](#clan-allies) |
| **Kriege** | ein Krieg mit Geldeinsatz. [→](#clan-war) |

### Rollen

| | Vize | Offizier | Mitglied | Neuling |
|---|:---:|:---:|:---:|:---:|
| Items im Lager bewegen | ✔ | ✔ | ✔ | — |
| Einladen und annehmen | ✔ | ✔ | — | — |
| Niedrigere Rollen entfernen | ✔ | ✔ | — | — |
| Geld aus der Bank nehmen | ✔ | ✔ | — | — |
| Clan-Home setzen | ✔ | — | — | — |
| Clan-Einstellungen | ✔ | — | — | — |
| Niedrigere Rollen ändern | ✔ | — | — | — |
| `withdraw-per-day` | 50 000 $ | 5 000 $ | 0 $ | 0 $ |

Ein Anführer kann Rollen umbenennen und Rechte sowie Tageslimits für seinen Clan ändern: `/clan settings` → Rollen. Ein Neuling wird nach 3 Tagen Mitglied.

```
/clan role Steve officer
/clan kick Steve
```

### Level

| Level | Benötigte XP | Mitglieder | Lager | Bankgrenze pro Karte |
|---|---|---|---|---|
| 1 | 0 | 5 | 9 | 250 000 $ |
| 2 | 1 000 | 7 | 18 | 500 000 $ |
| 3 | 3 000 | 10 | 27 | 1 000 000 $ |
| 4 | 7 000 | 12 | 36 | 2 000 000 $ |
| 5 | 15 000 | 15 | 45 | 4 000 000 $ |
| 6 | 30 000 | 20 | 54 | 10 000 000 $ |

XP gibt es für Quests, Kills, Verkäufe, Erze, Mobs und Spielzeit, höchstens 100 pro Tag und Spieler. Mehrere Spieler mit einer IP zählen als einer. Ein Wipe setzt das Level nie zurück.

<a id="clan-bank"></a>
### Bank

Geld wird auf der Karte ein- und ausgezahlt, auf der man steht. Jede Rolle hat ein Tageslimit, jede Bewegung steht im Journal. Abhebungen zählen zum `/pay`-Limit.

```
/clan bank
/clan bank deposit 1000
/clan bank withdraw 1000
/clan bank pay Steve 500
/clan bank fee 200
/clan bank percent 5
/clan bank log
```

Der Anführer kann je Karte einen Wochenbeitrag und einen Anteil am Verdienst (0–10%) festlegen. Den Anteil sieht man vor dem Beitritt.

### Rubine des Clans

Jedes Mitglied kann Rubine einzahlen, aber **niemand kann sie abheben**, auch der Anführer nicht. Damit kauft man Tag-Stile, das Clan-Symbol, einen neuen Namen und ein zweites Home. Bei Auflösung geht der Rest an die Einzahler zurück.

```
/clan bank rubies 100
/clan tag
/clan rename Wolves WOLF
```

### Lager

Eine gemeinsame Truhe je Karte. Solange einer Items bewegt, können andere nur zusehen, so wird nichts verdoppelt. Das Journal zeigt, wer was hineingelegt und genommen hat. Banknoten und Kistenschlüssel sind nicht erlaubt.

```
/clan chest
```

<a id="clan-privat"></a>
### Den eigenen Privat für den Clan öffnen

Stelle dich in deinen Privat, öffne sein Menü und klicke auf den Clan-Knopf. Es öffnet sich eine Tabelle: oben die Clanrollen mit den Spielernamen, links die Aktionen — Türen, Truhen, Bauen. Grün heißt erlaubt, rot verboten; ein Klick schaltet um. Ein Klick auf eine Rolle ändert ihre ganze Spalte, ein Klick auf eine Aktion die ganze Zeile. Sind Truhen verboten, kann die Rolle sie auch nicht abbauen. Wer den Clan verlässt, verliert den Zugang sofort. Der Privat bleibt deiner. Es funktioniert dort, wo dein Privatblock steht, nicht am Clan-Home.

<p align="center"><a href="images/gallery/1.5.2-clan-privat.png"><img src="images/gallery/1.5.2-clan-privat.png" alt="Grün: erlaubt, rot: verboten, für jede Rolle einzeln" width="480"></a><br><sub>Grün: erlaubt, rot: verboten, für jede Rolle einzeln</sub></p>

```
/privat clan
/privat clan doors
/privat clan chests officer
/privat clan build
/privat clan off
```

`doors` / `chests` / `build` / `off` — nur Türen / auch Truhen / alles / schließen

<a id="clan-tags"></a>
### Clan-Tags

<p align="center"><a href="images/gallery/1.5.2-clan-tags.png"><img src="images/gallery/1.5.2-clan-tags.png" alt="Tag-Stile, Clan-Symbol und die Rangliste im Chat" width="800"></a><br><sub>Tag-Stile, Clan-Symbol und die Rangliste im Chat</sub></p>

Der Anführer wählt den Stil in `/clan tag`. Ein gekaufter Stil bleibt für immer beim Clan.

| id | | `format` | `price` |
|---|---|---|---|
| `plain` | Schlicht | `&8[&f%tag%&8]` | 0 |
| `green` | Grün | `&8[&a%tag%&8]` | 0 |
| `blue` | Blau | `&8[&b%tag%&8]` | 0 |
| `red` | Rot | `&8[&#FF0000%tag%&8]` | 0 |
| `yellow` | Gelb | `&8[&e%tag%&8]` | 0 |
| `orange` | Orange | `&8[&#FF8800%tag%&8]` | 50 |
| `pink` | Rosa | `&8[&#FF6EC7%tag%&8]` | 50 |
| `purple` | Lila | `&8[&#A020F0%tag%&8]` | 50 |
| `lime` | Limette | `&8[&#7CFF00%tag%&8]` | 50 |
| `navy` | Dunkelblau | `&8[&#3B5BFF%tag%&8]` | 50 |
| `gold` | Gold | `&8[{gradient:#FFE29A,#FFB300}%tag%&8]` | 100 |
| `fire` | Feuer | `&8[{gradient:#FFD166,#FF3D00}%tag%&8]` | 100 |
| `ocean` | Ozean | `&8[{gradient:#67E8F9,#2563EB}%tag%&8]` | 100 |
| `emerald` | Smaragd | `&8[{gradient:#BBF7D0,#16A34A}%tag%&8]` | 100 |
| `amethyst` | Amethyst | `&8[{gradient:#F0ABFC,#7C3AED}%tag%&8]` | 100 |
| `ruby` | Rubin | `&8[{gradient:#FF8A8A,#C00000}%tag%&8]` | 100 |
| `sunset` | Sonnenuntergang | `&8[{gradient:#FFB347,#FF3E8A}%tag%&8]` | 100 |
| `candy` | Bonbon | `&8[{gradient:#FF9AD5,#9AD5FF}%tag%&8]` | 100 |
| `ice` | Eis | `&8[{gradient:#FFFFFF,#38BDF8}%tag%&8]` | 100 |
| `toxic` | Toxisch | `&8[{gradient:#EAFF00,#2ECC40}%tag%&8]` | 100 |
| `silver` | Silber | `&8[{gradient:#FFFFFF,#8A8A8A}%tag%&8]` | 100 |
| `rainbow` | Regenbogen (laufend) | `&8[{wave:#FF5A5A,#FFD93D,#4ADE80,#38BDF8,#C084FC}%tag%&8]` | 200 |
| `shine` | Glanz (laufend) | `&8[{wave:#FFC93C,#FFF7D1}%tag%&8]` | 200 |
| `redrun` | Rot (laufend) | `&8[{wave:#FF0000,#FF9A9A}%tag%&8]` | 200 |
| `lava` | Lava (laufend) | `&8[{wave:#FF0000,#FF8800,#FFD93D}%tag%&8]` | 200 |
| `wave` | Meereswelle (laufend) | `&8[{wave:#67E8F9,#2563EB}%tag%&8]` | 200 |
| `poison` | Gift (laufend) | `&8[{wave:#EAFF00,#2ECC40}%tag%&8]` | 200 |
| `neon` | Neon (laufend) | `&8[{wave:#FF00C8,#00E5FF}%tag%&8]` | 200 |
| `galaxy` | Galaxie (laufend) | `&8[{wave:#7C3AED,#F0ABFC,#38BDF8}%tag%&8]` | 200 |

**Eigener Stil.** Öffne `clans/clans.yml`, Abschnitt `tag-styles`, kopiere eine Zeile, ändere id, `name`, `format` und `price`, dann `/ibe reload`. `%tag%` ist das Tag selbst.

`&a` und `&#FF8800` — eine Farbe, `{gradient:#FFE29A,#FFB300}` — Farbverlauf, `{wave:#FF5A5A,#38BDF8}` — laufende Farbe (in TAB und Hologrammen). Im Chat bewegt sich eine gesendete Zeile nicht, aber jede neue Nachricht zeigt andere Farben.

```yaml
tag-styles:
  mint: {name: "&aMint", format: "&8[{gradient:#D9FFF0,#34D399}%tag%&8]", price: 50}
```

<a id="clan-placeholders"></a>
**Platzhalter für TAB, Chat und Hologramme**

| | |
|---|---|
| `%ibeco_clan_tag%` | das Tag im gewählten Stil, ohne Clan leer |
| `%ibeco_clan_tag_%` | das Tag mit Leerzeichen danach — direkt vor den Nick setzen |
| `%ibeco_clan_tag_plain%` | das Tag ohne Farben |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` | Clan-Name und Rolle des Spielers |
| `%ibeco_clan_level%` · `%ibeco_clan_xp%` · `%ibeco_clan_place%` | Level, XP, Platz unter den Clans |
| `%ibeco_clan_members%` · `%ibeco_clan_online%` · `%ibeco_clan_kills%` | Mitglieder, online, getötete Spieler |
| `%ibeco_clan_balance_formatted%` · `%ibeco_clan_rubies%` | Bank der Karte, auf der man steht; Clan-Rubine |
| `%ibeco_clantop_money_1_name%` · `_tag%` · `_value%` · `%ibeco_clantop_kills_1_name_anarchy%` | Platz 1 im Clan-Top: `level`, `money`, `kills`; am Ende eine Karte oder `all` |

<a id="clan-tab-chat"></a>
### Tag in TAB und Chat, Schritt für Schritt

1. Installiere PlaceholderAPI. Dafür ist kein Download nötig: IB Economy fügt seine Platzhalter selbst hinzu.
2. **TAB:** Öffne `plugins/TAB/groups.yml`, trage die Zeilen unten ein und führe `/tab reload` aus. Haben deine Ränge LuckPerms-Präfixe, behalte beide: zuerst der Rang, dann der Clan.

   ```yaml
   _DEFAULT_:
     tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
     tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
   ```

3. **CMI:** Öffne `plugins/CMI/Settings/Chat.yml`. Setze `%ibeco_clan_tag_%` direkt vor `{displayName}` in `GeneralFormat` und in jede Zeile von `GroupFormat`, dann `/cmi reload`. Füge nur das Tag hinzu, der Rest deiner Zeile bleibt:

   ```yaml
   GeneralFormat: '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   GroupFormat:
     '1': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
     '2': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   ```

   Steht das Tag nur in `GeneralFormat`, fehlt es bei Spielern aus den Gruppen in `GroupFormat`. Das ist der häufigste Fehler.
4. **Kein Chat-Plugin:** Setze `tag.in-chat: true` in `clans/clans.yml` und führe `/ibe reload` aus. Mit CMI oder einem anderen Chat-Plugin bleibt `false`, sonst kann das Tag doppelt erscheinen.
5. **Prüfen:** `/papi parse me %ibeco_clan_tag_%` muss dein Tag zeigen. Ohne Clan ist es leer, ohne überflüssiges Leerzeichen.

### Clan-Tops

Nach Level, Bank und Kills. `all` statt einer Karte — der ganze Server.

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

### Was ein Wipe macht

Der Wipe einer Karte (`/ibe reset` oder nach Plan) leert Bank, Lager und Homes des Clans auf dieser Karte. Eine Kopie des Lagers bleibt in `backups/clans`. Clan, Level, Rubine und Käufe bleiben, andere Karten sind nicht betroffen. Alles einstellbar unter `wipe`.

<a id="clan-153"></a>
### Basis, Aufgaben, Kriege und Allianzen (1.5.3)

Alles öffnet sich über `/clan`, zweite Reihe. Jeder Teil hat einen eigenen Schalter: `/ibe editor` → Funktionen → „Clans: …“ oder `clan-system.<Teil>.enabled` in `clans/clan-system.yml`. Preise und Zeiten stehen in `clans/clans.yml`.

<p align="center"><a href="images/gallery/1.5.3-clan-menu.png"><img src="images/gallery/1.5.3-clan-menu.png" alt="Clan-Menü, Rollen, Wochenaufgaben und Booster" width="800"></a><br><sub>Clan-Menü, Rollen, Wochenaufgaben und Booster</sub></p>

| | | |
|---|---|---|
| **Basis** | `/clan base` | eigenes geschütztes Land des Clans auf einer Karte |
| **Aufgaben** | `/clan tasks` | 3 Aufgaben pro Woche für den ganzen Clan |
| **Booster** | `/clan boost` | eine Stunde mehr Geld für alle Mitglieder |
| **Gehälter und Prämien** | `/clan salary` · `/clan bonus 500` | Auszahlungen aus der Clan-Bank |
| **Allianzen** | `/clan ally FOX` · `/ac Hi!` | bis zu 3 befreundete Clans und ein gemeinsamer Chat |
| **Kriege** | `/clan war FOX 20000` | ein Krieg mit Geldeinsatz |
| **Eroberungspunkte** | `/clanadmin point create` | einen Ort halten und für den Clan verdienen |
| **Ruhmeshalle der Clans** | `/clan fame` | die besten Clans vergangener Saisons |

<a id="clan-windows"></a>
### Eingabefenster ab Minecraft 1.21.6

Ab 1.21.6 (Server und Client) werden Beträge und Namen in ein Minecraft-Fenster statt in den Chat eingegeben. Der aktuelle Wert steht schon im Feld, **Zurück** führt ins Clan-Menü.

| | |
|---|---|
| **Ein Fenster öffnet sich für** | Clan gründen und umbenennen (Name und Tag zusammen), Beschreibung, Name und Tageslimit einer Rolle, einzahlen, abheben, Beitrag, Prozent, Rubine, Gehalt, Bonus, Kriegseinsatz |
| **Immer eine Truhe, egal was eingestellt ist** | Clan-Menü, Lager, Tags, Rechte der Rollen, Basis, Aufgaben, Booster, Toplisten, Auswahl von Spieler oder Clan |

Auf älteren Versionen, auf Bedrock und mit altem Client bleibt alles wie bisher: Truhe und Chat. Für Eingaben überall im Chat in `interface/menu.yml` setzen, danach `/ibe reload`:

```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  clan-dialogs: false
```

<a id="clan-base"></a>
### Die Basis: das Herz des Clans

Das Herz ist ein Leitstein-Block, um ihn liegt geschütztes Land vom Grundgestein bis zum Himmel. Auf jeder Karte darf ein Clan eine Basis haben. WorldGuard 7 ist nötig.

<p align="center"><a href="images/gallery/1.5.3-clan-base.png"><img src="images/gallery/1.5.3-clan-base.png" alt="Das Herz mit Schrift, Kauf der Basis und der Schild" width="800"></a><br><sub>Das Herz mit Schrift, Kauf der Basis und der Schild</sub></p>

1. Sammelt 250 000 $ in der Bank dieser Karte: `/clan bank deposit 250000`. Geld anderer Karten zählt nicht.
2. Stell dich auf ebenen Boden, wo das Herz stehen soll. Im Umkreis von 15 Blöcken darf keine fremde Region sein.
3. Gib `/clan base` ein, klicke auf „Herz hier setzen“ und bestätige. Das können nur der Anführer und Stellvertreter.
4. Fertig: Fremde bauen hier nicht und öffnen keine Truhen. Hatte der Clan kein Zuhause, wird es auch hier gesetzt.

| Level | Land | Preis | Unterhalt pro Tag | Stärke |
|---|---|---|---|---|
| 1 | 31×31 | 250 000 $ | 5 000 $ | 10 |
| 2 | 41×41 | 500 000 $ | 8 000 $ | 15 |
| 3 | 51×51 | 1 000 000 $ | 12 000 $ | 20 |
| 4 | 61×61 | 2 000 000 $ | 20 000 $ | 25 |

- **Unterhalt** wird einmal am Tag aus der Bank genommen. Ist sie leer, hält der Schutz noch 7 Tage und der Clan wird gewarnt. Danach ist das Land offen, bis wieder Geld da ist.
- **Raids** gibt es nur auf Karten aus `raid-maps` (standardmäßig Anarchie). TNT, Creeper, Kristalle und Wither näher als 4 Blöcke nehmen dem Herz 1 Punkt. Ist niemand vom Clan online, nur einen halben. Auf anderen Karten ist die Basis unzerstörbar. Schild und Reparatur sind dort ausgeblendet. Karten wie `anarchy1`, `anarchy2` werden am Wort erkannt. [→](#several-anarchies)
- **Reparatur** kostet 10 000 $ und stellt die volle Stärke her. Während eines Raids geht das nicht.
- **Schild**: 5 000 $ pro Stunde. Explosionen bewirken dann nichts und eine Wand hält Fremde draußen; in ihrer Nähe sind Partikel zu sehen. Standardmäßig hat ein Clan 12 Stunden Schild am Tag, auch in Teilen. [Zwei Modi und Beispiele](#clan-shield)
- **Herz zerstört**: Das Land ist nicht mehr geschützt, eine neue Basis auf dieser Karte geht erst nach 24 Stunden. Gebäude bleiben.
- **Wer darf was**: Der Knopf öffnet eine Tabelle „Rollen × Türen, Truhen, Bauen“. Grün ist erlaubt, Rot verboten. Daneben: PvP, Zutritt nur für den Clan und Rechte der Verbündeten. „Nur für den Clan“ gilt auf friedlichen Karten; auf Raid-Karten darf jeder hinein. PvP ist dort immer an, damit der Clan sich wehren kann.
- **Laufende Schrift** über der Basis: 150 Clan-Rubine, einmalig in `/clan tag`.

<a id="clan-shield"></a>
**Die Schrift über der Basis** (1.5.6). Öffne das Menü mit einem Klick auf das Herz oder `/clan base`; die unterste Reihe stellt die Schrift ein. Nur wer die Basis verwalten darf, sieht sie.

1. Klicke auf das Schild: es blättert durch die Zeilen, „Zeile 2 von 4“. Rechtsklick — zurück.
2. Der Farbstoff daneben zeigt oder verbirgt diese Zeile.
3. Der magentafarbene Farbstoff ändert ihren Stil: normal, weiß oder 13 Varianten mit Schimmern.
4. Der Smaragd fügt eine eigene Zeile hinzu: Text in den Chat schreiben. Das Buch ändert ihn, Shift+Rechtsklick löscht die Zeile.
5. Der Kompass dreht die Schrift: zum Spieler, nach Norden, Süden, Osten oder Westen. Die Karte rechts zeigt den Text auf beiden Seiten: auch von hinten richtig lesbar.

Die erste Zeile, Tag und Name, ist immer sichtbar. Nur ihre laufenden Farben lassen sich ausschalten, wenn der Clan sie gekauft hat. Die Grenzen setzt der Admin in `clans/clans.yml` → `base.label`: `own-lines` (Zahl eigener Zeilen), `line-length` (Länge), `can-hide` (was verborgen werden darf), `styles` (Stile), `can-turn`.

### Schild: in Teilen oder streng

Der Schild wird in `/clan base` aus der Bank bezahlt: Linksklick 1 Stunde, Rechtsklick 6, Shift+Klick alles, was übrig ist. Während eines Raids geht das nicht. Den Modus wählt der Admin in `clans/clans.yml`:

| | `mode: parts` — In Teilen | `mode: strict` — Streng |
|---|---|---|
| Wie viel | 12 Stunden am Tag in beliebigen Teilen: jetzt 1 Stunde, später 6 | ein Kauf, bis zu 12 Stunden |
| Laufenden Schild verlängern | ja, solange Stunden übrig sind | nein |
| Wann wieder kaufbar | 24 Stunden nach dem ersten Kauf sind wieder 12 Stunden da | nach 24 Stunden Pause ab Ende des Schilds |
| Längster Schild ohne Pause | 12 Stunden, dann mindestens 3 Stunden Pause | 12 Stunden, dann mindestens 3 Stunden Pause |

Die 3 Stunden Pause verhindern einen 24-Stunden-Schild am Tageswechsel: 12 Stunden vor Mitternacht und 12 direkt danach.

**Fertige Einstellungen.** Standard, 12 Stunden am Tag in Teilen:

```yaml
base:
  shield:
    mode: parts
    price-per-hour: 5000
    max-hours: 12
    refill-hours: 24
    min-pause-hours: 3
```

12 Stunden Schild, 8 Stunden Pause, wieder 12 Stunden:

```yaml
base:
  shield:
    mode: strict
    price-per-hour: 5000
    max-hours: 12
    cooldown-hours: 8
    min-pause-hours: 3
```

Danach `/ibe reload`. `refill-hours` gilt nur in `parts`, `cooldown-hours` nur in `strict`, `min-pause-hours` in beiden.

<a id="clan-tasks"></a>
### Aufgaben

Jeden Montag gibt es auf jeder Karte 3 neue Aufgaben: verkaufen, abbauen, Mobs töten, Quests erledigen, zusammen spielen und mehr. Der Fortschritt ist gemeinsam: Alles, was Mitglieder auf dieser Karte tun, zählt. Die Belohnung geht in die Bank dieser Karte, der Clan bekommt XP. Liste und Belohnungen: `tasks.list`.

<a id="clan-own-tasks"></a>
**Eigene Aufgaben.** Öffne `clans/clans.yml`, Abschnitt `tasks`. Acht Aufgaben sind fertig: ändere oder lösche sie oder füge eine eigene Zeile hinzu, dann `/ibe reload`. Jeden Montag wählt das Plugin für jede Karte `per-week` Aufgaben aus der Liste.

```yaml
tasks:
  per-week: 3
  list:
    - {type: mine, amount: 1000, money: 20000, xp: 150}
    - {type: player-kill, amount: 15, money: 15000, xp: 150, maps: [anarchy]}
```

`amount` ist die Menge für den ganzen Clan, `money` geht in die Bank dieser Karte, `xp` an den Clan. `maps` ist optional: ohne sie kann die Aufgabe auf jeder Karte kommen.

| `type` | Was der Clan tun muss (`amount: 100`) |
|---|---|
| `sell-money` | Für 100 verkaufen |
| `sell-items` | Items verkaufen: 100 |
| `mine` | Erz abbauen: 100 |
| `kill` | Mobs töten: 100 |
| `player-kill` | Spieler töten: 100 |
| `quest` | Quests abschließen: 100 |
| `online` | Spielminuten zusammen: 100 |
| `case-open` | Kisten öffnen: 100 |
| `auction-sell` | In der Auktion verkaufen: 100 |
| `auction-buy` | In der Auktion kaufen: 100 |
| `casino-play` | Im Casino spielen: 100 |
| `daily` | Tagesbelohnungen abholen: 100 |

<a id="clan-boost"></a>
### Booster

Alle Mitglieder verdienen auf dieser Karte mehr: Mobs, Erze, `/sell` und Jobs. Es addiert sich mit dem normalen `/booster`. Mit Bankgeld kaufen Anführer und Stellvertreter, mit Rubinen nur der Anführer.

| | | |
|---|---|---|
| ×1.25 | 60 min | 20 000 $ |
| ×1.5 | 60 min | 50 000 $ |
| ×1.5 | 60 min | 60 Rubine |

<a id="clan-salary"></a>
### Gehälter und Prämien

Der Anführer legt für jede Rolle ein Gehalt fest: `/clan bank` → Gehälter. Es wird alle 7 Tage aus der Bank dieser Karte gezahlt. Wer 7 Tage nicht gespielt hat, bekommt nichts. Reicht das Geld nicht, versucht es das Plugin am nächsten Tag erneut.

```
/clan salary                            # das Gehaltsmenü
/clan salary officer 5000               # Offiziere bekommen je 5 000 $, 0 entfernt es
/clan bonus 500                         # 500 $ für jedes Mitglied, sofort
```

<a id="clan-allies"></a>
### Allianzen

Verbündete verletzen sich nicht und reden in `/ac`. Der Anführer kann sie auf die Basis lassen: Türen, Truhen oder alles. Höchstens 3 Verbündete, beide Clans müssen zustimmen.

```
/clan ally FOX                          # Allianz anbieten; der andere Clan gibt dasselbe mit eurem Tag ein
/clan unally FOX                        # Allianz beenden
/ac Hi!                                 # Nachricht an den Clan und alle Verbündeten
```

<a id="clan-war"></a>
### Kriege

<p align="center"><a href="images/gallery/1.5.3-clan-wars.png"><img src="images/gallery/1.5.3-clan-wars.png" alt="Kriege, Allianzen, Clan-Top und Ruhmeshalle" width="800"></a><br><sub>Kriege, Allianzen, Clan-Top und Ruhmeshalle</sub></p>

1. Geh auf Anarchie und fordere einen Clan heraus: `/clan war FOX 20000`. 20 000 $ ist der Einsatz und muss in der Bank dieser Karte liegen.
2. Der andere Clan hat 24 Stunden, um in `/clan war` anzunehmen oder abzulehnen. Danach sind beide Einsätze eingefroren, niemand kommt heran.
3. 24 Stunden Vorbereitung, dann 3 Tage Kampf. Ein getöteter Feind ist 1 Punkt, dasselbe Opfer zählt aber nur einmal in 10 Minuten. Es zählen nur Spieler, die bei der Annahme im Clan waren.
4. Wer zuerst 50 Punkte hat oder am Ende vorn liegt, bekommt beide Einsätze minus 5% Steuer. Bei Gleichstand kommt das Geld zurück.

```
/clan war                               # laufende Kriege und Herausforderungen
/clan war FOX 20000                     # Clan FOX herausfordern, Einsatz 20 000 $
/clan war surrender                     # aufgeben, der Feind bekommt beide Einsätze
```

Clans unter 3 Tagen können nicht herausgefordert werden. Der nächste Krieg mit demselben Clan geht nach 3 Tagen. Bei einem Wipe kommen die Einsätze zurück.

<a id="clan-points"></a>
### Eroberungspunkte

Einen Punkt auf Anarchie setzt der Admin. Ein Clan steht 5 Minuten im Kreis und erobert ihn. Solange er euch gehört und jemand vom Clan online ist, bekommt die Bank 1 000 $ pro Stunde. Sind zwei Clans im Kreis, stoppt die Eroberung.

```
/clanadmin point create Center 6        # in die Mitte stellen; 6 ist der Radius in Blöcken
/clanadmin point list
/clanadmin point delete Center
```

Recht: `ibeconomy.clan.admin`. Ein Clan hält 1 Punkt (`points.per-clan`).

<a id="clan-fame"></a>
### Ruhmeshalle der Clans

Endet die Saison einer Karte (Wipe), kommen die drei reichsten Clans für immer hierher und erhalten Geld in ihre neue Bank: 50 000, 25 000 und 10 000 $.

```
/clan fame
/ibholo create clans-fame anarchy
/ibholo create clans-wins all
/ibholo create clan-wars anarchy
```

<p align="center"><a href="images/gallery/1.5.3-clan-holograms.png"><img src="images/gallery/1.5.3-clan-holograms.png" alt="Hologramme clan-wars, clans-wins, clans-fame" width="800"></a><br><sub>Hologramme <code>clan-wars</code>, <code>clans-wins</code>, <code>clans-fame</code></sub></p>

### Schilder und Statuen der Anführer

**Schild:** Schreib `[Clan]` in die erste Zeile. Es zeigt Tag, Name, Level und Anführer deines Clans.

**Statuen:** `/ibstatue podium clans clans` stellt drei auf: die Anführer der drei besten Clans. Statt des letzten `clans` geht `clans:money`, `clans:kills`, `clans:wins`.

<a id="clan-config"></a>
### Was du in `clans/clans.yml` ändern kannst

| | | |
|---|---|---|
| `create.price` | `10000` | Preis eines neuen Clans (0 ist kostenlos) |
| `rejoin-hours` | `24` | Stunden, bis ein ausgetretener Spieler einem anderen Clan beitreten darf |
| `novice-days` | `3` | Tage, bis ein Neuling Mitglied wird |
| `roles.<role>.withdraw-per-day` | `50000 / 5000 / 0 / 0` | wie viel eine Rolle pro Tag aus der Bank nehmen darf |
| `levels` | `6` | XP, Plätze, Lagerfächer und Bankgrenze jedes Levels |
| `xp.daily-limit-per-player` | `100` | wie viel XP ein Spieler pro Tag höchstens bringt |
| `bank.fee.max`, `bank.percent.max` | `100000, 10` | der höchste Wochenbeitrag und der höchste Prozentsatz, den ein Anführer setzen kann |
| `friendly-fire.protect` | `true` | `true`: Clanmitglieder können sich nicht verletzen |
| `rubies.rename-price`, `icon-price`, `second-home-price` | `100, 50, 150` | Preise in Rubinen: neuer Name, Symbol, zweites Home |

`/ibe reload`

<a id="clan-help"></a>
### Wenn etwas nicht klappt

| | |
|---|---|
| Das Lager ist „Nur ansehen“ | Du bist im Kreativmodus, deine Rolle darf nur zuschauen oder ein anderes Mitglied hat es gerade offen |
| Das Tag ist in TAB, aber nicht im Chat | Trage es in jede Zeile von `GroupFormat` ein, siehe oben |
| Im Chat steht `%ibeco_clan_tag_%` als Text | PlaceholderAPI ist nicht installiert |
| Ein laufendes Tag bewegt sich im Chat nicht | So ist Minecraft: Eine gesendete Zeile ändert sich nicht. In TAB, Menüs und Hologrammen läuft es |
| „Stelle dich in deinen Privat“ | Stelle dich dorthin, wo dein Privatblock steht. Das Clan-Home ist nur ein Teleportpunkt |

### Für Admins

`/clanadmin` arbeitet mit jedem Clan: Bank, Lager und Journal ansehen, umbenennen, Anführer wechseln, einfrieren (nichts entnehmbar), löschen.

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

`clans/clans.yml` · `data/clans-data.yml`, `clans-vaults.yml`, `clans-log.yml`, `clans-bases.yml`, `clans-tasks.yml`, `clans-wars.yml`, `clans-points.yml`, `clans-fame.yml` — Clan-Daten; bearbeite nur `clans.yml`.

---

<a id="all-holograms"></a>
## 54. Alle Hologramme und ihre Befehle

Kopiere den Befehl, stelle dich an die gewünschte Stelle und sende ihn. Nötig ist `ibeconomy.holo`. Im Spiel: `/ibholo templates`.

**So wählst du die Karte.** Ein Beispiel für alle, das Kill-Top:

```
/ibholo create kills-top                # du bist auf der Karte selbst: zeigt diese Karte
/ibholo create kills-top anarchy        # du bist im Hub: Kartennamen am Ende anhängen
/ibholo create kills-top all            # der ganze Server auf einmal, alle solchen Hologramme stehen unten
```

**[→ Hologramme für den ganzen Server (all)](#holo-all)**

Ersetze die Wörter in `<...>` durch eigene.

| Befehl | Was es zeigt |
|---|---|
| `/ibholo create top` | die reichsten Spieler (Klick — Top-Menü) |
| `/ibholo create week` | Top-Verdiener der Woche |
| `/ibholo create day` | Top-Verdiener des Tages |
| `/ibholo create tops` | blättert durch Top aller Zeiten, Woche und Tag |
| `/ibholo create mine <Name der Mine>` | eine Mine: restliches Erz, Auffüll-Timer |
| `/ibholo create goal <ID des Ziels>` | ein Serverziel: Fortschrittsbalken, gesammelt und offen |
| `/ibholo create lottery` | Lotterie-Jackpot und Ziehungs-Timer (Klick — Los kaufen) |
| `/ibholo create casino` | beste Casino-Gewinner (Klick — Casino-Menü) |
| `/ibholo create coinflip` | offene Münzwurf-Wetten und die größte (Klick — Tafel) |
| `/ibholo create jackpot` | Jackpot-Topf, Spieler und Ziehungs-Timer einer Karte (Klick — beitreten) |
| `/ibholo create crash` | aktueller Crash-Multiplikator und letzte Ergebnisse (Klick — spielen) |
| `/ibholo create roulette` | Roulette-Timer und letzte Farben (Klick — wetten) |
| `/ibholo create toprewards` | Top-Preise der Woche und des Monats, Zeit bis zur Auszahlung |
| `/ibholo create halloffame` | Top 3 der letzten Saison einer Karte |
| `/ibholo create clans-top` | Clans nach Level, ganzer Server (Klick — Clan-Top) |
| `/ibholo create clans-money` | die reichsten Clans einer Karte oder des Servers (all) |
| `/ibholo create clans-kills` | Clans nach Kills auf einer Karte oder dem Server (all) |
| `/ibholo create clans-wins` | Clans nach Kriegssiegen, Karte oder Server (all) |
| `/ibholo create clans-fame` | die besten drei Clans der letzten Saison |
| `/ibholo create clan-wars` | laufende Clankriege mit Punktestand und Restzeit |
| `/ibholo create arena-top` (1.6.0) | beste Arena-Kämpfer: Seiten für Tag, Woche, die ganze Zeit |
| `/ibholo create arena-top-day` (1.6.0) | beste Kämpfer des Tages; ebenso `arena-top-week`, `arena-top-all` |
| `/ibholo create duels-top` (1.6.0) | beste Duellanten: Seiten; auch `duels-top-day`, `duels-top-week`, `duels-top-all` |
| `/ibholo create arena-enter` (1.6.0) | Arena-Eingang: wie viele Kämpfer, Klick — `/arena` |
| `/ibholo create map-events` (1.6.0) | alle Ereignisse der Karte und wann das Nächste kommt |
| `/ibholo create airdrop` (1.6.0) | Airdrop: wo und wann |
| `/ibholo create secret-trader` (1.6.0) | geheimer Händler: hier oder in welcher Zeit |
| `/ibholo create contest` (1.6.0) | Wettbewerb: Zeit und die ersten drei |
| `/ibholo create boss` (1.6.0) | Boss: Gesundheit und Schaden |
| `/ibholo create courier` (1.6.0) | Kurier: Klick — Paket nehmen |
| `/ibholo create halloffame-server` | Ruhmeshalle des ganzen Servers: meiste 1., 2., 3. Plätze |
| `/ibholo create bounties` | die höchsten Kopfgelder |
| `/ibholo create treasury` | Geld in der Staatskasse |
| `/ibholo create economy` | Wirtschaft der Karte: alles Geld, der Reichste, heute verdient |
| `/ibholo create exchange` | Wechselkurse |
| `/ibholo create realty` | Häuser zum Verkauf (Klick — Haus wählen) |
| `/ibholo create event <Datum und Zeit> <Titel>` | Countdown bis zum Event |
| `/ibholo create info <Titel>` | eine Infotafel mit eigenen Zeilen |
| `/ibholo create balance` | dein Geld auf jeder Karte und in der Bank — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create daily` | deine Serie der täglichen Belohnung (Klick — abholen) — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create welcome` | eine Begrüßung mit Name und Geld des Spielers — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create shop` | der Spendenshop (mit Karte — der Shop dieser Karte) |
| `/ibholo create shop-vip` | der VIP-Shop aus shops/shop.yml (Klick — shop:vip) |
| `/ibholo create shop-legend` | der Legend-Shop aus shops/shop.yml (Klick — shop:legend) |
| `/ibholo create shop-mixed` | der Shop für alle aus shops/shop.yml, manche Artikel nur für Ränge (Klick — shop:mixed) |
| `/ibholo create shop-battle` (1.6.0) | Kampfgegenstände: Preise und Rezepte (Klick — shop:battle) |
| `/ibholo create auction` | die Auktion (mit Karte — die Auktion dieser Karte, auch im Hub; Klick — /ah) — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create quests` | Aufgaben der Karte des Spielers oder der angegebenen Karte (Klick — /quests) — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create pass` | Saisonpass der Karte des Spielers oder der angegebenen Karte (Klick — /pass) — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create quests-top` | die besten Spieler der Karte bei Aufgaben diesen Monat (mit Karte — dieser Karte; Klick — ihre Aufgaben) |
| `/ibholo create auction-top` | die Top-Verkäufer der Auktion der Karte diesen Monat (mit Karte — dieser Karte; Klick — ihre Auktion) |
| `/ibholo create eco-event` | das laufende oder nächste Wirtschafts-Event (Klick — Liste der Events) |
| `/ibholo create kills-top` | Top-Kills einer Karte: gesamt, Woche, Tag (im Hub Karte angeben) |
| `/ibholo create kills-top-day` (1.5.7) | Top-Kills einer Karte nur für heute, ohne Wechsel |
| `/ibholo create kills-top-week` (1.5.7) | Top-Kills einer Karte nur für diese Woche, ohne Wechsel |
| `/ibholo create kills-top-all` (1.5.7) | Top-Kills einer Karte nur insgesamt, ohne Wechsel |
| `/ibholo create online-top` | Top-Spielzeit einer Karte: gesamt, Woche, Tag (im Hub Karte angeben) |
| `/ibholo create sawmill` (1.5.6) | ein Sägewerk: jeder sieht sein Level, gefällte Bäume und Verdienst |
| `/ibholo create mine-level dig` (1.5.6) | eine Mine mit dem eigenen Level (`dig` — Name der Mine) |
| `/ibholo create rtp` (1.5.6) | ein Schild für eine RTP-Zone: Grube, Portal |
| `/ibholo create online-top-day` (1.5.6) | Top-Spielzeit einer Karte nur für heute, ohne Wechsel |
| `/ibholo create online-top-week` (1.5.6) | Top-Spielzeit einer Karte nur für diese Woche, ohne Wechsel |
| `/ibholo create online-top-all` (1.5.6) | Top-Spielzeit einer Karte nur insgesamt, ohne Wechsel |
| `/ibholo create awards` | Tafel der Top-Preise: Tag, Woche, Wipe-Ende (ohne Klick) |
| `/ibholo create dmarket` | Spendenmarkt: Zahl der Angebote (Klick — /dmarket) |
| `/ibholo create market` | Börsenpreise mit Pfeilen; im Hub eine Karte angeben (Klick — /market) — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create orders` | die wertvollsten Kaufgesuche der Karte; im Hub eine Karte angeben (Klick — /orders) — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create contracts` | Server-Aufträge einer Karte: was fehlt und was geschafft ist (Klick — /contracts) — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create achievements` | wer auf einer Karte die meisten Erfolge hat (Klick — /achievements) — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create liveauction` | die Live-Auktion: Los, Gebot und Restzeit (Klick — bieten) — *persönlich: jeder sieht eigene Zahlen* |
| `/ibholo create custom` | eigenes Hologramm: /ibholo text <Name> title\|add, beliebige Farben und Animationen |
| `/ibholo create world-survival` | Schild über dem Survival-Portal (grün) |
| `/ibholo create world-anarchy` | Schild über dem Anarchie-Portal (rot) |
| `/ibholo create world-hub` | Hub-Schild: Begrüßung, Online pro Karte (persönlich) |

Vorlagen `shop-<Name>` entstehen von selbst für jeden benannten Shop in `shops/shop.yml`.

<a id="holo-all"></a>
### Hologramme für den ganzen Server (all)

Schreibe `all` statt eines Kartennamens, und das Hologramm fasst alle Karten zusammen. Das sind alle Hologramme, die das können:

**Geld**

```
/ibholo create top all                  # die Reichsten: Summe des Geldes auf allen Karten
/ibholo create week all                 # wer diese Woche am meisten verdient hat
/ibholo create day all                  # wer heute am meisten verdient hat
/ibholo create tops all                 # blättert: gesamt, Woche, Tag
/ibholo create top rubies               # Rubine gelten ohnehin für den ganzen Server, all ist nicht nötig
```

**Kills und Spielzeit**

```
/ibholo create kills-top all            # Kills: gesamt, Woche, Tag
/ibholo create online-top all           # Spielzeit: gesamt, Woche, Tag
/ibholo create online-top-week anarchy  # Spielzeit für einen Zeitraum: heute, Woche, gesamt (online-top-day, online-top-week, online-top-all)
```

**Ruhmeshalle**

```
/ibholo create halloffame all           # wer in allen Saisons am häufigsten 1., 2. und 3. war
```

**Clans**

```
/ibholo create clans-top                # Clans nach Stufe, immer der ganze Server, all ist nicht nötig
/ibholo create clans-money all          # die reichsten Clans
/ibholo create clans-kills all          # Clans nach Kills
/ibholo create clans-wins all           # Clans nach Kriegssiegen
/ibholo create clans-fame all           # die besten Clans der letzten beendeten Saison, egal auf welcher Karte
/ibholo create clan-wars all            # laufende Kriege auf allen Karten
```

Die übrigen Hologramme (Staatskasse, Lotterie, Mine, Quests, Auktion, Börse) gehören zu einer Karte: gib ihnen einen Kartennamen, nicht `all`.

### Knöpfe

Ein Knopf öffnet ein Menü. Am Ende kann eine Karte stehen, z. B. `/ibholo create button auction:anarchy`.

| Befehl | Öffnet |
|---|---|
| `/ibholo create button bank` | Bank |
| `/ibholo create button top` | Top-Spieler |
| `/ibholo create button history` | Verlauf |
| `/ibholo create button shop` | Spenden-Shop |
| `/ibholo create button pay` | Geld senden |
| `/ibholo create button daily` | Tägliche Belohnung |
| `/ibholo create button lottery` | Lotterie |
| `/ibholo create button goals` | Serverziele |
| `/ibholo create button realty` | Immobilien |
| `/ibholo create button privat-shop` | Grundstücksblöcke |
| `/ibholo create button exchange` | Umtausch |
| `/ibholo create button toprewards` | Top-Preise |
| `/ibholo create button bounty` | Kopfgelder |
| `/ibholo create button sell` | Alles verkaufen |
| `/ibholo create button halloffame` | Ruhmeshalle |
| `/ibholo create button mapmoney` | Geld zwischen Karten |
| `/ibholo create button account` | Gemeinsame Konten |
| `/ibholo create button insurance` | Versicherung |
| `/ibholo create button referral` | Freund einladen |
| `/ibholo create button auction` | Auktion |
| `/ibholo create button mail` | Post |
| `/ibholo create button quests` | Aufgaben |
| `/ibholo create button pass` | Saisonpass |
| `/ibholo create button events` | Wirtschafts-Events |
| `/ibholo create button menu` | Hauptmenü |
| `/ibholo create button deposits` | Festgeld |
| `/ibholo create button boosters` | Booster |
| `/ibholo create button jobs` | Berufe |
| `/ibholo create button orders` | Kaufgesuche |
| `/ibholo create button market` | Börse |
| `/ibholo create button dmarket` | Spendenmarkt |
| `/ibholo create button findshop` | Ladensuche |
| `/ibholo create button myshops` | Meine Läden |
| `/ibholo create button vote` | Abstimmung |
| `/ibholo create button sellchest` | Verkaufstruhe |
| `/ibholo create button achievements` | Erfolge |
| `/ibholo create button collections` | Sammlungen |
| `/ibholo create button contracts` | Aufträge |
| `/ibholo create button liveauction` | Live-Auktion |
| `/ibholo create button mystats` | Meine Statistik |
| `/ibholo create button topkills` | Top-Kills |
| `/ibholo create button toponline` | Top-Spielzeit |
| `/ibholo create button clan` | Clan |
| `/ibholo create button clantop` | Clan-Top |
| `/ibholo create button case:<id>` · `casino:crash` · `trader:<id>` · `open:<menu>` · `command:<...>` | Kiste, Casinospiel, NPC-Shop, eigenes Menü, beliebiger Befehl |

### Verschieben, ändern, entfernen

```
/ibholo list                            # die Namen aller Hologramme
/ibholo menu                            # dieselbe Liste als Fenster: Teleport, Verschieben, Löschen
/ibholo move kills-top-1                # dorthin verschieben, wo du stehst
/ibholo delete kills-top-1              # entfernen
/ibholo text kills-top-1 title &6TOP    # eigener Titel
/ibholo set kills-top-1 map anarchy     # Karte ändern
/ibholo text kills-top-1 clear          # zurück zum Aussehen der Vorlage
```

---

<a id="command-examples"></a>
## 55. Alle Befehle mit Beispielen

Kopiere einen Befehl und ändere Namen und Zahlen. Admin-Befehle brauchen OP oder das Recht aus dem nächsten Abschnitt.

<a id="player-commands"></a>
### Befehle für Spieler

**Niemandem muss etwas gegeben werden:** All diese Befehle funktionieren sofort für jeden Spieler. Ist eine Funktion in `config.yml` aus, gibt es auch ihren Befehl nicht.

**Geld**

```
/balance                      # wie viel Geld du hast
/balance Steve                # wie viel ein anderer Spieler hat
/pay Steve 100                # 100 senden
/pay Steve 10 rubies          # eine andere Währung senden
/pay                          # Spieler im Menü auswählen
/payrequest Steve 500         # einen Spieler um Geld bitten
/paytoggle                    # Überweisungen an dich sperren oder erlauben
/history                      # woher das Geld kam und wohin es ging
/mystats week                 # Einnahmen und Ausgaben einer Woche
/baltop anarchy               # die Reichsten einer Karte
/withdraw 1000                # Geld in eine Banknote umwandeln
/coins withdraw 100           # Geld in Münzen umwandeln
/exchange rubies dollars 10   # Währung umtauschen
/mapmoney anarchy 500         # Geld auf eine andere Karte verschieben
/moveitems                    # Items zwischen Anarchys umziehen
/arena                        # Fenster der Arenen; /arena pvp-1 — direkt in diese
/arena leave                  # Arena verlassen
/arena top week               # Top der Arena-Kämpfer
/duel Steve 5000              # Duelle: Fenster oder gleich die Herausforderung
/duel accept                  # Herausforderung annehmen, ablehnen
/pvp                          # dasselbe wie /arena: Fenster der Arenen; /pvp pvp-1 — direkt in diese, /pvp leave — hinaus
/pvpmode                      # ob Sie im Kampf sind, Neulingsschutz
/mapevents                    # Ereignisse der Karte: was läuft und wann das Nächste kommt
/mapevents start boss all     # ein Ereignis starten oder stoppen
/contest                      # laufender Wettbewerb und Ihre Punkte
/courier                      # ein Paket nehmen
```

**Bank und Kredite**

```
/bank                         # Bank öffnen
/bank deposit 5000            # Geld einzahlen, Zinsen wachsen
/bank withdraw all            # alles abheben
/bank upgrade                 # nächste Bankstufe
/loan take 1000               # Kredit aufnehmen
/loan repay all               # Kredit zurückzahlen
/termdeposit open week 5000   # Festgeld für 7 Tage mit höherem Zins
/insurance buy 7              # Geld für 7 Tage versichern
/lend Steve 1000 10 7         # 1000 zu 10 % für 7 Tage verleihen
/account create home          # Gemeinschaftskonto namens home
/account deposit home 500     # 500 darauf einzahlen
```

**Handel und Läden**

```
/trade Steve                   # sicherer Tausch von Items und Geld
/sell hand                     # verkaufen, was du in der Hand hast
/sell all                      # alles Verkäufliche verkaufen
/worth diamond                 # was ein Item kostet
/ah                            # Auktion öffnen
/ah sell 500                   # Item in der Hand für 500 anbieten
/ah bid 100                    # Versteigerung ab 100
/ah search diamond             # Angebote suchen
/ibmail                          # Items und Käufe abholen
/ibmail send Steve Hi!           # Item in der Hand verschicken
/orders create diamond 64 60   # 64 Diamanten zu je 60 kaufen
/market buy diamond 10         # an der Börse kaufen
/dmarket sell 50               # Item in der Hand für 50 Rubine anbieten
/findshop diamond              # wo Spieler Diamanten verkaufen
/myshops                       # deine Läden und ihr Bestand
/donateshop                    # Spendenshop
/sellchest buy                 # eine Truhe, die ihren Inhalt verkauft
/sellwand buy                  # ein Stab, der den Inhalt einer Truhe verkauft
```

**Belohnungen und Aufgaben**

```
/daily                    # tägliche Belohnung
/quests                   # Tages- und Wochenquests
/pass                     # Saisonpass
/achievements             # Erfolge und Titel
/collections              # Item-Sets abgeben
/contracts                # Aufgaben für den ganzen Server
/jobs join miner          # Bergarbeiter werden
/booster                  # Verdienst-Booster
/ibkit starter            # Kit holen
/ibcase keys              # deine Kistenschlüssel
/vote                     # für den Server abstimmen
/referral Steve           # sagen, wer dich eingeladen hat
/promo CODE               # Promo-Code eingeben
/goal give fountain 100   # für ein Serverziel spenden
/events                   # welche Events laufen
/toprewards               # Preise für die besten Verdiener
```

**Spiele**

```
/casino                  # alle Spiele in einem Menü
/coinflip 100 heads      # 100 auf Kopf setzen
/coinflip Steve 100      # einen Spieler herausfordern
/jackpot 500             # in den gemeinsamen Topf einsteigen
/rps Steve 100           # Schere, Stein, Papier
/crash 100 2             # 100 setzen, bei x2 auszahlen
/roulette red 100        # 100 auf Rot
/mines 100 5             # ein Feld mit 5 Minen
/tower 100 easy          # den Turm hinaufsteigen
/blackjack 100           # Karten gegen den Dealer
/lottery buy 5           # 5 Lotterielose
/bid 1000                # Gebot in der Live-Auktion
/bounty set Steve 1000   # Belohnung für den Kopf eines Spielers
```

**Eigenes Land**

```
/privat               # dein Privatgebiet im Menü
/privat add Steve     # einen Freund hineinlassen
/privat shield 2      # 2 Stunden Schild gegen Explosionen
/privat clan chests   # Truhen für deinen Clan öffnen
/phome 1              # Teleport zu Privatgebiet Nummer 1
/realty               # Häuser zum Kauf und zur Miete
```

**Toplisten und Menüs**

```
/ibmenu                  # alle Funktionen in einem Menü
/topkills week           # wer diese Woche am meisten getötet hat
/toponline day anarchy   # wer heute am längsten auf Anarchy gespielt hat
/halloffame all          # die Besten aller Saisons
/cmdprices               # welche Befehle Geld kosten
/subscriptions           # deine regelmäßigen Zahlungen
```

**Clan**

```
/clan create Wolves WOLF    # Clan gründen: Name und Tag
/clan invite Steve          # Spieler einladen
/clan join Wolves           # einem Clan beitreten
/clan role Steve officer    # Rolle ändern
/clan bank deposit 1000     # Geld in die Clan-Kasse legen
/clan chest                 # das gemeinsame Lager
/clan sethome               # Clan-Heim hier setzen
/clan home                  # zum Clan-Heim gehen
/clan tag                   # Aussehen des Tags
/clan base                  # Clan-Basis
/clan tasks                 # Aufgaben der Woche
/clan boost                 # eine Stunde mehr Geld für alle
/clan salary officer 5000   # Wochengehalt für Offiziere
/clan bonus 500             # jedem Mitglied sofort 500
/clan ally FOX              # Bündnis anbieten
/clan war FOX 20000         # Krieg mit Einsatz
/clan top wins all          # Clans nach Kriegssiegen
/clan fame                  # Ruhmeshalle der Clans
/cc Hi!                     # Nachricht an den Clan
/ac Hi!                     # Nachricht an Clan und Verbündete
/clan leave                 # Clan verlassen
/clan info WOLF             # über jeden Clan
/clan shop                  # der Clan-Laden
/clan help                  # alle Clan-Befehle
/clanbank info              # Geld in der Clankasse
/helpers miner              # gleich der Bergmann-Helfer
/buyer farm                 # gleich der Bereich Farm beim Aufkäufer
/sellchest info             # was die Verkaufskiste kann und kostet
/sellwand info              # was der Verkaufsstab kann und kostet
```

<a id="admin-commands"></a>
### Befehle für Admins

**Erste Einrichtung**

```
/ibe setup               # Einrichtung per Maus, sieben Fragen
/ibe editor              # Preise, Läden und Schalter in einem Menü
/ibe language en         # Sprache des Plugins; auto: jeder Spieler seine eigene
/ibe reload              # Änderungen in den Dateien übernehmen
/ibe doctor              # Fehler in den Einstellungen finden
/ibe info                # Version, Datenbank, Status
/ibe backup              # Kopie der Kontostände anlegen
/ibe backups             # Liste der Kopien
/ibe update              # nach neuer Version suchen
/ibe network             # welche Server des Netzwerks laufen
/ibe import essentials   # Kontostände aus einem anderen Plugin übernehmen
/ibe confirm             # Wipe, Import oder Wiederherstellung bestätigen
```

**Geld der Spieler**

```
/ibe players                             # Spieler und Kontostände per Maus
/eco give Steve 1000                    # Geld geben
/eco give Steve 50 rubies               # andere Währung geben
/eco give Steve 1000 dollars anarchy    # Geld auf einer bestimmten Karte geben
/eco take Steve 500                     # Geld nehmen
/eco set Steve 0                        # genauen Kontostand setzen
/eco reset Steve                        # zurück auf den Startbetrag
/eco history Steve                      # alle Vorgänge eines Spielers
/eco undo 125                           # Vorgang Nummer 125 rückgängig machen
/eco stats 7                            # Wirtschaft der letzten 7 Tage
/ibe freeze Steve                       # Geld eines Verdächtigen einfrieren
/ibe unfreeze Steve                     # wieder freigeben
/ibe hide Steve                         # Spieler aus den Toplisten ausblenden
/ibe startbalance dollars anarchy 500   # Startgeld neuer Spieler auf einer Karte
/ibe reset dollars anarchy 0            # Geld einer Karte zurücksetzen
/treasury                               # Staatskasse des Servers
/treasury give Steve 1000               # aus der Staatskasse zahlen
/dupecheck Steve                        # Wertsachen eines Spielers zählen
ibtopup Steve 100 order-1               # Aufladung über Website oder Konsole
```

**In die Welt stellen**

```
/ibholo create top                 # Hologramm mit den Reichsten
/ibholo templates                  # alle Arten von Hologrammen
/ibholo delete top-1               # Hologramm entfernen
/ibtrader presets                  # fertige Händler
/ibtrader create ore ore-buyer     # Händler, der Erz ankauft
/ibtrader holo all height 0.5      # Beschriftung aller Händler anheben
/ibcase create box1 common         # Kiste auf dem Block, den du ansiehst
/ibcase givekey Steve common 3     # 3 Schlüssel geben
/ibstatue podium                   # Statuen der drei Reichsten
/slots create slot1                # Spielautomat auf dem Block, den du ansiehst
/ibmine wand                       # Die goldene Axt des Plugins
/ibmine create iron                # Mine im markierten Bereich
/ibmine interval iron 30           # alle 30 Minuten auffüllen
/realty add house1 sale 50000      # Region zum Verkauf stellen
/clanadmin point create Center 6   # Eroberungspunkt, Radius 6
```

**Events und Geschenke**

```
/ibe open Steve bank           # einem Spieler ein Menü öffnen
/ibkits give Steve starter     # Kit geben
/booster give Steve x2 60      # x2-Booster für 60 Minuten
/goal create fountain 100000   # Spendenaktion starten
/contracts start random        # zufälligen Auftrag starten
/bid start random              # Live-Auktion starten
/lottery draw                  # Lotterie jetzt ziehen
/toprewards payout week        # Wochenpreise jetzt auszahlen
/pass addxp Steve 100          # Erfahrung für den Saisonpass
/achievements reset Steve      # Erfolge eines Spielers neu beginnen
/sellchest give Steve          # Verkaufstruhe geben
/sellwand give Steve 0         # Stab ohne Begrenzung
/vote test Steve               # Abstimmungsbelohnung testen
/autobalance                   # Bericht des Autobalance
```

**Ordnung auf dem Server**

```
/privat list Steve            # Privatgebiete eines Spielers
/privat delete                # Privatgebiet löschen, in dem du stehst
/privat cleanup 180           # Gebiete von seit 180 Tagen Abwesenden
/realty free house1           # Besitzer ausweisen
/ah admin list Steve          # Angebote eines Spielers
/ah admin remove 15           # Angebot Nummer 15 entfernen
/loan forgive Steve           # Kredit erlassen
/clanadmin info WOLF          # alles über einen Clan
/clanadmin freeze WOLF        # Clan-Kasse einfrieren
/clanadmin base WOLF remove   # Clan-Basis entfernen
/clanadmin spy                # Clan-Chats mitlesen
/ibmenus list                 # deine eigenen Menüs
/rubies help                  # die Befehle dieser Währung
/rubies history Steve         # die Vorgänge des Spielers in dieser Währung
/rubies reset Steve           # wieder der Startbetrag
```

<a id="every-command"></a>
### Alle Befehle: andere Namen und was danach kommen kann

Alle Befehle des Plugins. Die anderen Namen tun dasselbe. `rubies` steht für den Befehl jeder Ihrer Währungen. Namen lassen sich in den Einstellungen ändern, siehe [eigene Befehlsnamen](CONFIG.de.md#command-names). `give`, `reset`, `start` und Ähnliches sind für Admins, Spieler sehen sie in den Vorschlägen nicht.

| Befehl | Andere Namen | Unterbefehle | Recht |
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
## 56. Alle Rechte: wer hat was

Normale Spieler haben bereits alles Nötige. Rechte vergibst du, wenn du mehr erlauben oder einen Befehl wegnehmen willst. Mit LuckPerms:

```
/lp group vip permission set ibeconomy.daily.vip true             # einem Rang ein Recht geben
/lp group default permission set ibeconomy.casino false           # allen einen Befehl wegnehmen
/lp user Steve permission set ibeconomy.holo true                 # einem einzelnen Spieler ein Recht geben
```

**Haben alle sofort, nichts zu vergeben**

| Recht | Befehl |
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
| `ibeconomy.trader.use` | Mit NPC-Händlern handeln |
| `ibeconomy.case.use` | Kisten öffnen |
| `ibeconomy.sign.use` | Shop-Schilder benutzen |
| `ibeconomy.sign.create.trade` | Eigenes `[Trade]`-Schild erstellen |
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
| `ibeconomy.moveitems.unlimited` | ohne Tagesgrenze, hat niemand |
| `ibeconomy.arena` | Arenen: Eingang, Ausgang, Top |
| `ibeconomy.arena.bypass` | in eine geschlossene Arena ohne Eingang gehen |
| `ibeconomy.duel` | Duelle um einen Einsatz |
| `ibeconomy.pvp` | `/pvpmode`: Kampf und Neulingsschutz |
| `ibeconomy.pvp.toggle` | `/pvpmode on` und `/pvpmode off`, nötig ist auch `toggle.enabled` |
| `ibeconomy.combat.bypass` | Befehle gehen auch im Kampf |
| `ibeconomy.mapevents` | Fenster der Ereignisse |
| `ibeconomy.mapevents.admin` | `/mapevents start`, `stop` und `tp`, der Teleport-Knopf im Chat |
| `ibeconomy.contest` | Fenster des Wettbewerbs |
| `ibeconomy.courier` | Pakete nehmen |
| `ibeconomy.battleitems` | Kampfgegenstände herstellen, ansehen und benutzen |
| `ibeconomy.battleitems.admin` | Kampfgegenstände geben |
| `ibeconomy.trap` | die Falle herstellen, ansehen und benutzen |
| `ibeconomy.trap.admin` | die Falle geben |
| `ibeconomy.pass` | `/pass` |
| `ibeconomy.jobs` | `/jobs` |
| `ibeconomy.kit` | `/ibkit` |
| `ibeconomy.booster` | `/booster` |
| `ibeconomy.events` | `/events` |

**Hat OP. Für einen Moderator nutze die Befehle oben**

| Recht | Befehl |
|---|---|
| `ibeconomy.bypass.playtime` | Darf Geld vor `pay.min-playtime-minutes` senden |
| `ibeconomy.pay.all` | `/pay * <amount>` |
| `ibeconomy.eco` | `/eco give\|take\|set\|reset` |
| `ibeconomy.eco.history` | `/eco history <player>` |
| `ibeconomy.eco.audit` | `/eco audit` (1.6.2) |
| `ibeconomy.protection.alerts` | Schutz-Warnungen erhalten |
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
| `ibeconomy.update.notify` | Beim Betreten über eine neue IB-Economy-Version informiert |
| `ibeconomy.sign.create.buy` | `[Buy]` |
| `ibeconomy.sign.create.sell` | `[Sell]` |
| `ibeconomy.sign.create.sellall` | `[SellAll]`-Schilder erstellen (alles mit einem Klick verkaufen) |
| `ibeconomy.sign.admin` | Fremde Shop-Kisten und -Schilder öffnen und abbauen |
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
| `ibeconomy.orders.admin` | Fremde Gesuche schließen |
| `ibeconomy.findshop.teleport` | Teleport zu einem Laden aus `/findshop` |
| `ibeconomy.sellchest.admin` | Jede Verkaufstruhe geben, öffnen und abbauen |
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
| `ibeconomy.quickedit` | Shift+Rechtsklick auf Hologramm, Dorfbewohner, Statue oder Kiste öffnet die Karte (1.5.6) |
| `ibeconomy.sellwand.use` | `/sellwand` |

**Hat niemand. Gib sie den Rängen selbst**

| Recht | Was es bringt |
|---|---|
| `ibeconomy.protection.bypass` | Wird nie automatisch eingefroren |
| `ibeconomy.bypass.tax` | Keine Überweisungsgebühr |
| `ibeconomy.bypass.cooldown` | Keine Wartezeit zwischen Überweisungen |
| `ibeconomy.top.exempt` | Nie in der Bestenliste |
| `ibeconomy.tax.exempt` | Keine Vermögenssteuer |
| `ibeconomy.deathloss.exempt` | Kein Geldverlust beim Tod |
| `ibeconomy.bounty.exempt` | Kein Kopfgeld möglich |
| `ibeconomy.bypass.paylimit` | Kein tägliches Überweisungslimit |
| `ibeconomy.daily.vip` · `ibeconomy.daily.premium` | Multiplikatoren der täglichen Belohnung (`daily.multipliers`, beliebige Rechte möglich) |
| `ibeconomy.trader.remote` | 1.4.8: Händler per Menü-Button öffnen, ohne zum NPC zu gehen (`…remote.<Laden>` — ein Laden) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.casino.unlimited` | Kein Tageslimit im Casino |
| `ibeconomy.jobs.vip` | Mehr Berufe gleichzeitig |
| `ibeconomy.dupewatch.bypass` | Wird von der Dupe-Überwachung nicht geprüft |
| `ibeconomy.topup` | `ibtopup` von einem Spieler (nur mit `donations.console-only: false`); die Konsole braucht es nie |
| `ibeconomy.privat.unlimited` · `ibeconomy.privat.limit.<n>` | mehr Grundstücke: `privat.limit.5` — 5 pro Karte |
| Jedes Recht aus `playtime-rewards.rewards.<name>.permission` (Beispiel `ibeconomy.reward.vip`) | Diese Spielzeit-Belohnung (bei `mode: best` gewinnt die größte) |
| `ibeconomy.earn.vip` | Bonus auf Geld für Mobs und Erz (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | Wird vom Zweitkonten-Schutz nicht geprüft |
| `ibeconomy.realty.unlimited` | Kein Limit für Regionen |
| `ibeconomy.referral.late` | `/referral` nach `claim-within-minutes` |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | Alle Befehle kostenlos · ein Befehl kostenlos |

---

<a id="where-placeholders"></a>
## 57. Platzhalter und Tags: wohin damit

Ein Platzhalter ist ein Wort wie `%ibeco_balance_short%`. Das Spiel zeigt stattdessen eine Zahl oder einen Text. PlaceholderAPI muss installiert sein; seine Platzhalter fügt das Plugin selbst hinzu.

| Wo es erscheint | Wohin schreiben | Danach |
|---|---|---|
| Name im TAB und über dem Kopf | `plugins/TAB/groups.yml`: `tabprefix`, `tagprefix`, `tabsuffix`, `tagsuffix` | `/tab reload` |
| Anzeigetafel rechts | `plugins/TAB/config.yml`: `scoreboard` | `/tab reload` |
| Text über und unter der Spielerliste | `plugins/TAB/config.yml`: `header-footer` | `/tab reload` |
| Chat mit CMI | `plugins/CMI/Settings/Chat.yml`: `GeneralFormat`, `GroupFormat` | `/cmi reload` |
| eigenes Hologramm | `/ibholo create info1 custom`<br>`/ibholo text info1 add &7Online: &a%ibeco_online%` | — |
| eigenes Menü | `plugins/IBEconomy/menus/*.yml`: `title`, `name`, `lore` | `/ibmenus reload` |

**Prüfung im Spiel:** Der Befehl zeigt, was der Spieler sieht. Siehst du den Platzhalter selbst, steckt ein Fehler darin, PlaceholderAPI fehlt oder die Funktion ist in `config.yml` aus.

```
/papi parse me %ibeco_balance_short%
```

Alle Platzhalter ausgeschrieben und mit Beispielen stehen [in der Liste](#all-placeholders).

<a id="name-tags"></a>
### Für den Namen

| | | |
|---|---|---|
| `%ibeco_clan_tag_%` | [WOLF] | Clan-Tag in seinen Farben, mit Leerzeichen dahinter |
| `%ibeco_clan_tag%` | [WOLF] | dasselbe ohne Leerzeichen |
| `%ibeco_clan_tag_plain%` | WOLF | Tag ohne Farben |
| `%ibeco_title%` |  | Erfolgstitel, den der Spieler gewählt hat |

Alle 29 Clan-Tag-Stile mit Codes stehen [hier](#clan-tags), Schritt für Schritt für TAB und Chat [hier](#clan-tab-chat).

**Beispiel.** Rang, Clan, Name und Titel im TAB:

```yaml
_DEFAULT_:
  tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tabsuffix: " %ibeco_title%"
```

<a id="hologram-tags"></a>
### Tags für Hologramme

Sie wirken nur in Hologrammen: in `/ibholo text` und in `holograms/holograms-templates.yml`.

| | |
|---|---|
| `{line}` | Trennlinie |
| `{map}` | Karte des Hologramms |
| `{player}` | Spielername, für persönliche Hologramme |
| `{online}` | wie viele Spieler online sind |
| `{balances}` | Geld des Spielers auf jeder Karte, für persönliche Hologramme |
| `{rows:top}` · `{rows:week}` · `{rows:day}` | die Reichsten; wer in Woche oder Tag am meisten verdient hat |
| `{clans:level:10}` · `{clans:money:10}` · `{clans:kills:10}` · `{clans:wins:10}` | die zehn besten Clans |
| `{clans:fame:3}` · `{clanwars:5}` | Ruhmeshalle der Clans; laufende Kriege |
| `{stats:kills-week:10}` · `{stats:online-day:10}` | Top der Kills und der Spielzeit |
| `{bounties:5}` · `{orders:5}` · `{market:5}` | höchste Kopfgelder, beste Kaufaufträge, Börsenpreise |
| `{treasury}` · `{total}` · `{richest}` · `{earned-today}` | Staatskasse, alles Geld, der Reichste, heute verdient |
| `{prizes:week}` · `{rates}` | Preise der Woche; Wechselkurse |
| `{countdown}` | Zeit bis zum Event |
| `{bar:40}` · `{bar:3/10}` | Fortschrittsbalken |
| `{if:%ibeco_daily_ready%?Yes\|No}` | der eine oder der andere Text |
| `{t:ht-top-title}` | Text aus der Sprachdatei |
| `{anim:shimmer,#FFD36E,#FFFFFF,bold:TEXT}` | ein Glanz läuft über den Text |
| `{anim:gradient,#34D399,#60A5FA:TEXT}` | zwei fließende Farben |
| `{anim:wave,#C084FC,#F0ABFC:TEXT}` | Welle |
| `{anim:rainbow:TEXT}` | Regenbogen |
| `{anim:pulse,#8B0000,#FF3B3B:TEXT}` | pulsieren |
| `{anim:blink,&a:TEXT}` | blinken |
| `{anim:type:TEXT}` | Schreibmaschine |
| `{anim:scroll:TEXT}` | Laufschrift |
| `&a` · `&l` · `&#FF8800` | Farbe, fett, beliebige Farbe per Code |

```
/ibholo create sign1 custom
/ibholo text sign1 title {anim:shimmer,#FFD36E,#FFFFFF,bold:SURVIVAL}
/ibholo text sign1 add {line}\n&7Online: &a%ibeco_online_survival%
```

<a id="command-words"></a>
### Befehle in Preisen und Waren: welche Wörter möglich sind

Preise, Waren, Aufgaben, Kits, Votes und Promocodes können **Konsolenbefehle** ausführen. Schreiben Sie sie ohne `/` (mit geht es auch). Wörter in `%…%` ersetzt das Plugin durch echte Werte:

| Wort | Was daraus wird | Wo es geht |
|---|---|---|
| `%player%` | der Name des Spielers | überall |
| `%uuid%` | seine UUID | überall |
| `%ibeco_balance%` und alle anderen | jeder [Platzhalter des Plugins](#all-placeholders) oder von PlaceholderAPI (1.6.0) | überall, solange der Spieler online ist |
| `%map%` | die Karte des Preises | Boss, Wettbewerbe, Arenen, Erfolge, Sammlungen, Aufträge, Live-Auktion, Ruhmeshalle |
| `%place%` | der Platz | Preise für Tops |
| `%level%` · `%job%` | Stufe und Beruf | Befehle für eine Berufsstufe |
| `%streak%` | Tage in Folge | `/daily` |
| `%inviter%` | wer den Spieler eingeladen hat | Einladungen |
| `%amount%` | wie viel gezahlt wurde | regelmäßige Zahlungen |
| `%time%` | für wie lange | ein Rang aus einer Kiste |
| `%goal%` | der Name des Ziels | Serverziele |

**Fertige Befehle**

```
lp user %player% parent addtemp vip 3d  # VIP für 3 Tage (LuckPerms)
lp user %player% parent add vip         # VIP für immer (LuckPerms)
ibcase givekey %player% donate 1        # ein Kistenschlüssel
ibkits give %player% starter            # ein Kit
rubies give %player% 50                 # 50 Rubine
eco give %player% 1000                  # 1000 Dollar
ibtool give %player% drill              # ein 3×3-Werkzeug
stickers give %player% heroes           # ein Sticker-Paket
say %player% hat den Boss besiegt! Kontostand: %ibeco_balance_formatted%  # allen schreiben, mit Platzhalter
```

> [!WARNING]
> Setzen Sie in Konsolenbefehle keine Platzhalter mit Text, den Spieler selbst schreiben (eigenes Präfix, Nickname aus einem anderen Plugin): Ein Spieler könnte dem Befehl etwas hinzufügen.

---

<!-- 1.5.4 -->
<a id="v154"></a>
## 58. Neu in 1.5.4: Shops, Ränge, Sägewerk, Händler, Lager

Jede Funktion hier hat eine eigene Datei, so bleibt `config.yml` kurz. In jeder Datei schaltet `enabled: false` die Funktion aus. Nach einer Änderung `/ibe reload` eingeben. Die Dateien entstehen beim ersten Start von 1.5.4; frühere Änderungen bleiben unberührt.

| Was es ist | Öffnen | Datei in `plugins/IBEconomy/` |
|---|---|---|
| [Shop nach Kategorien](#server-shop) | `/shop` | `shops/server-shops.yml` |
| [3×3-Werkzeuge](#big-tools) | `/ibtool give` | `game/big-tools.yml` |
| [Kartenmenüs](#map-menus) | `/anarchymenu` · `/survivalmenu` | `menus/anarchy.yml` · `menus/survival.yml` |
| [Ränge](#ranks) | `/ranks` | `game/ranks.yml` |
| [Kit-Fenster](#kits-window) | `/ibkit` | `game/kits.yml` |
| [Sticker](#stickers) | `/stickers` | `game/stickers.yml` |
| [Mine und Sägewerk](#sawmill) | `/ibmine` | `game/zones.yml` |
| [Händler](#buyer) | `/buyer` | `shops/buyer.yml` |
| [Persönliches Lager](#personal-storage) | `/storage` | `shops/storage.yml` |
| [Schmied](#smith) | `/smith` | `shops/smith.yml` |
| [Getränke](#drinks) | `/drinks` | `shops/drinks.yml` |
| [Bezahlte Anzeigen](#announce) | `/announce` | `shops/announce.yml` |
| [Bestenlisten-Fenster](#tops-window) | `/tops` | `game/tops.yml` |
| [Gewinnanzeige](#win-screen) | — | `game/win-screen.yml` |
| [Auftraggeber](#quest-npcs) | `/helpers` | `game/quest-npcs.yml` |
| [Clan: Kit, Regeln, Stummschalten](#clan-extras) | `/clan kit` | `clans/clans.yml` |
| [Ganzes Inventar und Verkaufsverlauf](#sale-history) | `/ah sellinv` · `/ah sales` | — |
| [Der Editor: Händler, Kits, Kisten](#editor-154) | `/ibe editor` | `game/kits.yml`, `cases/cases-templates.yml` |
| [Die Website in Tooltips](#server-site) | — | `config.yml` |

<a id="v154-maps"></a>
### Zuerst: eigene Karten eintragen

Viele Dateien haben eine Zeile `maps:`. Die Funktion läuft nur auf den dort genannten Karten, sonst sieht der Spieler „funktioniert nur auf den Karten …“. Das Plugin kennt deine Weltnamen nicht, trage sie selbst ein. Eine Gruppe aus `world-groups` in `config.yml` meint alle ihre Welten, auch Nether und Ende. Ein Weltname meint nur diese Welt.

```yaml
maps: [anarchy]                                # die Gruppe: Oberwelt, Nether und Ende
maps: [anarchy, anarchy2]                      # zwei Gruppen
maps: [anarchy2, anarchy2_nether, anarchy2_the_end]   # einzelne Welten ohne Gruppe
maps: []                                       # alle Karten
```

Weltnamen sind die Ordnernamen auf dem Server. Ein Admin, der so ein Menü auf der falschen Karte öffnet, sieht auch, welche Datei zu ändern ist.

<a id="server-shop"></a>
### Shop nach Kategorien

`/shop` öffnet den Shop der Karte, auf der der Spieler steht. Das Plugin sortiert alle Minecraft-Gegenstände selbst in Kategorien, du musst nichts auflisten. Gegenstände neuer Versionen erscheinen nur dort, wo es sie gibt.

Einfacher mit der Maus (1.6.0): `/ibe editor` → Seite 2 → «Map-Shops». Wähle den Shop einer Map: Die Kategorien stehen dort, wo Spieler sie sehen. Ein Klick öffnet die Waren: Klicke eine an und ändere Preis, Währung, Menge oder Verzauberungen. Ein Rechtsklick auf die Kategorie ändert Name, Symbol und Multiplikator. Neue Ware: Klicke ein Item in deinem Inventar an. Jede Änderung lässt sich zurücknehmen.

Die Kategorien für Sticker, Kits, Booster und Verkauf sind Knöpfe: Linksklick öffnet den Inhalt (Pakete, Kits, Preise), Rechtsklick den Knopf selbst: Name, Symbol, an/aus.

1. Öffne `shops/server-shops.yml`, suche den Shop und trage deine Karten bei `maps:` ein.
2. Der Kaufpreis wird berechnet: Preis aus `shops/prices.yml` × `markup`. Mit `markup: 5` ist Kaufen fünfmal teurer als Verkaufen.
3. Anderer Preis für einen Gegenstand? In `prices` der Kategorie eintragen, in Münzen oder Rubinen. `0` nimmt ihn aus dem Verkauf.
4. `/ibe reload` und `/shop` eingeben.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
shops:
  survival:
    maps: [survival]        # DEINE Karten
    markup: 5               # Kaufen 5-mal teurer als Verkaufen
    categories:
      ores:
        slot: 5
        icon: DIAMOND
        name: "&bOres"
        auto: ores          # das Plugin sammelt Erze und Barren selbst
        prices:
          DIAMOND: 400                             # eigener Preis
          ELYTRA: {buy: 500, currency: rubies}     # für Rubine
          TNT: 0                                   # nicht zu kaufen
```

Im Fenster kauft die linke Taste, die rechte verkauft ein Stück, Shift + rechts alles. Verzauberte Waffen und Rüstung, Bücher, Tränke, Spawner und 3×3-Werkzeuge stehen unter `items`: für alles gibt es ein fertiges Beispiel. Ein gekaufter Spawner merkt sich seinen Mob und lässt sich mit Behutsamkeit abbauen.

**Preis `0` und `remove`.** Mit Preis `0` kann man den Gegenstand nicht kaufen, aber dort weiterhin verkaufen; eine rote Zeile sagt „Hier nicht zu kaufen, nur Ankauf von dir“. Soll er ganz aus der Kategorie verschwinden, schreibe `remove: [ELYTRA]` hinein. So gibt es die Elytra auf Survival nur in der Ausrüstung: die einfache für Münzen, die verzauberten für Rubine.

`guard: 1.4` schützt vor „gekauft und teurer verkauft“: Der Kaufpreis liegt nie unter dem, was der Server gerade zahlt, mit allen Boostern und Events.

<p align="center"><a href="images/gallery/1.5.4-shop.png"><img src="images/gallery/1.5.4-shop.png" alt="Shop nach Kategorien: Survival, Anarchy, Blöcke, Preise, Spawner" width="800"></a><br><sub>Shop nach Kategorien: Survival, Anarchy, Blöcke, Preise, Spawner</sub></p>

<p align="center"><a href="images/gallery/1.5.4-shop-sections.png"><img src="images/gallery/1.5.4-shop-sections.png" alt="Ausrüstung: Rüstung, Waffen, Werkzeuge, Kampf, Tränke, Bücher" width="800"></a><br><sub>Ausrüstung: Rüstung, Waffen, Werkzeuge, Kampf, Tränke, Bücher</sub></p>

<a id="big-tools"></a>
### 3×3-Werkzeuge

Eine Spitzhacke oder Schaufel, die mit einem Schlag einen Würfel 3×3×3 abbaut, 27 Blöcke: 3 hoch, 3 breit, 3 tief. Im Anarchie-Shop zu kaufen oder selbst vergeben:

```
/ibtool give Steve drill
```

Grundstücke sind sicher: Jeder der 27 Blöcke wird ganz normal vom Spieler abgebaut, WorldGuard, Schutzblöcke und andere Plugins entscheiden also für jeden Block. Truhen, Spawner, Schilder und Clan-Herzen brechen nie. In Mine und Sägewerk bricht ein Block, mit Shift ebenso. Jobs zahlen für einen Block, nicht für alle 27. Wo es wirkt: `maps` und `disabled-maps` in `game/big-tools.yml`.

<p align="center"><a href="images/gallery/1.5.4-big-tools.png"><img src="images/gallery/1.5.4-big-tools.png" alt="3×3-Werkzeuge" width="800"></a><br><sub>3×3-Werkzeuge</sub></p>

<a id="multi-tools"></a>
#### Multiwerkzeuge (1.6.2)

Spitzhacke, Schaufel, Axt und Hacke in einem Gegenstand: **Shift + Rechtsklick** macht daraus das nächste, Verzauberungen und Haltbarkeit bleiben. Effizienz X, Haltbarkeit V, Glück III. Es gibt zwei: das normale und das 3×3. Im Shop wechselt das Bild jede Sekunde.

<p align="center"><a href="images/gallery/1.6.2-multi-tool.png"><img src="images/gallery/1.6.2-multi-tool.png" alt="Das 3×3-Multiwerkzeug: vier Werkzeuge in einem" width="640"></a><br><sub>Das 3×3-Multiwerkzeug: vier Werkzeuge in einem</sub></p>

```
/ibtool give Steve multi
/ibtool give Steve multi-3x3
```

Zu kaufen im Anarchy-Shop bei der Ausrüstung unter den Werkzeugen und bei den 3×3-Werkzeugen. Preise in `shops/server-shops.yml`, Verzauberungen und die Werkzeugliste (`modes`) in `game/big-tools.yml`. Beim Update kommen sie von selbst dazu; von dir geänderte Shopzeilen bleiben.

<a id="special-goods"></a>
### Runen, Totems und besondere Waren (1.6.2)

Im Anarchy-Shop hat die Ausrüstung nach den Waffen zwei neue Reiter, und bei der Rüstung gibt es vier unzerstörbare Schilde.

<p align="center"><a href="images/gallery/1.6.2-shop-gear.png"><img src="images/gallery/1.6.2-shop-gear.png" alt="Ausrüstung im Anarchie-Shop: Schilde, Runen und Totems, besondere Waren" width="800"></a><br><sub>Ausrüstung im Anarchie-Shop: Schilde, Runen und Totems, besondere Waren</sub></p>

**Runen, Totems und Schilde** wirken, solange sie in der Zweithand sind; was sie geben, steht in der Spielsprache des Spielers darauf. Ein Totem rettet weiterhin einmal vor dem Tod und ist dann verbraucht.

| Name | Was es gibt | Rubine |
|---|---|---|
| Rune der Stärke | +30% Schaden, −30% Tempo | 139 |
| Rune des Widerstands | +1 Rückstoßresistenz, +10% Tempo, +10% Schaden, −4 Leben | 179 |
| Rune des Tempos | +6 Leben, +20% Tempo, +20% Angriffstempo, −15% Schaden | 79 |
| Rune der Absorption | −50% Leben, +20% Tempo, +50% Schaden | 479 |
| Himmlische Rune | +4 Leben, +120% Angriffstempo | 479 |
| Ergänzende Rune | +20 Leben, +20% Schaden | 479 |
| Rune des Glücks | +1 Glück, +2 Leben | 199 |
| Totem - starke Gesundheit I | +4 Leben | 49 |
| Totem - starke Gesundheit II | +20 Leben | 119 |
| Totem - Stärke | +4 Schaden, −4 Leben | 79 |
| Totem - Festigung | +10% Tempo, +4 Rüstung, +4 Rüstungshärte | 99 |
| Totem - Tempo | +6 Leben, +20% Tempo, +20% Angriffstempo, −15% Schaden | 99 |
| Totem - Kraftprotz | +30% Schaden, −30% Tempo | 119 |
| Totem - Gleichgewicht | +4 Leben, +8% Tempo, +8% Schaden | 119 |
| Unzerstörbarer Schild | — | 79 |
| Unzerstörbarer Schild - starke Gesundheit | +10 Leben | 179 |
| Unzerstörbarer Schild - Stärke | +20% Schaden | 239 |
| Unzerstörbarer Schild - Jäger | +10% Tempo, +10% Angriffstempo, −2 Rüstung | 199 |

**Besonderes**: unzerstörbare Netheritrüstung und Elytren, die Rüstung des Wanderers, göttliche Werkzeuge, die 3×3×3 abbauen, das Farmschwert, der Splitter des Bohrers (gräbt aus der Zweithand doppelt so schnell), Bogen, Armbrust, Dreizack, Speer (auf Versionen mit Speeren) und selbstzündendes TNT. Das starke TNT zerstört Obsidian mit einer Chance von 10%. Schutzgebiete bleiben sicher: Wo TNT verboten ist, lässt es sich nicht setzen und zerstört nichts.

```
/ibtool give Steve god-pickaxe
```

**Eigener Gegenstand mit Eigenschaften** in `shops/server-shops.yml`: wo er wirkt (`offhand`, `hand`, `head`, `chest`, `legs`, `feet`), was und wie viel.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
my-rune: {item: AMETHYST_SHARD, item-name: "&eMy rune", attributes: ["offhand attack_damage +10%", "offhand max_health +4"], shine: true, max-stack: 1, price: 100, currency: rubies}
```

<a id="power-blocks"></a>
### Verbesserte Blöcke (1.6.2)

Im Anarchy-Shop, Kategorie „Verbesserte Blöcke“. Setze den Block und benutze ihn wie einen normalen; mit der Spitzhacke abgebaut, fällt er mit denselben Eigenschaften heraus. Eine Explosion wirft ihn ganz heraus, mit allem darin.

<p align="center"><a href="images/gallery/1.6.2-power-blocks.png"><img src="images/gallery/1.6.2-power-blocks.png" alt="Verbesserte Blöcke: die Kategorie im Shop, der Chunk-Lader und der Superofen" width="800"></a><br><sub>Verbesserte Blöcke: die Kategorie im Shop, der Chunk-Lader und der Superofen</sub></p>

| Block | Was er tut | Rubine |
|---|---|---|
| Effizienter Ofen | Arbeitet 3 mal schneller als ein normaler Ofen! | 12 |
| Glücksofen | Schmilzt 2 mal so viel, wie du hineinlegst (32 Erz = 64 Barren) | 29 |
| Sparofen | Der Brennstoff reicht 3 mal länger als im normalen Ofen | 9 |
| Kombi-Ofen | Kann alles, was 2 Öfen können: Effizient + Glück | 39 |
| Superofen | Kann alles, was alle 3 Öfen können: Effizient + Glück + Sparsam | 44 |
| Effizienter Braustand | Arbeitet 3 mal schneller als ein normaler Braustand! | 13 |
| Sparsamer Braustand | Braucht 3 mal weniger Brennstoff als ein normaler | 11 |
| Kombi-Braustand | Kann alles, was beide Braustände können: Effizient + Sparsam | 19 |
| Ewiger Amboss | Dieser Amboss geht beim Benutzen niemals kaputt | 9 |
| Chunk-Lader | Hält Chunks geladen, auch wenn du nicht in der Nähe bist! | 1299 |

**Der Chunk-Lader** hält 4 Chunks um sich herum geladen (insgesamt 81), auch nach einem Neustart: Trichter, Öfen und Redstone arbeiten weiter, wenn niemand in der Nähe ist. Klicke ihn einmal in 24 Stunden mit rechts an; eine Stunde vor dem Ende bekommt der Besitzer eine Nachricht. Ein Spieler darf 2 Lader haben, auf dem ganzen Server laufen 20: Viele Lader machen den Server langsamer. Pflanzen wachsen und Mobs erscheinen nur in der Nähe von Spielern, so funktioniert Minecraft.

Selbst ausgeben:

```
/ibtool give Steve super-furnace
/ibtool give Steve chunk-loader
```

Tempo, Glück, Brennstoff, Radius und Grenzen: `/ibe editor` → Seite 2 → „Verbesserte Blöcke“ oder `game/power-blocks.yml`. Nasse Schwämme vermehrt das Glück nicht (`no-luck`), sonst ließen sie sich endlos kopieren.

<a id="map-menus"></a>
### Kartenmenüs

Zwei fertige Menüs: Anarchie und Überleben. Jedes öffnet nur auf seinen Karten, sonst gar nicht: weder per Befehl noch per Gegenstand, Knopf oder Hologramm.

Deine Karten heißen anders (etwa `anarchy2` und ihr Ende)? Trage sie bei `maps:` der Menüdatei ein. Auf Karten ohne eigenes Menü öffnet der Gegenstand wie bisher das Hauptmenü.

```yaml
# plugins/IBEconomy/menus/anarchy.yml
maps: [anarchy]
hand-item: true
command: [anarchymenu, amenu]
```

**So kommt ein Spieler auf eine Karte.** Hub-Menü → ANARCHY → Serverwahl → „Anarchie 1“ → Anarchie-Hub, dort gilt schon das Anarchie-Menü. SURVIVAL genauso, aber direkt auf die Karte. „Zurück“ in der Wahl führt ins Hub-Menü. Die Fenster sind `menus/anarchy-servers.yml` und `menus/survival-servers.yml`: Der Knopf führt in die erste vorhandene Welt: `anarchy_hub`, `anarchy`, `anarchy1`; bei Überleben `survival`, `survival1`.

```yaml
# plugins/IBEconomy/menus/anarchy-servers.yml
  anarchy1:
    slot: 13
    name: "&c&l{t:srv-anarchy} 1"
    actions:
      any: ["[close]", "[action] world:anarchy_hub|anarchy|anarchy1"]
```

**Ein zweiter Server.** In derselben Datei steht ein fertiger Knopf `anarchy2` hinter `#`. `#` entfernen, Welt und Felder eintragen: zwei Knöpfe — 12 und 14, drei — 11, 13, 15. Die neue Karte auch in `maps:` von `menus/anarchy.yml` eintragen.

**Der RTP-Knopf** im Anarchie-Menü wirkt auch im Hub: `[action] rtp:anarchy_hub>anarchy` schickt aus der Welt `anarchy_hub` an einen zufälligen Ort in `anarchy`; auf der Karte selbst ist es ein normales `/rtp`. Andere Namen genauso: `Hub>Karte`, mehrere Paare mit Komma. Ein Plugin mit `/rtp` ist nötig: mit BetterRTP und CMI geht es direkt, sonst erst auf die Karte, dann `/rtp`. Eigene `Overrides` in BetterRTP haben Vorrang.

**Zurück.** „Zurück" führt in jedem Fenster dorthin, woher du kamst: Anarchie-Menü → Shop → Sticker → zurück in den Shop → zurück ins Menü. Der Gegenstand in der Hand und `/ibm` öffnen das Menü deiner Karte. Nicht gewünscht — `hand-item: false`. Die Admin-Knöpfe sieht nur, wer `ibeconomy.menu.admin` hat.

Einige Knöpfe führen Befehle anderer Plugins aus: `/rtp`, `/warp pvp`, `/warp mine`, `/warp forest`. Gibt es sie bei dir nicht, trage deinen in der Zeile `[player] …` ein oder lösche den Block.

**Hub und Spawn sind verschiedene Knöpfe.** „Hub" führt immer in den Server-Hub. „Spawn" führt `/spawn` aus (CMI, EssentialsX), also dorthin, wohin der Befehl von dieser Karte führt, etwa von der Anarchie-Karte in den Anarchie-Hub. Ohne `/spawn` geht es zum Spawnpunkt der Welt. Ein eigener Ort? Statt `[action] spawn` eintragen:

```yaml
# plugins/IBEconomy/menus/anarchy.yml → spawn
    actions:
      any: ["[close]", "[action] world:anarchy_hub 5"]   # 5 s
```

**Auktion und Spendenmarkt.** Beide Knöpfe stehen im Anarchie-Menü. Auf Survival ist der Spendenmarkt (Spieler verkaufen einander für Rubine) aus: Dort verdient man alles selbst. Beim Update gilt das auch, wenn die Liste das übliche `[hub]` war; eine eigene Liste bleibt, wir empfehlen, `survival` selbst einzutragen. Wo er aus ist, fehlt der Knopf auch in der Auktion. An oder aus je Karte — ihr Name in `config.yml`:

```yaml
# plugins/IBEconomy/shops/donation-market.yml
donation-market:
  disabled-maps: [hub, survival]
```

**Benenne die Hub-Knöpfe für deinen Server um.** VIRUS, OLD, PARTY GAMES, ANARCHY und SURVIVAL in `menus/hub.yml` sind unser Beispiel. Ändere `name` und die Welt in `world:`, lösche unnötige Blöcke, dann `/ibmenus reload`. So wird VIRUS zu deiner Creative-Karte:

```yaml
# plugins/IBEconomy/menus/hub.yml
  virus:
    slot: 20
    material: GRASS_BLOCK
    name: "&a&lCREATIVE"
    actions:
      any: ["[close]", "[action] world:creative"]
```

**Nach dem Update** werden alle mitgelieferten Menüs einmal erneuert, auch bearbeitete. Die alten Dateien liegen in `menus/before-1.5.4/`; Menüs mit eigenen Namen bleiben.

<p align="center"><a href="images/gallery/1.5.4-map-menus.png"><img src="images/gallery/1.5.4-map-menus.png" alt="Menüs von Hub, Anarchy und Survival, im Editor verziert. Das ist ein Beispiel: Farben, Rahmen und Knöpfe wählst du selbst" width="800"></a><br><sub>Menüs von Hub, Anarchy und Survival, im Editor verziert. Das ist ein Beispiel: Farben, Rahmen und Knöpfe wählst du selbst</sub></p>

<a id="ranks"></a>
### Ränge

> [!TIP]
> **Einfacher mit der Maus (1.5.7):** `/ibe editor` → „Aufgaben, Jobs, Belohnungen“ → Ränge. [Schritt für Schritt](#editor-rewards).

`/ranks` zeigt zehn fertige Ränge: VIP, VIP+, Premium, Deluxe, Legend, Ultra, Warden, Dragon, Thunder, ABSOLUTE. Der Spieler sieht Vorteile und Preis und kauft direkt im Menü. Vorhandene Ränge sind grün.

Ein Rang ist eine Gruppe in LuckPerms. Wer in der Gruppe ist, hat den Rang. Lege also zuerst die Gruppen an ([alle Befehle zum Einfügen](#tab-cmi-lp)). Der Kauf im Menü setzt den Spieler dann selbst für 30 Tage hinein. Von Hand geht es so:

```
/lp creategroup vip
/lp group vip setweight 30
/lp user Steve parent addtemp vip 30d
/lp user Steve parent add vip
/lp user Steve parent remove vip
```

Mehr Grundstücke und Auktionsplätze, weniger Auktionssteuer, Gehalt fürs Spielen, mehrere Jobs und der Schmiederabatt kommen aus `game/ranks.yml`, ohne Rechte. Jeder Rang enthält den vorigen. Eigene Extras schaltet die Zeile `flags` ein:

| `flags` | Was es gibt |
|---|---|
| `own-prefix` | eigenes Präfix vor dem Namen: `/ranks prefix &6König`. Schimpfwörter (Russisch, Englisch) gehen nicht durch, auch nicht mit ähnlichen Zeichen |
| `trail` | Partikelspur, Auswahl in `/ranks my` |
| `lightning` | harmloser Blitz beim Beitritt |
| `join-text` | eigene Beitrittsnachricht |
| `instant-home` | `/phome` sofort; nach einem Kampf erst nach 15 Sekunden |
| `free-stickers` | alle Sticker gratis |
| `kits-no-wait` | Kits stündlich statt alle zwei Tage |
| `auto-sell` | [Auto-Verkauf](#buyer) der Beute |

**Welcher Rang welches Extra hat.** legend — `auto-sell`, warden — `instant-home`, dragon — `trail`, thunder — `lightning`, `join-text`, `free-stickers`, absolute — `own-prefix`, `kits-no-wait`. Ein höherer Rang enthält die Extras der niedrigeren. Ohne Rang sieht man in `/ranks my` graue Knöpfe mit dem nötigen Rang. Nach 30 Tagen enden die Extras; Text, Präfix und Spur bleiben gespeichert. Der Blitz ist sofort an, abschaltbar in `/ranks my`.

**Wo der Spieler sie nutzt:**

- `/buyer auto` — `auto-sell`. Nach dem Kauf aus: Der Spieler öffnet es und wählt Kategorien
- `/phome` — `instant-home`
- `/ranks my` — `trail`, `lightning`, `join-text`, `own-prefix`
- `/stickers` — `free-stickers`

Diese Befehle stehen auch in der Beschreibung jedes Rangs in `/ranks`.

**Ein Extra zu einem anderen Rang verschieben.** Trage es in die Zeile `flags` des gewünschten Rangs ein und entferne es beim alten. Zum Beispiel die Partikelspur schon ab Premium:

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

Ein Extra lässt sich einzeln vergeben: `/lp user Steve permission set ibeconomy.rank.trail true`. Verkauf nur auf der Website: `price: 0`.

> [!WARNING]
> Gib Spielern nie `/give`, `/eco give`, Kreativmodus, `/more`, `/enchant`, `/fix`, WorldEdit oder das Recht `*`, auch nicht beim teuersten Rang: Das druckt Geld und zerstört die Wirtschaft.

<p align="center"><a href="images/gallery/1.5.4-privileges.png"><img src="images/gallery/1.5.4-privileges.png" alt="Ränge: was jeder bringt und kostet" width="800"></a><br><sub>Ränge: was jeder bringt und kostet</sub></p>

<a id="kits-window"></a>
### Kit-Fenster

`/ibkit` öffnet ein Fenster mit allen Kits: grün — nehmen, Uhr — warten, rot — Rang nötig. „Sucher“ ist für alle, alle zwei Tage; die übrigen gehören zu Rängen (`rank:` in `game/kits.yml`). `instant-price` verkauft ein Kit ohne Warten. `maps:` am Kit sagt, wo man es bekommt: eigene Karten eintragen.

<p align="center"><a href="images/gallery/1.5.4-kits.png"><img src="images/gallery/1.5.4-kits.png" alt="Kits im Fenster" width="800"></a><br><sub>Kits im Fenster</sub></p>

<a id="stickers"></a>
### Sticker

Ein Sticker ist ein Wort hinter dem Namen: „Steve Drache“. Ein Paket wird einmal gekauft, danach trägt man jeden Sticker daraus. Die Farbe zeigt die Seltenheit. Damit er in Chat und TAB erscheint, [Platzhalter einfügen](#tab-cmi-lp). Paket verschenken:

```
/stickers give Steve heroes
/stickers give Steve all
```

**Eigene Sticker mit der Maus (1.6.0).** `/ibe editor` → Seite 2 → „Sticker“.

1. „Neues Paket“ → Namen schreiben. Das ist deine Kategorie mit eigener Farbe, eigenem Symbol, Preis und Währung.
2. Paket öffnen → „Sticker dieses Pakets“ → „Sticker hinzufügen“ → Wort schreiben → eine von 16 Farben oder eine eigene wählen.
3. Ein Klick auf deinen Sticker ändert Text und Farbe, Shift+Rechtsklick löscht ihn. Eigene Sticker passen auch in die fertigen Pakete.

Pakete und Sticker des Plugins lassen sich nicht löschen, ein Paket lässt sich ausschalten. Ein leeres Paket sehen Spieler nicht. Deine Sticker sehen alle so, wie du sie geschrieben hast, ohne Übersetzung.

<p align="center"><a href="images/gallery/1.5.4-perks-stickers.png"><img src="images/gallery/1.5.4-perks-stickers.png" alt="Meine Extras, Sticker und wie einer im Chat aussieht" width="800"></a><br><sub>Meine Extras, Sticker und wie einer im Chat aussieht</sub></p>

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#stickers).

<a id="sawmill"></a>
### Mine und Sägewerk

**Mine aus fertiger Mischung**

1. `/ibmine wand` gibt die [goldene Axt des Plugins](#golden-axe) (eine normale geht nicht). Linksklick — erste Ecke, Rechtsklick — zweite.
2. `/ibmine create mine1 rich` füllt den Platz. Alle 15 Minuten wird neu gefüllt, Spieler darin werden nach oben gesetzt.
3. Alle 250 Blöcke gibt es einen Bonus, das Level erhöht ihn. Eigene Mischung: `mine-presets` in `game/zones.yml`.

```
/ibmine wand
/ibmine create mine1 rich
```

| Mischung | Inhalt |
|---|---|
| `starter` | für Anfänger: Stein, Kohle, Kupfer, Eisen, etwas Lapis |
| `rich` | Tiefenschiefer, Erze und seltene Gold-, Smaragd- und Diamantblöcke |
| `nether` | Netherrack, Quarz, Gold, seltener antiker Schrott |
| `gems` | Amethyst, Lapis, Redstone, Diamanten, Smaragde: gut für einen Rang |

**Ein Sägewerk**

1. Stelle Bäume auf: normale, große oder eigene. Blätter sind nur Zierde.
2. Wähle den Platz mit derselben goldenen Axt, mit Luft über den höchsten Blättern.
3. `/ibmine create forest1 forest`: Das Plugin findet die Bäume selbst und nennt die Zahl. Bäume geändert — `/ibmine trees forest1`.

```
/ibmine create forest1 forest
/ibmine trees forest1
/ibmine delete forest1
/ibtrader create buyer1 resource-buyer
```

Ein Baum fällt nach fünf Axthieben und wächst sofort nach. Nur der Spieler sieht das, die Welt bleibt unverändert, auch nach einem Absturz fehlt nichts. Statt Stämmen gibt es Geld, jeder 12. Baum zahlt einen Bonus. Eine Wartezeit gibt es nicht; wer eine will: `forest.tree-rest-seconds` in `game/zones.yml` (z. B. 20). Sonst lässt sich dort nichts abbauen; ein Admin ändert den Platz im Kreativmodus.

**Die Seitenleiste darin**

`board.mode: own` (Standard) — unser Plugin zeichnet sie. TAB blendet seine solange aus und danach wieder ein. Nichts einzustellen.

`board.mode: placeholders` — TAB zeichnet sie. Setze dieses Scoreboard ÜBER dein normales, TAB zeigt das erste passende; für die Mine ebenso mit `=mine`:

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

<p align="center"><a href="images/gallery/1.5.4-mine-sawmill.png"><img src="images/gallery/1.5.4-mine-sawmill.png" alt="Mine und Sägewerk: Anzeigetafel, Schläge am Baum, Lohn" width="800"></a><br><sub>Mine und Sägewerk: Anzeigetafel, Schläge am Baum, Lohn</sub></p>

<a id="buyer"></a>
### Händler

`/buyer` öffnet den Händler. „Sachen einlegen“ ist ein Fenster wie eine Truhe: Sachen in beliebige Felder legen, der grüne Knopf zeigt Summe und Abgelehntes. Drücken — Geld da. Nicht Verkauftes kommt zurück: beim Schließen, Tod, Verlassen und Serverstopp.

Preise und Tageslimit wie bei `/sell`: `shops/prices.yml` und `sell.daily-limit` in `shops/sell.yml`. Linksklick auf eine Kategorie zeigt die Preisliste, Rechtsklick erhöht die Preise: je Level +3 %, bis 10 Level, je Karte getrennt.

`upgrades.owner: clan` macht das Upgrade für den ganzen Clan gemeinsam. Den Prozentsatz nicht stark erhöhen: Der Shop verkauft fünfmal teurer, und Booster kommen dazu.

Der Auto-Verkauf nimmt alle 15 Sekunden die Beute gewählter Kategorien aus dem Inventar. Schnellleiste, benannte und verzauberte Sachen bleiben. Er braucht das Extra `auto-sell` und wirkt nur auf Karten aus `auto-sell.maps` (Standard: Überleben).

**So schaltet ein Spieler den Auto-Verkauf ein.** `/buyer` → „Auto-Verkauf“ (oder direkt `/buyer auto`) → Kategorien anklicken. Jede wird einzeln geschaltet: Sind Erze an, werden Erze von selbst verkauft, Holz und Fisch bleiben im Inventar. Aktive leuchten, ein zweiter Klick schaltet aus. Jeder hat seine eigene Auswahl, sie bleibt gespeichert.

Baublöcke und „Sonstiges“ werden nicht automatisch verkauft, damit niemand versehentlich Baumaterial verliert. Ist das Tageslimit erreicht, wartet der Auto-Verkauf bis zum nächsten Tag. **Einstellung in `shops/buyer.yml`:**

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

**Ein Dorfbewohner an Mine oder Sägewerk.** Stell dich an den Platz und gib den ersten Befehl ein. Ein Klick öffnet sofort das Verkaufsfenster: Sachen hineinziehen, der Preis wird jedes Mal neu berechnet. Der grüne Knopf verkauft den Inhalt des Fensters, der Smaragdknopf „Alles aus dem Inventar verkaufen" alles mit Preis, auch ohne etwas hineinzulegen. Verzaubertes und Benanntes bleibt.

Soll er das volle Menü mit Kategorien und Stufen öffnen wie `/buyer`? Der zweite Befehl. Zurück zum Fenster — der dritte.

```
/ibtrader create buyer1 resource-buyer
/ibtrader set buyer1 action buyer
/ibtrader set buyer1 action buyer:put
```

<p align="center"><a href="images/gallery/1.5.4-buyer.png"><img src="images/gallery/1.5.4-buyer.png" alt="Der Aufkäufer: Kategorien, Upgrades, Verkaufsfenster" width="800"></a><br><sub>Der Aufkäufer: Kategorien, Upgrades, Verkaufsfenster</sub></p>

<p align="center"><a href="images/gallery/1.5.4-villagers.png"><img src="images/gallery/1.5.4-villagers.png" alt="Fertige Dorfbewohner: Aufkäufer, Barkeeper, Vorarbeiter, Lagerist" width="800"></a><br><sub>Fertige Dorfbewohner: Aufkäufer, Barkeeper, Vorarbeiter, Lagerist</sub></p>

<a id="personal-storage"></a>
### Persönliches Lager

`/storage` ist eine persönliche Truhe, die immer dabei ist: 45 Felder je Seite, je Karte eigene. Weitere Seiten kauft man im Fenster. Die Sachen liegen in der Datenbank und überstehen den Tod. Preise in `pages`:

```yaml
# plugins/IBEconomy/shops/storage.yml
pages:
  - {price: 0}                        # erste Seite gratis
  - {price: 5000}                     # zweite für Münzen
  - {price: 120, currency: rubies}    # dritte für Rubine
```

Lösche nie die Zeile einer gekauften Seite: Die Spieler sehen ihre Sachen erst wieder, wenn sie zurück ist (verloren geht nichts). `gift-pages` schenkt Rängen Seiten. `clear-on-wipe: true` leert die Lager einer Karte beim Wipe.

**Wo es nicht geht.** `disabled-maps: [hub, lobby, spawn, anarchy]`: Standardmäßig gibt es im Hub und auf Anarchy kein Lager — dort soll Beute in Raids riskiert und nicht sicher versteckt werden. Doch auf Anarchy? `anarchy` entfernen und `/ibe reload`.

> [!TIP]
> **Wir empfehlen, Shulker zu verbieten.** Standardmäßig lässt sich alles lagern, auch Shulker samt Inhalt. Eine Seite hat 45 Felder, mit Shulkern passen aber 45 × 27 = 1215 Stapel hinein, sodass kaum jemand weitere Seiten kauft. Öffne `plugins/IBEconomy/shops/storage.yml`, suche gegen Ende die Zeile `blocked: []` und **ersetze** sie (keine zweite hinzufügen):
>
> ```yaml
> blocked: ["*SHULKER_BOX"]
> ```
>
> Danach `/ibe reload`. Bereits gelagerte Shulker verschwinden nicht: Man kann sie herausnehmen, aber nicht zurücklegen. `*` steht für beliebige Buchstaben, also alle Farben; weitere Gegenstände kommen mit Komma in dieselbe Liste, z. B. `"SPAWNER"`. Gibt es bei dir Wipes, setze in derselben Datei `clear-on-wipe: true`, sonst wandern gelagerte Dinge in die neue Saison.

<a id="smith"></a>
### Schmied

`/smith` repariert den Gegenstand in der Hand oder alles und verzaubert: Klick — ein Level, Shift + Klick — höchstes Level. Der Reparaturpreis hängt von Material und Abnutzung ab, der Zauberpreis vom Level. Preise in `shops/smith.yml`; `0` — nicht verkauft. Rangrabatt: `smith-discount` in `game/ranks.yml`.

Seit 1.5.5 gibt es den Schmied-Knopf in den Menüs von Anarchy und Survival. Auch ein Dorfbewohner ist möglich: `/ibtrader create smith1 enchanter-smith`. Nicht mit der Vorlage `blacksmith` verwechseln: Das ist ein normaler Händler für Werkzeuge und Rüstung.

<p align="center"><img src="images/gallery/1.5.5-smith.png" alt="Der Schmied: einen Gegenstand reparieren, alles reparieren, Verzauberungen" width="480"><br><sub>Der Schmied: einen Gegenstand reparieren, alles reparieren, Verzauberungen</sub></p>

<a id="drinks"></a>
### Getränke

`/drinks`: zahlen und sofort den Effekt bekommen. Kein Gegenstand, also nichts zu kopieren oder weiterzuverkaufen. Dasselbe Getränk verlängert die Zeit, höchstens drei Portionen. Eigenes Getränk: Block in `shops/drinks.yml` kopieren, Zeile `"effekt;level;sekunden"`. Vapes sind enthalten, aber aus (`vapes: enabled: false`); mit Kindern auf dem Server so lassen.

Vapes (1.6.0): Schalten Sie «Vapes werden verkauft» ein (`/ibe editor` → Seite 2 → «Getränke» → Vapes), dann bekommt der `/shop` auf Survival die Kategorie «Vapes» mit fünf Sorten: Minze (Tempo), Mango (Sprungkraft, Nachtsicht), Beere (Eile), Eis (Feuerschutz, Wasseratmung), Kirsche (Regeneration, Resistenz). Rechtsklick ist ein Zug, 20 pro Stück (`puffs`). Effekte, Namen und Züge ändern Sie dort, Preise in `/ibe editor` → Seite 2 → «Map-Shops». `in-drinks: true` zeigt sie auch in `/drinks`.

> [!IMPORTANT]
> **Vapes sind standardmäßig ausgeschaltet.** Sie sind nur für Server mit erwachsenen Spielern (18+). Spielen bei Ihnen Kinder, lassen Sie sie aus.

<p align="center"><a href="images/gallery/1.6.0-vapes.png"><img src="images/gallery/1.6.0-vapes.png" alt="Vapes: die Kategorie im Survival-Shop, der Schalter und das Menü /drinks. Anfangs aus" width="700"></a><br><sub>Vapes: die Kategorie im Survival-Shop, der Schalter und das Menü /drinks. Anfangs aus</sub></p>

<a id="announce"></a>
### Bezahlte Anzeigen

Der Spieler schreibt den Text, sieht die Vorschau und drückt „Senden“; erst dann wird bezahlt. Schimpfwörter, Links und Serveradressen gehen nicht durch. Ein Spieler alle 10 Minuten, zwei Anzeigen mindestens eine Minute auseinander. Alles in `shops/announce.yml`.

```
/announce Selling diamonds, /ah
```

<a id="tops-window"></a>
### Bestenlisten-Fenster

Geld, Verdienst, Kills, Spielzeit und Clans in einem Fenster. Die Uhr wechselt den Zeitraum (heute, Woche, seit dem Wipe, gesamt), die Karte die Map, unten stehen der eigene Platz und der Abstand zum nächsten. Direkt: `/tops kills week`. Hubs blendet `skip-maps` aus.

<a id="win-screen"></a>
### Gewinnanzeige

Große Schrift in der Bildschirmmitte in der Sprache des Spielers: Kistenpreis, Casino, Lotterie, großer Verkauf, Tagesbelohnung, Erfolg, Platz in der Bestenliste. Jede Stelle ist einzeln einstellbar: ab welcher Summe, Text, Farbe, Ton, Sekunden und ob auch im Chat.

```yaml
# plugins/IBEconomy/game/win-screen.yml
places:
  casino:
    enabled: true
    min-amount: 1000          # erst ab 1000
    title: "&a&lYOU WON"      # eigener Text und Farbe
    subtitle: "&e+%prize%"
    chat: false               # dann keine Chatnachricht
```

<a id="quest-npcs"></a>
### Auftraggeber

Bergmann, Förster, Bäuerin, Fischer und Jäger bitten täglich um Sachen, zahlen und fassen Vertrauen. Fünf Stufen: mehr Lohn, bessere Aufträge und je Stufe ein Geschenk. Stell dich hin und setze sie:

```
/ibtrader create ivan quest-miner
/ibtrader create efim quest-forester
/ibtrader create marfa quest-farmer
/ibtrader create nazar quest-fisher
/ibtrader create zahar quest-hunter
```

Auch ohne Dorfbewohner: `/helpers`, `/helpers miner`, Aktion `helper:miner`. Lohn = `/sell`-Preis × `pay-factor` (1.6); nicht über 3, sonst lohnt der Kauf im Shop. Benannte oder verzauberte Sachen werden nicht genommen. Eigener: Block in `npcs` kopieren, `/ibtrader create petr villager`, dann `/ibtrader set petr action helper:dein_block`.

Die Dorfbewohner arbeiten auf Survival und Anarchy, das Vertrauen gilt je Karte. Im Hub sind sie aus (`disabled-maps: [hub, lobby, spawn]`), damit der Lohn nicht auf dem Hub-Konto landet. Gute Orte: der Spawn der Karte oder neben der Mine, zusammen mit dem Aufkäufer.

<p align="center"><a href="images/gallery/1.5.4-quest-drinks.png"><img src="images/gallery/1.5.4-quest-drinks.png" alt="Ein Quest-Dorfbewohner, Getränke mit Effekten und der Schmied" width="800"></a><br><sub>Ein Quest-Dorfbewohner, Getränke mit Effekten und der Schmied</sub></p>

<a id="clan-extras"></a>
### Clan: Kit, Regeln, Stummschalten

- `/clan kit` — ein Kit je Mitglied und Tag auf jeder Karte; das Clan-Level bestimmt den Inhalt (`kit` in `clans/clans.yml`). Neulinge warten 24 Stunden. Was jedes Level gibt, zeigt `/clan` → „Clan-Level"; bis Level 2 ist der Kit-Knopf grau.
- `/clan rules <text>` — Clan-Regeln, Zeilen mit `;` getrennt. Neulinge sehen sie sofort, `/clan rules` zeigt sie erneut, `/clan rules -` löscht.
- `/clan mute <player> [minutes]` · `/clan unmute <player>` — der Spieler kann nicht im Clan-Chat schreiben. Für alle, die kicken dürfen; auch als Knopf im Mitgliederfenster.

<a id="sale-history"></a>
### Ganzes Inventar und Verkaufsverlauf

- `/ah sellinv <price>` — jeder Stapel wird ein eigenes Angebot zu diesem Preis. Die Schnellleiste bleibt, mit `all` am Ende wird auch sie verkauft. Auch auf dem Rubinmarkt: `/dmarket sellinv 5`.
- `/ah sales` — die letzten 45 Geschäfte: was, Preis, an wen, Karte und Zeit. Auch als Knopf in „Meine Angebote“.

<a id="editor-154"></a>
### Der Editor: Händler, Kits, Kisten

`/ibe editor` → **Alle Händler**: alle aufgestellten Händler mit ihrem Ort. Öffne deinen und drücke „Händler löschen“ mit Shift: Er verschwindet samt Waren. Noch schneller: Händler ansehen, Shift+Rechtsklick. Die eingebauten Läden stehen in „Waren der Händler“ und lassen sich nicht löschen.

**Kits** tragen dieselben Namen wie in `/ibkit`; die graue Zeile ist der Name in `game/kits.yml`. Eingebaute Kits lassen sich abschalten, nicht löschen. „Preis: kostenlos" — einmal pro Wartezeit gratis; „Preis ohne Warten" — so viel kostet es früher.

**Wer ein Kit nehmen darf.** Der Knopf „Rang" ist eine LuckPerms-Gruppe: Spieler dieser oder einer höheren Gruppe erhalten es, kein extra Recht nötig. „Recht: -" ist normal: ein Zusatzrecht für eigene Kits. Alle Kits — `ibeconomy.kit.all`.

**Ein Kit als Kistenpreis.** Das ganze Kit, ohne Rang und Wartezeit. Die Standardkisten enthalten schon Kits und neue Ränge; das Update setzt sie auf jedem Server ein, die alte Datei: `backups/old-files/cases-templates.yml.before-1.5.4`; eigene Kisten bleiben. Selbst hinzufügen:

```
/ibcase addprize legendary epic 10 kit hero
```

<a id="server-site"></a>
### Die Website in Tooltips

Trage die Adresse einmal ein: Sie wird die erste graue Zeile aller Beschreibungen, eine Zeile der Seitenleiste in Mine und Sägewerk und der Link „Aufladen“, wenn Rubine fehlen. Leer — nirgends sichtbar. In einem eigenen Menü ausblenden: `site: false` in dessen Datei.

```yaml
# plugins/IBEconomy/config.yml
server-site: "shop.example.com"
site-show:
  menus: true
  zone-board: true
```

---

<a id="tab-cmi-lp"></a>
## 59. TAB, CMI und LuckPerms: was wohin gehört

PlaceholderAPI muss installiert sein. Vor dem Ändern eine Kopie der Datei machen.

**TAB: Rang vor dem Namen, Sticker dahinter.** `plugins/TAB/groups.yml`

```yaml
_DEFAULT_:
  tabprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  tagprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  customtabname: "%player%"
  tabsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
  tagsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
```

Was ist was: `%ibeco_prefix%` — das eigene Präfix des Spielers (aus `/ranks my`), `%ibeco_clan_tag_%` — das Clan-Tag, `%luckperms-prefix%` — das Rang-Präfix aus LuckPerms, `%rel_ibeco_sticker%` — der Sticker in der Sprache des Betrachters. Was der Spieler nicht hat, wird nicht angezeigt, ohne überflüssiges Leerzeichen. Keine Leerzeichen dazwischen setzen, sie sind schon enthalten. Danach `/tab reload`. Ergebnis: `[Max] [WOLF] [Dragon] Steve`.

**Die Reihenfolge in der TAB-Liste** steht extra in `plugins/TAB/config.yml`. Eine Gruppe, die dort fehlt, landet ganz am Ende. Gruppen von oben nach unten eintragen, dann `/tab reload`:

```yaml
  sorting-types:
    - "GROUPS:owner,admin,builder,absolute,thunder,dragon,warden,ultra,legend,deluxe,premium,vipplus,vip,default"
    - "PLACEHOLDER_A_TO_Z:%player%"
```

**Der CMI-Chat.** `plugins/CMI/Settings/Chat.yml`

```yaml
  GeneralFormat: '%ibeco_prefix%%ibeco_clan_tag_%{prefix}{displayName}%ibeco_sticker%&7: &r{message}'
  GroupFormat:
    '1': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&f: &r{message}'
    '2': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&7: &r{message}'
    '3': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&8: &r{message}'
```

`GroupFormat` gilt für Spieler mit dem Recht `cmi.chatgroup.1`, `.2`, `.3`. Vergisst man es, fehlen ihnen im Chat Präfix und Sticker. Danach `/cmi reload`. `%rel_…%` geht nicht im Chat, nur in TAB. Zeichnet ein anderes Plugin den Chat (etwa LPC), gehören die Platzhalter in dessen Format, nicht in CMI.

**Prüfen:** `/papi parse me %ibeco_prefix%` zeigt das eigene Präfix, `/papi parse me %luckperms_prefix%` das aus LuckPerms.

**Andere Variante: der Rangname in der Sprache jedes Spielers.** `%rel_ibeco_rank_prefix%` in TAB und `%ibeco_rank_prefix%` im Chat zeigen das eigene Präfix und ohne dieses den übersetzten Rangnamen (ohne Klammern). Dann den zehn Gruppen kein LuckPerms-Präfix geben, sonst steht der Rang doppelt da: `Drache[Dragon]`.

**LuckPerms: die zehn Ränge, fertig für die Konsole.**

In der Konsole ohne Schrägstrich. Die Befehle (`/hat`, `/fly`, Homes) kommen von CMI; bei EssentialsX heißen die Rechte anders (`essentials.hat`, `essentials.fly`), die Gruppen bleiben gleich.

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

**Das Gewicht (`setweight`)** sagt, welche Gruppe höher steht. Hat ein Spieler mehrere Gruppen, gilt das Präfix der Gruppe mit dem größeren Gewicht. Ohne Gewicht liegen neue Gruppen in `/lp editor` ganz unten, unter `default`. Die Zahl nach `setprefix` ist die Priorität des Präfixes, am besten gleich dem Gewicht. Das Team gehört über die Ränge, zum Beispiel: builder 78, admin 80, owner 99.

| Gruppe | vip | vipplus | premium | deluxe | legend | ultra | warden | dragon | thunder | absolute |
|---|---|---|---|---|---|---|---|---|---|---|
| Gewicht | 30 | 35 | 40 | 45 | 50 | 55 | 60 | 65 | 70 | 75 |

Gibt es die Gruppen schon? Nur die Zeilen `setweight` und `setprefix` nehmen und vorher das alte Präfix der Gruppe löschen, zwei Präfixe stören sich. Stehen im Chat die Zeichen `&#ff2d55` statt einer Farbe, kennt dein Chat solche Farben nicht: `&4` schreiben.

Unsicher bei einem Recht deiner CMI-Version? Im Spiel: `/cmi checkperm hat`. Grundstücke, Angebote, Gehalt, Jobs und Rabatte brauchen keine Befehle: Das Plugin nimmt sie anhand der Gruppe aus `game/ranks.yml`.

> [!WARNING]
> `/fly` nur auf Überleben erlauben, sonst verliert Anarchie ihren Sinn. In LuckPerms geht das für eine Welt: `/lp group premium permission set cmi.command.fly true world=survival`. `survival` ist der Name deines Weltordners, trage deinen ein.

---

<a id="v154-lists"></a>
## 60. 1.5.4: alle Befehle, Rechte, Platzhalter, Aktionen und Dorfbewohner

**Befehle**

| | | |
|---|---|---|
| `/shop [category]` | Shop dieser Karte | `ibeconomy.shop.use` |
| `/ranks` · `/ranks my` · `/ranks prefix <text>` | Ränge; eigene Extras; eigenes Präfix | `ibeconomy.ranks` |
| `/ranks removeprefix\|removejoin <player>` | Präfix oder Beitrittsnachricht entfernen | `ibeconomy.ranks.admin` |
| `/ibkit` | Kit-Fenster | `ibeconomy.kit` |
| `/stickers` · `/stickers off` | Sticker; ablegen | `ibeconomy.stickers` |
| `/stickers give <player> <pack\|all>` | Paket verschenken | `ibeconomy.stickers.admin` |
| `/buyer [put\|auto\|category]` | Händler, Verkaufsfenster, Auto-Verkauf | `ibeconomy.buyer` |
| `/storage [page]` | persönliches Lager | `ibeconomy.storage` |
| `/smith` | Reparatur und Verzauberungen | `ibeconomy.smith` |
| `/drinks` | Getränke mit Effekten | `ibeconomy.drinks` |
| `/announce <text>` | bezahlte Anzeige | `ibeconomy.announce` |
| `/tops [kind] [period] [map]` | Bestenlisten | `ibeconomy.tops` |
| `/helpers [name]` | Auftraggeber | `ibeconomy.helpers` |
| `/ah sellinv <price> [all]` · `/ah sales` | ganzes Inventar; Verkaufsverlauf | `ibeconomy.auction` |
| `/clan kit\|rules\|mute\|unmute` | Kit, Regeln, Stummschalten | `ibeconomy.clan` |
| `/ibtool give <player> <tool>` | 3×3-Werkzeug geben | `ibeconomy.bigtools.admin` |
| `/ibmine create <name> starter\|rich\|nether\|gems\|forest` · `/ibmine trees <name>` | fertige Mine oder Sägewerk; Bäume neu suchen | `ibeconomy.mine.admin` |

**Weitere Rechte**

| | |
|---|---|
| `ibeconomy.kit.all` | alle Rang-Kits ohne Rang |
| `ibeconomy.announce.color` | Farben in Anzeigen |
| `ibeconomy.announce.bypass` | Anzeigen ohne Warten |
| `ibeconomy.rank.<flag>` | ein einzelnes Extra ohne Rang, z. B. `ibeconomy.rank.trail` |

**Platzhalter (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_rank%` · `%ibeco_rank_own%` · `%rel_ibeco_rank%` | Rang: Serversprache (Chat), Sprache des Spielers, des Betrachters (TAB) |
| `%ibeco_rank_id%` · `%ibeco_rank_stars%` | ID; Sterne |
| `%ibeco_prefix%` · `%ibeco_rank_prefix%` · `%rel_ibeco_rank_prefix%` | eigenes Präfix oder leer; eigenes Präfix, sonst Rang |
| `%ibeco_sticker%` · `%ibeco_sticker_own%` · `%ibeco_sticker_raw%` · `%rel_ibeco_sticker%` | Sticker; ohne — leer |
| `%ibeco_zone%` · `%ibeco_zone_name%` | `mine`, `forest` oder leer; Name des Platzes |
| `%ibeco_zone_level%` · `_bar` · `_percent` · `_xp` · `_need` | Level, Balken, Prozent, XP und Bedarf |
| `%ibeco_zone_income%` · `%ibeco_zone_today%` · `%ibeco_zone_bonus%` | Einnahmen dieses Besuchs, heute, bis zum Bonus (2/12) |
| `%ibeco_zone_reset%` · `%ibeco_zone_left%` | Mine: wann neu gefüllt, wie viel % übrig |
| `%ibeco_zone_forest_level%` · `%ibeco_zone_mine_level%` | Level des Spielers, überall |
| `%ibeco_zone_forest_percent%` · `_count%` · `_total%` (1.5.6) | Fortschritt zum nächsten Level, gefällte Bäume und Verdienst; für Minen `zone_mine_…`, abgebaute Blöcke. Überall |
| `%ibeco_buyer_today%` · `%ibeco_buyer_limit%` · `%ibeco_buyer_auto%` | heute verkauft, Limit, Auto-Verkauf an? |
| `%ibeco_buyer_level_<category>%` | Level einer Kategorie: ores, wood, farm, mobs, fish, blocks, other |
| `%ibeco_storage_pages%` · `%ibeco_storage_max%` | Seiten des Spielers auf dieser Karte; Höchstzahl |
| `%ibeco_npc_<name>_level%` · `_trust` · `_left` | Vertrauensstufe, Punkte, Aufträge heute: miner, forester, farmer, fisher, hunter |
| `%ibeco_path%` · `%ibeco_path_step%` (1.5.7) | Weg für Neue |
| `%ibeco_moveitems_left%` · `%ibeco_moveitems_price%` (1.5.8) | wie viele Umzüge heute übrig sind, `∞` — ohne Grenze; der gemeinsame Preis |
| `%ibeco_arena%` · `%ibeco_arena_name%` (1.6.0) | id der Arena des Spielers oder leer; ihr Name |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` (1.6.0) | Kämpfer in seiner Arena; in der Arena mit dieser id, geht von überall |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` (1.6.0) | für diesen Besuch: Kills, Tode, Serie, Verdienst |
| `%ibeco_arena_combat%` (1.6.0) | Zeile „im Kampf“ oder „Sie können gehen“ |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` (1.6.0) | Platz im Wochen-Top, Kills insgesamt, Führender und seine Kills |
| `%ibeco_arenakills_week%` (1.6.0) | eigene Kills in Arenen: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` (1.6.0) | Platz im Arena-Top |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` (1.6.0) | Kills in Duellen: `day`, `week`, `wipe`, `all`; Platz im Duell-Top |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` (1.6.0) | ob der Spieler im Kampf ist (`true`/`false`), wie viele Sekunden, mit wem |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` (1.6.0) | ob der Spieler im Duell ist, Gegner, seine Gesundheit, Einsatz, Zeit |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | Art des Duells und das Kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` (1.6.0) | gewonnene und verlorene Duelle |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` (1.6.0) | was jetzt läuft und wann das Nächste kommt; ebenso `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` (1.6.0) | Wettbewerb: Punkte, Platz, die ersten drei |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` (1.6.0) | Boss: Name, Gesundheit, volle Gesundheit, Ihr Schaden |
| `%ibeco_boss_tier%` (1.6.2) | Stufe des Bosses |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` (1.6.0) | die Besten nach Schaden |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` (1.6.0) | Kurier: Meter zum Empfänger, Zeit, Pakete heute noch |
| `%ibeco_jobs_count%` · `%ibeco_jobs_max%` · `%ibeco_jobs_level%` · `%ibeco_jobs_workers%` · `%ibeco_job_<job>_workers%` | Jobs des Spielers, erlaubt, Summe der Level, Arbeiter auf dem Server |
| `%ibeco_site%` | Adresse aus `server-site` |

**Aktionen für Knöpfe, Hologramme und Dorfbewohner**

In einer Menüdatei: `[action] buyer`. Hologramm-Knopf und Klick auf ein beliebiges Hologramm:

```
store · store:<category> · ranks · rankperks · kits · stickers · buyer · buyer:put · buyer:auto
storage · smith · drinks · tops · tops:kills:week · helper · helper:miner
rtp:anarchy_hub>anarchy · world:anarchy_hub|anarchy
```

```
/ibholo create shop1 button store
/ibholo set mytop click tops:kills:week
```

**Fertige Dorfbewohner**

```
/ibtrader create a1 resource-buyer
/ibtrader create a2 storekeeper
/ibtrader create a3 enchanter-smith
/ibtrader create a4 bartender
/ibtrader create a5 job-builder        (job-terraformer, job-weaponsmith, job-enchanter)
/ibtrader create a6 quest-miner        (quest-forester, quest-farmer, quest-fisher, quest-hunter)
```

<a id="newbie-path"></a>
## 61. Weg für Neue: `/path` (1.5.7)

Ein neuer Spieler kommt und weiß nicht, was er tun soll. Das Plugin führt ihn: Im Chat erscheinen ein Schritt, ein Hinweis und der Knopf **[Öffnen]**. Geschafft — Belohnung und der nächste Schritt. Am Ende ein großer Preis.

<p align="center"><a href="images/gallery/1.5.7-path.png"><img src="images/gallery/1.5.7-path.png" alt="/path: der Neulingspfad" width="480"></a><br><sub>/path: der Neulingspfad</sub></p>

**Wer ihn sieht.** Nur wer zum ersten Mal auf dem Server ist, und nur einmal. Alte Spieler sehen nichts, auch nach einem Wipe nicht. Du musst ihn niemandem einzeln geben: Kommt jemand Neues, beginnt der Weg von selbst.

| Server | Anfangs |
|---|---|
| 1.5.7 als erste Version installiert | An |
| Von einer älteren Version aktualisiert | Aus: Sieh dir die Schritte an und schalte ihn selbst ein |

**Einschalten und ausprobieren**

1. `/ibe editor` → „Aufgaben, Jobs, Belohnungen“ → „Weg für Neue“ → „Der Weg“.
2. „Selbst ausprobieren“ oder der Befehl `/path start`: Du wirst zum Neuling und siehst alles mit seinen Augen. Fertig — `/path stop`.
3. Einem alten Spieler geben: `/path start <Name>`.

**Wo er gilt.** Anarchie und Survival haben verschiedene Schritte, jede Karte zählt für sich. Im Hub gibt es keine Schritte: Dort liest der Neuling, auf welche Karten er gehen soll, und bekommt Knöpfe.

**Anarchie**

| | Schritt | Hinweis | Belohnung |
|---|---|---|---|
| 1 | Öffne das Menü | Dort ist alles: Geld, Shop, Jobs, Grundstücke. Rechtsklick mit der Uhr in Slot 9 oder der Knopf unten. | 100 |
| 2 | Hol dir ein Kit | Rüstung, Werkzeug und Essen umsonst. Kostenlose Kits sind im Fenster markiert. | 100 |
| 3 | Baue Erz ab: 15 | Für jedes Erz gibt es sofort Geld. Such die Mine oder grab nach unten. | 200 |
| 4 | Verdiene durch Verkauf: 300 | Nimm ein Item in die Hand und schreib /sell oder leg alles ins Verkaufsfenster. | 200 |
| 5 | Setze dein erstes Schutzgebiet | Kauf einen Schutzblock, stell dich dorthin, wo dein Haus stehen soll, und setze ihn. Andere können drinnen nichts abbauen, solange der Block steht. | 200 + ein Kistenschlüssel |
| 6 | Öffne eine Kiste | Für das Schutzgebiet hast du einen Schlüssel bekommen. Nutze ihn: Alles ist möglich! | 150 |
| 7 | Töte Mobs: 15 | Jeder feindliche Mob bringt Geld. Am einfachsten nachts, in der Rüstung aus deinem Kit. | 250 |
| 8 | Tritt einem Clan bei oder gründe einen | Zusammen ist es leichter: gemeinsame Basis, Lager und Kriege. Die Clanliste ist im Fenster. | 300 |
| 9 | Stell etwas in die Auktion | Nimm ein Item in die Hand und schreib /ah sell und einen Preis. Spieler zahlen mehr als der Shop! | 250 |
| | **Der große Preis** | | **2500 + ein Kistenschlüssel** |

**Survival**

| | Schritt | Hinweis | Belohnung |
|---|---|---|---|
| 1 | Öffne das Menü | Dort ist alles: Geld, Shop, Jobs, Grundstücke. Rechtsklick mit der Uhr in Slot 9 oder der Knopf unten. | 100 |
| 2 | Nimm einen Job an | Bergleute werden für Erz bezahlt, Bauern für die Ernte, Jäger für Mobs. Je höher das Level, desto mehr Geld. | 200 |
| 3 | Fälle Bäume im Sägewerk: 5 | Schlag ein paarmal mit der Axt auf den Stamm — der Baum fällt und du wirst bezahlt. Die Bäume wachsen nach. | 200 |
| 4 | Verdiene durch Verkauf: 500 | Nimm ein Item in die Hand und schreib /sell oder leg alles ins Verkaufsfenster. | 200 |
| 5 | Kauf etwas im Shop | Blöcke, Essen, Werkzeug — nach Kategorien. Klick auf ein Item und wähle die Menge. | 150 |
| 6 | Setze dein erstes Schutzgebiet | Kauf einen Schutzblock und setze ihn, wo dein Haus stehen soll. Er hält für immer: Drinnen baut niemand etwas ab. | 200 + ein Kistenschlüssel |
| 7 | Hol dir die tägliche Belohnung | Komm jeden Tag: Je länger die Serie, desto größer die Belohnung. | 100 |
| 8 | Hilf einem Dorfbewohner | Bring, was ein Dorfbewohner will: Er zahlt und vertraut dir mehr. Mehr Vertrauen, bessere Bezahlung. | 250 |
| 9 | Zahl Geld bei der Bank ein | Geld auf der Bank wächst von selbst und geht beim Tod nicht verloren. | 200 |
| 10 | Stell etwas in die Auktion | Nimm ein Item in die Hand und schreib /ah sell und einen Preis. Spieler zahlen mehr als der Shop! | 250 |
| | **Der große Preis** | | **2500 + ein Kistenschlüssel** |

**Schritte ändern.** „Weg für Neue“ → die Karte. Die Schritte laufen von oben nach unten: Shift+Klick schiebt einen hoch, Shift+Rechtsklick löscht, „Neu hinzufügen“ fügt einen hinzu. In der Karte des Schritts: „Name“, „Hinweis“, „Was zu tun ist“, „Wie viele“, „Was es öffnet“ und die Belohnung. „Allgemeine Einstellungen“ — der große Preis, die Karten und wohin der Knopf „Zu dieser Karte“ führt. „Ein Weg für eine weitere Karte“ macht einen Weg für jede andere Karte.

**Was ein Schritt sein kann** (und eine Aufgabe in `/quests`)

| Typ | Was zu tun ist |
|---|---|
| `sell-money` | Durch Verkauf verdienen |
| `sell-items` | Items verkaufen |
| `mine` | Erz abbauen |
| `kill` | Mobs töten |
| `chop` | Bäume im Sägewerk fällen |
| `auction-lot` | Ein Los einstellen |
| `auction-sell` | In der Auktion verkaufen |
| `auction-buy` | In der Auktion kaufen |
| `case-open` | Eine Kiste öffnen |
| `casino-play` | Im Casino spielen |
| `daily` | Tägliche Belohnung holen |
| `helper` | Aufgabe eines Dorfbewohners |
| `job-join` | Einen Job annehmen |
| `clan-join` | Clan beitreten oder gründen |
| `privat-place` | Schutzgebiet setzen |
| `shop-buy` | Im Shop oder beim Händler kaufen |
| `kit` | Ein Kit holen |
| `menu` | Das Menü öffnen |
| `bank` | Bei der Bank einzahlen |
| `pay` | Einem Spieler Geld senden |
| `order` | Kaufauftrag erstellen |
| `realty` | Haus kaufen oder mieten |
| `map-visit` | Eine Karte besuchen |

- Ist die Funktion eines Schritts aus (keine Auktion, kein Sägewerk, kein WorldGuard), wird er von selbst übersprungen.
- Was der Neuling schon vorher getan hat, zählt sofort, sobald der Schritt dran ist.
- Ein Schritt lässt sich überspringen: `/path` → Shift+Rechtsklick. Dann gibt es dafür keine Belohnung und am Ende keinen großen Preis. Verbieten: `allow-skip: false`.
- „Erinnern alle“: Der aktuelle Schritt wird im Chat wiederholt, 0 — nie.
- Platzhalter für TAB und Scoreboard: `%ibeco_path%` — der aktuelle Schritt, `%ibeco_path_step%` — `3/9`. Leer bei allen, die den Weg nicht gehen.
- **Der Knopf „Zu dieser Karte“** (1.5.8) bringt den Neuling auf die Karte dieses Wegs. Einzustellen ist nichts: Der Ort kommt von den Karten, die für den Weg gewählt sind, egal wie sie heißen.
  - Hat die Gruppe dieser Karte einen Hub oder eine Lobby (`hub`, `lobby` oder `spawn` im Weltnamen), landet der Spieler dort. Sonst in der normalen Welt der Karte: `anarchy: [Anarchy, Anarchy_Hub]` führt nach `Anarchy_Hub`, `survival: [survival1, survival1_nether]` nach `survival1`.
  - Aus dem gemeinsamen Hub geht es sofort. Von einer anderen Karte steht der Spieler 5 Sekunden still, damit niemand so aus einem Kampf flieht.
  - Lieber ein anderer Ort: der Weg → „Allgemeine Einstellungen“ → **Knopf „Zu dieser Karte“** → Welt aus der Liste wählen. „Von selbst“ stellt es zurück. Liegen die Karten auf einem anderen Server des Netzwerks, öffnet sich das Hub-Menü mit dem Knopf dieser Karte.
- Dasselbe in der Datei `game/newbie-path.yml`. Befehl `/path`, Recht `ibeconomy.path` (haben alle).

<a id="item-transfer"></a>
## 62. Items zwischen Anarchys umziehen: `/moveitems` (1.5.8)

Ein Server hat mehrere Anarchys, und ein Spieler will mit seinen Sachen auf eine andere. Er geht zum Dorfbewohner „Items umziehen“, wählt eine Anarchy, legt die Items in ein Fenster und zahlt Rubine. Die Items verlassen das Inventar und warten auf der anderen Anarchy in `/ibmail`. Ein Preis für den ganzen Umzug: ein Schwert oder 45 Stapel kosten gleich viel.

<p align="center"><a href="images/gallery/1.5.8-moving.png"><img src="images/gallery/1.5.8-moving.png" alt="Items umziehen: der Dorfbewohner, das Fenster mit Items und Preis, die Wahl der Anarchy" width="700"></a><br><sub>Items umziehen: der Dorfbewohner, das Fenster mit Items und Preis, die Wahl der Anarchy</sub></p>

Funktioniert auf einem Server mit mehreren Karten und in einem Servernetzwerk. Die Inventare von Multiverse-Inventories und ähnlichen Plugins werden nicht angetastet.

**Was ein Spieler macht**

1. Er geht auf die Anarchy, auf der die Items sind. Klickt den Dorfbewohner an oder tippt `/moveitems`.
2. Er sieht alle anderen Anarchys: den Preis und wie viele Spieler gerade dort sind. Klickt die gewünschte an.
3. Er legt Items in die oberen Felder oder drückt „Alles hineinlegen“: alles Erlaubte wandert hinein, die getragene Rüstung bleibt.
4. Wer will, drückt „Geld mitnehmen“: 25 %, 50 %, 75 % oder das ganze Geld dieser Karte. Dafür werden keine weiteren Rubine verlangt.
5. Er drückt die grüne Schaltfläche „Umziehen“, dann noch einmal: „Sicher?“. Erst jetzt werden die Rubine abgezogen.
6. Er geht auf jene Anarchy. Im Chat erscheint der Knopf **[Post öffnen]**: ein Klick, dann alles abholen. Dasselbe öffnen „Deine Items sind hier“ im Fenster `/moveitems` und der Befehl `/ibmail`.

Vor dem Bezahlen umentschieden — Fenster geschlossen, Server verlassen, gestorben, teleportiert — die Items kommen zurück (nach einem Tod fallen sie mit den übrigen heraus).

**Einrichten: ein Server, mehrere Anarchys**

1. Eine Anarchy ist eine Zeile in `world-groups` in der `config.yml`, zusammen mit ihrem Hub: `anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]`. Die Namen sind beliebig. [So entstehen mehrere Anarchys](#several-anarchies).
2. Geh auf die erste Anarchy oder in ihren Hub, stell dich dorthin, wo der Dorfbewohner stehen soll. `/ibe editor` → „Items umziehen“ → „Dorfbewohner aufstellen“ mit Shift+Linksklick. Diese Karte kommt von selbst in die Liste.
3. „Karte hinzufügen“ → die anderen Karten wählen, einzeln oder „Alle Anarchys hinzufügen“. Sie kommen aus `world-groups`, tippen muss man nichts. Bestätigen auch nicht: zwischen allen Karten der Liste geht der Umzug schon, hin und zurück.
4. Stell auch auf den anderen Karten einen Dorfbewohner auf, oder lass die Spieler dort `/moveitems` tippen. Drücke dann „Als Spieler öffnen“ und sieh dir das Fenster an.

**Es zählt die Liste, nicht der Name.** Steht eine Karte nicht in der Liste, zieht nichts dorthin um. Survival fügst du also einfach nicht hinzu. Der Hub und seine Anarchy sind eine Gruppe, also eine Zeile der Liste: Der Spieler schickt Items aus dem Hub der einen Anarchy ab und holt sie mit `/ibmail` direkt im Hub der anderen.

<a id="item-transfer-example"></a>
### Beispiel: 4 Anarchys von Anfang bis Ende

Angenommen, du hast 4 gleiche Anarchys. Jede hat ihren eigenen Hub, und vom Hub wird der Spieler auf die Karte selbst teleportiert. Nimm deine eigenen Weltnamen, diese sind nur ein Beispiel.

**Schritt 1. Kartengruppen.** Datei `plugins/IBEconomy/config.yml`, Abschnitt `world-groups`. Eine Anarchy ist eine Zeile: links der Gruppenname, in den Klammern ihr Hub, die Karte selbst, Nether und End.

```yaml
world-groups:
  anarchy: [Anarchy_Hub, Anarchy, Anarchy_nether, Anarchy_the_end]
  anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]
  anarchy3: [Anarchy_Hub3, Anarchy3, Anarchy3_nether, Anarchy3_the_end]
  anarchy4: [Anarchy_Hub4, Anarchy4, Anarchy4_nether, Anarchy4_the_end]
```

**Schritt 2. Schöne Namen.** Abschnitt `group-names` in derselben Datei. So heißen die Anarchys in den Fenstern der Spieler. Nicht nötig — überspringen.

```yaml
group-names:
  anarchy: "Anarchy"
  anarchy2: "Anarchy 2"
  anarchy3: "Anarchy 3"
  anarchy4: "Anarchy 4"
```

Speichere die Datei und gib `/ibe reload` ein.

**Schritt 3. Ein Inventar für Hub und Anarchy.** Trennt Multiverse-Inventories die Inventare, müssen Hub und Karte einer Anarchy dort in einer Gruppe sein (Befehl `/mvinv group`). Sonst bleiben im Hub abgeholte Items im Hub. Keine getrennten Inventare — überspringen.

**Schritt 4. Der Dorfbewohner.** Geh in den Hub der ersten Anarchy und stell dich dorthin, wo er stehen soll. `/ibe editor` → „Items umziehen“ → Shift+Linksklick auf „Dorfbewohner aufstellen“. „Anarchy“ erscheint sofort in der Liste.

**Schritt 5. Die anderen Anarchys.** Im selben Fenster: „Karte hinzufügen“ → „Anarchy 2“. Ebenso „Anarchy 3“ und „Anarchy 4“. Die Hubs nicht einzeln hinzufügen: Sie stecken schon in ihren Gruppen.

**Schritt 6. Dorfbewohner in den anderen Hubs.** Geh in die Hubs 2, 3 und 4 und stell je einen auf, wie in Schritt 4.

**Was herauskommen soll.** Vier Symbole im Fenster „Items umziehen“: Anarchy, Anarchy 2, Anarchy 3, Anarchy 4, und am Schalter steht „Läuft, Zielkarten: 4“. In der Datei `game/item-transfer.yml` sieht das so aus:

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

**Prüfen.** Klick im Hub der ersten Anarchy den Dorfbewohner an → „Anarchy 2“ → ein Item hineinlegen → zweimal die grüne Schaltfläche. Geh in Hub 2 und tippe `/ibmail`: Das Item ist da. Schick es genauso zurück.

**Fünf Anarchys, zehn, mehr** — alles gleich: noch eine Zeile in `world-groups`, `/ibe reload`, „Karte hinzufügen“, ein Dorfbewohner im neuen Hub.

**Anarchys auf verschiedenen Servern.** Die Welten dürfen gleich heißen, der Gruppenname links muss aber auf jedem Server anders sein: auf dem ersten `anarchy: [Anarchy_Hub, Anarchy]`, auf dem zweiten `anarchy2: [Anarchy_Hub, Anarchy]`. Weiter unten bei „Servernetzwerk“.

**Eine neue Anarchy ist da**

`/ibe editor` → „Items umziehen“ → „Karte hinzufügen“ → die neue. Das ist alles: jeder Spieler sieht sie im Fenster, zum gemeinsamen Preis von 50 Rubinen. Wer will, gibt ihr einen eigenen Preis, Namen und ein Symbol und stellt dort einen Dorfbewohner auf. Es können beliebig viele Anarchys sein, auch zehn und mehr.

**Die Schaltflächen einer Karte**

Eine Karte in der Liste anklicken, dann öffnet sich ihre Seite.

| Schaltfläche | Was sie macht |
|---|---|
| Preis eines Umzugs hierher | Klick +5, Rechtsklick −5, Shift+Klick — Zahl eingeben. 0 — gratis. Nicht geändert — es gilt der gemeinsame Preis |
| Umzug hierher offen | Aus — hierher geht kein Umzug, von hier weg aber schon. So entsteht ein Umzug in nur eine Richtung: von Anarchy 1 nach Anarchy 2, nicht zurück |
| Name | Wie die Karte im Fenster heißt: `&c&lAnarchy 2`. Leer — der Name aus der `config.yml` |
| Symbol | Irgendein Item unten im eigenen Inventar anklicken |
| Eröffnungstag | Nur für „Neue Karte gesperrt, Tage“ nötig |
| Löschen | Shift+Klick. Die Uhr (Rückgängig) holt sie zurück |

In der Liste: Shift+Klick — einen Platz nach vorn, Shift+Rechtsklick — löschen.

**Allgemeine Einstellungen**

`/ibe editor` → „Items umziehen“ → „Allgemeine Einstellungen“. Dasselbe steht in der Datei `game/item-transfer.yml`.

| Einstellung | Anfangs | Bedeutung |
|---|---|---|
| `price` | `50` | Preis eines Umzugs für Karten ohne eigenen Preis |
| `currency` | leer | leer — die Spendenwährung (Rubine); oder der Name einer anderen, zum Beispiel `dollars` |
| `per-day` | `3` | wie viele Umzüge ein Spieler am Tag hat, 0 — ohne Grenze |
| `new-map-days` | `0` | eine neue Anarchy ist so viele Tage ab dem Eröffnungstag gesperrt, damit die Reichen sie nicht übernehmen. 0 — sofort offen |
| `combat-seconds` | `15` | nach einem Kampf mit einem Spieler so viele Sekunden kein Umzug |
| `slots` | `45` | wie viele Stapel in einen Umzug passen, 1–45 |
| `money.enabled` | `true` | die Schaltfläche „Geld mitnehmen“ |
| `money.fee-percent` | `0` | Gebühr auf das Geld, % |
| `money.max` | `0` | mehr als das geht nicht pro Umzug, 0 — ohne Grenze |
| `blocked` | Shulker, Truhen, Fässer, Bündel | was nicht umziehen darf; `*` — beliebige Buchstaben: `"*SHULKER_BOX"` |
| `private-blocks` | `false` | `true` — Schutzblöcke dürfen umziehen. Anfangs nicht: Auf der neuen Karte wird der Block neu gecraftet oder gekauft. Gewöhnliche Eisen-, Gold- und Diamantblöcke zählen nicht dazu und ziehen um |

Nie umgezogen werden, egal was eingestellt ist: Banknoten und Münzen, das Menü-Item und alles, in dem Items liegen. Gesetzte Grundstücke bleiben immer auf ihrer Karte.

**Beispiel der Datei**

```yaml
# plugins/IBEconomy/game/item-transfer.yml
price: 50
per-day: 3
maps:
  anarchy: {}                 # gemeinsamer Preis
  anarchy2:
    price: 80                 # eigener Preis
    name: "&c&lAnarchy 2"
    icon: TNT
  anarchy3:
    opened: "2026-12-28"      # für new-map-days
```

Von Hand geändert — `/ibe reload`.

**Servernetzwerk (BungeeCord, Velocity)**

1. Das Netzwerk muss schon laufen: eine MySQL-Datenbank und `network.enabled: true` auf jedem Server. [So verbindet man Server](NETWORK.de.md).
2. Fülle auf dem ersten Server die Liste im Editor. Die Anarchy eines anderen Servers steht nicht unter den fertigen Karten: drücke „Namen eingeben“ und schreibe ihre Gruppe aus `world-groups` jenes Servers, zum Beispiel `anarchy2`.
3. Kopiere `game/item-transfer.yml` auf alle Server und gib dort `/ibe reload` ein: Liste und Preise müssen überall gleich sein.
4. Stelle auf jedem Server einen Dorfbewohner auf.

Der Spieler zieht die Items um, wechselt wie gewohnt den Server und holt sie dort mit `/ibmail` ab. Die Tagesgrenze gilt für das ganze Netzwerk. Ein Item wird nur von einem Server ausgegeben und lässt sich daher nicht verdoppeln.

**Befehle, Rechte, Platzhalter**

| Was | Wofür |
|---|---|
| `/moveitems` · `/itemmove` | Liste der Anarchys öffnen |
| `/moveitems anarchy2` | gleich das Fenster dieser Anarchy |
| `/ibtrader create mover item-mover` | Dorfbewohner per Befehl aufstellen |
| `/ibholo create move1 button moveitems` | eine Hologramm-Schaltfläche |
| `[action] moveitems` | eine Schaltfläche im eigenen Menü |
| `ibeconomy.moveitems` | darf Items umziehen, hat jeder |
| `ibeconomy.moveitems.unlimited` | ohne Tagesgrenze, hat niemand |
| `%ibeco_moveitems_left%` | wie viele Umzüge heute übrig sind, `∞` — ohne Grenze |
| `%ibeco_moveitems_price%` | der gemeinsame Preis |

**Wenn etwas nicht stimmt**

| Was man sieht | Warum |
|---|---|
| „Von hier gibt es noch kein Ziel für Items“ | Keine andere Karte in der Liste. Füge eine hinzu |
| „Items lassen sich nur von diesen Karten umziehen“ | Die Karte steht nicht in der Liste und hat keinen Dorfbewohner, etwa der gemeinsame Hub oder Survival |
| Meldung, dass dieses Item nicht umziehen darf | Ein Shulker, eine Truhe oder etwas anderes aus `blocked` |
| „Für heute sind alle Umzüge verbraucht“ | Die Tagesgrenze. Um Mitternacht beginnt sie neu |
| Nach dem Umzug fehlen die Items im Inventar | Sie liegen in `/ibmail`, und nur auf der Anarchy, auf die sie umgezogen sind. Sie warten so lange wie nötig |
| `/mail` zeigt die Post eines anderen Plugins | CMI und EssentialsX haben denselben Befehl. Klick auf **[Post öffnen]** im Chat oder tippe `/ibmail`: das ist immer die Post von IB Economy |
| So schaltet man es ab | `/ibe editor` → „Items umziehen“ → die erste Schaltfläche, oder `enabled: false` |

---

<a id="v160"></a>
## 63. Neu in 1.6.0: womit man anfängt

Diese Version bringt PvP-Arenen und Duell-Arenen, einen Kampfmodus (statt DeluxeCombat), einen Airdrop, einen geheimen Händler, Wettbewerbe, einen Boss, einen Kurier, eine volle Sicherung und eine zweite Seite des Editors. Alles geht mit der Maus, in Dateien muss man nichts schreiben.

Nach dem Update schaltet sich nichts Neues von selbst ein: Markieren Sie zuerst die Karten. Auch die Menüs Ihrer Spieler bleiben, wie sie waren, neue Knöpfe fügen Sie selbst hinzu.

**Sie aktualisieren von 1.5.8?** Server stoppen, jar ersetzen, starten. Den Rest macht das Plugin:

- Geld, Hologramme, Dorfbewohner, Kisten, Menüs und Ihre Einstellungen bleiben. Die alte `config.yml` liegt in `backups/config`;
- nichts Neues startet von selbst: markieren Sie zuerst die Maps;
- einige Preise in `/shop` ändern sich: verzauberter goldener Apfel 90 → 20 Rubine, 16 goldene Äpfel 60 → 20 Rubine, auf Anarchie sind Äpfel, TNT und Windkugeln etwas billiger. Haben Sie einen eigenen Preis gesetzt, bleibt Ihrer;
- die Kampfwaren auf Anarchie haben zwei Preise: Linksklick — Dollar, Rechtsklick — Rubine (oder umgekehrt). Beide ändern Sie in „Map-Shops“; um den zweiten zu entfernen, setzen Sie ihn auf 0;
- der Knopf „PvP-Arena“ in den Menüs von Anarchie und Survival öffnet die Arena des Plugins. Solange es keine gibt, führt er wie früher `/warp pvp` aus. Gibt es auch diesen Befehl nicht, liest der Spieler, dass PvP noch nicht eingerichtet ist.

| Was ist neu | | |
|---|---|---|
| **[PvP-Arenen](#pvp-arena)** | `/arena` | runde oder rechteckige Arena, unsichtbarer Zaun, eigene Regeln, Belohnung für einen Kill, Tafel und Top |
| **[Duelle um einen Einsatz](#duels)** | `/duel` | ein Spieler fordert einen anderen heraus, der Sieger nimmt den Topf |
| **[Kampfmodus](#combat-mode)** | `/pvpmode` | nach einem Schlag hilft kein Befehl zur Flucht, wer das Spiel verlässt, ist tot |
| **[Airdrop](#airdrop)** | `/mapevents` | eine Kiste mit Sachen fällt vom Himmel, die Koordinaten stehen im Chat |
| **[Geheimer Händler](#secret-trader)** | `/mapevents` | kommt für kurze Zeit mit seltenen Sachen |
| **[Wettbewerbe](#contests)** | `/contest` | wer fängt mehr Fische, baut mehr ab, fällt mehr Holz |
| **[Boss](#boss)** | `/mapevents` | alle kämpfen zusammen, die Belohnung wird nach Schaden geteilt |
| **[Kurier](#courier)** | `/courier` | ein Paket für Geld austragen |
| **[Kompass](#event-compass)** | `/ibe editor` | ein Pfeil zum Airdrop, zum geheimen Händler und zum Empfänger des Pakets; einzeln schaltbar. Admins bekommen einen Teleport-Knopf |
| **[Kampfgegenstände](#battle-items)** | `/battleitems` | die Liste der Kampfgegenstände und ihre Rezepte |
| **[Todestruhe](#death-chest)** | `/mapevents` | nach Zeitplan in einer PvP-Arena, wer zuerst da ist, nimmt sie |
| **[Map-Shops mit der Maus](#server-shop)** | `/ibe editor` | Kategorien, Waren, Preise und Währungen von `/shop` jeder Map |
| **[Eigene Sticker](#stickers)** | `/ibe editor` | eigene Pakete, eigene Wörter und 16 Farben |
| **[Falle: ein Obsidianwürfel](#trap)** | `/trap` | das Rezept und wie man die Falle benutzt |
| **[Volle Sicherung](#full-backup)** | `/ibe backup` | die ganze Datenbank und alle Dateien in einem Archiv |
| **[Editor, Seite 2](#editor-page-2)** | `/ibe editor` | Saisonpass, Events, Erfolge, Clans, Casino und alles Neue |
| **[Preise für die ersten drei](#boss-prizes)** | `/ibe editor` | Geld, Gegenstände und Befehle für Platz 1–3: Boss und Wettbewerbe |
| **[Wörter in Befehlen](#command-words)** | `/ibe editor` | `%player%`, jeder Platzhalter und fertige Beispiele |
| **[Jeder Knopf der Seite 2](EDITOR.de.md)** | `/ibe editor` | was er tut, der erste Wert, der Schlüssel in der Datei |
| **[Jeder Befehl](#every-command)** | — | andere Namen, Unterbefehle, Rechte |

<a id="work-maps"></a>
### Zuerst die Karten markieren

Jede neue Funktion läuft nur auf den Karten, die Sie ausgewählt haben. Ist keine Karte markiert, läuft sie nirgends, auch wenn die Funktion an ist.

1. Schreiben Sie `/ibe editor` und drücken Sie unten „Nächste Seite“.
2. Klicken Sie die Funktion an, zum Beispiel „Airdrop“.
3. Drücken Sie „Wo es läuft“. Es öffnet sich eine Liste aller Karten Ihres Servers.
4. Klicken Sie die Karten an, auf denen es laufen soll: Die markierten bekommen ein Häkchen. Fertig, neu laden muss man nichts.

> [!IMPORTANT]
> Eine Karte ist eine Gruppe aus `world-groups` in `config.yml`. Die normale Welt, der Nether und das Ende einer Anarchy samt ihrem Hub sind eine Karte. Fehlt eine Karte in der Liste, tragen Sie sie zuerst dort ein.
>
> Noch keine Kartengruppen (`world-groups: {}`, wie direkt nach der Installation)? Dann stehen die Welten selbst in der Liste. Markieren Sie Ihre normale Welt, zum Beispiel `world`: Nether und Ende kommen mit.

Dasselbe in einer Datei:

```yaml
# plugins/IBEconomy/events/airdrop.yml
maps: [anarchy, anarchy2]
```

**„Wo es läuft“ und „In welcher Welt (optional)“: der Unterschied**

| Knopf | Was er zeigt | Was er tut |
|---|---|---|
| „Wo es läuft“ | Maps | **schaltet die Funktion ein**. Keine markiert — sie läuft nirgends |
| „In welcher Welt (optional)“ | die echten Welten der markierten Maps: Hub, normale Welt, Nether, End | sagt nur, in welcher davon. Er schaltet nichts ein |

Den zweiten Knopf haben Airdrop, Geheimhändler, Wettbewerbe und Kurier; man muss ihn nicht anfassen. Nichts markiert — Kiste und Händler erscheinen in der normalen Welt der Map, nicht im Hub. Einen Hub erkennt das Plugin am Wort `hub`, `lobby` oder `spawn` im Ordnernamen der Welt. Heißt Ihr Hub anders? Markieren Sie in „In welcher Welt (optional)“ die richtige Welt, dann kann nichts schiefgehen. Sind mehrere Welten markiert, wird jedes Mal eine zufällige genommen.

**Beispiel.** Die Map „Anarchie“ besteht aus den Welten `anarchy_lobby`, `anarchy` und `anarchy_nether`. In „Wo es läuft“ markieren Sie „Anarchie“. Der Airdrop fällt in der Welt `anarchy`. Soll er auch im Nether fallen, markieren Sie in „In welcher Welt (optional)“ `anarchy` und `anarchy_nether`.

<a id="editor-page-2"></a>
### Editor, Seite 2

Der Knopf „Nächste Seite“ unten in `/ibe editor`. In jedem Fenster gilt dasselbe: Ein Klick auf ein Symbol ändert den Wert, ein Rechtsklick macht eine Zahl kleiner, Shift + Klick — eigenen Wert schreiben. Vertan? Die Uhr oben macht alles rückgängig.

Jeder Knopf dieser Seite, was zuerst eingestellt ist und wo es in der Datei steht: **[die ganze Liste](EDITOR.de.md)**.

<p align="center"><a href="images/gallery/1.6.0-editor.png"><img src="images/gallery/1.6.0-editor.png" alt="Seite 2 des Editors, die Shops der Karten und die Einstellungen des Kuriers" width="800"></a><br><sub>Seite 2 des Editors, die Shops der Karten und die Einstellungen des Kuriers</sub></p>

| Knopf | Was man ändert |
|---|---|
| Saisonpass | Stufen des Saisonpasses: Erfahrung, kostenlose und bezahlte Belohnungen |
| Wirtschafts-Events | Tage und Stunden der Events, Geld-Multiplikatoren, Rabatte, Karten |
| Erfolge | Ziele und Belohnungen, eigene sind möglich |
| Sticker | Sticker im Chat und in der Tabliste: Pakete, Preise, eigene Zeichen |
| Booster | Preis eines Boosters, wie stark er ist und wie viele Minuten |
| Promocodes | Ihre Codes: Geld, Sachen, wie oft ein Code gilt |
| Bezahlte Ankündigungen | Preis und Pause bezahlter Ansagen |
| Schmied | Preise für Reparatur und Verzauberungen, was nicht verkauft wird |
| Getränke | Getränke und Vapes: Effekte, Preis, Zeit |
| Persönliches Lager | Seiten des Lagers und ihr Preis |
| Casino | Einsätze und die Bilder der Spielautomaten |
| Clans | Gründungspreis, Geld, Rollen, Stufen, Erfahrung, Aufgaben, Booster, Kriege, Basen |
| Map-Shops | `/shop` jeder Map: Kategorien, Waren, Preise, Ausrüstung, Bücher, Tränke |
| Airdrop · Geheimer Händler · Wettbewerbe · Boss · Kurier | Ereignisse der Karte: Zeitplan, Orte, Sachen und Preise. „Jetzt starten“ startet sofort, „Stoppen“ beendet |
| PvP- und Duell-Arenen · Duelle um Einsatz · Kampfmodus | goldene Axt, neue Arena, Zaun, Dorfbewohner, Einsätze, Kampfregeln |
| Kampfgegenstände | Rezepte, Zeit, Radius und Effekte, die Maps für alle Items und die Falle |
| Todestruhe | in welchen Arenen, Zeitplan, Items und Chancen |

Eine Neuheit ganz ein- oder ausschalten: `/ibe editor` → „Funktionen an / aus“. Dort stehen alle Funktionen des Plugins, auch die neuen.

<a id="window-looks"></a>
### Eigenes Aussehen der neuen Fenster

Bei den Fenstern der Arena, der Duelle, der Ereignisse, des Airdrops, des geheimen Händlers, des Wettbewerbs, des Bosses und des Kuriers lassen sich der Titel und seine Farbe, das Glas am Rand (Rahmen), das Glas innen (Füllung) und die Texte auf dem Glas ändern.

Mit der Maus: `/ibe editor` → „Menüs“ → das Fenster. Oder der Knopf „Aussehen des Fensters“ direkt in der Karte der Funktion.

In der Datei ist es `game/windows.yml`. Ein leerer `title` bedeutet den fertigen Titel, den jeder Spieler in seiner Sprache sieht. Ein eigener Titel ist für alle gleich.

---

<a id="pvp-arena"></a>
## 64. PvP-Arenen: `/arena` (1.6.0)

Ein Ort, an dem jeder gegen jeden kämpft. Bei jedem Tod, durch Spieler, Boss, Mobs oder Sturz, fallen die Sachen und gehören dem, der sie aufhebt; Level bleiben, und ein Kill wird bezahlt. Aus Versehen kommt niemand hinein oder hinaus.

<p align="center"><a href="images/gallery/1.6.0-arena.png"><img src="images/gallery/1.6.0-arena.png" alt="Eine PvP-Arena: der unsichtbare Zaun mit Kuppel, die Dorfbewohner für Ein- und Ausgang, die Anzeige und die Bestenliste" width="800"></a><br><sub>Eine PvP-Arena: der unsichtbare Zaun mit Kuppel, die Dorfbewohner für Ein- und Ausgang, die Anzeige und die Bestenliste</sub></p>

**Was der Spieler sieht**

1. Er klickt einen Dorfbewohner oder ein Hologramm an oder schreibt `/arena`. Das Fenster zeigt alle Arenen der Karte: wie viele Kämpfer drin sind, was mit den Sachen passiert, die Belohnung und die besten Kämpfer.
2. Er klickt eine Arena an und erscheint an einer zufälligen Stelle darin. Die ersten 5 Sekunden ist er geschützt: Niemand kann ihn schlagen, und er kann auch niemanden schlagen.
3. Rechts erscheint von selbst eine Tafel: Kämpfer, Kills, Tode, Serie, Verdienst, Platz im Top.
4. Stirbt er, steht er sofort draußen. Hat ihn ein Spieler getötet, liegen die Sachen in der Arena und jeder dort kann sie nehmen. Er kann wieder hinein.
5. Zum Verlassen klickt er den Dorfbewohner am Ausgang an oder schreibt `/arena leave` und ist sofort draußen. Die Arena selbst wirft niemanden hinaus. Während eines Kampfes geht das nicht. Wer im Kampf das Spiel verlässt, ist tot.

Es gibt zwei Arten von Arenen. **PvP-Arena** — alle gegen alle, freier Eintritt. **Duell-Arena** — nur zwei sind drin, andere kommen nicht hinein; sie ist für [`/duel`](#duels). Beide kann man einzäunen.

Der Knopf „PvP-Arena“ im Menü einer Map öffnet dasselbe Fenster wie `/arena`. Gibt es noch keine Arena, führt er `/warp pvp` aus, falls Sie so einen Warp haben. Wenn nicht, sieht der Spieler, dass PvP noch nicht eingerichtet ist.

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#arenas).

<a id="arena-make"></a>
### Eine Arena in einer Minute

1. Bauen Sie einen Kampfplatz oder nehmen Sie einen fertigen. Stellen Sie sich dorthin.
2. `/ibe editor` → „Nächste Seite“ → „PvP- und Duell-Arenen“ → „Goldene Axt nehmen“. Das ist die goldene Axt des Plugins, eine gewöhnliche goldene Axt geht nicht.
3. Runde Arena: Linksklick auf den Block in der Mitte, Rechtsklick auf einen Block am Rand. Rechteckige: zwei gegenüberliegende Ecken.
4. Gehen Sie zurück in dasselbe Fenster, drücken Sie „Neue PvP-Arena“ oder „Neue Duell-Arena“ und wählen Sie die Form. Die WorldGuard-Region legt das Plugin selbst an, die Karte wird von selbst markiert.
5. Öffnen Sie die Arena in der Liste und drücken Sie „Arena einzäunen“. Das Plugin setzt unsichtbare Blöcke entlang der Grenze und oben — nur wo Luft ist, Ihre Wände bleiben unberührt. Derselbe Knopf entfernt den Zaun.
6. „Dorfbewohner aufstellen“ → „Dorfbewohner: Eingang“: Stellen Sie sich draußen dorthin, wo der Eingang sein soll, und klicken Sie. Danach „Dorfbewohner: Ausgang“ — der kommt nach innen, nah an den Rand.
7. Gehen Sie selbst hinein und prüfen Sie. Die Belohnung für einen Kill ändert man in der Karte der Arena.

<p align="center"><a href="images/gallery/1.6.0-arena-editor.png"><img src="images/gallery/1.6.0-arena-editor.png" alt="Arenen im Editor: die Liste, die Knöpfe einer PvP-Arena und einer Duell-Arena" width="800"></a><br><sub>Arenen im Editor: die Liste, die Knöpfe einer PvP-Arena und einer Duell-Arena</sub></p>

> [!TIP]
> Es gibt schon eine WorldGuard-Region mit einer alten Arena? Markieren Sie mit der Axt denselben Platz und legen Sie eine Arena des Plugins an. Ihre Region hat Priorität 15 und gewinnt gegen die alte. Hat die alte eine höhere, erhöhen Sie „Priorität der WorldGuard-Region“ in der Karte.

Höhe: Die Arena nimmt alles zwischen den zwei markierten Blöcken und etwas Platz darüber. Springen Spieler höher, klicken Sie den zweiten Punkt weiter oben.

WorldGuard ist nicht Pflicht: Ohne es schützt das Plugin die Blöcke der Arena selbst.

<a id="arena-settings"></a>
### Alle Knöpfe einer Arena

Ein Klick auf eine Arena in der Liste öffnet ihre Karte. Ändern kann man jederzeit, auch während drinnen gekämpft wird.

| Knopf | Was er tut |
|---|---|
| Dorthin teleportieren · Grenze zeigen | bringt Sie in die Mitte; zeigt die Grenze 15 Sekunden mit Partikeln, nur Sie sehen sie |
| Arena einzäunen | unsichtbare Blöcke ringsum und oben, ein zweiter Klick entfernt nur diese |
| Dach des Zauns · Höhe der Kuppel | ein flaches Dach liegt auf Höhe der Wände. Eine Kuppel beginnt oben an den Wänden und steigt sanft zur Mitte: Wände bis 85, Kuppelhöhe 16 — in der Mitte 101. 0 — die Höhe wird berechnet. Ein fertiger Zaun wird in wenigen Sekunden von selbst umgebaut |
| Ort neu markieren | neue Punkte der goldenen Axt für eine fertige Arena; den alten Zaun vorher entfernen |
| Wohin beim Verlassen | wohin der Spieler nach Verlassen und Tod kommt: dorthin, wo Sie stehen, oder dorthin, woher er kam |
| Wo man erscheint | an einer zufälligen Stelle oder an Punkten, die Sie markiert haben |
| Schutz nach Eintritt, Sekunden | wie viele Sekunden ein Neuer in der Arena nicht geschlagen wird; 0 — kein Schutz |
| Items bleiben nach dem Tod · Level bleiben nach dem Tod | `keep-items`: aus — die Sachen bekommt, wer getötet hat, an — sie bleiben immer; `keep-levels`: dasselbe für Level |
| Eintrittspreis | 0 — kostenlos; das Geld geht in die Staatskasse |
| Was erlaubt ist | Perlen, Äpfel, Tränke, Getränke, Totems, Schilde, Bögen, Kristalle, Dreizacke, Streitkolben, Angeln. Chorusfrüchte, Elytren und Fliegen sind zuerst verboten |
| Weitere verbotene Items | beliebige Gegenstände, zum Beispiel `NETHERITE_*` oder `FIREWORK_ROCKET` |
| Verbotene Befehle in der Arena | gehen in der Arena auch ohne Kampf nicht: Zuhause (`sethome`), Freunde rufen (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, Reparatur. Die Liste ist änderbar; `sethome` sperrt auch `/cmi sethome`. In den allgemeinen Arena-Einstellungen |
| Nur durch den Eingang | zu Fuß kommt niemand hinein, nur über den Eingang |
| `reward` | Belohnung für einen Kill: Geld, andere Währung, Sachen, Befehle |
| Gleiches Opfer zählt, mal pro Tag · Spieler einer IP zählen | Schutz vor Schummeln: Dasselbe Opfer zählt 10-mal am Tag, Spieler von einer Adresse zählen gar nicht |

<a id="arena-help"></a>
**Wenn etwas nicht stimmt**

| Was Sie sehen | Was zu tun ist |
|---|---|
| Man sieht nicht, ob ein Zaun da ist | Arena öffnen → **Grenze zeigen**. Oder `/gamemode creative`, eine Barriere (`/minecraft:give @s barrier`) in die Haupthand nehmen und näher herangehen: Die unsichtbaren Blöcke werden angezeigt |
| Spieler kommen oben heraus | Klicken Sie auf **Arena einzäunen**. Dort ist auch der Knopf **Dach des Zauns**: flach oder Kuppel. Ist die Arena zu niedrig? Markieren Sie sie neu, den zweiten Punkt höher |
| Spieler können einander nicht schlagen | Die ersten 5 Sekunden nach dem Betreten sind geschützt. Solange der Boss lebt, kämpfen alle nur gegen ihn: `no-pvp: true` in den allgemeinen Einstellungen des Bosses |
| Boss oder Todeskiste kommt nicht | Beide kommen nur in PvP-Arenen, nicht in Duell-Arenen. Prüfen Sie, welche Arenen markiert sind, und die Schwierigkeit der Welt: Auf „Friedlich“ gibt es keine Mobs |

<a id="arena-board"></a>
### Die Tafel der Arena und TAB

Die Tafel erscheint beim Betreten und verschwindet beim Verlassen: Die frühere kommt von selbst zurück. Haben Sie TAB, macht es für diese Zeit unserer Tafel Platz. Einstellen muss man nichts.

Zeilen, Titel und ein eigenes Aussehen fürs Duell ändert man in „PvP- und Duell-Arenen“ → „Allgemeine Einstellungen“ oder in der Datei. Unten steht die Adresse aus `server-site`.

**Anzeige im Duell (1.6.2):** der Gegner und seine Herzen, dein Ping und seiner, der Einsatz und wann Schluss ist. Zeilen: `board.duel-lines`; neue Werte: `%enemy_hearts%`, `%ping%`, `%enemy_ping%`.

```yaml
# plugins/IBEconomy/pvp/arenas.yml
board:
  enabled: true
  mode: own            # own · off
```

Soll TAB die Tafel zeichnen? Setzen Sie `mode: off` und fügen Sie in TAB zwei Tafeln hinzu. Sie müssen ÜBER der gewöhnlichen stehen: TAB zeigt die erste, die passt.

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

Diese Platzhalter gehen in jedem Plugin mit PlaceholderAPI: im Chat, in der Tabliste, in Hologrammen. Außerhalb der Arena sind sie leer.

<a id="arena-tops"></a>
### Top, Hologramme und Statuen

Kills in der Arena zählen im allgemeinen Kill-Top (`/tops kills`) und im eigenen Top der Arena (`/tops arena`). Es gibt Tops für Tag, Woche, Wipe und die ganze Zeit.

```
/arena top                         # die besten Kämpfer: ein Klick wechselt den Zeitraum
/ibholo create a1 arena-top        # Hologramm des Tops, blättert die Seiten
/ibholo create a2 arena-top-week   # nur für die Woche; es gibt auch arena-top-day und arena-top-all
/ibholo create a3 arena-enter      # Hologramm als Eingang: ein Klick öffnet die Arenen
/ibstatue podium arena top:arena   # Podest der drei besten Kämpfer
/ibholo create a4 duels-top
/ibstatue podium duels top:duels
```

All das geht auch mit der Maus: `/ibe editor` → „Hologramm oder Knopf aufstellen“, „Händler aufstellen“, „Top-Statuen aufstellen“. Jeden Text ändern Sie später wie gewohnt: Shift + Rechtsklick darauf. Sie haben von einer alten Version aktualisiert und wollen den Arena-Reiter in `/tops`? Schreiben Sie `arena` in `kinds` in der Datei `game/tops.yml`.

**Wenn etwas nicht stimmt**

| Was man sieht | Was tun |
|---|---|
| `/arena` schreibt „Das ist noch auf keiner Karte geöffnet.“ | Karte markieren: „PvP- und Duell-Arenen“ → „Allgemeine Einstellungen“ → „Wo es läuft“ |
| Spieler können sich nicht schlagen | In `server.properties` muss `pvp=true` stehen. Suchen Sie eine andere WorldGuard-Region mit höherer Priorität und `pvp deny`. Mitglieder eines Clans schlagen sich nicht, wenn es im Clan so eingestellt ist |
| Ein Kill zählte nicht | Dasselbe Opfer mehr als 10-mal am Tag oder Spieler von einer Adresse: Der Chat sagt es |
| Jemand ging durch den Zaun | Die Arena wurde nach dem Zaun geändert. Zaun entfernen und neu setzen |
| Die Tafel flackert | Zwei Plugins zeichnen sie zugleich. Lassen Sie eines: `mode: own` oder die Zeilen in TAB |

---

<a id="duels"></a>
## 65. Duelle um einen Einsatz: `/duel` (1.6.0)

Ein Spieler fordert einen anderen und wählt eines von **drei Duellen**: mit Server-Kits, um Geld oder um alles. Beide stimmen zu, die Einsätze werden beiden abgezogen, und der Sieger bekommt die Bank. Der Einsatz darf auch 0 sein.

<p align="center"><a href="images/gallery/1.6.0-duels.png"><img src="images/gallery/1.6.0-duels.png" alt="Duelle: eine Arena unter einer Kuppel, der Dorfbewohner, der Kampfbeginn, die Anzeige und das Fenster" width="800"></a><br><sub>Duelle: eine Arena unter einer Kuppel, der Dorfbewohner, der Kampfbeginn, die Anzeige und das Fenster</sub></p>

Anders überlegt? Solange niemand getroffen hat, sagt der „Ausgang“-Dorfbewohner in der Arena oder `/arena leave` das Duell ab: nach 5 Sekunden (`leave-seconds`) bekommen beide den Einsatz zurück, bewegen ist erlaubt. Nach dem ersten Treffer geht das nicht mehr. Arena und Anzeige allein ansehen: `/duel test` oder das Fernrohr in der Karte der Arena.

Wie lange ein Duell dauert, steht in `max-minutes`: anfangs 5, `0` heißt bis zum Sieg, so steht es auch in der Anzeige. Trifft `idle-minutes` Minuten (2) lang niemand, ist es ein Unentschieden: Einsätze zurück, die Arena ist frei. 30 Sekunden vorher kommt eine Warnung. Beides in `/ibe editor` → Seite 2 → «Duelle um Einsatz».

**So läuft es**

1. `/duel` öffnet ein Fenster mit den Köpfen der Spieler. Klicken Sie auf einen Kopf und wählen Sie eines der drei Duelle; dort steht auch der Einsatz, `0` heißt ohne Einsatz. Schneller: `/duel Steve geld 5000`.
2. Der Gegner sieht im Chat die Knöpfe „annehmen“ und „ablehnen“. Er hat 60 Sekunden. Es geht auch per Befehl: `/duel accept` oder `/duel deny`.
3. Beide kommen in die Duell-Arena, 5 Sekunden Countdown — und der Kampf beginnt.
4. Der Sieger bekommt den Topf, beide kommen dorthin zurück, wo sie standen.

| Wie es endete | Was mit den Einsätzen passiert |
|---|---|
| Ein Duellant hat den Gegner selbst getötet | Er bekommt den ganzen Topf minus 5 % für die Staatskasse |
| In der Arena sind andere Spieler | Sie können die Duellanten nicht verletzen und die Duellanten sie nicht: weder mit Schwert noch Pfeil, Trank oder Kristall. Untereinander kämpfen die anderen wie sonst |
| Die Zeit ist um (5 Minuten) | Unentschieden, beide Einsätze kommen zurück |
| Ein Spieler hat das Spiel verlassen | Er hat verloren, der Gegner bekommt den Topf |
| Kick oder Neustart des Servers | Beide Einsätze kommen zurück |

**Einschalten**

1. Machen Sie eine Arena: „PvP- und Duell-Arenen“ → „Neue Duell-Arena“ — [Schritt für Schritt](#arena-make). Machen Sie zwei, wenn es viele Duelle gibt: In einer Arena kämpft ein Paar.
2. „Duelle um Einsatz“ → „Wo es läuft“ → Karte markieren.
3. Dorfbewohner aufstellen: „Dorfbewohner: Duelle“. Nicht nötig, `/duel` geht auch so.

Keine Duell-Arena — das Paar kämpft in einer normalen PvP-Arena unter den anderen. Nicht gewünscht? Schalte `on-common-arena` aus.

```yaml
# plugins/IBEconomy/pvp/duels.yml
maps: [anarchy]
currency: ""            # leer — Geld der Karte, auch rubies geht
min-stake: 0
max-stake: 100000
tax-percent: 5          # wie viel in die Staatskasse geht
modes: {kit: true, money: true, all: true}
kit-reward: 0
kit-reward-per-day: 10
accept-seconds: 60
start-seconds: 5
max-minutes: 5
on-common-arena: true   # keine Duell-Arena — in einer gewöhnlichen
allow-same-ip: false
protect: true           # Fremde verletzen Duellanten nicht; false — doch, und bei einem Kill kommen die Einsätze zurück
```

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#duels).

<a id="duel-modes"></a>
### Drei Arten von Duellen (1.6.2)

<p align="center"><a href="images/gallery/1.6.2-duel-modes.png"><img src="images/gallery/1.6.2-duel-modes.png" alt="Die drei Arten von Duellen und die Seitenleiste des Kampfes" width="800"></a><br><sub>Die drei Arten von Duellen und die Seitenleiste des Kampfes</sub></p>

| Duell | Womit gekämpft wird | Was der Verlierer verliert |
|---|---|---|
| **Mit Server-Kits** | beide bekommen das gleiche Kit vom Server; eigene Sachen werden verwahrt und kommen nach dem Kampf zurück | nur den Einsatz |
| **Um Geld** | eigene Sachen; beide behalten ihr Inventar | den Einsatz und was er im Kampf verbraucht hat: Äpfel, Tränke, Pfeile |
| **Um alles** | eigene Sachen | den Einsatz und das ganze Inventar: es fällt, der Sieger sammelt es auf |

Wähle den Gegner im Fenster `/duel`, beim Dorfbewohner „Duelle“ oder über ein Hologramm (`/ibholo set <Hologramm> click duel`), dann öffnet sich das Fenster mit den drei Duellen. Mit Befehlen geht es schneller, `Tab` schlägt jedes Wort in der Sprache des Spielers vor:

```
/duel Steve                           # eines der drei Duelle wählen
/duel Steve kits schwertkämpfer       # Server-Kit, ohne Einsatz
/duel Steve kits schwertkämpfer 1000  # dasselbe Kit und je 1000
/duel Steve geld 1000                 # eigene Sachen, beide behalten sie
/duel Steve alles 1000                # Geld und das ganze Inventar
/duel Steve alles 0                   # nur das Inventar, ohne Geld
```

- Die Wörter `kit`, `money` und `all` gehen in jeder Sprache.
- **Spiel während des Kampfes verlassen — verloren.** Sieg und Einsätze gehen an den Gegner. Mit Kits und um Geld behält der Gegangene sein Inventar, um alles fällt es.
- Beim Duell um alles hat der Sieger 10 Sekunden (`return-seconds`), um die Sachen aufzuheben, dann geht es zurück.
- Ein Duell wird nicht gebraucht? `/ibe editor` → Seite 2 → „Duelle“: ausschalten. Bleibt nur eines, entfällt das Auswahlfenster.
- Der Arena-Knopf für bleibende Sachen gilt für normale Kämpfe: Ein Duell hat seine eigene Regel.

<a id="duel-kits"></a>
### Duell-Kits: fertige und eigene (1.6.2)

Fünf Kits sind fertig: **Schwertkämpfer**, **Axtkämpfer** (Schild und Armbrust), **Bogenschütze**, **Tränke** (Stärke, Tempo, Heilung) und **Netherit** (Totems und verzauberte Äpfel). Ein Kit gibt es nur im Kampf: Es lässt sich nicht wegwerfen, in eine Truhe legen oder verkaufen, und danach verschwindet es. Eigene Sachen, Erfahrung und Effekte kommen zurück, selbst wenn der Server mitten im Kampf abstürzt. In jedem fertigen Kit sind Wurftränke der Stärke II, Schnelligkeit II und Feuerresistenz, je 99 in einem Platz, und 3 Stapel Enderperlen (48).

**So machst du dein eigenes Kit**

1. Lege die Sachen in dein Inventar, genau wie sie im Kampf sein sollen: Rüstung angezogen, Schild oder Totem in der Zweithand, Schwert, Tränke und Essen an ihrem Platz.
2. `/ibe editor` → Seite 2 → „Duelle“ → „Duell-Kits“. Klicke ein fertiges Kit an oder füge ein neues hinzu.
3. „Mein Inventar als Kit speichern“ mit **Umschalt+Klick**. Deine Sachen bleiben bei dir.
4. Name, Symbol und auf Wunsch Effekte für den ganzen Kampf einstellen. Die Berechtigung macht ein Kit nur für Ausgewählte, zum Beispiel `group.vip`.
5. Fordere einen Freund: `/duel Steve kits`.

Ein fertiges Kit ändern: „Kit nehmen“, umräumen und neu speichern.

**Mengen und Sachen mit der Maus.** Öffne die Karte des Kits und klicke auf das Buch mit dem Inhalt. Das Fenster zeigt das Kit nach Plätzen: oben Rüstung und Zweithand, unten die Schnellleiste.

- Klick auf einen Gegenstand: einer mehr. Rechtsklick: einer weniger. Mit Umschalt: um 16. Bei 0 ist er aus dem Kit.
- In einen Platz passen bis zu 99, auch Tränke. Rüstung und Waffen immer einzeln.
- Klick auf etwas in deinem eigenen Inventar unten: eine Kopie kommt ins Kit, deins bleibt bei dir.

<p align="center"><a href="images/gallery/1.6.2-duel-kit.png"><img src="images/gallery/1.6.2-duel-kit.png" alt="Was im Kit ist: Klick — eins mehr, Rechtsklick — eins weniger" width="420"></a><br><sub>Was im Kit ist: Klick — eins mehr, Rechtsklick — eins weniger</sub></p>

**Eine Belohnung vom Server** für einen Kit-Sieg ist zuerst aus. „Belohnung für einen Kit-Sieg“ legt die Summe fest, „Belohnungen am Tag, höchstens“ steht auf 10, damit zwei Freunde kein Geld farmen.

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
## 66. Kampfmodus: `/pvpmode` (1.6.0)

Wird ein Spieler geschlagen, beginnt für beide ein Kampf von 15 Sekunden. So lange hilft kein Befehl zur Flucht, und wer das Spiel verlässt, stirbt und verliert seine Sachen. Jeder neue Schlag startet die Zeit neu.

**Was im Kampf passiert**

- Befehle gehen nicht, außer Nachrichten: `/msg`, `/r`, `/tell`, `/w`, `/pm`. Eigene fügen Sie in „Erlaubte Befehle“ hinzu.
- Auch Teleports des Plugins (Spawn, Hub, Zuhause, Clan-Basen, Läden) warten auf das Ende des Kampfes.
- Fliegen wird ausgeschaltet. Über der Leiste läuft die Zeit, oben steht die Gesundheit des Gegners.
- Nach einem Kill endet der Kampf sofort, wenn Sie mit niemand anderem gekämpft haben.
- Ein Kick und ein Neustart des Servers gelten nicht als Flucht: Der Spieler stirbt nicht.

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#combat).

<a id="replace-deluxecombat"></a>
### DeluxeCombat ersetzen

Solange DeluxeCombat, CombatLogX, PvPManager oder ein ähnliches Plugin auf dem Server ist, schweigt unser Kampfmodus und fasst nichts an. Die beiden stören sich nicht.

1. Server ausschalten und die Datei DeluxeCombat aus `plugins` nehmen. Der Ordner mit den Einstellungen darf bleiben.
2. Server einschalten. `/ibe editor` → „Nächste Seite“ → „Kampfmodus“ → „Wo es läuft“ → Karten markieren, auf denen PvP erlaubt ist.
3. Rufen Sie einen zweiten Spieler und schlagen Sie ihn: Über der Leiste muss die Zeit laufen. Versuchen Sie `/spawn` — es geht nicht. Prüfen Sie als gewöhnlicher Spieler, beim Admin gehen Befehle im Kampf.
4. Verlassen Sie das Spiel im Kampf und kommen Sie zurück: Sie sind tot, die Sachen liegen an der Stelle.

In den PvP-Arenen des Plugins läuft der Kampfmodus immer, auch wenn keine Karte markiert ist.

### Einstellungen

| Einstellung | Was es ist |
|---|---|
| `seconds` | wie viele Sekunden ein Kampf dauert |
| `block-commands` · `allowed-commands` | Befehle verbieten; welche erlaubt sind |
| `no-flight` · `no-elytra` | Fliegen ausschalten; Elytren verbieten |
| `action-bar` · `health-bar` | Zeit über der Leiste; nach deinem Treffer `hit-seconds` Sekunden lang: Name, Herzen und Schaden, `Steve ❤❤❤❤❤ (-3.5)` |
| `top-bar` | Leben des Gegners zusätzlich als Leiste oben; zuerst aus, oben ist Platz für den Boss |
| `quit-is-death` | im Kampf gegangen — tot |
| `kill-messages` · `messages` | eigene Kill-Nachrichten: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `newbie-minutes` | ein Neuling wird die ersten 30 Minuten seiner Spielzeit nicht geschlagen; er hebt den Schutz mit `/pvpmode on` auf; 0 — aus |
| `cooldowns` | Pause zwischen verzauberten Äpfeln 20 Sekunden, zwischen goldenen keine; im Kampf gegen einen Boss gibt es keine Pause (`at-boss`) |
| `toggle.enabled` | ein Spieler schaltet PvP für sich mit `/pvpmode off` aus. Aus, nötig ist auch das Recht `ibeconomy.pvp.toggle` |
| `enchanted-apple-recipe` | Rezept des verzauberten goldenen Apfels: ein Apfel und 8 Goldblöcke. Im Spiel gibt es das nicht, darum ist es zuerst aus |

`/pvpmode` ohne Wörter zeigt dem Spieler, ob er im Kampf ist und wie viel Neulingsschutz bleibt.

<a id="trap"></a>
### Falle: ein Obsidianwürfel: `/trap` (1.6.0)

Ein Item für Kämpfe. Rechtsklick, und um den Spieler wächst ein geschlossener Obsidianwürfel: Wände, Dach und Boden. Er steht 10 Sekunden, niemand kann ihn abbauen, sprengen oder verschieben. Danach verschwindet er und jeder Block ist wieder da, auch wenn der Server inzwischen abgestürzt ist. Jede Nutzung verbraucht eine Falle, die nächste geht nach 30 Sekunden.

**So wird sie hergestellt:** in der Mitte ein Netheritplattenstück, darüber und darunter Diamantblöcke, links und rechts Enderperlen, Obsidian in den vier Ecken. Spieler sehen das Rezept mit `/trap`.

```text
[obsidian]     [diamond block]    [obsidian]
[ender pearl]  [netherite scrap]  [ender pearl]
[obsidian]     [diamond block]    [obsidian]
```

1. Einschalten: `/ibe editor` → Seite 2 → «Kampfgegenstände» → «Allgemeine Einstellungen» → «Wo es läuft» → Map markieren. Auf anderen Maps kann man sie weder herstellen noch kaufen noch benutzen.
2. Es gibt sie auch im Spendenshop der markierten Maps für 50 Rubine. Den Preis ändern Sie in `/ibe editor` → Menüs → Spendenshop. Selbst vergeben: `/trap give Steve 4`.
3. Eigenes Rezept: «Kampfgegenstände» → «Falle» → «Rezept». Klicken Sie ein Feld an, dann ein Item im Inventar. Dort stehen auch Dauer, Abklingzeit, Größe und Block des Würfels.

In Privaten der Spieler funktioniert sie, danach ist alles wie vorher. In PvP-Arenen und Duellen geht sie auch, mit etwas Abstand zur Wand. Nicht dort, wo eine WorldGuard-Region Kämpfe verbietet (Spawn). Kisten, Betten und Türen bleiben unberührt.

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#trap).

<a id="battle-items"></a>
### Kampfgegenstände: `/battleitems` (1.6.0)

Man bekommt sie nur auf drei Wegen: herstellen, im Spendenshop für Rubine kaufen oder bei Spielern in der Auktion kaufen. Im `/shop`, am Markt und in Airdrops gibt es sie nicht. Untereinander verkaufen Spieler sie nur in der Auktion; der Ankäufer (`/sell`, `/buyer`) nimmt sie nie. Die Einstellung heißt «Verkauf nur in der Auktion». Spieler finden die Rezepte auch ohne diesen Befehl: `/ibmenu` → «Kampfgegenstände: Rezepte».

<p align="center"><a href="images/gallery/1.6.0-battle-items.png"><img src="images/gallery/1.6.0-battle-items.png" alt="Kampfgegenstände: das Hologramm, das Fenster, die Falle und ihr Rezept, der Spendenshop" width="800"></a><br><sub>Kampfgegenstände: das Hologramm, das Fenster, die Falle und ihr Rezept, der Spendenshop</sub></p>

| Gegenstand | Wirkung | Ecken | Oben und unten | Links und rechts | Mitte | Rubine |
|---|---|---|---|---|---|---|
| Desorientierung | Gegner im Umkreis von 10 Blöcken bekommen Blindheit, Übelkeit und Schwäche | amethyst shard | fermented spider eye | diamond | ender eye | 40 |
| Enthüllender Staub | Gegner im Umkreis von 15 Blöcken verlieren die Unsichtbarkeit und sind 15 s durch Wände zu sehen | glowstone dust | gold block | diamond | sugar | 30 |
| Göttliche Aura | nimmt Ihnen und Clanmitgliedern im Umkreis von 5 Blöcken schlechte Effekte, gibt Regeneration, Resistenz und Tempo | gold block | ghast tear | diamond | phantom membrane | 60 |
| Feuertornado | Gegner im Umkreis von 8 Blöcken brennen 8 s, Blöcke brennen nicht | blaze rod | magma cream | diamond | fire charge | 40 |
| Frostschneeball | werfen: Gegner im Umkreis von 3 Blöcken um den Aufprall stehen 3 s still | blue ice | diamond | packed ice | snowball | 45 |
| Talisman der Kraft | +2 Schaden, −4 Leben | diamond block | netherite ingot | blaze rod | totem of undying | 400 |
| Talisman des Titanen | +3 Rüstung, +2 Rüstungshärte, −10% Tempo | obsidian | netherite ingot | diamond block | totem of undying | 450 |
| Talisman des Windes | −2 Rüstung, +15% Tempo | phantom membrane | netherite ingot | rabbit foot | totem of undying | 350 |
| Sphäre des Lebens | −1 Schaden, +4 Leben | gold block | enchanted golden apple | diamond block | heart of the sea | 500 |
| Sphäre der Wut | +3 Schaden, −3 Rüstung, +10% Angriffstempo | blaze rod | wither skeleton skull | netherite ingot | heart of the sea | 600 |
| Sphäre des Abgrunds | +2 Schaden, +2 Leben, +2 Rüstung, −15% Angriffstempo | echo shard | nether star | netherite ingot | heart of the sea | 900 |

Talismane und Sphären hält man in der linken Hand (Taste F), sie wirken, solange sie dort sind; immer nur einer.

1. Einschalten: `/ibe editor` → Seite 2 → «Kampfgegenstände» → «Allgemeine Einstellungen» → «Wo es läuft» → Map markieren. Die Falle funktioniert dort auch.
2. Jeder Gegenstand öffnet sich dort einzeln: Rezept Feld für Feld, Zeit, Radius, Effekte, was ein Talisman gibt. Änderungen wirken auch auf schon verteilte. «Hinzufügen» macht einen neuen Talisman. Preise: `/ibe editor` → Menüs → Spendenshop → battle.

Clanmitgliedern, geschützten Neulingen und Leuten in einem fremden Duell schaden sie nicht. In PvP-Arenen und Duellen gehen die Gegenstände und die Falle sofort, auch wenn die Arena auf einer anderen Map steht; zum Verbieten «Kampfgegenstände» in der Karte der Arena ausschalten. Am Spawn mit `pvp: deny` gehen sie nicht.

**So benutzt man sie**

| In der Hand | Was drücken |
|---|---|
| Desorientierung, Enthüllender Staub, Göttliche Aura, Feuertornado | Rechtsklick — wirkt sofort um Sie herum |
| Frostschneeball | Rechtsklick — werfen |
| Talismane und Sphären | nichts: in die linke Hand legen (Taste F), dort wirken sie |
| Falle | Rechtsklick — der Würfel wächst um Sie und alle in der Nähe |

**Wenn ein Item fehlt oder nicht wirkt**

| Was Sie sehen | Was zu tun ist |
|---|---|
| Kein Knopf „Kampfgegenstände“ im Spendenshop | Die Map ist nicht markiert: „Kampfgegenstände“ → „Allgemeine Einstellungen“ → „Wo es läuft“. Prüfen Sie es auf der Map selbst: Der gemeinsame Hub hat keinen eigenen Spendenshop |
| Der Knopf ist da, aber ein Item fehlt | Es ist aus: öffnen Sie es in „Kampfgegenstände“ und schalten Sie es ein |
| Ein Item lässt sich nicht herstellen | Sie sind auf einer anderen Map, oder das Rezept ist in seiner Karte aus |
| „Hier darf nicht gekämpft werden“ | Eine WorldGuard-Region mit `pvp: deny`, meist der Spawn. Erlauben: „Allgemeine Einstellungen“ → wo Kampf verboten ist |

Die Falle steht dort als Erste in der Liste. Die Maps markieren Sie einmal für alle Items und die Falle zusammen. Der Knopf „Eins für dich nehmen“ in der Karte gibt Ihnen ein Item zum Testen.

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#battle).

---

<a id="airdrop"></a>
## 67. Ereignisse: Airdrop (1.6.0)

Alle zwei Stunden fällt eine Kiste mit Sachen vom Himmel. Es gibt acht Arten: den normalen „Airdrop“, „Kampf-Airdrop“, „Schatz-Airdrop“, „Magischer Airdrop“ und den seltenen „Legendärer Airdrop“. Dazu die mystische Truhe in drei Stufen: normal, reich und Elite. Jede hat ihre eigene Kiste und eigene Items, und nie fällt zweimal hintereinander dieselbe. Der Chat nennt die Koordinaten, über der Kiste stehen ein Strahl und ein Timer. Nach 5 Minuten öffnet sie sich, und die Sachen nimmt, wer zuerst da ist. Danach verschwindet die Kiste, und der Platz ist wie vorher.

<p align="center"><a href="images/gallery/1.6.0-airdrop-trader.png"><img src="images/gallery/1.6.0-airdrop-trader.png" alt="Ein offener Airdrop und sein Inhalt, der geheime Händler und seine Waren" width="700"></a><br><sub>Ein offener Airdrop und sein Inhalt, der geheime Händler und seine Waren</sub></p>

Die Kiste fällt nicht ins Wasser, nicht in ein fremdes Privat und nicht in eine Region.

**In einer Minute einschalten**

1. `/ibe editor` → „Nächste Seite“ → „Airdrop“ → „Wo es läuft“ → Karte markieren.
2. Klicken Sie auf eine Art und legen Sie Items hinein: Ein Klick auf ein Item im eigenen Inventar setzt es mit Verzauberungen und Namen auf die Liste. Jedes Item hat seine Chance, und in der Kiste liegen immer mindestens fünf verschiedene. Dort ändern Sie auch Namen, Kistenblock und Häufigkeit; Arten lassen sich hinzufügen, kopieren und löschen. Eine bestimmte starten: `/mapevents start airdrop anarchy war`.
3. Drücken Sie „Jetzt starten“, um ihn gleich zu sehen. „Stoppen“ entfernt ihn.
4. Danach kommt er von selbst. Das Fenster `/mapevents` zeigt den Spielern, was läuft und wann das Nächste kommt.

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#airdrop).

<a id="event-schedule"></a>
### Der Zeitplan: gleich für Airdrop, Händler, Wettbewerbe und Boss

Jedes Ereignis hat seine Einstellungen, aber sie sind gleich aufgebaut:

<p align="center"><a href="images/gallery/1.6.0-events.png"><img src="images/gallery/1.6.0-events.png" alt="Events: das Hologramm der Karte, die Einstellungen von Airdrop, Wettbewerben und geheimem Händler, die Wettbewerbsleiste" width="800"></a><br><sub>Events: das Hologramm der Karte, die Einstellungen von Airdrop, Wettbewerben und geheimem Händler, die Wettbewerbsleiste</sub></p>

| Einstellung | Was es ist |
|---|---|
| `schedule` | von selbst kommen; `false` — nur per Admin-Knopf und Befehl |
| `every-minutes` · `spread-minutes` | alle wie viele Minuten und wie viel zufällig dazukommt, damit niemand die Zeit errät |
| `min-players` | wie viele Spieler auf der Karte sein müssen; sind es weniger, wartet das Ereignis |
| `days` · `from` · `to` | Wochentage und Stunden nach Serverzeit; leer — jeden Tag |
| `worlds` | in welchen Welten der Karte (Ordnernamen); leer — bei Airdrop und Händler die normale Welt, bei Wettbewerben alle Welten der Karte |

```
/mapevents                              # Fenster der Ereignisse der Karte
/mapevents start airdrop anarchy        # jetzt auf dieser Karte starten
/mapevents stop airdrop anarchy         # stoppen
/ibholo create e1 map-events            # Hologramm mit allen Ereignissen
/ibholo create e2 airdrop               # Hologramm nur über den Airdrop
/ibtrader create e3 event-keeper        # Dorfbewohner, der das Fenster der Ereignisse öffnet
```

**Welcher Dorfbewohner?** Airdrop, Geheimhändler, Wettbewerbe, Boss und Todestruhe haben **einen gemeinsamen** — „Dorfbewohner: Ereignisse“. Der Knopf steht in den Einstellungen jedes Events, setzt aber immer denselben Dorfbewohner, einer pro Map reicht also. Er zeigt die Events, die auf dieser Map an sind: was gerade läuft und wann das nächste kommt. Airdrop, Händler und Kiste selbst erscheinen ohne Dorfbewohner. Eigene haben nur die Arena (Eingang und Ausgang), Duelle und der Kurier.

| Was Sie sehen | Was zu tun ist |
|---|---|
| Im Fenster fehlen Events | Sie sind auf dieser Map nicht markiert: Event öffnen → „Wo es läuft“. Boss und Todestruhe werden über Arenen eingeschaltet, nicht über Maps |
| Ein Event kommt nicht von selbst | Zu wenige Spieler (`min-players`), falsche Uhrzeit oder `schedule: false`. Sofort testen: „Jetzt starten“ |
| Die Kiste fiel zu weit weg | `max-distance` verkleinern oder `open-after-seconds` erhöhen, damit die Spieler hinkommen |
| Der Airdrop fiel im Hub | In „In welcher Welt (optional)“ die normale Welt der Map markieren |

<a id="event-compass"></a>
### Kompass und Teleport für Admins

**Der Kompass** ist eine Leiste oben am Bildschirm: ein Pfeil zum Ort, die Meter und die Zeit. Der Pfeil bewegt sich, wenn sich der Spieler dreht. Er wird für jede Funktion einzeln ein- und ausgeschaltet:

| Funktion | Anfangs | Was sich ändert |
|---|---|---|
| Airdrop | aus | an — alle auf der Karte sehen den Weg zur Kiste, auch bei `tell-place: false` |
| Geheimer Händler | aus | an — niemand muss ihn mehr nach dem Hinweis suchen, der Pfeil führt direkt zu ihm |
| Kurier | an | aus — statt der Leiste bekommt der Spieler die Koordinaten des Empfängers in den Chat |

**Seit 1.6.2 sind die Leisten der Ereignisse oben am Bildschirm zuerst aus**, auch auf aktualisierten Servern: mehrere Ereignisse zugleich verdeckten den Bildschirm. Spieler sehen Ereignisse im Chat, am Ereignis-Hologramm, beim Ereignis-Dorfbewohner und in `/mapevents`. Leiste gewünscht? Airdrop und geheimer Händler: `compass`; Wettbewerbe: „Leiste oben“ (`boss-bar` in `events/contests.yml`). Einmal eingeschaltet, bleibt sie an.

**So schalten Sie um:** `/ibe editor` → nächste Seite → Airdrop (allgemeine Einstellungen), geheimer Händler (Einstellungen) oder Kurier → **„Kompass oben am Bildschirm“**. Ein Klick — an, noch ein Klick — aus. Es wirkt sofort, auch wenn die Kiste schon gefallen ist. Daneben steht die Farbe der Leiste.

```yaml
# plugins/IBEconomy/events/airdrop.yml · secret-trader.yml · courier.yml
compass: true
bar-color: YELLOW
admin-teleport: true
```

**Teleport für Admins.** Wenn ein Airdrop fällt, der geheime Händler kommt oder der Empfänger eines Pakets erscheint, bekommen Admins eine Zeile im Chat mit dem Knopf **`[Teleportieren]`**. Spieler sehen ihn nicht.

<p align="center"><a href="images/gallery/1.6.0-teleport.png"><img src="images/gallery/1.6.0-teleport.png" alt="Der Teleport-Knopf, den nur Admins sehen" width="560"></a><br><sub>Der Teleport-Knopf, den nur Admins sehen</sub></p>

- Er setzt Sie auf sicheren Boden, etwa 10 Blöcke entfernt, mit Blick auf den Ort. So wird das Paket nicht von selbst abgegeben, und Sie können sich umsehen, prüfen oder ein Bild machen.
- Tragen Sie selbst ein Paket, geht es durch diesen Knopf nicht verloren. Durch einen gewöhnlichen Teleport schon.
- Dasselbe per Befehl: `/mapevents tp airdrop anarchy`, `/mapevents tp trader anarchy`, `/mapevents tp courier Steve`.
- Zu viele Zeilen im Chat? Schalten Sie **„Teleport-Knopf für Admins“** in denselben Einstellungen aus, für jede Funktion einzeln.
- Das Recht ist `ibeconomy.mapevents.admin`; Operatoren haben es.
- Für den Boss und die Todeskiste gibt es diesen Knopf nicht: Sie sind immer in der Arena.

### Einstellungen des Airdrops

| Einstellung | Was es ist |
|---|---|
| `min-distance` · `max-distance` | wie weit vom Spawn der Welt er fällt, in Blöcken |
| `open-after-seconds` · `stay-minutes` | nach welcher Zeit er sich öffnet und wie lange er offen steht |
| `tell-place` · `beam` | Koordinaten im Chat nennen; Strahl über der Kiste. Ohne das Erste suchen die Spieler nach dem Strahl |
| `compass` · `bar-color` | der Kompass oben am Bildschirm und seine Farbe. [Ausführlich](#event-compass) |
| `admin-teleport` | der Teleport-Knopf im Chat für Admins |
| `items` · `max-items` | für jede Art: was drin liegt, mit welcher Chance, wie viele verschiedene Items (`min-items`, `max-items`) |
| `call` | ein Spieler ruft den Airdrop für Rubine mit einem Knopf in `/mapevents`. Zuerst aus |

| Art | `weight` | Wie oft | Verschiedene Items |
|---|---|---|---|
| Airdrop | 40 | 31% | 5–9 |
| Kampf-Airdrop | 25 | 19% | 5–9 |
| Schatz-Airdrop | 20 | 15% | 5–9 |
| Magischer Airdrop | 20 | 15% | 5–9 |
| Legendärer Airdrop | 6 | 5% | 5–9 |
| Mystische Truhe | 12 | 9% | 5–8 |
| Reiche mystische Truhe | 6 | 5% | 6–9 |
| Elite-Truhe, mystisch | 2 | 2% | 7–10 |

Der Anteil ergibt sich aus der Summe der `weight`-Zahlen: Erhöhen Sie eine Art, kommen die anderen seltener. Eine unnötige Art schalten Sie in ihrer Karte aus.

---

<a id="secret-trader"></a>
## 68. Ereignisse: geheimer Händler (1.6.0)

Alle drei Stunden kommt ein Dorfbewohner mit seltenen Sachen auf die Karte. Er bleibt 15 Minuten, hat wenig dabei, und man muss ihn finden: Der Chat nennt den Ort nur ungefähr.

**Einschalten**

1. „Geheimer Händler“ → „Einstellungen“ → „Wo es läuft“ → Karte markieren.
2. „Waren“: 8 fertige Waren sind schon da. Ändern Sie Preis, Währung und Menge oder fügen Sie eine eigene Sache aus dem Inventar hinzu.
3. Drücken Sie „Jetzt starten“ und finden Sie ihn.

| Einstellung | Was es ist |
|---|---|
| `place` | `random` — zufälliger Ort, `spots` — einer von Ihren |
| `spots` | Ihre Orte: hinstellen und den Knopf drücken, so oft Sie wollen |
| `hint` | was der Chat sagt: `exact` — genau, `area` — ungefähr, `none` — nichts |
| `compass` · `bar-color` | der Kompass oben am Bildschirm und seine Farbe. [Ausführlich](#event-compass) |
| `admin-teleport` | der Teleport-Knopf im Chat für Admins |
| `stay-minutes` | wie viele Minuten er bleibt |
| `goods-count` | wie viele verschiedene Waren er aus der Liste mitbringt |
| `goods` | `stock` — wie viele er insgesamt hat, `per-player` — wie viele ein Spieler kaufen kann, `weight` — je größer, desto öfter kommt es |

```yaml
# plugins/IBEconomy/events/secret-trader.yml
goods:
  totem: {item: TOTEM_OF_UNDYING, price: 15000, currency: "", stock: 3, per-player: 1, weight: 10}
  star:  {item: NETHER_STAR, price: 20, currency: rubies, stock: 1, per-player: 1, weight: 2}
```

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#trader).

---

<a id="contests"></a>
## 69. Ereignisse: Wettbewerbe: `/contest` (1.6.0)

Alle anderthalb Stunden treten alle auf der Karte 10 Minuten gegeneinander an. Zeit, eigene Punkte und den Führenden zeigt `/contest`. Die ersten drei Plätze bekommen Preise; einfach spielen genügt zum Mitmachen.

| Art | Punkte für |
|---|---|
| `fish` | gefangene Fische |
| `ore` | abgebautes Erz |
| `wood` | gefälltes Holz |
| `mobs` | getötete Mobs |
| `harvest` | geerntete reife Pflanzen |

Von Hand gesetzte Blöcke und Mobs aus Spawnern zählen nicht.

**Einschalten**

1. „Wettbewerbe“ → „Wettbewerbe und Zeitplan“ → „Allgemeine Einstellungen“ → „Wo es läuft“ → Karte markieren.
2. In derselben Liste sind fünf fertige Wettbewerbe. Schalten Sie unnötige aus, ändern Sie Zeit und Namen.
3. „Preise für drei Plätze“: Geld, Sachen und Befehle für jeden Platz.

Der Spielerbefehl `/contest` zeigt den Stand und die ersten drei. Einen bestimmten starten: `/mapevents start contest anarchy fishing`. Ein Preis kann auch ein Befehl sein:

```yaml
# plugins/IBEconomy/events/contests.yml
prizes:
  1: {money: 5000, currency: "", items: ["DIAMOND:8"], commands: ["ibcase givekey %player% donate 1"]}
```

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#contest).

---

<a id="boss"></a>
## 70. Ereignisse: Boss (1.6.0)

Alle vier Stunden kommt ein Boss, und alle kämpfen zusammen gegen ihn. Oben stehen seine Gesundheit und Ihr Schaden. Die Belohnung wird geteilt: mehr Schaden — mehr Geld. Die ersten drei Plätze bekommen noch Sachen dazu. Bosse kommen nur in PvP-Arenen, egal auf welcher Map die Arena steht. Ein Boss läuft in der Arena umher, bis er getötet wird oder seine Zeit um ist, auch wenn niemand auf dem Server ist, und man sieht ihn von außen.

<p align="center"><a href="images/gallery/1.6.0-boss.png"><img src="images/gallery/1.6.0-boss.png" alt="Zwei Bosse in der Arena mit ihren Helfern, das Boss-Hologramm und die Todeskiste" width="700"></a><br><sub>Zwei Bosse in der Arena mit ihren Helfern, das Boss-Hologramm und die Todeskiste</sub></p>

Fünf Bosse sind fertig, vom schwachen bis zum sehr starken. Jedes Mal kommt **ein zufälliger**: nicht der vom letzten Mal in dieser Arena, und verschiedene Arenen bekommen gleichzeitig verschiedene. Die Stufe sieht man im Namen und in der Farbe der Leiste. Jeder hat eigene Tricks und Preise, eigene Bosse kannst du hinzufügen. Ein Boss zerstört keine Blöcke.

Von 1.6.0 oder 1.6.1 aktualisiert? Die neuen Bosse kommen von selbst dazu, die zwei alten bekommen neue Stärke und einen neuen Topf. Deine eigenen Bosse bleiben unberührt.

**Einschalten**

1. Der Boss kommt in einer PvP-Arena. [Erstellen Sie eine](#arena-make), dann kommt er dort sofort nach Zeitplan.
2. Mehrere Arenen? „Boss“ → „Bosse und Zeitplan“ → „Allgemeine Einstellungen“ → „Welche Arenen“: eine, mehrere oder „Alle PvP-Arenen“ markieren.
3. Drücken Sie „Jetzt starten“ und prüfen Sie. Auf friedlicher Schwierigkeit gibt es keine Mobs, also auch keinen Boss.

| Einstellung | Was es ist |
|---|---|
| `arenas` | in welchen Arenen: `[all]` – in allen, `[pvp-1, pvp-2]` – in diesen, leer – nirgends |
| `tier` · `chance` | Stufe und Chance: `common`, `rare`, `epic`, `legendary`, `mythic`; doppelte Chance — doppelt so oft, `0` — nur per Startknopf |
| `mob` · `health` · `damage` · `speed` · `size` | welcher Mob, wie viel Gesundheit, wie hart er schlägt, wie schnell er läuft und wie groß er ist. [So machen Sie einen Boss stärker oder schwächer](#boss-strength) |
| `money` | Geld für alle, nach Schaden geteilt |
| `min-damage-percent` | wer weniger als diesen Prozentsatz Schaden macht, bekommt nichts |
| `start-on` | `all` – in allen markierten gleichzeitig, `random` – jedes Mal in einer davon |
| `no-pvp` | solange der Boss lebt, schlagen sich Spieler in der Arena nicht, damit sie zusammen kämpfen; `false` — sie dürfen es wie immer |
| `abilities` | Tricks: Blitze, wegstoßen, heranziehen, anzünden, vergiften, Diener rufen, Wut am Ende des Kampfes; die Helfer kommen gleich mit dem Boss |
| `ability-seconds` | alle wie viele Sekunden ein Trick kommt |

Das Hologramm `/ibholo create b1 boss` zeigt die Gesundheit des Bosses und die Besten nach Schaden, und wenn er nicht da ist — wie lange man wartet. Befehle: `/mapevents start boss all`, `/mapevents start boss pvp-1`, `/mapevents stop boss all`.

| Boss | Stufe | Leben | Schaden | Minuten | Geld für alle |
|---|---|---|---|---|---|
| Verfaulter Schläger | Gewöhnlich | 200 | 10 | 8 | 1000 |
| Spinnenkönigin | Selten | 400 | 15 | 8 | 4000 |
| Axthäuptling | Episch | 1000 | 20 | 10 | 10000 |
| Sandriese | Legendär | 1500 | 30 | 12 | 20000 |
| Witherkönig | Mythisch | 2000 | 40 | 12 | 40000 |

<p align="center"><a href="images/gallery/1.6.2-bosses.png"><img src="images/gallery/1.6.2-bosses.png" alt="Fünf Bosse: Rang, Leben und Schaden von jedem" width="800"></a><br><sub>Fünf Bosse: Rang, Leben und Schaden von jedem</sub></p>

Schaden 40 tötet einen Spieler ohne Rüstung mit einem Schlag; in Netherit mit Schutz IV kostet ein Schlag etwa 4 Herzen. Ein Trick trifft schwächer als ein Schlag und tötet gut gerüstete Spieler nicht auf einmal aus der Ferne.

Neu in 1.6.2: `leap` springt und schlägt auf, `dash` stürmt auf einen Spieler, `freeze` friert 3 Sekunden ein, `blind` blendet 4, `heal` heilt 5%, `shield` Schild für 4 Sekunden (5-mal weniger Schaden), `fireballs` Feuerbälle, `blink` taucht hinter dir auf. Jeder Trick wird in der Karte des Bosses per Klick ein- und ausgeschaltet.

<p align="center"><a href="images/gallery/1.6.2-boss-card.png"><img src="images/gallery/1.6.2-boss-card.png" alt="Die Karte eines Bosses: alles wird mit der Maus geändert" width="420"></a><br><sub>Die Karte eines Bosses: alles wird mit der Maus geändert</sub></p>

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#boss).

<a id="boss-cmi-bar"></a>
### Lebensleiste von CMI oben: So schaltest du sie aus

Läuft CMI auf dem Server? Es zeigt oben seine eigene Lebensleiste für jeden, den du schlägst: Spieler, Mobs und Bosse. Darum gibt es beim Boss zwei Leisten mit demselben Namen: unsere und die von CMI mit der Zahl in Klammern, wie im Bild. In Duellen und im PvP zeigt unser Plugin oben nichts: Das Leben des Gegners steht über der Schnellleiste und rechts auf der Anzeige.

<p align="center"><img src="images/gallery/1.6.2-two-bars.png" alt="Die Leiste von CMI oben am Bildschirm" width="640"><br><sub>Die Leiste von CMI oben am Bildschirm</sub></p>

**So schaltest du sie aus**

1. Öffne die Datei `plugins/CMI/config.yml`.
2. Drücke Strg+F und suche `HpBarEnabled`. Es steht im Abschnitt `BossBar`.
3. Ändere `true` in `false` und speichere.
4. Gib auf dem Server `/cmi reload` ein.

```yaml
# plugins/CMI/config.yml
BossBar:
  HpBarEnabled: false
```

Die Leiste von CMI verschwindet überall, unsere bleibt. Soll CMI bei normalen Mobs bleiben? Lass `true` stehen und trage die Mobs der Bosse in `HpBarBlackList` ein: `Zombie`, `Spider`, `Vindicator`, `Husk`, `Wither_skeleton`. In Duellen bleibt dann die Leiste von CMI: Die Liste gilt nur für Mobs.

<a id="boss-prizes"></a>
### Belohnungen für den Boss: gemeinsamer Topf und Preise für drei Plätze

Für einen Boss gibt es zwei verschiedene Belohnungen, und sie addieren sich:

| Belohnung | Wer sie bekommt | Wo man sie ändert |
|---|---|---|
| **Der gemeinsame Topf** | alle, die mindestens 1 % des Schadens gemacht haben (`min-damage-percent`). Geteilt nach Schaden | Karte des Bosses → „Geld für alle, nach Schaden“ |
| **Preise für Plätze** | die ersten drei nach Schaden, zusätzlich zu ihrem Anteil | Karte des Bosses → **Preise für drei Plätze** |

**Beispiel.** Im Topf sind 30 000. Sie haben die Hälfte des Schadens gemacht und sind Erster: Sie bekommen 15 000 aus dem Topf und dazu den Preis für Platz 1.

**So stellen Sie die Preise für Plätze ein**

1. `/ibe editor` → **Nächste Seite** → **Boss** → Karte des Bosses → **Preise für drei Plätze**.
2. Klicken Sie auf den ersten, zweiten oder dritten Platz.
3. Füllen Sie aus, was Sie brauchen, der Rest darf leer bleiben:

| Knopf | Was er gibt |
|---|---|
| **Belohnung: Geld** | Geld für diesen Platz. Shift + Klick — Betrag schreiben |
| **Währung** | in welcher Währung: auch Rubine sind möglich. Leer — die Hauptwährung |
| **Preis: Items** | klicken Sie Items im eigenen Inventar an, mit Verzauberungen und Namen |
| **Befehle** | alles andere: ein Privileg, ein Kistenschlüssel, ein Kit. Führt die Konsole aus, `%player%` ist der Sieger |
| **Name des Preises** | ist der Preis ein Befehl, schreiben Sie ihn in Worten, zum Beispiel „VIP für 3 Tage“: Das steht dann im Chat. Leer — im Chat steht „Bonus“ |

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  wither-king:
    prizes:
      1: {money: 10000, currency: "", items: ["NETHERITE_INGOT:2"], commands: ["lp user %player% parent addtemp vip 3d"], text: "VIP für 3 Tage"}
      2: {money: 50, currency: rubies, items: ["GOLDEN_APPLE:4"], commands: []}
      3: {money: 2000, currency: "", items: [], commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- Jeder Boss hat eigene Preise, die fertigen wie die selbst gemachten. Ein leerer Platz gibt nichts; das Geld aus dem Topf kommt trotzdem.
- Von einer älteren Version aktualisiert? Die gemeinsamen Preise sind in die Karte jedes Bosses gewandert, der keine eigenen hatte, nichts ist verloren.
- Der Sieger ist offline oder auf einer anderen Karte? Das Geld kommt sofort, Items und Befehle warten, bis er auf der Karte der Arena ist. Kein Platz im Inventar — die Items kommen in `/ibmail`.
- Die Preise der [Wettbewerbe](#contests) stellt man genauso ein: **Wettbewerbe** → **Preise für drei Plätze**.
- Welche Wörter Befehle verstehen und fertige Beispiele: [hier](#command-words).

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#contest-prizes).

<a id="boss-strength"></a>
### So machen Sie einen Boss stärker oder schwächer

Jeder Boss hat eigene Einstellungen, alles geht mit der Maus. 15 Leute kämpfen, und er fällt zu schnell? Geben Sie ihm mehr Leben. Niemand kann ihn besiegen? Verringern Sie den Schaden.

1. `/ibe editor` → **Nächste Seite** → **Boss** → **Bosse und Zeitplan**.
2. Klicken Sie auf den gewünschten Boss, zum Beispiel den Sandriesen.
3. Klicken Sie auf einen Knopf: Linksklick — mehr, Rechtsklick — weniger. **Shift + Klick — eigene Zahl in den Chat schreiben**, bei großen Zahlen geht das schneller.
4. Neue Zahlen gelten ab dem nächsten Erscheinen. Ist er gerade in der Arena? Klicken Sie auf **Stoppen**, dann auf **Jetzt starten**.
5. Zu viel geändert? **Rückgängig** unten nimmt die letzte Änderung zurück.

| Knopf | Was er ändert |
|---|---|
| **Leben** | wie lange man ihn schlagen muss; bis 1.000.000 |
| **Schaden pro Treffer** | wie stark er zuschlägt. Seine Fähigkeiten nehmen etwa die Hälfte davon. Unter 30 % Leben schlägt er 1,25-mal so stark |
| **Tempo, Zombie: 0.23** | wie schnell er läuft; über 0.35 entkommt man kaum |
| **Größe, 1 — normal** | wie groß er ist; der Name über dem Kopf rückt von selbst höher |
| **Fähigkeiten** | was er kann: Blitze, Wegstoßen, Heranziehen, Anzünden, Vergiften, Helfer rufen, Raserei am Ende. Klick — die gewünschten auswählen |
| **Fähigkeit alle, Sekunden** | je kleiner die Zahl, desto öfter setzt er sie ein |
| **Helfer: welcher Mob** · **Helfer: wie viele** | wer ihm hilft und wie viele, bis 20; 0 — niemand |
| **Minuten** | wie lange er bleibt. Viel Leben gegeben? Dann auch mehr Minuten, sonst geht er lebend |
| **Geld für alle, nach Schaden** | der Preis für alle, geteilt nach Schaden |

**Womit anfangen.** Das sind ungefähre Zahlen. Probieren Sie sie aus und passen Sie sie an Ihre Spieler an:

| Wer in der Arena ist | Leben | Schaden |
|---|---|---|
| 1–3 Spieler, normale Rüstung | 600–1000 | 9–12 |
| 4–8 Spieler | 2000–4000 | 12–18 |
| 10–15 Spieler, verzaubertes Netherit | 5000–10000 | 25–40 |

Das Spiel zählt bei einem Mob etwa zwei Treffer pro Sekunde, egal wie viele Spieler zuschlagen. Mit guten Schwertern sind 900 Leben also etwa eine halbe Minute ununterbrochener Treffer und 6000 etwa 4–5 Minuten. In Wirklichkeit dauert es länger: Die Leute laufen weg, heilen sich und kämpfen gegen die Helfer.

**Eigener Boss:** Klicken Sie in der Liste auf **Neu hinzufügen** und wählen Sie Mob, Namen, Leben und Schaden. Soll nur er erscheinen, schalten Sie bei den anderen **Aktiv** aus. Beim Hinzufügen schreibt man den Namen in beliebiger Sprache: So heißt dann der Boss, den internen Namen für die Datei macht das Plugin selbst. Die Farbe des Namens ist ein eigener Knopf.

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
### Todestruhe (1.6.0)

Nach Zeitplan erscheint in einer PvP-Arena eine Kiste mit Countdown. Ist die Zeit um, öffnet sie sich, und die Items bekommt, wer zuerst da ist. Nehmen kann nur, wer in der Arena ist, und an der Kiste darf gekämpft werden: Genau darum geht es.

**So schalten Sie sie ein**

1. Bauen Sie eine [PvP-Arena](#arena-make). Ohne Arena hat die Kiste keinen Platz.
2. `/ibe editor` → Seite 2 → „Todestruhe“ → „Allgemeine Einstellungen“ → die Arenen: alle oder nur bestimmte.
3. Klicken Sie eine Kistenart an und legen Sie Items aus Ihrem Inventar hinein, jedes mit eigener Chance.
4. „Jetzt starten“ — und schauen Sie es sich an.

| Einstellung | Was es ist | Anfangs |
|---|---|---|
| `arenas` | in welchen Arenen; leer — nirgends | `[all]` |
| `start-on` | `random` — in einer davon, `all` — in allen zugleich | `random` |
| `every-minutes` · `spread-minutes` | alle wie viele Minuten und wie viel zufällig dazu | `180` · `30` |
| `min-players` | wie viele Spieler auf den Maps dieser Arenen online sein müssen | `2` |
| `open-after-seconds` | nach wie vielen Sekunden sie sich öffnet | `120` |
| `stay-minutes` | wie viele Minuten sie offen steht | `5` |

Befehle: `/mapevents start deathchest all`, `/mapevents start deathchest pvp-1`, `/mapevents stop deathchest all`.

**Unterschied zum Airdrop:** Ein Airdrop fällt an einem zufälligen Ort der Map und muss gefunden werden. Die Todestruhe steht in der Arena und muss erkämpft werden.

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#deathchest).

---

<a id="courier"></a>
## 71. Kurier: `/courier` (1.6.0)

Einfache Arbeit für Neulinge. Ein Spieler nimmt ein Paket und trägt es zum Empfänger. Je weiter der Weg, desto mehr Geld.

<p align="center"><a href="images/gallery/1.6.0-courier.png"><img src="images/gallery/1.6.0-courier.png" alt="Der Kurier: der Dorfbewohner, der Empfänger, das Fenster, der Kompass und der Lohn" width="800"></a><br><sub>Der Kurier: der Dorfbewohner, der Empfänger, das Fenster, der Kompass und der Lohn</sub></p>

1. Er klickt den Kurier-Dorfbewohner an oder schreibt `/courier`. Ein zweiter Klick bestätigt.
2. Oben auf dem Bildschirm: ein Pfeil, wie viele Meter und wie viel Zeit noch.
3. Er erreicht den Empfänger, klickt ihn an und bekommt das Geld.

Der Empfänger erscheint von selbst an einem zufälligen Ort der Karte und verschwindet danach. Teleport oder Tod — das Paket ist verloren. Normal sind 5 Pakete am Tag.

**Einschalten**

1. „Kurier“ → „Wo es läuft“ → Karte markieren.
2. Dort ist auch „Dorfbewohner: Kurier“. Ein Dorfbewohner pro Karte genügt. Dasselbe per Befehl: `/ibtrader create kurier courier`.

**Der Kurier im Hub einer Karte.** Der Dorfbewohner darf im Anarchie-Hub und auf Anarchie selbst stehen; beide Welten müssen in derselben Gruppe unter `world-groups` in config.yml sein. Der Spieler nimmt das Paket im Hub, oben auf dem Bildschirm steht, in welche Welt er gehen soll. Ist er dort (Portal, Grube, `/rtp`), erscheint der Empfänger in seiner Nähe und der Pfeil geht an. In der ersten Minute geht das Paket durch einen Teleport in dieser Welt nicht verloren: Der Empfänger erscheint am neuen Ort.

| Einstellung | Was es ist |
|---|---|
| `pay` | `base` wird immer gezahlt, `per-100-blocks` — für je 100 Blöcke, `max` — nie mehr als das |
| `min-distance` · `max-distance` | wie weit der Empfänger sein kann |
| `time` | wie viel Zeit man hat: `base-seconds` plus `seconds-per-100-blocks` |
| `worlds` | in welchen Welten der Empfänger erscheint; leer — das Plugin wählt selbst |
| `per-day` | wie viele Pakete am Tag; 0 — unbegrenzt |
| `lose-on-teleport` · `lose-on-death` | Paket bei Teleport und Tod verlieren |
| `compass` · `bar-color` | der Kompass oben am Bildschirm und seine Farbe. [Ausführlich](#event-compass) |
| `admin-teleport` | der Teleport-Knopf im Chat für Admins |

Jeder Knopf und jede Einstellung: [EDITOR](EDITOR.de.md#courier).

---

<a id="full-backup"></a>
## 72. Volle Sicherung: `/ibe backup` (1.6.0)

Früher wurden nur Kontostände gesichert. Jetzt wird daneben einmal am Tag eine volle Kopie gespeichert: die ganze Datenbank und alle Dateien des Plugins. Das sind Post, Auktion, Clans, Privats, Kisten, Aufgaben, Hologramme, Dorfbewohner, Statuen, Arenen, Tops und Einstellungen.

Es geht gleich mit MySQL und ohne. Die Kopie liegt in `plugins/IBEconomy/backups/full-….zip`.

**Alles zurückholen**

1. Schreiben Sie `/ibe backups` und finden Sie die Kopie nach dem Datum.
2. `/ibe restore full-….zip` und bestätigen.
3. Server neu starten. Alles kommt beim Start zurück, und was vorher da war, wird in `before-restore-….zip` gespeichert.
4. Vor dem Neustart anders überlegt — `/ibe restore cancel`.

```
/ibe backup                                     # jetzt eine Kopie machen
/ibe backups                                    # Liste der Kopien
/ibe restore full-2026-12-29_03-00-00.zip       # alles zurückholen, danach Neustart
/ibe restore cancel                             # Rückholen abbrechen
```

> [!WARNING]
> In der vollen Kopie liegen Ihre Einstellungen samt MySQL-Passwort und Discord-Links. Schicken Sie sie niemandem. Welten und Inventare der Spieler kopiert das Plugin nicht: Dafür braucht man eine gewöhnliche Kopie des Serverordners.

In einem Netzwerk mit gemeinsamer MySQL holen Sie eine Kopie zurück, wenn die anderen Server aus sind.

```yaml
# plugins/IBEconomy/config.yml
backups:
  every-hours: 24
  keep: 7
  full: true            # volle Kopie zusammen mit den Kontoständen
  full-keep: 5          # wie viele davon behalten
  history-days: 30      # wie viele Tage der Verlauf mitkommt, 0 — alles
  files-in-mysql: true  # Kopie der Dateien in der MySQL-Datenbank
```

<a id="mysql-files"></a>
### Kopie der Dateien in MySQL (1.6.0)

Mit `storage.type: mysql` hält das Plugin eine frische Kopie seiner Dateien in der Datenbank: Clans, Auktion, Shops, Händler, Hologramme, Arenen und Einstellungen. Sie liegt in der Tabelle `ibeco_files` und wird alle 10 Minuten, beim Herunterfahren und nach `/ibe backup` erneuert. So genügt eine Sicherung der Datenbank allein (über den Hoster oder phpMyAdmin), um alles zurückzuholen.

**Der Plugin-Ordner ist weg oder Sie sind auf einen anderen Server umgezogen**

1. Installieren Sie das Plugin neu, tragen Sie in `config.yml` dieselbe MySQL-Datenbank ein (im Netzwerk auch den Abschnitt `network`) und starten Sie den Server. Das Geld ist schon da.
2. `/ibe restore mysql` zeigt die Kopien: Datum, Anzahl der Dateien und den fertigen Befehl.
3. Geben Sie den Befehl aus der Liste ein, zum Beispiel `/ibe restore mysql server-1a2b3c`, bestätigen Sie mit `/ibe confirm` und starten Sie den Server neu.
4. Tragen Sie das Token der Webseite und den Discord-Link neu ein: Passwörter, Tokens und Webhooks stehen nicht in der Kopie.

- Geld und alles andere in der Datenbank bleibt, wie es ist. Die jetzigen Dateien werden vorher in `backups/before-restore-files-….zip` gesichert.
- Jeder Plugin-Ordner hat seine eigene Kopie, eine Neuinstallation überschreibt die alte nie. Im Netzwerk beginnt der Name mit dem Servernamen.
- Bei SQLite ist nichts zu tun: `data.db` liegt im selben Plugin-Ordner. Kopieren Sie den ganzen Ordner bei ausgeschaltetem Server oder nutzen Sie `/ibe backup`.

---

<a id="v160-lists"></a>
## 73. 1.6.0: Befehle, Rechte, Platzhalter, Hologramme und Dorfbewohner

**Befehle**

| | | |
|---|---|---|
| `/arena [id]` | Fenster der Arenen; `/arena pvp-1` — direkt in diese | `ibeconomy.arena` |
| `/arena leave` | Arena verlassen | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` | Top der Arena-Kämpfer | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | dasselbe wie `/arena`: Fenster der Arenen; `/pvp pvp-1` — direkt in diese, `/pvp leave` — hinaus | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` | Duelle: Fenster oder gleich die Herausforderung | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | Duell mit Server-Kit: eigene Sachen werden verwahrt und kommen zurück | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | Duell um Geld mit eigenen Sachen, beide behalten das Inventar | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | Duell um alles: der Einsatz und das ganze Inventar des Verlierers | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` | Herausforderung annehmen, ablehnen | `ibeconomy.duel` |
| `/duel test [arena]` | Admin probiert die Duell-Arena allein: Punkte und Anzeige, ohne Einsatz; raus mit `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` | ob Sie im Kampf sind, Neulingsschutz | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` | PvP für sich aus- und einschalten | `ibeconomy.pvp.toggle` |
| `/mapevents` | Ereignisse der Karte: was läuft und wann das Nächste kommt | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` | ein Ereignis starten oder stoppen | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` | Teleport zum Ort, etwa 10 Blöcke davon entfernt | `ibeconomy.mapevents.admin` |
| `/contest` | laufender Wettbewerb und Ihre Punkte | `ibeconomy.contest` |
| `/courier` | ein Paket nehmen | `ibeconomy.courier` |
| `/battleitems` | die Liste der Kampfgegenstände und ihre Rezepte | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` | einem Spieler einen Kampfgegenstand geben | `ibeconomy.battleitems.admin` |
| `/trap` | das Rezept und wie man die Falle benutzt | `ibeconomy.trap` |
| `/trap give <player> [amount]` | einem Spieler die Falle geben | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` | volle Kopie zurückholen; abbrechen | `ibeconomy.admin` |
| `/ibe restore mysql [Name]` | Dateien aus der Kopie in MySQL zurückholen; ohne Namen — die Liste | `ibeconomy.admin` |

**Rechte**

| | | |
|---|---|---|
| `ibeconomy.arena` | alle | Arenen: Eingang, Ausgang, Top |
| `ibeconomy.arena.bypass` | niemand | in eine geschlossene Arena ohne Eingang gehen |
| `ibeconomy.duel` | alle | Duelle um einen Einsatz |
| `ibeconomy.pvp` | alle | `/pvpmode`: Kampf und Neulingsschutz |
| `ibeconomy.pvp.toggle` | niemand | `/pvpmode on` und `/pvpmode off`, nötig ist auch `toggle.enabled` |
| `ibeconomy.combat.bypass` | Admins | Befehle gehen auch im Kampf |
| `ibeconomy.mapevents` | alle | Fenster der Ereignisse |
| `ibeconomy.mapevents.admin` | Admins | `/mapevents start`, `stop` und `tp`, der Teleport-Knopf im Chat |
| `ibeconomy.contest` | alle | Fenster des Wettbewerbs |
| `ibeconomy.courier` | alle | Pakete nehmen |
| `ibeconomy.battleitems` | alle | Kampfgegenstände herstellen, ansehen und benutzen |
| `ibeconomy.battleitems.admin` | Admins | Kampfgegenstände geben |
| `ibeconomy.trap` | alle | die Falle herstellen, ansehen und benutzen |
| `ibeconomy.trap.admin` | Admins | die Falle geben |

**Platzhalter (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_arena%` · `%ibeco_arena_name%` | id der Arena des Spielers oder leer; ihr Name |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` | Kämpfer in seiner Arena; in der Arena mit dieser id, geht von überall |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` | für diesen Besuch: Kills, Tode, Serie, Verdienst |
| `%ibeco_arena_combat%` | Zeile „im Kampf“ oder „Sie können gehen“ |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` | Platz im Wochen-Top, Kills insgesamt, Führender und seine Kills |
| `%ibeco_arenakills_week%` | eigene Kills in Arenen: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` | Platz im Arena-Top |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` | Kills in Duellen: `day`, `week`, `wipe`, `all`; Platz im Duell-Top |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` | ob der Spieler im Kampf ist (`true`/`false`), wie viele Sekunden, mit wem |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` | ob der Spieler im Duell ist, Gegner, seine Gesundheit, Einsatz, Zeit |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | Art des Duells und das Kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` | gewonnene und verlorene Duelle |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` | was jetzt läuft und wann das Nächste kommt; ebenso `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` | Wettbewerb: Punkte, Platz, die ersten drei |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` | Boss: Name, Gesundheit, volle Gesundheit, Ihr Schaden |
| `%ibeco_boss_tier%` (1.6.2) | Stufe des Bosses |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` | die Besten nach Schaden |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` | Kurier: Meter zum Empfänger, Zeit, Pakete heute noch |

Für eine andere Karte hängen Sie sie ans Ende: `%ibeco_boss_next_anarchy%`, `%ibeco_toparena_week_1_name_anarchy%`.

**Hologramme**

```
/ibholo create h1 arena-top            /ibholo create h2 arena-top-day
/ibholo create h3 arena-top-week       /ibholo create h4 arena-top-all
/ibholo create h5 arena-enter          /ibholo create h6 map-events
/ibholo create h7 airdrop              /ibholo create h8 secret-trader
/ibholo create h9 contest              /ibholo create h10 boss
/ibholo create h11 courier             /ibholo create h12 duels-top
```

Eigene Zeilen in jedem Hologramm:

```
{stats:arena-week:10}  {stats:duels-week:10}
{event:airdrop}  {event:trader}  {event:contest}  {event:boss}  {event:arena}
{event:contest:top:3}  {event:boss:top:3}
```

**Dorfbewohner und Statuen**

```
/ibtrader create n1 arena-keeper       # Eingang: Fenster aller Arenen
/ibtrader create n2 arena-exit         # Ausgang aus der Arena
/ibtrader create n3 duelist            # Duelle
/ibtrader create n4 event-keeper       # Ereignisse der Karte
/ibtrader create n5 courier            # Kurier
/ibstatue podium s1 top:kills          # die meisten Kills
/ibstatue podium s2 top:arena          # die Besten in der Arena
/ibstatue podium s3 top:online         # am längsten im Spiel
```

**Aktionen für Menüknöpfe, Hologramme und Dorfbewohner**

```
arena · arena:pvp-1 · arenaleave · duel · mapevents · contest · boss · courier · battleitems · tops:arena · tops:duels
```

Neue Bedingungen für Aufgaben, Erfolge und den Neulingspfad (Feld `type`):

```
arena-kill · duel-win · airdrop · contest · boss · courier
```

<!-- /1.5.4 -->
<p align="center"><a href="#contents">↑ Zum Inhalt</a> · <a href="CONFIG.de.md">Konfigurationshandbuch</a> · <a href="README.de.md">README</a></p>
