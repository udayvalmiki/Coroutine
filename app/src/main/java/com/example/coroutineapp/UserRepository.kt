package com.example.coroutineapp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
class UserRepository{
    suspend fun getUsers(): List<User>{
        return withContext(Dispatchers.IO){
            RetrofitInstance.api.getUsers()
        }
    }
}