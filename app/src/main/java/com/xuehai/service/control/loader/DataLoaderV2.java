package com.xuehai.service.control.loader;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.xuehai.service.control.ControlData;
import com.xuehai.service.control.LongTimeControl;
import com.xuehai.service.control.ModuleControl;
import com.xuehai.service.control.NightControl;
import com.xuehai.service.control.SceneControl;
import com.xuehai.service.log.ServiceLog;
import com.xuehai.service.utils.ServiceJsonUtil;
import java.lang.reflect.GenericDeclaration;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u001a\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0016J\"\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0014J=\u0010\u000e\u001a\u0004\u0018\u0001H\u0011\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u0002H\u0011\u0018\u00010\u0013H\u0002¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0002R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xuehai/service/control/loader/DataLoaderV2;", "Lcom/xuehai/service/control/loader/DataLoader;", "()V", "historyDataMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "createUri", "Landroid/net/Uri;", "path", "loadAppModulePermission", "context", "Landroid/content/Context;", "packageName", "loadControlData", "Lcom/xuehai/service/control/ControlData;", "controlType", "T", "classOfT", "Ljava/lang/Class;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "loadOrUpdateHistory", "key", "value", "business_release"}, k = 1, mv = {1, 1, 15})
public final class DataLoaderV2 extends DataLoader {
    private final HashMap<String, String> historyDataMap = new HashMap<>();

    private final Uri createUri(String path) {
        Uri uri = Uri.parse("content://com.xh.zhitongyun.provider/" + path);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(\"content://com…itongyun.provider/$path\")");
        return uri;
    }

    private final <T> T loadControlData(Context context, String controlType, String packageName, Class<T> classOfT) {
        if (classOfT == null) {
            return null;
        }
        String string = (String) null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(createUri("control"), null, "controlType=? AND packageName=?", new String[]{controlType, packageName}, null);
            if (cursorQuery != null) {
                if (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("controlData"));
                }
                cursorQuery.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        String strLoadOrUpdateHistory = loadOrUpdateHistory(controlType + '_' + packageName, string);
        ServiceLog.i("DataLoader", "loadControlData: " + packageName + " : " + strLoadOrUpdateHistory);
        return (T) ServiceJsonUtil.parseJson(strLoadOrUpdateHistory, classOfT);
    }

    private final String loadOrUpdateHistory(String key, String value) {
        if (value != null) {
            this.historyDataMap.put(key, value);
            return value;
        }
        ServiceLog.w("DataLoader", "平台上未获取到数据, 尝试加载历史数据: " + key);
        return this.historyDataMap.get(key);
    }

    @Override
    public String loadAppModulePermission(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        String string = (String) null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(createUri("appModelPermission"), null, "packageName=?", new String[]{packageName}, null);
            if (cursorQuery != null) {
                if (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("modulePermissions"));
                }
                cursorQuery.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        String strLoadOrUpdateHistory = loadOrUpdateHistory("module_permission_" + packageName, string);
        ServiceLog.i("DataLoaderV2", "loadAppPermission: " + packageName + " : " + strLoadOrUpdateHistory);
        return strLoadOrUpdateHistory;
    }

    @Override
    protected ControlData loadControlData(Context context, String controlType, String packageName) {
        GenericDeclaration genericDeclaration;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(controlType, "controlType");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        switch (controlType.hashCode()) {
            case -1656774075:
                if (!controlType.equals("NightControl")) {
                    genericDeclaration = null;
                    break;
                } else {
                    genericDeclaration = NightControl.class;
                    break;
                }
            case -1053703343:
                if (controlType.equals("SceneControl")) {
                    genericDeclaration = SceneControl.class;
                    break;
                }
                break;
            case -148353644:
                if (controlType.equals("LongTimeControl")) {
                    genericDeclaration = LongTimeControl.class;
                    break;
                }
                break;
            case 117159217:
                if (controlType.equals("ModuleControl")) {
                    genericDeclaration = ModuleControl.class;
                    break;
                }
                break;
        }
        return (ControlData) loadControlData(context, controlType, packageName, genericDeclaration);
    }
}
