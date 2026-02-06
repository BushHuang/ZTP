package com.xuehai.launcher.common.data.entity;

public class LongForbidTime {
    private long beginTime;
    private long endTime;
    private boolean isOpen;
    private int longForbidTimeId;
    private int longForbidWhiteId;

    public long getBeginTime() {
        return this.beginTime;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public int getLongForbidTimeId() {
        return this.longForbidTimeId;
    }

    public int getLongForbidWhiteId() {
        return this.longForbidWhiteId;
    }

    public boolean isOpen() {
        return this.isOpen;
    }

    public void setBeginTime(long j) {
        this.beginTime = j;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public void setLongForbidTimeId(int i) {
        this.longForbidTimeId = i;
    }

    public void setLongForbidWhiteId(int i) {
        this.longForbidWhiteId = i;
    }

    public void setOpen(boolean z) {
        this.isOpen = z;
    }
}
