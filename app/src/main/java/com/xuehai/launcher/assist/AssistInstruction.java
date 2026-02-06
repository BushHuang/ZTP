package com.xuehai.launcher.assist;

public class AssistInstruction {
    private String assistId;
    private String deviceId;
    private String instruction;
    private int step;
    private String taskId;
    private long userId;

    public String getAssistId() {
        return this.assistId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getInstruction() {
        return this.instruction;
    }

    public int getStep() {
        return this.step;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public long getUserId() {
        return this.userId;
    }

    public void setAssistId(String str) {
        this.assistId = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setInstruction(String str) {
        this.instruction = str;
    }

    public void setStep(int i) {
        this.step = i;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setUserId(long j) {
        this.userId = j;
    }
}
