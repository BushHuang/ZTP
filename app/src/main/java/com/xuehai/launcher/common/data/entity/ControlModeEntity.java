package com.xuehai.launcher.common.data.entity;

public class ControlModeEntity {
    private String desc;
    private int isInUse;
    private String name;
    private int planId;

    public String getDesc() {
        return this.desc;
    }

    public int getIsInUse() {
        return this.isInUse;
    }

    public String getName() {
        return this.name;
    }

    public int getPlanId() {
        return this.planId;
    }

    public boolean isUsing() {
        return this.isInUse == 1;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setIsInUse(int i) {
        this.isInUse = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPlanId(int i) {
        this.planId = i;
    }
}
