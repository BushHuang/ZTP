package com.xuehai.launcher.common.event;

public class PushMsgEvent {
    private String payload;
    private String type;

    public PushMsgEvent(String str, String str2) {
        this.type = str;
        this.payload = str2;
    }

    public String getPayload() {
        return this.payload;
    }

    public String getType() {
        return this.type;
    }

    public void setPayload(String str) {
        this.payload = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
