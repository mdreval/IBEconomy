<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · **Français** · [Polski](README.pl.md) · [Português](README.pt.md) · [Türkçe](README.tr.md) · [中文](README.zh.md)

**Guide de configuration, chaque réglage expliqué :** [English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a></p>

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
- **Import** depuis CMI, XConomy, TheNewEconomy, EasyEco, EssentialsX, PlayerPoints et toute économie Vault.
- **10 langues** : anglais, russe, ukrainien, allemand, espagnol, français, polonais, portugais, turc, chinois. Chaque joueur peut voir les messages dans la langue de son jeu.
- **Folia** dès le premier jour.
- **Réseaux de serveurs** (BungeeCord, Velocity, Waterfall) : un réglage active l'argent partagé sur tous les serveurs. Désactivé par défaut — un serveur unique n'a pas besoin de MySQL.
- **Trésor du serveur (1.1).** Impôts, frais et pertes ne disparaissent plus : ils vont au trésor, d'où les admins versent prix et prêts.
- **Finances (1.1).** Prêts avec intérêts et pénalité de retard, dépôts à terme, impôt sur la fortune, taxe d'inactivité, `/eco undo` et statistiques de l'économie.
- **Mécaniques de jeu (1.1).** Perte d'argent à la mort sur les cartes choisies, primes, récompense quotidienne avec série, loterie, pile ou face.
- **Commerce (1.1).** `/sell` et `/worth` avec prix par carte et limite quotidienne, boutique en monnaie de don, paiements récurrents (loyer de terrain, cotisation VIP), chèques nominatifs, pièces physiques protégées contre la duplication.
- **Intégrations (1.1).** Banque de clan et de ville (SimpleClans, Towny...), commandes de bot Discord via DiscordSRV, `/ibe open` pour PNJ et hologrammes, noms de cartes par langue, ActionBar et son à chaque gain, limite quotidienne de virements.
- **Commerce (1.1.2).** Fenêtre d'échange sécurisée `/trade` pour objets et argent, panneaux de boutique `[Buy]` `[Sell]` `[Trade]` façon EssentialsX, menu `/pay` avec les têtes des joueurs, prix flottants pour `/sell`.
- **Dons (1.1.2).** Recharge depuis le site : votre boutique vend uniquement la monnaie de don et lance une commande console ; les joueurs ne peuvent pas l'utiliser et un même paiement n'est jamais livré deux fois.
- **Classements (1.1.2).** Hologrammes de classement intégrés (général, semaine, jour), une page publique du classement sur son propre port, des graphiques dans le panneau web.
- **Saisons (1.2.0).** Avant la remise à zéro d'une carte, le plugin sauvegarde tous les soldes et enregistre le classement de la carte comme saison : `/halloffame anarchy`, `/baltop anarchy season 1`.
- **Argent entre cartes (1.2.0).** `/mapmoney` déplace votre propre argent vers une autre carte par les routes autorisées, avec des frais (par exemple 30 %), dans un seul sens.
- **Marché des régions (1.2.0).** Vente et location de régions WorldGuard (maisons) avec l'argent de leur carte : `/realty`.
- **Gains et mines (1.2.0).** Argent pour les monstres et le minerai avec protection anti-abus, mines qui se remplissent seules, impôt sur le revenu.
- **Communauté (1.2.0).** Objectifs du serveur (financement participatif), parrainage avec contrôle d'IP, assurance contre la perte d'argent à la mort, prêts entre joueurs, protection anti-multicomptes, codes promo (prêts, désactivés).
- **Bedrock (1.2.0).** Les joueurs Geyser/Floodgate voient des formulaires à boutons au lieu des menus en coffre.
- **Récompenses du top (1.2.1).** Chaque semaine et chaque mois, les 3 joueurs qui gagnent le plus sur chaque carte reçoivent automatiquement des prix du trésor (5000 / 3000 / 1000 par défaut) ; les admins alimentent le trésor avec `/treasury add`.
- **Protections par bloc (1.2.1).** Posez un bloc d'or ou de diamant — une région WorldGuard apparaît autour. Hologrammes, solidité, raids, bouclier anti-raid payant, protections cachées et effets contre des rubis, `/phome` ; réglages séparés pour l'anarchie et la survie.
- **Panneau [SellAll] (1.2.2).** Un clic vend tout l'inventaire aux prix de `prices.yml`, comme `/sell all` — à placer près d'une mine.
- **Ramassage auto dans les mines (1.2.2).** Dans les mines, tout ce qui tombe d'un bloc va directement dans l'inventaire du joueur qui l'a cassé — personne à côté ne peut le prendre.

## Captures d'écran

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Solde sur chaque carte"><br><sub>Solde sur chaque carte</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Récompense de temps de jeu"><br><sub>Récompense de temps de jeu</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="Joueurs les plus riches"><br><sub>Joueurs les plus riches</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Banque"><br><sub>Banque</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Chèque"><br><sub>Chèque</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Encaisser un chèque"><br><sub>Encaisser un chèque</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="Historique des transactions"><br><sub>Historique des transactions</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Taux de change"><br><sub>Taux de change</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Menu admin"><br><sub>Menu admin</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Comptes partagés"><br><sub>Comptes partagés</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Infos du plugin"><br><sub>Infos du plugin</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Placeholders dans le scoreboard"><br><sub>Placeholders dans le scoreboard</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/14-discord-bot.png" alt="Bot Discord : !balance et !top"><br><sub>Bot Discord : !balance et !top</sub></td><td align="center" width="50%"><img src="images/screenshots/13-discord-notifications.png" alt="Discord : gros virements et actions des admins"><br><sub>Discord : gros virements et actions des admins</sub><br><br><img src="images/screenshots/15-pay-confirm.png" alt="Confirmation d'un gros virement"><br><sub>Confirmation d'un gros virement</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/16-eco-stats.png" alt="Statistiques de l'économie : /eco stats"><br><sub>Statistiques de l'économie : /eco stats</sub></td><td align="center" width="50%"><img src="images/screenshots/17-discord-top-maps.png" alt="Discord : !top pour plusieurs cartes"><br><sub>Discord : !top pour plusieurs cartes</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/18-history-undo.png" alt="Historique : cliquez sur une ligne pour annuler"><br><sub>Historique : cliquez sur une ligne pour annuler</sub></td><td align="center" width="50%"><img src="images/screenshots/21-term-deposits.png" alt="Dépôts à terme avec le bouton [Clôturer avant terme]"><br><sub>Dépôts à terme avec le bouton [Clôturer avant terme]</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/19-donation-shop.png" alt="Boutique de dons"><br><sub>Boutique de dons</sub></td><td align="center" width="50%"><img src="images/screenshots/20-personal-banknote.png" alt="Chèque nominatif"><br><sub>Chèque nominatif</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/22-loan.png" alt="Prêts"><br><sub>Prêts</sub></td><td align="center" width="50%"><img src="images/screenshots/23-lottery.png" alt="Loterie"><br><sub>Loterie</sub><br><br><img src="images/screenshots/24-daily-sell.png" alt="Récompense quotidienne et /sell"><br><sub>Récompense quotidienne et /sell</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/26-trade-window.png" alt="Échange sécurisé : les deux moitiés de la fenêtre"><br><sub>Échange sécurisé : les deux moitiés de la fenêtre</sub></td><td align="center" width="50%"><img src="images/screenshots/25-trade-request.png" alt="Demande d'échange avec boutons"><br><sub>Demande d'échange avec boutons</sub><br><br><img src="images/screenshots/27-trade-amount.png" alt="Saisir son propre montant"><br><sub>Saisir son propre montant</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/28-hologram-top.png" alt="Hologramme : joueurs les plus riches"><br><sub>Hologramme : joueurs les plus riches</sub></td><td align="center" width="50%"><img src="images/screenshots/29-hologram-week.png" alt="Hologramme : meilleurs gains de la semaine"><br><sub>Hologramme : meilleurs gains de la semaine</sub><br><br><img src="images/screenshots/30-hologram-day.png" alt="Hologramme : meilleurs gains du jour"><br><sub>Hologramme : meilleurs gains du jour</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/31-sign-buy.png" alt="Panneau [Buy]"><br><sub>Panneau [Buy]</sub></td><td align="center" width="50%"><img src="images/screenshots/32-sign-trade.png" alt="Panneau [Trade] sur un coffre"><br><sub>Panneau [Trade] sur un coffre</sub></td></tr>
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
   - `/ibe import cmi`, `/ibe import xconomy`, `/ibe import tne` — directement depuis leur base SQLite (la table est trouvée automatiquement).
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

## Nouveautés de la 1.2.2

Remplacez le jar et redémarrez le serveur. `config.yml` se met à jour une seule fois : chaque carte de protections reçoit `hologram.lines` et les protections d'anarchie avec `height: 0` deviennent des cubes. Ensuite les réglages sont à vous. Une section de `config.yml` supprimée par erreur revient avec ses valeurs par défaut.

### Panneau [SellAll]

Un panneau qui vend tout d'un coup, comme `/sell all` — placez-le près d'une mine ou d'une ferme. Ligne 1 `[SellAll]`, ligne 2 vide (tout ce qui est dans `prices.yml`) ou un objet (`iron_ingot`). Les admins le créent (`ibeconomy.sign.create.sellall`) ; il marche même si la commande `/sell` est désactivée.

### Les drops de la mine vont à celui qui casse le bloc

Dans les mines, tout ce qui tombe d'un bloc va directement dans l'inventaire du joueur qui l'a cassé — personne à côté ne peut le prendre. Ce qui ne rentre pas reste au sol, mais lui seul peut le ramasser. L'expérience du minerai va aussi directement à lui. `mines.auto-pickup: false` et `auto-pickup-exp: false` le désactivent.

### Protections sur les cartes survie

`hologram.lines` choisit par carte les lignes de l'hologramme : `type, owner, size, durability, shield, id`. Le modèle survie n'affiche que le type, le propriétaire, la taille et l'ID — sans cœurs ni anti-raid. Là où les protections n'ont pas de solidité (`damaged-by: []`), la réparation et l'amélioration quittent le menu ; les effets, le bouclier et les protections cachées se désactivent par carte avec leur propre `enabled: false`.

La hauteur d'une protection est `height` de chaque type dans `types` : `0` — toute la hauteur du monde (par défaut en survie), `N` — N blocs vers le haut et vers le bas depuis le bloc. En anarchie les protections sont des cubes, `height` = (`size` − 1) / 2, car la région descend de `height` blocs, inclut la couche du bloc lui-même et monte de `height` blocs (`size: 5, height: 2` → 2 + 1 + 2 = 5) : fer 5x5x5, or 7x7x7, diamant 11x11x11, émeraude 15x15x15, netherite 31x31x31 — le bloc est caché sous terre et les raiders creusent jusqu'à lui. Une nouvelle hauteur s'applique aux nouvelles protections. Plus : [comment marchent size et height](CONFIG.fr.md#comment-marchent-size-et-height).

### Corrections

Les mines copie (`/ibmine create <nom> copy`) de toute forme se remplissent maintenant avec `reset-percent` : seuls les vrais blocs de la forme comptent, pas l'air et les vides autour.


## Nouveautés de la 1.2.1

Remplacez le jar et redémarrez le serveur. Les sections `top-rewards` et `private-blocks` s'ajoutent seules à la fin de `config.yml` ; vos réglages restent.

<p align="center"><img src="images/headers/new-1.2.1.png" alt="Nouveautés de la 1.2.1" width="900"></p>

### Protections par bloc (WorldGuard)

Un joueur pose un bloc de protection (par défaut un bloc fabriqué de fer, d'or, de diamant, d'émeraude ou de netherite) et une région WorldGuard dont il est propriétaire apparaît autour. Cela marche seulement dans les mondes indiqués, et chaque carte a ses réglages : anarchie — raids et explosions ; survie — protections loyales et permanentes (modèle prêt, désactivé par défaut).

| Bloc | Taille | Solidité | Prix en boutique |
|---|---|---|---|
| Bloc de fer | 5x5x5 | 1 | 5,000 |
| Bloc d'or | 7x7x7 | 1 | 10,000 |
| Bloc de diamant | 11x11x11 | 2 | 25,000 |
| Bloc d'émeraude | 15x15x15 | 3 | 50,000 |
| Bloc de netherite | 31x31x31 | 5 | 150,000 |

<p align="center"><img src="images/gallery/1.2.1-privates.png" alt="Privates" width="900"></p>

<p align="center"><img src="images/gallery/1.2.1-privat-menus.png" alt="Private menus" width="900"></p>

- Un hologramme au-dessus du bloc : type, propriétaire, taille, solidité en cœurs, anti-raid, ID.
- Accroupi en posant — bloc normal. Dans votre propre protection le bloc est toujours normal (vous pouvez construire avec). `/privat toggle` — désactiver pour vous.
- Priorité 10 : les protections tiennent dans de grandes zones de priorité plus basse et n'empiètent jamais sur d'autres protections ou régions de priorité 10+ (spawn, hub).
- Solidité : chaque explosion près du bloc retire 1. À zéro le bloc disparaît (pas de drop) et la protection aussi. Le bloc lui-même ne peut pas exploser, être poussé par un piston ou pris par un wither.
- Raid : le propriétaire et les membres reçoivent un titre, un son et un message avec les coordonnées ; pendant 2 minutes après le dernier coup on ne peut ni retirer, ni réparer, ni protéger par bouclier.
- Bouclier anti-raid `/privat shield <heures>` payant : les explosions n'abîment pas la protection ; délai entre boucliers.
- Protection cachée `/privat hide` contre des rubis : seuls le propriétaire et les membres voient l'hologramme et les infos.
- Effets dans votre protection pendant 1 heure : invisibilité et résistance contre des rubis ; célérité, vitesse, régénération, vision nocturne contre de l'argent.
- Réparation et amélioration de solidité contre de l'argent ; tout l'argent va au trésor.
- Un message quand vous entrez dans votre protection ou en sortez (celles des autres ne sont pas trahies).
- `/phome [n]` — téléportation vers votre protection (5 s sans bouger, depuis les mondes autorisés) ; `/privat sethome` — le point.
- `/privat shop` — acheter des blocs de protection (par exemple au hub anarchie avec l'argent de l'anarchie) ; admins : `/privat give`.
- Clic sur le bloc — un menu (les joueurs Bedrock ont un formulaire).

```yaml
private-blocks:
  command: privat
  home-command: phome
  maps:
    anarchy:
      worlds: [anarchy]
      explosions-break-blocks: true      # raids
      damaged-by: [TNT, CREEPER, END_CRYSTAL, WITHER, ...]
      shield: {price-per-hour: 2000, max-hours: 12, cooldown-hours: 24}
      hide: {currency: rubies, price: 100}
      home: {from-worlds: [anarchy_hub], warmup-seconds: 5}   # exemple
      shop: {worlds: [anarchy_hub], pay-map: anarchy}          # exemple
    survival:
      enabled: false                     # activez pour des protections loyales
      worlds: [survival]
      explosions-break-blocks: false
      damaged-by: []                     # permanentes
      flags: {pvp: deny, tnt: deny}
```

### Logo au démarrage

Au démarrage la console affiche le logo IB Economy dans un cadre : version, serveur, stockage, monnaies, fonctions actives et temps de démarrage. `startup-banner: false` — une seule ligne courte.

### Récompenses du top de la semaine et du mois

Tous les 7 jours, les trois joueurs qui ont le plus gagné sur une carte reçoivent des prix : 5000, 3000 et 1000. Tous les 30 jours — le top du mois (15000, 9000, 3000). L'argent vient du trésor (taxes, frais, transferts entre cartes...), donc les prix ne créent pas d'argent nouveau.

- « Gagné » = revenus du jeu : ventes, métiers, mobs et minerais, bonus quotidien, loterie, primes, intérêts, parrainages. L'argent envoyé par d'autres joueurs ne compte pas, une place ne s'achète donc pas avec des virements. `by: balance` — classer plutôt par le solde en fin de période.
- Chaque carte a son propre top et ses prix (Survival, Anarchy, Virus séparément). `maps` — quelles cartes (vide = toutes), `skip-maps` — lesquelles ignorer (hub).
- Si le trésor contient moins que le prix, le prix est réduit à ce qu'il y a. `from-treasury: false` — prix en argent nouveau.
- Les gagnants sont annoncés dans le chat et sur Discord ; chacun reçoit un message personnel. `commands` — commandes en plus par place (grade, objet).
- Autant de places que de nombres dans `rewards` ; vous pouvez ajouter vos périodes (par exemple `day: {days: 1, ...}`).
- La première période commence au démarrage du serveur en 1.2.1 ; le premier versement hebdomadaire, 7 jours plus tard.
- Les admins avec `ibeconomy.top.exempt` et les joueurs cachés ne sont pas dans le top.

```yaml
top-rewards:
  enabled: true
  by: earned            # earned | balance
  from-treasury: true
  maps: []              # vide = toutes les cartes
  skip-maps: [hub]
  periods:
    week:
      days: 7
      rewards: [5000, 3000, 1000]   # 1re, 2e, 3e place ; plus de nombres = plus de places
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:
        - ["lp user %player% parent addtemp top1 30d"]   # 1re place
```

Commandes : `/toprewards` — périodes, prix et temps restant (tous) ; `/toprewards payout week` — verser les prix de la semaine maintenant et lancer une nouvelle semaine (admin). Placeholder : `%ibeco_toprewards_week_left%` — temps avant le versement hebdomadaire.

### Mettre de l'argent dans le trésor

`/treasury add <montant> [monnaie] [carte]` — un admin met de l'argent dans le trésor, par exemple pour les premiers prix ou pour des tests. Les joueurs ne peuvent pas. Exemple : `/treasury add 20000 dollars anarchy`. Le trésor des monnaies globales s'affiche maintenant « tout le serveur » au lieu de « - ».


## Nouveautés de la 1.2.0

Remplacez le jar et redémarrez le serveur. Les 13 nouvelles sections sont ajoutées toutes seules à la fin de `config.yml` ; vos réglages restent. Tout se désactive avec `enabled: false`. **Désactivé par défaut :** gains, impôt sur le revenu, codes promo. Le reste est actif mais ne fait rien tant que vous ne l'avez pas configuré (routes, régions, objectifs).

<p align="center"><img src="images/headers/new-1.2.0.png" alt="Nouveautés de la 1.2.0" width="900"></p>

### Saisons et panthéon

La remise à zéro d'une carte reste une seule commande : `/ibeconomy reset dollars anarchy 0` (ou `all` pour toutes). Désormais, avant la remise à zéro :

- une sauvegarde de **tous** les soldes est faite (`backups/`, restaurer avec `/ibeconomy restore <fichier>`) ;
- le classement de la carte (`seasons.keep-top`, 10 par défaut) est enregistré comme saison — saison 1, 2, 3...

Anciens classements : `/halloffame anarchy` (dernière saison), `/halloffame anarchy 2` ou `/baltop anarchy season 1`. Placeholders : `%ibeco_season_anarchy%` (numéro de la dernière saison), `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%` (classement de la dernière saison).

### Déplacer de l'argent entre cartes

`/mapmoney` affiche les routes ouvertes et les frais. `/mapmoney survival 5000` déplace 5000 de votre carte actuelle vers Survival, `/mapmoney anarchy virus 5000` — depuis n'importe quelle carte. Les frais vont au trésor.

```yaml
map-transfer:
  no-return: true     # après Anarchy → Survival, le joueur ne pourra plus jamais faire Survival → Anarchy
  once: false         # true — chaque route une seule fois
  min: 100
  daily-limit: 0      # 0 — pas de limite
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: anarchy, to: virus, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" — n'importe quelle carte
```

Pas de route — pas de transfert. Avec `no-return: true`, l'argent ne peut pas faire d'allers-retours : qui a fait Anarchy → Survival ne peut plus faire Survival → Anarchy.

### Marché des régions (WorldGuard)

Nécessite WorldGuard 7. Créez une région comme d'habitude (`//wand`, `/rg define house1`) et mettez-la sur le marché :

- `/realty add house1 sale 50000` — vente définitive ;
- `/realty add house1 rent 5000 7` — location de 7 jours pour 5000 (prolonger : `/realty extend house1`) ;
- `/realty add house1 sale 50000 rubies` — dans une autre monnaie.

Le prix est dans l'argent de la carte de la région : une maison sur Virus se paie avec l'argent de Virus (y déplacer de l'argent : `/mapmoney`). Joueurs : `/realty` — menu, `/realty list` — liste dans le chat avec **[Acheter]** / **[Louer]**, `/realty buy|rent|extend <région>`, `/realty my`, `/realty info <région>`, `/realty sell <région>` (revendre pour `sell-back-percent`, 50 % par défaut), `/realty tp <région>`. Dans la région, le nom peut être omis.

L'acheteur devient propriétaire de la région dans WorldGuard (les membres sont retirés). À la fin de la location, la région redevient libre ; `warn-hours` (24) avant, le propriétaire reçoit un rappel. `max-owned` — régions par joueur (3). Admin : `/realty free <région>` — expulser, `/realty remove <région>` — retirer du marché. L'argent va au trésor.

<p align="center"><img src="images/screenshots/39-realty-house.png" alt="/realty add house1 sale 50000" width="640"><br><sub>/realty add house1 sale 50000</sub></p>

<p align="center"><img src="images/screenshots/41-realty-menu.png" alt="/realty" width="380"><br><sub>/realty</sub></p>

<p align="center"><img src="images/screenshots/40-realty-list-info.png" alt="/realty list · /realty info house1" width="600"><br><sub>/realty list · /realty info house1</sub></p>

### Gains : monstres et minerai

`earnings.enabled: true` — de l'argent pour tuer des monstres et miner du minerai, prix dans `mobs` et `ores`. Versé une fois par minute en une ligne d'historique ; la barre d'action affiche `+2 (zombie)`.

- `maps` — où cela paie (vide — partout), `disabled-maps` — jamais (Survival par défaut) ;
- `ores-only-in-mines: true` — le minerai ne paie que dans les mines ;
- anti-abus : rien pour les monstres de spawner et d'œuf, les blocs posés par les joueurs, le toucher de soie, le mode créatif ; `hourly-cap` (2000) — maximum par heure ;
- fermes à monstres : `chunk-kill-limit` (30) monstres par chunk toutes les `chunk-window-minutes` (10) minutes — une ferme ou le grind AFK au même endroit cesse vite de payer, la chasse normale paie ; les monstres d'élevage, golems et slimes divisés ne paient pas non plus ;
- `vip-bonus-percent` pour `ibeconomy.earn.vip`.

Le minerai et le butin des monstres se vendent avec `/sell` (section `sell`, prix par carte dans `prices.yml`) ou aux panneaux `[Sell]`.

### Mines qui se remplissent

Une zone qui se remplit de minerai toute seule — par exemple une mine dans le hub anarchie.

1. Sélectionnez la zone comme vous voulez : `/ibmine wand` donne une hache en or (clic gauche sur un bloc — coin 1, clic droit — coin 2) ; ou la hache WorldEdit `//wand` — sa sélection est reprise toute seule ; ou `/ibmine pos1` et `/ibmine pos2` (le bloc regardé) si vous n'utilisez pas de hache ;
2. `/ibmine create hub` — la mine standard au minerai mélangé de `mines.default-blocks` dans config.yml (pierre, charbon, fer, or, diamants) ;
   `/ibmine create iron iron_ore` — que du fer, 100 % ; `/ibmine create ores iron_ore gold_ore` — moitié-moitié ; `/ibmine create mix stone:70 iron_ore:30` — vos propres parts ; minerais de mods aussi : `/ibmine create rubies modid:ruby_ore` ;
3. `/ibmine set hub diamond_ore 10`, `/ibmine unset hub coal_ore` — changer le contenu plus tard (poids = part) ;
4. `/ibmine interval hub 15` — remplir toutes les 15 minutes, `/ibmine percent hub 70` — ou à 70 % miné ;
5. `/ibmine reset hub`, `/ibmine info hub`, `/ibmine list`, `/ibmine delete hub`.

Exemples — un minerai par mine (sélectionnez une nouvelle zone avant chacune ; le premier mot après `create` est le nom) :

```
/ibmine create iron iron_ore
/ibmine create gold gold_ore
/ibmine create emerald emerald_ore
/ibmine create diamond diamond_ore
/ibmine create diamondblock diamond_block
/ibmine create iron2 stone:70 iron_ore:30
/ibmine interval iron 15
```

**Mode copie — une mine construite à la main.** Placez les blocs comme vous voulez (n'importe lesquels, de mods aussi), sélectionnez la zone et faites `/ibmine create hub copy`. Le plugin mémorise chaque bloc exactement à sa place, et chaque remplissage remet la même image : minerai aux mêmes endroits, pierre aux mêmes endroits. Design modifié ? Reconstruisez et faites `/ibmine copy hub` — le nouvel aspect est enregistré. La copie est dans `mines/<nom>.copy`. Seuls les blocs sont enregistrés, pas le contenu des coffres. `/ibmine set` ne s'applique pas aux mines copie.

Seuls les admins (`ibeconomy.mine.admin`, op) créent des mines — dans les mains d'un joueur la hache ne fait rien.

Les joueurs à l'intérieur sont remontés en haut. Les mines sont dans `mines.yml`. Placeholders : `%ibeco_mine_hub_reset%` (temps avant remplissage), `%ibeco_mine_hub_left%` (% restant).

<p align="center"><img src="images/screenshots/43-mine-mixed.png" alt="/ibmine create hub" width="640"><br><sub>/ibmine create hub</sub></p>

<p align="center"><img src="images/screenshots/44-mine-diamond-blocks.png" alt="/ibmine create diamondblock diamond_block" width="640"><br><sub>/ibmine create diamondblock diamond_block</sub></p>

<p align="center"><img src="images/screenshots/45-mine-info.png" alt="/ibmine info diamondblock" width="600"><br><sub>/ibmine info diamondblock</sub></p>

### Impôt sur le revenu

`income-tax.enabled: true`, `percent: 5` — 5 % des revenus choisis vont au trésor. `types` — quels revenus : `EARN, SELL, SIGN_SELL` par défaut ; aussi `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, INTEREST`... `min-income`, `disabled-maps`. Exonéré : `ibeconomy.tax.exempt`.

### Objectifs du serveur (financement participatif)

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

Ou directement en jeu, sans config.yml : `/goal create fountain 100000 Fontaine du spawn`, puis `/goal addcmd fountain broadcast La fontaine est construite !` (enregistré dans `goals.yml` ; `/goal delete fountain` le supprime).

`/goal` — barres de progression, `/goal give fountain 500` — participer. Objectif atteint : tout le monde reçoit un message et les commandes s'exécutent. `/goal reset fountain` — recommencer. Placeholders : `%ibeco_goal_fountain_percent%`, `_collected`, `_target`, `_left`, `_name`, `_mine` (+ `_formatted`/`_short`).

### Parrainage

Un nouveau tape `/referral <parrain>` dans ses `claim-within-minutes` (60) premières minutes. Après `required-minutes` (120) de jeu, les deux sont récompensés : `reward-referrer` (500) et `reward-invitee` (250), plus `commands`. Les comptes d'une même IP ne peuvent pas se parrainer (`block-same-ip`) ; jusqu'à `max-per-player` (20) filleuls comptent par joueur. `/referral` — combien vous avez invité. Placeholders : `%ibeco_referrals%`, `%ibeco_referrals_paid%`.

### Assurance

`/insurance` — état et prix, `/insurance buy 7` — s'assurer 7 jours (`price-per-day` 100, jusqu'à `max-days` 30). Tant que vous êtes assuré, la mort ne coûte pas d'argent (section `death-loss`) ou moins — `cover-percent`. Placeholders : `%ibeco_insurance%` (temps restant), `%ibeco_insured%`.

### Prêts entre joueurs

- `/lend Steve 1000 10 7` — proposer à Steve 1000 à 10 % pour 7 jours (il rend 1100) ;
- `/lend accept` · `/lend deny` — l'emprunteur répond (2 minutes) ;
- `/lend` — mes dettes et qui me doit, `/lend repay [numéro] [montant]` — rembourser, aussi en plusieurs fois.

Après l'échéance, la dette est prélevée automatiquement sur l'argent de l'emprunteur (ce qu'il y a), et tant qu'elle n'est pas réglée il ne peut pas envoyer d'argent. Limites : `max-active-per-borrower` (3 — impossible d'emprunter à 30 personnes), `max-percent` (30), `max-days` (14), `min-amount`, `max-amount`. Placeholders : `%ibeco_debt%`, `%ibeco_lent%`.

