package com.example.ifsclookup.data.mapper

import com.example.ifsclookup.data.local.BankDetailsEntity
import com.example.ifsclookup.data.remote.BankDetailsDto
import com.example.ifsclookup.domain.BankDetails

fun BankDetailsDto.toDomain(): BankDetails = BankDetails(
    ifsc = ifsc,
    bankName = bankName,
    branch = branch,
    address = address,
    city = city,
    district = district,
    state = state,
    micr = micr
)

fun BankDetails.toEntity(savedAtMillis: Long): BankDetailsEntity = BankDetailsEntity(
    ifsc,
    bankName,
    branch,
    address,
    city,
    district,
    state,
    micr,
    savedAtMillis
)

fun BankDetailsEntity.toDomain(): BankDetails = BankDetails(
    ifsc = ifsc,
    bankName = bankName,
    branch = branch,
    address = address,
    city = city,
    district = district,
    state = state,
    micr = micr
)
