package com.xuehai.launcher.user.utils;

import android.text.TextUtils;
import com.xuehai.launcher.common.config.KeepConfig;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.KeepConfigV2;
import com.zaze.utils.EncryptionUtil;
import com.zaze.utils.FileUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bJ\u0006\u0010\r\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/user/utils/UserConfiguration;", "", "()V", "CODE_LOGIN_ENABLE", "", "IS_USED", "IS_USED_FILE", "isCodeLoginEnable", "", "isFirstUse", "markCodeLogin", "", "enable", "markUsed", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserConfiguration {
    public static final UserConfiguration INSTANCE = new UserConfiguration();
    private static final String CODE_LOGIN_ENABLE = "code_login_enable";
    private static final String IS_USED = "is_used";
    private static final String IS_USED_FILE = FilePath.KEEP_DIR + '/' + EncryptionUtil.getMD5(IS_USED);

    private UserConfiguration() {
    }

    public final boolean isCodeLoginEnable() {
        Boolean boolValueOf = Boolean.valueOf(KeepConfig.getInstance().getProperty(CODE_LOGIN_ENABLE));
        Intrinsics.checkNotNullExpressionValue(boolValueOf, "valueOf(KeepConfig.getIn…perty(CODE_LOGIN_ENABLE))");
        return boolValueOf.booleanValue() || (TextUtils.isEmpty(SessionData.getAccountName()) && isFirstUse()) || KeepConfigV2.INSTANCE.isCodeLoginEnabled();
    }

    public final boolean isFirstUse() {
        if (!FileUtil.exists(KeepConfig.FILE_PATH)) {
            String str = FilePath.KEEP_DIR + "/test_create_file";
            FileUtil.createFileNotExists(str);
            if (!FileUtil.exists(str)) {
                MyLog.i("[Lc]::Debug", "test_create_file error");
                return false;
            }
        }
        return (FileUtil.exists(IS_USED_FILE) || Boolean.valueOf(KeepConfig.getInstance().getProperty(IS_USED)).booleanValue()) ? false : true;
    }

    public final void markCodeLogin(boolean enable) {
        KeepConfigV2.INSTANCE.updateCodeLoginEnabled(enable);
        KeepConfig.getInstance().setProperty(CODE_LOGIN_ENABLE, String.valueOf(enable));
    }

    public final void markUsed() {
        FileUtil.createFileNotExists(IS_USED_FILE);
        if (Boolean.valueOf(KeepConfig.getInstance().getProperty(IS_USED)).booleanValue()) {
            return;
        }
        KeepConfig.getInstance().setProperty(IS_USED, "true");
    }
}
