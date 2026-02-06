package com.xuehai.launcher.user.password;

import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0006R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/user/password/ForgotPasswordViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "account", "", "getAccount", "()Ljava/lang/String;", "setAccount", "(Ljava/lang/String;)V", "accountEnable", "", "getAccountEnable", "()Z", "setAccountEnable", "(Z)V", "initAccount", "", "inputAccountFinish", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ForgotPasswordViewModel extends AbsAndroidViewModel {
    private String account;
    private boolean accountEnable;

    public ForgotPasswordViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.account = "";
    }

    public final String getAccount() {
        return this.account;
    }

    public final boolean getAccountEnable() {
        return this.accountEnable;
    }

    public final void initAccount(String account) {
        this.accountEnable = TextUtils.isEmpty(account);
        if (account == null) {
            account = "";
        }
        this.account = account;
    }

    public final void inputAccountFinish(String account) {
        Intrinsics.checkNotNullParameter(account, "account");
        this.account = account;
        if (SessionData.isStudentLauncher()) {
            SingleLiveEvent<Postcard> postcard = getPostcard();
            Postcard postcardBuild = ZRouter.build("/user/password/modifyByQuestion");
            Bundle bundle = new Bundle();
            bundle.putString("account", account);
            postcardBuild.setExtras(bundle);
            LiveDataExtKt.set(postcard, postcardBuild);
            LiveDataExtKt.action(getFinish());
            return;
        }
        SingleLiveEvent<Postcard> postcard2 = getPostcard();
        Postcard postcardBuild2 = ZRouter.build("/user/password/modifyByPhone");
        Bundle bundle2 = new Bundle();
        bundle2.putString("account", account);
        postcardBuild2.setExtras(bundle2);
        LiveDataExtKt.set(postcard2, postcardBuild2);
        LiveDataExtKt.action(getFinish());
    }

    public final void setAccount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.account = str;
    }

    public final void setAccountEnable(boolean z) {
        this.accountEnable = z;
    }
}
