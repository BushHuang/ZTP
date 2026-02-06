package com.xuehai.launcher.advert;

public enum AdvertType {
    WEB_VIEW("webview"),
    MSG("msg");

    private final String typeName;

    AdvertType(String str) {
        this.typeName = str;
    }

    public String getTypeName() {
        return this.typeName;
    }
}
