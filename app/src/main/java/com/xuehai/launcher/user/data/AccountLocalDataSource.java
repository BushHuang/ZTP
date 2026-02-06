package com.xuehai.launcher.user.data;

import android.text.TextUtils;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.user.data.AccountDataSource;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.SharedPrefUtil;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.config.ConfigHelper;

public class AccountLocalDataSource extends BaseLocalDataSource implements AccountDataSource.Local {
    private final ConfigHelper accountConfigHelper = ConfigHelper.newInstance(Configuration.getLauncherInPath(BaseApplication.INSTANCE.getInstance()));
    private final SharedPrefUtil replenishCountSp = SharedPrefUtil.INSTANCE.newInstance(BaseApplication.INSTANCE.getInstance(), "user_replenish_count");

    private static String getPrefix(int i) {
        String str = "";
        if (i != 1 && i != 3 && i != 5) {
            str = "" + i;
        }
        if (str.isEmpty()) {
            return ClientConfig.INSTANCE.getPrefix();
        }
        return ClientConfig.INSTANCE.getPrefix() + str + "_";
    }

    public static String latelyAccount() {
        return ClientConfig.INSTANCE.getPrefix() + "lately_account";
    }

    public static String latelyAccountName(int i) {
        return getPrefix(i) + "lately_account_name";
    }

    public static String latelyPassword(int i) {
        return getPrefix(i) + "lately_password";
    }

    @Override
    public Account getLatelyAccount() {
        Object obj = this.accountConfigHelper.load().get(latelyAccount());
        if (obj instanceof String) {
            return (Account) JsonUtil.parseJson((String) obj, Account.class);
        }
        return null;
    }

    @Override
    public String getLatelyAccountName(int i) {
        Object obj = this.accountConfigHelper.load().get(latelyAccountName(i));
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override
    public String getLatelyPassword(int i) {
        Object obj = this.accountConfigHelper.load().get(latelyPassword(i));
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override
    public int getLoginMode() {
        return ZStringUtil.parseInt(this.accountConfigHelper.getProperty("login_mode"), 1);
    }

    @Override
    public int getTipReplenishCount(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return ((Integer) this.replenishCountSp.get(str, 0)).intValue();
    }

    @Override
    public int increaseTipReplenishCount(String str) {
        if (str == null || str.isEmpty()) {
            return -1;
        }
        int tipReplenishCount = getTipReplenishCount(str) + 1;
        this.replenishCountSp.commit(str, Integer.valueOf(tipReplenishCount));
        return tipReplenishCount;
    }

    @Override
    public void saveLatelyAccount(String str) throws Throwable {
        this.accountConfigHelper.setProperty(latelyAccount(), XHStringUtil.null2Length0(str));
    }

    @Override
    public void saveLatelyAccountName(int i, String str) throws Throwable {
        this.accountConfigHelper.setProperty(latelyAccountName(i), XHStringUtil.null2Length0(str));
    }

    @Override
    public void saveLatelyPassword(int i, String str) throws Throwable {
        this.accountConfigHelper.setProperty(latelyPassword(i), XHStringUtil.null2Length0(str));
    }

    @Override
    public void switchLoginMode(int i) throws Throwable {
        this.accountConfigHelper.setProperty("login_mode", String.valueOf(i));
    }
}
