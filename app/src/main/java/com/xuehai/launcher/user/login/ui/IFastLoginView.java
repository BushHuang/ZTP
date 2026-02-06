package com.xuehai.launcher.user.login.ui;

import android.graphics.Bitmap;
import com.xuehai.launcher.common.base.BaseView;

public interface IFastLoginView extends BaseView {
    String getRequestPackageName();

    void showAppIcon(Bitmap bitmap);

    void showAppName(String str);

    void showSchoolName(String str);

    void showUsername(String str);
}
