package com.example.myapplication.NetworkUtils

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import androidx.lifecycle.LiveData

class NetworkConnectionLiveData(c: Context) : LiveData<Boolean>() {

    private val connectivityManager: ConnectivityManager = c.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    private val networkCallback = object : ConnectivityManager.NetworkCallback() {

        override fun onAvailable(network: Network) {

            postValue(true)
        }

        override fun onLost(network: Network) {

            postValue(false)
        }

    }



    override fun onActive() {
        super.onActive()

        var isConnected = false

        val request = NetworkRequest.Builder()
            .addTransportType(NetworkCapabilities.TRANSPORT_ETHERNET)
            .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
            .addTransportType(NetworkCapabilities.TRANSPORT_CELLULAR)
            .build()

        connectivityManager.registerNetworkCallback(request,networkCallback)


        val nt = connectivityManager.allNetworkInfo

        for (info in nt) {

            if (info.isConnectedOrConnecting) {

                isConnected = true


            }
        }

        if (isConnected) {

            postValue(true)

        } else {

            postValue(false)


        }



//        if (connectivityManager.activeNetworkInfo!!.isConnected) {
//
//            postValue(true)
//
//        } else {
//
//            postValue(false)
//
//        }
        //postValue(connectivityManager.activeNetworkInfo?.isConnected == true)
    }

    override fun onInactive() {
        super.onInactive()
        connectivityManager.unregisterNetworkCallback(networkCallback)
        //postValue(false)
    }


}