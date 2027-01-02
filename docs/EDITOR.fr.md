[English](EDITOR.md) · [Русский](EDITOR.ru.md) · [Українська](EDITOR.uk.md) · [Deutsch](EDITOR.de.md) · [Español](EDITOR.es.md) · **Français** · [Polski](EDITOR.pl.md) · [Português](EDITOR.pt.md) · [Türkçe](EDITOR.tr.md) · [中文](EDITOR.zh.md)

# Éditeur, page 2 : chaque bouton

Voici **chaque bouton** de la deuxième page de `/ibe editor` (1.6.0) : comment le changer, sa valeur au départ et sa place dans le fichier. Ce que fait chaque fonction et comment la lancer est dans le [guide](GUIDE.fr.md#v160).

**Pour ouvrir :** `/ibe editor` → **Page suivante**. Permission : `ibeconomy.admin`.

- **Nombre :** un clic ajoute, un clic droit retire, **Maj + clic** — écrire votre nombre dans le chat. Les limites sont dans le tableau.
- **Oui / non :** un clic.
- **Texte et listes :** cliquez, puis écrivez dans le chat. `cancel` — ne rien changer.
- **Objets :** ouvrez le bouton et cliquez des objets de votre inventaire, en bas ; ils restent chez vous.
- **Annuler :** l’horloge en haut annule jusqu’à 30 modifications.
- Tout est enregistré aussitôt, `/ibe reload` est inutile. Il est nécessaire si vous modifiez le fichier à la main.

| | |
|---|---|
| [Arènes PvP et de duel](#arenas) | [Duels avec mise](#duels) |
| [Mode combat](#combat) | [Objets de combat](#battle) |
| [Objets de combat → Le piège](#trap) | [Largage](#airdrop) |
| [Marchand secret → Réglages](#trader) | [Marchand secret → Articles](#trader-goods) |
| [Concours → Concours et horaires](#contest) | [Boss → Boss et horaires](#boss) |
| [Concours / Boss → Prix des trois places](#contest-prizes) | [Coffre de la mort](#deathchest) |
| [Coursier](#courier) | [Pass de saison](#pass) |
| [Événements économiques](#events) | [Succès](#achievements) |
| [Stickers](#stickers) | [Stickers → un pack → vos stickers](#sticker) |
| [Boosters](#boosters) | [Codes promo](#promo) |
| [Annonces payantes](#announce) | [Forgeron](#smith) |
| [Boissons → Boissons](#drinks) | [Boissons → Vapes](#vapes) |
| [Entrepôt personnel](#storage) | [Casino](#casino) |
| [Casino → Machines à sous : symboles](#slots) | [Clans → Réglages principaux](#clan-common) |
| [Clans → Argent et remises à zéro](#clan-money) | [Clans → Rôles](#clan-roles) |
| [Clans → Niveaux](#clan-levels) | [Clans → Expérience](#clan-xp) |
| [Clans → Tâches](#clan-tasks) | [Clans → Boosters du clan](#clan-boosters) |
| [Clans → Styles de tag](#clan-styles) | [Clans → Base et bouclier](#clan-base) |
| [Clans → Niveaux de la base](#clan-base-levels) | [Clans → Guerres, points, gloire](#clan-wars) |
| [Clans → Kits du clan](#clan-kits) |  |

<a id="arenas"></a>
## Arènes PvP et de duel

Fichier: `plugins/IBEconomy/pvp/arenas.yml` → `arenas`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | — | `name` |
| **Icône** | cliquer un objet de votre inventaire, en bas | `IRON_SWORD` | `icon` |
| **Actif** | oui ou non | `true` | `enabled` |
| **Quel type** | clic — choisir dans la liste : `pvp` — Arène PvP; `duel` — Arène de duel | `pvp` | `type` |
| **Rayon, blocs** | de 3 à 500 | — | `radius` |
| **Bas, Y** | de -64 à 2000 | — | `min-y` |
| **Haut, Y** | de -64 à 2000 | — | `max-y` |
| **Où l'on apparaît** | clic — choisir dans la liste : `random` — Au hasard à l'intérieur; `points` — Aux points marqués | `random` | `entry` |
| **Points d'apparition** | Clic : lieux sur la carte | `[]` | `points` |
| **Protection à l'entrée, secondes** | de 0 à 600 | `5` | `protect-seconds` |
| **Immobile pour sortir, secondes**<br>0 — sortie immédiate. Jamais en combat | de 0 à 600 | `0` | `leave-seconds` |
| **Objets gardés à la mort**<br>Désactivé : les objets tombent à chaque mort : joueur, boss, mobs ou chute | oui ou non | `false` | `keep-items` |
| **Niveaux gardés à la mort** | oui ou non | `true` | `keep-levels` |
| **Une victime soigne** | oui ou non | `false` | `heal-on-kill` |
| **Joueurs maximum** | de 0 à 1000 | `0` | `max-players` |
| **Prix d'entrée** | nombre | `0` | `entry-price` |
| **Ce qui est permis** | ouvrir, un clic active chacun : `pearl` — Perles de l'Ender; `golden-apple` — Pommes dorées; `enchanted-apple` — Pommes dorées enchantées; `potion` — Potions; `drinks` — Boissons de /drinks; `totem` — Totems; `shield` — Boucliers; `bow` — Arcs et arbalètes; `crystal` — Cristaux et ancres; `trident` — Tridents; `mace` — Masses; `wind-charge` — Charges de vent; `fishing-rod` — Cannes à pêche; `battle-items` — Objets de combat; `chorus` — Fruits de chorus; `elytra` — Élytres; … | — | `allow` |
| **Autres objets interdits**<br>Par exemple NETHERITE_* ou FIREWORK_ROCKET | Clic — ligne par ligne | `[]` | `forbidden` |
| **Seulement par l'entrée**<br>Personne n'entre à pied | oui ou non | `true` | `closed` |
| **Toit de la clôture**<br>Le dôme commence en haut des murs et monte vers le centre de l'arène. Une clôture déjà posée se refait seule quelques secondes après le clic | clic — choisir dans la liste : `flat` — Plat; `dome` — Dôme | `flat` | `roof` |
| **Hauteur du dôme**<br>De combien de blocs le centre dépasse les murs. 0 — calculé selon la taille de l'arène | de 0 à 300 | `0` | `dome-height` |
| **Priorité de la région WorldGuard**<br>Doit être plus élevée que celle des régions autour, sinon leurs règles l’emportent | de 0 à 1000 | `15` | `priority` |
| **Récompense : argent** | nombre | `100` | `reward.money` |
| **Monnaie** | choisir une monnaie dans la liste | `""` | `reward.currency` |
| **Prix : objets** | ouvrir et cliquer des objets de votre inventaire ; Maj + clic — quantité (et chance) | `[]` | `reward.items` |
| **Commandes**<br>Exécutées par la console, %player% est le joueur : ibcase givekey %player% common 1 | Clic — ligne par ligne | `[]` | `reward.commands` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Où ça marche**<br>Aucune carte — ne marche nulle part | Clic : choisir les cartes | `[]` | `maps` |
| **Même victime comptée, fois par jour**<br>Combien de fois par jour tuer le même joueur rapporte et compte au top. 0 — toujours | de 0 à 10000 | `10` | `same-victim-per-day` |
| **Compter une même IP**<br>Non — tuer son propre second compte ne rapporte rien | oui ou non | `false` | `count-same-ip` |
| **Commandes interdites dans l'arène**<br>Ne marchent pas, même sans combat. Par exemple sethome : bloque aussi /cmi sethome | Clic — ligne par ligne | … | `blocked-commands` |
| **Tableau latéral dans l'arène** | oui ou non | `true` | `board.enabled` |
| **Quel tableau** | clic — choisir dans la liste : `own` — Du plugin; `off` — Aucun (TAB l'affiche) | `own` | `board.mode` |
| **Titre du tableau** | écrire dans le chat | `&c&l⚔ {t:ar-b-title} ⚔` | `board.title` |
| **Lignes du tableau**<br>Quels mots utiliser : [dans le guide](GUIDE.fr.md#arena-board) | Clic — ligne par ligne | … | `board.lines` |
| **Titre en duel** | écrire dans le chat | `&b&l⚔ {t:ar-b-duel} ⚔` | `board.duel-title` |
| **Lignes en duel** | Clic — ligne par ligne | … | `board.duel-lines` |

<a id="duels"></a>
## Duels avec mise

Fichier: `plugins/IBEconomy/pvp/duels.yml`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Où ça marche**<br>Aucune carte — ne marche nulle part | Clic : choisir les cartes | `[]` | `maps` |
| **Monnaie** | choisir une monnaie dans la liste | `""` | `currency` |
| **Mise minimale**<br>Pour les duels d'argent. 0 (sans mise) est toujours possible | nombre | `0` | `min-stake` |
| **Mise maximale** | nombre | `100000` | `max-stake` |
| **Mise au départ**<br>Ce que la fenêtre /duel montre d’abord | nombre | `0` | `default-stake` |
| **Pas des boutons**<br>De combien un clic sur « plus » ou « moins » change la mise | nombre | `500` | `step` |
| **Au trésor, %** | de 0 à 100 | `5` | `tax-percent` |
| **Temps de réponse, secondes** | de 10 à 3600 | `60` | `accept-seconds` |
| **Compte à rebours, secondes** | de 0 à 600 | `5` | `start-seconds` |
| **Combat le plus long, minutes**<br>Ensuite, égalité et mises rendues. 0 — sans limite, jusqu'à la victoire | de 0 à 1000 | `5` | `max-minutes` |
| **Personne ne frappe : égalité après, minutes**<br>Pour que deux joueurs inactifs ne bloquent pas l'arène. Mises rendues. 0 — ne pas surveiller | de 0 à 1000 | `2` | `idle-minutes` |
| **Retour de l'arène après, secondes**<br>Temps du vainqueur pour ramasser les objets du rival, puis retour | de 0 à 600 | `10` | `return-seconds` |
| **Secondes pour sortir avant le combat**<br>Le villageois « Sortie » ou /arena leave. Les mises sont rendues. Plus de sortie après le premier coup | de 0 à 600 | `5` | `leave-seconds` |
| **Sans arène de duel — arène commune**<br>Aucune arène de duel libre — le combat a lieu dans une arène PvP | oui ou non | `true` | `on-common-arena` |
| **Les autres n'interviennent pas**<br>Dans une arène PvP les deux duellistes ne blessent que l'un l'autre. Les autres ne les blessent pas, et eux non plus | oui ou non | `true` | `protect` |
| **Autoriser la même adresse**<br>Non — deux comptes d’une même adresse ne se passent pas d’argent par un duel | oui ou non | `false` | `allow-same-ip` |
| **Duels avec kits du serveur**<br>Les affaires personnelles sont rangées puis rendues | oui ou non | `true` | `modes.kit` |
| **Duels pour l'argent**<br>Équipement personnel, chacun garde son inventaire | oui ou non | `true` | `modes.money` |
| **Duels pour tout**<br>Le perdant lâche tout son inventaire | oui ou non | `true` | `modes.all` |
| **Récompense d'une victoire avec kits**<br>Payée par le serveur, 0 — aucune | nombre | `0` | `kit-reward` |
| **Récompenses par jour, au plus** | de 0 à 10000 | `10` | `kit-reward-per-day` |
| **Commandes permises avec un kit** | Clic — ligne par ligne | `[duel, duels, arena, arenas, msg, m, tell, w, r, reply]` | `kit-commands` |

**Kits de duel** (`plugins/IBEconomy/pvp/duel-kits.yml`): Équipez et rangez les objets à leur place : armure, seconde main, potions, nourriture. Le duel les donnera exactement ainsi, vos affaires restent à vous. [GUIDE](GUIDE.fr.md#duel-kits)

**Quantités et objets à la souris.** Ouvrez la fiche du kit et cliquez sur le livre du contenu. La fenêtre montre le kit par cases : en haut l'armure et la seconde main, en bas la barre rapide.

- Clic sur un objet : un de plus. Clic droit : un de moins. Avec Maj : par 16. À 0, il disparaît du kit.
- Une case contient jusqu'à 99 objets, potions comprises. Armures et armes toujours une par une.
- Clic sur un objet de votre propre inventaire, en bas : une copie est ajoutée au kit, le vôtre reste chez vous.

<a id="combat"></a>
## Mode combat

Fichier: `plugins/IBEconomy/pvp/combat.yml`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Où ça marche**<br>Aucune carte — ne marche nulle part | Clic : choisir les cartes | `[]` | `maps` |
| **Le combat dure, secondes** | de 1 à 600 | `15` | `seconds` |
| **Pas de commandes en combat** | oui ou non | `true` | `block-commands` |
| **Commandes permises** | Clic — ligne par ligne | … | `allowed-commands` |
| **Pas de vol en combat** | oui ou non | `true` | `no-flight` |
| **Pas d'élytres en combat** | oui ou non | `false` | `no-elytra` |
| **Temps au-dessus de la barre** | oui ou non | `true` | `action-bar` |
| **Vie de l'adversaire après un coup** | oui ou non | `true` | `health-bar` |
| **Durée d'affichage, secondes** | de 1 à 30 | `2` | `hit-seconds` |
| **Vie de l'adversaire en barre en haut** | oui ou non | `false` | `top-bar` |
| **Quitter le jeu, c'est mourir** | oui ou non | `true` | `quit-is-death` |
| **Tué par un joueur : objets toujours lâchés**<br>Même si le monde garde l'inventaire (keepInventory). Sans effet sur les arènes et duels : règles propres | oui ou non | `false` | `always-drop` |
| **Messages de victime propres** | oui ou non | `true` | `kill-messages` |
| **Textes de victime**<br>%killer%, %victim%, %weapon%, %health% | Clic — ligne par ligne | `[{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | `messages` |
| **Protection débutant, minutes** | de 0 à 100000 | `30` | `newbie-minutes` |
| **Pause pomme enchantée, secondes** | de 0 à 3600 | `20` | `cooldowns.enchanted-apple` |
| **Pause pomme dorée, secondes** | de 0 à 3600 | `0` | `cooldowns.golden-apple` |
| **Pause seulement en combat et en arène** | oui ou non | `true` | `cooldowns.only-in-combat` |
| **Pause aussi contre un boss** | oui ou non | `false` | `cooldowns.at-boss` |
| **Recette de la pomme enchantée**<br>Une pomme et 8 blocs d'or autour | oui ou non | `false` | `enchanted-apple-recipe` |
| **Les joueurs coupent le PvP : /pvpmode**<br>Nécessite aussi la permission ibeconomy.pvp.toggle | oui ou non | `false` | `toggle.enabled` |
| **Changer à nouveau après, minutes** | de 0 à 100000 | `30` | `toggle.cooldown-minutes` |

<a id="powerblocks"></a>
## Blocs améliorés

Fichier: `plugins/IBEconomy/game/power-blocks.yml` → `blocks`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:pb-super-furnace}` | `name` |
| **Le bloc** | cliquer un objet de votre inventaire, en bas | `FURNACE` | `item` |
| **Fois plus rapide** | de 1 à 100 | `3` | `speed` |
| **Fois plus d'objets** | de 1 à 16 | `2` | `luck` |
| **Combustible plus long, fois** | de 1 à 100 | `3` | `fuel` |
| **Rayon, chunks** | de 0 à 8 | `4` | `radius` |
| **Fonctionne après un clic, heures** | de 1 à 100000 | `24` | `hours` |
| **Chargeurs par joueur** | de 0 à 1000 | `2` | `loaders.per-player` |
| **Chargeurs sur le serveur** | de 0 à 10000 | `20` | `loaders.per-server` |
| **Ce que la chance ne multiplie pas** | Clic — ligne par ligne | `[WET_SPONGE]` | `no-luck` |

[GUIDE](GUIDE.fr.md#power-blocks)

<a id="battle"></a>
## Objets de combat

Fichier: `plugins/IBEconomy/pvp/battle-items.yml` → `items`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `disorientation`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:bi-disorientation}` | `name` |
| **Actif** | oui ou non | `true` | `enabled` |
| **L'objet en main** | cliquer un objet de votre inventaire, en bas | `ENDER_EYE` | `item` |
| **Brille** | oui ou non | `true` | `glow` |
| **Réutilisable après, secondes** | de 0 à 100000 | `45` | `cooldown-seconds` |
| **Rayon, blocs** | de 1 à 50 | `10` | `radius` |
| **Effets** | ouvrir : choisir effets, niveaux et secondes | `[blindness;1;5, nausea;1;8, weakness;1;5]` | `effects` |
| **Brûlent, secondes** | de 1 à 60 | — | `fire-seconds` |
| **Figés, secondes** | de 1 à 30 | — | `freeze-seconds` |
| **Dégâts** | de -20 à 100 | — | `stats.attack_damage` |
| **Vie, 2 = un cœur** | de -19 à 200 | — | `stats.max_health` |
| **Armure** | de -30 à 30 | — | `stats.armor` |
| **Robustesse de l'armure** | de -20 à 20 | — | `stats.armor_toughness` |
| **Vitesse, %** | de -90 à 300 | — | `stats.movement_speed` |
| **Vitesse d'attaque, %** | de -90 à 300 | — | `stats.attack_speed` |
| **Peut se fabriquer** | oui ou non | `true` | `recipe.enabled` |
| **Combien on en obtient** | de 1 à 64 | `1` | `recipe.amount` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Où ça marche**<br>Aucune carte — ne marche nulle part | Clic : choisir les cartes | `[]` | `maps` |
| **Là où le combat est interdit**<br>Activé : aussi au spawn avec pvp: deny. Dans les privés, toujours possible | oui ou non | `false` | `in-safe-zones` |
| **Vendre seulement aux enchères**<br>Activé : ni dans les boutiques à panneau ni par commande. L'acheteur ne les prend jamais | oui ou non | `true` | `auction-only` |

<a id="trap"></a>
## Objets de combat → Le piège

Fichier: `plugins/IBEconomy/pvp/trap.yml`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Combien de secondes il tient** | de 1 à 600 | `10` | `seconds` |
| **Réutilisable après, secondes** | de 0 à 100000 | `30` | `cooldown-seconds` |
| **Côté du cube, blocs**<br>5 : 3×3 à l'intérieur, 7 : 5×5 | de 3 à 11 | `5` | `size` |
| **Bloc du cube** | cliquer un objet de votre inventaire, en bas | `OBSIDIAN` | `block` |
| **L'objet en main** | cliquer un objet de votre inventaire, en bas | `NETHERITE_SCRAP` | `item` |
| **Nom** | écrire dans le chat | `{t:tp-name}` | `name` |
| **Brille** | oui ou non | `true` | `glow` |
| **Peut se fabriquer** | oui ou non | `true` | `recipe.enabled` |
| **Combien on en obtient** | de 1 à 64 | `1` | `recipe.amount` |

<a id="airdrop"></a>
## Largage

Fichier: `plugins/IBEconomy/events/airdrop.yml` → `list`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `common`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:adn-common}` | `name` |
| **Actif** | oui ou non | `true` | `enabled` |
| **Bloc de la caisse** | cliquer un objet de votre inventaire, en bas | `CHEST` | `block` |
| **Fréquence**<br>Plus que les autres — plus souvent | de 0 à 10000 | `40` | `weight` |
| **Objets différents, minimum** | de 1 à 27 | `5` | `min-items` |
| **Objets au maximum** | de 1 à 27 | `9` | `max-items` |
| **Contenu**<br>Objets, chacun avec sa chance | ouvrir et cliquer des objets de votre inventaire ; Maj + clic — quantité (et chance) | … | `items` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Où ça marche**<br>Aucune carte — ne marche nulle part | Clic : choisir les cartes | `[]` | `maps` |
| **Selon l'horaire**<br>Désactivé — seulement « Lancer maintenant » | oui ou non | `true` | `schedule` |
| **Toutes les … minutes** | de 1 à 100000 | `120` | `every-minutes` |
| **Plus un hasard, minutes**<br>Toutes les 90 et plus 30 — le prochain dans 90 à 120 minutes | de 0 à 100000 | `30` | `spread-minutes` |
| **Joueurs sur la carte, au moins** | de 1 à 1000 | `2` | `min-players` |
| **Jours**<br>Rien choisi : tous les jours | ouvrir, un clic active chacun : `MON` — lundi; `TUE` — mardi; `WED` — mercredi; `THU` — jeudi; `FRI` — vendredi; `SAT` — samedi; `SUN` — dimanche | `[]` | `days` |
| **Début**<br>Heure du serveur : 18:00 | écrire dans le chat | `00:00` | `from` |
| **Fin**<br>Heure du serveur : 22:00 | écrire dans le chat | `23:59` | `to` |
| **Dans quel monde (facultatif)**<br>Aucun — le monde normal de la carte, pas le hub | Clic : choisir les cartes | `[]` | `worlds` |
| **Pas plus près que, blocs**<br>Depuis le spawn du monde | de 0 à 1000000 | `100` | `min-distance` |
| **Pas plus loin que, blocs** | de 1 à 1000000 | `1500` | `max-distance` |
| **S'ouvre après, secondes**<br>Avant cela elle ne s’ouvre pas, le compte à rebours est au-dessus | de 0 à 100000 | `300` | `open-after-seconds` |
| **Reste, minutes** | de 1 à 10000 | `10` | `stay-minutes` |
| **Donner les coordonnées** | oui ou non | `true` | `tell-place` |
| **Rayon au-dessus** | oui ou non | `true` | `beam` |
| **Boussole en haut de l'écran**<br>Une flèche et la distance jusqu’au lieu pour les joueurs de la carte | oui ou non | `false` | `compass` |
| **Couleur de la barre** | clic — choisir dans la liste : `PINK` — Rose; `BLUE` — Bleu; `RED` — Rouge; `GREEN` — Vert; `YELLOW` — Jaune; `PURPLE` — Violet; `WHITE` — Blanc | `YELLOW` | `bar-color` |
| **Bouton de téléportation pour les admins**<br>Les admins voient dans le chat le bouton de téléportation, pas les joueurs | oui ou non | `true` | `admin-teleport` |
| **Les joueurs l'appellent en payant**<br>Le bouton est dans /mapevents : le joueur paie et un largage tombe sur sa carte | oui ou non | `false` | `call.enabled` |
| **Prix de l'appel** | nombre | `100` | `call.price` |
| **Devise de l'appel** | choisir une monnaie dans la liste | `rubies` | `call.currency` |
| **Pause entre appels, minutes** | nombre | `60` | `call.cooldown-minutes` |

<a id="trader"></a>
## Marchand secret → Réglages

Fichier: `plugins/IBEconomy/events/secret-trader.yml`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Où ça marche**<br>Aucune carte — ne marche nulle part | Clic : choisir les cartes | `[]` | `maps` |
| **Selon l'horaire**<br>Désactivé — seulement « Lancer maintenant » | oui ou non | `true` | `schedule` |
| **Toutes les … minutes** | de 1 à 100000 | `180` | `every-minutes` |
| **Plus un hasard, minutes**<br>Toutes les 90 et plus 30 — le prochain dans 90 à 120 minutes | de 0 à 100000 | `60` | `spread-minutes` |
| **Joueurs sur la carte, au moins** | de 1 à 1000 | `1` | `min-players` |
| **Jours**<br>Rien choisi : tous les jours | ouvrir, un clic active chacun : `MON` — lundi; `TUE` — mardi; `WED` — mercredi; `THU` — jeudi; `FRI` — vendredi; `SAT` — samedi; `SUN` — dimanche | `[]` | `days` |
| **Début**<br>Heure du serveur : 18:00 | écrire dans le chat | `00:00` | `from` |
| **Fin**<br>Heure du serveur : 22:00 | écrire dans le chat | `23:59` | `to` |
| **Dans quel monde (facultatif)**<br>Aucun — le monde normal de la carte, pas le hub | Clic : choisir les cartes | `[]` | `worlds` |
| **Nom au-dessus de la tête** | écrire dans le chat | `{t:sc-name}` | `name` |
| **Où** | clic — choisir dans la liste : `random` — À un endroit au hasard; `spots` — Aux endroits marqués | `random` | `place` |
| **Endroits marqués** | Clic : lieux sur la carte | `[]` | `spots` |
| **Pas plus près que, blocs**<br>Depuis le spawn du monde | de 0 à 1000000 | `50` | `min-distance` |
| **Pas plus loin que, blocs** | de 1 à 1000000 | `800` | `max-distance` |
| **Ce que dit le chat** | clic — choisir dans la liste : `exact` — Coordonnées exactes; `area` — À peu près où; `none` — À vous de chercher | `area` | `hint` |
| **Boussole en haut de l'écran**<br>Une flèche et la distance jusqu’au lieu pour les joueurs de la carte | oui ou non | `false` | `compass` |
| **Couleur de la barre** | clic — choisir dans la liste : `PINK` — Rose; `BLUE` — Bleu; `RED` — Rouge; `GREEN` — Vert; `YELLOW` — Jaune; `PURPLE` — Violet; `WHITE` — Blanc | `PURPLE` | `bar-color` |
| **Bouton de téléportation pour les admins**<br>Les admins voient dans le chat le bouton de téléportation, pas les joueurs | oui ou non | `true` | `admin-teleport` |
| **Reste, minutes** | de 1 à 10000 | `15` | `stay-minutes` |
| **Articles apportés**<br>À chaque fois il prend ce nombre d’articles au hasard dans la liste | de 1 à 21 | `5` | `goods-count` |
| **Tenue** | clic — choisir dans la liste : `CARTOGRAPHER` — Cartographe; `CLERIC` — Clerc; `LIBRARIAN` — Bibliothécaire; `WEAPONSMITH` — Armurier d'armes; `ARMORER` — Armurier; `BUTCHER` — Boucher; `FARMER` — Fermier; `FISHERMAN` — Pêcheur; `FLETCHER` — Fléchier; `LEATHERWORKER` — Tanneur; `MASON` — Maçon; `SHEPHERD` — Berger; `TOOLSMITH` — Forgeron d'outils; `NITWIT` — Simplet | `CARTOGRAPHER` | `profession` |

<a id="trader-goods"></a>
## Marchand secret → Articles

Fichier: `plugins/IBEconomy/events/secret-trader.yml` → `goods`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

Pour l’entrée du fichier, par exemple `totem`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Objet** | cliquer un objet de votre inventaire, en bas | `TOTEM_OF_UNDYING` | `item` |
| **Prix** | nombre | `15000` | `price` |
| **Monnaie** | choisir une monnaie dans la liste | `""` | `currency` |
| **Combien il en a** | de 1 à 10000 | `3` | `stock` |
| **Par joueur, 0 — sans limite** | de 0 à 10000 | `1` | `per-player` |
| **Fréquence**<br>Plus que les autres — plus souvent | de 0 à 10000 | `10` | `weight` |
| **Actif** | oui ou non | `true` | `enabled` |

<a id="contest"></a>
## Concours → Concours et horaires

Fichier: `plugins/IBEconomy/events/contests.yml` → `list`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `fishing`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:ctn-fishing}` | `name` |
| **Ce qui compte** | clic — choisir dans la liste : `fish` — Poissons; `ore` — Minerai; `wood` — Bois; `mobs` — Monstres; `harvest` — Cultures mûres | `fish` | `type` |
| **Minutes** | de 1 à 10000 | `10` | `minutes` |
| **Actif** | oui ou non | `true` | `enabled` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Où ça marche**<br>Aucune carte — ne marche nulle part | Clic : choisir les cartes | `[]` | `maps` |
| **Selon l'horaire**<br>Désactivé — seulement « Lancer maintenant » | oui ou non | `true` | `schedule` |
| **Toutes les … minutes** | de 1 à 100000 | `90` | `every-minutes` |
| **Plus un hasard, minutes**<br>Toutes les 90 et plus 30 — le prochain dans 90 à 120 minutes | de 0 à 100000 | `20` | `spread-minutes` |
| **Joueurs sur la carte, au moins** | de 1 à 1000 | `2` | `min-players` |
| **Jours**<br>Rien choisi : tous les jours | ouvrir, un clic active chacun : `MON` — lundi; `TUE` — mardi; `WED` — mercredi; `THU` — jeudi; `FRI` — vendredi; `SAT` — samedi; `SUN` — dimanche | `[]` | `days` |
| **Début**<br>Heure du serveur : 18:00 | écrire dans le chat | `00:00` | `from` |
| **Fin**<br>Heure du serveur : 22:00 | écrire dans le chat | `23:59` | `to` |
| **Dans quel monde (facultatif)**<br>Aucun — dans tous les mondes de la carte | Clic : choisir les cartes | `[]` | `worlds` |
| **Barre en haut**<br>La vie ou le score en haut de l’écran | oui ou non | `false` | `boss-bar` |
| **Couleur de la barre** | clic — choisir dans la liste : `PINK` — Rose; `BLUE` — Bleu; `RED` — Rouge; `GREEN` — Vert; `YELLOW` — Jaune; `PURPLE` — Violet; `WHITE` — Blanc | `YELLOW` | `bar-color` |
| **Points pour un prix, au moins**<br>Avec moins de points, pas de prix, même à la première place | de 1 à 100000 | `1` | `min-score` |

<a id="boss"></a>
## Boss → Boss et horaires

Fichier: `plugins/IBEconomy/events/boss.yml` → `list`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `wither-king`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:bon-wither-king}` | `name` |
| **Couleur du nom**<br>Rien de choisi : comme dans le nom | clic — choisir dans la liste  | — | `color` |
| **Icône** | cliquer un objet de votre inventaire, en bas | `WITHER_SKELETON_SKULL` | `icon` |
| **Actif** | oui ou non | `true` | `enabled` |
| **Niveau**<br>Visible dans le nom et la couleur de la barre. La force se règle à part | clic — choisir dans la liste : `common` — Commun; `rare` — Rare; `epic` — Épique; `legendary` — Légendaire; `mythic` — Mythique | `mythic` | `tier` |
| **Chance d'apparaître**<br>À chaque fois un boss au hasard apparaît. Nombre double : deux fois plus souvent, 0 — seulement avec le bouton de lancement | de 0 à 1000 | `10` | `chance` |
| **Quel monstre** | clic — choisir dans la liste : `ZOMBIE`; `HUSK` — Zombie momifié; `SKELETON` — Squelette; `STRAY` — Vagabond; `WITHER_SKELETON` — Wither squelette; `PIGLIN_BRUTE` — Piglin barbare; `VINDICATOR` — Vindicateur; `IRON_GOLEM` — Golem de fer; `RAVAGER` — Ravageur; `BLAZE`; `SPIDER` — Araignée; `ZOGLIN`; `WARDEN` | `WITHER_SKELETON` | `mob` |
| **Vie** | de 1 à 1000000 | `2000` | `health` |
| **Dégâts par coup** | de 0 à 1000 | `40` | `damage` |
| **Vitesse, un zombie : 0.23** | de 0.05 à 1 | `0.28` | `speed` |
| **Taille, 1 — normale** | de 0.3 à 8 | `2` | `size` |
| **Brille** | oui ou non | `true` | `glow` |
| **Minutes** | de 1 à 10000 | `12` | `minutes` |
| **Argent pour tous, selon dégâts**<br>La cagnotte commune. La moitié des dégâts — la moitié de l’argent. Les prix des places s’ajoutent | nombre | `40000` | `money` |
| **Monnaie** | choisir une monnaie dans la liste | `""` | `currency` |
| **Capacités** | ouvrir, un clic active chacun : `lightning` — Éclairs; `shockwave` — Repousse; `pull` — Attire; `fire` — Enflamme; `poison` — Poison; `minions` — Appelle des sbires; `rage` — Rage à la fin; `leap` — Saute et frappe le sol; `dash` — Fonce sur un joueur; `freeze` — Gèle, 3 s; `blind` — Aveugle, 4 s; `heal` — Se soigne de 5%; `shield` — Bouclier, 4 s; `fireballs` — Boules de feu; `blink` — Apparaît dans le dos | `[lightning, shockwave, fireballs, blink, shield, heal, minions, rage]` | `abilities` |
| **Capacité toutes les, secondes**<br>Plus le nombre est petit, plus il fait de tours | de 3 à 600 | `8` | `ability-seconds` |
| **Sbires : quel monstre** | clic — choisir dans la liste : `ZOMBIE`; `HUSK` — Zombie momifié; `SKELETON` — Squelette; `STRAY` — Vagabond; `WITHER_SKELETON` — Wither squelette; `PIGLIN_BRUTE` — Piglin barbare; `VINDICATOR` — Vindicateur; `IRON_GOLEM` — Golem de fer; `RAVAGER` — Ravageur; `BLAZE`; `SPIDER` — Araignée; `ZOGLIN`; `WARDEN` | `SKELETON` | `minions.mob` |
| **Sbires : combien** | de 0 à 20 | `3` | `minions.count` |
| **Ce qu'il tient en main**<br>Apparence seulement, dégâts inchangés | clic — choisir dans la liste : `AIR`, `IRON_SWORD`, `IRON_AXE`, `MACE`… | `AIR` | `weapon` |
| **Prix des trois places**<br>[GUIDE](GUIDE.fr.md#boss-prizes) | ouvrir | — | `prizes` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Dans quelles arènes**<br>Le boss n'arrive que dans les arènes PvP, quelle que soit la map. Aucune cochée : nulle part | Clic : choisir les cartes | `[all]` | `arenas` |
| **S'il y a plusieurs arènes** | clic — choisir dans la liste : `all` — Dans toutes à la fois; `random` — Dans une, au hasard | `all` | `start-on` |
| **Selon l'horaire**<br>Désactivé — seulement « Lancer maintenant » | oui ou non | `true` | `schedule` |
| **Toutes les … minutes** | de 1 à 100000 | `240` | `every-minutes` |
| **Plus un hasard, minutes**<br>Toutes les 90 et plus 30 — le prochain dans 90 à 120 minutes | de 0 à 100000 | `60` | `spread-minutes` |
| **Joueurs en ligne, minimum**<br>0 — même sur un serveur vide | de 0 à 1000 | `0` | `min-players` |
| **Jours**<br>Rien choisi : tous les jours | ouvrir, un clic active chacun : `MON` — lundi; `TUE` — mardi; `WED` — mercredi; `THU` — jeudi; `FRI` — vendredi; `SAT` — samedi; `SUN` — dimanche | `[]` | `days` |
| **Début**<br>Heure du serveur : 18:00 | écrire dans le chat | `00:00` | `from` |
| **Fin**<br>Heure du serveur : 22:00 | écrire dans le chat | `23:59` | `to` |
| **Joueurs en paix pendant ce temps** | oui ou non | `false` | `no-pvp` |
| **Barre en haut**<br>La vie ou le score en haut de l’écran | oui ou non | `true` | `boss-bar` |
| **Couleur de la barre** | clic — choisir dans la liste : `PINK` — Rose; `BLUE` — Bleu; `RED` — Rouge; `GREEN` — Vert; `YELLOW` — Jaune; `PURPLE` — Violet; `WHITE` — Blanc | `PURPLE` | `bar-color` |
| **Dégâts pour un prix, au moins, %**<br>Qui a fait moins n’a ni part ni prix | de 0 à 100 | `1` | `min-damage-percent` |

<a id="contest-prizes"></a>
## Concours / Boss → Prix des trois places

Fichier: `plugins/IBEconomy/events/contests.yml` → `prizes`

Pour le boss, les mêmes boutons, le fichier est `plugins/IBEconomy/events/boss.yml` → `list.<id>.prizes`. [Comment ça marche, exemples](GUIDE.fr.md#boss-prizes), [mots pour les commandes](GUIDE.fr.md#command-words).

Pour l’entrée du fichier, par exemple `1`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Récompense : argent** | nombre | `5000` | `money` |
| **Monnaie** | choisir une monnaie dans la liste | `""` | `currency` |
| **Prix : objets** | ouvrir et cliquer des objets de votre inventaire ; Maj + clic — quantité (et chance) | `[]` | `items` |
| **Commandes**<br>Exécutées par la console, %player% est le joueur : ibcase givekey %player% common 1 | Clic — ligne par ligne | `[]` | `commands` |
| **Nom du prix**<br>Si le prix est une commande : {key:rare} | écrire dans le chat | — | `text` |

<a id="deathchest"></a>
## Coffre de la mort

Fichier: `plugins/IBEconomy/events/death-chest.yml` → `list`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `death`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:dcn-death}` | `name` |
| **Actif** | oui ou non | `true` | `enabled` |
| **Bloc de la caisse** | cliquer un objet de votre inventaire, en bas | `CHEST` | `block` |
| **Fréquence**<br>Plus que les autres — plus souvent | de 0 à 10000 | `10` | `weight` |
| **Objets différents, minimum** | de 1 à 27 | `6` | `min-items` |
| **Objets au maximum** | de 1 à 27 | `10` | `max-items` |
| **Contenu**<br>Objets, chacun avec sa chance | ouvrir et cliquer des objets de votre inventaire ; Maj + clic — quantité (et chance) | … | `items` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Dans quelles arènes**<br>Le coffre n'apparaît que dans les arènes PvP. Aucune cochée : nulle part | Clic : choisir les cartes | `[all]` | `arenas` |
| **S'il y a plusieurs arènes** | clic — choisir dans la liste : `all` — Dans toutes à la fois; `random` — Dans une, au hasard | `random` | `start-on` |
| **Selon l'horaire**<br>Désactivé — seulement « Lancer maintenant » | oui ou non | `true` | `schedule` |
| **Toutes les … minutes** | de 1 à 100000 | `180` | `every-minutes` |
| **Plus un hasard, minutes**<br>Toutes les 90 et plus 30 — le prochain dans 90 à 120 minutes | de 0 à 100000 | `30` | `spread-minutes` |
| **Joueurs en ligne, minimum**<br>0 — même sur un serveur vide | de 0 à 1000 | `2` | `min-players` |
| **Jours**<br>Rien choisi : tous les jours | ouvrir, un clic active chacun : `MON` — lundi; `TUE` — mardi; `WED` — mercredi; `THU` — jeudi; `FRI` — vendredi; `SAT` — samedi; `SUN` — dimanche | `[]` | `days` |
| **Début**<br>Heure du serveur : 18:00 | écrire dans le chat | `00:00` | `from` |
| **Fin**<br>Heure du serveur : 22:00 | écrire dans le chat | `23:59` | `to` |
| **S'ouvre après, secondes**<br>Avant cela elle ne s’ouvre pas, le compte à rebours est au-dessus | de 0 à 100000 | `120` | `open-after-seconds` |
| **Reste, minutes** | de 1 à 10000 | `5` | `stay-minutes` |
| **Rayon au-dessus** | oui ou non | `true` | `beam` |

<a id="courier"></a>
## Coursier

Fichier: `plugins/IBEconomy/events/courier.yml`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Où ça marche**<br>Aucune carte — ne marche nulle part | Clic : choisir les cartes | `[]` | `maps` |
| **Dans quel monde (facultatif)**<br>Où apparaît le destinataire. Aucun — le plugin choisit lui-même | Clic : choisir les cartes | `[]` | `worlds` |
| **Monnaie** | choisir une monnaie dans la liste | `""` | `currency` |
| **Paie de base** | nombre | `100` | `pay.base` |
| **Plus par 100 blocs** | nombre | `200` | `pay.per-100-blocks` |
| **Au plus, 0 — sans limite** | nombre | `5000` | `pay.max` |
| **Pas plus près que, blocs**<br>Depuis le joueur qui a pris le colis | de 1 à 1000000 | `150` | `min-distance` |
| **Pas plus loin que, blocs** | de 1 à 1000000 | `600` | `max-distance` |
| **Temps de base, secondes** | de 0 à 100000 | `60` | `time.base-seconds` |
| **Plus de secondes par 100 blocs** | de 0 à 100000 | `30` | `time.seconds-per-100-blocks` |
| **Colis par jour, 0 — sans limite** | de 0 à 100000 | `5` | `per-day` |
| **Perdu si téléportation** | oui ou non | `true` | `lose-on-teleport` |
| **Perdu si mort** | oui ou non | `true` | `lose-on-death` |
| **Boussole en haut de l'écran**<br>Une flèche et la distance jusqu’au lieu pour les joueurs de la carte | oui ou non | `true` | `compass` |
| **Couleur de la barre** | clic — choisir dans la liste : `PINK` — Rose; `BLUE` — Bleu; `RED` — Rouge; `GREEN` — Vert; `YELLOW` — Jaune; `PURPLE` — Violet; `WHITE` — Blanc | `GREEN` | `bar-color` |
| **Bouton de téléportation pour les admins**<br>Les admins voient dans le chat le bouton de téléportation, pas les joueurs | oui ou non | `true` | `admin-teleport` |

<a id="pass"></a>
## Pass de saison

Fichier: `plugins/IBEconomy/game/pass.yml` → `pass.levels`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `1`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Pour tous : argent** | nombre | `200` | `free.money` |
| **Pour tous : devise** | choisir une monnaie dans la liste | — | `free.currency` |
| **Pour tous : objets** | ouvrir et cliquer des objets de votre inventaire ; Maj + clic — quantité (et chance) | — | `free.items` |
| **Pour tous : commandes** | Clic — ligne par ligne | — | `free.commands` |
| **Pour tous : texte du menu** | écrire dans le chat | — | `free.text` |
| **Premium : argent** | nombre | `10` | `premium.money` |
| **Premium : devise** | choisir une monnaie dans la liste | `rubies` | `premium.currency` |
| **Premium : objets** | ouvrir et cliquer des objets de votre inventaire ; Maj + clic — quantité (et chance) | — | `premium.items` |
| **Premium : commandes** | Clic — ligne par ligne | — | `premium.commands` |
| **Premium : texte du menu** | écrire dans le chat | — | `premium.text` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Unique ou par carte** | clic — choisir dans la liste : `per-map` — un par carte; `server` — un pour le serveur | `per-map` | `mode` |
| **Cartes**<br>Groupes de world-groups ou mondes. Vide : sur toutes les cartes | Clic : choisir les cartes | `[]` | `maps` |
| **Pas sur ces cartes** | Clic : choisir les cartes | `[hub]` | `disabled-maps` |
| **Nouvelle saison** | clic — choisir dans la liste : `monthly` — chaque mois; `weekly` — chaque semaine; `never` — jamais | `monthly` | `reset` |
| **XP par niveau** | de 1 à 1000000 | `100` | `xp-per-level` |
| **Permission premium**<br>Qui l'a reçoit les prix premium : group.vip | écrire dans le chat | `group.vip` | `premium-permission` |
| **Nom du premium** | écrire dans le chat | `VIP` | `premium-name` |

<a id="events"></a>
## Événements économiques

Fichier: `plugins/IBEconomy/economy/economy-events.yml` → `economy-events.list`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `double-weekend`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:ev-name-weekend}` | `name` |
| **Actif** | oui ou non | `false` | `enabled` |
| **Jours**<br>Rien choisi : tous les jours | ouvrir, un clic active chacun : `MON` — lundi; `TUE` — mardi; `WED` — mercredi; `THU` — jeudi; `FRI` — vendredi; `SAT` — samedi; `SUN` — dimanche | `[SAT, SUN]` | `days` |
| **Début**<br>Heure du serveur : 18:00 | écrire dans le chat | `00:00` | `from` |
| **Fin**<br>Heure du serveur : 22:00 | écrire dans le chat | `23:59` | `to` |
| **Argent des mobs et minerais ×** | nombre | `2` | `earnings-multiplier` |
| **Prix de vente ×** | nombre | — | `sell-multiplier` |
| **XP du pass pour quêtes ×** | nombre | `2` | `quest-xp-multiplier` |
| **Remise en boutique, %** | de 0 à 100 | — | `shop-discount` |
| **Le casino prend moins, %** | de 0 à 100 | — | `casino-edge-minus` |
| **Cartes**<br>Groupes de world-groups ou mondes. Vide : sur toutes les cartes | Clic : choisir les cartes | `[]` | `maps` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Annoncer dans le chat** | oui ou non | `true` | `announce` |

<a id="achievements"></a>
## Succès

Fichier: `plugins/IBEconomy/game/achievements.yml` → `achievements`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

Pour l’entrée du fichier, par exemple `first-money`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:ach-first-money}` | `name` |
| **Icône** | cliquer un objet de votre inventaire, en bas | `GOLD_NUGGET` | `icon` |
| **Quoi faire** | clic — choisir dans la liste : `earn-money` — Gagner de l'argent; `sell-items` — Vendre des objets; `sell-money` — Gagner en vendant; `mine` — Miner du minerai; `kill` — Tuer des mobs; `quest` — Finir des quêtes; `case-open` — Ouvrir une caisse; `auction-sell` — Vendre aux enchères; `auction-buy` — Acheter aux enchères; `daily-streak` — Jours de /daily d'affilée; `collection` — Finir des collections; `contract` — Participer aux contrats; `arena-kill` — Vaincre des joueurs dans l'arène; `duel-win` — Gagner des duels; `airdrop` — Vider des largages; `contest` — Finir sur le podium des concours; … | `earn-money` | `type` |
| **Combien**<br>Dans le nom {target} est ce nombre | nombre | `1000` | `target` |
| **Seulement ceci**<br>Bloc, mob ou caisse : DIAMOND, ZOMBIE, common. Vide : tout compte | écrire dans le chat | — | `filter` |
| **Titre**<br>Le joueur le met dans le menu. Affiché par %ibeco_title%. Vide : aucun | écrire dans le chat | — | `title` |
| **Cartes**<br>Groupes de world-groups ou mondes. Vide : sur toutes les cartes | Clic : choisir les cartes | — | `maps` |
| **Récompense : argent** | nombre | `100` | `reward.money` |
| **Monnaie** | choisir une monnaie dans la liste | — | `reward.currency` |
| **Prix : objets** | ouvrir et cliquer des objets de votre inventaire ; Maj + clic — quantité (et chance) | — | `reward.items` |
| **Commandes**<br>Exécutées par la console, %player% est le joueur : ibcase givekey %player% common 1 | Clic — ligne par ligne | — | `reward.commands` |
| **Nom du prix**<br>Si le prix est une commande : {key:rare} | écrire dans le chat | — | `reward.text` |

<a id="stickers"></a>
## Stickers

Fichier: `plugins/IBEconomy/game/stickers.yml` → `packs`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `heroes`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:stp-heroes}` | `name` |
| **Couleur** | une des 16 couleurs ou la vôtre | `&b` | `color` |
| **Icône** | cliquer un objet de votre inventaire, en bas | `SHIELD` | `icon` |
| **Prix** | nombre | `80` | `price` |
| **Monnaie** | choisir une monnaie dans la liste | `rubies` | `currency` |
| **Actif** | oui ou non | `true` | `enabled` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Pas sur ces cartes** | Clic : choisir les cartes | `[]` | `disabled-maps` |
| **Apparence après le pseudo**<br>%sticker% : le sticker | écrire dans le chat | ` %sticker%` | `format` |
| **Couleur : communs** | une des 16 couleurs ou la vôtre | `&7` | `rarities.common` |
| **Couleur : peu communs** | une des 16 couleurs ou la vôtre | `&b` | `rarities.uncommon` |
| **Couleur : rares** | une des 16 couleurs ou la vôtre | `&a` | `rarities.rare` |
| **Couleur : épiques** | une des 16 couleurs ou la vôtre | `&e` | `rarities.epic` |
| **Couleur : légendaires** | une des 16 couleurs ou la vôtre | `&6` | `rarities.legendary` |

<a id="sticker"></a>
## Stickers → un pack → vos stickers

Fichier: `plugins/IBEconomy/game/stickers.yml` → `packs.heroes.own`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | — | `name` |
| **Couleur** | une des 16 couleurs ou la vôtre | — | `color` |
| **Actif** | oui ou non | `true` | `enabled` |

<a id="boosters"></a>
## Boosters

Fichier: `plugins/IBEconomy/game/boosters.yml` → `boosters.list`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `x1_5`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:booster-name-x1_5}` | `name` |
| **Icône** | cliquer un objet de votre inventaire, en bas | `LIME_DYE` | `icon` |
| **Argent ×** | de 1 à 100 | `1.5` | `multiplier` |
| **Minutes** | de 1 à 100000 | `30` | `minutes` |
| **Prix** | nombre | `5000` | `price` |
| **Monnaie** | choisir une monnaie dans la liste | `""` | `currency` |
| **Pour toute la carte** | oui ou non | `false` | `global` |
| **Permission**<br>Visible seulement pour ceux qui l'ont. ! devant : pour ceux qui ne l'ont pas. Vide : tous | écrire dans le chat | — | `permission` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Ce qu'il augmente** | ouvrir, un clic active chacun : `earnings` — mobs et minerais; `sell` — /sell; `jobs` — métiers | `[earnings, sell, jobs]` | `applies-to` |
| **Le sien et le commun s'additionnent** | oui ou non | `true` | `stack` |
| **Argent au trésor** | oui ou non | `true` | `to-treasury` |

<a id="promo"></a>
## Codes promo

Fichier: `plugins/IBEconomy/config.yml` → `promo-codes.codes`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Récompense : argent** | nombre | — | `amount` |
| **Monnaie** | choisir une monnaie dans la liste | — | `currency` |
| **Prix : objets** | ouvrir et cliquer des objets de votre inventaire ; Maj + clic — quantité (et chance) | — | `items` |
| **Commandes**<br>Exécutées par la console, %player% est le joueur : ibcase givekey %player% common 1 | Clic — ligne par ligne | — | `commands` |
| **Utilisations au total**<br>0 : sans limite | nombre | — | `uses` |
| **Par joueur, 0 — sans limite** | de 1 à 1000 | — | `per-player` |
| **Jusqu'au**<br>Par exemple 2027-01-31. Vide : toujours | écrire dans le chat | — | `expires` |
| **Permission**<br>Visible seulement pour ceux qui l'ont. ! devant : pour ceux qui ne l'ont pas. Vide : tous | écrire dans le chat | — | `permission` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |

<a id="announce"></a>
## Annonces payantes

Fichier: `plugins/IBEconomy/shops/announce.yml`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Cartes**<br>Groupes de world-groups ou mondes. Vide : sur toutes les cartes | Clic : choisir les cartes | `[]` | `maps` |
| **Pas sur ces cartes** | Clic : choisir les cartes | `[hub, lobby, spawn]` | `disabled-maps` |
| **Prix** | nombre | `1500` | `price` |
| **Monnaie** | choisir une monnaie dans la liste | `""` | `currency` |
| **Un joueur toutes les, min** | nombre | `10` | `cooldown-minutes` |
| **Entre deux, s** | nombre | `60` | `pause-seconds` |
| **Lettres, minimum** | nombre | `5` | `min-length` |
| **Lettres, maximum** | nombre | `120` | `max-length` |
| **Liens autorisés** | oui ou non | `false` | `links` |
| **Son** | écrire dans le chat | `BLOCK_NOTE_BLOCK_PLING` | `sound` |
| **Apparence**<br>%player% : qui, %text% : le texte | Clic — ligne par ligne | … | `format` |

<a id="smith"></a>
## Forgeron

Fichier: `plugins/IBEconomy/shops/smith.yml`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Cartes**<br>Groupes de world-groups ou mondes. Vide : sur toutes les cartes | Clic : choisir les cartes | `[]` | `maps` |
| **Pas sur ces cartes** | Clic : choisir les cartes | `[hub, lobby, spawn]` | `disabled-maps` |
| **Monnaie** | choisir une monnaie dans la liste | `""` | `currency` |
| **Réparation** | oui ou non | `true` | `repair.enabled` |
| **Prix de réparation**<br>Réparation complète par matériau : IRON, DIAMOND, ELYTRA | ouvrir : une valeur pour chaque privilège | … | `repair.prices` |
| **Plus cher par niveau d'enchantement, %** | nombre | `5` | `repair.percent-per-enchant-level` |
| **Pas moins de** | nombre | `10` | `repair.min-price` |
| **Enchantement** | oui ou non | `true` | `enchant.enabled` |
| **Prix des enchantements**<br>Prix du niveau 1 ; le 2 coûte le double. 0 : pas en vente | ouvrir : une valeur pour chaque privilège | … | `enchant.prices` |
| **Niveau maximum**<br>sharpness 7 : plus que dans le jeu. Rien : comme dans Minecraft | ouvrir : une valeur pour chaque privilège | `[]` | `enchant.max-level` |
| **Pas en vente** | Clic — ligne par ligne | `[binding_curse, vanishing_curse]` | `enchant.disabled` |

<a id="drinks"></a>
## Boissons → Boissons

Fichier: `plugins/IBEconomy/shops/drinks.yml` → `sections.drinks.items`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `lemonade`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:dr-lemonade}` | `name` |
| **Couleur** | une des 16 couleurs ou la vôtre | `&e` | `color` |
| **Icône** | cliquer un objet de votre inventaire, en bas | `POTION` | `icon` |
| **Prix** | nombre | `150` | `price` |
| **Monnaie** | choisir une monnaie dans la liste | — | `currency` |
| **Attente, s** | nombre | `30` | `cooldown-seconds` |
| **Effets** | ouvrir : choisir effets, niveaux et secondes | `[speed;1;480]` | `effects` |
| **Actif** | oui ou non | `true` | `enabled` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Cartes**<br>Groupes de world-groups ou mondes. Vide : sur toutes les cartes | Clic : choisir les cartes | `[]` | `maps` |
| **Pas sur ces cartes** | Clic : choisir les cartes | `[hub, lobby, spawn]` | `disabled-maps` |
| **Cette section est active** | oui ou non | `true` | `sections.drinks.enabled` |

<a id="vapes"></a>
## Boissons → Vapes

Fichier: `plugins/IBEconomy/shops/drinks.yml` → `sections.vapes.items`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `mint`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:dr-vape-mint}` | `name` |
| **Couleur** | une des 16 couleurs ou la vôtre | `&b` | `color` |
| **Icône** | cliquer un objet de votre inventaire, en bas | `BREEZE_ROD` | `icon` |
| **Prix** | nombre | `300` | `price` |
| **Bouffées par vape** | de 1 à 10000 | `20` | `puffs` |
| **Monnaie** | choisir une monnaie dans la liste | — | `currency` |
| **Attente, s** | nombre | `60` | `cooldown-seconds` |
| **Effets** | ouvrir : choisir effets, niveaux et secondes | `[speed;1;300, slow_falling;1;30]` | `effects` |
| **Actif** | oui ou non | `true` | `enabled` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Cartes**<br>Groupes de world-groups ou mondes. Vide : sur toutes les cartes | Clic : choisir les cartes | `[]` | `maps` |
| **Pas sur ces cartes** | Clic : choisir les cartes | `[hub, lobby, spawn]` | `disabled-maps` |
| **Les vapes sont en vente**<br>Activé : le /shop de Survie reçoit la catégorie « Vapes ». À éviter sur les serveurs avec des enfants | oui ou non | `false` | `sections.vapes.enabled` |
| **Aussi dans le menu /drinks** | oui ou non | `false` | `sections.vapes.in-drinks` |

<a id="storage"></a>
## Entrepôt personnel

Fichier: `plugins/IBEconomy/shops/storage.yml` → `pages`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Prix** | nombre | — | `price` |
| **Monnaie** | choisir une monnaie dans la liste | — | `currency` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Cartes**<br>Groupes de world-groups ou mondes. Vide : sur toutes les cartes | Clic : choisir les cartes | `[]` | `maps` |
| **Pas sur ces cartes** | Clic : choisir les cartes | `[hub, lobby, spawn, anarchy]` | `disabled-maps` |
| **Interdits**<br>SPAWNER, *SHULKER_BOX (* : toutes lettres) | Clic — ligne par ligne | `[]` | `blocked` |
| **Pages offertes aux rangs** | ouvrir : une valeur pour chaque privilège | … | `gift-pages` |
| **Vider à la remise à zéro** | oui ou non | `false` | `clear-on-wipe` |

<a id="casino"></a>
## Casino

Fichier: `plugins/IBEconomy/game/casino.yml` → `casino`

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `enabled`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Monnaie** | choisir une monnaie dans la liste | — | `currency` |
| **Mise minimale** | nombre | — | `min` |
| **Mise maximale** | nombre | — | `max` |
| **Frais sur l'argent, %**<br>Va à la trésorerie. 0 — aucun | de 0 à 100 | — | `fee-percent` |
| **Le casino garde, %** | de 0 à 100 | — | `house-edge` |
| **Parties par jour**<br>0 : sans limite | nombre | — | `daily-plays` |
| **Mises ouvertes à la fois** | nombre | — | `max-open` |
| **La mise attend, min** | nombre | — | `expire-minutes` |
| **Le défi attend, s** | nombre | — | `expire-seconds` |
| **Manche, s** | nombre | — | `duration-seconds` |
| **Attendre le second, min** | nombre | — | `wait-minutes` |
| **Joueurs maximum** | nombre | — | `max-players` |
| **Temps pour choisir, s** | nombre | — | `pick-seconds` |
| **Temps pour miser, s** | nombre | — | `betting-seconds` |
| **Entre manches, s** | nombre | — | `round-seconds` |
| **Vitesse** | nombre | — | `speed` |
| **Multiplicateur maximum** | nombre | — | `max-multiplier` |
| **Le rouge paie ×** | nombre | — | `payout-red` |
| **Le noir paie ×** | nombre | — | `payout-black` |
| **Le vert paie ×** | nombre | — | `payout-green` |
| **Mines au départ** | de 1 à 24 | — | `default-mines` |
| **Annoncer les mises dès** | nombre | — | `broadcast-bet` |
| **Boutons de mise** | Clic — ligne par ligne | — | `quick-bets` |
| **Jouer aussi par commande** | oui ou non | — | `play-by-command` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Limite de pertes par jour**<br>0 : sans limite | nombre | `0` | `daily-loss-limit` |
| **Annoncer les gains dès** | nombre | `10000` | `broadcast-win` |
| **Pas de jeu entre doubles comptes** | oui ou non | `true` | `block-alts` |
| **Miser des rubis** | oui ou non | `false` | `allow-extra-currencies` |
| **Pas sur ces cartes** | Clic : choisir les cartes | `[hub]` | `disabled-maps` |

<a id="slots"></a>
## Casino → Machines à sous : symboles

Fichier: `plugins/IBEconomy/game/casino.yml` → `casino.slots.symbols`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Objet** | cliquer un objet de votre inventaire, en bas | — | `item` |
| **Fréquence (poids)**<br>Plus que les autres : sort plus souvent | nombre | — | `weight` |
| **Trois identiques : mise ×** | nombre | — | `pay3` |
| **Deux identiques : mise ×** | nombre | — | `pay2` |

<a id="clan-common"></a>
## Clans → Réglages principaux

Fichier: `plugins/IBEconomy/clans/clans.yml`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Prix du clan** | nombre | `10000` | `create.price` |
| **Nom : minimum** | de 1 à 32 | `3` | `create.name-min` |
| **Nom : maximum** | de 1 à 32 | `16` | `create.name-max` |
| **Tag : minimum** | de 1 à 16 | `2` | `create.tag-min` |
| **Tag : maximum** | de 1 à 16 | `5` | `create.tag-max` |
| **Mots interdits** | Clic — ligne par ligne | … | `create.banned-words` |
| **Annoncer dans le chat** | oui ou non | `true` | `create.announce` |
| **Pas sur ces cartes** | Clic : choisir les cartes | `[hub]` | `disabled-maps` |
| **Attendre après départ, h** | nombre | `24` | `rejoin-hours` |
| **Novice, jours** | nombre | `3` | `novice-days` |
| **Invitation valable, h** | nombre | `48` | `invite-hours` |
| **Pas de dégâts entre membres** | oui ou non | `true` | `friendly-fire.protect` |
| **Le chef peut changer** | oui ou non | `true` | `friendly-fire.allow-toggle` |
| **Chat du clan** | oui ou non | `true` | `chat.enabled` |
| **Apparence du chat** | écrire dans le chat | `&8[%tag%&8] &7%role% &f%player%&8: &a%message%` | `chat.format` |
| **Maison du clan** | oui ou non | `true` | `home.enabled` |
| **Rester immobile, s** | nombre | `5` | `home.warmup-seconds` |
| **Attente, s** | nombre | `60` | `home.cooldown-seconds` |
| **Nouveau chef après, jours** | nombre | `30` | `inactive.leader-days` |
| **Dissoudre après, jours**<br>0 : jamais | nombre | `0` | `inactive.disband-days` |
| **Alliés maximum** | nombre | `3` | `alliances.max` |

<a id="clan-money"></a>
## Clans → Argent et remises à zéro

Fichier: `plugins/IBEconomy/clans/clans.yml`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Trésor du clan** | oui ou non | `true` | `bank.enabled` |
| **Cotisations** | oui ou non | `true` | `bank.fee.enabled` |
| **Cotisation tous les, jours** | nombre | `7` | `bank.fee.every-days` |
| **Cotisation maximale** | nombre | `100000` | `bank.fee.max` |
| **Pourcentage des gains** | oui ou non | `true` | `bank.percent.enabled` |
| **Pourcentage maximum** | de 0 à 100 | `10` | `bank.percent.max` |
| **Entrepôt du clan** | oui ou non | `true` | `vault.enabled` |
| **Interdits**<br>SPAWNER, *SHULKER_BOX (* : toutes lettres) | Clic — ligne par ligne | `[]` | `vault.blocked` |
| **Salaires tous les, jours** | nombre | `7` | `salaries.every-days` |
| **Salaire maximum** | nombre | `50000` | `salaries.max` |
| **Rubis du clan** | oui ou non | `true` | `rubies.enabled` |
| **Renommer le clan, rubis** | nombre | `100` | `rubies.rename-price` |
| **Icône propre, rubis** | nombre | `50` | `rubies.icon-price` |
| **Deuxième maison, rubis** | nombre | `150` | `rubies.second-home-price` |
| **Remise à zéro : garder, %** | de 0 à 100 | `0` | `wipe.keep-bank-percent` |
| **Remise à zéro : vider l'entrepôt** | oui ou non | `true` | `wipe.clear-vault` |
| **Remise à zéro : effacer maisons** | oui ou non | `true` | `wipe.clear-homes` |

<a id="clan-roles"></a>
## Clans → Rôles

Fichier: `plugins/IBEconomy/clans/clans.yml` → `roles`

Pour l’entrée du fichier, par exemple `deputy`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Ce qui est permis** | ouvrir, un clic active chacun : `vault` — entrepôt; `invite` — inviter; `kick` — exclure; `withdraw` — retirer du trésor; `sethome` — placer la maison; `settings` — réglages; `roles` — donner des rôles; `upgrade` — acheter des améliorations | … | `perms` |
| **Du trésor par jour** | nombre | `50000` | `withdraw-per-day` |

<a id="clan-levels"></a>
## Clans → Niveaux

Fichier: `plugins/IBEconomy/clans/clans.yml` → `levels`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Expérience requise** | nombre | — | `xp` |
| **Membres** | nombre | — | `members` |
| **Cases d'entrepôt** | de 0 à 54 | — | `vault` |
| **Capacité du trésor** | nombre | — | `bank` |
| **Maisons** | nombre | — | `homes` |

<a id="clan-xp"></a>
## Clans → Expérience

Fichier: `plugins/IBEconomy/clans/clans.yml` → `xp.sources`

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `sell-money`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Pour chaque** | nombre | `1000` | `each` |
| **Donne de l'expérience** | nombre | `1` | `xp` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Par joueur et par jour, max** | nombre | `100` | `daily-limit-per-player` |
| **Compter une même IP**<br>Non — tuer son propre second compte ne rapporte rien | oui ou non | `false` | `count-same-ip` |

<a id="clan-tasks"></a>
## Clans → Tâches

Fichier: `plugins/IBEconomy/clans/clans.yml` → `tasks.list`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Quoi faire** | clic — choisir dans la liste : `sell-money` — Gagner en vendant; `kill` — Tuer des mobs; `mine` — Miner du minerai; `quest` — Finir des quêtes; `online` — Minutes en ligne; `player-kill` — Tuer des joueurs; `auction-sell` — Vendre aux enchères; `daily` — Prendre la récompense du jour | — | `type` |
| **Quantité** | nombre | — | `amount` |
| **Récompense : argent** | nombre | — | `money` |
| **Donne de l'expérience** | nombre | — | `xp` |
| **Cartes**<br>Groupes de world-groups ou mondes. Vide : sur toutes les cartes | Clic : choisir les cartes | — | `maps` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Tâches par semaine** | nombre | `3` | `per-week` |

<a id="clan-boosters"></a>
## Clans → Boosters du clan

Fichier: `plugins/IBEconomy/clans/clans.yml` → `boosters.list`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `small`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Icône** | cliquer un objet de votre inventaire, en bas | `GLASS_BOTTLE` | `icon` |
| **Argent ×** | de 1 à 100 | `1.25` | `multiplier` |
| **Minutes** | de 1 à 100000 | `60` | `minutes` |
| **Prix** | nombre | `20000` | `price` |
| **Monnaie** | choisir une monnaie dans la liste | `""` | `currency` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Heures maximum** | nombre | `24` | `max-hours` |

<a id="clan-styles"></a>
## Clans → Styles de tag

Fichier: `plugins/IBEconomy/clans/clans.yml` → `tag-styles`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

Pour l’entrée du fichier, par exemple `plain`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Nom** | écrire dans le chat | `{t:cl-style-plain}` | `name` |
| **Apparence du tag**<br>%tag% : le tag | écrire dans le chat | `&8[&f%tag%&8]` | `format` |
| **Prix** | nombre | `0` | `price` |

<a id="clan-base"></a>
## Clans → Base et bouclier

Fichier: `plugins/IBEconomy/clans/clans.yml` → `base`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Bloc de base** | cliquer un objet de votre inventaire, en bas | `LODESTONE` | `block` |
| **Raids sur les cartes** | Clic : choisir les cartes | `[anarchy]` | `raid-maps` |
| **Entrée interdite aux étrangers** | oui ou non | `false` | `closed-on-raid-maps` |
| **PvP dans la base** | oui ou non | `true` | `pvp-on-raid-maps` |
| **Dette tolérée, jours** | nombre | `7` | `grace-days` |
| **Après destruction attendre, h** | nombre | `24` | `destroyed-hours` |
| **Portée de l'explosion, blocs** | nombre | `4.0` | `damage-radius` |
| **Dégâts si personne en ligne ×** | de 0 à 1 | `0.5` | `offline-damage` |
| **Durée du raid, s** | nombre | `120` | `raid-seconds` |
| **Prix de la réparation** | nombre | `10000` | `repair-price` |
| **Fonctionnement du bouclier** | clic — choisir dans la liste : `parts` — par parties; `strict` | `parts` | `shield.mode` |
| **Prix de l'heure** | nombre | `5000` | `shield.price-per-hour` |
| **Heures maximum** | nombre | `12` | `shield.max-hours` |
| **Réserve rendue en, h** | nombre | `24` | `shield.refill-hours` |
| **Pause après bouclier, h** | nombre | `24` | `shield.cooldown-hours` |
| **Pause minimale, h** | nombre | `3` | `shield.min-pause-hours` |
| **Le bouclier ferme l'entrée** | oui ou non | `true` | `shield.closes-entry` |
| **Étiquette animée, rubis** | nombre | `150` | `animated-label-price` |

<a id="clan-base-levels"></a>
## Clans → Niveaux de la base

Fichier: `plugins/IBEconomy/clans/clans.yml` → `base.levels`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Taille, blocs de large** | de 3 à 501 | — | `size` |
| **Solidité** | nombre | — | `hp` |
| **Prix** | nombre | — | `price` |
| **Entretien par semaine** | nombre | — | `upkeep` |

<a id="clan-wars"></a>
## Clans → Guerres, points, gloire

Fichier: `plugins/IBEconomy/clans/clans.yml`

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Guerres sur les cartes** | Clic — ligne par ligne | `[anarchy]` | `wars.maps` |
| **Mise minimale** | nombre | `10000` | `wars.min-stake` |
| **Mise maximale** | nombre | `1000000` | `wars.max-stake` |
| **Au trésor, %** | de 0 à 100 | `5` | `wars.tax-percent` |
| **Préparation, h** | nombre | `24` | `wars.prepare-hours` |
| **Durée de la guerre, h** | nombre | `72` | `wars.fight-hours` |
| **Victimes pour gagner** | nombre | `50` | `wars.points-to-win` |
| **Même victime comptée toutes les, min** | nombre | `10` | `wars.same-victim-minutes` |
| **Nouvelle guerre après, h** | nombre | `72` | `wars.again-hours` |
| **Points de capture sur** | Clic — ligne par ligne | `[anarchy]` | `points.maps` |
| **Durée de capture, s** | nombre | `300` | `points.capture-seconds` |
| **Revenu par heure** | nombre | `1000` | `points.income-per-hour` |
| **Points par clan** | nombre | `1` | `points.per-clan` |
| **Rayon, blocs** | nombre | `6` | `points.radius` |
| **Temple de la renommée** | oui ou non | `true` | `fame.enabled` |
| **Prix par place** | ouvrir : l’argent de chaque place | `[50000, 25000, 10000]` | `fame.prizes` |

<a id="clan-kits"></a>
## Clans → Kits du clan

Fichier: `plugins/IBEconomy/clans/clans.yml` → `kit.levels`

C’est une liste : un clic sur une entrée ouvre sa fiche, « Ajouter » en crée une nouvelle.

**La fiche d’une entrée**

Pour l’entrée du fichier, par exemple `2`:

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Objets** | ouvrir et cliquer des objets de votre inventaire ; Maj + clic — quantité (et chance) | … | `items` |

**Réglages généraux**

| Bouton | Comment le changer | Au départ | Dans le fichier |
|---|---|---|---|
| **Actif** | oui ou non | `true` | `enabled` |
| **Toutes les, h** | nombre | `24` | `every-hours` |
| **Dans le clan au moins, h** | nombre | `24` | `member-hours` |
| **Cartes**<br>Groupes de world-groups ou mondes. Vide : sur toutes les cartes | Clic : choisir les cartes | `[]` | `maps` |
