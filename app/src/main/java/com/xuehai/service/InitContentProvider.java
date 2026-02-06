package com.xuehai.service;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.xuehai.service.control.ControlBroadcastReceiver;
import com.xuehai.service.control.permission.AppModulePermission;

public class InitContentProvider extends ContentProvider {
    @Override
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override
    public boolean onCreate() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.xuehai.control.action_clear_scene_cache");
            getContext().registerReceiver(new ControlBroadcastReceiver(), intentFilter);
            new Thread(new Runnable() {
                @Override
                public void run() throws PackageManager.NameNotFoundException {
                    Utilities.INSTANCE.initPlatformVersion(InitContentProvider.this.getContext());
                }
            }).start();
            if (Utilities.INSTANCE.isPlatform(getContext())) {
                Log.i("InitContentProvider", "当前是平台客户端，跳过一些不必要的初始化操作");
            } else {
                AppModulePermission.syncAppPermissions(getContext());
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    @Override
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
