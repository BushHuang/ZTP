package com.xuehai.launcher.component.provider;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

class CacheDao extends BaseDao {

    public static class Properties {
        public static final String ID = "_id";
        public static final String KEY = "_key";
        public static final String TABLE_NAME = "cahce";
        public static final String VALUE = "_value";
    }

    public CacheDao(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    @Override
    public void createTable() throws SQLException {
        this.db.execSQL("CREATE TABLE IF NOT EXISTS cahce(_id INTEGER PRIMARY KEY AUTOINCREMENT, _key VARCHAR, _value VARCHAR)");
    }

    @Override
    public void dropTable() {
    }

    @Override
    protected String getTableName() {
        return "cahce";
    }

    @Override
    public void updateTable() {
    }
}
