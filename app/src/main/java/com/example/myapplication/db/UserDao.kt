//package com.example.myapplication.db
//
//import androidx.room.Dao
//import androidx.room.Insert
//import androidx.room.Query
//import com.example.myapplication.models.User
//
//@Dao
//
//interface UserDao {
//
//    @Insert
//    suspend fun insertUser(user: User)
//
//    @Query("select * from Users")
//    suspend fun getAllUsers():List<User>
//
//    @Query("select * from Users where id = id")
//    suspend fun getAllUsersById(id:Int):List<User>
//
//    @Query("select * from Users where keys = :keys")
//    suspend fun getAllUsersByKeys(keys:List<String>):List<User>
//
//    @Query("SELECT * FROM Users WHERE keys LIKE '%' || :key || '%'")
//    suspend fun getUsersByKey(key: String): List<User>
//
//    suspend fun getUsersByKeys(keys: List<String>): List<User> {
//        return keys.flatMap { key -> getUsersByKey(key) }.distinct()
//    }
//
//
//
//
//
//}