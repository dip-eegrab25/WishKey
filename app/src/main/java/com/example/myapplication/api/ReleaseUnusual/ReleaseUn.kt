package com.eegrab.mqtttest.api.ReleaseUnusual

data class ReleaseUn (
  val lock: Int,
  val message: String,
  val received: String,
  val success: String
)