package com.hizliokumak.volkandrive.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.hizliokumak.volkandrive.R

private val HOME_ENTRIES: List<Pair<Screen, Int>> = listOf(
    Screen.TRIPS to R.string.home_open_trips,
    Screen.STATS to R.string.home_open_stats,
    Screen.ASSISTANT to R.string.home_open_assistant,
    Screen.MUSIC to R.string.home_open_music,
    Screen.NAVIGATION to R.string.home_open_navigation,
    Screen.OBD to R.string.home_open_obd,
    Screen.FUEL to R.string.home_open_fuel,
    Screen.MAINTENANCE to R.string.home_open_maintenance,
    Screen.REPORTS to R.string.home_open_reports,
)

/**
 * Ana ekran: yalnızca temel + özellik haritası. Hiçbir özellik çalışıyormuş gibi gösterilmez.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    state: UiState.Ready,
    onOpen: (Screen) -> Unit,
    onEraseData: () -> Unit,
) {
    var confirmErase by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) },
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(stringResource(R.string.tagline), style = MaterialTheme.typography.labelLarge)
                        Text(stringResource(R.string.home_banner_title), style = MaterialTheme.typography.titleMedium)
                        Text(stringResource(R.string.home_banner_body), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            item {
                Button(onClick = { onOpen(Screen.SPEEDOMETER) }, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.home_open_speed))
                }
            }
            items(HOME_ENTRIES, key = { it.first.name }) { (target, labelRes) ->
                OutlinedButton(onClick = { onOpen(target) }, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(labelRes))
                }
            }
            item {
                Text(
                    text = stringResource(R.string.home_trips_count, state.tripCount),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            item {
                Text(stringResource(R.string.home_features_title), style = MaterialTheme.typography.titleMedium)
            }
            items(state.features, key = { it.feature.name }) { row -> FeatureCard(row) }
            item {
                OutlinedButton(onClick = { confirmErase = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.erase_button))
                }
            }
        }
    }

    if (confirmErase) {
        AlertDialog(
            onDismissRequest = { confirmErase = false },
            title = { Text(stringResource(R.string.erase_title)) },
            text = { Text(stringResource(R.string.erase_body)) },
            confirmButton = {
                TextButton(onClick = {
                    confirmErase = false
                    onEraseData()
                }) { Text(stringResource(R.string.erase_confirm)) }
            },
            dismissButton = {
                TextButton(onClick = { confirmErase = false }) { Text(stringResource(R.string.erase_cancel)) }
            },
        )
    }
}

@Composable
private fun FeatureCard(row: FeatureRow) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(stringResource(row.feature.labelRes()), style = MaterialTheme.typography.bodyLarge)
                Text(
                    text = if (row.feature in IMPLEMENTED_FEATURES) {
                        stringResource(R.string.feature_ready)
                    } else {
                        stringResource(R.string.feature_stage, row.feature.stage)
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
