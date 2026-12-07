package com.example.waterly.presentation.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.waterly.core.datastore.MeasurementUnit

@Composable
fun MeasurementUnitSelector(
    selectedUnit: MeasurementUnit,
    onUnitSelected: (MeasurementUnit) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MeasurementUnit.entries.forEach { unit ->

            val isSelected = selectedUnit == unit

            if (isSelected) {
                Button(
                    onClick = { onUnitSelected(unit) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(unit.name)
                }
            } else {
                OutlinedButton(
                    onClick = { onUnitSelected(unit) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(unit.name)
                }
            }
        }
    }
}