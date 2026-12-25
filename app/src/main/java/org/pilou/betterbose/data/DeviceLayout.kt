package org.pilou.betterbose.data

data class DeviceLayout(val order: List<String> = emptyList(), val offWidget: Set<String> = emptySet()) {
    /** Other devices in your order. Ones you haven't placed go last. */
    fun arrange(devices: List<Source>): List<Source> = devices.filterNot { it.thisPhone }
        .sortedBy { d -> order.indexOf(d.mac).let { if (it < 0) order.size else it } }
}
