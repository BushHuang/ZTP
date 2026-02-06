package com.xuehai.launcher.message;

import android.view.View;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class ApplicationLikeMessage$getDebug$1$4 extends Lambda implements Function1<View, Unit> {
    final ApplicationLikeMessage this$0;

    ApplicationLikeMessage$getDebug$1$4(ApplicationLikeMessage applicationLikeMessage) {
        super(1);
        this.this$0 = applicationLikeMessage;
    }

    private static final void m1060invoke$lambda0(ApplicationLikeMessage applicationLikeMessage, AppInfo appInfo) {
        Intrinsics.checkNotNullParameter(applicationLikeMessage, "this$0");
        Intrinsics.checkNotNullParameter(appInfo, "$app");
        for (int i = 1; i < 11; i++) {
            AppNotification appNotification = new AppNotification();
            appNotification.setId(null);
            appNotification.setNotifyId(applicationLikeMessage.getNotifyId());
            appNotification.setPackageName(appInfo.getPackageName());
            appNotification.setTitle("测试标题: " + appInfo.getShowAppName());
            appNotification.setContent("测试内容: " + appInfo.getShowAppName());
            appNotification.setIconUrl("https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/SB201001/misback/icon/20200722/b00bba33521eed4aafb704d16a1a90d3.png");
            appNotification.setPayload("payload");
            appNotification.setResident(0);
            appNotification.setHasRead(0);
            appNotification.setTime(System.currentTimeMillis());
            appNotification.setCount(2L);
            ModelFactory.getNotificationModel().save(appNotification);
        }
    }

    @Override
    public Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    public final void invoke2(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final AppInfo appInfo = new AppInfo();
        appInfo.setPackageName(view.getContext().getPackageName());
        appInfo.setAppName("智通云");
        final ApplicationLikeMessage applicationLikeMessage = this.this$0;
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                ApplicationLikeMessage$getDebug$1$4.m1060invoke$lambda0(applicationLikeMessage, appInfo);
            }
        });
    }
}
