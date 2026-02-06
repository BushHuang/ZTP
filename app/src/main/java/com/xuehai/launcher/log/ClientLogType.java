package com.xuehai.launcher.log;

public enum ClientLogType {
    CRASH("crash", "CRASH"),
    ERROR("appError", "ERROR"),
    NET_ERROR("networkError", "ERROR"),
    UPLOAD("appUpload", "APPLOG"),
    APP_DAY_STATISTICS("dayStatistics", "0"),
    APP_BURY_STATISTICS("bury", "1"),
    APP_TIMING_LOG("appTimingLog", "appTimingLog");

    private final String type;
    private final String typeName;

    ClientLogType(String str, String str2) {
        this.typeName = str;
        this.type = str2;
    }

    public String getType() {
        return this.type;
    }

    public String getTypeName() {
        return this.typeName;
    }
}
