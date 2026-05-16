package com.dires.emptycarbon;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;
public class DatabaseHelper extends SQLiteOpenHelper {
    public DatabaseHelper(@Nullable Context context) {
        super(context, Constants.DATEBASENAME, null, Constants.DATEBASEVERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String sql = "create table " + Constants.TABLENAME +
                "(id integer,programme varchar,programme_sign varchar,number varchar,number_sign varchar,carbon varchar,carbon_sign varchar,item varchar,item_chinese varchar,time varchar)";
        sqLiteDatabase.execSQL(sql);
    }
    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        //run when database is upgraded
    }
}
