//package com.example.myapplication.db
//
//import androidx.room.TypeConverter
//import androidx.room.TypeConverters
//import com.example.myapplication.models.User
//
//class Converters {
//
//    @TypeConverter
//    fun listToString(keysList:List<String>?):String {
//
//         return keysList?.let {
//
//             keysList.joinToString(",")
//
//        } ?:""
//
//    }
//
//
//    @TypeConverter
//    fun stringToList(keysString:String?):List<String> {
//
//       return keysString?.let {
//
//            if (keysString.equals("")) {
//
//                return ArrayList<String>()
//            }
//
//            return keysString.split(",")
//
//        } ?: ArrayList<String>()
//
//    }
//
//
//}
