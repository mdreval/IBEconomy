[English](EDITOR.md) · [Русский](EDITOR.ru.md) · [Українська](EDITOR.uk.md) · [Deutsch](EDITOR.de.md) · [Español](EDITOR.es.md) · [Français](EDITOR.fr.md) · [Polski](EDITOR.pl.md) · [Português](EDITOR.pt.md) · **Türkçe** · [中文](EDITOR.zh.md)

# Düzenleyici, 2. sayfa: her düğme

Burada `/ibe editor` ikinci sayfasının **her düğmesi** var (1.6.0): nasıl değiştirilir, başta ne vardır ve dosyada nerededir. Her özelliğin ne yaptığı ve nasıl başlatıldığı [rehberde](GUIDE.tr.md#v160).

**Nasıl açılır:** `/ibe editor` → **Sonraki sayfa**. İzin: `ibeconomy.admin`.

- **Sayı:** tık artırır, sağ tık azaltır, **Shift + tık** — kendi sayınızı sohbete yazarsınız. Sınırlar tabloda.
- **Açık / kapalı:** tek tık.
- **Metin ve listeler:** tıklayın, sonra sohbete yazın. `cancel` — hiçbir şey değişmez.
- **Eşyalar:** düğmeyi açın ve alttaki envanterinizden eşyalara tıklayın, sizde kalırlar.
- **Geri alma:** üstteki saat son 30 değişikliği geri alır.
- Her şey hemen kaydedilir, `/ibe reload` gerekmez. Dosyayı elle değiştirdiyseniz gerekir.

| | |
|---|---|
| [PvP ve düello arenaları](#arenas) | [Bahisli düello](#duels) |
| [Savaş modu](#combat) | [Savaş eşyaları](#battle) |
| [Savaş eşyaları → Tuzak](#trap) | [Hava yardımı](#airdrop) |
| [Gizli tüccar → Ayarlar](#trader) | [Gizli tüccar → Mallar](#trader-goods) |
| [Yarışmalar → Yarışmalar ve takvim](#contest) | [Boss → Bosslar ve takvim](#boss) |
| [Yarışmalar / Boss → İlk üç ödülü](#contest-prizes) | [Ölüm sandığı](#deathchest) |
| [Kurye](#courier) | [Sezon bileti](#pass) |
| [Ekonomi etkinlikleri](#events) | [Başarımlar](#achievements) |
| [Çıkartmalar](#stickers) | [Çıkartmalar → bir paket → kendi çıkartmaların](#sticker) |
| [Güçlendiriciler](#boosters) | [Promosyon kodları](#promo) |
| [Ücretli duyurular](#announce) | [Demirci](#smith) |
| [İçecekler → İçecekler](#drinks) | [İçecekler → Vape'ler](#vapes) |
| [Kişisel depo](#storage) | [Kumarhane](#casino) |
| [Kumarhane → Slot makineleri: semboller](#slots) | [Klanlar → Temel ayarlar](#clan-common) |
| [Klanlar → Para ve sıfırlama](#clan-money) | [Klanlar → Roller](#clan-roles) |
| [Klanlar → Seviyeler](#clan-levels) | [Klanlar → Deneyim](#clan-xp) |
| [Klanlar → Görevler](#clan-tasks) | [Klanlar → Klan güçlendiricileri](#clan-boosters) |
| [Klanlar → Etiket stilleri](#clan-styles) | [Klanlar → Üs ve kalkan](#clan-base) |
| [Klanlar → Üs seviyeleri](#clan-base-levels) | [Klanlar → Savaşlar, noktalar, şöhret](#clan-wars) |
| [Klanlar → Klan setleri](#clan-kits) |  |

<a id="arenas"></a>
## PvP ve düello arenaları

Dosya: `plugins/IBEconomy/pvp/arenas.yml` → `arenas`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | — | `name` |
| **Simge** | alttaki envanterinizde bir eşyaya tıklayın | `IRON_SWORD` | `icon` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Türü** | tık — listeden seçin: `pvp` — PvP arenası; `duel` — Düello arenası | `pvp` | `type` |
| **Yarıçap, blok** | 3 ile 500 arası | — | `radius` |
| **Alt, Y** | -64 ile 2000 arası | — | `min-y` |
| **Üst, Y** | -64 ile 2000 arası | — | `max-y` |
| **Nerede belirir** | tık — listeden seçin: `random` — İçeride rastgele; `points` — İşaretli noktalarda | `random` | `entry` |
| **Belirme noktaları** | Tıkla — haritadaki yerler | `[]` | `points` |
| **Girişte koruma, saniye** | 0 ile 600 arası | `5` | `protect-seconds` |
| **Çıkış için bekleme, saniye**<br>0 — hemen çıkış. Dövüşte asla | 0 ile 600 arası | `0` | `leave-seconds` |
| **Ölünce eşyalar kalır**<br>Kapalı — eşyalar her ölümde düşer: oyuncu, boss, moblar veya düşme | açık ya da kapalı | `false` | `keep-items` |
| **Ölünce seviyeler kalır** | açık ya da kapalı | `true` | `keep-levels` |
| **Öldürmek iyileştirir** | açık ya da kapalı | `false` | `heal-on-kill` |
| **En çok oyuncu** | 0 ile 1000 arası | `0` | `max-players` |
| **Giriş ücreti** | sayı | `0` | `entry-price` |
| **Neler serbest** | açın, tık her birini açıp kapatır: `pearl` — Ender incisi; `golden-apple` — Altın elma; `enchanted-apple` — Büyülü altın elma; `potion` — İksirler; `drinks` — /drinks içecekleri; `totem` — Totemler; `shield` — Kalkanlar; `bow` — Yay ve arbalet; `crystal` — Kristal ve çapalar; `trident` — Üç dişli mızrak; `mace` — Gürz; `wind-charge` — Rüzgâr topları; `fishing-rod` — Oltalar; `battle-items` — Savaş eşyaları; `chorus` — Koro meyvesi; `elytra` — Elitra; … | — | `allow` |
| **Diğer yasak eşyalar**<br>Örneğin NETHERITE_* ya da FIREWORK_ROCKET | Tıkla — satır satır | `[]` | `forbidden` |
| **Yalnızca girişten**<br>Yürüyerek girilmez | açık ya da kapalı | `true` | `closed` |
| **Çitin tavanı**<br>Kubbe duvarların üstünden başlar ve arenanın ortasına doğru yükselir. Hazır çit, tıktan birkaç saniye sonra kendiliğinden yeniden kurulur | tık — listeden seçin: `flat` — Düz; `dome` — Kubbe | `flat` | `roof` |
| **Kubbenin yüksekliği**<br>Ortası duvarlardan kaç blok yüksek. 0 — arenanın boyutuna göre hesaplanır | 0 ile 300 arası | `0` | `dome-height` |
| **WorldGuard bölgesinin önceliği**<br>Çevredeki bölgelerden yüksek olmalı, yoksa onların kuralları geçerli olur | 0 ile 1000 arası | `15` | `priority` |
| **Ödül: para** | sayı | `100` | `reward.money` |
| **Para birimi** | listeden para birimi seçin | `""` | `reward.currency` |
| **Ödül: eşyalar** | açın ve envanterinizdeki eşyalara tıklayın; Shift + tık — adet (ve şans) | `[]` | `reward.items` |
| **Komutlar**<br>Konsol çalıştırır, %player% oyuncudur: ibcase givekey %player% common 1 | Tıkla — satır satır | `[]` | `reward.commands` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Nerede çalışır**<br>Harita yoksa çalışmaz | Tıkla: haritaları seç | `[]` | `maps` |
| **Aynı kurban, günde kaç kez**<br>Aynı oyuncunun günde kaç kez öldürülmesi para verir ve sıralamaya girer. 0 — hepsi | 0 ile 10000 arası | `10` | `same-victim-per-day` |
| **Aynı IP'yi say**<br>Kapalı — kendi ikinci hesabını öldürmek bir şey kazandırmaz | açık ya da kapalı | `false` | `count-same-ip` |
| **Arenada yasak komutlar**<br>Savaş yokken bile çalışmaz. Örneğin sethome: /cmi sethome da kapanır | Tıkla — satır satır | … | `blocked-commands` |
| **Arenada yan tablo** | açık ya da kapalı | `true` | `board.enabled` |
| **Kimin tablosu** | tık — listeden seçin: `own` — Eklentinin; `off` — Yok (TAB gösterir) | `own` | `board.mode` |
| **Tablo başlığı** | sohbete yazın | `&c&l⚔ {t:ar-b-title} ⚔` | `board.title` |
| **Tablo satırları**<br>Hangi sözcükler kullanılabilir: [rehberde](GUIDE.tr.md#arena-board) | Tıkla — satır satır | … | `board.lines` |
| **Düello başlığı** | sohbete yazın | `&b&l⚔ {t:ar-b-duel} ⚔` | `board.duel-title` |
| **Düello satırları** | Tıkla — satır satır | … | `board.duel-lines` |

<a id="duels"></a>
## Bahisli düello

Dosya: `plugins/IBEconomy/pvp/duels.yml`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Nerede çalışır**<br>Harita yoksa çalışmaz | Tıkla: haritaları seç | `[]` | `maps` |
| **Para birimi** | listeden para birimi seçin | `""` | `currency` |
| **En az bahis**<br>Parasına düellolar için. 0 (bahissiz) her zaman seçilebilir | sayı | `0` | `min-stake` |
| **En çok bahis** | sayı | `100000` | `max-stake` |
| **Başlangıç bahsi**<br>/duel penceresinde başta görünen | sayı | `0` | `default-stake` |
| **Düğme adımı**<br>«Daha çok» ya da «daha az» tıklaması bahsi ne kadar değiştirir | sayı | `500` | `step` |
| **Hazineye, %** | 0 ile 100 arası | `5` | `tax-percent` |
| **Yanıt süresi, saniye** | 10 ile 3600 arası | `60` | `accept-seconds` |
| **Savaş öncesi sayım, saniye** | 0 ile 600 arası | `5` | `start-seconds` |
| **En uzun savaş, dakika**<br>Sonra berabere, bahisler döner. 0 — süresiz, biri kazanana kadar | 0 ile 1000 arası | `5` | `max-minutes` |
| **Kimse vurmuyor: berabere, dakika**<br>Dövüşmeyen iki kişi arenayı işgal etmesin diye. Bahisler döner. 0 — izleme | 0 ile 1000 arası | `2` | `idle-minutes` |
| **Arenadan dönüş, saniye**<br>Kazananın rakibin eşyalarını toplama süresi, sonra geri döner | 0 ile 600 arası | `10` | `return-seconds` |
| **Dövüşten önce çıkış süresi, sn**<br>"Çıkış" köylüsü veya /arena leave. Bahisler ikisine de döner. İlk vuruştan sonra çıkış yok | 0 ile 600 arası | `5` | `leave-seconds` |
| **Düello arenası yoksa normalde**<br>Boş düello arenası yoksa dövüş PvP arenasında olur | açık ya da kapalı | `true` | `on-common-arena` |
| **Yabancılar karışamaz**<br>PvP arenasında iki düellocu yalnızca birbirini yaralar. Başkaları onları, onlar da başkalarını yaralayamaz | açık ya da kapalı | `true` | `protect` |
| **Aynı adrese izin ver**<br>Kapalı — aynı adresten iki hesap düelloyla para aktaramaz | açık ya da kapalı | `false` | `allow-same-ip` |
| **Sunucu kitli düellolar**<br>Kendi eşyalar saklanır ve geri gelir | açık ya da kapalı | `true` | `modes.kit` |
| **Parasına düellolar**<br>Kendi eşyaları, envanter ikisinde de kalır | açık ya da kapalı | `true` | `modes.money` |
| **Her şeyine düellolar**<br>Kaybedenin tüm envanteri düşer | açık ya da kapalı | `true` | `modes.all` |
| **Kitle zafer ödülü**<br>Sunucu öder, 0 — yok | sayı | `0` | `kit-reward` |
| **Günde en çok ödül** | 0 ile 10000 arası | `10` | `kit-reward-per-day` |
| **Kitle izinli komutlar** | Tıkla — satır satır | `[duel, duels, arena, arenas, msg, m, tell, w, r, reply]` | `kit-commands` |

**Düello kitleri** (`plugins/IBEconomy/pvp/duel-kits.yml`): Eşyaları giy ve yerlerine koy: zırh, ikinci el, iksir, yemek. Düello aynen böyle verir, eşyaların sende kalır. [GUIDE](GUIDE.tr.md#duel-kits)

**Miktarlar ve eşyalar fareyle.** Kitin kartını açın ve içeriği gösteren kitaba tıklayın. Pencere kiti yuvalara göre gösterir: üstte zırh ve ikinci el, altta hızlı erişim çubuğu.

- Eşyaya tık: bir fazla. Sağ tık: bir eksik. Shift ile: 16'şar. 0 olunca kitten çıkar.
- Bir yuvaya 99'a kadar sığar, iksirler de. Zırh ve silahlar her zaman tek tek.
- Aşağıda kendi envanterinizdeki bir eşyaya tık: kopyası kite eklenir, sizinki sizde kalır.

<a id="combat"></a>
## Savaş modu

Dosya: `plugins/IBEconomy/pvp/combat.yml`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Nerede çalışır**<br>Harita yoksa çalışmaz | Tıkla: haritaları seç | `[]` | `maps` |
| **Savaş süresi, saniye** | 1 ile 600 arası | `15` | `seconds` |
| **Savaşta komut yok** | açık ya da kapalı | `true` | `block-commands` |
| **İzinli komutlar** | Tıkla — satır satır | … | `allowed-commands` |
| **Savaşta uçmak yok** | açık ya da kapalı | `true` | `no-flight` |
| **Savaşta elitra yok** | açık ya da kapalı | `false` | `no-elytra` |
| **Çubuğun üstünde süre** | açık ya da kapalı | `true` | `action-bar` |
| **Vuruştan sonra rakibin canı** | açık ya da kapalı | `true` | `health-bar` |
| **Kaç saniye gösterilsin** | 1 ile 30 arası | `2` | `hit-seconds` |
| **Üstte rakibin can çubuğu** | açık ya da kapalı | `false` | `top-bar` |
| **Oyundan çıkmak ölümdür** | açık ya da kapalı | `true` | `quit-is-death` |
| **Oyuncu öldürürse eşyalar hep düşer**<br>Dünya envanteri korusa bile (keepInventory). Arena ve düelloları etkilemez: kendi kuralları var | açık ya da kapalı | `false` | `always-drop` |
| **Kendi öldürme mesajları** | açık ya da kapalı | `true` | `kill-messages` |
| **Öldürme yazıları**<br>%killer%, %victim%, %weapon%, %health% | Tıkla — satır satır | `[{t:cb-kill-1}, {t:cb-kill-2}, {t:cb-kill-3}]` | `messages` |
| **Yeni oyuncu koruması, dakika** | 0 ile 100000 arası | `30` | `newbie-minutes` |
| **Büyülü elma arası, saniye** | 0 ile 3600 arası | `20` | `cooldowns.enchanted-apple` |
| **Altın elma arası, saniye** | 0 ile 3600 arası | `0` | `cooldowns.golden-apple` |
| **Ara yalnızca savaşta ve arenada** | açık ya da kapalı | `true` | `cooldowns.only-in-combat` |
| **Ara boss savaşında da geçerli** | açık ya da kapalı | `false` | `cooldowns.at-boss` |
| **Büyülü elma tarifi**<br>Bir elma ve çevresinde 8 altın blok | açık ya da kapalı | `false` | `enchanted-apple-recipe` |
| **Oyuncular PvP kapatır: /pvpmode**<br>Ayrıca ibeconomy.pvp.toggle izni gerekir | açık ya da kapalı | `false` | `toggle.enabled` |
| **Yeniden değiştirme, dakika** | 0 ile 100000 arası | `30` | `toggle.cooldown-minutes` |

<a id="powerblocks"></a>
## Geliştirilmiş bloklar

Dosya: `plugins/IBEconomy/game/power-blocks.yml` → `blocks`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:pb-super-furnace}` | `name` |
| **Blok** | alttaki envanterinizde bir eşyaya tıklayın | `FURNACE` | `item` |
| **Kaç kat hızlı** | 1 ile 100 arası | `3` | `speed` |
| **Kaç kat fazla** | 1 ile 16 arası | `2` | `luck` |
| **Yakıt kaç kat uzun sürer** | 1 ile 100 arası | `3` | `fuel` |
| **Yarıçap, chunk** | 0 ile 8 arası | `4` | `radius` |
| **Tıklamadan sonra çalışır, saat** | 1 ile 100000 arası | `24` | `hours` |
| **Oyuncu başına yükleyici** | 0 ile 1000 arası | `2` | `loaders.per-player` |
| **Sunucudaki yükleyiciler** | 0 ile 10000 arası | `20` | `loaders.per-server` |
| **Şansın çoğaltmadığı şeyler** | Tıkla — satır satır | `[WET_SPONGE]` | `no-luck` |

[GUIDE](GUIDE.tr.md#power-blocks)

<a id="battle"></a>
## Savaş eşyaları

Dosya: `plugins/IBEconomy/pvp/battle-items.yml` → `items`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `disorientation`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:bi-disorientation}` | `name` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Eldeki eşya** | alttaki envanterinizde bir eşyaya tıklayın | `ENDER_EYE` | `item` |
| **Parlar** | açık ya da kapalı | `true` | `glow` |
| **Yeniden kullanım, saniye** | 0 ile 100000 arası | `45` | `cooldown-seconds` |
| **Yarıçap, blok** | 1 ile 50 arası | `10` | `radius` |
| **Etkiler** | açın: etkileri, seviyeleri ve saniyeleri seçin | `[blindness;1;5, nausea;1;8, weakness;1;5]` | `effects` |
| **Yanma, saniye** | 1 ile 60 arası | — | `fire-seconds` |
| **Donma, saniye** | 1 ile 30 arası | — | `freeze-seconds` |
| **Hasar** | -20 ile 100 arası | — | `stats.attack_damage` |
| **Can, 2 = bir kalp** | -19 ile 200 arası | — | `stats.max_health` |
| **Zırh** | -30 ile 30 arası | — | `stats.armor` |
| **Zırh sertliği** | -20 ile 20 arası | — | `stats.armor_toughness` |
| **Hız, %** | -90 ile 300 arası | — | `stats.movement_speed` |
| **Saldırı hızı, %** | -90 ile 300 arası | — | `stats.attack_speed` |
| **Üretilebilir** | açık ya da kapalı | `true` | `recipe.enabled` |
| **Kaç tane çıkar** | 1 ile 64 arası | `1` | `recipe.amount` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Nerede çalışır**<br>Harita yoksa çalışmaz | Tıkla: haritaları seç | `[]` | `maps` |
| **Dövüşün yasak olduğu yerde**<br>Açık — pvp: deny olan spawn'da da çalışır. Oyuncu özellerinde her zaman çalışır | açık ya da kapalı | `false` | `in-safe-zones` |
| **Yalnızca açık artırmada satış**<br>Açık — tabela dükkânlarında ve siparişlerle satılmaz. Alıcı onları asla almaz | açık ya da kapalı | `true` | `auction-only` |

<a id="trap"></a>
## Savaş eşyaları → Tuzak

Dosya: `plugins/IBEconomy/pvp/trap.yml`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Kaç saniye durur** | 1 ile 600 arası | `10` | `seconds` |
| **Yeniden kullanım, saniye** | 0 ile 100000 arası | `30` | `cooldown-seconds` |
| **Küpün kenarı, blok**<br>5 — içi 3×3, 7 — içi 5×5 | 3 ile 11 arası | `5` | `size` |
| **Küpün bloğu** | alttaki envanterinizde bir eşyaya tıklayın | `OBSIDIAN` | `block` |
| **Eldeki eşya** | alttaki envanterinizde bir eşyaya tıklayın | `NETHERITE_SCRAP` | `item` |
| **Ad** | sohbete yazın | `{t:tp-name}` | `name` |
| **Parlar** | açık ya da kapalı | `true` | `glow` |
| **Üretilebilir** | açık ya da kapalı | `true` | `recipe.enabled` |
| **Kaç tane çıkar** | 1 ile 64 arası | `1` | `recipe.amount` |

<a id="airdrop"></a>
## Hava yardımı

Dosya: `plugins/IBEconomy/events/airdrop.yml` → `list`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `common`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:adn-common}` | `name` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Sandık bloğu** | alttaki envanterinizde bir eşyaya tıklayın | `CHEST` | `block` |
| **Ne sıklıkla çıkar**<br>Diğerlerinden fazla — daha sık | 0 ile 10000 arası | `40` | `weight` |
| **Farklı eşya, en az** | 1 ile 27 arası | `5` | `min-items` |
| **En çok eşya** | 1 ile 27 arası | `9` | `max-items` |
| **İçinde ne var**<br>Her birinin kendi şansı var | açın ve envanterinizdeki eşyalara tıklayın; Shift + tık — adet (ve şans) | … | `items` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Nerede çalışır**<br>Harita yoksa çalışmaz | Tıkla: haritaları seç | `[]` | `maps` |
| **Takvime göre**<br>Kapalı — yalnızca "Şimdi başlat" | açık ya da kapalı | `true` | `schedule` |
| **Kaç dakikada bir** | 1 ile 100000 arası | `120` | `every-minutes` |
| **Artı rastgele, dakika**<br>90’da bir ve artı 30 — sonraki 90–120 dakika içinde | 0 ile 100000 arası | `30` | `spread-minutes` |
| **Haritada en az oyuncu** | 1 ile 1000 arası | `2` | `min-players` |
| **Günler**<br>Hiçbiri seçilmedi — her gün | açın, tık her birini açıp kapatır: `MON` — pazartesi; `TUE` — salı; `WED` — çarşamba; `THU` — perşembe; `FRI` — cuma; `SAT` — cumartesi; `SUN` — pazar | `[]` | `days` |
| **Başlangıç**<br>Sunucu saati: 18:00 | sohbete yazın | `00:00` | `from` |
| **Bitiş**<br>Sunucu saati: 22:00 | sohbete yazın | `23:59` | `to` |
| **Hangi dünyada (isteğe bağlı)**<br>Hiçbiri — haritanın normal dünyası, hub değil | Tıkla: haritaları seç | `[]` | `worlds` |
| **En yakın, blok**<br>Dünyanın doğma noktasından | 0 ile 1000000 arası | `100` | `min-distance` |
| **En uzak, blok** | 1 ile 1000000 arası | `1500` | `max-distance` |
| **Açılma süresi, saniye**<br>O zamana kadar açılmaz, geri sayım üstünde görünür | 0 ile 100000 arası | `300` | `open-after-seconds` |
| **Kalış, dakika** | 1 ile 10000 arası | `10` | `stay-minutes` |
| **Koordinatları yaz** | açık ya da kapalı | `true` | `tell-place` |
| **Üstünde ışın** | açık ya da kapalı | `true` | `beam` |
| **Ekranın üstünde pusula**<br>Haritadaki oyunculara yerin yönü ve uzaklığı | açık ya da kapalı | `false` | `compass` |
| **Çubuk rengi** | tık — listeden seçin: `PINK` — Pembe; `BLUE` — Mavi; `RED` — Kırmızı; `GREEN` — Yeşil; `YELLOW` — Sarı; `PURPLE` — Mor; `WHITE` — Beyaz | `YELLOW` | `bar-color` |
| **Yöneticilere ışınlanma düğmesi**<br>Yöneticiler sohbette ışınlanma düğmesini görür, oyuncular görmez | açık ya da kapalı | `true` | `admin-teleport` |
| **Oyuncular parayla çağırır**<br>Düğme /mapevents içinde: oyuncu öder, haritasına airdrop düşer | açık ya da kapalı | `false` | `call.enabled` |
| **Çağırma ücreti** | sayı | `100` | `call.price` |
| **Çağırma para birimi** | listeden para birimi seçin | `rubies` | `call.currency` |
| **Çağırmalar arası, dakika** | sayı | `60` | `call.cooldown-minutes` |

<a id="trader"></a>
## Gizli tüccar → Ayarlar

Dosya: `plugins/IBEconomy/events/secret-trader.yml`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Nerede çalışır**<br>Harita yoksa çalışmaz | Tıkla: haritaları seç | `[]` | `maps` |
| **Takvime göre**<br>Kapalı — yalnızca "Şimdi başlat" | açık ya da kapalı | `true` | `schedule` |
| **Kaç dakikada bir** | 1 ile 100000 arası | `180` | `every-minutes` |
| **Artı rastgele, dakika**<br>90’da bir ve artı 30 — sonraki 90–120 dakika içinde | 0 ile 100000 arası | `60` | `spread-minutes` |
| **Haritada en az oyuncu** | 1 ile 1000 arası | `1` | `min-players` |
| **Günler**<br>Hiçbiri seçilmedi — her gün | açın, tık her birini açıp kapatır: `MON` — pazartesi; `TUE` — salı; `WED` — çarşamba; `THU` — perşembe; `FRI` — cuma; `SAT` — cumartesi; `SUN` — pazar | `[]` | `days` |
| **Başlangıç**<br>Sunucu saati: 18:00 | sohbete yazın | `00:00` | `from` |
| **Bitiş**<br>Sunucu saati: 22:00 | sohbete yazın | `23:59` | `to` |
| **Hangi dünyada (isteğe bağlı)**<br>Hiçbiri — haritanın normal dünyası, hub değil | Tıkla: haritaları seç | `[]` | `worlds` |
| **Başındaki ad** | sohbete yazın | `{t:sc-name}` | `name` |
| **Nerede** | tık — listeden seçin: `random` — Rastgele yerde; `spots` — İşaretli yerlerde | `random` | `place` |
| **İşaretli yerler** | Tıkla — haritadaki yerler | `[]` | `spots` |
| **En yakın, blok**<br>Dünyanın doğma noktasından | 0 ile 1000000 arası | `50` | `min-distance` |
| **En uzak, blok** | 1 ile 1000000 arası | `800` | `max-distance` |
| **Sohbette ne yazsın** | tık — listeden seçin: `exact` — Tam koordinat; `area` — Yaklaşık yer; `none` — Kendiniz arayın | `area` | `hint` |
| **Ekranın üstünde pusula**<br>Haritadaki oyunculara yerin yönü ve uzaklığı | açık ya da kapalı | `false` | `compass` |
| **Çubuk rengi** | tık — listeden seçin: `PINK` — Pembe; `BLUE` — Mavi; `RED` — Kırmızı; `GREEN` — Yeşil; `YELLOW` — Sarı; `PURPLE` — Mor; `WHITE` — Beyaz | `PURPLE` | `bar-color` |
| **Yöneticilere ışınlanma düğmesi**<br>Yöneticiler sohbette ışınlanma düğmesini görür, oyuncular görmez | açık ya da kapalı | `true` | `admin-teleport` |
| **Kalış, dakika** | 1 ile 10000 arası | `15` | `stay-minutes` |
| **Getirdiği mal sayısı**<br>Her seferinde listeden bu kadar rastgele mal getirir | 1 ile 21 arası | `5` | `goods-count` |
| **Kıyafet** | tık — listeden seçin: `CARTOGRAPHER` — Haritacı; `CLERIC` — Rahip; `LIBRARIAN` — Kütüphaneci; `WEAPONSMITH` — Silah ustası; `ARMORER` — Zırhçı; `BUTCHER` — Kasap; `FARMER` — Çiftçi; `FISHERMAN` — Balıkçı; `FLETCHER` — Okçu; `LEATHERWORKER` — Derici; `MASON` — Taş ustası; `SHEPHERD` — Çoban; `TOOLSMITH` — Alet ustası; `NITWIT` — Saf köylü | `CARTOGRAPHER` | `profession` |

<a id="trader-goods"></a>
## Gizli tüccar → Mallar

Dosya: `plugins/IBEconomy/events/secret-trader.yml` → `goods`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

Dosyadaki kayıtta, örneğin `totem`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Eşya** | alttaki envanterinizde bir eşyaya tıklayın | `TOTEM_OF_UNDYING` | `item` |
| **Fiyat** | sayı | `15000` | `price` |
| **Para birimi** | listeden para birimi seçin | `""` | `currency` |
| **Kaç tane var** | 1 ile 10000 arası | `3` | `stock` |
| **Oyuncu başına, 0 — sınırsız** | 0 ile 10000 arası | `1` | `per-player` |
| **Ne sıklıkla çıkar**<br>Diğerlerinden fazla — daha sık | 0 ile 10000 arası | `10` | `weight` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |

<a id="contest"></a>
## Yarışmalar → Yarışmalar ve takvim

Dosya: `plugins/IBEconomy/events/contests.yml` → `list`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `fishing`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:ctn-fishing}` | `name` |
| **Ne sayılır** | tık — listeden seçin: `fish` — Balık; `ore` — Cevher; `wood` — Odun; `mobs` — Yaratıklar; `harvest` — Olgun ürün | `fish` | `type` |
| **Dakika** | 1 ile 10000 arası | `10` | `minutes` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Nerede çalışır**<br>Harita yoksa çalışmaz | Tıkla: haritaları seç | `[]` | `maps` |
| **Takvime göre**<br>Kapalı — yalnızca "Şimdi başlat" | açık ya da kapalı | `true` | `schedule` |
| **Kaç dakikada bir** | 1 ile 100000 arası | `90` | `every-minutes` |
| **Artı rastgele, dakika**<br>90’da bir ve artı 30 — sonraki 90–120 dakika içinde | 0 ile 100000 arası | `20` | `spread-minutes` |
| **Haritada en az oyuncu** | 1 ile 1000 arası | `2` | `min-players` |
| **Günler**<br>Hiçbiri seçilmedi — her gün | açın, tık her birini açıp kapatır: `MON` — pazartesi; `TUE` — salı; `WED` — çarşamba; `THU` — perşembe; `FRI` — cuma; `SAT` — cumartesi; `SUN` — pazar | `[]` | `days` |
| **Başlangıç**<br>Sunucu saati: 18:00 | sohbete yazın | `00:00` | `from` |
| **Bitiş**<br>Sunucu saati: 22:00 | sohbete yazın | `23:59` | `to` |
| **Hangi dünyada (isteğe bağlı)**<br>Hiçbiri — haritanın tüm dünyalarında | Tıkla: haritaları seç | `[]` | `worlds` |
| **Üstte çubuk**<br>Ekranın üstünde can ya da puan | açık ya da kapalı | `false` | `boss-bar` |
| **Çubuk rengi** | tık — listeden seçin: `PINK` — Pembe; `BLUE` — Mavi; `RED` — Kırmızı; `GREEN` — Yeşil; `YELLOW` — Sarı; `PURPLE` — Mor; `WHITE` — Beyaz | `YELLOW` | `bar-color` |
| **Ödül için en az puan**<br>Daha az puanı olan birinci bile olsa ödül almaz | 1 ile 100000 arası | `1` | `min-score` |

<a id="boss"></a>
## Boss → Bosslar ve takvim

Dosya: `plugins/IBEconomy/events/boss.yml` → `list`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `wither-king`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:bon-wither-king}` | `name` |
| **İsim rengi**<br>Seçilmediyse adın kendisindeki gibi | tık — listeden seçin | — | `color` |
| **Simge** | alttaki envanterinizde bir eşyaya tıklayın | `WITHER_SKELETON_SKULL` | `icon` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Seviye**<br>İsimde ve çubuk renginde görünür. Güç ayrıca ayarlanır | tık — listeden seçin: `common` — Sıradan; `rare` — Nadir; `epic` — Destansı; `legendary` — Efsanevi; `mythic` — Mitik | `mythic` | `tier` |
| **Çıkma şansı**<br>Her seferinde rastgele bir boss çıkar. İki kat sayı — iki kat sık, 0 — yalnızca şimdi başlat düğmesiyle | 0 ile 1000 arası | `10` | `chance` |
| **Hangi yaratık** | tık — listeden seçin: `ZOMBIE` — Zombi; `HUSK` — Kuru zombi; `SKELETON` — İskelet; `STRAY` — Buzul iskeleti; `WITHER_SKELETON` — Wither iskeleti; `PIGLIN_BRUTE` — Piglin yabanisi; `VINDICATOR` — Savunucu; `IRON_GOLEM` — Demir golem; `RAVAGER` — Yağmacı canavar; `BLAZE` — Alaz; `SPIDER` — Örümcek; `ZOGLIN`; `WARDEN` — Muhafız | `WITHER_SKELETON` | `mob` |
| **Can** | 1 ile 1000000 arası | `2000` | `health` |
| **Vuruş hasarı** | 0 ile 1000 arası | `40` | `damage` |
| **Hız, zombi: 0.23** | 0.05 ile 1 arası | `0.28` | `speed` |
| **Boyut, 1 — normal** | 0.3 ile 8 arası | `2` | `size` |
| **Parlar** | açık ya da kapalı | `true` | `glow` |
| **Dakika** | 1 ile 10000 arası | `12` | `minutes` |
| **Herkese para, hasara göre**<br>Ortak havuz. Hasarın yarısı — paranın yarısı. Sıra ödülleri ayrıca verilir | sayı | `40000` | `money` |
| **Para birimi** | listeden para birimi seçin | `""` | `currency` |
| **Yetenekler** | açın, tık her birini açıp kapatır: `lightning` — Yıldırım; `shockwave` — Geri savurur; `pull` — Kendine çeker; `fire` — Ateşe verir; `poison` — Zehir; `minions` — Yardımcı çağırır; `rage` — Sonda öfke; `leap` — Zıplayıp yere vurur; `dash` — Oyuncuya atılır; `freeze` — Dondurur, 3 sn; `blind` — Kör eder, 4 sn; `heal` — Kendini %5 iyileştirir; `shield` — Kalkan, 4 sn; `fireballs` — Ateş topları; `blink` — Arkanda belirir | `[lightning, shockwave, fireballs, blink, shield, heal, minions, rage]` | `abilities` |
| **Yetenek aralığı, saniye**<br>Sayı küçüldükçe numaralar sıklaşır | 3 ile 600 arası | `8` | `ability-seconds` |
| **Yardımcılar: hangi yaratık** | tık — listeden seçin: `ZOMBIE` — Zombi; `HUSK` — Kuru zombi; `SKELETON` — İskelet; `STRAY` — Buzul iskeleti; `WITHER_SKELETON` — Wither iskeleti; `PIGLIN_BRUTE` — Piglin yabanisi; `VINDICATOR` — Savunucu; `IRON_GOLEM` — Demir golem; `RAVAGER` — Yağmacı canavar; `BLAZE` — Alaz; `SPIDER` — Örümcek; `ZOGLIN`; `WARDEN` — Muhafız | `SKELETON` | `minions.mob` |
| **Yardımcılar: kaç tane** | 0 ile 20 arası | `3` | `minions.count` |
| **Elinde ne var**<br>Yalnızca görünüm, hasar değişmez | tık — listeden seçin: `AIR`, `IRON_SWORD`, `IRON_AXE`, `MACE`… | `AIR` | `weapon` |
| **İlk üç ödülü**<br>[GUIDE](GUIDE.tr.md#boss-prizes) | açın | — | `prizes` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Hangi arenalarda**<br>Boss yalnızca PvP arenalarında çıkar, hangi haritada olursa olsun. Hiçbiri seçilmedi — hiçbir yerde | Tıkla: haritaları seç | `[all]` | `arenas` |
| **Birden çok arena varsa** | tık — listeden seçin: `all` — Hepsinde aynı anda; `random` — Rastgele birinde | `all` | `start-on` |
| **Takvime göre**<br>Kapalı — yalnızca "Şimdi başlat" | açık ya da kapalı | `true` | `schedule` |
| **Kaç dakikada bir** | 1 ile 100000 arası | `240` | `every-minutes` |
| **Artı rastgele, dakika**<br>90’da bir ve artı 30 — sonraki 90–120 dakika içinde | 0 ile 100000 arası | `60` | `spread-minutes` |
| **Çevrimiçi oyuncu, en az**<br>0 — sunucu boşken bile | 0 ile 1000 arası | `0` | `min-players` |
| **Günler**<br>Hiçbiri seçilmedi — her gün | açın, tık her birini açıp kapatır: `MON` — pazartesi; `TUE` — salı; `WED` — çarşamba; `THU` — perşembe; `FRI` — cuma; `SAT` — cumartesi; `SUN` — pazar | `[]` | `days` |
| **Başlangıç**<br>Sunucu saati: 18:00 | sohbete yazın | `00:00` | `from` |
| **Bitiş**<br>Sunucu saati: 22:00 | sohbete yazın | `23:59` | `to` |
| **Bu sırada oyuncular vuruşmaz** | açık ya da kapalı | `false` | `no-pvp` |
| **Üstte çubuk**<br>Ekranın üstünde can ya da puan | açık ya da kapalı | `true` | `boss-bar` |
| **Çubuk rengi** | tık — listeden seçin: `PINK` — Pembe; `BLUE` — Mavi; `RED` — Kırmızı; `GREEN` — Yeşil; `YELLOW` — Sarı; `PURPLE` — Mor; `WHITE` — Beyaz | `PURPLE` | `bar-color` |
| **Ödül için en az hasar, %**<br>Daha az hasar veren ne pay ne ödül alır | 0 ile 100 arası | `1` | `min-damage-percent` |

<a id="contest-prizes"></a>
## Yarışmalar / Boss → İlk üç ödülü

Dosya: `plugins/IBEconomy/events/contests.yml` → `prizes`

Boss için aynı düğmeler, dosya `plugins/IBEconomy/events/boss.yml` → `list.<id>.prizes`. [Nasıl çalışır, örnekler](GUIDE.tr.md#boss-prizes), [komut sözcükleri](GUIDE.tr.md#command-words).

Dosyadaki kayıtta, örneğin `1`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ödül: para** | sayı | `5000` | `money` |
| **Para birimi** | listeden para birimi seçin | `""` | `currency` |
| **Ödül: eşyalar** | açın ve envanterinizdeki eşyalara tıklayın; Shift + tık — adet (ve şans) | `[]` | `items` |
| **Komutlar**<br>Konsol çalıştırır, %player% oyuncudur: ibcase givekey %player% common 1 | Tıkla — satır satır | `[]` | `commands` |
| **Ödülün adı**<br>Ödül komutsa: {key:rare} | sohbete yazın | — | `text` |

<a id="deathchest"></a>
## Ölüm sandığı

Dosya: `plugins/IBEconomy/events/death-chest.yml` → `list`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `death`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:dcn-death}` | `name` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Sandık bloğu** | alttaki envanterinizde bir eşyaya tıklayın | `CHEST` | `block` |
| **Ne sıklıkla çıkar**<br>Diğerlerinden fazla — daha sık | 0 ile 10000 arası | `10` | `weight` |
| **Farklı eşya, en az** | 1 ile 27 arası | `6` | `min-items` |
| **En çok eşya** | 1 ile 27 arası | `10` | `max-items` |
| **İçinde ne var**<br>Her birinin kendi şansı var | açın ve envanterinizdeki eşyalara tıklayın; Shift + tık — adet (ve şans) | … | `items` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Hangi arenalarda**<br>Sandık yalnızca PvP arenalarında çıkar. Hiçbiri seçilmedi — hiçbir yerde | Tıkla: haritaları seç | `[all]` | `arenas` |
| **Birden çok arena varsa** | tık — listeden seçin: `all` — Hepsinde aynı anda; `random` — Rastgele birinde | `random` | `start-on` |
| **Takvime göre**<br>Kapalı — yalnızca "Şimdi başlat" | açık ya da kapalı | `true` | `schedule` |
| **Kaç dakikada bir** | 1 ile 100000 arası | `180` | `every-minutes` |
| **Artı rastgele, dakika**<br>90’da bir ve artı 30 — sonraki 90–120 dakika içinde | 0 ile 100000 arası | `30` | `spread-minutes` |
| **Çevrimiçi oyuncu, en az**<br>0 — sunucu boşken bile | 0 ile 1000 arası | `2` | `min-players` |
| **Günler**<br>Hiçbiri seçilmedi — her gün | açın, tık her birini açıp kapatır: `MON` — pazartesi; `TUE` — salı; `WED` — çarşamba; `THU` — perşembe; `FRI` — cuma; `SAT` — cumartesi; `SUN` — pazar | `[]` | `days` |
| **Başlangıç**<br>Sunucu saati: 18:00 | sohbete yazın | `00:00` | `from` |
| **Bitiş**<br>Sunucu saati: 22:00 | sohbete yazın | `23:59` | `to` |
| **Açılma süresi, saniye**<br>O zamana kadar açılmaz, geri sayım üstünde görünür | 0 ile 100000 arası | `120` | `open-after-seconds` |
| **Kalış, dakika** | 1 ile 10000 arası | `5` | `stay-minutes` |
| **Üstünde ışın** | açık ya da kapalı | `true` | `beam` |

<a id="courier"></a>
## Kurye

Dosya: `plugins/IBEconomy/events/courier.yml`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Nerede çalışır**<br>Harita yoksa çalışmaz | Tıkla: haritaları seç | `[]` | `maps` |
| **Hangi dünyada (isteğe bağlı)**<br>Alıcının belirdiği yer. Hiçbiri — eklenti kendisi seçer | Tıkla: haritaları seç | `[]` | `worlds` |
| **Para birimi** | listeden para birimi seçin | `""` | `currency` |
| **Temel ücret** | sayı | `100` | `pay.base` |
| **Her 100 blok için ek** | sayı | `200` | `pay.per-100-blocks` |
| **En çok, 0 — sınırsız** | sayı | `5000` | `pay.max` |
| **En yakın, blok**<br>Paketi alan oyuncudan | 1 ile 1000000 arası | `150` | `min-distance` |
| **En uzak, blok** | 1 ile 1000000 arası | `600` | `max-distance` |
| **Temel süre, saniye** | 0 ile 100000 arası | `60` | `time.base-seconds` |
| **Her 100 blok için ek saniye** | 0 ile 100000 arası | `30` | `time.seconds-per-100-blocks` |
| **Günlük paket, 0 — sınırsız** | 0 ile 100000 arası | `5` | `per-day` |
| **Işınlanınca kaybolur** | açık ya da kapalı | `true` | `lose-on-teleport` |
| **Ölünce kaybolur** | açık ya da kapalı | `true` | `lose-on-death` |
| **Ekranın üstünde pusula**<br>Haritadaki oyunculara yerin yönü ve uzaklığı | açık ya da kapalı | `true` | `compass` |
| **Çubuk rengi** | tık — listeden seçin: `PINK` — Pembe; `BLUE` — Mavi; `RED` — Kırmızı; `GREEN` — Yeşil; `YELLOW` — Sarı; `PURPLE` — Mor; `WHITE` — Beyaz | `GREEN` | `bar-color` |
| **Yöneticilere ışınlanma düğmesi**<br>Yöneticiler sohbette ışınlanma düğmesini görür, oyuncular görmez | açık ya da kapalı | `true` | `admin-teleport` |

<a id="pass"></a>
## Sezon bileti

Dosya: `plugins/IBEconomy/game/pass.yml` → `pass.levels`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `1`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Herkese: para** | sayı | `200` | `free.money` |
| **Herkese: para birimi** | listeden para birimi seçin | — | `free.currency` |
| **Herkese: eşyalar** | açın ve envanterinizdeki eşyalara tıklayın; Shift + tık — adet (ve şans) | — | `free.items` |
| **Herkese: komutlar** | Tıkla — satır satır | — | `free.commands` |
| **Herkese: menüdeki yazı** | sohbete yazın | — | `free.text` |
| **Premium: para** | sayı | `10` | `premium.money` |
| **Premium: para birimi** | listeden para birimi seçin | `rubies` | `premium.currency` |
| **Premium: eşyalar** | açın ve envanterinizdeki eşyalara tıklayın; Shift + tık — adet (ve şans) | — | `premium.items` |
| **Premium: komutlar** | Tıkla — satır satır | — | `premium.commands` |
| **Premium: menüdeki yazı** | sohbete yazın | — | `premium.text` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Tek mi, harita başına mı** | tık — listeden seçin: `per-map` — her haritanın kendi; `server` — sunucu için tek | `per-map` | `mode` |
| **Haritalar**<br>world-groups grupları ya da dünyalar. Boş — her haritada | Tıkla: haritaları seç | `[]` | `maps` |
| **Bu haritalarda yok** | Tıkla: haritaları seç | `[hub]` | `disabled-maps` |
| **Yeni sezon** | tık — listeden seçin: `monthly` — her ay; `weekly` — her hafta; `never` — asla | `monthly` | `reset` |
| **Seviye başına XP** | 1 ile 1000000 arası | `100` | `xp-per-level` |
| **Premium izni**<br>Olan premium ödülleri alır: group.vip | sohbete yazın | `group.vip` | `premium-permission` |
| **Premium'un adı** | sohbete yazın | `VIP` | `premium-name` |

<a id="events"></a>
## Ekonomi etkinlikleri

Dosya: `plugins/IBEconomy/economy/economy-events.yml` → `economy-events.list`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `double-weekend`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:ev-name-weekend}` | `name` |
| **Çalışıyor** | açık ya da kapalı | `false` | `enabled` |
| **Günler**<br>Hiçbiri seçilmedi — her gün | açın, tık her birini açıp kapatır: `MON` — pazartesi; `TUE` — salı; `WED` — çarşamba; `THU` — perşembe; `FRI` — cuma; `SAT` — cumartesi; `SUN` — pazar | `[SAT, SUN]` | `days` |
| **Başlangıç**<br>Sunucu saati: 18:00 | sohbete yazın | `00:00` | `from` |
| **Bitiş**<br>Sunucu saati: 22:00 | sohbete yazın | `23:59` | `to` |
| **Mob ve cevher parası ×** | sayı | `2` | `earnings-multiplier` |
| **Satış fiyatları ×** | sayı | — | `sell-multiplier` |
| **Görev için bilet XP'si ×** | sayı | `2` | `quest-xp-multiplier` |
| **Bağış mağazası indirimi, %** | 0 ile 100 arası | — | `shop-discount` |
| **Kumarhane payı eksi, %** | 0 ile 100 arası | — | `casino-edge-minus` |
| **Haritalar**<br>world-groups grupları ya da dünyalar. Boş — her haritada | Tıkla: haritaları seç | `[]` | `maps` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Sohbette duyur** | açık ya da kapalı | `true` | `announce` |

<a id="achievements"></a>
## Başarımlar

Dosya: `plugins/IBEconomy/game/achievements.yml` → `achievements`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

Dosyadaki kayıtta, örneğin `first-money`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:ach-first-money}` | `name` |
| **Simge** | alttaki envanterinizde bir eşyaya tıklayın | `GOLD_NUGGET` | `icon` |
| **Ne yapılacak** | tık — listeden seçin: `earn-money` — Para kazan; `sell-items` — Eşya sat; `sell-money` — Satarak kazan; `mine` — Cevher kaz; `kill` — Yaratık öldür; `quest` — Görev bitir; `case-open` — Kasa aç; `auction-sell` — Müzayedede sat; `auction-buy` — Müzayededen al; `daily-streak` — Art arda /daily günü; `collection` — Koleksiyon tamamla; `contract` — Sözleşmelere katıl; `arena-kill` — PvP arenasında oyuncu yen; `duel-win` — Düello kazan; `airdrop` — Hava yardımı boşalt; `contest` — Yarışmada dereceye gir; … | `earn-money` | `type` |
| **Kaç tane**<br>Adda {target} bu sayıdır | sayı | `1000` | `target` |
| **Yalnızca bu**<br>Blok, yaratık ya da kasa: DIAMOND, ZOMBIE, common. Boş — hepsi sayılır | sohbete yazın | — | `filter` |
| **Unvan**<br>Oyuncu menüden takar. %ibeco_title% gösterir. Boş — yok | sohbete yazın | — | `title` |
| **Haritalar**<br>world-groups grupları ya da dünyalar. Boş — her haritada | Tıkla: haritaları seç | — | `maps` |
| **Ödül: para** | sayı | `100` | `reward.money` |
| **Para birimi** | listeden para birimi seçin | — | `reward.currency` |
| **Ödül: eşyalar** | açın ve envanterinizdeki eşyalara tıklayın; Shift + tık — adet (ve şans) | — | `reward.items` |
| **Komutlar**<br>Konsol çalıştırır, %player% oyuncudur: ibcase givekey %player% common 1 | Tıkla — satır satır | — | `reward.commands` |
| **Ödülün adı**<br>Ödül komutsa: {key:rare} | sohbete yazın | — | `reward.text` |

<a id="stickers"></a>
## Çıkartmalar

Dosya: `plugins/IBEconomy/game/stickers.yml` → `packs`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `heroes`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:stp-heroes}` | `name` |
| **Renk** | 16 renkten biri ya da kendi renginiz | `&b` | `color` |
| **Simge** | alttaki envanterinizde bir eşyaya tıklayın | `SHIELD` | `icon` |
| **Fiyat** | sayı | `80` | `price` |
| **Para birimi** | listeden para birimi seçin | `rubies` | `currency` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Bu haritalarda yok** | Tıkla: haritaları seç | `[]` | `disabled-maps` |
| **Addan sonra görünüm**<br>%sticker% — çıkartma | sohbete yazın | ` %sticker%` | `format` |
| **Renk: sıradan** | 16 renkten biri ya da kendi renginiz | `&7` | `rarities.common` |
| **Renk: sıra dışı** | 16 renkten biri ya da kendi renginiz | `&b` | `rarities.uncommon` |
| **Renk: nadir** | 16 renkten biri ya da kendi renginiz | `&a` | `rarities.rare` |
| **Renk: epik** | 16 renkten biri ya da kendi renginiz | `&e` | `rarities.epic` |
| **Renk: efsanevi** | 16 renkten biri ya da kendi renginiz | `&6` | `rarities.legendary` |

<a id="sticker"></a>
## Çıkartmalar → bir paket → kendi çıkartmaların

Dosya: `plugins/IBEconomy/game/stickers.yml` → `packs.heroes.own`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | — | `name` |
| **Renk** | 16 renkten biri ya da kendi renginiz | — | `color` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |

<a id="boosters"></a>
## Güçlendiriciler

Dosya: `plugins/IBEconomy/game/boosters.yml` → `boosters.list`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `x1_5`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:booster-name-x1_5}` | `name` |
| **Simge** | alttaki envanterinizde bir eşyaya tıklayın | `LIME_DYE` | `icon` |
| **Para ×** | 1 ile 100 arası | `1.5` | `multiplier` |
| **Dakika** | 1 ile 100000 arası | `30` | `minutes` |
| **Fiyat** | sayı | `5000` | `price` |
| **Para birimi** | listeden para birimi seçin | `""` | `currency` |
| **Tüm harita için** | açık ya da kapalı | `false` | `global` |
| **İzin**<br>Yalnızca izni olan görür. Başında ! varsa olmayan görür. Boş — herkes | sohbete yazın | — | `permission` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Neyi artırır** | açın, tık her birini açıp kapatır: `earnings` — moblar ve cevher; `sell` — /sell; `jobs` — meslekler | `[earnings, sell, jobs]` | `applies-to` |
| **Kendi ve ortak birleşir** | açık ya da kapalı | `true` | `stack` |
| **Para hazineye** | açık ya da kapalı | `true` | `to-treasury` |

<a id="promo"></a>
## Promosyon kodları

Dosya: `plugins/IBEconomy/config.yml` → `promo-codes.codes`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ödül: para** | sayı | — | `amount` |
| **Para birimi** | listeden para birimi seçin | — | `currency` |
| **Ödül: eşyalar** | açın ve envanterinizdeki eşyalara tıklayın; Shift + tık — adet (ve şans) | — | `items` |
| **Komutlar**<br>Konsol çalıştırır, %player% oyuncudur: ibcase givekey %player% common 1 | Tıkla — satır satır | — | `commands` |
| **Toplam kullanım**<br>0 — sınırsız | sayı | — | `uses` |
| **Oyuncu başına, 0 — sınırsız** | 1 ile 1000 arası | — | `per-player` |
| **Hangi güne kadar**<br>Örneğin 2027-01-31. Boş — her zaman | sohbete yazın | — | `expires` |
| **İzin**<br>Yalnızca izni olan görür. Başında ! varsa olmayan görür. Boş — herkes | sohbete yazın | — | `permission` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |

<a id="announce"></a>
## Ücretli duyurular

Dosya: `plugins/IBEconomy/shops/announce.yml`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Haritalar**<br>world-groups grupları ya da dünyalar. Boş — her haritada | Tıkla: haritaları seç | `[]` | `maps` |
| **Bu haritalarda yok** | Tıkla: haritaları seç | `[hub, lobby, spawn]` | `disabled-maps` |
| **Fiyat** | sayı | `1500` | `price` |
| **Para birimi** | listeden para birimi seçin | `""` | `currency` |
| **Bir oyuncu her, dk** | sayı | `10` | `cooldown-minutes` |
| **İkisi arasında, sn** | sayı | `60` | `pause-seconds` |
| **Harf, en az** | sayı | `5` | `min-length` |
| **Harf, en çok** | sayı | `120` | `max-length` |
| **Bağlantılar serbest** | açık ya da kapalı | `false` | `links` |
| **Ses** | sohbete yazın | `BLOCK_NOTE_BLOCK_PLING` | `sound` |
| **Görünüm**<br>%player% — kim, %text% — metin | Tıkla — satır satır | … | `format` |

<a id="smith"></a>
## Demirci

Dosya: `plugins/IBEconomy/shops/smith.yml`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Haritalar**<br>world-groups grupları ya da dünyalar. Boş — her haritada | Tıkla: haritaları seç | `[]` | `maps` |
| **Bu haritalarda yok** | Tıkla: haritaları seç | `[hub, lobby, spawn]` | `disabled-maps` |
| **Para birimi** | listeden para birimi seçin | `""` | `currency` |
| **Onarım** | açık ya da kapalı | `true` | `repair.enabled` |
| **Onarım fiyatları**<br>Malzemeye göre tam onarım: IRON, DIAMOND, ELYTRA | açın: her ayrıcalık için bir değer | … | `repair.prices` |
| **Büyü seviyesi başına artış, %** | sayı | `5` | `repair.percent-per-enchant-level` |
| **En az** | sayı | `10` | `repair.min-price` |
| **Büyüleme** | açık ya da kapalı | `true` | `enchant.enabled` |
| **Büyü fiyatları**<br>1. seviyenin fiyatı; 2. iki katı. 0 — satılmaz | açın: her ayrıcalık için bir değer | … | `enchant.prices` |
| **En yüksek seviyeler**<br>sharpness 7 — oyundan yüksek. Yoksa — Minecraft'taki gibi | açın: her ayrıcalık için bir değer | `[]` | `enchant.max-level` |
| **Satılmaz** | Tıkla — satır satır | `[binding_curse, vanishing_curse]` | `enchant.disabled` |

<a id="drinks"></a>
## İçecekler → İçecekler

Dosya: `plugins/IBEconomy/shops/drinks.yml` → `sections.drinks.items`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `lemonade`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:dr-lemonade}` | `name` |
| **Renk** | 16 renkten biri ya da kendi renginiz | `&e` | `color` |
| **Simge** | alttaki envanterinizde bir eşyaya tıklayın | `POTION` | `icon` |
| **Fiyat** | sayı | `150` | `price` |
| **Para birimi** | listeden para birimi seçin | — | `currency` |
| **Bekleme, sn** | sayı | `30` | `cooldown-seconds` |
| **Etkiler** | açın: etkileri, seviyeleri ve saniyeleri seçin | `[speed;1;480]` | `effects` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Haritalar**<br>world-groups grupları ya da dünyalar. Boş — her haritada | Tıkla: haritaları seç | `[]` | `maps` |
| **Bu haritalarda yok** | Tıkla: haritaları seç | `[hub, lobby, spawn]` | `disabled-maps` |
| **Bu bölüm açık** | açık ya da kapalı | `true` | `sections.drinks.enabled` |

<a id="vapes"></a>
## İçecekler → Vape'ler

Dosya: `plugins/IBEconomy/shops/drinks.yml` → `sections.vapes.items`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `mint`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:dr-vape-mint}` | `name` |
| **Renk** | 16 renkten biri ya da kendi renginiz | `&b` | `color` |
| **Simge** | alttaki envanterinizde bir eşyaya tıklayın | `BREEZE_ROD` | `icon` |
| **Fiyat** | sayı | `300` | `price` |
| **Birindeki nefes** | 1 ile 10000 arası | `20` | `puffs` |
| **Para birimi** | listeden para birimi seçin | — | `currency` |
| **Bekleme, sn** | sayı | `60` | `cooldown-seconds` |
| **Etkiler** | açın: etkileri, seviyeleri ve saniyeleri seçin | `[speed;1;300, slow_falling;1;30]` | `effects` |
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Haritalar**<br>world-groups grupları ya da dünyalar. Boş — her haritada | Tıkla: haritaları seç | `[]` | `maps` |
| **Bu haritalarda yok** | Tıkla: haritaları seç | `[hub, lobby, spawn]` | `disabled-maps` |
| **Vape satılıyor**<br>Açık — Survival /shop içinde "Vape" kategorisi çıkar. Çocukların olduğu sunucularda açmayın | açık ya da kapalı | `false` | `sections.vapes.enabled` |
| **/drinks menüsünde de** | açık ya da kapalı | `false` | `sections.vapes.in-drinks` |

<a id="storage"></a>
## Kişisel depo

Dosya: `plugins/IBEconomy/shops/storage.yml` → `pages`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Fiyat** | sayı | — | `price` |
| **Para birimi** | listeden para birimi seçin | — | `currency` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Haritalar**<br>world-groups grupları ya da dünyalar. Boş — her haritada | Tıkla: haritaları seç | `[]` | `maps` |
| **Bu haritalarda yok** | Tıkla: haritaları seç | `[hub, lobby, spawn, anarchy]` | `disabled-maps` |
| **Konulamaz**<br>SPAWNER, *SHULKER_BOX (* — herhangi harf) | Tıkla — satır satır | `[]` | `blocked` |
| **Rütbelere hediye sayfalar** | açın: her ayrıcalık için bir değer | … | `gift-pages` |
| **Harita sıfırlanınca boşalt** | açık ya da kapalı | `false` | `clear-on-wipe` |

<a id="casino"></a>
## Kumarhane

Dosya: `plugins/IBEconomy/game/casino.yml` → `casino`

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `enabled`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Para birimi** | listeden para birimi seçin | — | `currency` |
| **En düşük bahis** | sayı | — | `min` |
| **En yüksek bahis** | sayı | — | `max` |
| **Paradan komisyon, %**<br>Hazineye gider. 0 — yok | 0 ile 100 arası | — | `fee-percent` |
| **Kumarhane payı, %** | 0 ile 100 arası | — | `house-edge` |
| **Günlük oyun**<br>0 — sınırsız | sayı | — | `daily-plays` |
| **Aynı anda açık bahis** | sayı | — | `max-open` |
| **Bahis bekler, dk** | sayı | — | `expire-minutes` |
| **Meydan okuma bekler, sn** | sayı | — | `expire-seconds` |
| **Tur, sn** | sayı | — | `duration-seconds` |
| **İkinci oyuncuyu bekle, dk** | sayı | — | `wait-minutes` |
| **En çok oyuncu** | sayı | — | `max-players` |
| **Seçim süresi, sn** | sayı | — | `pick-seconds` |
| **Bahis süresi, sn** | sayı | — | `betting-seconds` |
| **Turlar arası, sn** | sayı | — | `round-seconds` |
| **Artış hızı** | sayı | — | `speed` |
| **En yüksek çarpan** | sayı | — | `max-multiplier` |
| **Kırmızı öder ×** | sayı | — | `payout-red` |
| **Siyah öder ×** | sayı | — | `payout-black` |
| **Yeşil öder ×** | sayı | — | `payout-green` |
| **Başta mayın** | 1 ile 24 arası | — | `default-mines` |
| **Şu bahisten duyur** | sayı | — | `broadcast-bet` |
| **Bahis düğmeleri** | Tıkla — satır satır | — | `quick-bets` |
| **Komutla da oyna** | açık ya da kapalı | — | `play-by-command` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Günlük kayıp sınırı**<br>0 — sınırsız | sayı | `0` | `daily-loss-limit` |
| **Şu kazançtan duyur** | sayı | `10000` | `broadcast-win` |
| **Yan hesaplar birbirine karşı oynayamaz** | açık ya da kapalı | `true` | `block-alts` |
| **Yakutla bahis olur** | açık ya da kapalı | `false` | `allow-extra-currencies` |
| **Bu haritalarda yok** | Tıkla: haritaları seç | `[hub]` | `disabled-maps` |

<a id="slots"></a>
## Kumarhane → Slot makineleri: semboller

Dosya: `plugins/IBEconomy/game/casino.yml` → `casino.slots.symbols`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Eşya** | alttaki envanterinizde bir eşyaya tıklayın | — | `item` |
| **Ne sıklıkla (ağırlık)**<br>Diğerlerinden fazla — daha sık çıkar | sayı | — | `weight` |
| **Üç aynı: bahis ×** | sayı | — | `pay3` |
| **İki aynı: bahis ×** | sayı | — | `pay2` |

<a id="clan-common"></a>
## Klanlar → Temel ayarlar

Dosya: `plugins/IBEconomy/clans/clans.yml`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Klan fiyatı** | sayı | `10000` | `create.price` |
| **Ad: en az** | 1 ile 32 arası | `3` | `create.name-min` |
| **Ad: en çok** | 1 ile 32 arası | `16` | `create.name-max` |
| **Etiket: en az** | 1 ile 16 arası | `2` | `create.tag-min` |
| **Etiket: en çok** | 1 ile 16 arası | `5` | `create.tag-max` |
| **Yasak kelimeler** | Tıkla — satır satır | … | `create.banned-words` |
| **Sohbette duyur** | açık ya da kapalı | `true` | `create.announce` |
| **Bu haritalarda yok** | Tıkla: haritaları seç | `[hub]` | `disabled-maps` |
| **Çıkınca bekle, sa** | sayı | `24` | `rejoin-hours` |
| **Çaylak, gün** | sayı | `3` | `novice-days` |
| **Davet geçerli, sa** | sayı | `48` | `invite-hours` |
| **Üyeler birbirine vuramaz** | açık ya da kapalı | `true` | `friendly-fire.protect` |
| **Lider değiştirebilir** | açık ya da kapalı | `true` | `friendly-fire.allow-toggle` |
| **Klan sohbeti** | açık ya da kapalı | `true` | `chat.enabled` |
| **Klan sohbeti görünümü** | sohbete yazın | `&8[%tag%&8] &7%role% &f%player%&8: &a%message%` | `chat.format` |
| **Klan evi** | açık ya da kapalı | `true` | `home.enabled` |
| **Yerinde dur, sn** | sayı | `5` | `home.warmup-seconds` |
| **Bekleme, sn** | sayı | `60` | `home.cooldown-seconds` |
| **Yeni lider, gün sonra** | sayı | `30` | `inactive.leader-days` |
| **Dağıt, gün sonra**<br>0 — asla | sayı | `0` | `inactive.disband-days` |
| **En çok müttefik** | sayı | `3` | `alliances.max` |

<a id="clan-money"></a>
## Klanlar → Para ve sıfırlama

Dosya: `plugins/IBEconomy/clans/clans.yml`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Klan hazinesi** | açık ya da kapalı | `true` | `bank.enabled` |
| **Aidatlar** | açık ya da kapalı | `true` | `bank.fee.enabled` |
| **Aidat her, gün** | sayı | `7` | `bank.fee.every-days` |
| **En yüksek aidat** | sayı | `100000` | `bank.fee.max` |
| **Kazançtan yüzde** | açık ya da kapalı | `true` | `bank.percent.enabled` |
| **En yüksek yüzde** | 0 ile 100 arası | `10` | `bank.percent.max` |
| **Klan deposu** | açık ya da kapalı | `true` | `vault.enabled` |
| **Konulamaz**<br>SPAWNER, *SHULKER_BOX (* — herhangi harf) | Tıkla — satır satır | `[]` | `vault.blocked` |
| **Maaş her, gün** | sayı | `7` | `salaries.every-days` |
| **En yüksek maaş** | sayı | `50000` | `salaries.max` |
| **Klan yakutları** | açık ya da kapalı | `true` | `rubies.enabled` |
| **Klanı yeniden adlandır, yakut** | sayı | `100` | `rubies.rename-price` |
| **Kendi simgesi, yakut** | sayı | `50` | `rubies.icon-price` |
| **İkinci ev, yakut** | sayı | `150` | `rubies.second-home-price` |
| **Sıfırlama: hazine kalır, %** | 0 ile 100 arası | `0` | `wipe.keep-bank-percent` |
| **Sıfırlama: depoyu boşalt** | açık ya da kapalı | `true` | `wipe.clear-vault` |
| **Sıfırlama: evleri sil** | açık ya da kapalı | `true` | `wipe.clear-homes` |

<a id="clan-roles"></a>
## Klanlar → Roller

Dosya: `plugins/IBEconomy/clans/clans.yml` → `roles`

Dosyadaki kayıtta, örneğin `deputy`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Neye izin var** | açın, tık her birini açıp kapatır: `vault` — depo; `invite` — davet et; `kick` — at; `withdraw` — hazineden al; `sethome` — ev belirle; `settings` — ayarlar; `roles` — rol ver; `upgrade` — yükseltme al | … | `perms` |
| **Günlük hazineden** | sayı | `50000` | `withdraw-per-day` |

<a id="clan-levels"></a>
## Klanlar → Seviyeler

Dosya: `plugins/IBEconomy/clans/clans.yml` → `levels`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Gereken deneyim** | sayı | — | `xp` |
| **Üye** | sayı | — | `members` |
| **Depo gözü** | 0 ile 54 arası | — | `vault` |
| **Hazine sınırı** | sayı | — | `bank` |
| **Ev sayısı** | sayı | — | `homes` |

<a id="clan-xp"></a>
## Klanlar → Deneyim

Dosya: `plugins/IBEconomy/clans/clans.yml` → `xp.sources`

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `sell-money`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Her** | sayı | `1000` | `each` |
| **Klana deneyim verir** | sayı | `1` | `xp` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Oyuncu başına günlük en çok** | sayı | `100` | `daily-limit-per-player` |
| **Aynı IP'yi say**<br>Kapalı — kendi ikinci hesabını öldürmek bir şey kazandırmaz | açık ya da kapalı | `false` | `count-same-ip` |

<a id="clan-tasks"></a>
## Klanlar → Görevler

Dosya: `plugins/IBEconomy/clans/clans.yml` → `tasks.list`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ne yapılacak** | tık — listeden seçin: `sell-money` — Satarak kazan; `kill` — Yaratık öldür; `mine` — Cevher kaz; `quest` — Görev bitir; `online` — Çevrimiçi dakika; `player-kill` — Oyuncu öldür; `auction-sell` — Müzayedede sat; `daily` — Günlük ödülü al | — | `type` |
| **Miktar** | sayı | — | `amount` |
| **Ödül: para** | sayı | — | `money` |
| **Klana deneyim verir** | sayı | — | `xp` |
| **Haritalar**<br>world-groups grupları ya da dünyalar. Boş — her haritada | Tıkla: haritaları seç | — | `maps` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Haftalık görev** | sayı | `3` | `per-week` |

<a id="clan-boosters"></a>
## Klanlar → Klan güçlendiricileri

Dosya: `plugins/IBEconomy/clans/clans.yml` → `boosters.list`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `small`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Simge** | alttaki envanterinizde bir eşyaya tıklayın | `GLASS_BOTTLE` | `icon` |
| **Para ×** | 1 ile 100 arası | `1.25` | `multiplier` |
| **Dakika** | 1 ile 100000 arası | `60` | `minutes` |
| **Fiyat** | sayı | `20000` | `price` |
| **Para birimi** | listeden para birimi seçin | `""` | `currency` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **En çok saat** | sayı | `24` | `max-hours` |

<a id="clan-styles"></a>
## Klanlar → Etiket stilleri

Dosya: `plugins/IBEconomy/clans/clans.yml` → `tag-styles`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

Dosyadaki kayıtta, örneğin `plain`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Ad** | sohbete yazın | `{t:cl-style-plain}` | `name` |
| **Etiket görünümü**<br>%tag% — etiket | sohbete yazın | `&8[&f%tag%&8]` | `format` |
| **Fiyat** | sayı | `0` | `price` |

<a id="clan-base"></a>
## Klanlar → Üs ve kalkan

Dosya: `plugins/IBEconomy/clans/clans.yml` → `base`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Üs bloğu** | alttaki envanterinizde bir eşyaya tıklayın | `LODESTONE` | `block` |
| **Baskın haritaları** | Tıkla: haritaları seç | `[anarchy]` | `raid-maps` |
| **Yabancı giremez** | açık ya da kapalı | `false` | `closed-on-raid-maps` |
| **Üste PvP** | açık ya da kapalı | `true` | `pvp-on-raid-maps` |
| **Borç süresi, gün** | sayı | `7` | `grace-days` |
| **Yıkımdan sonra bekle, sa** | sayı | `24` | `destroyed-hours` |
| **Patlama menzili, blok** | sayı | `4.0` | `damage-radius` |
| **Kimse yokken hasar ×** | 0 ile 1 arası | `0.5` | `offline-damage` |
| **Baskın süresi, sn** | sayı | `120` | `raid-seconds` |
| **Onarım fiyatı** | sayı | `10000` | `repair-price` |
| **Kalkan nasıl çalışır** | tık — listeden seçin: `parts` — parça parça; `strict` — katı | `parts` | `shield.mode` |
| **Saat fiyatı** | sayı | `5000` | `shield.price-per-hour` |
| **En çok saat** | sayı | `12` | `shield.max-hours` |
| **Stok dönüşü, sa** | sayı | `24` | `shield.refill-hours` |
| **Kalkan sonrası ara, sa** | sayı | `24` | `shield.cooldown-hours` |
| **En kısa ara, sa** | sayı | `3` | `shield.min-pause-hours` |
| **Kalkan girişi kapatır** | açık ya da kapalı | `true` | `shield.closes-entry` |
| **Hareketli yazı, yakut** | sayı | `150` | `animated-label-price` |

<a id="clan-base-levels"></a>
## Klanlar → Üs seviyeleri

Dosya: `plugins/IBEconomy/clans/clans.yml` → `base.levels`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Boyut, blok genişlik** | 3 ile 501 arası | — | `size` |
| **Dayanıklılık** | sayı | — | `hp` |
| **Fiyat** | sayı | — | `price` |
| **Haftalık bakım** | sayı | — | `upkeep` |

<a id="clan-wars"></a>
## Klanlar → Savaşlar, noktalar, şöhret

Dosya: `plugins/IBEconomy/clans/clans.yml`

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Savaş haritaları** | Tıkla — satır satır | `[anarchy]` | `wars.maps` |
| **En düşük bahis** | sayı | `10000` | `wars.min-stake` |
| **En yüksek bahis** | sayı | `1000000` | `wars.max-stake` |
| **Hazineye, %** | 0 ile 100 arası | `5` | `wars.tax-percent` |
| **Hazırlık, sa** | sayı | `24` | `wars.prepare-hours` |
| **Savaş süresi, sa** | sayı | `72` | `wars.fight-hours` |
| **Kazanmak için öldürme** | sayı | `50` | `wars.points-to-win` |
| **Aynı kurban her, dk** | sayı | `10` | `wars.same-victim-minutes` |
| **Yeni savaş, sa sonra** | sayı | `72` | `wars.again-hours` |
| **Ele geçirme haritaları** | Tıkla — satır satır | `[anarchy]` | `points.maps` |
| **Ele geçirme süresi, sn** | sayı | `300` | `points.capture-seconds` |
| **Saatlik gelir** | sayı | `1000` | `points.income-per-hour` |
| **Klan başına nokta** | sayı | `1` | `points.per-clan` |
| **Yarıçap, blok** | sayı | `6` | `points.radius` |
| **Şöhret salonu** | açık ya da kapalı | `true` | `fame.enabled` |
| **Sıraya göre ödüller** | açın: her sıra için para | `[50000, 25000, 10000]` | `fame.prizes` |

<a id="clan-kits"></a>
## Klanlar → Klan setleri

Dosya: `plugins/IBEconomy/clans/clans.yml` → `kit.levels`

Bu bir listedir: kayda tıklayınca kartı açılır, «Ekle» yenisini oluşturur.

**Bir kaydın kartı**

Dosyadaki kayıtta, örneğin `2`:

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Eşyalar** | açın ve envanterinizdeki eşyalara tıklayın; Shift + tık — adet (ve şans) | … | `items` |

**Genel ayarlar**

| Düğme | Nasıl değişir | Başta | Dosyada |
|---|---|---|---|
| **Çalışıyor** | açık ya da kapalı | `true` | `enabled` |
| **Her, sa** | sayı | `24` | `every-hours` |
| **Klanda en az, sa** | sayı | `24` | `member-hours` |
| **Haritalar**<br>world-groups grupları ya da dünyalar. Boş — her haritada | Tıkla: haritaları seç | `[]` | `maps` |
