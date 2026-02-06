package com.xuehai.launcher;

import android.os.Bundle;
import android.os.PowerManager;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.xuehai.launcher.common.util.WakeLockUtil;
import com.xuehai.launcher.component.MyLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/EmptyActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EmptyActivity extends AppCompatActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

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
    protected void onCreate(Bundle savedInstanceState) {
        setTheme(2131952183);
        super.onCreate(savedInstanceState);
        MyLog.d("[Lc]::MDM", "MDM调起平台, 亮屏");
        PowerManager.WakeLock wakeLockNewScreenWakeLock = WakeLockUtil.newScreenWakeLock(this);
        WakeLockUtil.acquire$default(wakeLockNewScreenWakeLock, 0L, 2, null);
        WakeLockUtil.release(wakeLockNewScreenWakeLock);
        finish();
    }
}
