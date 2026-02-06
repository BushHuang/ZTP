package com.xuehai.greendao;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.convert.AutoLogAppDataConvert;
import com.xuehai.launcher.common.data.entity.AutoLogAppData;
import com.xuehai.launcher.common.data.entity.AutoLogTaskData;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class AutoLogTaskDataDao extends AbstractDao<AutoLogTaskData, Long> {
    public static final String TABLENAME = "auto_log_task_data";
    private final AutoLogAppDataConvert appsConverter;

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property TaskId = new Property(1, Long.TYPE, "taskId", false, "TASK_ID");
        public static final Property Apps = new Property(2, String.class, "apps", false, "APPS");
        public static final Property ActionStepState = new Property(3, Integer.TYPE, "actionStepState", false, "ACTION_STEP_STATE");
        public static final Property LogZipPath = new Property(4, String.class, "logZipPath", false, "LOG_ZIP_PATH");
        public static final Property LogUrl = new Property(5, String.class, "logUrl", false, "LOG_URL");
        public static final Property DirFilePath = new Property(6, String.class, "dirFilePath", false, "DIR_FILE_PATH");
    }

    public AutoLogTaskDataDao(DaoConfig daoConfig) {
        super(daoConfig);
        this.appsConverter = new AutoLogAppDataConvert();
    }

    public AutoLogTaskDataDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
        this.appsConverter = new AutoLogAppDataConvert();
    }

    public static void createTable(Database database, boolean z) throws SQLException {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"auto_log_task_data\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"TASK_ID\" INTEGER NOT NULL ,\"APPS\" TEXT,\"ACTION_STEP_STATE\" INTEGER NOT NULL ,\"LOG_ZIP_PATH\" TEXT,\"LOG_URL\" TEXT,\"DIR_FILE_PATH\" TEXT);");
        database.execSQL("CREATE UNIQUE INDEX " + str + "IDX_auto_log_task_data_TASK_ID ON \"auto_log_task_data\" (\"TASK_ID\" ASC);");
    }

    public static void dropTable(Database database, boolean z) throws SQLException {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"auto_log_task_data\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, AutoLogTaskData autoLogTaskData) {
        sQLiteStatement.clearBindings();
        Long id = autoLogTaskData.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, autoLogTaskData.getTaskId());
        List<AutoLogAppData> apps = autoLogTaskData.getApps();
        if (apps != null) {
            sQLiteStatement.bindString(3, this.appsConverter.convertToDatabaseValue((List<? extends AutoLogAppData>) apps));
        }
        sQLiteStatement.bindLong(4, autoLogTaskData.getActionStepState());
        String logZipPath = autoLogTaskData.getLogZipPath();
        if (logZipPath != null) {
            sQLiteStatement.bindString(5, logZipPath);
        }
        String logUrl = autoLogTaskData.getLogUrl();
        if (logUrl != null) {
            sQLiteStatement.bindString(6, logUrl);
        }
        String dirFilePath = autoLogTaskData.getDirFilePath();
        if (dirFilePath != null) {
            sQLiteStatement.bindString(7, dirFilePath);
        }
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, AutoLogTaskData autoLogTaskData) {
        databaseStatement.clearBindings();
        Long id = autoLogTaskData.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        databaseStatement.bindLong(2, autoLogTaskData.getTaskId());
        List<AutoLogAppData> apps = autoLogTaskData.getApps();
        if (apps != null) {
            databaseStatement.bindString(3, this.appsConverter.convertToDatabaseValue((List<? extends AutoLogAppData>) apps));
        }
        databaseStatement.bindLong(4, autoLogTaskData.getActionStepState());
        String logZipPath = autoLogTaskData.getLogZipPath();
        if (logZipPath != null) {
            databaseStatement.bindString(5, logZipPath);
        }
        String logUrl = autoLogTaskData.getLogUrl();
        if (logUrl != null) {
            databaseStatement.bindString(6, logUrl);
        }
        String dirFilePath = autoLogTaskData.getDirFilePath();
        if (dirFilePath != null) {
            databaseStatement.bindString(7, dirFilePath);
        }
    }

    @Override
    public Long getKey(AutoLogTaskData autoLogTaskData) {
        if (autoLogTaskData != null) {
            return autoLogTaskData.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(AutoLogTaskData autoLogTaskData) {
        return autoLogTaskData.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public AutoLogTaskData readEntity(Cursor cursor, int i) {
        AutoLogTaskData autoLogTaskData = new AutoLogTaskData();
        readEntity(cursor, autoLogTaskData, i);
        return autoLogTaskData;
    }

    @Override
    public void readEntity(Cursor cursor, AutoLogTaskData autoLogTaskData, int i) {
        int i2 = i + 0;
        autoLogTaskData.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        autoLogTaskData.setTaskId(cursor.getLong(i + 1));
        int i3 = i + 2;
        autoLogTaskData.setApps(cursor.isNull(i3) ? null : this.appsConverter.convertToEntityProperty(cursor.getString(i3)));
        autoLogTaskData.setActionStepState(cursor.getInt(i + 3));
        int i4 = i + 4;
        autoLogTaskData.setLogZipPath(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 5;
        autoLogTaskData.setLogUrl(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 6;
        autoLogTaskData.setDirFilePath(cursor.isNull(i6) ? null : cursor.getString(i6));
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
    protected final Long updateKeyAfterInsert(AutoLogTaskData autoLogTaskData, long j) {
        autoLogTaskData.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
