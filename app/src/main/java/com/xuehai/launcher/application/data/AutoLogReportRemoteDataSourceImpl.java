package com.xuehai.launcher.application.data;

import com.xh.xhcore.common.util.JsonUtil;
import com.xuehai.launcher.application.data.AutoLogReportDataSource;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.data.entity.SubmitUploadLogDetailsData;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/application/data/AutoLogReportRemoteDataSourceImpl;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/application/data/AutoLogReportDataSource$Remote;", "()V", "getAutoLogReportInfo", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "submitAutoLogReportInfo", "bean", "Lcom/xuehai/launcher/common/data/entity/SubmitUploadLogDetailsData;", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AutoLogReportRemoteDataSourceImpl extends BaseRemoteDataSource implements AutoLogReportDataSource.Remote {
    @Override
    public Observable<LResponse> getAutoLogReportInfo() {
        String str = url() + "/api/v1/pub/platform/schedule/uploadLog";
        HashMap map = new HashMap();
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        map.put("deviceId", deviceId);
        return requestWithRestfulByRx(new LRequest.Builder().url(str, map).get().saveError(false).build());
    }

    @Override
    public Observable<LResponse> submitAutoLogReportInfo(SubmitUploadLogDetailsData bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        String jsonString = JsonUtil.toJsonString(bean);
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/platform/schedule/uploadLog", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jsonString);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(strJson)");
        return requestWithRestfulByRx(builderUrl$default.put(lRequestBodyCreate).saveError(false).build());
    }
}
