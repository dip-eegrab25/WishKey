package com.example.myapplication.UiActivities

import android.content.DialogInterface
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.util.Log
import android.widget.Toast
//import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.eegrab.mqtttest.ViewModel.MainViewModel
import com.eegrab.mqtttest.ViewModel.MainViewModelFactory
import com.eegrab.post_project.repository.Repository
import com.example.myapplication.Mqtt.MQTTClientBuilder

import com.example.myapplication.R
import com.example.myapplication.WishKey

import com.example.myapplication.databinding.ActivityCloseDoorBinding

import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint
import org.eclipse.paho.client.mqttv3.IMqttActionListener
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.IMqttToken
import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttException
import org.eclipse.paho.client.mqttv3.MqttMessage
import org.json.JSONObject
import java.util.Locale

@AndroidEntryPoint
class CloseDoor : AppCompatActivity(),TextToSpeech.OnInitListener {

  private val TAG = CloseDoor::class.java.name
  private lateinit var binding: ActivityCloseDoorBinding
  private lateinit var viewModel: MainViewModel
  private lateinit var mediaPlayer: MediaPlayer
  private lateinit var mediaPlayer1: MediaPlayer
  private lateinit var mainHandler: Handler
  private lateinit var runnable: Runnable
  var speakHandler:Handler?=null
  var r:Runnable?=null
  private var mqttClientBuilder: MQTTClientBuilder?=null

  private var tts:TextToSpeech?=null

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding=ActivityCloseDoorBinding.inflate(layoutInflater)
    setContentView(binding.root)
    speakHandler = Handler()
    tts = TextToSpeech(this, this)
    //TextToSpeechInstance.getInstance(applicationContext)
    //mediaPlayer = MediaPlayer.create(this, R.raw.booking)
    //mediaPlayer1 = MediaPlayer.create(this, R.raw.release)

    mqttClientBuilder = MQTTClientBuilder.getInstance(applicationContext)

    if ((applicationContext as WishKey).depositRfid) //keys deposit through card//
    {
      Log.d(TAG, "depositRfid function is called")
      mqttClientBuilder?.publish("akm/s2d/emlock", "11,0")
      Log.d("ab", "1234")
      binding.textview5Close.text = "Please deposit the key in the assigned position by\n"+ (applicationContext as WishKey).listno.joinToString(separator = ",")+ "\nand close the Digital Key Locker door securely"
      Handler().postDelayed({speakOut(binding.textview5Close.text.toString())},3000)
      (applicationContext as WishKey).listno.forEach {                              //listno.joinToString(separator = ",")      keysList
        //Thread.sleep(2000)
        mqttClientBuilder?.publish("akm/s2d/emlock", "11," + it.toString(), 500)
        Log.d(TAG, "keys pushed" + it.toString())

      }
      //subscribe("akm/d2s/kcheck")
    }
    else if ((applicationContext as WishKey).keyCard) //key deposit through single key//
    {
      Log.d(TAG, "keydeposit function is called")
      mqttClientBuilder?.publish("akm/s2d/emlock", "11,0")


      //openDoorOnRequest(nfcKeyNo)
      binding.textview5Close.text = "Please deposit the key in the assigned position by ${(applicationContext as WishKey)}. and close the Digital Key Locker door securely"
      //timer1.start()
    }
    else //keys booking function//
    {

      binding.textview5Close.text = "Please collect the key in the assigned position by ${(applicationContext as WishKey).listno.joinToString(",")}. and close the Digital Key Locker door securely"
      Handler().postDelayed({speakOut(binding.textview5Close.text.toString())},3000)


      //subscribe("akm/d2s/kcheck")
      (applicationContext as WishKey).keyDeposit ="true"
      openDoor()
    }

//



    //speakOut(binding.textview5Close.text.toString())



    //mqttClientBuilder?.connect()
    
