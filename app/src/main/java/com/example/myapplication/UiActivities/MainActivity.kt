package com.example.myapplication.UiActivities

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.transition.Fade
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels

import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.airbnb.lottie.LottieAnimationView
import com.airbnb.lottie.LottieDrawable
import com.eegrab.mqtttest.ViewModel.MainViewModel
import com.eegrab.mqtttest.ViewModel.MainViewModelFactory
import com.eegrab.mqtttest.isFirstLaunch
import com.eegrab.post_project.repository.Repository
import com.example.myapplication.Mqtt.MQTTClientBuilder
import com.example.myapplication.Mqtt.MQTTClientBuilder.PASSWORD
import com.example.myapplication.Mqtt.MQTTClientBuilder.USERNAME
import com.example.myapplication.Mqtt.MQTTClientBuilder.clientId
import com.example.myapplication.Mqtt.MQTTClientBuilder.mqttClient
import com.example.myapplication.Mqtt.MQTTClientBuilder.serverURI
import com.example.myapplication.Mqtt.MQTTClientBuilder.subscribe
import com.example.myapplication.R
import com.example.myapplication.WishKey


import com.example.myapplication.databinding.ActivityMainBinding

import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Runnable
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.eclipse.paho.android.service.MqttAndroidClient
import org.eclipse.paho.client.mqttv3.IMqttActionListener

import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.IMqttToken

import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttConnectOptions
import org.eclipse.paho.client.mqttv3.MqttException

import org.eclipse.paho.client.mqttv3.MqttMessage
import org.json.JSONArray
import org.json.JSONObject


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val TAG = MainActivity::class.java.name
    private lateinit var binding: ActivityMainBinding
    private lateinit var pendingIntent: PendingIntent
    private lateinit var anim: LottieAnimationView
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var cardReader1: EditText

    private val viewModel: MainViewModel by viewModels()

    //  private lateinit var viewModel: MainViewModel
    private lateinit var success: String
    private lateinit var userinfo: String
    private lateinit var mybooking: String
    private lateinit var current_bookings: String
    private lateinit var companyinfo: String
    private lateinit var settings: String
    lateinit var rfidNo: String
    var tapCount = 0
    private lateinit var deviceUniqueId: String
    private var mqttClientBuilder: MQTTClientBuilder?=null
    var isFirst:Boolean = true
    lateinit var handler:Handler
    lateinit var runnable: Runnable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        anim = binding.animation1

        handler = Handler()

        runnable = Runnable{

            mqttClientBuilder?.connect()

        }

        //mqttClientBuilder = MQTTClientBuilder.getInstance(applicationContext)

        animation()

