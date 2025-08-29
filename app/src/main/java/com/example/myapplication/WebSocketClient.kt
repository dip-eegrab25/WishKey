package com.example.myapplication

import android.app.Application
import android.app.Service
import android.app.VoiceInteractor
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.provider.ContactsContract.CommonDataKinds.Im
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider


import com.eegrab.mqtttest.ViewModel.MainViewModel
import com.eegrab.mqtttest.ViewModel.MainViewModelFactory
import com.eegrab.post_project.repository.Repository
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import okio.ByteString
import org.eclipse.paho.android.service.MqttAndroidClient
import org.eclipse.paho.client.mqttv3.*
import org.json.JSONObject
import java.sql.Timestamp

class WebSocketClient(url:String)
{
  private val client = OkHttpClient()
  private val request = Request.Builder().url(url).build()
  private var webSocket: WebSocket? = null




  init {
    connect()
  }
  private fun connect() {
    webSocket = client.newWebSocket(request, object : WebSocketListener()
    {
      override fun onOpen(webSocket: WebSocket, response: Response) {
        println("WebSocket Opened")
      }

      override fun onMessage(webSocket: WebSocket, text: String) {
        println("Message received: $text")
      }

      override fun onMessage(webSocket: WebSocket, bytes: ByteString) {
        println("Message received: ${bytes.hex()}")
      }

      override fun onClosing(webSocket: WebSocket, code: Int, reason: String) {
        webSocket.close(1000, null)
        println("WebSocket Closing: $code / $reason")
      }

      override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
        t.printStackTrace()
        println("WebSocket Failure: ${t.message}")
      }

    })

    // Optional: You can add a shutdown hook to close the WebSocket on app exit
    Runtime.getRuntime().addShutdownHook(Thread {
      webSocket?.close(1000, "Client shutting down")
    })
  }

  fun sendMessage(message: String) {
    webSocket?.send(message)
    Log.d("Main","websocket is called")
  }


  fun close() {
    webSocket?.close(1000, "Client closing")
  }



}