<p align="center"><img src="images/screenshots/42-insurance-loans.png" alt="/insurance buy 30 · /lend · /lend repay" width="600"><br><sub>/insurance buy 30 · /lend · /lend repay</sub></p>

### Protection anti-multicomptes

Le plugin retient les dernières IP de chaque joueur. Quand de l'argent ou des objets passent entre comptes venus de la même IP (`/pay`, `/trade`, `/lend`, `/referral`) :

- `mode: notify` (par défaut) — ça passe, les admins avec `ibeconomy.protection.alerts` reçoivent un message ;
- `mode: block` — c'est refusé.

`checks` — quoi vérifier. Non vérifié : `ibeconomy.alts.bypass`. Chaque cas va dans `admin-actions.log`.

### Codes promo (prêts, désactivés)

```yaml
promo-codes:
  enabled: true
  codes:
    START2027: {amount: 500, uses: 100, per-player: 1, expires: "2027-01-31"}
```

`/promo START2027`. Un code peut aussi avoir `currency`, `permission` et `commands`.

### Menus Bedrock

Avec Geyser + Floodgate, les joueurs sur téléphone et console voient chaque menu du plugin — banque, `/pay`, classement, boutiques, régions, menu admin — comme un formulaire à boutons. Rien à configurer ; sans Floodgate, rien ne change. Désactiver : `bedrock-menus.enabled: false`.

