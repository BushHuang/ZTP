package com.xuehai.launcher.user.center;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.component.webview.WebViewStubActivity;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.ActivityAboutBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0014¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/user/center/AboutActivity;", "Lcom/xuehai/launcher/component/webview/WebViewStubActivity;", "()V", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "statusBarColor", "", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AboutActivity extends WebViewStubActivity {
    public static final String ABOUT_URL = "https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/CA106002/public/about.html";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private static final void m1208init$lambda0(AboutActivity aboutActivity, View view) {
        Intrinsics.checkNotNullParameter(aboutActivity, "this$0");
        aboutActivity.onBackPressed();
    }

    private static final void m1209init$lambda2(ActivityAboutBinding activityAboutBinding, View view) {
        activityAboutBinding.llNetworkError.setVisibility(8);
        activityAboutBinding.webViewStub.loadUrl("https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/CA106002/public/about.html");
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
        String str;
        final ActivityAboutBinding activityAboutBinding = (ActivityAboutBinding) DataBindingUtil.setContentView(this, R.layout.activity_about);
        activityAboutBinding.webViewStub.setNeedProgressBar(false);
        WebViewStub webViewStub = activityAboutBinding.webViewStub;
        Intrinsics.checkNotNullExpressionValue(webViewStub, "binding.webViewStub");
        setupWebViewStub(webViewStub);
        activityAboutBinding.tvTitle.setText(R.string.title_about_us);
        Toolbar toolbar = activityAboutBinding.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "binding.toolbar");
        AppCompatActivityExtKt.setupActionBar(this, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(false);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        activityAboutBinding.toolbar.setNavigationIcon(R.drawable.nav_back_grey_selector);
        activityAboutBinding.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AboutActivity.m1208init$lambda0(this.f$0, view);
            }
        });
        String hotLine = SessionData.INSTANCE.getHotLine();
        if (hotLine != null) {
            str = "服务热线：" + hotLine;
            if (str == null) {
                str = "";
            }
        }
        activityAboutBinding.tvVersionInfo.setText("版本号：" + XhApplication.getInstance().getVersionName() + " | " + str + "  | " + TimeZone.getDefault().getDisplayName());
        activityAboutBinding.tvRefreshButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AboutActivity.m1209init$lambda2(activityAboutBinding, view);
            }
        });
        activityAboutBinding.webViewStub.loadUrl("https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/CA106002/public/about.html");
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
