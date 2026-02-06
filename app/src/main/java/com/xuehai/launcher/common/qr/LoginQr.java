package com.xuehai.launcher.common.qr;

import android.text.TextUtils;
import com.zaze.utils.ZStringUtil;

public class LoginQr {
    public static final String SPLIT = ":";
    private String account;
    private String code;
    private long currentId;
    private String password;

    public String getAccount() {
        return this.account;
    }

    public String getAuthCode() {
        if (TextUtils.isEmpty(this.code) || !this.code.contains(":")) {
            return null;
        }
        String[] strArrSplit = this.code.split(":");
        if (strArrSplit.length == 2 && "DEMOAUTHORIZATION".equalsIgnoreCase(strArrSplit[0])) {
            return ZStringUtil.parseString(strArrSplit[1]);
        }
        return null;
    }

    public String getCode() {
        return this.code;
    }

    public long getCurrentId() {
        return this.currentId;
    }

    public String getPassword() {
        return this.password;
    }

    public boolean isDemoMachine() {
        return !TextUtils.isEmpty(getAuthCode());
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setCurrentId(long j) {
        this.currentId = j;
    }

    public void setPassword(String str) {
        this.password = str;
    }
}
