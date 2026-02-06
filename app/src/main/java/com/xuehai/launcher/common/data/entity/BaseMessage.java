package com.xuehai.launcher.common.data.entity;

public interface BaseMessage {
    String getMessageContent();

    String getMessageId();

    String getMessagePackageName();

    long getMessageReceiveTime();

    String getMessageTitle();

    boolean isMessageRead();

    boolean isMessageValid();
}
