package com.eegrab.mqtttest.api.ResetPin

data class MainUpdate (
  val mac: String,
  val password: String,
  val success: String
)