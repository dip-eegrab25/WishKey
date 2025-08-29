package com.example.myapplication.UiActivities

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.view.Gravity
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
//import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.eegrab.mqtttest.ViewModel.MainViewModel
import com.eegrab.mqtttest.ViewModel.MainViewModelFactory
import com.eegrab.post_project.repository.Repository
import com.example.myapplication.R
import com.example.myapplication.WishKey
import com.example.myapplication.databinding.ActivityLogInPageBinding
import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint
import okhttp3.ResponseBody
import org.json.JSONObject

@AndroidEntryPoint
class LogInPage : AppCompatActivity() {

  private val TAG = LogInPage::class.java.name
  private val viewModel : MainViewModel by viewModels()
  var counter =0
  private lateinit var binding: ActivityLogInPageBinding
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding=ActivityLogInPageBinding.inflate(layoutInflater)
    setContentView(binding.root)
    binding.btnSubmit.setOnClickListener {
      val userPin = binding.userPinView.getOTP()
      val pinAsInt = userPin.toInt()

      if (pinAsInt == (applicationContext as WishKey).logInPin)
      {

        Log.d(LogInPage::class.java.name, "onCreate: " + pinAsInt)
        val intent = Intent(this@LogInPage, ChoiceScreen::class.java)
        startActivity(intent)
        cancelIdealStateTimer()

      }else
      {
        showCustomToast("Incorrect Pin")
        counter++
        if (counter == 3)
        {

          //binding.userPinView.NUM_ARRAY.add("Reset")
          binding.userPinView.refreshData(this@LogInPage)



          //binding.btnReset.isVisible = true
//          binding.btnReset.setOnClickListener {
//
//            ResetPinApiRequest((applicationContext as WishKey).sapid)
//            //Log.d((applicationContext as WishKey).TAG, "reset pin is called")
//          }
          counter =0
        }
      }
    }

    binding.signOutCopy.setOnClickListener {

      var intent = Intent(this@LogInPage,MainActivity::class.java)
      intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
      startActivity(intent)
    }

  }


   fun ResetPinApiRequest(sapid:String) {
    Log.d(TAG, "$sapid")
    val repository = Repository()
//    val viewModelFactory = MainViewModelFactory(repository)
//    viewModel = ViewModelProvider(this, viewModelFactory).get(MainViewModel::class.java)
    viewModel.pushResetPinData(sapid)

    viewModel.myResponseResetPin.observe(this, Observer { response->
      if (response.isSuccessful && response.code() == 200) {

        val rBody:ResponseBody? = response.body()

        rBody?.let {

          try {

            var respString = rBody.string()

            if (respString.length>0) {

              var indexStart = respString.indexOf("{")

              if (indexStart!=-1) {

                var jsonString:String? = respString.substring(indexStart)

                Log.d(TAG, "ResetPinApiRequest: " + jsonString)

                jsonString?.let {

                  if (!jsonString.equals("")) {

                    val obj = JSONObject(jsonString)

                    val success:String = obj.getString("success")

                    if (success.equals("true")) {

                      showCustomToast("You new pin has been send in your registered email id successfully")
                      val intent = Intent(this@LogInPage, AuthenticationPage::class.java)
                      //intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
                      startActivity(intent)
                      finish()


                    } else {

                      showCustomToast("Error sending reset mail")
                      //val intent = Intent(this@LogInPage, MainActivity::class.java)
                      //startActivity(intent)


                    }

                  } else {

                    Log.d(TAG, "Error: Empty Json")
                  }
                }

              } else {

                Log.d(TAG, "ResetPinApiRequestError: Invalid index")
              }
            } else {

              Log.d(TAG, "Invalid Response")
            }




          } catch (e:Exception) {

            Log.d(TAG, "Error" + e.message)

          }

        }
//        Log.d("Main", "door close response is " + response.body().toString())
//        val jsonString = Gson().toJson(response.body())
//        val obj = JSONObject(jsonString)
//        Log.d(TAG, response.body().toString())
//        val success = obj.getString("success")
//        if (success == "true")
//        {
//          showCustomToast("You new pin has been send in your registered email id successfully")
//          val intent = Intent(this@LogInPage, MainActivity::class.java)
//          startActivity(intent)
//        }
      }
      else {
//
        showCustomToast("Something is wrong please try again")
      }

    })

  }

  override fun onBackPressed() {
    //super.onBackPressed()
    val intent = Intent(this@LogInPage, MainActivity::class.java)
    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
    startActivity(intent)
    //finish()
  }
  private fun showCustomToast(message: String) {
    val inflater = layoutInflater
    val layout = inflater.inflate(R.layout.custom_toast, findViewById(R.id.custom_toast_container))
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
  val timer1 = object: CountDownTimer(30000, 1000) {
    override fun onTick(millisUntilFinished: Long) {
      Log.d(TAG, "Log In timer is running")
    }

    override fun onFinish() {
      val intent = Intent(this@LogInPage, MainActivity::class.java)
      startActivity(intent)
    }
  }

  private fun startIdealStateTimer() {
    timer1.start()
  }


  private fun cancelIdealStateTimer() {
    timer1.cancel()
  }
}