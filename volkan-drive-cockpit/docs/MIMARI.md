# Mimari (Aşama 2)

```
:app (Android)                         :core (saf Kotlin)
 MainActivity ─ Compose ekranlar        Feature, Plan
   └ AppViewModel ──────────────────►   PlanPolicy  (özellik → plan tablosu)
        ├ SettingsRepository (DataStore) FeatureGate (izin sorusunun tek cevap yeri)
        ├ EntitlementRepository          Entitlement (Free/Trial/Pro/Founder)
        └ Room (AppDatabase, TripDao)    FounderRule
 AppContainer: elle bağımlılık kurulumu
 PlanConfig:   ücretli geçiş ayarı (şu an kapalı, özel kullanım)
```

## Kurallar

1. Hiçbir ekran/servis "bu kullanıcı Pro mu?" diye bakmaz. `FeatureGate.check(Feature, haklar, şimdi)` sorulur.
2. Plan tablosu değişince yalnızca `PlanPolicy.DEFAULT_REQUIRED` değişir.
3. Özel kullanımda `proEnforcedFromEpochMs = null`: hiçbir şey kilitli değildir ve arayüzde ücretli ifadesi yoktur.
4. Kullanıcının kendi verisi (yolculuk kayıtları, ham CSV) ödeme duvarının arkasına alınmaz.
5. Kişisel veri (konum, yolculuk, ses) cihazda kalır; sunucu yoktur. Sunucuya veri gönderen herhangi bir özellik
   ayrı ve açık rıza ekranı gerektirir.
6. Android Auto yüzeyi (Aşama 11) ayrı modül ve ayrı yayın kanalı olarak eklenecek; telefon uygulaması ondan
   bağımsız çalışır.

## Aşama planı

3 Hız göstergesi · 4 Yolculuk/km · 5 İstatistik · 6 VOLKAN AI · 7 Müzik · 8 Navigasyon (Google Haritalar'a geçiş)
· 9 OBD2 · 10 Yakıt/bakım/rapor + Play Billing · 11 Android Auto · 12 Test ve APK.
