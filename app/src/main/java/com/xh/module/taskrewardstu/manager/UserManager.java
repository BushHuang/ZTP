package com.xh.module.taskrewardstu.manager;

import android.util.Log;
import com.xh.response.libcommon.manager.LibUserManager;
import com.xuehai.provider.core.dto.CPVDUser;

public class UserManager {
    private static UserManager instance;
    private CPVDUser defUser = new CPVDUser();

    private UserManager() {
    }

    public static UserManager getInstance() {
        if (instance == null) {
            synchronized (UserManager.class) {
                if (instance == null) {
                    instance = new UserManager();
                }
            }
        }
        return instance;
    }

    public long getLongUserId() {
        return getUser().getUserId();
    }

    public int getSchoolId() {
        return getUser().getSchoolId();
    }

    public String getSchoolName() {
        return getUser().getSchoolName();
    }

    public CPVDUser getUser() {
        CPVDUser cpvdUser = LibUserManager.get().getCpvdUser();
        if (cpvdUser != null) {
            return cpvdUser;
        }
        Log.e("user", "user == null");
        onGetUserInfoFailed();
        return this.defUser;
    }

    public String getUserName() {
        return getUser().getUsername();
    }

    public boolean isLogin() {
        return getUser().getLoginStatus() == 1;
    }

    public void onGetUserInfoFailed() {
        Log.e("UserManager", "onGetUserInfoFailed");
    }
}
