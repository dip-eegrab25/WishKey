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

import com.example.myapplication.databinding.ActivityAuthenticationPageBinding
import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint
import org.json.JSONObject

@AndroidEntryPoint
class AuthenticationPage : AppCompatActivity() {

  private val TAG = AuthenticationPage::class.java.name
  private val viewModel: MainViewModel by viewModels()
  private lateinit var binding: ActivityAuthenticationPageBinding

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding =ActivityAuthenticationPageBinding.inflate(layoutInflater)
    setContentView(binding.root)
    startIdealStateTimer()
    binding.btnActivate.setOnClickListener {
      val activationCode =binding.edtActivationCode.text.toString()
      val firstTimePin =binding.pinviewFirstTimePin.text.toString()
      val conformTimePin =binding.pinviewConformPin.text.toString()
      if (firstTimePin == conformTimePin)
      {
        Log.d("AuthPage", "useremail is " + (applicationContext as WishKey).useremail)
        Log.d("AuthPage", "conformpin is " + conformTimePin)
        //Log.d("AuthPage", "useremail is " + rfid)
        Log.d("AuthPage", "activation is " + activationCode)
        ActivateUserApiRequest((applicationContext as WishKey).rfid,(applicationContext as WishKey).useremail,activationCode,conformTimePin)
        cancelIdealStateTimer()
      }else
      {
        //Toast.makeText(this, "Please enter your correct pin", Toast.LENGTH_LONG).show()
        showCustomToast("Pin not matched")
      }
    }
  }
  override fun onBackPressed() {
    super.onBackPressed()
    // Do nothing
    val intent = Intent(this@AuthenticationPage, MainActivity::class.java)
    startActivity(intent)
    finish()
  }
  private fun ActivateUserApiRequest(rfid: String, email: String,ac_code:String,pin:String) {
//    val repository = Repository()
//    val viewModelFactory = MainViewModelFactory(repository)
//    viewModel = ViewModelProvider(this, viewModelFactory).get(MainViewModel::class.java)
    viewModel.pushActivateUserData(rfid, email, ac_code, pin)

    viewModel.myResponseActivateUser.observe(this, Observer { response->
      if (response.isSuccessful) {
        Log.d("Main", "door close response is " + response.body().toString())
        Log.d("Main", "door close response code is " + response.code().toString())
        val jsonString = Gson().toJson(response.body())
        val obj = JSONObject(jsonString)
        Log.d(TAG, response.body().toString())
        val success = obj.getString("success")
        if (success == "true")
        {
          val intent = Intent(this@AuthenticationPage, MainActivity::class.java)
          intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
          startActivity(intent)
        }
      }
      else {
//
        Toast.makeText(this, response.errorBody().toString(), Toast.LENGTH_SHORT).show()
      }

    })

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
  val timer1 = object: CountDownTimer(60000, 1000) {
    override fun onTick(millisUntilFinished: Long) {
      Log.d(TAG, "Authentication Page timer is running")
    }

    override fun onFinish() {
      val intent = Intent(this@AuthenticationPage, MainActivity::class.java)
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