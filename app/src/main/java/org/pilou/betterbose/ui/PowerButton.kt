package org.pilou.betterbose.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

private const val CONFIRM_WINDOW_MS = 4000L
private val POWER_RED = Color(0xFFFF3B30)

/** Two taps to turn off, so a stray touch doesn't cut your music. */
@Composable
fun PowerButton(onPowerOff: () -> Unit) {
    var armed by remember { mutableStateOf(false) }
    LaunchedEffect(armed) {
        if (armed) {
            delay(CONFIRM_WINDOW_MS)
            armed = false
        }
    }
    Card(SectionPadding, verticalPadding = 4.dp) {
        Box(
            Modifier.fillMaxWidth().clickableNoRipple { if (armed) onPowerOff() else armed = true }.padding(vertical = 12.dp),
            contentAlignment = Alignment.Center,
        ) {
            BasicText(if (armed) "Tap again to turn off" else "Turn headphones off", style = Type.title.copy(color = POWER_RED))
        }
    }
}
