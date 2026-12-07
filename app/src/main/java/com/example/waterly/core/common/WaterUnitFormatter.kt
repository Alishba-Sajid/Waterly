package com.example.waterly.core.common

import com.example.waterly.core.datastore.MeasurementUnit

fun Int.formatWaterAmount(unit: MeasurementUnit): String {
    return when (unit) {
        MeasurementUnit.ML -> "$this ml"
        MeasurementUnit.L -> {
            val liters = this / 1000.0
            "%.1f L".format(java.util.Locale.US, liters)
        }
    }
}
