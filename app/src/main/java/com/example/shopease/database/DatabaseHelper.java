package com.example.shopease.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ShopEase.db";
    private static final int DATABASE_VERSION = 1;

    // Users Table
    private static final String TABLE_USERS = "users";

    // Orders Table
    private static final String TABLE_ORDERS = "orders";

    public DatabaseHelper(Context context) {
        super(
                context,
                DATABASE_NAME,
                null,
                DATABASE_VERSION
        );
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createUsersTable =
                "CREATE TABLE " + TABLE_USERS + "(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT," +
                        "email TEXT UNIQUE," +
                        "password TEXT" +
                        ")";

        String createOrdersTable =
                "CREATE TABLE " + TABLE_ORDERS + "(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "productName TEXT," +
                        "price REAL," +
                        "status TEXT" +
                        ")";

        db.execSQL(createUsersTable);
        db.execSQL(createOrdersTable);
    }

    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion
    ) {

        db.execSQL(
                "DROP TABLE IF EXISTS " + TABLE_USERS
        );

        db.execSQL(
                "DROP TABLE IF EXISTS " + TABLE_ORDERS
        );

        onCreate(db);
    }

    // ==========================
    // USER REGISTRATION
    // ==========================

    public boolean registerUser(
            String name,
            String email,
            String password
    ) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put("name", name);
        values.put("email", email);
        values.put("password", password);

        long result =
                db.insert(
                        TABLE_USERS,
                        null,
                        values
                );

        db.close();

        return result != -1;
    }

    // ==========================
    // USER LOGIN
    // ==========================

    public boolean loginUser(
            String email,
            String password
    ) {

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM " + TABLE_USERS +
                                " WHERE email=? AND password=?",
                        new String[]{
                                email,
                                password
                        }
                );

        boolean exists =
                cursor.moveToFirst();

        cursor.close();
        db.close();

        return exists;
    }

    // ==========================
    // PLACE ORDER
    // ==========================

    public boolean placeOrder(
            String productName,
            double price
    ) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put(
                "productName",
                productName
        );

        values.put(
                "price",
                price
        );

        values.put(
                "status",
                "Processing"
        );

        long result =
                db.insert(
                        TABLE_ORDERS,
                        null,
                        values
                );

        db.close();

        return result != -1;
    }

    // ==========================
    // GET ALL ORDERS
    // ==========================

    public Cursor getOrders() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM " + TABLE_ORDERS,
                null
        );
    }

    // ==========================
    // CHECK EMAIL EXISTS
    // ==========================

    public boolean emailExists(
            String email
    ) {

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM " + TABLE_USERS +
                                " WHERE email=?",
                        new String[]{email}
                );

        boolean exists =
                cursor.moveToFirst();

        cursor.close();
        db.close();

        return exists;
    }
}