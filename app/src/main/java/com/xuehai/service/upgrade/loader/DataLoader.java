package com.xuehai.service.upgrade.loader;

import android.app.Activity;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xuehai.service.ServerConfig;
import com.xuehai.service.upgrade.ReleaseNote;
import com.xuehai.service.upgrade.service.ReleaseNoteService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011J.\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00122\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xuehai/service/upgrade/loader/DataLoader;", "", "()V", "controlService", "Lcom/xuehai/service/upgrade/service/ReleaseNoteService;", "getLastReminderVersionCode", "", "context", "Landroid/app/Activity;", "syncRemoteData", "", "userId", "", "packageName", "", "versionCode", "callback", "Lcom/xh/xhcore/common/http/XHRequestCallBack$HttpCallBack;", "Lcom/xuehai/service/upgrade/ReleaseNote;", "updateReminded", "note", "", "business_release"}, k = 1, mv = {1, 1, 15})
public final class DataLoader {
    public static final DataLoader INSTANCE = new DataLoader();
    private static final ReleaseNoteService controlService = new ReleaseNoteService(ServerConfig.getConfig().platformServiceConfig());

    private DataLoader() {
    }

    public final int getLastReminderVersionCode(Activity context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Integer lastReminderVersionCode = controlService.getLastReminderVersionCode(context);
        Intrinsics.checkExpressionValueIsNotNull(lastReminderVersionCode, "controlService.getLastReminderVersionCode(context)");
        return lastReminderVersionCode.intValue();
    }

    public final void syncRemoteData(long userId, String packageName, int versionCode, XHRequestCallBack.HttpCallBack<ReleaseNote> callback) {
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        controlService.reqReleaseNote(Long.valueOf(userId), packageName, versionCode, callback);
    }

    public final void updateReminded(long userId, String packageName, ReleaseNote note, XHRequestCallBack.HttpCallBack<Boolean> callback) {
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        Intrinsics.checkParameterIsNotNull(note, "note");
        controlService.setNoteReminded(Long.valueOf(userId), packageName, note, callback);
    }
}
