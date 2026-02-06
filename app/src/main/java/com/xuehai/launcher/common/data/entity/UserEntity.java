package com.xuehai.launcher.common.data.entity;

import java.util.List;

public class UserEntity {
    private Address address;
    private int enrollYear;
    private String fatherPhone;
    private int grade;
    private Long id;
    private String mobile;
    private String motherPhone;
    private List<SecurityQuestionsBean> securityQuestions;
    private int sex;
    private long userId;

    public static class SecurityQuestionsBean {
        private String sAnswer;
        private String sQuestion;

        public SecurityQuestionsBean() {
        }

        public SecurityQuestionsBean(String str, String str2) {
            this.sAnswer = str2;
            this.sQuestion = str;
        }

        public String getSAnswer() {
            return this.sAnswer;
        }

        public String getSQuestion() {
            return this.sQuestion;
        }

        public void setSAnswer(String str) {
            this.sAnswer = str;
        }

        public void setSQuestion(String str) {
            this.sQuestion = str;
        }
    }

    public UserEntity() {
    }

    public UserEntity(Long l, long j, String str, String str2, String str3, int i, int i2, int i3, Address address) {
        this.id = l;
        this.userId = j;
        this.fatherPhone = str;
        this.motherPhone = str2;
        this.mobile = str3;
        this.sex = i;
        this.grade = i2;
        this.enrollYear = i3;
        this.address = address;
    }

    public Address getAddress() {
        return this.address;
    }

    public int getEnrollYear() {
        return this.enrollYear;
    }

    public String getFatherPhone() {
        return this.fatherPhone;
    }

    public int getGrade() {
        return this.grade;
    }

    public Long getId() {
        return this.id;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getMotherPhone() {
        return this.motherPhone;
    }

    public List<SecurityQuestionsBean> getSecurityQuestions() {
        return this.securityQuestions;
    }

    public int getSex() {
        return this.sex;
    }

    public String getSexDesc() {
        int i = this.sex;
        return i == 0 ? "未知" : i == 1 ? "男" : "女";
    }

    public long getUserId() {
        return this.userId;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public void setEnrollYear(int i) {
        this.enrollYear = i;
    }

    public void setFatherPhone(String str) {
        this.fatherPhone = str;
    }

    public void setGrade(int i) {
        this.grade = i;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setMotherPhone(String str) {
        this.motherPhone = str;
    }

    public void setSecurityQuestions(List<SecurityQuestionsBean> list) {
        this.securityQuestions = list;
    }

    public void setSex(int i) {
        this.sex = i;
    }

    public void setUserId(long j) {
        this.userId = j;
    }
}
