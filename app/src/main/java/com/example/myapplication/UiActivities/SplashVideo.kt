package com.example.myapplication.UiActivities

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.widget.VideoView

import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.R
import com.example.myapplication.databinding.ActivitySplashVideoBinding

class SplashVideo : AppCompatActivity() {
  private lateinit var videoView: VideoView
  private lateinit var binding:ActivitySplashVideoBinding
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding=ActivitySplashVideoBinding.inflate(layoutInflater)
    setContentView(binding.root)


    binding.rootView.setOnClickListener {
      // Start the NextActivity when the screen is tapped
      val intent = Intent(this, MainActivity::class.java)
      startActivity(intent)
    }

    videoView = binding.videoView
    val videoPath = "android.resource://" + packageName + "/" + R.raw.large
    videoView.setVideoPath(videoPath)

    videoView.setOnPreparedListener { mediaPlayer: MediaPlayer ->
      mediaPlayer.isLooping = true // Loop the video
      videoView.start() // Start playing the video
    }

  }
}