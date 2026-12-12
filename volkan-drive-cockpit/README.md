# volkanhocam hizliokumak.com (Volkan Drive Cockpit) — Aşama 12

Özel kullanım için Android uygulaması (Kotlin / Jetpack Compose). Veriler yalnızca cihazda tutulur; sunucu yoktur.

## DÜRÜST DURUM
`:app` modülü bu ortamda **hiç derlenmedi ve hiçbir cihazda çalıştırılmadı** (Android SDK/Maven erişimi yok). Yalnızca saf Kotlin `:core` modülü derlendi ve **82 birim testi geçti**. İlk Android Studio derlemesinde küçük derleme hataları çıkabilir.

| Aşama | Özellik | Kod | Test durumu |
|---|---|---|---|
| 3 | GPS hız göstergesi (5 tasarım, 5 tema) | yazıldı | çekirdek testli; cihazda denenmedi |
| 4 | Yolculuk/km kaydı (ön plan servisi) | yazıldı | çekirdek testli; cihazda denenmedi |
| 5 | İstatistikler | yazıldı | çekirdek testli; cihazda denenmedi |
| 6 | VOLKAN AI sesli komut (butonla, tek cümle) | yazıldı | ayrıştırıcı testli (60); ses tanıma cihazda denenmedi |
| 7 | Müzik (medya tuşu, Spotify/YT Music açma) | yazıldı | cihazda denenmedi; sonuç doğrulanamaz |
| 8 | Navigasyon (Google Maps'e devir) | yazıldı | cihazda denenmedi; ETA okunamaz |
| 9 | OBD2 (ELM327, Bluetooth Klasik) | yazıldı | ayrıştırıcı testli; gerçek araçta denenmedi |
| 10 | Yakıt, bakım, tahmini km, CSV/PDF | yazıldı | hesaplar testli; ekranlar denenmedi |
| 11 | Android Auto özet ekranı | yazıldı | yalnızca DHU/geliştirici modu; denenmedi |
| 12 | Bağlantı, test planı, CI iş akışı | yazıldı | bağımsız ajan incelemesi yapılamadı (limit); kendi elle incelemem yapıldı |

Ücretli/Pro altyapısı uyuyor (`PlanConfig.PRO_ENFORCED_FROM_EPOCH_MS = null`), her şey açık.

## Derleme
Android Studio (Ladybug+) ile klasörü açın, Gradle sync, çalıştırın. Ya da GitHub'a yükleyip Actions > "Android debug APK" çalıştırın (`.github/workflows/android.yml`).

Belgeler: `docs/MIMARI.md`, `docs/IZINLER.md`, `docs/TEST_PLANI.md`, `docs/ANDROID_AUTO.md`.
