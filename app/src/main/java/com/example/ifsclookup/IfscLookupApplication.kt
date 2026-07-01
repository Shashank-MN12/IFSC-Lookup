package com.example.ifsclookup

import android.app.Application
import androidx.room.Room
import com.example.ifsclookup.data.local.IfscDatabase
import com.example.ifsclookup.data.remote.IfscApiService
import com.example.ifsclookup.data.repository.IfscRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class IfscLookupApplication : Application() {
    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            IfscDatabase::class.java,
            "ifsc_lookup.db"
        ).build()
    }

    private val apiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://ifsc.razorpay.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(IfscApiService::class.java)
    }

    val repository by lazy {
        IfscRepository(
            apiService = apiService,
            bankDetailsDao = database.bankDetailsDao()
        )
    }
}
