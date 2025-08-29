package com.eegrab.post_project.repository


import android.util.Log

import com.eegrab.mqtttest.api.ActivateUser.ActivateUserDataClass

import com.eegrab.mqtttest.api.KeyDetails.KeyDetails
import com.eegrab.mqtttest.api.KeyDetails.KeyDetailsOpen
import com.eegrab.mqtttest.api.ReleaseUnDeposit.ReleaseUnDeposit
import com.eegrab.mqtttest.api.ReleaseUnusual.ReleaseUn
import com.eegrab.mqtttest.api.ResetPin.MainUpdate
import com.eegrab.mqtttest.api.ResetPin.ResetPinData
import com.eegrab.mqtttest.api.UserDetails.UserDetails
import com.eegrab.post_project.api.RetrofitInstance
import com.eegrab.wishkeyfinalui.model.BookingDetails.BookingDetails
import okhttp3.ResponseBody


//import com.eegrab.wishkeyfinalui.model.BookingDetails.BookingDetails
import retrofit2.Response
import java.security.Key
import javax.inject.Inject

//import javax.inject.Inject

class Repository @Inject constructor() {

    suspend fun pushUserDetails(rfid: String): Response<UserDetails> {
        Log.d("Main1",rfid)

        return RetrofitInstance.api.pushUserDetails(rfid)
    }

    suspend fun pushBookingDetails(sapid: String, slotid: String, keys: String, ritm: String, reason: String, rfid: String): Response<BookingDetails> {
        return RetrofitInstance.api.pushBookingDetails(sapid,slotid,keys,ritm,reason,rfid)
    }

    suspend fun pushReleaseDetails(sapno: String, hid: String): Response<KeyDetails> {
        return RetrofitInstance.api.pushReleaseDetails(sapno,hid)
    }

    suspend fun pushOpenDoorDetails(sapno: String, hid: String): Response<KeyDetailsOpen> {
        return RetrofitInstance.api.pushOpenDoorDetails(sapno,hid)
    }

//    suspend fun pushAvailableRacksDetails(): Response<ActiveUserDataClass> {
//        return RetrofitInstance.api.pushAvailableRacksDetails()
//    }
    suspend fun pushActivateUserData(rfid: String, email: String,ac_code:String,pin:String) :Response<ActivateUserDataClass>
    {
        return RetrofitInstance.api.pushActivateUserData(rfid, email, ac_code, pin)
    }
    suspend fun pushResetData(sapid:String) :Response<ResponseBody>
    {
        return RetrofitInstance.api.pushResetDataNew(sapid)
    }
    suspend fun pushMainUpdate(ipAddress:String,password:String) :Response<MainUpdate>
    {
        return RetrofitInstance.api.pushMainUpdate(ipAddress,password)
    }
    suspend fun pushReleaseUnusual(sapno: String, hid: String): Response<ReleaseUn> {
        return RetrofitInstance.api.pushReleaseUn(sapno,hid)
    }
    suspend fun pushReleaseUnusualDeposit(sapno: String, hid: String): Response<ReleaseUnDeposit> {
        return RetrofitInstance.api.pushReleaseUnDeposit(sapno,hid)
    }
//
//    suspend fun pushUserToLocal(user:User) {
//
//        DBInstance.db.getUserDao().insertUser(user)
//
//    }
//
//    suspend fun pushKeyInfoToLocal(key:Keys) {
//
//        DBInstance.db.getKeyDao().insertKey(key)
//
//    }


}