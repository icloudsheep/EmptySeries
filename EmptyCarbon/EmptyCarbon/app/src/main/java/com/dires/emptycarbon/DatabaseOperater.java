package com.dires.emptycarbon;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;

public class DatabaseOperater extends BaseActivity {

    private final DatabaseHelper helper;
    private final DateTimeFormatter formatter;

    public DatabaseOperater(Context context) {
        helper = new DatabaseHelper(context);
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }

    public void insert
            (int id, String programme, String programme_sign, String number, String number_sign,
             String carbon, String carbon_sign, String item, String item_chinese) {
        LocalDateTime time = LocalDateTime.now();
        ContentValues values = new ContentValues();
        values.put("id", id);
        values.put("programme", programme);
        values.put("programme_sign", programme_sign);
        values.put("number", number);
        values.put("number_sign", number_sign);
        values.put("carbon", carbon);
        values.put("carbon_sign", carbon_sign);
        values.put("item", item);
        values.put("item_chinese", item_chinese);
        values.put("time", time.format(formatter));
        SQLiteDatabase db = helper.getWritableDatabase();
        db.insert(Constants.TABLENAME, null, values);
        db.close();
    }

    public void delete(databaseItem deleteItem, int intInput, String stringInput) {
        if (deleteItem.equals(databaseItem.id)) {
            SQLiteDatabase db = helper.getWritableDatabase();
            String sql = "delete from " + Constants.TABLENAME +
                    " where id = " + intInput;
            db.execSQL(sql);
            db.close();
        }
        if (deleteItem.equals(databaseItem.programme)) {
            SQLiteDatabase db = helper.getWritableDatabase();
            String sql = "delete from " + Constants.TABLENAME +
                    " where programme = " + stringInput;
            db.execSQL(sql);
            db.close();
        }
        if (deleteItem.equals(databaseItem.number)) {
            SQLiteDatabase db = helper.getWritableDatabase();
            String sql = "delete from " + Constants.TABLENAME +
                    " where number = " + stringInput;
            db.execSQL(sql);
            db.close();
        }
        if (deleteItem.equals(databaseItem.carbon)) {
            SQLiteDatabase db = helper.getWritableDatabase();
            String sql = "delete from " + Constants.TABLENAME +
                    " where carbon = " + stringInput;
            db.execSQL(sql);
            db.close();
        }
        if (deleteItem.equals(databaseItem.item)) {
            SQLiteDatabase db = helper.getWritableDatabase();
            String sql = "delete from " + Constants.TABLENAME +
                    " where item = " + stringInput;
            db.execSQL(sql);
            db.close();
        }
        if (deleteItem.equals(databaseItem.time)) {
            SQLiteDatabase db = helper.getWritableDatabase();
            String sql = "delete from " + Constants.TABLENAME +
                    " where time = \"" + stringInput + "\"";
            db.execSQL(sql);
            db.close();
        }
    }

    public ArrayList<HashMap<Object, Object>> getAllData() {
        ArrayList<HashMap<Object, Object>> backArray = new ArrayList<>();
        HashMap<Object, Object> backItem = new HashMap<>();
        SQLiteDatabase db = helper.getWritableDatabase();
        String sql = "select * from " + Constants.TABLENAME;
        Cursor cu = db.rawQuery(sql, null);
        while(cu.moveToNext()) {
            backItem.clear();
            backItem.put("id", cu.getInt(0));
            backItem.put("programme", cu.getString(1));
            backItem.put("programme_sign", cu.getString(2));
            backItem.put("number", cu.getString(3));
            backItem.put("number_sign", cu.getString(4));
            backItem.put("carbon", cu.getString(5));
            backItem.put("carbon_sign", cu.getString(6));
            backItem.put("item", cu.getString(7));
            backItem.put("item_chinese", cu.getString(8));
            backItem.put("time", cu.getString(9));
            backArray.add(new HashMap<>(backItem));
        }
        cu.close();
        db.close();
        return backArray;
    }

}
