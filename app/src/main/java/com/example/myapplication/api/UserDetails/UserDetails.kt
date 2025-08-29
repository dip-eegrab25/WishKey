package com.eegrab.mqtttest.api.UserDetails

data class UserDetails(
    val company: List<Company>,
    val current_bookings: List<Any>,
    val message: String,
    val mybooking: List<Any>,
    val sapno: String,
    val rfid :String,
    val success: String,
    val user: List<User>
)