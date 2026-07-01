package com.example.ifsclookup.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface BankDetailsDao {
    @Query("SELECT * FROM bank_details WHERE ifsc = :ifsc LIMIT 1")
    BankDetailsEntity findByIfsc(String ifsc);

    @Query("SELECT * FROM bank_details ORDER BY savedAtMillis DESC LIMIT 5")
    List<BankDetailsEntity> recentLookups();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void upsert(BankDetailsEntity bankDetails);
}
