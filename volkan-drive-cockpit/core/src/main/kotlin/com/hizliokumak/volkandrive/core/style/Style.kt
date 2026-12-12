package com.hizliokumak.volkandrive.core.style

import com.hizliokumak.volkandrive.core.entitlement.Feature
import com.hizliokumak.volkandrive.core.speed.SpeedUnit

/** Gösterge tasarımları. Her biri hangi özellik kapısına bağlı olduğunu bilir (Free/Pro ayrımı tablodan gelir). */
enum class SpeedometerDesign(val feature: Feature) {
    CLASSIC(Feature.SPEEDOMETER_BASIC),
    DIGITAL_BAR(Feature.SPEEDOMETER_ALL_DESIGNS),
    MINIMAL(Feature.SPEEDOMETER_ALL_DESIGNS),
}

/** 5 tema. İkisi temel, üçü tüm-tema kapısındadır. */
enum class AppThemeId(val feature: Feature) {
    SPORT(Feature.THEMES_BASIC),
    DAY(Feature.THEMES_BASIC),
    NIGHT_GREEN(Feature.THEMES_ALL),
    AMBER(Feature.THEMES_ALL),
    ICE(Feature.THEMES_ALL),
}

data class UserPrefs(
    val design: SpeedometerDesign = SpeedometerDesign.CLASSIC,
    val theme: AppThemeId = AppThemeId.SPORT,
    val unit: SpeedUnit = SpeedUnit.KMH,
) {
    /** Seçili öğe kilitliyse (örn. Pro bitti) güvenli varsayılana döner; kullanıcının seçimi silinmez. */
    fun effective(isAllowed: (Feature) -> Boolean): UserPrefs = copy(
        design = if (isAllowed(design.feature)) design else SpeedometerDesign.CLASSIC,
        theme = if (isAllowed(theme.feature)) theme else AppThemeId.SPORT,
    )
}
