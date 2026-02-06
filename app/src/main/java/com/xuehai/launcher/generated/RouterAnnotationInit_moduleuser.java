package com.xuehai.launcher.generated;

import com.xuehai.launcher.router.ServiceLoader;
import com.xuehai.launcher.user.ApplicationActivity;
import com.xuehai.launcher.user.ApplicationNewActivity;
import com.xuehai.launcher.user.DayWordsFavoritesActivity;
import com.xuehai.launcher.user.DayWordsHistoryActivity;
import com.xuehai.launcher.user.GrowthRecordActivity;
import com.xuehai.launcher.user.bind.WeChatBindActivity;
import com.xuehai.launcher.user.center.UserCenterActivity;
import com.xuehai.launcher.user.countdown.CountDownActivity;
import com.xuehai.launcher.user.device.DeviceInfoActivity;
import com.xuehai.launcher.user.graduate.StudentGraduateActivity;
import com.xuehai.launcher.user.info.ReplenishMessageActivity;
import com.xuehai.launcher.user.lock.UserLockActivity;
import com.xuehai.launcher.user.login.LoginActivity;
import com.xuehai.launcher.user.login.UserReminderActivity;
import com.xuehai.launcher.user.login.WeChatLoginBindInfoActivity;
import com.xuehai.launcher.user.password.ForgotPasswordActivity;
import com.xuehai.launcher.user.password.ModifyPasswordActivity;
import com.xuehai.launcher.user.password.PasswordModifyByPhoneActivity;
import com.xuehai.launcher.user.password.PasswordModifyByQuestionActivity;
import com.xuehai.launcher.user.protocol.DirectionActivity;
import com.xuehai.launcher.user.protocol.UserAgreementActivity;
import com.xuehai.launcher.user.security.question.SecurityQuestionActivity;
import com.xuehai.launcher.user.signature.StudentSignatureActivity;

public class RouterAnnotationInit_moduleuser {
    public static void init() {
        ServiceLoader.putPage("/user/center/bind/WeChat", WeChatBindActivity.class, 1);
        ServiceLoader.putPage("/user/direction", DirectionActivity.class, 1);
        ServiceLoader.putPage("/user/agreement", UserAgreementActivity.class, 1);
        ServiceLoader.putPage("/user/center", UserCenterActivity.class, 1);
        ServiceLoader.putPage("/user/signature", StudentSignatureActivity.class, 1);
        ServiceLoader.putPage("/user/password/modify", ModifyPasswordActivity.class, 1);
        ServiceLoader.putPage("/library/password/forget", ForgotPasswordActivity.class, 1);
        ServiceLoader.putPage("/user/password/modifyByPhone", PasswordModifyByPhoneActivity.class, 1);
        ServiceLoader.putPage("/user/password/modifyByQuestion", PasswordModifyByQuestionActivity.class, 1);
        ServiceLoader.putPage("/user/app", ApplicationActivity.class, 1);
        ServiceLoader.putPage("/user/appNewView", ApplicationNewActivity.class, 1);
        ServiceLoader.putPage("/user/center/dayWordsFavorites", DayWordsFavoritesActivity.class, 1);
        ServiceLoader.putPage("/user/center/dayWordsHistory", DayWordsHistoryActivity.class, 1);
        ServiceLoader.putPage("/user/center/growthRecord", GrowthRecordActivity.class, 1);
        ServiceLoader.putPage("/user/count/down", CountDownActivity.class, 1);
        ServiceLoader.putPage("/user/graduate", StudentGraduateActivity.class, 1);
        ServiceLoader.putPage("/user/info/security", SecurityQuestionActivity.class, 1);
        ServiceLoader.putPage("/user/reminder", UserReminderActivity.class, 1);
        ServiceLoader.putPage("/user/login/wechat/bind", WeChatLoginBindInfoActivity.class, 1);
        ServiceLoader.putPage("/user/login", LoginActivity.class, 1);
        ServiceLoader.putPage("/user/lock", UserLockActivity.class, 1);
        ServiceLoader.putPage("/library/user/info/replenish", ReplenishMessageActivity.class, 1);
        ServiceLoader.putPage("/qr/code", DeviceInfoActivity.class, 1);
    }
}
