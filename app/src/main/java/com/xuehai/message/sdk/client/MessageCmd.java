package com.xuehai.message.sdk.client;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xuehai/message/sdk/client/MessageCmd;", "", "()V", "AUTHORIZATION_CMD", "", "AUTHORIZATION_FB_CMD", "ECHO_CMD", "ERROR_FB_CMD", "HEART_BEAT_CMD", "MESSAGE_CMD", "MESSAGE_FB_CMD", "PULL_CMD", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class MessageCmd {
    public static final byte AUTHORIZATION_CMD = 2;
    public static final byte AUTHORIZATION_FB_CMD = -126;
    public static final byte ECHO_CMD = 50;
    public static final byte ERROR_FB_CMD = -117;
    public static final byte HEART_BEAT_CMD = 1;
    public static final MessageCmd INSTANCE = new MessageCmd();
    public static final byte MESSAGE_CMD = 3;
    public static final byte MESSAGE_FB_CMD = -125;
    public static final byte PULL_CMD = 5;

    private MessageCmd() {
    }
}
