package com.eegrab.mqtttest.api.ReleaseUnDeposit

data class ReleaseUnDeposit(
  val lock: Int,
  val message: String,
  val received: String,
  val success: String
)
