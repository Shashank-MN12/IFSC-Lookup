package com.example.ifsclookup.data.remote

import retrofit2.http.GET
import retrofit2.http.Path

interface IfscApiService {
    @GET("{ifsc}")
    suspend fun lookupIfsc(@Path("ifsc") ifsc: String): BankDetailsDto
}
