package com.xuehai.greendao;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import org.greenrobot.greendao.AbstractDaoMaster;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseOpenHelper;
import org.greenrobot.greendao.database.StandardDatabase;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

public class DaoMaster extends AbstractDaoMaster {
    public static final int SCHEMA_VERSION = 96;

    public static class DevOpenHelper extends OpenHelper {
        public DevOpenHelper(Context context, String str) {
            super(context, str);
        }

        public DevOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory);
        }

        @Override
        public void onUpgrade(Database database, int i, int i2) throws SQLException {
            Log.i("greenDAO", "Upgrading schema from version " + i + " to " + i2 + " by dropping all tables");
            DaoMaster.dropAllTables(database, true);
            onCreate(database);
        }
    }

    public static abstract class OpenHelper extends DatabaseOpenHelper {
        public OpenHelper(Context context, String str) {
            super(context, str, 96);
        }

        public OpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory, 96);
        }

        @Override
        public void onCreate(Database database) throws SQLException {
            Log.i("greenDAO", "Creating tables for schema version 96");
            DaoMaster.createAllTables(database, false);
        }
    }

    public DaoMaster(SQLiteDatabase sQLiteDatabase) {
        this(new StandardDatabase(sQLiteDatabase));
    }

    public DaoMaster(Database database) {
        super(database, 96);
        registerDaoClass(AppBlackRosterDao.class);
        registerDaoClass(AppConfigDao.class);
        registerDaoClass(AppInfoDao.class);
        registerDaoClass(AppInstalledStatusDao.class);
        registerDaoClass(AppNotificationDao.class);
        registerDaoClass(AppSwitchDao.class);
        registerDaoClass(AppUpdateStatusDao.class);
        registerDaoClass(AppUpdateTaskDao.class);
        registerDaoClass(AutoLogTaskDataDao.class);
        registerDaoClass(ClassEntityDao.class);
        registerDaoClass(FirewallConfigDao.class);
        registerDaoClass(FirewallRosterDao.class);
        registerDaoClass(FirewallRuleDao.class);
        registerDaoClass(MemberEntityDao.class);
        registerDaoClass(MessageEntityDao.class);
        registerDaoClass(ModulePermissionDao.class);
        registerDaoClass(PersonalAppDataDao.class);
        registerDaoClass(UserEntityDao.class);
    }

    public static void createAllTables(Database database, boolean z) throws SQLException {
        AppBlackRosterDao.createTable(database, z);
        AppConfigDao.createTable(database, z);
        AppInfoDao.createTable(database, z);
        AppInstalledStatusDao.createTable(database, z);
        AppNotificationDao.createTable(database, z);
        AppSwitchDao.createTable(database, z);
        AppUpdateStatusDao.createTable(database, z);
        AppUpdateTaskDao.createTable(database, z);
        AutoLogTaskDataDao.createTable(database, z);
        ClassEntityDao.createTable(database, z);
        FirewallConfigDao.createTable(database, z);
        FirewallRosterDao.createTable(database, z);
        FirewallRuleDao.createTable(database, z);
        MemberEntityDao.createTable(database, z);
        MessageEntityDao.createTable(database, z);
        ModulePermissionDao.createTable(database, z);
        PersonalAppDataDao.createTable(database, z);
        UserEntityDao.createTable(database, z);
    }

    public static void dropAllTables(Database database, boolean z) throws SQLException {
        AppBlackRosterDao.dropTable(database, z);
        AppConfigDao.dropTable(database, z);
        AppInfoDao.dropTable(database, z);
        AppInstalledStatusDao.dropTable(database, z);
        AppNotificationDao.dropTable(database, z);
        AppSwitchDao.dropTable(database, z);
        AppUpdateStatusDao.dropTable(database, z);
        AppUpdateTaskDao.dropTable(database, z);
        AutoLogTaskDataDao.dropTable(database, z);
        ClassEntityDao.dropTable(database, z);
        FirewallConfigDao.dropTable(database, z);
        FirewallRosterDao.dropTable(database, z);
        FirewallRuleDao.dropTable(database, z);
        MemberEntityDao.dropTable(database, z);
        MessageEntityDao.dropTable(database, z);
        ModulePermissionDao.dropTable(database, z);
        PersonalAppDataDao.dropTable(database, z);
        UserEntityDao.dropTable(database, z);
    }

    public static DaoSession newDevSession(Context context, String str) {
        return new DaoMaster(new DevOpenHelper(context, str).getWritableDb()).newSession();
    }

    @Override
    public DaoSession newSession() {
        return new DaoSession(this.db, IdentityScopeType.Session, this.daoConfigMap);
    }

    @Override
    public DaoSession newSession(IdentityScopeType identityScopeType) {
        return new DaoSession(this.db, identityScopeType, this.daoConfigMap);
    }
}
