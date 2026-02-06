package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.AppBlackRoster;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class AppBlackRosterDao extends AbstractDao<AppBlackRoster, Long> {
    public static final String TABLENAME = "app_black_roster";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property PackageName = new Property(1, String.class, "packageName", false, "package_name");
        public static final Property Version = new Property(2, Long.TYPE, "version", false, "version");
    }

    public AppBlackRosterDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public AppBlackRosterDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"app_black_roster\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"package_name\" TEXT UNIQUE ,\"version\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"app_black_roster\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, AppBlackRoster appBlackRoster) {
        sQLiteStatement.clearBindings();
        Long id = appBlackRoster.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String packageName = appBlackRoster.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(2, packageName);
        }
        sQLiteStatement.bindLong(3, appBlackRoster.getVersion());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, AppBlackRoster appBlackRoster) {
        databaseStatement.clearBindings();
        Long id = appBlackRoster.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String packageName = appBlackRoster.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(2, packageName);
        }
        databaseStatement.bindLong(3, appBlackRoster.getVersion());
    }

    @Override
    public Long getKey(AppBlackRoster appBlackRoster) {
        if (appBlackRoster != null) {
            return appBlackRoster.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(AppBlackRoster appBlackRoster) {
        return appBlackRoster.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public AppBlackRoster readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        int i3 = i + 1;
        return new AppBlackRoster(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.getLong(i + 2));
    }

    @Override
    public void readEntity(Cursor cursor, AppBlackRoster appBlackRoster, int i) {
        int i2 = i + 0;
        appBlackRoster.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        appBlackRoster.setPackageName(cursor.isNull(i3) ? null : cursor.getString(i3));
        appBlackRoster.setVersion(cursor.getLong(i + 2));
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
    protected final Long updateKeyAfterInsert(AppBlackRoster appBlackRoster, long j) {
        appBlackRoster.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