    mqttClientBuilder?.let {

      mqttClientBuilder?.setCallBack(object : MqttCallback{

        override fun connectionLost(cause: Throwable?) {

        }

        override fun messageArrived(topic: String?, message: MqttMessage?) {

          val topictxt = topic.toString()
          Log.d(TAG, "topicText :$topictxt")
          Log.d(TAG, "Sign in message a${message.toString()}a from topic: $topic")
          var b = message.toString()
          Log.d(TAG, "b value is " + b)
          val list: List<String> = b.split(",").toList()
          val list1 = list[0].substring(1)
          //onDestroy()
          Log.d(TAG, "list value is " + list1.toString())


//                if (topictxt == "akm/d2s/kcheck") //this topic is for deposit key//
//                {
////                    val list: List<String> = message.toString().split(",").toList()
//                    val list: List<String> = b.split(",").toList()
//                    Log.d("list", list.toString())
//                    val list1 = list[1]
//
//                    Log.d("key no", list1)
//                    if (list1 in mybookingList && list[2] == "0") {
//                        //releaseApiCall(list1) //--asked to remove api call
//
//                        Log.d("kid1", "wait")
//                        list1.forEach {                              //listno.joinToString(separator = ",")      keysList
//                            //Thread.sleep(2000)
//                            publishWithDelay("akm/s2d/emlock", "12," + it.toString(),1000)
//                            //publishWithDelay("akm/s2d/emlock","12," + it.toString(),500)
//                            Log.d(TAG, "keys pushed" + it.toString())
//
//                        }
//
////
//                    }
//                    if (list1 in mybookingList && list[2] == "1")
//                    {
//                        releaseApiCall(list1)
//                        Log.d("api call", "complete")
//
//                    }
//
////                    if (list[2] == keyId) {
////                        keyDeposit = "false"
////                    }
////                    if (keyCard) {
////                        if (list[2] == keyId) {
////                            keyDeposit = "false"
////                        }
////                    }
////                    if (depositRfid) {
////                        if (list[2].toInt() in listno)
////                        {
////                            listno.remove(list[1].toInt())
////                            Log.d(TAG, "deposition list is " + listno)
////                            if (listno.isEmpty()) {
////                                keyDeposit = "false"
////                                textview5Close.text = "Close the Digital Key Locker Door"
////                            } else {
////
////                                textview5Close.text = "Please deposit keys " + listno.joinToString(separator = ",") + " and close the Digital Key Locker Door"
////                            }
////                        } else if (list[1].toInt() !in listno) {
////                            showInvalidKeyAlert()
////                        }
////                    }
//                }
          if (topictxt == "akm/d2s/emlock") //for Main door open and close status//
          {
            val list: List<String> = message.toString().split(",").toList()
            Log.d("12", list[1])
            Log.d("13", list[2])


            if (list[0].substring(0) == "21" &&   list[2].substring(0) == "0" && list[1].substring(0) == "0") {
              Log.d("14", list[2])
//              unsubscribe("akm/d2s/check")
              //onDestroy()
              val dashboardIntent = Intent(this@CloseDoor, ThankYouScreen::class.java)
              startActivity(dashboardIntent)
              finish()
            }
            else if (list[0].substring(0) == "21" && list[2].substring(0) == "1" && list[1].substring(0) == "0")
            {
//              if ((applicationContext as WishKey).keyslot == "empty")
//              {
//                openDoorBooking()
//              }else
//              {
//                openDoorDepositRelease()
//              }
              (applicationContext as WishKey).mainDoorClosed = false
              (applicationContext as WishKey).doorIsOpened = true
              Log.d(TAG, "mainDoorClosed value is " + (applicationContext as WishKey).mainDoorClosed)

            }

          }




        }

        override fun deliveryComplete(token: IMqttDeliveryToken?) {

        }


      })
    }





