package com.xuehai.launcher.loginsdk;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.xuehai.launcher.common.model.LoginSdkModel;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0002\u000b\fB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/loginsdk/TYLogin;", "", "()V", "callback", "Lcom/xuehai/launcher/common/model/LoginSdkModel$OnTYLoginCallback;", "loginReceiver", "Lcom/xuehai/launcher/loginsdk/TYLogin$LoginReceiver;", "startLogin", "", "activity", "Landroid/app/Activity;", "Companion", "LoginReceiver", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TYLogin {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<TYLogin> instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<TYLogin>() {
        @Override
        public final TYLogin invoke() {
            return new TYLogin();
        }
    });
    private LoginSdkModel.OnTYLoginCallback callback;
    private final LoginReceiver loginReceiver = new LoginReceiver();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/loginsdk/TYLogin$Companion;", "", "()V", "instance", "Lcom/xuehai/launcher/loginsdk/TYLogin;", "getInstance", "()Lcom/xuehai/launcher/loginsdk/TYLogin;", "instance$delegate", "Lkotlin/Lazy;", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TYLogin getInstance() {
            return (TYLogin) TYLogin.instance$delegate.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/loginsdk/TYLogin$LoginReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class LoginReceiver extends BroadcastReceiver {
        @Override
        public void onReceive(Context context, Intent intent) {
            String stringExtra = intent != null ? intent.getStringExtra("code") : null;
            String stringExtra2 = intent != null ? intent.getStringExtra("state") : null;
            LoginSdkModel.OnTYLoginCallback onTYLoginCallback = TYLogin.INSTANCE.getInstance().callback;
            if (onTYLoginCallback != null) {
                onTYLoginCallback.onSuccess(stringExtra, stringExtra2);
            }
            if (context != null) {
                context.unregisterReceiver(this);
            }
        }
    }

    public final void startLogin(Activity activity, LoginSdkModel.OnTYLoginCallback callback) {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (activity != null) {
                activity.unregisterReceiver(this.loginReceiver);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1512constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        this.callback = callback;
        if (activity != null) {
            activity.registerReceiver(this.loginReceiver, new IntentFilter("ACTION_LOGIN_TY_COMPLETE"));
        }
        Postcard postcardBuild = ZRouter.build("/ty/webview");
        Bundle bundle = new Bundle();
        bundle.putInt("source", 1);
        postcardBuild.setExtras(bundle);
        Postcard.navigate$default(postcardBuild, null, 0, null, 7, null);
    }
}
