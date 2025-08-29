package com.eegrab.mqtttest.ViewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.eegrab.mqtttest.api.ActivateUser.ActivateUserDataClass

import com.eegrab.mqtttest.api.KeyDetails.KeyDetails
import com.eegrab.mqtttest.api.KeyDetails.KeyDetailsOpen
import com.eegrab.mqtttest.api.ReleaseUnDeposit.ReleaseUnDeposit
import com.eegrab.mqtttest.api.ReleaseUnusual.ReleaseUn
import com.eegrab.mqtttest.api.ResetPin.MainUpdate
import com.eegrab.mqtttest.api.ResetPin.ResetPinData
import com.eegrab.mqtttest.api.UserDetails.UserDetails
import com.eegrab.post_project.repository.Repository
import com.eegrab.wishkeyfinalui.model.BookingDetails.BookingDetails
import com.example.myapplication.R
import dagger.hilt.android.lifecycle.HiltViewModel


//import com.eegrab.wishkeyfinalui.model.BookingDetails.BookingDetails
import kotlinx.coroutines.launch
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor (var repository: Repository): ViewModel() {

    init {

    }

    val myResponse: MutableLiveData<Response<UserDetails>> = MutableLiveData()
    val myResponseBooking: MutableLiveData<Response<BookingDetails>> = MutableLiveData()
    val myResponseRelease: MutableLiveData<Response<KeyDetails>> = MutableLiveData()
    val myResponseDoorOpen: MutableLiveData<Response<KeyDetailsOpen>> = MutableLiveData()
    //val myResponseAvailableRacks: MutableLiveData<Response<ActiveUserDataClass>> = MutableLiveData()
    val myResponseActivateUser :MutableLiveData<Response<ActivateUserDataClass>> = MutableLiveData()
    //val myResponseResetPin :MutableLiveData<Response<ResetPinData>> = MutableLiveData()
    val myResponseResetPin :MutableLiveData<Response<ResponseBody>> = MutableLiveData()
    val myResponseMainUpdate :MutableLiveData<Response<MainUpdate>> = MutableLiveData()
    val myResponseReleaseUn: MutableLiveData<Response<ReleaseUn>> = MutableLiveData()
    val myResponseReleaseUnDeposit: MutableLiveData<Response<ReleaseUnDeposit>> = MutableLiveData()


    private val _toastMessage = MutableLiveData<Pair<String, Int>>() // Pair of message and image resource
    val toastMessage: LiveData<Pair<String, Int>> get() = _toastMessage



    fun pushUserDetails(rfid: String) {
        viewModelScope.launch {
            try {
                val response = repository.pushUserDetails(rfid)
                myResponse.value = response
                Log.d("ViewModel", rfid)
            } catch (e: Exception) {
                Log.e("ViewModel", "Error pushing user details: ${e.message}")
               showToast("Error pushing user details", R.drawable.offline)

                // Optionally, you can set an error response or handle the error accordingly
                // Customize based on your needs

            }
        }
    }

    fun pushBookingDetails(sapid: String, slotid: String, keys: String, ritm: String, reason: String, rfid: String) {
        viewModelScope.launch {
            try {
                val response = repository.pushBookingDetails(sapid, slotid, keys, ritm, reason, rfid)
                myResponseBooking.value = response
            } catch (e: Exception) {
                Log.e("ViewModel", "Error pushing user details: ${e.message}")
                showToast("Error pushing user details", R.drawable.offline)

                // Optionally, you can set an error response or handle the error accordingly
                // Customize based on your needs

            }
        }
    }

    fun pushReleaseDetails(sapno: String, hid: String) {
        viewModelScope.launch {
            try {
                val response = repository.pushReleaseDetails(sapno, hid)
                myResponseRelease.value = response
            } catch (e: Exception) {
                Log.e("ViewModel", "Error pushing user details: ${e.message}")
                showToast("Error pushing user details", R.drawable.online)

            }
        }
    }

        fun pushOpenDoorDetails(sapno: String, hid: String) {
            viewModelScope.launch {
                try {
                    val response = repository.pushOpenDoorDetails(sapno, hid)
                    myResponseDoorOpen.value = response
                } catch (e: Exception) {
                    Log.e("ViewModel", "Error pushing user details: ${e.message}")
                }
            }
        }

        fun pushActivateUserData(rfid: String, email: String, ac_code: String, pin: String) {
            viewModelScope.launch {
                try {
                    val response = repository.pushActivateUserData(rfid, email, ac_code, pin)
                    myResponseActivateUser.value = response
                } catch (e: Exception) {
                    Log.e("ViewModel", "Error pushing user details: ${e.message}")
                    showToast("Error pushing user details", R.drawable.online)

                    // Optionally, you can set an error response or handle the error accordingly
                    // Customize based on your needs
                }

            }
        }

    fun pushResetPinData(sapid:String) {
        viewModelScope.launch {
            try {
//                val response = repository.pushResetData(sapid)
//                myResponseResetPin.value = response

                val response:Response<ResponseBody> = repository.pushResetData(sapid)
                myResponseResetPin.value = response
            } catch (e: Exception) {
                Log.e("ViewModel", "Error pushing user details: ${e.message}")
                showToast("Error pushing user details", R.drawable.online)

                // Optionally, you can set an error response or handle the error accordingly
                // Customize based on your needs
            }

        }
    }
    fun pushMainUpdate(ipAddress:String,password:String) {
        viewModelScope.launch {
            try {
                val response = repository.pushMainUpdate(ipAddress,password)
                myResponseMainUpdate.value =response
            } catch (e: Exception) {
                Log.e("ViewModel", "Error pushing user details: ${e.message}")
                showToast("Error pushing user details", R.drawable.online)

                // Optionally, you can set an error response or handle the error accordingly
                // Customize based on your needs
            }

        }
    }
    fun pushReleaseUnusual(sapno: String, hid: String) {
        viewModelScope.launch {
            try {
                val response = repository.pushReleaseUnusual(sapno, hid)
                myResponseReleaseUn.value = response
            } catch (e: Exception) {
                Log.e("ViewModel", "Error pushing user details: ${e.message}")
                showToast("Error pushing user details", R.drawable.online)

            }
        }
    }
    fun pushReleaseUnusualDeposit(sapno: String, hid: String) {
        viewModelScope.launch {
            try {
                val response = repository.pushReleaseUnusualDeposit(sapno, hid)
                myResponseReleaseUnDeposit.value = response
            } catch (e: Exception) {
                Log.e("ViewModel", "Error pushing user details: ${e.message}")
                showToast("Error pushing user details", R.drawable.online)

            }
        }
    }
    private fun showToast(message: String, img: Int) {
        _toastMessage.value = Pair(message, img)
    }

//    suspend fun pushUserToLocal(user: User) {
//
//        repository.pushUserToLocal(user)
//
//    }
//
//    suspend fun pushKeyInfoToLocal(key: Keys) {
//
//        repository.pushKeyInfoToLocal(key)
//
//    }




}


//    fun pushAvailableRacksDetails() {
//        viewModelScope.launch {
//            val response = repository.pushAvailableRacksDetails()
//            myResponseAvailableRacks.value = response
//        }
//    }

