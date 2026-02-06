package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.FirewallConfig;
import com.xuehai.launcher.data.convert.IntegerListConvert;
import com.xuehai.launcher.data.convert.TimePeriodListConvert;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class FirewallConfigDao extends AbstractDao<FirewallConfig, Long> {
    public static final String TABLENAME = "firewall_config";
    private final IntegerListConvert chooseDaysConverter;
    private final IntegerListConvert daysOfWeekConverter;
    private final TimePeriodListConvert periodsConverter;

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property FirewallId = new Property(1, String.class, "firewallId", false, "FIREWALL_ID");
        public static final Property PackageName = new Property(2, String.class, "packageName", false, "PACKAGE_NAME");
        public static final Property DaysOfWeek = new Property(3, String.class, "daysOfWeek", false, "DAYS_OF_WEEK");
        public static final Property ChooseDays = new Property(4, String.class, "chooseDays", false, "CHOOSE_DAYS");
        public static final Property RangeStart = new Property(5, Integer.TYPE, "rangeStart", false, "RANGE_START");
        public static final Property RangeEnd = new Property(6, Integer.TYPE, "rangeEnd", false, "RANGE_END");
        public static final Property Status = new Property(7, Integer.TYPE, "status", false, "STATUS");
        public static final Property Deleted = new Property(8, Integer.TYPE, "deleted", false, "DELETED");
        public static final Property Periods = new Property(9, String.class, "periods", false, "periods");
    }

    public FirewallConfigDao(DaoConfig daoConfig) {
        super(daoConfig);
        this.daysOfWeekConverter = new IntegerListConvert();
        this.chooseDaysConverter = new IntegerListConvert();
        this.periodsConverter = new TimePeriodListConvert();
    }

    public FirewallConfigDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
        this.daysOfWeekConverter = new IntegerListConvert();
        this.chooseDaysConverter = new IntegerListConvert();
        this.periodsConverter = new TimePeriodListConvert();
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"firewall_config\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"FIREWALL_ID\" TEXT,\"PACKAGE_NAME\" TEXT,\"DAYS_OF_WEEK\" TEXT,\"CHOOSE_DAYS\" TEXT,\"RANGE_START\" INTEGER NOT NULL ,\"RANGE_END\" INTEGER NOT NULL ,\"STATUS\" INTEGER NOT NULL ,\"DELETED\" INTEGER NOT NULL ,\"periods\" TEXT);");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"firewall_config\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, FirewallConfig firewallConfig) {
        sQLiteStatement.clearBindings();
        Long id = firewallConfig.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String firewallId = firewallConfig.getFirewallId();
        if (firewallId != null) {
            sQLiteStatement.bindString(2, firewallId);
        }
        String packageName = firewallConfig.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(3, packageName);
        }
        List<Integer> daysOfWeek = firewallConfig.getDaysOfWeek();
        if (daysOfWeek != null) {
            sQLiteStatement.bindString(4, this.daysOfWeekConverter.convertToDatabaseValue(daysOfWeek));
        }
        List<Integer> chooseDays = firewallConfig.getChooseDays();
        if (chooseDays != null) {
            sQLiteStatement.bindString(5, this.chooseDaysConverter.convertToDatabaseValue(chooseDays));
        }
        sQLiteStatement.bindLong(6, firewallConfig.getRangeStart());
        sQLiteStatement.bindLong(7, firewallConfig.getRangeEnd());
        sQLiteStatement.bindLong(8, firewallConfig.getStatus());
        sQLiteStatement.bindLong(9, firewallConfig.getDeleted());
        List<FirewallConfig.TimePeriod> periods = firewallConfig.getPeriods();
        if (periods != null) {
            sQLiteStatement.bindString(10, this.periodsConverter.convertToDatabaseValue(periods));
        }
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, FirewallConfig firewallConfig) {
        databaseStatement.clearBindings();
        Long id = firewallConfig.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String firewallId = firewallConfig.getFirewallId();
        if (firewallId != null) {
            databaseStatement.bindString(2, firewallId);
        }
        String packageName = firewallConfig.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(3, packageName);
        }
        List<Integer> daysOfWeek = firewallConfig.getDaysOfWeek();
        if (daysOfWeek != null) {
            databaseStatement.bindString(4, this.daysOfWeekConverter.convertToDatabaseValue(daysOfWeek));
        }
        List<Integer> chooseDays = firewallConfig.getChooseDays();
        if (chooseDays != null) {
            databaseStatement.bindString(5, this.chooseDaysConverter.convertToDatabaseValue(chooseDays));
        }
        databaseStatement.bindLong(6, firewallConfig.getRangeStart());
        databaseStatement.bindLong(7, firewallConfig.getRangeEnd());
        databaseStatement.bindLong(8, firewallConfig.getStatus());
        databaseStatement.bindLong(9, firewallConfig.getDeleted());
        List<FirewallConfig.TimePeriod> periods = firewallConfig.getPeriods();
        if (periods != null) {
            databaseStatement.bindString(10, this.periodsConverter.convertToDatabaseValue(periods));
        }
    }

    @Override
    public Long getKey(FirewallConfig firewallConfig) {
        if (firewallConfig != null) {
            return firewallConfig.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(FirewallConfig firewallConfig) {
        return firewallConfig.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public FirewallConfig readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        List<Integer> listConvertToEntityProperty = cursor.isNull(i5) ? null : this.daysOfWeekConverter.convertToEntityProperty(cursor.getString(i5));
        int i6 = i + 4;
        List<Integer> listConvertToEntityProperty2 = cursor.isNull(i6) ? null : this.chooseDaysConverter.convertToEntityProperty(cursor.getString(i6));
        int i7 = cursor.getInt(i + 5);
        int i8 = cursor.getInt(i + 6);
        int i9 = cursor.getInt(i + 7);
        int i10 = cursor.getInt(i + 8);
        int i11 = i + 9;
        return new FirewallConfig(lValueOf, string, string2, listConvertToEntityProperty, listConvertToEntityProperty2, i7, i8, i9, i10, cursor.isNull(i11) ? null : this.periodsConverter.convertToEntityProperty(cursor.getString(i11)));
    }

    @Override
    public void readEntity(Cursor cursor, FirewallConfig firewallConfig, int i) {
        int i2 = i + 0;
        firewallConfig.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        firewallConfig.setFirewallId(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        firewallConfig.setPackageName(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        firewallConfig.setDaysOfWeek(cursor.isNull(i5) ? null : this.daysOfWeekConverter.convertToEntityProperty(cursor.getString(i5)));
        int i6 = i + 4;
        firewallConfig.setChooseDays(cursor.isNull(i6) ? null : this.chooseDaysConverter.convertToEntityProperty(cursor.getString(i6)));
        firewallConfig.setRangeStart(cursor.getInt(i + 5));
        firewallConfig.setRangeEnd(cursor.getInt(i + 6));
        firewallConfig.setStatus(cursor.getInt(i + 7));
        firewallConfig.setDeleted(cursor.getInt(i + 8));
        int i7 = i + 9;
        firewallConfig.setPeriods(cursor.isNull(i7) ? null : this.periodsConverter.convertToEntityProperty(cursor.getString(i7)));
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
    protected final Long updateKeyAfterInsert(FirewallConfig firewallConfig, long j) {
        firewallConfig.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
