package com.example.myapplication.UiActivities

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Html
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast

import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.getSystemService
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.Adapter.RecyclerNewAdapter
import com.example.myapplication.R
import com.example.myapplication.WishKey

import com.example.myapplication.databinding.ActivitySignInCopyBinding
import dagger.hilt.android.AndroidEntryPoint
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttMessage

@AndroidEntryPoint
class SignInCopy : AppCompatActivity() , CellClickListener{

  private val TAG = SignInCopy::class.java.name
  private var adapter: RecyclerView.Adapter<RecyclerNewAdapter.ViewHolder>? = null
  private var gridLayoutManager: GridLayoutManager? = null
  private lateinit var binding: ActivitySignInCopyBinding
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding= ActivitySignInCopyBinding.inflate(layoutInflater)
    setContentView(binding.root)
    binding.signOutCopy.setOnClickListener {
      cancelIdealStateTimer()
      val intent = Intent(this@SignInCopy, MainActivity::class.java)
      startActivity(intent)
    }

    checkDepositStatus()

    checkKeyStatus()

    Log.d(SignInCopy::class.java.simpleName, "Done Pressed")

//        Handler(Looper.getMainLooper()).postDelayed({
//            //Do something after 100ms
//            val dashboardIntent = Intent(this, DisclaimerActivity::class.java)
//            startActivity(dashboardIntent)
//        }, 15000)

    gridLayoutManager = GridLayoutManager(this,5)
    binding.rvRecyclerView.layoutManager = gridLayoutManager

    binding.root.setOnTouchListener{ v,event->

      if (event.action == MotionEvent.ACTION_DOWN) {
        hideInput()
      }
      false


    }


    adapter = RecyclerNewAdapter(this@SignInCopy,this)
    binding.rvRecyclerView.adapter = adapter

    binding.firstNameKeysCopy.text = (applicationContext as WishKey).firstName
    binding.lastNameKeysCopy.text = (applicationContext as WishKey).lastName
    binding.emailKeysCopy.text = (applicationContext as WishKey).useremail
    binding.etRitmKeysCopy.setText((applicationContext as WishKey).ritm)

    binding.etRitmKeysCopy.setOnEditorActionListener { v,actionId,event->

      if (actionId == EditorInfo.IME_ACTION_DONE) {

        Log.d(SignInCopy::class.java.simpleName, "Done Pressed")

        hideInput()
      }

      true

    }

    binding.etRitmKeysCopy.setOnFocusChangeListener { v, hasFocus ->

      if (!hasFocus) {

        hideInput()
      }
    }
    //etRitmKeysCopy.isEnabled=false



//        firstNameWelcomeKeysCopy.text = firstName + " " + lastName


    val first = "Welcome "
    val name = "<font color=${resources.getColor(R.color.colorPrimary)}>${(applicationContext as WishKey).firstName} ${(applicationContext as WishKey).lastName}</font>"
    val last = " to our EEGRAB Key Management Locker."
    binding.textViewKeyCopy.setText(Html.fromHtml(first + name + last))





    //sample list value


//        //calling recycler view adapter
//        postToList(listOf(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15))
//        Log.d("Main",noList.toString())
////        gridLayoutManager = GridLayoutManager(applicationContext,5, LinearLayoutManager.VERTICAL,false)
//        gridLayoutManager = GridLayoutManager(this,5)
//        rv_recyclerView?.layoutManager = gridLayoutManager
//        //rv_recyclerView.layoutManager = LinearLayoutManager(this)
//        rv_recyclerView.adapter = RecyclerAdapter(noList)
//        RecyclerAdapter(noList).notifyDataSetChanged()
//        //recycler view adapter end


    //spinner
    val languages = resources.getStringArray(R.array.Languages)
    val spinner = binding.spinner1Copy

    spinner.setOnFocusChangeListener { v, hasFocus ->

      if (hasFocus) {

        hideInput()
      }
    }

    spinner.setOnTouchListener { v, event ->
      if (event.action == MotionEvent.ACTION_DOWN) {
        hideInput()
      }
      false
    }

