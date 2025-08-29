package com.example.myapplication.UiActivities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
//import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.R
import com.example.myapplication.databinding.ActivityInvalidUserBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class InvalidUser : AppCompatActivity() {
  private lateinit var errorMsg: String
  private lateinit var binding:ActivityInvalidUserBinding
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding= ActivityInvalidUserBinding.inflate(layoutInflater)
    setContentView(binding.root)
    errorMsg = intent.getStringExtra("errorMsg") ?: "Invalid User"

    binding.tvInvalidUser.text = errorMsg



    Handler(Looper.getMainLooper()).postDelayed({
//            //Do something after 100ms
      val intent = Intent(this@InvalidUser, MainActivity::class.java)
      startActivity(intent)
    }, 500)

  }
}