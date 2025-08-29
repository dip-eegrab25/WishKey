package com.example.myapplication.UiActivities

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import android.view.View
import android.widget.Toast

import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.eegrab.mqtttest.ViewModel.MainViewModel
import com.eegrab.mqtttest.ViewModel.MainViewModelFactory
import com.eegrab.post_project.api.RetrofitInstance
import com.eegrab.post_project.repository.Repository
import com.example.myapplication.Mqtt.MQTTClientBuilder
import com.example.myapplication.R
import com.example.myapplication.WishKey

import com.example.myapplication.databinding.ActivityThankYouScreenBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttMessage
import java.util.Locale

@AndroidEntryPoint
class ThankYouScreen : AppCompatActivity() ,TextToSpeech.OnInitListener{


  private lateinit var binding:ActivityThankYouScreenBinding
  private val viewModel: MainViewModel by viewModels()
  private lateinit var mainHandler: Handler
  private var tts: TextToSpeech? = null
  private val errorKeySet = mutableSetOf<String>()
  private var speakHandler:Handler?=null
  private var r:Runnable?=null

  private lateinit var mqttClientBuilder:MQTTClientBuilder

  private var responseList:MutableList<String> = mutableListOf()

  private var allKeysSet:MutableSet<String> = mutableSetOf()

  private val unusualKeySet:MutableSet<String> = mutableSetOf<String>()

  private val currentUnusualKeySet:MutableSet<String> = mutableSetOf<String>()

  private val currentUnusualUnKeySet:MutableSet<String> = mutableSetOf<String>()

  private val currentUnusualUnKeySetBooking:MutableSet<String> = mutableSetOf<String>()





  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding=ActivityThankYouScreenBinding.inflate(layoutInflater)
    setContentView(binding.root)

    //TextToSpeechInstance.getInstance(applicationContext)

    speakHandler = Handler()

    getSharedPreferences("Info",Context.MODE_PRIVATE)
      .getStringSet("unusualKeys",null)?.let { unusualKeySet?.addAll(it) }

    Log.d(TAG, "onCreate: " + unusualKeySet.toString())

    tts = TextToSpeech(this, this)


//    isSpeaking = false
//    //TextToSpeechInstance.clearWords()
//    speakOut(getString(R.string.please_wait_while_we_are_processing))

    (applicationContext as WishKey).counter =1
    (applicationContext as WishKey).mainRequest.clear()
    (applicationContext as WishKey).mainResponse.clear()
    (applicationContext as WishKey).allBookingSuccess = false
    (applicationContext as WishKey).newListItem.clear()
//        current_bookingsList.forEach {
//            listno.add(it.toInt())
//        }

    mqttClientBuilder = MQTTClientBuilder.getInstance(applicationContext)
    //mqttClientBuilder.subscribe("akm/d2s/emlock")
    mqttClientBuilder.subscribe("akm/d2s/kcheck")

    mqttClientBuilder.setCallBack(object : MqttCallback {

      override fun messageArrived(topic: String?, message: MqttMessage?) {

        manipulateData(topic,message)

      }

      override fun connectionLost(cause: Throwable?) {
        Log.d(TAG, "Connection lost ${cause.toString()}")
        val intent = Intent(this@ThankYouScreen, MainActivity::class.java)
        startActivity(intent)

      }

      override fun deliveryComplete(token: IMqttDeliveryToken?) {

      }
    })

    allKeysSet.addAll((applicationContext as WishKey).current_bookingsListCopy)
    allKeysSet.addAll((applicationContext as WishKey).mybookingListCopy)
    allKeysSet.addAll((applicationContext as WishKey).listno)

    Log.d(TAG, "onCreate: " + allKeysSet.toString())

    checkKeys()





