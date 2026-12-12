package com.hizliokumak.volkandrive.ui.gauge

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hizliokumak.volkandrive.R
import com.hizliokumak.volkandrive.core.speed.GaugeMath
import com.hizliokumak.volkandrive.core.speed.SpeedUnit
import com.hizliokumak.volkandrive.core.style.SpeedometerDesign
import com.hizliokumak.volkandrive.location.SpeedUiState
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun unitLabel(unit: SpeedUnit): String =
    stringResource(if (unit == SpeedUnit.KMH) R.string.unit_kmh else R.string.unit_mph)

/** Seçilen tasarımda hızı çizer. Veri yoksa (arama/zayıf sinyal/GPS kapalı) sayı yerine "--" gösterilir. */
@Composable
fun SpeedGauge(design: SpeedometerDesign, unit: SpeedUnit, state: SpeedUiState, modifier: Modifier = Modifier) {
    val mps = (state as? SpeedUiState.Speed)?.mps
    val target = if (mps != null) GaugeMath.fraction(unit.fromMps(mps), unit.gaugeMax) else 0f
    val fraction by animateFloatAsState(targetValue = target, animationSpec = tween(350), label = "speedFraction")
    val valueText = if (mps != null) unit.displayValue(mps).toString() else stringResource(R.string.speed_none)
    val label = unitLabel(unit)

    when (design) {
        SpeedometerDesign.CLASSIC -> ClassicDial(fraction, unit, valueText, label, modifier)
        SpeedometerDesign.DIGITAL_BAR -> DigitalBar(fraction, valueText, label, modifier)
        SpeedometerDesign.MINIMAL -> MinimalReadout(valueText, label, modifier)
    }
}

@Composable
private fun ClassicDial(fraction: Float, unit: SpeedUnit, valueText: String, unitText: String, modifier: Modifier) {
    val colors = MaterialTheme.colorScheme
    val measurer = rememberTextMeasurer()
    Canvas(modifier.fillMaxSize()) {
        val side = min(size.width, size.height)
        val center = Offset(size.width / 2f, size.height / 2f)
        val stroke = side * 0.05f
        val r = side / 2f - stroke / 2f - side * 0.02f
        val topLeft = Offset(center.x - r, center.y - r)
        val arcSize = Size(2f * r, 2f * r)

        drawArc(
            color = colors.surfaceVariant,
            startAngle = GaugeMath.START_ANGLE,
            sweepAngle = GaugeMath.SWEEP_ANGLE,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = stroke, cap = StrokeCap.Round),
        )
        if (fraction > 0f) {
            drawArc(
                color = colors.primary,
                startAngle = GaugeMath.START_ANGLE,
                sweepAngle = GaugeMath.SWEEP_ANGLE * fraction,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
        }

        val tickOuter = r - stroke * 0.9f
        val tickInner = tickOuter - side * 0.03f
        val labelRadius = tickInner - side * 0.045f
        val labelStep = if (unit.gaugeMax / unit.tickStep > 14) unit.tickStep * 2 else unit.tickStep
        val labelStyle = TextStyle(color = colors.onSurfaceVariant, fontSize = (side * 0.035f).toSp())
        var v = 0
        while (v <= unit.gaugeMax) {
            val rad = Math.toRadians((GaugeMath.START_ANGLE + GaugeMath.SWEEP_ANGLE * v / unit.gaugeMax).toDouble())
            val dx = cos(rad).toFloat()
            val dy = sin(rad).toFloat()
            drawLine(
                color = colors.onSurfaceVariant,
                start = Offset(center.x + dx * tickInner, center.y + dy * tickInner),
                end = Offset(center.x + dx * tickOuter, center.y + dy * tickOuter),
                strokeWidth = side * 0.006f,
            )
            if (v % labelStep == 0) {
                val layout = measurer.measure(v.toString(), labelStyle)
                drawText(
                    layout,
                    topLeft = Offset(
                        center.x + dx * labelRadius - layout.size.width / 2f,
                        center.y + dy * labelRadius - layout.size.height / 2f,
                    ),
                )
            }
            v += unit.tickStep
        }

        // İbre
        val needleRad = Math.toRadians(GaugeMath.angleDeg(fraction).toDouble())
        val needleLen = tickInner - side * 0.01f
        drawLine(
            color = colors.onBackground,
            start = center,
            end = Offset(center.x + cos(needleRad).toFloat() * needleLen, center.y + sin(needleRad).toFloat() * needleLen),
            strokeWidth = side * 0.012f,
            cap = StrokeCap.Round,
        )
        drawCircle(color = colors.primary, radius = side * 0.035f, center = center)

        // Sayı ve birim
        val number = measurer.measure(
            valueText,
            TextStyle(color = colors.onBackground, fontSize = (side * 0.13f).toSp(), fontWeight = FontWeight.Bold),
        )
        val numberTop = center.y + r * 0.30f
        drawText(number, topLeft = Offset(center.x - number.size.width / 2f, numberTop))
        val unitLayout = measurer.measure(
            unitText,
            TextStyle(color = colors.onSurfaceVariant, fontSize = (side * 0.045f).toSp()),
        )
        drawText(unitLayout, topLeft = Offset(center.x - unitLayout.size.width / 2f, numberTop + number.size.height))
    }
}

@Composable
private fun DigitalBar(fraction: Float, valueText: String, unitText: String, modifier: Modifier) {
    val colors = MaterialTheme.colorScheme
    BoxWithConstraints(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        val fontSize = min(maxWidth.value * 0.36f, maxHeight.value * 0.40f).sp
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(valueText, fontSize = fontSize, fontWeight = FontWeight.Bold, color = colors.onBackground)
            Text(unitText, style = MaterialTheme.typography.titleLarge, color = colors.onSurfaceVariant)
            val segments = 30
            val lit = (fraction * segments).roundToInt()
            Canvas(Modifier.fillMaxWidth().height(36.dp)) {
                val gap = size.width * 0.008f
                val w = (size.width - gap * (segments - 1)) / segments
                for (i in 0 until segments) {
                    drawRoundRect(
                        color = if (i < lit) colors.primary else colors.surfaceVariant,
                        topLeft = Offset(i * (w + gap), 0f),
                        size = Size(w, size.height),
                        cornerRadius = CornerRadius(w * 0.25f, w * 0.25f),
                    )
                }
            }
        }
    }
}

@Composable
private fun MinimalReadout(valueText: String, unitText: String, modifier: Modifier) {
    val colors = MaterialTheme.colorScheme
    BoxWithConstraints(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        val fontSize = min(maxWidth.value * 0.5f, maxHeight.value * 0.55f).sp
        Box(contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(valueText, fontSize = fontSize, fontWeight = FontWeight.Bold, color = colors.primary)
                Text(unitText, style = MaterialTheme.typography.headlineSmall, color = colors.onSurfaceVariant)
            }
        }
    }
}
