package com.example.ifsclookup.data.local;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bank_details")
public class BankDetailsEntity {
    @PrimaryKey
    @NonNull
    public final String ifsc;
    public final String bankName;
    public final String branch;
    public final String address;
    public final String city;
    public final String district;
    public final String state;
    @Nullable
    public final String micr;
    public final long savedAtMillis;

    public BankDetailsEntity(
            @NonNull String ifsc,
            String bankName,
            String branch,
            String address,
            String city,
            String district,
            String state,
            @Nullable String micr,
            long savedAtMillis
    ) {
        this.ifsc = ifsc;
        this.bankName = bankName;
        this.branch = branch;
        this.address = address;
        this.city = city;
        this.district = district;
        this.state = state;
        this.micr = micr;
        this.savedAtMillis = savedAtMillis;
    }
}
