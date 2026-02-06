package com.xuehai.launcher.assist;

import org.json.JSONObject;

public class AssistNotify {
    private String assistId;
    private String deviceId;
    private int hidden;
    private String operate;
    private long userId;

    public static AssistNotify parseJsonObject(JSONObject jSONObject) {
        AssistNotify assistNotify = new AssistNotify();
        assistNotify.setAssistId(jSONObject.optString("id", ""));
        assistNotify.setHidden(jSONObject.optInt("hidden", 0));
        assistNotify.setOperate("ENTRY");
        return assistNotify;
    }

    public String getAssistId() {
        return this.assistId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getHidden() {
        return this.hidden;
    }

    public String getOperate() {
        return this.operate;
    }

    public long getUserId() {
        return this.userId;
    }

    public boolean isHidden() {
        return this.hidden != 0;
    }

    public void setAssistId(String str) {
        this.assistId = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setHidden(int i) {
        this.hidden = i;
    }

    public void setOperate(String str) {
        this.operate = str;
    }

    public void setUserId(long j) {
        this.userId = j;
    }
}
