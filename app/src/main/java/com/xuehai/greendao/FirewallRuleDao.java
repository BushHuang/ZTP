package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.FirewallRule;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class FirewallRuleDao extends AbstractDao<FirewallRule, Long> {
    public static final String TABLENAME = "firewall_rule";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property Name = new Property(1, String.class, "name", false, "NAME");
        public static final Property Url = new Property(2, String.class, "url", false, "URL");
        public static final Property UpdateAt = new Property(3, Long.TYPE, "updateAt", false, "UPDATE_AT");
        public static final Property Status = new Property(4, Integer.TYPE, "status", false, "status");
    }

    public FirewallRuleDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public FirewallRuleDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"firewall_rule\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"NAME\" TEXT,\"URL\" TEXT,\"UPDATE_AT\" INTEGER NOT NULL ,\"status\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"firewall_rule\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, FirewallRule firewallRule) {
        sQLiteStatement.clearBindings();
        Long id = firewallRule.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String name = firewallRule.getName();
        if (name != null) {
            sQLiteStatement.bindString(2, name);
        }
        String url = firewallRule.getUrl();
        if (url != null) {
            sQLiteStatement.bindString(3, url);
        }
        sQLiteStatement.bindLong(4, firewallRule.getUpdateAt());
        sQLiteStatement.bindLong(5, firewallRule.getStatus());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, FirewallRule firewallRule) {
        databaseStatement.clearBindings();
        Long id = firewallRule.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String name = firewallRule.getName();
        if (name != null) {
            databaseStatement.bindString(2, name);
        }
        String url = firewallRule.getUrl();
        if (url != null) {
            databaseStatement.bindString(3, url);
        }
        databaseStatement.bindLong(4, firewallRule.getUpdateAt());
        databaseStatement.bindLong(5, firewallRule.getStatus());
    }

    @Override
    public Long getKey(FirewallRule firewallRule) {
        if (firewallRule != null) {
            return firewallRule.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(FirewallRule firewallRule) {
        return firewallRule.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public FirewallRule readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        return new FirewallRule(lValueOf, string, cursor.isNull(i4) ? null : cursor.getString(i4), cursor.getLong(i + 3), cursor.getInt(i + 4));
    }

    @Override
    public void readEntity(Cursor cursor, FirewallRule firewallRule, int i) {
        int i2 = i + 0;
        firewallRule.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        firewallRule.setName(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        firewallRule.setUrl(cursor.isNull(i4) ? null : cursor.getString(i4));
        firewallRule.setUpdateAt(cursor.getLong(i + 3));
        firewallRule.setStatus(cursor.getInt(i + 4));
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
    protected final Long updateKeyAfterInsert(FirewallRule firewallRule, long j) {
        firewallRule.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
