package com.example.financeapp.ui.home

import androidx.lifecycle.*
import com.example.financeapp.data.entities.TransactionEntity
import com.example.financeapp.repository.TransactionRepository
import kotlinx.coroutines.launch

data class HomeUiState(
    val userName: String = "",
    val transactions: List<TransactionEntity> = emptyList(),
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0
)

class HomeViewModel(
    private val repository: TransactionRepository,
    private val userId: Int
) : ViewModel() {

    private val _uiState = MutableLiveData<HomeUiState>()
    val uiState: LiveData<HomeUiState> = _uiState

    init {
        loadTransactions()
    }

    private fun loadTransactions() {
        repository.getAllForUser(userId).observeForever { transactions ->
            val income = transactions.filter { it.type == "INCOME" }.sumOf { it.amount }
            val expense = transactions.filter { it.type == "EXPENSE" }.sumOf { it.amount }

            _uiState.value = HomeUiState(
                userName = "Juan Sebastián",
                transactions = transactions,
                totalIncome = income,
                totalExpense = expense
            )
        }
    }

    fun addTransaction(tx: TransactionEntity) = viewModelScope.launch {
        repository.add(tx)
        loadTransactions() // recarga datos
    }

    fun updateTransaction(tx: TransactionEntity) = viewModelScope.launch {
        repository.update(tx)
        loadTransactions()
    }

    fun deleteTransaction(tx: TransactionEntity) = viewModelScope.launch {
        repository.delete(tx)
        loadTransactions()
    }
}
