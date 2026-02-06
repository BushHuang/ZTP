package com.xuehai.launcher.mdm.data;

import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.entity.DeviceStatus;
import com.xuehai.launcher.mdm.data.MdmDataSource;
import com.xuehai.provider.utils.JsonUtil;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/mdm/data/MdmRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/mdm/data/MdmDataSource$Remote;", "()V", "checkBrushCode", "Lcom/xuehai/launcher/common/http/LResponse;", "code", "", "getSecretKeyLocalSpecial", "Lio/reactivex/Observable;", "originalKey", "reportDeviceStatus", "deviceStatusReport", "Lcom/xuehai/launcher/data/entity/DeviceStatus$Report;", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MdmRemoteDataSource extends BaseRemoteDataSource implements MdmDataSource.Remote {
    @Override
    public LResponse checkBrushCode(String code) throws JSONException {
        Intrinsics.checkNotNullParameter(code, "code");
        MyLog.i("[Lc]::Http", "校验code");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", code);
            jSONObject.put("deviceId", XhApplication.getInstance().getDeviceId());
        } catch (Exception e) {
            e.printStackTrace();
        }
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v2/pub/platform/brushCode", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(jsonObject)");
        return requestWithRestfulSync(builderUrl$default.patch(lRequestBodyCreate).build());
    }

    @Override
    public Observable<LResponse> getSecretKeyLocalSpecial(String originalKey) {
        Intrinsics.checkNotNullParameter(originalKey, "originalKey");
        HashMap map = new HashMap();
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        map.put("deviceId", deviceId);
        return requestWithRestfulByRx(new LRequest.Builder().header("original-key", originalKey).url(url() + "/api/v1/pub/platform/secretKey/localSpecial", map).saveError(false).build());
    }

    @Override
    public Observable<LResponse> reportDeviceStatus(DeviceStatus.Report deviceStatusReport) {
        Intrinsics.checkNotNullParameter(deviceStatusReport, "deviceStatusReport");
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/monitor/device/report", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(JsonUtil.objToJson(deviceStatusReport));
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(JsonUtil.objToJson(deviceStatusReport))");
        return requestWithRestfulByRx(builderUrl$default.post(lRequestBodyCreate).build());
    }
}
