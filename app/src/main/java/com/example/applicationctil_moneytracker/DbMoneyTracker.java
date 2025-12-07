package com.example.applicationctil_moneytracker;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DbMoneyTracker extends SQLiteOpenHelper {
    public DbMoneyTracker(@Nullable Context context, @Nullable String dataBaseFileName, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, dataBaseFileName, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS transactions( id INT PRIMARY KEY, type TEXT(15), amount INT, category TEXT(30), description TEXT(50), date TEXT(15), payment_method TEXT(15))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        /*
        switch (newVersion)
        {
            case 2:
                db.execSQL("ALTER TABLE personas ADD COLUMN email TEXT(30)");
                break;
        }
        */
    }
}