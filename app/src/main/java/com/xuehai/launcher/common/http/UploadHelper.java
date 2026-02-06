package com.xuehai.launcher.common.http;

import android.text.TextUtils;
import android.util.LruCache;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.xh.config.AllowUploadNetworkError;
import com.xh.xhcore.common.http.strategy.xh.upload.XHUploadOkHttpProxy;
import com.xh.xhcore.common.http.strategy.xh.upload.XHUploadProxy;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.EncryptionUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.date.DateUtil;
import java.io.File;
import java.util.Arrays;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

public class UploadHelper {
    private static final LruCache<String, String> UPLOAD_HISTORY = new LruCache<>(30);

    public static int upload(String str, String str2, String str3, ZCallback<String> zCallback, boolean z) {
        return upload(str, str2, str3, zCallback, z, true);
    }

    public static int upload(String str, String str2, String str3, final ZCallback<String> zCallback, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("Folder", ZStringUtil.format("%s/%s", str3, DateUtil.timeMillisToString(DayUtils.floorToDayStart(System.currentTimeMillis()), "yyyyMMdd", TimeZone.getDefault())));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        try {
            new JSONObject().put("headList", jSONObject.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        MyLog.i("[Lc]::Http", ZStringUtil.format("上传 url : %s, filePath : %s", str, str2));
        File file = new File(str2);
        if (!file.exists()) {
            if (zCallback != null) {
                zCallback.onError(-1, "需要上传的文件不存在！！");
                zCallback.onCompleted();
            }
            return -1;
        }
        if (file.length() <= 0) {
            if (zCallback != null) {
                zCallback.onError(-1, "不支持上传空文件！！");
                zCallback.onCompleted();
            }
            return -1;
        }
        if (file.isDirectory()) {
            if (zCallback != null) {
                zCallback.onError(-1, "不支持上传文件夹！！");
                zCallback.onCompleted();
            }
            return -1;
        }
        final String str4 = str2 + EncryptionUtil.getMD5(file);
        String str5 = UPLOAD_HISTORY.get(str4);
        if (TextUtils.isEmpty(str5)) {
            ((XHUploadOkHttpProxy) ((XHUploadOkHttpProxy) ((XHUploadOkHttpProxy) XHUploadProxy.createOkHttp().setAliyunExtraPath(Arrays.asList(str3, DateUtil.timeMillisToString(DayUtils.floorToDayStart(System.currentTimeMillis()), "yyyyMMdd", TimeZone.getDefault()))).tag((Class<? super Class>) AllowUploadNetworkError.class, (Class) new AllowUploadNetworkError(z2))).setLocalPath(str2).setUrl(str)).setCallback(new XHRequestCallBack.XHUploadCallBack() {
                @Override
                public void failed(final int i, final String str6) {
                    MyLog.w("[Lc]::Error", i + "上传失败" + str6);
                    ThreadPlugins.runInUIThread(new Runnable() {
                        @Override
                        public void run() {
                            if (zCallback != null) {
                                zCallback.onError(i, str6);
                            }
                        }
                    }, 0L);
                }

                @Override
                public void success(int i, String str6) {
                    MyLog.i("[Lc]::Debug", "文件上传成功");
                    UploadHelper.UPLOAD_HISTORY.put(str4, str6);
                    ZCallback zCallback2 = zCallback;
                    if (zCallback2 != null) {
                        zCallback2.onNext(zCallback2.preNext(str6));
                    }
                }
            })).request();
            return 0;
        }
        MyLog.i("[Lc]::Debug", "文件已上传,直接返回地址: " + str5);
        if (zCallback != null) {
            zCallback.onNext(zCallback.preNext(str5));
            zCallback.onCompleted();
        }
        return 0;
    }

    public static void uploadBury(String str, ZCallback<String> zCallback) throws JSONException {
        uploadToLogService(str, "bury", zCallback, false);
    }

    public static void uploadFileLogService(String str, ZCallback<String> zCallback) throws JSONException {
        uploadToLogService(str, "launcher", zCallback);
    }

    private static void uploadToLogService(String str, String str2, ZCallback<String> zCallback) throws JSONException {
        uploadToLogService(str, str2, zCallback, true);
    }

    private static void uploadToLogService(String str, String str2, final ZCallback<String> zCallback, boolean z) throws JSONException {
        MyLog.i("[Lc]::Http", "上传到文件服务器");
        upload("http://filesoss.yunzuoye.net/XHFileServer/file/upload/" + ClientConfig.INSTANCE.getAppCode(), str, str2, new ZCallback<String>() {
            @Override
            public void onCompleted() {
                ZCallback zCallback2 = zCallback;
                if (zCallback2 != null) {
                    zCallback2.onCompleted();
                }
            }

            @Override
            public void onError(int i, String str3) {
                ZCallback zCallback2 = zCallback;
                if (zCallback2 != null) {
                    zCallback2.onError(i, str3);
                }
            }

            @Override
            public void onNext(String str3) {
                ZCallback zCallback2 = zCallback;
                if (zCallback2 != null) {
                    zCallback2.onNext(str3);
                }
            }

            @Override
            public String preNext(String str3) {
                MyLog.i("[Lc]::Debug", str3);
                ZCallback zCallback2 = zCallback;
                return zCallback2 != null ? (String) zCallback2.preNext(str3) : str3;
            }
        }, false, z);
    }
}
