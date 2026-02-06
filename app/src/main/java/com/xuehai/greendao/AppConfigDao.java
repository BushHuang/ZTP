package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.AppConfig;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class AppConfigDao extends AbstractDao<AppConfig, Long> {
    public static final String TABLENAME = "app_config";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property PackageName = new Property(1, String.class, "packageName", false, "package_name");
        public static final Property Permission = new Property(2, Integer.TYPE, "permission", false, "permission");
        public static final Property Version = new Property(3, Long.TYPE, "version", false, "version");
    }

    public AppConfigDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public AppConfigDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"app_config\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"package_name\" TEXT UNIQUE ,\"permission\" INTEGER NOT NULL ,\"version\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"app_config\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, AppConfig appConfig) {
        sQLiteStatement.clearBindings();
        Long id = appConfig.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String packageName = appConfig.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(2, packageName);
        }
        sQLiteStatement.bindLong(3, appConfig.getPermission());
        sQLiteStatement.bindLong(4, appConfig.getVersion());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, AppConfig appConfig) {
        databaseStatement.clearBindings();
        Long id = appConfig.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String packageName = appConfig.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(2, packageName);
        }
        databaseStatement.bindLong(3, appConfig.getPermission());
        databaseStatement.bindLong(4, appConfig.getVersion());
    }

    @Override
    public Long getKey(AppConfig appConfig) {
        if (appConfig != null) {
            return appConfig.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(AppConfig appConfig) {
        return appConfig.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public AppConfig readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        return new AppConfig(lValueOf, cursor.isNull(i3) ? null : cursor.getString(i3), cursor.getInt(i + 2), cursor.getLong(i + 3));
    }

    @Override
    public void readEntity(Cursor cursor, AppConfig appConfig, int i) {
        int i2 = i + 0;
        appConfig.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        appConfig.setPackageName(cursor.isNull(i3) ? null : cursor.getString(i3));
        appConfig.setPermission(cursor.getInt(i + 2));
        appConfig.setVersion(cursor.getLong(i + 3));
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
    protected final Long updateKeyAfterInsert(AppConfig appConfig, long j) {
        appConfig.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