## Nouveautés de la 1.1.5

Remplacez le jar et redémarrez le serveur. La nouvelle section `join-message` est ajoutée à `config.yml` automatiquement et est **activée**.

- **Accueil à la connexion.** Quand un joueur se connecte (avec AuthMe — après `/login`), il voit sa tête dessinée en blocs et à côté : l'argent sur chaque carte, les rubis et autres monnaies globales, l'épargne en banque, sa place dans le top, un prêt en cours, la récompense du jour et les boutons **[Banque] [Récompense] [Historique]**. Le texte suit `language`, dans les 10 langues.
- **Les cartes sans argent sont ignorées.** `hide-maps` (par défaut `hub, lobby, spawn`) n'apparaissent jamais, `maps` choisit les cartes à la main, `hide-empty-maps: true` ignore les cartes où le joueur n'a rien.
- **Tête :** une image 8×8 depuis `head.url` (mc-heads.net par pseudo). Si elle ne se charge pas, le visage de Steve s'affiche ; `head.enabled: false` — texte seul.
- **Récompense du jour sur la bonne carte.** Dans le hub, `/daily` affiche des boutons de cartes et le joueur choisit où va la récompense ; `/daily <carte>` l'envoie directement. Hub : `daily.hub-maps` (par défaut `hub, lobby, spawn`) ; cartes autorisées : `daily.reward-maps` (vide — toutes les cartes de `world-groups`).
- `/ibeconomy welcome [joueur]` — voir l'accueil sans se reconnecter.
- **Nouveaux placeholders :** `%ibeco_balances%` / `%ibeco_balances_<monnaie>%` — l'argent de chaque carte sur une ligne (`Survival: $12,450 · Anarchy: $3,120`), `%ibeco_bank%` / `%ibeco_bank_<carte>%` — épargne en banque. `%ibeco_balances%` marche aussi avec `join-message.enabled: false`. Cartes : `join-message.maps` (vide — toutes les cartes de `world-groups`) sans `join-message.hide-maps` ; noms tirés de `group-names` ; les cartes à 0 sont aussi affichées.

