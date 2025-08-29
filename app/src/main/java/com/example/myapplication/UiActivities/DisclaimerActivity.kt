package com.example.myapplication.UiActivities

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Html
import android.util.Log
import android.view.Gravity
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.eegrab.mqtttest.ViewModel.MainViewModel
import com.eegrab.mqtttest.ViewModel.MainViewModelFactory
import com.eegrab.post_project.repository.Repository
import com.example.myapplication.R
import com.example.myapplication.WishKey

import com.example.myapplication.databinding.ActivityDisclaimersScreenBinding
import dagger.hilt.android.AndroidEntryPoint
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttMessage

@AndroidEntryPoint
class DisclaimerActivity : AppCompatActivity() {
  private lateinit var binding:ActivityDisclaimersScreenBinding
  private val viewModel: MainViewModel by viewModels()
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    binding=ActivityDisclaimersScreenBinding.inflate(layoutInflater)
    setContentView(binding.root)
    startIdealStateTimer()


    //firstNameWelcomeDisclaimer.text = firstName + "\n" + lastName    //username

    val first = "Welcome "
    val name = "<font color='${resources.getColor(R.color.colorPrimary)}'>${(applicationContext as WishKey).firstName} ${(applicationContext as WishKey).lastName}</font>"
    val last = " to our EEGRAB Key Management Locker."
    binding.textViewDisclaimer.setText(Html.fromHtml(first + name + last))

    binding.agreeDisclaimer.setOnClickListener {
      cancelIdealStateTimer()
      val intent = Intent(this@DisclaimerActivity, ConfirmLock::class.java)
      startActivity(intent)
    }

    binding.backDisclaimer.setOnClickListener {
      cancelIdealStateTimer()
      val intent = Intent(this@DisclaimerActivity, SignInCopy::class.java)
      startActivity(intent)
    }

    binding.signOutBtnDisclaimer.setOnClickListener {
      cancelIdealStateTimer()
      val intent = Intent(this@DisclaimerActivity, MainActivity::class.java)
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
//        val intent = Intent(this@DisclaimerActivity, MainActivity::class.java)
//        startActivity(intent)
//        cancelIdealStateTimer()
//      }
//
//      override fun deliveryComplete(token: IMqttDeliveryToken?) {
//
//      }
//    })
//    val repository = Repository() // Initialize your repository
//    val factory = MainViewModelFactory(repository)
//    viewModel = ViewModelProvider(this, factory).get(MainViewModel::class.java)
    viewModel.toastMessage.observe(this, Observer { messagePair ->
      messagePair?.let {
        showCustomToast(it.first, it.second)
        //viewModel.clearToastMessage() // Clear the message after displaying
      }
    })

  }
  private fun showCustomToast(message: String, img: Int) {
    val inflater = layoutInflater
    val layout = inflater.inflate(R.layout.custom_toast, findViewById(R.id.custom_toast_container))

    val tv: TextView = layout.findViewById(R.id.txtView)
    tv.text = message
    val imgV: ImageView = layout.findViewById(R.id.imgToast)
    imgV.setImageResource(img)

    val toast = Toast(applicationContext).apply {
      setGravity(Gravity.TOP, 0, 510)
      duration = Toast.LENGTH_LONG
      view = layout
    }
    toast.show()
  }


  val timer1 = object: CountDownTimer(30000, 1000) {
    override fun onTick(millisUntilFinished: Long) {
      Log.d(DisclaimerActivity::class.java.name, "Disclaimer Screen timer is running")
    }

    override fun onFinish() {
      val intent = Intent(this@DisclaimerActivity, SignOutScreen::class.java)
      startActivity(intent)
    }
  }

  private fun startIdealStateTimer() {
    timer1.start()
  }

  private fun cancelIdealStateTimer() {
    timer1.cancel()
  }



  override fun onBackPressed() {
    super.onBackPressed()
//        if (shouldAllowBack()) {
//            super.onBackPressed()
//        } else {
//            doSomething()
//        }
  }
}