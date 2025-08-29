//package com.example.myapplication.db
//
//import android.content.Context
//import androidx.room.Room
//import com.eegrab.post_project.api.RetrofitInstance
//
//object DBInstance {
//
//    lateinit var db:AppDatabase
//
//    fun buildDB(c: Context) {
//
//        synchronized(this) {
//
//            if (!DBInstance::db.isInitialized) {
//                db = Room.databaseBuilder(
//                    c,
//                    AppDatabase::class.java,
//                    "my-data-db"
//                ).build()
//
//            }
//        }
//
//    }
//}