    //through key id
//        if (keyDeposit == "true") {
//            keyDetails() //--asked to remove api call
//                Log.d(TAG,"keydeposit function is called")
//            openDoorDeposit()
//            textview5Close.text = "Please deposit key and close the Digital Key Locker Door"
//        }





  }
  private fun openDoor() {
    Log.d(
      TAG,
      "open door function is called " + (applicationContext as WishKey).listno.joinToString(separator = ",")
    )       //listno.joinToString(separator = ",")      keysList
    mqttClientBuilder?.publish("akm/s2d/emlock", "11,0")
    playBeep()
    //openDoorDeposit()
    (applicationContext as WishKey).listno.forEach {                              //listno.joinToString(separator = ",")      keysList
      //Thread.sleep(2000)
      mqttClientBuilder?.publish("akm/s2d/emlock", "11," + it.toString(),500)
      Log.d(TAG, "keys pushed" + it.toString())
      //animation()
      //timer1.start()
      //openDoorDeposit()

    }
  }

  private fun openDoorDepositRelease() {
    (applicationContext as WishKey).doorIsOpened = true
    mainHandler = Handler(Looper.getMainLooper())
    runnable = object : Runnable {
      override fun run() {
        if ((applicationContext as WishKey).mainDoorClosed && (applicationContext as WishKey).doorIsOpened) {
          mqttClientBuilder?.publish("akm/s2d/emlock", "11,0")
        }
        //Log.d("1", "success")
        playBeep1()
        mainHandler.postDelayed(
          this,
          2000
        ) // Repeat every 2 seconds (adjust interval as needed)
      }
    }

    // Start the handler to play beep sound initially and then every 5 seconds
    mainHandler.post(runnable)
  }
  private fun openDoorBooking() {
    (applicationContext as WishKey).doorIsOpened = true
    mainHandler = Handler(Looper.getMainLooper())
    runnable = object : Runnable {
      override fun run() {
        if ((applicationContext as WishKey).mainDoorClosed
          && (applicationContext as WishKey).doorIsOpened) {
          mqttClientBuilder?.publish("akm/s2d/emlock", "11,0")
        }
        //Log.d("1", "success")
        playBeep()
        mainHandler.postDelayed(
          this,
          2000
        ) // Repeat every 2 seconds (adjust interval as needed)
      }
    }

    // Start the handler to play beep sound initially and then every 5 seconds
    mainHandler.post(runnable)
  }

  private fun playBeep1() {

    //mediaPlayer1.start()

  }
  private fun playBeep() {

    //mediaPlayer.start()

  }

  var isSpeaking:Boolean = false

//  private fun speakOut(etSpeak:String) //text to speech function//
//
//  {
//
//    Log.d(TAG, "speakOut")
//
//    Thread({
//
//      isSpeaking = true
//
//      while (isSpeaking) {
//
//        TextToSpeechInstance.speak(etSpeak)
//
//        Thread.sleep(2000)
//
//      }
//
//    }).start()
//
//
//
//
//
////    if (tts!=null) {
////
////      tts!!.stop()
////
////    }
////
////    val text = etSpeak
////
////    r = object : Runnable{
////      override fun run() {
////
////
////        tts!!.speak(text, TextToSpeech.QUEUE_ADD, null,"")
////        speakHandler!!.postDelayed(this,5000)
////
////      }
////
////
////    }
////
////    tts!!.speak(text, TextToSpeech.QUEUE_FLUSH, null,"")
////
////    speakHandler!!.postDelayed(r!!,2000)
//
//
//
////    tts!!.setOnUtteranceProgressListener(object : UtteranceProgressListener(){
////      override fun onStart(p0: String?) {
////
////      }
////
////      override fun onDone(p0: String?) {
////
////        speakHandler!!.postDelayed({
////
////          tts!!.speak(text, TextToSpeech.QUEUE_ADD, null,"")
////
////        },2000)
////
////
////
////      }
////
////      override fun onError(p0: String?) {
////
////      }
////
////
////    })
//
//
//  }

