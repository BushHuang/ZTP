package com.xuehai.service.upgrade.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.xh.request.XHRequestOkHttpProxy;
import com.xh.xhcore.common.util.XmJsonUtil;
import com.xuehai.service.BaseService;
import com.xuehai.service.ServiceConfig;
import com.xuehai.service.ServiceError;
import com.xuehai.service.ServiceStatus;
import com.xuehai.service.ServiceUrl;
import com.xuehai.service.upgrade.ReleaseNote;
import com.xuehai.service.utils.ServiceUtil;
import java.util.Collections;

public class ReleaseNoteService extends BaseService {
    private static final String PREF_KEY = "last_reminder_version";
    private static final String PREF_NAME = "release.reminder";
    private static final String TAG = "ReleaseNoteService";
    private SharedPreferences sharedPreferences;

    public ReleaseNoteService(ServiceConfig serviceConfig) {
        super(serviceConfig);
        updateServiceStatus(new ServiceStatus(0, getServiceType(), true, ""));
    }

    public static void resetData(Context context) {
        context.getSharedPreferences("release.reminder", 0).edit().remove("last_reminder_version").commit();
    }

    private void updateReminderVersion(Integer num) {
        Log.i("ReleaseNoteService", String.format("更新下应用更新说明版本! : %d", num));
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("last_reminder_version", num.intValue()).commit();
        }
    }

    public Integer getLastReminderVersionCode(Context context) {
        if (this.sharedPreferences == null) {
            this.sharedPreferences = context.getSharedPreferences("release.reminder", 0);
        }
        return Integer.valueOf(this.sharedPreferences.getInt("last_reminder_version", 0));
    }

    public void reqReleaseNote(Long l, String str, final int i, final XHRequestCallBack.HttpCallBack<ReleaseNote> httpCallBack) {
        final ServiceUrl serviceUrl = getServiceUrl(0);
        String strBuildGetRequest = ServiceUtil.buildGetRequest(serviceUrl.getMicroUrl("/api/v1/pub/distribution/apps/" + str + "/versions/" + i + "/check"), Collections.singletonMap("userId", String.valueOf(l)));
        if (!TextUtils.isEmpty(strBuildGetRequest)) {
            ((XHRequestOkHttpProxy) get(strBuildGetRequest).setCallback(new XHRequestCallBack.HttpCallBack<String>() {
                @Override
                public void failed(int i2, String str2) {
                    Log.e("ReleaseNoteService", "加载应用更新说明失败!" + str2 + " - " + i2);
                    serviceUrl.nextMicro();
                    XHRequestCallBack.HttpCallBack httpCallBack2 = httpCallBack;
                    if (httpCallBack2 != null) {
                        httpCallBack2.failed(i2, str2);
                    }
                }

                @Override
                public void success(String str2) {
                    Log.i("ReleaseNoteService", "加载应用更新说明数据 : " + str2);
                    ReleaseNote releaseNote = (ReleaseNote) XmJsonUtil.parseJson(str2, ReleaseNote.class);
                    if (releaseNote == null) {
                        Log.e("ReleaseNoteService", "应用更新说明数据解析失败!");
                        XHRequestCallBack.HttpCallBack httpCallBack2 = httpCallBack;
                        if (httpCallBack2 != null) {
                            httpCallBack2.failed(-1, "应用更新说明解析失败");
                            return;
                        }
                        return;
                    }
                    releaseNote.setVersionCode(i);
                    if (!releaseNote.shouldRemind()) {
                        ReleaseNoteService.this.updateReminderVersion(Integer.valueOf(i));
                    }
                    XHRequestCallBack.HttpCallBack httpCallBack3 = httpCallBack;
                    if (httpCallBack3 != null) {
                        httpCallBack3.success(releaseNote);
                    }
                }
            })).request();
        } else if (httpCallBack != null) {
            httpCallBack.failed(ServiceError.NO_SERVER_URL.getErrorCode(), ServiceError.NO_SERVER_URL.getErrorMsg());
        }
    }

    public void setNoteReminded(Long l, String str, ReleaseNote releaseNote, final XHRequestCallBack.HttpCallBack<Boolean> httpCallBack) {
        updateReminderVersion(Integer.valueOf(releaseNote.getVersionCode()));
        final ServiceUrl serviceUrl = getServiceUrl(0);
        String strBuildGetRequest = ServiceUtil.buildGetRequest(serviceUrl.getMicroUrl("/api/v1/pub/distribution/apps/" + str + "/versions/" + releaseNote.getVersionCode() + "/read"), Collections.singletonMap("userId", String.valueOf(l)));
        if (!TextUtils.isEmpty(strBuildGetRequest)) {
            ((XHRequestOkHttpProxy) ((XHRequestOkHttpProxy) request(strBuildGetRequest).setMethod("PUT")).setCallback(new XHRequestCallBack.HttpCallBack<String>() {
                @Override
                public void failed(int i, String str2) {
                    Log.e("ReleaseNoteService", "设置应用更新说明已读失败!" + str2 + " - " + i);
                    serviceUrl.nextMicro();
                    XHRequestCallBack.HttpCallBack httpCallBack2 = httpCallBack;
                    if (httpCallBack2 != null) {
                        httpCallBack2.failed(i, str2);
                    }
                }

                @Override
                public void success(String str2) {
                    Log.i("ReleaseNoteService", "设置应用更新说明已读成功");
                    XHRequestCallBack.HttpCallBack httpCallBack2 = httpCallBack;
                    if (httpCallBack2 != null) {
                        httpCallBack2.success(true);
                    }
                }
            })).request();
        } else if (httpCallBack != null) {
            httpCallBack.failed(ServiceError.NO_SERVER_URL.getErrorCode(), ServiceError.NO_SERVER_URL.getErrorMsg());
        }
    }
}
