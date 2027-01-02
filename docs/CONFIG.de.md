# IB Economy — Konfigurationshandbuch

[English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · **Deutsch** · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

Jede Einstellung des Plugins, Abschnitt für Abschnitt, in einfachen Worten. Zurück zur [README](README.de.md).

## Inhalt

- [Bevor du anfängst](#before-you-start)
- [Dateien des Plugins](#files-of-the-plugin)
- [Grundlagen: Sprache, wer das Geld verwaltet, Karten, Speicher](#basics)
- [Überweisungen, Top, Belohnungen](#transfers-top-rewards)
- [Banknoten, Bank, Umtausch](#banknotes-bank-exchange)
- [Discord, Backups, Admin-Menü, gemeinsame Konten, Schutz, Web-Panel](#service)
- [Staatskasse und Steuern](#treasury-and-taxes)
- [Kredite, Festgeld, Rückgängig, Statistik](#loans-deposits-undo-stats)
- [Verlust beim Tod, Kopfgeld, tägliche Belohnung, Lotterie, Münzwurf](#pvp-and-games)
- [Verkauf, Spenden-Shop, Abos, Münzen, Clans](#selling-and-shops)
- [Discord-Bot, Benachrichtigungen, Limits, Spenden, Zahl-Menü, Handel](#bot-notifications-trade)
- [Schilder, Hologramme, öffentliches Top, Begrüßung, Updates](#signs-holograms-greeting)
- [Befehlsnamen](#command-names)
- [Saisons, Geld zwischen Karten, Regionsshop](#seasons-maps-realty)
- [Verdienst und Minen](#earnings-and-mines)
- [Einkommensteuer, Ziele, Empfehlungen, Versicherung, Spielerkredite, Zweitaccount-Schutz, Promo-Codes, Bedrock](#more-features)
- [Top-Belohnungen](#top-rewards)
- [Grundstücke per Block](#block-privates)
- [Händler (NPC)](#traders)
- [Kisten](#cases)
- [Casino](#casino)
- [Auktion und Post](#auction)
- [Aufgaben](#quests)
- [Saisonpass](#season-pass)
- [Wirtschafts-Events](#economy-events)
- [Hauptmenü](#main-menu)
- [Neu in 1.5.0: Kaufgesuche, Börse, Läden, Verkaufstruhe, kostenpflichtige Befehle, Stimmen](#v150)
- [Neu in 1.5.4: Einstellungen in eigenen Dateien](#v154)
- [Shop-Aktionen und /sell-Preise](#promotions)
- [Währungsdateien](#currency-files)
- [shops/prices.yml und shops/shop.yml](#prices-and-shop)

<a id="before-you-start"></a>
## Bevor du anfängst

- Die allgemeinen Einstellungen und die Schalter aller Funktionen liegen in `plugins/IBEconomy/config.yml`. Die Einstellungen der großen Funktionen haben eigene Dateien: [Liste](#config-files). Öffne sie mit einem Texteditor (Notepad++, VS Code) und speichere in UTF-8.
- Nach dem Bearbeiten `/ibe reload` eingeben (oder den Server neu starten). Netzwerkeinstellungen und Befehlsnamen brauchen einen Neustart.
- **YAML-Regeln.** Nur mit Leerzeichen einrücken, nie mit Tabs; die Einrückung der Nachbarzeilen beibehalten. Text mit Sonderzeichen in Anführungszeichen: `name: "&6Münze"`. Eine Liste ist `[a, b, c]` oder ein `- Eintrag` pro Zeile. `{}` und `[]` bedeuten „leer".
- **Karten.** Viele Einstellungen nehmen eine Karte. Du kannst die Gruppe (`survival_group`), den Kurznamen (`survival`) oder eine beliebige Welt der Karte schreiben.
- **Währung.** `currency: ""` ist die Hauptwährung (meist Dollar). Sonst die Währungs-ID schreiben — der Dateiname in `currencies/` (`rubies`).
- **Farben.** `&a`, `&6`, `&l` usw. funktionieren in Namen und Texten.
- **Jede Funktion lässt sich ausschalten** mit `enabled: false` in ihrem Abschnitt.
- **Updates reparieren die Datei selbst.** Löschst du versehentlich einen ganzen Abschnitt, kommt er beim nächsten Start mit Standardwerten am Dateiende zurück. Gelöschte Grundstückskarten, Blockarten, Effekte und eigene Währungen kommen nicht zurück — das ist deine Entscheidung.
- `config-version` oben ist die Version der Datei. Nicht ändern: Das Plugin macht damit einmalige Updates (z. B. neue Einstellungen einmal hinzufügen).
- Einen Abschnitt auf Standard zurücksetzen? Lösche seine Datei (zum Beispiel `economy/bank.yml`) und starte neu: Eine neue mit Standardwerten und Kommentaren wird erstellt. Verschwindet `config.yml` selbst, holt das Plugin sie aus der letzten guten Kopie in `backups/config/` zurück.

<a id="files-of-the-plugin"></a>
## Dateien des Plugins

| Datei | Was es ist |
|---|---|
| `config.yml` | Allgemeine Einstellungen, kleine Funktionen, Schalter aller Funktionen. |
| `currencies/*.yml` | Eine Datei pro Währung: `dollars.yml`, `rubies.yml`. Siehe [Währungsdateien](#currency-files). |
| `lang/*.yml` | Alle Nachrichten in 10 Sprachen. Jeder Text ist änderbar; fehlende Zeilen werden beim Start ergänzt. |
| `shops/prices.yml` | Preise für `/sell` und `[SellAll]`-Schilder. |
| `shops/shop.yml` | Artikel des Spenden-Shops `/donateshop`. |
| `game/mines.yml`, `holograms/holograms.yml`, `game/goals.yml` | Im Spiel erstellte Minen, Hologramme und Serverziele. Von Hand änderbar, danach `/ibe reload`. |
| `holograms/holograms-templates.yml`, `shops/traders-templates.yml`, `shops/traders.yml` | Hologramm-Vorlagen (Texte, Farben, Animationen) · Händler, ihre Waren und Vorlagen. `traders-state.yml` speichert den Vorrat. Vorlagen: `shops/traders-templates.yml`, aufgestellte Händler: `shops/traders.yml`. |
| `cases/cases-templates.yml`, `cases/cases.yml` | Kisten-Vorlagen (Preise, Kosten, Ränge, magische Totems) · aufgestellte Kisten. |
| `data.db` | Die SQLite-Datenbank (Guthaben, Verlauf, Grundstücke...). Nicht bearbeiten. |
| `backups/` | Guthaben-Backups `balances-<Datum>.csv`. |
| `backups/full-….zip` | Volle Sicherung (1.6.0). [→](GUIDE.de.md#full-backup) |
| `events/*.yml`, `pvp/*.yml` | Neu in 1.6.0: womit man anfängt. [→](GUIDE.de.md#v160) |
| `web-token.txt` | Login-Token des Web-Panels. |
| `admin-actions.log` | Protokoll von Admin-Aktionen, Sperren und Zweitaccount-Warnungen. |

<a id="config-files"></a>
### Wo jeder Abschnitt liegt

In dieser Referenz steht eine Einstellung mit ihrem Abschnitt: `bank.afk-minutes` ist die Zeile `afk-minutes` im Abschnitt `bank`. Das erste Wort zeigt, welche Datei du öffnest. Der Schalter eines Abschnitts, etwa `bank.enabled`, steht in `config.yml`. Abschnitte, die in der Tabelle fehlen, liegen ebenfalls in `config.yml`.

| Abschnitt | Datei | Was es ist |
|---|---|---|
| `bank` | `economy/bank.yml` | Bank |
| `loans` | `economy/loans.yml` | Kredite |
| `term-deposits` | `economy/term-deposits.yml` | Festgeld |
| `treasury` | `economy/treasury.yml` | Serverkasse |
| `auto-balance` | `economy/auto-balance.yml` | Auto-Balance |
| `economy-events` | `economy/economy-events.yml` | Wirtschafts-Events |
| `map-transfer` | `economy/map-transfer.yml` | Geld zwischen Karten |
| `earnings` | `economy/earnings.yml` | Geld für Mobs und Erz |
| `command-costs` | `economy/command-costs.yml` | Bezahlte Befehle |
| `subscriptions` | `economy/subscriptions.yml` | Regelmäßige Zahlungen |
| `auction` | `shops/auction.yml` | Auktion |
| `market` | `shops/market.yml` | Börse |
| `donation-market` | `shops/donation-market.yml` | Spendenmarkt |
| `orders` | `shops/orders.yml` | Kaufgesuche |
| `sell` | `shops/sell.yml` | Verkauf an den Server |
| `sell-chests` | `shops/sell-chests.yml` | Verkaufstruhe und Stab |
| `signs` | `shops/signs.yml` | Ladenschilder |
| `player-shops` | `shops/player-shops.yml` | Laden-Vitrine und Suche |
| `donations` | `shops/donations.yml` | Aufladen per Website |
| `traders` | `shops/traders-settings.yml` | Händler |
| `jobs` | `game/jobs.yml` | Berufe |
| `quests` | `game/quests.yml` | Aufgaben |
| `pass` | `game/pass.yml` | Season-Pass |
| `daily` | `game/daily.yml` | Tägliche Belohnung |
| `playtime-rewards` | `game/playtime-rewards.yml` | Belohnung für Spielzeit |
| `boosters` | `game/boosters.yml` | Booster |
| `mines` | `game/mines-settings.yml` | Minen |
| `casino` | `game/casino.yml` | Casino |
| `contracts` | `game/contracts-settings.yml` | Server-Aufträge |
| `votes` | `game/votes.yml` | Vote-Belohnungen |
| `private-blocks` | `land/private-blocks.yml` | Schutzblöcke |
| `realty` | `land/realty.yml` | Immobilien |
| `menu` | `interface/menu.yml` | Hauptmenü |
| `menu-items` | `interface/menu-items.yml` | Menü-Items |
| `custom-menus` | `interface/custom-menus.yml` | Eigene Menüs |
| `holograms` | `holograms/holograms-settings.yml` | Hologramme |
| `player-tops` | `holograms/player-tops.yml` | Top-Kills und Spielzeit |
| `top-statues` | `holograms/top-statues.yml` | Top-Statuen |
| `top-rewards` | `holograms/top-rewards.yml` | Top-Preise |
| `public-top` | `holograms/public-top.yml` | Topliste im Web |
| `cases` | `cases/cases-settings.yml` | Kisten |
| `clan-system` | `clans/clan-system.yml` | Clans |
| `web-panel` | `admin/web-panel.yml` | Web-Panel |
| `dupe-watch` | `admin/dupe-watch.yml` | Dupe-Wache |
| `wipe-schedule` | `admin/wipe-schedule.yml` | Geplanter Geld-Wipe |
| `join-message` | `admin/join-message.yml` | Begrüßung |
| `commands` | `admin/commands.yml` | Befehlsnamen |

<a id="basics"></a>
## Grundlagen: Sprache, wer das Geld verwaltet, Karten, Speicher

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `config-version` | `1` | Version der Datei. Nicht ändern. |
| `language` | `en` | Sprache der Nachrichten: `en ru uk de es fr pl pt tr zh`. |
| `use-player-language` | `true` | Jeder Spieler sieht Nachrichten in der Sprache seines Minecraft-Clients; die Konsole nutzt `language`. |
| `startup-banner` | `true` | Das IB-Economy-Logo mit Version, Speicher, Währungen und Funktionen in der Konsole beim Start. `false` — eine kurze Zeile. |
| `economy-provider` | `ibeconomy` | Wer das Geld verwaltet. `ibeconomy` — dieses Plugin (empfohlen), es registriert sich in Vault und übernimmt `/balance /pay /baltop`. Ein Pluginname (`CMI`, `Essentials`, `XConomy`...) — dieses Plugin verwaltet die Hauptwährung, IB Economy ergänzt über Vault eigene Währungen und Funktionen. `auto` — ein anderes Economy-Plugin, falls gefunden. |
| `external-mode.disable-own-balance-commands` | `true` | Verwaltet ein anderes Plugin das Geld, werden unsere `/balance /pay /baltop /paytoggle /eco` nicht registriert, damit sie nicht kollidieren. |
| `world-groups` | `{}` | Karten. Welten einer Gruppe teilen ein Guthaben: `survival_group: [survival, survival_nether, survival_the_end]`. Nicht aufgeführte Welten gehören zu `default`. Benenne keine Gruppe um, auf der schon Geld liegt. |
| `group-names` | `{}` | Kartennamen für Spieler: `survival_group: "Survival"` oder pro Sprache (`en: "Anarchy"`, `de: "Anarchie"`). |
| `no-income-maps` | `[hub]` | auf diesen Karten lässt sich kartenbezogenes Geld nicht verdienen: `/sell` und sell all, Verkaufsschilder, Händler ohne eigene Karte, Mobs und Erz, Umtausch in Dollar, Kredite, Einlösen von Schecks, Dollar-Promocodes, die Bank und Festgeldanlagen. Rubine (globale Währung) sind nicht betroffen. `[]` — keine Grenze. [Hub und gesperrte Karten](GUIDE.de.md#map-limits) |
| `storage.type` | `sqlite` | `sqlite` — Datei `data.db`, nichts einzurichten. `mysql` — MySQL/MariaDB (nötig für ein Servernetzwerk). |
| `storage.mysql.host / port / database / user / password` | `localhost / 3306 / minecraft / root / ""` | MySQL-Verbindung. |
| `storage.mysql.parameters` | `useSSL=false&characterEncoding=utf8` | Zusätzliche Verbindungsoptionen. |
| `storage.mysql.pool-size` | `4` | Wie viele Verbindungen offen bleiben. |
| `storage.table-prefix` | `ibeco_` | Präfix der Plugin-Tabellen. |
| `storage.autosave-seconds` | `5` | Wie oft geänderte Guthaben in die Datenbank geschrieben werden. Beim Herunterfahren wird alles geschrieben. |
| `storage.offline-cache-minutes` | `5` | Wie lange Guthaben von Offline-Spielern nach Gebrauch im Speicher bleiben. |
| `history.enabled` | `true` | Jede Operation protokollieren (wer, wie viel, wo, wofür) für `/history` und `/eco history`. |
| `history.keep-days` | `90` | Wie viele Tage der Verlauf bleibt. |
| `format.thousands-separator` | `" "` | Tausendertrennzeichen: `1 500`. |
| `format.decimal-separator` | `"."` | Dezimaltrennzeichen: `1 500.50`. |

**Servernetzwerk** (`network`). Ein Server — `enabled: false` lassen und nichts anfassen. Mehrere Server hinter BungeeCord/Velocity mit gemeinsamem Geld: auf jedem Server `storage.type: mysql` mit derselben Datenbank, `network.enabled: true`, ein eigener `server-name`, gleiche `currencies/` und `world-groups`. Braucht einen Neustart. Schritt für Schritt, mit fertigen Beispielen für drei Server: [Netzwerk-Anleitung](NETWORK.de.md).

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `network.enabled` | `false` | Netzwerkmodus einschalten. |
| `network.server-name` | `""` | Eindeutiger Name dieses Servers (`survival`, `skyblock`). |
| `network.sync` | `database` | Wie Server von Änderungen erfahren: `database` (Tabelle `ibeco_sync`, nichts zu installieren, etwa `poll-millis` Verzögerung) oder `redis` (sofort, braucht Redis). |
| `network.poll-millis` | `500` | Wie oft die Datenbank im Modus `database` geprüft wird. |
| `network.run-global-tasks` | `true` | Steuern, Lotterie, Einlagen und andere gemeinsame Aufgaben. Lass überall `true`: Ein Server wird automatisch gewählt, fällt er aus, übernimmt ein anderer. `false` — dieser Server macht sie nie. |
| `network.redis.host / port / username / password / channel` | `localhost / 6379 / "" / "" / ibeconomy` | Redis-Verbindung; `username` nur für Redis 6+ mit ACL. |

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `hooks.vault` | `true` | In Vault registrieren (Hauptwährung). |
| `hooks.vault-unlocked` | `true` | In VaultUnlocked registrieren (alle Währungen). |
| `hooks.route-transfers-to-sender-group` | `true` | Bewegt ein Shop oder Markt Geld zwischen Spielern über Vault, bekommt der Empfänger es auf der Karte des Absenders. |

<a id="transfers-top-rewards"></a>
## Überweisungen, Top, Belohnungen

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `pay.offline-income-message` | `true` | Beim Beitritt sagen, wie viel Geld in der Abwesenheit kam. |
| `pay.confirm-above` | `10000` | Überweisungen ab diesem Betrag brauchen eine Bestätigung im Menü. `0` — nie. |
| `pay.requests` | `true` | `/payrequest` — einen Spieler um Geld bitten (Buttons Bezahlen / Ablehnen). |
| `pay.min-playtime-minutes` | `60` | Geld weitergeben (`/pay`, Banknoten, gemeinsame Konten) erst nach so vielen Spielminuten. Stoppt frische Zweitaccounts. `0` — keine Grenze. `ibeconomy.bypass.playtime` hebt sie auf. |
| `top.size` | `100` | Wie viele Spieler das Top speichert. |
| `top.refresh-seconds` | `60` | Wie oft das Top neu berechnet wird. |
| `top.menu` | `true` | `/baltop` öffnet ein Menü mit Köpfen; `false` — Text im Chat. |

**Spielzeit-Belohnung** (`playtime-rewards`): Geld alle N Minuten aktiven Spielens; AFK-Zeit zählt nicht.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `enabled` | `true` | An/aus. |
| `interval-minutes` | `30` | Wie oft die Belohnung kommt. |
| `disabled-maps` | `[hub]` | Karten, auf denen die Zeit nicht zählt. |
| `afk-minutes` | `5` | Wer länger nichts tut, ist AFK. |
| `mode` | `best` | `best` — nur die größte Belohnung, für die der Spieler das Recht hat; `all` — alle passenden. |
| `rewards.<name>.permission` | `""` / `ibeconomy.reward.vip` | Wer diese Belohnung bekommt. Leer — alle. Jeder Rechtename geht. |
| `rewards.<name>.currency` | `""` | Währung der Belohnung. |
| `rewards.<name>.amount` | `50` / `100` | Betrag. |
| `rewards.<name>.commands` | `[]` | Konsolenbefehle bei Auszahlung, `%player%` ist der Name. |
| `rewards.<name>.maps` | `[]` | Nur auf diesen Karten (leer — überall). So zahlen Karten unterschiedlich. |

<a id="banknotes-bank-exchange"></a>
## Banknoten, Bank, Umtausch

**Banknoten** — `/withdraw <Betrag> [Währung]` macht Geld zu einem Gegenstand; Rechtsklick löst ihn ein. Jede Banknote funktioniert einmal, eine Kopie nicht.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `banknotes.enabled` | `true` | An/aus. |
| `banknotes.material` | `PAPER` | Gegenstand der Banknote. |
| `banknotes.minimum` | `1` | Kleinste Banknote. |
| `banknotes.same-map-only` | `true` | Nur auf der Karte einlösbar, auf der sie geschrieben wurde — Anarchie-Geld kommt nicht nach Survival. |
| `banknotes.personal` | `true` | `/withdraw <Betrag> [Währung] <Spieler>` — nur dieser Spieler kann sie einlösen (`ibeconomy.banknote.personal`). |

**Bank** — `/bank`: Ersparnisse mit Zinsen. Geld in der Bank wird nicht von Shops oder `/pay` ausgegeben.

Dateien: `economy/bank.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `bank.enabled` | `true` | An/aus. |
| `bank.currency` | `""` | Währung der Bank. |
| `bank.interest-interval-minutes` | `60` | Wie oft Zinsen kommen. |
| `bank.interest-only-online` | `true` | Zinsen nur für Spieler, die online sind. |
| `bank.afk-minutes` | `5` | AFK-Spieler bekommen keine Zinsen. `0` — alle bekommen sie. |
| `bank.levels.<n>.capacity` | `10000 / 50000 / 250000` | Wie viel eine Stufe fasst. |
| `bank.levels.<n>.interest-percent` | `0.2 / 0.3 / 0.4` | Zinsen pro Auszahlung. |
| `bank.levels.<n>.max-interest` | `20 / 150 / 400` | Obergrenze einer Auszahlung (`0` — keine). |
| `bank.levels.<n>.upgrade-cost` | `0 / 5000 / 25000` | Preis der Stufe (`/bank upgrade`). Weitere Stufen genauso hinzufügen. |

**Umtausch** — `/exchange <von> <nach> <Betrag>`.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `exchange.enabled` | `true` | An/aus. |
| `exchange.fee-percent` | `0` | Gebühr in Prozent (in die Staatskasse). |
| `exchange.rates` | `rubies-dollars: 100` | `a-b: N` bedeutet 1 a = N b. Nur aufgeführte Richtungen gehen. Keinen Umtausch in beide Richtungen zwischen einer Pro-Karte- und einer serverweiten Währung erlauben, sonst wandert Geld zwischen Karten. |
| `exchange.credit-maps` | `[]` | Karten für die Kartenknöpfe beim Umtausch im Hub (`no-income-maps`): `/exchange` fragt dort im Chat, wohin die Dollar gehen, wie `/daily`; auch direkt `/exchange rubies dollars 5 virus`. `[]` — alle Karten außer `no-income-maps`. |

<a id="service"></a>
## Discord, Backups, Admin-Menü, gemeinsame Konten, Schutz, Web-Panel

Dateien: `admin/web-panel.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `discord.enabled` | `false` | Benachrichtigungen in einen Discord-Kanal per Webhook. |
| `discord.webhook-url` | `""` | Kanaleinstellungen → Integrationen → Webhooks → URL kopieren. |
| `discord.large-transfer` | `10000` | Überweisungen ab diesem Betrag melden. |
| `discord.admin-actions` | `true` | Admin-give/take/set, Wipes, Importe melden. |
| `discord.donations` | `true` | Spenden-Aufladungen melden. |
| `backups.every-hours` | `24` | Automatisches Guthaben-Backup alle N Stunden (`0` — nur manuell, `/ibe backup`). |
| `backups.keep` | `7` | Wie viele letzte Backups bleiben. Wiederherstellen: `/ibe restore <Datei>`. |
| `backups.full` | `true` | volle Kopie zusammen mit den Kontoständen (1.6.0). [→](GUIDE.de.md#full-backup) |
| `backups.full-keep` | `5` | wie viele davon behalten |
| `backups.history-days` | `30` | wie viele Tage der Verlauf mitkommt, 0 — alles |
| `backups.files-in-mysql` | `true` | eine Kopie der Plugin-Dateien in der MySQL-Datenbank halten (1.6.0). [→](GUIDE.de.md#mysql-files) |
| `admin-menu.step` | `100` | `/ibe players`: Betrag pro Klick; Shift — ×10. |
| `shared-accounts.enabled` | `true` | `/account` — ein Konto für Clan, Stadt oder Team; Mitglieder zahlen ein und ab. |
| `shared-accounts.max-per-player` | `3` | Wie viele Konten ein Spieler besitzen kann. |
| `protection.enabled` | `true` | Achtet auf Spieler, die zu schnell zu viel Geld bekommen, und warnt Admins (`ibeconomy.protection.alerts`) und Discord. |
| `protection.window-minutes` | `10` | Zeitfenster der Prüfung. |
| `protection.freeze` | `false` | `true` — so einen Spieler sofort sperren (keine Überweisungen, Banknoten, Umtausch, Bankabhebungen) bis `/ibe unfreeze <Spieler>`. |
| `protection.limits.<Währung>` | `dollars: 100000`, `rubies: 1000` | Grenze pro Fenster. Währungen ohne Zeile werden nicht geprüft. |
| `web-panel.enabled` | `false` | Admin-Seite im Browser (nur lesen): Summen, Top, Spielersuche, Verlauf, Statistik. |
| `web-panel.bind` | `0.0.0.0` | `127.0.0.1` — nur dieser Rechner (über SSH-Tunnel). |
| `web-panel.port` | `8765` | Port; beim Hoster öffnen. |
| `web-panel.token` | `""` | Login-Token; leer — wird in `web-token.txt` erstellt. Für Internetzugriff HTTPS davorschalten. |

<a id="treasury-and-taxes"></a>
## Staatskasse und Steuern

**Staatskasse** — Steuern, Gebühren und Verluste verschwinden nicht, sondern landen hier; Preise und Kredite können daraus bezahlt werden. `/treasury` — ansehen; Admins: `give`, `take`, `add`.

Dateien: `economy/treasury.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `treasury.enabled` | `true` | An/aus. |
| `treasury.command` / `aliases` | `treasury` / `[]` | Befehlsname und Aliase. |
| `treasury.collect.<Quelle>` | `true` | Was in die Staatskasse geht: `pay-tax`, `exchange-fee`, `wealth-tax`, `inactive-tax`, `loans`, `lottery`, `bounty`, `coinflip`, `casino`, `death`, `shop`, `subscriptions`, `map-transfer`, `realty`, `income-tax`, `insurance`, `private-blocks`. `false` — dieses Geld verlässt einfach die Wirtschaft. |

**Vermögenssteuer** — alle `interval-hours` wird ein Prozentsatz des Betrags über `threshold` genommen. Beispiel: Schwelle 1 000 000, 0.5%, Guthaben 3 000 000 → Steuer 10 000.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `wealth-tax.enabled` | `false` | An/aus. |
| `wealth-tax.interval-hours` | `24` | Wie oft. |
| `wealth-tax.threshold` | `1000000` | Geld darunter wird nie besteuert. |
| `wealth-tax.percent` | `0.5` | Prozent vom Teil über der Schwelle. |
| `wealth-tax.currencies` / `maps` | `[]` | Nur diese Währungen / Karten (leer — alle). |
| `wealth-tax.exempt-players` | `[]` | Nie besteuerte Namen (auch das Recht `ibeconomy.tax.exempt`). |

**Inaktivitätssteuer** — Spieler, die `after-days` Tage weg sind, verlieren alle `interval-hours` einen Prozentsatz; ihr Geld kehrt in die Wirtschaft zurück.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `inactive-tax.enabled` | `false` | An/aus. |
| `inactive-tax.after-days` | `60` | Tage ohne Beitritt. |
| `inactive-tax.interval-hours` | `24` | Wie oft. |
| `inactive-tax.percent` | `5` | Prozent des Guthabens. |
| `inactive-tax.min-balance` | `1000` | Nie darunter. |
| `inactive-tax.currencies` / `maps` | `[]` | Nur diese (leer — alle). |

<a id="loans-deposits-undo-stats"></a>
## Kredite, Festgeld, Rückgängig, Statistik

**Kredite vom Server** — `/loan take <Betrag>`, `/loan repay [Betrag|all]`.

Dateien: `economy/loans.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `loans.enabled` | `true` | An/aus. |
| `loans.command` / `aliases` | `loan` / `[credit]` | Befehl. |
| `loans.currency` | `""` | Währung. |
| `loans.min-amount` / `max-amount` | `100` / `5000` | Kredithöhe. |
| `loans.max-by-bank-level.<Stufe>` | `2: 10000`, `3: 25000` | Größere Kredite für höhere Bankstufen. |
| `loans.interest-percent` | `10` | Schuld = Betrag + dieser Prozentsatz. |
| `loans.term-days` | `7` | Tage zur Rückzahlung. |
| `loans.min-playtime-hours` | `5` | Nötige Spielstunden für einen Kredit. |
| `loans.from-treasury` | `false` | `true` — Kredite kommen aus der Staatskasse (leere Kasse — keine Kredite). |
| `loans.overdue.fine-percent` | `5` | Einmalige Strafe bei Verzug. |
| `loans.overdue.block-transfers` | `true` | Säumige Spieler können nicht `/pay` nutzen oder Banknoten schreiben. |
| `loans.overdue.auto-collect` | `true` | Die Schuld wird automatisch vom Guthaben genommen. |

**Festgeld** — `/termdeposit open <Plan> <Betrag>`: Geld ist für einige Tage gesperrt und kommt mit Zinsen zurück; vorzeitig `close <id>` — ohne Zinsen.

Dateien: `economy/term-deposits.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `term-deposits.enabled` | `true` | An/aus. |
| `term-deposits.command` / `aliases` | `termdeposit` / `[term]` | Befehl. |
| `term-deposits.currency` | `""` | Währung. |
| `term-deposits.max-active` | `3` | Gleichzeitige Festgelder pro Spieler. |
| `term-deposits.interest-from-treasury` | `false` | `true` — Zinsen aus der Staatskasse (keine, wenn sie knapp ist). |
| `term-deposits.plans.<Plan>.days / percent / min / max` | `week: 7 / 3 / 1000 / 100000`, `month: 30 / 15 / 5000 / 500000` | Pläne: Dauer, Zinsen, kleinster und größter Betrag. Eigene hinzufügen. |
| `undo.enabled` | `true` | `/eco undo <id>` macht eine Operation aus `/eco history` rückgängig; eine Überweisung geht an den Absender zurück. |
| `stats.enabled` | `true` | `/eco stats [Tage]` und die Statistik-Seite des Web-Panels: erzeugtes und entferntes Geld. |
| `stats.keep-days` | `200` | Tage täglicher Schnappschüsse. |

<a id="pvp-and-games"></a>
## Verlust beim Tod, Kopfgeld, tägliche Belohnung, Lotterie, Münzwurf

**Verlust beim Tod** — Spieler verlieren beim Tod einen Teil des Guthabens (nur auf den genannten Karten).

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `death-loss.enabled` | `false` | An/aus. |
| `death-loss.maps` | `[anarchy]` | Wo es gilt. |
| `death-loss.only-pvp` | `true` | Nur bei Tod durch einen Spieler. |
| `death-loss.percent` | `10` | Prozent des Guthabens. |
| `death-loss.max` | `0` | Obergrenze (`0` — keine). |
| `death-loss.min-balance` | `0` | Darunter geht nichts verloren. |
| `death-loss.to` | `killer` | Wohin das Geld geht: `killer`, `banknote` (fällt als Banknote), `treasury`, `none`. |
| `death-loss.no-killer` | `banknote` | Dasselbe, wenn kein Spieler getötet hat (`only-pvp: false`). |

Nicht betroffen: `ibeconomy.deathloss.exempt`; eine Versicherung kann es decken.

**Kopfgeld** — `/bounty set <Spieler> <Betrag>`; töte das Ziel, um es zu bekommen.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `bounty.enabled` | `true` | An/aus. |
| `bounty.command` / `aliases` | `bounty` / `[hunt]` | Befehl. |
| `bounty.currency` | `""` | Währung. |
| `bounty.min` / `max` | `100` / `0` | Grenzen (`0` — kein Maximum). |
| `bounty.fee-percent` | `5` | Gebühr beim Aussetzen (in die Staatskasse). |
| `bounty.expire-days` | `7` | Nicht eingelöste Kopfgelder gehen an die Aussetzer zurück. |
| `bounty.maps` | `[]` | Nur auf diesen Karten. |
| `bounty.disabled-maps` | `[hub]` | Hier kann kein Kopfgeld gesetzt werden (der Hub); es wird auf der Karte eingelöst, auf der es gesetzt wurde. |
| `bounty.menu` | `true` | `/bounty list` als Menü. |
| `bounty.discord` | `true` | In Discord ankündigen. |

**Tägliche Belohnung** — `/daily`.

Dateien: `game/daily.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `daily.enabled` | `true` | An/aus. |
| `daily.command` / `aliases` | `daily` / `[reward]` | Befehl. |
| `daily.currency` | `""` | Währung. |
| `daily.amount` | `100` | Grundbelohnung. |
| `daily.streak-bonus` | `50` | Extra für jeden Tag in Folge. |
| `daily.max-streak` | `7` | Danach wächst die Serie nicht mehr. |
| `daily.cooldown-hours` | `20` | Stunden zwischen Belohnungen. |
| `daily.reset-after-hours` | `48` | Länger verpasst — die Serie beginnt neu. |
| `daily.multipliers.<Recht>` | `ibeconomy.daily.vip: 1.5`, `ibeconomy.daily.premium: 2` | Multiplikator per Recht; der größte gilt. Jeder Rechtename geht. |
| `daily.disabled-maps` | `[]` | Dort kein `/daily`. |
| `daily.remind-on-join` | `true` | Beim Beitritt erinnern, wenn sie bereit ist. |
| `daily.hub-maps` | `[hub, lobby, spawn]` | Im Hub zeigt `/daily` Karten-Buttons, der Spieler wählt die Karte. |
| `daily.reward-maps` | `[]` | Karten, auf die die Belohnung gehen kann (leer — alle). `/daily <Karte>` — direkt dorthin. |
| `daily.choose-map` | `true` | `false` — „hier nicht verfügbar" statt Buttons. |

**Lotterie** — `/lottery buy [Anzahl]`.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `lottery.enabled` | `true` | An/aus. |
| `lottery.command` / `aliases` | `lottery` / `[lotto]` | Befehl. |
| `lottery.currency` | `""` | Währung. |
| `lottery.ticket-price` | `100` | Preis eines Loses. |
| `lottery.max-tickets` | `10` | Lose pro Spieler und Ziehung. |
| `lottery.draw-every-hours` | `24` | Wie oft gezogen wird. |
| `lottery.treasury-percent` | `10` | Anteil des Topfes für die Staatskasse. |
| `lottery.min-players` | `2` | Weniger Spieler — der Topf wird übertragen. |
| `lottery.broadcast` / `discord` | `true` | Den Gewinner ankündigen. |

**Münzwurf** — seit 1.3.3 im [Casino](#casino) (`casino.coinflip`); der alte Abschnitt `coinflip:` wird automatisch verschoben.

<a id="selling-and-shops"></a>
## Verkauf, Spenden-Shop, Abos, Münzen, Clans

**Verkauf an den Server** — `/sell hand|all|<Item>`, `/worth [Item]`. Preise in `shops/prices.yml`.

Dateien: `shops/sell.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `sell.enabled` | `true` | An/aus (Preise gelten trotzdem für `[SellAll]`-Schilder). |
| `sell.command` / `aliases` | `sell` / `[]` | Befehl. |
| `sell.worth-command` | `worth` | Name des Preisbefehls (leer — keiner). |
| `sell.currency` | `""` | Währung. |
| `sell.daily-limit` | `50000` | Geld, das ein Spieler pro Tag durch Verkauf verdienen kann (`0` — kein Limit). |
| `sell.plain-items-only` | `true` | Benannte oder verzauberte Items werden nicht gekauft. |
| `sell.damaged-items` | `scaled` | 1.4.8: abgenutzte Werkzeuge und Rüstung: `scaled` — Preis × verbleibende Haltbarkeit, `full` — voller Preis, `none` — nicht gekauft. |
| `sell.disabled-maps` | `[]` | Dort kein Verkauf. |
| `sell.floating.enabled` | `false` | Schwankende Preise: viel Verkauf senkt den Preis. |
| `sell.floating.step` | `640` | Alle so viele verkauften Items... |
| `sell.floating.drop-percent` | `5` | ...fällt der Preis um diesen Prozentsatz... |
| `sell.floating.min-percent` | `30` | ...aber nicht unter diesen Prozentsatz vom Grundpreis. |
| `sell.floating.recover-percent-per-hour` | `10` | Preise erholen sich jede Stunde. |

**Spenden-Shop** — `/donateshop`, ein Menü aus `shops/shop.yml`, das Konsolenbefehle ausführt.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `donation-shop.enabled` | `true` | An/aus. |
| `donation-shop.command` / `aliases` | `donateshop` / `[dshop]` | Befehl. |
| `donation-shop.currency` | `rubies` | Standardwährung der Artikel. |
| `donation-shop.disabled-maps` | `[hub]` | Karten, auf denen `shops.default` nicht öffnet (ein eigener Abschnitt, `shops.hub`, funktioniert). |

**Abos** — regelmäßige Zahlungen: Grundstückssteuer, VIP-Gebühr, alles Mögliche. `/subscriptions` — was wann abgebucht wird.

Dateien: `economy/subscriptions.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `subscriptions.enabled` | `false` | An/aus. |
| `subscriptions.command` / `aliases` | `subscriptions` / `[subs]` | Befehl. |
| `list.<id>.enabled` | `true` / `false` | 1.4.4: `false` — diese Zahlung ist aus (die Beispiele sind aus). |
| `list.<id>.name` | `"{t:sub-name-vip}"` | Name für Spieler. `{t:key}` — ein lang-Text in der Sprache des Spielers (`{t:sub-name-privat-tax}` — „Grundstückssteuer“). |
| `list.<id>.permission` | `group.vip` | Wer zahlt (Spieler mit diesem Recht). Leer — alle. |
| `list.<id>.currency` | `""` | Währung. |
| `list.<id>.amount` | `1000` | Fester Betrag. |
| `list.<id>.unit-placeholder` | `""` / `%ibeco_privat_count%` | Eine Zahl aus einem Platzhalter: `%ibeco_privat_count%` — die Block-Grundstücke des Spielers (ohne PlaceholderAPI), oder aus PlaceholderAPI (`%griefprevention_claims%`). |
| `list.<id>.per-unit` | `0` / `50` | ...jede Einheit kostet so viel. |
| `list.<id>.every-days` | `30` | Wie oft. |
| `list.<id>.to` | `treasury` | `treasury` oder `none`. |
| `list.<id>.retry-hours` | `24` | Zu wenig Geld — erneuter Versuch danach. |
| `list.<id>.maps` | `[]` | 1.4.3: von welchem Kartenguthaben abgebucht wird (z. B. `[survival]` — wo die Grundstücke sind), egal wo der Spieler ist. Leer — die aktuelle Karte des Spielers, aber nie im Hub (`no-income-maps`): dort wird nichts abgebucht und keine „nicht bezahlt“-Meldung gezeigt, die Zahlung wartet, bis der Spieler eine Karte betritt. |
| `list.<id>.on-success` / `on-fail` | `[]` / Befehle | Konsolenbefehle nach Zahlung / wenn der Spieler nicht zahlen kann (z. B. Rang entfernen). |

**Münzen** — `/coins withdraw <Betrag>` gibt Münz-Items, `/coins deposit [hand|all]` nimmt sie zurück. Der Server zählt ausgegebene Münzen, Duplikate werden abgelehnt.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `coins.enabled` | `true` | An/aus. |
| `coins.command` / `aliases` | `coins` / `[coin]` | Befehl. |
| `coins.currency` | `""` | Währung. |
| `coins.name` | `"&6Coin %value%"` | Name des Items. |
| `coins.same-map-only` | `true` | Einzahlen nur auf der Karte, auf der sie geholt wurden. |
| `coins.right-click-deposit` | `true` | Rechtsklick auf eine Münze zahlt sie ein. |
| `coins.denominations.<Wert>` | `1: GOLD_NUGGET`, `10: GOLD_INGOT`, `100: GOLD_BLOCK` | Wert → Item. |

**Clanbank** — `/clanbank`, funktioniert mit jedem Clan-Plugin über PlaceholderAPI.

Dateien: `clans/clan-system.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `clan-system.enabled / provider / other-plugins / command / aliases / chat-command / admin-command / ally-command` | `true / auto / [SimpleClans, …] / clan / [clans] / cc / clanadmin / ac` | Eigene Clans: ein/aus, eigene oder aus einem anderen Plugin (`auto`, `own`, `other`), Liste fremder Clan-Plugins, Befehle. Alle übrigen Clan-Einstellungen stehen in `clans/clans.yml`. [→](GUIDE.de.md#clan-system) |
| `clan-system.base / tasks / boosters / salaries / alliances / wars / points: enabled` | `true` | Schalter der Clan-Teile: Basis, Aufgaben, Booster, Gehälter, Allianzen, Kriege, Eroberungspunkte. [→](GUIDE.de.md#clan-153) |
| `clans/clans.yml`: `create`, `disabled-maps`, `rejoin-hours`, `novice-days`, `invite-hours`, `roles`, `levels`, `xp`, `bank`, `vault`, `home`, `chat`, `friendly-fire`, `tag`, `tag-styles`, `rubies`, `wipe`, `inactive`, `base`, `tasks`, `boosters`, `salaries`, `alliances`, `wars`, `points`, `fame` | | Jede Einstellung ist in der Datei erklärt. [→](GUIDE.de.md#clan-system) |
| `clans.enabled` | `true` | An/aus. |
| `clans.command` / `aliases` | `clanbank` / `[cbank]` | Befehl. |
| `clans.currency` | `""` | Währung. |
| `clans.clan-placeholder` | `%simpleclans_clan_tag%` | Liefert den Clannamen (Towny: `%townyadvanced_town%`). |
| `clans.leader-placeholder` | `%simpleclans_is_leader%` | Ob der Spieler der Anführer ist (Towny: `%townyadvanced_is_mayor%`). |
| `clans.leader-values` | `["yes", "true"]` | Werte, die „Anführer" bedeuten. Nur Anführer heben ab. |
| `clans.show-in-top` | `false` | Clanbanken im Top. |
| `clans.tax.enabled / amount / every-days` | `false / 100 / 7` | Mitglieder zahlen regelmäßig in die Clanbank. |

<a id="bot-notifications-trade"></a>
## Discord-Bot, Benachrichtigungen, Limits, Spenden, Zahl-Menü, Handel

Dateien: `shops/donations.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `discord-bot.enabled` | `false` | `!balance [Spieler]` und `!top [Währung]` in Discord (braucht DiscordSRV; Konto mit `/discord link` verknüpfen). |
| `discord-bot.prefix` | `!` | Befehlspräfix. |
| `discord-bot.channels` | `[]` | Kanal-IDs, in denen der Bot antwortet (leer — überall). |
| `discord-bot.top-map` | `default` | Karten, die `!top` zeigt: eine, eine Liste oder `all`. |
| `discord-bot.top-size` | `10` | Plätze in `!top`. |
| `discord-bot.commands.balance / top` | `balance / top` | Namen der Bot-Befehle. |
| `notifications.enabled` | `true` | „+500$" über der Hotbar und ein Ton, wenn Geld eingeht. |
| `notifications.actionbar` | `true` | In der Actionbar anzeigen. |
| `notifications.sound` | `entity.experience_orb.pickup` | Ton (leer — keiner). |
| `notifications.volume` / `pitch` | `0.6` / `1.4` | Lautstärke und Tonhöhe. |
| `notifications.income-only` | `true` | Nur eingehendes Geld. |
| `notifications.min-amount` | `0` | Kleinere Beträge ohne Hinweis. |
| `notifications.types` | `[]` | Nur diese Operationstypen (leer — alle). |
| `pay-limit.enabled` | `true` | Tägliches `/pay`-Limit (gegen Verkauf von Spielgeld). |
| `pay-limit.limits.<Währung>` | `dollars: 100000`, `rubies: 500` | Limit pro Tag. Kein Limit: `ibeconomy.bypass.paylimit`. |
| `donations.enabled` | `true` | `ibtopup <Spieler> <Betrag> <Zahlungs-ID>` für Spenden-Shops (Tebex, EasyDonate). Eine Zahlungs-ID wird nie doppelt geliefert. |
| `donations.command` / `aliases` | `ibtopup` / `[ibdonate]` | Befehl. |
| `donations.console-only` | `true` | Nur Konsole/RCON darf ihn ausführen; `false` — auch Spieler mit `ibeconomy.topup`. |
| `donations.currency` | `rubies` | Spendenwährung. |
| `donations.broadcast` | `false` | Aufladungen im Chat ankündigen. |
| `donations.bonus` | `{}` | Aufladebonus: `1000: 10` — ab 1000 +10%. |
| `pay-menu.enabled` | `true` | `/pay` ohne Argumente öffnet ein Menü mit Spielerköpfen → Betrag → Bestätigung. |
| `pay-menu.amounts` | `[10, 100, 1000, 10000, 100000]` | Betrags-Buttons; „Anderer Betrag" wird im Chat eingegeben. |
| `pay-menu.all-currencies` | `true` | Ein Button zum Währungswechsel. |
| `pay-menu.hide-vanished` | `true` | Unsichtbare Admins ausblenden. |
| `trade.enabled` | `true` | `/trade <Spieler>` — ein sicheres Fenster für Items und Geld; beide bestätigen. |
| `trade.command` / `aliases` | `trade` / `[ibtrade]` | Befehl. |
| `trade.max-distance` | `32` | Wie nah die Spieler sein müssen (`0` — überall auf derselben Karte). |
| `trade.same-map` | `true` | Handel nur auf derselben Karte: Gegenstände und Geld wechseln nicht die Karte, auch nicht mit `max-distance: 0`. |
| `trade.currency` | `""` | Währung. |
| `trade.money-buttons` | `[100, 1000, 10000]` | „+Betrag"-Buttons. |

<a id="signs-holograms-greeting"></a>
## Schilder, Hologramme, öffentliches Top, Begrüßung, Updates

**Schilder.** Zeile 1 ist der Tag. `[Buy]` — vom Server kaufen, `[Sell]` — an den Server verkaufen (Admins erstellen sie). `[Trade]` auf einer Kiste — ein Spielershop. `[SellAll]` — verkauft das ganze Inventar zu `shops/prices.yml`-Preisen. Zeile 2 — Menge, Zeile 3 — Item (`hand` — das Item in der Hand), Zeile 4 — Preis (`100`, `100 rubies`, für `[Trade]` `B 100 : S 60`).

Dateien: `shops/signs.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `signs.enabled` | `true` | An/aus. |
| `signs.currency` | `""` | Standardwährung. |
| `signs.tags.buy / sell / trade / sellall` | `[Buy] / [Sell] / [Trade] / [SellAll]` | Tags in Zeile 1. |
| `signs.colors.*` | `&1` | Farbe des Tags. |

**Hologramme** — eingebaut (TextDisplay, 1.19.4+). `/ibholo create [Name] <Vorlage> [Argument]`, `templates`, `set`, `text`, `move`, `delete`, `list`, `refresh`. Vorlagen, Texte, Farben und Animationen stehen in `holograms/holograms-templates.yml` (die Datei erklärt jede Option); gesetzte Hologramme in `holograms/holograms.yml`.

Dateien: `holograms/holograms-settings.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `holograms.enabled` | `true` | An/aus. |
| `holograms.command` / `aliases` | `ibholo` / `[ibhologram]` | Befehl. |
| `holograms.size` | `10` | Plätze in einem neuen Top (`/ibholo set <Name> size` ändert eins). |
| `holograms.animations` | `true` | Animationen aller Hologramme (eines: `/ibholo set <Name> animation on/off`). |
| `holograms.animation-ticks` | `2` | Bildrate: `2` — 10 Bilder pro Sekunde, mehr — langsamer. |
| `holograms.clicks` | `true` | Klicks auf Hologramme und Knöpfe. |
| `holograms.click-cooldown-ms` | `600` | Pause zwischen Klicks eines Spielers. |
| `holograms.view-distance` | `48` | Ab welcher Entfernung ein Hologramm aktualisiert und ein persönliches gezeigt wird. |
| `holograms.height` | `1.2` | Wie viele Blöcke über deinen Füßen ein neues Hologramm entsteht. |
| `holograms.separator` | `"&8&m       …"` | Die Trennlinie `{line}` in Vorlagen. |
| `holograms.earn-types` | `[DEPOSIT, REWARD, SELL, ...]` | Welche Vorgänge für `week` und `day` als Verdienst zählen. `PAY_IN` hinzufügen, um auch Überweisungen zu zählen. |
| `holograms/holograms-templates.yml`: `background-mode` · `line-spacing` | `block` · `0.1` | 1.4.1: `block` — ein Hintergrund unter dem Text, `lines` — ein Streifen pro Zeile, `none` — keiner; der Streifenabstand in Teilen einer Zeile. `padding-top`/`padding-bottom` mit Bruchteilen (0.5). Pro Hologramm: `/ibholo set <Name> background-mode|line-spacing|padding-top <Wert>`. [Eigene Hologramme](GUIDE.de.md#holograms). |

**Öffentliches Top** — eine Webseite für Spieler: Top aller Zeiten, der Woche und des Tages. Kein Login.

Dateien: `holograms/public-top.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `public-top.enabled` | `true` | An/aus. |
| `public-top.bind` / `port` | `0.0.0.0` / `8156` | Adresse und Port. |
| `public-top.title` | `""` | Seitentitel (leer — der Standardtitel aus `lang/`). |
| `public-top.language` | `""` | Sprache der Seite (leer — `language`). |
| `public-top.size` | `25` | Gezeigte Plätze. |
| `public-top.currencies` / `maps` | `[]` | Welche (leer — alle). |
| `public-top.head-url` | `https://mc-heads.net/avatar/{name}/32` | Kopfbilder (leer — keine). |
| `public-top.head-source` | `skin` | `skin` — Köpfe nach dem Skin des Spielers auf dem Server (CMI, SkinsRestorer, auch offline; die Seite liefert `/head/<uuid>.png` selbst); `url` — nur `head-url`, wie bisher. 1.4.5. |
| `public-top.accent-color` | `#f2c14e` | Hauptfarbe der Seite. |
| `public-top.refresh-seconds` / `cache-seconds` | `60` / `60` | Wie oft die Daten aktualisiert werden. |

**Begrüßung beim Beitritt** — ein aus Blöcken gezeichneter Kopf und Geld auf jeder Karte, Bank, Top-Platz, Kredit, Tagesbelohnung und Buttons. Testen: `/ibe welcome [Spieler]`.

Dateien: `admin/join-message.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `join-message.enabled` | `true` | An/aus. |
| `join-message.delay-ticks` | `20` | Verzögerung nach dem Beitritt (20 Ticks = 1 s). |
| `join-message.wait-for-login` | `true` | Mit AuthMe — nach `/login` zeigen. |
| `join-message.cmi-hint` | `true` | Konsolenhinweis, wenn CMI ebenfalls begrüßt. |
| `join-message.head.enabled` / `url` | `true` / `mc-heads.net/avatar/{name}/8` | Der 8×8-Kopf. |
| `join-message.head.wait-seconds` | `5` | Wie viele Sekunden vor der Begrüßung auf den Skin gewartet wird (Skin-Plugins setzen ihn 1–3 s nach dem Betreten). 1.4.5. |
| `join-message.maps` | `[]` | Gezeigte Karten (leer — alle). |
| `join-message.hide-maps` | `[hub, lobby, spawn]` | Nie gezeigt. |
| `join-message.chat-width` | `320` | Chatbreite in Pixeln: eine längere Zeile der Begrüßung bricht um und bleibt neben dem Kopf. |
| `join-message.hide-empty-maps` | `false` | Karten ohne Guthaben überspringen. |
| `join-message.show.balances / bank / top / loan / daily / buttons` | `true` | Welche Zeilen gezeigt werden. |
| `join-message.buttons.bank / daily / history` | `/bank`, `/daily`, `/history` | Button-Befehle (leer — kein Button). |
| `join-message.extra-lines` | `[]` | Eigene Zeilen (Farben und Platzhalter funktionieren). |

**Update-Prüfung** — sucht eine neue Version und informiert Admins (`ibeconomy.update.notify`). Nichts wird automatisch installiert. `/ibe update` prüft sofort.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `update-check.enabled` | `true` | An/aus. |
| `update-check.notify-admins` | `true` | Admins beim Beitritt informieren. |
| `update-check.interval-seconds` | `3600` | Wie oft (mindestens 60). |
| `update-check.source` | `auto` | `auto` — Spigot, dann GitHub; `spigot`; `github`. |
| `update-check.github-fallback` | `true` | GitHub nutzen, wenn Spigot nicht antwortet. |
| `update-check.spigot-resource-id` | `141083` | Plugin-Seite auf Spigot. |
| `metrics` | `true` | Anonyme [bStats](https://bstats.org)-Statistik: Anzahl der Server, Spieler online, Versionen, Land. Seit 1.5.4 auch: in dieser Woche genutzte Funktionen, was aus- oder eingeschaltet ist, Sprache, Anzahl der Karten und Währungen, Speicherart, Nachbar-Plugins, Gesamtzahl der Spieler, Clans, Hologramme, Händler und Vorgänge. Nur Zahlen und Funktionsnamen: keine IPs, Spielernamen, Namen von Server, Karten oder Währungen, keine Geldbeträge. Aus: `false` hier oder `enabled: false` in `plugins/bStats/config.yml`. |

<a id="command-names"></a>
## Befehlsnamen

`commands` benennt die Hauptbefehle um. Jeder hat `enabled`, `name`, `aliases`; `enabled: false` — der Befehl wird nicht registriert. Braucht einen Neustart.

Dateien: `economy/bank.yml`

| Befehl | Standardname | Standard-Aliase |
|---|---|---|
| `balance` | `balance` | `bal, money` |
| `pay` | `pay` | — |
| `baltop` | `baltop` | `balancetop, moneytop` |
| `paytoggle` | `paytoggle` | `togglepay` |
| `eco` | `eco` | `economy` |
| `main` | `ibeconomy` | `ibe, ibeco` |
| `withdraw` | `withdraw` | `banknote` |
| `bank` | `bank` | — |
| `exchange` | `exchange` | `convert` |
| `payrequest` | `payrequest` | `requestmoney` |
| `history` | `history` | `transactions` |
| `account` | `account` | `sharedaccount` |

`commands.override-other-plugins: true` — diese Namen übernehmen, auch wenn CMI oder EssentialsX sie registriert haben. Andere Funktionen haben `command` und `aliases` in ihrem eigenen Abschnitt.

<a id="seasons-maps-realty"></a>
## Saisons, Geld zwischen Karten, Regionsshop

Dateien: `economy/map-transfer.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `seasons.enabled` | `true` | Vor einem Karten-Wipe (`/ibe reset`) wird das Top der Karte als Saison gespeichert; `/halloffame <Karte> [n]`. |
| `seasons.command` / `aliases` | `halloffame` / `[hof, seasons]` | Befehl. |
| `seasons.keep-top` | `10` | Gespeicherte Plätze. |
| `seasons.backup-before-wipe` | `true` | Ein volles Guthaben-Backup vor jedem Wipe. |
| `map-transfer.enabled` | `true` | `/mapmoney <nach> <Betrag>` — eigenes Geld gegen Gebühr auf eine andere Karte bringen. |
| `map-transfer.command` / `aliases` | `mapmoney` / `[movemoney]` | Befehl. |
| `map-transfer.currency` | `""` | Währung. |
| `map-transfer.no-return` | `true` | Nach Anarchie → Survival nie Survival → Anarchie (kein Ping-Pong). |
| `map-transfer.once` | `false` | Jede Route nur einmal. |
| `map-transfer.min` | `100` | Kleinster Betrag. |
| `map-transfer.daily-limit` | `0` | Pro Tag (`0` — kein Limit). |
| `map-transfer.routes` | `[]` | Erlaubte Routen: `- {from: anarchy, to: survival, fee-percent: 30}`; `*` — jede Karte. Keine Route — nicht erlaubt. |

**Regionsshop** (braucht WorldGuard 7). Region erstellen (`/rg define house1`), dann `/realty add house1 sale 50000` oder `rent 5000 7`.

Dateien: `land/realty.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `realty.enabled` | `true` | An/aus. |
| `realty.command` / `aliases` | `realty` / `[estate, houses]` | Befehl. |
| `realty.currency` | `""` | Standardwährung. |
| `realty.max-owned` | `3` | Regionen pro Spieler (`0` — kein Limit; `ibeconomy.realty.unlimited`). |
| `realty.sell-back-percent` | `50` | `/realty sell` erstattet diesen Prozentsatz. |
| `realty.warn-hours` | `24` | Erinnerung vor Mietende. |
| `realty.confirm-menu` | `true` | Käufe im Menü bestätigen. |
| `realty.label.enabled` | `true` | Schilder „Zu verkaufen“ an den Hausseiten. |
| `realty.label.new-houses` | `true` | Ob neue Häuser sie bekommen. |
| `realty.label.sides` | `[north, south, east, west]` | Auf welchen Seiten. |
| `realty.label.height` | `1.2` | Unterkante über dem Boden, in Blöcken. |
| `realty.label.template` | `house` | Vorlage aus `holograms-templates.yml`. |
| `realty.cleanup.command-days` | `180` | `/realty cleanup` ohne Tage. |
| `realty.cleanup.min-days` | `180` | Weniger wird abgelehnt (ein halbes Jahr). |
| `realty.cleanup.refund-percent` | `75` | 1.4.4: % des Preises, die der Besitzer zurückbekommt, wenn ein Haus wegen Inaktivität genommen wird (`0` — nichts). |
| `realty.cleanup.auto` | `false` | 1.4.4: einmal am Tag Häuser von Besitzern nehmen, die `auto-days` Tage weg sind. |
| `realty.cleanup.auto-days` | `365` | Frist der Automatik (ein Jahr). [So funktioniert es](GUIDE.de.md#realty-cleanup). |

<a id="earnings-and-mines"></a>
## Verdienst und Minen

**Verdienst** — Geld für Mobs und Erz, einmal pro Minute ausgezahlt.

Dateien: `economy/earnings.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `earnings.enabled` | `true` | An/aus. |
| `earnings.currency` | `""` | Währung. |
| `earnings.maps` / `disabled-maps` | `[]` / `[survival]` | Wo es zahlt / nie zahlt. |
| `earnings.ores-only-in-mines` | `false` | Erz zahlt nur in Minen. |
| `earnings.action-bar` | `true` | „+Betrag" anzeigen. |
| `earnings.vip-bonus-percent` | `0` | Extra für `ibeconomy.earn.vip`. |
| `earnings.chunk-kill-limit` | `30` | Zahlende Mobs pro Chunk und Fenster — Mobfarmen zahlen bald nicht mehr. `0` — kein Limit. |
| `earnings.chunk-window-minutes` | `10` | Das Fenster. |
| `earnings.anti-abuse.no-spawner-mobs` | `true` | Mobs aus Spawnern, Eiern, Zucht, Golems, geteilte Schleime zahlen nicht. |
| `earnings.anti-abuse.no-placed-blocks` | `true` | Von Spielern gesetzte Blöcke zahlen nicht. |
| `earnings.anti-abuse.no-silk-touch` | `true` | Behutsamkeit zahlt nicht. |
| `earnings.anti-abuse.hourly-cap` | `2000` | Höchstverdienst pro Stunde (`0` — keine Grenze). |
| `earnings.mobs.<MOB>` | `ZOMBIE: 2`, `ENDERMAN: 5`... | Geld pro Mob. |
| `earnings.ores.<BLOCK>` | `DIAMOND_ORE: 15`... | Geld pro Erz. |

**Minen** — Bereiche, die sich mit Erz auffüllen. Mit `/ibmine wand` auswählen (oder WorldEdit, oder `pos1`/`pos2`), dann `/ibmine create <Name> [Blöcke|copy]`.

Dateien: `game/mines-settings.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `mines.enabled` | `true` | An/aus. |
| `mines.command` / `aliases` | `ibmine` / `[mine]` | Befehl. |
| `mines.default-blocks` | `{STONE: 60, COAL_ORE: 20, IRON_ORE: 15, GOLD_ORE: 5, DIAMOND_ORE: 3}` | Mischung für `/ibmine create <Name>` (Block: Gewicht). |
| `mines.wand-item` | `GOLDEN_AXE` | Auswahl-Axt. |
| `mines.auto-pickup` | `true` | Drops gehen direkt ins Inventar des Abbauenden; was nicht passt, bleibt nur für ihn am Boden. |
| `mines.auto-pickup-exp` | `true` | Erzerfahrung geht auch direkt an ihn. |
| `mines.open-in-regions` | `true` | Eine neue Mine in einer fremden WorldGuard-Region (Hub, Spawn) lässt Spieler nur in der Mine selbst abbauen |

Jede Mine in `game/mines.yml`: `world`, `min`, `max`, `blocks`, `interval-minutes` (`0` — kein Timer), `reset-percent` (auffüllen, wenn so viel abgebaut ist).

<a id="more-features"></a>
## Einkommensteuer, Ziele, Empfehlungen, Versicherung, Spielerkredite, Zweitaccount-Schutz, Promo-Codes, Bedrock

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `income-tax.enabled` | `false` | Ein Prozentsatz des Einkommens geht in die Staatskasse. |
| `income-tax.currency` | `""` | Währung. |
| `income-tax.percent` | `5` | Prozent. |
| `income-tax.min-income` | `0` | Kleineres Einkommen wird nicht besteuert. |
| `income-tax.types` | `[EARN, SELL, SIGN_SELL]` | Besteuertes Einkommen: auch `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, CASINO_WIN, HOUSE_WIN, INTEREST`. |
| `income-tax.disabled-maps` | `[]` | Dort keine Steuer. |
| `server-goals.enabled` | `true` | Spieler legen zusammen: `/goal give <Ziel> <Betrag>`; am Ziel laufen deine Befehle. |
| `server-goals.command` / `aliases` | `goal` / `[goals, crowdfund]` | Befehl. |
| `server-goals.announce-from` | `1000` | Beiträge ab diesem Betrag ankündigen (`0` — nie). |
| `server-goals.goals.<id>` | `{}` | `name`, `currency`, `target`, `commands`. Oder im Spiel erstellen: `/goal create`. |
| `referrals.enabled` | `true` | Ein Neuling tippt `/referral <Einlader>`; beide bekommen nach etwas Spielzeit eine Belohnung. |
| `referrals.command` / `aliases` | `referral` / `[ref, invitedby]` | Befehl. |
| `referrals.currency` | `""` | Währung. |
| `referrals.claim-within-minutes` | `60` | Der Neuling muss den Einlader innerhalb dieser Spielzeit nennen. |
| `referrals.required-minutes` | `120` | Spielzeit, bevor Belohnungen kommen. |
| `referrals.reward-referrer` / `reward-invitee` | `500` / `250` | Belohnungen. |
| `referrals.max-per-player` | `20` | Zählende Einladungen pro Spieler. |
| `referrals.block-same-ip` | `true` | Den eigenen Zweitaccount kann man nicht einladen. |
| `referrals.commands` | `[]` | Befehle (`%player%` — Neuling, `%inviter%`). |
| `insurance.enabled` | `true` | `/insurance buy <Tage>` — versichert verliert man beim Tod kein Geld. |
| `insurance.command` / `aliases` | `insurance` / `[insure]` | Befehl. |
| `insurance.currency` | `""` | Währung. |
| `insurance.price-per-day` | `100` | Preis. |
| `insurance.max-days` | `30` | Längste Versicherung. |
| `insurance.cover-percent` | `100` | Wie viel des Verlusts gedeckt ist. |
| `player-loans.enabled` | `true` | `/lend <Spieler> <Betrag> <Prozent> <Tage>` — Kredite zwischen Spielern. |
| `player-loans.command` / `aliases` | `lend` / `[p2ploan]` | Befehl. |
| `player-loans.currency` | `""` | Währung. |
| `player-loans.max-active-per-borrower` | `3` | Gleichzeitige Kredite pro Kreditnehmer. |
| `player-loans.max-percent` / `max-days` | `30` / `14` | Grenzen eines Angebots. |
| `player-loans.min-amount` / `max-amount` | `10` / `0` | Betragsgrenzen (`0` — keine). |
| `player-loans.overdue-blocks-transfers` | `true` | Säumige Kreditnehmer können kein Geld senden, bis sie zahlen. |
| `alt-protection.enabled` | `true` | Prüft Überweisungen zwischen Spielern mit derselben IP. |
| `alt-protection.mode` | `notify` | `notify` — erlauben und Admins informieren; `block` — ablehnen. |
| `alt-protection.remember-ips` | `5` | Gemerkte letzte IPs pro Spieler. |
| `alt-protection.checks` | `[pay, trade, lend, referral]` | Was geprüft wird. Nicht geprüft: `ibeconomy.alts.bypass`. |
| `promo-codes.enabled` | `true` | `/promo <Code>`. |
| `promo-codes.command` / `aliases` | `promo` / `[promocode]` | Befehl. |
| `promo-codes.codes.<CODE>` | `{}` | `amount`, `currency`, `uses` (`0` — unbegrenzt), `per-player`, `expires` (`JJJJ-MM-TT`), `permission`, `commands`. |
| `bedrock-menus.enabled` | `true` | Bedrock-Spieler (Geyser + Floodgate) bekommen Formulare statt Kistenmenüs. |
| `bedrock-menus.max-buttons` | `54` | Buttons pro Formular. |

<a id="top-rewards"></a>
## Top-Belohnungen

Preise für die besten Spieler eines Zeitraums, auf jeder Karte getrennt.

Dateien: `holograms/top-rewards.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `top-rewards.enabled` | `true` | An/aus. |
| `top-rewards.command` / `aliases` | `toprewards` / `[topprizes]` | Befehl. |
| `top-rewards.currency` | `""` | Währung. |
| `top-rewards.by` | `earned` | `earned` — wer im Zeitraum am meisten verdient hat (Überweisungen zählen nicht); `balance` — wer am Ende am meisten hat. |
| `top-rewards.from-treasury` | `true` | Preise aus der Staatskasse; reicht sie nicht, schrumpft der Preis (`/treasury add`). `false` — neues Geld. |
| `top-rewards.maps` / `skip-maps` | `[]` / `[hub]` | Welche Karten (leer — alle) / welche überspringen. |
| `top-rewards.broadcast` / `discord` | `true` | Gewinner ankündigen. |
| `periods.<Name>.enabled` | `true` | Zeitraum an/aus (`week`, `month` oder eigener). |
| `periods.<Name>.days` | `7` / `30` | Länge. |
| `periods.<Name>.rewards` | `[5000, 3000, 1000]` / `[15000, 9000, 3000]` | Preis für Platz 1, 2, 3... |
| `periods.<Name>.commands` | `[]` | Befehle pro Platz: eine Liste pro Platz, `%player%`, `%place%`. |

<a id="block-privates"></a>
## Grundstücke per Block

Ein Spieler setzt einen Grundstücksblock und um ihn entsteht eine WorldGuard-Region (braucht WorldGuard 7). Jede Karte hat eigene Einstellungen in `maps`. Befehle: `/privat`, `/phome`.

Dateien: `land/private-blocks.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `private-blocks.enabled` | `true` | An/aus. |
| `private-blocks.command` / `aliases` | `privat` / `[privates]` | Befehl. |
| `private-blocks.home-command-enabled` | `true` | `/phome` an/aus. |
| `private-blocks.home-command` / `home-aliases` | `phome` / `[privathome]` | Teleport-Befehl. |
| `private-blocks.cleanup.command-days` | `180` | 1.4.4: `/privat cleanup` ohne Tage. |
| `private-blocks.cleanup.auto` | `false` | 1.4.4: einmal am Tag Grundstücke von Spielern entfernen, die `auto-days` Tage weg sind. |
| `private-blocks.cleanup.auto-days` | `365` | Frist der Automatik (ein Jahr). [So funktioniert es](GUIDE.de.md#privat-cleanup). |
| `maps.<Karte>` | `anarchy`, `survival` | Eine Grundstückskarte, beliebiger Name. Block kopieren, um eine weitere Karte hinzuzufügen. |

### Wie `size` und `height` funktionieren

Der Grundstücksblock ist die Mitte. Die Region reicht in jede Richtung gleich viele Blöcke von ihm weg:

- **Breite und Länge** — `size`. Der Block selbst plus `(size − 1) / 2` Blöcke zu jeder Seite: `size: 5` sind 2 + 1 + 2 = 5 Blöcke. Ungerade Größen (5, 7, 11...) nehmen, damit der Block genau in der Mitte steht.
- **Höhe** — `height` Blöcke **nach unten** vom Block, die Schicht des Blocks selbst und `height` Blöcke **nach oben**. Gesamthöhe = `height` + 1 + `height`.
- **Ein Würfel** (Anarchie) braucht `height = (size − 1) / 2`:

| Art | `size` | `height` | Unten + Block + oben | Region |
|---|---|---|---|---|
| Eisen | 5 | 2 | 2 + 1 + 2 = 5 | 5×5×5 |
| Gold | 7 | 3 | 3 + 1 + 3 = 7 | 7×7×7 |
| Diamant | 11 | 5 | 5 + 1 + 5 = 11 | 11×11×11 |
| Smaragd | 15 | 7 | 7 + 1 + 7 = 15 | 15×15×15 |
| Netherit | 71 | 35 | 35 + 1 + 35 = 71 | 71×71×71 |

- **`height: 0`** — die ganze Welthöhe, vom Grundgestein bis zum Himmel (Standard im Survival). Ein Grundstück ist nie höher als die Welt.
- Jede Form geht: `size: 11, height: 10` ist 11×11 und 21 Blöcke hoch.
- Neue `height` oder `size` gelten nur für Grundstücke, die danach gesetzt werden; gesetzte behalten ihre Größe.
- 1.2.2 hat die Anarchie-Arten mit `height: 0` einmalig zu Würfeln gemacht. Danach gehören die Werte dir.

Einstellungen in jeder Karte (Anarchie-Wert / Survival-Wert):

Dateien: `land/private-blocks.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `enabled` | `true` / `true` | Karte an/aus. |
| `worlds` | `[anarchy]` / `[survival]` | Welten der Karte, Namen wie im Serverordner (Nether und End sind eigene Welten). Anderswo ist der Block ein normaler Block. |
| `source` | `any` | `any` — jeder solche Block wird ein Grundstück (gecraftet, abgebaut); `item` — nur Blöcke aus `/privat give` oder `/privat shop`. |
| `sneak-places-normal-block` | `true` | Schleichen setzt einen normalen Block. |
| `limit` | `3` | Grundstücke pro Spieler auf der Karte. Mehr: `ibeconomy.privat.limit.<n>` oder `ibeconomy.privat.unlimited`. |
| `max-members` | `10` | Spieler pro Grundstück (`/privat add`). |
| `priority` | `10` | Regionspriorität. Gib Spawn und Hub 10+, dann überschneiden sich Grundstücke nie damit. |
| `allow-inside-lower-priority` | `true` | Ein Grundstück darf in größeren Zonen mit niedrigerer Priorität stehen; dort gelten seine Regeln. |
| `currency` | `""` | Währung für Shop, Reparatur und Schild. |
| `flags` | `pvp: allow` / `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` | WorldGuard-Flags jedes neuen Grundstücks. Jedes Flag geht (`use: deny`, `greeting: "Text"`). |
| `types.<Art>.block` | `IRON_BLOCK`... | Block, der ein Grundstück wird. Eigene Arten hinzufügen. |
| `types.<Art>.name` | `""` | Name für Spieler (leer — `privat-type-<Art>` aus `lang/`). |
| `types.<Art>.size` | `5 / 7 / 11 / 15 / 71` | Breite und Länge. |
| `types.<Art>.height` | Anarchie `2 / 3 / 5 / 7 / 35`, Survival `0` | `0` — ganze Welthöhe. `N` — N Blöcke nach oben und N nach unten, siehe oben. Neue Höhe — nur für neue Grundstücke. |
| `types.<Art>.durability` / `max-durability` | `1 / 3` ... `5 / 8` | Leben am Anfang / nach Upgrades. |
| `types.<Art>.price` | `500 / 1500 / 5000 / 15000`, netherite `20` | Preis in `/privat shop`. `0` — wird nicht verkauft. Neuer Server: Eisen, Gold, Diamant, Smaragd. Nach einem Update: `0`. |
| `shop.title / rows / frame / fill` | `"" / 3 / GRAY_STAINED_GLASS_PANE / ""` | Aussehen des Shopfensters: Titel, Reihen (`0` — so viele wie nötig), Glas für Rahmen und Füllung. Platz eines Blocks — `types.<Art>.slot`. |
| `private-blocks.choose.title / frame / fill` | `"" / GRAY_STAINED_GLASS_PANE / ""` | Fenster der Kartenauswahl im Hub: Titel (leer — der übliche), Glas für Rahmen und Füllung. `shop.frame` der Karten ändert es nicht. |
| `shop.group` | `""` | Karten mit demselben Wort stehen bei der Kartenwahl unter einem Knopf. Leer — von selbst: `anarchy1`, `anarchy2` → anarchy. |
| `types.<Art>.repair-price` / `upgrade-price` | `500 / 5000` ... | Reparatur pro Punkt / Upgrade pro Stufe. |
| `types.<Art>.hidden` | — | `true` — die Art ist von Anfang an versteckt. |
| `types.<Art>.source` | `""`, netherite `item` | Woher der Block kommt: `any` — auch hergestellt, `item` — nur gekauft oder gegeben; leer — wie `source` der Karte. |
| `types.<Art>.currency` | `""`, netherite `rubies` | Währung des Preises in `/privat shop` (`rubies` — Rubine); leer — wie `currency` der Karte. |
| `damaged-by` | Anarchie `[TNT, CREEPER, END_CRYSTAL, WITHER, ...]`, Survival `[]` | Was Haltbarkeit kostet. `[]` — Grundstücke sind dauerhaft: keine Herzen, keine Reparatur und kein Upgrade im Menü. |
| `damage-radius` | `4.0` | Explosionen näher als das kosten 1. Bei 0 verschwindet der Block und das Grundstück wird entfernt. |
| `damage-when-cancelled` | `true` | Haltbarkeit abziehen, auch wenn ein WorldGuard-Flag die Explosion abgebrochen hat. |
| `explosions-break-blocks` | `true` / `false` | TNT zerstört Blöcke in fremden Grundstücken (Raids). |
| `raid.seconds` | `120` | Raid-Modus nach einem Treffer: kein Entfernen, Reparieren oder Schild. |
| `raid.notify` | `true` / `false` | Titel, Ton und Nachricht an Besitzer und Mitglieder. |
| `repair-delay-minutes` | `10` | Reparatur erst so lange nach der letzten Explosion. |
| `shield.enabled` | `true` / `false` | Bezahlter Anti-Raid-Schild: Explosionen bewirken nichts. |
| `shield.currency / price-per-hour / max-hours / cooldown-hours / options` | `"" / 2000 / 12 / 24 / [1, 3, 6, 12]` | Währung, Preis, längster Schild, Pause zwischen Schilden, Menüoptionen. |
| `hide.enabled` | `true` / `false` | Verstecktes Grundstück: nur Mitglieder sehen das Hologramm. |
| `hide.currency` / `price` | `rubies` / `100` | Sein Preis. |
| `effects.enabled` | `true` | Effekte für Mitglieder in ihrem Grundstück. |
| `effects.minutes` | `60` | Wie lange ein gekaufter Effekt hält. |
| `effects.list.<Effekt>` | `invisibility, resistance, haste, speed, regeneration, night_vision` | `price`, `currency` (`""` — Geld, `rubies`), `level`, `types` (leer — alle Arten), `icon`. |
| `enter-leave-message` | `chat` | Nachricht beim Betreten oder Verlassen des eigenen Grundstücks: `chat`, `actionbar`, `off`. |
| `hologram.enabled` | `true` | Hologramm über dem Block. |
| `hologram.lines` | `[type, owner, size, durability, shield, id]` / `[type, owner, size, id]` | Zeilen: `type, owner, size, durability` (Herzen), `shield`, `id`. Haltbarkeit und Schild erscheinen nur, wo die Karte sie hat. Ohne `lines` — automatisch. |
| `hologram.height` | `1.3` | Höhe über dem Block. |
| `hologram.view-range` | `0.5` | Sichtweite (`1.0` ≈ 64 Blöcke). |
| `hologram.owner-toggle` | `true` | `/privat holo off` — Text über deinem Block aus- oder einblenden. |
| `border-seconds` | `5` | Partikelrand nach dem Setzen. |
| `lightning-on-place` | `false` | Harmloser Blitz beim Setzen. |
| `sounds.create` / `raid` | `block.beacon.activate` / `entity.wither.spawn` | Töne. |
| `home.enabled` | `true` | `/phome [n]`. |
| `home.members` | `true` | Mitglieder dürfen auch teleportieren. |
| `home.from-worlds` | `[]` | Von wo (leer — überall). |
| `home.warmup-seconds` | `5` | Vor dem Teleport stillstehen (Admins — sofort). |
| `home.cooldown-seconds` | `60` | Pause zwischen Teleports. |
| `shop.enabled` | `true` | `/privat shop` — Grundstücksblöcke kaufen. |
| `shop.worlds` | `[]` | Wo er noch öffnet (z. B. der Hub). |
| `shop.pay-map` | `""` | Geld welcher Karte (leer — die Karte, auf der der Spieler steht). |

<a id="traders"></a>
## Händler (NPC)

Eigene Händler ohne andere Plugins: `/ibtrader create <id> [Vorlage|Mob]`. Händler und Waren werden in `shops/traders.yml` gespeichert — dort ist jede Angebotseinstellung erklärt (`buy`, `sell`, `amount`, `stock`, `restock-minutes`, `daily-limit`, `permission`, `commands`, `price-drop-percent`...). Die Vorlagen liegen in `shops/traders-templates.yml`: Namen und Untertitel sind dort Schlüssel wie `{t:trader-preset-farmer}` und erscheinen in der Serversprache (`language`) — nach einem Sprachwechsel sind die Händler übersetzt. Ab 1.3.1 wird eine alte `shops/traders.yml` beim Start von selbst geteilt: aufgestellte Händler bleiben, eigene und geänderte Vorlagen ziehen nach `shops/traders-templates.yml`, eine Kopie bleibt als `shops/traders.yml.1.3.0.bak`.

Dateien: `shops/traders-settings.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `traders.enabled` | `true` | An/aus. |
| `traders.command` / `aliases` | `ibtrader` / `[ibnpc, traders]` | Admin-Befehl. |
| `traders.look-at-players` | `true` | Neue Händler drehen sich zum nächsten Spieler. |
| `traders.remote-permission` | `""` | **Aus dem Menü — für alle (1.5.4).** Jeder öffnet einen Händler per Menü-Button (`trader:ore-buyer`), ohne zum NPC zu gehen. Nur für Ränge? Trage in `shops/traders-settings.yml` ein: `traders.remote-permission: "ibeconomy.trader.remote"` (ein Laden: `ibeconomy.trader.remote.ore-buyer`) und gib es der Gruppe. Linksklick kauft, Rechtsklick verkauft. |
| `traders.animations` | `true` | Animierter Name über dem Kopf. |
| `traders.name-animation` | `"shimmer,#FFD36E,#FFFFFF,bold"` | Animation des Namens (`none` — unbewegt). |
| `traders.label-background` | `"#90101018"` | Hintergrund des Namens (`#AARRGGBB`, `none`). |
| `traders.label-template` | `trader` | 1.4.1: die Hologramm-Vorlage für die Beschriftung über Händlern (`holograms/holograms-templates.yml`): Zeilen, Breite, Hintergrund, Größe, Rahmen, persönliche Zeilen. Eigene pro Händler: `/ibtrader set <id> label <Vorlage>`. `""` — die einfache Beschriftung (die zwei Einstellungen oben). |
| `traders.buy-to-treasury` | `true` | Geld aus Käufen geht in die Staatskasse. |
| `traders.sell-from-treasury` | `false` | `true` — die Staatskasse zahlt Ankäufe (kein Geld — kein Handel); `false` — neues Geld, wie `/sell`. |

Berechtigungen: `ibeconomy.trader.admin` (OP) — `/ibtrader`; `ibeconomy.trader.use` (alle) — handeln. In Verlauf und Statistik heißen die Vorgänge `TRADER_BUY` / `TRADER_SELL`.

<a id="cases"></a>
## Kisten

Eigene Kisten ohne andere Plugins: `/ibcase create <id> <Vorlage>` macht den Block, auf den du schaust, zur Kiste. Aufgestellte Kisten werden in `cases/cases.yml` gespeichert; Vorlagen in `cases/cases-templates.yml`: der Inhalt (`rewards` mit `weight`, `rarity`, `item`, `money`, `rank` + `time`, `key`, `totem`, `xp`, `commands`), der Preis (`price`, `currency`), `key`, `free-every-hours`, `daily-limit`, `pity` sowie die Abschnitte `rarities`, `ranks` (LuckPerms-Gruppen mit `weight`) und magische `totems`. Namen `{t:key}` erscheinen in der Serversprache (`language`). Schlüssel: `/ibcase givekey <Spieler> <Vorlage> [Anzahl] [virtual|item]`.

Dateien: `cases/cases-settings.yml`

| Einstellung | Standard | Wirkung |
|---|---|---|
| `cases.enabled` | `true` | An/aus. |
| `cases.disabled-maps` | `[hub]` | Karten, für die Cases nicht funktionieren. Ein Case mit Karte (`/ibcase create <id> <Vorlage> <Karte>`) zahlt auch im Hub auf diese Karte. |
| `cases.command` / `aliases` | `ibcase` / `[cases, crates]` | Befehl. |
| `cases.animation` | `circle` | Auf einem Block: `circle` (Standard) · `spin` · `beam` · `quad` · `roulette` · `wheel` · `blind` — siehe [Anleitung](GUIDE.de.md#case-animations). |
| `cases.menu-animation` | `roulette` | Ohne Block (Hologramm, NPC, `/ibe open`): `roulette` (Standard) · `wheel` · `blind` · `quad`. |
| `cases.lower-rank` | `reroll` | Ein Rang, den der Spieler schon hat, oder ein niedrigerer fiel: `reroll` — ein anderer Preis; `compensate` — Schlüssel oder Geld zurück. |
| `cases.show-chances` | `true` | Prozente im Menü. |
| `cases.broadcast` / `discord` | `true` / `true` | Preise von Seltenheiten mit `broadcast: true` im Chat / in Discord ansagen. |
| `cases.command-open` | `false` | Spieler dürfen jedes Kistenmenü mit `/ibcase open <Vorlage>` öffnen. |
| `cases.hologram` / `animations` | `true` / `true` | Der Text über dem Block / seine Animation. |
| `cases.fireworks` | `true` | Feuerwerk bei epischen und legendären Preisen. |
| `cases.name-animation` | `"gradient,#FFB347,#FF5E62,bold"` | Animation des Namens (`none` — ruhig). |
| `cases.label-background` | `"#90101018"` | Hologramm-Hintergrund (`#AARRGGBB`). |
| `cases.hologram-height` / `icon-height` / `view-distance` | `1.15` / `0.45` / `48` | Höhen über dem Block und Sichtweite des Hologramms. |
| `cases.key-item` | `TRIPWIRE_HOOK` | Wie ein Schlüssel-Gegenstand aussieht. |
| `cases.history-size` | `20` | Wie viele letzte Preise `/ibcase history` behält. |
| `cases.above` | `none` | Über der Kiste: `none` (nur Text) · `key` · `preview` (Preise der Reihe nach). |
| `cases.effect` / `effect-color` | `ring` / `""` | Partikel um eine Kiste: `helix` · `ring` · `vortex` · `beacon` · `sparkle` · `flame` · `none`; Farbe `#RRGGBB`. |

`animation`, `menu-animation` sind Standardwerte; `animation`, `effect`, `effect-color`, `above` und `hologram` lassen sich für jede Kiste in `cases/cases-templates.yml` setzen — eine Zeile in der Kiste gewinnt.

**Eigene Preise einer Karte (1.5.0):** `maps` in einer Kiste in `cases/cases-templates.yml`. `maps: {}` — überall gemeinsame Preise. Der Kartenname ist eine Gruppe aus `world-groups`, ihr Kurzname oder ein Weltname; bei unbekanntem Namen warnt die Konsole. Per Befehl: `/ibcase template map donate here copy|empty|reset` und `/ibcase addprize`. → [Eine Kiste, eigene Preise auf jeder Karte (1.5.0)](GUIDE.de.md#case-maps)

Rechte: `ibeconomy.case.admin` (OP) — Kisten erstellen, Schlüssel und Totems; `ibeconomy.case.use` (alle) — Öffnen. Geldvorgänge im Verlauf: `CASE_OPEN` / `CASE_WIN` / `CASE_REFUND`. Platzhalter: `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` (+ `_<Vorlage>`), `%ibeco_cases_opened%`.

<a id="currency-files"></a>
## Währungsdateien

Jede Datei in `currencies/` ist eine Währung; der Dateiname ist ihre ID (`dollars`, `rubies`). Datei kopieren, um eine Währung hinzuzufügen.

| Einstellung | Standard (dollars / rubies) | Was sie tut |
|---|---|---|
| `primary` | `true` / `false` | Die Hauptwährung (Vault, Shops, Jobs). Genau eine. |
| `enabled` | `true` | An/aus. |
| `name` / `name-plural` | `Dollar / Dollars`, `Ruby / Rubies` | Namen. |
| `symbol` | `$` / `♦` | Symbol. |
| `format` | `{amount}{symbol}` / `{amount} {symbol}` | Wie Beträge aussehen. |
| `decimals` | `2` / `0` | Nachkommastellen. |
| `icon` | `GOLD_INGOT` / `EMERALD` | Item in Menüs. |
| `per-world-group` | `true` / `false` | `true` — eigenes Guthaben auf jeder Karte; `false` — eines für den Server. |
| `starting-balance` | `500` / `0` | Geld eines neuen Spielers. |
| `starting-balance-per-group` | `{}` | Pro Karte: `hub_group: 0` (oder `/ibe startbalance`). |
| `max-balance` | `-1` | Maximum (`-1` — keins). |
| `allow-negative` / `min-balance` | `false` / `0` | Schulden erlaubt und wie tief. |
| `pay.enabled` | `true` | Mit `/pay` sendbar. |
| `pay.tax-percent` | `0` | Überweisungssteuer. |
| `pay.minimum` | `1` | Kleinste Überweisung. |
| `pay.cooldown-seconds` | `0` / `5` | Pause zwischen Überweisungen. |
| `protected-from-wipes` | `false` / `true` | Ein Wipe braucht `--force`. |
| `permission` | `""` | Wer sie sehen und nutzen darf (leer — alle). |
| `command.name` / `aliases` | `""` / `rubies [ruby]` | Eigener Befehl: `/rubies give|take|set`. |
| `show-in-top` | `true` | In `/baltop` aufgeführt. |

<a id="casino"></a>
## Casino

Neun Spiele und das Menü `/casino` — [so funktionieren sie](GUIDE.de.md#casino). Standardmäßig aus. `<Spiel>` — `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`.

Dateien: `game/casino.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `casino.enabled` | `true` | An/aus für das ganze Casino (Glücksspiel). |
| `casino.command` / `aliases` | `casino` / `[]` | Der Menübefehl. |
| `casino.allow-extra-currencies` | `false` | Rubine und andere Zusatzwährungen dürfen gesetzt werden (`false` — nur die Hauptwährung, egal was in `currency` steht). |
| `casino.daily-loss-limit` | `0` | Wie viel ein Spieler am Tag in allen Spielen zusammen verlieren darf; `0` — kein Limit. |
| `casino.broadcast-win` | `10000` | Gewinne über diesem Betrag im Chat ankündigen; `0` — nie. |
| `casino.block-alts` | `true` | Keine Spiele gegen das eigene Zweitkonto (gleiche IP). |
| `casino.disabled-maps` | `[hub]` | Karten, für die niemand spielen darf, z. B. `[hub]`. Ein Hologramm, Knopf, NPC oder Automat mit Karte spielt auch im Hub für seine Karte. |
| `casino.<Spiel>.enabled` | `true` | An/aus für ein Spiel. |
| `casino.<Spiel>.command` / `aliases` | — | Der Befehl des Spiels (`/coinflip` `[cf]`, `/jackpot` `[jp]`, `/rps`, `/crash`, `/roulette`, `/mines`, `/tower`, `/slots`, `/blackjack` `[bj]`). |
| `casino.<Spiel>.currency` | `""` | Währung; `""` — die Hauptwährung. |
| `casino.<Spiel>.min` / `max` | `10` / `100000` · `50000` · `10000` | Einsatzgrenzen (Spielerspiele 100000, Serverspiele 50000, Slots 10000). |
| `casino.<Spiel>.daily-plays` | `10` · `0` | Spiele pro Tag und Spieler: Serverspiele `10`, Spielerspiele `0`; `0` — kein Limit. `ibeconomy.casino.unlimited` ignoriert es. |
| `casino.<Spiel>.quick-bets` | `[100, 1000, 5000, 10000]` | Einsatz-Knöpfe in den Menüs des Spiels. |
| `casino.coinflip\|jackpot\|rps.fee-percent` | `5` | Gebühr vom Spielertopf an die Staatskasse, %. |
| `casino.coinflip.max-open` / `expire-minutes` | `3` / `10` | Offene Wetten pro Spieler auf der Tafel · wie lange sie warten. |
| `casino.coinflip.expire-seconds` | `60` | Wie lange eine direkte Herausforderung wartet. |
| `casino.coinflip.broadcast-bet` | `10000` | Wetten über diesem Betrag im Chat ankündigen; `0` — nie. |
| `casino.jackpot.duration-seconds` / `wait-minutes` / `max-players` | `60` / `5` / `20` | Rundenlänge nach dem zweiten Spieler · Erstattung, wenn niemand kommt · Spieler pro Runde. |
| `casino.rps.expire-seconds` / `pick-seconds` | `60` / `20` | Wie lange eine Herausforderung wartet · Zeit zum Wählen. |
| `casino.crash\|mines\|tower.house-edge` | `10` | Vorteil des Servers, %. |
| `casino.crash.betting-seconds` / `speed` / `max-multiplier` | `10` / `0.08` / `50` | Wettzeit · wie schnell der Multiplikator steigt · höchster Punkt. |
| `casino.roulette.round-seconds` | `30` | Zeit zwischen den Drehungen. |
| `casino.roulette.payout-red` / `payout-black` / `payout-green` | `2` / `2` / `14` | Auszahlungen (× Einsatz) für Rot, Schwarz, Grün. |
| `casino.mines.default-mines` | `3` | Minen, wenn nur der Betrag angegeben ist. |
| `casino.tower.default-mode` | `medium` | `easy` (4 Felder) · `medium` (3) · `hard` (2). |
| `casino.slots.play-by-command` | `false` | `/slots` öffnet Slots überall (ohne Automat). |
| `casino.slots.symbols` | 6 Symbole | Symbole: `item`, `weight` (wie oft), `pay3` (drei gleiche, × Einsatz), `pay2` (ein Paar). Das Slot-Menü zeigt die Rückzahlung in %. |

Außerdem: `treasury.collect.casino` (`true`) — die Gebühr von Jackpot und SSP geht in die Staatskasse (für den Münzwurf `treasury.collect.coinflip`). Typen im Verlauf: `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND`, `HOUSE_BET`, `HOUSE_WIN`. Spielautomaten stehen in `casino-slots.yml`. Rechte: `ibeconomy.casino`, `ibeconomy.casino.<Spiel>`, `ibeconomy.casino.admin`, `ibeconomy.casino.unlimited`.

<a id="auction"></a>
## Auktion und Post

`/ah` und `/ibmail` — [so funktioniert es](GUIDE.de.md#auction). Jede Karte hat ihre eigene Auktion.

Dateien: `shops/auction.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `auction.enabled` | `true` | An/aus. |
| `auction.command` / `aliases` | `ah` / `[auction]` | Der Auktionsbefehl. |
| `auction.mail-command` / `mail-aliases` | `mail` / `[parcels]` | Der Postbefehl. |
| `auction.disabled-maps` | `[hub]` | Hier öffnet sich die Auktion nicht; der Spieler sieht, wo sie läuft. Die Post geht überall. |
| `auction.currencies` | `[dollars]` | Währungen zum Verkaufen; die erste, wenn keine angegeben ist. |
| `auction.duration-hours` / `bid-duration-hours` | `48` / `24` | Laufzeit eines Festpreis-Angebots · einer Auktion mit Geboten. |
| `auction.bid-step-percent` | `5` | Das nächste Gebot ist mindestens so viel % höher. |
| `auction.anti-snipe-seconds` | `60` | Ein Gebot in den letzten Sekunden verlängert um diese Zeit. |
| `auction.listing-fee-percent` | `0` | Gebühr fürs Einstellen und Ändern des Preises, % vom Preis, in die Staatskasse. |
| `auction.tax` | `default: 5`, VIP 4 … Ultra 1 | Verkaufssteuer % nach Recht; die kleinste zählt. Jedes Recht und jede Gruppe. |
| `auction.limits` | `default: 5`, VIP 7 … Ultra 20 | Angebote gleichzeitig nach Recht; das größte zählt. |
| `auction.price-limits.<Währung>.min` / `max` | `1` / `0` | Preisgrenzen; `0` — keine Grenze. |
| `auction.blacklist` | Grundgestein, Barriere, Befehlsblöcke, Spawner… | Was nicht verkauft oder verschickt werden kann. |
| `auction.parcels` | `true` | `/ibmail send`. |
| `auction.mail-own-command` | `ibmail` | unsere Post unter eigenem Namen: `/mail` belegen oft CMI und EssentialsX, `/ibmail` gehört immer uns; die Meldungen des Plugins nutzen es. `""` — nicht nötig (1.5.8) |
| `auction.announce` / `announce-from` | `false` / `1000` | Neue Angebote ab diesem Preis auf ihrer Karte ankündigen. |

Außerdem: `treasury.collect.auction` (`true`) — Steuer und Gebühren gehen in die Staatskasse der Karte. Angebote und Post liegen in `auction-data.yml`. Verlauf: `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`. Rechte: `ibeconomy.auction`, `ibeconomy.auction.admin`.

<a id="quests"></a>
## Aufgaben

`/quests` — [so funktioniert es](GUIDE.de.md#quests).

Dateien: `game/quests.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `quests.enabled` | `true` | An/aus. |
| `quests.command` / `aliases` | `quests` / `[tasks]` | Der Befehl. |
| `quests.disabled-maps` | `[hub]` | Hier zählen Aufgaben nicht. |
| `quests.maps` | `[]` | Karten mit eigenen Aufgaben und Fortschritt; leer — alle außer `disabled-maps`. |
| `quests.currency` | `""` | Währung der Geldbelohnungen; `""` — die Hauptwährung. |
| `quests.daily-count` / `weekly-count` | `3` / `2` | Aufgaben pro Tag · pro Woche. |
| `quests.pool.<id>.period` | `daily` | `daily` oder `weekly`. |
| `quests.pool.<id>.type` | — | `sell-money`, `sell-items`, `mine`, `kill`, `case-open`, `auction-sell`, `auction-buy`, `casino-play`, `casino-win`, `daily`; 1.5.7: `chop`, `auction-lot`, `helper`, `job-join`, `clan-join`, `privat-place`, `shop-buy`, `kit`, `menu`, `bank`, `pay`, `order`, `realty`, `map-visit`. |
| `quests.pool.<id>.filter` | `""` | Material, Mob, Kiste oder Spiel (ein Teil des Namens reicht: `DIAMOND`). |
| `quests.pool.<id>.target` | — | Wie viel nötig ist. |
| `quests.pool.<id>.name` / `icon` | — | Name (`{t:Schlüssel}` geht) · Symbol. |
| `quests.pool.<id>.maps` | `[]` | Nur diese Karten; leer — jede. |
| `quests.pool.<id>.reward` | — | `money`, `currency`, `xp` (Saisonpass), `commands`. |

<a id="season-pass"></a>
## Saisonpass

`/pass` — [so funktioniert es](GUIDE.de.md#season-pass).

Dateien: `game/pass.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `pass.enabled` | `true` | An/aus. |
| `pass.command` / `aliases` | `pass` / `[battlepass]` | Der Befehl. |
| `pass.reset` | `monthly` | Neue Saison: `monthly`, `weekly`, `never`. |
| `pass.mode` | `per-map` | `per-map` — eigener Pass pro Karte; `server` — einer für den Server, Geld auf die gewählte Karte. |
| `pass.maps` / `disabled-maps` | `[]` / `[hub]` | Karten mit Pass (per-map); leer — alle außer `disabled-maps`. |
| `pass.map-levels.<Karte>` | `{}` | Eigene Stufen und Belohnungen für eine Karte (sonst `levels`). |
| `pass.xp-per-level` | `100` | EP pro Stufe. |
| `pass.premium-permission` / `premium-name` | `group.vip` / `VIP` | Wer den Premium-Zweig bekommt · wie er im Menü heißt. |
| `pass.levels.<n>.free` / `premium` | 10 Stufen | Eine Belohnung: `money`, `currency`, `commands`, `text`, `icon`. |

<a id="economy-events"></a>
## Wirtschafts-Events

[So funktioniert es](GUIDE.de.md#economy-events).

Dateien: `economy/economy-events.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `economy-events.enabled` | `true` | An/aus für alle Events. |
| `economy-events.announce` | `true` | Start und Ende im Chat ankündigen. |
| `economy-events.click` | `chat` | `/events` und Hologramm-Klick: `chat` — Liste im Chat, `menu` — Menü. |
| `economy-events.command` / `aliases` | `events` / `[ecoevents]` | Der Befehl der Event-Liste. |
| `economy-events.list.<id>.enabled` | `false` (Beispiele) | An/aus für ein Event. |
| `economy-events.list.<id>.name` | — | Name (`{t:Schlüssel}` geht). |
| `economy-events.list.<id>.days` | `[]` | `MON`…`SUN`; leer — jeden Tag. |
| `economy-events.list.<id>.from` / `to` | `"00:00"` / `"23:59"` | Zeit (Server); kann über Mitternacht gehen. |
| `economy-events.list.<id>.earnings-multiplier` | `1` | Geld für Mobs und Erz ×N. |
| `economy-events.list.<id>.sell-multiplier` | `1` | `/sell`-Preise ×N. |
| `economy-events.list.<id>.quest-xp-multiplier` | `1` | Pass-EP aus Aufgaben ×N. |
| `economy-events.list.<id>.shop-discount` | `0` | Rabatt im Spendenshop, %. |
| `economy-events.list.<id>.casino-edge-minus` | `0` | Hausvorteil des Casinos um so viele % senken. |
| `economy-events.list.<id>.maps` | `[]` | Nur diese Karten; leer — alle. |

<a id="main-menu"></a>
## Hauptmenü

[So sieht es aus](GUIDE.de.md#main-menu).

Dateien: `interface/menu.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `menu.enabled` | `true` | An/aus. |
| `menu.command` / `aliases` | `ibmenu` / `[]` | Befehl. |
| `menu.style` | `chest` | `auto` — ein Minecraft-Dialogfenster auf Server und Client 1.21.6+, eine Truhe für alle anderen; `dialog` — immer das Fenster versuchen; `chest` — immer eine Truhe (Standard seit 1.5.5, normale Truhe für alle). |
| `menu.columns` | `2` | Tasten pro Reihe im Fenster (1-4). |
| `menu.button-width` | `150` | Tastenbreite im Fenster. |
| `menu.hide-unavailable` | `true` | Tasten ausgeschalteter Funktionen ausblenden. |
| `menu.home-button` | `true` | „Zurück“ unten im Fenster: ins vorige Fenster; `false` — kein Knopf |
| `menu.home-menu` | `hub` | Eigenes „Hauptmenü" aus `menus/` (Dateiname ohne `.yml`) für Karten ohne eigenes Menü (`hand-item: true`). `hub` — Hub-Menü (Standard), `""` — Wirtschaftsmenü |
| `menu.one-world-preview` | `true` | Neuer Server mit einer Welt, Karten nicht eingerichtet: Menüs, Shops, Kits, Lager und Schmied der Karten Anarchy und Survival öffnen sich zum Ansehen, der Chat sagt, was einzurichten ist. Geht von selbst aus, sobald deine Welt in `maps` eines Kartenmenüs steht. `false` — nie öffnen |
| `menu.hub-world` / `menu.hub-use-command` | `hub` / `true` | Welt für `[action] hub`, wenn es keinen `/hub`-Befehl gibt (Groß-/Kleinschreibung egal). `hub-use-command: false` — immer in diese Welt. 1.4.5. |
| `menu.windows` | `true` | 1.5.7: `/termdeposit`, `/exchange`, `/loan`, `/lottery` und andere öffnen ohne Zusätze ein [Fenster mit Knöpfen](GUIDE.de.md#windows). `false` – Antwort im Chat wie früher. Befehle mit Zusätzen gehen immer |
| `menu.dialog-screens` | `true` | Fenster auch für Funktionen (1.21.6+): Bank, Festgeld, Umtausch, Lotterie, Versicherung, Kopfgelder, Gemeinschaftskonten, Ziele, tägliche Belohnung, Top. `false` — alte Truhenmenüs und Chat. |
| `menu.clan-dialogs` | `true` | Clans: Beträge, Name, Tag und Beschreibung werden in einem Fenster eingegeben (1.21.6+). `false` — im Chat. Die Clan-Menüs selbst sind immer Truhen. |
| `menu.extra-lines` | `[]` | Eigene Zeilen unter dem Kontostand (`&`-Farben, PlaceholderAPI). |
| `menu.buttons.<id>.action` | die ID | Eine Klickaktion wie `click` bei Hologrammen: `bank`, `deposits`, `pay`, `history`, `shop`, `auction`, `quests`, `pass`, `casino:menu`, `top`, `daily`, `mail`, `realty`, `privat-shop`, `clan`, `exchange`, `bounty`, `lottery`, `trader:<id>`, `case:<Vorlage>`... |
| `menu.buttons.<id>.command` | — | Ein Spielerbefehl statt einer Aktion; `{player}`, `{amount}`, `{text}` kommen aus `inputs`. |
| `menu.buttons.<id>.inputs` | `[]` | Fensterfelder (`player`, `amount`, `text`). In der Truhe kommt der Befehl in die Chatzeile. |
| `menu.buttons.<id>.icon` / `color` / `title` / `symbol` / `permission` | — | Truhen-Item, Namensfarbe, eigener Name (leer — aus lang), Recht (ohne Recht — keine Taste). `symbol` — ein Zeichen vor dem Namen (`""` — keins). |
| `menu.admin.enabled` / `permission` | `true` / `ibeconomy.menu.admin` | Der Admin-Bereich (`/ibmenu admin`). |
| `menu.admin.buttons.<id>` | players, give, take, set, history, treasury, holograms, traders, backup, update, reload | Dieselben Felder wie bei Tasten; jede hat ihr eigenes Recht. |

<a id="custom-menus"></a>
## Eigene Menüs (1.4.5)

[So sieht es aus](GUIDE.de.md#custom-menus).

Dateien: `interface/custom-menus.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `custom-menus.enabled` | `true` | An/aus. |
| `custom-menus.command / aliases` | `ibmenus / [cmenu]` | Der Befehl: open, list, reload. |
| `custom-menus.folder` | `menus` | Ordner der Menüdateien in plugins/IBEconomy. |
| `custom-menus.buy-sound / sell-sound` | `ENTITY_EXPERIENCE_ORB_PICKUP` | Ton nach Kauf / Verkauf einer Ware. |
| `custom-menus.dynamic-prices.enabled` | `false` | Schwankende Preise der shop:-Waren. |
| `custom-menus.dynamic-prices.step / change-percent` | `64 / 5` | Alle step gekauften/verkauften Stück ändert sich der Preis um change-percent %. |
| `custom-menus.dynamic-prices.min-percent / max-percent` | `50 / 200` | Preisgrenzen in % des Grundpreises. |
| `custom-menus.dynamic-prices.recover-percent-per-hour` | `10` | Wie schnell der Preis zurückkehrt. |
| `custom-menus.dynamic-prices.per-map` | `true` | Jede Karte hat ihren eigenen Preis. |

<a id="jobs"></a>
## Berufe (1.4.5)

[So sieht es aus](GUIDE.de.md#jobs).

Dateien: `game/jobs.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `jobs.enabled / command / aliases` | `true / jobs / [job]` | An/aus und der Befehl. |
| `jobs.currency` | `""` | Lohnwährung (leer — Hauptwährung der Karte). |
| `jobs.max-jobs / max-jobs-permissions` | `1 / {ibeconomy.jobs.vip: 2}` | Berufe gleichzeitig; mehr per Recht. |
| `jobs.rejoin-cooldown-minutes / keep-level` | `30 / true` | Pause nach Kündigung; Stufe bleibt. |
| `jobs.max-level / level-bonus-percent` | `50 / 5` | Höchststufe; +% Lohn je Stufe. |
| `jobs.xp-base / xp-power / xp-per-money` | `100 / 1.5 / 1` | EP bis zur Stufe = xp-base × Stufe^xp-power; EP je 1 Lohn. |
| `jobs.action-bar / disabled-maps` | `true / [hub, lobby, spawn]` | Lohn über der Hotbar; Karten ohne Lohn. |
| `jobs.anti-abuse.no-placed-blocks / no-spawner-mobs` | `true / true` | Kein Lohn für gesetzte Blöcke und Spawner-Mobs. |
| `jobs.list.<job>` | `woodcutter, miner, farmer, hunter, fisher, builder, terraformer, weaponsmith, enchanter` | name, description, icon, permission, break / harvest / kill / fish / place: {KEY: Lohn}, level-commands: {N: [...]}. |

<a id="boosters"></a>
## Booster (1.4.5)

[So sieht es aus](GUIDE.de.md#boosters).

Dateien: `game/boosters.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `boosters.enabled / command / aliases` | `true / booster / [boosters, boost]` | An/aus und der Befehl. |
| `boosters.applies-to` | `[earnings, sell, jobs]` | Was Booster multiplizieren. |
| `boosters.stack` | `true` | Persönlich × global; false — der größere. |
| `boosters.to-treasury` | `true` | Geld für Booster in die Staatskasse. |
| `boosters.list.<id>` | `x1_5, x2, x2-rubies` | name, multiplier, minutes, price, currency (leer — Hauptwährung; rubies), global, icon, permission, enabled. |

<a id="top-statues"></a>
## Top-Statuen (1.4.5)

[So sieht es aus](GUIDE.de.md#top-statues).

Dateien: `holograms/top-statues.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `top-statues.enabled / command / aliases` | `true / ibstatue / [ibstatues, topstatue]` | An/aus und der Befehl. |
| `top-statues.style / armor / marker` | `stand / true / true` | stand oder head; Rüstung je Platz; ohne Hitbox. |
| `top-statues.check-seconds` | `5` | Wie oft Statuen geprüft werden. |
| `top-statues.label-height / head-scale / background-alpha` | `2.35 / 1.6 / 64` | Höhe der Beschriftung, Kopfgröße (head), Hintergrund. |
| `top-statues.podium-spacing / podium-heights` | `2.0 / [0, 0, 0]` | Abstand der Podest-Statuen und ihre Höhe. |
| `top-statues.colors / lines` | `1 &6, 2 &f, 3 &#CD7F32` | Platzfarben und Beschriftung ({color} {place} {name} {amount} {currency} {map}). |

Dateien: `game/daily.yml` · `shops/traders-settings.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `daily.milestones` | `7: 1000, 14: 3000, 30: 50 rubies` | Serientag → amount, currency, commands, broadcast (1.4.5). |
| `traders.floating-prices` | `true` | Schwankende Händlerpreise (price-drop-*, price-rise-*); false — fest (1.4.5). |
| `traders.shop-floor` | `true` | `true` – der Münzhändler verkauft nie billiger als der `/shop` der Map, auf der er steht |

<a id="menu-items"></a>
## Menü-Gegenstände (1.4.5)

[So sieht es aus](GUIDE.de.md#menu-items).

Dateien: `interface/menu-items.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `menu-items.enabled` | `true` | An/aus. |
| `menu-items.give-on` | `[join, world-change, respawn]` | Wann die Gegenstände gegeben werden. |
| `menu-items.held-slot / delay-ticks` | `-1 / 4` | Slot danach wählen (-1 — nicht); Verzögerung. |
| `menu-items.protect / left-click / open-from-inventory` | `true / true / true` | Nicht in Truhen; Linksklick öffnet auch; Rechtsklick im Inventar öffnet. |
| `menu-items.movable / hide-on-drop / hidden-until` | `true / true / world-change` | Im eigenen Inventar verschiebbar; Q blendet ihn aus, bei jedem Betreten einer Karte ist er wieder da (`join` — erst beim nächsten Beitritt). |
| `menu-items.replace-old-items / disabled-gamemodes` | `true / [SPECTATOR]` | Alte ItemJoin-Gegenstände ersetzen; Modi ohne Gegenstände. |
| `menu-items.items.<id>` | `hub, anarchy, survival, main` | worlds ("*" — andere), except-worlds, slot, material, name, lore, glow, model-data, open (Menü) oder action, permission. |

<a id="join-kits"></a>
## Kits: beim Betreten, per Befehl und per Klick (1.4.6–1.4.7)

[So sieht es aus](GUIDE.de.md#join-kits). Die Kits selbst stehen in `plugins/IBEconomy/game/kits.yml` — jede Option ist oben in der Datei beschrieben.

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `join-kits.enabled` | `true` | An/aus. |
| `join-kits.on-world-change / delay-ticks` | `true / 20` | Auch beim Weltwechsel prüfen; Verzögerung nach dem Betreten. |
| `join-kits.to-treasury` | `true` | Geld für bezahlte Kits geht in die Staatskasse. |

<a id="promotions"></a>
## Shop-Aktionen und /sell-Preise

Dateien: `shops/sell.yml`

| Einstellung | Standard | Was sie tut |
|---|---|---|
| `sell.floating.per-map` | `true` | Jede Karte hat ihren eigenen schwankenden `/sell`-Preis: auf Anarchy verkaufter Weizen wird nur auf Anarchy billiger. `false` — ein Preis für alle Karten. |
| `shops/shop.yml`: `sale: {percent, until}` | — | Ein Rabatt auf einen Artikel bis zu einem Datum (`"2026-12-31 23:59"`, leer — ohne Ende); der alte Preis ist durchgestrichen. |
| `shops/shop.yml`: `stock` | — | Wie viele Stück der ganze Server kaufen kann; die Beschreibung zeigt den Rest, danach „Ausverkauft“. |
| `shops/shop.yml`: `daily-deal: {percent}` | — | Ein Artikel des Shops pro Tag (für alle gleich) ist der Artikel des Tages mit diesem Rabatt. |

Rabatte addieren sich nicht: es gilt der größte aus Aktion, Artikel des Tages, Rangrabatt und [Event](#economy-events)-Rabatt. [So sieht es aus](GUIDE.de.md#donation-shop).

**Update von 1.3.x.** `config-version` ist jetzt `12` (1.4.0). Beim ersten Start werden die Abschnitte `auction`, `quests`, `pass`, `economy-events`, `sell.floating.per-map` und `treasury.collect.auction` mit Kommentaren zu `config.yml` hinzugefügt; Ihre Werte bleiben unberührt. Neue Hologramm-Vorlagen (`auction`, `quests`, `pass`, `eco-event`, `auction-top`, `quests-top`) und Händler-Vorlagen kommen beim Start und bei `/ibe reload` in `holograms/holograms-templates.yml` und `shops/traders-templates.yml`. Für die neue Version einer vorhandenen Vorlage löschen Sie sie aus der Datei und führen `/ibe reload` aus. **Seit 1.4.1** (`config-version: 13`) repariert der erste Start die Dateien außerdem einmal: `config.yml`, `shops/shop.yml`, `holograms/holograms-templates.yml`, `shops/traders-templates.yml` und `cases/cases-templates.yml` bekommen Reihenfolge und Kommentare einer Neuinstallation, jede fehlende Einstellung wird ergänzt (Ihre eigenen Listen — Karten, Quests, Stufen, Events, Rangleitern, Shops — bleiben unberührt), leere Werte, wo `false` stehen sollte, bekommen wieder `false`, der alte Abschnitt `coinflip:` wird entfernt. Ihre Werte bleiben; eine Kopie jeder geänderten Datei liegt als `*.before-1.4.1` daneben.

<a id="v150"></a>
## Neu in 1.5.0: Kaufgesuche, Börse, Läden, Verkaufstruhe, kostenpflichtige Befehle, Stimmen

[Einrichtungsassistent](GUIDE.de.md#setup-wizard) · [Editor im Spiel](GUIDE.de.md#editor) · [Kaufgesuche](GUIDE.de.md#orders) · [Börse und Preisverlauf](GUIDE.de.md#market) · [Spielerläden: Schaufenster und Suche](GUIDE.de.md#player-shops) · [Verkaufstruhe und Stab](GUIDE.de.md#sell-chests) · [Kostenpflichtige Befehle](GUIDE.de.md#command-costs) · [Belohnungen für Stimmen](GUIDE.de.md#votes) · [Auto-Balance](GUIDE.de.md#auto-balance) · [Dupe-Suche](GUIDE.de.md#dupe-watch)

Dateien: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml`

| Einstellung | Standard | Was sie macht |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | An/aus, der Befehl und seine Aliase. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Währungen für Gesuche; Karten ohne Gesuche. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Stunden bis ein Gesuch schließt und das Geld zurückkommt; Höchstmenge pro Gesuch. |
| `orders.tax / limits` | `5 / 5` | Steuer des Verkäufers in % und Zahl gleichzeitiger Gesuche – Rechte-Leitern. |
| `orders.announce / blacklist` | `false / []` | Neue Gesuche auf der Karte ankündigen; Gegenstände, die man nicht suchen darf. |
| `auction.price-history.enabled / days` | `true / 30` | Preisverlauf in `/ah`; wie viele Tage gespeichert werden. |
| `market.sell-price-multiplier` | `1.65` | Grundpreis von `auto`-Waren = `/sell`-Preis × diese Zahl. Unter 1.5 könnten Spieler mit Gewinn weiterverkaufen. |
| `market.shop-floor` | `true` | `true` – ein Item mit eigenem Preis im `/shop` der Map wird auf dem Markt nie billiger verkauft |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Wie weit der Preis vom Grundpreis abweicht; Abstand zwischen Kauf- und Verkaufspreis. |
| `market.step / move-percent` | `256 / 5` | Wie viele Stück den Preis bewegen und um wie viel %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Wie schnell der Preis zum Grundpreis zurückkehrt; zufällige Bewegung pro Stunde. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Tageseinnahmen an der Börse pro Spieler (Rechte-Leiter, 0 – kein Limit); Höchstmenge pro Handel. |
| `market.per-map / disabled-maps` | `true / [hub]` | Eigene Preise auf jeder Karte; Karten ohne Börse. |
| `shops/exchange-market.yml`: `goods` | `auto` | Waren: `auto`, eine Zahl oder `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Schaufenster über der Truhe: an/aus, Preisschild, leere verbergen, Höhe, Größe, Sichtweite. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Teleport aus `/findshop` (braucht auch das Recht); Abklingzeit. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Koordinaten in `/findshop`; der Befehl für eigene Läden. |
| `player-shops.server-signs` | `true` | Server-Schilder `[Buy]` / `[Sell]` in `/findshop` zeigen, markiert als „Server-Shop“. |
| `sell-chests.daily-limit` | `10000` | Hartes Tageslimit, gemeinsam für alle Truhen und den Stab eines Spielers. „Unbegrenzt“ gibt es nicht. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Wie oft die Truhe verkauft, % des `/sell`-Preises, Truhen pro Spieler, Preis von `/sellchest buy` (0 – nicht käuflich). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Stab-Gegenstand, Anwendungen (0 – unbegrenzt), % des `/sell`-Preises, Preis von `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Wo der Stab in geschützten Gebieten wirkt: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Ob Booster und Ereignisse dieses Einkommen erhöhen (das Limit bleibt). |
| `command-costs.commands.<command>` | `0` | Preis eines Befehls: `0` – kostenlos, `50`, `"5 rubies"`; `"kit vip"` – nur mit diesem Argument. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | Ab welchem Preis um Wiederholung gebeten wird (0 – nie); Abbuchung melden; Geld in die Staatskasse. |
| `votes.money / currency / commands` | `250 / "" / []` | Geld und Konsolenbefehle für jede Stimme. |
| `votes.streak / party` | `3, 7 / 50` | Geschenke für Tage in Folge; ein gemeinsames Ziel für alle online. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Seiten in `/vote`; Karte für Dollar aus dem Hub; wie viele Stimmen auf einen Offline-Spieler warten. |
| `auto-balance.enabled / report-only` | `false / false` | Standardmäßig aus; `report-only: true` – nur ein Bericht, nichts ändert sich. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Wachstumsziel in % pro Tag; Toleranz; größter Schritt pro Tag; Grenzen der Einkommensänderung. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Was geändert wird; über wie viele Tage gemessen wird; Stunde der Prüfung. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Wie viele Stück „aus dem Nichts“ warnen; wie oft geprüft wird. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Geld des Spielers bei Warnung einfrieren; versteckte Nummern auf nicht stapelbaren Wertsachen. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Besteuert werden nun auch Berufslohn und Verkaufstruhe (in deine Liste automatisch eingetragen). |

<a id="v151"></a>
## Neu in 1.5.1: Erfolge, Sammlungen, Aufträge, Live-Auktion, Geschenke, Wipe

[Erfolge](GUIDE.de.md#achievements) · [Sammlungen](GUIDE.de.md#collections) · [Server-Aufträge](GUIDE.de.md#contracts) · [Live-Auktion](GUIDE.de.md#live-auction) · [Meine Statistik](GUIDE.de.md#my-stats) · [Geschenke aus dem Donation-Shop](GUIDE.de.md#gifts) · [Kisten per Maus](GUIDE.de.md#case-editor) · [Einstellungen prüfen](GUIDE.de.md#doctor) · [Shops aus ShopGUI+ und EconomyShopGUI](GUIDE.de.md#shop-import) · [Verwaltung über die Website und Discord-Bericht](GUIDE.de.md#web-manage) · [Geplanter Geld-Wipe](GUIDE.de.md#wipe-schedule) · [Dateien in Ordnern, Hologramme, Platzhalter](GUIDE.de.md#v151-files)

Dateien: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml` · `game/contracts-settings.yml` · `admin/web-panel.yml` · `admin/wipe-schedule.yml` · `shops/donation-market.yml` · `holograms/player-tops.yml` · `holograms/top-rewards.yml` · `shops/traders-settings.yml`

| Einstellung | Standard | Was sie macht |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | An/aus, der Befehl und seine Aliase. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Währungen für Gesuche; Karten ohne Gesuche. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Stunden bis ein Gesuch schließt und das Geld zurückkommt; Höchstmenge pro Gesuch. |
| `orders.tax / limits` | `5 / 5` | Steuer des Verkäufers in % und Zahl gleichzeitiger Gesuche – Rechte-Leitern. |
| `orders.announce / blacklist` | `false / []` | Neue Gesuche auf der Karte ankündigen; Gegenstände, die man nicht suchen darf. |
| `auction.price-history.enabled / days` | `true / 30` | Preisverlauf in `/ah`; wie viele Tage gespeichert werden. |
| `market.sell-price-multiplier` | `1.65` | Grundpreis von `auto`-Waren = `/sell`-Preis × diese Zahl. Unter 1.5 könnten Spieler mit Gewinn weiterverkaufen. |
| `market.shop-floor` | `true` | `true` – ein Item mit eigenem Preis im `/shop` der Map wird auf dem Markt nie billiger verkauft |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Wie weit der Preis vom Grundpreis abweicht; Abstand zwischen Kauf- und Verkaufspreis. |
| `market.step / move-percent` | `256 / 5` | Wie viele Stück den Preis bewegen und um wie viel %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Wie schnell der Preis zum Grundpreis zurückkehrt; zufällige Bewegung pro Stunde. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Tageseinnahmen an der Börse pro Spieler (Rechte-Leiter, 0 – kein Limit); Höchstmenge pro Handel. |
| `market.per-map / disabled-maps` | `true / [hub]` | Eigene Preise auf jeder Karte; Karten ohne Börse. |
| `shops/exchange-market.yml`: `goods` | `auto` | Waren: `auto`, eine Zahl oder `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Schaufenster über der Truhe: an/aus, Preisschild, leere verbergen, Höhe, Größe, Sichtweite. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Teleport aus `/findshop` (braucht auch das Recht); Abklingzeit. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Koordinaten in `/findshop`; der Befehl für eigene Läden. |
| `player-shops.server-signs` | `true` | Server-Schilder `[Buy]` / `[Sell]` in `/findshop` zeigen, markiert als „Server-Shop“. |
| `sell-chests.daily-limit` | `10000` | Hartes Tageslimit, gemeinsam für alle Truhen und den Stab eines Spielers. „Unbegrenzt“ gibt es nicht. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Wie oft die Truhe verkauft, % des `/sell`-Preises, Truhen pro Spieler, Preis von `/sellchest buy` (0 – nicht käuflich). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Stab-Gegenstand, Anwendungen (0 – unbegrenzt), % des `/sell`-Preises, Preis von `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Wo der Stab in geschützten Gebieten wirkt: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Ob Booster und Ereignisse dieses Einkommen erhöhen (das Limit bleibt). |
| `command-costs.commands.<command>` | `0` | Preis eines Befehls: `0` – kostenlos, `50`, `"5 rubies"`; `"kit vip"` – nur mit diesem Argument. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | Ab welchem Preis um Wiederholung gebeten wird (0 – nie); Abbuchung melden; Geld in die Staatskasse. |
| `votes.money / currency / commands` | `250 / "" / []` | Geld und Konsolenbefehle für jede Stimme. |
| `votes.streak / party` | `3, 7 / 50` | Geschenke für Tage in Folge; ein gemeinsames Ziel für alle online. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Seiten in `/vote`; Karte für Dollar aus dem Hub; wie viele Stimmen auf einen Offline-Spieler warten. |
| `auto-balance.enabled / report-only` | `false / false` | Standardmäßig aus; `report-only: true` – nur ein Bericht, nichts ändert sich. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Wachstumsziel in % pro Tag; Toleranz; größter Schritt pro Tag; Grenzen der Einkommensänderung. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Was geändert wird; über wie viele Tage gemessen wird; Stunde der Prüfung. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Wie viele Stück „aus dem Nichts“ warnen; wie oft geprüft wird. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Geld des Spielers bei Warnung einfrieren; versteckte Nummern auf nicht stapelbaren Wertsachen. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Besteuert werden nun auch Berufslohn und Verkaufstruhe (in deine Liste automatisch eingetragen). |
| `achievements.enabled / command / aliases / disabled-maps` | `true / achievements / [ach] / [hub]` | An/aus, Befehl, Aliasse, Karten, auf denen nichts zählt. Liste in `game/achievements.yml`. |
| `achievements.broadcast / reset-on-wipe` | `true / false` | Spielern der Karte einen Erfolg melden; nach dem Geld-Wipe der Karte neu beginnen. |
| `collections.*` | `[hub]` | Dasselbe für Sammlungen. Liste in `game/collections.yml`. |
| `contracts.enabled / command / disabled-maps / max-active` | `true / contracts / [hub] / 3` | An/aus, Befehl, Karten ohne Aufträge, wie viele gleichzeitig pro Karte. |
| `contracts.auto.enabled / pause-minutes / min-players` | `true / 60 / 1` | Zufällige Vorlagen selbst starten; Pause zwischen Aufträgen; nötige Spieler auf der Karte. |
| `contracts.auto-reward-multiplier` | `1.5` | Belohnung `auto` = `/sell`-Preis × Menge × diese Zahl. |
| `contracts.pay-partial / bonus-min-percent` | `true / 5` | Für den abgegebenen Teil zahlen, wenn die Zeit um ist; ab welchem Anteil, %, es Items und Befehle gibt. |
| `contracts.max-share-percent / announce / warn-minutes` | `100 / true / 60` | Höchstanteil eines Spielers, %; Chat-Meldungen; Erinnerung vor dem Ende. |
| `auction.live.enabled / command / aliases` | `true / bid / [liveauction]` | An/aus, Befehl zum Bieten, Aliasse. |
| `auction.live.maps / disabled-maps / currency` | `[] / [hub] / ""` | Wo die Live-Auktion stattfinden darf; Währung (leer — Hauptwährung). |
| `auction.live.every-minutes / min-players / duration-seconds` | `60 / 2 / 120` | Wie oft; wie viele Spieler nötig sind; wie lange sie dauert. |
| `auction.live.step-percent / extend-seconds / announce-everywhere` | `5 / 10 / true` | Gebotsschritt; Verlängerung durch späte Gebote; Spielern anderer Karten melden. |
| `auction.live.bids-from-hub` | `true` | Das Fenster öffnet sich mit `/bid` oder per Klick auf das Hologramm: Gebotsknöpfe (kleinstes, +10%, +25%, +50%) und eigener Betrag. Auch vom Hub aus (`auction.live.bids-from-hub`): das Geld kommt von der Auktionskarte, den Preis gibt es, sobald der Gewinner diese Karte betritt. |
| `my-stats.enabled / command / aliases` | `true / mystats / [moneystats]` | An/aus, Befehl, Aliasse. |
| `donation-shop.gifts.enabled / not-for-gift` | `true / []` | Geschenke im Donation-Shop; ids nicht verschenkbarer Waren. |
| `web-panel.manage.enabled` | `false` | Änderungen über das Web-Panel. Standardmäßig aus. |
| `web-panel.manage.money / prices / features / max-amount` | `true / true / true / 1000000` | Was von der Website änderbar ist; Höchstbetrag pro Aktion (0 — ohne Limit). |
| `daily-report.enabled / at / currencies / top` | `false / 21:00 / [] / 3` | Discord-Bericht: standardmäßig aus, Uhrzeit, Währungen (leer — alle), wie viele Reichste. |
| `wipe-schedule.enabled / when / maps` | `false / monthly 1 18:00 / [anarchy]` | Standardmäßig aus; Termin: `monthly 1 18:00`, `weekly friday 18:00`, `once 2027-01-15 18:00`; Karten. |
| `wipe-schedule.currency / amount / warn-minutes` | `"" / 0 / [1440, 60, 10, 1]` | Währung (leer — Hauptwährung); wie viel jeder behält; Warnungen, Minuten vorher. |
| `wipe-schedule.rewards` | `1, 2, 3` | Preise nach Platz: `money`, `currency`, `items`, `commands`, `text`. |
| `auction.group-items` · `donation-market.group-items` | `true` | Jedes Item einmal mit Fenster aller Angebote (`true`) oder alle Angebote gemischt (`false`). [→](GUIDE.de.md#donation-market) |
| `donation-market.enabled / command / aliases / disabled-maps / currencies / duration-hours / listing-fee-percent / tax / limits / price-limits / announce / announce-from` | `true / dmarket / [rubymarket] / [hub, survival] / [rubies] / 72 / 0 / 5 / 5 / 1–∞ / false / 100` | Spendenmarkt: an/aus, Befehl, Währungen, gesperrte Karten, Laufzeit, Gebühr, Steuer und Limits nach Rechten, Preisgrenzen, Ansagen. [→](GUIDE.de.md#donation-market) |
| `player-tops.enabled / command / aliases / online-command / online-aliases / disabled-maps / size / same-victim-minutes / count-same-ip / afk-minutes` | `true / topkills / [killtop] / toponline / [playtop] / [hub] / 10 / 30 / false / 5` | Top-Kills und Spielzeit: an/aus, Befehle, Karten ohne Zählung, Plätze im Chat, Minuten bis zum selben Opfer, gleiche IP zählen, AFK-Minuten. [→](GUIDE.de.md#player-tops) |
| `top-rewards.activity.enabled / skip-maps / min-kills / min-minutes / broadcast / discord` · `day`, `week`, `wipe`: `enabled / currency / from-treasury / kills / online / commands` | `true / [] / 1 / 30 / true / true` | Preise für diese Tops: an/aus, Mindestzahl an Kills und Minuten, je Zeitraum Währung, aus der Staatskasse oder nicht, Preise für Platz 1, 2, 3. [→](GUIDE.de.md#activity-rewards) |
| `traders.hologram` | `true` | Schrift über allen Händlern: `true` — je nach Händler, `name` — nur Namen, `none` — nichts. [→](GUIDE.de.md#labels) |
| `quick-edit.enabled` | `true` | Shift+Rechtsklick auf Hologramm, Dorfbewohner, Statue oder Kiste öffnet die Editor-Karte (OP oder `ibeconomy.quickedit`) |
| `progress-bar.full / empty / full-color / empty-color / length / percent` | `▰ / ▱ / &a / &8 / 10 / true` | Fortschrittsbalken: Zeichen, Farben, Länge, Prozent. [→](GUIDE.de.md#progress-bar) |
| `seasons.clear-frozen` | `true` | Vor jedem Wipe Geld aus Gesuchen, Geboten, Einlagen und Kopfgeldern zurückgeben, alte Schecks ungültig machen. |

<!-- 1.5.4 -->
<a id="v154"></a>
## Neu in 1.5.4: Einstellungen in eigenen Dateien

Jede Datei beginnt mit Erklärung und Beispielen auf Englisch und Russisch. In jeder: `enabled` — an oder aus, `command` und `aliases` — Befehlsnamen, `maps` — [wo es wirkt](GUIDE.de.md#v154-maps).

| | Einstellung | Standard | Wirkung |
|---|---|---|---|
| `config.yml` | `server-site / site-show` | `""` / `menus, zone-board: true` | Website; wo sie erscheint |
| `game/jobs.yml` | `jobs.anti-abuse.no-rebuild` | `true` | Baumeister: jeder Platz zahlt einmal; ein abgebauter eigener Block kostet ebenso viele nächste |
| `config.yml` | `join-kits.window` | `true` | `/ibkit` öffnet das Fenster |
| `shops/server-shops.yml` | `guard` | `1.4` | Kaufpreis nie unter Verkaufspreis × diese Zahl |
| `shops/server-shops.yml` | `shops.<shop>.markup` | `5` | wievielmal Kaufen teurer ist |
| `game/big-tools.yml` | `work-in-mines / sneak-breaks-one / harder-by` | `false / true / 1.5` | 3×3 in Minen; Shift bricht einen Block; wie viel härter der Nachbar sein darf |
| `game/ranks.yml` | `salary.enabled / every-minutes` | `true / 30` | Gehalt: an oder aus, alle wie viele Spielminuten |
| `game/ranks.yml` | `prefix.min-length / max-length / format` | `2 / 12` | Länge und Aussehen des Präfixes |
| `game/ranks.yml` | `words.bad / allowed / reserved` |  | Schimpfwörter, Ausnahmen, reservierte Wörter |
| `game/zones.yml` | `daily-limit` | `30000` | Tageslohn von Mine und Sägewerk |
| `game/zones.yml` | `forest.hits / hit-delay-ms / tree-rest-seconds` | `5 / 250 / 0` | Hiebe je Baum, kürzeste Pause, Ruhe des Baums in Sekunden |
| `game/zones.yml` | `forest.pay` | `3 … 5` | Lohn je Baumart |
| `game/zones.yml` | `forest.bonus · mine.bonus` | `12, 25 · 250, 40` | Bonus: alle wie viele Bäume (Blöcke), wie viel |
| `game/zones.yml` | `board.mode` | `own` | wer die Leiste zeichnet: `own`, `placeholders`, `off` |
| `shops/buyer.yml` | `upgrades.owner / max-level / percent-per-level / price / price-factor` | `player / 10 / 3 / 2500 / 1.7` | Upgrades: wessen, Level, % je Level, erster Preis, Anstieg |
| `shops/buyer.yml` | `auto-sell.maps / every-seconds / hotbar` | `[survival, survival1] / 15 / false` | Auto-Verkauf: Karten, wie oft, auch Schnellleiste |
| `shops/storage.yml` | `pages / gift-pages / clear-on-wipe` | `6 / … / false` | Preis je Seite; Geschenkseiten; beim Wipe leeren |
| `shops/storage.yml` | `disabled-maps` | `[hub, lobby, spawn, anarchy]` | Karten, auf denen es aus ist |
| `game/quest-npcs.yml · shops/smith.yml · shops/drinks.yml · shops/announce.yml` | `disabled-maps` | `[hub, lobby, spawn]` | Karten, auf denen es aus ist |
| `shops/smith.yml` | `repair.prices / percent-per-enchant-level` | `40 … 5000 / 5` | Preis einer Vollreparatur je Material; Aufschlag je Zauberlevel, % |
| `shops/smith.yml` | `enchant.prices / max-level / disabled` | `900 … / {} / curses` | Preis von Level 1; eigene Obergrenze; nicht verkauft |
| `shops/drinks.yml` | `sections.drinks / sections.vapes` | `true / false` | Getränke und Vapes; Vapes sind aus |
| `shops/announce.yml` | `price / cooldown-minutes / pause-seconds / links` | `1500 / 10 / 60 / false` | Preis, Minuten je Spieler, Sekunden zwischen zwei, Links |
| `game/tops.yml` | `kinds / skip-maps` | `[money, earned, kills, arena, online, clans] / [hub, lobby, spawn]` | Reiter; Karten, die nicht erscheinen |
| `game/win-screen.yml` | `places` |  | `case`, `casino`, `lottery`, `buyer`, `daily`, `achievement`, `top`: jede Stelle einzeln |
| `game/quest-npcs.yml` | `tasks-per-day / pay-factor / percent-per-level / levels` | `4 / 1.6 / 10 / [0, 10, 30, 70, 140]` | Aufträge am Tag, Lohn = `/sell`-Preis × diese Zahl, Aufschlag je Stufe, %, Vertrauen je Stufe |
| `game/newbie-path.yml` | `enabled / command / hub-hint / join-delay-seconds / remind-minutes / allow-skip` | `true / path / true / 8 / 10 / true` | Der Weg für Neue: an oder aus, Befehl, Hinweis im Hub, Sekunden nach dem Beitritt, wie oft erinnern, ob Schritte übersprungen werden dürfen. [→](GUIDE.de.md#newbie-path) |
| `game/newbie-path.yml` | `paths.<map>` |  | Weg einer Karte: Karten, Schritte (`type`, `target`, `filter`, `name`, `hint`, `icon`, `open`, `reward`) und der große Preis `finish` |
| `game/item-transfer.yml` | `enabled / command / aliases` | `true / moveitems / [itemmove]` | Items zwischen Anarchys umziehen (1.5.8). [→](GUIDE.de.md#item-transfer) |
| `game/item-transfer.yml` | `price / currency` | `50 / ""` | Preis eines Umzugs für Karten ohne eigenen Preis; leer — die Spendenwährung (Rubine); oder der Name einer anderen, zum Beispiel `dollars` |
| `game/item-transfer.yml` | `per-day` | `3` | wie viele Umzüge ein Spieler am Tag hat, 0 — ohne Grenze |
| `game/item-transfer.yml` | `new-map-days` | `0` | eine neue Anarchy ist so viele Tage ab dem Eröffnungstag gesperrt, damit die Reichen sie nicht übernehmen. 0 — sofort offen |
| `game/item-transfer.yml` | `combat-seconds / slots` | `15 / 45` | nach einem Kampf mit einem Spieler so viele Sekunden kein Umzug; wie viele Stapel in einen Umzug passen, 1–45 |
| `game/item-transfer.yml` | `money.enabled / fee-percent / max` | `true / 0 / 0` | die Schaltfläche „Geld mitnehmen“; Gebühr auf das Geld, %; mehr als das geht nicht pro Umzug, 0 — ohne Grenze |
| `game/item-transfer.yml` | `blocked` | `*SHULKER_BOX, *CHEST, BARREL, *BUNDLE` | was nicht umziehen darf; `*` — beliebige Buchstaben: `"*SHULKER_BOX"` |
| `game/item-transfer.yml` | `private-blocks` | `false` | `true` — Schutzblöcke dürfen umziehen. Anfangs nicht: Auf der neuen Karte wird der Block neu gecraftet oder gekauft. Gewöhnliche Eisen-, Gold- und Diamantblöcke zählen nicht dazu und ziehen um |
| `game/item-transfer.yml` | `maps.<map>` | `{}` | `price`, `enabled`, `name`, `icon`, `opened` |
| `pvp/arenas.yml` | `enabled / command / maps` | `true / arena / []` | PvP-Arenen; `maps` — Wo es läuft (1.6.0). [→](GUIDE.de.md#pvp-arena) |
| `pvp/arenas.yml` | `arenas.<id>.reward` | `money: 100` | Belohnung für einen Kill: Geld, andere Währung, Sachen, Befehle |
| `pvp/arenas.yml` | `arenas.<id>.entry / points` | `random / []` | Wo man erscheint: an einer zufälligen Stelle oder an Punkten, die Sie markiert haben |
| `pvp/arenas.yml` | `arenas.<id>.protect-seconds` | `5` | Schutz nach Eintritt, Sekunden: wie viele Sekunden ein Neuer in der Arena nicht geschlagen wird; 0 — kein Schutz |
| `pvp/arenas.yml` | `arenas.<id>.keep-items / keep-levels` | `false / true` | Items bleiben nach dem Tod · Level bleiben nach dem Tod: `keep-items`: aus — die Sachen bekommt, wer getötet hat, an — sie bleiben immer; `keep-levels`: dasselbe für Level |
| `pvp/arenas.yml` | `arenas.<id>.entry-price` | `0` | Eintrittspreis: 0 — kostenlos; das Geld geht in die Staatskasse |
| `pvp/arenas.yml` | `arenas.<id>.allow` | `[pearl, golden-apple, …]` | Was erlaubt ist: Perlen, Äpfel, Tränke, Getränke, Totems, Schilde, Bögen, Kristalle, Dreizacke, Streitkolben, Angeln. Chorusfrüchte, Elytren und Fliegen sind zuerst verboten |
| `pvp/arenas.yml` | `arenas.<id>.forbidden` | `[]` | Weitere verbotene Items: beliebige Gegenstände, zum Beispiel `NETHERITE_*` oder `FIREWORK_ROCKET` |
| `pvp/arenas.yml` | `arenas.<id>.closed` | `true` | Nur durch den Eingang: zu Fuß kommt niemand hinein, nur über den Eingang |
| `pvp/arenas.yml` | `blocked-commands` | `[sethome, tpa, back, …]` | Verbotene Befehle in der Arena: gehen in der Arena auch ohne Kampf nicht: Zuhause (`sethome`), Freunde rufen (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, Reparatur. Die Liste ist änderbar; `sethome` sperrt auch `/cmi sethome`. In den allgemeinen Arena-Einstellungen |
| `pvp/arenas.yml` | `arenas.<id>.roof / dome-height` | `flat / 0` | Dach des Zauns · Höhe der Kuppel: ein flaches Dach liegt auf Höhe der Wände. Eine Kuppel beginnt oben an den Wänden und steigt sanft zur Mitte: Wände bis 85, Kuppelhöhe 16 — in der Mitte 101. 0 — die Höhe wird berechnet. Ein fertiger Zaun wird in wenigen Sekunden von selbst umgebaut |
| `pvp/arenas.yml` | `same-victim-per-day / count-same-ip` | `10 / false` | Schutz vor Schummeln: Dasselbe Opfer zählt 10-mal am Tag, Spieler von einer Adresse zählen gar nicht |
| `pvp/arenas.yml` | `board.enabled / mode / title / lines / duel-title / duel-lines` | `true / own / …` | Die Tafel der Arena und TAB. [→](GUIDE.de.md#arena-board) |
| `pvp/duels.yml` | `enabled / command / maps` | `true / duel / []` | Duelle um einen Einsatz; `maps` — Wo es läuft (1.6.0). [→](GUIDE.de.md#duels) |
| `pvp/duels.yml` | `currency / min-stake / max-stake / default-stake / step / tax-percent` | `"" / 0 / 100000 / 0 / 500 / 5` | Kleinster Einsatz; Höchster Einsatz; Einsatz zu Beginn; Schritt der Tasten; In die Kasse, % |
| `pvp/duels.yml` | `accept-seconds / start-seconds / max-minutes / return-seconds / on-common-arena / allow-same-ip / protect` | `60 / 5 / 5 / 10 / true / false / true` | Zeit zum Antworten, Sekunden; Countdown vor dem Kampf, Sekunden; Längster Kampf, Minuten; Zurück aus der Arena nach, Sekunden; Keine Duell-Arena — in normaler kämpfen; Gleiche Adresse erlauben; Fremde greifen nicht ein |
| `pvp/duels.yml` | `idle-minutes / leave-seconds` | `2 / 5` | Keiner schlägt: Unentschieden nach, Minuten; Sekunden zum Verlassen vor dem Kampf |
| `pvp/trap.yml` | `enabled / command` | `true / trap` | Falle: ein Obsidianwürfel (1.6.0). [→](GUIDE.de.md#trap) |
| `pvp/trap.yml` | `seconds / cooldown-seconds / size` | `10 / 30 / 5` | Wie viele Sekunden sie steht; Wieder nutzbar nach, Sekunden; Kantenlänge, Blöcke (5 — innen 3×3, 7 — innen 5×5) |
| `pvp/trap.yml` | `block / item / glow` | `OBSIDIAN / NETHERITE_SCRAP / true` | Block des Würfels; Das Item in der Hand; Leuchtet |
| `pvp/trap.yml` | `recipe.enabled / amount / grid` | `true / 1 / 9 × item` | in der Mitte ein Netheritplattenstück, darüber und darunter Diamantblöcke, links und rechts Enderperlen, Obsidian in den vier Ecken. Spieler sehen das Rezept mit `/trap`. |
| `pvp/battle-items.yml` | `enabled / command / maps / in-safe-zones` | `true / battleitems / [] / false` | Kampfgegenstände; `maps` — Wo es läuft; Wo Kämpfe verboten sind (1.6.0). [→](GUIDE.de.md#battle-items) |
| `pvp/battle-items.yml` | `auction-only` | `true` | Verkauf nur in der Auktion |
| `pvp/battle-items.yml` | `items.<id>.item / name / glow / cooldown-seconds / radius` | `ENDER_EYE / … / true / 45 / 10` | Das Item in der Hand; Name; Leuchtet; Wieder nutzbar nach, Sekunden; Radius, Blöcke |
| `pvp/battle-items.yml` | `items.<id>.effects / fire-seconds / freeze-seconds` | `[…] / 8 / 3` | Effekte; Brennen, Sekunden; Eingefroren, Sekunden |
| `pvp/battle-items.yml` | `items.<id>.stats` | `attack_damage, max_health, armor, armor_toughness, movement_speed, attack_speed` | Talismane und Sphären hält man in der linken Hand (Taste F), sie wirken, solange sie dort sind; immer nur einer. |
| `pvp/battle-items.yml` | `items.<id>.recipe.enabled / amount / grid` | `true / 1 / 9 × item` | Kann hergestellt werden; Wie viele herauskommen |
| `pvp/combat.yml` | `enabled / command / maps` | `true / pvp / []` | Kampfmodus; `maps` — Wo es läuft (1.6.0). [→](GUIDE.de.md#combat-mode) |
| `pvp/combat.yml` | `seconds` | `15` | wie viele Sekunden ein Kampf dauert |
| `pvp/combat.yml` | `block-commands / allowed-commands` | `true / [msg, m, r, reply, tell, w, pm]` | Befehle verbieten; welche erlaubt sind |
| `pvp/combat.yml` | `no-flight / no-elytra` | `true / false` | Fliegen ausschalten; Elytren verbieten |
| `pvp/combat.yml` | `action-bar / health-bar` | `true / true` | Zeit über der Leiste; nach deinem Treffer `hit-seconds` Sekunden lang: Name, Herzen und Schaden, `Steve ❤❤❤❤❤ (-3.5)` |
| `pvp/combat.yml` | `hit-seconds` | `2` | Wie lange anzeigen, Sekunden |
| `pvp/combat.yml` | `top-bar` | `false` | Leben des Gegners zusätzlich als Leiste oben; zuerst aus, oben ist Platz für den Boss |
| `pvp/combat.yml` | `quit-is-death` | `true` | im Kampf gegangen — tot |
| `pvp/combat.yml` | `kill-messages / messages` | `true / [{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | eigene Kill-Nachrichten: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `pvp/combat.yml` | `newbie-minutes` | `30` | ein Neuling wird die ersten 30 Minuten seiner Spielzeit nicht geschlagen; er hebt den Schutz mit `/pvpmode on` auf; 0 — aus |
| `pvp/combat.yml` | `cooldowns` | `only-in-combat: true · enchanted-apple: 20 · golden-apple: 0` | Pause zwischen verzauberten Äpfeln 20 Sekunden, zwischen goldenen keine |
| `pvp/combat.yml` | `toggle.enabled` | `false` | ein Spieler schaltet PvP für sich mit `/pvpmode off` aus. Aus, nötig ist auch das Recht `ibeconomy.pvp.toggle` |
| `pvp/combat.yml` | `enchanted-apple-recipe` | `false` | Rezept des verzauberten goldenen Apfels: ein Apfel und 8 Goldblöcke. Im Spiel gibt es das nicht, darum ist es zuerst aus |
| `events/airdrop.yml` | `enabled / maps` | `true / []` | Ereignisse: Airdrop; `maps` — Wo es läuft (1.6.0). [→](GUIDE.de.md#airdrop) |
| `events/airdrop.yml` | `schedule` | `true` | von selbst kommen; `false` — nur per Admin-Knopf und Befehl |
| `events/airdrop.yml` | `every-minutes / spread-minutes` | `120 / 30` | alle wie viele Minuten und wie viel zufällig dazukommt, damit niemand die Zeit errät |
| `events/airdrop.yml` | `min-players` | `2` | wie viele Spieler auf der Karte sein müssen; sind es weniger, wartet das Ereignis |
| `events/airdrop.yml` | `days / from / to` | `[] / 00:00 / 23:59` | Wochentage und Stunden nach Serverzeit; leer — jeden Tag |
| `events/airdrop.yml` | `worlds` | `[]` | in welchen Welten der Karte; leer — in der normalen |
| `events/airdrop.yml` | `min-distance / max-distance` | `100 / 1500` | wie weit vom Spawn der Welt er fällt, in Blöcken |
| `events/airdrop.yml` | `open-after-seconds / stay-minutes` | `300 / 10` | nach welcher Zeit er sich öffnet und wie lange er offen steht |
| `events/airdrop.yml` | `tell-place / beam` | `true / true` | Koordinaten im Chat nennen; Strahl über der Kiste. Ohne das Erste suchen die Spieler nach dem Strahl |
| `events/airdrop.yml` | `list.<id>.items / max-items` | `… / 9` | für jede Art: was drin liegt, mit welcher Chance, wie viele verschiedene Items (`min-items`, `max-items`) |
| `events/airdrop.yml` | `call` | `enabled: false · currency: rubies · price: 100 · cooldown-minutes: 60` | ein Spieler ruft den Airdrop für Rubine mit einem Knopf in `/mapevents`. Zuerst aus |
| `events/secret-trader.yml` | `enabled / maps` | `true / []` | Ereignisse: geheimer Händler; `maps` — Wo es läuft (1.6.0). [→](GUIDE.de.md#secret-trader) |
| `events/secret-trader.yml` | `place` | `random` | `random` — zufälliger Ort, `spots` — einer von Ihren |
| `events/secret-trader.yml` | `spots` | `[]` | Ihre Orte: hinstellen und den Knopf drücken, so oft Sie wollen |
| `events/secret-trader.yml` | `hint` | `area` | was der Chat sagt: `exact` — genau, `area` — ungefähr, `none` — nichts |
| `events/secret-trader.yml` | `stay-minutes` | `15` | wie viele Minuten er bleibt |
| `events/secret-trader.yml` | `goods-count` | `5` | wie viele verschiedene Waren er aus der Liste mitbringt |
| `events/secret-trader.yml` | `goods` | `…` | `stock` — wie viele er insgesamt hat, `per-player` — wie viele ein Spieler kaufen kann, `weight` — je größer, desto öfter kommt es |
| `events/contests.yml` | `enabled / command / maps` | `true / contest / []` | Ereignisse: Wettbewerbe; `maps` — Wo es läuft (1.6.0). [→](GUIDE.de.md#contests) |
| `events/contests.yml` | `list.<id>.type: fish` | | gefangene Fische |
| `events/contests.yml` | `list.<id>.type: ore` | | abgebautes Erz |
| `events/contests.yml` | `list.<id>.type: wood` | | gefälltes Holz |
| `events/contests.yml` | `list.<id>.type: mobs` | | getötete Mobs |
| `events/contests.yml` | `list.<id>.type: harvest` | | geerntete reife Pflanzen |
| `events/contests.yml` | `boss-bar / bar-color / min-score / prizes` | `false / YELLOW / 1 / …` | Leiste oben; Preise für drei Plätze |
| `events/boss.yml` | `enabled / min-players` | `true / 0` | Ereignisse: Boss; Spieler online, mindestens. [→](GUIDE.de.md#boss) |
| `events/boss.yml` | `arenas` | `[all]` | in welchen Arenen: `[all]` – in allen, `[pvp-1, pvp-2]` – in diesen, leer – nirgends |
| `events/boss.yml` | `list.<id>.mob / health / damage / speed / size` | `WITHER_SKELETON / 600 / 9 / 0.28 / 2` | welcher Mob, wie viel Gesundheit, wie hart er schlägt, wie schnell er läuft und wie groß er ist |
| `events/boss.yml` | `list.<id>.money` | `20000` | Geld für alle, nach Schaden geteilt |
| `events/boss.yml` | `min-damage-percent` | `1` | wer weniger als diesen Prozentsatz Schaden macht, bekommt nichts |
| `events/boss.yml` | `start-on` | `all` | `all` – in allen markierten gleichzeitig, `random` – jedes Mal in einer davon |
| `events/boss.yml` | `no-pvp` | `false` | solange der Boss lebt, schlagen sich Spieler in der Arena nicht, damit sie zusammen kämpfen; `false` — sie dürfen es wie immer |
| `events/boss.yml` | `list.<id>.abilities` | `[lightning, shockwave, minions, rage]` | Tricks: Blitze, wegstoßen, heranziehen, anzünden, vergiften, Diener rufen, Wut am Ende des Kampfes |
| `events/boss.yml` | `list.<id>.ability-seconds` | `10` | alle wie viele Sekunden ein Trick kommt |
| `events/death-chest.yml` | `enabled / arenas / start-on / min-players` | `true / [all] / random / 2` | Todestruhe; Welche Arenen (1.6.0). [→](GUIDE.de.md#death-chest) |
| `events/death-chest.yml` | `every-minutes / open-after-seconds / stay-minutes / list` | `180 / 120 / 5 / …` | Alle … Minuten; Öffnet nach, Sekunden; Bleibt, Minuten |
| `events/courier.yml` | `enabled / command / maps` | `true / courier / []` | Kurier; `maps` — Wo es läuft (1.6.0). [→](GUIDE.de.md#courier) |
| `events/courier.yml` | `pay` | `base: 100 · per-100-blocks: 200 · max: 5000` | `base` wird immer gezahlt, `per-100-blocks` — für je 100 Blöcke, `max` — nie mehr als das |
| `events/courier.yml` | `min-distance / max-distance` | `150 / 600` | wie weit der Empfänger sein kann |
| `events/courier.yml` | `time` | `base-seconds: 60 · seconds-per-100-blocks: 30` | wie viel Zeit man hat: `base-seconds` plus `seconds-per-100-blocks` |
| `events/courier.yml` | `per-day` | `5` | wie viele Pakete am Tag; 0 — unbegrenzt |
| `events/courier.yml` | `lose-on-teleport / lose-on-death` | `true / true` | Paket bei Teleport und Tod verlieren |
| `game/windows.yml` | `<window>.title / title-color / frame / frame-lore / fill / fill-lore` | `…` | Eigenes Aussehen der neuen Fenster (1.6.0). [→](GUIDE.de.md#window-looks) |
| `config.yml` | `map-events.enabled / command / aliases` | `true / mapevents / []` | PvP für sich aus- und einschalten (1.6.0). [→](GUIDE.de.md#event-schedule) |
| `clans/clans.yml` | `kit.every-hours / member-hours / levels` | `24 / 24 / 2, 3, 5, 6` | Clan-Kit: wie oft, Stunden im Clan vorher, Inhalt je Level |

<!-- /1.5.4 -->
<a id="prices-and-shop"></a>
## shops/prices.yml und shops/shop.yml

**shops/prices.yml** — `default:` Preise auf jeder Karte (`WHEAT: 2`); `maps: <Karte>:` eigene Preise für eine Karte, `0` — dort nicht gekauft. Nicht aufgeführte Items werden nicht gekauft. Namen: Minecraft-Materialien.

**shops/shop.yml** — `rows` des Menüs, dann `items.<id>`: `slot`, `icon`, `name`, `lore`, `price`, `currency` (`""` — `donation-shop.currency`), `commands` (Konsole, `%player%`), `permission` (wer kaufen darf), `once` (`true` — ein Kauf pro Spieler). Texte in der Sprache des Spielers: `{t:key}` — eine Zeile aus `lang/*.yml`, `{key:<Vorlage>}` — der Name des Schlüssels dieser Kiste. Kistenschlüssel im Shop sind Items (`... 1 item`). Seit 1.3.4 ist das nach Karten unter `shops.<karte>` gruppiert (`hub`, `default`, eigene), pro Shop mit `title`, `rows` und `delivery` (`map` / `now`); ein Artikel kann `delivery` überschreiben. Seit 1.3.5: Shops mit beliebigem Namen (`map:`, `permission`, `permission-name`, `hide-locked`, `discounts`) und die Artikelfelder `permission-name`, `owned-permission`, `discounts` — siehe Anleitung.
