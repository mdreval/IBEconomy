[English](EDITOR.md) · [Русский](EDITOR.ru.md) · [Українська](EDITOR.uk.md) · **Deutsch** · [Español](EDITOR.es.md) · [Français](EDITOR.fr.md) · [Polski](EDITOR.pl.md) · [Português](EDITOR.pt.md) · [Türkçe](EDITOR.tr.md) · [中文](EDITOR.zh.md)

# Editor, Seite 2: jeder Knopf

Hier steht **jeder Knopf** der zweiten Seite von `/ibe editor` (1.6.0): wie man ihn ändert, was zuerst eingestellt ist und wo es in der Datei steht. Was jede Funktion macht und wie man sie startet, steht im [Guide](GUIDE.de.md#v160).

**So öffnen:** `/ibe editor` → **Nächste Seite**. Recht: `ibeconomy.admin`.

- **Zahl:** Ein Klick erhöht, ein Rechtsklick verringert, **Shift + Klick** — eigene Zahl in den Chat schreiben. Die Grenzen stehen in der Tabelle.
- **An / aus:** ein Klick.
- **Text und Listen:** klicken, dann in den Chat schreiben. `cancel` — nichts ändern.
- **Items:** Knopf öffnen und Items im eigenen Inventar unten anklicken, sie bleiben bei Ihnen.
- **Rückgängig:** Die Uhr oben nimmt bis zu 30 Änderungen zurück.
- Alles wird sofort gespeichert, `/ibe reload` ist nicht nötig. Es ist nötig, wenn Sie die Datei von Hand ändern.

| | |
|---|---|
| [PvP- und Duell-Arenen](#arenas) | [Duelle um Einsatz](#duels) |
| [Kampfmodus](#combat) | [Kampfgegenstände](#battle) |
| [Kampfgegenstände → Die Falle](#trap) | [Airdrop](#airdrop) |
| [Geheimer Händler → Einstellungen](#trader) | [Geheimer Händler → Waren](#trader-goods) |
| [Wettbewerbe → Wettbewerbe und Zeitplan](#contest) | [Boss → Bosse und Zeitplan](#boss) |
| [Wettbewerbe / Boss → Preise für drei Plätze](#contest-prizes) | [Todestruhe](#deathchest) |
| [Kurier](#courier) | [Saisonpass](#pass) |
| [Wirtschafts-Events](#events) | [Erfolge](#achievements) |
| [Sticker](#stickers) | [Sticker → ein Paket → eigene Sticker](#sticker) |
| [Booster](#boosters) | [Promocodes](#promo) |
| [Bezahlte Ankündigungen](#announce) | [Schmied](#smith) |
| [Getränke → Getränke](#drinks) | [Getränke → Vapes](#vapes) |
| [Persönliches Lager](#storage) | [Casino](#casino) |
| [Casino → Automaten: Symbole](#slots) | [Clans → Grundeinstellungen](#clan-common) |
| [Clans → Geld und Wipe](#clan-money) | [Clans → Rollen](#clan-roles) |
| [Clans → Stufen](#clan-levels) | [Clans → Erfahrung](#clan-xp) |
| [Clans → Aufgaben](#clan-tasks) | [Clans → Clan-Booster](#clan-boosters) |
| [Clans → Tag-Stile](#clan-styles) | [Clans → Basis und Schild](#clan-base) |
| [Clans → Basis-Stufen](#clan-base-levels) | [Clans → Kriege, Punkte, Ruhm](#clan-wars) |
| [Clans → Clan-Kits](#clan-kits) |  |

<a id="arenas"></a>
## PvP- und Duell-Arenen

Datei: `plugins/IBEconomy/pvp/arenas.yml` → `arenas`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | — | `name` |
| **Symbol** | ein Item im eigenen Inventar unten anklicken | `IRON_SWORD` | `icon` |
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Welche Art** | Klick — aus der Liste wählen: `pvp` — PvP-Arena; `duel` — Duell-Arena | `pvp` | `type` |
| **Radius, Blöcke** | von 3 bis 500 | — | `radius` |
| **Unten, Y** | von -64 bis 2000 | — | `min-y` |
| **Oben, Y** | von -64 bis 2000 | — | `max-y` |
| **Wo man erscheint** | Klick — aus der Liste wählen: `random` — An zufälliger Stelle drin; `points` — An markierten Punkten | `random` | `entry` |
| **Erscheinungspunkte** | Klick — Orte auf der Karte | `[]` | `points` |
| **Schutz nach Eintritt, Sekunden** | von 0 bis 600 | `5` | `protect-seconds` |
| **Stillstehen zum Verlassen, Sekunden**<br>0 — sofort raus. Im Kampf nie | von 0 bis 600 | `0` | `leave-seconds` |
| **Items bleiben nach dem Tod**<br>Aus — die Items fallen bei jedem Tod: durch Spieler, Boss, Mobs oder Sturz | an oder aus | `false` | `keep-items` |
| **Level bleiben nach dem Tod** | an oder aus | `true` | `keep-levels` |
| **Kill heilt** | an oder aus | `false` | `heal-on-kill` |
| **Höchstens Spieler** | von 0 bis 1000 | `0` | `max-players` |
| **Eintrittspreis** | Zahl | `0` | `entry-price` |
| **Was erlaubt ist** | öffnen, ein Klick schaltet jedes: `pearl` — Enderperlen; `golden-apple` — Goldene Äpfel; `enchanted-apple` — Verzauberte goldene Äpfel; `potion` — Tränke; `drinks` — Getränke aus /drinks; `totem` — Totems; `shield` — Schilde; `bow` — Bögen und Armbrüste; `crystal` — Kristalle und Anker; `trident` — Dreizacke; `mace` — Streitkolben; `wind-charge` — Windkugeln; `fishing-rod` — Angeln; `battle-items` — Kampfgegenstände; `chorus` — Chorusfrüchte; `elytra` — Elytren; … | — | `allow` |
| **Weitere verbotene Items**<br>Zum Beispiel NETHERITE_* oder FIREWORK_ROCKET | Klick — Zeile für Zeile | `[]` | `forbidden` |
| **Nur durch den Eingang**<br>Niemand geht zu Fuß hinein | an oder aus | `true` | `closed` |
| **Dach des Zauns**<br>Die Kuppel beginnt oben an den Wänden und steigt zur Mitte der Arena. Ein fertiger Zaun wird wenige Sekunden nach dem Klick von selbst umgebaut | Klick — aus der Liste wählen: `flat` — Flach; `dome` — Kuppel | `flat` | `roof` |
| **Höhe der Kuppel**<br>Wie viele Blöcke die Mitte über den Wänden liegt. 0 — nach der Größe der Arena berechnet | von 0 bis 300 | `0` | `dome-height` |
| **Priorität der WorldGuard-Region**<br>Muss höher sein als bei den Regionen ringsum, sonst gelten deren Regeln | von 0 bis 1000 | `15` | `priority` |
| **Belohnung: Geld** | Zahl | `100` | `reward.money` |
| **Währung** | eine Währung aus der Liste wählen | `""` | `reward.currency` |
| **Preis: Items** | öffnen und Items im eigenen Inventar anklicken; Shift + Klick — Anzahl (und Chance) | `[]` | `reward.items` |
| **Befehle**<br>Führt die Konsole aus, %player% ist der Spieler: ibcase givekey %player% common 1 | Klick — Zeile für Zeile | `[]` | `reward.commands` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Wo es läuft**<br>Keine Karte — läuft nirgends | Klick — Karten wählen | `[]` | `maps` |
| **Gleiches Opfer zählt, mal pro Tag**<br>Wie viele Kills desselben Spielers am Tag Geld geben und im Top zählen. 0 — alle | von 0 bis 10000 | `10` | `same-victim-per-day` |
| **Spieler einer IP zählen**<br>Aus — das Töten des eigenen Zweitkontos bringt nichts | an oder aus | `false` | `count-same-ip` |
| **Verbotene Befehle in der Arena**<br>Gehen auch ohne Kampf nicht. Zum Beispiel sethome: sperrt auch /cmi sethome | Klick — Zeile für Zeile | … | `blocked-commands` |
| **Anzeige rechts in der Arena** | an oder aus | `true` | `board.enabled` |
| **Wessen Anzeige** | Klick — aus der Liste wählen: `own` — Vom Plugin; `off` — Keine (TAB zeigt es) | `own` | `board.mode` |
| **Titel der Anzeige** | in den Chat schreiben | `&c&l⚔ {t:ar-b-title} ⚔` | `board.title` |
| **Zeilen der Anzeige**<br>Welche Wörter möglich sind: [im Guide](GUIDE.de.md#arena-board) | Klick — Zeile für Zeile | … | `board.lines` |
| **Titel im Duell** | in den Chat schreiben | `&b&l⚔ {t:ar-b-duel} ⚔` | `board.duel-title` |
| **Zeilen im Duell** | Klick — Zeile für Zeile | … | `board.duel-lines` |

<a id="duels"></a>
## Duelle um Einsatz

Datei: `plugins/IBEconomy/pvp/duels.yml`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Wo es läuft**<br>Keine Karte — läuft nirgends | Klick — Karten wählen | `[]` | `maps` |
| **Währung** | eine Währung aus der Liste wählen | `""` | `currency` |
| **Kleinster Einsatz**<br>Für Duelle um Geld. 0 (ohne Einsatz) geht immer | Zahl | `0` | `min-stake` |
| **Höchster Einsatz** | Zahl | `100000` | `max-stake` |
| **Einsatz zu Beginn**<br>Was im Fenster /duel zuerst steht | Zahl | `0` | `default-stake` |
| **Schritt der Tasten**<br>Um wie viel ein Klick auf „mehr“ oder „weniger“ den Einsatz ändert | Zahl | `500` | `step` |
| **In die Kasse, %** | von 0 bis 100 | `5` | `tax-percent` |
| **Zeit zum Antworten, Sekunden** | von 10 bis 3600 | `60` | `accept-seconds` |
| **Countdown vor dem Kampf, Sekunden** | von 0 bis 600 | `5` | `start-seconds` |
| **Längster Kampf, Minuten**<br>Danach Unentschieden, Einsätze zurück. 0 — ohne Limit, bis zum Sieg | von 0 bis 1000 | `5` | `max-minutes` |
| **Keiner schlägt: Unentschieden nach, Minuten**<br>Damit zwei, die nicht kämpfen, die Arena nicht blockieren. Einsätze gehen zurück. 0 — nicht prüfen | von 0 bis 1000 | `2` | `idle-minutes` |
| **Zurück aus der Arena nach, Sekunden**<br>So lange kann der Sieger die Items des Gegners einsammeln, dann geht es zurück | von 0 bis 600 | `10` | `return-seconds` |
| **Sekunden zum Verlassen vor dem Kampf**<br>Der „Ausgang“-Dorfbewohner oder /arena leave. Beide bekommen den Einsatz zurück. Nach dem ersten Treffer nicht mehr | von 0 bis 600 | `5` | `leave-seconds` |
| **Keine Duell-Arena — in normaler kämpfen**<br>Ist keine Duell-Arena frei, wird in einer PvP-Arena gekämpft | an oder aus | `true` | `on-common-arena` |
| **Fremde greifen nicht ein**<br>In einer PvP-Arena verletzen die zwei Duellanten nur einander. Andere können sie nicht verletzen und sie die anderen nicht | an oder aus | `true` | `protect` |
| **Gleiche Adresse erlauben**<br>Aus — zwei Konten von einer Adresse können sich kein Geld per Duell zuschieben | an oder aus | `false` | `allow-same-ip` |
| **Duelle mit Server-Kits**<br>Eigene Sachen werden verwahrt und kommen zurück | an oder aus | `true` | `modes.kit` |
| **Duelle um Geld**<br>Eigene Ausrüstung, beide behalten das Inventar | an oder aus | `true` | `modes.money` |
| **Duelle um alles**<br>Der Verlierer verliert das ganze Inventar | an oder aus | `true` | `modes.all` |
| **Belohnung für einen Kit-Sieg**<br>Zahlt der Server, 0 — keine | Zahl | `0` | `kit-reward` |
| **Belohnungen am Tag, höchstens** | von 0 bis 10000 | `10` | `kit-reward-per-day` |
| **Mit Kit erlaubte Befehle** | Klick — Zeile für Zeile | `[duel, duels, arena, arenas, msg, m, tell, w, r, reply]` | `kit-commands` |

**Duell-Kits** (`plugins/IBEconomy/pvp/duel-kits.yml`): Zieh die Sachen an und lege sie an ihren Platz: Rüstung, Zweithand, Tränke, Essen. Genau so gibt sie das Duell aus, deine Sachen bleiben bei dir. [GUIDE](GUIDE.de.md#duel-kits)

**Mengen und Sachen mit der Maus.** Öffne die Karte des Kits und klicke auf das Buch mit dem Inhalt. Das Fenster zeigt das Kit nach Plätzen: oben Rüstung und Zweithand, unten die Schnellleiste.

- Klick auf einen Gegenstand: einer mehr. Rechtsklick: einer weniger. Mit Umschalt: um 16. Bei 0 ist er aus dem Kit.
- In einen Platz passen bis zu 99, auch Tränke. Rüstung und Waffen immer einzeln.
- Klick auf etwas in deinem eigenen Inventar unten: eine Kopie kommt ins Kit, deins bleibt bei dir.

<a id="combat"></a>
## Kampfmodus

Datei: `plugins/IBEconomy/pvp/combat.yml`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Wo es läuft**<br>Keine Karte — läuft nirgends | Klick — Karten wählen | `[]` | `maps` |
| **Kampf dauert, Sekunden** | von 1 bis 600 | `15` | `seconds` |
| **Keine Befehle im Kampf** | an oder aus | `true` | `block-commands` |
| **Erlaubte Befehle** | Klick — Zeile für Zeile | … | `allowed-commands` |
| **Kein Fliegen im Kampf** | an oder aus | `true` | `no-flight` |
| **Keine Elytren im Kampf** | an oder aus | `false` | `no-elytra` |
| **Zeit über der Leiste** | an oder aus | `true` | `action-bar` |
| **Leben des Gegners nach einem Treffer** | an oder aus | `true` | `health-bar` |
| **Wie lange anzeigen, Sekunden** | von 1 bis 30 | `2` | `hit-seconds` |
| **Leben des Gegners als Leiste oben** | an oder aus | `false` | `top-bar` |
| **Spiel verlassen heißt Tod** | an oder aus | `true` | `quit-is-death` |
| **Tod durch Spieler: Sachen fallen immer**<br>Auch wenn die Welt das Inventar behält (keepInventory). Gilt nicht für Arenen und Duelle: eigene Regeln | an oder aus | `false` | `always-drop` |
| **Eigene Kill-Nachrichten** | an oder aus | `true` | `kill-messages` |
| **Kill-Texte**<br>%killer%, %victim%, %weapon%, %health% | Klick — Zeile für Zeile | `[{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | `messages` |
| **Neulingsschutz, Minuten** | von 0 bis 100000 | `30` | `newbie-minutes` |
| **Pause verzauberter Apfel, Sekunden** | von 0 bis 3600 | `20` | `cooldowns.enchanted-apple` |
| **Pause goldener Apfel, Sekunden** | von 0 bis 3600 | `0` | `cooldowns.golden-apple` |
| **Pause nur im Kampf und in Arenen** | an oder aus | `true` | `cooldowns.only-in-combat` |
| **Pause auch im Kampf gegen einen Boss** | an oder aus | `false` | `cooldowns.at-boss` |
| **Rezept des verzauberten Apfels**<br>Ein Apfel und 8 Goldblöcke drumherum | an oder aus | `false` | `enchanted-apple-recipe` |
| **Spieler schalten PvP aus: /pvpmode**<br>Braucht auch das Recht ibeconomy.pvp.toggle | an oder aus | `false` | `toggle.enabled` |
| **Erneut umschalten nach, Minuten** | von 0 bis 100000 | `30` | `toggle.cooldown-minutes` |

<a id="powerblocks"></a>
## Verbesserte Blöcke

Datei: `plugins/IBEconomy/game/power-blocks.yml` → `blocks`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:pb-super-furnace}` | `name` |
| **Der Block** | ein Item im eigenen Inventar unten anklicken | `FURNACE` | `item` |
| **Wievielmal schneller** | von 1 bis 100 | `3` | `speed` |
| **Wievielmal mehr** | von 1 bis 16 | `2` | `luck` |
| **Brennstoff reicht länger, mal** | von 1 bis 100 | `3` | `fuel` |
| **Radius, Chunks** | von 0 bis 8 | `4` | `radius` |
| **Läuft nach dem Klick, Stunden** | von 1 bis 100000 | `24` | `hours` |
| **Chunk-Lader pro Spieler** | von 0 bis 1000 | `2` | `loaders.per-player` |
| **Chunk-Lader auf dem Server** | von 0 bis 10000 | `20` | `loaders.per-server` |
| **Was Glück nicht vermehrt** | Klick — Zeile für Zeile | `[WET_SPONGE]` | `no-luck` |

[GUIDE](GUIDE.de.md#power-blocks)

<a id="battle"></a>
## Kampfgegenstände

Datei: `plugins/IBEconomy/pvp/battle-items.yml` → `items`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `disorientation`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:bi-disorientation}` | `name` |
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Das Item in der Hand** | ein Item im eigenen Inventar unten anklicken | `ENDER_EYE` | `item` |
| **Leuchtet** | an oder aus | `true` | `glow` |
| **Wieder nutzbar nach, Sekunden** | von 0 bis 100000 | `45` | `cooldown-seconds` |
| **Radius, Blöcke** | von 1 bis 50 | `10` | `radius` |
| **Effekte** | öffnen: Effekte, Stufen und Sekunden wählen | `[blindness;1;5, nausea;1;8, weakness;1;5]` | `effects` |
| **Brennen, Sekunden** | von 1 bis 60 | — | `fire-seconds` |
| **Eingefroren, Sekunden** | von 1 bis 30 | — | `freeze-seconds` |
| **Schaden** | von -20 bis 100 | — | `stats.attack_damage` |
| **Leben, 2 = ein Herz** | von -19 bis 200 | — | `stats.max_health` |
| **Rüstung** | von -30 bis 30 | — | `stats.armor` |
| **Rüstungshärte** | von -20 bis 20 | — | `stats.armor_toughness` |
| **Tempo, %** | von -90 bis 300 | — | `stats.movement_speed` |
| **Angriffstempo, %** | von -90 bis 300 | — | `stats.attack_speed` |
| **Kann hergestellt werden** | an oder aus | `true` | `recipe.enabled` |
| **Wie viele herauskommen** | von 1 bis 64 | `1` | `recipe.amount` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Wo es läuft**<br>Keine Karte — läuft nirgends | Klick — Karten wählen | `[]` | `maps` |
| **Wo Kämpfe verboten sind**<br>An — auch am Spawn mit pvp: deny. In Privaten der Spieler geht es immer | an oder aus | `false` | `in-safe-zones` |
| **Verkauf nur in der Auktion**<br>An — nicht in Schildershops und nicht über Aufträge. Der Ankäufer nimmt sie nie | an oder aus | `true` | `auction-only` |

<a id="trap"></a>
## Kampfgegenstände → Die Falle

Datei: `plugins/IBEconomy/pvp/trap.yml`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Wie viele Sekunden sie steht** | von 1 bis 600 | `10` | `seconds` |
| **Wieder nutzbar nach, Sekunden** | von 0 bis 100000 | `30` | `cooldown-seconds` |
| **Kantenlänge, Blöcke**<br>5 — innen 3×3, 7 — innen 5×5 | von 3 bis 11 | `5` | `size` |
| **Block des Würfels** | ein Item im eigenen Inventar unten anklicken | `OBSIDIAN` | `block` |
| **Das Item in der Hand** | ein Item im eigenen Inventar unten anklicken | `NETHERITE_SCRAP` | `item` |
| **Name** | in den Chat schreiben | `{t:tp-name}` | `name` |
| **Leuchtet** | an oder aus | `true` | `glow` |
| **Kann hergestellt werden** | an oder aus | `true` | `recipe.enabled` |
| **Wie viele herauskommen** | von 1 bis 64 | `1` | `recipe.amount` |

<a id="airdrop"></a>
## Airdrop

Datei: `plugins/IBEconomy/events/airdrop.yml` → `list`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `common`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:adn-common}` | `name` |
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Block der Kiste** | ein Item im eigenen Inventar unten anklicken | `CHEST` | `block` |
| **Wie oft es kommt**<br>Mehr als andere — öfter | von 0 bis 10000 | `40` | `weight` |
| **Verschiedene Items, mindestens** | von 1 bis 27 | `5` | `min-items` |
| **Höchstens Items** | von 1 bis 27 | `9` | `max-items` |
| **Was drin ist**<br>Items mit eigener Chance | öffnen und Items im eigenen Inventar anklicken; Shift + Klick — Anzahl (und Chance) | … | `items` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Wo es läuft**<br>Keine Karte — läuft nirgends | Klick — Karten wählen | `[]` | `maps` |
| **Nach Zeitplan**<br>Aus — nur mit „Jetzt starten“ | an oder aus | `true` | `schedule` |
| **Alle … Minuten** | von 1 bis 100000 | `120` | `every-minutes` |
| **Plus zufällig, Minuten**<br>Alle 90 und plus 30 — das nächste kommt in 90–120 Minuten | von 0 bis 100000 | `30` | `spread-minutes` |
| **Spieler auf der Karte, mindestens** | von 1 bis 1000 | `2` | `min-players` |
| **Tage**<br>Nichts gewählt — jeden Tag | öffnen, ein Klick schaltet jedes: `MON` — Montag; `TUE` — Dienstag; `WED` — Mittwoch; `THU` — Donnerstag; `FRI` — Freitag; `SAT` — Samstag; `SUN` — Sonntag | `[]` | `days` |
| **Beginn**<br>Serverzeit: 18:00 | in den Chat schreiben | `00:00` | `from` |
| **Ende**<br>Serverzeit: 22:00 | in den Chat schreiben | `23:59` | `to` |
| **In welcher Welt (optional)**<br>Keine — die normale Welt der Karte, nicht der Hub | Klick — Karten wählen | `[]` | `worlds` |
| **Nicht näher als, Blöcke**<br>Vom Spawn der Welt | von 0 bis 1000000 | `100` | `min-distance` |
| **Nicht weiter als, Blöcke** | von 1 bis 1000000 | `1500` | `max-distance` |
| **Öffnet nach, Sekunden**<br>Vorher lässt sie sich nicht öffnen, der Countdown steht darüber | von 0 bis 100000 | `300` | `open-after-seconds` |
| **Bleibt, Minuten** | von 1 bis 10000 | `10` | `stay-minutes` |
| **Koordinaten nennen** | an oder aus | `true` | `tell-place` |
| **Strahl darüber** | an oder aus | `true` | `beam` |
| **Kompass oben am Bildschirm**<br>Pfeil und Entfernung zum Ort für die Spieler der Karte | an oder aus | `false` | `compass` |
| **Farbe der Leiste** | Klick — aus der Liste wählen: `PINK` — Rosa; `BLUE` — Blau; `RED` — Rot; `GREEN` — Grün; `YELLOW` — Gelb; `PURPLE` — Violett; `WHITE` — Weiß | `YELLOW` | `bar-color` |
| **Teleport-Knopf für Admins**<br>Admins sehen im Chat den Knopf zum Teleportieren, Spieler nicht | an oder aus | `true` | `admin-teleport` |
| **Spieler rufen ihn für Geld**<br>Der Knopf ist in /mapevents: Ein Spieler zahlt, und ein Airdrop fällt auf seiner Karte | an oder aus | `false` | `call.enabled` |
| **Preis des Rufs** | Zahl | `100` | `call.price` |
| **Währung des Rufs** | eine Währung aus der Liste wählen | `rubies` | `call.currency` |
| **Pause zwischen Rufen, Minuten** | Zahl | `60` | `call.cooldown-minutes` |

<a id="trader"></a>
## Geheimer Händler → Einstellungen

Datei: `plugins/IBEconomy/events/secret-trader.yml`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Wo es läuft**<br>Keine Karte — läuft nirgends | Klick — Karten wählen | `[]` | `maps` |
| **Nach Zeitplan**<br>Aus — nur mit „Jetzt starten“ | an oder aus | `true` | `schedule` |
| **Alle … Minuten** | von 1 bis 100000 | `180` | `every-minutes` |
| **Plus zufällig, Minuten**<br>Alle 90 und plus 30 — das nächste kommt in 90–120 Minuten | von 0 bis 100000 | `60` | `spread-minutes` |
| **Spieler auf der Karte, mindestens** | von 1 bis 1000 | `1` | `min-players` |
| **Tage**<br>Nichts gewählt — jeden Tag | öffnen, ein Klick schaltet jedes: `MON` — Montag; `TUE` — Dienstag; `WED` — Mittwoch; `THU` — Donnerstag; `FRI` — Freitag; `SAT` — Samstag; `SUN` — Sonntag | `[]` | `days` |
| **Beginn**<br>Serverzeit: 18:00 | in den Chat schreiben | `00:00` | `from` |
| **Ende**<br>Serverzeit: 22:00 | in den Chat schreiben | `23:59` | `to` |
| **In welcher Welt (optional)**<br>Keine — die normale Welt der Karte, nicht der Hub | Klick — Karten wählen | `[]` | `worlds` |
| **Name über dem Kopf** | in den Chat schreiben | `{t:sc-name}` | `name` |
| **Wo** | Klick — aus der Liste wählen: `random` — An zufälligem Ort; `spots` — An markierten Orten | `random` | `place` |
| **Markierte Orte** | Klick — Orte auf der Karte | `[]` | `spots` |
| **Nicht näher als, Blöcke**<br>Vom Spawn der Welt | von 0 bis 1000000 | `50` | `min-distance` |
| **Nicht weiter als, Blöcke** | von 1 bis 1000000 | `800` | `max-distance` |
| **Was der Chat sagt** | Klick — aus der Liste wählen: `exact` — Genaue Koordinaten; `area` — Ungefähr wo; `none` — Selbst suchen | `area` | `hint` |
| **Kompass oben am Bildschirm**<br>Pfeil und Entfernung zum Ort für die Spieler der Karte | an oder aus | `false` | `compass` |
| **Farbe der Leiste** | Klick — aus der Liste wählen: `PINK` — Rosa; `BLUE` — Blau; `RED` — Rot; `GREEN` — Grün; `YELLOW` — Gelb; `PURPLE` — Violett; `WHITE` — Weiß | `PURPLE` | `bar-color` |
| **Teleport-Knopf für Admins**<br>Admins sehen im Chat den Knopf zum Teleportieren, Spieler nicht | an oder aus | `true` | `admin-teleport` |
| **Bleibt, Minuten** | von 1 bis 10000 | `15` | `stay-minutes` |
| **Waren dabei**<br>So viele zufällige Waren aus der Liste bringt er jedes Mal mit | von 1 bis 21 | `5` | `goods-count` |
| **Kleidung** | Klick — aus der Liste wählen: `CARTOGRAPHER` — Kartograf; `CLERIC` — Geistlicher; `LIBRARIAN` — Bibliothekar; `WEAPONSMITH` — Waffenschmied; `ARMORER` — Rüstungsschmied; `BUTCHER` — Metzger; `FARMER` — Bauer; `FISHERMAN` — Fischer; `FLETCHER` — Pfeilmacher; `LEATHERWORKER` — Gerber; `MASON` — Maurer; `SHEPHERD` — Schäfer; `TOOLSMITH` — Werkzeugschmied; `NITWIT` — Nichtsnutz | `CARTOGRAPHER` | `profession` |

<a id="trader-goods"></a>
## Geheimer Händler → Waren

Datei: `plugins/IBEconomy/events/secret-trader.yml` → `goods`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

Beim Eintrag aus der Datei, zum Beispiel `totem`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Item** | ein Item im eigenen Inventar unten anklicken | `TOTEM_OF_UNDYING` | `item` |
| **Preis** | Zahl | `15000` | `price` |
| **Währung** | eine Währung aus der Liste wählen | `""` | `currency` |
| **Vorrat** | von 1 bis 10000 | `3` | `stock` |
| **Pro Spieler, 0 — unbegrenzt** | von 0 bis 10000 | `1` | `per-player` |
| **Wie oft es kommt**<br>Mehr als andere — öfter | von 0 bis 10000 | `10` | `weight` |
| **Aktiv** | an oder aus | `true` | `enabled` |

<a id="contest"></a>
## Wettbewerbe → Wettbewerbe und Zeitplan

Datei: `plugins/IBEconomy/events/contests.yml` → `list`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `fishing`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:ctn-fishing}` | `name` |
| **Was zählt** | Klick — aus der Liste wählen: `fish` — Fisch; `ore` — Erz; `wood` — Holz; `mobs`; `harvest` — Reife Ernte | `fish` | `type` |
| **Minuten** | von 1 bis 10000 | `10` | `minutes` |
| **Aktiv** | an oder aus | `true` | `enabled` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Wo es läuft**<br>Keine Karte — läuft nirgends | Klick — Karten wählen | `[]` | `maps` |
| **Nach Zeitplan**<br>Aus — nur mit „Jetzt starten“ | an oder aus | `true` | `schedule` |
| **Alle … Minuten** | von 1 bis 100000 | `90` | `every-minutes` |
| **Plus zufällig, Minuten**<br>Alle 90 und plus 30 — das nächste kommt in 90–120 Minuten | von 0 bis 100000 | `20` | `spread-minutes` |
| **Spieler auf der Karte, mindestens** | von 1 bis 1000 | `2` | `min-players` |
| **Tage**<br>Nichts gewählt — jeden Tag | öffnen, ein Klick schaltet jedes: `MON` — Montag; `TUE` — Dienstag; `WED` — Mittwoch; `THU` — Donnerstag; `FRI` — Freitag; `SAT` — Samstag; `SUN` — Sonntag | `[]` | `days` |
| **Beginn**<br>Serverzeit: 18:00 | in den Chat schreiben | `00:00` | `from` |
| **Ende**<br>Serverzeit: 22:00 | in den Chat schreiben | `23:59` | `to` |
| **In welcher Welt (optional)**<br>Keine — in allen Welten der Karte | Klick — Karten wählen | `[]` | `worlds` |
| **Leiste oben**<br>Leben oder Punktestand oben am Bildschirm | an oder aus | `false` | `boss-bar` |
| **Farbe der Leiste** | Klick — aus der Liste wählen: `PINK` — Rosa; `BLUE` — Blau; `RED` — Rot; `GREEN` — Grün; `YELLOW` — Gelb; `PURPLE` — Violett; `WHITE` — Weiß | `YELLOW` | `bar-color` |
| **Punkte für einen Preis, mindestens**<br>Wer weniger Punkte hat, bekommt selbst auf Platz 1 keinen Preis | von 1 bis 100000 | `1` | `min-score` |

<a id="boss"></a>
## Boss → Bosse und Zeitplan

Datei: `plugins/IBEconomy/events/boss.yml` → `list`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `wither-king`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:bon-wither-king}` | `name` |
| **Farbe des Namens**<br>Nichts gewählt — wie im Namen selbst | Klick — aus der Liste wählen | — | `color` |
| **Symbol** | ein Item im eigenen Inventar unten anklicken | `WITHER_SKELETON_SKULL` | `icon` |
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Stufe**<br>Zu sehen im Namen und in der Leistenfarbe. Die Stärke wird getrennt eingestellt | Klick — aus der Liste wählen: `common` — Gewöhnlich; `rare` — Selten; `epic` — Episch; `legendary` — Legendär; `mythic` — Mythisch | `mythic` | `tier` |
| **Chance zu erscheinen**<br>Jedes Mal erscheint ein zufälliger Boss. Doppelte Zahl — doppelt so oft, 0 — nur mit dem Knopf „Jetzt starten“ | von 0 bis 1000 | `10` | `chance` |
| **Welcher Mob** | Klick — aus der Liste wählen: `ZOMBIE`; `HUSK` — Wüstenzombie; `SKELETON` — Skelett; `STRAY` — Eiswanderer; `WITHER_SKELETON` — Witherskelett; `PIGLIN_BRUTE` — Piglin-Barbar; `VINDICATOR` — Diener; `IRON_GOLEM` — Eisengolem; `RAVAGER` — Verwüster; `BLAZE` — Lohe; `SPIDER` — Spinne; `ZOGLIN`; `WARDEN` — Wärter | `WITHER_SKELETON` | `mob` |
| **Leben** | von 1 bis 1000000 | `2000` | `health` |
| **Schaden pro Treffer** | von 0 bis 1000 | `40` | `damage` |
| **Tempo, Zombie: 0.23** | von 0.05 bis 1 | `0.28` | `speed` |
| **Größe, 1 — normal** | von 0.3 bis 8 | `2` | `size` |
| **Leuchtet** | an oder aus | `true` | `glow` |
| **Minuten** | von 1 bis 10000 | `12` | `minutes` |
| **Geld für alle, nach Schaden**<br>Der gemeinsame Topf. Halber Schaden — halbes Geld. Platzpreise kommen dazu | Zahl | `40000` | `money` |
| **Währung** | eine Währung aus der Liste wählen | `""` | `currency` |
| **Fähigkeiten** | öffnen, ein Klick schaltet jedes: `lightning` — Blitze; `shockwave` — Schleudert weg; `pull` — Zieht heran; `fire` — Setzt in Brand; `poison` — Gift; `minions` — Ruft Helfer; `rage` — Raserei am Ende; `leap` — Springt und schlägt auf; `dash` — Stürmt auf einen Spieler; `freeze` — Friert ein, 3 s; `blind` — Blendet, 4 s; `heal` — Heilt sich um 5%; `shield` — Schild, 4 s; `fireballs` — Feuerbälle; `blink` — Taucht hinter dir auf | `[lightning, shockwave, fireballs, blink, shield, heal, minions, rage]` | `abilities` |
| **Fähigkeit alle, Sekunden**<br>Je kleiner die Zahl, desto öfter ein Trick | von 3 bis 600 | `8` | `ability-seconds` |
| **Helfer: welcher Mob** | Klick — aus der Liste wählen: `ZOMBIE`; `HUSK` — Wüstenzombie; `SKELETON` — Skelett; `STRAY` — Eiswanderer; `WITHER_SKELETON` — Witherskelett; `PIGLIN_BRUTE` — Piglin-Barbar; `VINDICATOR` — Diener; `IRON_GOLEM` — Eisengolem; `RAVAGER` — Verwüster; `BLAZE` — Lohe; `SPIDER` — Spinne; `ZOGLIN`; `WARDEN` — Wärter | `SKELETON` | `minions.mob` |
| **Helfer: wie viele** | von 0 bis 20 | `3` | `minions.count` |
| **Was in der Hand ist**<br>Nur das Aussehen, der Schaden bleibt | Klick — aus der Liste wählen: `AIR`, `IRON_SWORD`, `IRON_AXE`, `MACE`… | `AIR` | `weapon` |
| **Preise für drei Plätze**<br>[GUIDE](GUIDE.de.md#boss-prizes) | öffnen | — | `prizes` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Welche Arenen**<br>Der Boss kommt nur in PvP-Arenen, egal auf welcher Map. Keine markiert — nirgends | Klick — Karten wählen | `[all]` | `arenas` |
| **Bei mehreren Arenen** | Klick — aus der Liste wählen: `all` — In allen gleichzeitig; `random` — In einer, zufällig | `all` | `start-on` |
| **Nach Zeitplan**<br>Aus — nur mit „Jetzt starten“ | an oder aus | `true` | `schedule` |
| **Alle … Minuten** | von 1 bis 100000 | `240` | `every-minutes` |
| **Plus zufällig, Minuten**<br>Alle 90 und plus 30 — das nächste kommt in 90–120 Minuten | von 0 bis 100000 | `60` | `spread-minutes` |
| **Spieler online, mindestens**<br>0 — auch auf leerem Server | von 0 bis 1000 | `0` | `min-players` |
| **Tage**<br>Nichts gewählt — jeden Tag | öffnen, ein Klick schaltet jedes: `MON` — Montag; `TUE` — Dienstag; `WED` — Mittwoch; `THU` — Donnerstag; `FRI` — Freitag; `SAT` — Samstag; `SUN` — Sonntag | `[]` | `days` |
| **Beginn**<br>Serverzeit: 18:00 | in den Chat schreiben | `00:00` | `from` |
| **Ende**<br>Serverzeit: 22:00 | in den Chat schreiben | `23:59` | `to` |
| **Spieler schlagen sich währenddessen nicht** | an oder aus | `false` | `no-pvp` |
| **Leiste oben**<br>Leben oder Punktestand oben am Bildschirm | an oder aus | `true` | `boss-bar` |
| **Farbe der Leiste** | Klick — aus der Liste wählen: `PINK` — Rosa; `BLUE` — Blau; `RED` — Rot; `GREEN` — Grün; `YELLOW` — Gelb; `PURPLE` — Violett; `WHITE` — Weiß | `PURPLE` | `bar-color` |
| **Schaden für Belohnung, mindestens, %**<br>Wer weniger Schaden gemacht hat, bekommt weder Anteil noch Preis | von 0 bis 100 | `1` | `min-damage-percent` |

<a id="contest-prizes"></a>
## Wettbewerbe / Boss → Preise für drei Plätze

Datei: `plugins/IBEconomy/events/contests.yml` → `prizes`

Beim Boss dieselben Knöpfe, die Datei ist `plugins/IBEconomy/events/boss.yml` → `list.<id>.prizes`. [So funktioniert es, Beispiele](GUIDE.de.md#boss-prizes), [Wörter für Befehle](GUIDE.de.md#command-words).

Beim Eintrag aus der Datei, zum Beispiel `1`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Belohnung: Geld** | Zahl | `5000` | `money` |
| **Währung** | eine Währung aus der Liste wählen | `""` | `currency` |
| **Preis: Items** | öffnen und Items im eigenen Inventar anklicken; Shift + Klick — Anzahl (und Chance) | `[]` | `items` |
| **Befehle**<br>Führt die Konsole aus, %player% ist der Spieler: ibcase givekey %player% common 1 | Klick — Zeile für Zeile | `[]` | `commands` |
| **Name des Preises**<br>Wenn der Preis ein Befehl ist: {key:rare} | in den Chat schreiben | — | `text` |

<a id="deathchest"></a>
## Todestruhe

Datei: `plugins/IBEconomy/events/death-chest.yml` → `list`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `death`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:dcn-death}` | `name` |
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Block der Kiste** | ein Item im eigenen Inventar unten anklicken | `CHEST` | `block` |
| **Wie oft es kommt**<br>Mehr als andere — öfter | von 0 bis 10000 | `10` | `weight` |
| **Verschiedene Items, mindestens** | von 1 bis 27 | `6` | `min-items` |
| **Höchstens Items** | von 1 bis 27 | `10` | `max-items` |
| **Was drin ist**<br>Items mit eigener Chance | öffnen und Items im eigenen Inventar anklicken; Shift + Klick — Anzahl (und Chance) | … | `items` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Welche Arenen**<br>Die Truhe erscheint nur in PvP-Arenen. Keine markiert — nirgends | Klick — Karten wählen | `[all]` | `arenas` |
| **Bei mehreren Arenen** | Klick — aus der Liste wählen: `all` — In allen gleichzeitig; `random` — In einer, zufällig | `random` | `start-on` |
| **Nach Zeitplan**<br>Aus — nur mit „Jetzt starten“ | an oder aus | `true` | `schedule` |
| **Alle … Minuten** | von 1 bis 100000 | `180` | `every-minutes` |
| **Plus zufällig, Minuten**<br>Alle 90 und plus 30 — das nächste kommt in 90–120 Minuten | von 0 bis 100000 | `30` | `spread-minutes` |
| **Spieler online, mindestens**<br>0 — auch auf leerem Server | von 0 bis 1000 | `2` | `min-players` |
| **Tage**<br>Nichts gewählt — jeden Tag | öffnen, ein Klick schaltet jedes: `MON` — Montag; `TUE` — Dienstag; `WED` — Mittwoch; `THU` — Donnerstag; `FRI` — Freitag; `SAT` — Samstag; `SUN` — Sonntag | `[]` | `days` |
| **Beginn**<br>Serverzeit: 18:00 | in den Chat schreiben | `00:00` | `from` |
| **Ende**<br>Serverzeit: 22:00 | in den Chat schreiben | `23:59` | `to` |
| **Öffnet nach, Sekunden**<br>Vorher lässt sie sich nicht öffnen, der Countdown steht darüber | von 0 bis 100000 | `120` | `open-after-seconds` |
| **Bleibt, Minuten** | von 1 bis 10000 | `5` | `stay-minutes` |
| **Strahl darüber** | an oder aus | `true` | `beam` |

<a id="courier"></a>
## Kurier

Datei: `plugins/IBEconomy/events/courier.yml`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Wo es läuft**<br>Keine Karte — läuft nirgends | Klick — Karten wählen | `[]` | `maps` |
| **In welcher Welt (optional)**<br>Wo der Empfänger erscheint. Keine — das Plugin wählt selbst | Klick — Karten wählen | `[]` | `worlds` |
| **Währung** | eine Währung aus der Liste wählen | `""` | `currency` |
| **Grundlohn** | Zahl | `100` | `pay.base` |
| **Plus pro 100 Blöcke** | Zahl | `200` | `pay.per-100-blocks` |
| **Höchstens, 0 — unbegrenzt** | Zahl | `5000` | `pay.max` |
| **Nicht näher als, Blöcke**<br>Vom Spieler, der das Paket genommen hat | von 1 bis 1000000 | `150` | `min-distance` |
| **Nicht weiter als, Blöcke** | von 1 bis 1000000 | `600` | `max-distance` |
| **Grundzeit, Sekunden** | von 0 bis 100000 | `60` | `time.base-seconds` |
| **Plus Sekunden pro 100 Blöcke** | von 0 bis 100000 | `30` | `time.seconds-per-100-blocks` |
| **Pakete pro Tag, 0 — unbegrenzt** | von 0 bis 100000 | `5` | `per-day` |
| **Teleport verliert es** | an oder aus | `true` | `lose-on-teleport` |
| **Tod verliert es** | an oder aus | `true` | `lose-on-death` |
| **Kompass oben am Bildschirm**<br>Pfeil und Entfernung zum Ort für die Spieler der Karte | an oder aus | `true` | `compass` |
| **Farbe der Leiste** | Klick — aus der Liste wählen: `PINK` — Rosa; `BLUE` — Blau; `RED` — Rot; `GREEN` — Grün; `YELLOW` — Gelb; `PURPLE` — Violett; `WHITE` — Weiß | `GREEN` | `bar-color` |
| **Teleport-Knopf für Admins**<br>Admins sehen im Chat den Knopf zum Teleportieren, Spieler nicht | an oder aus | `true` | `admin-teleport` |

<a id="pass"></a>
## Saisonpass

Datei: `plugins/IBEconomy/game/pass.yml` → `pass.levels`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `1`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Für alle: Geld** | Zahl | `200` | `free.money` |
| **Für alle: Währung** | eine Währung aus der Liste wählen | — | `free.currency` |
| **Für alle: Items** | öffnen und Items im eigenen Inventar anklicken; Shift + Klick — Anzahl (und Chance) | — | `free.items` |
| **Für alle: Befehle** | Klick — Zeile für Zeile | — | `free.commands` |
| **Für alle: Text im Menü** | in den Chat schreiben | — | `free.text` |
| **Premium: Geld** | Zahl | `10` | `premium.money` |
| **Premium: Währung** | eine Währung aus der Liste wählen | `rubies` | `premium.currency` |
| **Premium: Items** | öffnen und Items im eigenen Inventar anklicken; Shift + Klick — Anzahl (und Chance) | — | `premium.items` |
| **Premium: Befehle** | Klick — Zeile für Zeile | — | `premium.commands` |
| **Premium: Text im Menü** | in den Chat schreiben | — | `premium.text` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Einer oder je Karte** | Klick — aus der Liste wählen: `per-map` — jede Karte eigener; `server` — einer für den Server | `per-map` | `mode` |
| **Karten**<br>Gruppen aus world-groups oder Welten. Leer — auf allen Karten | Klick — Karten wählen | `[]` | `maps` |
| **Nicht auf diesen Karten** | Klick — Karten wählen | `[hub]` | `disabled-maps` |
| **Neue Saison** | Klick — aus der Liste wählen: `monthly` — jeden Monat; `weekly` — jede Woche; `never` — nie | `monthly` | `reset` |
| **EP je Stufe** | von 1 bis 1000000 | `100` | `xp-per-level` |
| **Recht für Premium**<br>Wer es hat, bekommt Premium-Preise: group.vip | in den Chat schreiben | `group.vip` | `premium-permission` |
| **Name des Premium** | in den Chat schreiben | `VIP` | `premium-name` |

<a id="events"></a>
## Wirtschafts-Events

Datei: `plugins/IBEconomy/economy/economy-events.yml` → `economy-events.list`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `double-weekend`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:ev-name-weekend}` | `name` |
| **Aktiv** | an oder aus | `false` | `enabled` |
| **Tage**<br>Nichts gewählt — jeden Tag | öffnen, ein Klick schaltet jedes: `MON` — Montag; `TUE` — Dienstag; `WED` — Mittwoch; `THU` — Donnerstag; `FRI` — Freitag; `SAT` — Samstag; `SUN` — Sonntag | `[SAT, SUN]` | `days` |
| **Beginn**<br>Serverzeit: 18:00 | in den Chat schreiben | `00:00` | `from` |
| **Ende**<br>Serverzeit: 22:00 | in den Chat schreiben | `23:59` | `to` |
| **Geld für Mobs und Erz ×** | Zahl | `2` | `earnings-multiplier` |
| **Verkaufspreise ×** | Zahl | — | `sell-multiplier` |
| **Pass-EP für Aufgaben ×** | Zahl | `2` | `quest-xp-multiplier` |
| **Rabatt im Spendenshop, %** | von 0 bis 100 | — | `shop-discount` |
| **Casino nimmt weniger, %** | von 0 bis 100 | — | `casino-edge-minus` |
| **Karten**<br>Gruppen aus world-groups oder Welten. Leer — auf allen Karten | Klick — Karten wählen | `[]` | `maps` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Im Chat melden** | an oder aus | `true` | `announce` |

<a id="achievements"></a>
## Erfolge

Datei: `plugins/IBEconomy/game/achievements.yml` → `achievements`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

Beim Eintrag aus der Datei, zum Beispiel `first-money`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:ach-first-money}` | `name` |
| **Symbol** | ein Item im eigenen Inventar unten anklicken | `GOLD_NUGGET` | `icon` |
| **Was zu tun ist** | Klick — aus der Liste wählen: `earn-money` — Geld verdienen; `sell-items` — Items verkaufen; `sell-money` — Durch Verkauf verdienen; `mine` — Erz abbauen; `kill` — Mobs töten; `quest` — Aufgaben erfüllen; `case-open` — Eine Kiste öffnen; `auction-sell` — In der Auktion verkaufen; `auction-buy` — In der Auktion kaufen; `daily-streak` — Tage /daily in Folge; `collection` — Sammlungen abschließen; `contract` — An Verträgen teilnehmen; `arena-kill` — Spieler in der PvP-Arena besiegen; `duel-win` — Duelle gewinnen; `airdrop` — Airdrops leeren; `contest` — Preisplatz in Wettbewerben; … | `earn-money` | `type` |
| **Wie viele**<br>Im Namen ist {target} diese Zahl | Zahl | `1000` | `target` |
| **Nur das**<br>Block, Mob oder Kiste: DIAMOND, ZOMBIE, common. Leer — alles zählt | in den Chat schreiben | — | `filter` |
| **Titel**<br>Der Spieler legt ihn im Menü an. Zeigt %ibeco_title%. Leer — keiner | in den Chat schreiben | — | `title` |
| **Karten**<br>Gruppen aus world-groups oder Welten. Leer — auf allen Karten | Klick — Karten wählen | — | `maps` |
| **Belohnung: Geld** | Zahl | `100` | `reward.money` |
| **Währung** | eine Währung aus der Liste wählen | — | `reward.currency` |
| **Preis: Items** | öffnen und Items im eigenen Inventar anklicken; Shift + Klick — Anzahl (und Chance) | — | `reward.items` |
| **Befehle**<br>Führt die Konsole aus, %player% ist der Spieler: ibcase givekey %player% common 1 | Klick — Zeile für Zeile | — | `reward.commands` |
| **Name des Preises**<br>Wenn der Preis ein Befehl ist: {key:rare} | in den Chat schreiben | — | `reward.text` |

<a id="stickers"></a>
## Sticker

Datei: `plugins/IBEconomy/game/stickers.yml` → `packs`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `heroes`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:stp-heroes}` | `name` |
| **Farbe** | eine von 16 Farben oder eine eigene | `&b` | `color` |
| **Symbol** | ein Item im eigenen Inventar unten anklicken | `SHIELD` | `icon` |
| **Preis** | Zahl | `80` | `price` |
| **Währung** | eine Währung aus der Liste wählen | `rubies` | `currency` |
| **Aktiv** | an oder aus | `true` | `enabled` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Nicht auf diesen Karten** | Klick — Karten wählen | `[]` | `disabled-maps` |
| **Aussehen nach dem Namen**<br>%sticker% — der Sticker | in den Chat schreiben | ` %sticker%` | `format` |
| **Farbe: gewöhnlich** | eine von 16 Farben oder eine eigene | `&7` | `rarities.common` |
| **Farbe: ungewöhnlich** | eine von 16 Farben oder eine eigene | `&b` | `rarities.uncommon` |
| **Farbe: selten** | eine von 16 Farben oder eine eigene | `&a` | `rarities.rare` |
| **Farbe: episch** | eine von 16 Farben oder eine eigene | `&e` | `rarities.epic` |
| **Farbe: legendär** | eine von 16 Farben oder eine eigene | `&6` | `rarities.legendary` |

<a id="sticker"></a>
## Sticker → ein Paket → eigene Sticker

Datei: `plugins/IBEconomy/game/stickers.yml` → `packs.heroes.own`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | — | `name` |
| **Farbe** | eine von 16 Farben oder eine eigene | — | `color` |
| **Aktiv** | an oder aus | `true` | `enabled` |

<a id="boosters"></a>
## Booster

Datei: `plugins/IBEconomy/game/boosters.yml` → `boosters.list`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `x1_5`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:booster-name-x1_5}` | `name` |
| **Symbol** | ein Item im eigenen Inventar unten anklicken | `LIME_DYE` | `icon` |
| **Geld ×** | von 1 bis 100 | `1.5` | `multiplier` |
| **Minuten** | von 1 bis 100000 | `30` | `minutes` |
| **Preis** | Zahl | `5000` | `price` |
| **Währung** | eine Währung aus der Liste wählen | `""` | `currency` |
| **Für die ganze Karte** | an oder aus | `false` | `global` |
| **Recht**<br>Sichtbar nur für alle, die es haben. ! davor — nur für alle ohne. Leer — für alle | in den Chat schreiben | — | `permission` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Was er erhöht** | öffnen, ein Klick schaltet jedes: `earnings` — Mobs und Erz; `sell` — /sell; `jobs` | `[earnings, sell, jobs]` | `applies-to` |
| **Eigener und gemeinsamer addieren sich** | an oder aus | `true` | `stack` |
| **Geld in die Kasse** | an oder aus | `true` | `to-treasury` |

<a id="promo"></a>
## Promocodes

Datei: `plugins/IBEconomy/config.yml` → `promo-codes.codes`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Belohnung: Geld** | Zahl | — | `amount` |
| **Währung** | eine Währung aus der Liste wählen | — | `currency` |
| **Preis: Items** | öffnen und Items im eigenen Inventar anklicken; Shift + Klick — Anzahl (und Chance) | — | `items` |
| **Befehle**<br>Führt die Konsole aus, %player% ist der Spieler: ibcase givekey %player% common 1 | Klick — Zeile für Zeile | — | `commands` |
| **Nutzungen gesamt**<br>0 — unbegrenzt | Zahl | — | `uses` |
| **Pro Spieler, 0 — unbegrenzt** | von 1 bis 1000 | — | `per-player` |
| **Bis wann**<br>Zum Beispiel 2027-01-31. Leer — immer | in den Chat schreiben | — | `expires` |
| **Recht**<br>Sichtbar nur für alle, die es haben. ! davor — nur für alle ohne. Leer — für alle | in den Chat schreiben | — | `permission` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |

<a id="announce"></a>
## Bezahlte Ankündigungen

Datei: `plugins/IBEconomy/shops/announce.yml`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Karten**<br>Gruppen aus world-groups oder Welten. Leer — auf allen Karten | Klick — Karten wählen | `[]` | `maps` |
| **Nicht auf diesen Karten** | Klick — Karten wählen | `[hub, lobby, spawn]` | `disabled-maps` |
| **Preis** | Zahl | `1500` | `price` |
| **Währung** | eine Währung aus der Liste wählen | `""` | `currency` |
| **Ein Spieler alle, Min.** | Zahl | `10` | `cooldown-minutes` |
| **Zwischen zweien, Sek.** | Zahl | `60` | `pause-seconds` |
| **Zeichen, mindestens** | Zahl | `5` | `min-length` |
| **Zeichen, höchstens** | Zahl | `120` | `max-length` |
| **Links erlaubt** | an oder aus | `false` | `links` |
| **Ton** | in den Chat schreiben | `BLOCK_NOTE_BLOCK_PLING` | `sound` |
| **Aussehen**<br>%player% — wer, %text% — der Text | Klick — Zeile für Zeile | … | `format` |

<a id="smith"></a>
## Schmied

Datei: `plugins/IBEconomy/shops/smith.yml`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Karten**<br>Gruppen aus world-groups oder Welten. Leer — auf allen Karten | Klick — Karten wählen | `[]` | `maps` |
| **Nicht auf diesen Karten** | Klick — Karten wählen | `[hub, lobby, spawn]` | `disabled-maps` |
| **Währung** | eine Währung aus der Liste wählen | `""` | `currency` |
| **Reparatur** | an oder aus | `true` | `repair.enabled` |
| **Reparaturpreise**<br>Volle Reparatur je Material: IRON, DIAMOND, ELYTRA | öffnen: ein Wert für jedes Privileg | … | `repair.prices` |
| **Teurer je Verzauberungsstufe, %** | Zahl | `5` | `repair.percent-per-enchant-level` |
| **Nicht billiger als** | Zahl | `10` | `repair.min-price` |
| **Verzaubern** | an oder aus | `true` | `enchant.enabled` |
| **Verzauberungspreise**<br>Preis der Stufe 1; Stufe 2 doppelt. 0 — nicht im Verkauf | öffnen: ein Wert für jedes Privileg | … | `enchant.prices` |
| **Höchste Stufen**<br>sharpness 7 — höher als im Spiel. Nichts — wie in Minecraft | öffnen: ein Wert für jedes Privileg | `[]` | `enchant.max-level` |
| **Nicht im Verkauf** | Klick — Zeile für Zeile | `[binding_curse, vanishing_curse]` | `enchant.disabled` |

<a id="drinks"></a>
## Getränke → Getränke

Datei: `plugins/IBEconomy/shops/drinks.yml` → `sections.drinks.items`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `lemonade`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:dr-lemonade}` | `name` |
| **Farbe** | eine von 16 Farben oder eine eigene | `&e` | `color` |
| **Symbol** | ein Item im eigenen Inventar unten anklicken | `POTION` | `icon` |
| **Preis** | Zahl | `150` | `price` |
| **Währung** | eine Währung aus der Liste wählen | — | `currency` |
| **Wartezeit, Sek.** | Zahl | `30` | `cooldown-seconds` |
| **Effekte** | öffnen: Effekte, Stufen und Sekunden wählen | `[speed;1;480]` | `effects` |
| **Aktiv** | an oder aus | `true` | `enabled` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Karten**<br>Gruppen aus world-groups oder Welten. Leer — auf allen Karten | Klick — Karten wählen | `[]` | `maps` |
| **Nicht auf diesen Karten** | Klick — Karten wählen | `[hub, lobby, spawn]` | `disabled-maps` |
| **Dieser Bereich ist an** | an oder aus | `true` | `sections.drinks.enabled` |

<a id="vapes"></a>
## Getränke → Vapes

Datei: `plugins/IBEconomy/shops/drinks.yml` → `sections.vapes.items`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `mint`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:dr-vape-mint}` | `name` |
| **Farbe** | eine von 16 Farben oder eine eigene | `&b` | `color` |
| **Symbol** | ein Item im eigenen Inventar unten anklicken | `BREEZE_ROD` | `icon` |
| **Preis** | Zahl | `300` | `price` |
| **Züge pro Stück** | von 1 bis 10000 | `20` | `puffs` |
| **Währung** | eine Währung aus der Liste wählen | — | `currency` |
| **Wartezeit, Sek.** | Zahl | `60` | `cooldown-seconds` |
| **Effekte** | öffnen: Effekte, Stufen und Sekunden wählen | `[speed;1;300, slow_falling;1;30]` | `effects` |
| **Aktiv** | an oder aus | `true` | `enabled` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Karten**<br>Gruppen aus world-groups oder Welten. Leer — auf allen Karten | Klick — Karten wählen | `[]` | `maps` |
| **Nicht auf diesen Karten** | Klick — Karten wählen | `[hub, lobby, spawn]` | `disabled-maps` |
| **Vapes werden verkauft**<br>An — im /shop auf Survival erscheint die Kategorie „Vapes“. Nicht auf Servern mit Kindern | an oder aus | `false` | `sections.vapes.enabled` |
| **Auch im Menü /drinks** | an oder aus | `false` | `sections.vapes.in-drinks` |

<a id="storage"></a>
## Persönliches Lager

Datei: `plugins/IBEconomy/shops/storage.yml` → `pages`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Preis** | Zahl | — | `price` |
| **Währung** | eine Währung aus der Liste wählen | — | `currency` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Karten**<br>Gruppen aus world-groups oder Welten. Leer — auf allen Karten | Klick — Karten wählen | `[]` | `maps` |
| **Nicht auf diesen Karten** | Klick — Karten wählen | `[hub, lobby, spawn, anarchy]` | `disabled-maps` |
| **Verboten**<br>SPAWNER, *SHULKER_BOX (* — beliebige Zeichen) | Klick — Zeile für Zeile | `[]` | `blocked` |
| **Gratisseiten für Ränge** | öffnen: ein Wert für jedes Privileg | … | `gift-pages` |
| **Beim Wipe leeren** | an oder aus | `false` | `clear-on-wipe` |

<a id="casino"></a>
## Casino

Datei: `plugins/IBEconomy/game/casino.yml` → `casino`

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `enabled`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Währung** | eine Währung aus der Liste wählen | — | `currency` |
| **Kleinster Einsatz** | Zahl | — | `min` |
| **Größter Einsatz** | Zahl | — | `max` |
| **Gebühr auf Geld, %**<br>Geht in die Staatskasse. 0 — keine | von 0 bis 100 | — | `fee-percent` |
| **Casino behält, %** | von 0 bis 100 | — | `house-edge` |
| **Spiele pro Tag**<br>0 — unbegrenzt | Zahl | — | `daily-plays` |
| **Eigene offene Einsätze** | Zahl | — | `max-open` |
| **Einsatz wartet, Min.** | Zahl | — | `expire-minutes` |
| **Herausforderung wartet, Sek.** | Zahl | — | `expire-seconds` |
| **Runde, Sek.** | Zahl | — | `duration-seconds` |
| **Auf den Zweiten warten, Min.** | Zahl | — | `wait-minutes` |
| **Höchstens Spieler** | Zahl | — | `max-players` |
| **Zeit zum Wählen, Sek.** | Zahl | — | `pick-seconds` |
| **Zeit zum Setzen, Sek.** | Zahl | — | `betting-seconds` |
| **Zwischen Runden, Sek.** | Zahl | — | `round-seconds` |
| **Wachstum** | Zahl | — | `speed` |
| **Höchster Multiplikator** | Zahl | — | `max-multiplier` |
| **Rot zahlt ×** | Zahl | — | `payout-red` |
| **Schwarz zahlt ×** | Zahl | — | `payout-black` |
| **Grün zahlt ×** | Zahl | — | `payout-green` |
| **Minen am Anfang** | von 1 bis 24 | — | `default-mines` |
| **Einsätze melden ab** | Zahl | — | `broadcast-bet` |
| **Einsatz-Knöpfe** | Klick — Zeile für Zeile | — | `quick-bets` |
| **Auch per Befehl spielen** | an oder aus | — | `play-by-command` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Verlustgrenze pro Tag**<br>0 — unbegrenzt | Zahl | `0` | `daily-loss-limit` |
| **Gewinne melden ab** | Zahl | `10000` | `broadcast-win` |
| **Zweitkonten nicht gegeneinander** | an oder aus | `true` | `block-alts` |
| **Rubine erlaubt** | an oder aus | `false` | `allow-extra-currencies` |
| **Nicht auf diesen Karten** | Klick — Karten wählen | `[hub]` | `disabled-maps` |

<a id="slots"></a>
## Casino → Automaten: Symbole

Datei: `plugins/IBEconomy/game/casino.yml` → `casino.slots.symbols`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Item** | ein Item im eigenen Inventar unten anklicken | — | `item` |
| **Wie oft (Gewicht)**<br>Mehr als andere — kommt öfter | Zahl | — | `weight` |
| **Drei gleiche: Einsatz ×** | Zahl | — | `pay3` |
| **Zwei gleiche: Einsatz ×** | Zahl | — | `pay2` |

<a id="clan-common"></a>
## Clans → Grundeinstellungen

Datei: `plugins/IBEconomy/clans/clans.yml`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Preis eines Clans** | Zahl | `10000` | `create.price` |
| **Name: mindestens** | von 1 bis 32 | `3` | `create.name-min` |
| **Name: höchstens** | von 1 bis 32 | `16` | `create.name-max` |
| **Tag: mindestens** | von 1 bis 16 | `2` | `create.tag-min` |
| **Tag: höchstens** | von 1 bis 16 | `5` | `create.tag-max` |
| **Verbotene Wörter** | Klick — Zeile für Zeile | … | `create.banned-words` |
| **Im Chat melden** | an oder aus | `true` | `create.announce` |
| **Nicht auf diesen Karten** | Klick — Karten wählen | `[hub]` | `disabled-maps` |
| **Nach Austritt warten, Std.** | Zahl | `24` | `rejoin-hours` |
| **Neuling, Tage** | Zahl | `3` | `novice-days` |
| **Einladung gilt, Std.** | Zahl | `48` | `invite-hours` |
| **Mitglieder verletzen sich nicht** | an oder aus | `true` | `friendly-fire.protect` |
| **Anführer darf umschalten** | an oder aus | `true` | `friendly-fire.allow-toggle` |
| **Clan-Chat** | an oder aus | `true` | `chat.enabled` |
| **Aussehen des Clan-Chats** | in den Chat schreiben | `&8[%tag%&8] &7%role% &f%player%&8: &a%message%` | `chat.format` |
| **Clan-Heim** | an oder aus | `true` | `home.enabled` |
| **Stillstehen, Sek.** | Zahl | `5` | `home.warmup-seconds` |
| **Wartezeit, Sek.** | Zahl | `60` | `home.cooldown-seconds` |
| **Neuer Anführer nach Tagen** | Zahl | `30` | `inactive.leader-days` |
| **Auflösen nach Tagen**<br>0 — nie | Zahl | `0` | `inactive.disband-days` |
| **Höchstens Verbündete** | Zahl | `3` | `alliances.max` |

<a id="clan-money"></a>
## Clans → Geld und Wipe

Datei: `plugins/IBEconomy/clans/clans.yml`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Clan-Kasse** | an oder aus | `true` | `bank.enabled` |
| **Beiträge** | an oder aus | `true` | `bank.fee.enabled` |
| **Beitrag alle, Tage** | Zahl | `7` | `bank.fee.every-days` |
| **Höchster Beitrag** | Zahl | `100000` | `bank.fee.max` |
| **Prozent vom Verdienst** | an oder aus | `true` | `bank.percent.enabled` |
| **Höchster Prozentsatz** | von 0 bis 100 | `10` | `bank.percent.max` |
| **Clan-Lager** | an oder aus | `true` | `vault.enabled` |
| **Verboten**<br>SPAWNER, *SHULKER_BOX (* — beliebige Zeichen) | Klick — Zeile für Zeile | `[]` | `vault.blocked` |
| **Löhne alle, Tage** | Zahl | `7` | `salaries.every-days` |
| **Höchster Lohn** | Zahl | `50000` | `salaries.max` |
| **Clan-Rubine** | an oder aus | `true` | `rubies.enabled` |
| **Clan umbenennen, Rubine** | Zahl | `100` | `rubies.rename-price` |
| **Eigenes Symbol, Rubine** | Zahl | `50` | `rubies.icon-price` |
| **Zweites Heim, Rubine** | Zahl | `150` | `rubies.second-home-price` |
| **Wipe: Kasse behalten, %** | von 0 bis 100 | `0` | `wipe.keep-bank-percent` |
| **Wipe: Lager leeren** | an oder aus | `true` | `wipe.clear-vault` |
| **Wipe: Heime löschen** | an oder aus | `true` | `wipe.clear-homes` |

<a id="clan-roles"></a>
## Clans → Rollen

Datei: `plugins/IBEconomy/clans/clans.yml` → `roles`

Beim Eintrag aus der Datei, zum Beispiel `deputy`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Was erlaubt ist** | öffnen, ein Klick schaltet jedes: `vault` — Lager; `invite` — einladen; `kick` — rauswerfen; `withdraw` — aus der Kasse nehmen; `sethome` — Heim setzen; `settings` — Einstellungen; `roles` — Rollen vergeben; `upgrade` — Ausbau kaufen | … | `perms` |
| **Aus der Kasse pro Tag** | Zahl | `50000` | `withdraw-per-day` |

<a id="clan-levels"></a>
## Clans → Stufen

Datei: `plugins/IBEconomy/clans/clans.yml` → `levels`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Nötige Erfahrung** | Zahl | — | `xp` |
| **Mitglieder** | Zahl | — | `members` |
| **Lagerplätze** | von 0 bis 54 | — | `vault` |
| **Kasse fasst** | Zahl | — | `bank` |
| **Heime** | Zahl | — | `homes` |

<a id="clan-xp"></a>
## Clans → Erfahrung

Datei: `plugins/IBEconomy/clans/clans.yml` → `xp.sources`

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `sell-money`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Für je** | Zahl | `1000` | `each` |
| **Gibt Clan-Erfahrung** | Zahl | `1` | `xp` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Je Spieler pro Tag höchstens** | Zahl | `100` | `daily-limit-per-player` |
| **Spieler einer IP zählen**<br>Aus — das Töten des eigenen Zweitkontos bringt nichts | an oder aus | `false` | `count-same-ip` |

<a id="clan-tasks"></a>
## Clans → Aufgaben

Datei: `plugins/IBEconomy/clans/clans.yml` → `tasks.list`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Was zu tun ist** | Klick — aus der Liste wählen: `sell-money` — Durch Verkauf verdienen; `kill` — Mobs töten; `mine` — Erz abbauen; `quest` — Aufgaben erfüllen; `online` — Minuten online; `player-kill` — Spieler töten; `auction-sell` — In der Auktion verkaufen; `daily` — Tägliche Belohnung holen | — | `type` |
| **Anzahl** | Zahl | — | `amount` |
| **Belohnung: Geld** | Zahl | — | `money` |
| **Gibt Clan-Erfahrung** | Zahl | — | `xp` |
| **Karten**<br>Gruppen aus world-groups oder Welten. Leer — auf allen Karten | Klick — Karten wählen | — | `maps` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aufgaben pro Woche** | Zahl | `3` | `per-week` |

<a id="clan-boosters"></a>
## Clans → Clan-Booster

Datei: `plugins/IBEconomy/clans/clans.yml` → `boosters.list`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `small`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Symbol** | ein Item im eigenen Inventar unten anklicken | `GLASS_BOTTLE` | `icon` |
| **Geld ×** | von 1 bis 100 | `1.25` | `multiplier` |
| **Minuten** | von 1 bis 100000 | `60` | `minutes` |
| **Preis** | Zahl | `20000` | `price` |
| **Währung** | eine Währung aus der Liste wählen | `""` | `currency` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Höchstens Stunden** | Zahl | `24` | `max-hours` |

<a id="clan-styles"></a>
## Clans → Tag-Stile

Datei: `plugins/IBEconomy/clans/clans.yml` → `tag-styles`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

Beim Eintrag aus der Datei, zum Beispiel `plain`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Name** | in den Chat schreiben | `{t:cl-style-plain}` | `name` |
| **Aussehen des Tags**<br>%tag% — der Tag | in den Chat schreiben | `&8[&f%tag%&8]` | `format` |
| **Preis** | Zahl | `0` | `price` |

<a id="clan-base"></a>
## Clans → Basis und Schild

Datei: `plugins/IBEconomy/clans/clans.yml` → `base`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Basis-Block** | ein Item im eigenen Inventar unten anklicken | `LODESTONE` | `block` |
| **Überfälle auf Karten** | Klick — Karten wählen | `[anarchy]` | `raid-maps` |
| **Fremde kommen nicht hinein** | an oder aus | `false` | `closed-on-raid-maps` |
| **PvP in der Basis** | an oder aus | `true` | `pvp-on-raid-maps` |
| **Schulden geduldet, Tage** | Zahl | `7` | `grace-days` |
| **Nach Zerstörung warten, Std.** | Zahl | `24` | `destroyed-hours` |
| **Explosion reicht, Blöcke** | Zahl | `4.0` | `damage-radius` |
| **Schaden, wenn niemand da ist ×** | von 0 bis 1 | `0.5` | `offline-damage` |
| **Überfall dauert, Sek.** | Zahl | `120` | `raid-seconds` |
| **Preis der Reparatur** | Zahl | `10000` | `repair-price` |
| **Wie der Schild wirkt** | Klick — aus der Liste wählen: `parts` — in Teilen; `strict` — streng | `parts` | `shield.mode` |
| **Preis pro Stunde** | Zahl | `5000` | `shield.price-per-hour` |
| **Höchstens Stunden** | Zahl | `12` | `shield.max-hours` |
| **Vorrat zurück nach, Std.** | Zahl | `24` | `shield.refill-hours` |
| **Pause nach dem Schild, Std.** | Zahl | `24` | `shield.cooldown-hours` |
| **Kürzeste Pause, Std.** | Zahl | `3` | `shield.min-pause-hours` |
| **Schild sperrt den Eingang** | an oder aus | `true` | `shield.closes-entry` |
| **Bewegte Schrift, Rubine** | Zahl | `150` | `animated-label-price` |

<a id="clan-base-levels"></a>
## Clans → Basis-Stufen

Datei: `plugins/IBEconomy/clans/clans.yml` → `base.levels`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Größe, Blöcke breit** | von 3 bis 501 | — | `size` |
| **Stärke** | Zahl | — | `hp` |
| **Preis** | Zahl | — | `price` |
| **Unterhalt pro Woche** | Zahl | — | `upkeep` |

<a id="clan-wars"></a>
## Clans → Kriege, Punkte, Ruhm

Datei: `plugins/IBEconomy/clans/clans.yml`

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Kriege auf Karten** | Klick — Zeile für Zeile | `[anarchy]` | `wars.maps` |
| **Kleinster Einsatz** | Zahl | `10000` | `wars.min-stake` |
| **Größter Einsatz** | Zahl | `1000000` | `wars.max-stake` |
| **In die Kasse, %** | von 0 bis 100 | `5` | `wars.tax-percent` |
| **Vorbereitung, Std.** | Zahl | `24` | `wars.prepare-hours` |
| **Krieg dauert, Std.** | Zahl | `72` | `wars.fight-hours` |
| **Kills zum Sieg** | Zahl | `50` | `wars.points-to-win` |
| **Selbes Opfer zählt alle, Min.** | Zahl | `10` | `wars.same-victim-minutes` |
| **Neuer Krieg nach, Std.** | Zahl | `72` | `wars.again-hours` |
| **Eroberungspunkte auf Karten** | Klick — Zeile für Zeile | `[anarchy]` | `points.maps` |
| **Eroberung dauert, Sek.** | Zahl | `300` | `points.capture-seconds` |
| **Einkommen pro Stunde** | Zahl | `1000` | `points.income-per-hour` |
| **Punkte je Clan** | Zahl | `1` | `points.per-clan` |
| **Radius, Blöcke** | Zahl | `6` | `points.radius` |
| **Ruhmeshalle** | an oder aus | `true` | `fame.enabled` |
| **Preise nach Platz** | öffnen: Geld für jeden Platz | `[50000, 25000, 10000]` | `fame.prizes` |

<a id="clan-kits"></a>
## Clans → Clan-Kits

Datei: `plugins/IBEconomy/clans/clans.yml` → `kit.levels`

Das ist eine Liste: Ein Klick auf einen Eintrag öffnet seine Karte, „Hinzufügen“ legt einen neuen an.

**Die Karte eines Eintrags**

Beim Eintrag aus der Datei, zum Beispiel `2`:

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Items** | öffnen und Items im eigenen Inventar anklicken; Shift + Klick — Anzahl (und Chance) | … | `items` |

**Allgemeine Einstellungen**

| Knopf | So ändern | Zuerst | In der Datei |
|---|---|---|---|
| **Aktiv** | an oder aus | `true` | `enabled` |
| **Alle, Std.** | Zahl | `24` | `every-hours` |
| **Mindestens im Clan, Std.** | Zahl | `24` | `member-hours` |
| **Karten**<br>Gruppen aus world-groups oder Welten. Leer — auf allen Karten | Klick — Karten wählen | `[]` | `maps` |
