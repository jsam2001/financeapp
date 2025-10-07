package com.example.financeapp.repository

import android.content.Context
import com.example.financeapp.data.db.AppDatabase
import com.example.financeapp.data.entities.User

class UserRepository(private val db: AppDatabase) {
    suspend fun register(user: User): Long = db.userDao().insert(user)
    suspend fun getByEmail(email: String): User? = db.userDao().getByEmail(email)
    suspend fun getById(id: Int): User? = db.userDao().getById(id)
}

