package com.xuehai.launcher.message.push;

import android.text.TextUtils;
import com.xuehai.launcher.common.data.entity.AppNotification;

public class NotificationMessage {
    private String content;
    private int hasRead;
    private String iconUrl;
    private long notifyId;
    private String packageName;
    private String payload;
    private int resident;
    private boolean screenOn = false;
    private String title;
    private long userId;
    private String wakeUpAction;

    public String getContent() {
        return this.content;
    }

    public int getHasRead() {
        return this.hasRead;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public long getNotifyId() {
        return this.notifyId;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getPayload() {
        return this.payload;
    }

    public int getResident() {
        return this.resident;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUserId() {
        return this.userId;
    }

    public String getWakeUpAction() {
        return this.wakeUpAction;
    }

    public boolean isEffective() {
        return (TextUtils.isEmpty(this.packageName) || TextUtils.isEmpty(this.title)) ? false : true;
    }

    public boolean isScreenOn() {
        return this.screenOn;
    }

    public boolean needWakeUp() {
        return (TextUtils.isEmpty(this.packageName) || TextUtils.isEmpty(this.wakeUpAction)) ? false : true;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setHasRead(int i) {
        this.hasRead = i;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setNotifyId(long j) {
        this.notifyId = j;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setPayload(String str) {
        this.payload = str;
    }

    public void setResident(int i) {
        this.resident = i;
    }

    public void setScreenOn(boolean z) {
        this.screenOn = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public void setWakeUpAction(String str) {
        this.wakeUpAction = str;
    }

    public String toString() {
        return "NotificationMessage{iconUrl='" + this.iconUrl + "', notifyId=" + this.notifyId + ", title='" + this.title + "', content='" + this.content + "', packageName='" + this.packageName + "', resident=" + this.resident + ", hasRead=" + this.hasRead + ", payload='" + this.payload + "', screenOn=" + this.screenOn + ", wakeUpAction='" + this.wakeUpAction + "', userId=" + this.userId + '}';
    }

    public AppNotification transform() {
        AppNotification appNotification = new AppNotification();
        appNotification.setIconUrl(this.iconUrl);
        appNotification.setNotifyId(this.notifyId);
        appNotification.setTitle(this.title);
        appNotification.setContent(this.content);
        appNotification.setPackageName(this.packageName);
        appNotification.setResident(this.resident);
        appNotification.setHasRead(this.hasRead);
        appNotification.setPayload(this.payload);
        appNotification.setUserId(this.userId);
        return appNotification;
    }
}
