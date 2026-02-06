package com.xuehai.launcher.common.data.entity;

public class PwdChangeSwitch {
    private int forcePwdChangeSwitch;

    public PwdChangeSwitch() {
        this(0);
    }

    public PwdChangeSwitch(int i) {
        setForcePwdChangeSwitch(i);
    }

    public PwdChangeSwitch clearModifyStatus() {
        if (needModifyPassword()) {
            setForcePwdChangeSwitch(0);
        }
        return this;
    }

    public boolean forceChangePassword() {
        return this.forcePwdChangeSwitch == 2;
    }

    public int getForcePwdChangeSwitch() {
        return this.forcePwdChangeSwitch;
    }

    public boolean ignore() {
        return this.forcePwdChangeSwitch == 3;
    }

    public boolean needModifyPassword() {
        int i = this.forcePwdChangeSwitch;
        return i == 1 || i == 2;
    }

    public void setForcePwdChangeSwitch(int i) {
        this.forcePwdChangeSwitch = i;
    }
}
