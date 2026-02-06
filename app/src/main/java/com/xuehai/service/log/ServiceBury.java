package com.xuehai.service.log;

import android.text.TextUtils;
import android.util.Log;
import com.xh.logutils.LogManager;
import com.xh.xhcore.common.statistic.BuryEvent;
import com.xh.xhcore.common.statistic.DataCollectionUtil;
import com.xuehai.service.ServiceStatus;
import com.xuehai.service.utils.ServiceUtil;
import org.json.JSONException;
import org.json.JSONObject;

public class ServiceBury {
    public static boolean BURY_LOG = false;
    private static final String TAG = "ServiceBury";

    private static String buildKeyValue(String str, String str2) {
        return str + "=" + str2 + "\n";
    }

    public static void buryFileServiceCheckTime(long j) throws JSONException {
        if (BURY_LOG) {
            BuryEvent buryEvent = new BuryEvent();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("checkDuration", j);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            buryEvent.setData(jSONObject.toString());
            buryEvent.setType(2036);
            buryEvent.setName("10065");
            DataCollectionUtil.setBury(buryEvent);
        }
    }

    public static void logServiceStatus(String str, ServiceStatus serviceStatus) {
        Log.i("ServiceBury", String.format("%s: %s(%s) >> %s", str, serviceStatus.getServerType(), Integer.valueOf(serviceStatus.getClassId()), Boolean.valueOf(serviceStatus.isEnable())));
    }

    public static void saveBoxError(String str, String str2) {
        if (!BURY_LOG || TextUtils.isEmpty(str2)) {
            return;
        }
        LogManager.getInstance().uploadLog(buildKeyValue("SSID", ServiceUtil.getSSID()) + buildKeyValue("url", str) + buildKeyValue("errorMessage", str2));
    }
}