<p align="center"><img src="images/screenshots/36-join-greeting.png?v=2" alt="Accueil à la connexion" width="640"><br><sub>Accueil à la connexion</sub></p>

<p align="center"><img src="images/screenshots/37-daily-map-choice.png" alt="Dans le hub, /daily demande quelle carte reçoit la récompense" width="640"><br><sub>Dans le hub, /daily demande quelle carte reçoit la récompense</sub></p>

**Vous utilisez CMI ?** CMI accueille aussi les joueurs (`Motd: welcomeMessage` dans `plugins/CMI/config.yml`) ; au démarrage, IB Economy vous le rappelle dans la console. Gardez un seul accueil :

- celui d'IB Economy — mettez `Motd: none` dans le `config.yml` de CMI et lancez `/cmi reload` ; si `joinServer` dans `plugins/CMI/Settings/EventCommands.yml` lance `cmi ctext ...`, mettez aussi `Enabled: false` là-bas ;
- celui de CMI — mettez `join-message.enabled: false` et ajoutez des placeholders IB Economy au texte `welcomeMessage` dans `plugins/CMI/CustomText.yml`, par exemple :

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## Nouveautés de la 1.1.4

Remplacez le jar et redémarrez le serveur. `config.yml` se met à jour tout seul : dans `update-check`, l'ancien `interval-hours` devient `interval-seconds` et `github-fallback` est ajouté ; vos autres réglages restent.

