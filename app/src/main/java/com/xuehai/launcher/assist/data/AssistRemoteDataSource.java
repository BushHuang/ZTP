package com.xuehai.launcher.assist.data;

import android.text.TextUtils;
import com.xuehai.launcher.assist.data.AssistDataSource;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.common.data.entity.AssistTaskResult;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import java.util.HashMap;

public class AssistRemoteDataSource extends BaseRemoteDataSource implements AssistDataSource.Remote {
    @Override
    public void requestAssist(ZCallback<String> zCallback) {
        MyLog.i("[Lc]::Http", "获取发布的协助");
        String deviceId = XhApplication.getInstance().getDeviceId();
        if (!TextUtils.isEmpty(deviceId)) {
            requestWithRestful(new LRequest.Builder().url(ZStringUtil.format("%s/api/v1/users/%s/devices/%s/assists", url(), Long.valueOf(SessionData.getUserId()), deviceId)).saveError(false).build(), zCallback);
        } else {
            zCallback.onError(ErrorCode.ERROR_DEVICE_ID_EMPTY.getCode(), ErrorCode.ERROR_DEVICE_ID_EMPTY.getMsg());
            zCallback.onCompleted();
        }
    }

    @Override
    public void requestAssistTask(String str, ZCallback<String> zCallback) {
        if (TextUtils.isEmpty(str)) {
            zCallback.onError(-1, "协助id不存在");
            zCallback.onCompleted();
            return;
        }
        String deviceId = XhApplication.getInstance().getDeviceId();
        if (TextUtils.isEmpty(deviceId)) {
            zCallback.onError(ErrorCode.ERROR_DEVICE_ID_EMPTY.getCode(), ErrorCode.ERROR_DEVICE_ID_EMPTY.getMsg());
            zCallback.onCompleted();
        } else {
            MyLog.i("[Lc]::Http", "请求获取协助任务");
            requestWithRestful(new LRequest.Builder().url(ZStringUtil.format("%s/api/v1/users/%s/devices/%s/assists/%s/tasks", url(), Long.valueOf(SessionData.getUserId()), deviceId, str)).saveError(false).build(), zCallback);
        }
    }

    @Override
    public void sendAssistHeart(String str, ZCallback<String> zCallback) {
        if (TextUtils.isEmpty(str)) {
            zCallback.onError(-1, "协助id不存在");
            zCallback.onCompleted();
            return;
        }
        MyLog.i("[Lc]::Http", "发送协助心跳");
        String deviceId = XhApplication.getInstance().getDeviceId();
        if (TextUtils.isEmpty(deviceId)) {
            zCallback.onError(ErrorCode.ERROR_DEVICE_ID_EMPTY.getCode(), ErrorCode.ERROR_DEVICE_ID_EMPTY.getMsg());
            zCallback.onCompleted();
        } else {
            HashMap map = new HashMap();
            map.put("deviceId", deviceId);
            requestWithRestful(new LRequest.Builder().url(ZStringUtil.format("%s/api/v1/assists/%s/active", url(), str), map).put(null).saveError(false).build(), zCallback);
        }
    }

    @Override
    public void upAssistResult(AssistTaskResult assistTaskResult, ZCallback<String> zCallback) {
        MyLog.i("[Lc]::Http", "上传协助结果");
        String deviceId = XhApplication.getInstance().getDeviceId();
        if (!TextUtils.isEmpty(deviceId)) {
            requestWithRestful(new LRequest.Builder().url(ZStringUtil.format("%s/api/v1/users/%s/devices/%s/assist/result", url(), Long.valueOf(SessionData.getUserId()), deviceId)).post(LRequestBody.create(JsonUtil.objToJson(assistTaskResult))).saveError(false).build(), zCallback);
        } else {
            zCallback.onError(ErrorCode.ERROR_DEVICE_ID_EMPTY.getCode(), ErrorCode.ERROR_DEVICE_ID_EMPTY.getMsg());
            zCallback.onCompleted();
        }
    }
}
