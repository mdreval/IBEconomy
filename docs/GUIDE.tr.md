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
| [Kurulum](#installation) · [Taşınma](#moving-in) | **7. [Bölge mağazası](#region-shop)** | [Sıralama](#top) · [Hologramlar](#holograms) · [Karşılama](#join-greeting) |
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
| **22. [Ana menü](#main-menu)** | | |

> [!TIP]
> Her özelliğin `config.yml` içinde `enabled: true/false` olan kendi bölümü vardır. Bir değeri değiştirin, sonra `/ibe reload`. Kapalı bir özellik komutlarını kaydetmez.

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

Tek bir sunucunun burada hiçbir şeye ihtiyacı yok. Ortak parası olan birden çok sunucu için:

1. Bir MySQL veya MariaDB veritabanı oluşturun.
2. Her sunucuda: aynı bağlantıyla `storage.type: mysql`, `network.enabled: true` ve kendi `network.server-name` değeri.
3. Her yerde aynı `currencies/` dosyaları ve `world-groups`.
4. `network.run-global-tasks: true` **tam olarak bir** sunucuda — vergileri, piyangoyu, mevduatları ve kredi kontrollerini o yürütür.
5. Yeniden başlatın. `/ibe info` "Network: on" gösterir.

Her bakiye değişikliği veritabanında tek bir atomik komuttur; bu yüzden para kaybolmaz ve iki kez harcanmaz, iki sunucuda aynı anda bile. `sync: database` hiçbir şey gerektirmez, `sync: redis` anlıktır. Proxy'ye hiçbir şey kurulmaz. → [Ayarlar](CONFIG.tr.md#basics)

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
| Bağış mağazası | `donation-shop.disabled-maps` | `[hub]` | haritanın `shop.yml` içinde kendi bölümü (`shops.hub`) yoksa mağaza açılmaz |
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
- Para birimi başına günlük `/pay` sınırı: `pay-limit` (varsayılan olarak kapalı).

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

Para takas anında yeniden kontrol edilir; `/pay` ile aynı korumalar geçerlidir. `trade.max-distance: 32` (0 — her yerden, para için aynı harita gerekir).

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
| `[SellAll]` | yöneticiler (`ibeconomy.sign.create.sellall`) | tüm envanteri `prices.yml` fiyatlarıyla satar; 2. satır boş = hepsi, ya da tek eşya. `/sell` kapalıyken bile çalışır |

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

<a id="bank"></a>
### Faizli banka

`/bank` — cüzdandan ayrı birikim. Mağazalar ve `/pay` onu harcayamaz.

- Her `interest-interval-minutes` dakikada faiz: birikim × `interest-percent`, ama `max-interest` değerinden fazla değil.
- AFK oyuncular hiçbir şey almaz, bu yüzden AFK çiftlikleri işe yaramaz. Varsayılanlarla 3. seviye saatte en fazla 400 öder.
- `/bank upgrade` bir sonraki seviyeyi satın alır (daha fazla kapasite ve faiz).

```yaml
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

<p align="center"><a href="images/gallery/1.1-deposits-banknote.png"><img src="images/gallery/1.1-deposits-banknote.png" width="620"></a><br><sub>[Erken kapat] düğmeli vadeli mevduatlar · kişiye özel banknot</sub></p>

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

<p align="center"><a href="images/screenshots/42-insurance-loans.png"><img src="images/screenshots/42-insurance-loans.png" width="460"></a><br><sub>/insurance buy · oyuncular arası /lend</sub></p>

→ [Ayarlar: krediler, mevduatlar, sigorta](CONFIG.tr.md#loans-deposits-undo-stats)

---

<a id="earning-money"></a>
## 5. Para kazanmak

**Hub'da dolar kazanılmaz.** `config.yml` içindeki `no-income-maps: [hub]` — bu haritalarda harita parası kazanılamaz: `/sell` ve sell all, satış tabelaları, kendi haritası olmayan tüccarlar, moblar ve cevher, dolara çevirme, krediler, çek bozdurma, dolar promosyon kodları, banka ve vadeli mevduat. Yakutlar (ortak para) sınırlanmaz. `[]` — sınır yok. Hub'da `/exchange` sohbette harita düğmeleri sunar (`exchange.credit-maps`). → [Hub ve kapalı haritalar](#map-limits)

<a id="playtime-reward"></a>
### Oyun süresi ödülü

Her `interval-minutes` dakikalık **aktif** oyunda oyuncu para alır. `afk-minutes` süresinden uzun hareketsizlik sayılmaz.

```yaml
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

<p align="center">
<a href="images/screenshots/37-daily-map-choice.png"><img src="images/screenshots/37-daily-map-choice.png" width="380"></a>
<a href="images/gallery/1.1-lottery-daily.png"><img src="images/gallery/1.1-lottery-daily.png" width="380"></a><br>
<sub>Hub'da /daily haritayı sorar · piyango, günlük ödül ve /sell</sub>
</p>

<a id="mobs-and-ore"></a>
### Moblar ve maden için para

Varsayılan olarak kapalı. Her mob ve her maden için para, dakikada bir tek geçmiş satırı olarak ödenir; aksiyon çubuğu `+miktar` gösterir.

- **Asla ödemez:** yaratıcı mod, spawner/yumurta/üreme mobları, golemler, bölünen slime'lar, oyuncunun koyduğu maden, ipeksi dokunuş.
- 10 dakikada `chunk-kill-limit: 30` — mob çiftlikleri ve AFK kasma ödeme almayı bırakır.
- `hourly-cap: 2000`, `ores-only-in-mines`, ödeme yapılan haritalar, VIP bonusu (`ibeconomy.earn.vip`).

<a id="mines"></a>
### Yenilenen madenler

Kendi kendine madenle dolan bir kutu, örneğin anarşi hub'ında. Yalnızca yöneticiler (`ibeconomy.mine.admin`).

**1. Alanı seçin** — istediğiniz yolla:

| Yol | Nasıl |
|---|---|
| `/ibmine wand` | altın balta: sol tık — köşe 1, sağ tık — köşe 2 |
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

`/sell hand|all|<eşya>`, `/worth [eşya]` — eşyaları sunucuya sat. Varsayılan olarak kapalı.

- Fiyatlar `prices.yml` içinde: genel fiyatlar ve her haritanın kendi fiyatları (`0` — bu haritada alınmaz).
- İsimli veya büyülü eşyalar alınmaz; `daily-limit` günlük parayı sınırlar.
- **Dalgalı fiyatlar** (varsayılan olarak kapalı): her `step` satılan eşya fiyatı `drop-percent` düşürür, asla `min-percent` altına inmez; fiyatlar her saat toparlanır.
- **Her haritanın kendi değişken fiyatı var** (1.4.0, `floating.per-map: true`): Anarşi'de satılan buğday yalnızca Anarşi'de ucuzlar. Bir [ekonomi etkinliği](#economy-events) `/sell` fiyatlarını artırabilir (`sell-multiplier`).

<a id="referrals"></a>
### Davetler ve promosyon kodları

- **Davetler:** yeni bir oyuncu ilk saatinde `/referral <davet_eden>` yazar. 2 saat oyundan sonra ikisi de ödül alır ve komutlarınız çalışır. Aynı IP'deki hesaplar birbirini davet edemez.
- **Promosyon kodları** (varsayılan olarak kapalı): `/promo START2027` — miktar, kullanım sayısı, oyuncu başı, son tarih, yetki, komutlar. → [Ayarlar](CONFIG.tr.md#more-features)

<a id="top-rewards"></a>
### Haftalık ve aylık sıralama ödülleri

Her 7 günde bir haritada en çok **kazanan** üç oyuncu 5000 / 3000 / 1000 alır; her 30 günde 15000 / 9000 / 3000. Her haritada ayrı.

- **Kazanç** = satışlar, moblar ve maden, günlük ödül, ödüller, piyango, kafa ödülleri, faiz, davetler. Oyuncu ödemeleri sayılmaz, sıra satın alınamaz. `by: balance` bunun yerine dönem sonundaki paraya göre sıralar.
- Ödüller **hazineden** gelir — yetmezse ödül küçülür. Doldurmak için: `/treasury add 20000 dollars anarchy`.
- Daha fazla sıra: `rewards: [10000, 5000, 3000, 1000, 500]`; günlük ödül: `day: {days: 1, rewards: [500]}`; sıra başına komutlar rütbe veya eşya verir.
- `/toprewards` — dönemler, ödüller ve kalan süre; `/toprewards payout week` hemen öder (yönetici). Placeholder `%ibeco_toprewards_week_left%`.

<details>
<summary><b>Örnek: top-rewards</b></summary>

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
      commands:            # her sıra için bir liste: %player%, %place%
        - ["lp user %player% parent addtemp top1 30d"]
```
</details>

---

<a id="block-privates"></a>
## 6. Blokla koruma

> **WorldGuard 7** gerektirir. Komutlar: `/privat`, `/phome`.

Oyuncu bir koruma bloğu koyar — etrafında sahibi oyuncu olan bir WorldGuard bölgesi oluşur (öncelik 10). `private-blocks.maps` içindeki her haritanın kendi ayarları ve dünyaları vardır; başka yerde blok sıradan bir bloktur.

<p align="center"><a href="images/gallery/1.2.1-privates.png"><img src="images/gallery/1.2.1-privates.png" width="640"></a><br><sub>Her türden korumalar: sahip, boyut, kalplerle dayanıklılık, baskın karşıtı durum, numara</sub></p>

### Anarşi ve hayatta kalma

| | Anarşi | Hayatta Kalma |
|---|---|---|
| Boyut | küp: 5×5×5 ... 31×31×31 | dünyanın tüm yüksekliği |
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
| netherit | 31 | 15 | 15 + 1 + 15 | 31×31×31 |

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
| `/privat effects` | görünmezlik, direnç (yakut), acele, hız, yenilenme, gece görüşü (para) — korumanın içinde 1 saat |
| `/privat add\|remove <oyuncu>` | üyeler |
| `/phome [n]` · `/privat sethome` | kendi korumanıza ışınlanma (5 sn kıpırdamadan) |
| `/privat shop` | koruma blokları satın al, örn. anarşi hub'ında |
| `/privat give <oyuncu> <tür>` | yönetici: koruma blokları ver |

<p align="center"><a href="images/gallery/1.2.1-privat-menus.png"><img src="images/gallery/1.2.1-privat-menus.png" width="640"></a><br><sub>/privat shop · koruma menüsü · baskın kalkanı · giriş ve çıkış mesajı</sub></p>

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

`/donateshop` — `shop.yml` dosyasından bir menü. Her ürün: slot, simge, ad, açıklama (`%price%`), fiyat, para birimi, konsol komutları (`%player%`, `%uuid%`), yetki ve `once` (oyuncu başına bir satın alma). Oyuncunun dilinde yazılar: `{t:anahtar}` — `lang/*.yml` içinden bir satır, `{key:<şablon>}` — o kasanın anahtarının adı. Mağazadaki kasa anahtarları eşyadır (`... 1 item`).

**Her haritaya kendi mağazası (1.3.4).** `shop.yml` içindeki `shops:` her haritanın mağazasını tutar: `shops.hub` — yalnızca rütbeler (yakut karşılığı VIP, VIP+, Premium, Deluxe, Legend, Ultra, hemen verilir), `shops.default` — kendi bölümü olmayan her harita için anahtarlar ve kitler, başlıkta harita adı; kendi haritan için `shops.virus:` vb. ekle. Para mağazanın haritasından alınır. `/donateshop virus`, `shop:virus` düğmesi veya `/ibholo create shop virus` Virus mağazasını her yerden açar; hub'dan başka harita için alınan ürün oyuncu o haritaya girene kadar bekler (`delivery: map`, rütbeler — `delivery: now`). `donation-shop.disabled-maps: [hub]` — orada `shops.default` açılmaz. Eski bir `shop.yml` (yalnızca `items`) açılışta kendiliğinden dönüştürülür: ürünlerin `shops.default` içine gider, hub mağazası eklenir, eski dosya `shop-old.yml` olarak saklanır.

**Kendi mağazaların, rütbeye özel ürünler ve indirimler (1.3.5).** Harita mağazalarının yanında `shops:` her isimde mağaza alabilir: `map: anarchy` ile `shops.vip:` Anarchy'de ikinci bir mağazadır (`map:` yoksa — oyuncunun bulunduğu harita). `/donateshop vip`, `shop:vip` düğmesi veya NPC'si (`/ibtrader set <id> action shop:vip`, Citizens'tan `ibe open %player% shop:vip`) ya da `/ibholo create shop vip` hologramıyla açılır. Tab yalnızca oyuncunun açabileceği mağazaları önerir.
- Mağazada `permission` / `permission-name` — kimin açabileceği; diğerleri «Bu mağaza yalnızca VIP için» görür.
- Üründe `permission` / `permission-name` — ürün görünür, açıklamasında «🔒 Yalnızca Legend için» yazar, satın alınamaz. Mağazada `hide-locked: true` bunun yerine böyle ürünleri gizler (varsayılan kapalı).
- `owned-permission: "group.vip"` — buna zaten sahip olan «✔ Zaten sende var» görür ve iki kez ödemez (hub rütbelerinde var).
- `once: true` — satın aldıktan sonra üründe «✔ Satın alındı» görünür.
- Mağazada veya üründe `discounts: {"group.vip": 5, "group.legend": 15}` — oyuncunun en büyük indirimi geçerlidir, eski fiyatın üstü çizilir. Hub'da bu bir sonraki rütbeye indirimdir.
Yeni `shop.yml` hazır örnekler içerir: `vip` (yalnızca VIP, içinde Legend'a özel ürün), `legend` (tek seferlik ürünler), `mixed` (herkese, VIP, Premium, Legend ürünleri karışık, rütbe indirimleri). Örnekler mevcut bir `shop.yml` dosyasına da bir kez kendiliğinden eklenir (`vip` ve `mixed` `anarchy` üzerinde, `legend` `survival` üzerinde — `map:` değerini kendi haritalarına göre değiştir ya da kaldır); kendi mağazaların kalır, silinen örnekler geri gelmez. Hub mağazası standart rütbeleri satıyorsa ona da bir kez sonraki rütbe indirimi ve «Zaten sende var» eklenir; fiyatların değişmez.

<p align="center"><a href="images/gallery/1.3.5-rank-shop.png"><img src="images/gallery/1.3.5-rank-shop.png" width="420"></a><br><sub>Rütbe mağazası: her rütbeye ayrı ürün</sub></p>

<p align="center"><a href="images/gallery/1.3.6-shop-holograms.png"><img src="images/gallery/1.3.6-shop-holograms.png" width="720"></a><br><sub>shop-vip, shop-legend ve shop-mixed hologram şablonları</sub></p>

**4 adımda kendi mağazan (1.3.6).**
1. `shop.yml` içinde `shops:` altındaki isimli bir mağazayı (örneğin `mixed`) kopyala ve kendi adını ver, örneğin `prizes:`; `map:`, `title: "&aÖdüller · %map%"` ve ürünlerini ayarla.
2. `/ibe reload` — eklenti `holograms-templates.yml` içine `shop-prizes` hologram şablonunu kendisi oluşturur (başlık mağazadan alınır, tıklama onu açar). Renk, simge ve satırları orada her şablon gibi değiştir.
3. Yerleştir: `/ibholo create shop-prizes`.
4. Kendi `map:` değeri olmayan mağaza oyuncunun bulunduğu haritada açılır. Hub'dan seçilen bir harita için satmak üzere haritayı ekle: `/ibholo create shop-prizes anarchy` — hologram Anarşi'yi gösterir ve mağazayı Anarşi parasıyla açar (alınanlar Anarşi'de verilir). Aynısı `/donateshop prizes anarchy` komutu veya `shop:prizes:anarchy` düğmesiyle.
4. Ya da mağazayı başka yere bağla: düğme `/ibholo create button shop:prizes` («Ödüller» yazar), NPC `/ibtrader set <id> action shop:prizes`, Citizens ve diğer NPC eklentileri — konsol komutu `ibe open %player% shop:prizes`, ya da `/donateshop prizes`.
Şablon bir kez oluşturulur: silersen geri gelmez (liste `holograms-templates.yml` sonundaki `shop-templates-made`; yeniden oluşturmak için adı oradan kaldır).

<p align="center"><a href="images/gallery/1.1-shop-loan.png"><img src="images/gallery/1.1-shop-loan.png" width="620"></a><br><sub>Bağış mağazası · krediler</sub></p>

**Kampanyalar (1.4.0).** `shop.yml` içinde bir üründe:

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
| `shop-vip` · `shop-legend` · `shop-mixed` | `shop.yml` örnek mağazaları kendi renklerinde: altın VIP, mor Legend, mavi herkes için mağaza; tıkla — o mağaza (`shop:vip` …) | `/ibholo create shop-vip` |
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
| `balance` · `daily` · `welcome` | **kişisel**: herkes kendi parasını, serisini, adını görür | `/ibholo create balance` |
| `button` | menü açan bir düğme | `/ibholo create button shop` |

Tüm düğmeler bu tek şablonu kullanır; yazı eylemden gelir (`casino:jackpot` → «Jackpot», `shop:prizes` → mağaza adı), simge kendiliğinden seçilir (`icon: auto`). `holograms-templates.yml` içinde `button` değiştirirsen tüm düğmeler değişir; tek bir düğme farklı görünsün istersen `button` şablonunu yeni adla kopyala (`button-gold`, `needs: action`) ve `/ibholo create button-gold casino:jackpot` ile yerleştir.

Örnek — altın düğme: bunu `holograms-templates.yml` içindeki `templates:` altına ekle, `/ibe reload`, sonra `/ibholo create button-gold casino:jackpot` (ya da başka bir eylem).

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
/ibholo set old line-spacing 0.2                         # şeritler arası boşluk (lines modu), satırın kesri olarak
/ibholo set old padding-top 0.5                          # kesir olur: 0.3, 0.5, 1.5 (padding-bottom da)
```

`world-survival`, `world-anarchy` ve `world-hub` portalların üstü için hazır tabelalardır: animasyonlu başlık, renkli arka plan, metinler sunucu dilinde. `world-hub` kişiseldir: her oyuncuyu adıyla karşılar ve toplamda ve her haritada kimin çevrimiçi olduğunu gösterir (`%ibeco_online_maps%`). Kendi dünyan için herhangi birini `holograms-templates.yml` içinde kendi adınla kopyala. `lines` modunda her satır ayrı bir şerittir; kişisel hologramlarda arka plan hep tektir.

**Birden çok satır ve sabit hologram (1.4.2).** `/ibholo text virus add &fYeni bir dünya keşfet!\n&eTrenler • Tekneler • Ulaşım\n&aMaceraların burada başlıyor!` tek komutla üç satır ekler (aralarında `\n`). Tek komutla birden çok ayar: `/ibholo set virus width 340 padding 6 padding-top 0.3 padding-bottom 0.3`. Bir sohbet mesajı 256 karakter alır — uzun listeyi iki komuta bölün. Varsayılan olarak hologram her oyuncuya döner; `/ibholo set <ad> facing fixed` onu durduğunuz yere bakar şekilde dondurur (önüne geçip komutu yazın), `facing north|south|east|west` veya derece — yönlere göre, `facing vertical` — yalnızca sağa sola döner, `facing player` — yeniden takip eder.

Tüm animasyonlar kapalı: `holograms.animations: false`. Metinler, renkler, simgeler ve kendi şablonların `holograms-templates.yml` içinde — her satır `{anim:…}`, `{bar:…}`, `{if:…}` ve `%placeholder%` kullanabilir; dosya her şeyi açıklar.

<a id="personal-holograms"></a>
**Kişisel hologramlar**

`balance`, `daily`, `welcome` ve `personal: true` olan her şablon her oyuncuya kendi sayılarını gösterir: tek hologram, ama herkes kendi bakiyesini, serisini ve adını görür. Her oyuncu placeholder'ı çalışır, diğer eklentilerin PlaceholderAPI placeholder'ları da.

<a id="hologram-buttons"></a>
**Tıklanabilir hologramlar ve düğmeler**

Sağ tık bir menü açar: `top` hologramı topu, `lottery` — bileti, `daily` — ödülü açar. Herhangi bir hologram: `/ibholo set <ad> click <eylem>`; ayrı düğme: `/ibholo create button <eylem>`. Bir top, gösterdiği haritanın topunu açar (hub'daki Anarşi topu Anarşi topunu açar). Döviz, hedef, piyango, sigorta ve ödül tıklamaları ayrıca sohbete, komutu sohbet satırına koyan düğmeler gönderir — `/exchange rubies dollars `, `/goal give fountain `, `/lottery buy 1`, `/insurance buy 7`, `/bounty set ` —; oyuncu tamamlar ve Enter'a basar.

Eylemler: `bank`, `top`, `history`, `shop[:<map|shop>]`, `pay`, `daily`, `lottery`, `goals`, `realty`, `privat-shop`, `exchange`, `toprewards`, `bounty`, `sell`, `halloffame`, `mapmoney`, `account`, `insurance`, `referral`, `trader:<id>`, `case:<id>[:<map>]`, `casino`, `casino:<game>[:<map>]`, `command:<oyuncu komutu>`, `console:<%player% içeren konsol komutu>`. Aynı eylemler başka eklentilerin NPC'lerinden de menü açar: `ibe open %player% <eylem>`.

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

<a id="public-top"></a>
### Herkese açık sıralama ve bildirimler

- **Herkese açık sıralama** — oyuncular için `http://<sunucu-ip>:8156/`: tüm zamanlar, haftalık ve günlük sıralama, para birimi ve harita sekmeleri, kafalar. Giriş yok, yalnızca adlar ve miktarlar.
- **Bildirimler** — para geldiğinde hotbar üzerinde `+500$` ve bir ses.
- **NPC'ler ve düğmeler** — Citizens, FancyNpcs veya DecentHolograms'tan konsol komutu olarak `ibe open %player% bank|top|shop|daily`.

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

- `/eco history <oyuncu>` her satırda `#id` gösterir — tık veya `/eco undo <id>` geri alır (bir ödeme gönderene döner).
- `/eco stats 7` — türe göre oluşan ve kaldırılan para; web panelinde gün, hafta, ay ve yarım yıl grafikleri var.
- `/ibe menu` — yönetici menüsü: oyuncular, bakiyeler, geçmiş, tek tıkla verme ve alma.
  - Tıklama başına miktar `admin-menu.step` (varsayılan 100): sol tık — ver, sağ tık — al, Shift ile — ×10.
  - **Harita** düğmesi (sağ alt, 1.4.4): dolarların ve diğer harita paralarının hangi haritada verilip alınacağı. Sol tık — sonraki harita, sağ tık — önceki; açıklama seçileni işaretler. Menüdeki bakiyeler o haritanındır.
  - Hub (`no-income-maps`) asla sunulmaz: oyuncu hubdaysa parası olan ilk harita seçilir. Yakutlar ve diğer genel para birimleri her haritada aynıdır.
  - Örnek: oyuncu hubda ve Anarchy’de 1000$ gerekiyor → `/ibe menu` → kafası → «Anarchy» olana kadar **Harita** → dolarlara Shift + sol tık.

<p align="center">
<a href="images/gallery/1.1-undo-confirm.png"><img src="images/gallery/1.1-undo-confirm.png" width="380"></a>
<a href="images/screenshots/10-admin-menu.png"><img src="images/screenshots/10-admin-menu.png" width="380"></a><br>
<sub>/eco history — tıklayınca geri alır · /ibe menu</sub>
</p>

<a id="backups"></a>
### Yedekler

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


<a id="template-texts"></a>
### Şablon metinleri ve `{t:…}` anahtarları

Hologram, tüccar ve kasa şablonları metinleri `{t:ht-top-title}` gibi anahtarlarla gösterir. Anahtar, sunucu dilindeki (`language`; kişisel hologramlarda oyuncunun dilindeki) `lang/<dil>.yml` dosyasından bir satırdır; bu yüzden dil değişince her şey birden çevrilir. Şablon dosyalarında her anahtarın yanında metnini gösteren bir ipucu vardır: `{t:ht-top-title}   # ht-top-title: «Самые богатые» / "Richest players"`.

| Anahtarlar | Nerede |
|---|---|
| `ht-*` | hologramlar (`holograms-templates.yml`) |
| `trader-preset-*` · `trader-sub-*` · `trader-hint-*` | tüccar adları, alt yazılar ve "tıkla" satırı (`traders-templates.yml`) |
| `case-name-*` · `case-rarity-*` · `totem-name-*` | kasa adları, nadirlikler, büyülü totemler (`cases-templates.yml`) |

- **Her yerde değiştir:** anahtarı `plugins/IBEconomy/lang/<dil>.yml` içinde bul, metni düzenle, `/ibe reload`. Bu anahtarı kullanan tüm hologramlar, tüccarlar ve kasalar değişir.
- **Tek yerde değiştir:** şablonda anahtar yerine kendi metnini yaz, örneğin `name: "&e&lMadenci Ali"`. Kendi metnin her dilde aynı kalır.
- Güncellemeler metinlerinin üzerine asla yazmaz: eklenti yalnızca eksik yeni anahtarları ekler.

---

<a id="traders"></a>
## 15. Tüccarlar (NPC)

Kendi tüccarların, Citizens veya başka eklenti olmadan: bir mob — her meslekten ve biyomdan köylü, gezgin tüccar, piglin... — yerinde durur, oyunculara döner, ölümsüzdür ve başının üstünde animasyonlu bir adı vardır. Tıklamak penceresini açar. Bedrock oyuncuları her zamanki gibi tıklar.

Tüccarlar WorldGuard veya başka bir korumanın mobları yasakladığı yerlerde bile görünür (hub'da `mob-spawning deny`). Taşınamaz, itilemez, vurulamaz; bir şey tüccarı kaydırırsa yerine döner. Her mob tüccar olabilir (`/ibtrader create <id> <mob>`, Tab tüm listeyi gösterir: zombie, witch, pig, panda...), bosslar ve zırh standları hariç. Tüccar güneşte yanmaz (zombiler, iskeletler), başka moba dönüşmez (zombi boğulmuşa, piglin zombiye, köylü cadıya) ve ışınlanmaz (endermanlar).

**Tüccarın üstündeki yazı** (1.4.1) bir hologram şablonudur — `holograms-templates.yml` içindeki `trader`, her ayar orada açıklanır. Onu değiştirin, tüm tüccarlar değişsin: satırlar, renkler, animasyonlar, genişlik, arka plan, boyut, çerçeve, hatta placeholder'lı kişisel satırlar. Bazı tüccarlara kendi görünüm: `trader` bloğunu kopyalayın, adını değiştirin (`trader-vip`), `/ibe reload` ve `/ibtrader set <id> label trader-vip` (`label default` — geri, `label off` — basit yazı). Satırlarda: `{trader-name}`, `{trader-name-plain}`, `{trader-subtitle}`, `{trader-hint}`. Alttaki ipucu: `/ibtrader set <id> hint off` — yok, `hint <metin>` — kendi, `hint on` — moda göre. Tüm tüccarların şablonu — `config.yml` içinde `traders.label-template`.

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
| `banker` · `exchanger` · `realtor` · `privat-seller` · `lottery` | bankayı, döviz bürosunu, `/realty`, koruma bloklarını, piyangoyu açar | action |
| `croupier` | [kumarhane](#casino) menüsünü açar (ya da tek oyun: `action casino:<oyun>`) | action |
| `coin-merchant` | köylü penceresinde [paralar](#banknotes) karşılığı eşya | merchant |
| `auctioneer` · `postman` · `quest-giver` · `pass-keeper` · `event-herald` | [açık artırmayı](#auction), [postayı](#mail), [görevleri](#quests), [sezon kartını](#season-pass), [etkinlik listesini](#economy-events) açar; haritayla: `/ibtrader set <id> action auction:anarchy` | action |
| `shop-clerk` · `case-keeper` · `buyer` · `bounty-hunter` · `insurance-agent` · `daily-gift` | bağış mağazasını, bir kasayı (`case:common` — kendininkiyle değiştir), `/sell`, kelle ödüllerini, sigortayı, günlük ödülü açar | action |

Sonda harita verilirse görevli hemen o haritanın menüsünü açar: `/ibtrader create auk auctioneer anarchy` (ayrıca quest-giver, pass-keeper, shop-clerk, case-keeper, croupier).

<a id="trader-shop"></a>
### Dükkân — para karşılığı alır ve satar

Eşyayı eline al: `/ibtrader additem <id> <satış fiyatı> <alış fiyatı> [adet] [stok]` (`0` — satmaz / almaz; eşya adı ve büyüleriyle bütün olarak kaydedilir). `/ibtrader addcommand <id> <fiyat> <komut>` bir komut satar — rütbe, kit; simge eldeki eşyadır.

- Sol tık bir parti alır, Shift — bir kerede 8; sağ tık satar, Shift — hepsini. Alttaki düğme alma / satma arasında geçiş yapar (Bedrock'ta kullanışlı).
- Alıcı (`ore-buyer`, `hunter`...) sadece satın alır: oyuncu kendi madenini veya ganimetini sağ tıkla satar; böyle bir eşyaya sol tık bunu hatırlatır.
- Tüccarın durduğu haritanın parası. Alımlar hazineye gider (`buy-to-treasury`); tüccarın aldıkları yeni paradır ya da hazine öder (`sell-from-treasury`).
- `traders.yml` içinde eşya başına: `stock` ve `restock-minutes`, oyuncu başına `daily-limit`, `permission`, değişken alış fiyatı (her `price-drop-step` satışta `price-drop-percent`, `price-min-percent` altına inmez, her saat toparlanır).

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

Bir hologram ya da düğme tüccar açabilir: `/ibholo set <ad> click trader:<id>`. Yerleştirilen tüccarlar `traders.yml`, şablonlar `traders-templates.yml`, stok `traders-state.yml` içinde saklanır. → [Ayarlar](CONFIG.tr.md#traders) · [Şablon metinleri](#template-texts)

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

`config.yml` tüm kasalar için **varsayılanı** tutar: blok üzerinde `cases.animation`, bloksuz (hologram, NPC, `/ibe open`) `cases.menu-animation`. Her kasanın `cases-templates.yml` içinde **kendi** `animation:` satırı olabilir — o zaman o kullanılır, diğer kasalar varsayılanda kalır. Hazır kasalar: `daily` — `spin`, `common` — `roulette`, `rare` — `beam`, `donate` — `wheel`, `legendary` — `quad`. Bloksuz açılınca `roulette`, `wheel`, `blind` ve `quad` orada da çalışır; `circle`, `spin` ve `beam` `menu-animation` olur. Destansı ve efsanevi ödüllerde havai fişek ve sohbet ile Discord'da duyuru olur.

| Animasyon | Oyuncular ne görür |
|---|---|
| `circle` (varsayılan) | ödüller bloğun üstünde döner ve tek tek kaybolur; çıkan ödül ortaya yükselir |
| `spin` | bloğun üstündeki eşya hızla değişir, yavaşlar ve ödülde durur |
| `beam` | kasadan bir ışık sütunu yükselir, ödül parıltıyla yukarı uçar |
| `quad` | oyuncunun çevresinde 4 sandık belirir ve sırayla açılır; ödül sonuncusundadır |
| `roulette` | CS:GO'daki gibi rulet menüsü (`menu-animation` için varsayılan) |
| `wheel` | ödüller menüde daire şeklinde durur, bir ışık dolaşır ve ödülde durur |
| `blind` | 7 kapalı kart — oyuncu birini seçer (20 saniye sonra kendiliğinden açılır) |

Blok üzerindeki animasyon sırasında sandığın, ender sandığının, shulker'ın ya da varilin kapağı açılır ve yeniden kapanır.

<p align="center"><a href="images/gallery/1.3.1-case-opening.png"><img src="images/gallery/1.3.1-case-opening.png" width="820"></a><br><sub>Kasa menüleri, çark, kart seçme, blok üzerinde açılış, mağazada eşya anahtarlar ve /ibcase keys</sub></p>

<a id="case-look"></a>
### Kasanın görünümü

Aşağıdaki her ayar `config.yml` içindeki `cases` bölümünde (tüm kasalar için varsayılan) bulunur ve tek bir kasa için `cases-templates.yml` içinde verilebilir. Kasadaki satır geçerlidir; satır yoksa `config.yml`deki varsayılan. İki dosya başka hiçbir şekilde birbirini ezmez.

| Ayar | Değerler |
|---|---|
| `effect` | kasanın çevresindeki parçacıklar: `helix` (sarmal) · `ring` (halka) · `vortex` (girdap) · `beacon` (sütun) · `sparkle` (kıvılcım) · `flame` · `none`. Varsayılan `ring`; hazır kasalar: `daily` sparkle, `common` ring, `rare` vortex, `donate` helix, `legendary` beacon |
| `effect-color` | parçacık rengi `"#RRGGBB"`; boş — efektin kendi rengi |
| `above` | kasanın üstünde ne durur: `none` (sadece yazı, varsayılan) · `key` (anahtar) · `preview` (ödüller sırayla) |
| `hologram` | kasanın üstündeki yazı: `true` (varsayılan) / `false` |
| `animation` | açılış animasyonu, yukarıdaki tabloya bakın |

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

- Tüm içerik `cases-templates.yml` içindeki `cases` bölümündedir: `price` ve `currency` (`dollars` ya da `rubies`), `key`, `free-every-hours`, `daily-limit`, `pity` ve `rewards` listesi. Sonra — `/ibe reload`.
- Yeni kasa — bir şablonu yeni adla kopyala (`vip-case:`), değiştir ve yerleştir: `/ibcase create spawn3 vip-case`.
- Elindeki eşyayı adı ve büyüleriyle ekle: `/ibcase additem <şablon> <nadirlik> <ağırlık>`; ağırlık ne kadar büyükse o kadar sık çıkar — oyuncular menüde yüzdeleri görür.
- Yerleştirilen kasalar `cases.yml` içindedir (dünya, blok, şablon); `/ibcase delete <id>` kasayı kaldırır, blok sıradan blok olarak kalır.

<a id="case-own"></a>
### Kendi kasanız

1. `cases-templates.yml` içinde (`cases` bölümü) herhangi bir şablonu yeni bir id ile kopyalayın, örneğin `vip-case:`. Id komutlarda ve yer tutucularda yazdığınızdır; `name` oyuncuların gördüğüdür.
2. `name`, `icon`, nasıl açılacağını (`key`, `price` + `currency`, `free-every-hours`) ve isterseniz kendi `animation`, `effect`, `above` ayarlarını verin. Sonra `/ibe reload`.
3. 6 blok içindeki **herhangi bir bloğa** — sandık, shulker, varil, fener, süs bloğu — bakın ve `/ibcase create vipspawn vip-case` yazın.
4. Elinize **herhangi bir eşya** alın — büyülü, yeniden adlandırılmış, açıklamalı, geliştirilmiş — ve `/ibcase additem vip-case epic 5` yazın. Eşya olduğu gibi kaydedilir; her ödül için tekrarlayın. Para, rütbe, anahtar, totem ve komutlar `rewards` içine elle yazılır.
5. Anahtarlar: `/ibcase givekey <oyuncu> vip-case 1 item`, mağazada — `ibcase givekey %player% vip-case 1 item`. Yer tutucular aynı id'yi kullanır: `%ibeco_case_keys_vip-case%`, `%ibeco_case_keys_items_vip-case%`, `%ibeco_case_keys_total_vip-case%`.

Ya da dosyayı açmadan kasayı tamamen oyunda kurun — her şey hemen `cases-templates.yml` dosyasına kaydedilir, yeniden yükleme gerekmez:

```text
/ibcase template create vip-case                                                               # boş bir kasa
/ibcase template create vip-case donate                                                        # donate kopyası
/ibcase template set vip-case name &d&lVIP case                                                # oyuncuların gördüğü
/ibcase template set vip-case icon|price|currency|key|animation|effect|above|hologram <value>  # simge, fiyat, anahtar, animasyon, parçacık...
/ibcase template set vip-case animation default                                                # config.yml'deki değere dön
/ibcase template info vip-case                                                                 # ayarlar ve numaralı ödüller
/ibcase template removeitem vip-case 3                                                         # 3 numaralı ödülü kaldır (yöneticiler numaraları kasa menüsünde de görür)
/ibcase template delete vip-case                                                               # sil (yalnızca hiçbir blokta durmuyorsa)
```

```yaml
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
- **Bağış mağazası, anahtarlı her kasa için eşya anahtar satar**: `shop.yml` içinde `ibcase givekey %player% <şablon> 1 item`. Anahtarın adı ve mağaza yazıları oyuncunun dilindedir (`{key:donate}`, `{t:shop-price}`). `item` olmadan komut sanal anahtar verir — yöneticiler, sıralama ödülleri, promosyon kodları ve sitedeki yüklemeler için kullanışlıdır.
- Kasadan çıkan anahtar **sanaldır**: sohbet «sanal anahtar» yazar ve nerede olduğunu söyler (`/ibcase keys`, kasa menüsü).
- Bir düğme, hologram ya da NPC kasa menüsünü açar: `/ibholo set <ad> click case:donate`, `/ibe open <oyuncu> case:donate`.

<a id="case-prizes"></a>
### Ödüller, rütbeler ve adalet

- Ödül bir eşya (elden adı ve büyüleriyle kaydedilir), herhangi bir para birimi, süreli rütbe (`{rank: vip, time: 7d}`), başka bir kasanın anahtarı, büyülü totem, TP seviyesi ya da herhangi komutlar olabilir.
- Rütbeler `cases-templates.yml` içindeki (`ranks`) LuckPerms gruplarıdır: 30–55 ağırlıklı Vip, Vip+, Premium, Deluxe, Legend, Ultra. Adlarını değiştir, kendininkileri ekle; süreli rütbe `parent addtemp ... accumulate` kullanır, oyuncunun zaten olanı uzar.
- Oyuncunun kendininkinden **düşük** bir rütbe çıkarsa ödül yeniden çekilir (`lower-rank: reroll`, varsayılan). `lower-rank: compensate` ile oyuncuya harcadığı — anahtar ya da para — geri verilir ve tekrar açabilir.
- 1.3.6'dan beri oyuncunun **zaten sahip olduğu** rütbe için de aynısı geçerli: iki kez çıkmaz. Kasa menüsünde böyle bir rütbede «✔ Zaten sende var» (ya da «✔ Daha yüksek rütben var») ve «Yerine başka bir ödül çıkar» yazar (`compensate` ile — anahtar ya da para iade edilir).
- Garanti (`pity`): üst üste N açılışta destansı ödül çıkmazsa sıradaki destansı ya da daha iyisidir. `daily-limit` — günlük açılış, `free-every-hours` — ücretsiz açılış.
- Ödül animasyondan önce kaydedilir: oyuncu çıkarsa ya da sunucu durursa sonraki girişinde alır.

<a id="totems"></a>
### Totemler

Sıradan **ölümsüzlük totemi** basit bir ödüldür. **Büyülü totemler** ikinci eldeyken çalışır ve günleri dolunca kaybolur (`cases-templates.yml` içinde `totems`):

| Totem | Etki |
|---|---|
| `luck` | Şans ve `/sell` için **+%20 para** |
| `miner` | Acele II |
| `night` | Gece görüşü |
| `speed` | Hız II ve zıplama |
| `keeper` | envanterde olması yeter: ölünce eşyalar ve TP kalır, totem kırılır |

Totemler atılamaz ve yere konamaz. Elle vermek: `/ibcase givetotem <oyuncu> luck 3`.

Yerleştirilen kasalar `cases.yml`, içerik ve fiyatlar `cases-templates.yml` içinde saklanır. → [Ayarlar](CONFIG.tr.md#cases) · [Şablon metinleri](#template-texts)

---

<a id="casino"></a>
## 17. Kumarhane

Tek menüde dokuz oyun: `/casino` her oyun için güzel bir simgeyle bir pencere açar — tıklamak oyunu açar. Kumarhane **varsayılan olarak kapalıdır** (`casino.enabled: false`): bu bir şans oyunudur, yalnızca kurallarınızın izin verdiği yerde açın. Her oyun ayrı kapatılabilir; her birinin kendi komutu, takma adları, para birimi, bahis sınırları ve hızlı bahis düğmeleri vardır.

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
| `/ah sell 40 rubies` · `/ah sell 40 16 rubies` | Yakut karşılığı (`auction.currencies` içindeki herhangi bir para). |
| `/ah bid 1000` · `/ah bid 10 rubies` | Teklifli açık artırma: başlangıç 1000, `bid-duration-hours` (24 saat) sürer. |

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

`/mail` (ayrıca `/parcels`) — posta kutusu. Buraya sığmayan alımlar, kaldırılan ve süresi dolan ilanlar, kazanılan açık artırmalar ve paketler gelir. Her eşya bir haritaya aittir: yalnızca orada alınabilir (hub'da nerede beklediğini görürsün). Tık — al, huni — hepsini al, notu sağ tık atar. Girişte oyuncu kaç eşyanın beklediğini görür.

`/mail send <oyuncu> [not]` — elindeki eşyayı bulunduğun haritada bir oyuncuya (çevrimdışı da olsa) gönder. `parcels: false` paketleri kapatır.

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

İzinler: `ibeconomy.auction` (herkes) — `/ah` ve `/mail`; `ibeconomy.auction.admin` (op) — `/ah admin`.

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

`/quests` (ayrıca `/tasks`) — her gün oyuncu `config.yml` havuzundan `daily-count` (3) görev ve her hafta `weekly-count` (2) görev alır. Her oyuncunun kendi seti vardır; gün ya da hafta boyunca değişmez. Biten görev hemen öder: yapıldığı haritada para, komutlar ve sezon kartı XP'si.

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

```yaml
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

Takvime göre etkinlikler: belirli gün ve saatlerde çarpanlar çalışır. Başlangıç ve bitiş sohbette duyurulur. `config.yml` içindeki örnekler kapalıdır — istediklerini aç.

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

**Oyuncular ne görür**
- **Sunucu ve istemci 1.21.6 veya daha yeni** — düğmeleri sütunlarda olan gerçek bir Minecraft penceresi (diyalog). **Para gönder** «Oyuncu adı» ve «Miktar» alanları ve **Onayla** düğmesi olan bir form açar. Kaynak paketi gerekmez.
- **Diğerleri** — 1.21.6 altı sunucu, ViaVersion ile eski istemci, Bedrock oyuncusu — aynı düğmelerle sandık menüsü alır. Alanlı bir düğme komutu sohbet satırına koyar.
- Paper, Purpur, Folia, Spigot ve hibritlerde (Youer, Mohist, Arclight) çalışır: pencere vanilla `/dialog` komutuyla açılır.

**Özellik pencereleri.** 1.21.6+ sürümde düğmeler pencere de açar: **banka** (seviye, birikim, faiz, miktar alanıyla yatır / çek, hepsi, seviye yükselt), **mevduat** (planlar, aç — listeden plan ve miktar, kapat), **döviz** (listeden çift ve miktar), **piyango**, **sigorta**, **kelle ödülleri**, **ortak hesaplar**, **hedefler**, **günlük ödül**, **top**. `/bank` de banka penceresini açar. Eşyalı ekranlar sandık kalır. `menu.dialog-screens: false` — eski menüler.

**Yönetici bölümü** — `/ibmenu admin` veya alttaki **Yönetim** düğmesi (`ibeconomy.menu.admin` yetkisi, OP'lerde var): oyuncular, para ver / al / ayarla (form), oyuncu geçmişi, hazine, hologramlar, tüccarlar, yedek, güncellemeler, yenileme. Her düğme ayrıca kendi yetkisini ister.

**«≡ Ana menü» düğmesi (1.4.4).** Ana menüden açılan sandık menülerinde — banka, geçmiş, yönetici menüsünün oyuncu listesi, mağazalar, listeler — sol altta bir pusula var: tek tıkla ana menüye, geldiğiniz bölüme (normal veya **Yönetim**) dönersiniz. Örnek: **Yönetim** → **Oyuncular** → kafalar → pusula → yine yönetici bölümü. Oyuncu bakiyeleri penceresinde ok yine oyuncu listesine götürür. Düğme yalnızca boş bir yuvaya konur; kapatmak için `menu.home-button: false`.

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

**Kendi düğmeleriniz** — `config.yml` → `menu.buttons` (ve `menu.admin.buttons`):
```yaml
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

Daha kısa mı? `menu.command: menu` veya `menu.aliases: [menu, m]` — o zaman `/menu` da çalışır (başka eklenti kullanmıyorsa).

→ [Ayarlar](CONFIG.tr.md#main-menu)

---

<p align="center"><a href="#contents">↑ İçindekilere dön</a> · <a href="CONFIG.tr.md">Yapılandırma kılavuzu</a> · <a href="README.tr.md">README</a></p>
