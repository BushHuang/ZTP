package com.xuehai.launcher.data;

public class CountDown {
    private Integer countDownDay;
    private boolean enabled;
    private String examDate;
    private String examName;
    private int examType;
    private long id;
    private boolean personalSwitchEnabled;

    public Integer getCountDownDay() {
        return this.countDownDay;
    }

    public String getExamDate() {
        return this.examDate;
    }

    public String getExamName() {
        return this.examName;
    }

    public int getExamType() {
        return this.examType;
    }

    public long getId() {
        return this.id;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isPersonalSwitchEnabled() {
        return this.personalSwitchEnabled;
    }

    public void setCountDownDay(Integer num) {
        this.countDownDay = num;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setExamDate(String str) {
        this.examDate = str;
    }

    public void setExamName(String str) {
        this.examName = str;
    }

    public void setExamType(int i) {
        this.examType = i;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setPersonalSwitchEnabled(boolean z) {
        this.personalSwitchEnabled = z;
    }
}
