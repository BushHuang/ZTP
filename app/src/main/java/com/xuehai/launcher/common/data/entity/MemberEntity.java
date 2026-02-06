package com.xuehai.launcher.common.data.entity;

import org.json.JSONObject;

public class MemberEntity {
    private long classId;
    private Long id;
    private long userId;
    private String userName;

    public MemberEntity() {
    }

    public MemberEntity(Long l, long j, long j2, String str) {
        this.id = l;
        this.classId = j;
        this.userId = j2;
        this.userName = str;
    }

    public long getClassId() {
        return this.classId;
    }

    public Long getId() {
        return this.id;
    }

    public long getUserId() {
        return this.userId;
    }

    public String getUserName() {
        return this.userName;
    }

    public void parseJson(JSONObject jSONObject) {
        setUserId(jSONObject.optLong("userId"));
        setUserName(jSONObject.optString("userName"));
    }

    public void setClassId(long j) {
        this.classId = j;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public void setUserName(String str) {
        this.userName = str;
    }
}
