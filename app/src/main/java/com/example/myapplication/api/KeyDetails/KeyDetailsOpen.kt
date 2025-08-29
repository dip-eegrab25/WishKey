package com.eegrab.mqtttest.api.KeyDetails

data class KeyDetailsOpen(
    val lock: Int,
    val message: String,
    val received: String,
    val success: String
)