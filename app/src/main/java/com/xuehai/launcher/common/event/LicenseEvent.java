package com.xuehai.launcher.common.event;

public class LicenseEvent {
    boolean isSuccess;

    public LicenseEvent(boolean z) {
        this.isSuccess = z;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public void setSuccess(boolean z) {
        this.isSuccess = z;
    }
}