//  private fun speakOut(etSpeak:String) //text to speech function//
//
//  {
//
//    isSpeaking = false
//
//    Handler(Looper.getMainLooper()).postDelayed({
//
//      Thread({
//
//        isSpeaking = true
//
//        while (isSpeaking) {
//
//          tts!!.speak(etSpeak,TextToSpeech.QUEUE_FLUSH,null,"")
//
//          //TextToSpeechInstance.speak(etSpeak)
//
//          Thread.sleep(7000)
//
//        }
//
//      }).start()
//
//    },3000)
//
//    Log.d(TAG, "speakOut")
//
//
//
//
//
//
//
////    if (tts!=null) {
////
////      tts!!.stop()
////
////    }
////
////    val text = etSpeak
////
////    r = object : Runnable{
////      override fun run() {
////
////
////        tts!!.speak(text, TextToSpeech.QUEUE_ADD, null,"")
////        speakHandler!!.postDelayed(this,5000)
////
////      }
////
////
////    }
////
////    tts!!.speak(text, TextToSpeech.QUEUE_FLUSH, null,"")
////
////    speakHandler!!.postDelayed(r!!,2000)
//
//
//
////    tts!!.setOnUtteranceProgressListener(object : UtteranceProgressListener(){
////      override fun onStart(p0: String?) {
////
////      }
////
////      override fun onDone(p0: String?) {
////
////        speakHandler!!.postDelayed({
////
////          tts!!.speak(text, TextToSpeech.QUEUE_ADD, null,"")
////
////        },2000)
////
////
////
////      }
////
////      override fun onError(p0: String?) {
////
////      }
////
////
////    })
//
//
//  }

  var t1:Thread?=null

  private fun speakOut(etSpeak:String) //text to speech function//

  {

    isSpeaking = false

    try {

      t1?.interrupt()
      t1?.destroy()

    } catch (ex:Exception) {


    }

    t1= Thread({

      isSpeaking = true

      while (isSpeaking) {

        tts!!.speak(etSpeak,TextToSpeech.QUEUE_FLUSH,null,"")

        //TextToSpeechInstance.speak(etSpeak)

        try {

          Thread.sleep(7000)


        } catch (ex:InterruptedException) {

          isSpeaking = false
          break

        }

      }

    })

    t1!!.start()

//    Handler(Looper.getMainLooper()).postDelayed({
//
//
//
//    },3000)

    Log.d(TAG, "speakOut")







//    if (tts!=null) {
//
//      tts!!.stop()
//
//    }
//
//    val text = etSpeak
//
//    r = object : Runnable{
//      override fun run() {
//
//
//        tts!!.speak(text, TextToSpeech.QUEUE_ADD, null,"")
//        speakHandler!!.postDelayed(this,5000)
//
//      }
//
//
//    }
//
//    tts!!.speak(text, TextToSpeech.QUEUE_FLUSH, null,"")
//
//    speakHandler!!.postDelayed(r!!,2000)



//    tts!!.setOnUtteranceProgressListener(object : UtteranceProgressListener(){
//      override fun onStart(p0: String?) {
//
//      }
//
//      override fun onDone(p0: String?) {
//
//        speakHandler!!.postDelayed({
//
//          tts!!.speak(text, TextToSpeech.QUEUE_ADD, null,"")
//
//        },2000)
//
//
//
//      }
//
//      override fun onError(p0: String?) {
//
//      }
//
//
//    })


  }

  override fun onInit(status: Int) {
    if (status == TextToSpeech.SUCCESS) {
      val result = tts!!.setLanguage(Locale.US)

      if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
        Log.e("TTS","The Language not supported!")
      } else {
//        binding.textview5Close.text = "Please collect the keys ${(applicationContext as WishKey).listno.joinToString(",")} and close the digital key locker securely"
////        isSpeaking = false
////        //TextToSpeechInstance.clearWords()
//
//        Handler().postDelayed({speakOut(binding.textview5Close.text.toString())},2000)


      }
    }else
    {

    }
  }

  override fun onStop() {
    super.onStop()
    //TextToSpeechInstance.clearWords()
    isSpeaking = false
  }

  override fun onDestroy() {
    super.onDestroy()
    //TextToSpeechInstance.clearWords()
    isSpeaking = false
//    mainHandler.removeCallbacks(runnable)
//    mediaPlayer.release()

  }


  override fun onBackPressed() {
    super.onBackPressed()
  }
}