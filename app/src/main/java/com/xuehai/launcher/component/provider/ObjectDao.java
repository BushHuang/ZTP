package com.xuehai.launcher.component.provider;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

abstract class ObjectDao<T> extends BaseDao {
    public ObjectDao(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public abstract T dealCursor(Cursor cursor);

    public void insert(T t) {
        execSQL(insertSql(t));
    }

    protected abstract String insertSql(T t);

    protected T query(String str, String[] strArr) {
        Cursor cursorRawQuery = rawQuery(str, strArr);
        T tDealCursor = null;
        try {
            if (cursorRawQuery == null) {
                return null;
            }
            try {
                if (cursorRawQuery.moveToNext()) {
                    tDealCursor = dealCursor(cursorRawQuery);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return tDealCursor;
        } finally {
            cursorRawQuery.close();
        }
    }

    public T queryWhere(String str, String[] strArr) {
        return query("SELECT * FROM " + getTableName() + " " + str, strArr);
    }

    public List<T> queryWhereList(String str, String[] strArr) {
        return rawQueryList("SELECT * FROM " + getTableName() + " " + str, strArr);
    }

    protected List<T> rawQueryList(String str, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = rawQuery(str, strArr);
        if (cursorRawQuery == null) {
            return arrayList;
        }
        while (cursorRawQuery.moveToNext()) {
            try {
                try {
                    arrayList.add(dealCursor(cursorRawQuery));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                cursorRawQuery.close();
            }
        }
        return arrayList;
    }

    public void update(T t) {
        execSQL(updateSql(t));
    }

    protected abstract String updateSql(T t);
}