    //subscribe("akm/d2s/kcheck")

//    (applicationContext as WishKey).current_bookingsList.forEach {      //use for to know key status in booking and deposit time//                        //listno.joinToString(separator = ",")      keysList
//      //for loop untill list finish
//
//      //publishWithDelay("akm/s2d/emlock", "12," + it.toString(),600)
//      if (it in mainRequest)
//      {
//
//      }else{
//        mainRequest.add(it)
//      }
//
//    }
//    (applicationContext as WishKey).mybookingList.forEach {      //use for to know key status in booking and deposit time//                        //listno.joinToString(separator = ",")      keysList
//      //for loop untill list finish
//
//      //publishWithDelay("akm/s2d/emlock", "12," + it.toString(),600)
//      if (it in mainRequest)
//      {
//
//      }else{
//        mainRequest.add(it)
//      }
//
//    }
//
//
//    (applicationContext as WishKey).listno.forEach {      //use for to know key status in booking and deposit time//                        //listno.joinToString(separator = ",")      keysList
//      //for loop untill list finish
//      if (it.toString() in mainRequest)
//      {
//
//      }else{
//        mainRequest.add(it.toString())
//      }
////            Log.d("list", "$listno")
////            Log.d("123", "$keyslot")
////
////            publishWithDelay("akm/s2d/emlock", "12," + it.toString(),600)
////            counter =0
//    }
//    mainRequest.forEach {
//
//
//      mqttClientBuilder.publish("akm/s2d/emlock", "12," + it.toString(),600)
//    }


//    if (keyCard) //use for single key deposit to know key status//
//    {
//      mqttClientBuilder.publish("akm/s2d/emlock", "12," + nfcKeyNo.toString(),600)
//
//    }


//    (applicationContext as WishKey).mqttClient!!.setCallback(object : MqttCallback {
//
//      override fun messageArrived(topic: String?, message: MqttMessage?) {
//        val topictxt = topic.toString()
//        Log.d((applicationContext as WishKey).TAG, "topicText :$topictxt")
//        Log.d((applicationContext as WishKey).TAG, "Sign in message a${message.toString()}a from topic: $topic")
//        var b = message.toString()
//        val listString: List<String> = b.split(",").toList()
//        val listDoor =listString[1]
//
//        Log.d((applicationContext as WishKey).TAG, "b value is " + b)
//        var wrongIndex = b.lastIndex
//        var two = b[wrongIndex]
////                if(two == '2')
////                {
////                if(listDoor in mybookingList )
////                {
////
////                }else {
////                    if (listDoor.toInt() in listno)
////                    {
////
////                    }else{
////                        Log.d("ifblock", "b value is " + two)
//////                    if (!doorStatus)
//////                   {
//////                       publish("akm/s2d/emlock", "11,0")
//////                   }
////                        Log.d("string", listDoor)
////                        //doorStatus = true
////                        newMyBooking.add(listDoor)
////                        return
////                    }
////
////                }
////                }
//        Log.d("doorProblem","DoorProblem")
//
//        val list: List<String> = b.split(",").toList()
//        val listHead =list[0]
//        val listMid =list[1]
//        val listLast =list[2]
//
//        if (b in mainResponse)
//        {
//
//        }else
//        {
//          mainResponse.add(b)
//        }
//
//
//        if (topictxt == "akm/d2s/kcheck" && keyslot == "empty") //for key booking time//
//        {
//          if (mainRequest.size == mainResponse.size)
//          {
//            counter++
//            Log.d("mainResponceForBooking","$mainResponse")
//            mainResponse.forEach {
//              if (counter <3)
//              {
//                var responsec =it.lastIndex
//                var responseLastIndex =it[responsec]
//
//                if (responseLastIndex == '2' || responseLastIndex == '1')
//                {
//
//                  if (!doorStatus)
//                  {
//                    publish("akm/s2d/emlock", "11,0")
//                    doorStatus = true
//                  }
//                  var listKeyNo: List<String> = it.split(",").toList()
//                  var keyNo =listKeyNo[1]
//                  Log.d("res","$keyNo")
//                  publish("akm/s2d/emlock", "11," + keyNo)
//                  allBookingSuccess =true
//                }
//              }
//              else
//              {
//                var responsec =it.lastIndex
//                var responseLastIndex =it[responsec]
//                var key = it[3]
//                Log.d("key","$key")
//
//                if (responseLastIndex == '2' || responseLastIndex == '1')
//                {
//                  Log.d("bookingLast","$responseLastIndex")
//                  var listKeyNo: List<String> = it.split(",").toList()
//                  var keyNo =listKeyNo[1]
//                  if (keyNo.toInt() in listno) {
//                    Log.d("releaseKey", "${keyNo}")
//                    releaseApiRequest(keyNo)
//                  }
//
//                  Log.d("res","$keyNo")
//                  //publish("akm/s2d/emlock", "11," + keyNo)
//                  releaseUnApiRequest(keyNo)
//                  allBookingSuccess =true
//                }
//              }
//            }
//
//
//            if (!allBookingSuccess)
//            {
//              Log.d("111","success")
//              binding.textview5.text =("Thank you for using the Digital Key Locker.")
//              speakOut(binding.textview5.text as String)
//              if (keyslot == "empty")
//              {
//                Handler(Looper.getMainLooper()).postDelayed({
//                  //Do something after 100ms
//                  val intent = Intent(this@ThankYouScreen, MainActivity::class.java)
//                  startActivity(intent)
//                }, 10000)
//
//              }
//
//            }
//            if (allBookingSuccess && counter == 3)
//            {
//              Log.d("bookingend","$counter")
//              binding.textview5.text =("Unusual activity detected")
//              speakOut(binding.textview5.text as String)
//
//              Handler(Looper.getMainLooper()).postDelayed({
//                //Do something after 100ms
//                val intent = Intent(this@ThankYouScreen, MainActivity::class.java)
//                startActivity(intent)
//              }, 10000)
//
//
//            }
//          }
//
//        }
//
//        if (topictxt == "akm/d2s/kcheck" && keyslot == "filled") //for key deposit time//
//        {
//          if (mainRequest.size == mainResponse.size)
//          {
//            counter++
//            Log.d("mainResponceForRelease","$mainResponse")
//
//
//            mainResponse.forEach {
//              if (counter <3)
//              {
//                var responsec =it.lastIndex
//                var responseLastIndex =it[responsec]
//
//                if (responseLastIndex == '2' || responseLastIndex == '0' || responseLastIndex == '1')
//                {
//                  var listKeyNo: List<String> = it.split(",").toList()
//                  val keyNo =listKeyNo[1]
//
//                  if (responseLastIndex == '2') //unusual activity,incorrect slots
//                  {
//                    val KeyNo1 = keyNo
//                    Log.d("1","$KeyNo1")
//                    Log.d("333","$keyNo")
//                    doorOpen(KeyNo1)
//                    allBookingSuccess = true
//                    unusualKeySet.add(KeyNo1)
//
//
//                  }else
//                  {
//                    if (keyNo.toInt() in listno)
//                    {
//                      if (responseLastIndex == '0')
//                      {
//                        doorOpen(keyNo)
//                        Log.d("222","$keyNo")
//                        allBookingSuccess =true
//                      }else
//                      {
//                        Log.d("rele1","relaeas1")
//                        releaseApiRequest(keyNo)
//                      }
//                    }
//                    else
//                    {
//                      if (responseLastIndex == '1')
//                      {
//                        Log.d("111","$keyNo")
//                        doorOpen(keyNo)
//                        allBookingSuccess =true
//                      }
//
//                    }
//
//                  }
//
//                }
//              }
//              //after counter 3 else part
//              else
//              {
//                var responsec =it.lastIndex
//                var responseLastIndex =it[responsec]
//
//                if (responseLastIndex == '2' || responseLastIndex == '0' || responseLastIndex == '1')
//                {
//                  var listKeyNo: List<String> = it.split(",").toList()
//                  var keyNo =listKeyNo[1]
//
//
//                  if (responseLastIndex == '2')
//                  {
//
////                    unusualKeySet.add(keyNo)
////
////                    Log.d(ThankYouScreen::class.java.name, "messageArrived: " + unusualKeySet)
//
//                    releaseUnDepositApiRequest(keyNo)
//                    allBookingSuccess =true
//                  }else
//                  {
//                    if (keyNo.toInt() in listno)
//                    {
//                      if (responseLastIndex == '0')
//                      {
//                        releaseUnDepositApiRequest(keyNo)
//                        allBookingSuccess =true
//                      }else
//                      {
//                        Log.d("rele","relaeas2")
//                        releaseApiRequest(keyNo) //api call
//                      }
//                    }
//                    else
//                    {
//                      if (responseLastIndex == '1')
//                      {
//                        releaseUnDepositApiRequest(keyNo)
//                        allBookingSuccess =true
//                      }
//
//                    }
//
//                  }
//
//                }
//
//
//              }
//            }
//
//            if (!allBookingSuccess)
//            {
//              binding.textview5.text =("Thank you for using the Digital Key Locker.")
//              speakOut(binding.textview5.text as String)
//              Handler(Looper.getMainLooper()).postDelayed({
//                //Do something after 100ms
//                val intent = Intent(this@ThankYouScreen, MainActivity::class.java)
//                startActivity(intent)
//              }, 10000)
//
//            }
//            if (allBookingSuccess && counter == 3)
//            {
//
//              binding.warningImg.visibility = View.VISIBLE
//
//              sendAlertMail(unusualKeySet)
//              binding.textview5.text =("Security Alert: Unauthorized activity has been detected on your account. For your protection, one more failed attempt may result in temporary account suspension.")
//              speakOut(binding.textview5.text as String)
//              Handler(Looper.getMainLooper()).postDelayed({
//                //Do something after 100ms
//                val intent = Intent(this@ThankYouScreen, MainActivity::class.java)
//                startActivity(intent)
//              }, 10000)
//
//            }
//          }
//
//
//        }
//
//
//
//        if (topictxt == "akm/d2s/emlock" && listHead == "21" && listMid == "0" && listLast == "0") //when main door close function
//        {
//          mainResponse.clear()
//          Log.d("text","closeMainDoor")
//          doorStatus = false
//          allBookingSuccess =false
//          newCurrentBooking.clear()
//          newMyBooking.clear()
//          binding.textview5.text =("Please wait while we are processing......")
//          speakOut(binding.textview5.text as String)
//          mainRequest.forEach {
//            publish("akm/s2d/emlock", "12," + it)
//          }
//
//          keysOnHold.clear()
//        }
//        if (topictxt == "akm/d2s/emlock" && listHead == "21" && listMid == "0" && listLast == "1" && keyslot == "empty") //when main door close function for key booking time//
//        {
//          binding.textview5.text =("Please collect the key in the assigned position and it's your last chance")
//          speakOut(binding.textview5.text as String)
//
//
//        }
//        if (topictxt == "akm/d2s/emlock" && listHead == "21" && listMid == "0" && listLast == "1" && keyslot == "filled") //when main door close function for key release time//
//        {
//          binding.textview5.text =("Please deposit the key in the assigned position and it's your last chance")
//          speakOut(binding.textview5.text as String)
//
//
//        }
//
//
//
////
//
//
//
//
//      }
//
//      override fun connectionLost(cause: Throwable?) {
//        Log.d((applicationContext as WishKey).TAG, "Connection lost ${cause.toString()}")
//        val intent = Intent(this@ThankYouScreen, MainActivity::class.java)
//        startActivity(intent)
//
//      }
//
//      override fun deliveryComplete(token: IMqttDeliveryToken?) {
//
//      }
//    })

