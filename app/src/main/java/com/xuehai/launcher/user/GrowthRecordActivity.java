package com.xuehai.launcher.user;

import android.os.Bundle;
import android.view.View;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.component.webview.WebViewStubActivity;
import com.xuehai.launcher.data.cache.SessionData;
import com.zaze.utils.HttpUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0014¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/user/GrowthRecordActivity;", "Lcom/xuehai/launcher/component/webview/WebViewStubActivity;", "()V", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GrowthRecordActivity extends WebViewStubActivity {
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
        setContentView(R.layout.user_activity_growth_record);
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra == null) {
            showToast("成长档案页面信息错误");
            finish();
            return;
        }
        WebViewStub webViewStub = (WebViewStub) _$_findCachedViewById(R.id.userGrowthRecordWebViewStub);
        Intrinsics.checkNotNullExpressionValue(webViewStub, "userGrowthRecordWebViewStub");
        setupWebViewStub(webViewStub);
        ((WebViewStub) _$_findCachedViewById(R.id.userGrowthRecordWebViewStub)).getSettings().setCacheMode(-1);
        ((WebViewStub) _$_findCachedViewById(R.id.userGrowthRecordWebViewStub)).getSettings().setDatabaseEnabled(true);
        ((WebViewStub) _$_findCachedViewById(R.id.userGrowthRecordWebViewStub)).getSettings().setAppCacheEnabled(true);
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(SessionData.getUserId()));
        map.put("userType", String.valueOf(SessionData.isStudent() ? 1 : 2));
        map.put("schoolId", String.valueOf(SessionData.getSchoolId()));
        ((WebViewStub) _$_findCachedViewById(R.id.userGrowthRecordWebViewStub)).loadUrl(HttpUtil.buildGetRequest(stringExtra, map));
    }

    @Override
    protected int statusBarColor() {
        return R.color.subject_color;
    }
}
