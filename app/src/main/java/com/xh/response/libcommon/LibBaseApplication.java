package com.xh.response.libcommon;

import android.content.Context;
import androidx.multidex.MultiDex;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshFooterCreator;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshHeaderCreator;
import com.xh.response.libcommon.manager.AppManager;
import com.xh.xhcore.common.base.XhBaseApplication;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0017J\b\u0010\u0014\u001a\u00020\u0011H\u0017J\b\u0010\u0015\u001a\u00020\u0011H\u0017J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0017J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016¨\u0006\u001a"}, d2 = {"Lcom/xh/response/libcommon/LibBaseApplication;", "Lcom/xh/xhcore/common/base/XhBaseApplication;", "Lcom/xh/response/libcommon/OnApplicationListener;", "()V", "attachBaseContext", "", "base", "Landroid/content/Context;", "createDefaultRefreshFooterCreator", "Lcom/scwang/smart/refresh/layout/api/RefreshFooter;", "context", "layout", "Lcom/scwang/smart/refresh/layout/api/RefreshLayout;", "createDefaultRefreshHeaderCreator", "Lcom/scwang/smart/refresh/layout/api/RefreshHeader;", "exitApp", "getAppId", "", "getApplicationId", "getC", "getM", "getS", "initDefaultSmartRefreshLayout", "initRootUrlMap", "onCreate", "registerLifecycleCallbacks", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LibBaseApplication extends XhBaseApplication implements OnApplicationListener {
    private static final RefreshHeader m254initDefaultSmartRefreshLayout$lambda0(LibBaseApplication libBaseApplication, Context context, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(libBaseApplication, "this$0");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(refreshLayout, "layout");
        return libBaseApplication.createDefaultRefreshHeaderCreator(context, refreshLayout);
    }

    private static final RefreshFooter m255initDefaultSmartRefreshLayout$lambda1(LibBaseApplication libBaseApplication, Context context, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(libBaseApplication, "this$0");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(refreshLayout, "layout");
        return libBaseApplication.createDefaultRefreshFooterCreator(context, refreshLayout);
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(base);
    }

    public RefreshFooter createDefaultRefreshFooterCreator(Context context, RefreshLayout layout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layout, "layout");
        return new ClassicsFooter(context);
    }

    public RefreshHeader createDefaultRefreshHeaderCreator(Context context, RefreshLayout layout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layout, "layout");
        layout.setPrimaryColorsId(R.color.rs_lib_color_59d1a3, R.color.rs_lib_color_59d1a3);
        return new MaterialHeader(context);
    }

    @Override
    public void exitApp() {
        AppManager.exitApp();
    }

    @Override
    public String getAppId() {
        return "";
    }

    @Override
    public String getApplicationId() {
        return "";
    }

    @Override
    @Deprecated(message = "该方式已过期了", replaceWith = @ReplaceWith(expression = "\"\"", imports = {}))
    public String getC() {
        return "";
    }

    @Override
    @Deprecated(message = "该方式已过期了", replaceWith = @ReplaceWith(expression = "\"\"", imports = {}))
    public String getM() {
        return "";
    }

    @Override
    @Deprecated(message = "该方式已过期了", replaceWith = @ReplaceWith(expression = "\"\"", imports = {}))
    public String getS() {
        return "";
    }

    public void initDefaultSmartRefreshLayout() {
        SmartRefreshLayout.setDefaultRefreshHeaderCreator(new DefaultRefreshHeaderCreator() {
            @Override
            public final RefreshHeader createRefreshHeader(Context context, RefreshLayout refreshLayout) {
                return LibBaseApplication.m254initDefaultSmartRefreshLayout$lambda0(this.f$0, context, refreshLayout);
            }
        });
        SmartRefreshLayout.setDefaultRefreshFooterCreator(new DefaultRefreshFooterCreator() {
            @Override
            public final RefreshFooter createRefreshFooter(Context context, RefreshLayout refreshLayout) {
                return LibBaseApplication.m255initDefaultSmartRefreshLayout$lambda1(this.f$0, context, refreshLayout);
            }
        });
    }

    @Override
    @Deprecated(message = "该方式已过期了，在[BaseXHAppConfig]中统一配置")
    public void initRootUrlMap() {
    }

    @Override
    public void onCreate() {
        super.onCreate();
        registerLifecycleCallbacks();
        initDefaultSmartRefreshLayout();
    }

    public void registerLifecycleCallbacks() {
        registerActivityLifecycleCallbacks(AppActivityLifecycleManager.INSTANCE.getInstance());
    }
}
