package com.example.financeapp

import android.app.Application

class FinanceApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Inicialización lazy del DB en AppDatabase.getInstance(context)
    }
}
