package com.xuehai.launcher.log;

import android.text.TextUtils;
import android.util.Base64;
import com.xh.xhcore.common.util.XHFileUtil;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.RequestHelper;
import com.xuehai.launcher.common.poll.PollInterfaceManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.cache.UrlCache;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.zaze.utils.EncryptionUtil;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.cache.GzipUtil;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/log/LogUpload;", "", "()V", "uploadBuryToBigData", "", "filePath", "", "uploadLogToKibana", "", "packageName", "type", "module-log_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LogUpload {
    public static final LogUpload INSTANCE = new LogUpload();

    private LogUpload() {
    }

    public final boolean uploadBuryToBigData(String filePath) throws JSONException, IOException {
        String bigDataUrl;
        String str;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!Permission.checkPermission(512L)) {
            MyLog.w("[Lc]::Log", "拒绝客户端日志上传操作,没有权限!(" + filePath + ')');
            return false;
        }
        if (!NetworkUtil.getNetworkType(BaseApplication.INSTANCE.getInstance()).getIsAvailable()) {
            MyLog.w("[Lc]::Log", "中断客户端日志上传操作,当前没有可用网络");
            return false;
        }
        if (PollInterfaceManager.isIntercept(PollInterfaceManager.InterfaceName.BURY_UPLOAD)) {
            return false;
        }
        byte[] bytes = FileUtil.readBytes(new FileInputStream(filePath));
        if (bytes != null) {
            if (!(bytes.length == 0)) {
                MyLog.i("[Lc]::Log", "上传日志: " + filePath);
                JSONObject jSONObject = new JSONObject();
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    jSONObject.put("appId", "clientPlatform");
                    jSONObject.put("topic", "app_duration");
                    jSONObject.put("ts", jCurrentTimeMillis);
                    String strEncrypt = LogCompress.encrypt(Base64.encode(GzipUtil.compress(bytes), 2), "111111");
                    jSONObject.put("content", strEncrypt);
                    jSONObject.put("sign", EncryptionUtil.getMD5("clientPlatformapp_duration" + strEncrypt + jCurrentTimeMillis + "111111"));
                    bigDataUrl = UrlCache.INSTANCE.getBigDataUrl();
                    str = bigDataUrl;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (str == null || str.length() == 0) {
                    return false;
                }
                LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), bigDataUrl + "/api/v1/userTrackDataReceiver/collect", null, 2, null);
                LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
                Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(bodyJson)");
                if (!RequestHelper.requestWithRestfulSync(builderUrl$default.post(lRequestBodyCreate).saveError(false).needLog(false).build()).isSuccessful()) {
                    PollInterfaceManager.requestFail(PollInterfaceManager.InterfaceName.BURY_UPLOAD);
                    return false;
                }
                PollInterfaceManager.requestSuccess(PollInterfaceManager.InterfaceName.BURY_UPLOAD);
                XHFileUtil.deleteFile(filePath);
                return true;
            }
        }
        MyLog.w("[Lc]::Log", "日志内容为空, 不上传。" + filePath);
        XHFileUtil.deleteFile(filePath);
        return false;
    }

    public final void uploadLogToKibana(String packageName, final String filePath, String type) throws JSONException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Permission.checkPermission(512L)) {
            MyLog.w("[Lc]::Log", "拒绝客户端日志上传操作,没有权限!(" + filePath + ')');
            return;
        }
        if (!NetworkUtil.getNetworkType(BaseApplication.INSTANCE.getInstance()).getIsAvailable()) {
            MyLog.w("[Lc]::Log", "中断客户端日志上传操作,当前没有可用网络");
            return;
        }
        if (PollInterfaceManager.isIntercept(PollInterfaceManager.InterfaceName.ERROR_UPLOAD)) {
            return;
        }
        String file2String = XHFileUtil.readFile2String(filePath, "utf-8");
        if (TextUtils.isEmpty(file2String)) {
            MyLog.w("[Lc]::Log", "日志内容为空, 不上传。" + filePath);
            XHFileUtil.deleteFile(filePath);
            return;
        }
        MyLog.i("[Lc]::Log", "上传本地日志到kibana");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("logContent", file2String);
            jSONObject.put("packageName", packageName);
            jSONObject.put("type", type);
        } catch (Exception e) {
            e.printStackTrace();
        }
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        if (TextUtils.isEmpty(deviceId)) {
            deviceId = "unknown";
        }
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), UrlCache.INSTANCE.getKibanaServerUrl() + "/api/v3/users/" + SessionData.getUserId() + "/devices/" + deviceId + "/logs", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(jsonObject)");
        RequestHelper.requestWithRestful(builderUrl$default.post(lRequestBodyCreate).saveError(false).needLog(false).needGzip(true).build(), new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                MyLog.w("[Lc]::Log", "上传日志到kibana失败(" + filePath + ")(" + errorMsg + ')');
                PollInterfaceManager.requestFail(PollInterfaceManager.InterfaceName.ERROR_UPLOAD);
            }

            @Override
            public void onNext(String result) {
                MyLog.i("[Lc]::Log", "上传日志到kibana成功,删除日志(" + filePath + ')');
                PollInterfaceManager.requestSuccess(PollInterfaceManager.InterfaceName.ERROR_UPLOAD);
                XHFileUtil.deleteFile(filePath);
            }
        });
    }
}
