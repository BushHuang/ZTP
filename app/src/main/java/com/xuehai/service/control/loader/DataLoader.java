package com.xuehai.service.control.loader;

import android.content.Context;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xuehai.service.Utilities;
import com.xuehai.service.control.ControlData;
import com.xuehai.service.control.ForbidTime;
import com.xuehai.service.control.LongTimeControl;
import com.xuehai.service.control.ModuleControl;
import com.xuehai.service.control.NightControl;
import com.xuehai.service.control.SceneControl;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H&J\"\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H$J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J \u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J0\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0016R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xuehai/service/control/loader/DataLoader;", "", "()V", "historyDataMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "loadAppModulePermission", "context", "Landroid/content/Context;", "packageName", "loadControlData", "Lcom/xuehai/service/control/ControlData;", "controlType", "loadLongTimeControl", "Lcom/xuehai/service/control/LongTimeControl;", "loadModuleControl", "Lcom/xuehai/service/control/ModuleControl;", "moduleKey", "loadNightControl", "Lcom/xuehai/service/control/NightControl;", "loadSceneControl", "Lcom/xuehai/service/control/SceneControl;", "syncControlData", "", "schoolId", "", "userId", "callback", "Lcom/xh/xhcore/common/http/XHRequestCallBack$HttpCallBack;", "Lcom/xuehai/service/control/ForbidTime;", "Companion", "business_release"}, k = 1, mv = {1, 1, 15})
public abstract class DataLoader {

    public static final Companion INSTANCE = new Companion(null);
    private static final DataLoaderV1 dataLoaderV1 = new DataLoaderV1();
    private static final DataLoaderV2 dataLoaderV2 = new DataLoaderV2();
    private static DataLoader debugLoader;
    private final HashMap<String, String> historyDataMap = new HashMap<>();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/xuehai/service/control/loader/DataLoader$Companion;", "", "()V", "dataLoaderV1", "Lcom/xuehai/service/control/loader/DataLoaderV1;", "dataLoaderV2", "Lcom/xuehai/service/control/loader/DataLoaderV2;", "debugLoader", "Lcom/xuehai/service/control/loader/DataLoader;", "getDebugLoader", "()Lcom/xuehai/service/control/loader/DataLoader;", "setDebugLoader", "(Lcom/xuehai/service/control/loader/DataLoader;)V", "getInstance", "business_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DataLoader getDebugLoader() {
            return DataLoader.debugLoader;
        }

        @JvmStatic
        public final DataLoader getInstance() {
            DataLoader debugLoader = getDebugLoader();
            return debugLoader != null ? debugLoader : Utilities.INSTANCE.isPlatformSupportV2() ? DataLoader.dataLoaderV2 : DataLoader.dataLoaderV1;
        }

        public final void setDebugLoader(DataLoader dataLoader) {
            DataLoader.debugLoader = dataLoader;
        }
    }

    @JvmStatic
    public static final DataLoader getInstance() {
        return INSTANCE.getInstance();
    }

    public abstract String loadAppModulePermission(Context context, String packageName);

    protected abstract ControlData loadControlData(Context context, String controlType, String packageName);

    public final synchronized LongTimeControl loadLongTimeControl(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        ControlData controlDataLoadControlData = loadControlData(context, "LongTimeControl", packageName);
        if (!(controlDataLoadControlData instanceof LongTimeControl)) {
            return null;
        }
        return (LongTimeControl) controlDataLoadControlData;
    }

    public final synchronized ModuleControl loadModuleControl(Context context, String packageName, String moduleKey) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        Intrinsics.checkParameterIsNotNull(moduleKey, "moduleKey");
        ControlData controlDataLoadControlData = loadControlData(context, "ModuleControl", packageName + '.' + moduleKey);
        if (!(controlDataLoadControlData instanceof ModuleControl)) {
            return null;
        }
        return (ModuleControl) controlDataLoadControlData;
    }

    public final synchronized NightControl loadNightControl(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        ControlData controlDataLoadControlData = loadControlData(context, "NightControl", packageName);
        if (!(controlDataLoadControlData instanceof NightControl)) {
            return null;
        }
        return (NightControl) controlDataLoadControlData;
    }

    public final synchronized SceneControl loadSceneControl(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        ControlData controlDataLoadControlData = loadControlData(context, "SceneControl", packageName);
        if (!(controlDataLoadControlData instanceof SceneControl)) {
            return null;
        }
        return (SceneControl) controlDataLoadControlData;
    }

    public void syncControlData(Context context, long schoolId, long userId, XHRequestCallBack.HttpCallBack<ForbidTime> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (callback != null) {
            callback.success(new ForbidTime());
        }
    }
}