- **La vérification des mises à jour marche sur plus de serveurs.** Spigot est interrogé comme le font les autres plugins ; en 1.1.2–1.1.3 la requête pouvait échouer sans bruit sur certains cœurs (par exemple Youer), et aucun avis n'apparaissait.
- **GitHub Releases en secours.** Si Spigot ne répond pas, le plugin vérifie GitHub Releases (`github-fallback: true`) ; le bouton [Télécharger] mène alors à GitHub.
- **Les erreurs sont affichées.** Si une vérification échoue, la console indique la raison une fois (code HTTP ou erreur), puis une ligne quand cela refonctionne.
- **`/ibeconomy update`** — vérifier tout de suite et voir la réponse (fonctionne même avec `enabled: false`).
- **Intervalle en secondes :** `interval-seconds` (au moins 60) : `600` = 10 minutes, `1800` = 30 minutes, `3600` = 1 heure (par défaut), `10800` = 3 heures. La vérification est activée par défaut, même si la section manque dans `config.yml`.
- **Menu admin :** les soldes d'un joueur ont un bouton **← Retour** vers la liste des joueurs, et l'historique ouvert depuis là, un bouton Retour vers les soldes.

## Nouveautés de la 1.1.2

Chaque fonction a sa propre section dans `config.yml` avec `enabled: true/false`. Après la mise à jour, les nouvelles sections sont **ajoutées automatiquement à la fin de votre config.yml** et les nouveaux textes dans `lang/*.yml`. Redémarrez complètement le serveur (pas `/reload`).

