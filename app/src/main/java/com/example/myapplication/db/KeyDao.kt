//package com.example.myapplication.db
//
//import androidx.room.Dao
//import androidx.room.Insert
//import androidx.room.Query
//import com.example.myapplication.models.Keys
//
//@Dao
//
//interface KeyDao {
//
//    @Insert
//    suspend fun insertKey(keys: Keys)
//
//
//
//@Query("select * from Keys where `key`=:key")
//    suspend fun getRfidByKey(key:Int):List<Keys>
//
//
//}