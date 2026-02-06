package com.xuehai.launcher.common.data.entity;

public class StudentGraduatedToken {
    private String devToken;
    private int disableType;

    public String getDevToken() {
        return this.devToken;
    }

    public int getDisableType() {
        return this.disableType;
    }

    public boolean isStudentGraduated() {
        return this.disableType == 2;
    }

    public void setDevToken(String str) {
        this.devToken = str;
    }

    public void setDisableType(int i) {
        this.disableType = i;
    }
}
