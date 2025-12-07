package com.example.applicationctil_moneytracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class Transactions {

    private DbMoneyTracker _moneytracker;

    public Transactions( DbMoneyTracker moneytracker ) {
        _moneytracker = moneytracker;
    }

    // C-R-U-D

    // C-reate
    public Transaction Create(int id, String type, int amount, String category, String description, String date, String payment_method)
    {
        SQLiteDatabase db = _moneytracker.getWritableDatabase();

        ContentValues record = new ContentValues();
        record.put("id", id);
        record.put("type", type);
        record.put("amount",amount);
        record.put("category", category);
        record.put("description", description);
        record.put("date", date);
        record.put("payment_method", payment_method);

        db.insert("transactions", null, record);
        db.close();

        Transaction result = new Transaction();
        result.Id = id;
        result.Type = type;
        result.Amount = amount;
        result.Category = category;
        result.Description = description;
        result.Date = date;
        result.Payment_method = payment_method;
        return result;
    }

    // R-ead
    public Transaction[] ReadAll()
    {
        SQLiteDatabase db = _moneytracker.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, type, amount, category, description, date, payment_method FROM transactions ORDER BY id", null);
        if(cursor.getCount()>0){

            Transaction[] resultArray = new Transaction[cursor.getCount()];
            int i=0;
            while (cursor.moveToNext())
            {
                Transaction result = new Transaction();
                result.Id = cursor.getInt(0);
                result.Type = cursor.getString(1);
                result.Amount = cursor.getInt(2);
                result.Category = cursor.getString(3);
                result.Description = cursor.getString(4);
                result.Date = cursor.getString(5);
                result.Payment_method = cursor.getString(6);
                resultArray[i++] = result;
            }
            return resultArray;
        }
        else
            return null;
    }

    public Transaction ReadById(int id) {
        SQLiteDatabase db = _moneytracker.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, type, amount, category, description, date, payment_method FROM transactions WHERE id=" + id, null);
        if (cursor.getCount() > 0 && cursor.moveToFirst()) {

            Transaction result = new Transaction();
            result.Id = cursor.getInt(0);
            result.Type = cursor.getString(1);
            result.Amount = cursor.getInt(2);
            result.Category = cursor.getString(3);
            result.Description = cursor.getString(4);
            result.Date = cursor.getString(5);
            result.Payment_method =cursor.getString(6);
            return result;

        } else
            return null;
    }

    // U-pdate
    public int Update(int id, String type, int amount, String category, String description, String date, String payment_method)
    {
        SQLiteDatabase db = _moneytracker.getWritableDatabase();

        ContentValues record = new ContentValues();
        record.put("id", id);
        record.put("type", type);
        record.put("amount", amount);
        record.put("category", category);
        record.put("description", description);
        record.put("date", date);
        record.put("payment_method", payment_method);

        int result = db.update("transactions", record, "id="+id, null);
        db.close();

        return result;
    }

    // D-elete
    public  int Delete(int id)
    {
        SQLiteDatabase db = _moneytracker.getWritableDatabase();
        int result = db.delete("transactions","id="+id, null);
        db.close();

        return result;
    }
}