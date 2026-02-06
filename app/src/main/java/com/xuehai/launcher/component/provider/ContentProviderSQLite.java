package com.xuehai.launcher.component.provider;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import com.xuehai.provider.log.ContentProviderLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ContentProviderSQLite extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "zaze_provider.db";
    private static final int DATABASE_VERSION = 10;
    private static final String TAG = "CPVD";
    private static volatile ContentProviderSQLite openHelper;
    private final Map<Uri, BaseDao> daoMap;

    public ContentProviderSQLite(Context context) {
        super(context, "zaze_provider.db", (SQLiteDatabase.CursorFactory) null, 10);
        this.daoMap = new HashMap();
        initDAOs(getWritableDatabase());
    }

    private void createTable(SQLiteDatabase sQLiteDatabase) {
        initDAOs(sQLiteDatabase);
        Iterator<BaseDao> it = this.daoMap.values().iterator();
        while (it.hasNext()) {
            it.next().createTable();
        }
    }

    private BaseDao getBaseDao(Uri uri) {
        return this.daoMap.get(uri);
    }

    public static ContentProviderSQLite getInstance(Context context) {
        if (openHelper == null) {
            synchronized (ContentProviderSQLite.class) {
                if (openHelper == null) {
                    reload(context);
                }
            }
        }
        return openHelper;
    }

    private void initDAOs(SQLiteDatabase sQLiteDatabase) {
        if (this.daoMap.isEmpty()) {
            this.daoMap.put(MyContentProvider.cacheUri, new CacheDao(sQLiteDatabase));
            this.daoMap.put(MyContentProvider.clientUri, new ClientDao(sQLiteDatabase));
            this.daoMap.put(MyContentProvider.controlUri, new ControlDao(sQLiteDatabase));
            this.daoMap.put(MyContentProvider.appModulePermissionUri, new AppModulePermissionDao(sQLiteDatabase));
        }
    }

    public static void reload(Context context) {
        openHelper = new ContentProviderSQLite(context);
    }

    public int delete(Uri uri, String str, String[] strArr) {
        BaseDao baseDao = getBaseDao(uri);
        if (baseDao != null) {
            return baseDao.delete(str, strArr);
        }
        return 0;
    }

    public long insert(Uri uri, ContentValues contentValues) {
        BaseDao baseDao = getBaseDao(uri);
        if (baseDao != null) {
            return baseDao.insert(contentValues);
        }
        return 0L;
    }

    @Override
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        createTable(sQLiteDatabase);
    }

    @Override
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        ContentProviderLog.i("CPVD", "onDowngrade : " + i + ">>>" + i2);
        initDAOs(sQLiteDatabase);
        Iterator<BaseDao> it = this.daoMap.values().iterator();
        while (it.hasNext()) {
            it.next().dropTable();
        }
        createTable(sQLiteDatabase);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ContentProviderLog.i("CPVD", "onUpgrade : " + i + ">>>" + i2);
        initDAOs(sQLiteDatabase);
        Iterator<BaseDao> it = this.daoMap.values().iterator();
        while (it.hasNext()) {
            it.next().updateTable();
        }
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4) {
        BaseDao baseDao = getBaseDao(uri);
        if (baseDao != null) {
            return baseDao.query(uri, strArr, str, strArr2, str2, str3, str4);
        }
        return null;
    }

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        BaseDao baseDao = getBaseDao(uri);
        if (baseDao != null) {
            return baseDao.update(contentValues, str, strArr);
        }
        return 0;
    }
}
