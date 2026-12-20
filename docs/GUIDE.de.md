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
| [Installation](#installation) · [Umzug](#moving-in) | **7. [Regionsshop](#region-shop)** | [Top](#top) · [Hologramme](#holograms) · [Begrüßung](#join-greeting) |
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
| **22. [Hauptmenü](#main-menu)** | | |

> [!TIP]
> Jede Funktion hat ihren eigenen Abschnitt in `config.yml` mit `enabled: true/false`. Wert ändern, dann `/ibe reload`. Eine ausgeschaltete Funktion registriert keine Befehle.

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

Ein einzelner Server braucht hier nichts. Für mehrere Server mit gemeinsamem Geld:

1. Eine MySQL- oder MariaDB-Datenbank anlegen.
2. Auf jedem Server: `storage.type: mysql` mit derselben Verbindung, `network.enabled: true` und ein eigener `network.server-name`.
3. Überall dieselben `currencies/`-Dateien und `world-groups`.
4. `network.run-global-tasks: true` auf **genau einem** Server — er führt Steuern, Lotterie, Festgeld und Kreditprüfungen aus.
5. Neu starten. `/ibe info` zeigt „Network: on".

Jede Guthabenänderung ist eine atomare Datenbankanweisung, daher kann Geld weder verloren noch doppelt ausgegeben werden, auch nicht auf zwei Servern gleichzeitig. `sync: database` braucht nichts, `sync: redis` ist sofort. Auf dem Proxy wird nichts installiert. → [Einstellungen](CONFIG.de.md#basics)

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
| Spenden-Shop | `donation-shop.disabled-maps` | `[hub]` | der Shop öffnet sich nicht, außer die Karte hat einen eigenen Abschnitt in `shop.yml` (`shops.hub`) |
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
- Tägliches `/pay`-Limit pro Währung: `pay-limit` (standardmäßig aus).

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

Geld wird beim Handel erneut geprüft; es gelten dieselben Schutzmechanismen wie bei `/pay`. `trade.max-distance: 32` (0 — überall, Geld braucht dieselbe Karte).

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
| `[SellAll]` | Admins (`ibeconomy.sign.create.sellall`) | verkauft das ganze Inventar zu `prices.yml`-Preisen; Zeile 2 leer = alles, oder ein Item. Funktioniert auch mit ausgeschaltetem `/sell` |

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

<a id="bank"></a>
### Bank mit Zinsen

`/bank` — Ersparnisse getrennt vom Guthaben. Shops und `/pay` können sie nicht ausgeben.

- Zinsen alle `interest-interval-minutes`: Ersparnisse × `interest-percent`, aber höchstens `max-interest`.
- AFK-Spieler bekommen nichts, daher funktionieren AFK-Farmen nicht. Mit den Standardwerten zahlt Stufe 3 höchstens 400 pro Stunde.
- `/bank upgrade` kauft die nächste Stufe (mehr Kapazität, mehr Zinsen).

```yaml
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

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Festgeld mit [Vorzeitig schließen]-Button · persönliche Banknote</sub></p>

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

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance buy · /lend zwischen Spielern</sub></p>

→ [Einstellungen: Kredite, Festgeld, Versicherung](CONFIG.de.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Geld verdienen

**Keine Dollar im Hub.** `no-income-maps: [hub]` in `config.yml` — auf diesen Karten lässt sich kartenbezogenes Geld nicht verdienen: `/sell` und sell all, Verkaufsschilder, Händler ohne eigene Karte, Mobs und Erz, Umtausch in Dollar, Kredite, Einlösen von Schecks, Dollar-Promocodes, die Bank und Festgeldanlagen. Rubine (globale Währung) sind nicht betroffen. `[]` — keine Grenze. Im Hub bietet `/exchange` Kartenknöpfe im Chat an (`exchange.credit-maps`). → [Hub und gesperrte Karten](#map-limits)

<a id="playtime-reward"></a>
### Spielzeit-Belohnung

Alle `interval-minutes` **aktiven** Spielens bekommt der Spieler Geld. Länger als `afk-minutes` nichts tun zählt nicht.

```yaml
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

<p align="center">
<a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="380"></a>
<a href="images/gallery/1.1-lottery-daily.png"><img src="images/gallery/1.1-lottery-daily.png" width="380"></a><br>
<sub>Im Hub fragt /daily nach der Karte · Lotterie, tägliche Belohnung und /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Geld für Mobs und Erz

Standardmäßig aus. Geld pro Mob und pro Erz, einmal pro Minute als eine Verlaufszeile; die Actionbar zeigt `+Betrag`.

- **Zahlt nie:** Kreativmodus, Mobs aus Spawnern/Eiern/Zucht, Golems, geteilte Schleime, von Spielern gesetztes Erz, Behutsamkeit.
- `chunk-kill-limit: 30` pro 10 Minuten — Mobfarmen und AFK-Grinding zahlen nicht mehr.
- `hourly-cap: 2000`, `ores-only-in-mines`, Karten, auf denen es zahlt, ein VIP-Bonus (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Minen, die sich auffüllen

Ein Quader, der sich selbst mit Erz füllt, z. B. im Anarchie-Hub. Nur für Admins (`ibeconomy.mine.admin`).

**1. Bereich auswählen** — wie du willst:

| Weg | Wie |
|---|---|
| `/ibmine wand` | eine Goldaxt: Linksklick — Ecke 1, Rechtsklick — Ecke 2 |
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

`/sell hand|all|<Item>`, `/worth [Item]` — Items an den Server verkaufen. Standardmäßig aus.

- Preise in `prices.yml`: Standardpreise plus eigene Preise pro Karte (`0` — auf dieser Karte nicht gekauft).
- Benannte oder verzauberte Items werden nicht gekauft; `daily-limit` begrenzt das Geld pro Tag.
- **Schwankende Preise** (standardmäßig aus): alle `step` verkauften Items senken den Preis um `drop-percent`, nie unter `min-percent`; Preise erholen sich jede Stunde.
- **Jede Karte hat ihren eigenen schwankenden Preis** (1.4.0, `floating.per-map: true`): auf Anarchy verkaufter Weizen wird nur auf Anarchy billiger. Ein [Wirtschafts-Event](#economy-events) kann die `/sell`-Preise erhöhen (`sell-multiplier`).

<a id="referrals"></a>
### Empfehlungen und Promo-Codes

- **Empfehlungen:** ein Neuling tippt `/referral <Einlader>` in der ersten Stunde. Nach 2 Stunden Spielzeit bekommen beide eine Belohnung und deine Befehle laufen. Accounts von einer IP können sich nicht gegenseitig einladen.
- **Promo-Codes** (standardmäßig aus): `/promo START2027` — Betrag, Nutzungen, pro Spieler, Ablaufdatum, Recht, Befehle. → [Einstellungen](CONFIG.de.md#more-features)

<a id="top-rewards"></a>
### Top-Belohnungen der Woche und des Monats

Alle 7 Tage bekommen die drei Spieler, die auf einer Karte am meisten **verdient** haben, 5000 / 3000 / 1000; alle 30 Tage — 15000 / 9000 / 3000. Auf jeder Karte getrennt.

- **Verdient** = Verkauf, Mobs und Erz, tägliche Belohnung, Belohnungen, Lotterie, Kopfgelder, Zinsen, Empfehlungen. Überweisungen von Spielern zählen nicht, ein Platz lässt sich nicht kaufen. `by: balance` rangiert stattdessen nach dem Geld am Ende.
- Preise kommen **aus der Staatskasse** — reicht sie nicht, schrumpft der Preis. Auffüllen: `/treasury add 20000 dollars anarchy`.
- Mehr Plätze: `rewards: [10000, 5000, 3000, 1000, 500]`; ein Tagespreis: `day: {days: 1, rewards: [500]}`; Befehle pro Platz vergeben Ränge oder Items.
- `/toprewards` — Zeiträume, Preise und Restzeit; `/toprewards payout week` zahlt sofort (Admin). Platzhalter `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Beispiel: top-rewards</b></summary>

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
      commands:            # eine Liste pro Platz: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Grundstücke per Block

> Braucht **WorldGuard 7**. Befehle: `/privat`, `/phome`.

Ein Spieler setzt einen Grundstücksblock — um ihn entsteht eine WorldGuard-Region mit dem Spieler als Besitzer (Priorität 10). Jede Karte in `private-blocks.maps` hat eigene Einstellungen und Welten; anderswo ist der Block ein normaler Block.

<p align="center"><a href="images/gallery/1.2.1-privates.png"><img src="images/gallery/1.2.1-privates.png" width="640"></a><br><sub>Grundstücke aller Arten: Besitzer, Größe, Haltbarkeit in Herzen, Anti-Raid-Status, Nummer</sub></p>

### Anarchie und Survival

| | Anarchie | Survival |
|---|---|---|
| Größe | ein Würfel: 5×5×5 ... 31×31×31 | ganze Welthöhe |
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
| Netherit | 31 | 15 | 15 + 1 + 15 | 31×31×31 |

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
| `/privat effects` | Unsichtbarkeit, Resistenz (Rubine), Eile, Tempo, Regeneration, Nachtsicht (Geld) — 1 Stunde im Grundstück |
| `/privat add\|remove <Spieler>` | Mitglieder |
| `/phome [n]` · `/privat sethome` | Teleport zum eigenen Grundstück (5 s stillstehen) |
| `/privat shop` | Grundstücksblöcke kaufen, z. B. im Anarchie-Hub |
| `/privat give <Spieler> <Art>` | Admin: Grundstücksblöcke geben |

<p align="center"><a href="images/gallery/1.2.1-privat-menus.png"><img src="images/gallery/1.2.1-privat-menus.png" width="640"></a><br><sub>/privat shop · Grundstücksmenü · Anti-Raid-Schild · Betreten-/Verlassen-Nachricht</sub></p>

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

`/donateshop` — ein Menü aus `shop.yml`. Jeder Artikel: Slot, Icon, Name, Beschreibung (`%price%`), Preis, Währung, Konsolenbefehle (`%player%`, `%uuid%`), Recht und `once` (ein Kauf pro Spieler). Texte in der Sprache des Spielers: `{t:key}` — eine Zeile aus `lang/*.yml`, `{key:<Vorlage>}` — der Name des Schlüssels dieser Kiste. Kistenschlüssel im Shop sind Items (`... 1 item`).

**Ein Shop pro Karte (1.3.4).** `shops:` in `shop.yml` enthält einen Shop pro Karte: `shops.hub` — nur Ränge (VIP, VIP+, Premium, Deluxe, Legend, Ultra für Rubine, sofort vergeben), `shops.default` — Schlüssel und Kits für jede Karte ohne eigenen Abschnitt, mit dem Kartennamen im Titel; für eine eigene Karte `shops.virus:` usw. hinzufügen. Bezahlt wird auf der Karte des Shops. `/donateshop virus`, ein Button `shop:virus` oder `/ibholo create shop virus` öffnen den Virus-Shop von überall; im Hub für eine andere Karte gekaufte Ware wartet, bis der Spieler sie betritt (`delivery: map`, Ränge — `delivery: now`). `donation-shop.disabled-maps: [hub]` — dort öffnet `shops.default` nicht. Eine alte `shop.yml` (nur `items`) wird beim Start selbst umgestellt: deine Artikel landen in `shops.default`, der Hub-Shop kommt dazu, die alte Datei bleibt als `shop-old.yml`.

**Eigene Shops, Rang-Artikel und Rabatte (1.3.5).** Neben Karten-Shops kann `shops:` Shops mit beliebigem Namen enthalten: `shops.vip:` mit `map: anarchy` ist ein zweiter Shop auf Anarchy (ohne `map:` — die Karte, auf der der Spieler steht). Öffnen mit `/donateshop vip`, einem Button oder NPC `shop:vip` (`/ibtrader set <id> action shop:vip`, aus Citizens `ibe open %player% shop:vip`) oder einem Hologramm `/ibholo create shop vip`. Tab schlägt nur Shops vor, die der Spieler öffnen darf.
- `permission` / `permission-name` am Shop — wer ihn öffnen darf; andere sehen „Dieser Shop ist nur für VIP“.
- `permission` / `permission-name` am Artikel — sichtbar mit „🔒 Nur für Legend“ in der Beschreibung, nicht kaufbar. `hide-locked: true` am Shop versteckt solche Artikel stattdessen (standardmäßig aus).
- `owned-permission: "group.vip"` — wer es schon hat, sieht „✔ Hast du schon“ und zahlt nicht doppelt (bei den Hub-Rängen gesetzt).
- `once: true` — nach dem Kauf zeigt der Artikel „✔ Gekauft“.
- `discounts: {"group.vip": 5, "group.legend": 15}` an Shop oder Artikel — der größte Rabatt des Spielers zählt, der alte Preis ist durchgestrichen. Im Hub ist das ein Rabatt auf den nächsten Rang.
Die neue `shop.yml` enthält Beispiele: `vip` (nur VIP, darin ein Artikel nur für Legend), `legend` (einmalige Artikel), `mixed` (für alle, gemischt Artikel für VIP, Premium, Legend, Rang-Rabatte). Die Beispiele werden einmal von selbst in eine vorhandene `shop.yml` eingetragen (`vip` und `mixed` auf `anarchy`, `legend` auf `survival` — `map:` an deine Karten anpassen oder entfernen); eigene Shops bleiben, gelöschte Beispiele kommen nicht zurück. Der Hub-Shop bekommt ebenso einmal den Rabatt auf den nächsten Rang und „Hast du schon“, wenn er die Standard-Ränge verkauft; deine Preise bleiben.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Rang-Shop: für jeden Rang ein eigener Artikel</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Hologramm-Vorlagen shop-vip, shop-legend und shop-mixed</sub></p>

**Eigener Shop in 4 Schritten (1.3.6).**
1. Kopiere in `shop.yml` einen Shop mit Namen (z. B. `mixed`) unter `shops:` und benenne ihn um, z. B. `prizes:`; setze `map:`, `title: "&aPreise · %map%"` und deine Artikel.
2. `/ibe reload` — das Plugin erstellt die Hologramm-Vorlage `shop-prizes` in `holograms-templates.yml` von selbst (Titel aus dem Shop, Klick öffnet ihn). Farben, Icon und Zeilen änderst du dort wie bei jeder Vorlage.
3. Aufstellen: `/ibholo create shop-prizes`.
4. Ein Shop ohne eigenes `map:` öffnet sich auf der Karte, auf der der Spieler steht. Um ihn aus dem Hub für eine bestimmte Karte zu verkaufen, gib die Karte an: `/ibholo create shop-prizes anarchy` — das Hologramm zeigt Anarchy und öffnet den Shop für Anarchy-Geld (Gekauftes wird auf Anarchy geliefert). Ebenso mit `/donateshop prizes anarchy` oder einem Knopf `shop:prizes:anarchy`.
4. Oder den Shop anders anbinden: Button `/ibholo create button shop:prizes` (zeigt „Preise“), NPC `/ibtrader set <id> action shop:prizes`, Citizens und andere NPC-Plugins — Konsolenbefehl `ibe open %player% shop:prizes`, oder `/donateshop prizes`.
Eine Vorlage wird einmal erstellt: gelöscht kommt sie nicht zurück (Liste `shop-templates-made` am Ende von `holograms-templates.yml`; Namen dort entfernen, um sie neu zu erstellen).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Spenden-Shop · Kredite</sub></p>

**Aktionen (1.4.0).** An einem Artikel in `shop.yml`:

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
| `shop-vip` · `shop-legend` · `shop-mixed` | die Beispiel-Shops aus `shop.yml` in eigenen Farben: goldener VIP-, violetter Legend-, blauer Shop für alle; Klick — dieser Shop (`shop:vip` …) | `/ibholo create shop-vip` |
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
| `balance` · `daily` · `welcome` | **persönlich**: jeder sieht sein Geld, seine Serie, seinen Namen | `/ibholo create balance` |
| `button` | ein Knopf, der ein Menü öffnet | `/ibholo create button shop` |

Alle Buttons nutzen diese eine Vorlage; der Text kommt aus der Aktion (`casino:jackpot` → „Jackpot“, `shop:prizes` → der Shop-Name), das Icon wird selbst gewählt (`icon: auto`). Ändere `button` in `holograms-templates.yml` und alle Buttons ändern sich; für einen Button in anderem Stil kopiere `button` unter neuem Namen (`button-gold`, `needs: action`) und stelle ihn mit `/ibholo create button-gold casino:jackpot` auf.

Beispiel — ein goldener Button: das unter `templates:` in `holograms-templates.yml` einfügen, `/ibe reload`, dann `/ibholo create button-gold casino:jackpot` (oder jede andere Aktion).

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
/ibholo set old line-spacing 0.2                         # der Abstand zwischen Streifen (lines-Modus), in Teilen einer Zeile
/ibholo set old padding-top 0.5                          # Bruchteile gehen: 0.3, 0.5, 1.5 (auch padding-bottom)
```

`world-survival`, `world-anarchy` und `world-hub` sind fertige Schilder über Portalen: animierter Titel, farbiger Hintergrund, Texte in der Serversprache. `world-hub` ist persönlich: es begrüßt jeden Spieler mit Namen und zeigt, wer insgesamt und auf jeder Karte online ist (`%ibeco_online_maps%`). Kopieren Sie eines in `holograms-templates.yml` unter eigenem Namen für Ihre eigene Welt. Im Modus `lines` ist jede Zeile ein eigener Streifen; persönliche Hologramme haben immer einen Hintergrund.

**Viele Zeilen auf einmal und ein feststehendes Hologramm (1.4.2).** `/ibholo text virus add &fErkunde eine neue Welt!\n&eZüge • Boote • Transport\n&aDein Abenteuer beginnt hier!` fügt drei Zeilen mit einem Befehl hinzu (`\n` dazwischen). Mehrere Einstellungen mit einem Befehl: `/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`. Eine Chatnachricht fasst 256 Zeichen — eine lange Liste auf zwei Befehle verteilen. Standardmäßig dreht sich ein Hologramm zu jedem Spieler; `/ibholo set <Name> facing fixed` friert es mit Blick zu Ihrem Standort ein (davor stellen und Befehl eingeben), `facing north|south|east|west` oder eine Gradzahl — nach Himmelsrichtung, `facing vertical` — dreht sich nur nach links und rechts, `facing player` — folgt wieder.

Alle Animationen aus: `holograms.animations: false`. Texte, Farben, Symbole und eigene Vorlagen stehen in `holograms-templates.yml` — jede Zeile kann `{anim:…}`, `{bar:…}`, `{if:…}` und `%Platzhalter%` nutzen; die Datei erklärt alles.

<a id="personal-holograms"></a>
**Persönliche Hologramme**

`balance`, `daily`, `welcome` und jede Vorlage mit `personal: true` zeigen jedem Spieler seine eigenen Zahlen: ein Hologramm, und jeder sieht seinen Kontostand, seine Serie und seinen Namen. Jeder Spieler-Platzhalter funktioniert, auch PlaceholderAPI-Platzhalter anderer Plugins.

<a id="hologram-buttons"></a>
**Klickbare Hologramme und Knöpfe**

Rechtsklick öffnet ein Menü: das Hologramm `top` öffnet das Top, `lottery` — ein Los, `daily` — die Belohnung. Jedes Hologramm: `/ibholo set <Name> click <Aktion>`; ein eigener Knopf: `/ibholo create button <Aktion>`. Ein Top öffnet das Top der Karte, die es zeigt (das Anarchie-Top im Hub öffnet das Anarchie-Top). Klicks auf Wechsel, Ziel, Lotterie, Versicherung und Kopfgeld schicken außerdem Chat-Knöpfe, die den Befehl in die Chatzeile setzen — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` —, der Spieler ergänzt ihn und drückt Enter.

Aktionen: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `account`, `insurance`, `referral`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<Spielerbefehl>`, `console:<Konsolenbefehl mit %player%>`. Dieselben Aktionen öffnen Menüs aus NPCs anderer Plugins: `ibe open %player% <Aktion>`.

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

<a id="public-top"></a>
### Öffentliches Top und Benachrichtigungen

- **Öffentliches Top** — `http://<Server-IP>:8156/` für Spieler: Top aller Zeiten, der Woche und des Tages, Währungs- und Kartentabs, Köpfe. Kein Login, nur Namen und Beträge.
- **Benachrichtigungen** — `+500$` über der Hotbar und ein Ton, wenn Geld eingeht.
- **NPCs und Buttons** — `ibe open %player% bank|top|shop|daily` als Konsolenbefehl aus Citizens, FancyNpcs oder DecentHolograms.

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

- `/eco history <Spieler>` zeigt `#id` in jeder Zeile — Klick oder `/eco undo <id>` macht sie rückgängig (eine Überweisung geht an den Absender zurück).
- `/eco stats 7` — erzeugtes und entferntes Geld nach Typ; das Web-Panel hat Diagramme für Tag, Woche, Monat und Halbjahr.
- `/ibe menu` — Admin-Menü: Spieler, Guthaben, Verlauf, geben und nehmen mit einem Klick.
  - Betrag pro Klick ist `admin-menu.step` (standardmäßig 100): Linksklick — geben, Rechtsklick — nehmen, mit Shift — ×10.
  - **Karte**-Taste (unten rechts, 1.4.4): auf welcher Karte Dollar und anderes Kartengeld gegeben und genommen werden. Linksklick — nächste Karte, Rechtsklick — vorherige; die Beschreibung markiert die gewählte. Die Guthaben im Menü gelten für diese Karte.
  - Der Hub (`no-income-maps`) wird nie angeboten: ist der Spieler im Hub, wird die erste Karte mit Geld gewählt. Rubine und andere globale Währungen sind auf allen Karten gleich.
  - Beispiel: Der Spieler ist im Hub und braucht 1000$ auf Anarchy → `/ibe menu` → sein Kopf → **Karte**, bis „Anarchy“ steht → Shift + Linksklick auf die Dollar.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — Klick macht rückgängig · /ibe menu</sub>
</p>

<a id="backups"></a>
### Backups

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


<a id="template-texts"></a>
### Vorlagentexte und `{t:…}`-Schlüssel

Die Vorlagen von Hologrammen, Händlern und Kisten zeigen Texte über Schlüssel wie `{t:ht-top-title}`. Ein Schlüssel ist eine Zeile aus `lang/<Sprache>.yml` in der Serversprache (`language`; persönliche Hologramme — in der Sprache des Spielers), ein Sprachwechsel übersetzt also alles auf einmal. In den Vorlagendateien steht bei jedem Schlüssel ein Hinweis mit seinem Text: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Schlüssel | Wo |
|---|---|
| `ht-*` | Hologramme (`holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | Händlernamen, Untertitel und die „Klick“-Zeile (`traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | Kistennamen, Seltenheiten, magische Totems (`cases-templates.yml`) |

- **Überall ändern:** den Schlüssel in `plugins/IBEconomy/lang/<Sprache>.yml` suchen, den Text ändern, `/ibe reload`. Alle Hologramme, Händler und Kisten mit diesem Schlüssel ändern sich.
- **Nur an einer Stelle ändern:** statt des Schlüssels einen eigenen Text in die Vorlage schreiben, z. B. `name: "&e&lBergmann Jo"`. Ein eigener Text bleibt in jeder Sprache gleich.
- Updates überschreiben deine Texte nie: das Plugin ergänzt nur fehlende neue Schlüssel.

---

<a id="traders"></a>
## 15. Händler (NPC)

Eigene Händler, ohne Citizens oder andere Plugins: ein Mob — ein Dorfbewohner jedes Berufs und Bioms, ein fahrender Händler, ein Piglin... — steht still, dreht sich zu Spielern, ist unverwundbar und hat einen animierten Namen über dem Kopf. Ein Klick öffnet sein Fenster. Bedrock-Spieler klicken wie gewohnt.

Händler erscheinen auch dort, wo WorldGuard oder ein anderer Schutz Mobs verbietet (`mob-spawning deny` im Hub). Sie lassen sich nicht verschieben, schubsen oder verletzen; wird einer verschoben, kehrt er zurück. Jeder Mob kann Händler sein (`/ibtrader create <id> <Mob>`, Tab zeigt die ganze Liste: zombie, witch, pig, panda...), außer Bossen und Rüstungsständern. Ein Händler brennt nicht in der Sonne (Zombies, Skelette), verwandelt sich nicht in einen anderen Mob (Zombie in Ertrunkenen, Piglin in Zombie, Dorfbewohner in Hexe) und teleportiert sich nicht (Endermen).

**Die Beschriftung über einem Händler** (1.4.1) ist eine Hologramm-Vorlage — `trader` in `holograms-templates.yml`, dort ist jede Einstellung erklärt. Ändern Sie sie, ändern sich alle Händler: Zeilen, Farben, Animationen, Breite, Hintergrund, Größe, Rahmen, sogar persönliche Zeilen mit Platzhaltern. Eigenes Aussehen für einige Händler: den Block `trader` kopieren, umbenennen (`trader-vip`), `/ibe reload` und `/ibtrader set <id> label trader-vip` (`label default` — zurück, `label off` — einfache Beschriftung). In Zeilen: `{trader-name}`, `{trader-name-plain}`, `{trader-subtitle}`, `{trader-hint}`. Der Hinweis unten: `/ibtrader set <id> hint off` — keiner, `hint <Text>` — eigener, `hint on` — nach Modus. Die Vorlage für alle Händler — `traders.label-template` in `config.yml`.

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
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | öffnet Bank, Umtausch, `/realty`, Grundstücksblöcke, Lotterie | action |
| `croupier` | öffnet das [Casino](#casino)-Menü (oder ein Spiel: `action casino:<Spiel>`) | action |
| `coin-merchant` | Gegenstände für [Münzen](#banknotes) im Dorfbewohner-Fenster | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | öffnet [Auktion](#auction), [Post](#mail), [Aufgaben](#quests), [Saisonpass](#season-pass), [Event-Liste](#economy-events); mit Karte: `/ibtrader set <id> action auction:anarchy` | action |
| `shop-clerk` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | öffnet den Spendenshop, eine Kiste (`case:common` — durch deine ersetzen), `/sell`, Kopfgelder, Versicherung, die tägliche Belohnung | action |

Mit einer Karte am Ende öffnet der Angestellte sofort das Menü dieser Karte: `/ibtrader create auk auctioneer anarchy` (auch quest-giver, pass-keeper, shop-clerk, case-keeper, croupier).

<a id="trader-shop"></a>
### Shop — kauft und verkauft für Geld

Gegenstand in die Hand: `/ibtrader additem <id> <Kaufpreis> <Ankaufpreis> [Anzahl] [Vorrat]` (`0` — wird nicht verkauft / nicht angekauft; der Gegenstand wird komplett gespeichert, mit Name und Verzauberungen). `/ibtrader addcommand <id> <Preis> <Befehl>` verkauft einen Befehl — Rang, Kit; Symbol ist der Gegenstand in der Hand.

- Linksklick kauft ein Los, Shift — 8 auf einmal; Rechtsklick verkauft, Shift — alles. Der Knopf unten schaltet Kaufen / Verkaufen um (praktisch auf Bedrock).
- Ein Aufkäufer (`ore-buyer`, `hunter`...) kauft nur an: der Spieler verkauft sein Erz oder seine Beute mit Rechtsklick; ein Linksklick auf so einen Artikel gibt einen Hinweis.
- Geld der Karte, auf der der Händler steht. Käufe gehen in die Staatskasse (`buy-to-treasury`); Ankäufe sind neues Geld oder aus der Staatskasse (`sell-from-treasury`).
- Pro Angebot in `traders.yml`: `stock` und `restock-minutes`, `daily-limit` pro Spieler, `permission`, schwankender Ankaufpreis (`price-drop-percent` je `price-drop-step` verkauft, nie unter `price-min-percent`, erholt sich stündlich).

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

Ein Hologramm oder Knopf kann einen Händler öffnen: `/ibholo set <Name> click trader:<id>`. Aufgestellte Händler werden in `traders.yml` gespeichert, Vorlagen in `traders-templates.yml`, der Vorrat in `traders-state.yml`. → [Einstellungen](CONFIG.de.md#traders) · [Vorlagentexte](#template-texts)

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

`config.yml` enthält den **Standard** für alle Kisten: `cases.animation` auf einem Block, `cases.menu-animation` ohne Block (Hologramm, NPC, `/ibe open`). Jede Kiste kann in `cases-templates.yml` ihre **eigene** `animation:` haben — dann gilt diese, die anderen Kisten behalten den Standard. Die eingebauten Kisten: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Ohne Block funktionieren `roulette`, `wheel`, `blind` und `quad` auch dort; `circle`, `spin` und `beam` werden zu `menu-animation`. Epische und legendäre Preise bekommen ein Feuerwerk und eine Ansage im Chat und in Discord.

| Animation | Was Spieler sehen |
|---|---|
| `circle` (Standard) | Preise kreisen über dem Block und verschwinden nacheinander; der gezogene steigt in die Mitte |
| `spin` | der Gegenstand über dem Block wechselt schnell, wird langsamer und bleibt beim Preis stehen |
| `beam` | aus der Kiste steigt eine Lichtsäule, der Preis fliegt mit einem Blitz nach oben |
| `quad` | um den Spieler erscheinen 4 Truhen und öffnen sich nacheinander; der Preis ist in der letzten |
| `roulette` | ein Roulette-Menü wie in CS:GO (Standard für `menu-animation`) |
| `wheel` | Preise stehen im Kreis im Menü, ein Licht läuft herum und hält beim Preis |
| `blind` | 7 verdeckte Karten — der Spieler wählt eine (nach 20 Sekunden öffnet sich eine von selbst) |

Während einer Animation auf dem Block öffnet sich der Deckel von Truhe, Endertruhe, Shulker oder Fass und schließt sich wieder.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Kistenmenüs, das Rad, Kartenwahl, Öffnen auf dem Block, Schlüssel-Items im Shop und /ibcase keys</sub></p>

<a id="case-look"></a>
### Aussehen einer Kiste

Jede Einstellung unten steht im Abschnitt `cases` der `config.yml` (Standard für alle Kisten) und lässt sich für eine Kiste in `cases-templates.yml` setzen. Eine Zeile in der Kiste gewinnt; keine Zeile — der Standard aus `config.yml`. Sonst überschreiben sich die beiden Dateien nicht.

| Einstellung | Werte |
|---|---|
| `effect` | Partikel um die Kiste: `helix` (Spirale) · `ring` · `vortex` (Wirbel) · `beacon` (Säule) · `sparkle` (Funken) · `flame` · `none`. Standard `ring`; die eingebauten: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | Partikelfarbe `"#RRGGBB"`; leer — die eigene Farbe des Effekts |
| `above` | was über der Kiste schwebt: `none` (nur der Text, Standard) · `key` (der Schlüssel) · `preview` (Preise der Reihe nach) |
| `hologram` | der Text über der Kiste: `true` (Standard) / `false` |
| `animation` | die Öffnungsanimation, siehe Tabelle oben |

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

- Der ganze Inhalt steht in `cases-templates.yml`, Abschnitt `cases`: `price` und `currency` (`dollars` oder `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` und die Liste `rewards`. Danach — `/ibe reload`.
- Eine neue Kiste — kopiere eine Vorlage unter neuem Namen (`vip-case:`), ändere sie und stelle sie auf: `/ibcase create spawn3 vip-case`.
- Einen Gegenstand aus der Hand mit Name und Verzauberungen hinzufügen: `/ibcase additem <Vorlage> <Seltenheit> <Gewicht>`; je größer das Gewicht, desto öfter fällt er — Spieler sehen die Prozente im Menü.
- Aufgestellte Kisten stehen in `cases.yml` (Welt, Block, Vorlage); `/ibcase delete <id>` entfernt eine Kiste, der Block bleibt ein normaler Block.

<a id="case-own"></a>
### Eine eigene Kiste

1. Kopiere eine beliebige Vorlage in `cases-templates.yml` (Abschnitt `cases`) unter einer neuen ID, z. B. `vip-case:`. Die ID schreibst du in Befehlen und Platzhaltern; `name` sehen die Spieler.
2. Setze `name`, `icon`, wie sie geöffnet wird (`key`, `price` + `currency`, `free-every-hours`) und nach Wunsch eigene `animation`, `effect`, `above`. Dann `/ibe reload`.
3. Schau auf **einen beliebigen Block** in 6 Blöcken Entfernung — Truhe, Shulker, Fass, Leuchtfeuer, Statuenblock — und tippe `/ibcase create vipspawn vip-case`.
4. Nimm **ein beliebiges Item** in die Hand — verzaubert, umbenannt, mit Beschreibung, aufgewertet — und tippe `/ibcase additem vip-case epic 5`. Das Item wird komplett gespeichert; wiederhole es für jeden Preis. Geld, Ränge, Schlüssel, Totems und Befehle trägst du in `rewards` von Hand ein.
5. Schlüssel: `/ibcase givekey <Spieler> vip-case 1 item`, im Shop — `ibcase givekey %player% vip-case 1 item`. Platzhalter nutzen dieselbe ID: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Oder bau die ganze Kiste im Spiel, ohne die Datei zu öffnen — alles wird sofort in `cases-templates.yml` gespeichert, kein Reload nötig:

```text
/ibcase template create vip-case                                                               # eine leere Kiste
/ibcase template create vip-case donate                                                        # eine Kopie von donate
/ibcase template set vip-case name &d&lVIP case                                                # was Spieler sehen
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # Symbol, Preis, Schlüssel, Animation, Partikel...
/ibcase template set vip-case animation default                                                # zurück zum Wert aus config.yml
/ibcase template info vip-case                                                                 # Einstellungen und nummerierte Preise
/ibcase template removeitem vip-case 3                                                         # Preis #3 entfernen (Admins sehen die Nummern auch im Kistenmenü)
/ibcase template delete vip-case                                                               # löschen (nur wenn sie auf keinem Block steht)
```

```yaml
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
- **Der Spenden-Shop verkauft Schlüssel-Items** für jede Kiste mit Schlüssel: `ibcase givekey %player% <Vorlage> 1 item` in `shop.yml`. Schlüsselname und Shop-Texte folgen der Sprache des Spielers (`{key:donate}`, `{t:shop-price}`). Ohne `item` gibt der Befehl einen virtuellen Schlüssel — praktisch für Admins, Top-Belohnungen, Promo-Codes und Aufladungen auf der Website.
- Ein aus einer Kiste gewonnener Schlüssel ist **virtuell**: Der Chat schreibt „virtueller Schlüssel“ und sagt, wo er ist (`/ibcase keys`, das Kistenmenü).
- Ein Knopf, Hologramm oder NPC öffnet ein Kistenmenü: `/ibholo set <Name> click case:donate`, `/ibe open <Spieler> case:donate`.

<a id="case-prizes"></a>
### Preise, Ränge und Fairness

- Ein Preis ist ein Gegenstand (aus der Hand gespeichert, mit Name und Verzauberungen), Geld jeder Währung, ein Rang auf Zeit (`{rank: vip, time: 7d}`), ein Schlüssel für eine andere Kiste, ein magisches Totem, EP-Level oder beliebige Befehle.
- Ränge sind LuckPerms-Gruppen in `cases-templates.yml` (`ranks`): Vip, Vip+, Premium, Deluxe, Legend, Ultra mit Gewichten 30–55. Benenne sie um und füge eigene hinzu; ein Rang auf Zeit nutzt `parent addtemp ... accumulate` und verlängert einen vorhandenen.
- Fällt ein Rang, der **niedriger** ist als der des Spielers, wird neu gezogen (`lower-rank: reroll`, Standard). Mit `lower-rank: compensate` bekommt der Spieler das Ausgegebene zurück — Schlüssel oder Geld — und kann noch einmal öffnen.
- Seit 1.3.6 gilt das auch für einen Rang, den der Spieler **schon hat**: er fällt nie doppelt. Im Kisten-Menü steht bei so einem Rang „✔ Hast du schon“ (oder „✔ Du hast einen höheren Rang“) und „Stattdessen gibt es einen anderen Preis“ (mit `compensate` — Schlüssel oder Geld zurück).
- Garantie (`pity`): nach N Öffnungen ohne epischen Preis ist der nächste episch oder besser. `daily-limit` — Öffnungen pro Tag, `free-every-hours` — eine kostenlose Öffnung.
- Der Preis wird vor der Animation gespeichert: verlässt der Spieler das Spiel oder stoppt der Server, bekommt er ihn beim nächsten Betreten.

<a id="totems"></a>
### Totems

Das normale **Totem der Unsterblichkeit** ist ein einfacher Preis. **Magische Totems** wirken, solange sie in der zweiten Hand liegen, und verschwinden nach ihren Tagen (`totems` in `cases-templates.yml`):

| Totem | Wirkung |
|---|---|
| `luck` | Glück und **+20 % Geld** bei `/sell` |
| `miner` | Eile II |
| `night` | Nachtsicht |
| `speed` | Tempo II und Sprungkraft |
| `keeper` | irgendwo im Inventar: beim Tod bleiben Sachen und EP, das Totem zerbricht |

Totems kann man nicht werfen oder platzieren. Von Hand geben: `/ibcase givetotem <Spieler> luck 3`.

Aufgestellte Kisten werden in `cases.yml` gespeichert, Inhalt und Preise in `cases-templates.yml`. → [Einstellungen](CONFIG.de.md#cases) · [Vorlagentexte](#template-texts)

---

<a id="casino"></a>
## 17. Casino

Neun Spiele in einem Menü: `/casino` öffnet ein Fenster mit einem schönen Symbol für jedes Spiel — ein Klick öffnet das Spiel. Das Casino ist **standardmäßig aus** (`casino.enabled: false`): Es ist Glücksspiel, schalte es nur ein, wo deine Regeln es erlauben. Jedes Spiel lässt sich einzeln abschalten und hat eigenen Befehl, Aliase, Währung, Einsatzgrenzen und Schnelleinsatz-Knöpfe.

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
| `/ah sell 40 rubies` · `/ah sell 40 16 rubies` | Für Rubine (jede Währung aus `auction.currencies`). |
| `/ah bid 1000` · `/ah bid 10 rubies` | Eine Auktion mit Geboten: Startpreis 1000, läuft `bid-duration-hours` (24). |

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

`/mail` (auch `/parcels`) — der Briefkasten. Hierher kommen Gekauftes, das nicht passte, entfernte und abgelaufene Angebote, gewonnene Auktionen und Pakete. Jeder Gegenstand gehört zu einer Karte: abholen geht nur dort (im Hub siehst du, wo er wartet). Klick — nehmen, Trichter — alles nehmen, eine Notiz wirft der Rechtsklick weg. Beim Betreten sieht der Spieler, wie viele Gegenstände warten.

`/mail send <Spieler> [Notiz]` — den Gegenstand in deiner Hand einem Spieler (auch offline) auf der Karte schicken, auf der du stehst. `parcels: false` schaltet Pakete ab.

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

Rechte: `ibeconomy.auction` (alle) — `/ah` und `/mail`; `ibeconomy.auction.admin` (op) — `/ah admin`.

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

`/quests` (auch `/tasks`) — jeden Tag bekommt ein Spieler `daily-count` (3) Aufgaben und jede Woche `weekly-count` (2) aus dem Pool in `config.yml`. Jeder Spieler hat seine eigenen; sie bleiben den ganzen Tag oder die ganze Woche gleich. Eine erledigte Aufgabe zahlt sofort: Geld auf der Karte, auf der sie erledigt wurde, Befehle und Saisonpass-EP.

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

```yaml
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

Events nach Zeitplan: an bestimmten Tagen und Stunden wirken Multiplikatoren. Start und Ende werden im Chat angekündigt. Die Beispiele in `config.yml` sind aus — schalte die gewünschten ein.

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

**Was Spieler sehen**
- **Server und Client 1.21.6 oder neuer** — ein echtes Minecraft-Fenster (Dialog) mit Tasten in Spalten. **Geld überweisen** öffnet ein Formular mit den Feldern „Spielername“ und „Betrag“ und der Taste **Bestätigen**. Kein Ressourcenpaket nötig.
- **Alle anderen** — Server unter 1.21.6, alter Client über ViaVersion, Bedrock-Spieler — bekommen ein Truhenmenü mit denselben Tasten. Eine Taste mit Feldern setzt den Befehl in die Chatzeile.
- Läuft auf Paper, Purpur, Folia, Spigot und Hybriden (Youer, Mohist, Arclight): das Fenster öffnet der Vanilla-Befehl `/dialog`.

**Funktionsfenster.** Ab 1.21.6 öffnen die Tasten auch Fenster: **Bank** (Stufe, Guthaben, Zinsen, einzahlen / abheben mit Betragsfeld, alles, Stufe erhöhen), **Festgeld** (Pläne, Einlage eröffnen — Plan aus Liste, Betrag eintippen, schließen), **Umtausch** (Paar aus Liste und Betrag), **Lotterie**, **Versicherung**, **Kopfgelder**, **Gemeinschaftskonten**, **Serverziele**, **tägliche Belohnung**, **Top**. `/bank` öffnet auch das Bankfenster. Bildschirme mit Items bleiben Truhen. `menu.dialog-screens: false` — alte Menüs.

**Admin-Bereich** — `/ibmenu admin` oder die Taste **Verwaltung** unten (Recht `ibeconomy.menu.admin`, OPs haben es): Spieler, Geld geben / abziehen / setzen (Formular), Spielerverlauf, Staatskasse, Hologramme, Händler, Sicherung, Update-Prüfung, Neuladen. Jede Taste braucht zusätzlich ihr eigenes Recht.

**„≡ Hauptmenü“-Taste (1.4.4).** Truhenmenüs, die aus dem Hauptmenü geöffnet werden — Bank, Verlauf, die Spielerliste des Admin-Menüs, Shops, Listen — haben unten links einen Kompass: ein Klick zurück ins Hauptmenü, in denselben Bereich (normal oder **Verwaltung**), aus dem man kam. Beispiel: **Verwaltung** → **Spieler** → Köpfe → Kompass → wieder im Admin-Bereich. Im Fenster der Spielerguthaben führt der Pfeil weiterhin zur Spielerliste. Die Taste nimmt nur einen freien Platz; aus mit `menu.home-button: false`.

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

**Eigene Tasten** — in `config.yml` → `menu.buttons` (und `menu.admin.buttons`):
```yaml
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

Kürzer gewünscht? `menu.command: menu` oder `menu.aliases: [menu, m]` — dann geht auch `/menu` (wenn kein anderes Plugin es nutzt).

→ [Einstellungen](CONFIG.de.md#main-menu)

---

<p align="center"><a href="#contents">↑ Zum Inhalt</a> · <a href="CONFIG.de.md">Konfigurationshandbuch</a> · <a href="README.de.md">README</a></p>
