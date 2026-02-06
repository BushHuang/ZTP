package com.xuehai.launcher;

import com.xuehai.launcher.application.ApplicationLikeApp;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.control.ApplicationLikeControl;
import com.xuehai.launcher.control.ControlsHelper;
import com.xuehai.launcher.interceptor.PlatformInterceptor;
import com.xuehai.launcher.mdm.ApplicationLikeMdm;
import com.xuehai.launcher.message.ApplicationLikeMessage;
import com.xuehai.launcher.router.ApplicationLike;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.user.ApplicationLikeUser;
import com.xuehai.provider.core.CPVDManager;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/ModuleApplication;", "Lcom/xuehai/launcher/common/base/XhApplication;", "()V", "doOnMainProcess", "", "getApplications", "", "Lcom/xuehai/launcher/router/ApplicationLike;", "onCreate", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ModuleApplication extends XhApplication {
    @Override
    protected void doOnMainProcess() {
        super.doOnMainProcess();
        ControlsHelper.start();
    }

    @Override
    public Set<ApplicationLike> getApplications() {
        HashSet hashSet = new HashSet();
        hashSet.add(new ApplicationLikeApp());
        hashSet.add(new ApplicationLikeControl());
        hashSet.add(new ApplicationLikeUser());
        hashSet.add(new ApplicationLikeMdm());
        hashSet.add(new ApplicationLikeMessage());
        return hashSet;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        ZRouter.INSTANCE.registerInterceptor(new PlatformInterceptor());
        CPVDManager.setCallback(new ContentProviderReceiver());
    }
}
