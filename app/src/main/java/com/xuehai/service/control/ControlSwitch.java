package com.xuehai.service.control;

@Deprecated
public class ControlSwitch {
    private boolean isLongTime;
    private boolean isNightForbid;
    private boolean isScene;

    public boolean isLongTime() {
        return this.isLongTime;
    }

    public boolean isNightForbid() {
        return this.isNightForbid;
    }

    public boolean isScene() {
        return this.isScene;
    }

    public ControlSwitch setLongTime(boolean z) {
        this.isLongTime = z;
        return this;
    }

    public ControlSwitch setNightForbid(boolean z) {
        this.isNightForbid = z;
        return this;
    }

    public ControlSwitch setScene(boolean z) {
        this.isScene = z;
        return this;
    }
}
