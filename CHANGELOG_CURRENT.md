# Henüz paketlenmemiş değişiklikler

- Dört güncellenen radyo logosunun adresi tarayıcı önbelleği için sürümlendirildi.

- Kahramanmaraş Sultan Radyo 93.2 logosu kullanıcının gönderdiği görselle değiştirildi.

- Tarsus FM, Tur FM ve Tozlu Raflar FM logoları kullanıcının gönderdiği görsellerle değiştirildi.

- Yeni toplu listeden 44 radyo eklendi. Ulusal Radyo’nun 16 kanalı yayıncının ortak logosunu kullanır.
- MexaLounge, Nostalgie France, NRK P3, Slow Türk ve Radyo Vokal web adresleri güncellendi.

- Radyo Deniz, yayın olmadığı için kullanıcı isteğiyle pasife alındı ve Yeni Eklenenler’den çıkarıldı.

- Radyo 39 kaydı, kimliği korunarak Radyo Free 104.9 adı, HTTPS yayını ve kullanıcının verdiği Cloudflare logo kaynağıyla güncellendi.

- Radyo Duman ve Radyo Akademi, kullanıcı tarafından verilen logolar ve doğrulanan yayın adresleriyle eklendi.

- Kullanıcının toplu listesinden 74 yayın, doğrulanan yayın adresleri ve yerel logo kaynaklarıyla eklendi.
- Radyo Yol’un web adresi eklendi ve yayın merkezi Almanya olarak düzeltildi.

- Boombox Xtra, resmî yayın adresi ve logosuyla ortak kataloğa eklendi.

- Bu gruptaki 21 logo depoya alındı ve katalog adresleri Cloudflare logo yollarına geçirildi.

- Pure Classix Radio ve Radyo Kocatepe eklendi. Canlı yayın uçları yayıncıların durum sayfalarından doğrulandı.

- Ortak kataloğa 18 yeni radyo eklendi. Borusan Klasik eski yayın olarak kataloğa geri alındı.
- Yunus FM, mevcut Radyo Desibel 94.0 kaydının önceki adı olduğu için ikinci kayıt oluşturulmadı.
- Kralım FM logosu, yayın adresiyle eşleşen radyo rehberinden alındı. Yayın adresleri ses açılmadan HTTP başlıklarıyla kontrol edildi.

- Radyo Semavi kullanıcı isteğiyle pasife alındı ve Yeni Eklenenler'den çıkarıldı.
  Son grupta 16 aktif istasyon kaldı.

- Akan FM, Alevi Radyosu, Ay FM Denge Radyosu, Bamteli FM, Baran FM,
  Viyana ağından 9 istasyon ve Danubius Media ağından 3 istasyon eklendi.
- Yeni Eklenenler yalnızca bu 17 istasyonu içerir. Resmî logolar ve HTTPS
  yayın adresleri doğrulandı. bTV Radio, Misket Radyo ve ViyanaFM Remix
  doğrulanmış ses yanıtı alınamadığı için bu gruba alınmadı.

- Alem FM Slow, Plaktan, Farabesk ve Atmosfer, resmî HTTPS akışları ve
  resmî kanal logolarıyla ayrı kayıtlar olarak eklendi.
- Yeni Eklenenler yalnız bu dört istasyonu gösterir. Ana Alem FM kaydı
  korundu ve önceki SmoothJazz grubunun yeni işaretleri kaldırıldı.

- SmoothJazz.com Global ve SmoothLounge.com Global, ayrı resmî HTTPS yayınları
  ve yayıncının logolarıyla kataloğa eklendi.
- 101 Smooth Jazz, aynı istasyon kimliğini veren HTTPS adresine geçirildi.
- Jazz24 için resmî 128 kbps MP3 ana adresi ile 256 ve 64 kbps AAC yedekleri
  kullanıldı. Smooth Jazz Florida'nın mevcut kaydı korundu.
- Yayın adresleri ses açılmadan HTTP başlıklarıyla doğrulandı.

- GitHub yayın sağlığı kontrolü 20 dakikada bir çalışacak şekilde
  ayarlandı. Üç ardışık kontrolde yayını kesilen ve yeniden düzelen
  radyolar 35 günlük hareket kaydında tutuluyor.
- Her gün 08.00 Türkiye saatinde, halen yayını olmayanlar ile son 24 saatte
  yeniden çalışanları içeren uygulamadan bağımsız e-posta raporu eklendi.

## 15 Aralık 2026 — Altı yeni radyo

- Kalbe Dokunan Şarkılar, Radyo Mola 94.0, Radyo 5 96.3, Yurd FM 90.7,
  Mosaïque FM ve VeRadyo 90.0; çalışan doğrudan yayınları, resmî siteleri, resmî logoları,
  frekans ve konum bilgileriyle eklendi.
- Dört son yayın sunucu kimlikleriyle doğrulandı; Yeni Eklenenler grubu yalnız
  bu altı kaydı içeriyor. Katalog toplamı 1781'den 1787'ye yükseldi.
- Sürüm değiştirilmedi; ZIP, commit, push veya pull yapılmadı.

## 11 Aralık 2026 — TV Box katalog, arama ve ekolayzır kumandası

- Eş zamanlı Cloudflare katalog isteğinde TV ekranının yenileme geri çağrısını
  kaybetmesi giderildi; aynı isteği bekleyen tüm ekranlar sonuçlandırılıyor.
- TV yazılı araması tam radyo adı, ad başlangıcı ve ad içi eşleşmeleri
  bilgi alanı eşleşmelerinden önce sıralıyor ve sonuç sayısını gösteriyor.
- Dikey ekolayzır bantları kumandada yukarı/aşağı ile ayarlanıyor;
  sol/sağ ile bantlar arasında odak geçişi yapılıyor.

## 11 Aralık 2026 — Halkın Sesi Radyo yayını

- Halkın Sesi Radyo'nun aralıklı `502` veren eski yayın adresi, resmî
  sitedeki `yayin.tr` oynatıcı yapılandırmasından doğrulanan
  `https://halkinsesi.netradyo.tr/stream` 320 kbps MP3 yayınıyla değiştirildi.

## 10 Aralık 2026 — TV Box sesli arama, kategori ve bayrak düzeltmeleri

- TV Box sesli araması dış arama/YouTube etkinliğine gönderen sonuç ekranından
  çıkarıldı. Mikrofon izniyle çalışan uygulama içi `SpeechRecognizer`, tanınan
  alternatifleri doğrudan radyo kataloğunda arar.
- Telefonun iki liste yolu ortak `StationClassifier` sınıfına bağlandı. Türkiye
  ve Dünya ayrımı artık yayın diline veya `.tr` uzantısına değil çözümlenmiş
  ülkeye dayanır; Türkçe yayın yapan yabancı radyolar Dünya bölümünde kalır.
- Rock/Metal filtresi web sitesi ve konum metnini taramaz; yalnız radyo adı ve
  içerikteki birincil türün açık rock/metal olmasıyla eşleşir.
- Bayrak çözümlemesi konum bölümlerini sırayla ve tam ülke adıyla eşleştirir.
  `Japonya / Kanada` gibi çok ülkeli kayıtlarda görünen ilk ülke esas alınır.
- Katalogda kullanılan fakat tabloda eksik olan 36 ülke/bölge ve yaygın İngilizce
  ülke adları ISO bayrak kodlarıyla eklendi. Sınıflandırma ve bayrak davranışı
  için birim testleri yazıldı.
- APK/ZIP, sürüm, commit, push ve pull işlemi yapılmadı.

## 10 Aralık 2026 — Eksik beş radyo

- KURadyo, Çınar FM 91.8, Defected Radio, BesteFM ve Ediz FM; resmî web
  oynatıcılarından çıkarılan doğrudan yayınlarıyla eklendi.
- KURadyo'nun gerçek Radio.co yayını `KU Radyo` kimliği ve 192 kbps MP3
  biçimiyle doğrulandı; daha önce yanlışlıkla bulunan TürküRadyo adresi
  kullanılmadı.
- Çınar FM 91.8'in resmî site oynatıcısı 96 kbps MP3, Defected Radio'nun
  7/24 yayını AAC, BesteFM'in ana kanalı 128 kbps AAC olarak doğrulandı.
- Ediz FM için resmî web oynatıcısının kullandığı yayın kaydedildi ve
  kullanıcının sağladığı yüksek kaliteli gerçek logo kullanıldı.
- Önceki yeni işaretleri kapatıldı; yalnız bu beş kayıt yeni bırakıldı.
  Katalog toplamı 1776'dan 1781'e yükseldi. Commit, push ve pull yapılmadı.

## 10 Aralık 2026 — Dolu Radyo ve yedi yeni radyo

- Dolu Radyo 95.5; doğrudan 128 kbps MP3 yayını, resmî web sayfası,
  Sakarya/Adapazarı konumu, frekansı ve görünür resmî logosuyla eklendi.
- Radyo Sahil 95.0, Boğaz FM 95.8, Bodrum FM 101.7, Bil Web Radyo,
  Aktif FM 91.7, Afra Radyo ve World Hits Radio; doğrudan yayınları,
  konumları ve kalıcı logolarıyla topluca eklendi.
- Katalogdaki Danceland mükerrer oluşturulmadan resmî web sitesi, ana/yedek
  yayınları, Birleşik Krallık konumu ve resmî logosuyla güncellendi.
- Önceki yeni işaretleri kapatıldı; yalnız son yedi kayıt yeni bırakıldı.
  Katalog toplamı 1768'den 1776'ya yükseldi.
- Bu aşamada çözülemeyen oynatıcı bağlantıları daha sonra resmî sayfaların
  çalışma kodundan çıkarılarak ayrı grupta tamamlandı. Commit, push ve pull
  yapılmadı.

