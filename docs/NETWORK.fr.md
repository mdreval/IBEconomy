[English](NETWORK.md) · [Русский](NETWORK.ru.md) · [Українська](NETWORK.uk.md) · [Deutsch](NETWORK.de.md) · [Español](NETWORK.es.md) · **Français** · [Polski](NETWORK.pl.md) · [Português](NETWORK.pt.md) · [Türkçe](NETWORK.tr.md) · [中文](NETWORK.zh.md)

# Réseau de serveurs : le guide détaillé

Pour la version 1.5.2 et suivantes. Il vous faut ce guide si vos cartes sont sur des serveurs **différents** (le hub sur l'un, Anarchie sur un autre, Survie sur un troisième) et que les joueurs passent de l'un à l'autre via BungeeCord, Velocity ou Waterfall.

> **Toutes les cartes sur un seul serveur ? Vous n'avez besoin de rien ici.** Gardez `storage.type: sqlite` et `network.enabled: false`. MySQL est inutile, tout fonctionne avec des fichiers comme avant.

**Sommaire :** [1. Comment ça marche](#how) · [2. Ce qu'il faut](#need) · [3. La base MySQL](#mysql) · [4. Déplacer les anciennes données](#move) · [5. config.yml sur chaque serveur](#config) · [6. Fichiers identiques](#files) · [7. Démarrage et vérification](#check) · [8. Le hub sur son propre serveur](#hub) · [9. Ce qui est commun](#shared) · [Arènes et événements (1.6.0)](#v160) · [10. Sécurité](#safety) · [Sauvegarde et restauration (1.6.0)](#backup) · [11. Redis](#redis) · [12. Erreurs](#errors) · [13. Questions](#faq)

> [!TIP]
> **1.5.7.** Plusieurs hubs identiques : tout ce qui est posé dans l'un apparaît dans l'autre en un clic, même sur un autre serveur — [pas à pas](GUIDE.fr.md#editor-copy)

<a id="how"></a>
## 1. Comment ça marche

Tous les serveurs se connectent à **une seule base MySQL** et y gardent l'argent, les lots, le courrier, les commandes et les contrats. Quelqu'un met un lot en vente sur Anarchie : une demi-seconde plus tard, on le voit au hub et en Survie.

- **Rien à installer sur le proxy (Velocity, BungeeCord).** Le plugin est seulement sur les serveurs de jeu.
- Chaque carte garde son argent : les dollars d'Anarchie ne deviennent pas des dollars de Survie.
- Les objets ne changent pas de carte : ce qui est acheté à l'enchère d'Anarchie n'est donné que sur Anarchie.

<a id="need"></a>
## 2. Ce qu'il faut

1. **IB Economy 1.5.2 ou plus récent sur tous les serveurs, la même version partout.**
2. **Une base MySQL ou MariaDB** pour tout le réseau, pas une par serveur.
3. Un proxy que les joueurs utilisent déjà. Il doit transmettre les vrais UUID (Velocity : `player-information-forwarding-mode`, BungeeCord : `ip_forward: true`), sinon un joueur sera plusieurs personnes selon les serveurs.
4. Une copie du dossier `plugins/IBEconomy` de chaque serveur, par précaution.

<a id="mysql"></a>
## 3. La base MySQL : où la trouver et comment la créer

**Option A. Vos serveurs sont chez un hébergeur.** Ouvrez le panneau, la rubrique « Bases de données » (Databases, MySQL), puis « Créer ». Le panneau affiche cinq valeurs : adresse (host), port (3306 en général), nom de la base, utilisateur, mot de passe. Notez-les pour l'étape 5.

**Option B. Votre ordinateur ou un VPS.**

1. Téléchargez MariaDB Server sur le site officiel mariadb.org et installez-le. L'installation demande un mot de passe pour `root` : retenez-le.
2. Ouvrez « MySQL Client (MariaDB) » dans le menu Démarrer (sous Linux : `sudo mariadb`) et entrez le mot de passe `root`.
3. Collez ces lignes en remplaçant `YOUR_PASSWORD` par un long mot de passe à vous :

```sql
CREATE DATABASE ibeconomy CHARACTER SET utf8mb4;
CREATE USER 'ibeconomy'@'localhost' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'localhost';
FLUSH PRIVILEGES;
```

Vous obtenez une base `ibeconomy` et un utilisateur `ibeconomy` qui n'a accès qu'à elle. N'utilisez pas `root` dans le plugin.

**Aucune table à créer** : le plugin les fait au premier démarrage.

**Serveurs sur des machines différentes ?** Mettez alors l'adresse de la machine qui se connecte à la place de `localhost`. Exemple pour un serveur d'adresse interne `10.0.0.5` :

```sql
CREATE USER 'ibeconomy'@'10.0.0.5' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'10.0.0.5';
FLUSH PRIVILEGES;
```

Dans le `config.yml` de ce serveur, écrivez l'adresse de la machine de la base au lieu de `localhost`. N'ouvrez le port 3306 dans le pare-feu que pour les adresses de vos serveurs, jamais pour tout internet.

<a id="move"></a>
## 4. Déplacer les anciennes données

Réseau neuf, sans argent ? Passez cette étape.

Vous avez déjà un serveur avec des joueurs et de l'argent (fichier `data.db`) :

1. Arrêtez le serveur et copiez le dossier `plugins/IBEconomy` en lieu sûr.
2. Dans le `config.yml` de ce serveur, mettez `storage.type: mysql` et les données de la base (section `storage` de l'étape 5).
3. Démarrez le serveur et tapez :

```text
/ibe import sqlite
/ibe confirm
```

4. Redémarrez le serveur.

Tout est déplacé : soldes, historique, dépôts, prêts, protections, progression des quêtes. Soit tout passe, soit rien. L'ancien fichier reste à côté sous le nom `data.db.moved-to-mysql`. Si un joueur a déjà de l'argent dans MySQL, le plus grand solde reste.

Les lots, le courrier, les commandes et les contrats se déplacent seuls au premier démarrage avec `network.enabled: true`. Leurs anciens fichiers restent dans `data/` avec la fin `.moved-to-mysql`.

**Vous divisez un serveur en plusieurs ?** Déplacez d'abord les données comme ci-dessus, puis répartissez les mondes. Ne renommez pas les cartes dans `world-groups` : l'argent est enregistré sous le nom de la carte.

<a id="config"></a>
## 5. config.yml sur chaque serveur

**La section `storage` est identique partout :**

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

**Les sections `network` et `world-groups` diffèrent.** Un exemple prêt pour trois serveurs.

Le serveur du **hub** :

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

Le serveur d'**Anarchie** :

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

Le serveur de **Survie** :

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

Les deux règles principales :

- **Chaque serveur a son propre `server-name`.** Deux noms identiques sont une erreur, signalée dans la console.
- **`world-groups` liste toutes les cartes du réseau sur chaque serveur, mais les mondes seulement là où ils sont.** `[]` veut dire « cette carte existe, mais sur un autre serveur ». Peu importe donc que les mondes s'appellent tous `world`.

Laissez `run-global-tasks: true` partout. Taxes, loterie et wipe sont quand même faits par un seul serveur : ils se mettent d'accord seuls, et s'il s'arrête, un autre prend le relais. `false` ne sert que pour un serveur qui ne doit jamais le faire.

<a id="files"></a>
## 6. Fichiers identiques sur tous les serveurs

Réglez un serveur, puis copiez sur les autres :

| Dossier ou fichier | Copier ? |
|---|---|
| `currencies/` | **Toujours.** Les monnaies doivent être les mêmes |
| `lang/`, `group-names` dans `config.yml` | Oui, pour que les cartes aient le même nom partout |
| `shops/prices.yml`, `shops/exchange-market.yml` | Oui, si le hub montre le marché de cette carte |
| `shops/shop.yml` | Oui, si la boutique de dons s'ouvre aussi au hub |
| `game/contracts.yml`, `shops/live-auction.yml` | Nécessaires sur le serveur de leur carte ; le hub les montre sans fichiers |
| `clans/clans.yml`, `game/ranks.yml`, `game/stickers.yml` | Oui : clan, privilèges et stickers du joueur valent pour tout le réseau |
| `pvp/arenas.yml` | Non : il contient les coordonnées des arènes dans le monde de son serveur |
| le reste de `pvp/`, le dossier `events/` | Possible, mais vérifiez ensuite « Où ça marche » sur chaque serveur |
| `holograms/`, `cases/`, `game/mines/` | Non : hologrammes, caisses et mines sont dans le monde de leur serveur |
| `data/`, `data.db` | **Ne les copiez jamais** |
| `economy/`, `land/`, `interface/`, `shops/sell.yml` et les autres fichiers de section ([liste](CONFIG.fr.md#config-files)) | Oui, mêmes règles sur tous les serveurs. `admin/web-panel.yml` : deux serveurs sur une même machine ont besoin de ports différents |
| `config.yml` | Possible, puis corrigez `server-name` et `world-groups` |

<a id="check"></a>
## 7. Démarrage et vérification

1. **Redémarrez tous les serveurs** (`/ibe reload` ne suffit pas pour le réseau).
2. Tapez `/ibe network` sur n'importe lequel. Tous doivent apparaître :

```text
/ibe network

Server network: 3 running (messages: database)
● hub (this server) — v1.6.0, players: 4, maps: hub
● anarchy — v1.6.0, players: 21, maps: anarchy
● survival — v1.6.0, players: 17, maps: survival
Shared jobs (taxes, lottery, wipe) are done by another server.
```

3. Tapez `/ibe doctor` : il vérifie noms, versions, monnaies et cartes de tous les serveurs et dit quoi corriger.
4. Essayez à la main, deux minutes suffisent :
   - sur Anarchie : `/eco give VotreNom 100`, allez au hub, `/balance dollars` montre cet argent ;
   - sur Anarchie, mettez un lot avec `/ah sell 10`, au hub ouvrez `/ah anarchy` : le lot est là ;
   - achetez-le au hub avec un deuxième joueur et allez sur Anarchie avec lui : l'objet attend dans `/ibmail`.

<a id="hub"></a>
## 8. Le hub sur son propre serveur

Le hub n'a pas besoin des mondes d'Anarchie. Depuis le hub, un joueur peut :

- voir l'enchère, les commandes, le marché et les contrats de toute carte : `/ah anarchy`, `/contracts anarchy` ;
- acheter et enchérir : l'argent part du solde de cette carte, l'objet va dans le courrier de cette carte ;
- enchérir en direct (`/bid`), même si la vente a lieu sur un autre serveur.

On remet les objets d'un contrat ou d'une commande seulement sur la carte elle-même. Le prix attend que le joueur y aille et est donné tout seul.

Les hologrammes du hub pour des cartes d'autres serveurs se posent comme d'habitude :

```text
/ibholo create ct contracts anarchy
/ibholo create la liveauction
/ibholo create ah auction anarchy
/ibholo create tops tops anarchy
```

<a id="shared"></a>
## 9. Ce qui est commun et ce qui ne l'est pas

| Commun à tout le réseau | Propre à chaque serveur |
|---|---|
| Soldes, trésor, historique, classements | Réglages et fichiers |
| Enchères, courrier `/ibmail`, colis, historique des prix | Blocs de protection, régions de maisons |
| Commandes d'achat `/orders` | Boutiques à panneaux et coffres |
| Contrats et enchère en direct | Coffres de vente |
| Prix du marché, prix variables de `/sell` et des menus | Marchands (PNJ) et leur stock |
| Cadeaux, prix, boosters globaux | Hologrammes, statues, caisses, machines à sous |
| Dépôts, prêts, loterie, objectifs, quêtes, succès | Mines |
| Joueurs gelés, messages à un joueur d'un autre serveur | Inventaires (le plugin n'y touche pas) |
| Clans, leur banque, stock et tags | |
| Bases, tâches, boosters, guerres, alliances et points des clans (payés et comptés une seule fois) | |
| Victoires en arène et en duel, stickers (1.6.0) | Arènes, événements de carte, coursier, pièges (1.6.0) |

<a id="v160"></a>
### Arènes, duels et événements de carte en réseau (1.6.0)

Tout cela se passe dans un monde, donc on le règle sur le serveur de sa carte. Cochez la carte dans « Où ça marche » de `/ibe editor` sur ce serveur précis. Rien à cocher dans le hub.

| Fonction | Sur quel serveur la régler | Ce que tout le réseau partage |
|---|---|---|
| Arènes PvP et duels | où se trouve l’arène. On ne peut défier qu’un joueur du même serveur | victoires, tops des combattants, argent |
| Largage, marchand secret, concours, boss, coffre de la mort | où sont les mondes de la carte | les récompenses vont sur le solde de cette carte |
| Coursier | où sont les mondes de la carte | le nombre de colis pris aujourd’hui |
| Mode combat, objets de combat, piège | sur chaque serveur qui en a besoin | protection des débutants et choix de `/pvp on` · `/pvp off` |
| Stickers | le même `game/stickers.yml` partout | packs achetés et sticker porté |

**Une carte sur deux serveurs (anarchy-1 et anarchy-2) ?** Un seul des deux lance l’événement prévu, l’autre attend. Chacun a ses propres arènes.

Placez les hologrammes d’événements sur le serveur de la carte : le hub ne voit pas ce qui se passe sur un autre serveur.

<a id="safety"></a>
## 10. Sécurité

- **Un lot ne peut pas être acheté deux fois.** Un lot, une lettre, un prix ou une enchère sort de la base en une seule action, et un seul serveur y arrive. Le deuxième acheteur est remboursé aussitôt.
- **Le même argent ne peut pas être dépensé deux fois**, même sur deux serveurs à la même seconde.
- **La base ne répond pas** : rien ne se conclut (« La base de données du réseau ne répond pas »), argent et objets restent au joueur. Un objet en route vers le courrier attend dans `data/network-outbox.txt` et arrive au retour de la base. Ne supprimez pas ce fichier.
- **Un serveur est tombé** : ses lots et contrats sont saufs, un autre serveur termine l'enchère en direct.
- Ne montrez le mot de passe de la base à personne. Retirez-le quand vous partagez `config.yml` ou une capture.
- Sauvegardez la base, par exemple une fois par jour :

```text
mysqldump -u ibeconomy -p ibeconomy > ibeconomy-backup.sql
```

- **Mettez le plugin à jour sur tous les serveurs ensemble** : arrêtez-les, remplacez le fichier, démarrez.
- Si un plugin transporte les inventaires entre serveurs, réglez-le pour que les objets d'Anarchie n'arrivent pas en Survie. IB Economy ne surveille pas les inventaires des autres plugins.

<a id="backup"></a>
### Sauvegarde et restauration en réseau (1.6.0)

- **Une sauvegarde de la base seule suffit.** Elle contient aussi une copie récente des fichiers de chaque serveur : la table `ibeco_files`, sans mots de passe. Chaque serveur a sa propre copie, dont le nom commence par `server-name`. [En détail](GUIDE.fr.md#mysql-files)
- **`/ibe backup`** enregistre toute la base commune et les fichiers du serveur où vous le tapez.

**Restaurer tout le réseau depuis une copie complète**

1. Sur le serveur qui a la copie, tapez `/ibe restore full-….zip` puis `/ibe confirm`.
2. Arrêtez **tous** les serveurs.
3. Démarrez d’abord ce serveur et attendez dans la console la ligne `Restore: the database was brought back`.
4. Démarrez les autres. La base est restaurée pour tout le réseau, les fichiers seulement sur le premier serveur.

**Le dossier du plugin d’un serveur est perdu**

1. Installez le plugin, remplissez `storage`, `network` et `world-groups` dans `config.yml`, démarrez le serveur.
2. `/ibe restore mysql` montre les copies. Prenez celle qui commence par le nom de ce serveur : `/ibe restore mysql anarchy-1a2b3c`, puis `/ibe confirm`.
3. Redémarrez seulement ce serveur, les autres peuvent continuer.

<a id="redis"></a>
## 11. Faut-il Redis ?

Non. Par défaut (`sync: database`), les serveurs apprennent les nouvelles par la même base en une demi-seconde. Redis le fait instantanément et sert à un grand réseau qui l'a déjà :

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

Le réglage doit être le même partout. MySQL reste nécessaire. Si Redis ne répond pas au démarrage, le plugin passe seul par la base et le signale.

<a id="errors"></a>
## 12. Erreurs fréquentes

| Ce que vous voyez | Cause et solution |
|---|---|
| `/ibe network` ne montre que ce serveur | Bases différentes. Comparez `host`, `database` et `table-prefix`, redémarrez les deux |
| `Access denied for user` | Mauvais utilisateur ou mot de passe, ou utilisateur créé pour une autre adresse (étape 3) |
| `Communications link failure`, `Connection refused` | Base arrêtée, mauvaise adresse ou port fermé par le pare-feu |
| « DEUX SERVEURS ONT LE MÊME server-name » | Donnez des noms différents et redémarrez |
| « network.enabled est true, mais storage.type n'est pas mysql » | Mettez `storage.type: mysql` sur ce serveur |
| `/ibe doctor` : une carte manque dans world-groups | Ajoutez la ligne `nom_de_carte: []` |
| Un joueur a un argent différent selon le serveur | Le proxy ne transmet pas les UUID, ou `currencies/` diffèrent |
| Le port 8156 ou 8765 est occupé | Deux serveurs sur un ordinateur. Mettez un autre `port` dans `public-top` et `web-panel`, ou coupez-les sur les autres |
| L’arène, la caisse ou le boss n’apparaît pas | La carte est cochée sur le mauvais serveur. Cochez-la dans « Où ça marche » là où sont les mondes de cette carte |
| Les votes n'arrivent pas | Votifier doit envoyer le vote à un seul serveur, n'importe lequel : la récompense va là où est le joueur |

<a id="faq"></a>
## 13. Questions

**La même carte sur deux serveurs (anarchy-1 et anarchy-2) ?** Oui : des `server-name` différents et le même nom de carte. Argent, enchères et contrats seront communs.

**La base peut-elle être sur le même ordinateur que les serveurs ?** Oui, c'est le plus simple : `host: localhost`.

**Une petite machine suffit-elle ?** Oui. Le plugin n'écrit dans la base que lors des transactions.

**Comment revenir à un seul serveur ?** Gardez `storage.type: mysql` et `network.enabled: true` sur ce serveur, tout continue. Si vous coupez simplement `network`, les lots et le courrier restent dans la base et ne se voient plus en jeu.

**Certains serveurs peuvent-ils rester à part ?** Oui, n'y activez pas `network` et ne leur donnez pas cette base.
