# IB Economy — guide de configuration

[English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · **Français** · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

Chaque réglage du plugin, section par section, en mots simples. Retour au [README](README.fr.md).

## Sommaire

- [Avant de commencer](#before-you-start)
- [Fichiers du plugin](#files-of-the-plugin)
- [Les bases : langue, qui garde l'argent, cartes, stockage](#basics)
- [Virements, top, récompenses](#transfers-top-rewards)
- [Billets, banque, change](#banknotes-bank-exchange)
- [Discord, sauvegardes, menu admin, comptes partagés, protection, panneau web](#service)
- [Trésor et taxes](#treasury-and-taxes)
- [Prêts, dépôts à terme, annulation, statistiques](#loans-deposits-undo-stats)
- [Perte à la mort, primes, récompense quotidienne, loterie, pile ou face](#pvp-and-games)
- [Vente, boutique de dons, abonnements, pièces, clans](#selling-and-shops)
- [Bot Discord, notifications, limites, dons, menu de paiement, échange](#bot-notifications-trade)
- [Panneaux, hologrammes, top public, accueil, mises à jour](#signs-holograms-greeting)
- [Noms des commandes](#command-names)
- [Saisons, argent entre cartes, boutique de régions](#seasons-maps-realty)
- [Gains et mines](#earnings-and-mines)
- [Impôt sur le revenu, objectifs, parrainage, assurance, prêts entre joueurs, protection anti-multicomptes, codes promo, Bedrock](#more-features)
- [Récompenses du top](#top-rewards)
- [Protections par bloc](#block-privates)
- [Marchands (PNJ)](#traders)
- [Coffres](#cases)
- [Casino](#casino)
- [Enchères et courrier](#auction)
- [Quêtes](#quests)
- [Pass de saison](#season-pass)
- [Événements économiques](#economy-events)
- [Menu principal](#main-menu)
- [Nouveau en 1.5.0 : commandes d'achat, bourse, boutiques, coffre vendeur, commandes payantes, votes](#v150)
- [Nouveautés 1.5.4 : réglages dans des fichiers séparés](#v154)
- [Promotions de la boutique et prix de /sell](#promotions)
- [Fichiers de monnaies](#currency-files)
- [shops/prices.yml et shops/shop.yml](#prices-and-shop)

<a id="before-you-start"></a>
## Avant de commencer

- Les réglages communs et les interrupteurs de toutes les fonctions sont dans `plugins/IBEconomy/config.yml`. Les réglages des grandes fonctions ont leurs propres fichiers : [liste](#config-files). Ouvrez-les avec un éditeur de texte (Notepad++, VS Code) et enregistrez en UTF-8.
- Après modification, tapez `/ibe reload` (ou redémarrez le serveur). Les réglages réseau et les noms de commandes demandent un redémarrage.
- **Règles YAML.** Indentez avec des espaces, jamais des tabulations ; gardez l'indentation des lignes voisines. Un texte avec des caractères spéciaux se met entre guillemets : `name: "&6Pièce"`. Une liste s'écrit `[a, b, c]` ou un `- élément` par ligne. `{}` et `[]` veulent dire « vide ».
- **Cartes.** Beaucoup de réglages prennent une carte. Écrivez le groupe (`survival_group`), le nom court (`survival`) ou n'importe quel monde de cette carte.
- **Monnaie.** `currency: ""` est la monnaie principale (en général les dollars). Sinon écrivez l'id de la monnaie : le nom du fichier dans `currencies/` (`rubies`).
- **Couleurs.** `&a`, `&6`, `&l`, etc. fonctionnent dans les noms et les textes.
- **Toute fonction se désactive** avec `enabled: false` dans sa section.
- **Les mises à jour réparent le fichier toutes seules.** Si vous supprimez une section entière par erreur, elle revient avec les valeurs par défaut à la fin du fichier au prochain démarrage. Les cartes de protections, types de blocs, effets et monnaies supprimés ne reviennent pas : c'est votre choix.
- `config-version` en haut est la version du fichier. Ne la changez pas : le plugin s'en sert pour les mises à jour uniques (par exemple, ajouter une fois de nouveaux réglages).
- Remettre une section par défaut ? Supprimez son fichier (par exemple `economy/bank.yml`) et redémarrez : un nouveau est créé avec les valeurs par défaut et les commentaires. Si `config.yml` lui-même disparaît, le plugin le restaure depuis la dernière bonne copie dans `backups/config/`.

<a id="files-of-the-plugin"></a>
## Fichiers du plugin

| Fichier | Ce que c'est |
|---|---|
| `config.yml` | Réglages communs, petites fonctions, interrupteurs de toutes les fonctions. |
| `currencies/*.yml` | Un fichier par monnaie : `dollars.yml`, `rubies.yml`. Voir [Fichiers de monnaies](#currency-files). |
| `lang/*.yml` | Tous les messages en 10 langues. Tout texte se modifie ; les lignes manquantes sont ajoutées au démarrage. |
| `shops/prices.yml` | Prix pour `/sell` et les panneaux `[SellAll]`. |
| `shops/shop.yml` | Articles de la boutique de dons `/donateshop`. |
| `game/mines.yml`, `holograms/holograms.yml`, `game/goals.yml` | Mines, hologrammes et objectifs du serveur créés en jeu. Modifiables à la main, puis `/ibe reload`. |
| `holograms/holograms-templates.yml`, `shops/traders-templates.yml`, `shops/traders.yml` | Modèles d'hologrammes (textes, couleurs, animations) · marchands, leurs articles et modèles. `traders-state.yml` garde le stock. Modèles : `shops/traders-templates.yml`, marchands placés : `shops/traders.yml`. |
| `cases/cases-templates.yml`, `cases/cases.yml` | Modèles de coffres (prix, coûts, grades, totems magiques) · coffres placés. |
| `data.db` | La base SQLite (soldes, historique, protections...). Ne pas modifier. |
| `backups/` | Sauvegardes des soldes `balances-<date>.csv`. |
| `backups/full-….zip` | Sauvegarde complète (1.6.0). [→](GUIDE.fr.md#full-backup) |
| `events/*.yml`, `pvp/*.yml` | Nouveau dans 1.6.0 : par où commencer. [→](GUIDE.fr.md#v160) |
| `web-token.txt` | Jeton de connexion du panneau web. |
| `admin-actions.log` | Journal des actions admin, des gels et des alertes multicomptes. |

<a id="config-files"></a>
### Où se trouve chaque section

Dans cette référence, un réglage est écrit avec sa section : `bank.afk-minutes` est la ligne `afk-minutes` de la section `bank`. Le premier mot indique le fichier à ouvrir. L'interrupteur d'une section, par exemple `bank.enabled`, est dans `config.yml`. Les sections absentes du tableau sont aussi dans `config.yml`.

| Section | Fichier | Description |
|---|---|---|
| `bank` | `economy/bank.yml` | Banque |
| `loans` | `economy/loans.yml` | Prêts |
| `term-deposits` | `economy/term-deposits.yml` | Dépôts à terme |
| `treasury` | `economy/treasury.yml` | Trésor du serveur |
| `auto-balance` | `economy/auto-balance.yml` | Équilibrage auto |
| `economy-events` | `economy/economy-events.yml` | Évènements économiques |
| `map-transfer` | `economy/map-transfer.yml` | Argent entre cartes |
| `earnings` | `economy/earnings.yml` | Argent des mobs et minerais |
| `command-costs` | `economy/command-costs.yml` | Commandes payantes |
| `subscriptions` | `economy/subscriptions.yml` | Paiements réguliers |
| `auction` | `shops/auction.yml` | Hôtel des ventes |
| `market` | `shops/market.yml` | Bourse |
| `donation-market` | `shops/donation-market.yml` | Marché de dons |
| `orders` | `shops/orders.yml` | Demandes d'achat |
| `sell` | `shops/sell.yml` | Vente au serveur |
| `sell-chests` | `shops/sell-chests.yml` | Coffre vendeur et bâton |
| `signs` | `shops/signs.yml` | Panneaux de boutique |
| `player-shops` | `shops/player-shops.yml` | Vitrine et recherche |
| `donations` | `shops/donations.yml` | Recharge par site |
| `traders` | `shops/traders-settings.yml` | Marchands |
| `jobs` | `game/jobs.yml` | Métiers |
| `quests` | `game/quests.yml` | Quêtes |
| `pass` | `game/pass.yml` | Passe de saison |
| `daily` | `game/daily.yml` | Récompense du jour |
| `playtime-rewards` | `game/playtime-rewards.yml` | Récompense de temps de jeu |
| `boosters` | `game/boosters.yml` | Boosters |
| `mines` | `game/mines-settings.yml` | Mines |
| `casino` | `game/casino.yml` | Casino |
| `contracts` | `game/contracts-settings.yml` | Contrats du serveur |
| `votes` | `game/votes.yml` | Récompenses de vote |
| `private-blocks` | `land/private-blocks.yml` | Blocs privés |
| `realty` | `land/realty.yml` | Immobilier |
| `menu` | `interface/menu.yml` | Menu principal |
| `menu-items` | `interface/menu-items.yml` | Objets-menus |
| `custom-menus` | `interface/custom-menus.yml` | Menus personnalisés |
| `holograms` | `holograms/holograms-settings.yml` | Hologrammes |
| `player-tops` | `holograms/player-tops.yml` | Top kills et temps de jeu |
| `top-statues` | `holograms/top-statues.yml` | Statues du classement |
| `top-rewards` | `holograms/top-rewards.yml` | Lots du classement |
| `public-top` | `holograms/public-top.yml` | Classement web |
| `cases` | `cases/cases-settings.yml` | Caisses |
| `clan-system` | `clans/clan-system.yml` | Clans |
| `web-panel` | `admin/web-panel.yml` | Panneau web |
| `dupe-watch` | `admin/dupe-watch.yml` | Surveillance des dupes |
| `wipe-schedule` | `admin/wipe-schedule.yml` | Wipe d'argent planifié |
| `join-message` | `admin/join-message.yml` | Message d'accueil |
| `commands` | `admin/commands.yml` | Noms des commandes |

<a id="basics"></a>
## Les bases : langue, qui garde l'argent, cartes, stockage

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `config-version` | `1` | Version du fichier. Ne pas changer. |
| `language` | `en` | Langue des messages : `en ru uk de es fr pl pt tr zh`. |
| `use-player-language` | `true` | Chaque joueur voit les messages dans la langue de son client Minecraft ; la console utilise `language`. |
| `startup-banner` | `true` | Le logo IB Economy avec version, stockage, monnaies et fonctions dans la console au démarrage. `false` — une ligne courte. |
| `economy-provider` | `ibeconomy` | Qui garde l'argent. `ibeconomy` — ce plugin (recommandé), il s'enregistre dans Vault et prend `/balance /pay /baltop`. Un nom de plugin (`CMI`, `Essentials`, `XConomy`...) — ce plugin garde la monnaie principale, IB Economy ajoute ses monnaies et fonctions via Vault. `auto` — un autre plugin d'économie s'il est trouvé. |
| `external-mode.disable-own-balance-commands` | `true` | Quand un autre plugin garde l'argent, nos `/balance /pay /baltop /paytoggle /eco` ne sont pas enregistrées pour éviter les conflits. |
| `world-groups` | `{}` | Cartes. Les mondes d'un groupe partagent un solde : `survival_group: [survival, survival_nether, survival_the_end]`. Les mondes non listés sont dans `default`. Ne renommez pas un groupe qui contient déjà de l'argent. |
| `group-names` | `{}` | Noms de cartes vus par les joueurs : `survival_group: "Survie"` ou un par langue (`en: "Anarchy"`, `fr: "Anarchie"`). |
| `no-income-maps` | `[hub]` | sur ces cartes l'argent par carte ne se gagne pas : `/sell` et sell all, panneaux de vente, marchands sans carte propre, mobs et minerai, échange en dollars, prêts, encaissement de chèques, codes promo en dollars, la banque et les dépôts à terme. Les rubis (monnaie globale) ne sont pas limités. `[]` — aucune limite. [Hub et cartes fermées](GUIDE.fr.md#map-limits) |
| `storage.type` | `sqlite` | `sqlite` — fichier `data.db`, rien à configurer. `mysql` — MySQL/MariaDB (nécessaire pour un réseau de serveurs). |
| `storage.mysql.host / port / database / user / password` | `localhost / 3306 / minecraft / root / ""` | Connexion MySQL. |
| `storage.mysql.parameters` | `useSSL=false&characterEncoding=utf8` | Options de connexion en plus. |
| `storage.mysql.pool-size` | `4` | Nombre de connexions gardées ouvertes. |
| `storage.table-prefix` | `ibeco_` | Préfixe des tables du plugin. |
| `storage.autosave-seconds` | `5` | Fréquence d'écriture des soldes modifiés en base. Tout est écrit à l'arrêt. |
| `storage.offline-cache-minutes` | `5` | Durée en mémoire des soldes des joueurs hors ligne après usage. |
| `history.enabled` | `true` | Enregistrer chaque opération (qui, combien, où, pourquoi) pour `/history` et `/eco history`. |
| `history.keep-days` | `90` | Jours de conservation de l'historique. |
| `format.thousands-separator` | `" "` | Séparateur des milliers : `1 500`. |
| `format.decimal-separator` | `"."` | Séparateur décimal : `1 500.50`. |

**Réseau de serveurs** (`network`). Un seul serveur — laissez `enabled: false` et n'y touchez pas. Plusieurs serveurs derrière BungeeCord/Velocity avec un argent commun : sur chacun `storage.type: mysql` avec la même base, `network.enabled: true`, un `server-name` unique, les mêmes `currencies/` et `world-groups`. Redémarrage nécessaire. Pas à pas, avec des exemples prêts pour trois serveurs : [guide du réseau](NETWORK.fr.md).

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `network.enabled` | `false` | Activer le mode réseau. |
| `network.server-name` | `""` | Nom unique de ce serveur (`survival`, `skyblock`). |
| `network.sync` | `database` | Comment les serveurs apprennent les changements : `database` (table `ibeco_sync`, rien à installer, environ `poll-millis` de délai) ou `redis` (instantané, nécessite Redis). |
| `network.poll-millis` | `500` | Fréquence de vérification de la base en mode `database`. |
| `network.run-global-tasks` | `true` | Taxes, loterie, dépôts et autres tâches communes. Laissez `true` partout : un serveur est choisi tout seul, et s'il s'arrête, un autre prend le relais. `false` — ce serveur ne les fait jamais. |
| `network.redis.host / port / username / password / channel` | `localhost / 6379 / "" / "" / ibeconomy` | Connexion Redis ; `username` seulement pour Redis 6+ avec ACL. |

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `hooks.vault` | `true` | S'enregistrer dans Vault (monnaie principale). |
| `hooks.vault-unlocked` | `true` | S'enregistrer dans VaultUnlocked (toutes les monnaies). |
| `hooks.route-transfers-to-sender-group` | `true` | Quand une boutique ou un marché déplace de l'argent entre joueurs via Vault, le receveur le reçoit sur la carte de l'envoyeur. |

<a id="transfers-top-rewards"></a>
## Virements, top, récompenses

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `pay.offline-income-message` | `true` | À la connexion, dire combien d'argent est arrivé pendant l'absence. |
| `pay.confirm-above` | `10000` | Les virements à partir de ce montant demandent une confirmation dans un menu. `0` — jamais. |
| `pay.requests` | `true` | `/payrequest` — demander de l'argent à un joueur (boutons Payer / Refuser). |
| `pay.min-playtime-minutes` | `60` | Donner de l'argent (`/pay`, billets, comptes partagés) seulement après autant de minutes de jeu. Bloque les multicomptes neufs. `0` — sans limite. `ibeconomy.bypass.playtime` l'ignore. |
| `top.size` | `100` | Nombre de joueurs gardés dans le top. |
| `top.refresh-seconds` | `60` | Fréquence de recalcul du top. |
| `top.menu` | `true` | `/baltop` ouvre un menu avec des têtes ; `false` — texte dans le chat. |

**Récompense de temps de jeu** (`playtime-rewards`) : de l'argent toutes les N minutes de jeu actif ; le temps AFK ne compte pas.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `enabled` | `true` | Activé/désactivé. |
| `interval-minutes` | `30` | Fréquence de la récompense. |
| `disabled-maps` | `[hub]` | Cartes où le temps ne compte pas. |
| `afk-minutes` | `5` | Qui ne fait rien plus longtemps est AFK. |
| `mode` | `best` | `best` — seulement la plus grande récompense autorisée ; `all` — toutes celles qui correspondent. |
| `rewards.<nom>.permission` | `""` / `ibeconomy.reward.vip` | Qui la reçoit. Vide — tout le monde. N'importe quel nom de permission. |
| `rewards.<nom>.currency` | `""` | Monnaie de la récompense. |
| `rewards.<nom>.amount` | `50` / `100` | Montant. |
| `rewards.<nom>.commands` | `[]` | Commandes console au paiement, `%player%` est le nom. |
| `rewards.<nom>.maps` | `[]` | Seulement sur ces cartes (vide — partout). Les cartes peuvent payer différemment. |

<a id="banknotes-bank-exchange"></a>
## Billets, banque, change

**Billets** — `/withdraw <montant> [monnaie]` transforme l'argent en objet ; un clic droit l'encaisse. Chaque billet marche une fois, une copie dupliquée non.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `banknotes.enabled` | `true` | Activé/désactivé. |
| `banknotes.material` | `PAPER` | Objet du billet. |
| `banknotes.minimum` | `1` | Plus petit billet. |
| `banknotes.same-map-only` | `true` | Encaissable seulement sur la carte où il a été écrit : l'argent de l'anarchie n'atteint pas la survie. |
| `banknotes.personal` | `true` | `/withdraw <montant> [monnaie] <joueur>` — seul ce joueur peut l'encaisser (`ibeconomy.banknote.personal`). |

**Banque** — `/bank` : épargne avec intérêts. Les boutiques et `/pay` ne dépensent pas l'argent de la banque.

Fichiers: `economy/bank.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `bank.enabled` | `true` | Activé/désactivé. |
| `bank.currency` | `""` | Monnaie de la banque. |
| `bank.interest-interval-minutes` | `60` | Fréquence des intérêts. |
| `bank.interest-only-online` | `true` | Intérêts seulement pour les joueurs en ligne. |
| `bank.afk-minutes` | `5` | Les joueurs AFK n'ont pas d'intérêts. `0` — tout le monde en a. |
| `bank.levels.<n>.capacity` | `10000 / 50000 / 250000` | Contenance du niveau. |
| `bank.levels.<n>.interest-percent` | `0.2 / 0.3 / 0.4` | Intérêt par versement. |
| `bank.levels.<n>.max-interest` | `20 / 150 / 400` | Plafond d'un versement (`0` — aucun). |
| `bank.levels.<n>.upgrade-cost` | `0 / 5000 / 25000` | Prix du niveau (`/bank upgrade`). Ajoutez d'autres niveaux de la même façon. |

**Change** — `/exchange <de> <vers> <montant>`.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `exchange.enabled` | `true` | Activé/désactivé. |
| `exchange.fee-percent` | `0` | Frais en pourcentage (au trésor). |
| `exchange.rates` | `rubies-dollars: 100` | `a-b: N` veut dire 1 a = N b. Seules les directions listées marchent. N'autorisez pas le change dans les deux sens entre une monnaie par carte et une monnaie de tout le serveur, sinon l'argent passera d'une carte à l'autre. |
| `exchange.credit-maps` | `[]` | Cartes des boutons lors d'un échange au hub (`no-income-maps`) : `/exchange` y demande dans le chat sur quelle carte créditer les dollars, comme `/daily` ; aussi `/exchange rubies dollars 5 virus`. `[]` — toutes les cartes sauf `no-income-maps`. |

<a id="service"></a>
## Discord, sauvegardes, menu admin, comptes partagés, protection, panneau web

Fichiers: `admin/web-panel.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `discord.enabled` | `false` | Notifications dans un salon Discord via webhook. |
| `discord.webhook-url` | `""` | Paramètres du salon → Intégrations → Webhooks → copier l'URL. |
| `discord.large-transfer` | `10000` | Signaler les virements à partir de ce montant. |
| `discord.admin-actions` | `true` | Signaler give/take/set des admins, remises à zéro, imports. |
| `discord.donations` | `true` | Signaler les recharges de dons. |
| `backups.every-hours` | `24` | Sauvegarde automatique des soldes toutes les N heures (`0` — manuel seulement, `/ibe backup`). |
| `backups.keep` | `7` | Nombre de sauvegardes récentes gardées. Restaurer : `/ibe restore <fichier>`. |
| `backups.full` | `true` | copie complète avec les soldes (1.6.0). [→](GUIDE.fr.md#full-backup) |
| `backups.full-keep` | `5` | combien en garder |
| `backups.history-days` | `30` | combien de jours d'historique prendre, 0 — tout |
| `backups.files-in-mysql` | `true` | garder une copie des fichiers du plugin dans la base MySQL elle-même (1.6.0). [→](GUIDE.fr.md#mysql-files) |
| `admin-menu.step` | `100` | `/ibe players` : montant d'un clic ; Maj — ×10. |
| `shared-accounts.enabled` | `true` | `/account` — un compte pour un clan, une ville ou une équipe ; les membres déposent et retirent. |
| `shared-accounts.max-per-player` | `3` | Nombre de comptes qu'un joueur peut posséder. |
| `protection.enabled` | `true` | Surveille ceux qui reçoivent trop d'argent trop vite et prévient les admins (`ibeconomy.protection.alerts`) et Discord. |
| `protection.window-minutes` | `10` | Fenêtre de temps de la vérification. |
| `protection.freeze` | `false` | `true` — geler ce joueur tout de suite (pas de virements, billets, change ni retraits bancaires) jusqu'à `/ibe unfreeze <joueur>`. |
| `protection.limits.<monnaie>` | `dollars: 100000`, `rubies: 1000` | Limite par fenêtre. Les monnaies sans ligne ne sont pas vérifiées. |
| `web-panel.enabled` | `false` | Page admin dans le navigateur (lecture seule) : totaux, top, recherche de joueur, historique, stats. |
| `web-panel.bind` | `0.0.0.0` | `127.0.0.1` — cette machine seulement (via un tunnel SSH). |
| `web-panel.port` | `8765` | Port ; ouvrez-le chez votre hébergeur. |
| `web-panel.token` | `""` | Jeton de connexion ; vide — créé dans `web-token.txt`. Pour Internet, placez HTTPS devant. |

<a id="treasury-and-taxes"></a>
## Trésor et taxes

**Trésor** — taxes, frais et pertes ne disparaissent pas, ils vont ici ; prix et prêts peuvent en sortir. `/treasury` — voir ; admins : `give`, `take`, `add`.

Fichiers: `economy/treasury.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `treasury.enabled` | `true` | Activé/désactivé. |
| `treasury.command` / `aliases` | `treasury` / `[]` | Nom de la commande et alias. |
| `treasury.collect.<source>` | `true` | Ce qui va au trésor : `pay-tax`, `exchange-fee`, `wealth-tax`, `inactive-tax`, `loans`, `lottery`, `bounty`, `coinflip`, `casino`, `death`, `shop`, `subscriptions`, `map-transfer`, `realty`, `income-tax`, `insurance`, `private-blocks`. `false` — cet argent quitte simplement l'économie. |

**Impôt sur la fortune** — toutes les `interval-hours`, un pourcentage de ce qui dépasse `threshold` est prélevé. Exemple : seuil 1 000 000, 0.5%, solde 3 000 000 → impôt 10 000.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `wealth-tax.enabled` | `false` | Activé/désactivé. |
| `wealth-tax.interval-hours` | `24` | Fréquence. |
| `wealth-tax.threshold` | `1000000` | L'argent en dessous n'est jamais taxé. |
| `wealth-tax.percent` | `0.5` | Pourcentage de la part au-dessus du seuil. |
| `wealth-tax.currencies` / `maps` | `[]` | Seulement ces monnaies / cartes (vide — toutes). |
| `wealth-tax.exempt-players` | `[]` | Noms jamais taxés (et la permission `ibeconomy.tax.exempt`). |

**Taxe d'inactivité** — les joueurs absents depuis `after-days` jours perdent un pourcentage toutes les `interval-hours` ; leur argent retourne dans l'économie.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `inactive-tax.enabled` | `false` | Activé/désactivé. |
| `inactive-tax.after-days` | `60` | Jours sans connexion. |
| `inactive-tax.interval-hours` | `24` | Fréquence. |
| `inactive-tax.percent` | `5` | Pourcentage du solde. |
| `inactive-tax.min-balance` | `1000` | Jamais en dessous. |
| `inactive-tax.currencies` / `maps` | `[]` | Seulement celles-ci (vide — toutes). |

<a id="loans-deposits-undo-stats"></a>
## Prêts, dépôts à terme, annulation, statistiques

**Prêts du serveur** — `/loan take <montant>`, `/loan repay [montant|all]`.

Fichiers: `economy/loans.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `loans.enabled` | `true` | Activé/désactivé. |
| `loans.command` / `aliases` | `loan` / `[credit]` | Commande. |
| `loans.currency` | `""` | Monnaie. |
| `loans.min-amount` / `max-amount` | `100` / `5000` | Taille du prêt. |
| `loans.max-by-bank-level.<niveau>` | `2: 10000`, `3: 25000` | Prêts plus gros pour les niveaux de banque élevés. |
| `loans.interest-percent` | `10` | Dette = montant + ce pourcentage. |
| `loans.term-days` | `7` | Jours pour rembourser. |
| `loans.min-playtime-hours` | `5` | Heures de jeu nécessaires pour emprunter. |
| `loans.from-treasury` | `false` | `true` — les prêts sortent du trésor (trésor vide — pas de prêt). |
| `loans.overdue.fine-percent` | `5` | Amende unique en cas de retard. |
| `loans.overdue.block-transfers` | `true` | Les retardataires ne peuvent pas `/pay` ni écrire de billets. |
| `loans.overdue.auto-collect` | `true` | La dette est prélevée automatiquement sur le solde. |

**Dépôts à terme** — `/termdeposit open <plan> <montant>` : l'argent est bloqué quelques jours et revient avec des intérêts ; `close <id>` avant — sans intérêts.

Fichiers: `economy/term-deposits.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `term-deposits.enabled` | `true` | Activé/désactivé. |
| `term-deposits.command` / `aliases` | `termdeposit` / `[term]` | Commande. |
| `term-deposits.currency` | `""` | Monnaie. |
| `term-deposits.max-active` | `3` | Dépôts simultanés par joueur. |
| `term-deposits.interest-from-treasury` | `false` | `true` — le trésor paie les intérêts (aucun s'il manque). |
| `term-deposits.plans.<plan>.days / percent / min / max` | `week: 7 / 3 / 1000 / 100000`, `month: 30 / 15 / 5000 / 500000` | Plans : durée, intérêt, montant mini et maxi. Ajoutez les vôtres. |
| `undo.enabled` | `true` | `/eco undo <id>` annule une opération de `/eco history` ; un virement revient à l'envoyeur. |
| `stats.enabled` | `true` | `/eco stats [jours]` et la page Stats du panneau web : argent créé et retiré. |
| `stats.keep-days` | `200` | Jours d'instantanés quotidiens gardés. |

<a id="pvp-and-games"></a>
## Perte à la mort, primes, récompense quotidienne, loterie, pile ou face

**Perte à la mort** — les joueurs perdent une partie de leur solde en mourant (seulement sur les cartes listées).

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `death-loss.enabled` | `false` | Activé/désactivé. |
| `death-loss.maps` | `[anarchy]` | Où ça marche. |
| `death-loss.only-pvp` | `true` | Seulement si tué par un joueur. |
| `death-loss.percent` | `10` | Pourcentage du solde. |
| `death-loss.max` | `0` | Plafond (`0` — aucun). |
| `death-loss.min-balance` | `0` | Rien n'est perdu en dessous. |
| `death-loss.to` | `killer` | Où va l'argent : `killer`, `banknote` (tombe en billet), `treasury`, `none`. |
| `death-loss.no-killer` | `banknote` | Pareil quand aucun joueur n'a tué (`only-pvp: false`). |

Non concernés : `ibeconomy.deathloss.exempt` ; une assurance peut couvrir la perte.

**Primes** — `/bounty set <joueur> <montant>` ; tuez la cible pour la toucher.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `bounty.enabled` | `true` | Activé/désactivé. |
| `bounty.command` / `aliases` | `bounty` / `[hunt]` | Commande. |
| `bounty.currency` | `""` | Monnaie. |
| `bounty.min` / `max` | `100` / `0` | Limites (`0` — pas de maximum). |
| `bounty.fee-percent` | `5` | Frais à la pose (au trésor). |
| `bounty.expire-days` | `7` | Les primes non touchées reviennent à ceux qui les ont posées. |
| `bounty.maps` | `[]` | Seulement sur ces cartes. |
| `bounty.disabled-maps` | `[hub]` | Impossible de mettre une prime ici (le hub) ; elle se gagne sur la carte où elle a été posée. |
| `bounty.menu` | `true` | `/bounty list` en menu. |
| `bounty.discord` | `true` | Annoncer dans Discord. |

**Récompense quotidienne** — `/daily`.

Fichiers: `game/daily.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `daily.enabled` | `true` | Activé/désactivé. |
| `daily.command` / `aliases` | `daily` / `[reward]` | Commande. |
| `daily.currency` | `""` | Monnaie. |
| `daily.amount` | `100` | Récompense de base. |
| `daily.streak-bonus` | `50` | Bonus pour chaque jour d'affilée. |
| `daily.max-streak` | `7` | La série n'augmente plus après. |
| `daily.cooldown-hours` | `20` | Heures entre deux récompenses. |
| `daily.reset-after-hours` | `48` | Manquée plus longtemps, la série repart à zéro. |
| `daily.multipliers.<permission>` | `ibeconomy.daily.vip: 1.5`, `ibeconomy.daily.premium: 2` | Multiplicateur par permission ; le plus grand gagne. N'importe quel nom de permission. |
| `daily.disabled-maps` | `[]` | Pas de `/daily` là. |
| `daily.remind-on-join` | `true` | Rappeler à la connexion quand elle est prête. |
| `daily.hub-maps` | `[hub, lobby, spawn]` | Au hub, `/daily` affiche des boutons de cartes pour choisir. |
| `daily.reward-maps` | `[]` | Cartes où la récompense peut aller (vide — toutes). `/daily <carte>` — directement là. |
| `daily.choose-map` | `true` | `false` — « indisponible ici » au lieu des boutons. |

**Loterie** — `/lottery buy [nombre]`.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `lottery.enabled` | `true` | Activé/désactivé. |
| `lottery.command` / `aliases` | `lottery` / `[lotto]` | Commande. |
| `lottery.currency` | `""` | Monnaie. |
| `lottery.ticket-price` | `100` | Prix d'un ticket. |
| `lottery.max-tickets` | `10` | Tickets par joueur et par tirage. |
| `lottery.draw-every-hours` | `24` | Fréquence du tirage. |
| `lottery.treasury-percent` | `10` | Part de la cagnotte pour le trésor. |
| `lottery.min-players` | `2` | Moins de joueurs — la cagnotte est reportée. |
| `lottery.broadcast` / `discord` | `true` | Annoncer le gagnant. |

**Pile ou face** — depuis 1.3.3 dans le [casino](#casino) (`casino.coinflip`) ; l'ancienne section `coinflip:` est déplacée automatiquement.

<a id="selling-and-shops"></a>
## Vente, boutique de dons, abonnements, pièces, clans

**Vente au serveur** — `/sell hand|all|<objet>`, `/worth [objet]`. Les prix sont dans `shops/prices.yml`.

Fichiers: `shops/sell.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `sell.enabled` | `true` | Activé/désactivé (les prix marchent quand même pour les panneaux `[SellAll]`). |
| `sell.command` / `aliases` | `sell` / `[]` | Commande. |
| `sell.worth-command` | `worth` | Nom de la commande de prix (vide — aucune). |
| `sell.currency` | `""` | Monnaie. |
| `sell.daily-limit` | `50000` | Argent qu'un joueur peut gagner en vendant par jour (`0` — sans limite). |
| `sell.plain-items-only` | `true` | Les objets nommés ou enchantés ne sont pas achetés. |
| `sell.damaged-items` | `scaled` | 1.4.8 : outils et armures usés : `scaled` — prix × durabilité restante, `full` — prix plein, `none` — non rachetés. |
| `sell.disabled-maps` | `[]` | Pas de vente là. |
| `sell.floating.enabled` | `false` | Prix flottants : beaucoup de ventes font baisser le prix. |
| `sell.floating.step` | `640` | Tous les tant d'objets vendus... |
| `sell.floating.drop-percent` | `5` | ...le prix baisse de ce pourcentage... |
| `sell.floating.min-percent` | `30` | ...mais pas sous ce pourcentage du prix de base. |
| `sell.floating.recover-percent-per-hour` | `10` | Les prix remontent chaque heure. |

**Boutique de dons** — `/donateshop`, un menu de `shops/shop.yml` qui lance des commandes console.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `donation-shop.enabled` | `true` | Activé/désactivé. |
| `donation-shop.command` / `aliases` | `donateshop` / `[dshop]` | Commande. |
| `donation-shop.currency` | `rubies` | Monnaie par défaut des articles. |
| `donation-shop.disabled-maps` | `[hub]` | Cartes où `shops.default` ne s'ouvre pas (une section propre, `shops.hub`, fonctionne). |

**Abonnements** — paiements réguliers : taxe de protection, frais VIP, n'importe quoi. `/subscriptions` — ce qui est prélevé et quand.

Fichiers: `economy/subscriptions.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `subscriptions.enabled` | `false` | Activé/désactivé. |
| `subscriptions.command` / `aliases` | `subscriptions` / `[subs]` | Commande. |
| `list.<id>.enabled` | `true` / `false` | 1.4.4 : `false` — ce paiement est désactivé (les exemples le sont). |
| `list.<id>.name` | `"{t:sub-name-vip}"` | Nom vu par les joueurs. `{t:clé}` — un texte lang dans la langue du joueur (`{t:sub-name-privat-tax}` — « Taxe de protection »). |
| `list.<id>.permission` | `group.vip` | Qui paie (joueurs ayant cette permission). Vide — tout le monde. |
| `list.<id>.currency` | `""` | Monnaie. |
| `list.<id>.amount` | `1000` | Montant fixe. |
| `list.<id>.unit-placeholder` | `""` / `%ibeco_privat_count%` | Un nombre issu d'un placeholder : `%ibeco_privat_count%` — les protections par bloc du joueur (sans PlaceholderAPI), ou un de PlaceholderAPI (`%griefprevention_claims%`). |
| `list.<id>.per-unit` | `0` / `50` | ...chaque unité coûte ça. |
| `list.<id>.every-days` | `30` | Fréquence. |
| `list.<id>.to` | `treasury` | `treasury` ou `none`. |
| `list.<id>.retry-hours` | `24` | Pas assez d'argent — nouvel essai après. |
| `list.<id>.maps` | `[]` | 1.4.3 : le solde de quelle carte paie (par ex. `[survival]` — là où sont les protections), où que soit le joueur. Vide — la carte actuelle du joueur, mais jamais dans le hub (`no-income-maps`) : rien n'y est prélevé et aucun message « non payé », le paiement attend que le joueur entre sur une carte. |
| `list.<id>.on-success` / `on-fail` | `[]` / commandes | Commandes console après paiement / quand le joueur ne peut pas payer (par ex. retirer le rang). |

**Pièces** — `/coins withdraw <montant>` donne des pièces en objets, `/coins deposit [hand|all]` les reprend. Le serveur compte les pièces émises, donc les copies sont refusées.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `coins.enabled` | `true` | Activé/désactivé. |
| `coins.command` / `aliases` | `coins` / `[coin]` | Commande. |
| `coins.currency` | `""` | Monnaie. |
| `coins.name` | `"&6Coin %value%"` | Nom de l'objet. |
| `coins.same-map-only` | `true` | Dépôt seulement sur la carte où elles ont été prises. |
| `coins.right-click-deposit` | `true` | Clic droit sur une pièce pour la déposer. |
| `coins.denominations.<valeur>` | `1: GOLD_NUGGET`, `10: GOLD_INGOT`, `100: GOLD_BLOCK` | Valeur → objet. |

**Banque de clan** — `/clanbank`, marche avec n'importe quel plugin de clans via PlaceholderAPI.

Fichiers: `clans/clan-system.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `clan-system.enabled / provider / other-plugins / command / aliases / chat-command / admin-command / ally-command` | `true / auto / [SimpleClans, …] / clan / [clans] / cc / clanadmin / ac` | Clans intégrés : oui/non, intégrés ou d'un autre plugin (`auto`, `own`, `other`), liste des autres plugins de clans, commandes. Tous les autres réglages sont dans `clans/clans.yml`. [→](GUIDE.fr.md#clan-system) |
| `clan-system.base / tasks / boosters / salaries / alliances / wars / points: enabled` | `true` | Interrupteurs des parties : base, tâches, boosters, salaires, alliances, guerres, points de capture. [→](GUIDE.fr.md#clan-153) |
| `clans/clans.yml`: `create`, `disabled-maps`, `rejoin-hours`, `novice-days`, `invite-hours`, `roles`, `levels`, `xp`, `bank`, `vault`, `home`, `chat`, `friendly-fire`, `tag`, `tag-styles`, `rubies`, `wipe`, `inactive`, `base`, `tasks`, `boosters`, `salaries`, `alliances`, `wars`, `points`, `fame` | | Chaque réglage est expliqué dans le fichier. [→](GUIDE.fr.md#clan-system) |
| `clans.enabled` | `true` | Activé/désactivé. |
| `clans.command` / `aliases` | `clanbank` / `[cbank]` | Commande. |
| `clans.currency` | `""` | Monnaie. |
| `clans.clan-placeholder` | `%simpleclans_clan_tag%` | Donne le nom du clan (Towny : `%townyadvanced_town%`). |
| `clans.leader-placeholder` | `%simpleclans_is_leader%` | Indique si le joueur est le chef (Towny : `%townyadvanced_is_mayor%`). |
| `clans.leader-values` | `["yes", "true"]` | Valeurs qui veulent dire « chef ». Seuls les chefs retirent. |
| `clans.show-in-top` | `false` | Banques de clan dans le top. |
| `clans.tax.enabled / amount / every-days` | `false / 100 / 7` | Les membres paient régulièrement à la banque du clan. |

<a id="bot-notifications-trade"></a>
## Bot Discord, notifications, limites, dons, menu de paiement, échange

Fichiers: `shops/donations.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `discord-bot.enabled` | `false` | `!balance [joueur]` et `!top [monnaie]` dans Discord (nécessite DiscordSRV ; liez le compte avec `/discord link`). |
| `discord-bot.prefix` | `!` | Préfixe des commandes. |
| `discord-bot.channels` | `[]` | Ids des salons où le bot répond (vide — partout). |
| `discord-bot.top-map` | `default` | Cartes montrées par `!top` : une, une liste ou `all`. |
| `discord-bot.top-size` | `10` | Places dans `!top`. |
| `discord-bot.commands.balance / top` | `balance / top` | Noms des commandes du bot. |
| `notifications.enabled` | `true` | « +500$ » au-dessus de la barre d'action et un son quand l'argent arrive. |
| `notifications.actionbar` | `true` | L'afficher dans la barre d'action. |
| `notifications.sound` | `entity.experience_orb.pickup` | Son (vide — aucun). |
| `notifications.volume` / `pitch` | `0.6` / `1.4` | Volume et hauteur du son. |
| `notifications.income-only` | `true` | Seulement l'argent entrant. |
| `notifications.min-amount` | `0` | Montants plus petits silencieux. |
| `notifications.types` | `[]` | Seulement ces types d'opérations (vide — tous). |
| `pay-limit.enabled` | `true` | Limite quotidienne de `/pay` (contre la vente d'argent du jeu). |
| `pay-limit.limits.<monnaie>` | `dollars: 100000`, `rubies: 500` | Limite par jour. Sans limite : `ibeconomy.bypass.paylimit`. |
| `donations.enabled` | `true` | `ibtopup <joueur> <montant> <id-paiement>` pour les boutiques de dons (Tebex, EasyDonate). Un id de paiement n'est jamais livré deux fois. |
| `donations.command` / `aliases` | `ibtopup` / `[ibdonate]` | Commande. |
| `donations.console-only` | `true` | Seule la console/RCON peut la lancer ; `false` — aussi les joueurs avec `ibeconomy.topup`. |
| `donations.currency` | `rubies` | Monnaie des dons. |
| `donations.broadcast` | `false` | Annoncer les recharges dans le chat. |
| `donations.bonus` | `{}` | Bonus de recharge : `1000: 10` — dès 1000, +10%. |
| `pay-menu.enabled` | `true` | `/pay` sans arguments ouvre un menu de têtes → montant → confirmation. |
| `pay-menu.amounts` | `[10, 100, 1000, 10000, 100000]` | Boutons de montant ; « Autre montant » se tape dans le chat. |
| `pay-menu.all-currencies` | `true` | Un bouton pour changer de monnaie. |
| `pay-menu.hide-vanished` | `true` | Cacher les admins invisibles. |
| `trade.enabled` | `true` | `/trade <joueur>` — une fenêtre sûre pour objets et argent ; les deux confirment. |
| `trade.command` / `aliases` | `trade` / `[ibtrade]` | Commande. |
| `trade.max-distance` | `32` | Proximité nécessaire (`0` — partout sur la même carte). |
| `trade.same-map` | `true` | Échange sur la même carte uniquement : objets et argent ne changent pas de carte, même avec `max-distance: 0`. |
| `trade.currency` | `""` | Monnaie. |
| `trade.money-buttons` | `[100, 1000, 10000]` | Boutons « +montant ». |

<a id="signs-holograms-greeting"></a>
## Panneaux, hologrammes, top public, accueil, mises à jour

**Panneaux.** La ligne 1 est l'étiquette. `[Buy]` — acheter au serveur, `[Sell]` — vendre au serveur (créés par les admins). `[Trade]` sur un coffre — une boutique de joueur. `[SellAll]` — vend tout l'inventaire aux prix de `shops/prices.yml`. Ligne 2 — quantité, ligne 3 — objet (`hand` — celui en main), ligne 4 — prix (`100`, `100 rubies`, pour `[Trade]` `B 100 : S 60`).

Fichiers: `shops/signs.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `signs.enabled` | `true` | Activé/désactivé. |
| `signs.currency` | `""` | Monnaie par défaut. |
| `signs.tags.buy / sell / trade / sellall` | `[Buy] / [Sell] / [Trade] / [SellAll]` | Étiquettes de la ligne 1. |
| `signs.colors.*` | `&1` | Couleur de l'étiquette. |

**Hologrammes** — intégrés (TextDisplay, 1.19.4+). `/ibholo create [nom] <modèle> [argument]`, `templates`, `set`, `text`, `move`, `delete`, `list`, `refresh`. Modèles, textes, couleurs et animations sont dans `holograms/holograms-templates.yml` (le fichier explique chaque option) ; les hologrammes placés, dans `holograms/holograms.yml`.

Fichiers: `holograms/holograms-settings.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `holograms.enabled` | `true` | Activé/désactivé. |
| `holograms.command` / `aliases` | `ibholo` / `[ibhologram]` | Commande. |
| `holograms.size` | `10` | Places dans un nouveau top (`/ibholo set <nom> size` en change un). |
| `holograms.animations` | `true` | Animations de tous les hologrammes (un seul : `/ibholo set <nom> animation on/off`). |
| `holograms.animation-ticks` | `2` | Vitesse des images : `2` — 10 images par seconde, plus — plus lent. |
| `holograms.clicks` | `true` | Clics sur les hologrammes et boutons. |
| `holograms.click-cooldown-ms` | `600` | Pause entre deux clics d'un joueur. |
| `holograms.view-distance` | `48` | À quelle distance un hologramme est mis à jour et un hologramme personnel est affiché. |
| `holograms.height` | `1.2` | Combien de blocs au-dessus de vos pieds un nouvel hologramme est placé. |
| `holograms.separator` | `"&8&m       …"` | La ligne `{line}` des modèles. |
| `holograms.earn-types` | `[DEPOSIT, REWARD, SELL, ...]` | Opérations comptées comme gains pour `week` et `day`. Ajoutez `PAY_IN` pour compter aussi les transferts. |
| `holograms/holograms-templates.yml` : `background-mode` · `line-spacing` | `block` · `0.1` | 1.4.1 : `block` — un fond sous le texte, `lines` — une bande par ligne, `none` — aucun ; l'écart entre bandes en parts de ligne. `padding-top`/`padding-bottom` acceptent des fractions (0.5). Par hologramme : `/ibholo set <nom> background-mode|line-spacing|padding-top <valeur>`. [Hologrammes personnels](GUIDE.fr.md#holograms). |

**Top public** — une page web pour les joueurs : top de tous les temps, de la semaine et du jour. Sans connexion.

Fichiers: `holograms/public-top.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `public-top.enabled` | `true` | Activé/désactivé. |
| `public-top.bind` / `port` | `0.0.0.0` / `8156` | Adresse et port. |
| `public-top.title` | `""` | Titre de la page (vide — le titre standard de `lang/`). |
| `public-top.language` | `""` | Langue de la page (vide — `language`). |
| `public-top.size` | `25` | Places affichées. |
| `public-top.currencies` / `maps` | `[]` | Lesquelles (vide — toutes). |
| `public-top.head-url` | `https://mc-heads.net/avatar/{name}/32` | Images de têtes (vide — aucune). |
| `public-top.head-source` | `skin` | `skin` — têtes selon le skin du joueur sur le serveur (CMI, SkinsRestorer, aussi hors ligne ; la page sert `/head/<uuid>.png`) ; `url` — seulement `head-url`, comme avant. 1.4.5. |
| `public-top.accent-color` | `#f2c14e` | Couleur principale de la page. |
| `public-top.refresh-seconds` / `cache-seconds` | `60` / `60` | Fréquence de mise à jour des données. |

**Accueil à la connexion** — une tête dessinée en blocs et l'argent sur chaque carte, banque, place au top, prêt, récompense du jour et boutons. Tester : `/ibe welcome [joueur]`.

Fichiers: `admin/join-message.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `join-message.enabled` | `true` | Activé/désactivé. |
| `join-message.delay-ticks` | `20` | Délai après la connexion (20 ticks = 1 s). |
| `join-message.wait-for-login` | `true` | Avec AuthMe — afficher après `/login`. |
| `join-message.cmi-hint` | `true` | Astuce dans la console si CMI accueille aussi les joueurs. |
| `join-message.head.enabled` / `url` | `true` / `mc-heads.net/avatar/{name}/8` | La tête 8×8. |
| `join-message.head.wait-seconds` | `5` | Combien de secondes attendre le skin avant l'accueil (les plugins de skins l'appliquent 1–3 s après la connexion). 1.4.5. |
| `join-message.maps` | `[]` | Cartes à montrer (vide — toutes). |
| `join-message.hide-maps` | `[hub, lobby, spawn]` | Jamais montrées. |
| `join-message.chat-width` | `320` | Largeur du chat en pixels : une ligne longue du message passe à la suivante et reste à côté de la tête. |
| `join-message.hide-empty-maps` | `false` | Ignorer les cartes vides. |
| `join-message.show.balances / bank / top / loan / daily / buttons` | `true` | Lignes à afficher. |
| `join-message.buttons.bank / daily / history` | `/bank`, `/daily`, `/history` | Commandes des boutons (vide — pas de bouton). |
| `join-message.extra-lines` | `[]` | Vos propres lignes (couleurs et placeholders marchent). |

**Vérification des mises à jour** — cherche une nouvelle version et prévient les admins (`ibeconomy.update.notify`). Rien n'est installé tout seul. `/ibe update` vérifie maintenant.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `update-check.enabled` | `true` | Activé/désactivé. |
| `update-check.notify-admins` | `true` | Prévenir les admins à la connexion. |
| `update-check.interval-seconds` | `3600` | Fréquence (au moins 60). |
| `update-check.source` | `auto` | `auto` — Spigot puis GitHub ; `spigot` ; `github`. |
| `update-check.github-fallback` | `true` | Utiliser GitHub si Spigot ne répond pas. |
| `update-check.spigot-resource-id` | `141083` | Page du plugin sur Spigot. |
| `metrics` | `true` | Statistiques anonymes [bStats](https://bstats.org) : serveurs, joueurs en ligne, versions, pays. Depuis 1.5.4 aussi : fonctions utilisées dans la semaine, ce qui est désactivé ou activé, langue, nombre de cartes et de devises, stockage, plugins voisins, total des joueurs, clans, hologrammes, marchands et opérations. Seulement des nombres et des noms de fonctions : ni IP, ni pseudos, ni noms du serveur, des cartes ou des devises, ni montants. Couper : `false` ici ou `enabled: false` dans `plugins/bStats/config.yml`. |

<a id="command-names"></a>
## Noms des commandes

`commands` renomme les commandes principales. Chacune a `enabled`, `name`, `aliases` ; `enabled: false` — la commande n'est pas enregistrée. Redémarrage nécessaire.

Fichiers: `economy/bank.yml`

| Commande | Nom par défaut | Alias par défaut |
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

`commands.override-other-plugins: true` — prendre ces noms même si CMI ou EssentialsX les ont enregistrés. Les autres fonctions ont `command` et `aliases` dans leur propre section.

<a id="seasons-maps-realty"></a>
## Saisons, argent entre cartes, boutique de régions

Fichiers: `economy/map-transfer.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `seasons.enabled` | `true` | Avant une remise à zéro de carte (`/ibe reset`), le top de la carte est sauvé comme saison ; `/halloffame <carte> [n]`. |
| `seasons.command` / `aliases` | `halloffame` / `[hof, seasons]` | Commande. |
| `seasons.keep-top` | `10` | Places sauvées. |
| `seasons.backup-before-wipe` | `true` | Sauvegarde complète des soldes avant chaque remise à zéro. |
| `map-transfer.enabled` | `true` | `/mapmoney <vers> <montant>` — déplacer son propre argent vers une autre carte, avec frais. |
| `map-transfer.command` / `aliases` | `mapmoney` / `[movemoney]` | Commande. |
| `map-transfer.currency` | `""` | Monnaie. |
| `map-transfer.no-return` | `true` | Après Anarchie → Survie, jamais Survie → Anarchie (pas d'aller-retour). |
| `map-transfer.once` | `false` | Chaque route une seule fois. |
| `map-transfer.min` | `100` | Montant minimum. |
| `map-transfer.daily-limit` | `0` | Par jour (`0` — sans limite). |
| `map-transfer.routes` | `[]` | Routes permises : `- {from: anarchy, to: survival, fee-percent: 30}` ; `*` — n'importe quelle carte. Pas de route — interdit. |

**Boutique de régions** (WorldGuard 7 requis). Créez une région (`/rg define house1`), puis `/realty add house1 sale 50000` ou `rent 5000 7`.

Fichiers: `land/realty.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `realty.enabled` | `true` | Activé/désactivé. |
| `realty.command` / `aliases` | `realty` / `[estate, houses]` | Commande. |
| `realty.currency` | `""` | Monnaie par défaut. |
| `realty.max-owned` | `3` | Régions par joueur (`0` — sans limite ; `ibeconomy.realty.unlimited`). |
| `realty.sell-back-percent` | `50` | `/realty sell` rend ce pourcentage. |
| `realty.warn-hours` | `24` | Rappel avant la fin de la location. |
| `realty.confirm-menu` | `true` | Confirmer les achats dans un menu. |
| `realty.label.enabled` | `true` | Panneaux « À vendre » sur les côtés des maisons. |
| `realty.label.new-houses` | `true` | Si les nouvelles maisons en reçoivent. |
| `realty.label.sides` | `[north, south, east, west]` | De quels côtés. |
| `realty.label.height` | `1.2` | Bas du panneau au-dessus du sol, en blocs. |
| `realty.label.template` | `house` | Modèle de `holograms-templates.yml`. |
| `realty.cleanup.command-days` | `180` | `/realty cleanup` sans jours. |
| `realty.cleanup.min-days` | `180` | Moins est refusé (six mois). |
| `realty.cleanup.refund-percent` | `75` | 1.4.4 : % du prix rendu au propriétaire quand une maison est reprise pour inactivité (`0` — rien). |
| `realty.cleanup.auto` | `false` | 1.4.4 : une fois par jour, reprendre les maisons des propriétaires absents depuis `auto-days` jours. |
| `realty.cleanup.auto-days` | `365` | Délai du nettoyage automatique (un an). [Fonctionnement](GUIDE.fr.md#realty-cleanup). |

<a id="earnings-and-mines"></a>
## Gains et mines

**Gains** — de l'argent pour les mobs et les minerais, versé une fois par minute.

Fichiers: `economy/earnings.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `earnings.enabled` | `true` | Activé/désactivé. |
| `earnings.currency` | `""` | Monnaie. |
| `earnings.maps` / `disabled-maps` | `[]` / `[survival]` | Où ça paie / où jamais. |
| `earnings.ores-only-in-mines` | `false` | Les minerais paient seulement dans les mines. |
| `earnings.action-bar` | `true` | Afficher « +montant ». |
| `earnings.vip-bonus-percent` | `0` | Bonus pour `ibeconomy.earn.vip`. |
| `earnings.chunk-kill-limit` | `30` | Mobs qui paient par chunk et par fenêtre : les fermes à mobs cessent de payer. `0` — sans limite. |
| `earnings.chunk-window-minutes` | `10` | La fenêtre. |
| `earnings.anti-abuse.no-spawner-mobs` | `true` | Mobs de spawners, d'œufs, d'élevage, golems et slimes divisés ne paient pas. |
| `earnings.anti-abuse.no-placed-blocks` | `true` | Les blocs posés par des joueurs ne paient pas. |
| `earnings.anti-abuse.no-silk-touch` | `true` | Toucher de soie ne paie pas. |
| `earnings.anti-abuse.hourly-cap` | `2000` | Gain maximum par heure (`0` — aucun plafond). |
| `earnings.mobs.<MOB>` | `ZOMBIE: 2`, `ENDERMAN: 5`... | Argent par mob. |
| `earnings.ores.<BLOC>` | `DIAMOND_ORE: 15`... | Argent par minerai. |

**Mines** — des zones qui se remplissent de minerai. Sélectionnez avec `/ibmine wand` (ou WorldEdit, ou `pos1`/`pos2`), puis `/ibmine create <nom> [blocs|copy]`.

Fichiers: `game/mines-settings.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `mines.enabled` | `true` | Activé/désactivé. |
| `mines.command` / `aliases` | `ibmine` / `[mine]` | Commande. |
| `mines.default-blocks` | `{STONE: 60, COAL_ORE: 20, IRON_ORE: 15, GOLD_ORE: 5, DIAMOND_ORE: 3}` | Mélange pour `/ibmine create <nom>` (bloc : poids). |
| `mines.wand-item` | `GOLDEN_AXE` | Hache de sélection. |
| `mines.auto-pickup` | `true` | Les objets tombés vont directement dans l'inventaire de celui qui casse ; ce qui ne rentre pas reste au sol, pour lui seul. |
| `mines.auto-pickup-exp` | `true` | L'expérience des minerais va aussi directement à lui. |
| `mines.open-in-regions` | `true` | Une nouvelle mine dans une autre région WorldGuard (hub, spawn) laisse casser des blocs seulement dans la mine |

Chaque mine dans `game/mines.yml` : `world`, `min`, `max`, `blocks`, `interval-minutes` (`0` — sans minuterie), `reset-percent` (remplir quand ce pourcentage est miné).

<a id="more-features"></a>
## Impôt sur le revenu, objectifs, parrainage, assurance, prêts entre joueurs, protection anti-multicomptes, codes promo, Bedrock

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `income-tax.enabled` | `false` | Un pourcentage des revenus va au trésor. |
| `income-tax.currency` | `""` | Monnaie. |
| `income-tax.percent` | `5` | Pourcentage. |
| `income-tax.min-income` | `0` | Les revenus plus petits ne sont pas taxés. |
| `income-tax.types` | `[EARN, SELL, SIGN_SELL]` | Revenus taxés : aussi `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, CASINO_WIN, HOUSE_WIN, INTEREST`. |
| `income-tax.disabled-maps` | `[]` | Pas d'impôt là. |
| `server-goals.enabled` | `true` | Les joueurs cotisent ensemble : `/goal give <objectif> <montant>` ; à l'objectif, vos commandes s'exécutent. |
| `server-goals.command` / `aliases` | `goal` / `[goals, crowdfund]` | Commande. |
| `server-goals.announce-from` | `1000` | Annoncer les contributions dès ce montant (`0` — jamais). |
| `server-goals.goals.<id>` | `{}` | `name`, `currency`, `target`, `commands`. Ou créez-les en jeu : `/goal create`. |
| `referrals.enabled` | `true` | Un nouveau tape `/referral <parrain>` ; les deux reçoivent une récompense après un temps de jeu. |
| `referrals.command` / `aliases` | `referral` / `[ref, invitedby]` | Commande. |
| `referrals.currency` | `""` | Monnaie. |
| `referrals.claim-within-minutes` | `60` | Le nouveau doit nommer son parrain dans ce temps de jeu. |
| `referrals.required-minutes` | `120` | Temps de jeu avant le paiement. |
| `referrals.reward-referrer` / `reward-invitee` | `500` / `250` | Récompenses. |
| `referrals.max-per-player` | `20` | Parrainages comptés par joueur. |
| `referrals.block-same-ip` | `true` | Impossible de parrainer son propre multicompte. |
| `referrals.commands` | `[]` | Commandes (`%player%` — le nouveau, `%inviter%`). |
| `insurance.enabled` | `true` | `/insurance buy <jours>` — assuré, on ne perd pas d'argent à la mort. |
| `insurance.command` / `aliases` | `insurance` / `[insure]` | Commande. |
| `insurance.currency` | `""` | Monnaie. |
| `insurance.price-per-day` | `100` | Prix. |
| `insurance.max-days` | `30` | Assurance la plus longue. |
| `insurance.cover-percent` | `100` | Part de la perte couverte. |
| `player-loans.enabled` | `true` | `/lend <joueur> <montant> <pourcentage> <jours>` — prêts entre joueurs. |
| `player-loans.command` / `aliases` | `lend` / `[p2ploan]` | Commande. |
| `player-loans.currency` | `""` | Monnaie. |
| `player-loans.max-active-per-borrower` | `3` | Prêts simultanés par emprunteur. |
| `player-loans.max-percent` / `max-days` | `30` / `14` | Limites d'une offre. |
| `player-loans.min-amount` / `max-amount` | `10` / `0` | Limites de montant (`0` — aucune). |
| `player-loans.overdue-blocks-transfers` | `true` | Les emprunteurs en retard ne peuvent pas envoyer d'argent avant de payer. |
| `alt-protection.enabled` | `true` | Vérifie les virements entre joueurs de la même IP. |
| `alt-protection.mode` | `notify` | `notify` — autoriser et prévenir les admins ; `block` — refuser. |
| `alt-protection.remember-ips` | `5` | Dernières IP mémorisées par joueur. |
| `alt-protection.checks` | `[pay, trade, lend, referral]` | Ce qui est vérifié. Non vérifié : `ibeconomy.alts.bypass`. |
| `promo-codes.enabled` | `true` | `/promo <code>`. |
| `promo-codes.command` / `aliases` | `promo` / `[promocode]` | Commande. |
| `promo-codes.codes.<CODE>` | `{}` | `amount`, `currency`, `uses` (`0` — illimité), `per-player`, `expires` (`AAAA-MM-JJ`), `permission`, `commands`. |
| `bedrock-menus.enabled` | `true` | Les joueurs Bedrock (Geyser + Floodgate) ont des formulaires au lieu des menus en coffre. |
| `bedrock-menus.max-buttons` | `54` | Boutons par formulaire. |

<a id="top-rewards"></a>
## Récompenses du top

Des prix pour les meilleurs joueurs d'une période, séparément sur chaque carte.

Fichiers: `holograms/top-rewards.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `top-rewards.enabled` | `true` | Activé/désactivé. |
| `top-rewards.command` / `aliases` | `toprewards` / `[topprizes]` | Commande. |
| `top-rewards.currency` | `""` | Monnaie. |
| `top-rewards.by` | `earned` | `earned` — qui a le plus gagné sur la période (les virements ne comptent pas) ; `balance` — qui a le plus à la fin. |
| `top-rewards.from-treasury` | `true` | Les prix sortent du trésor ; s'il manque, le prix diminue (`/treasury add`). `false` — argent nouveau. |
| `top-rewards.maps` / `skip-maps` | `[]` / `[hub]` | Quelles cartes (vide — toutes) / lesquelles ignorer. |
| `top-rewards.broadcast` / `discord` | `true` | Annoncer les gagnants. |
| `periods.<nom>.enabled` | `true` | Période activée/désactivée (`week`, `month` ou la vôtre). |
| `periods.<nom>.days` | `7` / `30` | Durée. |
| `periods.<nom>.rewards` | `[5000, 3000, 1000]` / `[15000, 9000, 3000]` | Prix pour la 1re, 2e, 3e... place. |
| `periods.<nom>.commands` | `[]` | Commandes par place : une liste par place, `%player%`, `%place%`. |

<a id="block-privates"></a>
## Protections par bloc

Un joueur pose un bloc de protection et une région WorldGuard apparaît autour (WorldGuard 7 requis). Chaque carte a ses réglages dans `maps`. Commandes : `/privat`, `/phome`.

Fichiers: `land/private-blocks.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `private-blocks.enabled` | `true` | Activé/désactivé. |
| `private-blocks.command` / `aliases` | `privat` / `[privates]` | Commande. |
| `private-blocks.home-command-enabled` | `true` | `/phome` activé/désactivé. |
| `private-blocks.home-command` / `home-aliases` | `phome` / `[privathome]` | Commande de téléportation. |
| `private-blocks.cleanup.command-days` | `180` | 1.4.4 : `/privat cleanup` sans jours. |
| `private-blocks.cleanup.auto` | `false` | 1.4.4 : une fois par jour, supprimer les protections des joueurs absents depuis `auto-days` jours. |
| `private-blocks.cleanup.auto-days` | `365` | Délai du nettoyage automatique (un an). [Fonctionnement](GUIDE.fr.md#privat-cleanup). |
| `maps.<carte>` | `anarchy`, `survival` | Une carte de protections, n'importe quel nom. Copiez un bloc pour en ajouter une. |

### Comment marchent `size` et `height`

Le bloc de protection est le centre. La région s'étend du même nombre de blocs de chaque côté :

- **Largeur et longueur** — `size`. Le bloc lui-même plus `(size − 1) / 2` blocs de chaque côté : `size: 5` fait 2 + 1 + 2 = 5 blocs. Prenez des tailles impaires (5, 7, 11...) pour que le bloc soit pile au milieu.
- **Hauteur** — `height` blocs **vers le bas** depuis le bloc, la couche du bloc lui-même et `height` blocs **vers le haut**. Hauteur totale = `height` + 1 + `height`.
- **Un cube** (anarchie) demande `height = (size − 1) / 2` :

| Type | `size` | `height` | Bas + bloc + haut | Région |
|---|---|---|---|---|
| fer | 5 | 2 | 2 + 1 + 2 = 5 | 5×5×5 |
| or | 7 | 3 | 3 + 1 + 3 = 7 | 7×7×7 |
| diamant | 11 | 5 | 5 + 1 + 5 = 11 | 11×11×11 |
| émeraude | 15 | 7 | 7 + 1 + 7 = 15 | 15×15×15 |
| netherite | 71 | 35 | 35 + 1 + 35 = 71 | 71×71×71 |

- **`height: 0`** — toute la hauteur du monde, de la bedrock au ciel (par défaut en survie). Une protection n'est jamais plus haute que le monde.
- Toute forme est possible : `size: 11, height: 10` fait 11×11 et 21 blocs de haut.
- Un nouveau `height` ou `size` ne vaut que pour les protections posées après le changement ; celles déjà posées gardent leur taille.
- 1.2.2 a transformé une fois en cubes les types d'anarchie avec `height: 0`. Ensuite les valeurs sont à vous.

Réglages dans chaque carte (valeur anarchie / valeur survie) :

Fichiers: `land/private-blocks.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `enabled` | `true` / `true` | Carte activée/désactivée. |
| `worlds` | `[anarchy]` / `[survival]` | Mondes de la carte, noms comme dans le dossier du serveur (nether et end sont des mondes à part). Ailleurs le bloc est normal. |
| `source` | `any` | `any` — tout bloc de ce type devient une protection (fabriqué, miné) ; `item` — seulement les blocs de `/privat give` ou `/privat shop`. |
| `sneak-places-normal-block` | `true` | Accroupi, on pose un bloc normal. |
| `limit` | `3` | Protections par joueur sur la carte. Plus : `ibeconomy.privat.limit.<n>` ou `ibeconomy.privat.unlimited`. |
| `max-members` | `10` | Joueurs par protection (`/privat add`). |
| `priority` | `10` | Priorité de la région. Donnez 10+ au spawn et au hub, les protections ne les chevaucheront jamais. |
| `allow-inside-lower-priority` | `true` | Une protection peut être dans de grandes zones de priorité plus basse ; ses règles y gagnent. |
| `currency` | `""` | Monnaie de la boutique, des réparations et du bouclier. |
| `flags` | `pvp: allow` / `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` | Flags WorldGuard de chaque nouvelle protection. N'importe quel flag (`use: deny`, `greeting: "texte"`). |
| `types.<type>.block` | `IRON_BLOCK`... | Bloc qui devient une protection. Ajoutez vos propres types. |
| `types.<type>.name` | `""` | Nom pour les joueurs (vide — `privat-type-<type>` de `lang/`). |
| `types.<type>.size` | `5 / 7 / 11 / 15 / 71` | Largeur et longueur. |
| `types.<type>.height` | anarchie `2 / 3 / 5 / 7 / 35`, survie `0` | `0` — toute la hauteur du monde. `N` — N blocs en haut et N en bas, voir plus haut. Nouvelle hauteur — seulement pour les nouvelles protections. |
| `types.<type>.durability` / `max-durability` | `1 / 3` ... `5 / 8` | Vies au départ / après améliorations. |
| `types.<type>.price` | `500 / 1500 / 5000 / 15000`, netherite `20` | Prix dans `/privat shop`. `0` — non vendu. Nouveau serveur : fer, or, diamant, émeraude. Après une mise à jour : `0`. |
| `shop.title / rows / frame / fill` | `"" / 3 / GRAY_STAINED_GLASS_PANE / ""` | Aspect de la fenêtre : titre, rangées (`0` : autant qu'il en faut), verre du cadre et du remplissage. Place d'un bloc : `types.<type>.slot`. |
| `private-blocks.choose.title / frame / fill` | `"" / GRAY_STAINED_GLASS_PANE / ""` | Fenêtre du choix de la carte au hub : titre (vide : l'habituel), verre du cadre et du remplissage. Le `shop.frame` des cartes ne la change pas. |
| `shop.group` | `""` | Les cartes avec le même mot sont sous un seul bouton au choix de la carte. Vide : automatique, `anarchy1`, `anarchy2` → anarchy. |
| `types.<type>.repair-price` / `upgrade-price` | `500 / 5000` ... | Réparation par point / amélioration par niveau. |
| `types.<type>.hidden` | — | `true` — le type est caché dès le départ. |
| `types.<type>.source` | `""`, netherite `item` | D'où vient le bloc : `any` — fabriqué aussi, `item` — seulement acheté ou donné ; vide — comme `source` de la carte. |
| `types.<type>.currency` | `""`, netherite `rubies` | Monnaie du prix dans `/privat shop` (`rubies` — rubis) ; vide — comme `currency` de la carte. |
| `damaged-by` | anarchie `[TNT, CREEPER, END_CRYSTAL, WITHER, ...]`, survie `[]` | Ce qui retire de la solidité. `[]` — protections permanentes : pas de cœurs, ni réparation ni amélioration dans le menu. |
| `damage-radius` | `4.0` | Les explosions plus proches retirent 1. À 0 le bloc disparaît et la protection est supprimée. |
| `damage-when-cancelled` | `true` | Retirer de la solidité même si un flag WorldGuard a annulé l'explosion. |
| `explosions-break-blocks` | `true` / `false` | La TNT casse les blocs dans la protection des autres (raids). |
| `raid.seconds` | `120` | Mode raid après un impact : pas de suppression, de réparation ni de bouclier. |
| `raid.notify` | `true` / `false` | Titre, son et message au propriétaire et aux membres. |
| `repair-delay-minutes` | `10` | Réparation seulement ce temps après la dernière explosion. |
| `shield.enabled` | `true` / `false` | Bouclier anti-raid payant : les explosions ne font rien. |
| `shield.currency / price-per-hour / max-hours / cooldown-hours / options` | `"" / 2000 / 12 / 24 / [1, 3, 6, 12]` | Monnaie, prix, bouclier le plus long, pause entre boucliers, choix du menu. |
| `hide.enabled` | `true` / `false` | Protection cachée : seuls les membres voient l'hologramme. |
| `hide.currency` / `price` | `rubies` / `100` | Son prix. |
| `effects.enabled` | `true` | Effets pour les membres dans leur protection. |
| `effects.minutes` | `60` | Durée d'un effet acheté. |
| `effects.list.<effet>` | `invisibility, resistance, haste, speed, regeneration, night_vision` | `price`, `currency` (`""` — argent, `rubies`), `level`, `types` (vide — tous les types), `icon`. |
| `enter-leave-message` | `chat` | Message en entrant ou en sortant de sa protection : `chat`, `actionbar`, `off`. |
| `hologram.enabled` | `true` | Hologramme au-dessus du bloc. |
| `hologram.lines` | `[type, owner, size, durability, shield, id]` / `[type, owner, size, id]` | Lignes : `type, owner, size, durability` (cœurs), `shield`, `id`. Solidité et bouclier n'apparaissent que là où la carte les a. Sans `lines` — automatique. |
| `hologram.height` | `1.3` | Hauteur au-dessus du bloc. |
| `hologram.view-range` | `0.5` | Distance de vue (`1.0` ≈ 64 blocs). |
| `hologram.owner-toggle` | `true` | `/privat holo off` — retirer ou remettre le texte au-dessus de votre bloc. |
| `border-seconds` | `5` | Bordure de particules après la pose. |
| `lightning-on-place` | `false` | Éclair inoffensif à la pose. |
| `sounds.create` / `raid` | `block.beacon.activate` / `entity.wither.spawn` | Sons. |
| `home.enabled` | `true` | `/phome [n]`. |
| `home.members` | `true` | Les membres peuvent aussi se téléporter. |
| `home.from-worlds` | `[]` | D'où (vide — de partout). |
| `home.warmup-seconds` | `5` | Rester immobile avant la téléportation (admins — tout de suite). |
| `home.cooldown-seconds` | `60` | Pause entre téléportations. |
| `shop.enabled` | `true` | `/privat shop` — acheter des blocs de protection. |
| `shop.worlds` | `[]` | Où elle s'ouvre aussi (par ex. le hub). |
| `shop.pay-map` | `""` | Argent de quelle carte (vide — la carte où se trouve le joueur). |

<a id="traders"></a>
## Marchands (PNJ)

Des marchands à vous sans autre plugin : `/ibtrader create <id> [modèle|mob]`. Les marchands et leurs articles sont enregistrés dans `shops/traders.yml` — chaque réglage d'article y est expliqué (`buy`, `sell`, `amount`, `stock`, `restock-minutes`, `daily-limit`, `permission`, `commands`, `price-drop-percent`...). Les modèles sont dans `shops/traders-templates.yml` : noms et sous-titres y sont des clés comme `{t:trader-preset-farmer}` et s'affichent dans la langue du serveur (`language`), donc changer de langue traduit les marchands. Depuis 1.3.1, un ancien `shops/traders.yml` est découpé tout seul au démarrage : les marchands placés restent, vos modèles et ceux modifiés passent dans `shops/traders-templates.yml`, une copie est gardée sous `shops/traders.yml.1.3.0.bak`.

Fichiers: `shops/traders-settings.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `traders.enabled` | `true` | Activé/désactivé. |
| `traders.command` / `aliases` | `ibtrader` / `[ibnpc, traders]` | Commande admin. |
| `traders.look-at-players` | `true` | Les nouveaux marchands se tournent vers le joueur le plus proche. |
| `traders.remote-permission` | `""` | **Depuis un menu — pour tous (1.5.4).** Tout joueur ouvre un marchand par un bouton de menu (`trader:ore-buyer`) sans aller au PNJ. Réservé aux grades ? Écrivez dans `shops/traders-settings.yml` : `traders.remote-permission: "ibeconomy.trader.remote"` (une boutique : `ibeconomy.trader.remote.ore-buyer`) et donnez-la au groupe. Clic gauche achète, clic droit vend. |
| `traders.animations` | `true` | Nom animé au-dessus de la tête. |
| `traders.name-animation` | `"shimmer,#FFD36E,#FFFFFF,bold"` | Animation du nom (`none` — fixe). |
| `traders.label-background` | `"#90101018"` | Fond du nom (`#AARRGGBB`, `none`). |
| `traders.label-template` | `trader` | 1.4.1 : le modèle d'hologramme de l'étiquette au-dessus des marchands (`holograms/holograms-templates.yml`) : lignes, largeur, fond, taille, cadre, lignes personnelles. Propre à un marchand : `/ibtrader set <id> label <modèle>`. `""` — l'étiquette simple (les deux réglages ci-dessus). |
| `traders.buy-to-treasury` | `true` | L'argent des achats va au trésor. |
| `traders.sell-from-treasury` | `false` | `true` — le trésor paie les rachats (pas d'argent — pas d'échange) ; `false` — argent neuf, comme `/sell`. |

Permissions : `ibeconomy.trader.admin` (OP) — `/ibtrader` ; `ibeconomy.trader.use` (tous) — commercer. Dans l'historique et les stats, les opérations sont `TRADER_BUY` / `TRADER_SELL`.

<a id="cases"></a>
## Coffres

Vos coffres sans autre plugin : `/ibcase create <id> <modèle>` transforme en coffre le bloc regardé. Les coffres placés sont enregistrés dans `cases/cases.yml` ; les modèles dans `cases/cases-templates.yml` : le contenu (`rewards` avec `weight`, `rarity`, `item`, `money`, `rank` + `time`, `key`, `totem`, `xp`, `commands`), le prix (`price`, `currency`), `key`, `free-every-hours`, `daily-limit`, `pity` et les sections `rarities`, `ranks` (groupes LuckPerms avec `weight`) et `totems` magiques. Les noms `{t:key}` suivent la `language` du serveur. Clés : `/ibcase givekey <joueur> <modèle> [nombre] [virtual|item]`.

Fichiers: `cases/cases-settings.yml`

| Réglage | Par défaut | Rôle |
|---|---|---|
| `cases.enabled` | `true` | Activer/désactiver. |
| `cases.disabled-maps` | `[hub]` | Cartes pour lesquelles les caisses ne marchent pas. Une caisse avec carte (`/ibcase create <id> <modèle> <carte>`) paie sur cette carte même au hub. |
| `cases.command` / `aliases` | `ibcase` / `[cases, crates]` | Commande. |
| `cases.animation` | `circle` | Sur un bloc : `circle` (par défaut) · `spin` · `beam` · `quad` · `roulette` · `wheel` · `blind` — voir le [guide](GUIDE.fr.md#case-animations). |
| `cases.menu-animation` | `roulette` | Sans bloc (hologramme, PNJ, `/ibe open`) : `roulette` (par défaut) · `wheel` · `blind` · `quad`. |
| `cases.lower-rank` | `reroll` | Un grade déjà possédé ou inférieur est tombé: `reroll` — un autre prix ; `compensate` — rendre la clé ou l'argent. |
| `cases.show-chances` | `true` | Pourcentages dans le menu. |
| `cases.broadcast` / `discord` | `true` / `true` | Annoncer les prix des raretés avec `broadcast: true` dans le chat / sur Discord. |
| `cases.command-open` | `false` | Les joueurs peuvent ouvrir le menu de tout coffre avec `/ibcase open <modèle>`. |
| `cases.hologram` / `animations` | `true` / `true` | Le texte au-dessus du bloc / son animation. |
| `cases.fireworks` | `true` | Feu d'artifice pour les prix épiques et légendaires. |
| `cases.name-animation` | `"gradient,#FFB347,#FF5E62,bold"` | Animation du nom (`none` — fixe). |
| `cases.label-background` | `"#90101018"` | Fond de l'hologramme (`#AARRGGBB`). |
| `cases.hologram-height` / `icon-height` / `view-distance` | `1.15` / `0.45` / `48` | Hauteurs au-dessus du bloc et distance d'affichage. |
| `cases.key-item` | `TRIPWIRE_HOOK` | Apparence d'une clé objet. |
| `cases.history-size` | `20` | Nombre de derniers prix gardés par `/ibcase history`. |
| `cases.above` | `none` | Au-dessus de la caisse : `none` (texte seul) · `key` · `preview` (lots tour à tour). |
| `cases.effect` / `effect-color` | `ring` / `""` | Particules autour d'une caisse : `helix` · `ring` · `vortex` · `beacon` · `sparkle` · `flame` · `none` ; couleur `#RRGGBB`. |

`animation`, `menu-animation` sont des valeurs par défaut ; `animation`, `effect`, `effect-color`, `above` et `hologram` se règlent pour chaque caisse dans `cases/cases-templates.yml` — la ligne de la caisse l'emporte.

**Lots propres à une carte (1.5.0) :** `maps` dans une caisse de `cases/cases-templates.yml`. `maps: {}` — lots communs partout. Le nom de la carte est un groupe de `world-groups`, son nom court ou un nom de monde ; un nom inconnu est signalé dans la console. Par commande : `/ibcase template map donate here copy|empty|reset` et `/ibcase addprize`. → [Une caisse, ses propres lots sur chaque carte (1.5.0)](GUIDE.fr.md#case-maps)

Permissions : `ibeconomy.case.admin` (OP) — créer des coffres, clés et totems ; `ibeconomy.case.use` (tous) — ouvrir. Opérations d'argent dans l'historique : `CASE_OPEN` / `CASE_WIN` / `CASE_REFUND`. Placeholders : `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` (+ `_<modèle>`), `%ibeco_cases_opened%`.

<a id="currency-files"></a>
## Fichiers de monnaies

Chaque fichier de `currencies/` est une monnaie ; le nom du fichier est son id (`dollars`, `rubies`). Copiez un fichier pour ajouter une monnaie.

| Réglage | Par défaut (dollars / rubies) | Ce qu'il fait |
|---|---|---|
| `primary` | `true` / `false` | La monnaie principale (Vault, boutiques, métiers). Exactement une. |
| `enabled` | `true` | Activé/désactivé. |
| `name` / `name-plural` | `Dollar / Dollars`, `Ruby / Rubies` | Noms. |
| `symbol` | `$` / `♦` | Symbole. |
| `format` | `{amount}{symbol}` / `{amount} {symbol}` | Apparence des montants. |
| `decimals` | `2` / `0` | Chiffres après la virgule. |
| `icon` | `GOLD_INGOT` / `EMERALD` | Objet dans les menus. |
| `per-world-group` | `true` / `false` | `true` — un solde propre sur chaque carte ; `false` — un seul pour le serveur. |
| `starting-balance` | `500` / `0` | Argent d'un nouveau joueur. |
| `starting-balance-per-group` | `{}` | Par carte : `hub_group: 0` (ou `/ibe startbalance`). |
| `max-balance` | `-1` | Maximum (`-1` — aucun). |
| `allow-negative` / `min-balance` | `false` / `0` | Dette permise et jusqu'où. |
| `pay.enabled` | `true` | Envoyable avec `/pay`. |
| `pay.tax-percent` | `0` | Taxe sur les virements. |
| `pay.minimum` | `1` | Plus petit virement. |
| `pay.cooldown-seconds` | `0` / `5` | Pause entre virements. |
| `protected-from-wipes` | `false` / `true` | Une remise à zéro demande `--force`. |
| `permission` | `""` | Qui peut la voir et l'utiliser (vide — tout le monde). |
| `command.name` / `aliases` | `""` / `rubies [ruby]` | Commande propre : `/rubies give|take|set`. |
| `show-in-top` | `true` | Affichée dans `/baltop`. |

<a id="casino"></a>
## Casino

Neuf jeux et le menu `/casino` — [comment ils marchent](GUIDE.fr.md#casino). Désactivé par défaut. `<jeu>` — `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`.

Fichiers: `game/casino.yml`

| Réglage | Défaut | Ce qu'il fait |
|---|---|---|
| `casino.enabled` | `true` | Activer/désactiver tout le casino (jeux d'argent). |
| `casino.command` / `aliases` | `casino` / `[]` | La commande du menu. |
| `casino.allow-extra-currencies` | `false` | On peut miser des rubis et autres monnaies (`false` — seulement la principale, quoi que dise `currency`). |
| `casino.daily-loss-limit` | `0` | Combien un joueur peut perdre par jour dans tous les jeux réunis ; `0` — sans limite. |
| `casino.broadcast-win` | `10000` | Annoncer dans le chat les gains supérieurs ; `0` — jamais. |
| `casino.block-alts` | `true` | Pas de jeu contre son propre double compte (même IP). |
| `casino.disabled-maps` | `[hub]` | Cartes pour lesquelles personne ne peut jouer, ex. `[hub]`. Un hologramme, bouton, PNJ ou machine avec une carte joue pour sa carte même au hub. |
| `casino.<jeu>.enabled` | `true` | Activer/désactiver un jeu. |
| `casino.<jeu>.command` / `aliases` | — | La commande du jeu (`/coinflip` `[cf]`, `/jackpot` `[jp]`, `/rps`, `/crash`, `/roulette`, `/mines`, `/tower`, `/slots`, `/blackjack` `[bj]`). |
| `casino.<jeu>.currency` | `""` | Monnaie ; `""` — la principale. |
| `casino.<jeu>.min` / `max` | `10` / `100000` · `50000` · `10000` | Limites de mise (jeux entre joueurs 100000, contre le serveur 50000, machines 10000). |
| `casino.<jeu>.daily-plays` | `10` · `0` | Parties par jour et par joueur : contre le serveur `10`, entre joueurs `0` ; `0` — sans limite. `ibeconomy.casino.unlimited` l'ignore. |
| `casino.<jeu>.quick-bets` | `[100, 1000, 5000, 10000]` | Boutons de mise dans les menus du jeu. |
| `casino.coinflip\|jackpot\|rps.fee-percent` | `5` | Taxe sur la cagnotte des joueurs pour le trésor, %. |
| `casino.coinflip.max-open` / `expire-minutes` | `3` / `10` | Paris ouverts par joueur sur le tableau · combien de temps ils attendent. |
| `casino.coinflip.expire-seconds` | `60` | Combien de temps attend un défi direct. |
| `casino.coinflip.broadcast-bet` | `10000` | Annoncer dans le chat les paris supérieurs ; `0` — jamais. |
| `casino.jackpot.duration-seconds` / `wait-minutes` / `max-players` | `60` / `5` / `20` | Durée de la manche après le deuxième joueur · remboursement si personne ne vient · joueurs par manche. |
| `casino.rps.expire-seconds` / `pick-seconds` | `60` / `20` | Combien de temps attend un défi · temps pour choisir. |
| `casino.crash\|mines\|tower.house-edge` | `10` | Avantage du serveur, %. |
| `casino.crash.betting-seconds` / `speed` / `max-multiplier` | `10` / `0.08` / `50` | Temps de mise · vitesse du multiplicateur · point le plus haut. |
| `casino.roulette.round-seconds` | `30` | Temps entre les tours. |
| `casino.roulette.payout-red` / `payout-black` / `payout-green` | `2` / `2` / `14` | Gains (× la mise) pour rouge, noir, vert. |
| `casino.mines.default-mines` | `3` | Mines si seul le montant est donné. |
| `casino.tower.default-mode` | `medium` | `easy` (4 dalles) · `medium` (3) · `hard` (2). |
| `casino.slots.play-by-command` | `false` | `/slots` ouvre les machines partout (sans machine). |
| `casino.slots.symbols` | 6 symboles | Symboles : `item`, `weight` (fréquence), `pay3` (trois identiques, × mise), `pay2` (une paire). Le menu affiche le % de retour. |

Aussi : `treasury.collect.casino` (`true`) — la taxe du jackpot et de PFC va au trésor (pour pile ou face `treasury.collect.coinflip`). Types dans l'historique : `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND`, `HOUSE_BET`, `HOUSE_WIN`. Les machines sont dans `casino-slots.yml`. Permissions : `ibeconomy.casino`, `ibeconomy.casino.<jeu>`, `ibeconomy.casino.admin`, `ibeconomy.casino.unlimited`.

<a id="auction"></a>
## Enchères et courrier

`/ah` et `/ibmail` — [comment ça marche](GUIDE.fr.md#auction). Chaque carte a ses propres enchères.

Fichiers: `shops/auction.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `auction.enabled` | `true` | Marche/arrêt. |
| `auction.command` / `aliases` | `ah` / `[auction]` | La commande des enchères. |
| `auction.mail-command` / `mail-aliases` | `mail` / `[parcels]` | La commande du courrier. |
| `auction.disabled-maps` | `[hub]` | Ici les enchères ne s'ouvrent pas ; le joueur voit où elles marchent. Le courrier marche partout. |
| `auction.currencies` | `[dollars]` | Monnaies de vente ; la première si aucune n'est donnée. |
| `auction.duration-hours` / `bid-duration-hours` | `48` / `24` | Durée d'un lot à prix fixe · d'une enchère. |
| `auction.bid-step-percent` | `5` | L'offre suivante est au moins de tant de % plus haute. |
| `auction.anti-snipe-seconds` | `60` | Une offre dans les dernières secondes prolonge de ce temps. |
| `auction.listing-fee-percent` | `0` | Frais de mise en vente et de changement de prix, % du prix, au trésor. |
| `auction.tax` | `default: 5`, VIP 4 … Ultra 1 | Taxe de vente % par permission ; la plus petite compte. Toute permission ou groupe. |
| `auction.limits` | `default: 5`, VIP 7 … Ultra 20 | Lots à la fois par permission ; la plus grande compte. |
| `auction.price-limits.<monnaie>.min` / `max` | `1` / `0` | Limites de prix ; `0` — sans limite. |
| `auction.blacklist` | bedrock, barrière, blocs de commande, générateur… | Ce qui ne se vend ni ne s'envoie. |
| `auction.parcels` | `true` | `/ibmail send`. |
| `auction.mail-own-command` | `ibmail` | notre courrier sous son propre nom : CMI et EssentialsX prennent souvent `/mail`, `/ibmail` est toujours à nous ; les messages du plugin l'utilisent. `""` — inutile (1.5.8) |
| `auction.announce` / `announce-from` | `false` / `1000` | Annoncer les nouveaux lots à partir de ce prix sur leur carte. |

Aussi : `treasury.collect.auction` (`true`) — taxe et frais vont au trésor de la carte. Lots et courrier sont dans `auction-data.yml`. Historique : `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`. Permissions : `ibeconomy.auction`, `ibeconomy.auction.admin`.

<a id="quests"></a>
## Quêtes

`/quests` — [comment ça marche](GUIDE.fr.md#quests).

Fichiers: `game/quests.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `quests.enabled` | `true` | Marche/arrêt. |
| `quests.command` / `aliases` | `quests` / `[tasks]` | La commande. |
| `quests.disabled-maps` | `[hub]` | Ici les quêtes ne comptent pas. |
| `quests.maps` | `[]` | Cartes avec leurs propres quêtes et progrès ; vide — toutes sauf `disabled-maps`. |
| `quests.currency` | `""` | Monnaie des récompenses ; `""` — la principale. |
| `quests.daily-count` / `weekly-count` | `3` / `2` | Quêtes par jour · par semaine. |
| `quests.pool.<id>.period` | `daily` | `daily` ou `weekly`. |
| `quests.pool.<id>.type` | — | `sell-money`, `sell-items`, `mine`, `kill`, `case-open`, `auction-sell`, `auction-buy`, `casino-play`, `casino-win`, `daily`; 1.5.7: `chop`, `auction-lot`, `helper`, `job-join`, `clan-join`, `privat-place`, `shop-buy`, `kit`, `menu`, `bank`, `pay`, `order`, `realty`, `map-visit`. |
| `quests.pool.<id>.filter` | `""` | Matériau, monstre, caisse ou jeu (une partie du nom suffit : `DIAMOND`). |
| `quests.pool.<id>.target` | — | Combien il en faut. |
| `quests.pool.<id>.name` / `icon` | — | Nom (`{t:clé}` marche) · icône. |
| `quests.pool.<id>.maps` | `[]` | Seulement ces cartes ; vide — toutes. |
| `quests.pool.<id>.reward` | — | `money`, `currency`, `xp` (pass de saison), `commands`. |

<a id="season-pass"></a>
## Pass de saison

`/pass` — [comment ça marche](GUIDE.fr.md#season-pass).

Fichiers: `game/pass.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `pass.enabled` | `true` | Marche/arrêt. |
| `pass.command` / `aliases` | `pass` / `[battlepass]` | La commande. |
| `pass.reset` | `monthly` | Nouvelle saison : `monthly`, `weekly`, `never`. |
| `pass.mode` | `per-map` | `per-map` — un pass par carte ; `server` — un pour le serveur, argent sur la carte choisie. |
| `pass.maps` / `disabled-maps` | `[]` / `[hub]` | Cartes avec un pass (per-map) ; vide — toutes sauf `disabled-maps`. |
| `pass.map-levels.<carte>` | `{}` | Niveaux et récompenses propres à une carte (sinon `levels`). |
| `pass.xp-per-level` | `100` | XP par niveau. |
| `pass.premium-permission` / `premium-name` | `group.vip` / `VIP` | Qui a la branche premium · son nom dans le menu. |
| `pass.levels.<n>.free` / `premium` | 10 niveaux | Une récompense : `money`, `currency`, `commands`, `text`, `icon`. |

<a id="economy-events"></a>
## Événements économiques

[Comment ça marche](GUIDE.fr.md#economy-events).

Fichiers: `economy/economy-events.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `economy-events.enabled` | `true` | Marche/arrêt de tous les événements. |
| `economy-events.announce` | `true` | Annoncer début et fin dans le chat. |
| `economy-events.click` | `chat` | `/events` et clic sur l'hologramme : `chat` — liste dans le chat, `menu` — menu. |
| `economy-events.command` / `aliases` | `events` / `[ecoevents]` | La commande de la liste des événements. |
| `economy-events.list.<id>.enabled` | `false` (exemples) | Marche/arrêt d'un événement. |
| `economy-events.list.<id>.name` | — | Nom (`{t:clé}` marche). |
| `economy-events.list.<id>.days` | `[]` | `MON`…`SUN` ; vide — chaque jour. |
| `economy-events.list.<id>.from` / `to` | `"00:00"` / `"23:59"` | Heure (du serveur) ; peut passer minuit. |
| `economy-events.list.<id>.earnings-multiplier` | `1` | Argent des monstres et du minerai ×N. |
| `economy-events.list.<id>.sell-multiplier` | `1` | Prix de `/sell` ×N. |
| `economy-events.list.<id>.quest-xp-multiplier` | `1` | XP du pass des quêtes ×N. |
| `economy-events.list.<id>.shop-discount` | `0` | Remise dans la boutique, %. |
| `economy-events.list.<id>.casino-edge-minus` | `0` | Baisser l'avantage du casino d'autant de %. |
| `economy-events.list.<id>.maps` | `[]` | Seulement ces cartes ; vide — toutes. |

<a id="main-menu"></a>
## Menu principal

[À quoi ça ressemble](GUIDE.fr.md#main-menu).

Fichiers: `interface/menu.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `menu.enabled` | `true` | Activer/désactiver. |
| `menu.command` / `aliases` | `ibmenu` / `[]` | Commande. |
| `menu.style` | `chest` | `auto` — une fenêtre de dialogue Minecraft sur serveur et client 1.21.6+, un coffre pour les autres ; `dialog` — toujours essayer la fenêtre ; `chest` — toujours un coffre (par défaut depuis 1.5.5, un coffre normal pour tous). |
| `menu.columns` | `2` | Boutons par ligne dans la fenêtre (1-4). |
| `menu.button-width` | `150` | Largeur des boutons dans la fenêtre. |
| `menu.hide-unavailable` | `true` | Masquer les boutons des fonctions désactivées. |
| `menu.home-button` | `true` | « Retour » en bas : à la fenêtre précédente ; `false` — pas de bouton |
| `menu.home-menu` | `hub` | Votre menu « principal » de `menus/` (fichier sans `.yml`) pour les cartes sans menu propre (`hand-item: true`). `hub` — le menu du hub (par défaut), `""` — le menu d'économie |
| `menu.one-world-preview` | `true` | Nouveau serveur avec un seul monde, cartes non réglées : les menus, boutiques, kits, stockage et forgeron des cartes Anarchie et Survie s'ouvrent pour voir, et le chat dit quoi régler. S'éteint tout seul quand votre monde est dans `maps` d'un menu de carte. `false` — ne jamais ouvrir |
| `menu.hub-world` / `menu.hub-use-command` | `hub` / `true` | Monde pour `[action] hub` s'il n'y a pas de commande `/hub` (casse ignorée). `hub-use-command: false` — toujours vers ce monde. 1.4.5. |
| `menu.windows` | `true` | 1.5.7 : `/termdeposit`, `/exchange`, `/loan`, `/lottery` et d'autres sans mots ouvrent une [fenêtre à boutons](GUIDE.fr.md#windows). `false` — réponse dans le chat comme avant. Les commandes avec des mots marchent toujours |
| `menu.dialog-screens` | `true` | Fenêtres aussi pour les fonctions (1.21.6+) : banque, dépôts, change, loterie, assurance, primes, comptes partagés, objectifs, récompense quotidienne, top. `false` — anciens coffres et chat. |
| `menu.clan-dialogs` | `true` | Clans : montants, nom, tag et description se saisissent dans une fenêtre (1.21.6+). `false` — dans le chat. Les menus du clan sont toujours des coffres. |
| `menu.extra-lines` | `[]` | Vos lignes sous le solde (couleurs `&`, PlaceholderAPI). |
| `menu.buttons.<id>.action` | l'id | Une action de clic comme le `click` des hologrammes : `bank`, `deposits`, `pay`, `history`, `shop`, `auction`, `quests`, `pass`, `casino:menu`, `top`, `daily`, `mail`, `realty`, `privat-shop`, `clan`, `exchange`, `bounty`, `lottery`, `trader:<id>`, `case:<modèle>`... |
| `menu.buttons.<id>.command` | — | Une commande joueur au lieu d'une action ; `{player}`, `{amount}`, `{text}` viennent de `inputs`. |
| `menu.buttons.<id>.inputs` | `[]` | Champs de la fenêtre (`player`, `amount`, `text`). Dans le coffre la commande va dans la ligne de chat. |
| `menu.buttons.<id>.icon` / `color` / `title` / `symbol` / `permission` | — | Objet du coffre, couleur du nom, nom personnalisé (vide — depuis lang), permission (sans permission — pas de bouton). `symbol` — un symbole avant le nom (`""` — aucun). |
| `menu.admin.enabled` / `permission` | `true` / `ibeconomy.menu.admin` | La section admin (`/ibmenu admin`). |
| `menu.admin.buttons.<id>` | players, give, take, set, history, treasury, holograms, traders, backup, update, reload | Mêmes champs que les boutons ; chacun a sa permission. |

<a id="custom-menus"></a>
## Menus personnalisés (1.4.5)

[À quoi ça ressemble](GUIDE.fr.md#custom-menus).

Fichiers: `interface/custom-menus.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `custom-menus.enabled` | `true` | Activer/désactiver. |
| `custom-menus.command / aliases` | `ibmenus / [cmenu]` | La commande : open, list, reload. |
| `custom-menus.folder` | `menus` | Dossier des menus dans plugins/IBEconomy. |
| `custom-menus.buy-sound / sell-sound` | `ENTITY_EXPERIENCE_ORB_PICKUP` | Son après achat / vente. |
| `custom-menus.dynamic-prices.enabled` | `false` | Prix flottants des articles shop:. |
| `custom-menus.dynamic-prices.step / change-percent` | `64 / 5` | Toutes les step unités achetées/vendues, le prix bouge de change-percent %. |
| `custom-menus.dynamic-prices.min-percent / max-percent` | `50 / 200` | Limites du prix en % du prix de base. |
| `custom-menus.dynamic-prices.recover-percent-per-hour` | `10` | Vitesse de retour au prix normal. |
| `custom-menus.dynamic-prices.per-map` | `true` | Un prix par carte. |

<a id="jobs"></a>
## Métiers (1.4.5)

[À quoi ça ressemble](GUIDE.fr.md#jobs).

Fichiers: `game/jobs.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `jobs.enabled / command / aliases` | `true / jobs / [job]` | Activer et la commande. |
| `jobs.currency` | `""` | Monnaie du salaire (vide — principale de la carte). |
| `jobs.max-jobs / max-jobs-permissions` | `1 / {ibeconomy.jobs.vip: 2}` | Métiers à la fois ; plus par permission. |
| `jobs.rejoin-cooldown-minutes / keep-level` | `30 / true` | Pause après démission ; niveau conservé. |
| `jobs.max-level / level-bonus-percent` | `50 / 5` | Niveau max ; +% de salaire par niveau. |
| `jobs.xp-base / xp-power / xp-per-money` | `100 / 1.5 / 1` | XP au niveau = xp-base × niveau^xp-power ; XP par 1 payé. |
| `jobs.action-bar / disabled-maps` | `true / [hub, lobby, spawn]` | Salaire au-dessus de la barre ; cartes sans salaire. |
| `jobs.anti-abuse.no-placed-blocks / no-spawner-mobs` | `true / true` | Pas de salaire pour blocs posés et monstres de générateur. |
| `jobs.list.<job>` | `woodcutter, miner, farmer, hunter, fisher, builder, terraformer, weaponsmith, enchanter` | name, description, icon, permission, break / harvest / kill / fish / place : {CLÉ: salaire}, level-commands : {N: [...]}. |

<a id="boosters"></a>
## Boosters (1.4.5)

[À quoi ça ressemble](GUIDE.fr.md#boosters).

Fichiers: `game/boosters.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `boosters.enabled / command / aliases` | `true / booster / [boosters, boost]` | Activer et la commande. |
| `boosters.applies-to` | `[earnings, sell, jobs]` | Ce qu'ils multiplient. |
| `boosters.stack` | `true` | Personnel × global ; false — le plus grand. |
| `boosters.to-treasury` | `true` | L'argent va au trésor. |
| `boosters.list.<id>` | `x1_5, x2, x2-rubies` | name, multiplier, minutes, price, currency (vide — principale ; rubies), global, icon, permission, enabled. |

<a id="top-statues"></a>
## Statues du top (1.4.5)

[À quoi ça ressemble](GUIDE.fr.md#top-statues).

Fichiers: `holograms/top-statues.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `top-statues.enabled / command / aliases` | `true / ibstatue / [ibstatues, topstatue]` | Activer et la commande. |
| `top-statues.style / armor / marker` | `stand / true / true` | stand ou head ; armure par place ; sans hitbox. |
| `top-statues.check-seconds` | `5` | Fréquence de vérification. |
| `top-statues.label-height / head-scale / background-alpha` | `2.35 / 1.6 / 64` | Hauteur de l'étiquette, taille de tête, fond. |
| `top-statues.podium-spacing / podium-heights` | `2.0 / [0, 0, 0]` | Distance entre statues du podium et hauteur. |
| `top-statues.colors / lines` | `1 &6, 2 &f, 3 &#CD7F32` | Couleurs et lignes ({color} {place} {name} {amount} {currency} {map}). |

Fichiers: `game/daily.yml` · `shops/traders-settings.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `daily.milestones` | `7: 1000, 14: 3000, 30: 50 rubies` | Jour de série → amount, currency, commands, broadcast (1.4.5). |
| `traders.floating-prices` | `true` | Prix flottants des marchands ; false — fixes (1.4.5). |
| `traders.shop-floor` | `true` | `true` : le marchand de pièces ne vend jamais moins cher que le `/shop` de la map où il se trouve |

<a id="menu-items"></a>
## Objets de menu (1.4.5)

[À quoi ça ressemble](GUIDE.fr.md#menu-items).

Fichiers: `interface/menu-items.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `menu-items.enabled` | `true` | Activer/désactiver. |
| `menu-items.give-on` | `[join, world-change, respawn]` | Quand les donner. |
| `menu-items.held-slot / delay-ticks` | `-1 / 4` | Case à sélectionner (-1 — non) ; délai. |
| `menu-items.protect / left-click / open-from-inventory` | `true / true / true` | Pas dans un coffre ; clic gauche ouvre aussi ; clic droit dans l'inventaire ouvre. |
| `menu-items.movable / hide-on-drop / hidden-until` | `true / true / world-change` | Se déplace dans son propre inventaire ; Q le cache, il revient à chaque entrée sur une carte (`join` — seulement à la prochaine connexion). |
| `menu-items.replace-old-items / disabled-gamemodes` | `true / [SPECTATOR]` | Remplacer les vieux objets ItemJoin ; modes sans objets. |
| `menu-items.items.<id>` | `hub, anarchy, survival, main` | worlds ("*" — les autres), except-worlds, slot, material, name, lore, glow, model-data, open (menu) ou action, permission. |

<a id="join-kits"></a>
## Kits : à la connexion, par commande et par clic (1.4.6–1.4.7)

[À quoi ça ressemble](GUIDE.fr.md#join-kits). Les kits eux-mêmes sont dans `plugins/IBEconomy/game/kits.yml` ; chaque option est décrite en tête du fichier.

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `join-kits.enabled` | `true` | Activer/désactiver. |
| `join-kits.on-world-change / delay-ticks` | `true / 20` | Vérifier aussi au changement de monde ; délai après la connexion. |
| `join-kits.to-treasury` | `true` | L'argent des kits payants va au trésor. |

<a id="promotions"></a>
## Promotions de la boutique et prix de /sell

Fichiers: `shops/sell.yml`

| Réglage | Par défaut | Ce que ça fait |
|---|---|---|
| `sell.floating.per-map` | `true` | Chaque carte a son propre prix flottant de `/sell` : le blé vendu sur Anarchie ne baisse que sur Anarchie. `false` — un prix pour toutes les cartes. |
| `shops/shop.yml`: `sale: {percent, until}` | — | Une remise sur un article jusqu'à une date (`"2026-12-31 23:59"`, vide — sans fin) ; l'ancien prix est barré. |
| `shops/shop.yml`: `stock` | — | Combien de pièces tout le serveur peut acheter ; la description montre le reste, puis « Épuisé ». |
| `shops/shop.yml`: `daily-deal: {percent}` | — | Un article de la boutique par jour (le même pour tous) est l'article du jour avec cette remise. |

Les remises ne s'additionnent pas : la plus grande compte, entre la promotion, l'article du jour, la remise de rang et celle de l'[événement](#economy-events). [À quoi ça ressemble](GUIDE.fr.md#donation-shop).

**Mise à jour depuis 1.3.x.** `config-version` vaut maintenant `12` (1.4.0). Au premier démarrage, les sections `auction`, `quests`, `pass`, `economy-events`, `sell.floating.per-map` et `treasury.collect.auction` sont ajoutées à `config.yml` avec leurs commentaires ; vos valeurs ne sont pas touchées. Les nouveaux modèles d'hologrammes (`auction`, `quests`, `pass`, `eco-event`, `auction-top`, `quests-top`) et de marchands sont ajoutés à `holograms/holograms-templates.yml` et `shops/traders-templates.yml` au démarrage et à `/ibe reload`. Pour la nouvelle version d'un modèle que vous avez déjà, supprimez-le du fichier puis faites `/ibe reload`. **Depuis 1.4.1** (`config-version: 13`) le premier démarrage répare aussi les fichiers une fois : `config.yml`, `shops/shop.yml`, `holograms/holograms-templates.yml`, `shops/traders-templates.yml` et `cases/cases-templates.yml` reçoivent l'ordre et les commentaires d'une installation neuve, chaque réglage manquant est ajouté (vos propres listes — cartes, quêtes, niveaux, événements, échelles de rangs, boutiques — ne sont pas touchées), les valeurs vides là où `false` devrait être redeviennent `false`, l'ancienne section `coinflip:` est retirée. Vos valeurs sont gardées ; une copie de chaque fichier modifié est enregistrée en `*.before-1.4.1`.

<a id="v150"></a>
## Nouveau en 1.5.0 : commandes d'achat, bourse, boutiques, coffre vendeur, commandes payantes, votes

[Assistant de configuration](GUIDE.fr.md#setup-wizard) · [Éditeur en jeu](GUIDE.fr.md#editor) · [Commandes d'achat](GUIDE.fr.md#orders) · [Bourse et historique des prix](GUIDE.fr.md#market) · [Boutiques : vitrine et recherche](GUIDE.fr.md#player-shops) · [Coffre vendeur et bâton](GUIDE.fr.md#sell-chests) · [Commandes payantes](GUIDE.fr.md#command-costs) · [Récompenses de vote](GUIDE.fr.md#votes) · [Auto-équilibrage](GUIDE.fr.md#auto-balance) · [Détection de dupes](GUIDE.fr.md#dupe-watch)

Fichiers: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Actif ou non, la commande et ses alias. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Monnaies des commandes d'achat ; cartes sans commandes. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Heures avant fermeture et retour de l'argent ; maximum d'objets par commande. |
| `orders.tax / limits` | `5 / 5` | Taxe du vendeur en % et nombre de commandes à la fois : échelles de permissions. |
| `orders.announce / blacklist` | `false / []` | Annoncer les nouvelles commandes sur la carte ; objets interdits. |
| `auction.price-history.enabled / days` | `true / 30` | Historique des prix dans `/ah` ; nombre de jours conservés. |
| `market.sell-price-multiplier` | `1.65` | Prix de base des articles `auto` = prix `/sell` × ce nombre. Sous 1.5, des joueurs pourraient revendre avec profit. |
| `market.shop-floor` | `true` | `true` : un objet au prix fixé dans le `/shop` de la map n'est jamais vendu moins cher au marché |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Écart possible par rapport à la base ; différence entre achat et vente. |
| `market.step / move-percent` | `256 / 5` | Combien de pièces déplacent le prix, et de combien de %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Vitesse de retour à la base ; mouvement aléatoire par heure. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Gains par jour et par joueur à la bourse (échelle de permissions, 0 — sans limite) ; maximum de pièces par échange. |
| `market.per-map / disabled-maps` | `true / [hub]` | Prix propres à chaque carte ; cartes sans bourse. |
| `shops/exchange-market.yml`: `goods` | `auto` | Articles : `auto`, un nombre ou `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Vitrine au-dessus du coffre : active, étiquette de prix, cacher les vides, hauteur, taille, distance. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Téléportation depuis `/findshop` (permission aussi requise) ; délai. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Coordonnées dans `/findshop` ; la commande de vos boutiques. |
| `player-shops.server-signs` | `true` | Afficher dans `/findshop` les panneaux `[Buy]` / `[Sell]` du serveur, marqués « Boutique du serveur ». |
| `sell-chests.daily-limit` | `10000` | Limite stricte par jour, commune à tous les coffres et au bâton d'un joueur. « Illimité » n'existe pas. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Fréquence de vente du coffre, % du prix `/sell`, coffres par joueur, prix de `/sellchest buy` (0 — pas en vente). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Objet du bâton, utilisations (0 — illimité), % du prix `/sell`, prix de `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Où le bâton marche dans les zones protégées : `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Si les boosters et événements augmentent ce revenu (la limite reste). |
| `command-costs.commands.<command>` | `0` | Prix d'une commande : `0` — gratuit, `50`, `"5 rubies"` ; `"kit vip"` — seulement avec cet argument. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | À partir de quel prix demander de répéter (0 — jamais) ; annoncer le débit ; argent au trésor. |
| `votes.money / currency / commands` | `250 / "" / []` | Argent et commandes console pour chaque vote. |
| `votes.streak / party` | `3, 7 / 50` | Cadeaux pour les jours d'affilée ; objectif commun pour tous les connectés. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Sites de `/vote` ; carte pour les dollars du hub ; votes gardés pour un joueur hors ligne. |
| `auto-balance.enabled / report-only` | `false / false` | Coupé par défaut ; `report-only: true` — seulement un rapport, rien ne change. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Objectif de croissance en % par jour ; tolérance ; plus grand pas par jour ; bornes du changement. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Ce qui change ; sur combien de jours mesurer ; heure du contrôle. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Combien de pièces « de nulle part » déclenchent une alerte ; fréquence du contrôle. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Geler l'argent du joueur en cas d'alerte ; numéros cachés sur les objets de valeur non empilables. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Le salaire des métiers et le coffre vendeur sont désormais taxés (ajoutés seuls à votre liste). |

<a id="v151"></a>
## Nouveau en 1.5.1 : succès, collections, contrats, enchères en direct, cadeaux, wipe

[Succès](GUIDE.fr.md#achievements) · [Collections](GUIDE.fr.md#collections) · [Contrats du serveur](GUIDE.fr.md#contracts) · [Enchères en direct](GUIDE.fr.md#live-auction) · [Mes stats](GUIDE.fr.md#my-stats) · [Cadeaux de la boutique de dons](GUIDE.fr.md#gifts) · [Caisses à la souris](GUIDE.fr.md#case-editor) · [Vérifier les réglages](GUIDE.fr.md#doctor) · [Boutiques de ShopGUI+ et EconomyShopGUI](GUIDE.fr.md#shop-import) · [Gestion depuis le site et rapport Discord](GUIDE.fr.md#web-manage) · [Wipe d'argent planifié](GUIDE.fr.md#wipe-schedule) · [Fichiers en dossiers, hologrammes, placeholders](GUIDE.fr.md#v151-files)

Fichiers: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml` · `game/contracts-settings.yml` · `admin/web-panel.yml` · `admin/wipe-schedule.yml` · `shops/donation-market.yml` · `holograms/player-tops.yml` · `holograms/top-rewards.yml` · `shops/traders-settings.yml`

| Réglage | Par défaut | Ce qu'il fait |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Actif ou non, la commande et ses alias. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Monnaies des commandes d'achat ; cartes sans commandes. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Heures avant fermeture et retour de l'argent ; maximum d'objets par commande. |
| `orders.tax / limits` | `5 / 5` | Taxe du vendeur en % et nombre de commandes à la fois : échelles de permissions. |
| `orders.announce / blacklist` | `false / []` | Annoncer les nouvelles commandes sur la carte ; objets interdits. |
| `auction.price-history.enabled / days` | `true / 30` | Historique des prix dans `/ah` ; nombre de jours conservés. |
| `market.sell-price-multiplier` | `1.65` | Prix de base des articles `auto` = prix `/sell` × ce nombre. Sous 1.5, des joueurs pourraient revendre avec profit. |
| `market.shop-floor` | `true` | `true` : un objet au prix fixé dans le `/shop` de la map n'est jamais vendu moins cher au marché |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Écart possible par rapport à la base ; différence entre achat et vente. |
| `market.step / move-percent` | `256 / 5` | Combien de pièces déplacent le prix, et de combien de %. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Vitesse de retour à la base ; mouvement aléatoire par heure. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Gains par jour et par joueur à la bourse (échelle de permissions, 0 — sans limite) ; maximum de pièces par échange. |
| `market.per-map / disabled-maps` | `true / [hub]` | Prix propres à chaque carte ; cartes sans bourse. |
| `shops/exchange-market.yml`: `goods` | `auto` | Articles : `auto`, un nombre ou `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Vitrine au-dessus du coffre : active, étiquette de prix, cacher les vides, hauteur, taille, distance. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | Téléportation depuis `/findshop` (permission aussi requise) ; délai. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | Coordonnées dans `/findshop` ; la commande de vos boutiques. |
| `player-shops.server-signs` | `true` | Afficher dans `/findshop` les panneaux `[Buy]` / `[Sell]` du serveur, marqués « Boutique du serveur ». |
| `sell-chests.daily-limit` | `10000` | Limite stricte par jour, commune à tous les coffres et au bâton d'un joueur. « Illimité » n'existe pas. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Fréquence de vente du coffre, % du prix `/sell`, coffres par joueur, prix de `/sellchest buy` (0 — pas en vente). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Objet du bâton, utilisations (0 — illimité), % du prix `/sell`, prix de `/sellwand buy`. |
| `sell-chests.wand.claims` | `owner` | Où le bâton marche dans les zones protégées : `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Si les boosters et événements augmentent ce revenu (la limite reste). |
| `command-costs.commands.<command>` | `0` | Prix d'une commande : `0` — gratuit, `50`, `"5 rubies"` ; `"kit vip"` — seulement avec cet argument. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | À partir de quel prix demander de répéter (0 — jamais) ; annoncer le débit ; argent au trésor. |
| `votes.money / currency / commands` | `250 / "" / []` | Argent et commandes console pour chaque vote. |
| `votes.streak / party` | `3, 7 / 50` | Cadeaux pour les jours d'affilée ; objectif commun pour tous les connectés. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | Sites de `/vote` ; carte pour les dollars du hub ; votes gardés pour un joueur hors ligne. |
| `auto-balance.enabled / report-only` | `false / false` | Coupé par défaut ; `report-only: true` — seulement un rapport, rien ne change. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Objectif de croissance en % par jour ; tolérance ; plus grand pas par jour ; bornes du changement. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Ce qui change ; sur combien de jours mesurer ; heure du contrôle. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | Combien de pièces « de nulle part » déclenchent une alerte ; fréquence du contrôle. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Geler l'argent du joueur en cas d'alerte ; numéros cachés sur les objets de valeur non empilables. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Le salaire des métiers et le coffre vendeur sont désormais taxés (ajoutés seuls à votre liste). |
| `achievements.enabled / command / aliases / disabled-maps` | `true / achievements / [ach] / [hub]` | Oui/non, commande, alias, cartes où rien ne compte. Liste : `game/achievements.yml`. |
| `achievements.broadcast / reset-on-wipe` | `true / false` | Annoncer un succès aux joueurs de la carte ; repartir de zéro après le wipe d'argent. |
| `collections.*` | `[hub]` | Pareil pour les collections. Liste : `game/collections.yml`. |
| `contracts.enabled / command / disabled-maps / max-active` | `true / contracts / [hub] / 3` | Oui/non, commande, cartes sans contrats, combien à la fois par carte. |
| `contracts.auto.enabled / pause-minutes / min-players` | `true / 60 / 1` | Lancer des modèles au hasard ; pause entre contrats ; joueurs requis sur la carte. |
| `contracts.auto-reward-multiplier` | `1.5` | Récompense `auto` = prix `/sell` × quantité × ce nombre. |
| `contracts.pay-partial / bonus-min-percent` | `true / 5` | Payer la part remise si le temps est écoulé ; à partir de quel %, objets et commandes sont donnés. |
| `contracts.max-share-percent / announce / warn-minutes` | `100 / true / 60` | Part maximale d'un joueur, % ; messages dans le chat ; rappel avant la fin. |
| `auction.live.enabled / command / aliases` | `true / bid / [liveauction]` | Oui/non, commande pour enchérir, alias. |
| `auction.live.maps / disabled-maps / currency` | `[] / [hub] / ""` | Où les enchères en direct peuvent avoir lieu ; monnaie (vide — principale). |
| `auction.live.every-minutes / min-players / duration-seconds` | `60 / 2 / 120` | Fréquence ; joueurs requis ; durée. |
| `auction.live.step-percent / extend-seconds / announce-everywhere` | `5 / 10 / true` | Pas d'enchère ; prolongation par une offre tardive ; prévenir les autres cartes. |
| `auction.live.bids-from-hub` | `true` | La fenêtre s'ouvre avec `/bid` ou un clic sur l'hologramme : boutons d'enchère (minimum, +10%, +25%, +50%) et montant libre. Aussi depuis le hub (`auction.live.bids-from-hub`) : l'argent vient de la carte de l'enchère, le prix est remis dès que le gagnant entre sur cette carte. |
| `my-stats.enabled / command / aliases` | `true / mystats / [moneystats]` | Oui/non, commande, alias. |
| `donation-shop.gifts.enabled / not-for-gift` | `true / []` | Cadeaux dans la boutique ; ids non offrables. |
| `web-panel.manage.enabled` | `false` | Modifications par le panneau web. Désactivé par défaut. |
| `web-panel.manage.money / prices / features / max-amount` | `true / true / true / 1000000` | Ce qui est modifiable depuis le site ; maximum par opération (0 — sans limite). |
| `daily-report.enabled / at / currencies / top` | `false / 21:00 / [] / 3` | Rapport Discord : désactivé, heure, monnaies (vide — toutes), combien de riches. |
| `wipe-schedule.enabled / when / maps` | `false / monthly 1 18:00 / [anarchy]` | Désactivé ; date : `monthly 1 18:00`, `weekly friday 18:00`, `once 2027-01-15 18:00` ; cartes. |
| `wipe-schedule.currency / amount / warn-minutes` | `"" / 0 / [1440, 60, 10, 1]` | Monnaie (vide — principale) ; ce que chacun garde ; avertissements, minutes avant. |
| `wipe-schedule.rewards` | `1, 2, 3` | Prix par place : `money`, `currency`, `items`, `commands`, `text`. |
| `auction.group-items` · `donation-market.group-items` | `true` | Chaque objet une fois avec la fenêtre de ses offres (`true`) ou tous les lots mélangés (`false`). [→](GUIDE.fr.md#donation-market) |
| `donation-market.enabled / command / aliases / disabled-maps / currencies / duration-hours / listing-fee-percent / tax / limits / price-limits / announce / announce-from` | `true / dmarket / [rubymarket] / [hub, survival] / [rubies] / 72 / 0 / 5 / 5 / 1–∞ / false / 100` | Marché de dons : oui/non, commande, monnaies, cartes fermées, durée, frais, taxe et limites par permission, bornes de prix, annonces. [→](GUIDE.fr.md#donation-market) |
| `player-tops.enabled / command / aliases / online-command / online-aliases / disabled-maps / size / same-victim-minutes / count-same-ip / afk-minutes` | `true / topkills / [killtop] / toponline / [playtop] / [hub] / 10 / 30 / false / 5` | Top kills et temps de jeu : oui/non, commandes, cartes non comptées, places dans le chat, minutes pour la même victime, compter la même IP, minutes AFK. [→](GUIDE.fr.md#player-tops) |
| `top-rewards.activity.enabled / skip-maps / min-kills / min-minutes / broadcast / discord` · `day`, `week`, `wipe`: `enabled / currency / from-treasury / kills / online / commands` | `true / [] / 1 / 30 / true / true` | Prix de ces classements : oui/non, minimum de kills et de minutes, et par période la monnaie, trésor ou non, prix des places 1, 2, 3. [→](GUIDE.fr.md#activity-rewards) |
| `traders.hologram` | `true` | Étiquettes de tous les marchands : `true` — celle de chacun, `name` — noms seulement, `none` — rien. [→](GUIDE.fr.md#labels) |
| `quick-edit.enabled` | `true` | Maj+clic droit sur un hologramme, villageois, statue ou caisse ouvre sa fiche dans l'éditeur (OP ou `ibeconomy.quickedit`) |
| `progress-bar.full / empty / full-color / empty-color / length / percent` | `▰ / ▱ / &a / &8 / 10 / true` | Barre de progression : symboles, couleurs, longueur, pourcentage. [→](GUIDE.fr.md#progress-bar) |
| `seasons.clear-frozen` | `true` | Avant tout wipe, rendre l'argent des commandes, offres, dépôts et primes, annuler les anciens chèques. |

<!-- 1.5.4 -->
<a id="v154"></a>
## Nouveautés 1.5.4 : réglages dans des fichiers séparés

Chaque fichier commence par une explication et des exemples en anglais et en russe. Dans chacun : `enabled` — activé ou non, `command` et `aliases` — noms de commandes, `maps` — [où cela marche](GUIDE.fr.md#v154-maps).

| | Réglage | Par défaut | Effet |
|---|---|---|---|
| `config.yml` | `server-site / site-show` | `""` / `menus, zone-board: true` | adresse du site ; où l'afficher |
| `game/jobs.yml` | `jobs.anti-abuse.no-rebuild` | `true` | bâtisseur : un emplacement paie une fois ; un bloc cassé annule le suivant |
| `config.yml` | `join-kits.window` | `true` | `/ibkit` ouvre la fenêtre |
| `shops/server-shops.yml` | `guard` | `1.4` | prix d'achat jamais sous le prix de vente × ce nombre |
| `shops/server-shops.yml` | `shops.<shop>.markup` | `5` | combien de fois acheter est plus cher |
| `game/big-tools.yml` | `work-in-mines / sneak-breaks-one / harder-by` | `false / true / 1.5` | 3×3 dans les mines ; Maj casse un bloc ; dureté maximale du voisin |
| `game/ranks.yml` | `salary.enabled / every-minutes` | `true / 30` | salaire : actif, toutes les combien de minutes de jeu |
| `game/ranks.yml` | `prefix.min-length / max-length / format` | `2 / 12` | longueur et aspect du préfixe |
| `game/ranks.yml` | `words.bad / allowed / reserved` |  | gros mots, exceptions, mots réservés |
| `game/zones.yml` | `daily-limit` | `30000` | paie quotidienne de la mine et de la scierie |
| `game/zones.yml` | `forest.hits / hit-delay-ms / tree-rest-seconds` | `5 / 250 / 0` | coups par arbre, pause minimale, repos de l'arbre en secondes |
| `game/zones.yml` | `forest.pay` | `3 … 5` | paie selon l'essence |
| `game/zones.yml` | `forest.bonus · mine.bonus` | `12, 25 · 250, 40` | prime : tous les combien d'arbres (blocs), combien |
| `game/zones.yml` | `board.mode` | `own` | qui dessine le panneau : `own`, `placeholders`, `off` |
| `shops/buyer.yml` | `upgrades.owner / max-level / percent-per-level / price / price-factor` | `player / 10 / 3 / 2500 / 1.7` | améliorations : à qui, niveaux, % par niveau, premier prix, hausse |
| `shops/buyer.yml` | `auto-sell.maps / every-seconds / hotbar` | `[survival, survival1] / 15 / false` | vente automatique : cartes, fréquence, barre rapide aussi |
| `shops/storage.yml` | `pages / gift-pages / clear-on-wipe` | `6 / … / false` | prix de chaque page ; pages offertes ; vider au wipe |
| `shops/storage.yml` | `disabled-maps` | `[hub, lobby, spawn, anarchy]` | cartes où c'est coupé |
| `game/quest-npcs.yml · shops/smith.yml · shops/drinks.yml · shops/announce.yml` | `disabled-maps` | `[hub, lobby, spawn]` | cartes où c'est coupé |
| `shops/smith.yml` | `repair.prices / percent-per-enchant-level` | `40 … 5000 / 5` | prix d'une réparation complète par matériau ; supplément par niveau, % |
| `shops/smith.yml` | `enchant.prices / max-level / disabled` | `900 … / {} / curses` | prix du niveau 1 ; plafond ; non vendus |
| `shops/drinks.yml` | `sections.drinks / sections.vapes` | `true / false` | boissons et vapes ; vapes désactivées |
| `shops/announce.yml` | `price / cooldown-minutes / pause-seconds / links` | `1500 / 10 / 60 / false` | prix, minutes par joueur, secondes entre deux, liens |
| `game/tops.yml` | `kinds / skip-maps` | `[money, earned, kills, arena, online, clans] / [hub, lobby, spawn]` | onglets ; cartes masquées |
| `game/win-screen.yml` | `places` |  | `case`, `casino`, `lottery`, `buyer`, `daily`, `achievement`, `top` : chaque cas à part |
| `game/quest-npcs.yml` | `tasks-per-day / pay-factor / percent-per-level / levels` | `4 / 1.6 / 10 / [0, 10, 30, 70, 140]` | demandes par jour, paie = prix `/sell` × ceci, bonus par niveau, %, confiance par niveau |
| `game/newbie-path.yml` | `enabled / command / hub-hint / join-delay-seconds / remind-minutes / allow-skip` | `true / path / true / 8 / 10 / true` | Le parcours du débutant : activé, commande, conseil dans le hub, secondes après l'arrivée, fréquence des rappels, si l'on peut passer des étapes. [→](GUIDE.fr.md#newbie-path) |
| `game/newbie-path.yml` | `paths.<map>` |  | Parcours d'une carte : cartes, étapes (`type`, `target`, `filter`, `name`, `hint`, `icon`, `open`, `reward`) et le grand prix `finish` |
| `game/item-transfer.yml` | `enabled / command / aliases` | `true / moveitems / [itemmove]` | Transférer des objets entre Anarchies (1.5.8). [→](GUIDE.fr.md#item-transfer) |
| `game/item-transfer.yml` | `price / currency` | `50 / ""` | prix d'un transfert pour les cartes sans prix à elles; vide — la monnaie de don (rubis) ; ou le nom d'une autre, par exemple `dollars` |
| `game/item-transfer.yml` | `per-day` | `3` | combien de transferts par jour a un joueur, 0 — sans limite |
| `game/item-transfer.yml` | `new-map-days` | `0` | une nouvelle Anarchie est fermée aux transferts tant de jours après son ouverture, pour que les riches ne la prennent pas. 0 — ouverte tout de suite |
| `game/item-transfer.yml` | `combat-seconds / slots` | `15 / 45` | après un combat avec un joueur, pas de transfert pendant tant de secondes; combien de piles tiennent dans un transfert, 1–45 |
| `game/item-transfer.yml` | `money.enabled / fee-percent / max` | `true / 0 / 0` | le bouton « Emporter de l'argent »; frais sur l'argent, %; pas plus que cela par transfert, 0 — sans limite |
| `game/item-transfer.yml` | `blocked` | `*SHULKER_BOX, *CHEST, BARREL, *BUNDLE` | ce qui ne se transfère pas ; `*` — n'importe quelles lettres : `"*SHULKER_BOX"` |
| `game/item-transfer.yml` | `private-blocks` | `false` | `true` — les blocs de protection se transfèrent. Au départ non : sur la nouvelle carte, on les fabrique ou les achète à nouveau. Les blocs ordinaires de fer, d'or et de diamant n'en sont pas et se transfèrent |
| `game/item-transfer.yml` | `maps.<map>` | `{}` | `price`, `enabled`, `name`, `icon`, `opened` |
| `pvp/arenas.yml` | `enabled / command / maps` | `true / arena / []` | Arènes PvP; `maps` — Où ça marche (1.6.0). [→](GUIDE.fr.md#pvp-arena) |
| `pvp/arenas.yml` | `arenas.<id>.reward` | `money: 100` | récompense par victoire : argent, autre monnaie, objets, commandes |
| `pvp/arenas.yml` | `arenas.<id>.entry / points` | `random / []` | Où l'on apparaît: à un endroit au hasard ou aux points que vous avez marqués |
| `pvp/arenas.yml` | `arenas.<id>.protect-seconds` | `5` | Protection à l'entrée, secondes: combien de secondes un nouvel arrivant ne peut être frappé ; 0 — pas de protection |
| `pvp/arenas.yml` | `arenas.<id>.keep-items / keep-levels` | `false / true` | Objets gardés à la mort · Niveaux gardés à la mort: `keep-items` : coupé, les objets vont à celui qui a tué ; activé, ils restent toujours ; `keep-levels` : pareil pour les niveaux |
| `pvp/arenas.yml` | `arenas.<id>.entry-price` | `0` | Prix d'entrée: 0 — gratuit ; l'argent va au trésor |
| `pvp/arenas.yml` | `arenas.<id>.allow` | `[pearl, golden-apple, …]` | Ce qui est permis: perles, pommes, potions, boissons, totems, boucliers, arcs, cristaux, tridents, masses, cannes à pêche. Le fruit de chorus, les élytres et le vol sont interdits au départ |
| `pvp/arenas.yml` | `arenas.<id>.forbidden` | `[]` | Autres objets interdits: n'importe quels objets, par exemple `NETHERITE_*` ou `FIREWORK_ROCKET` |
| `pvp/arenas.yml` | `arenas.<id>.closed` | `true` | Seulement par l'entrée: on n'entre pas à pied, seulement par l'entrée |
| `pvp/arenas.yml` | `blocked-commands` | `[sethome, tpa, back, …]` | Commandes interdites dans l'arène: ne marchent pas dans l'arène, même sans combat : maison (`sethome`), appeler des amis (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, réparation. La liste se change ; `sethome` bloque aussi `/cmi sethome`. Dans les réglages communs des arènes |
| `pvp/arenas.yml` | `arenas.<id>.roof / dome-height` | `flat / 0` | Toit de la clôture · Hauteur du dôme: le toit plat est à la hauteur des murs. Le dôme part du haut des murs et monte doucement vers le centre : murs jusqu'à 85, hauteur du dôme 16 — 101 au centre. 0 — la hauteur est calculée. Une clôture déjà posée se refait seule en quelques secondes |
| `pvp/arenas.yml` | `same-victim-per-day / count-same-ip` | `10 / false` | contre la triche : la même victime compte 10 fois par jour, les joueurs d'une même adresse ne comptent pas du tout |
| `pvp/arenas.yml` | `board.enabled / mode / title / lines / duel-title / duel-lines` | `true / own / …` | Le tableau de l'arène et TAB. [→](GUIDE.fr.md#arena-board) |
| `pvp/duels.yml` | `enabled / command / maps` | `true / duel / []` | Duels avec mise; `maps` — Où ça marche (1.6.0). [→](GUIDE.fr.md#duels) |
| `pvp/duels.yml` | `currency / min-stake / max-stake / default-stake / step / tax-percent` | `"" / 0 / 100000 / 0 / 500 / 5` | Mise minimale; Mise maximale; Mise au départ; Pas des boutons; Au trésor, % |
| `pvp/duels.yml` | `accept-seconds / start-seconds / max-minutes / return-seconds / on-common-arena / allow-same-ip / protect` | `60 / 5 / 5 / 10 / true / false / true` | Temps de réponse, secondes; Compte à rebours, secondes; Combat le plus long, minutes; Retour de l'arène après, secondes; Sans arène de duel — arène commune; Autoriser la même adresse; Les autres n'interviennent pas |
| `pvp/duels.yml` | `idle-minutes / leave-seconds` | `2 / 5` | Personne ne frappe : égalité après, minutes; Secondes pour sortir avant le combat |
| `pvp/trap.yml` | `enabled / command` | `true / trap` | Piège : un cube d'obsidienne (1.6.0). [→](GUIDE.fr.md#trap) |
| `pvp/trap.yml` | `seconds / cooldown-seconds / size` | `10 / 30 / 5` | Combien de secondes il tient; Réutilisable après, secondes; Côté du cube, blocs (5 : 3×3 à l'intérieur, 7 : 5×5) |
| `pvp/trap.yml` | `block / item / glow` | `OBSIDIAN / NETHERITE_SCRAP / true` | Bloc du cube; L'objet en main; Brille |
| `pvp/trap.yml` | `recipe.enabled / amount / grid` | `true / 1 / 9 × item` | au centre un fragment de netherite, au-dessus et en dessous des blocs de diamant, à gauche et à droite des perles de l'Ender, de l'obsidienne dans les quatre coins. Les joueurs voient la recette avec `/trap`. |
| `pvp/battle-items.yml` | `enabled / command / maps / in-safe-zones` | `true / battleitems / [] / false` | Objets de combat; `maps` — Où ça marche; Là où le combat est interdit (1.6.0). [→](GUIDE.fr.md#battle-items) |
| `pvp/battle-items.yml` | `auction-only` | `true` | Vendre seulement aux enchères |
| `pvp/battle-items.yml` | `items.<id>.item / name / glow / cooldown-seconds / radius` | `ENDER_EYE / … / true / 45 / 10` | L'objet en main; Nom; Brille; Réutilisable après, secondes; Rayon, blocs |
| `pvp/battle-items.yml` | `items.<id>.effects / fire-seconds / freeze-seconds` | `[…] / 8 / 3` | Effets; Brûlent, secondes; Figés, secondes |
| `pvp/battle-items.yml` | `items.<id>.stats` | `attack_damage, max_health, armor, armor_toughness, movement_speed, attack_speed` | Talismans et sphères se tiennent dans la main gauche (touche F) et agissent tant qu'ils y sont ; un seul à la fois. |
| `pvp/battle-items.yml` | `items.<id>.recipe.enabled / amount / grid` | `true / 1 / 9 × item` | Peut se fabriquer; Combien on en obtient |
| `pvp/combat.yml` | `enabled / command / maps` | `true / pvp / []` | Mode combat; `maps` — Où ça marche (1.6.0). [→](GUIDE.fr.md#combat-mode) |
| `pvp/combat.yml` | `seconds` | `15` | combien de secondes dure un combat |
| `pvp/combat.yml` | `block-commands / allowed-commands` | `true / [msg, m, r, reply, tell, w, pm]` | interdire les commandes ; lesquelles sont permises |
| `pvp/combat.yml` | `no-flight / no-elytra` | `true / false` | couper le vol ; interdire les élytres |
| `pvp/combat.yml` | `action-bar / health-bar` | `true / true` | temps au-dessus de la barre ; après votre coup, `hit-seconds` secondes : nom, cœurs et dégâts, `Steve ❤❤❤❤❤ (-3.5)` |
| `pvp/combat.yml` | `hit-seconds` | `2` | Durée d'affichage, secondes |
| `pvp/combat.yml` | `top-bar` | `false` | la vie de l'adversaire aussi en barre en haut ; éteint au départ, le haut est pour le boss |
| `pvp/combat.yml` | `quit-is-death` | `true` | parti en combat — mort |
| `pvp/combat.yml` | `kill-messages / messages` | `true / [{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | vos messages de victoire : `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `pvp/combat.yml` | `newbie-minutes` | `30` | un débutant n'est pas frappé pendant ses 30 premières minutes de jeu ; il lève la protection avec `/pvpmode on` ; 0 — coupé |
| `pvp/combat.yml` | `cooldowns` | `only-in-combat: true · enchanted-apple: 20 · golden-apple: 0` | pause entre pommes enchantées 20 secondes, aucune entre pommes dorées |
| `pvp/combat.yml` | `toggle.enabled` | `false` | un joueur coupe son PvP avec `/pvpmode off`. Coupé ; il faut aussi la permission `ibeconomy.pvp.toggle` |
| `pvp/combat.yml` | `enchanted-apple-recipe` | `false` | recette de la pomme dorée enchantée : une pomme et 8 blocs d'or. Le jeu n'a pas cette recette, donc coupée au départ |
| `events/airdrop.yml` | `enabled / maps` | `true / []` | Événements : airdrop; `maps` — Où ça marche (1.6.0). [→](GUIDE.fr.md#airdrop) |
| `events/airdrop.yml` | `schedule` | `true` | venir tout seul ; `false` — seulement par le bouton et la commande de l'admin |
| `events/airdrop.yml` | `every-minutes / spread-minutes` | `120 / 30` | toutes les combien de minutes et combien ajouter au hasard pour que personne ne devine l'heure |
| `events/airdrop.yml` | `min-players` | `2` | combien de joueurs doivent être sur la carte ; moins — l'événement attend |
| `events/airdrop.yml` | `days / from / to` | `[] / 00:00 / 23:59` | jours de la semaine et heures du serveur ; vide — chaque jour |
| `events/airdrop.yml` | `worlds` | `[]` | dans quels mondes de la carte ; vide — le monde normal |
| `events/airdrop.yml` | `min-distance / max-distance` | `100 / 1500` | à quelle distance du spawn du monde il tombe, en blocs |
| `events/airdrop.yml` | `open-after-seconds / stay-minutes` | `300 / 10` | dans combien de temps il s'ouvre et combien de temps il reste ouvert |
| `events/airdrop.yml` | `tell-place / beam` | `true / true` | écrire les coordonnées dans le chat ; rayon au-dessus de la caisse. Sans le premier, les joueurs chercheront le rayon |
| `events/airdrop.yml` | `list.<id>.items / max-items` | `… / 9` | pour chaque type : le contenu, les chances, le nombre d'objets différents (`min-items`, `max-items`) |
| `events/airdrop.yml` | `call` | `enabled: false · currency: rubies · price: 100 · cooldown-minutes: 60` | un joueur appelle l'airdrop contre des rubis avec un bouton dans `/mapevents`. Coupé au départ |
| `events/secret-trader.yml` | `enabled / maps` | `true / []` | Événements : marchand secret; `maps` — Où ça marche (1.6.0). [→](GUIDE.fr.md#secret-trader) |
| `events/secret-trader.yml` | `place` | `random` | `random` — endroit au hasard, `spots` — un des vôtres |
| `events/secret-trader.yml` | `spots` | `[]` | vos endroits : placez-vous et appuyez sur le bouton, autant de fois que vous voulez |
| `events/secret-trader.yml` | `hint` | `area` | ce que dit le chat : `exact` — précis, `area` — à peu près, `none` — rien |
| `events/secret-trader.yml` | `stay-minutes` | `15` | combien de minutes il reste |
| `events/secret-trader.yml` | `goods-count` | `5` | combien d'articles différents il apporte de toute la liste |
| `events/secret-trader.yml` | `goods` | `…` | `stock` — combien il en a en tout, `per-player` — combien un joueur peut en acheter, `weight` — plus c'est grand, plus il sort souvent |
| `events/contests.yml` | `enabled / command / maps` | `true / contest / []` | Événements : concours; `maps` — Où ça marche (1.6.0). [→](GUIDE.fr.md#contests) |
| `events/contests.yml` | `list.<id>.type: fish` | | poissons pêchés |
| `events/contests.yml` | `list.<id>.type: ore` | | minerai miné |
| `events/contests.yml` | `list.<id>.type: wood` | | bois coupé |
| `events/contests.yml` | `list.<id>.type: mobs` | | créatures tuées |
| `events/contests.yml` | `list.<id>.type: harvest` | | récolte mûre |
| `events/contests.yml` | `boss-bar / bar-color / min-score / prizes` | `false / YELLOW / 1 / …` | Barre en haut; Prix des trois places |
| `events/boss.yml` | `enabled / min-players` | `true / 0` | Événements : boss; Joueurs en ligne, minimum. [→](GUIDE.fr.md#boss) |
| `events/boss.yml` | `arenas` | `[all]` | dans quelles arènes : `[all]` — toutes, `[pvp-1, pvp-2]` — celles-ci, vide — aucune |
| `events/boss.yml` | `list.<id>.mob / health / damage / speed / size` | `WITHER_SKELETON / 600 / 9 / 0.28 / 2` | quelle créature, combien de santé, sa force, sa vitesse et sa taille |
| `events/boss.yml` | `list.<id>.money` | `20000` | argent pour tous, partagé selon les dégâts |
| `events/boss.yml` | `min-damage-percent` | `1` | qui a fait moins que ce pourcentage n'a pas de récompense |
| `events/boss.yml` | `start-on` | `all` | `all` — dans toutes les arènes cochées à la fois, `random` — dans une seule à chaque fois |
| `events/boss.yml` | `no-pvp` | `false` | tant que le boss vit, les joueurs de l'arène ne se frappent pas, pour le combattre ensemble ; `false` — ils le peuvent, comme toujours |
| `events/boss.yml` | `list.<id>.abilities` | `[lightning, shockwave, minions, rage]` | tours : éclairs, repousser, attirer, brûler, empoisonner, appeler des serviteurs, rage en fin de combat |
| `events/boss.yml` | `list.<id>.ability-seconds` | `10` | toutes les combien de secondes un tour |
| `events/death-chest.yml` | `enabled / arenas / start-on / min-players` | `true / [all] / random / 2` | Coffre de la mort; Dans quelles arènes (1.6.0). [→](GUIDE.fr.md#death-chest) |
| `events/death-chest.yml` | `every-minutes / open-after-seconds / stay-minutes / list` | `180 / 120 / 5 / …` | Toutes les … minutes; S'ouvre après, secondes; Reste, minutes |
| `events/courier.yml` | `enabled / command / maps` | `true / courier / []` | Coursier; `maps` — Où ça marche (1.6.0). [→](GUIDE.fr.md#courier) |
| `events/courier.yml` | `pay` | `base: 100 · per-100-blocks: 200 · max: 5000` | `base` est toujours payé, `per-100-blocks` — pour chaque 100 blocs, `max` — jamais plus que cela |
| `events/courier.yml` | `min-distance / max-distance` | `150 / 600` | à quelle distance peut être le destinataire |
| `events/courier.yml` | `time` | `base-seconds: 60 · seconds-per-100-blocks: 30` | combien de temps : `base-seconds` plus `seconds-per-100-blocks` |
| `events/courier.yml` | `per-day` | `5` | combien de colis par jour ; 0 — sans limite |
| `events/courier.yml` | `lose-on-teleport / lose-on-death` | `true / true` | perdre le colis à la téléportation et à la mort |
| `game/windows.yml` | `<window>.title / title-color / frame / frame-lore / fill / fill-lore` | `…` | Votre propre style des nouvelles fenêtres (1.6.0). [→](GUIDE.fr.md#window-looks) |
| `config.yml` | `map-events.enabled / command / aliases` | `true / mapevents / []` | couper et remettre son PvP (1.6.0). [→](GUIDE.fr.md#event-schedule) |
| `clans/clans.yml` | `kit.every-hours / member-hours / levels` | `24 / 24 / 2, 3, 5, 6` | kit du clan : fréquence, heures dans le clan avant, objets par niveau |

<!-- /1.5.4 -->
<a id="prices-and-shop"></a>
## shops/prices.yml et shops/shop.yml

**shops/prices.yml** — `default:` prix sur toutes les cartes (`WHEAT: 2`) ; `maps: <carte>:` prix propres à une carte, `0` — pas acheté là. Les objets non listés ne sont pas achetés. Noms : matériaux Minecraft.

**shops/shop.yml** — `rows` du menu, puis `items.<id>` : `slot`, `icon`, `name`, `lore`, `price`, `currency` (`""` — `donation-shop.currency`), `commands` (console, `%player%`), `permission` (qui peut acheter), `once` (`true` — un achat par joueur). Textes dans la langue du joueur : `{t:clé}` — une ligne de `lang/*.yml`, `{key:<modèle>}` — le nom de la clé de cette caisse. Les clés de caisses en boutique sont physiques (`... 1 item`). Depuis 1.3.4 le tout est rangé par carte sous `shops.<carte>` (`hub`, `default`, les vôtres), avec `title`, `rows` et `delivery` (`map` / `now`) par boutique ; un article peut changer `delivery`. Depuis 1.3.5 : boutiques de n'importe quel nom (`map:`, `permission`, `permission-name`, `hide-locked`, `discounts`) et champs d'article `permission-name`, `owned-permission`, `discounts` — voir le guide.
