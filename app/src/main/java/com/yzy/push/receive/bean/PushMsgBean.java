package com.yzy.push.receive.bean;

import java.io.Serializable;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u000eR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\u001a\u0010%\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001c\u0010(\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\bR\u001e\u0010+\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/yzy/push/receive/bean/PushMsgBean;", "Ljava/io/Serializable;", "()V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "hasRead", "", "getHasRead", "()Ljava/lang/Integer;", "setHasRead", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "iconUrl", "getIconUrl", "setIconUrl", "msgType", "getMsgType", "setMsgType", "notifyId", "", "getNotifyId", "()J", "setNotifyId", "(J)V", "packageName", "getPackageName", "setPackageName", "resident", "getResident", "setResident", "selfMsg", "getSelfMsg", "setSelfMsg", "time", "getTime", "setTime", "title", "getTitle", "setTitle", "userId", "getUserId", "()Ljava/lang/Long;", "setUserId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "yzy_push_rceive.kotlin_module"}, k = 1, mv = {1, 4, 1})
public final class PushMsgBean implements Serializable {
    private String content;
    private Integer hasRead;
    private String iconUrl;
    private String msgType;
    private long notifyId;
    private String packageName;
    private Integer resident;
    private String selfMsg;
    private long time;
    private String title;
    private Long userId;

    public final String getContent() {
        return this.content;
    }

    public final Integer getHasRead() {
        return this.hasRead;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getMsgType() {
        return this.msgType;
    }

    public final long getNotifyId() {
        return this.notifyId;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Integer getResident() {
        return this.resident;
    }

    public final String getSelfMsg() {
        return this.selfMsg;
    }

    public final long getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setHasRead(Integer num) {
        this.hasRead = num;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setMsgType(String str) {
        this.msgType = str;
    }

    public final void setNotifyId(long j) {
        this.notifyId = j;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setResident(Integer num) {
        this.resident = num;
    }

    public final void setSelfMsg(String str) {
        this.selfMsg = str;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUserId(Long l) {
        this.userId = l;
    }
}