    if (spinner != null && (applicationContext as WishKey).bookingkey == "true") {
      val adapter = ArrayAdapter(this,
        android.R.layout.simple_spinner_item, languages)
      adapter.setDropDownViewResource(R.layout.spinner_list)
      spinner.adapter = adapter
      val spinnerPosition: Int = adapter.getPosition((applicationContext as WishKey).reason)

//set the default according to value

//set the default according to value
      spinner.setSelection(spinnerPosition)
      spinner.onItemSelectedListener = object :
        AdapterView.OnItemSelectedListener {
        override fun onItemSelected(parent: AdapterView<*>,
                                    view: View, position: Int, id: Long) {
          if (position!=0) {
//                        Toast.makeText(this@SignInActivity,
//                                getString(R.string.selected_item) + " " +
//                                        "" + languages[position], Toast.LENGTH_SHORT).show()
            Log.d("Main", "selected item is " + languages[position])
            (applicationContext as WishKey).reason = languages[position].toString()
            //enableButton()
            //binding.constraintLayoutKeysSignIn.isVisible = true
          }
          else {
            //disableButton()
            //binding.constraintLayoutKeysSignIn.isVisible = false
          }
        }



        override fun onNothingSelected(parent: AdapterView<*>) {
          // write code to perform some action
        }
      }
    }
    //spinner
    if (spinner != null && (applicationContext as WishKey).keyDeposit == "false") {

      //binding.constraintLayoutKeysSignIn.isVisible = true
//
    }
//    MainActivity.Singleton.mqttClient?.setCallback(object : MqttCallback {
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
//      }
//
//      override fun deliveryComplete(token: IMqttDeliveryToken?) {
//
//      }
//    })
  }
  private fun startIdealStateTimer() {
    timer2.start()
  }

  private fun cancelIdealStateTimer() {
    timer2.cancel()
  }


  val timer2 = object: CountDownTimer(60000, 1000) {
    override fun onTick(millisUntilFinished: Long) {
      Log.d(TAG, "Keys Screen timer is running")
    }

    override fun onFinish() {
      val intent = Intent(this@SignInCopy, SignOutScreen::class.java)
      startActivity(intent)
    }
  }

  private fun checkKeyStatus() {
    if ((applicationContext as WishKey).listno.isNotEmpty()) {
      binding.tvTimer.isVisible = true
      timer1.cancel()
      timer1.start()
    }
  }

  private fun checkDepositStatus() {
    if ((applicationContext as WishKey).depositRfid)    {
      //etRitmKeysCopy.isEnabled = true
      //spinner1Copy.isEnabled = true
      binding.etRitmKeysCopy.isVisible = true
      binding.spinner1Copy.isVisible = true
      //binding.constraintLayoutKeysSignIn.isVisible = true
    }
  }

  override fun onCellClickListener() {
//        Toast.makeText(this,"Cell clicked", Toast.LENGTH_SHORT).show()
//        Log.d("Main", "Cell clicked")
    binding.tvTimer.isVisible = true
    timer1.cancel()
    timer1.start()
  }

  val timer1 = object: CountDownTimer(5000, 1000) {
    override fun onTick(millisUntilFinished: Long) {
      var min = millisUntilFinished / 1000 / 60
      var secs = millisUntilFinished / 1000
      binding.tvTimer.text = "$min : $secs"
      Log.d(TAG, "time remaining is $min : $secs")
      Log.d(TAG, "timer is running")
    }
    override fun onFinish() {
      Log.d(TAG, "timer finished")
      binding.tvTimer.isVisible = false
      if ((applicationContext as WishKey).listno.isNotEmpty()) {
        if (!(applicationContext as WishKey).depositRfid)   {
          val msg: String = binding.etRitmKeysCopy.text.toString()
          if(msg.trim().length>0) {
            (applicationContext as WishKey).ritm = binding.etRitmKeysCopy.text.toString()

          }
          cancelIdealStateTimer()
          val dashboardIntent = Intent(this@SignInCopy, DisclaimerActivity::class.java)
          startActivity(dashboardIntent)
        } else {
          cancelIdealStateTimer()
          val dashboardIntent = Intent(this@SignInCopy, CloseDoor::class.java)
          startActivity(dashboardIntent)
        }
      }else {
        Toast.makeText(this@SignInCopy, "Please select any key", Toast.LENGTH_LONG).show()
      }
    }

  }

  override fun onBackPressed() {
    super.onBackPressed()
  }

  private fun hideInput() {

    var imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    imm.hideSoftInputFromWindow(binding.etRitmKeysCopy.windowToken,0)

  }
}


interface CellClickListener {
  fun onCellClickListener()
}