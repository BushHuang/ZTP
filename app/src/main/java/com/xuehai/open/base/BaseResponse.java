package com.xuehai.open.base;

import android.os.Bundle;

public abstract class BaseResponse {
    public int errorCode;
    public String errorStr;
    public String packageName;
    public String transaction;

    public interface ErrorCode {
        public static final int OK = 0;
        public static final int SENT_FAILED = -1;
        public static final int UN_SUPPORT = -3;
        public static final int USER_CANCEL = -2;
    }

    public void fromBundle(Bundle bundle) {
        this.errorCode = bundle.getInt("_xh_base_resp_errorCode");
        this.errorStr = bundle.getString("_xh_base_resp_errorStr");
        this.transaction = bundle.getString("_xh_base_resp_transaction");
        this.packageName = bundle.getString("_xh_base_resp_packageName");
    }

    public abstract int getType();

    public void toBundle(Bundle bundle) {
        bundle.putInt("_xh_command_type", getType());
        bundle.putInt("_xh_base_resp_errorCode", this.errorCode);
        bundle.putString("_xh_base_resp_errorStr", this.errorStr);
        bundle.putString("_xh_base_resp_transaction", this.transaction);
        bundle.putString("_xh_base_resp_packageName", this.packageName);
    }
}
