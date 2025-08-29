package com.example.myapplication.UiActivities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import com.example.myapplication.R
import com.example.myapplication.WebSocketClient
import com.example.myapplication.databinding.ActivityMaintenanceModeBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MaintenanceMode : AppCompatActivity() {

    private lateinit var binding :ActivityMaintenanceModeBinding
    private lateinit var webSocketClient: WebSocketClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMaintenanceModeBinding.inflate(layoutInflater)
        setContentView(binding.root)


        //webSocketClient = WebSocketClient("ws://192.168.1.39:8090")
        webSocketClient = WebSocketClient("ws://10.239.252.136:8090")

        // Example of sending a message
         binding.doorOpen.setOnClickListener {

            webSocketClient.sendMessage("0")
        }

        binding.signOut1.setOnClickListener {

            finish()
        }
//        openAll.setOnClickListener {
//            var rackAll = "0X01"
//            webSocketClient.sendMessage(rackAll)
//            changeColor(rackAll)
//        }
        binding.oneBtnDeposit.setOnClickListener {
            changeView(binding.oneBtnDeposit)
            webSocketClient.sendMessage("1")
        }
        binding.twoBtnDeposit.setOnClickListener {
            changeView(binding.twoBtnDeposit)
            webSocketClient.sendMessage("2")

        }
        binding.threeBtnDeposit.setOnClickListener {
            changeView(binding.threeBtnDeposit)
            webSocketClient.sendMessage("3")

        }
        binding.fourBtnDeposit.setOnClickListener {
            changeView(binding.fourBtnDeposit)
            webSocketClient.sendMessage("4")

        }
        binding.fiveBtnDeposit.setOnClickListener {
            changeView(binding.fiveBtnDeposit)
            webSocketClient.sendMessage("5")


        }
        binding.sixBtnDeposit.setOnClickListener {
            changeView(binding.sixBtnDeposit)
            webSocketClient.sendMessage("6")


        }
        binding.sevenBtnDeposit.setOnClickListener {
            changeView(binding.sevenBtnDeposit)
            webSocketClient.sendMessage("7")


        }
        binding.eightBtnDeposit.setOnClickListener {
            changeView(binding.eightBtnDeposit)
            webSocketClient.sendMessage("8")

        }
        binding.nineBtnDeposit.setOnClickListener {
            changeView(binding.nineBtnDeposit)
            webSocketClient.sendMessage("9")

        }
        binding.tenBtnDeposit.setOnClickListener {
            changeView(binding.tenBtnDeposit)
            webSocketClient.sendMessage("10")
        }
        binding.elevenBtnDeposit.setOnClickListener {
            changeView(binding.elevenBtnDeposit)
            webSocketClient.sendMessage("11")
        }
        binding.tweleveBtnDeposit.setOnClickListener {
            changeView(binding.tweleveBtnDeposit)
            webSocketClient.sendMessage("12")
        }
        binding.thirteenBtnDeposit.setOnClickListener {
            changeView(binding.thirteenBtnDeposit)
            webSocketClient.sendMessage("13")
        }
        binding.fourteenBtnDeposit.setOnClickListener {
            changeView(binding.thirteenBtnDeposit)
            webSocketClient.sendMessage("14")
        }
        binding.fifteenDeposit.setOnClickListener {
            changeView(binding.fifteenDeposit)
            webSocketClient.sendMessage("15")
        }
        binding.sixteenBtnDeposit.setOnClickListener {
            changeView(binding.sixteenBtnDeposit)
            webSocketClient.sendMessage("16")
        }
        binding.seventeenBtnDeposit.setOnClickListener {
            changeView(binding.sixteenBtnDeposit)
            webSocketClient.sendMessage("17")
        }
        binding.eightteenBtnDeposit.setOnClickListener {
            changeView(binding.eightteenBtnDeposit)
            webSocketClient.sendMessage("18")
        }
        binding.ninteenBtnDeposit.setOnClickListener {
            changeView(binding.eightteenBtnDeposit)
            webSocketClient.sendMessage("19")
        }
        binding.twentyBtnDeposit.setOnClickListener {
            changeView(binding.twentyBtnDeposit)
            webSocketClient.sendMessage("20")
        }
        binding.twentyOneBtnDeposit.setOnClickListener {
            changeView(binding.twentyOneBtnDeposit)
            webSocketClient.sendMessage("21")
        }
        binding.twentytwoBtnDeposit.setOnClickListener {
            changeView(binding.twentytwoBtnDeposit)
            webSocketClient.sendMessage("22")
        }
        binding.twentythreeBtnDeposit.setOnClickListener {
            changeView(binding.twentythreeBtnDeposit)
            webSocketClient.sendMessage("23")
        }
        binding.twentyfourBtnDeposit.setOnClickListener {
            changeView(binding.twentyfourBtnDeposit)
            webSocketClient.sendMessage("24")
        }
        binding.twentyfiveBtnDeposit.setOnClickListener {
            changeView(binding.twentyfiveBtnDeposit)
            webSocketClient.sendMessage("25")
        }
        binding.twentysixBtnDeposit.setOnClickListener {
            changeView(binding.twentysixBtnDeposit)
            webSocketClient.sendMessage("26")
        }
        binding.twentysevenBtnDeposit.setOnClickListener {
            changeView(binding.twentysixBtnDeposit)
            webSocketClient.sendMessage("27")
        }
        binding.twentyeightBtnDeposit.setOnClickListener {
            changeView(binding.twentysixBtnDeposit)
            webSocketClient.sendMessage("28")
        }
        binding.twentynineBtnDeposit.setOnClickListener {
            changeView(binding.twentysixBtnDeposit)
            webSocketClient.sendMessage("29")
        }
        binding.thirtyBtnDeposit.setOnClickListener {
            changeView(binding.thirtyBtnDeposit)
            webSocketClient.sendMessage("30")
        }




//        binding.exit.setOnClickListener {
//            val intent = Intent(this@MaintenanceMode, MainActivity::class.java)
//            startActivity(intent)
//        }

    }
    private fun changeView(view: TextView) {
        view.setBackgroundResource(R.drawable.ic_selected)
    }
    private fun changeColor(e:String) {
        if (e == "0X01") {
            val buttons = listOf(
                binding.oneBtnDeposit,
                binding.twoBtnDeposit,
                binding.threeBtnDeposit,
                binding.fourBtnDeposit,
                binding.fiveBtnDeposit,
                binding.sixBtnDeposit,
                binding.sevenBtnDeposit,
                binding.eightBtnDeposit,
                binding.nineBtnDeposit,
                binding.tenBtnDeposit,
                binding.elevenBtnDeposit, binding.tweleveBtnDeposit, binding.thirteenBtnDeposit, binding.fourteenBtnDeposit, binding.fifteenDeposit, binding.sixteenBtnDeposit,
                binding.seventeenBtnDeposit, binding.eightteenBtnDeposit, binding.ninteenBtnDeposit, binding.twentyBtnDeposit, binding.twentyOneBtnDeposit,
                binding.twentytwoBtnDeposit, binding.twentythreeBtnDeposit, binding.twentyfourBtnDeposit, binding.twentyfiveBtnDeposit, binding.twentysixBtnDeposit,
                binding.twentysevenBtnDeposit, binding.twentyeightBtnDeposit, binding.twentynineBtnDeposit, binding.thirtyBtnDeposit
            )

            val handler = Handler(Looper.getMainLooper())

            // Function to change color for each button
            fun changeButton(index: Int) {
                if (index < buttons.size) {
                    buttons[index].setBackgroundResource(R.drawable.ic_mybooking)
                    buttons[index].isEnabled = false

                    // Schedule the next button change with a delay (e.g., 300 milliseconds)
                    handler.postDelayed({
                        changeButton(index + 1)
                    }, 300) // Adjust the delay as needed
                }
            }

            // Start the process
            changeButton(0)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        webSocketClient.close()
    }



}