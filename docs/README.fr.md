<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · **Français** · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · [中文](README.zh.md)

<p align="center">
  <a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" alt="Solde sur chaque carte" height="110"></a>
  <a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" alt="Historique des transactions" height="110"></a>
  <br>
  <a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" alt="Banque" height="190"></a>
  <a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" alt="Chèque" height="190"></a>
  <a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" alt="Joueurs les plus riches" height="190"></a>
</p>

# IB Economy

Un plugin d'économie multi-monnaies pour serveurs Minecraft. Une monnaie principale pour les boutiques et les métiers, autant de monnaies supplémentaires que voulu (par exemple une monnaie de dons), des soldes séparés par carte, une banque avec intérêts, des chèques, le change, des comptes partagés, une protection contre les dupes, des sauvegardes et un panneau web. Gratuit ; le code est lisible, mais le copier ou le modifier demande l'autorisation de l'auteur.

## Fonctionnalités

- **Plusieurs monnaies.** Chaque monnaie est un fichier dans `currencies/` : nom, symbole, décimales, solde de départ, limites, taxe de virement, délai, commande dédiée (`/rubies`).
- **Soldes par carte.** Les mondes sont regroupés en cartes (Survie, Anarchie, Hub...). Une monnaie peut avoir un solde par carte ou un seul pour tout le serveur. L'argent reste sur sa carte : virements, banque, comptes partagés et chèques fonctionnent à l'intérieur d'une carte, l'argent gagné en Anarchie ne peut donc pas être dépensé en Survie.
- **Vault et VaultUnlocked.** Boutiques, métiers, enchères et marchés utilisent la monnaie principale via Vault ; les plugins VaultUnlocked voient toutes les monnaies.
- **Récompense de temps de jeu.** Toutes les N minutes de jeu actif, le joueur reçoit de l'argent (l'AFK ne compte pas). Montants différents par permission.
- **Banque avec intérêts.** Épargne séparée du portefeuille, niveaux avec capacité et intérêts. Désactivable. Les joueurs AFK ne reçoivent pas d'intérêts.
- **Chèques.** `/withdraw 1000` transforme de l'argent en objet. Chaque chèque ne marche qu'une fois : une copie dupliquée ne vaut rien.
- **Change.** `/exchange rubies dollars 5` aux taux que tu fixes, seulement dans les sens autorisés.
- **Comptes partagés.** Comptes de clan ou de ville avec un propriétaire et des membres.
- **Protection contre les anomalies.** Les admins sont prévenus quand un joueur reçoit trop en peu de temps ; gel automatique en option.
- **Protection contre les doubles comptes.** Un nouveau joueur ne peut donner de l'argent (`/pay`, chèques, comptes partagés) qu'après `pay.min-playtime-minutes` minutes de jeu (60 par défaut) : les doubles comptes ne peuvent pas alimenter le compte principal.
- **Sauvegardes.** Sauvegardes CSV automatiques de tous les soldes, restauration en une commande : `/ibeconomy restore`.
- **Panneau web.** Vue en lecture seule dans le navigateur : totaux, classement, soldes et historique d'un joueur. Connexion par jeton.
- **Discord.** Gros virements et actions admin envoyés dans un salon via webhook.
- **Fonctionne avec CMI, EssentialsX et d'autres.** Voir [Mode de compatibilité](#mode-de-compatibilité).
- **Import** depuis EasyEco, EssentialsX, PlayerPoints et toute économie Vault.
- **10 langues** : anglais, russe, ukrainien, allemand, espagnol, français, polonais, portugais, turc, chinois. Chaque joueur peut voir les messages dans la langue de son jeu.
- **Folia** dès le premier jour.
- **Réseaux de serveurs** (BungeeCord, Velocity, Waterfall) : un réglage active l'argent partagé sur tous les serveurs. Désactivé par défaut — un serveur unique n'a pas besoin de MySQL.

## Captures d'écran

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Solde sur chaque carte"><br><sub>Solde sur chaque carte</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Récompense de temps de jeu"><br><sub>Récompense de temps de jeu</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Joueurs les plus riches"><br><sub>Joueurs les plus riches</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Banque"><br><sub>Banque</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Chèque"><br><sub>Chèque</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Encaisser un chèque"><br><sub>Encaisser un chèque</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="Historique des transactions"><br><sub>Historique des transactions</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Taux de change"><br><sub>Taux de change</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Menu admin"><br><sub>Menu admin</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Comptes partagés"><br><sub>Comptes partagés</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Infos du plugin"><br><sub>Infos du plugin</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Placeholders dans le scoreboard"><br><sub>Placeholders dans le scoreboard</sub></td></tr>
</table>

