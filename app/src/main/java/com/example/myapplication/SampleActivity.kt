package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

import kotlinx.coroutines.delay
import org.eclipse.paho.android.service.MqttAndroidClient
import org.eclipse.paho.client.mqttv3.IMqttActionListener
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.IMqttToken
import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttException
import org.eclipse.paho.client.mqttv3.MqttMessage

class SampleActivity : AppCompatActivity() {

    private val TAG = SampleActivity::class.java.name

    var keys = arrayOf<String>("1","2","3")

    lateinit var toolbar:Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sample)

//        var btn = findViewById<TextView>(R.id.confirmBtnConfirm)
//
//        btn.setOnClickListener {
//
//            Toast.makeText(this@SampleActivity,"Clicked",Toast.LENGTH_SHORT).show()
//        }
//
//        toolbar = findViewById(R.id.mytoolbar)
//        setSupportActionBar(toolbar)
//
//        supportActionBar?.setDisplayUseLogoEnabled(true)
//        supportActionBar?.setTitle("ISA Server Room Digital Key Locker")
//        supportActionBar?.setLogo(R.drawable.accenture1)





//        Handler().postDelayed({
//
//            connect(this@SampleActivity)
//
//        },2000)
//
//        var btn1 = findViewById<Button>(R.id.button1)
//
//        btn1.setOnClickListener {
//
//            keys.forEach {
//
//                publishWithDelay("akm/s2d/emlock","12,"+it,1000)
//            }
//
//
//        }

    }

//    fun subscribe(topic: String, qos: Int = 1) {
//        try {
//            mqttClient?.subscribe(topic, qos, null, object : IMqttActionListener {
//                override fun onSuccess(asyncActionToken: IMqttToken?) {
//                    Log.d(TAG, "Subscribed to $topic")
//                }
//
//                override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//                    Log.d(TAG, "Failed to subscribe $topic")
//                }
//            })
//        } catch (e: MqttException) {
//            e.printStackTrace()
//        }
//    }
//
//    fun subscribe1(topic: String, qos: Int = 1) {
//        try {
//            mqttClient?.subscribe(topic, qos, null, object : IMqttActionListener {
//                override fun onSuccess(asyncActionToken: IMqttToken?) {
//
//                    publishWithDelay("akm/s2d/emlock","11,0",1000)
//                }
//
//                override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//                    Log.d(TAG, "Failed to subscribe $topic")
//                }
//            })
//        } catch (e: MqttException) {
//            e.printStackTrace()
//        }
//
//    }
//
//
//    fun publishWithDelay(topic: String, message: String, delayMillis: Long) {
//        val handler = Handler(Looper.getMainLooper())
//        handler.postDelayed({
//            val mqttMessage = MqttMessage(message.toByteArray())
//            mqttClient?.publish(topic, mqttMessage)
//            println("Message published after $delayMillis milliseconds")
//        }, delayMillis)
//    }
//
//
//
//    fun connect(context: Context) {
//
//
//        clientId = "RPi3" + System.currentTimeMillis()
//
//        if (mqttClient == null) {
//            mqttClient = MqttAndroidClient(context, serverURI, clientId)
//            try {
//                mqttClient!!.connect(options, null, object : IMqttActionListener {
//                    override fun onSuccess(asyncActionToken: IMqttToken?) {
//                        //subscribe1("akm/d2s/uuid")
//                        subscribe1("akm/d2s/emlock") //d2s./kid
//                        //subscribe1("akm/d2s/kid")
//
//                    }
//
//                    override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
////                        Log.d(TAG, "Connection failure")
//                    }
//
//                })
//            } catch (e: MqttException) {
//                e.printStackTrace()
//            }
//        }
//
//
//        mqttClient!!.setCallback(object : MqttCallback {
//            override fun messageArrived(topic: String?, message: MqttMessage?) {
//                Log.d(
//                    Singleton.TAG,
//                    "Service message arrived " + message.toString() + " from topic " + topic.toString()
//                )
//                var topictxt = topic.toString()
//                Log.d(SampleActivity::class.java.name,"Topic {$topictxt}")
//
//                if (topictxt.contains("emlock")) {
//
//                    Log.d(TAG, "messageArrived: " + topictxt)
//                }
////                if (topictxt == "akm/d2s/uuid") {
////////                        sapid = obj.getString("SAPNo")
//////
////                    val b = message.toString()
////                    Log.d("Main", "b value is " + b)
////                    Log.d("Main", "message value is " + message)
////                    val list: List<String> = b.split(",").toList()
////                    val list1 = list[0]
////                    rfid = list[1]
////
////                    if (list1 == "23") {
////                        getUserDetails(rfid)
////                    } else {
////                        val intent = Intent(this@MainActivity, InvalidUser::class.java)
////                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
////                        this@MainActivity.startActivity(intent)
////
////                    }
////                }
//
//            }
//
//            override fun connectionLost(cause: Throwable?) {
//                Log.d("TAG12", "Connection lost ${cause.toString()}")
//                connection_status = false
//                val mainHandler = Handler(Looper.getMainLooper())
//                mainHandler.post(object : Runnable {
//                    override fun run() {
////                        if (connection_status == false) {
////                            try {
//////                                    val bundle: Bundle? = intent!!.extras
//////                                    val userName =bundle!!.getString("UserName")
//////                                    val password =bundle.getString("Password")
//////                                    Log.d("service","$userName")
//////                                    Log.d("service","$password")
////                                val options = setUpConnectionOptions(
////                                    USERNAME, PASSWORD
////                                )
////                                mqttClient!!.connect(options, null, object : IMqttActionListener {
////                                    override fun onSuccess(asyncActionToken: IMqttToken?) {
////                                        //showCustomToast("Please wait while reconnect")
////                                        val image: Int = R.drawable.online
////                                        showCustomToast("Connection restored", image)
////                                        Log.d("22", "Connection success")
////                                        Singleton.subscribe("akm/d2s/uuid")
////                                        Singleton.subscribe("akm/s2d/auth")
////                                        Singleton.subscribe("akm/d2s/emlock") //d2s./kid
////                                        Singleton.subscribe("akm/d2s/kid")
////                                        connection_status = true
////
////                                    }
////
////                                    override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
////                                        //Log.d("TAG", "Connection failure")
////                                        //Toast.makeText(this@MyService, "Connection failure", Toast.LENGTH_SHORT).show()
////                                        val image: Int = R.drawable.offline
////                                        showCustomToast("Connection failure", image)
////
////                                    }
////                                })
////                            } catch (e: MqttException) {
////                                e.printStackTrace()
////                            }
////                        }
////                        mainHandler.postDelayed(this, 1000)
//                    }
//                })
//            }
//
//            override fun deliveryComplete(token: IMqttDeliveryToken?) {
//
//            }
//        })
//
//
//    }

}