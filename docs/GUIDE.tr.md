<p align="center"><img src="images/banner.png" alt="IB Economy" width="760"></p>

<h1 align="center">IB Economy — Kılavuz</h1>

<p align="center">
<a href="GUIDE.md">English</a> · <a href="GUIDE.ru.md">Русский</a> · <a href="GUIDE.uk.md">Українська</a> · <a href="GUIDE.de.md">Deutsch</a> · <a href="GUIDE.es.md">Español</a> · <a href="GUIDE.fr.md">Français</a> · <a href="GUIDE.pl.md">Polski</a> · <a href="GUIDE.pt.md">Português</a> · <b>Türkçe</b> · <a href="GUIDE.zh.md">中文</a>
</p>

<p align="center">
Her özelliğin nasıl çalıştığı ve nasıl ayarlandığı, adım adım.<br>
Her ayar ve varsayılan değeri: <a href="CONFIG.tr.md"><b>yapılandırma kılavuzu</b></a> · Genel bakış: <a href="README.tr.md"><b>README</b></a>
</p>

---

<a id="contents"></a>
## İçindekiler

| | | |
|---|---|---|
| **1. [Başlangıç](#getting-started)** | **6. [Blokla koruma](#block-privates)** | **11. [Sıralama, hologramlar, ekranlar](#tops-and-screens)** |
| [Kurulum](#installation) · [Ayarlar nerede](#settings-files) · [Taşınma](#moving-in) | **7. [Bölge mağazası](#region-shop)** | [Sıralama](#top) · [Hologramlar](#holograms) · [Karşılama](#join-greeting) |
| [Parayı kim tutar](#economy-provider) · [Ağ](#network) | **8. [Hazine ve vergiler](#treasury-and-taxes)** | [Herkese açık sıralama](#public-top) · [Bedrock](#bedrock) · [Placeholder'lar](#placeholders) |
| **2. [Para birimleri ve haritalar](#currencies-and-maps)** | [Hazine](#treasury) · [Vergiler](#taxes) · [Ölümde kayıp](#death-loss) | **12. [Koruma ve yönetici araçları](#protection-and-admin)** |
| [Para birimleri](#currencies) · [Haritalar](#maps) · [Hub ve kapalı haritalar](#map-limits) · [Döviz](#exchange) | **9. [Oyunlar ve topluluk](#games-and-community)** | [Yan hesap koruması](#alt-protection) · [Geri alma ve istatistik](#undo-and-stats) |
| [Haritalar arası para](#map-transfer) · [Sezonlar](#seasons) | [Ödüller](#bounties) · [Piyango](#lottery) · [Hedefler](#server-goals) | [Yedekler](#backups) · [Güncellemeler](#update-check) |
| **3. [Ödeme ve takas](#paying-and-trading)** | **10. [Mağazalar ve bağışlar](#shops-and-donations)** | **13. [Discord ve web paneli](#discord-and-web)** |
| [/pay](#pay) · [/trade](#trade) · [Tabelalar](#signs) · [Hesaplar](#shared-accounts) | [Bağış mağazası](#donation-shop) · [Yükleme](#website-top-up) | **14. [Diller, komutlar, API](#languages-and-api)** |
| **4. [Banka ve para araçları](#bank-and-money-tools)** | [Abonelikler](#subscriptions) | **15. [Tüccarlar (NPC)](#traders)** |
| [Banka](#bank) · [Banknotlar](#banknotes) · [Krediler](#loans) · [Sigorta](#insurance) | | [Dükkân](#trader-shop) · [Köylü penceresi](#trader-merchant) · [Görevliler](#trader-clerks) |
| **5. [Para kazanmak](#earning-money)** | | **16. [Kasalar ve totemler](#cases)** |
| [Oyun süresi](#playtime-reward) · [Günlük](#daily-reward) · [Moblar ve maden](#mobs-and-ore) | | [Anahtarlar](#case-keys) · [Ödüller](#case-prizes) · [Totemler](#totems) |
| [Madenler](#mines) · [/sell](#sell) · [Sıralama ödülleri](#top-rewards) | | **17. [Kumarhane](#casino)** · [Oyunlar](#casino-games) · [Sınırlar](#casino-limits) · [Slotlar](#casino-slots) |
| **18. [Açık artırma ve posta](#auction)** · [Posta ve paketler](#mail) | **19. [Görevler](#quests)** · **20. [Sezon kartı](#season-pass)** | **21. [Ekonomi etkinlikleri](#economy-events)** |
| **22. [Ana menü](#main-menu)** · **23. [Özel menüler (DeluxeMenus yerine)](#custom-menus)** | **24. [Meslekler](#jobs)** · **25. [Güçlendiriciler](#boosters)** | **26. [Sıralama heykelleri](#top-statues)** · **27. [Menü eşyaları](#menu-items)** · **28. [Kitler: girişte, komutla ve tıklayarak](#join-kits)** |
| **29. [Kurulum sihirbazı](#setup-wizard)** · **30. [Oyun içi düzenleyici](#editor)** | **31. [Alım siparişleri](#orders)** · **32. [Borsa ve fiyat geçmişi](#market)** | **33. [Oyuncu dükkânları: vitrin ve arama](#player-shops)** · **34. [Satış sandığı ve asası](#sell-chests)** |
| **35. [Ücretli komutlar](#command-costs)** · **36. [Oy ödülleri](#votes)** | **37. [Otomatik denge](#auto-balance)** | **38. [Dupe takibi](#dupe-watch)** |
| **39. [Başarımlar](#achievements)** · **40. [Koleksiyonlar](#collections)** | **41. [Sunucu kontratları](#contracts)** · **42. [Canlı müzayede](#live-auction)** | **43. [İstatistiklerim](#my-stats)** · **44. [Bağış mağazasından hediye](#gifts)** |
| **45. [Kasalar fareyle](#case-editor)** · **46. [Ayar denetimi](#doctor)** | **47. [ShopGUI+ ve EconomyShopGUI mağazaları](#shop-import)** · **48. [Siteden yönetim ve Discord raporu](#web-manage)** | **49. [Planlı para sıfırlama](#wipe-schedule)** · **50. [Klasörlü dosyalar, hologramlar, placeholder'lar](#v151-files)** |
| **51. [Tüm komutlar, yetkiler ve placeholder'lar](#all-lists)** | **52. [Bağış pazarı, öldürme ve süre sıralaması, yazılar](#v152)** | **53. [Klanlar](#clan-system)** |
| **54. [Tüm hologramlar ve komutları](#all-holograms)** | **55. [Örnekleriyle tüm komutlar](#command-examples)** · **56. [Tüm izinler: kimde ne var](#all-permissions)** | **57. [Yer tutucular ve etiketler: nereye yazılır](#where-placeholders)** |
| **58. [1.5.4 yenilikleri: mağazalar, ayrıcalıklar, kereste, alıcı, depo](#v154)** | **59. [TAB, CMI ve LuckPerms: neyi nereye yazmalı](#tab-cmi-lp)** | **60. [1.5.4: tüm komutlar, izinler, yer tutucular, eylemler ve köylüler](#v154-lists)** |
| **61. [Yeni oyuncu yolu](#newbie-path)** | [Menüler ve 9. yuvadaki saat fareyle](#editor-menus) · [Komut yerine pencereler](#windows) · [Bağış mağazası ve koruma bloğu mağazası fareyle](#editor-shops) · [Görevler, işler, ayrıcalıklar ve ödüller fareyle](#editor-rewards) | [Birkaç aynı merkez: haritayı kopyala](#editor-copy) · [Ayarlarda arama](#editor-search) · [Evin, madenin ya da kerestehanenin boyutunu değiştir](#editor-resize) |
| **62. [Anarşiler arasında eşya taşıma](#item-transfer)** | [Örnek: baştan sona 4 Anarşi](#item-transfer-example) · [Eklentinin altın baltası: nasıl alınır](#golden-axe) | |
| **63. [1.6.0'daki yenilikler: nereden başlamalı](#v160)** | [Önce haritaları işaretleyin](#work-maps) · [Düzenleyici, sayfa 2](#editor-page-2) · [Yeni pencerelerin kendi görünümü](#window-looks) | **73. [1.6.0: komutlar, izinler, yer tutucular, hologramlar ve köylüler](#v160-lists)** |
| **64. [PvP arenaları](#pvp-arena)** | [Bir dakikada arena yapmak](#arena-make) · [Arenanın bütün düğmeleri](#arena-settings) · [Arena tablosu ve TAB](#arena-board) · [Sıralama, hologramlar ve heykeller](#arena-tops) | **65. [Bahisli düellolar](#duels)** · [Üç düello](#duel-modes) · [Düello kitleri](#duel-kits) |
| **66. [Savaş modu](#combat-mode)** | [DeluxeCombat yerine geçirmek](#replace-deluxecombat) | **72. [Tam yedek](#full-backup)** |
| **67. [Olaylar: hava yardımı](#airdrop)** · **68. [Olaylar: gizli tüccar](#secret-trader)** | **69. [Olaylar: yarışmalar](#contests)** · **70. [Olaylar: boss](#boss)** · [Takvim: hava yardımı, tüccar, yarışmalar ve boss için aynı](#event-schedule) | **71. [Kurye](#courier)** |

> [!TIP]
> Her özellik `config.yml` içinde açılıp kapatılır (`enabled: true/false`). 1.6.1'den beri büyük özelliklerin ayarları kendi dosyalarındadır: [ne nerede](#settings-files). Bir değeri değiştirin, sonra `/ibe reload`. Kapalı bir özellik komutlarını kaydetmez.

---

<a id="getting-started"></a>
## 1. Başlangıç

<a id="installation"></a>
### Kurulum

1. `IBEconomy-<sürüm>.jar` dosyasını `plugins/` içine koyun.
2. Mağazalarınız ve meslekleriniz Vault kullanıyorsa (neredeyse hepsi kullanır) **Vault** veya **VaultUnlocked** kurun.
3. Sunucuyu başlatın — `config.yml`, `currencies/` ve `lang/` ile `plugins/IBEconomy/` oluşur.
4. Haritaları `world-groups`, dili `language` içinde ayarlayın, sonra `/ibe reload`.

> [!NOTE]
> Başka bir ekonomi eklentisi mi var (CMI, EssentialsX, EasyEco)? Önce [Parayı kim tutar](#economy-provider) bölümünü okuyun.

<a id="settings-files"></a>
### Ayarlar nerede

1.6.1'den beri `config.yml` eski boyutunun yaklaşık üçte biridir. İçinde genel ayarlar, küçük özellikler ve açma kapama satırları vardır. Her büyük özelliğin bir klasörde kendi dosyası vardır:

| Klasör | İçinde ne var |
|---|---|
| `economy/` | banka, krediler, vadeli hesaplar, hazine ve vergiler, haritalar arası para, ücretli komutlar, kazanç |
| `shops/` | `/sell`, borsa, açık artırma, bağış pazarı, alım ilanları, tabelalar, tüccarlar, fiyatlar ve ürünler |
| `game/` | meslekler, görevler, sezon bileti, günlük ödül, güçlendiriciler, madenler, kumarhane, oylar, kitler |
| `land/` | koruma blokları ve evler |
| `interface/` | menülerin görünümü, `/ibmenu` düğmeleri, menü eşyaları |
| `holograms/` | hologramlar, sıralamalar, heykeller, sıralama ödülleri |
| `cases/` | kasalar |
| `clans/` | klanlar |
| `admin/` | web paneli, kopyalama takibi, planlı sıfırlama, karşılama mesajı, komut adları |

Dosya dosya tam liste: [ayar rehberi](CONFIG.tr.md#config-files). Aynı liste eklentinin yanında `FILES.txt` içinde de vardır.

**Örnek: banka faizini değiştirmek**

1. `plugins/IBEconomy/config.yml` dosyasını açın ve `bank:` satırını bulun. Üstünde, oktan sonra dosyanın yolu yazar: `→ economy/bank.yml`.
2. Oradaki `enabled: true` veya `false` bankayı açar ya da kapatır.
3. Geri kalan her şey `plugins/IBEconomy/economy/bank.yml` içindedir. Sayıyı değiştirip dosyayı kaydedin.
4. `/ibe reload` yazın.

**Dosyalara hiç dokunmadan:** `/ibe editor` aynı ayarları fareyle değiştirir, `/ibe search bank` ise ayarı bulur ve hangi dosyada olduğunu gösterir.

- **Eski bir sürümden mi güncelliyorsunuz?** Bir şey yapmanız gerekmez: ilk açılışta eklenti ayarlarınızı dosyalara kendisi dağıtır. Tüm değerleriniz kalır. Eski dosyanın tamamı `backups/config/` içinde saklanır.
- **Her şeyi `config.yml` içine yazmaya mı alıştınız?** Bu hâlâ çalışır: oraya yazılan ayar önceliklidir ve bir sonraki değişiklikte ya da açılışta kendi dosyasına taşınır.
- **1.6.0 sürümüne mi dönüyorsunuz?** Sunucuyu durdurun, `backups/config/` içindeki en yeni `config-v53-<tarih>.yml` dosyasını alıp `config.yml` yerine koyun. 1.6.0 yeni dosyaları okumaz.

<a id="moving-in"></a>
### Başka bir eklentiden taşınma

1. IB Economy'yi eski eklentinin yanına kurun ve sunucuyu başlatın.
2. Bir içe aktarma komutu çalıştırın:

| Komut | Bakiyeleri nereden alır |
|---|---|
| `/ibe import cmi` · `xconomy` · `tne` | CMI, XConomy, TheNewEconomy — doğrudan SQLite veritabanlarından |
| `/ibe import easyeco` | haritalarıyla birlikte EasyEco |
| `/ibe import essentials` | EssentialsX `userdata` |
| `/ibe import playerpoints rubies` | PlayerPoints'i rubies para birimine |
| `/ibe import vault <eklenti>` | Vault'ta kayıtlı herhangi bir ekonomi (eski eklenti parayı MySQL'de tutsa bile) |

3. Önizlemeyi kontrol edin ve 30 saniye içinde `/ibe confirm` ile onaylayın. Para birimi ve harita da verilebilir: `/ibe import cmi dollars survival`.
4. Eski eklentiyi kaldırın (veya ekonomisini kapatın) ve yeniden başlatın.

<a id="economy-provider"></a>
### Parayı kim tutar

Tek bir ayar, `economy-provider`, **ana** para birimini kimin tuttuğuna karar verir:

| Değer | Ne olur |
|---|---|
| `ibeconomy` | Parayı IB Economy tutar, Vault'a kaydolur ve `/balance`, `/pay`, `/baltop` komutlarını devralır. **Önerilen.** |
| `CMI`, `Essentials`, `XConomy`... | Ana para birimini o eklenti tutar. IB Economy onunla Vault üzerinden çalışır, kendi `/balance` ve `/pay` komutlarını kaydetmez, yine de ek para birimleri, banka, banknotlar, ödüller ve placeholder'lar sağlar. |
| `auto` | Bulunursa başka bir ekonomi eklentisi, yoksa IB Economy. |

<a id="network"></a>
### Sunucu ağı (BungeeCord, Velocity)

Tek sunucuya burada bir şey gerekmez. Haritalarınız farklı sunuculardaysa (hub birinde, Anarşi diğerinde) para, açık artırma, `/ibmail`, siparişler, sözleşmeler, canlı açık artırma, borsa fiyatları, hediyeler ve ödüller tek bir MySQL veritabanıyla ortak olabilir. Oyuncular hub'dan her haritanın açık artırmasına ve sözleşmelerine bakar, satın alır, teklif verir; eşya kendi haritasında bekler.

**[Adım adım ayrıntılı ağ kılavuzu](NETWORK.tr.md)**: MySQL nereden alınır, her sunucuya ne yazılır (hub, Anarşi ve Survival için hazır örnekler), eski veriler nasıl taşınır, nasıl kontrol edilir ve hatalar ne demektir.

Oyunda kontrol: `/ibe network` tüm sunucuları gösterir, `/ibe doctor` hataları bulur. → [CONFIG](CONFIG.tr.md#basics)

---

<a id="currencies-and-maps"></a>
## 2. Para birimleri ve haritalar

<a id="currencies"></a>
### Para birimleri

`currencies/` içindeki her dosya bir para birimidir; dosya adı onun kimliğidir (`dollars`, `rubies`). Para birimi eklemek için bir dosyayı kopyalayın — bağış para birimi, jetonlar, mücevherler.

<details>
<summary><b>Örnek: currencies/rubies.yml</b></summary>

```yaml
name: "Ruby"
name-plural: "Rubies"
symbol: "R"
format: "{amount} {symbol}"
decimals: 0
per-world-group: false     # tüm sunucu için tek bakiye
starting-balance: 0
max-balance: -1            # -1 = sınırsız
pay: {enabled: true, tax-percent: 0, minimum: 1, cooldown-seconds: 5}
protected-from-wipes: true # wipe için --force gerekir
command: {name: rubies, aliases: [ruby]}
```
</details>

- Tam olarak bir para biriminde `primary: true` olur — Vault, mağazalar ve meslekler onu kullanır.
- `per-world-group: true` — her haritada ayrı bakiye; `false` — tüm sunucu için tek bakiye.
- Yöneticiler: `/rubies give|take|set <oyuncu> <miktar>` — her para biriminin kendi komutu olabilir. → [Tüm para birimi ayarları](CONFIG.tr.md#currency-files)

<a id="maps"></a>
### Haritalar

Dünyalar haritalarda gruplanır. Her haritanın kendi bakiyesi ve kendi adı vardır:

```yaml
world-groups:
  survival_group: [survival, survival_nether, survival_the_end]
  anarchy_group: [anarchy, anarchy_nether, anarchy_the_end]
group-names:
  survival_group: "Hayatta Kalma"
  anarchy_group:          # her dil için bir ad
    en: "Anarchy"
    tr: "Anarşi"
```

- Oyuncular `group-names` adlarını sohbette, menülerde, banknotlarda ve placeholder'larda görür. İstediğiniz zaman değiştirin.
- Listede olmayan dünyalar `default` haritasına aittir.
- Üzerinde para olan bir **grup kimliğini** (`survival_group`) **yeniden adlandırmayın** — para bu kimlik altında saklanır.

> [!IMPORTANT]
> **Para kendi haritasında kalır.** `/pay`, ödeme istekleri, banka ve ortak hesaplar aynı harita içinde çalışır; bir banknot yalnızca yazıldığı haritada bozdurulabilir. Anarşide kazanılan para hayatta kalmada harcanamaz.

<a id="several-anarchies"></a>
### Birden çok Anarşi: her birinde ayrı para veya ortak para

Büyük sunucular oyuncuları dağıtmak için Anarşi 1, 2 ve 3 açar. Kural basit: **`world-groups` içindeki bir satır, kendi parası olan bir haritadır.** Solda haritanın adı, köşeli parantezde dünyaları.

**Her Anarşide ayrı para: her biri kendi satırında**

```yaml
world-groups:
  anarchy1: [anarchy1, anarchy1_nether, anarchy1_the_end]
  anarchy2: [anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

**Tüm Anarşilerde ortak para: tüm dünyalar tek satırda**

```yaml
world-groups:
  anarchy: [anarchy1, anarchy1_nether, anarchy1_the_end, anarchy2, anarchy2_nether, anarchy2_the_end]
  survival: [survival, survival_nether, survival_the_end]
```

| | Ayrı satırlar | Tek satır |
|---|---|---|
| Oyuncunun parası | her birinde ayrı | ortak |
| Klan bankası, deposu ve evi | her birinde ayrı | ortak |
| Klan üssü | her birinde bir tane | hepsine bir tane |
| `clans/clans.yml` içinde baskın, savaş ve noktalar | `anarchy1`, `anarchy2`, `anarchy` kelimesinden tanınır | `anarchy` yeter |

Haritalar `anarchy`, `anarchy2`, `anarchy3` ise (ilki numarasız), bunları `clans/clans.yml` içine kendiniz yazın, çünkü tam ad önceliklidir:

```yaml
base:
  raid-maps: [anarchy, anarchy2, anarchy3]
wars:
  maps: [anarchy, anarchy2, anarchy3]
points:
  maps: [anarchy, anarchy2, anarchy3]
```

Sonra `/ibe reload`. Buna oyuncular gelmeden karar verin: ayrı haritalarda kazanılan para birleştirince toplanmaz, adı değişen harita boş bakiyeyle başlar. Klanlar için ayrı ayar yoktur: `world-groups` neyse o geçerlidir. `per-world-group: false` olan para birimleri (yakut) zaten tüm sunucuda ortaktır.

**Bir Anarşiden ötekine eşya (1.5.8).** Oyuncular bunu yakut karşılığında bir köylüde yapar: [Eşya taşıma](#item-transfer) · [Örnek: baştan sona 4 Anarşi](#item-transfer-example).

<a id="map-limits"></a>
### Hub ve kapalı haritalar: ne nerede çalışır

Bir haritada neyin çalışacağına iki tür ayar karar verir. İkisinde de harita grup (`survival_group`), kısa ad (`survival`) veya dünya adı olarak yazılabilir.

**1. `no-income-maps` — tüm eklenti için tek ayar** (`config.yml` başında, varsayılan `[hub]`). Bu haritalarda harita parası (dolar) hiçbir yolla kazanılamaz: `/sell` ve sell all, satış tabelaları, kendi haritası olmayan tüccarlar, moblar ve cevher, dolara çevirme, krediler, çek bozdurma, dolar promosyon kodları, banka ve vadeli mevduat. Yakutlar ve diğer ortak paralar sınırlanmaz.

**2. `disabled-maps` — her özelliğin kendi bölümünde.** Özelliğin kendisinin haritada açılıp açılmayacağına karar verir:

| Özellik | Ayar | Varsayılan | Listedeki bir haritada |
|---|---|---|---|
| Açık artırma | `auction.disabled-maps` | `[hub]` | açık artırma açılmaz, oyuncu sohbette harita düğmeleri alır; posta açılır, eşyalar kendi haritasında alınır |
| Görevler | `quests.disabled-maps` | `[hub]` | görevler sayılmaz; `/quests` harita düğmeleri sunar |
| Sezon kartı | `pass.disabled-maps` | `[hub]` | kendi kartı yok; harita düğmeleri (`mode: server` iken oyuncu paranın nereye gideceğini seçer) |
| Kumarhane | `casino.disabled-maps` | `[hub]` | bu haritanın parasıyla kimse oynayamaz |
| Kasalar | `cases.disabled-maps` | `[hub]` | kasalar bu harita için çalışmaz; haritayla konan kasa (`/ibcase create <id> <kasa> <harita>`) o haritaya öder |
| Bağış mağazası | `donation-shop.disabled-maps` | `[hub]` | kendi mağazası yoktur: oyuncu önce alınan şeyin geleceği haritayı seçer |
| Oyun süresi ödülü | `playtime-rewards.disabled-maps` | `[hub]` | oyun süresi sayılmaz |
| Ödül avı | `bounty.disabled-maps` | `[hub]` | ödül konamaz |
| Günlük ödül | `daily.disabled-maps` | `[]` | çalışır: hub'da oyuncu haritayı sohbet düğmeleriyle seçer; listedeki haritalar düğmelerde hiç çıkmaz |
| /sell | `sell.disabled-maps` | `[]` | hub'da satışı zaten `no-income-maps` kapatır |
| Moblar ve cevher | `earnings.disabled-maps` | `[survival]` | başka anlam: bu haritada moblar ve cevher hiç ödemez (bu geliri olmayan normal bir harita) |
| Gelir vergisi | `income-tax.disabled-maps` | `[]` | gelir vergisi yok |

**Neden iki ayar.** `no-income-maps` bir güvenlik ağıdır: ne olursa olsun hub'da dolar oluşmaz. `disabled-maps` kolaylık içindir ve her özellik için ayrı ayarlanır, çünkü haritalar farklıdır: Survival'da moblar hiç ödemeyebilir ama açık artırma açık kalır; bağış mağazası hub'da açık, kumarhane kapalı olabilir.

**Hub'ınızın veya lobinizin adı farklıysa** (örneğin `lobby`):

1. `no-income-maps: [lobby]` — orada para kazanılmaz.
2. Orada kapalı olması gereken her özellikte `disabled-maps` içindeki `hub`'ı `lobby` yapın: `auction`, `quests`, `pass`, `casino`, `cases`, `donation-shop`, `playtime-rewards`, `bounty`.
3. `/ibe reload`.

> [!IMPORTANT]
> Yalnızca 1. adımı yaparsanız açık artırma, görevler, kart ve kumarhane lobide yine açılır. Orada kimse para almaz ama oyuncular orada sayılmayan menüleri ve görevleri görür.

<a id="exchange"></a>
### Döviz

`/exchange rubies dollars 5` sizin kurlarınızla, yalnızca izin verilen yönlerde:

```yaml
exchange:
  fee-percent: 0
  rates:
    rubies-dollars: 100   # 1 yakut = 100 dolar, yalnızca bu yönde
```

Harita başı bir para birimi ile sunucu geneli bir para birimi arasında çift yönlü değişime izin vermeyin, yoksa para onun üzerinden haritalar arasında geçer.

<p align="center"><a href="images/screenshots/11-exchange.png"><img src="images/screenshots/11-exchange.png" width="420"></a><br><sub>/exchange — döviz kurları</sub></p>

<a id="map-transfer"></a>
### Haritalar arası para

Oyuncular **kendi** paralarını izin verilen rotalarla başka bir haritaya taşır. Ücret hazineye gider.

| Komut | Ne yapar |
|---|---|
| `/mapmoney` | rotaları gösterir |
| `/mapmoney survival 5000` | mevcut haritadan Hayatta Kalma'ya |
| `/mapmoney anarchy virus 5000` | herhangi bir haritadan |

```yaml
# plugins/IBEconomy/economy/map-transfer.yml
map-transfer:
  no-return: true     # Anarşi → Hayatta Kalma sonrası asla Hayatta Kalma → Anarşi
  once: false         # true = her rota yalnızca bir kez
  min: 100
  daily-limit: 0
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" = herhangi bir harita
```

Rota yoksa transfer de yok. → [Ayarlar](CONFIG.tr.md#seasons-maps-realty)

<a id="seasons"></a>
### Sezonlar ve şöhret salonu

Harita wipe'ı tek komuttur: `/ibe reset dollars anarchy 0` (tüm haritalar için `all`). Wipe'tan önce eklenti:

- **tüm** bakiyeleri `backups/` içine yedekler (`/ibe restore <dosya>` geri getirir);
- haritanın sıralamasını sezon olarak kaydeder — sezon 1, 2, 3...

Eski sıralamalar: `/halloffame anarchy`, `/halloffame anarchy 2`, `/baltop anarchy season 1`. Skor tablosunda: `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%`.

---

<a id="paying-and-trading"></a>
## 3. Ödeme ve takas

<a id="pay"></a>
### /pay, istekler ve kafa menüsü

- `/pay <oyuncu> <miktar> [para birimi]`; `/pay * <miktar>` — çevrimiçi herkese.
- `pay.confirm-above` (10 000) ve üzeri miktarlar onay menüsünde bir tıklama gerektirir.
- **Argümansız** `/pay` çevrimiçi oyuncuların kafalarını açar → miktar düğmeleri veya "Başka miktar" → onay. Bir düğme para birimini değiştirir.
- `/payrequest <oyuncu> <miktar>` — **Öde / Reddet** düğmeleriyle para iste. `/paytoggle` — gelen ödemeleri engelle.
- Girişte oyuncu, yokken ne kadar para geldiğini görür.
- Para birimi başına günlük `/pay` sınırı: `pay-limit` (varsayılan olarak açık).

<p align="center">
<a href="images/screenshots/15-pay-confirm.png"><img src="images/screenshots/15-pay-confirm.png" width="380"></a>
<a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" width="380"></a><br>
<sub>Büyük bir ödemenin onayı · /history</sub>
</p>

<a id="trade"></a>
### Güvenli /trade

1. `/trade <oyuncu>` **[Kabul] / [Reddet]** düğmeli bir istek gönderir (60 saniye).
2. Ortak pencerede herkesin kendi yarısı var: envanterdeki bir eşyaya tıklamak onu koyar, kendi yarınızda tıklamak geri alır. Para — `+miktar` düğmeleri veya özel miktar.
3. Kırmızı/yeşil yün sizin onayınızdır; her değişiklik ikisini de sıfırlar.
4. Takas yalnızca **ikisi de** onaylayınca olur. Pencereyi kapatmak, çıkmak veya sunucunun durması herkese kendi eşyasını geri verir.

Para takas anında yeniden kontrol edilir; `/pay` ile aynı korumalar geçerlidir. `trade.max-distance: 32` (`0` — aynı haritanın her yerinde).

`trade.same-map: true` — iki oyuncu da aynı haritada olmalıdır. Biri başka haritaya giderse takas iptal olur ve eşyalar kendi haritasında geri verilir.

<p align="center"><a href="images/gallery/1.1.2-trade.png"><img src="images/gallery/1.1.2-trade.png" width="620"></a><br><sub>Düğmeli istek, pencerenin iki yarısı, ikisi de onaylar</sub></p>

<a id="signs"></a>
### Mağaza tabelaları

EssentialsX'teki gibi yazılır:

```text
[Buy]      [Sell]     [Trade]        [SellAll]   <- satır 1
1          16         4                          <- miktar
diamond    wheat      hand                       <- eşya kimliği veya hand = eldeki eşya
100        5          B 100 : S 60               <- fiyat
```

| Tabela | Kim oluşturur | Ne yapar |
|---|---|---|
| `[Buy]` / `[Sell]` | yöneticiler (`ibeconomy.sign.create.buy` / `.sell`) | sunucudan al / sunucuya sat, sandıksız |
| `[Trade]` | oyuncular | sandık veya fıçı üzerinde mağaza: sağ tık alır, sol tık satar; sahip parayı alır veya öder |
| `[SellAll]` | yöneticiler (`ibeconomy.sign.create.sellall`) | tüm envanteri `shops/prices.yml` fiyatlarıyla satar; 2. satır boş = hepsi, ya da tek eşya. `/sell` kapalıyken bile çalışır |

- Fiyattan sonra para birimi gelebilir: `100 rubies`.
- Sahip stoğu tıklayarak görür ve tabelayı **Shift + sol tık** ile kaldırır.
- Tabelalar mumlanmıştır; başkaları mağaza sandığını açamaz, kıramaz, patlatamaz veya hunilerle boşaltamaz.

<p align="center"><a href="images/gallery/1.1.2-signs.png"><img src="images/gallery/1.1.2-signs.png" width="620"></a><br><sub>Sunucu [Buy] tabelası · sandık üzerinde oyuncu [Trade] mağazası</sub></p>

<a id="shared-accounts"></a>
### Ortak hesaplar ve klan bankaları

- `/account create <ad>`, `add <oyuncu>`, `deposit`, `withdraw` — sahibi ve üyeleri olan klan, şehir veya takım hesabı (sahip başına `shared-accounts.max-per-player` kadar).
- `/clanbank` — PlaceholderAPI ile **herhangi bir** klan eklentisi için klan veya şehir bankası. SimpleClans: `%simpleclans_clan_tag%` / `%simpleclans_is_leader%`; Towny: `%townyadvanced_town%` / `%townyadvanced_is_mayor%`. Yalnızca liderler çeker; isteğe bağlı düzenli klan vergisi.

<p align="center"><a href="images/screenshots/12-shared-accounts.png"><img src="images/screenshots/12-shared-accounts.png" width="420"></a><br><sub>/account — ortak hesaplar</sub></p>

---

<a id="bank-and-money-tools"></a>
## 4. Banka ve para araçları

<a id="windows"></a>
### Komut yerine pencereler (1.5.7)

Eskiden bazı komutlar sohbette yanıt verirdi: "şimdi şu komutu yaz". Artık ek yazılmadan girilen komut bir pencere açar ve her şey tıklamayla seçilir. Komutlar duruyor: yazmayı seven eskisi gibi yazar.

| Komut | Pencerede | Aynısı sohbette |
|---|---|---|
| `/termdeposit` | süreler ve mevduatların, miktar, erken alma | `/termdeposit open week 5000` · `/termdeposit list` |
| `/exchange` | para birimlerini ve miktarı seç, ne alacağını gör | `/exchange rubies dollars 5` |
| `/loan` | kredi al, geri öde | `/loan take 1000` · `/loan repay all` |
| `/lend` | oyuncuya borç ver, kabul et, geri öde | `/lend Steve 1000 10 7` · `/lend repay` |
| `/lottery` | ödül, 1, 5 veya 10 bilet al | `/lottery buy 5` · `/lottery info` |
| `/insurance` | her gün sayısının fiyatı | `/insurance buy 7` |
| `/account` | hesaplar, üyeler, para koy, para çek | `/account create fam` · `/account deposit fam 100` |
| `/goal` | katkı yap; yönetici burada hedef oluşturur, sıfırlar ve siler | `/goal give goal1 500` · `/goal create arena 50000 Arena` |
| `/bounty` | "Ödül koy" düğmesi: kafa → miktar | `/bounty set Steve 500` |
| `/referral` | seni kimin çağırdığını seç, ödüllerini gör | `/referral Steve` |
| `/mapmoney` | nereden, nereye ve ne kadar ulaşır | `/mapmoney virus old 500` |
| `/halloffame` · `/toprewards` | geçmiş sezonlar; ödüller ve kalan süre | `/halloffame survival 2` |
| `/coins` · `/withdraw` | parayı madeni paraya ya da kâğıt çeke çevir ve geri | `/coins withdraw 500` · `/withdraw 500` |
| `/payrequest` · `/trade` | oyuncu kafasına tıklanarak seçilir | `/payrequest Steve 100` · `/trade Steve` |
| `/privat` | korumaların: eve git, arkadaşlar, blok al | `/privat add Steve` · `/privat help` |
| `/topkills` · `/toponline` | dönem ve haritalı sıralama | `/topkills week server` |
| `/treasury` · `/eco` | yöneticiler: hazineden öde, oyuncular ve bakiyeleri | `/treasury give Steve 500` · `/eco give Steve 500` |
| `/promo` | kodu sohbette sorar | `/promo NEWYEAR` |

<p align="center"><a href="images/gallery/1.5.7-windows.png"><img src="images/gallery/1.5.7-windows.png" alt="Pencereler: sunucu hedefleri, arkadaş davet etme, haritalar arası para, hazine, korumalarım" width="700"></a><br><sub>Pencereler: sunucu hedefleri, arkadaş davet etme, haritalar arası para, hazine, korumalarım</sub></p>

**Miktar nasıl seçilir.** Hazır miktarlar var: en azı, dörtte biri, yarısı ve hepsi. Başkası için "Kendi miktarım", sayıyı sohbete yaz. `-` iptal eder. Oyuncu çevrimdışı ve listede yoksa: "Adı yaz".

- **Harita** yine sohbetteki düğmelerle seçilir, `/daily` ve hub'daki `/exchange` gibi: orada daha hızlı.
- **Menülerin için düğmeler.** `/ibe editor` → "Menüler" → bir düğme → "Her tıklama": yeniler `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade` ve `privats` (korumalarım).
- **Korumadaki arkadaşlar** da tıklamayla eklenir: `/privat` → korumaya sağ tık ya da korumanın kendi menüsünde "Üyeler".
- **Pencere istemiyor musun?** `interface/menu.yml` içinde `menu.windows: false`, sonra `/ibe reload`: yanıtlar yine sohbete gelir.

<a id="bank-or-deposit"></a>
### Banka mı, vadeli mevduat mı?

| | Banka `/bank` | Vadeli mevduat `/termdeposit` |
|---|---|---|
| Ne için | saklamak: ölünce kaybolmaz | daha çok kazanmak |
| Geri almak | istediğin an | sürenin sonunda; erken olur ama fazlası olmaz |
| Faiz | az, her saat, oyuncu oyundayken ve AFK değilken | çok, bir kez, sonunda: haftada +%3, ayda +%15 |
| Ne kadar sığar | banka seviyesine göre: 10.000 · 50.000 · 250.000 | hafta: 100.000'e, ay: 500.000'e kadar; aynı anda üç mevduat |

Banka penceresi faizi ve sonraki ödemeyi gösterir. **Dolu banka hiçbir şey kazandırmaz**: faize yer yoktur, yükselt ya da biraz para çek. Sağ alttaki saat mevduata götürür.

<a id="bank"></a>
### Faizli banka

`/bank` — cüzdandan ayrı birikim. Mağazalar ve `/pay` onu harcayamaz.

- Her `interest-interval-minutes` dakikada faiz: birikim × `interest-percent`, ama `max-interest` değerinden fazla değil.
- AFK oyuncular hiçbir şey almaz, bu yüzden AFK çiftlikleri işe yaramaz. Varsayılanlarla 3. seviye saatte en fazla 400 öder.
- `/bank upgrade` bir sonraki seviyeyi satın alır (daha fazla kapasite ve faiz).

```yaml
# plugins/IBEconomy/economy/bank.yml
bank:
  levels:
    1: {capacity: 10000, interest-percent: 0.2, max-interest: 20, upgrade-cost: 0}
    2: {capacity: 50000, interest-percent: 0.3, max-interest: 150, upgrade-cost: 5000}
    3: {capacity: 250000, interest-percent: 0.4, max-interest: 400, upgrade-cost: 25000}
```

<p align="center"><a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" width="420"></a><br><sub>/bank — banka menüsü</sub></p>

<a id="banknotes"></a>
### Banknotlar ve madeni paralar

| | Banknot `/withdraw` | Madeni para `/coins` |
|---|---|---|
| Nedir | sabit tutarlı bir kâğıt eşya | yığılabilir altın eşyalar halinde para |
| Bozdurma | sağ tık | `/coins deposit [hand\|all]` veya sağ tık |
| Kopyalamaya karşı | her banknot bir kez çalışır | sunucu verilen paraları sayar ve fazlasını asla kabul etmez |
| Varsayılan | açık | kapalı |

- **Kişiye özel banknot:** `/withdraw <miktar> [para birimi] <oyuncu>` — yalnızca o oyuncu bozdurabilir.
- İkisi de yalnızca oluşturuldukları haritada bozdurulur.

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>Vadeli mevduat: ne kadar ve ne zaman döner · kişiye özel banknot</sub></p>

<a id="loans"></a>
### Krediler ve mevduatlar

**Sunucu kredisi** — `/loan take <miktar>`, `/loan repay [miktar|all]`. Borç = miktar + `interest-percent`. Gecikirse: bir ceza, `/pay` ve banknotlar engellenir, borç cüzdandan kendiliğinden çekilir. Yüksek banka seviyeleri daha büyük krediye izin verir; `from-treasury: true` hazinenin parasını verir.

**Vadeli mevduat** — `/termdeposit open week 5000`: para birkaç gün kilitlenir ve faiziyle geri gelir. Erken `close <id>` — faizsiz.

**Oyuncular arası kredi** — `/lend Steve 1000 10 7` Steve'e 7 gün için %10 faizle 1000 önerir (1100 geri öder).

1. Steve 2 dakika içinde **[Kabul] / [Reddet]** veya `/lend accept|deny` ile yanıt verir.
2. `/lend` iki yöndeki borçları **[Geri öde]** düğmesiyle listeler; `/lend repay <numara> [miktar]` parça parça öder.
3. Vade sonrası borç kendiliğinden çekilir; o zamana kadar borçlu para gönderemez.

<a id="insurance"></a>
### Sigorta

`/insurance buy 7` — sigortalıyken ölmek para kaybettirmez (bkz. [Ölümde kayıp](#death-loss)) veya `cover-percent` ile daha az kaybettirir. Prim hazineye gider.

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance · oyuncular arası /lend</sub></p>

→ [Ayarlar: krediler, mevduatlar, sigorta](CONFIG.tr.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Para kazanmak

**Hub'da dolar kazanılmaz.** `config.yml` içindeki `no-income-maps: [hub]` — bu haritalarda harita parası kazanılamaz: `/sell` ve sell all, satış tabelaları, kendi haritası olmayan tüccarlar, moblar ve cevher, dolara çevirme, krediler, çek bozdurma, dolar promosyon kodları, banka ve vadeli mevduat. Yakutlar (ortak para) sınırlanmaz. `[]` — sınır yok. Hub'da `/exchange` sohbette harita düğmeleri sunar (`exchange.credit-maps`). → [Hub ve kapalı haritalar](#map-limits)

<a id="playtime-reward"></a>
### Oyun süresi ödülü

Her `interval-minutes` dakikalık **aktif** oyunda oyuncu para alır. `afk-minutes` süresinden uzun hareketsizlik sayılmaz.

```yaml
# plugins/IBEconomy/game/playtime-rewards.yml
playtime-rewards:
  interval-minutes: 30
  disabled-maps: [hub]
  mode: best                 # best = yalnızca en büyük ödül; all = uyan hepsi
  rewards:
    default: {permission: "", amount: 50}
    vip: {permission: "ibeconomy.reward.vip", amount: 100, maps: [survival]}
```

Her ödül: yetki (boş — herkes), para birimi, miktar, konsol komutları (`%player%`) ve haritalar.

<a id="daily-reward"></a>
### Günlük ödül

`/daily` — seri bonuslu bir ödül (art arda her gün için +50, 7 güne kadar) ve yetkiye göre çarpanlar (`ibeconomy.daily.vip: 1.5`).

- Harita başı para biriminde ödül, oyuncunun bulunduğu haritaya gider.
- **Hub'da** harcanacak bir şey yok, bu yüzden `/daily` her harita için bir düğme gösterir ve oyuncu seçer. `/daily <harita>` doğrudan oraya gönderir.
- `reward-maps` haritaları sınırlar; `choose-map: false` bunun yerine "burada kullanılamaz" der.

**Seri bonusları (1.4.5).** `daily.milestones` — serinin N. gününde normal ödülün üstüne ek ödüller: varsayılan 7 gün — 1000, 14 gün — 3000, 30 gün — 50 yakut ve duyuru. Her gün: `amount`, `currency` (boş — /daily parası), `commands` (`%player%`, `%streak%`), `broadcast: true`. `reset-after-hours`tan fazla kaçırırsan seri 1'den başlar ve bonuslar yeniden kazanılabilir. Yer tutucu `%ibeco_daily_next_milestone%` — sonraki bonusun günü.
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
<sub>Hub'da /daily haritayı sorar · piyango, günlük ödül ve /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Moblar ve maden için para

Varsayılan olarak açık. Her mob ve her maden için para, dakikada bir tek geçmiş satırı olarak ödenir; aksiyon çubuğu `+miktar` gösterir.

- **Asla ödemez:** yaratıcı mod, spawner/yumurta/üreme mobları, golemler, bölünen slime'lar, oyuncunun koyduğu maden, ipeksi dokunuş.
- 10 dakikada `chunk-kill-limit: 30` — mob çiftlikleri ve AFK kasma ödeme almayı bırakır.
- `hourly-cap: 2000`, `ores-only-in-mines`, ödeme yapılan haritalar, VIP bonusu (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Yenilenen madenler

Kendi kendine madenle dolan bir kutu, örneğin anarşi hub'ında. Yalnızca yöneticiler (`ibeconomy.mine.admin`).

**Fareyle daha kolay (1.5.6):** `/ibe editor`, korumalı hub içinde de. [Adım adım](#editor-mines)

**1. Alanı seçin** — istediğiniz yolla:

| Yol | Nasıl |
|---|---|
| `/ibmine wand` | eklentinin [altın baltası](#golden-axe): sol tık — köşe 1, sağ tık — köşe 2 |
| WorldEdit `//wand` | seçimi kendiliğinden alınır |
| `/ibmine pos1` / `pos2` | baktığınız blok |

**2. Madeni oluşturun** (`create` sonrası ilk kelime adıdır):

```text
/ibmine create hub                      # mines.default-blocks standart karışımı
/ibmine create iron iron_ore            # yalnızca demir
/ibmine create ores iron_ore gold_ore   # yarı yarıya
/ibmine create mix stone:70 iron_ore:30 # özel oranlar
/ibmine create rubies modid:ruby_ore    # mod madenleri de çalışır
/ibmine create hub copy                 # kopya modu — elle inşa edilmiş maden
```

**3. Yenilenmeyi ayarlayın:**

```text
/ibmine interval hub 15        # her 15 dakikada (0 = zamanlayıcı yok)
/ibmine percent hub 70         # veya %70'i kazıldığında
/ibmine set hub diamond_ore 10 / unset hub coal_ore
/ibmine reset hub | info hub | list | delete hub
```

> [!TIP]
> **Kopya modu** — madeni elle inşa edin (herhangi bir blok, modlar da), seçin ve `/ibmine create hub copy` çalıştırın. Her yenileme aynı görüntüyü geri getirir. Tasarımı mı değiştirdiniz? Yeniden inşa edip `/ibmine copy hub`. Kopya madendeki hava hava olarak kalır ve blok sayılmaz.

- Maden oluşturulur oluşturulmaz dolar; içerideki oyuncular her yenilemeden önce yukarı çıkarılır.
- **Otomatik toplama:** düşenler doğrudan bloğu kıran oyuncunun envanterine gider — yakındaki kimse alamaz; sığmayan yalnızca onun için yerde kalır.
- Placeholder'lar: `%ibeco_mine_hub_reset%`, `%ibeco_mine_hub_left%`.
- Madenin yanına bir `[SellAll]` [tabelası](#signs) koyun — tek tık madeni satar.

<p align="center">
<a href="images/screenshots/43-mine-mixed.png"><img src="images/screenshots/43-mine-mixed.png" width="380"></a>
<a href="images/screenshots/44-mine-diamond-blocks.png"><img src="images/screenshots/44-mine-diamond-blocks.png" width="380"></a><br>
<sub>Karışık maden · tek bloklu maden</sub>
</p>

→ [Ayarlar: kazançlar ve madenler](CONFIG.tr.md#earnings-and-mines)

<a id="sell"></a>
### /sell ve /worth

`/sell hand|all|<eşya>`, `/worth [eşya]` — eşyaları sunucuya sat. Varsayılan olarak açık.

- Fiyatlar `shops/prices.yml` içinde: genel fiyatlar ve her haritanın kendi fiyatları (`0` — bu haritada alınmaz).
- **1.4.8: tüm Minecraft eşyalarına fiyat.** `shops/prices.yml` içinde yaklaşık 1200 eşya var: kalaslar, bloklar, yiyecek, aletler, mobilya. Fiyatlar hammaddeden hesaplanır (kütük 0.5, demir 4, altın 5, elmas 50): üretilen eşya malzemelerinin %90'ı eder, yani üretip daha pahalıya satmak olmaz. Çiftliklerin kolay ürettikleri (taş, bambu, ip, kemik, inci) çok az kazandırır. Komut blokları, çağırma yumurtaları, iksirler, büyülü kitaplar ve shulker kutuları alınmaz. Güncellemede eski `shops/prices.yml` bu listeyle kendiliğinden (bir kez) değiştirilir; eski dosya `prices.yml.before-1.4.8` olarak saklanır.
- **Yıpranmış eşyalar** (1.4.8, `sell.damaged-items`): `scaled` — fiyat × kalan dayanıklılık, `full` — yeni gibi, `none` — alınmaz. İçinde eşya olan shulker veya kese alınmaz.
- İsimli veya büyülü eşyalar alınmaz; `daily-limit` günlük parayı sınırlar.
- **Dalgalı fiyatlar** (varsayılan olarak kapalı): her `step` satılan eşya fiyatı `drop-percent` düşürür, asla `min-percent` altına inmez; fiyatlar her saat toparlanır.
- **Her haritanın kendi değişken fiyatı var** (1.4.0, `floating.per-map: true`): Anarşi'de satılan buğday yalnızca Anarşi'de ucuzlar. Bir [ekonomi etkinliği](#economy-events) `/sell` fiyatlarını artırabilir (`sell-multiplier`).

<a id="referrals"></a>
### Davetler ve promosyon kodları

- **Davetler:** yeni bir oyuncu ilk saatinde `/referral <davet_eden>` yazar. 2 saat oyundan sonra ikisi de ödül alır ve komutlarınız çalışır. Aynı IP'deki hesaplar birbirini davet edemez.
- **Promosyon kodları** (varsayılan olarak açık, siz eklemeden kod yok): `/promo START2027` — miktar, kullanım sayısı, oyuncu başı, son tarih, yetki, komutlar. → [Ayarlar](CONFIG.tr.md#more-features)

<a id="top-rewards"></a>
### Haftalık ve aylık sıralama ödülleri

> [!TIP]
> **Fareyle daha kolay (1.5.7):** `/ibe editor` → "Görevler, işler, ödüller" → Sıralama ödülleri. [Adım adım](#editor-rewards).

Her 7 günde bir haritada en çok **kazanan** üç oyuncu 5000 / 3000 / 1000 alır; her 30 günde 15000 / 9000 / 3000. Her haritada ayrı.

- **Kazanç** = satışlar, moblar ve maden, günlük ödül, ödüller, piyango, kafa ödülleri, faiz, davetler. Oyuncu ödemeleri sayılmaz, sıra satın alınamaz. `by: balance` bunun yerine dönem sonundaki paraya göre sıralar.
- Ödüller **hazineden** gelir — yetmezse ödül küçülür. Doldurmak için: `/treasury add 20000 dollars anarchy`.
- Daha fazla sıra: `rewards: [10000, 5000, 3000, 1000, 500]`; günlük ödül: `day: {days: 1, rewards: [500]}`; sıra başına komutlar rütbe veya eşya verir.
- `/toprewards` — dönemler, ödüller ve kalan süre; `/toprewards payout week` hemen öder (yönetici). Placeholder `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Örnek: top-rewards</b></summary>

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
      commands:            # her sıra için bir liste: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Blokla koruma

> **WorldGuard 7** gerektirir. Komutlar: `/privat`, `/phome`.

Oyuncu bir koruma bloğu koyar — etrafında sahibi oyuncu olan bir WorldGuard bölgesi oluşur (öncelik 10). `private-blocks.maps` içindeki her haritanın kendi ayarları ve dünyaları vardır; başka yerde blok sıradan bir bloktur.

<p align="center"><a href="images/gallery/1.5.2-privates.png"><img src="images/gallery/1.5.2-privates.png" width="640"></a><br><sub>Her türden korumalar: sahip, boyut, kalplerle dayanıklılık, baskın karşıtı durum, numara</sub></p>

### Anarşi ve hayatta kalma

| | Anarşi | Hayatta Kalma |
|---|---|---|
| Boyut | küp: 5×5×5 ... 71×71×71 | dünyanın tüm yüksekliği |
| Patlamalar | TNT içerideki blokları kırar (baskınlar) | içeride hiçbir şey kırılmaz |
| Dayanıklılık | kalpler, yakındaki her patlama 1 götürür | yok — korumalar kalıcıdır |
| Baskın uyarısı, kalkan, gizli koruma | açık | kapalı |
| WorldGuard bayrakları | `pvp: allow` | `pvp, tnt, creeper-explosion, other-explosion, ghast-fireball, wither-damage: deny` |

Her ek özellik (`shield`, `hide`, `effects`, dayanıklılık) harita başına açılıp kapanır.

### Boyut ve yükseklik

Blok merkezdir. `size` genişlik ve uzunluktur: blok artı her yöne `(size − 1) / 2` blok. `height` yukarı ve aşağı aynı şekilde çalışır:

| Tür | `size` | `height` | Aşağı + blok + yukarı | Bölge |
|---|---|---|---|---|
| demir | 5 | 2 | 2 + 1 + 2 | 5×5×5 |
| altın | 7 | 3 | 3 + 1 + 3 | 7×7×7 |
| elmas | 11 | 5 | 5 + 1 + 5 | 11×11×11 |
| zümrüt | 15 | 7 | 7 + 1 + 7 | 15×15×15 |
| netherit | 71 | 35 | 35 + 1 + 35 | 71×71×71 |

**Neler satılır.** Yeni bir sunucuda (1.5.7) `/privat shop` içinde demir 500, altın 1500, elmas 5000, zümrüt 15000'dir (haritanın parasıyla); üretilen ve kazılan bloklar da çalışır. **Güncellenen sunucu kendi fiyatlarını korur**: orada bu blokların fiyatı 0'dır, siz fiyat koyana kadar düzenleyicide gri durur — [fareyle](#editor-shops). Netherit (71×71) yalnızca `/privat shop` içinde 20 yakuta alınır; üretilen blok normaldir. Haritalar `/ibe editor` → Özellikler → Özel alanlar: Anarchy / Survival ile açılıp kapanır. Dünya adları `worlds` içindedir.

`height: 0` — ana kayadan gökyüzüne (hayatta kalma). Kendi boyut ve fiyatlarıyla kendi blok türlerinizi ekleyin. Yeni bir boyut yeni korumalara uygulanır.

### Koyma ve oynama

- **Eğilerek** — sıradan bir blok koyar. Kendi korumanızın içinde blok her zaman sıradandır (inşa için). `/privat toggle` — korumalar sizin için kapalı.
- Bir koruma asla başka korumalarla veya öncelik 10+ bölgelerle çakışmaz (spawn ve hub'a 10 veya daha fazla verin). Daha düşük öncelikli alanlara sığar.
- **Bloğa tıklama** — koruma menüsü (Bedrock'ta formlar).
- **Giriş ve çıkış mesajı** kendi korumalarınız için — sohbette veya aksiyon çubuğunda.

### Dayanıklılık ve baskınlar (anarşi)

- Bloğa `damage-radius` (4) mesafede `damaged-by` listesinden bir patlama 1 götürür. Sıfırda blok kaybolur (düşmez) ve bölge silinir.
- Bloğun kendisi asla patlamayla, pistonlarla, wither'larla veya enderman'larla kırılmaz.
- Bir isabet 2 dakikalık **baskın** başlatır: sahip ve üyeler başlık, ses ve koordinatlı mesaj alır; bitene kadar kaldırma, onarma veya kalkan yok.
- `/privat repair` ve `/privat upgrade` — para karşılığı, hazineye.

### Kalkan, gizli korumalar, efektler

| Komut | Ne verir |
|---|---|
| `/privat shield 6` | baskın kalkanı: 6 saat boyunca patlamalar etkisiz (ücretli, kalkanlar arası bekleme) |
| `/privat hide` | gizli koruma: hologramı ve bilgileri yalnızca üyeler görür (yakut karşılığı) |
| `/privat holo off` · `on` | Bloğunuzun üstündeki yazıyı kaldır veya geri getir. `/privat holo` — satırları seçme penceresi (sahip, boyut, kalpler...) |
| `/privat effects` | görünmezlik, direnç (yakut), acele, hız, yenilenme, gece görüşü (para) — korumanın içinde 1 saat |
| `/privat add\|remove <oyuncu>` | üyeler |
| `/phome [n]` · `/privat sethome` | kendi korumanıza ışınlanma (5 sn kıpırdamadan). Koruma bloğunun yanına, yer altında bile aynı odaya (1.5.7). `/privat sethome` — kendi noktan |
| `/privat shop` | koruma blokları satın al, örn. anarşi hub'ında. Hub'dan: harita seçin, blok o haritadaki `/ibmail` içinde bekler |
| `/privat give <oyuncu> <tür>` | yönetici: koruma blokları ver |

<p align="center"><a href="images/gallery/1.5.2-privat-menus.png"><img src="images/gallery/1.5.2-privat-menus.png" width="640"></a><br><sub>Koruma mağazası · koruma menüsü · yazı satırları · klana aç · baskın kalkanı</sub></p>

> **Fareyle daha kolay (1.5.7):** `/ibe editor` → "Menüler" → "Koruma bloğu mağazası". [Adım adım](#editor-shops).

### Hologram satırları

Harita başına `hologram.lines`: `type, owner, size, durability, shield, id`. Dayanıklılık ve kalkan yalnızca haritada varsa görünür. `lines` yoksa — otomatik.

<a id="privat-cleanup"></a>
### Aktif olmayan oyuncuların arazilerini temizleme (1.4.4)

Harita büyük ve çoktan ayrılmış oyuncuların arazileri yer kaplıyor. Yöneticinin blokları araması gerekmez — tek komut hepsini bulur.

```text
/privat cleanup                 # 180+ gündür (yarım yıl) girmeyenlerin arazileri — yalnızca liste
/privat cleanup 90              # 90+ gündür girmeyenler — liste
/privat cleanup 365 survival    # bir yıldan fazladır girmeyenler, yalnızca Survival — liste
/privat cleanup 180 confirm     # gerçekten sil
```

- **Önce liste, sonra silme.** `confirm` olmadan hiçbir şey silinmez: kaç arazi bulunduğu, kimin olduğu, nerede olduğu (dünya ve koordinat) ve sahibinin kaç gündür girmediği görünür. Silmek için listenin sonundaki komuta tıklayın.
- **Ne silinir:** arazi bloğu, WorldGuard bölgesi ve kaydı — yüklenmemiş chunk'larda bile. Çevrimiçi oyunculara ve sunucunun hiç görmediği oyunculara dokunulmaz.
- **Rapor:** silinen her arazi `plugins/IBEconomy/cleanup/privates.log` dosyasına yazılır.
- **Otomatik temizlik** — varsayılan olarak kapalı. `private-blocks.cleanup.auto: true` — günde bir kez `auto-days` gündür (365 = bir yıl) girmeyenlerin arazileri kendiliğinden silinir.
- Yetki: `ibeconomy.privat.admin`.

```yaml
# plugins/IBEconomy/land/private-blocks.yml
private-blocks:
  cleanup:
    command-days: 180    # gün yazılmazsa /privat cleanup = 180
    auto: false          # true — günde bir otomatik temizlik
    auto-days: 365       # otomatik: bir yıldır girmeyenlerin arazileri
```

→ [Tüm koruma ayarları](CONFIG.tr.md#block-privates)

---

<a id="region-shop"></a>
## 7. Bölge mağazası

> **WorldGuard 7** gerektirir (seçim için WorldEdit).

**Fareyle daha kolay (1.5.6):** evi [eklentinin altın baltasıyla](#golden-axe) işaretle ve fiyatı düzenleyicide seç, WorldGuard komutu gerekmez. [Adım adım](#editor-realty)

Hazır bölgeleri (evleri) kendi haritalarının parasıyla satın veya kiralayın:

```text
//wand                                    (evi seçin)
/rg define house1
/realty add house1 sale 50000             # kalıcı satış
/realty add house2 rent 5000 7            # kira: 7 gün için 5000
/realty add house3 sale 300 rubies        # başka para birimi
```

| Kim | Komutlar |
|---|---|
| Oyuncular | `/realty` — menü (yeşil — satılık, sarı — kiralık, açık yeşil — sizin); `/realty list`; `buy\|rent\|extend <bölge>`; `my`, `info`, `tp`, `sell` |
| Yöneticiler | `/realty free <bölge>` — tahliye; `/realty remove <bölge>` — piyasadan çek |

- Alıcı WorldGuard'da tek sahip olur; normal WG koruması geçerlidir.
- Kira kendiliğinden biter; `warn-hours` önce hatırlatma gelir. Satış ve kira paraları hazineye gider.

<p align="center">
<a href="images/screenshots/41-realty-menu.png"><img src="images/screenshots/41-realty-menu.png" width="380"></a>
<a href="images/screenshots/40-realty-list-info.png"><img src="images/screenshots/40-realty-list-info.png" width="380"></a><br>
<sub>/realty menüsü · /realty list ve info</sub>
</p>


<a id="realty-cleanup"></a>
### Aktif olmayan sahiplerin evleri (1.4.4)

Satın alınan ev sahibinindir, sonsuza kadar. Ama sahibi yarım yıl veya daha uzun süredir girmiyorsa yönetici evi geri alıp yeniden satışa çıkarabilir — sahibine fiyatın bir kısmı geri verilir.

```text
/realty cleanup                 # 180+ gündür girmeyen sahiplerin satın aldığı evler — yalnızca liste
/realty cleanup 365             # bir yıldan fazladır girmeyenler — liste
/realty cleanup 200 virus       # 200+ gün, yalnızca Virus — liste
/realty cleanup 180 confirm     # gerçekten geri al
/realty cleanup 90              # reddedilir: en az min-days (180)
```

- **Yarım yıldan az olmaz.** Komut `min-days` (180) günden azını kabul etmez.
- **Önce liste, sonra geri alma.** `confirm` olmadan bölge, sahip, kaç gündür girmediği ve iade görünür.
- **Ne olur:** ev kendi fiyatıyla yeniden satışa çıkar, sahibi WorldGuard bölgesinin sahibi olmaktan çıkar ve **fiyatın `refund-percent` %'si (varsayılan 75)** evin haritasındaki bakiyesine gelir. `refund-percent: 50`, `40`, `0` — herhangi bir sayı.
- **Kiralık evlere dokunulmaz** — kira kendiliğinden biter.
- **Rapor:** `plugins/IBEconomy/cleanup/realty.log`.
- **Otomatik temizlik** — varsayılan olarak kapalı. `realty.cleanup.auto: true` — günde bir kez `auto-days` gündür (365 = bir yıl) girmeyen sahiplerin evleri geri alınır.
- Yetki: `ibeconomy.realty.admin`.

```yaml
# plugins/IBEconomy/land/realty.yml
realty:
  cleanup:
    command-days: 180    # gün yazılmazsa /realty cleanup = 180
    min-days: 180        # daha azı olmaz
    refund-percent: 75   # fiyatın yüzde kaçı sahibine döner (0 — hiç)
    auto: false          # true — günde bir otomatik temizlik
    auto-days: 365       # otomatik: bir yıldır girmeyen sahiplerin evleri
```

---

<a id="treasury-and-taxes"></a>
## 8. Hazine ve vergiler

<a id="treasury"></a>
### Hazine

Vergiler, ücretler ve kayıplar kaybolmak yerine hazinede toplanır. Ödüller ve krediler ondan ödenebilir.

| Komut | Ne yapar |
|---|---|
| `/treasury` | her haritadaki hazine parası |
| `/treasury give <oyuncu> <miktar>` | ödül öde (yönetici) |
| `/treasury take <miktar>` | para çek (yönetici) |
| `/treasury add <miktar> [para birimi] [harita]` | para koy (yönetici) |

`collect.<kaynak>: false` — o para basitçe ekonomiden çıkar. → [Ayarlar](CONFIG.tr.md#treasury-and-taxes)

<a id="taxes"></a>
### Vergiler

| Vergi | Nasıl çalışır | Varsayılan |
|---|---|---|
| **Gelir vergisi** | seçili kazançların yüzdesi (moblar, maden, satışlar...) | kapalı |
| **Servet vergisi** | eşiğin üzerindeki kısmın yüzdesi (%0.5 ile 1 000 000 → 3 000 000 bakiye 10 000 öder) | kapalı |
| **Hareketsizlik vergisi** | 60 gündür girmeyen günde %5 kaybeder, asla 1000 altına inmez | kapalı |
| **Transfer vergisi** | para birimi başına, `pay.tax-percent` | %0 |

Vergisiz: `ibeconomy.tax.exempt`.

<a id="death-loss"></a>
### Ölümde para kaybı

Varsayılan olarak kapalı, yalnızca belirtilen haritalarda (anarşi!). Oyuncu cüzdanının `percent` kadarını kaybeder: **katile**, yere **banknot** olarak, **hazineye** veya hiçbir yere. Kaybetmeyenler: `ibeconomy.deathloss.exempt` ve sigortalılar.

---

<a id="games-and-community"></a>
## 9. Oyunlar ve topluluk

<a id="bounties"></a>
### Kafa ödülleri

`/bounty set <oyuncu> <miktar>` — hedefi öldüren ödülü alır. Bir ücret hazineye gider; alınmayan ödüller 7 gün sonra koyanlara döner. `/bounty list` — bir menü.

<a id="lottery"></a>
### Piyango ve yazı tura

- **Piyango** — `/lottery buy [adet]`, her 24 saatte bir çekiliş, harita başına bir havuz, bir kısmı hazineye. 2'den az oyuncu — havuz devreder.
- **Yazı tura** — 1.3.3 ile [kumarhaneye](#casino) taşındı: bahis panosu, meydan okumalar, ayrıca jackpot, crash, rulet ve daha fazlası.

<a id="server-goals"></a>
### Sunucu hedefleri

Oyuncular birlikte katkıda bulunur: `/goal` ilerleme çubuklarını gösterir, `/goal give fountain 500` katkı yapar. Hedefe ulaşılınca herkes mesaj alır ve komutlarınız çalışır.

```text
/goal create fountain 100000 &bSpawn'da çeşme
/goal addcmd fountain broadcast Çeşme inşa edildi! Teşekkürler!
/goal reset fountain | clearcmd fountain | delete fountain
```

---

<a id="shops-and-donations"></a>
## 10. Mağazalar ve bağışlar

<a id="donation-shop"></a>
### Bağış mağazası

> **Fareyle daha kolay (1.5.7):** `/ibe editor` → "Menüler" → "Bağış mağazası". [Adım adım](#editor-shops).

`/donateshop` — `shops/shop.yml` dosyasından bir menü. Her ürün: slot, simge, ad, açıklama (`%price%`), fiyat, para birimi, konsol komutları (`%player%`, `%uuid%`), yetki ve `once` (oyuncu başına bir satın alma). Oyuncunun dilinde yazılar: `{t:anahtar}` — `lang/*.yml` içinden bir satır, `{key:<şablon>}` — o kasanın anahtarının adı. Mağazadaki kasa anahtarları eşyadır (`... 1 item`).

**Her haritaya kendi mağazası (1.3.4).** `shops/shop.yml` içindeki `shops:` her haritanın mağazasını tutar: `shops.default` — kendi bölümü olmayan her harita için anahtarlar ve kitler, başlıkta harita adı; kendi haritan için `shops.virus:` vb. ekle. Para mağazanın haritasından alınır. `/donateshop virus`, `shop:virus` düğmesi veya `/ibholo create shop virus` Virus mağazasını her yerden açar; hub'dan başka harita için alınan ürün oyuncu o haritaya girene kadar bekler (`delivery: map`, rütbeler — `delivery: now`). `donation-shop.disabled-maps: [hub]` — orada `shops.default` açılmaz. Eski bir `shops/shop.yml` (yalnızca `items`) açılışta kendiliğinden dönüştürülür: ürünlerin `shops.default` içine gider, hub mağazası eklenir, eski dosya `shop-old.yml` olarak saklanır.

**Kendi mağazaların, rütbeye özel ürünler ve indirimler (1.3.5).** Harita mağazalarının yanında `shops:` her isimde mağaza alabilir: `map: anarchy` ile `shops.vip:` Anarchy'de ikinci bir mağazadır (`map:` yoksa — oyuncunun bulunduğu harita). `/donateshop vip`, `shop:vip` düğmesi veya NPC'si (`/ibtrader set <id> action shop:vip`, Citizens'tan `ibe open %player% shop:vip`) ya da `/ibholo create shop vip` hologramıyla açılır. Tab yalnızca oyuncunun açabileceği mağazaları önerir.
- Mağazada `permission` / `permission-name` — kimin açabileceği; diğerleri «Bu mağaza yalnızca VIP için» görür.
- Üründe `permission` / `permission-name` — ürün görünür, açıklamasında «🔒 Yalnızca Legend için» yazar, satın alınamaz. Mağazada `hide-locked: true` bunun yerine böyle ürünleri gizler (varsayılan kapalı).
- `owned-permission: "group.vip"` — buna zaten sahip olan «✔ Zaten sende var» görür ve iki kez ödemez (hub rütbelerinde var).
- `once: true` — satın aldıktan sonra üründe «✔ Satın alındı» görünür.
- Mağazada veya üründe `discounts: {"group.vip": 5, "group.legend": 15}` — oyuncunun en büyük indirimi geçerlidir, eski fiyatın üstü çizilir. Hub'da bu bir sonraki rütbeye indirimdir.
Yeni `shops/shop.yml` hazır örnekler içerir: `vip` (yalnızca VIP, içinde Legend'a özel ürün), `legend` (tek seferlik ürünler), `mixed` (herkese, VIP, Premium, Legend ürünleri karışık, rütbe indirimleri). Örnekler mevcut bir `shops/shop.yml` dosyasına da bir kez kendiliğinden eklenir (`vip` ve `mixed` `anarchy` üzerinde, `legend` `survival` üzerinde — `map:` değerini kendi haritalarına göre değiştir ya da kaldır); kendi mağazaların kalır, silinen örnekler geri gelmez. Hub mağazası standart rütbeleri satıyorsa ona da bir kez sonraki rütbe indirimi ve «Zaten sende var» eklenir; fiyatların değişmez.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Rütbe mağazası: her rütbeye ayrı ürün</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>shop-vip, shop-legend ve shop-mixed hologram şablonları</sub></p>

**4 adımda kendi mağazan (1.3.6).**
1. `shops/shop.yml` içinde `shops:` altındaki isimli bir mağazayı (örneğin `mixed`) kopyala ve kendi adını ver, örneğin `prizes:`; `map:`, `title: "&aÖdüller · %map%"` ve ürünlerini ayarla.
2. `/ibe reload` — eklenti `holograms/holograms-templates.yml` içine `shop-prizes` hologram şablonunu kendisi oluşturur (başlık mağazadan alınır, tıklama onu açar). Renk, simge ve satırları orada her şablon gibi değiştir.
3. Yerleştir: `/ibholo create shop-prizes`.
4. Kendi `map:` değeri olmayan mağaza oyuncunun bulunduğu haritada açılır. Hub'dan seçilen bir harita için satmak üzere haritayı ekle: `/ibholo create shop-prizes anarchy` — hologram Anarşi'yi gösterir ve mağazayı Anarşi parasıyla açar (alınanlar Anarşi'de verilir). Aynısı `/donateshop prizes anarchy` komutu veya `shop:prizes:anarchy` düğmesiyle.
4. Ya da mağazayı başka yere bağla: düğme `/ibholo create button shop:prizes` («Ödüller» yazar), NPC `/ibtrader set <id> action shop:prizes`, Citizens ve diğer NPC eklentileri — konsol komutu `ibe open %player% shop:prizes`, ya da `/donateshop prizes`.
Şablon bir kez oluşturulur: silersen geri gelmez (liste `holograms/holograms-templates.yml` sonundaki `shop-templates-made`; yeniden oluşturmak için adı oradan kaldır).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Bağış mağazası · krediler</sub></p>

**Kampanyalar (1.4.0).** `shops/shop.yml` içinde bir üründe:

- `sale: {percent: 30, until: "2026-12-31 23:59"}` — o zamana kadar indirim (`until` yoksa — her zaman); açıklamada "İndirim -30% (… sonra biter)".
- `stock: 100` — tüm sunucu için yalnızca 100 adet; açıklamada "Kalan: 37/100", sonra "Tükendi".

Bir mağazada: `daily-deal: {percent: 20}` — her gün mağazanın bir ürünü (herkes için aynı) %20 indirimli **günün fırsatı** olur.

Oyuncu şunların en büyüğünü alır: rütbe indirimi, kampanya, günün fırsatı, bir [ekonomi etkinliğinin](#economy-events) `shop-discount` değeri.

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
### Web sitesinden yükleme

Mağazanız (Tebex, EasyDonate, kendi siteniz) yalnızca bağış para birimini satar; rütbe ve kitler oyunda `/donateshop` içinde alınır. Konsol komutunu ayarlayın:

```text
ibtopup {player} {amount} {payment_id}
```

- Yalnızca konsol veya RCON çalıştırabilir; `ibeconomy.topup` kimsede yok, OP'lerde bile.
- Aynı ödeme kimliği **asla iki kez teslim edilmez**.
- `bonus: {1000: 10, 5000: 20}` — 1000'den itibaren +%10, 5000'den itibaren +%20.
- Alternatif: `eco give {name} 100 rubies order:{id}`.

<a id="subscriptions"></a>
### Düzenli ödemeler

Her `every-days` günde `permission` yetkisi olan oyuncular (boş — herkes) `amount` + `per-unit` × bir yer tutucudan gelen sayı öder — örneğin **her blok arazi için vergi** (`%ibeco_privat_count%`, PlaceholderAPI olmadan çalışır) veya VIP ücreti. Ödenecek bir şey yoksa (0 arazi) hiçbir şey kesilmez ve mesaj gelmez. Para yetmezse oyuncuya kendi dilinde mesaj gelir, `on-fail` komutları çalışır (ör. rütbe alma), `retry-hours` sonra tekrar denenir. `name: "{t:sub-name-privat-tax}"` — oyuncunun dilinde lang'den ad («Arazi vergisi»), ya da kendi adınız. `/subscriptions` neyin kesileceğini gösterir. Araziler sonsuza kadar satın alınır — bu isteğe bağlı bir vergidir, varsayılan olarak kapalı.

<details>
<summary><b>Örnek: blok arazilere vergi</b></summary>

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
Oyuncunun her blok arazisi için haftada 50$; arazi yoksa ödenecek bir şey yok.
</details>

**1.4.3: hangi harita öder.** Hub'da (`no-income-maps`) hiçbir şey kesilmez ve «ödenmedi» yazmaz — ödeme oyuncu bir haritaya girene kadar bekler. `maps: [survival]` — oyuncu nerede olursa olsun her zaman Survival bakiyesinden kes. İki haritada (`maps: [survival, anarchy]`) ödeme yine bir kez kesilir: oyuncunun bulunduğu haritadan, değilse ilkinden. Farklı haritalarda farklı araziler ve farklı fiyatlar — iki ödeme yapın, her birinin kendi haritası olsun:

<details>
<summary><b>Örnek: iki haritada farklı vergi</b></summary>

```yaml
# plugins/IBEconomy/economy/subscriptions.yml
subscriptions:
  enabled: true
  list:
    tax-survival:
      name: "Arazi vergisi (Survival)"
      amount: 100
      every-days: 7
      maps: [survival]
    tax-anarchy:
      name: "Arazi vergisi (Anarchy)"
      amount: 50
      every-days: 7
      maps: [anarchy]
```
Her 7 günde Survival bakiyesinden 100$, Anarchy bakiyesinden 50$ ayrı ayrı kesilir.
</details>

---

<a id="tops-and-screens"></a>
## 11. Sıralama, hologramlar, ekranlar

<a id="top"></a>
### Sıralama

`/baltop [para birimi] [harita]` — kafalı bir menü (veya sohbette `text`). Haftanın ve günün en iyileri [hologramlarda](#holograms).

> [!TIP]
> **Yöneticileri sıralamadan gizleyin:** `ibeconomy.top.exempt` verin — `/baltop`, placeholder'lar ve web panelinden kaybolurlar; paralarına dokunulmaz. `*` bu yetkiyi içerir, bu yüzden `*` sahibi olan biri sıralamada kalmak için onu açıkça `false` yapar.

<p align="center">
<a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" width="380"></a>
<a href="images/screenshots/38-baltop-text.png"><img src="images/screenshots/38-baltop-text.png" width="380"></a><br>
<sub>/baltop · /baltop anarchy text</sub>
</p>

<a id="holograms"></a>
### Hologramlar

Dahili (TextDisplay, hologram eklentisi gerekmez), istediğin kadar, her haritada. İstediğin yerde dur ve bir şablon seç.

<a id="hologram-templates"></a>

➡ [Tüm hologramlar ve komutları](#all-holograms)
**Şablonlar** — `/ibholo templates` hepsini gösterir:

| Şablon | Gösterir | Örnek |
|---|---|---|
| `top` · `week` · `day` | en zenginler · haftanın en çok kazananları · günün | `/ibholo create top` |
| `tops` | 8 saniyede bir üçü arasında geçer | `/ibholo create tops anarchy` |
| `mine` | kalan maden çubukla, yenilenme sayacı | `/ibholo create mine hub` |
| `goal` | bir sunucu hedefi: çubuk, toplanan, kalan | `/ibholo create goal fountain` |
| `lottery` | ödül havuzu ve çekiliş sayacı; tıkla — bilet al | `/ibholo create lottery` |
| `casino` | ilk 3 kazanan: haritasız — tüm haritalar, haritayla — o harita (`/ibholo create casino virus`); tıkla — kumarhane menüsü | `/ibholo create casino` |
| `coinflip` · `jackpot` · `crash` · `roulette` | kumarhane oyunları: bahisler, kasa, çarpan, dönüş sayacı ([fazlası](#casino-holograms)) | `/ibholo create jackpot anarchy` |
| `shop` | bağış mağazası; haritayla — o haritanın mağazası her yerden (hub dahil), tıkla — aç | `/ibholo create shop virus` |
| `shop-vip` · `shop-legend` · `shop-mixed` | `shops/shop.yml` örnek mağazaları kendi renklerinde: altın VIP, mor Legend, mavi herkes için mağaza; tıkla — o mağaza (`shop:vip` …) | `/ibholo create shop-vip` |
| `toprewards` | haftanın ve ayın ödülleri, ödemeye kalan süre | `/ibholo create toprewards` |
| `halloffame` | son sezonun ilk 3'ü | `/ibholo create halloffame anarchy` |
| `bounties` | en yüksek 5 ödül | `/ibholo create bounties` |
| `treasury` · `economy` | hazine · tüm para, en zengin, bugün kazanılan | `/ibholo create economy` |
| `exchange` · `realty` | döviz kurları · satılık evler | `/ibholo create realty` |
| `event` | geri sayım, sonra «Başladı!» | `/ibholo create event 2026-12-31 20:00 Yılbaşı` |
| `info` | kendi satırların: kurallar, haberler | `/ibholo create rules info Kurallar` |
| `custom` | kendi hologramın: yalnızca başlığın ve satırların, her renk, animasyon ve arka plan | `/ibholo create old custom` |
| `world-survival` · `world-anarchy` | portalların üstüne hazır tabelalar: yeşil Hayatta Kalma · kırmızı Anarşi, metinler her dilde | `/ibholo create surv world-survival` |
| `world-hub` | **kişisel** hub tabelası: karşılama, toplam ve her haritada çevrimiçi oyuncu | `/ibholo create hubinfo world-hub` |
| `market` | 5 ürünün borsa fiyatı: alış, satış, günlük değişim; haritayla — hub'da bile o haritanın fiyatları; tık — borsa | `/ibholo create prices market anarchy` |
| `orders` | haritanın en değerli 5 siparişi ve toplam sayı; tık — o haritanın siparişleri, hub'dan da | `/ibholo create wanted orders anarchy` |
| `balance` · `daily` · `welcome` | **kişisel**: herkes kendi parasını, serisini, adını görür | `/ibholo create balance` |
| `button` | menü açan bir düğme | `/ibholo create button shop` |

Tüm düğmeler bu tek şablonu kullanır; yazı eylemden gelir (`casino:jackpot` → «Jackpot», `shop:prizes` → mağaza adı), simge kendiliğinden seçilir (`icon: auto`). `holograms/holograms-templates.yml` içinde `button` değiştirirsen tüm düğmeler değişir; tek bir düğme farklı görünsün istersen `button` şablonunu yeni adla kopyala (`button-gold`, `needs: action`) ve `/ibholo create button-gold casino:jackpot` ile yerleştir.

Örnek — altın düğme: bunu `holograms/holograms-templates.yml` içindeki `templates:` altına ekle, `/ibe reload`, sonra `/ibholo create button-gold casino:jackpot` (ya da başka bir eylem).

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

**Her hologramda kendi yazın (1.3.6).** Şablona dokunmadan:
- `/ibholo text <ad> title <yazı>` — ilk satırı değiştirir (`&6`, `&#FFD700` renkleri ve `{anim:...}` çalışır), örn. `/ibholo text button-12 title &6&lEfsanevi kasa &7· Anarchy`; `/ibholo text <ad> title` yazısız — şablonun satırına dön.
- `/ibholo text <ad> add <yazı>` — başlığın altına satır; `set <n> <yazı>`, `remove <n>`, `clear` — değiştir ya da kaldır.
Bir harita için kasa ya da oyun düğmeleri haritayı kendisi ekler: `case:legendary:anarchy` → «Efsanevi kasa · Anarchy».

- Önce kendi adın: `/ibholo create spawn_top top dollars survival`. Bir top herhangi bir haritayı gösterebilir — hub'da Anarşi topunu bile.
- Etkinlik zamanı: `2026-12-31 20:00`, `20:00` (bir sonraki), `+2h30m`, `+1d`.
- Pano satırları: `/ibholo text rules add &fGrief yasak`, sonra `set 2 <metin>`, `remove 2`, `clear`, `title <metin>`. Renkler ve her placeholder çalışır.
- Birini değiştir: `/ibholo set <ad> map|currency|size|template|arg|time <değer>`; ayrıca `move <ad>`, `delete <ad>`, `list`, `refresh`. Dolu ad sorun değil: yeni hologram boş bir ad alır (`top-3`), yani aynı hologram ve düğmeler istediğin kadar yere, her haritaya konabilir.

<a id="hologram-look"></a>
**Görünüm ve animasyonlar**

Her şablonun gradyan başlığı, ayırıcı çizgisi, üstte dönen bir eşyası, arka planı ve boyutu var. Animasyonlar: `shimmer` (metinde bir parıltı geçer), `gradient`, `wave`, `rainbow`, `pulse`, `blink`, `type` (daktilo), `scroll`; `tops` sayfa çevirir, sayaçlar her saniye işler, eşya döner (`spin`), iner-çıkar (`bob`) ya da sallanır (`swing`).

```text
/ibholo set mine-1 animation off            # bu hologram animasyonsuz
/ibholo set mine-1 scale 1.5                # daha büyük
/ibholo set mine-1 background #B0000000     # ya da none / default
/ibholo set mine-1 icon DIAMOND             # ya da none;  motion spin|bob|swing|none
/ibholo set mine-1 width 320                # daha geniş satırlar
/ibholo set mine-1 box-width 300          # 300 px sabit arka plan: metin alt satıra geçer, arka plan zıplamaz
/ibholo set mine-1 box-rows 6   ·   padding 12   ·   padding-top 1   ·   padding-bottom 1   # satır olarak sabit yükseklik ve iç boşluk
/ibholo set mine-1 icon-offset 0.3        # simge daha yukarı (-0.3 — daha aşağı)
/ibholo set mine-1 scale default            # şablona dön
```

**Kendi hologramların ve arka planlar (1.4.1).** CMI veya DecentHolograms olmadan:

```text
/ibholo create old custom                               # metnin için boş bir hologram
/ibholo text old title {anim:shimmer,#FF9800,#FFE0B2,bold:OLD WORLD}
/ibholo text old add &fA small map for experiments      # istediğin kadar satır
/ibholo text old add &7Survival: &a%ibeco_online_survival%   # Hayatta Kalma'daki oyuncular
/ibholo text old add &7Online: &a%ibeco_online%           # toplam çevrimiçi oyuncu
/ibholo set old background #A0202020                     # renk (#AARRGGBB), none, default
/ibholo set old background-mode lines                    # block — tek arka plan, lines — her satıra şerit, none — yok
/ibholo set old line-spacing 0.2                         # satırlar arasında saydam şerit (lines modu); 0.1 — boşluksuz
/ibholo set old hint off                                # «Açmak için tıkla» satırı olmadan, tıklama çalışır (1.5.6)
/ibholo set old two-sided on                            # sabit hologram iki yüzden de okunur (1.5.6)
/ibholo set old padding-top 0.5                          # kesir olur: 0.3, 0.5, 1.5 (padding-bottom da)
```

`world-survival`, `world-anarchy` ve `world-hub` portalların üstü için hazır tabelalardır: animasyonlu başlık, renkli arka plan, metinler sunucu dilinde. `world-hub` kişiseldir: her oyuncuyu adıyla karşılar ve toplamda ve her haritada kimin çevrimiçi olduğunu gösterir (`%ibeco_online_maps%`). Kendi dünyan için herhangi birini `holograms/holograms-templates.yml` içinde kendi adınla kopyala. `lines` modunda her satır ayrı bir şerittir; kişisel hologramlarda arka plan hep tektir.

**Birden çok satır ve sabit hologram (1.4.2).** `/ibholo text virus add &fYeni bir dünya keşfet!\n&eTrenler • Tekneler • Ulaşım\n&aMaceraların burada başlıyor!` tek komutla üç satır ekler (aralarında `\n`). Tek komutla birden çok ayar: `/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`. Bir sohbet mesajı 256 karakter alır — uzun listeyi iki komuta bölün. Varsayılan olarak hologram her oyuncuya döner; `/ibholo set <ad> facing fixed` onu durduğunuz yere bakar şekilde dondurur (önüne geçip komutu yazın), `facing north|south|east|west` veya derece — yönlere göre, `facing vertical` — yalnızca sağa sola döner, `facing player` — yeniden takip eder.

**Kişisel hologram ve oyuncunun kafası (1.4.5).** `/ibholo set <name> personal on` — her oyuncu hologramı kendi dilinde (`{t:anahtar}` metinleri) ve kendi PlaceholderAPI değerleriyle görür. `off` — herkese bir tane, `default` — şablondaki gibi. `icon PLAYER_HEAD` ile herkes üstünde **kendi kafasını** görür. Spawnda bir karşılama tabelası:
```
/ibholo create hello custom
/ibholo set hello personal on icon PLAYER_HEAD icon-motion none facing fixed click command:kit start
/ibholo text hello title &a{t:hs-welcome} MyServer
/ibholo text hello add &6%player_name%
/ibholo text hello add &f{t:hs-deaths} = %statistic_deaths%
/ibholo text hello add &b{t:hs-kit-click}
```
`facing fixed` — sabit durur ve komutu yazarken durduğunuz yöne bakar. Hazır metinler `lang/<dil>.yml` içinde: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc` — değiştirin veya kendi anahtarlarınızı ekleyin.

Tüm animasyonlar kapalı: `holograms.animations: false`. Metinler, renkler, simgeler ve kendi şablonların `holograms/holograms-templates.yml` içinde — her satır `{anim:…}`, `{bar:…}`, `{if:…}` ve `%placeholder%` kullanabilir; dosya her şeyi açıklar.

<a id="personal-holograms"></a>
**Kişisel hologramlar**

`balance`, `daily`, `welcome` ve `personal: true` olan her şablon her oyuncuya kendi sayılarını gösterir: tek hologram, ama herkes kendi bakiyesini, serisini ve adını görür. Her oyuncu placeholder'ı çalışır, diğer eklentilerin PlaceholderAPI placeholder'ları da.

**1.4.5: her hologram kişisel olabilir** — `/ibholo set <ad> personal on` (`off` — herkese bir tane, `default` — şablondaki gibi). Herkes onu kendi dilinde ve kendi placeholder'larıyla görür. `icon PLAYER_HEAD` ile her oyuncu **kendi kafasını** kendi skiniyle görür. Simge `animation: false` olsa da `icon-motion` ile hareket eder. Spawn için 10 dilde hazır metinler: `hs-welcome`, `hs-deaths`, `hs-kit-click`, `hs-kit-buy`, `hs-click`, `hs-play-friends`, `hs-back-spawn`, `hs-scoreboard`, `hs-auction`, `hs-auction-desc`.

<a id="hologram-buttons"></a>
**Tıklanabilir hologramlar ve düğmeler**

Sağ tık bir menü açar: `top` hologramı topu, `lottery` — bileti, `daily` — ödülü açar. Herhangi bir hologram: `/ibholo set <ad> click <eylem>`; ayrı düğme: `/ibholo create button <eylem>`. Bir top, gösterdiği haritanın topunu açar (hub'daki Anarşi topu Anarşi topunu açar). Döviz, hedef, piyango, sigorta ve ödül tıklamaları ayrıca sohbete, komutu sohbet satırına koyan düğmeler gönderir — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` —; oyuncu tamamlar ve Enter'a basar.

Eylemler: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty[:<region>]`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `moveitems`, `account`, `insurance`, `referral`, `loan`, `lend`, `coins`, `banknote`, `payrequest`, `promo`, `trade`, `privats`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<oyuncu komutu>`, `console:<%player% içeren konsol komutu>`. Aynı eylemler başka eklentilerin NPC'lerinden de menü açar: `ibe open %player% <eylem>`.

> [!NOTE]
> Bedrock (Geyser) oyuncuları hologramlara tıklayamayabilir — yedek olarak yanına bir [tüccar](#traders) koy.

<p align="center"><a href="images/gallery/1.3.0-holograms.png"><img src="images/gallery/1.3.0-holograms.png" width="620"></a><br><sub>Hologram şablonları: kişisel bakiye, ekonomi, etkinlik, kurlar, hedef, şöhret salonu, pano, piyango, maden, emlak, sıralamalar, hazine, karşılama</sub></p>

<p align="center"><a href="images/gallery/1.3.0-buttons.png"><img src="images/gallery/1.3.0-buttons.png" width="620"></a><br><sub>Düğmeler: arkadaş davet et, hepsini sat, bağış mağazası, sigorta, para gönder, koruma blokları, ödüller, geçmiş, ortak hesaplar, banka</sub></p>

<a id="join-greeting"></a>
### Girişte karşılama

Girişte (AuthMe ile — `/login` sonrası) oyuncu bloklarla çizilmiş kafasını ve yanında şunları görür: her haritadaki para, genel para birimleri, banka, sıralamadaki yeri, açık kredi, günün ödülü ve **[Banka] [Günlük] [Geçmiş]** düğmeleri. `/ibe welcome [oyuncu]` yeniden bağlanmadan gösterir.

> [!NOTE]
> **CMI mi kullanıyorsunuz?** Tek bir karşılama bırakın. Bizimki: CMI'nin `config.yml` dosyasında `Motd: none` ve `/cmi reload`. CMI'ninki: `join-message.enabled: false` ve CMI'nin `welcomeMessage` içinde `%ibeco_balances%`.

<p align="center"><a href="images/screenshots/36-join-greeting.png?v=2"><img src="images/screenshots/36-join-greeting.png?v=2" width="560"></a><br><sub>Girişte karşılama</sub></p>

**Çevrimdışı sunucularda gerçek skinli kafa (1.4.5).** Karşılamadaki kafa oyuncunun sunucudaki skinini kullanır (CMI, SkinsRestorer) — artık Steve yok. Karşılama skini `join-message.head.wait-seconds` (5) saniyeye kadar bekler; skin yoksa `join-message.head.url` görseli, sonra Steve.

<a id="public-top"></a>
### Herkese açık sıralama ve bildirimler

- **Herkese açık sıralama** — oyuncular için `http://<sunucu-ip>:8156/`: tüm zamanlar, haftalık ve günlük sıralama, para birimi ve harita sekmeleri, kafalar. Giriş yok, yalnızca adlar ve miktarlar.
- **Bildirimler** — para geldiğinde hotbar üzerinde `+500$` ve bir ses.
- **NPC'ler ve düğmeler** — Citizens, FancyNpcs veya DecentHolograms'tan konsol komutu olarak `ibe open %player% bank|top|shop|daily`.
- **Top sayfasında kafalar (1.4.5)** — `public-top.head-source: skin`: skinlerden yüzler, sayfa kendisi sunar (`/head/<uuid>.png`) ve `heads.yml` içinde saklar. `url` — eskisi gibi yalnızca `head-url`.

<a id="bedrock"></a>
### Bedrock menüleri

Geyser + Floodgate ile telefon ve konsol oyuncuları her menüyü — banka, `/pay`, sıralama, geçmiş, mağazalar, `/realty`, korumalar, yönetici menüsü — düğmeli bir form olarak görür. Ayarlanacak bir şey yok.

<a id="placeholders"></a>
### Placeholder'lar

Tam liste [README](README.tr.md#placeholders) içinde. Hepsi için kurallar:

- Herhangi bir para placeholder'ı `_formatted` veya `_short` kabul eder: `%ibeco_treasury_formatted%`, `%ibeco_bounty_short%`.
- `<para birimi>` — `dollars`, `rubies`; `<harita>` — `survival_group`, `survival` veya bir dünya; `<n>` — sıralamada bir yer.
- `%ibeco_balances%` — tüm haritalardaki para tek satırda: `Hayatta Kalma: $12,450 · Anarşi: $3,200`.
- `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` — Çevrimiçi oyuncu: toplam · her harita tek satırda (`no-income-maps` hariç) · tek haritada.

<p align="center"><a href="images/screenshots/08-placeholders.png"><img src="images/screenshots/08-placeholders.png" width="420"></a><br><sub>Skor tablosunda placeholder'lar</sub></p>

---

<a id="protection-and-admin"></a>
## 12. Koruma ve yönetici araçları

<a id="alt-protection"></a>
### Yan hesap koruması ve anomaliler

- **Oyun süresi eşiği** — yeni bir oyuncu ancak `pay.min-playtime-minutes` (60) oyundan sonra para verebilir. Yan hesaplar başlangıç parasını ana hesapta toplayamaz.
- **Aynı IP** — aynı IP'deki hesaplar arası ödemeler, takaslar, krediler ve davetler yöneticileri uyarır (`mode: notify`) veya reddedilir (`block`). Muaf: `ibeconomy.alts.bypass`.
- **Anomaliler** — biri 10 dakikada sınırdan fazla alırsa alarm çalar; `freeze: true` onu `/ibe unfreeze` komutuna kadar dondurur.
- Her şey `admin-actions.log` dosyasına yazılır.

<a id="undo-and-stats"></a>
### Geri alma ve istatistikler

- `/history` (1.6.1): gelen para + işaretiyle yeşil, giden para − işaretiyle kırmızıdır. Alttaki huni neyin gösterileceğini seçer: transferler, banka, mağazalar, meslekler ve ödüller, oyunlar, yönetici, vergiler. Aynısı komutla: `/history shop`.
- `/eco history <oyuncu>` her satırda `#id` gösterir — tık veya `/eco undo <id>` geri alır (bir ödeme gönderene döner).
- `/eco stats 7` — türe göre oluşan ve kaldırılan para; web panelinde gün, hafta, ay ve yarım yıl grafikleri var.
- `/ibe players` — yönetici menüsü: oyuncular, bakiyeler, geçmiş, tek tıkla verme ve alma.

Sohbette bir işlem tek satırdır: tarih, işaretli tutar, tür, kiminle, sonraki bakiye. Gerisi için üzerine gel: harita, not, numara. Altta: geri, ileri ve ne gösterileceği.

**Para nereden geldi? `/eco audit` (1.6.2)**

`/eco history` bir oyuncuyu, `/eco audit` herkesi birden gösterir. Yalnızca gösterir, hiçbir şeyi değiştirmez.

```
/eco audit                 # son bir günün tamamı
/eco audit 7d admin        # adminlerin bir haftada verip aldıkları
/eco audit 24h >100000     # yalnızca büyük tutarlar
/eco audit top 7d          # sunucudan en çok alan
/eco history Steve shop 2  # tek oyuncu; tür ve sayfa
```

<p align="center"><a href="images/gallery/1.6.2-audit.png"><img src="images/gallery/1.6.2-audit.png" alt="/eco audit: tüm oyuncuların son işlemleri" width="640"></a><br><sub>/eco audit: tüm oyuncuların son işlemleri</sub></p>

<p align="center"><a href="images/gallery/1.6.2-history.png"><img src="images/gallery/1.6.2-history.png" alt="Sohbette /eco history ve filtreleri: mağazalar, transferler, banka, işler, oyunlar, admin, vergiler" width="800"></a><br><sub>Sohbette /eco history ve filtreleri: mağazalar, transferler, banka, işler, oyunlar, admin, vergiler</sub></p>

  - Tıklama başına miktar `admin-menu.step` (varsayılan 100): sol tık — ver, sağ tık — al, Shift ile — ×10.
  - **Harita** düğmesi (sağ alt, 1.4.4): dolarların ve diğer harita paralarının hangi haritada verilip alınacağı. Sol tık — sonraki harita, sağ tık — önceki; açıklama seçileni işaretler. Menüdeki bakiyeler o haritanındır.
  - Hub (`no-income-maps`) asla sunulmaz: oyuncu hubdaysa parası olan ilk harita seçilir. Yakutlar ve diğer genel para birimleri her haritada aynıdır.
  - Örnek: oyuncu hubda ve Anarchy’de 1000$ gerekiyor → `/ibe players` → kafası → «Anarchy» olana kadar **Harita** → dolarlara Shift + sol tık.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — tıklayınca geri alır · /ibe players</sub>
</p>

<a id="backups"></a>
### Yedekler

> [!TIP]
> [Tam yedek](#full-backup) (1.6.0): bütün veritabanı ve bütün dosyalar tek arşivde.

Bakiyeler her 24 saatte bir (son 7'si tutulur) ve her harita wipe'ından önce `backups/*.csv` içine kaydedilir.

| Komut | Ne yapar |
|---|---|
| `/ibe backup` | şimdi yedek al |
| `/ibe backups` | yedek listesi |
| `/ibe restore <dosya>` | geri yükle — önce mevcut durum kaydedilir; `/ibe confirm` ile onaylayın |

Yedek bakiyeleri içerir. Geri kalan her şey (korumalar, madenler, geçmiş) `data.db` içinde — her şeyi geri almak için sunucuyu durdurup `data.db` dosyasını değiştirin.

<a id="update-check"></a>
### Güncelleme kontrolü

Başlangıçtan 10 saniye sonra ve sonra her saat eklenti yeni sürüm arar (Spigot, sonra GitHub). Yöneticiler girişte **[İndir]** düğmeli bir mesaj alır. `/ibe update` hemen kontrol eder. Hiçbir şey kendiliğinden kurulmaz.

---

<a id="discord-and-web"></a>
## 13. Discord ve web paneli

**Discord webhook** — büyük ödemeler, yönetici işlemleri, satın almalar, kafa ödülleri ve piyango kazananları bir kanala gider. Kanal ayarları → Entegrasyonlar → Webhook'lar → URL'yi kopyala → `discord.webhook-url`. Bot gerekmez.

**Discord botu** (DiscordSRV gerektirir) — `!balance`, `!balance <oyuncu>`, `!top`, `!top <para birimi> <harita>`. Ayrı bir kanal kullanın.

**Web paneli** — `web-panel.enabled: true`, yeniden başlatın, token `web-token.txt` içinde, `http://<sunucu>:8765/` açın. Yalnızca okuma: toplamlar, sıralama, oyuncu arama, geçmiş, grafikler. İnternetten erişim için önüne HTTPS koyun veya SSH tüneliyle `bind: 127.0.0.1`.

<p align="center"><a href="images/gallery/discord.png?v=1.1.3"><img src="images/gallery/discord.png?v=1.1.3" width="620"></a><br><sub>Discord webhook · DiscordSRV ile !balance ve !top</sub></p>

---

<a id="languages-and-api"></a>
## 14. Diller, komutlar, API

- **Diller:** `language: en | ru | uk | de | es | fr | pl | pt | tr | zh`. `use-player-language: true` ile her oyuncu kendi istemcisinin dilini görür. Tüm metinler `lang/*.yml` içinde.
- **Özel komutlar:** her komut yeniden adlandırılabilir, kapatılabilir veya takma ad alabilir — `commands` bölümü veya bir özelliğin bölümündeki `command` / `aliases`. → [Komut adları](CONFIG.tr.md#command-names)
- **Geliştiriciler için:**

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "quest reward");
```

Olaylar: `IBTransactionEvent` (iptal edilebilir) ve `IBBalanceChangeEvent`.

**[Geliştiriciler için: API](API.md)**


<a id="template-texts"></a>
### Şablon metinleri ve `{t:…}` anahtarları

Hologram, tüccar ve kasa şablonları metinleri `{t:ht-top-title}` gibi anahtarlarla gösterir. Anahtar, sunucu dilindeki (`language`; kişisel hologramlarda oyuncunun dilindeki) `lang/<dil>.yml` dosyasından bir satırdır; bu yüzden dil değişince her şey birden çevrilir. Şablon dosyalarında her anahtarın yanında metnini gösteren bir ipucu vardır: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Anahtarlar | Nerede |
|---|---|
| `ht-*` | hologramlar (`holograms/holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | tüccar adları, alt yazılar ve "tıkla" satırı (`shops/traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | kasa adları, nadirlikler, büyülü totemler (`cases/cases-templates.yml`) |

- **Her yerde değiştir:** anahtarı `plugins/IBEconomy/lang/<dil>.yml` içinde bul, metni düzenle, `/ibe reload`. Bu anahtarı kullanan tüm hologramlar, tüccarlar ve kasalar değişir.
- **Tek yerde değiştir:** şablonda anahtar yerine kendi metnini yaz, örneğin `name: "&e&lMadenci Ali"`. Kendi metnin her dilde aynı kalır.
- Güncellemeler metinlerinin üzerine asla yazmaz: eklenti yalnızca eksik yeni anahtarları ekler.

---

<a id="traders"></a>
## 15. Tüccarlar (NPC)

Kendi tüccarların, Citizens veya başka eklenti olmadan: bir mob — her meslekten ve biyomdan köylü, gezgin tüccar, piglin... — yerinde durur, oyunculara döner, ölümsüzdür ve başının üstünde animasyonlu bir adı vardır. Tıklamak penceresini açar. Bedrock oyuncuları her zamanki gibi tıklar.

Tüccarlar WorldGuard veya başka bir korumanın mobları yasakladığı yerlerde bile görünür (hub'da `mob-spawning deny`). Taşınamaz, itilemez, vurulamaz; bir şey tüccarı kaydırırsa yerine döner. Her mob tüccar olabilir (`/ibtrader create <id> <mob>`, Tab tüm listeyi gösterir: zombie, witch, pig, panda...), bosslar ve zırh standları hariç. Tüccar güneşte yanmaz (zombiler, iskeletler), başka moba dönüşmez (zombi boğulmuşa, piglin zombiye, köylü cadıya) ve ışınlanmaz (endermanlar).

**Tüccarın üstündeki yazı** (1.4.1) bir hologram şablonudur — `holograms/holograms-templates.yml` içindeki `trader`, her ayar orada açıklanır. Onu değiştirin, tüm tüccarlar değişsin: satırlar, renkler, animasyonlar, genişlik, arka plan, boyut, çerçeve, hatta placeholder'lı kişisel satırlar. Bazı tüccarlara kendi görünüm: `trader` bloğunu kopyalayın, adını değiştirin (`trader-vip`), `/ibe reload` ve `/ibtrader set <id> label trader-vip` (`label default` — geri, `label off` — basit yazı). Satırlarda: `{trader-name}`, `{trader-name-plain}`, `{trader-subtitle}`, `{trader-hint}`. Alttaki ipucu: `/ibtrader set <id> hint off` — yok, `hint <metin>` — kendi, `hint on` — moda göre. Tüm tüccarların şablonu — `shops/traders-settings.yml` içinde `traders.label-template`.

```text
/ibtrader create miner ore-buyer       # maden alıcısı, eşyalarıyla birlikte
/ibtrader set miner name &b&lMadenci Ali  # kendi adı
/ibtrader create shop1 VILLAGER        # eşyasız boş bir tüccar — sonra additem / addcommand / addtrade / set
```

Şablonlar (`/ibtrader presets`):

| Şablon | Ne yapar | Mod |
|---|---|---|
| `ore-buyer` · `farmer` · `fisher` · `hunter` | maden, ürün, balık, mob ganimeti alır (günlük limitlerle) | shop |
| `lumberjack` · `blacksmith` | odun alır ve satar · alet ve zırh satar | shop |
| `builder` · `home-goods` (1.4.8) | yapı blokları · ev eşyaları (mobilya, ışık, tezgâhlar) satar; `/sell` fiyatlarıyla geri alır | shop |
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | bankayı, döviz bürosunu, `/realty`, koruma bloklarını, piyangoyu açar | action |
| `croupier` | [kumarhane](#casino) menüsünü açar (ya da tek oyun: `action casino:<oyun>`) | action |
| `coin-merchant` | köylü penceresinde [paralar](#banknotes) karşılığı eşya | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | [açık artırmayı](#auction), [postayı](#mail), [görevleri](#quests), [sezon kartını](#season-pass), [etkinlik listesini](#economy-events) açar; haritayla: `/ibtrader set <id> action auction:anarchy` | action |
| `store-seller` (1.6.0) | haritanın mağazasını açar (`/shop`); adında harita görünür: «Mağaza · Anarchy» | action |
| `shop-clerk` · Mağaza `store-seller` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | bağış mağazasını, bir kasayı (`case:common` — kendininkiyle değiştir), `/sell`, kelle ödüllerini, sigortayı, günlük ödülü açar | action |

**NPC'siz hazır tüccar** — menü düğmesi, hologram ya da kendi NPC'niz ile (1.4.8: inşaatçı ve ev eşyaları):

```text
[action] trader:builder                        # kendi menünüzde düğme
/ibholo set shopsign click trader:home-goods   # hologram
/ibtrader create build builder                 # inşaatçı NPC
```

Sonda harita verilirse görevli hemen o haritanın menüsünü açar: `/ibtrader create auk auctioneer anarchy` (ayrıca quest-giver, pass-keeper, shop-clerk, case-keeper, croupier).

<a id="trader-shop"></a>
### Dükkân — para karşılığı alır ve satar

Eşyayı eline al: `/ibtrader additem <id> <satış fiyatı> <alış fiyatı> [adet] [stok]` (`0` — satmaz / almaz; eşya adı ve büyüleriyle bütün olarak kaydedilir). `/ibtrader addcommand <id> <fiyat> <komut>` bir komut satar — rütbe, kit; simge eldeki eşyadır.

- Sol tık bir parti alır, Shift — bir kerede 8; sağ tık satar, Shift — hepsini. Alttaki düğme alma / satma arasında geçiş yapar (Bedrock'ta kullanışlı).
- Alıcı (`ore-buyer`, `hunter`...) sadece satın alır: oyuncu kendi madenini veya ganimetini sağ tıkla satar; böyle bir eşyaya sol tık bunu hatırlatır.
- Tüccarın durduğu haritanın parası. Alımlar hazineye gider (`buy-to-treasury`); tüccarın aldıkları yeni paradır ya da hazine öder (`sell-from-treasury`).
- `shops/traders.yml` içinde eşya başına: `stock` ve `restock-minutes`, oyuncu başına `daily-limit`, `permission`, değişken alış fiyatı (her `price-drop-step` satışta `price-drop-percent`, `price-min-percent` altına inmez, her saat toparlanır).
- **1.4.5:** çok alınınca satış fiyatı artar: her `price-rise-step` alımda `price-rise-percent`, en fazla `price-max-percent` (varsayılan %200), saatte bir geri döner. `traders.floating-prices: false` — tüm tüccar fiyatları sabit.
- **1.4.8: tek ekonomi.** Alıcılar `shops/prices.yml` içindeki `/sell` fiyatının 1.3 katını öder; oyuncuya satış asla `/sell` × 2'nin altında olmaz. 1.4.8'e güncellemede tüm hazır tüccarlar ve yerleştirilen tüm tüccarlar bir kez yeniden hesaplanır (eski dosyalar: `*.before-1.4.8`).
- **1.4.8: tek dükkan, çok kapı.** Hazır tüccardan konan NPC teklifleri kopyalamaz, hazır tüccara bağlanır. O hazır tüccarın tüm NPC'leri, menü düğmeleri ve hologramları aynı dükkanı açar: aynı teklifler ve fiyatlar, ortak günlük limit, ortak stok. Dükkan hiç NPC konmadan da çalışır; NPC'lerinden birinin eşyalarını değiştirmek hepsini değiştirir (`shops/traders-templates.yml` içine kaydedilir). Önceden konmuş, aynı eşyalara sahip NPC'ler güncellemede kendiliğinden bağlanır (eski dosya: `traders.yml.before-shops`).
- **Menüden — herkes için (1.5.4).** Her oyuncu tüccarı NPC'ye gitmeden menü düğmesiyle (`trader:ore-buyer`) açar. Yalnız ayrıcalıklılar için mi? `shops/traders-settings.yml` içine `traders.remote-permission: "ibeconomy.trader.remote"` yaz (tek mağaza: `ibeconomy.trader.remote.ore-buyer`) ve gruba ver. Sol tık alır, sağ tık satar.
- **1.4.8: Tüccarlar menüsü** — `menus/traders.yml` (`/ibmenus open traders`, `/menu` içinde düğme): sunucunun tüm tüccarları tek menüde. Menüden açılan tüccarda **Geri** düğmesi vardır; `/ibmenu` içinde Tüccarlar düğmesi Top ödüllerinin yerini aldı (onlar `/top` içinde kalır).

**Örnek: her yerde tek cevher alıcısı.** Aşağıdaki her satır aynı dükkanı açar — teklifler, fiyatlar ve günlük limitler ortaktır. Oyuncu skinli NPC (Citizens, FancyNpcs…) tıklamada konsol komutunu çalıştırır; NPC ve hologramlar izin gerektirmez. Ödeme, oyuncunun ticaret yaptığı haritanın para birimiyle yapılır.

```text
/ibtrader create miner ore-buyer                          # NPC (mob) at spawn
/ibtrader create miner2 ore-buyer                         # one more on another map — the same shop
/ibholo set shopsign click trader:ore-buyer               # hologram
[action] trader:ore-buyer                                 # custom menu button
/npc command add ibeconomy open <p> trader:ore-buyer     # Citizens NPC with a player skin
```

**1.4.8 hazır menüleri bir kez sıfırlar.** `main.yml`, `hub.yml`, `example.yml`, `shop-example.yml` ve `shops/traders.yml` 1.4.8 varsayılanlarına döner, `/ibmenu` düğmeleri (`config.yml` içindeki `menu.buttons`, `menu.admin.buttons`) de. Eski dosyalar: `menus/before-1.4.8/` ve `config.yml.before-1.4.8`. Başka adlı kendi menüleriniz değişmez; güncellemeden sonra her şeyi yeniden düzenleyebilirsiniz.

**Örnek: kendi eşyaları olan NPC (ortak dükkan değil).** Tüccarı **hazır tüccar olmadan** oluşturun — `villager`, `zombie`, `piglin` ya da başka bir mob. Eşyaları `shops/traders.yml` içinde durur ve yalnızca bu NPC'ye aittir. Eşyayı elinize alıp ekleyin; ekonominin adil kalması için alış fiyatını `/sell` × 1.3'ün üstüne çıkarmayın. Günlük limit, stok yenileme ve kayan fiyatlar `shops/traders.yml` içinde eşya başına ayarlanır.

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
### Köylü penceresi — eşyaya eşya

Oyuncunun alacağını eline al: `/ibtrader addtrade <id> <fiyat> [fiyat2] [limit]`. Fiyat `DIAMOND:2`, `EMERALD:5` ya da IB Economy paraları `coin:10x5` — tüccarın haritasından 10'luk 5 para. **Sikkeler yalnızca tüccarın haritasında geçer** (1.4.1): sikke tüccarı durduğu haritanın (harita grubunun) sikkelerini alır, bu yüzden `/ibtrader create` için harita gerekmez. `no-income-maps` (hub) üzerinde ve `coins.enabled: false` iken sikke takasları açılmaz, oyuncu tüccarın hangi haritalarda çalıştığını görür; yönetici onu oraya koyarken uyarı alır. Sikke tüccarlarını haritalara koyun. Tüccara verilen sikkeler basılan sikke sayısından düşülür, böylece kopyalama koruması kesin kalır.

<a id="trader-clerks"></a>
### Görevliler — menü açar

`/ibtrader set <id> action bank` — tıklama bankayı açar (herhangi bir [eylem](#hologram-buttons)): bankacı, sarraf, emlakçı, piyango satıcısı.


```text
/ibtrader create casedonate villager                # bağış kasasını açan NPC
/ibtrader set casedonate action case:donate
```

### Görünüm ve yönetim

```text
/ibtrader set <id> entity PIGLIN          # profession FARMER · villager-type DESERT · baby on
/ibtrader set <id> look off               # hologram off · subtitle &7Adın altındaki satır
/ibtrader move <id>   ·   list   ·   info <id>   ·   removeitem <id> <n>   ·   delete <id>   ·   open <id> [oyuncu]
/ibtrader set <id> mode shop|merchant|action   ·   currency <id>   ·   removetrade <id> <n>
```

Bir hologram ya da düğme tüccar açabilir: `/ibholo set <ad> click trader:<id>`. Yerleştirilen tüccarlar `shops/traders.yml`, şablonlar `shops/traders-templates.yml`, stok `traders-state.yml` içinde saklanır. → [Ayarlar](CONFIG.tr.md#traders) · [Şablon metinleri](#template-texts)

<p align="center"><a href="images/gallery/1.3.1-traders.png"><img src="images/gallery/1.3.1-traders.png" width="620"></a><br><sub>Şablonlardan tüccarlar: dükkânlar, görevliler, para tüccarı — adlar oyuncunun dilinde</sub></p>

---

<a id="cases"></a>
## 16. Kasalar ve totemler

Kendi kasalarınız, CrateReloaded ya da başka eklenti olmadan. Herhangi bir bloğa — sandık, ender sandığı, shulker, varil — bakın ve kasaya çevirin. Üstünde adı ve fiyatı, çevresinde parçacıklar belirir. Sağ tık, **tüm ödülleri ve şanslarını** gösteren ve «anahtarla aç», «parayla aç», «ücretsiz aç» düğmeleri olan bir menü açar.

```text
/ibcase create spawn1 donate          # baktığın blok bağış kasası olur
/ibcase create spawn2 common          # şablonlar: daily, common, rare, donate, legendary (/ibcase templates)
/ibcase givekey Steve donate 3        # 3 sanal anahtar; sonuna item yazarsan eşya olarak
/ibcase delete spawn1   ·   list   ·   additem <şablon> <nadirlik> <ağırlık>   ·   givetotem <oyuncu> <totem> [gün]
```

| Şablon | Nasıl açılır | İçinde |
|---|---|---|
| `daily` | günde bir kez ücretsiz | yiyecek, para, maden, bazen anahtar |
| `common` · `rare` | anahtar ya da oyun parası | maden, para, ölümsüzlük totemi, 1–3 günlük Vip, bağış anahtarı |
| `donate` | anahtar ya da yakut | 3–7 günlük Vip, Vip+, Premium, Deluxe, büyülü totemler, geri yakut |
| `legendary` | anahtar ya da yakut | Premium, Deluxe, Legend, Ultra; düşük şansla kalıcı Legend |

<p align="center"><a href="images/gallery/1.3.1-cases.png"><img src="images/gallery/1.3.1-cases.png" width="820"></a><br><sub>Beş hazır kasa: üstte yazı, çevrede parçacıklar — her birinin kendine ait</sub></p>

**Hangi harita.** Kasanın fiyatı ve para ödülleri kasanın durduğu haritaya gider. Hub'daki bir kasa başka haritaya ödeyebilir: `/ibcase create spawn1 donate virus` — hub'da açılır, fiyat ve para «Virus» üzerinden gider. `cases.disabled-maps: [hub]` — bu haritalar için kasalar çalışmaz: hub'daki eski haritasız kasa bunu oyunculara söyler, yönetici yeniden nasıl koyacağını görür (`/ibcase delete spawn1`, sonra `/ibcase create spawn1 donate virus`). `/ibcase list` her kasanın haritasını gösterir. Düğme veya NPC de bir harita için kasa açar: `/ibholo create donatebtn button case:donate:virus`, `/ibtrader set <id> action case:donate:virus` (Tab haritaları önerir). Böyle bir kasadan çıkan eşyalar, totemler, XP ve komutlar oyuncu o haritaya girene kadar bekler (harita envanterleri ayrıdır); para oraya hemen gider.

<a id="case-animations"></a>
### Animasyonlar

`cases/cases-settings.yml` tüm kasalar için **varsayılanı** tutar: blok üzerinde `cases.animation`, bloksuz (hologram, NPC, `/ibe open`) `cases.menu-animation`. Her kasanın `cases/cases-templates.yml` içinde **kendi** `animation:` satırı olabilir — o zaman o kullanılır, diğer kasalar varsayılanda kalır. Hazır kasalar: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Bloksuz açılınca `roulette`, `wheel`, `blind` ve `quad` orada da çalışır; `circle`, `spin` ve `beam` `menu-animation` olur. Destansı ve efsanevi ödüllerde havai fişek ve sohbet ile Discord'da duyuru olur.

| Animasyon | Oyuncular ne görür |
|---|---|
| `circle` (varsayılan) | ödüller bloğun üstünde döner ve tek tek kaybolur; çıkan ödül ortaya yükselir |
| `spin` | bloğun üstündeki eşya hızla değişir, yavaşlar ve ödülde durur |
| `beam` | kasadan bir ışık sütunu yükselir, ödül parıltıyla yukarı uçar |
| `quad` | kasanın çevresinde 4 sandık belirir ve sırayla açılır; ödül oyuncuya en yakınındadır. Bloksuz açılırsa oyuncunun çevresinde |
| `roulette` | CS:GO'daki gibi rulet menüsü (`menu-animation` için varsayılan) |
| `wheel` | ödüller menüde daire şeklinde durur, bir ışık dolaşır ve ödülde durur |
| `blind` | 7 kapalı kart — oyuncu birini seçer (20 saniye sonra kendiliğinden açılır) |

Blok üzerindeki animasyon sırasında sandığın, ender sandığının, shulker'ın ya da varilin kapağı açılır ve yeniden kapanır.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Kasa menüleri, çark, kart seçme, blok üzerinde açılış, mağazada eşya anahtarlar ve /ibcase keys</sub></p>

<a id="case-look"></a>
### Kasanın görünümü

Aşağıdaki her ayar `config.yml` içindeki `cases` bölümünde (tüm kasalar için varsayılan) bulunur ve tek bir kasa için `cases/cases-templates.yml` içinde verilebilir. Kasadaki satır geçerlidir; satır yoksa `config.yml`deki varsayılan. İki dosya başka hiçbir şekilde birbirini ezmez.

| Ayar | Değerler |
|---|---|
| `effect` | kasanın çevresindeki parçacıklar: `helix` (sarmal) · `ring` (halka) · `vortex` (girdap) · `beacon` (sütun) · `sparkle` (kıvılcım) · `flame` · `none`. Varsayılan `ring`; hazır kasalar: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | parçacık rengi `"#RRGGBB"`; boş — efektin kendi rengi |
| `above` | kasanın üstünde ne durur: `none` (sadece yazı, varsayılan) · `key` (anahtar) · `preview` (ödüller sırayla) |
| `hologram` | kasanın üstündeki yazı: `true` (varsayılan) / `false` |
| `animation` | açılış animasyonu, yukarıdaki tabloya bakın |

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

**Kasanın üstündeki yazı.** Her yeni kasa yazısıyla konur. Birinden kaldırmak için: kasaya Shift + sağ tık → yazı düğmesi. Bir türün hepsinden kaldırmak için: `/ibe editor` → kasalar → tür → sağ alttaki tabela, Shift + tık.

<a id="case-buttons"></a>
### Hologram düğmesi ya da NPC olarak kasa

Kasanın bloğa ihtiyacı yoktur: menüsünü bir hologram düğmesi, bir tüccar ya da başka eklentinin NPC'si açar. Dolarla açılan ve yakutla açılan kasa sadece iki şablondur:

```text
/ibholo create case-dollars button case:common      # dolar kasasının düğmesi
/ibholo create case-donate button case:donate       # bağış kasasının düğmesi
/ibtrader create casedollars villager               # dolar kasasını açan NPC
/ibtrader set casedollars action case:common
/ibtrader create casedonate villager                # bağış kasasını açan NPC
/ibtrader set casedonate action case:donate
/ibe open <oyuncu> case:donate                      # başka eklentilerin NPC'leri için (Citizens, ZNPCs…)
```

Düğme ve NPC kendi kasasının adını ("Sıradan kasa", "Bağış kasası") sunucu dilinde gösterir; kendi adın için `/ibholo set <ad> title …` ya da `/ibtrader set <id> name …`. Oyun parası oyuncunun bulunduğu haritadan alınır.

<a id="case-editing"></a>
### Kasaları düzenleme

- Tüm içerik `cases/cases-templates.yml` içindeki `cases` bölümündedir: `price` ve `currency` (`dollars` ya da `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` ve `rewards` listesi. Sonra — `/ibe reload`.
- Yeni kasa — bir şablonu yeni adla kopyala (`vip-case:`), değiştir ve yerleştir: `/ibcase create spawn3 vip-case`.
- Elindeki eşyayı adı ve büyüleriyle ekle: `/ibcase additem <şablon> <nadirlik> <ağırlık>`; ağırlık ne kadar büyükse o kadar sık çıkar — oyuncular menüde yüzdeleri görür.
- Yerleştirilen kasalar `cases/cases.yml` içindedir (dünya, blok, şablon); `/ibcase delete <id>` kasayı kaldırır, blok sıradan blok olarak kalır.

<a id="case-own"></a>
### Kendi kasanız

1. `cases/cases-templates.yml` içinde (`cases` bölümü) herhangi bir şablonu yeni bir id ile kopyalayın, örneğin `vip-case:`. Id komutlarda ve yer tutucularda yazdığınızdır; `name` oyuncuların gördüğüdür.
2. `name`, `icon`, nasıl açılacağını (`key`, `price` + `currency`, `free-every-hours`) ve isterseniz kendi `animation`, `effect`, `above` ayarlarını verin. Sonra `/ibe reload`.
3. 6 blok içindeki **herhangi bir bloğa** — sandık, shulker, varil, fener, süs bloğu — bakın ve `/ibcase create vipspawn vip-case` yazın.
4. Elinize **herhangi bir eşya** alın — büyülü, yeniden adlandırılmış, açıklamalı, geliştirilmiş — ve `/ibcase additem vip-case epic 5` yazın. Eşya olduğu gibi kaydedilir; her ödül için tekrarlayın. Para, rütbe, anahtar, totem ve komutlar `rewards` içine elle yazılır. Ya da `/ibcase addprize` komutuyla, [örneğe](#case-maps) bak.
5. Anahtarlar: `/ibcase givekey <oyuncu> vip-case 1 item`, mağazada — `ibcase givekey %player% vip-case 1 item`. Yer tutucular aynı id'yi kullanır: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Ya da dosyayı açmadan kasayı tamamen oyunda kurun — her şey hemen `cases/cases-templates.yml` dosyasına kaydedilir, yeniden yükleme gerekmez:

```text
/ibcase template create vip-case                                                               # boş bir kasa
/ibcase template create vip-case donate                                                        # donate kopyası
/ibcase template set vip-case name &d&lVIP case                                                # oyuncuların gördüğü
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # simge, fiyat, anahtar, animasyon, parçacık...
/ibcase template set vip-case animation default                                                # cases/cases-settings.yml'deki değere dön
/ibcase template info vip-case                                                                 # ayarlar ve numaralı ödüller
/ibcase template removeitem vip-case 3                                                         # 3 numaralı ödülü kaldır (yöneticiler numaraları kasa menüsünde de görür)
/ibcase template delete vip-case                                                               # sil (yalnızca hiçbir blokta durmuyorsa)
```

```yaml
# plugins/IBEconomy/cases/cases-settings.yml
cases:
  vip-case:                      # id: harf, rakam, - ve _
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

`items` ve `total` adları yer tutuculara ayrılmıştır: komut bunları kabul etmez, dosyaya elle bu adla yazılan kasa ise açılışta `items1` / `total1` olarak yeniden adlandırılır (konmuş kasalar da onu izler). Bir kasa birden çok blokta durabilir: `/ibcase create vipspawn2 vip-case`. Boş bir kasa, ödül eklenene kadar açılamaz.

<a id="case-maps"></a>
### Tek kasa, her haritada kendi ödülleri (1.5.0)

Kasa ve anahtarı her yerde aynıdır, ama her haritanın kendi ödülleri olabilir. Oyuncu tek bir bağış anahtarı alır ve nerede açacağına kendisi karar verir: Survival'da başka, Anarchy'de başka ödül çıkar. İkinci bir şablon gerekmez. Bunu yalnızca `ibeconomy.case.admin` yetkili adminler yapabilir (varsayılan olarak operatörler).

**Kopyala ve dene.** Önce Survival'da:

```text
/ibcase template map donate here empty               # Survival'a git ve ona kendi listesini ver, şimdilik boş
/ibcase addprize donate common 40 money 5000         # haritanın parası
/ibcase addprize donate common 25 item DIAMOND:16    # bir eşya
/ibcase addprize donate rare 15 money 50 rubies      # yakut
/ibcase addprize donate rare 10 rank vip 7d          # 7 günlük rütbe
/ibcase addprize donate epic 6 totem keeper 7        # 7 günlük büyülü totem
/ibcase addprize donate epic 3 key legendary 1       # başka bir kasanın anahtarı
/ibcase create survival1 donate                      # bir sandığa bak: kasa olur (zaten varsa atla)
```

Sonra Anarchy'de:

```text
/ibcase template map donate here empty               # Anarchy'ye git: aynı kasa, başka ödüller
/ibcase addprize donate common 40 money 2000
/ibcase addprize donate common 25 item GOLDEN_APPLE:8
/ibcase addprize donate rare 15 xp 30                # XP seviyeleri
/ibcase addprize donate rare 10 item TOTEM_OF_UNDYING
/ibcase addprize donate epic 6 item NETHERITE_INGOT:2
/ibcase addprize donate epic 3 money 100 rubies
/ibcase addprize donate legendary 1 command give %player% elytra 1 | &dElytra # konsol komutu, | sonrası menüdeki ad
/ibcase create anarchy1 donate
```

Kontrol et:

```text
/ibcase givekey Steve donate 2                       # kendine iki anahtar ver ve iki sandığı da aç
```

- Bir haritanın kendi listesi olunca komutlar **bulunduğun haritanın** listesini değiştirir. Haritayı açıkça yazmak için sona `@anarchy`, `@here` (bu harita) ya da `@all` (ortak ödüller) ekle. Böylece her şeyi hub'dan da ayarlayabilirsin.
- `/ibcase template map donate here copy` — boş liste yerine ortak ödüllerin kopyasıyla başla; `reset` — haritanın listesini kaldır, yine ortak ödüller.
- `/ibcase template info donate` — bu haritanın numaralı ödülleri; `/ibcase template removeitem donate 3` — 3. ödülü kaldır; `/ibcase additem donate epic 5` — elindeki eşyayı adı ve büyüleriyle ekle.
- Kendi listesi olmayan (ya da listesi boş olan) haritalar `rewards` içindeki ortak ödülleri kullanır.
- Fiyat, anahtar, görünüm, garanti ve günlük sınır tüm haritalarda ortaktır. Hub'da bir harita için konmuş kasa (`/ibcase create hub1 donate anarchy`) o haritanın ödüllerini verir; eşyalar oyuncu o haritaya girince gelir.
- Değişiklikler hemen çalışır, yeniden yükleme gerekmez.

**Aynısı dosyada:** `cases/cases-templates.yml`. Komutlar tam olarak bunu yazar; elle de düzenleyebilirsin, sonra `/ibe reload`:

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
    rewards:             # maps içinde olmayan haritalar için
      - {rarity: common, weight: 25, money: 25, currency: rubies}
```

Güncellemede her kasaya bir kez `maps: {}` satırı eklenir. Boş olması, eskisi gibi her yerde ortak ödüller demektir; ödüllerin ve fiyatların değişmez, eski dosya `cases-templates.yml.before-1.5.0` olarak kalır.

<a id="case-prize-types"></a>
### Kasaya neler konabilir

Her kasaya — dolarla ya da yakutla — bunlardan herhangi biri konabilir. `rewards` içindeki bir satır bir ödüldür; `weight` şansı, `rarity` rengi ve duyurusudur:

```yaml
rewards:
  - {rarity: common, weight: 30, item: "DIAMOND:3"}                # bir eşya (ya da elden: /ibcase additem)
  - {rarity: common, weight: 25, money: 1000, currency: dollars}   # herhangi bir para birimi
  - {rarity: rare, weight: 10, rank: vip, time: 7d}                # 7 günlük rütbe (time yoksa kalıcı)
  - {rarity: epic, weight: 5, key: donate, amount: 1}              # başka bir kasanın anahtarı
  - {rarity: epic, weight: 5, totem: luck, days: 3}                # 3 günlük büyülü totem
  - {rarity: rare, weight: 8, xp: 15}                              # TP seviyeleri
  - {rarity: legendary, weight: 1, name: "&bFly 3d", icon: FEATHER, commands: ["lp user %player% permission settemp essentials.fly true 3d"]}
    # kendi adı ve simgesiyle her türlü konsol komutu
  - {rarity: epic, weight: 3, rank: vip, time: 3d, money: 1000, currency: dollars}
    # tek ödülde birkaç şey
```

Kendi büyülü totemlerin `totems` bölümüne (`effects`, `sell-bonus`, `keep-inventory`, `days`), kendi rütbelerin `ranks` bölümüne (`weight`, `give`, `give-forever`) yazılır.

<a id="case-keys"></a>
### Anahtarlar

- **Sanal** anahtarlar veritabanındadır: kaybolmaz, çalınmaz. **Eşya** anahtarlar verilebilir, satılabilir, sandığa konabilir; yere konamaz ve sahtesi yapılamaz.
- `/ibcase keys` — anahtarların, `/ibcase history` — son ödüllerin. Elinde kasanın anahtarıyla kasaya sağ tıklamak onu hemen açar.
- **Bağış mağazası, anahtarlı her kasa için eşya anahtar satar**: `shops/shop.yml` içinde `ibcase givekey %player% <şablon> 1 item`. Anahtarın adı ve mağaza yazıları oyuncunun dilindedir (`{key:donate}`, `{t:shop-price}`). `item` olmadan komut sanal anahtar verir — yöneticiler, sıralama ödülleri, promosyon kodları ve sitedeki yüklemeler için kullanışlıdır.
- Kasadan çıkan anahtar **sanaldır**: sohbet «sanal anahtar» yazar ve nerede olduğunu söyler (`/ibcase keys`, kasa menüsü).
- Bir düğme, hologram ya da NPC kasa menüsünü açar: `/ibholo set <ad> click case:donate`, `/ibe open <oyuncu> case:donate`.

<a id="case-prizes"></a>
### Ödüller, rütbeler ve adalet

- Ödül bir eşya (elden adı ve büyüleriyle kaydedilir), herhangi bir para birimi, süreli rütbe (`{rank: vip, time: 7d}`), başka bir kasanın anahtarı, büyülü totem, TP seviyesi ya da herhangi komutlar olabilir.
- Rütbeler `cases/cases-templates.yml` içindeki (`ranks`) LuckPerms gruplarıdır: 30–55 ağırlıklı Vip, Vip+, Premium, Deluxe, Legend, Ultra. Adlarını değiştir, kendininkileri ekle; süreli rütbe `parent addtemp ... accumulate` kullanır, oyuncunun zaten olanı uzar.
- Oyuncunun kendininkinden **düşük** bir rütbe çıkarsa ödül yeniden çekilir (`lower-rank: reroll`, varsayılan). `lower-rank: compensate` ile oyuncuya harcadığı — anahtar ya da para — geri verilir ve tekrar açabilir.
- 1.3.6'dan beri oyuncunun **zaten sahip olduğu** rütbe için de aynısı geçerli: iki kez çıkmaz. Kasa menüsünde böyle bir rütbede «✔ Zaten sende var» (ya da «✔ Daha yüksek rütben var») ve «Yerine başka bir ödül çıkar» yazar (`compensate` ile — anahtar ya da para iade edilir).
- Garanti (`pity`): üst üste N açılışta destansı ödül çıkmazsa sıradaki destansı ya da daha iyisidir. `daily-limit` — günlük açılış, `free-every-hours` — ücretsiz açılış.
- Ödül animasyondan önce kaydedilir: oyuncu çıkarsa ya da sunucu durursa sonraki girişinde alır.

<a id="totems"></a>
### Totemler

Sıradan **ölümsüzlük totemi** basit bir ödüldür. **Büyülü totemler** ikinci eldeyken çalışır ve günleri dolunca kaybolur (`cases/cases-templates.yml` içinde `totems`):

| Totem | Etki |
|---|---|
| `luck` | Şans ve `/sell` için **+%20 para** |
| `miner` | Acele II |
| `night` | Gece görüşü |
| `speed` | Hız II ve zıplama |
| `keeper` | envanterde olması yeter: ölünce eşyalar ve TP kalır, totem kırılır |

Totemler atılamaz ve yere konamaz. Elle vermek: `/ibcase givetotem <oyuncu> luck 3`.

Yerleştirilen kasalar `cases/cases.yml`, içerik ve fiyatlar `cases/cases-templates.yml` içinde saklanır. → [Ayarlar](CONFIG.tr.md#cases) · [Şablon metinleri](#template-texts)

---

<a id="casino"></a>
## 17. Kumarhane

Tek menüde dokuz oyun: `/casino` her oyun için güzel bir simgeyle bir pencere açar — tıklamak oyunu açar. Kumarhane **varsayılan olarak açıktır** (`casino.enabled: true`): bu bir şans oyunudur, kurallarınız izin vermiyorsa kapatın (`false`). Her oyun ayrı kapatılabilir; her birinin kendi komutu, takma adları, para birimi, bahis sınırları ve hızlı bahis düğmeleri vardır.

<a id="casino-games"></a>
### Oyunlar

| Oyun | Komut | Kime karşı | Nasıl oynanır |
|---|---|---|---|
| **Yazı tura** | `/coinflip` (`/cf`) | oyunculara | Açık bahis panosu: `/cf 1000 heads` panoya bahis koyar, herkes onu `/cf` içinde kabul edebilir. Doğrudan meydan okuma: `/cf <oyuncu> <miktar>`, diğeri **[Kabul] [Reddet]** düğmelerini alır. 50/50, para menüde döner. |
| **Jackpot** | `/jackpot` (`/jp`) | oyunculara | Herkes kendi haritasının ortak kasasına para koyar. İkinci oyuncu girince sayaç başlar (`duration-seconds`, 60). Şansın = kasadaki payın: 1000'de 750 — %75. Kafalardan bir çark kazananı seçer. |
| **Taş, kağıt, makas** | `/rps <oyuncu> <miktar>` | oyunculara | Meydan okuma → kabul → ikisi de menüde seçer (`pick-seconds`, yetişmezse rastgele). Beraberlik iki bahsi de iade eder. |
| **Crash** | `/crash` | sunucuya | `betting-seconds` (10) boyunca bahis, sonra çarpan yükselir ×1.00, ×1.20, ×2.50… Çökmeden önce düğmeyle ya da `/crash cashout` ile çek. `/crash 1000 2` — ×2'de otomatik çekim. |
| **Rulet** | `/roulette` | sunucuya | Her `round-seconds` (30) bir dönüş. 15 hücre: 7 kırmızı ×2, 7 siyah ×2, 1 yeşil ×14. Menüde ya da `/roulette red 500` ile bahis. |
| **Mayınlar** | `/mines` | sunucuya | 5×5 alan, 1–24 mayın (`/mines 500 5`). Her güvenli kare çarpanı artırır; istediğin an çek. Mayın — bahis yanar. Menüyü kapatmak çeker. |
| **Kule** | `/tower` | sunucuya | 5 kat; her katta bir plaka tuzaktır. Kolay — 4 plaka, orta — 3, zor — 2 (tepe avantajdan önce ×32). Her kattan sonra çekebilirsin. |
| **Slot** | makineye tıklama | sunucuya | Üç makara, üç aynı ya da bir çift öder (ödeme tablosu menüde). Makineler bloklarda durur: bir bloğa bak, `/slots create <id>`. |
| **Blackjack** | `/blackjack` (`/bj`) | sunucuya | Kart çek, dur, ikiye katla. Krupiye 17'ye kadar çeker. Kazanç ×2, blackjack 3:2 öder, beraberlik bahsi iade eder. |

Argümansız her komut, hızlı bahis düğmeleri (`quick-bets`) ve «Kendi miktarın…» düğmesiyle oyunun menüsünü açar — miktar sohbete yazılır.

<a id="casino-limits"></a>
### Sınırlar, vergi ve adalet

- **Hangi harita.** Bahisler ve kazançlar oyuncunun bulunduğu haritaya gider. Haritası olan hologram, düğme, NPC veya slot makinesi hub'da bile o harita için oynar: `/ibholo create casino virus`, `/ibholo create jackpot virus`, düğme veya NPC eylemi `casino:crash:virus`, `/slots create lucky1 virus`, `/casino crash virus`. Kumarhane menüsü haritayı gösterir. `casino.disabled-maps: [hub]` bu haritalar için kumarhaneyi kapatır.
- **Günlük oyun.** Sunucuya karşı her oyunda `daily-plays: 10` — oyuncu başına günde 10 tur. `0` — sınırsız. Oyuncular arası oyunlarda varsayılan `0`. `ibeconomy.casino.unlimited` bir oyuncunun veya grubun sınırını kaldırır.
- **Günlük kayıp sınırı.** `casino.daily-loss-limit` — bir oyuncunun tüm oyunlarda toplam günde ne kadar kaybedebileceği. `0` (varsayılan) — kapalı.
- **Vergi.** Oyuncular arası oyunlarda kazanan kasadan `fee-percent` (%5) düşülmüş tutarı alır; vergi [hazineye](#treasury) gider (yazı tura için `treasury.collect.coinflip`, jackpot ve TKM için `treasury.collect.casino`).
- **Sunucu avantajı.** Crash, mayınlar ve kulede `house-edge` (%10); rulet `payout-red|black|green`'e göre öder; slot tablosu uzun vadede ≈ %94,8 geri verir (sayı slot menüsünde görünür). Semboller ve ödemeler `casino.slots.symbols` içinde.
- **Para birimleri.** Varsayılan olarak yalnızca ana birim. Yakutlar ve diğer ek birimler yalnızca `casino.allow-extra-currencies: true` ve oyunun `currency` ayarındaki birimle çalışır.
- **İkinci hesaplar.** `block-alts: true` — kendi ikinci hesabına karşı oynanamaz (aynı IP).
- **Büyük kazançlar.** `broadcast-win` (10 000) üstündeki kazanç sohbette duyurulur.
- **Güvenlik.** Bahis turdan önce alınır, kazanç hemen ödenir. Sunucu tur ortasında durursa bahis bir sonraki girişte iade edilir. Kumarhane parası geçmişte `CASINO_BET`, `CASINO_WIN`, `CASINO_REFUND` (oyuncular) ve `HOUSE_BET`, `HOUSE_WIN` (sunucu) olarak yazılır.

<a id="casino-slots"></a>
### Slot makineleri

1. Makinenin duracağı yere herhangi bir blok koy: fırlatıcı, nota bloğu, süslü çömlek.
2. Ona bak ve `/slots create lucky1` yaz. Oyuncular sağ tıklayıp oynar.
3. `/slots list` — tüm makineler, `/slots delete lucky1` — kaldır. Makine varken blok kırılamaz. Makineler `casino-slots.yml` içinde saklanır.

`play-by-command: true` — oyuncular slotu her yerde `/slots` ile açabilir.

<a id="casino-holograms"></a>
### Hologramlar, düğmeler ve NPC'ler

| Şablon | Gösterir | Örnek |
|---|---|---|
| `casino` | ilk 3 kazanan: haritasız — tüm haritalar, haritayla — o harita (`/ibholo create casino virus`); tıkla — kumarhane menüsü | `/ibholo create casino` |
| `coinflip` | açık bahisler ve en büyüğü; tıkla — pano | `/ibholo create coinflip` |
| `jackpot` | bir haritanın kasası, oyuncuları ve sayacı, son kazanan; tıkla — katıl | `/ibholo create jackpot anarchy` |
| `crash` | şu anki çarpan ve son sonuçlar; tıkla — oyna | `/ibholo create crash survival` |
| `roulette` | dönüşe kalan süre ve son renkler; tıkla — bahis | `/ibholo create roulette survival` |

- **Herhangi bir oyuna düğme:** `/ibholo create crashbtn button casino:crash` — başlık oyuncunun dilinde oyunun adı olur. Oyunsuz `casino` — tüm menü.
- **NPC krupiye:** `/ibtrader create dealer croupier` — `croupier` şablonu kumarhane menüsünü açar. Tek oyun için: `/ibtrader set dealer action casino:blackjack` — krupiye oyuncunun dilinde oyunun adını alır (ona kendi adını vermediysen).
- **Diğer eklentiler** (Citizens, FancyNpcs, menüler): `/ibe open %player% casino:roulette`.

<a id="casino-commands"></a>
### Komutlar, izinler, yer tutucular

| Komut | Ne yapar |
|---|---|
| `/casino` · `/casino <oyun>` | Kumarhane menüsü · bir oyunu aç |
| `/casino stats [oyuncu]` | Her oyunda oynanan, kazanılan, kaybedilen, yatırılan, kâr |
| `/coinflip [<miktar> [heads\|tails]] \| <oyuncu> <miktar> [taraf] \| accept\|deny <oyuncu> \| cancel \| toggle \| stats` | Yazı tura; `cancel` — bahislerini geri al, `toggle` — meydan okumaları reddet |
| `/jackpot [miktar]` · `/rps <oyuncu> <miktar>` · `accept\|deny <oyuncu>` | Jackpot, taş-kağıt-makas |
| `/crash [miktar [oto]] \| cashout` · `/roulette [<red\|black\|green> <miktar>]` | Crash, rulet |
| `/mines [miktar [mayın]]` · `/tower [miktar [easy\|medium\|hard]]` · `/blackjack [miktar]` | Mayınlar, kule, blackjack |
| `/slots create <id> [harita]` · `delete <id>` · `list` | Slot makineleri (yönetici) |

İzinler: `ibeconomy.casino` — menü; `ibeconomy.casino.<oyun>` — tek oyun (varsayılan hepsi `true`; yazı tura için eski `ibeconomy.coinflip` da çalışır); `ibeconomy.casino.admin` (op) — `/slots create|delete`; `ibeconomy.casino.unlimited` (kimse) — günlük oyun sınırı yok.

Yer tutucular (`<oyun>`: `coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`):

| Yer tutucu | Değer |
|---|---|
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` | Tüm oyunlar: tur, galibiyet, mağlubiyet, % galibiyet |
| `%ibeco_casino_wagered%` · `%ibeco_casino_profit%` | Tüm oyunlar: yatırılan para, kâr (eksi olabilir) |
| `%ibeco_casino_<oyun>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Aynısı tek oyun için |
| `%ibeco_casino_<oyun>_plays_left%` | Bugün kalan oyun (`∞` — sınırsız) |
| `%ibeco_casino_loss_left%` | Bugün daha ne kadar kaybedilebilir (`∞` — sınırsız) |
| `%ibeco_casino_top_<oyun\|all>_<n>_name%` · `_value` | Kâra göre sıralama, `n`. sıra |
| `%ibeco_casino_top_map_<harita\|all>_<n>_name%` · `_value` | Bir haritanın kâra göre sıralaması (tüm oyunlar); `all` — tüm haritalar |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Panodaki açık bahisler, en büyüğü |
| `%ibeco_jackpot_pot[_<harita>]%` · `_players` · `_left` · `_chance` | Bir haritanın (ya da seninkinin) jackpotu: kasa, oyuncu, saniye, şansın % |
| `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Son kazanan ve kasa |
| `%ibeco_crash_multiplier[_<harita>]%` · `_state` · `_players` · `_left` | Crash: çarpan, durum, oyuncu, başlangıca saniye |
| `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: son sonuçlar, son çöküş noktası |
| `%ibeco_roulette_left[_<harita>]%` · `_players` | Rulet: dönüşe saniye, oyuncu |
| `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Rulet: son sayılar, son sayı ve renk |

Para yer tutucuları `_formatted` ve `_short` kabul eder. → [Ayarlar](CONFIG.tr.md#casino)

> [!NOTE]
> **1.3.2'den geçiş.** Eski `coinflip:` bölümü ilk açılışta `casino.coinflip` içine taşınır (komut, birim, sınırlar, vergi, takma adlar). Yazı tura açıksa kumarhane yalnızca yazı turayla açılır; diğer oyunları kendin aç.

<a id="auction"></a>
## 18. Açık artırma ve posta

`/ah` (ayrıca `/auction`) — oyuncuların pazarı, GlobalMarketPlus gibi, ama **her haritanın kendi açık artırması var**: Anarşi ilanları Anarşi parasıyla ve yalnızca Anarşi'de satılır, vergi o haritanın [hazinesine](#treasury) gider. Hub'da (`auction.disabled-maps: [hub]`) açık artırma açılmaz — oyuncu hangi haritalarda çalıştığını görür.

<p align="center"><a href="images/gallery/1.4.0-auction.png"><img src="images/gallery/1.4.0-auction.png" width="720"></a><br><sub>Bir haritanın açık artırması: kategoriler, sıralama, ilanlarım, posta</sub></p>

<a id="auction-selling"></a>
### Satış

Eşyayı eline al ve yaz:

| Komut | Ne olur |
|---|---|
| `/ah sell 500` | Eşya `currencies` içindeki ilk para birimiyle (dolar) 500'e `duration-hours` (48 saat) boyunca ilana konur. |
| `/ah sell 500 32` | Elindeki yığından sadece 32 adet. |
| `/dmarket sell 40` · `/dmarket sell 40 16` | [Eldeki eşyayı yakutla sat](#donation-market) |
| `/ah bid 1000` | Teklifli açık artırma: başlangıç 1000, `bid-duration-hours` (24 saat) sürer. |

- **Fiyat** `price-limits.<para>.min` ile `max` arasında olmalı (`0` — sınırsız).
- **İlan ücreti** `listing-fee-percent` (varsayılan 0) ilan verirken ve fiyat değişirken ödenir; hazineye gider.
- **Vergi** satıcının parasından [rütbe merdivenine](#auction-ranks) göre alınır.
- **Yasaklı eşyalar** — `blacklist` (ana kaya, bariyerler, komut blokları, spawner'lar vb.). Postayla da gönderilemezler.
- **Büyük ilanlar sohbette:** `announce: true` ve `announce-from: 1000` — 1000 ve üstü bir ilan kendi haritasında duyurulur.

<a id="auction-buying"></a>
### Satın alma ve teklif

`/ah` bulunduğun haritanın pazarını açar. İlanlar ortada, düğmeler çevresinde:

| Nerede | Düğme | Ne yapar |
|---|---|---|
| sol üst | kitap | Nasıl çalışır, vergin ve limitin |
| üst orta | kategori · sıralama · arama | Kategori: hepsi, bloklar, aletler, silahlar, zırh, yiyecek, iksirler, büyülü, diğer (tık — sonraki, sağ tık — önceki). Sıralama: en yeni, en ucuz, en pahalı, yakında bitenler. Arama — adın bir kısmını sohbete yaz; sağ tık — sıfırla. |
| sağ üst | bariyer | Kapat |
| alt | oklar | Sayfalar; Shift+tık — ilk veya son sayfa |
| alt | kafan | İlanlarım |
| alt orta | kağıt | Sayfa ve ilan sayısı; tık — yenile |
| alt | vagon | Posta (bir şey bekliyorsa sandıklı vagon ve yeşil çerçeve) |

- **Sabit fiyat:** ilana tıkla → onayla → para çekilir, eşya envantere gelir (doluysa — postaya). Satıcı parayı hemen, vergi düşülerek alır, çevrimdışı olsa bile.
- **Teklifler:** teklifli bir ilana tıkla — menü sonraki teklifi önerir (`bid-step-percent`, %5 fazla); sağ tık — kendi teklifini sohbete yaz. Teklifin parası tutulur; biri geçerse hemen bir mesajla geri döner.
- **Anti-snipe:** son `anti-snipe-seconds` (60) saniyede verilen teklif açık artırmayı bu kadar uzatır.
- **Açık artırmanın sonu:** kazanan eşyayı o haritanın postasında alır, satıcı vergi düşülmüş parayı. Teklif yoksa — eşya satıcının postasına döner.
- `/ah player <isim>` — bir oyuncunun ilanları, `/ah search <metin>` — ada göre arama.

<a id="auction-my"></a>
### İlanlarım

`/ah my` (veya kafa düğmesi) — tüm haritalardaki bütün ilanların. Tık — ilanı kaldır (eşya postaya gider), Shift+tık — yeni fiyat (yalnızca sabit fiyat). Teklifli ilan kaldırılamaz, fiyatı değişmez.

<a id="auction-ranks"></a>
### Rütbeye göre limit ve vergi

`limits` (aynı anda kaç ilan) ve `tax` (%) izin merdivenleridir. Sadece varsayılanlar değil, her izin ve grup çalışır: birden çok izni olan oyuncu **en yüksek** limiti ve **en düşük** vergiyi alır; `default` diğer herkes içindir.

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
    "group.mycustom": 30     # kendi grubun
  tax:
    default: 5
    "group.vip": 4
    "group.legend": 2
    "group.ultra": 1
```

Noktalı anahtarlar tırnak içinde yazılır. `group.<isim>` LuckPerms grup iznidir; başka herhangi bir izin de olur (`"myserver.trader": 10`).

<a id="mail"></a>
### Posta ve paketler

`/ibmail` (ayrıca `/mail`, `/parcels`) — posta kutusu. Buraya sığmayan alımlar, kaldırılan ve süresi dolan ilanlar, kazanılan açık artırmalar ve paketler gelir. Her eşya bir haritaya aittir: yalnızca orada alınabilir (hub'da nerede beklediğini görürsün). Tık — al, huni — hepsini al, notu sağ tık atar. Girişte oyuncu kaç eşyanın beklediğini görür.

`/ibmail send <oyuncu> [not]` — elindeki eşyayı bulunduğun haritada bir oyuncuya (çevrimdışı da olsa) gönder. `parcels: false` paketleri kapatır.

<a id="auction-admin"></a>
### Yönetici, hologramlar ve NPC'ler

| Komut | Ne yapar |
|---|---|
| `/ah admin list [oyuncu]` | İlanlar (numaralı) |
| `/ah admin remove <id>` | Bir ilanı kaldır: eşya satıcının postasına döner, teklifler iade edilir |
| `/ah admin clear <oyuncu>` | Bir oyuncunun tüm ilanlarını kaldır |

- **Hologram:** `/ibholo create auction` — haritadaki ilanlar, ilanların ve limitin, posta; tık — `/ah`.
- **Düğme / NPC / diğer eklentiler:** eylem `auction` (pazar) veya `mail` (posta): `/ibholo create button auction`, `/ibtrader set <id> action auction`, `/ibe open %player% mail`.
- İlanlar ve posta `auction-data.yml` içinde; para geçmişe `AUCTION_BUY`, `AUCTION_SELL`, `AUCTION_BID`, `AUCTION_REFUND`, `AUCTION_FEE` olarak yazılır.

İzinler: `ibeconomy.auction` (herkes) — `/ah` ve `/ibmail`; `ibeconomy.auction.admin` (op) — `/ah admin`.

| Yer tutucu | Değer |
|---|---|
| `%ibeco_auction_lots%` | Şu anki ilanların |
| `%ibeco_auction_limit%` | İlan limitin |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Postadaki eşyalar · `true`/`false` |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Haritandaki ilanlar · tüm haritalarda |

**Hub'dan başka haritanın açık artırması.** `/ah anarchy`, hologram `/ibholo create auction anarchy`, düğme veya NPC eylemi `auction:anarchy` Anarşi açık artırmasını her yerden açar: Anarşi parasıyla bak, al ve teklif ver; alınanlar Anarşi postasına gelir. İlan yalnızca haritanın kendisinde verilir. Hub'da `/ah` sohbette harita düğmeleri gösterir. Haritalı hologram o haritanın ilanlarını gösterir (`%ibeco_auction_total_anarchy%`), haritasız — hepsini.

**En iyi satıcılar hologramı:** `/ibholo create auction-top anarchy` — bu ay Anarşi'nin en iyi satıcıları (satılan ilanlar), tık — Anarşi açık artırması. Kendi şablonlarında: `{stats:auction-month:5}` veya `{stats:auction-all:10}` (tüm zamanlar).

→ [Ayarlar](CONFIG.tr.md#auction)

<a id="quests"></a>
## 19. Görevler

> [!TIP]
> **Fareyle daha kolay (1.5.7):** `/ibe editor` → "Görevler, işler, ödüller" → Görevler. [Adım adım](#editor-rewards).

`/quests` (ayrıca `/tasks`) — her gün oyuncu `game/quests.yml` havuzundan `daily-count` (3) görev ve her hafta `weekly-count` (2) görev alır. Her oyuncunun kendi seti vardır; gün ya da hafta boyunca değişmez. Biten görev hemen öder: yapıldığı haritada para, komutlar ve sezon kartı XP'si.

| Tür | Sayılan | `filter` |
|---|---|---|
| `sell-money` | `/sell` ile kazanılan para | — |
| `sell-items` | `/sell` ile satılan eşyalar | — |
| `mine` | kazılan maden (para veren bloklar) | malzeme, örn. `DIAMOND` (her elmas madeni) |
| `kill` | öldürülen yaratıklar (para verenler) | yaratık, örn. `ZOMBIE` |
| `case-open` | açılan kasalar | kasa id'si |
| `auction-sell` · `auction-buy` | açık artırmada satılan · alınan | — |
| `casino-play` · `casino-win` | oynanan · kazanılan kumarhane turları | oyun: `crash`, `mines`… |
| `daily` | alınan günlük ödül | — |
| `chop` · `auction-lot` · `helper` · `job-join` · `clan-join` · `privat-place` · `shop-buy` · `kit` · `menu` · `bank` · `pay` · `order` · `realty` · `map-visit` (1.5.7) | [Ne yapılacak](#newbie-path) | — |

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
      name: "8 elmas kaz"     # veya lang'den {t:anahtar}
      icon: DIAMOND
      maps: [anarchy, survival] # boş — her harita
      reward:
        money: 400            # yapıldığı haritada
        currency: ""          # "" — quests.currency veya ana para
        xp: 25                # sezon kartı XP'si
        commands: ["ibcase givekey %player% rare 1"]
```

- Görevler `disabled-maps` (hub) üzerinde ve kendi `maps` dışında sayılmaz.
- Menü ilerleme çubuklarını, ödülleri ve yeni görevlerin ne zaman geleceğini gösterir; yıldız düğmesi [sezon kartını](#season-pass) açar.
- Hologram `/ibholo create quests`, düğme veya NPC eylemi `quests`.
- Para geçmişe `QUEST` olarak yazılır. İzin `ibeconomy.quests` (herkes).

| Yer tutucu | Değer |
|---|---|
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` | Günlük yapılan · verilen |
| `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Haftalık yapılan · verilen |

**Her haritanın kendi görevleri var.** Oyuncunun her haritada ayrı seti ve ilerlemesi olur: Anarşi görevleri yalnızca Anarşi'de sayılır, para Anarşi'de ödenir. `quests.maps` — görevli haritalar (boş — hepsi), `disabled-maps` — görevsiz (hub). `maps:` olan görev yalnızca o haritalarda verilir. `/quests anarchy`, hologram `/ibholo create quests anarchy` veya `quests:anarchy` eylemi haritanın görevlerini hub'dan açar; hub'da `/quests` harita düğmeleri sunar. Yer tutucular sonda harita alır: `%ibeco_quests_daily_done_anarchy%`, `%ibeco_quests_map%` — harita adı.

**Görevlerde en iyiler hologramı:** `/ibholo create quests-top anarchy` — bu ay Anarşi'de en çok görev yapan, tık — Anarşi görevleri. Kendi şablonlarında: `{stats:quests-month:5}` veya `{stats:quests-all:10}` (tüm zamanlar). Haritasız hologram durduğu haritayı gösterir.

→ [Ayarlar](CONFIG.tr.md#quests)

<a id="season-pass"></a>
## 20. Sezon kartı

`/pass` (ayrıca `/battlepass`) — görev XP'si kartın seviyesini yükseltir: her `xp-per-level` (100) XP bir seviye. Her seviyede iki ödül var: herkes için **ücretsiz** ve `premium-permission` iznine sahip oyuncular için **premium** (`group.vip` — VIP ve onu miras alan her rütbe). Bir sezon bir ay sürer (`reset: monthly`, ayrıca `weekly` veya `never`); sonra XP ve alınan ödüller sıfırdan başlar.

**Oyuncu kartı adım adım nasıl yükseltir:**
1. Haritada görev yapar (`/quests`): her görev kart XP'si verir (`reward.xp`), `quest-xp-multiplier` olan bir etkinlik daha fazlasını verir.
2. Her `xp-per-level` XP yeni bir seviyedir; menü ve hologram seviyeyi ve XP'yi gösterir.
3. `/pass` açar (veya görev menüsündeki yıldızı) ve ulaşılan ödüle tıklar. Ücretsiz ödül herkes içindir, premium yalnızca `premium-permission` ile: diğerleri onu kilitli görür ve sezon sürdükçe rütbe aldıktan sonra alabilir.
4. Her ödül sezonda bir kez alınır. Yeni sezonda XP ve alınan ödüller sıfırdan başlar.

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

- Bir ödül: `money` + `currency` (`""` — ana para), `commands` (konsol, `%player%`), `text` (menüde nasıl görüneceği, `{t:anahtar}` ve `{key:<kasa>}` çalışır), `icon`.
- Ödüller menüde tıklanarak alınır. Paranın nereye gideceği `pass.mode` ayarına bağlıdır (aşağıda).
- `/pass addxp <oyuncu> <xp>` — XP ver (yönetici; örn. bir mağaza ürününden veya oy eklentisinden).
- Hologram `/ibholo create pass`, düğme veya NPC eylemi `pass`. Para geçmişe `PASS` olarak yazılır.

İzinler: `ibeconomy.pass` (herkes), `ibeconomy.pass.admin` (op).

| Yer tutucu | Değer |
|---|---|
| `%ibeco_pass_level%` · `%ibeco_pass_max%` | Seviye · son seviye |
| `%ibeco_pass_xp%` | Bu sezonun XP'si |
| `%ibeco_pass_season%` | Sezon (`2026-12`) |

**Harita başına veya sunucuya bir tane** (`pass.mode`):

- `per-map` (varsayılan) — `pass.maps` içindeki her haritanın (boş — `disabled-maps` hariç hepsi) kendi kartı var: kendi XP'si (yalnızca o haritanın görevlerinden), kendi alınan ödülleri, o haritanın parası. Yalnızca Anarşi'de — `maps: [anarchy]`. Harita için kendi ödüller: `map-levels.anarchy.<seviye>.free/premium` (yoksa ortak `levels`).
- `server` — tek kart: herhangi bir haritadaki görevlerden XP; para oyuncunun ödüle tıkladığı haritaya gider, hub'da sohbet düğmesiyle harita seçer.

`/pass anarchy`, hologram `/ibholo create pass anarchy` veya `pass:anarchy` eylemi haritanın kartını hub'dan açar. `/pass addxp <oyuncu> <xp> [harita]` — haritasız, oyuncunun şu anki haritası. Yer tutucular sonda harita alır: `%ibeco_pass_level_anarchy%`, `%ibeco_pass_map%`.

<p align="center"><a href="images/gallery/1.4.0-quests-pass-events.png"><img src="images/gallery/1.4.0-quests-pass-events.png" width="720"></a><br><sub>Bir haritanın görevleri ve sezon kartı · etkinlik listesi menüde ve sohbette</sub></p>

→ [Ayarlar](CONFIG.tr.md#season-pass)

<a id="economy-events"></a>
## 21. Ekonomi etkinlikleri

Takvime göre etkinlikler: belirli gün ve saatlerde çarpanlar çalışır. Başlangıç ve bitiş sohbette duyurulur. `economy/economy-events.yml` içindeki örnekler kapalıdır — istediklerini aç.

| Etkinlik ayarı | Ne yapar |
|---|---|
| `days` | `[SAT, SUN]`, `[FRI]`… boş — her gün |
| `from` · `to` | `"18:00"` · `"22:00"` (sunucu saati; `"22:00"`–`"02:00"` gece yarısını geçer) |
| `earnings-multiplier` | yaratık ve maden parası ×N |
| `sell-multiplier` | `/sell` fiyatları ×N |
| `quest-xp-multiplier` | görevlerden kart XP'si ×N |
| `shop-discount` | bağış mağazasında % indirim (oyuncunun en büyük indirimi geçerli) |
| `casino-edge-minus` | kumarhanenin avantajı o kadar % düşer ("mutlu saat") |
| `maps` | yalnızca bu haritalar; boş — hepsi |

```yaml
# plugins/IBEconomy/economy/economy-events.yml
economy-events:
  list:
    double-weekend:
      enabled: true
      name: "Çifte hafta sonu"
      days: [SAT, SUN]
      from: "00:00"
      to: "23:59"
      earnings-multiplier: 2
      quest-xp-multiplier: 2
    friday-sale:
      enabled: true
      name: "Cuma indirimi"
      days: [FRI]
      from: "18:00"
      to: "22:00"
      shop-discount: 20
```

Hologram `/ibholo create eco-event` — süren etkinlik ve süresi ya da sıradaki.

| Yer tutucu | Değer |
|---|---|
| `%ibeco_event_active%` · `%ibeco_event_on%` | Süren etkinlik (yoksa boş) · `true`/`false` |
| `%ibeco_event_left%` | Bitişine kalan süre |
| `%ibeco_event_next%` · `%ibeco_event_next_in%` | Sıradaki etkinlik · ona kalan süre |

**Etkinlik listesi:** `/events` (`/ecoevents`, izin `ibeconomy.events`), `eco-event` hologramına tık veya `events` eylemi tüm etkinlikleri gösterir: hangisi sürüyor ve ne kadar kaldı, günler, saatler, haritalar ve bonuslar. `economy-events.click: chat` — sohbette, `menu` — simgeli menü.

<p align="center"><a href="images/gallery/1.4.0-holograms.png"><img src="images/gallery/1.4.0-holograms.png" width="720"></a><br><sub>Hologramlar: iki haritanın açık artırması, sezon kartı, görevler, ekonomi etkinliği, ayın en iyi görevcileri ve satıcıları</sub></p>

→ [Ayarlar](CONFIG.tr.md#economy-events)

<a id="main-menu"></a>
## 22. Ana menü

`/ibmenu` tüm özellikleri tek pencerede açar: banka, vadeli mevduat, para gönderme, geçmiş, mağaza, açık artırma, görevler, sezon kartı, kumarhane, top, günlük ödül, posta, emlak, döviz, kelle ödülleri, piyango. Üstte bakiye ve harita görünür; kapalı özelliklerin düğmeleri gizlenir. Menüde ayrıca: sigorta, ortak hesaplar, hedefler, /sell, etkinlikler, haritalar arası para, davetler, top ödülleri, şöhret salonu.

<p align="center"><a href="images/gallery/1.5.2-ibmenu.png"><img src="images/gallery/1.5.2-ibmenu.png" alt="/ibmenu menüsü, iki sayfa" width="800"></a><br><sub><code>/ibmenu</code> menüsü, iki sayfa</sub></p>

**Oyuncular ne görür**
- **Sunucu ve istemci 1.21.6 veya daha yeni** — düğmeleri sütunlarda olan gerçek bir Minecraft penceresi (diyalog). **Para gönder** «Oyuncu adı» ve «Miktar» alanları ve **Onayla** düğmesi olan bir form açar. Kaynak paketi gerekmez.
- **Diğerleri** — 1.21.6 altı sunucu, ViaVersion ile eski istemci, Bedrock oyuncusu — aynı düğmelerle sandık menüsü alır. Alanlı bir düğme komutu sohbet satırına koyar.
- Paper, Purpur, Folia, Spigot ve hibritlerde (Youer, Mohist, Arclight) çalışır: pencere vanilla `/dialog` komutuyla açılır.

**Özellik pencereleri.** 1.21.6+ sürümde düğmeler pencere de açar: **banka** (seviye, birikim, faiz, miktar alanıyla yatır / çek, hepsi, seviye yükselt), **mevduat** (planlar, aç — listeden plan ve miktar, kapat), **döviz** (listeden çift ve miktar), **piyango**, **sigorta**, **kelle ödülleri**, **ortak hesaplar**, **hedefler**, **günlük ödül**, **top**. `/bank` de banka penceresini açar. Eşyalı ekranlar sandık kalır. `menu.dialog-screens: false` — eski menüler.

**Yönetici bölümü** — `/ibmenu admin` veya alttaki **Yönetim** düğmesi (`ibeconomy.menu.admin` yetkisi, OP'lerde var): oyuncular, para ver / al / ayarla (form), oyuncu geçmişi, hazine, hologramlar, tüccarlar, yedek, güncellemeler, yenileme. Her düğme ayrıca kendi yetkisini ister.

**"Geri" düğmesi (1.5.4).** Her sandık penceresinin altında tek düğme vardır: adım adım önceki pencereye. Komutla ya da NPC ile açıldıysa bu haritanın ana menüsüne, yoksa hub menüsüne. Yönetici pencerelerinden yönetici bölümüne. Kapatmak: `menu.home-button: false`.

**Düğme sırası ve sayfalar (1.4.5).** Yuva numarası yoktur: düğmeler `menu.buttons` (ve `menu.admin.buttons`) sırasını izler, gizli olanlar yer kaplamaz. Düğmeniz üçüncü olsun mu? Listede üçüncü sıraya yazın. Diyalog penceresi tüm düğmeleri gösterir ve kaydırılır. Sandık sayfa başına 28 düğme gösterir (7’li 4 sıra); daha fazlası olunca sayfalar çıkar: sol altta «← Önceki sayfa», sağ altta «Sonraki sayfa →», başlıkta sayfa numarası. 28 veya daha az düğmede ok yoktur. Örnek: 25 standart + 5 kendi düğmeniz = 30 → 1. sayfada 28, 2. sayfada 2.

**Yönetici düğmeleri ve yetkiler.** Önce `ibeconomy.menu.admin` gerekir (yoksa **Yönetim** düğmesi olmaz ve `/ibmenu admin` açılmaz), sonra her düğmenin kendi yetkisi vardır — yetki yoksa düğme yok. `ibeconomy.admin` hepsini içerir (OP gibi).

| Düğme | Yetki |
|---|---|
| Oyuncular, Yedek, Güncellemeleri denetle, Yapılandırmayı yenile | `ibeconomy.admin` |
| Ver, Al, Bakiyeyi ayarla | `ibeconomy.eco` |
| Oyuncu geçmişi | `ibeconomy.eco.history` |
| Hazine | `ibeconomy.treasury` |
| Hologramlar | `ibeconomy.holo` |
| Tüccarlar | `ibeconomy.trader.admin` |

Örnek: yalnızca para verip geçmişi görebilen bir moderatör (LuckPerms):
```
/lp group moder permission set ibeconomy.menu.admin true
/lp group moder permission set ibeconomy.eco true
/lp group moder permission set ibeconomy.eco.history true
```
**Yönetim**'i görür, içinde yalnızca Ver / Al / Bakiyeyi ayarla ve Oyuncu geçmişi olur. Kendin denemek için OP'yi kaldır (konsolda `deop <ad>`) ve kendine yetkileri ver. Düğmenin yetkisi `menu.admin.buttons.<düğme>.permission` içinde değişir.

**Kendi düğmeleriniz** — `interface/menu.yml` → `menu.buttons` (ve `menu.admin.buttons`):
```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  buttons:
    spawn:
      command: "spawn"
      icon: COMPASS
      title: "&aSpawn'a git"
    gift:
      command: "pay {player} {amount}"
      inputs: [player, amount]
      title: "&dPara hediye et"
```

**Yalnızca VIP'lere düğmeler** — düğmeye `permission` ekleyin (ör. `permission: "group.vip"`, LuckPerms ile verin: `/lp group vip permission set group.vip true`): yetkisi olmayan düğmeyi ne pencerede ne sandıkta görür. Diğer eklentilerin NPC'leri (Citizens, ZNPCs...) menüyü `ibe open %player% menu` konsol komutuyla açar.
`action` — herhangi bir tıklama eylemi (hologramlardaki gibi), `command` — oyuncu komutu, `inputs` — pencere alanları. `style: chest` — herkese sandık. Hologram, tüccar veya NPC menüyü `menu` eylemiyle açar. Kaynak paketi isteğe bağlıdır.

**Pencere mi sandık mı?** 1.5.5'ten beri tüm menüler normal sandıktır: `menu.style: chest`. Minecraft iletişim pencerelerini (1.21.6+) istersen `menu.style: auto` ya da `/ibe editor` → «İletişim pencereleri».

**Tek dünyalı yeni sunucu.** Eklentiyi yeni kurdun ve yalnızca `world` var: 9. yuvadaki saat ve `/ibm` hub menüsünü açar, içindeki ANARCHY ve SURVIVAL bu haritaların menülerini açar; `/shop`, `/ibkit`, `/storage`, `/smith` de her şeye bakabilmen için kendi dünyanda çalışır. Sohbet haritanın henüz olmadığını yazar. Hazır olunca:

1. Dünyaları oluştur, örn. `/mv create survival normal` (Multiverse eklentisi).
2. `config.yml` içindeki `world-groups` bölümüne yaz: `survival: [survival, survival_nether, survival_the_end]`.
3. Haritalarının adı başkaysa `menus/survival.yml`, `menus/anarchy.yml`, `shops/server-shops.yml` dosyalarının `maps:` satırına yaz.
4. `/ibe reload`. Artık her şey yalnızca kendi haritasında çalışır.

Tek dünya mı kalacak? Onu `menus/survival.yml` ve Survival mağazasının `maps` satırına yaz: `maps: [world]`. Önizleme gerekmiyorsa `menu.one-world-preview: false`.

Daha kısa mı? `menu.command: menu` veya `menu.aliases: [menu, m]` — o zaman `/menu` da çalışır (başka eklenti kullanmıyorsa).

→ [Ayarlar](CONFIG.tr.md#main-menu)


---

<a id="custom-menus"></a>
## 23. Özel menüler (DeluxeMenus yerine)

> [!TIP]
> **Fareyle daha kolay (1.5.7):** `/ibe editor` → "Menüler". [Adım adım](#editor-menus).

Özel menüler kendin çizdiğin sandık pencereleridir: hangi eşya hangi yuvada, ne yazıyor, tıklayınca ne oluyor. Artık DeluxeMenus gerekmez — **onun dosyaları burada olduğu gibi çalışır**.

**Nerede durur.** `plugins/IBEconomy/menus/` klasöründe. Bir dosya = bir menü, menü adı = dosya adı: `menus/donate.yml` → `donate` menüsü. Alt klasörler de olur: `menus/shop/ores.yml` → `ores` menüsü. 1.4.5'in ilk açılışında dört hazır menü gelir:

| Dosya | Ne | Nasıl açılır |
|---|---|---|
| `hub.yml` | Hub menüsü: VIRUS, OLD, PARTY GAMES örnektir; adları ve dünyaları değiştir ya da blokları sil; ANARCHY ve SURVIVAL [sunucu seçimini](#map-menus) açar. Hub'daki saat açar. | `/hubmenu` |
| `shop-example.yml` | 2 sayfalık mağaza örneği: madenler, yiyecek, yakutla satılan bir eşya. | `/ibmenus open shop-example` |
| `example.yml` | **Bir ders kitabı**: her seçenek İngilizce ve Rusça açıklamalı. Buradan başla. | `/ibexample` |

**Hazır menüler senin şablonlarındır.** Eklenti onları `menus/` içine bir kez koyar; sonra normal dosyalardır — istediğin gibi değiştir. Her değişiklikten sonra — `/ibmenus reload`.
- **Düğme kaldır** — bloğunu tümüyle sil: düğme adının satırı (ör. `lottery:`) ve altındaki girintili satırlar.
- **Taşı** — `slot:` değiştir (0–53, üst sıra 0–8).
- **Metni değiştir** — `{t:anahtar}` yerine kendi metnini yaz ya da anahtarı `lang/<dil>.yml` içinde değiştir.
- **Simgeyi değiştir** — `material: DIAMOND` ya da `basehead-...` kafa.
- **Düğme ekle** — birini kopyala, yeni ad ve boş `slot` ver.
- **Kendi menün** — `menus/` içinde yeni dosya (adımlar aşağıda) ya da `example.yml` kopyası.

**Eklenti hazır menüleri nasıl izler (`menus/.installed` dosyası).** Servis listesidir, dokunma. **Değiştirmediğin** menü eklentiyle kendiliğinden güncellenir; **değiştirdiğine** bir daha dokunulmaz; **sildiğin** geri gelmez. Fabrika haline dön: dosyayı ve `.installed` içindeki satırını sil, sonra `/ibmenus reload`.

**Menü ve düğme izinleri (LuckPerms ya da herhangi bir izin eklentisi).**
- **Tüm menü** — menü dosyasında `permission: menu.vip`: yalnızca bu izni olan açabilir (`/lp group vip permission set menu.vip true`). `permission-message` — kendi ret metnin.
- **Tek düğme** — düğmede `permission:`: yalnızca izinliler görür. `!` ile tersi, yalnızca izni **olmayanlar**.
- **Koşullar** — paraya, eşyaya, XP'ye, placeholder'lara göre düğmeyi göster, tıklamaya ya da açmaya izin ver.
- Adminler her menüyü `/ibmenus open <menü> [oyuncu]` ile açar (`ibeconomy.menus.admin`).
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

**Komutlar**

| Komut | Ne yapar | İzin |
|---|---|---|
| `/ibmenus open <menü>` | menüyü kendine aç | menünün kendi `permission:` izni |
| `/ibmenus open <menü> <oyuncu>` | menüyü bir oyuncuya aç (konsol, başka eklentilerin NPC'leri) | `ibeconomy.menus.admin` |
| `/ibmenus list` | menüler ve komutları | `ibeconomy.menus.admin` |
| `/ibmenus reload` | düzenlemeden sonra dosyaları yeniden yükle (yeni komutları da kaydeder) | `ibeconomy.menus.admin` |

Hologram, tüccar NPC, `/ibmenu` düğmesi: `open:<menü>` eylemi — ör. `/ibholo set welcome click open:hub`, `/ibtrader set bob action open:donate`. Citizens NPC'leri: konsol komutu `ibmenus open donate %player%`.

**Adım 1. Boş menü.** `menus/donate.yml` oluştur:
```yaml
command: donate            # /donate opens the menu (a list works too: [donate, d])
title: "&6&lDonate"        # window title: &colours, &#FF8800, <gradient:#ff0000:#ffff00>text</gradient>
rows: 3                    # 1-6 rows (or size: 27)
frame: ORANGE_STAINED_GLASS_PANE   # a frame around the edges (or "" — none)
items: {}
```
`/ibmenus reload` yaz, sonra `/donate` — çerçeveli boş bir pencere açılır.

**Adım 2. Bir düğme.** Yuvalar sıfırdan sayılır: üst sıra 0–8, ikinci 9–17, üçüncü 18–26 ve böyle 53'e kadar.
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
Yakut yetmezse oyuncu bir mesaj alır, hiçbir şey çalışmaz.

**Farklı tıklamalar.** `actions:` içinde `left`, `right`, `shift-left`, `shift-right`, `middle` (tekerlek) ve `any` (geri kalan her şey):
```yaml
  warp:
    slot: 11
    material: COMPASS
    name: "&aTeleports"
    actions:
      left: ["[player] spawn", "[close]"]
      right: ["[open] warps"]
```

**Tüm eylemler**

| Eylem | Ne yapar |
|---|---|
| `[player] komut` | oyuncu olarak komut |
| `[console] komut` | konsol olarak komut (`%player%` — ad) |
| `[message] metin` · `[broadcast] metin` | oyuncuya · herkese mesaj |
| `[actionbar] metin` · `[title] başlık;alt başlık` | hotbar üstünde · ekranda yazı |
| `[sound] SES [ses düzeyi] [perde]` | bir ses (`UI_BUTTON_CLICK`, `ENTITY_PLAYER_LEVELUP`...) |
| `[open] menü` | başka menü aç (DeluxeMenus'taki `[openguimenu]` ile aynı) |
| `[back]` | gelinen menüye dön |
| `[next-page]` · `[prev-page]` | sonraki · önceki sayfa |
| `[close]` · `[refresh]` | kapat · yeniden çiz (bakiyeleri yenile) |
| `[action] eylem` | herhangi bir IB Economy eylemi: `bank`, `pay`, `history`, `auction`, `mail`, `jobs`, `boosters`, `daily`, `quests`, `pass`, `top`, `casino:crash`, `case:donate`, `trader:<id>`, `job:<meslek>`, `menu`... |
| `[takemoney] 500 [para] [harita]` · `[givemoney] 500 [para] [harita]` | para al · ver (para birimi yoksa ana para, harita yoksa oyuncunun haritası) |
| `[giveexp] 100` · `[takeexp] 5L` | deneyim (`L` — seviye) |
| `[chat] metin` | oyuncu sohbete yazar |

Eylemin önüne `<delay=20>` (20 tick = 1 saniye bekle) ve `<chance=50>` (%50 şansla çalışır) koyabilirsin: `"<delay=40><chance=10>[givemoney] 1000"`.

**Yer tutucular.** Adlarda, açıklamalarda ve eylemlerde `%player%` ve tüm PlaceholderAPI yer tutucuları çalışır. Bizim `%ibeco_…%` **PlaceholderAPI olmadan da** çalışır: `%ibeco_balances%`, `%ibeco_balance_rubies_formatted%`, `%ibeco_daily_streak%`, `%ibeco_jobs%`, `%ibeco_booster%`... `{t:anahtar}` metinleri oyuncunun dilinde `lang/<dil>.yml` dosyasından gelir — tek menü aynı anda 10 dilde. `update-interval: 10` — pencereyi her 10 saniyede yeniden çiz.

**Eşyalar ve kafalar**
- `material: DIAMOND` — herhangi bir eşya; `amount: 16` — adet.
- `head-self` — oyuncunun kendi kafası **kendi skin'iyle** (çevrimdışı sunucuda da), `head-Notch` — ada göre, `basehead-<base64>` — kafa sitesinden (minecraft-heads.com, «Value» alanı), `texture-<id>` — doku kimliğiyle.
- `enchantments: ["sharpness;5"]`, `glow: true`, `hide-attributes: true`, `hide-flags: true`, `model-data: 1001` (CustomModelData), `item-model: "mypack:coin"` (1.21.4+).
- `slots: [0, 8, "45-53"]` — tek simge birçok yuvada (çerçeveler, şeritler).

**Düğmeyi kim görür**
- `permission: group.vip` — yalnız izinle; `permission: "!group.vip"` — yalnız izin **yoksa** (ör. satın alınca kaybolan «VIP al» düğmesi).
- `feature: jobs` — yalnız o IB Economy özelliği config.yml'de açıksa.
- Bir yuvada iki simge — uyan ilki gösterilir, sırayı `priority` belirler (küçük — önce). `example.yml` içindeki `daily-ready` ve `daily-wait`e bak.

**Koşullar (DeluxeMenus gibi).** `view-requirement` — simge gösterilsin mi, `click-requirement` (veya `left-click-requirement`...) — tıklanabilir mi, `open-requirement` — menü açılabilir mi:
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
Türler: `has permission`, `has money` (`amount`, `currency`), `has item` (`material`, `amount`), `has exp` (`amount`, `level: true`), `string equals`, `string equals ignorecase`, `string contains`, `regex matches`, karşılaştırmalar `>=` `<=` `==` `!=` `>` `<` (`input` ve `output` alanları). Türün önüne `!` tersine çevirir: `"!has permission"`. `deny-commands` — reddedilince, `success-commands` — başarılıysa, `optional: true`, `minimum-requirements: 2`.

**Mağaza eşyaları.** `shop:` bölümü olan simge kendiliğinden ürüne dönüşür — fiyat satırları açıklamaya kendisi eklenir:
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
Sol tık — 1 al, Shift+sol — bir yığın al (`stack`, varsayılan 64), sağ tık — 1 sat, Shift+sağ — bir yığın sat, orta tık — envanterdeki **hepsini** sat. `buy: 0` — satılmaz, `sell: 0` — alınmaz. Para oyuncunun haritasının parası ya da ortak bakiyedir (yakut). Adlı veya büyülü eşyalar alınmaz.

**Değişken fiyatlar** (`custom-menus.dynamic-prices.enabled: true`): her `step` (64) alınan adette fiyat `change-percent` (%5) artar, en fazla `max-percent` (%200); her 64 satılanda düşer, en az `min-percent` (%50). Her saat `recover-percent-per-hour` (%10) geri döner. Açıklamada «▲ Fiyat +10% (çok alınıyor)» görünür. `per-map: true` — her haritanın kendi fiyatı.

**Sayfalar.** `page: 2` olan simge 2. sayfadadır, `page: 0` — tüm sayfalarda. Sayfa düğmeleri `[prev-page]` ve `[next-page]` kullanır. Başlıkta `{page}` ve `{pages}`. Hazır örnek — `shop-example.yml`.

**DeluxeMenus'tan geçiş — 3 adım**
1. `plugins/DeluxeMenus/gui_menus/` içindeki dosyaları `plugins/IBEconomy/menus/` içine kopyala.
2. DeluxeMenus'u kaldır (yoksa ikisi de aynı komutları ister) ve yeniden başlat (veya `/ibmenus reload`).
3. Menüleri alışık olduğun komutlarla aç (`open_command`). Desteklenen: `menu_title`, `open_command`, `size`, `items`, `material` (ve `basehead-`), `slot`/`slots`, `display_name`, `lore`, `left_click_commands`, `right_click_commands`, `shift_*`, `middle_click_commands`, `*_requirement`, `view_requirement`, `open_requirement`, `priority`, `[player]`, `[console]`, `[message]`, `[openguimenu]`, `[close]`, `[refresh]`, `[sound]`, `[takemoney]`, `[givemoney]`, `<delay=>`. 1.4.6'dan beri `args` ve `[connect]` da çalışır. Desteklenmeyen: yalnızca `javascript` koşulları — normal koşullarla değiştir. İpucu: `[takemoney]`/`[console] give`/`checkitem` ile yapılmış «alıcıları» `shop: {buy, sell}` ile değiştir — 60 satır yerine 1.

**NPC'siz alıcılar.** `trader:<şablon>` eylemi bir tüccar şablonunun mağazasını NPC olmadan, oyuncunun haritasında, menüden açar: `[action] trader:ore-buyer`, `trader:farmer`, `trader:fisher`, `trader:hunter`, `trader:lumberjack`, `trader:blacksmith`. Fiyatlar ve ürünler `shops/traders-templates.yml`den.

**Geri, komut kontrolü ve hazır menü güncellemeleri.** `[back]` geldiğin menüye döner, sayfa çevirdikten sonra da; komutla açıldıysa Ana menüye (haritanın menüsü ya da ekonomi menüsü). `type: has command` + `command: hub` koşulu düğmeyi yalnızca sunucuda o komut varsa gösterir — örneğin warp düğmesini yalnızca `/warp` varsa göstermek için.

**Başka eklenti olmadan spawn, hub ve dünyalar.** `[action] spawn` — varsa `/spawn` komutu (CMI, EssentialsX), yoksa mevcut dünyanın doğma noktası (`/setworldspawn`). `[action] hub` — varsa `/hub`, yoksa `menu.hub-world` dünyasına ışınlanma (varsayılan `hub`, büyük/küçük harf fark etmez). `[action] world:survival` — herhangi bir dünyaya; `hub.yml` düğmeleri böyle çalışır. Komut yoksa adminler sohbette ipucu görür. Düzenlemediğin hazır menüler eklentiyle güncellenir; düzenlenen ve silinenlere dokunulmaz. `example` ve `shop-example` yalnızca adminlere açılır (`ibeconomy.menus.admin`).

**Menü argümanları (1.4.6) — on menü yerine bir menü.** Argüman, oyuncunun menü komutundan sonra yazdığı kelimedir. Menüde `{ad}` yerine geçer: başlık, düğme adları ve açıklamaları, eylemler ve koşullar. Bir dosya birçok aynı menüye hizmet eder: `/shop ore-buyer`, `/shop farmer`.
- `args: [category]` — argüman adları. `/shop farmer` → `{category}` = `farmer`.
- Birden çok: `args: [target, amount]` → `/gift Steve 100`. Sonuncusu satırın kalanını alır.
- Kelime eksikse oyuncu doğru kullanımı görür; `args-usage-message` — kendi mesajın.
- Argümanla aç: `[open] shop farmer`, hologram ya da NPC'de `open:shop farmer`, menü eşyasında `open: shop farmer`, `/ibmenus open shop <oyuncu|-> farmer`.
- Sayfalar ve `[back]` argümanları hatırlar. Bir argümana `player` deme — `{player}` zaten oyuncu adıdır.
- **Dikkat:** oyuncu her şeyi yazabilir. `[console]` içinde argümanı yalnızca admin menülerinde kullan ya da koşulla kontrol et (`regex matches`).

Örnek 1 — tüm alıcılar için tek mağaza:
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

Örnek 2 — iki argümanlı menü (yalnızca adminler):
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

**Ağdaki başka bir sunucuya (1.4.6).** Menüde `[connect] lobby` (ya da hologram, NPC, menü eşyasında `connect:lobby` eylemi) oyuncuyu BungeeCord veya Velocity ağındaki `lobby` sunucusuna gönderir. Ayar gerekmez.

**Örnek: spawn'da menü açan NPC'ler.** Spawn çevresinde üç NPC: zombi warp menüsünü (`menus/warps.yml`), creeper ana menüyü (`main`), köylü mağazayı (`menus/shop.yml`) açar.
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
- NPC'nin yerine dur ve spawn merkezine bak — NPC de oraya bakar. `look off` — başını çevirmez.
- Taşımak: `/ibtrader move <id>`. Fazla ipucu — `/ibtrader set <id> hint off`.
- Oyuncu skinli NPC — Citizens ya da FancyNpcs, tıklama komutu `ibmenus open shop <p>` (Citizens; FancyNpcs: `{player}`).
- NPC yerine hologram: `/ibholo set <ad> click open:shop`; tıklamayla kit: `action kit:daily`.

**Bedrock.** Bedrock oyuncuları (Geyser) aynı menüleri düğmeli form olarak görür.

**Ekonomi için bir menü, her harita için bir menü.** 1.5.4'ten beri ortak "Ana menü" (`menus/main.yml`) yok. `/ibmenu` — tüm ekonomi özellikleri. `/ibm` — bulunduğun haritanın menüsü (Anarşi, Hayatta Kalma ya da `hand-item: true` olan kendi menün); yoksa hub menüsü. Eski `main.yml` dosyan `menus/before-1.5.4/` içinde: geri istersen başka adla, örneğin `my.yml`, `menus/` klasörüne taşı ve `config.yml` içine `home-menu: my` yaz. `[open] main` düğmeleri çalışmaya devam eder: haritanın ya da hub'ın menüsünü açar.

**Yalnız bazı dünyalarda görünen düğme.** Düğmede `worlds: [anarchy, anarchy_nether]` — yalnız orada görünür; `if-world: anarchy_hub` — yalnız böyle bir dünya varsa. İki düğme aynı yuvada olabilir: `priority` değeri küçük olan görünür. `[action] world:anarchy_hub 5` — 5 saniye durunca ışınlar; hareket ya da hasar iptal eder.

**Hub ve para.** Kazanç olmayan haritalarda (`no-income-maps`, genelde hub) menüler o haritanın parasını ödemez: haritasız `[givemoney]` ve `shop:` ürünlerini satmak «burada kazanılamaz» der. Belirli bir harita için: `[givemoney] 100 dollars virus`.

**Oyuncunun dilinde adlar.** Menüye `{t:anahtar}` yaz — metin `lang/<dil>.yml`den gelir. Hazır anahtarlar: `cmx-main`, `cmx-classic`, `cmx-title-modes`, `cmx-title-hub`, `cmx-title-survival`, `cmx-title-anarchy`, `cmx-title-map`, `cmx-title-warps`, `cmx-shop`, `cmx-spawn`, `cmx-hub`, `cmx-rtp`, `cmx-go-world`, `cmx-click-go`, `cmx-back`, `cmx-close`... (tam liste `lang/tr.yml` sonunda, `cmx-` satırları).

→ [Ayarlar](CONFIG.tr.md#custom-menus)

<a id="jobs"></a>
## 24. Meslekler

> [!TIP]
> **Fareyle daha kolay (1.5.7):** `/ibe editor` → "Görevler, işler, ödüller" → İşler. [Adım adım](#editor-rewards).

Oyuncu bir işe girer ve normal oynayarak para ve meslek deneyimi kazanır: ağaç keser, kazar, hasat eder, avlanır, balık tutar. Seviye arttıkça ödeme artar.

**Hazır meslekler**

| Meslek | Ödenen iş | Örnek |
|---|---|---|
| Oduncu (`woodcutter`) | kütük, sap, odun kırmak | meşe 1.5$ |
| Madenci (`miner`) | taş, derin kayrak, tüm cevherler | elmas cevheri 20$, derin 25$, kadim kalıntı 50$ |
| Çiftçi (`farmer`) | **olgun** ürün hasadı: buğday, havuç, patates, pancar, nether siğili, kakao, balkabağı, karpuz, şeker kamışı | balkabağı 1.5$ |
| Avcı (`hunter`) | düşman yaratık öldürmek | enderman 8$, çağırıcı 25$, diğerleri 1$ |
| Balıkçı (`fisher`) | oltayla balık tutmak | tropikal balık 12$ |
| İnşaatçı (`builder`) (1.5.4) | Tahta, tuğla, cam ve betonla inşa et. Aynı yer yalnızca bir kez öder. | `BRICKS` 0.3$ |
| Toprakçı (`terraformer`) (1.5.4) | Toprak, kum, çakıl ve kil kaz. | `CLAY` 0.6$ |
| Silah ustası (`weaponsmith`) (1.5.4) | Kılıç, yay, alet ve zırh üret. | `DIAMOND_SWORD` 12$ |
| Büyücü (`enchanter`) (1.5.4) | Büyü masasında eşya büyüle. Ne kadar çok seviye isterse o kadar çok kazanç. | 1 seviye 0.4$ |

**Oyuncu nasıl işe girer**
- `/jobs` — meslek menüsü: ne kadar ödüyor, seviyen. **Sol tık** — gir, kendi mesleğine **sağ tık** — ayrıl.
- `/jobs join miner`, `/jobs quit miner`.
- **Bir NPC'de.** Yönetici bir işveren koyar (yerinde durarak): `/ibtrader create forester job-woodcutter` (ayrıca `job-miner`, `job-farmer`, `job-hunter`, `job-fisher`, `job-builder`, `job-terraformer`, `job-weaponsmith`, `job-enchanter`). Oyuncu NPC'ye tıklar — işe girdi. Yine tıklar — seviyesini ve «ayrılmak için 6 saniye içinde tekrar tıkla» ipucunu görür. `/ibtrader create jobs job-center` — tüm meslek menüsünü açan «İş bulma kurumu». Kendi NPC'n: `/ibtrader set <id> action job:farmer`.

**Para ve seviyeler**
- Para, çalışılan haritada `jobs.currency` para birimiyle (boş — ana para) ödenir. Dakikada bir tek geçmiş satırıyla (ve çıkışta) yatırılır; hotbar üstünde `Madenci +20$ | XP 120/300` görünür.
- Deneyim: ödemenin her 1$'ı `xp-per-money` XP verir. Seviye 2 için `xp-base` (100), sonra `xp-base × seviye^xp-power`. En fazla `max-level` (50).
- Her seviye ödemeye **+%5** ekler (`level-bonus-percent`): seviye 11'de madenci %50 fazla kazanır.
- Seviye ödülleri komutlardır:
```yaml
# plugins/IBEconomy/game/jobs.yml
jobs:
  list:
    miner:
      level-commands:
        10: ["give %player% diamond_pickaxe 1", "broadcast %player% is a level 10 miner!"]
        25: ["lp user %player% permission set kits.miner true"]
```
- Güçlendiriciler (`applies-to: jobs`) ve «para ×2» etkinlikleri meslekleri de çarpar.

**Sınırlar ve koruma**
- `max-jobs: 1` — aynı anda meslek sayısı; izinle daha fazla: `max-jobs-permissions: {ibeconomy.jobs.vip: 2}`.
- `rejoin-cooldown-minutes: 30` — ayrıldıktan sonra yeni meslek 30 dakika sonra.
- `keep-level: true` — ayrılıp dönersen seviye kalır.
- Ödenmeyenler: oyuncuların koyduğu bloklar, olmamış ürünler, spawner ve yumurta yaratıkları, yaratıcı mod, `disabled-maps` haritaları (hub).

**Kendi mesleğin** — `jobs.list` içine ekle:
```yaml
    builder:
      name: "&e&lBuilder"
      description: "&7Place blocks — get money"
      icon: BRICKS
      place:
        "*": 0.05          # any block
        "*_CONCRETE": 0.2  # any concrete
```
İş türleri: `break`, `harvest`, `kill`, `fish`, `place`. Anahtar eşya/blok/yaratıktır; `*_LOG` — maske, `*` — geri kalan her şey.

Yer tutucular: `%ibeco_jobs%`, `%ibeco_job_miner_level%`, `%ibeco_job_miner%` (true/false).

→ [Ayarlar](CONFIG.tr.md#jobs)

<a id="boosters"></a>
## 25. Güçlendiriciler

Güçlendirici «30 dakika boyunca kazanç ×2» demektir. Yaratık ve maden parasına, `/sell`e ve mesleklere etki eder (`applies-to: [earnings, sell, jobs]`).

**Oyuncular:** `/booster` — bir menü: şu an ne aktif, fiyat ve süreleriyle tüm güçlendiriciler, satın almak için tıkla. `/booster buy x2`.

**Hazır güçlendiriciler:**

| id | Çarpan | Süre | Fiyat |
|---|---|---|---|
| `x1_5` | ×1.5 | 30 dk | 5000 normal para |
| `x2` | ×2 | 30 dk | 15000 normal para |
| `x2-rubies` | ×2 | 60 dk | 30 yakut |

**Kendi güçlendiricin** — `boosters.list` içinde:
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
**Kurallar:** aynı çarpan tekrar — süreler toplanır; daha büyüğü — yerine geçer; büyük olan sürerken küçüğü alınamaz. `stack: true` — kişisel ve genel çarpılır (×2 × ×2 = ×4), `false` — büyük olan geçerli. `to-treasury: true` — güçlendirici parası hazineye gider.

**Yöneticiler:** `/booster give <oyuncu> <id> [dakika]` — ver (oy ödülü, bağış), `/booster clear <oyuncu>` — kaldır.

Yer tutucular: `%ibeco_booster%`, `%ibeco_booster_left%`, `%ibeco_booster_global%`, `%ibeco_booster_global_left%`, `%ibeco_booster_total%`. Hologram, NPC, düğme: `boosters` eylemi.

→ [Ayarlar](CONFIG.tr.md#boosters)

<a id="top-statues"></a>
## 26. Sıralama heykelleri

En zengin oyuncuların skin'leriyle zırh askılıkları ve bir yazı: sıra, ad, miktar. Sıralama değişince kendiliğinden güncellenir.

**Üç heykelli kürsü kurmak**
1. **1. sıranın** olacağı yere dur ve **oyuncuların geldiği yöne bak** (heykeller de öyle bakar).
2. `/ibstatue podium spawn` yaz.
3. Üç heykel çıkar: 1. sıra durduğun yerde (altın zırh), 2. solunda (demir), 3. sağında (bronz), önden bakınca. Aralık — `podium-spacing` (2 blok), her birinin yüksekliği — `podium-heights: [0.5, 0.25, 0]`.

**Diğer komutlar** (izin `ibeconomy.statues.admin`)

| Komut | Ne yapar |
|---|---|
| `/ibstatue podium <ad> [para] [harita\|-] [stand\|head]` | aynı anda üç heykel (`<ad>-1`, `-2`, `-3`) |
| `/ibstatue set <ad> <sıra> [para] [harita\|-] [stand\|head]` | herhangi bir sıra için tek heykel: `/ibstatue set fourth 4` |
| `/ibstatue move <ad>` | heykeli durduğun yere taşı |
| `/ibstatue remove <ad>` | heykeli kaldır (kürsüde — üçünü de) |
| `/ibstatue list` · `/ibstatue update` | liste · şimdi güncelle |

Örnekler: `/ibstatue podium rich rubies` — yakut sıralaması; `/ibstatue podium anarchy dollars anarchy` — heykeller hub'da dursa da anarşinin dolar sıralaması; `/ibstatue podium heads - - head` — askılık yerine büyük kafalar.

**Görünüm** (holograms/top-statues.yml'de `top-statues`): `style: stand` veya `head` (`head-scale`), `armor: false` — zırhsız, `lines` — yazı (`{color}`, `{place}`, `{name}`, `{amount}`, `{currency}`, `{map}`), `colors` — her sıranın rengi. Skin'ler `heads.yml`den gelir — eklenti oyuncu girince skin'i hatırlar, bu yüzden çevrimdışı sunucuda da gerçek yüzler görünür. Boş sıra — kafatası ve «henüz kimse».

**Hub'da heykel.** Kendi parası olmayan haritada (hub) hangi sıralamanın gösterileceğini yaz: `/ibstatue podium spawn dollars virus`. Harita yazmazsan komut haritaları listeler.

**İstediğin kadar kürsü, her haritada.** Her üçlünün kendi adı var; yeniler eskileri asla kaldırmaz (hologramlar gibi). En kolayı adsız: `/ibstatue podium` — ad ve para durduğun haritadan. Hub'da hangi haritanın gösterileceğini yaz, ad yerine `-` koy: `/ibstatue podium - dollars virus`, `/ibstatue podium - dollars old`. Ad alınmışsa yeniler numara alır (`virus_2`), eskiler kalır; eklenti yeni adı söyler. Taşı: `/ibstatue move <ad>`; kaldır: `/ibstatue remove <ad>`; liste: `/ibstatue list`.

<a id="whole-server"></a>
**Bütün haritaların heykelleri ve sıralamaları bir arada (1.5.7).** "Sıralama heykelleri koy" ve "Hologram ya da düğme koy" pencerelerinin üstündeki harita düğmesi değiştirir: durduğunuz yer → **tüm sunucu** → her harita. Hub'da "tüm sunucu" baştan seçilidir.

- **Tüm sunucu:** dolarlar bütün haritalardan toplanır; öldürmeler, oyun süresi ve klanlar da öyle. Yalnızca tek haritayı gösterebilenler (haritanın hazinesi, borsa fiyatları, jackpot…) gri olur: onlar için harita seçin.
- **Durduğunuz yer**, hub'da: orada olmayan şeyler gridir, örneğin dolar.
- **Yakut** ve sunucuda tek bakiyesi olan her para birimi (`per-world-group: false`) heykel nerede dursa da hep tüm sunucuyu gösterir.
- **Heykel zaten duruyorsa:** `/ibe editor` → "Sıralama heykelleri" → tıklayın → harita. Bütün podyum bir seferde değişir.
- Komutla: `/ibstatue podium rich dollars all`.

→ [Ayarlar](CONFIG.tr.md#top-statues)


---

<a id="menu-items"></a>
## 27. Menü eşyaları (ItemJoin yerine)

> [!TIP]
> **Fareyle daha kolay (1.5.7):** `/ibe editor` → "Menüler" → "Eldeki menü eşyası". [Adım adım](#editor-menus).

IB Economy oyunculara menü açan bir hotbar eşyasını kendisi verir — ItemJoin eklentisi gibi. Her haritanın kendi eşyası olabilir: hub'da saat hub menüsünü, survival'da survival menüsünü, anarşide anarşi menüsünü açar. Sağ tık, sol tık ya da envanterde tıklamak menüyü açar. Sonra ItemJoin'i kaldırabilirsin.

**Ayarsız, hemen çalışanlar**
- `hub`, `lobby`, `spawn` dünyalarında oyuncunun son (9.) yuvasında **«Hub menüsü»** saati var — `menus/hub.yml` (`/hubmenu`) açar.
- Anarşi haritalarında **"Anarşi"**, Hayatta Kalma haritalarında **"Hayatta Kalma"** saati (1.5.4): `menus/anarchy.yml` ve `menus/survival.yml` dosyalarını açar. Güncellemede kendiliğinden eklenir ya da değişir; diğer haritalarının eşyalarına dokunulmaz.
- Diğer tüm dünyalarda — hub menüsünü açan saat.
- **Verilir:** girişte, dünya değişiminde ve yeniden doğunca. Oyuncuda zaten varsa ikincisi verilmez: her haritada ve ölümden sonra da koyduğu yerde kalır.
- **Taşınabilir:** kendi envanterinde. Sandığa, çalışma masasına, çerçeveye konamaz, yere yerleştirilemez. Envanterde sağ tık menüyü açar.
- **Q gizler** — elde ya da envanterde: eşya kaybolur, yuva boşalır, yere bir şey düşmez. Menü yine `/ibm` ile açılır, eşya her haritaya girişte kendiliğinden geri gelir (1.5.6).
- **9. yuva dolu mu?** Herhangi bir boş yuvaya gider. Boş yer yoksa oyuncunun eşyalarına dokunulmaz: sohbette yalnızca o bir mesaj görür, bir yuva boşalınca eşya kendiliğinden gelir (1.5.6).
- Ad ve açıklamalar oyuncunun dilinde (`{t:anahtar}`).

`interface/menu-items.yml` içinde böyle yazılır (`menu-items` bölümü 1.4.5'e güncellerken kendiliğinden eklenir):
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

**Adım 1. Dünya adlarını öğren.** Eşyalar IB Economy haritalarına değil, **dünyalara** bağlıdır. Dünya adı klasörünün adıdır (`hub`, `world`, `survival_nether`...). Görmek için: `/mv list` (Multiverse), sunucu klasörleri ya da olmayan bir dünyanın düğmesine bas — eklenti tüm dünyaları listeler. Bir harita genelde 3 dünyadır: normal, `_nether`, `_the_end` — üçünü de yaz. 1.5.4'ten beri harita adı yeterlidir: `worlds: [anarchy]` Nether, End ve hub'ını da kapsar.

**Adım 2. Her harita için kendi eşyan.** Hub, survival ve anarşisi olan bir sunucu için örnek. Her eşya `items:` içinde ayrı bir bloktur; blok adı serbest. `survival` ve `anarchy` menüleri `menus/` içinde hazır dosyalardır.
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
Kaydet ve `/ibe reload` yaz (ya da yeniden başlat) — oyuncular yeni eşyaları hemen alır.

**Eklenti eşyayı nasıl seçer**
- Her yuva için önce `worlds` listesinde oyuncunun dünyası açıkça yazan eşya aranır.
- Yoksa aynı yuva için `worlds: ["*"]` olan eşya alınır. `"*"` «diğer tüm dünyalar» demektir.
- `except-worlds` — bu dünyalarda asla.
- Farklı yuvalardaki eşyalar birbirini etkilemez.
- Dünya değişince eskisi alınır, yeni dünyanınki verilir.

**Bir eşyanın ayarları (`menu-items.items.<ad>`)**

| Ayar | Ne yapar |
|---|---|
| `worlds` | dünyalar; `"*"` — diğerleri |
| `except-worlds` | eşya verilmeyen dünyalar |
| `slot` | 0–8 — hotbar (8 — son), 9–35 — envanter |
| `material` | `CLOCK`, `COMPASS`, `NETHER_STAR`... |
| `name` · `lore` | ad ve açıklama: `&` renkleri, `&#FF8800`, `{t:anahtar}`, placeholder'lar |
| `glow` · `model-data` | parıltı · CustomModelData |
| `open` | hangi menü: `menus/` içindeki dosya adı, `.yml` olmadan |
| `action` | `open` yerine herhangi bir eylem: `menu`, `jobs`, `bank`, `"command: spawn"`, `world:survival` |
| `permission` | yalnızca bu izinle |
| `enabled` | `false` — geçici kapat |

**Genel ayarlar (`menu-items`)**

| Ayar | Varsayılan | Ne yapar |
|---|---|---|
| `enabled` | `true` | aç/kapat |
| `give-on` | `[join, world-change, respawn]` | ne zaman verilir |
| `delay-ticks` | `4` | girişten sonra gecikme (20 = 1 sn) |
| `held-slot` | `-1` | seçilecek yuva (`-1` — dokunma) |
| `protect` | `true` | sandığa konamaz, yerleştirilemez; ölünce kaybolmaz |
| `movable` | `true` | kendi envanterinde taşınabilir; `false` — hep kendi yuvasında |
| `hide-on-drop` | `true` | Q tuşu eşyayı gizler, yere bir şey düşmez; `false` — atılamaz |
| `hidden-until` | `world-change` | gizlenen eşya ne zaman geri gelir: `world-change` — her haritaya girişte, `join` — yalnızca sunucuya sonraki girişte (1.5.6) |
| `left-click` | `true` | sol tık da açar |
| `open-from-inventory` | `true` | envanterdeki eşyaya sağ tık menüyü açar (`movable: false` — her tık) |
| `replace-old-items` | `true` | o yuvadaki eski ItemJoin eşyasını değiştirir |
| `disabled-gamemodes` | `[SPECTATOR]` | eşya verilmeyen modlar |

**Daha fazla örnek (`items:` içine ekle).** Warp komutlu pusula, yalnızca VIP'lere sandık, etkinlik dünyası dışında her yerde ekonomi menülü altın külçe:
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

**ItemJoin'in nesi karşılanır.** Menü eşyaları tamamen (bu bölüm). Oyuncuda kalan normal eşyalar (ilk giriş kitleri, günlük hediyeler) — 1.4.6'dan beri [giriş kitlerinde](#join-kits). **Karşılanmaz:** bekleme süreleri ve nadir ItemJoin özellikleri.

**ItemJoin'den geçiş — adım adım**
1. `plugins/ItemJoin/items.yml` dosyasını aç ve her eşya için `menu-items.items` içinde bir blok yap (aşağıdaki tablo).
2. ItemJoin'in açtığı menüleri (DeluxeMenus) `plugins/IBEconomy/menus/` içine kopyala — olduğu gibi çalışırlar.
3. ItemJoin'i kaldır, yeniden başlat. Eski yıldızlar kendiliğinden değişir (`replace-old-items`).

Ne nereye: `id` → `material`; `slot` → `slot`; `name` → `name`; `lore` → `lore`; `enabled-worlds` → `worlds`; menü açma komutlu `interact` → `open: <menü>`; başka komut → `action: "command: <komut>"`; `permission-node` → `permission`; `itemflags` — zaten açık (`protect: true`).

ItemJoin'de → IB Economy'de:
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

**Sık sorulanlar**
- **Eşya gelmedi.** `worlds` içindeki dünya adını, `menu-items.enabled: true` olduğunu kontrol et, `/ibe reload` yaz. İzleyiciler eşya almaz.
- **Yuvada zaten bir şey var.** Dokunulmaz — eşya ilk boş yuvaya gider.
- **Menü açılmıyor.** `open` içindeki ad `menus/` içindeki bir dosyayla aynı olmalı. Liste: `/ibmenus list`.
- **Bir dünyada iki eşya.** Farklı `slot`.
- **Bir dünyada kaldır.** Dünyayı `except-worlds` içine ekle.
- **Hepsini kapat.** `menu-items.enabled: false`.

→ [Ayarlar](CONFIG.tr.md#menu-items)


---

<a id="join-kits"></a>
## 28. Kitler: girişte, komutla ve tıklayarak

**Oyuncuda kalan** normal eşyalar: başlangıç, günlük, VIP, ücretli kit. Kitler ayrı bir dosyadadır: `plugins/IBEconomy/game/kits.yml` (her ayar açıklanmış, 4 kapalı örnek). `config.yml` (`join-kits`) içinde yalnızca genel ayarlar. Düzenledikten sonra — `/ibkits reload`.

**Kit almanın üç yolu**
- **Girişte kendiliğinden** — `on-join: true`.
- **Komutla** `/ibkit <kit>`; `/ibkit` — liste ve bekleme. İzin `ibeconomy.kit`.
- **Tıklayarak** hologram, NPC ya da menü düğmesine — `kit:<kit>` eylemi (`/ibholo set welcome click kit:daily`).

**Kit ayarları**
- `repeat-hours` — bekleme: `0` — bir kez, `24` — günlük, `-1` — sınırsız.
- `per-map` — her haritada ayrı.
- `price` + `currency` — fiyat (haritanın parası, hazineye).
- `permission`, `worlds`, `except-worlds`, `on-join`, `claim`.
- `items` — menü düğmeleri gibi, ayrıca deri zırh için `color` ve `unbreakable`.
- `actions`, `message`. İşaret eklenti veritabanında.

**Örnek `game/kits.yml`**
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

**Geri sayım placeholder'ı.** `%ibeco_kit_<kit>%` — kalan süre, «Hazır» ya da «Alındı»; `%ibeco_kit_<kit>_ready%` — true/false. Hologram örneği:
```yaml
# a hologram: click — the kit, the last line — the countdown
click: kit:daily
text:
- '&b{t:hs-kit-click}'
- '%ibeco_kit_daily%'
- '&#F0B318{t:hs-kit-buy} - /ibkit daily-pay'
```

**CMI kitlerinden geçiş**
1. `/ibkits import cmi` — `plugins/CMI/Kits` dosyasını kendisi bulur (ya da `/ibkits import cmi <yol>`).
2. Her CMI kiti bir kit olur: eşyalar, büyüler, renkler, `Delay` → `repeat-hours`, `MoneyCost` → `price`, izin, komutlar → eylemler.
3. Var olanların üzerine yazılmaz; değiştirmek için — `overwrite`.
4. Hologramlarda: `command:kit startib` → `kit:startib`, `%cmi_user_kitcd_startib%` → `%ibeco_kit_startib%`, `/kit startpay` → `/ibkit startpay`.

**Admin komutları (`ibeconomy.kits.admin`)**
- `/ibkits list`, `/ibkits reload`.
- `/ibkits give <oyuncu> <kit>`.
- `/ibkits reset <oyuncu> <kit>`.
- `/ibkits import cmi [dosya] [overwrite]`.

**1.4.6'dan güncelleme.** `config.yml` içindeki kitler (`join-kits.kits`) 1.4.7'nin ilk açılışında kendiliğinden `game/kits.yml`ye taşınır.

→ [Ayarlar](CONFIG.tr.md#join-kits)

<a id="setup-wizard"></a>
## 29. Kurulum sihirbazı: `/ibe setup`

<p align="center"><img src="images/gallery/1.5.0-setup-editor.png" alt="Kurulum sihirbazı, oyun içi düzenleyici, özellik anahtarları, kitler, ücretli komutlar (1.5.0)" width="800"></p>

Eklentide çok ayar var ama başlamak için hepsini okumak gerekmez. **Sihirbaz tek pencerede yedi soru sorar**, sen fareyle cevaplarsın.

| No | Soru | Cevaplar | Ne yazılır |
|---|---|---|---|
| 1 | Para birimi | $ dolar, € euro, ₽, ₴, sikke veya kendin (sağ tık) | `currencies/dollars.yml` içinde ad ve simge |
| 2 | Yeni oyuncuya para | 0, 100, 500, 1000, 5000 veya kendi sayın | `starting-balance` |
| 3 | Bakiye | sunucuda tek / her haritada ayrı | `per-world-group`; dünyalar kendiliğinden haritalara gruplanır |
| 4 | Vergiler | yok / hafif (transferden %2) / sıkı (%5 + gelir ve servet) | `pay.tax-percent`, `income-tax`, `wealth-tax` |
| 5 | Hub | hangi dünya hub, ya da hub yok | `no-income-maps`: orada para kazanılmaz |
| 6 | Dil | herkesinki kendi (Minecraft'ındaki gibi) / 10 dilden biri herkese | `use-player-language`, `language` |
| 7 | Özellikler | her biri açıklamalı 60'tan fazla özellik: tıkla — aç veya kapat. Kumarhane, müzayede, meslekler, ölünce para… | seçilen özelliklerin `enabled` değeri; `death-loss.maps` haritalarının hiçbiri yoksa kayıp her haritada geçerlidir |

**Güvenlidir:**
- **«Tamam»** demeden hiçbir şey değişmez; **«İptal»** hiçbir şeyi değiştirmez;
- özellik listesi kendi penceresinde açılır: seçim hatırlanır, **«Geri»** sorulara döner, ancak **«Tamam»** sonrası yazılır (`/ibe editor` içinde anahtar hemen etki eder);
- her soru **«Olduğu gibi bırak»** ile başlar — atladığın soru ayarını korur;
- yazmadan önce `config.yml` ve para birimi dosyası `backups/setup-<tarih>/` içine kopyalanır;
- oyuncuların parası varsa 3. soru kilitlidir: değişince bakiyeler kaybolmuş görünürdü.

**Örnek.** Dünyaları `hub`, `survival`, `survival_nether`, `survival_the_end` olan yeni sunucu. Cevaplar: 3 — her haritada ayrı, 5 — `hub`. «Tamam» sonrası config:

```yaml
world-groups:
  hub_group: ["hub"]
  survival_group: ["survival", "survival_nether", "survival_the_end"]
no-income-maps: ["hub"]
```

**Her haritada ayrı para nasıl çalışır.** Sunucuda Survival ve Anarchy var, her birinin kendi nether'ı ve end'i. «Her haritada ayrı» seçip «Tamam» dersin — eklenti dünyalara bakar ve yazar:

```yaml
world-groups:
  survival_group: ["survival", "survival_nether", "survival_the_end"]
  anarchy_group: ["anarchy", "anarchy_nether", "anarchy_the_end"]
```

Artık Anarchy'nin normal dünyası, nether'ı ve end'i tek cüzdan kullanır, Survival'ın ayrı cüzdanı vardır. Survival'da 5000'i olan oyuncu Anarchy'ye 5000 ile değil, başlangıç parasıyla gelir.

- Eklenti **dünya oluşturmaz**, yalnızca var olan ve yüklü dünyaları gruplar. `anarchy_nether` yoksa listede de olmaz.
- Nether ve end **adından** tanınır: `_nether`, `_the_end`, `_end`. Anarchy nether'ının adı `hell` ise ayrı bir harita, `hell_group` olur; onu elle `anarchy_group` içine yaz ve `/ibe reload` yap.
- Hub kendi haritası olur: `hub_group`. Orada para kazanılmaması için 5. soruda onu seç.
- Tam olarak **«her haritada ayrı»** seç. «Olduğu gibi bırak» seçilirse grup yazılmaz ve tüm dünyalar tek harita sayılır.
- `world-groups` zaten doluysa sihirbaz ona dokunmaz.

İlk kurulumdan sonra yöneticiler girişte sihirbaz ipucunu görür. İstediğin zaman tekrar açabilirsin. Yetki: `ibeconomy.admin`.

<a id="editor"></a>
## 30. Oyun içi düzenleyici: `/ibe editor`

<p align="center"><a href="images/gallery/1.5.6-editor.png"><img src="images/gallery/1.5.6-editor.png" alt="Düzenleyici ve Geri al: son işlemler, bir tık sonuncusunu geri alır" width="800"></a><br><sub>Düzenleyici ve Geri al: son işlemler, bir tık sonuncusunu geri alır</sub></p>

Fiyatlar, ürünler ve kitler **fareyle, yml dosyası açmadan**. Değişiklikler hemen çalışır, dosyalardaki yorumlar kalır. Düğme `/ibmenu admin` içinde de var. Yetki: `ibeconomy.admin`.

**Hızlı yol** (1.5.6). Bir holograma, köylüye, heykele ya da kasaya bakın, **Shift** basılıyken sağ tıklayın: kartı hemen açılır. Elinizde ne olursa olsun hep sağ tuş: hologramlar, düğmeler, köylüler, heykeller, kasalar ve ev yazıları. Bu yolla bir şey silerseniz pencere kapanır. Yalnızca OP ve `ibeconomy.quickedit` yetkisi olanlar yapabilir; oyuncular için bir şey değişmez. Kapatmak için: `config.yml` → `quick-edit.enabled: false`.

| Bölüm | Neler yapılır |
|---|---|
| Satış fiyatları | Oyunun tüm eşyaları, aramalı. Tık — yeni fiyat, sağ tık — alma, Shift+sağ tık — satırı sil. Harita düğmesi «tüm haritalar» ile tek haritanın fiyatları arasında geçer |
| Tüccar ürünleri | Şablon dükkânlar ve kendi ürünü olan tüccarlar: fiyat, adet, stok, yenilenme, sınır, yetki. «Elindeki eşyayı ekle» hemen `/sell` fiyatının iki katını koyar. Köylülerin kendisi "Tüm tüccarlar" listesinde |
| Tüm tüccarlar (1.5.6) | Konmuş tüm tüccarlar ve yardımcılar: harita, koordinat ve uzaklık, en yakınlar önce. Tık — kartı: ışınlan, buraya taşı, ad, mob, mağaza, sil. Üstteki açık yeşil düğme yenisini koyar. Yetki `ibeconomy.trader.admin` |
| Hologramlar (1.5.6) | Tüm hologramlar: harita, koordinat ve sana uzaklığı, en yakınlar önce. Tıkla — aç: yanına ışınlan, Shift+tık — buraya taşı ya da sil. Aynı liste: `/ibholo menu`; `/ibholo list` içinde her satırda [✖ sil] düğmesi var. Yetki `ibeconomy.holo` |
| Sıralama heykelleri (1.5.6) | Tüm heykeller: sıra, harita, koordinat ve uzaklık. Tıkla — aç: yanına ışınlan, Shift+tık — birini ya da tüm kürsüyü sil. Yetki `ibeconomy.statues.admin`. Buraya da taşınabilir: Shift+sol tık — tüm kürsü, Shift+sağ tık — tek heykel |
| Hologram ya da düğme koy (1.5.6) | Hazır tüm hologramlar, ardından tüm düğmeler (farklı renkte çerçeve, düğme simgesi). Doğru yerde dur ve Shift+sol tıkla — üstünde belirir, ad kendiliğinden verilir: `top-1`, `top-2`. Bölümlere ayrılmıştır, her biri yeni sırada ve solda simgesiyle: para, öldürme ve süre, klanlar, görevler, madenler, mağazalar, açık artırma, ekonomi, kumarhane, tabelalar ve RTP. Üstteki harita düğmesi hangi haritanın gösterileceğini seçer: sol tık — sonraki, sağ tık — önceki. Ne yaptığını okumak için imleci üzerine getir |
| Tüccar koy (1.5.6) | Hazır tüm tüccarlar ve yardımcılar. Doğru yerde dur, köylünün bakacağı yöne bak, Shift+sol tıkla. Ad kendiliğinden verilir: `farmer-1`, `farmer-2`. Ne yaptığını okumak için imleci üzerine getir |
| Sıralama heykelleri koy (1.5.6) | Üçlü kürsü (1., 2., 3. sıra): her para biriminde en zengin oyuncular; seviye, para, öldürme ve savaş zaferine göre klanlar. Doğru yerde dur ve heykellerin bakacağı yöne bak: Shift+sol tık — figürler, Shift+sağ tık — büyük kafalar. Üstteki harita düğmesi kimin sıralamasının gösterileceğini seçer |
| Hologramı değiştir (1.5.6) | Tüm düğmeler sırayla: [hologram kartı](#editor-holo), [kendi satırların ve stiller](#editor-lines), [hazır tarifler](#editor-recipes) |
| Köylüyü değiştir (1.5.6) | Tüm düğmeler sırayla: [köylü kartı](#editor-villager) |
| Haritadaki kasalar ve Kasa koy (1.5.6) | Bir sandığa ya da herhangi bir bloğa bak, "Kasa koy"u aç, Shift+sol tıkla — blok kasa olur, ad kendiliğinden verilir: `donate-1`. Listede: ışınlan, başka kasa, parasını kullandığı harita, başka bloğa taşı, kaldır. İzin `ibeconomy.case.admin` |
| Madenler ve hızarhaneler (1.5.6) | [Eklentinin altın baltasını](#golden-axe) al, iki köşe işaretle, "Yeni maden" → hazır karışım, yapının kopyası ya da hızarhane, Shift+sol tık. Sonra tıklayarak: şimdi doldur, süre, kazılan yüzde, cevherler ve payları (eklemek için envanterindeki bloğa tıkla), sil. İzin `ibeconomy.mine.admin` |
| Mülkler (1.5.6) | [Eklentinin altın baltasıyla](#golden-axe) iki köşeyi işaretle, satış veya kira, fiyat ve para birimi seç. Işınlanma, sahip, fiyat ve öncelikle tüm evlerin listesi: [adım adım](#editor-realty) |
| Haritayı buraya kopyala (1.5.7) | Birkaç aynı merkez: birinde duran her şey tek tıkla diğerinde belirir, başka sunucuda da — [adım adım](#editor-copy) |
| Eşya taşıma (1.5.8) | Oyuncular eşyalarını yakut karşılığında başka Anarşiye götürür. Haritalar, fiyatlar ve köylü burada ayarlanır — [adım adım](#item-transfer) |
| Menüler (1.5.7) | Harita menüleri ve 9. yuvadaki saat: düğmeyi taşı, simgesini, adını ve eylemini değiştir, kendininkini ekle — [adım adım](#editor-menus) |
| Görevler, işler, ödüller (1.5.7) | Görevler, işler, ayrıcalıklar, sıralama ödülleri ve yeni oyuncu yolu — [adım adım](#editor-rewards) |
| Ayarlarda ara (1.5.7) | Bir kelime yaz, onunla ilgili tüm ayarları gör, tıklayarak değiştir — [ayrıntılar](#editor-search) |
| Boyutu değiştir (1.5.7) | Hazır ev, maden ya da kerestehane için [eklentinin altın baltasıyla](#golden-axe) yeni köşeler — [adım adım](#editor-resize) |
| Yakında ne var (1.5.6) | 15, 30, 60 ya da 120 blok içindeki her şey tek listede: hologramlar, tüccarlar, heykeller, kasalar, madenler. Tık gerekeni açar |
| Geri al (1.5.6) | Üstteki saat; silineni, taşınanı, değiştirileni ya da konulanı geri getirir — fareyle ya da komutla yapılmış olsun. Son 30 işleme kadar, her adminin kendi listesi var, sunucu yeniden başlayana kadar tutulur. Sildikten sonra sohbette [↩ Geri getir] düğmesi de çıkar, `/ibe editor undo` ile aynıdır. Geri gelmeyenler: yeni madenin değiştirdiği bloklar ve mağaza ürünlerindeki değişiklikler. Sağ tıkın bir şeyi kaldırdığı yerde (alt yazı, fiyat, yetki, hologramın üstündeki eşya) bir sağ tık daha onu geri getirir |
| Kitler | Envanterindeki eşyaya tıkla: büyüleri ve adıyla kite eklenir, eşya sende kalır. Kitteki eşyada: tık +1, sağ tık −1, Shift+tık — sayı, Shift+sağ tık — kaldır. Ya da zırhla tüm envanter. Fiyat, bekleme, yetki, «girişte», «her haritada ayrı» |
| Kasalar | Ödüller, şanslar ve nadirlik, her haritaya özel ödüller, fiyat ve anahtar — [düğme düğme](#case-editor) |
| Sözleşmeler | Oluştur, şimdi başlat, şablon olarak kaydet, durdur — [ayrıntılar](#contracts) |
| Koleksiyonlar | Kendi eşya setlerin ve hazırlar — [ayrıntılar](#collections) |
| Borsa ürünleri | Ekle, kaldır, taban fiyat ver |
| Ücretli komutlar | Herhangi bir komutun fiyatı: `50` veya `5 rubies` |
| Özellikler: açık / kapalı | Eklentinin tüm özellikleri, anahtarlı |
| Eklenti dili | Herkesinki kendi (Minecraft'ındaki gibi) ya da 10 dilden biri herkese, tek tıkla. Komutla: `/ibe language tr`, geri — `/ibe language auto` |
| Ayarları denetle | `/ibe doctor`: hataları bulur, hiçbir şeyi değiştirmez |
| Sonraki sayfa (1.6.0) | sezon bileti, etkinlikler, başarımlar, klanlar, kumarhane ve bütün yenilikler: [Düzenleyici, sayfa 2](#editor-page-2) |

**Örnek: bir dakikada VIP kiti.** Zırhı giy, eşyaları al → `/ibe editor` → Kitler → Yeni kit → `vip` yaz → «Tüm envanterimi al» üzerine Shift+tık → yetki `group.vip` → bekleme `24`. Oyuncular `/ibkit vip` ile alır. Büyüler ve adlar korunur.

Eklenti sayı isterse sohbete yaz; `cancel` her şeyi olduğu gibi bırakır.

**Geri ve ileri (1.5.7).** "Geri al" düğmesinde sol tık bir adım geri, sağ tık bir adım ileri gider: az önce geri aldığınızı yeniden yapar. İpucu ikisini de gösterir. Yeni bir işlem ileri yolu siler. Sohbette: `/ibe editor undo` ve `/ibe editor redo`.

<a id="editor-place"></a>
### Yerleştirme: adım adım (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-place.png"><img src="images/gallery/1.5.6-place.png" alt="Bölümlere ayrılmış hologramlar, tüccarlar, sıralama heykelleri ve kasalar" width="800"></a><br><sub>Bölümlere ayrılmış hologramlar, tüccarlar, sıralama heykelleri ve kasalar</sub></p>

1. `/ibe editor` yazın ve ne koyacağınızı seçin: hologram ya da düğme, tüccar, sıralama heykeli, kasa.
2. Bir simgenin üstüne gelin ve ne yaptığını okuyun. Üstteki harita düğmesi kimin parası ve sıralamaları gösterileceğini seçer; hub'da kullanışlıdır.
3. Durması gereken yere geçin. Köylü ve heykel sizin baktığınız yöne bakar; kasa için önce bir sandığa ya da herhangi bir bloğa bakın.
4. Simgeye **Shift+sol tık**. Hemen belirir, adı kendiliğinden oluşur: `top-1`, `farmer-1`.
5. Şimdi ona bakın, **Shift** basılıyken sağ tıklayın: kartı açılır. Yanlış yer mi? Kartta «Buraya taşı» ve «Işınlan» var.
6. Yanlış mı oldu? Düzenleyicinin üstündeki saat, «Geri al», her şeyi geri getirir.

> **Tüm sunucu (1.5.7):** Hub'da harita düğmesiyle "tüm sunucu"yu seçin: sıralamalar bütün haritaları birlikte sayar. [→](#whole-server)

> **Burada işe yaramayanlar gridir (1.5.7).** Hub'dayken hangi köylü ve düğmelerin orada hiçbir şey yapmadığını hemen görürsünüz: hub'da dolar, müzayede ve kasa yoktur. Üstteki düğmeyle bir harita seçin (örneğin Anarşi): müzayede, görevler, bilet, kasalar, kumarhane ve piyango etkinleşir, hub'daki tık Anarşi'ninkileri açar. Tüccarlar, bankacı, depo ve demirci gri kalır: durdukları haritanın parası ve eşyalarıyla çalışırlar, onları o haritaya koyun.

<a id="editor-lists"></a>
### Listeler nasıl düzenli (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-lists.png"><img src="images/gallery/1.5.6-lists.png" alt="Tüm tüccarlar ve &quot;Yakında ne var&quot;" width="800"></a><br><sub>Tüm tüccarlar ve "Yakında ne var"</sub></p>

- Her bölüm yeni bir sırada başlar. Sol kenardaki simge bölümün adıdır: üzerine gel. Uzun bir bölüm aynı simgeyle sonraki sırada devam eder; alttaki oklar sayfayı çevirir.
- Günün, haftanın ve tüm zamanların sıralamaları yan yanadır.
- "Hologramlar: koy" penceresinin üstünde: isim etiketi hologramları, tahta düğme düğmeleri gösterir, harita ise yeni hologramın hangi haritanın parasını ve sıralamalarını göstereceğini seçer.
- "Hologramlar" zaten konmuş olanlardır. Üstteki huni sırayı değiştirir: "önce en yakınlar" veya "bölümlere göre".
- "Sıralama heykelleri": bir kürsünün 1., 2. ve 3. yeri birlikte durur ve hangi sıralama olduğu yazar.
- "Tüm tüccarlar" ve "Yakında ne var" en yakını önce gösterir. "Yakında ne var" penceresindeki pusula mesafeyi değiştirir: 15, 30, 60 veya 120 blok.
- Herhangi bir simgenin üzerine gel: ne yaptığını ve komutlar için kısa adını okursun, örneğin `online-top-week`.

**Hologramlar**

| Bölüm | İçinde ne var |
|---|---|
| Para sıralamaları | En zenginler `top` · Günlük kazanç `day` · Haftalık kazanç `week` · Para sıralaması: 3 sayfa `tops` · Para sıralaması ödülleri `toprewards` · Şöhretler salonu `halloffame` · Sunucu şöhretler salonu `halloffame-server` |
| Öldürme ve oynama süresi | Öldürme sıralaması: 3 sayfa `kills-top` · Öldürme sıralaması: bugün `kills-top-day` · Öldürme sıralaması: hafta `kills-top-week` · Öldürme sıralaması: tüm zamanlar `kills-top-all` · Kelle ödülleri `bounties` · Sıralama ödülleri `awards` · Oynama süresi: 3 sayfa `online-top` · Oynama süresi: bugün `online-top-day` · Oynama süresi: hafta `online-top-week` · Oynama süresi: tüm zamanlar `online-top-all` |
| Klanlar | Klanlar: seviye `clans-top` · Klanlar: en zenginler `clans-money` · Klanlar: öldürme `clans-kills` · Klanlar: savaş zaferi `clans-wins` · Süren klan savaşları `clan-wars` · Klanlar: geçen sezonun en iyileri `clans-fame` |
| Görevler ve ödüller | Günlük ödül `daily` · Görevler `quests` · Görevlerin en iyileri `quests-top` · Sezon bileti `pass` · Sözleşmeler `contracts` · Başarı sıralaması `achievements` |
| Madenler ve hızarhaneler | Maden `mine` · Oyuncu seviyeli maden `mine-level` · Hızarhane `sawmill` |
| Bağış mağazaları | Bağış mağazası `shop` · VIP mağaza `shop-vip` · Legend mağazası `shop-legend` · Herkese açık mağaza `shop-mixed` · Savaş eşyaları `shop-battle` |
| Açık artırma ve borsa | Açık artırma `auction` · Açık artırmanın en iyi satıcıları `auction-top` · Canlı açık artırma `liveauction` · Borsa fiyatları `market` · Alım siparişleri `orders` · Bağış pazarı `dmarket` |
| Ekonomi ve evler | Paran `balance` · Haritanın ekonomisi `economy` · Hazine `treasury` · Döviz kurları `exchange` · Satılık evler `realty` · Sunucu hedefi `goal` · Ekonomi etkinliği `eco-event` |
| Kumarhane ve piyango | Kumarhane: en iyiler `casino` · Yazı tura `coinflip` · Jackpot `jackpot` · Crash `crash` · Rulet `roulette` · Piyango `lottery` |
| Tabelalar, portallar, RTP | Rastgele ışınlanma (RTP) `rtp` · Hub tabelası `world-hub` · Portal: Survival `world-survival` · Portal: Anarşi `world-anarchy` · Hoş geldin `welcome` · Bilgi panosu `info` · Etkinliğe geri sayım `event` |
| Kendininkiler | Kendi hologramın `custom` |

**Düğmeler**

| Bölüm | İçinde ne var |
|---|---|
| Para ve banka | `bank` · `deposits` · `pay` · `exchange` · `history` · `account` · `mapmoney` · `moveitems` · `insurance` · `loan` · `lend` · `coins` · `banknote` · `payrequest` · `promo` · `sell` · `sellchest` · `buyer` |
| Mağazalar | `shop` · `store` · `ranks` · `rankperks` · `kits` · `kit` · `privat-shop` · `privats` · `stickers` · `smith` · `drinks` · `realty` |
| Açık artırma ve borsa | `auction` · `liveauction` · `dmarket` · `market` · `orders` · `findshop` · `myshops` · `mail` · `trade` |
| Sıralamalar ve istatistik | `top` · `tops` · `topkills` · `toponline` · `clantop` · `toprewards` · `halloffame` · `mystats` |
| Görevler ve ödüller | `daily` · `quests` · `pass` · `contracts` · `achievements` · `collections` · `goals` · `events` · `boosters` · `bounty` · `referral` · `vote` |
| Meslekler | `jobs` · `job` |
| Kasalar | `case` |
| Kumarhane ve piyango | `casino` · `lottery` |
| Menüler ve ışınlanma | `menu` · `clan` · `storage` · `helper` · `spawn` · `hub` · `world` · `rtp` · `open` · `arena` · `arenaleave` · `duel` · `mapevents` · `contest` · `boss` · `courier` · `battleitems` |
| Tüccar mağazaları | `trader` |
| Kendininkiler | `command` · `console` |

**Tüccarlar**

| Bölüm | İçinde ne var |
|---|---|
| Ürünlü mağazalar | Maden alıcısı `ore-buyer` · Çiftçi `farmer` · Balıkçı `fisher` · Avcı `hunter` · Oduncu `lumberjack` · Demirci `blacksmith` · İnşaatçı `builder` · Ev eşyaları `home-goods` |
| Menü açanlar | Bankacı `banker` · Sarraf `exchanger` · Emlakçı `realtor` · Koruma blokları `privat-seller` · Piyango `lottery` · Krupiye `croupier` · Para tüccarı `coin-merchant` · Mezatçı `auctioneer` · Postacı `postman` · Rehber `guide` · Klanlar `clan-keeper` · Ayrıcalıklar `rank-seller` · Eşya taşıma `item-mover` (1.5.8) · Görevler `quest-giver` · Sezon kartı `pass-keeper` · Tellal `event-herald` · Bağış mağazası `shop-clerk` · Mağaza `store-seller` · Kasa bekçisi `case-keeper` · Alıcı `buyer` · Kaynak alıcısı `resource-buyer` · Depocu `storekeeper` · Demirci `enchanter-smith` · Barmen `bartender` · Ödül avcısı `bounty-hunter` · Sigortacı `insurance-agent` · Günlük hediye `daily-gift` · PvP arenası `arena-keeper` · Çıkış `arena-exit` · Düello `duelist` · Etkinlikler `event-keeper` · Kurye `courier` (1.6.0) |
| Görev verenler | Madenci Gleb `quest-miner` · Ormancı Yefim `quest-forester` · Çiftçi Marfa `quest-farmer` · Balıkçı Nazar `quest-fisher` · Avcı Zahar `quest-hunter` |
| İşe alanlar | İş bulma kurumu `job-center` · Orman bekçisi `job-woodcutter` · Maden ustabaşı `job-miner` · Çiftlik sahibi `job-farmer` · Av bekçisi `job-hunter` · Yaşlı balıkçı `job-fisher` · Ustabaşı `job-builder` · Kazı ustası `job-terraformer` · Demirhane ustası `job-weaponsmith` · Yaşlı büyücü `job-enchanter` |

<a id="editor-holo"></a>
### Hologram kartı: tüm düğmeler (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-cards.png"><img src="images/gallery/1.5.6-cards.png" alt="Hologram kartı ve köylü kartı" width="800"></a><br><sub>Hologram kartı ve köylü kartı</sub></p>

Düğmeler de hologramdır, kartları aynıdır. Tıklama değeri ileri, sağ tık geri değiştirir.

| Düğme | Ne yapar |
|---|---|
| Metin | Başlığı değiştir, satır ekle, düzenle, taşı ve sil. Sıralamada satırlar başlığın altındadır. Tık — aç |
| Sıralama satırı | Kaç sıra gösterilsin, 1–30. Yalnız sıralama ve listeler için. Tık — artır, sağ tık — azalt |
| Boyut | Tüm hologram büyür ya da küçülür, 0.3–5. Genelde 1. Tık — artır, sağ tık — azalt |
| Harita | Hangi haritanın parası ve sıralaması. Tık — sonraki, sağ tık — önceki |
| Para birimi | Para sıralamaları için: hangi para birimi. Tık — sonraki, sağ tık — önceki |
| Üstteki eşya | Envanterindeki bir eşyaya tıkla — metnin üstünde durur. Tık — şablondaki gibi; Sağ tık — eşyasız; Bir sağ tık daha — geri getir |
| Tıklayınca | Holograma tıklayınca ne açılır. Tık — listeden seç; Sağ tık — şablondaki gibi; Shift+sağ tık — hiçbir şey; Bir sağ tık daha — geri getir |
| Düğme açar | Oyuncu tıklayınca ne olur. Tık — listeden seç |
| Bakış | Oyuncuya döner, sabit durur ya da kuzeye, güneye, doğuya, batıya bakar. Sabit — şu an durduğun yere bakar. Tık — sonraki, sağ tık — önceki; Shift+tık — hemen sabit |
| Yazı iki yüzde | Sabit hologram arkadan görünmez. Açarsan yazı arkadan da doğru okunur. Tıkla — değiştir |
| Başlık stili | Parıltı, geçiş, dalga, gökkuşağı ya da hiçbiri. Hazır başlıkta da kendi başlığında da çalışır. Tık — listeden seç |
| Arka plan rengi | Koyu, mavi, kırmızı, yeşil, mor ya da yok. Tık — sonraki, sağ tık — önceki |
| Arka plan türü | Tek parça — tüm metnin altında tek arka plan. Satır satır — her satırın kendi şeridi, metni kadar geniş. Kişisel hologramlar yalnız tek parça. Tık — sonraki, sağ tık — önceki |
| Satır arası boşluk | Satırlar arasında saydam şerit, satır oranında. En güzeli 0.1–0.2. Tık — sonraki, sağ tık — önceki |
| Yan boşluk | Metnin solunda ve sağında boş arka plan, piksel olarak. Tık — sonraki, sağ tık — önceki |
| Üst boşluk | Arka planı metnin üstüne yükseltir, satır olarak. 0.3 uzun harflerin işaretlerini kapatır: İ, Ö, Ü. Tık — sonraki, sağ tık — önceki |
| Alt boşluk | Arka planı metnin altına uzatır, satır olarak. Tık — sonraki, sağ tık — önceki |
| Eşyanın hareketi | Metnin üstündeki eşya ne yapar. Tık — sonraki, sağ tık — önceki |
| Hareketli renkler | Parlayan başlık ve diğer metin animasyonu. Tıkla — değiştir |
| «Tıkla» ipucu | Alttaki «Açmak için tıkla» satırı. Tıklama yine çalışır. Tıkla — değiştir |
| Etkinlik saati | Geri sayım neye kadar. Tık — sohbete yaz |
| Gösterir | Hangi maden ya da sunucu hedefi. Tık — sonraki, sağ tık — önceki |
| Buraya taşı | Şu an durduğun yere gelir. Shift+tık — taşı |
| Hologramı sil | Haritadan kaybolur. "Geri al" ile geri gelir. Shift+tık — sil |
| Geri al | Hologramlar, tüccarlar, heykeller, kasalar, madenler. Sunucu yeniden başlayana kadar hatırlar. Tık — sonuncuyu geri al |

<a id="editor-lines"></a>
### Kendi satırların, renkler ve stiller (1.5.6)

- Kartı açın → «Metin». «Satır ekle» satır ekler: sohbete yazın. Eklenen satır değiştirilebilir, yukarı taşınabilir ve silinebilir; üstündeki ipucu nasıl olduğunu söyler.
- **Renkler** metnin içine yazılır: `&aYeşil`, `&c&lKalın kırmızı`, `&#FF8800Turuncu`. Biçim renkten sonra gelir: `&e&l`, `&l&e` değil.
- **Aynı anda birkaç satır:** `Birinci satır\nİkinci satır`.
- **Tek satıra stil:** satıra sağ tıklayıp seçin: düz beyaz, altın, buz, ateş, gökkuşağı, Anarşi'deki kırmızı yanıp sönme ve diğerleri. Her satırın kendi stili vardır.
- Bir satır ya sizin renklerinizi ya da bir stili gösterir. Renkli yeni bir metin yazarsanız renkler kalır.
- Başlık ilk satırdır, stilini «Başlık stili» değiştirir.

<a id="editor-villager"></a>
### Köylü kartı: tüm düğmeler (1.5.6)

Arka plan, boşluk, boyut ve yön düğmeleri hologram kartındaki gibi çalışır.

| Düğme | Ne yapar |
|---|---|
| Ad | Hazır ad her oyuncuya çevrilir, kendi adın her dilde aynıdır. Tık — sohbete yaz |
| Adın altı | Başın üstünde adın altındaki satır. Tık — sohbete yaz; Sağ tık — kaldır; Bir sağ tık daha — geri getir |
| Yaratık | Köylü, piglin, tilki — her yaratık. Tık — listeden seç |
| Meslek | Yalnız kıyafet, ürünler aynı. Tık — listeden seç |
| Biyom kıyafeti | Ova, çöl, orman, kar ve diğerleri. Tık — sonraki, sağ tık — önceki |
| Yavru | Küçük köylü ya da yaratık. Tıkla — değiştir |
| Oyunculara bakar | Başını en yakın oyuncuya çevirir. Tıkla — değiştir |
| Başın üstünde | Tüm yazı; parıltılı ve arka planlı yalnızca ad; oyunun isim etiketi (tek renk, arka plansız) ya da hiçbir şey. Tık — sonraki, sağ tık — önceki |
| "Tıkla" ipucu | Başın üstündeki son satır. Tıkla — değiştir |
| Ad stili | Parıltı, geçiş, dalga, gökkuşağı ya da hiçbiri. Hazır adda da kendi adında da çalışır. Tık — listeden seç |
| Açar | Köylüye tıklayınca ne olur. Tık — listeden seç |
| Buraya taşı | Şu an durduğun yere gelir. Shift+tık — taşı |
| Geri al | Hologramlar, tüccarlar, heykeller, kasalar, madenler. Sunucu yeniden başlayana kadar hatırlar. Tık — sonuncuyu geri al |

<a id="editor-recipes"></a>
### Hazır tarifler (1.5.6)

- **Meydanın ortasında iki yüzden de okunan bir tabela.** «Bakış» → kuzeye → «Yazı iki yüzde» → açık.
- **Kurallar panosu.** `info` hologramını koyun → «Metin» → başlığı ve satırları yazın, örneğin `&eYapıları bozma\n&eNazik ol` → satıra sağ tıklayıp stil verin.
- **Köylünün üstünde yalnızca güzel bir ad.** Köylü kartı → «Başın üstünde» → «yalnızca ad, stilli» çıkana kadar tıklayın → «Ad stili».
- **Her satırın altında şerit ve aralarında boşluk.** «Arka plan türü» → satır satır → «Satır arası boşluk» → 0.1 ya da 0.2 → «Yan boşluk» → 4.
- **Harfler arka plandan taşıyor ya da metin kenara değiyor.** «Üst boşluk» → 0.3, «Yan boşluk» → 8.
- **«Açmak için tıkla» satırı olmadan.** «Tıkla» ipucu → kapalı. Tıklama yine çalışır.
- **Yan yana üç oynama süresi sıralaması.** `online-top-day`, `online-top-week` ve `online-top-all` koyun.
- **Yan yana üç öldürme sıralaması (1.5.7).** `kills-top-day`, `kills-top-week` ve `kills-top-all` koy.
- **Aynısından ikinci merkez (1.5.7).** İçine gir → "Haritayı buraya kopyala" → ilk merkez → Shift+tık. [Ayrıntılar](#editor-copy).
- **Maden ve yanında alıcı.** [Altın balta](#golden-axe) → iki köşe → [Maden veya hızarhane] → bir karışım, Shift+sol tık. Tabelanın olacağı yerde dur: madenin kartı → "Hologram koy". Sonra madenin yanında dur: "Tüccar koy" → "Kaynak alıcısı". Oyuncular kazar ve hemen orada satar.
- **Sıralamalar meydanı.** `top`, `kills-top`, `online-top` ve aralarına `awards` koy: ilk sıraların ne aldığını gösterir. Her kartta "Bakış" → gereken yön. Sonra "Sıralama heykelleri koy": her panonun önüne bir kürsü.
- **Rastgele ışınlanma (RTP) alanı.** Çukurun üstünde veya portalın yanında dur ve `rtp` koy. Bu yalnızca bir tabela: ışınlamayı senin RTP eklentin yapar.
- **Hub'da başka bir haritanın sıralaması.** "Hologram ya da düğme koy" → üstteki harita → haritayı seç → Shift+sol tık. Hologram hub'da durur ama seçtiğin haritanın parasını ve sıralamalarını gösterir.
- **Kaybolan hologramı bulmak.** "Hologramlar" → huni → "bölümlere göre" → üzerine tıkla → "Yanına ışınlan".

<p align="center"><a href="images/gallery/1.5.6-tops.png"><img src="images/gallery/1.5.6-tops.png" alt="En zenginlerin ve klanların kürsüleri; sıralamalar ve ödülleri" width="800"></a><br><sub>En zenginlerin ve klanların kürsüleri; sıralamalar ve ödülleri</sub></p>

<p align="center"><a href="images/gallery/1.5.6-hub.png"><img src="images/gallery/1.5.6-hub.png" alt="Hub tabelası, tezgâhta bir tüccar, RTP alanı" width="800"></a><br><sub>Hub tabelası, tezgâhta bir tüccar, RTP alanı</sub></p>

<a id="editor-mines"></a>
### Madenler ve hızarhaneler: adım adım (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-mine.png"><img src="images/gallery/1.5.6-mine.png" alt="Alıcılı bir maden; oyuncunun kendi seviyesini gösteren maden ve hızarhane hologramları" width="800"></a><br><sub>Alıcılı bir maden; oyuncunun kendi seviyesini gösteren maden ve hızarhane hologramları</sub></p>

<a id="golden-axe"></a>
> **Eklentinin altın baltası — nasıl alınır.** İki yol var, balta aynı:
>
> - en hızlısı: `/ibmine wand` yaz;
> - ya da fareyle: `/ibe editor` → "Madenler ve hızarhaneler" veya "Mülkler" → "Eklentinin altın baltasını al".
>
> Adı "İşaretleme baltası · IB Economy". Sandıktan alınan sıradan tahta ya da altın balta hiçbir şey işaretlemez: köşeleri yalnızca bu koyar. Bloğa **sol tık** — köşe 1, **sağ tık** — köşe 2. WorldEdit seçimi de olur. Kim alabilir: operatörler; ya da komut için `ibeconomy.mine.admin`, düzenleyici için `ibeconomy.admin` yetkisi ver. Başka görünüm — `game/mines-settings.yml` içinde `mines.wand-item`.

1. `/ibe editor` → [Eklentinin altın baltasını](#golden-axe) al: `/ibmine wand` komutuyla ya da burada "Madenler ve hızarhaneler" → "Eklentinin altın baltasını al". Bloğa sol tık bir köşeyi, sağ tık karşı köşeyi işaretler. İki köşe bir kutu oluşturur: aradaki her şey maden olur.
2. İki köşe de işaretlenince sohbet buraya ne geleceğini sorar: [Maden veya hızarhane] seç. Aynı pencere düzenleyicide de var: "Yeni maden".
3. Bir karışımın üzerine gel ve içindekileri oku. **Shift+sol tık** madeni oluşturur, ad kendiliğinden seçilir: `mine-1`.
4. Madeni elle mi yaptın? Kopyayı seç: her blok hatırlanır ve aynen geri konur.
5. Hızarhane için **ağaçların zaten durduğu** yeri işaretle ve ormanı seç. Eklenti ağaçları kendi bulur.
6. Listede tüm madenler ve hızarhaneler, uzaklıkları ve kalan miktar görünür. "Göster" düğmesi yalnızca madenleri veya hızarhaneleri bırakır. Tıklayınca kartı açılır.
7. Işınlanma seni sağlam zemine, 2 blok yanına, ona dönük bırakır.

**Hub veya spawn WorldGuard ile korumalı mı?** Elle hiçbir şey ayarlamana gerek yok. Başka bir bölgenin içindeki maden yalnızca kendini açar: oyuncular madende blok kırabilir ama koyamaz, çevre korumalı kalır. Eklenti, çevredeki bölgeden yüksek öncelikli `ibe-mine-<ad>` bölgesini kendi oluşturur. Orada zaten çalışmayan bir maden varsa kartını aç ve "Korumalı alanda çalışır" seçeneğini aç. Hızarhane her korumalı alanda kendiliğinden çalışır. İstemiyorsan: `game/mines-settings.yml` içinde `mines.open-in-regions: false`.

| Düğme | Ne yapar |
|---|---|
| Şimdi doldur | Tüm cevheri geri koyar, içerideki oyuncular yukarı çıkar. |
| Hologram koy (1.5.6) | Shift+sol tık — bu madenin hologramı durduğun yerde belirir: kalan maden, sayaç ve oyuncunun kendi seviyesi. Shift+sağ tık — seviyesiz. Hızarhanenin kartında da aynı düğme var |
| Dolma aralığı, dk | 0 — süreyle dolmaz. Tık — +5, sağ tık — −5; Shift ile — 1'er |
| Kazılınca dolar | Süreyle birlikte: hangisi önce olursa. 0 — yalnız süreyle. Tık — +5, sağ tık — −5; Shift ile — 1'er |
| Cevher ve bloklar | Maden neyden oluşur ve her birinden ne kadar. Tık — aç |
| Yeniden hatırla | Madeni elle değiştirdiysen eklenti şu anki halini hatırlar. |
| Korumalı alanda çalışır | Açık — hub veya spawn korumalı olsa da oyuncular bu madende blok kırar. Blok koymak yasak, çevresi aynı. Tıkla — değiştir |
| Öncelik | Çevredeki bölgeden yüksek olmalı. Tık — +5, sağ tık — −5; Shift ile — 1'er |
| Madeni sil | Bloklar kalır, yalnızca dolmayı bırakır. "Geri al" ile geri gelir. Shift+tık — sil |

<a id="editor-realty"></a>
### Mülkler: fareyle satış ve kiralama (1.5.6)

<p align="center"><a href="images/gallery/1.5.6-realty.png"><img src="images/gallery/1.5.6-realty.png" alt="Satılık yeni ev ve duvarındaki tabela" width="800"></a><br><sub>Satılık yeni ev ve duvarındaki tabela</sub></p>

1. WorldGuard 7 eklentisi gerekir: evi korur ve içinde yalnızca alıcının inşa etmesine izin verir.
2. [Eklentinin altın baltasını](#golden-axe) al (`/ibmine wand`) ve evin iki karşı köşesini işaretle. Daireyi zeminden tavana kadar; arsa için yerde iki köşe yeter, sonra "Yükseklik" seçeneğini "dipten göğe" yap.
3. Sohbette [Mülk] seç ya da `/ibe editor` → "Mülk oluştur".
4. Satış veya kira seç. Kirada gün sayısını da ayarla: fiyat bu günlerin tamamı içindir.
5. Para birimini seç: dolar, yakut veya başka biri. Her para biriminin burada kendi fiyatı var, yani 10.000 dolar asla 10.000 yakut olmaz.
6. Fiyatı kırmızı ve yeşil düğmelerle değiştir. "Fiyat adımı", bir tıkın ne kadar değiştirdiğidir: 1, 5, 10, 50, 100, 500, 1000 ve ötesi. Shift+tık on adımdır. Ya da fiyata tıkla ve bir sayı yaz.
7. Oluşturmak için yeşil bloğa tıkla. Oyuncular evi hemen `/realty` içinde görür ve oradan alır.
8. Sonradan değiştirmek için: `/ibe editor` → "Mülkler" → ev. "Kaydet" düğmesine basana kadar oyuncular eski fiyatı görür.

- **Her yanda "Satılık".** Yeni ev kendiliğinden dört yazı alır: her kenarın ortasında, dışa dönük, ikinci blok yüksekliğinde, ad ve fiyatla. Komşunun duvarı engelse yazı yana kayar. Oyuncunun tıklaması satın alır veya kiralar, yöneticinin Shift+sağ tıkı kartı açar. Ev doluyken yazı yoktur. Tek ev: kartında "Yanlardaki yazılar"; hepsi: listenin üstündeki tabela. 1.5.6 öncesi evler, sen açana kadar yazı almaz. Yönler, yükseklik ve görünüm: `land/realty.yml` → `realty.label`, `holograms-templates.yml` içindeki `house` şablonu.
- **Başka bir korumalı alanın içinde** (hub, şehir, birinin arsası). Öncelik 0 ile oraya yerleşmez: pencere hangi bölgenin engellediğini ve hangi sayının yettiğini gösterir. "Öncelik" değerini artır, içine yerleşir. Bir tık 5, Shift ile 1.
- **Binadaki daireler.** Bina 25 öncelikli sıradan bir korumalı bölge olarak kalabilir, satılık olması gerekmez. Bir daireyi zeminden tavana işaretle, önceliği 30 yap ve oluştur, sonra bir sonrakini: fiyat, para birimi ve öncelik kalır. Alıcı yalnızca kendi dairesinde inşa eder.
- **Satın alınmış.** Kalıcı alınan evin fiyatı artık değişmez. "Geri al" onu boşaltır; para kendiliğinden iade edilmez.
- **Silmek** düzenleyicinin oluşturduğu WorldGuard bölgesini de kaldırır. Bloklar ve kendi bölgelerin kalır. "Geri al" her şeyi geri getirir.

| Düğme | Ne yapar |
|---|---|
| Satış veya kira | Satış — bir kez, kalıcı alınır. Kira — birkaç gün için ödenir, sonra yine boşalır. Tıkla — değiştir |
| Para birimi | Her para biriminin kendi fiyatı var. Tık — sonraki, sağ tık — önceki |
| Fiyat | Yandaki düğmelerle değiştir veya kendi sayını yaz. Tık — sohbete yaz |
| Fiyat adımı | Bir tık ne kadar değiştirir: 1, 5, 10, 50, 100, 500, 1000, 5000… Tık — artır, sağ tık — azalt |
| Kira süresi | Fiyat bu günlerin tamamı içindir. Oyuncu kirayı uzatabilir. Tık — +1, sağ tık — −1; Shift ile — 7'şer |
| Öncelik | Bölgeler çakışınca hangisi üstün: sayısı büyük olan. Tık — +5, sağ tık — −5; Shift ile — 1'er |
| Yükseklik | İşaretlendiği gibi — daire veya kat için. Dipten göğe — arsa için: yerde iki köşe yeter. Tıkla — değiştir |
| Ad | Oyuncular listede görür. Kendi seçilir ya da sen yaz. Tık — sohbete yaz |
| Yanlardaki yazılar | Her kenarın ortasında dışa dönük "Satılık" ve fiyat. Tıklayınca alınır. Dolunca kaybolur, boşalınca döner. Tıkla — değiştir |
| Geri al | Ev yeniden boşalır. Para iade edilmez: gerekirse kendin ver — /eco give. |
| Kaydet | Basana kadar oyuncular eski fiyatı görür. |
| Sil | İlan ve WorldGuard bölgesi gider, bloklar kalır. Geri alınabilir. Shift+tık — sil |

<a id="editor-resize"></a>
### Evin, madenin ya da kerestehanenin boyutunu değiştir (1.5.7)

Evi yükselttin ya da madeni genişlettin mi? Silip yeniden kurmak gerekmez.

1. `/ibe editor` → "Mülkler" ya da "Madenler ve hızarhaneler" → istediğin ev ya da maden → "Boyutu değiştir". Eklentinin altın baltası artık elinde.
2. İki **yeni** karşılıklı köşe işaretle: sol tık birincisi, sağ tık ikincisi.
3. Sohbette **[Boyutu değiştir: …]** düğmesi çıkar. Bas, boyut değişir. Karttan da olur: "Boyutu değiştir" üzerine Shift+sol tık.

| Ne | Ne kalır, ne değişir |
|---|---|
| Ev | Ad, fiyat, sahip, kira süresi ve WorldGuard bayrakları kalır. "Satılık" yazıları kendiliğinden yeni duvarlara geçer. Ev doluysa sahibinin alanı da değişir |
| Hazır karışımdan maden | Yeni köşelerin içindeki her şey cevher olur. Dışarıda kalana dokunulmaz |
| Yapının kopyası olan maden | Yeni köşelerin içindeki blokları şimdiki hâliyle hatırlar |
| Kerestehane | Yeni köşelerin içindeki ağaçları yeniden bulur |

- Başka bir bölge mi engelliyor? Evin "Öncelik" değerini onunkinden yükseğe çıkar, "Kaydet" düğmesine bas ve yeniden dene.
- Vazgeçtin mi? "Geri al", düzenleyicinin üstündeki saat.
- Madenin yeni boyutunu geri alınca bloklar da döner: her şey eskisi gibi olur.

<a id="editor-copy"></a>
### Birkaç aynı merkez: haritayı kopyala (1.5.7)

Bir merkez hazır, yanında aynısından iki boş merkez mi var? Hologramlar, düğmeler, tüccarlar, heykeller, kasalar, madenler ve kerestehaneler tek tıkla oraya yerleşir.

<p align="center"><a href="images/gallery/1.5.7-copy.png"><img src="images/gallery/1.5.7-copy.png" alt="Hangi hub · Ne, nereye" width="700"></a><br><sub>Hangi hub · Ne, nereye</sub></p>

**Tek sunucuda**

1. **Boş** merkeze gir, her şeyin duracağı yere.
2. `/ibe editor` → "Haritayı buraya kopyala". Kopyalanacak merkezi seç: her birinin altında orada ne kadar şey olduğu yazar.
3. Bir kısmı gerekmiyor mu? Simgesine tıkla, kapanır.
4. "Nereye": yapıların nasıl eşleştiğini seç (aşağıdaki tablo).
5. "… içine yapıştır" üzerine **Shift+tık**. Bitti.

| Nereye | Ne zaman seçilir |
|---|---|
| "aynı koordinatlar" | İkinci merkezin dünyası klasör olarak kopyalandı: her şeyin koordinatı aynı |
| "spawn'dan spawn'a" | Yapı aynı ama başka yere yapıştırılmış, doğma noktası yapının aynı yerinde |
| "durduğun yerden" | Doğma noktası farklı. İlk merkezdeki doğma noktasının yeni yapıdaki karşılığında dur ve pencereyi aç |

**Adlar kendiliğinden uyar.** `Anarchy_Hub` dünyasını `Anarchy_Hub3` dünyasına kopyalarsın: `Anarchy_Hub` dünyasına bağlı hologram `Anarchy_Hub3` dünyasına bağlanır, "dünyaya git" düğmesi de. Anarşi'nin ortak sıralamaları ve parası ortak kalır: orada merkez değil harita grubu yazar. Komutlar için eklenti sıradaki boş adı alır: `top-1` → `top-2`.

- Yeni merkezde aynı yerde zaten duran şey ikinci kez konmaz. İlk merkeze bir şey ekledin mi, yeniden basman yeter.
- Evler kopyalanmaz: sahipleri var.
- Kerestehane ağaç dikmez: yeni merkezde zaten duran ağaçları bulur. Orada ağaç yoksa eklenti bunu yazar ve kerestehaneyi oluşturmaz.
- "Geri al" tüm kopyayı bir seferde kaldırır. Madenlerin yerine eski bloklar, hatta içi dolu sandıklar geri gelir. Sunucu yeniden başlayana kadar çalışır.
- Beş iznin hepsi gerekir: `ibeconomy.holo`, `ibeconomy.trader.admin`, `ibeconomy.statues.admin`, `ibeconomy.case.admin`, `ibeconomy.mine.admin`.

**Farklı sunuculardaki merkezler** (Velocity ya da BungeeCord ağı)

1. Merkezi hazır olan sunucuda içinde dur, aynı pencereyi aç ve "… kopyasını dosyaya kaydet" üzerine **Shift+tık** yap. `plugins/IBEconomy/copies/<dünya>.yml` dosyası oluşur.
2. Bu dosyayı ikinci sunucudaki `plugins/IBEconomy/copies` klasörüne koy. Klasör yoksa oluştur. Yeniden başlatma gerekmez.
3. İkinci sunucuda yeni merkeze gir ve "Haritayı buraya kopyala" penceresini aç. Dosya listede dünyalardan sonra durur.
4. Gerisi aynı: onu seç, ne kopyalanacak, nereye, yapıştır.

- İki sunucuda da 1.5.7 ya da daha yeni sürüm gerekir.
- **Kendi** kasaların ya da hologram şablonların mı var? `cases/cases-templates.yml` ve `holograms/holograms-templates.yml` dosyalarını da taşı, yoksa eklenti bulamadığını sohbete yazar ve yalnızca onu atlar.
- Sunucular aynı veritabanını kullanıyorsa sıralamalar ve para ortaktır: [nasıl yapılır](NETWORK.tr.md).

<a id="editor-menus"></a>
### Menüler ve 9. yuvadaki saat fareyle (1.5.7)

`menus/` klasöründeki dosyaları artık açman gerekmez.

<p align="center"><a href="images/gallery/1.5.7-menus.png"><img src="images/gallery/1.5.7-menus.png" alt="Düzenleyicide hub menüsü, ayarları, başlık rengi ve boş hücre dolgusu" width="700"></a><br><sub>Düzenleyicide hub menüsü, ayarları, başlık rengi ve boş hücre dolgusu</sub></p>

1. `/ibe editor` → "Menüler". Tüm menüler burada: `hub`, `anarchy`, `survival`, sunucu seçimi ve seninkiler. Tıkla — düzenle, sağ tık — oyuncu gibi aç.
2. Menü **oyuncuların gördüğü hâliyle** açılır. Doğrudan orada değiştir:

| İşlem | Ne olur |
|---|---|
| Düğmeye tıkla | Kartı |
| Boş hücreye tıkla | Oraya yeni düğme |
| Düğmeye Shift+tık, sonra başka hücreye tık | Taşı. Orada düğme varsa yer değiştirirler |
| Shift+sağ tık | Düğmeyi bu hücreden kaldır |
| "Menünün kendisi" | Başlık, Sıra sayısı, [Bu menü nerede açılır](#menu-maps), Çerçeve, Boş hücre dolgusu |
| "Oyuncu gibi bak" | Kontrol için gerçek menü |

3. Düğme kartında: "Ad", "Adın altındaki satırlar", "Simge", "Her tıklama", "İzin", "Miktar", "Parlar". Simgeyi değiştirmek için pencerenin altında **kendi envanterindeki bir eşyaya tıkla**.
4. "Her tıklama" — düğmenin ne yaptığı: eklentinin tüm eylemlerinin açıklamalı listesi. İlk sırada "Kendi komutun" var: oraya herhangi bir eklentinin komutu yazılır. Simge, ad ve açıklama eylemle birlikte gelir: [ayrıntılar](#menu-buttons).
5. "Yeni menü": Latin harfleriyle kısa bir ad yaz, boş bir menün olur. `/ibmenus open <ad>` ile ya da `open:<ad>` eylemli herhangi bir düğme, hologram veya köylüyle açılır.

**Örnek: warp düğmesi.** Boş hücreye tıkla → envanterindeki elmas kılıca tıkla → "Ad": `&cArena` → "Her tıklama" → "Kendi komutun" → `warp pvp`. Oyuncu tıklayınca menü kendiliğinden kapanır.

**9. yuvadaki saat.** "Menüler" → "Eldeki menü eşyası": her haritanın kendi eşyası var. Simge, yuva, ad, hangi haritalarda verildiği ve hangi menüyü açtığı değişir. "Genel ayarlar": Q ile gizlenir mi, taşınabilir mi, sol tıkla açılır mı.

- Her şey son tıktan bir saniye sonra çalışır, dosyalardaki açıklamalar kalır, "Geri al" her adımı geri alır.
- Altı sıralı menü tamamen sığmaz: "Alt sıralar" düğmesi kalanını gösterir.
- Bir hücrede farklı izinler ve haritalar için birkaç düğme olabilir: tıklayınca liste açılır. Kırmızı satır — bu düğmeyi şu an görmüyorsun.
- Kendi menülerindeki fiyatlı ürünler (`shop:`) ve koşullar (`requirement`) yalnızca dosyada değişir. İzin — `ibeconomy.menus.admin`.
- **Hazır menünün kopyası.** Yeni menünün adından sonra "Boş menü" ya da listeden bir menü seçin. Menünün içinde de "Başka menüden kopyala" düğmesi vardır: düğmeler, başlık, satırlar ve çerçeve oradaki gibi olur; haritalar, komut ve eldeki eşya kendisinin kalır.
- **Menü silmek.** Listede Shift+sağ tık, sizin eklediğiniz menüyü siler. Eklentinin menüleri (`hub`, `anarchy`, `survival`, sunucu seçimi, `traders`, örnekler) yalnızca düzenlenir.
- **Haritalar tıklamayla.** "Bu menü nerede açılır" satırı sunucunun bütün haritalarını gösterir: bir tık seçer, ikincisi kaldırır. Harita listede yoksa: "Kendi değerin".

<a id="menu-buttons"></a>
#### Eklentinin düğmesi kendini adlandırır: simge, ad ve açıklama (1.5.8)

1. `/ibe editor` → "Menüler" → menün → boş bir hücreye tıkla.
2. "Her tıklama" → düğmenin neyi açacağını seç, örneğin "Güçlendiriciler".
3. Hazır: düğmede deneyim şişesi, "Güçlendiriciler" adı ve açıklama var. Hiçbir şey yazman gerekmez.

<p align="center"><a href="images/gallery/1.5.8-button.png"><img src="images/gallery/1.5.8-button.png" alt="Yeni düğme, eklentinin çevirdiği satırlar ve &quot;Eklentideki görünüm&quot;" width="700"></a><br><sub>Yeni düğme, eklentinin çevirdiği satırlar ve "Eklentideki görünüm"</sub></p>

**Ad ve açıklama 10 dilde.** Oyunu Türkçe olan `Güçlendiriciler`, İngilizce olan `Boosters`, Rusça olan `Бустеры` görür. Kart böyle bir satırı "✔ Eklentinin metni" ile işaretler. İşaretsiz satır senindir, herkes onu yazdığın gibi görür.

**Kendine göre mi olsun?** Aynı kartta istediğini değiştir:

| Ne değişecek | Nasıl |
|---|---|
| Simge | Pencerenin altındaki envanterinde herhangi bir eşyaya tıkla |
| Ad | "Ad" → sohbete yaz |
| Açıklama | "Adın altındaki satırlar" → satıra tıkla → sohbete yaz. Uzun metin kendiliğinden satırlara bölünür |

- Kendi metnini bütün oyuncular aynı görür, hangi dilde yazdıysan o dilde. O da çevrilsin mi? Kendi anahtarını `lang/tr.yml` (`my-pyramid: "Piramit istasyonu"`), `lang/en.yml` (`my-pyramid: "Pyramid station"`) ve diğer dillere ekle, `/ibe reload` çalıştır ve düğmenin satırına `{t:my-pyramid}` yaz.
- Düğmeye başka bir eylem seçersen yalnız eklentinin koyduğu değişir. Kendi adın, açıklaman ve simgen kalır.
- Kartın altındaki **"Eklentideki görünüm"** eklentinin simgesini, adını ve açıklamasını yeniden koyar. Daha önce elle adlandırdığın düğmeler için de işe yarar: düğmeyi aç, tıkla, bütün dilleri konuşsun. Saat (geri al) eski görünümü getirir.
- Eskiden başka bir şey açan eklenti düğmesi (Anarşi menüsünü kopyalayıp meslekleri güçlendiricilere çevirdin) tümüyle değişir: hem simge hem metin.
- "Kendi komutun" için eklenti bir ad bilmez: simgeyi ve adı kendin koy.

**Menü dosyasında** bunlar iki etikettir. Elle de yazabilirsin, eylem listedekilerden herhangi biri olabilir: `bank`, `daily`, `case:common`, `store:survival:food`, `open:hub`.

```yaml
  boosters:
    slot: 13
    material: EXPERIENCE_BOTTLE
    name: "&e{action-name:boosters}"
    lore: ["{action-about:boosters}", "", "{t:look-open}"]
    actions:
      any: ["[sound] UI_BUTTON_CLICK", "[action] boosters"]
```

`{action-name:eylem}` addır, `{action-about:eylem}` açıklamadır.

<a id="menu-maps"></a>
#### Menü hangi haritalarda açılır

Menü → "Menünün kendisi" → "Bu menü nerede açılır". Bu ayar, bir haritanın menüsünün başka haritada açılmasını önler. Anarşi menüsünde Anarşi'nin RTP'si ve bağış pazarı var, Survival'da işleri yok.

| Seçilen | Nerede açılır |
|---|---|
| Hiçbir harita | Her yerde. Sınırlamak istemiyorsan böyle bırak |
| Anarşi | Yalnız Anarşi'de |
| Anarşi ve hub | İkisinde de |

- Diğer haritalarda menüyü hiçbir şey açmaz: ne komut, ne saat, ne düğme, ne hologram, ne köylü. Oyuncu hangi haritalarda çalıştığını sohbette görür.
- **Bir simge bütün harita grubudur**, `config.yml` içindeki `world-groups`'tan: o haritanın hub'ı, kendisi, Nether'ı ve End'i. Tek bir dünya yalnız hiçbir grupta değilse seçilir.
- Bir tık haritayı seçer (yeşil olur), ikinci tık kaldırır.
- **Örnek.** Old haritası için `old` menün var: Old'u seç. Onu ortak hub'daki bir düğme de açıyorsa hub'ı da seç.
- Eldeki saatin hangi menüyü açtığı başka yerde ayarlanır: "Menüler" → "Eldeki menü eşyası".

<a id="menu-frame"></a>
#### Çerçeve, dolgu ve üzerlerindeki yazılar (1.5.8)

<p align="center"><a href="images/gallery/1.5.7-shop.png"><img src="images/gallery/1.5.7-shop.png" alt="Bağış mağazası, rütbeler ve harita seçimi, düzenleyicide süslendi. Bu bir örnek, seninkini istediğin gibi yap" width="700"></a><br><sub>Bağış mağazası, rütbeler ve harita seçimi, düzenleyicide süslendi. Bu bir örnek, seninkini istediğin gibi yap</sub></p>

Camı hücre hücre koymak gerekmez. Menü → "Menünün kendisi":

| Düğme | Tık | Shift+sağ tık |
|---|---|---|
| "Başlık rengi" | 16 renkten birini ya da kendininkini seç | Eskisine dön |
| "Çerçeve": pencerenin kenarlarında cam | 16 renkten birini seç | Kaldır |
| "Boş hücre dolgusu": düğmesiz bütün hücrelerde cam | 16 renkten birini seç | Kaldır |
| "Çerçevedeki yazı" | Satır satır | — |
| "Boş hücrelerdeki yazı" | Satır satır | — |

**Örnek: yazılı kırmızı çerçeve.** "Çerçeve" → "Kırmızı". Sonra "Çerçevedeki yazı" → "Yeni satır" → sohbete `&6&lSunucum`, bir daha "Yeni satır" → `&7Her cuma indirim`. Çerçevenin üzerine gelince başlık, altında yazı görünür.

- **"Başlık rengi"** yalnız rengi değiştirir: sözler ve 10 çeviri kalır. Adın kendisi "Başlık": tıkla ve sohbete yaz, örneğin `&4Menüm`. Kendi adını herkes aynı görür.
- İlk satır başlıktır, ötekiler altına gelir, istediğin kadar. Uzun yazı kendiliğinden satırlara bölünür.
- Düğmeler yerinde kalır: çerçeve ve dolgu yalnız boş hücreleri kaplar. Yeni düğmeyi doğrudan camın üstüne koy.
- Cam yerine herhangi bir eşya olabilir: renk listesindeyken envanterinden bir eşyaya tıkla.
- Her menünün kendi çerçevesi var. Bağış mağazasında, koruma bloğu mağazasında ve hub'daki "hangi harita?" pencerelerinde de aynı ayarlar var; onlar için mağaza ve harita listelerinin üstündeki "Harita seçilen pencere" düğmesine bas. Rütbeler penceresinde bu alttaki "Süsleme" düğmesidir; dolu bir hücreye tıklamak orada hemen rütbe ekler.
- Anarşi ve Survival menülerindeki renkli köşeler çerçeve değil, sıradan düğmedir. Simgeyi ya da yazıyı değiştirmek için köşeye tıkla; Shift+sağ tık kaldırır.
- Dosyada: `frame: RED_STAINED_GLASS_PANE`, `fill: ""`, `frame-lore: ["&6&lSunucum", "&7Yazı"]`, `fill-lore: []`. Boşsa cam da yazı da yok.

<a id="editor-shops"></a>
### Bağış mağazası ve koruma bloğu mağazası fareyle (1.5.7)

İki mağaza da `/ibe editor` → "Menüler" listesinin başındadır. Yetki — `ibeconomy.admin`.

**Bağış mağazası.** "Menüler" → "Bağış mağazası". Listede ortak mağaza (kendi mağazası olmayan haritalar için), haritaların mağazaları ve adı olanlar (`vip`, `legend`…) vardır. Tıklayın, oyuncuların gördüğü gibi açılır.

| İşlem | Ne olur |
|---|---|
| Ürüne tıklama | Kartı: hangi anahtar, fiyat, para birimi, ad, satırlar, simge, komut, indirim |
| Boş kareye tıklama | Yeni ürün: listedeki herhangi bir kasanın anahtarı veya "Komutlu kendi ürününüz" |
| Ürüne Shift+tık, sonra başka kareye tık | Taşıma. Orada bir şey varsa yer değiştirirler |
| Shift+sağ tık | Mağazadan kaldırma |
| "Mağazanın kendisi" | Başlık, satır sayısı, günün indirimi, mağazanın kime açıldığı |

- **Başka anahtar:** kart → "Hangi anahtar" → kasayı seçin. Komut ve ad kendiliğinden değişir. Aynı yerde Shift+tık — bir seferde iki, üç anahtar.
- **Fiyat:** tık +10, sağ tık −10, Shift+tık — sayıyı yazın. Yanında "Para birimi": yakut, dolar veya kendi para biriminiz.
- **Simge:** kartı açın ve aşağıda kendi envanterinizdeki bir eşyaya tıklayın.
- **Bir haritaya ayrı mağaza:** mağaza listesinde "Bir harita için ayrı mağaza". Ortak mağazanın kopyası olarak başlar, sonra ayrı değiştirirsiniz.

**Koruma bloğu mağazası.** "Menüler" → "Koruma bloğu mağazası" → haritayı seçin. Tüm blok türleri buradadır. **Gri, fiyat 0 demektir: satılmıyor.**

1. Gri bir bloğa tıklayın, örneğin demire.
2. "Fiyat": Shift+tık ve `500` yazın. Geri dönün: blok renklendi, oyuncular onu `/privat shop` içinde görüyor.
3. "Para birimi": değiştirmezseniz haritanın normal parası (dolar). Netherit yakutla satılır.
4. "Koruma olarak ne geçer": "herhangi bir blok" — satın alınan da üretilen de çalışır; "yalnızca satın alınan" — yalnızca mağazanın bloğu.

Bloğu satıştan çekmek için fiyatı 0 yapın. Her haritanın fiyatları ayrıdır: Anarşi ve Hayatta Kalma ayrı değiştirilir.

- Boyut ve kalpler yeni korumalar için geçerlidir, duranlar eskisi gibi kalır. Bloğun kendisi yalnızca `config.yml` içinde değişir: eski blokla duran korumalar çalışmaz olurdu.
- Her adımı "Geri al" geri alır.

**Koruma blokları hakkında dahası:**

- **Kendi bloğunuz.** Listenin üstünde "Kendi koruma bloğunuz": hazır birini seçin ya da kendi envanterinizdeki tam bir bloğa tıklayın (mod blokları da olur), adını yazın ve fiyat koyun. Yalnızca mağazadan alınmışsa korur; duvardaki taş tuğlalar sıradan kalır. Haritada bu türden koruma yokken Shift+sağ tık türü siler.
- **Üretilebilen ücretsiz koruma.** Bloğunuza tıklayıp "Koruma olarak ne geçer" ayarını "herhangi bir blok" yapın, fiyat 0: mağazada görünmez, ama böyle bir bloğu üreten ya da kazıp koyan koruma alır. İnşaat için Shift basılı tutun, sıradan blok konur. Kimsenin inşaatta kullanmadığı bir blok seçin, örneğin saman balyası ya da sünger.
- **Harita seçilen pencere** ayrı ayarlanır: harita listesinin üstündeki "Harita seçilen pencere" düğmesi, içinde başlık, çerçeve ve dolgu. Bir haritanın renkleri yalnızca kendi penceresinde kalır. Alt ortadaki düğme, mağazayı köylü ya da hologram açtıysa "Kapat", oyuncu bir menüden geldiyse "Geri" olur.
- **Başka haritada aynı fiyatlar.** Değişecek haritayı açın → "Başka haritadaki gibi" → ayarladığınız haritayı seçin. Tık — yalnızca fiyatlar, eksik bloklar eklenir. Shift+tık — hepsi: boyutlar, yükseklik, kalpler ve pencere de.
- **Mağaza penceresi.** "Mağaza penceresi": bloğa Shift+tık, sonra kareye — blok taşınır. "Satırlar, çerçeve, başlık" — 1 ile 6 arası satır, cam çerçeve, dolgu, kendi başlığınız.
- **Harita mı eksik?** Koruması olmayan haritalar listede gridir: tıklayın ve ayarların hangi haritadan alınacağını seçin. Haritayı kapatmak için: "Genel ayarlar" → "Bu haritada korumalar".
- **Aynı türden çok harita** (anarchy1, anarchy2…) hem sizde hem hub'daki oyuncularda tek düğme altındadır, diğerlerinin kendi düğmesi vardır. Kendi grubunuz — "Genel ayarlar" içinde "Hangi haritalarla birlikte".

**Menüde düzenleyici düğmesi.** Düğmenin kartı → "Her tıklama" → "IB Economy düzenleyicisi": `ibeconomy.menu.admin` yetkisi, ad ve simge kendiliğinden konur, oyuncular görmez.

**Bağış mağazası ve rütbeler ayrı şeylerdir (1.5.7).** "Bağış mağazası" — tüm kasaların anahtarları ve setler: başlangıç seti ücretsizdir ve bir kez alınır, madenci, inşaatçı, çiftçi ve savaşçı setleri yakutladır. "Ayrıcalıklar" — bütün rütbelerin penceresi (`game/ranks.yml`, `/ranks`). Her birinin kendi düğmesi, hologramı (`shop` ve `ranks`), köylüsü (`shop-clerk` ve `rank-seller`) ve `/ibe editor` → "Menüler" içinde kendi satırı vardır.

**Hub'da** dolar yoktur, bu yüzden mağaza önce alınan şeyin hangi haritaya geleceğini sorar; oyuncuyu orada bekler. Tek harita varsa mağaza hemen açılır.

**Rütbeleri düzenlemek.** Shift+tık taşır, boş kareye tık kendi rütbenizi ekler: adını yazın, sohbetteki komutlarla LuckPerms grubunu oluşturun, fiyatını ve ne verdiğini ayarlayın.

**Hangi mağaza nerede.** Ortak olan, kendi mağazası olmayan her haritada açılır. `vip`, `legend`, `mixed` ek örneklerdir: kendiliğinden hiçbir yerde durmaz, yalnızca `shop:vip` eylemli hologram, düğme veya köylüyle ya da `/donateshop vip` ile açılır. Gerekmiyorsa Shift+sağ tık siler. Ürün eklerken `game/kits.yml` içindeki kitleriniz de listededir.

**Güncellemeden sonra.** Hub, Anarşi ve Hayatta Kalma menüleri herkeste yenilenir; sizinkiler `menus/before-1.5.7/` içinde kalır, `maps`, `command` ve `hand-item` satırları taşınır. Hazır rütbeleri satan hub mağazası kalkar, kendi fiyatlarınız kalır (kopya: `shops/shop-before-1.5.7.yml`).

**Mağaza her haritada değil.** "Menüler" → "Bağış mağazası" → "Mağaza hangi haritalarda": bir tık haritayı kapatır. Orada mağaza olmaz, hub da önermez. Dosyada: `donation-shop.disabled-maps`.

<a id="editor-rewards"></a>
### Görevler, işler, ayrıcalıklar ve ödüller fareyle (1.5.7)

`/ibe editor` → "Görevler, işler, ödüller".

| Bölüm | Ne değişir |
|---|---|
| Görevler | Ne yapılacak, kaç kez, her gün mü hafta mı, hangi haritalarda, ödül: para, para birimi, komutlar, bilet XP'si. "Genel ayarlar": günde ve haftada kaç görev |
| İşler | Ad, açıklama, simge ve her blok, yaratık, hasat, balık için ücret. "Genel ayarlar": aynı anda kaç iş, en yüksek seviye, seviye başına ek |
| Ayrıcalıklar | Fiyat, para birimi, gün, maaş, kaç koruma, ilan, ev ve iş, müzayede vergisi, demirci indirimi, "ne verir" satırları, satın alma komutları |
| Sıralama ödülleri | Her sıra ne alır: haftanın ve ayın zenginleri, gün, hafta ve wipe için öldürme ve oyun süresi |
| Yeni oyuncu yolu | Yeni oyuncular için ilk adımlar — [kendi bölümü](#newbie-path) |

**Kart nasıl çalışır.** Sayı: tık — artır, sağ tık — azalt, Shift+tık — kendin yaz. Metin sohbete yazılır, eskisi düğmeyle eklenir. Simge — envanterindeki eşyaya tık. Listeler (komutlar, haritalar, satırlar) satır satır açılır: yeniden yaz, yükselt, kaldır, ekle. "Yeni ekle" kayıt oluşturur, listede Shift+sağ tık siler.

- **"20 ağaç kes" görevi.** Görevler → "Yeni ekle" → `wood-20` → "Ne yapılacak": "Kerestehanede ağaç kes" → "Kaç tane": 20 → "Ödül: para": 500 → "Ad".
- **Madenciye elmas için daha çok öde.** İşler → madenci → "Kırma ücreti" → elmas cevherine tık. Blok yok mu? Envanterinde ona tıkla. Yaratık için çağırma yumurtasına tıkla.
- **30 yerine 60 günlük ayrıcalık.** "Gün" değerini **ve** satın alma komutundaki süreyi değiştir: `… addtemp vip 60d`.
- **Öldürme ödülleri.** Sıralama ödülleri → dönem → "Öldürme, sıraya göre" → boşlukla `5000 3000 1000` yaz: birinci, ikinci ve üçüncü. Kaç sayı varsa o kadar sıra.
- Ayrıcalığın kimde olduğunu LuckPerms grubu belirler: grubun kendisi var olmalı.

İzin — `ibeconomy.admin`.

<a id="editor-search"></a>
### Ayarlarda arama (1.5.7)

Ayar çok, dosyada aradığını bulmak uzun sürer. `/ibe editor` → "Ayarlarda ara" ya da doğrudan `/ibe search tax`.

<p align="center"><a href="images/gallery/1.5.7-search.png"><img src="images/gallery/1.5.7-search.png" alt="/ibe search tax: vergi ayarları" width="560"></a><br><sub>/ibe search tax: vergi ayarları</sub></p>

1. İngilizce ya da Rusça bir kelime yaz: `tax`, `auction`, `hologram`. İki kelime de olur: `auction tax`.
2. Liste açılır: ayarın adı, ne yaptığı, şimdiki ve varsayılan değeri, hangi dosyada olduğu.
3. Tık açar kapatır ya da yeni değer ister. Sağ tık varsayılana döndürür. Hemen çalışır.

- Parolalar, bağlantılar ve webhook'lar noktalarla gizlidir, yalnızca dosyada değişir.
- Veritabanı ve ağ da yalnızca dosyada: yeniden başlatma gerekir.
- Hata mı yaptın? "Geri al". Kısası: `/ibe find`. İzin — `ibeconomy.admin`, oyuncular aramayı görmez.

<a id="orders"></a>
## 31. Alım siparişleri: `/orders`

Tersine açık artırma: oyuncu **neye ihtiyacı olduğunu ve fiyatını** yazar, başkaları getirir. İnşaatçılar («2000 taş tuğla lazım») ve nereden kazanacağını gören yeni oyuncular için kullanışlı.

```text
/orders create diamond 64 60
/orders create hand 1 2500
/orders create netherite_scrap 16 3 rubies
```

1. İlk satır: «tanesi 60'tan 64 elmas alıyorum». Eklenti onay ister ve **3840'ı dondurur** — böylece satıcı her zaman parasını alır.
2. Biri `/orders` açar, siparişe tıklar ve 10 elmas verir. Alıcı çevrimdışı olsa bile hemen 600 eksi vergi alır.
3. 10 elmas alıcının `/ibmail` kutusuna gelir. Siparişe 54 daha gerekir.
4. Kendi siparişine Shift+tık onu kapatır: gelmeyenin parası iade edilir. Aynısı `duration-hours` (7 gün) sonra kendiliğinden olur.

- `hand` tam olarak elindeki eşyayı ister, büyüleri ve adıyla.
- Her haritanın kendi siparişleri var. Hub'dan `/orders anarchy` ile açılır: bakabilir ve sipariş oluşturabilirsin, eşya teslimi yalnızca haritanın kendisinde olur. Menüde sıralama, arama ve «Siparişlerim» var; `/ah` içinde de düğme bulunur.
- `orders.tax` ve `orders.limits` açık artırmadaki gibi [yetki merdivenleridir](#auction-ranks). Vergi hazineye gider.
- Yönetici (`ibeconomy.orders.admin`) Shift+tık ile her siparişi kapatır, para alıcıya döner.

**Sipariş hologramı (1.5.0):** haritada `/ibholo create siparis orders`, hub'da `/ibholo create siparis orders anarchy`. En büyük tutarlı beş sipariş, örneğin «Steve alıyor: 64 × Elmas, tanesi 60$», ve toplam sayı. Tıklama listeyi açar. Kendi şablonlarında: `{orders:5}`, `{orders:total}`, `{orders:map}`.

<p align="center"><img src="images/gallery/1.5.0-holograms.png" alt="Hologramlar: bir haritanın borsa fiyatları ve siparişleri, hub'dan da açılır (1.5.0)" width="800"></p>

<a id="market"></a>
## 32. Borsa ve fiyat geçmişi: `/market`

<p align="center"><img src="images/gallery/1.5.0-market-orders-shops.png" alt="Borsa, alım talepleri, oyuncu dükkânı arama, fiyat geçmişi ve dükkân vitrini (1.5.0)" width="800"></p>

**Borsa** — sunucu eşyaları canlı fiyattan alır ve satar: çok alınırsa artar, çok satılırsa düşer, sonra yavaşça normale döner. Menüde fiyat, günlük değişim ve grafik var; ürüne tıklayıp 1, 16, 64 ya da hepsini al veya sat.

```yaml
# shops/exchange-market.yml
goods:
  IRON_INGOT: auto
  DIAMOND: 90
  NETHERITE_INGOT: {price: 900, min-percent: 70, max-percent: 130, step: 32}
```

- `auto` — taban fiyat, `/sell` fiyatı × `market.sell-price-multiplier` (1.65). Sayı — kendi taban fiyatın.
- Haritanın `/shop` mağazasında kendi fiyatı olan eşya borsada daha ucuz olmaz (1.6.0): mağazada 16 inci 2 200 ise borsada biri 137.50'dir. Borsaya satış eski fiyattadır, yoksa mob çiftlikleri para basardı. Anahtar: `market.shop-floor` veya `/ibe editor` → «Borsa ürünleri» içindeki düğme.
- `step` — kaç adedin fiyatı `market.move-percent` (%5) oynattığı. `min-percent` / `max-percent` — tabandan ne kadar uzaklaşabileceği.

**Neden para basmaz:** alış ve satış fiyatı `spread-percent` kadar farklıdır, yani alıp hemen satmak hep zarardır. Güçlendirici olsa bile oyuncunun kendi `/sell` fiyatının altına satmaz. `daily-sell-limit` günlük kazancı sınırlar. Varsayılan ayarlarla tüccarların aldığından pahalıya satar, onların sattığından ucuza alır. Kendi fiyatını koyarsan tüccarlarınla karşılaştır.

**Örnek.** Demir `/sell` içinde 4, yani taban 6.60. Oyuncular büyük bir yapı için 512 külçe alır — fiyat yaklaşık 7.28 olur, demir saklayanlar daha pahalıya satar. Birkaç gün sonra yine 6.60 civarındadır.

**Fiyat geçmişi** açık artırmadadır: `/ah` içindeki saat düğmesi veya `/ah prices diamond`. Eşyaların 1, 7 ve 30 günde gerçekten kaça satıldığını gösterir; ilan açıklamasında alışılmış tane fiyatı yazar. Yalnızca adsız ve büyüsüz sade eşyalar sayılır.

**Borsa hologramı (1.5.0):** haritada `/ibholo create prices market`, hub'da `/ibholo create prices market anarchy`. Alış ve satış fiyatını ve günün okunu gösterir. Kendi ürünlerin `market` şablonunda: `{market:DIAMOND,EMERALD,COAL}` veya `{market:5}` — en çok değişen beş ürün. Tıklama o haritanın borsasını **hub'dan bile** açar: o haritanın parasıyla ödersin, eşyalar onun `/ibmail` kutusuna gelir. Satış yalnızca haritanın kendisinde yapılır; böylece bir haritanın eşyası başka haritanın parasına dönüşmez. Hologramsız: `/market anarchy`, eylem `market:anarchy`.

<a id="player-shops"></a>
## 33. Oyuncu dükkânları: vitrin ve arama

Dükkân hâlâ sandıktaki `[Trade]` tabelasıdır ([dükkân tabelaları](#signs)):

```text
[Trade]
64
diamond
B 500 : S 400
```

`B` — sahibi 64 elması 500'e satar, `S` — 64 elması 400'e alır. 1.5.0 yenilikleri:

- **Vitrin** — ürün fiyatıyla birlikte sandığın üstünde süzülür. Boş dükkân gösterilmez. Bir sandıktaki birkaç tabela sırayla görünür.
- `/findshop diamond` — bu haritada elmas nerede satılıyor: önce ucuz ve stoklu olanlar; stok, koordinat ve uzaklıkla. `/findshop hand` — elindeki eşya için.
- `/myshops` — dükkânların ve kalan mal; boşlar önce.
- **Sunucu tabelaları** — yöneticilerin `[Buy]` ve `[Sell]` tabelaları da `/findshop` içinde, **Sunucu dükkânı** işaretiyle, harita ve koordinatla görünür. Kapatmak: `player-shops.server-signs: false`. Eski tabela bir tıklamadan sonra listeye girer.

Güncellemeden önce kurulan dükkânlar, tabelalarına ilk kez tıklanınca listeye girer. Işınlanma varsayılan olarak kapalı: PvP haritalarında kaçış yolu olurdu.

```yaml
# plugins/IBEconomy/shops/player-shops.yml
player-shops:
  teleport:
    enabled: true
    cooldown-seconds: 60
```

Oyunculara `ibeconomy.findshop.teleport` da ver. Eklenti dükkânın yanında güvenli yer arar.

<a id="sell-chests"></a>
## 34. Satış sandığı ve satış asası

<p align="center"><img src="images/gallery/1.5.0-menus.png" alt="Yönetici bölümü ve satış sandığı penceresi (1.5.0)" width="800"></p>

**Satış sandığı** dakikada bir içindekileri `/sell` fiyatlarıyla satar. Eşyaları elle koy ya da hunilerle getir. **Satış asası** açabildiğin her sandığın içindekileri sağ tıkla satar. İkisi de yalnızca sahibi çevrimiçiyken çalışır.

`/sellchest` (veya `/ibmenu` içindeki düğme) bir pencere açar: nasıl çalıştığı, bugün daha ne kadar kazanabileceğin, tek tıkla alınan sandık ve asa. `/sellchest info` limiti sohbete yazar.

```text
/sellchest
/sellchest buy
/sellwand buy
/sellchest give Steve 2
/sellwand give Steve 100
/sellwand give Steve 0
```

`give` yöneticiler içindir (`ibeconomy.sellchest.admin`); sayı sandık adedi ya da asa kullanımıdır, `0` — sınırsız asa.

**Günlük sınır katıdır.** Oyuncunun tüm sandıkları ve asası onu paylaşır; «sınırsız» bilerek yoktur, yoksa bir demir çiftliği bir gecede parayı değersizleştirirdi. Sınırı aşan eşyalar yarına kadar sandıkta kalır.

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

**Örnek.** Bir çiftlik günde 3000 külçe verir, tanesi 4 — 12000 eder. 10000 sınırla sandık 2500 külçe satar, 500'ü ertesi günü bekler. VIP hepsini satar.

- Sandığı yalnızca sahibi açıp kırabilir, patlamalar zarar vermez. Kırılınca yine satış sandığı olarak düşer.
- **Asayla başkasının sandığı soyulamaz.** Korumalı bölgelerde (özel bloklar ve WorldGuard bölgeleri) yalnızca bölge sahibinde çalışır — `wand.claims: owner`. Diğer değerler: `members` — üyelerde de, `never` — hiçbir bölgede, `any` — yalnızca koruma eklentisi karar verir. Açamadığın sandıkta, başkasının dükkânında ve satış sandığında da çalışmaz; çift sandığın iki yarısı da denetlenir. Kural yöneticiler için de geçerlidir.
- **Asa yetki ister**: satın almak ve kullanmak için `ibeconomy.sellwand.use`; varsayılan olarak yalnızca operatörlerde vardır. Bağışçılar için örnek: `/lp group vip permission set ibeconomy.sellwand.use true`.
- Güçlendiriciler bu geliri artırmaz (`use-boosters: false`); izin versen de sınır kalır.
- Satış fiyatları [düzenleyicide](#editor) ya da `shops/prices.yml` içinde değişir.

<a id="command-costs"></a>
## 35. Ücretli komutlar

**Herhangi bir eklentinin** komutları için para al: `/home`, `/rtp`, `/fly`, `/repair`... Yaklaşık 60 popüler komut 0 fiyatla, yani ücretsiz listede. Bir tutar yaz, komut ücretli olsun.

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

- `100` — ana para birimi, `"5 rubies"` — başka biri, `currencies/` içindeki dosya adıyla.
- `"kit vip"` yalnızca `/kit vip` için alır; diğer kitler ücretsiz kalır.
- Aynı komutun diğer adları tanınır: `tpa` fiyatı takma adlarında da geçerlidir.
- Para yetmezse komut çalışmaz. Komuta yetki yoksa hiçbir şey alınmaz.
- `confirm-from: 1000` — pahalı komutta önce fiyatı gösterir ve tekrarlamanı ister.
- Komutun kendi eklentisi ödemeden sonra reddedebilir (örneğin bekleme süresi); o para geri gelmez, bu yüzden uzun beklemeli komutlara yüksek fiyat koyma.
- Komutu oyuncu adına çalıştıran menü düğmelerinden ücret alınmaz: fiyatı menünün kendisine koy.
- Bazılarına ücretsiz: `ibeconomy.commandcost.bypass` — hepsi, `ibeconomy.commandcost.free.home` — tek komut.

Oyuncular listeyi `/cmdprices` ile görür. Fiyatları değiştirmenin en kolay yolu [düzenleyici](#editor).

<a id="votes"></a>
## 36. Oy ödülleri

Oyuncular sunucu listelerinde oy verir ve hediye alır. Sitelerden oyları alan **Votifier** veya **NuVotifier** gerekir. Kur, anahtarını ve portunu siteye yaz; IB Economy kendisi bağlanır.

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

- `money` ve `commands` — her oy için. `streak` — art arda günler için ek hediye. `party` — ortak hedef: birlikte 50 oy, çevrimiçi herkese hediye.
- Oyuncu çevrimdışıysa ödül onu bekler.
- `/vote` — tıklanabilir siteler, oyların ve serin; `/vote top` — en iyiler.
- **Site olmadan deneme:** `/vote test <ad>` (yetki `ibeconomy.vote.admin`).
- VotingPlugin kuruluysa `/vote` onda kalır.

<a id="auto-balance"></a>
## 37. Otomatik denge (varsayılan kapalı)

Eski sunucuda para birikir, fiyatlar artar. Otomatik denge günde bir kez paranın ne hızla arttığına bakar ve **geliri** biraz değiştirir: `/sell` fiyatları, meslekler, yaratık ve maden parası. Oyuncu bakiyelerine asla dokunmaz.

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

**Örnek.** Hedef günde %1 artış, ama para %4 arttı. Yarın gelir %95, ertesi gün %90.3 ve böyle devam eder; artış normale dönene kadar, ama %60'ın altına inmez. Para azalırsa gelir %130'a kadar çıkar.

`report-only: true` ile başla: birkaç gün yalnızca rapor gelir (`/autobalance`), hiçbir şey değişmez. Sayılar doğru görünüyorsa `false` yap. `/autobalance run` — şimdi hesapla, `/autobalance reset` — %100'e dön.

<a id="dupe-watch"></a>
## 38. Dupe takibi

Çoğaltılmış elmaslar ekonomiyi bir günde öldürür. Eklenti iki dakikada bir değerli eşyaları sayar: envanter, ender sandığı, içindeki shulkerlar ve keseler. Oyuncuya yerden, sandıklardan, açık artırmadan, tüccarlardan ve dükkânlardan gelebilecekten fazlası eklendiyse ekip koordinatlı uyarı görür.

```yaml
# plugins/IBEconomy/admin/dupe-watch.yml
dupe-watch:
  interval-minutes: 2
  items:
    DIAMOND: 192
    NETHERITE_INGOT: 16
    ELYTRA: 3
```

Sayı, «yoktan gelen» kaç adedin şüpheli olduğunu söyler. Elmas bloğu 9 elmas sayılır.

- `/dupecheck` — son uyarılar, `/dupecheck <ad>` — oyuncunun değerli eşyaları.
- **Uyarı bakma nedenidir, kanıt değil.** Başka eklentilerin dükkân ve kitlerinden gelen eşyalar da uyarı verebilir. Eklenti kendisi hiçbir şey almaz.
- Uyarıları `ibeconomy.protection.alerts` yetkisi olanlar görür. `freeze: true` ayrıca `/ibe unfreeze` yapılana dek parayı dondurur.
- Her şeyi görmez: yerde çoğaltılıp sonra toplanan eşyalar sıradan toplama gibi görünür.
- `mark-items` elitra, üç dişli mızrak ve netherit eşyalara gizli numara koyar; aynı numaralı iki eşya kesin dupe'tur. Varsayılan kapalı: eşyaları bütünüyle karşılaştıran başka bir eklenti işaretli olanı tanımayabilir.

<a id="v150-actions"></a>
### Yeni özellikler için düğme, hologram ve NPC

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

İlk sekiz satır [kendi menülerin](#custom-menus) için, ardından hologram ve Citizens NPC'si. Standart `/ibm` ve `/ibmenu` yeni düğmeleri kendiliğinden alır; eski sürümlerin `menus/before-1.5.0/` ve `config.yml.before-1.5.0` içinde kalır.

<a id="v150-placeholders"></a>
### Yeni özelliklerin yer tutucuları

| Placeholder | Ne gösterir |
|---|---|
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Siparişlerin · haritadakiler · tümü |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Eşya fiyatı, günlük değişim, alış ve satış |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Dükkânların · boş olanlar · tümü |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Satış sandığı: bugün kalan, sınır, satılan (`_formatted`, `_short` da var), sandık sayısı |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Oylar · art arda gün · ortak hedef: şimdi, hedef, kalan |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Komut fiyatı · otomatik denge sonrası gelir, % |

TAB, skor tablosu, hologramlar ve menüler için. Örnek:

```text
&f%ibeco_market_diamond% %ibeco_market_diamond_change%
&f%ibeco_orders_mine% / %ibeco_orders_total%
&f%ibeco_sellchest_left_formatted% / %ibeco_sellchest_limit_formatted%
&f%ibeco_votes_party% / %ibeco_votes_party_goal%
&f/home: %ibeco_command_price_home%
```

<!-- 1.5.1 -->
<a id="achievements"></a>
## 39. Başarımlar: `/achievements` (1.5.1)

Ödüllü tek seferlik hedefler, **her haritada ayrı**: Anarşi'de yapılan Survival'da sayılmaz, hub'da ise hiçbir şey sayılmaz. On tanesi hazır ve açık; ödül anında gelir. Liste `game/achievements.yml` içinde:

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

- `type` — ne sayılır: `earn-money`, `sell-items`, `sell-money`, `mine`, `kill`, `quest`, `case-open`, `auction-sell`, `auction-buy`, `daily-streak`, `collection`, `contract`. Transferler, oyuncular arası ticaret ve kumarhane kazanç sayılmaz. `filter: DIAMOND` yalnızca o cevheri, yaratığı veya kasayı sayar.
- `reward` — bu haritanın parası, `currency`, `items: ["DIAMOND:5"]` ve konsol komutları `commands` (`%player%`, `%map%`); `text` menüdeki adlarıdır. Oyuncu çevrimdışıysa ya da başka haritadaysa para hemen gelir, eşyalar ve komutlar bu haritaya girince verilir.
- `title` — unvan: oyuncu menüden takar, `%ibeco_title%` onu sohbet eklentinle sohbette, tab'da veya baş üstünde gösterir.
- Yalnızca güncellemeden sonra yapılanlar sayılır. `/achievements reset Steve anarchy` bir oyuncuyu sıfırlar; `reset-on-wipe: true` haritanın para sıfırlamasından sonra herkesi sıfırlar.

<a id="collections"></a>
## 40. Koleksiyonlar: `/collections` (1.5.1)

Bir eşya seti topla, teslim et (parça parça da olur), para ve kasa anahtarı al. Anarşi için beş (baskıncı, cevherler, Nether, canavarlar, End), Survival için beş (balık, hasat, çiçek, cevher, odun) koleksiyon hazır. Kendininki `game/collections.yml` içinde:

```yaml
collections:
  virus-food:
    maps: [virus]
    icon: BREAD
    name: "&6Baker"
    items: ["BREAD:64", "CAKE:4", "PUMPKIN_PIE:16", "COOKIE:64"]
    reward: {money: 800, commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- **Nasıl sayılır:** kendiliğinden değil. Oyuncu koleksiyonu açar ve «Hepsini teslim et»e (ya da tek eşyaya) basar: eşyalar envanterden çıkar ve sayılır, fazlası kalır. İlerleme saklanır: bugün 20, yarın 44. Hepsi teslim edilince para ve anahtar hemen gelir. Harita başına bir ödül. (Başarımlar tersine kendiliğinden sayılır ve hiçbir şey almaz.)
- **Fareyle:** `/ibe editor` → Koleksiyonlar → Yeni koleksiyon. Envanterindeki eşyalara tıkla: miktarıyla eklenir (sende kalır); eşyada: tık +1, sağ tık −1, Shift+tık — sayı, Shift+sağ tık — kaldır. Üstte: ad, harita, simge, para ve kasa anahtarı. Kaydet — hemen görünür. Hazır koleksiyonlar da orada değiştirilir, kapatılır ve silinir.
- Eşyaya tıklamak yalnızca onu teslim eder, "Hepsini teslim et" eksik olan her şeyi alır. Yalnızca sade eşyalar kabul edilir — büyülü veya adlandırılmış bir şey yanlışlıkla gitmez.
- Hub'dan `/collections survival` o haritanın koleksiyonlarını gösterir, teslim ise haritanın kendisinde yapılır.
- `anarchy` ve `survival` adlı haritan yok mu? İlk açılışta Survival koleksiyonları tüm haritalarda geçerli olur.

<p align="center"><img src="images/gallery/1.5.1-achievements-collections.png" alt="Başarımlar ve koleksiyonlar (1.5.1)" width="800"></p>

<a id="contracts"></a>
## 41. Sunucu kontratları: `/contracts` (1.5.1)

"24 saatte 5000 demir teslim": tüm harita birlikte çalışır, ödül katkıya göre bölünür. Örnek: ödül 30000, Alex 3000, Steve 2000 demir getirdi — Alex 18000, Steve 12000 alır. %5 ve üzeri katkıya ayrıca bonus, bir kasa anahtarı verilir.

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

- **Fareyle:** `/ibe editor` → Kontratlar → Yeni kontrat. Envanterinden bir eşyaya tıkla, miktar, saat, ödül ve haritayı ayarla, sonra "Şimdi başlat" veya "Şablon olarak kaydet".
- **Kendiliğinden:** kontrat bittikten bir saat sonra eklenti o harita için `game/contracts.yml`'den rastgele bir şablon alır. Kapatmak: `contracts.auto.enabled: false`.
- `money: auto` — `/sell` fiyatı × miktar × 1,5; yani buraya getirmek satmaktan her zaman kârlıdır.
- Süre doldu mu? Teslim edilen kısım ödenir (`pay-partial`). Yöneticinin durdurduğu kontrat da aynı şekilde ödenir.
- Oyuncular: tıkla — 64 teslim et, Shift+tıkla — hepsi. `max-share-percent: 40` tek kişinin her şeyi yapmasını engeller.

**Örnek: ilk getiren ödülü alır.** Bir yönetici Keskinlik V büyülü kitabı istiyor ve 50.000 veriyor:

1. Envanterine tam olarak böyle bir kitap koy: bu yalnızca örnek, sende kalır.
2. `/ibe editor` → Kontratlar → Yeni kontrat → envanterindeki kitaba tıkla.
3. Miktar — Shift+tık → `1`. Saatleri, haritayı ve `50000` ödülünü gir.
4. “Şimdi başlat”. Kitabı `/contracts` içinde ilk teslim eden tüm ödülü alır.

Eşya birebir aynı olmalı: Keskinlik V yanında başka bir büyüsü olan kitap olmaz. Teslim edilen eşya kaybolur. Böyle bir eşya şablon olarak kaydedilemez, yalnızca hemen başlatılır.

**Eşya sana mı gelsin ya da yakutla mı ödemek istiyorsun?** Bu bir [alım emri](#orders): örneği eline al ve `/orders create hand 1 100 rubies` yaz. 100 yakut senden alınır ve bekler; aynı eşyayı ilk getiren onları alır, eşya senin `/ibmail` kutuna gelir. Sıradan oyuncular da emir oluşturabilir.

<a id="live-auction"></a>
## 42. Canlı müzayede: `/bid` (1.5.1)

Sunucu saatte bir, en az iki oyuncunun olduğu rastgele bir haritada kendisi nadir bir ürün çıkarır. Teklifler sohbette görünür; normal `/ah` etkilenmez. Ürünler `shops/live-auction.yml` içinde:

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

- Pencere `/bid` ile ya da holograma tıklayınca açılır: teklif düğmeleri (en düşük, +10%, +25%, +50%) ve kendi tutarın. Hub'dan da olur (`auction.live.bids-from-hub`): para müzayede haritasından alınır, ödül, kazanan o haritaya girince hemen verilir.
- Teklif parayı hemen alır; biri daha fazla verince iade edilir. Kazananın parası hazineye gider, yani müzayede dolaşımdan para çeker.
- Son 10 saniyedeki teklif süreyi uzatır — son saniye tıklamasıyla kazanılmaz.
- `weight` — ürünün çıkma sıklığı (`0` — yalnızca elle), `maps` — nerede. Ürün eşya veya komut olabilir: anahtar, rütbe, evcil hayvan.
- Sunucu ortasında mı çöktü? Teklif sonraki açılışta iade edilir.

<p align="center"><img src="images/gallery/1.5.1-contracts-auction.png" alt="Sözleşmeler, canlı müzayede, hediyeler (1.5.1)" width="800"></p>

<a id="my-stats"></a>
## 43. İstatistiklerim: `/mystats` (1.5.1)

Para nereden geldi, nereye gitti: bugün, 7 veya 30 gün; çubuklar, en büyük kaynaklar ve giderlerle. Düğmeler para birimini ve haritayı değiştirir. Her işlem yine `/history` içinde.

- İadeler gelir sayılmaz: geçilen teklif veya kapanan sipariş yalnızca gideri azaltır.
- Yönetici herkesi görür: `/mystats Steve month anarchy` (`ibeconomy.mystats.others`).

<p align="center"><img src="images/gallery/1.5.1-stats.png" alt="İstatistiklerim: gün, hafta, ay (1.5.1)" width="800"></p>

<a id="gifts"></a>
## 44. Bağış mağazasından hediye (1.5.1)

`/donateshop` içinde bir ürüne sağ tıkla ya da satın alma penceresinde "Arkadaşına hediye et"e bas, sonra bir kafa seç veya ad yaz. Sen ödersin, arkadaşın alır.

- Arkadaşın çevrimdışıysa hediye girişte gelir. Ürün bir haritaya bağlıysa orada bekler.
- Rütbesi zaten varsa ya da ürün onun rütbesine uygun değilse para hediye edene döner.
- Hediye edilemeyenler: `donation-shop.gifts.not-for-gift: [vip-30]`.

<a id="case-editor"></a>
## 45. Kasalar fareyle: `/ibe editor` → Kasalar (1.5.1)

Tüm kasaların hemen açılır; düzenleyici komutlarla aynı `cases/cases-templates.yml` dosyasına yazar. **Örnek:** kasayı aç → üstteki harita düğmesi → Anarşi → "Kendi ödülleri: boş başla" → envanterindeki netherit külçesine tıkla → "+ Para" → `5000`. Artık Anarşi'nin iki ayrı ödülü var; anahtar ve fiyat ortak.

- Envanterindeki eşyaya tıklamak onu büyüsü ve adıyla ekler; eşya sende kalır.
- Ödülde: tıkla +1, sağ tık −1 ağırlık, Shift+tıkla — başka nadirlik, Shift+sağ tık — tam sayı veya sil. Gerçek şans (%) hemen görünür.
- Üst düğmeler: para, rütbe, anahtar, totem, seviye, komut. Altta: anahtarsız fiyat ve anahtar gerekip gerekmediği.
- Yeni kasa da orada yapılır; bloğa koymak için: `/ibcase create spawn1 event`.

**Harita düğmesi, basitçe.** Kasanın ödüllerinin yazılı olduğu bir kâğıt düşün. Genelde tüm sunucu için tek kâğıt vardır: pencerede adı **“tüm haritalar”**. Onu değiştirirsen ödüller her yerde değişir. Haritalara göre farklı ödül gerekmiyorsa bu düğmeye hiç dokunma.

Ama bir haritanın kendi kâğıdı olabilir. **Örnek:** kasada elmas ve elitra var, Anarşi'de ise TNT çıksın istiyorsun.

1. Kasayı aç ve “Anarşi” yazana kadar harita düğmesine bas. Çerçeve gri olur: Anarşi'nin henüz kâğıdı yok, her yerdekiyle aynısı çıkar.
2. Altta “Anarşi için kendi ödülleri: boş başla” düğmesine bas. Çerçeve mor olur: bu kâğıt yalnızca Anarşi için.
3. Envanterindeki TNT'ye tıkla. Hazır.

| Kasa nerede açıldı | Ne çıkar |
|---|---|
| Anarşi | TNT |
| Survival, Virus ve diğerleri | elmas ya da elitra |

Anahtar ve fiyat tüm haritalarda aynıdır.

**Bir ödülü yalnızca bir haritadan kaldırmak.** Örneğin altın elma Virus'ta çıkmasın, diğer haritalarda kalsın:

1. Kasayı aç ve “Virus” yazana kadar harita düğmesine bas.
2. Alttaki yeşil “Virus için kendi ödülleri: kopya al” düğmesine bas. Virus'ta artık aynı ödüller var ama ayrı değiştirilir; çerçeve mor olur.
3. Elmaya Shift+sağ tık → “Sil” (Shift+tık).
4. Bu kadar, pencereyi kapat. **Kaydetmek gerekmez: her tık hemen yazılır.** Kontrol et: Virus'ta elma yok, “tüm haritalar”da duruyor.

Hangi düğme: **yeşil “kopya al”** — birkaç ödülü değiştirmek ya da kaldırmak için; **“boş başla”** — haritaya bambaşka ödüller gerekiyorsa.

**Kasa penceresinin tüm düğmeleri**

| Düğme | Ne yapar |
|---|---|
| **Harita** | Kimin ödül kâğıdı açık. **Tüm haritalar** — her yerde aynı ödüller; adıyla bir harita — yalnızca orada. Tıkla — sonraki, sonuncudan sonra yine “tüm haritalar” |
| **Kendi ödülleri: kopya al / boş başla** (gri çerçeve) | Haritaya kendi kâğıdını verir: birkaçını değiştirmek için aynı ödüllerle ya da boş. Boşken her yerdekiyle aynısı çıkar |
| **Yine her yerdekiyle aynı ödüller** | Shift+tık haritanın kendi kâğıdını siler |
| **+ Para, + Rütbe, + Anahtar, + Totem, + Seviye, + Komut** | Eşya olmayan bir ödül ekler; değer sohbete yazılır: `500`, `25 rubies`, `7d`. Komutun çizgiden sonra adı olabilir: `give %player% diamond 5 \| &b5 elmas` |
| **Bir ödül** | Ağırlık ve gerçek şans: 60 + 30 + 10, %60, %30 ve %10 eder |
| **Anahtarsız fiyat** | Anahtarsız açmanın bedeli. `0` — parayla açılmaz |
| **Anahtarla açılır: açık** | Kasayı anahtar açar, fiyat varsa para da |
| **Anahtarla açılır: kapalı** | Anahtarlar işe yaramaz: yalnızca para ya da süreyle ücretsiz (`free-every-hours`) |

<p align="center"><img src="images/gallery/1.5.1-case-editor.png" alt="Düzenleyici ve fareyle kasalar (1.5.1)" width="800"></p>

<a id="doctor"></a>
## 46. Ayar denetimi: `/ibe doctor` (1.5.1)

Ayarlarını okur, neyin yanlış olduğunu ve nasıl düzeltileceğini söyler. **Hiçbir şeyi değiştirmez.** Düzenleyicide de düğmesi var.

- Para döngüleri: bir eşya satıldığından ucuza alınıyor — her haritada, tüccarlar, menüler ve `/sell` arasında, üretim yoluyla da.
- Haritası olmayan dünyalar, listelerde yanlış harita adları, satır numarasıyla bozuk yml dosyaları.
- Çalışmayan kasa ödülleri: eksik anahtar, rütbe, para birimi, eşya veya komut.

<a id="shop-import"></a>
## 47. ShopGUI+ ve EconomyShopGUI mağazaları (1.5.1)

Klasörlerini `plugins/` içine koy (eklentinin kendisi kaldırılabilir) ve komutu çalıştır: önce önizleme, onaylamadan hiçbir şey yazılmaz. Her bölüm `menus/` içinde sayfalı bir menü olur, bir de tüm bölümlerin menüsü.

```text
/ibe import shopgui
/ibe import economyshopgui
/ibe confirm
/ibmenus open shopgui
```

- Fiyatlar tek adede çevrilir ve oyuncunun aleyhine yuvarlanır. Alıştan pahalıya satılanlar kırmızı listelenir — açmadan önce düzelt.
- Büyülü ve adlı eşyalar, iksirler, spawner'lar ve komutlar atlanır ve listelenir.
- `prices.yml`, tüccarların ve menülerin değişmez. `/shop` ile açmak için `menus/shopgui.yml` içine `command: shop` ekle.

<a id="web-manage"></a>
## 48. Siteden yönetim ve Discord raporu (1.5.1)

**İkisi de varsayılan olarak kapalı.** `web-panel.manage.enabled: true` panele "Yönet" sayfasını ekler: para ver veya al, `/sell` fiyatlarını değiştir, özellikleri aç/kapat.

- Token'ı öğrenen ekonomiyi değiştirebilir: paneli HTTPS veya güvenlik duvarı arkasında tut. `max-amount` tek işlemi sınırlar.
- Her işlem IP adresiyle `admin-actions.log`'a yazılır ve oyuncunun `/history` listesinde görünür.

**Günlük rapor** (`daily-report.enabled: true`, Discord webhook'u gerekir): günde bir — ne kadar para var, ne kadar oluştu ve yok oldu, ana kaynaklar ve en zenginler. `/ibe report` şimdi gösterir, `/ibe report discord` gönderir.

<a id="wipe-schedule"></a>
## 49. Planlı para sıfırlama (1.5.1)

**Varsayılan olarak kapalı. Bakiyeleri sıfırlar, dünyaları ve eşyaları değil.** `/ibe reset` ile aynı işlem: yedek, sezonun şöhretler salonuna kaydı (geçmiş sezon hologramı çalışmaya devam eder), sıfırlama ve ancak sonra en iyilere ödüller.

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

- Oyuncular bir gün, bir saat, 10 dakika ve bir dakika önce uyarılır (`warn-minutes`).
- Para kaçırılamaz: siparişler, teklifler, vadeli hesaplar ve kelle ödülleri önce iade edilip diğerleriyle sıfırlanır, haritanın eski çekleri geçersiz olur (`seasons.clear-frozen`). Elle yapılan `/ibe reset` için de geçerlidir.
- Sunucu o saatte kapalıysa 6 saatten az geçtiyse yapılır, yoksa sonraki tarihi bekler.
- Önce sunucunun bir kopyasında dene. Tarihi `%ibeco_wipe_date%` ve `%ibeco_wipe_time%` gösterir.

<a id="v151-files"></a>
## 50. Klasörlü dosyalar, hologramlar, placeholder'lar

1.5.1'den beri dosyalar klasörlere ayrıldı. İlk açılışta **kendileri taşınır**, içerikleri değişmez; `FILES.txt` neyin nerede olduğunu söyler.

**Elle yapılacak bir şey yok, hiçbir şey kaybolmaz.** Jar'ı değiştirip sunucuyu başlatırsın; eklenti klasörleri kendisi oluşturur ve her dosyayı yerine koyar. Fiyatların, tüccarların, kasaların, kitlerin, hologramların ve değiştirdiğin tüm satırlar yazdığın gibi kalır; yalnızca yeri değişir. Bakiyeler (`data.db`), `config.yml`, `currencies/`, `lang/` ve `menus/` hiç taşınmaz. Bundan sonra dosyaları yeni yerlerinde düzenle.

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

Eski yere konan dosya da taşınır. İki yerde de varsa yenisi kullanılır ve konsol bildirir. 1.5.0'a dönmek için klasörün kopyasını geri yükle.

Yeni hologramlar ve düğmeler. Hub'da harita ekle — hologram o haritayı gösterir ve açar:

```text
/ibholo create ct contracts anarchy
/ibholo create ac achievements survival
/ibholo create la liveauction
/ibholo create b1 button collections:survival
/npc command add ibeconomy open <p> contracts:anarchy
[action] achievements   [action] collections:survival   [action] contracts   [action] liveauction   [action] mystats
```

<p align="center"><img src="images/gallery/1.5.1-holograms.png" alt="Hologramlar: sözleşmeler, başarımlar, canlı müzayede (1.5.1)" width="800"></p>

| Placeholder | Ne gösterir |
|---|---|
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Kazanılan başarımlar ve toplam; sonda harita varsa o harita |
| `%ibeco_title%` · `%ibeco_title_<map>%` | Seçili unvan |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | Süren ilk kontrat: eşya, teslim, miktar, yüzde, süre, ödül, katkın (`mine`) |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Canlı müzayede: ürün, teklif, önde olan, süre, harita, sonrakine kalan süre |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Gün, hafta veya ayın parası: `in`, `out`, `net` (`_formatted`, `_short` da olur) |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Sonraki planlı sıfırlamanın tarihi ve kalan süre |

<a id="all-lists"></a>
## 51. Tüm komutlar, yetkiler ve placeholder'lar

Eklentinin tam listeleri tek yerde.

<details>
<summary><b>Oyuncu komutları</b></summary>

| Komut | Takma adlar | Ne yapar | İzin |
|---|---|---|---|
| `/balance [oyuncu] [para birimi]` | `bal`, `money` | Mevcut haritadaki bakiye; para birimiyle tüm haritalar | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <oyuncu> <miktar> [para birimi]` | | Transfer. Büyük miktarlar onay ister | `ibeconomy.pay` |
| `/pay * <miktar>` | | Çevrimiçi herkese öde | `ibeconomy.pay.all` |
| `/baltop [para birimi] [harita] [sayfa] [text]` | `balancetop`, `moneytop` | En zengin oyuncular (menü veya sohbet). Herhangi bir sırayla: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — menü yerine sohbette | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Transferleri kabul et veya reddet | `ibeconomy.paytoggle` |
| `/withdraw <miktar> [para birimi]` | `banknote` | Çek yaz | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <miktar\|all>\|upgrade\|info]` | | Banka; argümansız menüyü açar | `ibeconomy.bank` |
| `/exchange <kaynak> <hedef> <miktar> [harita]` | `convert` | Para birimi değiştir | `ibeconomy.exchange` |
| `/payrequest <oyuncu> <miktar> [para birimi]` | `requestmoney` | Ödeme iste (tıklanabilir Öde / Reddet) | `ibeconomy.payrequest` |
| `/history [para birimi] [sayfa] [pay\|bank\|shop\|earn\|game\|admin\|other] [chat]` | `transactions` | Kendi geçmişin bir menüde | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Ortak hesaplar: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Ek para biriminin komutu (dosyasında ayarlanır) | `ibeconomy.balance` |
| `/withdraw <miktar> [para birimi] <oyuncu>` | | Kişiye özel çek: yalnızca o oyuncu bozdurabilir | `ibeconomy.banknote.personal` |
| `/loan [take <miktar>\|repay [miktar\|all]]` | `credit` | Kredi | `ibeconomy.loan` |
| `/termdeposit [open <plan> <miktar>\|close <no>]` | `term` | Vadeli mevduat | `ibeconomy.termdeposit` |
| `/ibmenu` · `/ibmenu admin` | — | Tüm özelliklerle ana menü (1.21.6+ pencere, değilse sandık) · Ana menünün yönetici bölümü | `ibeconomy.menu` · `ibeconomy.menu.admin` |
| `/ibmenus [open <menu> [player]\|list\|reload]` | `cmenu` | `menus/` içindeki özel menüler: open, list, reload | `ibeconomy.menus.admin` |
| `/jobs [join\|quit <job>]` | `job` | Meslekler: menü, gir, ayrıl | `ibeconomy.jobs` |
| `/booster [buy <id>]` · `/booster give\|clear <player>` | `boosters`, `boost` | Kazanç güçlendiricileri: menü, satın al; yönetici give/clear | `ibeconomy.booster` · `ibeconomy.booster.admin` |
| `/ibstatue podium\|set\|move\|remove\|list` | `ibstatues` | Sıralama heykelleri: podium, set, move, remove, list | `ibeconomy.statues.admin` |
| `/ibkit [kit]` | — | Kit al; adsız — kitlerin | `ibeconomy.kit` |
| `/ibkits list\|give\|reset\|reload\|import` | `joinkits` | Kitler: list, give, reset, reload, import cmi | `ibeconomy.kits.admin` |
| `/daily` | `reward` | Günlük ödül | `ibeconomy.daily` |
| `/lottery [buy [adet] [harita]]` | `lotto` | Piyango | `ibeconomy.lottery` |
| `/bounty [list\|set <oyuncu> <miktar>\|<oyuncu>]` | `hunt` | Kelle ödülleri | `ibeconomy.bounty` |
| `/casino [<oyun>\|stats [oyuncu]]` | | Kumarhane menüsü: dokuz oyun, tıklamak birini açar; `stats` — sonuçların | `ibeconomy.casino` |
| `/coinflip [<miktar> [heads\|tails]]` · `<oyuncu> <miktar>` · `accept\|deny <oyuncu>` · `cancel` · `toggle` · `stats` | `cf` | Yazı tura: bahis panosu ve meydan okumalar | `ibeconomy.casino.coinflip` |
| `/jackpot [miktar]` · `/rps <oyuncu> <miktar>` · `accept\|deny <oyuncu>` | `jp` | Jackpot (ortak kasa), taş-kağıt-makas | `ibeconomy.casino.jackpot`, `.rps` |
| `/crash [miktar [oto]]` · `cashout` · `/roulette [<red\|black\|green> <miktar>]` | | Crash, rulet | `ibeconomy.casino.crash`, `.roulette` |
| `/mines [miktar [mayın]]` · `/tower [miktar [easy\|medium\|hard]]` · `/blackjack [miktar]` | `bj` | Sunucuya karşı mayınlar, kule, blackjack | `ibeconomy.casino.mines`, `.tower`, `.blackjack` |
| `/sell [hand\|all\|<eşya>]` · `/worth [eşya]` | | Sunucuya eşya sat, fiyatları gör | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop [harita|mağaza [harita]]` | `dshop` | Bağış mağazası | `ibeconomy.shop` |
| `/subscriptions` | `subs` | Kendi düzenli ödemelerin | `ibeconomy.subscriptions` |
| `/coins withdraw <miktar>` · `deposit [hand\|all]` | `coin` | Fiziksel madeni paralar | `ibeconomy.coins` |
| `/clanbank [deposit\|withdraw <miktar>]` | `cbank` | Klan bankası (çekme: yalnızca lider) | `ibeconomy.clanbank` |
| `/pay` |  | Argümansız: çevrimiçi oyuncuların kafalarıyla menü → miktar → onay | `ibeconomy.pay` |
| `/trade <oyuncu>` · `accept` · `deny` | `ibtrade` | Eşya ve parayla güvenli takas | `ibeconomy.trade` |
| `/halloffame <harita> [sezon]` · `/baltop <harita> season [n]` | `hof`, `seasons` | Geçmiş sezonların sıralamaları | `ibeconomy.halloffame` |
| `/mapmoney [<nereden>] <nereye> <miktar>` | `movemoney` | Kendi paranı başka haritaya taşı (komisyon, tek yön) | `ibeconomy.mapmoney` |
| `/realty [list\|buy\|rent\|extend\|my\|info\|sell\|tp] <bölge>` | `estate`, `houses` | WorldGuard bölgesi satın al veya kirala | `ibeconomy.realty` |
| `/goal` · `give <hedef> <miktar>` | `goals`, `crowdfund` | Sunucu hedefleri | `ibeconomy.goal` |
| `/referral <oyuncu>` | `ref`, `invitedby` | Seni kimin davet ettiğini belirt | `ibeconomy.referral` |
| `/insurance [buy <gün>]` | `insure` | Ölümde para kaybına karşı sigorta | `ibeconomy.insurance` |
| `/lend <oyuncu> <miktar> <yüzde> <gün>` · `accept` · `deny` · `repay` · `list` | `p2ploan` | Oyuncular arası borç | `ibeconomy.lend` |
| `/promo <kod>` | `promocode` | Promosyon kodu kullan | `ibeconomy.promo` |
| `/ibcase [keys\|history]` | `cases`, `crates` | Kasa anahtarların ve son ödüllerin | `ibeconomy.case.use` |
| `/ah` | `auction` | Haritanın açık artırması (menü) | `ibeconomy.auction` |
| `/ah sell <fiyat> [adet] [para]` · `/ah bid <başlangıç> [para]` | | Elindeki eşyayı ilana koy · teklifli açık artırma | `ibeconomy.auction` |
| `/ah player <isim>` · `/ah search <metin>` · `/ah my` · `/ah help` | | Bir oyuncunun ilanları · arama · ilanların · yardım | `ibeconomy.auction` |
| `/ibmail` · `/ibmail send <oyuncu> [not]` | `mail`, `parcels` | Posta kutusu · elindeki eşyayı gönder | `ibeconomy.auction` |
| `/orders [map]` · `/orders create <item\|hand> <amount> <price> [currency]` · `my` · `search <text>` | `order` | Alım siparişleri: menü · oluştur · seninkiler · ara | `ibeconomy.orders` |
| `/market [map]` · `/market buy <item> <n>` · `/market sell <item> <n\|all>` |  | Grafikli borsa · al · sat | `ibeconomy.market` |
| `/clan` · `create <name> <tag>` · `list` · `join` · `leave` · `invite` · `accept` · `deny` · `kick` · `role` · `transfer` · `bank` · `chest` · `home` · `sethome` · `delhome` · `chat` · `tag` · `levels` · `settings` · `rename` · `desc` · `log` · `top` · `disband` · `base` · `tasks` · `boost` · `salary` · `bonus` · `ally` · `unally` · `war` · `fame` | `clans` | Klanlar: menü, kurma, katılma, roller, kasa, depo, ev, etiket, sıralamalar | `ibeconomy.clan` |
| `/cc [text]` | `clanchat` | Klan sohbeti | `ibeconomy.clan` |
| `/ac <text>` | — | Klana ve müttefiklere mesaj | `ibeconomy.clan` |
| `/dmarket [map]` · `player` · `search` · `my` | `rubymarket` | Bağış pazarı: yakutla eşya | `ibeconomy.dmarket` |
| `/dmarket sell <price> [amount]` |  | Eldeki eşyayı yakutla sat | `ibeconomy.dmarket` |
| `/topkills [day\|week\|wipe\|all] [map\|server]` · `/toponline` | `killtop`, `playtop` | En çok öldürenler · en çok oynayanlar | `ibeconomy.playertops` |
| `/ah prices [item]` |  | Açık artırma fiyat geçmişi | `ibeconomy.auction` |
| `/findshop [item\|hand]` · `/myshops` | `shops` | Haritanda dükkân bul · dükkânların | `ibeconomy.findshop` |
| `/sellchest` · `/sellchest buy` · `/sellwand buy` |  | Sınırın ve sandıkların · sandık veya asa al | `ibeconomy.sellchest` |
| `/cmdprices` |  | Ücretli komutlar ve fiyatları | `ibeconomy.commandcost.list` |
| `/vote` · `/vote top` |  | Oy siteleri, oyların · en iyiler | `ibeconomy.vote` |
| `/achievements [map]` | `ach` | Haritandaki ödüllü hedefler | `ibeconomy.achievements` |
| `/collections [map]` | `collection` | Haritanın koleksiyonları: eşya teslimi | `ibeconomy.collections` |
| `/contracts [map]` | `contract` | Haritanın sunucu kontratları | `ibeconomy.contracts` |
| `/bid` · `/bid <amount>` | `liveauction` | Canlı müzayede: aç, teklif ver | `ibeconomy.auction.live` |
| `/mystats [day\|week\|month] [map]` | `moneystats` | Gelir ve giderlerin çubuklarla | `ibeconomy.mystats` |
| `/quests` | `tasks` | Günlük ve haftalık görevler | `ibeconomy.quests` |
| `/path [harita]` (1.5.7) | `newbie` | Yeni oyuncu yolu: adımlar ve ödüller | `ibeconomy.path` |
| `/moveitems [harita]` (1.5.8) | `itemmove` | Anarşiler arasında eşya taşıma | `ibeconomy.moveitems` |
| `/arena [id]` (1.6.0) | | arenalar penceresi; `/arena pvp-1` — doğrudan buna | `ibeconomy.arena` |
| `/arena leave` (1.6.0) | | arenadan çık | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` (1.6.0) | | arena dövüşçüleri sıralaması | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | | `/arena` ile aynı: arenalar penceresi; `/pvp pvp-1` — doğrudan buna, `/pvp leave` — çıkış | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` (1.6.0) | | düellolar: pencere ya da doğrudan meydan okuma | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | | sunucu kitiyle düello: kendi eşyaların saklanır ve geri gelir | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | | kendi eşyalarınla parasına düello, envanter ikinizde de kalır | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | | her şeyine düello: bahis ve kaybedenin tüm envanteri | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` (1.6.0) | | meydan okumayı kabul et, reddet | `ibeconomy.duel` |
| `/duel test [arena]` (1.6.0) | | yönetici düello arenasını tek başına dener: noktalar ve tablo, bahissiz; çıkış: `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` (1.6.0) | | savaşta mısınız, yeni oyuncu koruması | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` (1.6.0) | | PvP'yi kendiniz için kapatıp açmak | `ibeconomy.pvp.toggle` |
| `/mapevents` (1.6.0) | | harita olayları: şimdi ne var, sıradaki ne zaman | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` (1.6.0) | | olayı başlat ya da durdur | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` (1.6.0) | | yere ışınlanma, yaklaşık 10 blok yakınına | `ibeconomy.mapevents.admin` |
| `/contest` (1.6.0) | | süren yarışma ve puanınız | `ibeconomy.contest` |
| `/courier` (1.6.0) | | paket al | `ibeconomy.courier` |
| `/battleitems` (1.6.0) | | savaş eşyaları listesi ve tarifleri | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` (1.6.0) | | bir oyuncuya eşya ver | `ibeconomy.battleitems.admin` |
| `/trap` (1.6.0) | | tarif ve tuzağın kullanımı | `ibeconomy.trap` |
| `/trap give <player> [amount]` (1.6.0) | | bir oyuncuya tuzak ver | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` (1.6.0) | | tam yedeği geri getir; iptal et | `ibeconomy.admin` |
| `/ibe restore mysql [ad]` (1.6.0) | | dosyaları MySQL kopyasından geri getirir; adsız — liste | `ibeconomy.admin` |
| `/pass` | `battlepass` | Sezon kartı | `ibeconomy.pass` |
| `/events` | `ecoevents` | Ekonomi etkinlikleri: süren, takvim, bonuslar | `ibeconomy.events` |
| `/ah <harita>` · `/quests <harita>` · `/pass <harita>` | | O haritanın açık artırmasını, görevlerini, kartını aç (hub'dan da) | |

</details>

<details>
<summary><b>Yönetici komutları</b></summary>

| Komut | Ne yapar |
|---|---|
| `/eco give\|take\|set <oyuncu> <miktar> [para birimi] [harita]` | Bakiyeyi değiştir. Bağış mağazaları için `order:<id>` ekle: aynı sipariş asla iki kez teslim edilmez |
| `/eco reset <oyuncu> [para birimi] [harita]` | Başlangıç bakiyesine döndür |
| `/eco history <oyuncu> [pay\|bank\|shop\|earn\|game\|admin] [sayfa] [para birimi]` | İşlem geçmişi |
| `/eco audit [24h] [pay\|bank\|shop\|earn\|game\|admin\|other] [>sum] [currency] [page]` (1.6.2) | **Tüm oyuncuların** son işlemleri: süreye, türe (`pay` `bank` `shop` `earn` `game` `admin` `other`) ve tutara göre. Tıklama oyuncunun geçmişini açar |
| `/eco audit top [24h] [currency]` (1.6.2) | Sunucudan en çok para alanlar |
| `/rubies give\|take\|set <oyuncu> <miktar>` | Ek para birimi için aynısı |
| `/ibeconomy reload` | Yapılandırmayı, para birimlerini ve metinleri yeniden yükle |
| `/ibeconomy info` · `currencies` · `groups` | Durum, para birimi listesi, harita listesi |
| `/ibeconomy network` | Ağ: hangi sunucular çalışıyor |
| `/ibeconomy reset <para birimi> <harita\|all> <miktar> [--force]` | Bir haritada para birimini wipe et. Korumalı para birimleri `--force` ister |
| `/ibeconomy startbalance <para birimi> <harita> <miktar\|default>` | Bir haritadaki yeni oyuncuların başlangıç bakiyesi |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Bakiyeleri içe aktar (CMI, XConomy ve TNE SQLite veritabanlarından) |
| `/ibeconomy import sqlite` | `data.db` içindeki her şeyi MySQL'e taşı |
| `/contracts start <preset\|random> [map]` · `/contracts stop <id>` · `/bid start <lot\|random> [map]` · `/bid stop` · `/achievements reset <player> [map]` | Kontrat veya canlı müzayede başlat/durdur; başarımları sıfırla |
| `/ibeconomy doctor` · `/ibeconomy report [discord]` · `/ibeconomy import shopgui\|economyshopgui` | Ayarları denetle; ekonomi raporu; mağaza aktar |
| `/ibeconomy hide\|unhide <oyuncu>` | Oyuncuyu sıralamada gizle |
| `/ibeconomy players` | Yönetici menüsü: oyuncular → bakiyeler, tıkla ver veya al; «← Geri» oyuncu listesine döner; harita düğmesi dolarların nereye gideceğini seçer (asla hub değil) |
| `/ibeconomy menu` (1.6.2) | Bulunduğunuz haritanın menüsünü açar, `/ibm` ile aynı |
| `/ibeconomy update` | Yeni sürümü hemen kontrol et |
| `/ibeconomy welcome [oyuncu]` | Giriş karşılamasını göster |
| `/ibeconomy backup` · `backups` · `restore <dosya>` | Yedekler |
| `/ibeconomy freeze\|unfreeze <oyuncu>` · `frozen` | Koruma: oyuncunun parasını dondur |
| `/ibeconomy confirm` · `cancel` | Wipe, içe aktarma veya geri yüklemeyi onayla ya da iptal et |
| `/eco undo <no>` | Bir işlemi geri al (`/eco history` içindeki `#no`); transfer gönderene geri döner. `/eco undo <oyuncu>` oyuncunun son işlemlerini gösterir; `/eco history` satırları tıklanabilir |
| `/eco stats [gün]` | Ekonomi istatistikleri: toplamlar, türe göre oluşan ve çıkan para |
| `/treasury` · `give <oyuncu> <miktar> [para birimi] [harita]` · `take <miktar> [para birimi] [harita]` · `add <miktar> [para birimi] [harita]` | Sunucu hazinesi |
| `/toprewards` | Sıralama ödülleri: dönemler, ödüller, kalan süre |
| `/toprewards payout <dönem>` | Sıralama ödüllerini şimdi ver ve yeni dönem başlat |
| `/ibtrader holo <id\|all> <setting> <value>` · `/ibcase holo` · `/ibstatue holo` | Konmuş NPC, kasa ya da heykelin yazısı |
| `/clanadmin list \| info \| rename \| leader \| kick \| xp \| bank \| vault \| log \| freeze \| delete \| spy \| base <tag> [remove] [map] \| point create\|delete\|list` | Her klanı yönetme |
| `/privat` · `info` · `add\|remove <oyuncu>` · `list` · `view` · `menu` · `toggle` | Blokla koruma |
| `/privat repair` · `upgrade` · `shield <saat>` · `hide` · `holo [on\|off]` · `effects` · `shop` · `sethome` | Koruma: onarım, kalkan, gizli, efektler, mağaza |
| `/phome [n]` · `/privat home [n]` | Korumana ışınlan |
| `/privat give <oyuncu> <tür> [miktar]` · `delete` · `list <oyuncu>` · `cleanup [180] [map] [confirm]` | Yönetici: korumalar |
| `/lottery draw` | Piyangoyu şimdi çek |
| `/loan info <oyuncu>` · `forgive <oyuncu>` | Bir oyuncunun kredisini gör veya sil |
| `/ibeconomy open <oyuncu> <eylem>` | Bir oyuncuya menü aç: `bank`, `top`, `shop`, `daily`, `lottery`, `realty`, `exchange`, `trader:<id>`, `case:<id>`, `casino:<oyun>`, `command:...` ve daha fazlası (başka eklentilerin NPC'leri, düğmeler) |
| `/ibholo create [ad] <şablon> [argüman]` · `templates` · `set` · `text` · `move` · `delete` · `list` · `refresh` | 67 şablondan hologram: sıralamalar, maden, hedef, piyango, hazine, etkinlik, pano, kişisel bakiye, düğmeler; animasyonlar, boyut, arka plan, tıklama eylemi (ayrıca `/ibe holo`) |
| `/ibtrader create <id> [şablon\|mob] [harita]` · `presets` · `additem` · `addcommand` · `addtrade` · `set` · `move` · `list` · `info` · `open` · `delete` | NPC tüccarlar: para ile dükkân, köylü penceresi, menü açan görevliler |
| `/ibcase create <id> <template> [harita]` · `delete` · `list` · `templates` · `givekey <player> <template> [n] [virtual\|item]` · `takekey` · `givetotem` · `additem` · `open` · `addprize` · `template create\|set\|map\|removeitem\|delete\|info` | Kasalar: bloğa yerleştir, anahtar ve totem ver, ödül ekle |
| `/slots create <id>` · `delete <id>` · `list` | Slot makineleri: baktığın blok makine olur |
| `ibtopup <oyuncu> <miktar> [ödeme-id]` | Konsoldan veya siteden bağış yükleme; aynı ödeme kimliği asla iki kez verilmez |
| `/ibeconomy reset ...` (1.2.0) | Sıfırlamadan önce: tüm bakiyelerin yedeği ve haritanın sıralaması sezon olarak kaydedilir |
| `/realty add <bölge> sale <fiyat> [para] [dünya]` · `add <bölge> rent <fiyat> <gün> ...` · `remove\|free <bölge>` · `cleanup [180] [map] [confirm]` | WorldGuard bölgelerini pazara koy, kaldır, tahliye et |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Kendiliğinden dolan madenler |
| `/goal create <id> <miktar> [ad]` · `addcmd <id> <komut>` · `clearcmd` · `delete` · `reset <hedef>` | Sunucu hedefini oyundan başlat (game/goals.yml), komut ekle, sil, yeniden başlat |
| `/ah admin list [oyuncu]` · `/ah admin remove <id>` · `/ah admin clear <oyuncu>` | Açık artırma ilanları: liste · birini kaldır · oyuncunun hepsini kaldır |
| `/pass addxp <oyuncu> <xp>` | Sezon kartı XP'si ver |
| `/ibe setup` · `/ibe editor` · `/ibe language <auto\|ru\|en…>` | Kurulum sihirbazı · düzenleyici |
| `/ibe search <kelime>` · `/ibe find` (1.5.7) | Ayarlarda arama |
| `/path start\|stop [oyuncu]` (1.5.7) | Yolu baştan başlat ya da kaldır |
| `/sellchest give <player> [n]` · `/sellwand give <player> [uses]` | Satış sandığı ver · asa ver (0 — sınırsız) |
| `/vote test <player>` | Deneme oyu |
| `/autobalance` · `run` · `reset` | Otomatik denge: rapor · şimdi hesapla · %100'e dön |
| `/dupecheck` · `/dupecheck <player>` | Dupe uyarıları · oyuncunun değerli eşyaları |

`/ibeconomy` yerine `/ibe` veya `/ibeco` da yazılabilir. Her yönetici işlemi `admin-actions.log` dosyasına yazılır.

</details>

<details>
<summary><b>Tüm izinler</b></summary>

| İzin | Varsayılan | Anlamı |
|---|---|---|
| `ibeconomy.balance` | herkes | `/balance` |
| `ibeconomy.balance.others` | herkes | Başkalarının bakiyesini gör |
| `ibeconomy.pay` | herkes | `/pay` |
| `ibeconomy.baltop` | herkes | `/baltop` |
| `ibeconomy.paytoggle` | herkes | `/paytoggle` |
| `ibeconomy.banknote` | herkes | `/withdraw` |
| `ibeconomy.bank` | herkes | `/bank` |
| `ibeconomy.exchange` | herkes | `/exchange` |
| `ibeconomy.payrequest` | herkes | `/payrequest` |
| `ibeconomy.history` | herkes | `/history` |
| `ibeconomy.account` | herkes | `/account` |
| `ibeconomy.pay.all` | op | `/pay *` |
| `ibeconomy.eco` | op | `/eco` ve para birimi komutlarının yönetici alt komutları |
| `ibeconomy.eco.history` | op | `/eco history` |
| `ibeconomy.eco.audit` | op | `/eco audit` (1.6.2) |
| `ibeconomy.admin` | op | `/ibeconomy` ve yukarıdaki her şey |
| `ibeconomy.protection.alerts` | op | Koruma uyarılarını al |
| `ibeconomy.protection.bypass` | kimse | Asla otomatik dondurulmaz |
| `ibeconomy.bypass.tax` | kimse | Transfer vergisi yok |
| `ibeconomy.bypass.cooldown` | kimse | Transferler arası bekleme yok |
| `ibeconomy.bypass.playtime` | op | `pay.min-playtime-minutes` dolmadan para gönderebilir |
| `ibeconomy.top.exempt` | kimse | Sıralamada asla görünmez |
| `ibeconomy.banknote.personal` | herkes | Kişiye özel çekler |
| `ibeconomy.loan` · `termdeposit` · `daily` · `lottery` · `bounty` · `coinflip` | herkes | 1.1 oyuncu komutları |
| `ibeconomy.sell` · `worth` · `shop` · `subscriptions` · `coins` · `clanbank` | herkes | 1.1 oyuncu komutları |
| `ibeconomy.eco.undo` · `eco.stats` | op | `/eco undo`, `/eco stats` |
| `ibeconomy.treasury` · `treasury.manage` | op | Hazineyi görme ve yönetme |
| `ibeconomy.loan.admin` · `lottery.admin` | op | `/loan info\|forgive`, `/lottery draw` |
| `ibeconomy.open` | op | `/ibeconomy open` |
| `ibeconomy.tax.exempt` | kimse | Servet vergisi yok |
| `ibeconomy.deathloss.exempt` | kimse | Ölünce para kaybı yok |
| `ibeconomy.bounty.exempt` | kimse | Başına ödül konulamaz |
| `ibeconomy.bypass.paylimit` | kimse | Günlük transfer sınırı yok |
| `ibeconomy.daily.vip` · `daily.premium` | kimse | Günlük ödül çarpanları (`daily.multipliers`, istenen yetki eklenebilir) |
| `ibeconomy.trade` | herkes | `/trade` |
| `ibeconomy.sign.use` | herkes | Mağaza tabelalarını kullanma |
| `ibeconomy.sign.create.trade` | herkes | Kendi `[Trade]` tabelasını oluşturma |
| `ibeconomy.sign.create.buy` · `sign.create.sell` | op | Sunucu `[Buy]` ve `[Sell]` tabelaları oluşturma |
| `ibeconomy.sign.create.sellall` | op | `[SellAll]` tabelaları oluştur (her şeyi tek tıkla sat) |
| `ibeconomy.sign.admin` | op | Başkalarının mağaza sandıklarını ve tabelalarını açma ve kırma |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.trader.admin` | op | `/ibtrader` |
| `ibeconomy.trader.remote` | false | 1.4.8: tüccarları NPC'ye gitmeden menü düğmeleriyle açmak (`…remote.<dükkan>` — tek dükkan) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.trader.use` | herkes | NPC tüccarlarla ticaret |
| `ibeconomy.case.admin` | op | `/ibcase` |
| `ibeconomy.case.use` | herkes | Kasa açmak |
| `ibeconomy.casino` · `casino.<oyun>` | herkes | Kumarhane menüsü ve her oyun (`coinflip`, `jackpot`, `rps`, `crash`, `roulette`, `mines`, `tower`, `slots`, `blackjack`); eski `ibeconomy.coinflip` hâlâ çalışır |
| `ibeconomy.casino.admin` | op | `/slots create\|delete` |
| `ibeconomy.casino.unlimited` | kimse | Kumarhanede günlük oyun sınırı yok |
| `ibeconomy.jobs.vip` | kimse | Aynı anda daha çok meslek |
| `ibeconomy.dupewatch.bypass` | kimse | Kopya denetimi kontrol etmez |
| `ibeconomy.update.notify` | op | Girişte yeni IB Economy sürümü bildirimi |
| `ibeconomy.topup` | kimse | Oyuncudan `ibtopup` (yalnızca `donations.console-only: false` ile); konsolun buna hiç ihtiyacı yoktur |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | herkes | 1.2.0 oyuncu komutları ve kazanç |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free\|cleanup`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | herkes | `/toprewards` (1.2.1) |
| `ibeconomy.clan` | herkes | `/clan`, `/cc` — klanlar ve klan sohbeti |
| `ibeconomy.clan.admin` | OP | `/clanadmin` — her klanı yönetme, klan sohbetlerini okuma |
| `ibeconomy.dmarket` | herkes | `/dmarket` — bağış pazarı |
| `ibeconomy.playertops` | herkes | `/topkills`, `/toponline` — öldürme ve süre sıralaması |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | herkes | korumalar, `/phome` |
| `ibeconomy.privat.admin` | op | ver, sil, her korumayı aç ve kır |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | hiç kimse | daha fazla koruma: `privat.limit.5` — harita başına 5 |
| `playtime-rewards.rewards.<ad>.permission` içindeki herhangi bir izin (örnek `ibeconomy.reward.vip`) | hiç kimse | O oyun süresi ödülü (`mode: best` ile en büyüğü geçerli) |
| `ibeconomy.earn.vip` | kimse | Mob ve cevher parasına bonus (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | kimse | Yan hesap korumasıyla kontrol edilmez |
| `ibeconomy.realty.unlimited` | kimse | Bölge sınırı yok |
| `ibeconomy.referral.late` | kimse | `claim-within-minutes` sonrasında `/referral` |
| `ibeconomy.auction` | herkes | `/ah` ve `/ibmail` |
| `ibeconomy.auction.admin` | op | `/ah admin` |
| `ibeconomy.orders.admin` | op | Başkalarının siparişlerini kapat |
| `ibeconomy.findshop.teleport` | op | `/findshop` ile dükkâna ışınlan |
| `ibeconomy.sellchest` | herkes | Satış sandığı ve asayı al, kullan |
| `ibeconomy.sellwand.use` | operatörler | Satış asasını satın al ve kullan |
| `ibeconomy.sellchest.admin` | op | Her satış sandığını ver, aç ve kır |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | false | Tüm komutlar ücretsiz · tek komut ücretsiz |
| `ibeconomy.vote.admin` · `ibeconomy.autobalance` · `ibeconomy.dupewatch` | op | Deneme oyları · otomatik denge · dupe takibi |
| `ibeconomy.achievements` · `ibeconomy.collections` · `ibeconomy.contracts` · `ibeconomy.auction.live` · `ibeconomy.mystats` | herkes | Oyuncular için 1.5.1 komutları |
| `ibeconomy.contracts.admin` · `ibeconomy.achievements.admin` · `ibeconomy.mystats.others` | op | Kontratlar, başarım sıfırlama, başkalarının istatistikleri |
| `ibeconomy.quests` | herkes | `/quests` |
| `ibeconomy.path` | herkes | `/path` |
| `ibeconomy.moveitems` | herkes | `/moveitems` |
| `ibeconomy.moveitems.unlimited` | hiç kimse | `/moveitems`: günlük sınır yok, kimsede yok |
| `ibeconomy.arena` | herkes | arenalar: giriş, çıkış, sıralama |
| `ibeconomy.arena.bypass` | hiç kimse | kapalı arenaya girişsiz girmek |
| `ibeconomy.duel` | herkes | bahisli düellolar |
| `ibeconomy.pvp` | herkes | `/pvpmode`: savaş ve yeni oyuncu koruması |
| `ibeconomy.pvp.toggle` | hiç kimse | `/pvpmode on` ve `/pvpmode off`, `toggle.enabled` da gerekir |
| `ibeconomy.combat.bypass` | yöneticiler | komutlar savaşta da çalışır |
| `ibeconomy.mapevents` | herkes | olaylar penceresi |
| `ibeconomy.mapevents.admin` | yöneticiler | `/mapevents start`, `stop` ve `tp`, sohbetteki ışınlanma düğmesi |
| `ibeconomy.contest` | herkes | yarışma penceresi |
| `ibeconomy.courier` | herkes | paket almak |
| `ibeconomy.battleitems` | herkes | savaş eşyalarını üretmek, görmek ve kullanmak |
| `ibeconomy.battleitems.admin` | yöneticiler | savaş eşyası vermek |
| `ibeconomy.trap` | herkes | tuzağı üretmek, görmek ve kullanmak |
| `ibeconomy.trap.admin` | yöneticiler | tuzak vermek |
| `ibeconomy.pass` | herkes | `/pass` |
| `ibeconomy.pass.admin` | op | `/pass addxp` |
| `ibeconomy.events` | herkes | `/events` |

`ibeconomy.protection.alerts` (op) yan hesap uyarılarını da alır; `ibeconomy.tax.exempt` gelir vergisinden de muaf tutar.

1.1'in tüm admin yetkileri `ibeconomy.admin` içindedir. LuckPerms örnekleri: `/lp group default permission set ibeconomy.coinflip false` (bir komutu oyunculara kapat), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Sıradan oyuncular başkalarının bakiyesini değiştiremez: bunu yapan her komut `ibeconomy.eco` veya `ibeconomy.admin` ister.

**Yöneticileri sıralamadan gizleme.** Bir oyuncuya veya gruba `ibeconomy.top.exempt` verin; tüm sıralamalardan kaybolur: `/baltop`, sıralama menüsü, sıralama placeholder'ları ve web paneli. Parası değişmez, kendi bakiye komutları normal çalışır. LuckPerms örneği: `/lp group admin permission set ibeconomy.top.exempt true`. İzni geri alırsanız (veya `false` yaparsanız) oyuncu sunucuya girdiğinde ya da `/baltop` açtığında sıralamaya geri döner. Dikkat: `*` bu izni de kapsar, bu yüzden `*` yetkisi olan sahip gizlenir; sıralamada kalmak için açıkça ayarlayın: `/lp group owner permission set ibeconomy.top.exempt false`.

</details>

<a id="all-placeholders"></a>

<details>
<summary><b>Tüm placeholder'lar</b></summary>

| Placeholder | Değer | Örnek |
|---|---|---|
| `%ibeco_balance%` | Mevcut haritadaki ana para birimi | `%ibeco_balance%` → 1500.5 |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` | `%ibeco_balance_formatted%` → 1 500.50$<br>`%ibeco_balance_short%` → 1.5k$ |
| `%ibeco_balance_<para>%` | Başka bir para birimi, örn. `%ibeco_balance_rubies%` | `%ibeco_balance_rubies%` → 25<br>`%ibeco_balance_rubies_formatted%` → 25♦ |
| `%ibeco_balance_<para>_<harita>%` | Belirli bir haritadaki bakiye | `%ibeco_balance_dollars_anarchy_formatted%` → 3 120.00$ |
| `%ibeco_top_<para>_<n>_name%` · `_value` · `_value_formatted` | Sıralamada `n`. sıra | `%ibeco_top_dollars_1_name%` → Steve<br>`%ibeco_top_dollars_1_value%` → 98000<br>`%ibeco_top_dollars_1_value_formatted%` → 98 000.00$ |
| `%ibeco_top_<para>_position%` | Oyuncunun sırası | `%ibeco_top_dollars_position%` → 4 |
| `%ibeco_currency_<para>_symbol%` · `_name` · `_plural` | Para biriminin adları | `%ibeco_currency_dollars_symbol%` → $<br>`%ibeco_currency_dollars_name%`<br>`%ibeco_currency_dollars_plural%` |
| `%ibeco_group%` | Mevcut harita | `%ibeco_group%` → Survival |
| `%ibeco_server_total_<para>%` | Sunucudaki bir para biriminin tamamı | `%ibeco_server_total_dollars_short%` → 2.4M$ |
| `%ibeco_paytoggle%` | Transfer kabul edip etmediği | `%ibeco_paytoggle%` → true |
| `%ibeco_treasury%` · `%ibeco_treasury_<para birimi>[_<harita>]%` | Hazinedeki para | `%ibeco_treasury_formatted%` → 54 000.00$<br>`%ibeco_treasury_dollars%`<br>`%ibeco_treasury_dollars_anarchy%` |
| `%ibeco_toprewards_<dönem>_left%` | Sıralama ödüllerine kalan süre (`week`, `month`) | `%ibeco_toprewards_week_left%` → 2d 5h<br>`%ibeco_toprewards_month_left%` |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Korumalar: sayı, limit, şu an baskın var mı | `%ibeco_privat_count%` → 2<br>`%ibeco_privat_limit%` → 3<br>`%ibeco_privat_raid%` → false |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | Oyuncunun durduğu koruma | `%ibeco_privat_here_owner%` → Steve<br>`%ibeco_privat_here_type%`<br>`%ibeco_privat_here_hp%` → 8<br>`%ibeco_privat_here_max%` → 10<br>`%ibeco_privat_here_shield%` → 1h 20m |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Kredi: borç, kalan süre, `true/false` | `%ibeco_loan_debt%` → 550<br>`%ibeco_loan_due%` → 2d 5h<br>`%ibeco_loan_overdue%` → false |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Vadeli mevduat: adet ve toplam | `%ibeco_terms_count%` → 1<br>`%ibeco_terms_total%` → 5000 |
| `%ibeco_bounty%` | Oyuncunun başındaki ödül | `%ibeco_bounty_formatted%` → 1 000.00$ |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Günlük ödül | `%ibeco_daily_streak%` → 5<br>`%ibeco_daily_ready%` → true<br>`%ibeco_daily_next%` → 3h 10m |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Piyango | `%ibeco_lottery_pot_formatted%` → 12 000.00$<br>`%ibeco_lottery_tickets%` → 5<br>`%ibeco_lottery_next%` → 6h 15m |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Klan bankası | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_balance_formatted%` → 250 000.00$ |
| `%ibeco_pay_left[_<para birimi>]%` | Bugün daha ne kadar gönderilebilir | `%ibeco_pay_left%` → 40000<br>`%ibeco_pay_left_rubies%` → ∞ |
| `%ibeco_balances%` · `%ibeco_balances_<para birimi>%` | Tüm haritalardaki para tek satırda (`join-message.hide-maps` hariç) | `%ibeco_balances%` → Survival: 12 450$ · Anarchy: 3 120$<br>`%ibeco_balances_dollars%`<br>`%ibeco_balances_short%` → Survival: 12.4k$ · Anarchy: 3.1k$ |
| `%ibeco_online%` · `%ibeco_online_maps%` · `%ibeco_online_<map>%` | Çevrimiçi oyuncu: toplam · her harita tek satırda (`no-income-maps` hariç) · tek haritada | `%ibeco_online%` → 17<br>`%ibeco_online_maps%` → Anarchy 5 • Survival 12<br>`%ibeco_online_anarchy%` → 5 |
| `%ibeco_bank%` · `%ibeco_bank_<harita>%` | Bankadaki birikim | `%ibeco_bank_formatted%` → 5 000.00$<br>`%ibeco_bank_survival_formatted%` |
| `%ibeco_season_<harita>%` · `%ibeco_hof_<harita>_<sıra>_name%` · `_value` | Sezonlar: son numara; son sezonun sıralaması | `%ibeco_season_anarchy%` → 3<br>`%ibeco_hof_anarchy_1_name%` → Steve<br>`%ibeco_hof_anarchy_1_value_formatted%` → 98 000.00$<br>`%ibeco_season_all%`<br>`%ibeco_hof_all_1_name%`<br>`%ibeco_hof_all_1_value%` |
| `%ibeco_mine_<maden>_reset%` · `%ibeco_mine_<maden>_left%` | Maden: dolmaya kalan süre, kalan % | `%ibeco_mine_iron_reset%` → 12m<br>`%ibeco_mine_iron_left%` → 64 |
| `%ibeco_earned_hour%` | Bu saat moblar ve cevherden kazanılan | `%ibeco_earned_hour%` → 350 |
| `%ibeco_goal_<hedef>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Sunucu hedefi | `%ibeco_goal_fountain_percent%` → 40<br>`%ibeco_goal_fountain_collected%` → 40000<br>`%ibeco_goal_fountain_target%` → 100000<br>`%ibeco_goal_fountain_left%` → 60000<br>`%ibeco_goal_fountain_name%`<br>`%ibeco_goal_fountain_mine%` → 500 |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Davet edilen, sayılan | `%ibeco_referrals%` → 3<br>`%ibeco_referrals_paid%` → 2 |
| `%ibeco_case_keys%` · `%ibeco_case_keys_items%` · `%ibeco_case_keys_total%` · `%ibeco_cases_opened%` | Tüm sanal kasa anahtarları / envanterdeki eşya anahtarlar / ikisi birden; sonda `_<şablon>` — tek kasa: `%ibeco_case_keys_legendary%`. Açılan kasalar | `%ibeco_case_keys%` → 4<br>`%ibeco_case_keys_items%` → 1<br>`%ibeco_case_keys_total%` → 5<br>`%ibeco_case_keys_legendary%` → 2<br>`%ibeco_case_keys_items_legendary%`<br>`%ibeco_case_keys_total_legendary%`<br>`%ibeco_cases_opened%` → 31 |
| `%ibeco_insurance%` · `%ibeco_insured%` | Sigorta: kalan süre, `true/false` | `%ibeco_insurance%` → 3d 4h<br>`%ibeco_insured%` → true |
| `%ibeco_debt%` · `%ibeco_lent%` | Oyunculara borç, size borç | `%ibeco_debt%` → 0<br>`%ibeco_lent%` → 1000 |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Kendi bölgeleri, boş ilanlar | `%ibeco_realty_owned%` → 1<br>`%ibeco_realty_free%` → 6 |
| `%ibeco_casino_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Kumarhane, tüm oyunlar: tur, galibiyet, mağlubiyet, % galibiyet, yatırılan, kâr | `%ibeco_casino_played%` → 120<br>`%ibeco_casino_won%` → 55<br>`%ibeco_casino_lost%` → 65<br>`%ibeco_casino_winrate%` → 45<br>`%ibeco_casino_wagered%` → 24000<br>`%ibeco_casino_profit%` → -1500 |
| `%ibeco_casino_<oyun>_played%` · `_won` · `_lost` · `_winrate` · `_wagered` · `_profit` | Aynısı tek oyun için | `%ibeco_casino_crash_played%`<br>`%ibeco_casino_crash_won%`<br>`%ibeco_casino_crash_lost%`<br>`%ibeco_casino_crash_winrate%`<br>`%ibeco_casino_crash_wagered%`<br>`%ibeco_casino_crash_profit%` |
| `%ibeco_casino_<oyun>_plays_left%` · `%ibeco_casino_loss_left%` | Bugün kalan oyun · bugün daha ne kadar kaybedilebilir (`∞` — sınırsız) | `%ibeco_casino_crash_plays_left%` → 12<br>`%ibeco_casino_loss_left%` → ∞ |
| `%ibeco_casino_top_<oyun\|all>_<n>_name%` · `_value` | Kâra göre kumarhane sıralaması | `%ibeco_casino_top_crash_1_name%` → Steve<br>`%ibeco_casino_top_crash_1_value%`<br>`%ibeco_casino_top_all_1_name%`<br>`%ibeco_casino_top_all_1_value%` |
| `%ibeco_casino_top_map_<harita\|all>_<n>_name%` · `_value` | Bir haritanın kâra göre sıralaması (tüm oyunlar); `all` — tüm haritalar | `%ibeco_casino_top_map_anarchy_1_name%`<br>`%ibeco_casino_top_map_anarchy_1_value%`<br>`%ibeco_casino_top_map_all_1_name%` |
| `%ibeco_coinflip_open%` · `%ibeco_coinflip_biggest%` | Açık yazı tura bahisleri, en büyüğü | `%ibeco_coinflip_open%` → 3<br>`%ibeco_coinflip_biggest%` → 5000 |
| `%ibeco_jackpot_pot[_<harita>]%` · `_players` · `_left` · `_chance` · `%ibeco_jackpot_last_winner%` · `%ibeco_jackpot_last_pot%` | Jackpot: kasa, oyuncu, çekilişe saniye, şansın %; son kazanan ve kasa | `%ibeco_jackpot_pot%` → 4500<br>`%ibeco_jackpot_pot_anarchy%`<br>`%ibeco_jackpot_players%` → 3<br>`%ibeco_jackpot_left%` → 25<br>`%ibeco_jackpot_chance%` → 33<br>`%ibeco_jackpot_last_winner%` → Steve<br>`%ibeco_jackpot_last_pot%` |
| `%ibeco_crash_multiplier[_<harita>]%` · `_state` · `_players` · `_left` · `%ibeco_crash_history%` · `%ibeco_crash_last%` | Crash: çarpan, durum, oyuncu, başlangıca saniye; son sonuçlar | `%ibeco_crash_multiplier%` → 1.84<br>`%ibeco_crash_multiplier_anarchy%`<br>`%ibeco_crash_state%`<br>`%ibeco_crash_players%` → 2<br>`%ibeco_crash_left%` → 8<br>`%ibeco_crash_history%`<br>`%ibeco_crash_last%` → 2.31 |
| `%ibeco_roulette_left[_<harita>]%` · `_players` · `%ibeco_roulette_history%` · `%ibeco_roulette_last%` · `%ibeco_roulette_last_color%` | Rulet: dönüşe saniye, oyuncu; son sayılar, son sayı ve renk | `%ibeco_roulette_left%` → 20<br>`%ibeco_roulette_left_anarchy%`<br>`%ibeco_roulette_players%` → 4<br>`%ibeco_roulette_history%`<br>`%ibeco_roulette_last%` → 17<br>`%ibeco_roulette_last_color%` |
| `%ibeco_auction_lots%` · `%ibeco_auction_limit%` | İlanların · limitin | `%ibeco_auction_lots%` → 2<br>`%ibeco_auction_limit%` → 5 |
| `%ibeco_clan_tag%` · `%ibeco_clan_tag_%` · `%ibeco_clan_tag_plain%` | Seçilen stilde klan etiketi; sonrasında boşlukla; renksiz | `%ibeco_clan_tag%` → [WOLF]<br>`%ibeco_clan_tag_%` → [WOLF]<br>`%ibeco_clan_tag_plain%` → WOLF |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` · `_level%` · `_members%` · `_online%` · `_xp%` · `_place%` · `_kills%` · `_rubies%` | Klanın adı, rolü, seviyesi, üyeleri, çevrimiçi, XP, yeri, öldürmeleri, yakutları | `%ibeco_clan_name%` → Wolves<br>`%ibeco_clan_role%`<br>`%ibeco_clan_level%` → 3<br>`%ibeco_clan_members%` → 8<br>`%ibeco_clan_online%` → 2<br>`%ibeco_clan_xp%` → 3400<br>`%ibeco_clan_place%` → 1<br>`%ibeco_clan_kills%` → 57<br>`%ibeco_clan_rubies%` → 120 |
| `%ibeco_clan_wins%` · `_losses%` · `_allies%` · `_war%` · `_war_score%` · `_booster%` · `_base_level%` · `_base_hp%` · `_points%` | Savaş zaferleri ve yenilgileri, müttefikler, şimdiki düşman, savaş skoru, güçlendirici, üs seviyesi ve dayanıklılığı, noktalar | `%ibeco_clan_wins%` → 4<br>`%ibeco_clan_losses%` → 1<br>`%ibeco_clan_allies%` → 2<br>`%ibeco_clan_war%` → FOX<br>`%ibeco_clan_war_score%`<br>`%ibeco_clan_booster%`<br>`%ibeco_clan_base_level%` → 2<br>`%ibeco_clan_base_hp%`<br>`%ibeco_clan_points%` → 1 |
| `%ibeco_clantop_<level\|money\|kills\|wins>_<n>_<name\|tag\|value>[_<map>\|_all]%` | sıralamada 1. yer: `level`, `money`, `kills`, `wins`; sonda harita veya `all` | `%ibeco_clantop_level_1_name%` → Wolves<br>`%ibeco_clantop_level_1_tag%`<br>`%ibeco_clantop_level_1_value%`<br>`%ibeco_clantop_money_1_name_anarchy%`<br>`%ibeco_clantop_kills_2_name_all%`<br>`%ibeco_clantop_wins_1_value%` |
| `%ibeco_dmarket_lots%` · `%ibeco_dmarket_limit%` · `%ibeco_dmarket_total%` (`_<map>`, `_all`) | Bağış pazarındaki ilanlarınız · sınırınız · haritadaki ilanlar (sonda harita varsa onunki, `all` — hepsi) | `%ibeco_dmarket_lots%` → 1<br>`%ibeco_dmarket_limit%` → 5<br>`%ibeco_dmarket_total%` → 14<br>`%ibeco_dmarket_total_anarchy%`<br>`%ibeco_dmarket_total_all%` |
| `%ibeco_kills_day%` · `%ibeco_playtime_day%` | Öldürmeleriniz ve süreniz: `day`, `week`, `wipe`, `all` (sona harita eklenebilir) | `%ibeco_kills_day%`<br>`%ibeco_kills_week%`<br>`%ibeco_kills_wipe%`<br>`%ibeco_kills_all%`<br>`%ibeco_kills_week_anarchy%`<br>`%ibeco_kills_all_server%`<br>`%ibeco_playtime_day%`<br>`%ibeco_playtime_week%`<br>`%ibeco_playtime_wipe%`<br>`%ibeco_playtime_all%`<br>`%ibeco_playtime_all_server%` |
| `%ibeco_topkills_week_1_name%` · `%ibeco_topkills_week_1_value%` · `%ibeco_toponline_week_1_name%` · `_value%` | Sıralamadaki yer: ad ya da değer (sona harita eklenebilir) | `%ibeco_topkills_week_1_name%` → Steve<br>`%ibeco_topkills_week_1_value%` → 34<br>`%ibeco_topkills_week_1_name_anarchy%`<br>`%ibeco_toponline_week_1_name%` → Alex<br>`%ibeco_toponline_week_1_value%`<br>`%ibeco_toponline_all_1_name_server%` |
| `%ibeco_auction_mail%` · `%ibeco_auction_has_mail%` | Postadaki eşyalar · `true`/`false` | `%ibeco_auction_mail%` → 3<br>`%ibeco_auction_has_mail%` → true |
| `%ibeco_auction_total%` · `%ibeco_auction_all%` | Haritandaki ilanlar · tüm haritalarda | `%ibeco_auction_total%` → 42<br>`%ibeco_auction_all%` → 80 |
| `%ibeco_quests_daily_done%` · `%ibeco_quests_daily_total%` · `%ibeco_quests_weekly_done%` · `%ibeco_quests_weekly_total%` | Görevler yapılan · verilen (gün, hafta) | `%ibeco_quests_daily_done%` → 2<br>`%ibeco_quests_daily_total%` → 3<br>`%ibeco_quests_weekly_done%` → 1<br>`%ibeco_quests_weekly_total%` → 3 |
| `%ibeco_pass_level%` · `%ibeco_pass_max%` · `%ibeco_pass_xp%` · `%ibeco_pass_season%` | Sezon kartı: seviye · son seviye · XP · sezon | `%ibeco_pass_level%` → 12<br>`%ibeco_pass_max%` → 30<br>`%ibeco_pass_xp%`<br>`%ibeco_pass_season%` → 1 |
| `%ibeco_event_active%` · `%ibeco_event_on%` · `%ibeco_event_left%` · `%ibeco_event_next%` · `%ibeco_event_next_in%` | Ekonomi etkinliği: süren · `true`/`false` · kalan süre · sıradaki · ona kalan süre | `%ibeco_event_active%`<br>`%ibeco_event_on%` → true<br>`%ibeco_event_left%` → 45m<br>`%ibeco_event_next%`<br>`%ibeco_event_next_in%` → 3h |
| `%ibeco_auction_total_<harita>%` · `%ibeco_auction_map_<harita>%` · `%ibeco_quests_daily_done_<harita>%` · `%ibeco_pass_level_<harita>%` (ayrıca `_xp_`, `_max_`) · `%ibeco_quests_map%` · `%ibeco_pass_map%` | Verilen harita için aynısı; harita adı | `%ibeco_auction_total_anarchy%`<br>`%ibeco_auction_map_anarchy%` → Anarchy<br>`%ibeco_quests_daily_done_anarchy%`<br>`%ibeco_pass_level_anarchy%`<br>`%ibeco_pass_xp_anarchy%`<br>`%ibeco_pass_max_anarchy%`<br>`%ibeco_quests_map%`<br>`%ibeco_pass_map%` |
| `%ibeco_orders_mine%` · `%ibeco_orders_total%` · `%ibeco_orders_all%` | Siparişlerin · haritadakiler · tümü | `%ibeco_orders_mine%` → 2<br>`%ibeco_orders_total%` → 15<br>`%ibeco_orders_all%` → 30 |
| `%ibeco_market_<item>%` · `%ibeco_market_<item>_change%` · `%ibeco_market_<item>_buy%` · `%ibeco_market_<item>_sell%` | Eşya fiyatı, günlük değişim, alış ve satış | `%ibeco_market_diamond%` → 100<br>`%ibeco_market_diamond_change%` → +4.2%<br>`%ibeco_market_diamond_buy%`<br>`%ibeco_market_diamond_sell%` |
| `%ibeco_shops_mine%` · `%ibeco_shops_empty%` · `%ibeco_shops_total%` | Dükkânların · boş olanlar · tümü | `%ibeco_shops_mine%` → 3<br>`%ibeco_shops_empty%` → 1<br>`%ibeco_shops_total%` → 25 |
| `%ibeco_sellchest_left%` · `%ibeco_sellchest_limit%` · `%ibeco_sellchest_sold%` · `%ibeco_sellchest_count%` | Satış sandığı: bugün kalan, sınır, satılan (`_formatted`, `_short` da var), sandık sayısı | `%ibeco_sellchest_left_formatted%`<br>`%ibeco_sellchest_limit_formatted%`<br>`%ibeco_sellchest_sold_formatted%`<br>`%ibeco_sellchest_count%` → 1 |
| `%ibeco_votes_total%` · `%ibeco_votes_streak%` · `%ibeco_votes_party%` · `%ibeco_votes_party_goal%` · `%ibeco_votes_party_left%` | Oylar · art arda gün · ortak hedef: şimdi, hedef, kalan | `%ibeco_votes_total%` → 12<br>`%ibeco_votes_streak%` → 3<br>`%ibeco_votes_party%` → 20<br>`%ibeco_votes_party_goal%` → 50<br>`%ibeco_votes_party_left%` → 30 |
| `%ibeco_command_price_<command>%` · `%ibeco_autobalance%` | Komut fiyatı · otomatik denge sonrası gelir, % | `%ibeco_command_price_home%` → 50<br>`%ibeco_autobalance%` → 90 |
| `%ibeco_jobs%` · `%ibeco_job_<job>_level%` · `%ibeco_job_<job>%` | Mesleklerin · meslekteki seviye · sende varsa `true` | `%ibeco_jobs%`<br>`%ibeco_job_miner_level%` → 4<br>`%ibeco_job_miner%` → true |
| `%ibeco_booster%` · `%ibeco_booster_left%` · `%ibeco_booster_global%` · `%ibeco_booster_global_left%` · `%ibeco_booster_total%` | Güçlendiricin, kalan süre · sunucununki · toplam çarpan | `%ibeco_booster%` → x2<br>`%ibeco_booster_left%` → 40m<br>`%ibeco_booster_global%`<br>`%ibeco_booster_global_left%`<br>`%ibeco_booster_total%` → x2 |
| `%ibeco_kit_<kit>%` · `%ibeco_kit_<kit>_ready%` | Kitin alınmasına kalan süre · `true`/`false` | `%ibeco_kit_starter%` → 5h 20m<br>`%ibeco_kit_starter_ready%` → false |
| `%ibeco_daily_next_milestone%` | Seri ödüllü bir sonraki gün | `%ibeco_daily_next_milestone%` → 7 |
| `%ibeco_achievements_done%` · `%ibeco_achievements_total%` · `%ibeco_collections_done%` · `%ibeco_collections_total%` (`_<map>`) | Kazanılan başarımlar ve toplam; sonda harita varsa o harita | `%ibeco_achievements_done%` → 4<br>`%ibeco_achievements_total%` → 10<br>`%ibeco_achievements_done_anarchy%`<br>`%ibeco_collections_done%` → 1<br>`%ibeco_collections_total%`<br>`%ibeco_collections_done_anarchy%` |
| `%ibeco_title%` · `%ibeco_title_<map>%` | Seçili unvan | `%ibeco_title%`<br>`%ibeco_title_anarchy%` |
| `%ibeco_contract_item%` · `_done` · `_amount` · `_percent` · `_time` · `_reward` · `_mine` (`_<map>`) | Süren ilk kontrat: eşya, teslim, miktar, yüzde, süre, ödül, katkın (`mine`) | `%ibeco_contract_item%`<br>`%ibeco_contract_done%`<br>`%ibeco_contract_amount%`<br>`%ibeco_contract_percent%`<br>`%ibeco_contract_time%`<br>`%ibeco_contract_reward%`<br>`%ibeco_contract_mine%`<br>`%ibeco_contract_percent_anarchy%` |
| `%ibeco_live_auction_item%` · `_price` · `_player` · `_time` · `_map` · `_next` · `_active` | Canlı müzayede: ürün, teklif, önde olan, süre, harita, sonrakine kalan süre | `%ibeco_live_auction_item%`<br>`%ibeco_live_auction_price%`<br>`%ibeco_live_auction_player%`<br>`%ibeco_live_auction_time%`<br>`%ibeco_live_auction_map%`<br>`%ibeco_live_auction_next%`<br>`%ibeco_live_auction_active%` |
| `%ibeco_mystats_day_in%` · `%ibeco_mystats_week_out%` · `%ibeco_mystats_month_net%` | Gün, hafta veya ayın parası: `in`, `out`, `net` (`_formatted`, `_short` da olur) | `%ibeco_mystats_day_in%`<br>`%ibeco_mystats_day_out%`<br>`%ibeco_mystats_day_net%`<br>`%ibeco_mystats_week_in%`<br>`%ibeco_mystats_week_out%`<br>`%ibeco_mystats_week_net%`<br>`%ibeco_mystats_month_in%`<br>`%ibeco_mystats_month_out%`<br>`%ibeco_mystats_month_net%`<br>`%ibeco_mystats_week_net_formatted%` |
| `%ibeco_wipe_date%` · `%ibeco_wipe_time%` | Sonraki planlı sıfırlamanın tarihi ve kalan süre | `%ibeco_wipe_date%`<br>`%ibeco_wipe_time%` → 5d 3h |

Para placeholder'ları sonda `_formatted` ve `_short` da kabul eder.

</details>

---

---

---

---

---

<a id="v152"></a>
## 52. Bağış pazarı, öldürme ve süre sıralaması, yazılar (1.5.2)

<a id="donation-market"></a>
### Bağış pazarı: `/dmarket`

Oyuncular eşyalarını birbirine bağış parasıyla (yakut) satar. Müzayede `/ah` oyun parasıyla kalır, fiyatlar karışmaz.

```
/dmarket
/dmarket sell 50
/dmarket sell 50 16
/dmarket my
/ibholo create dmarket
/ibholo create button dmarket
```

Yalnızca sabit fiyat, teklif yok. Her haritanın kendi pazarı var: eşyalar haritalar arasında geçmez. Alınan ve satılmayan eşyalar `/ibmail` içinde bekler. Müzayededeki yakutlu ilanlar buraya kendiliğinden taşınır. Müzayedede yeniden yakutla satmak için: `donation-market.enabled: false` ve `auction.currencies` içine `rubies`.

**Aynı eşyalar yığılmaz.** Her eşya bir kez, ilan sayısı ve tane fiyatıyla görünür. Tıklayınca o eşyanın farklı oyunculardan tüm ilanları açılır; Geri aynı sayfaya döndürür. `auction` ya da `donation-market` içinde `group-items: false` tüm ilanları karışık gösterir, tekrarlanan eşyaya tıklamak aynı pencereyi açar. Oyuncu görünümü kendisi için menüdeki düğmeyle değiştirebilir.

<p align="center"><a href="images/gallery/1.5.2-dmarket.png"><img src="images/gallery/1.5.2-dmarket.png" alt="Bağış pazarı: menü, hologram ve düğme" width="800"></a><br><sub>Bağış pazarı: menü, hologram ve düğme</sub></p>

<a id="player-tops"></a>
### En çok öldürenler ve en çok oynayanlar

Her harita kendini sayar: bugün, bu hafta, son wipe'tan beri ve tüm zamanlar. Sayım 1.5.2 kurulunca başlar.

```
/topkills
/topkills week
/toponline day anarchy
/ibholo create kills-top
/ibholo create online-top anarchy
```

Sayılmaz: 30 dakika içinde aynı kurban, aynı IP'deki oyuncular, 5 dakikadan uzun AFK, hub. Hepsi `player-tops` içinde ayarlanır.

**Tüm sunucu.** Harita yerine `all` yazın, hologram tüm haritaları birleştirir: tüm zamanların öldürme ve süresini wipe sıfırlamaz; para, tüm haritalardaki şu anki toplamdır, sıfırlanan harita ondan çıkar. Tüm sunucunun şöhret salonu, bir oyuncunun tüm haritalardaki tüm sezonlarda kaç kez 1., 2. ve 3. olduğunu sayar. Ödüller harita başına kalır. Yer tutucular: harita yerine `server` (`%ibeco_kills_all_server%`), `%ibeco_hof_all_1_name%`, `%ibeco_hof_all_1_value%`, `%ibeco_season_all%`.

```
/ibholo create kills-top all
/ibholo create online-top all
/ibholo create top all
/ibholo create halloffame all
/baltop all
/topkills all server
/halloffame all
```

**[→ Tüm sunucunun hologramları (all)](#holo-all)**

<a id="activity-rewards"></a>
### Bu sıralamaların ödülleri

Gün (gece yarısı), hafta (pazarı pazartesiye bağlayan gece) ve haritanın wipe sonu için: zamanlanmış ya da `/ibe reset` ile. İlk üç kazanır; hologram pano birincilik ödülünü gösterir ve ayarlarla değişir.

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

**Eski sürümden mi güncellediniz?** Bu ödüller önce kapalıdır, eklenti siz olmadan yakut dağıtmasın diye. Tutarları kontrol edin, `top-rewards.activity.enabled: true` yapın ve `/ibe reload` yazın (ya da `/ibe editor` → Özellikler).

<p align="center"><a href="images/gallery/1.5.2-tops.png"><img src="images/gallery/1.5.2-tops.png" alt="Ödül panosu, oynama süresi, şöhret salonu, klan sıralamaları" width="800"></a><br><sub>Ödül panosu, oynama süresi, şöhret salonu, klan sıralamaları</sub></p>

<a id="labels"></a>
### NPC, kasa ve heykel üstü yazılar

Her yazı değiştirilebilir ya da gizlenebilir, çoktan konmuş NPC'de bile. Yazısız da her şey çalışır. Adlar: `/ibtrader list`, `/ibcase list`, `/ibstatue list`.

```
/ibtrader holo miner off                      # NPC üstünde hiçbir şey yok
/ibtrader holo miner title                    # yalnızca ad, parıltılı ve arka planlı (1.5.6)
/ibtrader holo miner name                     # oyunun sıradan isim etiketi (tek renk)
/ibtrader holo miner height 0.5               # daha yukarı (eksiyle aşağı)
/ibtrader holo miner scale 1.3                # daha büyük
/ibtrader holo miner background #A0103010     # kendi arka planı; none — yok
/ibtrader holo miner text &6&lORE\n&7SELL ME  # kendi metni, \n — yeni satır
/ibtrader holo miner default                  # yeniden normal görünüm
/ibcase holo spawn off
/ibstatue holo anarchy height 0.3
```

Hepsi birden: ad yerine `all`. Kasa ve heykellerde aynı ayarlar var (`name` hariç): `on`, `off`, `height`, `x`, `z`, `scale`, `background`, `width`, `text`, `default`. Kasa düzenleyicide tabelalı bir düğme var. Satıcılarda `/ibholo set` ayarlarının hepsi de çalışır: `icon`, `padding`, `facing`, `line-spacing`...

<a id="progress-bar"></a>
### İlerleme çubuğu

`▰▰▰▰▰▰▱▱▱▱ 60%` — Her yerde aynı: görevler, başarımlar, sözleşmeler, koleksiyonlar, sezon bileti, hedefler ve hologramlar. Simgeler, renkler ve uzunluk `progress-bar` içinde.

<a id="clan-system"></a>
## 53. Klanlar (1.5.2 → 1.5.3)

Oyuncular klanlarda birleşir. Klan tüm sunucu için tektir: üyeler, roller, seviye ve yakutlar ortaktır. Kasa, depo ve evler her haritada ayrıdır, bu yüzden para ve eşya haritalar arasında geçmez.

Klanlar bütün olarak açılır veya kapatılır: `config.yml` içinde `clan-system.enabled` ya da `/ibe editor` → Özellikler → Klanlar. Geri kalan her şey (fiyatlar, roller, seviyeler, etiketler, wipe) `clans/clans.yml` dosyasındadır; sonra `/ibe reload`.

> [!NOTE]
> **Sunucuda başka bir klan eklentisi mi var?** SimpleClans, UltimateClans, Towny, Factions, Lands ve benzerleriyle kendi klanlarımız kendiliğinden kapalı kalır, `/clanbank` eskisi gibi o eklentiyle çalışır. Yine de kendi klanları kullanmak için: `clan-system.provider: own`.

### Nasıl başlanır

```
/clan create Wolves WOLF                # klan kur: ad, sonra kısa etiket
/clan list                              # bir klan bul ve katıl
/clan invite Steve                      # oyuncu davet et
/clan accept                            # kim katılmak istiyor
/clan                                   # menü: her şey burada
/cc Hello!                              # klana tek mesaj; yalnızca `/cc` — tüm mesajlar oraya gider
/clan home · /clan sethome              # klan evine ışınlan / evi ayarla
/clan transfer · leave · disband        # klanı devret / ayrıl / dağıt
```

<p align="center"><a href="images/gallery/1.5.2-clans.png"><img src="images/gallery/1.5.2-clans.png" alt="Klan menüsü, depo ve banka" width="800"></a><br><sub>Klan menüsü, depo ve banka</sub></p>

<a id="clan-first-steps"></a>
### İlk klanınız, adım adım

1. Bir oyun haritasına gidin (hub değil) ve `/clan create Wolves WOLF` yazın. Önce ad, sonra kısa etiket. Bu haritanın 10 000 $ parasına mal olur.
2. Arkadaşınızı davet edin: `/clan invite Steve`. O da `/clan join Wolves` yazar. Diğerleri sizi `/clan list` içinde bulup istek gönderir; `/clan` → İstekler bölümünde görünür.
3. Bankaya para yatırın: `/clan bank deposit 1000`. Para bu haritada kalır.
4. Klan evinin olacağı yerde durun ve `/clan sethome` yazın. Artık herkes `/clan home` kullanabilir.
5. Depoyu `/clan chest` ile açın ve eşyaları normal sandık gibi koyun.
6. `/clan bank rubies 100` ile yakut yatırın, sonra `/clan tag` içinde renk seçin. Etiket TAB ve sohbet için hazır.

<a id="clan-menu"></a>
### `/clan` menüsünün tüm düğmeleri

| | |
|---|---|
| **Klan (üstteki simge)** | Lider, rolünüz, seviye, XP ve sıralamadaki yer |
| **Üyeler** | Klanda ve çevrimiçi olanlar. Lider oyuncuya tıklar: rol değiştir, lider yap, at |
| **Klan bankası** | Yatır, çek, haftalık aidat, kazanç yüzdesi, günlük |
| **Klan deposu** | Bu haritanın ortak sandığı |
| **Klan evi** | Sol tık: ışınlan. Sağ tık: buraya kur. Shift ile: ikinci ev |
| **Klan seviyeleri** | Her seviyenin verdiği şeyler ve XP kaynakları |
| **Etiket ve süsler** | Etiket stili, klan simgesi, yeni ad, ikinci ev, hepsi yakutla |
| **Klan sıralamaları** | Seviye, para ve öldürmeye göre |
| **Klan sohbeti** | Sohbetinizi klana ve geri çevirir, `/cc` ile aynı |
| **İstekler** | Sol tık: katılmak isteyenler. Sağ tık: oyuncu davet et |
| **Klan ayarları** | Katılma şekli, açıklama, üyeler arası hasar, roller ve izinler, günlük |
| **Üs** | klanın haritadaki korumalı arazisi. [→](#clan-base) |
| **Görevler** | tüm klana haftada 3 görev. [→](#clan-tasks) |
| **Güçlendiriciler** | bir saat herkese daha çok para. [→](#clan-boost) |
| **İttifaklar** | en çok 3 dost klan ve ortak sohbet. [→](#clan-allies) |
| **Savaşlar** | ortada para olan savaş. [→](#clan-war) |

### Roller

| | Yardımcı | Subay | Üye | Çaylak |
|---|:---:|:---:|:---:|:---:|
| Depodaki eşyaları taşıma | ✔ | ✔ | ✔ | — |
| Davet ve kabul | ✔ | ✔ | — | — |
| Alt rolleri atma | ✔ | ✔ | — | — |
| Kasadan para çekme | ✔ | ✔ | — | — |
| Klan evini ayarlama | ✔ | — | — | — |
| Klan ayarları | ✔ | — | — | — |
| Alt rolleri değiştirme | ✔ | — | — | — |
| `withdraw-per-day` | 50 000 $ | 5 000 $ | 0 $ | 0 $ |

Lider kendi klanı için rol adlarını, yetkileri ve günlük sınırları değiştirebilir: `/clan settings` → Roller. Çaylak 3 günde üye olur.

```
/clan role Steve officer
/clan kick Steve
```

### Seviyeler

| Seviye | Gereken XP | Üye | Depo | Harita başına kasa sınırı |
|---|---|---|---|---|
| 1 | 0 | 5 | 9 | 250 000 $ |
| 2 | 1 000 | 7 | 18 | 500 000 $ |
| 3 | 3 000 | 10 | 27 | 1 000 000 $ |
| 4 | 7 000 | 12 | 36 | 2 000 000 $ |
| 5 | 15 000 | 15 | 45 | 4 000 000 $ |
| 6 | 30 000 | 20 | 54 | 10 000 000 $ |

XP görevlerden, öldürmelerden, satışlardan, cevherden, yaratıklardan ve oyun süresinden gelir; oyuncu başına günde en çok 100. Aynı IP'deki birkaç oyuncu bir sayılır. Wipe seviyeyi sıfırlamaz.

<a id="clan-bank"></a>
### Kasa

Para, bulunduğunuz haritada konur ve çekilir. Her rolün günlük sınırı vardır, tüm hareketler günlükte görünür. Çekilen para `/pay` sınırına sayılır.

```
/clan bank
/clan bank deposit 1000
/clan bank withdraw 1000
/clan bank pay Steve 500
/clan bank fee 200
/clan bank percent 5
/clan bank log
```

Lider bir haritada haftalık aidat ve kazançtan yüzde (0–10%) belirleyebilir. Yüzde, katılmadan önce görünür.

### Klan yakutları

Her üye yakut koyabilir ama **kimse geri alamaz**, lider bile. Etiket stilleri, klan simgesi, yeni ad ve ikinci ev bunlarla alınır. Klan dağıtılırsa kalan, verenlere döner.

```
/clan bank rubies 100
/clan tag
/clan rename Wolves WOLF
```

### Depo

Her haritada ayrı, ortak bir sandık. Biri eşya taşırken diğerleri yalnızca bakabilir, böylece eşya çoğalmaz. Günlük, kimin ne koyup aldığını gösterir. Banknot ve kasa anahtarı konulamaz.

```
/clan chest
```

<a id="clan-privat"></a>
### Özel alanınızı klana açın

Özel alanınızda durun, menüsünü açın ve klan düğmesine tıklayın. Bir tablo açılır: üstte oyuncu adlarıyla klan rolleri, solda eylemler — kapılar, sandıklar, inşa. Yeşil izinli, kırmızı yasaktır; tıklama değiştirir. Role tıklamak tüm sütunu, eyleme tıklamak tüm satırı değiştirir. Sandıklar yasaksa o rol onları kıramaz da. Klandan çıkan erişimini hemen kaybeder. Alan sizin kalır. Bloğunuzun durduğu yerde çalışır, klan evinde değil.

<p align="center"><a href="images/gallery/1.5.2-clan-privat.png"><img src="images/gallery/1.5.2-clan-privat.png" alt="Yeşil: izinli, kırmızı: yasak, her rol için ayrı" width="480"></a><br><sub>Yeşil: izinli, kırmızı: yasak, her rol için ayrı</sub></p>

```
/privat clan
/privat clan doors
/privat clan chests officer
/privat clan build
/privat clan off
```

`doors` / `chests` / `build` / `off` — yalnızca kapılar / sandıklar da / her şey / kapat

<a id="clan-tags"></a>
### Klan etiketleri

<p align="center"><a href="images/gallery/1.5.2-clan-tags.png"><img src="images/gallery/1.5.2-clan-tags.png" alt="Etiket stilleri, klan simgesi ve sohbetteki sıralama" width="800"></a><br><sub>Etiket stilleri, klan simgesi ve sohbetteki sıralama</sub></p>

Lider stili `/clan tag` ile seçer. Satın alınan stil sonsuza dek kalır.

| id | | `format` | `price` |
|---|---|---|---|
| `plain` | Sade | `&8[&f%tag%&8]` | 0 |
| `green` | Yeşil | `&8[&a%tag%&8]` | 0 |
| `blue` | Mavi | `&8[&b%tag%&8]` | 0 |
| `red` | Kırmızı | `&8[&#FF0000%tag%&8]` | 0 |
| `yellow` | Sarı | `&8[&e%tag%&8]` | 0 |
| `orange` | Turuncu | `&8[&#FF8800%tag%&8]` | 50 |
| `pink` | Pembe | `&8[&#FF6EC7%tag%&8]` | 50 |
| `purple` | Mor | `&8[&#A020F0%tag%&8]` | 50 |
| `lime` | Misket limonu | `&8[&#7CFF00%tag%&8]` | 50 |
| `navy` | Koyu mavi | `&8[&#3B5BFF%tag%&8]` | 50 |
| `gold` | Altın | `&8[{gradient:#FFE29A,#FFB300}%tag%&8]` | 100 |
| `fire` | Ateş | `&8[{gradient:#FFD166,#FF3D00}%tag%&8]` | 100 |
| `ocean` | Okyanus | `&8[{gradient:#67E8F9,#2563EB}%tag%&8]` | 100 |
| `emerald` | Zümrüt | `&8[{gradient:#BBF7D0,#16A34A}%tag%&8]` | 100 |
| `amethyst` | Ametist | `&8[{gradient:#F0ABFC,#7C3AED}%tag%&8]` | 100 |
| `ruby` | Yakut | `&8[{gradient:#FF8A8A,#C00000}%tag%&8]` | 100 |
| `sunset` | Gün batımı | `&8[{gradient:#FFB347,#FF3E8A}%tag%&8]` | 100 |
| `candy` | Şeker | `&8[{gradient:#FF9AD5,#9AD5FF}%tag%&8]` | 100 |
| `ice` | Buz | `&8[{gradient:#FFFFFF,#38BDF8}%tag%&8]` | 100 |
| `toxic` | Zehirli | `&8[{gradient:#EAFF00,#2ECC40}%tag%&8]` | 100 |
| `silver` | Gümüş | `&8[{gradient:#FFFFFF,#8A8A8A}%tag%&8]` | 100 |
| `rainbow` | Gökkuşağı (hareketli) | `&8[{wave:#FF5A5A,#FFD93D,#4ADE80,#38BDF8,#C084FC}%tag%&8]` | 200 |
| `shine` | Parıltı (hareketli) | `&8[{wave:#FFC93C,#FFF7D1}%tag%&8]` | 200 |
| `redrun` | Kırmızı (hareketli) | `&8[{wave:#FF0000,#FF9A9A}%tag%&8]` | 200 |
| `lava` | Lav (hareketli) | `&8[{wave:#FF0000,#FF8800,#FFD93D}%tag%&8]` | 200 |
| `wave` | Deniz dalgası (hareketli) | `&8[{wave:#67E8F9,#2563EB}%tag%&8]` | 200 |
| `poison` | Zehir (hareketli) | `&8[{wave:#EAFF00,#2ECC40}%tag%&8]` | 200 |
| `neon` | Neon (hareketli) | `&8[{wave:#FF00C8,#00E5FF}%tag%&8]` | 200 |
| `galaxy` | Galaksi (hareketli) | `&8[{wave:#7C3AED,#F0ABFC,#38BDF8}%tag%&8]` | 200 |

**Kendi stiliniz.** `clans/clans.yml` içindeki `tag-styles` bölümünde bir satırı kopyalayın, id, `name`, `format` ve `price` değerlerini değiştirin, sonra `/ibe reload`. `%tag%` etiketin kendisidir.

`&a` ve `&#FF8800` — renk, `{gradient:#FFE29A,#FFB300}` — renk geçişi, `{wave:#FF5A5A,#38BDF8}` — akan renk (TAB ve hologramlarda). Sohbette gönderilen satır hareket etmez, ama her yeni mesajda renkler farklıdır.

```yaml
tag-styles:
  mint: {name: "&aMint", format: "&8[{gradient:#D9FFF0,#34D399}%tag%&8]", price: 50}
```

<a id="clan-placeholders"></a>
**TAB, sohbet ve hologramlar için yer tutucular**

| | |
|---|---|
| `%ibeco_clan_tag%` | seçilen stilde etiket, klan yoksa boş |
| `%ibeco_clan_tag_%` | sonrasında boşluk olan etiket — takma adın hemen önüne koyun |
| `%ibeco_clan_tag_plain%` | renksiz etiket |
| `%ibeco_clan_name%` · `%ibeco_clan_role%` | klan adı ve oyuncunun rolü |
| `%ibeco_clan_level%` · `%ibeco_clan_xp%` · `%ibeco_clan_place%` | seviye, XP, klanlar arasındaki yer |
| `%ibeco_clan_members%` · `%ibeco_clan_online%` · `%ibeco_clan_kills%` | üyeler, çevrimiçi, öldürülen oyuncular |
| `%ibeco_clan_balance_formatted%` · `%ibeco_clan_rubies%` | oyuncunun bulunduğu haritanın kasası; klan yakutları |
| `%ibeco_clantop_money_1_name%` · `_tag%` · `_value%` · `%ibeco_clantop_kills_1_name_anarchy%` | sıralamada 1. yer: `level`, `money`, `kills`; sonda harita veya `all` |

<a id="clan-tab-chat"></a>
### TAB ve sohbette etiket, adım adım

1. PlaceholderAPI kurun. Başka bir şey indirmek gerekmez: IB Economy yer tutucularını kendisi ekler.
2. **TAB:** `plugins/TAB/groups.yml` dosyasını açın, aşağıdaki satırları yazın ve `/tab reload` çalıştırın. Rütbelerin LuckPerms öneki varsa ikisini de bırakın: önce rütbe, sonra klan.

   ```yaml
   _DEFAULT_:
     tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
     tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
   ```

3. **CMI:** `plugins/CMI/Settings/Chat.yml` dosyasını açın. `%ibeco_clan_tag_%` ifadesini `GeneralFormat` içinde ve `GroupFormat` altındaki her satırda `{displayName}` öncesine koyun, sonra `/cmi reload`. Yalnızca etiketi ekleyin, satırınızın geri kalanı aynı kalsın:

   ```yaml
   GeneralFormat: '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   GroupFormat:
     '1': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
     '2': '{prefix}%ibeco_clan_tag_%{displayName}&7: &f{message}'
   ```

   Etiket yalnızca `GeneralFormat` içindeyse `GroupFormat` gruplarındaki oyuncularda görünmez. En sık yapılan hata budur.
4. **Sohbet eklentisi yoksa:** `clans/clans.yml` içinde `tag.in-chat: true` yapın ve `/ibe reload` çalıştırın. CMI veya başka bir sohbet eklentisi varsa `false` kalsın, yoksa etiket iki kez çıkabilir.
5. **Kontrol:** `/papi parse me %ibeco_clan_tag_%` etiketinizi göstermelidir. Klansız oyuncuda boştur, fazladan boşluk olmaz.

### Klan sıralamaları

Seviye, kasa ve öldürmeye göre. Harita yerine `all` — tüm sunucu.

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

### Wipe ne yapar

Bir haritanın wipe'ı (`/ibe reset` veya zamanlanmış) klanın o haritadaki kasasını, deposunu ve evlerini sıfırlar. Deponun kopyası `backups/clans` içinde kalır. Klan, seviye, yakutlar ve alışverişler kalır, diğer haritalar etkilenmez. Hepsi `wipe` bölümünde ayarlanır.

<a id="clan-153"></a>
### Üs, görevler, savaşlar ve ittifaklar (1.5.3)

Hepsi `/clan` menüsünün ikinci sırasından açılır. Her parçanın kendi anahtarı var: `/ibe editor` → Özellikler → "Klanlar: …" veya `clans/clan-system.yml` içinde `clan-system.<parça>.enabled`. Fiyatlar ve süreler `clans/clans.yml` içinde.

<p align="center"><a href="images/gallery/1.5.3-clan-menu.png"><img src="images/gallery/1.5.3-clan-menu.png" alt="Klan menüsü, roller, haftalık görevler ve güçlendiriciler" width="800"></a><br><sub>Klan menüsü, roller, haftalık görevler ve güçlendiriciler</sub></p>

| | | |
|---|---|---|
| **Üs** | `/clan base` | klanın haritadaki korumalı arazisi |
| **Görevler** | `/clan tasks` | tüm klana haftada 3 görev |
| **Güçlendiriciler** | `/clan boost` | bir saat herkese daha çok para |
| **Maaş ve ikramiye** | `/clan salary` · `/clan bonus 500` | klan bankasından ödemeler |
| **İttifaklar** | `/clan ally FOX` · `/ac Hi!` | en çok 3 dost klan ve ortak sohbet |
| **Savaşlar** | `/clan war FOX 20000` | ortada para olan savaş |
| **Ele geçirme noktaları** | `/clanadmin point create` | bir yeri tut, klana kazandır |
| **Klan şöhret salonu** | `/clan fame` | geçmiş sezonların en iyi klanları |

<a id="clan-windows"></a>
### Minecraft 1.21.6+ sürümünde giriş pencereleri

1.21.6+ sürümde (sunucu ve istemci) miktarlar ve adlar sohbete değil, bir Minecraft penceresine yazılır. Şimdiki değer alanda hazırdır, **Geri** klan menüsüne döner.

| | |
|---|---|
| **Pencere açılır** | klan kurma ve yeniden adlandırma (ad ve etiket birlikte), açıklama, rolün adı ve günlük sınırı, yatırma, çekme, aidat, yüzde, yakut, maaş, prim, savaş bahsi |
| **Ayar ne olursa olsun hep sandık** | klan menüsü, depo, etiketler, rol izinleri, üs, görevler, güçlendiriciler, sıralamalar, oyuncu veya klan seçimi |

Eski sürümlerde, Bedrock’ta ve eski istemcide her şey eskisi gibi: sandık ve sohbet. Her yerde sohbete yazmak için `interface/menu.yml` içine şunu koyup `/ibe reload` yazın:

```yaml
# plugins/IBEconomy/interface/menu.yml
menu:
  clan-dialogs: false
```

<a id="clan-base"></a>
### Üs: Klanın Kalbi

Kalp bir mıknatıs taşı bloğudur; çevresinde tabandan göğe korumalı arazi vardır. Bir klanın her haritada bir üssü olabilir. WorldGuard 7 gerekir.

<p align="center"><a href="images/gallery/1.5.3-clan-base.png"><img src="images/gallery/1.5.3-clan-base.png" alt="Kalp ve yazısı, üs satın alma ve kalkan" width="800"></a><br><sub>Kalp ve yazısı, üs satın alma ve kalkan</sub></p>

1. Bu haritanın bankasında 250 000 $ toplayın: `/clan bank deposit 250000`. Başka haritanın parası sayılmaz.
2. Kalbin duracağı düz bir yerde durun. 15 blok içinde yabancı bölge olmamalı.
3. `/clan base` yazın, "Kalbi buraya koy" düğmesine basıp onaylayın. Bunu yalnızca lider ve yardımcılar yapabilir.
4. Hazır: yabancılar burada inşa edemez, sandık açamaz. Klanın evi yoksa o da buraya kurulur.

| Seviye | Arazi | Fiyat | Günlük bakım | Dayanıklılık |
|---|---|---|---|---|
| 1 | 31×31 | 250 000 $ | 5 000 $ | 10 |
| 2 | 41×41 | 500 000 $ | 8 000 $ | 15 |
| 3 | 51×51 | 1 000 000 $ | 12 000 $ | 20 |
| 4 | 61×61 | 2 000 000 $ | 20 000 $ | 25 |

- **Bakım** günde bir kez bankadan alınır. Banka boşsa koruma 7 gün daha sürer ve klan uyarılır. Sonra para gelene kadar arazi açık kalır.
- **Baskınlar** yalnızca `raid-maps` haritalarında olur (varsayılan Anarşi). 4 bloktan yakın TNT, creeper, kristal ve wither Kalpten 1 puan götürür. Klandan kimse çevrimiçi değilse yarım puan. Diğer haritalarda üs yıkılamaz. Orada kalkan ve onarım düğmeleri yoktur. `anarchy1`, `anarchy2` haritaları kelimeden tanınır. [→](#several-anarchies)
- **Onarım** 10 000 $ tutar ve tüm dayanıklılığı geri getirir. Baskın sırasında yapılamaz.
- **Kalkan**: saati 5 000 $. Patlamalar işlemez ve bir duvar yabancıları içeri almaz; yanında parçacıklar görünür. Varsayılan olarak klanın günde 12 saat kalkanı vardır ve parça parça alınabilir. [İki mod ve örnekler](#clan-shield)
- **Kalp yıkıldı**: arazi artık korunmaz, bu haritada yeni üs 24 saat sonra kurulabilir. Yapılar kalır.
- **Kim ne yapabilir**: düğme "roller × kapı, sandık, inşaat" tablosunu açar. Yeşil izinli, kırmızı yasak. Yanında PvP, yalnız klana giriş ve müttefik hakları düğmeleri var. "Yalnız klan" girişi barışçıl haritalarda çalışır; baskın haritalarında herkes girebilir. Orada PvP her zaman açıktır, böylece klan karşılık verebilir.
- **Hareketli yazı** üssün üstünde: 150 klan yakutu, `/clan tag` içinde bir kez alınır.

<a id="clan-shield"></a>
**Üs üstündeki yazı** (1.5.6). Menüyü Kalbe tıklayarak ya da `/clan base` ile açın; alt sıra yazıyı ayarlar. Bunu yalnızca üssü yönetebilenler görür.

1. Tabelaya tıklayın: satırlar arasında geçer, «Satır 2 / 4». Sağ tık — geri.
2. Yanındaki boya o satırı gösterir ya da gizler.
3. Macenta boya stilini değiştirir: normal, beyaz ya da 13 parıltılı stil.
4. Zümrüt kendi satırınızı ekler: metni sohbete yazın. Kitap onu değiştirir, Shift+sağ tık satırı siler.
5. Pusula yazıyı çevirir: oyuncuya, kuzeye, güneye, doğuya ya da batıya. Sağdaki harita yazıyı iki yüzde gösterir: arkadan da doğru okunur.

İlk satır, etiket ve ad, her zaman görünür. Klan satın aldıysa yalnızca akan renkleri kapatılabilir. Sınırları yönetici `clans/clans.yml` → `base.label` içinde belirler: `own-lines` (kaç kendi satırı), `line-length` (uzunluk), `can-hide` (ne gizlenebilir), `styles` (stiller), `can-turn`.

### Kalkan: parça parça veya katı

Kalkan `/clan base` içinde banka parasıyla alınır: sol tık 1 saat, sağ tık 6, Shift+tık kalan her şey. Baskın sırasında alınamaz. Modu yönetici `clans/clans.yml` içinde seçer:

| | `mode: parts` — Parça parça | `mode: strict` — Katı |
|---|---|---|
| Ne kadar | günde 12 saat, istenen parçalarla: şimdi 1 saat, sonra 6 | tek alım, en çok 12 saat |
| Açık kalkanı uzatma | saat kaldıkça olur | olmaz |
| Ne zaman yeniden alınır | ilk alımdan 24 saat sonra yine 12 saat olur | kalkan bitince 24 saat aradan sonra |
| Arasız en uzun kalkan | 12 saat, sonra en az 3 saat ara | 12 saat, sonra en az 3 saat ara |

3 saatlik ara, gün dönümünde 24 saatlik kalkan olmasın diyedir: gece yarısından önce 12 saat, hemen sonra 12 saat daha.

**Hazır ayarlar.** Varsayılan, günde 12 saat parça parça:

```yaml
base:
  shield:
    mode: parts
    price-per-hour: 5000
    max-hours: 12
    refill-hours: 24
    min-pause-hours: 3
```

12 saat kalkan, 8 saat ara, yine 12 saat:

```yaml
base:
  shield:
    mode: strict
    price-per-hour: 5000
    max-hours: 12
    cooldown-hours: 8
    min-pause-hours: 3
```

Sonra `/ibe reload`. `refill-hours` yalnız `parts`, `cooldown-hours` yalnız `strict`, `min-pause-hours` ikisinde de geçerlidir.

<a id="clan-tasks"></a>
### Görevler

Her pazartesi her haritada 3 yeni görev: satmak, kazmak, yaratık öldürmek, görev bitirmek, birlikte oynamak ve diğerleri. İlerleme ortaktır: üyelerin bu haritada yaptığı her şey sayılır. Ödül bu haritanın bankasına gider, klan XP alır. Liste ve ödüller: `tasks.list`.

<a id="clan-own-tasks"></a>
**Kendi görevleriniz.** `clans/clans.yml` dosyasında `tasks` bölümünü açın. Sekiz görev hazırdır: değiştirin, silin veya kendi satırınızı ekleyin, sonra `/ibe reload`. Her pazartesi eklenti her harita için listeden `per-week` görev seçer.

```yaml
tasks:
  per-week: 3
  list:
    - {type: mine, amount: 1000, money: 20000, xp: 150}
    - {type: player-kill, amount: 15, money: 15000, xp: 150, maps: [anarchy]}
```

`amount` tüm klanın birlikte yaptığı miktardır, `money` o haritanın bankasına, `xp` klana gider. `maps` isteğe bağlıdır: yoksa görev her haritada çıkabilir.

| `type` | Klanın ne yapması gerekir (`amount: 100`) |
|---|---|
| `sell-money` | 100 tutarında sat |
| `sell-items` | Eşya sat: 100 |
| `mine` | Cevher kaz: 100 |
| `kill` | Yaratık öldür: 100 |
| `player-kill` | Oyuncu öldür: 100 |
| `quest` | Görev bitir: 100 |
| `online` | Toplam oyun dakikası: 100 |
| `case-open` | Kasa aç: 100 |
| `auction-sell` | Açık artırmada sat: 100 |
| `auction-buy` | Açık artırmadan al: 100 |
| `casino-play` | Kumarhanede oyna: 100 |
| `daily` | Günlük ödül al: 100 |

<a id="clan-boost"></a>
### Güçlendiriciler

Tüm üyeler bu haritada daha çok kazanır: yaratık, cevher, `/sell` ve meslekler. Normal `/booster` ile toplanır. Banka parasıyla lider ve yardımcılar, yakutla yalnızca lider alır.

| | | |
|---|---|---|
| ×1.25 | 60 min | 20 000 $ |
| ×1.5 | 60 min | 50 000 $ |
| ×1.5 | 60 min | 60 yakut |

<a id="clan-salary"></a>
### Maaş ve ikramiye

Lider her role maaş belirler: `/clan bank` → Maaşlar. 7 günde bir bu haritanın bankasından ödenir. 7 gündür oynamayan almaz. Para yetmezse eklenti ertesi gün yeniden dener.

```
/clan salary                            # maaş menüsü
/clan salary officer 5000               # subaylar 5 000 $ alır, 0 kaldırır
/clan bonus 500                         # her üyeye hemen 500 $
```

<a id="clan-allies"></a>
### İttifaklar

Müttefikler birbirine zarar veremez ve `/ac` ile konuşur. Lider onlara üssü açabilir: kapılar, sandıklar veya her şey. En çok 3 müttefik, iki klan da kabul etmeli.

```
/clan ally FOX                          # ittifak öner; diğer klan sizin etiketinizle aynısını yazar
/clan unally FOX                        # ittifakı boz
/ac Hi!                                 # klanına ve tüm müttefiklere mesaj
```

<a id="clan-war"></a>
### Savaşlar

<p align="center"><a href="images/gallery/1.5.3-clan-wars.png"><img src="images/gallery/1.5.3-clan-wars.png" alt="Savaşlar, ittifaklar, klan sıralaması ve şöhret salonu" width="800"></a><br><sub>Savaşlar, ittifaklar, klan sıralaması ve şöhret salonu</sub></p>

1. Anarşi haritasına gidip meydan okuyun: `/clan war FOX 20000`. 20 000 $ bahistir ve bu haritanın bankasında olmalıdır.
2. Diğer klanın `/clan war` içinde kabul veya ret için 24 saati var. Kabulden sonra iki bahis de dondurulur, kimse alamaz.
3. 24 saat hazırlık, sonra 3 gün savaş. Öldürülen düşman 1 puan, ama aynı kurban 10 dakikada bir sayılır. Yalnızca savaş kabul edildiğinde klanda olanlar sayılır.
4. Önce 50 puana ulaşan veya sonda önde olan, %5 vergi düşülerek iki bahsi alır. Beraberlikte para geri döner.

```
/clan war                               # süren savaşlar ve meydan okumalar
/clan war FOX 20000                     # FOX klanına meydan oku, bahis 20 000 $
/clan war surrender                     # teslim ol, iki bahsi de düşman alır
```

3 günden genç klana savaş açılamaz. Aynı klanla yeni savaş 3 gün sonra mümkün. Harita sıfırlanırsa bahisler geri döner.

<a id="clan-points"></a>
### Ele geçirme noktaları

Noktayı Anarşi'ye yönetici koyar. Bir klan 5 dakika çemberde durup onu alır. Nokta sizinken ve klandan biri çevrimiçiyken bankaya saatte 1 000 $ gelir. Çemberde iki klan varsa ele geçirme durur.

```
/clanadmin point create Center 6        # ortada durun; 6 blok olarak yarıçaptır
/clanadmin point list
/clanadmin point delete Center
```

İzin: `ibeconomy.clan.admin`. Bir klan 1 nokta tutar (`points.per-clan`).

<a id="clan-fame"></a>
### Klan şöhret salonu

Haritanın sezonu bitince (wipe) en zengin üç klan sonsuza dek buraya girer ve yeni bankasına para alır: 50 000, 25 000 ve 10 000 $.

```
/clan fame
/ibholo create clans-fame anarchy
/ibholo create clans-wins all
/ibholo create clan-wars anarchy
```

<p align="center"><a href="images/gallery/1.5.3-clan-holograms.png"><img src="images/gallery/1.5.3-clan-holograms.png" alt="Hologramlar clan-wars, clans-wins, clans-fame" width="800"></a><br><sub>Hologramlar <code>clan-wars</code>, <code>clans-wins</code>, <code>clans-fame</code></sub></p>

### Klan liderlerinin tabela ve heykelleri

**Tabela:** ilk satıra `[Clan]` yazın. Klanınızın etiketini, adını, seviyesini ve liderini gösterir.

**Heykeller:** `/ibstatue podium clans clans` üç heykel koyar: en iyi 3 klanın liderleri. Son `clans` yerine: `clans:money`, `clans:kills`, `clans:wins`.

<a id="clan-config"></a>
### `clans/clans.yml` içinde neler değiştirilebilir

| | | |
|---|---|---|
| `create.price` | `10000` | yeni klanın fiyatı (0 ücretsiz) |
| `rejoin-hours` | `24` | ayrılan oyuncunun başka klana girebilmesi için geçecek saat |
| `novice-days` | `3` | çaylağın üye olması için geçecek gün |
| `roles.<role>.withdraw-per-day` | `50000 / 5000 / 0 / 0` | bir rolün bankadan günlük çekebileceği tutar |
| `levels` | `6` | her seviyenin XP, üye yeri, depo gözü ve banka tavanı |
| `xp.daily-limit-per-player` | `100` | bir oyuncunun günde en fazla getirdiği XP |
| `bank.fee.max`, `bank.percent.max` | `100000, 10` | liderin koyabileceği en yüksek aidat ve yüzde |
| `friendly-fire.protect` | `true` | `true`: üyeler birbirine zarar veremez |
| `rubies.rename-price`, `icon-price`, `second-home-price` | `100, 50, 150` | yakut fiyatları: yeni ad, simge, ikinci ev |

`/ibe reload`

<a id="clan-help"></a>
### Bir şey çalışmıyorsa

| | |
|---|---|
| Depo "Yalnızca görüntüleme" | Yaratıcı moddasınız, rolünüz yalnızca bakabilir veya depo şu an başka üyede açık |
| Etiket TAB'da var, sohbette yok | `GroupFormat` altındaki her satıra ekleyin, yukarıya bakın |
| Sohbette `%ibeco_clan_tag_%` yazısı görünüyor | PlaceholderAPI kurulu değil |
| Akan etiket sohbette hareket etmiyor | Minecraft böyledir: gönderilen satır değişmez. TAB, menü ve hologramlarda akar |
| "Kendi özel alanınızda durun" | Bloğunuzun durduğu yerde durun. Klan evi yalnızca ışınlanma noktasıdır |

### Yöneticiler için

`/clanadmin` her klanla çalışır: kasa, depo ve günlüğe bakma, yeniden adlandırma, lider değiştirme, dondurma (hiçbir şey alınamaz), silme.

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

`clans/clans.yml` · `data/clans-data.yml`, `clans-vaults.yml`, `clans-log.yml`, `clans-bases.yml`, `clans-tasks.yml`, `clans-wars.yml`, `clans-points.yml`, `clans-fame.yml` — klan verileri; yalnızca `clans.yml` düzenlenir.

---

<a id="all-holograms"></a>
## 54. Tüm hologramlar ve komutları

Komutu kopyalayın, hologramın duracağı yere geçin ve gönderin. `ibeconomy.holo` gerekir. Oyunda: `/ibholo templates`.

**Harita nasıl seçilir.** Hepsi için tek örnek, öldürme sıralaması:

```
/ibholo create kills-top                # haritanın kendisindesiniz: o haritayı gösterir
/ibholo create kills-top anarchy        # hub'dasınız: sona harita adını ekleyin
/ibholo create kills-top all            # tüm sunucu birden, bu tür hologramların hepsi aşağıda
```

**[→ Tüm sunucunun hologramları (all)](#holo-all)**

`<...>` içindeki kelimeleri kendinizinkilerle değiştirin.

| Komut | Ne gösterir |
|---|---|
| `/ibholo create top` | en zenginler (tıkla — sıralama menüsü) |
| `/ibholo create week` | haftanın en çok kazananları |
| `/ibholo create day` | günün en çok kazananları |
| `/ibholo create tops` | tüm zamanlar, hafta ve gün sıralamaları arasında geçer |
| `/ibholo create mine <maden adı>` | bir maden: kalan maden, yenilenme sayacı |
| `/ibholo create goal <hedef kimliği>` | bir sunucu hedefi: ilerleme çubuğu, toplanan ve kalan |
| `/ibholo create lottery` | piyango ikramiyesi ve çekiliş sayacı (tıkla — bilet al) |
| `/ibholo create casino` | kumarhanenin en çok kazananları (tıkla — kumarhane menüsü) |
| `/ibholo create coinflip` | açık yazı tura bahisleri ve en büyüğü (tıkla — pano) |
| `/ibholo create jackpot` | bir haritanın jackpot kasası, oyuncuları ve sayacı (tıkla — katıl) |
| `/ibholo create crash` | güncel crash çarpanı ve son sonuçlar (tıkla — oyna) |
| `/ibholo create roulette` | rulet sayacı ve son renkler (tıkla — bahis) |
| `/ibholo create toprewards` | haftalık ve aylık sıralama ödülleri, ödemeye kalan süre |
| `/ibholo create halloffame` | bir haritanın son sezonunun ilk 3'ü |
| `/ibholo create clans-top` | seviyeye göre klanlar, tüm sunucu (tık — klan sıralaması) |
| `/ibholo create clans-money` | haritanın veya sunucunun (all) en zengin klanları |
| `/ibholo create clans-kills` | haritada veya sunucuda (all) öldürmeye göre klanlar |
| `/ibholo create clans-wins` | savaş zaferine göre klanlar, harita veya sunucu (all) |
| `/ibholo create clans-fame` | geçen sezonun en iyi üç klanı |
| `/ibholo create clan-wars` | süren klan savaşları, skor ve kalan süre |
| `/ibholo create arena-top` (1.6.0) | en iyi arena dövüşçüleri: gün, hafta, tüm zamanlar sayfaları |
| `/ibholo create arena-top-day` (1.6.0) | günün en iyi dövüşçüleri; `arena-top-week`, `arena-top-all` da var |
| `/ibholo create duels-top` (1.6.0) | en iyi düellocular: sayfalar; ayrıca `duels-top-day`, `duels-top-week`, `duels-top-all` |
| `/ibholo create arena-enter` (1.6.0) | arena girişi: kaç dövüşçü, tık — `/arena` |
| `/ibholo create map-events` (1.6.0) | haritanın bütün olayları ve sıradakinin zamanı |
| `/ibholo create airdrop` (1.6.0) | hava yardımı: nerede ve ne zaman |
| `/ibholo create secret-trader` (1.6.0) | gizli tüccar: burada ya da ne kadar sonra |
| `/ibholo create contest` (1.6.0) | yarışma: süre ve ilk üç |
| `/ibholo create boss` (1.6.0) | boss: can ve hasar |
| `/ibholo create courier` (1.6.0) | kurye: tık — paket al |
| `/ibholo create halloffame-server` | tüm sunucunun şöhret salonu: en çok 1., 2., 3. |
| `/ibholo create bounties` | en yüksek kafa ödülleri |
| `/ibholo create treasury` | sunucu hazinesindeki para |
| `/ibholo create economy` | harita ekonomisi: tüm para, en zengin, bugün kazanılan |
| `/ibholo create exchange` | döviz kurları |
| `/ibholo create realty` | satılık evler (tıkla — ev seç) |
| `/ibholo create event <tarih ve saat> <başlık>` | bir etkinliğe geri sayım |
| `/ibholo create info <başlık>` | kendi satırlarınızla bir bilgi panosu |
| `/ibholo create balance` | her haritadaki ve bankadaki paran — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create daily` | günlük ödül serin (tıkla — al) — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create welcome` | oyuncunun adı ve parasıyla bir karşılama — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create shop` | bağış mağazası (haritayla — o haritanın mağazası) |
| `/ibholo create shop-vip` | shops/shop.yml VIP mağazası (tıkla — shop:vip) |
| `/ibholo create shop-legend` | shops/shop.yml Legend mağazası (tıkla — shop:legend) |
| `/ibholo create shop-mixed` | shops/shop.yml herkes için mağaza, bazı ürünler rütbelere özel (tıkla — shop:mixed) |
| `/ibholo create shop-battle` (1.6.0) | savaş eşyaları: fiyatlar ve tarifler (tıklama — shop:battle) |
| `/ibholo create auction` | açık artırma (haritayla — o haritanınki, hub'da bile; tık — /ah) — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create quests` | oyuncunun haritasının veya verilen haritanın görevleri (tık — /quests) — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create pass` | oyuncunun haritasının veya verilen haritanın sezon kartı (tık — /pass) — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create quests-top` | haritanın bu ay görevlerde en iyi oyuncuları (haritayla — o harita; tık — görevleri) |
| `/ibholo create auction-top` | haritanın bu ay açık artırmadaki en iyi satıcıları (haritayla — o harita; tık — açık artırması) |
| `/ibholo create eco-event` | süren ya da sıradaki ekonomi etkinliği (tık — etkinlik listesi) |
| `/ibholo create kills-top` | haritanın öldürme sıralaması: tümü, hafta, gün (hub'da harita yazın) |
| `/ibholo create kills-top-day` (1.5.7) | haritanın öldürme sıralaması, yalnızca bugün, değişmez |
| `/ibholo create kills-top-week` (1.5.7) | haritanın öldürme sıralaması, yalnızca bu hafta, değişmez |
| `/ibholo create kills-top-all` (1.5.7) | haritanın öldürme sıralaması, yalnızca tüm zamanlar, değişmez |
| `/ibholo create online-top` | haritanın süre sıralaması: tümü, hafta, gün (hub'da harita yazın) |
| `/ibholo create sawmill` (1.5.6) | hızarhane: herkes kendi seviyesini, kestiği ağacı ve kazancını görür |
| `/ibholo create mine-level dig` (1.5.6) | oyuncunun seviyesiyle maden (`dig` — madenin adı) |
| `/ibholo create rtp` (1.5.6) | RTP alanı için tabela: çukur, portal |
| `/ibholo create online-top-day` (1.5.6) | haritanın süre sıralaması, yalnızca bugün, değişmez |
| `/ibholo create online-top-week` (1.5.6) | haritanın süre sıralaması, yalnızca bu hafta, değişmez |
| `/ibholo create online-top-all` (1.5.6) | haritanın süre sıralaması, yalnızca tüm zamanlar, değişmez |
| `/ibholo create awards` | ödül panosu: gün, hafta, wipe sonu (tıklanmaz) |
| `/ibholo create dmarket` | bağış pazarı: ilan sayısı (tık — /dmarket) |
| `/ibholo create market` | oklarla borsa fiyatları; hub'da harita belirt (tıkla — /market) — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create orders` | haritanın en değerli alım siparişleri; hub'da harita belirt (tıkla — /orders) — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create contracts` | haritanın sunucu sözleşmeleri: ne teslim edilecek, ne kadarı bitti (tık — /contracts) — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create achievements` | haritada en çok başarımı olanlar (tık — /achievements) — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create liveauction` | canlı müzayede: eşya, teklif ve kalan süre (tık — teklif ver) — *kişisel: herkes kendi sayılarını görür* |
| `/ibholo create custom` | kendi hologramın: /ibholo text <ad> title\|add, istediğin renkler ve animasyonlar |
| `/ibholo create world-survival` | Hayatta Kalma portalının üstündeki tabela (yeşil) |
| `/ibholo create world-anarchy` | Anarşi portalının üstündeki tabela (kırmızı) |
| `/ibholo create world-hub` | hub tabelası: karşılama, haritalara göre çevrimiçi (kişisel) |

`shop-<ad>` şablonları `shops/shop.yml` içindeki her adlı mağaza için kendiliğinden oluşur.

<a id="holo-all"></a>
### Tüm sunucunun hologramları (all)

Harita adı yerine `all` yazın, hologram tüm haritaları birleştirir. Bunu yapabilen hologramların hepsi:

**Para**

```
/ibholo create top all                  # en zenginler: tüm haritalardaki paranın toplamı
/ibholo create week all                 # bu hafta en çok kazananlar
/ibholo create day all                  # bugün en çok kazananlar
/ibholo create tops all                 # sayfa çevirir: tüm zamanlar, hafta, gün
/ibholo create top rubies               # yakutlar zaten tüm sunucuda ortaktır, all gerekmez
```

**Öldürme ve oyun süresi**

```
/ibholo create kills-top all            # öldürme: tüm zamanlar, hafta, gün
/ibholo create online-top all           # oyun süresi: tüm zamanlar, hafta, gün
/ibholo create online-top-week anarchy  # tek dönemin süresi: bugün, hafta, tüm zamanlar (online-top-day, online-top-week, online-top-all)
```

**Şöhret salonu**

```
/ibholo create halloffame all           # tüm sezonlarda en çok 1., 2. ve 3. olanlar
```

**Klanlar**

```
/ibholo create clans-top                # seviyeye göre klanlar, her zaman tüm sunucu, all gerekmez
/ibholo create clans-money all          # en zengin klanlar
/ibholo create clans-kills all          # öldürmeye göre klanlar
/ibholo create clans-wins all           # savaş galibiyetine göre klanlar
/ibholo create clans-fame all           # hangi haritada olursa olsun son biten sezonun en iyi klanları
/ibholo create clan-wars all            # tüm haritalarda süren savaşlar
```

Diğer hologramlar (hazine, piyango, maden, görevler, açık artırma, borsa) tek bir haritaya aittir: onlara `all` değil, harita adını yazın.

### Düğmeler

Düğme bir menü açar. Sona harita eklenebilir, örneğin `/ibholo create button auction:anarchy`.

| Komut | Ne açar |
|---|---|
| `/ibholo create button bank` | Banka |
| `/ibholo create button top` | En iyi oyuncular |
| `/ibholo create button history` | Geçmiş |
| `/ibholo create button shop` | Bağış mağazası |
| `/ibholo create button pay` | Para gönder |
| `/ibholo create button daily` | Günlük ödül |
| `/ibholo create button lottery` | Piyango |
| `/ibholo create button goals` | Sunucu hedefleri |
| `/ibholo create button realty` | Emlak |
| `/ibholo create button privat-shop` | Koruma blokları |
| `/ibholo create button exchange` | Döviz |
| `/ibholo create button toprewards` | Sıralama ödülleri |
| `/ibholo create button bounty` | Kafa ödülleri |
| `/ibholo create button sell` | Hepsini sat |
| `/ibholo create button halloffame` | Şöhret salonu |
| `/ibholo create button mapmoney` | Haritalar arası para |
| `/ibholo create button account` | Ortak hesaplar |
| `/ibholo create button insurance` | Sigorta |
| `/ibholo create button referral` | Arkadaş davet et |
| `/ibholo create button auction` | Açık artırma |
| `/ibholo create button mail` | Posta |
| `/ibholo create button quests` | Görevler |
| `/ibholo create button pass` | Sezon kartı |
| `/ibholo create button events` | Ekonomi etkinlikleri |
| `/ibholo create button menu` | Ana menü |
| `/ibholo create button deposits` | Vadeli mevduat |
| `/ibholo create button boosters` | Güçlendiriciler |
| `/ibholo create button jobs` | Meslekler |
| `/ibholo create button orders` | Siparişler |
| `/ibholo create button market` | Borsa |
| `/ibholo create button dmarket` | Bağış pazarı |
| `/ibholo create button findshop` | Dükkân arama |
| `/ibholo create button myshops` | Dükkânlarım |
| `/ibholo create button vote` | Oylar |
| `/ibholo create button sellchest` | Satış sandığı |
| `/ibholo create button achievements` | Başarımlar |
| `/ibholo create button collections` | Koleksiyonlar |
| `/ibholo create button contracts` | Kontratlar |
| `/ibholo create button liveauction` | Canlı müzayede |
| `/ibholo create button mystats` | İstatistiklerim |
| `/ibholo create button topkills` | En çok öldürenler |
| `/ibholo create button toponline` | En çok oynayanlar |
| `/ibholo create button clan` | Klan |
| `/ibholo create button clantop` | Klan sıralaması |
| `/ibholo create button case:<id>` · `casino:crash` · `trader:<id>` · `open:<menu>` · `command:<...>` | kasa, kumarhane oyunu, NPC mağazası, kendi menünüz, herhangi bir komut |

### Taşı, değiştir, sil

```
/ibholo list                            # tüm hologramların adları
/ibholo menu                            # aynı liste pencerede: ışınlanma, taşıma, silme
/ibholo move kills-top-1                # bulunduğunuz yere taşı
/ibholo delete kills-top-1              # sil
/ibholo text kills-top-1 title &6TOP    # kendi başlığınız
/ibholo set kills-top-1 map anarchy     # haritayı değiştir
/ibholo text kills-top-1 clear          # şablon görünümüne dön
```

---

<a id="command-examples"></a>
## 55. Örnekleriyle tüm komutlar

Komutu kopyalayın, adı ve sayıları değiştirin. Yönetici komutları OP veya sonraki bölümdeki izni ister.

<a id="player-commands"></a>
### Oyuncu komutları

**Kimseye bir şey vermek gerekmez:** bu komutların hepsi her oyuncuda hemen çalışır. Özellik `config.yml` içinde kapalıysa komutu da yoktur.

**Para**

```
/balance                      # ne kadar paranız var
/balance Steve                # başka bir oyuncunun parası
/pay Steve 100                # 100 gönder
/pay Steve 10 rubies          # başka para birimi gönder
/pay                          # menüden oyuncu seç
/payrequest Steve 500         # bir oyuncudan para iste
/paytoggle                    # size gelen transferleri kapat veya aç
/history                      # paranız nereden geldi, nereye gitti
/mystats week                 # bir haftalık gelir ve gider
/baltop anarchy               # bir haritanın en zenginleri
/withdraw 1000                # parayı kağıt banknota çevir
/coins withdraw 100           # parayı madeni paraya çevir
/exchange rubies dollars 10   # para birimi değiştir
/mapmoney anarchy 500         # parayı başka haritaya taşı
/moveitems                    # anarşiler arasında eşya taşıma
/arena                        # arenalar penceresi; /arena pvp-1 — doğrudan buna
/arena leave                  # arenadan çık
/arena top week               # arena dövüşçüleri sıralaması
/duel Steve 5000              # düellolar: pencere ya da doğrudan meydan okuma
/duel accept                  # meydan okumayı kabul et, reddet
/pvp                          # /arena ile aynı: arenalar penceresi; /pvp pvp-1 — doğrudan buna, /pvp leave — çıkış
/pvpmode                      # savaşta mısınız, yeni oyuncu koruması
/mapevents                    # harita olayları: şimdi ne var, sıradaki ne zaman
/mapevents start boss all     # olayı başlat ya da durdur
/contest                      # süren yarışma ve puanınız
/courier                      # paket al
```

**Banka ve krediler**

```
/bank                         # bankayı aç
/bank deposit 5000            # para yatır, faiz işler
/bank withdraw all            # hepsini çek
/bank upgrade                 # sonraki banka seviyesi
/loan take 1000               # kredi al
/loan repay all               # krediyi geri öde
/termdeposit open week 5000   # daha yüksek faizle 7 günlük mevduat
/insurance buy 7              # paranızı 7 gün sigortala
/lend Steve 1000 10 7         # 1000 parayı %10 ile 7 gün borç ver
/account create home          # home adlı ortak hesap
/account deposit home 500     # hesaba 500 yatır
```

**Ticaret ve dükkânlar**

```
/trade Steve                   # eşya ve paranın güvenli takası
/sell hand                     # elinizdekini sat
/sell all                      # satılabilen her şeyi sat
/worth diamond                 # bir eşyanın fiyatı
/ah                            # açık artırmayı aç
/ah sell 500                   # elinizdeki eşyayı 500'e koy
/ah bid 100                    # 100'den başlayan artırma
/ah search diamond             # ilan ara
/ibmail                          # eşyaları ve alışverişleri al
/ibmail send Steve Hi!           # elinizdeki eşyayı gönder
/orders create diamond 64 60   # tanesi 60'tan 64 elmas al
/market buy diamond 10         # borsadan al
/dmarket sell 50               # elinizdeki eşyayı 50 yakuta koy
/findshop diamond              # oyuncular elması nerede satıyor
/myshops                       # dükkânlarınız ve stokları
/donateshop                    # bağış mağazası
/sellchest buy                 # içindekini satan sandık
/sellwand buy                  # sandığın içindekini satan asa
```

**Ödüller ve görevler**

```
/daily                    # günlük ödül
/quests                   # günlük ve haftalık görevler
/pass                     # sezon bileti
/achievements             # başarımlar ve unvanlar
/collections              # eşya setleri teslim et
/contracts                # tüm sunucu için görevler
/jobs join miner          # madenci ol
/booster                  # kazanç güçlendiricileri
/ibkit starter            # kit al
/ibcase keys              # kasa anahtarlarınız
/vote                     # sunucuya oy ver
/referral Steve           # sizi kimin davet ettiğini söyle
/promo CODE               # promosyon kodu gir
/goal give fountain 100   # sunucu hedefine katkı yap
/events                   # hangi etkinlikler sürüyor
/toprewards               # en çok kazananlara ödüller
```

**Oyunlar**

```
/casino                  # tüm oyunlar tek menüde
/coinflip 100 heads      # turaya 100 bahis
/coinflip Steve 100      # bir oyuncuya meydan oku
/jackpot 500             # ortak havuza katıl
/rps Steve 100           # taş, kâğıt, makas
/crash 100 2             # 100 yatır, x2'de çek
/roulette red 100        # kırmızıya 100
/mines 100 5             # 5 mayınlı alan
/tower 100 easy          # kuleye tırman
/blackjack 100           # dağıtıcıya karşı kart oyunu
/lottery buy 5           # 5 piyango bileti
/bid 1000                # canlı açık artırmada teklif
/bounty set Steve 1000   # bir oyuncunun başına ödül
```

**Kendi araziniz**

```
/privat               # araziniz menüde
/privat add Steve     # arkadaşınızı içeri al
/privat shield 2      # 2 saatlik patlama kalkanı
/privat clan chests   # sandıkları klanınıza aç
/phome 1              # 1 numaralı araziye ışınlan
/realty               # satılık ve kiralık evler
```

**Sıralamalar ve menüler**

```
/ibmenu                  # tüm özellikler tek menüde
/topkills week           # bu hafta en çok öldüren
/toponline day anarchy   # bugün Anarchy'de en çok oynayan
/halloffame all          # tüm sezonların en iyileri
/cmdprices               # hangi komutlar ücretli
/subscriptions           # düzenli ödemeleriniz
```

**Klan**

```
/clan create Wolves WOLF    # klan kur: ad ve etiket
/clan invite Steve          # oyuncu davet et
/clan join Wolves           # bir klana katıl
/clan role Steve officer    # rol değiştir
/clan bank deposit 1000     # klan kasasına para koy
/clan chest                 # ortak depo
/clan sethome               # klan evini buraya kur
/clan home                  # klan evine git
/clan tag                   # etiketin görünümü
/clan base                  # klan üssü
/clan tasks                 # haftanın görevleri
/clan boost                 # bir saat boyunca herkese daha çok para
/clan salary officer 5000   # subaylara haftalık maaş
/clan bonus 500             # şimdi her üyeye 500
/clan ally FOX              # ittifak öner
/clan war FOX 20000         # bahisli savaş
/clan top wins all          # savaş galibiyetine göre klanlar
/clan fame                  # klan şöhret salonu
/cc Hi!                     # klana mesaj
/ac Hi!                     # klana ve müttefiklere mesaj
/clan leave                 # klandan ayrıl
/clan info WOLF             # herhangi bir klan hakkında
/clan shop                  # klan mağazası
/clan help                  # bütün klan komutları
/clanbank info              # klan kasasındaki para
/helpers miner              # doğrudan madenci yardımcı
/buyer farm                 # alıcının çiftlik bölümü
/sellchest info             # satış sandığı ne yapar, fiyatı
/sellwand info              # satış çubuğu ne yapar, fiyatı
```

<a id="admin-commands"></a>
### Yönetici komutları

**İlk kurulum**

```
/ibe setup               # fareyle kurulum, yedi soru
/ibe editor              # fiyatlar, dükkânlar ve anahtarlar tek menüde
/ibe language en         # eklenti dili; auto: her oyuncuya kendi dili
/ibe reload              # dosyalardaki değişiklikleri uygula
/ibe doctor              # ayarlardaki hataları bul
/ibe info                # sürüm, veritabanı, durum
/ibe backup              # bakiyelerin kopyasını al
/ibe backups             # kopyaların listesi
/ibe update              # yeni sürümü denetle
/ibe network             # ağdaki hangi sunucular çalışıyor
/ibe import essentials   # başka eklentiden bakiyeleri taşı
/ibe confirm             # sıfırlama, aktarma veya geri yüklemeyi onayla
```

**Oyuncuların parası**

```
/ibe players                             # oyuncular ve bakiyeler fareyle
/eco give Steve 1000                    # para ver
/eco give Steve 50 rubies               # başka para birimi ver
/eco give Steve 1000 dollars anarchy    # belirli bir haritada para ver
/eco take Steve 500                     # para al
/eco set Steve 0                        # kesin bakiye belirle
/eco reset Steve                        # başlangıç bakiyesine dön
/eco history Steve                      # bir oyuncunun tüm işlemleri
/eco undo 125                           # 125 numaralı işlemi geri al
/eco stats 7                            # 7 günlük ekonomi
/ibe freeze Steve                       # şüphelinin parasını dondur
/ibe unfreeze Steve                     # dondurmayı kaldır
/ibe hide Steve                         # oyuncuyu sıralamalardan gizle
/ibe startbalance dollars anarchy 500   # haritada yeni oyuncuların başlangıç parası
/ibe reset dollars anarchy 0            # haritanın parasını sıfırla
/treasury                               # sunucu hazinesi
/treasury give Steve 1000               # hazineden öde
/dupecheck Steve                        # oyuncunun değerli eşyalarını say
ibtopup Steve 100 order-1               # siteden veya konsoldan yükleme
```

**Dünyaya yerleştir**

```
/ibholo create top                 # en zenginlerin hologramı
/ibholo templates                  # tüm hologram türleri
/ibholo delete top-1               # hologramı kaldır
/ibtrader presets                  # hazır tüccarlar
/ibtrader create ore ore-buyer     # cevher alan tüccar
/ibtrader holo all height 0.5      # tüm tüccarların yazılarını yükselt
/ibcase create box1 common         # baktığınız bloğa kasa
/ibcase givekey Steve common 3     # 3 anahtar ver
/ibstatue podium                   # en zengin üç oyuncunun heykelleri
/slots create slot1                # baktığınız bloğa slot makinesi
/ibmine wand                       # Eklentinin altın baltası
/ibmine create iron                # işaretli alanda maden
/ibmine interval iron 30           # her 30 dakikada yenile
/realty add house1 sale 50000      # bölgeyi satışa çıkar
/clanadmin point create Center 6   # ele geçirme noktası, yarıçap 6
```

**Etkinlikler ve hediyeler**

```
/ibe open Steve bank           # bir oyuncuya menü aç
/ibkits give Steve starter     # kit ver
/booster give Steve x2 60      # 60 dakikalık x2 güçlendirici
/goal create fountain 100000   # bağış toplamayı başlat
/contracts start random        # rastgele kontrat başlat
/bid start random              # canlı açık artırmayı başlat
/lottery draw                  # piyangoyu şimdi çek
/toprewards payout week        # haftalık ödülleri şimdi öde
/pass addxp Steve 100          # sezon bileti deneyimi
/achievements reset Steve      # oyuncunun başarımlarını baştan başlat
/sellchest give Steve          # satış sandığı ver
/sellwand give Steve 0         # sınırsız asa
/vote test Steve               # oy ödülünü dene
/autobalance                   # otomatik denge raporu
```

**Sunucuda düzen**

```
/privat list Steve            # bir oyuncunun arazileri
/privat delete                # içinde durduğunuz araziyi sil
/privat cleanup 180           # 180 gündür gelmeyenlerin arazileri
/realty free house1           # sahibini çıkar
/ah admin list Steve          # bir oyuncunun ilanları
/ah admin remove 15           # 15 numaralı ilanı kaldır
/loan forgive Steve           # krediyi sil
/clanadmin info WOLF          # bir klan hakkında her şey
/clanadmin freeze WOLF        # klan kasasını dondur
/clanadmin base WOLF remove   # klan üssünü kaldır
/clanadmin spy                # klan sohbetlerini oku
/ibmenus list                 # kendi menüleriniz
/rubies help                  # bu para biriminin komutları
/rubies history Steve         # oyuncunun bu para birimindeki işlemleri
/rubies reset Steve           # yeniden başlangıç bakiyesi
```

<a id="every-command"></a>
### Bütün komutlar: diğer adları ve ardından yazılabilecekler

Eklentinin bütün komutları. Diğer adlar da aynı işi yapar. `rubies`, herhangi bir para biriminizin komutudur. Adlar ayarlardan değişir, bkz. [kendi komut adlarınız](CONFIG.tr.md#command-names). `give`, `reset`, `start` ve benzerleri yöneticiler içindir, oyuncular önerilerde görmez.

| Komut | Diğer adlar | Alt komutlar | İzin |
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
## 56. Tüm izinler: kimde ne var

Sıradan oyuncularda gereken her şey zaten var. İzinler daha fazlasını vermek veya bir komutu almak içindir. LuckPerms ile:

```
/lp group vip permission set ibeconomy.daily.vip true             # bir rütbeye izin ver
/lp group default permission set ibeconomy.casino false           # komutu herkesten al
/lp user Steve permission set ibeconomy.holo true                 # tek bir oyuncuya izin ver
```

**Baştan herkeste var, vermek gerekmez**

| İzin | Komut |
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
| `ibeconomy.trader.use` | NPC tüccarlarla ticaret |
| `ibeconomy.case.use` | Kasa açmak |
| `ibeconomy.sign.use` | Mağaza tabelalarını kullanma |
| `ibeconomy.sign.create.trade` | Kendi `[Trade]` tabelasını oluşturma |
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
| `ibeconomy.moveitems.unlimited` | günlük sınır yok, kimsede yok |
| `ibeconomy.arena` | arenalar: giriş, çıkış, sıralama |
| `ibeconomy.arena.bypass` | kapalı arenaya girişsiz girmek |
| `ibeconomy.duel` | bahisli düellolar |
| `ibeconomy.pvp` | `/pvpmode`: savaş ve yeni oyuncu koruması |
| `ibeconomy.pvp.toggle` | `/pvpmode on` ve `/pvpmode off`, `toggle.enabled` da gerekir |
| `ibeconomy.combat.bypass` | komutlar savaşta da çalışır |
| `ibeconomy.mapevents` | olaylar penceresi |
| `ibeconomy.mapevents.admin` | `/mapevents start`, `stop` ve `tp`, sohbetteki ışınlanma düğmesi |
| `ibeconomy.contest` | yarışma penceresi |
| `ibeconomy.courier` | paket almak |
| `ibeconomy.battleitems` | savaş eşyalarını üretmek, görmek ve kullanmak |
| `ibeconomy.battleitems.admin` | savaş eşyası vermek |
| `ibeconomy.trap` | tuzağı üretmek, görmek ve kullanmak |
| `ibeconomy.trap.admin` | tuzak vermek |
| `ibeconomy.pass` | `/pass` |
| `ibeconomy.jobs` | `/jobs` |
| `ibeconomy.kit` | `/ibkit` |
| `ibeconomy.booster` | `/booster` |
| `ibeconomy.events` | `/events` |

**OP'de var. Moderatöre vermek için yukarıdaki komutları kullanın**

| İzin | Komut |
|---|---|
| `ibeconomy.bypass.playtime` | `pay.min-playtime-minutes` dolmadan para gönderebilir |
| `ibeconomy.pay.all` | `/pay * <amount>` |
| `ibeconomy.eco` | `/eco give\|take\|set\|reset` |
| `ibeconomy.eco.history` | `/eco history <player>` |
| `ibeconomy.eco.audit` | `/eco audit` (1.6.2) |
| `ibeconomy.protection.alerts` | Koruma uyarılarını al |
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
| `ibeconomy.update.notify` | Girişte yeni IB Economy sürümü bildirimi |
| `ibeconomy.sign.create.buy` | `[Buy]` |
| `ibeconomy.sign.create.sell` | `[Sell]` |
| `ibeconomy.sign.create.sellall` | `[SellAll]` tabelaları oluştur (her şeyi tek tıkla sat) |
| `ibeconomy.sign.admin` | Başkalarının mağaza sandıklarını ve tabelalarını açma ve kırma |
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
| `ibeconomy.orders.admin` | Başkalarının siparişlerini kapat |
| `ibeconomy.findshop.teleport` | `/findshop` ile dükkâna ışınlan |
| `ibeconomy.sellchest.admin` | Her satış sandığını ver, aç ve kır |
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
| `ibeconomy.quickedit` | Hologram, köylü, heykel ya da kasaya Shift+sağ tık kartını açar (1.5.6) |
| `ibeconomy.sellwand.use` | `/sellwand` |

**Kimsede yok. Rütbelere siz verin**

| İzin | Ne sağlar |
|---|---|
| `ibeconomy.protection.bypass` | Asla otomatik dondurulmaz |
| `ibeconomy.bypass.tax` | Transfer vergisi yok |
| `ibeconomy.bypass.cooldown` | Transferler arası bekleme yok |
| `ibeconomy.top.exempt` | Sıralamada asla görünmez |
| `ibeconomy.tax.exempt` | Servet vergisi yok |
| `ibeconomy.deathloss.exempt` | Ölünce para kaybı yok |
| `ibeconomy.bounty.exempt` | Başına ödül konulamaz |
| `ibeconomy.bypass.paylimit` | Günlük transfer sınırı yok |
| `ibeconomy.daily.vip` · `ibeconomy.daily.premium` | Günlük ödül çarpanları (`daily.multipliers`, istenen yetki eklenebilir) |
| `ibeconomy.trader.remote` | 1.4.8: tüccarları NPC'ye gitmeden menü düğmeleriyle açmak (`…remote.<dükkan>` — tek dükkan) · 1.5.4: `traders.remote-permission: ""` |
| `ibeconomy.casino.unlimited` | Kumarhanede günlük oyun sınırı yok |
| `ibeconomy.jobs.vip` | Aynı anda daha çok meslek |
| `ibeconomy.dupewatch.bypass` | Kopya denetimi kontrol etmez |
| `ibeconomy.topup` | Oyuncudan `ibtopup` (yalnızca `donations.console-only: false` ile); konsolun buna hiç ihtiyacı yoktur |
| `ibeconomy.privat.unlimited` · `ibeconomy.privat.limit.<n>` | daha fazla koruma: `privat.limit.5` — harita başına 5 |
| `playtime-rewards.rewards.<ad>.permission` içindeki herhangi bir izin (örnek `ibeconomy.reward.vip`) | O oyun süresi ödülü (`mode: best` ile en büyüğü geçerli) |
| `ibeconomy.earn.vip` | Mob ve cevher parasına bonus (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | Yan hesap korumasıyla kontrol edilmez |
| `ibeconomy.realty.unlimited` | Bölge sınırı yok |
| `ibeconomy.referral.late` | `claim-within-minutes` sonrasında `/referral` |
| `ibeconomy.commandcost.bypass` · `ibeconomy.commandcost.free.<command>` | Tüm komutlar ücretsiz · tek komut ücretsiz |

---

<a id="where-placeholders"></a>
## 57. Yer tutucular ve etiketler: nereye yazılır

Yer tutucu, `%ibeco_balance_short%` gibi bir sözcüktür. Oyun onun yerine bir sayı veya metin gösterir. PlaceholderAPI kurulu olmalıdır; eklenti kendi yer tutucularını kendisi ekler.

| Nerede görünür | Nereye yazılır | Sonra |
|---|---|---|
| TAB'da ve baş üstünde ad | `plugins/TAB/groups.yml`: `tabprefix`, `tagprefix`, `tabsuffix`, `tagsuffix` | `/tab reload` |
| sağdaki tablo | `plugins/TAB/config.yml`: `scoreboard` | `/tab reload` |
| oyuncu listesinin üstündeki ve altındaki metin | `plugins/TAB/config.yml`: `header-footer` | `/tab reload` |
| CMI ile sohbet | `plugins/CMI/Settings/Chat.yml`: `GeneralFormat`, `GroupFormat` | `/cmi reload` |
| kendi hologramınız | `/ibholo create info1 custom`<br>`/ibholo text info1 add &7Online: &a%ibeco_online%` | — |
| kendi menünüz | `plugins/IBEconomy/menus/*.yml`: `title`, `name`, `lore` | `/ibmenus reload` |

**Oyunda denetim:** komut, oyuncunun ne göreceğini gösterir. Yer tutucunun kendisi görünüyorsa içinde hata vardır, PlaceholderAPI yoktur veya özellik `config.yml` içinde kapalıdır.

```
/papi parse me %ibeco_balance_short%
```

Tam hâlleri ve örnekleriyle tüm yer tutucular [listede](#all-placeholders).

<a id="name-tags"></a>
### Ad için

| | | |
|---|---|---|
| `%ibeco_clan_tag_%` | [WOLF] | kendi renkleriyle klan etiketi, ardından boşluk |
| `%ibeco_clan_tag%` | [WOLF] | aynısı, boşluksuz |
| `%ibeco_clan_tag_plain%` | WOLF | renksiz etiket |
| `%ibeco_title%` |  | oyuncunun seçtiği başarım unvanı |

Kodlarıyla 29 klan etiketi stilinin hepsi [burada](#clan-tags), TAB ve sohbet için adım adım [burada](#clan-tab-chat).

**Örnek.** TAB'da rütbe, klan, ad ve unvan:

```yaml
_DEFAULT_:
  tabprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tagprefix: "%luckperms-prefix%%ibeco_clan_tag_%"
  tabsuffix: " %ibeco_title%"
```

<a id="hologram-tags"></a>
### Hologram etiketleri

Yalnızca hologramların içinde çalışır: `/ibholo text` ve `holograms/holograms-templates.yml`.

| | |
|---|---|
| `{line}` | ayırıcı çizgi |
| `{map}` | hologramın haritası |
| `{player}` | oyuncunun adı, kişisel hologramlar için |
| `{online}` | kaç oyuncu çevrimiçi |
| `{balances}` | oyuncunun her haritadaki parası, kişisel hologramlar için |
| `{rows:top}` · `{rows:week}` · `{rows:day}` | en zenginler; haftada ve günde en çok kazananlar |
| `{clans:level:10}` · `{clans:money:10}` · `{clans:kills:10}` · `{clans:wins:10}` | en iyi on klan |
| `{clans:fame:3}` · `{clanwars:5}` | klan şöhret salonu; süren savaşlar |
| `{stats:kills-week:10}` · `{stats:online-day:10}` | öldürme ve oyun süresi sıralaması |
| `{bounties:5}` · `{orders:5}` · `{market:5}` | en yüksek ödüller, en iyi siparişler, borsa fiyatları |
| `{treasury}` · `{total}` · `{richest}` · `{earned-today}` | hazine, tüm para, en zengin oyuncu, bugün kazanılan |
| `{prizes:week}` · `{rates}` | haftanın ödülleri; döviz kurları |
| `{countdown}` | etkinliğe kalan süre |
| `{bar:40}` · `{bar:3/10}` | ilerleme çubuğu |
| `{if:%ibeco_daily_ready%?Yes\|No}` | bir metin veya diğeri |
| `{t:ht-top-title}` | dil dosyasındaki metin |
| `{anim:shimmer,#FFD36E,#FFFFFF,bold:TEXT}` | metnin üzerinden parıltı geçer |
| `{anim:gradient,#34D399,#60A5FA:TEXT}` | akan iki renk |
| `{anim:wave,#C084FC,#F0ABFC:TEXT}` | dalga |
| `{anim:rainbow:TEXT}` | gökkuşağı |
| `{anim:pulse,#8B0000,#FF3B3B:TEXT}` | nabız |
| `{anim:blink,&a:TEXT}` | yanıp sönme |
| `{anim:type:TEXT}` | daktilo |
| `{anim:scroll:TEXT}` | kayan yazı |
| `&a` · `&l` · `&#FF8800` | renk, kalın, koduyla herhangi bir renk |

```
/ibholo create sign1 custom
/ibholo text sign1 title {anim:shimmer,#FFD36E,#FFFFFF,bold:SURVIVAL}
/ibholo text sign1 add {line}\n&7Online: &a%ibeco_online_survival%
```

<a id="command-words"></a>
### Ödül ve ürünlerdeki komutlar: hangi sözcükler kullanılabilir

Ödüller, ürünler, görevler, kitler, oylar ve promosyon kodları **konsol komutu** çalıştırabilir. `/` olmadan yazın (onunla da çalışır). `%…%` içindeki sözcükler gerçek değerlerle değişir:

| Sözcük | Neye dönüşür | Nerede çalışır |
|---|---|---|
| `%player%` | oyuncunun adı | her yerde |
| `%uuid%` | UUID’si | her yerde |
| `%ibeco_balance%` ve diğerleri | eklentinin ya da PlaceholderAPI’nin herhangi bir [yer tutucusu](#all-placeholders) (1.6.0) | her yerde, oyuncu çevrimiçiyken |
| `%map%` | ödülün haritası | boss, yarışmalar, arenalar, başarımlar, koleksiyonlar, sözleşmeler, canlı müzayede, onur salonu |
| `%place%` | sıra | sıralama ödülleri |
| `%level%` · `%job%` | seviye ve meslek | meslek seviyesi komutları |
| `%streak%` | üst üste gün | `/daily` |
| `%inviter%` | oyuncuyu davet eden | davetler |
| `%amount%` | ödenen tutar | düzenli ödemeler |
| `%time%` | ne kadar süre | kasadan çıkan rütbe |
| `%goal%` | hedefin adı | sunucu hedefleri |

**Hazır komutlar**

```
lp user %player% parent addtemp vip 3d  # 3 günlük VIP (LuckPerms)
lp user %player% parent add vip         # kalıcı VIP (LuckPerms)
ibcase givekey %player% donate 1        # kasa anahtarı
ibkits give %player% starter            # kit
rubies give %player% 50                 # 50 yakut
eco give %player% 1000                  # 1000 dolar
ibtool give %player% drill              # 3×3 alet
stickers give %player% heroes           # çıkartma paketi
say %player% bossu yendi! Bakiye: %ibeco_balance_formatted%  # herkese yazmak, yer tutucuyla
```

> [!WARNING]
> Konsol komutlarına, metnini oyuncunun kendisinin yazdığı yer tutucuları (kendi ön eki, başka eklentiden takma ad) koymayın: oyuncu komuta fazladan bir şey ekleyebilir.

---

<!-- 1.5.4 -->
<a id="v154"></a>
## 58. 1.5.4 yenilikleri: mağazalar, ayrıcalıklar, kereste, alıcı, depo

Buradaki her özelliğin kendi dosyası var, `config.yml` kısa kalır. Her dosyada `enabled: false` özelliği kapatır. Değişiklikten sonra `/ibe reload` yaz. Dosyalar 1.5.4 ilk açıldığında oluşur; önceki değişikliklerine dokunulmaz.

| Nedir | Nasıl açılır | `plugins/IBEconomy/` içindeki dosya |
|---|---|---|
| [Kategorili mağaza](#server-shop) | `/shop` | `shops/server-shops.yml` |
| [3×3 aletler](#big-tools) | `/ibtool give` | `game/big-tools.yml` |
| [Harita menüleri](#map-menus) | `/anarchymenu` · `/survivalmenu` | `menus/anarchy.yml` · `menus/survival.yml` |
| [Ayrıcalıklar](#ranks) | `/ranks` | `game/ranks.yml` |
| [Kit penceresi](#kits-window) | `/ibkit` | `game/kits.yml` |
| [Çıkartmalar](#stickers) | `/stickers` | `game/stickers.yml` |
| [Maden ve kereste](#sawmill) | `/ibmine` | `game/zones.yml` |
| [Alıcı](#buyer) | `/buyer` | `shops/buyer.yml` |
| [Kişisel depo](#personal-storage) | `/storage` | `shops/storage.yml` |
| [Demirci](#smith) | `/smith` | `shops/smith.yml` |
| [İçecekler](#drinks) | `/drinks` | `shops/drinks.yml` |
| [Ücretli duyurular](#announce) | `/announce` | `shops/announce.yml` |
| [Sıralama penceresi](#tops-window) | `/tops` | `game/tops.yml` |
| [Kazanç ekranı](#win-screen) | — | `game/win-screen.yml` |
| [Görev köylüleri](#quest-npcs) | `/helpers` | `game/quest-npcs.yml` |
| [Klan: kit, kurallar, susturma](#clan-extras) | `/clan kit` | `clans/clans.yml` |
| [Tüm envanter ve satış geçmişi](#sale-history) | `/ah sellinv` · `/ah sales` | — |
| [Editör: tüccarlar, kitler, kasalar](#editor-154) | `/ibe editor` | `game/kits.yml`, `cases/cases-templates.yml` |
| [Açıklamalarda site](#server-site) | — | `config.yml` |

<a id="v154-maps"></a>
### Önce kendi haritalarını yaz

Birçok dosyada `maps:` satırı var. Özellik yalnızca orada yazan haritalarda çalışır, diğerlerinde oyuncu "yalnızca şu haritalarda çalışır …" yazısını görür. Eklenti dünyalarının adını bilmez, kendin yaz. `config.yml` içindeki `world-groups` grubu tüm dünyaları demektir, Nether ve End dahil. Dünya adı yalnızca o dünyadır.

```yaml
maps: [anarchy]                                # grup: ana dünya, Nether ve End
maps: [anarchy, anarchy2]                      # iki grup
maps: [anarchy2, anarchy2_nether, anarchy2_the_end]   # gruba girmeyen tek dünyalar
maps: []                                       # tüm haritalar
```

Dünya adları sunucudaki klasör adlarıdır. Menüyü yanlış haritada açan yönetici hangi dosyayı düzenleyeceğini de görür.

<a id="server-shop"></a>
### Kategorili mağaza

`/shop` oyuncunun bulunduğu haritanın mağazasını açar. Eklenti tüm Minecraft eşyalarını kendisi kategorilere ayırır, binlercesini yazmana gerek yok. Yeni sürüm eşyaları yalnızca var oldukları yerde görünür.

Fareyle daha kolay (1.6.0): `/ibe editor` → 2. sayfa → «Harita mağazaları». Bir haritanın mağazasını seç: kategoriler oyuncuların gördüğü yerdedir. Tıklama ürünleri açar: bir ürüne tıkla, fiyatını, para birimini, miktarını veya büyülerini değiştir. Kategoriye sağ tık ad, simge ve çarpanı değiştirir. Ürün eklemek için kendi envanterindeki eşyaya tıkla. Her değişiklik geri alınabilir.

Çıkartma, kit, güçlendirici ve satış kategorileri birer düğmedir: sol tık içindekileri açar (paketler, kitler, fiyatlar), sağ tık düğmenin kendisini: ad, simge, aç/kapat.

1. `shops/server-shops.yml` dosyasını aç, mağazayı bul ve `maps:` satırına haritalarını yaz.
2. Alış fiyatı kendisi hesaplanır: `shops/prices.yml` fiyatı × `markup`. `markup: 5` ile almak satmaktan beş kat pahalıdır.
3. Bir eşyaya başka fiyat mı? Kategorinin `prices` bölümüne yaz, para ya da yakut olarak. `0` eşyayı satıştan kaldırır.
4. `/ibe reload` ve `/shop` yaz.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
shops:
  survival:
    maps: [survival]        # SENİN haritaların
    markup: 5               # almak satmaktan 5 kat pahalı
    categories:
      ores:
        slot: 5
        icon: DIAMOND
        name: "&bOres"
        auto: ores          # cevher ve külçeleri eklenti toplar
        prices:
          DIAMOND: 400                             # kendi fiyatın
          ELYTRA: {buy: 500, currency: rubies}     # yakutla
          TNT: 0                                   # satılık değil
```

Pencerede sol tık alır, sağ tık bir adet satar, Shift + sağ hepsini satar. Büyülü silah ve zırhlar, kitaplar, iksirler, canavar kafesleri ve 3×3 aletler `items` içindedir: her birinin hazır örneği var. Alınan kafes yaratığını hatırlar ve İpeksi Dokunuş kazmasıyla geri alınır.

**Fiyat `0` ve `remove`.** Fiyat `0` ise eşya satın alınamaz ama orada satılabilir; kırmızı satır "Burada satılmaz, sadece senden alınır" der. Kategoriden tamamen kaldırmak için içine `remove: [ELYTRA]` yaz. Böylece Hayatta Kalma'da elytra yalnızca ekipmandadır: sade olanı madeni para, büyülüleri yakut ile.

`guard: 1.4` "aldı ve daha pahalıya sattı" durumunu önler: alış fiyatı, tüm güçlendirici ve etkinliklerle sunucunun o an ödediğinin altına inmez.

<p align="center"><a href="images/gallery/1.5.4-shop.png"><img src="images/gallery/1.5.4-shop.png" alt="Kategorili mağaza: Hayatta Kalma, Anarşi, bloklar, fiyatlar, spawnerlar" width="800"></a><br><sub>Kategorili mağaza: Hayatta Kalma, Anarşi, bloklar, fiyatlar, spawnerlar</sub></p>

<p align="center"><a href="images/gallery/1.5.4-shop-sections.png"><img src="images/gallery/1.5.4-shop-sections.png" alt="Ekipman: zırh, silah, alet, savaş, iksir, kitap" width="800"></a><br><sub>Ekipman: zırh, silah, alet, savaş, iksir, kitap</sub></p>

<a id="big-tools"></a>
### 3×3 aletler

Tek vuruşta 3×3×3 küp, 27 blok kıran (3 yükseklik, 3 genişlik, 3 derinlik) kazma ya da kürek. Anarşi mağazasında satılır ya da kendin ver:

```
/ibtool give Steve drill
```

Korumalı alanlar güvende: 27 bloğun her biri oyuncu adına normal şekilde kırılır, bu yüzden WorldGuard, koruma blokları ve diğer eklentiler her bloğa ayrı karar verir. Sandıklar, kafesler, tabelalar ve klan kalpleri asla kırılmaz. Madende ve kerestede tek blok kırılır, Shift ile de öyle. İşler 27 değil bir blok için öder. Nerede çalışacağı: `game/big-tools.yml` içindeki `maps` ve `disabled-maps`.

<p align="center"><a href="images/gallery/1.5.4-big-tools.png"><img src="images/gallery/1.5.4-big-tools.png" alt="3×3 aletler" width="800"></a><br><sub>3×3 aletler</sub></p>

<a id="multi-tools"></a>
#### Çoklu aletler (1.6.2)

Tek eşyada kazma, kürek, balta ve çapa: **Shift + sağ tık** onu bir sonrakine çevirir, büyüler ve dayanıklılık kalır. Verimlilik X, Kırılmazlık V, Servet III. İki tane var: normal ve 3×3. Dükkânda resim her saniye değişir.

<p align="center"><a href="images/gallery/1.6.2-multi-tool.png"><img src="images/gallery/1.6.2-multi-tool.png" alt="3×3 çoklu alet: dört alet bir arada" width="640"></a><br><sub>3×3 çoklu alet: dört alet bir arada</sub></p>

```
/ibtool give Steve multi
/ibtool give Steve multi-3x3
```

Anarşi dükkânında satılır: ekipmanda aletler arasında ve 3×3 aletlerde. Fiyatlar `shops/server-shops.yml`, büyüler ve alet listesi (`modes`) `game/big-tools.yml` içinde. Güncellemede kendiliğinden eklenir; değiştirdiğin dükkân satırları olduğu gibi kalır.

<a id="special-goods"></a>
### Rünler, totemler ve özel ürünler (1.6.2)

Anarşi dükkânında ekipmana silahlardan sonra iki yeni sekme, zırha ise dört kırılmaz kalkan geldi.

<p align="center"><a href="images/gallery/1.6.2-shop-gear.png"><img src="images/gallery/1.6.2-shop-gear.png" alt="Anarşi mağazasında ekipman: kalkanlar, rünler ve totemler, özel ürünler" width="800"></a><br><sub>Anarşi mağazasında ekipman: kalkanlar, rünler ve totemler, özel ürünler</sub></p>

**Rünler, totemler ve kalkanlar** ikinci elde durdukça çalışır; ne verdikleri üzerlerinde oyuncunun oyun dilinde yazar. Totem yine bir kez ölümden kurtarır ve o zaman tükenir.

| Ad | Ne verir | Yakut |
|---|---|---|
| Güç rünü | +30% hasar, −30% hız | 139 |
| Direnç rünü | +1 savrulma direnci, +10% hız, +10% hasar, −4 can | 179 |
| Hız rünü | +6 can, +20% hız, +20% saldırı hızı, −15% hasar | 79 |
| Emilim rünü | −50% can, +20% hız, +50% hasar | 479 |
| Göksel rün | +4 can, +120% saldırı hızı | 479 |
| Tamamlayıcı rün | +20 can, +20% hasar | 479 |
| Şans rünü | +1 şans, +2 can | 199 |
| Totem - sağlam can I | +4 can | 49 |
| Totem - sağlam can II | +20 can | 119 |
| Totem - güç | +4 hasar, −4 can | 79 |
| Totem - sağlamlaştırma | +10% hız, +4 zırh, +4 zırh sertliği | 99 |
| Totem - hız | +6 can, +20% hız, +20% saldırı hızı, −15% hasar | 99 |
| Totem - dev | +30% hasar, −30% hız | 119 |
| Totem - denge | +4 can, +8% hız, +8% hasar | 119 |
| Kırılmaz kalkan | — | 79 |
| Kırılmaz kalkan - sağlam can | +10 can | 179 |
| Kırılmaz kalkan - güç | +20% hasar | 239 |
| Kırılmaz kalkan - avcı | +10% hız, +10% saldırı hızı, −2 zırh | 199 |

**Özel**: kırılmaz netherit zırh ve elitra, gezginin zırhı, 3×3×3 kıran ilahi aletler, farm kılıcı, delicinin parçası (ikinci elden iki kat hızlı kazar), yay, arbalet, üç dişli mızrak, mızrak (mızrağı olan sürümlerde) ve kendi kendine yanan TNT. Güçlü TNT %10 şansla obsidyeni kırar. Korunan alanlar güvende: TNT yasak olan yerde konmaz ve patlamaz.

```
/ibtool give Steve god-pickaxe
```

**Özellikli kendi eşyan** `shops/server-shops.yml` içinde: nerede çalışır (`offhand`, `hand`, `head`, `chest`, `legs`, `feet`), ne ve ne kadar.

```yaml
# plugins/IBEconomy/shops/server-shops.yml
my-rune: {item: AMETHYST_SHARD, item-name: "&eMy rune", attributes: ["offhand attack_damage +10%", "offhand max_health +4"], shine: true, max-stack: 1, price: 100, currency: rubies}
```

<a id="power-blocks"></a>
### Geliştirilmiş bloklar (1.6.2)

Anarşi dükkânında, "Geliştirilmiş bloklar" kategorisinde satılır. Bloğu koy ve normal gibi kullan; kazmayla kırılınca aynı özelliklerle düşer. Patlama onu içindekilerle birlikte bütün olarak söker.

<p align="center"><a href="images/gallery/1.6.2-power-blocks.png"><img src="images/gallery/1.6.2-power-blocks.png" alt="Geliştirilmiş bloklar: mağazadaki kategori, chunk yükleyici ve süper fırın" width="800"></a><br><sub>Geliştirilmiş bloklar: mağazadaki kategori, chunk yükleyici ve süper fırın</sub></p>

| Blok | Ne yapar | Yakut |
|---|---|---|
| Verimli fırın | Normal fırından 3 kat hızlı çalışır! | 12 |
| Şans fırını | Koyduğunun 2 katını eritir (32 cevher = 64 külçe) | 29 |
| Tasarruflu fırın | Yakıt normal fırından 3 kat uzun dayanır | 9 |
| Kombo fırın | 2 fırının özelliklerini taşır: Verimli + Şans | 39 |
| Süper fırın | Üç fırının da özelliklerini taşır: Verimli + Şans + Tasarruflu | 44 |
| Verimli simya standı | Normal simya standından 3 kat hızlı çalışır! | 13 |
| Tasarruflu simya standı | Normalden 3 kat az yakıt harcar | 11 |
| Kombo simya standı | İki standın da özelliklerini taşır: Verimli + Tasarruflu | 19 |
| Kırılmaz örs | Bu örs kullanıldıkça asla kırılmaz | 9 |
| Chunk yükleyici | Yakında olmasan bile chunk'ları yüklü tutar! | 1299 |

**Chunk yükleyici** çevresinde 4 chunk'ı yüklü tutar (toplam 81), yeniden başlatmadan sonra da: yakında kimse yokken huniler, fırınlar ve kızıltaş çalışır. 24 saatte bir sağ tıkla; bitmesine bir saat kala sahibine mesaj gelir. Bir oyuncunun 2 yükleyicisi olabilir, tüm sunucuda 20 tanesi çalışır: çok yükleyici sunucuyu yavaşlatır. Bitkiler yalnızca oyuncuların yakınında büyür ve yaratıklar orada çıkar, Minecraft böyle çalışır.

Kendin vermek için:

```
/ibtool give Steve super-furnace
/ibtool give Steve chunk-loader
```

Hız, şans, yakıt, yarıçap ve sınırlar: `/ibe editor` → sayfa 2 → "Geliştirilmiş bloklar" ya da `game/power-blocks.yml`. Şans ıslak süngeri çoğaltmaz (`no-luck`), yoksa sonsuz kopyalanabilirdi.

<a id="map-menus"></a>
### Harita menüleri

İki hazır menü: Anarşi ve Hayatta Kalma. Her biri yalnızca kendi haritalarında açılır, diğerlerinde komutla, eldeki eşyayla, düğmeyle ya da hologramla açılmaz.

Haritalarının adı farklı mı (örneğin `anarchy2` ve End'i)? Menü dosyasının `maps:` satırına yaz. Kendi menüsü olmayan haritada eldeki eşya eskisi gibi ana menüyü açar.

```yaml
# plugins/IBEconomy/menus/anarchy.yml
maps: [anarchy]
hand-item: true
command: [anarchymenu, amenu]
```

**Oyuncu haritaya nasıl gelir.** Hub menüsü → ANARCHY → sunucu seçimi → "Anarşi 1" → Anarşi hub'ı; orada Anarşi menüsü zaten çalışır. SURVIVAL aynı, ama doğrudan haritaya. Seçimdeki "Geri" hub menüsüne döner. Pencereler `menus/anarchy-servers.yml` ve `menus/survival-servers.yml`: düğme var olan ilk dünyaya götürür: `anarchy_hub`, `anarchy`, `anarchy1`; Hayatta Kalma için `survival`, `survival1`.

```yaml
# plugins/IBEconomy/menus/anarchy-servers.yml
  anarchy1:
    slot: 13
    name: "&c&l{t:srv-anarchy} 1"
    actions:
      any: ["[close]", "[action] world:anarchy_hub|anarchy|anarchy1"]
```

**İkinci sunucu.** Aynı dosyada hazır `anarchy2` düğmesi `#` ile gizlidir. `#` işaretini kaldır, dünyanı ve kutuları yaz: iki düğme 12 ve 14, üç düğme 11, 13, 15. Yeni haritayı `menus/anarchy.yml` içindeki `maps:` satırına da ekle.

**RTP düğmesi** Anarşi menüsünde hub'dan da çalışır: `[action] rtp:anarchy_hub>anarchy` oyuncuyu `anarchy_hub` dünyasından `anarchy` içinde rastgele bir yere gönderir; haritanın kendisinde normal `/rtp`'dir. Başka adlar da böyle: `hub>harita`, birkaç çift virgülle. `/rtp` olan bir eklenti gerekir: BetterRTP ve CMI ile doğrudan, başkasıyla önce haritaya, sonra `/rtp`. BetterRTP'de bu dünya için `Overrides` varsa onlar kullanılır.

**Geri.** "Geri" her pencerede geldiğin yere döner: Anarşi menüsü → mağaza → çıkartmalar → mağaza → menü. Eldeki eşya ve `/ibm` haritanın menüsünü açar. İstemiyorsan — `hand-item: false`. Yönetici düğmeleri yalnız `ibeconomy.menu.admin` izniyle görünür.

Bazı düğmeler başka eklentinin komutunu çalıştırır: `/rtp`, `/warp pvp`, `/warp mine`, `/warp forest`. Sende yoksa `[player] …` satırına kendi komutunu yaz ya da düğme bloğunu sil.

**Hub ve Spawn ayrı düğmelerdir.** "Hub" her zaman sunucu hub'ına götürür. "Spawn" `/spawn` komutunu (CMI, EssentialsX) çalıştırır: komut o haritadan nereye götürüyorsa oraya, örneğin Anarşi haritasından Anarşi hub'ına. `/spawn` yoksa dünyanın doğma noktasına gider. Başka yer mi? `[action] spawn` yerine yaz:

```yaml
# plugins/IBEconomy/menus/anarchy.yml → spawn
    actions:
      any: ["[close]", "[action] world:anarchy_hub 5"]   # 5 s
```

**Açık artırma ve bağış pazarı.** İki düğme de Anarşi menüsünde. Hayatta Kalma'da bağış pazarı (oyuncular yakutla birbirine satar) kapalıdır: orada her şey emekle kazanılır. Güncellemede listen standart `[hub]` ise sende de böyle olur; kendi listen değişmez, `survival` eklemeni öneririz. Kapalı olduğu haritada açık artırmada da düğmesi yoktur. Aç ya da kapat — haritanın adı `config.yml` içinde:

```yaml
# plugins/IBEconomy/shops/donation-market.yml
donation-market:
  disabled-maps: [hub, survival]
```

**Hub düğmelerini kendi sunucuna göre adlandır.** `menus/hub.yml` içindeki VIRUS, OLD, PARTY GAMES, ANARCHY ve SURVIVAL bizim örneğimizdir. `name` ve `world:` içindeki dünyayı değiştir, gereksiz blokları sil, sonra `/ibmenus reload`. Örneğin VIRUS, Creative haritan olur:

```yaml
# plugins/IBEconomy/menus/hub.yml
  virus:
    slot: 20
    material: GRASS_BLOCK
    name: "&a&lCREATIVE"
    actions:
      any: ["[close]", "[action] world:creative"]
```

**Güncellemeden sonra** eklentinin tüm hazır menüleri bir kez yenilenir, düzenlenmiş olanlar da. Eski dosyalar `menus/before-1.5.4/` içindedir; kendi adlarınla oluşturduğun menüler kalır.

<p align="center"><a href="images/gallery/1.5.4-map-menus.png"><img src="images/gallery/1.5.4-map-menus.png" alt="Hub, Anarşi ve Survival menüleri, düzenleyicide süslendi. Bu bir örnek: renkleri, çerçeveleri ve düğmeleri sen seçersin" width="800"></a><br><sub>Hub, Anarşi ve Survival menüleri, düzenleyicide süslendi. Bu bir örnek: renkleri, çerçeveleri ve düğmeleri sen seçersin</sub></p>

<a id="ranks"></a>
### Ayrıcalıklar

> [!TIP]
> **Fareyle daha kolay (1.5.7):** `/ibe editor` → "Görevler, işler, ödüller" → Ayrıcalıklar. [Adım adım](#editor-rewards).

`/ranks` on hazır ayrıcalık gösterir: VIP, VIP+, Premium, Deluxe, Legend, Ultra, Warden, Dragon, Thunder, ABSOLUTE. Oyuncu ne verdiğini ve fiyatını görür, menüden satın alır. Sahip oldukları yeşildir.

Ayrıcalık bir LuckPerms grubudur. Gruptaki herkes o ayrıcalığa sahiptir. Önce grupları oluştur ([yapıştırmaya hazır tüm komutlar](#tab-cmi-lp)). Menüden satın alma oyuncuyu 30 günlüğüne gruba ekler. Elle böyle yapılır:

```
/lp creategroup vip
/lp group vip setweight 30
/lp user Steve parent addtemp vip 30d
/lp user Steve parent add vip
/lp user Steve parent remove vip
```

Daha çok arazi ve ilan, düşük açık artırma vergisi, oynama maaşı, aynı anda birkaç iş ve demirci indirimi `game/ranks.yml` dosyasından okunur, izin gerekmez. Her ayrıcalık bir öncekini içerir. Kendi özelliklerimizi `flags` satırı açar:

| `flags` | Ne verir |
|---|---|
| `own-prefix` | takma ad önünde kendi ön ek: `/ranks prefix &6Kral`. Rusça ve İngilizce küfürler, benzer harflerle bile geçmez |
| `trail` | parçacık izi, `/ranks my` içinden seçilir |
| `lightning` | girişte zararsız şimşek |
| `join-text` | kendi giriş mesajı |
| `instant-home` | `/phome` hemen; dövüşten sonra 15 saniye beklenir |
| `free-stickers` | tüm çıkartmalar ücretsiz |
| `kits-no-wait` | kitler iki günde bir yerine saatte bir |
| `auto-sell` | ganimetin [otomatik satışı](#buyer) |

**Hangi ayrıcalıkta hangi özellik var.** legend — `auto-sell`, warden — `instant-home`, dragon — `trail`, thunder — `lightning`, `join-text`, `free-stickers`, absolute — `own-prefix`, `kits-no-wait`. Üst ayrıcalık alttakilerin özelliklerini içerir. Ayrıcalığı olmayan oyuncu `/ranks my` içinde gri düğmeler ve gereken ayrıcalığı görür. 30 gün bitince özellikler durur ama metin, önek ve iz saklanır. Yıldırım baştan açıktır, `/ranks my` içinde kapatılır.

**Oyuncu bunları nerede kullanır:**

- `/buyer auto` — `auto-sell`. Satın alınca kapalıdır: oyuncu açıp kategorileri seçer
- `/phome` — `instant-home`
- `/ranks my` — `trail`, `lightning`, `join-text`, `own-prefix`
- `/stickers` — `free-stickers`

Bu komutlar `/ranks` içindeki her ayrıcalığın açıklamasında da yazar.

**Bir özelliği başka ayrıcalığa taşımak.** İstediğin ayrıcalığın `flags` satırına yaz, eskisinden sil. Örneğin parçacık izi Premium'dan itibaren:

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

Tek bir özellik ayrıca verilebilir: `/lp user Steve permission set ibeconomy.rank.trail true`. Yalnızca sitede satmak için `price: 0` yaz.

> [!WARNING]
> En pahalı ayrıcalıkta bile oyunculara `/give`, `/eco give`, yaratıcı mod, `/more`, `/enchant`, `/fix`, WorldEdit ya da `*` izni verme: bu para basar ve ekonomiyi bozar.

<p align="center"><a href="images/gallery/1.5.4-privileges.png"><img src="images/gallery/1.5.4-privileges.png" alt="Ayrıcalıklar: her biri ne verir, fiyatı ne" width="800"></a><br><sub>Ayrıcalıklar: her biri ne verir, fiyatı ne</sub></p>

<a id="kits-window"></a>
### Kit penceresi

`/ibkit` tüm kitlerin penceresini açar: yeşil — al, saat — bekle, kırmızı — ayrıcalık gerekli. "Arayıcı" herkese iki günde bir; diğerlerini ayrıcalık verir (`game/kits.yml` içinde `rank:`). `instant-price` kiti beklemeden satar. Kitin `maps:` satırı nerede alınacağını söyler: haritalarını yaz.

<p align="center"><a href="images/gallery/1.5.4-kits.png"><img src="images/gallery/1.5.4-kits.png" alt="Pencerede kitler" width="800"></a><br><sub>Pencerede kitler</sub></p>

<a id="stickers"></a>
### Çıkartmalar

Çıkartma, takma addan sonraki sözcüktür: "Steve Ejder". Paket bir kez alınır, içindeki her çıkartma takılabilir. Rengi nadirliğidir. Sohbette ve TAB'da görünmesi için [yer tutucuyu ekle](#tab-cmi-lp). Paket hediye etmek:

```
/stickers give Steve heroes
/stickers give Steve all
```

**Fareyle kendi çıkartmaların (1.6.0).** `/ibe editor` → 2. sayfa → "Çıkartmalar".

1. "Yeni paket" → adını yaz. Bu senin kategorin: kendi rengi, simgesi, fiyatı ve para birimi var.
2. Paketi aç → "Bu paketin çıkartmaları" → "Çıkartma ekle" → bir kelime yaz → 16 renkten birini veya kendi rengini seç.
3. Kendi çıkartmana tıklamak metni ve rengi değiştirir, Shift+sağ tık siler. Kendi çıkartmalarını hazır paketlere de ekleyebilirsin.

Eklentinin paketleri ve çıkartmaları silinemez, ama paket kapatılabilir. Oyuncular boş paketi görmez. Herkes çıkartmalarını yazdığın gibi, çevirisiz görür.

<p align="center"><a href="images/gallery/1.5.4-perks-stickers.png"><img src="images/gallery/1.5.4-perks-stickers.png" alt="Özelliklerim, çıkartmalar ve sohbetteki görünümü" width="800"></a><br><sub>Özelliklerim, çıkartmalar ve sohbetteki görünümü</sub></p>

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#stickers).

<a id="sawmill"></a>
### Maden ve kereste

**Hazır karışımdan maden**

1. `/ibmine wand` [eklentinin altın baltasını](#golden-axe) verir (sıradan balta olmaz). Sol tık ilk köşe, sağ tık ikinci köşe.
2. `/ibmine create mine1 rich` yeri doldurur. 15 dakikada bir yenilenir, içerideki oyuncular yukarı alınır.
3. Her 250 blokta ödül, seviye bunu artırır. Kendi karışımın: `game/zones.yml` içindeki `mine-presets`.

```
/ibmine wand
/ibmine create mine1 rich
```

| Karışım | İçindekiler |
|---|---|
| `starter` | yeni başlayanlar: taş, kömür, bakır, demir, biraz lapis |
| `rich` | derin arduvaz, cevherler, nadir altın, zümrüt ve elmas blokları |
| `nether` | netherrack, kuvars, altın, nadir antik kalıntı |
| `gems` | ametist, lapis, kızıltaş, elmas, zümrüt: ayrıcalık için uygun |

**Kereste yeri**

1. Ağaç koy: sıradan, büyük ya da kendi yaptığın. Yapraklar yalnızca süs.
2. Aynı altın baltayla yeri seç, en yüksek yaprakların üstünde pay bırak.
3. `/ibmine create forest1 forest`: eklenti ağaçları bulur ve sayısını yazar. Ağaçları değiştirdiysen `/ibmine trees forest1`.

```
/ibmine create forest1 forest
/ibmine trees forest1
/ibmine delete forest1
/ibtrader create buyer1 resource-buyer
```

Ağaç beş balta darbesiyle devrilir ve hemen yeniden büyür. Bunu yalnızca oyuncu görür, dünya değişmez; sunucu çökse bile kayıp olmaz. Kütük düşmez, para gelir; her 12. ağaç ödül verir. Bekleme yok; istersen `game/zones.yml` içinde `forest.tree-rest-seconds` (örneğin 20). İçeride başka bir şey kırılmaz; yönetici yaratıcı modda düzenler.

**İçerideki pano**

`board.mode: own` (varsayılan): panoyu eklentimiz çizer. TAB, oyuncu içerideyken kendininkini gizler, sonra geri getirir. Ayar gerekmez.

`board.mode: placeholders`: panoyu TAB çizer. Bu panoyu olağan olanın ÜSTÜNE koy, TAB ilk uyanı gösterir; maden için aynısı `=mine` ile:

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

<p align="center"><a href="images/gallery/1.5.4-mine-sawmill.png"><img src="images/gallery/1.5.4-mine-sawmill.png" alt="Maden ve kereste: tablo, ağaca vuruş, ödeme" width="800"></a><br><sub>Maden ve kereste: tablo, ağaca vuruş, ödeme</sub></p>

<a id="buyer"></a>
### Alıcı

`/buyer` alıcıyı açar. "Eşyaları koy" sandık gibi bir penceredir: eşyaları istediğin kutuya taşı, yeşil düğme tutarı ve kabul edilmeyenleri gösterir. Bas, para gelsin. Satılmayanlar geri döner: pencere kapanınca, ölünce, çıkınca, sunucu durunca.

Fiyatlar ve günlük sınır `/sell` ile aynıdır: `shops/prices.yml` ve `shops/sell.yml` içindeki `sell.daily-limit`. Kategoriye sol tık fiyat listesi, sağ tık fiyat artırma: seviye başına +%3, 10 seviyeye kadar, her haritada ayrı.

`upgrades.owner: clan` geliştirmeyi tüm klana ortak yapar. Yüzdeyi çok artırma: mağaza beş kat pahalı satar, güçlendiriciler de eklenir.

Otomatik satış 15 saniyede bir seçilen kategorilerin ganimetini envanterden alır. Hızlı çubuğa, adlı ve büyülü eşyalara dokunmaz. `auto-sell` özelliği gerekir ve yalnızca `auto-sell.maps` haritalarında çalışır (varsayılan Hayatta Kalma).

**Oyuncu otomatik satışı nasıl açar.** `/buyer` → "Otomatik satış" (ya da doğrudan `/buyer auto`) → kategorilere tıkla. Her biri ayrı açılır: cevherler açıksa cevherler kendiliğinden satılır, odun ve balık envanterde kalır. Açık olanlar parlar, ikinci tıklama kapatır. Herkesin seçimi kendinedir ve saklanır.

Yapı blokları ve "diğer" otomatik satılmaz, böylece kimse yanlışlıkla malzeme kaybetmez. Günlük sınır dolunca satış ertesi günü bekler. **Ayarlar `shops/buyer.yml` içinde:**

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

**Madenin ya da kereste alanının yanında köylü.** Yerine geç ve ilk komutu yaz. Tıklayınca satış penceresi hemen açılır: eşyaları sürükle, fiyat her seferinde yeniden hesaplanır. Yeşil düğme penceredekileri, zümrüt "Envanterdeki her şeyi sat" düğmesi hiçbir şey koymasan da fiyatı olan her şeyi satar. Büyülü ya da adlandırılmış eşyalara dokunulmaz.

`/buyer` gibi kategorili ve seviyeli tam menü mü açılsın? İkinci komut. Pencereye dönmek için üçüncü.

```
/ibtrader create buyer1 resource-buyer
/ibtrader set buyer1 action buyer
/ibtrader set buyer1 action buyer:put
```

<p align="center"><a href="images/gallery/1.5.4-buyer.png"><img src="images/gallery/1.5.4-buyer.png" alt="Alıcı: kategoriler, yükseltmeler, satış penceresi" width="800"></a><br><sub>Alıcı: kategoriler, yükseltmeler, satış penceresi</sub></p>

<p align="center"><a href="images/gallery/1.5.4-villagers.png"><img src="images/gallery/1.5.4-villagers.png" alt="Hazır köylüler: alıcı, barmen, ustabaşı ve depocu" width="800"></a><br><sub>Hazır köylüler: alıcı, barmen, ustabaşı ve depocu</sub></p>

<a id="personal-storage"></a>
### Kişisel depo

`/storage` hep oyuncuyla olan kişisel sandıktır: sayfa başına 45 kutu, her haritada ayrı. Yeni sayfalar pencerede satın alınır. Eşyalar eklentinin veritabanında durur, ölümde kaybolmaz. Fiyatlar `pages` içinde:

```yaml
# plugins/IBEconomy/shops/storage.yml
pages:
  - {price: 0}                        # ilk sayfa ücretsiz
  - {price: 5000}                     # ikincisi parayla
  - {price: 120, currency: rubies}    # üçüncüsü yakutla
```

Oyuncuların aldığı sayfanın satırını silme: satır dönene kadar eşyalarını göremezler (eşyalar durur). `gift-pages` ayrıcalıklara sayfa verir. `clear-on-wipe: true` harita sıfırlanınca depoları boşaltır.

**Nerede çalışmaz.** `disabled-maps: [hub, lobby, spawn, anarchy]`: varsayılan olarak hub'da ve Anarşi'de depo yoktur — orada ganimet baskınlarda riske atılır, güvenli yere saklanmaz. Anarşi'de de istersen `anarchy` sözcüğünü sil ve `/ibe reload` yaz.

> [!TIP]
> **Shulker kutularını yasaklamanızı öneririz.** Varsayılan olarak her şey konabilir, dolu shulker kutuları da. Bir sayfada 45 göz vardır, ama shulker ile 45 × 27 = 1215 yığın sığar; oyuncuların yeni sayfa almasına pek gerek kalmaz. `plugins/IBEconomy/shops/storage.yml` dosyasını açın, sona doğru `blocked: []` satırını bulun ve **değiştirin** (ikinci satır eklemeyin):
>
> ```yaml
> blocked: ["*SHULKER_BOX"]
> ```
>
> Sonra `/ibe reload`. İçeride duran shulker kutuları kaybolmaz: alınabilir ama geri konamaz. `*` herhangi harfler demektir, yani tüm renkler; diğer eşyalar aynı listeye virgülle eklenir, örneğin `"SPAWNER"`. Sunucunuzda wipe oluyorsa aynı dosyada `clear-on-wipe: true` yapın, yoksa depodaki eşyalar yeni sezona geçer.

<a id="smith"></a>
### Demirci

`/smith` eldeki eşyayı ya da hepsini onarır ve büyüler: tık bir seviye, Shift + tık en yüksek. Onarım malzemeye ve aşınmaya, büyü seviyeye bağlıdır. Fiyatlar `shops/smith.yml` içinde; `0` satılmaz. Ayrıcalık indirimi: `game/ranks.yml` içinde `smith-discount`.

1.5.5'ten beri demirci düğmesi Anarşi ve Hayatta Kalma menülerindedir. Köylü de koyabilirsiniz: `/ibtrader create smith1 enchanter-smith`. `blacksmith` şablonuyla karıştırmayın: o sıradan bir alet ve zırh tüccarıdır.

<p align="center"><img src="images/gallery/1.5.5-smith.png" alt="Demirci: bir eşyayı onar, hepsini onar, büyüler" width="480"><br><sub>Demirci: bir eşyayı onar, hepsini onar, büyüler</sub></p>

<a id="drinks"></a>
### İçecekler

`/drinks`: oyuncu öder, etki hemen başlar. Envantere eşya gelmez, kopyalanacak ya da satılacak bir şey yok. Aynı içecek süreyi uzatır, en çok üç porsiyon. Kendi içeceğin: `shops/drinks.yml` içinde bir bloğu kopyala, satır `"etki;seviye;saniye"`. Vape dosyada var ama kapalı (`vapes: enabled: false`); sunucuda çocuk varsa açma.

Vape (1.6.0): `/ibe editor` → 2. sayfa → «İçecekler» → Vape içinde «Vape satılıyor» ayarını açın, Survival `/shop` içinde «Vape» kategorisi beş türle çıkar: nane (hız), mango (zıplama, gece görüşü), orman meyvesi (acele), buz (ateş direnci, su altında nefes), vişne (yenilenme, direnç). Sağ tık bir nefestir, birinde 20 nefes vardır (`puffs`). Etkiler, adlar ve nefesler orada, fiyatlar `/ibe editor` → 2. sayfa → «Harita mağazaları» içinde değişir. `in-drinks: true` onları `/drinks` içinde de gösterir.

> [!IMPORTANT]
> **Vape varsayılan olarak kapalıdır.** Yalnızca yetişkin oyunculu sunucular içindir (18+). Sunucunuzda çocuklar oynuyorsa açmayın.

<p align="center"><a href="images/gallery/1.6.0-vapes.png"><img src="images/gallery/1.6.0-vapes.png" alt="Elektronik sigaralar: Hayatta Kalma mağazasındaki kategori, anahtar ve /drinks menüsü. Başlangıçta kapalı" width="700"></a><br><sub>Elektronik sigaralar: Hayatta Kalma mağazasındaki kategori, anahtar ve /drinks menüsü. Başlangıçta kapalı</sub></p>

<a id="announce"></a>
### Ücretli duyurular

Oyuncu metni yazar, nasıl görüneceğini görür ve "Gönder"e basar; para ancak o zaman çekilir. Küfür, bağlantı ve sunucu adresi geçmez. Bir oyuncu 10 dakikada bir, iki duyuru arası en az bir dakika. Ayarlar `shops/announce.yml` içinde.

```
/announce Selling diamonds, /ah
```

<a id="tops-window"></a>
### Sıralama penceresi

Para, kazanç, öldürme, oyun süresi ve klanlar tek pencerede. Saat dönemi (bugün, hafta, sıfırlamadan beri, tümü), harita düğmesi haritayı değiştirir; altta kendi sıran ve bir sonrakine kalan. Doğrudan: `/tops kills week`. Hub'ları `skip-maps` gizler.

<a id="win-screen"></a>
### Kazanç ekranı

Ekranın ortasında oyuncunun dilinde büyük yazı: kasa ödülü, kumarhane, piyango, büyük satış, günlük ödül, başarım, sıralama yeri. Her biri ayrı ayarlanır: hangi tutardan, metin, renk, ses, saniye ve sohbete de yazılsın mı.

```yaml
# plugins/IBEconomy/game/win-screen.yml
places:
  casino:
    enabled: true
    min-amount: 1000          # yalnızca 1000'den itibaren
    title: "&a&lYOU WON"      # kendi metnin ve rengin
    subtitle: "&e+%prize%"
    chat: false               # sohbete yazılmaz
```

<a id="quest-npcs"></a>
### Görev köylüleri

Madenci, ormancı, çiftçi, balıkçı ve avcı her gün eşya ister, öder ve güvenmeye başlar. Beş güven seviyesi var: ücret artar, daha değerli istekler açılır, her seviye hediye getirir. Yere geç ve yerleştir:

```
/ibtrader create ivan quest-miner
/ibtrader create efim quest-forester
/ibtrader create marfa quest-farmer
/ibtrader create nazar quest-fisher
/ibtrader create zahar quest-hunter
```

Köylüsüz de çalışır: `/helpers`, `/helpers miner`, `helper:miner` eylemi. Ücret = `/sell` fiyatı × `pay-factor` (1.6); 3'ü geçme, yoksa mağazadan almak kârlı olur. Adlı ve büyülü eşyalar alınmaz. Kendin için: `npcs` içinde bloğu kopyala, `/ibtrader create petr villager`, sonra `/ibtrader set petr action helper:blogun`.

Köylüler Hayatta Kalma ve Anarşi'de çalışır, güven her haritada ayrıdır. Hub'da kapalıdırlar (`disabled-maps: [hub, lobby, spawn]`), böylece ödeme hub bakiyesine gitmez. İyi yerler: haritanın doğuş noktası veya maden yanı, alıcıyla birlikte.

<p align="center"><a href="images/gallery/1.5.4-quest-drinks.png"><img src="images/gallery/1.5.4-quest-drinks.png" alt="Görev köylüsü, etkili içecekler ve demirci" width="800"></a><br><sub>Görev köylüsü, etkili içecekler ve demirci</sub></p>

<a id="clan-extras"></a>
### Klan: kit, kurallar, susturma

- `/clan kit` — her üyeye her haritada günde bir kit; içeriği klan seviyesi belirler (`clans/clans.yml` içinde `kit`). Yeni üye 24 saat bekler. Her seviyenin ne verdiği `/clan` → "Klan seviyeleri" içinde görünür; 2. seviyeye kadar kit düğmesi gridir.
- `/clan rules <text>` — klan kuralları, satırlar `;` ile ayrılır. Yeni üye hemen görür, `/clan rules` yeniden gösterir, `/clan rules -` siler.
- `/clan mute <player> [minutes]` · `/clan unmute <player>` — oyuncu klan sohbetine yazamaz. Atma yetkisi olanlar için; üye penceresinde düğmesi de var.

<a id="sale-history"></a>
### Tüm envanter ve satış geçmişi

- `/ah sellinv <price>` — her yığın bu fiyata ayrı ilan olur. Hızlı çubuk kalır, sona `all` eklenirse o da satılır. Yakut pazarında da çalışır: `/dmarket sellinv 5`.
- `/ah sales` — son 45 işlem: ne, kaça, kime, hangi haritada ve ne zaman. "İlanlarım" içinde düğmesi de var.

<a id="editor-154"></a>
### Editör: tüccarlar, kitler, kasalar

`/ibe editor` → **Tüm tüccarlar**: yerleştirdiğin tüm tüccarlar konumlarıyla durur. Kendininkini aç ve Shift ile "Tüccarı sil"e bas: mallarıyla kaybolur. Daha hızlısı: tüccara bak, Shift+sağ tık. Yerleşik mağazalar "Tüccar ürünleri" bölümündedir ve silinemez.

**Kitler** `/ibkit` içindeki adlarla gösterilir; gri satır `game/kits.yml` içindeki addır. Yerleşik kit kapatılır, silinmez. "Fiyat: ücretsiz" bekleme başına bir kez; "Beklemeden fiyat" erken almanın bedelidir.

**Kiti kim alabilir.** "Ayrıcalık" düğmesi bir LuckPerms grubudur: o gruptaki ve üstündeki oyuncular alır, ayrı izin gerekmez. "İzin: -" normaldir: kendi kitlerin için ek izindir. Tüm kitler — `ibeconomy.kit.all`.

**Kasa ödülü olarak kit.** Kitin tamamı, ayrıcalık ve bekleme olmadan. Hazır kasalarda kitler ve yeni ayrıcalıklar var; güncelleme bunları her sunucuya koyar, eski dosya: `backups/old-files/cases-templates.yml.before-1.5.4`; kendi kasaların değişmez. Kendin eklemek için:

```
/ibcase addprize legendary epic 10 kit hero
```

<a id="server-site"></a>
### Açıklamalarda site

Adresi bir kez yaz: tüm açıklamaların ilk gri satırı, maden ve kereste panosunda bir satır ve yakut yetmeyince "Yükle" bağlantısı olur. Boşsa hiçbir yerde görünmez. Kendi menülerinden birinde gizlemek için dosyasına `site: false` yaz.

```yaml
# plugins/IBEconomy/config.yml
server-site: "shop.example.com"
site-show:
  menus: true
  zone-board: true
```

---

<a id="tab-cmi-lp"></a>
## 59. TAB, CMI ve LuckPerms: neyi nereye yazmalı

PlaceholderAPI kurulu olmalı. Düzenlemeden önce dosyanın kopyasını al.

**TAB: ayrıcalık addan önce, çıkartma sonra.** `plugins/TAB/groups.yml`

```yaml
_DEFAULT_:
  tabprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  tagprefix: "%ibeco_prefix%%ibeco_clan_tag_%%luckperms-prefix%"
  customtabname: "%player%"
  tabsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
  tagsuffix: "%luckperms-suffix%%rel_ibeco_sticker%"
```

Ne nedir: `%ibeco_prefix%` — oyuncunun kendi ön eki (`/ranks my`), `%ibeco_clan_tag_%` — klan etiketi, `%luckperms-prefix%` — LuckPerms'teki ayrıcalık ön eki, `%rel_ibeco_sticker%` — bakanın dilinde çıkartma. Oyuncuda olmayan gösterilmez, fazladan boşluk da kalmaz. Aralarına boşluk koyma: zaten içindeler. Sonra `/tab reload`. Sonuç: `[Max] [WOLF] [Dragon] Steve`.

**TAB listesindeki sıra** ayrıca `plugins/TAB/config.yml` içinde ayarlanır. Orada olmayan grup en sona gider. Gruplarını yüksekten düşüğe yaz, sonra `/tab reload`:

```yaml
  sorting-types:
    - "GROUPS:owner,admin,builder,absolute,thunder,dragon,warden,ultra,legend,deluxe,premium,vipplus,vip,default"
    - "PLACEHOLDER_A_TO_Z:%player%"
```

**CMI sohbeti.** `plugins/CMI/Settings/Chat.yml`

```yaml
  GeneralFormat: '%ibeco_prefix%%ibeco_clan_tag_%{prefix}{displayName}%ibeco_sticker%&7: &r{message}'
  GroupFormat:
    '1': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&f: &r{message}'
    '2': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&7: &r{message}'
    '3': '%ibeco_prefix%%ibeco_clan_tag_%{prefix}&f{displayName}%ibeco_sticker%&8: &r{message}'
```

`GroupFormat`, `cmi.chatgroup.1`, `.2`, `.3` izni olan oyuncular içindir. Unutursan sohbette ön ekleri ve çıkartmaları görünmez. Sonra `/cmi reload`. `%rel_…%` sohbette çalışmaz, yalnızca TAB'da çalışır. Sohbeti başka eklenti çiziyorsa (örneğin LPC), aynı yer tutucuları onun biçimine yaz, CMI'ye değil.

**Kontrol:** `/papi parse me %ibeco_prefix%` kendi ön ekini, `/papi parse me %luckperms_prefix%` LuckPerms'tekini gösterir.

**Başka yol: ayrıcalık adı her oyuncunun dilinde.** TAB'da `%rel_ibeco_rank_prefix%`, sohbette `%ibeco_rank_prefix%` oyuncunun kendi ön ekini, yoksa ayrıcalığın çevrilmiş adını (parantezsiz) gösterir. O zaman bu on gruba LuckPerms ön eki verme, yoksa ayrıcalık iki kez görünür: `Ejderha[Dragon]`.

**LuckPerms: on ayrıcalık, konsola yapıştırmaya hazır.**

Konsolda eğik çizgi olmadan yaz. Komutlar (`/hat`, `/fly`, evler) CMI'dendir; EssentialsX'te izin adları farklıdır (`essentials.hat`, `essentials.fly`), gruplar aynıdır.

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

**Ağırlık (`setweight`)** hangi grubun üstte olduğunu söyler. Oyuncu birkaç gruptaysa ağırlığı büyük olanın ön eki görünür. Ağırlıksız yeni gruplar `/lp editor` içinde en altta, `default` grubunun altında durur. `setprefix` sonrasındaki sayı ön ekin önceliğidir, ağırlıkla aynı yaz. Ekibi ayrıcalıkların üstünde tut, örneğin: builder 78, admin 80, owner 99.

| Grup | vip | vipplus | premium | deluxe | legend | ultra | warden | dragon | thunder | absolute |
|---|---|---|---|---|---|---|---|---|---|---|
| Ağırlık | 30 | 35 | 40 | 45 | 50 | 55 | 60 | 65 | 70 | 75 |

Gruplar zaten var mı? Yalnızca `setweight` ve `setprefix` satırlarını al, önce grubun eski ön ekini sil: iki ön ek birbirine karışır. Sohbette renk yerine `&#ff2d55` harfleri görünüyorsa sohbetin bu renkleri tanımıyor demektir: `&4` yaz.

CMI sürümündeki izinden emin değil misin? Oyunda: `/cmi checkperm hat`. Araziler, ilanlar, maaş, işler ve indirimler için komut gerekmez: eklenti bunları gruba göre `game/ranks.yml` dosyasından alır.

> [!WARNING]
> `/fly` iznini yalnızca Hayatta Kalma'da ver, yoksa Anarşi anlamını yitirir. LuckPerms'te tek dünya için verilebilir: `/lp group premium permission set cmi.command.fly true world=survival`. `survival` dünya klasörünün adıdır, kendininkini yaz.

---

<a id="v154-lists"></a>
## 60. 1.5.4: tüm komutlar, izinler, yer tutucular, eylemler ve köylüler

**Komutlar**

| | | |
|---|---|---|
| `/shop [category]` | bu haritanın mağazası | `ibeconomy.shop.use` |
| `/ranks` · `/ranks my` · `/ranks prefix <text>` | ayrıcalıklar; özelliklerin; kendi ön ek | `ibeconomy.ranks` |
| `/ranks removeprefix\|removejoin <player>` | oyuncunun ön ekini ya da giriş mesajını kaldır | `ibeconomy.ranks.admin` |
| `/ibkit` | kit penceresi | `ibeconomy.kit` |
| `/stickers` · `/stickers off` | çıkartmalar; çıkar | `ibeconomy.stickers` |
| `/stickers give <player> <pack\|all>` | paket ver | `ibeconomy.stickers.admin` |
| `/buyer [put\|auto\|category]` | alıcı, satış penceresi, otomatik satış | `ibeconomy.buyer` |
| `/storage [page]` | kişisel depo | `ibeconomy.storage` |
| `/smith` | onarım ve büyü | `ibeconomy.smith` |
| `/drinks` | etkili içecekler | `ibeconomy.drinks` |
| `/announce <text>` | ücretli duyuru | `ibeconomy.announce` |
| `/tops [kind] [period] [map]` | sıralama penceresi | `ibeconomy.tops` |
| `/helpers [name]` | görev köylüleri | `ibeconomy.helpers` |
| `/ah sellinv <price> [all]` · `/ah sales` | tüm envanter; satış geçmişi | `ibeconomy.auction` |
| `/clan kit\|rules\|mute\|unmute` | kit, kurallar, susturma | `ibeconomy.clan` |
| `/ibtool give <player> <tool>` | 3×3 alet ver | `ibeconomy.bigtools.admin` |
| `/ibmine create <name> starter\|rich\|nether\|gems\|forest` · `/ibmine trees <name>` | hazır maden ya da kereste; ağaçları yeniden bul | `ibeconomy.mine.admin` |

**Diğer izinler**

| | |
|---|---|
| `ibeconomy.kit.all` | ayrıcalık olmadan tüm kitler |
| `ibeconomy.announce.color` | duyurularda renk |
| `ibeconomy.announce.bypass` | beklemeden duyuru |
| `ibeconomy.rank.<flag>` | ayrıcalıksız tek özellik, örneğin `ibeconomy.rank.trail` |

**Yer tutucular (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_rank%` · `%ibeco_rank_own%` · `%rel_ibeco_rank%` | ayrıcalık: sunucu dilinde (sohbet), oyuncunun, bakanın dilinde (TAB) |
| `%ibeco_rank_id%` · `%ibeco_rank_stars%` | kimliği; yıldızlar |
| `%ibeco_prefix%` · `%ibeco_rank_prefix%` · `%rel_ibeco_rank_prefix%` | kendi ön ek ya da boş; ön ek, yoksa ayrıcalık |
| `%ibeco_sticker%` · `%ibeco_sticker_own%` · `%ibeco_sticker_raw%` · `%rel_ibeco_sticker%` | çıkartma; yoksa boş |
| `%ibeco_zone%` · `%ibeco_zone_name%` | `mine`, `forest` ya da boş; yerin adı |
| `%ibeco_zone_level%` · `_bar` · `_percent` · `_xp` · `_need` | seviye, çubuk, yüzde, XP ve gereken |
| `%ibeco_zone_income%` · `%ibeco_zone_today%` · `%ibeco_zone_bonus%` | bu ziyaretin, bugünün kazancı, ödüle kalan (2/12) |
| `%ibeco_zone_reset%` · `%ibeco_zone_left%` | maden: ne zaman yenilenir, yüzde kaç kaldı |
| `%ibeco_zone_forest_level%` · `%ibeco_zone_mine_level%` | oyuncunun seviyeleri, her yerde |
| `%ibeco_zone_forest_percent%` · `_count%` · `_total%` (1.5.6) | seviye ilerlemesi, kesilen ağaç ve kazanç; maden için `zone_mine_…`, kazılan blok. Her yerde |
| `%ibeco_buyer_today%` · `%ibeco_buyer_limit%` · `%ibeco_buyer_auto%` | bugün satılan, sınır, otomatik satış açık mı |
| `%ibeco_buyer_level_<category>%` | kategori seviyesi: ores, wood, farm, mobs, fish, blocks, other |
| `%ibeco_storage_pages%` · `%ibeco_storage_max%` | oyuncunun bu haritadaki sayfaları; en fazla |
| `%ibeco_npc_<name>_level%` · `_trust` · `_left` | güven seviyesi, puan, bugün kalan istek: miner, forester, farmer, fisher, hunter |
| `%ibeco_path%` · `%ibeco_path_step%` (1.5.7) | Yeni oyuncu yolu |
| `%ibeco_moveitems_left%` · `%ibeco_moveitems_price%` (1.5.8) | bugün kaç taşıma kaldı, `∞` — sınırsız; ortak fiyat |
| `%ibeco_arena%` · `%ibeco_arena_name%` (1.6.0) | oyuncunun bulunduğu arenanın id'si ya da boş; adı |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` (1.6.0) | arenasındaki dövüşçüler; bu id'li arenadakiler, her yerden görünür |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` (1.6.0) | bu ziyarette: öldürmeler, ölümler, seri, kazanç |
| `%ibeco_arena_combat%` (1.6.0) | “savaşta” ya da “çıkabilirsiniz” satırı |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` (1.6.0) | haftalık sıralamadaki yer, toplam öldürme, lider ve öldürmeleri |
| `%ibeco_arenakills_week%` (1.6.0) | arenalardaki kendi öldürmeleri: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` (1.6.0) | arena sıralamasındaki yer |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` (1.6.0) | düello galibiyetleri: `day`, `week`, `wipe`, `all`; düello sıralamasındaki yer |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` (1.6.0) | oyuncu savaşta mı (`true`/`false`), kaç saniye, kiminle |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` (1.6.0) | oyuncu düelloda mı, rakip, canı, bahis, süre |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | düello türü ve kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` (1.6.0) | kazanılan ve kaybedilen düellolar |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` (1.6.0) | şimdi ne var ve sıradaki ne zaman; `trader`, `contest`, `boss`, `deathchest` için de aynı |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` (1.6.0) | yarışma: puan, yer, ilk üç |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` (1.6.0) | boss: adı, canı, tam canı, hasarınız |
| `%ibeco_boss_tier%` (1.6.2) | boss seviyesi |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` (1.6.0) | en çok hasar verenler |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` (1.6.0) | kurye: alıcıya metre, süre, bugün kalan paket |
| `%ibeco_jobs_count%` · `%ibeco_jobs_max%` · `%ibeco_jobs_level%` · `%ibeco_jobs_workers%` · `%ibeco_job_<job>_workers%` | oyuncunun iş sayısı, izin verilen, seviye toplamı, sunucudaki çalışan |
| `%ibeco_site%` | `server-site` adresi |

**Düğme, hologram ve köylü eylemleri**

Menü dosyasında: `[action] buyer`. Hologram düğmesi ve herhangi bir holograma tıklama:

```
store · store:<category> · ranks · rankperks · kits · stickers · buyer · buyer:put · buyer:auto
storage · smith · drinks · tops · tops:kills:week · helper · helper:miner
rtp:anarchy_hub>anarchy · world:anarchy_hub|anarchy
```

```
/ibholo create shop1 button store
/ibholo set mytop click tops:kills:week
```

**Hazır köylüler**

```
/ibtrader create a1 resource-buyer
/ibtrader create a2 storekeeper
/ibtrader create a3 enchanter-smith
/ibtrader create a4 bartender
/ibtrader create a5 job-builder        (job-terraformer, job-weaponsmith, job-enchanter)
/ibtrader create a6 quest-miner        (quest-forester, quest-farmer, quest-fisher, quest-hunter)
```

<a id="newbie-path"></a>
## 61. Yeni oyuncu yolu: `/path` (1.5.7)

Yeni oyuncu girer ve ne yapacağını bilmez. Eklenti ona yol gösterir: sohbette bir adım, ipucu ve **[Aç]** düğmesi çıkar. Yaptı mı, ödül ve sonraki adım gelir. Sonunda büyük ödül var.

<p align="center"><a href="images/gallery/1.5.7-path.png"><img src="images/gallery/1.5.7-path.png" alt="/path: yeni oyuncu yolu" width="480"></a><br><sub>/path: yeni oyuncu yolu</sub></p>

**Kim görür.** Yalnızca sunucuya ilk kez girenler, o da bir kez. Eski oyuncular wipe sonrası bile hiçbir şey görmez. Herkese tek tek açmak gerekmez: yeni biri girince yol kendiliğinden başlar.

| Sunucu | Başlangıçta |
|---|---|
| İlk kurulan sürüm 1.5.7 | Açık |
| Eski sürümden güncellendi | Kapalı: adımlara bak ve kendin aç |

**Aç ve dene**

1. `/ibe editor` → "Görevler, işler, ödüller" → "Yeni oyuncu yolu" → "Yol".
2. "Kendin dene" ya da `/path start` komutu: yeni oyuncu olur, her şeyi onun gözüyle görürsün. Bitince `/path stop`.
3. Eski bir oyuncuya vermek: `/path start <ad>`.

**Nerede çalışır.** Anarşi ve Hayatta Kalma'nın adımları farklıdır, her harita ilerlemeyi ayrı tutar. Merkezde adım yoktur: orada yeni oyuncuya hangi haritalara gideceği yazılır ve düğmeler verilir.

**Anarşi**

| | Adım | İpucu | Ödül |
|---|---|---|---|
| 1 | Menüyü aç | Her şey orada: para, mağaza, işler, korumalar. 9. yuvadaki saatle sağ tıkla ya da aşağıdaki düğme. | 100 |
| 2 | Bir kit al | Zırh, alet ve yemek bedava. Ücretsiz kitler pencerede işaretli. | 100 |
| 3 | Cevher kaz: 15 | Her cevher anında para verir. Madeni bul ya da aşağı kaz. | 200 |
| 4 | Satarak kazan: 300 | Eline bir eşya al ve /sell yaz ya da hepsini satış penceresine koy. | 200 |
| 5 | İlk korumanı kur | Bir koruma bloğu al, evinin olacağı yere koy. Blok durdukça başkaları içeride bir şey kıramaz. | 200 + kasa anahtarı |
| 6 | Bir kasa aç | Koruma için bir anahtar aldın. Kullan: her şey çıkabilir! | 150 |
| 7 | Yaratık öldür: 15 | Her düşman yaratık para verir. En kolayı gece, kitteki zırhla. | 250 |
| 8 | Bir klana katıl ya da kendi klanını kur | Birlikte daha kolay: ortak üs, depo ve savaşlar. Klan listesi pencerede. | 300 |
| 9 | Müzayedeye bir şey koy | Eline bir eşya al, /ah sell ve fiyat yaz. Oyuncular mağazadan çok öder! | 250 |
| | **Büyük ödül** | | **2500 + kasa anahtarı** |

**Hayatta Kalma**

| | Adım | İpucu | Ödül |
|---|---|---|---|
| 1 | Menüyü aç | Her şey orada: para, mağaza, işler, korumalar. 9. yuvadaki saatle sağ tıkla ya da aşağıdaki düğme. | 100 |
| 2 | Bir iş bul | Madenci cevherden, çiftçi hasattan, avcı yaratıktan kazanır. Seviye arttıkça ücret de artar. | 200 |
| 3 | Kerestehanede ağaç kes: 5 | Gövdeye baltayla birkaç kez vur: ağaç devrilir, paranı alırsın. Ağaçlar yeniden büyür. | 200 |
| 4 | Satarak kazan: 500 | Eline bir eşya al ve /sell yaz ya da hepsini satış penceresine koy. | 200 |
| 5 | Mağazadan bir şey al | Bloklar, yiyecek, aletler: bölümlere ayrılmış. Eşyaya tıkla, kaç tane alacağını seç. | 150 |
| 6 | İlk korumanı kur | Bir koruma bloğu al ve evinin olacağı yere koy. Kalıcıdır: içeride kimse bir şey kıramaz ya da alamaz. | 200 + kasa anahtarı |
| 7 | Günlük ödülü al | Her gün gel: seri uzadıkça ödül büyür. | 100 |
| 8 | Bir köylüye yardım et | Köylünün istediğini getir: öder ve sana güvenmeye başlar. Güven arttıkça ücret artar. | 250 |
| 9 | Bankaya para yatır | Bankadaki para kendi büyür ve ölünce kaybolmaz. | 200 |
| 10 | Müzayedeye bir şey koy | Eline bir eşya al, /ah sell ve fiyat yaz. Oyuncular mağazadan çok öder! | 250 |
| | **Büyük ödül** | | **2500 + kasa anahtarı** |

**Adımları değiştir.** "Yeni oyuncu yolu" → harita. Adımlar yukarıdan aşağıya gider: Shift+tık adımı yükseltir, Shift+sağ tık siler, "Yeni ekle" ekler. Adım kartında: "Ad", "İpucu", "Ne yapılacak", "Kaç tane", "Ne açar" ve ödül. "Genel ayarlar": büyük ödül, haritalar ve "Bu haritaya git" düğmesinin nereye götürdüğü. "Bir harita daha için yol" başka herhangi bir harita için yol oluşturur.

**Neler adım olabilir** (ve `/quests` görevi)

| Tür | Ne yapılacak |
|---|---|
| `sell-money` | Satarak kazan |
| `sell-items` | Eşya sat |
| `mine` | Cevher kaz |
| `kill` | Yaratık öldür |
| `chop` | Kerestehanede ağaç kes |
| `auction-lot` | Müzayedeye ilan koy |
| `auction-sell` | Müzayedede sat |
| `auction-buy` | Müzayededen al |
| `case-open` | Kasa aç |
| `casino-play` | Kumarhanede oyna |
| `daily` | Günlük ödülü al |
| `helper` | Köylünün isteği |
| `job-join` | Bir iş bul |
| `clan-join` | Klana katıl ya da kur |
| `privat-place` | Koruma kur |
| `shop-buy` | Mağazadan ya da tüccardan al |
| `kit` | Kit al |
| `menu` | Menüyü aç |
| `bank` | Bankaya yatır |
| `pay` | Bir oyuncuya para gönder |
| `order` | Alım siparişi ver |
| `realty` | Ev al ya da kirala |
| `map-visit` | Bir haritaya git |

- Adımın özelliği kapalıysa (müzayede, kerestehane ya da WorldGuard yok) adım kendiliğinden atlanır.
- Yeni oyuncunun önceden yaptığı şey, sırası gelince hemen sayılır.
- Adım atlanabilir: `/path` → Shift+sağ tık. O zaman ne onun ödülü ne de sondaki büyük ödül verilir. Yasakla: `allow-skip: false`.
- "Hatırlatma sıklığı": şimdiki adım sohbette tekrarlanır, 0 — asla.
- TAB ve skor tablosu için yer tutucular: `%ibeco_path%` — şimdiki adım, `%ibeco_path_step%` — `3/9`. Yolda olmayanlarda boştur.
- **"Bu haritaya git" düğmesi** (1.5.8) yeni oyuncuyu bu yolun haritasına götürür. Ayar gerekmez: yer, yol için seçilen haritalardan alınır, adları ne olursa olsun.
  - O haritanın grubunda hub ya da lobi varsa (dünya adında `hub`, `lobby` veya `spawn`), oyuncu oraya gider. Yoksa haritanın normal dünyasına: `anarchy: [Anarchy, Anarchy_Hub]` → `Anarchy_Hub`, `survival: [survival1, survival1_nether]` → `survival1`.
  - Ortak hub'dan hemen gider. Başka haritadan 5 saniye kıpırdamadan durmak gerekir, kimse savaştan böyle kaçmasın.
  - Başka bir yer: yol → "Genel ayarlar" → **"Bu haritaya git" düğmesi** → listeden bir dünya seç. "Kendiliğinden" eskisine döndürür. Haritalar ağın başka sunucusundaysa hub menüsü açılır, o haritanın düğmesi oradadır.
- Aynısı `game/newbie-path.yml` dosyasında. Komut `/path`, izin `ibeconomy.path` (herkeste var).

<a id="item-transfer"></a>
## 62. Anarşiler arasında eşya taşıma: `/moveitems` (1.5.8)

Sunucuda birkaç Anarşi var ve oyuncu eşyalarıyla başka birine geçmek istiyor. "Eşya taşıma" köylüsüne gelir, bir Anarşi seçer, eşyaları pencereye koyar ve yakut öder. Eşyalar envanterden çıkar ve öteki Anarşide `/ibmail` içinde bekler. Tüm taşıma için tek fiyat: bir kılıç da 45 yığın da aynı tutar.

<p align="center"><a href="images/gallery/1.5.8-moving.png"><img src="images/gallery/1.5.8-moving.png" alt="Eşya taşıma: köylü, eşyalar ve fiyatla pencere, Anarşi seçimi" width="700"></a><br><sub>Eşya taşıma: köylü, eşyalar ve fiyatla pencere, Anarşi seçimi</sub></p>

Birden fazla haritalı tek sunucuda da sunucu ağında da çalışır. Multiverse-Inventories ve benzeri eklentilerin envanterlerine dokunulmaz.

**Oyuncu ne yapar**

1. Eşyalarının olduğu Anarşiye girer. Köylüye tıklar ya da `/moveitems` yazar.
2. Diğer tüm Anarşileri görür: fiyatı ve şu an orada kaç oyuncu olduğunu. İstediğine tıklar.
3. Eşyaları üstteki kutulara koyar ya da "Hepsini koy" düğmesine basar: taşınabilen her şey girer, giyili zırh üstünde kalır.
4. İsterse "Para da götür" düğmesine basar: bu haritadaki paranın %25, %50, %75'i ya da hepsi. Bunun için ayrıca yakut alınmaz.
5. Yeşil "Taşı" düğmesine basar, sonra bir kez daha: "Emin misin?". Yakutlar ancak şimdi alınır.
6. O Anarşiye gider. Sohbette **[Postayı aç]** düğmesi çıkar: bir tık, sonra hepsini al. `/moveitems` penceresindeki "Eşyaların burada" düğmesi ve `/ibmail` komutu da aynısını açar.

Ödemeden önce vazgeçti — pencereyi kapattı, sunucudan çıktı, öldü, ışınlandı — eşyalar geri gelir (ölünce diğerleriyle birlikte düşer).

**Kurulum: tek sunucu, birkaç Anarşi**

1. Bir Anarşi, `config.yml` içindeki `world-groups` bölümünde hub'ıyla birlikte tek satırdır: `anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]`. Adları istediğin gibi olabilir. [Birkaç Anarşi nasıl yapılır](#several-anarchies).
2. İlk Anarşiye ya da hub'ına gir, köylünün duracağı yere geç. `/ibe editor` → "Eşya taşıma" → Shift+sol tıkla "Köylüyü koy". Bu harita listeye kendisi girer.
3. "Harita ekle" → diğer haritaları tek tek ya da "Tüm Anarşileri ekle" ile seç. `world-groups` içinden gelirler, bir şey yazmak gerekmez. Onaylamak da gerekmez: listedeki tüm haritalar arasında artık iki yönde taşınabilir.
4. Diğer haritalara da köylü koy ya da oyuncular orada `/moveitems` yazsın. Sonra "Oyuncu gibi aç" düğmesine bas ve pencereye bak.

**Adlar değil, liste belirler.** Listede olmayan haritaya hiçbir şey taşınmaz. Bu yüzden Survival'ı eklememen yeterli. Hub ile Anarşisi tek gruptur, yani listede tek satır: oyuncu eşyaları bir Anarşinin hub'ından gönderir, ötekinin hub'ında `/ibmail` ile alır.

<a id="item-transfer-example"></a>
### Örnek: baştan sona 4 Anarşi

Diyelim ki birbirinin aynısı 4 Anarşin var. Her birinin kendi hub'ı var ve oyuncu hub'dan haritanın kendisine ışınlanıyor. Kendi dünya adlarını kullan, bunlar yalnızca örnek.

**Adım 1. Harita grupları.** `plugins/IBEconomy/config.yml` dosyası, `world-groups` bölümü. Bir Anarşi tek satırdır: solda grubun adı, köşeli parantezde hub'ı, haritanın kendisi, Nether ve End.

```yaml
world-groups:
  anarchy: [Anarchy_Hub, Anarchy, Anarchy_nether, Anarchy_the_end]
  anarchy2: [Anarchy_Hub2, Anarchy2, Anarchy2_nether, Anarchy2_the_end]
  anarchy3: [Anarchy_Hub3, Anarchy3, Anarchy3_nether, Anarchy3_the_end]
  anarchy4: [Anarchy_Hub4, Anarchy4, Anarchy4_nether, Anarchy4_the_end]
```

**Adım 2. Güzel adlar.** Aynı dosyada `group-names` bölümü. Oyuncular Anarşileri pencerelerde böyle görür. Gerekmiyorsa atla.

```yaml
group-names:
  anarchy: "Anarşi"
  anarchy2: "Anarşi 2"
  anarchy3: "Anarşi 3"
  anarchy4: "Anarşi 4"
```

Dosyayı kaydet ve `/ibe reload` yaz.

**Adım 3. Hub ile Anarşisine ortak envanter.** Envanterleri Multiverse-Inventories ayırıyorsa bir Anarşinin hub'ı ve haritası orada tek grupta olmalı (`/mvinv group` komutu). Yoksa hub'da postadan alınan eşyalar hub'da kalır. Envanterler ayrı değilse atla.

**Adım 4. Köylü.** İlk Anarşinin hub'ına git, onun duracağı yere geç. `/ibe editor` → "Eşya taşıma" → "Köylüyü koy" üzerine Shift+sol tık. Listede hemen "Anarşi" belirir.

**Adım 5. Diğer Anarşiler.** Aynı pencerede: "Harita ekle" → "Anarşi 2". Aynı şekilde "Anarşi 3" ve "Anarşi 4". Hub'ları ayrıca ekleme: zaten kendi gruplarının içindeler.

**Adım 6. Diğer hub'lara köylü.** 2, 3 ve 4. hub'lara git ve adım 4'teki gibi birer köylü koy.

**Ortaya çıkması gereken.** "Eşya taşıma" penceresinde dört simge: Anarşi, Anarşi 2, Anarşi 3, Anarşi 4 ve açma düğmesinde "Çalışıyor, hedef harita: 4" yazısı. `game/item-transfer.yml` dosyasında şöyle görünür:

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

**Dene.** İlk Anarşinin hub'ında köylüye tıkla → "Anarşi 2" → bir eşya koy → yeşil düğmeye iki kez bas. 2. hub'a geç ve `/ibmail` yaz: eşya orada. Aynı yolla geri gönder.

**Beş, on ya da daha çok Anarşi** — hepsi aynı: `world-groups` içine bir satır daha, `/ibe reload`, "Harita ekle", yeni hub'a bir köylü.

**Farklı sunuculardaki Anarşiler.** Dünyaların adları aynı olabilir ama soldaki grup adı her sunucuda farklı olmalı: ilkinde `anarchy: [Anarchy_Hub, Anarchy]`, ikincisinde `anarchy2: [Anarchy_Hub, Anarchy]`. Sonrası için aşağıdaki "Sunucu ağı" bölümüne bak.

**Yeni bir Anarşi açıldı**

`/ibe editor` → "Eşya taşıma" → "Harita ekle" → yenisi. Hepsi bu: her oyuncu onu pencerede görür, ortak fiyat 50 yakut. İstersen ona kendi fiyatını, adını ve simgesini ver, oraya bir köylü koy. Anarşi sayısı istediğin kadar olabilir, on ya da daha fazla.

**Bir haritanın düğmeleri**

Listede haritaya tıkla, kartı açılır.

| Düğme | Ne yapar |
|---|---|
| Buraya taşımanın fiyatı | Tık +5, sağ tık −5, Shift+tık — sayı yaz. 0 — ücretsiz. Dokunulmadıysa ortak fiyat geçerli |
| Taşımaya açık | Kapalı — buraya taşınamaz ama buradan eşya götürülebilir. Tek yönlü taşıma böyle yapılır: Anarşi 1'den Anarşi 2'ye, geri dönüş yok |
| Ad | Haritanın penceredeki adı: `&c&lAnarşi 2`. Boş — `config.yml` içindeki ad |
| Simge | Aşağıdaki envanterinden herhangi bir eşyaya tıkla |
| Açılış günü | Yalnızca "Yeni harita kapalı, gün" için gerekir |
| Sil | Shift+tık. Saat (geri al) onu geri getirir |

Listede: Shift+tık — bir sıra öne, Shift+sağ tık — sil.

**Genel ayarlar**

`/ibe editor` → "Eşya taşıma" → "Genel ayarlar". Aynısı `game/item-transfer.yml` dosyasında da var.

| Ayar | Başta | Anlamı |
|---|---|---|
| `price` | `50` | kendi fiyatı olmayan haritalar için bir taşımanın fiyatı |
| `currency` | boş | boş — bağış para birimi (yakut); ya da başka birinin adı, örneğin `dollars` |
| `per-day` | `3` | oyuncunun günde kaç taşıma hakkı var, 0 — sınırsız |
| `new-map-days` | `0` | yeni Anarşi açılış gününden itibaren bu kadar gün taşımaya kapalı, zenginler ele geçirmesin diye. 0 — hemen açık |
| `combat-seconds` | `15` | bir oyuncuyla savaştan sonra bu kadar saniye taşıma yok |
| `slots` | `45` | bir taşımaya kaç yığın sığar, 1–45 |
| `money.enabled` | `true` | "Para da götür" düğmesi |
| `money.fee-percent` | `0` | paradan komisyon, % |
| `money.max` | `0` | tek taşımada bundan fazlası olmaz, 0 — sınırsız |
| `blocked` | shulker, sandık, fıçı, bohça | taşınamayanlar; `*` — herhangi harfler: `"*SHULKER_BOX"` |
| `private-blocks` | `false` | `true` — koruma blokları taşınabilir. Başta taşınamaz: yeni haritada yeniden yapılır ya da satın alınır. Sıradan demir, altın ve elmas bloklar koruma bloğu sayılmaz ve taşınır |

Ayarlar ne olursa olsun asla taşınmaz: banknot ve madeni paralar, menü eşyası ve içinde eşya olan her şey. Yerleştirilmiş korumalar hep kendi haritasında kalır.

**Dosya örneği**

```yaml
# plugins/IBEconomy/game/item-transfer.yml
price: 50
per-day: 3
maps:
  anarchy: {}                 # ortak fiyat
  anarchy2:
    price: 80                 # kendi fiyatı
    name: "&c&lAnarşi 2"
    icon: TNT
  anarchy3:
    opened: "2026-12-28"      # new-map-days için
```

Elle değiştirdiysen — `/ibe reload`.

**Sunucu ağı (BungeeCord, Velocity)**

1. Ağ zaten çalışıyor olmalı: tek MySQL veritabanı ve her sunucuda `network.enabled: true`. [Sunucular nasıl bağlanır](NETWORK.tr.md).
2. İlk sunucuda listeyi düzenleyicide doldur. Başka sunucudaki Anarşi hazır haritalar arasında yok: "Adını yaz" düğmesine bas ve o sunucunun `world-groups` bölümündeki grubunu yaz, örneğin `anarchy2`.
3. `game/item-transfer.yml` dosyasını tüm sunuculara kopyala ve orada `/ibe reload` yaz: liste ve fiyatlar her yerde aynı olmalı.
4. Her sunucuya bir köylü koy.

Oyuncu eşyaları taşır, her zamanki gibi öteki sunucuya geçer ve orada `/ibmail` ile alır. Günlük sınır tüm ağ için ortaktır. Bir eşyayı yalnızca tek sunucu verir, bu yüzden çoğaltılamaz.

**Komutlar, yetkiler, yer tutucular**

| Ne | Ne için |
|---|---|
| `/moveitems` · `/itemmove` | Anarşi listesini aç |
| `/moveitems anarchy2` | hemen o Anarşinin penceresi |
| `/ibtrader create mover item-mover` | köylüyü komutla koy |
| `/ibholo create move1 button moveitems` | hologram düğmesi |
| `[action] moveitems` | kendi menünde bir düğme |
| `ibeconomy.moveitems` | eşya taşıyabilir, herkeste var |
| `ibeconomy.moveitems.unlimited` | günlük sınır yok, kimsede yok |
| `%ibeco_moveitems_left%` | bugün kaç taşıma kaldı, `∞` — sınırsız |
| `%ibeco_moveitems_price%` | ortak fiyat |

**Bir şey yolunda değilse**

| Ne görünüyor | Neden |
|---|---|
| "Buradan henüz eşya taşınacak yer yok" | Listede başka harita yok. Bir tane ekle |
| "Eşyalar sadece şu haritalardan taşınır" | Harita listede değil ve orada köylü yok, örneğin ortak hub ya da Survival |
| Bu eşyanın taşınamadığı mesajı | Shulker, sandık ya da `blocked` içindeki başka bir şey |
| "Bugünlük taşıma hakkı bitti" | Günlük sınır. Gece yarısı yeniden başlar |
| Taşımadan sonra eşyalar envanterde yok | `/ibmail` içindeler, yalnızca taşındıkları Anarşide. Gerektiği kadar beklerler |
| `/mail` yazınca başka eklentinin postası açılıyor | CMI ve EssentialsX aynı komuta sahip. Sohbetteki **[Postayı aç]** düğmesine tıkla ya da `/ibmail` yaz: bu her zaman IB Economy postasıdır |
| Nasıl kapatılır | `/ibe editor` → "Eşya taşıma" → ilk düğme ya da `enabled: false` |

---

<a id="v160"></a>
## 63. 1.6.0'daki yenilikler: nereden başlamalı

Bu sürümde PvP arenaları ve düello arenaları, savaş modu (DeluxeCombat yerine), hava yardımı, gizli tüccar, yarışmalar, boss, kurye, tam yedek ve düzenleyicinin ikinci sayfası var. Her şey fareyle yapılır, dosyalara bir şey yazmak gerekmez.

Güncellemeden sonra yeniliklerin hiçbiri kendiliğinden açılmaz: önce haritaları işaretleyin. Oyuncularınızın menüleri de eskisi gibi kalır, yeni düğmeleri siz eklersiniz.

**1.5.8'den mi güncelliyorsunuz?** Sunucuyu durdurun, jar'ı değiştirin, başlatın. Gerisini eklenti yapar:

- para, hologramlar, köylüler, kasalar, menüler ve ayarlarınız kalır. Eski `config.yml` dosyası `backups/config` içinde saklanır;
- yeni hiçbir şey kendiliğinden başlamaz: önce haritaları seçin;
- `/shop` içinde birkaç fiyat değişir: büyülü altın elma 90 → 20 yakut, 16 altın elma 60 → 20 yakut, Anarşi'de elma, TNT ve rüzgâr topları biraz ucuzlar. Kendi fiyatınızı koyduysanız sizinki kalır;
- Anarşi'deki savaş ürünlerinin iki fiyatı var: sol tık dolar, sağ tık yakut (ya da tersi). İkisi de "Harita mağazaları" içinde değişir; ikinciyi kaldırmak için 0 yazın;
- Anarşi ve Hayatta Kalma menülerindeki "PvP arenası" düğmesi eklentinin arenasını açar. Arena yokken eskisi gibi `/warp pvp` çalıştırır. Bu komut da yoksa oyuncu PvP'nin henüz ayarlanmadığını okur.

| Yenilikler | | |
|---|---|---|
| **[PvP arenaları](#pvp-arena)** | `/arena` | yuvarlak ya da dikdörtgen arena, görünmez çit, kendi kuralları, öldürme ödülü, tablo ve sıralama |
| **[Bahisli düellolar](#duels)** | `/duel` | bir oyuncu diğerine meydan okur, kazanan bütün parayı alır |
| **[Savaş modu](#combat-mode)** | `/pvpmode` | vuruştan sonra komutla kaçılmaz, oyundan çıkan ölür |
| **[Hava yardımı](#airdrop)** | `/mapevents` | gökten eşya dolu bir sandık düşer, koordinatlar sohbette |
| **[Gizli tüccar](#secret-trader)** | `/mapevents` | kısa süre için nadir eşyalarla gelir |
| **[Yarışmalar](#contests)** | `/contest` | kim daha çok balık tutar, kazar, keser |
| **[Boss](#boss)** | `/mapevents` | herkes birlikte vurur, ödül hasara göre bölünür |
| **[Kurye](#courier)** | `/courier` | para karşılığı paket taşımak |
| **[Pusula](#event-compass)** | `/ibe editor` | airdrop, gizli tüccar ve paketin alıcısına giden ok; ayrı ayrı açılır. Yöneticilere ışınlanma düğmesi gelir |
| **[Savaş eşyaları](#battle-items)** | `/battleitems` | savaş eşyaları listesi ve tarifleri |
| **[Ölüm sandığı](#death-chest)** | `/mapevents` | programa göre bir PvP arenasında, ilk yetişen alır |
| **[Fareyle harita mağazaları](#server-shop)** | `/ibe editor` | her haritanın `/shop` kategorileri, ürünleri, fiyatları ve para birimleri |
| **[Kendi çıkartmalarınız](#stickers)** | `/ibe editor` | kendi paketleriniz, kendi sözcükleriniz ve 16 renk |
| **[Tuzak: obsidyen küp](#trap)** | `/trap` | tarif ve tuzağın kullanımı |
| **[Tam yedek](#full-backup)** | `/ibe backup` | bütün veritabanı ve bütün dosyalar tek arşivde |
| **[Düzenleyici, sayfa 2](#editor-page-2)** | `/ibe editor` | sezon bileti, etkinlikler, başarımlar, klanlar, kumarhane ve bütün yenilikler |
| **[İlk üçe ödüller](#boss-prizes)** | `/ibe editor` | 1–3. sıralar için para, eşya ve komutlar: boss ve yarışmalar |
| **[Komutlardaki sözcükler](#command-words)** | `/ibe editor` | `%player%`, her yer tutucu ve hazır örnekler |
| **[2. sayfanın her düğmesi](EDITOR.tr.md)** | `/ibe editor` | ne yapar, ilk değer, dosyadaki anahtar |
| **[Her komut](#every-command)** | — | diğer adlar, alt komutlar, izinler |

<a id="work-maps"></a>
### Önce haritaları işaretleyin

Her yeni özellik yalnızca seçtiğiniz haritalarda çalışır. Hiçbir harita işaretli değilse, özellik açık olsa bile hiçbir yerde çalışmaz.

1. `/ibe editor` yazın ve altta “Sonraki sayfa” düğmesine basın.
2. Gereken özelliğe tıklayın, örneğin “Hava yardımı”.
3. “Nerede çalışır” düğmesine basın. Sunucunuzdaki bütün haritaların listesi açılır.
4. Çalışması gereken haritalara tıklayın: işaretlenenlerde onay işareti olur. Hazır, hiçbir şeyi yeniden yüklemek gerekmez.

> [!IMPORTANT]
> Harita, `config.yml` içindeki `world-groups` grubudur. Bir Anarchy'nin normal dünyası, Nether'ı ve End'i hub'ıyla birlikte tek haritadır. Listede bir harita yoksa önce oraya ekleyin.
>
> Henüz harita grubu yok mu (`world-groups: {}`, yeni kurulumdaki gibi)? O zaman listede dünyaların kendisi görünür. Normal dünyanızı işaretleyin, örneğin `world`: Nether ve End dünyası da onunla gelir.

Aynısı dosyada:

```yaml
# plugins/IBEconomy/events/airdrop.yml
maps: [anarchy, anarchy2]
```

**"Nerede çalışır" ile "Hangi dünyada (isteğe bağlı)" arasındaki fark**

| Düğme | Ne gösterir | Ne yapar |
|---|---|---|
| "Nerede çalışır" | haritalar | özelliği **açar**. Hiçbiri seçili değilse hiçbir yerde çalışmaz |
| "Hangi dünyada (isteğe bağlı)" | seçili haritaların gerçek dünyaları: hub, normal dünya, Nether, End | yalnızca hangisinde olacağını söyler. Hiçbir şeyi açmaz |

İkinci düğme airdrop, gizli tüccar, yarışmalar ve kuryede vardır; dokunmak şart değildir. Hiçbir şey seçilmediyse kasa ve tüccar haritanın normal dünyasında belirir, hubda değil. Eklenti hubu dünya klasörünün adındaki `hub`, `lobby` veya `spawn` sözcüğünden tanır. Hubunuzun adı başka mı? "Hangi dünyada (isteğe bağlı)" içinde doğru dünyayı seçin, hata olmaz. Birkaç dünya seçiliyse her seferinde rastgele biri alınır.

**Örnek.** "Anarşi" haritası `anarchy_lobby`, `anarchy` ve `anarchy_nether` dünyalarından oluşur. "Nerede çalışır" içinde "Anarşi"yi seçersiniz. Airdrop `anarchy` dünyasına düşer. Nether'a da düşsün isterseniz "Hangi dünyada (isteğe bağlı)" içinde `anarchy` ve `anarchy_nether` seçin.

<a id="editor-page-2"></a>
### Düzenleyici, sayfa 2

“Sonraki sayfa” düğmesi `/ibe editor` içinde alttadır. Her pencerede aynıdır: simgeye tıklamak değeri değiştirir, sağ tık sayıyı azaltır, Shift + tık — kendinizinkini yazın. Yanlış mı yaptınız? Üstteki saat her şeyi geri alır.

Bu sayfanın her düğmesi, başta ne olduğu ve dosyadaki yeri: **[tam liste](EDITOR.tr.md)**.

<p align="center"><a href="images/gallery/1.6.0-editor.png"><img src="images/gallery/1.6.0-editor.png" alt="Düzenleyicinin 2. sayfası, harita mağazaları ve kurye ayarları" width="800"></a><br><sub>Düzenleyicinin 2. sayfası, harita mağazaları ve kurye ayarları</sub></p>

| Düğme | Ne değişir |
|---|---|
| Sezon bileti | sezon bileti seviyeleri: deneyim, ücretsiz ve ücretli ödüller |
| Ekonomi etkinlikleri | etkinlik günleri ve saatleri, para çarpanları, indirimler, haritalar |
| Başarımlar | hedefler ve ödüller, kendinizinkini ekleyebilirsiniz |
| Çıkartmalar | sohbet ve oyuncu listesindeki çıkartmalar: paketler, fiyatlar, kendi işaretleriniz |
| Güçlendiriciler | güçlendiricinin fiyatı, kaç kat olduğu ve kaç dakika sürdüğü |
| Promosyon kodları | kodlarınız: para, eşya, kaç kez kullanılabileceği |
| Ücretli duyurular | ücretli duyuruların fiyatı ve arası |
| Demirci | tamir ve büyü fiyatları, satılmayanlar |
| İçecekler | içecekler ve vape'ler: etkiler, fiyat, süre |
| Kişisel depo | depo sayfaları ve fiyatları |
| Kumarhane | bahisler ve slot makinelerinin resimleri |
| Klanlar | kurma fiyatı, para, roller, seviyeler, deneyim, görevler, güçlendiriciler, savaşlar, üsler |
| Harita mağazaları | her haritanın `/shop` mağazası: kategoriler, ürünler, fiyatlar, ekipman, kitaplar, iksirler |
| Hava yardımı · Gizli tüccar · Yarışmalar · Boss · Kurye | harita olayları: takvim, yerler, eşyalar ve ödüller. “Şimdi başlat” hemen başlatır, “Durdur” durdurur |
| PvP ve düello arenaları · Bahisli düello · Savaş modu | altın balta, yeni arena, çit, köylüler, bahisler, savaş kuralları |
| Savaş eşyaları | tarifler, süre, yarıçap ve etkiler, tüm eşyalar ve tuzak için haritalar |
| Ölüm sandığı | hangi arenalarda, program, eşyalar ve şanslar |

Bir yeniliği tamamen açmak ya da kapatmak: `/ibe editor` → “Özellikler: açık / kapalı”. Eklentinin bütün özellikleri orada, yeniler de.

<a id="window-looks"></a>
### Yeni pencerelerin kendi görünümü

Arena, düello, olaylar, hava yardımı, gizli tüccar, yarışma, boss ve kurye pencerelerinde başlık ve rengi, kenardaki cam (çerçeve), içteki cam (dolgu) ve camın üstündeki yazılar değiştirilebilir.

Fareyle: `/ibe editor` → “Menüler” → pencere. Ya da özelliğin kartındaki “Pencere görünümü” düğmesi.

Dosyada `game/windows.yml`. Boş `title`, her oyuncunun kendi dilinde gördüğü hazır başlıktır. Kendi başlığınız herkes için aynı olur.

---

<a id="pvp-arena"></a>
## 64. PvP arenaları: `/arena` (1.6.0)

Herkesin herkesle dövüştüğü yer. Her ölümde, oyuncu, boss, yaratık ya da düşme, eşyalar düşer ve toplayanın olur; seviyeler kalır, öldürme için para ödenir. Kimse yanlışlıkla girip çıkamaz.

<p align="center"><a href="images/gallery/1.6.0-arena.png"><img src="images/gallery/1.6.0-arena.png" alt="PvP arenası: kubbeli görünmez çit, giriş ve çıkış köylüleri, skor tablosu ve sıralama" width="800"></a><br><sub>PvP arenası: kubbeli görünmez çit, giriş ve çıkış köylüleri, skor tablosu ve sıralama</sub></p>

**Oyuncu ne görür**

1. Bir köylüye ya da holograma tıklar veya `/arena` yazar. Pencerede haritanın bütün arenaları vardır: içeride kaç dövüşçü olduğu, eşyalara ne olacağı, ödül ve en iyiler.
2. Bir arenaya tıklar ve içeride rastgele bir yerde belirir. İlk 5 saniye korumalıdır: kimse ona vuramaz, o da vuramaz.
3. Sağda kendiliğinden bir tablo çıkar: dövüşçüler, öldürmeler, ölümler, seri, kazanç, sıralamadaki yer.
4. Ölünce hemen dışarıda belirir. Bir oyuncu öldürdüyse eşyalar arenada kalır, oradaki herkes alabilir. Yeniden girebilir.
5. Çıkmak için çıkıştaki köylüye tıklar ya da `/arena leave` yazar ve hemen çıkar. Arena kimseyi kendiliğinden atmaz. Savaş sürerken çıkılamaz. Savaşta oyundan çıkan ölür.

İki tür arena vardır. **PvP arenası** — herkes herkese karşı, giriş serbest. **Düello arenası** — içeride yalnızca iki kişi olur, başkaları giremez; [`/duel`](#duels) içindir. İkisi de çitle çevrilebilir.

Harita menüsündeki "PvP arenası" düğmesi `/arena` ile aynı pencereyi açar. Henüz arena yoksa, böyle bir warp varsa `/warp pvp` çalıştırır. O da yoksa oyuncu PvP'nin henüz ayarlanmadığını görür.

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#arenas).

<a id="arena-make"></a>
### Bir dakikada arena yapmak

1. Dövüş için bir yer yapın ya da hazır bir yer seçin. Orada durun.
2. `/ibe editor` → “Sonraki sayfa” → “PvP ve düello arenaları” → “Altın baltayı al”. Bu, eklentinin altın baltasıdır; sıradan altın balta olmaz.
3. Yuvarlak arena: ortadaki bloğa sol tık, kenardaki bir bloğa sağ tık. Dikdörtgen: karşılıklı iki köşe.
4. Aynı pencereye dönün, “Yeni PvP arenası” ya da “Yeni düello arenası” düğmesine basın ve şekli seçin. WorldGuard bölgesini eklenti kendisi oluşturur, harita kendiliğinden işaretlenir.
5. Listede arenayı açın ve “Arenayı çevir” düğmesine basın. Eklenti sınıra ve üste görünmez bloklar koyar — yalnızca hava olan yere, duvarlarınıza dokunmaz. Aynı düğme çiti kaldırır.
6. “Köylü koy” → “Köylü: giriş”: dışarıda, girişin olacağı yerde durun ve tıklayın. Sonra “Köylü: çıkış” — o içeriye, kenara yakın konur.
7. Kendiniz girip deneyin. Öldürme ödülü arenanın kartından değişir.

<p align="center"><a href="images/gallery/1.6.0-arena-editor.png"><img src="images/gallery/1.6.0-arena-editor.png" alt="Düzenleyicide arenalar: liste, PvP arenasının ve düello arenasının düğmeleri" width="800"></a><br><sub>Düzenleyicide arenalar: liste, PvP arenasının ve düello arenasının düğmeleri</sub></p>

> [!TIP]
> Eski arenalı bir WorldGuard bölgeniz mi var? Aynı yeri baltayla işaretleyin ve eklentinin arenasını oluşturun. Onun bölgesinin önceliği 15'tir ve eskisine üstün gelir. Eskisininki daha yüksekse karttaki “WorldGuard bölgesinin önceliği” değerini artırın.

Yükseklik: arena işaretlenen iki blok arasını ve üstte biraz payı alır. Oyuncular daha yükseğe zıplıyorsa ikinci noktayı daha yukarıda tıklayın.

WorldGuard şart değildir: o yoksa arenanın bloklarını eklenti kendisi korur.

<a id="arena-settings"></a>
### Arenanın bütün düğmeleri

Listede arenaya tıklamak kartını açar. İçeride dövüşülürken bile istediğiniz an değiştirebilirsiniz.

| Düğme | Ne yapar |
|---|---|
| Oraya ışınlan · Sınırı göster | sizi ortaya götürür; sınırı 15 saniye parçacıklarla gösterir, yalnızca siz görürsünüz |
| Arenayı çevir | çevrede ve üstte görünmez bloklar, ikinci tık yalnızca onları kaldırır |
| Çitin tavanı · Kubbenin yüksekliği | düz tavan duvarların yüksekliğindedir. Kubbe duvarların üstünden başlar ve ortaya doğru yumuşakça yükselir: duvarlar 85'e kadar, kubbe yüksekliği 16 — ortada 101. 0 — yükseklik kendiliğinden hesaplanır. Hazır çit birkaç saniyede kendiliğinden yeniden kurulur |
| Yeri yeniden işaretle | hazır arena için altın baltanın yeni noktaları; önce eski çiti kaldırın |
| Çıkış yeri | oyuncunun çıkınca ve ölünce gideceği yer: sizin durduğunuz yer ya da geldiği yer |
| Nerede belirir | içeride rastgele bir yerde ya da işaretlediğiniz noktalarda |
| Girişte koruma, saniye | arenaya yeni girene kaç saniye vurulamaz; 0 — koruma yok |
| Ölünce eşyalar kalır · Ölünce seviyeler kalır | `keep-items`: kapalı — eşyalar öldürenindir, açık — her zaman kalır; `keep-levels`: seviyeler için aynısı |
| Giriş ücreti | 0 — ücretsiz; para hazineye gider |
| Neler serbest | inciler, elmalar, iksirler, içecekler, totemler, kalkanlar, yaylar, kristaller, üç dişli mızraklar, topuzlar, oltalar. Koro meyvesi, elitra ve uçuş başta yasaktır |
| Diğer yasak eşyalar | istediğiniz eşyalar, örneğin `NETHERITE_*` ya da `FIREWORK_ROCKET` |
| Arenada yasak komutlar | savaş yokken bile arenada çalışmaz: ev (`sethome`), arkadaş çağırma (`tpa`, `tpahere`), `back`, `fly`, `god`, `heal`, `feed`, tamir. Liste değiştirilebilir; `sethome`, `/cmi sethome` komutunu da kapatır. Arenaların ortak ayarlarında |
| Yalnızca girişten | yürüyerek girilmez, yalnızca girişten |
| `reward` | öldürme ödülü: para, başka para birimi, eşya, komut |
| Aynı kurban, günde kaç kez · Aynı IP'yi say | hileye karşı koruma: aynı kurban günde 10 kez sayılır, aynı adresten oyuncular hiç sayılmaz |

<a id="arena-help"></a>
**Bir şey yolunda değilse**

| Ne görünüyor | Ne yapmalı |
|---|---|
| Çit var mı, görünmüyor | Arenayı açın → **Sınırı göster**. Ya da `/gamemode creative` yazın, ana elinize bir bariyer (`/minecraft:give @s barrier`) alın ve yaklaşın: görünmez bloklar görünür |
| Oyuncular üstten çıkıyor | **Arenayı çevir** düğmesine tıklayın. **Çitin tavanı** düğmesi de oradadır: düz ya da kubbe. Arena çok mu alçak? Yeri ikinci noktayı daha yukarıda seçerek yeniden işaretleyin |
| Oyuncular birbirine vuramıyor | Girişten sonraki ilk 5 saniye koruma vardır. Boss yaşarken herkes yalnızca onunla dövüşür: bossun ortak ayarlarında `no-pvp: true` |
| Boss ya da ölüm sandığı gelmiyor | Yalnızca PvP arenalarına gelirler, düello arenalarına gelmezler. Hangi arenaların işaretli olduğuna ve dünyanın zorluğuna bakın: barışçılda mob yoktur |

<a id="arena-board"></a>
### Arena tablosu ve TAB

Tablo oyuncu girince çıkar, ayrılınca kaybolur: önceki kendiliğinden döner. TAB varsa bu sürede yerini bizimkine bırakır. Hiçbir ayar gerekmez.

Satırlar, başlık ve düello için ayrı görünüm “PvP ve düello arenaları” → “Genel ayarlar” içinde ya da dosyada değişir. Altta `server-site` adresi durur.

**Düello tablosu (1.6.2):** rakip ve kalpleri, senin ve onun pingi, bahis ve bitmesine ne kadar kaldığı. Satırlar: `board.duel-lines`; yeni değerler: `%enemy_hearts%`, `%ping%`, `%enemy_ping%`.

```yaml
# plugins/IBEconomy/pvp/arenas.yml
board:
  enabled: true
  mode: own            # own · off
```

Tabloyu TAB çizsin mi istiyorsunuz? `mode: off` yapın ve TAB'a iki tablo ekleyin. Sıradan tablonun ÜSTÜNDE olmalılar: TAB uyan ilk tabloyu gösterir.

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

Bu yer tutucular PlaceholderAPI kullanan her eklentide çalışır: sohbette, oyuncu listesinde, hologramlarda. Arena dışında boştur.

<a id="arena-tops"></a>
### Sıralama, hologramlar ve heykeller

Arenadaki öldürmeler hem genel sıralamaya (`/tops kills`) hem arenanın kendi sıralamasına (`/tops arena`) sayılır. Gün, hafta, wipe ve tüm zamanlar için sıralama vardır.

```
/arena top                         # en iyi dövüşçüler: tık dönemi değiştirir
/ibholo create a1 arena-top        # sıralama hologramı, sayfaları çevirir
/ibholo create a2 arena-top-week   # yalnızca hafta; arena-top-day ve arena-top-all da var
/ibholo create a3 arena-enter      # giriş hologramı: tık arenaları açar
/ibstatue podium arena top:arena   # en iyi üç dövüşçünün kürsüsü
/ibholo create a4 duels-top
/ibstatue podium duels top:duels
```

Hepsi fareyle de olur: `/ibe editor` → “Hologram ya da düğme koy”, “Tüccar koy”, “Sıralama heykelleri koy”. Herhangi bir yazıyı sonra her zamanki gibi değiştirin: üstüne Shift + sağ tık. Eski sürümden mi güncellediniz ve `/tops` içinde arena sekmesi mi istiyorsunuz? `game/tops.yml` dosyasında `kinds` içine `arena` yazın.

**Bir şey yolunda değilse**

| Görünen | Yapılacak |
|---|---|
| `/arena` “Bu henüz hiçbir haritada açık değil.” yazıyor | Haritayı işaretleyin: “PvP ve düello arenaları” → “Genel ayarlar” → “Nerede çalışır” |
| Oyuncular birbirine vuramıyor | `server.properties` içinde `pvp=true` olmalı. Önceliği daha yüksek ve `pvp deny` olan başka bir WorldGuard bölgesi var mı bakın. Klanlarda öyle ayarlıysa aynı klanın üyeleri birbirine vurmaz |
| Öldürme sayılmadı | Aynı kurban günde 10 kereden fazla ya da oyuncular aynı adresten: sohbet bunu yazar |
| Biri çitin içinden geçti | Arena çitten sonra değişti. Çiti kaldırıp yeniden koyun |
| Tablo yanıp sönüyor | İki eklenti aynı anda çiziyor. Birini bırakın: `mode: own` ya da TAB satırları |

---

<a id="duels"></a>
## 65. Bahisli düellolar: `/duel` (1.6.0)

Bir oyuncu diğerine meydan okur ve **üç düellodan** birini seçer: sunucu kitleriyle, parasına ya da her şeyine. İkisi de kabul eder, bahisler ikisinden de alınır, kazanan bankayı alır. Bahis 0 da olabilir.

<p align="center"><a href="images/gallery/1.6.0-duels.png"><img src="images/gallery/1.6.0-duels.png" alt="Düellolar: kubbe altında arena, köylü, dövüşün başlangıcı, skor tablosu ve pencere" width="800"></a><br><sub>Düellolar: kubbe altında arena, köylü, dövüşün başlangıcı, skor tablosu ve pencere</sub></p>

Vazgeçtin mi? Kimse vurmadıysa arenadaki "Çıkış" köylüsü veya `/arena leave` düelloyu iptal eder: 5 saniye sonra (`leave-seconds`) bahisler ikinize de döner, hareket edebilirsin. İlk vuruştan sonra çıkış yok. Arenayı ve tabloyu tek başına görmek için: `/duel test` veya arena kartındaki dürbün.

Düello süresi `max-minutes`: başta 5, `0` — biri kazanana kadar, tabloda da böyle yazar. `idle-minutes` dakika (2) boyunca kimse vurmazsa berabere olur: bahisler döner, arena boşalır. 30 saniye önce uyarı gelir. Hepsi `/ibe editor` → 2. sayfa → «Bahisli düello» içinde.

**Nasıl olur**

1. `/duel` oyuncu kafalarının olduğu bir pencere açar. Bir kafaya tıklayın ve üç düellodan birini seçin; bahis de orada ayarlanır, `0` bahissiz demektir. Daha hızlısı: `/duel Steve para 5000`.
2. Rakip sohbette “kabul” ve “ret” düğmelerini görür. 60 saniyesi vardır. Komutla da olur: `/duel accept` ya da `/duel deny`.
3. İkisi de düello arenasına götürülür, 5 saniye geri sayım ve dövüş başlar.
4. Kazanan parayı alır, ikisi de durdukları yere döner.

| Nasıl bitti | Bahislere ne olur |
|---|---|
| Rakibi düellocu kendisi öldürdü | Hazineye giden %5 dışında hepsini alır |
| Arenada başka oyuncular var | Düellocuları yaralayamazlar, düellocular da onları: ne kılıçla, ne okla, ne iksirle, ne kristalle. Ötekiler kendi aralarında her zamanki gibi dövüşür |
| Süre bitti (5 dakika) | Berabere, iki bahis de geri döner |
| Oyuncu oyundan çıktı | Kaybetti, para rakibin |
| Atılma ya da sunucunun yeniden başlaması | İki bahis de geri döner |

**Nasıl açılır**

1. Arena yapın: “PvP ve düello arenaları” → “Yeni düello arenası” — [adım adım](#arena-make). Çok düello olacaksa iki tane yapın: bir arenada bir çift dövüşür.
2. “Bahisli düello” → “Nerede çalışır” → haritayı işaretleyin.
3. Köylü koyun: “Köylü: düello”. Şart değil, `/duel` onsuz da çalışır.

Düello arenası yoksa çift, normal PvP arenasında diğerlerinin arasında dövüşür. İstemiyor musun? `on-common-arena` ayarını kapat.

```yaml
# plugins/IBEconomy/pvp/duels.yml
maps: [anarchy]
currency: ""            # boş — haritanın parası, rubies de olur
min-stake: 0
max-stake: 100000
tax-percent: 5          # hazineye giden pay
modes: {kit: true, money: true, all: true}
kit-reward: 0
kit-reward-per-day: 10
accept-seconds: 60
start-seconds: 5
max-minutes: 5
on-common-arena: true   # düello arenası yoksa sıradan arenada
allow-same-ip: false
protect: true           # yabancılar düellocuları yaralayamaz; false — yaralar, öldürürse bahisler döner
```

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#duels).

<a id="duel-modes"></a>
### Üç tür düello (1.6.2)

<p align="center"><a href="images/gallery/1.6.2-duel-modes.png"><img src="images/gallery/1.6.2-duel-modes.png" alt="Üç düello türü ve dövüş tablosu" width="800"></a><br><sub>Üç düello türü ve dövüş tablosu</sub></p>

| Düello | Neyle dövüşülür | Kaybeden ne kaybeder |
|---|---|---|
| **Sunucu kitleriyle** | ikisi de aynı kiti alır; kendi eşyaları saklanır ve dövüşten sonra geri gelir | yalnızca bahsi |
| **Parasına** | kendi eşyaları; envanter ikisinde de kalır | bahsi ve dövüşte harcadıklarını: elma, iksir, ok |
| **Her şeyine** | kendi eşyaları | bahsi ve tüm envanteri: yere düşer, kazanan toplar |

Rakibi `/duel` penceresinden, düello köylüsünden ya da hologramdan seç (`/ibholo set <hologram> click duel`), üç düellonun penceresi açılır. Komutla daha hızlıdır, `Tab` her kelimeyi oyuncunun dilinde önerir:

```
/duel Steve                      # üç düellodan birini seç
/duel Steve kitler kılıççı       # sunucu kiti, bahissiz
/duel Steve kitler kılıççı 1000  # aynı kit ve kişi başı 1000
/duel Steve para 1000            # kendi eşyaları, ikisinde de kalır
/duel Steve hepsi 1000           # para ve tüm envanter
/duel Steve hepsi 0              # yalnızca envanter, parasız
```

- `kit`, `money` ve `all` kelimeleri her dilde çalışır.
- **Dövüş sırasında oyundan çıkan kaybeder.** Zafer ve bahisler rakibe gider. Kitli ve parasına düelloda çıkanın envanteri onda kalır, her şeyine düelloda yere düşer.
- Her şeyine düelloda kazananın eşyaları toplamak için 10 saniyesi (`return-seconds`) var, sonra geri döner.
- Düellolardan biri gereksiz mi? `/ibe editor` → 2. sayfa → düellolar: kapat. Tek tür kalırsa seçim penceresi çıkmaz.
- Arenanın eşyaları koruyan düğmesi normal dövüşler içindir: düellonun kendi kuralı var.

<a id="duel-kits"></a>
### Düello kitleri: hazır ve kendi kitlerin (1.6.2)

Beş kit hazır: **Kılıççı**, **Baltacı** (kalkan ve arbalet), **Okçu**, **İksirler** (güç, hız, şifa) ve **Netherit** (totemler ve büyülü elmalar). Kit yalnızca dövüş sırasında vardır: atılamaz, sandığa konamaz, satılamaz ve dövüş bitince kaybolur. Kendi eşyaların, tecrüben ve etkilerin geri gelir, sunucu dövüşün ortasında çökse bile. Her hazır kitte fırlatılabilir Güç II, Hız II ve Ateşe Dayanıklılık iksirleri (bir yuvada 99'ar adet) ve 3 yığın ender incisi (48) vardır.

**Kendi kitini yap**

1. Eşyaları envanterine dövüşte olması gerektiği gibi yerleştir: zırh giyili, kalkan ya da totem ikinci elde, kılıç, iksir ve yemek yerinde.
2. `/ibe editor` → 2. sayfa → düellolar → "Düello kitleri". Hazır bir kite tıkla ya da yenisini ekle.
3. "Envanterimi kit olarak kaydet" düğmesine **Shift+tık**. Eşyaların sende kalır.
4. Adı, simgeyi ve istersen tüm dövüş boyunca etkileri ayarla. İzin, kiti yalnızca seçilenlere açar, örneğin `group.vip`.
5. Arkadaşını çağır: `/duel Steve kitler`.

Hazır kiti değiştirmek için: "Kiti al", düzenle ve yeniden kaydet.

**Miktarlar ve eşyalar fareyle.** Kitin kartını açın ve içeriği gösteren kitaba tıklayın. Pencere kiti yuvalara göre gösterir: üstte zırh ve ikinci el, altta hızlı erişim çubuğu.

- Eşyaya tık: bir fazla. Sağ tık: bir eksik. Shift ile: 16'şar. 0 olunca kitten çıkar.
- Bir yuvaya 99'a kadar sığar, iksirler de. Zırh ve silahlar her zaman tek tek.
- Aşağıda kendi envanterinizdeki bir eşyaya tık: kopyası kite eklenir, sizinki sizde kalır.

<p align="center"><a href="images/gallery/1.6.2-duel-kit.png"><img src="images/gallery/1.6.2-duel-kit.png" alt="Kitin içindekiler: tık — bir fazla, sağ tık — bir eksik" width="420"></a><br><sub>Kitin içindekiler: tık — bir fazla, sağ tık — bir eksik</sub></p>

Kitle zafer için **sunucu ödülü** başta kapalıdır. "Kitle zafer ödülü" tutarı belirler, "Günde en çok ödül" 10'dur, böylece iki arkadaş para basamaz.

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
## 66. Savaş modu: `/pvpmode` (1.6.0)

Bir oyuncuya vuruldu: ikisi için de 15 saniyelik savaş başlar. Sürdüğü sürece komutla kaçılamaz, oyundan çıkan ölür ve eşyaları düşer. Her yeni vuruş sayımı baştan başlatır.

**Savaşta ne olur**

- Mesajlar dışında komutlar çalışmaz: `/msg`, `/r`, `/tell`, `/w`, `/pm`. Kendi komutlarınızı “İzinli komutlar” içine ekleyin.
- Eklentinin ışınlanmaları (spawn, hub, ev, klan üsleri, dükkanlar) da savaşın bitmesini bekler.
- Uçuş kapanır. Çubuğun üstünde süre akar, yukarıda rakibin canı görünür.
- Başka kimseyle dövüşmüyorsanız öldürmeden sonra savaş hemen biter.
- Atılma ve sunucunun yeniden başlaması kaçış sayılmaz: oyuncu ölmez.

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#combat).

<a id="replace-deluxecombat"></a>
### DeluxeCombat yerine geçirmek

Sunucuda DeluxeCombat, CombatLogX, PvPManager ya da benzeri bir eklenti olduğu sürece bizim savaş modumuz susar ve hiçbir şeye dokunmaz. İkisi birbirini engellemez.

1. Sunucuyu kapatın ve DeluxeCombat dosyasını `plugins` klasöründen çıkarın. Ayar klasörü kalabilir.
2. Sunucuyu açın. `/ibe editor` → “Sonraki sayfa” → “Savaş modu” → “Nerede çalışır” → PvP'nin serbest olduğu haritaları işaretleyin.
3. İkinci bir oyuncu çağırıp vurun: çubuğun üstünde süre akmalı. `/spawn` deneyin — izin vermez. Sıradan bir oyuncuyla deneyin, yöneticinin komutları savaşta çalışır.
4. Savaş sırasında oyundan çıkıp geri girin: öldünüz, eşyalar yerde.

Eklentinin PvP arenalarında savaş modu, hiçbir harita işaretli olmasa bile her zaman çalışır.

### Ayarlar

| Ayar | Nedir |
|---|---|
| `seconds` | savaşın kaç saniye sürdüğü |
| `block-commands` · `allowed-commands` | komutları yasaklamak; hangilerine izin var |
| `no-flight` · `no-elytra` | uçuşu kapatmak; elitrayı yasaklamak |
| `action-bar` · `health-bar` | çubuğun üstünde süre; vuruşundan sonra `hit-seconds` saniye: isim, kalpler ve hasar, `Steve ❤❤❤❤❤ (-3.5)` |
| `top-bar` | rakibin canı üstte çubuk olarak da; başta kapalı, üst kısım boss için |
| `quit-is-death` | savaşta çıktı — öldü |
| `kill-messages` · `messages` | kendi öldürme mesajlarınız: `%killer%`, `%victim%`, `%weapon%`, `%health%` |
| `newbie-minutes` | yeni oyuncuya ilk 30 oyun dakikasında vurulamaz; korumayı `/pvpmode on` ile kendisi kaldırır; 0 — kapalı |
| `cooldowns` | büyülü elmalar arasında 20 saniye, altın elmalar arasında bekleme yok; boss savaşında bekleme yok (`at-boss`) |
| `toggle.enabled` | oyuncu PvP'yi kendisi için `/pvpmode off` ile kapatır. Kapalıdır, `ibeconomy.pvp.toggle` izni de gerekir |
| `enchanted-apple-recipe` | büyülü altın elma tarifi: bir elma ve 8 altın blok. Oyunda böyle bir tarif yoktur, bu yüzden başta kapalıdır |

Tek başına `/pvpmode`, oyuncuya savaşta olup olmadığını ve ne kadar yeni oyuncu koruması kaldığını gösterir.

<a id="trap"></a>
### Tuzak: obsidyen küp: `/trap` (1.6.0)

Dövüş için bir eşya. Sağ tıklayınca oyuncunun çevresinde kapalı bir obsidyen küp oluşur: duvarlar, çatı ve zemin. 10 saniye durur, kimse kıramaz, patlatamaz, itemez. Sonra kaybolur ve her blok yerine döner, sunucu bu arada çökse bile. Her kullanım bir tuzak harcar, sonraki 30 saniye sonra çalışır.

**Nasıl üretilir:** ortada netherit parçası, üstünde ve altında elmas blokları, solda ve sağda ender incileri, dört köşede obsidyen. Oyuncular tarifi `/trap` ile görür.

```text
[obsidian]     [diamond block]    [obsidian]
[ender pearl]  [netherite scrap]  [ender pearl]
[obsidian]     [diamond block]    [obsidian]
```

1. Açmak: `/ibe editor` → 2. sayfa → «Savaş eşyaları» → «Genel ayarlar» → «Nerede çalışır» → haritayı seçin. Diğer haritalarda üretilemez, satın alınamaz, kullanılamaz.
2. Seçili haritaların bağış mağazasında da 50 yakuta satılır. Fiyat `/ibe editor` → Menüler → Bağış mağazası içinde değişir. Vermek için: `/trap give Steve 4`.
3. Kendi tarifiniz: «Savaş eşyaları» → «Tuzak» → «Tarif». Bir hücreye, sonra envanterinizdeki eşyaya tıklayın. Süre, bekleme, boyut ve küpün bloğu da orada.

Oyuncu özellerinde çalışır ve her şey eski haline döner. PvP arenalarında ve düellolarda da çalışır, duvardan biraz uzakta. WorldGuard bölgesinin dövüşü yasakladığı yerlerde (spawn) çalışmaz. Sandık, yatak ve kapılara dokunmaz.

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#trap).

<a id="battle-items"></a>
### Savaş eşyaları: `/battleitems` (1.6.0)

Yalnızca üç yolla alınır: üreterek, bağış mağazasından yakutla veya açık artırmada oyunculardan. `/shop`, borsa ve airdrop'larda yoktur. Oyuncular bunları birbirine yalnızca açık artırmada satar; alıcı (`/sell`, `/buyer`) asla almaz. Ayar: «Yalnızca açık artırmada satış». Oyuncular tarifleri bu komut olmadan da bulur: `/ibmenu` → «Savaş eşyaları: tarifler».

<p align="center"><a href="images/gallery/1.6.0-battle-items.png"><img src="images/gallery/1.6.0-battle-items.png" alt="Savaş eşyaları: hologram, pencere, tuzak ve tarifi, bağış mağazası" width="800"></a><br><sub>Savaş eşyaları: hologram, pencere, tuzak ve tarifi, bağış mağazası</sub></p>

| Eşya | Ne yapar | Köşeler | Üst ve alt | Sol ve sağ | Orta | Yakut |
|---|---|---|---|---|---|---|
| Şaşkınlık | 10 blok içindeki düşmanlar körlük, mide bulantısı ve zayıflık alır | amethyst shard | fermented spider eye | diamond | ender eye | 40 |
| Açığa çıkaran toz | 15 blok içindeki düşmanlar görünmezliğini kaybeder ve 15 sn duvarların ardından görünür | glowstone dust | gold block | diamond | sugar | 30 |
| Kutsal aura | sizden ve 5 blok içindeki klan arkadaşlarından kötü etkileri alır; yenilenme, direnç ve hız verir | gold block | ghast tear | diamond | phantom membrane | 60 |
| Ateş hortumu | 8 blok içindeki düşmanlar 8 sn yanar, bloklar yanmaz | blaze rod | magma cream | diamond | fire charge | 40 |
| Donduran kar topu | fırlatın: düştüğü yerin 3 blok çevresindeki düşmanlar 3 sn kıpırdayamaz | blue ice | diamond | packed ice | snowball | 45 |
| Güç Tılsımı | +2 hasar, −4 can | diamond block | netherite ingot | blaze rod | totem of undying | 400 |
| Titan Tılsımı | +3 zırh, +2 zırh sertliği, −10% hız | obsidian | netherite ingot | diamond block | totem of undying | 450 |
| Rüzgâr Tılsımı | −2 zırh, +15% hız | phantom membrane | netherite ingot | rabbit foot | totem of undying | 350 |
| Yaşam Küresi | −1 hasar, +4 can | gold block | enchanted golden apple | diamond block | heart of the sea | 500 |
| Öfke Küresi | +3 hasar, −3 zırh, +10% saldırı hızı | blaze rod | wither skeleton skull | netherite ingot | heart of the sea | 600 |
| Uçurum Küresi | +2 hasar, +2 can, +2 zırh, −15% saldırı hızı | echo shard | nether star | netherite ingot | heart of the sea | 900 |

Tılsımlar ve küreler sol elde tutulur (F tuşu), orada oldukça çalışır; aynı anda bir tane.

1. Açmak: `/ibe editor` → 2. sayfa → «Savaş eşyaları» → «Genel ayarlar» → «Nerede çalışır» → haritayı seçin. Tuzak da orada çalışır.
2. Her eşya orada ayrı açılır: tarif hücre hücre, süre, yarıçap, etkiler, tılsımın verdikleri. Değişiklik dağıtılmış eşyalarda da geçerlidir. «Ekle» yeni tılsım oluşturur. Fiyatlar: `/ibe editor` → Menüler → Bağış mağazası → battle.

Klan arkadaşlarına, korunan yenilere ve başkasının düellosundakilere zarar vermez. PvP arenalarında ve düellolarda eşyalar ve tuzak hemen çalışır, arena başka haritada olsa bile; yasaklamak için arena kartında «Savaş eşyaları» seçeneğini kapatın. `pvp: deny` olan spawn'da çalışmaz.

**Nasıl kullanılır**

| Elde ne var | Neye basılır |
|---|---|
| Şaşkınlık, Açığa çıkaran toz, Kutsal aura, Ateş hortumu | sağ tık — hemen çevrenizde etki eder |
| Donduran kar topu | sağ tık — fırlatın |
| Tılsımlar ve küreler | hiçbir şeye: sol ele alın (F tuşu), orada durdukça çalışır |
| Tuzak | sağ tık — küp sizin ve yakındakilerin çevresinde büyür |

**Eşya yoksa ya da çalışmıyorsa**

| Ne görünüyor | Ne yapmalı |
|---|---|
| Bağış mağazasında "Savaş eşyaları" düğmesi yok | Harita seçili değil: "Savaş eşyaları" → "Genel ayarlar" → "Nerede çalışır". Haritanın kendisinde bakın: ortak hubun kendi bağış mağazası yoktur |
| Düğme var ama bir eşya yok | Kapalıdır: "Savaş eşyaları" içinde açıp etkinleştirin |
| Eşya üretilemiyor | Başka bir haritadasınız ya da tarifi kartında kapalı |
| "Burada dövüşülemez" | `pvp: deny` olan bir WorldGuard bölgesi, genelde spawn. İzin vermek için: "Genel ayarlar" → dövüşün yasak olduğu yerler |

Tuzak da orada ayarlanır, listede ilk sıradadır. Haritalar tüm eşyalar ve tuzak için bir kez seçilir. Karttaki "Kendine bir tane al" düğmesi denemek için bir eşya verir.

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#battle).

---

<a id="airdrop"></a>
## 67. Olaylar: hava yardımı (1.6.0)

İki saatte bir gökten eşya dolu bir sandık düşer. Sekiz tür var: normal “Airdrop”, “Savaş airdrop'u”, “Hazine airdrop'u”, “Büyülü airdrop” ve nadir “Efsanevi airdrop”. Bir de üç seviyeli mistik sandık: normal, zengin ve seçkin. Her birinin kendi sandığı ve eşyaları vardır, aynısı art arda iki kez düşmez. Sohbet koordinatları yazar, sandığın üstünde ışık ve sayaç vardır. 5 dakika sonra açılır ve eşyaları yetişen alır. Sonra sandık kaybolur, yer eskisi gibi olur.

<p align="center"><a href="images/gallery/1.6.0-airdrop-trader.png"><img src="images/gallery/1.6.0-airdrop-trader.png" alt="Açılmış bir airdrop ve içindekiler, gizli tüccar ve malları" width="700"></a><br><sub>Açılmış bir airdrop ve içindekiler, gizli tüccar ve malları</sub></p>

Sandık suya, başkasının özel arazisine ve bölgelere düşmez.

**Bir dakikada açmak**

1. `/ibe editor` → “Sonraki sayfa” → “Hava yardımı” → “Nerede çalışır” → haritayı işaretleyin.
2. Bir türe tıklayıp eşyaları koyun: envanterinizdeki eşyaya tıklayınca büyüleri ve adıyla listeye eklenir. Her eşyanın kendi şansı vardır, sandıkta her zaman en az beş farklı eşya olur. Ad, sandık bloğu ve ne sıklıkla düştüğü de orada değişir; türler eklenebilir, kopyalanabilir, silinebilir. Birini başlatmak için: `/mapevents start airdrop anarchy war`.
3. Hemen görmek için “Şimdi başlat” düğmesine basın. “Durdur” kaldırır.
4. Sonra kendiliğinden gelir. `/mapevents` penceresi oyunculara şu an ne olduğunu ve sıradakinin zamanını gösterir.

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#airdrop).

<a id="event-schedule"></a>
### Takvim: hava yardımı, tüccar, yarışmalar ve boss için aynı

Her olayın kendi ayarları vardır ama hepsi aynı şekilde kuruludur:

<p align="center"><a href="images/gallery/1.6.0-events.png"><img src="images/gallery/1.6.0-events.png" alt="Etkinlikler: haritanın hologramı, airdrop, yarışma ve gizli tüccar ayarları, yarışma çubuğu" width="800"></a><br><sub>Etkinlikler: haritanın hologramı, airdrop, yarışma ve gizli tüccar ayarları, yarışma çubuğu</sub></p>

| Ayar | Nedir |
|---|---|
| `schedule` | kendiliğinden gelmek; `false` — yalnızca yönetici düğmesi ve komutuyla |
| `every-minutes` · `spread-minutes` | kaç dakikada bir ve kimse saati tahmin etmesin diye rastgele ne kadar ekleneceği |
| `min-players` | haritada kaç oyuncu olması gerektiği; az ise olay bekler |
| `days` · `from` · `to` | haftanın günleri ve sunucu saatine göre saatler; boş — her gün |
| `worlds` | haritanın hangi dünyalarında (klasör adları); boş — airdrop ve tüccar için normal dünya, yarışmalar için tüm dünyalar |

```
/mapevents                              # haritanın olaylar penceresi
/mapevents start airdrop anarchy        # bu haritada şimdi başlat
/mapevents stop airdrop anarchy         # durdur
/ibholo create e1 map-events            # bütün olayların hologramı
/ibholo create e2 airdrop               # yalnızca hava yardımının hologramı
/ibtrader create e3 event-keeper        # olaylar penceresini açan köylü
```

**Hangi köylüyü koymalı.** Airdrop, gizli tüccar, yarışmalar, boss ve ölüm sandığının **tek ortak köylüsü** vardır: "Köylü: etkinlikler". Düğme her etkinliğin ayarında bulunur ama hep aynı köylüyü koyar, harita başına bir tane yeter. Bu haritada açık olan etkinlikleri gösterir: şu an ne var ve sıradaki ne zaman. Airdrop, tüccar ve sandığın kendisi köylü olmadan belirir. Yalnızca arenanın (giriş ve çıkış), düelloların ve kuryenin kendi köylüsü vardır.

| Ne görünüyor | Ne yapmalı |
|---|---|
| Pencerede bazı etkinlikler yok | Bu haritada seçili değiller: etkinliği açın → "Nerede çalışır". Boss ve ölüm sandığı haritayla değil, arenayla açılır |
| Etkinlik kendiliğinden gelmiyor | Az oyuncu (`min-players`), yanlış saat ya da `schedule: false`. Hemen denemek için: "Şimdi başlat" |
| Kasa çok uzağa düştü | `max-distance` değerini azaltın ya da `open-after-seconds` değerini artırın |
| Airdrop huba düştü | "Hangi dünyada (isteğe bağlı)" içinde haritanın normal dünyasını seçin |

<a id="event-compass"></a>
### Pusula ve yöneticiler için ışınlanma

**Pusula**, ekranın üstündeki bir çubuktur: yere giden ok, metre ve süre. Oyuncu döndükçe ok hareket eder. Her işlev için ayrı ayrı açılıp kapatılır:

| İşlev | Başlangıçta | Ne değişir |
|---|---|---|
| Airdrop | kapalı | açarsanız haritadaki herkes sandığa giden yolu görür, `tell-place: false` olsa bile |
| Gizli tüccar | kapalı | açarsanız onu ipucuyla aramak gerekmez, ok doğrudan ona götürür |
| Kurye | açık | kapatırsanız oyuncu çubuk yerine alıcının koordinatlarını sohbette alır |

**1.6.2'den beri ekranın üstündeki etkinlik çubukları başta kapalıdır**, güncellenen sunucularda da: aynı anda birkaç etkinlik ekranı kapatıyordu. Oyuncular etkinlikleri sohbette, etkinlik hologramında, etkinlik köylüsünde ve `/mapevents` içinde görür. Çubuk ister misiniz? Airdrop ve gizli tüccar: `compass`; yarışmalar: "Üstte çubuk" (`events/contests.yml` içinde `boss-bar`). Açarsanız açık kalır.

**Nereden değiştirilir:** `/ibe editor` → sonraki sayfa → airdrop (ortak ayarlar), gizli tüccar (ayarlar) ya da kurye → **"Ekranın üstünde pusula"**. Bir tık açar, bir tık daha kapatır. Sandık çoktan düşmüş olsa bile hemen çalışır. Çubuğun rengi yanındadır.

```yaml
# plugins/IBEconomy/events/airdrop.yml · secret-trader.yml · courier.yml
compass: true
bar-color: YELLOW
admin-teleport: true
```

**Yöneticiler için ışınlanma.** Airdrop düştüğünde, gizli tüccar geldiğinde ya da bir paketin alıcısı belirdiğinde yöneticiler sohbette **`[Işınlan]`** düğmeli bir satır alır. Oyuncular bunu görmez.

<p align="center"><a href="images/gallery/1.6.0-teleport.png"><img src="images/gallery/1.6.0-teleport.png" alt="Yalnızca yöneticilerin gördüğü ışınlanma düğmesi" width="560"></a><br><sub>Yalnızca yöneticilerin gördüğü ışınlanma düğmesi</sub></p>

- Sizi yaklaşık 10 blok uzakta, güvenli zemine, yere bakacak şekilde koyar. Böylece paket kendiliğinden teslim olmaz; etrafa bakabilir, denetleyebilir ya da görüntü alabilirsiniz.
- Paketi kendiniz taşıyorsanız bu düğme onu kaybettirmez. Sıradan ışınlanma kaybettirir.
- Komutla aynısı: `/mapevents tp airdrop anarchy`, `/mapevents tp trader anarchy`, `/mapevents tp courier Steve`.
- Sohbette çok mu satır var? Aynı ayarlarda **"Yöneticilere ışınlanma düğmesi"** seçeneğini her işlev için ayrı ayrı kapatın.
- İzin `ibeconomy.mapevents.admin`; operatörlerde vardır.
- Boss ve ölüm sandığı için bu düğme yoktur: onlar her zaman arenadadır.

### Hava yardımı ayarları

| Ayar | Nedir |
|---|---|
| `min-distance` · `max-distance` | dünyanın spawn'ından kaç blok uzağa düştüğü |
| `open-after-seconds` · `stay-minutes` | ne zaman açıldığı ve ne kadar açık kaldığı |
| `tell-place` · `beam` | koordinatları sohbete yazmak; sandığın üstündeki ışık. İlkini kapatırsanız oyuncular ışığı arar |
| `compass` · `bar-color` | ekranın üstündeki pusula ve rengi. [Ayrıntılı](#event-compass) |
| `admin-teleport` | yöneticiler için sohbetteki ışınlanma düğmesi |
| `items` · `max-items` | her türde: içinde ne var, hangi şansla, kaç farklı eşya (`min-items`, `max-items`) |
| `call` | oyuncu `/mapevents` içindeki düğmeyle yakut karşılığı hava yardımı çağırır. Başta kapalı |

| Tür | `weight` | Ne sıklıkta | Farklı eşya |
|---|---|---|---|
| Airdrop | 40 | 31% | 5–9 |
| Savaş airdrop'u | 25 | 19% | 5–9 |
| Hazine airdrop'u | 20 | 15% | 5–9 |
| Büyülü airdrop | 20 | 15% | 5–9 |
| Efsanevi airdrop | 6 | 5% | 5–9 |
| Mistik sandık | 12 | 9% | 5–8 |
| Zengin mistik sandık | 6 | 5% | 6–9 |
| Seçkin mistik sandık | 2 | 2% | 7–10 |

Pay, `weight` sayılarının toplamından hesaplanır: birini artırırsanız ötekiler seyrekleşir. Gereksiz türü kendi kartından kapatın.

---

<a id="secret-trader"></a>
## 68. Olaylar: gizli tüccar (1.6.0)

Üç saatte bir haritaya nadir eşyalarla bir köylü gelir. 15 dakika kalır, eşyası azdır ve onu bulmak gerekir: sohbet yalnızca yaklaşık yeri yazar.

**Nasıl açılır**

1. “Gizli tüccar” → “Ayarlar” → “Nerede çalışır” → haritayı işaretleyin.
2. “Mallar”: 8 hazır ürün var. Fiyatı, para birimini ve miktarı değiştirin ya da envanterinizden bir eşya ekleyin.
3. “Şimdi başlat” düğmesine basın ve onu bulun.

| Ayar | Nedir |
|---|---|
| `place` | `random` — rastgele yer, `spots` — sizinkilerden biri |
| `spots` | yerleriniz: orada durup düğmeye basın, istediğiniz kadar |
| `hint` | sohbetin yazdığı: `exact` — tam yer, `area` — yaklaşık, `none` — hiçbir şey |
| `compass` · `bar-color` | ekranın üstündeki pusula ve rengi. [Ayrıntılı](#event-compass) |
| `admin-teleport` | yöneticiler için sohbetteki ışınlanma düğmesi |
| `stay-minutes` | kaç dakika kaldığı |
| `goods-count` | bütün listeden kaç farklı ürün getirdiği |
| `goods` | `stock` — toplam kaç tane olduğu, `per-player` — bir oyuncunun kaç tane alabileceği, `weight` — büyük oldukça daha sık çıkar |

```yaml
# plugins/IBEconomy/events/secret-trader.yml
goods:
  totem: {item: TOTEM_OF_UNDYING, price: 15000, currency: "", stock: 3, per-player: 1, weight: 10}
  star:  {item: NETHER_STAR, price: 20, currency: rubies, stock: 1, per-player: 1, weight: 2}
```

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#trader).

---

<a id="contests"></a>
## 69. Olaylar: yarışmalar: `/contest` (1.6.0)

Bir buçuk saatte bir haritadaki herkes 10 dakika yarışır. Süreyi, puanınızı ve lideri `/contest` gösterir. İlk üç yer ödül alır; katılmak için oynamak yeter.

| Tür | Puan neye verilir |
|---|---|
| `fish` | tutulan balık |
| `ore` | kazılan cevher |
| `wood` | kesilen odun |
| `mobs` | öldürülen yaratıklar |
| `harvest` | toplanan olgun ürün |

Elle konan bloklar ve üreticiden çıkan yaratıklar sayılmaz.

**Nasıl açılır**

1. “Yarışmalar” → “Yarışmalar ve takvim” → “Genel ayarlar” → “Nerede çalışır” → haritayı işaretleyin.
2. Aynı listede beş hazır yarışma var. Gereksizleri kapatın, süreyi ve adı değiştirin.
3. “İlk üç ödülü”: her yer için para, eşya ve komut.

Oyuncunun `/contest` komutu puanı ve ilk üçü gösterir. Belirli birini başlatmak: `/mapevents start contest anarchy fishing`. Ödül bir komut da olabilir:

```yaml
# plugins/IBEconomy/events/contests.yml
prizes:
  1: {money: 5000, currency: "", items: ["DIAMOND:8"], commands: ["ibcase givekey %player% donate 1"]}
```

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#contest).

---

<a id="boss"></a>
## 70. Olaylar: boss (1.6.0)

Dört saatte bir boss çıkar ve herkes ona birlikte vurur. Ekranın üstünde onun canı ve sizin hasarınız vardır. Ödül bölünür: çok hasar — çok para. İlk üç yer ayrıca eşya alır. Bosslar yalnızca PvP arenalarında çıkar, arena hangi haritada olursa olsun. Boss öldürülene ya da süresi bitene kadar arenada dolaşır, sunucuda kimse olmasa bile, ve dışarıdan görünür.

<p align="center"><a href="images/gallery/1.6.0-boss.png"><img src="images/gallery/1.6.0-boss.png" alt="Arenada yardımcılarıyla iki boss, boss hologramı ve ölüm sandığı" width="700"></a><br><sub>Arenada yardımcılarıyla iki boss, boss hologramı ve ölüm sandığı</sub></p>

Zayıftan çok güçlüye beş hazır boss var. Her seferinde **rastgele biri** çıkar: o arenada geçen sefer olan değil; farklı arenalarda aynı anda farklı boss'lar olur. Seviye isimde ve çubuğun renginde görünür. Her birinin kendi numaraları ve ödülleri var, kendi boss'larını da ekleyebilirsin. Boss blok kırmaz.

1.6.0 ya da 1.6.1'den mi güncelledin? Yeni boss'lar kendiliğinden eklenir, eski ikisi yeni güç ve ödül havuzu alır. Kendi yaptığın boss'lara dokunulmaz.

**Nasıl açılır**

1. Boss PvP arenasında çıkar. [Bir arena yapın](#arena-make), boss oraya programa göre gelir.
2. Birkaç arena mı var? “Boss” → “Bosslar ve takvim” → “Genel ayarlar” → “Hangi arenalarda”: birini, birkaçını veya “Tüm PvP arenaları” seçin.
3. “Şimdi başlat” düğmesine basıp deneyin. Huzurlu zorlukta yaratık yoktur, bu yüzden boss da olmaz.

| Ayar | Nedir |
|---|---|
| `arenas` | hangi arenalarda: `[all]` — hepsinde, `[pvp-1, pvp-2]` — bunlarda, boş — hiçbirinde |
| `tier` · `chance` | seviye ve şans: `common`, `rare`, `epic`, `legendary`, `mythic`; iki kat şans iki kat sık çıkar, `0` — yalnızca başlat düğmesiyle |
| `mob` · `health` · `damage` · `speed` · `size` | hangi yaratık, ne kadar can, ne kadar sert vurduğu, hızı ve boyu. [Boss nasıl daha güçlü ya da daha zayıf yapılır](#boss-strength) |
| `money` | herkes için para, hasara göre bölünür |
| `min-damage-percent` | bu yüzdeden az hasar veren ödül alamaz |
| `start-on` | `all` — seçili hepsinde aynı anda, `random` — her seferinde birinde |
| `no-pvp` | boss yaşarken arenadaki oyuncular birbirine vuramaz, birlikte dövüşsünler diye; `false` — her zamanki gibi vurabilirler |
| `abilities` | numaralar: yıldırım, itme, çekme, yakma, zehir, yardımcı çağırma, savaşın sonunda öfke; yardımcılar boss ile birlikte çıkar |
| `ability-seconds` | kaç saniyede bir numara |

`/ibholo create b1 boss` hologramı boss'un canını ve en çok hasar verenleri, o yokken de ne kadar bekleneceğini gösterir. Komutlar: `/mapevents start boss all`, `/mapevents start boss pvp-1`, `/mapevents stop boss all`.

| Boss | Seviye | Can | Hasar | Dakika | Herkese para |
|---|---|---|---|---|---|
| Çürük Kabadayı | Sıradan | 200 | 10 | 8 | 1000 |
| Örümcek Kraliçe | Nadir | 400 | 15 | 8 | 4000 |
| Baltalı Reis | Destansı | 1000 | 20 | 10 | 10000 |
| Kum Devi | Efsanevi | 1500 | 30 | 12 | 20000 |
| Wither Kralı | Mitik | 2000 | 40 | 12 | 40000 |

<p align="center"><a href="images/gallery/1.6.2-bosses.png"><img src="images/gallery/1.6.2-bosses.png" alt="Beş boss: her birinin rütbesi, canı ve hasarı" width="800"></a><br><sub>Beş boss: her birinin rütbesi, canı ve hasarı</sub></p>

40 hasar zırhsız oyuncuyu tek vuruşta öldürür; Koruma IV'lü netherit zırhta bir vuruş yaklaşık 4 kalp götürür. Numaralar vuruştan zayıftır, iyi zırhlı oyuncuyu uzaktan bir anda öldürmez.

1.6.2'de yeni: `leap` zıplayıp yere vurur, `dash` oyuncuya atılır, `freeze` 3 saniye dondurur, `blind` 4 saniye kör eder, `heal` %5 iyileşir, `shield` 4 saniye kalkan (5 kat az hasar), `fireballs` ateş topları, `blink` arkanda belirir. Hepsi boss kartında tıklamayla açılıp kapanır.

<p align="center"><a href="images/gallery/1.6.2-boss-card.png"><img src="images/gallery/1.6.2-boss-card.png" alt="Boss kartı: her şey fareyle değiştirilir" width="420"></a><br><sub>Boss kartı: her şey fareyle değiştirilir</sub></p>

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#boss).

<a id="boss-cmi-bar"></a>
### Üstteki CMI can çubuğu: nasıl kapatılır

Sunucuda CMI mi var? Vurduğun herkes için üstte kendi can çubuğunu gösterir: oyuncular, yaratıklar ve boss'lar. Bu yüzden boss'ta aynı isimli iki çubuk olur: bizimki ve resimdeki gibi parantezli sayılı CMI çubuğu. Düelloda ve PvP'de eklentimiz üstte bir şey göstermez: rakibin canı hızlı erişim çubuğunun üstünde ve tabloda yazar.

<p align="center"><img src="images/gallery/1.6.2-two-bars.png" alt="Ekranın üstündeki CMI çubuğu" width="640"><br><sub>Ekranın üstündeki CMI çubuğu</sub></p>

**Nasıl kapatılır**

1. `plugins/CMI/config.yml` dosyasını aç.
2. Ctrl+F ile `HpBarEnabled` ara. `BossBar` bölümünde.
3. `true` yerine `false` yaz ve kaydet.
4. Sunucuda `/cmi reload` yaz.

```yaml
# plugins/CMI/config.yml
BossBar:
  HpBarEnabled: false
```

CMI çubuğu her yerde kaybolur, bizimki kalır. Sıradan yaratıklarda kalsın mı istiyorsun? `true` bırak ve boss yaratıklarını `HpBarBlackList` listesine ekle: `Zombie`, `Spider`, `Vindicator`, `Husk`, `Wither_skeleton`. Düellolarda CMI çubuğu kalır: bu liste yalnızca yaratıklar içindir.

<a id="boss-prizes"></a>
### Boss ödülleri: ortak havuz ve ilk üç sıra

Bir boss için iki ayrı ödül vardır ve ikisi toplanır:

| Ödül | Kime | Nerede değişir |
|---|---|---|
| **Ortak havuz** | hasarın en az %1’ini veren herkese (`min-damage-percent`). Hasara göre bölünür | boss kartı → «Herkese para, hasara göre» |
| **Sıra ödülleri** | en çok hasar veren ilk üçe, paylarına ek olarak | boss kartı → **İlk üç ödülü** |

**Örnek.** Havuz 30 000. Hasarın yarısını verdiniz ve birinci oldunuz: havuzdan 15 000 ve ayrıca birincilik ödülünü alırsınız.

**Sıra ödülleri nasıl ayarlanır**

1. `/ibe editor` → **Sonraki sayfa** → **Boss** → boss kartı → **İlk üç ödülü**.
2. Birinci, ikinci ya da üçüncü sıraya tıklayın.
3. Gerekenleri doldurun, kalanı boş kalabilir:

| Düğme | Ne verir |
|---|---|
| **Ödül: para** | bu sıra için para. Shift + tık — tutarı yazın |
| **Para birimi** | hangi para biriminde: yakut da olur. Boş — ana para birimi |
| **Ödül: eşyalar** | envanterinizdeki eşyalara tıklayın, büyüleri ve adlarıyla |
| **Komutlar** | geri kalan her şey: ayrıcalık, kasa anahtarı, kit. Konsol çalıştırır, `%player%` kazanandır |
| **Ödülün adı** | ödül bir komutsa sözle yazın, örneğin «3 günlük VIP»: sohbette bu görünür. Boş — sohbette «bonus» yazar |

```yaml
# plugins/IBEconomy/events/boss.yml
list:
  wither-king:
    prizes:
      1: {money: 10000, currency: "", items: ["NETHERITE_INGOT:2"], commands: ["lp user %player% parent addtemp vip 3d"], text: "3 günlük VIP"}
      2: {money: 50, currency: rubies, items: ["GOLDEN_APPLE:4"], commands: []}
      3: {money: 2000, currency: "", items: [], commands: ["ibcase givekey %player% common 1"], text: "{key:common}"}
```

- Her boss'un kendi ödülleri vardır, hazır olanların da sizin yaptıklarınızın da. Boş bırakılan sıra hiçbir şey vermez; havuz parası yine gelir.
- Eski sürümden mi güncellediniz? Ortak ödüller, kendi ödülü olmayan her boss'un kartına taşındı, hiçbir şey kaybolmadı.
- Kazanan çıktı ya da başka haritaya mı geçti? Para hemen gelir, eşyalar ve komutlar onu arenanın haritasında bekler. Envanterde yer yoksa eşyalar `/ibmail` içine gelir.
- [Yarışma](#contests) ödülleri de aynı şekilde ayarlanır: **Yarışmalar** → **İlk üç ödülü**.
- Komutların anladığı sözcükler ve hazır örnekler: [burada](#command-words).

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#contest-prizes).

<a id="boss-strength"></a>
### Boss nasıl daha güçlü ya da daha zayıf yapılır

Her bossun kendi ayarları vardır ve hepsi fareyle değişir. 15 kişi vuruyor ve çok çabuk mu düşüyor? Canını artırın. Kimse yenemiyor mu? Hasarını azaltın.

1. `/ibe editor` → **Sonraki sayfa** → **Boss** → **Bosslar ve takvim**.
2. İstediğiniz bossa tıklayın, örneğin Kum Devi.
3. Bir düğmeye tıklayın: sol tık — artırır, sağ tık — azaltır. **Shift + tık — kendi sayınızı sohbete yazarsınız**, büyük sayılarda bu daha hızlıdır.
4. Yeni sayılar bossun bir sonraki çıkışından itibaren geçerlidir. Şu anda arenada mı? **Durdur**, sonra **Şimdi başlat** düğmesine tıklayın.
5. Fazla mı değiştirdiniz? Alttaki **Geri al** son değişikliği geri alır.

| Düğme | Neyi değiştirir |
|---|---|
| **Can** | ne kadar vurmak gerektiği; en çok 1.000.000 |
| **Vuruş hasarı** | ne kadar sert vurduğu. Yetenekleri bunun yaklaşık yarısını götürür. Canı %30 altına inince 1,25 kat sert vurur |
| **Hız, zombi: 0.23** | ne kadar hızlı koştuğu; 0.35 üstünde kaçmak zordur |
| **Boyut, 1 — normal** | ne kadar büyük olduğu; başının üstündeki ad kendiliğinden yükselir |
| **Yetenekler** | neler yapabildiği: yıldırım, itme, çekme, yakma, zehirleme, yardımcı çağırma, sonda öfke. Tık — istediklerinizi seçin |
| **Yetenek aralığı, saniye** | sayı küçüldükçe yetenekleri daha sık kullanır |
| **Yardımcılar: hangi yaratık** · **Yardımcılar: kaç tane** | kimin yardım ettiği ve kaç tane olduğu, en çok 20; 0 — hiç kimse |
| **Dakika** | arenada ne kadar kaldığı. Çok can verdiyseniz dakikayı da artırın, yoksa canlı gider |
| **Herkese para, hasara göre** | herkesin ödülü, hasara göre paylaşılır |

**Nereden başlamalı.** Bunlar yaklaşık sayılardır. Deneyin ve oyuncularınıza göre ayarlayın:

| Arenada kim var | Can | Hasar |
|---|---|---|
| 1–3 oyuncu, sıradan zırh | 600–1000 | 9–12 |
| 4–8 oyuncu | 2000–4000 | 12–18 |
| 10–15 oyuncu, büyülü netherite | 5000–10000 | 25–40 |

Kaç oyuncu vurursa vursun, oyun bir moba saniyede yaklaşık iki vuruş sayar. İyi kılıçlarla 900 can aralıksız yaklaşık yarım dakika, 6000 can ise 4–5 dakika vuruş demektir. Gerçekte daha uzun sürer: insanlar uzaklaşır, iyileşir ve yardımcılarla dövüşür.

**Kendi bossunuz:** boss listesinde **Yeni ekle** düğmesine tıklayın; mobu, adı, canı ve hasarı seçin. Yalnızca o çıksın isterseniz diğerlerinde **Çalışıyor** ayarını kapatın. Eklerken adı istediğiniz dilde yazın: boss'un adı bu olur, dosyadaki iç adı eklenti kendisi yapar. İsim rengi ayrı bir düğmedir.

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
### Ölüm sandığı (1.6.0)

Programa göre bir PvP arenasında geri sayımlı bir sandık belirir. Süre dolunca açılır ve eşyaları ilk yetişen alır. Yalnızca arenadakiler alabilir ve sandığın başında dövüşmek serbesttir: işin özü budur.

**Nasıl açılır**

1. Bir [PvP arenası](#arena-make) yapın. Arena yoksa sandığın belireceği yer de yoktur.
2. `/ibe editor` → 2. sayfa → "Ölüm sandığı" → "Genel ayarlar" → arenalar: hepsi ya da yalnızca istedikleriniz.
3. Bir sandık türüne tıklayın ve envanterinizden eşya koyun, her birinin kendi şansı vardır.
4. "Şimdi başlat" deyip kendiniz görün.

| Ayar | Nedir | Başta |
|---|---|---|
| `arenas` | hangi arenalarda; boş — hiçbirinde | `[all]` |
| `start-on` | `random` — birinde, `all` — hepsinde birden | `random` |
| `every-minutes` · `spread-minutes` | kaç dakikada bir ve rastgele ne kadar eklenir | `180` · `30` |
| `min-players` | bu arenaların haritalarında kaç oyuncu çevrimiçi olmalı | `2` |
| `open-after-seconds` | kaç saniye sonra açılır | `120` |
| `stay-minutes` | kaç dakika açık kalır | `5` |

Komutlar: `/mapevents start deathchest all`, `/mapevents start deathchest pvp-1`, `/mapevents stop deathchest all`.

**Airdroptan farkı:** airdrop haritada rastgele bir yere düşer ve bulunması gerekir. Ölüm sandığı arenadadır ve onun için dövüşmek gerekir.

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#deathchest).

---

<a id="courier"></a>
## 71. Kurye: `/courier` (1.6.0)

Yeni oyuncular için basit bir iş. Oyuncu bir paket alır ve alıcıya götürür. Yol uzadıkça para artar.

<p align="center"><a href="images/gallery/1.6.0-courier.png"><img src="images/gallery/1.6.0-courier.png" alt="Kurye: köylü, alıcı, pencere, pusula ve ücret" width="800"></a><br><sub>Kurye: köylü, alıcı, pencere, pusula ve ücret</sub></p>

1. Kurye köylüsüne tıklar ya da `/courier` yazar. İkinci tık onaylar.
2. Ekranın üstünde ok, kaç metre ve ne kadar süre kaldığı vardır.
3. Alıcıya ulaşır, ona tıklar ve parayı alır.

Alıcı haritada rastgele bir yerde kendiliğinden belirir, sonra kaybolur. Işınlanma ya da ölüm — paket kaybolur. Normalde günde 5 paket.

**Nasıl açılır**

1. “Kurye” → “Nerede çalışır” → haritayı işaretleyin.
2. “Kurye köylü” de orada. Harita başına bir köylü yeter. Aynısı komutla: `/ibtrader create kurier courier`.

**Haritanın hubundaki kurye.** Köylü hem Anarşi hubunda hem de Anarşi'nin kendisinde durabilir; iki dünya da config.yml içindeki `world-groups` bölümünde aynı grupta olmalı. Oyuncu paketi hubda alır, ekranın üstünde hangi dünyaya gideceği yazar. Oraya varınca (portal, çukur, `/rtp`) alıcı ona yakın bir yerde belirir ve ok açılır. İlk dakikada o dünyadaki ışınlanma paketi kaybettirmez: alıcı yeni yerin yakınında belirir.

| Ayar | Nedir |
|---|---|
| `pay` | `base` her zaman ödenir, `per-100-blocks` — her 100 blok için, `max` — bundan fazlası olmaz |
| `min-distance` · `max-distance` | alıcının ne kadar uzakta olabileceği |
| `time` | ne kadar süre verildiği: `base-seconds` artı `seconds-per-100-blocks` |
| `worlds` | alıcının belirdiği dünyalar; boş — eklenti kendisi seçer |
| `per-day` | günde kaç paket; 0 — sınırsız |
| `lose-on-teleport` · `lose-on-death` | ışınlanınca ve ölünce paketi kaybetmek |
| `compass` · `bar-color` | ekranın üstündeki pusula ve rengi. [Ayrıntılı](#event-compass) |
| `admin-teleport` | yöneticiler için sohbetteki ışınlanma düğmesi |

Her düğme ve her ayar: [EDITOR](EDITOR.tr.md#courier).

---

<a id="full-backup"></a>
## 72. Tam yedek: `/ibe backup` (1.6.0)

Eskiden yalnızca bakiyeler yedeklenirdi. Şimdi yanlarına günde bir kez tam yedek kaydedilir: bütün veritabanı ve eklentinin bütün dosyaları. Yani posta, açık artırma, klanlar, özel araziler, kasalar, görevler, hologramlar, köylüler, heykeller, arenalar, sıralamalar ve ayarlar.

MySQL ile de onsuz da aynı çalışır. Yedek `plugins/IBEconomy/backups/full-….zip` içindedir.

**Her şeyi geri getirmek**

1. `/ibe backups` yazın ve tarihe göre yedeği bulun.
2. `/ibe restore full-….zip` yazıp onaylayın.
3. Sunucuyu yeniden başlatın. Açılışta her şey döner, önceki durum `before-restore-….zip` olarak saklanır.
4. Yeniden başlatmadan önce vazgeçtiyseniz — `/ibe restore cancel`.

```
/ibe backup                                     # şimdi yedek al
/ibe backups                                    # yedek listesi
/ibe restore full-2026-12-29_03-00-00.zip       # her şeyi geri getir, sonra yeniden başlat
/ibe restore cancel                             # iptal et
```

> [!WARNING]
> Tam yedekte ayarlarınız, MySQL şifresi ve Discord bağlantılarıyla birlikte bulunur. Kimseye göndermeyin. Eklenti dünyaları ve oyuncu envanterlerini yedeklemez: onlar için sunucu klasörünün sıradan bir kopyası gerekir.

Ortak MySQL kullanan ağda yedeği, diğer sunucular kapalıyken geri getirin.

```yaml
# plugins/IBEconomy/config.yml
backups:
  every-hours: 24
  keep: 7
  full: true            # bakiyelerle birlikte tam yedek
  full-keep: 5          # kaç tanesi saklansın
  history-days: 30      # işlem geçmişinin kaç günü alınsın, 0 — hepsi
  files-in-mysql: true  # dosyaların MySQL veritabanındaki kopyası
```

<a id="mysql-files"></a>
### Dosyaların MySQL içindeki kopyası (1.6.0)

`storage.type: mysql` ise eklenti kendi dosyalarının taze bir kopyasını veritabanında tutar: klanlar, müzayede, dükkânlar, tüccarlar, hologramlar, arenalar ve ayarlar. `ibeco_files` tablosundadır; her 10 dakikada bir, sunucu kapanırken ve `/ibe backup` sonrası yenilenir. Bu yüzden yalnızca veritabanının yedeği (barındırıcı ya da phpMyAdmin) her şeyi geri getirmeye yeter.

**Eklenti klasörü kayboldu ya da başka sunucuya taşındınız**

1. Eklentiyi yeniden kurun, `config.yml` içine aynı MySQL veritabanını yazın (ağda `network` bölümünü de) ve sunucuyu başlatın. Para zaten yerinde.
2. `/ibe restore mysql` kopyaları gösterir: tarih, dosya sayısı ve hazır komut.
3. Listedeki komutu yazın, örneğin `/ibe restore mysql server-1a2b3c`, `/ibe confirm` ile onaylayın ve sunucuyu yeniden başlatın.
4. Site jetonunu ve Discord bağlantısını yeniden yazın: kopyada parola, jeton ve webhook yoktur.

- Para ve veritabanındaki diğer her şey değişmez. Şimdiki dosyalar önce `backups/before-restore-files-….zip` içine kaydedilir.
- Her eklenti klasörünün kendi kopyası vardır, yeni kurulum eskisinin üzerine yazmaz. Ağda ad, sunucu adıyla başlar.
- SQLite’ta bir şey yapmanız gerekmez: `data.db` aynı eklenti klasöründedir. Sunucu kapalıyken klasörün tamamını kopyalayın ya da `/ibe backup` kullanın.

---

<a id="v160-lists"></a>
## 73. 1.6.0: komutlar, izinler, yer tutucular, hologramlar ve köylüler

**Komutlar**

| | | |
|---|---|---|
| `/arena [id]` | arenalar penceresi; `/arena pvp-1` — doğrudan buna | `ibeconomy.arena` |
| `/arena leave` | arenadan çık | `ibeconomy.arena` |
| `/arena top [day\|week\|wipe\|all]` | arena dövüşçüleri sıralaması | `ibeconomy.arena` |
| `/pvp [id]` (1.6.2) | `/arena` ile aynı: arenalar penceresi; `/pvp pvp-1` — doğrudan buna, `/pvp leave` — çıkış | `ibeconomy.arena` |
| `/duel [player] [kit\|money\|all] [kit] [stake]` | düellolar: pencere ya da doğrudan meydan okuma | `ibeconomy.duel` |
| `/duel <player> kit [kit] [stake]` (1.6.2) | sunucu kitiyle düello: kendi eşyaların saklanır ve geri gelir | `ibeconomy.duel` |
| `/duel <player> money [stake]` (1.6.2) | kendi eşyalarınla parasına düello, envanter ikinizde de kalır | `ibeconomy.duel` |
| `/duel <player> all [stake]` (1.6.2) | her şeyine düello: bahis ve kaybedenin tüm envanteri | `ibeconomy.duel` |
| `/duel accept` · `/duel deny` | meydan okumayı kabul et, reddet | `ibeconomy.duel` |
| `/duel test [arena]` | yönetici düello arenasını tek başına dener: noktalar ve tablo, bahissiz; çıkış: `/arena leave` | `ibeconomy.admin` |
| `/pvpmode` | savaşta mısınız, yeni oyuncu koruması | `ibeconomy.pvp` |
| `/pvpmode on` · `/pvpmode off` | PvP'yi kendiniz için kapatıp açmak | `ibeconomy.pvp.toggle` |
| `/mapevents` | harita olayları: şimdi ne var, sıradaki ne zaman | `ibeconomy.mapevents` |
| `/mapevents start\|stop <airdrop\|trader\|contest\|boss\|deathchest> [map] [id]` | olayı başlat ya da durdur | `ibeconomy.mapevents.admin` |
| `/mapevents tp <airdrop\|trader> [map]` · `/mapevents tp courier [player]` | yere ışınlanma, yaklaşık 10 blok yakınına | `ibeconomy.mapevents.admin` |
| `/contest` | süren yarışma ve puanınız | `ibeconomy.contest` |
| `/courier` | paket al | `ibeconomy.courier` |
| `/battleitems` | savaş eşyaları listesi ve tarifleri | `ibeconomy.battleitems` |
| `/battleitems give <player> <item> [amount]` | bir oyuncuya eşya ver | `ibeconomy.battleitems.admin` |
| `/trap` | tarif ve tuzağın kullanımı | `ibeconomy.trap` |
| `/trap give <player> [amount]` | bir oyuncuya tuzak ver | `ibeconomy.trap.admin` |
| `/ibe restore full-….zip` · `/ibe restore cancel` | tam yedeği geri getir; iptal et | `ibeconomy.admin` |
| `/ibe restore mysql [ad]` | dosyaları MySQL kopyasından geri getirir; adsız — liste | `ibeconomy.admin` |

**İzinler**

| | | |
|---|---|---|
| `ibeconomy.arena` | herkes | arenalar: giriş, çıkış, sıralama |
| `ibeconomy.arena.bypass` | hiç kimse | kapalı arenaya girişsiz girmek |
| `ibeconomy.duel` | herkes | bahisli düellolar |
| `ibeconomy.pvp` | herkes | `/pvpmode`: savaş ve yeni oyuncu koruması |
| `ibeconomy.pvp.toggle` | hiç kimse | `/pvpmode on` ve `/pvpmode off`, `toggle.enabled` da gerekir |
| `ibeconomy.combat.bypass` | yöneticiler | komutlar savaşta da çalışır |
| `ibeconomy.mapevents` | herkes | olaylar penceresi |
| `ibeconomy.mapevents.admin` | yöneticiler | `/mapevents start`, `stop` ve `tp`, sohbetteki ışınlanma düğmesi |
| `ibeconomy.contest` | herkes | yarışma penceresi |
| `ibeconomy.courier` | herkes | paket almak |
| `ibeconomy.battleitems` | herkes | savaş eşyalarını üretmek, görmek ve kullanmak |
| `ibeconomy.battleitems.admin` | yöneticiler | savaş eşyası vermek |
| `ibeconomy.trap` | herkes | tuzağı üretmek, görmek ve kullanmak |
| `ibeconomy.trap.admin` | yöneticiler | tuzak vermek |

**Yer tutucular (PlaceholderAPI)**

| | |
|---|---|
| `%ibeco_arena%` · `%ibeco_arena_name%` | oyuncunun bulunduğu arenanın id'si ya da boş; adı |
| `%ibeco_arena_fighters%` · `%ibeco_arena_fighters_<id>%` | arenasındaki dövüşçüler; bu id'li arenadakiler, her yerden görünür |
| `%ibeco_arena_kills%` · `%ibeco_arena_deaths%` · `%ibeco_arena_streak%` · `%ibeco_arena_earned%` | bu ziyarette: öldürmeler, ölümler, seri, kazanç |
| `%ibeco_arena_combat%` | “savaşta” ya da “çıkabilirsiniz” satırı |
| `%ibeco_arena_place%` · `%ibeco_arena_total%` · `%ibeco_arena_leader%` · `%ibeco_arena_leader_kills%` | haftalık sıralamadaki yer, toplam öldürme, lider ve öldürmeleri |
| `%ibeco_arenakills_week%` | arenalardaki kendi öldürmeleri: `day`, `week`, `wipe`, `all` |
| `%ibeco_toparena_week_1_name%` · `%ibeco_toparena_week_1_value%` | arena sıralamasındaki yer |
| `%ibeco_duelkills_week%` · `%ibeco_topduels_week_1_name%` · `%ibeco_topduels_week_1_value%` | düello galibiyetleri: `day`, `week`, `wipe`, `all`; düello sıralamasındaki yer |
| `%ibeco_combat%` · `%ibeco_combat_left%` · `%ibeco_combat_enemy%` | oyuncu savaşta mı (`true`/`false`), kaç saniye, kiminle |
| `%ibeco_duel%` · `%ibeco_duel_enemy%` · `%ibeco_duel_enemy_health%` · `%ibeco_duel_stake%` · `%ibeco_duel_time%` | oyuncu düelloda mı, rakip, canı, bahis, süre |
| `%ibeco_duel_mode%` · `%ibeco_duel_kit%` (1.6.2) | düello türü ve kit |
| `%ibeco_duel_wins%` · `%ibeco_duel_losses%` | kazanılan ve kaybedilen düellolar |
| `%ibeco_airdrop_now%` · `%ibeco_airdrop_next%` | şimdi ne var ve sıradaki ne zaman; `trader`, `contest`, `boss`, `deathchest` için de aynı |
| `%ibeco_contest_score%` · `%ibeco_contest_place%` · `%ibeco_contest_top_1_name%` · `%ibeco_contest_top_1_score%` | yarışma: puan, yer, ilk üç |
| `%ibeco_boss_name%` · `%ibeco_boss_health%` · `%ibeco_boss_max_health%` · `%ibeco_boss_damage%` | boss: adı, canı, tam canı, hasarınız |
| `%ibeco_boss_tier%` (1.6.2) | boss seviyesi |
| `%ibeco_boss_top_1_name%` · `%ibeco_boss_top_1_damage%` | en çok hasar verenler |
| `%ibeco_courier_distance%` · `%ibeco_courier_time%` · `%ibeco_courier_left%` | kurye: alıcıya metre, süre, bugün kalan paket |

Başka harita için sonuna ekleyin: `%ibeco_boss_next_anarchy%`, `%ibeco_toparena_week_1_name_anarchy%`.

**Hologramlar**

```
/ibholo create h1 arena-top            /ibholo create h2 arena-top-day
/ibholo create h3 arena-top-week       /ibholo create h4 arena-top-all
/ibholo create h5 arena-enter          /ibholo create h6 map-events
/ibholo create h7 airdrop              /ibholo create h8 secret-trader
/ibholo create h9 contest              /ibholo create h10 boss
/ibholo create h11 courier             /ibholo create h12 duels-top
```

Herhangi bir hologramda kendi satırlarınız:

```
{stats:arena-week:10}  {stats:duels-week:10}
{event:airdrop}  {event:trader}  {event:contest}  {event:boss}  {event:arena}
{event:contest:top:3}  {event:boss:top:3}
```

**Köylüler ve heykeller**

```
/ibtrader create n1 arena-keeper       # giriş: bütün arenaların penceresi
/ibtrader create n2 arena-exit         # arenadan çıkış
/ibtrader create n3 duelist            # düellolar
/ibtrader create n4 event-keeper       # harita olayları
/ibtrader create n5 courier            # kurye
/ibstatue podium s1 top:kills          # en çok öldüren
/ibstatue podium s2 top:arena          # arenanın en iyileri
/ibstatue podium s3 top:online         # oyunda en uzun kalan
```

**Menü düğmeleri, hologramlar ve köylüler için eylemler**

```
arena · arena:pvp-1 · arenaleave · duel · mapevents · contest · boss · courier · battleitems · tops:arena · tops:duels
```

Görevler, başarımlar ve yeni oyuncu yolu için yeni koşullar (`type` alanı):

```
arena-kill · duel-win · airdrop · contest · boss · courier
```

<!-- /1.5.4 -->
<p align="center"><a href="#contents">↑ İçindekilere dön</a> · <a href="CONFIG.tr.md">Yapılandırma kılavuzu</a> · <a href="README.tr.md">README</a></p>
