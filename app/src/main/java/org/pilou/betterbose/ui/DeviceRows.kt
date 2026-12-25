package org.pilou.betterbose.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import org.pilou.betterbose.data.AppPrefs
import org.pilou.betterbose.data.Headset

/** Paired devices inside the settings card: connect switches, or widget picks and order while editing. */
@Composable
fun DeviceRows(headset: Headset, onDevice: (String, Boolean) -> Unit) {
    val prefs = AppPrefs.get(LocalContext.current)
    val layout by prefs.deviceLayout.collectAsState()
    var editing by rememberSaveable { mutableStateOf(false) }
    val others = layout.arrange(headset.devices)

    fun move(from: Int, to: Int) {
        val order = others.map { it.mac }.toMutableList()
        order.add(to, order.removeAt(from))
        prefs.setDeviceLayout(layout.copy(order = order))
    }

    SettingsRow(if (editing) "Widget shows the first 3 switched on" else "Devices") {
        BasicText(
            if (editing) "Done" else "Edit",
            style = Type.callout.copy(color = Palette.blue),
            modifier = Modifier.clickableNoRipple { editing = !editing }.padding(8.dp),
        )
    }
    if (!editing) {
        headset.devices.filter { it.thisPhone }.forEach {
            SettingsRow(it.name) { BasicText("This phone", style = Type.callout) }
        }
    }
    others.forEachIndexed { i, d ->
        val note = headset.deviceNotes[d.mac]
        SettingsRow(if (editing || note == null) d.name else "${d.name}\n$note") {
            if (editing) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    MoveButton("\u2191", enabled = i > 0) { move(i, i - 1) }
                    MoveButton("\u2193", enabled = i < others.lastIndex) { move(i, i + 1) }
                    Toggle(d.mac !in layout.offWidget, { shown ->
                        val off = if (shown) layout.offWidget - d.mac else layout.offWidget + d.mac
                        prefs.setDeviceLayout(layout.copy(offWidget = off))
                    })
                }
            } else {
                Toggle(d.connected, { onDevice(d.mac, it) })
            }
        }
    }
}

@Composable
private fun MoveButton(arrow: String, enabled: Boolean, onClick: () -> Unit) {
    BasicText(
        arrow,
        style = Type.title.copy(color = if (enabled) Palette.blue else Palette.track),
        modifier = Modifier.clickableNoRipple { if (enabled) onClick() }.padding(horizontal = 10.dp),
    )
}
