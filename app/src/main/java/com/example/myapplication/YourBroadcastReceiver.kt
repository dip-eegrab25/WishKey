package com.example.myapplication

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class YourBroadcastReceiver :BroadcastReceiver() {
  override fun onReceive(context: Context, intent: Intent) {
    val message = intent.getStringExtra("mqtt_message")

    // Handle the message (e.g., log it, update UI, etc.)
    Log.d("Receiver", "Received message: $message")

  }
}