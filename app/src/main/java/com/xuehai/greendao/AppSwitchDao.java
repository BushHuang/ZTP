package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.AppSwitch;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class AppSwitchDao extends AbstractDao<AppSwitch, Long> {
    public static final String TABLENAME = "app_switch";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property AppId = new Property(1, String.class, "appId", false, "app_id");
        public static final Property AppName = new Property(2, String.class, "appName", false, "app_name");
        public static final Property AppSwitchId = new Property(3, Integer.TYPE, "appSwitchId", false, "app_switch_id");
        public static final Property IconUrl = new Property(4, String.class, "iconUrl", false, "icon_url");
        public static final Property PackageName = new Property(5, String.class, "packageName", false, "package_name");
        public static final Property SwitchType = new Property(6, Integer.TYPE, "switchType", false, "switch_type");
    }

    public AppSwitchDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public AppSwitchDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"app_switch\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"app_id\" TEXT,\"app_name\" TEXT,\"app_switch_id\" INTEGER NOT NULL ,\"icon_url\" TEXT,\"package_name\" TEXT,\"switch_type\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"app_switch\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, AppSwitch appSwitch) {
        sQLiteStatement.clearBindings();
        Long id = appSwitch.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String appId = appSwitch.getAppId();
        if (appId != null) {
            sQLiteStatement.bindString(2, appId);
        }
        String appName = appSwitch.getAppName();
        if (appName != null) {
            sQLiteStatement.bindString(3, appName);
        }
        sQLiteStatement.bindLong(4, appSwitch.getAppSwitchId());
        String iconUrl = appSwitch.getIconUrl();
        if (iconUrl != null) {
            sQLiteStatement.bindString(5, iconUrl);
        }
        String packageName = appSwitch.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(6, packageName);
        }
        sQLiteStatement.bindLong(7, appSwitch.getSwitchType());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, AppSwitch appSwitch) {
        databaseStatement.clearBindings();
        Long id = appSwitch.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String appId = appSwitch.getAppId();
        if (appId != null) {
            databaseStatement.bindString(2, appId);
        }
        String appName = appSwitch.getAppName();
        if (appName != null) {
            databaseStatement.bindString(3, appName);
        }
        databaseStatement.bindLong(4, appSwitch.getAppSwitchId());
        String iconUrl = appSwitch.getIconUrl();
        if (iconUrl != null) {
            databaseStatement.bindString(5, iconUrl);
        }
        String packageName = appSwitch.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(6, packageName);
        }
        databaseStatement.bindLong(7, appSwitch.getSwitchType());
    }

    @Override
    public Long getKey(AppSwitch appSwitch) {
        if (appSwitch != null) {
            return appSwitch.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(AppSwitch appSwitch) {
        return appSwitch.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public AppSwitch readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = cursor.getInt(i + 3);
        int i6 = i + 4;
        String string3 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = i + 5;
        return new AppSwitch(lValueOf, string, string2, i5, string3, cursor.isNull(i7) ? null : cursor.getString(i7), cursor.getInt(i + 6));
    }

    @Override
    public void readEntity(Cursor cursor, AppSwitch appSwitch, int i) {
        int i2 = i + 0;
        appSwitch.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        appSwitch.setAppId(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        appSwitch.setAppName(cursor.isNull(i4) ? null : cursor.getString(i4));
        appSwitch.setAppSwitchId(cursor.getInt(i + 3));
        int i5 = i + 4;
        appSwitch.setIconUrl(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 5;
        appSwitch.setPackageName(cursor.isNull(i6) ? null : cursor.getString(i6));
        appSwitch.setSwitchType(cursor.getInt(i + 6));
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
    protected final Long updateKeyAfterInsert(AppSwitch appSwitch, long j) {
        appSwitch.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
