<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · **Deutsch** · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · [中文](README.zh.md)

**Konfigurationshandbuch, jede Einstellung erklärt:** [English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a></p>

<p align="center">
  <a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" alt="Kontostand auf jeder Map" height="110"></a>
  <a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" alt="Transaktionsverlauf" height="110"></a>
  <br>
  <a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" alt="Bank" height="190"></a>
  <a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" alt="Scheck" height="190"></a>
  <a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" alt="Reichste Spieler" height="190"></a>
</p>

# IB Economy

Ein Economy-Plugin mit mehreren Währungen für Minecraft-Server. Eine Hauptwährung für Shops und Jobs, beliebig viele weitere Währungen (zum Beispiel eine Spendenwährung), eigene Kontostände pro Karte, eine Bank mit Zinsen, Schecks, Währungstausch, Gemeinschaftskonten, Schutz vor Dupes, Sicherungen und ein Web-Panel. Kostenlos nutzbar; der Quellcode ist zum Lesen offen, Kopieren und Ändern nur mit Erlaubnis des Autors.

## Funktionen

- **Mehrere Währungen.** Jede Währung ist eine Datei in `currencies/`: Name, Symbol, Nachkommastellen, Startguthaben, Limits, Überweisungsgebühr, Wartezeit, eigener Befehl (`/rubies`).
- **Kontostände pro Karte.** Welten werden zu Karten gruppiert (Survival, Anarchy, Hub...). Eine Währung kann auf jeder Karte einen eigenen Stand haben oder einen für den ganzen Server. Geld bleibt auf seiner Karte: Überweisungen, Bank, Gemeinschaftskonten und Schecks wirken nur innerhalb einer Karte, auf Anarchie verdientes Geld lässt sich also nicht im Survival ausgeben.
- **Vault und VaultUnlocked.** Shops, Jobs, Auktionen und Märkte nutzen die Hauptwährung über Vault; VaultUnlocked-Plugins sehen alle Währungen.
- **Belohnung für Spielzeit.** Alle N Minuten aktiven Spiels gibt es Geld (AFK zählt nicht). Unterschiedliche Beträge per Berechtigung.
- **Bank mit Zinsen.** Ersparnisse getrennt von der Geldbörse, Stufen mit Kapazität und Zinsen. Abschaltbar. AFK-Spieler bekommen keine Zinsen.
- **Schecks.** `/withdraw 1000` macht aus Geld einen Gegenstand. Jeder Scheck wirkt nur einmal, eine duplizierte Kopie ist wertlos.
- **Tausch.** `/exchange rubies dollars 5` zu deinen Kursen, nur in erlaubte Richtungen.
- **Gemeinschaftskonten.** Clan- oder Stadtkonten mit Besitzer und Mitgliedern.
- **Anomalie-Schutz.** Admins werden gewarnt, wenn ein Spieler in kurzer Zeit zu viel erhält; optional automatisches Einfrieren.
- **Schutz vor Zweitaccounts.** Neue Spieler können Geld (`/pay`, Schecks, Gemeinschaftskonten) erst nach `pay.min-playtime-minutes` Minuten Spielzeit weitergeben (Standard 60), so können Zweitaccounts keinen Hauptaccount füttern.
- **Sicherungen.** Automatische CSV-Sicherungen aller Kontostände, Wiederherstellung mit einem Befehl: `/ibeconomy restore`.
- **Web-Panel.** Nur-Lese-Ansicht im Browser: Summen, Bestenliste, Kontostände und Verlauf eines Spielers. Anmeldung per Token.
- **Discord.** Große Überweisungen und Admin-Aktionen per Webhook in einen Kanal.
- **Funktioniert neben CMI, EssentialsX und anderen.** Siehe [Kompatibilitätsmodus](#kompatibilitätsmodus).
- **Import** aus CMI, XConomy, TheNewEconomy, EasyEco, EssentialsX, PlayerPoints und jeder Vault-Economy.
- **10 Sprachen**: Englisch, Russisch, Ukrainisch, Deutsch, Spanisch, Französisch, Polnisch, Portugiesisch, Türkisch, Chinesisch. Jeder Spieler kann Nachrichten in der Sprache seines Spiels sehen.
- **Folia** vom ersten Tag an.
- **Servernetzwerke** (BungeeCord, Velocity, Waterfall): eine Einstellung schaltet gemeinsames Geld auf allen Servern ein. Standardmäßig aus — ein einzelner Server braucht kein MySQL.
- **Serverkasse (1.1).** Steuern, Gebühren und Verluste verschwinden nicht, sondern landen in der Kasse; daraus zahlen Admins Preise und Kredite.
- **Finanzen (1.1).** Kredite mit Zinsen und Verzugsstrafe, Festgeld, Vermögenssteuer, Inaktivitätssteuer, `/eco undo` und Wirtschaftsstatistik.
- **Spielmechaniken (1.1).** Geldverlust beim Tod auf gewählten Karten, Kopfgelder, tägliche Belohnung mit Serie, Lotterie, Münzwurf.
- **Handel (1.1).** `/sell` und `/worth` mit Preisen pro Karte und Tageslimit, Shop für die Spendenwährung, wiederkehrende Zahlungen (Grundstücksmiete, VIP-Beitrag), persönliche Schecks, physische Münzen mit Dupe-Schutz.
- **Integrationen (1.1).** Clan- und Stadtkasse (SimpleClans, Towny...), Discord-Bot-Befehle über DiscordSRV, `/ibe open` für NPCs und Hologramme, Kartennamen pro Sprache, ActionBar und Ton bei Einnahmen, tägliches Überweisungslimit.
- **Handel (1.1.2).** Sicheres `/trade`-Fenster für Items und Geld, Shop-Schilder `[Buy]` `[Sell]` `[Trade]` wie in EssentialsX, `/pay`-Menü mit Spielerköpfen, schwankende `/sell`-Preise.
- **Spenden (1.1.2).** Aufladung über die Website: der Shop verkauft nur die Spendenwährung und führt einen Konsolenbefehl aus; Spieler können ihn nicht nutzen, dieselbe Zahlung wird nie doppelt gutgeschrieben.
- **Bestenlisten (1.1.2).** Eingebaute Top-Hologramme (gesamt, Woche, Tag), eine öffentliche Top-Seite auf eigenem Port, Diagramme im Web-Panel.
- **Saisons (1.2.0).** Vor einem Karten-Wipe sichert das Plugin alle Kontostände und speichert die Rangliste der Karte als Saison: `/halloffame anarchy`, `/baltop anarchy season 1`.
- **Geld zwischen Karten (1.2.0).** `/mapmoney` verschiebt dein eigenes Geld auf erlaubten Routen auf eine andere Karte, mit Gebühr (z. B. 30 %), nur in eine Richtung.
- **Regionsmarkt (1.2.0).** WorldGuard-Regionen (Häuser) für das Geld ihrer Karte verkaufen oder vermieten: `/realty`.
- **Verdienst und Minen (1.2.0).** Geld für Mobs und Erz mit Schutz gegen Missbrauch, Minen, die sich selbst auffüllen, Einkommensteuer.
- **Gemeinschaft (1.2.0).** Serverziele (Crowdfunding), Empfehlungen mit IP-Prüfung, Versicherung gegen Geldverlust beim Tod, Kredite zwischen Spielern, Schutz vor Zweitkonten, Promo-Codes (fertig, aus).
- **Bedrock (1.2.0).** Geyser/Floodgate-Spieler bekommen Formulare mit Knöpfen statt Truhenmenüs.
- **Top-Belohnungen (1.2.1).** Jede Woche und jeden Monat bekommen die 3 Spieler mit dem höchsten Verdienst jeder Karte automatisch Preise aus der Kasse (standardmäßig 5000 / 3000 / 1000); Admins füllen die Kasse mit `/treasury add` auf.
- **Grundstücke per Block (1.2.1).** Gold- oder Diamantblock setzen — eine WorldGuard-Region entsteht darum. Hologramme, Haltbarkeit, Raids, bezahlter Anti-Raid-Schild, versteckte Grundstücke und Effekte für Rubine, `/phome`; eigene Einstellungen für Anarchie und Survival.
- **[SellAll]-Schild (1.2.2).** Ein Klick verkauft alles im Inventar zu den Preisen aus `prices.yml`, wie `/sell all` — stell es neben eine Mine.
- **Auto-Aufsammeln in Minen (1.2.2).** In Minen landet alles, was aus einem Block fällt, direkt im Inventar des Spielers, der ihn abgebaut hat — niemand daneben kann es nehmen.

## Screenshots

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Kontostand auf jeder Map"><br><sub>Kontostand auf jeder Map</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Belohnung für Spielzeit"><br><sub>Belohnung für Spielzeit</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Reichste Spieler"><br><sub>Reichste Spieler</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Bank"><br><sub>Bank</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Scheck"><br><sub>Scheck</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Scheck einlösen"><br><sub>Scheck einlösen</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="Transaktionsverlauf"><br><sub>Transaktionsverlauf</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Wechselkurse"><br><sub>Wechselkurse</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Admin-Menü"><br><sub>Admin-Menü</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Gemeinsame Konten"><br><sub>Gemeinsame Konten</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Plugin-Info"><br><sub>Plugin-Info</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Platzhalter im Scoreboard"><br><sub>Platzhalter im Scoreboard</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/14-discord-bot.png" alt="Discord-Bot: !balance und !top"><br><sub>Discord-Bot: !balance und !top</sub></td><td align="center" width="50%"><img src="images/screenshots/13-discord-notifications.png" alt="Discord: große Überweisungen und Admin-Aktionen"><br><sub>Discord: große Überweisungen und Admin-Aktionen</sub><br><br><img src="images/screenshots/15-pay-confirm.png" alt="Bestätigung einer großen Überweisung"><br><sub>Bestätigung einer großen Überweisung</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/16-eco-stats.png" alt="Wirtschaftsstatistik: /eco stats"><br><sub>Wirtschaftsstatistik: /eco stats</sub></td><td align="center" width="50%"><img src="images/screenshots/17-discord-top-maps.png" alt="Discord: !top für mehrere Karten"><br><sub>Discord: !top für mehrere Karten</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/18-history-undo.png" alt="Verlauf: Zeile anklicken zum Rückgängigmachen"><br><sub>Verlauf: Zeile anklicken zum Rückgängigmachen</sub></td><td align="center" width="50%"><img src="images/screenshots/21-term-deposits.png" alt="Festgeld mit Knopf [Vorzeitig schließen]"><br><sub>Festgeld mit Knopf [Vorzeitig schließen]</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/19-donation-shop.png" alt="Spenden-Shop"><br><sub>Spenden-Shop</sub></td><td align="center" width="50%"><img src="images/screenshots/20-personal-banknote.png" alt="Persönlicher Scheck"><br><sub>Persönlicher Scheck</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/22-loan.png" alt="Kredite"><br><sub>Kredite</sub></td><td align="center" width="50%"><img src="images/screenshots/23-lottery.png" alt="Lotterie"><br><sub>Lotterie</sub><br><br><img src="images/screenshots/24-daily-sell.png" alt="Tägliche Belohnung und /sell"><br><sub>Tägliche Belohnung und /sell</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/26-trade-window.png" alt="Sicherer Handel: beide Hälften des Fensters"><br><sub>Sicherer Handel: beide Hälften des Fensters</sub></td><td align="center" width="50%"><img src="images/screenshots/25-trade-request.png" alt="Handelsanfrage mit Buttons"><br><sub>Handelsanfrage mit Buttons</sub><br><br><img src="images/screenshots/27-trade-amount.png" alt="Eigenen Betrag eingeben"><br><sub>Eigenen Betrag eingeben</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/28-hologram-top.png" alt="Hologramm: reichste Spieler"><br><sub>Hologramm: reichste Spieler</sub></td><td align="center" width="50%"><img src="images/screenshots/29-hologram-week.png" alt="Hologramm: Top-Verdiener der Woche"><br><sub>Hologramm: Top-Verdiener der Woche</sub><br><br><img src="images/screenshots/30-hologram-day.png" alt="Hologramm: Top-Verdiener heute"><br><sub>Hologramm: Top-Verdiener heute</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/31-sign-buy.png" alt="[Buy]-Schild"><br><sub>[Buy]-Schild</sub></td><td align="center" width="50%"><img src="images/screenshots/32-sign-trade.png" alt="[Trade]-Schild an einer Kiste"><br><sub>[Trade]-Schild an einer Kiste</sub></td></tr>
</table>

## Voraussetzungen

| | |
|---|---|
| Server | Spigot, Bukkit, Paper, Purpur, Folia, Youer (und andere Bukkit-kompatible Hybride) |
| Minecraft | 1.21.x und 26.x — jeder Build wird automatisch auf Paper 1.21.11 und dem neuesten Paper 26.x gestartet |
| Java | 21 oder neuer (Minecraft-26.x-Server laufen auf Java 25) |
| Optional | Vault oder VaultUnlocked, PlaceholderAPI |

## Installation

1. Lege `IBEconomy-<Version>.jar` in `plugins/`.
2. Installiere Vault oder VaultUnlocked, wenn deine Shops und Jobs Vault nutzen (fast alle tun das).
3. Starte den Server. Das Plugin erstellt `plugins/IBEconomy/` mit `config.yml`, `currencies/` und `lang/`.
4. Trage deine Karten in `world-groups` und die Sprache in `language` ein, dann `/ibeconomy reload`.

Ist ein anderes Economy-Plugin installiert (CMI, EssentialsX, EasyEco...), lies zuerst den [Kompatibilitätsmodus](#kompatibilitätsmodus).

## Umzug von einem anderen Plugin

1. Installiere IB Economy neben dem alten Plugin.
2. Starte den Server und führe einen dieser Befehle aus:
   - `/ibe import easyeco` — Kontostände und Karten aus EasyEco (Karten werden übernommen, wenn `world-groups` leer ist);
   - `/ibe import essentials` — aus EssentialsX `userdata`;
   - `/ibe import playerpoints rubies` — PlayerPoints in die Währung rubies;
   - `/ibe import vault CMI` — aus jedem in Vault registrierten Economy-Plugin.
   - `/ibe import cmi`, `/ibe import xconomy`, `/ibe import tne` — direkt aus ihrer SQLite-Datenbank (die Tabelle wird automatisch gefunden).
3. Prüfe die Vorschau und bestätige innerhalb von 30 Sekunden mit `/ibe confirm`.
4. Entferne das alte Plugin (oder schalte seine Economy ab) und starte neu.

## Kompatibilitätsmodus

Der Schlüssel `economy-provider` in `config.yml` legt fest, wer das **Hauptgeld** verwaltet:

| Wert | Was passiert |
|---|---|
| `ibeconomy` | IB Economy verwaltet das Geld, registriert sich in Vault und übernimmt `/balance`, `/pay`, `/baltop`. Empfohlen. |
| `CMI`, `Essentials`, `XConomy`, ... | Das genannte Plugin verwaltet die Hauptwährung. IB Economy liest und ändert sie über Vault, registriert kein eigenes `/balance` und `/pay` und bietet weiterhin Zusatzwährungen, Bank, Schecks, Belohnungen und Platzhalter. |
| `auto` | Wird ein anderes Economy-Plugin gefunden, verwaltet es die Hauptwährung, sonst IB Economy. |

Dasselbe Geld kann nur ein Plugin verwalten, daher ist das ein einzelner Wert und keine Liste von Schaltern.

## Servernetzwerk (BungeeCord, Velocity)

Ein einzelner Server braucht hier nichts: der Netzwerkmodus ist standardmäßig aus, MySQL ist nicht nötig.

Für mehrere Server hinter BungeeCord, Velocity oder Waterfall mit gemeinsamem Geld:

1. Lege eine MySQL- oder MariaDB-Datenbank an.
2. Setze auf jedem Server `storage.type: mysql` und dieselben Verbindungsdaten.
3. Setze auf jedem Server `network.enabled: true` und einen eindeutigen `network.server-name` (`survival`, `skyblock`, ...).
4. Nutze auf allen Servern dieselben Dateien in `currencies/` und dieselben `world-groups`.
5. Starte die Server neu. `/ibeconomy info` zeigt „Netzwerk: an“.

| Schlüssel | Standard | Bedeutung |
|---|---|---|
| `network.enabled` | `false` | Netzwerkmodus einschalten |
| `network.server-name` | `""` | Eindeutiger Name dieses Servers |
| `network.sync` | `database` | Wie Server von Änderungen erfahren: `database` — über die Tabelle `ibeco_sync` in derselben Datenbank, nichts zu installieren, etwa 0,5 s Verzögerung; `redis` — über Redis Pub/Sub, sofort, braucht einen Redis-Server |
| `network.poll-millis` | `500` | Wie oft bei `sync: database` nach Änderungen gesucht wird |
| `network.redis.host` · `port` · `username` · `password` · `channel` | `localhost` · `6379` · `""` · `""` · `ibeconomy` | Redis-Verbindung |

So funktioniert es: jede Änderung eines Kontostands geht sofort als ein atomarer Befehl in die Datenbank, daher geht kein Geld verloren und nichts wird doppelt ausgegeben, selbst wenn ein Spieler zwei Server gleichzeitig nutzt. Die anderen Server bekommen eine kurze Nachricht „Kontostand geändert“ und lesen ihn neu. Überweisungen an Spieler auf einem anderen Server funktionieren, und die Nachricht „du hast Geld erhalten“ erreicht sie dort. Bestenliste, Verlauf, Schecks, Gemeinschaftskonten und Schutz-Sperren sind ebenfalls gemeinsam. Auf dem Proxy selbst muss nichts installiert werden.

## Neu in 1.2.2

Jar ersetzen und Server neu starten. Die `config.yml` aktualisiert sich einmal selbst: Jede Grundstückskarte bekommt `hologram.lines`, und Anarchie-Grundstücke mit `height: 0` werden zu Würfeln. Danach gehören die Einstellungen dir. Ein versehentlich gelöschter Abschnitt der `config.yml` kommt mit Standardwerten zurück.

### [SellAll]-Schild

Ein Schild, das alles auf einmal verkauft, wie `/sell all` — stell es neben eine Mine oder Farm. Zeile 1 `[SellAll]`, Zeile 2 leer (alles aus `prices.yml`) oder ein Item (`iron_ingot`). Admins erstellen es (`ibeconomy.sign.create.sellall`); es funktioniert auch, wenn der Befehl `/sell` aus ist.

### Minen-Drops gehen an den, der den Block abbaut

In Minen landet alles, was aus einem Block fällt, direkt im Inventar des Spielers, der ihn abgebaut hat — niemand daneben kann es nehmen. Was nicht passt, bleibt am Boden, aber nur dieser Spieler kann es aufheben. Erz-Erfahrung bekommt er auch direkt. `mines.auto-pickup: false` und `auto-pickup-exp: false` schalten es aus.

### Grundstücke auf Survival-Karten

`hologram.lines` wählt pro Karte die Hologrammzeilen: `type, owner, size, durability, shield, id`. Die Survival-Vorlage zeigt nur Art, Besitzer, Größe und ID — ohne Herzen und Anti-Raid. Wo Grundstücke keine Haltbarkeit haben (`damaged-by: []`), verschwinden Reparatur und Upgrade aus dem Menü; Effekte, Schild und versteckte Grundstücke schaltest du pro Karte mit ihrem eigenen `enabled: false` aus.

Die Höhe eines Grundstücks ist `height` jeder Art in `types`: `0` — die ganze Welthöhe (Standard im Survival), `N` — N Blöcke nach oben und unten vom Block. In der Anarchie sind Grundstücke Würfel, `height` = (`size` − 1) / 2, denn die Region reicht `height` Blöcke nach unten, nimmt die Schicht des Blocks selbst und reicht `height` Blöcke nach oben (`size: 5, height: 2` → 2 + 1 + 2 = 5): Eisen 5x5x5, Gold 7x7x7, Diamant 11x11x11, Smaragd 15x15x15, Netherit 31x31x31 — der Block wird unter der Erde versteckt, Raider graben sich zu ihm durch. Eine neue Höhe gilt für neue Grundstücke. Mehr: [wie size und height funktionieren](CONFIG.de.md#wie-size-und-height-funktionieren).

### Fehlerbehebungen

Kopie-Minen (`/ibmine create <Name> copy`) jeder Form füllen sich jetzt bei `reset-percent` neu: es zählen nur die echten Blöcke der Form, nicht die Luft und Lücken drumherum.


## Neu in 1.2.1

Jar ersetzen und Server neu starten. Die Abschnitte `top-rewards` und `private-blocks` werden von selbst ans Ende der `config.yml` angehängt; deine Einstellungen bleiben.

<p align="center"><img src="images/headers/new-1.2.1.png" alt="Neu in 1.2.1" width="900"></p>

### Grundstücke per Block (WorldGuard)

Ein Spieler setzt einen Schutzblock (standardmäßig einen gecrafteten Eisen-, Gold-, Diamant-, Smaragd- oder Netheritblock) und um ihn entsteht eine WorldGuard-Region mit ihm als Besitzer. Es funktioniert nur in den Welten, die du angibst, und jede Karte hat eigene Einstellungen: Anarchie — Raids und Explosionen; Survival — faire, dauerhafte Grundstücke (fertige Vorlage, standardmäßig aus).

| Block | Größe | Haltbarkeit | Shop-Preis |
|---|---|---|---|
| Eisenblock | 5x5x5 | 1 | 5,000 |
| Goldblock | 7x7x7 | 1 | 10,000 |
| Diamantblock | 11x11x11 | 2 | 25,000 |
| Smaragdblock | 15x15x15 | 3 | 50,000 |
| Netheritblock | 31x31x31 | 5 | 150,000 |

<p align="center"><img src="images/gallery/1.2.1-privates.png" alt="Privates" width="900"></p>

<p align="center"><img src="images/gallery/1.2.1-privat-menus.png" alt="Private menus" width="900"></p>

- Hologramm über dem Block: Art, Besitzer, Größe, Haltbarkeit in Herzen, Anti-Raid-Status, ID.
- Beim Schleichen setzen — normaler Block. In deinem eigenen Grundstück ist der Block immer normal (du kannst damit bauen). `/privat toggle` — für dich aus.
- Regionspriorität 10: Grundstücke passen in große Zonen mit niedrigerer Priorität und überschneiden nie andere Grundstücke oder Regionen mit Priorität 10+ (Spawn, Hub).
- Haltbarkeit: jede Explosion nahe am Block nimmt 1. Bei null verschwindet der Block (kein Drop) und das Grundstück ist weg. Der Block selbst kann nicht gesprengt, von Kolben verschoben oder vom Wither genommen werden.
- Raid: Besitzer und Mitglieder bekommen Titel, Ton und Nachricht mit Koordinaten; 2 Minuten nach dem letzten Treffer kann das Grundstück nicht entfernt, repariert oder geschützt werden.
- Anti-Raid-Schild `/privat shield <Stunden>` für Geld: Explosionen schaden dem Grundstück nicht; Pause zwischen Schilden.
- Verstecktes Grundstück `/privat hide` für Rubine: nur Besitzer und Mitglieder sehen Hologramm und Infos.
- Effekte im eigenen Grundstück für 1 Stunde: Unsichtbarkeit und Resistenz für Rubine; Eile, Schnelligkeit, Regeneration, Nachtsicht für Geld.
- Reparatur und Haltbarkeits-Upgrades für Geld; das ganze Geld geht in die Kasse.
- Eine Nachricht, wenn du dein Grundstück betrittst oder verlässt (fremde Grundstücke werden nicht verraten).
- `/phome [n]` — Teleport zum Grundstück (5 s stillstehen, aus erlaubten Welten); `/privat sethome` — der Punkt.
- `/privat shop` — Schutzblöcke kaufen (z. B. im Anarchie-Hub mit Anarchie-Geld); Admins: `/privat give`.
- Klick auf den Block — Menü (Bedrock-Spieler bekommen ein Formular).

```yaml
private-blocks:
  command: privat
  home-command: phome
  maps:
    anarchy:
      worlds: [anarchy]
      explosions-break-blocks: true      # Raids
      damaged-by: [TNT, CREEPER, END_CRYSTAL, WITHER, ...]
      shield: {price-per-hour: 2000, max-hours: 12, cooldown-hours: 24}
      hide: {currency: rubies, price: 100}
      home: {from-worlds: [anarchy_hub], warmup-seconds: 5}   # Beispiel
      shop: {worlds: [anarchy_hub], pay-map: anarchy}          # Beispiel
    survival:
      enabled: false                     # für faire Grundstücke einschalten
      worlds: [survival]
      explosions-break-blocks: false
      damaged-by: []                     # dauerhaft
      flags: {pvp: deny, tnt: deny}
```

### Logo beim Start

Beim Start zeigt die Konsole das IB-Economy-Logo im Rahmen: Version, Server, Speicher, Währungen, eingeschaltete Funktionen und Startzeit. `startup-banner: false` — stattdessen eine kurze Zeile.

### Top-Belohnungen der Woche und des Monats

Alle 7 Tage bekommen die drei Spieler, die auf einer Karte am meisten verdient haben, Preise: 5000, 3000 und 1000. Alle 30 Tage — die Top des Monats (15000, 9000, 3000). Das Geld kommt aus der Kasse (Steuern, Gebühren, Kartenüberweisungen...), Preise drucken also kein neues Geld.

- „Verdient“ heißt Einkommen aus dem Spiel: Verkauf, Jobs, Mobs und Erz, Tagesbonus, Lotterie, Kopfgelder, Zinsen, Einladungen. Geld von anderen Spielern zählt nicht, ein Platz lässt sich also nicht mit Überweisungen kaufen. `by: balance` — stattdessen nach dem Kontostand am Ende des Zeitraums.
- Jede Karte hat ihre eigene Top und eigene Preise (Survival, Anarchy, Virus getrennt). `maps` — welche Karten (leer = alle), `skip-maps` — welche auslassen (Hub).
- Hat die Kasse weniger als der Preis, wird der Preis auf das Vorhandene gekürzt. `from-treasury: false` — Preise als neues Geld.
- Die Gewinner werden im Chat und in Discord verkündet; jeder bekommt eine persönliche Nachricht. `commands` — zusätzliche Befehle pro Platz (Rang, Item).
- So viele Plätze wie Zahlen in `rewards`; eigene Zeiträume möglich (zum Beispiel `day: {days: 1, ...}`).
- Der erste Zeitraum beginnt beim Serverstart mit 1.2.1; die erste Wochenauszahlung 7 Tage später.
- Admins mit `ibeconomy.top.exempt` und versteckte Spieler sind nicht in der Top.

```yaml
top-rewards:
  enabled: true
  by: earned            # earned | balance
  from-treasury: true
  maps: []              # leer = alle Karten
  skip-maps: [hub]
  periods:
    week:
      days: 7
      rewards: [5000, 3000, 1000]   # 1., 2., 3. Platz; mehr Zahlen = mehr Plätze
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:
        - ["lp user %player% parent addtemp top1 30d"]   # 1. Platz
```

Befehle: `/toprewards` — Zeiträume, Preise und Restzeit (alle); `/toprewards payout week` — Wochenpreise jetzt auszahlen und eine neue Woche starten (Admin). Platzhalter: `%ibeco_toprewards_week_left%` — Zeit bis zur Wochenauszahlung.

### Geld in die Kasse legen

`/treasury add <Betrag> [Währung] [Karte]` — ein Admin legt Geld in die Kasse, zum Beispiel für die ersten Preise oder für Tests. Spieler können das nicht. Beispiel: `/treasury add 20000 dollars anarchy`. Die Kasse globaler Währungen wird jetzt als „der ganze Server“ statt „-“ angezeigt.


## Neu in 1.2.0

Jar ersetzen und Server neu starten. Die 13 neuen Abschnitte werden automatisch ans Ende der `config.yml` angehängt, deine Einstellungen bleiben. Alles lässt sich mit `enabled: false` abschalten. **Standardmäßig aus:** Verdienst, Einkommensteuer, Promo-Codes. Der Rest ist an, tut aber nichts, bis du ihn einrichtest (Routen, Regionen, Ziele).

<p align="center"><img src="images/headers/new-1.2.0.png" alt="Neu in 1.2.0" width="900"></p>

### Saisons und Ruhmeshalle

Der Karten-Wipe ist weiterhin ein Befehl: `/ibeconomy reset dollars anarchy 0` (oder `all` für alle Karten). Jetzt passiert vor dem Wipe:

- ein Backup **aller** Kontostände (`backups/`, wiederherstellen mit `/ibeconomy restore <Datei>`);
- die Rangliste der Karte (`seasons.keep-top`, standardmäßig 10) wird als Saison gespeichert — Saison 1, 2, 3...

Alte Ranglisten: `/halloffame anarchy` (letzte Saison), `/halloffame anarchy 2` oder `/baltop anarchy season 1`. Platzhalter: `%ibeco_season_anarchy%` (Nummer der letzten Saison), `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%` (Rangliste der letzten Saison).

### Geld zwischen Karten verschieben

`/mapmoney` zeigt offene Routen und Gebühren. `/mapmoney survival 5000` verschiebt 5000 von deiner aktuellen Karte nach Survival, `/mapmoney anarchy virus 5000` — von jeder Karte. Die Gebühr geht an die Staatskasse.

```yaml
map-transfer:
  no-return: true     # nach Anarchy → Survival kann der Spieler nie mehr Survival → Anarchy verschieben
  once: false         # true — jede Route nur einmal
  min: 100
  daily-limit: 0      # 0 — kein Limit
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: anarchy, to: virus, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" — jede Karte
```

Keine Route — keine Überweisung. Mit `no-return: true` lässt sich Geld nicht hin und her schieben: wer Anarchy → Survival verschoben hat, kann nicht Survival → Anarchy.

### Regionsmarkt (WorldGuard)

Braucht WorldGuard 7. Erstelle eine Region wie gewohnt (`//wand`, `/rg define house1`) und biete sie an:

- `/realty add house1 sale 50000` — Verkauf für immer;
- `/realty add house1 rent 5000 7` — Miete für 7 Tage für 5000 (verlängern: `/realty extend house1`);
- `/realty add house1 sale 50000 rubies` — für eine andere Währung.

Der Preis ist im Geld der Karte der Region: ein Haus auf Virus wird mit Virus-Geld bezahlt (Geld dorthin: `/mapmoney`). Spieler: `/realty` — Menü, `/realty list` — Liste im Chat mit **[Kaufen]** / **[Mieten]**, `/realty buy|rent|extend <Region>`, `/realty my`, `/realty info <Region>`, `/realty sell <Region>` (zurückverkaufen für `sell-back-percent`, standardmäßig 50 %), `/realty tp <Region>`. Wer in der Region steht, kann den Namen weglassen.

Der Käufer wird Besitzer der Region in WorldGuard (Mitglieder werden entfernt). Endet die Miete, ist die Region wieder frei; `warn-hours` (24) vorher bekommt der Besitzer eine Erinnerung. `max-owned` — Regionen pro Spieler (3). Admin: `/realty free <Region>` — räumen, `/realty remove <Region>` — vom Markt nehmen. Das Geld geht an die Staatskasse.

<p align="center"><img src="images/screenshots/39-realty-house.png" alt="/realty add house1 sale 50000" width="640"><br><sub>/realty add house1 sale 50000</sub></p>

<p align="center"><img src="images/screenshots/41-realty-menu.png" alt="/realty" width="380"><br><sub>/realty</sub></p>

<p align="center"><img src="images/screenshots/40-realty-list-info.png" alt="/realty list · /realty info house1" width="600"><br><sub>/realty list · /realty info house1</sub></p>

### Verdienst: Mobs und Erz

`earnings.enabled: true` — Geld fürs Töten von Mobs und Abbauen von Erz, Preise in `mobs` und `ores`. Ausgezahlt einmal pro Minute als eine Verlaufszeile; die Action Bar zeigt `+2 (zombie)`.

- `maps` — wo es zahlt (leer — überall), `disabled-maps` — nie (standardmäßig Survival);
- `ores-only-in-mines: true` — Erz zahlt nur in Minen;
- Schutz: kein Geld für Spawner- und Ei-Mobs, von Spielern gesetzte Blöcke, Behutsamkeit, Kreativmodus; `hourly-cap` (2000) — höchstens pro Stunde;
- Mobfarmen: `chunk-kill-limit` (30) Mobs pro Chunk in `chunk-window-minutes` (10) Minuten — eine Farm oder AFK-Grinden an einer Stelle zahlt bald nichts mehr, normales Jagen zahlt; Mobs aus Zucht, Golems und geteilte Schleime zahlen auch nicht;
- `vip-bonus-percent` für `ibeconomy.earn.vip`.

Erz und Mob-Drops verkaufst du mit `/sell` (Abschnitt `sell`, Preise pro Karte in `prices.yml`) oder an `[Sell]`-Schildern.

### Minen, die sich auffüllen

Eine Zone, die sich selbst wieder mit Erz füllt — zum Beispiel eine Mine im Anarchy-Hub.

1. Bereich wählen — wie du willst: `/ibmine wand` gibt eine Goldaxt (Linksklick auf einen Block — Ecke 1, Rechtsklick — Ecke 2); oder die WorldEdit-Axt `//wand` — ihre Auswahl wird automatisch genommen; oder `/ibmine pos1` und `/ibmine pos2` (der Block, auf den du schaust), wenn du keine Äxte nutzt;
2. `/ibmine create hub` — die Standard-Mine mit gemischtem Erz aus `mines.default-blocks` in der config.yml (Stein, Kohle, Eisen, Gold, Diamanten);
   `/ibmine create iron iron_ore` — nur Eisen, 100 %; `/ibmine create ores iron_ore gold_ore` — halb und halb; `/ibmine create mix stone:70 iron_ore:30` — eigene Anteile; auch Mod-Erze: `/ibmine create rubies modid:ruby_ore`;
3. `/ibmine set hub diamond_ore 10`, `/ibmine unset hub coal_ore` — Inhalt später ändern (Gewicht = Anteil);
4. `/ibmine interval hub 15` — alle 15 Minuten auffüllen, `/ibmine percent hub 70` — oder wenn 70 % abgebaut sind;
5. `/ibmine reset hub`, `/ibmine info hub`, `/ibmine list`, `/ibmine delete hub`.

Beispiele — ein Erz pro Mine (vor jeder Mine einen neuen Bereich wählen; das erste Wort nach `create` ist der Name):

```
/ibmine create iron iron_ore
/ibmine create gold gold_ore
/ibmine create emerald emerald_ore
/ibmine create diamond diamond_ore
/ibmine create diamondblock diamond_block
/ibmine create iron2 stone:70 iron_ore:30
/ibmine interval iron 15
```

**Kopiermodus — eine selbst gebaute Mine.** Setze die Blöcke so, wie du willst (beliebige, auch aus Mods), wähle den Bereich und gib `/ibmine create hub copy` ein. Das Plugin merkt sich jeden Block genau an seiner Stelle, und jedes Auffüllen stellt dasselbe Bild wieder her: Erz an denselben Stellen, Stein an denselben Stellen. Design geändert? Umbauen und `/ibmine copy hub` — das neue Aussehen wird gespeichert. Die Kopie liegt in `mines/<Name>.copy`. Gespeichert werden nur Blöcke, keine Truheninhalte. `/ibmine set` gilt nicht für Kopie-Minen.

Minen erstellen können nur Admins (`ibeconomy.mine.admin`, op) — in Spielerhänden tut die Axt nichts.

Spieler darin werden nach oben gebracht. Minen stehen in `mines.yml`. Platzhalter: `%ibeco_mine_hub_reset%` (Zeit bis zum Auffüllen), `%ibeco_mine_hub_left%` (% übrig).

<p align="center"><img src="images/screenshots/43-mine-mixed.png" alt="/ibmine create hub" width="640"><br><sub>/ibmine create hub</sub></p>

<p align="center"><img src="images/screenshots/44-mine-diamond-blocks.png" alt="/ibmine create diamondblock diamond_block" width="640"><br><sub>/ibmine create diamondblock diamond_block</sub></p>

<p align="center"><img src="images/screenshots/45-mine-info.png" alt="/ibmine info diamondblock" width="600"><br><sub>/ibmine info diamondblock</sub></p>

### Einkommensteuer

`income-tax.enabled: true`, `percent: 5` — 5 % der gewählten Einnahmen gehen an die Staatskasse. `types` — welche Einnahmen: standardmäßig `EARN, SELL, SIGN_SELL`; auch `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, INTEREST`... `min-income`, `disabled-maps`. Keine Steuer: `ibeconomy.tax.exempt`.

### Serverziele (Crowdfunding)

```yaml
server-goals:
  announce-from: 1000
  goals:
    fountain:
      name: "&bFountain at spawn"
      target: 100000
      commands:
        - "broadcast The fountain is built!"
```

Oder direkt im Spiel, ohne config.yml: `/goal create fountain 100000 Brunnen am Spawn`, dann `/goal addcmd fountain broadcast Der Brunnen steht!` (gespeichert in `goals.yml`; `/goal delete fountain` löscht es).

`/goal` — Fortschrittsbalken, `/goal give fountain 500` — beitragen. Ist das Ziel erreicht, bekommen alle eine Nachricht und die Befehle laufen. `/goal reset fountain` — neu starten. Platzhalter: `%ibeco_goal_fountain_percent%`, `_collected`, `_target`, `_left`, `_name`, `_mine` (+ `_formatted`/`_short`).

### Empfehlungen

Ein Neuling schreibt `/referral <Einladender>` in den ersten `claim-within-minutes` (60) Minuten. Hat er `required-minutes` (120) gespielt, bekommen beide eine Belohnung: `reward-referrer` (500) und `reward-invitee` (250), dazu `commands`. Konten mit derselben IP können sich nicht gegenseitig einladen (`block-same-ip`), pro Spieler zählen bis zu `max-per-player` (20). `/referral` — wie viele du eingeladen hast. Platzhalter: `%ibeco_referrals%`, `%ibeco_referrals_paid%`.

### Versicherung

`/insurance` — Status und Preis, `/insurance buy 7` — 7 Tage versichern (`price-per-day` 100, bis `max-days` 30). Solange du versichert bist, kostet der Tod kein Geld (Abschnitt `death-loss`) oder weniger — `cover-percent`. Platzhalter: `%ibeco_insurance%` (Restzeit), `%ibeco_insured%`.

### Kredite zwischen Spielern

- `/lend Steve 1000 10 7` — Steve 1000 zu 10 % für 7 Tage anbieten (er zahlt 1100 zurück);
- `/lend accept` · `/lend deny` — der Kreditnehmer antwortet (2 Minuten);
- `/lend` — meine Schulden und wer mir schuldet, `/lend repay [Nummer] [Betrag]` — zurückzahlen, auch in Teilen.

Nach Fälligkeit wird die Schuld automatisch vom Geld des Schuldners abgezogen (so viel da ist), und bis alles bezahlt ist, kann er kein Geld senden. Grenzen: `max-active-per-borrower` (3 — man kann nicht bei 30 Leuten leihen), `max-percent` (30), `max-days` (14), `min-amount`, `max-amount`. Platzhalter: `%ibeco_debt%`, `%ibeco_lent%`.

<p align="center"><img src="images/screenshots/42-insurance-loans.png" alt="/insurance buy 30 · /lend · /lend repay" width="600"><br><sub>/insurance buy 30 · /lend · /lend repay</sub></p>

### Schutz vor Zweitkonten

Das Plugin merkt sich die letzten IPs jedes Spielers. Gehen Geld oder Items zwischen Konten, die von derselben IP kamen (`/pay`, `/trade`, `/lend`, `/referral`):

- `mode: notify` (Standard) — es geht durch, Admins mit `ibeconomy.protection.alerts` bekommen eine Nachricht;
- `mode: block` — es wird abgelehnt.

`checks` — was geprüft wird. Nicht geprüft: `ibeconomy.alts.bypass`. Jeder Fall landet in `admin-actions.log`.

### Promo-Codes (fertig, aus)

```yaml
promo-codes:
  enabled: true
  codes:
    START2027: {amount: 500, uses: 100, per-player: 1, expires: "2027-01-31"}
```

`/promo START2027`. Ein Code kann auch `currency`, `permission` und `commands` haben.

### Bedrock-Menüs

Mit Geyser + Floodgate sehen Spieler auf Handys und Konsolen jedes Plugin-Menü — Bank, `/pay`, Rangliste, Shops, Regionen, Admin-Menü — als Formular mit Knöpfen. Nichts einzurichten; ohne Floodgate ändert sich nichts. Aus: `bedrock-menus.enabled: false`.

## Neu in 1.1.5

Jar ersetzen und den Server neu starten. Der neue Abschnitt `join-message` wird automatisch zu `config.yml` hinzugefügt und ist **an**.

- **Begrüßung beim Betreten.** Betritt ein Spieler den Server (mit AuthMe — nach `/login`), sieht er seinen Kopf aus Blöcken und daneben: Geld auf jeder Map, Rubine und andere globale Währungen, Bankguthaben, Platz im Top, einen offenen Kredit, die tägliche Belohnung und die Buttons **[Bank] [Belohnung] [Verlauf]**. Der Text folgt `language`, in allen 10 Sprachen.
- **Maps ohne Geld werden ausgelassen.** `hide-maps` (Standard `hub, lobby, spawn`) erscheinen nie, `maps` wählt Maps von Hand, `hide-empty-maps: true` lässt Maps aus, auf denen der Spieler nichts hat.
- **Kopf:** ein 8×8-Bild von `head.url` (mc-heads.net nach Name). Lädt es nicht, erscheint Steves Gesicht; `head.enabled: false` — nur Text.
- **Tägliche Belohnung auf die richtige Map.** Im Hub zeigt `/daily` Map-Buttons, und der Spieler wählt, wohin die Belohnung geht; `/daily <Map>` schickt sie direkt dorthin. Hub: `daily.hub-maps` (Standard `hub, lobby, spawn`); erlaubte Maps: `daily.reward-maps` (leer — alle Maps aus `world-groups`).
- `/ibeconomy welcome [Spieler]` — die Begrüßung ohne Neubetreten ansehen.
- **Neue Platzhalter:** `%ibeco_balances%` / `%ibeco_balances_<Währung>%` — Geld auf jeder Map in einer Zeile (`Survival: $12,450 · Anarchy: $3,120`), `%ibeco_bank%` / `%ibeco_bank_<Map>%` — Bankguthaben. `%ibeco_balances%` funktioniert auch mit `join-message.enabled: false`. Maps: `join-message.maps` (leer — alle Maps aus `world-groups`) ohne `join-message.hide-maps`; Namen aus `group-names`; Maps mit 0 werden auch gezeigt.

<p align="center"><img src="images/screenshots/36-join-greeting.png?v=2" alt="Begrüßung beim Betreten" width="640"><br><sub>Begrüßung beim Betreten</sub></p>

<p align="center"><img src="images/screenshots/37-daily-map-choice.png" alt="Im Hub fragt /daily, welche Map die Belohnung bekommt" width="640"><br><sub>Im Hub fragt /daily, welche Map die Belohnung bekommt</sub></p>

**CMI installiert?** CMI begrüßt Spieler ebenfalls (`Motd: welcomeMessage` in `plugins/CMI/config.yml`); beim Start weist IB Economy in der Konsole darauf hin. Behalte eine Begrüßung:

- die von IB Economy — setze `Motd: none` in der `config.yml` von CMI und führe `/cmi reload` aus; führt `joinServer` in `plugins/CMI/Settings/EventCommands.yml` `cmi ctext ...` aus, setze dort auch `Enabled: false`;
- die von CMI — setze `join-message.enabled: false` und füge IB-Economy-Platzhalter in den Text `welcomeMessage` in `plugins/CMI/CustomText.yml` ein, zum Beispiel:

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## Neu in 1.1.4

Jar ersetzen und den Server neu starten. `config.yml` wird selbst aktualisiert: in `update-check` wird das alte `interval-hours` zu `interval-seconds` und `github-fallback` kommt dazu, deine übrigen Einstellungen bleiben.

- **Update-Prüfung funktioniert auf mehr Servern.** Spigot wird so abgefragt wie von anderen Plugins; in 1.1.2–1.1.3 konnte die Anfrage auf manchen Kernen (z. B. Youer) still fehlschlagen, sodass kein Hinweis kam.
- **GitHub Releases als Ausweichquelle.** Antwortet Spigot nicht, prüft das Plugin GitHub Releases (`github-fallback: true`); der Button [Herunterladen] führt dann zu GitHub.
- **Fehler werden angezeigt.** Schlägt eine Prüfung fehl, steht der Grund (HTTP-Code oder Fehler) einmal in der Konsole, und eine Zeile, sobald es wieder klappt.
- **`/ibeconomy update`** — sofort prüfen und die Antwort sehen (geht auch bei `enabled: false`).
- **Intervall in Sekunden:** `interval-seconds` (mindestens 60): `600` = 10 Minuten, `1800` = 30 Minuten, `3600` = 1 Stunde (Standard), `10800` = 3 Stunden. Die Prüfung ist standardmäßig an, auch wenn der Abschnitt in `config.yml` fehlt.
- **Admin-Menü:** die Kontostände eines Spielers haben einen **← Zurück**-Button zur Spielerliste, und der dort geöffnete Verlauf einen Zurück-Button zu den Kontoständen.

## Neu in 1.1.2

Jede Funktion hat einen eigenen Abschnitt in `config.yml` mit `enabled: true/false`. Nach dem Update werden die neuen Abschnitte **automatisch ans Ende deiner config.yml angehängt**, neue Texte in `lang/*.yml`. Starte den Server vollständig neu (nicht `/reload`).

| Funktion | Abschnitt in `config.yml` | Standard | Befehle |
|---|---|---|---|
| Sicherer Handel: gemeinsames Fenster für Items und Geld, beide bestätigen, Items kommen beim Schließen oder Verlassen zurück | `trade` | an | `/trade <Spieler>` |
| Shop-Schilder wie in EssentialsX: `[Buy]`, `[Sell]` (Server) und `[Trade]` (Spieler-Shop an einer Kiste) | `signs` | an | — |
| `/pay`-Menü: Spielerköpfe → Betrag → Bestätigung | `pay-menu` | an | `/pay` |
| Schwankende `/sell`-Preise: sinken bei vielen Verkäufen, erholen sich stündlich | `sell.floating` | aus | `/worth` |
| Aufladung der Spendenwährung über die Website (nur Konsole) | `donations` | an | `ibtopup` |
| Top-Hologramme: reichste Spieler, Top-Verdiener der Woche, heute | `holograms` | an | `/ibholo` |
| Öffentliche Top-Seite für Spieler, eigener Port 8156 | `public-top` | an | — |
| Update-Prüfung: Konsole und Admins beim Betreten erfahren von einer neuen Version, mit Download-Link (Spigot, GitHub Releases falls Spigot nicht antwortet). Manuell: `/ibeconomy update` | `update-check` | an | — |
| Begrüßung beim Betreten: Kopf, Geld auf jeder Map (ohne Hub), Bank, Top, Kredit, tägliche Belohnung und Buttons. Testen: `/ibeconomy welcome` | `join-message` | an | — |
| Diagramme im Web-Panel: Tag, Woche, Monat, halbes Jahr | `stats` | an | Web-Panel |
| Import aus CMI, XConomy, TheNewEconomy | — | — | `/ibe import cmi\|xconomy\|tne` |

**Shop-Schilder.** Zeile 1 — `[Buy]`, `[Sell]` oder `[Trade]`; Zeile 2 — Anzahl; Zeile 3 — Item-ID (`diamond`) oder `hand` (das Item in der Hand, mit Verzauberungen und Namen); Zeile 4 — Preis, für `[Trade]` `B 100 : S 60` (Kauf- und Verkaufspreis). Nach dem Preis kann eine Währung stehen: `100 rubies`. `[Trade]` gehört an eine Kiste oder ein Fass: Rechtsklick kauft daraus, Linksklick verkauft hinein, der Besitzer bekommt das Geld. Fremde Shop-Kisten können nicht geöffnet, abgebaut, gesprengt oder per Trichter geleert werden.

**Aufladung über die Website.** Trage in deinem Shop (Tebex, EasyDonate, eigene Seite) den Konsolenbefehl `ibtopup {player} {amount} {payment_id}` ein. Der Shop verkauft nur die Währung; Ränge und Kits kaufen Spieler im Spiel in `/donateshop`. Nur Konsole oder RCON dürfen ihn ausführen (`donations.console-only: true`); `ibeconomy.topup` hat niemand, auch keine OPs. Optional Bonus nach Betrag (`donations.bonus`) und Chat-Ankündigung.

**Hologramme.** Stell dich an die gewünschte Stelle und führe `/ibholo create <Name> top`, `week` oder `day` aus, optional mit Währung und Karte: `/ibholo create spawn top dollars survival`. Dazu `move`, `delete`, `list`, `refresh`. Kein Hologramm-Plugin nötig (TextDisplay); gespeichert in `holograms.yml`, jede Minute aktualisiert. Die Woche zählt ab Montag, der Tag ab Mitternacht; welche Vorgänge als Verdienst zählen, steht in `holograms.earn-types`. Die Karte kann jede sein, nicht nur die, auf der du stehst: stell im Hub ein Hologramm mit der Anarchy-Bestenliste auf — `/ibholo create anarchy_top top anarchy` — oder ändere die Karte eines vorhandenen mit `/ibholo set <Name> map <Karte>` (`here` — die Karte, auf der es steht). Währung und Karte in beliebiger Reihenfolge. Seit 1.1.3 gibt es keine Grenze: stell beliebig viele Hologramme jeder Art auf beliebige Karten. Der Name kann wegfallen — `/ibholo create top` nennt es `top-1`, `top-2` usw.; ein vergebener Name verschiebt das alte Hologramm nicht mehr, sondern schlägt einen freien vor. Alle Hologramme werden jede Minute aktualisiert (`refresh-minutes`). Überweisungen zwischen Spielern (`/pay`, `/trade`, `[Trade]`-Schilder) zählen nicht als Verdienst; füge `PAY_IN` zu `earn-types` hinzu, um sie mitzuzählen.

**Öffentliche Top-Seite.** Läuft eigenständig, ohne Admin-Panel: `http://<Server-IP>:8156/` — Bestenliste gesamt, Woche und Tag, Tabs für Währungen und Karten, Spielerköpfe. Öffne den Port bei deinem Hoster, um den Link zu teilen; `public-top.enabled: false` schaltet sie ab.

## Neu in 1.1

Jede Funktion unten hat einen eigenen Abschnitt in `config.yml` mit `enabled: true/false`; eine deaktivierte Funktion registriert keine Befehle und tut nichts. Nach dem Update von 1.0 werden die neuen Abschnitte **automatisch ans Ende deiner config.yml angehängt** (deine Einstellungen und Kommentare bleiben unverändert). Werte anpassen, dann `/ibeconomy reload`.

| Funktion | Abschnitt in `config.yml` | Standard | Befehle |
|---|---|---|---|
| Serverkasse: sammelt Steuern und Gebühren, zahlt Preise und Kredite | `treasury` | an | `/treasury` |
| Vermögenssteuer: Prozentsatz auf den Teil über einer Schwelle | `wealth-tax` | aus | — |
| Inaktivitätssteuer für Spieler, die N Tage nicht online waren | `inactive-tax` | aus | — |
| Kredite mit Zinsen, Laufzeit, Verzugsstrafe und Überweisungssperre | `loans` | aus | `/loan` |
| Festgeld: Geld für N Tage gebunden, zu höherem Zins | `term-deposits` | aus | `/termdeposit` |
| Jeden Vorgang anhand seiner Nummer aus dem Verlauf rückgängig machen | `undo` | an | `/eco undo <Nr>` |
| Wirtschaftsstatistik: erzeugtes und entferntes Geld nach Typ | `stats` | an | `/eco stats [Tage]`, Webpanel |
| Geldverlust beim Tod auf gewählten Karten (an den Mörder, als Scheck oder an die Kasse) | `death-loss` | aus | — |
| Kopfgelder auf Spieler | `bounty` | aus | `/bounty` |
| Tägliche Belohnung mit Serienbonus und Multiplikatoren per Recht | `daily` | an | `/daily` |
| Lotterie mit eigenem Jackpot pro Karte | `lottery` | aus | `/lottery` |
| Münzwurf zwischen zwei Spielern | `coinflip` | aus | `/coinflip` |
| Gegenstände an den Server verkaufen, Preise pro Karte in `prices.yml`, Tageslimit | `sell` | aus | `/sell`, `/worth` |
| Shop für die Spendenwährung aus `shop.yml` | `donation-shop` | aus | `/donateshop` |
| Wiederkehrende Zahlungen: Grundstücksmiete nach Blöcken, VIP-Beitrag | `subscriptions` | aus | `/subscriptions` |
| Physische Münzen mit Ausgabebuch gegen Dupes | `coins` | aus | `/coins` |
| Clan- oder Stadtkasse (jedes Clan-Plugin über PlaceholderAPI) | `clans` | aus | `/clanbank` |
| Discord-Bot-Befehle über DiscordSRV | `discord-bot` | aus | `!balance`, `!top` |
| ActionBar und Ton bei Einnahmen | `notifications` | an | — |
| Tägliches Überweisungslimit pro Währung | `pay-limit` | aus | — |

Außerdem neu: persönliche Schecks `/withdraw <Betrag> [Währung] <Spieler>` (`banknotes.personal`), Kartennamen pro Sprache in `group-names` (`survival_group: {en: Survival, de: Überleben}`), `network.run-global-tasks` (im Netzwerk berechnet nur ein Server Steuern, Lotterie und Festgeld), `/ibe open <Spieler> <Menü>` für NPCs und Hologramme (Citizens, FancyNpcs, DecentHolograms: als Konsolenbefehl ausführen) und `#Nr` am Anfang jeder Verlaufszeile für `/eco undo`.

**Nicht verwechseln:** ein **Scheck** (`/withdraw`, seit 1.0, an) ist ein Papier mit festem Betrag, einmal per Rechtsklick einlösbar; der **Münzwurf** (`/coinflip`, aus) ist kein Gegenstand, sondern eine 50/50-Wette zwischen zwei Spielern; **physische Münzen** (`/coins`, aus) sind Geld als stapelbare Goldgegenstände (1, 10, 100). Persönliche Schecks sind standardmäßig an (`banknotes.personal: true`).

## Befehle

### Spieler

| Befehl | Aliase | Funktion | Berechtigung |
|---|---|---|---|
| `/balance [Spieler] [Währung]` | `bal`, `money` | Stand auf der aktuellen Karte; mit Währung auf allen Karten | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <Spieler> <Betrag> [Währung]` | | Überweisung. Große Beträge fragen nach Bestätigung | `ibeconomy.pay` |
| `/pay * <Betrag>` | | Allen Spielern online zahlen | `ibeconomy.pay.all` |
| `/baltop [Währung] [Karte] [Seite] [text]` | `balancetop`, `moneytop` | Reichste Spieler (Menü oder Chat). Beliebige Reihenfolge: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — im Chat statt im Menü | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Überweisungen annehmen oder ablehnen | `ibeconomy.paytoggle` |
| `/withdraw <Betrag> [Währung]` | `banknote` | Scheck ausstellen | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <Betrag\|all>\|upgrade\|info]` | | Bank; ohne Argumente öffnet sich das Menü | `ibeconomy.bank` |
| `/exchange <von> <nach> <Betrag>` | `convert` | Währungen tauschen | `ibeconomy.exchange` |
| `/payrequest <Spieler> <Betrag> [Währung]` | `requestmoney` | Um Zahlung bitten (klickbar: Zahlen / Ablehnen) | `ibeconomy.payrequest` |
| `/history [Währung] [Seite]` | `transactions` | Eigener Verlauf im Menü | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Gemeinschaftskonten: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Befehl einer Zusatzwährung (in ihrer Datei festgelegt) | `ibeconomy.balance` |
| `/withdraw <Betrag> [Währung] <Spieler>` | | Persönlicher Scheck: nur dieser Spieler kann ihn einlösen | `ibeconomy.banknote.personal` |
| `/loan [take <Betrag>\|repay [Betrag\|all]]` | `credit` | Kredit | `ibeconomy.loan` |
| `/termdeposit [open <Plan> <Betrag>\|close <Nr>]` | `term` | Festgeld | `ibeconomy.termdeposit` |
| `/daily` | `reward` | Tägliche Belohnung | `ibeconomy.daily` |
| `/lottery [buy [Anzahl]]` | `lotto` | Lotterie | `ibeconomy.lottery` |
| `/bounty [list\|set <Spieler> <Betrag>\|<Spieler>]` | `hunt` | Kopfgelder | `ibeconomy.bounty` |
| `/coinflip <Spieler> <Betrag>` · `accept\|deny <Spieler>` | `cf` | Münzwurf | `ibeconomy.coinflip` |
| `/sell [hand\|all\|<Gegenstand>]` · `/worth [Gegenstand]` | | Gegenstände verkaufen, Preise ansehen | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop` | `dshop` | Spenden-Shop | `ibeconomy.shop` |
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

### Admins

| Befehl | Funktion |
|---|---|
| `/eco give\|take\|set <Spieler> <Betrag> [Währung] [Karte]` | Kontostand ändern. Mit `order:<id>` für Spenden-Shops: dieselbe Bestellung wird nie doppelt ausgeliefert |
| `/eco reset <Spieler> [Währung] [Karte]` | Auf das Startguthaben zurücksetzen |
| `/eco history <Spieler> [Seite] [Währung]` | Verlauf |
| `/rubies give\|take\|set <Spieler> <Betrag>` | Dasselbe für eine Zusatzwährung |
| `/ibeconomy reload` | Konfiguration, Währungen und Texte neu laden |
| `/ibeconomy info` · `currencies` · `groups` | Status, Währungsliste, Kartenliste |
| `/ibeconomy reset <Währung> <Karte\|all> <Betrag> [--force]` | Wipe einer Währung auf einer Karte. Geschützte Währungen brauchen `--force` |
| `/ibeconomy startbalance <Währung> <Karte> <Betrag\|default>` | Startguthaben für neue Spieler auf einer Karte |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Kontostände importieren (CMI, XConomy und TNE aus ihrer SQLite-Datenbank) |
| `/ibeconomy hide\|unhide <Spieler>` | Spieler in der Bestenliste ausblenden |
| `/ibeconomy menu` | Admin-Menü: Spieler → Kontostände, Klick zum Geben oder Nehmen; „← Zurück“ führt zur Spielerliste |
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
| `/privat` · `info` · `add\|remove <Spieler>` · `list` · `view` · `menu` · `toggle` | Grundstücke per Block |
| `/privat repair` · `upgrade` · `shield <Stunden>` · `hide` · `effects` · `shop` · `sethome` | Grundstück: Reparatur, Schild, versteckt, Effekte, Shop |
| `/phome [n]` · `/privat home [n]` | Teleport zum eigenen Grundstück |
| `/privat give <Spieler> <Art> [Anzahl]` · `delete` · `list <Spieler>` | Admin: Grundstücke |
| `/lottery draw` | Lotterie jetzt ziehen |
| `/loan info <Spieler>` · `forgive <Spieler>` | Kredit eines Spielers ansehen oder erlassen |
| `/ibeconomy open <Spieler> <top\|history\|bank\|shop\|Befehl...>` | Menü für einen Spieler öffnen (NPC, Hologramm, Knopf) |
| `/ibholo create [Name] top\|week\|day [Währung] [Karte]` · `move` · `delete` · `list` · `refresh` | Top-Hologramme jeder Karte (auch `/ibe holo`); `/ibholo set <Name> map\|currency\|type\|size <Wert>` ändert ein vorhandenes |
| `ibtopup <Spieler> <Betrag> [Zahlungs-ID]` | Spenden-Aufladung über Konsole oder Website; dieselbe Zahlungs-ID wird nie doppelt ausgezahlt |
| `/ibeconomy reset ...` (1.2.0) | Vor dem Wipe: Backup aller Kontostände und die Rangliste der Karte als Saison |
| `/realty add <Region> sale <Preis> [Währung] [Welt]` · `add <Region> rent <Preis> <Tage> ...` · `remove\|free <Region>` | WorldGuard-Regionen anbieten, entfernen, räumen |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Minen, die sich auffüllen |
| `/goal create <id> <Betrag> [Name]` · `addcmd <id> <Befehl>` · `clearcmd` · `delete` · `reset <Ziel>` | Serverziel im Spiel starten (goals.yml), Befehle hinzufügen, löschen, neu starten |

Statt `/ibeconomy` geht auch `/ibe` oder `/ibeco`. Jede Admin-Aktion wird in `admin-actions.log` geschrieben.

<p align="center"><img src="images/screenshots/38-baltop-text.png" alt="/baltop anarchy text — Top einer Map im Chat" width="640"><br><sub>/baltop anarchy text — Top einer Map im Chat</sub></p>

## Berechtigungen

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
| `ibeconomy.update.notify` | op | Beim Betreten über eine neue IB-Economy-Version informiert |
| `ibeconomy.topup` | niemand | `ibtopup` von einem Spieler (nur mit `donations.console-only: false`); die Konsole braucht es nie |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | alle | Spielerbefehle von 1.2.0 und Verdienst |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | alle | `/toprewards` (1.2.1) |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | alle | Grundstücke, `/phome` |
| `ibeconomy.privat.admin` | op | geben, löschen, jedes Grundstück öffnen und abbauen |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | niemand | mehr Grundstücke: `privat.limit.5` — 5 pro Karte |
| Jedes Recht aus `playtime-rewards.rewards.<name>.permission` (Beispiel `ibeconomy.reward.vip`) | niemand | Diese Spielzeit-Belohnung (bei `mode: best` gewinnt die größte) |
| `ibeconomy.earn.vip` | niemand | Bonus auf Geld für Mobs und Erz (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | niemand | Wird vom Zweitkonten-Schutz nicht geprüft |
| `ibeconomy.realty.unlimited` | niemand | Kein Limit für Regionen |
| `ibeconomy.referral.late` | niemand | `/referral` nach `claim-within-minutes` |

`ibeconomy.protection.alerts` (op) bekommt auch Zweitkonten-Meldungen; `ibeconomy.tax.exempt` befreit auch von der Einkommensteuer.

Alle Admin-Rechte von 1.1 sind in `ibeconomy.admin` enthalten. LuckPerms-Beispiele: `/lp group default permission set ibeconomy.coinflip false` (Befehl für Spieler abschalten), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Normale Spieler können keine fremden Kontostände ändern: Jeder Befehl dafür braucht `ibeconomy.eco` oder `ibeconomy.admin`.

**Admins aus der Bestenliste ausblenden.** Gib einem Spieler oder einer Gruppe `ibeconomy.top.exempt`, dann verschwindet er aus jeder Bestenliste: `/baltop`, dem Top-Menü, den Top-Platzhaltern und dem Webpanel. Sein Geld bleibt unberührt, seine eigenen Kontostand-Befehle funktionieren wie gewohnt. Beispiel für LuckPerms: `/lp group admin permission set ibeconomy.top.exempt true`. Wird die Berechtigung entzogen (oder auf `false` gesetzt), erscheint der Spieler wieder, sobald er joint oder `/baltop` öffnet. Achtung: `*` enthält auch diese Berechtigung, ein Owner mit `*` ist also ausgeblendet; um sichtbar zu bleiben, setze sie ausdrücklich: `/lp group owner permission set ibeconomy.top.exempt false`.

## Platzhalter (PlaceholderAPI)

| Platzhalter | Wert |
|---|---|
| `%ibeco_balance%` | Hauptwährung auf der aktuellen Karte |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` |
| `%ibeco_balance_<Währung>%` | Andere Währung, z. B. `%ibeco_balance_rubies%` |
| `%ibeco_balance_<Währung>_<Karte>%` | Stand auf einer bestimmten Karte |
| `%ibeco_top_<Währung>_<n>_name%` · `_value` · `_value_formatted` | Platz `n` der Bestenliste |
| `%ibeco_top_<Währung>_position%` | Platz des Spielers |
| `%ibeco_currency_<Währung>_symbol%` · `_name` · `_plural` | Namen der Währung |
| `%ibeco_group%` | Aktuelle Karte |
| `%ibeco_server_total_<Währung>%` | Gesamtes Geld einer Währung auf dem Server |
| `%ibeco_paytoggle%` | Ob Überweisungen angenommen werden |
| `%ibeco_treasury%` · `%ibeco_treasury_<Währung>[_<Karte>]%` | Geld in der Kasse |
| `%ibeco_toprewards_<Zeitraum>_left%` | Zeit bis zur Auszahlung der Top-Belohnungen (`week`, `month`) |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Grundstücke: Anzahl, Limit, Raid gerade |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | Das Grundstück, in dem der Spieler steht |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Kredit: Schulden, Restzeit, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Festgeld: Anzahl und Summe |
| `%ibeco_bounty%` | Kopfgeld auf den Spieler |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Tägliche Belohnung |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Lotterie |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Clankasse |
| `%ibeco_pay_left[_<Währung>]%` | Wie viel heute noch überwiesen werden kann |
| `%ibeco_balances%` · `%ibeco_balances_<Währung>%` | Geld auf jeder Map in einer Zeile (ohne `join-message.hide-maps`) |
| `%ibeco_bank%` · `%ibeco_bank_<Map>%` | Bankguthaben |
| `%ibeco_season_<Karte>%` · `%ibeco_hof_<Karte>_<Platz>_name%` · `_value` | Saisons: letzte Nummer; Rangliste der letzten Saison |
| `%ibeco_mine_<Mine>_reset%` · `%ibeco_mine_<Mine>_left%` | Mine: Zeit bis zum Auffüllen, % übrig |
| `%ibeco_earned_hour%` | In dieser Stunde mit Mobs und Erz verdient |
| `%ibeco_goal_<Ziel>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Serverziel |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Eingeladen, gezählt |
| `%ibeco_insurance%` · `%ibeco_insured%` | Versicherung: Restzeit, `true/false` |
| `%ibeco_debt%` · `%ibeco_lent%` | Schulden bei Spielern, was dir geschuldet wird |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Eigene Regionen, freie Angebote |

Geld-Platzhalter akzeptieren auch `_formatted` und `_short` am Ende.

## Konfiguration

**Jede Einstellung wird im [Konfigurationshandbuch](CONFIG.de.md) erklärt** — Abschnitt für Abschnitt, mit Standardwerten: `config.yml`, Währungsdateien, `prices.yml` und `shop.yml`.

Ein Spenden-Shop vergibt die Spendenwährung per Konsolenbefehl, zum Beispiel `rubies give {name} 100` oder `eco give {name} 100 rubies order:{id}`.

## Web-Panel

Setze `web-panel.enabled: true` und starte neu. Der Token wird in `plugins/IBEconomy/web-token.txt` erstellt. Öffne `http://<Server>:8765/` und gib den Token ein. Das Panel zeigt nur Daten und kann keine Kontostände ändern. Für Zugriff aus dem Internet setze HTTPS davor (nginx, Cloudflare Tunnel) oder lass `bind: 127.0.0.1` und nutze einen SSH-Tunnel.

**Diagramme (1.1.2).** Die Statistikseite zeigt Diagramme für einen Tag, eine Woche, einen Monat und ein halbes Jahr. Die separate öffentliche Top-Seite für Spieler steht unter „Neu in 1.1.2“.

## Für Entwickler

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "Quest-Belohnung");
```

Events: `IBTransactionEvent` (abbrechbar, vor einer Überweisung) und `IBBalanceChangeEvent` (nach jeder Änderung).

## Bauen

```
gradle build
```

Das Jar liegt danach in `build/libs/`. Die Version steht an einer Stelle: `version=` in `gradle.properties`. GitHub Actions baut jeden Push; ein Tag `v1.0.0` veröffentlicht ein Release (der Tag muss zu `gradle.properties` passen).

## Lizenz

Copyright © 2026 Igrobar. Alle Rechte vorbehalten. IB Economy ist kostenlos, aber **nicht Open Source**. Volltext: [LICENSE](../LICENSE).

- **Erlaubt:** das Plugin von GitHub oder SpigotMC herunterladen und auf beliebig vielen Servern nutzen, auch auf kostenpflichtigen; Konfiguration, Sprach- und Währungsdateien ändern; eigene Plugins schreiben, die es über API, Vault oder PlaceholderAPI nutzen.
- **Ohne schriftliche Erlaubnis des Autors nicht erlaubt:** den Code ändern, Forks oder veränderte Builds erstellen, das Plugin oder seinen Code irgendwo neu hochladen oder verbreiten, es verkaufen oder in kostenpflichtige Pakete aufnehmen, den Namen des Autors entfernen.
- **Erlaubnis:** ein [Issue](https://github.com/mdreval/IBEconomy/issues) öffnen oder dem Autor auf SpigotMC schreiben.

Das Plugin wird ohne jede Gewährleistung bereitgestellt.
