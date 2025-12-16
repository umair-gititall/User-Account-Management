package com.example.cp2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class DatabaseHandler extends SQLiteOpenHelper {

    final private static String DBNAME = "Accounts";
    final private static int VERSION = 1;

    public DatabaseHandler(Context context) {
        super(context, DBNAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE IF NOT EXISTS USERS(" +
                "username TEXT PRIMARY KEY," +
                "email TEXT UNIQUE NOT NULL," +
                "password TEXT," +
                "dob TEXT" +
                ")";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        String query = "DROP TABLE IF EXISTS USERS";
        db.execSQL(query);
        onCreate(db);
    }

    public Boolean AddUser(String username, String email, String password, String dob) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("username", username);
        values.put("email", email);
        values.put("password", password);
        values.put("dob", dob);

        long result = db.insert("USERS", null, values);
        db.close();
        return result != -1;
    }

    public Boolean VerifyUser(String username, String password)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM USERS WHERE username =? AND password =?";
        String[] attr = new String[]{username, password};

        Cursor cursor = db.rawQuery(query, attr);
        Boolean result = cursor.moveToFirst();

        cursor.close();
        db.close();
        return result;
    }

    public Boolean UpdatePassword(String email, String password)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("password", password);

        long result =  db.update("USERS",values, "email=?", new String[]{email});

        db.close();
        return result != 0;
    }

    public Boolean DeleteAccount(String email)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        long result =  db.delete("USERS","email=?", new String[]{email});

        db.close();
        return result != 0;
    }
}
