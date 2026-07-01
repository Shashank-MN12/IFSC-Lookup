package com.example.ifsclookup.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(
        entities = {BankDetailsEntity.class},
        version = 1,
        exportSchema = false
)
public abstract class IfscDatabase extends RoomDatabase {
    public abstract BankDetailsDao bankDetailsDao();
}