## Prérequis

| | |
|---|---|
| Serveur | Spigot, Bukkit, Paper, Purpur, Folia, Youer (et autres hybrides compatibles Bukkit) |
| Minecraft | 1.21.x et 26.x — chaque build est lancé automatiquement sur Paper 1.21.11 et le dernier Paper 26.x |
| Java | 21 ou plus (les serveurs Minecraft 26.x tournent sur Java 25) |
| Optionnel | Vault ou VaultUnlocked, PlaceholderAPI |

## Installation

1. Mets `IBEconomy-<version>.jar` dans `plugins/`.
2. Installe Vault ou VaultUnlocked si tes boutiques et métiers utilisent Vault (presque tous).
3. Démarre le serveur. Le plugin crée `plugins/IBEconomy/` avec `config.yml`, `currencies/` et `lang/`.
4. Définis tes cartes dans `world-groups` et la langue dans `language`, puis `/ibeconomy reload`.

Si un autre plugin d'économie est installé (CMI, EssentialsX, EasyEco...), lis d'abord le [Mode de compatibilité](#mode-de-compatibilité).

## Migrer depuis un autre plugin

1. Installe IB Economy à côté de l'ancien plugin.
2. Démarre le serveur et lance l'une de ces commandes :
   - `/ibe import easyeco` — soldes et cartes d'EasyEco (les cartes sont copiées si `world-groups` est vide) ;
   - `/ibe import essentials` — depuis `userdata` d'EssentialsX ;
   - `/ibe import playerpoints rubies` — PlayerPoints vers la monnaie rubies ;
   - `/ibe import vault CMI` — depuis tout plugin d'économie enregistré dans Vault.
3. Vérifie l'aperçu et confirme avec `/ibe confirm` sous 30 secondes.
4. Retire l'ancien plugin (ou désactive son économie) et redémarre.

## Mode de compatibilité

La clé `economy-provider` de `config.yml` décide qui garde l'argent **principal** :

| Valeur | Ce qui se passe |
|---|---|
| `ibeconomy` | IB Economy garde l'argent, s'enregistre dans Vault et prend `/balance`, `/pay`, `/baltop`. Recommandé. |
| `CMI`, `Essentials`, `XConomy`, ... | Le plugin nommé garde la monnaie principale. IB Economy la lit et la modifie via Vault, n'enregistre pas ses propres `/balance` et `/pay`, et fournit toujours ses monnaies supplémentaires, sa banque, ses chèques, ses récompenses et ses placeholders. |
| `auto` | Si un autre plugin d'économie est trouvé, il garde la monnaie principale, sinon IB Economy. |

Un seul plugin peut garder le même argent : c'est donc une seule valeur, pas une liste d'interrupteurs.

## Réseau de serveurs (BungeeCord, Velocity)

Un serveur unique n'a rien à faire ici : le mode réseau est désactivé par défaut et MySQL n'est pas nécessaire.

Pour plusieurs serveurs derrière BungeeCord, Velocity ou Waterfall qui partagent l'argent :

1. Crée une base MySQL ou MariaDB.
2. Sur chaque serveur, mets `storage.type: mysql` et les mêmes paramètres de connexion.
3. Sur chaque serveur, mets `network.enabled: true` et un `network.server-name` unique (`survival`, `skyblock`, ...).
4. Utilise les mêmes fichiers `currencies/` et les mêmes `world-groups` partout.
5. Redémarre les serveurs. `/ibeconomy info` affiche « Réseau : activé ».

| Clé | Par défaut | Signification |
|---|---|---|
| `network.enabled` | `false` | Activer le mode réseau |
| `network.server-name` | `""` | Nom unique de ce serveur |
| `network.sync` | `database` | Comment les serveurs apprennent les changements : `database` — via la table `ibeco_sync` de la même base, rien à installer, environ 0,5 s de délai ; `redis` — via Redis Pub/Sub, instantané, demande un serveur Redis |
| `network.poll-millis` | `500` | Fréquence de vérification avec `sync: database` |
| `network.redis.host` · `port` · `username` · `password` · `channel` | `localhost` · `6379` · `""` · `""` · `ibeconomy` | Connexion Redis |

Fonctionnement : chaque changement de solde part directement dans la base en une seule commande atomique, donc l'argent ne se perd pas et ne se dépense pas deux fois, même si un joueur utilise deux serveurs en même temps. Les autres serveurs reçoivent un court message « solde modifié » et le relisent. Payer un joueur sur un autre serveur fonctionne, et le message « tu as reçu de l'argent » lui parvient là-bas. Le classement, l'historique, les chèques, les comptes partagés et les gels de protection sont aussi communs. Rien à installer sur le proxy lui-même.

## Commandes

### Joueurs

| Commande | Alias | Effet | Permission |
|---|---|---|---|
| `/balance [joueur] [monnaie]` | `bal`, `money` | Solde sur la carte actuelle ; avec une monnaie, sur toutes les cartes | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <joueur> <montant> [monnaie]` | | Virement. Les gros montants demandent confirmation | `ibeconomy.pay` |
| `/pay * <montant>` | | Payer tous les joueurs en ligne | `ibeconomy.pay.all` |
| `/baltop [monnaie] [carte]` | `balancetop`, `moneytop` | Joueurs les plus riches (menu ou chat) | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Accepter ou refuser les virements | `ibeconomy.paytoggle` |
| `/withdraw <montant> [monnaie]` | `banknote` | Faire un chèque | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <montant\|all>\|upgrade\|info]` | | Banque ; sans argument, ouvre le menu | `ibeconomy.bank` |
| `/exchange <de> <vers> <montant>` | `convert` | Changer des monnaies | `ibeconomy.exchange` |
| `/payrequest <joueur> <montant> [monnaie]` | `requestmoney` | Demander un paiement (boutons Payer / Refuser) | `ibeconomy.payrequest` |
| `/history [monnaie] [page]` | `transactions` | Ton historique dans un menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Comptes partagés : `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Commande d'une monnaie supplémentaire (définie dans son fichier) | `ibeconomy.balance` |

### Admins

| Commande | Effet |
|---|---|
| `/eco give\|take\|set <joueur> <montant> [monnaie] [carte]` | Modifier un solde. Ajoute `order:<id>` pour les boutiques de dons : une même commande n'est jamais livrée deux fois |
| `/eco reset <joueur> [monnaie] [carte]` | Revenir au solde de départ |
| `/eco history <joueur> [page] [monnaie]` | Historique |
| `/rubies give\|take\|set <joueur> <montant>` | Pareil pour une monnaie supplémentaire |
| `/ibeconomy reload` | Recharger la config, les monnaies et les textes |
| `/ibeconomy info` · `currencies` · `groups` | État, liste des monnaies, liste des cartes |
| `/ibeconomy reset <monnaie> <carte\|all> <montant> [--force]` | Wipe d'une monnaie sur une carte. Les monnaies protégées demandent `--force` |
| `/ibeconomy startbalance <monnaie> <carte> <montant\|default>` | Solde de départ des nouveaux joueurs sur une carte |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|vault ...` | Importer des soldes |
| `/ibeconomy hide\|unhide <joueur>` | Cacher un joueur du classement |
| `/ibeconomy menu` | Menu admin : joueurs → soldes, clic pour donner ou retirer |
| `/ibeconomy backup` · `backups` · `restore <fichier>` | Sauvegardes |
| `/ibeconomy freeze\|unfreeze <joueur>` · `frozen` | Protection : geler l'argent d'un joueur |
| `/ibeconomy confirm` · `cancel` | Confirmer ou annuler un wipe, un import ou une restauration |

`/ibeconomy` s'écrit aussi `/ibe` ou `/ibeco`. Chaque action admin est écrite dans `admin-actions.log`.

## Permissions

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
| `ibeconomy.admin` | op | `/ibeconomy` et tout ce qui précède |
| `ibeconomy.protection.alerts` | op | Recevoir les alertes de protection |
| `ibeconomy.protection.bypass` | personne | Jamais gelé automatiquement |
| `ibeconomy.bypass.tax` | personne | Pas de taxe de virement |
| `ibeconomy.bypass.cooldown` | personne | Pas de délai entre virements |
| `ibeconomy.bypass.playtime` | op | Peut envoyer de l'argent avant `pay.min-playtime-minutes` |
| `ibeconomy.top.exempt` | personne | Jamais affiché dans le classement |

Les joueurs normaux ne peuvent pas modifier le solde des autres : toute commande qui le fait demande `ibeconomy.eco` ou `ibeconomy.admin`.

**Masquer les admins du classement.** Donnez `ibeconomy.top.exempt` à un joueur ou à un groupe : il disparaît de tous les classements (`/baltop`, menu du classement, placeholders du classement et panel web). Son argent n'est pas touché et ses propres commandes de solde fonctionnent normalement. Exemple pour LuckPerms : `/lp group admin permission set ibeconomy.top.exempt true`. Retirez la permission (ou mettez-la à `false`) et le joueur revient dans le classement dès qu'il se connecte ou ouvre `/baltop`. Attention : `*` inclut aussi cette permission, donc un owner avec `*` est masqué ; pour rester visible, définissez-la explicitement : `/lp group owner permission set ibeconomy.top.exempt false`.

## Placeholders (PlaceholderAPI)

| Placeholder | Valeur |
|---|---|
| `%ibeco_balance%` | Monnaie principale sur la carte actuelle |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` |
| `%ibeco_balance_<monnaie>%` | Autre monnaie, ex. `%ibeco_balance_rubies%` |
| `%ibeco_balance_<monnaie>_<carte>%` | Solde sur une carte donnée |
| `%ibeco_top_<monnaie>_<n>_name%` · `_value` · `_value_formatted` | Place `n` du classement |
| `%ibeco_top_<monnaie>_position%` | Place du joueur |
| `%ibeco_currency_<monnaie>_symbol%` · `_name` · `_plural` | Noms de la monnaie |
| `%ibeco_group%` | Carte actuelle |
| `%ibeco_server_total_<monnaie>%` | Tout l'argent d'une monnaie sur le serveur |
| `%ibeco_paytoggle%` | Si les virements sont acceptés |

## Configuration

`config.yml` est commenté en russe et en anglais. Sections principales :

- `language`, `use-player-language` — langue des messages ;
- `economy-provider`, `external-mode` — qui garde l'argent ;
- `world-groups`, `group-names` — cartes ;
- `storage` — SQLite (par défaut) ou MySQL/MariaDB ;
- `pay` — confirmation au-delà d'un montant, demandes de paiement ;
- `playtime-rewards` — récompense de temps en ligne ;
- `banknotes`, `bank`, `exchange` — fonctions de l'étape 2, chacune désactivable ;
- `shared-accounts`, `protection`, `web-panel`, `discord`, `backups` ;
- `commands` — noms et alias de chaque commande, ou `enabled: false`.

Une boutique de dons donne la monnaie avec une commande console, par exemple `rubies give {name} 100` ou `eco give {name} 100 rubies order:{id}`.

## Panneau web

Mets `web-panel.enabled: true` et redémarre. Le jeton est créé dans `plugins/IBEconomy/web-token.txt`. Ouvre `http://<serveur>:8765/` et saisis le jeton. Le panneau affiche seulement les données et ne peut pas modifier les soldes. Pour un accès depuis internet, place HTTPS devant (nginx, Cloudflare Tunnel) ou garde `bind: 127.0.0.1` et passe par un tunnel SSH.

## Pour les développeurs

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "récompense de quête");
```

Événements : `IBTransactionEvent` (annulable, avant un virement) et `IBBalanceChangeEvent` (après tout changement).

## Compilation

```
gradle build
```

Le jar apparaît dans `build/libs/`. La version se règle à un seul endroit : `version=` dans `gradle.properties`. GitHub Actions compile chaque push ; un tag `v1.0.0` publie une release (le tag doit correspondre à `gradle.properties`).

## Licence

Copyright © 2026 Igrobar. Tous droits réservés. IB Economy est gratuit, mais **n'est pas open source**. Texte complet : [LICENSE](../LICENSE).

- **Autorisé :** télécharger le plugin depuis GitHub ou SpigotMC et l'utiliser sur autant de serveurs que vous voulez, y compris payants ; modifier sa configuration, ses fichiers de langue et de monnaies ; écrire vos propres plugins qui l'utilisent via son API, Vault ou PlaceholderAPI.
- **Interdit sans autorisation écrite de l'auteur :** modifier le code, créer des forks ou des versions modifiées, republier ou diffuser le plugin ou son code où que ce soit, le vendre ou l'inclure dans des packs payants, retirer le nom de l'auteur.
- **Autorisation :** ouvrez une [issue](https://github.com/mdreval/IBEconomy/issues) ou écrivez à l'auteur sur SpigotMC.

Le plugin est fourni sans aucune garantie.
