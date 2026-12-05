<p align="center"><img src="images/banner.png" alt="IB Economy" width="900"></p>

[English](../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Polski](README.pl.md) · [Português](README.pt.md) · **Türkçe** · [中文](README.zh.md)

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
| `/treasury` · `give <oyuncu> <miktar> [para birimi] [harita]` · `take <miktar> [para birimi] [harita]` | Sunucu hazinesi |
| `/lottery draw` | Piyangoyu şimdi çek |
| `/loan info <oyuncu>` · `forgive <oyuncu>` | Bir oyuncunun kredisini gör veya sil |
| `/ibeconomy open <oyuncu> <top\|history\|bank\|shop\|komut...>` | Bir oyuncuya menü aç (NPC, hologram, düğme) |
| `/ibholo create [ad] top\|week\|day [para birimi] [harita]` · `move` · `delete` · `list` · `refresh` | Herhangi bir haritanın sıralama hologramları (ayrıca `/ibe holo`); `/ibholo set <ad> map\|currency\|type\|size <değer>` var olanı değiştirir |
| `ibtopup <oyuncu> <miktar> [ödeme-id]` | Konsoldan veya siteden bağış yükleme; aynı ödeme kimliği asla iki kez verilmez |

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
| `ibeconomy.sign.admin` | op | Başkalarının mağaza sandıklarını ve tabelalarını açma ve kırma |
| `ibeconomy.holo` | op | `/ibholo` |
| `ibeconomy.update.notify` | op | Girişte yeni IB Economy sürümü bildirimi |
| `ibeconomy.topup` | kimse | Oyuncudan `ibtopup` (yalnızca `donations.console-only: false` ile); konsolun buna hiç ihtiyacı yoktur |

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
| `%ibeco_loan_debt%` · `%ibeco_loan_due%` · `%ibeco_loan_overdue%` | Kredi: borç, kalan süre, `true/false` |
| `%ibeco_terms_count%` · `%ibeco_terms_total%` | Vadeli mevduat: adet ve toplam |
| `%ibeco_bounty%` | Oyuncunun başındaki ödül |
| `%ibeco_daily_streak%` · `%ibeco_daily_ready%` · `%ibeco_daily_next%` | Günlük ödül |
| `%ibeco_lottery_pot%` · `%ibeco_lottery_tickets%` · `%ibeco_lottery_next%` | Piyango |
| `%ibeco_clan_name%` · `%ibeco_clan_balance%` | Klan bankası |
| `%ibeco_pay_left[_<para birimi>]%` | Bugün daha ne kadar gönderilebilir |
| `%ibeco_balances%` · `%ibeco_balances_<para birimi>%` | Tüm haritalardaki para tek satırda (`join-message.hide-maps` hariç) |
| `%ibeco_bank%` · `%ibeco_bank_<harita>%` | Bankadaki birikim |

Para placeholder'ları sonda `_formatted` ve `_short` da kabul eder.

## Yapılandırma

`config.yml` Rusça ve İngilizce açıklamalıdır. Ana bölümler:

- `language`, `use-player-language` — mesaj dili;
- `economy-provider`, `external-mode` — parayı kim tutar;
- `world-groups`, `group-names` — haritalar;
- `storage` — SQLite (varsayılan) veya MySQL/MariaDB;
- `pay` — belirli miktarın üstünde onay, ödeme istekleri;
- `playtime-rewards` — çevrimiçi süre ödülü;
- `banknotes`, `bank`, `exchange` — 2. aşama özellikleri, her biri kapatılabilir;
- `shared-accounts`, `protection`, `web-panel`, `discord`, `backups`;
- `commands` — tüm komutların adları ve takma adları veya `enabled: false`.
- 1.1 özellikleri — her birinin kendi bölümü var (yukarıdaki «1.1'deki yenilikler» kısmına bak); `prices.yml` — `/sell` fiyatları, `shop.yml` — bağış mağazası ürünleri. İki dosya da özellik açılınca oluşur.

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
