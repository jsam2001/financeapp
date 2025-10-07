package com.example.financeapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.financeapp.data.db.AppDatabase
import com.example.financeapp.data.entities.User
import com.example.financeapp.repository.UserRepository
import com.example.financeapp.util.SecurityUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = UserRepository(AppDatabase.getInstance(application))
    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            val exists = repo.getByEmail(email)
            if (exists != null) {
                _authState.value = AuthState.Error("Email ya registrado")
                return@launch
            }
            val hash = SecurityUtils.sha256(password)
            val id = repo.register(User(name = name, email = email, passwordHash = hash))
            _authState.value = AuthState.Registered(id.toInt())
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val user = repo.getByEmail(email)
            if (user == null) {
                _authState.value = AuthState.Error("Usuario no encontrado")
                return@launch
            }
            val hash = SecurityUtils.sha256(password)
            if (user.passwordHash != hash) {
                _authState.value = AuthState.Error("Contraseña incorrecta")
                return@launch
            }
            _authState.value = AuthState.LoggedIn(user.id)
        }
    }
}

sealed class AuthState {
    object Idle : AuthState()
    data class Error(val message: String) : AuthState()
    data class Registered(val userId: Int) : AuthState()
    data class LoggedIn(val userId: Int) : AuthState()
}
