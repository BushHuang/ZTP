package com.xuehai.launcher.common.model;

import android.app.Activity;

public interface LoginSdkModel {

    public interface OnLoginCallback {
        void onSuccess(String str);
    }

    public interface OnTYLoginCallback {
        void onSuccess(String str, String str2);
    }

    void toLogin(Activity activity, OnLoginCallback onLoginCallback);

    void toLoginTY(Activity activity, OnTYLoginCallback onTYLoginCallback);
}
