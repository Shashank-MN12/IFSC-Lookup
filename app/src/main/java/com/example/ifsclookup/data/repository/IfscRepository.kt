package com.example.ifsclookup.data.repository

import com.example.ifsclookup.data.local.BankDetailsDao
import com.example.ifsclookup.data.mapper.toDomain
import com.example.ifsclookup.data.mapper.toEntity
import com.example.ifsclookup.data.remote.IfscApiService
import com.example.ifsclookup.domain.BankDetails
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class IfscRepository(
    private val apiService: IfscApiService,
    private val bankDetailsDao: BankDetailsDao,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun lookup(rawIfsc: String): LookupResult = withContext(ioDispatcher) {
        val ifsc = rawIfsc.trim().uppercase()
        if (!isValidIfsc(ifsc)) {
            return@withContext LookupResult.Error(
                "Enter a valid 11-character IFSC code, for example SBIN0001234."
            )
        }

        val cached = bankDetailsDao.findByIfsc(ifsc)?.toDomain()

        try {
            val bankDetails = apiService.lookupIfsc(ifsc).toDomain()
            bankDetailsDao.upsert(bankDetails.toEntity(System.currentTimeMillis()))
            LookupResult.Success(bankDetails, DataSource.Network)
        } catch (exception: HttpException) {
            if (exception.code() == 404) {
                LookupResult.Error("No bank branch was found for $ifsc.")
            } else {
                cached?.let { LookupResult.Success(it, DataSource.Cache) }
                    ?: LookupResult.Error("Server error ${exception.code()}. Please try again.")
            }
        } catch (exception: IOException) {
            cached?.let { LookupResult.Success(it, DataSource.Cache) }
                ?: LookupResult.Error("Could not reach the IFSC service. Check your internet connection.")
        } catch (exception: Exception) {
            cached?.let { LookupResult.Success(it, DataSource.Cache) }
                ?: LookupResult.Error("Something went wrong while looking up this IFSC code.")
        }
    }

    suspend fun recentLookups(): List<BankDetails> = withContext(ioDispatcher) {
        bankDetailsDao.recentLookups().map { it.toDomain() }
    }

    private fun isValidIfsc(ifsc: String): Boolean {
        return Regex("^[A-Z]{4}0[A-Z0-9]{6}$").matches(ifsc)
    }
}

sealed interface LookupResult {
    data class Success(
        val bankDetails: BankDetails,
        val source: DataSource
    ) : LookupResult

    data class Error(
        val message: String
    ) : LookupResult
}

enum class DataSource {
    Network,
    Cache
}
