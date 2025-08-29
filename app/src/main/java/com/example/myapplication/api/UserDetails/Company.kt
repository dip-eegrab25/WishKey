package com.eegrab.mqtttest.api.UserDetails

data class Company(
    val id: Int,
    val keys: Int,
    val name: String,
    val settings: Settings,
    val slot: Int
)