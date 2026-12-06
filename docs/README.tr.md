<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · **Türkçe** · [中文](README.zh.md)

**Yapılandırma rehberi, her ayar açıklanmış:** [English](CONFIG.md) · [Русский](CONFIG.ru.md) · [Українська](CONFIG.uk.md) · [Deutsch](CONFIG.de.md) · [Español](CONFIG.es.md) · [Français](CONFIG.fr.md) · [Polski](CONFIG.pl.md) · [Português](CONFIG.pt.md) · [Türkçe](CONFIG.tr.md) · [中文](CONFIG.zh.md)

<p align="center"><a href="https://www.spigotmc.org/resources/ib-economy-multi-currency-per-map-balances-bank.141083/"><b>SpigotMC</b></a> · <a href="https://github.com/mdreval/IBEconomy/releases/latest"><b>GitHub Releases</b></a></p>

<p align="center">
  <a href="images/screenshots/01-balance.png"><img src="images/screenshots/01-balance.png" alt="Her haritada bakiye" height="110"></a>
  <a href="images/screenshots/06-history.png"><img src="images/screenshots/06-history.png" alt="İşlem geçmişi" height="110"></a>
  <br>
  <a href="images/screenshots/03-bank.png"><img src="images/screenshots/03-bank.png" alt="Banka" height="190"></a>
  <a href="images/screenshots/04-banknote.png"><img src="images/screenshots/04-banknote.png" alt="Çek" height="190"></a>
  <a href="images/screenshots/09-baltop.png"><img src="images/screenshots/09-baltop.png" alt="En zengin oyuncular" height="190"></a>
</p>

# IB Economy

Minecraft sunucuları için çok para birimli bir ekonomi eklentisi. Mağazalar ve meslekler için bir ana para birimi, istediğin kadar ek para birimi (örneğin bağış parası), her harita için ayrı bakiye, faizli banka, çekler, döviz, ortak hesaplar, dupe koruması, yedekler ve web paneli. Ücretsiz; kaynak kodu okunabilir, ancak kopyalamak ve değiştirmek için yazarın izni gerekir.

## Özellikler

