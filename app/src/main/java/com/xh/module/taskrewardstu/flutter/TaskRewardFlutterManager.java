package com.xh.module.taskrewardstu.flutter;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.xh.module.taskrewardstu.TaskRewardStuManager;
import com.xh.module.taskrewardstu.flutter.ui.FlutterPlanAct;
import com.xh.response.libcommon.helper.GsonHelper;
import com.xh.response.libcommon.manager.LibUserManager;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xh.xhcore.common.config.XHAppConfigProxy;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.provider.core.db.CPVDUserData;
import com.xuehai.provider.core.dto.CPVDUser;
import io.flutter.FlutterInjector;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineGroup;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.loader.FlutterLoader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ6\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0002J1\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001aJ.\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\b2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001e2\u0006\u0010\u0014\u001a\u00020\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xh/module/taskrewardstu/flutter/TaskRewardFlutterManager;", "", "()V", "app", "Landroid/app/Application;", "flutterEngineGroup", "Lio/flutter/embedding/engine/FlutterEngineGroup;", "baseUrl", "", "getJsonCommonParams", "baseUrlSuffix", "init", "", "openAcademicGuidanceDetail", "context", "Landroid/content/Context;", "openDailyCommend", "openPage", "entryMethodName", "params", "initialRoute", "openPlanDetail", "planType", "", "planId", "childPlanId", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "provideEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "jsonEntryArgs", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardFlutterManager {
    private static final String APP_TYPE_STU = "2";
    public static final String EXTRA_ENTRY_METHOD_NAME = "extEntryMethodName";
    private static final String KEY_ACCESS_TOKEN = "accessToken";
    private static final String KEY_APP_TYPE = "appType";
    private static final String KEY_BASE_URL = "baseUrl";
    private static final String KEY_HTTP_PROXY_HOST = "host";
    private static final String KEY_HTTP_PROXY_PORT = "port";
    private static final String KEY_SING_USE_V2 = "useV2Sign";
    private static final String KEY_XH_SRC = "xhsrc";
    private static final String TAG = "TaskRewardFlutterManager";
    private Application app;
    private FlutterEngineGroup flutterEngineGroup;

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<TaskRewardFlutterManager> instance$delegate = LazyKt.lazy(new Function0<TaskRewardFlutterManager>() {
        @Override
        public final TaskRewardFlutterManager invoke() {
            return new TaskRewardFlutterManager(null);
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0007J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardstu/flutter/TaskRewardFlutterManager$Companion;", "", "()V", "APP_TYPE_STU", "", "EXTRA_ENTRY_METHOD_NAME", "KEY_ACCESS_TOKEN", "KEY_APP_TYPE", "KEY_BASE_URL", "KEY_HTTP_PROXY_HOST", "KEY_HTTP_PROXY_PORT", "KEY_SING_USE_V2", "KEY_XH_SRC", "TAG", "instance", "Lcom/xh/module/taskrewardstu/flutter/TaskRewardFlutterManager;", "getInstance", "()Lcom/xh/module/taskrewardstu/flutter/TaskRewardFlutterManager;", "instance$delegate", "Lkotlin/Lazy;", "get", "log", "", "msg", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final TaskRewardFlutterManager getInstance() {
            return (TaskRewardFlutterManager) TaskRewardFlutterManager.instance$delegate.getValue();
        }

        @JvmStatic
        public final TaskRewardFlutterManager get() {
            return getInstance();
        }

        public final void log(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtils.Companion.i$default(LogUtils.INSTANCE, "TaskRewardFlutterManager", msg, null, 4, null);
        }
    }

    private TaskRewardFlutterManager() {
    }

    public TaskRewardFlutterManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final String baseUrl() {
        String baseUrl = TaskRewardStuManager.INSTANCE.get().getBaseUrl();
        return baseUrl == null ? "" : baseUrl;
    }

    @JvmStatic
    public static final TaskRewardFlutterManager get() {
        return INSTANCE.get();
    }

    private final String getJsonCommonParams(String baseUrlSuffix) throws JSONException {
        String accessToken;
        CPVDUser user = CPVDUserData.getUser(XhBaseApplication.mContext);
        String str = "";
        if (user != null && (accessToken = user.getAccessToken()) != null) {
            str = accessToken;
        }
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accessToken", str);
        jSONObject.put("baseUrl", Intrinsics.stringPlus(baseUrl(), baseUrlSuffix));
        jSONObject.put("appType", "2");
        jSONObject.put("host", property);
        jSONObject.put("port", property2);
        jSONObject.put("xhsrc", XHAppConfigProxy.getInstance().getSignSource());
        jSONObject.put("useV2Sign", true);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject().apply {\n   …rue)\n        }.toString()");
        return string;
    }

    private final void openPage(Context context, String entryMethodName, Object params, String initialRoute, String baseUrlSuffix) throws JSONException {
        String jsonCommonParams = getJsonCommonParams(baseUrlSuffix);
        ArrayList arrayList = new ArrayList();
        arrayList.add(jsonCommonParams);
        arrayList.add(GsonHelper.INSTANCE.toJsonExt(params));
        Intent intentPutExtra = new FlutterActivity.NewEngineIntentBuilder(FlutterPlanAct.class).initialRoute(initialRoute).dartEntrypointArgs(arrayList).build(context).putExtra("extEntryMethodName", entryMethodName);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "NewEngineIntentBuilder(F…OD_NAME, entryMethodName)");
        context.startActivity(intentPutExtra);
    }

    static void openPage$default(TaskRewardFlutterManager taskRewardFlutterManager, Context context, String str, Object obj, String str2, String str3, int i, Object obj2) throws JSONException {
        if ((i & 8) != 0) {
            str2 = "/";
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            str3 = "";
        }
        taskRewardFlutterManager.openPage(context, str, obj, str4, str3);
    }

    public final void init(Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.app = app;
        this.flutterEngineGroup = new FlutterEngineGroup(app);
    }

    public final void openAcademicGuidanceDetail(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long userId = LibUserManager.INSTANCE.get().getUserId();
        String string = userId == null ? null : userId.toString();
        if (string == null) {
            return;
        }
        openPage$default(this, context, "academicGuidance", MapsKt.mapOf(TuplesKt.to("studentId", string)), "/academic_guidance/detail", null, 16, null);
    }

    public final void openDailyCommend(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long userId = LibUserManager.INSTANCE.get().getUserId();
        String string = userId == null ? null : userId.toString();
        if (string == null) {
            return;
        }
        openPage(context, "dailyCommend", MapsKt.mapOf(TuplesKt.to("studentId", string), TuplesKt.to("parentId", "1193666")), "/dailyCommend/list/stu", "/dailyRecommend");
    }

    public final void openPlanDetail(Context context, Integer planType, String planId, String childPlanId) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (planType == null) {
            return;
        }
        planType.intValue();
        if (planId == null || childPlanId == null) {
            return;
        }
        Long userId = LibUserManager.INSTANCE.get().getUserId();
        String string = userId == null ? null : userId.toString();
        if (string == null) {
            return;
        }
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("planId", planId), TuplesKt.to("subPlanId", childPlanId), TuplesKt.to("studentId", string));
        int iIntValue = planType.intValue();
        if (iIntValue == 1) {
            openPage$default(this, context, "studyPlan", mapMapOf, null, "/study-plan", 8, null);
        } else {
            if (iIntValue != 2) {
                return;
            }
            openPage(context, "readerPlan", mapMapOf, "/plan/reader/detail", "/study-plan");
        }
    }

    public final FlutterEngine provideEngine(Context context, String entryMethodName, List<String> jsonEntryArgs, String initialRoute) throws RuntimeException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entryMethodName, "entryMethodName");
        Intrinsics.checkNotNullParameter(initialRoute, "initialRoute");
        INSTANCE.log("provideEngine() entryMethodName = " + entryMethodName + ", jsonEntryArgs = " + jsonEntryArgs + ", initialRoute = " + initialRoute);
        FlutterLoader flutterLoader = FlutterInjector.instance().flutterLoader();
        Intrinsics.checkNotNullExpressionValue(flutterLoader, "instance().flutterLoader()");
        FlutterEngineGroup.Options initialRoute2 = new FlutterEngineGroup.Options(context).setDartEntrypoint(new DartExecutor.DartEntrypoint(flutterLoader.findAppBundlePath(), entryMethodName)).setDartEntrypointArgs(jsonEntryArgs).setInitialRoute(initialRoute);
        FlutterEngineGroup flutterEngineGroup = this.flutterEngineGroup;
        if (flutterEngineGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flutterEngineGroup");
            flutterEngineGroup = null;
        }
        FlutterEngine flutterEngineCreateAndRunEngine = flutterEngineGroup.createAndRunEngine(initialRoute2);
        Intrinsics.checkNotNullExpressionValue(flutterEngineCreateAndRunEngine, "flutterEngineGroup.createAndRunEngine(options)");
        return flutterEngineCreateAndRunEngine;
    }
}
