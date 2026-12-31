[English](NETWORK.md) · [Русский](NETWORK.ru.md) · [Українська](NETWORK.uk.md) · **Deutsch** · [Español](NETWORK.es.md) · [Français](NETWORK.fr.md) · [Polski](NETWORK.pl.md) · [Português](NETWORK.pt.md) · [Türkçe](NETWORK.tr.md) · [中文](NETWORK.zh.md)

# Servernetzwerk: die ausführliche Anleitung

Für Version 1.5.2 und neuer. Du brauchst sie, wenn deine Karten auf **verschiedenen** Servern liegen (Hub auf einem, Anarchie auf dem zweiten, Survival auf dem dritten) und die Spieler über BungeeCord, Velocity oder Waterfall wechseln.

> **Alle Karten auf einem Server? Dann brauchst du nichts davon.** Lass `storage.type: sqlite` und `network.enabled: false`. MySQL ist nicht nötig, alles läuft wie bisher aus Dateien.

**Inhalt:** [1. So funktioniert es](#how) · [2. Was du brauchst](#need) · [3. Die MySQL-Datenbank](#mysql) · [4. Alte Daten übernehmen](#move) · [5. config.yml auf jedem Server](#config) · [6. Gleiche Dateien](#files) · [7. Start und Prüfung](#check) · [8. Hub auf eigenem Server](#hub) · [9. Was gemeinsam ist](#shared) · [Arenen und Events (1.6.0)](#v160) · [10. Sicherheit](#safety) · [Sichern und Zurückholen (1.6.0)](#backup) · [11. Redis](#redis) · [12. Fehler](#errors) · [13. Fragen](#faq)

> [!TIP]
> **1.5.7.** Mehrere gleiche Hubs: Alles, was in einem steht, erscheint im anderen mit einem Klick, auch auf einem anderen Server — [Schritt für Schritt](GUIDE.de.md#editor-copy)

<a id="how"></a>
## 1. So funktioniert es

Alle Server verbinden sich mit **einer MySQL-Datenbank** und speichern dort Geld, Angebote, Post, Kaufaufträge und Verträge. Stellt jemand auf Anarchie etwas in die Auktion, sieht man es eine halbe Sekunde später im Hub und auf Survival.

- **Auf dem Proxy (Velocity, BungeeCord) wird nichts installiert.** Das Plugin liegt nur auf den Spielservern.
- Jede Karte behält ihr eigenes Geld: Anarchie-Dollar werden nicht zu Survival-Dollar.
- Gegenstände wechseln die Karte nicht: Was in der Anarchie-Auktion gekauft wurde, gibt es nur auf Anarchie.

<a id="need"></a>
## 2. Was du brauchst

1. **IB Economy 1.5.2 oder neuer auf allen Servern, überall dieselbe Version.**
2. **Eine MySQL- oder MariaDB-Datenbank** für das ganze Netzwerk, nicht eine pro Server.
3. Einen Proxy, den die Spieler schon nutzen. Er muss die echten UUIDs weitergeben (Velocity: `player-information-forwarding-mode`, BungeeCord: `ip_forward: true`), sonst ist ein Spieler für die Server mehrere Personen.
4. Eine Kopie des Ordners `plugins/IBEconomy` von jedem Server, zur Sicherheit.

<a id="mysql"></a>
## 3. Die MySQL-Datenbank: woher und wie anlegen

**Variante A. Die Server stehen bei einem Hoster.** Öffne im Hosting-Panel den Bereich „Datenbanken“ (Databases, MySQL) und klicke auf „Erstellen“. Das Panel zeigt fünf Werte: Adresse (host), Port (meist 3306), Name der Datenbank, Benutzer, Passwort. Notiere sie für Schritt 5.

**Variante B. Eigener Rechner oder VPS.**

1. Lade MariaDB Server von der offiziellen Seite mariadb.org und installiere ihn. Dabei legst du ein Passwort für `root` fest: merke es dir.
2. Öffne „MySQL Client (MariaDB)“ im Startmenü (unter Linux: `sudo mariadb`) und gib das `root`-Passwort ein.
3. Füge diese Zeilen ein und ersetze `YOUR_PASSWORD` durch ein eigenes langes Passwort:

```sql
CREATE DATABASE ibeconomy CHARACTER SET utf8mb4;
CREATE USER 'ibeconomy'@'localhost' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'localhost';
FLUSH PRIVILEGES;
```

So entstehen die Datenbank `ibeconomy` und der Benutzer `ibeconomy`, der nur diese Datenbank erreicht. Verwende im Plugin nicht `root`.

**Tabellen musst du nicht anlegen**: Das macht das Plugin beim ersten Start.

**Server auf verschiedenen Rechnern?** Dann steht statt `localhost` die Adresse des Rechners, der sich verbindet. Beispiel für einen Server mit der internen Adresse `10.0.0.5`:

```sql
CREATE USER 'ibeconomy'@'10.0.0.5' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'10.0.0.5';
FLUSH PRIVILEGES;
```

In der `config.yml` dieses Servers steht statt `localhost` die Adresse des Datenbank-Rechners. Öffne Port 3306 in der Firewall nur für die Adressen deiner Server, nie für das ganze Internet.

<a id="move"></a>
## 4. Alte Daten übernehmen

Neues Netzwerk ohne Geld? Überspringe diesen Schritt.

Du hast schon einen Server mit Spielern und Geld (Datei `data.db`):

1. Stoppe den Server und kopiere den Ordner `plugins/IBEconomy` an einen sicheren Ort.
2. Setze in der `config.yml` dieses Servers `storage.type: mysql` und die Daten der Datenbank (Abschnitt `storage` aus Schritt 5).
3. Starte den Server und gib ein:

```text
/ibe import sqlite
/ibe confirm
```

4. Starte den Server neu.

Alles zieht um: Guthaben, Verlauf, Einlagen, Kredite, Grundstücke, Aufgabenfortschritt. Entweder alles oder nichts. Die alte Datei bleibt als `data.db.moved-to-mysql` daneben liegen. Hat ein Spieler schon Geld in MySQL, bleibt das größere Guthaben.

Auktionsangebote, Post, Kaufaufträge und Verträge ziehen beim ersten Start mit `network.enabled: true` von selbst um. Ihre alten Dateien bleiben in `data/` mit der Endung `.moved-to-mysql`.

**Du teilst einen Server auf mehrere auf?** Übernimm zuerst die Daten wie oben und verteile dann die Welten. Benenne Karten in `world-groups` nicht um: Das Geld ist unter dem Kartennamen gespeichert.

<a id="config"></a>
## 5. config.yml auf jedem Server

**Der Abschnitt `storage` ist auf allen Servern gleich:**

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

**Die Abschnitte `network` und `world-groups` sind verschieden.** Ein fertiges Beispiel für drei Server.

Der **Hub**-Server:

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

Der **Anarchie**-Server:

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

Der **Survival**-Server:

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

Die zwei wichtigsten Regeln:

- **Jeder Server hat einen eigenen `server-name`.** Zwei gleiche Namen sind ein Fehler, das Plugin meldet ihn in der Konsole.
- **In `world-groups` stehen auf jedem Server alle Karten des Netzwerks, die Welten aber nur dort, wo sie wirklich liegen.** `[]` heißt „diese Karte gibt es, aber auf einem anderen Server“. Deshalb stört es nicht, dass die Welten überall `world` heißen.

Lass `run-global-tasks: true` überall stehen. Steuern, Lotterie und Wipe macht trotzdem nur ein Server: Die Server einigen sich selbst, und fällt er aus, übernimmt ein anderer. `false` brauchst du nur für einen Server, der das nie tun soll.

<a id="files"></a>
## 6. Gleiche Dateien auf allen Servern

Richte einen Server ein und kopiere dann auf die anderen:

| Ordner oder Datei | Kopieren? |
|---|---|
| `currencies/` | **Immer.** Die Währungen müssen gleich sein |
| `lang/`, `group-names` in `config.yml` | Ja, damit Karten überall gleich heißen |
| `shops/prices.yml`, `shops/exchange-market.yml` | Ja, wenn der Hub den Markt dieser Karte zeigt |
| `shops/shop.yml` | Ja, wenn der Spendenshop auch im Hub geöffnet wird |
| `game/contracts.yml`, `shops/live-auction.yml` | Nötig auf dem Server der Karte; der Hub zeigt sie auch ohne Dateien |
| `clans/clans.yml`, `game/ranks.yml`, `game/stickers.yml` | Ja: Clan, Privilegien und Sticker eines Spielers gelten im ganzen Netzwerk |
| `pvp/arenas.yml` | Nein: Darin stehen die Koordinaten der Arenen in der Welt ihres Servers |
| der Rest von `pvp/`, der Ordner `events/` | Möglich, prüfe danach aber „Wo es läuft“ auf jedem Server |
| `holograms/`, `cases/`, `game/mines/` | Nein: Hologramme, Kisten und Minen stehen in der Welt ihres Servers |
| `data/`, `data.db` | **Niemals kopieren** |
| `economy/`, `land/`, `interface/`, `shops/sell.yml` und die anderen Abschnittsdateien ([Liste](CONFIG.de.md#config-files)) | Ja, gleiche Regeln auf allen Servern. `admin/web-panel.yml`: Zwei Server auf einem Rechner brauchen verschiedene Ports |
| `config.yml` | Möglich, danach `server-name` und `world-groups` anpassen |

<a id="check"></a>
## 7. Start und Prüfung

1. **Starte alle Server neu** (`/ibe reload` reicht für das Netzwerk nicht).
2. Gib auf einem beliebigen Server `/ibe network` ein. Alle Server müssen erscheinen:

```text
/ibe network

Server network: 3 running (messages: database)
● hub (this server) — v1.6.0, players: 4, maps: hub
● anarchy — v1.6.0, players: 21, maps: anarchy
● survival — v1.6.0, players: 17, maps: survival
Shared jobs (taxes, lottery, wipe) are done by another server.
```

3. Gib `/ibe doctor` ein: Es prüft Namen, Versionen, Währungen und Karten aller Server und sagt, was zu ändern ist.
4. Probiere es von Hand, das dauert zwei Minuten:
   - auf Anarchie: `/eco give DeinName 100`, wechsle in den Hub, `/balance dollars` zeigt dieses Geld;
   - auf Anarchie `/ah sell 10`, im Hub `/ah anarchy` öffnen: Das Angebot ist da;
   - kaufe es im Hub mit einem zweiten Spieler und gehe mit ihm auf Anarchie: Der Gegenstand wartet in `/ibmail`.

<a id="hub"></a>
## 8. Hub auf eigenem Server

Der Hub braucht die Welten von Anarchie nicht. Aus dem Hub kann ein Spieler:

- Auktion, Kaufaufträge, Markt und Verträge jeder Karte ansehen: `/ah anarchy`, `/contracts anarchy`;
- kaufen und bieten: Das Geld kommt vom Guthaben jener Karte, der Gegenstand geht in die Post jener Karte;
- in der Live-Auktion bieten (`/bid`), auch wenn sie auf einem anderen Server läuft.

Abgeben kann man Gegenstände für Verträge und Aufträge nur auf der Karte selbst. Ein Preis wartet, bis der Spieler dorthin geht, und wird dann automatisch ausgegeben.

Hologramme im Hub für Karten auf anderen Servern stellst du wie gewohnt auf:

```text
/ibholo create ct contracts anarchy
/ibholo create la liveauction
/ibholo create ah auction anarchy
/ibholo create tops tops anarchy
```

<a id="shared"></a>
## 9. Was gemeinsam ist und was nicht

| Gemeinsam im ganzen Netzwerk | Eigenes auf jedem Server |
|---|---|
| Guthaben, Staatskasse, Verlauf, Ranglisten | Einstellungen und Dateien |
| Auktion, Post `/ibmail`, Pakete, Preisverlauf | Schutzblöcke, Hausregionen |
| Kaufaufträge `/orders` | Schilder- und Kistenshops |
| Verträge und Live-Auktion | Verkaufskisten |
| Marktpreise, schwankende Preise in `/sell` und Menüs | Händler (NPCs) und ihr Vorrat |
| Geschenke, Preise, globale Booster | Hologramme, Statuen, Kisten, Automaten |
| Einlagen, Kredite, Lotterie, Ziele, Aufgaben, Erfolge | Minen |
| Eingefrorene Spieler, Nachrichten an Spieler auf anderen Servern | Inventare (das Plugin fasst sie nicht an) |
| Clans samt Bank, Lager und Tags | |
| Clan-Basen, Aufgaben, Booster, Kriege, Allianzen, Punkte (werden nur einmal gezahlt und gezählt) | |
| Siege in Arenen und Duellen, Sticker (1.6.0) | Arenen, Karten-Events, Kurier, Fallen (1.6.0) |

<a id="v160"></a>
### Arenen, Duelle und Karten-Events im Netzwerk (1.6.0)

All das passiert in einer Welt, darum richtest du es auf dem Server der jeweiligen Karte ein. Markiere die Karte unter „Wo es läuft“ in `/ibe editor` genau dort. Im Hub muss nichts markiert werden.

| Funktion | Auf welchem Server einrichten | Was das ganze Netzwerk teilt |
|---|---|---|
| PvP-Arenen und Duelle | wo die Arena steht. Zum Duell fordern kann man nur Spieler auf demselben Server | Siege, Kämpfer-Tops, Geld |
| Airdrop, Geheimhändler, Wettbewerbe, Boss, Todeskiste | wo die Welten der Karte sind | Belohnungen gehen auf das Konto dieser Karte |
| Kurier | wo die Welten der Karte sind | wie viele Pakete der Spieler heute genommen hat |
| Kampfmodus, Kampfgegenstände, Falle | auf jedem Server, der sie braucht | Neulingsschutz und die Wahl von `/pvp on` · `/pvp off` |
| Sticker | überall dieselbe `game/stickers.yml` | gekaufte Pakete und der getragene Sticker |

**Eine Karte auf zwei Servern (anarchy-1 und anarchy-2)?** Ein geplantes Event startet nur einer von ihnen, der andere wartet. Arenen hat jeder eigene.

Stelle Event-Hologramme auf den Server der Karte: Der Hub sieht nicht, was auf einem anderen Server läuft.

<a id="safety"></a>
## 10. Sicherheit

- **Ein Angebot lässt sich nicht zweimal kaufen.** Angebot, Brief, Preis und Gebot werden in einem Schritt aus der Datenbank genommen, und das gelingt nur einem Server. Der zweite Käufer bekommt sein Geld sofort zurück.
- **Dasselbe Geld lässt sich nicht zweimal ausgeben**, auch nicht auf zwei Servern in derselben Sekunde.
- **Die Datenbank ist weg**: Geschäfte gehen nicht durch („Die Netzwerk-Datenbank antwortet nicht“), Geld und Gegenstände bleiben beim Spieler. Ein Gegenstand auf dem Weg in die Post wartet in `data/network-outbox.txt` und kommt an, sobald die Datenbank zurück ist. Lösche diese Datei nicht.
- **Ein Server ist abgestürzt**: Seine Angebote und Verträge sind sicher, die Live-Auktion beendet ein anderer Server.
- Zeige niemandem das Datenbank-Passwort. Entferne es, bevor du `config.yml` oder einen Screenshot teilst.
- Sichere die Datenbank, zum Beispiel einmal am Tag:

```text
mysqldump -u ibeconomy -p ibeconomy > ibeconomy-backup.sql
```

- **Aktualisiere das Plugin auf allen Servern zusammen**: alle stoppen, Datei ersetzen, starten.
- Plugins, die Inventare zwischen Servern übertragen, stelle so ein, dass Anarchie-Gegenstände nicht nach Survival gelangen. IB Economy überwacht fremde Inventare nicht.

<a id="backup"></a>
### Sichern und Zurückholen im Netzwerk (1.6.0)

- **Eine Sicherung der Datenbank allein genügt.** Darin liegt auch eine frische Kopie der Dateien jedes Servers: die Tabelle `ibeco_files`, ohne Passwörter. Jeder Server hat seine eigene Kopie, ihr Name beginnt mit `server-name`. [Genauer](GUIDE.de.md#mysql-files)
- **`/ibe backup`** sichert die ganze gemeinsame Datenbank und die Dateien des Servers, auf dem du es eingibst.

**Das ganze Netzwerk aus einer vollen Kopie zurückholen**

1. Gib auf dem Server mit der Kopie `/ibe restore full-….zip` und `/ibe confirm` ein.
2. Stoppe **alle** Server.
3. Starte zuerst diesen Server und warte in der Konsole auf die Zeile `Restore: the database was brought back`.
4. Starte die übrigen. Die Datenbank ist für das ganze Netzwerk zurück, die Dateien nur auf dem ersten Server.

**Der Plugin-Ordner eines Servers ist weg**

1. Installiere das Plugin, trage in `config.yml` `storage`, `network` und `world-groups` ein und starte den Server.
2. `/ibe restore mysql` zeigt die Kopien. Nimm die, die mit dem Namen dieses Servers beginnt: `/ibe restore mysql anarchy-1a2b3c`, dann `/ibe confirm`.
3. Starte nur diesen Server neu, die anderen können weiterlaufen.

<a id="redis"></a>
## 11. Brauche ich Redis?

Nein. Standardmäßig (`sync: database`) erfahren die Server Neuigkeiten über dieselbe Datenbank in einer halben Sekunde. Redis macht es sofort und lohnt sich für ein großes Netzwerk, das es schon hat:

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

Die Einstellung muss auf allen Servern gleich sein. MySQL bleibt nötig. Antwortet Redis beim Start nicht, wechselt das Plugin selbst auf die Datenbank und meldet das.

<a id="errors"></a>
## 12. Häufige Fehler

| Was du siehst | Grund und Lösung |
|---|---|
| `/ibe network` zeigt nur diesen Server | Verschiedene Datenbanken. Vergleiche `host`, `database` und `table-prefix`, starte beide Server neu |
| `Access denied for user` | Falscher Benutzer oder falsches Passwort, oder der Benutzer gilt für eine andere Adresse (Schritt 3) |
| `Communications link failure`, `Connection refused` | Datenbank läuft nicht, Adresse falsch oder Port von der Firewall gesperrt |
| „ZWEI SERVER HABEN DENSELBEN server-name“ | Gib den Servern verschiedene Namen und starte neu |
| „network.enabled ist true, aber storage.type ist nicht mysql“ | Setze auf diesem Server `storage.type: mysql` |
| `/ibe doctor`: Karte fehlt in world-groups | Ergänze die Zeile `kartenname: []` |
| Ein Spieler hat auf den Servern verschiedenes Geld | UUID-Weitergabe am Proxy ist aus oder `currencies/` unterscheiden sich |
| Port 8156 oder 8765 ist belegt | Zwei Server auf einem Rechner. Setze in `public-top` und `web-panel` einen anderen `port` oder schalte sie auf den übrigen Servern aus |
| Arena, Kiste oder Boss erscheinen nicht | Die Karte ist auf dem falschen Server markiert. Markiere sie unter „Wo es läuft“ dort, wo die Welten dieser Karte sind |
| Stimmen kommen nicht an | Votifier soll die Stimme an einen beliebigen Server senden: Die Belohnung kommt dorthin, wo der Spieler ist |

<a id="faq"></a>
## 13. Fragen

**Dieselbe Karte auf zwei Servern (anarchy-1 und anarchy-2)?** Ja: verschiedene `server-name`, aber derselbe Kartenname. Geld, Auktion und Verträge sind gemeinsam.

**Darf die Datenbank auf demselben Rechner laufen wie die Server?** Ja, das ist am einfachsten: `host: localhost`.

**Reicht ein schwacher Rechner?** Ja. Das Plugin schreibt nur bei Geschäften in die Datenbank.

**Wie komme ich zu einem Server zurück?** Lass auf diesem einen Server `storage.type: mysql` und `network.enabled: true`, alles läuft weiter. Schaltest du `network` einfach aus, bleiben Angebote und Post in der Datenbank und sind im Spiel nicht zu sehen.

**Dürfen einzelne Server getrennt bleiben?** Ja, schalte dort `network` nicht ein und gib diese Datenbank nicht an.
