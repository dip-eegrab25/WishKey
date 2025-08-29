package com.example.myapplication

import android.app.Application
import com.example.myapplication.NetworkUtils.NetworkConnectionLiveData
import dagger.hilt.android.HiltAndroidApp
import java.sql.Timestamp

@HiltAndroidApp
class WishKey : Application() {

    var USERNAME = "mqtt"
    var PASSWORD = "temppwd"
    var connection_status = false
    var session_active = false
    var clientId = "RPi3"+System.currentTimeMillis().toString()
    var username = ""
    var useremail = ""
    var rack_available = ""
    var reason: String = ""
    var sapid: String = ""
    var group_id: String = ""
    var id:Int=0
    var timestamp = Timestamp(System.currentTimeMillis())
    //val options = setUpConnectionOptions(USERNAME, PASSWORD)
    var listString: String = ""
    var openDoorString: String = ""
    var keysList = mutableListOf<String>()          //live booking
    var keysListCopy = mutableListOf<Int>()
    var mybookingList = mutableListOf<String>()     //user booking
    var mybookingKeyId = mutableListOf<String>()     //list of key ids
    var mybookingListCopy = mutableListOf<String>()
    var current_bookingsList = mutableListOf<String>()  //other booking
    var current_bookingsListCopy = mutableListOf<String>()
    var listno = mutableListOf<String>()  //live booking copy
    var availableRacksList = mutableListOf<Int>()  //list of available racks
    var openDoorList = mutableListOf<String>()
    var keys: String = ""
    var slotid: String = "1"
    var ritm: String = "5"
    var rfid: String = ""
    var firstName: String = ""
    var lastName: String = ""
    var oneNo = 1
    var keyDeposit: String = ""
    var keyId: String = ""
    var keyCard: Boolean = false
    var entryEmail: String = ""
    var serverEmail: String = ""
    var numberofselection: String = ""
    var multiple_selection: String = ""
    var depositRfid: Boolean = false
    var mainDoorClosed = true
    var doorIsOpened = false
    var nfcKeyNo: String = ""
    var keyslot: String = ""
    var counter = 0
    var newListItem = mutableListOf<String>()
    var keysOnHold = mutableListOf<String>()
    var bookingkey: String = ""
    var doorStatus: Boolean = false
    var newCurrentBooking = mutableListOf<String>()
    var newMyBooking = mutableListOf<String>()
    var mainRequest = mutableListOf<String>()
    var mainResponse = mutableListOf<String>()
    var allBookingSuccess: Boolean = false
    var isActive: Int = 0
    var logInPin: Int = 0
    var phone:String?=null
    var networkStatus:NetworkConnectionLiveData?=null

    override fun onCreate() {
        super.onCreate()

        networkStatus = NetworkConnectionLiveData(baseContext)
    }


}