package com.justinlee.xiaozhicontrol.data

/**
 * Simple in-memory state for the demo UI.
 * Real robot communication (WebSocket / MQTT / HTTP to ESP32-C3 firmware)
 * will replace these placeholders later.
 */
data class ChatMessage(
    val id: Long,
    val text: String,
    val isFromUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

data class RobotStatus(
    val isConnected: Boolean = false,
    val wifiSsid: String = "—",
    val wifiSignal: Int = 0,          // 0–100
    val batteryPercent: Int = 0,
    val isCharging: Boolean = false,
    val ipAddress: String = "192.168.4.1",
    val firmwareVersion: String = "Demo",
    val deviceName: String = "XiaoZhi Robot Dog"
)

object DemoRobotRepository {
    // Demo chat history
    val initialMessages = listOf(
        ChatMessage(1, "你好！我是小智。目前是演示模式。", false),
        ChatMessage(2, "Hi! I'm XiaoZhi. This is demo mode until the real firmware API is connected.", false)
    )
}
