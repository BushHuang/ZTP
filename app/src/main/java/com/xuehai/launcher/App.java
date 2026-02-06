package com.xuehai.launcher;

import android.content.IntentFilter;
import android.net.ConnectivityManager;
import com.iflytek.oauth.EduOauth;
import com.xh.xhcore.common.config.BaseXHAppConfig;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.AppClientArgs;
import com.xuehai.launcher.common.error.RxJavaErrorHandler;
import com.xuehai.launcher.common.util.FileCheckUtil;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.data.util.font.FontReceiver;
import com.xuehai.launcher.network.MyNetworkCallback;
import com.xuehai.launcher.network.WifiCompat;
import com.xuehai.launcher.util.ResourceUpdateManager;
import com.xuehai.provider.core.CPVDManager;
import com.xuehai.service.log.ServiceBury;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/App;", "Lcom/xuehai/launcher/ModuleApplication;", "()V", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "getNetworkCallback", "()Landroid/net/ConnectivityManager$NetworkCallback;", "setNetworkCallback", "(Landroid/net/ConnectivityManager$NetworkCallback;)V", "createAppClientArgs", "Lcom/xuehai/launcher/common/config/AppClientArgs;", "doOnMainProcess", "", "getAppConfig", "Lcom/xh/xhcore/common/config/BaseXHAppConfig;", "init", "onCreate", "Companion", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class App extends ModuleApplication {

    public static final Companion INSTANCE = new Companion(null);
    private ConnectivityManager.NetworkCallback networkCallback = new MyNetworkCallback();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/xuehai/launcher/App$Companion;", "", "()V", "getInstance", "Lcom/xuehai/launcher/App;", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final App getInstance() {
            return (App) XhApplication.getInstance();
        }
    }

    @JvmStatic
    public static final App getInstance() {
        return INSTANCE.getInstance();
    }

    @Override
    public AppClientArgs createAppClientArgs() {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = "student".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
        String lowerCase2 = "toB".toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
        String str = AppClientArgs.INSTANCE.isStudentClient(lowerCase) ? "学生端" : "教师端";
        String str2 = AppClientArgs.INSTANCE.isTV(lowerCase) ? "云盒桌面" : AppClientArgs.INSTANCE.is2C(lowerCase2) ? "响应学习派" : "智通云";
        String str3 = AppClientArgs.INSTANCE.isStudentClient(lowerCase) ? "com.xuehai.launcher" : "com.xuehai.response_launcher_teacher";
        Boolean bool = BuildConfig.USE_MDM;
        Intrinsics.checkNotNullExpressionValue(bool, "USE_MDM");
        return new AppClientArgs("CA106004", "com.xh.zhitongyunstu", "v3.123.10.20250218S", 312310L, "Production", lowerCase, lowerCase2, str, str2, str3, "智通云组件", bool.booleanValue(), Intrinsics.areEqual("com.xh.zhitongyunstu", "com.xh.zhitongyunstu") ? "zty_stu" : "zty_tea", AppClientArgs.INSTANCE.isStudentClient(lowerCase) ? "dsjiqw495soisoss" : "asdf8934589sdfsa", Intrinsics.areEqual("com.xh.zhitongyunstu", "com.xh.zhitongyunstu") ? "5ec34bbc9eecc360c02484ba" : "5ec34bc7b57f7d40cbd9ec9e");
    }

    @Override
    protected void doOnMainProcess() {
        super.doOnMainProcess();
        ResourceUpdateManager.startLooper();
        WifiCompat.listenerByConn();
        registerReceiver(new FontReceiver(), new IntentFilter("com.xh.zhitongyun.action.download_font"));
    }

    @Override
    protected BaseXHAppConfig getAppConfig() {
        BaseXHAppConfig appConfig = super.getAppConfig();
        Intrinsics.checkNotNullExpressionValue(appConfig, "super.getAppConfig()");
        appConfig.getTinkerConfig().setTinkerEnable(true);
        return appConfig;
    }

    public final ConnectivityManager.NetworkCallback getNetworkCallback() {
        return this.networkCallback;
    }

    @Override
    protected void init() {
        super.init();
        ServiceBury.BURY_LOG = true;
        CPVDManager.init(this, "CA106004");
        RxJavaPlugins.setErrorHandler(new RxJavaErrorHandler());
    }

    @Override
    public void onCreate() {
        TraceHelper.beginSection("app onCreate");
        FileCheckUtil.autoCheckXhDir$default(null, 1, null);
        super.onCreate();
        TraceHelper.endSection("app onCreate");
        EduOauth.registInstance(this, "0fd67f5b189d40b0bad2981db58ef9f8", "http://dn.yqer.cn", "1");
    }

    public final void setNetworkCallback(ConnectivityManager.NetworkCallback networkCallback) {
        Intrinsics.checkNotNullParameter(networkCallback, "<set-?>");
        this.networkCallback = networkCallback;
    }
}
