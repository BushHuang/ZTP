package com.xuehai.service.file.dispatch;

import com.google.gson.reflect.TypeToken;
import com.xuehai.service.AddressLoader;
import com.xuehai.service.ServiceAddress;
import com.xuehai.service.log.ServiceLog;
import com.xuehai.service.utils.ConfigLoader;
import com.xuehai.service.utils.ServiceJsonUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DispatchFileAddressLoader extends AddressLoader {
    public static final String ACTION_AUTO_CHECK = "com.xuehai.service.box.auto_check";
    public static final String ACTION_FORCE_CHECK = "com.xuehai.service.box.force_check";
    private static final Map<String, List<ServiceAddress>> SERVICE_ADDRESSES = new HashMap();
    private static final Map<String, Integer> SERVICE_POSITIONS = new ConcurrentHashMap();
    public static final String TAG = "DispatchFileAddressLoader";

    public static void clearUrl() {
        synchronized (SERVICE_ADDRESSES) {
            ServiceLog.i("DispatchFileAddressLoader", "清理所有缓存的URL");
            SERVICE_ADDRESSES.clear();
            SERVICE_POSITIONS.clear();
        }
    }

    private String createKey(int i, String str) {
        return i + "_" + str;
    }

    private int getPosition(String str) {
        Integer num = SERVICE_POSITIONS.get(str);
        if (num == null) {
            num = 0;
        }
        return num.intValue();
    }

    @Override
    public String getDomainOrIp(int i, String str) {
        synchronized (SERVICE_ADDRESSES) {
            String strCreateKey = createKey(i, str);
            List<ServiceAddress> list = SERVICE_ADDRESSES.get(strCreateKey);
            int position = getPosition(strCreateKey);
            if (list == null || list.size() <= position) {
                return null;
            }
            return formatUrl(list.get(position).getIp());
        }
    }

    @Override
    public String getMicroUrl(int i, String str) {
        synchronized (SERVICE_ADDRESSES) {
            String strCreateKey = createKey(i, str);
            List<ServiceAddress> list = SERVICE_ADDRESSES.get(strCreateKey);
            int position = getPosition(strCreateKey);
            if (list == null || list.size() <= position) {
                return null;
            }
            return formatUrl(list.get(position).getUrl());
        }
    }

    @Override
    public void loadServiceAddresses(int i, String str) {
        synchronized (SERVICE_ADDRESSES) {
            List<ServiceAddress> jsonToList = ServiceJsonUtil.parseJsonToList(ConfigLoader.loadConfig(i, str).getProperty("serviceAddresses"), new TypeToken<List<ServiceAddress>>() {
            }.getType());
            String strCreateKey = createKey(i, str);
            if (jsonToList != null) {
                SERVICE_ADDRESSES.put(strCreateKey, jsonToList);
            } else {
                SERVICE_ADDRESSES.remove(strCreateKey);
            }
        }
    }

    @Override
    public boolean nextMicro(int i, String str) {
        synchronized (SERVICE_ADDRESSES) {
            String strCreateKey = createKey(i, str);
            List<ServiceAddress> list = SERVICE_ADDRESSES.get(strCreateKey);
            int position = getPosition(strCreateKey);
            if (list != null && !list.isEmpty() && list.size() > position) {
                SERVICE_POSITIONS.put(strCreateKey, Integer.valueOf(position + 1));
                return true;
            }
            SERVICE_POSITIONS.put(strCreateKey, 0);
            return false;
        }
    }

    @Override
    public void updateServiceAddresses(int i, String str, List<ServiceAddress> list) throws Throwable {
        ConfigLoader.loadConfig(i, str).setProperty("serviceAddresses", ServiceJsonUtil.objToJson(list));
    }
}
