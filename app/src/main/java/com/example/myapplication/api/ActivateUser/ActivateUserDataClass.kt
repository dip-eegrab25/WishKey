package com.eegrab.mqtttest.api.ActivateUser

import com.eegrab.mqtttest.api.UserDetails.Company
import com.eegrab.mqtttest.api.UserDetails.User

data class ActivateUserDataClass (
    val company: List<Company>,
    val current_bookings: List<Any>,
    val message: String,
    val mybooking: List<Any>,
    val sapno: String,
    val rfid :String,
    val success: String,
    val user: List<User>,
    val email: String,
    val ac_code:String,
    val pin:String
)