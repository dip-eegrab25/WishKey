package com.example.myapplication.UiActivities

import android.os.Bundle
//import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible

import com.example.myapplication.R
import com.example.myapplication.databinding.ActivityConfigBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ConfigActivity : AppCompatActivity() {
  private lateinit var binding:ActivityConfigBinding
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding= ActivityConfigBinding.inflate(layoutInflater)
    setContentView(binding.root)

    binding.layout2.isVisible = false

    binding.buttonYes.setOnClickListener {
      binding.layout2.visibility
  }
}
}
