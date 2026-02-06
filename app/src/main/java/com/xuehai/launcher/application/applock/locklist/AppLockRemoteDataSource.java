package com.xuehai.launcher.application.applock.locklist;

import com.xuehai.launcher.application.applock.locklist.AppLockDataSource;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.zaze.utils.ZCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/application/applock/locklist/AppLockDataSource$Remote;", "()V", "reqCanUseAppLockList", "", "callback", "Lcom/zaze/utils/ZCallback;", "", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppLockRemoteDataSource extends BaseRemoteDataSource implements AppLockDataSource.Remote {
    @Override
    public void reqCanUseAppLockList(ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "请求应用锁列表");
        requestGetFul("/api/v1/appLock/support", null, callback);
    }
}