## 10 Aralık 2026 — Metal Radio Live logo düzeltmesi

- KMET-DB MetalRadio LIVE kanalının yanlış logosu, kullanıcının sağladığı
  gerçek Metal Radio Live logosuyla değiştirildi.
- Yeni görsel GitHub `logos/` kaynağına alındı; katalogdaki standart
  Cloudflare WebP adresi korunarak diğer logolarla aynı yayınlama akışı
  kullanıldı. Commit, push ve pull yapılmadı.

## 10 Aralık 2026 — Kullanıcı logolarıyla 7 ek radyo

- Kullanıcının sağladığı gerçek logolarla Evrensel FM 96.6, Radyo Antalya
  FM 94, Radyo Moni, Radyo Maksat ve Radyo Zile eklendi.
- UnutamamFM ile Radio Türk'ün doğrudan MP3 yayınları kendi istasyon
  kimlikleriyle test edilip resmî logoları yerel kaynaklara alındı.
- `radioturk.com.tr` kanalının katalogdaki `radyoturk.com.tr` adresli Radyo Türk
  94.4 kaydından farklı olduğu doğrulandı; mükerrer oluşturulmadı.
- KURadyo için bulunan aday akış testte "Türkü Radyo" kimliği döndürdüğü
  için yanlış kanal eklenmedi.
- Önceki yeni işaretleri kapatıldı; yalnızca bu 7 kayıt yeni bırakıldı.
  Katalog toplamı 1761'den 1768'e yükseldi. Commit, push ve pull yapılmadı.

## 10 Aralık 2026 — Türkiye ağırlıklı 18 radyo

- Kullanıcının verdiği liste mevcut katalogla karşılaştırıldı; daha
  önce bulunan 10 kayıt için mükerrer oluşturulmadı.
- Doğrudan ses yayını çalışan ve gerçek, okunabilir logosu bulunan 18 radyo
  eklendi: Eker Radyo, Fark Radyo, Gökkuşağı Radyo, Hocwan Radyo, HOT 97,
  Mexalounge Radio, Mix A Mix FM, Radyo Bilkent, Radyo Duygusal, Radyo İyi,
  Radyo Kulüp, Malatya Radyo Pötürgeli, Radyo Yankı, San Radio, Serhat FM,
  Ses FM 91.1, Soft Radyo ve TürkRock FM.
- Yeni logolar yerel `logos/new_*` kaynaklarına alındı ve koyu tema üzerinde
  görsel olarak kontrol edildi; katalogda kalıcı Cloudflare WebP adresleri
  kullanıldı.
- TV yayını, yayın radyosu olmayan site, çalışmayan/doğrulanamayan akış veya
  kalitesiz/okunmaz logo nedeniyle kalan adaylar eklenmedi.
- Önceki yeni işaretleri kapatıldı; yalnızca bu 18 kayıt yeni bırakıldı.
  Katalog toplamı 1743'ten 1761'e yükseldi. Commit, push ve pull yapılmadı.

## 29 Kasım 2026 — Kalıcı logo güvenlik kontrolü

- COOL FM 89.3, Mega 106.9 WMEG, Radio Coco FM Hits 94.9, Radio Koyeba
  104.9 ve Asosye 99.7 FM dış site/favikon bağlantılarından çıkarılıp yerel
  kaynak dosyaları ve Cloudflare WebP adreslerine geçirildi.
- Beş gerçek istasyon logosu koyu tema üzerinde görsel olarak doğrulandı.
- GitHub yayınlama akışına kalıcı koruma eklendi: “Yeni Eklenenler” içindeki bir
  kanal dış site logosu kullanırsa veya Cloudflare logosunun yerel kaynak dosyası
  bulunmazsa işlem artık katalog yayımlanmadan önce hata vererek duracak.
- Commit, push ve pull yapılmadı.

## 29 Kasım 2026 — Dünyanın en çok dinlenen müzik radyoları denetimi

- Kullanıcının sağladığı 100 istasyonluk PDF, mevcut katalogla ad, ülke,
  resmî site ve yayın adresi üzerinden karşılaştırıldı.
- Katalogda bulunmayan ve uygulamada doğrudan ses verdiği doğrulanan 43 müzik
  radyosu eklendi. KEXP 90.3 FM ile LOS40 Colombia'nın zaten katalogda olduğu
  belirlenerek mükerrer kayıt oluşturulmadı.
- Yeni kanalların logoları yerel `logos/new_pdf100_*` kaynaklarına alındı;
  koyu tema ve okunabilirlik kontrolünde zayıf kalan BBC, Absolute Radio,
  Kerrang, Radio ZET, Radio Deejay, RTÉ 2fm, Russkoe Radio, Virgin Radio UK,
  TSF Jazz, 947, FIP ve Radio 100 görselleri daha net kaynaklarla değiştirildi.
- Çalışmayan, 404/451 döndüren, geçici anahtar kullanan veya yalnız web
  oynatıcısında çalışan PDF kayıtları yanlış veri üretmemek için eklenmedi.
- Önceki yeni işaretleri kapatıldı; yalnız bu 43 kayıt yeni bırakıldı. Katalog
  toplamı 1700'den 1743'e yükseldi. Commit, push ve pull yapılmadı.

## 25 Kasım 2026 — Luxembourg Global Radio

- Luxembourg Global Radio, resmî 192 kbps MP3 yayını, Lüksemburg konumu,
  içerik bilgileri ve koyu temada görünür kalıcı logosuyla eklendi.
- Kullanıcının verdiği kapak bağlantısının çalan şarkıya ait olduğu belirlenerek
  katalog logosunda kullanılmadı; istasyonun resmî LGR marka görseli seçildi.
- Radiolina Trapani'nin katalogda zaten bulunduğu, 192 kbps yayınının çalıştığı
  ve yerel kalıcı logosunun mevcut olduğu doğrulandı; mükerrer eklenmedi.
- Önceki yeni işaretleri kapatıldı; yalnız Luxembourg Global Radio yeni bırakıldı.
  Katalog toplamı 1699'dan 1700'e yükseldi. Commit, push ve pull yapılmadı.

## 25 Kasım 2026 — 13 yeni radyo ve kalıcı logo denetimi

- İsviçre, Surinam, Nikaragua, Ekvador, Letonya, Hong Kong ve Rusya'dan
  13 radyo doğrulanmış yayın, ülke/şehir, frekans ve içerik bilgileriyle eklendi.
- Tüm yeni logolar dış site bağlantısı yerine `logos/new_<stationId>.*` kaynakları
  ve Cloudflare WebP adresleriyle kalıcılaştırıldı; koyu tema görünürlüğü ayrıca
  kontrol edildi. Sunshine Radio, Radio Activa ve Radio Skonto için okunaklı
  marka görselleri seçildi.
- Önceki “Yeni Eklenenler” işaretleri kapatıldı; yalnızca bu 13 kayıt yeni
  bırakıldı. Katalog toplamı 1686'dan 1699'a yükseldi.
- ZIP/APK ve sürüm değiştirilmedi; commit, push ve pull kullanıcıya bırakıldı.

## 25 Kasım 2026 — Eksik logolar ve VivaCité temizliği

- Buzz FM 96.3, Chili Radio Thailand, KIJI Boss 104.3, Latvijas Radio 1,
  Radio SWH, Radio SWH+ ve Slow Radio Gold logoları dış site bağlantılarından
  çıkarılıp kalıcı katalog görsellerine geçirildi.
- Koyu temada kaybolan KIJI logosu görünür beyaz zeminle düzenlendi.
- Yedi aynı VivaCité kaydı yerine ana RTBF VivaCité Bruxelles yayını bırakıldı;
  altı gereksiz bölgesel tekrar kaldırıldı ve ana logoya kalıcı adres verildi.
- Katalog toplamı 1692'den 1686'ya indirildi. ZIP/APK ve sürüm değiştirilmedi;
  commit, push ve pull kullanıcıya bırakıldı.

## 24 Kasım 2026 — Yeni uluslararası radyo grubu

- Letonya, Surinam, Lüksemburg, Belçika, Malezya, Tayland, Singapur, Guam,
  İsviçre, Vanuatu ve Hollanda'dan 22 yeni radyo kaydı eklendi.
- Latvijas Radio 1, Radio SWH, Radio SWH+, Pipel FM, Radio LRB, RTBF Classic
  21, VivaCité'nin yedi bölgesel yayını, THR GEGAR, Chili Radio Thailand,
  OLI 968, KIJI Boss 104.3, Radio Pilatus, Radio Central, Buzz FM, Radio Puls
  Luxembourg ve Slow Radio Gold doğrulanmış yayın, konum ve görünür logolarla
  kataloğa alındı.
- Katalogda zaten bulunan Radio 9 Suriname, Sky Plus ve ERR Raadio 4 yeniden
  eklenmedi. Önceki yeni işaretleri kapatıldı; yalnız bu 22 kayıt yeni bırakıldı.
- Katalog toplamı 1670'ten 1692'ye yükseldi. ZIP/APK ve sürüm değiştirilmedi;
  commit, push ve pull kullanıcıya bırakıldı.

## 23 Kasım 2026 — Yeni radyo logolarını kalıcılaştırma

- Son Avrupa/Okyanusya partisindeki 47 radyonun dış site logo bağlantıları
  kaldırıldı; görseller `logos/new_<stationId>.*` kaynak dosyaları olarak depoya
  eklendi ve katalog Cloudflare `.webp` adreslerine geçirildi.
- Favicon kullanan kayıtlar için mümkün olan yerlerde gerçek istasyon marka
  görselleri seçildi. Büyük ve küçük uygulama katalogları aynı dosyayla eşitlendi.