//    if (isFirstLaunch(this)) {
//      //new test text
//      // Code to execute on the first launch
//      // e.g., show a welcome message or tutorial
//      showDeviceRegisterDialog()
//      cancelIdealStateTimer()
//      Toast.makeText(this@MainActivity, "launch First time", Toast.LENGTH_SHORT).show()
////
//    } else {
//      // Code to execute on subsequent launches
//    }

        deviceUniqueId = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
        println("Android id Address: $deviceUniqueId")

        (applicationContext as WishKey).networkStatus!!.observe(this,object:Observer<Boolean> {
            override fun onChanged(value: Boolean) {

                if (value) {

                    if (!isConnected) {

                        isConnected = value

                        if (isConnected && isFirst) {

                            isFirst = false

                            //here default

                            mqttClientBuilder = MQTTClientBuilder.getInstance(applicationContext)
                            mqttClientBuilder!!.setCallBack(object : MqttCallback {

                                override fun connectionLost(cause: Throwable?) {

                                    Log.d(TAG, "connectionLost")

                                }

                                override fun messageArrived(topic: String?, message: MqttMessage?) {

                                    Log.d(
                                        TAG,
                                        "Service message arrived " + message.toString() + " from topic " + topic.toString()
                                    )
                                    var topictxt = topic.toString()
                                    Log.d("Main", "topic is " + topictxt)
                                    if (topictxt == "akm/d2s/uuid") {
////                        sapid = obj.getString("SAPNo")
//
                                        val b = message.toString()
                                        Log.d("Main", "b value is " + b)
                                        Log.d("Main", "message value is " + message)
                                        val list: List<String> = b.split(",").toList()
                                        val list1 = list[0]
                                        (applicationContext as WishKey).rfid = list[1]

                                        if (list1 == "23") {
                                            getUserDetails((applicationContext as WishKey).rfid)
                                        } else {
                                            val intent = Intent(this@MainActivity, InvalidUser::class.java)
                                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                            this@MainActivity.startActivity(intent)

                                        }
                                    }

                                }

                                override fun deliveryComplete(token: IMqttDeliveryToken?) {



                                }


                            })
                            mqttClientBuilder!!.connect()

//                            Handler().postDelayed({
//
//
//
//                                mqttClientBuilder!!.connect()
//
//                            },10000)
                        } else {

                            //show timer

                            mqttClientBuilder = MQTTClientBuilder.getInstance(applicationContext)
                            mqttClientBuilder!!.setCallBack(object : MqttCallback {

                                override fun connectionLost(cause: Throwable?) {

                                    Log.d(TAG, "connectionLost")

                                }

                                override fun messageArrived(topic: String?, message: MqttMessage?) {

                                    Log.d(
                                        TAG,
                                        "Service message arrived " + message.toString() + " from topic " + topic.toString()
                                    )
                                    var topictxt = topic.toString()
                                    Log.d("Main", "topic is " + topictxt)
                                    if (topictxt == "akm/d2s/uuid") {
////                        sapid = obj.getString("SAPNo")
//
                                        val b = message.toString()
                                        Log.d("Main", "b value is " + b)
                                        Log.d("Main", "message value is " + message)
                                        val list: List<String> = b.split(",").toList()
                                        val list1 = list[0]
                                        (applicationContext as WishKey).rfid = list[1]

                                        if (list1 == "23") {
                                            getUserDetails((applicationContext as WishKey).rfid)
                                        } else {
                                            val intent = Intent(this@MainActivity, InvalidUser::class.java)
                                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                            this@MainActivity.startActivity(intent)

                                        }
                                    }

                                }

                                override fun deliveryComplete(token: IMqttDeliveryToken?) {



                                }


                            })

                            handler.postDelayed(runnable,10000)

                            showProgressDialog()
                        }
                    }



                } else {

                    isFirst = false
                    isConnected = false

                    handler.removeCallbacks(runnable)


                    mqttClientBuilder?.disconnect()

                    Log.d(TAG, "Network Status:Lost")
                }

            }


        })




        //connect(this@MainActivity)
        binding.headerName .setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                tapCount++
                if (tapCount == 5) {
                    // Action after 5 taps
                    showAlertDialog()
                    tapCount = 0 // Reset tap count
                }
                true
            } else {
                false
            }
        }




        //connect(this@MainActivity)
        binding.imageView3.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                tapCount++
                if (tapCount == 5) {
                    // Action after 5 taps
                    showAlertDialog()
                    tapCount = 0 // Reset tap count
                }
                true
            } else {
                false
            }
        }
        zeroFunc()
        //startIdealStateTimer()

    }

    var isConnected = false

    override fun onRestart() {
        super.onRestart()

//        isConnected = false
//        isFirst = true

    }

    override fun onResume() {
        super.onResume()

//        isConnected = false
//        isFirst = true




    }

    private fun showDeviceRegisterDialog() {
        // Create AlertDialog Builder with custom theme
        val builder = AlertDialog.Builder(this)
            .setCancelable(false)

        // Inflate the custom layout for the dialog
        val view = LayoutInflater.from(this).inflate(
            R.layout.device_register,
            findViewById<ConstraintLayout>(R.id.layoutDialog)
        )

        // Set the text for title, message, and buttons
        val companyName: EditText = view.findViewById(R.id.tvCompanyName)
        val deviceUId: EditText = view.findViewById(R.id.tvDeviceUIdName)
        val location: EditText = view.findViewById(R.id.tvLocationName)
        val domain: EditText = view.findViewById(R.id.tvCompDomainName)
        val keysNumber: EditText = view.findViewById(R.id.tvNoOfKeyName)


        val buttonYes: Button = view.findViewById(R.id.buttonYes)


        val buttonNo: Button = view.findViewById(R.id.buttonNo)


        // Create AlertDialog instance
        val alertDialog = builder.setView(view).create()

        // Set click listeners for the buttons
        buttonYes.setOnClickListener {
            alertDialog.dismiss()
            Toast.makeText(this, "Yes", Toast.LENGTH_SHORT).show()
        }

        buttonNo.setOnClickListener {
            alertDialog.dismiss()
            Toast.makeText(this, "No", Toast.LENGTH_SHORT).show()
        }

        // Remove background of dialog to make it transparent
        alertDialog.window?.setBackgroundDrawable(ColorDrawable(0))

        // Show the dialog
        alertDialog.show()
    }

    var isDialogShown = false
    var dialog:Dialog?=null

    private fun showProgressDialog() {

        var width = resources.displayMetrics.widthPixels
        var height = resources.displayMetrics.heightPixels * 0.20

        var view = layoutInflater.inflate(R.layout.layout_reconnect_dialog,null,false)


        dialog = Dialog(this)
        dialog?.setContentView(view)
        dialog?.create()
        dialog?.window?.setLayout(width,height.toInt())
        dialog?.show()

        val progressBar:ProgressBar = view.findViewById(R.id.progressRing)
        val progressText = view.findViewById<TextView>(R.id.progress_text)
        val progressMsg = view.findViewById<TextView>(R.id.progress_msg)

            lifecycleScope.launch {

                for (i in 1..10) {

                    delay(1000)

                    if (!isConnected) {

                        progressMsg.animate()
                            .alpha(0f)
                            .setDuration(300)
                            .withEndAction {

                                progressMsg.animate()
                                    .alpha(1f)
                                    .setDuration(300)
                                    .withEndAction {

                                        progressMsg.text = "Disconnected"

                                        Handler().postDelayed({

                                            dialog?.dismiss()
                                            view = null
                                            dialog = null


                                        },500)
                                    }
                            }


                    } else {

                        runOnUiThread {

                            progressBar.progress = i*10
                            progressText.setText("${progressBar.progress.toString()}%")

                        }

                        if (i == 10) {

                            dialog?.dismiss()
                            view = null
                            dialog = null


                        } else if (i==5) {

                            progressMsg.animate()
                                .alpha(0f)
                                .setDuration(300)
                                .withEndAction {

                                    progressMsg.text = ""

                                    progressMsg.animate()
                                        .alpha(1f)
                                        .setDuration(300)
                                        .withEndAction {

                                            progressMsg.text = "Almost there..."
                                        }
                                }
                        }


                    }





                }

        }

    }

    private fun showAlertDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_custom, null)
        val editTextServer = dialogView.findViewById<EditText>(R.id.tvServerName)


        val dialogBuilder = AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton("Connect") { dialog, which ->
                var password = editTextServer.text.toString()
                sharedPreferences = getSharedPreferences("MySharedPref", MODE_PRIVATE)
                val pass = sharedPreferences.getString("pass", "accenture123")

                if (password == pass) {

                    sharedPreferences.edit().putString("pass",password).commit()
                    val intent = Intent(this@MainActivity, MaintenanceMode::class.java)
                    startActivity(intent)
                } else {
                    val image: Int = R.drawable.offline
                    showCustomToast("Password not matched", image)
                }

            }
            .setNegativeButton("Cancel") { dialog, which ->
                dialog.dismiss()
            }
            .setNeutralButton("Reset") { dialog, which ->
                resetDialog()
            }
            .setCancelable(false)
            .create()

        dialogBuilder.show()
    }

    @SuppressLint("MissingInflatedId")
    private fun resetDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_custom_reset, null)
        val editOldPassword = dialogView.findViewById<EditText>(R.id.edtOldPasswordChange)
        val editNewPassword = dialogView.findViewById<EditText>(R.id.edtNewPasswordChange)
        val dialogBuilder = AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton("Submit") { dialog, which ->
                sharedPreferences = getSharedPreferences("MySharedPref", MODE_PRIVATE)
                val oldPass = sharedPreferences.getString("pass", "accenture123")
                Log.d("12", "$oldPass")
                val oldPassword = editOldPassword.text.toString()
                val newPassword = editNewPassword.text.toString()
                if (oldPassword == oldPass && oldPassword != newPassword) {
                    sharedPreferences = getSharedPreferences("MySharedPref", MODE_PRIVATE)
                    val myEdit = sharedPreferences.edit()
                    myEdit.putString("pass", newPassword)
                    myEdit.apply()
                    showCustomToast1("Password Reset Successfully")
                    Log.d("1", "$deviceUniqueId , $newPassword")
                    maintanenceModeUpdate(deviceUniqueId, newPassword)

                } else if (oldPassword == newPassword) {
                    val image: Int = R.drawable.offline
                    showCustomToast("You Can't Use Your Previous Password ", image)

                } else {
                    val image: Int = R.drawable.offline
                    showCustomToast("Wrong Password", image)
                }
            }
            .setNegativeButton("Cancel") { dialog, which ->
                dialog.dismiss()
            }
            .setCancelable(false)
            .create()

        dialogBuilder.show()
    }

    override fun onPause() {
        super.onPause()

//        isConnected = false
//        isFirst = true

        (applicationContext as WishKey).networkStatus?.removeObservers(this)
    }


