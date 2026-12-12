# İzinler ve Play beyanları

Aşama 4'te istenen izinler: **konum (FINE + COARSE)**, **ön plan servisi (konum türü)**, **bildirim**. Gizlilik bildirimi sürüm 3 bunu anlatır ve kullanıcıya yeniden gösterilir.

| Aşama | İzin | Neden | Kullanıcıya gösterim |
|---|---|---|---|
| 3 | ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION | Uygulama açıkken hız | Önce uygulama içi açıklama, sonra sistem izni |
| 4 | FOREGROUND_SERVICE, FOREGROUND_SERVICE_LOCATION, POST_NOTIFICATIONS | Yolculuk kaydı, kullanıcı başlatınca (Aşama 4, eklendi) | Başlat/Durdur düğmesi; Play Console'da FGS türü beyanı |
| 6 | RECORD_AUDIO | Yalnızca mikrofon düğmesine dokununca dinleme | Gizli/arka plan dinleme yok |
| 9 | BLUETOOTH_CONNECT, BLUETOOTH_SCAN (neverForLocation) | OBD2 adaptörü | Kullanıcı eşleştirmeyi başlatır |
| — | ACCESS_BACKGROUND_LOCATION | v1'de **kullanılmaz** | Gerekirse ayrı Play beyanı ve video |

Play Data Safety formu: bu sürümde veri toplanmıyor/paylaşılmıyor. Her aşamada yeniden gözden geçirilecek.

**Yayın öncesi (Play Console):** Politika > Uygulama içeriği bölümünde "Ön plan hizmeti" beyanı: tür *location*, gerekçe "kullanıcının başlattığı yolculuk kaydı", kısa bir ekran videosu. Veri güvenliği formu: konum cihazda işlenir, paylaşılmaz.
