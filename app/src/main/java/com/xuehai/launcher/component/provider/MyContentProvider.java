package com.xuehai.launcher.component.provider;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.util.SystemUtil;
import com.xuehai.launcher.component.MyLog;

public class MyContentProvider extends ContentProvider {
    public static final String AUTHORITY = "com.xh.zhitongyun.provider";
    private static final String TAG = "[Lc]::Provider";
    public static final Uri cacheUri = Uri.parse("content://com.xh.zhitongyun.provider/cache");
    public static final Uri clientUri = Uri.parse("content://com.xh.zhitongyun.provider/client");
    public static final Uri controlUri = Uri.parse("content://com.xh.zhitongyun.provider/control");
    public static final Uri appModulePermissionUri = Uri.parse("content://com.xh.zhitongyun.provider/appModelPermission");

    @Override
    public int delete(Uri uri, String str, String[] strArr) {
        if (!BaseApplication.INSTANCE.isCreated()) {
            MyLog.w("[Lc]::Provider", "application is not init");
            return 0;
        }
        try {
            return getDbOpenHelper().delete(uri, str, strArr);
        } catch (Exception e) {
            MyLog.w("[Lc]::Provider", "delete error " + uri, e);
            return 0;
        }
    }

    public ContentProviderSQLite getDbOpenHelper() {
        return ContentProviderSQLite.getInstance(getContext());
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (!BaseApplication.INSTANCE.isCreated()) {
            MyLog.w("[Lc]::Provider", "application is not init");
            return null;
        }
        try {
            Uri uriWithAppendedId = ContentUris.withAppendedId(uri, getDbOpenHelper().insert(uri, contentValues));
            if (getContext() != null) {
                getContext().getContentResolver().notifyChange(uriWithAppendedId, null);
            }
            return uriWithAppendedId;
        } catch (Exception e) {
            MyLog.w("[Lc]::Provider", "insert error " + uri, e);
            return null;
        }
    }

    @Override
    public boolean onCreate() {
        MyLog.i("[Lc]::Provider", "onCreate pname: " + SystemUtil.INSTANCE.getCurProcessName(getContext()));
        getDbOpenHelper();
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!BaseApplication.INSTANCE.isCreated()) {
            MyLog.w("[Lc]::Provider", "application is not init");
            return null;
        }
        try {
            return getDbOpenHelper().query(uri, strArr, str, strArr2, null, null, str2);
        } catch (Exception e) {
            MyLog.w("[Lc]::Provider", "query error " + uri, e);
            return null;
        }
    }

    @Override
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (!BaseApplication.INSTANCE.isCreated()) {
            MyLog.w("[Lc]::Provider", "application is not init");
            return 0;
        }
        try {
            return getDbOpenHelper().update(uri, contentValues, str, strArr);
        } catch (Exception e) {
            MyLog.w("[Lc]::Provider", "update error " + uri, e);
            return 0;
        }
    }
}
