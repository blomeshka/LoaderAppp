package com.loaderapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "loader_app.db";
    private static final int DATABASE_VERSION = 1;
    
    // Table name
    private static final String TABLE_ORDERS = "orders";
    
    // Columns
    private static final String COL_ID = "id";
    private static final String COL_ADDRESS = "address";
    private static final String COL_DATETIME = "datetime";
    private static final String COL_DESCRIPTION = "description";
    private static final String COL_PRICE = "price_per_hour";
    private static final String COL_STATUS = "status";
    private static final String COL_TAKEN_BY = "taken_by";
    
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_ORDERS + " (" +
                COL_ID + " TEXT PRIMARY KEY, " +
                COL_ADDRESS + " TEXT, " +
                COL_DATETIME + " TEXT, " +
                COL_DESCRIPTION + " TEXT, " +
                COL_PRICE + " TEXT, " +
                COL_STATUS + " TEXT, " +
                COL_TAKEN_BY + " TEXT)";
        db.execSQL(createTable);
    }
    
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        onCreate(db);
    }
    
    // Добавить заказ
    public boolean addOrder(Order order) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(COL_ID, order.getId());
        values.put(COL_ADDRESS, order.getAddress());
        values.put(COL_DATETIME, order.getDateTime());
        values.put(COL_DESCRIPTION, order.getDescription());
        values.put(COL_PRICE, order.getPricePerHour());
        values.put(COL_STATUS, order.getStatus());
        values.put(COL_TAKEN_BY, order.getTakenBy());
        
        long result = db.insert(TABLE_ORDERS, null, values);
        db.close();
        
        return result != -1;
    }
    
    // Получить все доступные заказы
    public List<Order> getAvailableOrders() {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        Cursor cursor = db.query(TABLE_ORDERS, null, 
                COL_STATUS + "=?", new String[]{"available"},
                null, null, COL_DATETIME + " ASC");
        
        if (cursor.moveToFirst()) {
            do {
                Order order = cursorToOrder(cursor);
                orders.add(order);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return orders;
    }
    
    // Получить взятые заказы
    public List<Order> getTakenOrders() {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        Cursor cursor = db.query(TABLE_ORDERS, null,
                COL_STATUS + "=?", new String[]{"taken"},
                null, null, COL_DATETIME + " DESC");
        
        if (cursor.moveToFirst()) {
            do {
                Order order = cursorToOrder(cursor);
                orders.add(order);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return orders;
    }
    
    // Взять заказ
    public boolean takeOrder(String orderId, String loaderName) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(COL_STATUS, "taken");
        values.put(COL_TAKEN_BY, loaderName);
        
        int rows = db.update(TABLE_ORDERS, values, 
                COL_ID + "=?", new String[]{orderId});
        db.close();
        
        return rows > 0;
    }
    
    // Получить все заказы
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        Cursor cursor = db.query(TABLE_ORDERS, null, null, null, 
                null, null, COL_DATETIME + " DESC");
        
        if (cursor.moveToFirst()) {
            do {
                Order order = cursorToOrder(cursor);
                orders.add(order);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return orders;
    }
    
    private Order cursorToOrder(Cursor cursor) {
        Order order = new Order();
        order.setId(cursor.getString(cursor.getColumnIndexOrThrow(COL_ID)));
        order.setAddress(cursor.getString(cursor.getColumnIndexOrThrow(COL_ADDRESS)));
        order.setDateTime(cursor.getString(cursor.getColumnIndexOrThrow(COL_DATETIME)));
        order.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)));
        order.setPricePerHour(cursor.getString(cursor.getColumnIndexOrThrow(COL_PRICE)));
        order.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUS)));
        order.setTakenBy(cursor.getString(cursor.getColumnIndexOrThrow(COL_TAKEN_BY)));
        return order;
    }
}
