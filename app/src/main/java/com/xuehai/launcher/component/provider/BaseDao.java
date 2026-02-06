package com.xuehai.launcher.component.provider;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.util.Locale;

abstract class BaseDao {
    protected SQLiteDatabase db;

    public BaseDao(SQLiteDatabase sQLiteDatabase) {
        this.db = sQLiteDatabase;
    }

    protected static int getInt(Cursor cursor, String str) {
        return cursor.getInt(cursor.getColumnIndex(str));
    }

    protected static long getLong(Cursor cursor, String str) {
        return cursor.getLong(cursor.getColumnIndex(str));
    }

    protected static String getString(Cursor cursor, String str) {
        return cursor.getString(cursor.getColumnIndex(str));
    }

    public abstract void createTable();

    public int delete(String str, String[] strArr) {
        return this.db.delete(getTableName(), str, strArr);
    }

    protected void delete(String str) throws SQLException {
        execSQL(String.format("DELETE FROM %s %s", getTableName(), str));
    }

    public void deleteAll() throws SQLException {
        execSQL(String.format("DELETE FROM %s", getTableName()));
    }

    public void dropTable() throws SQLException {
        this.db.execSQL("DROP TABLE IF EXISTS " + getTableName());
    }

    public void execSQL(String str) throws SQLException {
        this.db.execSQL(str);
    }

    public String format(String str, Object... objArr) {
        return String.format(Locale.getDefault(), str, objArr);
    }

    protected abstract String getTableName();

    public long insert(ContentValues contentValues) {
        return this.db.insert(getTableName(), null, contentValues);
    }

    public Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        return null;
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(getTableName());
        return sQLiteQueryBuilder.query(this.db, strArr, str, strArr2, str2, str3, str4);
    }

    public Cursor rawQuery(String str, String[] strArr) {
        return this.db.rawQuery(str, strArr);
    }

    protected Bundle selectionToBundle(String str, Object[] objArr) {
        Bundle bundle = new Bundle();
        if (str != null) {
            for (String str2 : String.format(Locale.getDefault(), str.replaceAll("[?]", "%s"), objArr).split("AND")) {
                String[] strArrSplit = str2.trim().split("=");
                if (strArrSplit.length == 2) {
                    bundle.putString(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return bundle;
    }

    public int update(ContentValues contentValues, String str, String[] strArr) {
        return this.db.update(getTableName(), contentValues, str, strArr);
    }

    public synchronized void updateColumn(String str, String str2) {
        Cursor cursorRawQuery = rawQuery("SELECT * from " + getTableName() + " limit 1 ", null);
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= cursorRawQuery.getColumnCount()) {
                break;
            }
            if (str.equalsIgnoreCase(cursorRawQuery.getColumnName(i))) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            execSQL("alter table " + getTableName() + " add " + str + " " + str2);
        }
        cursorRawQuery.close();
    }

    public abstract void updateTable();
}
