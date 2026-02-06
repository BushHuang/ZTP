package com.xuehai.launcher.data.util;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.xuehai.launcher.common.R;
import com.xuehai.launcher.common.widget.dialog.CustomInputDialog;
import com.xuehai.launcher.component.MyLog;

public class DialogUtil {
    private static final float DEFAULT_HEIGHT_PERCENT = 0.2f;
    private static final float DEFAULT_WIDTH_PERCENT = 0.6f;

    public static abstract class BaseCallBack {
        public void onNegative() {
        }

        public void onNeutral() {
        }

        public abstract void onPositive();
    }

    public static void closeProgressDialog(ProgressDialog progressDialog) {
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        progressDialog.dismiss();
    }

    @Deprecated
    private static WindowManager.LayoutParams setDialogParams(Context context, Dialog dialog, float f, float f2) {
        Window window = dialog.getWindow();
        if (window == null) {
            return null;
        }
        window.setGravity(17);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (f > 0.0f && f <= 1.0f) {
            attributes.width = (int) (defaultDisplay.getWidth() * f);
        }
        if (f2 <= 0.0f || f2 > 1.0f) {
            return attributes;
        }
        attributes.height = (int) (defaultDisplay.getHeight() * f2);
        return attributes;
    }

    public static void showCallBackDialog(Context context, String str, String str2, float f, float f2, BaseCallBack baseCallBack) {
        showCallBackDialog(context, str, str2, null, f, f2, baseCallBack);
    }

    public static void showCallBackDialog(Context context, String str, String str2, BaseCallBack baseCallBack) {
        showCallBackDialog(context, str, str2, 0.6f, 0.2f, baseCallBack);
    }

    public static void showCallBackDialog(Context context, String str, String str2, String str3, float f, float f2, final BaseCallBack baseCallBack) {
        if (context == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            MyLog.w("[Lc]::Error", "Activity isFinishing return it!");
            return;
        }
        View viewInflate = View.inflate(context, R.layout.dialog_sure, null);
        final Dialog dialog = new Dialog(context, R.style.TransparentDialog);
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        TextView textView = (TextView) ButterKnife.findById(viewInflate, R.id.dialog_message);
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        }
        Button button = (Button) ButterKnife.findById(viewInflate, R.id.dialog_sure_btn);
        if (!TextUtils.isEmpty(str2)) {
            button.setText(str2);
        }
        if (str3 != null) {
            TextView textView2 = (TextView) ButterKnife.findById(viewInflate, R.id.dialog_title);
            textView2.setVisibility(0);
            textView2.setText(str3);
        }
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
                BaseCallBack baseCallBack2 = baseCallBack;
                if (baseCallBack2 != null) {
                    baseCallBack2.onPositive();
                }
            }
        });
        dialog.show();
    }

    public static void showCallBackDialog(Context context, String str, String str2, String str3, BaseCallBack baseCallBack) {
        showCallBackDialog(context, str, str2, str3, 0.6f, 0.2f, baseCallBack);
    }

    public static void showCancelDialog(Context context, String str, BaseCallBack baseCallBack) {
        showCustomBtnNameDialog(context, str, "取消", "确定", baseCallBack);
    }

    public static void showCustomBtnNameDialog(Context context, String str, String str2, String str3, final BaseCallBack baseCallBack) {
        if (context == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            MyLog.w("[Lc]::Error", "Activity isFinishing return it!");
            return;
        }
        View viewInflate = View.inflate(context, R.layout.dialog_sure_cancle, null);
        final Dialog dialog = new Dialog(context, R.style.TransparentDialog);
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        TextView textView = (TextView) ButterKnife.findById(viewInflate, R.id.dialog_message);
        Button button = (Button) ButterKnife.findById(viewInflate, R.id.dialog_cancel_btn);
        Button button2 = (Button) ButterKnife.findById(viewInflate, R.id.dialog_sure_btn);
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            button.setText(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            button2.setText(str3);
        }
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
                BaseCallBack baseCallBack2 = baseCallBack;
                if (baseCallBack2 != null) {
                    baseCallBack2.onNegative();
                }
            }
        });
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
                BaseCallBack baseCallBack2 = baseCallBack;
                if (baseCallBack2 != null) {
                    baseCallBack2.onPositive();
                }
            }
        });
        dialog.show();
    }

    @Deprecated
    public static ProgressDialog showHorizontalPd(Context context, String str, int i) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setProgressStyle(1);
        progressDialog.setMessage(str);
        progressDialog.setMax(i);
        progressDialog.setCancelable(false);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setIndeterminate(false);
        if (!progressDialog.isShowing()) {
            progressDialog.show();
        }
        return progressDialog;
    }

    public static CustomInputDialog showInputDialog(Context context, String str, String str2, String str3, String str4, CustomInputDialog.InputDialogCallBack inputDialogCallBack) {
        if (context == null) {
            return null;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            MyLog.w("[Lc]::Error", "Activity isFinishing return it!");
            return null;
        }
        CustomInputDialog customInputDialog = new CustomInputDialog(context, R.style.TransparentDialog);
        customInputDialog.setMessage(str);
        customInputDialog.setHint(str2);
        customInputDialog.setCancelName(str3);
        customInputDialog.setSureName(str4);
        customInputDialog.setCallback(inputDialogCallBack);
        customInputDialog.init();
        customInputDialog.show();
        return customInputDialog;
    }

    public static void showNoCallBackDialog(Context context, String str) {
        showCallBackDialog(context, str, "确定", null);
    }

    @Deprecated
    public static ProgressDialog showSpinnerPd(Context context, String str) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setProgressStyle(0);
        progressDialog.setMessage(str);
        progressDialog.setCancelable(false);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setIndeterminate(false);
        if (!progressDialog.isShowing()) {
            progressDialog.show();
        }
        return progressDialog;
    }
}
