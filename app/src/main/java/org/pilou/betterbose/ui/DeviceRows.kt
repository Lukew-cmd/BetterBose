package org.pilou.betterbose.ui

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import org.pilou.betterbose.data.Headset

/** Paired devices with a connect switch each, shown inside the settings card. */
@Composable
fun DeviceRows(headset: Headset, onDevice: (String, Boolean) -> Unit) {
    headset.devices.sortedByDescending { it.thisPhone }.forEach { d ->
        val note = headset.deviceNotes[d.mac]
        SettingsRow(if (note == null) d.name else "${d.name}\n$note") {
            if (d.thisPhone) {
                BasicText("This phone", style = Type.callout)
            } else {
                Toggle(d.connected, { onDevice(d.mac, it) })
            }
        }
    }
}
