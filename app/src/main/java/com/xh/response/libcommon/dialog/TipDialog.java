package com.xh.response.libcommon.dialog;

import android.app.Activity;
import android.text.TextUtils;
import com.xh.view.TipDialogHelper;

public class TipDialog {

    public interface MessageCallback {
        void showMessage(String str);
    }

    public static void show(Activity activity, String[] strArr, boolean z, MessageCallback messageCallback) {
        if (activity == null || messageCallback == null || activity.isFinishing() || strArr == null || strArr.length != 4) {
            return;
        }
        String strSubstring = strArr[0];
        if (TextUtils.isEmpty(strSubstring)) {
            return;
        }
        if (strSubstring.startsWith("+") || strSubstring.startsWith("-")) {
            strSubstring = strSubstring.substring(1);
        }
        if (TextUtils.isDigitsOnly(strSubstring)) {
            String str = strArr[1];
            if (z || !TipDialogHelper.showTipDialog(activity, Integer.parseInt(strSubstring), str, strArr[2])) {
                String str2 = strArr[3];
                if (!TextUtils.isEmpty(str2)) {
                    str = str2;
                }
                messageCallback.showMessage(str);
            }
        }
    }
}
