package com.example.myapplication.UiActivities

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Html
import android.util.Log
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.TextView
import android.widget.Toast
//import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.ViewUtils
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.R
import com.example.myapplication.WishKey

import com.example.myapplication.databinding.ActivityDepositeKeyBinding
import dagger.hilt.android.AndroidEntryPoint
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttMessage

@AndroidEntryPoint

class DepositKey : AppCompatActivity() {

  private val TAG = DepositKey::class.java.name
  private lateinit var binding:ActivityDepositeKeyBinding
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    binding=ActivityDepositeKeyBinding.inflate(layoutInflater)
    setContentView(binding.root)
    binding.firstNameKeys.text = (applicationContext as WishKey).firstName
    binding.lastNameKeys.text = (applicationContext as WishKey).lastName
    binding.emailKeys.text = (applicationContext as WishKey).useremail
    //firstNameWelcomeKeys.text = firstName + " "+ lastName

    val first = "Welcome "
    val name = "<font color='#F3CE03'>${(applicationContext as WishKey).firstName} ${(applicationContext as WishKey).lastName}</font>"
    val last = " to our EEGRAB Key Management Locker."
    binding.textViewDeposit.setText(Html.fromHtml(first + name + last))

    binding.etRitmDeposit.isEnabled = false

    binding.etRitmDeposit.setOnEditorActionListener { v,actionId,event->

      if (actionId == EditorInfo.IME_ACTION_DONE) {

        Log.d(TAG, "Done Pressed")

        hideInput()
      }

      true




    }

    disableButton()

    changeColor()


    binding.oneBtnDeposit.setOnClickListener {
      changeView(binding.oneBtnDeposit)
    }
    binding.twoBtnDeposit.setOnClickListener {
      changeView(binding.twoBtnDeposit)


    }
    binding.threeBtnDeposit.setOnClickListener {
      changeView(binding.threeBtnDeposit)


    }
    binding.fourBtnDeposit.setOnClickListener {
      changeView(binding.fourBtnDeposit)

    }
    binding.fiveBtnDeposit.setOnClickListener {
      changeView(binding.fiveBtnDeposit)


    }
    binding.sixBtnDeposit.setOnClickListener {
      changeView(binding.sixBtnDeposit)


    }
    binding.sevenBtnDeposit.setOnClickListener {
      changeView(binding.sevenBtnDeposit)


    }
    binding.eightBtnDeposit.setOnClickListener {
      changeView(binding.eightBtnDeposit)

    }
    binding.nineBtnDeposit.setOnClickListener {
      changeView(binding.nineBtnDeposit)

    }
    binding.tenBtnDeposit.setOnClickListener {
      changeView(binding.tenBtnDeposit)

    }
    binding.elevenBtnDeposit.setOnClickListener {
      changeView(binding.elevenBtnDeposit)

    }
    binding.tweleveBtnDeposit.setOnClickListener {
      changeView(binding.tweleveBtnDeposit)

    }
    binding.thirteenBtnDeposit.setOnClickListener {
      changeView(binding.thirteenBtnDeposit)

    }
    binding.fourteenBtnDeposit.setOnClickListener {
      changeView(binding.fourteenBtnDeposit)


    }
    binding.fifteenBtnDeposit.setOnClickListener {
      changeView(binding.fifteenBtnDeposit)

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
//        val intent = Intent(this@DepositKey, MainActivity::class.java)
//        startActivity(intent)
//
//      }
//
//      override fun deliveryComplete(token: IMqttDeliveryToken?) {
//
//      }
//    })

  }
  private fun changeView(view: TextView) {
    if (view.text in (applicationContext as WishKey).openDoorList) {
      view.setBackgroundResource(R.drawable.ic_mybooking)
      (applicationContext as WishKey).openDoorList.remove(view.text.toString())
      Log.d(TAG, "openlist is " +(applicationContext as WishKey).openDoorList.toString())
    }
    else {
      view.setBackgroundResource(R.drawable.ic_selected)
      (applicationContext as WishKey).openDoorList.add(view.text.toString())
      val openDoorList1 = (applicationContext as WishKey).openDoorList
      Log.d(TAG, "openlist is " + (applicationContext as WishKey).openDoorList.toString())
    }
    (applicationContext as WishKey).openDoorString = (applicationContext as WishKey).openDoorList.joinToString(separator = ",")
    timer.cancel()
    timer.start()
  }


