package com.example.myapplication.UiActivities

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.drawable.RippleDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Html
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
//import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.eegrab.mqtttest.ViewModel.MainViewModel
import com.eegrab.mqtttest.ViewModel.MainViewModelFactory
import com.eegrab.post_project.repository.Repository
import com.example.myapplication.R
import com.example.myapplication.WishKey

import com.example.myapplication.databinding.ActivityConfirmLockBinding
import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttMessage
import org.json.JSONObject

@AndroidEntryPoint
class ConfirmLock : AppCompatActivity() {

  private val TAG = ConfirmLock::class.java.name
  private lateinit var binding:ActivityConfirmLockBinding
  private val viewModel: MainViewModel by viewModels()
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    binding= ActivityConfirmLockBinding.inflate(layoutInflater)
    setContentView(binding.root)
    startIdealStateTimer()

//    var submitBtnDrawable = ContextCompat.getDrawable(this@ConfirmLock,R.drawable.curved_background)
//    var submitBtnDrawableMask = ContextCompat.getDrawable(this@ConfirmLock,R.drawable.ripple_mask)
//
//    var rippleColorSelector = ColorStateList
//      .valueOf(ContextCompat.getColor(this@ConfirmLock
//      ,R.color.ripple_color_selector))
//
//    var rippleDrawable = RippleDrawable(rippleColorSelector,submitBtnDrawable,submitBtnDrawableMask)
//    binding.confirmBtnConfirm.backgroundTintList = rippleColorSelector
    //binding.confirmBtnConfirm.isPressed = true




//        signOutBtnConfirm.setOnClickListener {
//            cancelIdealStateTimer()
//            val intent = Intent(this@ConfirmLock, MainActivity::class.java)
//            startActivity(intent)
//        }


    // firstNameConfirm.text = username
    binding.firstNameConfirm!!.text = (applicationContext as WishKey).firstName
    binding.lastNameConfirm!!.text = (applicationContext as WishKey).lastName
    binding.emailConfirm!!.text = (applicationContext as WishKey).useremail
    // firstNameWelcomeConfirm.text = username
    //firstNameWelcomeConfirm.text = firstName + "\n" + lastName //firstName

    val first = "Welcome "
    val name = "<font color='${resources.getColor(R.color.colorPrimary)}'>${(applicationContext as WishKey).firstName} ${(applicationContext as WishKey).lastName}</font>"
    val last = " to our BDC7B Digital Key Locker."
    binding.textViewConfirm!!.setText(Html.fromHtml(first + name + last))

    binding.tvKeyDetails.text = "You have selected Rack Number - "+ (applicationContext as WishKey).listno.joinToString(separator = ",")                   //keys
    binding.tvRitm.setText((applicationContext as WishKey).ritm.toString())
    binding.tvReasonConfirm!!.text = (applicationContext as WishKey).reason

    //Toast.makeText(this,"selected key list is "+ listno.joinToString(separator = ",") ,Toast.LENGTH_SHORT).show()


    binding.confirmBtnConfirm!!.setOnClickListener {
      cancelIdealStateTimer()
      getBookingdetails()
            val intent = Intent(this@ConfirmLock, CloseDoor::class.java)
            startActivity(intent)
    }

//    binding.backCard!!.setOnClickListener {
//      cancelIdealStateTimer()
//      val intent = Intent(this@ConfirmLock, SignInCopy::class.java)
//      startActivity(intent)
//    }
    binding.signOut1!!.setOnClickListener {
      cancelIdealStateTimer()
      val intent = Intent(this@ConfirmLock, MainActivity::class.java)
      startActivity(intent)
    }

//    MainActivity.Singleton.mqttClient!!.setCallback(object : MqttCallback {
//
//      override fun messageArrived(topic: String?, message: MqttMessage?) {
//        val topictxt = topic.toString()
//        Log.d(MainActivity.Singleton.TAG, "topicText :$topictxt")
//        Log.d(MainActivity.Singleton.TAG, "Sign in message a${message.toString()}a from topic: $topic")
//        var b = message.toString()
//      }
//
//      override fun connectionLost(cause: Throwable?) {
//        Log.d(MainActivity.Singleton.TAG, "Connection lost ${cause.toString()}")
//        val intent = Intent(this@ConfirmLock, ConfirmLock::class.java)
//        startActivity(intent)
//        cancelIdealStateTimer()
//      }
//
//      override fun deliveryComplete(token: IMqttDeliveryToken?) {
//
//      }
//    })

  }
  val timer1 = object: CountDownTimer(30000, 1000) {
    override fun onTick(millisUntilFinished: Long) {
      Log.d(TAG, "Confirm Lock Screen timer is running")
    }

    override fun onFinish() {
      val intent = Intent(this@ConfirmLock, MainActivity::class.java)
      startActivity(intent)
    }
  }

  private fun startIdealStateTimer() {
    timer1.start()
  }

  private fun cancelIdealStateTimer() {
    timer1.cancel()
  }



  private fun getBookingdetails() {
    Log.d(TAG, "Booking function is called")
    //val repository = Repository()
    //val viewModelFactory = MainViewModelFactory(repository)
    //viewModel = ViewModelProvider(this, viewModelFactory).get(MainViewModel::class.java)
//        val msg: String = etRitmKeys.text.toString()
//        if(msg.trim().length>0) {
//            ritm = etRitmKeys.text.toString()
//        }
    (applicationContext as WishKey).timestamp = java.sql.Timestamp(System.currentTimeMillis())
    //Log.d(TAG, "booking api is called" + (applicationContext as WishKey).timestamp)
    //Log.d(TAG, "sapid " + sapid + " slotid " + slotid + " keys " + keys + " ritm " + ritm + " reason " + reason + " rfid " + rfid)
    val list =(applicationContext as WishKey).listno.joinToString(separator = ",")
    Log.d(TAG, "listNo :" + list)
    viewModel.pushBookingDetails((applicationContext as WishKey).sapid
      , (applicationContext as WishKey).slotid
      , (applicationContext as WishKey).listno.joinToString(separator = ",")
      , (applicationContext as WishKey).ritm
      , (applicationContext as WishKey).reason
      , (applicationContext as WishKey).rfid)     //listString
    //viewModel.pushBookingDetails(sapid.toString(),slotid.toString(),"2,3,4", ritm.toString(), reason.toString(), rfid.toString())
    (applicationContext as WishKey).timestamp = java.sql.Timestamp(System.currentTimeMillis())
    Log.d(TAG, "api is received" + (applicationContext as WishKey).timestamp)


    viewModel.myResponseBooking.observe(this, Observer { response ->
      if (response.isSuccessful) {
        Log.d("response","${response.body()}")
        Log.d(TAG, "response is received")
        val jsonString = Gson().toJson(response.body())
        val obj = JSONObject(jsonString)
        (applicationContext as WishKey).keys = obj.getString("booking_keys")
        Log.d(TAG, response.body().toString())
        Log.d(TAG, response.code().toString())
        Log.d(TAG, "keys value is " + (applicationContext as WishKey).keys)

        val dashboardIntent = Intent(this@ConfirmLock, CloseDoor::class.java)
        startActivity(dashboardIntent)
      } else {
        Log.d(TAG, response.errorBody().toString())
        Toast.makeText(this,"response is not received ", Toast.LENGTH_LONG).show()
      }
    })
  }

  override fun onBackPressed() {
    super.onBackPressed()
  }

}