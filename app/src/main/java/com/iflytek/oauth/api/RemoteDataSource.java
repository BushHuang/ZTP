package com.iflytek.oauth.api;

import android.content.Context;
import com.iflytek.oauth.IRequestListener;
import com.iflytek.oauth.utils.DeviceUtil;
import java.util.HashMap;

public class RemoteDataSource {
    public static void getUserIdByTGT(Context context, String str, String str2, IRequestListener iRequestListener) {
        HashMap map = new HashMap();
        map.put("appkey", str);
        map.put("tgt", str2);
        map.put("mac", DeviceUtil.getWifiMac(context));
        map.put("deviceId", DeviceUtil.getUniqueDeviceId(context));
        map.put("client", "app");
        new VolleyHelper().requetGet(context, "/sso-oauth/client/validateTgt", map, iRequestListener);
    }

    public static void logout(Context context, String str, IRequestListener iRequestListener) {
        HashMap map = new HashMap();
        map.put("tgt", str);
        new VolleyHelper().requetPost(context, "/sso-oauth/client/logout", map, iRequestListener);
    }

    public static void refreshTicketGrantingTicket(Context context, String str, String str2, String str3, IRequestListener iRequestListener) {
        HashMap map = new HashMap();
        map.put("tgt", str2);
        map.put("client", "app");
        map.put("mac", DeviceUtil.getWifiMac(context));
        map.put("deviceId", DeviceUtil.getUniqueDeviceId(context));
        new VolleyHelper().requetPost(context, "/sso-oauth/client/refreshTgt", map, iRequestListener);
    }
}
