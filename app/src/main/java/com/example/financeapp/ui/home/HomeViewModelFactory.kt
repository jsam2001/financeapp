package com.example.financeapp.ui.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.financeapp.data.db.AppDatabase
import com.example.financeapp.repository.TransactionRepository

class HomeViewModelFactory(private val context: Context, userId: Int, userName: String) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val dao = AppDatabase.getInstance(context).transactionDao()
        val repo = TransactionRepository(dao as AppDatabase)
        return HomeViewModel(repo, userId = 1) as T
    }
}
