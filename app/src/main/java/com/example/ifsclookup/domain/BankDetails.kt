package com.example.ifsclookup.domain

data class BankDetails(
    val ifsc: String,
    val bankName: String,
    val branch: String,
    val address: String,
    val city: String,
    val district: String,
    val state: String,
    val micr: String?
)
