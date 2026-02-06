package com.xuehai.launcher.user.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.MyLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0014¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/user/login/UserReminderActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "isLayoutFullScreen", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserReminderActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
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
    public void init(Bundle savedInstanceState) {
        Bundle extras;
        Bundle extras2;
        Intent intent = getIntent();
        String string = null;
        String string2 = (intent == null || (extras2 = intent.getExtras()) == null) ? null : extras2.getString("message");
        Intent intent2 = getIntent();
        if (intent2 != null && (extras = intent2.getExtras()) != null) {
            string = extras.getString("imageUrl");
        }
        MyLog.i("[Lc]::Http", "缴费提示: " + string2);
        ReminderToPayFragment.INSTANCE.getInstance(string2, string).showNow(getSupportFragmentManager(), "ReminderToPay");
    }

    @Override
    protected boolean isLayoutFullScreen() {
        return true;
    }
}
