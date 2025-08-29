//package com.example.myapplication.db
//
//import androidx.room.Database
//import androidx.room.RoomDatabase
//import androidx.room.TypeConverter
//import androidx.room.TypeConverters
//import com.example.myapplication.models.Keys
//import com.example.myapplication.models.User
//
//@Database(entities = [User::class,Keys::class], version = 1)
//@TypeConverters(Converters::class)
//
//abstract class AppDatabase : RoomDatabase() {
//
//    abstract fun getUserDao() : UserDao
//    abstract fun getKeyDao() : KeyDao
//}