- APK/ZIP ve sürüm değişikliği yapılmadı; GitHub'a push yapılmadı.
- Görsel kontrolde hatalı olduğu görülen 92.7 Mix FM, Radio Superfly ve Amazing
  Radio kaynakları okunaklı marka görselleriyle değiştirildi.

## 23 Kasım 2026 — Avrupa ve Okyanusya radyo paketi

- Avustralya, Yeni Zelanda, İsviçre, Birleşik Krallık, Avusturya, İsveç,
  Macaristan, Letonya ve Estonya'dan 25 doğrulanmış radyo eklendi.
- Sky Media'nın güncel resmi listesindeki NRJ dışındaki 22 ana/tematik kanal
  resmi yayın ve kapak adresleriyle eklendi; katalog 1623'ten 1670 radyoya çıktı.
- Radio Swiss Pop, Soundportal, Capital XTRA, Smooth Radio London, SWH Spin ve
  NRJ katalogda bulunduğu için yeniden eklenmedi.
- Hope 103.2 birincil dini yayın katalog kuralı nedeniyle eklenmedi. Yayın ucu
  güvenilir biçimde doğrulanamayan Radio Austral, Humm FM, XFM, HappyU, More
  Radio Sussex ve Rádió 88 bu pakette yanlış veri üretmemek için bekletildi.
- Kimlik ve yayın adresi denetiminde mükerrer bulunmadı. Önceki yeni işaretleri
  kapatıldı; yalnız bu partideki 47 kayıt yeni bırakıldı.
- ZIP/APK istenmediği için sürüm numarası değiştirilmedi; GitHub'a gönderim yapılmadı.

## 22 Kasım 2026 — On altı yeni radyo

- Puerto Riko'dan WABA 850 AM ve Mega 106.9 WMEG; El Salvador'dan Láser
  Inglés 92.9, COOL FM 89.3, Radio Corazón ve Radio Coco FM Hits 94.9 eklendi.
- Surinam'dan Radio 9 Suriname 98.9, RadioPositive Suriname, Asosye 99.7 FM,
  Radio Shruti ve Radio Koyeba 104.9 eklendi.
- Bolivya'dan FM La Paz 96.7, FmBolivia 101.3 ve Radio ERBOL 100.9;
  Sırbistan'dan Radio Sloboda 87.6 ve Radio S1 eklendi.
- Ad, standartlaştırılmış ad ve yayın adresi denetiminde mükerrer kayıt
  bulunmadı. Önceki `newlyAdded` işaretleri kapatıldı; yalnız bu 16 kayıt yeni
  bırakıldı. Katalog 1607'den 1623 radyoya yükseldi.
- Puerto Riko, El Salvador ve Surinam ülke/bayrak eşlemeleri büyük ve küçük
  Android kaynaklarına eklendi.
- Sürekli çalışan genel radyo niteliği doğrulanmayan Nueva Vida FM, 88.1
  Inspira, Radio Luz ve yalnız belirli saatlerde yayın yapan Mi Radio El
  Salvador bu grupta kataloğa alınmadı.
- ZIP/APK istenmediği için sürüm numarası değiştirilmedi; GitHub'a gönderim
  yapılmadı.

## 21 Kasım 2026 — Cloudflare logo yükleme düzeltmesi

- Son eklenen yedi logo için katalogda `.png`/`.jpeg` yazılan Cloudflare hedefleri,
  yükleme iş akışının ürettiği `.webp` anahtarlarıyla eşleştirildi.
- Kaynak görseller depoda PNG/JPEG olarak korunuyor; GitHub iş akışı bunları WebP'ye
  dönüştürerek Cloudflare'a yüklüyor.
- GitHub Actions'taki Node.js 20 uyarısını kaldırmak için `actions/checkout` v5'e
  yükseltildi.
- Katalog değiştiğinde depodaki 646 logonun tamamını yeniden yükleyen davranış
  kaldırıldı. Artık yalnız `stations.json` ile gerçekten yeni veya değişen logo
  dosyaları gönderiliyor; katalogda kullanılmayan görseller atlanıyor.
- Ücretsiz Workers KV planındaki 1.000 günlük yazma sınırını tek çalıştırmada
  aşabilecek paketler için koruma eklendi; eski tam onarım paketi otomatik
  çalıştırılmıyor.
- Önceki başarısız çalışmada Cloudflare'a ulaşmayan yedi logo, bu iş akışı
  düzeltmesi gönderildiğinde bir defaya mahsus kurtarma listesiyle yüklenecek.

## 21 Kasım 2026 — Dokuz yeni radyo

- Muğla merkezli Açık Kıyı | Open Shore; çalışan 320 kbps MP3 yayını,
  resmî sitesi, resmî site simgesi ve doğrulanmış tür/dil bilgileriyle eklendi.
- Halkın Sesi Radyo; çalışan 64 kbps MP3 yayını, resmî sitesi ve logosu ile
  halk müziği, protest müzik, haber ve kültür programı bilgileriyle eklendi.
- Bursa'daki Radyo Venüs 105.3; resmî canlı yayını, kare oynatıcı logosu,
  frekansı ve Bursa konumuyla eklendi. Bandırma'daki Radyo Venüs 92.2 ayrı
  istasyon olduğu için mevcut kaydı korundu.
- The Play Group'un dört kanalından katalogda eksik olan yabancı müzik kanalı
  Andromeda eklendi. Play Dance Radio, Play Dance Türk ve Andromeda Türk zaten
  bulunduğu için mükerrer oluşturulmadı; sitenin kullandığı ortak resmî grup
  logosu korundu.
- İstanbul merkezli Standart.FM; resmî HLS yayını, resmî sitesi ve şeffaf
  arka planlı resmî logosuyla eklendi.
- Yunanistan'ın Orestiada kentindeki Radio Evros 97.1; çalışan 128 kbps MP3
  yayını, resmî sitesi, resmî logosu ve konum bilgileriyle eklendi.
- Karadeniz Ereğli'deki Ereğli FM 91.7; resmî 7/24 yayını, güncel kare logosu,
  frekansı ve program/içerik bilgileriyle eklendi.
- Radyo Mavi Denizim'in aynı resmî yayınla katalogda zaten bulunduğu doğrulandı
  ve mükerrer eklenmedi. Var olmayan `.webp` logo hedefi, indirilen resmî `.png`
  logo dosyasına çevrilerek mevcut kaydın logo hatası giderildi.
- TRT Memleketim FM; TRT Dinle'deki resmî HLS yayını, resmî kanal görseli ve
  yurt dışındaki Türklere yönelik kesintisiz müzik bilgisiyle eklendi.
- TRT Türkiye'nin Sesi Radyosu; çalışan resmî HLS yayını, TRT kanal görseli,
  resmî sayfası ve program içerikleriyle eklendi.
- Osmaniye'deki Radyo Gönül 97.3'ün katalogda ve yayında olduğu doğrulandı;
  mükerrer eklenmedi. Var olmayan logo hedefi resmî ana logoyla değiştirildi ve
  genel içerik açıklaması güncel yayın akışına göre ayrıntılandırıldı. Kullanıcı
  isteğiyle mevcut kayıt `Yeni Eklenenler` bölümüne alındı.
- Önceki paket grubunun yeni işaretleri kapatıldı; `Yeni Eklenenler` bölümünde
  bu dokuz yeni radyo ile düzeltilen Radyo Gönül kaydı bırakıldı. Katalog toplamı
  1582'den 1591'e yükseldi; `Yeni Eklenenler` görünümünde 10 kayıt bulunuyor.
- Yeni ZIP/APK istenmediği için sürüm 1.6.5.41 / 82 olarak korundu.

## 21 Kasım 2026 — Coastiva Radio bilgi düzeltmesi

- Katalogda zaten bulunan Coastiva Radio mükerrer eklenmedi.
- Genel `Uluslararası` konumu, resmî sayfadaki yayın bölgesine göre
  `Side ve Manavgat, Antalya, Türkiye` olarak düzeltildi.
- İçerik bilgisi Almanca pop, parti schlager, yaz temalı house ve sakin gece
  programını yansıtacak şekilde güncellendi. Sürüm numarası değiştirilmedi.

## 18 Kasım 2026 — On iki yeni radyo ve 1.6.5.41

- Radio Uno Bogotá 88.9, Musical Stereo, Capital Salsa ve La FM Plus Bogotá
  93.9 ile La FM Bogotá 94.9; çalışan resmî yayınları, resmî siteleri,
  logoları ve konum bilgileriyle eklendi.
- Peru'dan Radio Huanta 2000; resmî yayını, logosu, 92.9 FM frekansı ve
  Huanta/Ayacucho konumuyla eklendi.
- Radio Fiesta Mix Huanta 88.5; resmî yayını, sitesi, logosu ve Huanta
  konumuyla eklendi.
- Şili'den Radio Beethoven 97.7; resmî AAC yayını, logosu ve Santiago
  konumuyla eklendi.
- Santiago'dan çevrim içi Super 45 FM; resmî 192 kbps MP3 yayını ve kare
  resmî logosuyla eklendi.
- Rockaxis Radio; resmî AAC yayını, kare marka logosu ve Santiago konumuyla
  eklendi.
- Estación XLW 100.7; çalışan AAC+ yayını, güncel resmî logosu ve San Luis,
  Arjantin konumuyla eklendi.
- Radio Líder San Juan 104.3; HLS yayını, resmî sitesi ve resmî dış logo
  adresiyle eklendi. Logo dosyası güvenlik uyarısı nedeniyle yerel depoya
  indirilmedi.
- Radio Plus Mauritius katalogda zaten bulunduğu için mükerrer eklenmedi.
- Önceki yeni işareti kapatıldı; `Yeni Eklenenler` bölümünde yalnız bu on iki
  radyo bırakıldı. Katalog toplamı 1570'ten 1582'ye yükseldi.
