//package com.example.myapplication.models
//
//import androidx.room.ColumnInfo
//import androidx.room.Entity
//import androidx.room.ForeignKey
//import androidx.room.Index
//import androidx.room.PrimaryKey
//
//@Entity(tableName = "Keys"
//    , foreignKeys = [ForeignKey(entity = User::class
//    , parentColumns = ["rfId"]
//    , childColumns = ["rfid"]
//    , onDelete = ForeignKey.CASCADE)], indices = [Index(value = ["rfid"])])
//
//data class Keys(
//    @PrimaryKey(autoGenerate = false)
//    @ColumnInfo("key")val key:Int = 0
//                ,@ColumnInfo("rfid") val rfid:String)
