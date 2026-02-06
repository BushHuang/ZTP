package com.xuehai.launcher.common.http;

import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.ZStringUtil;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class LRequestHeader {
    private static DefaultBuilder defaultBuilder;
    public Map<String, Object> headers;

    public interface DefaultBuilder {
        Map<String, Object> getDefaultHeaderMap();
    }

    public LRequestHeader() {
        DefaultBuilder defaultBuilder2 = defaultBuilder;
        if (defaultBuilder2 != null) {
            this.headers = defaultBuilder2.getDefaultHeaderMap();
        }
    }

    public static void setDefaultBuilder(DefaultBuilder defaultBuilder2) {
        defaultBuilder = defaultBuilder2;
    }

    public LRequestHeader header(String str, String str2) {
        try {
            this.headers.put(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public LRequestHeader headers(Map<String, Object> map) {
        this.headers = map;
        return this;
    }

    public void log() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : this.headers.keySet()) {
                jSONObject.put(str, this.headers.get(str));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        MyLog.d("[Lc]::Http", ZStringUtil.format("jsonHeadLines = %s", jSONObject));
    }
}
