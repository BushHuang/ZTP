package com.xuehai.message.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class PushSharedPrefUtil {
    public static final String LATELY_END_TIME = "lately_end_time";
    public static final String LATELY_START_TIME = "lately_start_time";
    private static final String NAME_PRE = "xh_push_sp_";
    private static final String SP_APP_ID = "sp_app_id";
    private static final String SP_APP_SECRET = "sp_app_secret";
    private static final String SP_CLIENT_ID = "sp_client_id";
    private static String SP_NAME = "xh_push_sp_";
    private static final String SP_SCHOOL_ID = "sp_school_id";
    private static final String SP_USER_INTENT_SERVICE = "sp_user_intent_service";
    private static final String SP_USER_SERVICE = "sp_user_service";

    public static <T> T get(Context context, String str, T t) {
        if (context != null && str != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(SP_NAME, 0);
            if (t instanceof String) {
                return (T) sharedPreferences.getString(str, (String) t);
            }
            if (t instanceof Integer) {
                return (T) new Integer(sharedPreferences.getInt(str, ((Integer) t).intValue()));
            }
            if (t instanceof Boolean) {
                return (T) new Boolean(sharedPreferences.getBoolean(str, ((Boolean) t).booleanValue()));
            }
            if (t instanceof Float) {
                return (T) new Float(sharedPreferences.getFloat(str, ((Float) t).floatValue()));
            }
            if (t instanceof Long) {
                return (T) new Long(sharedPreferences.getLong(str, ((Long) t).longValue()));
            }
        }
        return t;
    }

    public static String getAppId(Context context) {
        return (String) get(context, "sp_app_id", "");
    }

    public static String getAppSecret(Context context) {
        return (String) get(context, "sp_app_secret", "");
    }

    public static String getClientId(Context context) {
        return (String) get(context, "sp_client_id", "");
    }

    public static String getIntentService(Context context) {
        return (String) get(context, "sp_user_intent_service", "");
    }

    public static String getPushService(Context context) {
        return (String) get(context, "sp_user_service", "");
    }

    public static String getSchoolId(Context context) {
        return (String) get(context, "sp_school_id", "");
    }

    public static void init(String str) {
        SP_NAME = "xh_push_sp_" + str;
    }

    public static <T> void put(Context context, String str, T t) {
        if (context == null || str == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(SP_NAME, 0).edit();
        if (t instanceof String) {
            editorEdit.putString(str, (String) t);
        } else if (t instanceof Integer) {
            editorEdit.putInt(str, ((Integer) t).intValue());
        } else if (t instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) t).booleanValue());
        } else if (t instanceof Float) {
            editorEdit.putFloat(str, ((Float) t).floatValue());
        } else if (t instanceof Long) {
            editorEdit.putLong(str, ((Long) t).longValue());
        }
        editorEdit.apply();
    }

    public static void saveAppId(Context context, String str) {
        put(context, "sp_app_id", str);
    }

    public static void saveAppSecret(Context context, String str) {
        put(context, "sp_app_secret", str);
    }

    public static void saveClientId(Context context, String str) {
        put(context, "sp_client_id", str);
    }

    public static void saveIntentService(Context context, String str) {
        put(context, "sp_user_intent_service", str);
    }

    public static void savePushService(Context context, String str) {
        put(context, "sp_user_service", str);
    }

    public static void saveSchoolId(Context context, String str) {
        put(context, "sp_school_id", str);
    }
}
