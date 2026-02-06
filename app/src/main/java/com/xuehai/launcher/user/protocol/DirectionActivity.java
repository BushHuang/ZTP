package com.xuehai.launcher.user.protocol;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.webview.WebViewCallback;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.component.webview.WebViewStubActivity;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.user.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0002J\u0012\u0010\u0011\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/user/protocol/DirectionActivity;", "Lcom/xuehai/launcher/component/webview/WebViewStubActivity;", "()V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "checkContent", "", "imgReset", "", "init", "savedInstanceState", "Landroid/os/Bundle;", "initView", "loadData", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DirectionActivity extends WebViewStubActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private String content;

    private final boolean checkContent() {
        this.content = getIntent().getStringExtra("content");
        MyLog.d("[Lc]::Debug", "展示内容： " + this.content);
        if (!TextUtils.isEmpty(this.content)) {
            return false;
        }
        finish();
        return true;
    }

    private final void imgReset() {
        ((WebViewStub) _$_findCachedViewById(R.id.webContent)).jsConsole("javascript:(function(){var objs = document.getElementsByTagName('img'); for(var i=0;i<objs.length;i++)  {var img = objs[i];       img.style.maxWidth = '100%'; img.style.height = 'auto';  }})()");
    }

    private final void initView() {
        ((TextView) _$_findCachedViewById(R.id.tvTitle)).setText(R.string.title_user_need_know);
        ((Toolbar) _$_findCachedViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DirectionActivity.m1412initView$lambda0(this.f$0, view);
            }
        });
        WebViewStub webViewStub = (WebViewStub) _$_findCachedViewById(R.id.webContent);
        Intrinsics.checkNotNullExpressionValue(webViewStub, "webContent");
        setupWebViewStub(webViewStub);
        ((WebViewStub) _$_findCachedViewById(R.id.webContent)).setWebViewCallback(new WebViewCallback() {
            @Override
            public void onPageFinished(String uri) {
                DirectionActivity.this.imgReset();
            }

            @Override
            public void onReceivedError() {
                ((FrameLayout) DirectionActivity.this._$_findCachedViewById(R.id.llNetworkError)).setVisibility(0);
            }

            @Override
            public void onReceivedTitle(String str) {
                WebViewCallback.DefaultImpls.onReceivedTitle(this, str);
            }
        });
        ((WebViewStub) _$_findCachedViewById(R.id.webContent)).setBackgroundColor(Color.parseColor("#F5F5F5"));
        ((WebViewStub) _$_findCachedViewById(R.id.webContent)).getSettings().setSupportZoom(true);
        ((WebViewStub) _$_findCachedViewById(R.id.webContent)).getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        ((WebViewStub) _$_findCachedViewById(R.id.webContent)).getSettings().setLoadWithOverviewMode(true);
        ((TextView) _$_findCachedViewById(R.id.tvRefreshButton)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DirectionActivity.m1413initView$lambda1(this.f$0, view);
            }
        });
    }

    private static final void m1412initView$lambda0(DirectionActivity directionActivity, View view) {
        Intrinsics.checkNotNullParameter(directionActivity, "this$0");
        directionActivity.onBackPressed();
    }

    private static final void m1413initView$lambda1(DirectionActivity directionActivity, View view) {
        Intrinsics.checkNotNullParameter(directionActivity, "this$0");
        ((FrameLayout) directionActivity._$_findCachedViewById(R.id.llNetworkError)).setVisibility(8);
        directionActivity.loadData(directionActivity.content);
    }

    private final void loadData(String content) {
        WebViewStub webViewStub = (WebViewStub) _$_findCachedViewById(R.id.webContent);
        if (content == null) {
            content = "";
        }
        webViewStub.loadDataWithBaseURL(null, content, "text/html", "UTF-8", null);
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

    public final String getContent() {
        return this.content;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        setContentView(R.layout.activity_direction);
        initDensityAdaptation();
        initView();
        if (checkContent()) {
            return;
        }
        loadData(this.content);
        BuryDetail.onClick("10202");
    }

    public final void setContent(String str) {
        this.content = str;
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
