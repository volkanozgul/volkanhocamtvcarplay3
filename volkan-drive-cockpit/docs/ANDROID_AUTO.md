# Android Auto durumu

- Uygulama bir `CarAppService` içerir (`auto/VolkanCarAppService.kt`): bugün/hafta/ay km gösteren sabit bir `PaneTemplate`.
- Kategori: `androidx.car.app.category.POI`. Android Auto'da "sürüş istatistiği / gösterge paneli" kategorisi yoktur; bu bir uyum ödünüdür.
- Video, oyun ve canlı güncellenen ekran yoktur. Ekran yalnızca "Yenile" ile yenilenir.
- `ALLOW_ALL_HOSTS_VALIDATOR` yalnızca testtir. Yayın için Google'ın imza izin listesi kullanılmalıdır.
- Play Store'da araç uygulaması olarak yayınlamak kategori incelemesinden geçmeyi gerektirir ve bu haliyle büyük olasılıkla uygun değildir. Özel kullanım için: Android Auto geliştirici modu + "Unknown sources" ya da Desktop Head Unit.
- Gerçek araçta ve DHU'da DENENMEMİŞTİR.
