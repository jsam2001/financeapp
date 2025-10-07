package com.example.financeapp.repository

import androidx.lifecycle.LiveData
import com.example.financeapp.data.db.AppDatabase
import com.example.financeapp.data.entities.TransactionEntity

class TransactionRepository(private val db: AppDatabase) {

    suspend fun add(tx: TransactionEntity) = db.transactionDao().insert(tx)

    suspend fun update(tx: TransactionEntity) = db.transactionDao().update(tx)

    suspend fun delete(tx: TransactionEntity) = db.transactionDao().delete(tx)

    fun getAllForUser(userId: Int): LiveData<List<TransactionEntity>> =
        db.transactionDao().getAllForUser(userId)

    suspend fun getById(id: Int) = db.transactionDao().getById(id)
}
