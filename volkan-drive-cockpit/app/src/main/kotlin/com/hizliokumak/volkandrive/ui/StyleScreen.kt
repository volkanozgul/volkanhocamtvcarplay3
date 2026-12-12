package com.hizliokumak.volkandrive.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.hizliokumak.volkandrive.R
import com.hizliokumak.volkandrive.core.entitlement.Feature
import com.hizliokumak.volkandrive.core.speed.SpeedUnit
import com.hizliokumak.volkandrive.core.style.AppThemeId
import com.hizliokumak.volkandrive.core.style.SpeedometerDesign
import com.hizliokumak.volkandrive.core.style.UserPrefs

private fun SpeedometerDesign.labelRes() = when (this) {
    SpeedometerDesign.CLASSIC -> R.string.design_classic
    SpeedometerDesign.DIGITAL_BAR -> R.string.design_digital_bar
    SpeedometerDesign.MINIMAL -> R.string.design_minimal
}

private fun AppThemeId.labelRes() = when (this) {
    AppThemeId.SPORT -> R.string.theme_sport
    AppThemeId.DAY -> R.string.theme_day
    AppThemeId.NIGHT_GREEN -> R.string.theme_night_green
    AppThemeId.AMBER -> R.string.theme_amber
    AppThemeId.ICE -> R.string.theme_ice
}

private fun SpeedUnit.labelRes() = if (this == SpeedUnit.KMH) R.string.unit_kmh else R.string.unit_mph

@Composable
fun StyleScreen(
    prefs: UserPrefs,
    allowed: Set<Feature>,
    onDesign: (SpeedometerDesign) -> Unit,
    onTheme: (AppThemeId) -> Unit,
    onUnit: (SpeedUnit) -> Unit,
    onBack: () -> Unit,
) {
    Column(
        Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Text(stringResource(R.string.speed_back)) }
            Text(stringResource(R.string.style_title), style = MaterialTheme.typography.titleLarge)
        }
        Text(
            stringResource(R.string.style_safety),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Heading(R.string.style_design_title)
            SpeedometerDesign.entries.forEach { d ->
                ChoiceRow(stringResource(d.labelRes()), d == prefs.design, d.feature in allowed) { onDesign(d) }
            }
            Heading(R.string.style_theme_title)
            AppThemeId.entries.forEach { t ->
                ChoiceRow(stringResource(t.labelRes()), t == prefs.theme, t.feature in allowed) { onTheme(t) }
            }
            Heading(R.string.style_unit_title)
            SpeedUnit.entries.forEach { u ->
                ChoiceRow(stringResource(u.labelRes()), u == prefs.unit, enabled = true) { onUnit(u) }
            }
        }
    }
}

@Composable
private fun Heading(res: Int) {
    Text(
        stringResource(res),
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(top = 12.dp, bottom = 4.dp),
    )
}

@Composable
private fun ChoiceRow(label: String, selected: Boolean, enabled: Boolean, onSelect: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .selectable(selected = selected, enabled = enabled, role = Role.RadioButton, onClick = onSelect)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = null, enabled = enabled)
        Text(label, modifier = Modifier.padding(start = 12.dp), style = MaterialTheme.typography.bodyLarge)
    }
}
