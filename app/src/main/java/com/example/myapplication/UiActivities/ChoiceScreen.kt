package com.example.myapplication.UiActivities

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.text.Html
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
//import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import com.example.myapplication.R
import com.example.myapplication.WishKey

import com.example.myapplication.databinding.ActivityChoiceScreenBinding
import dagger.hilt.android.AndroidEntryPoint
import org.eclipse.paho.client.mqttv3.IMqttActionListener
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.IMqttToken
import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttException
import org.eclipse.paho.client.mqttv3.MqttMessage

@AndroidEntryPoint
class ChoiceScreen : AppCompatActivity() {

  private val TAG = ChoiceScreen::class.java.name
  private lateinit var binding: ActivityChoiceScreenBinding
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding=ActivityChoiceScreenBinding.inflate(layoutInflater)
    setContentView(binding.root)

    startIdealStateTimer()


    binding.signOutBtnChoice.setOnClickListener {
      cancelIdealStateTimer()
      val intent = Intent(this@ChoiceScreen, MainActivity::class.java)
      startActivity(intent)
    }

//        firstNameWelcomeChoice.text = firstName + " "+ Singleton.lastName  //firstName

    val first = "Welcome "
    val name = "<font color='${resources.getColor(R.color.colorPrimary)}'>${(applicationContext as WishKey).firstName} ${(applicationContext as WishKey).lastName}</font>"
    val last = " to our BDC7B Digital Key Locker."
    binding.textView2Choice.setText(Html.fromHtml(first + name + last))

    binding.tvRackKey.setOnClickListener{           //for key booking request//
      cancelIdealStateTimer()
      (applicationContext as WishKey).keyslot ="empty"
      if((applicationContext as WishKey).multiple_selection == "on"){
        if ((applicationContext as WishKey).numberofselection.toInt() > (applicationContext as WishKey).mybookingListCopy.size) {
          Log.d("123","success")
          (applicationContext as WishKey).bookingkey = "true"
          //Toast.makeText(this,"you have reached your limit", Toast.LENGTH_LONG).show()
          val intent = Intent(this@ChoiceScreen, SignInCopy::class.java)
          startActivity(intent)
        }
        else{
          Toast.makeText(this,"you have reached your limit", Toast.LENGTH_LONG).show()
        }
      }else{
        //check earlier booking exist or not
        if((applicationContext as WishKey).mybookingList.size > 0 ){
          Toast.makeText(this,"you already had a booking. please release then try again", Toast.LENGTH_LONG).show()
        }else{
          Toast.makeText(this,"you have reached your limit", Toast.LENGTH_LONG).show()
          val intent = Intent(this@ChoiceScreen, SignInCopy::class.java)
          startActivity(intent)
        }
      }

    }
    if ((applicationContext as WishKey).mybookingList.isNotEmpty()) //for checking that any key booking is exist or not than request for deposite//
    {
      binding.tvDepositRackKey.setOnClickListener {
        cancelIdealStateTimer()
        val intent = Intent(this@ChoiceScreen, SignInCopy::class.java)
        startActivity(intent)
        (applicationContext as WishKey).keyslot ="filled"
        (applicationContext as WishKey).depositRfid = true
        (applicationContext as WishKey).keyDeposit = "true"
        (applicationContext as WishKey).bookingkey = "false"
        //depositOption.isVisible = true
      }
    }
    else{
      binding.depositOption.isVisible = false
    }
    binding.signOutBtnChoice.setOnClickListener {
      cancelIdealStateTimer()
      val intent = Intent(this@ChoiceScreen, MainActivity::class.java)
      startActivity(intent)
      finish()
    }


//    MainActivity.Singleton.mqttClient?.setCallback(object : MqttCallback {
//      override fun connectionLost(cause: Throwable?) {
//        Log.d(MainActivity.Singleton.TAG, "Connection lost ${cause.toString()}")
//
//        MainActivity.Singleton.connection_status = false
//        val mainHandler = Handler(Looper.getMainLooper())
//        mainHandler.post(object : Runnable {
//          override fun run() {
//            if (MainActivity.Singleton.connection_status == false) {
//              try {
//                MainActivity.Singleton.mqttClient!!.connect(MainActivity.Singleton.options, null, object :
//                  IMqttActionListener {
//                  override fun onSuccess(asyncActionToken: IMqttToken?) {
//                    Log.d(MainActivity.Singleton.TAG, "Connection success")
//                    subscribe("akm/d2s/uuid")
//                    subscribe("akm/s2d/auth")
//                    subscribe("akm/d2s/emlock") //d2s./kid
//                    subscribe("akm/d2s/kid")
//                    MainActivity.Singleton.connection_status = true
//                    //Toast.makeText(this@MyService,"Connection success", Toast.LENGTH_SHORT).show()
//                    val image : Int =R.drawable.online
//                    showCustomToast("Connection success" ,image)
//                  }
//
//                  override fun onFailure(asyncActionToken: IMqttToken?, exception: Throwable?) {
//                    //Log.d(TAG, "Connection failure")
//                    val image : Int =R.drawable.offline
//                    showCustomToast("Connection failure" ,image)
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
//      override fun messageArrived(topic: String?, message: MqttMessage?) {
//        val topictxt = topic.toString()
//        Log.d(MainActivity.Singleton.TAG, "topicText :$topictxt")
//        Log.d(MainActivity.Singleton.TAG, "Sign in message a${message.toString()}a from topic: $topic")
//      }
//
//      override fun deliveryComplete(token: IMqttDeliveryToken?) {
//
//      }
//    })


  }
  val timer1 = object: CountDownTimer(30000, 1000) {
    override fun onTick(millisUntilFinished: Long) {
      Log.d(TAG, "Choice Screen timer is running")
    }

    override fun onFinish() {
      val intent = Intent(this@ChoiceScreen, MainActivity::class.java)
      startActivity(intent)
    }
  }

  private fun startIdealStateTimer() {
    timer1.start()
  }

  override fun onBackPressed() {
    super.onBackPressed()
  }

  private fun cancelIdealStateTimer() {
    timer1.cancel()
  }
  private fun showCustomToast(message: String,img:Int) {
    val inflater = (getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater)
    val layout = inflater.inflate(R.layout.custom_toast,null)

    val tv: TextView = layout.findViewById(R.id.txtView)
    tv.text = message
    val imgV: ImageView = layout.findViewById(R.id.imgToast)
    imgV.setImageResource(img)
    val toast = Toast(applicationContext).apply {
      setGravity(Gravity.CENTER_VERTICAL, 0, 0)
      duration = Toast.LENGTH_LONG
      view = layout
    }
    toast.show()
  }
}