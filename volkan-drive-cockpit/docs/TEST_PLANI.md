# Gerçek cihaz test planı

Bu projenin `:app` kısmı hiç derlenmedi/çalıştırılmadı. Aşağıdaki listeyi sırayla uygulayın; başarısız olanı not edin.

## 0. Derleme
- [ ] Android Studio'da aç, Gradle sync, `Run`. Hata varsa tam metnini kaydedin.
- [ ] (Alternatif) GitHub'a yükleyip Actions > "Android debug APK" > Run workflow; APK'yı artifact'tan indir.

## 1. Hız göstergesi
- [ ] Konum izni isteniyor mu? Reddedince açıklama çıkıyor mu?
- [ ] Park halinde 0 gösteriyor mu? Başka bir hız göstergesi/araç göstergesiyle 40/60/90 km/sa karşılaştır (GPS tipik olarak göstergeden biraz düşük).
- [ ] 5 tasarım, 5 tema, km/sa-mph geçişi.

## 2. Yolculuk ve km
- [ ] Başlat > ekranı kapat > sür > durdur. Araç kilometre sayacıyla karşılaştır (fark %2-3 içinde mi?).
- [ ] Bildirim görünüyor, durdurunca kayboluyor mu? Uygulamayı kapatınca (son uygulamalardan) kayıt davranışı.
- [ ] GPS kapalıyken başlatma uyarısı.

## 3. İstatistikler
- [ ] Bugün/hafta/ay/yıl toplamları, grafikler, boş durum.

## 4. VOLKAN AI
- [ ] Mikrofon izni; yalnızca butona basınca dinliyor mu (mikrofon göstergesi sadece o sırada yanmalı)?
- [ ] "yolculuğu başlat", "kaç km yaptım bugün", "müziği duraklat", "Bursa'ya git", "eve git".
- [ ] Çevrimdışı dil paketi yokken sunucuya gidebileceği uyarısı görünüyor mu?

## 5. Müzik
- [ ] Spotify/YouTube Music açılıyor mu? Oynat/duraklat/sonraki medya tuşu çalışıyor mu?
- [ ] Bildirim erişimi verince çalan parça adı görünüyor mu? Vermeden de diğer işlevler çalışıyor mu?

## 6. Navigasyon
- [ ] Adres > Google Maps rota başlıyor mu; Ev/İş kayıtlı adresleri.

## 7. OBD2 (gerçek araç + ELM327 gerekir)
- [ ] Adaptörü telefonun Bluetooth ayarından eşleştir. BLUETOOTH_CONNECT izni.
- [ ] Bağlan: desteklenen parametreler listesi araçla tutarlı mı? Desteklenmeyen "--" mi?
- [ ] Rölantide devir ~700-900, soğutma suyu sıcaklığı makul mü? Sahte/BLE adaptörde hata mesajı.

## 8. Yakıt / bakım / rapor
- [ ] Gösterge km gir; yolculuk sonrası tahmin artıyor mu?
- [ ] İki depo dolu alım > L/100 km hesabı elle doğrulanıyor mu?
- [ ] Bakım kalemi ekle, "Şimdi yapıldı", durum etiketleri.
- [ ] CSV'yi Excel'de aç (Türkçe karakter, sütunlar). PDF'i aç.

## 9. Android Auto (yalnızca geliştirici testi)
- [ ] Telefonda Android Auto > Geliştirici ayarları > "Unknown sources" aç; Desktop Head Unit ile bağlan.
- [ ] Özet ekranı görünüyor mu? Uygulama POI kategorisinde listelenir; gerçek araçta görünmeyebilir.

## 10. Gizlilik
- [ ] "Verilerimi sil" tüm kayıtları (yolculuk, yakıt, bakım, ayarlar) siliyor mu?
