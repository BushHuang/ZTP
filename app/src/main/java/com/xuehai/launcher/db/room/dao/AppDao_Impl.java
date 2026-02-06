package com.xuehai.launcher.db.room.dao;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.xuehai.launcher.db.room.entities.AppDetail;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlinx.coroutines.flow.Flow;

public final class AppDao_Impl implements AppDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<AppDetail> __deletionAdapterOfAppDetail;
    private final EntityInsertionAdapter<AppDetail> __insertionAdapterOfAppDetail;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

    public AppDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfAppDetail = new EntityInsertionAdapter<AppDetail>(roomDatabase) {
            @Override
            public void bind(SupportSQLiteStatement supportSQLiteStatement, AppDetail appDetail) {
                if (appDetail.getPackageName() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, appDetail.getPackageName());
                }
                if (appDetail.getAppId() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, appDetail.getAppId());
                }
                if (appDetail.getAppCode() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, appDetail.getAppCode());
                }
                if (appDetail.getAppName() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, appDetail.getAppName());
                }
                supportSQLiteStatement.bindLong(5, appDetail.getVersionCode());
                if (appDetail.getVersionName() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, appDetail.getVersionName());
                }
                if (appDetail.getDownloadUrl() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, appDetail.getDownloadUrl());
                }
                if (appDetail.getMd5() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, appDetail.getMd5());
                }
                supportSQLiteStatement.bindLong(9, appDetail.getType());
                supportSQLiteStatement.bindLong(10, appDetail.getOrder());
                supportSQLiteStatement.bindLong(11, appDetail.getProgramType());
                if (appDetail.getBeautifyIcon() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, appDetail.getBeautifyIcon());
                }
                supportSQLiteStatement.bindLong(13, appDetail.getShow() ? 1L : 0L);
                supportSQLiteStatement.bindLong(14, appDetail.getNeedUpdate() ? 1L : 0L);
                supportSQLiteStatement.bindLong(15, appDetail.getUpdatedAt());
            }

            @Override
            public String createQuery() {
                return "INSERT OR REPLACE INTO `app_detail` (`package_name`,`app_id`,`app_code`,`app_name`,`version_code`,`version_name`,`download_url`,`md5`,`type`,`order`,`program_type`,`beautify_icon`,`show`,`needUpdate`,`updated_at`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__deletionAdapterOfAppDetail = new EntityDeletionOrUpdateAdapter<AppDetail>(roomDatabase) {
            @Override
            public void bind(SupportSQLiteStatement supportSQLiteStatement, AppDetail appDetail) {
                if (appDetail.getPackageName() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, appDetail.getPackageName());
                }
            }

            @Override
            public String createQuery() {
                return "DELETE FROM `app_detail` WHERE `package_name` = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(roomDatabase) {
            @Override
            public String createQuery() {
                return "DELETE FROM app_detail";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override
    public void delete(List<AppDetail> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfAppDetail.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override
    public void deleteAll() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(supportSQLiteStatementAcquire);
        }
    }

    @Override
    public void insertOrUpdateApps(List<AppDetail> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAppDetail.insert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override
    public Flow<List<AppDetail>> loadAllApps() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM app_detail", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"app_detail"}, new Callable<List<AppDetail>>() {
            @Override
            public List<AppDetail> call() throws Exception {
                int i;
                String string;
                Cursor cursorQuery = DBUtil.query(AppDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "package_name");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "app_id");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "app_code");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "app_name");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version_code");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version_name");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "download_url");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "order");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "program_type");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "beautify_icon");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "show");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "needUpdate");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updated_at");
                    int i2 = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        AppDetail appDetail = new AppDetail();
                        if (cursorQuery.isNull(columnIndexOrThrow)) {
                            i = columnIndexOrThrow;
                            string = null;
                        } else {
                            i = columnIndexOrThrow;
                            string = cursorQuery.getString(columnIndexOrThrow);
                        }
                        appDetail.setPackageName(string);
                        appDetail.setAppId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        appDetail.setAppCode(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        appDetail.setAppName(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                        int i3 = columnIndexOrThrow2;
                        int i4 = columnIndexOrThrow3;
                        appDetail.setVersionCode(cursorQuery.getLong(columnIndexOrThrow5));
                        appDetail.setVersionName(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                        appDetail.setDownloadUrl(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                        appDetail.setMd5(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                        appDetail.setType(cursorQuery.getInt(columnIndexOrThrow9));
                        appDetail.setOrder(cursorQuery.getInt(columnIndexOrThrow10));
                        appDetail.setProgramType(cursorQuery.getInt(columnIndexOrThrow11));
                        appDetail.setBeautifyIcon(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                        boolean z = true;
                        appDetail.setShow(cursorQuery.getInt(columnIndexOrThrow13) != 0);
                        int i5 = i2;
                        if (cursorQuery.getInt(i5) == 0) {
                            z = false;
                        }
                        appDetail.setNeedUpdate(z);
                        int i6 = columnIndexOrThrow5;
                        int i7 = columnIndexOrThrow15;
                        int i8 = columnIndexOrThrow4;
                        appDetail.setUpdatedAt(cursorQuery.getLong(i7));
                        arrayList.add(appDetail);
                        columnIndexOrThrow4 = i8;
                        columnIndexOrThrow5 = i6;
                        i2 = i5;
                        columnIndexOrThrow15 = i7;
                        columnIndexOrThrow3 = i4;
                        columnIndexOrThrow2 = i3;
                        columnIndexOrThrow = i;
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }
}
