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
| [Währungen](#currencies) · [Karten](#maps) · [Umtausch](#exchange) | **9. [Spiele und Community](#games-and-community)** | [Zweitaccount-Schutz](#alt-protection) · [Rückgängig, Statistik](#undo-and-stats) |
| [Geld zwischen Karten](#map-transfer) · [Saisons](#seasons) | [Kopfgeld](#bounties) · [Lotterie](#lottery) · [Ziele](#server-goals) | [Backups](#backups) · [Updates](#update-check) |
| **3. [Zahlen und Handeln](#paying-and-trading)** | **10. [Shops und Spenden](#shops-and-donations)** | **13. [Discord und Web-Panel](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Schilder](#signs) · [Konten](#shared-accounts) | [Spenden-Shop](#donation-shop) · [Aufladung](#website-top-up) | **14. [Sprachen, Befehle, API](#languages-and-api)** |
| **4. [Bank und Geldwerkzeuge](#bank-and-money-tools)** | [Abos](#subscriptions) | **15. [Händler (NPC)](#traders)** |
| [Bank](#bank) · [Banknoten](#banknotes) · [Kredite](#loans) · [Versicherung](#insurance) | | [Shop](#trader-shop) · [Dorfbewohner-Fenster](#trader-merchant) · [Angestellte](#trader-clerks) |
| **5. [Geld verdienen](#earning-money)** | | |
| [Spielzeit](#playtime-reward) · [Täglich](#daily-reward) · [Mobs und Erz](#mobs-and-ore) | | |
| [Minen](#mines) · [/sell](#sell) · [Top-Belohnungen](#top-rewards) | | |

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
- **Münzwurf** — `/coinflip <Spieler> <Betrag>`, ein 50/50-Duell; der Gewinner zahlt eine Gebühr. Standardmäßig aus.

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

`/donateshop` — ein Menü aus `shop.yml`. Jeder Artikel: Slot, Icon, Name, Beschreibung (`%price%`), Preis, Währung, Konsolenbefehle (`%player%`, `%uuid%`), Recht und `once` (ein Kauf pro Spieler).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Spenden-Shop · Kredite</sub></p>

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

Alle `every-days` Tage zahlen Spieler mit einem Recht `amount` + `per-unit` × eine Zahl aus PlaceholderAPI — Grundstücksmiete nach Größe, eine VIP-Gebühr. Zu wenig Geld — `on-fail`-Befehle (Rang entfernen) und ein erneuter Versuch. `/subscriptions` zeigt, was abgebucht wird.

<details>
<summary><b>Beispiel: Grundstücksmiete</b></summary>

```yaml
subscriptions:
  enabled: true
  list:
    claim-rent:
      name: "Grundstücksmiete"
      permission: "griefprevention.createclaims"
      unit-placeholder: "%griefprevention_claims%"
      per-unit: 50
      every-days: 7
      on-fail: ["msg %player% Die Grundstücksmiete ist nicht bezahlt!"]
```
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
| `toprewards` | Preise der Woche und des Monats, Zeit bis zur Auszahlung | `/ibholo create toprewards` |
| `halloffame` | Top 3 der letzten Saison | `/ibholo create halloffame anarchy` |
| `bounties` | die 5 höchsten Kopfgelder | `/ibholo create bounties` |
| `treasury` · `economy` | Staatskasse · alles Geld, der Reichste, heute verdient | `/ibholo create economy` |
| `exchange` · `realty` | Wechselkurse · Häuser auf dem Markt | `/ibholo create realty` |
| `event` | ein Countdown, dann „Hat begonnen!" | `/ibholo create event 2026-12-31 20:00 Neujahr` |
| `info` | eigene Zeilen: Regeln, News | `/ibholo create rules info Regeln` |
| `balance` · `daily` · `welcome` | **persönlich**: jeder sieht sein Geld, seine Serie, seinen Namen | `/ibholo create balance` |
| `button` | ein Knopf, der ein Menü öffnet | `/ibholo create button shop` |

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
/ibholo set mine-1 scale default            # zurück zur Vorlage
```

Alle Animationen aus: `holograms.animations: false`. Texte, Farben, Symbole und eigene Vorlagen stehen in `holograms-templates.yml` — jede Zeile kann `{anim:…}`, `{bar:…}`, `{if:…}` und `%Platzhalter%` nutzen; die Datei erklärt alles.

<a id="personal-holograms"></a>
**Persönliche Hologramme**

`balance`, `daily`, `welcome` und jede Vorlage mit `personal: true` zeigen jedem Spieler seine eigenen Zahlen: ein Hologramm, und jeder sieht seinen Kontostand, seine Serie und seinen Namen. Jeder Spieler-Platzhalter funktioniert, auch PlaceholderAPI-Platzhalter anderer Plugins.

<a id="hologram-buttons"></a>
**Klickbare Hologramme und Knöpfe**

Rechtsklick öffnet ein Menü: das Hologramm `top` öffnet das Top, `lottery` — ein Los, `daily` — die Belohnung. Jedes Hologramm: `/ibholo set <Name> click <Aktion>`; ein eigener Knopf: `/ibholo create button <Aktion>`. Ein Top öffnet das Top der Karte, die es zeigt (das Anarchie-Top im Hub öffnet das Anarchie-Top). Klicks auf Wechsel, Ziel, Lotterie, Versicherung und Kopfgeld schicken außerdem Chat-Knöpfe, die den Befehl in die Chatzeile setzen — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` —, der Spieler ergänzt ihn und drückt Enter.

Aktionen: `bank`, `top`, `history`, `shop`, `pay`, `daily`, `lottery`, `goals`, `realty`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `account`, `insurance`, `referral`, `trader:<id>`, `command:<Spielerbefehl>`, `console:<Konsolenbefehl mit %player%>`. Dieselben Aktionen öffnen Menüs aus NPCs anderer Plugins: `ibe open %player% <Aktion>`.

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

---

<a id="traders"></a>
## 15. Händler (NPC)

Eigene Händler, ohne Citizens oder andere Plugins: ein Mob — ein Dorfbewohner jedes Berufs und Bioms, ein fahrender Händler, ein Piglin... — steht still, dreht sich zu Spielern, ist unverwundbar und hat einen animierten Namen über dem Kopf. Ein Klick öffnet sein Fenster. Bedrock-Spieler klicken wie gewohnt.

Händler erscheinen auch dort, wo WorldGuard oder ein anderer Schutz Mobs verbietet (`mob-spawning deny` im Hub). Sie lassen sich nicht verschieben, schubsen oder verletzen; wird einer verschoben, kehrt er zurück.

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
| `coin-merchant` | Gegenstände für [Münzen](#banknotes) im Dorfbewohner-Fenster | merchant |

<a id="trader-shop"></a>
### Shop — kauft und verkauft für Geld

Gegenstand in die Hand: `/ibtrader additem <id> <Kaufpreis> <Ankaufpreis> [Anzahl] [Vorrat]` (`0` — wird nicht verkauft / nicht angekauft; der Gegenstand wird komplett gespeichert, mit Name und Verzauberungen). `/ibtrader addcommand <id> <Preis> <Befehl>` verkauft einen Befehl — Rang, Kit; Symbol ist der Gegenstand in der Hand.

- Linksklick kauft ein Los, Shift — 8 auf einmal; Rechtsklick verkauft, Shift — alles. Der Knopf unten schaltet Kaufen / Verkaufen um (praktisch auf Bedrock).
- Ein Aufkäufer (`ore-buyer`, `hunter`...) kauft nur an: der Spieler verkauft sein Erz oder seine Beute mit Rechtsklick; ein Linksklick auf so einen Artikel gibt einen Hinweis.
- Geld der Karte, auf der der Händler steht. Käufe gehen in die Staatskasse (`buy-to-treasury`); Ankäufe sind neues Geld oder aus der Staatskasse (`sell-from-treasury`).
- Pro Angebot in `traders.yml`: `stock` und `restock-minutes`, `daily-limit` pro Spieler, `permission`, schwankender Ankaufpreis (`price-drop-percent` je `price-drop-step` verkauft, nie unter `price-min-percent`, erholt sich stündlich).

<a id="trader-merchant"></a>
### Dorfbewohner-Fenster — Ware gegen Ware

Nimm in die Hand, was der Spieler bekommt: `/ibtrader addtrade <id> <Preis> [Preis2] [Limit]`. Ein Preis ist `DIAMOND:2`, `EMERALD:5` oder IB-Economy-Münzen `coin:10x5` — 5 Münzen zu 10 der Karte des Händlers.

<a id="trader-clerks"></a>
### Angestellte — öffnen ein Menü

`/ibtrader set <id> action bank` — ein Klick öffnet die Bank (jede [Aktion](#hologram-buttons)): Bankier, Geldwechsler, Makler, Lotterieverkäufer.

### Aussehen und Verwaltung

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7Zeile unter dem Namen
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [Spieler]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

Ein Hologramm oder Knopf kann einen Händler öffnen: `/ibholo set <Name> click trader:<id>`. Alles wird in `traders.yml` gespeichert, der Vorrat in `traders-state.yml`. → [Einstellungen](CONFIG.de.md#traders)

<p align="center"><a href="images/gallery/1.3.0-traders.png"><img src="images/gallery/1.3.0-traders.png" width="620"></a><br><sub>Händler aus den Vorlagen: Läden, Angestellte, Münzhändler</sub></p>

---

<p align="center"><a href="#contents">↑ Zum Inhalt</a> · <a href="CONFIG.de.md">Konfigurationshandbuch</a> · <a href="README.de.md">README</a></p>
