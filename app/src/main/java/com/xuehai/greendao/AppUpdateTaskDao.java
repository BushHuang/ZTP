package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class AppUpdateTaskDao extends AbstractDao<AppUpdateTask, Long> {
    public static final String TABLENAME = "app_update_task";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property AppId = new Property(1, String.class, "appId", false, "app_id");
        public static final Property TaskId = new Property(2, String.class, "taskId", false, "task_id");
        public static final Property PackageName = new Property(3, String.class, "packageName", false, "package_name");
        public static final Property AppName = new Property(4, String.class, "appName", false, "app_name");
        public static final Property VersionName = new Property(5, String.class, "versionName", false, "version_name");
        public static final Property VersionCode = new Property(6, Integer.TYPE, "versionCode", false, "version_code");
        public static final Property DownloadUrl = new Property(7, String.class, "downloadUrl", false, "download_url");
        public static final Property Md5 = new Property(8, String.class, "md5", false, "md5");
        public static final Property NeedUpdate = new Property(9, Boolean.TYPE, "needUpdate", false, "need_update");
        public static final Property SavePath = new Property(10, String.class, "savePath", false, "save_path");
        public static final Property FinishTime = new Property(11, Long.TYPE, "finishTime", false, "finish_time");
        public static final Property Times = new Property(12, Integer.TYPE, "times", false, "times");
        public static final Property OldVersionCode = new Property(13, Integer.TYPE, "oldVersionCode", false, "old_version_code");
        public static final Property ProgramType = new Property(14, Integer.TYPE, "programType", false, "program_type");
        public static final Property Type = new Property(15, Integer.TYPE, "type", false, "type");
        public static final Property UpdateType = new Property(16, Integer.TYPE, "updateType", false, "update_type");
        public static final Property UpdateLevel = new Property(17, Integer.TYPE, "updateLevel", false, "update_level");
        public static final Property Status = new Property(18, Integer.TYPE, "status", false, "status");
        public static final Property MarkFirstDownLoad = new Property(19, Boolean.TYPE, "markFirstDownLoad", false, "MARK_FIRST_DOWN_LOAD");
    }

    public AppUpdateTaskDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public AppUpdateTaskDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"app_update_task\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"app_id\" TEXT,\"task_id\" TEXT,\"package_name\" TEXT UNIQUE ,\"app_name\" TEXT,\"version_name\" TEXT,\"version_code\" INTEGER NOT NULL ,\"download_url\" TEXT,\"md5\" TEXT,\"need_update\" INTEGER NOT NULL ,\"save_path\" TEXT,\"finish_time\" INTEGER NOT NULL ,\"times\" INTEGER NOT NULL ,\"old_version_code\" INTEGER NOT NULL ,\"program_type\" INTEGER NOT NULL ,\"type\" INTEGER NOT NULL ,\"update_type\" INTEGER NOT NULL ,\"update_level\" INTEGER NOT NULL ,\"status\" INTEGER NOT NULL ,\"MARK_FIRST_DOWN_LOAD\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"app_update_task\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, AppUpdateTask appUpdateTask) {
        sQLiteStatement.clearBindings();
        Long id = appUpdateTask.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String appId = appUpdateTask.getAppId();
        if (appId != null) {
            sQLiteStatement.bindString(2, appId);
        }
        String taskId = appUpdateTask.getTaskId();
        if (taskId != null) {
            sQLiteStatement.bindString(3, taskId);
        }
        String packageName = appUpdateTask.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(4, packageName);
        }
        String appName = appUpdateTask.getAppName();
        if (appName != null) {
            sQLiteStatement.bindString(5, appName);
        }
        String versionName = appUpdateTask.getVersionName();
        if (versionName != null) {
            sQLiteStatement.bindString(6, versionName);
        }
        sQLiteStatement.bindLong(7, appUpdateTask.getVersionCode());
        String downloadUrl = appUpdateTask.getDownloadUrl();
        if (downloadUrl != null) {
            sQLiteStatement.bindString(8, downloadUrl);
        }
        String md5 = appUpdateTask.getMd5();
        if (md5 != null) {
            sQLiteStatement.bindString(9, md5);
        }
        sQLiteStatement.bindLong(10, appUpdateTask.getNeedUpdate() ? 1L : 0L);
        String savePath = appUpdateTask.getSavePath();
        if (savePath != null) {
            sQLiteStatement.bindString(11, savePath);
        }
        sQLiteStatement.bindLong(12, appUpdateTask.getFinishTime());
        sQLiteStatement.bindLong(13, appUpdateTask.getTimes());
        sQLiteStatement.bindLong(14, appUpdateTask.getOldVersionCode());
        sQLiteStatement.bindLong(15, appUpdateTask.getProgramType());
        sQLiteStatement.bindLong(16, appUpdateTask.getType());
        sQLiteStatement.bindLong(17, appUpdateTask.getUpdateType());
        sQLiteStatement.bindLong(18, appUpdateTask.getUpdateLevel());
        sQLiteStatement.bindLong(19, appUpdateTask.getStatus());
        sQLiteStatement.bindLong(20, appUpdateTask.getMarkFirstDownLoad() ? 1L : 0L);
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, AppUpdateTask appUpdateTask) {
        databaseStatement.clearBindings();
        Long id = appUpdateTask.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String appId = appUpdateTask.getAppId();
        if (appId != null) {
            databaseStatement.bindString(2, appId);
        }
        String taskId = appUpdateTask.getTaskId();
        if (taskId != null) {
            databaseStatement.bindString(3, taskId);
        }
        String packageName = appUpdateTask.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(4, packageName);
        }
        String appName = appUpdateTask.getAppName();
        if (appName != null) {
            databaseStatement.bindString(5, appName);
        }
        String versionName = appUpdateTask.getVersionName();
        if (versionName != null) {
            databaseStatement.bindString(6, versionName);
        }
        databaseStatement.bindLong(7, appUpdateTask.getVersionCode());
        String downloadUrl = appUpdateTask.getDownloadUrl();
        if (downloadUrl != null) {
            databaseStatement.bindString(8, downloadUrl);
        }
        String md5 = appUpdateTask.getMd5();
        if (md5 != null) {
            databaseStatement.bindString(9, md5);
        }
        databaseStatement.bindLong(10, appUpdateTask.getNeedUpdate() ? 1L : 0L);
        String savePath = appUpdateTask.getSavePath();
        if (savePath != null) {
            databaseStatement.bindString(11, savePath);
        }
        databaseStatement.bindLong(12, appUpdateTask.getFinishTime());
        databaseStatement.bindLong(13, appUpdateTask.getTimes());
        databaseStatement.bindLong(14, appUpdateTask.getOldVersionCode());
        databaseStatement.bindLong(15, appUpdateTask.getProgramType());
        databaseStatement.bindLong(16, appUpdateTask.getType());
        databaseStatement.bindLong(17, appUpdateTask.getUpdateType());
        databaseStatement.bindLong(18, appUpdateTask.getUpdateLevel());
        databaseStatement.bindLong(19, appUpdateTask.getStatus());
        databaseStatement.bindLong(20, appUpdateTask.getMarkFirstDownLoad() ? 1L : 0L);
    }

    @Override
    public Long getKey(AppUpdateTask appUpdateTask) {
        if (appUpdateTask != null) {
            return appUpdateTask.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(AppUpdateTask appUpdateTask) {
        return appUpdateTask.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public AppUpdateTask readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        int i3 = i + 1;
        int i4 = i + 2;
        int i5 = i + 3;
        int i6 = i + 4;
        int i7 = i + 5;
        int i8 = i + 7;
        int i9 = i + 8;
        int i10 = i + 10;
        return new AppUpdateTask(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.isNull(i4) ? null : cursor.getString(i4), cursor.isNull(i5) ? null : cursor.getString(i5), cursor.isNull(i6) ? null : cursor.getString(i6), cursor.isNull(i7) ? null : cursor.getString(i7), cursor.getInt(i + 6), cursor.isNull(i8) ? null : cursor.getString(i8), cursor.isNull(i9) ? null : cursor.getString(i9), cursor.getShort(i + 9) != 0, cursor.isNull(i10) ? null : cursor.getString(i10), cursor.getLong(i + 11), cursor.getInt(i + 12), cursor.getInt(i + 13), cursor.getInt(i + 14), cursor.getInt(i + 15), cursor.getInt(i + 16), cursor.getInt(i + 17), cursor.getInt(i + 18), cursor.getShort(i + 19) != 0);
    }

    @Override
    public void readEntity(Cursor cursor, AppUpdateTask appUpdateTask, int i) {
        int i2 = i + 0;
        appUpdateTask.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        appUpdateTask.setAppId(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        appUpdateTask.setTaskId(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        appUpdateTask.setPackageName(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 4;
        appUpdateTask.setAppName(cursor.isNull(i6) ? null : cursor.getString(i6));
        int i7 = i + 5;
        appUpdateTask.setVersionName(cursor.isNull(i7) ? null : cursor.getString(i7));
        appUpdateTask.setVersionCode(cursor.getInt(i + 6));
        int i8 = i + 7;
        appUpdateTask.setDownloadUrl(cursor.isNull(i8) ? null : cursor.getString(i8));
        int i9 = i + 8;
        appUpdateTask.setMd5(cursor.isNull(i9) ? null : cursor.getString(i9));
        appUpdateTask.setNeedUpdate(cursor.getShort(i + 9) != 0);
        int i10 = i + 10;
        appUpdateTask.setSavePath(cursor.isNull(i10) ? null : cursor.getString(i10));
        appUpdateTask.setFinishTime(cursor.getLong(i + 11));
        appUpdateTask.setTimes(cursor.getInt(i + 12));
        appUpdateTask.setOldVersionCode(cursor.getInt(i + 13));
        appUpdateTask.setProgramType(cursor.getInt(i + 14));
        appUpdateTask.setType(cursor.getInt(i + 15));
        appUpdateTask.setUpdateType(cursor.getInt(i + 16));
        appUpdateTask.setUpdateLevel(cursor.getInt(i + 17));
        appUpdateTask.setStatus(cursor.getInt(i + 18));
        appUpdateTask.setMarkFirstDownLoad(cursor.getShort(i + 19) != 0);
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
    protected final Long updateKeyAfterInsert(AppUpdateTask appUpdateTask, long j) {
        appUpdateTask.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