- Büyük ve küçük kaynak birlikte 1.6.5.41 / versionCode 82 sürümüne yükseltildi.

## 18 Kasım 2026 — Rádio Calheta

- Rádio Calheta; resmî 192 kbps MP3 yayını, resmî logosu, 98.8 FM
  frekansı ve Calheta/Madeira/Portekiz konumuyla eklendi.
- Önceki yeni işaretleri kapatıldı; `Yeni Eklenenler` bölümünde yalnız
  Rádio Calheta bırakıldı. Katalog toplamı 1569'dan 1570'e yükseldi.

## 18 Kasım 2026 — Android Auto çift bayrak düzeltmesi

- Ülke bayrağı Android Auto oynatma ekranında yalnızca radyo adının yanında
  gösterilecek şekilde düzeltildi. Konum satırındaki ikinci bayrak kaldırıldı;
  şehir/ülke, şarkı ve yayın kalitesi bilgileri korundu.
- Şarkı bilgisi varken üst satırlar yalnız şarkı adı ve sanatçıyı gösterir;
  alt satır bayrak, radyo adı, şehir/ülke ve yayın kalitesine ayrılmıştır.

## 17 Kasım 2026 — On beş yeni radyo ve 1.6.5.40

- Resmî sayfaları, doğrudan yayınları, konumları ve logoları doğrulanan
  15 yeni radyo eklendi: Fréquence Luz, Radio TX, Radio Record ana kanal,
  Mixadance FM, JFK Radio Ibiza, Hits 1, Radio Moderna 407, Bloom Radio
  ve Ibiza Radios ailesinin Hits, Chill, Dance, Deep House, Funky,
  Smooth Jazz ile Relax kanalları.
- VisiOnAir Radio katalogda aynı resmî yayın ve Cagliari konumuyla zaten
  bulunduğu için mükerrer eklenmedi.
- Önceki 10 yeni işareti kapatıldı; yalnız bu 15 kayıt yeni bırakıldı.
  Katalog toplamı 1554'ten 1569'a yükseldi.
- Büyük ve küçük kaynak birlikte 1.6.5.40 / versionCode 81 sürümüne
  yükseltildi.

## 17 Kasım 2026 — TV Box ve Android Auto görünüm düzeltmeleri

- TV Box üst çubuğu dar ekranlara sığacak şekilde düzenlendi; RadiOnline
  uygulama logosunun ekrandan taşarak kaybolması önlendi.
- TV Box arama alanındaki iç içe çerçeve kaldırıldı ve alan tek parça,
  tamamlanmış bir arama kutusuna dönüştürüldü; sesli arama ayrı kaldı.
- Android Auto'da ülke bayrağı, şarkı bilgisi geldikten sonra kaybolmayacak
  şekilde radyo adının yanında sabitlendi.

## 16 Kasım 2026 — On yeni radyo

- Doğrudan yayın adresleri, resmî sayfaları, konumları ve logoları
  doğrulanan 10 radyo eklendi.
- Eklenen grup: AtlantisFM Lanzarote, La Clave Stereo 93.6, 90s90s
  Lovesongs, Radio Línea de Refugio, RSI Rete Uno, Jazz Wyoming, KDKI
  103.9 FM, Katy Country 93.1, Radiowave 96.7 FM ve Nam Radio Local.
- Eski `Yeni Eklenenler` işaretleri kapatıldı; yalnız bu 10 istasyon yeni
  olarak bırakıldı. Katalog toplamı 1544'ten 1554'e yükseldi.
- Mükerrer Radio Paradise Main Mix yeniden eklenmedi. Tek bir istasyonu
  belirtmeyen Route 66 Media grubu bu ekleme grubuna dahil edilmedi.

## 15 Kasım 2026 — Logo düzeltmeleri ve üç yeni radyo

- `Yeni Eklenenler` bölümü temizlendi; önceki 22 istasyonun işareti kapatıldı
  ve yalnız Infinite Radio, More FM ile YumiFM yeni bırakıldı.
- Yeni Radyo “Her An Yeni” için 24×16 piksellik bulanık görsel kaldırılarak
  radyonun resmî sosyal hesabındaki yüksek çözünürlüklü logo kullanıldı.
- UCV Radio 103.5, SRT FM, Haragano FM, Radio Radio Toulouse, Sunrise Lounge,
  Radio Sol 89.0 ve Golden Days Radio için düşük çözünürlüklü, görünmez veya
  genel görseller resmî/istasyona özgü yüksek çözünürlüklü logolarla değiştirildi.
- Infinite Radio (New York), More FM (Yeni Zelanda) ve YumiFM (Papua Yeni
  Gine) doğrulanmış yayın adresleri ve resmî logolarıyla eklendi.
- ÇOMÜ Kampüs FM, Ràdio Llançà, Radyo Güneş 94.8 ve Edessa FM 94.8 logoları
  istasyonların resmî sitelerindeki görsellerle yenilendi.
- Yayını çalışmayan mükerrer Radio Antalya Kaleiçi kaydı kaldırıldı; çalışan
  Radio Antalya kaydı korundu.
- BillyBoy340 ağına bağlı kanalların mevcut genel logolarına dokunulmadı.

## 13 Kasım 2026 — Telefon logo kaybı düzeltildi

- Telefon, TV Box ve Android Auto için ortak logo yükleme sırası eşitlendi.
  Katalogdaki güncel Cloudflare logosu artık eski MyTuner veya ad eşlemelerinden
  önce kullanılıyor; ağ yüklemesi başarısız olursa gerçek yerel logo güvenli
  yedek olarak gösteriliyor.
- Böylece özellikle telefonun Favoriler ve radyo listelerinde doğru Cloudflare
  logosu bulunduğu hâlde genel RadiOnline simgesine düşen kayıtlar giderildi.
- Radyo listesi, yayın adresleri, sıralama, `newlyAdded` işaretleri ve sürüm
  numarası değiştirilmedi.

## 12 Kasım 2026 — Logo altyapısı kalıcılaştırıldı

- Dış sitelere bağlı 429 logo kaydı, istasyonlara özgü görseller korunarak
  Cloudflare logo deposuna taşındı. Katalogda boş veya dış siteye bağlı
  logo adresi kalmadı.
- GitHub yayımlama iş akışı, güncel katalogdaki tüm Cloudflare logo
  anahtarlarını eksiksiz paketleyecek ve eksik kaynak varsa yayını durduracak
  biçimde güçlendirildi.
- Radyo sayısı 1542, `newlyAdded` sayısı 22 ve uygulama sürümü
  1.6.5.38 / 79 olarak korundu. Ad, yayın adresi, sıralama ve uygulama
  davranışları değiştirilmedi.

## 11 Kasım 2026 — 22 doğrulanmış yeni radyo

- Çalışan yayın adresleri ve mükerrerlikleri doğrulanan 22 radyo eklendi; katalog
  toplamı 1542 oldu ve yalnız bu grubun `newlyAdded` işaretleri açık bırakıldı.
- Eklenen grup: Afşin FM 104.5, Pazarcık FM 1/2/3, Göz FM, Radyo Gönül 97.3,
  Radyo Sis 101.0, Sorgun FM 92.6, Napa Radio 106.3, feelgood.fm, Devrek FM
  93.0, Pure Black Radio, Edessa FM 94.8, Radyo B, Radyo Seçil, Radyo Gözlem
  95.0, Anemos 95.6, Radyo Remix 90.0, Bourdex 97.9 FM, Radio Jam 99.3 ve
  Hit Radio Morocco ve Radio Mitilini 90.0.
- Büyük ve küçük kaynak 1.6.5.38 / versionCode 79 sürümüne birlikte yükseltildi.

## 9 Kasım 2026 — 1.6.5.37 / versionCode 78

- Canlı yayınları ve kimlikleri doğrulanan 28 yeni radyo eklendi. Grup; Türkiye'den
  Karaisalı FM, Radyo 70, Şahin FM, SRT FM, Alaca Radyo, Radyo Melodi, Radyo
  Akkuş ve KAYÜ FM; Ermenistan'dan beş Lav Radio yayını; Meksika'dan SQCS
  Chetumal FM, La KeBuena Acapulco, Universal 88.1, on ayrı La Mejor şehir
  yayını ve La Z 107.3; ABD'den Q102 Philadelphia istasyonlarını içerir.
- Mercan FM mevcut olduğu için yeniden eklenmedi. Başka radyoyu çalan Radyo
  Korgan ve Dede Kılıç sayfaları ile kararlı doğrudan yayını bulunamayan Ajara
  Radio ve Entera2 eklenmedi. Air1, katalogdaki dini yayın kuralı nedeniyle
  eklenmedi.
- Önceki yeni işaretleri kapatıldı; yalnız bu 28 istasyon `newlyAdded: true`
  olarak bırakıldı. Katalog toplamı 1520 oldu.
- Büyük kaynak, küçük kaynak ve GitHub/Cloudflare katalog dosyaları eşitlendi;
  sürüm 1.6.5.37 / 78 yapıldı ve yeni istasyonların logo dosyaları hazırlandı.

## 8 Kasım 2026 — Üç yeni radyo ve kapsamlı logo düzeltmesi

- Canlı yayınları doğrulanan Aloha Joe Radio, 105.9 The Wave ve HITI FM eklendi;
  katalog toplamı 1492 oldu.
- Önceki `newlyAdded` işaretleri kapatıldı; yalnız bu üç yeni kayıt işaretli kaldı.
- Radio 1 Rock, BIG Radio 1, BIG Radio 2, BIG Radio Domaćica, Radio 102,
  Radio HaZZard of Darkness, Radio Plus grubu, Radio Radio Toulouse, Sevtek FM,
  Çatalca FM Huzur City, Utopía, Club FM Albania ve Radio Flash başta olmak üzere
  eksik, bozuk veya genel uygulama simgesine düşen logolar yerelleştirildi.
