package com.eegrab.mqtttest.api.KeyDetails

data class KeyDetails(
    val lock: Int,
    val message: String,
    val received: String,
    val success: String
)