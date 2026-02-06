package com.xh.module.taskrewardstu.flutter.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.xh.module.taskrewardstu.flutter.TaskRewardFlutterManager;
import com.xh.module.taskrewardstu.flutter.channel.PlanMethodChannel;
import com.xh.module.taskrewardstu.flutter.channel.SignMethodChannel;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0002J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\tH\u0014J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/xh/module/taskrewardstu/flutter/ui/FlutterPlanAct;", "Lio/flutter/embedding/android/FlutterActivity;", "()V", "mPlanMethodChannel", "Lcom/xh/module/taskrewardstu/flutter/channel/PlanMethodChannel;", "receiver", "com/xh/module/taskrewardstu/flutter/ui/FlutterPlanAct$receiver$1", "Lcom/xh/module/taskrewardstu/flutter/ui/FlutterPlanAct$receiver$1;", "configureFlutterEngine", "", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "getDartEntrypointFunctionName", "", "getInitialRouteWarp", "maybeGetInitialRouteFromIntent", "intent", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "provideFlutterEngine", "context", "Landroid/content/Context;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FlutterPlanAct extends FlutterActivity {
    private static final String ACTION_CORE_READ_CAMERA_FINISH = "com.xh.coreread.READ_CAMERA_FINISH";
    public static final String TAG = "FlutterPlanAct";
    private PlanMethodChannel mPlanMethodChannel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final FlutterPlanAct$receiver$1 receiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            PlanMethodChannel planMethodChannel;
            String action = intent == null ? null : intent.getAction();
            if (action == null || !Intrinsics.areEqual(action, "com.xh.coreread.READ_CAMERA_FINISH") || (planMethodChannel = this.this$0.mPlanMethodChannel) == null) {
                return;
            }
            planMethodChannel.invokeMethod("toReaderPlanPunchClock", null);
        }
    };

    private final String getInitialRouteWarp() {
        String initialRoute = getInitialRoute();
        if (initialRoute == null) {
            initialRoute = maybeGetInitialRouteFromIntent(getIntent());
        }
        return initialRoute == null ? "/" : initialRoute;
    }

    private final String maybeGetInitialRouteFromIntent(Intent intent) {
        Uri data;
        String path;
        if (intent == null || !shouldHandleDeeplinking() || (data = intent.getData()) == null || (path = data.getPath()) == null) {
            return null;
        }
        boolean z = true;
        if (!(path.length() > 0)) {
            return null;
        }
        if (data.getQuery() != null) {
            String query = data.getQuery();
            if (!(query == null || StringsKt.isBlank(query))) {
                StringBuilder sb = new StringBuilder();
                sb.append((Object) path);
                sb.append('?');
                sb.append((Object) data.getQuery());
                path = sb.toString();
            }
        }
        if (data.getFragment() == null) {
            return path;
        }
        String fragment = data.getFragment();
        if (fragment != null && !StringsKt.isBlank(fragment)) {
            z = false;
        }
        if (z) {
            return path;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) path);
        sb2.append('#');
        sb2.append((Object) data.getFragment());
        return sb2.toString();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
        Intrinsics.checkNotNullParameter(flutterEngine, "flutterEngine");
        super.configureFlutterEngine(flutterEngine);
        FlutterPlanAct flutterPlanAct = this;
        BinaryMessenger binaryMessenger = flutterEngine.getDartExecutor().getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "flutterEngine.dartExecutor.binaryMessenger");
        this.mPlanMethodChannel = new PlanMethodChannel(flutterPlanAct, binaryMessenger);
        BinaryMessenger binaryMessenger2 = flutterEngine.getDartExecutor().getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger2, "flutterEngine.dartExecutor.binaryMessenger");
        new SignMethodChannel(flutterPlanAct, binaryMessenger2);
    }

    @Override
    public String getDartEntrypointFunctionName() {
        Intent intent = getIntent();
        String stringExtra = intent == null ? null : intent.getStringExtra("extEntryMethodName");
        String str = stringExtra;
        if (!(str == null || StringsKt.isBlank(str))) {
            return stringExtra;
        }
        String dartEntrypointFunctionName = super.getDartEntrypointFunctionName();
        Intrinsics.checkNotNullExpressionValue(dartEntrypointFunctionName, "super.getDartEntrypointFunctionName()");
        return dartEntrypointFunctionName;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        registerReceiver(this.receiver, new IntentFilter("com.xh.coreread.READ_CAMERA_FINISH"));
        FlutterPlanAct flutterPlanAct = this;
        LifecycleOwnerKt.getLifecycleScope(flutterPlanAct).launchWhenResumed(new FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$1(1000L, null, this));
        LifecycleOwnerKt.getLifecycleScope(flutterPlanAct).launchWhenResumed(new FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$default$2(1000L, null, this));
        LifecycleOwnerKt.getLifecycleScope(flutterPlanAct).launchWhenResumed(new FlutterPlanAct$onCreate$$inlined$onSubscribeEvent$1(0L, null));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.receiver);
    }

    @Override
    public FlutterEngine provideFlutterEngine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return TaskRewardFlutterManager.INSTANCE.get().provideEngine(context, getDartEntrypointFunctionName(), getDartEntrypointArgs(), getInitialRouteWarp());
    }
}