- Büyük ve küçük kaynak 1.6.5.36 / versionCode 77 sürümüne yükseltildi; iki kaynak
  ile GitHub/Cloudflare kataloğu eşitlendi.

## 8 Kasım 2026 — Avrupa, Türkiye ve Asia DREAM grubu

- Canlı yayınları doğrulanan 63 istasyon eklendi; katalog toplamı 1489 oldu.
- Asia DREAM Radio'nun yedi ayrı kanalı ile Radio Amore ve BIG Radio ağlarının
  doğrulanmış alt kanalları kendi adları ve farklı yayın adresleriyle eklendi.
- Katalogda zaten bulunan Radyo S yeniden eklenmedi. Yayın adresi doğrulanamayan
  adaylar eklenmedi; kimlik, ad ve yayın adresi denetiminde mükerrer oluşmadı.
- Eksik kalan Mersin FM, Radyo Simav Haber, AK Mega Radyo, EGO Radyo, Paper FM
  ile Radio M ağının dokuz ayrı yayını aynı ekleme grubuna tamamlandı.
- Önceki `newlyAdded` işaretleri kapatıldı; yalnız bu 63 kayıt yeni olarak işaretlendi.
- Büyük kaynak, küçük kaynak ve GitHub/Cloudflare kataloğu eşitlendi; iki uygulama
  kaynağı 1.6.5.35 / versionCode 76 sürümüne yükseltildi.
- Logo denetiminde varsayılan uygulama simgesine düşen kayıtlar için depoda hazır
  bulunan logo paketi yeniden aktarılacak şekilde iş akışı sağlamlaştırıldı.
- Urbana Play, Rock & Pop Paraguay, Dedikodu FM, Narlıdere FM, Grupo Centro,
  Kiss FM São Paulo, El Fin del Silencio ve Real Hardstyle Radio logoları dış
  site bağımlılığından çıkarılıp kalıcı Cloudflare logo kayıtlarına alındı.

## 7 Kasım 2026 — 19 yeni radyo ve sürüm kuralı

- Canlı yayınları doğrulanan 19 istasyon eklendi: Radyo Ki 94.9, Radyo Güneş
  94.8, Narlıdere FM, Çatalca FM Huzur City, Dedikodu FM, Radyo AK 92.7,
  La Marka 90.9, Amante 96.3, Emisora Ejército, Capital Radio 1250 AM,
  Kalamary Radio Cultural, Bahia FM 88.7, 89 A Rádio Rock, Tropical FM 107.9,
  Band FM 96.1, Kiss FM São Paulo, FM O Dia 100.5, Rádio Livre AM ve Planeta
  Reggae. Katalog toplamı 1426 oldu.
- Önceki `newlyAdded` işaretleri kapatıldı; yalnız bu 19 istasyon yeni olarak
  işaretlendi. Haber ağırlıklı Radyo Haber, din ağırlıklı Feliz FM ve Radio
  Fantástica Online ile radyo yayını doğrulanmayan Record/R7 eklenmedi.
- Yeni radyo eklemesinde sürüm artırma kalıcı kural olarak kaydedildi. Büyük ve
  küçük kaynak 1.6.5.34 / versionCode 75 sürümünde eşitlendi.
- Büyük kaynak, küçük kaynak ve GitHub/Cloudflare katalogları eşitlendi.

## 5 Kasım 2026 — Eksik kalan beş radyo tamamlandı

- Önceki grupta yanlışlıkla dışarıda bırakılan 972' Costa Brava, Boa FM 94.1,
  Radio San Rafael 92.5, Grupo Centro ve Radyo Öğüt 102.1 resmî sayfalarındaki
  oynatıcılardan alınan yayın ve logo bilgileriyle eklendi.
- Önceki 45 yeni radyo aynı grubun parçası olarak korundu; `newlyAdded: true`
  sayısı 50, toplam katalog sayısı 1407 oldu.
- Büyük kaynak, küçük kaynak ve GitHub/Cloudflare `stations.json` dosyaları
  eşitlendi; mükerrer kimlik veya yayın adresi oluşmadı.

## 4 Kasım 2026 — 972 Costa Brava sonrası aday grubu

- Kullanıcının 972 Costa Brava bağlantısından sonra verdiği adayların tamamı yeniden denetlendi; canlı sesi doğrulanan 45 radyo eklendi ve katalog toplamı 1402 oldu.
- Radio Monte Carlo ailesinin 23 tematik web radyosu ve Yellow Radio ailesinin 3 ayrı yayını kendi adları ve farklı yayın adresleriyle eklendi.
- Önceki `newlyAdded` işaretleri kapatıldı; yalnız bu 45 radyo yeni olarak işaretlendi.
- 972 Costa Brava, Boa FM 94.1, Grupo Centro ve Radyo Öğüt için güvenilir çalışan doğrudan yayın doğrulanamadığından eklenmedi. Din temalı Radio San Rafael katalog politikasına göre alınmadı. Katalogda zaten bulunan Newroz Web FM mükerrer oluşturulmadan korundu.
- Büyük kaynak, küçük kaynak ve GitHub/Cloudflare katalogları eşitlendi; sürüm numaraları değiştirilmedi.

## 1 Kasım 2026 — Haftalık radyo grubu

- Yayınları resmî oynatıcılardan doğrulanan 7 radyo eklendi: Saint FM, Radio del Golfo, VisiOnAir Radio, Radio X 96.8, Radyo Dönence 724, RUWAVE 94 FM ve Radyo Horoz 105.0.
- Önceki `newlyAdded` işaretleri kapatıldı; yalnız bu 7 radyo yeni olarak işaretlendi. Katalog toplamı 1357 oldu.
- Katalogda zaten bulunan Radyo Renk Antakya'ya resmî web sitesi ve ayrıntılı konum eklendi. Radyo Desibel 94.0 mevcut kaydı korundu; mükerrer oluşturulmadı.
- Büyük kaynak, küçük kaynak ve GitHub/Cloudflare katalogları eşitlendi; kimlik veya ana yayın adresi mükerreri oluşmadı.

## 1 Kasım 2026 — WAO çevresindeki yeni radyo grubu

- Canlı yayın kimliği doğrulanan 18 radyo eklendi: WETA VivaLaVoce, Radio Mega 1700, Radio Télé Éclair, Disco 106.1 FM, Radio Guarachita, Sentido 89.3 FM, WAO 89.1 FM, Newroz Web FM, Esinti FM, Hınıslı Sanatçılar, Radyo Kalbim, Radyo Çetin 102.5, Radyo Black, Radyo Dengê Kurdî, Cristian Mixtape, Radyo Hiraş 90.8, SesFM.Net ve Radyo Tuz Gölü 104.1.
- Önceki `newlyAdded` işaretleri kapatıldı; yalnız bu 18 radyo yeni olarak işaretlendi. Katalog toplamı 1350 oldu.
- Radyo Tuz Gölü'nün resmî web oynatıcısındaki güncel yayın adresi doğrudan doğrulandı. La Rocka ve Slow FM yayın kimliği doğrulanamadığından eklenmedi.

## 31 Ekim 2026 — Yeni uluslararası radyo grubu

- Canlı yayın ve logo denetimini geçen 24 radyo eklendi; katalog 1319 kayda çıktı. Son grupta Radio Plus Mauritius ailesi, Rádio Nova Era, Meowchanica Cosmic Cafe Radio, Actitud 100.9, Cadena Roja, Teletica Radio 91.5 ve FieraMix ailesinin ayrı yayınları bulunuyor.
- Önceki `newlyAdded` işaretleri kapatıldı; yalnız bu 24 radyo Yeni Eklenenler bölümünde kalıyor.
- Radio Paradise ana kanalının adı `Main Mix` olarak netleştirildi; aynı World/Etc yayınını yineleyen eski düşük bit hızlı kayıt kaldırıldı.
- Yayını doğrulanamayan Radio Viva, Radio Punto ve Exa Guatemala; çevrimdışı Exclusive Radio ile din temalı Solo Música Cristiana eklenmedi.

## 31 Ekim 2026 — Yeni Eklenenler filtresi düzeltmesi

- Eski katalog eklemelerinden kalan 460 adet `newlyAdded` işareti kapatıldı. Yeni Eklenenler sekmesi yalnızca son eklenen 13 radyoyu gösterecek şekilde katalog ve APK içi yedek liste birlikte güncellendi.
- Tekrar yaşanmaması için kaynak kodundaki sabit radyo adları kaldırıldı; Yeni Eklenenler sekmesinin tek kaynağı artık katalogdaki `newlyAdded` alanıdır.
- Radyo kayıtları, yayın adresleri, logolar ve uygulama sürüm numaraları değiştirilmedi.

## 30 Ekim 2026 — ROCK ANTENNE ailesi ve son logo düzeltmeleri

- Canlı yayınları, resmî sayfaları ve logoları doğrulanan 13 radyo eklendi: YleX, Roll FM, Radio Boofi, Radio Boofi Classic, ABC Jazz, Triple R 102.7FM, Golden Days Radio, Radio Furgoncino, Khaos FM, Andromeda FM, KPaX Radio, Swing Latinos FM ve Radio Maspalomas. Kimlik ve yayın adresi denetiminde mükerrer bulunmadı; katalog 1296 kayda çıktı.
- Katalogda zaten bulunan Country Bylgjan mükerrer eklenmedi. Çalışan mevcut MP3 ana yayını korundu; resmî Vísir AAC yayını yedek olarak ve kullanıcının verdiği resmî kanal sayfası web adresi olarak eklendi.
- ROCK ANTENNE ailesindeki 30 kaydın tamamı denetlendi. Google logosu, genel favicon veya dış site görseli kullanan kayıtlar; her kanalın resmî 1000×1000 kapağının kalıcı Cloudflare kopyasına bağlandı. Kanal adları ve yayın adresleri değiştirilmedi.
- Sezen Radyo logosu kalıcı Cloudflare dosyasına alındı; Totally Radio ailesinin işaret ettiği eksik ortak logo dosyası tamamlandı.
- Radyo Talya'nın küçük faviconu, marka kimliği korunarak hazırlanmış yüksek çözünürlüklü sürümle değiştirildi.
- TRD 1 ve TRD 1 Ekstra'nın kayıtlı yayın alan adı çözülmediği ve resmî dinleme bağlantıları da çalışmadığı için kayıtlar silinmeden `enabled: false` yapıldı. Çalışan resmî yayın bulunursa geri açılabilir.
- Katalog 1296 kayda çıktı; tam ad, kimlik ve ana yayın adresi denetiminde mükerrer bulunmadı.

