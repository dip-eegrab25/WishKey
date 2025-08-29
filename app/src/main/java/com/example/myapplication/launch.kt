package com.eegrab.mqtttest

import android.content.Context
import android.content.SharedPreferences

fun isFirstLaunch(context: Context): Boolean {
  val sharedPrefs: SharedPreferences = context.getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
  val isFirstLaunch = sharedPrefs.getBoolean("is_first_launch", true)

  if (isFirstLaunch) {
    // First launch, set the flag to false
    sharedPrefs.edit().putBoolean("is_first_launch", false).apply()
  }

  return isFirstLaunch
}