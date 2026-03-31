package com.jorlina.retroview.LogInViewMedel

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.jorlina.retroview.R

class ViewModel :  ViewModel() {

    private val _loginResult = MutableLiveData<Boolean>()
    var loginResult: LiveData<Boolean> = _loginResult

    private val _errorMessage = MutableLiveData<String>()
    var errorMessage: LiveData<String> = _errorMessage


    fun login(username: String, password: String){

        if(username.isBlank()){
            _errorMessage.value = "El usuario no puede vacio"
            return
        }

        if(password.length <= 5){
            _errorMessage.value = "La contraseña debe tener mas de 5 caracteres"
            return
        }

        _errorMessage.value = null
        _loginResult.value = true
    }
}