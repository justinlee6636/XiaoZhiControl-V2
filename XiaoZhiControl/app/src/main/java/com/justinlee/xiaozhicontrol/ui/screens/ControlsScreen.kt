package com.justinlee.xiaozhicontrol.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ControlsScreen(
    modifier: Modifier = Modifier
) {
    var lastCommand by remember { mutableStateOf("None") }
    var isBusy by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    fun sendCommand(cmd: String) {
        if (isBusy) return
        lastCommand = cmd
        isBusy = true
        scope.launch {
            delay(400) // simulate network
            isBusy = false
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Robot Controls",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "Last command: $lastCommand",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Directional pad
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Forward
                ControlButton(
                    icon = Icons.Default.KeyboardArrowUp,
                    label = "Forward",
                    enabled = !isBusy,
                    onClick = { sendCommand("Forward") }
                )
                Spacer(Modifier.height(8.dp))
                // Left / Stop / Right
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ControlButton(
                        icon = Icons.Default.KeyboardArrowLeft,
                        label = "Left",
                        enabled = !isBusy,
                        onClick = { sendCommand("Left") }
                    )
                    ControlButton(
                        icon = Icons.Default.Stop,
                        label = "Stop",
                        enabled = !isBusy,
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.onErrorContainer,
                        onClick = { sendCommand("Stop") }
                    )
                    ControlButton(
                        icon = Icons.Default.KeyboardArrowRight,
                        label = "Right",
                        enabled = !isBusy,
                        onClick = { sendCommand("Right") }
                    )
                }
                Spacer(Modifier.height(8.dp))
                // Backward
                ControlButton(
                    icon = Icons.Default.KeyboardArrowDown,
                    label = "Backward",
                    enabled = !isBusy,
                    onClick = { sendCommand("Backward") }
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        // Action buttons
        Text(
            text = "Actions",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ActionChip(
                text = "Sit",
                icon = Icons.Default.AirlineSeatReclineNormal,
                enabled = !isBusy,
                modifier = Modifier.weight(1f),
                onClick = { sendCommand("Sit") }
            )
            ActionChip(
                text = "Stand",
                icon = Icons.Default.Accessibility,
                enabled = !isBusy,
                modifier = Modifier.weight(1f),
                onClick = { sendCommand("Stand") }
            )
            ActionChip(
                text = "Wave",
                icon = Icons.Default.WavingHand,
                enabled = !isBusy,
                modifier = Modifier.weight(1f),
                onClick = { sendCommand("Wave") }
            )
        }

        Spacer(Modifier.height(24.dp))

        if (isBusy) {
            CircularProgressIndicator(modifier = Modifier.size(32.dp))
        }

        Spacer(Modifier.height(16.dp))
        Text(
            text = "Commands are simulated. Real ESP32-C3 firmware API will drive the motors.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ControlButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    enabled: Boolean,
    onClick: () -> Unit,
    containerColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onPrimaryContainer
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        FilledIconButton(
            onClick = onClick,
            enabled = enabled,
            modifier = Modifier.size(64.dp),
            shape = CircleShape,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = containerColor,
                contentColor = contentColor
            )
        ) {
            Icon(icon, contentDescription = label, modifier = Modifier.size(32.dp))
        }
        Spacer(Modifier.height(4.dp))
        Text(label, style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
private fun ActionChip(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    enabled: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(6.dp))
        Text(text, style = MaterialTheme.typography.labelLarge)
    }
}
