package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.FirewallRoster;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class FirewallRosterDao extends AbstractDao<FirewallRoster, Long> {
    public static final String TABLENAME = "firewall_roster";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property AppId = new Property(1, String.class, "appId", false, "app_id");
        public static final Property Name = new Property(2, String.class, "name", false, "name");
        public static final Property PackageName = new Property(3, String.class, "packageName", false, "package_name");
        public static final Property Network = new Property(4, Integer.TYPE, "network", false, "network");
        public static final Property Status = new Property(5, Integer.TYPE, "status", false, "status");
        public static final Property Version = new Property(6, Long.TYPE, "version", false, "version");
        public static final Property Show = new Property(7, Boolean.TYPE, "show", false, "show");
        public static final Property ClassUrl = new Property(8, String.class, "classUrl", false, "classUrl");
        public static final Property FirewallType = new Property(9, Integer.TYPE, "firewallType", false, "FIREWALL_TYPE");
    }

    public FirewallRosterDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public FirewallRosterDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"firewall_roster\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"app_id\" TEXT,\"name\" TEXT,\"package_name\" TEXT,\"network\" INTEGER NOT NULL ,\"status\" INTEGER NOT NULL ,\"version\" INTEGER NOT NULL ,\"show\" INTEGER NOT NULL ,\"classUrl\" TEXT,\"FIREWALL_TYPE\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"firewall_roster\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, FirewallRoster firewallRoster) {
        sQLiteStatement.clearBindings();
        Long id = firewallRoster.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String appId = firewallRoster.getAppId();
        if (appId != null) {
            sQLiteStatement.bindString(2, appId);
        }
        String name = firewallRoster.getName();
        if (name != null) {
            sQLiteStatement.bindString(3, name);
        }
        String packageName = firewallRoster.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(4, packageName);
        }
        sQLiteStatement.bindLong(5, firewallRoster.getNetwork());
        sQLiteStatement.bindLong(6, firewallRoster.getStatus());
        sQLiteStatement.bindLong(7, firewallRoster.getVersion());
        sQLiteStatement.bindLong(8, firewallRoster.getShow() ? 1L : 0L);
        String classUrl = firewallRoster.getClassUrl();
        if (classUrl != null) {
            sQLiteStatement.bindString(9, classUrl);
        }
        sQLiteStatement.bindLong(10, firewallRoster.getFirewallType());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, FirewallRoster firewallRoster) {
        databaseStatement.clearBindings();
        Long id = firewallRoster.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String appId = firewallRoster.getAppId();
        if (appId != null) {
            databaseStatement.bindString(2, appId);
        }
        String name = firewallRoster.getName();
        if (name != null) {
            databaseStatement.bindString(3, name);
        }
        String packageName = firewallRoster.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(4, packageName);
        }
        databaseStatement.bindLong(5, firewallRoster.getNetwork());
        databaseStatement.bindLong(6, firewallRoster.getStatus());
        databaseStatement.bindLong(7, firewallRoster.getVersion());
        databaseStatement.bindLong(8, firewallRoster.getShow() ? 1L : 0L);
        String classUrl = firewallRoster.getClassUrl();
        if (classUrl != null) {
            databaseStatement.bindString(9, classUrl);
        }
        databaseStatement.bindLong(10, firewallRoster.getFirewallType());
    }

    @Override
    public Long getKey(FirewallRoster firewallRoster) {
        if (firewallRoster != null) {
            return firewallRoster.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(FirewallRoster firewallRoster) {
        return firewallRoster.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public FirewallRoster readEntity(Cursor cursor, int i) {
        FirewallRoster firewallRoster = new FirewallRoster();
        readEntity(cursor, firewallRoster, i);
        return firewallRoster;
    }

    @Override
    public void readEntity(Cursor cursor, FirewallRoster firewallRoster, int i) {
        int i2 = i + 0;
        firewallRoster.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        firewallRoster.setAppId(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        firewallRoster.setName(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        firewallRoster.setPackageName(cursor.isNull(i5) ? null : cursor.getString(i5));
        firewallRoster.setNetwork(cursor.getInt(i + 4));
        firewallRoster.setStatus(cursor.getInt(i + 5));
        firewallRoster.setVersion(cursor.getLong(i + 6));
        firewallRoster.setShow(cursor.getShort(i + 7) != 0);
        int i6 = i + 8;
        firewallRoster.setClassUrl(cursor.isNull(i6) ? null : cursor.getString(i6));
        firewallRoster.setFirewallType(cursor.getInt(i + 9));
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
    protected final Long updateKeyAfterInsert(FirewallRoster firewallRoster, long j) {
        firewallRoster.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