| Fonction | Section de `config.yml` | Par défaut | Commandes |
|---|---|---|---|
| Échange sécurisé : fenêtre commune pour objets et argent, les deux confirment, les objets reviennent à la fermeture ou à la déconnexion | `trade` | oui | `/trade <joueur>` |
| Panneaux de boutique façon EssentialsX : `[Buy]`, `[Sell]` (serveur) et `[Trade]` (boutique de joueur sur un coffre) | `signs` | oui | — |
| Menu `/pay` : têtes des joueurs → montant → confirmation | `pay-menu` | oui | `/pay` |
| Prix flottants pour `/sell` : baissent quand un objet est beaucoup vendu, remontent chaque heure | `sell.floating` | non | `/worth` |
| Recharge de la monnaie de don depuis le site (console uniquement) | `donations` | oui | `ibtopup` |
| Hologrammes de classement : plus riches, meilleurs gains de la semaine, du jour | `holograms` | oui | `/ibholo` |
| Page publique du classement pour les joueurs, port 8156 | `public-top` | oui | — |
| Vérification des mises à jour : la console et les admins à la connexion sont prévenus d'une nouvelle version, avec un lien de téléchargement (Spigot ; GitHub Releases si Spigot ne répond pas). À la main : `/ibeconomy update` | `update-check` | oui | — |
| Accueil à la connexion : tête, argent sur chaque carte (sans le hub), banque, top, prêt, récompense du jour et boutons. Tester : `/ibeconomy welcome` | `join-message` | oui | — |
| Graphiques du panneau web : jour, semaine, mois, six mois | `stats` | oui | panneau web |
| Import depuis CMI, XConomy, TheNewEconomy | — | — | `/ibe import cmi\|xconomy\|tne` |

