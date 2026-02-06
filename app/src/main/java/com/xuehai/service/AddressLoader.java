package com.xuehai.service;

import android.text.TextUtils;
import com.xh.xhcore.common.http.BaseMicroServer;
import com.xh.xhcore.common.http.XHMicroServerV2;
import com.xh.xhcore.common.http.XHMicroServerV3;
import com.xuehai.service.log.ServiceLog;
import java.util.List;

public class AddressLoader {
    public static final String TAG = "AddressLoader";

    private BaseMicroServer.ServerUrlUnify getServiceUrl(int i, String str) {
        return i > 0 ? XHMicroServerV3.getInstance().getServerUrl(str, i) : XHMicroServerV2.getInstance().getServerUrl(str);
    }

    protected String formatUrl(String str) {
        if (TextUtils.isEmpty(str) || str.toLowerCase().startsWith("http")) {
            return str;
        }
        return "http://" + str;
    }

    public String getDomainOrIp(int i, String str) {
        return formatUrl(getServiceUrl(i, str).getDomainOrIp());
    }

    public String getMicroUrl(int i, String str) {
        String url = getServiceUrl(i, str).getUrl();
        if (!TextUtils.isEmpty(url)) {
            return formatUrl(url);
        }
        ServiceLog.e("ServiceUrl", "获取服务地址为空");
        return null;
    }

    public void loadServiceAddresses(int i, String str) {
    }

    public boolean nextMicro(int i, String str) {
        return getServiceUrl(i, str).nextMicro();
    }

    public void updateServiceAddresses(int i, String str, List<ServiceAddress> list) {
    }
}