## 29 Ekim 2026 — Küçük ve bulanık yerel radyo logoları

- `Radyo Barış 103.0`, `Radyo Hür 105.5` ve `Radyo Karacadağ 88.0` logoları marka kimliği ve yazıları korunarak yüksek çözünürlükte netleştirildi; gereksiz boşluklar azaltılıp küçük kartlarda okunabilir hale getirildi. Kanal ve yayın bilgileri değiştirilmedi.

## 29 Ekim 2026 — NRG/NRJ logo düzeltmeleri

- Favicon adresi nedeniyle bozuk görünen `NRG Homeoffice`, `NRJ Belgique` ve `NRJ+ (Belgique)` logoları resmî kanal görsellerinin kalıcı Cloudflare kopyalarıyla değiştirildi. Radyo listesi ve yayın adresleri değiştirilmedi.

## 29 Ekim 2026 — Körfez FM logosu yeniden yüklendi

- Katalogdaki adresi korunarak, Cloudflare logo paketinde eksik olduğu belirlenen `Körfez FM 91.1` görseli büyük ana kaynaktaki sağlam kopyadan yeniden hazırlandı. Kanal ve yayın bilgileri değiştirilmedi.

## 29 Ekim 2026 — Arazaman devre dışı bırakıldı

- Kullanıcının uzun süredir çalışmadığı bildirimi üzerine Arazaman yayını tekrar kontrol edildi. Resmî istasyon sayfası mevcut olsa da doğrudan yayın bağlantısı art arda zaman aşımına uğradı. Kayıt geri döndürülebilir biçimde katalogda `enabled: false` yapıldı ve büyük kaynağın gömülü listesinden çıkarıldı; diğer radyolara dokunulmadı.

## 28 Ekim 2026 — Logo bağlantısı düzeltmeleri

- Kanal listesi ve yayın adresleri değiştirilmeden 7 kaydın sorunlu dış logo bağlantısı gerçek marka görsellerinin Cloudflare kopyalarıyla değiştirildi: JOE (2), Qmusic (4) ve NRJ Russia (1).
- Bağlantısı reddedilen ve logosu görünmeyen eski `Radyo Eylül` mükerrer kaydı kaldırıldı. Yayını çalışan ve resmî logosu erişilebilir olan `Radyo Eylül 99.1` korundu.
- Ekran görüntülerinde görünmeyen veya bulanık olduğu doğrulanan 61 logo kaydı, kanal ve yayın bilgileri değiştirilmeden düzeltildi: BillyBoy340 ailesi (6), Deepinradio (1), 100Hitz (6), 181.FM (47) ve Rock Melodic Radio (1). Gerçek marka görselleri Cloudflare için kalıcı ve yüksek kaliteli dosyalara dönüştürüldü.

## 27 Ekim 2026 — Logo nedeniyle elenen adayların yeniden denetimi

- Eski veya erişilemeyen logo adresleri nedeniyle elenen kayıtlar resmî sayfalarından yeniden incelendi. Güncel logoları bulunup yayınları iki ayrı turda kararlı çalışan 94 radyo eklendi; katalog 1190 kayıttan 1284 kayda çıktı.
- NRJ New Hits Friday, NRJ Paris ve NRJ TIKTOK kararsız kaldığı için; Radyo Hayat ile Akdeniz Türkü FM ise doğrulanabilir resmî kimlik bilgileri bulunamadığı için eklenmedi.

## 25 Ekim 2026 — Yeni doğrulanmış radyolar

- Ayrı sohbette hazırlanmış 427 aday, korunmuş 1008 kanallık ana listeye karşı denetlendi. Yayın, resmî web/logo, zorunlu alan, din/haber politikası ve mükerrerlik kontrollerini geçen 182 kanal eklendi. MP3/AAC ve bit hızı kopyaları tek kayıtta ana/yedek yayın olarak birleştirildi. Eklemeler arasında 47 adet 181.FM, 25 Rock Antenne, 10 FluxFM, 8 100Hitz, 7 FFH, 18 Capital, 8 NRJ, 6 JOE, 6 Radio 88.6 ve 5 Metal ON kanalı bulunuyor.
- Radio Caprice ağından iki ayrı kanal eklendi: Hard / Heavy Rock ve Heavy Metal. Her kanal kendi resmî sayfasına ve doğrulanmış 320 kbps yayınına bağlandı; Hard / Heavy Rock için çalışan 48 kbps yedek yayın da kaydedildi.
- 95.7 The Hog (WHOG); resmî 64 kbps AAC yayını, Daytona Beach/Florida konumu, klasik rock içeriği, 95.7 FM frekansı ve resmî oynatıcı logosuyla eklendi.
- Rock Melodic Radio; resmî 320 kbps MP3 yayını, Atina/Yunanistan konumu, AOR-melodic rock-hard rock içeriği, resmî sitesi ve görseliyle eklendi.
- BillyBoy340 ağındaki altı müzik kanalı (Merengue Clasicos, Romance, INFINITY Radio, ZONA URBANA, HIT PLAY ve TIMELESS RADIO), kendi adları ve doğrulanan 128 kbps MP3 yayınlarıyla eklendi. Din/inanç odaklı Fe y Esperanza, katalog politikası gereği eklenmedi.
- Radio Anatolia; resmî Live365 192 kbps MP3 yayını, Türkçe pop içeriği, resmî sitesi ve logosuyla eklendi.
- Volcano FM; çalışan kalıcı Zeno MP3 yayını, Ibarra/Ekvador konumu, rock-metal içeriği, resmî sitesi ve doğrulanmış logosuyla eklendi.
- 0N Radio ağının resmî sitesinde ayrı yayın olarak sunulan 47 eksik tematik kanal kendi kanal adı, MP3/AAC adresleri ve ayrı logolarıyla eklendi. Daha önce bulunan dokuz 0N kaydı mükerrer oluşturulmadan korundu; böylece ana kanal dâhil 56 ayrı 0N kanalı katalogda yer aldı.
- 0N Radio ana kanalı; resmî 128 kbps MP3 yayını, AAC yedeği, Hof/Almanya konumu ve resmî 600×600 logosuyla eklendi. Aynı ağdan katalogda bulunan sekiz tematik kanal mükerrer oluşturulmadan korundu.
- Radio UArtes; resmî Radio.co 128 kbps MP3 yayını, Guayaquil/Ekvador konumu, resmî sitesi ve logosuyla kataloğa eklendi.
- ClásicaRock; resmî AzuraCast 128 kbps MP3 yayını, İspanya konumu, resmî sitesi ve logosuyla kataloğa eklendi.
- RadyoAura; resmî Türkçe kanalının 320 kbps MP3 yayını, İstanbul/Türkiye konumu, resmî sitesi ve logosuyla kataloğa eklendi.
- Üç yayın da ekleme öncesinde doğrudan `audio/mpeg` yanıtıyla doğrulandı; iki kaynak kataloğu senkron güncellendi.

## 22 Ekim 2026

- Android Studio'nun bazı kurulumlarda sürüm kataloğundaki eklenti takma adını
  çözememesi giderildi. Kök ve uygulama Gradle eklenti tanımları aynı AGP
  sürümü korunarak açık `com.android.application` kimliğine geçirildi.
- Kullanıcı isteğiyle kaynak sürümü bir kez artırılarak `1.6.5.27`
  (`versionCode 68`) yapıldı ve `RadiOnline_1.6.5.27_2026-10-22.zip`
  kaynak teslimi hazırlandı.
- Katalogda bulunan Tosya Cihan FM kaydı mükerrer oluşturulmadan
  tamamlandı. Tosya/Kastamonu konumu, 88.5 FM frekansı, kanal bilgi sayfası
  ve Türkçe pop ağırlıklı yayın içeriği mevcut yayın adresine eklendi.
- Fransa/Paris merkezli Size Radio kataloğa eklendi. Resmî sitenin Radiojar
  istasyon kimliğinden doğrulanan ana ve yedek yayın adresleri kaydedildi;
  kullanıcının verdiği kare plak logosu yerel görsel olarak kullanıldı.
- FM 23 Elazığ'ın yerel logosu kullanıcının verdiği kare, yüksek
  okunabilirlikli resmî marka görseliyle değiştirildi; kanal ve yayın
  bilgilerine dokunulmadı.
- Katalogda zaten bulunan Radyo Gündem kaydı mükerrer oluşturulmadan
  güncellendi. Resmî sitesi ve logosu, Çorlu/Tekirdağ konumu ile 92.8 FM
  frekansı eklendi; sitede çalışan mevcut yayın adresi korundu.
- Radyo FEF 101.5 kataloğa eklendi. Resmî sitedeki canlı oynatıcının
  kullandığı 9306 numaralı yayın, yerel logo, Milas/Muğla konumu ve
  frekans bilgisi kaydedildi; mevcut katalogda mükerrer kanal oluşturulmadı.