**Panneaux de boutique.** Ligne 1 — `[Buy]`, `[Sell]` ou `[Trade]` ; ligne 2 — quantité ; ligne 3 — id de l'objet (`diamond`) ou `hand` (l'objet en main, avec enchantements et nom) ; ligne 4 — prix, pour `[Trade]` `B 100 : S 60` (prix d'achat et de vente). Une devise peut suivre le prix : `100 rubies`. `[Trade]` se pose sur un coffre ou un tonneau : clic droit pour y acheter, clic gauche pour y vendre, le propriétaire reçoit l'argent. Les autres joueurs ne peuvent ni ouvrir, ni casser, ni faire exploser, ni vider avec un entonnoir un coffre de boutique.

**Recharge depuis le site.** Dans votre boutique (Tebex, EasyDonate, votre site) indiquez la commande console `ibtopup {player} {amount} {payment_id}`. La boutique vend uniquement la monnaie ; grades et kits s'achètent en jeu dans `/donateshop`. Seuls la console ou RCON peuvent la lancer (`donations.console-only: true`) ; personne n'a `ibeconomy.topup`, même pas les OP. Bonus optionnel selon le montant (`donations.bonus`) et annonce dans le chat.

**Hologrammes.** Placez-vous à l'endroit voulu et lancez `/ibholo create <nom> top`, `week` ou `day`, éventuellement avec une devise et une carte : `/ibholo create spawn top dollars survival`. Aussi `move`, `delete`, `list`, `refresh`. Aucun plugin d'hologrammes requis (TextDisplay) ; enregistrés dans `holograms.yml`, actualisés chaque minute. La semaine compte depuis lundi, le jour depuis minuit ; les opérations comptées comme gains se règlent dans `holograms.earn-types`. La carte peut être n'importe laquelle, pas seulement celle où vous êtes : placez au hub un hologramme du classement Anarchy — `/ibholo create anarchy_top top anarchy` — ou changez la carte d'un hologramme existant avec `/ibholo set <nom> map <carte>` (`here` — la carte où il se trouve). Devise et carte dans n'importe quel ordre. Depuis la 1.1.3 il n'y a plus de limite : posez autant d'hologrammes de tout type que vous voulez sur n'importe quelle carte. Le nom peut être omis — `/ibholo create top` le nomme `top-1`, `top-2`, etc. ; un nom déjà pris ne déplace plus l'ancien hologramme, un nom libre est proposé. Tous les hologrammes sont actualisés chaque minute (`refresh-minutes`). Les transferts entre joueurs (`/pay`, `/trade`, panneaux `[Trade]`) ne comptent pas comme gains ; ajoutez `PAY_IN` à `earn-types` pour les compter.

**Page publique du classement.** Fonctionne seule, sans le panneau d'administration : `http://<ip-du-serveur>:8156/` — classement général, hebdomadaire et quotidien, onglets de devises et de cartes, têtes des joueurs. Ouvrez le port chez votre hébergeur pour partager le lien ; `public-top.enabled: false` la désactive.

## Nouveautés de la 1.1

Chaque fonction ci-dessous a sa propre section dans `config.yml` avec `enabled: true/false` ; une fonction désactivée n'enregistre aucune commande et ne fait rien. Après une mise à jour depuis la 1.0, les nouvelles sections **sont ajoutées automatiquement à la fin de votre config.yml** (vos réglages et commentaires restent intacts). Modifiez les valeurs puis `/ibeconomy reload`.

| Fonction | Section de `config.yml` | Par défaut | Commandes |
|---|---|---|---|
| Trésor du serveur : collecte impôts et frais, verse prix et prêts | `treasury` | oui | `/treasury` |
| Impôt sur la fortune : pourcentage sur la part au-dessus d'un seuil | `wealth-tax` | non | — |
| Taxe d'inactivité pour les joueurs absents depuis N jours | `inactive-tax` | non | — |
| Prêts avec intérêts, durée, amende de retard et blocage des virements | `loans` | non | `/loan` |
| Dépôts à terme : argent bloqué N jours à un taux plus élevé | `term-deposits` | non | `/termdeposit` |
| Annuler n'importe quelle opération par son numéro dans l'historique | `undo` | oui | `/eco undo <n°>` |
| Statistiques de l'économie : argent créé et retiré par type | `stats` | oui | `/eco stats [jours]`, panneau web |
| Perte d'argent à la mort sur les cartes choisies (au tueur, en chèque ou au trésor) | `death-loss` | non | — |
| Primes sur les joueurs | `bounty` | non | `/bounty` |
| Récompense quotidienne avec bonus de série et multiplicateurs par permission | `daily` | oui | `/daily` |
| Loterie avec une cagnotte par carte | `lottery` | non | `/lottery` |
| Pile ou face entre deux joueurs | `coinflip` | non | `/coinflip` |
| Vente d'objets au serveur, prix par carte dans `prices.yml`, limite quotidienne | `sell` | non | `/sell`, `/worth` |
| Boutique en monnaie de don depuis `shop.yml` | `donation-shop` | non | `/donateshop` |
| Paiements récurrents : loyer de terrain selon les blocs, cotisation VIP | `subscriptions` | non | `/subscriptions` |
| Pièces physiques avec registre d'émission anti-duplication | `coins` | non | `/coins` |
| Banque de clan ou de ville (tout plugin de clans via PlaceholderAPI) | `clans` | non | `/clanbank` |
| Commandes de bot Discord via DiscordSRV | `discord-bot` | non | `!balance`, `!top` |
| ActionBar et son à chaque gain | `notifications` | oui | — |
| Limite quotidienne de virements par monnaie | `pay-limit` | non | — |

Également nouveau : chèques nominatifs `/withdraw <montant> [monnaie] <joueur>` (`banknotes.personal`), noms de cartes par langue dans `group-names` (`survival_group: {en: Survival, fr: Survie}`), `network.run-global-tasks` (dans un réseau, un seul serveur calcule impôts, loterie et dépôts), `/ibe open <joueur> <menu>` pour PNJ et hologrammes (Citizens, FancyNpcs, DecentHolograms : à lancer comme commande console) et `#n°` au début de chaque ligne d'historique pour `/eco undo`.

**À ne pas confondre :** un **chèque** (`/withdraw`, depuis la 1.0, activé) est un papier d'un montant fixe, encaissé une fois d'un clic droit ; le **pile ou face** (`/coinflip`, désactivé) n'est pas un objet mais un pari 50/50 entre deux joueurs ; les **pièces physiques** (`/coins`, désactivées) sont de l'argent sous forme d'objets en or empilables (1, 10, 100). Les chèques nominatifs sont activés par défaut (`banknotes.personal: true`).

## Commandes

### Joueurs

| Commande | Alias | Effet | Permission |
|---|---|---|---|
| `/balance [joueur] [monnaie]` | `bal`, `money` | Solde sur la carte actuelle ; avec une monnaie, sur toutes les cartes | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <joueur> <montant> [monnaie]` | | Virement. Les gros montants demandent confirmation | `ibeconomy.pay` |
| `/pay * <montant>` | | Payer tous les joueurs en ligne | `ibeconomy.pay.all` |
| `/baltop [monnaie] [carte] [page] [text]` | `balancetop`, `moneytop` | Joueurs les plus riches (menu ou chat). Dans n'importe quel ordre : `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text` ; `text` — dans le chat au lieu du menu | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Accepter ou refuser les virements | `ibeconomy.paytoggle` |
| `/withdraw <montant> [monnaie]` | `banknote` | Faire un chèque | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <montant\|all>\|upgrade\|info]` | | Banque ; sans argument, ouvre le menu | `ibeconomy.bank` |
| `/exchange <de> <vers> <montant>` | `convert` | Changer des monnaies | `ibeconomy.exchange` |
| `/payrequest <joueur> <montant> [monnaie]` | `requestmoney` | Demander un paiement (boutons Payer / Refuser) | `ibeconomy.payrequest` |
| `/history [monnaie] [page]` | `transactions` | Ton historique dans un menu | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Comptes partagés : `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Commande d'une monnaie supplémentaire (définie dans son fichier) | `ibeconomy.balance` |
| `/withdraw <montant> [monnaie] <joueur>` | | Chèque nominatif : seul ce joueur peut l'encaisser | `ibeconomy.banknote.personal` |
| `/loan [take <montant>\|repay [montant\|all]]` | `credit` | Prêt | `ibeconomy.loan` |
| `/termdeposit [open <plan> <montant>\|close <n°>]` | `term` | Dépôts à terme | `ibeconomy.termdeposit` |
| `/daily` | `reward` | Récompense quotidienne | `ibeconomy.daily` |
| `/lottery [buy [nombre]]` | `lotto` | Loterie | `ibeconomy.lottery` |
| `/bounty [list\|set <joueur> <montant>\|<joueur>]` | `hunt` | Primes | `ibeconomy.bounty` |
| `/coinflip <joueur> <montant>` · `accept\|deny <joueur>` | `cf` | Pile ou face | `ibeconomy.coinflip` |
| `/sell [hand\|all\|<objet>]` · `/worth [objet]` | | Vendre des objets au serveur, voir les prix | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop` | `dshop` | Boutique de dons | `ibeconomy.shop` |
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
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Importer les soldes (CMI, XConomy et TNE depuis leur base SQLite) |
| `/ibeconomy hide\|unhide <joueur>` | Cacher un joueur du classement |
| `/ibeconomy menu` | Menu admin : joueurs → soldes, clic pour donner ou retirer ; « ← Retour » revient à la liste des joueurs |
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
| `/privat` · `info` · `add\|remove <joueur>` · `list` · `view` · `menu` · `toggle` | Protections par bloc |
| `/privat repair` · `upgrade` · `shield <heures>` · `hide` · `effects` · `shop` · `sethome` | Protection : réparer, bouclier, cachée, effets, boutique |
| `/phome [n]` · `/privat home [n]` | Téléportation vers votre protection |
| `/privat give <joueur> <type> [nombre]` · `delete` · `list <joueur>` | Admin : protections |
| `/lottery draw` | Tirer la loterie maintenant |
| `/loan info <joueur>` · `forgive <joueur>` | Voir ou annuler le prêt d'un joueur |
| `/ibeconomy open <joueur> <top\|history\|bank\|shop\|commande...>` | Ouvrir un menu pour un joueur (PNJ, hologramme, bouton) |
| `/ibholo create [nom] top\|week\|day [devise] [carte]` · `move` · `delete` · `list` · `refresh` | Hologrammes de classement de n'importe quelle carte (aussi `/ibe holo`) ; `/ibholo set <nom> map\|currency\|type\|size <valeur>` modifie un hologramme existant |
| `ibtopup <joueur> <montant> [id-paiement]` | Recharge de dons depuis la console ou un site ; un même id de paiement n'est jamais livré deux fois |
| `/ibeconomy reset ...` (1.2.0) | Avant la remise à zéro : sauvegarde de tous les soldes et classement de la carte enregistré comme saison |
| `/realty add <région> sale <prix> [monnaie] [monde]` · `add <région> rent <prix> <jours> ...` · `remove\|free <région>` | Mettre des régions WorldGuard sur le marché, les retirer, expulser |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Mines qui se remplissent |
| `/goal create <id> <montant> [nom]` · `addcmd <id> <commande>` · `clearcmd` · `delete` · `reset <objectif>` | Lancer un objectif depuis le jeu (goals.yml), ajouter des commandes, supprimer, relancer |

`/ibeconomy` s'écrit aussi `/ibe` ou `/ibeco`. Chaque action admin est écrite dans `admin-actions.log`.

<p align="center"><img src="images/screenshots/38-baltop-text.png" alt="/baltop anarchy text — le top d'une carte dans le chat" width="640"><br><sub>/baltop anarchy text — le top d'une carte dans le chat</sub></p>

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
| `ibeconomy.update.notify` | op | Prévenu à la connexion d'une nouvelle version d'IB Economy |
| `ibeconomy.topup` | personne | `ibtopup` par un joueur (seulement avec `donations.console-only: false`) ; la console n'en a jamais besoin |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | tous | Commandes joueur de la 1.2.0 et gains |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | tous | `/toprewards` (1.2.1) |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | tous | protections, `/phome` |
| `ibeconomy.privat.admin` | op | donner, supprimer, ouvrir et casser toute protection |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | personne | plus de protections : `privat.limit.5` — 5 par carte |
| Toute permission de `playtime-rewards.rewards.<nom>.permission` (exemple `ibeconomy.reward.vip`) | personne | Cette récompense de temps de jeu (avec `mode: best` la plus grande gagne) |
| `ibeconomy.earn.vip` | personne | Bonus sur l'argent des monstres et du minerai (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | personne | Non vérifié par la protection anti-multicomptes |
| `ibeconomy.realty.unlimited` | personne | Pas de limite de régions |
| `ibeconomy.referral.late` | personne | `/referral` après `claim-within-minutes` |

`ibeconomy.protection.alerts` (op) reçoit aussi les alertes multicomptes ; `ibeconomy.tax.exempt` exonère aussi de l'impôt sur le revenu.

Toutes les permissions admin de la 1.1 sont incluses dans `ibeconomy.admin`. Exemples LuckPerms : `/lp group default permission set ibeconomy.coinflip false` (désactiver une commande pour les joueurs), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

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
| `%ibeco_treasury%` · `%ibeco_treasury_<monnaie>[_<carte>]%` | Argent du trésor |
| `%ibeco_toprewards_<période>_left%` | Temps avant le versement des récompenses du top (`week`, `month`) |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Protections : nombre, limite, raid en cours |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | La protection où se trouve le joueur |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Prêt : dette, temps restant, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Dépôts à terme : nombre et total |
| `%ibeco_bounty%` | Prime sur le joueur |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Récompense quotidienne |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Loterie |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Banque du clan |
| `%ibeco_pay_left[_<monnaie>]%` | Montant encore envoyable aujourd'hui |
| `%ibeco_balances%` · `%ibeco_balances_<monnaie>%` | Argent de chaque carte sur une ligne (sans `join-message.hide-maps`) |
| `%ibeco_bank%` · `%ibeco_bank_<carte>%` | Épargne en banque |
| `%ibeco_season_<carte>%` · `%ibeco_hof_<carte>_<place>_name%` · `_value` | Saisons : dernier numéro ; classement de la dernière saison |
| `%ibeco_mine_<mine>_reset%` · `%ibeco_mine_<mine>_left%` | Mine : temps avant remplissage, % restant |
| `%ibeco_earned_hour%` | Gagné avec les monstres et le minerai cette heure |
| `%ibeco_goal_<objectif>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Objectif du serveur |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Invités, comptés |
| `%ibeco_insurance%` · `%ibeco_insured%` | Assurance : temps restant, `true/false` |
| `%ibeco_debt%` · `%ibeco_lent%` | Dû à des joueurs, dû à vous |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Régions possédées, offres libres |

Les placeholders d'argent acceptent aussi `_formatted` et `_short` à la fin.

## Configuration

**Chaque réglage est expliqué dans le [guide de configuration](CONFIG.fr.md)** — section par section, avec les valeurs par défaut : `config.yml`, fichiers de monnaies, `prices.yml` et `shop.yml`.

Une boutique de dons donne la monnaie avec une commande console, par exemple `rubies give {name} 100` ou `eco give {name} 100 rubies order:{id}`.

## Panneau web

Mets `web-panel.enabled: true` et redémarre. Le jeton est créé dans `plugins/IBEconomy/web-token.txt`. Ouvre `http://<serveur>:8765/` et saisis le jeton. Le panneau affiche seulement les données et ne peut pas modifier les soldes. Pour un accès depuis internet, place HTTPS devant (nginx, Cloudflare Tunnel) ou garde `bind: 127.0.0.1` et passe par un tunnel SSH.

**Graphiques (1.1.2).** La page de statistiques affiche des graphiques sur un jour, une semaine, un mois et six mois. La page publique du classement pour les joueurs est décrite dans « Nouveautés de la 1.1.2 ».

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
