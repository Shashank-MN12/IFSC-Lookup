package com.example.ifsclookup.data.remote

import com.google.gson.annotations.SerializedName

data class BankDetailsDto(
    @SerializedName("IFSC") val ifsc: String,
    @SerializedName("BANK") val bankName: String,
    @SerializedName("BRANCH") val branch: String,
    @SerializedName("ADDRESS") val address: String,
    @SerializedName("CITY") val city: String,
    @SerializedName("DISTRICT") val district: String,
    @SerializedName("STATE") val state: String,
    @SerializedName("MICR") val micr: String?
)
