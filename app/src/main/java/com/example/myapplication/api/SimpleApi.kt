package com.eegrab.post_project.api

//import com.eegrab.wishkeyfinalui.model.BookingDetails.BookingDetails

import com.eegrab.mqtttest.api.ActivateUser.ActivateUserDataClass
import com.eegrab.mqtttest.api.KeyDetails.KeyDetails
import com.eegrab.mqtttest.api.KeyDetails.KeyDetailsOpen
import com.eegrab.mqtttest.api.ReleaseUnDeposit.ReleaseUnDeposit
import com.eegrab.mqtttest.api.ReleaseUnusual.ReleaseUn
import com.eegrab.mqtttest.api.ResetPin.MainUpdate
import com.eegrab.mqtttest.api.ResetPin.ResetPinData
import com.eegrab.mqtttest.api.UserDetails.UserDetails
import com.eegrab.wishkeyfinalui.model.BookingDetails.BookingDetails
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface SimpleApi {

    @FormUrlEncoded
    @POST("get_userDetailsByRfid.php")
    suspend fun pushUserDetails(
        @Field("rfid") rfid: String
    ): Response<UserDetails>

    @FormUrlEncoded
    @POST("booking.php")
    suspend fun pushBookingDetails(
        @Field("sapid") sapid: String,
        @Field("slotid") slotid: String,
        @Field("keys") keys: String,
        @Field("ritm") ritm: String,
        @Field("reason") reason: String,
        @Field("rfid") rfid: String
    ): Response<BookingDetails>

    @FormUrlEncoded
    @POST("checkKey.php")
    suspend fun pushReleaseDetails(
            @Field("sapno") sapno: String,
            @Field("hid") hid: String
    ): Response<KeyDetails>

    @FormUrlEncoded
    @POST("release1.php")
    suspend fun pushOpenDoorDetails(
        @Field("sapno") sapno: String,
        @Field("hid") hid: String
    ): Response<KeyDetailsOpen>

//    @FormUrlEncoded
//    @POST("available_racks.php")
//    suspend fun pushAvailableRacksDetails(
//    ): Response<AvailableRacks>
    @FormUrlEncoded
    @POST("activate_user.php")
    suspend fun pushActivateUserData(
        @Field("rfid") rfid:String,
        @Field("email") email:String,
        @Field("ac_code") ac_code:String,
        @Field("pin") pin:String
    ):Response<ActivateUserDataClass>

    @FormUrlEncoded
    @POST("resetPin.php")
    suspend fun pushResetData(
        @Field("sapid") sapid:String
    ):Response<ResetPinData>

    @FormUrlEncoded
    @POST("resetPin.php")
    suspend fun pushResetDataNew(
        @Field("sapid") sapid:String
    ):Response<ResponseBody>





    @FormUrlEncoded
    @POST("mainUpdate.php")
    suspend fun pushMainUpdate(
        @Field("mac") ipAddress:String,
        @Field("password") password:String
    ):Response<MainUpdate>

    @FormUrlEncoded
    @POST("releaseUn.php")
    suspend fun pushReleaseUn(
        @Field("sapno") sapno: String,
        @Field("hid") hid: String
    ): Response<ReleaseUn>

    @FormUrlEncoded
    @POST("unDeposit.php")
    suspend fun pushReleaseUnDeposit(
        @Field("sapno") sapno: String,
        @Field("hid") hid: String
    ): Response<ReleaseUnDeposit>

    @FormUrlEncoded
    @POST("unathorised_action.php")
    suspend fun pushUnAuthorizedAccessKeys(
        @Field("hid") hid: String,
        @Field("uid") uid:String,
        @Field("emailid") email: String,
        @Field("keynum") keynum:String
    )

}


