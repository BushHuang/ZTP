package com.xuehai.launcher.common.data.entity;

import android.text.TextUtils;
import java.io.Serializable;

public class AppNotification implements Serializable, BaseMessage {
    private static final long serialVersionUID = -3643141360328841463L;
    private String content;
    private long count;
    private int hasRead;
    private String iconUrl;
    private Long id;
    private long notifyId;
    private String packageName;
    private String payload;
    private int resident;
    private long time;
    private String title;
    private long userId;

    public AppNotification() {
    }

    public AppNotification(Long l, String str, long j, String str2, String str3, String str4, int i, int i2, String str5, long j2, long j3, long j4) {
        this.id = l;
        this.iconUrl = str;
        this.notifyId = j;
        this.title = str2;
        this.content = str3;
        this.packageName = str4;
        this.resident = i;
        this.hasRead = i2;
        this.payload = str5;
        this.userId = j2;
        this.time = j3;
        this.count = j4;
    }

    public String getContent() {
        return this.content;
    }

    public long getCount() {
        return this.count;
    }

    public int getHasRead() {
        return this.hasRead;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public Long getId() {
        return this.id;
    }

    @Override
    public String getMessageContent() {
        return this.content;
    }

    @Override
    public String getMessageId() {
        return String.valueOf(this.notifyId);
    }

    @Override
    public String getMessagePackageName() {
        return this.packageName;
    }

    @Override
    public long getMessageReceiveTime() {
        return this.time;
    }

    @Override
    public String getMessageTitle() {
        return this.title;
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

    public long getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUserId() {
        return this.userId;
    }

    public boolean isEffective() {
        return (TextUtils.isEmpty(this.packageName) || TextUtils.isEmpty(this.title)) ? false : true;
    }

    @Override
    public boolean isMessageRead() {
        return this.hasRead == 1;
    }

    @Override
    public boolean isMessageValid() {
        return true;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCount(long j) {
        this.count = j;
    }

    public void setHasRead(int i) {
        this.hasRead = i;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setMessageRead() {
        this.hasRead = 1;
        this.count = 0L;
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

    public void setTime(long j) {
        this.time = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public String toString() {
        return "AppNotification{id=" + this.id + ", iconUrl='" + this.iconUrl + "', notifyId=" + this.notifyId + ", title='" + this.title + "', content='" + this.content + "', packageName='" + this.packageName + "', resident=" + this.resident + ", hasRead=" + this.hasRead + ", payload='" + this.payload + "', userId=" + this.userId + ", time=" + this.time + ", count=" + this.count + '}';
    }
}
