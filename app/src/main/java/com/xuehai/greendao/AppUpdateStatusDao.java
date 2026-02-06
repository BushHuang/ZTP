package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.AppUpdateStatus;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class AppUpdateStatusDao extends AbstractDao<AppUpdateStatus, Long> {
    public static final String TABLENAME = "app_update_status";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property TaskId = new Property(1, String.class, "taskId", false, "task_id");
        public static final Property AppId = new Property(2, String.class, "appId", false, "app_id");
        public static final Property PackageName = new Property(3, String.class, "packageName", false, "package_name");
        public static final Property VersionCode = new Property(4, Long.TYPE, "versionCode", false, "version_code");
        public static final Property Result = new Property(5, Integer.TYPE, "result", false, "result");
        public static final Property UploadStatus = new Property(6, Integer.TYPE, "uploadStatus", false, "upload_status");
    }

    public AppUpdateStatusDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public AppUpdateStatusDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"app_update_status\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"task_id\" TEXT UNIQUE ,\"app_id\" TEXT,\"package_name\" TEXT,\"version_code\" INTEGER NOT NULL ,\"result\" INTEGER NOT NULL ,\"upload_status\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"app_update_status\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, AppUpdateStatus appUpdateStatus) {
        sQLiteStatement.clearBindings();
        Long id = appUpdateStatus.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String taskId = appUpdateStatus.getTaskId();
        if (taskId != null) {
            sQLiteStatement.bindString(2, taskId);
        }
        String appId = appUpdateStatus.getAppId();
        if (appId != null) {
            sQLiteStatement.bindString(3, appId);
        }
        String packageName = appUpdateStatus.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(4, packageName);
        }
        sQLiteStatement.bindLong(5, appUpdateStatus.getVersionCode());
        sQLiteStatement.bindLong(6, appUpdateStatus.getResult());
        sQLiteStatement.bindLong(7, appUpdateStatus.getUploadStatus());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, AppUpdateStatus appUpdateStatus) {
        databaseStatement.clearBindings();
        Long id = appUpdateStatus.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String taskId = appUpdateStatus.getTaskId();
        if (taskId != null) {
            databaseStatement.bindString(2, taskId);
        }
        String appId = appUpdateStatus.getAppId();
        if (appId != null) {
            databaseStatement.bindString(3, appId);
        }
        String packageName = appUpdateStatus.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(4, packageName);
        }
        databaseStatement.bindLong(5, appUpdateStatus.getVersionCode());
        databaseStatement.bindLong(6, appUpdateStatus.getResult());
        databaseStatement.bindLong(7, appUpdateStatus.getUploadStatus());
    }

    @Override
    public Long getKey(AppUpdateStatus appUpdateStatus) {
        if (appUpdateStatus != null) {
            return appUpdateStatus.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(AppUpdateStatus appUpdateStatus) {
        return appUpdateStatus.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public AppUpdateStatus readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        return new AppUpdateStatus(lValueOf, string, string2, cursor.isNull(i5) ? null : cursor.getString(i5), cursor.getLong(i + 4), cursor.getInt(i + 5), cursor.getInt(i + 6));
    }

    @Override
    public void readEntity(Cursor cursor, AppUpdateStatus appUpdateStatus, int i) {
        int i2 = i + 0;
        appUpdateStatus.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        appUpdateStatus.setTaskId(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        appUpdateStatus.setAppId(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        appUpdateStatus.setPackageName(cursor.isNull(i5) ? null : cursor.getString(i5));
        appUpdateStatus.setVersionCode(cursor.getLong(i + 4));
        appUpdateStatus.setResult(cursor.getInt(i + 5));
        appUpdateStatus.setUploadStatus(cursor.getInt(i + 6));
    }

    @Override
    public Long readKey(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    @Override
    protected final Long updateKeyAfterInsert(AppUpdateStatus appUpdateStatus, long j) {
        appUpdateStatus.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