//  val timer1 = object: CountDownTimer(20000, 1000) {
//    override fun onTick(millisUntilFinished: Long) {
//      Log.d("TAG", "Main Screen timer is running")
//    }
//
//    override fun onFinish() {
//      val intent = Intent(this@MainActivity, SplashVideo::class.java)
//      startActivity(intent)
//    }
//  }
//
//  private fun startIdealStateTimer() {
//    timer1.start()
//  }


//  object (applicationContext as WishKey) {
//    var mqttClient: MqttAndroidClient? = null
//    var TAG = "Main"
//    var serverURI = "tcp://10.232.233.179:8883"//"ws://15.206.40.168:9883"//"tcp://10.232.233.179:8883"//"wss://bl7gvpdm1001.dir.svc.accenture.com:8886"//"tcp://52.172.178.92:1883"//"tcp://abhinesh@broker.emqx.io:1883"
////    var USERNAME = "mqtt_wishkey"//"mqtt_wishkey"//"mqtt"
////    var PASSWORD = "Eegrab@123"//"Eegrab@123"//"temppwd"
//
//    var USERNAME = "mqtt"
//    var PASSWORD = "temppwd"
//    var connection_status = false
//    var session_active = false
//    var clientId = "RPi3"+System.currentTimeMillis().toString()
//    var username = ""
//    var useremail = ""
//    var rack_available = ""
//    var reason: String = ""
//    var sapid: String = ""
//    var group_id: String = ""
//    var id:Int=0
//    var timestamp = Timestamp(System.currentTimeMillis())
//    val options = setUpConnectionOptions(USERNAME, PASSWORD)
//    var listString: String = ""
//    var openDoorString: String = ""
//    var keysList = mutableListOf<String>()          //live booking
//    var keysListCopy = mutableListOf<Int>()
//    var mybookingList = mutableListOf<String>()     //user booking
//    var mybookingKeyId = mutableListOf<String>()     //list of key ids
//    var mybookingListCopy = mutableListOf<String>()
//    var current_bookingsList = mutableListOf<String>()  //other booking
//    var current_bookingsListCopy = mutableListOf<String>()
//    var listno = mutableListOf<String>()  //live booking copy
//    var availableRacksList = mutableListOf<Int>()  //list of available racks
//    var openDoorList = mutableListOf<String>()
//    var keys: String = ""
//    var slotid: String = "1"
//    var ritm: String = "5"
//    var rfid: String = ""
//    var firstName: String = ""
//    var lastName: String = ""
//    var oneNo = 1
//    var keyDeposit: String = ""
//    var keyId: String = ""
//    var keyCard: Boolean = false
//    var entryEmail: String = ""
//    var serverEmail: String = ""
//    var numberofselection: String = ""
//    var multiple_selection: String = ""
//    var depositRfid: Boolean = false
//    var mainDoorClosed = true
//    var doorIsOpened = false
//    var nfcKeyNo: String = ""
//    var keyslot: String = ""
//    var counter = 0
//    var newListItem = mutableListOf<String>()
//    var keysOnHold = mutableListOf<String>()
//    var bookingkey: String = ""
//    var doorStatus: Boolean = false
//    var newCurrentBooking = mutableListOf<String>()
//    var newMyBooking = mutableListOf<String>()
//    var mainRequest = mutableListOf<String>()
//    var mainResponse = mutableListOf<String>()
//    var allBookingSuccess: Boolean = false
//    var isActive: Int = 0
//    var logInPin: Int = 0
//    var phone:String?=null
//
//    fun publishWithDelay(topic: String, message: String, delayMillis: Long) {
//      val handler = Handler(Looper.getMainLooper())
//      handler.postDelayed({
//        val mqttMessage = MqttMessage(message.toByteArray())
//        mqttClient?.publish(topic, mqttMessage)
//        println("Message published after $delayMillis milliseconds")
//      }, delayMillis)
//    }
//
//    fun publish(topic: String, msg: String, qos: Int = 1, retained: Boolean = false) {
//      try {
//        val message = MqttMessage()
//        message.payload = msg.toByteArray()
//        message.qos = qos
//        message.isRetained = retained
//        mqttClient?.publish(topic, message, null, object : IMqttActionListener {
//          override fun onSuccess(asyncActionToken: IMqttToken?) {
////                                                Log.d(TAG, "$msg published to $topic")
//          }
//
//          override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//            //                        Log.d(TAG, "Failed to publish $msg to $topic")
//          }
//        })
//      } catch (e: MqttException) {
//        e.printStackTrace()
//      }
//    }
//
//    fun unsubscribe(topic: String) {
//      try {
//        mqttClient?.unsubscribe(topic, null, object : IMqttActionListener {
//          override fun onSuccess(asyncActionToken: IMqttToken?) {
//            Log.d(TAG, "Unsubscribed to $topic")
//          }
//
//          override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//            //                        Log.d(TAG, "Failed to unsubscribe $topic")
//          }
//        })
//      } catch (e: MqttException) {
//        e.printStackTrace()
//      }
//    }
//
//    fun subscribe(topic: String, qos: Int = 1) {
//      try {
//        mqttClient?.subscribe(topic, qos, null, object : IMqttActionListener {
//          override fun onSuccess(asyncActionToken: IMqttToken?) {
//            Log.d("status", "Subscribed to $topic")
//          }
//
//          override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//            Log.d(TAG, "Failed to subscribe $topic")
//          }
//        })
//      } catch (e: MqttException) {
//        e.printStackTrace()
//      }
//    }
//
//    fun setUpConnectionOptions(username: String, password: String): MqttConnectOptions? {
//      val connOpts = MqttConnectOptions()
//      connOpts.isCleanSession = true
//      connOpts.userName = username
//      connOpts.password = password.toCharArray()
//      return connOpts
//    }
//
//
//  }

