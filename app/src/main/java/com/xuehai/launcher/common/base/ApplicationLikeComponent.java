package com.xuehai.launcher.common.base;

import android.content.Context;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.MdmLog;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.ext.ViewExt;
import com.xuehai.launcher.component.receiver.BatteryReceiver;
import com.xuehai.launcher.component.receiver.ScreenReceiver;
import com.xuehai.launcher.component.utils.AppUsagesManager;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.router.ApplicationLike;
import com.xuehai.provider.log.ContentProviderLog;
import com.xuehai.service.log.ServiceLog;
import com.xuehai.service.log.ServiceLogClient;
import com.zaze.utils.AppUtil;
import com.zaze.utils.log.ZLog;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J \u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/common/base/ApplicationLikeComponent;", "Lcom/xuehai/launcher/router/ApplicationLike;", "()V", "applicationLikeSet", "", "getApplicationLikeSet", "()Ljava/util/Set;", "attachBaseContext", "", "context", "Landroid/content/Context;", "onCreateOnMainProcess", "printError", "applicationLike", "message", "", "e", "", "whenOnBackground", "whenOnTop", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
final class ApplicationLikeComponent extends ApplicationLike {
    private final Set<ApplicationLike> applicationLikeSet = new HashSet();

    private final void printError(ApplicationLike applicationLike, String message, Throwable e) {
        MyLog.w("[Lc]::Error", "ApplicationLike " + applicationLike.getClass().getName() + " >> " + message + " error ", e);
    }

    @Override
    public void attachBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.attachBaseContext(context);
        LogUtils.Companion companion = LogUtils.INSTANCE;
        String name = ViewExt.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "ViewExt::class.java.name");
        companion.registerLogClass(name);
        LogUtils.Companion companion2 = LogUtils.INSTANCE;
        String name2 = TaskPlugins.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "TaskPlugins::class.java.name");
        companion2.registerLogClass(name2);
        LogUtils.Companion companion3 = LogUtils.INSTANCE;
        String name3 = MyLog.class.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "MyLog::class.java.name");
        companion3.registerLogClass(name3);
        LogUtils.Companion companion4 = LogUtils.INSTANCE;
        String name4 = MdmLog.class.getName();
        Intrinsics.checkNotNullExpressionValue(name4, "MdmLog::class.java.name");
        companion4.registerLogClass(name4);
        LogUtils.Companion companion5 = LogUtils.INSTANCE;
        String name5 = ServiceLog.class.getName();
        Intrinsics.checkNotNullExpressionValue(name5, "ServiceLog::class.java.name");
        companion5.registerLogClass(name5);
        LogUtils.Companion companion6 = LogUtils.INSTANCE;
        String name6 = ServiceLogClient.class.getName();
        Intrinsics.checkNotNullExpressionValue(name6, "ServiceLogClient::class.java.name");
        companion6.registerLogClass(name6);
        LogUtils.Companion companion7 = LogUtils.INSTANCE;
        String name7 = ContentProviderLog.class.getName();
        Intrinsics.checkNotNullExpressionValue(name7, "ContentProviderLog::class.java.name");
        companion7.registerLogClass(name7);
        ZLog.registerLogCaller(AppUtil.class.getName());
        ZLog.registerLogCaller(ApplicationUtil.class.getName());
        for (ApplicationLike applicationLike : this.applicationLikeSet) {
            try {
                applicationLike.attachBaseContext(context);
            } catch (Throwable th) {
                printError(applicationLike, "attachBaseContext", th);
            }
        }
    }

    public final Set<ApplicationLike> getApplicationLikeSet() {
        return this.applicationLikeSet;
    }

    @Override
    public void onCreateOnMainProcess() {
        AppUsagesManager.INSTANCE.monitor();
        BatteryReceiver.INSTANCE.register(getContext());
        new ScreenReceiver().register(getContext());
        TraceHelper.beginSection("onCreateOnMainProcess");
        for (ApplicationLike applicationLike : this.applicationLikeSet) {
            try {
                applicationLike.onCreateOnMainProcess();
            } catch (Throwable th) {
                printError(applicationLike, "onCreateOnMainProcess", th);
            }
        }
        TraceHelper.endSection("onCreateOnMainProcess");
    }

    @Override
    public void whenOnBackground() {
        super.whenOnBackground();
        for (ApplicationLike applicationLike : this.applicationLikeSet) {
            try {
                applicationLike.whenOnBackground();
            } catch (Throwable th) {
                printError(applicationLike, "whenOnBackground", th);
            }
        }
    }

    @Override
    public void whenOnTop() {
        super.whenOnTop();
        for (ApplicationLike applicationLike : this.applicationLikeSet) {
            try {
                applicationLike.whenOnTop();
            } catch (Throwable th) {
                printError(applicationLike, "whenOnTop", th);
            }
        }
    }
}
