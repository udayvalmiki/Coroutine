package com.example.coroutineapp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import android.util.Log
class UserViewModel : ViewModel(){
    private val repository=UserRepository()
    fun loadUsers(){
        viewModelScope.launch{
            try{
                val users = repository.getUsers()
                Log.d("API_RESULT",users.toString())
            } catch (e: Exception){
                Log.e("API_ERROR",e.message.toString())
            }
        }
    }
}