    binding.signOutBtnThank.setOnClickListener {
      val intent = Intent(this@ThankYouScreen, MainActivity::class.java)
      startActivity(intent)
    }

  }
  fun doorOpen(dNo:String) //main door open mqtt comment//
  {
    if (!(applicationContext as WishKey).doorStatus)
    {
      mqttClientBuilder?.publish("akm/s2d/emlock", "11,0")
      (applicationContext as WishKey).doorStatus = true
    }
    mqttClientBuilder?.publish("akm/s2d/emlock", "11," + dNo)
    //unusualKeySet.add(dNo)
    Log.d("unusualKeySet","$unusualKeySet")

  }
  fun keyRelease(kNo:String)
  {
    mqttClientBuilder?.publish("akm/s2d/emlock", "11," + kNo)
  }
  private fun releaseApiRequest(s: String) //normal tim api release//
  {
    //val repository = Repository()
    //val viewModelFactory = MainViewModelFactory(repository)
    //viewModel = ViewModelProvider(this, viewModelFactory).get(MainViewModel::class.java)
    viewModel.pushOpenDoorDetails((applicationContext as WishKey).sapid, s.trim())

    viewModel.myResponseDoorOpen.observe(this, Observer { response ->
      if (response.isSuccessful) {
        Log.d("Main", "door close response is " + response.body().toString())
        Log.d("Main", "door close response code is " + response.code().toString())
//
      }
      else {
//                val dashboardIntent = Intent(this@CloseDoor, MainActivity::class.java)
//                startActivity(dashboardIntent)
//                finish()
        Toast.makeText(this, response.errorBody().toString(), Toast.LENGTH_SHORT).show()
      }
    })
  }
  private fun releaseUnApiRequest(s: String) //when unusual activity for booking time api release//
  {
    //val repository = Repository()
    //val viewModelFactory = MainViewModelFactory(repository)
    //viewModel = ViewModelProvider(this, viewModelFactory).get(MainViewModel::class.java)
    viewModel.pushReleaseUnusual((applicationContext as WishKey).sapid, s.trim())

    viewModel.myResponseReleaseUn.observe(this, Observer { response ->
      if (response.isSuccessful) {
        Log.d("Main", "door close response is " + response.body().toString())
        Log.d("Main", "door close response code is " + response.code().toString())
      }
      else {
//                val dashboardIntent = Intent(this@CloseDoor, MainActivity::class.java)
//                startActivity(dashboardIntent)
//                finish()
        Toast.makeText(this, response.errorBody().toString(), Toast.LENGTH_SHORT).show()
      }
    })
  }
  private fun releaseUnDepositApiRequest(s: String) //when unusual activity for release time api release//
  {
    //val repository = Repository()
    //val viewModelFactory = MainViewModelFactory(repository)
    //viewModel = ViewModelProvider(this, viewModelFactory).get(MainViewModel::class.java)
    viewModel.pushReleaseUnusualDeposit((applicationContext as WishKey).sapid, s.trim())

    viewModel.myResponseReleaseUnDeposit.observe(this, Observer { response ->
      if (response.isSuccessful) {
        Log.d("Main", "door close response is " + response.body().toString())
        Log.d("Main", "door close response code is " + response.code().toString())

      }
      else {
        Toast.makeText(this, response.errorBody().toString(), Toast.LENGTH_SHORT).show()
      }
    })
  }

  override fun onInit(status: Int) {
    if (status == TextToSpeech.SUCCESS) {
      val result = tts!!.setLanguage(Locale.US)

      if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
        Log.e("TTS","The Language not supported!")
      } else {

        binding.textview5.text =(getString(R.string.please_wait_while_we_are_processing))
        speakOut(binding.textview5.text.toString())
//        binding.textview5.text
//        speakOut(binding.textview5.text.toString())
//        isSpeaking = false
//        //TextToSpeechInstance.clearWords()
//        speakOut(binding.textview5.text.toString())

      }
    }else
    {

    }
  }
