package com.xuehai.launcher.common.event;

import android.text.TextUtils;
import java.util.List;

public class ForgetPwdEvent {
    private String account;
    private int nextStep;
    private String phone;
    private List<String> questionList;
    private int type;
    private String verifyCode;

    public static class Step {
        public static final int INPUT_ACCOUNT = 0;
        public static final int SET_NEW_PASSWORD = 3;
        public static final int VERIFY_PHONE = 2;
        public static final int VERIFY_SECURITY_QUESTION = 1;
    }

    public static class Type {
        public static final int BY_PARENT_PHONE = 2;
        public static final int BY_PHONE = 1;
        public static final int BY_QUESTION = 0;
    }

    public ForgetPwdEvent() {
    }

    public ForgetPwdEvent(int i) {
        this.nextStep = i;
    }

    public ForgetPwdEvent(int i, String str) {
        this.nextStep = i;
        this.account = str;
    }

    public ForgetPwdEvent(int i, String str, List<String> list) {
        this.nextStep = i;
        this.account = str;
        this.questionList = list;
    }

    public ForgetPwdEvent copy(ForgetPwdEvent forgetPwdEvent) {
        if (!TextUtils.isEmpty(forgetPwdEvent.getAccount())) {
            this.account = forgetPwdEvent.getAccount();
        }
        if (!TextUtils.isEmpty(forgetPwdEvent.getPhone())) {
            this.phone = forgetPwdEvent.getPhone();
        }
        if (!TextUtils.isEmpty(forgetPwdEvent.getVerifyCode())) {
            this.verifyCode = forgetPwdEvent.getVerifyCode();
        }
        if (forgetPwdEvent.getQuestionList() != null) {
            this.questionList = forgetPwdEvent.getQuestionList();
        }
        return this;
    }

    public String getAccount() {
        return this.account;
    }

    public int getNextStep() {
        return this.nextStep;
    }

    public String getPhone() {
        return this.phone;
    }

    public List<String> getQuestionList() {
        return this.questionList;
    }

    public int getType() {
        return this.type;
    }

    public String getVerifyCode() {
        return this.verifyCode;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setNextStep(int i) {
        this.nextStep = i;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setQuestionList(List<String> list) {
        this.questionList = list;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setVerifyCode(String str) {
        this.verifyCode = str;
    }
}
