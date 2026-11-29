package com.justinlee.xiaozhicontrol.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.justinlee.xiaozhicontrol.data.RobotStatus

@Composable
fun StatusScreen(
    modifier: Modifier = Modifier
) {
    // Demo values – will be replaced by live data from robot
    var status by remember {
        mutableStateOf(
            RobotStatus(
                isConnected = false,
                wifiSsid = "Not connected",
                wifiSignal = 0,
                batteryPercent = 78,
                isCharging = false,
                ipAddress = "192.168.4.1",
                firmwareVersion = "Demo v1.0",
                deviceName = "XiaoZhi Robot Dog (ESP32-C3)"
            )
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = "Robot Status",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Connection card
        StatusCard(
            title = "Connection",
            icon = if (status.isConnected) Icons.Default.Link else Icons.Default.LinkOff
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (status.isConnected) "Connected" else "Disconnected (Demo)",
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(Modifier.weight(1f))
                Switch(
                    checked = status.isConnected,
                    onCheckedChange = { status = status.copy(isConnected = it) }
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        // Wi-Fi
        StatusCard(title = "Wi-Fi", icon = Icons.Default.Wifi) {
            InfoRow("SSID", status.wifiSsid)
            InfoRow("Signal", if (status.wifiSignal > 0) "${status.wifiSignal}%" else "—")
            InfoRow("IP Address", status.ipAddress)
        }

        Spacer(Modifier.height(12.dp))

        // Battery
        StatusCard(title = "Battery", icon = Icons.Default.BatteryFull) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                LinearProgressIndicator(
                    progress = { status.batteryPercent / 100f },
                    modifier = Modifier
                        .weight(1f)
                        .height(10.dp),
                    color = when {
                        status.batteryPercent > 50 -> MaterialTheme.colorScheme.primary
                        status.batteryPercent > 20 -> MaterialTheme.colorScheme.tertiary
                        else -> MaterialTheme.colorScheme.error
                    }
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = "${status.batteryPercent}%",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Spacer(Modifier.height(8.dp))
            InfoRow("Charging", if (status.isCharging) "Yes" else "No")
        }

        Spacer(Modifier.height(12.dp))

        // Device info
        StatusCard(title = "Device Info", icon = Icons.Default.Info) {
            InfoRow("Name", status.deviceName)
            InfoRow("Firmware", status.firmwareVersion)
            InfoRow("Chip", "ESP32-C3")
        }

        Spacer(Modifier.height(16.dp))
        Text(
            text = "Values above are simulated. Live data will appear once the XiaoZhi firmware API is integrated.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun StatusCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(8.dp))
                Text(title, style = MaterialTheme.typography.titleMedium)
            }
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
