package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.AppNotification;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class AppNotificationDao extends AbstractDao<AppNotification, Long> {
    public static final String TABLENAME = "app_notification";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property IconUrl = new Property(1, String.class, "iconUrl", false, "ICON_URL");
        public static final Property NotifyId = new Property(2, Long.TYPE, "notifyId", false, "NOTIFY_ID");
        public static final Property Title = new Property(3, String.class, "title", false, "TITLE");
        public static final Property Content = new Property(4, String.class, "content", false, "CONTENT");
        public static final Property PackageName = new Property(5, String.class, "packageName", false, "PACKAGE_NAME");
        public static final Property Resident = new Property(6, Integer.TYPE, "resident", false, "RESIDENT");
        public static final Property HasRead = new Property(7, Integer.TYPE, "hasRead", false, "HAS_READ");
        public static final Property Payload = new Property(8, String.class, "payload", false, "PAYLOAD");
        public static final Property UserId = new Property(9, Long.TYPE, "userId", false, "USER_ID");
        public static final Property Time = new Property(10, Long.TYPE, "time", false, "TIME");
        public static final Property Count = new Property(11, Long.TYPE, "count", false, "COUNT");
    }

    public AppNotificationDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public AppNotificationDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"app_notification\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"ICON_URL\" TEXT,\"NOTIFY_ID\" INTEGER NOT NULL ,\"TITLE\" TEXT,\"CONTENT\" TEXT,\"PACKAGE_NAME\" TEXT,\"RESIDENT\" INTEGER NOT NULL ,\"HAS_READ\" INTEGER NOT NULL ,\"PAYLOAD\" TEXT,\"USER_ID\" INTEGER NOT NULL ,\"TIME\" INTEGER NOT NULL ,\"COUNT\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"app_notification\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, AppNotification appNotification) {
        sQLiteStatement.clearBindings();
        Long id = appNotification.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String iconUrl = appNotification.getIconUrl();
        if (iconUrl != null) {
            sQLiteStatement.bindString(2, iconUrl);
        }
        sQLiteStatement.bindLong(3, appNotification.getNotifyId());
        String title = appNotification.getTitle();
        if (title != null) {
            sQLiteStatement.bindString(4, title);
        }
        String content = appNotification.getContent();
        if (content != null) {
            sQLiteStatement.bindString(5, content);
        }
        String packageName = appNotification.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(6, packageName);
        }
        sQLiteStatement.bindLong(7, appNotification.getResident());
        sQLiteStatement.bindLong(8, appNotification.getHasRead());
        String payload = appNotification.getPayload();
        if (payload != null) {
            sQLiteStatement.bindString(9, payload);
        }
        sQLiteStatement.bindLong(10, appNotification.getUserId());
        sQLiteStatement.bindLong(11, appNotification.getTime());
        sQLiteStatement.bindLong(12, appNotification.getCount());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, AppNotification appNotification) {
        databaseStatement.clearBindings();
        Long id = appNotification.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String iconUrl = appNotification.getIconUrl();
        if (iconUrl != null) {
            databaseStatement.bindString(2, iconUrl);
        }
        databaseStatement.bindLong(3, appNotification.getNotifyId());
        String title = appNotification.getTitle();
        if (title != null) {
            databaseStatement.bindString(4, title);
        }
        String content = appNotification.getContent();
        if (content != null) {
            databaseStatement.bindString(5, content);
        }
        String packageName = appNotification.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(6, packageName);
        }
        databaseStatement.bindLong(7, appNotification.getResident());
        databaseStatement.bindLong(8, appNotification.getHasRead());
        String payload = appNotification.getPayload();
        if (payload != null) {
            databaseStatement.bindString(9, payload);
        }
        databaseStatement.bindLong(10, appNotification.getUserId());
        databaseStatement.bindLong(11, appNotification.getTime());
        databaseStatement.bindLong(12, appNotification.getCount());
    }

    @Override
    public Long getKey(AppNotification appNotification) {
        if (appNotification != null) {
            return appNotification.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(AppNotification appNotification) {
        return appNotification.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public AppNotification readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        long j = cursor.getLong(i + 2);
        int i4 = i + 3;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 4;
        String string3 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i + 5;
        String string4 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = i + 8;
        return new AppNotification(lValueOf, string, j, string2, string3, string4, cursor.getInt(i + 6), cursor.getInt(i + 7), cursor.isNull(i7) ? null : cursor.getString(i7), cursor.getLong(i + 9), cursor.getLong(i + 10), cursor.getLong(i + 11));
    }

    @Override
    public void readEntity(Cursor cursor, AppNotification appNotification, int i) {
        int i2 = i + 0;
        appNotification.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        appNotification.setIconUrl(cursor.isNull(i3) ? null : cursor.getString(i3));
        appNotification.setNotifyId(cursor.getLong(i + 2));
        int i4 = i + 3;
        appNotification.setTitle(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 4;
        appNotification.setContent(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 5;
        appNotification.setPackageName(cursor.isNull(i6) ? null : cursor.getString(i6));
        appNotification.setResident(cursor.getInt(i + 6));
        appNotification.setHasRead(cursor.getInt(i + 7));
        int i7 = i + 8;
        appNotification.setPayload(cursor.isNull(i7) ? null : cursor.getString(i7));
        appNotification.setUserId(cursor.getLong(i + 9));
        appNotification.setTime(cursor.getLong(i + 10));
        appNotification.setCount(cursor.getLong(i + 11));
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
    protected final Long updateKeyAfterInsert(AppNotification appNotification, long j) {
        appNotification.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
