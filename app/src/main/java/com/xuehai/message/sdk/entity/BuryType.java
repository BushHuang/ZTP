package com.xuehai.message.sdk.entity;

public enum BuryType {
    INIT_PUSH(2101, "初始化推送"),
    PUSH_SERVICE_START(2102, "推送服务开启"),
    HTTP_REQUEST_FAIL(2103, "http请求失败"),
    SOCKET_CONNECTION_SUCCESS(2101, "连接socket成功"),
    SOCKET_CONNECTION_FAIL(2104, "连接socket失败"),
    REPLY_MESSAGE_SUCCESS(2101, "消息回执成功"),
    REPLY_MESSAGE_FAIL(2105, "消息回执失败"),
    DISCARD_MESSAGE(2106, "消息推送解析失败");

    private String name;
    private int type;

    BuryType(int i, String str) {
        this.type = i;
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public int getType() {
        return this.type;
    }
}
