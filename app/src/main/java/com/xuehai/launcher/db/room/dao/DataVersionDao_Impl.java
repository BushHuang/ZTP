package com.xuehai.launcher.db.room.dao;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.xuehai.launcher.db.room.entities.DataVersion;
import java.util.Collections;
import java.util.List;

public final class DataVersionDao_Impl implements DataVersionDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<DataVersion> __insertionAdapterOfDataVersion;

    public DataVersionDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfDataVersion = new EntityInsertionAdapter<DataVersion>(roomDatabase) {
            @Override
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DataVersion dataVersion) {
                if (dataVersion.getKey() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, dataVersion.getKey());
                }
                supportSQLiteStatement.bindLong(2, dataVersion.getVersion());
            }

            @Override
            public String createQuery() {
                return "INSERT OR REPLACE INTO `data_version` (`key`,`version`) VALUES (?,?)";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override
    public DataVersion getVersion(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM data_version WHERE `key`=?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        DataVersion dataVersion = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            if (cursorQuery.moveToFirst()) {
                if (!cursorQuery.isNull(columnIndexOrThrow)) {
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                dataVersion = new DataVersion(string, cursorQuery.getLong(columnIndexOrThrow2));
            }
            return dataVersion;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override
    public void updateVersion(DataVersion dataVersion) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDataVersion.insert((EntityInsertionAdapter<DataVersion>) dataVersion);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
