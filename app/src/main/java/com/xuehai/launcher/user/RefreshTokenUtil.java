package com.xuehai.launcher.user;

import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.event.TokenRefreshEvent;
import com.xuehai.launcher.common.model.AccountModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/user/RefreshTokenUtil;", "", "()V", "checkTokenRefresh", "", "isForce", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RefreshTokenUtil {
    public static final RefreshTokenUtil INSTANCE = new RefreshTokenUtil();

    private RefreshTokenUtil() {
    }

    public static void checkTokenRefresh$default(RefreshTokenUtil refreshTokenUtil, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        refreshTokenUtil.checkTokenRefresh(z);
    }

    public final void checkTokenRefresh(boolean isForce) {
        MyLog.d("[Lc]::Debug", "检查token是否需要刷新");
        if (SessionData.isLogin()) {
            Account accountReloadAccountInfo = SessionData.reloadAccountInfo();
            if (isForce || accountReloadAccountInfo.needRefreshToken()) {
                accountReloadAccountInfo.setTokenRefreshCount(accountReloadAccountInfo.getTokenRefreshCount() + 1);
                AccountModel accountModel = ModelFactory.getAccountModel();
                accountModel.saveLatelyAccount(accountReloadAccountInfo);
                MyLog.d("[Lc]::Debug", "请求刷新token");
                String refreshToken = accountReloadAccountInfo.getRefreshToken();
                Intrinsics.checkNotNullExpressionValue(refreshToken, "accountInfo.refreshToken");
                accountModel.refreshToken(refreshToken).subscribe(new MyObserver<Account>() {
                    @Override
                    public void onNext(Account result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        EventBus.getDefault().post(new TokenRefreshEvent());
                    }
                });
            }
        }
    }
}
