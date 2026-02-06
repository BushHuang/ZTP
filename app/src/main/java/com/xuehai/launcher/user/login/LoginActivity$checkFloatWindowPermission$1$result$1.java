package com.xuehai.launcher.user.login;

import android.content.Intent;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/content/Intent;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class LoginActivity$checkFloatWindowPermission$1$result$1 extends Lambda implements Function1<Intent, Unit> {
    final CoroutineScope $$this$launch;
    final LoginActivity this$0;

    LoginActivity$checkFloatWindowPermission$1$result$1(CoroutineScope coroutineScope, LoginActivity loginActivity) {
        super(1);
        this.$$this$launch = coroutineScope;
        this.this$0 = loginActivity;
    }

    private static final void m1347invoke$lambda1(CoroutineScope coroutineScope, LoginActivity loginActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(coroutineScope, "$$this$launch");
        Intrinsics.checkNotNullParameter(loginActivity, "this$0");
        try {
            Result.Companion companion = Result.INSTANCE;
            loginActivity.appSettingsPermissionLauncher.launch(intent);
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override
    public Unit invoke(Intent intent) {
        invoke2(intent);
        return Unit.INSTANCE;
    }

    public final void invoke2(final Intent intent) {
        final CoroutineScope coroutineScope = this.$$this$launch;
        final LoginActivity loginActivity = this.this$0;
        ThreadPlugins.runInUIThread$default(new Runnable() {
            @Override
            public final void run() {
                LoginActivity$checkFloatWindowPermission$1$result$1.m1347invoke$lambda1(coroutineScope, loginActivity, intent);
            }
        }, 0L, 2, null);
    }
}