//  private fun speakOut(etSpeak:String) //text to speech function//
//  {
//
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

  var isSpeaking = false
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

          Thread.sleep(8000)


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

  public override fun onDestroy() //text to speech function//
  {
    // Shutdown TTS when
    // activity is destroyed
    if (tts != null) {
      tts!!.stop()
      tts!!.shutdown()
    }
    super.onDestroy()
  }

  private fun sendAlertMail(keySet:MutableSet<String>) {

    Log.d(ThankYouScreen::class.java.name, "sendAlertMail: " + (applicationContext as WishKey).rfid
            +" " + (applicationContext as WishKey).id.toString()+" "+(applicationContext as WishKey).useremail
            +" "+keySet.joinToString(","))

    lifecycleScope.launch {

      RetrofitInstance.api.pushUnAuthorizedAccessKeys((applicationContext as WishKey).rfid
        ,(applicationContext as WishKey).id.toString(),(applicationContext as WishKey).useremail
        ,keySet.joinToString(","))

    }

  }

  var count=0
  var tryCounter = 0;
  var isDoorOpenUnusual = false
  var doorIsOpened = false

  private val TAG = ThankYouScreen::class.java.name

  private fun manipulateData(topic:String?,message: MqttMessage?) {

    Log.d(TAG, "manipulateDataTopic: " + topic.toString())
    Log.d(TAG, "manipulateDatamessage: " + message.toString())
    Log.d(TAG, "\n\n")

    val keyMessage = message.toString().split(",")

    if (topic!!.contains("kcheck") && (applicationContext as WishKey).keyslot == "filled") {

      count++


      if (keyMessage.size>3) {

        currentUnusualKeySet.add(keyMessage[1])

        errorKeySet.add(keyMessage[1])

        //openDoor
        if (tryCounter<2) {

          openDoor(keyMessage[1])

        }
        isDoorOpenUnusual = true

      } else {

        if (keyMessage[2] == "0" && (applicationContext as WishKey).listno.contains(keyMessage[1])) {

          Log.d(TAG, "manipulateData: " + keyMessage[1]+" "+keyMessage[2])

          //openDoor
          //key not present becasue its 21,{key},0

          currentUnusualUnKeySet.add(keyMessage[1])
          currentUnusualKeySet.add(keyMessage[1])
          errorKeySet.add(keyMessage[1])



          if (tryCounter<2) {

            openDoor(keyMessage[1])

          }

          isDoorOpenUnusual = true
          //count++



        } else if (keyMessage[2] == "1" && !(applicationContext as WishKey).listno.contains(keyMessage[1])
        ) {


          //openDoor
          //key not in myList ie other's key hence 21,{key},1

          //unusualKeySet.add(keyMessage[1]) //add to unusual set

          if (!unusualKeySet.contains(keyMessage[1])) {

            currentUnusualKeySet.add(keyMessage[1]);
            isDoorOpenUnusual = true
            if (tryCounter<2) {

              openDoor(keyMessage[1])
            }

          }

//          if (unusualKeySet.contains(keyMessage[1])) {
//
//
//
//          } else {
//
//            currentUnusualKeySet.add(keyMessage[1]);
//            isDoorOpenUnusual = true
//
//            if (tryCounter<2) {
//
//              openDoor(keyMessage[1])
//            }
//
//
//          }



//          if (tryCounter<2) {
//
//            if (!unusualKeySet.contains(keyMessage[1])) {
//
//              currentUnusualKeySet.add(keyMessage[1])
//
//              openDoor(keyMessage[1])
//
//              isDoorOpenUnusual = true
//
//
//            }
//
//
//
//          }




          //count++


        } else {

          if ((applicationContext as WishKey).listno.contains(keyMessage[1])) {

            releaseApiRequest(keyMessage[1])

            if (errorKeySet.size>0) {

              if (errorKeySet.contains(keyMessage[1])) {

                errorKeySet.remove(keyMessage[1])

              }


            }

            if (currentUnusualUnKeySet.size>0) {

              if (currentUnusualKeySet.contains(keyMessage[1])) {

                currentUnusualKeySet.remove(keyMessage[1])

              }

            }
//
            if (unusualKeySet.size>0) {

              if (unusualKeySet.contains(keyMessage[1])) {

                unusualKeySet.remove(keyMessage[1])


              }
            }



          }

//          else {
//
//            if (currentUnusualKeySet.contains(keyMessage[1])) {
//
//              currentUnusualKeySet.remove(keyMessage[1])
//
//            }
//
//          }
//
//          if (unusualKeySet.size>0) {
//
//            if (unusualKeySet.contains(keyMessage[1])) {
//
//              unusualKeySet.remove(keyMessage[1])
//
//
//            }
//
//          }
//
//          if (currentUnusualUnKeySet.size>0) {
//
//            if (currentUnusualUnKeySet.contains(keyMessage[1])) {
//
//              currentUnusualUnKeySet.remove(keyMessage[1])
//
//
//            }
//          }

          //count++

        }
      }

      if (count == allKeysSet.size) {


        if (tryCounter < 2) {

          if (isDoorOpenUnusual) {

            //msg
            binding.textview5.text = "Please deposit the keys ${errorKeySet.toString().replace("\\[|\\]".toRegex(),"")} in the assigned position and close the door"
            isSpeaking = false
            ////TextToSpeechInstance.clearWords()

            Handler().postDelayed({speakOut(binding.textview5.text.toString())},3000)

            isDoorOpenUnusual = false

          } else {

            //No error

            this@ThankYouScreen
              .getSharedPreferences("Info",Context.MODE_PRIVATE)
              .edit()
              .putStringSet("unusualKeys",unusualKeySet)
              .apply()

            binding.textview5.text = "Thank You"

            isSpeaking = false
            //TextToSpeechInstance.clearWords()

            Handler().postDelayed({speakOut(binding.textview5.text.toString())},3000)
            isDoorOpenUnusual = false
            openMainActivity()

          }



        } else {  // tryCounter>2

          //Error

          if (isDoorOpenUnusual) {

            Log.d(TAG, "Here")

            //unusual Keys
            //unusual Activity

            if (!currentUnusualKeySet.isEmpty()) {

              Log.d(TAG, "Unusual Block")

              unusualKeySet.addAll(currentUnusualKeySet)

              if (currentUnusualKeySet.size>0) {

                sendAlertMail(currentUnusualKeySet)

              }

              if (currentUnusualUnKeySet.size>0) {

                for (key in currentUnusualUnKeySet) {

                  releaseUnDepositApiRequest(key)

                }
              }

              binding.warningImg.visibility = View.VISIBLE

              binding.textview5.text =
                getString(R.string.security_alert_unauthorized_activity_detected_on_your_account_hence_account_has_been_suspended)

              isSpeaking = false
              //TextToSpeechInstance.clearWords()

              Handler().postDelayed({speakOut(binding.textview5.text.toString())},3000)

              getSharedPreferences("Info",Context.MODE_PRIVATE)
                .edit()
                .putStringSet("unusualKeys",unusualKeySet)
                .apply();

              isDoorOpenUnusual = false
              openMainActivity(6000)

            } else {

              //binding.warningImg.visibility = View.VISIBLE

//              if (currentUnusualUnKeySet.size>0) {
//
//                for (key in currentUnusualUnKeySet) {
//
//                  releaseUnDepositApiRequest(key)
//
//                }
//
//                currentUnusualUnKeySet.clear()
//
//              }



//              binding.textview5.text = getString(R.string.unusual_activity_detected)
//              speakOut(getString(R.string.unusual_activity_detected))
              //isDoorOpenUnusual = false
              //openMainActivity(4000)


            }

            //binding.warningImg.visibility = View.VISIBLE

//            if (!unusualKeySet.isEmpty()) {
//
//              getSharedPreferences("Info",Context.MODE_PRIVATE)
//                .edit()
//                .putStringSet("unusualKeys",unusualKeySet)
//                .apply();
//
//              binding.warningImg.visibility = View.VISIBLE
//
//              binding.textview5.text =
//                getString(R.string.security_alert_unauthorized_activity_detected_on_your_account_hence_account_has_been_suspended)
//              speakOut(getString(R.string.security_alert_unauthorized_activity_detected_on_your_account_hence_account_has_been_suspended))
//
//              sendAlertMail(unusualKeySet)
//              isDoorOpenUnusual = false
//              openMainActivity()
//
//
//            } else {
//
//              binding.warningImg.visibility = View.VISIBLE
//
//              binding.textview5.text = getString(R.string.unusual_activity_detected)
//              speakOut(getString(R.string.unusual_activity_detected))
//              isDoorOpenUnusual = false
//              openMainActivity()
//
//            }


          } else {



            this@ThankYouScreen
              .getSharedPreferences("Info",Context.MODE_PRIVATE)
              .edit()
              .putStringSet("unusualKeys",unusualKeySet)
              .apply()

            binding.textview5.text = getString(R.string.thank_you)

            isSpeaking = false
            //TextToSpeechInstance.clearWords()

            Handler().postDelayed({speakOut(binding.textview5.text.toString())},3000)
            isDoorOpenUnusual = false
            openMainActivity()

          }

        }

        count = 0
        tryCounter++

      }

    } else if (topic!!.contains("kcheck") && (applicationContext as WishKey).keyslot == "empty") {

      count++

      if (keyMessage[2] == "1" && (applicationContext as WishKey).listno.contains(keyMessage[1])) {

        //openDoor

        errorKeySet.add(keyMessage[1])

        if (tryCounter<2) {

          openDoor(keyMessage[1])

        } else {

          releaseUnApiRequest(keyMessage[1])
        }

        isDoorOpenUnusual = true


      } else if(keyMessage[2] == "0" && (applicationContext as WishKey).listno.contains(keyMessage[1])) {

        if (errorKeySet.size>0) {

          if (errorKeySet.contains(keyMessage[1])) {

            errorKeySet.remove(keyMessage[1])
          }
        }


      }

      if (count == allKeysSet.size) {


        if (tryCounter < 2) {

          if (isDoorOpenUnusual) {

            var dialogue:String = getString(R.string.please_collect_the_key_in_the_assigned_position_and_close_the_door,errorKeySet.toString().replace("\\[|\\]".toRegex(),""))

            //msg
            binding.textview5.text = dialogue

            isSpeaking = false
            //TextToSpeechInstance.clearWords()

            Handler().postDelayed({speakOut(binding.textview5.text.toString())},3000)
            isDoorOpenUnusual = false

          } else {

            //No error

            binding.textview5.text = getString(R.string.thank_you)

            //isSpeaking = false
            ////TextToSpeechInstance.clearWords()

            Handler().postDelayed({speakOut(binding.textview5.text.toString())},3000)
            isDoorOpenUnusual = false
            openMainActivity()

          }

// tryCounter>2(Error)

        } else {

          //Error

          if (isDoorOpenUnusual) {

            binding.warningImg.visibility = View.VISIBLE
//
            binding.textview5.text = getString(R.string.unusual_activity_detected)

            //isSpeaking = false
            ////TextToSpeechInstance.clearWords()

            Handler().postDelayed({speakOut(binding.textview5.text.toString())},3000)
            isDoorOpenUnusual = false
            openMainActivity()

//            if (!unusualKeySet.isEmpty()) {
//
//              binding.warningImg.visibility = View.VISIBLE
//
//              binding.textview5.text = "Blocked Msg"
//              speakOut("Blocked Msg")
//
//              sendAlertMail(unusualKeySet)
//              isDoorOpenUnusual = false
//
//
//            } else {
//
//              binding.warningImg.visibility = View.VISIBLE
//
//              binding.textview5.text = "Unusual Activity Detected"
//              speakOut("Blocked Msg")
//              isDoorOpenUnusual = false
//
//            }


          } else {

            binding.textview5.text = getString(R.string.thank_you)

            //isSpeaking = false
            ////TextToSpeechInstance.clearWords()

            Handler().postDelayed({speakOut(binding.textview5.text.toString())},3000)
            isDoorOpenUnusual = false
            openMainActivity()

          }

        }

        count = 0
        tryCounter++
        //MainActivity

      }

    }

    if (topic.contains("emlock") && message.toString().equals("21,0,0")) {

      binding.textview5.text = getString(R.string.please_wait_while_we_are_processing)

      //isSpeaking = false
      ////TextToSpeechInstance.clearWords()

      Handler().postDelayed({speakOut(binding.textview5.text.toString())},3000)

      isDoorOpenUnusual = false
      doorIsOpened = false
      count = 0

      checkKeys()

    }

//    if (tryCounter==2) {
//
//      openMainActivity()
//
//    }



//

//      if (keyMessage.size>3) {
//
//        //openDoor
//      } else {
//
//        if (keyMessage[2] == "1" && listno.contains(keyMessage[1])) {
//
//          //openDoor
//
//        }  else {
//
//          releaseApiRequest(keyMessage[1])
//
//        }
//    }


  }

  private fun openMainActivity(duration:Int = 1000) {

    Handler().postDelayed({

      var intent = Intent(this@ThankYouScreen,MainActivity::class.java)
      startActivity(intent)
      finish()

    },duration.toLong())


  }



  private fun openDoor(keyNo:String?) {

    if (!doorIsOpened) {

      mqttClientBuilder?.publish("akm/s2d/emlock","11,0")
      doorIsOpened = true

    }

    if (doorIsOpened) {

      mqttClientBuilder?.publish("akm/s2d/emlock","11,$keyNo")

    }

  }

  private fun checkKeys() {

    allKeysSet.forEach {

      mqttClientBuilder.publish("akm/s2d/emlock", "12," + it.toString(),600)

    }
  }
}