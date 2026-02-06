package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.ModulePermission;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class ModulePermissionDao extends AbstractDao<ModulePermission, Long> {
    public static final String TABLENAME = "module_permission";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property ModuleKey = new Property(1, String.class, "moduleKey", false, "module_key");
        public static final Property ModuleName = new Property(2, String.class, "moduleName", false, "module_name");
        public static final Property PackageName = new Property(3, String.class, "packageName", false, "package_name");
    }

    public ModulePermissionDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public ModulePermissionDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"module_permission\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"module_key\" TEXT,\"module_name\" TEXT,\"package_name\" TEXT);");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"module_permission\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, ModulePermission modulePermission) {
        sQLiteStatement.clearBindings();
        Long id = modulePermission.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String moduleKey = modulePermission.getModuleKey();
        if (moduleKey != null) {
            sQLiteStatement.bindString(2, moduleKey);
        }
        String moduleName = modulePermission.getModuleName();
        if (moduleName != null) {
            sQLiteStatement.bindString(3, moduleName);
        }
        String packageName = modulePermission.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(4, packageName);
        }
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, ModulePermission modulePermission) {
        databaseStatement.clearBindings();
        Long id = modulePermission.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String moduleKey = modulePermission.getModuleKey();
        if (moduleKey != null) {
            databaseStatement.bindString(2, moduleKey);
        }
        String moduleName = modulePermission.getModuleName();
        if (moduleName != null) {
            databaseStatement.bindString(3, moduleName);
        }
        String packageName = modulePermission.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(4, packageName);
        }
    }

    @Override
    public Long getKey(ModulePermission modulePermission) {
        if (modulePermission != null) {
            return modulePermission.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(ModulePermission modulePermission) {
        return modulePermission.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public ModulePermission readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        int i3 = i + 1;
        int i4 = i + 2;
        int i5 = i + 3;
        return new ModulePermission(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.isNull(i4) ? null : cursor.getString(i4), cursor.isNull(i5) ? null : cursor.getString(i5));
    }

    @Override
    public void readEntity(Cursor cursor, ModulePermission modulePermission, int i) {
        int i2 = i + 0;
        modulePermission.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        modulePermission.setModuleKey(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        modulePermission.setModuleName(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        modulePermission.setPackageName(cursor.isNull(i5) ? null : cursor.getString(i5));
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
    protected final Long updateKeyAfterInsert(ModulePermission modulePermission, long j) {
        modulePermission.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
