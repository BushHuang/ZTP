package com.xuehai.message.utils;

import com.xuehai.message.sdk.entity.BuryType;
import org.json.JSONException;
import org.json.JSONObject;

public class BuryUtils {
    public static void setBury(BuryType buryType) {
        setBury(buryType, null);
    }

    public static void setBury(BuryType buryType, String str) {
    }

    public static void setBuryAddReason(BuryType buryType, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reason", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        setBury(buryType, jSONObject.toString());
    }

    public static void setBuryStartService(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", j);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        setBury(BuryType.PUSH_SERVICE_START, jSONObject.toString());
    }
}
