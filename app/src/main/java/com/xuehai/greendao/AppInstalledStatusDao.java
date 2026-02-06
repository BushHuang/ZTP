package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class AppInstalledStatusDao extends AbstractDao<AppInstalledStatus, Long> {
    public static final String TABLENAME = "app_installed_status";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property AppName = new Property(1, String.class, "appName", false, "app_name");
        public static final Property PackageName = new Property(2, String.class, "packageName", false, "package_name");
        public static final Property OldVersionCode = new Property(3, Long.TYPE, "oldVersionCode", false, "old_version_code");
        public static final Property VersionCode = new Property(4, Long.TYPE, "versionCode", false, "version_code");
        public static final Property Type = new Property(5, Integer.TYPE, "type", false, "type");
        public static final Property UploadStatus = new Property(6, Integer.TYPE, "uploadStatus", false, "upload_status");
        public static final Property IsSystem = new Property(7, Boolean.TYPE, "isSystem", false, "is_system");
        public static final Property ChangeAt = new Property(8, Long.TYPE, "changeAt", false, "create_at");
        public static final Property InstallTime = new Property(9, Long.TYPE, "installTime", false, "install_time");
    }

    public AppInstalledStatusDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public AppInstalledStatusDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"app_installed_status\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"app_name\" TEXT,\"package_name\" TEXT,\"old_version_code\" INTEGER NOT NULL ,\"version_code\" INTEGER NOT NULL ,\"type\" INTEGER NOT NULL ,\"upload_status\" INTEGER NOT NULL ,\"is_system\" INTEGER NOT NULL ,\"create_at\" INTEGER NOT NULL ,\"install_time\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"app_installed_status\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, AppInstalledStatus appInstalledStatus) {
        sQLiteStatement.clearBindings();
        Long id = appInstalledStatus.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String appName = appInstalledStatus.getAppName();
        if (appName != null) {
            sQLiteStatement.bindString(2, appName);
        }
        String packageName = appInstalledStatus.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(3, packageName);
        }
        sQLiteStatement.bindLong(4, appInstalledStatus.getOldVersionCode());
        sQLiteStatement.bindLong(5, appInstalledStatus.getVersionCode());
        sQLiteStatement.bindLong(6, appInstalledStatus.getType());
        sQLiteStatement.bindLong(7, appInstalledStatus.getUploadStatus());
        sQLiteStatement.bindLong(8, appInstalledStatus.getIsSystem() ? 1L : 0L);
        sQLiteStatement.bindLong(9, appInstalledStatus.getChangeAt());
        sQLiteStatement.bindLong(10, appInstalledStatus.getInstallTime());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, AppInstalledStatus appInstalledStatus) {
        databaseStatement.clearBindings();
        Long id = appInstalledStatus.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String appName = appInstalledStatus.getAppName();
        if (appName != null) {
            databaseStatement.bindString(2, appName);
        }
        String packageName = appInstalledStatus.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(3, packageName);
        }
        databaseStatement.bindLong(4, appInstalledStatus.getOldVersionCode());
        databaseStatement.bindLong(5, appInstalledStatus.getVersionCode());
        databaseStatement.bindLong(6, appInstalledStatus.getType());
        databaseStatement.bindLong(7, appInstalledStatus.getUploadStatus());
        databaseStatement.bindLong(8, appInstalledStatus.getIsSystem() ? 1L : 0L);
        databaseStatement.bindLong(9, appInstalledStatus.getChangeAt());
        databaseStatement.bindLong(10, appInstalledStatus.getInstallTime());
    }

    @Override
    public Long getKey(AppInstalledStatus appInstalledStatus) {
        if (appInstalledStatus != null) {
            return appInstalledStatus.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(AppInstalledStatus appInstalledStatus) {
        return appInstalledStatus.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public AppInstalledStatus readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        int i3 = i + 1;
        int i4 = i + 2;
        return new AppInstalledStatus(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.isNull(i4) ? null : cursor.getString(i4), cursor.getLong(i + 3), cursor.getLong(i + 4), cursor.getInt(i + 5), cursor.getInt(i + 6), cursor.getShort(i + 7) != 0, cursor.getLong(i + 8), cursor.getLong(i + 9));
    }

    @Override
    public void readEntity(Cursor cursor, AppInstalledStatus appInstalledStatus, int i) {
        int i2 = i + 0;
        appInstalledStatus.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        appInstalledStatus.setAppName(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        appInstalledStatus.setPackageName(cursor.isNull(i4) ? null : cursor.getString(i4));
        appInstalledStatus.setOldVersionCode(cursor.getLong(i + 3));
        appInstalledStatus.setVersionCode(cursor.getLong(i + 4));
        appInstalledStatus.setType(cursor.getInt(i + 5));
        appInstalledStatus.setUploadStatus(cursor.getInt(i + 6));
        appInstalledStatus.setIsSystem(cursor.getShort(i + 7) != 0);
        appInstalledStatus.setChangeAt(cursor.getLong(i + 8));
        appInstalledStatus.setInstallTime(cursor.getLong(i + 9));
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
    protected final Long updateKeyAfterInsert(AppInstalledStatus appInstalledStatus, long j) {
        appInstalledStatus.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
