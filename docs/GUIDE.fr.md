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
| [Installation](#installation) · [Migration](#moving-in) | **7. [Boutique de régions](#region-shop)** | [Top](#top) · [Hologrammes](#holograms) · [Accueil](#join-greeting) |
| [Qui gère l'argent](#economy-provider) · [Réseau](#network) | **8. [Trésor et impôts](#treasury-and-taxes)** | [Top public](#public-top) · [Bedrock](#bedrock) · [Placeholders](#placeholders) |
| **2. [Monnaies et cartes](#currencies-and-maps)** | [Trésor](#treasury) · [Impôts](#taxes) · [Perte à la mort](#death-loss) | **12. [Protection et outils admin](#protection-and-admin)** |
| [Monnaies](#currencies) · [Cartes](#maps) · [Change](#exchange) | **9. [Jeux et communauté](#games-and-community)** | [Anti-doubles comptes](#alt-protection) · [Annulation et stats](#undo-and-stats) |
| [Argent entre cartes](#map-transfer) · [Saisons](#seasons) | [Primes](#bounties) · [Loterie](#lottery) · [Objectifs](#server-goals) | [Sauvegardes](#backups) · [Mises à jour](#update-check) |
| **3. [Payer et échanger](#paying-and-trading)** | **10. [Boutiques et dons](#shops-and-donations)** | **13. [Discord et panneau web](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Panneaux](#signs) · [Comptes](#shared-accounts) | [Boutique de dons](#donation-shop) · [Recharge](#website-top-up) | **14. [Langues, commandes, API](#languages-and-api)** |
| **4. [Banque et outils financiers](#bank-and-money-tools)** | [Abonnements](#subscriptions) | **15. [Marchands (PNJ)](#traders)** |
| [Banque](#bank) · [Billets](#banknotes) · [Prêts](#loans) · [Assurance](#insurance) | | [Boutique](#trader-shop) · [Fenêtre du villageois](#trader-merchant) · [Employés](#trader-clerks) |
| **5. [Gagner de l'argent](#earning-money)** | | **16. [Coffres et totems](#cases)** |
| [Temps de jeu](#playtime-reward) · [Quotidienne](#daily-reward) · [Mobs et minerai](#mobs-and-ore) | | [Clés](#case-keys) · [Prix](#case-prizes) · [Totems](#totems) |
| [Mines](#mines) · [/sell](#sell) · [Récompenses du top](#top-rewards) | | **17. [Casino](#casino)** · [Jeux](#casino-games) · [Limites](#casino-limits) · [Machines](#casino-slots) |

> [!TIP]
> Chaque fonction a sa section dans `config.yml` avec `enabled: true/false`. Modifiez une valeur, puis `/ibe reload`. Une fonction désactivée n'enregistre pas ses commandes.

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

Un serveur seul n'a besoin de rien ici. Pour plusieurs serveurs avec un argent commun :

1. Créez une base MySQL ou MariaDB.
2. Sur chaque serveur : `storage.type: mysql` avec la même connexion, `network.enabled: true` et son propre `network.server-name`.
3. Les mêmes fichiers `currencies/` et `world-groups` partout.
4. `network.run-global-tasks: true` sur **un seul** serveur : il gère impôts, loterie, dépôts et contrôle des prêts.
5. Redémarrez. `/ibe info` affiche « Network: on ».

Chaque changement de solde est une instruction atomique en base : l'argent ne peut ni disparaître ni être dépensé deux fois, même sur deux serveurs en même temps. `sync: database` ne demande rien, `sync: redis` est instantané. Rien à installer sur le proxy. → [Réglages](CONFIG.fr.md#basics)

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
- Limite quotidienne de `/pay` par monnaie : `pay-limit` (désactivée par défaut).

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

L'argent est revérifié au moment de l'échange ; les mêmes protections que `/pay` s'appliquent. `trade.max-distance: 32` (0 — partout, l'argent exige la même carte).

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
| `[SellAll]` | admins (`ibeconomy.sign.create.sellall`) | vend tout l'inventaire aux prix de `prices.yml` ; ligne 2 vide = tout, ou un seul objet. Fonctionne même avec `/sell` désactivé |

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

<a id="bank"></a>
### Banque avec intérêts

`/bank` — une épargne séparée du porte-monnaie. Les boutiques et `/pay` ne peuvent pas la dépenser.

- Intérêts toutes les `interest-interval-minutes` : épargne × `interest-percent`, mais pas plus de `max-interest`.
- Les joueurs AFK ne reçoivent rien, donc les fermes AFK ne marchent pas. Avec les valeurs par défaut, le niveau 3 rapporte au plus 400 par heure.
- `/bank upgrade` achète le niveau suivant (plus de capacité, plus d'intérêts).

```yaml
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

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Dépôts à terme avec bouton [Clôturer plus tôt] · billet nominatif</sub></p>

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

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance buy · /lend entre joueurs</sub></p>

→ [Réglages : prêts, dépôts, assurance](CONFIG.fr.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Gagner de l'argent

**Pas de dollars au hub.** `no-income-maps: [hub]` dans `config.yml` — sur ces cartes l'argent par carte ne se gagne pas : `/sell` et sell all, panneaux de vente, marchands sans carte propre, mobs et minerai, échange en dollars, prêts, encaissement de chèques, codes promo en dollars. Les rubis (monnaie globale) ne sont pas limités. `[]` — aucune limite. Au hub `/exchange` propose des boutons de cartes dans le chat (`exchange.credit-maps`).

<a id="playtime-reward"></a>
### Récompense de temps de jeu

Toutes les `interval-minutes` de jeu **actif**, le joueur reçoit de l'argent. Rester inactif plus de `afk-minutes` ne compte pas.

```yaml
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

<p align="center">
<a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="380"></a>
<a href="images/gallery/1.1-lottery-daily.png"><img src="images/gallery/1.1-lottery-daily.png" width="380"></a><br>
<sub>Au hub, /daily demande la carte · loterie, récompense quotidienne et /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Argent pour les mobs et le minerai

Désactivé par défaut. De l'argent par mob et par minerai, versé une fois par minute en une ligne d'historique ; la barre d'action affiche `+montant`.

- **Ne paie jamais :** mode créatif, mobs de spawners/œufs/élevage, golems, slimes divisés, minerai posé par un joueur, toucher de soie.
- `chunk-kill-limit: 30` par 10 minutes : les fermes à mobs et le farm AFK ne rapportent plus.
- `hourly-cap: 2000`, `ores-only-in-mines`, cartes où ça paie, bonus VIP (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Mines qui se régénèrent

Une boîte qui se remplit seule de minerai, par ex. au hub d'anarchie. Réservé aux admins (`ibeconomy.mine.admin`).

**1. Sélectionnez la zone** — au choix :

| Méthode | Comment |
|---|---|
| `/ibmine wand` | une hache en or : clic gauche — coin 1, clic droit — coin 2 |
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

`/sell hand|all|<objet>`, `/worth [objet]` — vendre des objets au serveur. Désactivé par défaut.

- Prix dans `prices.yml` : prix généraux et prix propres à chaque carte (`0` — non racheté sur cette carte).
- Les objets renommés ou enchantés ne sont pas rachetés ; `daily-limit` limite l'argent par jour.
- **Prix flottants** (désactivés par défaut) : chaque `step` objets vendus baisse le prix de `drop-percent`, jamais sous `min-percent` ; les prix remontent chaque heure.

<a id="referrals"></a>
### Parrainage et codes promo

- **Parrainage :** un nouveau joueur tape `/referral <parrain>` dans sa première heure. Après 2 heures de jeu, les deux reçoivent une récompense et vos commandes s'exécutent. Des comptes de la même IP ne peuvent pas se parrainer.
- **Codes promo** (désactivés par défaut) : `/promo START2027` — montant, utilisations, par joueur, expiration, permission, commandes. → [Réglages](CONFIG.fr.md#more-features)

<a id="top-rewards"></a>
### Récompenses du top de la semaine et du mois

Tous les 7 jours, les trois joueurs ayant le plus **gagné** sur une carte reçoivent 5000 / 3000 / 1000 ; tous les 30 jours, 15000 / 9000 / 3000. Séparément sur chaque carte.

- **Gagné** = ventes, mobs et minerai, récompense quotidienne, récompenses, loterie, primes, intérêts, parrainages. Les paiements des joueurs ne comptent pas : une place ne s'achète pas. `by: balance` classe plutôt selon l'argent en fin de période.
- Les prix viennent **du trésor** ; s'il manque, le prix diminue. Renflouez-le : `/treasury add 20000 dollars anarchy`.
- Plus de places : `rewards: [10000, 5000, 3000, 1000, 500]` ; un prix quotidien : `day: {days: 1, rewards: [500]}` ; des commandes par place donnent grades ou objets.
- `/toprewards` — périodes, prix et temps restant ; `/toprewards payout week` paie maintenant (admin). Placeholder `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Exemple : top-rewards</b></summary>

```yaml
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

<p align="center"><a href="images/gallery/1.2.1-privates.png"><img src="images/gallery/1.2.1-privates.png" width="640"></a><br><sub>Protections de tous types : propriétaire, taille, durabilité en cœurs, état anti-raid, numéro</sub></p>

### Anarchie et survie

| | Anarchie | Survie |
|---|---|---|
| Taille | un cube : 5×5×5 ... 31×31×31 | toute la hauteur du monde |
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
| netherite | 31 | 15 | 15 + 1 + 15 | 31×31×31 |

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
| `/privat effects` | invisibilité, résistance (rubis), célérité, vitesse, régénération, vision nocturne (argent) — 1 heure dans la protection |
| `/privat add\|remove <joueur>` | membres |
| `/phome [n]` · `/privat sethome` | téléportation vers votre protection (5 s sans bouger) |
| `/privat shop` | acheter des blocs de protection, par ex. au hub d'anarchie |
| `/privat give <joueur> <type>` | admin : donner des blocs de protection |

<p align="center"><a href="images/gallery/1.2.1-privat-menus.png"><img src="images/gallery/1.2.1-privat-menus.png" width="640"></a><br><sub>/privat shop · menu de la protection · bouclier anti-raid · message d'entrée et de sortie</sub></p>

### Lignes de l'hologramme

`hologram.lines` par carte : `type, owner, size, durability, shield, id`. Durabilité et bouclier n'apparaissent que là où la carte les a. Sans `lines` — automatique.

→ [Tous les réglages des protections](CONFIG.fr.md#block-privates)

---

<a id="region-shop"></a>
## 7. Boutique de régions

> Nécessite **WorldGuard 7** (WorldEdit pour la sélection).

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

`/donateshop` — un menu issu de `shop.yml`. Chaque article : emplacement, icône, nom, description (`%price%`), prix, monnaie, commandes console (`%player%`, `%uuid%`), permission et `once` (un achat par joueur). Textes dans la langue du joueur : `{t:clé}` — une ligne de `lang/*.yml`, `{key:<modèle>}` — le nom de la clé de cette caisse. Les clés de caisses en boutique sont physiques (`... 1 item`).

**Une boutique par carte (1.3.4).** `shops:` dans `shop.yml` contient une boutique par carte : `shops.hub` — grades uniquement (VIP, VIP+, Premium, Deluxe, Legend, Ultra contre des rubis, donnés tout de suite), `shops.default` — clés et kits pour chaque carte sans section propre, avec le nom de la carte dans le titre ; ajoutez `shops.virus:` etc. pour une carte à part. L'argent est pris sur la carte de la boutique. `/donateshop virus`, un bouton `shop:virus` ou `/ibholo create shop virus` ouvrent la boutique de Virus de partout ; ce qui est acheté au hub pour une autre carte attend que le joueur y entre (`delivery: map`, grades — `delivery: now`). `donation-shop.disabled-maps: [hub]` — `shops.default` ne s'y ouvre pas. Un ancien `shop.yml` (juste `items`) est converti tout seul au démarrage : vos articles vont dans `shops.default`, la boutique du hub est ajoutée, l'ancien fichier est gardé en `shop-old.yml`.

**Boutiques nommées, articles par grade et réductions (1.3.5).** En plus des boutiques de carte, `shops:` accepte des boutiques de n'importe quel nom : `shops.vip:` avec `map: anarchy` est une seconde boutique sur Anarchy (sans `map:` — la carte où se trouve le joueur). Elle s'ouvre avec `/donateshop vip`, un bouton ou PNJ `shop:vip` (`/ibtrader set <id> action shop:vip`, depuis Citizens `ibe open %player% shop:vip`) ou un hologramme `/ibholo create shop vip`. Tab ne propose que les boutiques que le joueur peut ouvrir.
- `permission` / `permission-name` sur la boutique — qui peut l'ouvrir ; les autres voient « Cette boutique est réservée à VIP ».
- `permission` / `permission-name` sur un article — visible avec « 🔒 Réservé à Legend » dans sa description, impossible à acheter. `hide-locked: true` sur la boutique les cache à la place (désactivé par défaut).
- `owned-permission: "group.vip"` — qui l'a déjà voit « ✔ Vous l'avez déjà » et ne paie pas deux fois (utilisé par les grades du hub).
- `once: true` — après l'achat l'article affiche « ✔ Acheté ».
- `discounts: {"group.vip": 5, "group.legend": 15}` sur une boutique ou un article — la plus grande réduction du joueur compte, l'ancien prix est barré. Au hub c'est une réduction sur le grade suivant.
Le nouveau `shop.yml` contient des exemples : `vip` (VIP seulement, avec un article réservé à Legend), `legend` (articles uniques), `mixed` (pour tous, articles pour VIP, Premium, Legend, réductions par grade). Les exemples sont ajoutés une fois tout seuls à un `shop.yml` existant (`vip` et `mixed` sur `anarchy`, `legend` sur `survival` — adaptez `map:` à vos cartes ou retirez-le) ; vos boutiques restent, les exemples supprimés ne reviennent pas. La boutique du hub reçoit aussi une fois la réduction sur le grade suivant et « Vous l'avez déjà », si elle vend les grades standard ; vos prix restent.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Boutique des grades : un article par grade</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>Modèles d'hologramme shop-vip, shop-legend et shop-mixed</sub></p>

**Votre boutique en 4 étapes (1.3.6).**
1. Dans `shop.yml`, copiez une boutique nommée (par exemple `mixed`) sous `shops:` et renommez-la, par exemple `prizes:` ; réglez `map:`, `title: "&aPrix · %map%"` et vos articles.
2. `/ibe reload` — le plugin crée tout seul le modèle d'hologramme `shop-prizes` dans `holograms-templates.yml` (le titre vient de la boutique, le clic l'ouvre). Changez-y couleurs, icône et lignes comme pour tout modèle.
3. Posez-le : `/ibholo create shop-prizes`.
4. Ou reliez la boutique autrement : bouton `/ibholo create button shop:prizes` (affiche « Prix »), PNJ `/ibtrader set <id> action shop:prizes`, Citizens et autres plugins de PNJ — commande console `ibe open %player% shop:prizes`, ou `/donateshop prizes`.
Un modèle est créé une fois : supprimé, il ne revient pas (liste `shop-templates-made` à la fin de `holograms-templates.yml` ; retirez le nom pour le recréer).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Boutique de dons · prêts</sub></p>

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

Tous les `every-days` jours, les joueurs ayant une permission paient `amount` + `per-unit` × un nombre issu de PlaceholderAPI : loyer de terrain selon sa taille, abonnement VIP. Pas assez d'argent — commandes `on-fail` (retirer le grade) et nouvelle tentative. `/subscriptions` montre ce qui sera prélevé.

<details>
<summary><b>Exemple : loyer de terrain</b></summary>

```yaml
subscriptions:
  enabled: true
  list:
    claim-rent:
      name: "Loyer de terrain"
      permission: "griefprevention.createclaims"
      unit-placeholder: "%griefprevention_claims%"
      per-unit: 50
      every-days: 7
      on-fail: ["msg %player% Le loyer du terrain n'est pas payé !"]
```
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
| `shop-vip` · `shop-legend` · `shop-mixed` | les boutiques d'exemple de `shop.yml` dans leurs couleurs : VIP doré, Legend violet, pour tous bleu ; clic — cette boutique (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | prix de la semaine et du mois, temps avant versement | `/ibholo create toprewards` |
| `halloffame` | top 3 de la dernière saison | `/ibholo create halloffame anarchy` |
| `bounties` | les 5 plus grosses primes | `/ibholo create bounties` |
| `treasury` · `economy` | le trésor · tout l'argent, le plus riche, gagné aujourd'hui | `/ibholo create economy` |
| `exchange` · `realty` | taux de change · maisons en vente | `/ibholo create realty` |
| `event` | un compte à rebours, puis « C'est parti ! » | `/ibholo create event 2026-12-31 20:00 Nouvel an` |
| `info` | vos propres lignes : règles, nouvelles | `/ibholo create rules info Règles` |
| `balance` · `daily` · `welcome` | **personnels** : chacun voit son argent, sa série, son pseudo | `/ibholo create balance` |
| `button` | un bouton qui ouvre un menu | `/ibholo create button shop` |

Tous les boutons utilisent ce modèle ; le texte vient de l'action (`casino:jackpot` → « Jackpot », `shop:prizes` → le nom de la boutique), l'icône est choisie toute seule (`icon: auto`). Modifiez `button` dans `holograms-templates.yml` et tous les boutons changent ; pour un bouton d'un autre style, copiez `button` sous un autre nom (`button-gold`, `needs: action`) et posez-le avec `/ibholo create button-gold casino:jackpot`.

Exemple — un bouton doré : ajoutez ceci dans `templates:` de `holograms-templates.yml`, `/ibe reload`, puis `/ibholo create button-gold casino:jackpot` (ou toute autre action).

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

Toutes les animations coupées : `holograms.animations: false`. Textes, couleurs, icônes et vos propres modèles sont dans `holograms-templates.yml` — chaque ligne peut utiliser `{anim:…}`, `{bar:…}`, `{if:…}` et des `%placeholders%` ; le fichier explique tout.

<a id="personal-holograms"></a>
**Hologrammes personnels**

`balance`, `daily`, `welcome` et tout modèle avec `personal: true` montrent à chaque joueur ses propres chiffres : un seul hologramme, et chacun voit son solde, sa série et son pseudo. Tout placeholder de joueur fonctionne, y compris ceux de PlaceholderAPI d'autres plugins.

<a id="hologram-buttons"></a>
**Hologrammes cliquables et boutons**

Le clic droit ouvre un menu : l'hologramme `top` ouvre le top, `lottery` — un ticket, `daily` — la récompense. N'importe quel hologramme : `/ibholo set <nom> click <action>` ; un bouton à part : `/ibholo create button <action>`. Un top ouvre le top de la carte qu'il affiche (le top de l'Anarchie au hub ouvre le top de l'Anarchie). Les clics sur le change, l'objectif, la loterie, l'assurance et les primes envoient aussi des boutons dans le chat qui mettent la commande dans la ligne du chat — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` — ; le joueur la complète et appuie sur Entrée.

Actions : `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `account`, `insurance`, `referral`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<commande du joueur>`, `console:<commande console avec %player%>`. Les mêmes actions ouvrent des menus depuis les PNJ d'autres plugins : `ibe open %player% <action>`.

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

<a id="public-top"></a>
### Top public et notifications

- **Top public** — `http://<ip-du-serveur>:8156/` pour les joueurs : top de tous les temps, de la semaine et du jour, onglets de monnaies et de cartes, têtes. Sans connexion, seulement des pseudos et des montants.
- **Notifications** — `+500$` au-dessus de la barre d'action et un son quand de l'argent arrive.
- **PNJ et boutons** — `ibe open %player% bank|top|shop|daily` en commande console depuis Citizens, FancyNpcs ou DecentHolograms.

<a id="bedrock"></a>
### Menus Bedrock

Avec Geyser + Floodgate, les joueurs sur mobile et console voient chaque menu — banque, `/pay`, top, historique, boutiques, `/realty`, protections, menu admin — sous forme de formulaire à boutons. Rien à configurer.

<a id="placeholders"></a>
### Placeholders

La liste complète est dans le [README](README.fr.md#placeholders). Règles communes :

- Tout placeholder d'argent accepte `_formatted` ou `_short` : `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<monnaie>` — `dollars`, `rubies` ; `<carte>` — `survival_group`, `survival` ou un monde ; `<n>` — une place du top.
- `%ibeco_balances%` — l'argent de toutes les cartes sur une ligne : `Survie : $12,450 · Anarchie : $3,200`.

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

- `/eco history <joueur>` affiche `#id` sur chaque ligne — un clic ou `/eco undo <id>` l'annule (un paiement revient à l'expéditeur).
- `/eco stats 7` — argent créé et retiré par type ; le panneau web propose des graphiques par jour, semaine, mois et semestre.
- `/ibe menu` — menu admin : joueurs, soldes, historique, donner et retirer en un clic.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — un clic annule · /ibe menu</sub>
</p>

<a id="backups"></a>
### Sauvegardes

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


<a id="template-texts"></a>
### Textes des modèles et clés `{t:…}`

Les modèles d'hologrammes, de marchands et de coffres affichent leurs textes par des clés comme `{t:ht-top-title}`. Une clé est une ligne de `lang/<langue>.yml` dans la langue du serveur (`language` ; hologrammes personnels — dans celle du joueur), donc changer de langue traduit tout d'un coup. Dans les fichiers de modèles, chaque clé a une indication avec son texte : `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Clés | Où |
|---|---|
| `ht-*` | hologrammes (`holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | noms des marchands, sous-titres et ligne « cliquez » (`traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | noms des coffres, raretés, totems magiques (`cases-templates.yml`) |

- **Changer partout :** cherchez la clé dans `plugins/IBEconomy/lang/<langue>.yml`, modifiez le texte, `/ibe reload`. Tous les hologrammes, marchands et coffres avec cette clé changent.
- **Changer à un seul endroit :** écrivez votre propre texte à la place de la clé dans le modèle, par exemple `name: "&e&lMineur Jo"`. Un texte à vous reste le même dans toutes les langues.
- Les mises à jour n'écrasent jamais vos textes : le plugin ajoute seulement les nouvelles clés manquantes.

---

<a id="traders"></a>
## 15. Marchands (PNJ)

Des marchands à vous, sans Citizens ni autre plugin : un mob — un villageois de n'importe quel métier et biome, un marchand ambulant, un piglin... — reste immobile, se tourne vers les joueurs, est invulnérable et porte un nom animé au-dessus de la tête. Un clic ouvre sa fenêtre. Les joueurs Bedrock cliquent comme d'habitude.

Les marchands apparaissent même là où WorldGuard ou une autre protection interdit les mobs (`mob-spawning deny` au hub). Impossible de les déplacer, pousser ou blesser ; si quelque chose en déplace un, il revient.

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
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | ouvre la banque, le change, `/realty`, les blocs de protection, la loterie | action |
| `croupier` | ouvre le menu du [casino](#casino) (ou un jeu : `action casino:<jeu>`) | action |
| `coin-merchant` | objets contre des [pièces](#banknotes) dans la fenêtre du villageois | merchant |

<a id="trader-shop"></a>
### Boutique — achète et vend contre de l'argent

Objet en main : `/ibtrader additem <id> <prix de vente> <prix de rachat> [quantité] [stock]` (`0` — pas vendu / pas racheté ; l'objet est enregistré entier, avec nom et enchantements). `/ibtrader addcommand <id> <prix> <commande>` vend une commande — un grade, un kit ; l'icône est l'objet en main.

- Clic gauche achète un lot, Shift — 8 d'un coup ; clic droit vend, Shift — tout. Le bouton du bas alterne achat / vente (pratique sur Bedrock).
- Un acheteur (`ore-buyer`, `hunter`...) ne fait qu'acheter : le joueur vend son minerai ou son butin au clic droit ; un clic gauche sur un tel article le lui indique.
- L'argent de la carte où se trouve le marchand. Les achats vont au trésor (`buy-to-treasury`) ; les rachats sont de l'argent neuf ou payés par le trésor (`sell-from-treasury`).
- Par article dans `traders.yml` : `stock` et `restock-minutes`, `daily-limit` par joueur, `permission`, prix de rachat flottant (`price-drop-percent` tous les `price-drop-step` vendus, jamais sous `price-min-percent`, remonte chaque heure).

<a id="trader-merchant"></a>
### Fenêtre du villageois — objet contre objet

Prenez en main ce que le joueur recevra : `/ibtrader addtrade <id> <prix> [prix2] [limite]`. Un prix est `DIAMOND:2`, `EMERALD:5` ou des pièces IB Economy `coin:10x5` — 5 pièces de 10 de la carte du marchand.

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

Un hologramme ou un bouton peut ouvrir un marchand : `/ibholo set <nom> click trader:<id>`. Les marchands placés sont enregistrés dans `traders.yml`, les modèles dans `traders-templates.yml`, le stock dans `traders-state.yml`. → [Réglages](CONFIG.fr.md#traders) · [Textes des modèles](#template-texts)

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

`config.yml` contient la valeur **par défaut** pour toutes les caisses : `cases.animation` sur un bloc, `cases.menu-animation` sans bloc (hologramme, PNJ, `/ibe open`). Chaque caisse peut avoir **sa propre** `animation:` dans `cases-templates.yml` — c'est alors elle qui sert, les autres caisses gardent la valeur par défaut. Les caisses intégrées : `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Sans bloc, `roulette`, `wheel`, `blind` et `quad` fonctionnent aussi ; `circle`, `spin` et `beam` deviennent `menu-animation`. Les lots épiques et légendaires ont un feu d'artifice et une annonce dans le chat et sur Discord.

| Animation | Ce que voient les joueurs |
|---|---|
| `circle` (par défaut) | les prix tournent au-dessus du bloc et disparaissent un à un ; celui qui reste monte au centre |
| `spin` | l'objet au-dessus du bloc change vite, ralentit et s'arrête sur le prix |
| `beam` | une colonne de lumière monte du coffre, le prix s'envole avec un éclat |
| `quad` | 4 coffres apparaissent autour du joueur et s'ouvrent l'un après l'autre ; le prix est dans le dernier |
| `roulette` | un menu roulette comme dans CS:GO (par défaut pour `menu-animation`) |
| `wheel` | les prix forment un cercle dans le menu, une lumière tourne et s'arrête sur le prix |
| `blind` | 7 cartes fermées — le joueur en choisit une (au bout de 20 secondes elle s'ouvre seule) |

Pendant une animation sur le bloc, le couvercle du coffre, du coffre de l'Ender, du shulker ou du tonneau s'ouvre puis se referme.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Menus des caisses, la roue, le choix de carte, l'ouverture sur le bloc, les clés physiques en boutique et /ibcase keys</sub></p>

<a id="case-look"></a>
### L'apparence d'une caisse

Chaque réglage ci-dessous est dans la section `cases` de `config.yml` (par défaut pour toutes les caisses) et peut être fixé pour une caisse dans `cases-templates.yml`. La ligne de la caisse l'emporte ; pas de ligne — la valeur de `config.yml`. Les deux fichiers ne s'écrasent pas autrement.

| Réglage | Valeurs |
|---|---|
| `effect` | particules autour de la caisse : `helix` (spirale) · `ring` (anneau) · `vortex` (tourbillon) · `beacon` (colonne) · `sparkle` (étincelles) · `flame` · `none`. Par défaut `ring` ; les intégrées : `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | couleur des particules `"#RRGGBB"` ; vide — la couleur propre à l'effet |
| `above` | ce qui flotte au-dessus : `none` (seulement le texte, par défaut) · `key` (la clé) · `preview` (les lots tour à tour) |
| `hologram` | le texte au-dessus de la caisse : `true` (par défaut) / `false` |
| `animation` | l'animation d'ouverture, voir le tableau ci-dessus |

```yaml
cases:
  legendary:
    animation: quad
    effect: beacon
    effect-color: "#FFC93C"
    above: none
    hologram: true
```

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

- Tout le contenu est dans `cases-templates.yml`, section `cases` : `price` et `currency` (`dollars` ou `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` et la liste `rewards`. Ensuite — `/ibe reload`.
- Un nouveau coffre — copiez un modèle sous un autre nom (`vip-case:`), modifiez-le et posez-le : `/ibcase create spawn3 vip-case`.
- Ajouter un objet de la main avec nom et enchantements : `/ibcase additem <modèle> <rareté> <poids>` ; plus le poids est grand, plus il tombe souvent — les joueurs voient les pourcentages dans le menu.
- Les coffres placés sont dans `cases.yml` (monde, bloc, modèle) ; `/ibcase delete <id>` retire un coffre, le bloc redevient ordinaire.

<a id="case-own"></a>
### Votre propre caisse

1. Copiez n'importe quel modèle dans `cases-templates.yml` (section `cases`) sous un nouvel id, par exemple `vip-case:`. L'id est ce que vous tapez dans les commandes et placeholders ; `name` est ce que voient les joueurs.
2. Réglez `name`, `icon`, la façon de l'ouvrir (`key`, `price` + `currency`, `free-every-hours`) et, si vous voulez, ses propres `animation`, `effect`, `above`. Puis `/ibe reload`.
3. Regardez **n'importe quel bloc** à 6 blocs au plus — un coffre, un shulker, un tonneau, une balise, un bloc décoratif — et tapez `/ibcase create vipspawn vip-case`.
4. Prenez **n'importe quel objet** en main — enchanté, renommé, avec description, amélioré — et tapez `/ibcase additem vip-case epic 5`. L'objet est enregistré tel quel ; recommencez pour chaque lot. Argent, grades, clés, totems et commandes s'écrivent à la main dans `rewards`.
5. Clés : `/ibcase givekey <joueur> vip-case 1 item`, en boutique — `ibcase givekey %player% vip-case 1 item`. Les placeholders utilisent le même id : `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Ou créez toute la caisse en jeu, sans ouvrir le fichier — tout est enregistré aussitôt dans `cases-templates.yml`, sans rechargement :

```text
/ibcase template create vip-case                                                               # une caisse vide
/ibcase template create vip-case donate                                                        # une copie de donate
/ibcase template set vip-case name &d&lVIP case                                                # ce que voient les joueurs
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # icône, prix, clé, animation, particules...
/ibcase template set vip-case animation default                                                # revenir à la valeur de config.yml
/ibcase template info vip-case                                                                 # réglages et lots numérotés
/ibcase template removeitem vip-case 3                                                         # retirer le lot n°3 (les admins voient aussi les numéros dans le menu)
/ibcase template delete vip-case                                                               # supprimer (seulement si elle n'est posée sur aucun bloc)
```

```yaml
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
- **La boutique de dons vend des clés physiques** pour chaque caisse à clé : `ibcase givekey %player% <modèle> 1 item` dans `shop.yml`. Le nom de la clé et les textes de la boutique suivent la langue du joueur (`{key:donate}`, `{t:shop-price}`). Sans `item`, la commande donne une clé virtuelle — pratique pour les admins, les récompenses du top, les codes promo et les recharges sur le site.
- Une clé gagnée dans une caisse est **virtuelle** : le chat écrit « clé virtuelle » et indique où la trouver (`/ibcase keys`, le menu de la caisse).
- Un bouton, un hologramme ou un PNJ ouvre le menu d'un coffre : `/ibholo set <nom> click case:donate`, `/ibe open <joueur> case:donate`.

<a id="case-prizes"></a>
### Prix, grades et équité

- Un prix est un objet (enregistré depuis la main avec nom et enchantements), de l'argent de n'importe quelle devise, un grade pour un temps (`{rank: vip, time: 7d}`), une clé d'un autre coffre, un totem magique, des niveaux d'XP ou des commandes.
- Les grades sont des groupes LuckPerms dans `cases-templates.yml` (`ranks`) : Vip, Vip+, Premium, Deluxe, Legend, Ultra avec des poids de 30 à 55. Renommez-les et ajoutez les vôtres ; un grade temporaire utilise `parent addtemp ... accumulate` et prolonge celui que le joueur a déjà.
- Si un grade **inférieur** à celui du joueur tombe, le prix est retiré (`lower-rank: reroll`, par défaut). Avec `lower-rank: compensate`, le joueur récupère ce qu'il a dépensé — la clé ou l'argent — et peut rouvrir.
- Depuis 1.3.6 c'est pareil pour un grade que le joueur **a déjà** : il ne tombe jamais deux fois. Dans le menu de la caisse ce grade affiche « ✔ Vous l'avez déjà » (ou « ✔ Vous avez un grade supérieur ») et « Un autre gain tombe à la place » (avec `compensate` — clé ou argent rendu).
- Garantie (`pity`) : après N ouvertures sans prix épique, la suivante est épique ou mieux. `daily-limit` — ouvertures par jour, `free-every-hours` — une ouverture gratuite.
- Le prix est enregistré avant l'animation : si le joueur part ou si le serveur s'arrête, il le reçoit à sa prochaine connexion.

<a id="totems"></a>
### Totems

Le **totem d'immortalité** ordinaire est un prix simple. Les **totems magiques** agissent tant qu'ils sont dans la main secondaire et disparaissent à la fin de leurs jours (`totems` dans `cases-templates.yml`) :

| Totem | Effet |
|---|---|
| `luck` | Chance et **+20 % d'argent** avec `/sell` |
| `miner` | Célérité II |
| `night` | Vision nocturne |
| `speed` | Rapidité II et saut amélioré |
| `keeper` | n'importe où dans l'inventaire : à la mort, objets et XP restent, le totem se brise |

Les totems ne se lancent pas et ne se posent pas. En donner un : `/ibcase givetotem <joueur> luck 3`.

Les coffres placés sont enregistrés dans `cases.yml`, le contenu et les prix dans `cases-templates.yml`. → [Réglages](CONFIG.fr.md#cases) · [Textes des modèles](#template-texts)

---

<a id="casino"></a>
## 17. Casino

Neuf jeux dans un menu : `/casino` ouvre une fenêtre avec une belle icône pour chaque jeu — un clic ouvre le jeu. Le casino est **désactivé par défaut** (`casino.enabled: false`) : ce sont des jeux d'argent, activez-le seulement là où vos règles le permettent. Chaque jeu se désactive séparément et a sa commande, ses alias, sa monnaie, ses limites de mise et ses boutons de mise rapide.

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

---

<p align="center"><a href="#contents">↑ Retour au sommaire</a> · <a href="CONFIG.fr.md">Guide de configuration</a> · <a href="README.fr.md">README</a></p>
