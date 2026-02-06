package com.xuehai.launcher.generated;

import com.xuehai.launcher.application.applock.findpassword.VerifyFindPasswordAnswerActivity;
import com.xuehai.launcher.application.applock.locklist.AppLockListActivity;
import com.xuehai.launcher.application.applock.unlock.AppLockPasswordActivity;
import com.xuehai.launcher.application.applock.verifyuser.VerifyUserActivity;
import com.xuehai.launcher.application.storage.AppStorageActivity;
import com.xuehai.launcher.router.ServiceLoader;

public class RouterAnnotationInit_moduleapplication {
    public static void init() {
        ServiceLoader.putPage("/application/applock/verifyAnswer", VerifyFindPasswordAnswerActivity.class, 1);
        ServiceLoader.putPage("/application/applock/password", AppLockPasswordActivity.class, 1);
        ServiceLoader.putPage("/application/applock/list", AppLockListActivity.class, 1);
        ServiceLoader.putPage("/application/applock/verifyUser", VerifyUserActivity.class, 1);
        ServiceLoader.putPage("/application/storage", AppStorageActivity.class, 1);
    }
}
