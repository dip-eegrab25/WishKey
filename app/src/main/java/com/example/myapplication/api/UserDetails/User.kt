package com.eegrab.mqtttest.api.UserDetails

data class User(
    val career_level: String,
    val email: String,
    val groupname: String,
    val id: Int,
    val name: String,
    val phone: String,
    val rack_available: String,
    val sapno: String,
    val isActive :String,
    val pin :String
)