package com.xuehai.launcher.common.base;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.xuehai.launcher.component.MyLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0006H\u0014J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u000e\u001a\u00020\u0006H\u0014J\u0012\u0010\u000f\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\u0010\u001a\u00020\u0006H\u0014J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0014J\b\u0010\u0012\u001a\u00020\u0006H\u0014J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0014J\b\u0010\u0018\u001a\u00020\u0006H\u0014J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/common/base/AbsLogActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "activityName", "", "onAttachedToWindow", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onPostCreate", "onRestart", "onRestoreInstanceState", "onResume", "onSaveInstanceState", "outState", "outPersistentState", "Landroid/os/PersistableBundle;", "onStart", "onStop", "showLifeCycle", "", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AbsLogActivity extends AppCompatActivity {

    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "[Lc]::LifeCycle";
    private static boolean globalLog;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final String activityName = getClass().getSimpleName() + '(' + hashCode() + ')';

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/common/base/AbsLogActivity$Companion;", "", "()V", "TAG", "", "globalLog", "", "getGlobalLog", "()Z", "setGlobalLog", "(Z)V", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getGlobalLog() {
            return AbsLogActivity.globalLog;
        }

        public final void setGlobalLog(boolean z) {
            AbsLogActivity.globalLog = z;
        }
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
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onAttachedToWindow");
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onCreate");
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onDestroy");
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onNewIntent");
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onPause");
        }
    }

    @Override
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onPostCreate");
        }
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onRestart");
        }
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onRestoreInstanceState");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onResume");
        }
    }

    @Override
    public void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        super.onSaveInstanceState(outState, outPersistentState);
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onSaveInstanceState");
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onStart");
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (showLifeCycle()) {
            MyLog.d("[Lc]::LifeCycle", this.activityName + " onStop");
        }
    }

    public boolean showLifeCycle() {
        return globalLog;
    }
}
