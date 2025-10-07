package com.example.financeapp.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.financeapp.data.db.AppDatabase
import com.example.financeapp.data.entities.TransactionEntity
import com.example.financeapp.repository.TransactionRepository
import kotlinx.coroutines.launch

class TransactionViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = TransactionRepository(AppDatabase.getInstance(application))
    private val _userId = MutableLiveData<Int>()

    val transactions: LiveData<List<TransactionEntity>> = _userId.switchMap { id ->
        repo.getAllForUser(id)
    }

    fun addTransaction(tx: TransactionEntity, onDone: (() -> Unit)? = null) = viewModelScope.launch {
        repo.add(tx)
        onDone?.invoke()
    }

    fun updateTransaction(tx: TransactionEntity, onDone: (() -> Unit)? = null) = viewModelScope.launch {
        repo.update(tx)
        onDone?.invoke()
    }

    fun deleteTransaction(tx: TransactionEntity, onDone: (() -> Unit)? = null) = viewModelScope.launch {
        repo.delete(tx)
        onDone?.invoke()
    }

    fun setUserId(userId: Int) {
        _userId.value = userId
    }

    suspend fun getById(id: Int) = repo.getById(id)
}