- İşleyen FM 96.6 kataloğa eklendi. Sayfadaki oynatıcıdan doğrulanan
  `live.radyositesihazir.com/8060/stream` yayını, Ankara konumu, frekansı ve
  istasyon logosu kaydedildi; mevcut katalogda aynı kanal bulunmadığı doğrulandı.
- Katalogda zaten bulunan `Radyo Slayt` kaydı mükerrer oluşturulmadan
  güncellendi. Resmî sitesi ve logosu eklendi; resmî oynatıcıyla eşleşen
  mevcut `live.radyo.in/8050/stream` yayın adresi korundu.
- Radyo Eylül'ün resmî sitesindeki oynatıcı doğrulandı. Sakarya 99.1 MHz
  kaydı; resmî `anadolu.liderhost.com.tr/8036/stream` yayını, sitesi ve
  512×512 yerel logosuyla kataloğa eklendi.
- TV Box ana ekranındaki canlı yayın durum alanı liste sayacından ayrıldı.
  Tüm Radyolar, Favoriler, yazılı arama veya sesli arama seçildiğinde
  `CANLI • ANA YAYIN` / `CANLI • YEDEK YAYIN` bilgisi artık kanal sayısıyla
  ezilmiyor.
- TV Box ana ekranı artık katalog yüklendikten sonra Favoriler bölümüyle
  açılıyor. Cihazda hiç favori yoksa Tüm Radyolar listesine geri dönülüyor.
- TV Box oynatma alanına canlı durum rozetinden bağımsız bağlantı
  kalitesi satırı eklendi. Oynatıcının hazırlanma ve yeniden tamponlama
  durumuna göre Bağlanıyor, İyi, Orta veya Zayıf bilgisi; akış sağlıyorsa
  codec, bitrate, örnekleme ve kanal bilgisi gösteriliyor.

Başlangıç: RadiOnline_1.6.5.24_2026-10-16.zip

Paketlendi: RadiOnline_1.6.5.25_2026-10-16.zip

Son paket: RadiOnline_1.6.5.27_2026-10-22.zip (`versionCode 68`)

## Görsel ve bakım özellikleri

- Ayarlar'a, bütün istasyon logolarını eşit çerçevede gösteren ayrı `Logo Denetimi` ekranı eklendi.
- Telefon ve TV Box oynatıcısına ana/yedek yayın durum göstergesi eklendi.
- Oynatıcı arka plan gölgesinin yerel radyo logosundan güvenli koyu renk üretmesi eklendi; Görüntü Ayarları'ndan kapatılabilir.
- TV Box'ta yayın çalarken 90 saniye işlem yapılmazsa saat, büyük logo, radyo/şarkı ve favori-yayın durumunu gösteren tam ekran mod eklendi. Herhangi bir kumanda tuşuyla kapanır ve ayarlardan devre dışı bırakılabilir.
- Radyo listesi, oynatma sırası, Android Auto kataloğu, sürüm ve Son Eklenenler değiştirilmedi.

## 16 Ekim 2026

- Akdeniz Türkü FM ile Arabesk FM'in canlı sunucu kimlikleri karşılaştırıldı.
  Farklı görünen iki adresin de `ARABESK FM` adlı aynı 64 kbps AAC+ yayınına
  bağlandığı doğrulandı. Akdeniz Türkü FM'in eski alan adı çözülmüyor ve bilinen
  alternatif yayını cevap vermiyor. Yanlış mükerrer kayıt gömülü katalogdan ve
  `stations.json` dosyasından kaldırıldı; doğrulanmış ayrı yayın bulunana kadar
  uzak katalogdan aynı adla geri eklenmesi engellendi. Arabesk FM korundu.
- Telefon ve tablette çift görünen `Can Radyo 93.3` incelendi. Referans katalogdaki
  `İzmir Radyo Can` kaydının aynı 3124 numaralı yayını kullanan eski ad kopyası
  olduğu belirlendi. Eski kopya kaldırıldı; `Can Radyo`, `Can Radyo 93.3`,
  `Can Radyo İzmir` ve `İzmir Radyo Can` adları bütün katalog yollarında aynı
  istasyon kimliğine bağlandı. Resmî site ve yerel logolu `Can Radyo 93.3` korundu.
- Edirne Radyo SU 92.2'nin bozuk favicon logosu kaldırıldı ve kullanıcının verdiği
  logo yerel kaynağa bağlandı. Eşleme tam istasyon adına yapıldı; ayrı istasyon olan
  Ankara Radyo SU kaydı ve logosu değiştirilmedi.
# 2026-10-16 — Ülke/şehir bilgisinin boş kalması

- Telefon, tablet ve TV Box'ın ortak kullandığı `StationInfoResolver` içindeki konum çözümleme düzeltildi.
- Eski katalogdan gelen `Ulusal`, `Yurtdışı`, `Çevrimiçi` ve `İnternet Radyosu` sınıflandırmaları artık doğrudan konum gibi gösterilmiyor; güvenilir ad/alan adı bilgisiyle ülkeye dönüştürülüyor.
- `Ulusal` istasyonlar şehir adı istasyon isminden bulunamıyorsa `Türkiye` olarak işaretleniyor.
- Ülke tablosuna İzlanda, Slovakya, Kazakistan, Bosna-Hersek, Trinidad ve Tobago, Şili, Dominik Cumhuriyeti, Küba, Malta, Azerbaycan, Güney Kore, Fas ve KKTC eklendi.
- TV Box'ta şehir bilinmediği halde ülke biliniyorsa bayrağın altındaki satır artık gizlenmiyor; ülke adını gösteriyor.
- Derleme denetimi: `compileDebugKotlin` başarılı.

# 2026-10-16 — Kozan FM logosu

- Kullanıcının verdiği 512 × 512 Kozan FM 90.00 logosu uygulamaya yerel kaynak olarak eklendi.
- `Kozan FM` ve aynı yayının katalogdaki `Adana Kozan FM` adı tek yerel logoya bağlandı.
- Eski uzaktan logo bağlantısı kaldırıldı; telefon, tablet, TV Box ve Android Auto aynı gömülü logoyu kullanıyor.

# 2026-10-16 — Yol Arkadaşım logosu

- Kullanıcının verdiği Yol Arkadaşım / Castrol görseli yerel logo olarak eklendi.
- Ana kayıt ve katalogdaki ad varyasyonu aynı gömülü logoya bağlandı; eski uzaktan logo devreden çıkarıldı.
- Telefon, tablet, TV Box ve Android Auto aynı logo kaynağını kullanıyor.


- Yol Arkadaşım görselindeki geniş beyaz boşluk azaltıldı ve logo kare alanda daha büyük görünecek şekilde yeniden çerçevelendi.

# 2026-10-17 — Mükerrer ve logo denetimi

- Radyo Deva/Adana, Radyo Aktif Bursa/92.6, Radyo 16/Bursa, Mercan FM/101.5,
  Mega RD/Mega Radyo İskenderun ve Radio Ava/104.4 ad varyasyonları ortak
  istasyon kimliğine bağlandı. Kütahya Radyo Aktif ile Bursa Radyo Aktif ayrı
  istasyon olarak korundu.
- Kocaeli Radyo Extra ile Tokat Radyo Extra'nın yayın adresleri farklı olduğu
  için birleştirilmedi; ayrı istasyon olarak korundu.
- Kullanıcının verdiği Radio La Belle Aventure logosu yerel kaynağa
  bağlandı. Playdanceradio adı mevcut gerçek yerel logosuna eşlendi.
- Radyo Hür, Radyo Kafses, Huzur Radyo, Mersin FM, Pink Radio, Radio Vaterland,
  Radyo Antalya ve Kütahya Radyo Aktif'in geniş/küçük logoları marka korunarak
  ortak 512×512 açık zeminli çerçeveye alındı.
- Radyo Evin, Radio Nova Bulgaria, Rádio Studio Flashback, pmr.lt, Ibiza X Radio,
  İmaj FM Erzurum, Ostim Radyo, Polis Radyosu, Öncü Radyo ve Radyo AK için
  ağ logosu yerine mevcut kaliteli yerel logo zorunlu kılındı.
- Logo Denetimi ekranının başlığına sistem çubuğu güvenli alanı eklendi;
  başlık diğer ayar ekranlarıyla aynı dikey hizaya getirildi.
- Arka plan oynatması denetlendi: oynatıcı ağ uyandırma modu, kalıcı medya
  bildirimi ve `START_STICKY` servisle çalışıyor; Activity arka plana geçince
  yayını durduran bir çağrı bulunmadı.
- Android kaynak işleme ve `compileDebugKotlin` denetimi başarıyla tamamlandı.
- Radyo Hisar'ın 981×859 resmî site logosu alındı, uygulamaya yerel
  kaynak olarak eklendi ve uzak katalog görselinin yerine sabitlendi.
- Radyo Çınar'ın gerçek 102.1 marka logosu yerel kaynağa alındı ve
  katalogdaki bozuk uzak görselin yerine sabitlendi.
- Power FM/PowerTürk kanal ailesi, Mercan FM ad varyasyonları ve Radio Ava ad
  varyasyonları mevcut gerçek yerel logolarına zorunlu olarak bağlandı. Uzak
  katalog artık bu logoları farklı boyut veya kalitedeki görsellerle ezemiyor.
- Aydın Radyo Flaş/Radyo Flas, NRT FM Nizip ve Mood Rock mevcut gerçek yerel
  logolarına sabitlendi.
- Yalnızca uzak katalog logosu bulunan sorunlu kayıtlar için ortak logo sunumu
  iyileştirildi: sekiz dp güvenli boşluk ve açık zemin uygulanıyor. Bu sayede
  kenara dayanan, kırpılan veya koyu temada kaybolan logo davranışı telefon,
  tablet, TV Box ve Android Auto'nun ortak logo zincirinde giderildi.
