package com.xuehai.greendao;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.PersonalAppData;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class PersonalAppDataDao extends AbstractDao<PersonalAppData, String> {
    public static final String TABLENAME = "personal_app_data";

    public static class Properties {
        public static final Property PackageName = new Property(0, String.class, "packageName", true, "PACKAGE_NAME");
        public static final Property UpdateTime = new Property(1, Long.TYPE, "updateTime", false, "UPDATE_TIME");
    }

    public PersonalAppDataDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public PersonalAppDataDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) throws SQLException {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"personal_app_data\" (\"PACKAGE_NAME\" TEXT PRIMARY KEY NOT NULL ,\"UPDATE_TIME\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) throws SQLException {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"personal_app_data\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, PersonalAppData personalAppData) {
        sQLiteStatement.clearBindings();
        String packageName = personalAppData.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(1, packageName);
        }
        sQLiteStatement.bindLong(2, personalAppData.getUpdateTime());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, PersonalAppData personalAppData) {
        databaseStatement.clearBindings();
        String packageName = personalAppData.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(1, packageName);
        }
        databaseStatement.bindLong(2, personalAppData.getUpdateTime());
    }

    @Override
    public String getKey(PersonalAppData personalAppData) {
        if (personalAppData != null) {
            return personalAppData.getPackageName();
        }
        return null;
    }

    @Override
    public boolean hasKey(PersonalAppData personalAppData) {
        return personalAppData.getPackageName() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public PersonalAppData readEntity(Cursor cursor, int i) {
        PersonalAppData personalAppData = new PersonalAppData();
        readEntity(cursor, personalAppData, i);
        return personalAppData;
    }

    @Override
    public void readEntity(Cursor cursor, PersonalAppData personalAppData, int i) {
        int i2 = i + 0;
        personalAppData.setPackageName(cursor.isNull(i2) ? null : cursor.getString(i2));
        personalAppData.setUpdateTime(cursor.getLong(i + 1));
    }

    @Override
    public String readKey(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return cursor.getString(i2);
    }

    @Override
    protected final String updateKeyAfterInsert(PersonalAppData personalAppData, long j) {
        return personalAppData.getPackageName();
    }
}
