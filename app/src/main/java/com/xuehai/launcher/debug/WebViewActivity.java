package com.xuehai.launcher.debug;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.component.webview.WebViewStubActivity;
import com.xuehai.launcher.databinding.ActivityWebViewBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/debug/WebViewActivity;", "Lcom/xuehai/launcher/component/webview/WebViewStubActivity;", "()V", "curUrl", "", "dataBinding", "Lcom/xuehai/launcher/databinding/ActivityWebViewBinding;", "urlOne", "urlTwo", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WebViewActivity extends WebViewStubActivity {
    private ActivityWebViewBinding dataBinding;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final String urlOne = "file:///android_asset/html/index.html";
    private final String urlTwo = "http://172.27.25.221:8080/#/teacher/index";
    private String curUrl = "file:///android_asset/html/index.html";

    private static final void m970init$lambda0(WebViewActivity webViewActivity, View view) {
        Intrinsics.checkNotNullParameter(webViewActivity, "this$0");
        webViewActivity.curUrl = Intrinsics.areEqual(webViewActivity.curUrl, webViewActivity.urlOne) ? webViewActivity.urlTwo : webViewActivity.urlOne;
        ActivityWebViewBinding activityWebViewBinding = webViewActivity.dataBinding;
        if (activityWebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityWebViewBinding = null;
        }
        activityWebViewBinding.webViewStub.loadUrl(webViewActivity.curUrl);
    }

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
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, 2131492930);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.layout.activity_web_view)");
        ActivityWebViewBinding activityWebViewBinding = (ActivityWebViewBinding) contentView;
        this.dataBinding = activityWebViewBinding;
        ActivityWebViewBinding activityWebViewBinding2 = null;
        if (activityWebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityWebViewBinding = null;
        }
        WebViewStub webViewStub = activityWebViewBinding.webViewStub;
        Intrinsics.checkNotNullExpressionValue(webViewStub, "dataBinding.webViewStub");
        setupWebViewStub(webViewStub);
        ActivityWebViewBinding activityWebViewBinding3 = this.dataBinding;
        if (activityWebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
            activityWebViewBinding3 = null;
        }
        activityWebViewBinding3.webViewStub.loadUrl(this.curUrl);
        ActivityWebViewBinding activityWebViewBinding4 = this.dataBinding;
        if (activityWebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        } else {
            activityWebViewBinding2 = activityWebViewBinding4;
        }
        activityWebViewBinding2.webViewSwitch.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                WebViewActivity.m970init$lambda0(this.f$0, view);
            }
        });
    }
}