- Son değişikliklerden sonra `compileDebugKotlin` başarıyla tamamlandı.
- Kullanıcının verdiği Radyo Fon Malatya 101.0 logosu kalite korunarak
  512×512 yerel kaynağa dönüştürüldü ve istasyon kaydına sabitlendi.
- Kullanıcının verdiği 512×512 General FM 98.7 logosu yerel kaynağa
  eklendi; `General FM` ve `General FM 98.7` adları aynı logoya bağlandı.
- Kullanıcının verdiği Radyo Akademi görseli, ana marka ve slogan korunarak
  sol ağırlı kare kadraja alındı, 512×512 yerel logoya dönüştürüldü ve
  yalnızca `Radyo Akademi` kaydına bağlandı.
- Kullanıcının verdiği Radio Veronika logosu yüksek kaliteli ölçekleme ile
  512×512 yerel kaynağa dönüştürüldü ve Bulgaristan `Radio Veronika`
  kaydına sabitlendi.
- Kullanıcının verdiği yatay Radyo 49 logosu kırpılmadan, marka kırmızısı
  ile tamamlanan 512×512 kare alana yerleştirildi; Muş Radyo 49 ad
  varyasyonları aynı yerel logoya bağlandı.
- Kullanıcının verdiği 512×512 Radyo 72 92.2 FM logosu yerel kaynağa
  eklendi ve yalnızca Batman `Radyo 72` ad varyasyonlarına bağlandı.
- Kullanıcının verdiği 512×512 Radyo Ahenk logosu yerel kaynağa eklendi
  ve yalnızca `Radyo Ahenk` kaydına sabitlendi.
# 2026-10-17

- Kullanıcının sağladığı düşük çözünürlüklü gerçek marka görselleri korunarak Radyo Düet ve Dümensiz Radyo logoları temizlenip yüksek çözünürlüklü yerel varlıklara dönüştürüldü.
- İmparator FM Sakarya görselindeki iletişim satırı çıkarıldı; gerçek ana amblem netleştirilerek yerel logo eşlemesine bağlandı.
- Kullanıcının sağladığı yüksek çözünürlüklü özgün Kolaylı Radyo logosu değiştirilmeden yerel eşlemeye eklendi.
- Kral Rizeli FM'in düşük çözünürlüklü gerçek logosu, siyah-altın marka yapısı korunarak temizlendi ve yerel eşlemeye bağlandı.
- Kullanıcının sağladığı özgün KU Radyo logosu yerel varlığa eklendi ve ad yazım varyantlarıyla eşlendi.
- Katalogdaki gerçek fakat düşük çözünürlüklü Mavi Nokta FM logosu özgün daire, renk ve yazı düzeni korunarak netleştirildi ve yerel eşlemeye bağlandı.
- Mega Radyo İskenderun'un düşük çözünürlüklü gerçek 97.7 FM logosu marka yapısı korunarak netleştirildi; Mega RD adı da aynı logoya bağlandı.
- Kullanıcının sağladığı yüksek çözünürlüklü Merkez FM Samsun 88.4 logosu özgün haliyle yerel eşlemeye eklendi.
- Moda FM Ünye'nin düşük çözünürlüklü gerçek logosu özgün kırmızı amblem ve yazı düzeni korunarak netleştirildi.
- Kullanıcının sağladığı yüksek çözünürlüklü Nevşehir Radyo Mega 100.5 logosu değiştirilmeden yerel eşlemeye eklendi.
- Nurs FM 106.6'nın düşük çözünürlüklü gerçek logosu; kalp, kulaklık, frekans ve slogan korunarak netleştirildi ve yerel eşlemeye bağlandı.
- Örnek Radyo Muğla 97.7'nin düşük çözünürlüklü gerçek logosu, ekran görüntüsü çerçevesinden arındırılıp marka yapısı korunarak netleştirildi.
- Radyo Çetin 102.5'in düşük çözünürlüklü gerçek logosu; turkuaz-mor renkleri, notaları, yazısı ve frekansı korunarak netleştirildi.

# 2026-10-18

- Radyo Energy İstanbul ve Radyo Diyalog logoları, kullanıcı görsellerindeki gerçek marka yapısı korunarak netleştirildi ve yerel eşlemeye bağlandı.
- İki ayrı Extra kaydı karıştırılmadan ayrıldı: `Radyo Extra` Kocaeli logosuna, `Radyo Extra Tokat` ise kullanıcının belirttiği 90.5 Radyo Exfra logosuna bağlandı.
- Kocaeli `Radyo Extra` kaydının yanlışlıkla Süper 2 çalan yayın adresi kaldırıldı; istasyonun yayımladığı resmi `dinle.radyoextra.com.tr/mp3/1/` akışına ve resmi sitesine bağlandı. Tokat kaydının ayrı resmi akışı korunmuştur.
- Sekiz yeni yabancı istasyon, doğrulanmış doğrudan akışları, resmî siteleri, özgün logo adresleri ve ülke/şehir bilgileriyle eklendi: Birmingham Mountain Radio, Oyente Stereo, Classic Country 104.9, Radio Woodstock, GDRadio.net, Radio Zvezda, Bassdrive ve Rock The Bones Radio.
- `KRAKØN Radio` zaten katalogda bulunduğu için mükerrer eklenmedi. P66 Garage / Action60s Live365 akışı Türkiye bağlantısında 401 verdiği için çalışmayan kayıt oluşturulmadı.
- Kaynak paket sürümü kullanıcı isteğiyle bir kez artırılarak `1.6.5.26` (`versionCode 67`) yapıldı ve `RadiOnline_1.6.5.26_2026-10-18.zip` teslimi hazırlandı.



## 25 Ekim 2026 — 1.6.5.28 / versionCode 69

- Kaynak paketi için sürüm bir kez `1.6.5.28` (`versionCode 69`) yapıldı.
- `Son Eklenenler` listesi bu güncel katalog eklemesindeki üç istasyona indirildi: Havin FM, Rock The Bones Radio ve PureRock.US. RTB'nin diğer yayınları tüm istasyonlar listesinde kalır.
- Uzak katalogdaki `newlyAdded` alanı uygulama modeline eklendi; yeni yayınlar ileride APK değişikliği olmadan bu işaretle Son Eklenenler'e alınabilir (bu desteği içeren APK bir kez yayımlanmalıdır).
- Android TV tam ekran bekleme görünümü artık erişilebilir albüm kapağı ve istasyon logosunu 15 saniyede bir dönüşümlü gösterir. Yayın şarkı metadata'sı sağlamıyorsa veya kapak bulunamazsa mevcut kanal logosu gösterilir.
- Kaynak derleme denemesi bu ortamda Gradle eklentisi `org.gradle.toolchains.foojay-resolver-convention:1.0.0` indirilemediği için yapılandırma aşamasında durdu; APK üretilmedi.


Son kaynak paketi: RadiOnline_1.6.5.28_2026-10-25.zip (`versionCode 69`)

# 1 Kasım 2026

- Doğrudan yayınları yeniden doğrulanan 13 istasyon eklendi: Coastiva Radio,
  Falklands Radio, FM 105, Haragano FM, La ON Radio, Nativa FM Pucón, Nueva Q,
  Rádio 102 FM Itaperuna, Rádio 80FM, Radio Horizontes Sucre, Radiolina Trapani,
  RF101 ve SunCity 104.9 FM.
- Önceki `newlyAdded` işaretleri kapatıldı; yalnız bu 13 istasyon yeni olarak
  işaretlendi. Katalog toplamı 1332 oldu.
- Büyük kaynak, küçük kaynak ve GitHub/Cloudflare katalogları eşitlendi;
  mükerrer kimlik veya yayın adresi oluşmadı.
- ESDES Radio logo erişimi reddedildiği, Kool 97 FM yayını 401 döndürdüğü için
  hatalı kayıt oluşturmamak adına bu gruba alınmadı.
# 15 Aralık 2026 — Kalbe Dokunan Şarkılar

- Kalbe Dokunan Şarkılar; resmî siteden doğrulanan 128 kbps MP3 yayın,
  resmî kare logo, Fatih/İstanbul konumu ve içerik bilgileriyle eklendi.
- Önceki beş yeni işareti kapatıldı; yalnız bu kayıt `newlyAdded: true` bırakıldı.
  Katalog toplamı 1782 oldu. Commit, push ve pull yapılmadı.

# 19 Aralık 2026 — Sessiz yayın sağlık raporu

- Yayınların otomatik kontrol aralığı 20 dakika olarak korundu.
- E-posta raporu ve e-posta için eklenen iş akışı kaldırıldı.
- `GUNLUK_YAYIN_RAPORU.md`; şu anda çalışmayan radyoları ve son 24 saatte
  yeniden çalışmaya başlayanları otomatik gösterecek şekilde eklendi.
- Uygulamaya, telefona veya e-postaya bildirim gönderilmez.


## 23 Aralık 2026 — Trend Ankara’dan Kent Deha’ya dokuz yeni radyo

- Trend Ankara, Radyo Ankara 106.7, Radio One 90.5, Sev Radyo 100.5, Bursa Olay FM 90.5, Radyo BRO 91.8, Radio Port 105.3, Tekirdağ Armoni FM 103.5 ve Kent Deha Radyo 103.5; doğrulanmış doğrudan yayınları, konumları, frekansları ve gerçek logolarıyla kataloğa eklendi.
- İstanbul FM ve ERT Radio 80s katalogda zaten bulunduğundan mükerrer kayıt oluşturulmadı. Önceki Yeni Eklenenler işaretleri kapatıldı; yalnız bu dokuz yeni kayıt işaretlendi. Sürüm değiştirilmedi, APK veya ZIP hazırlanmadı.
