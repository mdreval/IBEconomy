[English](NETWORK.md) · [Русский](NETWORK.ru.md) · [Українська](NETWORK.uk.md) · [Deutsch](NETWORK.de.md) · [Español](NETWORK.es.md) · [Français](NETWORK.fr.md) · [Polski](NETWORK.pl.md) · [Português](NETWORK.pt.md) · **Türkçe** · [中文](NETWORK.zh.md)

# Sunucu ağı: ayrıntılı kılavuz

1.5.2 ve sonrası için. Haritalarınız **farklı** sunuculardaysa (hub bir sunucuda, Anarşi ikincide, Survival üçüncüde) ve oyuncular BungeeCord, Velocity ya da Waterfall ile geçiş yapıyorsa gerekir.

> **Tüm haritalar tek sunucuda mı? Bunların hiçbiri gerekmez.** `storage.type: sqlite` ve `network.enabled: false` kalsın. MySQL gerekmez, her şey eskisi gibi dosyalardan çalışır.

**İçindekiler:** [1. Nasıl çalışır](#how) · [2. Gerekenler](#need) · [3. MySQL veritabanı](#mysql) · [4. Eski verileri taşıma](#move) · [5. Her sunucuda config.yml](#config) · [6. Aynı olması gereken dosyalar](#files) · [7. Başlatma ve kontrol](#check) · [8. Ayrı sunucuda hub](#hub) · [9. Ortak olanlar](#shared) · [Arenalar ve etkinlikler (1.6.0)](#v160) · [10. Güvenlik](#safety) · [Yedek ve geri yükleme (1.6.0)](#backup) · [11. Redis](#redis) · [12. Hatalar](#errors) · [13. Sorular](#faq)

> [!TIP]
> **1.5.7.** Birkaç aynı merkez: birinde duran her şey tek tıkla diğerinde belirir, başka sunucuda da — [adım adım](GUIDE.tr.md#editor-copy)

<a id="how"></a>
## 1. Nasıl çalışır

Tüm sunucular **tek bir MySQL veritabanına** bağlanır; para, ilanlar, posta, siparişler ve sözleşmeler orada durur. Biri Anarşi'de ilan verir, yarım saniye sonra hub'da ve Survival'da görünür.

- **Proxy'ye (Velocity, BungeeCord) hiçbir şey kurulmaz.** Eklenti yalnızca oyun sunucularındadır.
- Her haritanın parası ayrı kalır: Anarşi doları Survival dolarına dönüşmez.
- Eşyalar harita değiştirmez: Anarşi açık artırmasından alınan yalnızca Anarşi'de verilir.

<a id="need"></a>
## 2. Gerekenler

1. **Tüm sunucularda IB Economy 1.5.2 veya yenisi, her yerde aynı sürüm.**
2. Bütün ağ için **tek bir MySQL veya MariaDB veritabanı**; sunucu başına bir tane değil.
3. Oyuncuların zaten kullandığı bir proxy. Gerçek UUID'leri iletmelidir (Velocity: `player-information-forwarding-mode`, BungeeCord: `ip_forward: true`); yoksa bir oyuncu sunucular için farklı kişiler olur.
4. Her ihtimale karşı her sunucudan `plugins/IBEconomy` klasörünün kopyası.

<a id="mysql"></a>
## 3. MySQL veritabanı: nereden alınır, nasıl oluşturulur

**Seçenek A. Sunucular bir hosting'de.** Panelde "Veritabanları" (Databases, MySQL) bölümünü açıp "Oluştur"a basın. Panel beş değer gösterir: adres (host), port (genelde 3306), veritabanı adı, kullanıcı, parola. 5. adım için not edin.

**Seçenek B. Kendi bilgisayarınız ya da VPS.**

1. Resmî site mariadb.org'dan MariaDB Server'ı indirip kurun. Kurulum `root` için parola ister: unutmayın.
2. Başlat menüsünden "MySQL Client (MariaDB)" programını açın (Linux'ta: `sudo mariadb`) ve `root` parolasını girin.
3. `YOUR_PASSWORD` yerine kendi uzun parolanızı yazarak şu satırları yapıştırın:

```sql
CREATE DATABASE ibeconomy CHARACTER SET utf8mb4;
CREATE USER 'ibeconomy'@'localhost' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'localhost';
FLUSH PRIVILEGES;
```

Böylece `ibeconomy` veritabanı ve yalnızca ona erişebilen `ibeconomy` kullanıcısı oluşur. Eklentide `root` kullanmayın.

**Tablo oluşturmanız gerekmez**: eklenti ilk açılışta kendisi yapar.

**Sunucular farklı makinelerde mi?** O zaman `localhost` yerine bağlanan makinenin adresi yazılır. İç adresi `10.0.0.5` olan sunucu için örnek:

```sql
CREATE USER 'ibeconomy'@'10.0.0.5' IDENTIFIED BY 'YOUR_PASSWORD';
GRANT ALL PRIVILEGES ON ibeconomy.* TO 'ibeconomy'@'10.0.0.5';
FLUSH PRIVILEGES;
```

O sunucunun `config.yml` dosyasında `localhost` yerine veritabanı makinesinin adresi yazılır. 3306 portunu güvenlik duvarında yalnızca kendi sunucularınızın adreslerine açın, asla tüm internete değil.

<a id="move"></a>
## 4. Eski verileri taşıma

Ağ yeni ve henüz para yok mu? Bu adımı atlayın.

Oyuncuları ve parası olan bir sunucunuz varsa (`data.db` dosyası):

1. Sunucuyu durdurun ve `plugins/IBEconomy` klasörünü güvenli bir yere kopyalayın.
2. Bu sunucunun `config.yml` dosyasında `storage.type: mysql` yapın ve veritabanı bilgilerini girin (5. adımdaki `storage` bölümü).
3. Sunucuyu başlatıp şunu yazın:

```text
/ibe import sqlite
/ibe confirm
```

4. Sunucuyu yeniden başlatın.

Her şey taşınır: bakiyeler, geçmiş, mevduatlar, krediler, korumalar, görev ilerlemesi. Ya hepsi taşınır ya hiçbiri. Eski dosya yanında `data.db.moved-to-mysql` adıyla kalır. Oyuncunun MySQL'de zaten parası varsa büyük bakiye kalır.

İlanlar, posta, siparişler ve sözleşmeler `network.enabled: true` ile ilk açılışta kendiliğinden taşınır. Eski dosyaları `data/` içinde `.moved-to-mysql` sonekiyle kalır.

**Tek sunucuyu birkaçına mı bölüyorsunuz?** Önce verileri yukarıdaki gibi taşıyın, sonra dünyaları dağıtın. `world-groups` içindeki harita adlarını değiştirmeyin: para harita adıyla saklanır.

<a id="config"></a>
## 5. Her sunucuda config.yml

**`storage` bölümü tüm sunucularda aynıdır:**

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

**`network` ve `world-groups` bölümleri farklıdır.** Üç sunucu için hazır örnek.

**Hub** sunucusu:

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

**Anarşi** sunucusu:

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

**Survival** sunucusu:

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

İki ana kural:

- **Her sunucunun kendi `server-name` değeri vardır.** İki aynı ad hatadır, eklenti konsola yazar.
- **`world-groups` içinde her sunucuda ağın tüm haritaları bulunur, dünyalar ise yalnızca gerçekten oldukları yerde.** `[]` "bu harita var ama başka sunucuda" demektir. Bu yüzden dünyaların her sunucuda `world` adını taşıması sorun değildir.

`run-global-tasks: true` her yerde kalsın. Vergileri, piyangoyu ve wipe'ı yine tek sunucu yapar: sunucular kendileri anlaşır, o kapanırsa başkası devralır. `false` yalnızca bunu hiç yapmaması gereken sunucu içindir.

<a id="files"></a>
## 6. Tüm sunucularda aynı olması gereken dosyalar

Bir sunucuyu ayarlayın, sonra diğerlerine kopyalayın:

| Klasör veya dosya | Kopyalansın mı? |
|---|---|
| `currencies/` | **Mutlaka.** Para birimleri aynı olmalı |
| `lang/`, `config.yml` içindeki `group-names` | Evet, haritalar her yerde aynı adı taşısın |
| `shops/prices.yml`, `shops/exchange-market.yml` | Evet, hub bu haritanın borsasını gösteriyorsa |
| `shops/shop.yml` | Evet, bağış mağazası hub'da da açılıyorsa |
| `game/contracts.yml`, `shops/live-auction.yml` | Kendi haritasının sunucusunda gerekir; hub dosyasız da gösterir |
| `clans/clans.yml`, `game/ranks.yml`, `game/stickers.yml` | Evet: oyuncunun klanı, ayrıcalıkları ve çıkartmaları tüm ağda aynıdır |
| `pvp/arenas.yml` | Hayır: içinde arenaların kendi sunucusunun dünyasındaki koordinatları vardır |
| `pvp/` içindeki diğerleri, `events/` klasörü | Olur, ama sonra her sunucuda «Nerede çalışır» bölümünü kontrol edin |
| `holograms/`, `cases/`, `game/mines/` | Hayır: hologramlar, kasalar ve madenler kendi sunucusunun dünyasındadır |
| `data/`, `data.db` | **Asla kopyalamayın** |
| `economy/`, `land/`, `interface/`, `shops/sell.yml` ve diğer bölüm dosyaları ([liste](CONFIG.tr.md#config-files)) | Evet, kurallar tüm sunucularda aynı olur. `admin/web-panel.yml`: aynı makinedeki iki sunucuya farklı portlar gerekir |
| `config.yml` | Olur, sonra `server-name` ve `world-groups` değerlerini düzeltin |

<a id="check"></a>
## 7. Başlatma ve kontrol

1. **Tüm sunucuları yeniden başlatın** (ağ için `/ibe reload` yetmez).
2. Herhangi bir sunucuda `/ibe network` yazın. Hepsi görünmeli:

```text
/ibe network

Server network: 3 running (messages: database)
● hub (this server) — v1.6.0, players: 4, maps: hub
● anarchy — v1.6.0, players: 21, maps: anarchy
● survival — v1.6.0, players: 17, maps: survival
Shared jobs (taxes, lottery, wipe) are done by another server.
```

3. `/ibe doctor` yazın: tüm sunucuların adlarını, sürümlerini, para birimlerini ve haritalarını denetler, neyi düzelteceğinizi söyler.
4. Elle deneyin, iki dakika sürer:
   - Anarşi'de: `/eco give Adınız 100`, hub'a geçin, `/balance dollars` bu parayı gösterir;
   - Anarşi'de `/ah sell 10` ile ilan verin, hub'da `/ah anarchy` açın: ilan oradadır;
   - hub'da ikinci oyuncuyla satın alın ve onunla Anarşi'ye girin: eşya `/ibmail` içinde bekler.

<a id="hub"></a>
## 8. Ayrı sunucuda hub

Hub'a Anarşi dünyaları gerekmez. Oyuncu hub'dan:

- herhangi bir haritanın açık artırmasına, siparişlerine, borsasına ve sözleşmelerine bakabilir: `/ah anarchy`, `/contracts anarchy`;
- satın alıp teklif verebilir: para o haritanın bakiyesinden düşer, eşya o haritanın postasına gider;
- başka sunucuda sürse bile canlı açık artırmada teklif verebilir (`/bid`).

Sözleşme ve sipariş eşyaları yalnızca haritanın kendisinde teslim edilir. Ödül, oyuncu oraya girene kadar bekler ve kendiliğinden verilir.

Başka sunuculardaki haritalar için hub hologramları her zamanki gibi kurulur:

```text
/ibholo create ct contracts anarchy
/ibholo create la liveauction
/ibholo create ah auction anarchy
/ibholo create tops tops anarchy
```

<a id="shared"></a>
## 9. Ne ortak, ne ayrı

| Tüm ağda ortak | Her sunucuda ayrı |
|---|---|
| Bakiyeler, hazine, geçmiş, sıralamalar | Ayarlar ve dosyalar |
| Açık artırma, `/ibmail`, koliler, fiyat geçmişi | Koruma blokları, ev bölgeleri |
| Siparişler `/orders` | Tabela ve sandık mağazaları |
| Sözleşmeler ve canlı açık artırma | Satış sandıkları |
| Borsa fiyatları, `/sell` ve menülerin değişken fiyatları | Tüccarlar (NPC) ve stokları |
| Hediyeler, ödüller, genel güçlendiriciler | Hologramlar, heykeller, kasalar, slot makineleri |
| Mevduat, kredi, piyango, hedefler, görevler, başarımlar | Madenler |
| Dondurulan oyuncular, başka sunucudaki oyuncuya mesaj | Envanterler (eklenti dokunmaz) |
| Klanlar, kasaları, depoları ve etiketleri | |
| Klan üsleri, görevler, güçlendiriciler, savaşlar, ittifaklar, noktalar (bir kez ödenir ve sayılır) | |
| Arena ve düello galibiyetleri, çıkartmalar (1.6.0) | Arenalar, harita etkinlikleri, kurye, tuzaklar (1.6.0) |

<a id="v160"></a>
### Ağda arenalar, düellolar ve harita etkinlikleri (1.6.0)

Bunların hepsi bir dünyada olur, bu yüzden kendi haritasının sunucusunda ayarlanır. Haritayı `/ibe editor` içindeki «Nerede çalışır» bölümünde tam o sunucuda işaretleyin. Hub’da bir şey işaretlemeniz gerekmez.

| Özellik | Hangi sunucuda ayarlanır | Tüm ağda ortak olan |
|---|---|---|
| PvP arenaları ve düellolar | arenanın bulunduğu sunucu. Yalnızca aynı sunucudaki oyuncu düelloya çağrılabilir | galibiyetler, savaşçı sıralamaları, para |
| Airdrop, gizli tüccar, yarışmalar, boss, ölüm sandığı | haritanın dünyalarının bulunduğu sunucu | ödüller o haritanın bakiyesine gider |
| Kurye | haritanın dünyalarının bulunduğu sunucu | oyuncunun bugün aldığı paket sayısı |
| Savaş modu, savaş eşyaları, tuzak | gereken her sunucuda | yeni oyuncu koruması ve `/pvp on` · `/pvp off` seçimi |
| Çıkartmalar | her yerde aynı `game/stickers.yml` | satın alınan paketler ve takılan çıkartma |

**Bir harita iki sunucuda mı (anarchy-1 ve anarchy-2)?** Planlı etkinliği yalnızca biri başlatır, diğeri bekler. Arenalar her birinin kendisinindir.

Etkinlik hologramlarını haritanın sunucusuna koyun: hub, başka sunucuda ne olduğunu görmez.

<a id="safety"></a>
## 10. Güvenlik

- **Bir ilan iki kez satın alınamaz.** İlan, mektup, ödül ve teklif veritabanından tek adımda alınır ve bunu yalnızca bir sunucu başarır. İkinci alıcının parası hemen geri döner.
- **Aynı para iki kez harcanamaz**, aynı saniyede iki sunucuda bile.
- **Veritabanı yanıt vermiyor**: işlemler olmaz ("Ağ veritabanı yanıt vermiyor"), para ve eşya oyuncuda kalır. Postaya giden eşya `data/network-outbox.txt` dosyasında bekler ve veritabanı dönünce ulaşır. Bu dosyayı silmeyin.
- **Bir sunucu çöktü**: ilanları ve sözleşmeleri sağlamdır, canlı açık artırmayı başka sunucu bitirir.
- Veritabanı parolasını kimseye göstermeyin. `config.yml` ya da ekran görüntüsü paylaşırken çıkarın.
- Veritabanını yedekleyin, örneğin günde bir kez:

```text
mysqldump -u ibeconomy -p ibeconomy > ibeconomy-backup.sql
```

- **Eklentiyi tüm sunucularda birlikte güncelleyin**: hepsini durdurun, dosyayı değiştirin, başlatın.
- Envanteri sunucular arasında taşıyan eklentileri, Anarşi eşyaları Survival'a geçmeyecek şekilde ayarlayın. IB Economy başka eklentilerin envanterlerini denetlemez.

<a id="backup"></a>
### Ağda yedek ve geri yükleme (1.6.0)

- **Yalnızca veritabanı yedeği yeter.** İçinde her sunucunun dosyalarının taze kopyası da vardır: `ibeco_files` tablosu, parolasız. Her sunucunun kendi kopyası vardır, adı `server-name` ile başlar. [Ayrıntılı](GUIDE.tr.md#mysql-files)
- **`/ibe backup`** ortak veritabanının tamamını ve komutu yazdığınız sunucunun dosyalarını kaydeder.

**Tüm ağı tam yedekten geri getirmek**

1. Yedeğin bulunduğu sunucuda `/ibe restore full-….zip` ve `/ibe confirm` yazın.
2. **Bütün** sunucuları durdurun.
3. Önce bu sunucuyu başlatın ve konsolda `Restore: the database was brought back` satırını bekleyin.
4. Diğerlerini başlatın. Veritabanı tüm ağ için geri geldi, dosyalar yalnızca ilk sunucuda.

**Bir sunucuda eklenti klasörü kayboldu**

1. Eklentiyi kurun, `config.yml` içinde `storage`, `network` ve `world-groups` bölümlerini doldurun, sunucuyu başlatın.
2. `/ibe restore mysql` kopyaları gösterir. Bu sunucunun adıyla başlayanı seçin: `/ibe restore mysql anarchy-1a2b3c`, sonra `/ibe confirm`.
3. Yalnızca bu sunucuyu yeniden başlatın, diğerleri çalışmaya devam edebilir.

<a id="redis"></a>
## 11. Redis gerekli mi?

Hayır. Varsayılan olarak (`sync: database`) sunucular haberleri aynı veritabanından yarım saniyede alır. Redis bunu anında yapar ve zaten Redis'i olan büyük ağlara yarar:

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

Ayar tüm sunucularda aynı olmalıdır. MySQL yine gerekir. Redis açılışta yanıt vermezse eklenti kendiliğinden veritabanına geçer ve bunu yazar.

<a id="errors"></a>
## 12. Sık hatalar

| Gördüğünüz | Neden ve çözüm |
|---|---|
| `/ibe network` yalnızca bu sunucuyu gösteriyor | Farklı veritabanları. `host`, `database` ve `table-prefix` değerlerini karşılaştırın, ikisini de yeniden başlatın |
| `Access denied for user` | Yanlış kullanıcı ya da parola, veya kullanıcı başka adres için oluşturulmuş (3. adım) |
| `Communications link failure`, `Connection refused` | Veritabanı çalışmıyor, adres yanlış ya da port güvenlik duvarında kapalı |
| "İKİ SUNUCUNUN server-name DEĞERİ AYNI" | Farklı adlar verip yeniden başlatın |
| "network.enabled true ama storage.type mysql değil" | Bu sunucuda `storage.type: mysql` yapın |
| `/ibe doctor`: world-groups içinde harita yok | `harita_adi: []` satırını ekleyin |
| Oyuncunun parası sunucularda farklı | Proxy UUID iletmiyor ya da `currencies/` farklı |
| 8156 veya 8765 portu dolu | Tek bilgisayarda iki sunucu. `public-top` ve `web-panel` için başka `port` verin ya da diğer sunucularda kapatın |
| Arena, sandık ya da boss görünmüyor | Harita yanlış sunucuda işaretli. Onu «Nerede çalışır» bölümünde bu haritanın dünyalarının bulunduğu sunucuda işaretleyin |
| Oylar gelmiyor | Votifier oyu ağdaki herhangi bir tek sunucuya göndermeli: ödül oyuncunun olduğu yere gider |

<a id="faq"></a>
## 13. Sorular

**Aynı harita iki sunucuda (anarchy-1 ve anarchy-2) olur mu?** Olur: farklı `server-name`, aynı harita adı. Para, açık artırma ve sözleşmeler ortak olur.

**Veritabanı sunucularla aynı bilgisayarda olabilir mi?** Evet, en kolayı budur: `host: localhost`.

**Zayıf bir makine yeter mi?** Evet. Eklenti veritabanına yalnızca işlem olunca yazar.

**Tek sunucuya nasıl dönerim?** O sunucuda `storage.type: mysql` ve `network.enabled: true` kalsın, her şey çalışmaya devam eder. Yalnızca `network`'ü kapatırsanız ilanlar ve posta veritabanında kalır, oyunda görünmez.

**Bazı sunucular ayrı kalabilir mi?** Evet, onlarda `network`'ü açmayın ve bu veritabanını yazmayın.
