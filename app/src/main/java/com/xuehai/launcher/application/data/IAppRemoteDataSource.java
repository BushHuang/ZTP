package com.xuehai.launcher.application.data;

import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import com.xuehai.launcher.common.data.entity.AppUpdateStatus;
import com.xuehai.launcher.common.data.entity.HotfixLocalInfos;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.util.AppSignatureInfo;
import com.xuehai.launcher.db.room.entities.UserInfo;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.List;

public interface IAppRemoteDataSource {
    Observable<LResponse> reqAppModulePermission(long j);

    Observable<LResponse> reqCheckAppSign(long j, List<AppSignatureInfo> list);

    Observable<LResponse> reqPatchInfos(HotfixLocalInfos hotfixLocalInfos);

    Observable<LResponse> reqUnshelveAppList();

    void reqUpdateInfo(String str, int i, ZCallback<String> zCallback);

    LResponse requestUserAppList(UserInfo userInfo, long j, long j2);

    void uploadAppInstallResult(List<AppInstalledStatus> list, ZCallback<String> zCallback);

    void uploadAppUpdateResult(List<AppUpdateStatus> list, ZCallback<String> zCallback);
}
