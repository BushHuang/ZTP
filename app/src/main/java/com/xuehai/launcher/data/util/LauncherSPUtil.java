package com.xuehai.launcher.data.util;

import android.text.TextUtils;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.data.cache.CacheManager;
import com.xuehai.launcher.data.cache.SessionData;
import com.zaze.utils.SharedPrefUtil;

public class LauncherSPUtil {
    private static final String LAUNCHER_NEW_APP = "launcher_new_app_";

    private static String clientIdKey() {
        return "launcher_push_client_id_" + SessionData.getUserId();
    }

    public static boolean contains(String str) {
        return getSharedPreferencesUtil().contains(str);
    }

    public static <T> T get(String str, T t) {
        try {
            return (T) getSharedPreferencesUtil().get(str, t);
        } catch (Exception unused) {
            return t;
        }
    }

    public static long getCheckAutoLogUploadTime() {
        return ((Long) get("check_auto_log_upload_time", 0L)).longValue();
    }

    public static long getCheckUpdateTime() {
        return ((Long) get("check_update_time", 0L)).longValue();
    }

    public static Long getLatelyUseDate() {
        return (Long) get("lately_use_date", 0L);
    }

    public static String getLocationInfo() {
        return (String) get("location_info", "");
    }

    public static long getRemoteMessageListVersion() {
        return ((Long) get("message_list_remote_version", 0L)).longValue();
    }

    public static SharedPrefUtil getSharedPreferencesUtil() {
        return SharePreferencesUtil.getSharedPrefUtil();
    }

    public static long getStatisticsAppFileCountTime() {
        return ((Long) get("statistics_app_file_count_time", 0L)).longValue();
    }

    public static long getStatisticsLogUploadTime() {
        return ((Long) get("statistics_log_upload_time", 0L)).longValue();
    }

    public static long getUpdateTimeByKey(String str) {
        return ((Long) get(str + "_update_time", 0L)).longValue();
    }

    public static boolean isCheckFloatWindowPermissionState() {
        return ((Boolean) get("check_float_window_permission", false)).booleanValue();
    }

    public static boolean isClientChanged(String str) {
        return !TextUtils.equals(str, (CharSequence) get(clientIdKey(), ""));
    }

    public static boolean isNewApp(String str) {
        String cache = CacheManager.getCache("launcher_new_app_" + str);
        if (!TextUtils.isEmpty(cache)) {
            return Boolean.parseBoolean(cache);
        }
        return ((Boolean) get("launcher_new_app_" + str, false)).booleanValue();
    }

    public static boolean isRegister() {
        return !XHStringUtil.isEmpty((CharSequence) get(registerKey(), ""));
    }

    public static void put(String str, Object obj) {
        if (obj != null) {
            getSharedPreferencesUtil().apply(str, obj);
        }
    }

    public static void putCheckFloatWindowPermissionState(boolean z) {
        put("check_float_window_permission", Boolean.valueOf(z));
    }

    public static void putRemoteMessageListVersion(long j) {
        put("message_list_remote_version", Long.valueOf(j));
    }

    private static String registerKey() {
        return "launcher_register_device_" + XhApplication.getInstance().getDeviceId();
    }

    public static void setCheckAutoLogUploadTime() {
        put("check_auto_log_upload_time", Long.valueOf(System.currentTimeMillis()));
    }

    public static void setCheckUpdateTime() {
        put("check_update_time", Long.valueOf(System.currentTimeMillis()));
    }

    public static void setLatelyUseDate(Long l) {
        put("lately_use_date", l);
    }

    public static void setLocationInfo(String str) {
        put("location_info", str);
    }

    public static void setStatisticsAppFileCountTime(long j) {
        put("statistics_app_file_count_time", Long.valueOf(j));
    }

    public static void setStatisticsLogUploadTime(long j) {
        put("statistics_log_upload_time", Long.valueOf(j));
    }

    public static void setUpdateTimeByKey(String str) {
        put(str + "_update_time", Long.valueOf(System.currentTimeMillis()));
    }

    public static void toRegister() {
        put(registerKey(), String.valueOf(SessionData.getUserId()));
    }

    public static void updateClientId(String str) {
        put(clientIdKey(), str);
    }

    public static void updateNewAppStatus(String str, boolean z) {
        CacheManager.saveCache("launcher_new_app_" + str, String.valueOf(z));
        put("launcher_new_app_" + str, Boolean.valueOf(z));
    }
}
