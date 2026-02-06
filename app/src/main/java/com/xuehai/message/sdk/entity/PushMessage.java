package com.xuehai.message.sdk.entity;

import java.io.Serializable;

public class PushMessage implements Serializable {
    private String appId;
    private String clientId;
    private String msgId;
    private String msgType;
    private String payload;
    private int style;
    private String subAppId;
    private String subMsgType;
    private String userId;

    public String getAppId() {
        return this.appId;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public String getMsgType() {
        return this.msgType;
    }

    public String getPayload() {
        return this.payload;
    }

    public int getStyle() {
        return this.style;
    }

    public String getSubAppId() {
        return this.subAppId;
    }

    public String getSubMsgType() {
        return this.subMsgType;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setMsgId(String str) {
        this.msgId = str;
    }

    public void setMsgType(String str) {
        this.msgType = str;
    }

    public void setPayload(String str) {
        this.payload = str;
    }

    public void setStyle(int i) {
        this.style = i;
    }

    public void setSubAppId(String str) {
        this.subAppId = str;
    }

    public void setSubMsgType(String str) {
        this.subMsgType = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }
}
