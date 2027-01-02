<p align="center"><img src="images/banner.png" alt="IB Economy" width="760"></p>

<h1 align="center">IB Economy — Guide</h1>

<p align="center">
<a href="GUIDE.md">English</a> · <a href="GUIDE.ru.md">Русский</a> · <a href="GUIDE.uk.md">Українська</a> · <a href="GUIDE.de.md">Deutsch</a> · <a href="GUIDE.es.md">Español</a> · <b>Français</b> · <a href="GUIDE.pl.md">Polski</a> · <a href="GUIDE.pt.md">Português</a> · <a href="GUIDE.tr.md">Türkçe</a> · <a href="GUIDE.zh.md">中文</a>
</p>

<p align="center">
Comment fonctionne chaque fonction et comment la configurer, étape par étape.<br>
Chaque réglage avec sa valeur par défaut : <a href="CONFIG.fr.md"><b>guide de configuration</b></a> · Aperçu : <a href="README.fr.md"><b>README</b></a>
</p>

---

<a id="contents"></a>
## Sommaire

| | | |
|---|---|---|
| **1. [Premiers pas](#getting-started)** | **6. [Protections par bloc](#block-privates)** | **11. [Top, hologrammes et écrans](#tops-and-screens)** |
| [Installation](#installation) · [Où sont les réglages](#settings-files) · [Migration](#moving-in) | **7. [Boutique de régions](#region-shop)** | [Top](#top) · [Hologrammes](#holograms) · [Accueil](#join-greeting) |
| [Qui gère l'argent](#economy-provider) · [Réseau](#network) | **8. [Trésor et impôts](#treasury-and-taxes)** | [Top public](#public-top) · [Bedrock](#bedrock) · [Placeholders](#placeholders) |
| **2. [Monnaies et cartes](#currencies-and-maps)** | [Trésor](#treasury) · [Impôts](#taxes) · [Perte à la mort](#death-loss) | **12. [Protection et outils admin](#protection-and-admin)** |
| [Monnaies](#currencies) · [Cartes](#maps) · [Hub et cartes fermées](#map-limits) · [Change](#exchange) | **9. [Jeux et communauté](#games-and-community)** | [Anti-doubles comptes](#alt-protection) · [Annulation et stats](#undo-and-stats) |
| [Argent entre cartes](#map-transfer) · [Saisons](#seasons) | [Primes](#bounties) · [Loterie](#lottery) · [Objectifs](#server-goals) | [Sauvegardes](#backups) · [Mises à jour](#update-check) |
| **3. [Payer et échanger](#paying-and-trading)** | **10. [Boutiques et dons](#shops-and-donations)** | **13. [Discord et panneau web](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Panneaux](#signs) · [Comptes](#shared-accounts) | [Boutique de dons](#donation-shop) · [Recharge](#website-top-up) | **14. [Langues, commandes, API](#languages-and-api)** |
| **4. [Banque et outils financiers](#bank-and-money-tools)** | [Abonnements](#subscriptions) | **15. [Marchands (PNJ)](#traders)** |
| [Banque](#bank) · [Billets](#banknotes) · [Prêts](#loans) · [Assurance](#insurance) | | [Boutique](#trader-shop) · [Fenêtre du villageois](#trader-merchant) · [Employés](#trader-clerks) |
| **5. [Gagner de l'argent](#earning-money)** | | **16. [Coffres et totems](#cases)** |
| [Temps de jeu](#playtime-reward) · [Quotidienne](#daily-reward) · [Mobs et minerai](#mobs-and-ore) | | [Clés](#case-keys) · [Prix](#case-prizes) · [Totems](#totems) |
| [Mines](#mines) · [/sell](#sell) · [Récompenses du top](#top-rewards) | | **17. [Casino](#casino)** · [Jeux](#casino-games) · [Limites](#casino-limits) · [Machines](#casino-slots) |
| **18. [Enchères et courrier](#auction)** · [Courrier et colis](#mail) | **19. [Quêtes](#quests)** · **20. [Pass de saison](#season-pass)** | **21. [Événements économiques](#economy-events)** |
| **22. [Menu principal](#main-menu)** · **23. [Menus personnalisés (remplace DeluxeMenus)](#custom-menus)** | **24. [Métiers](#jobs)** · **25. [Boosters](#boosters)** | **26. [Statues du top](#top-statues)** · **27. [Objets de menu](#menu-items)** · **28. [Kits : à la connexion, par commande et par clic](#join-kits)** |
| **29. [Assistant de configuration](#setup-wizard)** · **30. [Éditeur en jeu](#editor)** | **31. [Commandes d'achat](#orders)** · **32. [Bourse et historique des prix](#market)** | **33. [Boutiques : vitrine et recherche](#player-shops)** · **34. [Coffre vendeur et bâton](#sell-chests)** |
| **35. [Commandes payantes](#command-costs)** · **36. [Récompenses de vote](#votes)** | **37. [Auto-équilibrage](#auto-balance)** | **38. [Détection de dupes](#dupe-watch)** |
| **39. [Succès](#achievements)** · **40. [Collections](#collections)** | **41. [Contrats du serveur](#contracts)** · **42. [Enchères en direct](#live-auction)** | **43. [Mes stats](#my-stats)** · **44. [Cadeaux de la boutique de dons](#gifts)** |
| **45. [Caisses à la souris](#case-editor)** · **46. [Vérifier les réglages](#doctor)** | **47. [Boutiques de ShopGUI+ et EconomyShopGUI](#shop-import)** · **48. [Gestion depuis le site et rapport Discord](#web-manage)** | **49. [Wipe d'argent planifié](#wipe-schedule)** · **50. [Fichiers en dossiers, hologrammes, placeholders](#v151-files)** |
| **51. [Toutes les commandes, permissions et placeholders](#all-lists)** | **52. [Marché de dons, top kills et temps de jeu, étiquettes](#v152)** | **53. [Clans](#clan-system)** |
| **54. [Tous les hologrammes et leurs commandes](#all-holograms)** | **55. [Toutes les commandes avec exemples](#command-examples)** · **56. [Toutes les permissions : qui a quoi](#all-permissions)** | **57. [Placeholders et tags : où les écrire](#where-placeholders)** |
| **58. [Nouveautés 1.5.4 : boutiques, grades, scierie, acheteur, entrepôt](#v154)** | **59. [TAB, CMI et LuckPerms : quoi écrire et où](#tab-cmi-lp)** | **60. [1.5.4 : toutes les commandes, permissions, placeholders, actions et villageois](#v154-lists)** |
| **61. [Parcours du débutant](#newbie-path)** | [Les menus et l'horloge de la case 9 à la souris](#editor-menus) · [Des fenêtres au lieu de commandes](#windows) · [Boutique de dons et boutique de protection à la souris](#editor-shops) · [Quêtes, métiers, privilèges et prix à la souris](#editor-rewards) | [Plusieurs hubs identiques : copier une carte](#editor-copy) · [Rechercher dans les réglages](#editor-search) · [Changer la taille d'une maison, d'une mine ou d'une scierie](#editor-resize) |
| **62. [Transférer des objets entre Anarchies](#item-transfer)** | [Exemple : 4 Anarchies du début à la fin](#item-transfer-example) · [La hache dorée du plugin : comment l'obtenir](#golden-axe) | |
| **63. [Nouveau dans 1.6.0 : par où commencer](#v160)** | [Cochez d'abord les cartes](#work-maps) · [Éditeur, page 2](#editor-page-2) · [Votre propre style des nouvelles fenêtres](#window-looks) | **73. [1.6.0 : commandes, permissions, placeholders, hologrammes et villageois](#v160-lists)** |
| **64. [Arènes PvP](#pvp-arena)** | [Faire une arène en une minute](#arena-make) · [Tous les boutons d'une arène](#arena-settings) · [Le tableau de l'arène et TAB](#arena-board) · [Top, hologrammes et statues](#arena-tops) | **65. [Duels avec mise](#duels)** · [Trois duels](#duel-modes) · [Kits de duel](#duel-kits) |
| **66. [Mode combat](#combat-mode)** | [Remplacer DeluxeCombat](#replace-deluxecombat) | **72. [Sauvegarde complète](#full-backup)** |
| **67. [Événements : airdrop](#airdrop)** · **68. [Événements : marchand secret](#secret-trader)** | **69. [Événements : concours](#contests)** · **70. [Événements : boss](#boss)** · [Horaire : pareil pour l'airdrop, le marchand, les concours et le boss](#event-schedule) | **71. [Coursier](#courier)** |

> [!TIP]
> Chaque fonction s'active et se désactive dans `config.yml` (`enabled: true/false`). Depuis la 1.6.1, les réglages des grandes fonctions sont dans leurs propres fichiers : [où trouver quoi](#settings-files). Modifiez une valeur, puis `/ibe reload`. Une fonction désactivée n'enregistre pas ses commandes.

---

<a id="getting-started"></a>
## 1. Premiers pas

<a id="installation"></a>
### Installation

1. Placez `IBEconomy-<version>.jar` dans `plugins/`.
2. Installez **Vault** ou **VaultUnlocked** si vos boutiques et métiers utilisent Vault (presque tous).
3. Démarrez le serveur : `plugins/IBEconomy/` apparaît avec `config.yml`, `currencies/` et `lang/`.
4. Définissez les cartes dans `world-groups` et la langue dans `language`, puis `/ibe reload`.

> [!NOTE]
> Un autre plugin d'économie est installé (CMI, EssentialsX, EasyEco) ? Lisez d'abord [Qui gère l'argent](#economy-provider).

<a id="settings-files"></a>
### Où sont les réglages

Depuis la 1.6.1, `config.yml` fait environ un tiers de son ancienne taille. Il contient les réglages communs, les petites fonctions et les interrupteurs. Chaque grande fonction a son fichier dans un dossier :

| Dossier | Contenu |
|---|---|
| `economy/` | banque, prêts, dépôts, trésor et taxes, argent entre cartes, commandes payantes, gains |
| `shops/` | `/sell`, bourse, enchères, marché de dons, demandes d'achat, panneaux, marchands, prix et articles |
| `game/` | métiers, quêtes, passe de saison, récompense quotidienne, boosters, mines, casino, votes, kits |
| `land/` | blocs de protection et maisons |
| `interface/` | aspect des menus, boutons de `/ibmenu`, objets de menu |
| `holograms/` | hologrammes, classements, statues, prix du classement |
| `cases/` | caisses |
| `clans/` | clans |
| `admin/` | panneau web, surveillance des duplications, wipe programmé, message d'accueil, noms des commandes |

La liste complète, fichier par fichier : [référence des réglages](CONFIG.fr.md#config-files). La même liste se trouve à côté du plugin dans `FILES.txt`.

**Exemple : changer les intérêts de la banque**

1. Ouvrez `plugins/IBEconomy/config.yml` et cherchez `bank:`. Au-dessus, après la flèche, se trouve le chemin : `→ economy/bank.yml`.
2. `enabled: true` ou `false` à cet endroit active ou désactive la banque.
3. Tout le reste est dans `plugins/IBEconomy/economy/bank.yml`. Changez le nombre et enregistrez le fichier.
4. Tapez `/ibe reload`.

**Sans toucher aux fichiers :** `/ibe editor` change les mêmes réglages à la souris, et `/ibe search bank` trouve un réglage et indique son fichier.

- **Mise à jour depuis une ancienne version ?** Rien à faire : au premier démarrage, le plugin répartit lui-même vos réglages dans les fichiers. Toutes vos valeurs sont conservées. L'ancien fichier complet reste dans `backups/config/`.
- **Vous avez l'habitude de tout écrire dans `config.yml` ?** Cela fonctionne toujours : un réglage écrit là est prioritaire et passe dans son fichier à la prochaine modification ou au prochain démarrage.
- **Retour à la 1.6.0 ?** Arrêtez le serveur, prenez le `config-v53-<date>.yml` le plus récent dans `backups/config/` et mettez-le à la place de `config.yml`. La version 1.6.0 ne lit pas les nouveaux fichiers.

<a id="moving-in"></a>
### Migrer depuis un autre plugin

1. Installez IB Economy à côté de l'ancien plugin et démarrez le serveur.
2. Lancez une commande d'import :

| Commande | D'où viennent les soldes |
|---|---|
| `/ibe import cmi` · `xconomy` · `tne` | CMI, XConomy, TheNewEconomy — directement depuis leur base SQLite |
| `/ibe import easyeco` | EasyEco avec ses cartes |
| `/ibe import essentials` | `userdata` d'EssentialsX |
| `/ibe import playerpoints rubies` | PlayerPoints vers la monnaie rubies |
| `/ibe import vault <plugin>` | toute économie enregistrée dans Vault (y compris quand l'ancien plugin garde l'argent en MySQL) |

3. Vérifiez l'aperçu et confirmez avec `/ibe confirm` sous 30 secondes. Monnaie et carte possibles : `/ibe import cmi dollars survival`.
4. Retirez l'ancien plugin (ou désactivez son économie) et redémarrez.

<a id="economy-provider"></a>
### Qui gère l'argent

Un seul réglage, `economy-provider`, décide qui gère la monnaie **principale** :

| Valeur | Ce qui se passe |
|---|---|
| `ibeconomy` | IB Economy gère l'argent, s'enregistre dans Vault et prend en charge `/balance`, `/pay`, `/baltop`. **Recommandé.** |
| `CMI`, `Essentials`, `XConomy`... | Ce plugin gère la monnaie principale. IB Economy l'utilise via Vault, n'enregistre pas ses propres `/balance` et `/pay`, et apporte quand même monnaies supplémentaires, banque, billets, récompenses et placeholders. |
| `auto` | Un autre plugin d'économie s'il est trouvé, sinon IB Economy. |

<a id="network"></a>
### Réseau de serveurs (BungeeCord, Velocity)

Un seul serveur n'a besoin de rien ici. Si vos cartes sont sur des serveurs différents (le hub sur l'un, Anarchie sur l'autre), l'argent, les enchères, `/ibmail`, les commandes, les contrats, l'enchère en direct, les prix du marché, les cadeaux et les prix peuvent être communs grâce à une base MySQL. Depuis le hub, les joueurs voient les enchères et contrats de toute carte, achètent et enchérissent ; l'objet attend sur sa carte.

**[Le guide détaillé du réseau, pas à pas](NETWORK.fr.md)** : où trouver MySQL, quoi écrire sur chaque serveur (exemples prêts pour hub, Anarchie et Survie), comment déplacer les anciennes données, comment vérifier et ce que veulent dire les erreurs.

À vérifier en jeu : `/ibe network` montre tous les serveurs, `/ibe doctor` trouve les erreurs. → [CONFIG](CONFIG.fr.md#basics)

---

<a id="currencies-and-maps"></a>
## 2. Monnaies et cartes

<a id="currencies"></a>
### Monnaies

Chaque fichier de `currencies/` est une monnaie ; le nom du fichier est son id (`dollars`, `rubies`). Copiez un fichier pour ajouter une monnaie : de don, jetons, gemmes.

<details>
<summary><b>Exemple : currencies/rubies.yml</b></summary>

```yaml
name: "Ruby"
name-plural: "Rubies"
symbol: "R"
format: "{amount} {symbol}"
decimals: 0
per-world-group: false     # un solde pour tout le serveur
starting-balance: 0
max-balance: -1            # -1 = sans limite
pay: {enabled: true, tax-percent: 0, minimum: 1, cooldown-seconds: 5}
protected-from-wipes: true # un wipe exige --force
command: {name: rubies, aliases: [ruby]}
```
</details>

- Exactement une monnaie a `primary: true` : Vault, les boutiques et les métiers l'utilisent.
- `per-world-group: true` — un solde propre à chaque carte ; `false` — un seul pour tout le serveur.
- Admins : `/rubies give|take|set <joueur> <montant>` — chaque monnaie peut avoir sa propre commande. → [Tous les réglages de monnaie](CONFIG.fr.md#currency-files)

<a id="maps"></a>
### Cartes

Les mondes sont regroupés en cartes. Chaque carte a son propre solde et son propre nom :

```yaml
world-groups:
  survival_group: [survival, survival_nether, survival_the_end]
  anarchy_group: [anarchy, anarchy_nether, anarchy_the_end]
group-names:
  survival_group: "Survie"
  anarchy_group:          # un nom par langue
    en: "Anarchy"
    fr: "Anarchie"
```

- Les joueurs voient `group-names` dans le chat, les menus, sur les billets et dans les placeholders. Modifiables à tout moment.
- Les mondes non listés appartiennent à la carte `default`.
- **Ne renommez pas l'id d'un groupe** (`survival_group`) quand il contient déjà de l'argent : l'argent est stocké sous cet id.

> [!IMPORTANT]
> **L'argent reste sur sa carte.** `/pay`, les demandes de paiement, la banque et les comptes partagés fonctionnent sur la même carte, et un billet ne s'encaisse que sur la carte où il a été émis. L'argent gagné en anarchie ne se dépense pas en survie.

<a id="several-anarchies"></a>
### Plusieurs Anarchies : argent propre à chacune ou commun

Les grands serveurs ouvrent Anarchie 1, 2 et 3 pour répartir les joueurs. La règle est simple : **une ligne dans `world-groups` est une carte avec son propre argent.** À gauche le nom de la carte, entre crochets ses mondes.

**Argent propre à chaque Anarchie : chacune sur sa ligne**

```yaml
world-groups:
  anarchy1: [anarchy1, anarchy1_nether, anarchy1_the_end]
  anarchy2: [anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

**Argent commun à toutes les Anarchies : tous les mondes sur une ligne**

```yaml
world-groups:
  anarchy: [anarchy1, anarchy1_nether, anarchy1_the_end, anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

| | Lignes séparées | Une ligne |
|---|---|---|
| Argent du joueur | propre à chacune | commun |
| Banque, stock et maison du clan | propres à chacune | communs |
| Base du clan | une sur chacune | une pour toutes |
| Raids, guerres et points dans `clans/clans.yml` | `anarchy1`, `anarchy2` sont reconnues par le mot `anarchy` | `anarchy` suffit |

Si les cartes s'appellent `anarchy`, `anarchy2`, `anarchy3` (la première sans numéro), ajoutez-les vous-même dans `clans/clans.yml`, car le nom exact passe avant :

```yaml
base:
  raid-maps: [anarchy, anarchy2, anarchy3]
wars:
  maps: [anarchy, anarchy2, anarchy3]
points:
  maps: [anarchy, anarchy2, anarchy3]
```

Puis `/ibe reload`. Décidez-le avant l'arrivée des joueurs : l'argent gagné sur des cartes séparées ne s'additionne pas quand on les réunit, et une carte renommée repart avec des soldes vides. Il n'y a pas de réglage à part pour les clans : ils suivent `world-groups`. Les monnaies avec `per-world-group: false` (rubis) sont déjà communes à tout le serveur.

**Des objets d'une Anarchie à l'autre (1.5.8).** Les joueurs les transfèrent contre des rubis chez un villageois : [Transfert d'objets](#item-transfer) · [Exemple : 4 Anarchies du début à la fin](#item-transfer-example).

<a id="map-limits"></a>
### Hub et cartes fermées : ce qui marche où

Ce qui fonctionne sur une carte dépend de deux sortes de réglages. Dans les deux, une carte s'écrit comme groupe (`survival_group`), nom court (`survival`) ou nom de monde.

**1. `no-income-maps` — un réglage pour tout le plugin** (en haut de `config.yml`, `[hub]` par défaut). Sur ces cartes, l'argent de la carte (dollars) ne se gagne d'aucune façon : `/sell` et sell all, panneaux de vente, marchands sans carte propre, mobs et minerai, échange en dollars, prêts, encaissement de chèques, codes promo en dollars, la banque et les dépôts à terme. Les rubis et autres monnaies globales ne sont pas limités.

**2. `disabled-maps` — dans la section de chaque fonction.** Décide si la fonction elle-même s'ouvre sur une carte :

| Fonction | Réglage | Par défaut | Sur une carte de la liste |
|---|---|---|---|
| Enchère | `auction.disabled-maps` | `[hub]` | l'enchère ne s'ouvre pas, le joueur reçoit des boutons de cartes dans le chat ; le courrier s'ouvre, les objets se récupèrent sur leur carte |
| Quêtes | `quests.disabled-maps` | `[hub]` | les quêtes ne comptent pas ; `/quests` propose des boutons de cartes |
| Passe de saison | `pass.disabled-maps` | `[hub]` | pas de passe propre ; boutons de cartes (en `mode: server` le joueur choisit où va l'argent) |
| Casino | `casino.disabled-maps` | `[hub]` | personne ne peut jouer pour l'argent de cette carte |
| Caisses | `cases.disabled-maps` | `[hub]` | les caisses ne marchent pas pour cette carte ; une caisse posée avec une carte (`/ibcase create <id> <caisse> <carte>`) paie sur cette carte |
| Boutique de dons | `donation-shop.disabled-maps` | `[hub]` | pas de boutique propre : le joueur choisit d'abord la carte où va l'achat |
| Récompense de temps de jeu | `playtime-rewards.disabled-maps` | `[hub]` | le temps de jeu ne compte pas |
| Primes | `bounty.disabled-maps` | `[hub]` | impossible de poser une prime |
| Récompense quotidienne | `daily.disabled-maps` | `[]` | marche : au hub le joueur choisit la carte avec des boutons dans le chat ; les cartes de la liste n'apparaissent jamais dans les boutons |
| /sell | `sell.disabled-maps` | `[]` | au hub la vente est déjà fermée par `no-income-maps` |
| Mobs et minerai | `earnings.disabled-maps` | `[survival]` | autre sens : les mobs et le minerai ne paient jamais sur cette carte (une carte normale sans ce revenu) |
| Impôt sur le revenu | `income-tax.disabled-maps` | `[]` | pas d'impôt sur le revenu |

**Pourquoi deux réglages.** `no-income-maps` est un filet de sécurité : quoi qu'il arrive, pas de dollars au hub. `disabled-maps` sert au confort et se règle par fonction, car les cartes diffèrent : en Survie les mobs peuvent ne rien payer alors que l'enchère reste ouverte ; la boutique de dons peut être ouverte au hub et le casino non.

**Si votre hub ou lobby porte un autre nom** (par exemple `lobby`) :

1. `no-income-maps: [lobby]` — on n'y gagne pas d'argent.
2. Dans chaque fonction à fermer là-bas, remplacez `hub` par `lobby` dans `disabled-maps` : `auction`, `quests`, `pass`, `casino`, `cases`, `donation-shop`, `playtime-rewards`, `bounty`.
3. `/ibe reload`.

> [!IMPORTANT]
> Si vous ne faites que l'étape 1, l'enchère, les quêtes, le passe et le casino s'ouvrent quand même dans le lobby. Personne n'y reçoit d'argent, mais les joueurs voient des menus et des quêtes qui n'y comptent pas.

<a id="exchange"></a>
### Change de monnaie

`/exchange rubies dollars 5` à vos taux, seulement dans les sens autorisés :

```yaml
exchange:
  fee-percent: 0
  rates:
    rubies-dollars: 100   # 1 rubis = 100 dollars, seulement dans ce sens
```

N'autorisez pas le change dans les deux sens entre une monnaie par carte et une monnaie globale, sinon l'argent passe d'une carte à l'autre par elle.

<p align="center"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="420"></a><br><sub>/exchange — taux de change</sub></p>

<a id="map-transfer"></a>
### Argent entre cartes

Les joueurs déplacent **leur propre** argent vers une autre carte par des routes autorisées. Les frais vont au trésor.

| Commande | Ce qu'elle fait |
|---|---|
| `/mapmoney` | affiche les routes |
| `/mapmoney survival 5000` | de la carte actuelle vers Survie |
| `/mapmoney anarchy virus 5000` | depuis n'importe quelle carte |

```yaml
# plugins/IBEconomy/economy/map-transfer.yml
map-transfer:
  no-return: true     # après Anarchie → Survie, jamais Survie → Anarchie
  once: false         # true = chaque route une seule fois
  min: 100
  daily-limit: 0
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" = n'importe quelle carte
```

Pas de route, pas de transfert. → [Réglages](CONFIG.fr.md#seasons-maps-realty)

<a id="seasons"></a>
### Saisons et panthéon

Un wipe de carte tient en une commande : `/ibe reset dollars anarchy 0` (ou `all` pour toutes les cartes). Avant le wipe, le plugin :

- sauvegarde **tous** les soldes dans `backups/` (`/ibe restore <fichier>` les rétablit) ;
- enregistre le top de la carte comme saison : saison 1, 2, 3...

Anciens tops : `/halloffame anarchy`, `/halloffame anarchy 2`, `/baltop anarchy season 1`. Sur le scoreboard : `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%`.

---

<a id="paying-and-trading"></a>
## 3. Payer et échanger

<a id="pay"></a>
### /pay, demandes et menu des têtes

- `/pay <joueur> <montant> [monnaie]` ; `/pay * <montant>` — à tous les joueurs en ligne.
- Les montants à partir de `pay.confirm-above` (10 000) demandent un clic dans le menu de confirmation.
- `/pay` **sans argument** ouvre les têtes des joueurs en ligne → boutons de montant ou « Autre montant » → confirmation. Un bouton change la monnaie.
- `/payrequest <joueur> <montant>` — demander de l'argent avec les boutons **Payer / Refuser**. `/paytoggle` — bloquer les paiements entrants.
- À la connexion, le joueur voit combien d'argent est arrivé en son absence.
- Limite quotidienne de `/pay` par monnaie : `pay-limit` (activée par défaut).

<p align="center">
<a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="380"></a>
<a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="380"></a><br>
<sub>Confirmation d'un gros paiement · /history</sub>
</p>

<a id="trade"></a>
### /trade sécurisé

1. `/trade <joueur>` envoie une demande avec les boutons **[Accepter] / [Refuser]** (60 secondes).
2. Dans la fenêtre partagée, chacun a sa moitié : un clic sur un objet de l'inventaire le pose, un clic dans votre moitié le reprend. L'argent : les boutons `+montant` ou un montant libre.
3. La laine rouge/verte est votre confirmation ; tout changement réinitialise les deux.
4. L'échange n'a lieu que si **les deux** confirment. Fermer la fenêtre, se déconnecter ou arrêter le serveur rend à chacun ses objets.

L'argent est revérifié au moment de l'échange ; les mêmes protections que `/pay` s'appliquent. `trade.max-distance: 32` (`0` — partout sur la même carte).

`trade.same-map: true` — les deux joueurs doivent être sur la même carte. Si l'un part sur une autre carte, l'échange est annulé et les objets sont rendus sur leur carte.

<p align="center"><a href="images/gallery/1.1.2-trade.png"><img src="images/gallery/1.1.2-trade.png" width="620"></a><br><sub>Demande avec boutons, les deux moitiés de la fenêtre, les deux confirment</sub></p>

<a id="signs"></a>
### Panneaux de boutique

Ils s'écrivent comme dans EssentialsX :

```text
[Buy]      [Sell]     [Trade]        [SellAll]   <- ligne 1
1          16         4                          <- quantité
diamond    wheat      hand                       <- id de l'objet ou hand = objet en main
100        5          B 100 : S 60               <- prix
```

| Panneau | Qui le crée | Ce qu'il fait |
|---|---|---|
| `[Buy]` / `[Sell]` | admins (`ibeconomy.sign.create.buy` / `.sell`) | acheter au serveur / vendre au serveur, sans coffre |
| `[Trade]` | joueurs | une boutique sur un coffre ou un tonneau : clic droit achète, clic gauche vend ; le propriétaire reçoit ou paie l'argent |
| `[SellAll]` | admins (`ibeconomy.sign.create.sellall`) | vend tout l'inventaire aux prix de `shops/prices.yml` ; ligne 2 vide = tout, ou un seul objet. Fonctionne même avec `/sell` désactivé |

- Une monnaie peut suivre le prix : `100 rubies`.
- Le propriétaire voit le stock d'un clic et retire le panneau avec **Shift + clic gauche**.
- Les panneaux sont cirés ; les autres ne peuvent ni ouvrir, ni casser, ni faire exploser, ni vider par entonnoir un coffre de boutique.

<p align="center"><a href="images/gallery/1.1.2-signs.png"><img src="images/gallery/1.1.2-signs.png" width="620"></a><br><sub>Panneau serveur [Buy] · boutique joueur [Trade] sur un coffre</sub></p>

<a id="shared-accounts"></a>
### Comptes partagés et banques de clan

- `/account create <nom>`, `add <joueur>`, `deposit`, `withdraw` — un compte de clan, de ville ou d'équipe avec un propriétaire et des membres (jusqu'à `shared-accounts.max-per-player` par propriétaire).
- `/clanbank` — une banque de clan ou de ville pour **n'importe quel** plugin de clans via PlaceholderAPI. SimpleClans : `%simpleclans_clan_tag%` / `%simpleclans_is_leader%` ; Towny : `%townyadvanced_town%` / `%townyadvanced_is_mayor%`. Seuls les chefs retirent ; impôt de clan périodique en option.

<p align="center"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="420"></a><br><sub>/account — comptes partagés</sub></p>

---

<a id="bank-and-money-tools"></a>
## 4. Banque et outils financiers

<a id="windows"></a>
### Des fenêtres au lieu de commandes (1.5.7)

Avant, certaines commandes répondaient dans le chat : « tapez maintenant cette commande ». Désormais, une commande sans mots ouvre une fenêtre et tout se choisit d'un clic. Les commandes restent : qui préfère taper tape comme avant.

| Commande | Dans la fenêtre | La même chose dans le chat |
|---|---|---|
| `/termdeposit` | durées et vos dépôts, le montant, reprise anticipée | `/termdeposit open week 5000` · `/termdeposit list` |
| `/exchange` | choisir les devises et le montant, voir ce que vous recevez | `/exchange rubies dollars 5` |
| `/loan` | prendre un crédit, le rembourser | `/loan take 1000` · `/loan repay all` |
| `/lend` | prêter à un joueur, accepter, rembourser | `/lend Steve 1000 10 7` · `/lend repay` |
| `/lottery` | la cagnotte, acheter 1, 5 ou 10 billets | `/lottery buy 5` · `/lottery info` |
| `/insurance` | le prix pour chaque nombre de jours | `/insurance buy 7` |
| `/account` | comptes, membres, déposer, retirer | `/account create fam` · `/account deposit fam 100` |
| `/goal` | cotiser ; un admin y crée, remet à zéro et supprime les objectifs | `/goal give goal1 500` · `/goal create arena 50000 Arena` |
| `/bounty` | le bouton « Mettre une prime » : tête → montant | `/bounty set Steve 500` |
| `/referral` | dire qui vous a invité, voir vos récompenses | `/referral Steve` |
| `/mapmoney` | d'où, vers où et ce qui arrive | `/mapmoney virus old 500` |
| `/halloffame` · `/toprewards` | saisons passées ; prix et temps restant | `/halloffame survival 2` |
| `/coins` · `/withdraw` | changer l'argent en pièces ou en billet, et inversement | `/coins withdraw 500` · `/withdraw 500` |
| `/payrequest` · `/trade` | le joueur se choisit d'un clic sur sa tête | `/payrequest Steve 100` · `/trade Steve` |
| `/privat` | vos protections : rentrer, amis, acheter un bloc | `/privat add Steve` · `/privat help` |
| `/topkills` · `/toponline` | le classement avec périodes et cartes | `/topkills week server` |
| `/treasury` · `/eco` | admins : payer depuis le trésor, joueurs et leurs soldes | `/treasury give Steve 500` · `/eco give Steve 500` |
| `/promo` | demande le code dans le chat | `/promo NEWYEAR` |

<p align="center"><a href="images/gallery/1.5.7-windows.png"><img src="images/gallery/1.5.7-windows.png" alt="Fenêtres : objectifs du serveur, inviter des amis, argent entre les cartes, trésorerie, mes protections" width="700"></a><br><sub>Fenêtres : objectifs du serveur, inviter des amis, argent entre les cartes, trésorerie, mes protections</sub></p>

**Choisir le montant.** Il y a des montants prêts : le minimum, un quart, la moitié et tout. Un autre : « Mon montant », écrivez le nombre dans le chat. `-` annule. Le joueur est hors ligne et absent de la liste : « Écrire le pseudo ».

- **La carte** se choisit toujours avec des boutons dans le chat, comme pour `/daily` et `/exchange` depuis le hub : c'est plus rapide.
- **Des boutons pour vos menus.** `/ibe editor` → « Menus » → un bouton → « N'importe quel clic » : les nouveaux sont `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade` et `privats` (mes protections).
- **Les amis d'une protection** s'ajoutent aussi d'un clic : `/privat` → clic droit sur la protection, ou « Membres » dans son propre menu.
- **Pas de fenêtres ?** `menu.windows: false` dans `interface/menu.yml`, puis `/ibe reload` : les réponses reviennent dans le chat.

<a id="bank-or-deposit"></a>
### Banque ou dépôt à terme ?

| | Banque `/bank` | Dépôt à terme `/termdeposit` |
|---|---|---|
| Pour quoi | garder : rien n'est perdu à la mort | gagner plus |
| Reprendre | à tout moment | à la fin ; plus tôt c'est possible, mais sans bonus |
| Intérêts | petits, chaque heure, tant que le joueur joue sans être AFK | gros, une fois, à la fin : +3 % par semaine, +15 % par mois |
| Combien | selon le niveau : 10 000 · 50 000 · 250 000 | semaine : jusqu'à 100 000, mois : jusqu'à 500 000 ; trois dépôts à la fois |

La fenêtre de la banque montre les intérêts et le prochain versement. **Une banque pleine ne rapporte rien** : plus de place pour les intérêts, améliorez-la ou retirez un peu. L'horloge en bas à droite mène aux dépôts.

<a id="bank"></a>
### Banque avec intérêts

`/bank` — une épargne séparée du porte-monnaie. Les boutiques et `/pay` ne peuvent pas la dépenser.

- Intérêts toutes les `interest-interval-minutes` : épargne × `interest-percent`, mais pas plus de `max-interest`.
- Les joueurs AFK ne reçoivent rien, donc les fermes AFK ne marchent pas. Avec les valeurs par défaut, le niveau 3 rapporte au plus 400 par heure.
- `/bank upgrade` achète le niveau suivant (plus de capacité, plus d'intérêts).

```yaml
# plugins/IBEconomy/economy/bank.yml
bank:
  levels:
    1: {capacity: 10000, interest-percent: 0.2, max-interest: 20, upgrade-cost: 0}
    2: {capacity: 50000, interest-percent: 0.3, max-interest: 150, upgrade-cost: 5000}
    3: {capacity: 250000, interest-percent: 0.4, max-interest: 400, upgrade-cost: 25000}
```

<p align="center"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="420"></a><br><sub>/bank — menu de la banque</sub></p>

<a id="banknotes"></a>
### Billets et pièces

| | Billet `/withdraw` | Pièces `/coins` |
|---|---|---|
| Ce que c'est | un objet papier d'un montant fixe | de l'argent en objets d'or empilables |
| Encaisser | clic droit | `/coins deposit [hand\|all]` ou clic droit |
| Anti-duplication | chaque billet ne sert qu'une fois | le serveur compte les pièces émises et n'en accepte jamais plus |
| Par défaut | activé | désactivé |

- **Billet nominatif :** `/withdraw <montant> [monnaie] <joueur>` — seul ce joueur peut l'encaisser.
- Les deux ne s'encaissent que sur la carte où ils ont été créés.

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Dépôt à terme : combien revient et quand · billet nominatif</sub></p>

<a id="loans"></a>
### Prêts et dépôts

**Prêts du serveur** — `/loan take <montant>`, `/loan repay [montant|all]`. Dette = montant + `interest-percent`. En retard : une pénalité, `/pay` et billets bloqués, la dette est prélevée automatiquement du porte-monnaie. Les niveaux de banque plus élevés permettent de plus gros prêts ; `from-treasury: true` prête l'argent du trésor.

**Dépôts à terme** — `/termdeposit open week 5000` : l'argent est bloqué quelques jours et revient avec des intérêts. `close <id>` avant terme — sans intérêts.

**Prêts entre joueurs** — `/lend Steve 1000 10 7` propose à Steve 1000 à 10 % sur 7 jours (il rembourse 1100).

1. Steve répond avec **[Accepter] / [Refuser]** ou `/lend accept|deny` sous 2 minutes.
2. `/lend` liste les dettes dans les deux sens avec un bouton **[Rembourser]** ; `/lend repay <numéro> [montant]` rembourse en plusieurs fois.
3. Après l'échéance, la dette est prélevée automatiquement ; d'ici là, l'emprunteur ne peut pas envoyer d'argent.

<a id="insurance"></a>
### Assurance

`/insurance buy 7` — assuré, mourir ne coûte pas d'argent (voir [Perte à la mort](#death-loss)) ou coûte moins avec `cover-percent`. La prime va au trésor.

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance · /lend entre joueurs</sub></p>

→ [Réglages : prêts, dépôts, assurance](CONFIG.fr.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Gagner de l'argent

**Pas de dollars au hub.** `no-income-maps: [hub]` dans `config.yml` — sur ces cartes l'argent par carte ne se gagne pas : `/sell` et sell all, panneaux de vente, marchands sans carte propre, mobs et minerai, échange en dollars, prêts, encaissement de chèques, codes promo en dollars, la banque et les dépôts à terme. Les rubis (monnaie globale) ne sont pas limités. `[]` — aucune limite. Au hub `/exchange` propose des boutons de cartes dans le chat (`exchange.credit-maps`). → [Hub et cartes fermées](#map-limits)

<a id="playtime-reward"></a>
### Récompense de temps de jeu

Toutes les `interval-minutes` de jeu **actif**, le joueur reçoit de l'argent. Rester inactif plus de `afk-minutes` ne compte pas.

```yaml
# plugins/IBEconomy/game/playtime-rewards.yml
playtime-rewards:
  interval-minutes: 30
  disabled-maps: [hub]
  mode: best                 # best = seulement la plus grosse récompense ; all = toutes celles qui correspondent
  rewards:
    default: {permission: "", amount: 50}
    vip: {permission: "ibeconomy.reward.vip", amount: 100, maps: [survival]}
```

Chaque récompense : permission (vide — tout le monde), monnaie, montant, commandes console (`%player%`) et cartes.

<a id="daily-reward"></a>
### Récompense quotidienne

`/daily` — une récompense avec bonus de série (+50 par jour consécutif, jusqu'à 7 jours) et multiplicateurs par permission (`ibeconomy.daily.vip: 1.5`).

- Avec une monnaie par carte, la récompense va sur la carte où se trouve le joueur.
- **Au hub**, il n'y a rien à dépenser : `/daily` affiche un bouton par carte et le joueur choisit. `/daily <carte>` l'envoie directement.
- `reward-maps` limite les cartes ; `choose-map: false` affiche « indisponible ici » à la place.

**Bonus de série (1.4.5).** `daily.milestones` — récompenses en plus le jour N de la série : par défaut 7 jours — 1000, 14 jours — 3000, 30 jours — 50 rubis et une annonce. Chaque jour : `amount`, `currency` (vide — la monnaie de /daily), `commands` (`%player%`, `%streak%`), `broadcast: true`. Plus de `reset-after-hours` manquées — la série repart à 1 et les bonus se regagnent. Placeholder `%ibeco_daily_next_milestone%` — le jour du prochain bonus.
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
<sub>Au hub, /daily demande la carte · loterie, récompense quotidienne et /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Argent pour les mobs et le minerai

Activé par défaut. De l'argent par mob et par minerai, versé une fois par minute en une ligne d'historique ; la barre d'action affiche `+montant`.

- **Ne paie jamais :** mode créatif, mobs de spawners/œufs/élevage, golems, slimes divisés, minerai posé par un joueur, toucher de soie.
- `chunk-kill-limit: 30` par 10 minutes : les fermes à mobs et le farm AFK ne rapportent plus.
- `hourly-cap: 2000`, `ores-only-in-mines`, cartes où ça paie, bonus VIP (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Mines qui se régénèrent

Une boîte qui se remplit seule de minerai, par ex. au hub d'anarchie. Réservé aux admins (`ibeconomy.mine.admin`).

**Plus simple à la souris (1.5.6) :** `/ibe editor`, même dans un hub protégé. [Pas à pas](#editor-mines)

**1. Sélectionnez la zone** — au choix :

| Méthode | Comment |
|---|---|
| `/ibmine wand` | [la hache dorée](#golden-axe) du plugin : clic gauche — coin 1, clic droit — coin 2 |
| WorldEdit `//wand` | sa sélection est reprise automatiquement |
| `/ibmine pos1` / `pos2` | le bloc que vous regardez |

**2. Créez la mine** (le premier mot après `create` est son nom) :

```text
/ibmine create hub                      # mélange standard de mines.default-blocks
/ibmine create iron iron_ore            # fer uniquement
/ibmine create ores iron_ore gold_ore   # moitié-moitié
/ibmine create mix stone:70 iron_ore:30 # proportions personnalisées
/ibmine create rubies modid:ruby_ore    # les minerais de mods marchent aussi
/ibmine create hub copy                 # mode copie — une mine construite à la main
```

**3. Réglez la régénération :**

```text
/ibmine interval hub 15        # toutes les 15 minutes (0 = sans minuterie)
/ibmine percent hub 70         # ou quand 70 % sont minés
/ibmine set hub diamond_ore 10 / unset hub coal_ore
/ibmine reset hub | info hub | list | delete hub
```

> [!TIP]
> **Mode copie** — construisez la mine à la main (n'importe quels blocs, mods compris), sélectionnez-la et lancez `/ibmine create hub copy`. Chaque régénération restaure la même image. Design modifié ? Reconstruisez puis `/ibmine copy hub`. L'air dans une mine copie reste de l'air et ne compte pas comme bloc.

- La mine se remplit dès sa création ; les joueurs à l'intérieur sont remontés avant chaque régénération.
- **Ramassage automatique :** le butin va directement dans l'inventaire de celui qui a cassé le bloc — personne à côté ne peut le prendre ; ce qui ne rentre pas reste au sol pour lui seul.
- Placeholders : `%ibeco_mine_hub_reset%`, `%ibeco_mine_hub_left%`.
- Posez un [panneau](#signs) `[SellAll]` à côté de la mine : un clic vend le minerai.

<p align="center">
<a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="380"></a>
<a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="380"></a><br>
<sub>Mine mixte · mine d'un seul bloc</sub>
</p>

→ [Réglages : gains et mines](CONFIG.fr.md#earnings-and-mines)

<a id="sell"></a>
### /sell et /worth

`/sell hand|all|<objet>`, `/worth [objet]` — vendre des objets au serveur. Activé par défaut.

- Prix dans `shops/prices.yml` : prix généraux et prix propres à chaque carte (`0` — non racheté sur cette carte).
- **1.4.8 : des prix pour tous les objets de Minecraft.** `shops/prices.yml` contient environ 1200 objets : planches, blocs, nourriture, outils, meubles. Les prix partent des matières premières (bûche 0.5, fer 4, or 5, diamant 50) : un objet fabriqué vaut 90 % de ses ingrédients, donc fabriquer pour revendre plus cher est impossible. Ce que les fermes produisent facilement (pierre, bambou, ficelle, os, perles) rapporte peu. Blocs de commande, œufs d'apparition, potions, livres enchantés et shulkers ne sont pas rachetés. À la mise à jour, l'ancien `shops/prices.yml` est remplacé automatiquement par cette liste (une fois) ; l'ancien fichier est gardé sous `prices.yml.before-1.4.8`.
- **Objets usés** (1.4.8, `sell.damaged-items`) : `scaled` — prix × durabilité restante, `full` — comme neuf, `none` — non rachetés. Une shulker ou un sac avec des objets dedans n'est pas racheté.
- Les objets renommés ou enchantés ne sont pas rachetés ; `daily-limit` limite l'argent par jour.
- **Prix flottants** (désactivés par défaut) : chaque `step` objets vendus baisse le prix de `drop-percent`, jamais sous `min-percent` ; les prix remontent chaque heure.
- **Chaque carte a son propre prix flottant** (1.4.0, `floating.per-map: true`) : le blé vendu sur Anarchy baisse seulement sur Anarchy. Un [événement économique](#economy-events) peut monter les prix de `/sell` (`sell-multiplier`).

<a id="referrals"></a>
### Parrainage et codes promo

- **Parrainage :** un nouveau joueur tape `/referral <parrain>` dans sa première heure. Après 2 heures de jeu, les deux reçoivent une récompense et vos commandes s'exécutent. Des comptes de la même IP ne peuvent pas se parrainer.
- **Codes promo** (activés par défaut, aucun code tant que vous n'en ajoutez pas) : `/promo START2027` — montant, utilisations, par joueur, expiration, permission, commandes. → [Réglages](CONFIG.fr.md#more-features)

<a id="top-rewards"></a>
### Récompenses du top de la semaine et du mois

> [!TIP]
> **Plus simple à la souris (1.5.7) :** `/ibe editor` → « Quêtes, métiers, récompenses » → Prix des tops. [Pas à pas](#editor-rewards).

Tous les 7 jours, les trois joueurs ayant le plus **gagné** sur une carte reçoivent 5000 / 3000 / 1000 ; tous les 30 jours, 15000 / 9000 / 3000. Séparément sur chaque carte.

- **Gagné** = ventes, mobs et minerai, récompense quotidienne, récompenses, loterie, primes, intérêts, parrainages. Les paiements des joueurs ne comptent pas : une place ne s'achète pas. `by: balance` classe plutôt selon l'argent en fin de période.
- Les prix viennent **du trésor** ; s'il manque, le prix diminue. Renflouez-le : `/treasury add 20000 dollars anarchy`.
- Plus de places : `rewards: [10000, 5000, 3000, 1000, 500]` ; un prix quotidien : `day: {days: 1, rewards: [500]}` ; des commandes par place donnent grades ou objets.
- `/toprewards` — périodes, prix et temps restant ; `/toprewards payout week` paie maintenant (admin). Placeholder `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Exemple : top-rewards</b></summary>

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
      commands:            # une liste par place : %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Protections par bloc

> Nécessite **WorldGuard 7**. Commandes : `/privat`, `/phome`.

Un joueur pose un bloc de protection : une région WorldGuard apparaît autour, avec le joueur comme propriétaire (priorité 10). Chaque carte dans `private-blocks.maps` a ses propres réglages et mondes ; ailleurs, le bloc est un bloc normal.

<p align="center"><a href="images/gallery/1.5.2-privates.png"><img src="images/gallery/1.5.2-privates.png" width="640"></a><br><sub>Protections de tous types : propriétaire, taille, durabilité en cœurs, état anti-raid, numéro</sub></p>

### Anarchie et survie

| | Anarchie | Survie |
|---|---|---|
| Taille | un cube : 5×5×5 ... 71×71×71 | toute la hauteur du monde |
| Explosions | la TNT casse les blocs à l'intérieur (raids) | rien ne casse à l'intérieur |
| Durabilité | des cœurs, chaque explosion proche en retire 1 | aucune — les protections sont permanentes |
| Alerte raid, bouclier, protection cachée | activés | désactivés |
| Flags WorldGuard | `pvp: allow` | `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` |

Chaque option (`shield`, `hide`, `effects`, durabilité) s'active ou se désactive par carte.

### Taille et hauteur

Le bloc est le centre. `size` est la largeur et la longueur : le bloc plus `(size − 1) / 2` blocs de chaque côté. `height` fonctionne pareil vers le haut et vers le bas :

| Type | `size` | `height` | Bas + bloc + haut | Région |
|---|---|---|---|---|
| fer | 5 | 2 | 2 + 1 + 2 | 5×5×5 |
| or | 7 | 3 | 3 + 1 + 3 | 7×7×7 |
| diamant | 11 | 5 | 5 + 1 + 5 | 11×11×11 |
| émeraude | 15 | 7 | 7 + 1 + 7 | 15×15×15 |
| netherite | 71 | 35 | 35 + 1 + 35 | 71×71×71 |

**Ce qui se vend.** Sur un nouveau serveur (1.5.7), dans `/privat shop`, le fer coûte 500, l'or 1500, le diamant 5000 et l'émeraude 15000 dans l'argent de la carte ; les blocs fabriqués et minés marchent aussi. **Un serveur mis à jour garde ses prix** : ces blocs y ont le prix 0 et restent gris dans l'éditeur jusqu'à ce que vous mettiez un prix — [à la souris](#editor-shops). La netherite (71×71) s'achète seulement pour 20 rubis dans `/privat shop` ; un bloc fabriqué reste normal. Les cartes s'activent dans `/ibe editor` → Fonctions → Zones : Anarchy / Survival. Les noms des mondes sont dans `worlds`.

`height: 0` — de la bedrock au ciel (survie). Ajoutez vos propres types de bloc avec leurs tailles et prix. Une nouvelle taille s'applique aux nouvelles protections.

### Poser et jouer

- **Accroupi** — pose un bloc normal. Dans votre propre protection, le bloc est toujours normal (pour construire). `/privat toggle` — protections désactivées pour vous.
- Une protection ne chevauche jamais d'autres protections ni des régions de priorité 10+ (donnez 10 ou plus au spawn et au hub). Elle tient dans les zones de priorité inférieure.
- **Clic sur le bloc** — le menu de la protection (formulaires sur Bedrock).
- **Message d'entrée et de sortie** de vos protections — dans le chat ou la barre d'action.

### Durabilité et raids (anarchie)

- Une explosion de `damaged-by` dans un rayon de `damage-radius` (4) autour du bloc retire 1. À zéro, le bloc disparaît (sans drop) et la région est supprimée.
- Le bloc lui-même n'est jamais cassé par l'explosion, les pistons, les withers ou les endermen.
- Un impact lance un **raid** de 2 minutes : propriétaire et membres reçoivent un titre, un son et un message avec les coordonnées ; jusqu'à la fin, impossible de retirer, réparer ou activer le bouclier.
- `/privat repair` et `/privat upgrade` — contre de l'argent, versé au trésor.

### Bouclier, protections cachées, effets

| Commande | Ce qu'elle donne |
|---|---|
| `/privat shield 6` | bouclier anti-raid : pendant 6 heures les explosions ne font rien (payant, délai entre boucliers) |
| `/privat hide` | protection cachée : seuls les membres voient l'hologramme et les infos (contre des rubis) |
| `/privat holo off` · `on` | Retirer ou remettre le texte au-dessus de votre bloc. `/privat holo` — fenêtre pour choisir les lignes (propriétaire, taille, cœurs...) |
| `/privat effects` | invisibilité, résistance (rubis), célérité, vitesse, régénération, vision nocturne (argent) — 1 heure dans la protection |
| `/privat add\|remove <joueur>` | membres |
| `/phome [n]` · `/privat sethome` | téléportation vers votre protection (5 s sans bouger). À côté du bloc de protection, même sous terre : dans la même pièce (1.5.7). `/privat sethome` — votre propre point |
| `/privat shop` | acheter des blocs de protection, par ex. au hub d'anarchie. Depuis le hub : choisissez une carte, le bloc attend dans son `/ibmail` |
| `/privat give <joueur> <type>` | admin : donner des blocs de protection |

<p align="center"><a href="images/gallery/1.5.2-privat-menus.png"><img src="images/gallery/1.5.2-privat-menus.png" width="640"></a><br><sub>Boutique de zones · menu de la zone · lignes de l'étiquette · ouvrir au clan · anti-raid</sub></p>

> **Plus simple à la souris (1.5.7) :** `/ibe editor` → « Menus » → « Boutique de blocs de protection ». [Pas à pas](#editor-shops).

### Lignes de l'hologramme

`hologram.lines` par carte : `type, owner, size, durability, shield, id`. Durabilité et bouclier n'apparaissent que là où la carte les a. Sans `lines` — automatique.

<a id="privat-cleanup"></a>
### Nettoyage des protections des joueurs inactifs (1.4.4)

La carte est grande et les protections des joueurs partis depuis longtemps prennent de la place. L'admin n'a pas à chercher les blocs : une commande les trouve tous.

```text
/privat cleanup                 # protections des joueurs absents depuis 180+ jours (six mois) — seulement une liste
/privat cleanup 90              # absents depuis 90+ jours — une liste
/privat cleanup 365 survival    # absents depuis un an+, seulement en Survie — une liste
/privat cleanup 180 confirm     # les supprimer pour de vrai
```

- **D'abord une liste, puis la suppression.** Sans `confirm` rien n'est supprimé : on voit combien de protections, à qui, où (monde et coordonnées) et depuis combien de jours le propriétaire est absent. Cliquez sur la commande en fin de liste pour supprimer.
- **Ce qui est supprimé :** le bloc, sa région WorldGuard et l'enregistrement — même dans des chunks non chargés. Les joueurs en ligne et ceux que le serveur n'a jamais vus ne sont jamais touchés.
- **Rapport :** chaque protection supprimée est notée dans `plugins/IBEconomy/cleanup/privates.log`.
- **Nettoyage automatique** — désactivé par défaut. `private-blocks.cleanup.auto: true` — une fois par jour, les protections des joueurs absents depuis `auto-days` jours (365 = un an) sont supprimées.
- Permission : `ibeconomy.privat.admin`.

```yaml
# plugins/IBEconomy/land/private-blocks.yml
private-blocks:
  cleanup:
    command-days: 180    # /privat cleanup sans jours = 180
    auto: false          # true — nettoyage automatique une fois par jour
    auto-days: 365       # automatique : protections des joueurs absents depuis un an
```

→ [Tous les réglages des protections](CONFIG.fr.md#block-privates)

---

<a id="region-shop"></a>
## 7. Boutique de régions

> Nécessite **WorldGuard 7** (WorldEdit pour la sélection).

**Plus simple à la souris (1.5.6) :** marquez la maison avec [la hache dorée du plugin](#golden-axe) et choisissez le prix dans l'éditeur, sans commandes WorldGuard. [Pas à pas](#editor-realty)

Vendez ou louez des régions prêtes (maisons) contre l'argent de leur carte :

```text
//wand                                    (sélectionnez la maison)
/rg define house1
/realty add house1 sale 50000             # vente définitive
/realty add house2 rent 5000 7            # location : 5000 pour 7 jours
/realty add house3 sale 300 rubies        # autre monnaie
```

| Qui | Commandes |
|---|---|
| Joueurs | `/realty` — menu (vert — à vendre, jaune — à louer, vert clair — à vous) ; `/realty list` ; `buy\|rent\|extend <région>` ; `my`, `info`, `tp`, `sell` |
| Admins | `/realty free <région>` — expulser ; `/realty remove <région>` — retirer du marché |

- L'acheteur devient le seul propriétaire WorldGuard ; la protection WG habituelle s'applique.
- La location se termine seule ; un rappel arrive `warn-hours` avant. L'argent des ventes et locations va au trésor.

<p align="center">
<a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="380"></a>
<a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="380"></a><br>
<sub>Menu /realty · /realty list et info</sub>
</p>


<a id="realty-cleanup"></a>
### Maisons des propriétaires inactifs (1.4.4)

Une maison achetée appartient au propriétaire pour toujours. Mais s'il n'est pas venu depuis six mois ou plus, l'admin peut la reprendre et la remettre en vente — le propriétaire récupère une partie du prix.

```text
/realty cleanup                 # maisons achetées des propriétaires absents depuis 180+ jours — seulement une liste
/realty cleanup 365             # absents depuis un an+ — une liste
/realty cleanup 200 virus       # 200+ jours, seulement sur Virus — une liste
/realty cleanup 180 confirm     # les reprendre pour de vrai
/realty cleanup 90              # refusé : au moins min-days (180)
```

- **Pas moins de six mois.** La commande refuse moins de `min-days` (180) jours.
- **D'abord une liste, puis la reprise.** Sans `confirm` on voit la région, le propriétaire, les jours d'absence et le remboursement.
- **Ce qui se passe :** la maison est remise en vente à son prix, le propriétaire n'est plus propriétaire de la région WorldGuard et **`refund-percent` % du prix (75 par défaut)** va sur son solde de la carte de la maison. `refund-percent: 50`, `40`, `0` — n'importe quel nombre.
- **Les maisons louées ne sont pas touchées** — la location finit d'elle-même.
- **Rapport :** `plugins/IBEconomy/cleanup/realty.log`.
- **Nettoyage automatique** — désactivé par défaut. `realty.cleanup.auto: true` — une fois par jour, les maisons des propriétaires absents depuis `auto-days` jours (365 = un an) sont reprises.
- Permission : `ibeconomy.realty.admin`.

```yaml
# plugins/IBEconomy/land/realty.yml
realty:
  cleanup:
    command-days: 180    # /realty cleanup sans jours = 180
    min-days: 180        # impossible de mettre moins
    refund-percent: 75   # quel % du prix revient au propriétaire (0 — rien)
    auto: false          # true — nettoyage automatique une fois par jour
    auto-days: 365       # automatique : maisons des propriétaires absents depuis un an
```

---

<a id="treasury-and-taxes"></a>
## 8. Trésor et impôts

<a id="treasury"></a>
### Trésor

Impôts, frais et pertes s'accumulent dans le trésor au lieu de disparaître. Il peut financer des prix et des prêts.

| Commande | Ce qu'elle fait |
|---|---|
| `/treasury` | l'argent du trésor sur chaque carte |
| `/treasury give <joueur> <montant>` | verser un prix (admin) |
| `/treasury take <montant>` | retirer de l'argent (admin) |
| `/treasury add <montant> [monnaie] [carte]` | ajouter de l'argent (admin) |

`collect.<source>: false` — cet argent quitte simplement l'économie. → [Réglages](CONFIG.fr.md#treasury-and-taxes)

<a id="taxes"></a>
### Impôts

| Impôt | Fonctionnement | Par défaut |
|---|---|---|
| **Sur le revenu** | un pourcentage de revenus choisis (mobs, minerai, ventes...) | désactivé |
| **Sur la fortune** | un pourcentage de la part au-dessus d'un seuil (1 000 000 à 0,5 % → un solde de 3 000 000 paie 10 000) | désactivé |
| **D'inactivité** | les absents depuis 60 jours perdent 5 % par jour, jamais sous 1000 | désactivé |
| **Sur les transferts** | par monnaie, `pay.tax-percent` | 0 % |

Exonération : `ibeconomy.tax.exempt`.

<a id="death-loss"></a>
### Perte d'argent à la mort

Désactivée par défaut, seulement sur les cartes indiquées (l'anarchie !). Le joueur perd `percent` de son porte-monnaie : au **tueur**, en **billet** au sol, au **trésor** ou nulle part. Exemptés : `ibeconomy.deathloss.exempt` et les assurés.

---

<a id="games-and-community"></a>
## 9. Jeux et communauté

<a id="bounties"></a>
### Primes

`/bounty set <joueur> <montant>` — celui qui tue la cible touche la prime. Des frais vont au trésor ; les primes non réclamées reviennent à leurs auteurs après 7 jours. `/bounty list` — un menu.

<a id="lottery"></a>
### Loterie et pile ou face

- **Loterie** — `/lottery buy [nombre]`, un tirage toutes les 24 heures, une cagnotte par carte, une part au trésor. Moins de 2 joueurs — la cagnotte est reportée.
- **Pile ou face** — depuis 1.3.3 dans le [casino](#casino) : un tableau de paris, des défis, et aussi jackpot, crash, roulette et plus.

<a id="server-goals"></a>
### Objectifs du serveur

Les joueurs cotisent ensemble : `/goal` affiche des barres de progression, `/goal give fountain 500` contribue. Une fois l'objectif atteint, tout le monde reçoit un message et vos commandes s'exécutent.

```text
/goal create fountain 100000 &bFontaine au spawn
/goal addcmd fountain broadcast La fontaine est construite ! Merci !
/goal reset fountain | clearcmd fountain | delete fountain
```

---

<a id="shops-and-donations"></a>
## 10. Boutiques et dons

<a id="donation-shop"></a>
### Boutique de dons

> **Plus simple à la souris (1.5.7) :** `/ibe editor` → « Menus » → « Boutique de dons ». [Pas à pas](#editor-shops).

`/donateshop` — un menu issu de `shops/shop.yml`. Chaque article : emplacement, icône, nom, description (`%price%`), prix, monnaie, commandes console (`%player%`, `%uuid%`), permission et `once` (un achat par joueur). Textes dans la langue du joueur : `{t:clé}` — une ligne de `lang/*.yml`, `{key:<modèle>}` — le nom de la clé de cette caisse. Les clés de caisses en boutique sont physiques (`... 1 item`).

**Une boutique par carte (1.3.4).** `shops:` dans `shops/shop.yml` contient une boutique par carte : `shops.default` — clés et kits pour chaque carte sans section propre, avec le nom de la carte dans le titre ; ajoutez `shops.virus:` etc. pour une carte à part. L'argent est pris sur la carte de la boutique. `/donateshop virus`, un bouton `shop:virus` ou `/ibholo create shop virus` ouvrent la boutique de Virus de partout ; ce qui est acheté au hub pour une autre carte attend que le joueur y entre (`delivery: map`, grades — `delivery: now`). `donation-shop.disabled-maps: [hub]` — `shops.default` ne s'y ouvre pas. Un ancien `shops/shop.yml` (juste `items`) est converti tout seul au démarrage : vos articles vont dans `shops.default`, la boutique du hub est ajoutée, l'ancien fichier est gardé en `shop-old.yml`.

**Boutiques nommées, articles par grade et réductions (1.3.5).** En plus des boutiques de carte, `shops:` accepte des boutiques de n'importe quel nom : `shops.vip:` avec `map: anarchy` est une seconde boutique sur Anarchy (sans `map:` — la carte où se trouve le joueur). Elle s'ouvre avec `/donateshop vip`, un bouton ou PNJ `shop:vip` (`/ibtrader set <id> action shop:vip`, depuis Citizens `ibe open %player% shop:vip`) ou un hologramme `/ibholo create shop vip`. Tab ne propose que les boutiques que le joueur peut ouvrir.
- `permission` / `permission-name` sur la boutique — qui peut l'ouvrir ; les autres voient « Cette boutique est réservée à VIP ».
- `permission` / `permission-name` sur un article — visible avec « 🔒 Réservé à Legend » dans sa description, impossible à acheter. `hide-locked: true` sur la boutique les cache à la place (désactivé par défaut).
- `owned-permission: "group.vip"` — qui l'a déjà voit « ✔ Vous l'avez déjà » et ne paie pas deux fois (utilisé par les grades du hub).
- `once: true` — après l'achat l'article affiche « ✔ Acheté ».
- `discounts: {"group.vip": 5, "group.legend": 15}` sur une boutique ou un article — la plus grande réduction du joueur compte, l'ancien prix est barré. Au hub c'est une réduction sur le grade suivant.
Le nouveau `shops/shop.yml` contient des exemples : `vip` (VIP seulement, avec un article réservé à Legend), `legend` (articles uniques), `mixed` (pour tous, articles pour VIP, Premium, Legend, réductions par grade). Les exemples sont ajoutés une fois tout seuls à un `shops/shop.yml` existant (`vip` et `mixed` sur `anarchy`, `legend` sur `survival` — adaptez `map:` à vos cartes ou retirez-le) ; vos boutiques restent, les exemples supprimés ne reviennent pas. La boutique du hub reçoit aussi une fois la réduction sur le grade suivant et « Vous l'avez déjà », si elle vend les grades standard ; vos prix restent.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Boutique des grades : un article par grade</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Modèles d'hologramme shop-vip, shop-legend et shop-mixed</sub></p>

**Votre boutique en 4 étapes (1.3.6).**
1. Dans `shops/shop.yml`, copiez une boutique nommée (par exemple `mixed`) sous `shops:` et renommez-la, par exemple `prizes:` ; réglez `map:`, `title: "&aPrix · %map%"` et vos articles.
2. `/ibe reload` — le plugin crée tout seul le modèle d'hologramme `shop-prizes` dans `holograms/holograms-templates.yml` (le titre vient de la boutique, le clic l'ouvre). Changez-y couleurs, icône et lignes comme pour tout modèle.
3. Posez-le : `/ibholo create shop-prizes`.
4. Une boutique sans son propre `map:` s'ouvre sur la carte où se trouve le joueur. Pour la vendre depuis le hub pour une carte choisie, ajoutez la carte : `/ibholo create shop-prizes anarchy` — l'hologramme montre Anarchy et ouvre la boutique avec l'argent d'Anarchy (les achats sont livrés sur Anarchy). Pareil avec `/donateshop prizes anarchy` ou un bouton `shop:prizes:anarchy`.
4. Ou reliez la boutique autrement : bouton `/ibholo create button shop:prizes` (affiche « Prix »), PNJ `/ibtrader set <id> action shop:prizes`, Citizens et autres plugins de PNJ — commande console `ibe open %player% shop:prizes`, ou `/donateshop prizes`.
Un modèle est créé une fois : supprimé, il ne revient pas (liste `shop-templates-made` à la fin de `holograms/holograms-templates.yml` ; retirez le nom pour le recréer).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Boutique de dons · prêts</sub></p>

**Promotions (1.4.0).** Sur un article de `shops/shop.yml` :

- `sale: {percent: 30, until: "2026-12-31 23:59"}` — une promo jusqu'à cette heure (sans `until` — toujours) ; la description montre « Promo -30% (fin dans …) ».
- `stock: 100` — seulement 100 pièces pour tout le serveur ; la description montre « Restant : 37/100 », puis « Épuisé ».

Sur une boutique : `daily-deal: {percent: 20}` — chaque jour un article de la boutique (le même pour tous) est l'**offre du jour** à -20%.

Le joueur reçoit la plus grande de : sa remise de rang, une promo, l'offre du jour, le `shop-discount` d'un [événement économique](#economy-events).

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
### Recharge depuis le site

Votre boutique (Tebex, EasyDonate, votre propre site) ne vend que la monnaie de don ; grades et kits s'achètent en jeu dans `/donateshop`. Définissez la commande console :

```text
ibtopup {player} {amount} {payment_id}
```

- Seuls la console ou RCON peuvent l'exécuter ; personne n'a `ibeconomy.topup`, même pas les OP.
- Un même id de paiement n'est **jamais livré deux fois**.
- `bonus: {1000: 10, 5000: 20}` — +10 % à partir de 1000, +20 % à partir de 5000.
- Variante : `eco give {name} 100 rubies order:{id}`.

<a id="subscriptions"></a>
### Paiements récurrents

Tous les `every-days` jours, les joueurs ayant `permission` (vide — tout le monde) paient `amount` + `per-unit` × un nombre issu d'un placeholder — par exemple une **taxe pour chaque protection par bloc** (`%ibeco_privat_count%`, sans PlaceholderAPI) ou une cotisation VIP. Rien à payer (0 protection) — rien n'est prélevé et aucun message. Pas assez d'argent — le joueur reçoit un message dans sa langue, les commandes `on-fail` s'exécutent (par exemple retirer un grade), nouvel essai après `retry-hours`. `name: "{t:sub-name-privat-tax}"` — le nom depuis lang dans la langue du joueur (« Taxe de protection »), ou le vôtre. `/subscriptions` montre ce qui sera prélevé. Les protections s'achètent pour toujours — c'est une taxe facultative, désactivée par défaut.

<details>
<summary><b>Exemple : taxe sur les protections par bloc</b></summary>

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
50$ par semaine pour chaque protection par bloc du joueur ; aucune protection — rien à payer.
</details>

**1.4.3 : quelle carte paie.** Dans le hub (`no-income-maps`) rien n'est prélevé et aucun message « non payé » — le paiement attend que le joueur entre sur une carte. `maps: [survival]` — toujours prélever sur le solde de Survie, où que soit le joueur. Avec deux cartes (`maps: [survival, anarchy]`) le paiement reste unique : sur la carte où est le joueur, sinon sur la première. Des protections différentes sur des cartes différentes avec des prix différents — créez deux paiements, chacun avec sa carte :

<details>
<summary><b>Exemple : taxe différente sur deux cartes</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
subscriptions:
  enabled: true
  list:
    tax-survival:
      name: "Taxe de protection (Survie)"
      amount: 100
      every-days: 7
      maps: [survival]
    tax-anarchy:
      name: "Taxe de protection (Anarchie)"
      amount: 50
      every-days: 7
      maps: [anarchy]
```
Tous les 7 jours, 100$ sont prélevés sur le solde de Survie et 50$ sur celui d'Anarchie, séparément.
</details>

---

<a id="tops-and-screens"></a>
## 11. Top, hologrammes et écrans

<a id="top"></a>
### Top

`/baltop [monnaie] [carte]` — un menu avec des têtes (ou `text` dans le chat). Les meilleurs de la semaine et du jour sont sur des [hologrammes](#holograms).

> [!TIP]
> **Masquer les admins du top :** donnez `ibeconomy.top.exempt` — ils disparaissent de `/baltop`, des placeholders et du panneau web ; leur argent n'est pas touché. `*` inclut cette permission, donc un propriétaire avec `*` la met explicitement à `false` pour rester dans le top.

<p align="center">
<a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="380"></a>
<a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="380"></a><br>
<sub>/baltop · /baltop anarchy text</sub>
</p>

<a id="holograms"></a>
### Hologrammes

Intégrés (TextDisplay, sans plugin d'hologrammes), autant que vous voulez, sur n'importe quelle carte. Placez-vous à l'endroit voulu et choisissez un modèle.

<a id="hologram-templates"></a>

➡ [Tous les hologrammes et leurs commandes](#all-holograms)
**Modèles** — `/ibholo templates` les liste tous :

| Modèle | Affiche | Exemple |
|---|---|---|
| `top` · `week` · `day` | les plus riches · meilleurs gains de la semaine · du jour | `/ibholo create top` |
| `tops` | fait défiler les trois toutes les 8 secondes | `/ibholo create tops anarchy` |
| `mine` | minerai restant avec barre, minuterie de remplissage | `/ibholo create mine hub` |
| `goal` | un objectif du serveur : barre, collecté, restant | `/ibholo create goal fountain` |
| `lottery` | cagnotte et minuterie du tirage ; clic — acheter un ticket | `/ibholo create lottery` |
| `casino` | top 3 des gagnants : sans carte — toutes les cartes, avec carte — cette carte (`/ibholo create casino virus`) ; clic — menu du casino | `/ibholo create casino` |
| `coinflip` · `jackpot` · `crash` · `roulette` | jeux du casino : paris, cagnotte, multiplicateur, minuterie ([plus](#casino-holograms)) | `/ibholo create jackpot anarchy` |
| `shop` | la boutique de dons ; avec une carte — la boutique de cette carte de partout (hub compris), clic — ouvrir | `/ibholo create shop virus` |
| `shop-vip` · `shop-legend` · `shop-mixed` | les boutiques d'exemple de `shops/shop.yml` dans leurs couleurs : VIP doré, Legend violet, pour tous bleu ; clic — cette boutique (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | prix de la semaine et du mois, temps avant versement | `/ibholo create toprewards` |
| `halloffame` | top 3 de la dernière saison | `/ibholo create halloffame anarchy` |
| `bounties` | les 5 plus grosses primes | `/ibholo create bounties` |
| `treasury` · `economy` | le trésor · tout l'argent, le plus riche, gagné aujourd'hui | `/ibholo create economy` |
| `exchange` · `realty` | taux de change · maisons en vente | `/ibholo create realty` |
| `event` | un compte à rebours, puis « C'est parti ! » | `/ibholo create event 2026-12-31 20:00 Nouvel an` |
| `info` | vos propres lignes : règles, nouvelles | `/ibholo create rules info Règles` |
| `custom` | votre propre hologramme : seulement votre titre et vos lignes, couleurs, animations et fonds libres | `/ibholo create old custom` |
| `world-survival` · `world-anarchy` | panneaux prêts au-dessus des portails : Survie verte · Anarchie rouge, textes dans toutes les langues | `/ibholo create surv world-survival` |
| `world-hub` | panneau **personnel** du hub : accueil, joueurs en ligne au total et par carte | `/ibholo create hubinfo world-hub` |
| `market` | prix de la bourse pour 5 articles : achat, vente, variation du jour ; avec une carte, ses prix même au hub ; clic : la bourse | `/ibholo create prices market anarchy` |
| `orders` | les 5 commandes les plus chères d'une carte et leur nombre ; clic : les commandes de cette carte, même depuis le hub | `/ibholo create wanted orders anarchy` |
| `balance` · `daily` · `welcome` | **personnels** : chacun voit son argent, sa série, son pseudo | `/ibholo create balance` |
| `button` | un bouton qui ouvre un menu | `/ibholo create button shop` |

Tous les boutons utilisent ce modèle ; le texte vient de l'action (`casino:jackpot` → « Jackpot », `shop:prizes` → le nom de la boutique), l'icône est choisie toute seule (`icon: auto`). Modifiez `button` dans `holograms/holograms-templates.yml` et tous les boutons changent ; pour un bouton d'un autre style, copiez `button` sous un autre nom (`button-gold`, `needs: action`) et posez-le avec `/ibholo create button-gold casino:jackpot`.

Exemple — un bouton doré : ajoutez ceci dans `templates:` de `holograms/holograms-templates.yml`, `/ibe reload`, puis `/ibholo create button-gold casino:jackpot` (ou toute autre action).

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

**Votre texte sur n'importe quel hologramme (1.3.6).** Sans toucher au modèle :
- `/ibholo text <nom> title <texte>` — remplace la première ligne (couleurs `&6`, `&#FFD700` et `{anim:...}` acceptées), p. ex. `/ibholo text button-12 title &6&lCaisse légendaire &7· Anarchy` ; `/ibholo text <nom> title` sans texte — retour à la ligne du modèle.
- `/ibholo text <nom> add <texte>` — une ligne sous le titre ; `set <n> <texte>`, `remove <n>`, `clear` — les changer ou retirer.
Les boutons d'une caisse ou d'un jeu pour une carte ajoutent la carte tout seuls : `case:legendary:anarchy` → « Caisse légendaire · Anarchy ».

- Nom personnel en premier : `/ibholo create spawn_top top dollars survival`. Un top peut afficher n'importe quelle carte — même le top de l'Anarchie au hub.
- Heure de l'événement : `2026-12-31 20:00`, `20:00` (la prochaine), `+2h30m`, `+1d`.
- Lignes du panneau : `/ibholo text rules add &fPas de grief`, puis `set 2 <texte>`, `remove 2`, `clear`, `title <texte>`. Les couleurs et tous les placeholders fonctionnent.
- En modifier un : `/ibholo set <nom> map|currency|size|template|arg|time <valeur>` ; aussi `move <nom>`, `delete <nom>`, `list`, `refresh`. Un nom pris ne gêne pas : le nouvel hologramme reçoit un nom libre (`top-3`), donc les mêmes hologrammes et boutons peuvent être placés en nombre illimité, partout, sur toutes les cartes.

<a id="hologram-look"></a>
**Apparence et animations**

Chaque modèle a un titre en dégradé, une ligne de séparation, un objet qui tourne au-dessus, un fond et une taille. Animations : `shimmer` (un reflet parcourt le texte), `gradient`, `wave`, `rainbow`, `pulse`, `blink`, `type` (machine à écrire), `scroll` ; `tops` tourne les pages, les minuteries avancent chaque seconde, l'objet tourne (`spin`), monte et descend (`bob`) ou se balance (`swing`).

```text
/ibholo set mine-1 animation off            # cet hologramme sans animations
/ibholo set mine-1 scale 1.5                # plus grand
/ibholo set mine-1 background #B0000000     # ou none / default
/ibholo set mine-1 icon DIAMOND             # ou none ;  motion spin|bob|swing|none
/ibholo set mine-1 width 320                # lignes plus larges
/ibholo set mine-1 box-width 300          # fond fixe de 300 px : le texte passe à la ligne, le fond ne bouge pas
/ibholo set mine-1 box-rows 6   ·   padding 12   ·   padding-top 1   ·   padding-bottom 1   # hauteur fixe en lignes et marge intérieure
/ibholo set mine-1 icon-offset 0.3        # icône plus haut (-0.3 — plus bas)
/ibholo set mine-1 scale default            # revenir au modèle
```

**Hologrammes personnels et fonds (1.4.1).** Sans CMI ni DecentHolograms :

```text
/ibholo create old custom                               # un hologramme vide pour votre texte
/ibholo text old title {anim:shimmer,#FF9800,#FFE0B2,bold:OLD WORLD}
/ibholo text old add &fA small map for experiments      # autant de lignes que vous voulez
/ibholo text old add &7Survival: &a%ibeco_online_survival%   # joueurs en Survie
/ibholo text old add &7Online: &a%ibeco_online%           # joueurs en ligne au total
/ibholo set old background #A0202020                     # couleur (#AARRGGBB), none, default
/ibholo set old background-mode lines                    # block — un fond, lines — une bande par ligne, none — aucun
/ibholo set old line-spacing 0.2                         # bande transparente entre les lignes (mode lines) ; 0.1 — sans espace
/ibholo set old hint off                                # sans la ligne « Cliquez pour ouvrir », le clic marche (1.5.6)
/ibholo set old two-sided on                            # un hologramme immobile lisible des deux côtés (1.5.6)
/ibholo set old padding-top 0.5                          # les fractions marchent : 0.3, 0.5, 1.5 (padding-bottom aussi)
```

`world-survival`, `world-anarchy` et `world-hub` sont des panneaux prêts au-dessus des portails : titre animé, fond coloré, textes dans la langue du serveur. `world-hub` est personnel : il salue chaque joueur par son nom et montre qui est en ligne au total et sur chaque carte (`%ibeco_online_maps%`). Copiez-en un dans `holograms/holograms-templates.yml` sous votre propre nom pour votre propre monde. En mode `lines` chaque ligne est une bande à part ; les hologrammes personnels gardent toujours un seul fond.

**Plusieurs lignes d'un coup et un hologramme fixe (1.4.2).** `/ibholo text virus add &fExplore un nouveau monde !\n&eTrains • Bateaux • Transport\n&aTon aventure commence ici !` ajoute trois lignes en une commande (`\n` entre elles). Plusieurs réglages en une commande : `/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`. Un message de chat contient 256 caractères — coupez une longue liste en deux commandes. Par défaut un hologramme se tourne vers chaque joueur ; `/ibholo set <nom> facing fixed` le fige face à l'endroit où vous êtes (placez-vous devant et tapez la commande), `facing north|south|east|west` ou des degrés — selon les points cardinaux, `facing vertical` — tourne seulement à gauche et à droite, `facing player` — suit de nouveau.

**Hologramme personnel et la tête du joueur (1.4.5).** `/ibholo set <name> personal on` — chaque joueur voit l’hologramme dans sa langue (textes `{t:clé}`) avec ses propres valeurs PlaceholderAPI. `off` — un pour tous, `default` — comme dans le modèle. Avec `icon PLAYER_HEAD`, chacun voit **sa propre tête** au-dessus. Un panneau de bienvenue au spawn :
```
/ibholo create hello custom
/ibholo set hello personal on icon PLAYER_HEAD icon-motion none facing fixed click command:kit start
/ibholo text hello title &a{t:hs-welcome} MyServer
/ibholo text hello add &6%player_name%
/ibholo text hello add &f{t:hs-deaths} = %statistic_deaths%
/ibholo text hello add &b{t:hs-kit-click}
```
`facing fixed` — reste immobile et regarde là où vous êtes en tapant la commande. Textes prêts dans `lang/<langue>.yml` : `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc` — modifiez-les ou ajoutez vos clés.

Toutes les animations coupées : `holograms.animations: false`. Textes, couleurs, icônes et vos propres modèles sont dans `holograms/holograms-templates.yml` — chaque ligne peut utiliser `{anim:…}`, `{bar:…}`, `{if:…}` et des `%placeholders%` ; le fichier explique tout.

<a id="personal-holograms"></a>
**Hologrammes personnels**

`balance`, `daily`, `welcome` et tout modèle avec `personal: true` montrent à chaque joueur ses propres chiffres : un seul hologramme, et chacun voit son solde, sa série et son pseudo. Tout placeholder de joueur fonctionne, y compris ceux de PlaceholderAPI d'autres plugins.

**1.4.5 : tout hologramme peut être personnel** — `/ibholo set <nom> personal on` (`off` — un pour tous, `default` — comme le modèle). Chacun le voit dans sa langue et avec ses placeholders. Avec `icon PLAYER_HEAD`, chaque joueur voit **sa propre tête** avec son skin. L'icône bouge selon `icon-motion` même avec `animation: false`. Textes prêts pour le spawn en 10 langues : `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc`.

<a id="hologram-buttons"></a>
**Hologrammes cliquables et boutons**

Le clic droit ouvre un menu : l'hologramme `top` ouvre le top, `lottery` — un ticket, `daily` — la récompense. N'importe quel hologramme : `/ibholo set <nom> click <action>` ; un bouton à part : `/ibholo create button <action>`. Un top ouvre le top de la carte qu'il affiche (le top de l'Anarchie au hub ouvre le top de l'Anarchie). Les clics sur le change, l'objectif, la loterie, l'assurance et les primes envoient aussi des boutons dans le chat qui mettent la commande dans la ligne du chat — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` — ; le joueur la complète et appuie sur Entrée.

Actions : `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty[:<region>]`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `moveitems`, `account`, `insurance`, `referral`, `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade`, `privats`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<commande du joueur>`, `console:<commande console avec %player%>`. Les mêmes actions ouvrent des menus depuis les PNJ d'autres plugins : `ibe open %player% <action>`.

> [!NOTE]
> Les joueurs Bedrock (Geyser) ne peuvent peut-être pas cliquer sur les hologrammes — placez un [marchand](#traders) à côté en solution de secours.

<p align="center"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="620"></a><br><sub>Modèles d'hologrammes : solde personnel, économie, événement, change, objectif, panthéon, panneau, loterie, mine, immobilier, tops, trésor, accueil</sub></p>

<p align="center"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="620"></a><br><sub>Boutons : inviter un ami, tout vendre, boutique de dons, assurance, envoyer de l'argent, blocs de protection, primes, historique, comptes partagés, banque</sub></p>

<a id="join-greeting"></a>
### Accueil à la connexion

À la connexion (avec AuthMe, après `/login`), le joueur voit sa tête dessinée en blocs et à côté : l'argent sur chaque carte, les monnaies globales, la banque, sa place au top, un prêt en cours, la récompense du jour et les boutons **[Banque] [Quotidienne] [Historique]**. `/ibe welcome [joueur]` l'affiche sans reconnexion.

> [!NOTE]
> **Vous utilisez CMI ?** Gardez un seul accueil. Le nôtre : `Motd: none` dans le `config.yml` de CMI et `/cmi reload`. Celui de CMI : `join-message.enabled: false` et `%ibeco_balances%` dans le `welcomeMessage` de CMI.

<p align="center"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="560"></a><br><sub>Accueil à la connexion</sub></p>

**Tête avec le vrai skin sur les serveurs hors ligne (1.4.5).** La tête de l'accueil utilise le skin du joueur sur le serveur (CMI, SkinsRestorer) — fini Steve. L'accueil attend le skin jusqu'à `join-message.head.wait-seconds` (5) secondes ; sans skin — l'image de `join-message.head.url`, puis Steve.

<a id="public-top"></a>
### Top public et notifications

- **Top public** — `http://<ip-du-serveur>:8156/` pour les joueurs : top de tous les temps, de la semaine et du jour, onglets de monnaies et de cartes, têtes. Sans connexion, seulement des pseudos et des montants.
- **Notifications** — `+500$` au-dessus de la barre d'action et un son quand de l'argent arrive.
- **PNJ et boutons** — `ibe open %player% bank|top|shop|daily` en commande console depuis Citizens, FancyNpcs ou DecentHolograms.
- **Têtes sur la page du top (1.4.5)** — `public-top.head-source: skin` : visages selon les skins, servis par la page (`/head/<uuid>.png`) et mémorisés dans `heads.yml`. `url` — seulement `head-url`, comme avant.

<a id="bedrock"></a>
### Menus Bedrock

Avec Geyser + Floodgate, les joueurs sur mobile et console voient chaque menu — banque, `/pay`, top, historique, boutiques, `/realty`, protections, menu admin — sous forme de formulaire à boutons. Rien à configurer.

<a id="placeholders"></a>
### Placeholders

La liste complète est dans le [README](README.fr.md#placeholders). Règles communes :

- Tout placeholder d'argent accepte `_formatted` ou `_short` : `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<monnaie>` — `dollars`, `rubies` ; `<carte>` — `survival_group`, `survival` ou un monde ; `<n>` — une place du top.
- `%ibeco_balances%` — l'argent de toutes les cartes sur une ligne : `Survie : $12,450 · Anarchie : $3,200`.
- `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` — Joueurs en ligne : total · chaque carte sur une ligne (sans `no-income-maps`) · sur une carte.

<p align="center"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="420"></a><br><sub>Placeholders sur un scoreboard</sub></p>

---

<a id="protection-and-admin"></a>
## 12. Protection et outils admin

<a id="alt-protection"></a>
### Anti-doubles comptes et anomalies

- **Seuil de temps de jeu** — un nouveau joueur ne peut donner de l'argent qu'après `pay.min-playtime-minutes` (60) de jeu. Les doubles comptes ne peuvent pas regrouper l'argent de départ sur un compte principal.
- **Même IP** — paiements, échanges, prêts et parrainages entre comptes d'une même IP alertent les admins (`mode: notify`) ou sont refusés (`block`). Exemption : `ibeconomy.alts.bypass`.
- **Anomalies** — si quelqu'un reçoit plus que la limite en 10 minutes, une alerte se déclenche ; `freeze: true` le gèle jusqu'à `/ibe unfreeze`.
- Tout est écrit dans `admin-actions.log`.

<a id="undo-and-stats"></a>
### Annulation et statistiques

- `/history` (1.6.1) : l'argent reçu est en vert avec +, l'argent dépensé en rouge avec −. L'entonnoir du bas choisit ce qui s'affiche : virements, banque, boutiques, métiers et récompenses, jeux, admin, taxes. La même chose par commande : `/history shop`.
- `/eco history <joueur>` affiche `#id` sur chaque ligne — un clic ou `/eco undo <id>` l'annule (un paiement revient à l'expéditeur).
- `/eco stats 7` — argent créé et retiré par type ; le panneau web propose des graphiques par jour, semaine, mois et semestre.
- `/ibe players` — menu admin : joueurs, soldes, historique, donner et retirer en un clic.

Dans le chat, une opération tient sur une ligne : date, somme signée, genre, avec qui, solde après. Survolez pour le reste : carte, note, numéro. Dessous : retour, suivant et quoi afficher.

**D'où vient l'argent ? `/eco audit` (1.6.2)**

`/eco history` montre un joueur, `/eco audit` tous à la fois. La commande affiche seulement, elle ne change rien.

```
/eco audit                 # tout sur un jour
/eco audit 7d admin        # ce que les admins ont donné et pris en une semaine
/eco audit 24h >100000     # seulement les grosses sommes
/eco audit top 7d          # qui a le plus reçu du serveur
/eco history Steve shop 2  # un joueur ; genre et page
```

<p align="center"><a href="images/gallery/1.6.2-audit.png"><img src="images/gallery/1.6.2-audit.png" alt="/eco audit : les dernières opérations de tous les joueurs" width="640"></a><br><sub>/eco audit : les dernières opérations de tous les joueurs</sub></p>

<p align="center"><a href="images/gallery/1.6.2-history.png"><img src="images/gallery/1.6.2-history.png" alt="/eco history dans le chat et ses filtres : boutiques, virements, banque, métiers, jeux, admin, taxes" width="800"></a><br><sub>/eco history dans le chat et ses filtres : boutiques, virements, banque, métiers, jeux, admin, taxes</sub></p>

  - Le montant par clic est `admin-menu.step` (100 par défaut) : clic gauche — donner, clic droit — retirer, avec Shift — ×10.
  - Bouton **Carte** (en bas à droite, 1.4.4) : sur quelle carte les dollars et autres monnaies par carte sont donnés et retirés. Clic gauche — carte suivante, clic droit — précédente ; la description marque celle choisie. Les soldes du menu sont ceux de cette carte.
  - Le hub (`no-income-maps`) n’est jamais proposé : si le joueur est au hub, la première carte avec de l’argent est choisie. Les rubis et autres monnaies globales sont identiques partout.
  - Exemple : le joueur est au hub et a besoin de 1000$ sur Anarchy → `/ibe players` → sa tête → **Carte** jusqu’à « Anarchy » → Shift + clic gauche sur les dollars.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — un clic annule · /ibe players</sub>
</p>

<a id="backups"></a>
### Sauvegardes

> [!TIP]
> [Sauvegarde complète](#full-backup) (1.6.0): toute la base et tous les fichiers dans une archive.

Les soldes sont sauvegardés dans `backups/*.csv` toutes les 24 heures (les 7 dernières sont gardées) et avant chaque wipe de carte.

| Commande | Ce qu'elle fait |
|---|---|
| `/ibe backup` | faire une sauvegarde maintenant |
| `/ibe backups` | liste des sauvegardes |
| `/ibe restore <fichier>` | restaurer — l'état actuel est sauvegardé d'abord ; confirmez avec `/ibe confirm` |

Une sauvegarde contient les soldes. Le reste (protections, mines, historique) est dans `data.db` : pour tout revenir en arrière, arrêtez le serveur et remplacez `data.db`.

<a id="update-check"></a>
### Vérification des mises à jour

10 secondes après le démarrage puis toutes les heures, le plugin cherche une nouvelle version (Spigot, puis GitHub). Les admins reçoivent à la connexion un message avec un bouton **[Télécharger]**. `/ibe update` vérifie tout de suite. Rien n'est installé automatiquement.

---

<a id="discord-and-web"></a>
## 13. Discord et panneau web

**Webhook Discord** — gros paiements, actions admin, achats, primes et gagnants de la loterie sont envoyés dans un salon. Paramètres du salon → Intégrations → Webhooks → copier l'URL → `discord.webhook-url`. Aucun bot requis.

**Bot Discord** (nécessite DiscordSRV) — `!balance`, `!balance <joueur>`, `!top`, `!top <monnaie> <carte>`. Utilisez un salon dédié.

**Panneau web** — `web-panel.enabled: true`, redémarrez, le jeton est dans `web-token.txt`, ouvrez `http://<serveur>:8765/`. Lecture seule : totaux, top, recherche de joueur, historique, graphiques. Pour un accès depuis internet, placez HTTPS devant ou `bind: 127.0.0.1` avec un tunnel SSH.

<p align="center"><a href="images/gallery/discord.png?v=1.1.3"><img src="images/gallery/discord.png?v=1.1.3" width="620"></a><br><sub>Webhook Discord · !balance et !top via DiscordSRV</sub></p>

---

<a id="languages-and-api"></a>
## 14. Langues, commandes, API

- **Langues :** `language: en | ru | uk | de | es | fr | pl | pt | tr | zh`. Avec `use-player-language: true`, chaque joueur voit la langue de son client. Tous les textes sont dans `lang/*.yml`.
- **Commandes personnalisées :** toute commande peut être renommée, désactivée ou recevoir des alias — section `commands` ou `command` / `aliases` dans la section d'une fonction. → [Noms des commandes](CONFIG.fr.md#command-names)
- **Pour les développeurs :**

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

Événements : `IBTransactionEvent` (annulable) et `IBBalanceChangeEvent`.

**[Pour les développeurs : API](API.md)**


<a id="template-texts"></a>
### Textes des modèles et clés `{t:…}`

Les modèles d'hologrammes, de marchands et de coffres affichent leurs textes par des clés comme `{t:ht-top-title}`. Une clé est une ligne de `lang/<langue>.yml` dans la langue du serveur (`language` ; hologrammes personnels — dans celle du joueur), donc changer de langue traduit tout d'un coup. Dans les fichiers de modèles, chaque clé a une indication avec son texte : `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Clés | Où |
|---|---|
| `ht-*` | hologrammes (`holograms/holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | noms des marchands, sous-titres et ligne « cliquez » (`shops/traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | noms des coffres, raretés, totems magiques (`cases/cases-templates.yml`) |

- **Changer partout :** cherchez la clé dans `plugins/IBEconomy/lang/<langue>.yml`, modifiez le texte, `/ibe reload`. Tous les hologrammes, marchands et coffres avec cette clé changent.
- **Changer à un seul endroit :** écrivez votre propre texte à la place de la clé dans le modèle, par exemple `name: "&e&lMineur Jo"`. Un texte à vous reste le même dans toutes les langues.
- Les mises à jour n'écrasent jamais vos textes : le plugin ajoute seulement les nouvelles clés manquantes.

---

<a id="traders"></a>
## 15. Marchands (PNJ)

Des marchands à vous, sans Citizens ni autre plugin : un mob — un villageois de n'importe quel métier et biome, un marchand ambulant, un piglin... — reste immobile, se tourne vers les joueurs, est invulnérable et porte un nom animé au-dessus de la tête. Un clic ouvre sa fenêtre. Les joueurs Bedrock cliquent comme d'habitude.

Les marchands apparaissent même là où WorldGuard ou une autre protection interdit les mobs (`mob-spawning deny` au hub). Impossible de les déplacer, pousser ou blesser ; si quelque chose en déplace un, il revient. N'importe quel mob peut être marchand (`/ibtrader create <id> <mob>`, Tab montre toute la liste : zombie, witch, pig, panda...), sauf les boss et les porte-armures. Un marchand ne brûle pas au soleil (zombies, squelettes), ne se transforme pas en un autre mob (zombie en noyé, piglin en zombie, villageois en sorcière) et ne se téléporte pas (endermen).

**L'étiquette au-dessus d'un marchand** (1.4.1) est un modèle d'hologramme — `trader` dans `holograms/holograms-templates.yml`, chaque réglage y est expliqué. Modifiez-le et tous les marchands changent : lignes, couleurs, animations, largeur, fond, taille, cadre, même des lignes personnelles avec placeholders. Un look propre pour certains : copiez le bloc `trader`, renommez-le (`trader-vip`), `/ibe reload` puis `/ibtrader set <id> label trader-vip` (`label default` — revenir, `label off` — l'étiquette simple). Dans les lignes : `{trader-name}`, `{trader-name-plain}`, `{trader-subtitle}`, `{trader-hint}`. L'indice du bas : `/ibtrader set <id> hint off` — aucun, `hint <texte>` — le vôtre, `hint on` — selon le mode. Le modèle de tous — `traders.label-template` dans `shops/traders-settings.yml`.

```text
/ibtrader create miner ore-buyer       # un acheteur de minerai, déjà avec ses articles
/ibtrader set miner name &b&lMineur Jo  # nom personnel
/ibtrader create shop1 VILLAGER        # un marchand vide sans articles — puis additem / addcommand / addtrade / set
```

Modèles (`/ibtrader presets`) :

| Modèle | Ce qu'il fait | Mode |
|---|---|---|
| `ore-buyer` · `farmer` · `fisher` · `hunter` | achète minerai, récoltes, poissons, butin de mobs (avec limites journalières) | shop |
| `lumberjack` · `blacksmith` | achète et vend du bois · vend outils et armures | shop |
| `builder` · `home-goods` (1.4.8) | vend des blocs de construction · tout pour la maison (meubles, lumière, établis) ; les rachète aux prix de `/sell` | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | ouvre la banque, le change, `/realty`, les blocs de protection, la loterie | action |
| `croupier` | ouvre le menu du [casino](#casino) (ou un jeu : `action casino:<jeu>`) | action |
| `coin-merchant` | objets contre des [pièces](#banknotes) dans la fenêtre du villageois | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | ouvre les [enchères](#auction), le [courrier](#mail), les [quêtes](#quests), le [pass de saison](#season-pass), la [liste des événements](#economy-events) ; avec une carte : `/ibtrader set <id> action auction:anarchy` | action |
| `store-seller` (1.6.0) | ouvre la boutique de la map (`/shop`) ; le nom montre la map : «Boutique · Anarchy» | action |
| `shop-clerk` · Boutique `store-seller` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | ouvre la boutique de dons, une caisse (`case:common` — mettez la vôtre), `/sell`, les primes, l'assurance, la récompense du jour | action |

**Un modèle sans PNJ** — par un bouton de menu, un hologramme ou votre propre PNJ (1.4.8 : bâtisseur et maison) :

```text
[action] trader:builder                        # bouton d'un menu perso
/ibholo set shopsign click trader:home-goods   # hologramme
/ibtrader create build builder                 # PNJ bâtisseur
```

Avec une carte à la fin, l'employé ouvre tout de suite le menu de cette carte : `/ibtrader create auk auctioneer anarchy` (aussi quest-giver, pass-keeper, shop-clerk, case-keeper, croupier).

<a id="trader-shop"></a>
### Boutique — achète et vend contre de l'argent

Objet en main : `/ibtrader additem <id> <prix de vente> <prix de rachat> [quantité] [stock]` (`0` — pas vendu / pas racheté ; l'objet est enregistré entier, avec nom et enchantements). `/ibtrader addcommand <id> <prix> <commande>` vend une commande — un grade, un kit ; l'icône est l'objet en main.

- Clic gauche achète un lot, Shift — 8 d'un coup ; clic droit vend, Shift — tout. Le bouton du bas alterne achat / vente (pratique sur Bedrock).
- Un acheteur (`ore-buyer`, `hunter`...) ne fait qu'acheter : le joueur vend son minerai ou son butin au clic droit ; un clic gauche sur un tel article le lui indique.
- L'argent de la carte où se trouve le marchand. Les achats vont au trésor (`buy-to-treasury`) ; les rachats sont de l'argent neuf ou payés par le trésor (`sell-from-treasury`).
- Par article dans `shops/traders.yml` : `stock` et `restock-minutes`, `daily-limit` par joueur, `permission`, prix de rachat flottant (`price-drop-percent` tous les `price-drop-step` vendus, jamais sous `price-min-percent`, remonte chaque heure).
- **1.4.5 :** le prix de vente monte quand on achète beaucoup : `price-rise-percent` toutes les `price-rise-step` unités achetées, jusqu'à `price-max-percent` (200 % par défaut), retour chaque heure. `traders.floating-prices: false` — tous les prix des marchands fixes.
- **1.4.8 : une seule économie.** Les acheteurs paient 1.3 × le prix `/sell` de `shops/prices.yml` ; la vente aux joueurs n'est jamais sous `/sell` × 2. À la mise à jour vers 1.4.8, tous les modèles et tous les marchands placés sont recalculés une fois (anciens fichiers : `*.before-1.4.8`).
- **1.4.8 : une boutique, plusieurs entrées.** Un PNJ créé depuis un modèle ne copie pas les offres : il renvoie au modèle. Tous les PNJ, boutons de menu et hologrammes de ce modèle ouvrent la même boutique : mêmes offres et prix, une limite quotidienne commune, un stock commun. La boutique marche même sans PNJ placé ; modifier les offres de l'un de ses PNJ la change pour tous (enregistré dans `shops/traders-templates.yml`). Les PNJ placés avant avec les mêmes offres sont reliés tout seuls à la mise à jour (ancien fichier : `traders.yml.before-shops`).
- **Depuis un menu — pour tous (1.5.4).** Tout joueur ouvre un marchand par un bouton de menu (`trader:ore-buyer`) sans aller au PNJ. Réservé aux grades ? Écrivez dans `shops/traders-settings.yml` : `traders.remote-permission: "ibeconomy.trader.remote"` (une boutique : `ibeconomy.trader.remote.ore-buyer`) et donnez-la au groupe. Clic gauche achète, clic droit vend.
- **1.4.8 : le menu Marchands** — `menus/traders.yml` (`/ibmenus open traders`, un bouton dans `/menu`) : tous les marchands du serveur dans un menu. Un marchand ouvert depuis un menu a un bouton **Retour** ; dans `/ibmenu`, le bouton Marchands remplace Prix du top (ils restent dans `/top`).

**Exemple : un acheteur de minerais partout.** Chaque ligne ouvre la même boutique — offres, prix et limites quotidiennes partagés. Un PNJ avec un skin de joueur (Citizens, FancyNpcs…) lance la commande console au clic ; PNJ et hologrammes n'ont pas besoin de permission. Le paiement se fait dans la monnaie de la carte où joue le joueur.

```text
/ibtrader create miner ore-buyer                          # NPC (mob) at spawn
/ibtrader create miner2 ore-buyer                         # one more on another map — the same shop
/ibholo set shopsign click trader:ore-buyer               # hologram
[action] trader:ore-buyer                                 # custom menu button
/npc command add ibeconomy open <p> trader:ore-buyer     # Citizens NPC with a player skin
```

**1.4.8 réinitialise une fois les menus fournis.** `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml` et `shops/traders.yml` reprennent les valeurs de 1.4.8, ainsi que les boutons de `/ibmenu` (`menu.buttons`, `menu.admin.buttons` dans `config.yml`). Anciens fichiers : `menus/before-1.4.8/` et `config.yml.before-1.4.8`. Vos menus aux autres noms ne sont pas touchés ; après la mise à jour, tout se modifie à nouveau.

**Exemple : un PNJ avec ses propres offres (pas une boutique partagée).** Créez le marchand **sans modèle** — `villager`, `zombie`, `piglin` ou tout autre mob. Ses offres sont dans `shops/traders.yml` et n'appartiennent qu'à ce PNJ. Tenez l'objet en main et ajoutez-le ; gardez le prix de rachat au plus à `/sell` × 1.3 pour une économie juste. Limites quotidiennes, réassort et prix flottants se règlent par offre dans `shops/traders.yml`.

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
### Fenêtre du villageois — objet contre objet

Prenez en main ce que le joueur recevra : `/ibtrader addtrade <id> <prix> [prix2] [limite]`. Un prix est `DIAMOND:2`, `EMERALD:5` ou des pièces IB Economy `coin:10x5` — 5 pièces de 10 de la carte du marchand. **Les pièces ne valent que sur la carte du marchand** (1.4.1) : un marchand de pièces prend les pièces de la carte (groupe de cartes) où il se trouve, donc `/ibtrader create` n'a pas besoin de carte. Sur `no-income-maps` (le hub) et avec `coins.enabled: false`, les échanges en pièces ne s'ouvrent pas, le joueur voit sur quelles cartes le marchand marche ; l'admin reçoit un avertissement en le posant là. Placez les marchands de pièces sur les cartes. Les pièces données à un marchand sont retirées du compte des pièces émises, la protection anti-dupe reste donc exacte.

<a id="trader-clerks"></a>
### Employés — ouvrent un menu

`/ibtrader set <id> action bank` — un clic ouvre la banque (n'importe quelle [action](#hologram-buttons)) : banquier, changeur, agent immobilier, vendeur de loterie.


```text
/ibtrader create casedonate villager                # un PNJ qui ouvre le coffre de don
/ibtrader set casedonate action case:donate
```

### Apparence et gestion

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7Ligne sous le nom
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [joueur]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

Un hologramme ou un bouton peut ouvrir un marchand : `/ibholo set <nom> click trader:<id>`. Les marchands placés sont enregistrés dans `shops/traders.yml`, les modèles dans `shops/traders-templates.yml`, le stock dans `traders-state.yml`. → [Réglages](CONFIG.fr.md#traders) · [Textes des modèles](#template-texts)

<p align="center"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="620"></a><br><sub>Marchands des modèles : boutiques, employés, marchand de pièces — noms dans la langue du joueur</sub></p>

---

<a id="cases"></a>
## 16. Coffres et totems

Des caisses à vous, sans CrateReloaded ni autre plugin. Regardez n'importe quel bloc — un coffre, un coffre de l'Ender, un shulker, un tonneau — et faites-en une caisse. Au-dessus apparaissent le nom et le prix, autour des particules. Un clic droit ouvre un menu avec **tous les lots et leurs chances**, et les boutons « ouvrir avec une clé », « ouvrir contre de l'argent », « ouvrir gratuitement ».

```text
/ibcase create spawn1 donate          # le bloc regardé devient un coffre de don
/ibcase create spawn2 common          # modèles : daily, common, rare, donate, legendary (/ibcase templates)
/ibcase givekey Steve donate 3        # 3 clés virtuelles ; avec item à la fin — des clés objets
/ibcase delete spawn1   ·   list   ·   additem <modèle> <rareté> <poids>   ·   givetotem <joueur> <totem> [jours]
```

| Modèle | Ouverture | Contenu |
|---|---|---|
| `daily` | gratuit une fois par jour | nourriture, argent, minerai, parfois une clé |
| `common` · `rare` | clé ou argent du jeu | minerai, argent, totem d'immortalité, Vip pour 1 à 3 jours, une clé de don |
| `donate` | clé ou rubis | Vip, Vip+, Premium, Deluxe pour 3 à 7 jours, totems magiques, rubis rendus |
| `legendary` | clé ou rubis | Premium, Deluxe, Legend, Ultra ; Legend pour toujours avec une petite chance |

<p align="center"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="820"></a><br><sub>Cinq caisses intégrées : le texte au-dessus, les particules autour — chacune les siennes</sub></p>

**Quelle carte.** Le prix et les gains en argent d'une caisse vont sur la carte où elle se trouve. Une caisse au hub peut payer sur une autre carte : `/ibcase create spawn1 donate virus` — ouverte au hub, le prix et l'argent passent par « Virus ». `cases.disabled-maps: [hub]` — les caisses ne marchent pas pour ces cartes : une ancienne caisse au hub sans carte le dit aux joueurs, et l'admin voit comment la replacer (`/ibcase delete spawn1`, puis `/ibcase create spawn1 donate virus`). `/ibcase list` affiche la carte de chaque caisse. Un bouton ou un PNJ ouvre aussi une caisse pour une carte : `/ibholo create donatebtn button case:donate:virus`, `/ibtrader set <id> action case:donate:virus` (Tab propose les cartes). Les objets, totems, XP et commandes d'une telle caisse attendent que le joueur entre sur cette carte (inventaires séparés) ; l'argent y arrive tout de suite.

<a id="case-animations"></a>
### Animations

`cases/cases-settings.yml` contient la valeur **par défaut** pour toutes les caisses : `cases.animation` sur un bloc, `cases.menu-animation` sans bloc (hologramme, PNJ, `/ibe open`). Chaque caisse peut avoir **sa propre** `animation:` dans `cases/cases-templates.yml` — c'est alors elle qui sert, les autres caisses gardent la valeur par défaut. Les caisses intégrées : `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Sans bloc, `roulette`, `wheel`, `blind` et `quad` fonctionnent aussi ; `circle`, `spin` et `beam` deviennent `menu-animation`. Les lots épiques et légendaires ont un feu d'artifice et une annonce dans le chat et sur Discord.

| Animation | Ce que voient les joueurs |
|---|---|
| `circle` (par défaut) | les prix tournent au-dessus du bloc et disparaissent un à un ; celui qui reste monte au centre |
| `spin` | l'objet au-dessus du bloc change vite, ralentit et s'arrête sur le prix |
| `beam` | une colonne de lumière monte du coffre, le prix s'envole avec un éclat |
| `quad` | 4 coffres apparaissent autour de la caisse et s'ouvrent l'un après l'autre ; le lot est dans le plus proche du joueur. Sans bloc : autour du joueur |
| `roulette` | un menu roulette comme dans CS:GO (par défaut pour `menu-animation`) |
| `wheel` | les prix forment un cercle dans le menu, une lumière tourne et s'arrête sur le prix |
| `blind` | 7 cartes fermées — le joueur en choisit une (au bout de 20 secondes elle s'ouvre seule) |

Pendant une animation sur le bloc, le couvercle du coffre, du coffre de l'Ender, du shulker ou du tonneau s'ouvre puis se referme.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Menus des caisses, la roue, le choix de carte, l'ouverture sur le bloc, les clés physiques en boutique et /ibcase keys</sub></p>

<a id="case-look"></a>
### L'apparence d'une caisse

Chaque réglage ci-dessous est dans la section `cases` de `config.yml` (par défaut pour toutes les caisses) et peut être fixé pour une caisse dans `cases/cases-templates.yml`. La ligne de la caisse l'emporte ; pas de ligne — la valeur de `config.yml`. Les deux fichiers ne s'écrasent pas autrement.

| Réglage | Valeurs |
|---|---|
| `effect` | particules autour de la caisse : `helix` (spirale) · `ring` (anneau) · `vortex` (tourbillon) · `beacon` (colonne) · `sparkle` (étincelles) · `flame` · `none`. Par défaut `ring` ; les intégrées : `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | couleur des particules `"#RRGGBB"` ; vide — la couleur propre à l'effet |
| `above` | ce qui flotte au-dessus : `none` (seulement le texte, par défaut) · `key` (la clé) · `preview` (les lots tour à tour) |
| `hologram` | le texte au-dessus de la caisse : `true` (par défaut) / `false` |
| `animation` | l'animation d'ouverture, voir le tableau ci-dessus |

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

**Le texte au-dessus d'une caisse.** Chaque nouvelle caisse est posée avec son texte. Pour l'enlever d'une seule : Maj + clic droit sur la caisse → le bouton du texte. Pour toutes celles d'un type : `/ibe editor` → caisses → le type → le panneau en bas à droite, Maj + clic.

<a id="case-buttons"></a>
### Un coffre en bouton-hologramme ou en PNJ

Un coffre n'a pas besoin de bloc : un bouton-hologramme, un marchand ou le PNJ d'un autre plugin ouvre son menu. Un coffre contre des dollars et un contre des rubis, ce sont juste deux modèles :

```text
/ibholo create case-dollars button case:common      # un bouton pour le coffre contre des dollars
/ibholo create case-donate button case:donate       # un bouton pour le coffre de don
/ibtrader create casedollars villager               # un PNJ qui ouvre le coffre contre des dollars
/ibtrader set casedollars action case:common
/ibtrader create casedonate villager                # un PNJ qui ouvre le coffre de don
/ibtrader set casedonate action case:donate
/ibe open <joueur> case:donate                      # pour les PNJ d'autres plugins (Citizens, ZNPCs…)
```

Le bouton et le PNJ affichent le nom de leur coffre (« Coffre commun », « Coffre de don ») dans la langue du serveur ; un nom à vous avec `/ibholo set <nom> title …` ou `/ibtrader set <id> name …`. L'argent du jeu est pris sur la carte où se trouve le joueur.

<a id="case-editing"></a>
### Modifier les coffres

- Tout le contenu est dans `cases/cases-templates.yml`, section `cases` : `price` et `currency` (`dollars` ou `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` et la liste `rewards`. Ensuite — `/ibe reload`.
- Un nouveau coffre — copiez un modèle sous un autre nom (`vip-case:`), modifiez-le et posez-le : `/ibcase create spawn3 vip-case`.
- Ajouter un objet de la main avec nom et enchantements : `/ibcase additem <modèle> <rareté> <poids>` ; plus le poids est grand, plus il tombe souvent — les joueurs voient les pourcentages dans le menu.
- Les coffres placés sont dans `cases/cases.yml` (monde, bloc, modèle) ; `/ibcase delete <id>` retire un coffre, le bloc redevient ordinaire.

<a id="case-own"></a>
### Votre propre caisse

1. Copiez n'importe quel modèle dans `cases/cases-templates.yml` (section `cases`) sous un nouvel id, par exemple `vip-case:`. L'id est ce que vous tapez dans les commandes et placeholders ; `name` est ce que voient les joueurs.
2. Réglez `name`, `icon`, la façon de l'ouvrir (`key`, `price` + `currency`, `free-every-hours`) et, si vous voulez, ses propres `animation`, `effect`, `above`. Puis `/ibe reload`.
3. Regardez **n'importe quel bloc** à 6 blocs au plus — un coffre, un shulker, un tonneau, une balise, un bloc décoratif — et tapez `/ibcase create vipspawn vip-case`.
4. Prenez **n'importe quel objet** en main — enchanté, renommé, avec description, amélioré — et tapez `/ibcase additem vip-case epic 5`. L'objet est enregistré tel quel ; recommencez pour chaque lot. Argent, grades, clés, totems et commandes s'écrivent à la main dans `rewards`. Ou avec la commande `/ibcase addprize`, voir [l'exemple](#case-maps).
5. Clés : `/ibcase givekey <joueur> vip-case 1 item`, en boutique — `ibcase givekey %player% vip-case 1 item`. Les placeholders utilisent le même id : `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Ou créez toute la caisse en jeu, sans ouvrir le fichier — tout est enregistré aussitôt dans `cases/cases-templates.yml`, sans rechargement :

```text
/ibcase template create vip-case                                                               # une caisse vide
/ibcase template create vip-case donate                                                        # une copie de donate
/ibcase template set vip-case name &d&lVIP case                                                # ce que voient les joueurs
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # icône, prix, clé, animation, particules...
/ibcase template set vip-case animation default                                                # revenir à la valeur de cases/cases-settings.yml
/ibcase template info vip-case                                                                 # réglages et lots numérotés
/ibcase template removeitem vip-case 3                                                         # retirer le lot n°3 (les admins voient aussi les numéros dans le menu)
/ibcase template delete vip-case                                                               # supprimer (seulement si elle n'est posée sur aucun bloc)
```

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  vip-case:                      # id: lettres, chiffres, - et _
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

Les noms `items` et `total` appartiennent aux placeholders : la commande les refuse, et une caisse ainsi nommée à la main dans le fichier est renommée `items1` / `total1` au démarrage (les caisses posées suivent). Une caisse peut être posée sur plusieurs blocs : `/ibcase create vipspawn2 vip-case`. Une caisse vide ne s'ouvre pas tant qu'elle n'a pas de lots.

<a id="case-maps"></a>
### Une caisse, ses propres lots sur chaque carte (1.5.0)

La caisse et sa clé sont les mêmes partout, mais chaque carte peut avoir ses propres lots. Le joueur achète une seule clé de don et choisit où l'ouvrir : sur Survival il obtient une chose, sur Anarchy une autre. Pas besoin d'un second modèle. Réservé aux admins avec `ibeconomy.case.admin` (opérateurs par défaut).

**Copiez et essayez.** D'abord sur Survival :

```text
/ibcase template map donate here empty               # allez sur Survival et donnez-lui sa propre liste, vide pour l'instant
/ibcase addprize donate common 40 money 5000         # argent de la carte
/ibcase addprize donate common 25 item DIAMOND:16    # un objet
/ibcase addprize donate rare 15 money 50 rubies      # rubis
/ibcase addprize donate rare 10 rank vip 7d          # un grade pour 7 jours
/ibcase addprize donate epic 6 totem keeper 7        # un totem magique pour 7 jours
/ibcase addprize donate epic 3 key legendary 1       # une clé d'une autre caisse
/ibcase create survival1 donate                      # regardez un coffre : il devient la caisse (déjà posée ? passez)
```

Puis sur Anarchy :

```text
/ibcase template map donate here empty               # allez sur Anarchy : la même caisse, d'autres lots
/ibcase addprize donate common 40 money 2000
/ibcase addprize donate common 25 item GOLDEN_APPLE:8
/ibcase addprize donate rare 15 xp 30                # niveaux d'XP
/ibcase addprize donate rare 10 item TOTEM_OF_UNDYING
/ibcase addprize donate epic 6 item NETHERITE_INGOT:2
/ibcase addprize donate epic 3 money 100 rubies
/ibcase addprize donate legendary 1 command give %player% elytra 1 | &dElytra # une commande console, après | le nom dans le menu
/ibcase create anarchy1 donate
```

Vérifiez :

```text
/ibcase givekey Steve donate 2                       # donnez-vous deux clés et ouvrez les deux coffres
```

- Quand une carte a sa liste, les commandes modifient la liste **de la carte où vous êtes**. Pour préciser la carte, ajoutez à la fin `@anarchy`, `@here` (cette carte) ou `@all` (lots communs). Vous pouvez ainsi tout régler depuis le hub.
- `/ibcase template map donate here copy` — partir d'une copie des lots communs au lieu d'une liste vide ; `reset` — supprimer la liste de la carte et revenir aux lots communs.
- `/ibcase template info donate` — lots numérotés de cette carte ; `/ibcase template removeitem donate 3` — retirer le lot 3 ; `/ibcase additem donate epic 5` — ajouter l'objet en main avec son nom et ses enchantements.
- Les cartes sans liste propre (ou dont la liste est vide) utilisent les lots communs de `rewards`.
- Le prix, la clé, l'apparence, la garantie et la limite par jour sont communs à toutes les cartes. Une caisse du hub posée pour une carte (`/ibcase create hub1 donate anarchy`) donne les lots de cette carte ; les objets arrivent quand le joueur y entre.
- Les changements sont immédiats, sans rechargement.

**La même chose dans le fichier** `cases/cases-templates.yml`. Les commandes écrivent exactement ceci ; vous pouvez le modifier à la main, puis `/ibe reload` :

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
    rewards:             # pour les cartes absentes de maps
      - {rarity: common, weight: 25, money: 25, currency: rubies}
```

À la mise à jour, chaque caisse reçoit une seule fois la ligne `maps: {}`. Vide = lots communs partout, comme avant ; vos lots et prix ne changent pas et l'ancien fichier reste sous `cases-templates.yml.before-1.5.0`.

<a id="case-prize-types"></a>
### Ce qu'on peut mettre dans un coffre

Tout coffre — contre des dollars ou des rubis — peut contenir n'importe quoi de cette liste. Une ligne dans `rewards` est un prix ; `weight` est sa chance, `rarity` sa couleur et son annonce :

```yaml
rewards:
  - {rarity: common, weight: 30, item: "DIAMOND:3"}                # un objet (ou depuis la main : /ibcase additem)
  - {rarity: common, weight: 25, money: 1000, currency: dollars}   # de l'argent de toute devise
  - {rarity: rare, weight: 10, rank: vip, time: 7d}                # un grade pour 7 jours (sans time — pour toujours)
  - {rarity: epic, weight: 5, key: donate, amount: 1}              # une clé d'un autre coffre
  - {rarity: epic, weight: 5, totem: luck, days: 3}                # un totem magique pour 3 jours
  - {rarity: rare, weight: 8, xp: 15}                              # des niveaux d'XP
  - {rarity: legendary, weight: 1, name: "&bFly 3d", icon: FEATHER, commands: ["lp user %player% permission settemp essentials.fly true 3d"]}
    # n'importe quelle commande console avec votre nom et icône
  - {rarity: epic, weight: 3, rank: vip, time: 3d, money: 1000, currency: dollars}
    # plusieurs choses dans un prix
```

Vos totems magiques vont dans la section `totems` (`effects`, `sell-bonus`, `keep-inventory`, `days`), vos grades dans `ranks` (`weight`, `give`, `give-forever`).

<a id="case-keys"></a>
### Clés

- Les clés **virtuelles** sont dans la base de données : impossible de les perdre ou de les voler. Les clés **objets** se donnent, se vendent et se rangent dans un coffre ; elles ne se posent pas et ne se falsifient pas.
- `/ibcase keys` — vos clés, `/ibcase history` — vos derniers prix. Un clic droit sur le coffre avec sa clé en main l'ouvre aussitôt.
- **La boutique de dons vend des clés physiques** pour chaque caisse à clé : `ibcase givekey %player% <modèle> 1 item` dans `shops/shop.yml`. Le nom de la clé et les textes de la boutique suivent la langue du joueur (`{key:donate}`, `{t:shop-price}`). Sans `item`, la commande donne une clé virtuelle — pratique pour les admins, les récompenses du top, les codes promo et les recharges sur le site.
- Une clé gagnée dans une caisse est **virtuelle** : le chat écrit « clé virtuelle » et indique où la trouver (`/ibcase keys`, le menu de la caisse).
- Un bouton, un hologramme ou un PNJ ouvre le menu d'un coffre : `/ibholo set <nom> click case:donate`, `/ibe open <joueur> case:donate`.

<a id="case-prizes"></a>
### Prix, grades et équité

- Un prix est un objet (enregistré depuis la main avec nom et enchantements), de l'argent de n'importe quelle devise, un grade pour un temps (`{rank: vip, time: 7d}`), une clé d'un autre coffre, un totem magique, des niveaux d'XP ou des commandes.
- Les grades sont des groupes LuckPerms dans `cases/cases-templates.yml` (`ranks`) : Vip, Vip+, Premium, Deluxe, Legend, Ultra avec des poids de 30 à 55. Renommez-les et ajoutez les vôtres ; un grade temporaire utilise `parent addtemp ... accumulate` et prolonge celui que le joueur a déjà.
- Si un grade **inférieur** à celui du joueur tombe, le prix est retiré (`lower-rank: reroll`, par défaut). Avec `lower-rank: compensate`, le joueur récupère ce qu'il a dépensé — la clé ou l'argent — et peut rouvrir.
- Depuis 1.3.6 c'est pareil pour un grade que le joueur **a déjà** : il ne tombe jamais deux fois. Dans le menu de la caisse ce grade affiche « ✔ Vous l'avez déjà » (ou « ✔ Vous avez un grade supérieur ») et « Un autre gain tombe à la place » (avec `compensate` — clé ou argent rendu).
- Garantie (`pity`) : après N ouvertures sans prix épique, la suivante est épique ou mieux. `daily-limit` — ouvertures par jour, `free-every-hours` — une ouverture gratuite.
- Le prix est enregistré avant l'animation : si le joueur part ou si le serveur s'arrête, il le reçoit à sa prochaine connexion.

<a id="totems"></a>
### Totems

Le **totem d'immortalité** ordinaire est un prix simple. Les **totems magiques** agissent tant qu'ils sont dans la main secondaire et disparaissent à la fin de leurs jours (`totems` dans `cases/cases-templates.yml`) :

| Totem | Effet |
|---|---|
| `luck` | Chance et **+20 % d'argent** avec `/sell` |
| `miner` | Célérité II |
| `night` | Vision nocturne |
| `speed` | Rapidité II et saut amélioré |
| `keeper` | n'importe où dans l'inventaire : à la mort, objets et XP restent, le totem se brise |

Les totems ne se lancent pas et ne se posent pas. En donner un : `/ibcase givetotem <joueur> luck 3`.

Les coffres placés sont enregistrés dans `cases/cases.yml`, le contenu et les prix dans `cases/cases-templates.yml`. → [Réglages](CONFIG.fr.md#cases) · [Textes des modèles](#template-texts)

---

<a id="casino"></a>
## 17. Casino

Neuf jeux dans un menu : `/casino` ouvre une fenêtre avec une belle icône pour chaque jeu — un clic ouvre le jeu. Le casino est **activé par défaut** (`casino.enabled: true`) : ce sont des jeux d'argent, désactivez-le (`false`) là où vos règles ne le permettent pas. Chaque jeu se désactive séparément et a sa commande, ses alias, sa monnaie, ses limites de mise et ses boutons de mise rapide.

<a id="casino-games"></a>
### Les jeux

| Jeu | Commande | Contre | Comment ça marche |
|---|---|---|---|
| **Pile ou face** | `/coinflip` (`/cf`) | joueurs | Un tableau de paris ouverts : `/cf 1000 heads` place un pari, n'importe qui peut le prendre dans `/cf`. Défi direct : `/cf <joueur> <montant>`, l'autre reçoit **[Accepter] [Refuser]**. 50/50, la pièce tourne dans un menu. |
| **Jackpot** | `/jackpot` (`/jp`) | joueurs | Tout le monde met de l'argent dans la cagnotte de sa carte. Quand le deuxième joueur arrive, un minuteur démarre (`duration-seconds`, 60). Votre chance = votre part : 750 sur 1000 — 75 %. Une roue de têtes choisit le gagnant. |
| **Pierre, feuille, ciseaux** | `/rps <joueur> <montant>` | joueurs | Défi → acceptation → les deux choisissent dans un menu (`pick-seconds`, sinon au hasard). Une égalité rend les deux mises. |
| **Crash** | `/crash` | serveur | Mises pendant `betting-seconds` (10), puis le multiplicateur monte ×1.00, ×1.20, ×2.50… Encaissez avec le bouton ou `/crash cashout` avant le crash. `/crash 1000 2` — encaissement automatique à ×2. |
| **Roulette** | `/roulette` | serveur | Un tour toutes les `round-seconds` (30). 15 cases : 7 rouges ×2, 7 noires ×2, 1 verte ×14. Misez dans le menu ou `/roulette red 500`. |
| **Mines** | `/mines` | serveur | Un champ 5×5, de 1 à 24 mines (`/mines 500 5`). Chaque case sûre augmente le multiplicateur ; encaissez quand vous voulez. Une mine — la mise est perdue. Fermer le menu encaisse. |
| **Tour** | `/tower` | serveur | 5 étages ; à chaque étage une dalle est un piège. Facile — 4 dalles, moyen — 3, difficile — 2 (sommet ×32 avant l'avantage). Encaissez après n'importe quel étage. |
| **Machines à sous** | clic sur une machine | serveur | Trois rouleaux, trois identiques ou une paire paient (la table est dans le menu). Les machines sont sur des blocs : regardez un bloc, `/slots create <id>`. |
| **Blackjack** | `/blackjack` (`/bj`) | serveur | Carte, rester, doubler. Le croupier tire jusqu'à 17. Une victoire paie ×2, le blackjack 3:2, l'égalité rend la mise. |

Chaque commande sans arguments ouvre le menu du jeu avec des boutons de mise rapide (`quick-bets`) et « Votre montant… » — le montant s'écrit dans le chat.

<a id="casino-limits"></a>
### Limites, taxe et équité

- **Quelle carte.** Les mises et gains vont sur la carte où se trouve le joueur. Un hologramme, bouton, PNJ ou machine avec une carte joue pour cette carte même au hub : `/ibholo create casino virus`, `/ibholo create jackpot virus`, action de bouton ou de PNJ `casino:crash:virus`, `/slots create lucky1 virus`, `/casino crash virus`. Le menu du casino affiche la carte. `casino.disabled-maps: [hub]` ferme le casino pour ces cartes.
- **Parties par jour.** Chaque jeu contre le serveur a `daily-plays: 10` — 10 manches par jour et par joueur. `0` — sans limite. Les jeux entre joueurs ont `0` par défaut. `ibeconomy.casino.unlimited` retire la limite d'un joueur ou d'un groupe.
- **Limite de pertes par jour.** `casino.daily-loss-limit` — combien un joueur peut perdre par jour dans tous les jeux réunis. `0` (défaut) — désactivée.
- **Taxe.** Dans les jeux entre joueurs, le gagnant reçoit la cagnotte moins `fee-percent` (5 %) ; la taxe va au [trésor](#treasury) (`treasury.collect.coinflip` pour pile ou face, `treasury.collect.casino` pour le jackpot et PFC).
- **Avantage du serveur.** `house-edge` (10 %) au crash, aux mines et à la tour ; la roulette paie selon `payout-red|black|green` ; la table des machines rend ≈ 94,8 % sur la durée (le nombre est dans le menu). Symboles et gains dans `casino.slots.symbols`.
- **Monnaies.** Seulement la monnaie principale par défaut. Rubis et autres monnaies seulement avec `casino.allow-extra-currencies: true` et la monnaie dans `currency` du jeu.
- **Doubles comptes.** `block-alts: true` — impossible de jouer contre son propre second compte (même IP).
- **Gros gains.** Un gain supérieur à `broadcast-win` (10 000) est annoncé dans le chat.
- **Sécurité.** La mise est prise avant la manche, le gain payé tout de suite. Si le serveur s'arrête au milieu d'une manche, la mise est rendue à la prochaine connexion. L'argent du casino apparaît dans l'historique comme `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND` (joueurs) et `HOUSE_BET`, `HOUSE_WIN` (serveur).

<a id="casino-slots"></a>
### Machines à sous

1. Posez n'importe quel bloc là où la machine doit être : distributeur, bloc musical, pot décoré.
2. Regardez-le et tapez `/slots create lucky1`. Les joueurs font un clic droit et jouent.
3. `/slots list` — toutes les machines, `/slots delete lucky1` — en retirer une. Tant que la machine existe, le bloc ne peut pas être cassé. Sauvegarde dans `casino-slots.yml`.

`play-by-command: true` — les joueurs ouvrent les machines avec `/slots` partout.

<a id="casino-holograms"></a>
### Hologrammes, boutons et PNJ

| Modèle | Affiche | Exemple |
|---|---|---|
| `casino` | top 3 des gagnants : sans carte — toutes les cartes, avec carte — cette carte (`/ibholo create casino virus`) ; clic — menu du casino | `/ibholo create casino` |
| `coinflip` | paris ouverts et le plus gros ; clic — tableau | `/ibholo create coinflip` |
| `jackpot` | cagnotte, joueurs et minuteur d'une carte, dernier gagnant ; clic — rejoindre | `/ibholo create jackpot anarchy` |
| `crash` | multiplicateur actuel et derniers résultats ; clic — jouer | `/ibholo create crash survival` |
| `roulette` | temps avant le tour et dernières couleurs ; clic — miser | `/ibholo create roulette survival` |

- **Un bouton pour chaque jeu :** `/ibholo create crashbtn button casino:crash` — le titre devient le nom du jeu dans la langue du joueur. `casino` sans jeu — tout le menu.
- **Un PNJ croupier :** `/ibtrader create dealer croupier` — le modèle `croupier` ouvre le menu du casino. Pour un jeu : `/ibtrader set dealer action casino:blackjack` — le croupier prend le nom du jeu dans la langue du joueur (sauf si vous lui avez donné votre propre nom).
- **Autres plugins** (Citizens, FancyNpcs, menus) : `/ibe open %player% casino:roulette`.

<a id="casino-commands"></a>
### Commandes, permissions, placeholders

| Commande | Ce qu'elle fait |
|---|---|
| `/casino` · `/casino <jeu>` | Menu du casino · ouvrir un jeu |
| `/casino stats [joueur]` | Joué, gagné, perdu, misé, profit dans chaque jeu |
| `/coinflip [<montant> [heads\|tails]] \| <joueur> <montant> [côté] \| accept\|deny <joueur> \| cancel \| toggle \| stats` | Pile ou face ; `cancel` — reprendre vos paris, `toggle` — refuser les défis |
| `/jackpot [montant]` · `/rps <joueur> <montant>` · `accept\|deny <joueur>` | Jackpot, pierre-feuille-ciseaux |
| `/crash [montant [auto]] \| cashout` · `/roulette [<red\|black\|green> <montant>]` | Crash, roulette |
| `/mines [montant [mines]]` · `/tower [montant [easy\|medium\|hard]]` · `/blackjack [montant]` | Mines, tour, blackjack |
| `/slots create <id> [carte]` · `delete <id>` · `list` | Machines à sous (admin) |

Permissions : `ibeconomy.casino` — le menu ; `ibeconomy.casino.<jeu>` — un jeu (tous `true` par défaut ; l'ancien `ibeconomy.coinflip` marche aussi pour pile ou face) ; `ibeconomy.casino.admin` (op) — `/slots create|delete` ; `ibeconomy.casino.unlimited` (personne) — pas de limite quotidienne.

Placeholders (`<jeu>` : `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`) :

| Placeholder | Valeur |
|---|---|
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` | Tous les jeux : manches, victoires, défaites, % de victoires |
| `%ibeco_casino_wagered%` · `%ibeco_casino_profit%` | Tous les jeux : argent misé, profit (peut être négatif) |
| `%ibeco_casino_<jeu>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Pareil pour un jeu |
| `%ibeco_casino_<jeu>_plays_left%` | Parties restantes aujourd'hui (`∞` — sans limite) |
| `%ibeco_casino_loss_left%` | Combien on peut encore perdre aujourd'hui (`∞` — sans limite) |
| `%ibeco_casino_top_<jeu\|all>_<n>_name%` · `_value` | Top par profit, place `n` |
| `%ibeco_casino_top_map_<carte\|all>_<n>_name%` · `_value` | Top d'une carte par profit (tous les jeux) ; `all` — toutes les cartes |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Paris ouverts sur le tableau, le plus gros |
| `%ibeco_jackpot_pot[_<carte>]%` · `_players` · `_left` · `_chance` | Jackpot d'une carte (ou de la vôtre) : cagnotte, joueurs, secondes, votre chance % |
| `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Dernier gagnant et cagnotte |
| `%ibeco_crash_multiplier[_<carte>]%` · `_state` · `_players` · `_left` | Crash : multiplicateur, état, joueurs, secondes avant le départ |
| `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash : derniers résultats, dernier point de crash |
| `%ibeco_roulette_left[_<carte>]%` · `_players` | Roulette : secondes avant le tour, joueurs |
| `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Roulette : derniers numéros, dernier numéro et couleur |

Les placeholders d'argent acceptent `_formatted` et `_short`. → [Réglages](CONFIG.fr.md#casino)

> [!NOTE]
> **Depuis 1.3.2.** L'ancienne section `coinflip:` est déplacée dans `casino.coinflip` au premier démarrage (commande, monnaie, limites, taxe, alias). Si pile ou face était activé, le casino s'active avec seulement pile ou face ; activez les autres jeux vous-même.

<a id="auction"></a>
## 18. Enchères et courrier

`/ah` (aussi `/auction`) — le marché des joueurs, comme GlobalMarketPlus, mais **chaque carte a ses propres enchères** : les lots d'Anarchy se vendent contre l'argent d'Anarchy et seulement sur Anarchy, la taxe va dans le [trésor](#treasury) de cette carte. Dans le hub (`auction.disabled-maps: [hub]`) les enchères ne s'ouvrent pas — le joueur voit sur quelles cartes elles marchent.

<p align="center"><a href="images/gallery/1.4.0-auction.png"><img src="images/gallery/1.4.0-auction.png" width="720"></a><br><sub>L'enchère d'une carte : catégories, tri, mes lots, courrier</sub></p>

<a id="auction-selling"></a>
### Vendre

Prenez l'objet en main et écrivez :

| Commande | Ce qui se passe |
|---|---|
| `/ah sell 500` | L'objet est mis en vente pour 500 de la première monnaie de `currencies` (dollars) pendant `duration-hours` (48). |
| `/ah sell 500 32` | Seulement 32 de la pile en main. |
| `/dmarket sell 40` · `/dmarket sell 40 16` | [Vendre en rubis l'objet en main](#donation-market) |
| `/ah bid 1000` | Une enchère : prix de départ 1000, dure `bid-duration-hours` (24). |

- **Le prix** va de `price-limits.<monnaie>.min` à `max` (`0` — sans limite).
- **Les frais de mise en vente** `listing-fee-percent` (0 par défaut) se paient à la mise en vente et au changement de prix ; ils vont au trésor.
- **La taxe** est prise sur l'argent du vendeur selon l'[échelle des rangs](#auction-ranks).
- **Objets interdits** — `blacklist` (bedrock, barrières, blocs de commande, générateurs, etc.). Ils ne s'envoient pas non plus par courrier.
- **Gros lots dans le chat :** `announce: true` et `announce-from: 1000` — un lot à partir de 1000 est annoncé sur sa carte.

<a id="auction-buying"></a>
### Acheter et enchérir

`/ah` ouvre le marché de la carte où vous êtes. Les lots sont au centre, les boutons autour :

| Où | Bouton | Ce qu'il fait |
|---|---|---|
| en haut à gauche | livre | Comment ça marche, votre taxe et votre limite |
| en haut au centre | catégorie · tri · recherche | Catégorie : tout, blocs, outils, armes, armure, nourriture, potions, enchanté, autre (clic — suivante, clic droit — précédente). Tri : plus récents, moins chers, plus chers, finissent bientôt. Recherche — écrivez une partie du nom dans le chat ; clic droit — effacer. |
| en haut à droite | barrière | Fermer |
| en bas | flèches | Pages ; Shift+clic — première ou dernière |
| en bas | votre tête | Mes lots |
| en bas au centre | papier | Page et nombre de lots ; clic — actualiser |
| en bas | wagonnet | Courrier (wagonnet à coffre et cadre vert si quelque chose attend) |

- **Prix fixe :** clic sur le lot → confirmer → l'argent est pris, l'objet va dans l'inventaire (s'il est plein — au courrier). Le vendeur reçoit l'argent tout de suite, moins la taxe, même hors ligne.
- **Offres :** clic sur un lot aux enchères — le menu propose l'offre suivante (`bid-step-percent`, 5% de plus) ; clic droit — votre propre offre dans le chat. L'argent de l'offre est bloqué ; si l'on vous surenchérit, il revient aussitôt avec un message.
- **Anti-snipe :** une offre dans les dernières `anti-snipe-seconds` (60) prolonge l'enchère de ce temps.
- **Fin de l'enchère :** le gagnant reçoit l'objet au courrier de cette carte, le vendeur l'argent moins la taxe. Aucune offre — l'objet revient au courrier du vendeur.
- `/ah player <pseudo>` — les lots d'un joueur, `/ah search <texte>` — recherche par nom.

<a id="auction-my"></a>
### Mes lots

`/ah my` (ou le bouton tête) — tous vos lots sur toutes les cartes. Clic — retirer le lot (l'objet va au courrier), Shift+clic — nouveau prix (prix fixe seulement). Un lot avec des offres ne se retire pas et ne change pas de prix.

<a id="auction-ranks"></a>
### Limites et taxe selon le rang

`limits` (combien de lots à la fois) et `tax` (%) sont des échelles de permissions. Toute permission ou groupe marche, pas seulement ceux de base : un joueur qui en a plusieurs reçoit la limite **la plus haute** et la taxe **la plus basse** ; `default` est pour tous les autres.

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
    "group.mycustom": 30     # votre propre groupe
  tax:
    default: 5
    "group.vip": 4
    "group.legend": 2
    "group.ultra": 1
```

Les clés avec un point s'écrivent entre guillemets. `group.<nom>` est la permission de groupe LuckPerms ; toute autre permission marche aussi (`"myserver.trader": 10`).

<a id="mail"></a>
### Courrier et colis

`/ibmail` (aussi `/mail`, `/parcels`) — la boîte aux lettres. Y arrivent les achats qui ne rentraient pas, les lots retirés et expirés, les enchères gagnées et les colis. Chaque objet appartient à une carte : il ne se prend que là (dans le hub vous voyez où il attend). Clic — prendre, l'entonnoir — tout prendre, une note se jette par clic droit. À la connexion, le joueur voit combien d'objets attendent.

`/ibmail send <joueur> [note]` — envoyer l'objet en main à un joueur (même hors ligne) sur la carte où vous êtes. `parcels: false` coupe les colis.

<a id="auction-admin"></a>
### Admin, hologrammes et PNJ

| Commande | Ce qu'elle fait |
|---|---|
| `/ah admin list [joueur]` | Les lots (avec numéros) |
| `/ah admin remove <id>` | Retirer un lot : l'objet revient au courrier du vendeur, les offres sont rendues |
| `/ah admin clear <joueur>` | Retirer tous les lots d'un joueur |

- **Hologramme :** `/ibholo create auction` — lots sur la carte, vos lots et limite, courrier ; clic — `/ah`.
- **Bouton / PNJ / autres plugins :** action `auction` (marché) ou `mail` (boîte) : `/ibholo create button auction`, `/ibtrader set <id> action auction`, `/ibe open %player% mail`.
- Lots et courrier sont dans `auction-data.yml` ; l'argent va dans l'historique comme `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`.

Permissions : `ibeconomy.auction` (tous) — `/ah` et `/ibmail` ; `ibeconomy.auction.admin` (op) — `/ah admin`.

| Placeholder | Valeur |
|---|---|
| `%ibeco_auction_lots%` | Vos lots maintenant |
| `%ibeco_auction_limit%` | Votre limite de lots |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Objets au courrier · `true`/`false` |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Lots sur votre carte · sur toutes les cartes |

**Les enchères d'une autre carte depuis le hub.** `/ah anarchy`, un hologramme `/ibholo create auction anarchy`, une action de bouton ou de PNJ `auction:anarchy` ouvrent les enchères d'Anarchy de partout : voir, acheter et enchérir avec l'argent d'Anarchy ; les achats arrivent au courrier d'Anarchy. On ne met en vente que sur la carte elle-même. Dans le hub, `/ah` affiche des boutons de cartes dans le chat. L'hologramme avec une carte montre ses lots (`%ibeco_auction_total_anarchy%`), sans carte — tous.

**Hologramme des meilleurs vendeurs :** `/ibholo create auction-top anarchy` — les meilleurs vendeurs d'Anarchy ce mois-ci (lots vendus), clic — les enchères d'Anarchy. Dans vos modèles : `{stats:auction-month:5}` ou `{stats:auction-all:10}` (depuis toujours).

→ [Réglages](CONFIG.fr.md#auction)

<a id="quests"></a>
## 19. Quêtes

> [!TIP]
> **Plus simple à la souris (1.5.7) :** `/ibe editor` → « Quêtes, métiers, récompenses » → Quêtes. [Pas à pas](#editor-rewards).

`/quests` (aussi `/tasks`) — chaque jour un joueur reçoit `daily-count` (3) quêtes et chaque semaine `weekly-count` (2) du pool de `game/quests.yml`. Chaque joueur a les siennes ; elles ne changent pas de la journée ou de la semaine. Une quête finie paie tout de suite : de l'argent sur la carte où elle a été faite, des commandes et de l'XP du pass de saison.

| Type | Compte | `filter` |
|---|---|---|
| `sell-money` | argent gagné avec `/sell` | — |
| `sell-items` | objets vendus avec `/sell` | — |
| `mine` | minerai miné (blocs qui rapportent) | matériau, p. ex. `DIAMOND` (tout minerai de diamant) |
| `kill` | monstres tués (qui rapportent) | monstre, p. ex. `ZOMBIE` |
| `case-open` | caisses ouvertes | id de la caisse |
| `auction-sell` · `auction-buy` | vendu · acheté aux enchères | — |
| `casino-play` · `casino-win` | parties de casino jouées · gagnées | jeu : `crash`, `mines`… |
| `daily` | récompense du jour prise | — |
| `chop` · `auction-lot` · `helper` · `job-join` · `clan-join` · `privat-place` · `shop-buy` · `kit` · `menu` · `bank` · `pay` · `order` · `realty` · `map-visit` (1.5.7) | [Quoi faire](#newbie-path) | — |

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
      name: "Miner 8 diamants"  # ou {t:clé} de lang
      icon: DIAMOND
      maps: [anarchy, survival] # vide — toute carte
      reward:
        money: 400            # sur la carte où c'est fait
        currency: ""          # "" — quests.currency ou la principale
        xp: 25                # XP du pass de saison
        commands: ["ibcase givekey %player% rare 1"]
```

- Les quêtes ne comptent pas sur `disabled-maps` (hub) ni hors de leurs `maps`.
- Le menu montre les barres de progrès, les récompenses et quand arrivent les nouvelles ; le bouton étoile ouvre le [pass de saison](#season-pass).
- Hologramme `/ibholo create quests`, action de bouton ou PNJ `quests`.
- L'argent va dans l'historique comme `QUEST`. Permission `ibeconomy.quests` (tous).

| Placeholder | Valeur |
|---|---|
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` | Quêtes du jour faites · données |
| `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Quêtes de la semaine faites · données |

**Chaque carte a ses propres quêtes.** Un joueur a un jeu et un progrès séparés sur chaque carte : les quêtes d'Anarchy ne comptent que sur Anarchy, l'argent est versé sur Anarchy. `quests.maps` — cartes avec quêtes (vide — toutes), `disabled-maps` — sans (hub). Une quête avec `maps:` n'est donnée que sur ces cartes. `/quests anarchy`, un hologramme `/ibholo create quests anarchy` ou l'action `quests:anarchy` ouvrent les quêtes de la carte depuis le hub ; dans le hub, `/quests` propose des boutons de cartes. Les placeholders prennent une carte à la fin : `%ibeco_quests_daily_done_anarchy%`, `%ibeco_quests_map%` — le nom de la carte.

**Hologramme des meilleurs en quêtes :** `/ibholo create quests-top anarchy` — qui a fait le plus de quêtes d'Anarchy ce mois-ci, clic — les quêtes d'Anarchy. Dans vos modèles : `{stats:quests-month:5}` ou `{stats:quests-all:10}` (depuis toujours). Sans carte, l'hologramme montre la carte où il se trouve.

→ [Réglages](CONFIG.fr.md#quests)

<a id="season-pass"></a>
## 20. Pass de saison

`/pass` (aussi `/battlepass`) — l'XP des quêtes monte le niveau du pass : chaque `xp-per-level` (100) XP est un niveau. Chaque niveau a deux récompenses : la **gratuite** pour tous et la **premium** pour les joueurs avec `premium-permission` (`group.vip` — VIP et tout rang qui en hérite). Une saison dure un mois (`reset: monthly`, aussi `weekly` ou `never`) ; ensuite l'XP et les récompenses prises repartent de zéro.

**Comment un joueur monte le passe, étape par étape :**
1. Il fait des quêtes sur la carte (`/quests`) : chaque quête donne de l'XP de passe (`reward.xp`), un événement avec `quest-xp-multiplier` en donne plus.
2. Chaque `xp-per-level` XP fait un nouveau niveau ; le menu et l'hologramme montrent le niveau et l'XP.
3. Il ouvre `/pass` (ou l'étoile du menu des quêtes) et clique sur une récompense atteinte. La gratuite est pour tous, la premium seulement avec `premium-permission` : les autres la voient verrouillée et peuvent la prendre plus tard, après l'achat du rang, tant que la saison dure.
4. Chaque récompense se prend une fois par saison. À la nouvelle saison, l'XP et les récompenses repartent de zéro.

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

- Une récompense : `money` + `currency` (`""` — la principale), `commands` (console, `%player%`), `text` (affichage dans le menu, `{t:clé}` et `{key:<caisse>}` marchent), `icon`.
- Les récompenses se prennent d'un clic dans le menu. Où va l'argent dépend de `pass.mode` (plus bas).
- `/pass addxp <joueur> <xp>` — donner de l'XP (admin ; p. ex. depuis un article de la boutique ou un plugin de votes).
- Hologramme `/ibholo create pass`, action de bouton ou PNJ `pass`. L'argent va dans l'historique comme `PASS`.

Permissions : `ibeconomy.pass` (tous), `ibeconomy.pass.admin` (op).

| Placeholder | Valeur |
|---|---|
| `%ibeco_pass_level%` · `%ibeco_pass_max%` | Niveau · dernier niveau |
| `%ibeco_pass_xp%` | XP de la saison |
| `%ibeco_pass_season%` | Saison (`2026-12`) |

**Par carte ou un seul pour le serveur** (`pass.mode`) :

- `per-map` (par défaut) — chaque carte de `pass.maps` (vide — toutes sauf `disabled-maps`) a son propre pass : sa propre XP (seulement des quêtes de cette carte), ses récompenses prises, l'argent de cette carte. Seulement sur Anarchy — `maps: [anarchy]`. Récompenses propres à une carte : `map-levels.anarchy.<niveau>.free/premium` (sinon les `levels` communs).
- `server` — un seul pass : XP des quêtes de toute carte ; l'argent va sur la carte où le joueur clique la récompense, dans le hub il choisit la carte par un bouton du chat.

`/pass anarchy`, un hologramme `/ibholo create pass anarchy` ou l'action `pass:anarchy` ouvrent le pass de la carte depuis le hub. `/pass addxp <joueur> <xp> [carte]` — sans carte, la carte actuelle du joueur. Les placeholders prennent une carte à la fin : `%ibeco_pass_level_anarchy%`, `%ibeco_pass_map%`.

<p align="center"><a href="images/gallery/1.4.0-quests-pass-events.png"><img src="images/gallery/1.4.0-quests-pass-events.png" width="720"></a><br><sub>Quêtes et passe de saison d'une carte · la liste des événements en menu et dans le chat</sub></p>

→ [Réglages](CONFIG.fr.md#season-pass)

<a id="economy-events"></a>
## 21. Événements économiques

Des événements planifiés : certains jours et à certaines heures, des multiplicateurs s'appliquent. Le début et la fin sont annoncés dans le chat. Les exemples de `economy/economy-events.yml` sont coupés — activez ceux qu'il vous faut.

| Réglage d'un événement | Ce qu'il fait |
|---|---|
| `days` | `[SAT, SUN]`, `[FRI]`… vide — chaque jour |
| `from` · `to` | `"18:00"` · `"22:00"` (heure du serveur ; `"22:00"`–`"02:00"` passe minuit) |
| `earnings-multiplier` | argent des monstres et du minerai ×N |
| `sell-multiplier` | prix de `/sell` ×N |
| `quest-xp-multiplier` | XP du pass des quêtes ×N |
| `shop-discount` | remise % dans la boutique (la plus grande remise du joueur compte) |
| `casino-edge-minus` | l'avantage du casino baisse d'autant de % (« happy hour ») |
| `maps` | seulement ces cartes ; vide — toutes |

```yaml
# plugins/IBEconomy/economy/economy-events.yml
economy-events:
  list:
    double-weekend:
      enabled: true
      name: "Week-end double"
      days: [SAT, SUN]
      from: "00:00"
      to: "23:59"
      earnings-multiplier: 2
      quest-xp-multiplier: 2
    friday-sale:
      enabled: true
      name: "Soldes du vendredi"
      days: [FRI]
      from: "18:00"
      to: "22:00"
      shop-discount: 20
```

Hologramme `/ibholo create eco-event` — l'événement en cours et son temps, ou le prochain.

| Placeholder | Valeur |
|---|---|
| `%ibeco_event_active%` · `%ibeco_event_on%` | L'événement en cours (vide sinon) · `true`/`false` |
| `%ibeco_event_left%` | Temps jusqu'à sa fin |
| `%ibeco_event_next%` · `%ibeco_event_next_in%` | Le prochain événement · temps jusqu'à lui |

**La liste des événements :** `/events` (`/ecoevents`, permission `ibeconomy.events`), un clic sur l'hologramme `eco-event` ou l'action `events` montrent tous les événements : lequel est en cours et le temps restant, jours, heures, cartes et bonus. `economy-events.click: chat` — dans le chat, `menu` — un menu avec icônes.

<p align="center"><a href="images/gallery/1.4.0-holograms.png"><img src="images/gallery/1.4.0-holograms.png" width="720"></a><br><sub>Hologrammes : l'enchère de deux cartes, le passe de saison, les quêtes, un événement économique, les meilleurs aux quêtes et vendeurs du mois</sub></p>

→ [Réglages](CONFIG.fr.md#economy-events)

<a id="main-menu"></a>
## 22. Menu principal

`/ibmenu` ouvre toutes les fonctions dans une seule fenêtre : banque, dépôts à terme, virement, historique, boutique, enchères, quêtes, passe de saison, casino, top, récompense quotidienne, courrier, immobilier, change, primes, loterie. En haut, le solde et la carte ; les boutons des fonctions désactivées sont masqués. Aussi dans le menu : assurance, comptes partagés, objectifs, /sell, événements, argent entre cartes, parrainages, prix du top, panthéon.

<p align="center"><a href="images/gallery/1.5.2-ibmenu.png"><img src="images/gallery/1.5.2-ibmenu.png" alt="Le menu /ibmenu, les deux pages" width="800"></a><br><sub>Le menu <code>/ibmenu</code>, les deux pages</sub></p>

**Ce que voient les joueurs**
- **Serveur et client 1.21.6 ou plus récents** — une vraie fenêtre Minecraft (dialogue) avec des boutons en colonnes. **Envoyer de l'argent** ouvre un formulaire avec les champs « Pseudo du joueur » et « Montant » et le bouton **Confirmer**. Aucun pack de ressources n'est nécessaire.
- **Les autres** — serveur sous 1.21.6, ancien client via ViaVersion, joueur Bedrock — ont un menu-coffre avec les mêmes boutons. Un bouton avec des champs met la commande dans la ligne de chat.
- Fonctionne sur Paper, Purpur, Folia, Spigot et les hybrides (Youer, Mohist, Arclight) : la fenêtre s'ouvre avec la commande vanilla `/dialog`.

**Fenêtres des fonctions.** En 1.21.6+ les boutons ouvrent aussi des fenêtres : **banque** (niveau, épargne, intérêts, déposer / retirer avec un champ de montant, tout, monter de niveau), **dépôts** (plans, ouvrir — plan dans une liste et montant, fermer), **change** (paire dans une liste et montant), **loterie**, **assurance**, **primes**, **comptes partagés**, **objectifs**, **récompense quotidienne**, **top**. `/bank` ouvre aussi la fenêtre de la banque. Les écrans avec objets restent des coffres. `menu.dialog-screens: false` — anciens menus.

**Section admin** — `/ibmenu admin` ou le bouton **Gestion** en bas (permission `ibeconomy.menu.admin`, les OP l'ont) : joueurs, donner / retirer / définir de l'argent (formulaire), historique du joueur, trésor, hologrammes, marchands, sauvegarde, mises à jour, rechargement. Chaque bouton demande aussi sa propre permission.

**Le bouton « Retour » (1.5.4).** En bas de chaque fenêtre, un seul bouton : revenir à la fenêtre précédente, pas à pas. Ouverte par commande ou PNJ : au menu principal de la carte, sinon au menu d'économie. Depuis une fenêtre admin : à la section admin. Désactiver : `menu.home-button: false`.

**Ordre des boutons et pages (1.4.5).** Pas de numéros de case : les boutons suivent l’ordre de `menu.buttons` (et `menu.admin.buttons`), ceux qui sont masqués ne prennent pas de place. Vous voulez votre bouton en troisième ? Mettez-le troisième dans la liste. La fenêtre de dialogue montre tous les boutons et défile. Le coffre montre 28 boutons par page (4 rangées de 7) ; au-delà, des pages apparaissent : « ← Page précédente » en bas à gauche, « Page suivante → » en bas à droite, le numéro de page dans le titre. Avec 28 ou moins, pas de flèches. Exemple : 25 boutons standard + 5 à vous = 30 → la page 1 en a 28, la page 2 en a 2.

**Boutons admin et permissions.** Il faut d'abord `ibeconomy.menu.admin` (sinon pas de bouton **Gestion** et `/ibmenu admin` ne s'ouvre pas), puis chaque bouton a sa permission — pas de permission, pas de bouton. `ibeconomy.admin` les inclut toutes (comme un OP).

| Bouton | Permission |
|---|---|
| Joueurs, Sauvegarde, Vérifier les mises à jour, Recharger la config | `ibeconomy.admin` |
| Donner, Retirer, Définir le solde | `ibeconomy.eco` |
| Historique du joueur | `ibeconomy.eco.history` |
| Trésor | `ibeconomy.treasury` |
| Hologrammes | `ibeconomy.holo` |
| Marchands | `ibeconomy.trader.admin` |

Exemple : un modérateur qui peut seulement donner de l'argent et voir l'historique (LuckPerms) :
```
/lp group moder permission set ibeconomy.menu.admin true
/lp group moder permission set ibeconomy.eco true
/lp group moder permission set ibeconomy.eco.history true
```
Il voit **Gestion** et dedans seulement Donner / Retirer / Définir le solde et Historique du joueur. Pour tester, retirez l'OP (`deop <pseudo>` dans la console) et donnez-vous les permissions. La permission d'un bouton se change dans `menu.admin.buttons.<bouton>.permission`.

**Vos boutons** — dans `interface/menu.yml` → `menu.buttons` (et `menu.admin.buttons`) :
```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  buttons:
    spawn:
      command: "spawn"
      icon: COMPASS
      title: "&aAu spawn"
    gift:
      command: "pay {player} {amount}"
      inputs: [player, amount]
      title: "&dOffrir de l'argent"
```

**Boutons réservés aux VIP** — ajoutez `permission` au bouton (par exemple `permission: "group.vip"`, donnée avec LuckPerms : `/lp group vip permission set group.vip true`) : sans la permission le bouton n'apparaît ni dans la fenêtre ni dans le coffre. Les PNJ d'autres plugins (Citizens, ZNPCs...) ouvrent le menu avec la commande console `ibe open %player% menu`.
`action` — toute action de clic (comme les hologrammes), `command` — une commande joueur, `inputs` — les champs de la fenêtre. `style: chest` — coffre pour tous. Hologrammes, marchands ou PNJ ouvrent le menu avec l'action `menu`. Le pack de ressources est facultatif.

**Fenêtres ou coffres ?** Depuis 1.5.5, tous les menus sont des coffres normaux : `menu.style: chest`. Pour les fenêtres de dialogue de Minecraft (1.21.6+) : `menu.style: auto` ou `/ibe editor` → « Fenêtres de dialogue ».

**Nouveau serveur avec un seul monde.** Vous venez d'installer le plugin et n'avez que `world` : l'horloge de la case 9 et `/ibm` ouvrent le menu du hub, ANARCHY et SURVIVAL y ouvrent les menus de ces cartes, et `/shop`, `/ibkit`, `/storage`, `/smith` marchent aussi dans votre monde pour tout voir. Le chat précise que la carte n'existe pas encore. Quand vous êtes prêt :

1. Créez les mondes, p. ex. `/mv create survival normal` (plugin Multiverse).
2. Notez-les dans `world-groups` de `config.yml` : `survival: [survival, survival_nether, survival_the_end]`.
3. Vos cartes ont d'autres noms : écrivez-les dans la ligne `maps:` de `menus/survival.yml`, `menus/anarchy.yml`, `shops/server-shops.yml`.
4. `/ibe reload`. Désormais tout marche seulement sur ses cartes.

Vous gardez un seul monde ? Mettez-le dans `maps` de `menus/survival.yml` et de la boutique Survie : `maps: [world]`. Pas besoin de l'aperçu : `menu.one-world-preview: false`.

Plus court ? `menu.command: menu` ou `menu.aliases: [menu, m]` — alors `/menu` marche aussi (si aucun autre plugin ne l'utilise).

→ [Réglages](CONFIG.fr.md#main-menu)


---

<a id="custom-menus"></a>
## 23. Menus personnalisés (remplace DeluxeMenus)

> [!TIP]
> **Plus simple à la souris (1.5.7) :** `/ibe editor` → « Menus ». [Pas à pas](#editor-menus).

Les menus personnalisés sont des fenêtres-coffres que vous dessinez vous-même : quel objet dans quelle case, quel texte, ce que fait un clic. DeluxeMenus n'est plus nécessaire — **ses fichiers fonctionnent ici tels quels**.

**Où ils se trouvent.** Dossier `plugins/IBEconomy/menus/`. Un fichier = un menu, nom du menu = nom du fichier : `menus/donate.yml` → menu `donate`. Les sous-dossiers marchent : `menus/shop/ores.yml` → menu `ores`. Au premier démarrage de 1.4.5, quatre menus prêts apparaissent :

| Fichier | Ce que c'est | Ouvrir |
|---|---|---|
| `hub.yml` | Menu du hub : VIRUS, OLD, PARTY GAMES sont un exemple — changez noms et mondes ou supprimez les blocs ; ANARCHY et SURVIVAL ouvrent le [choix du serveur](#map-menus). L'horloge du hub l'ouvre. | `/hubmenu` |
| `shop-example.yml` | Exemple de boutique sur 2 pages : minerais, nourriture, un article en rubis. | `/ibmenus open shop-example` |
| `example.yml` | **Un tutoriel** : chaque option commentée en anglais et en russe. Commencez par lui. | `/ibexample` |

**Les menus prêts sont vos modèles.** Le plugin les place une fois dans `menus/` ; ensuite ce sont des fichiers normaux : modifiez-les à votre guise. Après chaque modification — `/ibmenus reload`.
- **Retirer un bouton** — supprimez tout son bloc : la ligne avec son nom (ex. `lottery:`) et toutes les lignes indentées dessous.
- **Le déplacer** — changez `slot:` (0–53, rangée du haut 0–8).
- **Changer un texte** — écrivez le vôtre à la place de `{t:clé}` ou changez la clé dans `lang/<langue>.yml`.
- **Changer l'icône** — `material: DIAMOND` ou une tête `basehead-...`.
- **Ajouter un bouton** — copiez-en un, donnez un nouveau nom et un `slot` libre.
- **Votre menu** — nouveau fichier dans `menus/` (étapes ci-dessous) ou copie de `example.yml`.

**Comment le plugin suit les menus prêts (fichier `menus/.installed`).** Liste de service, n'y touchez pas. Un menu **non modifié** se met à jour seul avec le plugin ; un menu **modifié** n'est plus jamais touché ; un menu **supprimé** ne revient pas. Retrouver la version d'origine : supprimez le fichier et sa ligne dans `.installed`, puis `/ibmenus reload`.

**Permissions sur les menus et les boutons (LuckPerms ou tout plugin de permissions).**
- **Tout le menu** — `permission: menu.vip` dans le fichier : seuls les joueurs ayant cette permission peuvent l'ouvrir (`/lp group vip permission set menu.vip true`). `permission-message` — votre texte de refus.
- **Un bouton** — `permission:` sur le bouton : visible seulement avec la permission. Avec `!` — l'inverse, seulement **sans**.
- **Conditions** — afficher un bouton, autoriser le clic ou l'ouverture selon l'argent, les objets, l'XP, les placeholders.
- Les admins ouvrent tout menu avec `/ibmenus open <menu> [joueur]` (`ibeconomy.menus.admin`).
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

**Commandes**

| Commande | Effet | Permission |
|---|---|---|
| `/ibmenus open <menu>` | ouvrir un menu pour soi | le `permission:` du menu |
| `/ibmenus open <menu> <joueur>` | ouvrir un menu à un joueur (console, PNJ d'autres plugins) | `ibeconomy.menus.admin` |
| `/ibmenus list` | les menus et leurs commandes | `ibeconomy.menus.admin` |
| `/ibmenus reload` | recharger les fichiers après modification (et enregistrer les nouvelles commandes) | `ibeconomy.menus.admin` |

Hologramme, PNJ marchand, bouton de `/ibmenu` : l'action `open:<menu>` — p. ex. `/ibholo set welcome click open:hub`, `/ibtrader set bob action open:donate`. PNJ Citizens : la commande console `ibmenus open donate %player%`.

**Étape 1. Un menu vide.** Créez `menus/donate.yml` :
```yaml
command: donate            # /donate opens the menu (a list works too: [donate, d])
title: "&6&lDonate"        # window title: &colours, &#FF8800, <gradient:#ff0000:#ffff00>text</gradient>
rows: 3                    # 1-6 rows (or size: 27)
frame: ORANGE_STAINED_GLASS_PANE   # a frame around the edges (or "" — none)
items: {}
```
Tapez `/ibmenus reload`, puis `/donate` — une fenêtre vide avec un cadre s'ouvre.

**Étape 2. Un bouton.** Les cases se comptent depuis zéro : rangée du haut 0–8, deuxième 9–17, troisième 18–26 et ainsi de suite jusqu'à 53.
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
Pas assez de rubis — le joueur reçoit un message et rien ne s'exécute.

**Clics différents.** Dans `actions:` : `left`, `right`, `shift-left`, `shift-right`, `middle` (molette) et `any` (tout le reste) :
```yaml
  warp:
    slot: 11
    material: COMPASS
    name: "&aTeleports"
    actions:
      left: ["[player] spawn", "[close]"]
      right: ["[open] warps"]
```

**Toutes les actions**

| Action | Effet |
|---|---|
| `[player] commande` | commande en tant que joueur |
| `[console] commande` | commande en tant que console (`%player%` — le pseudo) |
| `[message] texte` · `[broadcast] texte` | message au joueur · à tous |
| `[actionbar] texte` · `[title] titre;sous-titre` | texte au-dessus de la barre · à l'écran |
| `[sound] SON [volume] [hauteur]` | un son (`UI_BUTTON_CLICK`, `ENTITY_PLAYER_LEVELUP`...) |
| `[open] menu` | ouvrir un autre menu (comme `[openguimenu]` dans DeluxeMenus) |
| `[back]` | revenir au menu précédent |
| `[next-page]` · `[prev-page]` | page suivante · précédente |
| `[close]` · `[refresh]` | fermer · redessiner (soldes à jour) |
| `[action] action` | toute action IB Economy : `bank`, `pay`, `history`, `auction`, `mail`, `jobs`, `boosters`, `daily`, `quests`, `pass`, `top`, `casino:crash`, `case:donate`, `trader:<id>`, `job:<métier>`, `menu`... |
| `[takemoney] 500 [monnaie] [carte]` · `[givemoney] 500 [monnaie] [carte]` | retirer · donner de l'argent (sans monnaie — la principale, sans carte — celle du joueur) |
| `[giveexp] 100` · `[takeexp] 5L` | expérience (`L` — niveaux) |
| `[chat] texte` | le joueur l'écrit dans le chat |

Avant une action : `<delay=20>` (attendre 20 ticks = 1 seconde) et `<chance=50>` (s'exécute avec 50 % de chance) : `"<delay=40><chance=10>[givemoney] 1000"`.

**Placeholders.** Dans les noms, descriptions et actions : `%player%` et tout placeholder PlaceholderAPI. Les nôtres `%ibeco_…%` marchent **même sans PlaceholderAPI** : `%ibeco_balances%`, `%ibeco_balance_rubies_formatted%`, `%ibeco_daily_streak%`, `%ibeco_jobs%`, `%ibeco_booster%`... Les textes `{t:clé}` viennent de `lang/<langue>.yml` dans la langue du joueur — un menu en 10 langues d'un coup. `update-interval: 10` — redessiner toutes les 10 secondes.

**Objets et têtes**
- `material: DIAMOND` — n'importe quel objet ; `amount: 16` — la quantité.
- `head-self` — la tête du joueur **avec son skin** (aussi sur serveur hors ligne), `head-Notch` — par pseudo, `basehead-<base64>` — d'un site de têtes (minecraft-heads.com, champ « Value »), `texture-<id>` — par id de texture.
- `enchantments: ["sharpness;5"]`, `glow: true`, `hide-attributes: true`, `hide-flags: true`, `model-data: 1001` (CustomModelData), `item-model: "mypack:coin"` (1.21.4+).
- `slots: [0, 8, "45-53"]` — une icône dans plusieurs cases (cadres, bandes).

**Qui voit un bouton**
- `permission: group.vip` — seulement avec la permission ; `permission: "!group.vip"` — seulement **sans** (p. ex. « Acheter VIP » qui disparaît après l'achat).
- `feature: jobs` — seulement si cette fonction d'IB Economy est activée dans config.yml.
- Deux icônes dans une case — la première qui convient s'affiche, `priority` fixe l'ordre (plus petit — d'abord). Voir `daily-ready` et `daily-wait` dans `example.yml`.

**Conditions (comme DeluxeMenus).** `view-requirement` — afficher l'icône ou non, `click-requirement` (ou `left-click-requirement`...) — clic autorisé, `open-requirement` — ouverture autorisée :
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
Types : `has permission`, `has money` (`amount`, `currency`), `has item` (`material`, `amount`), `has exp` (`amount`, `level: true`), `string equals`, `string equals ignorecase`, `string contains`, `regex matches`, comparaisons `>=` `<=` `==` `!=` `>` `<` (champs `input` et `output`). `!` devant inverse : `"!has permission"`. `deny-commands` — en cas de refus, `success-commands` — en cas de succès, `optional: true`, `minimum-requirements: 2`.

**Articles de boutique.** Une icône avec `shop:` devient un article — les lignes de prix s'ajoutent seules :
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
Clic gauche — acheter 1, Shift+gauche — acheter une pile (`stack`, 64 par défaut), clic droit — vendre 1, Shift+droit — vendre une pile, clic molette — vendre **tout** de l'inventaire. `buy: 0` — pas en vente, `sell: 0` — pas racheté. L'argent est celui de la carte du joueur ou le solde commun (rubis). Les objets nommés ou enchantés ne sont pas rachetés.

**Prix flottants** (`custom-menus.dynamic-prices.enabled: true`) : toutes les `step` (64) unités achetées, le prix monte de `change-percent` (5 %), jusqu'à `max-percent` (200 %) ; toutes les 64 vendues, il baisse, jusqu'à `min-percent` (50 %). Chaque heure il revient de `recover-percent-per-hour` (10 %). La description affiche « ▲ Prix +10% (très demandé) ». `per-map: true` — un prix par carte.

**Pages.** Une icône avec `page: 2` est en page 2, `page: 0` — sur toutes. Les boutons de page utilisent `[prev-page]` et `[next-page]`. `{page}` et `{pages}` dans le titre. Exemple prêt — `shop-example.yml`.

**Passer de DeluxeMenus — 3 étapes**
1. Copiez les fichiers de `plugins/DeluxeMenus/gui_menus/` vers `plugins/IBEconomy/menus/`.
2. Supprimez DeluxeMenus (sinon les deux veulent les mêmes commandes) et redémarrez (ou `/ibmenus reload`).
3. Ouvrez les menus avec leurs commandes habituelles (`open_command`). Pris en charge : `menu_title`, `open_command`, `size`, `items`, `material` (et `basehead-`), `slot`/`slots`, `display_name`, `lore`, `left_click_commands`, `right_click_commands`, `shift_*`, `middle_click_commands`, `*_requirement`, `view_requirement`, `open_requirement`, `priority`, `[player]`, `[console]`, `[message]`, `[openguimenu]`, `[close]`, `[refresh]`, `[sound]`, `[takemoney]`, `[givemoney]`, `<delay=>`. Depuis 1.4.6, `args` et `[connect]` marchent aussi. Non pris en charge : seulement les conditions `javascript` — remplacez-les par des conditions normales. Astuce : remplacez les « racheteurs » faits de `[takemoney]`/`[console] give`/`checkitem` par `shop: {buy, sell}` — 1 ligne au lieu de 60.

**Racheteurs sans PNJ.** L'action `trader:<modèle>` ouvre la boutique d'un modèle de marchand depuis un menu, sans PNJ, sur la carte du joueur : `[action] trader:ore-buyer`, `trader:farmer`, `trader:fisher`, `trader:hunter`, `trader:lumberjack`, `trader:blacksmith`. Prix et articles de `shops/traders-templates.yml`.

**Retour, vérification des commandes et mise à jour des menus prêts.** `[back]` ramène au menu précédent, même après avoir tourné les pages ; ouvert par une commande — au Menu principal (`menu.home-menu`). La condition `type: has command` + `command: hub` n'affiche un bouton que si le serveur a cette commande — par exemple, n'afficher un bouton de warps que si `/warp` existe.

**Spawn, hub et mondes sans autres plugins.** `[action] spawn` — la commande `/spawn` si elle existe (CMI, EssentialsX), sinon le point d'apparition du monde actuel (`/setworldspawn`). `[action] hub` — `/hub` s'il existe, sinon téléportation vers le monde de `menu.hub-world` (par défaut `hub`, casse ignorée). `[action] world:survival` — vers n'importe quel monde ; les boutons de `hub.yml` fonctionnent ainsi. Commande absente — les admins voient un indice dans le chat. Les menus prêts non modifiés se mettent à jour avec le plugin ; modifiés ou supprimés, ils restent. `example` et `shop-example` ne s'ouvrent qu'aux admins (`ibeconomy.menus.admin`).

**Arguments de menu (1.4.6) — un menu au lieu de dix.** Un argument est un mot que le joueur tape après la commande du menu. Il entre dans le menu à la place de `{nom}` : titre, noms et descriptions des boutons, actions et conditions. Un fichier pour beaucoup de menus identiques : `/shop ore-buyer`, `/shop farmer`.
- `args: [category]` — la liste des noms. `/shop farmer` → `{category}` = `farmer`.
- Plusieurs : `args: [target, amount]` → `/gift Steve 100`. Le dernier prend le reste de la ligne.
- Pas assez de mots — le joueur voit la bonne syntaxe ; `args-usage-message` — votre message.
- Ouvrir avec des arguments : `[open] shop farmer`, `open:shop farmer` sur un hologramme ou PNJ, `open: shop farmer` sur un objet de menu, `/ibmenus open shop <joueur|-> farmer`.
- Les pages et `[back]` gardent les arguments. N'appelez pas un argument `player` — `{player}` est déjà le pseudo.
- **Attention :** le joueur peut taper n'importe quoi. Mettez un argument dans `[console]` seulement dans un menu admin ou vérifiez-le par une condition (`regex matches`).

Exemple 1 — une boutique pour tous les racheteurs :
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

Exemple 2 — un menu à deux arguments (admins seulement) :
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

**Vers un autre serveur du réseau (1.4.6).** `[connect] lobby` dans un menu (ou l'action `connect:lobby` sur un hologramme, PNJ, objet de menu) envoie le joueur sur le serveur `lobby` de votre réseau BungeeCord ou Velocity. Rien à configurer.

**Exemple : des PNJ au spawn qui ouvrent des menus.** Trois PNJ autour du spawn : un zombie ouvre le menu des warps (`menus/warps.yml`), un creeper le menu principal (`main`), un villageois la boutique (`menus/shop.yml`).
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
- Placez-vous à l'endroit et regardez le centre du spawn : le PNJ regarde pareil. `look off` — il ne tourne pas la tête.
- Déplacer : `/ibtrader move <id>`. Indice en trop — `/ibtrader set <id> hint off`.
- PNJ avec skin de joueur — Citizens ou FancyNpcs avec la commande de clic `ibmenus open shop <p>` (Citizens; FancyNpcs: `{player}`).
- Un hologramme à la place : `/ibholo set <nom> click open:shop` ; un kit au clic : `action kit:daily`.

**Bedrock.** Les joueurs Bedrock (Geyser) reçoivent les mêmes menus sous forme de formulaire à boutons.

**Un menu pour l'économie et un par carte.** Depuis la 1.5.4, il n'y a plus de « Menu principal » commun (`menus/main.yml`). `/ibmenu` : toutes les fonctions d'économie. `/ibm` : le menu de la carte où vous êtes (Anarchie, Survie ou le vôtre avec `hand-item: true`) ; sinon, le menu du hub. Votre ancien `main.yml` est dans `menus/before-1.5.4/` : pour le retrouver, déplacez-le dans `menus/` sous un autre nom, par exemple `my.yml`, et écrivez `home-menu: my` dans `config.yml`. Les boutons `[open] main` marchent toujours : ils ouvrent le menu de la carte ou celui du hub.

**Un bouton dans certains mondes seulement.** `worlds: [anarchy, anarchy_nether]` sur un bouton : visible seulement là ; `if-world: anarchy_hub` : seulement si ce monde existe. Deux boutons peuvent partager une case : la plus petite `priority` gagne. `[action] world:anarchy_hub 5` : téléportation après 5 secondes immobile ; bouger ou subir des dégâts annule.

**Hub et argent.** Sur les cartes sans gains (`no-income-maps`, souvent le hub), les menus ne versent pas l'argent de cette carte : `[givemoney]` sans carte et la vente d'articles `shop:` affichent « impossible de gagner ici ». Pour une carte précise : `[givemoney] 100 dollars virus`.

**Noms dans la langue du joueur.** Écrivez `{t:clé}` dans le menu — le texte vient de `lang/<langue>.yml`. Clés prêtes : `cmx-main`, `cmx-classic`, `cmx-title-modes`, `cmx-title-hub`, `cmx-title-survival`, `cmx-title-anarchy`, `cmx-title-map`, `cmx-title-warps`, `cmx-shop`, `cmx-spawn`, `cmx-hub`, `cmx-rtp`, `cmx-go-world`, `cmx-click-go`, `cmx-back`, `cmx-close`... (liste complète à la fin de `lang/fr.yml`, lignes `cmx-`).

→ [Réglages](CONFIG.fr.md#custom-menus)

<a id="jobs"></a>
## 24. Métiers

> [!TIP]
> **Plus simple à la souris (1.5.7) :** `/ibe editor` → « Quêtes, métiers, récompenses » → Métiers. [Pas à pas](#editor-rewards).

Le joueur prend un métier et gagne de l'argent et de l'XP de métier en jouant normalement : couper du bois, miner, récolter, chasser, pêcher. Le salaire monte avec le niveau.

**Métiers fournis**

| Métier | Payé pour | Exemple |
|---|---|---|
| Bûcheron (`woodcutter`) | casser bûches, tiges, bois | chêne 1.5$ |
| Mineur (`miner`) | pierre, ardoise des abîmes, tous les minerais | minerai de diamant 20$, des abîmes 25$, débris 50$ |
| Fermier (`farmer`) | récolter des cultures **mûres** : blé, carottes, pommes de terre, betteraves, verrues, cacao, citrouille, pastèque, canne | citrouille 1.5$ |
| Chasseur (`hunter`) | tuer des monstres hostiles | enderman 8$, évocateur 25$, autres 1$ |
| Pêcheur (`fisher`) | pêcher à la canne | poisson tropical 12$ |
| Constructeur (`builder`) (1.5.4) | Bâtissez en planches, briques, verre et béton. Un même endroit ne paie qu'une fois. | `BRICKS` 0.3$ |
| Terrassier (`terraformer`) (1.5.4) | Creusez terre, sable, gravier et argile. | `CLAY` 0.6$ |
| Armurier (`weaponsmith`) (1.5.4) | Fabriquez épées, arcs, outils et armures. | `DIAMOND_SWORD` 12$ |
| Enchanteur (`enchanter`) (1.5.4) | Enchantez des objets à la table d'enchantement. Plus elle demande de niveaux, plus on gagne. | 1 niveau 0.4$ |

**Comment un joueur prend un métier**
- `/jobs` — le menu des métiers : ce qu'ils paient, votre niveau. **Clic gauche** — commencer, **clic droit** sur le vôtre — démissionner.
- `/jobs join miner`, `/jobs quit miner`.
- **Chez un PNJ.** L'admin place un employeur (debout sur place) : `/ibtrader create forester job-woodcutter` (aussi `job-miner`, `job-farmer`, `job-hunter`, `job-fisher`, `job-builder`, `job-terraformer`, `job-weaponsmith`, `job-enchanter`). Le joueur clique sur le PNJ — embauché. Il reclique — il voit son niveau et « recliquez sous 6 secondes pour démissionner ». `/ibtrader create jobs job-center` — une « Agence pour l'emploi » qui ouvre le menu de tous les métiers. Votre propre PNJ : `/ibtrader set <id> action job:farmer`.

**Argent et niveaux**
- L'argent est dans la monnaie `jobs.currency` (vide — la principale) sur la carte où l'on travaille. Versé une fois par minute en une ligne d'historique (et à la déconnexion) ; au-dessus de la barre : `Mineur +20$ | XP 120/300`.
- XP : chaque 1$ de salaire donne `xp-per-money` XP. Le niveau 2 demande `xp-base` (100), puis `xp-base × niveau^xp-power`. Maximum `max-level` (50).
- Chaque niveau donne **+5 %** de salaire (`level-bonus-percent`) : au niveau 11, un mineur gagne 50 % de plus.
- Les récompenses de niveau sont des commandes :
```yaml
# plugins/IBEconomy/game/jobs.yml
jobs:
  list:
    miner:
      level-commands:
        10: ["give %player% diamond_pickaxe 1", "broadcast %player% is a level 10 miner!"]
        25: ["lp user %player% permission set kits.miner true"]
```
- Les boosters (`applies-to: jobs`) et les événements « argent ×2 » s'appliquent aussi aux métiers.

**Limites et protection**
- `max-jobs: 1` — métiers simultanés ; plus par permission : `max-jobs-permissions: {ibeconomy.jobs.vip: 2}`.
- `rejoin-cooldown-minutes: 30` — après une démission, nouveau métier dans 30 minutes.
- `keep-level: true` — si vous revenez, le niveau est conservé.
- Non payé : blocs posés par des joueurs, cultures pas mûres, monstres de générateurs et d'œufs, créatif, cartes de `disabled-maps` (hub).

**Votre propre métier** — ajoutez-le dans `jobs.list` :
```yaml
    builder:
      name: "&e&lBuilder"
      description: "&7Place blocks — get money"
      icon: BRICKS
      place:
        "*": 0.05          # any block
        "*_CONCRETE": 0.2  # any concrete
```
Types de travail : `break`, `harvest`, `kill`, `fish`, `place`. La clé est un objet/bloc/monstre ; `*_LOG` — un masque, `*` — tout le reste.

Placeholders : `%ibeco_jobs%`, `%ibeco_job_miner_level%`, `%ibeco_job_miner%` (true/false).

→ [Réglages](CONFIG.fr.md#jobs)

<a id="boosters"></a>
## 25. Boosters

Un booster, c'est « gains ×2 pendant 30 minutes ». Il agit sur l'argent des monstres et minerais, `/sell` et les métiers (`applies-to: [earnings, sell, jobs]`).

**Joueurs :** `/booster` — un menu : ce qui est actif, tous les boosters avec prix et durée, clic pour acheter. `/booster buy x2`.

**Boosters prêts :**

| id | Multiplicateur | Durée | Prix |
|---|---|---|---|
| `x1_5` | ×1.5 | 30 min | 5000 d'argent normal |
| `x2` | ×2 | 30 min | 15000 d'argent normal |
| `x2-rubies` | ×2 | 60 min | 30 rubis |

**Votre booster** — dans `boosters.list` :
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
**Règles :** le même multiplicateur encore — la durée s'additionne ; un plus grand — remplace ; un plus petit ne peut pas être acheté tant qu'un plus grand est actif. `stack: true` — personnel et global se multiplient (×2 × ×2 = ×4), `false` — le plus grand l'emporte. `to-treasury: true` — l'argent va au trésor.

**Admins :** `/booster give <joueur> <id> [minutes]` — offrir (récompense de vote, don), `/booster clear <joueur>` — retirer.

Placeholders : `%ibeco_booster%`, `%ibeco_booster_left%`, `%ibeco_booster_global%`, `%ibeco_booster_global_left%`, `%ibeco_booster_total%`. Hologramme, PNJ, bouton : l'action `boosters`.

→ [Réglages](CONFIG.fr.md#boosters)

<a id="top-statues"></a>
## 26. Statues du top

Des porte-armures avec les skins des joueurs les plus riches et une étiquette : place, pseudo, montant. Elles se mettent à jour seules quand le top change.

**Poser un podium de trois statues**
1. Placez-vous à l'endroit de la **1re place** et **regardez d'où viennent les joueurs** (les statues regarderont pareil).
2. Tapez `/ibstatue podium spawn`.
3. Trois statues apparaissent : 1re là où vous êtes (armure en or), 2e à sa gauche (fer), 3e à sa droite (bronze), vues de face. Distance — `podium-spacing` (2 blocs), hauteur de chacune — `podium-heights: [0.5, 0.25, 0]`.

**Autres commandes** (permission `ibeconomy.statues.admin`)

| Commande | Effet |
|---|---|
| `/ibstatue podium <nom> [monnaie] [carte\|-] [stand\|head]` | trois statues d'un coup (`<nom>-1`, `-2`, `-3`) |
| `/ibstatue set <nom> <place> [monnaie] [carte\|-] [stand\|head]` | une statue de n'importe quelle place : `/ibstatue set fourth 4` |
| `/ibstatue move <nom>` | déplacer la statue là où vous êtes |
| `/ibstatue remove <nom>` | retirer la statue (un podium — les trois) |
| `/ibstatue list` · `/ibstatue update` | la liste · mettre à jour maintenant |

Exemples : `/ibstatue podium rich rubies` — top des rubis ; `/ibstatue podium anarchy dollars anarchy` — top des dollars de l'anarchie même si les statues sont au hub ; `/ibstatue podium heads - - head` — grosses têtes au lieu de porte-armures.

**Apparence** (`top-statues` dans holograms/top-statues.yml) : `style: stand` ou `head` (`head-scale`), `armor: false` — sans armure, `lines` — l'étiquette (`{color}`, `{place}`, `{name}`, `{amount}`, `{currency}`, `{map}`), `colors` — couleur de chaque place. Les skins viennent de `heads.yml` — le plugin retient le skin quand le joueur se connecte, donc les vrais visages s'affichent aussi en mode hors ligne. Une place vide affiche un crâne et « personne encore ».

**Une statue au hub.** Sur une carte sans argent propre (hub), indiquez quel top afficher : `/ibstatue podium spawn dollars virus`. Sans carte, la commande liste les cartes.

**Autant de podiums que vous voulez, sur toutes les cartes.** Chaque trio a son nom ; les nouveaux ne retirent jamais les anciens (comme les hologrammes). Le plus simple, sans nom : `/ibstatue podium` — nom et argent de la carte où vous êtes. Au hub, indiquez quelle carte afficher et mettez `-` à la place du nom : `/ibstatue podium - dollars virus`, `/ibstatue podium - dollars old`. Nom pris — les nouvelles reçoivent un numéro (`virus_2`), les anciennes restent ; le plugin donne le nouveau nom. Déplacer : `/ibstatue move <nom>` ; retirer : `/ibstatue remove <nom>` ; liste : `/ibstatue list`.

<a id="whole-server"></a>
**Statues et tops de toutes les cartes à la fois (1.5.7).** Le bouton de la carte, en haut des fenêtres « Placer des statues du top » et « Placer un hologramme ou un bouton », passe de l'endroit où vous êtes → **tout le serveur** → chaque carte. Au hub, « tout le serveur » est choisi d'emblée.

- **Tout le serveur :** les dollars de toutes les cartes s'additionnent, les kills, le temps de jeu et les clans aussi. Ce qui ne peut montrer qu'une carte (son trésor, les prix de la bourse, le jackpot…) devient gris : choisissez une carte pour cela.
- **Où vous êtes**, au hub : est gris ce qui n'y existe pas, comme les dollars.
- **Les rubis** et toute monnaie à solde unique pour le serveur (`per-world-group: false`) montrent toujours tout le serveur, où que soit la statue.
- **La statue est déjà posée :** `/ibe editor` → « Statues du top » → cliquez dessus → carte. Tout le podium change d'un coup.
- Avec une commande : `/ibstatue podium rich dollars all`.

→ [Réglages](CONFIG.fr.md#top-statues)


---

<a id="menu-items"></a>
## 27. Objets de menu (remplacement d'ItemJoin)

> [!TIP]
> **Plus simple à la souris (1.5.7) :** `/ibe editor` → « Menus » → « L'objet du menu dans la main ». [Pas à pas](#editor-menus).

IB Economy donne aux joueurs un objet dans la barre qui ouvre un menu, comme le plugin ItemJoin. Chaque carte peut avoir le sien : au hub une horloge ouvre le menu du hub, en survie celui de la survie, en anarchie celui de l'anarchie. Clic droit, gauche ou dans l'inventaire ouvre le menu. Vous pouvez ensuite supprimer ItemJoin.

**Ce qui marche tout de suite, sans réglage**
- Dans les mondes `hub`, `lobby`, `spawn`, le joueur a dans la dernière case (9e) une horloge **« Menu du hub »** qui ouvre `menus/hub.yml` (`/hubmenu`).
- Sur les cartes d'Anarchie, une horloge **« Anarchie »**, sur celles de Survie **« Survie »** (1.5.4) : elles ouvrent `menus/anarchy.yml` et `menus/survival.yml`. À la mise à jour, elles s'ajoutent ou changent seules ; les objets de vos autres cartes ne sont pas touchés.
- Dans tous les autres mondes : une horloge qui ouvre le menu du hub.
- **Donné** à la connexion, au changement de monde et après la réapparition. Si le joueur l'a déjà, pas de deuxième : il reste là où il l'a mis, sur toutes les cartes et après la mort aussi.
- **On peut le déplacer** dans son propre inventaire. Pas dans un coffre, un établi ou un cadre, et il ne se pose pas. Dans l'inventaire, le clic droit ouvre le menu.
- **Q le cache**, en main ou dans l'inventaire : l'objet disparaît, la case est libre, rien ne tombe au sol. Le menu s'ouvre toujours avec `/ibm`, et l'objet revient tout seul à chaque entrée sur une carte (1.5.6).
- **Case 9 occupée ?** Il va dans une case libre. Aucune : les affaires du joueur ne bougent pas, lui seul reçoit un message dans le chat, et l'objet apparaît tout seul dès qu'une case se libère (1.5.6).
- Noms et descriptions dans la langue du joueur (`{t:clé}`).

Voici ce que contient `interface/menu-items.yml` (la section `menu-items` est ajoutée seule à la mise à jour 1.4.5) :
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

**Étape 1. Trouver les noms des mondes.** Les objets sont liés aux **mondes**, pas aux cartes d'IB Economy. Le nom d'un monde est celui de son dossier (`hub`, `world`, `survival_nether`...). Pour les voir : `/mv list` (Multiverse), les dossiers du serveur, ou cliquez sur un bouton d'un monde inexistant — le plugin liste tous les mondes. Une carte a souvent 3 mondes : normal, `_nether` et `_the_end` ; inscrivez les trois. Depuis 1.5.4, le nom de la carte suffit : `worlds: [anarchy]` couvre aussi son Nether, son End et son hub.

**Étape 2. Un objet par carte.** Exemple pour un serveur avec hub, survie et anarchie. Chaque objet est un bloc dans `items:` ; le nom du bloc est libre. Les menus `survival` et `anarchy` sont des fichiers prêts dans `menus/`.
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
Enregistrez et tapez `/ibe reload` (ou redémarrez) : les joueurs reçoivent tout de suite les nouveaux objets.

**Comment le plugin choisit l'objet**
- Pour chaque case, d'abord un objet dont `worlds` nomme le monde du joueur.
- Sinon, l'objet avec `worlds: ["*"]` pour la même case. `"*"` veut dire « tous les autres mondes ».
- `except-worlds` : jamais dans ces mondes.
- Des objets dans des cases différentes ne se gênent pas.
- Changement de monde : l'ancien est retiré, celui du nouveau monde est donné.

**Réglages d'un objet (`menu-items.items.<nom>`)**

| Réglage | Ce qu'il fait |
|---|---|
| `worlds` | mondes ; `"*"` — les autres |
| `except-worlds` | mondes sans objet |
| `slot` | 0–8 — barre (8 — la dernière), 9–35 — inventaire |
| `material` | `CLOCK`, `COMPASS`, `NETHER_STAR`... |
| `name` · `lore` | nom et description : couleurs `&`, `&#FF8800`, `{t:clé}`, placeholders |
| `glow` · `model-data` | brillance · CustomModelData |
| `open` | quel menu : nom de fichier de `menus/` sans `.yml` |
| `action` | à la place d'`open`, toute action : `menu`, `jobs`, `bank`, `"command: spawn"`, `world:survival` |
| `permission` | seulement avec cette permission |
| `enabled` | `false` — désactiver pour l'instant |

**Réglages généraux (`menu-items`)**

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `enabled` | `true` | activer/désactiver |
| `give-on` | `[join, world-change, respawn]` | quand donner |
| `delay-ticks` | `4` | délai après la connexion (20 = 1 s) |
| `held-slot` | `-1` | case à sélectionner (`-1` — non) |
| `protect` | `true` | ni dans un coffre ni posé ; pas perdu à la mort |
| `movable` | `true` | déplaçable dans son propre inventaire ; `false` — toujours dans sa case |
| `hide-on-drop` | `true` | la touche Q cache l'objet, rien ne tombe au sol ; `false` — impossible à jeter |
| `hidden-until` | `world-change` | quand l'objet caché revient : `world-change` — à chaque entrée sur une carte, `join` — seulement à la prochaine connexion (1.5.6) |
| `left-click` | `true` | le clic gauche ouvre aussi |
| `open-from-inventory` | `true` | un clic droit sur l'objet dans l'inventaire ouvre le menu (`movable: false` — tout clic) |
| `replace-old-items` | `true` | remplace l'ancien objet ItemJoin dans cette case |
| `disabled-gamemodes` | `[SPECTATOR]` | modes sans objets |

**Autres exemples (à ajouter dans `items:`).** Une boussole avec la commande des warps, un coffre réservé aux VIP, un lingot d'or avec le menu économie partout sauf dans le monde d'événement :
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

**Ce qui est remplacé d'ItemJoin.** Les objets de menu entièrement (cette section). Les objets ordinaires que le joueur garde (kits à la première connexion, cadeaux quotidiens) — depuis 1.4.6 dans les [kits à la connexion](#join-kits). **Non remplacé :** recharges et fonctions rares d'ItemJoin.

**Passer d'ItemJoin, étape par étape**
1. Ouvrez `plugins/ItemJoin/items.yml` et créez un bloc dans `menu-items.items` pour chaque objet (tableau ci-dessous).
2. Copiez les menus qu'ouvrait ItemJoin (DeluxeMenus) dans `plugins/IBEconomy/menus/` : ils marchent tels quels.
3. Supprimez ItemJoin et redémarrez. Les vieilles étoiles sont remplacées seules (`replace-old-items`).

Correspondances : `id` → `material` ; `slot` → `slot` ; `name` → `name` ; `lore` → `lore` ; `enabled-worlds` → `worlds` ; `interact` avec une commande d'ouverture de menu → `open: <menu>` ; autre commande → `action: "command: <commande>"` ; `permission-node` → `permission` ; `itemflags` — déjà actifs (`protect: true`).

Avant dans ItemJoin → maintenant dans IB Economy :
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

**Questions fréquentes**
- **L'objet n'apparaît pas.** Vérifiez le nom du monde dans `worlds`, que `menu-items.enabled: true`, puis `/ibe reload`. Les spectateurs n'en reçoivent pas.
- **La case est déjà occupée.** On n'y touche pas : l'objet va dans la première case libre.
- **Le menu ne s'ouvre pas.** Le nom dans `open` doit correspondre à un fichier de `menus/`. Liste : `/ibmenus list`.
- **Deux objets dans un monde.** Des `slot` différents.
- **Le retirer d'un monde.** Ajoutez le monde à `except-worlds`.
- **Tout couper.** `menu-items.enabled: false`.

→ [Réglages](CONFIG.fr.md#menu-items)


---

<a id="join-kits"></a>
## 28. Kits : à la connexion, par commande et par clic

Des objets ordinaires que **le joueur garde** : kit de départ, quotidien, VIP, payant. Les kits sont dans un fichier à part `plugins/IBEconomy/game/kits.yml` (chaque option décrite, 4 exemples désactivés). Dans `config.yml` (`join-kits`) seulement le général. Après modification — `/ibkits reload`.

**Trois façons d'obtenir un kit**
- **Tout seul à la connexion** — `on-join: true`.
- **Par commande** `/ibkit <kit>` ; `/ibkit` — liste et attente. Permission `ibeconomy.kit`.
- **Par clic** sur un hologramme, PNJ ou bouton de menu — action `kit:<kit>` (`/ibholo set welcome click kit:daily`).

**Réglages du kit**
- `repeat-hours` — recharge : `0` — une fois, `24` — par jour, `-1` — sans limite.
- `per-map` — séparément sur chaque carte.
- `price` + `currency` — prix (argent de la carte, au trésor).
- `permission`, `worlds`, `except-worlds`, `on-join`, `claim`.
- `items` — comme les boutons de menu, plus `color` pour l'armure en cuir et `unbreakable`.
- `actions`, `message`. La marque est dans la base du plugin.

**Exemple `game/kits.yml`**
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

**Placeholder de compte à rebours.** `%ibeco_kit_<kit>%` — temps restant, « Prêt » ou « Déjà reçu » ; `%ibeco_kit_<kit>_ready%` — true/false. Exemple d'hologramme :
```yaml
# a hologram: click — the kit, the last line — the countdown
click: kit:daily
text:
- '&b{t:hs-kit-click}'
- '%ibeco_kit_daily%'
- '&#F0B318{t:hs-kit-buy} - /ibkit daily-pay'
```

**Passer des kits CMI**
1. `/ibkits import cmi` — trouve `plugins/CMI/Kits` tout seul (ou `/ibkits import cmi <chemin>`).
2. Chaque kit CMI devient un kit : objets, enchantements, couleurs, `Delay` → `repeat-hours`, `MoneyCost` → `price`, permission, commandes → actions.
3. Les existants ne sont pas écrasés ; remplacer — `overwrite`.
4. Dans les hologrammes : `command:kit startib` → `kit:startib`, `%cmi_user_kitcd_startib%` → `%ibeco_kit_startib%`, `/kit startpay` → `/ibkit startpay`.

**Commandes admin (`ibeconomy.kits.admin`)**
- `/ibkits list`, `/ibkits reload`.
- `/ibkits give <joueur> <kit>`.
- `/ibkits reset <joueur> <kit>`.
- `/ibkits import cmi [fichier] [overwrite]`.

**Mise à jour depuis 1.4.6.** Les kits de `config.yml` (`join-kits.kits`) passent seuls dans `game/kits.yml` au premier démarrage de 1.4.7.

→ [Réglages](CONFIG.fr.md#join-kits)

<a id="setup-wizard"></a>
## 29. Assistant de configuration : `/ibe setup`

<p align="center"><img src="images/gallery/1.5.0-setup-editor.png" alt="Assistant de configuration, éditeur en jeu, interrupteurs, kits, commandes payantes (1.5.0)" width="800"></p>

Le plugin a beaucoup de réglages, mais inutile de tout lire pour commencer. **L'assistant pose sept questions dans une seule fenêtre**, vous répondez à la souris.

| N° | Question | Réponses | Ce qui est écrit |
|---|---|---|---|
| 1 | Monnaie | $ dollars, € euros, ₽, ₴, pièces ou la vôtre (clic droit) | nom et symbole dans `currencies/dollars.yml` |
| 2 | Argent des nouveaux | 0, 100, 500, 1000, 5000 ou votre nombre | `starting-balance` |
| 3 | Solde | un pour le serveur / propre à chaque carte | `per-world-group` ; les mondes se regroupent seuls en cartes |
| 4 | Taxes | aucune / légères (2% sur les virements) / strictes (5% + revenu et fortune) | `pay.tax-percent`, `income-tax`, `wealth-tax` |
| 5 | Hub | quel monde est le hub, ou aucun | `no-income-maps` : on n'y gagne rien |
| 6 | Langue | chacun la sienne (comme dans Minecraft) / une des 10 pour tous | `use-player-language`, `language` |
| 7 | Fonctions | liste de plus de 60 fonctions, chacune expliquée : un clic active ou désactive. Casino, ventes, métiers, argent à la mort… | `enabled` des fonctions choisies ; si aucune carte de `death-loss.maps` n'existe, la perte vaut partout |

**C'est sans risque :**
- rien ne change avant **« Terminé »** ; **« Annuler »** ne change rien du tout ;
- la liste des fonctions s'ouvre dans sa propre fenêtre : le choix est retenu, **« Retour »** ramène aux questions, et tout n'est écrit qu'après **« Terminé »** (dans `/ibe editor`, l'effet est immédiat) ;
- chaque question commence sur **« Laisser tel quel »** : une question sautée garde son réglage ;
- avant l'écriture, `config.yml` et le fichier de la monnaie sont copiés dans `backups/setup-<date>/` ;
- si les joueurs ont déjà de l'argent, la question 3 est verrouillée : les soldes sembleraient perdus.

**Exemple.** Un nouveau serveur avec les mondes `hub`, `survival`, `survival_nether`, `survival_the_end`. Réponses : 3 — propre à chaque carte, 5 — `hub`. Après « Terminé », la config contient :

```yaml
world-groups:
  hub_group: ["hub"]
  survival_group: ["survival", "survival_nether", "survival_the_end"]
no-income-maps: ["hub"]
```

**Comment marche l'argent propre à chaque carte.** Le serveur a Survival et Anarchy, chacun avec son nether et son end. Vous choisissez « propre à chaque carte » puis « Terminé » : le plugin regarde les mondes et écrit :

```yaml
world-groups:
  survival_group: ["survival", "survival_nether", "survival_the_end"]
  anarchy_group: ["anarchy", "anarchy_nether", "anarchy_the_end"]
```

Le monde normal, le nether et l'end d'Anarchy partagent alors un portefeuille, Survival en a un autre. Un joueur qui a 5000 sur Survival arrive sur Anarchy avec l'argent de départ, pas avec 5000.

- Le plugin **ne crée pas de mondes**, il regroupe ceux qui existent et sont chargés. Sans `anarchy_nether`, il ne sera pas dans la liste.
- Le nether et l'end sont reconnus **à leur nom** : `_nether`, `_the_end`, `_end`. Si le nether d'Anarchy s'appelle `hell`, il devient une carte à part, `hell_group` ; ajoutez-le à la main dans `anarchy_group` puis faites `/ibe reload`.
- Le hub devient sa propre carte, `hub_group`. Pour qu'on n'y gagne rien, choisissez-le à la question 5.
- Choisissez bien **« propre à chaque carte »**. Avec « Laisser tel quel », aucun groupe n'est écrit et tous les mondes comptent comme une seule carte.
- Si `world-groups` est déjà rempli, l'assistant n'y touche pas.

Après la première installation, les admins voient une astuce sur l'assistant en se connectant. Vous pouvez le relancer à tout moment. Permission : `ibeconomy.admin`.

<a id="editor"></a>
## 30. Éditeur en jeu : `/ibe editor`

<p align="center"><a href="images/gallery/1.5.6-editor.png"><img src="images/gallery/1.5.6-editor.png" alt="L'éditeur et Annuler : les dernières actions, un clic annule la dernière" width="800"></a><br><sub>L'éditeur et Annuler : les dernières actions, un clic annule la dernière</sub></p>

Prix, articles et kits **à la souris, sans fichiers yml**. Les changements agissent tout de suite, les commentaires des fichiers restent. Le bouton est aussi dans `/ibmenu admin`. Permission : `ibeconomy.admin`.

**La méthode rapide** (1.5.6). Regardez un hologramme, un villageois, une statue ou une caisse, maintenez **Maj** et faites un clic droit : sa fiche s'ouvre aussitôt. Toujours le bouton droit, avec n'importe quoi en main : hologrammes, boutons, villageois, statues, caisses et panneaux de maisons. Si vous supprimez quelque chose ainsi, la fenêtre se ferme simplement. Réservé aux OP et à ceux qui ont `ibeconomy.quickedit` ; rien ne change pour les joueurs. Pour couper : `config.yml` → `quick-edit.enabled: false`.

| Section | Ce que vous pouvez faire |
|---|---|
| Prix de vente | Tous les objets du jeu avec recherche. Clic — nouveau prix, clic droit — ne pas acheter, Maj+clic droit — retirer la ligne. Le bouton carte passe de « toutes les cartes » aux prix d'une seule |
| Articles des marchands | Boutiques modèles et marchands avec leurs articles : prix, pièces, stock, réassort, limite, permission. « Ajouter l'objet en main » met d'emblée le double du prix `/sell`. Les villageois eux-mêmes sont dans « Tous les marchands » |
| Tous les marchands (1.5.6) | Tous les marchands et assistants posés : carte, coordonnées et distance, les plus proches d'abord. Clic — la fiche : téléportation, déplacer ici, nom, mob, boutique, supprimer. Le bouton vert clair en haut en pose un nouveau. Permission `ibeconomy.trader.admin` |
| Hologrammes (1.5.6) | Tous les hologrammes avec carte, coordonnées et distance, les plus proches d'abord. Clic — ouvrir : s'y téléporter, Maj+clic — le déplacer ici ou le supprimer. La même liste : `/ibholo menu` ; dans `/ibholo list`, chaque ligne a un bouton [✖ supprimer]. Permission `ibeconomy.holo` |
| Statues du top (1.5.6) | Toutes les statues avec place, carte, coordonnées et distance. Clic — ouvrir : s'y téléporter, Maj+clic — en supprimer une ou tout le podium. Permission `ibeconomy.statues.admin`. On peut aussi les déplacer ici : Maj+clic gauche — tout le podium, Maj+clic droit — une statue |
| Placer un hologramme ou un bouton (1.5.6) | Tous les hologrammes prêts, puis tous les boutons (cadre d'une autre couleur, icône de bouton). Placez-vous au bon endroit et faites Maj+clic gauche : il apparaît au-dessus de vous, le nom se crée tout seul : `top-1`, `top-2`. Ils sont rangés par sections, chacune sur une nouvelle rangée avec une icône à gauche : argent, victimes et temps de jeu, clans, quêtes, mines, boutiques, ventes, économie, casino, panneaux et RTP. Le bouton de carte en haut choisit la carte à montrer : clic gauche — suivante, clic droit — précédente. Survolez pour lire ce que fait chacun |
| Placer un marchand (1.5.6) | Tous les marchands et assistants prêts. Placez-vous au bon endroit, regardez là où le villageois doit regarder, Maj+clic gauche. Le nom se crée tout seul : `farmer-1`, `farmer-2`. Survolez pour lire ce que fait chacun |
| Placer des statues du top (1.5.6) | Un podium de trois (1re, 2e, 3e place) : les joueurs les plus riches de chaque monnaie, les clans par niveau, argent, victimes et guerres gagnées. Placez-vous au bon endroit et regardez là où elles doivent regarder : Maj+clic gauche — statues, Maj+clic droit — grosses têtes. Le bouton de carte en haut choisit le top à montrer |
| Modifier un hologramme (1.5.6) | Tous les boutons dans l'ordre : [la fiche de l'hologramme](#editor-holo), [vos lignes et styles](#editor-lines), [recettes prêtes](#editor-recipes) |
| Modifier un villageois (1.5.6) | Tous les boutons dans l'ordre : [la fiche du villageois](#editor-villager) |
| Caisses sur la carte et Placer une caisse (1.5.6) | Regardez un coffre ou n'importe quel bloc, ouvrez « Placer une caisse », Maj+clic gauche : le bloc devient la caisse, le nom se crée tout seul : `donate-1`. Dans la liste : téléportation, autre caisse, carte dont elle utilise l'argent, déplacer sur un autre bloc, retirer. Permission `ibeconomy.case.admin` |
| Mines et scieries (1.5.6) | Prenez [la hache dorée du plugin](#golden-axe), marquez deux coins, « Nouvelle mine » → mélange prêt, copie de votre construction ou scierie, Maj+clic gauche. Ensuite, en cliquant : remplir maintenant, le minuteur, le pourcentage miné, les minerais et leurs parts (cliquez un bloc de votre inventaire pour l'ajouter), supprimer. Permission `ibeconomy.mine.admin` |
| Immobilier (1.5.6) | Marquez deux coins avec [la hache dorée du plugin](#golden-axe), choisissez vente ou location, le prix et la monnaie. Liste de toutes les maisons avec téléportation, propriétaire, prix et priorité : [pas à pas](#editor-realty) |
| Copier une carte ici (1.5.7) | Plusieurs hubs identiques : tout ce qui est posé dans l'un apparaît dans l'autre en un clic, même sur un autre serveur — [pas à pas](#editor-copy) |
| Transfert d'objets (1.5.8) | Les joueurs emportent leurs objets sur une autre Anarchie contre des rubis. Ici on ajoute les cartes, les prix et le villageois — [pas à pas](#item-transfer) |
| Menus (1.5.7) | Menus des cartes et l'horloge de la case 9 : déplacer un bouton, changer icône, nom et action, ajouter le vôtre — [pas à pas](#editor-menus) |
| Quêtes, métiers, récompenses (1.5.7) | Quêtes, métiers, privilèges, prix des tops et parcours du débutant — [pas à pas](#editor-rewards) |
| Rechercher dans les réglages (1.5.7) | Écrivez un mot et voyez tous les réglages à ce sujet, modifiables d'un clic — [détails](#editor-search) |
| Changer la taille (1.5.7) | De nouveaux coins avec [la hache dorée du plugin](#golden-axe) pour une maison, une mine ou une scierie existante — [pas à pas](#editor-resize) |
| À proximité (1.5.6) | Tout ce qui se trouve à 15, 30, 60 ou 120 blocs de vous dans une liste : hologrammes, marchands, statues, caisses, mines. Un clic ouvre ce qu'il faut |
| Annuler l'action (1.5.6) | L'horloge en haut récupère ce qui a été supprimé, déplacé, modifié ou placé, à la souris ou par commande. Jusqu'à 30 dernières actions, chaque admin a sa liste, gardée jusqu'au redémarrage du serveur. Après une suppression, il y a aussi un bouton [↩ Récupérer] dans le chat, comme `/ibe editor undo`. Ne sont pas récupérés : les blocs remplacés par une nouvelle mine et les changements d'articles d'une boutique. Là où un clic droit retire quelque chose (sous-titre, prix, permission, objet au-dessus de l'hologramme), un second clic droit le remet |
| Kits | Clique un objet de ton inventaire : il s'ajoute au kit avec enchantements et nom, et tu le gardes. Sur un objet du kit : clic +1, clic droit −1, Maj+clic — nombre, Maj+clic droit — retirer. Ou tout l'inventaire avec l'armure. Prix, délai, permission, « à la connexion », « séparé sur chaque carte » |
| Caisses | Lots, chances et rareté, lots propres à chaque carte, prix et clé — [bouton par bouton](#case-editor) |
| Contrats | Créer, lancer, enregistrer comme modèle, arrêter — [détails](#contracts) |
| Collections | Tes ensembles et ceux déjà prêts — [détails](#collections) |
| Articles de la bourse | Ajouter, retirer, fixer le prix de base |
| Commandes payantes | Le prix de n'importe quelle commande : `50` ou `5 rubies` |
| Fonctions : oui / non | Toutes les fonctions du plugin avec un interrupteur |
| Langue du plugin | Chacun la sienne (comme dans Minecraft) ou une des 10 pour tous, en un clic. Par commande : `/ibe language fr`, retour : `/ibe language auto` |
| Vérifier les réglages | `/ibe doctor` : trouve les erreurs, ne change rien |
| Page suivante (1.6.0) | passe, événements, succès, clans, casino et toutes les nouveautés: [Éditeur, page 2](#editor-page-2) |

**Exemple : un kit VIP en une minute.** Mettez l'armure, prenez les objets → `/ibe editor` → Kits → Nouveau kit → écrivez `vip` → Maj+clic « Prendre tout mon inventaire » → permission `group.vip` → délai `24`. Les joueurs l'obtiennent avec `/ibkit vip`. Enchantements et noms sont conservés.

Quand le plugin demande un nombre, écrivez-le dans le chat ; `cancel` laisse tout en l'état.

**En arrière et en avant (1.5.7).** Sur le bouton « Annuler l'action », le clic gauche recule d'un pas, le clic droit avance d'un pas : il refait ce que vous venez d'annuler. L'infobulle montre les deux. Une nouvelle action efface le chemin en avant. Dans le chat : `/ibe editor undo` et `/ibe editor redo`.

<a id="editor-place"></a>
### Placer : pas à pas (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-place.png"><img src="images/gallery/1.5.6-place.png" alt="Hologrammes, marchands, statues du top et caisses, rangés par sections" width="800"></a><br><sub>Hologrammes, marchands, statues du top et caisses, rangés par sections</sub></p>

1. Tapez `/ibe editor` et choisissez quoi placer : un hologramme ou un bouton, un marchand, une statue du top, une caisse.
2. Passez le curseur sur une icône et lisez ce qu'elle fait. Le bouton carte en haut choisit de quelle carte viennent l'argent et les tops ; pratique dans le hub.
3. Mettez-vous à l'endroit voulu. Le villageois et la statue regardent dans la même direction que vous ; pour une caisse, regardez d'abord un coffre ou n'importe quel bloc.
4. **Maj+clic gauche** sur l'icône. Tout apparaît aussitôt, le nom se crée tout seul : `top-1`, `farmer-1`.
5. Regardez maintenant l'objet, maintenez **Maj** et faites un clic droit : sa fiche s'ouvre. Mauvais endroit ? La fiche contient « Déplacer ici » et « Se téléporter ».
6. Une erreur ? « Annuler l'action », l'horloge en haut de l'éditeur, remet tout en place.

> **Tout le serveur (1.5.7) :** Au hub, choisissez « tout le serveur » avec le bouton de la carte : les tops comptent toutes les cartes ensemble. [→](#whole-server)

> **Ce qui est inutile ici est gris (1.5.7).** Au hub, on voit tout de suite quels villageois et boutons n'y font rien : pas de dollars, pas d'enchères, pas de caisses. Choisissez une carte avec le bouton du haut (Anarchie, par exemple) : enchères, quêtes, pass, caisses, casino et loterie deviennent actifs, et un clic au hub ouvre ceux de l'Anarchie. Marchands, banquier, stockage et forgeron restent gris : ils travaillent avec l'argent et les objets de la carte où ils se trouvent, placez-les donc sur cette carte.

<a id="editor-lists"></a>
### Comment les listes sont rangées (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-lists.png"><img src="images/gallery/1.5.6-lists.png" alt="Tous les marchands et « À proximité »" width="800"></a><br><sub>Tous les marchands et « À proximité »</sub></p>

- Chaque section commence sur une nouvelle rangée. L'icône au bord gauche porte son nom : survolez-la. Une longue section continue sur la rangée suivante avec la même icône ; les flèches du bas tournent les pages.
- Les tops du jour, de la semaine et de tous les temps sont côte à côte.
- En haut de « Hologrammes à placer » : l'étiquette montre les hologrammes, le bouton en bois montre les boutons, la carte choisit de quelle carte viennent l'argent et les tops du nouvel hologramme.
- « Hologrammes » : ceux déjà placés. L'entonnoir en haut change l'ordre : « les plus proches d'abord » ou « par sections ».
- « Statues du top » : les places 1, 2 et 3 d'un même podium sont ensemble, avec le nom du top.
- « Tous les marchands » et « À proximité » montrent les plus proches d'abord. La boussole en haut de « À proximité » change la distance : 15, 30, 60 ou 120 blocs.
- Survolez une icône pour lire ce qu'elle fait et son nom court pour les commandes, par exemple `online-top-week`.

**Hologrammes**

| Section | Ce qu'elle contient |
|---|---|
| Tops d'argent | Les plus riches `top` · Gains du jour `day` · Gains de la semaine `week` · Top argent : 3 pages `tops` · Prix du top argent `toprewards` · Temple de la renommée `halloffame` · Temple de la renommée du serveur `halloffame-server` |
| Victimes et temps de jeu | Top victimes : 3 pages `kills-top` · Top victimes : jour `kills-top-day` · Top victimes : semaine `kills-top-week` · Top victimes : total `kills-top-all` · Primes `bounties` · Récompenses des tops `awards` · Top temps de jeu : 3 pages `online-top` · Top temps de jeu : jour `online-top-day` · Top temps de jeu : semaine `online-top-week` · Top temps de jeu : total `online-top-all` |
| Clans | Clans : par niveau `clans-top` · Clans : les plus riches `clans-money` · Clans : par victimes `clans-kills` · Clans : par guerres gagnées `clans-wins` · Guerres de clans en cours `clan-wars` · Clans : meilleurs de la saison passée `clans-fame` |
| Quêtes et récompenses | Récompense quotidienne `daily` · Quêtes `quests` · Meilleurs en quêtes `quests-top` · Passe de saison `pass` · Contrats `contracts` · Top des succès `achievements` |
| Mines et scieries | Mine `mine` · Mine avec niveau du joueur `mine-level` · Scierie `sawmill` |
| Boutiques de dons | Boutique de dons `shop` · Boutique VIP `shop-vip` · Boutique Legend `shop-legend` · Boutique pour tous `shop-mixed` · Objets de combat `shop-battle` |
| Ventes et bourse | Hôtel des ventes `auction` · Meilleurs vendeurs des ventes `auction-top` · Enchères en direct `liveauction` · Cours de la bourse `market` · Ordres d'achat `orders` · Marché de dons `dmarket` |
| Économie et maisons | Votre argent `balance` · Économie de la carte `economy` · Trésorerie `treasury` · Taux de change `exchange` · Maisons à vendre `realty` · Objectif du serveur `goal` · Événement économique `eco-event` |
| Casino et loterie | Casino : meilleurs joueurs `casino` · Pile ou face `coinflip` · Jackpot `jackpot` · Crash `crash` · Roulette `roulette` · Loterie `lottery` |
| Panneaux, portails, RTP | Téléportation aléatoire (RTP) `rtp` · Panneau du hub `world-hub` · Portail : Survie `world-survival` · Portail : Anarchie `world-anarchy` · Bienvenue `welcome` · Panneau d'infos `info` · Compte à rebours `event` |
| Les vôtres | Votre hologramme `custom` |

**Boutons**

| Section | Ce qu'elle contient |
|---|---|
| Argent et banque | `bank` · `deposits` · `pay` · `exchange` · `history` · `account` · `mapmoney` · `moveitems` · `insurance` · `loan` · `lend` · `coins` · `banknote` · `payrequest` · `promo` · `sell` · `sellchest` · `buyer` |
| Boutiques | `shop` · `store` · `ranks` · `rankperks` · `kits` · `kit` · `privat-shop` · `privats` · `stickers` · `smith` · `drinks` · `realty` |
| Ventes et bourse | `auction` · `liveauction` · `dmarket` · `market` · `orders` · `findshop` · `myshops` · `mail` · `trade` |
| Tops et statistiques | `top` · `tops` · `topkills` · `toponline` · `clantop` · `toprewards` · `halloffame` · `mystats` |
| Quêtes et récompenses | `daily` · `quests` · `pass` · `contracts` · `achievements` · `collections` · `goals` · `events` · `boosters` · `bounty` · `referral` · `vote` |
| Métiers | `jobs` · `job` |
| Caisses | `case` |
| Casino et loterie | `casino` · `lottery` |
| Menus et téléportations | `menu` · `clan` · `storage` · `helper` · `spawn` · `hub` · `world` · `rtp` · `open` · `arena` · `arenaleave` · `duel` · `mapevents` · `contest` · `boss` · `courier` · `battleitems` |
| Boutiques des marchands | `trader` |
| Les vôtres | `command` · `console` |

**Marchands**

| Section | Ce qu'elle contient |
|---|---|
| Boutiques avec articles | Acheteur de minerai `ore-buyer` · Fermier `farmer` · Pêcheur `fisher` · Chasseur `hunter` · Bûcheron `lumberjack` · Forgeron `blacksmith` · Bâtisseur `builder` · Tout pour la maison `home-goods` |
| Ouvrent un menu | Banquier `banker` · Changeur `exchanger` · Agent immobilier `realtor` · Blocs de protection `privat-seller` · Loterie `lottery` · Croupier `croupier` · Marchand de pièces `coin-merchant` · Commissaire-priseur `auctioneer` · Facteur `postman` · Guide `guide` · Clans `clan-keeper` · Privilèges `rank-seller` · Transfert d'objets `item-mover` (1.5.8) · Quêtes `quest-giver` · Pass de saison `pass-keeper` · Héraut `event-herald` · Boutique de dons `shop-clerk` · Boutique `store-seller` · Gardien des caisses `case-keeper` · Acheteur `buyer` · Acheteur de ressources `resource-buyer` · Magasinier `storekeeper` · Forgeron `enchanter-smith` · Barman `bartender` · Chasseur de primes `bounty-hunter` · Assureur `insurance-agent` · Cadeau du jour `daily-gift` · Arène PvP `arena-keeper` · Sortie `arena-exit` · Duels `duelist` · Événements `event-keeper` · Coursier `courier` (1.6.0) |
| Donnent des quêtes | Mineur Gleb `quest-miner` · Forestier Efim `quest-forester` · Fermière Marfa `quest-farmer` · Pêcheur Nazar `quest-fisher` · Chasseur Zakhar `quest-hunter` |
| Embauchent | Agence pour l'emploi `job-center` · Garde forestier `job-woodcutter` · Contremaître `job-miner` · Propriétaire de ferme `job-farmer` · Garde-chasse `job-hunter` · Vieux pêcheur `job-fisher` · Chef de chantier `job-builder` · Maître terrassier `job-terraformer` · Maître de forge `job-weaponsmith` · Vieux mage `job-enchanter` |

<a id="editor-holo"></a>
### La fiche de l'hologramme : tous les boutons (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-cards.png"><img src="images/gallery/1.5.6-cards.png" alt="La fiche d'un hologramme et celle d'un villageois" width="800"></a><br><sub>La fiche d'un hologramme et celle d'un villageois</sub></p>

Les boutons sont aussi des hologrammes et ont la même fiche. Un clic change la valeur vers l'avant, un clic droit vers l'arrière.

| Bouton | Ce qu'il fait |
|---|---|
| Texte | Changer le titre, ajouter, modifier, déplacer et supprimer des lignes. Dans un top, elles sont sous le titre. Clic — ouvrir |
| Lignes du top | Nombre de places, de 1 à 30. Seulement pour les tops et listes. Clic — plus, clic droit — moins |
| Taille | Tout l'hologramme plus grand ou petit, de 0.3 à 5. D'habitude 1. Clic — plus, clic droit — moins |
| Carte | Quel argent et quels tops montrer. Clic — suivant, clic droit — précédent |
| Monnaie | Pour les tops d'argent : quelle monnaie. Clic — suivant, clic droit — précédent |
| Objet au-dessus | Cliquez un objet de votre inventaire : il flottera au-dessus du texte. Clic — comme dans le modèle; Clic droit — sans objet; Encore un clic droit — le remettre |
| Au clic | Ce qui s'ouvre au clic sur l'hologramme. Clic — choisir dans une liste; Clic droit — comme dans le modèle; Maj+clic droit — rien; Encore un clic droit — le remettre |
| Le bouton ouvre | Ce qui se passe quand un joueur clique. Clic — choisir dans une liste |
| Regarde | Se tourne vers le joueur, reste fixe ou regarde au nord, au sud, à l'est ou à l'ouest. Fixe — regarde là où vous êtes. Clic — suivant, clic droit — précédent; Maj+clic — immobile tout de suite |
| Texte des deux côtés | Un hologramme immobile est invisible de dos. Activez : le texte se lit aussi correctement par derrière. Clic — basculer |
| Style du titre | Reflet, dégradé, vague, arc-en-ciel ou rien. Pour un titre prêt comme pour le vôtre. Clic — choisir dans une liste |
| Couleur du fond | Sombre, bleu, rouge, vert, violet ou aucun. Clic — suivant, clic droit — précédent |
| Type de fond | Plein — un seul fond sous tout le texte. Par lignes — chaque ligne a sa bande, de la largeur de son texte. Hologrammes personnels : plein seulement. Clic — suivant, clic droit — précédent |
| Espace entre les lignes | Une bande transparente entre les lignes, en fraction de ligne. Le mieux : 0.1–0.2. Clic — suivant, clic droit — précédent |
| Marge sur les côtés | Fond vide à gauche et à droite du texte, en pixels. Clic — suivant, clic droit — précédent |
| Marge en haut | Élève le fond au-dessus du texte, en lignes. 0.3 couvre les accents des lettres hautes : É, È, Ê. Clic — suivant, clic droit — précédent |
| Marge en bas | Prolonge le fond sous le texte, en lignes. Clic — suivant, clic droit — précédent |
| Mouvement de l'objet | Ce que fait l'objet au-dessus du texte. Clic — suivant, clic droit — précédent |
| Couleurs animées | Titres scintillants et autres animations. Clic — basculer |
| Indice « cliquez » | La ligne « Cliquez pour ouvrir » en bas. Le clic continue de fonctionner. Clic — basculer |
| Heure de l'événement | La fin du compte à rebours. Clic — écrire dans le chat |
| Montre | Quelle mine ou quel objectif du serveur. Clic — suivant, clic droit — précédent |
| Déplacer ici | Il sera là où vous êtes. Maj+clic — déplacer |
| Supprimer l'hologramme | Disparaît de la carte. Récupérable avec « Annuler l'action ». Maj+clic — supprimer |
| Annuler l'action | Hologrammes, marchands, statues, caisses, mines. Gardé jusqu'au redémarrage du serveur. Clic — annuler la dernière action |

<a id="editor-lines"></a>
### Vos lignes, couleurs et styles (1.5.6)

- Ouvrez la fiche → « Texte ». « Ajouter une ligne » ajoute une ligne : écrivez-la dans le chat. Une ligne ajoutée peut être modifiée, montée et supprimée ; son infobulle dit comment.
- **Les couleurs** s'écrivent dans le texte : `&aVert`, `&c&lRouge gras`, `&#FF8800Orange`. Le format vient après la couleur : `&e&l`, pas `&l&e`.
- **Plusieurs lignes d'un coup :** `Première ligne\nDeuxième ligne`.
- **Un style pour une ligne :** clic droit dessus et choisissez : blanc simple, or, glace, feu, arc-en-ciel, la pulsation rouge d'Anarchie et d'autres. Chaque ligne a le sien.
- Une ligne montre soit vos couleurs, soit un style. Un nouveau texte avec des couleurs garde ces couleurs.
- Le titre est la première ligne ; son style se change avec « Style du titre ».

<a id="editor-villager"></a>
### La fiche du villageois : tous les boutons (1.5.6)

Les boutons de fond, de marges, de taille et de direction fonctionnent comme dans la fiche de l'hologramme.

| Bouton | Ce qu'il fait |
|---|---|
| Nom | Le nom prêt est traduit pour chaque joueur, le vôtre est identique dans toutes les langues. Clic — écrire dans le chat |
| Sous le nom | La ligne sous le nom, au-dessus de la tête. Clic — écrire dans le chat; Clic droit — retirer; Encore un clic droit — le remettre |
| Mob | Villageois, piglin, renard : tout mob. Clic — choisir dans une liste |
| Métier | Seulement les habits, les articles restent. Clic — choisir dans une liste |
| Tenue du biome | Plaine, désert, jungle, neige et autres. Clic — suivant, clic droit — précédent |
| Bébé | Un petit villageois ou mob. Clic — basculer |
| Regarde les joueurs | Tourne la tête vers le joueur le plus proche. Clic — basculer |
| Au-dessus de la tête | Tout le texte ; le nom seul avec reflets et fond ; l'étiquette du jeu (une couleur, sans fond) ou rien. Clic — suivant, clic droit — précédent |
| Indice « cliquez » | La dernière ligne au-dessus de la tête. Clic — basculer |
| Style du nom | Reflet, dégradé, vague, arc-en-ciel ou rien. Pour un nom prêt comme pour le vôtre. Clic — choisir dans une liste |
| Ouvre | Ce qui se passe au clic sur le villageois. Clic — choisir dans une liste |
| Déplacer ici | Il sera là où vous êtes. Maj+clic — déplacer |
| Annuler l'action | Hologrammes, marchands, statues, caisses, mines. Gardé jusqu'au redémarrage du serveur. Clic — annuler la dernière action |

<a id="editor-recipes"></a>
### Recettes prêtes (1.5.6)

- **Un panneau au milieu de la place, lisible des deux côtés.** « Regarde » → au nord → « Texte des deux côtés » → oui.
- **Un tableau de règles.** Placez l'hologramme `info` → « Texte » → écrivez le titre et les lignes, par exemple `&ePas de grief\n&eRestez polis` → clic droit sur une ligne pour lui donner un style.
- **Seulement un joli nom au-dessus du villageois.** Fiche du villageois → « Au-dessus de la tête » → cliquez jusqu'à « le nom seul, stylé » → « Style du nom ».
- **Une bande par ligne avec un espace entre elles.** « Type de fond » → par lignes → « Espace entre les lignes » → 0.1 ou 0.2 → « Marge sur les côtés » → 4.
- **Des lettres dépassent du fond ou le texte touche le bord.** « Marge en haut » → 0.3, « Marge sur les côtés » → 8.
- **Sans la ligne « Cliquez pour ouvrir ».** « Indice « cliquez » » → non. Le clic fonctionne toujours.
- **Trois tops de temps de jeu côte à côte.** Placez `online-top-day`, `online-top-week` et `online-top-all`.
- **Trois tops de tués côte à côte (1.5.7).** Posez `kills-top-day`, `kills-top-week` et `kills-top-all`.
- **Un second hub identique (1.5.7).** Entrez dedans → « Copier une carte ici » → le premier hub → Maj+clic. [Détails](#editor-copy).
- **Une mine avec un acheteur à côté.** [La hache dorée](#golden-axe) → deux coins → [Mine ou scierie] → un mélange, Maj+clic gauche. Placez-vous là où il faut le panneau : la fiche de la mine → « Placer un hologramme ». Puis à côté de la mine : « Placer un marchand » → « Acheteur de ressources ». Les joueurs minent et vendent sur place.
- **Une place avec les tops.** Placez `top`, `kills-top`, `online-top` et, entre eux, `awards` : il montre ce que gagnent les premières places. Dans chaque fiche « Regarde » → le bon côté. Ensuite « Placer des statues du top » : un podium devant chaque tableau.
- **Une zone de téléportation aléatoire (RTP).** Placez-vous au-dessus de la fosse ou près du portail et posez `rtp`. Ce n'est qu'un panneau : la téléportation est faite par votre plugin RTP.
- **Le top d'une autre carte dans le hub.** « Placer un hologramme ou un bouton » → la carte en haut → choisissez → Maj+clic gauche. L'hologramme est dans le hub et montre l'argent et les tops de la carte choisie.
- **Retrouver un hologramme perdu.** « Hologrammes » → l'entonnoir → « par sections » → clic dessus → « S'y téléporter ».

<p align="center"><a href="images/gallery/1.5.6-tops.png"><img src="images/gallery/1.5.6-tops.png" alt="Podiums des plus riches et des clans ; tops et leurs prix" width="800"></a><br><sub>Podiums des plus riches et des clans ; tops et leurs prix</sub></p>

<p align="center"><a href="images/gallery/1.5.6-hub.png"><img src="images/gallery/1.5.6-hub.png" alt="Le panneau du hub, un marchand dans son échoppe, la zone RTP" width="800"></a><br><sub>Le panneau du hub, un marchand dans son échoppe, la zone RTP</sub></p>

<a id="editor-mines"></a>
### Mines et scieries : pas à pas (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-mine.png"><img src="images/gallery/1.5.6-mine.png" alt="Une mine avec un acheteur ; hologrammes de la mine et de la scierie avec le niveau de chaque joueur" width="800"></a><br><sub>Une mine avec un acheteur ; hologrammes de la mine et de la scierie avec le niveau de chaque joueur</sub></p>

<a id="golden-axe"></a>
> **La hache dorée du plugin : comment l'obtenir.** Deux façons, la hache est la même :
>
> - la plus rapide : tapez `/ibmine wand` ;
> - ou à la souris : `/ibe editor` → « Mines et scieries » ou « Immobilier » → « Prendre la hache dorée du plugin ».
>
> Elle s'appelle « Hache de marquage · IB Economy ». Une hache ordinaire en bois ou en or prise dans un coffre ne marque rien : seule celle-ci pose les coins. **Clic gauche** sur un bloc : coin 1, **clic droit** : coin 2. Une sélection WorldEdit marche aussi. Qui peut la prendre : les opérateurs, ou donnez la permission `ibeconomy.mine.admin` pour la commande et `ibeconomy.admin` pour l'éditeur. Autre apparence : `mines.wand-item` dans `game/mines-settings.yml`.

1. `/ibe editor` → Prenez [la hache dorée du plugin](#golden-axe) : avec la commande `/ibmine wand` ou ici, « Mines et scieries » → « Prendre la hache dorée du plugin ». Le clic gauche sur un bloc marque un coin, le clic droit le coin opposé. Les deux coins forment une boîte : tout ce qui est dedans devient la mine.
2. Quand les deux coins sont marqués, le chat demande quoi mettre ici : cliquez [Mine ou scierie]. La même fenêtre est dans l'éditeur : « Nouvelle mine ».
3. Survolez un mélange pour lire ce qu'il contient. **Maj+clic gauche** crée la mine, le nom est choisi tout seul : `mine-1`.
4. Mine construite à la main ? Choisissez la copie : chaque bloc est mémorisé et remis exactement comme avant.
5. Pour une scierie, marquez l'endroit **où les arbres sont déjà là** et choisissez la forêt. Le plugin trouve les arbres tout seul.
6. La liste montre toutes les mines et scieries, leur distance et ce qu'il reste. Le bouton « Afficher » ne garde que les mines ou que les scieries. Un clic ouvre la fiche.
7. La téléportation vous place sur un sol solide, 2 blocs à côté, face à la mine.

**Le hub ou le spawn est protégé par WorldGuard ?** Rien à régler à la main. Une mine placée dans une autre région n'ouvre qu'elle-même : les joueurs peuvent casser des blocs dans la mine, pas en poser, et tout autour reste protégé. Le plugin crée la région `ibe-mine-<nom>` avec une priorité plus haute que celle autour. Une mine y était déjà et ne marchait pas : ouvrez sa fiche et activez « Marche dans une zone protégée ». Une scierie marche seule dans toute zone protégée. Pour l'éviter : `mines.open-in-regions: false` dans `game/mines-settings.yml`.

| Bouton | Ce qu'il fait |
|---|---|
| Remplir maintenant | Remet tous les minerais, les joueurs dedans sont remontés. |
| Placer un hologramme (1.5.6) | Maj+clic gauche — un hologramme de cette mine apparaît là où vous êtes : minerai restant, minuterie et niveau du joueur. Maj+clic droit — sans le niveau. La fiche d'une scierie a le même bouton |
| Se remplit toutes les, min | 0 — jamais selon le temps. Clic — +5, clic droit — −5; Avec Maj — par 1 |
| Se remplit une fois miné | Avec le minuteur : le premier atteint. 0 — seulement le minuteur. Clic — +5, clic droit — −5; Avec Maj — par 1 |
| Minerais et blocs | De quoi la mine est faite et en quelle quantité. Clic — ouvrir |
| Mémoriser à nouveau | Mine modifiée à la main ? Le plugin la retient telle qu'elle est. |
| Marche dans une zone protégée | Oui — les joueurs minent ici même si le hub ou le spawn est protégé. Poser est interdit, autour rien ne change. Clic — basculer |
| Priorité | Elle doit dépasser celle de la région autour. Clic — +5, clic droit — −5; Avec Maj — par 1 |
| Supprimer la mine | Les blocs restent, elle ne se remplit plus. Récupérable avec « Annuler l'action ». Maj+clic — supprimer |

<a id="editor-realty"></a>
### Immobilier : vente et location à la souris (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-realty.png"><img src="images/gallery/1.5.6-realty.png" alt="Une nouvelle maison à vendre et le panneau sur son mur" width="800"></a><br><sub>Une nouvelle maison à vendre et le panneau sur son mur</sub></p>

1. Il faut le plugin WorldGuard 7 : il protège la maison et n'y laisse construire que l'acheteur.
2. Prenez [la hache dorée du plugin](#golden-axe) (`/ibmine wand`) et marquez deux coins opposés de la maison. Un appartement, du sol au plafond ; pour un terrain, deux coins au sol suffisent, puis mettez « Hauteur » sur « du fond au ciel ».
3. Dans le chat, cliquez [Propriété], ou `/ibe editor` → « Créer une propriété ».
4. Choisissez vente ou location. Pour une location, réglez aussi le nombre de jours : le prix couvre tous ces jours.
5. Choisissez la monnaie : dollars, rubis ou une autre. Chaque monnaie a ici son propre prix, 10 000 dollars ne deviennent donc jamais 10 000 rubis.
6. Changez le prix avec les boutons rouge et vert. « Pas du prix » est ce que change un clic : 1, 5, 10, 50, 100, 500, 1000 et plus. Maj+clic fait dix pas. Ou cliquez sur le prix et écrivez un nombre.
7. Cliquez sur le bloc vert pour créer. Les joueurs voient aussitôt la maison dans `/realty` et l'achètent là.
8. Pour la modifier : `/ibe editor` → « Immobilier » → la maison. Tant que vous n'avez pas cliqué « Enregistrer », les joueurs voient l'ancien prix.

- **« À vendre » de chaque côté.** Une nouvelle maison reçoit toute seule quatre panneaux : au milieu de chaque côté, vers l'extérieur, à la hauteur du deuxième bloc, avec le nom et le prix. Si le mur du voisin gêne, le panneau se décale. Le clic d'un joueur achète ou loue, Maj+clic droit d'un admin ouvre la fiche. Tant que la maison est prise, pas de panneaux. Une maison : « Panneaux sur les côtés » dans sa fiche ; toutes : le panneau en haut de la liste. Les maisons d'avant 1.5.6 n'en ont pas tant que vous ne les activez pas. Côtés, hauteur et aspect : `land/realty.yml` → `realty.label`, modèle `house` dans `holograms-templates.yml`.
- **Dans une autre zone protégée** (hub, ville, terrain de quelqu'un). Avec la priorité 0, elle ne s'y place pas : la fenêtre montre quelle région gêne et quel nombre suffit. Montez « Priorité » et elle se place à l'intérieur. Un clic vaut 5, avec Maj 1.
- **Appartements dans un immeuble.** L'immeuble peut rester une région protégée ordinaire de priorité 25, sans être à vendre. Marquez un appartement du sol au plafond, mettez la priorité à 30 et créez-le, puis le suivant : prix, monnaie et priorité sont conservés. L'acheteur ne construit que chez lui.
- **Déjà achetée.** Le prix d'une maison achetée définitivement ne change plus. « Reprendre à » la rend libre ; l'argent n'est pas rendu tout seul.
- **Supprimer** retire aussi la région WorldGuard créée par l'éditeur. Les blocs et vos propres régions restent. « Annuler l'action » remet tout.

| Bouton | Ce qu'il fait |
|---|---|
| Vente ou location | Vente — achetée une fois pour toutes. Location — payée pour quelques jours, puis de nouveau libre. Clic — basculer |
| Monnaie | Chaque monnaie a ici son propre prix. Clic — suivant, clic droit — précédent |
| Prix | Changez-le avec les boutons à côté ou écrivez votre nombre. Clic — écrire dans le chat |
| Pas du prix | Ce que change un clic : 1, 5, 10, 50, 100, 500, 1000, 5000… Clic — plus, clic droit — moins |
| Location pour | Le prix couvre tous ces jours. Le joueur peut prolonger. Clic — +1, clic droit — −1; Avec Maj — par 7 |
| Priorité | Quelle région l'emporte si elles se croisent : celle au plus grand nombre. Clic — +5, clic droit — −5; Avec Maj — par 1 |
| Hauteur | Comme marqué — pour un appartement. Du fond au ciel — pour un terrain : deux coins au sol suffisent. Clic — basculer |
| Nom | Les joueurs le voient dans la liste. Choisi tout seul, ou écrivez le vôtre. Clic — écrire dans le chat |
| Panneaux sur les côtés | « À vendre » et le prix au milieu de chaque côté, vers l'extérieur. Un clic achète. Prise — ils partent, libre — ils reviennent. Clic — basculer |
| Reprendre à | La maison redevient libre. L'argent n'est pas rendu : donnez-le vous-même au besoin — /eco give. |
| Enregistrer | D'ici là, les joueurs voient l'ancien prix. |
| Supprimer | L'annonce et sa région WorldGuard partent, les blocs restent. On peut annuler. Maj+clic — supprimer |

<a id="editor-resize"></a>
### Changer la taille d'une maison, d'une mine ou d'une scierie (1.5.7)

Maison rehaussée ou mine élargie ? Inutile de supprimer et de recommencer.

1. `/ibe editor` → « Immobilier » ou « Mines et scieries » → la maison ou la mine voulue → « Changer la taille ». La hache dorée du plugin est dans votre main.
2. Marquez deux **nouveaux** coins opposés : clic gauche pour le premier, clic droit pour le second.
3. Le bouton **[Changer la taille : …]** apparaît dans le chat. Cliquez : la taille change. Pareil depuis la fiche : Maj+clic gauche sur « Changer la taille ».

| Quoi | Ce qui reste et ce qui change |
|---|---|
| Maison | Le nom, le prix, le propriétaire, la durée de location et les flags WorldGuard restent. Les panneaux « À vendre » passent seuls sur les nouveaux murs. Si la maison est occupée, le terrain du propriétaire change aussi |
| Mine d'un mélange tout prêt | Tout ce qui est entre les nouveaux coins devient du minerai. Le reste n'est pas touché |
| Mine copiée de votre construction | Retient les blocs entre les nouveaux coins tels qu'ils sont maintenant |
| Scierie | Recherche à nouveau les arbres entre les nouveaux coins |

- Une autre région gêne ? Montez « Priorité » de la maison au-dessus de la sienne, cliquez « Enregistrer » et recommencez.
- Changé d'avis ? « Annuler l'action », l'horloge en haut de l'éditeur.
- Annuler la nouvelle taille d'une mine ramène aussi les blocs : tout redevient comme avant.

<a id="editor-copy"></a>
### Plusieurs hubs identiques : copier une carte (1.5.7)

Un hub est aménagé et deux autres pareils sont vides à côté ? Hologrammes, boutons, marchands, statues, caisses, mines et scieries y apparaissent en un clic.

<p align="center"><a href="images/gallery/1.5.7-copy.png"><img src="images/gallery/1.5.7-copy.png" alt="Quel hub copier · Quoi et où" width="700"></a><br><sub>Quel hub copier · Quoi et où</sub></p>

**Sur un même serveur**

1. Entrez dans le hub **vide**, celui où tout doit être posé.
2. `/ibe editor` → « Copier une carte ici ». Choisissez le hub d'origine : sous chacun est écrit ce qui s'y trouve.
3. Une partie est inutile ? Cliquez son icône, elle s'éteint.
4. « Où » : choisissez comment les constructions correspondent (tableau ci-dessous).
5. **Maj+clic** sur « Coller dans … ». C'est fait.

| Où poser | Quand le choisir |
|---|---|
| « mêmes coordonnées » | Le monde du second hub a été copié comme dossier : tout a les mêmes coordonnées |
| « de spawn à spawn » | La construction est la même, mais collée ailleurs, et le spawn est au même point de celle-ci |
| « depuis votre position » | Le spawn est différent. Placez-vous là où est le spawn du premier hub, mais dans la nouvelle construction, et ouvrez la fenêtre |

**Les noms s'adaptent seuls.** Vous copiez `Anarchy_Hub` vers `Anarchy_Hub3` : un hologramme lié à `Anarchy_Hub` devient lié à `Anarchy_Hub3`, un bouton « aller dans le monde » aussi. Les tops et l'argent communs d'Anarchie restent communs : un groupe de cartes y est écrit, pas le hub. Pour les commandes, le plugin prend le prochain nom libre : `top-1` → `top-2`.

- Ce qui est déjà au même endroit du nouveau hub n'est pas posé deux fois. Vous avez ajouté quelque chose au premier hub ? Cliquez simplement encore une fois.
- Les maisons ne sont pas copiées : elles ont des propriétaires.
- Une scierie ne pose pas d'arbres : elle trouve ceux qui sont déjà dans le nouveau hub. S'il n'y en a pas, le plugin le dit et ne crée pas la scierie.
- « Annuler l'action » retire toute la copie d'un coup. À la place des mines, les anciens blocs reviennent, même les coffres avec leur contenu. Possible jusqu'au redémarrage du serveur.
- Il faut les cinq permissions : `ibeconomy.holo`, `ibeconomy.trader.admin`, `ibeconomy.statues.admin`, `ibeconomy.case.admin`, `ibeconomy.mine.admin`.

**Hubs sur des serveurs différents** (réseau Velocity ou BungeeCord)

1. Sur le serveur du hub terminé, placez-vous dedans, ouvrez la même fenêtre et faites **Maj+clic** sur « Enregistrer une copie de … dans un fichier ». Le fichier `plugins/IBEconomy/copies/<monde>.yml` apparaît.
2. Mettez ce fichier dans le dossier `plugins/IBEconomy/copies` du second serveur. S'il n'existe pas, créez-le. Pas de redémarrage.
3. Sur le second serveur, entrez dans le nouveau hub et ouvrez « Copier une carte ici ». Le fichier est dans la liste, après les mondes.
4. La suite est identique : choisissez-le, quoi copier, où poser, collez.

- Les deux serveurs doivent avoir la version 1.5.7 ou plus récente.
- Vous avez **vos propres** caisses ou modèles d'hologrammes ? Emportez aussi `cases/cases-templates.yml` et `holograms/holograms-templates.yml`, sinon le plugin dit dans le chat ce qu'il n'a pas trouvé et ne saute que cela.
- Les tops et l'argent sont communs si les serveurs utilisent une même base : [comment faire](NETWORK.fr.md).

<a id="editor-menus"></a>
### Les menus et l'horloge de la case 9 à la souris (1.5.7)

Plus besoin d'ouvrir les fichiers du dossier `menus/`.

<p align="center"><a href="images/gallery/1.5.7-menus.png"><img src="images/gallery/1.5.7-menus.png" alt="Le menu du hub dans l'éditeur, ses réglages, la couleur du titre et le fond des cases vides" width="700"></a><br><sub>Le menu du hub dans l'éditeur, ses réglages, la couleur du titre et le fond des cases vides</sub></p>

1. `/ibe editor` → « Menus ». Tous les menus sont là : `hub`, `anarchy`, `survival`, le choix du serveur et les vôtres. Clic : modifier ; clic droit : ouvrir comme un joueur.
2. Le menu s'ouvre **tel que les joueurs le voient**. Modifiez-le sur place :

| Action | Ce qui se passe |
|---|---|
| Clic sur un bouton | Sa fiche |
| Clic sur une case vide | Un nouveau bouton à cet endroit |
| Maj+clic sur un bouton, puis clic sur une autre case | Le déplacer. S'il y a déjà un bouton, ils échangent leur place |
| Maj+clic droit | Retirer le bouton de cette case |
| « Le menu lui-même » | Titre, Rangées, [Où s'ouvre ce menu](#menu-maps), Cadre, Fond des cases vides |
| « Voir comme un joueur » | Le vrai menu, pour vérifier |

3. Dans la fiche du bouton : « Nom », « Lignes sous le nom », « Icône », « N'importe quel clic », « Permission », « Quantité », « Brille ». Pour changer l'icône, **cliquez un objet de votre inventaire** sous la fenêtre.
4. « N'importe quel clic » : ce que fait le bouton. C'est la liste de toutes les actions du plugin avec leur description. La première est « Votre propre commande » : on y écrit une commande de n'importe quel plugin. L'icône, le nom et la description viennent avec l'action : [en détail](#menu-buttons).
5. « Un nouveau menu » : écrivez un nom court en lettres latines et vous avez un menu vide. On l'ouvre avec `/ibmenus open <nom>`, ou avec tout bouton, hologramme ou villageois ayant l'action `open:<nom>`.

**Exemple : un bouton de warp.** Clic sur une case vide → clic sur une épée en diamant de votre inventaire → « Nom » : `&cArène` → « N'importe quel clic » → « Votre propre commande » → `warp pvp`. Le menu se ferme seul quand le joueur clique.

**L'horloge de la case 9.** « Menus » → « L'objet du menu dans la main » : chaque carte a son objet. On change l'icône, la case, le nom, sur quelles cartes il est donné et quel menu il ouvre. « Réglages communs » : si Q le cache, si on peut le déplacer et l'ouvrir au clic gauche.

- Tout marche une seconde après le dernier clic, les commentaires des fichiers restent, « Annuler l'action » annule chaque action.
- Un menu de six rangées ne tient pas en entier : le bouton « Les rangées du bas » montre le reste.
- Une case peut contenir plusieurs boutons pour des permissions et cartes différentes : un clic montre la liste. Ligne rouge : vous ne voyez pas ce bouton en ce moment.
- Les articles avec prix dans vos menus (`shop:`) et les conditions (`requirement`) se modifient seulement dans le fichier. Permission : `ibeconomy.menus.admin`.
- **Copie d'un menu prêt.** Après le nom d'un nouveau menu, choisissez « Menu vide » ou un menu de la liste. Dans un menu, il y a aussi le bouton « Copier depuis un autre menu » : boutons, titre, rangées et cadre deviennent comme là-bas ; les cartes, la commande et l'objet en main restent les siens.
- **Supprimer un menu.** Maj+clic droit dans la liste supprime un menu que vous avez ajouté. Ceux du plugin (`hub`, `anarchy`, `survival`, le choix du serveur, `traders`, les exemples) se modifient seulement.
- **Cartes d'un clic.** La ligne « Où s'ouvre ce menu » montre toutes les cartes du serveur : un clic choisit, un autre retire. Carte absente de la liste : « Votre valeur ».

<a id="menu-buttons"></a>
#### Un bouton du plugin se nomme tout seul : icône, nom et description (1.5.8)

1. `/ibe editor` → « Menus » → votre menu → clic sur une case vide.
2. « N'importe quel clic » → choisissez ce que le bouton ouvre, par exemple « Boosters ».
3. C'est fait : le bouton a une fiole d'expérience, le nom « Boosters » et une description. Rien à écrire.

<p align="center"><a href="images/gallery/1.5.8-button.png"><img src="images/gallery/1.5.8-button.png" alt="Un nouveau bouton, les lignes que le plugin traduit et « Apparence du plugin »" width="700"></a><br><sub>Un nouveau bouton, les lignes que le plugin traduit et « Apparence du plugin »</sub></p>

**Le nom et la description existent en 10 langues.** Un joueur dont le jeu est en français voit `Boosters`, en russe `Бустеры`, en espagnol `Potenciadores`. La fiche marque cette ligne avec « ✔ Texte du plugin ». Une ligne sans marque est la vôtre, tous la voient telle que vous l'avez écrite.

**Vous préférez le vôtre ?** Changez ce que vous voulez dans la même fiche :

| Quoi changer | Comment |
|---|---|
| Icône | Clic sur n'importe quel objet de votre inventaire, sous la fenêtre |
| Nom | « Nom » → l'écrire dans le chat |
| Description | « Lignes sous le nom » → clic sur une ligne → l'écrire dans le chat. Un long texte se coupe tout seul en lignes |

- Votre propre texte est le même pour tous les joueurs, dans la langue où vous l'avez écrit. Vous voulez le traduire aussi ? Ajoutez votre clé dans `lang/fr.yml` (`my-pyramid: "Station Pyramide"`), dans `lang/en.yml` (`my-pyramid: "Pyramid station"`) et les autres langues, lancez `/ibe reload` et mettez `{t:my-pyramid}` dans la ligne du bouton.
- Si vous choisissez une autre action, seul change ce que le plugin a mis. Votre nom, votre description et votre icône restent.
- **« Apparence du plugin »**, en bas de la fiche, remet l'icône, le nom et la description du plugin. Pratique aussi pour les boutons nommés à la main : ouvrez le bouton, cliquez, et il parle toutes les langues. L'horloge (annuler) rend l'ancien aspect.
- Un bouton du plugin qui ouvrait autre chose (vous avez copié le menu Anarchie et remplacé les métiers par les boosters) change entièrement : l'icône et le texte.
- Pour « Votre propre commande », le plugin ne connaît pas de nom : mettez vous-même l'icône et le nom.

**Dans le fichier du menu**, ce sont deux balises. On peut aussi les écrire à la main, avec n'importe quelle action de la liste : `bank`, `daily`, `case:common`, `store:survival:food`, `open:hub`.

```yaml
  boosters:
    slot: 13
    material: EXPERIENCE_BOTTLE
    name: "&e{action-name:boosters}"
    lore: ["{action-about:boosters}", "", "{t:look-open}"]
    actions:
      any: ["[sound] UI_BUTTON_CLICK", "[action] boosters"]
```

`{action-name:action}` est le nom, `{action-about:action}` la description.

<a id="menu-maps"></a>
#### Sur quelles cartes un menu s'ouvre

Menu → « Le menu lui-même » → « Où s'ouvre ce menu ». Ce réglage évite que le menu d'une carte s'ouvre sur une autre. Le menu Anarchie contient le RTP de l'Anarchie et le marché de dons, qui n'ont rien à faire en Survie.

| Choisi | Où il s'ouvre |
|---|---|
| Aucune carte | Partout. Laissez ainsi s'il n'y a rien à limiter |
| Anarchie | Seulement sur l'Anarchie |
| Anarchie et le hub | Sur les deux |

- Sur les autres cartes, rien n'ouvre le menu : ni commande, ni horloge, ni bouton, ni hologramme, ni villageois. Le joueur lit dans le chat sur quelles cartes il marche.
- **Une icône, c'est tout un groupe de cartes** de `world-groups` dans `config.yml` : le hub de cette carte, la carte elle-même, son Nether et son End. On ne choisit un monde seul que s'il n'est dans aucun groupe.
- Un clic choisit la carte (elle devient verte), un autre la retire.
- **Exemple.** Vous avez un menu `old` pour la carte Old : choisissez Old. Si un bouton du hub commun l'ouvre aussi, choisissez en plus le hub.
- Le menu qu'ouvre l'horloge en main se règle ailleurs : « Menus » → « L'objet du menu dans la main ».

<a id="menu-frame"></a>
#### Le cadre, le fond et leurs textes (1.5.8)

<p align="center"><a href="images/gallery/1.5.7-shop.png"><img src="images/gallery/1.5.7-shop.png" alt="La boutique de dons, les grades et le choix de la carte, décorés dans l'éditeur. C'est un exemple, faites les vôtres à votre goût" width="700"></a><br><sub>La boutique de dons, les grades et le choix de la carte, décorés dans l'éditeur. C'est un exemple, faites les vôtres à votre goût</sub></p>

Inutile de poser le verre case par case. Menu → « Le menu lui-même » :

| Bouton | Clic | Maj+clic droit |
|---|---|---|
| « Couleur du titre » | Choisir une couleur parmi 16 ou la vôtre | Revenir à la précédente |
| « Cadre » : du verre sur les bords de la fenêtre | Choisir une couleur parmi 16 | Retirer |
| « Fond des cases vides » : du verre sur les cases sans bouton | Choisir une couleur parmi 16 | Retirer |
| « Texte du cadre » | Les lignes une à une | — |
| « Texte des cases vides » | Les lignes une à une | — |

**Exemple : un cadre rouge avec un texte.** « Cadre » → « Rouge ». Puis « Texte du cadre » → « Une nouvelle ligne » → dans le chat `&6&lMon serveur`, encore « Une nouvelle ligne » → `&7Promos chaque vendredi`. En pointant le cadre, on voit le titre et le texte dessous.

- **« Couleur du titre »** ne change que la couleur : les mots et les 10 traductions restent. Le nom lui-même, c'est « Titre » : cliquez et écrivez dans le chat, par exemple `&4Mon menu`. Votre propre nom est le même pour tous.
- La première ligne est le titre, les autres vont dessous, autant que vous voulez. Un long texte se coupe tout seul en lignes.
- Les boutons restent à leur place : le cadre et le fond ne prennent que les cases vides. Posez un nouveau bouton directement sur le verre.
- N'importe quel objet peut remplacer le verre : dans la liste des couleurs, cliquez un objet de votre inventaire.
- Chaque menu a son cadre. La boutique de dons, celle des blocs de protection et les fenêtres « quelle carte ? » du hub ont les mêmes réglages ; pour ces fenêtres, le bouton « Fenêtre du choix de la carte » est en haut de la liste des boutiques et de celle des cartes. Dans la fenêtre des grades, c'est le bouton « Décoration » en bas ; un clic sur une case remplie y ajoute aussitôt un grade.
- Dans les menus Anarchie et Survie, les coins colorés sont un bouton ordinaire, pas un cadre. Cliquez un coin pour changer l'icône ou le texte ; Maj+clic droit le retire.
- Dans le fichier : `frame: RED_STAINED_GLASS_PANE`, `fill: ""`, `frame-lore: ["&6&lMon serveur", "&7Texte"]`, `fill-lore: []`. Vide : ni verre ni texte.

<a id="editor-shops"></a>
### Boutique de dons et boutique de protection à la souris (1.5.7)

Les deux boutiques sont en tête de la liste `/ibe editor` → « Menus ». Permission : `ibeconomy.admin`.

**Boutique de dons.** « Menus » → « Boutique de dons ». La liste montre la commune (pour les cartes sans la leur), celles des cartes et celles qui ont un nom (`vip`, `legend`…). Un clic, et elle s'ouvre comme les joueurs la voient.

| Action | Ce qui se passe |
|---|---|
| Clic sur un article | Sa fiche : quelle clé, prix, monnaie, nom, lignes, icône, commande, promotion |
| Clic sur une case vide | Nouvel article : la clé de n'importe quelle caisse de la liste ou « Article propre avec une commande » |
| Maj+clic sur un article, puis sur une autre case | Le déplacer. S'il y a déjà quelque chose, les deux échangent leur place |
| Maj+clic droit | Retirer de la boutique |
| « La boutique elle-même » | Titre, rangées, remise du jour, qui peut ouvrir la boutique |

- **Une autre clé :** fiche → « Quelle clé » → choisissez la caisse. La commande et le nom changent tout seuls. Maj+clic au même endroit : deux ou trois clés d'un coup.
- **Prix :** clic +10, clic droit −10, Maj+clic pour écrire le nombre. À côté, « Monnaie » : rubis, dollars ou une monnaie à vous.
- **Icône :** ouvrez la fiche et cliquez sur un objet de votre inventaire, en bas.
- **Boutique propre à une carte :** « Boutique propre à une carte » dans la liste des boutiques. Elle commence comme une copie de la commune, puis vous la changez à part.

**Boutique de blocs de protection.** « Menus » → « Boutique de blocs de protection » → choisissez la carte. Tous les blocs sont là. **Gris veut dire prix 0 : pas en vente.**

1. Cliquez sur un bloc gris, le fer par exemple.
2. « Prix » : Maj+clic et écrivez `500`. Revenez en arrière : le bloc est en couleur, et les joueurs le voient déjà dans `/privat shop`.
3. « Monnaie » : sans changement, l'argent normal de la carte (dollars). La netherite se vend en rubis.
4. « Ce qui sert de protection » : « n'importe quel bloc » — l'acheté et le fabriqué marchent ; « acheté seulement » — uniquement celui de la boutique.

Pour retirer un bloc de la vente, mettez le prix à 0. Chaque carte a ses prix : Anarchie et Survie se changent séparément.

- La taille et les cœurs valent pour les nouvelles protections, celles déjà posées restent comme avant. Le bloc lui-même ne se change que dans `config.yml` : les protections avec l'ancien bloc cesseraient de marcher.
- « Annuler l'action » annule n'importe quelle étape.

**Encore sur les blocs de protection :**

- **Votre propre bloc.** « Bloc de protection à vous », en haut de la liste : choisissez-en un prêt ou cliquez n'importe quel bloc entier de votre inventaire (mods compris), écrivez le nom et mettez le prix. Il ne protège que s'il est acheté en boutique, la pierre taillée d'un mur reste donc ordinaire. Maj+clic droit supprime un type tant qu'aucune protection de ce type n'est posée sur la carte.
- **Une protection gratuite à fabriquer.** Cliquez votre bloc et passez « Ce qui sert de protection » à « n'importe quel bloc », prix 0 : il n'est pas en boutique, mais celui qui fabrique ou mine ce bloc et le pose obtient une protection. Pour construire, maintenez Maj : un bloc ordinaire est posé. Prenez plutôt un bloc avec lequel personne ne construit, comme une botte de foin ou une éponge.
- **La fenêtre du choix de la carte** se règle à part : le bouton « Fenêtre du choix de la carte » en haut de la liste des cartes, avec titre, cadre et remplissage. Les couleurs d'une carte restent dans sa fenêtre. Le bouton en bas au centre est « Fermer » si un villageois ou un hologramme a ouvert la boutique, et « Retour » si le joueur vient d'un menu.
- **Les mêmes prix sur une autre carte.** Ouvrez la carte à changer → « Comme sur une autre carte » → choisissez celle déjà réglée. Clic : seulement les prix, les blocs manquants sont ajoutés. Maj+clic : tout, tailles, hauteur, cœurs et fenêtre aussi.
- **La fenêtre de la boutique.** « La fenêtre de la boutique » : Maj+clic sur un bloc, puis sur une case, et il se déplace. « Rangées, cadre, titre » : de 1 à 6 rangées, cadre en verre, remplissage, titre à vous.
- **Il manque une carte ?** Les cartes sans protections sont grises dans la liste : cliquez et choisissez de quelle carte copier les réglages. Pour désactiver une carte : « Réglages communs » → « Protections sur cette carte ».
- **Plusieurs cartes du même genre** (anarchy1, anarchy2…) sont sous un seul bouton, pour vous comme pour les joueurs au hub ; les autres ont le leur. Votre groupe : « Avec les cartes » dans « Réglages communs ».

**Un bouton de l'éditeur dans un menu.** Fiche du bouton → « N'importe quel clic » → « Éditeur IB Economy » : la permission `ibeconomy.menu.admin`, le nom et l'icône se mettent tout seuls, les joueurs ne le voient pas.

**La boutique de dons et les grades sont deux choses (1.5.7).** « Boutique de dons » : clés de toutes les caisses et packs ; celui de départ est gratuit et unique, ceux du mineur, du bâtisseur, du fermier et du guerrier coûtent des rubis. « Privilèges » : la fenêtre de tous les grades (`game/ranks.yml`, `/ranks`). Chacune a son bouton, son hologramme (`shop` et `ranks`), son villageois (`shop-clerk` et `rank-seller`) et son entrée dans `/ibe editor` → « Menus ».

**Au hub**, il n'y a pas de dollars : la boutique demande d'abord sur quelle carte va l'achat, il y attend le joueur. Avec une seule carte, elle s'ouvre tout de suite.

**Modifier les grades.** Maj+clic en déplace un, un clic sur une case vide ajoute le vôtre : écrivez le nom, créez le groupe LuckPerms avec les commandes du chat, mettez le prix et les avantages.

**Quelle boutique est où.** La commune s'ouvre sur chaque carte sans la sienne. `vip`, `legend`, `mixed` sont des exemples en plus : ils ne sont nulle part tout seuls et s'ouvrent seulement avec un hologramme, un bouton ou un villageois ayant l'action `shop:vip`, ou `/donateshop vip`. Inutiles ? Maj+clic droit les supprime. En ajoutant un article, vos kits de `game/kits.yml` sont aussi dans la liste.

**Après la mise à jour.** Les menus du hub, d'Anarchie et de Survie sont neufs pour tous ; les vôtres restent dans `menus/before-1.5.7/` et les lignes `maps`, `command` et `hand-item` sont reprises. La boutique du hub avec les grades d'origine disparaît, vos prix restent (copie : `shops/shop-before-1.5.7.yml`).

**Une boutique pas sur toutes les cartes.** « Menus » → « Boutique de dons » → « Sur quelles cartes est la boutique » : un clic désactive une carte. Il n'y a plus de boutique là-bas et le hub ne la propose pas. Dans le fichier : `donation-shop.disabled-maps`.

<a id="editor-rewards"></a>
### Quêtes, métiers, privilèges et prix à la souris (1.5.7)

`/ibe editor` → « Quêtes, métiers, récompenses ».

| Section | Ce qu'on modifie |
|---|---|
| Quêtes | Quoi faire, combien de fois, chaque jour ou semaine, sur quelles cartes, la récompense : argent, monnaie, commandes, XP du passe. « Réglages communs » : combien de quêtes par jour et par semaine |
| Métiers | Nom, description, icône et la paie de chaque bloc, mob, récolte et poisson. « Réglages communs » : métiers à la fois, niveau maximal, bonus par niveau |
| Privilèges | Prix, monnaie, jours, salaire, nombre de protections, lots, maisons et métiers, taxe des enchères, remise du forgeron, les lignes « ce que ça donne », commandes d'achat |
| Prix des tops | Combien reçoit chaque place : les plus riches de la semaine et du mois, tués et temps de jeu du jour, de la semaine et du wipe |
| Parcours du débutant | Premiers pas des nouveaux joueurs — [son chapitre](#newbie-path) |

**Comment marche une fiche.** Nombre : clic, plus ; clic droit, moins ; Maj+clic, écrire le vôtre. Le texte s'écrit dans le chat, l'ancien s'insère avec un bouton. Icône : clic sur un objet de votre inventaire. Les listes (commandes, cartes, lignes) s'ouvrent ligne par ligne : réécrire, monter, retirer, ajouter. « Ajouter » crée une entrée, Maj+clic droit dans la liste la supprime.

- **Votre quête « Abats 20 arbres ».** Quêtes → « Ajouter » → `wood-20` → « Quoi faire » : « Abattre à la scierie » → « Combien » : 20 → « Récompense : argent » : 500 → « Nom ».
- **Payer plus le mineur pour les diamants.** Métiers → le mineur → « Paie pour casser » → clic sur le minerai de diamant. Le bloc manque ? Cliquez-le dans votre inventaire. Pour un mob, cliquez son œuf d'apparition.
- **Un privilège de 60 jours au lieu de 30.** Changez « Jours » **et** la durée dans la commande d'achat : `… addtemp vip 60d`.
- **Prix des tués.** Prix des tops → la période → « Pour les tués, par place » → écrivez avec des espaces `5000 3000 1000` : première, deuxième et troisième place. Autant de nombres, autant de places.
- C'est le groupe LuckPerms qui dit qui a le privilège : le groupe doit exister.

Permission : `ibeconomy.admin`.

<a id="editor-search"></a>
### Rechercher dans les réglages (1.5.7)

Les réglages sont nombreux et en trouver un dans le fichier prend du temps. `/ibe editor` → « Rechercher dans les réglages » ou directement `/ibe search tax`.

<p align="center"><a href="images/gallery/1.5.7-search.png"><img src="images/gallery/1.5.7-search.png" alt="/ibe search tax : réglages des taxes" width="560"></a><br><sub>/ibe search tax : réglages des taxes</sub></p>

1. Écrivez un mot en anglais ou en russe : `tax`, `auction`, `hologram`. Deux mots marchent aussi : `auction tax`.
2. Une liste s'ouvre : nom du réglage, ce qu'il fait, valeur actuelle et par défaut, dans quel fichier il est.
3. Un clic l'active ou le coupe, ou demande une nouvelle valeur. Un clic droit rend la valeur par défaut. Effet immédiat.

- Mots de passe, liens et webhooks sont masqués par des points et ne changent que dans le fichier.
- La base de données et le réseau aussi : ils demandent un redémarrage.
- Une erreur ? « Annuler l'action ». Plus court : `/ibe find`. Permission : `ibeconomy.admin` ; les joueurs ne voient pas la recherche.

<a id="orders"></a>
## 31. Commandes d'achat : `/orders`

Des enchères à l'envers : un joueur écrit **ce qu'il lui faut et à quel prix**, d'autres l'apportent. Pratique pour les bâtisseurs (« il me faut 2000 pierres taillées ») et pour les nouveaux, qui voient comment gagner de l'argent.

```text
/orders create diamond 64 60
/orders create hand 1 2500
/orders create netherite_scrap 16 3 rubies
```

1. La première ligne : « j'achète 64 diamants à 60 pièce ». Le plugin demande confirmation et **gèle 3840** : le vendeur est donc toujours payé.
2. Quelqu'un ouvre `/orders`, clique sur la commande et remet 10 diamants. Il reçoit aussitôt 600 moins la taxe, même si l'acheteur est hors ligne.
3. Les 10 diamants arrivent dans le `/ibmail` de l'acheteur. Il en manque 54.
4. Maj+clic sur sa propre commande la ferme : l'argent du non livré revient. Cela arrive aussi tout seul après `duration-hours` (7 jours).

- `hand` commande exactement l'objet en main, avec ses enchantements et son nom.
- Chaque carte a ses commandes. Depuis le hub, `/orders anarchy` les ouvre : on peut regarder et créer une commande, mais livrer seulement sur la carte elle-même. Le menu a un tri, une recherche et « Mes commandes » ; un bouton existe aussi dans `/ah`.
- `orders.tax` et `orders.limits` sont des [échelles de permissions](#auction-ranks) comme aux enchères. La taxe va au trésor.
- Un admin (`ibeconomy.orders.admin`) ferme n'importe quelle commande avec Maj+clic, l'argent retourne à l'acheteur.

**Hologramme des commandes (1.5.0) :** `/ibholo create commandes orders` sur une carte ou `/ibholo create commandes orders anarchy` au hub. Cinq commandes avec la plus grosse somme, par exemple « Steve achète 64 × Diamant à 60$ », et leur nombre total. Un clic ouvre la liste. Dans vos modèles : `{orders:5}`, `{orders:total}`, `{orders:map}`.

<p align="center"><img src="images/gallery/1.5.0-holograms.png" alt="Hologrammes : prix de la bourse et commandes d'une carte, aussi depuis le hub (1.5.0)" width="800"></p>

<a id="market"></a>
## 32. Bourse et historique des prix : `/market`

<p align="center"><img src="images/gallery/1.5.0-market-orders-shops.png" alt="Bourse, demandes d'achat, recherche de boutiques, historique des prix et vitrine (1.5.0)" width="800"></p>

**La bourse** : le serveur achète et vend des objets à un prix vivant. Beaucoup d'achats, il monte ; beaucoup de ventes, il baisse ; puis il revient doucement à la normale. Le menu montre le prix, l'évolution sur un jour et un graphique ; cliquez sur un article pour acheter ou vendre 1, 16, 64 ou tout.

```yaml
# shops/exchange-market.yml
goods:
  IRON_INGOT: auto
  DIAMOND: 90
  NETHERITE_INGOT: {price: 900, min-percent: 70, max-percent: 130, step: 32}
```

- `auto` : le prix de base est le prix `/sell` × `market.sell-price-multiplier` (1.65). Un nombre est votre propre prix de base.
- Un objet au prix fixé dans le `/shop` de la map n'est jamais moins cher au marché (1.6.0) : si 16 perles coûtent 2 200 en boutique, une coûte 137.50 au marché. La vente au marché garde l'ancien prix, sinon les fermes à mobs imprimeraient de l'argent. Interrupteur : `market.shop-floor` ou le bouton dans `/ibe editor` → «Articles de la bourse».
- `step` : combien de pièces déplacent le prix de `market.move-percent` (5%). `min-percent` / `max-percent` : jusqu'où il peut s'éloigner de la base.

**Pourquoi elle n'imprime pas d'argent :** les prix d'achat et de vente diffèrent de `spread-percent`, donc acheter puis revendre aussitôt fait toujours perdre. Elle ne vend jamais sous le prix `/sell` du joueur, même avec un booster. `daily-sell-limit` plafonne les gains du jour. Avec les réglages par défaut elle vend plus cher que les marchands n'achètent et achète moins cher qu'ils ne vendent. Avec vos propres prix, comparez-les à vos marchands.

**Exemple.** Le fer vaut 4 dans `/sell`, sa base est donc 6.60. Les joueurs achètent 512 lingots pour un grand chantier : le prix monte à environ 7.28, et ceux qui gardaient du fer le vendent plus cher. Quelques jours après, il est revenu vers 6.60.

**L'historique des prix** est aux enchères : le bouton horloge dans `/ah` ou `/ah prices diamond`. Il montre à combien les objets se sont vraiment vendus sur 1, 7 et 30 jours, et chaque lot indique le prix habituel à la pièce. Seuls les objets simples comptent, sans nom ni enchantement.

**Hologramme de la bourse (1.5.0) :** `/ibholo create prices market` sur une carte ou `/ibholo create prices market anarchy` au hub. Il montre le prix d'achat, de vente et la flèche du jour. Vos articles, dans le modèle `market` : `{market:DIAMOND,EMERALD,COAL}` ou `{market:5}`, les cinq qui ont le plus changé. Un clic ouvre la bourse de cette carte **même depuis le hub** : on paie avec l'argent de cette carte et les objets arrivent dans son `/ibmail`. On ne vend que sur la carte elle-même, pour que les objets d'une carte ne deviennent pas l'argent d'une autre. Sans hologramme : `/market anarchy`, action `market:anarchy`.

<a id="player-shops"></a>
## 33. Boutiques des joueurs : vitrine et recherche

Une boutique reste un panneau `[Trade]` sur un coffre ([panneaux de boutique](#signs)) :

```text
[Trade]
64
diamond
B 500 : S 400
```

`B` : le propriétaire vend 64 diamants pour 500 ; `S` : en achète 64 pour 400. Nouveau en 1.5.0 :

- **Vitrine** : l'article flotte au-dessus du coffre avec son prix. Une boutique vide n'est pas montrée. Plusieurs panneaux sur un coffre s'affichent tour à tour.
- `/findshop diamond` : où l'on vend des diamants sur cette carte ; d'abord les moins chères et approvisionnées, avec stock, coordonnées et distance. `/findshop hand` : pour l'objet en main.
- `/myshops` : vos boutiques et ce qu'il y reste ; les vides d'abord.
- **Panneaux du serveur** : les `[Buy]` et `[Sell]` des admins sont aussi dans `/findshop`, marqués **Boutique du serveur**, avec carte et coordonnées. Désactiver : `player-shops.server-signs: false`. Un ancien panneau entre dans la liste après un clic.

Les boutiques posées avant la mise à jour entrent dans la liste au premier clic sur leur panneau. La téléportation est coupée par défaut : sur les cartes PvP ce serait une fuite facile.

```yaml
# plugins/IBEconomy/shops/player-shops.yml
player-shops:
  teleport:
    enabled: true
    cooldown-seconds: 60
```

Donnez aussi `ibeconomy.findshop.teleport` aux joueurs. Le plugin cherche un endroit sûr près de la boutique.

<a id="sell-chests"></a>
## 34. Coffre vendeur et bâton de vente

<p align="center"><img src="images/gallery/1.5.0-menus.png" alt="La section admin et la fenêtre du coffre vendeur (1.5.0)" width="800"></p>

**Le coffre vendeur** vend son contenu une fois par minute aux prix de `/sell`. Remplissez-le à la main ou avec des entonnoirs. **Le bâton de vente** vend d'un clic droit le contenu de tout coffre que vous pouvez ouvrir. Les deux ne marchent que si le propriétaire est en ligne.

`/sellchest` (ou le bouton de `/ibmenu`) ouvre une fenêtre : le fonctionnement, ce que vous pouvez encore gagner aujourd'hui, le coffre et le bâton à acheter d'un clic. `/sellchest info` affiche la limite dans le chat.

```text
/sellchest
/sellchest buy
/sellwand buy
/sellchest give Steve 2
/sellwand give Steve 100
/sellwand give Steve 0
```

`give` est réservé aux admins (`ibeconomy.sellchest.admin`) ; le nombre indique les coffres ou les utilisations, `0` — bâton illimité.

**La limite du jour est stricte.** Tous les coffres et le bâton d'un joueur la partagent, et il n'existe volontairement pas d'« illimité » : sinon une ferme à fer ruinerait la monnaie en une nuit. Le surplus reste simplement dans le coffre jusqu'au lendemain.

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

**Exemple.** Une ferme donne 3000 lingots par jour à 4 pièce, soit 12000. Avec une limite de 10000, le coffre vend 2500 lingots et 500 attendent le lendemain. Un VIP vend tout.

- Seul le propriétaire peut ouvrir et casser le coffre, les explosions ne l'abîment pas. Cassé, il tombe à nouveau comme coffre vendeur.
- **Le bâton ne permet pas de vider le coffre d'un autre.** Dans les zones protégées (blocs privés et régions WorldGuard), il ne marche que pour leur propriétaire : `wand.claims: owner`. Autres valeurs : `members`, aussi les membres ; `never`, dans aucune zone ; `any`, seul le plugin de protection décide. Il ne marche pas non plus sur un coffre interdit, une boutique ou un coffre vendeur d'autrui ; les deux moitiés d'un double coffre sont vérifiées. Cela vaut aussi pour les admins.
- **Le bâton exige la permission** `ibeconomy.sellwand.use`, pour l'achat et l'usage ; par défaut, seuls les opérateurs l'ont. Exemple pour les donateurs : `/lp group vip permission set ibeconomy.sellwand.use true`.
- Les boosters n'augmentent pas ce revenu (`use-boosters: false`) ; même autorisés, la limite reste.
- Les prix se changent dans [l'éditeur](#editor) ou dans `shops/prices.yml`.

<a id="command-costs"></a>
## 35. Commandes payantes

Faites payer les commandes de **n'importe quel plugin** : `/home`, `/rtp`, `/fly`, `/repair`... Une soixantaine de commandes populaires sont déjà inscrites au prix 0, donc gratuites. Mettez une somme et la commande devient payante.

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

- `100` : monnaie principale ; `"5 rubies"` : une autre, d'après son nom de fichier dans `currencies/`.
- `"kit vip"` ne fait payer que `/kit vip` ; les autres kits restent gratuits.
- Les autres noms d'une commande sont reconnus : le prix de `tpa` vaut aussi pour ses alias.
- Pas assez d'argent : la commande ne s'exécute pas. Pas de permission pour elle : rien n'est débité.
- `confirm-from: 1000` : pour une commande chère, le plugin montre d'abord le prix et demande de répéter.
- Le plugin de la commande peut refuser après le paiement (un délai, par exemple) ; cet argent n'est pas rendu, évitez donc les prix élevés sur les commandes à long délai.
- Les boutons de menu qui exécutent une commande en tant que joueur ne sont pas débités : mettez le prix dans le menu.
- Gratuit pour certains : `ibeconomy.commandcost.bypass` — tout, `ibeconomy.commandcost.free.home` — une commande.

Les joueurs voient la liste avec `/cmdprices`. Le plus simple est de changer les prix dans [l'éditeur](#editor).

<a id="votes"></a>
## 36. Récompenses de vote

Les joueurs votent pour votre serveur sur les listes de serveurs et reçoivent des cadeaux. Il faut **Votifier** ou **NuVotifier**, qui reçoit les votes des sites. Installez-le, indiquez sa clé et son port sur le site, et IB Economy se connecte tout seul.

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

- `money` et `commands` : à chaque vote. `streak` : un cadeau en plus pour les jours d'affilée. `party` : un objectif commun ; à 50 votes ensemble, tous les connectés reçoivent un cadeau.
- Joueur hors ligne : la récompense l'attend.
- `/vote` : sites cliquables, vos votes et votre série ; `/vote top` : les meilleurs.
- **Essai sans site :** `/vote test <nom>` (permission `ibeconomy.vote.admin`).
- Avec VotingPlugin installé, `/vote` lui reste.

<a id="auto-balance"></a>
## 37. Auto-équilibrage (coupé par défaut)

Sur un vieux serveur l'argent s'accumule et les prix montent. L'auto-équilibrage regarde une fois par jour à quelle vitesse la masse d'argent grandit et ajuste un peu les **revenus** : prix `/sell`, métiers, argent des monstres et minerais. Il ne touche jamais aux soldes.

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

**Exemple.** L'objectif est 1% de croissance par jour, mais l'argent a grandi de 4%. Demain les revenus sont à 95%, après-demain à 90.3%, et ainsi de suite jusqu'au retour à la normale, jamais sous 60%. Si l'argent manque, ils montent jusqu'à 130%.

Commencez avec `report-only: true` : pendant quelques jours, seulement un rapport (`/autobalance`), rien ne change. Si les chiffres semblent justes, mettez `false`. `/autobalance run` — calculer maintenant, `/autobalance reset` — retour à 100%.

<a id="dupe-watch"></a>
## 38. Détection de dupes

Des diamants dupliqués tuent une économie en un jour. Toutes les deux minutes, le plugin compte les objets de valeur : inventaire, coffre de l'Ender, shulkers et sacs à l'intérieur. Si un joueur a gagné plus que ce qui a pu venir du sol, des coffres, des enchères, des marchands et des boutiques, l'équipe voit une alerte avec les coordonnées.

```yaml
# plugins/IBEconomy/admin/dupe-watch.yml
dupe-watch:
  interval-minutes: 2
  items:
    DIAMOND: 192
    NETHERITE_INGOT: 16
    ELYTRA: 3
```

Le nombre dit combien de pièces « venues de nulle part » sont déjà suspectes. Un bloc de diamant compte pour 9 diamants.

- `/dupecheck` : dernières alertes ; `/dupecheck <nom>` : les objets de valeur d'un joueur.
- **Une alerte est une raison de vérifier, pas une preuve.** Des objets venus de boutiques et kits d'autres plugins peuvent aussi la causer. Le plugin ne retire rien lui-même.
- Les alertes vont aux joueurs avec `ibeconomy.protection.alerts`. `freeze: true` gèle en plus l'argent du joueur jusqu'à `/ibe unfreeze`.
- Il ne voit pas tout : des objets dupliqués au sol puis ramassés ressemblent à un ramassage ordinaire.
- `mark-items` pose un numéro caché sur élytres, tridents et équipement en netherite ; deux objets au même numéro sont un dupe certain. Coupé par défaut : un autre plugin qui compare des objets entiers pourrait ne plus reconnaître un objet marqué.

<a id="v150-actions"></a>
### Boutons, hologrammes et PNJ pour les nouveautés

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

Les huit premières lignes sont pour [vos menus](#custom-menus), puis un hologramme et un PNJ Citizens. Les menus standard `/ibm` et `/ibmenu` reçoivent seuls les nouveaux boutons ; vos anciennes versions restent dans `menus/before-1.5.0/` et `config.yml.before-1.5.0`.

<a id="v150-placeholders"></a>
### Placeholders des nouvelles fonctions

| Placeholder | Ce qu’il affiche |
|---|---|
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Vos commandes · celles de la carte · toutes |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Prix d'un objet, évolution sur un jour, achat et vente |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Vos boutiques · vides · toutes |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Coffre vendeur : reste du jour, limite, vendu (aussi `_formatted`, `_short`), nombre de coffres |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Votes · jours d'affilée · objectif commun : actuel, but, reste |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Prix d'une commande · revenus après auto-équilibrage, % |

Pour TAB, le scoreboard, les hologrammes et les menus. Exemple :

```text
&f%ibeco_market_diamond% %ibeco_market_diamond_change%
&f%ibeco_orders_mine% / %ibeco_orders_total%
&f%ibeco_sellchest_left_formatted% / %ibeco_sellchest_limit_formatted%
&f%ibeco_votes_party% / %ibeco_votes_party_goal%
&f/home: %ibeco_command_price_home%
```

<!-- 1.5.1 -->
<a id="achievements"></a>
## 39. Succès : `/achievements` (1.5.1)

Des objectifs uniques avec récompense, **séparés sur chaque carte** : ce qui est fait en Anarchie ne compte pas en Survie, et rien ne compte au hub. Dix sont prêts et activés ; la récompense arrive aussitôt. La liste est dans `game/achievements.yml` :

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

- `type` — ce qui compte : `earn-money`, `sell-items`, `sell-money`, `mine`, `kill`, `quest`, `case-open`, `auction-sell`, `auction-buy`, `daily-streak`, `collection`, `contract`. Virements, commerce entre joueurs et casino ne sont pas des gains. `filter: DIAMOND` ne compte que ce minerai, mob ou caisse.
- `reward` — l'argent de la carte, `currency`, `items: ["DIAMOND:5"]` et des commandes console `commands` (`%player%`, `%map%`) ; `text` est leur nom dans le menu. Joueur hors ligne ou sur une autre carte : l'argent arrive aussitôt, les objets et commandes quand il entre sur cette carte.
- `title` — un titre : le joueur l'active dans le menu et `%ibeco_title%` l'affiche dans le chat, le tab ou au-dessus de la tête via ton plugin de chat.
- Seul compte ce qui est fait après la mise à jour. `/achievements reset Steve anarchy` remet un joueur à zéro ; `reset-on-wipe: true` remet tout le monde à zéro après le wipe d'argent de la carte.

<a id="collections"></a>
## 40. Collections : `/collections` (1.5.1)

Rassemble un set d'objets, remets-le (en plusieurs fois si besoin) et reçois de l'argent et une clé. Cinq collections sont prêtes pour l'Anarchie (pillard, minerais, Nether, monstres, End) et cinq pour la Survie (poissons, récoltes, fleurs, minerais, bois). La tienne, dans `game/collections.yml` :

```yaml
collections:
  virus-food:
    maps: [virus]
    icon: BREAD
    name: "&6Baker"
    items: ["BREAD:64", "CAKE:4", "PUMPKIN_PIE:16", "COOKIE:64"]
    reward: {money: 800, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- **Comment ça compte :** pas tout seul. Le joueur ouvre la collection et appuie sur « Tout remettre » (ou sur un objet) : les objets quittent l'inventaire et sont comptés, le surplus reste. La progression est gardée : 20 aujourd'hui, 44 demain. Une fois complète, l'argent et la clé arrivent aussitôt. Une récompense par carte. (Les succès, eux, comptent seuls et ne prennent rien.)
- **À la souris :** `/ibe editor` → Collections → Nouvelle collection. Clique des objets de ton inventaire : ils s'ajoutent avec leur quantité (tu les gardes) ; sur un objet : clic +1, clic droit −1, Maj+clic — nombre, Maj+clic droit — retirer. En haut : nom, carte, icône, argent et clé. Enregistrer — visible aussitôt. Les collections prêtes s'y modifient, se coupent et se suppriment aussi.
- Un clic sur un objet ne remet que lui ; « Tout remettre » prend tout ce qui manque. Seuls les objets simples sont acceptés : rien d'enchanté ou de renommé ne part par erreur.
- Depuis le hub, `/collections survival` montre les collections de cette carte, mais on remet les objets sur la carte même.
- Pas de cartes nommées `anarchy` et `survival` ? Au premier démarrage, les collections de Survie valent pour toutes les cartes.

<p align="center"><img src="images/gallery/1.5.1-achievements-collections.png" alt="Succès et collections (1.5.1)" width="800"></p>

<a id="contracts"></a>
## 41. Contrats du serveur : `/contracts` (1.5.1)

« Remettre 5000 fers en 24 heures » : toute la carte participe et la récompense est partagée selon la part. Exemple : récompense 30000, Alex apporte 3000 fers et Steve 2000 — Alex reçoit 18000, Steve 12000. À partir de 5 %, on reçoit aussi le bonus, une clé.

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

- **À la souris :** `/ibe editor` → Contrats → Nouveau contrat. Clique un objet de ton inventaire, règle quantité, heures, récompense et carte, puis « Lancer maintenant » ou « Enregistrer comme modèle ».
- **Tout seuls :** une heure après la fin d'un contrat, le plugin prend un modèle au hasard dans `game/contracts.yml` pour cette carte. Désactiver : `contracts.auto.enabled: false`.
- `money: auto` — prix `/sell` × quantité × 1,5 : remettre ici rapporte toujours plus que vendre.
- Temps écoulé ? La part remise est payée (`pay-partial`). Un contrat arrêté par un admin est payé de même.
- Joueurs : clic — remettre 64, Shift+clic — tout. `max-share-percent: 40` empêche un joueur de tout faire seul.

**Exemple : le premier arrivé prend la récompense.** Un admin veut un livre enchanté Tranchant V et offre 50 000 :

1. Mets exactement ce livre dans ton inventaire : c'est l'échantillon, tu le gardes.
2. `/ibe editor` → Contrats → Nouveau contrat → clic sur le livre de ton inventaire.
3. Quantité — Maj+clic → `1`. Indique les heures, la carte et la récompense `50000`.
4. « Lancer maintenant ». Le premier qui remet le livre dans `/contracts` reçoit toute la récompense.

L'objet doit correspondre exactement : un livre Tranchant V avec un autre enchantement ne convient pas. L'objet remis disparaît. Il ne peut pas être enregistré comme modèle, seulement lancé tout de suite.

**Tu veux recevoir l'objet ou payer en rubis ?** C'est un [ordre d'achat](#orders) : prends l'échantillon en main et tape `/orders create hand 1 100 rubies`. 100 rubis te sont retirés et attendent ; le premier qui apporte le même objet les reçoit, et l'objet arrive dans ton `/ibmail`. Les joueurs ordinaires peuvent aussi créer des ordres.

<a id="live-auction"></a>
## 42. Enchères en direct : `/bid` (1.5.1)

Une fois par heure, le serveur met lui-même un lot rare en vente sur une carte au hasard où sont au moins deux joueurs. Les offres s'affichent dans le chat ; le `/ah` habituel ne change pas. Lots dans `shops/live-auction.yml` :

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

- La fenêtre s'ouvre avec `/bid` ou un clic sur l'hologramme : boutons d'enchère (minimum, +10%, +25%, +50%) et montant libre. Aussi depuis le hub (`auction.live.bids-from-hub`) : l'argent vient de la carte de l'enchère, le prix est remis dès que le gagnant entre sur cette carte.
- Une offre prélève l'argent aussitôt ; dès qu'on surenchérit, il revient. L'argent du gagnant va au trésor : les enchères retirent donc de l'argent de la circulation.
- Une offre dans les 10 dernières secondes prolonge la vente : personne ne gagne au clic de dernière seconde.
- `weight` — fréquence du lot (`0` — à la main seulement), `maps` — où. Un lot peut être des objets ou des commandes : clé, rang, animal.
- Le serveur est tombé en plein milieu ? L'offre est rendue au démarrage suivant.

<p align="center"><img src="images/gallery/1.5.1-contracts-auction.png" alt="Contrats, enchères en direct, cadeaux (1.5.1)" width="800"></p>

<a id="my-stats"></a>
## 43. Mes stats : `/mystats` (1.5.1)

D'où vient l'argent et où il va : aujourd'hui, 7 ou 30 jours, avec barres, principales sources et dépenses. Les boutons changent la monnaie et la carte. Chaque opération reste dans `/history`.

- Les remboursements ne sont pas des revenus : une enchère dépassée ou une commande fermée réduit seulement la dépense.
- Les admins voient tout le monde : `/mystats Steve month anarchy` (`ibeconomy.mystats.others`).

<p align="center"><img src="images/gallery/1.5.1-stats.png" alt="Mes statistiques : jour, semaine, mois (1.5.1)" width="800"></p>

<a id="gifts"></a>
## 44. Cadeaux de la boutique de dons (1.5.1)

Clic droit sur un article de `/donateshop` ou « Offrir à un ami » dans la fenêtre d'achat, puis choisis une tête ou saisis un pseudo. Tu paies, l'ami reçoit.

- Ami hors ligne : le cadeau arrive à la connexion. Article lié à une carte : il attend là-bas.
- S'il a déjà le rang ou si l'article n'est pas pour son rang, l'argent revient à celui qui offre.
- Ce qui ne peut pas être offert : `donation-shop.gifts.not-for-gift: [vip-30]`.

<a id="case-editor"></a>
## 45. Caisses à la souris : `/ibe editor` → Caisses (1.5.1)

Toutes tes caisses s'ouvrent aussitôt ; l'éditeur écrit dans le même `cases/cases-templates.yml` que les commandes. **Exemple :** ouvre la caisse → bouton de carte en haut → Anarchie → « Lots propres : partir de zéro » → clic sur un lingot de netherite de ton inventaire → bouton « + Argent » → `5000`. L'Anarchie a ses deux lots, la clé et le prix restent communs.

- Un clic sur un objet de ton inventaire l'ajoute avec enchantements et nom ; tu le gardes.
- Sur un lot : clic +1, clic droit −1 au poids, Shift+clic — autre rareté, Shift+clic droit — nombre exact ou suppression. La vraie chance en % s'affiche aussitôt.
- Boutons du haut : argent, rang, clé, totem, niveaux, commande. En bas : prix sans clé et clé nécessaire ou non.
- Une nouvelle caisse se crée au même endroit ; pour la poser sur un bloc : `/ibcase create spawn1 event`.

**Le bouton de carte en mots simples.** Imagine qu'une caisse a une feuille avec ses lots. D'habitude, il y en a une seule pour tout le serveur : la fenêtre l'appelle **« toutes les cartes »**. Si tu la changes, les lots changent partout. Si tu n'as pas besoin de lots différents selon la carte, ne touche pas à ce bouton.

Mais une carte peut avoir sa propre feuille. **Exemple :** la caisse contient un diamant et des élytres, et sur Anarchie tu veux de la TNT.

1. Ouvre la caisse et appuie sur le bouton de carte jusqu'à « Anarchie ». Le cadre devient gris : elle n'a pas encore de feuille, il y tombe la même chose que partout.
2. Appuie en bas sur « Lots propres pour Anarchie : partir de zéro ». Le cadre devient violet : cette feuille ne vaut que pour Anarchie.
3. Clique sur la TNT de ton inventaire. C'est fait.

| Où la caisse est ouverte | Ce qui tombe |
|---|---|
| Anarchie | TNT |
| Survie, Virus et toutes les autres | le diamant ou les élytres |

La clé et le prix sont les mêmes sur toutes les cartes.

**Retirer un lot sur une seule carte.** Par exemple, la pomme dorée ne doit pas tomber sur Virus mais rester ailleurs :

1. Ouvre la caisse et appuie sur le bouton de carte jusqu'à « Virus ».
2. Appuie en bas sur le bouton vert « Lots propres pour Virus : prendre une copie ». Virus a maintenant les mêmes lots, mais ils se modifient à part ; le cadre devient violet.
3. Maj+clic droit sur la pomme → « Supprimer » (Maj+clic).
4. C'est tout, ferme la fenêtre. **Rien à enregistrer : chaque clic est écrit aussitôt.** Vérifie : pas de pomme sur Virus, elle est toujours dans « toutes les cartes ».

Quel bouton choisir : le **vert « prendre une copie »** — pour changer ou retirer quelques lots ; **« partir de zéro »** — quand la carte a besoin de lots tout à fait différents.

**Tous les boutons de la fenêtre de caisse**

| Bouton | Ce qu'il fait |
|---|---|
| **Carte** | À qui est la feuille ouverte. **Toutes les cartes** — les mêmes lots partout ; une carte par son nom — seulement là. Clic — la suivante, puis de nouveau « toutes les cartes » |
| **Lots propres : prendre une copie / partir de zéro** (cadre gris) | Donne à la carte sa propre feuille : avec les mêmes lots, pour en changer quelques-uns, ou vide. Tant qu'elle est vide, il tombe la même chose que partout |
| **De nouveau les mêmes lots que partout** | Maj+clic supprime la feuille propre de la carte |
| **+ Argent, + Rang, + Clé, + Totem, + Niveaux, + Commande** | Ajoute un lot qui n'est pas un objet ; la valeur s'écrit dans le chat : `500`, `25 rubies`, `7d`. Une commande peut avoir un nom après la barre : `give %player% diamond 5 \| &b5 diamants` |
| **Un lot** | Le poids et la vraie chance : 60 + 30 + 10 donnent 60%, 30% et 10% |
| **Prix sans clé** | Ce que coûte l'ouverture sans clé. `0` — pas avec de l'argent |
| **S'ouvre avec une clé : oui** | Une clé ouvre la caisse, l'argent aussi s'il y a un prix |
| **S'ouvre avec une clé : non** | Les clés ne marchent pas : argent ou gratuit après un délai (`free-every-hours`) |

<p align="center"><img src="images/gallery/1.5.1-case-editor.png" alt="L'éditeur et les caisses à la souris (1.5.1)" width="800"></p>

<a id="doctor"></a>
## 46. Vérifier les réglages : `/ibe doctor` (1.5.1)

Lit tes réglages et dit ce qui ne va pas et comment corriger. **Ne change rien.** Aussi en bouton dans l'éditeur.

- Boucles d'argent : un objet s'achète moins cher qu'il ne se vend, sur chaque carte, entre marchands, menus et `/sell`, y compris par l'artisanat.
- Mondes sans carte, mauvais noms de carte dans les listes, fichiers yml cassés avec le numéro de ligne.
- Lots et récompenses invalides : clé, rang, monnaie, objet ou commande absents.

<a id="shop-import"></a>
## 47. Boutiques de ShopGUI+ et EconomyShopGUI (1.5.1)

Mets leur dossier dans `plugins/` (le plugin peut être retiré) et lance la commande : d'abord un aperçu, rien n'est écrit avant confirmation. Chaque section devient un menu à pages dans `menus/`, plus un menu avec toutes les sections.

```text
/ibe import shopgui
/ibe import economyshopgui
/ibe confirm
/ibmenus open shopgui
```

- Les prix sont calculés à l'unité et arrondis contre le joueur. Les articles vendus plus cher qu'achetés sont en rouge : corrige-les avant l'ouverture.
- Objets enchantés ou nommés, potions, générateurs et commandes sont ignorés et listés.
- Ton `prices.yml`, tes marchands et tes menus ne changent pas. Pour ouvrir avec `/shop`, ajoute `command: shop` dans `menus/shopgui.yml`.

<a id="web-manage"></a>
## 48. Gestion depuis le site et rapport Discord (1.5.1)

**Les deux sont désactivés par défaut.** `web-panel.manage.enabled: true` ajoute au panneau la page « Gérer » : donner ou retirer de l'argent, changer les prix `/sell`, activer des fonctions.

- Qui connaît le token pourrait modifier l'économie : protège le panneau par HTTPS ou un pare-feu. `max-amount` limite une opération.
- Chaque action est notée dans `admin-actions.log` avec l'IP et dans le `/history` du joueur.

**Rapport quotidien** (`daily-report.enabled: true`, webhook Discord requis) : une fois par jour — combien d'argent existe, combien a été créé et détruit, sources principales et plus riches. `/ibe report` l'affiche, `/ibe report discord` l'envoie.

<a id="wipe-schedule"></a>
## 49. Wipe d'argent planifié (1.5.1)

**Désactivé par défaut. Remet les soldes à zéro, pas les mondes ni les objets.** C'est le même wipe que `/ibe reset` : sauvegarde, saison au temple de la renommée (l'hologramme des saisons passées continue), remise à zéro, puis les prix des meilleurs.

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

- Les joueurs sont prévenus un jour, une heure, 10 minutes et une minute avant (`warn-minutes`).
- Impossible de faire passer de l'argent : commandes, offres, dépôts et primes sont d'abord rendus puis remis à zéro avec le reste, et les anciens chèques de la carte ne valent plus (`seasons.clear-frozen`). Cela vaut aussi pour `/ibe reset` manuel.
- Si le serveur était éteint à l'heure dite, le wipe a lieu si moins de 6 heures ont passé, sinon il attend la date suivante.
- Essaie d'abord sur une copie du serveur. La date est donnée par `%ibeco_wipe_date%` et `%ibeco_wipe_time%`.

<a id="v151-files"></a>
## 50. Fichiers en dossiers, hologrammes, placeholders

Depuis la 1.5.1, les fichiers sont rangés dans des dossiers. **Ils se déplacent seuls** au premier démarrage, leur contenu ne change pas ; `FILES.txt` indique où se trouve quoi.

**Rien à faire à la main et rien ne se perd.** Tu remplaces le jar et démarres le serveur ; le plugin crée les dossiers et range chaque fichier. Tes prix, marchands, caisses, kits, hologrammes et toutes les lignes modifiées restent tels quels : seul l'emplacement change. Les soldes (`data.db`), `config.yml`, `currencies/`, `lang/` et `menus/` ne bougent pas. Modifie désormais les fichiers à leur nouvelle place.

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

Un fichier mis à l'ancien endroit est déplacé aussi. S'il existe aux deux endroits, le nouveau est utilisé et la console le signale. Pour revenir à la 1.5.0, restaure une copie du dossier.

Nouveaux hologrammes et boutons. Au hub, ajoute une carte : l'hologramme montre et ouvre cette carte :

```text
/ibholo create ct contracts anarchy
/ibholo create ac achievements survival
/ibholo create la liveauction
/ibholo create b1 button collections:survival
/npc command add ibeconomy open <p> contracts:anarchy
[action] achievements   [action] collections:survival   [action] contracts   [action] liveauction   [action] mystats
```

<p align="center"><img src="images/gallery/1.5.1-holograms.png" alt="Hologrammes : contrats, succès, enchères en direct (1.5.1)" width="800"></p>

| Placeholder | Ce qu'il affiche |
|---|---|
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Succès obtenus et total ; avec une carte à la fin, ceux de cette carte |
| `%ibeco_title%` · `%ibeco_title_<map>%` | Le titre choisi |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | Le premier contrat en cours : objet, remis, quantité, pourcentage, temps, récompense, ta part (`mine`) |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Enchères en direct : lot, offre, meneur, temps, carte, temps avant les prochaines |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Argent du jour, de la semaine ou du mois : `in`, `out`, `net` (aussi `_formatted`, `_short`) |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Date du prochain wipe planifié et temps restant |

<a id="all-lists"></a>
## 51. Toutes les commandes, permissions et placeholders

Les listes complètes du plugin au même endroit.

<details>
<summary><b>Commandes joueurs</b></summary>

| Commande | Alias | Effet | Permission |
|---|---|---|---|
| `/balance [joueur] [monnaie]` | `bal`, `money` | Solde sur la carte actuelle ; avec une monnaie, sur toutes les cartes | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <joueur> <montant> [monnaie]` | | Virement. Les gros montants demandent confirmation | `ibeconomy.pay` |
| `/pay * <montant>` | | Payer tous les joueurs en ligne | `ibeconomy.pay.all` |
| `/baltop [monnaie] [carte] [page] [text]` | `balancetop`, `moneytop` | Joueurs les plus riches (menu ou chat). Dans n'importe quel ordre : `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text` ; `text` — dans le chat au lieu du menu | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Accepter ou refuser les virements | `ibeconomy.paytoggle` |
| `/withdraw <montant> [monnaie]` | `banknote` | Faire un chèque | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <montant\|all>\|upgrade\|info]` | | Banque ; sans argument, ouvre le menu | `ibeconomy.bank` |
| `/exchange <de> <vers> <montant> [carte]` | `convert` | Changer des monnaies | `ibeconomy.exchange` |
| `/payrequest <joueur> <montant> [monnaie]` | `requestmoney` | Demander un paiement (boutons Payer / Refuser) | `ibeconomy.payrequest` |
| `/history [monnaie] [page] [pay\|bank\|shop\|earn\|game\|admin\|other] [chat]` | `transactions` | Ton historique dans un menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Comptes partagés : `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Commande d'une monnaie supplémentaire (définie dans son fichier) | `ibeconomy.balance` |
| `/withdraw <montant> [monnaie] <joueur>` | | Chèque nominatif : seul ce joueur peut l'encaisser | `ibeconomy.banknote.personal` |
| `/loan [take <montant>\|repay [montant\|all]]` | `credit` | Prêt | `ibeconomy.loan` |
| `/termdeposit [open <plan> <montant>\|close <n°>]` | `term` | Dépôts à terme | `ibeconomy.termdeposit` |
| `/ibmenu` · `/ibmenu admin` | — | Menu principal avec toutes les fonctions (fenêtre en 1.21.6+, sinon coffre) · Section admin du menu principal | `ibeconomy.menu` · `ibeconomy.menu.admin` |
| `/ibmenus [open <menu> [player]\|list\|reload]` | `cmenu` | Menus personnalisés de `menus/` : open, list, reload | `ibeconomy.menus.admin` |
| `/jobs [join\|quit <job>]` | `job` | Métiers : menu, embauche, démission | `ibeconomy.jobs` |
| `/booster [buy <id>]` · `/booster give\|clear <player>` | `boosters`, `boost` | Boosters de gains : menu, achat ; admin give/clear | `ibeconomy.booster` · `ibeconomy.booster.admin` |
| `/ibstatue podium\|set\|move\|remove\|list` | `ibstatues` | Statues du top : podium, set, move, remove, list | `ibeconomy.statues.admin` |
| `/ibkit [kit]` | — | Prendre un kit ; sans nom — vos kits | `ibeconomy.kit` |
| `/ibkits list\|give\|reset\|reload\|import` | `joinkits` | Kits : list, give, reset, reload, import cmi | `ibeconomy.kits.admin` |
| `/daily` | `reward` | Récompense quotidienne | `ibeconomy.daily` |
| `/lottery [buy [nombre] [carte]]` | `lotto` | Loterie | `ibeconomy.lottery` |
| `/bounty [list\|set <joueur> <montant>\|<joueur>]` | `hunt` | Primes | `ibeconomy.bounty` |
| `/casino [<jeu>\|stats [joueur]]` | | Le menu du casino : neuf jeux, un clic en ouvre un ; `stats` — vos résultats | `ibeconomy.casino` |
| `/coinflip [<montant> [heads\|tails]]` · `<joueur> <montant>` · `accept\|deny <joueur>` · `cancel` · `toggle` · `stats` | `cf` | Pile ou face : tableau de paris et défis | `ibeconomy.casino.coinflip` |
| `/jackpot [montant]` · `/rps <joueur> <montant>` · `accept\|deny <joueur>` | `jp` | Jackpot (cagnotte commune), pierre-feuille-ciseaux | `ibeconomy.casino.jackpot`, `.rps` |
| `/crash [montant [auto]]` · `cashout` · `/roulette [<red\|black\|green> <montant>]` | | Crash, roulette | `ibeconomy.casino.crash`, `.roulette` |
| `/mines [montant [mines]]` · `/tower [montant [easy\|medium\|hard]]` · `/blackjack [montant]` | `bj` | Mines, tour, blackjack contre le serveur | `ibeconomy.casino.mines`, `.tower`, `.blackjack` |
| `/sell [hand\|all\|<objet>]` · `/worth [objet]` | | Vendre des objets au serveur, voir les prix | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop [carte|boutique [carte]]` | `dshop` | Boutique de dons | `ibeconomy.shop` |
| `/subscriptions` | `subs` | Vos paiements récurrents | `ibeconomy.subscriptions` |
| `/coins withdraw <montant>` · `deposit [hand\|all]` | `coin` | Pièces physiques | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <montant>]` | `cbank` | Banque du clan (retrait : chef uniquement) | `ibeconomy.clanbank` |
| `/pay` |  | Sans arguments : menu avec les têtes des joueurs en ligne → montant → confirmation | `ibeconomy.pay` |
| `/trade <joueur>` · `accept` · `deny` | `ibtrade` | Échange sécurisé d'objets et d'argent | `ibeconomy.trade` |
| `/halloffame <carte> [saison]` · `/baltop <carte> season [n]` | `hof`, `seasons` | Classements des saisons passées | `ibeconomy.halloffame` |
| `/mapmoney [<depuis>] <vers> <montant>` | `movemoney` | Déplacer votre argent vers une autre carte (frais, un sens) | `ibeconomy.mapmoney` |
| `/realty [list\|buy\|rent\|extend\|my\|info\|sell\|tp] <région>` | `estate`, `houses` | Acheter ou louer des régions WorldGuard | `ibeconomy.realty` |
| `/goal` · `give <objectif> <montant>` | `goals`, `crowdfund` | Objectifs du serveur | `ibeconomy.goal` |
| `/referral <joueur>` | `ref`, `invitedby` | Indiquer qui vous a invité | `ibeconomy.referral` |
| `/insurance [buy <jours>]` | `insure` | Assurance contre la perte à la mort | `ibeconomy.insurance` |
| `/lend <joueur> <montant> <pourcentage> <jours>` · `accept` · `deny` · `repay` · `list` | `p2ploan` | Prêts entre joueurs | `ibeconomy.lend` |
| `/promo <code>` | `promocode` | Utiliser un code promo | `ibeconomy.promo` |
| `/ibcase [keys\|history]` | `cases`, `crates` | Vos clés de coffres et derniers prix | `ibeconomy.case.use` |
| `/ah` | `auction` | Les enchères de votre carte (menu) | `ibeconomy.auction` |
| `/ah sell <prix> [quantité] [monnaie]` · `/ah bid <départ> [monnaie]` | | Vendre l'objet en main · enchère avec offres | `ibeconomy.auction` |
| `/ah player <pseudo>` · `/ah search <texte>` · `/ah my` · `/ah help` | | Lots d'un joueur · recherche · vos lots · aide | `ibeconomy.auction` |
| `/ibmail` · `/ibmail send <joueur> [note]` | `mail`, `parcels` | Boîte aux lettres · envoyer l'objet en main | `ibeconomy.auction` |
| `/orders [map]` · `/orders create <item\|hand> <amount> <price> [currency]` · `my` · `search <text>` | `order` | Commandes d'achat : menu · créer · les vôtres · chercher | `ibeconomy.orders` |
| `/market [map]` · `/market buy <item> <n>` · `/market sell <item> <n\|all>` |  | Bourse avec graphiques · acheter · vendre | `ibeconomy.market` |
| `/clan` · `create <name> <tag>` · `list` · `join` · `leave` · `invite` · `accept` · `deny` · `kick` · `role` · `transfer` · `bank` · `chest` · `home` · `sethome` · `delhome` · `chat` · `tag` · `levels` · `settings` · `rename` · `desc` · `log` · `top` · `disband` · `base` · `tasks` · `boost` · `salary` · `bonus` · `ally` · `unally` · `war` · `fame` | `clans` | Clans : menu, création, adhésion, rôles, banque, stock, base, tag, tops | `ibeconomy.clan` |
| `/cc [text]` | `clanchat` | Chat du clan | `ibeconomy.clan` |
| `/ac <text>` | — | Message au clan et à ses alliés | `ibeconomy.clan` |
| `/dmarket [map]` · `player` · `search` · `my` | `rubymarket` | Marché de dons : objets contre rubis | `ibeconomy.dmarket` |
| `/dmarket sell <price> [amount]` |  | Vendre en rubis l'objet en main | `ibeconomy.dmarket` |
| `/topkills [day\|week\|wipe\|all] [map\|server]` · `/toponline` | `killtop`, `playtop` | Top kills · top temps de jeu | `ibeconomy.playertops` |
| `/ah prices [item]` |  | Historique des prix des enchères | `ibeconomy.auction` |
| `/findshop [item\|hand]` · `/myshops` | `shops` | Trouver une boutique sur la carte · vos boutiques | `ibeconomy.findshop` |
| `/sellchest` · `/sellchest buy` · `/sellwand buy` |  | Votre limite et vos coffres · acheter coffre ou bâton | `ibeconomy.sellchest` |
| `/cmdprices` |  | Commandes payantes et prix | `ibeconomy.commandcost.list` |
| `/vote` · `/vote top` |  | Sites de vote, vos votes · les meilleurs | `ibeconomy.vote` |
| `/achievements [map]` | `ach` | Objectifs récompensés sur ta carte | `ibeconomy.achievements` |
| `/collections [map]` | `collection` | Collections de ta carte : remettre des objets | `ibeconomy.collections` |
| `/contracts [map]` | `contract` | Contrats du serveur sur ta carte | `ibeconomy.contracts` |
| `/bid` · `/bid <amount>` | `liveauction` | Enchères en direct : ouvrir, enchérir | `ibeconomy.auction.live` |
| `/mystats [day\|week\|month] [map]` | `moneystats` | Tes revenus et dépenses en barres | `ibeconomy.mystats` |
| `/quests` | `tasks` | Quêtes du jour et de la semaine | `ibeconomy.quests` |
| `/path [carte]` (1.5.7) | `newbie` | Le parcours du débutant : étapes et récompenses | `ibeconomy.path` |
| `/moveitems [carte]` (1.5.8) | `itemmove` | Transférer des objets entre Anarchies | `ibeconomy.moveitems` |
| `/arena [id]` (1.6.0) | | fenêtre des arènes ; `/arena pvp-1` — directement dans celle-ci | `ibeconomy.arena` |
| `/arena leave` (1.6.0) | | sortir de l'arène | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` (1.6.0) | | top des combattants de l'arène | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | | comme `/arena` : fenêtre des arènes ; `/pvp pvp-1` — directement dans celle-ci, `/pvp leave` — sortir | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` (1.6.0) | | duels : la fenêtre ou le défi direct | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | | duel avec un kit du serveur : vos affaires sont rangées puis rendues | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | | duel pour l'argent avec ses affaires, chacun garde son inventaire | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | | duel pour tout : la mise et tout l'inventaire du perdant | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` (1.6.0) | | accepter le défi, refuser | `ibeconomy.duel` |
| `/duel test [arena]` (1.6.0) | | un admin essaie seul l'arène de duels : points et tableau, sans mise ; sortir : `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` (1.6.0) | | êtes-vous en combat, protection de débutant | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` (1.6.0) | | couper et remettre son PvP | `ibeconomy.pvp.toggle` |
| `/mapevents` (1.6.0) | | événements de la carte : ce qui se passe et quand vient le suivant | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` (1.6.0) | | lancer ou arrêter un événement | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` (1.6.0) | | téléportation vers l'endroit, à environ 10 blocs | `ibeconomy.mapevents.admin` |
| `/contest` (1.6.0) | | concours en cours et vos points | `ibeconomy.contest` |
| `/courier` (1.6.0) | | prendre un colis | `ibeconomy.courier` |
| `/battleitems` (1.6.0) | | la liste des objets de combat et leurs recettes | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` (1.6.0) | | donner un objet à un joueur | `ibeconomy.battleitems.admin` |
| `/trap` (1.6.0) | | la recette et l'usage du piège | `ibeconomy.trap` |
| `/trap give <player> [amount]` (1.6.0) | | donner le piège à un joueur | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` (1.6.0) | | récupérer une copie complète ; annuler | `ibeconomy.admin` |
| `/ibe restore mysql [nom]` (1.6.0) | | restaurer les fichiers depuis la copie dans MySQL ; sans nom — la liste | `ibeconomy.admin` |
| `/pass` | `battlepass` | Pass de saison | `ibeconomy.pass` |
| `/events` | `ecoevents` | Événements économiques : en cours, horaire, bonus | `ibeconomy.events` |
| `/ah <carte>` · `/quests <carte>` · `/pass <carte>` | | Ouvrir les enchères, quêtes, pass de cette carte (aussi depuis le hub) | |

</details>

<details>
<summary><b>Commandes admin</b></summary>

| Commande | Effet |
|---|---|
| `/eco give\|take\|set <joueur> <montant> [monnaie] [carte]` | Modifier un solde. Ajoute `order:<id>` pour les boutiques de dons : une même commande n'est jamais livrée deux fois |
| `/eco reset <joueur> [monnaie] [carte]` | Revenir au solde de départ |
| `/eco history <joueur> [pay\|bank\|shop\|earn\|game\|admin] [page] [monnaie]` | Historique |
| `/eco audit [24h] [pay\|bank\|shop\|earn\|game\|admin\|other] [>sum] [currency] [page]` (1.6.2) | Les dernières opérations de **tous les joueurs** : par durée, par genre (`pay` `bank` `shop` `earn` `game` `admin` `other`), à partir d'une somme. Un clic ouvre l'historique du joueur |
| `/eco audit top [24h] [currency]` (1.6.2) | Qui a reçu le plus d'argent du serveur |
| `/rubies give\|take\|set <joueur> <montant>` | Pareil pour une monnaie supplémentaire |
| `/ibeconomy reload` | Recharger la config, les monnaies et les textes |
| `/ibeconomy info` · `currencies` · `groups` | État, liste des monnaies, liste des cartes |
| `/ibeconomy network` | Le réseau : quels serveurs tournent |
| `/ibeconomy reset <monnaie> <carte\|all> <montant> [--force]` | Wipe d'une monnaie sur une carte. Les monnaies protégées demandent `--force` |
| `/ibeconomy startbalance <monnaie> <carte> <montant\|default>` | Solde de départ des nouveaux joueurs sur une carte |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Importer les soldes (CMI, XConomy et TNE depuis leur base SQLite) |
| `/ibeconomy import sqlite` | Déplacer tout de `data.db` vers MySQL |
| `/contracts start <preset\|random> [map]` · `/contracts stop <id>` · `/bid start <lot\|random> [map]` · `/bid stop` · `/achievements reset <player> [map]` | Lancer ou arrêter un contrat ou des enchères ; réinitialiser les succès |
| `/ibeconomy doctor` · `/ibeconomy report [discord]` · `/ibeconomy import shopgui\|economyshopgui` | Vérifier les réglages ; rapport d'économie ; importer des boutiques |
| `/ibeconomy hide\|unhide <joueur>` | Cacher un joueur du classement |
| `/ibeconomy players` | Menu admin : joueurs → soldes, clic pour donner ou retirer ; « ← Retour » revient à la liste des joueurs ; le bouton carte choisit où vont les dollars (jamais le hub) |
| `/ibeconomy menu` (1.6.2) | Ouvrir le menu de la carte où vous êtes, comme `/ibm` |
| `/ibeconomy update` | Chercher une nouvelle version tout de suite |
| `/ibeconomy welcome [joueur]` | Afficher l'accueil à la connexion |
| `/ibeconomy backup` · `backups` · `restore <fichier>` | Sauvegardes |
| `/ibeconomy freeze\|unfreeze <joueur>` · `frozen` | Protection : geler l'argent d'un joueur |
| `/ibeconomy confirm` · `cancel` | Confirmer ou annuler un wipe, un import ou une restauration |
| `/eco undo <n°>` | Annuler une opération (`#n°` de `/eco history`) ; un virement revient à l'expéditeur. `/eco undo <joueur>` affiche ses dernières opérations ; les lignes de `/eco history` sont cliquables |
| `/eco stats [jours]` | Statistiques de l'économie : totaux, argent créé et retiré par type |
| `/treasury` · `give <joueur> <montant> [monnaie] [carte]` · `take <montant> [monnaie] [carte]` · `add <montant> [monnaie] [carte]` | Trésor du serveur |
| `/toprewards` | Récompenses du top : périodes, prix, temps restant |
| `/toprewards payout <période>` | Verser les récompenses du top maintenant et lancer une nouvelle période |
| `/ibtrader holo <id\|all> <setting> <value>` · `/ibcase holo` · `/ibstatue holo` | Étiquette d'un PNJ, d'une caisse ou d'une statue déjà posés |
| `/clanadmin list \| info \| rename \| leader \| kick \| xp \| bank \| vault \| log \| freeze \| delete \| spy \| base <tag> [remove] [map] \| point create\|delete\|list` | Gérer n'importe quel clan |
| `/privat` · `info` · `add\|remove <joueur>` · `list` · `view` · `menu` · `toggle` | Protections par bloc |
| `/privat repair` · `upgrade` · `shield <heures>` · `hide` · `holo [on\|off]` · `effects` · `shop` · `sethome` | Protection : réparer, bouclier, cachée, effets, boutique |
| `/phome [n]` · `/privat home [n]` | Téléportation vers votre protection |
| `/privat give <joueur> <type> [nombre]` · `delete` · `list <joueur>` · `cleanup [180] [map] [confirm]` | Admin : protections |
| `/lottery draw` | Tirer la loterie maintenant |
| `/loan info <joueur>` · `forgive <joueur>` | Voir ou annuler le prêt d'un joueur |
| `/ibeconomy open <joueur> <action>` | Ouvrir un menu pour un joueur : `bank`, `top`, `shop`, `daily`, `lottery`, `realty`, `exchange`, `trader:<id>`, `case:<id>`, `casino:<jeu>`, `command:...` et plus (PNJ d'autres plugins, boutons) |
| `/ibholo create [nom] <modèle> [argument]` · `templates` · `set` · `text` · `move` · `delete` · `list` · `refresh` | Hologrammes à partir de 67 modèles : tops, mine, objectif, loterie, trésor, événement, panneau, solde personnel, boutons ; animations, taille, fond, action au clic (aussi `/ibe holo`) |
| `/ibtrader create <id> [modèle\|mob] [carte]` · `presets` · `additem` · `addcommand` · `addtrade` · `set` · `move` · `list` · `info` · `open` · `delete` | Marchands PNJ : boutique contre de l'argent, fenêtre du villageois, employés qui ouvrent des menus |
| `/ibcase create <id> <template> [carte]` · `delete` · `list` · `templates` · `givekey <player> <template> [n] [virtual\|item]` · `takekey` · `givetotem` · `additem` · `open` · `addprize` · `template create\|set\|map\|removeitem\|delete\|info` | Coffres : poser sur un bloc, donner des clés et totems, ajouter des prix |
| `/slots create <id>` · `delete <id>` · `list` | Machines à sous : le bloc regardé devient une machine |
| `ibtopup <joueur> <montant> [id-paiement]` | Recharge de dons depuis la console ou un site ; un même id de paiement n'est jamais livré deux fois |
| `/ibeconomy reset ...` (1.2.0) | Avant la remise à zéro : sauvegarde de tous les soldes et classement de la carte enregistré comme saison |
| `/realty add <région> sale <prix> [monnaie] [monde]` · `add <région> rent <prix> <jours> ...` · `remove\|free <région>` · `cleanup [180] [map] [confirm]` | Mettre des régions WorldGuard sur le marché, les retirer, expulser |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Mines qui se remplissent |
| `/goal create <id> <montant> [nom]` · `addcmd <id> <commande>` · `clearcmd` · `delete` · `reset <objectif>` | Lancer un objectif depuis le jeu (game/goals.yml), ajouter des commandes, supprimer, relancer |
| `/ah admin list [joueur]` · `/ah admin remove <id>` · `/ah admin clear <joueur>` | Lots aux enchères : liste · en retirer un · retirer tous ceux d'un joueur |
| `/pass addxp <joueur> <xp>` | Donner de l'XP de pass |
| `/ibe setup` · `/ibe editor` · `/ibe language <auto\|ru\|en…>` | Assistant de configuration · éditeur |
| `/ibe search <mot>` · `/ibe find` (1.5.7) | Rechercher dans les réglages |
| `/path start\|stop [joueur]` (1.5.7) | Recommencer le parcours ou le retirer |
| `/sellchest give <player> [n]` · `/sellwand give <player> [uses]` | Donner un coffre vendeur · un bâton (0 — illimité) |
| `/vote test <player>` | Vote de test |
| `/autobalance` · `run` · `reset` | Auto-équilibrage : rapport · calculer · retour à 100% |
| `/dupecheck` · `/dupecheck <player>` | Alertes de dupe · objets de valeur d'un joueur |

`/ibeconomy` s'écrit aussi `/ibe` ou `/ibeco`. Chaque action admin est écrite dans `admin-actions.log`.

</details>

<details>
<summary><b>Toutes les permissions</b></summary>

| Permission | Par défaut | Signification |
|---|---|---|
| `ibeconomy.balance` | tous | `/balance` |
| `ibeconomy.balance.others` | tous | Voir le solde des autres |
| `ibeconomy.pay` | tous | `/pay` |
| `ibeconomy.baltop` | tous | `/baltop` |
| `ibeconomy.paytoggle` | tous | `/paytoggle` |
| `ibeconomy.banknote` | tous | `/withdraw` |
| `ibeconomy.bank` | tous | `/bank` |
| `ibeconomy.exchange` | tous | `/exchange` |
| `ibeconomy.payrequest` | tous | `/payrequest` |
| `ibeconomy.history` | tous | `/history` |
| `ibeconomy.account` | tous | `/account` |
| `ibeconomy.pay.all` | op | `/pay *` |
| `ibeconomy.eco` | op | `/eco` et sous-commandes admin des commandes de monnaie |
| `ibeconomy.eco.history` | op | `/eco history` |
| `ibeconomy.eco.audit` | op | `/eco audit` (1.6.2) |
| `ibeconomy.admin` | op | `/ibeconomy` et tout ce qui précède |
| `ibeconomy.protection.alerts` | op | Recevoir les alertes de protection |
| `ibeconomy.protection.bypass` | personne | Jamais gelé automatiquement |
| `ibeconomy.bypass.tax` | personne | Pas de taxe de virement |
| `ibeconomy.bypass.cooldown` | personne | Pas de délai entre virements |
| `ibeconomy.bypass.playtime` | op | Peut envoyer de l'argent avant `pay.min-playtime-minutes` |
| `ibeconomy.top.exempt` | personne | Jamais affiché dans le classement |
| `ibeconomy.banknote.personal` | tous | Chèques nominatifs |
| `ibeconomy.loan` · `termdeposit` · `daily` · `lottery` · `bounty` · `coinflip` | tous | Commandes joueur 1.1 |
| `ibeconomy.sell` · `worth` · `shop` · `subscriptions` · `coins` · `clanbank` | tous | Commandes joueur 1.1 |
| `ibeconomy.eco.undo` · `eco.stats` | op | `/eco undo`, `/eco stats` |
| `ibeconomy.treasury` · `treasury.manage` | op | Voir et gérer le trésor |
| `ibeconomy.loan.admin` · `lottery.admin` | op | `/loan info\|forgive`, `/lottery draw` |
| `ibeconomy.open` | op | `/ibeconomy open` |
| `ibeconomy.tax.exempt` | personne | Pas d'impôt sur la fortune |
| `ibeconomy.deathloss.exempt` | personne | Pas de perte d'argent à la mort |
| `ibeconomy.bounty.exempt` | personne | Aucune prime possible sur ce joueur |
| `ibeconomy.bypass.paylimit` | personne | Pas de limite quotidienne de virements |
| `ibeconomy.daily.vip` · `daily.premium` | personne | Multiplicateurs de la récompense quotidienne (`daily.multipliers`, toute permission possible) |
| `ibeconomy.trade` | tous | `/trade` |
| `ibeconomy.sign.use` | tous | Utiliser les panneaux de boutique |
| `ibeconomy.sign.create.trade` | tous | Créer son propre panneau `[Trade]` |
| `ibeconomy.sign.create.buy` · `sign.create.sell` | op | Créer les panneaux serveur `[Buy]` et `[Sell]` |
| `ibeconomy.sign.create.sellall` | op | Créer des panneaux `[SellAll]` (tout vendre en un clic) |
| `ibeconomy.sign.admin` | op | Ouvrir et casser les coffres et panneaux de boutique des autres |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.trader.admin` | op | `/ibtrader` |
| `ibeconomy.trader.remote` | false | 1.4.8 : ouvrir les marchands par les boutons de menu sans aller au PNJ (`…remote.<boutique>` — une boutique) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.trader.use` | tous | Commercer avec les marchands PNJ |
| `ibeconomy.case.admin` | op | `/ibcase` |
| `ibeconomy.case.use` | tous | Ouvrir les coffres |
| `ibeconomy.casino` · `casino.<jeu>` | tous | Le menu du casino et chaque jeu (`coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`) ; l'ancien `ibeconomy.coinflip` marche toujours |
| `ibeconomy.casino.admin` | op | `/slots create\|delete` |
| `ibeconomy.casino.unlimited` | personne | Pas de limite quotidienne au casino |
| `ibeconomy.jobs.vip` | personne | Plus de métiers à la fois |
| `ibeconomy.dupewatch.bypass` | personne | Non vérifié par la surveillance des duplications |
| `ibeconomy.update.notify` | op | Prévenu à la connexion d'une nouvelle version d'IB Economy |
| `ibeconomy.topup` | personne | `ibtopup` par un joueur (seulement avec `donations.console-only: false`) ; la console n'en a jamais besoin |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | tous | Commandes joueur de la 1.2.0 et gains |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free\|cleanup`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | tous | `/toprewards` (1.2.1) |
| `ibeconomy.clan` | tous | `/clan`, `/cc` — clans et chat du clan |
| `ibeconomy.clan.admin` | OP | `/clanadmin` — gérer n'importe quel clan, lire les chats |
| `ibeconomy.dmarket` | tous | `/dmarket` — marché de dons |
| `ibeconomy.playertops` | tous | `/topkills`, `/toponline` — top kills et top temps de jeu |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | tous | protections, `/phome` |
| `ibeconomy.privat.admin` | op | donner, supprimer, ouvrir et casser toute protection |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | personne | plus de protections : `privat.limit.5` — 5 par carte |
| Toute permission de `playtime-rewards.rewards.<nom>.permission` (exemple `ibeconomy.reward.vip`) | personne | Cette récompense de temps de jeu (avec `mode: best` la plus grande gagne) |
| `ibeconomy.earn.vip` | personne | Bonus sur l'argent des monstres et du minerai (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | personne | Non vérifié par la protection anti-multicomptes |
| `ibeconomy.realty.unlimited` | personne | Pas de limite de régions |
| `ibeconomy.referral.late` | personne | `/referral` après `claim-within-minutes` |
| `ibeconomy.auction` | tous | `/ah` et `/ibmail` |
| `ibeconomy.auction.admin` | op | `/ah admin` |
| `ibeconomy.orders.admin` | op | Fermer les commandes d'achat des autres |
| `ibeconomy.findshop.teleport` | op | Se téléporter à une boutique depuis `/findshop` |
| `ibeconomy.sellchest` | tous | Acheter et utiliser le coffre vendeur et le bâton |
| `ibeconomy.sellwand.use` | opérateurs | Acheter et utiliser le bâton de vente |
| `ibeconomy.sellchest.admin` | op | Donner, ouvrir et casser tout coffre vendeur |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | false | Toutes les commandes gratuites · une commande gratuite |
| `ibeconomy.vote.admin` · `ibeconomy.autobalance` · `ibeconomy.dupewatch` | op | Votes de test · auto-équilibrage · détection de dupes |
| `ibeconomy.achievements` · `ibeconomy.collections` · `ibeconomy.contracts` · `ibeconomy.auction.live` · `ibeconomy.mystats` | tous | Commandes de la 1.5.1 pour les joueurs |
| `ibeconomy.contracts.admin` · `ibeconomy.achievements.admin` · `ibeconomy.mystats.others` | op | Contrats, réinitialisation des succès, stats des autres |
| `ibeconomy.quests` | tous | `/quests` |
| `ibeconomy.path` | tous | `/path` |
| `ibeconomy.moveitems` | tous | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | personne | `/moveitems`: sans limite par jour, personne ne l'a |
| `ibeconomy.arena` | tous | arènes : entrer, sortir, top |
| `ibeconomy.arena.bypass` | personne | entrer dans une arène fermée sans l'entrée |
| `ibeconomy.duel` | tous | duels avec mise |
| `ibeconomy.pvp` | tous | `/pvpmode` : combat et protection de débutant |
| `ibeconomy.pvp.toggle` | personne | `/pvpmode on` et `/pvpmode off`, il faut aussi `toggle.enabled` |
| `ibeconomy.combat.bypass` | admins | les commandes marchent en combat |
| `ibeconomy.mapevents` | tous | fenêtre des événements |
| `ibeconomy.mapevents.admin` | admins | `/mapevents start`, `stop` et `tp`, le bouton de téléportation dans le chat |
| `ibeconomy.contest` | tous | fenêtre du concours |
| `ibeconomy.courier` | tous | prendre des colis |
| `ibeconomy.battleitems` | tous | fabriquer, voir et utiliser les objets de combat |
| `ibeconomy.battleitems.admin` | admins | donner des objets de combat |
| `ibeconomy.trap` | tous | fabriquer, voir et utiliser le piège |
| `ibeconomy.trap.admin` | admins | donner le piège |
| `ibeconomy.pass` | tous | `/pass` |
| `ibeconomy.pass.admin` | op | `/pass addxp` |
| `ibeconomy.events` | tous | `/events` |

`ibeconomy.protection.alerts` (op) reçoit aussi les alertes multicomptes ; `ibeconomy.tax.exempt` exonère aussi de l'impôt sur le revenu.

Toutes les permissions admin de la 1.1 sont incluses dans `ibeconomy.admin`. Exemples LuckPerms : `/lp group default permission set ibeconomy.coinflip false` (désactiver une commande pour les joueurs), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Les joueurs normaux ne peuvent pas modifier le solde des autres : toute commande qui le fait demande `ibeconomy.eco` ou `ibeconomy.admin`.

**Masquer les admins du classement.** Donnez `ibeconomy.top.exempt` à un joueur ou à un groupe : il disparaît de tous les classements (`/baltop`, menu du classement, placeholders du classement et panel web). Son argent n'est pas touché et ses propres commandes de solde fonctionnent normalement. Exemple pour LuckPerms : `/lp group admin permission set ibeconomy.top.exempt true`. Retirez la permission (ou mettez-la à `false`) et le joueur revient dans le classement dès qu'il se connecte ou ouvre `/baltop`. Attention : `*` inclut aussi cette permission, donc un owner avec `*` est masqué ; pour rester visible, définissez-la explicitement : `/lp group owner permission set ibeconomy.top.exempt false`.

</details>

<a id="all-placeholders"></a>

<details>
<summary><b>Tous les placeholders</b></summary>

| Placeholder | Valeur | Exemple |
|---|---|---|
| `%ibeco_balance%` | Monnaie principale sur la carte actuelle | `%ibeco_balance%` → 1500.5 |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` | `%ibeco_balance_formatted%` → 1 500.50$<br>`%ibeco_balance_short%` → 1.5k$ |
| `%ibeco_balance_<monnaie>%` | Autre monnaie, ex. `%ibeco_balance_rubies%` | `%ibeco_balance_rubies%` → 25<br>`%ibeco_balance_rubies_formatted%` → 25♦ |
| `%ibeco_balance_<monnaie>_<carte>%` | Solde sur une carte donnée | `%ibeco_balance_dollars_anarchy_formatted%` → 3 120.00$ |
| `%ibeco_top_<monnaie>_<n>_name%` · `_value` · `_value_formatted` | Place `n` du classement | `%ibeco_top_dollars_1_name%` → Steve<br>`%ibeco_top_dollars_1_value%` → 98000<br>`%ibeco_top_dollars_1_value_formatted%` → 98 000.00$ |
| `%ibeco_top_<monnaie>_position%` | Place du joueur | `%ibeco_top_dollars_position%` → 4 |
| `%ibeco_currency_<monnaie>_symbol%` · `_name` · `_plural` | Noms de la monnaie | `%ibeco_currency_dollars_symbol%` → $<br>`%ibeco_currency_dollars_name%`<br>`%ibeco_currency_dollars_plural%` |
| `%ibeco_group%` | Carte actuelle | `%ibeco_group%` → Survival |
| `%ibeco_server_total_<monnaie>%` | Tout l'argent d'une monnaie sur le serveur | `%ibeco_server_total_dollars_short%` → 2.4M$ |
| `%ibeco_paytoggle%` | Si les virements sont acceptés | `%ibeco_paytoggle%` → true |
| `%ibeco_treasury%` · `%ibeco_treasury_<monnaie>[_<carte>]%` | Argent du trésor | `%ibeco_treasury_formatted%` → 54 000.00$<br>`%ibeco_treasury_dollars%`<br>`%ibeco_treasury_dollars_anarchy%` |
| `%ibeco_toprewards_<période>_left%` | Temps avant le versement des récompenses du top (`week`, `month`) | `%ibeco_toprewards_week_left%` → 2d 5h<br>`%ibeco_toprewards_month_left%` |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Protections : nombre, limite, raid en cours | `%ibeco_privat_count%` → 2<br>`%ibeco_privat_limit%` → 3<br>`%ibeco_privat_raid%` → false |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | La protection où se trouve le joueur | `%ibeco_privat_here_owner%` → Steve<br>`%ibeco_privat_here_type%`<br>`%ibeco_privat_here_hp%` → 8<br>`%ibeco_privat_here_max%` → 10<br>`%ibeco_privat_here_shield%` → 1h 20m |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Prêt : dette, temps restant, `true/false` | `%ibeco_loan_debt%` → 550<br>`%ibeco_loan_due%` → 2d 5h<br>`%ibeco_loan_overdue%` → false |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Dépôts à terme : nombre et total | `%ibeco_terms_count%` → 1<br>`%ibeco_terms_total%` → 5000 |
| `%ibeco_bounty%` | Prime sur le joueur | `%ibeco_bounty_formatted%` → 1 000.00$ |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Récompense quotidienne | `%ibeco_daily_streak%` → 5<br>`%ibeco_daily_ready%` → true<br>`%ibeco_daily_next%` → 3h 10m |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Loterie | `%ibeco_lottery_pot_formatted%` → 12 000.00$<br>`%ibeco_lottery_tickets%` → 5<br>`%ibeco_lottery_next%` → 6h 15m |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Banque du clan | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_balance_formatted%` → 250 000.00$ |
| `%ibeco_pay_left[_<monnaie>]%` | Montant encore envoyable aujourd'hui | `%ibeco_pay_left%` → 40000<br>`%ibeco_pay_left_rubies%` → ∞ |
| `%ibeco_balances%` · `%ibeco_balances_<monnaie>%` | Argent de chaque carte sur une ligne (sans `join-message.hide-maps`) | `%ibeco_balances%` → Survival: 12 450$ · Anarchy: 3 120$<br>`%ibeco_balances_dollars%`<br>`%ibeco_balances_short%` → Survival: 12.4k$ · Anarchy: 3.1k$ |
| `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` | Joueurs en ligne : total · chaque carte sur une ligne (sans `no-income-maps`) · sur une carte | `%ibeco_online%` → 17<br>`%ibeco_online_maps%` → Anarchy 5 • Survival 12<br>`%ibeco_online_anarchy%` → 5 |
| `%ibeco_bank%` · `%ibeco_bank_<carte>%` | Épargne en banque | `%ibeco_bank_formatted%` → 5 000.00$<br>`%ibeco_bank_survival_formatted%` |
| `%ibeco_season_<carte>%` · `%ibeco_hof_<carte>_<place>_name%` · `_value` | Saisons : dernier numéro ; classement de la dernière saison | `%ibeco_season_anarchy%` → 3<br>`%ibeco_hof_anarchy_1_name%` → Steve<br>`%ibeco_hof_anarchy_1_value_formatted%` → 98 000.00$<br>`%ibeco_season_all%`<br>`%ibeco_hof_all_1_name%`<br>`%ibeco_hof_all_1_value%` |
| `%ibeco_mine_<mine>_reset%` · `%ibeco_mine_<mine>_left%` | Mine : temps avant remplissage, % restant | `%ibeco_mine_iron_reset%` → 12m<br>`%ibeco_mine_iron_left%` → 64 |
| `%ibeco_earned_hour%` | Gagné avec les monstres et le minerai cette heure | `%ibeco_earned_hour%` → 350 |
| `%ibeco_goal_<objectif>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Objectif du serveur | `%ibeco_goal_fountain_percent%` → 40<br>`%ibeco_goal_fountain_collected%` → 40000<br>`%ibeco_goal_fountain_target%` → 100000<br>`%ibeco_goal_fountain_left%` → 60000<br>`%ibeco_goal_fountain_name%`<br>`%ibeco_goal_fountain_mine%` → 500 |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Invités, comptés | `%ibeco_referrals%` → 3<br>`%ibeco_referrals_paid%` → 2 |
| `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` · `%ibeco_cases_opened%` | Toutes les clés virtuelles / clés physiques dans l'inventaire / les deux ; `_<modèle>` à la fin — une caisse : `%ibeco_case_keys_legendary%`. Caisses ouvertes | `%ibeco_case_keys%` → 4<br>`%ibeco_case_keys_items%` → 1<br>`%ibeco_case_keys_total%` → 5<br>`%ibeco_case_keys_legendary%` → 2<br>`%ibeco_case_keys_items_legendary%`<br>`%ibeco_case_keys_total_legendary%`<br>`%ibeco_cases_opened%` → 31 |
| `%ibeco_insurance%` · `%ibeco_insured%` | Assurance : temps restant, `true/false` | `%ibeco_insurance%` → 3d 4h<br>`%ibeco_insured%` → true |
| `%ibeco_debt%` · `%ibeco_lent%` | Dû à des joueurs, dû à vous | `%ibeco_debt%` → 0<br>`%ibeco_lent%` → 1000 |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Régions possédées, offres libres | `%ibeco_realty_owned%` → 1<br>`%ibeco_realty_free%` → 6 |
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Casino, tous les jeux : manches, victoires, défaites, % de victoires, misé, profit | `%ibeco_casino_played%` → 120<br>`%ibeco_casino_won%` → 55<br>`%ibeco_casino_lost%` → 65<br>`%ibeco_casino_winrate%` → 45<br>`%ibeco_casino_wagered%` → 24000<br>`%ibeco_casino_profit%` → -1500 |
| `%ibeco_casino_<jeu>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Pareil pour un jeu | `%ibeco_casino_crash_played%`<br>`%ibeco_casino_crash_won%`<br>`%ibeco_casino_crash_lost%`<br>`%ibeco_casino_crash_winrate%`<br>`%ibeco_casino_crash_wagered%`<br>`%ibeco_casino_crash_profit%` |
| `%ibeco_casino_<jeu>_plays_left%` · `%ibeco_casino_loss_left%` | Parties restantes aujourd'hui · combien on peut encore perdre (`∞` — sans limite) | `%ibeco_casino_crash_plays_left%` → 12<br>`%ibeco_casino_loss_left%` → ∞ |
| `%ibeco_casino_top_<jeu\|all>_<n>_name%` · `_value` | Top du casino par profit | `%ibeco_casino_top_crash_1_name%` → Steve<br>`%ibeco_casino_top_crash_1_value%`<br>`%ibeco_casino_top_all_1_name%`<br>`%ibeco_casino_top_all_1_value%` |
| `%ibeco_casino_top_map_<carte\|all>_<n>_name%` · `_value` | Top d'une carte par profit (tous les jeux) ; `all` — toutes les cartes | `%ibeco_casino_top_map_anarchy_1_name%`<br>`%ibeco_casino_top_map_anarchy_1_value%`<br>`%ibeco_casino_top_map_all_1_name%` |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Paris pile ou face ouverts, le plus gros | `%ibeco_coinflip_open%` → 3<br>`%ibeco_coinflip_biggest%` → 5000 |
| `%ibeco_jackpot_pot[_<carte>]%` · `_players` · `_left` · `_chance` · `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Jackpot : cagnotte, joueurs, secondes avant le tirage, votre chance % ; dernier gagnant et cagnotte | `%ibeco_jackpot_pot%` → 4500<br>`%ibeco_jackpot_pot_anarchy%`<br>`%ibeco_jackpot_players%` → 3<br>`%ibeco_jackpot_left%` → 25<br>`%ibeco_jackpot_chance%` → 33<br>`%ibeco_jackpot_last_winner%` → Steve<br>`%ibeco_jackpot_last_pot%` |
| `%ibeco_crash_multiplier[_<carte>]%` · `_state` · `_players` · `_left` · `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash : multiplicateur, état, joueurs, secondes avant le départ ; derniers résultats | `%ibeco_crash_multiplier%` → 1.84<br>`%ibeco_crash_multiplier_anarchy%`<br>`%ibeco_crash_state%`<br>`%ibeco_crash_players%` → 2<br>`%ibeco_crash_left%` → 8<br>`%ibeco_crash_history%`<br>`%ibeco_crash_last%` → 2.31 |
| `%ibeco_roulette_left[_<carte>]%` · `_players` · `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Roulette : secondes avant le tour, joueurs ; derniers numéros, dernier numéro et couleur | `%ibeco_roulette_left%` → 20<br>`%ibeco_roulette_left_anarchy%`<br>`%ibeco_roulette_players%` → 4<br>`%ibeco_roulette_history%`<br>`%ibeco_roulette_last%` → 17<br>`%ibeco_roulette_last_color%` |
| `%ibeco_auction_lots%` · `%ibeco_auction_limit%` | Vos lots · votre limite | `%ibeco_auction_lots%` → 2<br>`%ibeco_auction_limit%` → 5 |
| `%ibeco_clan_tag%` · `%ibeco_clan_tag_%` · `%ibeco_clan_tag_plain%` | Tag dans le style choisi ; avec une espace après ; sans couleurs | `%ibeco_clan_tag%` → [WOLF]<br>`%ibeco_clan_tag_%` → [WOLF]<br>`%ibeco_clan_tag_plain%` → WOLF |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` · `_level%` · `_members%` · `_online%` · `_xp%` · `_place%` · `_kills%` · `_rubies%` | Nom, rôle, niveau, membres, en ligne, XP, place, kills, rubis du clan | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_role%`<br>`%ibeco_clan_level%` → 3<br>`%ibeco_clan_members%` → 8<br>`%ibeco_clan_online%` → 2<br>`%ibeco_clan_xp%` → 3400<br>`%ibeco_clan_place%` → 1<br>`%ibeco_clan_kills%` → 57<br>`%ibeco_clan_rubies%` → 120 |
| `%ibeco_clan_wins%` · `_losses%` · `_allies%` · `_war%` · `_war_score%` · `_booster%` · `_base_level%` · `_base_hp%` · `_points%` | Guerres gagnées et perdues, alliés, ennemi actuel, score, booster, niveau et solidité de la base, points | `%ibeco_clan_wins%` → 4<br>`%ibeco_clan_losses%` → 1<br>`%ibeco_clan_allies%` → 2<br>`%ibeco_clan_war%` → FOX<br>`%ibeco_clan_war_score%`<br>`%ibeco_clan_booster%`<br>`%ibeco_clan_base_level%` → 2<br>`%ibeco_clan_base_hp%`<br>`%ibeco_clan_points%` → 1 |
| `%ibeco_clantop_<level\|money\|kills\|wins>_<n>_<name\|tag\|value>[_<map>\|_all]%` | place 1 d'un top : `level`, `money`, `kills`, `wins` ; une carte ou `all` à la fin | `%ibeco_clantop_level_1_name%` → Wolves<br>`%ibeco_clantop_level_1_tag%`<br>`%ibeco_clantop_level_1_value%`<br>`%ibeco_clantop_money_1_name_anarchy%`<br>`%ibeco_clantop_kills_2_name_all%`<br>`%ibeco_clantop_wins_1_value%` |
| `%ibeco_dmarket_lots%` · `%ibeco_dmarket_limit%` · `%ibeco_dmarket_total%` (`_<map>`, `_all`) | Vos lots au marché de dons · votre limite · lots de la carte (avec une carte à la fin, la sienne ; `all`, toutes) | `%ibeco_dmarket_lots%` → 1<br>`%ibeco_dmarket_limit%` → 5<br>`%ibeco_dmarket_total%` → 14<br>`%ibeco_dmarket_total_anarchy%`<br>`%ibeco_dmarket_total_all%` |
| `%ibeco_kills_day%` · `%ibeco_playtime_day%` | Vos kills et votre temps : `day`, `week`, `wipe`, `all` (une carte peut suivre) | `%ibeco_kills_day%`<br>`%ibeco_kills_week%`<br>`%ibeco_kills_wipe%`<br>`%ibeco_kills_all%`<br>`%ibeco_kills_week_anarchy%`<br>`%ibeco_kills_all_server%`<br>`%ibeco_playtime_day%`<br>`%ibeco_playtime_week%`<br>`%ibeco_playtime_wipe%`<br>`%ibeco_playtime_all%`<br>`%ibeco_playtime_all_server%` |
| `%ibeco_topkills_week_1_name%` · `%ibeco_topkills_week_1_value%` · `%ibeco_toponline_week_1_name%` · `_value%` | Une place du classement : nom ou valeur (une carte peut suivre) | `%ibeco_topkills_week_1_name%` → Steve<br>`%ibeco_topkills_week_1_value%` → 34<br>`%ibeco_topkills_week_1_name_anarchy%`<br>`%ibeco_toponline_week_1_name%` → Alex<br>`%ibeco_toponline_week_1_value%`<br>`%ibeco_toponline_all_1_name_server%` |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Objets au courrier · `true`/`false` | `%ibeco_auction_mail%` → 3<br>`%ibeco_auction_has_mail%` → true |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Lots sur votre carte · sur toutes les cartes | `%ibeco_auction_total%` → 42<br>`%ibeco_auction_all%` → 80 |
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` · `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Quêtes faites · données (jour, semaine) | `%ibeco_quests_daily_done%` → 2<br>`%ibeco_quests_daily_total%` → 3<br>`%ibeco_quests_weekly_done%` → 1<br>`%ibeco_quests_weekly_total%` → 3 |
| `%ibeco_pass_level%` · `%ibeco_pass_max%` · `%ibeco_pass_xp%` · `%ibeco_pass_season%` | Pass de saison : niveau · dernier niveau · XP · saison | `%ibeco_pass_level%` → 12<br>`%ibeco_pass_max%` → 30<br>`%ibeco_pass_xp%`<br>`%ibeco_pass_season%` → 1 |
| `%ibeco_event_active%` · `%ibeco_event_on%` · `%ibeco_event_left%` · `%ibeco_event_next%` · `%ibeco_event_next_in%` | Événement économique : en cours · `true`/`false` · temps restant · prochain · temps jusqu'à lui | `%ibeco_event_active%`<br>`%ibeco_event_on%` → true<br>`%ibeco_event_left%` → 45m<br>`%ibeco_event_next%`<br>`%ibeco_event_next_in%` → 3h |
| `%ibeco_auction_total_<carte>%` · `%ibeco_auction_map_<carte>%` · `%ibeco_quests_daily_done_<carte>%` · `%ibeco_pass_level_<carte>%` (aussi `_xp_`, `_max_`) · `%ibeco_quests_map%` · `%ibeco_pass_map%` | La même chose pour une carte ; le nom de la carte | `%ibeco_auction_total_anarchy%`<br>`%ibeco_auction_map_anarchy%` → Anarchy<br>`%ibeco_quests_daily_done_anarchy%`<br>`%ibeco_pass_level_anarchy%`<br>`%ibeco_pass_xp_anarchy%`<br>`%ibeco_pass_max_anarchy%`<br>`%ibeco_quests_map%`<br>`%ibeco_pass_map%` |
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Vos commandes · celles de la carte · toutes | `%ibeco_orders_mine%` → 2<br>`%ibeco_orders_total%` → 15<br>`%ibeco_orders_all%` → 30 |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Prix d'un objet, évolution sur un jour, achat et vente | `%ibeco_market_diamond%` → 100<br>`%ibeco_market_diamond_change%` → +4.2%<br>`%ibeco_market_diamond_buy%`<br>`%ibeco_market_diamond_sell%` |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Vos boutiques · vides · toutes | `%ibeco_shops_mine%` → 3<br>`%ibeco_shops_empty%` → 1<br>`%ibeco_shops_total%` → 25 |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Coffre vendeur : reste du jour, limite, vendu (aussi `_formatted`, `_short`), nombre de coffres | `%ibeco_sellchest_left_formatted%`<br>`%ibeco_sellchest_limit_formatted%`<br>`%ibeco_sellchest_sold_formatted%`<br>`%ibeco_sellchest_count%` → 1 |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Votes · jours d'affilée · objectif commun : actuel, but, reste | `%ibeco_votes_total%` → 12<br>`%ibeco_votes_streak%` → 3<br>`%ibeco_votes_party%` → 20<br>`%ibeco_votes_party_goal%` → 50<br>`%ibeco_votes_party_left%` → 30 |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Prix d'une commande · revenus après auto-équilibrage, % | `%ibeco_command_price_home%` → 50<br>`%ibeco_autobalance%` → 90 |
| `%ibeco_jobs%` · `%ibeco_job_<job>_level%` · `%ibeco_job_<job>%` | Tes métiers · niveau dans un métier · `true` si tu l'as | `%ibeco_jobs%`<br>`%ibeco_job_miner_level%` → 4<br>`%ibeco_job_miner%` → true |
| `%ibeco_booster%` · `%ibeco_booster_left%` · `%ibeco_booster_global%` · `%ibeco_booster_global_left%` · `%ibeco_booster_total%` | Ton booster, temps restant · celui du serveur · multiplicateur total | `%ibeco_booster%` → x2<br>`%ibeco_booster_left%` → 40m<br>`%ibeco_booster_global%`<br>`%ibeco_booster_global_left%`<br>`%ibeco_booster_total%` → x2 |
| `%ibeco_kit_<kit>%` · `%ibeco_kit_<kit>_ready%` | Temps avant de reprendre le kit · `true`/`false` | `%ibeco_kit_starter%` → 5h 20m<br>`%ibeco_kit_starter_ready%` → false |
| `%ibeco_daily_next_milestone%` | Le prochain jour avec bonus de série | `%ibeco_daily_next_milestone%` → 7 |
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Succès obtenus et total ; avec une carte à la fin, ceux de cette carte | `%ibeco_achievements_done%` → 4<br>`%ibeco_achievements_total%` → 10<br>`%ibeco_achievements_done_anarchy%`<br>`%ibeco_collections_done%` → 1<br>`%ibeco_collections_total%`<br>`%ibeco_collections_done_anarchy%` |
| `%ibeco_title%` · `%ibeco_title_<map>%` | Le titre choisi | `%ibeco_title%`<br>`%ibeco_title_anarchy%` |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | Le premier contrat en cours : objet, remis, quantité, pourcentage, temps, récompense, ta part (`mine`) | `%ibeco_contract_item%`<br>`%ibeco_contract_done%`<br>`%ibeco_contract_amount%`<br>`%ibeco_contract_percent%`<br>`%ibeco_contract_time%`<br>`%ibeco_contract_reward%`<br>`%ibeco_contract_mine%`<br>`%ibeco_contract_percent_anarchy%` |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Enchères en direct : lot, offre, meneur, temps, carte, temps avant les prochaines | `%ibeco_live_auction_item%`<br>`%ibeco_live_auction_price%`<br>`%ibeco_live_auction_player%`<br>`%ibeco_live_auction_time%`<br>`%ibeco_live_auction_map%`<br>`%ibeco_live_auction_next%`<br>`%ibeco_live_auction_active%` |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Argent du jour, de la semaine ou du mois : `in`, `out`, `net` (aussi `_formatted`, `_short`) | `%ibeco_mystats_day_in%`<br>`%ibeco_mystats_day_out%`<br>`%ibeco_mystats_day_net%`<br>`%ibeco_mystats_week_in%`<br>`%ibeco_mystats_week_out%`<br>`%ibeco_mystats_week_net%`<br>`%ibeco_mystats_month_in%`<br>`%ibeco_mystats_month_out%`<br>`%ibeco_mystats_month_net%`<br>`%ibeco_mystats_week_net_formatted%` |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Date du prochain wipe planifié et temps restant | `%ibeco_wipe_date%`<br>`%ibeco_wipe_time%` → 5d 3h |

Les placeholders d'argent acceptent aussi `_formatted` et `_short` à la fin.

</details>

---

---

---

---

---

<a id="v152"></a>
## 52. Marché de dons, top kills et temps de jeu, étiquettes (1.5.2)

<a id="donation-market"></a>
### Marché de dons : `/dmarket`

Les joueurs se vendent des objets contre la monnaie de don (rubis). Les enchères `/ah` restent en argent du jeu, les prix ne se mélangent pas.

```
/dmarket
/dmarket sell 50
/dmarket sell 50 16
/dmarket my
/ibholo create dmarket
/ibholo create button dmarket
```

Prix fixe seulement, sans enchère. Chaque carte a son marché : les objets ne changent pas de carte. Achats et invendus attendent dans `/ibmail`. Les lots en rubis des enchères arrivent ici tout seuls. Pour vendre à nouveau en rubis aux enchères : `donation-market.enabled: false` et `rubies` dans `auction.currencies`.

**Les objets identiques ne s'entassent plus.** Chaque objet apparaît une fois avec le nombre de lots et les prix à l'unité. Un clic ouvre une fenêtre avec toutes les offres de cet objet de différents joueurs ; Retour ramène à la même page. `group-items: false` dans `auction` ou `donation-market` montre tous les lots mélangés, et un clic sur un objet répété ouvre la même fenêtre. Le joueur peut changer sa vue avec un bouton du menu.

<p align="center"><a href="images/gallery/1.5.2-dmarket.png"><img src="images/gallery/1.5.2-dmarket.png" alt="Le marché de don : menu, hologramme et bouton" width="800"></a><br><sub>Le marché de don : menu, hologramme et bouton</sub></p>

<a id="player-tops"></a>
### Top kills et top temps de jeu

Chaque carte compte le sien : aujourd'hui, cette semaine, depuis le dernier wipe et depuis toujours. Le compte démarre à l'installation de la 1.5.2.

```
/topkills
/topkills week
/toponline day anarchy
/ibholo create kills-top
/ibholo create online-top anarchy
```

Non comptés : la même victime pendant 30 minutes, les joueurs sur la même IP, plus de 5 minutes AFK, le hub. Tout se règle dans `player-tops`.

**Tout le serveur.** Écrivez `all` à la place d'une carte et l'hologramme réunit toutes les cartes : kills et temps de jeu depuis toujours ne sont jamais effacés par les wipes ; l'argent est la somme actuelle de toutes les cartes, une carte remise à zéro en sort. Le panthéon de tout le serveur compte combien de fois un joueur a été 1er, 2e et 3e, toutes saisons et cartes confondues. Les prix restent par carte. Placeholders : `server` à la place de la carte (`%ibeco_kills_all_server%`), `%ibeco_hof_all_1_name%`, `%ibeco_hof_all_1_value%`, `%ibeco_season_all%`.

```
/ibholo create kills-top all
/ibholo create online-top all
/ibholo create top all
/ibholo create halloffame all
/baltop all
/topkills all server
/halloffame all
```

**[→ Hologrammes de tout le serveur (all)](#holo-all)**

<a id="activity-rewards"></a>
### Prix de ces classements

Pour la journée (à minuit), la semaine (nuit de dimanche à lundi) et à la fin du wipe d'une carte : planifié ou par `/ibe reset`. Les trois premiers gagnent ; le tableau en hologramme montre le premier prix et suit la configuration.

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

**Mise à jour depuis une ancienne version ?** Ces prix sont d'abord désactivés, pour que le plugin ne distribue pas de rubis sans vous. Vérifiez les montants, mettez `top-rewards.activity.enabled: true` et tapez `/ibe reload` (ou `/ibe editor` → Fonctions).

<p align="center"><a href="images/gallery/1.5.2-tops.png"><img src="images/gallery/1.5.2-tops.png" alt="Tableau des prix, top temps de jeu, panthéon, tops des clans" width="800"></a><br><sub>Tableau des prix, top temps de jeu, panthéon, tops des clans</sub></p>

<a id="labels"></a>
### Étiquettes au-dessus des PNJ, caisses et statues

Toute étiquette peut être changée ou masquée, même sur un PNJ posé depuis longtemps. Tout marche sans elle. Noms : `/ibtrader list`, `/ibcase list`, `/ibstatue list`.

```
/ibtrader holo miner off                      # rien au-dessus du PNJ
/ibtrader holo miner title                    # le nom seul, avec reflets et fond (1.5.6)
/ibtrader holo miner name                     # l'étiquette normale du jeu (une couleur)
/ibtrader holo miner height 0.5               # plus haut (avec un moins, plus bas)
/ibtrader holo miner scale 1.3                # plus grand
/ibtrader holo miner background #A0103010     # fond personnel ; none — sans fond
/ibtrader holo miner text &6&lORE\n&7SELL ME  # texte personnel, \n — nouvelle ligne
/ibtrader holo miner default                  # de nouveau l'aspect normal
/ibcase holo spawn off
/ibstatue holo anarchy height 0.3
```

Tous à la fois : `all` à la place du nom. Caisses et statues ont les mêmes réglages (sauf `name`) : `on`, `off`, `height`, `x`, `z`, `scale`, `background`, `width`, `text`, `default`. L'éditeur de caisses a un bouton avec un panneau. Pour les marchands, tout `/ibholo set` marche aussi : `icon`, `padding`, `facing`, `line-spacing`...

<a id="progress-bar"></a>
### Barre de progression

`▰▰▰▰▰▰▱▱▱▱ 60%` — La même partout : quêtes, succès, contrats, collections, pass, objectifs et hologrammes. Symboles, couleurs et longueur sont dans `progress-bar`.

<a id="clan-system"></a>
## 53. Clans (1.5.2 → 1.5.3)

Les joueurs se regroupent en clans. Un clan est unique pour tout le serveur : membres, rôles, niveau et rubis sont communs. La banque, le stock et les bases sont propres à chaque carte, donc l'argent et les objets ne changent jamais de carte.

Les clans s'activent ou se désactivent en bloc : `clan-system.enabled` dans `config.yml`, ou `/ibe editor` → Fonctions → Clans. Tout le reste (prix, rôles, niveaux, tags, wipe) est dans `clans/clans.yml` ; ensuite `/ibe reload`.

> [!NOTE]
> **Un autre plugin de clans sur le serveur ?** Avec SimpleClans, UltimateClans, Towny, Factions, Lands et d'autres, les clans intégrés restent éteints d'eux-mêmes et `/clanbank` marche avec ce plugin comme avant. Pour utiliser quand même les clans intégrés : `clan-system.provider: own`.

### Pour commencer

```
/clan create Wolves WOLF                # créer un clan : le nom, puis un tag court
/clan list                              # trouver un clan et le rejoindre
/clan invite Steve                      # inviter un joueur
/clan accept                            # qui veut entrer
/clan                                   # le menu : tout est ici
/cc Hello!                              # un message au clan ; `/cc` seul — tous les messages y vont
/clan home · /clan sethome              # aller à la base du clan / la définir
/clan transfer · leave · disband        # transmettre le clan / partir / dissoudre
```

<p align="center"><a href="images/gallery/1.5.2-clans.png"><img src="images/gallery/1.5.2-clans.png" alt="Menu du clan, stockage et banque" width="800"></a><br><sub>Menu du clan, stockage et banque</sub></p>

<a id="clan-first-steps"></a>
### Votre premier clan, pas à pas

1. Allez sur une carte de jeu (pas au hub) et tapez `/clan create Wolves WOLF`. D'abord le nom, puis le tag court. Cela coûte 10 000 $ de cette carte.
2. Invitez un ami : `/clan invite Steve`. Il tape `/clan join Wolves`. Les autres vous trouvent dans `/clan list` et envoient une demande, visible dans `/clan` → Demandes.
3. Déposez de l'argent à la banque : `/clan bank deposit 1000`. Il reste sur cette carte.
4. Placez-vous là où sera la base du clan et tapez `/clan sethome`. Tout le monde peut alors utiliser `/clan home`.
5. Ouvrez le stockage avec `/clan chest` et mettez-y des objets comme dans un coffre normal.
6. Déposez des rubis avec `/clan bank rubies 100`, puis choisissez une couleur dans `/clan tag`. C'est prêt pour TAB et le chat.

<a id="clan-menu"></a>
### Tous les boutons du menu `/clan`

| | |
|---|---|
| **Clan (icône du haut)** | Chef, votre rôle, niveau, XP et place dans le top |
| **Membres** | Qui est dans le clan et en ligne. Le chef clique sur un joueur : changer le rôle, nommer chef, exclure |
| **Banque du clan** | Déposer, retirer, cotisation hebdomadaire, pourcentage des gains, journal |
| **Stockage du clan** | Le coffre commun de cette carte |
| **Base du clan** | Clic gauche : téléportation. Clic droit : la placer ici. Avec Shift : la deuxième base |
| **Niveaux du clan** | Ce que donne chaque niveau et ce qui rapporte de l'XP |
| **Tag et décorations** | Style du tag, icône, nouveau nom, deuxième base, le tout en rubis |
| **Tops des clans** | Par niveau, argent et victimes |
| **Chat du clan** | Bascule votre chat vers le clan et inversement, comme `/cc` |
| **Demandes** | Clic gauche : qui veut entrer. Clic droit : inviter un joueur |
| **Réglages du clan** | Adhésion, description, dégâts entre membres, rôles et droits, journal |
| **Base** | la terre protégée du clan sur une carte. [→](#clan-base) |
| **Tâches** | 3 tâches par semaine pour tout le clan. [→](#clan-tasks) |
| **Boosters** | plus d'argent pour tous pendant une heure. [→](#clan-boost) |
| **Alliances** | jusqu'à 3 clans amis et un chat commun. [→](#clan-allies) |
| **Guerres** | une guerre avec de l'argent en jeu. [→](#clan-war) |

### Rôles

| | Adjoint | Officier | Membre | Novice |
|---|:---:|:---:|:---:|:---:|
| Déplacer les objets du stock | ✔ | ✔ | ✔ | — |
| Inviter et accepter | ✔ | ✔ | — | — |
| Exclure les rôles inférieurs | ✔ | ✔ | — | — |
| Retirer de l'argent de la banque | ✔ | ✔ | — | — |
| Définir la base du clan | ✔ | — | — | — |
| Réglages du clan | ✔ | — | — | — |
| Changer les rôles inférieurs | ✔ | — | — | — |
| `withdraw-per-day` | 50 000 $ | 5 000 $ | 0 $ | 0 $ |

Le chef peut renommer les rôles et changer droits et limites par jour de son clan : `/clan settings` → Rôles. Un novice devient membre en 3 jours.

```
/clan role Steve officer
/clan kick Steve
```

### Niveaux

| Niveau | XP requise | Membres | Stock | Plafond de banque par carte |
|---|---|---|---|---|
| 1 | 0 | 5 | 9 | 250 000 $ |
| 2 | 1 000 | 7 | 18 | 500 000 $ |
| 3 | 3 000 | 10 | 27 | 1 000 000 $ |
| 4 | 7 000 | 12 | 36 | 2 000 000 $ |
| 5 | 15 000 | 15 | 45 | 4 000 000 $ |
| 6 | 30 000 | 20 | 54 | 10 000 000 $ |

L'XP vient des quêtes, kills, ventes, minerais, monstres et temps de jeu, au plus 100 par jour et par joueur. Plusieurs joueurs sur une IP comptent pour un. Un wipe ne remet jamais le niveau à zéro.

<a id="clan-bank"></a>
### Banque

On dépose et retire sur la carte où l'on se trouve. Chaque rôle a une limite par jour et tout est noté au journal. Les retraits comptent dans la limite de `/pay`.

```
/clan bank
/clan bank deposit 1000
/clan bank withdraw 1000
/clan bank pay Steve 500
/clan bank fee 200
/clan bank percent 5
/clan bank log
```

Le chef peut fixer une cotisation hebdomadaire sur une carte et un pourcentage des gains (0–10%). Le pourcentage est visible avant d'entrer.

### Rubis du clan

Tout membre peut déposer des rubis, mais **personne ne peut les retirer**, pas même le chef. Ils paient les styles de tag, l'icône, un nouveau nom et une seconde base. Si le clan est dissous, le reste revient aux donateurs.

```
/clan bank rubies 100
/clan tag
/clan rename Wolves WOLF
```

### Stock

Un coffre commun par carte. Pendant qu'une personne déplace des objets, les autres peuvent seulement regarder : rien ne se duplique. Le journal montre qui a mis et pris quoi. Billets et clés de caisses interdits.

```
/clan chest
```

<a id="clan-privat"></a>
### Ouvrir votre zone au clan

Placez-vous dans votre zone, ouvrez son menu et cliquez sur le bouton du clan. Un tableau s'ouvre : en haut les rôles du clan avec les noms des joueurs, à gauche les actions — portes, coffres, construction. Vert : autorisé, rouge : interdit ; un clic change l'état. Un clic sur un rôle change toute sa colonne, un clic sur une action toute la ligne. Si les coffres sont interdits, ce rôle ne peut pas non plus les casser. Qui quitte le clan perd l'accès aussitôt. La zone reste à vous. Cela marche là où se trouve votre bloc, pas à la base du clan.

<p align="center"><a href="images/gallery/1.5.2-clan-privat.png"><img src="images/gallery/1.5.2-clan-privat.png" alt="Vert : autorisé, rouge : interdit, séparément pour chaque rôle" width="480"></a><br><sub>Vert : autorisé, rouge : interdit, séparément pour chaque rôle</sub></p>

```
/privat clan
/privat clan doors
/privat clan chests officer
/privat clan build
/privat clan off
```

`doors` / `chests` / `build` / `off` — portes seulement / coffres aussi / tout / fermer

<a id="clan-tags"></a>
### Tags de clan

<p align="center"><a href="images/gallery/1.5.2-clan-tags.png"><img src="images/gallery/1.5.2-clan-tags.png" alt="Styles du tag, icône du clan et top dans le chat" width="800"></a><br><sub>Styles du tag, icône du clan et top dans le chat</sub></p>

Le chef choisit un style dans `/clan tag`. Un style acheté reste au clan pour toujours.

| id | | `format` | `price` |
|---|---|---|---|
| `plain` | Simple | `&8[&f%tag%&8]` | 0 |
| `green` | Vert | `&8[&a%tag%&8]` | 0 |
| `blue` | Bleu | `&8[&b%tag%&8]` | 0 |
| `red` | Rouge | `&8[&#FF0000%tag%&8]` | 0 |
| `yellow` | Jaune | `&8[&e%tag%&8]` | 0 |
| `orange` | Orange | `&8[&#FF8800%tag%&8]` | 50 |
| `pink` | Rose | `&8[&#FF6EC7%tag%&8]` | 50 |
| `purple` | Violet | `&8[&#A020F0%tag%&8]` | 50 |
| `lime` | Citron vert | `&8[&#7CFF00%tag%&8]` | 50 |
| `navy` | Bleu foncé | `&8[&#3B5BFF%tag%&8]` | 50 |
| `gold` | Or | `&8[{gradient:#FFE29A,#FFB300}%tag%&8]` | 100 |
| `fire` | Feu | `&8[{gradient:#FFD166,#FF3D00}%tag%&8]` | 100 |
| `ocean` | Océan | `&8[{gradient:#67E8F9,#2563EB}%tag%&8]` | 100 |
| `emerald` | Émeraude | `&8[{gradient:#BBF7D0,#16A34A}%tag%&8]` | 100 |
| `amethyst` | Améthyste | `&8[{gradient:#F0ABFC,#7C3AED}%tag%&8]` | 100 |
| `ruby` | Rubis | `&8[{gradient:#FF8A8A,#C00000}%tag%&8]` | 100 |
| `sunset` | Coucher de soleil | `&8[{gradient:#FFB347,#FF3E8A}%tag%&8]` | 100 |
| `candy` | Bonbon | `&8[{gradient:#FF9AD5,#9AD5FF}%tag%&8]` | 100 |
| `ice` | Glace | `&8[{gradient:#FFFFFF,#38BDF8}%tag%&8]` | 100 |
| `toxic` | Toxique | `&8[{gradient:#EAFF00,#2ECC40}%tag%&8]` | 100 |
| `silver` | Argent | `&8[{gradient:#FFFFFF,#8A8A8A}%tag%&8]` | 100 |
| `rainbow` | Arc-en-ciel (animé) | `&8[{wave:#FF5A5A,#FFD93D,#4ADE80,#38BDF8,#C084FC}%tag%&8]` | 200 |
| `shine` | Éclat (animé) | `&8[{wave:#FFC93C,#FFF7D1}%tag%&8]` | 200 |
| `redrun` | Rouge (animé) | `&8[{wave:#FF0000,#FF9A9A}%tag%&8]` | 200 |
| `lava` | Lave (animé) | `&8[{wave:#FF0000,#FF8800,#FFD93D}%tag%&8]` | 200 |
| `wave` | Vague (animé) | `&8[{wave:#67E8F9,#2563EB}%tag%&8]` | 200 |
| `poison` | Poison (animé) | `&8[{wave:#EAFF00,#2ECC40}%tag%&8]` | 200 |
| `neon` | Néon (animé) | `&8[{wave:#FF00C8,#00E5FF}%tag%&8]` | 200 |
| `galaxy` | Galaxie (animé) | `&8[{wave:#7C3AED,#F0ABFC,#38BDF8}%tag%&8]` | 200 |

**Votre propre style.** Ouvrez `clans/clans.yml`, section `tag-styles`, copiez une ligne, changez l'id, `name`, `format` et `price`, puis `/ibe reload`. `%tag%` est le tag lui-même.

`&a` et `&#FF8800` — une couleur, `{gradient:#FFE29A,#FFB300}` — d'une couleur à l'autre, `{wave:#FF5A5A,#38BDF8}` — couleur animée (TAB et hologrammes). Dans le chat, une ligne envoyée ne bouge pas, mais chaque nouveau message a d'autres couleurs.

```yaml
tag-styles:
  mint: {name: "&aMint", format: "&8[{gradient:#D9FFF0,#34D399}%tag%&8]", price: 50}
```

<a id="clan-placeholders"></a>
**Placeholders pour TAB, chat et hologrammes**

| | |
|---|---|
| `%ibeco_clan_tag%` | le tag dans le style choisi, vide sans clan |
| `%ibeco_clan_tag_%` | le tag suivi d'une espace — à mettre juste avant le pseudo |
| `%ibeco_clan_tag_plain%` | le tag sans couleurs |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` | nom du clan et rôle du joueur |
| `%ibeco_clan_level%` · `%ibeco_clan_xp%` · `%ibeco_clan_place%` | niveau, XP, place parmi les clans |
| `%ibeco_clan_members%` · `%ibeco_clan_online%` · `%ibeco_clan_kills%` | membres, en ligne, joueurs tués |
| `%ibeco_clan_balance_formatted%` · `%ibeco_clan_rubies%` | banque de la carte où se trouve le joueur ; rubis du clan |
| `%ibeco_clantop_money_1_name%` · `_tag%` · `_value%` · `%ibeco_clantop_kills_1_name_anarchy%` | place 1 d'un top : `level`, `money`, `kills` ; une carte ou `all` à la fin |

<a id="clan-tab-chat"></a>
### Tag dans TAB et le chat, pas à pas

1. Installez PlaceholderAPI. Rien d'autre à télécharger : IB Economy ajoute lui-même ses placeholders.
2. **TAB :** ouvrez `plugins/TAB/groups.yml`, écrivez les lignes ci-dessous et lancez `/tab reload`. Si vos grades ont des préfixes LuckPerms, gardez les deux : d'abord le grade, puis le clan.

   ```yaml
   _DEFAULT_:
     tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
     tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
   ```

3. **CMI :** ouvrez `plugins/CMI/Settings/Chat.yml`. Mettez `%ibeco_clan_tag_%` juste avant `{displayName}` dans `GeneralFormat` et dans chaque ligne de `GroupFormat`, puis `/cmi reload`. Ajoutez seulement le tag, le reste de votre ligne ne change pas :

   ```yaml
   GeneralFormat: '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   GroupFormat:
     '1': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
     '2': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   ```

   Si le tag est seulement dans `GeneralFormat`, les joueurs des groupes de `GroupFormat` ne l'auront pas. C'est l'erreur la plus fréquente.
4. **Pas de plugin de chat :** mettez `tag.in-chat: true` dans `clans/clans.yml` et lancez `/ibe reload`. Avec CMI ou un autre plugin de chat, laissez `false`, sinon le tag peut apparaître deux fois.
5. **Vérifier :** `/papi parse me %ibeco_clan_tag_%` doit afficher votre tag. Sans clan, c'est vide, sans espace en trop.

### Classements des clans

Par niveau, banque et kills. `all` à la place d'une carte — tout le serveur.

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

### Ce que fait un wipe

Le wipe d'une carte (`/ibe reset` ou programmé) vide la banque, le stock et les bases du clan sur cette carte. Une copie du stock reste dans `backups/clans`. Le clan, le niveau, les rubis et les achats restent, les autres cartes ne changent pas. Tout se règle dans `wipe`.

<a id="clan-153"></a>
### Base, tâches, guerres et alliances (1.5.3)

Tout s'ouvre depuis `/clan`, deuxième rangée. Chaque partie a son interrupteur : `/ibe editor` → Fonctions → « Clans : … » ou `clan-system.<partie>.enabled` dans `clans/clan-system.yml`. Prix et durées sont dans `clans/clans.yml`.

<p align="center"><a href="images/gallery/1.5.3-clan-menu.png"><img src="images/gallery/1.5.3-clan-menu.png" alt="Menu du clan, rôles, tâches de la semaine et boosters" width="800"></a><br><sub>Menu du clan, rôles, tâches de la semaine et boosters</sub></p>

| | | |
|---|---|---|
| **Base** | `/clan base` | la terre protégée du clan sur une carte |
| **Tâches** | `/clan tasks` | 3 tâches par semaine pour tout le clan |
| **Boosters** | `/clan boost` | plus d'argent pour tous pendant une heure |
| **Salaires et primes** | `/clan salary` · `/clan bonus 500` | paiements depuis la banque du clan |
| **Alliances** | `/clan ally FOX` · `/ac Hi!` | jusqu'à 3 clans amis et un chat commun |
| **Guerres** | `/clan war FOX 20000` | une guerre avec de l'argent en jeu |
| **Points de capture** | `/clanadmin point create` | tenez un lieu et gagnez pour le clan |
| **Panthéon des clans** | `/clan fame` | les meilleurs clans des saisons passées |

<a id="clan-windows"></a>
### Fenêtres de saisie sur Minecraft 1.21.6+

En 1.21.6+ (serveur et client), les montants et les noms se saisissent dans une fenêtre Minecraft et non dans le chat. La valeur actuelle est déjà dans le champ, **Retour** ramène au menu du clan.

| | |
|---|---|
| **Une fenêtre s’ouvre pour** | créer et renommer le clan (nom et tag ensemble), description, nom et limite par jour d’un rôle, déposer, retirer, cotisation, pourcentage, rubis, salaire, prime, mise de guerre |
| **Toujours un coffre, quel que soit le réglage** | menu du clan, stockage, tags, droits des rôles, base, tâches, boosters, tops, choix d’un joueur ou d’un clan |

Sur les anciennes versions, sur Bedrock et avec un ancien client, rien ne change : coffre et chat. Pour saisir partout dans le chat, mettez ceci dans `interface/menu.yml`, puis `/ibe reload` :

```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  clan-dialogs: false
```

<a id="clan-base"></a>
### La base : le Cœur du clan

Le Cœur est un bloc de magnétite entouré d'une terre protégée, de la bedrock au ciel. Un clan peut avoir une base par carte. WorldGuard 7 est nécessaire.

<p align="center"><a href="images/gallery/1.5.3-clan-base.png"><img src="images/gallery/1.5.3-clan-base.png" alt="Le Cœur et son texte, achat de la base et bouclier" width="800"></a><br><sub>Le Cœur et son texte, achat de la base et bouclier</sub></p>

1. Réunissez 250 000 $ dans la banque de cette carte : `/clan bank deposit 250000`. L'argent d'une autre carte ne compte pas.
2. Placez-vous sur un sol plat, là où sera le Cœur. Aucune région étrangère à moins de 15 blocs.
3. Tapez `/clan base`, cliquez sur « Placer le Cœur ici » et confirmez. Seuls le chef et ses adjoints peuvent le faire.
4. C'est fait : les étrangers ne construisent pas et n'ouvrent pas les coffres. Si le clan n'avait pas de maison, elle est aussi placée ici.

| Niveau | Terre | Prix | Entretien par jour | Solidité |
|---|---|---|---|---|
| 1 | 31×31 | 250 000 $ | 5 000 $ | 10 |
| 2 | 41×41 | 500 000 $ | 8 000 $ | 15 |
| 3 | 51×51 | 1 000 000 $ | 12 000 $ | 20 |
| 4 | 61×61 | 2 000 000 $ | 20 000 $ | 25 |

- **Entretien** : pris dans la banque une fois par jour. Si elle est vide, la protection tient encore 7 jours et le clan est prévenu. Ensuite la terre est ouverte jusqu'au retour de l'argent.
- **Raids** : seulement sur les cartes de `raid-maps` (Anarchie par défaut). TNT, creepers, cristaux et withers à moins de 4 blocs enlèvent 1 point au Cœur. Si personne du clan n'est en ligne, un demi-point. Ailleurs, la base est indestructible. Les boutons bouclier et réparation y sont masqués. Les cartes `anarchy1`, `anarchy2` sont reconnues par le mot. [→](#several-anarchies)
- **Réparation** : 10 000 $, toute la solidité revient. Impossible pendant un raid.
- **Bouclier** : 5 000 $ par heure. Les explosions ne font rien et un mur empêche les étrangers d'entrer ; des particules le montrent de près. Par défaut, le clan a 12 heures de bouclier par jour, à prendre en plusieurs fois. [Deux modes et exemples](#clan-shield)
- **Cœur détruit** : la terre n'est plus protégée et une nouvelle base sur cette carte n'est possible qu'après 24 heures. Les constructions restent.
- **Qui peut quoi** : le bouton ouvre un tableau rôles × portes, coffres, construction. Vert autorisé, rouge interdit. À côté : PvP, entrée réservée au clan et droits des alliés. L'entrée réservée au clan marche sur les cartes paisibles ; sur les cartes à raids, tout le monde peut entrer. Le PvP y est toujours actif, pour que le clan puisse se défendre.
- **Texte animé** au-dessus de la base : 150 rubis du clan, une seule fois dans `/clan tag`.

<a id="clan-shield"></a>
**Le texte au-dessus de la base** (1.5.6). Ouvrez le menu d'un clic sur le Cœur ou avec `/clan base` ; la rangée du bas règle le texte. Seuls ceux qui peuvent gérer la base la voient.

1. Cliquez sur le panneau : il fait défiler les lignes, « Ligne 2 sur 4 ». Clic droit — retour.
2. Le colorant à côté affiche ou masque cette ligne.
3. Le colorant magenta change son style : normal, blanc ou 13 avec reflets.
4. L'émeraude ajoute votre propre ligne : écrivez le texte dans le chat. Le livre le change, Maj+clic droit supprime la ligne.
5. La boussole tourne le texte : vers le joueur, au nord, au sud, à l'est ou à l'ouest. La carte à droite affiche le texte des deux côtés : il se lit aussi par derrière.

La première ligne, le tag et le nom, est toujours visible. Seules ses couleurs défilantes peuvent être coupées, si le clan les a achetées. L'admin fixe les limites dans `clans/clans.yml` → `base.label` : `own-lines` (nombre de lignes à vous), `line-length` (longueur), `can-hide` (ce qu'on peut masquer), `styles`, `can-turn`.

### Bouclier : par parties ou strict

Le bouclier s'achète dans `/clan base` avec l'argent de la banque : clic gauche 1 heure, droit 6, Maj+clic tout ce qui reste. Impossible pendant un raid. L'admin choisit le mode dans `clans/clans.yml` :

| | `mode: parts` — Par parties | `mode: strict` — Strict |
|---|---|---|
| Combien | 12 heures par jour en plusieurs fois : 1 heure maintenant, 6 plus tard | un achat, jusqu'à 12 heures |
| Prolonger un bouclier actif | oui, tant qu'il reste des heures | non |
| Quand racheter | 24 heures après le premier achat, il y a de nouveau 12 heures | après une pause de 24 heures dès la fin du bouclier |
| Plus long bouclier sans pause | 12 heures, puis au moins 3 heures de pause | 12 heures, puis au moins 3 heures de pause |

La pause de 3 heures évite un bouclier de 24 heures entre deux jours : 12 heures avant minuit et 12 juste après.

**Réglages prêts.** Par défaut, 12 heures par jour par parties :

```yaml
base:
  shield:
    mode: parts
    price-per-hour: 5000
    max-hours: 12
    refill-hours: 24
    min-pause-hours: 3
```

12 heures de bouclier, 8 heures de pause, puis encore 12 :

```yaml
base:
  shield:
    mode: strict
    price-per-hour: 5000
    max-hours: 12
    cooldown-hours: 8
    min-pause-hours: 3
```

Puis `/ibe reload`. `refill-hours` ne sert qu'en `parts`, `cooldown-hours` qu'en `strict`, `min-pause-hours` dans les deux.

<a id="clan-tasks"></a>
### Tâches

Chaque lundi, 3 nouvelles tâches par carte : vendre, miner, tuer des monstres, finir des quêtes, jouer ensemble, etc. La progression est commune : tout ce que font les membres sur cette carte compte. La récompense va à la banque de cette carte et le clan gagne de l'XP. Liste et récompenses : `tasks.list`.

<a id="clan-own-tasks"></a>
**Vos propres tâches.** Ouvrez `clans/clans.yml`, section `tasks`. Huit tâches sont prêtes : modifiez-les, supprimez-les ou ajoutez votre ligne, puis `/ibe reload`. Chaque lundi, le plugin choisit `per-week` tâches de la liste pour chaque carte.

```yaml
tasks:
  per-week: 3
  list:
    - {type: mine, amount: 1000, money: 20000, xp: 150}
    - {type: player-kill, amount: 15, money: 15000, xp: 150, maps: [anarchy]}
```

`amount` est la quantité pour tout le clan, `money` va à la banque de cette carte, `xp` au clan. `maps` est facultatif : sans lui, la tâche peut venir sur toute carte.

| `type` | Ce que le clan doit faire (`amount: 100`) |
|---|---|
| `sell-money` | Vendre pour 100 |
| `sell-items` | Vendre des objets : 100 |
| `mine` | Miner des minerais : 100 |
| `kill` | Tuer des monstres : 100 |
| `player-kill` | Tuer des joueurs : 100 |
| `quest` | Finir des quêtes : 100 |
| `online` | Minutes de jeu au total : 100 |
| `case-open` | Ouvrir des caisses : 100 |
| `auction-sell` | Vendre aux enchères : 100 |
| `auction-buy` | Acheter aux enchères : 100 |
| `casino-play` | Jouer au casino : 100 |
| `daily` | Prendre des récompenses du jour : 100 |

<a id="clan-boost"></a>
### Boosters

Tous les membres gagnent plus sur cette carte : monstres, minerais, `/sell` et métiers. Cela s'ajoute au `/booster` normal. Avec l'argent de la banque, le chef et ses adjoints achètent ; avec les rubis, seulement le chef.

| | | |
|---|---|---|
| ×1.25 | 60 min | 20 000 $ |
| ×1.5 | 60 min | 50 000 $ |
| ×1.5 | 60 min | 60 rubis |

<a id="clan-salary"></a>
### Salaires et primes

Le chef fixe un salaire par rôle : `/clan bank` → Salaires. Il est payé tous les 7 jours par la banque de cette carte. Un joueur absent depuis 7 jours ne reçoit rien. S'il manque de l'argent, le plugin réessaie le lendemain.

```
/clan salary                            # menu des salaires
/clan salary officer 5000               # les officiers reçoivent 5 000 $ chacun, 0 supprime
/clan bonus 500                         # 500 $ à chaque membre tout de suite
```

<a id="clan-allies"></a>
### Alliances

Les alliés ne se blessent pas et parlent dans `/ac`. Le chef peut leur ouvrir la base : portes, coffres ou tout. Jusqu'à 3 alliés, les deux clans doivent accepter.

```
/clan ally FOX                          # proposer une alliance ; l'autre clan tape la même chose avec votre tag
/clan unally FOX                        # rompre l'alliance
/ac Hi!                                 # message à votre clan et à tous les alliés
```

<a id="clan-war"></a>
### Guerres

<p align="center"><a href="images/gallery/1.5.3-clan-wars.png"><img src="images/gallery/1.5.3-clan-wars.png" alt="Guerres, alliances, top et panthéon des clans" width="800"></a><br><sub>Guerres, alliances, top et panthéon des clans</sub></p>

1. Allez sur Anarchie et défiez un clan : `/clan war FOX 20000`. 20 000 $ est la mise, elle doit être dans la banque de cette carte.
2. L'autre clan a 24 heures pour accepter ou refuser dans `/clan war`. Ensuite les deux mises sont gelées, personne ne peut les reprendre.
3. 24 heures de préparation, puis 3 jours de combat. Un ennemi tué vaut 1 point, mais la même victime ne compte qu'une fois en 10 minutes. Seuls comptent ceux qui étaient dans les clans à l'acceptation.
4. Le premier à 50 points, ou le meilleur à la fin, prend les deux mises moins 5% de taxe. En cas d'égalité, l'argent revient.

```
/clan war                               # guerres et défis en cours
/clan war FOX 20000                     # défier le clan FOX, mise 20 000 $
/clan war surrender                     # se rendre, l'ennemi prend les deux mises
```

Un clan de moins de 3 jours ne peut pas être défié. La guerre suivante avec le même clan est possible après 3 jours. Si la carte est remise à zéro, les mises reviennent.

<a id="clan-points"></a>
### Points de capture

Un admin place un point sur Anarchie. Un clan reste 5 minutes dans le cercle et le prend. Tant qu'il est à vous et que quelqu'un du clan est en ligne, la banque reçoit 1 000 $ par heure. Avec deux clans dans le cercle, la capture s'arrête.

```
/clanadmin point create Center 6        # placez-vous au centre ; 6 est le rayon en blocs
/clanadmin point list
/clanadmin point delete Center
```

Permission : `ibeconomy.clan.admin`. Un clan tient 1 point (`points.per-clan`).

<a id="clan-fame"></a>
### Panthéon des clans

À la fin de la saison d'une carte (wipe), les trois clans les plus riches entrent ici pour toujours et reçoivent de l'argent dans leur nouvelle banque : 50 000, 25 000 et 10 000 $.

```
/clan fame
/ibholo create clans-fame anarchy
/ibholo create clans-wins all
/ibholo create clan-wars anarchy
```

<p align="center"><a href="images/gallery/1.5.3-clan-holograms.png"><img src="images/gallery/1.5.3-clan-holograms.png" alt="Hologrammes clan-wars, clans-wins, clans-fame" width="800"></a><br><sub>Hologrammes <code>clan-wars</code>, <code>clans-wins</code>, <code>clans-fame</code></sub></p>

### Panneaux et statues des chefs

**Panneau :** écrivez `[Clan]` sur la première ligne. Il montre le tag, le nom, le niveau et le chef de votre clan.

**Statues :** `/ibstatue podium clans clans` en place trois : les chefs des 3 meilleurs clans. À la place du dernier `clans` : `clans:money`, `clans:kills`, `clans:wins`.

<a id="clan-config"></a>
### Ce que vous pouvez changer dans `clans/clans.yml`

| | | |
|---|---|---|
| `create.price` | `10000` | prix d'un nouveau clan (0 : gratuit) |
| `rejoin-hours` | `24` | heures avant qu'un joueur parti puisse rejoindre un autre clan |
| `novice-days` | `3` | jours avant qu'un novice devienne membre |
| `roles.<role>.withdraw-per-day` | `50000 / 5000 / 0 / 0` | ce qu'un rôle peut retirer de la banque par jour |
| `levels` | `6` | XP, places, cases du stockage et plafond de la banque de chaque niveau |
| `xp.daily-limit-per-player` | `100` | XP maximale apportée par un joueur en un jour |
| `bank.fee.max`, `bank.percent.max` | `100000, 10` | la cotisation et le pourcentage maximaux qu'un chef peut fixer |
| `friendly-fire.protect` | `true` | `true` : les membres ne se blessent pas entre eux |
| `rubies.rename-price`, `icon-price`, `second-home-price` | `100, 50, 150` | prix en rubis : nouveau nom, icône, deuxième base |

`/ibe reload`

<a id="clan-help"></a>
### Si quelque chose ne marche pas

| | |
|---|---|
| Le stockage est en « Lecture seule » | Vous êtes en créatif, votre rôle peut seulement regarder ou un autre membre l'a ouvert |
| Le tag est dans TAB mais pas dans le chat | Ajoutez-le à chaque ligne de `GroupFormat`, voir plus haut |
| Le chat affiche le texte `%ibeco_clan_tag_%` | PlaceholderAPI n'est pas installé |
| Le tag animé ne bouge pas dans le chat | C'est Minecraft : une ligne envoyée ne change pas. Il bouge dans TAB, les menus et les hologrammes |
| « Placez-vous dans votre zone » | Placez-vous là où est votre bloc. La base du clan n'est qu'un point de téléportation |

### Pour les admins

`/clanadmin` agit sur n'importe quel clan : voir banque, stock et journal, renommer, changer de chef, geler (rien ne sort), supprimer.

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

`clans/clans.yml` · `data/clans-data.yml`, `clans-vaults.yml`, `clans-log.yml`, `clans-bases.yml`, `clans-tasks.yml`, `clans-wars.yml`, `clans-points.yml`, `clans-fame.yml` — données des clans ; ne modifiez que `clans.yml`.

---

<a id="all-holograms"></a>
## 54. Tous les hologrammes et leurs commandes

Copiez la commande, placez-vous à l'endroit voulu et envoyez-la. Il faut `ibeconomy.holo`. En jeu : `/ibholo templates`.

**Choisir la carte.** Un exemple pour tous, le top des kills :

```
/ibholo create kills-top                # vous êtes sur la carte : elle s'affiche
/ibholo create kills-top anarchy        # vous êtes au hub : ajoutez le nom de la carte à la fin
/ibholo create kills-top all            # tout le serveur d'un coup, tous ces hologrammes sont plus bas
```

**[→ Hologrammes de tout le serveur (all)](#holo-all)**

Remplacez les mots entre `<...>` par les vôtres.

| Commande | Ce qu'il montre |
|---|---|
| `/ibholo create top` | les plus riches (clic — menu du top) |
| `/ibholo create week` | les meilleurs gains de la semaine |
| `/ibholo create day` | les meilleurs gains du jour |
| `/ibholo create tops` | fait défiler le top de tous les temps, de la semaine et du jour |
| `/ibholo create mine <nom de la mine>` | une mine : minerai restant, minuterie de remplissage |
| `/ibholo create goal <id de l'objectif>` | un objectif du serveur : barre, collecté et restant |
| `/ibholo create lottery` | cagnotte de la loterie et minuterie du tirage (clic — acheter un ticket) |
| `/ibholo create casino` | meilleurs gagnants du casino (clic — menu du casino) |
| `/ibholo create coinflip` | paris pile ou face ouverts et le plus gros (clic — tableau) |
| `/ibholo create jackpot` | cagnotte du jackpot, joueurs et minuterie d'une carte (clic — rejoindre) |
| `/ibholo create crash` | multiplicateur actuel du crash et derniers résultats (clic — jouer) |
| `/ibholo create roulette` | minuterie de la roulette et dernières couleurs (clic — parier) |
| `/ibholo create toprewards` | prix du top de la semaine et du mois, temps avant le versement |
| `/ibholo create halloffame` | top 3 de la dernière saison d'une carte |
| `/ibholo create clans-top` | clans par niveau, tout le serveur (clic — top des clans) |
| `/ibholo create clans-money` | les clans les plus riches d'une carte ou du serveur (all) |
| `/ibholo create clans-kills` | clans par kills sur une carte ou le serveur (all) |
| `/ibholo create clans-wins` | clans par guerres gagnées, carte ou serveur (all) |
| `/ibholo create clans-fame` | les trois meilleurs clans de la dernière saison |
| `/ibholo create clan-wars` | guerres en cours avec score et temps restant |
| `/ibholo create arena-top` (1.6.0) | meilleurs combattants : pages du jour, de la semaine, de tout le temps |
| `/ibholo create arena-top-day` (1.6.0) | meilleurs combattants du jour ; aussi `arena-top-week`, `arena-top-all` |
| `/ibholo create duels-top` (1.6.0) | meilleurs duellistes : pages ; aussi `duels-top-day`, `duels-top-week`, `duels-top-all` |
| `/ibholo create arena-enter` (1.6.0) | entrée de l'arène : combien de combattants, clic — `/arena` |
| `/ibholo create map-events` (1.6.0) | tous les événements de la carte et quand vient le suivant |
| `/ibholo create airdrop` (1.6.0) | airdrop : où et quand |
| `/ibholo create secret-trader` (1.6.0) | marchand secret : ici ou dans combien de temps |
| `/ibholo create contest` (1.6.0) | concours : temps et les trois premiers |
| `/ibholo create boss` (1.6.0) | boss : santé et dégâts |
| `/ibholo create courier` (1.6.0) | coursier : clic — prendre un colis |
| `/ibholo create halloffame-server` | panthéon de tout le serveur : le plus de 1re, 2e, 3e places |
| `/ibholo create bounties` | les plus grosses primes |
| `/ibholo create treasury` | l'argent du trésor du serveur |
| `/ibholo create economy` | économie de la carte : tout l'argent, le plus riche, gagné aujourd'hui |
| `/ibholo create exchange` | taux de change |
| `/ibholo create realty` | maisons à vendre (clic — choisir une maison) |
| `/ibholo create event <date et heure> <titre>` | compte à rebours d'un événement |
| `/ibholo create info <titre>` | un panneau d'infos avec vos propres lignes |
| `/ibholo create balance` | ton argent sur chaque carte et à la banque — *personnel : chacun voit ses chiffres* |
| `/ibholo create daily` | ta série de récompense quotidienne (clic — récupérer) — *personnel : chacun voit ses chiffres* |
| `/ibholo create welcome` | un accueil avec le pseudo et l'argent du joueur — *personnel : chacun voit ses chiffres* |
| `/ibholo create shop` | la boutique de dons (avec une carte — la boutique de cette carte) |
| `/ibholo create shop-vip` | la boutique VIP de shops/shop.yml (clic — shop:vip) |
| `/ibholo create shop-legend` | la boutique Legend de shops/shop.yml (clic — shop:legend) |
| `/ibholo create shop-mixed` | la boutique pour tous de shops/shop.yml, certains articles réservés aux grades (clic — shop:mixed) |
| `/ibholo create shop-battle` (1.6.0) | objets de combat : prix et recettes (clic — shop:battle) |
| `/ibholo create auction` | les enchères (avec une carte — celles de cette carte, même dans le hub ; clic — /ah) — *personnel : chacun voit ses chiffres* |
| `/ibholo create quests` | quêtes de la carte du joueur ou de la carte donnée (clic — /quests) — *personnel : chacun voit ses chiffres* |
| `/ibholo create pass` | pass de saison de la carte du joueur ou de la carte donnée (clic — /pass) — *personnel : chacun voit ses chiffres* |
| `/ibholo create quests-top` | les meilleurs joueurs de la carte en quêtes ce mois-ci (avec une carte — celle-ci ; clic — ses quêtes) |
| `/ibholo create auction-top` | les meilleurs vendeurs aux enchères de la carte ce mois-ci (avec une carte — celle-ci ; clic — ses enchères) |
| `/ibholo create eco-event` | l'événement économique en cours ou le prochain (clic — liste des événements) |
| `/ibholo create kills-top` | top des kills d'une carte : toujours, semaine, jour (au hub, indiquez une carte) |
| `/ibholo create kills-top-day` (1.5.7) | top victimes d'une carte, aujourd'hui seulement, sans alternance |
| `/ibholo create kills-top-week` (1.5.7) | top victimes d'une carte, cette semaine seulement, sans alternance |
| `/ibholo create kills-top-all` (1.5.7) | top victimes d'une carte, depuis toujours seulement, sans alternance |
| `/ibholo create online-top` | top temps de jeu d'une carte : toujours, semaine, jour (au hub, indiquez une carte) |
| `/ibholo create sawmill` (1.5.6) | une scierie : chacun voit son niveau, ses arbres et ses gains |
| `/ibholo create mine-level dig` (1.5.6) | une mine avec le niveau du joueur (`dig` — nom de la mine) |
| `/ibholo create rtp` (1.5.6) | un panneau pour une zone RTP : fosse, portail |
| `/ibholo create online-top-day` (1.5.6) | top temps de jeu d'une carte, aujourd'hui seulement, sans alternance |
| `/ibholo create online-top-week` (1.5.6) | top temps de jeu d'une carte, cette semaine seulement, sans alternance |
| `/ibholo create online-top-all` (1.5.6) | top temps de jeu d'une carte, depuis toujours seulement, sans alternance |
| `/ibholo create awards` | tableau des prix : jour, semaine, fin du wipe (sans clic) |
| `/ibholo create dmarket` | marché de dons : nombre de lots (clic — /dmarket) |
| `/ibholo create market` | prix de la bourse avec flèches ; au hub, indiquez une carte (clic — /market) — *personnel : chacun voit ses chiffres* |
| `/ibholo create orders` | les commandes les plus chères de la carte ; au hub, indiquez une carte (clic — /orders) — *personnel : chacun voit ses chiffres* |
| `/ibholo create contracts` | contrats du serveur d'une carte : quoi rendre et où on en est (clic — /contracts) — *personnel : chacun voit ses chiffres* |
| `/ibholo create achievements` | qui a le plus de succès sur une carte (clic — /achievements) — *personnel : chacun voit ses chiffres* |
| `/ibholo create liveauction` | l'enchère en direct : lot, offre et temps restant (clic — enchérir) — *personnel : chacun voit ses chiffres* |
| `/ibholo create custom` | ton propre hologramme : /ibholo text <nom> title\|add, couleurs et animations libres |
| `/ibholo create world-survival` | panneau au-dessus du portail Survie (vert) |
| `/ibholo create world-anarchy` | panneau au-dessus du portail Anarchie (rouge) |
| `/ibholo create world-hub` | panneau du hub : accueil, joueurs par carte (personnel) |

Les modèles `shop-<nom>` apparaissent seuls pour chaque boutique nommée de `shops/shop.yml`.

<a id="holo-all"></a>
### Hologrammes de tout le serveur (all)

Écrivez `all` à la place du nom de la carte et l'hologramme réunit toutes les cartes. Voici tous ceux qui savent le faire :

**Argent**

```
/ibholo create top all                  # les plus riches : somme de l'argent sur toutes les cartes
/ibholo create week all                 # qui a le plus gagné cette semaine
/ibholo create day all                  # qui a le plus gagné aujourd'hui
/ibholo create tops all                 # fait défiler : toujours, semaine, jour
/ibholo create top rubies               # les rubis sont déjà communs à tout le serveur, all est inutile
```

**Kills et temps de jeu**

```
/ibholo create kills-top all            # kills : toujours, semaine, jour
/ibholo create online-top all           # temps de jeu : toujours, semaine, jour
/ibholo create online-top-week anarchy  # temps de jeu pour une seule période : jour, semaine, toujours (online-top-day, online-top-week, online-top-all)
```

**Panthéon**

```
/ibholo create halloffame all           # qui a été le plus souvent 1er, 2e et 3e, toutes saisons confondues
```

**Clans**

```
/ibholo create clans-top                # clans par niveau, toujours tout le serveur, all est inutile
/ibholo create clans-money all          # les clans les plus riches
/ibholo create clans-kills all          # clans par kills
/ibholo create clans-wins all           # clans par guerres gagnées
/ibholo create clans-fame all           # les meilleurs clans de la dernière saison terminée, quelle que soit la carte
/ibholo create clan-wars all            # guerres en cours sur toutes les cartes
```

Les autres hologrammes (trésor, loterie, mine, quêtes, hôtel des ventes, marché) concernent une seule carte : donnez-leur le nom de la carte, pas `all`.

### Boutons

Un bouton ouvre un menu. Une carte peut suivre, par exemple `/ibholo create button auction:anarchy`.

| Commande | Ouvre |
|---|---|
| `/ibholo create button bank` | Banque |
| `/ibholo create button top` | Top des joueurs |
| `/ibholo create button history` | Historique |
| `/ibholo create button shop` | Boutique de dons |
| `/ibholo create button pay` | Envoyer de l'argent |
| `/ibholo create button daily` | Récompense quotidienne |
| `/ibholo create button lottery` | Loterie |
| `/ibholo create button goals` | Objectifs du serveur |
| `/ibholo create button realty` | Immobilier |
| `/ibholo create button privat-shop` | Blocs de protection |
| `/ibholo create button exchange` | Change |
| `/ibholo create button toprewards` | Prix du top |
| `/ibholo create button bounty` | Primes |
| `/ibholo create button sell` | Tout vendre |
| `/ibholo create button halloffame` | Panthéon |
| `/ibholo create button mapmoney` | Argent entre cartes |
| `/ibholo create button account` | Comptes partagés |
| `/ibholo create button insurance` | Assurance |
| `/ibholo create button referral` | Inviter un ami |
| `/ibholo create button auction` | Enchères |
| `/ibholo create button mail` | Courrier |
| `/ibholo create button quests` | Quêtes |
| `/ibholo create button pass` | Pass de saison |
| `/ibholo create button events` | Événements économiques |
| `/ibholo create button menu` | Menu principal |
| `/ibholo create button deposits` | Dépôts à terme |
| `/ibholo create button boosters` | Boosters |
| `/ibholo create button jobs` | Métiers |
| `/ibholo create button orders` | Commandes d'achat |
| `/ibholo create button market` | Bourse |
| `/ibholo create button dmarket` | Marché de dons |
| `/ibholo create button findshop` | Recherche de boutiques |
| `/ibholo create button myshops` | Mes boutiques |
| `/ibholo create button vote` | Votes |
| `/ibholo create button sellchest` | Coffre vendeur |
| `/ibholo create button achievements` | Succès |
| `/ibholo create button collections` | Collections |
| `/ibholo create button contracts` | Contrats |
| `/ibholo create button liveauction` | Enchères en direct |
| `/ibholo create button mystats` | Mes stats |
| `/ibholo create button topkills` | Top des kills |
| `/ibholo create button toponline` | Top temps de jeu |
| `/ibholo create button clan` | Clan |
| `/ibholo create button clantop` | Top des clans |
| `/ibholo create button case:<id>` · `casino:crash` · `trader:<id>` · `open:<menu>` · `command:<...>` | caisse, jeu de casino, boutique PNJ, menu perso, toute commande |

### Déplacer, modifier, supprimer

```
/ibholo list                            # les noms de tous les hologrammes
/ibholo menu                            # la même liste en fenêtre : téléportation, déplacement, suppression
/ibholo move kills-top-1                # le déplacer là où vous êtes
/ibholo delete kills-top-1              # supprimer
/ibholo text kills-top-1 title &6TOP    # votre titre
/ibholo set kills-top-1 map anarchy     # changer la carte
/ibholo text kills-top-1 clear          # revenir à l'aspect du modèle
```

---

<a id="command-examples"></a>
## 55. Toutes les commandes avec exemples

Copiez une commande et changez le nom et les nombres. Les commandes d'admin demandent OP ou la permission de la section suivante.

<a id="player-commands"></a>
### Commandes pour les joueurs

**Rien à donner à personne :** toutes ces commandes marchent tout de suite pour chaque joueur. Si une fonction est désactivée dans `config.yml`, sa commande n'existe pas non plus.

**Argent**

```
/balance                      # combien d'argent vous avez
/balance Steve                # combien en a un autre joueur
/pay Steve 100                # envoyer 100
/pay Steve 10 rubies          # envoyer une autre monnaie
/pay                          # choisir un joueur dans un menu
/payrequest Steve 500         # demander de l'argent à un joueur
/paytoggle                    # bloquer ou autoriser les virements vers vous
/history                      # d'où vient et où est parti votre argent
/mystats week                 # revenus et dépenses sur une semaine
/baltop anarchy               # les plus riches d'une carte
/withdraw 1000                # changer l'argent en billet
/coins withdraw 100           # changer l'argent en pièces
/exchange rubies dollars 10   # changer de monnaie
/mapmoney anarchy 500         # déplacer de l'argent vers une autre carte
/moveitems                    # transférer des objets entre anarchies
/arena                        # fenêtre des arènes ; /arena pvp-1 — directement dans celle-ci
/arena leave                  # sortir de l'arène
/arena top week               # top des combattants de l'arène
/duel Steve 5000              # duels : la fenêtre ou le défi direct
/duel accept                  # accepter le défi, refuser
/pvp                          # comme /arena : fenêtre des arènes ; /pvp pvp-1 — directement dans celle-ci, /pvp leave — sortir
/pvpmode                      # êtes-vous en combat, protection de débutant
/mapevents                    # événements de la carte : ce qui se passe et quand vient le suivant
/mapevents start boss all     # lancer ou arrêter un événement
/contest                      # concours en cours et vos points
/courier                      # prendre un colis
```

**Banque et prêts**

```
/bank                         # ouvrir la banque
/bank deposit 5000            # déposer de l'argent, les intérêts montent
/bank withdraw all            # tout retirer
/bank upgrade                 # niveau de banque suivant
/loan take 1000               # prendre un prêt
/loan repay all               # rembourser le prêt
/termdeposit open week 5000   # dépôt de 7 jours à meilleur taux
/insurance buy 7              # assurer votre argent 7 jours
/lend Steve 1000 10 7         # prêter 1000 à 10 % pour 7 jours
/account create home          # un compte partagé nommé home
/account deposit home 500     # y déposer 500
```

**Échanges et boutiques**

```
/trade Steve                   # échange sûr d'objets et d'argent
/sell hand                     # vendre ce que vous tenez
/sell all                      # vendre tout ce qui peut l'être
/worth diamond                 # combien coûte un objet
/ah                            # ouvrir l'hôtel des ventes
/ah sell 500                   # vendre l'objet en main pour 500
/ah bid 100                    # enchères à partir de 100
/ah search diamond             # chercher des lots
/ibmail                          # récupérer objets et achats
/ibmail send Steve Hi!           # envoyer l'objet en main
/orders create diamond 64 60   # acheter 64 diamants à 60 pièce
/market buy diamond 10         # acheter sur le marché
/dmarket sell 50               # vendre l'objet en main pour 50 rubis
/findshop diamond              # où les joueurs vendent des diamants
/myshops                       # vos boutiques et leur stock
/donateshop                    # la boutique de dons
/sellchest buy                 # un coffre qui vend son contenu
/sellwand buy                  # un bâton qui vend le contenu d'un coffre
```

**Récompenses et tâches**

```
/daily                    # la récompense quotidienne
/quests                   # quêtes du jour et de la semaine
/pass                     # le passe de saison
/achievements             # succès et titres
/collections              # rendre des ensembles d'objets
/contracts                # des tâches pour tout le serveur
/jobs join miner          # devenir mineur
/booster                  # boosters de gains
/ibkit starter            # prendre un kit
/ibcase keys              # vos clés de caisses
/vote                     # voter pour le serveur
/referral Steve           # dire qui vous a invité
/promo CODE               # saisir un code promo
/goal give fountain 100   # participer à un objectif du serveur
/events                   # quels événements sont en cours
/toprewards               # prix pour ceux qui gagnent le plus
```

**Jeux**

```
/casino                  # tous les jeux dans un menu
/coinflip 100 heads      # miser 100 sur face
/coinflip Steve 100      # défier un joueur
/jackpot 500             # entrer dans le pot commun
/rps Steve 100           # pierre, feuille, ciseaux
/crash 100 2             # miser 100, encaisser à x2
/roulette red 100        # 100 sur le rouge
/mines 100 5             # un champ avec 5 mines
/tower 100 easy          # grimper la tour
/blackjack 100           # cartes contre le croupier
/lottery buy 5           # 5 tickets de loterie
/bid 1000                # une offre à l'enchère en direct
/bounty set Steve 1000   # une prime sur la tête d'un joueur
```

**Votre terrain**

```
/privat               # votre zone privée dans un menu
/privat add Steve     # laisser entrer un ami
/privat shield 2      # bouclier contre les explosions, 2 heures
/privat clan chests   # ouvrir les coffres à votre clan
/phome 1              # téléportation vers la zone numéro 1
/realty               # maisons à vendre et à louer
```

**Tops et menus**

```
/ibmenu                  # toutes les fonctions dans un menu
/topkills week           # qui a le plus tué cette semaine
/toponline day anarchy   # qui a le plus joué aujourd'hui sur Anarchy
/halloffame all          # les meilleurs de toutes les saisons
/cmdprices               # quelles commandes sont payantes
/subscriptions           # vos paiements réguliers
```

**Clan**

```
/clan create Wolves WOLF    # créer un clan : nom et tag
/clan invite Steve          # inviter un joueur
/clan join Wolves           # rejoindre un clan
/clan role Steve officer    # changer un rôle
/clan bank deposit 1000     # déposer de l'argent dans la banque du clan
/clan chest                 # le stockage commun
/clan sethome               # placer ici la maison du clan
/clan home                  # aller à la maison du clan
/clan tag                   # l'apparence du tag
/clan base                  # la base du clan
/clan tasks                 # tâches de la semaine
/clan boost                 # plus d'argent pour tous pendant une heure
/clan salary officer 5000   # salaire hebdomadaire des officiers
/clan bonus 500             # 500 à chaque membre tout de suite
/clan ally FOX              # proposer une alliance
/clan war FOX 20000         # une guerre avec mise
/clan top wins all          # clans par guerres gagnées
/clan fame                  # le panthéon des clans
/cc Hi!                     # un message au clan
/ac Hi!                     # un message au clan et aux alliés
/clan leave                 # quitter le clan
/clan info WOLF             # sur n'importe quel clan
/clan shop                  # la boutique du clan
/clan help                  # toutes les commandes du clan
/clanbank info              # l'argent de la banque du clan
/helpers miner              # directement l'assistant mineur
/buyer farm                 # directement la rubrique ferme de l'acheteur
/sellchest info             # ce que fait le coffre de vente et son prix
/sellwand info              # ce que fait la baguette de vente et son prix
```

<a id="admin-commands"></a>
### Commandes pour les admins

**Première configuration**

```
/ibe setup               # configuration à la souris, sept questions
/ibe editor              # prix, boutiques et interrupteurs dans un menu
/ibe language en         # langue du plugin ; auto : chacun la sienne
/ibe reload              # appliquer les changements des fichiers
/ibe doctor              # trouver les erreurs de réglage
/ibe info                # version, base de données, état
/ibe backup              # copier les soldes
/ibe backups             # la liste des copies
/ibe update              # chercher une nouvelle version
/ibe network             # quels serveurs du réseau tournent
/ibe import essentials   # reprendre les soldes d'un autre plugin
/ibe confirm             # confirmer un wipe, un import ou une restauration
```

**Argent des joueurs**

```
/ibe players                             # joueurs et soldes à la souris
/eco give Steve 1000                    # donner de l'argent
/eco give Steve 50 rubies               # donner une autre monnaie
/eco give Steve 1000 dollars anarchy    # donner de l'argent sur une carte précise
/eco take Steve 500                     # retirer de l'argent
/eco set Steve 0                        # fixer un solde exact
/eco reset Steve                        # revenir au solde de départ
/eco history Steve                      # toutes les opérations d'un joueur
/eco undo 125                           # annuler l'opération numéro 125
/eco stats 7                            # l'économie sur 7 jours
/ibe freeze Steve                       # geler l'argent d'un suspect
/ibe unfreeze Steve                     # le dégeler
/ibe hide Steve                         # cacher un joueur des tops
/ibe startbalance dollars anarchy 500   # argent de départ des nouveaux sur une carte
/ibe reset dollars anarchy 0            # remettre à zéro l'argent d'une carte
/treasury                               # le trésor du serveur
/treasury give Steve 1000               # payer depuis le trésor
/dupecheck Steve                        # compter les objets de valeur d'un joueur
ibtopup Steve 100 order-1               # recharge depuis le site ou la console
```

**Placer dans le monde**

```
/ibholo create top                 # un hologramme avec les plus riches
/ibholo templates                  # tous les types d'hologrammes
/ibholo delete top-1               # retirer un hologramme
/ibtrader presets                  # marchands prêts à l'emploi
/ibtrader create ore ore-buyer     # un marchand qui achète le minerai
/ibtrader holo all height 0.5      # relever les étiquettes de tous les marchands
/ibcase create box1 common         # une caisse sur le bloc que vous regardez
/ibcase givekey Steve common 3     # donner 3 clés
/ibstatue podium                   # statues des trois plus riches
/slots create slot1                # une machine à sous sur le bloc que vous regardez
/ibmine wand                       # La hache dorée du plugin
/ibmine create iron                # une mine dans la zone marquée
/ibmine interval iron 30           # la remplir toutes les 30 minutes
/realty add house1 sale 50000      # mettre une région en vente
/clanadmin point create Center 6   # un point de capture, rayon 6
```

**Événements et cadeaux**

```
/ibe open Steve bank           # ouvrir un menu à un joueur
/ibkits give Steve starter     # donner un kit
/booster give Steve x2 60      # un booster x2 pendant 60 minutes
/goal create fountain 100000   # lancer une collecte
/contracts start random        # lancer un contrat au hasard
/bid start random              # lancer l'enchère en direct
/lottery draw                  # tirer la loterie maintenant
/toprewards payout week        # verser les prix de la semaine maintenant
/pass addxp Steve 100          # expérience du passe de saison
/achievements reset Steve      # recommencer les succès d'un joueur
/sellchest give Steve          # donner un coffre vendeur
/sellwand give Steve 0         # un bâton sans limite
/vote test Steve               # tester la récompense de vote
/autobalance                   # le rapport de l'auto-équilibrage
```

**Ordre sur le serveur**

```
/privat list Steve            # les zones d'un joueur
/privat delete                # supprimer la zone où vous êtes
/privat cleanup 180           # zones des absents depuis 180 jours
/realty free house1           # expulser le propriétaire
/ah admin list Steve          # les lots d'un joueur
/ah admin remove 15           # retirer le lot numéro 15
/loan forgive Steve           # effacer un prêt
/clanadmin info WOLF          # tout sur un clan
/clanadmin freeze WOLF        # geler la banque du clan
/clanadmin base WOLF remove   # retirer la base d'un clan
/clanadmin spy                # lire les chats de clan
/ibmenus list                 # vos propres menus
/rubies help                  # les commandes de cette monnaie
/rubies history Steve         # les opérations du joueur dans cette monnaie
/rubies reset Steve           # de nouveau le solde de départ
```

<a id="every-command"></a>
### Toutes les commandes : autres noms et ce qui peut suivre

Toutes les commandes du plugin. Les autres noms font la même chose. `rubies` est la commande de n’importe laquelle de vos monnaies. Les noms se changent dans les réglages, voir [vos noms de commandes](CONFIG.fr.md#command-names). `give`, `reset`, `start` et semblables sont pour les admins ; les joueurs ne les voient pas dans les suggestions.

| Commande | Autres noms | Sous-commandes | Permission |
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
## 56. Toutes les permissions : qui a quoi

Les joueurs ordinaires ont déjà tout le nécessaire. On donne des permissions pour offrir plus ou pour retirer une commande. Avec LuckPerms :

```
/lp group vip permission set ibeconomy.daily.vip true             # donner une permission à un rang
/lp group default permission set ibeconomy.casino false           # retirer une commande à tous
/lp user Steve permission set ibeconomy.holo true                 # donner une permission à un seul joueur
```

**Tout le monde les a d'emblée, rien à donner**

| Permission | Commande |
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
| `ibeconomy.trader.use` | Commercer avec les marchands PNJ |
| `ibeconomy.case.use` | Ouvrir les coffres |
| `ibeconomy.sign.use` | Utiliser les panneaux de boutique |
| `ibeconomy.sign.create.trade` | Créer son propre panneau `[Trade]` |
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
| `ibeconomy.moveitems.unlimited` | sans limite par jour, personne ne l'a |
| `ibeconomy.arena` | arènes : entrer, sortir, top |
| `ibeconomy.arena.bypass` | entrer dans une arène fermée sans l'entrée |
| `ibeconomy.duel` | duels avec mise |
| `ibeconomy.pvp` | `/pvpmode` : combat et protection de débutant |
| `ibeconomy.pvp.toggle` | `/pvpmode on` et `/pvpmode off`, il faut aussi `toggle.enabled` |
| `ibeconomy.combat.bypass` | les commandes marchent en combat |
| `ibeconomy.mapevents` | fenêtre des événements |
| `ibeconomy.mapevents.admin` | `/mapevents start`, `stop` et `tp`, le bouton de téléportation dans le chat |
| `ibeconomy.contest` | fenêtre du concours |
| `ibeconomy.courier` | prendre des colis |
| `ibeconomy.battleitems` | fabriquer, voir et utiliser les objets de combat |
| `ibeconomy.battleitems.admin` | donner des objets de combat |
| `ibeconomy.trap` | fabriquer, voir et utiliser le piège |
| `ibeconomy.trap.admin` | donner le piège |
| `ibeconomy.pass` | `/pass` |
| `ibeconomy.jobs` | `/jobs` |
| `ibeconomy.kit` | `/ibkit` |
| `ibeconomy.booster` | `/booster` |
| `ibeconomy.events` | `/events` |

**OP les a. Pour un modérateur, utilisez les commandes ci-dessus**

| Permission | Commande |
|---|---|
| `ibeconomy.bypass.playtime` | Peut envoyer de l'argent avant `pay.min-playtime-minutes` |
| `ibeconomy.pay.all` | `/pay * <amount>` |
| `ibeconomy.eco` | `/eco give\|take\|set\|reset` |
| `ibeconomy.eco.history` | `/eco history <player>` |
| `ibeconomy.eco.audit` | `/eco audit` (1.6.2) |
| `ibeconomy.protection.alerts` | Recevoir les alertes de protection |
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
| `ibeconomy.update.notify` | Prévenu à la connexion d'une nouvelle version d'IB Economy |
| `ibeconomy.sign.create.buy` | `[Buy]` |
| `ibeconomy.sign.create.sell` | `[Sell]` |
| `ibeconomy.sign.create.sellall` | Créer des panneaux `[SellAll]` (tout vendre en un clic) |
| `ibeconomy.sign.admin` | Ouvrir et casser les coffres et panneaux de boutique des autres |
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
| `ibeconomy.orders.admin` | Fermer les commandes d'achat des autres |
| `ibeconomy.findshop.teleport` | Se téléporter à une boutique depuis `/findshop` |
| `ibeconomy.sellchest.admin` | Donner, ouvrir et casser tout coffre vendeur |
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
| `ibeconomy.quickedit` | Maj+clic droit sur un hologramme, villageois, statue ou caisse ouvre sa fiche (1.5.6) |
| `ibeconomy.sellwand.use` | `/sellwand` |

**Personne ne les a. Donnez-les vous-même aux rangs**

| Permission | Ce qu'elle apporte |
|---|---|
| `ibeconomy.protection.bypass` | Jamais gelé automatiquement |
| `ibeconomy.bypass.tax` | Pas de taxe de virement |
| `ibeconomy.bypass.cooldown` | Pas de délai entre virements |
| `ibeconomy.top.exempt` | Jamais affiché dans le classement |
| `ibeconomy.tax.exempt` | Pas d'impôt sur la fortune |
| `ibeconomy.deathloss.exempt` | Pas de perte d'argent à la mort |
| `ibeconomy.bounty.exempt` | Aucune prime possible sur ce joueur |
| `ibeconomy.bypass.paylimit` | Pas de limite quotidienne de virements |
| `ibeconomy.daily.vip` · `ibeconomy.daily.premium` | Multiplicateurs de la récompense quotidienne (`daily.multipliers`, toute permission possible) |
| `ibeconomy.trader.remote` | 1.4.8 : ouvrir les marchands par les boutons de menu sans aller au PNJ (`…remote.<boutique>` — une boutique) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.casino.unlimited` | Pas de limite quotidienne au casino |
| `ibeconomy.jobs.vip` | Plus de métiers à la fois |
| `ibeconomy.dupewatch.bypass` | Non vérifié par la surveillance des duplications |
| `ibeconomy.topup` | `ibtopup` par un joueur (seulement avec `donations.console-only: false`) ; la console n'en a jamais besoin |
| `ibeconomy.privat.unlimited` · `ibeconomy.privat.limit.<n>` | plus de protections : `privat.limit.5` — 5 par carte |
| Toute permission de `playtime-rewards.rewards.<nom>.permission` (exemple `ibeconomy.reward.vip`) | Cette récompense de temps de jeu (avec `mode: best` la plus grande gagne) |
| `ibeconomy.earn.vip` | Bonus sur l'argent des monstres et du minerai (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | Non vérifié par la protection anti-multicomptes |
| `ibeconomy.realty.unlimited` | Pas de limite de régions |
| `ibeconomy.referral.late` | `/referral` après `claim-within-minutes` |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | Toutes les commandes gratuites · une commande gratuite |

---

<a id="where-placeholders"></a>
## 57. Placeholders et tags : où les écrire

Un placeholder est un mot comme `%ibeco_balance_short%`. Le jeu affiche un nombre ou un texte à sa place. PlaceholderAPI doit être installé ; le plugin ajoute ses placeholders tout seul.

| Où il apparaît | Où l'écrire | Ensuite |
|---|---|---|
| nom dans le TAB et au-dessus de la tête | `plugins/TAB/groups.yml`: `tabprefix`, `tagprefix`, `tabsuffix`, `tagsuffix` | `/tab reload` |
| tableau à droite | `plugins/TAB/config.yml`: `scoreboard` | `/tab reload` |
| texte au-dessus et au-dessous de la liste des joueurs | `plugins/TAB/config.yml`: `header-footer` | `/tab reload` |
| chat avec CMI | `plugins/CMI/Settings/Chat.yml`: `GeneralFormat`, `GroupFormat` | `/cmi reload` |
| votre propre hologramme | `/ibholo create info1 custom`<br>`/ibholo text info1 add &7Online: &a%ibeco_online%` | — |
| votre propre menu | `plugins/IBEconomy/menus/*.yml`: `title`, `name`, `lore` | `/ibmenus reload` |

**Vérification en jeu :** la commande montre ce que voit le joueur. Si vous voyez le placeholder lui-même, il contient une erreur, PlaceholderAPI manque ou la fonction est désactivée dans `config.yml`.

```
/papi parse me %ibeco_balance_short%
```

Tous les placeholders en entier, avec exemples, sont [dans la liste](#all-placeholders).

<a id="name-tags"></a>
### Pour le nom

| | | |
|---|---|---|
| `%ibeco_clan_tag_%` | [WOLF] | le tag du clan dans ses couleurs, suivi d'une espace |
| `%ibeco_clan_tag%` | [WOLF] | la même chose sans l'espace |
| `%ibeco_clan_tag_plain%` | WOLF | le tag sans couleurs |
| `%ibeco_title%` |  | le titre de succès choisi par le joueur |

Les 29 styles de tag de clan avec leurs codes sont [ici](#clan-tags), pas à pas pour TAB et le chat [ici](#clan-tab-chat).

**Exemple.** Rang, clan, nom et titre dans le TAB :

```yaml
_DEFAULT_:
  tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tabsuffix: " %ibeco_title%"
```

<a id="hologram-tags"></a>
### Balises pour hologrammes

Elles ne marchent que dans les hologrammes : dans `/ibholo text` et dans `holograms/holograms-templates.yml`.

| | |
|---|---|
| `{line}` | une ligne de séparation |
| `{map}` | la carte de l'hologramme |
| `{player}` | nom du joueur, pour les hologrammes personnels |
| `{online}` | combien de joueurs sont en ligne |
| `{balances}` | argent du joueur sur chaque carte, pour les hologrammes personnels |
| `{rows:top}` · `{rows:week}` · `{rows:day}` | les plus riches ; qui a le plus gagné dans la semaine, dans la journée |
| `{clans:level:10}` · `{clans:money:10}` · `{clans:kills:10}` · `{clans:wins:10}` | les dix meilleurs clans |
| `{clans:fame:3}` · `{clanwars:5}` | panthéon des clans ; guerres en cours |
| `{stats:kills-week:10}` · `{stats:online-day:10}` | top des kills et du temps de jeu |
| `{bounties:5}` · `{orders:5}` · `{market:5}` | plus grosses primes, meilleures demandes, prix du marché |
| `{treasury}` · `{total}` · `{richest}` · `{earned-today}` | le trésor, tout l'argent, le plus riche, gagné aujourd'hui |
| `{prizes:week}` · `{rates}` | prix de la semaine ; taux de change |
| `{countdown}` | temps restant avant l'événement |
| `{bar:40}` · `{bar:3/10}` | une barre de progression |
| `{if:%ibeco_daily_ready%?Yes\|No}` | un texte ou l'autre |
| `{t:ht-top-title}` | un texte du fichier de langue |
| `{anim:shimmer,#FFD36E,#FFFFFF,bold:TEXT}` | un reflet parcourt le texte |
| `{anim:gradient,#34D399,#60A5FA:TEXT}` | deux couleurs qui coulent |
| `{anim:wave,#C084FC,#F0ABFC:TEXT}` | une vague |
| `{anim:rainbow:TEXT}` | un arc-en-ciel |
| `{anim:pulse,#8B0000,#FF3B3B:TEXT}` | pulsation |
| `{anim:blink,&a:TEXT}` | clignotement |
| `{anim:type:TEXT}` | machine à écrire |
| `{anim:scroll:TEXT}` | texte défilant |
| `&a` · `&l` · `&#FF8800` | couleur, gras, n'importe quelle couleur par son code |

```
/ibholo create sign1 custom
/ibholo text sign1 title {anim:shimmer,#FFD36E,#FFFFFF,bold:SURVIVAL}
/ibholo text sign1 add {line}\n&7Online: &a%ibeco_online_survival%
```

<a id="command-words"></a>
### Commandes dans les prix et articles : quels mots utiliser

Les prix, articles, quêtes, kits, votes et codes promo peuvent lancer des **commandes de console**. Écrivez-les sans `/` (avec, cela marche aussi). Les mots en `%…%` sont remplacés par les vraies valeurs :

| Mot | Ce qu’il devient | Où il marche |
|---|---|---|
| `%player%` | le nom du joueur | partout |
| `%uuid%` | son UUID | partout |
| `%ibeco_balance%` et tout autre | tout [placeholder du plugin](#all-placeholders) ou de PlaceholderAPI (1.6.0) | partout, tant que le joueur est en ligne |
| `%map%` | la carte du prix | boss, concours, arènes, succès, collections, contrats, enchères en direct, panthéon |
| `%place%` | la place | prix des tops |
| `%level%` · `%job%` | le niveau et le métier | commandes d’un niveau de métier |
| `%streak%` | jours d’affilée | `/daily` |
| `%inviter%` | qui a invité le joueur | invitations |
| `%amount%` | la somme payée | paiements réguliers |
| `%time%` | pour combien de temps | un rang d’une caisse |
| `%goal%` | le nom de l’objectif | objectifs du serveur |

**Commandes prêtes**

```
lp user %player% parent addtemp vip 3d  # VIP pour 3 jours (LuckPerms)
lp user %player% parent add vip         # VIP pour toujours (LuckPerms)
ibcase givekey %player% donate 1        # une clé de caisse
ibkits give %player% starter            # un kit
rubies give %player% 50                 # 50 rubis
eco give %player% 1000                  # 1000 dollars
ibtool give %player% drill              # un outil 3×3
stickers give %player% heroes           # un pack de stickers
say %player% a vaincu le boss ! Solde : %ibeco_balance_formatted%  # écrire à tous, avec un placeholder
```

> [!WARNING]
> Ne mettez pas dans les commandes de console des placeholders dont le joueur écrit lui-même le texte (son préfixe, un surnom d’un autre plugin) : il pourrait ajouter quelque chose à la commande.

---

<!-- 1.5.4 -->
<a id="v154"></a>
## 58. Nouveautés 1.5.4 : boutiques, grades, scierie, acheteur, entrepôt

Chaque fonction a ici son propre fichier, `config.yml` reste donc court. Dans chaque fichier, `enabled: false` coupe la fonction. Après une modification, tapez `/ibe reload`. Les fichiers sont créés au premier démarrage de 1.5.4 ; vos anciens réglages ne sont pas touchés.

| De quoi il s'agit | Ouvrir | Fichier dans `plugins/IBEconomy/` |
|---|---|---|
| [Boutique par catégories](#server-shop) | `/shop` | `shops/server-shops.yml` |
| [Outils 3×3](#big-tools) | `/ibtool give` | `game/big-tools.yml` |
| [Menus d'une carte](#map-menus) | `/anarchymenu` · `/survivalmenu` | `menus/anarchy.yml` · `menus/survival.yml` |
| [Grades](#ranks) | `/ranks` | `game/ranks.yml` |
| [Fenêtre des kits](#kits-window) | `/ibkit` | `game/kits.yml` |
| [Stickers](#stickers) | `/stickers` | `game/stickers.yml` |
| [Mine et scierie](#sawmill) | `/ibmine` | `game/zones.yml` |
| [Acheteur](#buyer) | `/buyer` | `shops/buyer.yml` |
| [Entrepôt personnel](#personal-storage) | `/storage` | `shops/storage.yml` |
| [Forgeron](#smith) | `/smith` | `shops/smith.yml` |
| [Boissons](#drinks) | `/drinks` | `shops/drinks.yml` |
| [Annonces payantes](#announce) | `/announce` | `shops/announce.yml` |
| [Fenêtre des classements](#tops-window) | `/tops` | `game/tops.yml` |
| [Écran de gain](#win-screen) | — | `game/win-screen.yml` |
| [Villageois à quêtes](#quest-npcs) | `/helpers` | `game/quest-npcs.yml` |
| [Clan : kit, règles, muet](#clan-extras) | `/clan kit` | `clans/clans.yml` |
| [Inventaire entier et historique](#sale-history) | `/ah sellinv` · `/ah sales` | — |
| [L'éditeur : marchands, kits, caisses](#editor-154) | `/ibe editor` | `game/kits.yml`, `cases/cases-templates.yml` |
| [Le site dans les infobulles](#server-site) | — | `config.yml` |

<a id="v154-maps"></a>
### D'abord : inscrivez vos cartes

Beaucoup de fichiers ont une ligne `maps:`. La fonction ne marche que sur les cartes écrites là ; ailleurs le joueur voit « ne fonctionne que sur les cartes … ». Le plugin ne connaît pas le nom de vos mondes, écrivez-les vous-même. Un groupe de `world-groups` dans `config.yml` désigne tous ses mondes, Nether et End compris. Un nom de monde désigne ce monde seul.

```yaml
maps: [anarchy]                                # le groupe : monde normal, Nether et End
maps: [anarchy, anarchy2]                      # deux groupes
maps: [anarchy2, anarchy2_nether, anarchy2_the_end]   # mondes isolés hors groupe
maps: []                                       # toutes les cartes
```

Les noms des mondes sont ceux des dossiers du serveur. Un admin qui ouvre un tel menu sur la mauvaise carte voit aussi quel fichier modifier.

<a id="server-shop"></a>
### Boutique par catégories

`/shop` ouvre la boutique de la carte où se trouve le joueur. Le plugin range lui-même tous les objets de Minecraft par catégories, inutile d'en lister des milliers. Les objets des versions récentes n'apparaissent que là où ils existent.

Plus simple à la souris (1.6.0) : `/ibe editor` → page 2 → «Boutiques des maps». Choisissez la boutique d'une map : les catégories sont là où les joueurs les voient. Un clic ouvre les articles : cliquez-en un pour changer le prix, la monnaie, la quantité ou les enchantements. Clic droit sur une catégorie : nom, icône, multiplicateur. Pour ajouter un article, cliquez un objet de votre inventaire. Tout changement s'annule.

Les catégories stickers, kits, boosters et vente sont des boutons : le clic gauche ouvre le contenu (packs, kits, prix), le clic droit le bouton lui-même : nom, icône, on/off.

1. Ouvrez `shops/server-shops.yml`, trouvez la boutique et écrivez vos cartes dans son `maps:`.
2. Le prix d'achat est calculé : prix de `shops/prices.yml` × `markup`. Avec `markup: 5`, acheter coûte cinq fois plus que vendre.
3. Un autre prix pour un objet ? Écrivez-le dans `prices` de la catégorie, en pièces ou en rubis. `0` retire l'objet de la vente.
4. Tapez `/ibe reload` puis `/shop`.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
shops:
  survival:
    maps: [survival]        # VOS cartes
    markup: 5               # acheter coûte 5 fois plus que vendre
    categories:
      ores:
        slot: 5
        icon: DIAMOND
        name: "&bOres"
        auto: ores          # le plugin réunit minerais et lingots
        prices:
          DIAMOND: 400                             # prix propre
          ELYTRA: {buy: 500, currency: rubies}     # en rubis
          TNT: 0                                   # pas en vente
```

Dans la fenêtre, le clic gauche achète, le droit vend un objet, Maj + droit vend tout. Armes et armures enchantées, livres, potions, générateurs et outils 3×3 sont dans `items` : un exemple de chacun est prêt. Un générateur acheté garde sa créature et se reprend avec Toucher de soie.

**Prix `0` et `remove`.** Avec le prix `0`, l'objet ne s'achète pas, mais se vend toujours sur place ; une ligne rouge indique « Pas en vente ici, on vous le rachète seulement ». Pour le retirer totalement de la catégorie, écrivez-y `remove: [ELYTRA]`. Ainsi, en Survie, les élytres ne sont que dans l'équipement : les simples en pièces, les enchantées en rubis.

`guard: 1.4` empêche d'acheter pour revendre plus cher : le prix d'achat n'est jamais sous ce que le serveur paie à cet instant, boosters et événements compris.

<p align="center"><a href="images/gallery/1.5.4-shop.png"><img src="images/gallery/1.5.4-shop.png" alt="Boutique par catégories : Survie, Anarchie, blocs, prix, spawners" width="800"></a><br><sub>Boutique par catégories : Survie, Anarchie, blocs, prix, spawners</sub></p>

<p align="center"><a href="images/gallery/1.5.4-shop-sections.png"><img src="images/gallery/1.5.4-shop-sections.png" alt="Équipement : armures, armes, outils, combat, potions, livres" width="800"></a><br><sub>Équipement : armures, armes, outils, combat, potions, livres</sub></p>

<a id="big-tools"></a>
### Outils 3×3

Une pioche ou une pelle qui casse un cube 3×3×3 d'un coup, 27 blocs : 3 en hauteur, 3 en largeur, 3 en profondeur. En vente dans la boutique Anarchie, ou donnez-la vous-même :

```
/ibtool give Steve drill
```

Les terrains sont protégés : chacun des 27 blocs est cassé normalement au nom du joueur, donc WorldGuard, les blocs de protection et les autres plugins décident pour chacun. Coffres, générateurs, panneaux et cœurs de clan ne cassent jamais. Dans une mine et à la scierie, un seul bloc casse ; avec Maj aussi. Les métiers paient un bloc, pas les 27. Où cela marche : `maps` et `disabled-maps` dans `game/big-tools.yml`.

<p align="center"><a href="images/gallery/1.5.4-big-tools.png"><img src="images/gallery/1.5.4-big-tools.png" alt="Outils 3×3" width="800"></a><br><sub>Outils 3×3</sub></p>

<a id="multi-tools"></a>
#### Multi-outils (1.6.2)

Pioche, pelle, hache et houe en un seul objet : **Maj + clic droit** le change en suivant, les enchantements et la durabilité restent. Efficacité X, Solidité V, Fortune III. Il y en a deux : l'ordinaire et le 3×3. Dans la boutique, l'image change chaque seconde.

<p align="center"><a href="images/gallery/1.6.2-multi-tool.png"><img src="images/gallery/1.6.2-multi-tool.png" alt="Le multi-outil 3×3 : quatre outils en un" width="640"></a><br><sub>Le multi-outil 3×3 : quatre outils en un</sub></p>

```
/ibtool give Steve multi
/ibtool give Steve multi-3x3
```

En vente dans la boutique d'Anarchie : dans l'équipement, aux outils, et dans les outils 3×3. Les prix sont dans `shops/server-shops.yml`, les enchantements et la liste (`modes`) dans `game/big-tools.yml`. À la mise à jour, ils s'ajoutent tout seuls ; vos lignes de boutique modifiées restent telles quelles.

<a id="special-goods"></a>
### Runes, totems et objets spéciaux (1.6.2)

Dans la boutique d'Anarchie, l'équipement a deux nouveaux onglets après les armes, et l'armure quatre boucliers incassables.

<p align="center"><a href="images/gallery/1.6.2-shop-gear.png"><img src="images/gallery/1.6.2-shop-gear.png" alt="Équipement dans la boutique d'Anarchie : boucliers, runes et totems, articles spéciaux" width="800"></a><br><sub>Équipement dans la boutique d'Anarchie : boucliers, runes et totems, articles spéciaux</sub></p>

**Les runes, totems et boucliers** agissent tant qu'ils sont dans la seconde main ; ce que donne chacun est écrit dessus dans la langue du jeu du joueur. Un totem sauve toujours une fois de la mort, puis disparaît.

| Nom | Ce que ça donne | Rubis |
|---|---|---|
| Rune de force | +30% dégâts, −30% vitesse | 139 |
| Rune de résistance | +1 résistance au recul, +10% vitesse, +10% dégâts, −4 vie | 179 |
| Rune de vitesse | +6 vie, +20% vitesse, +20% vitesse d'attaque, −15% dégâts | 79 |
| Rune d'absorption | −50% vie, +20% vitesse, +50% dégâts | 479 |
| Rune céleste | +4 vie, +120% vitesse d'attaque | 479 |
| Rune complémentaire | +20 vie, +20% dégâts | 479 |
| Rune de chance | +1 chance, +2 vie | 199 |
| Totem - santé solide I | +4 vie | 49 |
| Totem - santé solide II | +20 vie | 119 |
| Totem - force | +4 dégâts, −4 vie | 79 |
| Totem - renfort | +10% vitesse, +4 armure, +4 robustesse | 99 |
| Totem - vitesse | +6 vie, +20% vitesse, +20% vitesse d'attaque, −15% dégâts | 99 |
| Totem - colosse | +30% dégâts, −30% vitesse | 119 |
| Totem - équilibre | +4 vie, +8% vitesse, +8% dégâts | 119 |
| Bouclier incassable | — | 79 |
| Bouclier incassable - santé solide | +10 vie | 179 |
| Bouclier incassable - force | +20% dégâts | 239 |
| Bouclier incassable - chasseur | +10% vitesse, +10% vitesse d'attaque, −2 armure | 199 |

**Spécial** : armure en netherite et élytres incassables, armure du vagabond, outils divins qui cassent 3×3×3, épée de farm, éclat du foreur (creuse deux fois plus vite depuis la seconde main), arc, arbalète, trident, lance (sur les versions qui en ont) et TNT auto-allumée. La TNT puissante brise l'obsidienne avec 10 % de chance. Les zones protégées restent sûres : là où la TNT est interdite, elle ne se pose pas et n'explose pas.

```
/ibtool give Steve god-pickaxe
```

**Votre objet avec propriétés** dans `shops/server-shops.yml` : où il agit (`offhand`, `hand`, `head`, `chest`, `legs`, `feet`), quoi et combien.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
my-rune: {item: AMETHYST_SHARD, item-name: "&eMy rune", attributes: ["offhand attack_damage +10%", "offhand max_health +4"], shine: true, max-stack: 1, price: 100, currency: rubies}
```

<a id="power-blocks"></a>
### Blocs améliorés (1.6.2)

En vente dans la boutique d'Anarchie, catégorie « Blocs améliorés ». Posez le bloc et utilisez-le normalement ; cassé à la pioche, il tombe avec les mêmes propriétés. Une explosion l'éjecte entier, avec tout son contenu.

<p align="center"><a href="images/gallery/1.6.2-power-blocks.png"><img src="images/gallery/1.6.2-power-blocks.png" alt="Blocs améliorés : la catégorie dans la boutique, le chargeur de chunks et le super four" width="800"></a><br><sub>Blocs améliorés : la catégorie dans la boutique, le chargeur de chunks et le super four</sub></p>

| Bloc | Ce qu'il fait | Rubis |
|---|---|---|
| Four efficace | Fonctionne 3 fois plus vite qu'un four ordinaire ! | 12 |
| Four de la chance | Produit 2 fois plus que ce que vous mettez (32 minerais = 64 lingots) | 29 |
| Four économe | Le combustible dure 3 fois plus que dans un four ordinaire | 9 |
| Four combo | Réunit les pouvoirs de 2 fours : Efficace + Chance | 39 |
| Super four | Réunit les pouvoirs des 3 fours : Efficace + Chance + Économe | 44 |
| Alambic efficace | Fonctionne 3 fois plus vite qu'un alambic ordinaire ! | 13 |
| Alambic économe | Consomme 3 fois moins de combustible qu'un ordinaire | 11 |
| Alambic combo | Réunit les pouvoirs des 2 alambics : Efficace + Économe | 19 |
| Enclume indestructible | Cette enclume ne se casse jamais à l'usage | 9 |
| Chargeur de chunks | Garde les chunks chargés même si vous n'êtes pas là ! | 1299 |

**Le chargeur de chunks** garde 4 chunks chargés autour de lui (81 en tout), même après un redémarrage : entonnoirs, fours et redstone continuent quand personne n'est là. Faites un clic droit une fois toutes les 24 heures ; une heure avant la fin, le propriétaire reçoit un message. Un joueur peut avoir 2 chargeurs, 20 fonctionnent sur tout le serveur : beaucoup de chargeurs ralentissent le serveur. Les plantes poussent et les mobs apparaissent seulement près des joueurs, ainsi fonctionne Minecraft.

Le donner vous-même :

```
/ibtool give Steve super-furnace
/ibtool give Steve chunk-loader
```

Vitesse, chance, combustible, rayon et limites : `/ibe editor` → page 2 → « Blocs améliorés », ou `game/power-blocks.yml`. La chance ne multiplie pas l'éponge mouillée (`no-luck`), sinon on pourrait la copier sans fin.

<a id="map-menus"></a>
### Menus d'une carte

Deux menus prêts : Anarchie et Survie. Chacun ne s'ouvre que sur ses cartes, ailleurs jamais : ni par commande, ni par l'objet en main, ni par bouton ou hologramme.

Vos cartes s'appellent autrement (par ex. `anarchy2` et son End) ? Écrivez-les dans `maps:` du fichier du menu. Sur une carte sans menu propre, l'objet en main ouvre le menu principal comme avant.

```yaml
# plugins/IBEconomy/menus/anarchy.yml
maps: [anarchy]
hand-item: true
command: [anarchymenu, amenu]
```

**Comment on arrive sur une carte.** Menu du hub → ANARCHY → choix du serveur → « Anarchie 1 » → hub d'Anarchie, où son menu marche déjà. SURVIVAL pareil, mais directement sur la carte. « Retour » ramène au menu du hub. Les fenêtres sont `menus/anarchy-servers.yml` et `menus/survival-servers.yml` : le bouton mène au premier monde existant : `anarchy_hub`, `anarchy`, `anarchy1` ; pour Survie `survival`, `survival1`.

```yaml
# plugins/IBEconomy/menus/anarchy-servers.yml
  anarchy1:
    slot: 13
    name: "&c&l{t:srv-anarchy} 1"
    actions:
      any: ["[close]", "[action] world:anarchy_hub|anarchy|anarchy1"]
```

**Un deuxième serveur.** Dans le même fichier, un bouton `anarchy2` est masqué par `#`. Retirez `#`, écrivez votre monde et les cases : deux boutons — 12 et 14, trois — 11, 13, 15. Ajoutez aussi la carte à `maps:` de `menus/anarchy.yml`.

**Le bouton RTP** du menu Anarchie marche aussi depuis le hub : `[action] rtp:anarchy_hub>anarchy` envoie du monde `anarchy_hub` à un endroit aléatoire de `anarchy` ; sur la carte même c'est un simple `/rtp`. Autres noms, pareil : `hub>carte`, plusieurs paires avec une virgule. Il faut un plugin avec `/rtp` : avec BetterRTP et CMI c'est direct, sinon d'abord la carte puis `/rtp`. Les `Overrides` de BetterRTP pour ce monde sont respectés.

**Retour.** « Retour » ramène toujours à la fenêtre d'où vous venez : menu Anarchie → boutique → stickers → boutique → menu. L'objet en main et `/ibm` ouvrent le menu de votre carte. Pas besoin ? `hand-item: false`. Les boutons d'admin ne se voient qu'avec la permission `ibeconomy.menu.admin`.

Certains boutons lancent la commande d'un autre plugin : `/rtp`, `/warp pvp`, `/warp mine`, `/warp forest`. Vous ne l'avez pas ? Mettez la vôtre dans la ligne `[player] …` ou supprimez le bloc.

**Hub et Spawn sont deux boutons.** « Hub » mène toujours au hub du serveur. « Spawn » exécute `/spawn` (CMI, EssentialsX) : il mène là où la commande mène depuis cette carte, par exemple de la carte Anarchie à son hub. Sans `/spawn`, c'est le point d'apparition du monde. Un autre lieu ? Écrivez-le à la place de `[action] spawn` :

```yaml
# plugins/IBEconomy/menus/anarchy.yml → spawn
    actions:
      any: ["[close]", "[action] world:anarchy_hub 5"]   # 5 s
```

**Enchères et marché de don.** Les deux boutons sont dans le menu Anarchie. En Survie, le marché de don (entre joueurs, en rubis) est désactivé : on y gagne tout soi-même. La mise à jour le fait aussi si la liste était `[hub]` par défaut ; votre propre liste reste, nous conseillons d'y ajouter `survival`. Là où il est désactivé, son bouton disparaît aussi des enchères. L'activer ou non : le nom de la carte dans `config.yml` :

```yaml
# plugins/IBEconomy/shops/donation-market.yml
donation-market:
  disabled-maps: [hub, survival]
```

**Renommez les boutons du hub pour votre serveur.** VIRUS, OLD, PARTY GAMES, ANARCHY et SURVIVAL dans `menus/hub.yml` sont notre exemple. Changez `name` et le monde dans `world:`, supprimez les blocs inutiles, puis `/ibmenus reload`. Par exemple, VIRUS devient votre carte Creative :

```yaml
# plugins/IBEconomy/menus/hub.yml
  virus:
    slot: 20
    material: GRASS_BLOCK
    name: "&a&lCREATIVE"
    actions:
      any: ["[close]", "[action] world:creative"]
```

**Après la mise à jour**, tous les menus fournis sont renouvelés une fois, même modifiés. Les anciens fichiers sont dans `menus/before-1.5.4/` ; vos menus à noms propres restent.

<p align="center"><a href="images/gallery/1.5.4-map-menus.png"><img src="images/gallery/1.5.4-map-menus.png" alt="Menus du hub, de l'Anarchie et de la Survie décorés dans l'éditeur. C'est un exemple : couleurs, cadres et boutons, c'est vous qui choisissez" width="800"></a><br><sub>Menus du hub, de l'Anarchie et de la Survie décorés dans l'éditeur. C'est un exemple : couleurs, cadres et boutons, c'est vous qui choisissez</sub></p>

<a id="ranks"></a>
### Grades

> [!TIP]
> **Plus simple à la souris (1.5.7) :** `/ibe editor` → « Quêtes, métiers, récompenses » → Privilèges. [Pas à pas](#editor-rewards).

`/ranks` montre dix grades prêts : VIP, VIP+, Premium, Deluxe, Legend, Ultra, Warden, Dragon, Thunder, ABSOLUTE. Le joueur voit ce que chacun apporte et son prix, et l'achète dans le menu. Les grades possédés sont verts.

Un grade est un groupe LuckPerms. Qui est dans le groupe a le grade. Créez donc d'abord les groupes ([toutes les commandes prêtes à coller](#tab-cmi-lp)). L'achat dans le menu y place ensuite le joueur pour 30 jours. À la main :

```
/lp creategroup vip
/lp group vip setweight 30
/lp user Steve parent addtemp vip 30d
/lp user Steve parent add vip
/lp user Steve parent remove vip
```

Plus de terrains et de lots, moins de taxe, un salaire de jeu, plusieurs métiers et la remise du forgeron viennent de `game/ranks.yml`, sans permission. Chaque grade inclut le précédent. Nos propres atouts s'activent dans la ligne `flags` :

| `flags` | Ce que cela donne |
|---|---|
| `own-prefix` | préfixe personnel devant le pseudo : `/ranks prefix &6Roi`. Les gros mots russes et anglais sont refusés, même déguisés |
| `trail` | traînée de particules, au choix dans `/ranks my` |
| `lightning` | éclair inoffensif à l'arrivée |
| `join-text` | message d'arrivée personnel |
| `instant-home` | `/phome` immédiat ; après un combat, 15 secondes d'attente |
| `free-stickers` | tous les stickers gratuits |
| `kits-no-wait` | kits chaque heure au lieu de tous les deux jours |
| `auto-sell` | [vente automatique](#buyer) du butin |

**Quel grade a quel avantage.** legend : `auto-sell` ; warden : `instant-home` ; dragon : `trail` ; thunder : `lightning`, `join-text`, `free-stickers` ; absolute : `own-prefix`, `kits-no-wait`. Un grade supérieur inclut les avantages des inférieurs. Sans grade, les boutons de `/ranks my` sont gris et indiquent le grade requis. Après 30 jours, ils s'arrêtent, mais le texte, le préfixe et la traînée sont conservés. L'éclair est activé d'office ; on le coupe dans `/ranks my`.

**Où le joueur les utilise :**

- `/buyer auto` — `auto-sell`. Désactivée après l'achat : le joueur l'ouvre et choisit les catégories
- `/phome` — `instant-home`
- `/ranks my` — `trail`, `lightning`, `join-text`, `own-prefix`
- `/stickers` — `free-stickers`

Ces commandes figurent aussi dans la description de chaque grade dans `/ranks`.

**Déplacer un avantage vers un autre grade.** Écrivez-le dans la ligne `flags` du grade voulu et retirez-le de l'ancien. Par exemple, la traînée dès Premium :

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

Un atout peut être donné seul : `/lp user Steve permission set ibeconomy.rank.trail true`. Pour vendre uniquement sur votre site : `price: 0`.

> [!WARNING]
> Ne donnez jamais aux joueurs `/give`, `/eco give`, le mode créatif, `/more`, `/enchant`, `/fix`, WorldEdit ou la permission `*`, même pour le grade le plus cher : cela imprime de l'argent et casse l'économie.

<p align="center"><a href="images/gallery/1.5.4-privileges.png"><img src="images/gallery/1.5.4-privileges.png" alt="Grades : ce que chacun apporte et son prix" width="800"></a><br><sub>Grades : ce que chacun apporte et son prix</sub></p>

<a id="kits-window"></a>
### Fenêtre des kits

`/ibkit` ouvre une fenêtre avec tous les kits : vert — à prendre, horloge — attendre, rouge — grade requis. « Chercheur » est pour tous, tous les deux jours ; les autres viennent d'un grade (`rank:` dans `game/kits.yml`). `instant-price` vend un kit sans attente. `maps:` du kit dit où le prendre : mettez vos cartes.

<p align="center"><a href="images/gallery/1.5.4-kits.png"><img src="images/gallery/1.5.4-kits.png" alt="Kits dans une fenêtre" width="800"></a><br><sub>Kits dans une fenêtre</sub></p>

<a id="stickers"></a>
### Stickers

Un sticker est un mot après le pseudo : « Steve Dragon ». On achète le lot une fois puis on porte n'importe quel sticker. La couleur est la rareté. Pour le voir dans le chat et TAB, [insérez le placeholder](#tab-cmi-lp). Offrir un lot :

```
/stickers give Steve heroes
/stickers give Steve all
```

**Vos propres stickers à la souris (1.6.0).** `/ibe editor` → page 2 → « Stickers ».

1. « Nouveau pack » → écrivez un nom. C'est votre catégorie, avec sa couleur, son icône, son prix et sa monnaie.
2. Ouvrez le pack → « Stickers de ce pack » → « Ajouter un sticker » → écrivez un mot → choisissez une des 16 couleurs ou la vôtre.
3. Un clic sur votre sticker change le texte et la couleur, Maj+clic droit le supprime. Vous pouvez aussi ajouter les vôtres aux packs déjà prêts.

Les packs et stickers du plugin ne peuvent pas être supprimés, mais un pack peut être désactivé. Un pack vide n'est pas visible des joueurs. Tout le monde voit vos stickers tels que vous les avez écrits, sans traduction.

<p align="center"><a href="images/gallery/1.5.4-perks-stickers.png"><img src="images/gallery/1.5.4-perks-stickers.png" alt="Mes avantages, stickers et leur aspect dans le chat" width="800"></a><br><sub>Mes avantages, stickers et leur aspect dans le chat</sub></p>

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#stickers).

<a id="sawmill"></a>
### Mine et scierie

**Mine à partir d'un mélange prêt**

1. `/ibmine wand` donne [la hache dorée du plugin](#golden-axe) (une hache ordinaire ne marche pas). Clic gauche : premier coin, clic droit : second.
2. `/ibmine create mine1 rich` remplit l'endroit. Elle se recharge toutes les 15 minutes et remonte les joueurs à l'intérieur.
3. Tous les 250 blocs, une prime que le niveau augmente. Votre mélange : `mine-presets` dans `game/zones.yml`.

```
/ibmine wand
/ibmine create mine1 rich
```

| Mélange | Contenu |
|---|---|
| `starter` | pour débuter : pierre, charbon, cuivre, fer, un peu de lapis |
| `rich` | ardoise des abîmes, minerais et rares blocs d'or, d'émeraude et de diamant |
| `nether` | netherrack, quartz, or, rares débris antiques |
| `gems` | améthyste, lapis, redstone, diamants, émeraudes : idéal pour un grade |

**Une scierie**

1. Placez des arbres : normaux, grands ou les vôtres. Les feuilles sont décoratives.
2. Sélectionnez l'endroit avec la même hache dorée, avec de la marge au-dessus des feuilles.
3. `/ibmine create forest1 forest` : le plugin trouve les arbres et annonce leur nombre. Arbres modifiés : `/ibmine trees forest1`.

```
/ibmine create forest1 forest
/ibmine trees forest1
/ibmine delete forest1
/ibtrader create buyer1 resource-buyer
```

Un arbre tombe en cinq coups de hache et repousse aussitôt. Seul le joueur le voit, le monde ne change pas : rien n'est perdu même après un crash. Pas de bûches mais de l'argent ; chaque 12e arbre donne une prime. Pas d'attente ; pour en mettre une : `forest.tree-rest-seconds` dans `game/zones.yml` (par exemple 20). Rien d'autre ne casse à l'intérieur ; l'admin modifie le lieu en créatif.

**Le panneau latéral**

`board.mode: own` (par défaut) : notre plugin le dessine. TAB masque le sien pendant ce temps puis le remet. Rien à régler.

`board.mode: placeholders` : TAB le dessine. Placez ce panneau AU-DESSUS de l'habituel, TAB affiche le premier qui convient ; pour la mine, `=mine` :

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

<p align="center"><a href="images/gallery/1.5.4-mine-sawmill.png"><img src="images/gallery/1.5.4-mine-sawmill.png" alt="La mine et la scierie : panneau, coups sur l'arbre, paie" width="800"></a><br><sub>La mine et la scierie : panneau, coups sur l'arbre, paie</sub></p>

<a id="buyer"></a>
### Acheteur

`/buyer` ouvre l'acheteur. « Déposer les objets » est une fenêtre comme un coffre : mettez les objets n'importe où, le bouton vert montre la somme et les refus. Cliquez, l'argent arrive. L'invendu revient : à la fermeture, à la mort, au départ, à l'arrêt du serveur.

Prix et limite quotidienne sont ceux de `/sell` : `shops/prices.yml` et `sell.daily-limit` dans `shops/sell.yml`. Clic gauche sur une catégorie : liste des prix ; clic droit : augmenter les prix, +3 % par niveau, 10 niveaux, séparément par carte.

`upgrades.owner: clan` rend l'amélioration commune à tout le clan. N'augmentez pas trop le pourcentage : la boutique vend cinq fois plus cher et les boosters s'ajoutent.

La vente automatique prend toutes les 15 secondes le butin des catégories choisies. La barre rapide, les objets nommés ou enchantés ne sont pas touchés. Il faut l'atout `auto-sell`, sur les cartes de `auto-sell.maps` seulement (Survie par défaut).

**Comment le joueur active la vente automatique.** `/buyer` → « Vente automatique » (ou directement `/buyer auto`) → cliquer sur les catégories. Chacune s'active séparément : si les minerais sont activés, ils se vendent seuls, tandis que le bois et le poisson restent dans l'inventaire. Les catégories actives brillent ; un second clic désactive. Chaque joueur a son choix, qui est conservé.

Les blocs de construction et « autres » ne se vendent pas automatiquement, pour que personne ne perde ses matériaux par erreur. Une fois la limite du jour atteinte, la vente attend le lendemain. **Réglages dans `shops/buyer.yml` :**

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

**Un villageois près de la mine ou de la scierie.** Placez-vous et tapez la première commande. Un clic ouvre aussitôt la fenêtre de vente : glissez des objets, le prix est recalculé. Le bouton vert vend le contenu de la fenêtre, celui d'émeraude, « Vendre tout l'inventaire », tout ce qui a un prix, même sans rien déposer. Les objets enchantés ou nommés restent.

Vous voulez le menu complet avec catégories et niveaux, comme `/buyer` ? La deuxième commande. Revenir à la fenêtre : la troisième.

```
/ibtrader create buyer1 resource-buyer
/ibtrader set buyer1 action buyer
/ibtrader set buyer1 action buyer:put
```

<p align="center"><a href="images/gallery/1.5.4-buyer.png"><img src="images/gallery/1.5.4-buyer.png" alt="L'acheteur : catégories, améliorations, fenêtre de vente" width="800"></a><br><sub>L'acheteur : catégories, améliorations, fenêtre de vente</sub></p>

<p align="center"><a href="images/gallery/1.5.4-villagers.png"><img src="images/gallery/1.5.4-villagers.png" alt="Villageois prêts : acheteur, barman, contremaître et magasinier" width="800"></a><br><sub>Villageois prêts : acheteur, barman, contremaître et magasinier</sub></p>

<a id="personal-storage"></a>
### Entrepôt personnel

`/storage` est un coffre personnel toujours avec le joueur : 45 cases par page, propre à chaque carte. Les pages suivantes s'achètent dans la fenêtre. Les objets sont dans la base du plugin et survivent à la mort. Prix dans `pages` :

```yaml
# plugins/IBEconomy/shops/storage.yml
pages:
  - {price: 0}                        # première page gratuite
  - {price: 5000}                     # deuxième en pièces
  - {price: 120, currency: rubies}    # troisième en rubis
```

Ne supprimez jamais la ligne d'une page achetée : les joueurs ne verront plus leurs objets jusqu'à son retour (ils ne sont pas perdus). `gift-pages` offre des pages aux grades. `clear-on-wipe: true` vide les entrepôts d'une carte à son wipe.

**Où il ne marche pas.** `disabled-maps: [hub, lobby, spawn, anarchy]` : par défaut, pas de réserve dans le hub ni en Anarchie — là-bas le butin se risque dans les raids. Pour l'avoir en Anarchie, retirez `anarchy` puis `/ibe reload`.

> [!TIP]
> **Nous conseillons d'interdire les shulkers.** Par défaut tout peut être rangé, y compris les shulkers pleins. Une page compte 45 cases, mais avec des shulkers elle contient 45 × 27 = 1215 piles : presque plus besoin d'acheter des pages. Ouvrez `plugins/IBEconomy/shops/storage.yml`, trouvez vers la fin la ligne `blocked: []` et **remplacez-la** (n'en ajoutez pas une seconde) :
>
> ```yaml
> blocked: ["*SHULKER_BOX"]
> ```
>
> Puis `/ibe reload`. Les shulkers déjà rangés ne disparaissent pas : on peut les reprendre, pas les remettre. `*` signifie n'importe quelles lettres, donc toutes les couleurs ; d'autres objets s'ajoutent à la même liste avec des virgules, par exemple `"SPAWNER"`. Si votre serveur fait des wipes, mettez aussi `clear-on-wipe: true` dans ce fichier, sinon les objets passent dans la nouvelle saison.

<a id="smith"></a>
### Forgeron

`/smith` répare l'objet en main ou tout, et enchante : clic, un niveau ; Maj + clic, le maximum. La réparation dépend du matériau et de l'usure, l'enchantement du niveau. Prix dans `shops/smith.yml` ; `0` : pas en vente. Remise de grade : `smith-discount` dans `game/ranks.yml`.

Depuis 1.5.5, le bouton du forgeron est dans les menus d'Anarchie et de Survie. On peut aussi placer un villageois : `/ibtrader create smith1 enchanter-smith`. À ne pas confondre avec le modèle `blacksmith`, simple marchand d'outils et d'armures.

<p align="center"><img src="images/gallery/1.5.5-smith.png" alt="Le forgeron : réparer un objet, tout réparer, enchantements" width="480"><br><sub>Le forgeron : réparer un objet, tout réparer, enchantements</sub></p>

<a id="drinks"></a>
### Boissons

`/drinks` : on paie, l'effet est immédiat. Aucun objet, donc rien à dupliquer ni revendre. Reprendre la même boisson ajoute du temps, trois portions au plus. Votre boisson : copiez un bloc de `shops/drinks.yml`, ligne `"effet;niveau;secondes"`. Les vapes sont dans le fichier mais désactivées (`vapes: enabled: false`) ; avec des enfants, laissez ainsi.

Vapes (1.6.0) : activez «Les vapes sont en vente» dans `/ibe editor` → page 2 → «Boissons» → Vapes, et le `/shop` de Survie reçoit la catégorie «Vapes» avec cinq sortes : menthe (vitesse), mangue (saut, vision nocturne), fruits rouges (hâte), glace (résistance au feu, respiration aquatique), cerise (régénération, résistance). Un clic droit est une bouffée, 20 par vape (`puffs`). Effets, noms et bouffées se changent là, les prix dans `/ibe editor` → page 2 → «Boutiques des maps». `in-drinks: true` les montre aussi dans `/drinks`.

> [!IMPORTANT]
> **Les vapes sont désactivées par défaut.** Elles sont réservées aux serveurs pour adultes (18+). Si des enfants jouent chez vous, laissez-les désactivées.

<p align="center"><a href="images/gallery/1.6.0-vapes.png"><img src="images/gallery/1.6.0-vapes.png" alt="Vapoteuses : la catégorie de la boutique Survie, l'interrupteur et le menu /drinks. Désactivées au départ" width="700"></a><br><sub>Vapoteuses : la catégorie de la boutique Survie, l'interrupteur et le menu /drinks. Désactivées au départ</sub></p>

<a id="announce"></a>
### Annonces payantes

Le joueur écrit le texte, voit l'aperçu et clique « Envoyer » ; l'argent n'est pris qu'alors. Gros mots, liens et adresses de serveurs sont refusés. Un joueur toutes les 10 minutes, une minute entre deux annonces. Réglages dans `shops/announce.yml`.

```
/announce Selling diamonds, /ah
```

<a id="tops-window"></a>
### Fenêtre des classements

Argent, gains, éliminations, temps de jeu et clans dans une fenêtre. L'horloge change la période (jour, semaine, depuis le wipe, total), la carte change la carte ; en bas, votre place et l'écart avec la suivante. Direct : `/tops kills week`. `skip-maps` cache les hubs.

<a id="win-screen"></a>
### Écran de gain

Un grand texte au centre de l'écran dans la langue du joueur : prix de caisse, casino, loterie, grosse vente, récompense du jour, succès, place au classement. Chaque cas se règle à part : montant minimal, texte, couleur, son, durée, et message dans le chat ou non.

```yaml
# plugins/IBEconomy/game/win-screen.yml
places:
  casino:
    enabled: true
    min-amount: 1000          # à partir de 1000
    title: "&a&lYOU WON"      # texte et couleur au choix
    subtitle: "&e+%prize%"
    chat: false               # pas de message dans le chat
```

<a id="quest-npcs"></a>
### Villageois à quêtes

Le mineur, le forestier, la fermière, le pêcheur et le chasseur demandent des objets chaque jour, paient et prennent confiance. Cinq niveaux : la paie augmente, de meilleures demandes s'ouvrent, chaque niveau apporte un cadeau. Placez-vous et créez-les :

```
/ibtrader create ivan quest-miner
/ibtrader create efim quest-forester
/ibtrader create marfa quest-farmer
/ibtrader create nazar quest-fisher
/ibtrader create zahar quest-hunter
```

Sans villageois aussi : `/helpers`, `/helpers miner`, action `helper:miner`. Paie = prix `/sell` × `pay-factor` (1.6) ; pas plus de 3, sinon acheter en boutique devient rentable. Les objets nommés ou enchantés ne sont pas pris. Le vôtre : copiez un bloc dans `npcs`, `/ibtrader create petr villager`, puis `/ibtrader set petr action helper:votre_bloc`.

Les villageois travaillent en Survie et en Anarchie, la confiance est propre à chaque carte. Dans le hub ils sont coupés (`disabled-maps: [hub, lobby, spawn]`) pour que la paie n'aille pas sur le solde du hub. Bons endroits : le spawn de la carte ou près de la mine, avec l'acheteur.

<p align="center"><a href="images/gallery/1.5.4-quest-drinks.png"><img src="images/gallery/1.5.4-quest-drinks.png" alt="Un villageois à quêtes, des boissons à effets et le forgeron" width="800"></a><br><sub>Un villageois à quêtes, des boissons à effets et le forgeron</sub></p>

<a id="clan-extras"></a>
### Clan : kit, règles, muet

- `/clan kit` — un kit par membre et par jour sur chaque carte ; le niveau du clan décide du contenu (`kit` dans `clans/clans.yml`). Un nouveau attend 24 heures. Ce que donne chaque niveau se voit dans `/clan` → « Niveaux du clan » ; avant le niveau 2 le bouton du kit est gris.
- `/clan rules <text>` — règles du clan, lignes séparées par `;`. Un nouveau les voit aussitôt, `/clan rules` les réaffiche, `/clan rules -` les supprime.
- `/clan mute <player> [minutes]` · `/clan unmute <player>` — le joueur ne peut plus écrire dans le chat du clan. Pour ceux qui peuvent expulser ; bouton aussi dans la fiche du membre.

<a id="sale-history"></a>
### Inventaire entier et historique

- `/ah sellinv <price>` — chaque pile devient un lot à ce prix. La barre rapide reste ; avec `all` à la fin elle est vendue aussi. Aussi sur le marché aux rubis : `/dmarket sellinv 5`.
- `/ah sales` — les 45 dernières transactions : quoi, prix, à qui, carte et date. Bouton aussi dans « Mes lots ».

<a id="editor-154"></a>
### L'éditeur : marchands, kits, caisses

`/ibe editor` → **Tous les marchands** : tous vos marchands placés, avec leur position. Ouvrez le vôtre et cliquez « Supprimer le marchand » avec Maj : il disparaît avec ses articles. Encore plus rapide : regardez-le, Maj+clic droit. Les boutiques fournies sont dans « Articles des marchands » et ne se suppriment pas.

**Les kits** portent les mêmes noms que dans `/ibkit` ; la ligne grise est le nom dans `game/kits.yml`. Un kit fourni se désactive mais ne se supprime pas. « Prix : gratuit » : une fois par délai ; « Prix sans attendre » : pour le prendre plus tôt.

**Qui peut prendre un kit.** Le bouton « Grade » est un groupe LuckPerms : ses joueurs ou ceux d'un groupe supérieur y ont droit, sans autre permission. « Permission : - » est normal : c'est un supplément pour vos kits. Tous les kits : `ibeconomy.kit.all`.

**Un kit comme lot de caisse.** Le kit entier, sans grade ni délai. Les caisses fournies ont déjà des kits et de nouveaux grades ; la mise à jour les ajoute sur tous les serveurs, l'ancien fichier : `backups/old-files/cases-templates.yml.before-1.5.4` ; vos propres caisses ne changent pas. Pour en ajouter :

```
/ibcase addprize legendary epic 10 kit hero
```

<a id="server-site"></a>
### Le site dans les infobulles

Écrivez l'adresse une fois : elle devient la première ligne grise de toutes les descriptions, une ligne du panneau de la mine et de la scierie, et le lien « Recharger » quand il manque des rubis. Vide : affichée nulle part. Pour la cacher dans un de vos menus : `site: false` dans son fichier.

```yaml
# plugins/IBEconomy/config.yml
server-site: "shop.example.com"
site-show:
  menus: true
  zone-board: true
```

---

<a id="tab-cmi-lp"></a>
## 59. TAB, CMI et LuckPerms : quoi écrire et où

PlaceholderAPI doit être installé. Faites une copie du fichier avant de le modifier.

**TAB : grade avant le pseudo, sticker après.** `plugins/TAB/groups.yml`

```yaml
_DEFAULT_:
  tabprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  tagprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  customtabname: "%player%"
  tabsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
  tagsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
```

Qui est quoi : `%ibeco_prefix%` — le préfixe personnel du joueur (dans `/ranks my`), `%ibeco_clan_tag_%` — le tag de clan, `%luckperms-prefix%` — le préfixe du grade dans LuckPerms, `%rel_ibeco_sticker%` — le sticker dans la langue de celui qui regarde. Ce que le joueur n'a pas n'est pas affiché, sans espace en trop. Ne mettez pas d'espaces entre eux : ils sont déjà dedans. Puis `/tab reload`. Résultat : `[Max] [WOLF] [Dragon] Steve`.

**L'ordre dans la liste TAB** se règle à part, dans `plugins/TAB/config.yml`. Un groupe absent de la liste va tout à la fin. Notez vos groupes du plus haut au plus bas, puis `/tab reload` :

```yaml
  sorting-types:
    - "GROUPS:owner,admin,builder,absolute,thunder,dragon,warden,ultra,legend,deluxe,premium,vipplus,vip,default"
    - "PLACEHOLDER_A_TO_Z:%player%"
```

**Le chat de CMI.** `plugins/CMI/Settings/Chat.yml`

```yaml
  GeneralFormat: '%ibeco_prefix%%ibeco_clan_tag_%{prefix}{displayName}%ibeco_sticker%&7: &r{message}'
  GroupFormat:
    '1': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&f: &r{message}'
    '2': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&7: &r{message}'
    '3': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&8: &r{message}'
```

`GroupFormat` concerne les joueurs avec la permission `cmi.chatgroup.1`, `.2`, `.3`. Si vous l'oubliez, ils n'auront ni préfixe ni sticker dans le chat. Puis `/cmi reload`. `%rel_…%` ne marche pas dans le chat, seulement dans TAB. Si un autre plugin dessine le chat (LPC par exemple), mettez ces placeholders dans son format, pas dans CMI.

**Vérification :** `/papi parse me %ibeco_prefix%` montre votre préfixe personnel, `/papi parse me %luckperms_prefix%` celui de LuckPerms.

**Autre façon : le nom du grade dans la langue de chaque joueur.** `%rel_ibeco_rank_prefix%` dans TAB et `%ibeco_rank_prefix%` dans le chat montrent le préfixe personnel et, sans lui, le nom traduit du grade (sans crochets). Ne donnez alors pas de préfixe LuckPerms aux dix groupes, sinon le grade s'affiche deux fois : `Dragon[Dragon]`.

**LuckPerms : les dix grades, à coller dans la console.**

Dans la console, sans barre oblique. Les commandes (`/hat`, `/fly`, homes) viennent de CMI ; avec EssentialsX les permissions changent de nom (`essentials.hat`, `essentials.fly`), les groupes restent.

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

**Le poids (`setweight`)** dit quel groupe est au-dessus. Si un joueur a plusieurs groupes, on voit le préfixe de celui qui a le plus grand poids. Sans poids, les nouveaux groupes sont tout en bas de `/lp editor`, sous `default`. Le nombre après `setprefix` est la priorité du préfixe : mettez le même que le poids. L'équipe reste au-dessus des grades, par exemple : builder 78, admin 80, owner 99.

| Groupe | vip | vipplus | premium | deluxe | legend | ultra | warden | dragon | thunder | absolute |
|---|---|---|---|---|---|---|---|---|---|---|
| Poids | 30 | 35 | 40 | 45 | 50 | 55 | 60 | 65 | 70 | 75 |

Les groupes existent déjà ? Prenez seulement les lignes `setweight` et `setprefix`, et supprimez d'abord l'ancien préfixe du groupe : deux préfixes se gênent. Si le chat montre les lettres `&#ff2d55` au lieu d'une couleur, il ne connaît pas ces couleurs : écrivez `&4`.

Un doute sur une permission de votre CMI ? En jeu : `/cmi checkperm hat`. Terrains, lots, salaire, métiers et remises ne demandent aucune commande : le plugin les lit dans `game/ranks.yml` selon le groupe.

> [!WARNING]
> N'autorisez `/fly` qu'en Survie, sinon l'Anarchie perd son sens. LuckPerms permet de le donner pour un monde : `/lp group premium permission set cmi.command.fly true world=survival`. `survival` est le nom du dossier de votre monde, mettez le vôtre.

---

<a id="v154-lists"></a>
## 60. 1.5.4 : toutes les commandes, permissions, placeholders, actions et villageois

**Commandes**

| | | |
|---|---|---|
| `/shop [category]` | boutique de cette carte | `ibeconomy.shop.use` |
| `/ranks` · `/ranks my` · `/ranks prefix <text>` | grades ; vos atouts ; préfixe personnel | `ibeconomy.ranks` |
| `/ranks removeprefix\|removejoin <player>` | retirer le préfixe ou le message d'arrivée | `ibeconomy.ranks.admin` |
| `/ibkit` | fenêtre des kits | `ibeconomy.kit` |
| `/stickers` · `/stickers off` | stickers ; retirer | `ibeconomy.stickers` |
| `/stickers give <player> <pack\|all>` | offrir un lot | `ibeconomy.stickers.admin` |
| `/buyer [put\|auto\|category]` | acheteur, fenêtre de vente, vente automatique | `ibeconomy.buyer` |
| `/storage [page]` | entrepôt personnel | `ibeconomy.storage` |
| `/smith` | réparation et enchantements | `ibeconomy.smith` |
| `/drinks` | boissons à effets | `ibeconomy.drinks` |
| `/announce <text>` | annonce payante | `ibeconomy.announce` |
| `/tops [kind] [period] [map]` | classements | `ibeconomy.tops` |
| `/helpers [name]` | villageois à quêtes | `ibeconomy.helpers` |
| `/ah sellinv <price> [all]` · `/ah sales` | tout l'inventaire ; historique | `ibeconomy.auction` |
| `/clan kit\|rules\|mute\|unmute` | kit, règles, muet | `ibeconomy.clan` |
| `/ibtool give <player> <tool>` | donner un outil 3×3 | `ibeconomy.bigtools.admin` |
| `/ibmine create <name> starter\|rich\|nether\|gems\|forest` · `/ibmine trees <name>` | mine ou scierie prête ; chercher les arbres à nouveau | `ibeconomy.mine.admin` |

**Autres permissions**

| | |
|---|---|
| `ibeconomy.kit.all` | tous les kits de grade sans le grade |
| `ibeconomy.announce.color` | couleurs dans les annonces |
| `ibeconomy.announce.bypass` | annonces sans attente |
| `ibeconomy.rank.<flag>` | un atout sans grade, par ex. `ibeconomy.rank.trail` |

**Placeholders (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_rank%` · `%ibeco_rank_own%` · `%rel_ibeco_rank%` | grade : langue du serveur (chat), du joueur, de celui qui regarde (TAB) |
| `%ibeco_rank_id%` · `%ibeco_rank_stars%` | son id ; étoiles |
| `%ibeco_prefix%` · `%ibeco_rank_prefix%` · `%rel_ibeco_rank_prefix%` | préfixe personnel ou vide ; préfixe, sinon le grade |
| `%ibeco_sticker%` · `%ibeco_sticker_own%` · `%ibeco_sticker_raw%` · `%rel_ibeco_sticker%` | le sticker ; vide sinon |
| `%ibeco_zone%` · `%ibeco_zone_name%` | `mine`, `forest` ou vide ; nom du lieu |
| `%ibeco_zone_level%` · `_bar` · `_percent` · `_xp` · `_need` | niveau, barre, pourcentage, XP et requis |
| `%ibeco_zone_income%` · `%ibeco_zone_today%` · `%ibeco_zone_bonus%` | revenus de cette visite, du jour, avant la prime (2/12) |
| `%ibeco_zone_reset%` · `%ibeco_zone_left%` | mine : quand elle se recharge, % restant |
| `%ibeco_zone_forest_level%` · `%ibeco_zone_mine_level%` | niveaux du joueur, partout |
| `%ibeco_zone_forest_percent%` · `_count%` · `_total%` (1.5.6) | progression du niveau, arbres abattus et argent gagné ; pour une mine `zone_mine_…`, blocs minés. Partout |
| `%ibeco_buyer_today%` · `%ibeco_buyer_limit%` · `%ibeco_buyer_auto%` | vendu aujourd'hui, limite, vente automatique active ? |
| `%ibeco_buyer_level_<category>%` | niveau d'une catégorie : ores, wood, farm, mobs, fish, blocks, other |
| `%ibeco_storage_pages%` · `%ibeco_storage_max%` | pages du joueur sur cette carte ; maximum |
| `%ibeco_npc_<name>_level%` · `_trust` · `_left` | niveau de confiance, points, demandes restantes : miner, forester, farmer, fisher, hunter |
| `%ibeco_path%` · `%ibeco_path_step%` (1.5.7) | Parcours du débutant |
| `%ibeco_moveitems_left%` · `%ibeco_moveitems_price%` (1.5.8) | combien de transferts restent aujourd'hui, `∞` — sans limite; le prix commun |
| `%ibeco_arena%` · `%ibeco_arena_name%` (1.6.0) | id de l'arène du joueur, ou vide ; son nom |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` (1.6.0) | combattants dans son arène ; dans l'arène avec cet id, visible de partout |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` (1.6.0) | pour cette visite : victoires, morts, série, gains |
| `%ibeco_arena_combat%` (1.6.0) | ligne « en combat » ou « vous pouvez sortir » |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` (1.6.0) | place au top de la semaine, victoires en tout, premier et ses victoires |
| `%ibeco_arenakills_week%` (1.6.0) | ses victoires en arène : `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` (1.6.0) | place au top de l'arène |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` (1.6.0) | victoires en duel : `day`, `week`, `wipe`, `all` ; place dans le top des duels |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` (1.6.0) | le joueur est-il en combat (`true`/`false`), combien de secondes, avec qui |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` (1.6.0) | le joueur est-il en duel, adversaire, sa santé, mise, temps |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | type de duel et kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` (1.6.0) | duels gagnés et perdus |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` (1.6.0) | ce qui se passe et quand vient le suivant ; pareil avec `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` (1.6.0) | concours : points, place, les trois premiers |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` (1.6.0) | boss : nom, santé, santé totale, vos dégâts |
| `%ibeco_boss_tier%` (1.6.2) | niveau du boss |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` (1.6.0) | les meilleurs aux dégâts |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` (1.6.0) | coursier : mètres jusqu'au destinataire, temps, colis restants aujourd'hui |
| `%ibeco_jobs_count%` · `%ibeco_jobs_max%` · `%ibeco_jobs_level%` · `%ibeco_jobs_workers%` · `%ibeco_job_<job>_workers%` | métiers du joueur, autorisés, somme des niveaux, travailleurs du serveur |
| `%ibeco_site%` | adresse de `server-site` |

**Actions pour boutons, hologrammes et villageois**

Dans un fichier de menu : `[action] buyer`. Hologramme-bouton et clic sur n'importe quel hologramme :

```
store · store:<category> · ranks · rankperks · kits · stickers · buyer · buyer:put · buyer:auto
storage · smith · drinks · tops · tops:kills:week · helper · helper:miner
rtp:anarchy_hub>anarchy · world:anarchy_hub|anarchy
```

```
/ibholo create shop1 button store
/ibholo set mytop click tops:kills:week
```

**Villageois prêts**

```
/ibtrader create a1 resource-buyer
/ibtrader create a2 storekeeper
/ibtrader create a3 enchanter-smith
/ibtrader create a4 bartender
/ibtrader create a5 job-builder        (job-terraformer, job-weaponsmith, job-enchanter)
/ibtrader create a6 quest-miner        (quest-forester, quest-farmer, quest-fisher, quest-hunter)
```

<a id="newbie-path"></a>
## 61. Parcours du débutant: `/path` (1.5.7)

Un nouveau joueur arrive et ne sait pas quoi faire. Le plugin le guide : une étape, un conseil et le bouton **[Ouvrir]** apparaissent dans le chat. C'est fait : une récompense et l'étape suivante. À la fin, un grand prix.

<p align="center"><a href="images/gallery/1.5.7-path.png"><img src="images/gallery/1.5.7-path.png" alt="/path : le parcours du débutant" width="480"></a><br><sub>/path : le parcours du débutant</sub></p>

**Qui le voit.** Seulement ceux qui viennent sur le serveur pour la première fois, et une seule fois. Les anciens ne voient rien, même après un wipe. Rien à activer pour chacun : une nouvelle personne arrive, le parcours commence seul.

| Serveur | Au départ |
|---|---|
| 1.5.7 est la première version installée | Activé |
| Mise à jour depuis une version plus ancienne | Désactivé : regardez les étapes et activez-le vous-même |

**L'activer et l'essayer**

1. `/ibe editor` → « Quêtes, métiers, récompenses » → « Parcours du débutant » → « Le parcours ».
2. « Essayer soi-même » ou la commande `/path start` : vous devenez débutant et voyez tout avec ses yeux. Terminé : `/path stop`.
3. Le donner à un ancien joueur : `/path start <pseudo>`.

**Où il marche.** Anarchie et Survie ont des étapes différentes, chaque carte garde sa progression. Le hub n'a pas d'étapes : on y dit au débutant sur quelles cartes aller, avec des boutons.

**Anarchie**

| | Étape | Conseil | Récompense |
|---|---|---|---|
| 1 | Ouvre le menu | Tout y est : argent, boutique, métiers, protections. Clic droit avec l'horloge de la case 9 ou le bouton ci-dessous. | 100 |
| 2 | Prends un kit | Armure, outils et nourriture gratuits. Les kits gratuits sont indiqués dans la fenêtre. | 100 |
| 3 | Mine du minerai : 15 | Chaque minerai rapporte aussitôt. Cherche la mine ou creuse. | 200 |
| 4 | Gagne en vendant : 300 | Tiens un objet et écris /sell, ou mets tout dans la fenêtre de vente. | 200 |
| 5 | Pose ta première protection | Achète un bloc de protection et pose-le là où sera ta maison. Personne ne casse rien dedans tant que le bloc tient. | 200 + une clé de caisse |
| 6 | Ouvre une caisse | Pour la protection, tu as reçu une clé. Utilise-la : tout peut tomber ! | 150 |
| 7 | Tue des mobs : 15 | Chaque mob hostile rapporte. Le plus simple : la nuit, avec l'armure du kit. | 250 |
| 8 | Rejoins un clan ou crée le tien | Ensemble, c'est plus simple : base, coffre et guerres communs. La liste des clans est dans la fenêtre. | 300 |
| 9 | Mets un objet aux enchères | Tiens un objet et écris /ah sell et un prix. Les joueurs paient plus que la boutique ! | 250 |
| | **Le grand prix** | | **2500 + une clé de caisse** |

**Survie**

| | Étape | Conseil | Récompense |
|---|---|---|---|
| 1 | Ouvre le menu | Tout y est : argent, boutique, métiers, protections. Clic droit avec l'horloge de la case 9 ou le bouton ci-dessous. | 100 |
| 2 | Prends un métier | Le mineur est payé au minerai, le fermier à la récolte, le chasseur aux mobs. Plus le niveau monte, plus ça paie. | 200 |
| 3 | Abats des arbres à la scierie : 5 | Frappe un tronc à la hache plusieurs fois : l'arbre tombe et tu es payé. Les arbres repoussent. | 200 |
| 4 | Gagne en vendant : 500 | Tiens un objet et écris /sell, ou mets tout dans la fenêtre de vente. | 200 |
| 5 | Achète quelque chose à la boutique | Blocs, nourriture, outils, par catégories. Clique sur un objet et choisis la quantité. | 150 |
| 6 | Pose ta première protection | Achète un bloc de protection et pose-le là où sera ta maison. C'est pour toujours : personne n'y casse ni ne prend rien. | 200 + une clé de caisse |
| 7 | Prends la récompense du jour | Viens chaque jour : plus la série est longue, plus la récompense est grosse. | 100 |
| 8 | Aide un villageois | Apporte ce qu'un villageois demande : il paie et te fait confiance. Plus de confiance, meilleure paie. | 250 |
| 9 | Dépose de l'argent à la banque | L'argent en banque grossit tout seul et n'est pas perdu à la mort. | 200 |
| 10 | Mets un objet aux enchères | Tiens un objet et écris /ah sell et un prix. Les joueurs paient plus que la boutique ! | 250 |
| | **Le grand prix** | | **2500 + une clé de caisse** |

**Modifier les étapes.** « Parcours du débutant » → la carte. Les étapes vont de haut en bas : Maj+clic monte une étape, Maj+clic droit la supprime, « Ajouter » en ajoute une. Dans la fiche d'une étape : « Nom », « Conseil », « Quoi faire », « Combien », « Ce que ça ouvre » et la récompense. « Réglages communs » : le grand prix, les cartes et où mène le bouton « Aller sur cette carte ». « Un parcours pour une autre carte » crée un parcours pour toute autre carte.

**Ce qui peut être une étape** (et une quête de `/quests`)

| Type | Quoi faire |
|---|---|
| `sell-money` | Gagner en vendant |
| `sell-items` | Vendre des objets |
| `mine` | Miner du minerai |
| `kill` | Tuer des mobs |
| `chop` | Abattre à la scierie |
| `auction-lot` | Mettre un lot aux enchères |
| `auction-sell` | Vendre aux enchères |
| `auction-buy` | Acheter aux enchères |
| `case-open` | Ouvrir une caisse |
| `casino-play` | Jouer au casino |
| `daily` | Prendre la récompense du jour |
| `helper` | Demande d'un villageois |
| `job-join` | Prendre un métier |
| `clan-join` | Rejoindre ou créer un clan |
| `privat-place` | Poser une protection |
| `shop-buy` | Acheter à la boutique ou au marchand |
| `kit` | Prendre un kit |
| `menu` | Ouvrir le menu |
| `bank` | Déposer à la banque |
| `pay` | Envoyer de l'argent à un joueur |
| `order` | Passer une commande |
| `realty` | Acheter ou louer une maison |
| `map-visit` | Visiter une carte |

- Si la fonction d'une étape est coupée (pas d'enchères, pas de scierie, pas de WorldGuard), elle est passée toute seule.
- Ce que le débutant a fait en avance compte aussitôt quand vient son tour.
- On peut passer une étape : `/path` → Maj+clic droit. Alors pas de récompense pour elle ni de grand prix à la fin. Pour l'interdire : `allow-skip: false`.
- « Rappeler toutes les » : l'étape en cours est répétée dans le chat ; 0, jamais.
- Placeholders pour TAB et le scoreboard : `%ibeco_path%`, l'étape en cours ; `%ibeco_path_step%`, `3/9`. Vides pour ceux qui ne font pas le parcours.
- **Le bouton « Aller sur cette carte »** (1.5.8) emmène le nouveau sur la carte de ce parcours. Rien à régler : le lieu vient des cartes choisies pour le parcours, quel que soit leur nom.
  - Si le groupe de cette carte a un hub ou un lobby (`hub`, `lobby` ou `spawn` dans le nom du monde), le joueur y arrive. Sinon, dans le monde normal de la carte : `anarchy: [Anarchy, Anarchy_Hub]` mène à `Anarchy_Hub`, `survival: [survival1, survival1_nether]` à `survival1`.
  - Depuis le hub commun, c'est immédiat. Depuis une autre carte, il faut rester immobile 5 secondes, pour que personne ne fuie un combat ainsi.
  - Un autre lieu ? Le parcours → « Réglages communs » → **Bouton « Aller sur cette carte »** → choisissez un monde dans la liste. « Tout seul » remet comme avant. Si les cartes sont sur un autre serveur du réseau, le menu du hub s'ouvre, avec le bouton de cette carte.
- La même chose dans le fichier `game/newbie-path.yml`. Commande `/path`, permission `ibeconomy.path` (tout le monde l'a).

<a id="item-transfer"></a>
## 62. Transférer des objets entre Anarchies: `/moveitems` (1.5.8)

Le serveur a plusieurs Anarchies et un joueur veut passer sur une autre avec ses affaires. Il va voir le villageois « Transfert d'objets », choisit une Anarchie, dépose les objets dans une fenêtre et paie des rubis. Les objets quittent l'inventaire et attendent sur l'autre Anarchie dans `/ibmail`. Un seul prix pour tout le transfert : une épée ou 45 piles coûtent pareil.

<p align="center"><a href="images/gallery/1.5.8-moving.png"><img src="images/gallery/1.5.8-moving.png" alt="Transfert d'objets : le villageois, la fenêtre avec les objets et le prix, le choix de l'Anarchie" width="700"></a><br><sub>Transfert d'objets : le villageois, la fenêtre avec les objets et le prix, le choix de l'Anarchie</sub></p>

Marche sur un serveur à plusieurs cartes et dans un réseau de serveurs. Les inventaires de Multiverse-Inventories et des plugins semblables ne sont pas touchés.

**Ce que fait le joueur**

1. Il va sur l'Anarchie où sont les objets. Il clique le villageois ou tape `/moveitems`.
2. Il voit toutes les autres Anarchies : le prix et combien de joueurs y sont. Il clique celle qu'il veut.
3. Il pose les objets dans les cases du haut ou appuie sur « Tout déposer » : tout ce qui est permis y va, l'armure portée reste.
4. S'il veut, il appuie sur « Emporter de l'argent » : 25 %, 50 %, 75 % ou tout l'argent de cette carte. Aucun rubis de plus pour cela.
5. Il appuie sur le bouton vert « Transférer », puis encore une fois : « Sûr ? ». Les rubis ne sont pris qu'à ce moment.
6. Il va sur cette Anarchie. Le chat affiche le bouton **[Ouvrir le courrier]** : un clic, puis tout prendre. Le bouton « Vos objets sont ici » de la fenêtre `/moveitems` et la commande `/ibmail` ouvrent la même chose.

Il change d'avis avant de payer — fenêtre fermée, départ du serveur, mort, téléportation — les objets reviennent (après une mort ils tombent avec le reste).

**Réglage : un serveur, plusieurs Anarchies**

1. Une Anarchie, c'est une ligne dans `world-groups` de `config.yml`, avec son hub : `anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]`. Les noms sont libres. [Comment faire plusieurs Anarchies](#several-anarchies).
2. Allez sur la première Anarchie ou dans son hub, à l'endroit du villageois. `/ibe editor` → « Transfert d'objets » → « Placer le villageois » avec Shift+clic gauche. Cette carte entre d'elle-même dans la liste.
3. « Ajouter une carte » → choisissez les autres cartes, une par une ou « Ajouter toutes les Anarchies ». Elles viennent de `world-groups`, rien à taper. Rien à confirmer non plus : on peut déjà transférer entre toutes les cartes de la liste, aller et retour.
4. Placez aussi un villageois sur les autres cartes, ou laissez les joueurs y taper `/moveitems`. Puis appuyez sur « Ouvrir comme un joueur » et regardez la fenêtre.

**C'est la liste qui décide, pas les noms.** Une carte absente de la liste ne reçoit rien. Survie, on ne l'ajoute donc tout simplement pas. Le hub et son Anarchie forment un groupe, donc une ligne de la liste : le joueur envoie ses objets depuis le hub d'une Anarchie et les reprend avec `/ibmail` dans le hub de l'autre.

<a id="item-transfer-example"></a>
### Exemple : 4 Anarchies du début à la fin

Supposons que vous ayez 4 Anarchies identiques. Chacune a son hub, et du hub le joueur est téléporté sur la carte. Prenez vos propres noms de mondes, ceux-ci sont un exemple.

**Étape 1. Groupes de cartes.** Fichier `plugins/IBEconomy/config.yml`, section `world-groups`. Une Anarchie, c'est une ligne : à gauche le nom du groupe ; entre crochets son hub, la carte, le Nether et l'End.

```yaml
world-groups:
  anarchy: [Anarchy_Hub, Anarchy, Anarchy_nether, Anarchy_the_end]
  anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]
  anarchy3: [Anarchy_Hub3, Anarchy3, Anarchy3_nether, Anarchy3_the_end]
  anarchy4: [Anarchy_Hub4, Anarchy4, Anarchy4_nether, Anarchy4_the_end]
```

**Étape 2. De jolis noms.** Section `group-names` du même fichier. C'est ainsi que les joueurs verront les Anarchies dans les fenêtres. Pas utile : passez.

```yaml
group-names:
  anarchy: "Anarchie"
  anarchy2: "Anarchie 2"
  anarchy3: "Anarchie 3"
  anarchy4: "Anarchie 4"
```

Enregistrez le fichier et tapez `/ibe reload`.

**Étape 3. Un inventaire commun au hub et à son Anarchie.** Si Multiverse-Inventories sépare les inventaires, le hub et la carte d'une Anarchie doivent y être dans un même groupe (commande `/mvinv group`). Sinon les objets pris dans le courrier au hub restent au hub. Pas de séparation : passez.

**Étape 4. Le villageois.** Allez au hub de la première Anarchie, à l'endroit voulu. `/ibe editor` → « Transfert d'objets » → Shift+clic gauche sur « Placer le villageois ». « Anarchie » apparaît aussitôt dans la liste.

**Étape 5. Les autres Anarchies.** Dans la même fenêtre : « Ajouter une carte » → « Anarchie 2 ». De même « Anarchie 3 » et « Anarchie 4 ». N'ajoutez pas les hubs à part : ils sont déjà dans leurs groupes.

**Étape 6. Des villageois dans les autres hubs.** Allez aux hubs 2, 3 et 4 et placez-en un dans chacun, comme à l'étape 4.

**Ce que vous devez obtenir.** Quatre icônes dans la fenêtre « Transfert d'objets » : Anarchie, Anarchie 2, Anarchie 3, Anarchie 4, et l'interrupteur affiche « Ça marche, cartes de destination : 4 ». Dans le fichier `game/item-transfer.yml` cela donne :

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

**Vérifiez.** Au hub de la première Anarchie, cliquez le villageois → « Anarchie 2 » → déposez un objet → deux fois le bouton vert. Allez au hub 2 et tapez `/ibmail` : l'objet y est. Renvoyez-le de la même façon.

**Cinq Anarchies, dix, davantage** : pareil, une ligne de plus dans `world-groups`, `/ibe reload`, « Ajouter une carte », un villageois dans le nouveau hub.

**Des Anarchies sur plusieurs serveurs.** Leurs mondes peuvent porter les mêmes noms, mais le nom du groupe à gauche doit différer sur chaque serveur : `anarchy: [Anarchy_Hub, Anarchy]` sur le premier, `anarchy2: [Anarchy_Hub, Anarchy]` sur le deuxième. Voyez ensuite « Réseau de serveurs » plus bas.

**Une nouvelle Anarchie a ouvert**

`/ibe editor` → « Transfert d'objets » → « Ajouter une carte » → la nouvelle. C'est tout : chaque joueur la voit dans la fenêtre, au prix commun de 50 rubis. Si vous voulez, donnez-lui son prix, son nom et son icône et placez-y un villageois. Il peut y avoir autant d'Anarchies que vous voulez, dix ou plus.

**Les boutons d'une carte**

Cliquez une carte de la liste pour ouvrir sa fiche.

| Bouton | Ce qu'il fait |
|---|---|
| Prix d'un transfert vers ici | Clic +5, clic droit −5, Shift+clic — taper un nombre. 0 — gratuit. Pas touché — le prix commun s'applique |
| Ouverte aux transferts | Éteint — rien n'arrive ici, mais on peut emporter ses objets d'ici. C'est ainsi qu'on fait un transfert à sens unique : de l'Anarchie 1 vers la 2, sans retour |
| Nom | Le nom de la carte dans la fenêtre : `&c&lAnarchie 2`. Vide — le nom de `config.yml` |
| Icône | Cliquez n'importe quel objet de votre inventaire, en bas |
| Jour d'ouverture | Utile seulement pour « Nouvelle carte fermée, jours » |
| Supprimer | Shift+clic. L'horloge (annuler) la ramène |

Dans la liste : Shift+clic — une place avant, Shift+clic droit — supprimer.

**Réglages communs**

`/ibe editor` → « Transfert d'objets » → « Réglages communs ». La même chose est dans le fichier `game/item-transfer.yml`.

| Réglage | Au départ | Ce que ça veut dire |
|---|---|---|
| `price` | `50` | prix d'un transfert pour les cartes sans prix à elles |
| `currency` | vide | vide — la monnaie de don (rubis) ; ou le nom d'une autre, par exemple `dollars` |
| `per-day` | `3` | combien de transferts par jour a un joueur, 0 — sans limite |
| `new-map-days` | `0` | une nouvelle Anarchie est fermée aux transferts tant de jours après son ouverture, pour que les riches ne la prennent pas. 0 — ouverte tout de suite |
| `combat-seconds` | `15` | après un combat avec un joueur, pas de transfert pendant tant de secondes |
| `slots` | `45` | combien de piles tiennent dans un transfert, 1–45 |
| `money.enabled` | `true` | le bouton « Emporter de l'argent » |
| `money.fee-percent` | `0` | frais sur l'argent, % |
| `money.max` | `0` | pas plus que cela par transfert, 0 — sans limite |
| `blocked` | shulkers, coffres, tonneaux, sacs | ce qui ne se transfère pas ; `*` — n'importe quelles lettres : `"*SHULKER_BOX"` |
| `private-blocks` | `false` | `true` — les blocs de protection se transfèrent. Au départ non : sur la nouvelle carte, on les fabrique ou les achète à nouveau. Les blocs ordinaires de fer, d'or et de diamant n'en sont pas et se transfèrent |

Jamais transférés, quels que soient les réglages : billets et pièces, l'objet du menu et tout ce qui contient des objets. Les protections déjà posées restent toujours sur leur carte.

**Exemple du fichier**

```yaml
# plugins/IBEconomy/game/item-transfer.yml
price: 50
per-day: 3
maps:
  anarchy: {}                 # prix commun
  anarchy2:
    price: 80                 # son propre prix
    name: "&c&lAnarchie 2"
    icon: TNT
  anarchy3:
    opened: "2026-12-28"      # pour new-map-days
```

Modifié à la main : `/ibe reload`.

**Réseau de serveurs (BungeeCord, Velocity)**

1. Le réseau doit déjà marcher : une base MySQL et `network.enabled: true` sur chaque serveur. [Comment relier les serveurs](NETWORK.fr.md).
2. Sur le premier serveur, remplissez la liste dans l'éditeur. L'Anarchie d'un autre serveur n'est pas parmi les cartes prêtes : appuyez sur « Écrire le nom » et tapez son groupe dans `world-groups` de ce serveur, par exemple `anarchy2`.
3. Copiez `game/item-transfer.yml` sur tous les serveurs et tapez-y `/ibe reload` : la liste et les prix doivent être identiques partout.
4. Placez un villageois sur chaque serveur.

Le joueur transfère les objets, passe sur l'autre serveur comme d'habitude et les prend là-bas avec `/ibmail`. La limite par jour est commune à tout le réseau. Un objet n'est remis que par un seul serveur, il ne peut donc pas être doublé.

**Commandes, permissions, placeholders**

| Quoi | Pour quoi |
|---|---|
| `/moveitems` · `/itemmove` | ouvrir la liste des Anarchies |
| `/moveitems anarchy2` | ouvrir tout de suite la fenêtre de cette Anarchie |
| `/ibtrader create mover item-mover` | placer le villageois par commande |
| `/ibholo create move1 button moveitems` | un bouton hologramme |
| `[action] moveitems` | un bouton dans votre menu |
| `ibeconomy.moveitems` | peut transférer des objets, tout le monde l'a |
| `ibeconomy.moveitems.unlimited` | sans limite par jour, personne ne l'a |
| `%ibeco_moveitems_left%` | combien de transferts restent aujourd'hui, `∞` — sans limite |
| `%ibeco_moveitems_price%` | le prix commun |

**Si quelque chose ne va pas**

| Ce qu'on voit | Pourquoi |
|---|---|
| « D'ici, il n'y a pas encore de destination » | Aucune autre carte dans la liste. Ajoutez-en une |
| « Les objets se transfèrent seulement depuis ces cartes » | La carte n'est pas dans la liste et n'a pas de villageois, par exemple le hub commun ou Survie |
| Message : cet objet ne se transfère pas | Un shulker, un coffre ou autre chose de `blocked` |
| « Plus de transferts pour aujourd'hui » | La limite par jour. Elle repart à minuit |
| Après le transfert, les objets ne sont pas dans l'inventaire | Ils sont dans `/ibmail`, et seulement sur l'Anarchie d'arrivée. Ils attendent aussi longtemps qu'il faut |
| `/mail` montre le courrier d'un autre plugin | CMI et EssentialsX ont la même commande. Cliquez **[Ouvrir le courrier]** dans le chat ou tapez `/ibmail` : c'est toujours le courrier d'IB Economy |
| Comment l'éteindre | `/ibe editor` → « Transfert d'objets » → le premier bouton, ou `enabled: false` |

---

<a id="v160"></a>
## 63. Nouveau dans 1.6.0 : par où commencer

Cette version apporte des arènes PvP et des arènes de duel, un mode combat (à la place de DeluxeCombat), un airdrop, un marchand secret, des concours, un boss, un coursier, une sauvegarde complète et une deuxième page de l'éditeur. Tout se fait à la souris, rien à écrire dans les fichiers.

Après la mise à jour, aucune nouveauté ne s'active seule : cochez d'abord les cartes. Les menus de vos joueurs restent aussi comme avant, vous ajoutez les nouveaux boutons vous-même.

**Vous venez de la 1.5.8 ?** Arrêtez le serveur, remplacez le jar, relancez. Le plugin fait le reste :

- l'argent, les hologrammes, les villageois, les caisses, les menus et vos réglages restent. L'ancien `config.yml` est gardé dans `backups/config` ;
- rien de nouveau ne démarre tout seul : cochez d'abord les cartes ;
- quelques prix de `/shop` changent : pomme dorée enchantée 90 → 20 rubis, 16 pommes dorées 60 → 20 rubis, et sur Anarchie les pommes, la TNT et les charges de vent sont un peu moins chères. Si vous aviez mis votre prix, il reste ;
- les articles de combat d'Anarchie ont deux prix : clic gauche en dollars, clic droit en rubis (ou l'inverse). Les deux se changent dans « Boutiques des maps » ; pour retirer le second, mettez 0 ;
- le bouton « Arène PvP » des menus Anarchie et Survie ouvre l'arène du plugin. Tant qu'il n'y en a pas, il lance `/warp pvp`, comme avant. Si cette commande n'existe pas non plus, le joueur lit que le PvP n'est pas encore configuré.

| Ce qui est nouveau | | |
|---|---|---|
| **[Arènes PvP](#pvp-arena)** | `/arena` | arène ronde ou rectangulaire, clôture invisible, règles propres, récompense par victoire, tableau et top |
| **[Duels avec mise](#duels)** | `/duel` | un joueur en défie un autre, le vainqueur prend la cagnotte |
| **[Mode combat](#combat-mode)** | `/pvpmode` | après un coup, pas de fuite par commande ; qui quitte le jeu est mort |
| **[Airdrop](#airdrop)** | `/mapevents` | une caisse d'objets tombe du ciel, les coordonnées sont dans le chat |
| **[Marchand secret](#secret-trader)** | `/mapevents` | vient peu de temps avec des objets rares |
| **[Concours](#contests)** | `/contest` | qui pêche, mine ou coupe le plus |
| **[Boss](#boss)** | `/mapevents` | tous le frappent ensemble, la récompense est partagée selon les dégâts |
| **[Coursier](#courier)** | `/courier` | porter un colis contre de l'argent |
| **[Boussole](#event-compass)** | `/ibe editor` | une flèche vers le largage, le marchand secret et le destinataire du colis ; réglable séparément. Les admins ont un bouton de téléportation |
| **[Objets de combat](#battle-items)** | `/battleitems` | la liste des objets de combat et leurs recettes |
| **[Coffre de la mort](#death-chest)** | `/mapevents` | selon l'horaire dans une arène PvP, le premier arrivé le prend |
| **[Boutiques des cartes à la souris](#server-shop)** | `/ibe editor` | catégories, articles, prix et monnaies du `/shop` de chaque carte |
| **[Vos propres stickers](#stickers)** | `/ibe editor` | vos packs, vos mots et 16 couleurs |
| **[Piège : un cube d'obsidienne](#trap)** | `/trap` | la recette et l'usage du piège |
| **[Sauvegarde complète](#full-backup)** | `/ibe backup` | toute la base et tous les fichiers dans une archive |
| **[Éditeur, page 2](#editor-page-2)** | `/ibe editor` | passe, événements, succès, clans, casino et toutes les nouveautés |
| **[Prix pour les trois premiers](#boss-prizes)** | `/ibe editor` | argent, objets et commandes pour les places 1–3 : boss et concours |
| **[Mots dans les commandes](#command-words)** | `/ibe editor` | `%player%`, tout placeholder et des exemples prêts |
| **[Chaque bouton de la page 2](EDITOR.fr.md)** | `/ibe editor` | ce qu’il fait, la valeur de départ, la clé du fichier |
| **[Chaque commande](#every-command)** | — | autres noms, sous-commandes, permissions |

<a id="work-maps"></a>
### Cochez d'abord les cartes

Chaque nouvelle fonction ne marche que sur les cartes choisies. Aucune carte cochée : elle ne marche nulle part, même si la fonction est activée.

1. Tapez `/ibe editor` et appuyez en bas sur « Page suivante ».
2. Cliquez la fonction voulue, par exemple « Largage ».
3. Appuyez sur « Où ça marche ». La liste de toutes les cartes de votre serveur s'ouvre.
4. Cliquez les cartes où cela doit marcher : les cartes choisies sont cochées. C'est prêt, rien à recharger.

> [!IMPORTANT]
> Une carte est un groupe de `world-groups` dans `config.yml`. Le monde normal, le Nether et l'End d'une Anarchy avec son hub forment une seule carte. S'il manque une carte dans la liste, ajoutez-la d'abord là-bas.
>
> Pas encore de groupes de cartes (`world-groups: {}`, comme juste après l’installation) ? La liste montre alors les mondes eux-mêmes. Cochez votre monde normal, par exemple `world` : son Nether et son End suivent.

La même chose dans un fichier :

```yaml
# plugins/IBEconomy/events/airdrop.yml
maps: [anarchy, anarchy2]
```

**« Où ça marche » et « Dans quel monde (facultatif) » : la différence**

| Bouton | Ce qu'il montre | Ce qu'il fait |
|---|---|---|
| « Où ça marche » | les cartes | **active** la fonction. Aucune cochée : elle ne marche nulle part |
| « Dans quel monde (facultatif) » | les vrais mondes des cartes cochées : hub, monde normal, Nether, End | précise seulement lequel. Il n'active rien |

Le second bouton existe pour l'airdrop, le marchand secret, les concours et le coursier ; on n'est pas obligé d'y toucher. Rien de coché : la caisse et le marchand apparaissent dans le monde normal de la carte, pas dans son hub. Le plugin reconnaît un hub au mot `hub`, `lobby` ou `spawn` dans le nom du dossier. Votre hub s'appelle autrement ? Cochez le bon monde dans « Dans quel monde (facultatif) » et aucune erreur n'est possible. Plusieurs mondes cochés : un au hasard à chaque fois.

**Exemple.** La carte « Anarchie » contient les mondes `anarchy_lobby`, `anarchy` et `anarchy_nether`. Dans « Où ça marche » vous cochez « Anarchie ». L'airdrop tombe dans `anarchy`. Pour qu'il tombe aussi dans le Nether, cochez `anarchy` et `anarchy_nether` dans « Dans quel monde (facultatif) ».

<a id="editor-page-2"></a>
### Éditeur, page 2

Le bouton « Page suivante » est en bas de `/ibe editor`. Chaque fenêtre marche pareil : un clic sur une icône change la valeur, un clic droit diminue un nombre, Shift + clic — écrire la vôtre. Une erreur ? L'horloge en haut remet tout comme avant.

Chaque bouton de cette page, sa valeur au départ et sa place dans le fichier : **[la liste complète](EDITOR.fr.md)**.

<p align="center"><a href="images/gallery/1.6.0-editor.png"><img src="images/gallery/1.6.0-editor.png" alt="La page 2 de l'éditeur, les boutiques des cartes et les réglages du coursier" width="800"></a><br><sub>La page 2 de l'éditeur, les boutiques des cartes et les réglages du coursier</sub></p>

| Bouton | Ce que l'on change |
|---|---|
| Pass de saison | niveaux du passe de saison : expérience, récompenses gratuites et payantes |
| Événements économiques | jours et heures des événements, multiplicateurs d'argent, remises, cartes |
| Succès | objectifs et récompenses, vous pouvez ajouter les vôtres |
| Stickers | stickers dans le chat et la liste des joueurs : packs, prix, vos signes |
| Boosters | prix d'un booster, sa force et sa durée en minutes |
| Codes promo | vos codes : argent, objets, combien de fois un code sert |
| Annonces payantes | prix et pause des annonces payantes |
| Forgeron | prix des réparations et enchantements, ce qui n'est pas vendu |
| Boissons | boissons et vapes : effets, prix, durée |
| Entrepôt personnel | pages du stockage et leur prix |
| Casino | mises et images des machines à sous |
| Clans | prix de création, argent, rôles, niveaux, expérience, tâches, boosters, guerres, bases |
| Boutiques des maps | `/shop` de chaque map : catégories, articles, prix, équipement, livres, potions |
| Largage · Marchand secret · Concours · Boss · Coursier | événements de la carte : horaire, lieux, objets et prix. « Lancer maintenant » lance tout de suite, « Arrêter » arrête |
| Arènes PvP et de duel · Duels avec mise · Mode combat | hache dorée, nouvelle arène, clôture, villageois, mises, règles du combat |
| Objets de combat | recettes, durée, rayon et effets, les cartes de tous les objets et du piège |
| Coffre de la mort | dans quelles arènes, horaire, objets et chances |

Pour activer ou couper entièrement une nouveauté : `/ibe editor` → « Fonctions : oui / non ». Toutes les fonctions du plugin y sont, les nouvelles aussi.

<a id="window-looks"></a>
### Votre propre style des nouvelles fenêtres

Dans les fenêtres de l'arène, des duels, des événements, de l'airdrop, du marchand secret, du concours, du boss et du coursier, on change le titre et sa couleur, le verre du bord (cadre), le verre intérieur (remplissage) et les textes sur le verre.

À la souris : `/ibe editor` → « Menus » → la fenêtre. Ou le bouton « Aspect de la fenêtre » dans la fiche de la fonction.

Dans un fichier, c'est `game/windows.yml`. Un `title` vide donne le titre prêt que chaque joueur voit dans sa langue. Votre propre titre sera le même pour tous.

---

<a id="pvp-arena"></a>
## 64. Arènes PvP: `/arena` (1.6.0)

Un lieu où tout le monde se bat contre tout le monde. À chaque mort, par un joueur, un boss, des mobs ou une chute, les objets tombent et vont à qui les ramasse ; les niveaux restent et un meurtre est payé. Personne n'entre ni ne sort par hasard.

<p align="center"><a href="images/gallery/1.6.0-arena.png"><img src="images/gallery/1.6.0-arena.png" alt="Une arène PvP : la clôture invisible avec un dôme, les villageois d'entrée et de sortie, le tableau et le classement" width="800"></a><br><sub>Une arène PvP : la clôture invisible avec un dôme, les villageois d'entrée et de sortie, le tableau et le classement</sub></p>

**Ce que voit le joueur**

1. Il clique un villageois ou un hologramme, ou tape `/arena`. La fenêtre montre toutes les arènes de la carte : combien de combattants, ce qui arrive aux objets, la récompense et les meilleurs.
2. Il clique une arène et apparaît à un endroit au hasard dedans. Les 5 premières secondes il est protégé : on ne le frappe pas et il ne peut frapper personne.
3. À droite un tableau apparaît tout seul : combattants, victoires, morts, série, gains, place au top.
4. S'il meurt, il est aussitôt dehors. Tué par un joueur, ses objets restent dans l'arène et chacun peut les prendre. Il peut revenir.
5. Pour sortir, il clique le villageois de la sortie ou tape `/arena leave` et sort aussitôt. L'arène ne met personne dehors. Pas de sortie pendant un combat. Quitter le jeu en combat, c'est mourir.

Il y a deux sortes d'arènes. **Arène PvP** — tous contre tous, entrée libre. **Arène de duel** — deux joueurs seulement, les autres n'entrent pas ; elle sert à [`/duel`](#duels). Les deux peuvent être clôturées.

Le bouton « Arène PvP » du menu d'une carte ouvre la même fenêtre que `/arena`. S'il n'y a pas encore d'arène, il lance `/warp pvp`, si vous avez ce warp. Sinon le joueur voit que le PvP n'est pas encore configuré.

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#arenas).

<a id="arena-make"></a>
### Faire une arène en une minute

1. Construisez un lieu de combat ou prenez-en un prêt. Placez-vous là.
2. `/ibe editor` → « Page suivante » → « Arènes PvP et de duel » → « Prendre la hache dorée ». C'est la hache dorée du plugin, une hache dorée ordinaire ne marche pas.
3. Arène ronde : clic gauche sur le bloc du centre, clic droit sur un bloc du bord. Rectangulaire : deux coins opposés.
4. Revenez dans la même fenêtre, appuyez sur « Nouvelle arène PvP » ou « Nouvelle arène de duel » et choisissez la forme. Le plugin crée lui-même la région WorldGuard et coche la carte.
5. Ouvrez l'arène dans la liste et appuyez sur « Clôturer l'arène ». Le plugin pose des blocs invisibles sur le bord et au-dessus, seulement là où il y a de l'air ; vos murs ne sont pas touchés. Le même bouton retire la clôture.
6. « Placer un villageois » → « Villageois : entrée » : placez-vous dehors, là où sera l'entrée, et cliquez. Puis « Villageois : sortie » — il se met à l'intérieur, près du bord.
7. Entrez vous-même et vérifiez. La récompense par victoire se change dans la fiche de l'arène.

<p align="center"><a href="images/gallery/1.6.0-arena-editor.png"><img src="images/gallery/1.6.0-arena-editor.png" alt="Les arènes dans l'éditeur : la liste, les boutons d'une arène PvP et d'une arène de duel" width="800"></a><br><sub>Les arènes dans l'éditeur : la liste, les boutons d'une arène PvP et d'une arène de duel</sub></p>

> [!TIP]
> Vous avez déjà une région WorldGuard avec une ancienne arène ? Marquez le même endroit avec la hache et créez une arène du plugin. Sa région a la priorité 15 et passe devant l'ancienne. Si l'ancienne est plus haute, augmentez « Priorité de la région WorldGuard » dans la fiche.

Hauteur : l'arène prend tout ce qui est entre les deux blocs marqués, plus une réserve au-dessus. Si les joueurs sautent plus haut, cliquez le second point plus haut.

WorldGuard n'est pas obligatoire : sans lui, le plugin protège lui-même les blocs de l'arène.

<a id="arena-settings"></a>
### Tous les boutons d'une arène

Un clic sur l'arène dans la liste ouvre sa fiche. On peut changer à tout moment, même pendant un combat.

| Bouton | Ce qu'il fait |
|---|---|
| S'y téléporter · Montrer la limite | vous amène au centre ; montre le bord avec des particules 15 secondes, visible par vous seul |
| Clôturer l'arène | blocs invisibles autour et au-dessus, un second clic ne retire qu'eux |
| Toit de la clôture · Hauteur du dôme | le toit plat est à la hauteur des murs. Le dôme part du haut des murs et monte doucement vers le centre : murs jusqu'à 85, hauteur du dôme 16 — 101 au centre. 0 — la hauteur est calculée. Une clôture déjà posée se refait seule en quelques secondes |
| Remarquer l'endroit | nouveaux points de la hache dorée pour une arène prête ; retirez d'abord l'ancienne clôture |
| Où sortir | où va le joueur après la sortie ou la mort : là où vous êtes ou là d'où il venait |
| Où l'on apparaît | à un endroit au hasard ou aux points que vous avez marqués |
| Protection à l'entrée, secondes | combien de secondes un nouvel arrivant ne peut être frappé ; 0 — pas de protection |
| Objets gardés à la mort · Niveaux gardés à la mort | `keep-items` : coupé, les objets vont à celui qui a tué ; activé, ils restent toujours ; `keep-levels` : pareil pour les niveaux |
| Prix d'entrée | 0 — gratuit ; l'argent va au trésor |
| Ce qui est permis | perles, pommes, potions, boissons, totems, boucliers, arcs, cristaux, tridents, masses, cannes à pêche. Le fruit de chorus, les élytres et le vol sont interdits au départ |
| Autres objets interdits | n'importe quels objets, par exemple `NETHERITE_*` ou `FIREWORK_ROCKET` |
| Commandes interdites dans l'arène | ne marchent pas dans l'arène, même sans combat : maison (`sethome`), appeler des amis (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, réparation. La liste se change ; `sethome` bloque aussi `/cmi sethome`. Dans les réglages communs des arènes |
| Seulement par l'entrée | on n'entre pas à pied, seulement par l'entrée |
| `reward` | récompense par victoire : argent, autre monnaie, objets, commandes |
| Même victime comptée, fois par jour · Compter une même IP | contre la triche : la même victime compte 10 fois par jour, les joueurs d'une même adresse ne comptent pas du tout |

<a id="arena-help"></a>
**Si quelque chose ne va pas**

| Ce qu'on voit | Que faire |
|---|---|
| On ne voit pas s'il y a une clôture | Ouvrez l'arène → **Montrer la limite**. Ou bien `/gamemode creative`, prenez une barrière (`/minecraft:give @s barrier`) dans la main principale et approchez-vous : les blocs invisibles s'affichent |
| Les joueurs sortent par le haut | Cliquez sur **Clôturer l'arène**. Le bouton **Toit de la clôture** est au même endroit : plat ou en dôme. L'arène est trop basse ? Marquez-la de nouveau avec un second point plus haut |
| Les joueurs ne peuvent pas se frapper | Les 5 premières secondes après l'entrée sont protégées. Tant que le boss est en vie, tous ne combattent que lui : `no-pvp: true` dans les réglages communs du boss |
| Le boss ou le coffre de la mort ne vient pas | Ils ne viennent que dans les arènes PvP, pas dans celles de duel. Vérifiez quelles arènes sont cochées et la difficulté du monde : en paisible, il n'y a pas de mobs |

<a id="arena-board"></a>
### Le tableau de l'arène et TAB

Le tableau apparaît à l'entrée et disparaît à la sortie : l'ancien revient tout seul. Si vous avez TAB, il cède la place au nôtre pendant ce temps. Rien à régler.

Les lignes, le titre et un aspect à part pour le duel se changent dans « Arènes PvP et de duel » → « Réglages communs » ou dans le fichier. En bas se trouve l'adresse de `server-site`.

**Tableau du duel (1.6.2) :** l'adversaire et ses cœurs, votre ping et le sien, la mise et le temps restant. Lignes : `board.duel-lines` ; nouvelles valeurs : `%enemy_hearts%`, `%ping%`, `%enemy_ping%`.

```yaml
# plugins/IBEconomy/pvp/arenas.yml
board:
  enabled: true
  mode: own            # own · off
```

Vous voulez que TAB dessine le tableau ? Mettez `mode: off` et ajoutez deux tableaux dans TAB. Ils doivent être AU-DESSUS de l'ordinaire : TAB montre le premier qui convient.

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

Ces placeholders marchent dans tout plugin avec PlaceholderAPI : chat, liste des joueurs, hologrammes. Hors de l'arène ils sont vides.

<a id="arena-tops"></a>
### Top, hologrammes et statues

Les victoires en arène comptent dans le top général (`/tops kills`) et dans le top de l'arène (`/tops arena`). Il y a un top du jour, de la semaine, du wipe et de tout le temps.

```
/arena top                         # les meilleurs combattants : un clic change la période
/ibholo create a1 arena-top        # hologramme du top, tourne les pages
/ibholo create a2 arena-top-week   # seulement la semaine ; il y a aussi arena-top-day et arena-top-all
/ibholo create a3 arena-enter      # hologramme d'entrée : un clic ouvre les arènes
/ibstatue podium arena top:arena   # podium des trois meilleurs combattants
/ibholo create a4 duels-top
/ibstatue podium duels top:duels
```

Tout cela se fait aussi à la souris : `/ibe editor` → « Placer un hologramme ou un bouton », « Placer un marchand », « Placer des statues du top ». Tout texte se change ensuite comme d'habitude : Shift + clic droit dessus. Vous venez d'une ancienne version et voulez l'onglet arène dans `/tops` ? Ajoutez `arena` à `kinds` dans le fichier `game/tops.yml`.

**Si quelque chose ne va pas**

| Ce que l'on voit | Que faire |
|---|---|
| `/arena` écrit « Ce n'est encore ouvert sur aucune carte. » | Cochez la carte : « Arènes PvP et de duel » → « Réglages communs » → « Où ça marche » |
| Les joueurs ne peuvent pas se frapper | `server.properties` doit contenir `pvp=true`. Cherchez une autre région WorldGuard plus prioritaire avec `pvp deny`. Les membres d'un clan ne se frappent pas si c'est réglé ainsi dans le clan |
| Une victoire n'a pas compté | La même victime plus de 10 fois par jour ou des joueurs d'une même adresse : le chat le dit |
| Quelqu'un a traversé la clôture | L'arène a changé après la clôture. Retirez la clôture et reposez-la |
| Le tableau clignote | Deux plugins le dessinent à la fois. Gardez-en un : `mode: own` ou les lignes dans TAB |

---

<a id="duels"></a>
## 65. Duels avec mise: `/duel` (1.6.0)

Un joueur en défie un autre et choisit un des **trois duels** : avec les kits du serveur, pour l'argent ou pour tout. Les deux acceptent, les mises sont prélevées et le vainqueur prend la banque. La mise peut aussi être de 0.

<p align="center"><a href="images/gallery/1.6.0-duels.png"><img src="images/gallery/1.6.0-duels.png" alt="Duels : une arène sous un dôme, le villageois, le début du combat, le tableau et la fenêtre" width="800"></a><br><sub>Duels : une arène sous un dôme, le villageois, le début du combat, le tableau et la fenêtre</sub></p>

Vous avez changé d'avis ? Tant que personne n'a frappé, le villageois « Sortie » dans l'arène ou `/arena leave` annule le duel : au bout de 5 secondes (`leave-seconds`) les mises sont rendues, et vous pouvez bouger. Après le premier coup, plus de sortie. Pour voir l'arène et le tableau seul : `/duel test` ou la longue-vue dans la fiche de l'arène.

La durée d'un duel est `max-minutes` : 5 au départ, `0` — jusqu'à la victoire, et le tableau l'indique. Si personne ne frappe pendant `idle-minutes` minutes (2), c'est une égalité : mises rendues, arène libre. Un avertissement arrive 30 secondes avant. Tout est dans `/ibe editor` → page 2 → «Duels avec mise».

**Comment ça se passe**

1. `/duel` ouvre une fenêtre avec les têtes des joueurs. Cliquez sur une tête et choisissez un des trois duels ; la mise se règle au même endroit, `0` : sans mise. Plus vite : `/duel Steve argent 5000`.
2. L'adversaire voit dans le chat les boutons « accepter » et « refuser ». Il a 60 secondes. Les commandes marchent aussi : `/duel accept` ou `/duel deny`.
3. Les deux sont envoyés dans l'arène de duel, 5 secondes de compte à rebours, et le combat commence.
4. Le vainqueur reçoit la cagnotte, les deux reviennent là où ils étaient.

| Comment ça a fini | Que deviennent les mises |
|---|---|
| Un duelliste a tué lui-même l'adversaire | Il reçoit toute la cagnotte moins 5 % pour le trésor |
| Il y a d'autres joueurs dans l'arène | Ils ne peuvent pas blesser les duellistes, ni les duellistes les blesser : ni épée, ni flèche, ni potion, ni cristal. Les autres se battent entre eux comme d'habitude |
| Le temps est écoulé (5 minutes) | Égalité, les deux mises sont rendues |
| Un joueur a quitté le jeu | Il a perdu, la cagnotte va à l'adversaire |
| Expulsion ou redémarrage du serveur | Les deux mises sont rendues |

**Comment l'activer**

1. Faites une arène : « Arènes PvP et de duel » → « Nouvelle arène de duel » — [pas à pas](#arena-make). Faites-en deux s'il y aura beaucoup de duels : une arène accueille une paire.
2. « Duels avec mise » → « Où ça marche » → cochez la carte.
3. Placez un villageois : « Villageois : duels ». Facultatif, `/duel` marche sans lui.

Sans arène de duel, la paire se bat dans une arène PvP ordinaire parmi les autres. Vous ne voulez pas ? Désactivez `on-common-arena`.

```yaml
# plugins/IBEconomy/pvp/duels.yml
maps: [anarchy]
currency: ""            # vide — l'argent de la carte, rubies est possible aussi
min-stake: 0
max-stake: 100000
tax-percent: 5          # combien va au trésor
modes: {kit: true, money: true, all: true}
kit-reward: 0
kit-reward-per-day: 10
accept-seconds: 60
start-seconds: 5
max-minutes: 5
on-common-arena: true   # pas d'arène de duel — dans une ordinaire
allow-same-ip: false
protect: true           # les autres ne blessent pas les duellistes ; false — si, et s'ils tuent, les mises sont rendues
```

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#duels).

<a id="duel-modes"></a>
### Trois sortes de duels (1.6.2)

<p align="center"><a href="images/gallery/1.6.2-duel-modes.png"><img src="images/gallery/1.6.2-duel-modes.png" alt="Les trois types de duels et le tableau du combat" width="800"></a><br><sub>Les trois types de duels et le tableau du combat</sub></p>

| Duel | Avec quoi on se bat | Ce que perd le perdant |
|---|---|---|
| **Avec les kits du serveur** | les deux reçoivent le même kit ; les affaires personnelles sont rangées puis rendues après le combat | seulement la mise |
| **Pour l'argent** | ses propres affaires ; chacun garde son inventaire | la mise et ce qu'il a utilisé : pommes, potions, flèches |
| **Pour tout** | ses propres affaires | la mise et tout l'inventaire : il tombe, le vainqueur le ramasse |

Choisissez le rival dans la fenêtre `/duel`, chez le villageois des duels ou avec un hologramme (`/ibholo set <hologramme> click duel`), et la fenêtre des trois duels s'ouvre. Les commandes vont plus vite, `Tab` propose chaque mot dans la langue du joueur :

```
/duel Steve                    # choisir un des trois duels
/duel Steve kits épéiste       # kit du serveur, sans mise
/duel Steve kits épéiste 1000  # le même kit et 1000 chacun
/duel Steve argent 1000        # ses affaires, chacun les garde
/duel Steve tout 1000          # argent et tout l'inventaire
/duel Steve tout 0             # seulement l'inventaire, sans argent
```

- Les mots `kit`, `money` et `all` marchent dans toutes les langues.
- **Quitter le jeu pendant le combat, c'est perdre.** La victoire et les mises vont au rival. Avec les kits et pour l'argent, celui qui part garde son inventaire ; pour tout, il tombe.
- Dans un duel pour tout, le vainqueur a 10 secondes (`return-seconds`) pour ramasser les objets, puis il revient.
- Un des duels est inutile ? `/ibe editor` → page 2 → duels : désactivez-le. S'il n'en reste qu'un, pas de fenêtre de choix.
- Le bouton d'arène qui garde les objets concerne les combats ordinaires : le duel suit sa propre règle.

<a id="duel-kits"></a>
### Kits de duel : prêts et les vôtres (1.6.2)

Cinq kits sont prêts : **Épéiste**, **Guerrier** (bouclier et arbalète), **Archer**, **Potions** (force, vitesse, soin) et **Netherite** (totems et pommes enchantées). Un kit n'existe que pendant le combat : impossible de le jeter, de le mettre dans un coffre ou de le vendre, et il disparaît à la fin. Vos affaires, l'expérience et les effets reviennent, même si le serveur plante en plein combat. Chaque kit prêt contient des potions jetables de Force II, de Rapidité II et de Résistance au feu, 99 de chaque dans une case, et 3 piles de perles de l'Ender (48).

**Faire votre propre kit**

1. Rangez les objets dans votre inventaire comme ils doivent être au combat : armure portée, bouclier ou totem en seconde main, épée, potions et nourriture à leur place.
2. `/ibe editor` → page 2 → duels → « Kits de duel ». Cliquez un kit prêt ou ajoutez-en un.
3. « Enregistrer mon inventaire comme kit » avec **Maj+clic**. Vos affaires restent à vous.
4. Choisissez le nom, l'icône et, si vous voulez, des effets pour tout le combat. La permission réserve un kit à certains, par exemple `group.vip`.
5. Défiez un ami : `/duel Steve kits`.

Modifier un kit prêt : « Prendre le kit », réorganisez et enregistrez de nouveau.

**Quantités et objets à la souris.** Ouvrez la fiche du kit et cliquez sur le livre du contenu. La fenêtre montre le kit par cases : en haut l'armure et la seconde main, en bas la barre rapide.

- Clic sur un objet : un de plus. Clic droit : un de moins. Avec Maj : par 16. À 0, il disparaît du kit.
- Une case contient jusqu'à 99 objets, potions comprises. Armures et armes toujours une par une.
- Clic sur un objet de votre propre inventaire, en bas : une copie est ajoutée au kit, le vôtre reste chez vous.

<p align="center"><a href="images/gallery/1.6.2-duel-kit.png"><img src="images/gallery/1.6.2-duel-kit.png" alt="Ce que contient le kit : clic — un de plus, clic droit — un de moins" width="420"></a><br><sub>Ce que contient le kit : clic — un de plus, clic droit — un de moins</sub></p>

**La récompense du serveur** pour une victoire avec kits est coupée au départ. « Récompense d'une victoire avec kits » fixe la somme, « Récompenses par jour, au plus » vaut 10, pour que deux amis ne fabriquent pas d'argent.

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
## 66. Mode combat: `/pvpmode` (1.6.0)

Un joueur est frappé : un combat de 15 secondes commence pour les deux. Tant qu'il dure, pas de fuite par commande, et qui quitte le jeu meurt et perd ses objets. Chaque nouveau coup relance le compte.

**Ce qui se passe en combat**

- Les commandes ne marchent pas, sauf les messages : `/msg`, `/r`, `/tell`, `/w`, `/pm`. Ajoutez les vôtres dans « Commandes permises ».
- Les téléportations du plugin (spawn, hub, maison, bases de clan, boutiques) attendent aussi la fin du combat.
- Le vol est coupé. Le temps défile au-dessus de la barre, la santé de l'adversaire est en haut.
- Après une victoire, le combat finit aussitôt si vous ne combattiez personne d'autre.
- Une expulsion ou un redémarrage du serveur n'est pas une fuite : le joueur ne meurt pas.

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#combat).

<a id="replace-deluxecombat"></a>
### Remplacer DeluxeCombat

Tant que DeluxeCombat, CombatLogX, PvPManager ou un plugin semblable est sur le serveur, notre mode combat se tait et ne touche à rien. Les deux ne se gênent pas.

1. Arrêtez le serveur et retirez le fichier DeluxeCombat de `plugins`. Son dossier de réglages peut rester.
2. Démarrez le serveur. `/ibe editor` → « Page suivante » → « Mode combat » → « Où ça marche » → cochez les cartes où le PvP est permis.
3. Appelez un second joueur et frappez-le : le temps doit défiler au-dessus de la barre. Essayez `/spawn` : refusé. Testez en joueur ordinaire, les commandes d'un admin marchent en combat.
4. Quittez le jeu pendant un combat et revenez : vous êtes mort, les objets sont par terre.

Dans les arènes PvP du plugin, le mode combat marche toujours, même si aucune carte n'est cochée.

### Réglages

| Réglage | Ce que c'est |
|---|---|
| `seconds` | combien de secondes dure un combat |
| `block-commands` · `allowed-commands` | interdire les commandes ; lesquelles sont permises |
| `no-flight` · `no-elytra` | couper le vol ; interdire les élytres |
| `action-bar` · `health-bar` | temps au-dessus de la barre ; après votre coup, `hit-seconds` secondes : nom, cœurs et dégâts, `Steve ❤❤❤❤❤ (-3.5)` |
| `top-bar` | la vie de l'adversaire aussi en barre en haut ; éteint au départ, le haut est pour le boss |
| `quit-is-death` | parti en combat — mort |
| `kill-messages` · `messages` | vos messages de victoire : `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `newbie-minutes` | un débutant n'est pas frappé pendant ses 30 premières minutes de jeu ; il lève la protection avec `/pvpmode on` ; 0 — coupé |
| `cooldowns` | pause entre pommes enchantées 20 secondes, aucune entre pommes dorées ; contre un boss il n'y a pas de pause (`at-boss`) |
| `toggle.enabled` | un joueur coupe son PvP avec `/pvpmode off`. Coupé ; il faut aussi la permission `ibeconomy.pvp.toggle` |
| `enchanted-apple-recipe` | recette de la pomme dorée enchantée : une pomme et 8 blocs d'or. Le jeu n'a pas cette recette, donc coupée au départ |

`/pvpmode` sans mots dit au joueur s'il est en combat et combien de protection de débutant il lui reste.

<a id="trap"></a>
### Piège : un cube d'obsidienne: `/trap` (1.6.0)

Un objet de combat. Un clic droit et un cube fermé d'obsidienne pousse autour du joueur : murs, toit et sol. Il tient 10 secondes, personne ne peut le casser, le faire exploser ni le pousser. Puis il disparaît et chaque bloc revient à sa place, même si le serveur a planté entre-temps. Chaque usage consomme un piège, le suivant marche après 30 secondes.

**Comment le fabriquer:** au centre un fragment de netherite, au-dessus et en dessous des blocs de diamant, à gauche et à droite des perles de l'Ender, de l'obsidienne dans les quatre coins. Les joueurs voient la recette avec `/trap`.

```text
[obsidian]     [diamond block]    [obsidian]
[ender pearl]  [netherite scrap]  [ender pearl]
[obsidian]     [diamond block]    [obsidian]
```

1. Activer : `/ibe editor` → page 2 → «Objets de combat» → «Réglages communs» → «Où ça marche» → cochez la map. Sur les autres maps, on ne peut ni le fabriquer, ni l'acheter, ni l'utiliser.
2. Il est aussi dans la boutique de dons des maps cochées pour 50 rubis. Le prix se change dans `/ibe editor` → Menus → Boutique de dons. Pour en donner : `/trap give Steve 4`.
3. Votre recette : «Objets de combat» → «Piège» → «Recette». Cliquez une case, puis un objet de votre inventaire. La durée, le délai, la taille et le bloc du cube y sont aussi.

Il marche dans les privés des joueurs, et tout redevient comme avant. Il marche aussi dans les arènes PvP et les duels, un peu à l'écart du mur. Il ne marche pas là où une région WorldGuard interdit le combat (spawn). Coffres, lits et portes ne sont pas touchés.

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#trap).

<a id="battle-items"></a>
### Objets de combat: `/battleitems` (1.6.0)

On les obtient seulement de trois façons : en les fabriquant, dans la boutique de dons contre des rubis, ou auprès des joueurs aux enchères. Ils ne sont ni dans `/shop`, ni au marché, ni dans les airdrops. Entre joueurs, ils ne se vendent qu'aux enchères ; l'acheteur (`/sell`, `/buyer`) ne les prend jamais. Le réglage : «Vendre seulement aux enchères». Les joueurs trouvent les recettes sans cette commande aussi : `/ibmenu` → «Objets de combat : recettes».

<p align="center"><a href="images/gallery/1.6.0-battle-items.png"><img src="images/gallery/1.6.0-battle-items.png" alt="Objets de combat : l'hologramme, la fenêtre, le piège et sa recette, la boutique de dons" width="800"></a><br><sub>Objets de combat : l'hologramme, la fenêtre, le piège et sa recette, la boutique de dons</sub></p>

| Objet | Effet | Coins | Haut et bas | Gauche et droite | Centre | Rubis |
|---|---|---|---|---|---|---|
| Désorientation | les ennemis à 10 blocs reçoivent cécité, nausée et faiblesse | amethyst shard | fermented spider eye | diamond | ender eye | 40 |
| Poudre révélatrice | les ennemis à 15 blocs perdent l'invisibilité et sont vus à travers les murs 15 s | glowstone dust | gold block | diamond | sugar | 30 |
| Aura divine | retire les mauvais effets, à vous et au clan à 5 blocs, et donne régénération, résistance et vitesse | gold block | ghast tear | diamond | phantom membrane | 60 |
| Tornade de feu | les ennemis à 8 blocs brûlent 8 s, les blocs non | blaze rod | magma cream | diamond | fire charge | 40 |
| Boule de neige glaçante | lancez-la : les ennemis à 3 blocs du point de chute sont figés 3 s | blue ice | diamond | packed ice | snowball | 45 |
| Talisman de Force | +2 de dégâts, −4 de vie | diamond block | netherite ingot | blaze rod | totem of undying | 400 |
| Talisman du Titan | +3 d'armure, +2 de robustesse, −10% de vitesse | obsidian | netherite ingot | diamond block | totem of undying | 450 |
| Talisman du Vent | −2 d'armure, +15% de vitesse | phantom membrane | netherite ingot | rabbit foot | totem of undying | 350 |
| Sphère de Vie | −1 de dégâts, +4 de vie | gold block | enchanted golden apple | diamond block | heart of the sea | 500 |
| Sphère de Rage | +3 de dégâts, −3 d'armure, +10% de vitesse d'attaque | blaze rod | wither skeleton skull | netherite ingot | heart of the sea | 600 |
| Sphère de l'Abîme | +2 de dégâts, +2 de vie, +2 d'armure, −15% de vitesse d'attaque | echo shard | nether star | netherite ingot | heart of the sea | 900 |

Talismans et sphères se tiennent dans la main gauche (touche F) et agissent tant qu'ils y sont ; un seul à la fois.

1. Activer : `/ibe editor` → page 2 → «Objets de combat» → «Réglages communs» → «Où ça marche» → cochez la map. Le piège y marche aussi.
2. Chaque objet s'ouvre séparément : recette case par case, durée, rayon, effets, ce que donne un talisman. Une modification vaut aussi pour les objets déjà donnés. «Ajouter» crée un nouveau talisman. Prix : `/ibe editor` → Menus → Boutique de dons → battle.

Ils ne touchent ni le clan, ni les débutants protégés, ni ceux qui sont dans le duel d'un autre. Dans les arènes PvP et les duels, les objets et le piège marchent tout de suite, même si l'arène est sur une autre map ; pour les interdire, coupez «Objets de combat» dans la fiche de l'arène. Au spawn avec `pvp: deny`, ils ne marchent pas.

**Comment les utiliser**

| En main | Que presser |
|---|---|
| Désorientation, Poudre révélatrice, Aura divine, Tornade de feu | clic droit : agit aussitôt autour de vous |
| Boule de neige glaçante | clic droit : la lancer |
| Talismans et sphères | rien : passez-les dans la main gauche (touche F), ils agissent tant qu'ils y sont |
| Piège | clic droit : le cube pousse autour de vous et de ceux qui sont près |

**S'il manque un objet ou s'il ne marche pas**

| Ce qu'on voit | Que faire |
|---|---|
| Pas de bouton « Objets de combat » dans la boutique de dons | La carte n'est pas cochée : « Objets de combat » → « Réglages communs » → « Où ça marche ». Vérifiez sur la carte même : le hub commun n'a pas sa propre boutique de dons |
| Le bouton est là, mais un objet manque | Il est désactivé : ouvrez-le dans « Objets de combat » et activez-le |
| Un objet ne se fabrique pas | Vous êtes sur une autre carte, ou sa recette est désactivée dans sa fiche |
| « On ne peut pas se battre ici » | Une région WorldGuard avec `pvp: deny`, souvent le spawn. Pour l'autoriser : « Réglages communs » → là où le combat est interdit |

Le piège se règle au même endroit, en premier dans la liste. Les cartes se cochent une seule fois pour tous les objets et le piège. Le bouton « En prendre un pour vous » de la fiche vous donne un objet pour essayer.

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#battle).

---

<a id="airdrop"></a>
## 67. Événements : airdrop (1.6.0)

Toutes les deux heures une caisse d'objets tombe du ciel. Il y a huit types : le normal « Airdrop », « Airdrop de guerre », « Airdrop au trésor », « Airdrop magique » et le rare « Airdrop légendaire ». Et le coffre mystique à trois niveaux : normal, riche et élite. Chacun a sa caisse et ses objets, et le même ne tombe jamais deux fois de suite. Le chat donne les coordonnées, un rayon et un minuteur sont au-dessus de la caisse. Après 5 minutes elle s'ouvre et les objets vont au premier arrivé. Puis la caisse disparaît et l'endroit redevient comme avant.

<p align="center"><a href="images/gallery/1.6.0-airdrop-trader.png"><img src="images/gallery/1.6.0-airdrop-trader.png" alt="Un largage ouvert et son contenu, le marchand secret et ses articles" width="700"></a><br><sub>Un largage ouvert et son contenu, le marchand secret et ses articles</sub></p>

La caisse ne tombe pas dans l'eau, ni dans un terrain privé, ni dans une région.

**Activer en une minute**

1. `/ibe editor` → « Page suivante » → « Largage » → « Où ça marche » → cochez la carte.
2. Cliquez un type et mettez les objets : un clic sur un objet de votre inventaire l'ajoute à la liste avec ses enchantements et son nom. Chaque objet a sa chance, et la caisse contient toujours au moins cinq objets différents. Le nom, le bloc de la caisse et la fréquence se changent au même endroit ; on peut ajouter, copier et supprimer des types. En lancer un : `/mapevents start airdrop anarchy war`.
3. Appuyez sur « Lancer maintenant » pour le voir tout de suite. « Arrêter » le retire.
4. Ensuite il vient tout seul. La fenêtre `/mapevents` montre aux joueurs ce qui se passe et quand vient le suivant.

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#airdrop).

<a id="event-schedule"></a>
### Horaire : pareil pour l'airdrop, le marchand, les concours et le boss

Chaque événement a ses réglages, mais tous sont faits pareil :

<p align="center"><a href="images/gallery/1.6.0-events.png"><img src="images/gallery/1.6.0-events.png" alt="Événements : l'hologramme de la carte, les réglages du largage, des concours et du marchand secret, la barre du concours" width="800"></a><br><sub>Événements : l'hologramme de la carte, les réglages du largage, des concours et du marchand secret, la barre du concours</sub></p>

| Réglage | Ce que c'est |
|---|---|
| `schedule` | venir tout seul ; `false` — seulement par le bouton et la commande de l'admin |
| `every-minutes` · `spread-minutes` | toutes les combien de minutes et combien ajouter au hasard pour que personne ne devine l'heure |
| `min-players` | combien de joueurs doivent être sur la carte ; moins — l'événement attend |
| `days` · `from` · `to` | jours de la semaine et heures du serveur ; vide — chaque jour |
| `worlds` | dans quels mondes de la carte (noms des dossiers) ; vide — le monde normal pour l'airdrop et le marchand, tous les mondes pour les concours |

```
/mapevents                              # fenêtre des événements de la carte
/mapevents start airdrop anarchy        # lancer maintenant sur cette carte
/mapevents stop airdrop anarchy         # arrêter
/ibholo create e1 map-events            # hologramme avec tous les événements
/ibholo create e2 airdrop               # hologramme de l'airdrop seul
/ibtrader create e3 event-keeper        # villageois qui ouvre la fenêtre des événements
```

**Quel villageois placer.** L'airdrop, le marchand secret, les concours, le boss et le coffre de la mort partagent **un seul villageois** : « Villageois : événements ». Le bouton est dans les réglages de chaque événement, mais il place toujours le même : un par carte suffit. Il montre les événements actifs sur cette carte : ce qui se passe et quand vient le prochain. L'airdrop, le marchand et le coffre apparaissent sans villageois. Seuls l'arène (entrée et sortie), les duels et le coursier ont le leur.

| Ce qu'on voit | Que faire |
|---|---|
| Il manque des événements dans la fenêtre | Ils ne sont pas cochés sur cette carte : ouvrez l'événement → « Où ça marche ». Le boss et le coffre s'activent par les arènes, pas par les cartes |
| Un événement ne vient pas tout seul | Trop peu de joueurs (`min-players`), mauvaise heure ou `schedule: false`. Pour vérifier tout de suite : « Lancer maintenant » |
| La caisse est tombée trop loin | Baissez `max-distance` ou augmentez `open-after-seconds` pour laisser le temps d'arriver |
| L'airdrop est tombé dans le hub | Cochez le monde normal de la carte dans « Dans quel monde (facultatif) » |

<a id="event-compass"></a>
### La boussole et la téléportation pour les admins

**La boussole** est une barre en haut de l'écran : une flèche vers l'endroit, les mètres et le temps. La flèche bouge quand le joueur se tourne. Elle s'active et se désactive séparément pour chaque fonction :

| Fonction | Au départ | Ce qui change |
|---|---|---|
| Largage | désactivée | activez-la — toute la carte voit le chemin vers la caisse, même avec `tell-place: false` |
| Marchand secret | désactivée | activez-la — plus besoin de le chercher avec l'indice, la flèche mène droit à lui |
| Coursier | activée | désactivez-la — à la place de la barre, le joueur reçoit les coordonnées du destinataire dans le chat |

**Depuis la 1.6.2, les barres d'événements en haut de l'écran sont désactivées au départ**, sur les serveurs mis à jour aussi : plusieurs événements à la fois cachaient l'écran. Les joueurs voient les événements dans le chat, sur l'hologramme des événements, chez le villageois des événements et dans `/mapevents`. Vous voulez une barre ? Airdrop et marchand secret : `compass` ; concours : « Barre en haut » (`boss-bar` dans `events/contests.yml`). Une fois activée, elle le reste.

**Où la régler :** `/ibe editor` → page suivante → largage (réglages communs), marchand secret (réglages) ou coursier → **« Boussole en haut de l'écran »**. Un clic l'active, un autre la désactive. L'effet est immédiat, même si la caisse est déjà tombée. La couleur de la barre est à côté.

```yaml
# plugins/IBEconomy/events/airdrop.yml · secret-trader.yml · courier.yml
compass: true
bar-color: YELLOW
admin-teleport: true
```

**Téléportation pour les admins.** Quand un largage tombe, que le marchand secret arrive ou que le destinataire d'un colis apparaît, les admins reçoivent dans le chat une ligne avec le bouton **`[Se téléporter]`**. Les joueurs ne le voient pas.

<p align="center"><a href="images/gallery/1.6.0-teleport.png"><img src="images/gallery/1.6.0-teleport.png" alt="Le bouton de téléportation que seuls les admins voient" width="560"></a><br><sub>Le bouton de téléportation que seuls les admins voient</sub></p>

- Il vous place sur un sol sûr à environ 10 blocs, face à l'endroit. Le colis n'est donc pas livré tout seul, et vous pouvez regarder, vérifier ou prendre une image.
- Si vous portez vous-même un colis, ce bouton ne le fait pas perdre. Une téléportation ordinaire, si.
- La même chose par commande : `/mapevents tp airdrop anarchy`, `/mapevents tp trader anarchy`, `/mapevents tp courier Steve`.
- Trop de lignes dans le chat ? Désactivez **« Bouton de téléportation pour les admins »** dans les mêmes réglages, séparément pour chaque fonction.
- La permission est `ibeconomy.mapevents.admin` ; les opérateurs l'ont.
- Ce bouton n'existe pas pour le boss et le coffre de la mort : ils sont toujours dans l'arène.

### Réglages de l'airdrop

| Réglage | Ce que c'est |
|---|---|
| `min-distance` · `max-distance` | à quelle distance du spawn du monde il tombe, en blocs |
| `open-after-seconds` · `stay-minutes` | dans combien de temps il s'ouvre et combien de temps il reste ouvert |
| `tell-place` · `beam` | écrire les coordonnées dans le chat ; rayon au-dessus de la caisse. Sans le premier, les joueurs chercheront le rayon |
| `compass` · `bar-color` | la boussole en haut de l'écran et sa couleur. [En détail](#event-compass) |
| `admin-teleport` | le bouton de téléportation dans le chat pour les admins |
| `items` · `max-items` | pour chaque type : le contenu, les chances, le nombre d'objets différents (`min-items`, `max-items`) |
| `call` | un joueur appelle l'airdrop contre des rubis avec un bouton dans `/mapevents`. Coupé au départ |

| Type | `weight` | Fréquence | Objets différents |
|---|---|---|---|
| Airdrop | 40 | 31% | 5–9 |
| Airdrop de guerre | 25 | 19% | 5–9 |
| Airdrop au trésor | 20 | 15% | 5–9 |
| Airdrop magique | 20 | 15% | 5–9 |
| Airdrop légendaire | 6 | 5% | 5–9 |
| Coffre mystique | 12 | 9% | 5–8 |
| Riche coffre mystique | 6 | 5% | 6–9 |
| Coffre mystique d'élite | 2 | 2% | 7–10 |

La part vient de la somme des nombres `weight` : augmentez un type, les autres viendront moins souvent. Un type inutile se désactive dans sa fiche.

---

<a id="secret-trader"></a>
## 68. Événements : marchand secret (1.6.0)

Toutes les trois heures un villageois vient sur la carte avec des objets rares. Il reste 15 minutes, a peu d'objets, et il faut le trouver : le chat ne donne que l'endroit approximatif.

**Comment l'activer**

1. « Marchand secret » → « Réglages » → « Où ça marche » → cochez la carte.
2. « Articles » : 8 articles sont déjà prêts. Changez le prix, la monnaie et la quantité ou ajoutez un objet de votre inventaire.
3. Appuyez sur « Lancer maintenant » et trouvez-le.

| Réglage | Ce que c'est |
|---|---|
| `place` | `random` — endroit au hasard, `spots` — un des vôtres |
| `spots` | vos endroits : placez-vous et appuyez sur le bouton, autant de fois que vous voulez |
| `hint` | ce que dit le chat : `exact` — précis, `area` — à peu près, `none` — rien |
| `compass` · `bar-color` | la boussole en haut de l'écran et sa couleur. [En détail](#event-compass) |
| `admin-teleport` | le bouton de téléportation dans le chat pour les admins |
| `stay-minutes` | combien de minutes il reste |
| `goods-count` | combien d'articles différents il apporte de toute la liste |
| `goods` | `stock` — combien il en a en tout, `per-player` — combien un joueur peut en acheter, `weight` — plus c'est grand, plus il sort souvent |

```yaml
# plugins/IBEconomy/events/secret-trader.yml
goods:
  totem: {item: TOTEM_OF_UNDYING, price: 15000, currency: "", stock: 3, per-player: 1, weight: 10}
  star:  {item: NETHER_STAR, price: 20, currency: rubies, stock: 1, per-player: 1, weight: 2}
```

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#trader).

---

<a id="contests"></a>
## 69. Événements : concours: `/contest` (1.6.0)

Toutes les heures et demie, tous les joueurs de la carte s'affrontent 10 minutes. `/contest` affiche le temps, vos points et le premier. Les trois premiers reçoivent des prix ; il suffit de jouer pour participer.

| Type | Points pour |
|---|---|
| `fish` | poissons pêchés |
| `ore` | minerai miné |
| `wood` | bois coupé |
| `mobs` | créatures tuées |
| `harvest` | récolte mûre |

Les blocs posés à la main et les créatures des générateurs ne comptent pas.

**Comment l'activer**

1. « Concours » → « Concours et horaires » → « Réglages communs » → « Où ça marche » → cochez la carte.
2. La même liste contient cinq concours prêts. Coupez ceux dont vous n'avez pas besoin, changez la durée et le nom.
3. « Prix des trois places » : argent, objets et commandes pour chaque place.

La commande `/contest` montre au joueur les points et les trois premiers. Pour en lancer un précis : `/mapevents start contest anarchy fishing`. Un prix peut aussi être une commande :

```yaml
# plugins/IBEconomy/events/contests.yml
prizes:
  1: {money: 5000, currency: "", items: ["DIAMOND:8"], commands: ["ibcase givekey %player% donate 1"]}
```

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#contest).

---

<a id="boss"></a>
## 70. Événements : boss (1.6.0)

Toutes les quatre heures un boss arrive et tous le combattent ensemble. Sa santé et vos dégâts sont en haut de l'écran. La récompense est partagée : plus de dégâts, plus d'argent. Les trois premiers reçoivent aussi des objets. Les boss n'arrivent que dans les arènes PvP, quelle que soit la map. Le boss marche dans l'arène jusqu'à sa mort ou la fin de son temps, même si le serveur est vide, et on le voit de l'extérieur.

<p align="center"><a href="images/gallery/1.6.0-boss.png"><img src="images/gallery/1.6.0-boss.png" alt="Deux boss dans l'arène avec leurs serviteurs, l'hologramme du boss et le coffre de la mort" width="700"></a><br><sub>Deux boss dans l'arène avec leurs serviteurs, l'hologramme du boss et le coffre de la mort</sub></p>

Cinq boss sont prêts, du faible au très fort. À chaque fois, **un boss au hasard** apparaît : pas celui de la dernière fois dans cette arène, et des arènes différentes reçoivent des boss différents. Le niveau se voit dans le nom et la couleur de la barre. Chacun a ses attaques et ses prix, et vous pouvez ajouter les vôtres. Un boss ne casse pas de blocs.

Mise à jour depuis 1.6.0 ou 1.6.1 ? Les nouveaux boss s'ajoutent seuls, les deux anciens reçoivent la nouvelle force et la nouvelle cagnotte. Vos propres boss ne changent pas.

**Comment l'activer**

1. Le boss arrive dans une arène PvP. [Créez-en une](#arena-make) et il y viendra selon l'horaire.
2. Plusieurs arènes ? « Boss » → « Boss et horaires » → « Réglages communs » → « Dans quelles arènes » : cochez-en une, plusieurs ou « Toutes les arènes PvP ».
3. Appuyez sur « Lancer maintenant » et vérifiez. En difficulté paisible il n'y a pas de créatures, donc pas de boss.

| Réglage | Ce que c'est |
|---|---|
| `arenas` | dans quelles arènes : `[all]` — toutes, `[pvp-1, pvp-2]` — celles-ci, vide — aucune |
| `tier` · `chance` | niveau et chance : `common`, `rare`, `epic`, `legendary`, `mythic` ; le double apparaît deux fois plus souvent, `0` — seulement avec le bouton de lancement |
| `mob` · `health` · `damage` · `speed` · `size` | quelle créature, combien de santé, sa force, sa vitesse et sa taille. [Rendre un boss plus fort ou plus faible](#boss-strength) |
| `money` | argent pour tous, partagé selon les dégâts |
| `min-damage-percent` | qui a fait moins que ce pourcentage n'a pas de récompense |
| `start-on` | `all` — dans toutes les arènes cochées à la fois, `random` — dans une seule à chaque fois |
| `no-pvp` | tant que le boss vit, les joueurs de l'arène ne se frappent pas, pour le combattre ensemble ; `false` — ils le peuvent, comme toujours |
| `abilities` | tours : éclairs, repousser, attirer, brûler, empoisonner, appeler des serviteurs, rage en fin de combat; les serviteurs arrivent en même temps que le boss |
| `ability-seconds` | toutes les combien de secondes un tour |

L'hologramme `/ibholo create b1 boss` montre la santé du boss et les meilleurs aux dégâts, et quand il n'est pas là, combien de temps attendre. Commandes : `/mapevents start boss all`, `/mapevents start boss pvp-1`, `/mapevents stop boss all`.

| Boss | Niveau | Vie | Dégâts | Minutes | Argent pour tous |
|---|---|---|---|---|---|
| Brute pourrie | Commun | 200 | 10 | 8 | 1000 |
| Reine des araignées | Rare | 400 | 15 | 8 | 4000 |
| Chef à la hache | Épique | 1000 | 20 | 10 | 10000 |
| Géant des sables | Légendaire | 1500 | 30 | 12 | 20000 |
| Roi Wither | Mythique | 2000 | 40 | 12 | 40000 |

<p align="center"><a href="images/gallery/1.6.2-bosses.png"><img src="images/gallery/1.6.2-bosses.png" alt="Cinq boss : le rang, la vie et les dégâts de chacun" width="800"></a><br><sub>Cinq boss : le rang, la vie et les dégâts de chacun</sub></p>

40 dégâts tuent d'un coup un joueur sans armure ; en netherite avec Protection IV, un coup enlève environ 4 cœurs. Une attaque spéciale fait moins mal qu'un coup et ne tue pas d'un seul coup à distance un joueur bien protégé.

Nouveau en 1.6.2 : `leap` saute et frappe le sol, `dash` fonce sur un joueur, `freeze` gèle 3 secondes, `blind` aveugle 4, `heal` se soigne de 5%, `shield` bouclier de 4 secondes (5 fois moins de dégâts), `fireballs` boules de feu, `blink` apparaît dans le dos. Chacune s'active d'un clic dans la fiche du boss.

<p align="center"><a href="images/gallery/1.6.2-boss-card.png"><img src="images/gallery/1.6.2-boss-card.png" alt="La fiche d'un boss : tout se change à la souris" width="420"></a><br><sub>La fiche d'un boss : tout se change à la souris</sub></p>

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#boss).

<a id="boss-cmi-bar"></a>
### Barre de vie de CMI en haut : comment la retirer

CMI est sur le serveur ? Il affiche en haut sa propre barre de vie pour tous ceux que vous frappez : joueurs, mobs et boss. Face au boss, il y a donc deux barres du même nom : la nôtre et celle de CMI, avec un nombre entre parenthèses, comme sur l'image. En duel et en PvP, notre plugin n'affiche rien en haut : la vie de l'adversaire est au-dessus de la barre rapide et sur le tableau.

<p align="center"><img src="images/gallery/1.6.2-two-bars.png" alt="La barre de CMI en haut de l'écran" width="640"><br><sub>La barre de CMI en haut de l'écran</sub></p>

**Comment la retirer**

1. Ouvrez le fichier `plugins/CMI/config.yml`.
2. Ctrl+F, cherchez `HpBarEnabled`. C'est dans la section `BossBar`.
3. Remplacez `true` par `false` et enregistrez.
4. Tapez `/cmi reload` sur le serveur.

```yaml
# plugins/CMI/config.yml
BossBar:
  HpBarEnabled: false
```

La barre de CMI disparaît partout, la nôtre reste. Vous voulez la garder pour les mobs ordinaires ? Laissez `true` et ajoutez les mobs des boss à `HpBarBlackList` : `Zombie`, `Spider`, `Vindicator`, `Husk`, `Wither_skeleton`. En duel, celle de CMI restera : cette liste ne concerne que les mobs.

<a id="boss-prizes"></a>
### Récompenses du boss : la cagnotte commune et trois places

Un boss donne deux récompenses différentes, et elles s’additionnent :

| Récompense | Pour qui | Où la changer |
|---|---|---|
| **La cagnotte commune** | tous ceux qui ont fait au moins 1 % des dégâts (`min-damage-percent`). Partagée selon les dégâts | fiche du boss → « Argent pour tous, selon dégâts » |
| **Prix des places** | les trois premiers aux dégâts, en plus de leur part | fiche du boss → **Prix des trois places** |

**Exemple.** La cagnotte est de 30 000. Vous avez fait la moitié des dégâts et fini premier : vous recevez 15 000 de la cagnotte et en plus le prix de la première place.

**Comment régler les prix des places**

1. `/ibe editor` → **Page suivante** → **Boss** → fiche du boss → **Prix des trois places**.
2. Cliquez la première, la deuxième ou la troisième place.
3. Remplissez ce qu’il faut, le reste peut rester vide :

| Bouton | Ce qu’il donne |
|---|---|
| **Récompense : argent** | l’argent de cette place. Maj + clic — écrire la somme |
| **Monnaie** | dans quelle monnaie : les rubis sont possibles aussi. Vide — la principale |
| **Prix : objets** | cliquez des objets de votre inventaire, avec enchantements et noms |
| **Commandes** | tout le reste : un privilège, une clé de caisse, un kit. Exécuté par la console, `%player%` est le gagnant |
| **Nom du prix** | si le prix est une commande, dites-le avec des mots, par exemple « VIP pour 3 jours » : c’est ce que montre le chat. Vide — le chat écrit « bonus » |

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  wither-king:
    prizes:
      1: {money: 10000, currency: "", items: ["NETHERITE_INGOT:2"], commands: ["lp user %player% parent addtemp vip 3d"], text: "VIP pour 3 jours"}
      2: {money: 50, currency: rubies, items: ["GOLDEN_APPLE:4"], commands: []}
      3: {money: 2000, currency: "", items: [], commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- Chaque boss a ses prix, les prêts comme les vôtres. Une place vide ne donne rien ; l'argent de la cagnotte arrive quand même.
- Mise à jour d'une ancienne version ? Les prix communs sont passés dans la fiche de chaque boss qui n'en avait pas, rien n'est perdu.
- Le gagnant a quitté le serveur ou la carte ? L’argent arrive tout de suite, les objets et commandes attendent son retour sur la carte de l’arène. Plus de place dans l’inventaire — les objets vont dans `/ibmail`.
- Les prix des [concours](#contests) se règlent de la même façon : **Concours** → **Prix des trois places**.
- Quels mots les commandes comprennent et des exemples prêts : [ici](#command-words).

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#contest-prizes).

<a id="boss-strength"></a>
### Rendre un boss plus fort ou plus faible

Chaque boss a ses propres réglages, tout se change à la souris. 15 personnes se battent et il tombe trop vite ? Donnez-lui plus de vie. Personne n'arrive à le vaincre ? Baissez les dégâts.

1. `/ibe editor` → **Page suivante** → **Boss** → **Boss et horaires**.
2. Cliquez sur le boss voulu, par exemple le Géant des sables.
3. Cliquez sur un bouton : clic gauche — plus, clic droit — moins. **Maj + clic — écrire votre nombre dans le chat**, plus rapide pour les grands nombres.
4. Les nouveaux nombres valent dès sa prochaine apparition. Il est dans l'arène ? Cliquez sur **Arrêter**, puis sur **Lancer maintenant**.
5. Trop changé ? **Annuler l'action**, en bas, annule la dernière modification.

| Bouton | Ce qu'il change |
|---|---|
| **Vie** | combien de temps il faut le frapper ; jusqu'à 1 000 000 |
| **Dégâts par coup** | la force de ses coups. Ses capacités en prennent environ la moitié. Sous 30 % de vie, il frappe 1,25 fois plus fort |
| **Vitesse, un zombie : 0.23** | sa vitesse ; au-dessus de 0.35, difficile de lui échapper |
| **Taille, 1 — normale** | sa taille ; le nom au-dessus de sa tête monte tout seul |
| **Capacités** | ce qu'il sait faire : éclairs, repousser, attirer, enflammer, empoisonner, appeler des serviteurs, rage à la fin. Clic — choisir celles qu'il faut |
| **Capacité toutes les, secondes** | plus le nombre est petit, plus il s'en sert souvent |
| **Sbires : quel monstre** · **Sbires : combien** | qui l'aide et combien ils sont, jusqu'à 20 ; 0 — personne |
| **Minutes** | combien de temps il reste. Beaucoup de vie ? Ajoutez aussi des minutes, sinon il partira vivant |
| **Argent pour tous, selon dégâts** | le prix pour tous, partagé selon les dégâts |

**Par où commencer.** Ce sont des nombres approximatifs. Essayez-les et adaptez-les à vos joueurs :

| Qui est dans l'arène | Vie | Dégâts |
|---|---|---|
| 1–3 joueurs, armure ordinaire | 600–1000 | 9–12 |
| 4–8 joueurs | 2000–4000 | 12–18 |
| 10–15 joueurs, netherite enchantée | 5000–10000 | 25–40 |

Le jeu compte environ deux coups par seconde sur un même mob, quel que soit le nombre de joueurs. Avec de bonnes épées, 900 de vie font donc environ une demi-minute de coups d'affilée, et 6000 environ 4–5 minutes. En vrai, c'est plus long : on s'éloigne, on se soigne et on combat les serviteurs.

**Votre propre boss :** dans la liste des boss, cliquez sur **Ajouter**, choisissez le mob, le nom, la vie et les dégâts. Pour que lui seul vienne, désactivez **Actif** chez les autres. En ajoutant un boss, écrivez le nom dans n'importe quelle langue : ce sera son nom, et le plugin crée lui-même le nom interne du fichier. La couleur du nom a son propre bouton.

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
### Coffre de la mort (1.6.0)

Selon l'horaire, un coffre avec un compte à rebours apparaît dans une arène PvP. Le temps écoulé, il s'ouvre et les objets vont au premier arrivé. Seuls ceux qui sont dans l'arène peuvent les prendre, et on peut se battre autour du coffre : c'est tout l'intérêt.

**Comment l'activer**

1. Faites une [arène PvP](#arena-make). Sans elle, le coffre n'a nulle part où apparaître.
2. `/ibe editor` → page 2 → « Coffre de la mort » → « Réglages communs » → les arènes : toutes ou seulement celles qu'il faut.
3. Cliquez un type de coffre et mettez-y des objets de votre inventaire, chacun avec sa chance.
4. « Lancer maintenant », et regardez vous-même.

| Réglage | Ce que c'est | Au départ |
|---|---|---|
| `arenas` | dans quelles arènes ; vide : nulle part | `[all]` |
| `start-on` | `random` : dans une seule, `all` : dans toutes à la fois | `random` |
| `every-minutes` · `spread-minutes` | toutes les combien de minutes et combien ajouter au hasard | `180` · `30` |
| `min-players` | combien de joueurs doivent être en ligne sur les cartes de ces arènes | `2` |
| `open-after-seconds` | au bout de combien de secondes il s'ouvre | `120` |
| `stay-minutes` | combien de minutes il reste ouvert | `5` |

Commandes : `/mapevents start deathchest all`, `/mapevents start deathchest pvp-1`, `/mapevents stop deathchest all`.

**La différence avec l'airdrop :** l'airdrop tombe à un endroit au hasard de la carte et il faut le trouver. Le coffre de la mort est dans l'arène et il faut se battre pour lui.

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#deathchest).

---

<a id="courier"></a>
## 71. Coursier: `/courier` (1.6.0)

Un travail simple pour débutants. Le joueur prend un colis et le porte au destinataire. Plus c'est loin, plus c'est payé.

<p align="center"><a href="images/gallery/1.6.0-courier.png"><img src="images/gallery/1.6.0-courier.png" alt="Le coursier : le villageois, le destinataire, la fenêtre, la boussole et la paie" width="800"></a><br><sub>Le coursier : le villageois, le destinataire, la fenêtre, la boussole et la paie</sub></p>

1. Il clique le villageois coursier ou tape `/courier`. Un second clic confirme.
2. En haut de l'écran : une flèche, combien de mètres et combien de temps il reste.
3. Il arrive au destinataire, le clique et reçoit l'argent.

Le destinataire apparaît tout seul à un endroit au hasard de la carte puis disparaît. Téléportation ou mort : le colis est perdu. Par défaut 5 colis par jour.

**Comment l'activer**

1. « Coursier » → « Où ça marche » → cochez la carte.
2. « Villageois coursier » est au même endroit. Un villageois par carte suffit. La même chose par commande : `/ibtrader create kurier courier`.

**Le coursier dans le hub d'une carte.** Le villageois peut se tenir dans le hub d'Anarchie comme sur Anarchie ; les deux mondes doivent être dans le même groupe de `world-groups` dans config.yml. Le joueur prend le colis dans le hub et le haut de l'écran indique le monde où aller. Une fois arrivé (portail, fosse, `/rtp`), le destinataire apparaît près de lui et la flèche s'allume. Pendant la première minute, une téléportation dans ce monde ne fait pas perdre le colis : le destinataire apparaîtra près du nouvel endroit.

| Réglage | Ce que c'est |
|---|---|
| `pay` | `base` est toujours payé, `per-100-blocks` — pour chaque 100 blocs, `max` — jamais plus que cela |
| `min-distance` · `max-distance` | à quelle distance peut être le destinataire |
| `time` | combien de temps : `base-seconds` plus `seconds-per-100-blocks` |
| `worlds` | dans quels mondes le destinataire apparaît ; vide — le plugin choisit lui-même |
| `per-day` | combien de colis par jour ; 0 — sans limite |
| `lose-on-teleport` · `lose-on-death` | perdre le colis à la téléportation et à la mort |
| `compass` · `bar-color` | la boussole en haut de l'écran et sa couleur. [En détail](#event-compass) |
| `admin-teleport` | le bouton de téléportation dans le chat pour les admins |

Chaque bouton et chaque réglage : [EDITOR](EDITOR.fr.md#courier).

---

<a id="full-backup"></a>
## 72. Sauvegarde complète: `/ibe backup` (1.6.0)

Avant, seuls les soldes étaient copiés. Maintenant une copie complète est enregistrée à côté une fois par jour : toute la base et tous les fichiers du plugin. Ce sont le courrier, les enchères, les clans, les terrains privés, les caisses, les quêtes, les hologrammes, les villageois, les statues, les arènes, les tops et les réglages.

Cela marche pareil avec MySQL et sans. La copie est dans `plugins/IBEconomy/backups/full-….zip`.

**Comment tout récupérer**

1. Tapez `/ibe backups` et trouvez la copie par sa date.
2. `/ibe restore full-….zip` et confirmez.
3. Redémarrez le serveur. Tout revient au démarrage, et ce qu'il y avait avant est gardé dans `before-restore-….zip`.
4. Vous changez d'avis avant le redémarrage : `/ibe restore cancel`.

```
/ibe backup                                     # faire une copie maintenant
/ibe backups                                    # liste des copies
/ibe restore full-2026-12-29_03-00-00.zip       # tout récupérer, puis redémarrer
/ibe restore cancel                             # annuler
```

> [!WARNING]
> La copie complète contient vos réglages avec le mot de passe MySQL et les liens Discord. Ne l'envoyez à personne. Le plugin ne copie pas les mondes ni les inventaires des joueurs : il faut pour cela une copie ordinaire du dossier du serveur.

Dans un réseau avec un MySQL commun, récupérez la copie quand les autres serveurs sont arrêtés.

```yaml
# plugins/IBEconomy/config.yml
backups:
  every-hours: 24
  keep: 7
  full: true            # copie complète avec les soldes
  full-keep: 5          # combien en garder
  history-days: 30      # combien de jours d'historique prendre, 0 — tout
  files-in-mysql: true  # copie des fichiers dans la base MySQL elle-même
```

<a id="mysql-files"></a>
### Copie des fichiers dans MySQL (1.6.0)

Avec `storage.type: mysql`, le plugin garde dans la base une copie récente de ses fichiers : clans, enchères, boutiques, marchands, hologrammes, arènes et réglages. Elle est dans la table `ibeco_files` et se met à jour toutes les 10 minutes, à l’arrêt du serveur et après `/ibe backup`. Une sauvegarde de la base seule (chez l’hébergeur ou phpMyAdmin) suffit donc pour tout restaurer.

**Le dossier du plugin est perdu ou vous avez changé de serveur**

1. Réinstallez le plugin, indiquez dans `config.yml` la même base MySQL (en réseau, aussi la section `network`) et démarrez le serveur. L’argent est déjà là.
2. `/ibe restore mysql` montre les copies : date, nombre de fichiers et la commande prête.
3. Tapez la commande de la liste, par exemple `/ibe restore mysql server-1a2b3c`, confirmez avec `/ibe confirm` et redémarrez le serveur.
4. Saisissez de nouveau le jeton du site et le lien Discord : la copie ne contient ni mots de passe, ni jetons, ni webhooks.

- L’argent et tout ce qui est déjà dans la base ne changent pas. Les fichiers actuels sont d’abord gardés dans `backups/before-restore-files-….zip`.
- Chaque dossier du plugin a sa propre copie : une nouvelle installation n’écrase jamais l’ancienne. En réseau, le nom commence par celui du serveur.
- Avec SQLite, rien à faire : `data.db` est dans le même dossier du plugin. Copiez tout le dossier serveur éteint, ou utilisez `/ibe backup`.

---

<a id="v160-lists"></a>
## 73. 1.6.0 : commandes, permissions, placeholders, hologrammes et villageois

**Commandes**

| | | |
|---|---|---|
| `/arena [id]` | fenêtre des arènes ; `/arena pvp-1` — directement dans celle-ci | `ibeconomy.arena` |
| `/arena leave` | sortir de l'arène | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` | top des combattants de l'arène | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | comme `/arena` : fenêtre des arènes ; `/pvp pvp-1` — directement dans celle-ci, `/pvp leave` — sortir | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` | duels : la fenêtre ou le défi direct | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | duel avec un kit du serveur : vos affaires sont rangées puis rendues | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | duel pour l'argent avec ses affaires, chacun garde son inventaire | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | duel pour tout : la mise et tout l'inventaire du perdant | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` | accepter le défi, refuser | `ibeconomy.duel` |
| `/duel test [arena]` | un admin essaie seul l'arène de duels : points et tableau, sans mise ; sortir : `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` | êtes-vous en combat, protection de débutant | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` | couper et remettre son PvP | `ibeconomy.pvp.toggle` |
| `/mapevents` | événements de la carte : ce qui se passe et quand vient le suivant | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` | lancer ou arrêter un événement | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` | téléportation vers l'endroit, à environ 10 blocs | `ibeconomy.mapevents.admin` |
| `/contest` | concours en cours et vos points | `ibeconomy.contest` |
| `/courier` | prendre un colis | `ibeconomy.courier` |
| `/battleitems` | la liste des objets de combat et leurs recettes | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` | donner un objet à un joueur | `ibeconomy.battleitems.admin` |
| `/trap` | la recette et l'usage du piège | `ibeconomy.trap` |
| `/trap give <player> [amount]` | donner le piège à un joueur | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` | récupérer une copie complète ; annuler | `ibeconomy.admin` |
| `/ibe restore mysql [nom]` | restaurer les fichiers depuis la copie dans MySQL ; sans nom — la liste | `ibeconomy.admin` |

**Permissions**

| | | |
|---|---|---|
| `ibeconomy.arena` | tous | arènes : entrer, sortir, top |
| `ibeconomy.arena.bypass` | personne | entrer dans une arène fermée sans l'entrée |
| `ibeconomy.duel` | tous | duels avec mise |
| `ibeconomy.pvp` | tous | `/pvpmode` : combat et protection de débutant |
| `ibeconomy.pvp.toggle` | personne | `/pvpmode on` et `/pvpmode off`, il faut aussi `toggle.enabled` |
| `ibeconomy.combat.bypass` | admins | les commandes marchent en combat |
| `ibeconomy.mapevents` | tous | fenêtre des événements |
| `ibeconomy.mapevents.admin` | admins | `/mapevents start`, `stop` et `tp`, le bouton de téléportation dans le chat |
| `ibeconomy.contest` | tous | fenêtre du concours |
| `ibeconomy.courier` | tous | prendre des colis |
| `ibeconomy.battleitems` | tous | fabriquer, voir et utiliser les objets de combat |
| `ibeconomy.battleitems.admin` | admins | donner des objets de combat |
| `ibeconomy.trap` | tous | fabriquer, voir et utiliser le piège |
| `ibeconomy.trap.admin` | admins | donner le piège |

**Placeholders (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_arena%` · `%ibeco_arena_name%` | id de l'arène du joueur, ou vide ; son nom |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` | combattants dans son arène ; dans l'arène avec cet id, visible de partout |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` | pour cette visite : victoires, morts, série, gains |
| `%ibeco_arena_combat%` | ligne « en combat » ou « vous pouvez sortir » |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` | place au top de la semaine, victoires en tout, premier et ses victoires |
| `%ibeco_arenakills_week%` | ses victoires en arène : `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` | place au top de l'arène |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` | victoires en duel : `day`, `week`, `wipe`, `all` ; place dans le top des duels |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` | le joueur est-il en combat (`true`/`false`), combien de secondes, avec qui |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` | le joueur est-il en duel, adversaire, sa santé, mise, temps |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | type de duel et kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` | duels gagnés et perdus |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` | ce qui se passe et quand vient le suivant ; pareil avec `trader`, `contest`, `boss`, `deathchest` |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` | concours : points, place, les trois premiers |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` | boss : nom, santé, santé totale, vos dégâts |
| `%ibeco_boss_tier%` (1.6.2) | niveau du boss |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` | les meilleurs aux dégâts |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` | coursier : mètres jusqu'au destinataire, temps, colis restants aujourd'hui |

Pour une autre carte, ajoutez-la à la fin : `%ibeco_boss_next_anarchy%`, `%ibeco_toparena_week_1_name_anarchy%`.

**Hologrammes**

```
/ibholo create h1 arena-top            /ibholo create h2 arena-top-day
/ibholo create h3 arena-top-week       /ibholo create h4 arena-top-all
/ibholo create h5 arena-enter          /ibholo create h6 map-events
/ibholo create h7 airdrop              /ibholo create h8 secret-trader
/ibholo create h9 contest              /ibholo create h10 boss
/ibholo create h11 courier             /ibholo create h12 duels-top
```

Vos lignes dans n'importe quel hologramme :

```
{stats:arena-week:10}  {stats:duels-week:10}
{event:airdrop}  {event:trader}  {event:contest}  {event:boss}  {event:arena}
{event:contest:top:3}  {event:boss:top:3}
```

**Villageois et statues**

```
/ibtrader create n1 arena-keeper       # entrée : fenêtre de toutes les arènes
/ibtrader create n2 arena-exit         # sortie de l'arène
/ibtrader create n3 duelist            # duels
/ibtrader create n4 event-keeper       # événements de la carte
/ibtrader create n5 courier            # coursier
/ibstatue podium s1 top:kills          # le plus de victoires
/ibstatue podium s2 top:arena          # les meilleurs de l'arène
/ibstatue podium s3 top:online         # le plus longtemps en jeu
```

**Actions pour boutons de menu, hologrammes et villageois**

```
arena · arena:pvp-1 · arenaleave · duel · mapevents · contest · boss · courier · battleitems · tops:arena · tops:duels
```

Nouvelles conditions pour quêtes, succès et le parcours du débutant (champ `type`) :

```
arena-kill · duel-win · airdrop · contest · boss · courier
```

<!-- /1.5.4 -->
<p align="center"><a href="#contents">↑ Retour au sommaire</a> · <a href="CONFIG.fr.md">Guide de configuration</a> · <a href="README.fr.md">README</a></p>
