# IB Economy — yapılandırma rehberi

[English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · **Türkçe** · [中文](CONFIG.zh.md)

Eklentinin her ayarı, bölüm bölüm, basit sözlerle. [README](README.tr.md) sayfasına dön.

## İçindekiler

- [Başlamadan önce](#before-you-start)
- [Eklentinin dosyaları](#files-of-the-plugin)
- [Temeller: dil, parayı kim tutar, haritalar, depolama](#basics)
- [Transferler, sıralama, ödüller](#transfers-top-rewards)
- [Banknotlar, banka, döviz](#banknotes-bank-exchange)
- [Discord, yedekler, yönetici menüsü, ortak hesaplar, koruma, web paneli](#service)
- [Hazine ve vergiler](#treasury-and-taxes)
- [Krediler, vadeli mevduat, geri alma, istatistikler](#loans-deposits-undo-stats)
- [Ölümde kayıp, ödül avı, günlük ödül, piyango, yazı tura](#pvp-and-games)
- [Satış, bağış mağazası, abonelikler, madeni paralar, klanlar](#selling-and-shops)
- [Discord botu, bildirimler, limitler, bağışlar, ödeme menüsü, takas](#bot-notifications-trade)
- [Tabelalar, hologramlar, herkese açık sıralama, karşılama, güncellemeler](#signs-holograms-greeting)
- [Komut adları](#command-names)
- [Sezonlar, haritalar arası para, bölge mağazası](#seasons-maps-realty)
- [Kazançlar ve madenler](#earnings-and-mines)
- [Gelir vergisi, hedefler, davetler, sigorta, oyuncu kredileri, yan hesap koruması, promosyon kodları, Bedrock](#more-features)
- [Sıralama ödülleri](#top-rewards)
- [Blokla korumalar](#block-privates)
- [Tüccarlar (NPC)](#traders)
- [Kasalar](#cases)
- [Kumarhane](#casino)
- [Açık artırma ve posta](#auction)
- [Görevler](#quests)
- [Sezon kartı](#season-pass)
- [Ekonomi etkinlikleri](#economy-events)
- [Ana menü](#main-menu)
- [1.5.0 yenilikleri: siparişler, borsa, dükkânlar, satış sandığı, ücretli komutlar, oylar](#v150)
- [1.5.4 yenilikleri: ayarlar ayrı dosyalarda](#v154)
- [Mağaza kampanyaları ve /sell fiyatları](#promotions)
- [Para birimi dosyaları](#currency-files)
- [shops/prices.yml ve shops/shop.yml](#prices-and-shop)

<a id="before-you-start"></a>
## Başlamadan önce

- Genel ayarlar ve tüm özelliklerin açma kapama satırları `plugins/IBEconomy/config.yml` içindedir. Büyük özelliklerin ayarları kendi dosyalarındadır: [liste](#config-files). Dosyaları herhangi bir metin düzenleyiciyle (Notepad++, VS Code) açın ve UTF-8 olarak kaydedin.
- Düzenledikten sonra `/ibe reload` yazın (ya da sunucuyu yeniden başlatın). Ağ ayarları ve komut adları yeniden başlatma ister.
- **YAML kuralları.** Girintide yalnızca boşluk kullanın, asla sekme değil; komşu satırların girintisini koruyun. Özel karakterli metin tırnak içine yazılır: `name: "&6Madeni para"`. Liste `[a, b, c]` ya da satır başına bir `- öğe` şeklindedir. `{}` ve `[]` "boş" demektir.
- **Haritalar.** Birçok ayar bir harita alır. Grubu (`survival_group`), kısa adı (`survival`) ya da o haritanın herhangi bir dünyasını yazabilirsiniz.
- **Para birimi.** `currency: ""` ana para birimidir (genelde dolar). Yoksa para biriminin id'sini yazın: `currencies/` içindeki dosya adı (`rubies`).
- **Renkler.** `&a`, `&6`, `&l` vb. adlarda ve metinlerde çalışır.
- **Her özellik kapatılabilir:** kendi bölümünde `enabled: false`.
- **Güncellemeler dosyayı kendisi onarır.** Yanlışlıkla koca bir bölümü silerseniz, bir sonraki açılışta varsayılan değerlerle dosyanın sonuna geri gelir. Silinen koruma haritaları, blok türleri, efektler ve kendi para birimleriniz geri gelmez: bu sizin kararınız.
- En üstteki `config-version` dosyanın sürümüdür. Değiştirmeyin: eklenti bunu tek seferlik güncellemeler için kullanır (örneğin yeni ayarları bir kez eklemek).
- Bir bölümü varsayılana mı döndürmek istiyorsunuz? Dosyasını silin (örneğin `economy/bank.yml`) ve sunucuyu yeniden başlatın: varsayılan değerler ve açıklamalarla yenisi oluşur. `config.yml` dosyasının kendisi kaybolursa eklenti onu `backups/config/` içindeki son sağlam kopyadan geri getirir.

<a id="files-of-the-plugin"></a>
## Eklentinin dosyaları

| Dosya | Ne olduğu |
|---|---|
| `config.yml` | Genel ayarlar, küçük özellikler, tüm özelliklerin açma kapama satırları. |
| `currencies/*.yml` | Para birimi başına bir dosya: `dollars.yml`, `rubies.yml`. Bkz. [Para birimi dosyaları](#currency-files). |
| `lang/*.yml` | 10 dilde tüm mesajlar. Her metin değiştirilebilir; eksik satırlar açılışta eklenir. |
| `shops/prices.yml` | `/sell` ve `[SellAll]` tabelaları için fiyatlar. |
| `shops/shop.yml` | Bağış mağazası `/donateshop` ürünleri. |
| `game/mines.yml`, `holograms/holograms.yml`, `game/goals.yml` | Oyunda oluşturulan madenler, hologramlar ve sunucu hedefleri. Elle düzenleyip `/ibe reload` yapabilirsiniz. |
| `holograms/holograms-templates.yml`, `shops/traders-templates.yml`, `shops/traders.yml` | Hologram şablonları (metinler, renkler, animasyonlar) · tüccarlar, eşyaları ve şablonları. `traders-state.yml` stoku tutar. Şablonlar: `shops/traders-templates.yml`, yerleştirilen tüccarlar: `shops/traders.yml`. |
| `cases/cases-templates.yml`, `cases/cases.yml` | Kasa şablonları (ödüller, fiyatlar, rütbeler, büyülü totemler) · yerleştirilen kasalar. |
| `data.db` | SQLite veritabanı (bakiyeler, geçmiş, korumalar...). Düzenlemeyin. |
| `backups/` | Bakiye yedekleri `balances-<tarih>.csv`. |
| `backups/full-….zip` | Tam yedek (1.6.0). [→](GUIDE.tr.md#full-backup) |
| `events/*.yml`, `pvp/*.yml` | 1.6.0'daki yenilikler: nereden başlamalı. [→](GUIDE.tr.md#v160) |
| `web-token.txt` | Web paneli giriş anahtarı. |
| `admin-actions.log` | Yönetici işlemleri, dondurmalar ve yan hesap uyarıları kaydı. |

<a id="config-files"></a>
### Her bölüm nerede

Bu rehberde ayarlar bölümüyle birlikte yazılır: `bank.afk-minutes`, `bank` bölümündeki `afk-minutes` satırıdır. İlk kelime hangi dosyayı açacağınızı gösterir. Bir bölümün açma kapama satırı, örneğin `bank.enabled`, `config.yml` içindedir. Tabloda olmayan bölümler de `config.yml` içindedir.

| Bölüm | Dosya | Nedir |
|---|---|---|
| `bank` | `economy/bank.yml` | Banka |
| `loans` | `economy/loans.yml` | Krediler |
| `term-deposits` | `economy/term-deposits.yml` | Vadeli mevduat |
| `treasury` | `economy/treasury.yml` | Sunucu hazinesi |
| `auto-balance` | `economy/auto-balance.yml` | Otomatik denge |
| `economy-events` | `economy/economy-events.yml` | Ekonomi etkinlikleri |
| `map-transfer` | `economy/map-transfer.yml` | Haritalar arası para |
| `earnings` | `economy/earnings.yml` | Mob ve cevher parası |
| `command-costs` | `economy/command-costs.yml` | Ücretli komutlar |
| `subscriptions` | `economy/subscriptions.yml` | Düzenli ödemeler |
| `auction` | `shops/auction.yml` | Müzayede |
| `market` | `shops/market.yml` | Borsa |
| `donation-market` | `shops/donation-market.yml` | Bağış pazarı |
| `orders` | `shops/orders.yml` | Alım talepleri |
| `sell` | `shops/sell.yml` | Sunucuya satış |
| `sell-chests` | `shops/sell-chests.yml` | Satış sandığı ve asası |
| `signs` | `shops/signs.yml` | Dükkân tabelaları |
| `player-shops` | `shops/player-shops.yml` | Vitrin ve arama |
| `donations` | `shops/donations.yml` | Siteden yükleme |
| `traders` | `shops/traders-settings.yml` | Tüccarlar |
| `jobs` | `game/jobs.yml` | Meslekler |
| `quests` | `game/quests.yml` | Görevler |
| `pass` | `game/pass.yml` | Sezon bileti |
| `daily` | `game/daily.yml` | Günlük ödül |
| `playtime-rewards` | `game/playtime-rewards.yml` | Oyun süresi ödülü |
| `boosters` | `game/boosters.yml` | Güçlendiriciler |
| `mines` | `game/mines-settings.yml` | Madenler |
| `casino` | `game/casino.yml` | Kumarhane |
| `contracts` | `game/contracts-settings.yml` | Sunucu kontratları |
| `votes` | `game/votes.yml` | Oy ödülleri |
| `private-blocks` | `land/private-blocks.yml` | Özel bloklar |
| `realty` | `land/realty.yml` | Emlak |
| `menu` | `interface/menu.yml` | Ana menü |
| `menu-items` | `interface/menu-items.yml` | Menü eşyaları |
| `custom-menus` | `interface/custom-menus.yml` | Özel menüler |
| `holograms` | `holograms/holograms-settings.yml` | Hologramlar |
| `player-tops` | `holograms/player-tops.yml` | Öldürme ve süre sıralaması |
| `top-statues` | `holograms/top-statues.yml` | Sıralama heykelleri |
| `top-rewards` | `holograms/top-rewards.yml` | Sıralama ödülleri |
| `public-top` | `holograms/public-top.yml` | Web sıralaması |
| `cases` | `cases/cases-settings.yml` | Kasalar |
| `clan-system` | `clans/clan-system.yml` | Klanlar |
| `web-panel` | `admin/web-panel.yml` | Web paneli |
| `dupe-watch` | `admin/dupe-watch.yml` | Dupe takibi |
| `wipe-schedule` | `admin/wipe-schedule.yml` | Planlı para sıfırlama |
| `join-message` | `admin/join-message.yml` | Karşılama |
| `commands` | `admin/commands.yml` | Komut adları |

<a id="basics"></a>
## Temeller: dil, parayı kim tutar, haritalar, depolama

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `config-version` | `1` | Dosya sürümü. Değiştirmeyin. |
| `language` | `en` | Mesaj dili: `en ru uk de es fr pl pt tr zh`. |
| `use-player-language` | `true` | Her oyuncu mesajları Minecraft istemcisinin dilinde görür; konsol `language` kullanır. |
| `startup-banner` | `true` | Açılışta konsolda sürüm, depolama, para birimleri ve özelliklerle IB Economy logosu. `false` — kısa bir satır. |
| `economy-provider` | `ibeconomy` | Parayı kim tutar. `ibeconomy` — bu eklenti (önerilir), Vault'a kaydolur ve `/balance /pay /baltop` komutlarını alır. Bir eklenti adı (`CMI`, `Essentials`, `XConomy`...) — ana para birimini o eklenti tutar, IB Economy Vault üzerinden ek para birimleri ve özellikler ekler. `auto` — bulunursa başka bir ekonomi eklentisi. |
| `external-mode.disable-own-balance-commands` | `true` | Parayı başka eklenti tutarken çakışmasın diye bizim `/balance /pay /baltop /paytoggle /eco` komutlarımız kaydedilmez. |
| `world-groups` | `{}` | Haritalar. Bir gruptaki dünyalar bakiyeyi paylaşır: `survival_group: [survival, survival_nether, survival_the_end]`. Listede olmayan dünyalar `default` grubundadır. İçinde para olan bir grubun adını değiştirmeyin. |
| `group-names` | `{}` | Oyuncuların gördüğü harita adları: `survival_group: "Hayatta Kalma"` ya da dil başına bir tane (`en: "Anarchy"`, `tr: "Anarşi"`). |
| `no-income-maps` | `[hub]` | Bu haritalarda harita parası kazanılamaz: `/sell` ve sell all, satış tabelaları, kendi haritası olmayan tüccarlar, moblar ve cevher, dolara çevirme, krediler, çek bozdurma, dolar promosyon kodları, banka ve vadeli mevduat. Yakutlar (ortak para) sınırlanmaz. `[]` — sınır yok. [Hub ve kapalı haritalar](GUIDE.tr.md#map-limits) |
| `storage.type` | `sqlite` | `sqlite` — `data.db` dosyası, ayar gerekmez. `mysql` — MySQL/MariaDB (sunucu ağı için gerekli). |
| `storage.mysql.host / port / database / user / password` | `localhost / 3306 / minecraft / root / ""` | MySQL bağlantısı. |
| `storage.mysql.parameters` | `useSSL=false&characterEncoding=utf8` | Ek bağlantı seçenekleri. |
| `storage.mysql.pool-size` | `4` | Kaç bağlantı açık tutulur. |
| `storage.table-prefix` | `ibeco_` | Eklenti tablolarının ön eki. |
| `storage.autosave-seconds` | `5` | Değişen bakiyelerin veritabanına ne sıklıkla yazıldığı. Kapanışta her şey yazılır. |
| `storage.offline-cache-minutes` | `5` | Çevrimdışı oyuncuların bakiyeleri kullanımdan sonra bellekte ne kadar kalır. |
| `history.enabled` | `true` | `/history` ve `/eco history` için her işlemi kaydet (kim, ne kadar, nerede, neden). |
| `history.keep-days` | `90` | Geçmişin kaç gün tutulduğu. |
| `format.thousands-separator` | `" "` | Binlik ayırıcı: `1 500`. |
| `format.decimal-separator` | `"."` | Ondalık ayırıcı: `1 500.50`. |

**Sunucu ağı** (`network`). Tek sunucu — `enabled: false` bırakın ve dokunmayın. BungeeCord/Velocity arkasında ortak paralı birkaç sunucu: her birinde aynı veritabanıyla `storage.type: mysql`, `network.enabled: true`, benzersiz bir `server-name`, aynı `currencies/` ve `world-groups`. Yeniden başlatma gerekir. Adım adım, üç sunucu için hazır örneklerle: [ağ kılavuzu](NETWORK.tr.md).

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `network.enabled` | `false` | Ağ modunu açar. |
| `network.server-name` | `""` | Bu sunucunun benzersiz adı (`survival`, `skyblock`). |
| `network.sync` | `database` | Sunucular değişiklikleri nasıl öğrenir: `database` (`ibeco_sync` tablosu, kurulum yok, yaklaşık `poll-millis` gecikme) ya da `redis` (anında, Redis gerekir). |
| `network.poll-millis` | `500` | `database` modunda veritabanının ne sıklıkla kontrol edildiği. |
| `network.run-global-tasks` | `true` | Vergiler, piyango, mevduatlar ve diğer ortak işler. Her yerde `true` kalsın: bir sunucu kendiliğinden seçilir, kapanırsa başkası devralır. `false` — bu sunucu bunları hiç yapmaz. |
| `network.redis.host / port / username / password / channel` | `localhost / 6379 / "" / "" / ibeconomy` | Redis bağlantısı; `username` yalnızca ACL'li Redis 6+ için. |

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `hooks.vault` | `true` | Vault'a kaydol (ana para birimi). |
| `hooks.vault-unlocked` | `true` | VaultUnlocked'a kaydol (tüm para birimleri). |
| `hooks.route-transfers-to-sender-group` | `true` | Bir mağaza ya da pazar Vault üzerinden oyuncular arasında para taşıdığında, alıcı parayı gönderenin haritasında alır. |

<a id="transfers-top-rewards"></a>
## Transferler, sıralama, ödüller

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `pay.offline-income-message` | `true` | Girişte, oyuncu yokken ne kadar para geldiğini söyle. |
| `pay.confirm-above` | `10000` | Bu tutardan itibaren transferler menüde onay ister. `0` — asla. |
| `pay.requests` | `true` | `/payrequest` — bir oyuncudan para iste (Öde / Reddet düğmeleri). |
| `pay.min-playtime-minutes` | `60` | Para vermek (`/pay`, banknotlar, ortak hesaplar) ancak bu kadar dakika oynadıktan sonra. Yeni yan hesapları durdurur. `0` — sınır yok. `ibeconomy.bypass.playtime` atlar. |
| `top.size` | `100` | Sıralamanın kaç oyuncu tuttuğu. |
| `top.refresh-seconds` | `60` | Sıralamanın ne sıklıkla yeniden hesaplandığı. |
| `top.menu` | `true` | `/baltop` kafalı bir menü açar; `false` — sohbette metin. |

**Oyun süresi ödülü** (`playtime-rewards`): her N dakikalık aktif oyunda para; AFK süresi sayılmaz.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `enabled` | `true` | Açık/kapalı. |
| `interval-minutes` | `30` | Ödülün ne sıklıkla verildiği. |
| `disabled-maps` | `[hub]` | Sürenin sayılmadığı haritalar. |
| `afk-minutes` | `5` | Bundan uzun hiçbir şey yapmayan AFK sayılır. |
| `mode` | `best` | `best` — oyuncunun izni olan en büyük ödül; `all` — uyan tüm ödüller. |
| `rewards.<ad>.permission` | `""` / `ibeconomy.reward.vip` | Kim alır. Boş — herkes. Her izin adı çalışır. |
| `rewards.<ad>.currency` | `""` | Ödülün para birimi. |
| `rewards.<ad>.amount` | `50` / `100` | Tutar. |
| `rewards.<ad>.commands` | `[]` | Ödemede konsol komutları, `%player%` oyuncu adıdır. |
| `rewards.<ad>.maps` | `[]` | Yalnızca bu haritalarda (boş — her yerde). Böylece haritalar farklı öder. |

<a id="banknotes-bank-exchange"></a>
## Banknotlar, banka, döviz

**Banknotlar** — `/withdraw <tutar> [para birimi]` parayı bir eşyaya çevirir; sağ tık bozdurur. Her banknot bir kez çalışır, kopyalanmış bir kopya çalışmaz.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `banknotes.enabled` | `true` | Açık/kapalı. |
| `banknotes.material` | `PAPER` | Banknotun eşyası. |
| `banknotes.minimum` | `1` | En küçük banknot. |
| `banknotes.same-map-only` | `true` | Yalnızca yazıldığı haritada bozdurulur; böylece anarşi parası hayatta kalmaya geçemez. |
| `banknotes.personal` | `true` | `/withdraw <tutar> [para birimi] <oyuncu>` — yalnızca o oyuncu bozdurabilir (`ibeconomy.banknote.personal`). |

**Banka** — `/bank`: faizli birikim. Bankadaki parayı mağazalar ve `/pay` harcayamaz.

Dosyalar: `economy/bank.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `bank.enabled` | `true` | Açık/kapalı. |
| `bank.currency` | `""` | Bankanın para birimi. |
| `bank.interest-interval-minutes` | `60` | Faizin ne sıklıkla eklendiği. |
| `bank.interest-only-online` | `true` | Faiz yalnızca çevrimiçi oyunculara. |
| `bank.afk-minutes` | `5` | AFK oyuncular faiz almaz. `0` — herkes alır. |
| `bank.levels.<n>.capacity` | `10000 / 50000 / 250000` | Seviyenin kapasitesi. |
| `bank.levels.<n>.interest-percent` | `0.2 / 0.3 / 0.4` | Ödeme başına faiz. |
| `bank.levels.<n>.max-interest` | `20 / 150 / 400` | Bir ödemenin üst sınırı (`0` — sınır yok). |
| `bank.levels.<n>.upgrade-cost` | `0 / 5000 / 25000` | Seviyenin fiyatı (`/bank upgrade`). Aynı şekilde daha fazla seviye ekleyin. |

**Döviz** — `/exchange <kaynak> <hedef> <tutar>`.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `exchange.enabled` | `true` | Açık/kapalı. |
| `exchange.fee-percent` | `0` | Yüzde ücret (hazineye). |
| `exchange.rates` | `rubies-dollars: 100` | `a-b: N`, 1 a = N b demektir. Yalnızca listelenen yönler çalışır. Harita başına bir para birimi ile tüm sunucunun para birimi arasında iki yönlü değişime izin vermeyin, yoksa para haritalar arasında geçer. |
| `exchange.credit-maps` | `[]` | Hub'da (`no-income-maps`) değişimde harita düğmeleri: orada `/exchange` doları hangi haritaya yatıracağını sohbette sorar, `/daily` gibi; doğrudan `/exchange rubies dollars 5 virus` da olur. `[]` — `no-income-maps` dışındaki tüm haritalar. |

<a id="service"></a>
## Discord, yedekler, yönetici menüsü, ortak hesaplar, koruma, web paneli

Dosyalar: `admin/web-panel.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `discord.enabled` | `false` | Webhook ile bir Discord kanalına bildirimler. |
| `discord.webhook-url` | `""` | Kanal ayarları → Entegrasyonlar → Webhook'lar → URL'yi kopyala. |
| `discord.large-transfer` | `10000` | Bu tutardan itibaren transferleri bildir. |
| `discord.admin-actions` | `true` | Yönetici give/take/set, sıfırlamalar, içe aktarmaları bildir. |
| `discord.donations` | `true` | Bağış yüklemelerini bildir. |
| `backups.every-hours` | `24` | Her N saatte otomatik bakiye yedeği (`0` — yalnızca elle, `/ibe backup`). |
| `backups.keep` | `7` | Kaç son yedek tutulur. Geri yükle: `/ibe restore <dosya>`. |
| `backups.full` | `true` | bakiyelerle birlikte tam yedek (1.6.0). [→](GUIDE.tr.md#full-backup) |
| `backups.full-keep` | `5` | kaç tanesi saklansın |
| `backups.history-days` | `30` | işlem geçmişinin kaç günü alınsın, 0 — hepsi |
| `backups.files-in-mysql` | `true` | eklenti dosyalarının bir kopyasını MySQL veritabanında tut (1.6.0). [→](GUIDE.tr.md#mysql-files) |
| `admin-menu.step` | `100` | `/ibe players`: bir tıklamanın tutarı; Shift — ×10. |
| `shared-accounts.enabled` | `true` | `/account` — klan, kasaba ya da takım hesabı; üyeler yatırır ve çeker. |
| `shared-accounts.max-per-player` | `3` | Bir oyuncunun sahip olabileceği hesap sayısı. |
| `protection.enabled` | `true` | Çok hızlı çok para alanları izler ve yöneticileri (`ibeconomy.protection.alerts`) ve Discord'u uyarır. |
| `protection.window-minutes` | `10` | Kontrolün zaman penceresi. |
| `protection.freeze` | `false` | `true` — böyle bir oyuncuyu hemen dondur (transfer, banknot, döviz, banka çekimi yok) `/ibe unfreeze <oyuncu>` yapılana kadar. |
| `protection.limits.<para birimi>` | `dollars: 100000`, `rubies: 1000` | Pencere başına sınır. Satırı olmayan para birimleri kontrol edilmez. |
| `web-panel.enabled` | `false` | Tarayıcıda yönetici sayfası (salt okunur): toplamlar, sıralama, oyuncu arama, geçmiş, istatistikler. |
| `web-panel.bind` | `0.0.0.0` | `127.0.0.1` — yalnızca bu makine (SSH tüneli ile). |
| `web-panel.port` | `8765` | Port; barındırıcınızda açın. |
| `web-panel.token` | `""` | Giriş anahtarı; boş — `web-token.txt` içinde oluşturulur. İnternetten erişim için önüne HTTPS koyun. |

<a id="treasury-and-taxes"></a>
## Hazine ve vergiler

**Hazine** — vergiler, ücretler ve kayıplar kaybolmaz, buraya gelir; ödüller ve krediler buradan ödenebilir. `/treasury` — görüntüle; yöneticiler: `give`, `take`, `add`.

Dosyalar: `economy/treasury.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `treasury.enabled` | `true` | Açık/kapalı. |
| `treasury.command` / `aliases` | `treasury` / `[]` | Komut adı ve takma adlar. |
| `treasury.collect.<kaynak>` | `true` | Hazineye ne gider: `pay-tax`, `exchange-fee`, `wealth-tax`, `inactive-tax`, `loans`, `lottery`, `bounty`, `coinflip`, `casino`, `death`, `shop`, `subscriptions`, `map-transfer`, `realty`, `income-tax`, `insurance`, `private-blocks`. `false` — o para ekonomiden çıkar. |

**Servet vergisi** — her `interval-hours` saatte `threshold` üstündeki tutarın bir yüzdesi alınır. Örnek: eşik 1 000 000, %0.5, bakiye 3 000 000 → vergi 10 000.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `wealth-tax.enabled` | `false` | Açık/kapalı. |
| `wealth-tax.interval-hours` | `24` | Ne sıklıkla. |
| `wealth-tax.threshold` | `1000000` | Altındaki para hiç vergilenmez. |
| `wealth-tax.percent` | `0.5` | Eşiğin üstündeki kısmın yüzdesi. |
| `wealth-tax.currencies` / `maps` | `[]` | Yalnızca bu para birimleri / haritalar (boş — hepsi). |
| `wealth-tax.exempt-players` | `[]` | Hiç vergilenmeyen adlar (ayrıca `ibeconomy.tax.exempt` izni). |

**Pasif vergisi** — `after-days` gündür girmeyen oyuncular her `interval-hours` saatte bir yüzde kaybeder; paraları ekonomiye döner.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `inactive-tax.enabled` | `false` | Açık/kapalı. |
| `inactive-tax.after-days` | `60` | Girişsiz gün sayısı. |
| `inactive-tax.interval-hours` | `24` | Ne sıklıkla. |
| `inactive-tax.percent` | `5` | Bakiyenin yüzdesi. |
| `inactive-tax.min-balance` | `1000` | Asla bunun altına düşmez. |
| `inactive-tax.currencies` / `maps` | `[]` | Yalnızca bunlar (boş — hepsi). |

<a id="loans-deposits-undo-stats"></a>
## Krediler, vadeli mevduat, geri alma, istatistikler

**Sunucudan kredi** — `/loan take <tutar>`, `/loan repay [tutar|all]`.

Dosyalar: `economy/loans.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `loans.enabled` | `true` | Açık/kapalı. |
| `loans.command` / `aliases` | `loan` / `[credit]` | Komut. |
| `loans.currency` | `""` | Para birimi. |
| `loans.min-amount` / `max-amount` | `100` / `5000` | Kredi büyüklüğü. |
| `loans.max-by-bank-level.<seviye>` | `2: 10000`, `3: 25000` | Yüksek banka seviyelerinde daha büyük krediler. |
| `loans.interest-percent` | `10` | Borç = tutar + bu yüzde. |
| `loans.term-days` | `7` | Geri ödeme günü. |
| `loans.min-playtime-hours` | `5` | Kredi için gereken oyun saati. |
| `loans.from-treasury` | `false` | `true` — krediler hazineden verilir (hazine boşsa kredi yok). |
| `loans.overdue.fine-percent` | `5` | Gecikmede tek seferlik ceza. |
| `loans.overdue.block-transfers` | `true` | Gecikenler `/pay` kullanamaz, banknot yazamaz. |
| `loans.overdue.auto-collect` | `true` | Borç bakiyeden otomatik alınır. |

**Vadeli mevduat** — `/termdeposit open <plan> <tutar>`: para birkaç gün kilitlenir ve faizle döner; erken `close <id>` — faizsiz.

Dosyalar: `economy/term-deposits.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `term-deposits.enabled` | `true` | Açık/kapalı. |
| `term-deposits.command` / `aliases` | `termdeposit` / `[term]` | Komut. |
| `term-deposits.currency` | `""` | Para birimi. |
| `term-deposits.max-active` | `3` | Oyuncu başına aynı anda mevduat. |
| `term-deposits.interest-from-treasury` | `false` | `true` — faizi hazine öder (yetmezse faiz yok). |
| `term-deposits.plans.<plan>.days / percent / min / max` | `week: 7 / 3 / 1000 / 100000`, `month: 30 / 15 / 5000 / 500000` | Planlar: süre, faiz, en küçük ve en büyük tutar. Kendi planlarınızı ekleyin. |
| `undo.enabled` | `true` | `/eco undo <id>` `/eco history` içindeki bir işlemi geri alır; transfer gönderene döner. |
| `stats.enabled` | `true` | `/eco stats [gün]` ve web panelinin istatistik sayfası: oluşan ve çıkan para. |
| `stats.keep-days` | `200` | Tutulan günlük anlık görüntü günleri. |

<a id="pvp-and-games"></a>
## Ölümde kayıp, ödül avı, günlük ödül, piyango, yazı tura

**Ölümde kayıp** — oyuncular ölünce bakiyelerinin bir kısmını kaybeder (yalnızca listelenen haritalarda).

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `death-loss.enabled` | `false` | Açık/kapalı. |
| `death-loss.maps` | `[anarchy]` | Nerede çalışır. |
| `death-loss.only-pvp` | `true` | Yalnızca bir oyuncu öldürdüyse. |
| `death-loss.percent` | `10` | Bakiyenin yüzdesi. |
| `death-loss.max` | `0` | Üst sınır (`0` — yok). |
| `death-loss.min-balance` | `0` | Bunun altında hiçbir şey kaybedilmez. |
| `death-loss.to` | `killer` | Para nereye gider: `killer`, `banknote` (banknot olarak düşer), `treasury`, `none`. |
| `death-loss.no-killer` | `banknote` | Öldüren oyuncu yoksa aynısı (`only-pvp: false`). |

Etkilenmez: `ibeconomy.deathloss.exempt`; sigorta karşılayabilir.

**Ödül avı** — `/bounty set <oyuncu> <tutar>`; hedefi öldür, ödülü al.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `bounty.enabled` | `true` | Açık/kapalı. |
| `bounty.command` / `aliases` | `bounty` / `[hunt]` | Komut. |
| `bounty.currency` | `""` | Para birimi. |
| `bounty.min` / `max` | `100` / `0` | Sınırlar (`0` — azami yok). |
| `bounty.fee-percent` | `5` | Koyarken ücret (hazineye). |
| `bounty.expire-days` | `7` | Alınmayan ödüller koyanlara döner. |
| `bounty.maps` | `[]` | Yalnızca bu haritalarda. |
| `bounty.disabled-maps` | `[hub]` | Burada ödül konulamaz (hub); ödül konulduğu haritada alınır. |
| `bounty.menu` | `true` | `/bounty list` menü olarak. |
| `bounty.discord` | `true` | Discord'da duyur. |

**Günlük ödül** — `/daily`.

Dosyalar: `game/daily.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `daily.enabled` | `true` | Açık/kapalı. |
| `daily.command` / `aliases` | `daily` / `[reward]` | Komut. |
| `daily.currency` | `""` | Para birimi. |
| `daily.amount` | `100` | Temel ödül. |
| `daily.streak-bonus` | `50` | Art arda her gün için ek. |
| `daily.max-streak` | `7` | Seri burada büyümeyi bırakır. |
| `daily.cooldown-hours` | `20` | Ödüller arası saat. |
| `daily.reset-after-hours` | `48` | Daha uzun kaçırırsan seri baştan başlar. |
| `daily.multipliers.<izin>` | `ibeconomy.daily.vip: 1.5`, `ibeconomy.daily.premium: 2` | İzne göre çarpan; en büyüğü geçerli. Her izin adı çalışır. |
| `daily.disabled-maps` | `[]` | Orada `/daily` yok. |
| `daily.remind-on-join` | `true` | Hazır olduğunda girişte hatırlat. |
| `daily.hub-maps` | `[hub, lobby, spawn]` | Lobide `/daily` harita düğmeleri gösterir, oyuncu seçer. |
| `daily.reward-maps` | `[]` | Ödülün gidebileceği haritalar (boş — hepsi). `/daily <harita>` — doğrudan oraya. |
| `daily.choose-map` | `true` | `false` — düğmeler yerine "burada kullanılamaz". |

**Piyango** — `/lottery buy [adet]`.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `lottery.enabled` | `true` | Açık/kapalı. |
| `lottery.command` / `aliases` | `lottery` / `[lotto]` | Komut. |
| `lottery.currency` | `""` | Para birimi. |
| `lottery.ticket-price` | `100` | Bilet fiyatı. |
| `lottery.max-tickets` | `10` | Çekiliş başına oyuncu bileti. |
| `lottery.draw-every-hours` | `24` | Çekilişin ne sıklıkla yapıldığı. |
| `lottery.treasury-percent` | `10` | Havuzun hazineye giden payı. |
| `lottery.min-players` | `2` | Daha az oyuncu — havuz devreder. |
| `lottery.broadcast` / `discord` | `true` | Kazananı duyur. |

**Yazı tura** — 1.3.3 ile [kumarhaneye](#casino) taşındı (`casino.coinflip`); eski `coinflip:` bölümü kendiliğinden taşınır.

<a id="selling-and-shops"></a>
## Satış, bağış mağazası, abonelikler, madeni paralar, klanlar

**Sunucuya satış** — `/sell hand|all|<eşya>`, `/worth [eşya]`. Fiyatlar `shops/prices.yml` içinde.

Dosyalar: `shops/sell.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `sell.enabled` | `true` | Açık/kapalı (fiyatlar `[SellAll]` tabelaları için yine çalışır). |
| `sell.command` / `aliases` | `sell` / `[]` | Komut. |
| `sell.worth-command` | `worth` | Fiyat komutunun adı (boş — yok). |
| `sell.currency` | `""` | Para birimi. |
| `sell.daily-limit` | `50000` | Bir oyuncunun satarak günde kazanabileceği para (`0` — sınır yok). |
| `sell.plain-items-only` | `true` | Adlandırılmış ya da büyülü eşyalar alınmaz. |
| `sell.damaged-items` | `scaled` | 1.4.8: yıpranmış alet ve zırhlar: `scaled` — fiyat × kalan dayanıklılık, `full` — tam fiyat, `none` — alınmaz. |
| `sell.disabled-maps` | `[]` | Orada satış yok. |
| `sell.floating.enabled` | `false` | Değişken fiyatlar: çok satış fiyatı düşürür. |
| `sell.floating.step` | `640` | Her bu kadar satılan eşyada... |
| `sell.floating.drop-percent` | `5` | ...fiyat bu yüzde kadar düşer... |
| `sell.floating.min-percent` | `30` | ...ama temel fiyatın bu yüzdesinin altına inmez. |
| `sell.floating.recover-percent-per-hour` | `10` | Fiyatlar her saat toparlanır. |

**Bağış mağazası** — `/donateshop`, `shops/shop.yml` dosyasından konsol komutları çalıştıran bir menü.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `donation-shop.enabled` | `true` | Açık/kapalı. |
| `donation-shop.command` / `aliases` | `donateshop` / `[dshop]` | Komut. |
| `donation-shop.currency` | `rubies` | Ürünlerin varsayılan para birimi. |
| `donation-shop.disabled-maps` | `[hub]` | `shops.default` açılmayan haritalar (haritanın kendi bölümü, `shops.hub`, çalışır). |

**Abonelikler** — düzenli ödemeler: arazi vergisi, VIP ücreti, ne isterseniz. `/subscriptions` — ne zaman ne çekileceği.

Dosyalar: `economy/subscriptions.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `subscriptions.enabled` | `false` | Açık/kapalı. |
| `subscriptions.command` / `aliases` | `subscriptions` / `[subs]` | Komut. |
| `list.<id>.enabled` | `true` / `false` | 1.4.4: `false` — bu ödeme kapalı (örnekler kapalı). |
| `list.<id>.name` | `"{t:sub-name-vip}"` | Oyunculara gösterilen ad. `{t:anahtar}` — oyuncunun dilinde lang metni (`{t:sub-name-privat-tax}` — «Arazi vergisi»). |
| `list.<id>.permission` | `group.vip` | Kim öder (bu izne sahip oyuncular). Boş — herkes. |
| `list.<id>.currency` | `""` | Para birimi. |
| `list.<id>.amount` | `1000` | Sabit tutar. |
| `list.<id>.unit-placeholder` | `""` / `%ibeco_privat_count%` | Yer tutucudan bir sayı: `%ibeco_privat_count%` — oyuncunun blok arazileri (PlaceholderAPI gerekmez) veya PlaceholderAPI'den biri (`%griefprevention_claims%`). |
| `list.<id>.per-unit` | `0` / `50` | ...her birim bu kadar tutar. |
| `list.<id>.every-days` | `30` | Ne sıklıkla. |
| `list.<id>.to` | `treasury` | `treasury` ya da `none`. |
| `list.<id>.retry-hours` | `24` | Para yetmezse bundan sonra tekrar dene. |
| `list.<id>.maps` | `[]` | 1.4.3: hangi haritanın bakiyesinden kesileceği (ör. `[survival]` — arazilerin olduğu yer), oyuncu nerede olursa olsun. Boş — oyuncunun bulunduğu harita, ama hub'da asla (`no-income-maps`): orada hiçbir şey kesilmez ve «ödenmedi» yazmaz, ödeme oyuncu bir haritaya girene kadar bekler. |
| `list.<id>.on-success` / `on-fail` | `[]` / komutlar | Ödemeden sonra / oyuncu ödeyemediğinde konsol komutları (örn. rütbeyi al). |

**Madeni paralar** — `/coins withdraw <tutar>` eşya olarak madeni para verir, `/coins deposit [hand|all]` geri alır. Sunucu verilen paraları sayar, kopyalar reddedilir.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `coins.enabled` | `true` | Açık/kapalı. |
| `coins.command` / `aliases` | `coins` / `[coin]` | Komut. |
| `coins.currency` | `""` | Para birimi. |
| `coins.name` | `"&6Coin %value%"` | Eşyanın adı. |
| `coins.same-map-only` | `true` | Yalnızca alındığı haritada yatırılır. |
| `coins.right-click-deposit` | `true` | Madeni paraya sağ tık yatırır. |
| `coins.denominations.<değer>` | `1: GOLD_NUGGET`, `10: GOLD_INGOT`, `100: GOLD_BLOCK` | Değer → eşya. |

**Klan bankası** — `/clanbank`, PlaceholderAPI ile her klan eklentisiyle çalışır.

Dosyalar: `clans/clan-system.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `clan-system.enabled / provider / other-plugins / command / aliases / chat-command / admin-command / ally-command` | `true / auto / [SimpleClans, …] / clan / [clans] / cc / clanadmin / ac` | Kendi klanlar: açık/kapalı, kendi mi başka eklentinin mi (`auto`, `own`, `other`), diğer klan eklentilerinin listesi, komutlar. Diğer tüm klan ayarları `clans/clans.yml` dosyasındadır. [→](GUIDE.tr.md#clan-system) |
| `clan-system.base / tasks / boosters / salaries / alliances / wars / points: enabled` | `true` | Klan parçalarının anahtarları: üs, görevler, güçlendirici, maaş, ittifak, savaş, noktalar. [→](GUIDE.tr.md#clan-153) |
| `clans/clans.yml`: `create`, `disabled-maps`, `rejoin-hours`, `novice-days`, `invite-hours`, `roles`, `levels`, `xp`, `bank`, `vault`, `home`, `chat`, `friendly-fire`, `tag`, `tag-styles`, `rubies`, `wipe`, `inactive`, `base`, `tasks`, `boosters`, `salaries`, `alliances`, `wars`, `points`, `fame` | | Her ayar dosyanın içinde açıklanmıştır. [→](GUIDE.tr.md#clan-system) |
| `clans.enabled` | `true` | Açık/kapalı. |
| `clans.command` / `aliases` | `clanbank` / `[cbank]` | Komut. |
| `clans.currency` | `""` | Para birimi. |
| `clans.clan-placeholder` | `%simpleclans_clan_tag%` | Klan adını verir (Towny: `%townyadvanced_town%`). |
| `clans.leader-placeholder` | `%simpleclans_is_leader%` | Oyuncunun lider olup olmadığı (Towny: `%townyadvanced_is_mayor%`). |
| `clans.leader-values` | `["yes", "true"]` | "Lider" anlamına gelen değerler. Yalnızca liderler çeker. |
| `clans.show-in-top` | `false` | Klan bankaları sıralamada. |
| `clans.tax.enabled / amount / every-days` | `false / 100 / 7` | Üyeler düzenli olarak klan bankasına öder. |

<a id="bot-notifications-trade"></a>
## Discord botu, bildirimler, limitler, bağışlar, ödeme menüsü, takas

Dosyalar: `shops/donations.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `discord-bot.enabled` | `false` | Discord'da `!balance [oyuncu]` ve `!top [para birimi]` (DiscordSRV gerekir; hesabı `/discord link` ile bağlayın). |
| `discord-bot.prefix` | `!` | Komut ön eki. |
| `discord-bot.channels` | `[]` | Botun cevap verdiği kanal id'leri (boş — hepsi). |
| `discord-bot.top-map` | `default` | `!top` hangi haritaları gösterir: bir tane, bir liste ya da `all`. |
| `discord-bot.top-size` | `10` | `!top` içindeki sıra sayısı. |
| `discord-bot.commands.balance / top` | `balance / top` | Bot komutlarının adları. |
| `notifications.enabled` | `true` | Para geldiğinde hızlı çubuğun üstünde "+500$" ve bir ses. |
| `notifications.actionbar` | `true` | Eylem çubuğunda göster. |
| `notifications.sound` | `entity.experience_orb.pickup` | Ses (boş — yok). |
| `notifications.volume` / `pitch` | `0.6` / `1.4` | Ses düzeyi ve perdesi. |
| `notifications.income-only` | `true` | Yalnızca gelen para. |
| `notifications.min-amount` | `0` | Daha küçük tutarlar sessiz. |
| `notifications.types` | `[]` | Yalnızca bu işlem türleri (boş — hepsi). |
| `pay-limit.enabled` | `true` | Günlük `/pay` sınırı (oyun parası satışına karşı). |
| `pay-limit.limits.<para birimi>` | `dollars: 100000`, `rubies: 500` | Günlük sınır. Sınırsız: `ibeconomy.bypass.paylimit`. |
| `donations.enabled` | `true` | Bağış mağazaları için `ibtopup <oyuncu> <tutar> <ödeme-id>` (Tebex, EasyDonate). Bir ödeme id'si asla iki kez teslim edilmez. |
| `donations.command` / `aliases` | `ibtopup` / `[ibdonate]` | Komut. |
| `donations.console-only` | `true` | Yalnızca konsol/RCON çalıştırabilir; `false` — `ibeconomy.topup` iznine sahip oyuncular da. |
| `donations.currency` | `rubies` | Bağış para birimi. |
| `donations.broadcast` | `false` | Yüklemeleri sohbette duyur. |
| `donations.bonus` | `{}` | Yükleme bonusu: `1000: 10` — 1000'den itibaren %10. |
| `pay-menu.enabled` | `true` | Argümansız `/pay` oyuncu kafaları menüsü açar → tutar → onay. |
| `pay-menu.amounts` | `[10, 100, 1000, 10000, 100000]` | Tutar düğmeleri; "Başka tutar" sohbete yazılır. |
| `pay-menu.all-currencies` | `true` | Para birimini değiştiren bir düğme. |
| `pay-menu.hide-vanished` | `true` | Görünmez yöneticileri gizle. |
| `trade.enabled` | `true` | `/trade <oyuncu>` — eşya ve para için güvenli pencere; iki taraf da onaylar. |
| `trade.command` / `aliases` | `trade` / `[ibtrade]` | Komut. |
| `trade.max-distance` | `32` | Oyuncuların ne kadar yakın olması gerektiği (`0` — aynı haritanın her yerinde). |
| `trade.same-map` | `true` | Yalnızca aynı haritada takas: `max-distance: 0` olsa bile eşya ve para haritalar arasında geçmez. |
| `trade.currency` | `""` | Para birimi. |
| `trade.money-buttons` | `[100, 1000, 10000]` | "+tutar" düğmeleri. |

<a id="signs-holograms-greeting"></a>
## Tabelalar, hologramlar, herkese açık sıralama, karşılama, güncellemeler

**Tabelalar.** 1. satır etikettir. `[Buy]` — sunucudan al, `[Sell]` — sunucuya sat (yöneticiler oluşturur). Sandık üzerinde `[Trade]` — oyuncu dükkânı. `[SellAll]` — tüm envanteri `shops/prices.yml` fiyatlarından satar. 2. satır — miktar, 3. satır — eşya (`hand` — elinizdeki), 4. satır — fiyat (`100`, `100 rubies`, `[Trade]` için `B 100 : S 60`).

Dosyalar: `shops/signs.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `signs.enabled` | `true` | Açık/kapalı. |
| `signs.currency` | `""` | Varsayılan para birimi. |
| `signs.tags.buy / sell / trade / sellall` | `[Buy] / [Sell] / [Trade] / [SellAll]` | 1. satıra yazılan etiketler. |
| `signs.colors.*` | `&1` | Etiketin rengi. |

**Hologramlar** — dahili (TextDisplay, 1.19.4+). `/ibholo create [ad] <şablon> [argüman]`, `templates`, `set`, `text`, `move`, `delete`, `list`, `refresh`. Şablonlar, metinler, renkler ve animasyonlar `holograms/holograms-templates.yml` içinde (dosya her seçeneği açıklar); yerleştirilen hologramlar `holograms/holograms.yml` içinde.

Dosyalar: `holograms/holograms-settings.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `holograms.enabled` | `true` | Aç/kapat. |
| `holograms.command` / `aliases` | `ibholo` / `[ibhologram]` | Komut. |
| `holograms.size` | `10` | Yeni bir toptaki sıra sayısı (`/ibholo set <ad> size` birini değiştirir). |
| `holograms.animations` | `true` | Tüm hologramların animasyonları (tek biri: `/ibholo set <ad> animation on/off`). |
| `holograms.animation-ticks` | `2` | Kare hızı: `2` — saniyede 10, daha fazlası — daha yavaş. |
| `holograms.clicks` | `true` | Hologram ve düğme tıklamaları. |
| `holograms.click-cooldown-ms` | `600` | Bir oyuncunun tıklamaları arası bekleme. |
| `holograms.view-distance` | `48` | Hangi mesafeden hologram güncellenir ve kişisel hologram gösterilir. |
| `holograms.height` | `1.2` | Yeni hologramın ayaklarının kaç blok üstüne konacağı. |
| `holograms.separator` | `"&8&m       …"` | Şablonlardaki `{line}` çizgisi. |
| `holograms.earn-types` | `[DEPOSIT, REWARD, SELL, ...]` | `week` ve `day` için hangi işlemler kazanç sayılır. Transferleri de saymak için `PAY_IN` ekle. |
| `holograms/holograms-templates.yml`: `background-mode` · `line-spacing` | `block` · `0.1` | 1.4.1: `block` — metnin altında tek arka plan, `lines` — her satıra şerit, `none` — yok; şeritler arası boşluk satırın kesri olarak. `padding-top`/`padding-bottom` kesirli olabilir (0.5). Tek hologramda: `/ibholo set <ad> background-mode|line-spacing|padding-top <değer>`. [Kendi hologramların](GUIDE.tr.md#holograms). |

**Herkese açık sıralama** — oyuncular için bir web sayfası: tüm zamanlar, haftalık ve günlük sıralama. Giriş yok.

Dosyalar: `holograms/public-top.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `public-top.enabled` | `true` | Açık/kapalı. |
| `public-top.bind` / `port` | `0.0.0.0` / `8156` | Adres ve port. |
| `public-top.title` | `""` | Sayfa başlığı (boş — `lang/` içindeki standart başlık). |
| `public-top.language` | `""` | Sayfa dili (boş — `language`). |
| `public-top.size` | `25` | Gösterilen sıra sayısı. |
| `public-top.currencies` / `maps` | `[]` | Hangileri (boş — hepsi). |
| `public-top.head-url` | `https://mc-heads.net/avatar/{name}/32` | Kafa resimleri (boş — yok). |
| `public-top.head-source` | `skin` | `skin` — sunucudaki oyuncu skininden kafalar (CMI, SkinsRestorer, çevrimdışında da; sayfa `/head/<uuid>.png` sunar); `url` — eskisi gibi yalnızca `head-url`. 1.4.5. |
| `public-top.accent-color` | `#f2c14e` | Sayfanın ana rengi. |
| `public-top.refresh-seconds` / `cache-seconds` | `60` / `60` | Verilerin ne sıklıkla yenilendiği. |

**Girişte karşılama** — bloklarla çizilmiş bir kafa ve her haritadaki para, banka, sıralamadaki yer, kredi, günlük ödül ve düğmeler. Deneyin: `/ibe welcome [oyuncu]`.

Dosyalar: `admin/join-message.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `join-message.enabled` | `true` | Açık/kapalı. |
| `join-message.delay-ticks` | `20` | Girişten sonraki gecikme (20 tick = 1 sn). |
| `join-message.wait-for-login` | `true` | AuthMe ile — `/login` sonrası göster. |
| `join-message.cmi-hint` | `true` | CMI de karşılıyorsa konsolda ipucu. |
| `join-message.head.enabled` / `url` | `true` / `mc-heads.net/avatar/{name}/8` | 8×8 kafa. |
| `join-message.head.wait-seconds` | `5` | Karşılamadan önce skin için kaç saniye beklenir (skin eklentileri girişten 1–3 sn sonra uygular). 1.4.5. |
| `join-message.maps` | `[]` | Gösterilecek haritalar (boş — hepsi). |
| `join-message.hide-maps` | `[hub, lobby, spawn]` | Hiç gösterilmez. |
| `join-message.chat-width` | `320` | Sohbet genişliği (piksel): karşılamanın uzun satırı alta geçer ve başın yanında kalır. |
| `join-message.hide-empty-maps` | `false` | Boş haritaları atla. |
| `join-message.show.balances / bank / top / loan / daily / buttons` | `true` | Hangi satırların gösterileceği. |
| `join-message.buttons.bank / daily / history` | `/bank`, `/daily`, `/history` | Düğme komutları (boş — düğme yok). |
| `join-message.extra-lines` | `[]` | Kendi satırlarınız (renkler ve placeholder'lar çalışır). |

**Güncelleme kontrolü** — yeni sürümü arar ve yöneticilere bildirir (`ibeconomy.update.notify`). Hiçbir şey kendiliğinden kurulmaz. `/ibe update` şimdi kontrol eder.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `update-check.enabled` | `true` | Açık/kapalı. |
| `update-check.notify-admins` | `true` | Girişte yöneticilere bildir. |
| `update-check.interval-seconds` | `3600` | Ne sıklıkla (en az 60). |
| `update-check.source` | `auto` | `auto` — önce Spigot, sonra GitHub; `spigot`; `github`. |
| `update-check.github-fallback` | `true` | Spigot cevap vermezse GitHub kullan. |
| `update-check.spigot-resource-id` | `141083` | Spigot'taki eklenti sayfası. |
| `metrics` | `true` | Anonim [bStats](https://bstats.org) istatistiği: sunucu sayısı, çevrimiçi oyuncu, sürümler, ülke. 1.5.4'ten beri ayrıca: hafta içinde kullanılan özellikler, nelerin kapalı veya açık olduğu, dil, harita ve para birimi sayısı, depolama türü, komşu eklentiler, toplam oyuncu, klan, hologram, tüccar ve işlem sayısı. Yalnızca sayılar ve özellik adları: IP, oyuncu adı, sunucu, harita veya para birimi adı ve para miktarı yok. Kapatmak: burada `false` veya `plugins/bStats/config.yml` içinde `enabled: false`. |

<a id="command-names"></a>
## Komut adları

`commands` ana komutları yeniden adlandırır. Her birinde `enabled`, `name`, `aliases` var; `enabled: false` — komut kaydedilmez. Yeniden başlatma gerekir.

Dosyalar: `economy/bank.yml`

| Komut | Varsayılan ad | Varsayılan takma adlar |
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

`commands.override-other-plugins: true` — CMI ya da EssentialsX kaydetmiş olsa bile bu adları al. Diğer özelliklerin `command` ve `aliases` ayarları kendi bölümlerindedir.

<a id="seasons-maps-realty"></a>
## Sezonlar, haritalar arası para, bölge mağazası

Dosyalar: `economy/map-transfer.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `seasons.enabled` | `true` | Harita sıfırlamasından önce (`/ibe reset`) haritanın sıralaması sezon olarak kaydedilir; `/halloffame <harita> [n]`. |
| `seasons.command` / `aliases` | `halloffame` / `[hof, seasons]` | Komut. |
| `seasons.keep-top` | `10` | Kaydedilen sıra sayısı. |
| `seasons.backup-before-wipe` | `true` | Her sıfırlamadan önce tam bakiye yedeği. |
| `map-transfer.enabled` | `true` | `/mapmoney <hedef> <tutar>` — kendi paranı ücretle başka bir haritaya taşı. |
| `map-transfer.command` / `aliases` | `mapmoney` / `[movemoney]` | Komut. |
| `map-transfer.currency` | `""` | Para birimi. |
| `map-transfer.no-return` | `true` | Anarşi → Hayatta Kalma sonrası asla Hayatta Kalma → Anarşi (gidip gelme yok). |
| `map-transfer.once` | `false` | Her rota yalnızca bir kez. |
| `map-transfer.min` | `100` | En küçük tutar. |
| `map-transfer.daily-limit` | `0` | Günlük (`0` — sınır yok). |
| `map-transfer.routes` | `[]` | İzinli rotalar: `- {from: anarchy, to: survival, fee-percent: 30}`; `*` — her harita. Rota yoksa izin yok. |

**Bölge mağazası** (WorldGuard 7 gerekir). Bir bölge oluşturun (`/rg define house1`), sonra `/realty add house1 sale 50000` ya da `rent 5000 7`.

Dosyalar: `land/realty.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `realty.enabled` | `true` | Açık/kapalı. |
| `realty.command` / `aliases` | `realty` / `[estate, houses]` | Komut. |
| `realty.currency` | `""` | Varsayılan para birimi. |
| `realty.max-owned` | `3` | Oyuncu başına bölge (`0` — sınır yok; `ibeconomy.realty.unlimited`). |
| `realty.sell-back-percent` | `50` | `/realty sell` bu yüzdeyi geri verir. |
| `realty.warn-hours` | `24` | Kira bitmeden hatırlatma. |
| `realty.confirm-menu` | `true` | Satın almaları menüde onayla. |
| `realty.label.enabled` | `true` | Evlerin yanlarında "Satılık" yazıları. |
| `realty.label.new-houses` | `true` | Yeni evlere konulsun mu. |
| `realty.label.sides` | `[north, south, east, west]` | Hangi yönlerde. |
| `realty.label.height` | `1.2` | Yazının altının yerden yüksekliği, blok. |
| `realty.label.template` | `house` | `holograms-templates.yml` şablonu. |
| `realty.cleanup.command-days` | `180` | Gün yazılmazsa `/realty cleanup`. |
| `realty.cleanup.min-days` | `180` | Daha azı reddedilir (yarım yıl). |
| `realty.cleanup.refund-percent` | `75` | 1.4.4: ev aktif olmama yüzünden alındığında sahibine dönen fiyat yüzdesi (`0` — hiç). |
| `realty.cleanup.auto` | `false` | 1.4.4: günde bir kez `auto-days` gündür girmeyen sahiplerin evlerini al. |
| `realty.cleanup.auto-days` | `365` | Otomatik temizlik süresi (bir yıl). [Nasıl çalışır](GUIDE.tr.md#realty-cleanup). |

<a id="earnings-and-mines"></a>
## Kazançlar ve madenler

**Kazançlar** — moblar ve cevherler için para, dakikada bir ödenir.

Dosyalar: `economy/earnings.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `earnings.enabled` | `true` | Açık/kapalı. |
| `earnings.currency` | `""` | Para birimi. |
| `earnings.maps` / `disabled-maps` | `[]` / `[survival]` | Nerede öder / nerede asla. |
| `earnings.ores-only-in-mines` | `false` | Cevher yalnızca madenlerde öder. |
| `earnings.action-bar` | `true` | "+tutar" göster. |
| `earnings.vip-bonus-percent` | `0` | `ibeconomy.earn.vip` için ek. |
| `earnings.chunk-kill-limit` | `30` | Pencere başına bir chunk'ta ödeme yapan mob sayısı: mob çiftlikleri ödemeyi keser. `0` — sınır yok. |
| `earnings.chunk-window-minutes` | `10` | Pencere. |
| `earnings.anti-abuse.no-spawner-mobs` | `true` | Spawner, yumurta, üreme moblar, golemler ve bölünen balçıklar ödemez. |
| `earnings.anti-abuse.no-placed-blocks` | `true` | Oyuncuların koyduğu bloklar ödemez. |
| `earnings.anti-abuse.no-silk-touch` | `true` | İpeksi dokunuş ödemez. |
| `earnings.anti-abuse.hourly-cap` | `2000` | Saatlik azami kazanç (`0` — sınır yok). |
| `earnings.mobs.<MOB>` | `ZOMBIE: 2`, `ENDERMAN: 5`... | Mob başına para. |
| `earnings.ores.<BLOK>` | `DIAMOND_ORE: 15`... | Cevher başına para. |

**Madenler** — kendiliğinden cevherle dolan alanlar. `/ibmine wand` ile seçin (ya da WorldEdit, ya da `pos1`/`pos2`), sonra `/ibmine create <ad> [bloklar|copy]`.

Dosyalar: `game/mines-settings.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `mines.enabled` | `true` | Açık/kapalı. |
| `mines.command` / `aliases` | `ibmine` / `[mine]` | Komut. |
| `mines.default-blocks` | `{STONE: 60, COAL_ORE: 20, IRON_ORE: 15, GOLD_ORE: 5, DIAMOND_ORE: 3}` | `/ibmine create <ad>` karışımı (blok: ağırlık). |
| `mines.wand-item` | `GOLDEN_AXE` | Seçim baltası. |
| `mines.auto-pickup` | `true` | Düşenler doğrudan kıranın envanterine gider; sığmayan yalnızca onun için yerde kalır. |
| `mines.auto-pickup-exp` | `true` | Cevher deneyimi de doğrudan ona gider. |
| `mines.open-in-regions` | `true` | Başka bir WorldGuard bölgesinin (hub, spawn) içindeki yeni maden, yalnızca madenin kendisinde blok kırdırır |

`game/mines.yml` içinde her maden: `world`, `min`, `max`, `blocks`, `interval-minutes` (`0` — zamanlayıcı yok), `reset-percent` (bu kadarı kazılınca doldur).

<a id="more-features"></a>
## Gelir vergisi, hedefler, davetler, sigorta, oyuncu kredileri, yan hesap koruması, promosyon kodları, Bedrock

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `income-tax.enabled` | `false` | Gelirin bir yüzdesi hazineye gider. |
| `income-tax.currency` | `""` | Para birimi. |
| `income-tax.percent` | `5` | Yüzde. |
| `income-tax.min-income` | `0` | Daha küçük gelir vergilenmez. |
| `income-tax.types` | `[EARN, SELL, SIGN_SELL]` | Vergilenen gelir: ayrıca `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, CASINO_WIN, HOUSE_WIN, INTEREST`. |
| `income-tax.disabled-maps` | `[]` | Orada vergi yok. |
| `server-goals.enabled` | `true` | Oyuncular birlikte para toplar: `/goal give <hedef> <tutar>`; hedefe ulaşınca komutlarınız çalışır. |
| `server-goals.command` / `aliases` | `goal` / `[goals, crowdfund]` | Komut. |
| `server-goals.announce-from` | `1000` | Bu tutardan itibaren katkıları duyur (`0` — asla). |
| `server-goals.goals.<id>` | `{}` | `name`, `currency`, `target`, `commands`. Ya da oyunda oluşturun: `/goal create`. |
| `referrals.enabled` | `true` | Yeni oyuncu `/referral <davet-eden>` yazar; biraz oyun süresinden sonra ikisi de ödül alır. |
| `referrals.command` / `aliases` | `referral` / `[ref, invitedby]` | Komut. |
| `referrals.currency` | `""` | Para birimi. |
| `referrals.claim-within-minutes` | `60` | Yeni oyuncu davet edeni bu oyun süresi içinde belirtmeli. |
| `referrals.required-minutes` | `120` | Ödemeden önceki oyun süresi. |
| `referrals.reward-referrer` / `reward-invitee` | `500` / `250` | Ödüller. |
| `referrals.max-per-player` | `20` | Oyuncu başına sayılan davetler. |
| `referrals.block-same-ip` | `true` | Kendi yan hesabınızı davet edemezsiniz. |
| `referrals.commands` | `[]` | Komutlar (`%player%` — yeni oyuncu, `%inviter%`). |
| `insurance.enabled` | `true` | `/insurance buy <gün>` — sigortalıyken ölünce para kaybetmezsin. |
| `insurance.command` / `aliases` | `insurance` / `[insure]` | Komut. |
| `insurance.currency` | `""` | Para birimi. |
| `insurance.price-per-day` | `100` | Fiyat. |
| `insurance.max-days` | `30` | En uzun sigorta. |
| `insurance.cover-percent` | `100` | Kaybın ne kadarının karşılandığı. |
| `player-loans.enabled` | `true` | `/lend <oyuncu> <tutar> <yüzde> <gün>` — oyuncular arası krediler. |
| `player-loans.command` / `aliases` | `lend` / `[p2ploan]` | Komut. |
| `player-loans.currency` | `""` | Para birimi. |
| `player-loans.max-active-per-borrower` | `3` | Borçlu başına aynı anda kredi. |
| `player-loans.max-percent` / `max-days` | `30` / `14` | Bir teklifin sınırları. |
| `player-loans.min-amount` / `max-amount` | `10` / `0` | Tutar sınırları (`0` — yok). |
| `player-loans.overdue-blocks-transfers` | `true` | Geciken borçlular ödeyene kadar para gönderemez. |
| `alt-protection.enabled` | `true` | Aynı IP'den oyuncular arası transferleri kontrol eder. |
| `alt-protection.mode` | `notify` | `notify` — izin ver ve yöneticilere bildir; `block` — reddet. |
| `alt-protection.remember-ips` | `5` | Oyuncu başına hatırlanan son IP'ler. |
| `alt-protection.checks` | `[pay, trade, lend, referral]` | Neyin kontrol edildiği. Kontrol edilmeyen: `ibeconomy.alts.bypass`. |
| `promo-codes.enabled` | `true` | `/promo <kod>`. |
| `promo-codes.command` / `aliases` | `promo` / `[promocode]` | Komut. |
| `promo-codes.codes.<KOD>` | `{}` | `amount`, `currency`, `uses` (`0` — sınırsız), `per-player`, `expires` (`YYYY-AA-GG`), `permission`, `commands`. |
| `bedrock-menus.enabled` | `true` | Bedrock oyuncuları (Geyser + Floodgate) sandık menüleri yerine formlar görür. |
| `bedrock-menus.max-buttons` | `54` | Form başına düğme. |

<a id="top-rewards"></a>
## Sıralama ödülleri

Bir dönemin en iyi oyuncularına ödüller, her haritada ayrı.

Dosyalar: `holograms/top-rewards.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `top-rewards.enabled` | `true` | Açık/kapalı. |
| `top-rewards.command` / `aliases` | `toprewards` / `[topprizes]` | Komut. |
| `top-rewards.currency` | `""` | Para birimi. |
| `top-rewards.by` | `earned` | `earned` — dönemde en çok kazanan (transferler sayılmaz); `balance` — sonunda en çok parası olan. |
| `top-rewards.from-treasury` | `true` | Ödüller hazineden çıkar; yetmezse ödül küçülür (`/treasury add`). `false` — yeni para. |
| `top-rewards.maps` / `skip-maps` | `[]` / `[hub]` | Hangi haritalar (boş — hepsi) / hangileri atlanır. |
| `top-rewards.broadcast` / `discord` | `true` | Kazananları duyur. |
| `periods.<ad>.enabled` | `true` | Dönem açık/kapalı (`week`, `month` ya da kendi döneminiz). |
| `periods.<ad>.days` | `7` / `30` | Uzunluk. |
| `periods.<ad>.rewards` | `[5000, 3000, 1000]` / `[15000, 9000, 3000]` | 1., 2., 3.... sıra ödülü. |
| `periods.<ad>.commands` | `[]` | Sıraya göre komutlar: sıra başına bir liste, `%player%`, `%place%`. |

<a id="block-privates"></a>
## Blokla korumalar

Oyuncu bir koruma bloğu koyar ve etrafında bir WorldGuard bölgesi oluşur (WorldGuard 7 gerekir). Her haritanın `maps` içinde kendi ayarları vardır. Komutlar: `/privat`, `/phome`.

Dosyalar: `land/private-blocks.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `private-blocks.enabled` | `true` | Açık/kapalı. |
| `private-blocks.command` / `aliases` | `privat` / `[privates]` | Komut. |
| `private-blocks.home-command-enabled` | `true` | `/phome` açık/kapalı. |
| `private-blocks.home-command` / `home-aliases` | `phome` / `[privathome]` | Işınlanma komutu. |
| `private-blocks.cleanup.command-days` | `180` | 1.4.4: gün yazılmazsa `/privat cleanup`. |
| `private-blocks.cleanup.auto` | `false` | 1.4.4: günde bir kez `auto-days` gündür girmeyen oyuncuların arazilerini sil. |
| `private-blocks.cleanup.auto-days` | `365` | Otomatik temizlik süresi (bir yıl). [Nasıl çalışır](GUIDE.tr.md#privat-cleanup). |
| `maps.<harita>` | `anarchy`, `survival` | Bir koruma haritası, ad serbest. Başka bir harita eklemek için bloğu kopyalayın. |

### `size` ve `height` nasıl çalışır

Koruma bloğu merkezdir. Bölge her yöne aynı sayıda blok uzanır:

- **Genişlik ve uzunluk** — `size`. Bloğun kendisi artı her yana `(size − 1) / 2` blok: `size: 5` 2 + 1 + 2 = 5 bloktur. Blok tam ortada dursun diye tek sayılar (5, 7, 11...) kullanın.
- **Yükseklik** — bloktan **aşağı** `height` blok, bloğun kendi katmanı ve **yukarı** `height` blok. Toplam yükseklik = `height` + 1 + `height`.
- **Küp** (anarşi) için `height = (size − 1) / 2` gerekir:

| Tür | `size` | `height` | Aşağı + blok + yukarı | Bölge |
|---|---|---|---|---|
| demir | 5 | 2 | 2 + 1 + 2 = 5 | 5×5×5 |
| altın | 7 | 3 | 3 + 1 + 3 = 7 | 7×7×7 |
| elmas | 11 | 5 | 5 + 1 + 5 = 11 | 11×11×11 |
| zümrüt | 15 | 7 | 7 + 1 + 7 = 15 | 15×15×15 |
| netherit | 71 | 35 | 35 + 1 + 35 = 71 | 71×71×71 |

- **`height: 0`** — ana kayadan gökyüzüne dünyanın tüm yüksekliği (hayatta kalmada varsayılan). Bir koruma asla dünyadan yüksek olmaz.
- Her şekil mümkün: `size: 11, height: 10` 11×11 ve 21 blok yüksekliktedir.
- Yeni bir `height` ya da `size` yalnızca değişiklikten sonra konan korumalar için geçerlidir; konmuş olanlar boyutunu korur.
- 1.2.2, `height: 0` olan anarşi türlerini bir kez küpe çevirdi. Sonrasında değerler sizindir.

Her haritanın içindeki ayarlar (anarşi değeri / hayatta kalma değeri):

Dosyalar: `land/private-blocks.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `enabled` | `true` / `true` | Harita açık/kapalı. |
| `worlds` | `[anarchy]` / `[survival]` | Haritanın dünyaları, adlar sunucu klasöründeki gibi (nether ve end ayrı dünyalardır). Başka yerde blok normal bloktur. |
| `source` | `any` | `any` — böyle her blok korumaya dönüşür (üretilmiş, kazılmış); `item` — yalnızca `/privat give` ya da `/privat shop` blokları. |
| `sneak-places-normal-block` | `true` | Eğilerek normal blok konur. |
| `limit` | `3` | Haritada oyuncu başına koruma. Daha fazlası: `ibeconomy.privat.limit.<n>` ya da `ibeconomy.privat.unlimited`. |
| `max-members` | `10` | Koruma başına oyuncu (`/privat add`). |
| `priority` | `10` | Bölge önceliği. Doğma noktasına ve lobiye 10+ verin, korumalar onlarla asla çakışmaz. |
| `allow-inside-lower-priority` | `true` | Koruma, daha düşük öncelikli büyük alanların içinde durabilir; orada onun kuralları geçer. |
| `currency` | `""` | Mağaza, onarım ve kalkan para birimi. |
| `flags` | `pvp: allow` / `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` | Her yeni korumanın WorldGuard bayrakları. Her bayrak çalışır (`use: deny`, `greeting: "metin"`). |
| `types.<tür>.block` | `IRON_BLOCK`... | Korumaya dönüşen blok. Kendi türlerinizi ekleyin. |
| `types.<tür>.name` | `""` | Oyunculara ad (boş — `lang/` içinden `privat-type-<tür>`). |
| `types.<tür>.size` | `5 / 7 / 11 / 15 / 71` | Genişlik ve uzunluk. |
| `types.<tür>.height` | anarşi `2 / 3 / 5 / 7 / 35`, hayatta kalma `0` | `0` — dünyanın tüm yüksekliği. `N` — N blok yukarı ve N aşağı, yukarıya bakın. Yeni yükseklik — yalnızca yeni korumalar için. |
| `types.<tür>.durability` / `max-durability` | `1 / 3` ... `5 / 8` | Başlangıçta / yükseltmelerden sonra can. |
| `types.<tür>.price` | `500 / 1500 / 5000 / 15000`, netherite `20` | `/privat shop` fiyatı. `0` — satılmaz. Yeni sunucu: demir, altın, elmas, zümrüt. Güncellemeden sonra: `0`. |
| `shop.title / rows / frame / fill` | `"" / 3 / GRAY_STAINED_GLASS_PANE / ""` | Mağaza penceresinin görünümü: başlık, satırlar (`0` — gerektiği kadar), çerçeve ve dolgu camı. Bloğun yeri — `types.<tür>.slot`. |
| `private-blocks.choose.title / frame / fill` | `"" / GRAY_STAINED_GLASS_PANE / ""` | Hub'da harita seçilen pencere: başlık (boş — olağan), çerçeve ve dolgu camı. Haritaların `shop.frame` ayarı onu değiştirmez. |
| `shop.group` | `""` | Aynı sözcüğü taşıyan haritalar, harita seçerken tek düğme altındadır. Boş — kendiliğinden: `anarchy1`, `anarchy2` → anarchy. |
| `types.<tür>.repair-price` / `upgrade-price` | `500 / 5000` ... | Puan başına onarım / seviye başına yükseltme. |
| `types.<tür>.hidden` | — | `true` — tür baştan gizlidir. |
| `types.<tür>.source` | `""`, netherite `item` | Bloğun kaynağı: `any` — üretilen de olur, `item` — yalnızca satın alınan veya verilen; boş — haritanın `source` değeri. |
| `types.<tür>.currency` | `""`, netherite `rubies` | `/privat shop` fiyatının para birimi (`rubies` — yakut); boş — haritanın `currency` değeri. |
| `damaged-by` | anarşi `[TNT, CREEPER, END_CRYSTAL, WITHER, ...]`, hayatta kalma `[]` | Dayanıklılığı ne düşürür. `[]` — kalıcı korumalar: kalp yok, menüde onarım ve yükseltme yok. |
| `damage-radius` | `4.0` | Bundan yakın patlamalar 1 düşürür. 0'da blok kaybolur ve koruma silinir. |
| `damage-when-cancelled` | `true` | Bir WorldGuard bayrağı patlamayı iptal etse bile dayanıklılık düşür. |
| `explosions-break-blocks` | `true` / `false` | TNT başkasının korumasındaki blokları kırar (baskınlar). |
| `raid.seconds` | `120` | Vuruştan sonra baskın modu: kaldırma, onarım ya da kalkan yok. |
| `raid.notify` | `true` / `false` | Sahibe ve üyelere başlık, ses ve mesaj. |
| `repair-delay-minutes` | `10` | Onarım ancak son patlamadan bu kadar sonra. |
| `shield.enabled` | `true` / `false` | Ücretli baskın kalkanı: patlamalar hiçbir şey yapmaz. |
| `shield.currency / price-per-hour / max-hours / cooldown-hours / options` | `"" / 2000 / 12 / 24 / [1, 3, 6, 12]` | Para birimi, fiyat, en uzun kalkan, kalkanlar arası bekleme, menü seçenekleri. |
| `hide.enabled` | `true` / `false` | Gizli koruma: hologramı yalnızca üyeler görür. |
| `hide.currency` / `price` | `rubies` / `100` | Fiyatı. |
| `effects.enabled` | `true` | Korumalarının içindeki üyelere efektler. |
| `effects.minutes` | `60` | Satın alınan efektin süresi. |
| `effects.list.<efekt>` | `invisibility, resistance, haste, speed, regeneration, night_vision` | `price`, `currency` (`""` — para, `rubies`), `level`, `types` (boş — tüm türler), `icon`. |
| `enter-leave-message` | `chat` | Kendi korumana girip çıkarken mesaj: `chat`, `actionbar`, `off`. |
| `hologram.enabled` | `true` | Bloğun üstünde hologram. |
| `hologram.lines` | `[type, owner, size, durability, shield, id]` / `[type, owner, size, id]` | Satırlar: `type, owner, size, durability` (kalpler), `shield`, `id`. Dayanıklılık ve kalkan yalnızca haritada varsa görünür. `lines` yoksa — otomatik. |
| `hologram.height` | `1.3` | Bloğun üstündeki yükseklik. |
| `hologram.view-range` | `0.5` | Görüş mesafesi (`1.0` ≈ 64 blok). |
| `hologram.owner-toggle` | `true` | `/privat holo off` — bloğunuzun üstündeki yazıyı kaldır veya geri getir. |
| `border-seconds` | `5` | Koyduktan sonra parçacık sınırı. |
| `lightning-on-place` | `false` | Koyarken zararsız şimşek. |
| `sounds.create` / `raid` | `block.beacon.activate` / `entity.wither.spawn` | Sesler. |
| `home.enabled` | `true` | `/phome [n]`. |
| `home.members` | `true` | Üyeler de ışınlanabilir. |
| `home.from-worlds` | `[]` | Nereden (boş — her yerden). |
| `home.warmup-seconds` | `5` | Işınlanmadan önce kıpırdamadan bekle (yöneticiler — hemen). |
| `home.cooldown-seconds` | `60` | Işınlanmalar arası bekleme. |
| `shop.enabled` | `true` | `/privat shop` — koruma blokları satın al. |
| `shop.worlds` | `[]` | Başka nerede açılır (örn. lobi). |
| `shop.pay-map` | `""` | Hangi haritanın parasıyla (boş — oyuncunun bulunduğu harita). |

<a id="traders"></a>
## Tüccarlar (NPC)

Başka eklenti olmadan kendi tüccarların: `/ibtrader create <id> [şablon|mob]`. Tüccarlar ve eşyalar `shops/traders.yml` içinde saklanır — her eşya ayarı orada açıklanır (`buy`, `sell`, `amount`, `stock`, `restock-minutes`, `daily-limit`, `permission`, `commands`, `price-drop-percent`...). Şablonlar `shops/traders-templates.yml` içindedir: oradaki ad ve alt yazılar `{t:trader-preset-farmer}` gibi anahtarlardır ve sunucu dilinde (`language`) gösterilir, yani dil değişince tüccarlar kendiliğinden çevrilir. 1.3.1 ile eski `shops/traders.yml` açılışta kendiliğinden bölünür: yerleştirilen tüccarlar kalır, kendi ve değiştirilmiş şablonlar `shops/traders-templates.yml` dosyasına taşınır, eski dosyanın kopyası `shops/traders.yml.1.3.0.bak` olarak saklanır.

Dosyalar: `shops/traders-settings.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `traders.enabled` | `true` | Aç/kapat. |
| `traders.command` / `aliases` | `ibtrader` / `[ibnpc, traders]` | Yönetici komutu. |
| `traders.look-at-players` | `true` | Yeni tüccarlar en yakın oyuncuya döner. |
| `traders.remote-permission` | `""` | **Menüden — herkes için (1.5.4).** Her oyuncu tüccarı NPC'ye gitmeden menü düğmesiyle (`trader:ore-buyer`) açar. Yalnız ayrıcalıklılar için mi? `shops/traders-settings.yml` içine `traders.remote-permission: "ibeconomy.trader.remote"` yaz (tek mağaza: `ibeconomy.trader.remote.ore-buyer`) ve gruba ver. Sol tık alır, sağ tık satar. |
| `traders.animations` | `true` | Baş üstünde animasyonlu ad. |
| `traders.name-animation` | `"shimmer,#FFD36E,#FFFFFF,bold"` | Ad animasyonu (`none` — sabit). |
| `traders.label-background` | `"#90101018"` | Ad arka planı (`#AARRGGBB`, `none`). |
| `traders.label-template` | `trader` | 1.4.1: tüccarların üstündeki yazının hologram şablonu (`holograms/holograms-templates.yml`): satırlar, genişlik, arka plan, boyut, çerçeve, kişisel satırlar. Bir tüccara özel: `/ibtrader set <id> label <şablon>`. `""` — basit yazı (yukarıdaki iki ayar). |
| `traders.buy-to-treasury` | `true` | Alımlardan gelen para hazineye gider. |
| `traders.sell-from-treasury` | `false` | `true` — tüccarın aldıklarını hazine öder (para yoksa işlem yok); `false` — `/sell` gibi yeni para. |

İzinler: `ibeconomy.trader.admin` (OP) — `/ibtrader`; `ibeconomy.trader.use` (herkes) — ticaret. Geçmişte ve istatistiklerde işlemler `TRADER_BUY` / `TRADER_SELL` olarak görünür.

<a id="cases"></a>
## Kasalar

Başka eklenti olmadan kendi kasaların: `/ibcase create <id> <şablon>` baktığın bloğu kasaya çevirir. Yerleştirilen kasalar `cases/cases.yml` içinde; şablonlar `cases/cases-templates.yml` içinde saklanır: içerik (`weight`, `rarity`, `item`, `money`, `rank` + `time`, `key`, `totem`, `xp`, `commands` ile `rewards`), fiyat (`price`, `currency`), `key`, `free-every-hours`, `daily-limit`, `pity` ve `rarities`, `ranks` (`weight` içeren LuckPerms grupları) ile büyülü `totems` bölümleri. `{t:key}` adları sunucu dilinde (`language`) gösterilir. Anahtarlar: `/ibcase givekey <oyuncu> <şablon> [adet] [virtual|item]`.

Dosyalar: `cases/cases-settings.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `cases.enabled` | `true` | Açık/kapalı. |
| `cases.disabled-maps` | `[hub]` | Kasaların çalışmadığı haritalar. Haritası olan kasa (`/ibcase create <id> <şablon> <harita>`) hub'da bile o haritaya öder. |
| `cases.command` / `aliases` | `ibcase` / `[cases, crates]` | Komut. |
| `cases.animation` | `circle` | Blokta: `circle` (varsayılan) · `spin` · `beam` · `quad` · `roulette` · `wheel` · `blind` — [rehbere](GUIDE.tr.md#case-animations) bak. |
| `cases.menu-animation` | `roulette` | Bloksuz (hologram, NPC, `/ibe open`): `roulette` (varsayılan) · `wheel` · `blind` · `quad`. |
| `cases.lower-rank` | `reroll` | Oyuncunun zaten sahip olduğu ya da daha düşük bir rütbe çıktı: `reroll` — başka ödül; `compensate` — anahtarı ya da parayı geri ver. |
| `cases.show-chances` | `true` | Menüde yüzdeler. |
| `cases.broadcast` / `discord` | `true` / `true` | `broadcast: true` olan nadirliklerin ödüllerini sohbette / Discord'da duyur. |
| `cases.command-open` | `false` | Oyuncular her kasanın menüsünü `/ibcase open <şablon>` ile açabilir. |
| `cases.hologram` / `animations` | `true` / `true` | Bloğun üstündeki yazı / animasyonu. |
| `cases.fireworks` | `true` | Destansı ve efsanevi ödüllerde havai fişek. |
| `cases.name-animation` | `"gradient,#FFB347,#FF5E62,bold"` | Ad animasyonu (`none` — sabit). |
| `cases.label-background` | `"#90101018"` | Hologram arka planı (`#AARRGGBB`). |
| `cases.hologram-height` / `icon-height` / `view-distance` | `1.15` / `0.45` / `48` | Bloğun üstündeki yükseklikler ve görünme mesafesi. |
| `cases.key-item` | `TRIPWIRE_HOOK` | Eşya anahtarın görünümü. |
| `cases.history-size` | `20` | `/ibcase history` kaç son ödülü tutar. |
| `cases.above` | `none` | Kasanın üstü: `none` (sadece yazı) · `key` · `preview` (ödüller sırayla). |
| `cases.effect` / `effect-color` | `ring` / `""` | Kasanın çevresinde parçacıklar: `helix` · `ring` · `vortex` · `beacon` · `sparkle` · `flame` · `none`; renk `#RRGGBB`. |

`animation`, `menu-animation` varsayılanlardır; `animation`, `effect`, `effect-color`, `above` ve `hologram` her kasa için `cases/cases-templates.yml` içinde verilebilir — kasadaki satır geçerlidir.

**Haritaya özel ödüller (1.5.0):** `cases/cases-templates.yml` içinde kasanın `maps` bölümü. `maps: {}` — her yerde ortak ödüller. Harita adı `world-groups` içindeki grup, kısa adı ya da dünya adıdır; bilinmeyen ad için konsolda uyarı çıkar. Komutla: `/ibcase template map donate here copy|empty|reset` ve `/ibcase addprize`. → [Tek kasa, her haritada kendi ödülleri (1.5.0)](GUIDE.tr.md#case-maps)

İzinler: `ibeconomy.case.admin` (OP) — kasa oluşturma, anahtar ve totemler; `ibeconomy.case.use` (herkes) — açma. Geçmişteki para işlemleri: `CASE_OPEN` / `CASE_WIN` / `CASE_REFUND`. Yer tutucular: `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` (+ `_<şablon>`), `%ibeco_cases_opened%`.

<a id="currency-files"></a>
## Para birimi dosyaları

`currencies/` içindeki her dosya bir para birimidir; dosya adı id'sidir (`dollars`, `rubies`). Para birimi eklemek için bir dosyayı kopyalayın.

| Ayar | Varsayılan (dollars / rubies) | Ne yapar |
|---|---|---|
| `primary` | `true` / `false` | Ana para birimi (Vault, mağazalar, meslekler). Tam olarak bir tane. |
| `enabled` | `true` | Açık/kapalı. |
| `name` / `name-plural` | `Dollar / Dollars`, `Ruby / Rubies` | Adlar. |
| `symbol` | `$` / `♦` | Simge. |
| `format` | `{amount}{symbol}` / `{amount} {symbol}` | Tutarların görünümü. |
| `decimals` | `2` / `0` | Ondalık basamak. |
| `icon` | `GOLD_INGOT` / `EMERALD` | Menülerdeki eşya. |
| `per-world-group` | `true` / `false` | `true` — her haritada ayrı bakiye; `false` — sunucu için bir tane. |
| `starting-balance` | `500` / `0` | Yeni oyuncunun parası. |
| `starting-balance-per-group` | `{}` | Harita başına: `hub_group: 0` (ya da `/ibe startbalance`). |
| `max-balance` | `-1` | Azami (`-1` — yok). |
| `allow-negative` / `min-balance` | `false` / `0` | Borca izin ve ne kadar aşağı. |
| `pay.enabled` | `true` | `/pay` ile gönderilebilir. |
| `pay.tax-percent` | `0` | Transfer vergisi. |
| `pay.minimum` | `1` | En küçük transfer. |
| `pay.cooldown-seconds` | `0` / `5` | Transferler arası bekleme. |
| `protected-from-wipes` | `false` / `true` | Sıfırlama `--force` ister. |
| `permission` | `""` | Kim görebilir ve kullanabilir (boş — herkes). |
| `command.name` / `aliases` | `""` / `rubies [ruby]` | Kendi komutu: `/rubies give|take|set`. |
| `show-in-top` | `true` | `/baltop` içinde gösterilir. |

<a id="casino"></a>
## Kumarhane

Dokuz oyun ve `/casino` menüsü — [nasıl çalışırlar](GUIDE.tr.md#casino). Varsayılan olarak kapalı. `<oyun>` — `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`.

Dosyalar: `game/casino.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `casino.enabled` | `true` | Tüm kumarhaneyi aç/kapat (şans oyunu). |
| `casino.command` / `aliases` | `casino` / `[]` | Menü komutu. |
| `casino.allow-extra-currencies` | `false` | Yakut ve diğer ek birimlerle bahis yapılabilir (`false` — `currency` ne derse desin yalnızca ana birim). |
| `casino.daily-loss-limit` | `0` | Bir oyuncunun tüm oyunlarda toplam günde ne kadar kaybedebileceği; `0` — sınırsız. |
| `casino.broadcast-win` | `10000` | Bundan büyük kazançları sohbette duyur; `0` — asla. |
| `casino.block-alts` | `true` | Kendi ikinci hesabına karşı oyun yok (aynı IP). |
| `casino.disabled-maps` | `[hub]` | Kimsenin oynayamayacağı haritalar, ör. `[hub]`. Haritası olan hologram, düğme, NPC veya makine hub'da bile kendi haritası için oynar. |
| `casino.<oyun>.enabled` | `true` | Tek oyunu aç/kapat. |
| `casino.<oyun>.command` / `aliases` | — | Oyunun komutu (`/coinflip` `[cf]`, `/jackpot` `[jp]`, `/rps`, `/crash`, `/roulette`, `/mines`, `/tower`, `/slots`, `/blackjack` `[bj]`). |
| `casino.<oyun>.currency` | `""` | Para birimi; `""` — ana birim. |
| `casino.<oyun>.min` / `max` | `10` / `100000` · `50000` · `10000` | Bahis sınırları (oyuncu oyunları 100000, sunucu oyunları 50000, slot 10000). |
| `casino.<oyun>.daily-plays` | `10` · `0` | Oyuncu başına günlük oyun: sunucu oyunları `10`, oyuncu oyunları `0`; `0` — sınırsız. `ibeconomy.casino.unlimited` bunu yok sayar. |
| `casino.<oyun>.quick-bets` | `[100, 1000, 5000, 10000]` | Oyun menülerindeki bahis düğmeleri. |
| `casino.coinflip\|jackpot\|rps.fee-percent` | `5` | Oyuncu kasasından hazineye vergi, %. |
| `casino.coinflip.max-open` / `expire-minutes` | `3` / `10` | Panoda oyuncu başına açık bahis · ne kadar beklerler. |
| `casino.coinflip.expire-seconds` | `60` | Doğrudan meydan okuma ne kadar bekler. |
| `casino.coinflip.broadcast-bet` | `10000` | Bundan büyük bahisleri sohbette duyur; `0` — asla. |
| `casino.jackpot.duration-seconds` / `wait-minutes` / `max-players` | `60` / `5` / `20` | İkinci oyuncudan sonra tur süresi · kimse gelmezse iade · turdaki oyuncu sayısı. |
| `casino.rps.expire-seconds` / `pick-seconds` | `60` / `20` | Meydan okuma ne kadar bekler · seçim süresi. |
| `casino.crash\|mines\|tower.house-edge` | `10` | Sunucu avantajı, %. |
| `casino.crash.betting-seconds` / `speed` / `max-multiplier` | `10` / `0.08` / `50` | Bahis süresi · çarpan artış hızı · en yüksek nokta. |
| `casino.roulette.round-seconds` | `30` | Dönüşler arası süre. |
| `casino.roulette.payout-red` / `payout-black` / `payout-green` | `2` / `2` / `14` | Kırmızı, siyah, yeşil için ödeme (× bahis). |
| `casino.mines.default-mines` | `3` | Yalnızca miktar verildiğinde mayın sayısı. |
| `casino.tower.default-mode` | `medium` | `easy` (4 plaka) · `medium` (3) · `hard` (2). |
| `casino.slots.play-by-command` | `false` | `/slots` slotu her yerde açar (makinesiz). |
| `casino.slots.symbols` | 6 sembol | Semboller: `item`, `weight` (sıklık), `pay3` (üç aynı, × bahis), `pay2` (çift). Slot menüsü geri dönüş %'sini gösterir. |

Ayrıca: `treasury.collect.casino` (`true`) — jackpot ve TKM vergisi hazineye gider (yazı tura için `treasury.collect.coinflip`). Geçmiş türleri: `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND`, `HOUSE_BET`, `HOUSE_WIN`. Slot makineleri `casino-slots.yml` içinde. İzinler: `ibeconomy.casino`, `ibeconomy.casino.<oyun>`, `ibeconomy.casino.admin`, `ibeconomy.casino.unlimited`.

<a id="auction"></a>
## Açık artırma ve posta

`/ah` ve `/ibmail` — [nasıl çalışır](GUIDE.tr.md#auction). Her haritanın kendi açık artırması var.

Dosyalar: `shops/auction.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `auction.enabled` | `true` | Aç/kapat. |
| `auction.command` / `aliases` | `ah` / `[auction]` | Açık artırma komutu. |
| `auction.mail-command` / `mail-aliases` | `mail` / `[parcels]` | Posta komutu. |
| `auction.disabled-maps` | `[hub]` | Burada açık artırma açılmaz; oyuncu nerede çalıştığını görür. Posta her yerde çalışır. |
| `auction.currencies` | `[dollars]` | Satış para birimleri; yazılmazsa ilki. |
| `auction.duration-hours` / `bid-duration-hours` | `48` / `24` | Sabit fiyatlı ilanın · teklifli açık artırmanın süresi. |
| `auction.bid-step-percent` | `5` | Sonraki teklif en az bu kadar % yüksek. |
| `auction.anti-snipe-seconds` | `60` | Son saniyelerdeki teklif bu kadar uzatır. |
| `auction.listing-fee-percent` | `0` | İlan ve fiyat değişikliği ücreti, fiyatın %'si, hazineye. |
| `auction.tax` | `default: 5`, VIP 4 … Ultra 1 | İzne göre satış vergisi %; en küçüğü geçerli. Her izin ve grup. |
| `auction.limits` | `default: 5`, VIP 7 … Ultra 20 | İzne göre aynı anda ilan; en büyüğü geçerli. |
| `auction.price-limits.<para>.min` / `max` | `1` / `0` | Fiyat sınırları; `0` — sınırsız. |
| `auction.blacklist` | ana kaya, bariyer, komut blokları, spawner… | Satılamayan ve gönderilemeyenler. |
| `auction.parcels` | `true` | `/ibmail send`. |
| `auction.mail-own-command` | `ibmail` | postamızın kendi adı: `/mail` komutunu çoğu zaman CMI ve EssentialsX alır, `/ibmail` hep bizimdir; eklentinin mesajları onu yazar. `""` — gerekmez (1.5.8) |
| `auction.announce` / `announce-from` | `false` / `1000` | Bu fiyattan itibaren yeni ilanları kendi haritasında duyur. |

Ayrıca: `treasury.collect.auction` (`true`) — vergi ve ücretler haritanın hazinesine gider. İlanlar ve posta `auction-data.yml` içinde. Geçmiş: `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE`. İzinler: `ibeconomy.auction`, `ibeconomy.auction.admin`.

<a id="quests"></a>
## Görevler

`/quests` — [nasıl çalışır](GUIDE.tr.md#quests).

Dosyalar: `game/quests.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `quests.enabled` | `true` | Aç/kapat. |
| `quests.command` / `aliases` | `quests` / `[tasks]` | Komut. |
| `quests.disabled-maps` | `[hub]` | Burada görevler sayılmaz. |
| `quests.maps` | `[]` | Kendi görevleri ve ilerlemesi olan haritalar; boş — `disabled-maps` hariç hepsi. |
| `quests.currency` | `""` | Para ödüllerinin birimi; `""` — ana para. |
| `quests.daily-count` / `weekly-count` | `3` / `2` | Günde · haftada görev sayısı. |
| `quests.pool.<id>.period` | `daily` | `daily` veya `weekly`. |
| `quests.pool.<id>.type` | — | `sell-money`, `sell-items`, `mine`, `kill`, `case-open`, `auction-sell`, `auction-buy`, `casino-play`, `casino-win`, `daily`; 1.5.7: `chop`, `auction-lot`, `helper`, `job-join`, `clan-join`, `privat-place`, `shop-buy`, `kit`, `menu`, `bank`, `pay`, `order`, `realty`, `map-visit`. |
| `quests.pool.<id>.filter` | `""` | Malzeme, yaratık, kasa veya oyun (adın bir kısmı yeter: `DIAMOND`). |
| `quests.pool.<id>.target` | — | Ne kadar gerekli. |
| `quests.pool.<id>.name` / `icon` | — | Ad (`{t:anahtar}` çalışır) · simge. |
| `quests.pool.<id>.maps` | `[]` | Yalnızca bu haritalar; boş — her biri. |
| `quests.pool.<id>.reward` | — | `money`, `currency`, `xp` (sezon kartı), `commands`. |

<a id="season-pass"></a>
## Sezon kartı

`/pass` — [nasıl çalışır](GUIDE.tr.md#season-pass).

Dosyalar: `game/pass.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `pass.enabled` | `true` | Aç/kapat. |
| `pass.command` / `aliases` | `pass` / `[battlepass]` | Komut. |
| `pass.reset` | `monthly` | Yeni sezon: `monthly`, `weekly`, `never`. |
| `pass.mode` | `per-map` | `per-map` — her haritada kendi kartı; `server` — sunucuya bir tane, para seçilen haritaya. |
| `pass.maps` / `disabled-maps` | `[]` / `[hub]` | Kartlı haritalar (per-map); boş — `disabled-maps` hariç hepsi. |
| `pass.map-levels.<harita>` | `{}` | Harita için kendi seviyeler ve ödüller (yoksa `levels`). |
| `pass.xp-per-level` | `100` | Seviye başına XP. |
| `pass.premium-permission` / `premium-name` | `group.vip` / `VIP` | Premium dalı kimin · menüdeki adı. |
| `pass.levels.<n>.free` / `premium` | 10 seviye | Bir ödül: `money`, `currency`, `commands`, `text`, `icon`. |

<a id="economy-events"></a>
## Ekonomi etkinlikleri

[Nasıl çalışır](GUIDE.tr.md#economy-events).

Dosyalar: `economy/economy-events.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `economy-events.enabled` | `true` | Tüm etkinlikleri aç/kapat. |
| `economy-events.announce` | `true` | Başlangıç ve bitişi sohbette duyur. |
| `economy-events.click` | `chat` | `/events` ve hologram tıkı: `chat` — sohbette liste, `menu` — menü. |
| `economy-events.command` / `aliases` | `events` / `[ecoevents]` | Etkinlik listesi komutu. |
| `economy-events.list.<id>.enabled` | `false` (örnekler) | Bir etkinliği aç/kapat. |
| `economy-events.list.<id>.name` | — | Ad (`{t:anahtar}` çalışır). |
| `economy-events.list.<id>.days` | `[]` | `MON`…`SUN`; boş — her gün. |
| `economy-events.list.<id>.from` / `to` | `"00:00"` / `"23:59"` | Saat (sunucu); gece yarısını geçebilir. |
| `economy-events.list.<id>.earnings-multiplier` | `1` | Yaratık ve maden parası ×N. |
| `economy-events.list.<id>.sell-multiplier` | `1` | `/sell` fiyatları ×N. |
| `economy-events.list.<id>.quest-xp-multiplier` | `1` | Görevlerden kart XP'si ×N. |
| `economy-events.list.<id>.shop-discount` | `0` | Bağış mağazasında indirim, %. |
| `economy-events.list.<id>.casino-edge-minus` | `0` | Kumarhane avantajını bu kadar % düşür. |
| `economy-events.list.<id>.maps` | `[]` | Yalnızca bu haritalar; boş — hepsi. |

<a id="main-menu"></a>
## Ana menü

[Nasıl görünür](GUIDE.tr.md#main-menu).

Dosyalar: `interface/menu.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `menu.enabled` | `true` | Aç/kapat. |
| `menu.command` / `aliases` | `ibmenu` / `[]` | Komut. |
| `menu.style` | `chest` | `auto` — sunucu ve istemci 1.21.6+ ise Minecraft diyalog penceresi, diğerlerine sandık; `dialog` — her zaman pencereyi dene; `chest` — her zaman sandık (1.5.5'ten beri varsayılan, herkese normal sandık). |
| `menu.columns` | `2` | Penceredeki satır başına düğme (1-4). |
| `menu.button-width` | `150` | Penceredeki düğme genişliği. |
| `menu.hide-unavailable` | `true` | Kapalı özelliklerin düğmelerini gizle. |
| `menu.home-button` | `true` | Pencerelerin altında "Geri": önceki pencereye; `false` düğme yok |
| `menu.home-menu` | `hub` | Kendi menüsü (`hand-item: true`) olmayan haritalar için `menus/` içindeki "ana" menün (`.yml` olmadan). `hub` — hub menüsü (varsayılan), `""` — ekonomi menüsü |
| `menu.one-world-preview` | `true` | Tek dünyalı yeni sunucu, haritalar ayarlanmamış: Anarchy ve Survival haritalarının menüleri, mağazaları, kitleri, deposu ve demircisi bakmak için açılır, sohbet neyin ayarlanacağını yazar. Dünyan bir harita menüsünün `maps` satırına yazılınca kendiliğinden kapanır. `false` — hiç açma |
| `menu.hub-world` / `menu.hub-use-command` | `hub` / `true` | `/hub` komutu yoksa `[action] hub` için dünya (büyük/küçük harf fark etmez). `hub-use-command: false` — her zaman bu dünyaya. 1.4.5. |
| `menu.windows` | `true` | 1.5.7: `/termdeposit`, `/exchange`, `/loan`, `/lottery` ve diğerleri ek yazılmadan [düğmeli pencere](GUIDE.tr.md#windows) açar. `false` — eskisi gibi sohbette yanıt verir. Ek yazılan komutlar her durumda çalışır |
| `menu.dialog-screens` | `true` | Özellikler için de pencereler (1.21.6+): banka, mevduat, döviz, piyango, sigorta, ödüller, ortak hesaplar, hedefler, günlük ödül, top. `false` — eski sandık menüleri ve sohbet. |
| `menu.clan-dialogs` | `true` | Klanlar: miktar, ad, etiket ve açıklama bir pencereye yazılır (1.21.6+). `false` — sohbete. Klan menüleri her zaman sandıktır. |
| `menu.extra-lines` | `[]` | Bakiyenin altına kendi satırların (`&` renkler, PlaceholderAPI). |
| `menu.buttons.<id>.action` | düğme id'si | Hologramların `click`'i gibi bir tıklama eylemi: `bank`, `deposits`, `pay`, `history`, `shop`, `auction`, `quests`, `pass`, `casino:menu`, `top`, `daily`, `mail`, `realty`, `privat-shop`, `clan`, `exchange`, `bounty`, `lottery`, `trader:<id>`, `case:<şablon>`... |
| `menu.buttons.<id>.command` | — | Eylem yerine oyuncu komutu; `{player}`, `{amount}`, `{text}` `inputs`'tan gelir. |
| `menu.buttons.<id>.inputs` | `[]` | Pencere alanları (`player`, `amount`, `text`). Sandıkta komut sohbet satırına gelir. |
| `menu.buttons.<id>.icon` / `color` / `title` / `symbol` / `permission` | — | Sandık eşyası, ad rengi, kendi adı (boş — lang'den), yetki (yetki yoksa düğme yok). `symbol` — adın önündeki simge (`""` — yok). |
| `menu.admin.enabled` / `permission` | `true` / `ibeconomy.menu.admin` | Yönetici bölümü (`/ibmenu admin`). |
| `menu.admin.buttons.<id>` | players, give, take, set, history, treasury, holograms, traders, backup, update, reload | Düğmelerle aynı alanlar; her birinin kendi yetkisi var. |

<a id="custom-menus"></a>
## Özel menüler (1.4.5)

[Nasıl görünür](GUIDE.tr.md#custom-menus).

Dosyalar: `interface/custom-menus.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `custom-menus.enabled` | `true` | Aç/kapat. |
| `custom-menus.command / aliases` | `ibmenus / [cmenu]` | Komut: open, list, reload. |
| `custom-menus.folder` | `menus` | plugins/IBEconomy içindeki menü klasörü. |
| `custom-menus.buy-sound / sell-sound` | `ENTITY_EXPERIENCE_ORB_PICKUP` | Alış / satış sonrası ses. |
| `custom-menus.dynamic-prices.enabled` | `false` | shop: ürünlerinin değişken fiyatı. |
| `custom-menus.dynamic-prices.step / change-percent` | `64 / 5` | Her step alım/satımda fiyat change-percent % değişir. |
| `custom-menus.dynamic-prices.min-percent / max-percent` | `50 / 200` | Temel fiyatın %'si olarak sınırlar. |
| `custom-menus.dynamic-prices.recover-percent-per-hour` | `10` | Fiyatın normale dönüş hızı. |
| `custom-menus.dynamic-prices.per-map` | `true` | Her haritanın kendi fiyatı. |

<a id="jobs"></a>
## Meslekler (1.4.5)

[Nasıl görünür](GUIDE.tr.md#jobs).

Dosyalar: `game/jobs.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `jobs.enabled / command / aliases` | `true / jobs / [job]` | Aç/kapat ve komut. |
| `jobs.currency` | `""` | Ödeme parası (boş — haritanın ana parası). |
| `jobs.max-jobs / max-jobs-permissions` | `1 / {ibeconomy.jobs.vip: 2}` | Aynı anda meslek; izinle fazlası. |
| `jobs.rejoin-cooldown-minutes / keep-level` | `30 / true` | Ayrıldıktan sonra bekleme; seviye korunur. |
| `jobs.max-level / level-bonus-percent` | `50 / 5` | En yüksek seviye; seviye başına +%. |
| `jobs.xp-base / xp-power / xp-per-money` | `100 / 1.5 / 1` | Seviye XP = xp-base × seviye^xp-power; 1 ödeme başına XP. |
| `jobs.action-bar / disabled-maps` | `true / [hub, lobby, spawn]` | Hotbar üstünde ödeme; ödenmeyen haritalar. |
| `jobs.anti-abuse.no-placed-blocks / no-spawner-mobs` | `true / true` | Konulan blok ve spawner yaratığı ödenmez. |
| `jobs.list.<job>` | `woodcutter, miner, farmer, hunter, fisher, builder, terraformer, weaponsmith, enchanter` | name, description, icon, permission, break / harvest / kill / fish / place: {ANAHTAR: ödeme}, level-commands: {N: [...]}. |

<a id="boosters"></a>
## Güçlendiriciler (1.4.5)

[Nasıl görünür](GUIDE.tr.md#boosters).

Dosyalar: `game/boosters.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `boosters.enabled / command / aliases` | `true / booster / [boosters, boost]` | Aç/kapat ve komut. |
| `boosters.applies-to` | `[earnings, sell, jobs]` | Neyi çarparlar. |
| `boosters.stack` | `true` | Kişisel × genel; false — büyük olan. |
| `boosters.to-treasury` | `true` | Para hazineye gider. |
| `boosters.list.<id>` | `x1_5, x2, x2-rubies` | name, multiplier, minutes, price, currency (boş — ana; rubies), global, icon, permission, enabled. |

<a id="top-statues"></a>
## Sıralama heykelleri (1.4.5)

[Nasıl görünür](GUIDE.tr.md#top-statues).

Dosyalar: `holograms/top-statues.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `top-statues.enabled / command / aliases` | `true / ibstatue / [ibstatues, topstatue]` | Aç/kapat ve komut. |
| `top-statues.style / armor / marker` | `stand / true / true` | stand veya head; sıraya göre zırh; hitbox yok. |
| `top-statues.check-seconds` | `5` | Kontrol sıklığı. |
| `top-statues.label-height / head-scale / background-alpha` | `2.35 / 1.6 / 64` | Yazı yüksekliği, kafa boyutu, arka plan. |
| `top-statues.podium-spacing / podium-heights` | `2.0 / [0, 0, 0]` | Kürsü heykelleri arası mesafe ve yükseklik. |
| `top-statues.colors / lines` | `1 &6, 2 &f, 3 &#CD7F32` | Sıra renkleri ve yazı ({color} {place} {name} {amount} {currency} {map}). |

Dosyalar: `game/daily.yml` · `shops/traders-settings.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `daily.milestones` | `7: 1000, 14: 3000, 30: 50 rubies` | Seri günü → amount, currency, commands, broadcast (1.4.5). |
| `traders.floating-prices` | `true` | Tüccar değişken fiyatları; false — sabit (1.4.5). |
| `traders.shop-floor` | `true` | `true` — jeton tüccarı, bulunduğu haritanın `/shop` mağazasından ucuza satmaz |

<a id="menu-items"></a>
## Menü eşyaları (1.4.5)

[Nasıl görünür](GUIDE.tr.md#menu-items).

Dosyalar: `interface/menu-items.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `menu-items.enabled` | `true` | Aç/kapat. |
| `menu-items.give-on` | `[join, world-change, respawn]` | Ne zaman verilir. |
| `menu-items.held-slot / delay-ticks` | `-1 / 4` | Seçilecek yuva (-1 — dokunma); gecikme. |
| `menu-items.protect / left-click / open-from-inventory` | `true / true / true` | Sandığa konamaz; sol tık da açar; envanterde sağ tık açar. |
| `menu-items.movable / hide-on-drop / hidden-until` | `true / true / world-change` | Kendi envanterinde taşınır; Q onu gizler, her haritaya girişte geri gelir (`join` — yalnızca sunucuya sonraki girişte). |
| `menu-items.replace-old-items / disabled-gamemodes` | `true / [SPECTATOR]` | Eski ItemJoin eşyalarını değiştir; eşya verilmeyen modlar. |
| `menu-items.items.<id>` | `hub, anarchy, survival, main` | worlds ("*" — diğerleri), except-worlds, slot, material, name, lore, glow, model-data, open (menü) veya action, permission. |

<a id="join-kits"></a>
## Kitler: girişte, komutla ve tıklayarak (1.4.6–1.4.7)

[Nasıl görünür](GUIDE.tr.md#join-kits). Kitlerin kendisi `plugins/IBEconomy/game/kits.yml` içinde — her ayar dosyanın başında açıklanır.

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `join-kits.enabled` | `true` | Aç/kapat. |
| `join-kits.on-world-change / delay-ticks` | `true / 20` | Dünya değişiminde de kontrol; girişten sonra gecikme. |
| `join-kits.to-treasury` | `true` | Ücretli kitlerin parası hazineye gider. |

<a id="promotions"></a>
## Mağaza kampanyaları ve /sell fiyatları

Dosyalar: `shops/sell.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `sell.floating.per-map` | `true` | Her haritanın kendi değişken `/sell` fiyatı vardır: Anarşi'de satılan buğday yalnızca Anarşi'de ucuzlar. `false` — tüm haritalar için tek fiyat. |
| `shops/shop.yml`: `sale: {percent, until}` | — | Bir ürüne bir tarihe kadar indirim (`"2026-12-31 23:59"`, boş — sonsuz); eski fiyat üstü çizili görünür. |
| `shops/shop.yml`: `stock` | — | Tüm sunucunun kaç adet alabileceği; açıklamada kalan miktar, sonra "Tükendi" görünür. |
| `shops/shop.yml`: `daily-deal: {percent}` | — | Mağazanın her gün bir ürünü (herkes için aynı) bu indirimle günün ürünüdür. |

İndirimler toplanmaz: kampanya, günün ürünü, rütbe indirimi ve [etkinlik](#economy-events) indiriminden en büyüğü geçerlidir. [Nasıl görünür](GUIDE.tr.md#donation-shop).

**1.3.x'ten güncelleme.** `config-version` artık `12` (1.4.0). İlk açılışta `auction`, `quests`, `pass`, `economy-events`, `sell.floating.per-map` ve `treasury.collect.auction` bölümleri yorumlarıyla `config.yml`'ye eklenir; değerleriniz değişmez. Yeni hologram şablonları (`auction`, `quests`, `pass`, `eco-event`, `auction-top`, `quests-top`) ve tüccar şablonları açılışta ve `/ibe reload` ile `holograms/holograms-templates.yml` ve `shops/traders-templates.yml` dosyalarına eklenir. Zaten olan bir şablonun yeni sürümü için onu dosyadan silip `/ibe reload` yapın. **1.4.1'den beri** (`config-version: 13`) ilk açılış dosyaları ayrıca bir kez onarır: `config.yml`, `shops/shop.yml`, `holograms/holograms-templates.yml`, `shops/traders-templates.yml` ve `cases/cases-templates.yml` yeni kurulumun sırasını ve yorumlarını alır, eksik her ayar eklenir (kendi listeleriniz — haritalar, görevler, seviyeler, etkinlikler, rütbe merdivenleri, mağazalar — değiştirilmez), `false` olması gereken boş değerler yeniden `false` olur, eski `coinflip:` bölümü kaldırılır. Değerleriniz korunur; değişen her dosyanın kopyası `*.before-1.4.1` olarak saklanır.

<a id="v150"></a>
## 1.5.0 yenilikleri: siparişler, borsa, dükkânlar, satış sandığı, ücretli komutlar, oylar

[Kurulum sihirbazı](GUIDE.tr.md#setup-wizard) · [Oyun içi düzenleyici](GUIDE.tr.md#editor) · [Alım siparişleri](GUIDE.tr.md#orders) · [Borsa ve fiyat geçmişi](GUIDE.tr.md#market) · [Oyuncu dükkânları: vitrin ve arama](GUIDE.tr.md#player-shops) · [Satış sandığı ve asası](GUIDE.tr.md#sell-chests) · [Ücretli komutlar](GUIDE.tr.md#command-costs) · [Oy ödülleri](GUIDE.tr.md#votes) · [Otomatik denge](GUIDE.tr.md#auto-balance) · [Dupe takibi](GUIDE.tr.md#dupe-watch)

Dosyalar: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Açık/kapalı, komut ve takma adları. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Sipariş para birimleri; siparişsiz haritalar. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Siparişin kapanıp paranın döneceği saat; bir siparişte en çok eşya. |
| `orders.tax / limits` | `5 / 5` | Satıcı vergisi, % ve aynı anda kaç sipariş — yetki merdivenleri. |
| `orders.announce / blacklist` | `false / []` | Yeni siparişleri haritada duyur; sipariş edilemeyen eşyalar. |
| `auction.price-history.enabled / days` | `true / 30` | `/ah` içindeki fiyat geçmişi; kaç gün saklanır. |
| `market.sell-price-multiplier` | `1.65` | `auto` ürünlerin taban fiyatı = `/sell` fiyatı × bu sayı. 1.5'in altında oyuncular kârla satabilir. |
| `market.shop-floor` | `true` | `true` — haritanın `/shop` mağazasında kendi fiyatı olan eşya borsada daha ucuza satılmaz |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Fiyat tabandan ne kadar uzaklaşabilir; alış ile satış farkı. |
| `market.step / move-percent` | `256 / 5` | Kaç adet fiyatı oynatır ve yüzde kaç. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Fiyatın tabana dönüş hızı; saatlik rastgele hareket. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Oyuncunun borsadaki günlük kazancı (yetki merdiveni, 0 — sınırsız); işlem başına en çok adet. |
| `market.per-map / disabled-maps` | `true / [hub]` | Her haritada ayrı fiyat; borsasız haritalar. |
| `shops/exchange-market.yml`: `goods` | `auto` | Ürünler: `auto`, sayı veya `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Sandık üstü vitrin: açık/kapalı, fiyat yazısı, boşları gizle, yükseklik, boyut, görüş mesafesi. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | `/findshop` ile ışınlanma (yetki de gerekir); bekleme. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | `/findshop` içinde koordinat; kendi dükkânlarının komutu. |
| `player-shops.server-signs` | `true` | `/findshop` içinde sunucunun `[Buy]` / `[Sell]` tabelalarını «Sunucu dükkânı» işaretiyle göster. |
| `sell-chests.daily-limit` | `10000` | Oyuncunun tüm sandık ve asası için ortak, katı günlük sınır. «Sınırsız» yoktur. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Sandık ne sıklıkta satar, `/sell` fiyatının %'si, oyuncu başına sandık, `/sellchest buy` fiyatı (0 — satılmaz). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Asa eşyası, kullanım (0 — sınırsız), `/sell` fiyatının %'si, `/sellwand buy` fiyatı. |
| `sell-chests.wand.claims` | `owner` | Asanın korumalı bölgelerde nerede çalıştığı: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Güçlendirici ve etkinlikler bu geliri artırır mı (sınır kalır). |
| `command-costs.commands.<command>` | `0` | Komut fiyatı: `0` — ücretsiz, `50`, `"5 rubies"`; `"kit vip"` — yalnızca bu argümanla. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | Hangi tutardan sonra tekrar istenir (0 — asla); alınan tutarı yaz; para hazineye. |
| `votes.money / currency / commands` | `250 / "" / []` | Her oy için para ve konsol komutları. |
| `votes.streak / party` | `3, 7 / 50` | Art arda günler için hediyeler; çevrimiçi herkes için ortak hedef. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | `/vote` siteleri; hub'daki dolarların haritası; çevrimdışı oyuncuyu bekleyen oy sayısı. |
| `auto-balance.enabled / report-only` | `false / false` | Varsayılan kapalı; `report-only: true` — yalnızca rapor, değişiklik yok. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Büyüme hedefi, günde %; tolerans; günlük en büyük adım; gelir değişim sınırları. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Neyi değiştirir; büyüme kaç günde ölçülür; denetim saati. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | «Yoktan gelen» kaç adet uyarı verir; ne sıklıkta denetlenir. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Uyarıda oyuncunun parasını dondur; istiflenmeyen değerli eşyalara gizli numara. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Artık meslek maaşı ve satış sandığı da vergilenir (listene kendiliğinden eklenir). |

<a id="v151"></a>
## 1.5.1 yenilikleri: başarımlar, koleksiyonlar, kontratlar, canlı müzayede, hediyeler, sıfırlama

[Başarımlar](GUIDE.tr.md#achievements) · [Koleksiyonlar](GUIDE.tr.md#collections) · [Sunucu kontratları](GUIDE.tr.md#contracts) · [Canlı müzayede](GUIDE.tr.md#live-auction) · [İstatistiklerim](GUIDE.tr.md#my-stats) · [Bağış mağazasından hediye](GUIDE.tr.md#gifts) · [Kasalar fareyle](GUIDE.tr.md#case-editor) · [Ayar denetimi](GUIDE.tr.md#doctor) · [ShopGUI+ ve EconomyShopGUI mağazaları](GUIDE.tr.md#shop-import) · [Siteden yönetim ve Discord raporu](GUIDE.tr.md#web-manage) · [Planlı para sıfırlama](GUIDE.tr.md#wipe-schedule) · [Klasörlü dosyalar, hologramlar, placeholder'lar](GUIDE.tr.md#v151-files)

Dosyalar: `shops/orders.yml` · `shops/auction.yml` · `shops/market.yml` · `shops/player-shops.yml` · `shops/sell-chests.yml` · `economy/command-costs.yml` · `game/votes.yml` · `economy/auto-balance.yml` · `admin/dupe-watch.yml` · `game/contracts-settings.yml` · `admin/web-panel.yml` · `admin/wipe-schedule.yml` · `shops/donation-market.yml` · `holograms/player-tops.yml` · `holograms/top-rewards.yml` · `shops/traders-settings.yml`

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `orders.enabled / command / aliases` | `true / orders / [order]` | Açık/kapalı, komut ve takma adları. |
| `orders.currencies / disabled-maps` | `[dollars, rubies] / [hub]` | Sipariş para birimleri; siparişsiz haritalar. |
| `orders.duration-hours / max-amount` | `168 / 2304` | Siparişin kapanıp paranın döneceği saat; bir siparişte en çok eşya. |
| `orders.tax / limits` | `5 / 5` | Satıcı vergisi, % ve aynı anda kaç sipariş — yetki merdivenleri. |
| `orders.announce / blacklist` | `false / []` | Yeni siparişleri haritada duyur; sipariş edilemeyen eşyalar. |
| `auction.price-history.enabled / days` | `true / 30` | `/ah` içindeki fiyat geçmişi; kaç gün saklanır. |
| `market.sell-price-multiplier` | `1.65` | `auto` ürünlerin taban fiyatı = `/sell` fiyatı × bu sayı. 1.5'in altında oyuncular kârla satabilir. |
| `market.shop-floor` | `true` | `true` — haritanın `/shop` mağazasında kendi fiyatı olan eşya borsada daha ucuza satılmaz |
| `market.min-percent / max-percent / spread-percent` | `80 / 120 / 6` | Fiyat tabandan ne kadar uzaklaşabilir; alış ile satış farkı. |
| `market.step / move-percent` | `256 / 5` | Kaç adet fiyatı oynatır ve yüzde kaç. |
| `market.recover-percent-per-hour / noise-percent` | `5 / 1` | Fiyatın tabana dönüş hızı; saatlik rastgele hareket. |
| `market.daily-sell-limit / max-per-trade` | `20000 / 2304` | Oyuncunun borsadaki günlük kazancı (yetki merdiveni, 0 — sınırsız); işlem başına en çok adet. |
| `market.per-map / disabled-maps` | `true / [hub]` | Her haritada ayrı fiyat; borsasız haritalar. |
| `shops/exchange-market.yml`: `goods` | `auto` | Ürünler: `auto`, sayı veya `{price, min-percent, max-percent, step}`. |
| `player-shops.showcase.enabled / text / hide-empty / height / scale / view-range` | `true / true / true / 1.35 / 0.5 / 0.4` | Sandık üstü vitrin: açık/kapalı, fiyat yazısı, boşları gizle, yükseklik, boyut, görüş mesafesi. |
| `player-shops.teleport.enabled / cooldown-seconds` | `false / 60` | `/findshop` ile ışınlanma (yetki de gerekir); bekleme. |
| `player-shops.show-coordinates / my-command` | `true / myshops` | `/findshop` içinde koordinat; kendi dükkânlarının komutu. |
| `player-shops.server-signs` | `true` | `/findshop` içinde sunucunun `[Buy]` / `[Sell]` tabelalarını «Sunucu dükkânı» işaretiyle göster. |
| `sell-chests.daily-limit` | `10000` | Oyuncunun tüm sandık ve asası için ortak, katı günlük sınır. «Sınırsız» yoktur. |
| `sell-chests.chest.interval-seconds / price-percent / max-per-player / price` | `60 / 100 / 3 / 25000` | Sandık ne sıklıkta satar, `/sell` fiyatının %'si, oyuncu başına sandık, `/sellchest buy` fiyatı (0 — satılmaz). |
| `sell-chests.wand.material / uses / price-percent / price` | `BLAZE_ROD / 50 / 100 / 15000` | Asa eşyası, kullanım (0 — sınırsız), `/sell` fiyatının %'si, `/sellwand buy` fiyatı. |
| `sell-chests.wand.claims` | `owner` | Asanın korumalı bölgelerde nerede çalıştığı: `owner`, `members`, `never`, `any`. |
| `sell-chests.use-boosters` | `false` | Güçlendirici ve etkinlikler bu geliri artırır mı (sınır kalır). |
| `command-costs.commands.<command>` | `0` | Komut fiyatı: `0` — ücretsiz, `50`, `"5 rubies"`; `"kit vip"` — yalnızca bu argümanla. |
| `command-costs.confirm-from / notify / to-treasury` | `0 / true / true` | Hangi tutardan sonra tekrar istenir (0 — asla); alınan tutarı yaz; para hazineye. |
| `votes.money / currency / commands` | `250 / "" / []` | Her oy için para ve konsol komutları. |
| `votes.streak / party` | `3, 7 / 50` | Art arda günler için hediyeler; çevrimiçi herkes için ortak hedef. |
| `votes.sites / hub-reward-map / max-pending` | `[] / "" / 30` | `/vote` siteleri; hub'daki dolarların haritası; çevrimdışı oyuncuyu bekleyen oy sayısı. |
| `auto-balance.enabled / report-only` | `false / false` | Varsayılan kapalı; `report-only: true` — yalnızca rapor, değişiklik yok. |
| `auto-balance.target-growth-percent / tolerance-percent / max-step-percent / min-percent / max-percent` | `1 / 0.5 / 5 / 60 / 130` | Büyüme hedefi, günde %; tolerans; günlük en büyük adım; gelir değişim sınırları. |
| `auto-balance.apply-to / days / hour` | `[sell, jobs, earnings] / 3 / 5` | Neyi değiştirir; büyüme kaç günde ölçülür; denetim saati. |
| `dupe-watch.items / interval-minutes` | `DIAMOND: 192… / 2` | «Yoktan gelen» kaç adet uyarı verir; ne sıklıkta denetlenir. |
| `dupe-watch.freeze / mark-items.enabled` | `false / false` | Uyarıda oyuncunun parasını dondur; istiflenmeyen değerli eşyalara gizli numara. |
| `income-tax.types` | `[…, JOB, CHEST_SELL]` | Artık meslek maaşı ve satış sandığı da vergilenir (listene kendiliğinden eklenir). |
| `achievements.enabled / command / aliases / disabled-maps` | `true / achievements / [ach] / [hub]` | Açık/kapalı, komut, takma adlar, sayılmayan haritalar. Liste: `game/achievements.yml`. |
| `achievements.broadcast / reset-on-wipe` | `true / false` | Harita oyuncularına bildir; haritanın para sıfırlamasından sonra baştan başla. |
| `collections.*` | `[hub]` | Koleksiyonlar için aynısı. Liste: `game/collections.yml`. |
| `contracts.enabled / command / disabled-maps / max-active` | `true / contracts / [hub] / 3` | Açık/kapalı, komut, kontratsız haritalar, haritada aynı anda kaç kontrat. |
| `contracts.auto.enabled / pause-minutes / min-players` | `true / 60 / 1` | Rastgele şablonları kendi başlatır; kontratlar arası ara; haritada gereken oyuncu. |
| `contracts.auto-reward-multiplier` | `1.5` | `auto` ödül = `/sell` fiyatı × miktar × bu sayı. |
| `contracts.pay-partial / bonus-min-percent` | `true / 5` | Süre dolunca teslim edilen kısmı öde; eşya ve komutlar hangi %'den itibaren verilir. |
| `contracts.max-share-percent / announce / warn-minutes` | `100 / true / 60` | Bir oyuncunun en fazla %'si; sohbet mesajları; bitmeden önce hatırlatma. |
| `auction.live.enabled / command / aliases` | `true / bid / [liveauction]` | Açık/kapalı, teklif komutu, takma adlar. |
| `auction.live.maps / disabled-maps / currency` | `[] / [hub] / ""` | Canlı müzayedenin olabileceği yerler; para birimi (boş — ana). |
| `auction.live.every-minutes / min-players / duration-seconds` | `60 / 2 / 120` | Ne sıklıkta; kaç oyuncu gerekir; ne kadar sürer. |
| `auction.live.step-percent / extend-seconds / announce-everywhere` | `5 / 10 / true` | Teklif adımı; geç teklif ne kadar uzatır; diğer haritalara bildir. |
| `auction.live.bids-from-hub` | `true` | Pencere `/bid` ile ya da holograma tıklayınca açılır: teklif düğmeleri (en düşük, +10%, +25%, +50%) ve kendi tutarın. Hub'dan da olur (`auction.live.bids-from-hub`): para müzayede haritasından alınır, ödül, kazanan o haritaya girince hemen verilir. |
| `my-stats.enabled / command / aliases` | `true / mystats / [moneystats]` | Açık/kapalı, komut, takma adlar. |
| `donation-shop.gifts.enabled / not-for-gift` | `true / []` | Mağazada hediyeler; hediye edilemeyen ürün id'leri. |
| `web-panel.manage.enabled` | `false` | Web panelinden değişiklik. Varsayılan olarak kapalı. |
| `web-panel.manage.money / prices / features / max-amount` | `true / true / true / 1000000` | Siteden neler değişebilir; tek işlemde en çok (0 — sınırsız). |
| `daily-report.enabled / at / currencies / top` | `false / 21:00 / [] / 3` | Discord raporu: varsayılan kapalı, saat, para birimleri (boş — hepsi), kaç zengin. |
| `wipe-schedule.enabled / when / maps` | `false / monthly 1 18:00 / [anarchy]` | Varsayılan kapalı; tarih: `monthly 1 18:00`, `weekly friday 18:00`, `once 2027-01-15 18:00`; haritalar. |
| `wipe-schedule.currency / amount / warn-minutes` | `"" / 0 / [1440, 60, 10, 1]` | Para birimi (boş — ana); herkeste ne kadar kalır; uyarılar, kaç dakika önce. |
| `wipe-schedule.rewards` | `1, 2, 3` | Sıraya göre ödüller: `money`, `currency`, `items`, `commands`, `text`. |
| `auction.group-items` · `donation-market.group-items` | `true` | Her eşya bir kez ve tüm ilanlarının penceresi (`true`) ya da tüm ilanlar karışık (`false`). [→](GUIDE.tr.md#donation-market) |
| `donation-market.enabled / command / aliases / disabled-maps / currencies / duration-hours / listing-fee-percent / tax / limits / price-limits / announce / announce-from` | `true / dmarket / [rubymarket] / [hub, survival] / [rubies] / 72 / 0 / 5 / 5 / 1–∞ / false / 100` | Bağış pazarı: aç/kapat, komut, paralar, kapalı haritalar, ilan süresi, ücret, yetkiye göre vergi ve sınırlar, fiyat sınırları, duyurular. [→](GUIDE.tr.md#donation-market) |
| `player-tops.enabled / command / aliases / online-command / online-aliases / disabled-maps / size / same-victim-minutes / count-same-ip / afk-minutes` | `true / topkills / [killtop] / toponline / [playtop] / [hub] / 10 / 30 / false / 5` | Öldürme ve süre: aç/kapat, komutlar, sayılmayan haritalar, sohbette kaç kişi, aynı kurban için dakika, aynı IP sayılsın mı, AFK dakikası. [→](GUIDE.tr.md#player-tops) |
| `top-rewards.activity.enabled / skip-maps / min-kills / min-minutes / broadcast / discord` · `day`, `week`, `wipe`: `enabled / currency / from-treasury / kills / online / commands` | `true / [] / 1 / 30 / true / true` | Bu ödüller: aç/kapat, en az öldürme ve dakika, her dönem için para, hazineden mi, 1., 2., 3. ödülleri. [→](GUIDE.tr.md#activity-rewards) |
| `traders.hologram` | `true` | Tüm satıcıların yazıları: `true` — her birinin kendi, `name` — yalnızca adlar, `none` — hiçbiri. [→](GUIDE.tr.md#labels) |
| `quick-edit.enabled` | `true` | Hologram, köylü, heykel ya da kasaya Shift+sağ tık düzenleyici kartını açar (OP ya da `ibeconomy.quickedit`) |
| `progress-bar.full / empty / full-color / empty-color / length / percent` | `▰ / ▱ / &a / &8 / 10 / true` | İlerleme çubuğu: simgeler, renkler, uzunluk, yüzde. [→](GUIDE.tr.md#progress-bar) |
| `seasons.clear-frozen` | `true` | Her sıfırlamadan önce sipariş, teklif, vadeli ve kelle ödülü paralarını iade et, eski çekleri iptal et. |

<!-- 1.5.4 -->
<a id="v154"></a>
## 1.5.4 yenilikleri: ayarlar ayrı dosyalarda

Her dosya İngilizce ve Rusça açıklama ve örneklerle başlar. Hepsinde: `enabled` aç ya da kapat, `command` ve `aliases` komut adları, `maps` [nerede çalıştığı](GUIDE.tr.md#v154-maps).

| | Ayar | Varsayılan | Ne yapar |
|---|---|---|---|
| `config.yml` | `server-site / site-show` | `""` / `menus, zone-board: true` | site adresi; nerede gösterilir |
| `game/jobs.yml` | `jobs.anti-abuse.no-rebuild` | `true` | inşaatçı: bir yer bir kez öder; kırılan kendi bloğun sonrakini ödemez |
| `config.yml` | `join-kits.window` | `true` | `/ibkit` pencereyi açar |
| `shops/server-shops.yml` | `guard` | `1.4` | alış fiyatı satış × bu sayının altına inmez |
| `shops/server-shops.yml` | `shops.<shop>.markup` | `5` | almak satmaktan kaç kat pahalı |
| `game/big-tools.yml` | `work-in-mines / sneak-breaks-one / harder-by` | `false / true / 1.5` | madenlerde 3×3; Shift tek blok kırar; komşu ne kadar sert olabilir |
| `game/ranks.yml` | `salary.enabled / every-minutes` | `true / 30` | maaş: açık mı, kaç dakikada bir |
| `game/ranks.yml` | `prefix.min-length / max-length / format` | `2 / 12` | ön ekin uzunluğu ve görünümü |
| `game/ranks.yml` | `words.bad / allowed / reserved` |  | küfürler, istisnalar, ayrılmış sözcükler |
| `game/zones.yml` | `daily-limit` | `30000` | maden ve kerestenin günlük ödemesi |
| `game/zones.yml` | `forest.hits / hit-delay-ms / tree-rest-seconds` | `5 / 250 / 0` | ağaç başına darbe, en kısa ara, ağacın dinlenmesi (sn) |
| `game/zones.yml` | `forest.pay` | `3 … 5` | ağaç türüne göre ücret |
| `game/zones.yml` | `forest.bonus · mine.bonus` | `12, 25 · 250, 40` | ödül: kaç ağaçta (blokta) bir, ne kadar |
| `game/zones.yml` | `board.mode` | `own` | panoyu kim çizer: `own`, `placeholders`, `off` |
| `shops/buyer.yml` | `upgrades.owner / max-level / percent-per-level / price / price-factor` | `player / 10 / 3 / 2500 / 1.7` | geliştirme: kimin, kaç seviye, seviye başı %, ilk fiyat, artış |
| `shops/buyer.yml` | `auto-sell.maps / every-seconds / hotbar` | `[survival, survival1] / 15 / false` | otomatik satış: haritalar, sıklık, hızlı çubuk da |
| `shops/storage.yml` | `pages / gift-pages / clear-on-wipe` | `6 / … / false` | her sayfanın fiyatı; hediye sayfalar; sıfırlamada boşalt |
| `shops/storage.yml` | `disabled-maps` | `[hub, lobby, spawn, anarchy]` | çalışmadığı haritalar |
| `game/quest-npcs.yml · shops/smith.yml · shops/drinks.yml · shops/announce.yml` | `disabled-maps` | `[hub, lobby, spawn]` | çalışmadığı haritalar |
| `shops/smith.yml` | `repair.prices / percent-per-enchant-level` | `40 … 5000 / 5` | malzemeye göre tam onarım fiyatı; büyü seviyesi başına ek, % |
| `shops/smith.yml` | `enchant.prices / max-level / disabled` | `900 … / {} / curses` | 1. seviye fiyatı; kendi sınırın; satılmayanlar |
| `shops/drinks.yml` | `sections.drinks / sections.vapes` | `true / false` | içecekler ve vape; vape kapalı |
| `shops/announce.yml` | `price / cooldown-minutes / pause-seconds / links` | `1500 / 10 / 60 / false` | fiyat, oyuncu başına dakika, iki duyuru arası saniye, bağlantılar |
| `game/tops.yml` | `kinds / skip-maps` | `[money, earned, kills, arena, online, clans] / [hub, lobby, spawn]` | sekmeler; gizli haritalar |
| `game/win-screen.yml` | `places` |  | `case`, `casino`, `lottery`, `buyer`, `daily`, `achievement`, `top`: her biri ayrı |
| `game/quest-npcs.yml` | `tasks-per-day / pay-factor / percent-per-level / levels` | `4 / 1.6 / 10 / [0, 10, 30, 70, 140]` | günlük istek, ücret = `/sell` fiyatı × bu, seviye başı ek, %, seviyeler için güven |
| `game/newbie-path.yml` | `enabled / command / hub-hint / join-delay-seconds / remind-minutes / allow-skip` | `true / path / true / 8 / 10 / true` | Yeni oyuncu yolu: açık mı, komut, merkezde ipucu, girişten kaç saniye sonra, ne sıklıkta hatırlatma, adım atlanabilir mi. [→](GUIDE.tr.md#newbie-path) |
| `game/newbie-path.yml` | `paths.<map>` |  | Bir haritanın yolu: haritalar, adımlar (`type`, `target`, `filter`, `name`, `hint`, `icon`, `open`, `reward`) ve büyük ödül `finish` |
| `game/item-transfer.yml` | `enabled / command / aliases` | `true / moveitems / [itemmove]` | Anarşiler arasında eşya taşıma (1.5.8). [→](GUIDE.tr.md#item-transfer) |
| `game/item-transfer.yml` | `price / currency` | `50 / ""` | kendi fiyatı olmayan haritalar için bir taşımanın fiyatı; boş — bağış para birimi (yakut); ya da başka birinin adı, örneğin `dollars` |
| `game/item-transfer.yml` | `per-day` | `3` | oyuncunun günde kaç taşıma hakkı var, 0 — sınırsız |
| `game/item-transfer.yml` | `new-map-days` | `0` | yeni Anarşi açılış gününden itibaren bu kadar gün taşımaya kapalı, zenginler ele geçirmesin diye. 0 — hemen açık |
| `game/item-transfer.yml` | `combat-seconds / slots` | `15 / 45` | bir oyuncuyla savaştan sonra bu kadar saniye taşıma yok; bir taşımaya kaç yığın sığar, 1–45 |
| `game/item-transfer.yml` | `money.enabled / fee-percent / max` | `true / 0 / 0` | "Para da götür" düğmesi; paradan komisyon, %; tek taşımada bundan fazlası olmaz, 0 — sınırsız |
| `game/item-transfer.yml` | `blocked` | `*SHULKER_BOX, *CHEST, BARREL, *BUNDLE` | taşınamayanlar; `*` — herhangi harfler: `"*SHULKER_BOX"` |
| `game/item-transfer.yml` | `private-blocks` | `false` | `true` — koruma blokları taşınabilir. Başta taşınamaz: yeni haritada yeniden yapılır ya da satın alınır. Sıradan demir, altın ve elmas bloklar koruma bloğu sayılmaz ve taşınır |
| `game/item-transfer.yml` | `maps.<map>` | `{}` | `price`, `enabled`, `name`, `icon`, `opened` |
| `pvp/arenas.yml` | `enabled / command / maps` | `true / arena / []` | PvP arenaları; `maps` — Nerede çalışır (1.6.0). [→](GUIDE.tr.md#pvp-arena) |
| `pvp/arenas.yml` | `arenas.<id>.reward` | `money: 100` | öldürme ödülü: para, başka para birimi, eşya, komut |
| `pvp/arenas.yml` | `arenas.<id>.entry / points` | `random / []` | Nerede belirir: içeride rastgele bir yerde ya da işaretlediğiniz noktalarda |
| `pvp/arenas.yml` | `arenas.<id>.protect-seconds` | `5` | Girişte koruma, saniye: arenaya yeni girene kaç saniye vurulamaz; 0 — koruma yok |
| `pvp/arenas.yml` | `arenas.<id>.keep-items / keep-levels` | `false / true` | Ölünce eşyalar kalır · Ölünce seviyeler kalır: `keep-items`: kapalı — eşyalar öldürenindir, açık — her zaman kalır; `keep-levels`: seviyeler için aynısı |
| `pvp/arenas.yml` | `arenas.<id>.entry-price` | `0` | Giriş ücreti: 0 — ücretsiz; para hazineye gider |
| `pvp/arenas.yml` | `arenas.<id>.allow` | `[pearl, golden-apple, …]` | Neler serbest: inciler, elmalar, iksirler, içecekler, totemler, kalkanlar, yaylar, kristaller, üç dişli mızraklar, topuzlar, oltalar. Koro meyvesi, elitra ve uçuş başta yasaktır |
| `pvp/arenas.yml` | `arenas.<id>.forbidden` | `[]` | Diğer yasak eşyalar: istediğiniz eşyalar, örneğin `NETHERITE_*` ya da `FIREWORK_ROCKET` |
| `pvp/arenas.yml` | `arenas.<id>.closed` | `true` | Yalnızca girişten: yürüyerek girilmez, yalnızca girişten |
| `pvp/arenas.yml` | `blocked-commands` | `[sethome, tpa, back, …]` | Arenada yasak komutlar: savaş yokken bile arenada çalışmaz: ev (`sethome`), arkadaş çağırma (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, tamir. Liste değiştirilebilir; `sethome`, `/cmi sethome` komutunu da kapatır. Arenaların ortak ayarlarında |
| `pvp/arenas.yml` | `arenas.<id>.roof / dome-height` | `flat / 0` | Çitin tavanı · Kubbenin yüksekliği: düz tavan duvarların yüksekliğindedir. Kubbe duvarların üstünden başlar ve ortaya doğru yumuşakça yükselir: duvarlar 85'e kadar, kubbe yüksekliği 16 — ortada 101. 0 — yükseklik kendiliğinden hesaplanır. Hazır çit birkaç saniyede kendiliğinden yeniden kurulur |
| `pvp/arenas.yml` | `same-victim-per-day / count-same-ip` | `10 / false` | hileye karşı koruma: aynı kurban günde 10 kez sayılır, aynı adresten oyuncular hiç sayılmaz |
| `pvp/arenas.yml` | `board.enabled / mode / title / lines / duel-title / duel-lines` | `true / own / …` | Arena tablosu ve TAB. [→](GUIDE.tr.md#arena-board) |
| `pvp/duels.yml` | `enabled / command / maps` | `true / duel / []` | Bahisli düellolar; `maps` — Nerede çalışır (1.6.0). [→](GUIDE.tr.md#duels) |
| `pvp/duels.yml` | `currency / min-stake / max-stake / default-stake / step / tax-percent` | `"" / 0 / 100000 / 0 / 500 / 5` | En az bahis; En çok bahis; Başlangıç bahsi; Düğme adımı; Hazineye, % |
| `pvp/duels.yml` | `accept-seconds / start-seconds / max-minutes / return-seconds / on-common-arena / allow-same-ip / protect` | `60 / 5 / 5 / 10 / true / false / true` | Yanıt süresi, saniye; Savaş öncesi sayım, saniye; En uzun savaş, dakika; Arenadan dönüş, saniye; Düello arenası yoksa normalde; Aynı adrese izin ver; Yabancılar karışamaz |
| `pvp/duels.yml` | `idle-minutes / leave-seconds` | `2 / 5` | Kimse vurmuyor: berabere, dakika; Dövüşten önce çıkış süresi, sn |
| `pvp/trap.yml` | `enabled / command` | `true / trap` | Tuzak: obsidyen küp (1.6.0). [→](GUIDE.tr.md#trap) |
| `pvp/trap.yml` | `seconds / cooldown-seconds / size` | `10 / 30 / 5` | Kaç saniye durur; Yeniden kullanım, saniye; Küpün kenarı, blok (5 — içi 3×3, 7 — içi 5×5) |
| `pvp/trap.yml` | `block / item / glow` | `OBSIDIAN / NETHERITE_SCRAP / true` | Küpün bloğu; Eldeki eşya; Parlar |
| `pvp/trap.yml` | `recipe.enabled / amount / grid` | `true / 1 / 9 × item` | ortada netherit parçası, üstünde ve altında elmas blokları, solda ve sağda ender incileri, dört köşede obsidyen. Oyuncular tarifi `/trap` ile görür. |
| `pvp/battle-items.yml` | `enabled / command / maps / in-safe-zones` | `true / battleitems / [] / false` | Savaş eşyaları; `maps` — Nerede çalışır; Dövüşün yasak olduğu yerde (1.6.0). [→](GUIDE.tr.md#battle-items) |
| `pvp/battle-items.yml` | `auction-only` | `true` | Yalnızca açık artırmada satış |
| `pvp/battle-items.yml` | `items.<id>.item / name / glow / cooldown-seconds / radius` | `ENDER_EYE / … / true / 45 / 10` | Eldeki eşya; Ad; Parlar; Yeniden kullanım, saniye; Yarıçap, blok |
| `pvp/battle-items.yml` | `items.<id>.effects / fire-seconds / freeze-seconds` | `[…] / 8 / 3` | Etkiler; Yanma, saniye; Donma, saniye |
| `pvp/battle-items.yml` | `items.<id>.stats` | `attack_damage, max_health, armor, armor_toughness, movement_speed, attack_speed` | Tılsımlar ve küreler sol elde tutulur (F tuşu), orada oldukça çalışır; aynı anda bir tane. |
| `pvp/battle-items.yml` | `items.<id>.recipe.enabled / amount / grid` | `true / 1 / 9 × item` | Üretilebilir; Kaç tane çıkar |
| `pvp/combat.yml` | `enabled / command / maps` | `true / pvp / []` | Savaş modu; `maps` — Nerede çalışır (1.6.0). [→](GUIDE.tr.md#combat-mode) |
| `pvp/combat.yml` | `seconds` | `15` | savaşın kaç saniye sürdüğü |
| `pvp/combat.yml` | `block-commands / allowed-commands` | `true / [msg, m, r, reply, tell, w, pm]` | komutları yasaklamak; hangilerine izin var |
| `pvp/combat.yml` | `no-flight / no-elytra` | `true / false` | uçuşu kapatmak; elitrayı yasaklamak |
| `pvp/combat.yml` | `action-bar / health-bar` | `true / true` | çubuğun üstünde süre; vuruşundan sonra `hit-seconds` saniye: isim, kalpler ve hasar, `Steve ❤❤❤❤❤ (-3.5)` |
| `pvp/combat.yml` | `hit-seconds` | `2` | Kaç saniye gösterilsin |
| `pvp/combat.yml` | `top-bar` | `false` | rakibin canı üstte çubuk olarak da; başta kapalı, üst kısım boss için |
| `pvp/combat.yml` | `quit-is-death` | `true` | savaşta çıktı — öldü |
| `pvp/combat.yml` | `kill-messages / messages` | `true / [{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | kendi öldürme mesajlarınız: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `pvp/combat.yml` | `newbie-minutes` | `30` | yeni oyuncuya ilk 30 oyun dakikasında vurulamaz; korumayı `/pvpmode on` ile kendisi kaldırır; 0 — kapalı |
| `pvp/combat.yml` | `cooldowns` | `only-in-combat: true · enchanted-apple: 20 · golden-apple: 0` | büyülü elmalar arasında 20 saniye, altın elmalar arasında bekleme yok |
| `pvp/combat.yml` | `toggle.enabled` | `false` | oyuncu PvP'yi kendisi için `/pvpmode off` ile kapatır. Kapalıdır, `ibeconomy.pvp.toggle` izni de gerekir |
| `pvp/combat.yml` | `enchanted-apple-recipe` | `false` | büyülü altın elma tarifi: bir elma ve 8 altın blok. Oyunda böyle bir tarif yoktur, bu yüzden başta kapalıdır |
| `events/airdrop.yml` | `enabled / maps` | `true / []` | Olaylar: hava yardımı; `maps` — Nerede çalışır (1.6.0). [→](GUIDE.tr.md#airdrop) |
| `events/airdrop.yml` | `schedule` | `true` | kendiliğinden gelmek; `false` — yalnızca yönetici düğmesi ve komutuyla |
| `events/airdrop.yml` | `every-minutes / spread-minutes` | `120 / 30` | kaç dakikada bir ve kimse saati tahmin etmesin diye rastgele ne kadar ekleneceği |
| `events/airdrop.yml` | `min-players` | `2` | haritada kaç oyuncu olması gerektiği; az ise olay bekler |
| `events/airdrop.yml` | `days / from / to` | `[] / 00:00 / 23:59` | haftanın günleri ve sunucu saatine göre saatler; boş — her gün |
| `events/airdrop.yml` | `worlds` | `[]` | haritanın hangi dünyalarında; boş — normal dünyada |
| `events/airdrop.yml` | `min-distance / max-distance` | `100 / 1500` | dünyanın spawn'ından kaç blok uzağa düştüğü |
| `events/airdrop.yml` | `open-after-seconds / stay-minutes` | `300 / 10` | ne zaman açıldığı ve ne kadar açık kaldığı |
| `events/airdrop.yml` | `tell-place / beam` | `true / true` | koordinatları sohbete yazmak; sandığın üstündeki ışık. İlkini kapatırsanız oyuncular ışığı arar |
| `events/airdrop.yml` | `list.<id>.items / max-items` | `… / 9` | her türde: içinde ne var, hangi şansla, kaç farklı eşya (`min-items`, `max-items`) |
| `events/airdrop.yml` | `call` | `enabled: false · currency: rubies · price: 100 · cooldown-minutes: 60` | oyuncu `/mapevents` içindeki düğmeyle yakut karşılığı hava yardımı çağırır. Başta kapalı |
| `events/secret-trader.yml` | `enabled / maps` | `true / []` | Olaylar: gizli tüccar; `maps` — Nerede çalışır (1.6.0). [→](GUIDE.tr.md#secret-trader) |
| `events/secret-trader.yml` | `place` | `random` | `random` — rastgele yer, `spots` — sizinkilerden biri |
| `events/secret-trader.yml` | `spots` | `[]` | yerleriniz: orada durup düğmeye basın, istediğiniz kadar |
| `events/secret-trader.yml` | `hint` | `area` | sohbetin yazdığı: `exact` — tam yer, `area` — yaklaşık, `none` — hiçbir şey |
| `events/secret-trader.yml` | `stay-minutes` | `15` | kaç dakika kaldığı |
| `events/secret-trader.yml` | `goods-count` | `5` | bütün listeden kaç farklı ürün getirdiği |
| `events/secret-trader.yml` | `goods` | `…` | `stock` — toplam kaç tane olduğu, `per-player` — bir oyuncunun kaç tane alabileceği, `weight` — büyük oldukça daha sık çıkar |
| `events/contests.yml` | `enabled / command / maps` | `true / contest / []` | Olaylar: yarışmalar; `maps` — Nerede çalışır (1.6.0). [→](GUIDE.tr.md#contests) |
| `events/contests.yml` | `list.<id>.type: fish` | | tutulan balık |
| `events/contests.yml` | `list.<id>.type: ore` | | kazılan cevher |
| `events/contests.yml` | `list.<id>.type: wood` | | kesilen odun |
| `events/contests.yml` | `list.<id>.type: mobs` | | öldürülen yaratıklar |
| `events/contests.yml` | `list.<id>.type: harvest` | | toplanan olgun ürün |
| `events/contests.yml` | `boss-bar / bar-color / min-score / prizes` | `false / YELLOW / 1 / …` | Üstte çubuk; İlk üç ödülü |
| `events/boss.yml` | `enabled / min-players` | `true / 0` | Olaylar: boss; Çevrimiçi oyuncu, en az. [→](GUIDE.tr.md#boss) |
| `events/boss.yml` | `arenas` | `[all]` | hangi arenalarda: `[all]` — hepsinde, `[pvp-1, pvp-2]` — bunlarda, boş — hiçbirinde |
| `events/boss.yml` | `list.<id>.mob / health / damage / speed / size` | `WITHER_SKELETON / 600 / 9 / 0.28 / 2` | hangi yaratık, ne kadar can, ne kadar sert vurduğu, hızı ve boyu |
| `events/boss.yml` | `list.<id>.money` | `20000` | herkes için para, hasara göre bölünür |
| `events/boss.yml` | `min-damage-percent` | `1` | bu yüzdeden az hasar veren ödül alamaz |
| `events/boss.yml` | `start-on` | `all` | `all` — seçili hepsinde aynı anda, `random` — her seferinde birinde |
| `events/boss.yml` | `no-pvp` | `false` | boss yaşarken arenadaki oyuncular birbirine vuramaz, birlikte dövüşsünler diye; `false` — her zamanki gibi vurabilirler |
| `events/boss.yml` | `list.<id>.abilities` | `[lightning, shockwave, minions, rage]` | numaralar: yıldırım, itme, çekme, yakma, zehir, yardımcı çağırma, savaşın sonunda öfke |
| `events/boss.yml` | `list.<id>.ability-seconds` | `10` | kaç saniyede bir numara |
| `events/death-chest.yml` | `enabled / arenas / start-on / min-players` | `true / [all] / random / 2` | Ölüm sandığı; Hangi arenalarda (1.6.0). [→](GUIDE.tr.md#death-chest) |
| `events/death-chest.yml` | `every-minutes / open-after-seconds / stay-minutes / list` | `180 / 120 / 5 / …` | Kaç dakikada bir; Açılma süresi, saniye; Kalış, dakika |
| `events/courier.yml` | `enabled / command / maps` | `true / courier / []` | Kurye; `maps` — Nerede çalışır (1.6.0). [→](GUIDE.tr.md#courier) |
| `events/courier.yml` | `pay` | `base: 100 · per-100-blocks: 200 · max: 5000` | `base` her zaman ödenir, `per-100-blocks` — her 100 blok için, `max` — bundan fazlası olmaz |
| `events/courier.yml` | `min-distance / max-distance` | `150 / 600` | alıcının ne kadar uzakta olabileceği |
| `events/courier.yml` | `time` | `base-seconds: 60 · seconds-per-100-blocks: 30` | ne kadar süre verildiği: `base-seconds` artı `seconds-per-100-blocks` |
| `events/courier.yml` | `per-day` | `5` | günde kaç paket; 0 — sınırsız |
| `events/courier.yml` | `lose-on-teleport / lose-on-death` | `true / true` | ışınlanınca ve ölünce paketi kaybetmek |
| `game/windows.yml` | `<window>.title / title-color / frame / frame-lore / fill / fill-lore` | `…` | Yeni pencerelerin kendi görünümü (1.6.0). [→](GUIDE.tr.md#window-looks) |
| `config.yml` | `map-events.enabled / command / aliases` | `true / mapevents / []` | PvP'yi kendiniz için kapatıp açmak (1.6.0). [→](GUIDE.tr.md#event-schedule) |
| `clans/clans.yml` | `kit.every-hours / member-hours / levels` | `24 / 24 / 2, 3, 5, 6` | klan kiti: ne sıklıkta, önce klanda kaç saat, seviyeye göre eşyalar |

<!-- /1.5.4 -->
<a id="prices-and-shop"></a>
## shops/prices.yml ve shops/shop.yml

**shops/prices.yml** — `default:` tüm haritalardaki fiyatlar (`WHEAT: 2`); `maps: <harita>:` bir haritanın kendi fiyatları, `0` — orada alınmaz. Listede olmayan eşyalar alınmaz. Adlar: Minecraft malzemeleri.

**shops/shop.yml** — menünün `rows` değeri, sonra `items.<id>`: `slot`, `icon`, `name`, `lore`, `price`, `currency` (`""` — `donation-shop.currency`), `commands` (konsol, `%player%`), `permission` (kim alabilir), `once` (`true` — oyuncu başına bir satın alma). Oyuncunun dilinde yazılar: `{t:anahtar}` — `lang/*.yml` içinden bir satır, `{key:<şablon>}` — o kasanın anahtarının adı. Mağazadaki kasa anahtarları eşyadır (`... 1 item`). 1.3.4'ten beri aynısı `shops.<harita>` altında haritalara göre gruplanır (`hub`, `default`, kendi haritaların), her mağazada `title`, `rows` ve `delivery` (`map` / `now`); bir ürün `delivery` değerini değiştirebilir. 1.3.5'ten beri: her isimde mağazalar (`map:`, `permission`, `permission-name`, `hide-locked`, `discounts`) ve ürün alanları `permission-name`, `owned-permission`, `discounts` — rehbere bakın.