  private fun changeColor() {
//    MainActivity.Singleton.mybookingList.forEach { e ->
////            print("$e ")
//      when (e) {
//        "1" -> {
//          binding.oneBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.oneBtnDeposit.isEnabled = true
//        }
//        "2" -> {
//          binding.twoBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.twoBtnDeposit.isEnabled = true
//        }
//        "3" -> {
//          binding.threeBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.threeBtnDeposit.isEnabled = true
//        }
//        "4" -> {
//          binding.fourBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.fourBtnDeposit.isEnabled = true
//        }
//        "5" -> {
//          binding.fiveBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.fiveBtnDeposit.isEnabled = true
//        }
//        "6" -> {
//          binding.sixBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.sixBtnDeposit.isEnabled = true
//        }
//        "7" -> {
//          binding.sevenBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.sevenBtnDeposit.isEnabled = true
//        }
//        "8" -> {
//          binding.eightBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.eightBtnDeposit.isEnabled = true
//        }
//        "9" -> {
//          binding.nineBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.nineBtnDeposit.isEnabled = true
//        }
//        "10" -> {
//          binding.tenBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.tenBtnDeposit.isEnabled = true
//        }
//        "11" -> {
//          binding.elevenBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.elevenBtnDeposit.isEnabled = true
//        }
//        "12" -> {
//          binding.tweleveBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.tweleveBtnDeposit.isEnabled = true
//        }
//        "13" -> {
//          binding.thirteenBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.thirteenBtnDeposit.isEnabled = true
//        }
//        "14" -> {
//          binding.fourteenBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.fourteenBtnDeposit.isEnabled = true
//        }
//        "15" -> {
//          binding.fifteenBtnDeposit.setBackgroundResource(R.drawable.ic_mybooking)
//          binding.fifteenBtnDeposit.isEnabled = true
//        }
//        else -> { // Note the block
//          print("x is neither 1 nor 2")
//        }
//      }
//    }
  }

  val timer = object: CountDownTimer(30000, 1000) {
    override fun onTick(millisUntilFinished: Long) {
      Log.d(TAG, "timer is running")
    }

    override fun onFinish() {
      Log.d(TAG, "timer finished")
      if ((applicationContext as WishKey).openDoorList.isNotEmpty()) {
        val dashboardIntent = Intent(this@DepositKey, CloseDoor::class.java)
        startActivity(dashboardIntent)
      }else {
        Toast.makeText(this@DepositKey, "Please select any key", Toast.LENGTH_LONG).show()
      }
    }

  }

  private fun disableButton() {
    binding.oneBtnDeposit.isEnabled = false
    binding.twoBtnDeposit.isEnabled = false
    binding.threeBtnDeposit.isEnabled = false
    binding.fourBtnDeposit.isEnabled = false
    binding.fiveBtnDeposit.isEnabled = false
    binding.sixBtnDeposit.isEnabled = false
    binding.sevenBtnDeposit.isEnabled = false
    binding.eightBtnDeposit.isEnabled = false
    binding.nineBtnDeposit.isEnabled = false
    binding.tenBtnDeposit.isEnabled = false
    binding.elevenBtnDeposit.isEnabled = false
    binding.tweleveBtnDeposit.isEnabled = false
    binding.thirteenBtnDeposit.isEnabled = false
    binding.fourteenBtnDeposit.isEnabled = false
    binding.fifteenBtnDeposit.isEnabled = false
  }

  override fun onBackPressed() {
  }

  private fun hideInput() {

    var imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    imm.hideSoftInputFromWindow(binding.etRitmDeposit.windowToken,0)

  }
}