package com.alondra.proyectofinalcarlosd.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "Inventario.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_USERS = "users";
    private static final String TABLE_INVENTORY = "inventory_items";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "name TEXT NOT NULL, "
                + "username TEXT NOT NULL UNIQUE, "
                + "password_hash TEXT NOT NULL, "
                + "created_at INTEGER NOT NULL"
                + ")");

        db.execSQL("CREATE TABLE " + TABLE_INVENTORY + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "created_by TEXT NOT NULL, "
                + "upc TEXT NOT NULL UNIQUE, "
                + "description TEXT NOT NULL, "
                + "units INTEGER NOT NULL, "
                + "price REAL NOT NULL, "
                + "size TEXT NOT NULL, "
                + "created_at INTEGER NOT NULL"
                + ")");

        seedAdminUser(db);
        seedDemoUser(db);
        seedDemoInventory(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVENTORY);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    public boolean authenticate(String username, String password) {
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.query(
                TABLE_USERS,
                new String[]{"password_hash"},
                "username = ?",
                new String[]{username},
                null,
                null,
                null
        )) {
            if (!cursor.moveToFirst()) {
                return false;
            }

            String storedHash = cursor.getString(cursor.getColumnIndexOrThrow("password_hash"));
            return PasswordHasher.verifyPassword(password, storedHash);
        }
    }

    public boolean createUser(String name, String username, String password) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("username", username);
        values.put("password_hash", PasswordHasher.hashPassword(password));
        values.put("created_at", System.currentTimeMillis());

        try {
            return getWritableDatabase().insertOrThrow(TABLE_USERS, null, values) > 0;
        } catch (SQLiteConstraintException exception) {
            return false;
        }
    }

    public boolean createInventoryItem(
            String createdBy,
            String upc,
            String description,
            int units,
            double price,
            String size
    ) {
        ContentValues values = new ContentValues();
        values.put("created_by", createdBy);
        values.put("upc", upc);
        values.put("description", description);
        values.put("units", units);
        values.put("price", price);
        values.put("size", size);
        values.put("created_at", System.currentTimeMillis());

        try {
            return getWritableDatabase().insertOrThrow(TABLE_INVENTORY, null, values) > 0;
        } catch (SQLiteConstraintException exception) {
            return false;
        }
    }

    public int getInventoryItemCount() {
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_INVENTORY, null)) {
            if (!cursor.moveToFirst()) {
                return 0;
            }
            return cursor.getInt(0);
        }
    }

    private void seedAdminUser(SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put("name", "Administrator");
        values.put("username", "admin");
        values.put("password_hash", PasswordHasher.hashPassword("admin123"));
        values.put("created_at", System.currentTimeMillis());
        db.insert(TABLE_USERS, null, values);
    }

    private void seedDemoUser(SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put("name", "Demo User");
        values.put("username", "demo");
        values.put("password_hash", PasswordHasher.hashPassword("demo123"));
        values.put("created_at", System.currentTimeMillis());
        db.insert(TABLE_USERS, null, values);
    }

    private void seedDemoInventory(SQLiteDatabase db) {
        insertInventoryItem(db, "admin", "000111222333", "Notebook", 12, 3.49, "Standard");
        insertInventoryItem(db, "admin", "000111222444", "Pencil Pack", 25, 1.99, "10 count");
        insertInventoryItem(db, "admin", "000111222555", "USB Cable", 8, 6.99, "3 ft");
    }

    private void insertInventoryItem(
            SQLiteDatabase db,
            String createdBy,
            String upc,
            String description,
            int units,
            double price,
            String size
    ) {
        ContentValues values = new ContentValues();
        values.put("created_by", createdBy);
        values.put("upc", upc);
        values.put("description", description);
        values.put("units", units);
        values.put("price", price);
        values.put("size", size);
        values.put("created_at", System.currentTimeMillis());
        db.insert(TABLE_INVENTORY, null, values);
    }
}
