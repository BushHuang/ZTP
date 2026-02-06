package com.xuehai.launcher.user.login.ui;

import android.graphics.Bitmap;
import com.xuehai.launcher.common.base.BaseView;

public interface IReLoginView extends BaseView {
    String getAccountName();

    String getPassword();

    String getRequestPackageName();

    void showAppIcon(Bitmap bitmap);

    void showAppName(String str);
}