- **Birden fazla para birimi.** Her para birimi `currencies/` içinde bir dosyadır: ad, sembol, ondalık, başlangıç bakiyesi, sınırlar, transfer vergisi, bekleme süresi, kendi komutu (`/rubies`).
- **Haritaya göre bakiye.** Dünyalar haritalarda toplanır (Survival, Anarşi, Hub...). Bir para biriminin her haritada ayrı bakiyesi ya da tüm sunucu için tek bakiyesi olabilir. Para kendi haritasında kalır: transferler, banka, ortak hesaplar ve çekler tek bir harita içinde çalışır; Anarşi'de kazanılan para Hayatta Kalma'da harcanamaz.
- **Vault ve VaultUnlocked.** Mağazalar, meslekler, açık artırmalar ve pazarlar ana para birimini Vault üzerinden kullanır; VaultUnlocked eklentileri tüm para birimlerini görür.
- **Oyun süresi ödülü.** Her N dakikalık aktif oyunda oyuncu para alır (AFK sayılmaz). İzne göre farklı miktarlar.
- **Faizli banka.** Cüzdandan ayrı birikim, kapasite ve faiz seviyeleri. Kapatılabilir. AFK oyuncular faiz almaz.
- **Çekler.** `/withdraw 1000` parayı eşyaya çevirir. Her çek bir kez çalışır, dupe edilmiş kopya işe yaramaz.
- **Döviz.** `/exchange rubies dollars 5` senin belirlediğin kurlarla, sadece izin verilen yönlerde.
- **Ortak hesaplar.** Sahibi ve üyeleri olan klan veya kasaba hesapları.
- **Anomali koruması.** Bir oyuncu kısa sürede çok fazla para alırsa yöneticiler uyarılır; isteğe bağlı otomatik dondurma.
- **Yan hesap koruması.** Yeni oyuncu ancak `pay.min-playtime-minutes` dakika oynadıktan sonra (varsayılan 60) para verebilir (`/pay`, çekler, ortak hesaplar); böylece yan hesaplar ana hesabı besleyemez.
- **Yedekler.** Tüm bakiyelerin otomatik CSV yedekleri, tek komutla geri yükleme: `/ibeconomy restore`.
- **Web paneli.** Tarayıcıda salt okunur görünüm: toplamlar, sıralama, bir oyuncunun bakiyeleri ve geçmişi. Token ile giriş.
- **Discord.** Büyük transferler ve yönetici işlemleri webhook ile bir kanala.
- **CMI, EssentialsX ve diğerleriyle birlikte çalışır.** Bkz. [Uyumluluk modu](#uyumluluk-modu).
- CMI, XConomy, TheNewEconomy, EasyEco, EssentialsX, PlayerPoints ve herhangi bir Vault ekonomisinden **içe aktarma**.
- **10 dil**: İngilizce, Rusça, Ukraynaca, Almanca, İspanyolca, Fransızca, Lehçe, Portekizce, Türkçe, Çince. Her oyuncu mesajları oyununun dilinde görebilir.
- İlk günden **Folia** desteği.
- **Sunucu ağları** (BungeeCord, Velocity, Waterfall): tek bir ayar tüm sunucularda ortak parayı açar. Varsayılan olarak kapalı — tek sunucu için MySQL gerekmez.
- **Sunucu hazinesi (1.1).** Vergiler, kesintiler ve kayıplar yok olmaz, hazinede birikir; adminler ödülleri ve kredileri buradan öder.
- **Finans (1.1).** Faizli ve gecikme cezalı krediler, vadeli mevduat, servet vergisi, hareketsizlik vergisi, `/eco undo` ve ekonomi istatistikleri.
- **Oyun mekanikleri (1.1).** Seçilen haritalarda ölünce para kaybı, kelle ödülleri, seri bonuslu günlük ödül, piyango, yazı tura.
- **Ticaret (1.1).** Harita başına fiyat ve günlük sınırla `/sell` ve `/worth`, bağış para birimi mağazası, düzenli ödemeler (arsa kirası, VIP aidatı), kişiye özel çekler, dupe korumalı fiziksel madeni paralar.
- **Entegrasyonlar (1.1).** Klan ve kasaba bankası (SimpleClans, Towny...), DiscordSRV ile Discord bot komutları, NPC ve hologramlar için `/ibe open`, dile göre harita adları, para gelince ActionBar ve ses, günlük transfer sınırı.
- **Ticaret (1.1.2).** Eşya ve para için güvenli `/trade` penceresi, EssentialsX tarzı `[Buy]` `[Sell]` `[Trade]` mağaza tabelaları, oyuncu kafalı `/pay` menüsü, dalgalı `/sell` fiyatları.
- **Bağışlar (1.1.2).** Siteden yükleme: mağazan yalnızca bağış para birimini satar ve bir konsol komutu çalıştırır; oyuncular bunu kullanamaz, aynı ödeme asla iki kez verilmez.
- **Sıralamalar (1.1.2).** Yerleşik sıralama hologramları (genel, hafta, gün), kendi portunda herkese açık sıralama sayfası, web panelinde grafikler.
- **Sezonlar (1.2.0).** Bir harita sıfırlanmadan önce eklenti tüm bakiyeleri yedekler ve haritanın sıralamasını sezon olarak kaydeder: `/halloffame anarchy`, `/baltop anarchy season 1`.
- **Haritalar arası para (1.2.0).** `/mapmoney` kendi paranızı izin verilen rotalarla başka bir haritaya, komisyonla (ör. %30) ve tek yönlü taşır.
- **Bölge pazarı (1.2.0).** WorldGuard bölgelerini (evleri) kendi haritalarının parasıyla satma ve kiralama: `/realty`.
- **Kazanç ve madenler (1.2.0).** Kötüye kullanıma karşı korumalı mob ve cevher parası, kendiliğinden dolan madenler, gelir vergisi.
- **Topluluk (1.2.0).** Sunucu hedefleri (bağış toplama), IP kontrollü davet sistemi, ölümde para kaybına karşı sigorta, oyuncular arası borç, yan hesap koruması, promosyon kodları (hazır, kapalı).
- **Bedrock (1.2.0).** Geyser/Floodgate oyuncuları sandık menüleri yerine butonlu formlar görür.
- **Sıralama ödülleri (1.2.1).** Her hafta ve her ay her haritada en çok kazanan 3 oyuncu hazineden otomatik ödül alır (varsayılan 5000 / 3000 / 1000); yöneticiler hazineyi `/treasury add` ile doldurur.
- **Blokla koruma (1.2.1).** Altın veya elmas blok koy — çevresinde bir WorldGuard bölgesi oluşur. Hologramlar, dayanıklılık, baskınlar, ücretli baskın kalkanı, gizli korumalar ve yakut karşılığı efektler, `/phome`; anarşi ve hayatta kalma için ayrı ayarlar.
- **[SellAll] tabelası (1.2.2).** Tek tık envanterdeki her şeyi `prices.yml` fiyatlarıyla satar, `/sell all` gibi — bir madenin yanına koyun.
- **Madende otomatik toplama (1.2.2).** Madenlerde bloktan düşen her şey doğrudan onu kıran oyuncunun envanterine gider — yanındaki kimse alamaz.

## Ekran görüntüleri

<table>
<tr><td align="center" width="50%"><img src="images/screenshots/01-balance.png" alt="Her haritada bakiye"><br><sub>Her haritada bakiye</sub></td><td align="center" width="50%"><img src="images/screenshots/02-playtime-reward.png" alt="Oyun süresi ödülü"><br><sub>Oyun süresi ödülü</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/09-baltop.png" alt="En zengin oyuncular"><br><sub>En zengin oyuncular</sub></td><td align="center" width="50%"><img src="images/screenshots/03-bank.png" alt="Banka"><br><sub>Banka</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/04-banknote.png" alt="Çek"><br><sub>Çek</sub></td><td align="center" width="50%"><img src="images/screenshots/05-banknote-cash.png" alt="Çeki bozdurma"><br><sub>Çeki bozdurma</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/06-history.png" alt="İşlem geçmişi"><br><sub>İşlem geçmişi</sub></td><td align="center" width="50%"><img src="images/screenshots/11-exchange.png" alt="Döviz kurları"><br><sub>Döviz kurları</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/10-admin-menu.png" alt="Yönetici menüsü"><br><sub>Yönetici menüsü</sub></td><td align="center" width="50%"><img src="images/screenshots/12-shared-accounts.png" alt="Ortak hesaplar"><br><sub>Ortak hesaplar</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/07-info.png" alt="Eklenti bilgisi"><br><sub>Eklenti bilgisi</sub></td><td align="center" width="50%"><img src="images/screenshots/08-placeholders.png" alt="Skor tablosunda placeholder'lar"><br><sub>Skor tablosunda placeholder'lar</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/14-discord-bot.png" alt="Discord botu: !balance ve !top"><br><sub>Discord botu: !balance ve !top</sub></td><td align="center" width="50%"><img src="images/screenshots/13-discord-notifications.png" alt="Discord: büyük transferler ve admin işlemleri"><br><sub>Discord: büyük transferler ve admin işlemleri</sub><br><br><img src="images/screenshots/15-pay-confirm.png" alt="Büyük transfer onayı"><br><sub>Büyük transfer onayı</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/16-eco-stats.png" alt="Ekonomi istatistikleri: /eco stats"><br><sub>Ekonomi istatistikleri: /eco stats</sub></td><td align="center" width="50%"><img src="images/screenshots/17-discord-top-maps.png" alt="Discord: birden çok harita için !top"><br><sub>Discord: birden çok harita için !top</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/18-history-undo.png" alt="Geçmiş: geri almak için satıra tıkla"><br><sub>Geçmiş: geri almak için satıra tıkla</sub></td><td align="center" width="50%"><img src="images/screenshots/21-term-deposits.png" alt="[Erken kapat] düğmeli vadeli mevduat"><br><sub>[Erken kapat] düğmeli vadeli mevduat</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/19-donation-shop.png" alt="Bağış mağazası"><br><sub>Bağış mağazası</sub></td><td align="center" width="50%"><img src="images/screenshots/20-personal-banknote.png" alt="Kişiye özel çek"><br><sub>Kişiye özel çek</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/22-loan.png" alt="Krediler"><br><sub>Krediler</sub></td><td align="center" width="50%"><img src="images/screenshots/23-lottery.png" alt="Piyango"><br><sub>Piyango</sub><br><br><img src="images/screenshots/24-daily-sell.png" alt="Günlük ödül ve /sell"><br><sub>Günlük ödül ve /sell</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/26-trade-window.png" alt="Güvenli takas: pencerenin iki yarısı"><br><sub>Güvenli takas: pencerenin iki yarısı</sub></td><td align="center" width="50%"><img src="images/screenshots/25-trade-request.png" alt="Butonlu takas isteği"><br><sub>Butonlu takas isteği</sub><br><br><img src="images/screenshots/27-trade-amount.png" alt="Kendi miktarını yazma"><br><sub>Kendi miktarını yazma</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/28-hologram-top.png" alt="Hologram: en zengin oyuncular"><br><sub>Hologram: en zengin oyuncular</sub></td><td align="center" width="50%"><img src="images/screenshots/29-hologram-week.png" alt="Hologram: haftanın en çok kazananları"><br><sub>Hologram: haftanın en çok kazananları</sub><br><br><img src="images/screenshots/30-hologram-day.png" alt="Hologram: bugünün en çok kazananları"><br><sub>Hologram: bugünün en çok kazananları</sub></td></tr>
<tr><td align="center" width="50%"><img src="images/screenshots/31-sign-buy.png" alt="[Buy] tabelası"><br><sub>[Buy] tabelası</sub></td><td align="center" width="50%"><img src="images/screenshots/32-sign-trade.png" alt="Sandık üzerinde [Trade] tabelası"><br><sub>Sandık üzerinde [Trade] tabelası</sub></td></tr>
</table>

## Gereksinimler

| | |
|---|---|
| Sunucu | Spigot, Bukkit, Paper, Purpur, Folia, Youer (ve diğer Bukkit uyumlu hibritler) |
| Minecraft | 1.21.x ve 26.x — her derleme Paper 1.21.11 ve en yeni Paper 26.x üzerinde otomatik olarak çalıştırılır |
| Java | 21 veya üzeri (Minecraft 26.x sunucuları Java 25 ile çalışır) |
| İsteğe bağlı | Vault veya VaultUnlocked, PlaceholderAPI |

## Kurulum

1. `IBEconomy-<sürüm>.jar` dosyasını `plugins/` klasörüne koy.
2. Mağaza ve meslek eklentilerin Vault kullanıyorsa (neredeyse hepsi kullanır) Vault veya VaultUnlocked kur.
3. Sunucuyu başlat. Eklenti `config.yml`, `currencies/` ve `lang/` ile `plugins/IBEconomy/` klasörünü oluşturur.
4. Haritaları `world-groups`, dili `language` içine yaz, sonra `/ibeconomy reload`.

Başka bir ekonomi eklentisi kuruluysa (CMI, EssentialsX, EasyEco...), önce [Uyumluluk modu](#uyumluluk-modu) bölümünü oku.

## Başka bir eklentiden geçiş

1. IB Economy'yi eski eklentinin yanına kur.
2. Sunucuyu başlat ve şunlardan birini çalıştır:
   - `/ibe import easyeco` — EasyEco'dan bakiyeler ve haritalar (`world-groups` boşsa haritalar da kopyalanır);
   - `/ibe import essentials` — EssentialsX `userdata` klasöründen;
   - `/ibe import playerpoints rubies` — PlayerPoints'i rubies para birimine;
   - `/ibe import vault CMI` — Vault'a kayıtlı herhangi bir ekonomi eklentisinden.
   - `/ibe import cmi`, `/ibe import xconomy`, `/ibe import tne` — doğrudan SQLite veritabanlarından (tablo kendiliğinden bulunur).
3. Önizlemeyi kontrol et ve 30 saniye içinde `/ibe confirm` ile onayla.
4. Eski eklentiyi kaldır (veya ekonomisini kapat) ve yeniden başlat.

## Uyumluluk modu

`config.yml` içindeki `economy-provider` anahtarı **ana** parayı kimin tutacağını belirler:

| Değer | Ne olur |
|---|---|
| `ibeconomy` | Parayı IB Economy tutar, Vault'a kaydolur ve `/balance`, `/pay`, `/baltop` komutlarını alır. Önerilir. |
| `CMI`, `Essentials`, `XConomy`, ... | Ana para birimini belirtilen eklenti tutar. IB Economy onu Vault üzerinden okur ve değiştirir, kendi `/balance` ve `/pay` komutlarını kaydetmez, ama ek para birimlerini, bankayı, çekleri, ödülleri ve placeholder'ları sunmaya devam eder. |
| `auto` | Başka bir ekonomi eklentisi bulunursa ana parayı o tutar, yoksa IB Economy. |

Aynı parayı yalnızca bir eklenti tutabilir, bu yüzden bu bir anahtar listesi değil, tek bir değerdir.

## Sunucu ağı (BungeeCord, Velocity)

Tek sunucu için burada bir şey yapmaya gerek yok: ağ modu varsayılan olarak kapalı, MySQL gerekmez.

BungeeCord, Velocity veya Waterfall arkasında parası ortak olan birden fazla sunucu için:

1. Bir MySQL veya MariaDB veritabanı oluştur.
2. Her sunucuda `storage.type: mysql` ve aynı bağlantı bilgilerini ayarla.
3. Her sunucuda `network.enabled: true` ve benzersiz bir `network.server-name` (`survival`, `skyblock`, ...) ayarla.
4. Tüm sunucularda aynı `currencies/` dosyalarını ve aynı `world-groups` ayarını kullan.
5. Sunucuları yeniden başlat. `/ibeconomy info` "Ağ: açık" gösterir.

| Anahtar | Varsayılan | Anlamı |
|---|---|---|
| `network.enabled` | `false` | Ağ modunu aç |
| `network.server-name` | `""` | Bu sunucunun benzersiz adı |
| `network.sync` | `database` | Sunucular değişiklikleri nasıl öğrenir: `database` — aynı veritabanındaki `ibeco_sync` tablosu, kurulacak bir şey yok, yaklaşık 0,5 sn gecikme; `redis` — Redis Pub/Sub, anında, Redis sunucusu gerekir |
| `network.poll-millis` | `500` | `sync: database` ile değişikliklerin ne sıklıkla kontrol edileceği |
| `network.redis.host` · `port` · `username` · `password` · `channel` | `localhost` · `6379` · `""` · `""` · `ibeconomy` | Redis bağlantısı |

Nasıl çalışır: her bakiye değişikliği tek bir atomik komutla doğrudan veritabanına yazılır, bu yüzden bir oyuncu iki sunucuyu aynı anda kullansa bile para kaybolmaz ve iki kez harcanamaz. Diğer sunucular kısa bir "bakiye değişti" mesajı alır ve bakiyeyi yeniden okur. Başka sunucudaki oyuncuya ödeme çalışır ve "para aldın" mesajı onu orada bulur. Sıralama, geçmiş, çekler, ortak hesaplar ve koruma dondurmaları da ortaktır. Proxy'nin kendisine bir şey kurmak gerekmez.

## 1.2.2'deki yenilikler

Jar dosyasını değiştirip sunucuyu yeniden başlatın. `config.yml` bir kez kendini günceller: her koruma haritasına `hologram.lines` eklenir ve `height: 0` olan anarşi korumaları küp olur. Sonrasında ayarlar sizindir. `config.yml` içinden yanlışlıkla silinen bir bölüm varsayılan değerleriyle geri gelir.

### [SellAll] tabelası

`/sell all` gibi her şeyi tek seferde satan tabela — bir madenin veya çiftliğin yanına koyun. 1. satır `[SellAll]`, 2. satır boş (`prices.yml` içindeki her şey) ya da tek eşya (`iron_ingot`). Yöneticiler oluşturur (`ibeconomy.sign.create.sellall`); `/sell` komutu kapalıyken de çalışır.

### Madendeki ganimet bloğu kırana gider

Madenlerde bloktan düşen her şey doğrudan onu kıran oyuncunun envanterine gider — yanındaki kimse alamaz. Sığmayan yerde kalır ama onu sadece o oyuncu alabilir. Cevherden gelen deneyim de doğrudan ona gider. `mines.auto-pickup: false` ve `auto-pickup-exp: false` kapatır.

### Hayatta kalma haritalarında korumalar

`hologram.lines` her harita için hologram satırlarını seçer: `type, owner, size, durability, shield, id`. Hayatta kalma şablonu sadece tür, sahip, boyut ve ID gösterir — kalp ve baskın kalkanı yok. Korumaların dayanıklılığı olmayan yerde (`damaged-by: []`) onarım ve yükseltme menüden kalkar; efektler, kalkan ve gizli korumalar harita başına kendi `enabled: false` ayarıyla kapanır.

Korumanın yüksekliği `types` içindeki her türün `height` değeridir: `0` — dünyanın tüm yüksekliği (hayatta kalmada varsayılan), `N` — bloktan N blok yukarı ve aşağı. Anarşide korumalar küptür, `height` = (`size` − 1) / 2, çünkü bölge `height` blok aşağı iner, bloğun kendi katmanını içerir ve `height` blok yukarı çıkar (`size: 5, height: 2` → 2 + 1 + 2 = 5): demir 5x5x5, altın 7x7x7, elmas 11x11x11, zümrüt 15x15x15, netherit 31x31x31 — blok yerin altına saklanır, baskıncılar ona kadar kazar. Yeni yükseklik yeni korumalar için geçerlidir. Ayrıntı: [size ve height nasıl çalışır](CONFIG.tr.md#size-ve-height-nasıl-çalışır).

### Düzeltmeler

Her şekildeki kopya madenler (`/ibmine create <ad> copy`) artık `reset-percent` ile yenileniyor: sadece şeklin gerçek blokları sayılır, etrafındaki hava ve boşluklar sayılmaz.


## 1.2.1'deki yenilikler

Jar dosyasını değiştirip sunucuyu yeniden başlatın. `top-rewards` ve `private-blocks` bölümleri `config.yml` sonuna kendiliğinden eklenir; ayarlarınız korunur.

<p align="center"><img src="images/headers/new-1.2.1.png" alt="1.2.1'deki yenilikler" width="900"></p>

### Blokla koruma (WorldGuard)

Oyuncu bir koruma bloğu koyar (varsayılan olarak üretilmiş demir, altın, elmas, zümrüt veya netherit blok) ve çevresinde sahibi olduğu bir WorldGuard bölgesi oluşur. Sadece belirttiğin dünyalarda çalışır ve her haritanın kendi ayarları vardır: anarşi — baskınlar ve patlamalar; hayatta kalma — adil ve kalıcı korumalar (hazır şablon, varsayılan kapalı).

| Blok | Boyut | Dayanıklılık | Mağaza fiyatı |
|---|---|---|---|
| Demir blok | 5x5x5 | 1 | 5,000 |
| Altın blok | 7x7x7 | 1 | 10,000 |
| Elmas blok | 11x11x11 | 2 | 25,000 |
| Zümrüt blok | 15x15x15 | 3 | 50,000 |
| Netherit blok | 31x31x31 | 5 | 150,000 |

<p align="center"><img src="images/gallery/1.2.1-privates.png" alt="Privates" width="900"></p>

<p align="center"><img src="images/gallery/1.2.1-privat-menus.png" alt="Private menus" width="900"></p>

- Bloğun üstünde hologram: tür, sahip, boyut, kalplerle dayanıklılık, baskın kalkanı, ID.
- Eğilerek koyarsan — normal blok. Kendi korumanın içinde blok hep normaldir (onlarla inşa edebilirsin). `/privat toggle` — kendin için kapat.
- Bölge önceliği 10: korumalar daha düşük öncelikli büyük alanların içine sığar ve başka korumalara veya önceliği 10+ olan bölgelere (spawn, hub) asla taşmaz.
- Dayanıklılık: bloğun yakınındaki her patlama 1 eksiltir. Sıfırda blok yok olur (düşmez) ve koruma kalkar. Bloğun kendisi patlatılamaz, pistonla itilemez ve wither tarafından alınamaz.
- Baskın: sahip ve üyeler koordinatlarla başlık, ses ve mesaj alır; son isabetten sonra 2 dakika koruma kaldırılamaz, onarılamaz ve kalkanla korunamaz.
- Baskın kalkanı `/privat shield <saat>` para ile: patlamalar korumaya zarar vermez; kalkanlar arasında bekleme süresi.
- Gizli koruma `/privat hide` yakut ile: hologramı ve bilgileri sadece sahip ve üyeler görür.
- Kendi korumanda 1 saatlik efektler: görünmezlik ve direniş yakut ile; acele, hız, yenilenme, gece görüşü para ile.
- Onarım ve dayanıklılık yükseltmesi para ile; tüm para hazineye gider.
- Kendi korumana girdiğinde ve çıktığında mesaj (başkalarının korumaları ele verilmez).
- `/phome [n]` — korumana ışınlan (izin verilen dünyalardan, 5 sn kıpırdamadan); `/privat sethome` — nokta.
- `/privat shop` — koruma bloğu satın al (ör. anarşi hub'ında anarşi parasıyla); yöneticiler: `/privat give`.
- Bloğa tıkla — menü (Bedrock oyuncuları form görür).

```yaml
private-blocks:
  command: privat
  home-command: phome
  maps:
    anarchy:
      worlds: [anarchy]
      explosions-break-blocks: true      # baskınlar
      damaged-by: [TNT, CREEPER, END_CRYSTAL, WITHER, ...]
      shield: {price-per-hour: 2000, max-hours: 12, cooldown-hours: 24}
      hide: {currency: rubies, price: 100}
      home: {from-worlds: [anarchy_hub], warmup-seconds: 5}   # örnek
      shop: {worlds: [anarchy_hub], pay-map: anarchy}          # örnek
    survival:
      enabled: false                     # adil korumalar için açın
      worlds: [survival]
      explosions-break-blocks: false
      damaged-by: []                     # kalıcı
      flags: {pvp: deny, tnt: deny}
```

### Açılış logosu

Açılışta konsol, IB Economy logosunu çerçeve içinde gösterir: sürüm, sunucu, depolama, para birimleri, açık özellikler ve başlatma süresi. `startup-banner: false` — tek kısa satır.

### Haftanın ve ayın sıralama ödülleri

Her 7 günde bir haritada en çok kazanan üç oyuncu ödül alır: 5000, 3000 ve 1000. Her 30 günde bir — ayın sıralaması (15000, 9000, 3000). Para hazineden gelir (vergiler, ücretler, haritalar arası transferler...), yani ödüller yeni para basmaz.

- "Kazanılan" oyundan gelen gelirdir: satış, meslekler, moblar ve madenler, günlük ödül, piyango, ödüller, faiz, davetler. Diğer oyunculardan gelen para sayılmaz, yani sıra transferle satın alınamaz. `by: balance` — dönem sonundaki bakiyeye göre sırala.
- Her haritanın kendi sıralaması ve ödülleri vardır (Survival, Anarchy, Virus ayrı). `maps` — hangi haritalar (boş = hepsi), `skip-maps` — hangileri atlanacak (hub).
- Hazinede ödülden az para varsa ödül mevcut miktara düşürülür. `from-treasury: false` — ödüller yeni parayla.
- Kazananlar sohbette ve Discord'da duyurulur; her biri kişisel bir mesaj alır. `commands` — sıra başına ek komutlar (rütbe, eşya).
- `rewards` içinde kaç sayı varsa o kadar sıra; kendi dönemlerinizi ekleyebilirsiniz (örneğin `day: {days: 1, ...}`).
- İlk dönem sunucu 1.2.1 ile başladığında başlar; ilk haftalık ödeme 7 gün sonra.
- `ibeconomy.top.exempt` iznine sahip yöneticiler ve gizli oyuncular sıralamaya girmez.

```yaml
top-rewards:
  enabled: true
  by: earned            # earned | balance
  from-treasury: true
  maps: []              # boş = tüm haritalar
  skip-maps: [hub]
  periods:
    week:
      days: 7
      rewards: [5000, 3000, 1000]   # 1., 2., 3. sıra; daha çok sayı = daha çok sıra
    month:
      days: 30
      rewards: [15000, 9000, 3000]
      commands:
        - ["lp user %player% parent addtemp top1 30d"]   # 1. sıra
```

Komutlar: `/toprewards` — dönemler, ödüller ve kalan süre (herkes); `/toprewards payout week` — haftanın ödüllerini şimdi ver ve yeni hafta başlat (yönetici). Placeholder: `%ibeco_toprewards_week_left%` — haftalık ödemeye kalan süre.

### Hazineye para koymak

`/treasury add <miktar> [para birimi] [harita]` — yönetici hazineye para koyar, örneğin ilk ödüller ya da testler için. Oyuncular yapamaz. Örnek: `/treasury add 20000 dollars anarchy`. Global para birimlerinin hazinesi artık "-" yerine "tüm sunucu" olarak gösterilir.


## 1.2.0'daki yenilikler

Jar'ı değiştirin ve sunucuyu yeniden başlatın. 13 yeni bölüm `config.yml` sonuna kendiliğinden eklenir; ayarlarınız kalır. Her şey `enabled: false` ile kapatılır. **Varsayılan olarak kapalı:** kazanç, gelir vergisi, promosyon kodları. Gerisi açık ama siz ayarlayana kadar (rotalar, bölgeler, hedefler) bir şey yapmaz.

<p align="center"><img src="images/headers/new-1.2.0.png" alt="1.2.0'daki yenilikler" width="900"></p>

### Sezonlar ve şöhret salonu

Harita sıfırlama hâlâ tek komut: `/ibeconomy reset dollars anarchy 0` (veya tüm haritalar için `all`). Artık sıfırlamadan önce:

- **tüm** bakiyelerin yedeği alınır (`backups/`, geri yüklemek için `/ibeconomy restore <dosya>`);
- haritanın sıralaması (`seasons.keep-top`, varsayılan 10) sezon olarak kaydedilir — sezon 1, 2, 3...

Eski sıralamalar: `/halloffame anarchy` (son sezon), `/halloffame anarchy 2` veya `/baltop anarchy season 1`. Placeholder'lar: `%ibeco_season_anarchy%` (son sezonun numarası), `%ibeco_hof_anarchy_1_name%`, `%ibeco_hof_anarchy_1_value_formatted%` (son sezonun sıralaması).

### Haritalar arası para taşıma

`/mapmoney` açık rotaları ve komisyonları gösterir. `/mapmoney survival 5000` mevcut haritanızdan Survival'a 5000 taşır, `/mapmoney anarchy virus 5000` — herhangi bir haritadan. Komisyon hazineye gider.

```yaml
map-transfer:
  no-return: true     # Anarchy → Survival yapan oyuncu artık asla Survival → Anarchy yapamaz
  once: false         # true — her rota yalnızca bir kez
  min: 100
  daily-limit: 0      # 0 — limitsiz
  routes:
    - {from: anarchy, to: survival, fee-percent: 30}
    - {from: anarchy, to: virus, fee-percent: 30}
    - {from: "*", to: virus, fee-percent: 20}   # "*" — herhangi bir harita
```

Rota yoksa transfer yok. `no-return: true` ile para gidip gelemez: Anarchy → Survival yapan, Survival → Anarchy yapamaz.

### Bölge pazarı (WorldGuard)

WorldGuard 7 gerekir. Bölgeyi her zamanki gibi oluşturun (`//wand`, `/rg define house1`) ve pazara koyun:

- `/realty add house1 sale 50000` — süresiz satış;
- `/realty add house1 rent 5000 7` — 5000'e 7 günlük kira (uzatmak: `/realty extend house1`);
- `/realty add house1 sale 50000 rubies` — başka bir para birimiyle.

Fiyat, bölgenin haritasının parasıyladır: Virus'taki bir ev Virus parasıyla ödenir (oraya para taşımak için `/mapmoney`). Oyuncular: `/realty` — menü, `/realty list` — **[Satın al]** / **[Kirala]** butonlu sohbet listesi, `/realty buy|rent|extend <bölge>`, `/realty my`, `/realty info <bölge>`, `/realty sell <bölge>` (`sell-back-percent` karşılığında geri satış, varsayılan %50), `/realty tp <bölge>`. Bölgenin içindeyseniz adı yazmanıza gerek yok.

Alıcı WorldGuard'da bölgenin sahibi olur (üyeler temizlenir). Kira bitince bölge yeniden boşalır; `warn-hours` (24) saat önce sahibine hatırlatma gelir. `max-owned` — oyuncu başına bölge (3). Yönetici: `/realty free <bölge>` — tahliye, `/realty remove <bölge>` — pazardan kaldır. Para hazineye gider.

<p align="center"><img src="images/screenshots/39-realty-house.png" alt="/realty add house1 sale 50000" width="640"><br><sub>/realty add house1 sale 50000</sub></p>

<p align="center"><img src="images/screenshots/41-realty-menu.png" alt="/realty" width="380"><br><sub>/realty</sub></p>

<p align="center"><img src="images/screenshots/40-realty-list-info.png" alt="/realty list · /realty info house1" width="600"><br><sub>/realty list · /realty info house1</sub></p>

### Kazanç: moblar ve cevher

`earnings.enabled: true` — mob öldürme ve cevher kazma parası, fiyatlar `mobs` ve `ores` içinde. Dakikada bir, tek bir geçmiş satırı olarak ödenir; action bar `+2 (zombie)` gösterir.

- `maps` — nerede öder (boş — her yerde), `disabled-maps` — asla (varsayılan Survival);
- `ores-only-in-mines: true` — cevher yalnızca madenlerde öder;
- kötüye kullanıma karşı: spawner ve yumurta mobları, oyuncunun koyduğu bloklar, ipeksi dokunuş, yaratıcı mod para vermez; `hourly-cap` (2000) — saatlik en fazla;
- mob çiftlikleri: `chunk-kill-limit` (30) mob / chunk / `chunk-window-minutes` (10) dakika — tek yerde çiftlik veya AFK grind kısa sürede para vermez, normal avlanma verir; üretilen moblar, golemler ve bölünen slime'lar da para vermez;
- `ibeconomy.earn.vip` için `vip-bonus-percent`.

Kazılan cevheri ve mob ganimetini `/sell` (bölüm `sell`, harita başına fiyatlar `prices.yml`) ya da `[Sell]` tabelaları ile satın.

### Kendiliğinden dolan madenler

Kendiliğinden yeniden cevherle dolan bir alan — örneğin anarşi hub'ındaki bir maden.

1. Alanı istediğiniz gibi seçin: `/ibmine wand` altın bir balta verir (bloğa sol tık — köşe 1, sağ tık — köşe 2); ya da WorldEdit baltası `//wand` — seçimi kendiliğinden kullanılır; ya da balta kullanmıyorsanız `/ibmine pos1` ve `/ibmine pos2` (baktığınız blok);
2. `/ibmine create hub` — config.yml'deki `mines.default-blocks` karışık cevherli standart maden (taş, kömür, demir, altın, elmas);
   `/ibmine create iron iron_ore` — yalnızca demir, %100; `/ibmine create ores iron_ore gold_ore` — yarı yarıya; `/ibmine create mix stone:70 iron_ore:30` — kendi oranlarınız; mod cevherleri de olur: `/ibmine create rubies modid:ruby_ore`;
3. `/ibmine set hub diamond_ore 10`, `/ibmine unset hub coal_ore` — içeriği sonra değiştirin (ağırlık = pay);
4. `/ibmine interval hub 15` — her 15 dakikada doldur, `/ibmine percent hub 70` — veya %70 kazıldığında;
5. `/ibmine reset hub`, `/ibmine info hub`, `/ibmine list`, `/ibmine delete hub`.

Örnekler — her madene tek cevher (her biri için yeni alan seçin; `create`'ten sonraki ilk kelime madenin adıdır):

```
/ibmine create iron iron_ore
/ibmine create gold gold_ore
/ibmine create emerald emerald_ore
/ibmine create diamond diamond_ore
/ibmine create diamondblock diamond_block
/ibmine create iron2 stone:70 iron_ore:30
/ibmine interval iron 15
```

**Kopya modu — elle çizilmiş maden.** Blokları istediğiniz gibi yerleştirin (her tür, modlardan da), alanı seçin ve `/ibmine create hub copy` yazın. Eklenti her bloğu tam yerinde hatırlar ve her yenileme aynı resmi geri koyar: cevher aynı yerlerde, taş aynı yerlerde. Tasarımı mı değiştirdiniz? Yeniden kurun ve `/ibmine copy hub` yazın — yeni görünüm kaydedilir. Kopya `mines/<ad>.copy` içinde tutulur. Yalnızca bloklar kaydedilir, sandık içerikleri değil. `/ibmine set` kopya madenlere uygulanmaz.

Madenleri yalnızca yöneticiler (`ibeconomy.mine.admin`, op) oluşturur — oyuncunun elinde balta bir şey yapmaz.

İçerdeki oyuncular yukarı taşınır. Madenler `mines.yml` içinde. Placeholder'lar: `%ibeco_mine_hub_reset%` (dolmaya kalan süre), `%ibeco_mine_hub_left%` (kalan %).

<p align="center"><img src="images/screenshots/43-mine-mixed.png" alt="/ibmine create hub" width="640"><br><sub>/ibmine create hub</sub></p>

<p align="center"><img src="images/screenshots/44-mine-diamond-blocks.png" alt="/ibmine create diamondblock diamond_block" width="640"><br><sub>/ibmine create diamondblock diamond_block</sub></p>

<p align="center"><img src="images/screenshots/45-mine-info.png" alt="/ibmine info diamondblock" width="600"><br><sub>/ibmine info diamondblock</sub></p>

### Gelir vergisi

`income-tax.enabled: true`, `percent: 5` — seçilen gelirlerin %5'i hazineye gider. `types` — hangi gelirler: varsayılan `EARN, SELL, SIGN_SELL`; ayrıca `PAY_IN, DAILY, REWARD, BOUNTY_WIN, LOTTERY_WIN, COINFLIP_WIN, INTEREST`... `min-income`, `disabled-maps`. Vergisiz: `ibeconomy.tax.exempt`.

### Sunucu hedefleri (bağış toplama)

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

Ya da config.yml olmadan doğrudan oyunda: `/goal create fountain 100000 Spawn çeşmesi`, sonra `/goal addcmd fountain broadcast Çeşme yapıldı!` (`goals.yml` içine kaydedilir; `/goal delete fountain` siler).

`/goal` — ilerleme çubukları, `/goal give fountain 500` — katkı yap. Hedefe ulaşılınca herkese mesaj gelir ve komutlar çalışır. `/goal reset fountain` — yeniden başlat. Placeholder'lar: `%ibeco_goal_fountain_percent%`, `_collected`, `_target`, `_left`, `_name`, `_mine` (+ `_formatted`/`_short`).

### Davet sistemi

Yeni oyuncu ilk `claim-within-minutes` (60) dakikada `/referral <davet eden>` yazar. `required-minutes` (120) oynadığında ikisi de ödül alır: `reward-referrer` (500) ve `reward-invitee` (250), ayrıca `commands`. Aynı IP'den hesaplar birbirini davet edemez (`block-same-ip`); oyuncu başına `max-per-player` (20) davet sayılır. `/referral` — kaç kişi davet ettiniz. Placeholder'lar: `%ibeco_referrals%`, `%ibeco_referrals_paid%`.

### Sigorta

`/insurance` — durum ve fiyat, `/insurance buy 7` — 7 günlük sigorta (`price-per-day` 100, en fazla `max-days` 30). Sigorta sürerken ölmek para kaybettirmez (`death-loss` bölümü) veya daha az kaybettirir — `cover-percent`. Placeholder'lar: `%ibeco_insurance%` (kalan süre), `%ibeco_insured%`.

### Oyuncular arası borç

- `/lend Steve 1000 10 7` — Steve'e 7 günlüğüne %10 ile 1000 teklif et (1100 geri öder);
- `/lend accept` · `/lend deny` — borç alan yanıtlar (2 dakika);
- `/lend` — borçlarım ve bana borçlu olanlar, `/lend repay [numara] [miktar]` — geri öde, parça parça da olur.

Vade geçince borç, borçlunun parasından kendiliğinden alınır (ne kadar varsa) ve hepsi ödenene kadar para gönderemez. Sınırlar: `max-active-per-borrower` (3 — 30 kişiden borç alınamaz), `max-percent` (30), `max-days` (14), `min-amount`, `max-amount`. Placeholder'lar: `%ibeco_debt%`, `%ibeco_lent%`.

<p align="center"><img src="images/screenshots/42-insurance-loans.png" alt="/insurance buy 30 · /lend · /lend repay" width="600"><br><sub>/insurance buy 30 · /lend · /lend repay</sub></p>

### Yan hesap koruması

Eklenti her oyuncunun son IP'lerini hatırlar. Aynı IP'den giren hesaplar arasında para veya eşya gidince (`/pay`, `/trade`, `/lend`, `/referral`):

- `mode: notify` (varsayılan) — geçer, `ibeconomy.protection.alerts` yetkili yöneticilere mesaj gider;
- `mode: block` — reddedilir.

`checks` — neyin kontrol edileceği. Kontrol edilmez: `ibeconomy.alts.bypass`. Her durum `admin-actions.log` dosyasına yazılır.

### Promosyon kodları (hazır, kapalı)

```yaml
promo-codes:
  enabled: true
  codes:
    START2027: {amount: 500, uses: 100, per-player: 1, expires: "2027-01-31"}
```

`/promo START2027`. Bir kodun `currency`, `permission` ve `commands` alanları da olabilir.

### Bedrock menüleri

Geyser + Floodgate ile telefon ve konsol oyuncuları eklentinin her menüsünü — banka, `/pay`, sıralama, mağazalar, bölgeler, yönetici menüsü — butonlu bir form olarak görür. Ayarlanacak bir şey yok; Floodgate olmadan hiçbir şey değişmez. Kapatmak: `bedrock-menus.enabled: false`.

## 1.1.5'teki yenilikler

Jar dosyasını değiştirip sunucuyu yeniden başlatın. Yeni `join-message` bölümü `config.yml` dosyasına kendiliğinden eklenir ve **açıktır**.

- **Giriş karşılaması.** Oyuncu girdiğinde (AuthMe ile — `/login` sonrası) bloklarla çizilmiş kafasını ve yanında şunları görür: her haritadaki parası, yakutlar ve diğer genel para birimleri, bankadaki birikimi, sıralamadaki yeri, ödenmemiş kredisi, günlük ödül ve **[Banka] [Ödül] [Geçmiş]** düğmeleri. Metin `language` dilindedir, 10 dilin hepsinde.
- **Parasız haritalar atlanır.** `hide-maps` (varsayılan `hub, lobby, spawn`) hiç gösterilmez, `maps` haritaları elle seçer, `hide-empty-maps: true` oyuncunun hiçbir şeyi olmayan haritaları atlar.
- **Kafa:** `head.url` adresinden 8×8 resim (isme göre mc-heads.net). Yüklenemezse Steve'in yüzü gösterilir; `head.enabled: false` — yalnızca metin.
- **Günlük ödül doğru haritaya.** Hub'da `/daily` harita düğmeleri gösterir ve oyuncu ödülün nereye gideceğini seçer; `/daily <harita>` doğrudan gönderir. Hub: `daily.hub-maps` (varsayılan `hub, lobby, spawn`); izinli haritalar: `daily.reward-maps` (boş — `world-groups` içindeki tüm haritalar).
- `/ibeconomy welcome [oyuncu]` — yeniden girmeden karşılamayı görün.
- **Yeni placeholder'lar:** `%ibeco_balances%` / `%ibeco_balances_<para birimi>%` — tüm haritalardaki para tek satırda (`Survival: $12,450 · Anarchy: $3,120`), `%ibeco_bank%` / `%ibeco_bank_<harita>%` — bankadaki birikim. `%ibeco_balances%`, `join-message.enabled: false` iken de çalışır. Haritalar: `join-message.maps` (boş — `world-groups` içindeki tüm haritalar), `join-message.hide-maps` hariç; adlar `group-names`'ten; 0 olan haritalar da gösterilir.

<p align="center"><img src="images/screenshots/36-join-greeting.png?v=2" alt="Giriş karşılaması" width="640"><br><sub>Giriş karşılaması</sub></p>

<p align="center"><img src="images/screenshots/37-daily-map-choice.png" alt="Hub'da /daily ödülün hangi haritaya gideceğini sorar" width="640"><br><sub>Hub'da /daily ödülün hangi haritaya gideceğini sorar</sub></p>

**CMI mi kullanıyorsunuz?** CMI de oyuncuları karşılar (`plugins/CMI/config.yml` içinde `Motd: welcomeMessage`); IB Economy açılışta bunu konsolda hatırlatır. Tek bir karşılama bırakın:

- IB Economy karşılaması — CMI'nin `config.yml` dosyasında `Motd: none` yapın ve `/cmi reload` çalıştırın; `plugins/CMI/Settings/EventCommands.yml` içindeki `joinServer` `cmi ctext ...` çalıştırıyorsa orada da `Enabled: false` yapın;
- CMI karşılaması — `join-message.enabled: false` yapın ve `plugins/CMI/CustomText.yml` içindeki `welcomeMessage` metnine IB Economy placeholder'larını ekleyin, örneğin:

```
&7Your money: &f%ibeco_balances%
&7Rubies: &f%ibeco_balance_rubies_formatted%
&7Survival: &f%ibeco_balance_dollars_survival_formatted% &7bank &f%ibeco_bank_survival_formatted%
```

## 1.1.4'teki yenilikler

Jar dosyasını değiştirip sunucuyu yeniden başlatın. `config.yml` kendiliğinden güncellenir: `update-check` içinde eski `interval-hours`, `interval-seconds` olur ve `github-fallback` eklenir; diğer ayarlarınız kalır.

- **Güncelleme kontrolü daha çok sunucuda çalışıyor.** Spigot'a diğer eklentilerin yaptığı gibi sorulur; 1.1.2–1.1.3'te bazı çekirdeklerde (örneğin Youer) istek sessizce başarısız olabiliyor ve bildirim gelmiyordu.
- **Yedek olarak GitHub Releases.** Spigot yanıt vermezse eklenti GitHub Releases'ı kontrol eder (`github-fallback: true`); [İndir] düğmesi o zaman GitHub'a götürür.
- **Hatalar görünür.** Kontrol başarısız olursa nedeni (HTTP kodu veya hata) konsola bir kez yazılır, tekrar çalıştığında da bir satır.
- **`/ibeconomy update`** — hemen kontrol edip yanıtı görün (`enabled: false` iken bile çalışır).
- **Saniye cinsinden aralık:** `interval-seconds` (en az 60): `600` = 10 dakika, `1800` = 30 dakika, `3600` = 1 saat (varsayılan), `10800` = 3 saat. Kontrol varsayılan olarak açıktır, `config.yml` içinde bölüm olmasa bile.
- **Yönetici menüsü:** oyuncunun bakiyelerinde oyuncu listesine dönen **← Geri** düğmesi, oradan açılan işlem geçmişinde de bakiyelere dönen Geri düğmesi var.

## 1.1.2'deki yenilikler

Her özelliğin `config.yml` içinde `enabled: true/false` olan kendi bölümü vardır. Güncellemeden sonra yeni bölümler **config.yml dosyanın sonuna otomatik eklenir**, yeni metinler `lang/*.yml` dosyalarına. Sunucuyu tamamen yeniden başlat (`/reload` değil).

| Özellik | `config.yml` bölümü | Varsayılan | Komutlar |
|---|---|---|---|
| Güvenli takas: eşya ve para için ortak pencere, iki taraf onaylar, kapatınca veya çıkınca eşyalar geri döner | `trade` | açık | `/trade <oyuncu>` |
| EssentialsX tarzı mağaza tabelaları: `[Buy]`, `[Sell]` (sunucu) ve `[Trade]` (sandık üzerinde oyuncu mağazası) | `signs` | açık | — |
| `/pay` menüsü: oyuncu kafaları → miktar → onay | `pay-menu` | açık | `/pay` |
| Dalgalı `/sell` fiyatları: bir eşya çok satılınca düşer, her saat toparlanır | `sell.floating` | kapalı | `/worth` |
| Bağış para biriminin siteden yüklenmesi (yalnızca konsol) | `donations` | açık | `ibtopup` |
| Sıralama hologramları: en zenginler, haftanın ve bugünün en çok kazananları | `holograms` | açık | `/ibholo` |
| Oyuncular için herkese açık sıralama sayfası, kendi portu 8156 | `public-top` | açık | — |
| Güncelleme kontrolü: yeni sürüm çıktığında konsola ve girişte yöneticilere indirme bağlantısıyla bildirilir (Spigot; Spigot yanıt vermezse GitHub Releases). Elle: `/ibeconomy update` | `update-check` | açık | — |
| Giriş karşılaması: kafa, her haritadaki para (hub hariç), banka, sıralama, kredi, günlük ödül ve düğmeler. Deneyin: `/ibeconomy welcome` | `join-message` | açık | — |
| Web paneli grafikleri: gün, hafta, ay, yarım yıl | `stats` | açık | web paneli |
| CMI, XConomy, TheNewEconomy'den içe aktarma | — | — | `/ibe import cmi\|xconomy\|tne` |

**Mağaza tabelaları.** 1. satır — `[Buy]`, `[Sell]` veya `[Trade]`; 2. satır — miktar; 3. satır — eşya kimliği (`diamond`) veya `hand` (elindeki eşya, büyüleri ve adıyla); 4. satır — fiyat, `[Trade]` için `B 100 : S 60` (alış ve satış fiyatı). Fiyattan sonra para birimi yazılabilir: `100 rubies`. `[Trade]` bir sandık veya fıçıya konur: sağ tık ondan satın alır, sol tık ona satar, parayı sahibi alır. Başkalarının mağaza sandığı açılamaz, kırılamaz, patlatılamaz ve huniyle boşaltılamaz.

**Siteden yükleme.** Mağazanda (Tebex, EasyDonate, kendi siten) konsol komutu olarak `ibtopup {player} {amount} {payment_id}` ayarla. Mağaza yalnızca para birimini satar; rütbe ve kitler oyunda `/donateshop` içinde alınır. Komutu yalnızca konsol veya RCON çalıştırabilir (`donations.console-only: true`); `ibeconomy.topup` kimsede yoktur, OP'lerde bile. İsteğe bağlı miktara göre bonus (`donations.bonus`) ve sohbet duyurusu.

**Hologramlar.** İstediğin yere geç ve `/ibholo create <ad> top`, `week` veya `day` yaz; istersen para birimi ve haritayla: `/ibholo create spawn top dollars survival`. Ayrıca `move`, `delete`, `list`, `refresh`. Hologram eklentisi gerekmez (TextDisplay); `holograms.yml` içinde saklanır, her dakika yenilenir. Hafta pazartesiden, gün gece yarısından sayılır; hangi işlemlerin kazanç sayılacağı `holograms.earn-types` içinde ayarlanır. Harita, üzerinde durduğun harita olmak zorunda değil: hubda Anarchy sıralamasını gösteren bir hologram koy — `/ibholo create anarchy_top top anarchy` — ya da var olanın haritasını `/ibholo set <ad> map <harita>` ile değiştir (`here` — bulunduğu harita). Para birimi ve harita herhangi bir sırayla yazılabilir. 1.1.3'ten beri sınır yok: her haritaya istediğin kadar, her türden hologram koy. Ad yazılmayabilir — `/ibholo create top` onu `top-1`, `top-2` vb. diye adlandırır; alınmış bir ad artık eski hologramı taşımaz, boş bir ad önerir. Tüm hologramlar her dakika yenilenir (`refresh-minutes`). Oyuncular arası transferler (`/pay`, `/trade`, `[Trade]` tabelaları) kazanç sayılmaz; saymak için `earn-types` içine `PAY_IN` ekle.

**Herkese açık sıralama sayfası.** Kendi başına, yönetim paneli olmadan çalışır: `http://<sunucu-ip>:8156/` — genel, haftalık ve günlük sıralama, para birimi ve harita sekmeleri, oyuncu kafaları. Bağlantıyı paylaşmak için hostingde portu aç; `public-top.enabled: false` kapatır.

## 1.1'deki yenilikler

Aşağıdaki her özelliğin `config.yml` içinde `enabled: true/false` satırı olan kendi bölümü var; kapalı bir özellik komut kaydetmez ve hiçbir şey yapmaz. 1.0'dan güncellemeden sonra yeni bölümler **config.yml dosyanın sonuna otomatik eklenir** (ayarların ve yorumların değişmez). Değerleri değiştir, sonra `/ibeconomy reload`.

| Özellik | `config.yml` bölümü | Varsayılan | Komutlar |
|---|---|---|---|
| Sunucu hazinesi: vergi ve kesintileri toplar, ödül ve kredi öder | `treasury` | açık | `/treasury` |
| Servet vergisi: eşiğin üzerindeki kısımdan yüzde | `wealth-tax` | kapalı | — |
| N gündür girmeyen oyunculara hareketsizlik vergisi | `inactive-tax` | kapalı | — |
| Faiz, vade, gecikme cezası ve transfer engeli olan krediler | `loans` | kapalı | `/loan` |
| Vadeli mevduat: para N gün kilitli, daha yüksek faiz | `term-deposits` | kapalı | `/termdeposit` |
| Geçmişteki numarasıyla herhangi bir işlemi geri alma | `undo` | açık | `/eco undo <no>` |
| Ekonomi istatistikleri: türe göre oluşan ve çıkan para | `stats` | açık | `/eco stats [gün]`, web paneli |
| Seçilen haritalarda ölünce para kaybı (katile, çek olarak veya hazineye) | `death-loss` | kapalı | — |
| Oyunculara kelle ödülü | `bounty` | kapalı | `/bounty` |
| Seri bonuslu ve yetkiye göre çarpanlı günlük ödül | `daily` | açık | `/daily` |
| Her haritada ayrı ikramiyeli piyango | `lottery` | kapalı | `/lottery` |
| İki oyuncu arasında yazı tura | `coinflip` | kapalı | `/coinflip` |
| Sunucuya eşya satma, `prices.yml` içinde harita başına fiyat, günlük sınır | `sell` | kapalı | `/sell`, `/worth` |
| `shop.yml` dosyasından bağış para birimi mağazası | `donation-shop` | kapalı | `/donateshop` |
| Düzenli ödemeler: blok sayısına göre arsa kirası, VIP aidatı | `subscriptions` | kapalı | `/subscriptions` |
| Dupe'a karşı basım defteriyle fiziksel madeni paralar | `coins` | kapalı | `/coins` |
| Klan veya kasaba bankası (PlaceholderAPI ile her klan eklentisi) | `clans` | kapalı | `/clanbank` |
| DiscordSRV ile Discord bot komutları | `discord-bot` | kapalı | `!balance`, `!top` |
| Para gelince ActionBar ve ses | `notifications` | açık | — |
| Para birimi başına günlük transfer sınırı | `pay-limit` | kapalı | — |

Ayrıca yeni: kişiye özel çekler `/withdraw <miktar> [para birimi] <oyuncu>` (`banknotes.personal`), `group-names` içinde dile göre harita adları (`survival_group: {en: Survival, tr: Hayatta Kalma}`), `network.run-global-tasks` (ağda vergileri, piyangoyu ve mevduatları yalnızca bir sunucu hesaplar), NPC ve hologramlar için `/ibe open <oyuncu> <menü>` (Citizens, FancyNpcs, DecentHolograms: konsol komutu olarak çalıştır) ve `/eco undo` için her geçmiş satırının başında `#no`.

**Karıştırmayın:** **çek** (`/withdraw`, 1.0'dan beri, açık) sabit tutarlı bir kâğıttır, sağ tıkla bir kez bozdurulur; **yazı tura** (`/coinflip`, kapalı) bir eşya değil, iki oyuncu arasında 50/50 bahistir; **fiziksel madeni paralar** (`/coins`, kapalı) yığılabilen altın eşyalar (1, 10, 100) şeklinde paradır. Kişiye özel çekler varsayılan olarak açıktır (`banknotes.personal: true`).

## Komutlar

### Oyuncular

| Komut | Takma adlar | Ne yapar | İzin |
|---|---|---|---|
| `/balance [oyuncu] [para birimi]` | `bal`, `money` | Mevcut haritadaki bakiye; para birimiyle tüm haritalar | `ibeconomy.balance`, `ibeconomy.balance.others` |
| `/pay <oyuncu> <miktar> [para birimi]` | | Transfer. Büyük miktarlar onay ister | `ibeconomy.pay` |
| `/pay * <miktar>` | | Çevrimiçi herkese öde | `ibeconomy.pay.all` |
| `/baltop [para birimi] [harita] [sayfa] [text]` | `balancetop`, `moneytop` | En zengin oyuncular (menü veya sohbet). Herhangi bir sırayla: `/baltop anarchy`, `/baltop rubies`, `/baltop anarchy 2`, `/baltop anarchy text`; `text` — menü yerine sohbette | `ibeconomy.baltop` |
| `/paytoggle` | `togglepay` | Transferleri kabul et veya reddet | `ibeconomy.paytoggle` |
| `/withdraw <miktar> [para birimi]` | `banknote` | Çek yaz | `ibeconomy.banknote` |
| `/bank [deposit\|withdraw <miktar\|all>\|upgrade\|info]` | | Banka; argümansız menüyü açar | `ibeconomy.bank` |
| `/exchange <kaynak> <hedef> <miktar>` | `convert` | Para birimi değiştir | `ibeconomy.exchange` |
| `/payrequest <oyuncu> <miktar> [para birimi]` | `requestmoney` | Ödeme iste (tıklanabilir Öde / Reddet) | `ibeconomy.payrequest` |
| `/history [para birimi] [sayfa]` | `transactions` | Kendi geçmişin bir menüde | `ibeconomy.history` |
| `/account ...` | `sharedaccount` | Ortak hesaplar: `create`, `deposit`, `withdraw`, `add`, `remove`, `delete`, `list` | `ibeconomy.account` |
| `/rubies [pay\|top]` | `ruby` | Ek para biriminin komutu (dosyasında ayarlanır) | `ibeconomy.balance` |
| `/withdraw <miktar> [para birimi] <oyuncu>` | | Kişiye özel çek: yalnızca o oyuncu bozdurabilir | `ibeconomy.banknote.personal` |
| `/loan [take <miktar>\|repay [miktar\|all]]` | `credit` | Kredi | `ibeconomy.loan` |
| `/termdeposit [open <plan> <miktar>\|close <no>]` | `term` | Vadeli mevduat | `ibeconomy.termdeposit` |
| `/daily` | `reward` | Günlük ödül | `ibeconomy.daily` |
| `/lottery [buy [adet]]` | `lotto` | Piyango | `ibeconomy.lottery` |
| `/bounty [list\|set <oyuncu> <miktar>\|<oyuncu>]` | `hunt` | Kelle ödülleri | `ibeconomy.bounty` |
| `/coinflip <oyuncu> <miktar>` · `accept\|deny <oyuncu>` | `cf` | Yazı tura | `ibeconomy.coinflip` |
| `/sell [hand\|all\|<eşya>]` · `/worth [eşya]` | | Sunucuya eşya sat, fiyatları gör | `ibeconomy.sell`, `ibeconomy.worth` |
| `/donateshop` | `dshop` | Bağış mağazası | `ibeconomy.shop` |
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

### Yöneticiler

| Komut | Ne yapar |
|---|---|
| `/eco give\|take\|set <oyuncu> <miktar> [para birimi] [harita]` | Bakiyeyi değiştir. Bağış mağazaları için `order:<id>` ekle: aynı sipariş asla iki kez teslim edilmez |
| `/eco reset <oyuncu> [para birimi] [harita]` | Başlangıç bakiyesine döndür |
| `/eco history <oyuncu> [sayfa] [para birimi]` | İşlem geçmişi |
| `/rubies give\|take\|set <oyuncu> <miktar>` | Ek para birimi için aynısı |
| `/ibeconomy reload` | Yapılandırmayı, para birimlerini ve metinleri yeniden yükle |
| `/ibeconomy info` · `currencies` · `groups` | Durum, para birimi listesi, harita listesi |
| `/ibeconomy reset <para birimi> <harita\|all> <miktar> [--force]` | Bir haritada para birimini wipe et. Korumalı para birimleri `--force` ister |
| `/ibeconomy startbalance <para birimi> <harita> <miktar\|default>` | Bir haritadaki yeni oyuncuların başlangıç bakiyesi |
| `/ibeconomy import easyeco\|essentials\|playerpoints\|cmi\|xconomy\|tne\|vault ...` | Bakiyeleri içe aktar (CMI, XConomy ve TNE SQLite veritabanlarından) |
| `/ibeconomy hide\|unhide <oyuncu>` | Oyuncuyu sıralamada gizle |
| `/ibeconomy menu` | Yönetici menüsü: oyuncular → bakiyeler, tıkla ver veya al; «← Geri» oyuncu listesine döner |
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
| `/privat` · `info` · `add\|remove <oyuncu>` · `list` · `view` · `menu` · `toggle` | Blokla koruma |
| `/privat repair` · `upgrade` · `shield <saat>` · `hide` · `effects` · `shop` · `sethome` | Koruma: onarım, kalkan, gizli, efektler, mağaza |
| `/phome [n]` · `/privat home [n]` | Korumana ışınlan |
| `/privat give <oyuncu> <tür> [miktar]` · `delete` · `list <oyuncu>` | Yönetici: korumalar |
| `/lottery draw` | Piyangoyu şimdi çek |
| `/loan info <oyuncu>` · `forgive <oyuncu>` | Bir oyuncunun kredisini gör veya sil |
| `/ibeconomy open <oyuncu> <top\|history\|bank\|shop\|komut...>` | Bir oyuncuya menü aç (NPC, hologram, düğme) |
| `/ibholo create [ad] top\|week\|day [para birimi] [harita]` · `move` · `delete` · `list` · `refresh` | Herhangi bir haritanın sıralama hologramları (ayrıca `/ibe holo`); `/ibholo set <ad> map\|currency\|type\|size <değer>` var olanı değiştirir |
| `ibtopup <oyuncu> <miktar> [ödeme-id]` | Konsoldan veya siteden bağış yükleme; aynı ödeme kimliği asla iki kez verilmez |
| `/ibeconomy reset ...` (1.2.0) | Sıfırlamadan önce: tüm bakiyelerin yedeği ve haritanın sıralaması sezon olarak kaydedilir |
| `/realty add <bölge> sale <fiyat> [para] [dünya]` · `add <bölge> rent <fiyat> <gün> ...` · `remove\|free <bölge>` | WorldGuard bölgelerini pazara koy, kaldır, tahliye et |
| `/ibmine wand\|pos1\|pos2\|create\|copy\|set\|unset\|interval\|percent\|reset\|info\|list\|delete` | Kendiliğinden dolan madenler |
| `/goal create <id> <miktar> [ad]` · `addcmd <id> <komut>` · `clearcmd` · `delete` · `reset <hedef>` | Sunucu hedefini oyundan başlat (goals.yml), komut ekle, sil, yeniden başlat |

`/ibeconomy` yerine `/ibe` veya `/ibeco` da yazılabilir. Her yönetici işlemi `admin-actions.log` dosyasına yazılır.

<p align="center"><img src="images/screenshots/38-baltop-text.png" alt="/baltop anarchy text — tek haritanın sıralaması sohbette" width="640"><br><sub>/baltop anarchy text — tek haritanın sıralaması sohbette</sub></p>

## İzinler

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
| `ibeconomy.update.notify` | op | Girişte yeni IB Economy sürümü bildirimi |
| `ibeconomy.topup` | kimse | Oyuncudan `ibtopup` (yalnızca `donations.console-only: false` ile); konsolun buna hiç ihtiyacı yoktur |
| `ibeconomy.halloffame` · `mapmoney` · `realty` · `realty.tp` · `earn` · `goal` · `referral` · `insurance` · `lend` · `promo` | herkes | 1.2.0 oyuncu komutları ve kazanç |
| `ibeconomy.realty.admin` · `mine.admin` · `goal.admin` | op | `/realty add\|remove\|free`, `/ibmine`, `/goal reset` |
| `ibeconomy.toprewards` | herkes | `/toprewards` (1.2.1) |
| `ibeconomy.toprewards.admin` | op | `/toprewards payout` (1.2.1) |
| `ibeconomy.privat` · `privat.home` | herkes | korumalar, `/phome` |
| `ibeconomy.privat.admin` | op | ver, sil, her korumayı aç ve kır |
| `ibeconomy.privat.unlimited` · `privat.limit.<n>` | hiç kimse | daha fazla koruma: `privat.limit.5` — harita başına 5 |
| `playtime-rewards.rewards.<ad>.permission` içindeki herhangi bir izin (örnek `ibeconomy.reward.vip`) | hiç kimse | O oyun süresi ödülü (`mode: best` ile en büyüğü geçerli) |
| `ibeconomy.earn.vip` | kimse | Mob ve cevher parasına bonus (`earnings.vip-bonus-percent`) |
| `ibeconomy.alts.bypass` | kimse | Yan hesap korumasıyla kontrol edilmez |
| `ibeconomy.realty.unlimited` | kimse | Bölge sınırı yok |
| `ibeconomy.referral.late` | kimse | `claim-within-minutes` sonrasında `/referral` |

`ibeconomy.protection.alerts` (op) yan hesap uyarılarını da alır; `ibeconomy.tax.exempt` gelir vergisinden de muaf tutar.

1.1'in tüm admin yetkileri `ibeconomy.admin` içindedir. LuckPerms örnekleri: `/lp group default permission set ibeconomy.coinflip false` (bir komutu oyunculara kapat), `/lp group vip permission set ibeconomy.daily.vip true`, `/lp group admin permission set ibeconomy.tax.exempt true`.

Sıradan oyuncular başkalarının bakiyesini değiştiremez: bunu yapan her komut `ibeconomy.eco` veya `ibeconomy.admin` ister.

**Yöneticileri sıralamadan gizleme.** Bir oyuncuya veya gruba `ibeconomy.top.exempt` verin; tüm sıralamalardan kaybolur: `/baltop`, sıralama menüsü, sıralama placeholder'ları ve web paneli. Parası değişmez, kendi bakiye komutları normal çalışır. LuckPerms örneği: `/lp group admin permission set ibeconomy.top.exempt true`. İzni geri alırsanız (veya `false` yaparsanız) oyuncu sunucuya girdiğinde ya da `/baltop` açtığında sıralamaya geri döner. Dikkat: `*` bu izni de kapsar, bu yüzden `*` yetkisi olan sahip gizlenir; sıralamada kalmak için açıkça ayarlayın: `/lp group owner permission set ibeconomy.top.exempt false`.

## Placeholder'lar (PlaceholderAPI)

| Placeholder | Değer |
|---|---|
| `%ibeco_balance%` | Mevcut haritadaki ana para birimi |
| `%ibeco_balance_formatted%` · `%ibeco_balance_short%` | `12 500.00$` · `12.5k` |
| `%ibeco_balance_<para>%` | Başka bir para birimi, örn. `%ibeco_balance_rubies%` |
| `%ibeco_balance_<para>_<harita>%` | Belirli bir haritadaki bakiye |
| `%ibeco_top_<para>_<n>_name%` · `_value` · `_value_formatted` | Sıralamada `n`. sıra |
| `%ibeco_top_<para>_position%` | Oyuncunun sırası |
| `%ibeco_currency_<para>_symbol%` · `_name` · `_plural` | Para biriminin adları |
| `%ibeco_group%` | Mevcut harita |
| `%ibeco_server_total_<para>%` | Sunucudaki bir para biriminin tamamı |
| `%ibeco_paytoggle%` | Transfer kabul edip etmediği |
| `%ibeco_treasury%` · `%ibeco_treasury_<para birimi>[_<harita>]%` | Hazinedeki para |
| `%ibeco_toprewards_<dönem>_left%` | Sıralama ödüllerine kalan süre (`week`, `month`) |
| `%ibeco_privat_count%` · `%ibeco_privat_limit%` · `%ibeco_privat_raid%` | Korumalar: sayı, limit, şu an baskın var mı |
| `%ibeco_privat_here_owner\|type\|hp\|max\|shield%` | Oyuncunun durduğu koruma |
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Kredi: borç, kalan süre, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Vadeli mevduat: adet ve toplam |
| `%ibeco_bounty%` | Oyuncunun başındaki ödül |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Günlük ödül |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Piyango |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Klan bankası |
| `%ibeco_pay_left[_<para birimi>]%` | Bugün daha ne kadar gönderilebilir |
| `%ibeco_balances%` · `%ibeco_balances_<para birimi>%` | Tüm haritalardaki para tek satırda (`join-message.hide-maps` hariç) |
| `%ibeco_bank%` · `%ibeco_bank_<harita>%` | Bankadaki birikim |
| `%ibeco_season_<harita>%` · `%ibeco_hof_<harita>_<sıra>_name%` · `_value` | Sezonlar: son numara; son sezonun sıralaması |
| `%ibeco_mine_<maden>_reset%` · `%ibeco_mine_<maden>_left%` | Maden: dolmaya kalan süre, kalan % |
| `%ibeco_earned_hour%` | Bu saat moblar ve cevherden kazanılan |
| `%ibeco_goal_<hedef>_percent%` · `_collected` · `_target` · `_left` · `_name` · `_mine` | Sunucu hedefi |
| `%ibeco_referrals%` · `%ibeco_referrals_paid%` | Davet edilen, sayılan |
| `%ibeco_insurance%` · `%ibeco_insured%` | Sigorta: kalan süre, `true/false` |
| `%ibeco_debt%` · `%ibeco_lent%` | Oyunculara borç, size borç |
| `%ibeco_realty_owned%` · `%ibeco_realty_free%` | Kendi bölgeleri, boş ilanlar |

Para placeholder'ları sonda `_formatted` ve `_short` da kabul eder.

## Yapılandırma

**Her ayar [yapılandırma rehberinde](CONFIG.tr.md) açıklanır** — bölüm bölüm, varsayılan değerlerle: `config.yml`, para birimi dosyaları, `prices.yml` ve `shop.yml`.

Bağış mağazası parayı bir konsol komutuyla verir, örneğin `rubies give {name} 100` veya `eco give {name} 100 rubies order:{id}`.

## Web paneli

`web-panel.enabled: true` yap ve yeniden başlat. Token `plugins/IBEconomy/web-token.txt` dosyasında oluşturulur. `http://<sunucu>:8765/` adresini aç ve token'ı gir. Panel yalnızca veri gösterir, bakiyeleri değiştiremez. İnternetten erişim için önüne HTTPS koy (nginx, Cloudflare Tunnel) ya da `bind: 127.0.0.1` bırakıp SSH tüneli kullan.

**Grafikler (1.1.2).** İstatistik sayfası bir gün, bir hafta, bir ay ve yarım yıl için grafikler gösterir. Oyuncular için ayrı herkese açık sıralama sayfası «1.1.2'deki yenilikler» bölümünde anlatılır.

## Geliştiriciler için

```java
IBEconomyAPI api = Bukkit.getServicesManager().load(IBEconomyAPI.class);
BigDecimal rubies = api.getBalance(player.getUniqueId(), "rubies", null);
api.deposit(player.getUniqueId(), "rubies", null, new BigDecimal("10"), "görev ödülü");
```

Olaylar: `IBTransactionEvent` (iptal edilebilir, transferden önce) ve `IBBalanceChangeEvent` (her değişiklikten sonra).

## Derleme

```
gradle build
```

Jar `build/libs/` içinde oluşur. Sürüm tek bir yerde ayarlanır: `gradle.properties` içindeki `version=`. GitHub Actions her push'u derler; `v1.0.0` etiketi bir sürüm yayımlar (etiket `gradle.properties` ile eşleşmelidir).

## Lisans

Copyright © 2026 Igrobar. Tüm hakları saklıdır. IB Economy ücretsizdir, ancak **açık kaynak değildir**. Tam metin: [LICENSE](../LICENSE).

- **İzin verilenler:** eklentiyi GitHub veya SpigotMC'den indirip ücretli olanlar dahil istediğiniz kadar sunucuda kullanmak; yapılandırma, dil ve para birimi dosyalarını değiştirmek; API, Vault veya PlaceholderAPI üzerinden onu kullanan kendi eklentilerinizi yazmak.
- **Yazarın yazılı izni olmadan yasak olanlar:** kodu değiştirmek, fork veya değiştirilmiş sürümler yapmak, eklentiyi veya kodunu herhangi bir yere yeniden yüklemek ya da dağıtmak, satmak veya ücretli paketlere eklemek, yazarın adını kaldırmak.
- **İzin:** bir [issue](https://github.com/mdreval/IBEconomy/issues) açın veya SpigotMC'de yazara yazın.

Eklenti hiçbir garanti olmadan sunulur.