//  fun connect(context: Context) {
//    clientId = clientId + timestamp
//
//    if (mqttClient == null) {
//      mqttClient = MqttAndroidClient(context, serverURI, clientId)
//      try {
//        mqttClient!!.connect(options, null, object : IMqttActionListener {
//          override fun onSuccess(asyncActionToken: IMqttToken?) {
//            subscribe1("akm/d2s/uuid")
//            subscribe1("akm/d2s/emlock") //d2s./kid
//            subscribe1("akm/d2s/kid")
//
//          }
//
//          override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
////                        Log.d(TAG, "Connection failure")
//          }
//
//        })
//      } catch (e: MqttException) {
//        e.printStackTrace()
//      }
//    }
//    mqttClient!!.setCallback(object : MqttCallback {
//      override fun messageArrived(topic: String?, message: MqttMessage?) {
//        Log.d(
//          TAG,
//          "Service message arrived " + message.toString() + " from topic " + topic.toString()
//        )
//        var topictxt = topic.toString()
//        Log.d("Main", "topic is " + topictxt)
//        if (topictxt == "akm/d2s/uuid") {
//////                        sapid = obj.getString("SAPNo")
////
//          val b = message.toString()
//          Log.d("Main", "b value is " + b)
//          Log.d("Main", "message value is " + message)
//          val list: List<String> = b.split(",").toList()
//          val list1 = list[0]
//          rfid = list[1]
//
//          if (list1 == "23") {
//            getUserDetails(rfid)
//          } else {
//            val intent = Intent(this@MainActivity, InvalidUser::class.java)
//            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
//            this@MainActivity.startActivity(intent)
//
//          }
//        }
//
//      }
//
//      override fun connectionLost(cause: Throwable?) {
//        Log.d("TAG12", "Connection lost ${cause.toString()}")
//        connection_status = false
//        val mainHandler = Handler(Looper.getMainLooper())
//        mainHandler.post(object : Runnable {
//          override fun run() {
//            if (connection_status == false) {
//              try {
////                                    val bundle: Bundle? = intent!!.extras
////                                    val userName =bundle!!.getString("UserName")
////                                    val password =bundle.getString("Password")
////                                    Log.d("service","$userName")
////                                    Log.d("service","$password")
//                val options = setUpConnectionOptions(
//                  USERNAME, PASSWORD
//                )
//                mqttClient!!.connect(options, null, object : IMqttActionListener {
//                  override fun onSuccess(asyncActionToken: IMqttToken?) {
//                    //showCustomToast("Please wait while reconnect")
//                    val image: Int = R.drawable.online
//                    showCustomToast("Connection restored", image)
//                    Log.d("22", "Connection success")
//                    subscribe("akm/d2s/uuid")
//                    subscribe("akm/s2d/auth")
//                    subscribe("akm/d2s/emlock") //d2s./kid
//                    subscribe("akm/d2s/kid")
//                    connection_status = true
//
//                  }
//
//                  override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//                    //Log.d("TAG", "Connection failure")
//                    //Toast.makeText(this@MyService, "Connection failure", Toast.LENGTH_SHORT).show()
//                    val image: Int = R.drawable.offline
//                    showCustomToast("Connection failure", image)
//
//                  }
//                })
//              } catch (e: MqttException) {
//                e.printStackTrace()
//              }
//            }
//            mainHandler.postDelayed(this, 1000)
//          }
//        })
//      }
//
//      override fun deliveryComplete(token: IMqttDeliveryToken?) {
//
//      }
//    })
//
//
//  }
//
//  fun subscribe1(topic: String, qos: Int = 1) {
//    try {
//      mqttClient?.subscribe(topic, qos, null, object : IMqttActionListener {
//        override fun onSuccess(asyncActionToken: IMqttToken?) {
//          Log.d("status", "Subscribed to $topic")
//        }
//
//        override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//          Log.d(TAG, "Failed to subscribe $topic")
//        }
//      })
//    } catch (e: MqttException) {
//      e.printStackTrace()
//    }
//
//  }
//
//  fun unsubscribe1(topic: String) {
//    try {
//      mqttClient?.unsubscribe(topic, null, object : IMqttActionListener {
//        override fun onSuccess(asyncActionToken: IMqttToken?) {
//          Log.d(TAG, "Unsubscribed to $topic")
//        }
//
//        override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//          //                        Log.d(TAG, "Failed to unsubscribe $topic")
//        }
//      })
//    } catch (e: MqttException) {
//      e.printStackTrace()
//    }
//  }
//
//  fun publish1(topic: String, msg: String, qos: Int = 1, retained: Boolean = false) {
//    try {
//      val message = MqttMessage()
//      message.payload = msg.toByteArray()
//      message.qos = qos
//      message.isRetained = retained
//      mqttClient?.publish(topic, message, null, object : IMqttActionListener {
//        override fun onSuccess(asyncActionToken: IMqttToken?) {
////                                                Log.d(TAG, "$msg published to $topic")
//        }
//
//        override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//          //                        Log.d(TAG, "Failed to publish $msg to $topic")
//        }
//      })
//    } catch (e: MqttException) {
//      e.printStackTrace()
//    }
//  }
//
//  fun publishWithDelay1(topic: String, message: String, delayMillis: Long) {
//    val handler = Handler(Looper.getMainLooper())
//    handler.postDelayed({
//      val mqttMessage = MqttMessage(message.toByteArray())
//      mqttClient?.publish(topic, mqttMessage)
//      println("Message published after $delayMillis milliseconds")
//    }, delayMillis)
//  }
//
//
//  fun disconnect() {
//    try {
//      mqttClient?.disconnect(null, object : IMqttActionListener {
//        override fun onSuccess(asyncActionToken: IMqttToken?) {
//          Log.d(TAG, "Disconnected")
//        }
//
//        override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//          Log.d(TAG, "Failed to disconnect")
//        }
//      })
//    } catch (e: MqttException) {
//      e.printStackTrace()
//    }
//
//  }


    private fun cancelIdealStateTimer() {
        timer1.cancel()
    }

    val timer1 = object : CountDownTimer(20000, 1000) {
        override fun onTick(millisUntilFinished: Long) {
            Log.d("TAG", "Main Screen timer is running")
        }

        override fun onFinish() {
            val intent = Intent(this@MainActivity, SplashVideo::class.java)
            startActivity(intent)
        }
    }

    private fun startIdealStateTimer() {
        timer1.start()
    }


    private fun getUserDetails(rfid: String) {
        cancelIdealStateTimer()

        Log.d(MainActivity::class.java.name, "getUserDetails is called")
        Log.d("12", rfid)

//    val repository = Repository()
//    val viewModelFactory = MainViewModelFactory(repository)
//    viewModel = ViewModelProvider(this, viewModelFactory).get(MainViewModel::class.java)
        Log.d("12", rfid)
        //viewModel.pushUserDetails(sapid)
        try {
            //viewModel.pushUserDetails("SAP00992892","abc")
            Log.d("122", rfid)
            viewModel.pushUserDetails(rfid)

        } catch (e: Exception) {

            e.printStackTrace()
//            Toast.makeText(this@MainActivity, e.message, Toast.LENGTH_LONG).show()
            Log.d("Main2", e.message.toString())


        }

        viewModel.myResponse.observe(this, Observer { response ->
            if (response.isSuccessful) {

                Log.d("response", "${response.body()}")

                val jsonString = Gson().toJson(response.body())
                val obj = JSONObject(jsonString)

                Log.d(TAG, response.body().toString())

                success = obj.getString("success")
                if (success == "true") {
                    Log.d(TAG, "success status is " + success)

                    (applicationContext as WishKey).rfid = obj.getString("rfid")

                    userinfo = obj.getString("user")
                    val jsonarray = JSONArray(userinfo)
                    for (i in 0 until jsonarray.length()) {
                        val jsonobject = jsonarray.getJSONObject(i)
                        (applicationContext as WishKey).username = jsonobject.getString("name")
                        (applicationContext as WishKey).useremail = jsonobject.getString("email")
                        (applicationContext as WishKey).entryEmail =
                            (applicationContext as WishKey).useremail
                        (applicationContext as WishKey).rack_available =
                            jsonobject.getString("rack_available")
                        (applicationContext as WishKey).sapid = jsonobject.getString("sapno")
                        (applicationContext as WishKey).isActive = jsonobject.getInt("isActive")
                        (applicationContext as WishKey).logInPin = jsonobject.getInt("pin")

                    }


                    current_bookings = obj.getString("current_bookings")
                    val jsoncurrent_bookings = JSONArray(current_bookings)
                    for (i in 0 until jsoncurrent_bookings.length()) {
                        val jsonobject = jsoncurrent_bookings.getJSONObject(i)
                        val lock_no = jsonobject.getString("locks")
                        Log.d(TAG, "lock no is  " + lock_no)
                        (applicationContext as WishKey).current_bookingsList.add(lock_no)
                        (applicationContext as WishKey).current_bookingsListCopy.add(lock_no)
                    }
                    companyinfo = obj.getString("company")

                    val jsoncompany = JSONArray(companyinfo)
                    for (i in 0 until jsoncompany.length()) {
                        val jsonobject = jsoncompany.getJSONObject(i)
                        settings = jsonobject.getString("settings")
                    }
                    Log.d(TAG, "settings is " + settings)
                    val settingsobj = JSONObject(settings)
                    (applicationContext as WishKey).numberofselection =
                        settingsobj.getString("numberofselection")
                    (applicationContext as WishKey).multiple_selection =
                        settingsobj.getString("multiple_selection")
                    Log.d(
                        TAG,
                        "numberofselection is " + (applicationContext as WishKey).numberofselection
                    )


                    mybooking = obj.getString("mybooking")
                    val jsonmybooking = JSONArray(mybooking)
                    for (i in 0 until jsonmybooking.length()) {
                        val jsonobject = jsonmybooking.getJSONObject(i)
                        val lock_no = jsonobject.getString("locks")
                        val lock_id = jsonobject.getString("hid")
                        Log.d(TAG, "lock no is  " + lock_no)
                        (applicationContext as WishKey).mybookingList.add(lock_no.toString())
                        (applicationContext as WishKey).mybookingKeyId.add(lock_id.toString())
                        (applicationContext as WishKey).mybookingListCopy.add(lock_no.toString())
                    }
//                    mybookingList = mutableListOf<String>()
//                    mybookingList.add("4")
//                    mybookingList.add("5")
                    val list = (applicationContext as WishKey).username.split(" ")
                    (applicationContext as WishKey).firstName = list[0]
                    (applicationContext as WishKey).lastName = list[1]
                    Log.d(TAG, "username is " + (applicationContext as WishKey).username)
                    Log.d(TAG, "useremail is " + (applicationContext as WishKey).useremail)
                    Log.d(TAG, "sapno is " + (applicationContext as WishKey).sapid)

                    Log.d(
                        TAG,
                        "mybooking list  is " + (applicationContext as WishKey).mybookingList
                    )

                    Log.d(
                        TAG,
                        "currentbooking list  is " + (applicationContext as WishKey).current_bookingsList
                    )
                    Log.d(
                        "(applicationContext as WishKey)",
                        "(applicationContext as WishKey) rfid " + (applicationContext as WishKey).rfid
                    )
                    (applicationContext as WishKey).useremail =
                        (applicationContext as WishKey).entryEmail
                    Log.d(TAG, "entry Email " + (applicationContext as WishKey).entryEmail)


                    if ((applicationContext as WishKey).keyDeposit == "false") {
                        if ((applicationContext as WishKey).useremail == (applicationContext as WishKey).entryEmail) {

                            if ((applicationContext as WishKey).isActive == 1) {
                                val intent =
                                    Intent(this@MainActivity, AuthenticationPage::class.java)
                                startActivity(intent)
                            } else {

                                Log.d(TAG, "getUserDetails: " + (applicationContext as WishKey).useremail)
                                Log.d(TAG, "getUserDetails: " + (applicationContext as WishKey).entryEmail)


                                val intent = Intent(this@MainActivity, LogInPage::class.java)
                                startActivity(intent)
                            }
                        }
                    }
//                    else {
//                        if ((applicationContext as WishKey).keyId in (applicationContext as WishKey).mybookingKeyId) {       //change if condition to check key allocation
//                            val intent = Intent(this@MainActivity, CloseDoor::class.java)
//                            startActivity(intent)
//                        } else {
//                            val intent = Intent(this@MainActivity, InvalidUser::class.java)
//                            intent.putExtra("errorMsg", "This key is not assigned to current user")
//                            startActivity(intent)
//                        }
//                    }


                } else {
                    //success == "true"
                    val intent = Intent(this@MainActivity, InvalidUser::class.java)
                    intent.putExtra(
                        "errorMsg",
                        "You do not have access to BDC7B Server Room Digital Key Locker.  If your role required access to be granted to Digital Key locker then Please reach out to your supervisor, unless you do not required access so avoid tailgating Digital Key Locker."
                    )
                    startActivity(intent)
                }

            } else {

                Toast.makeText(this, response.errorBody().toString(), Toast.LENGTH_SHORT).show()

            }
        })
    }


    private fun zeroFunc() {

        (applicationContext as WishKey).keysList = mutableListOf<String>()
        (applicationContext as WishKey).keysListCopy = mutableListOf<Int>()
        (applicationContext as WishKey).mybookingList = mutableListOf<String>()
        (applicationContext as WishKey).mybookingKeyId = mutableListOf<String>()
        (applicationContext as WishKey).openDoorList = mutableListOf<String>()
        (applicationContext as WishKey).mybookingListCopy = mutableListOf<String>()
        (applicationContext as WishKey).current_bookingsList = mutableListOf<String>()
        (applicationContext as WishKey).current_bookingsListCopy = mutableListOf<String>()
        (applicationContext as WishKey).availableRacksList =
            mutableListOf<Int>()       //list of available racks
        (applicationContext as WishKey).listno = mutableListOf<String>()   ////live booking copy
        (applicationContext as WishKey).reason = "— Please Select —"
        (applicationContext as WishKey).oneNo = 1
        (applicationContext as WishKey).keyDeposit = "false"
        (applicationContext as WishKey).keyCard = false
        (applicationContext as WishKey).keyId = ""
        (applicationContext as WishKey).keys = ""
        (applicationContext as WishKey).useremail = ""
        (applicationContext as WishKey).entryEmail = ""
        (applicationContext as WishKey).group_id = "abc"
        (applicationContext as WishKey).rack_available = ""
        (applicationContext as WishKey).serverEmail = ""
        (applicationContext as WishKey).ritm = "0"
        (applicationContext as WishKey).numberofselection = ""
        (applicationContext as WishKey).multiple_selection = ""
        (applicationContext as WishKey).openDoorString = ""
        (applicationContext as WishKey).depositRfid = false
        (applicationContext as WishKey).mainDoorClosed = true
        (applicationContext as WishKey).doorIsOpened = false
    }


    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun animation() {

        Handler(Looper.getMainLooper()).postDelayed(Runnable {
            anim.visibility = View.VISIBLE
            anim.playAnimation()
            anim.repeatCount = LottieDrawable.INFINITE
            anim.speed = 0.5f
        }, 200)
    }

    private fun showCustomToast(message: String, image: Int) {
        val inflater = layoutInflater
        val layout =
            inflater.inflate(R.layout.custom_toast, findViewById(R.id.custom_toast_container))
        val tv: TextView = layout.findViewById(R.id.txtView)
        tv.setTextColor(ContextCompat.getColor(applicationContext, R.color.red))
        tv.text = message
        val imgV: ImageView = layout.findViewById(R.id.imgToast)
        imgV.setImageResource(R.drawable.network_problm)
        val toast = Toast(applicationContext).apply {
            setGravity(Gravity.CENTER_VERTICAL, 0, 240)
            duration = Toast.LENGTH_LONG
            view = layout
        }
        toast.show()
    }

    private fun showCustomToast1(message: String) {
        val inflater = layoutInflater
        val layout =
            inflater.inflate(R.layout.custom_toast, findViewById(R.id.custom_toast_container))
        val tv: TextView = layout.findViewById(R.id.txtView)
        tv.setTextColor(ContextCompat.getColor(applicationContext, R.color.red))
        tv.text = message
        val imgV: ImageView = layout.findViewById(R.id.imgToast)
        imgV.setImageResource(R.drawable.reset)
        val toast = Toast(applicationContext).apply {
            setGravity(Gravity.CENTER_VERTICAL, 0, 240)
            duration = Toast.LENGTH_LONG
            view = layout
        }
        toast.show()
    }

    fun setUpConnectionOptions(username: String, password: String): MqttConnectOptions? {
        val connOpts = MqttConnectOptions()
        connOpts.isCleanSession = true
        connOpts.userName = username
        connOpts.password = password.toCharArray()
        return connOpts
    }

    private fun maintanenceModeUpdate(ipAddress: String, pass: String) {
        //val repository = Repository()
        //val viewModelFactory = MainViewModelFactory(repository)
        //viewModel = ViewModelProvider(this, viewModelFactory).get(MainViewModel::class.java)
        viewModel.pushMainUpdate(ipAddress, pass)

        viewModel.myResponseMainUpdate.observe(this, Observer { response ->
            if (response.isSuccessful) {
                Log.d("Main", " response is " + response.body().toString())
                Log.d("Main", " response code is " + response.code().toString())
//
            } else {
//                val dashboardIntent = Intent(this@CloseDoor, MainActivity::class.java)
//                startActivity(dashboardIntent)
//                finish()
                Toast.makeText(this, response.errorBody().toString(), Toast.LENGTH_SHORT).show()
            }
        })
    }

