package com.xh.module.taskrewardstu.manager;

import android.content.Context;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.response.libcommon.extension.ToastExtendKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\u0004J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ \u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\b\u001a\u00020\u0006J \u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\b\u001a\u00020\u0006J\"\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u0006H\u0002J$\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u001cH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xh/module/taskrewardstu/manager/TaskRewardWXShareManager;", "", "()V", "api", "Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "appId", "", "buildTransaction", "type", "getApi", "init", "", "context", "Landroid/content/Context;", "isSupportTimeLine", "", "sendReq", "req", "Lcom/tencent/mm/opensdk/modelbase/BaseReq;", "shareTest", "shareToMoments", "msg", "Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;", "shareToSession", "showTipDialog", "confirm", "useWX", "block", "Lkotlin/Function1;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardWXShareManager {
    public static final String APP_ID_PLATFORM = "wx6c685295cb1e1527";

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<TaskRewardWXShareManager> instance$delegate = LazyKt.lazy(new Function0<TaskRewardWXShareManager>() {
        @Override
        public final TaskRewardWXShareManager invoke() {
            return new TaskRewardWXShareManager(null);
        }
    });
    private IWXAPI api;
    private String appId;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/xh/module/taskrewardstu/manager/TaskRewardWXShareManager$Companion;", "", "()V", "APP_ID_PLATFORM", "", "instance", "Lcom/xh/module/taskrewardstu/manager/TaskRewardWXShareManager;", "getInstance", "()Lcom/xh/module/taskrewardstu/manager/TaskRewardWXShareManager;", "instance$delegate", "Lkotlin/Lazy;", "get", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final TaskRewardWXShareManager getInstance() {
            return (TaskRewardWXShareManager) TaskRewardWXShareManager.instance$delegate.getValue();
        }

        @JvmStatic
        public final TaskRewardWXShareManager get() {
            return getInstance();
        }
    }

    private TaskRewardWXShareManager() {
    }

    public TaskRewardWXShareManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final String buildTransaction(String type) {
        return type == null ? String.valueOf(System.currentTimeMillis()) : Intrinsics.stringPlus(type, Long.valueOf(System.currentTimeMillis()));
    }

    @JvmStatic
    public static final TaskRewardWXShareManager get() {
        return INSTANCE.get();
    }

    public static void shareToMoments$default(TaskRewardWXShareManager taskRewardWXShareManager, Context context, WXMediaMessage wXMediaMessage, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "webpage";
        }
        taskRewardWXShareManager.shareToMoments(context, wXMediaMessage, str);
    }

    public static void shareToSession$default(TaskRewardWXShareManager taskRewardWXShareManager, Context context, WXMediaMessage wXMediaMessage, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "webpage";
        }
        taskRewardWXShareManager.shareToSession(context, wXMediaMessage, str);
    }

    private final void showTipDialog(Context context, String msg, String confirm) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Dialogs.showTipDialog(context, msg, confirm);
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    static void showTipDialog$default(TaskRewardWXShareManager taskRewardWXShareManager, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "知道了";
        }
        taskRewardWXShareManager.showTipDialog(context, str, str2);
    }

    private final void useWX(Context context, Function1<? super IWXAPI, Unit> block) {
        IWXAPI iwxapi = this.api;
        if (iwxapi == null) {
            ToastExtendKt.toast$default("暂不支持分享", false, 1, (Object) null);
        } else if (iwxapi.isWXAppInstalled()) {
            block.invoke(iwxapi);
        } else {
            showTipDialog$default(this, context, "你尚未安装微信，请联系家长在应用市场内为你安装", null, 4, null);
        }
    }

    public final IWXAPI getApi() {
        return this.api;
    }

    public final void init(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, appId, true);
        this.api = iwxapiCreateWXAPI;
        if (iwxapiCreateWXAPI == null) {
            return;
        }
        iwxapiCreateWXAPI.registerApp(appId);
    }

    public final boolean isSupportTimeLine() {
        IWXAPI iwxapi = this.api;
        return iwxapi != null && iwxapi.getWXAppSupportAPI() >= 553779201;
    }

    public final void sendReq(BaseReq req) {
        Intrinsics.checkNotNullParameter(req, "req");
        IWXAPI iwxapi = this.api;
        if ((iwxapi == null || iwxapi.sendReq(req)) ? false : true) {
            ToastExtendKt.toast$default("分享失败", false, 1, (Object) null);
        }
    }

    public final void shareTest(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = "https://www.baidu.com/s?wd=%E4%B8%AD%E5%9B%BD%E5%A4%8F%E7%B2%AE%E5%AE%9E%E7%8E%B0%E5%A2%9E%E4%BA%A7%E4%B8%B0%E6%94%B6&sa=fyb_n_homepage&rsv_dl=fyb_n_homepage&from=super&cl=3&tn=baidutop10&fr=top1000&rsv_idx=2&hisfilter=1";
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
        wXMediaMessage.title = "网页标题";
        wXMediaMessage.description = "网页描述";
        shareToSession(context, wXMediaMessage, "webpage");
    }

    public final void shareToMoments(Context context, final WXMediaMessage msg, final String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(type, "type");
        useWX(context, new Function1<IWXAPI, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(IWXAPI iwxapi) {
                invoke2(iwxapi);
                return Unit.INSTANCE;
            }

            public final void invoke2(IWXAPI iwxapi) {
                Intrinsics.checkNotNullParameter(iwxapi, "it");
                if (!TaskRewardWXShareManager.this.isSupportTimeLine()) {
                    ToastExtendKt.toast$default("微信版本过低，无法分享到朋友圈，请升级版本", false, 1, (Object) null);
                    return;
                }
                SendMessageToWX.Req req = new SendMessageToWX.Req();
                req.transaction = TaskRewardWXShareManager.this.buildTransaction(type);
                req.message = msg;
                req.scene = 1;
                TaskRewardWXShareManager.this.sendReq(req);
            }
        });
    }

    public final void shareToSession(Context context, final WXMediaMessage msg, final String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(type, "type");
        useWX(context, new Function1<IWXAPI, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(IWXAPI iwxapi) {
                invoke2(iwxapi);
                return Unit.INSTANCE;
            }

            public final void invoke2(IWXAPI iwxapi) {
                Intrinsics.checkNotNullParameter(iwxapi, "it");
                SendMessageToWX.Req req = new SendMessageToWX.Req();
                req.transaction = TaskRewardWXShareManager.this.buildTransaction(type);
                req.message = msg;
                req.scene = 0;
                TaskRewardWXShareManager.this.sendReq(req);
            }
        });
    }
}