//  private fun cancelIdealStateTimer() {
//    timer1.cancel()
//  }


    override fun onDestroy() {
        super.onDestroy()
        //mqttClient!!.disconnect()
    }

    private fun triggerPendingIntent(message: String) {
        try {
            // You can include the message in the intent if necessary
            val intent = Intent().apply {
                putExtra("mqtt_message", message)
            }

            // Trigger the PendingIntent
            pendingIntent.send(this, 0, intent)

            // Log the message sent via PendingIntent (optional)
            Log.d("MQTT", "PendingIntent triggered with message: $message")
        } catch (e: PendingIntent.CanceledException) {
            Log.e("MQTT", "PendingIntent was cancelled: ${e.message}")
        }
    }

    private fun parseUserDetails(obj: JSONObject) {


        (applicationContext as WishKey).rfid = obj.getString("rfid")

        userinfo = obj.getString("user")

        val jsonarray = JSONArray(userinfo)
        for (i in 0 until jsonarray.length()) {
            val jsonobject = jsonarray.getJSONObject(i)

            (applicationContext as WishKey).id = jsonobject.getInt("id")
            (applicationContext as WishKey).username = jsonobject.getString("name")
            (applicationContext as WishKey).useremail = jsonobject.getString("email")
            (applicationContext as WishKey).entryEmail = (applicationContext as WishKey).useremail
            (applicationContext as WishKey).rack_available = jsonobject.getString("rack_available")
            (applicationContext as WishKey).sapid = jsonobject.getString("sapno")
            (applicationContext as WishKey).isActive = jsonobject.getInt("isActive")
            (applicationContext as WishKey).logInPin = jsonobject.getInt("pin")
            (applicationContext as WishKey).phone = jsonobject.getString("phone")


        }


        current_bookings = obj.getString("current_bookings")
        val jsoncurrent_bookings = JSONArray(current_bookings)
        for (i in 0 until jsoncurrent_bookings.length()) {
            val jsonobject = jsoncurrent_bookings.getJSONObject(i)
            val lock_no = jsonobject.getString("locks")
            Log.d(TAG, "lock no is  " + lock_no)
            (applicationContext as WishKey).current_bookingsList.add(lock_no)
            (applicationContext as WishKey).current_bookingsListCopy.add(lock_no)
        }
        companyinfo = obj.getString("company")

        val jsoncompany = JSONArray(companyinfo)
        for (i in 0 until jsoncompany.length()) {
            val jsonobject = jsoncompany.getJSONObject(i)
            settings = jsonobject.getString("settings")
        }
        Log.d(TAG, "settings is " + settings)
        val settingsobj = JSONObject(settings)
        (applicationContext as WishKey).numberofselection =
            settingsobj.getString("numberofselection")
        (applicationContext as WishKey).multiple_selection =
            settingsobj.getString("multiple_selection")
        //Log.d(TAG, "numberofselection is " + numberofselection)


        mybooking = obj.getString("mybooking")
        val jsonmybooking = JSONArray(mybooking)
        for (i in 0 until jsonmybooking.length()) {
            val jsonobject = jsonmybooking.getJSONObject(i)
            val lock_no = jsonobject.getString("locks")
            val lock_id = jsonobject.getString("hid")
            Log.d(TAG, "lock no is  " + lock_no)
            (applicationContext as WishKey).mybookingList.add(lock_no.toString())
            (applicationContext as WishKey).mybookingKeyId.add(lock_id.toString())
            (applicationContext as WishKey).mybookingListCopy.add(lock_no.toString())
        }
//                    mybookingList = mutableListOf<String>()
//                    mybookingList.add("4")
//                    mybookingList.add("5")
        val list = (applicationContext as WishKey).username.split(" ")
        (applicationContext as WishKey).firstName = list[0]
        (applicationContext as WishKey).lastName = list[1]
        Log.d(TAG, "username is " + (applicationContext as WishKey).username)
        Log.d(TAG, "useremail is " + (applicationContext as WishKey).useremail)
        Log.d(TAG, "sapno is " + (applicationContext as WishKey).sapid)

        Log.d(TAG, "mybooking list  is " + (applicationContext as WishKey).mybookingList)

        Log.d(
            TAG,
            "currentbooking list  is " + (applicationContext as WishKey).current_bookingsList
        )
        Log.d(
            "(applicationContext as WishKey)",
            "(applicationContext as WishKey) rfid " + (applicationContext as WishKey).rfid
        )
        (applicationContext as WishKey).useremail = (applicationContext as WishKey).entryEmail
        Log.d(
            "(applicationContext as WishKey)",
            "entry Email " + (applicationContext as WishKey).entryEmail
        )

        //saveToLocal(id)


    }


    private fun saveToLocal(id: Int) {

//    val user:User = User(id
//      , username, useremail, phone, sapid , rfid)


    }


}
