package com.xuehai.launcher.control.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.widget.ScreenLockView;
import com.xuehai.launcher.data.util.BuryUtil;
import com.zaze.utils.DisplayUtil;

public class EyeShieldDialog {
    private static EyeShieldDialog mInstance;
    private final Dialog eyeShield;
    private ScreenLockView lockView;
    private Callback mCallback;
    private FloatingView mFloatingView;
    private final String content1 = "亲爱的同学，您已连续使用平板过久，适当休息有助于缓解眼睛疲劳。";
    private final String content2 = "连续使用平板的时间较长，";
    private final String content3 = "min后自动进入护眼模式，请注意保护眼睛。";
    private int step = 1;
    private long keepTime = 0;

    public interface Callback {
        void agree();

        void disagree();
    }

    private EyeShieldDialog(Context context) {
        Dialog dialog = new Dialog(context, R.style.MyDialog);
        this.eyeShield = dialog;
        dialog.setCancelable(false);
        Window window = this.eyeShield.getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                window.setType(2038);
            } else {
                window.setType(2003);
            }
            window.setLayout(-2, -2);
        }
    }

    public static EyeShieldDialog getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new EyeShieldDialog(context);
        }
        return mInstance;
    }

    private void showFloatView() {
        if (this.mFloatingView == null) {
            this.mFloatingView = new FloatingView(this.eyeShield.getContext(), R.mipmap.ic_eye);
        }
        this.mFloatingView.show();
    }

    public int getStep() {
        return this.step;
    }

    public void hide() {
        this.eyeShield.dismiss();
        ScreenLockView screenLockView = this.lockView;
        if (screenLockView != null && screenLockView.isShowing()) {
            this.lockView.hide();
            BuryUtil.saveEyeShieldBury("非正常结束护眼模式");
        }
        FloatingView floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.hide();
        }
        this.step = 1;
    }

    public EyeShieldDialog setCallback(Callback callback) {
        this.mCallback = callback;
        return this;
    }

    public EyeShieldDialog setKeepTime(long j) {
        this.keepTime = j;
        return this;
    }

    public void show() {
        try {
            if (this.step > 3) {
                showScreenLockView();
                return;
            }
            BuryUtil.saveEyeShieldBury(BuryUtil.DIALOG_ARRAY[this.step - 1]);
            View viewInflate = this.eyeShield.getLayoutInflater().inflate(R.layout.eye_shield_dialog, (ViewGroup) null, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.eye_shield_content_tv);
            if (this.step == 3) {
                String str = (EyeShieldConfig.getInstance().getEyeShieldSecondTime() / 60000) + "";
                SpannableString spannableString = new SpannableString("连续使用平板的时间较长，" + str + "min后自动进入护眼模式，请注意保护眼睛。");
                spannableString.setSpan(new StyleSpan(1), 12, str.length() + 12 + 12, 17);
                textView.setText(spannableString);
            } else {
                textView.setText("亲爱的同学，您已连续使用平板过久，适当休息有助于缓解眼睛疲劳。");
            }
            viewInflate.findViewById(R.id.eye_shield_sure_btn).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (EyeShieldDialog.this.step >= 2) {
                        BuryUtil.saveEyeShieldBury(BuryUtil.ENTER_ARRAY[EyeShieldDialog.this.step - 2]);
                    }
                    EyeShieldDialog.this.eyeShield.dismiss();
                    EyeShieldDialog.this.showScreenLockView();
                }
            });
            viewInflate.findViewById(R.id.eye_shield_cancel_btn).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    EyeShieldDialog.this.eyeShield.dismiss();
                    if (EyeShieldDialog.this.mCallback != null) {
                        EyeShieldDialog.this.mCallback.disagree();
                    }
                    if (EyeShieldDialog.this.step >= 2) {
                        BuryUtil.saveEyeShieldBury(BuryUtil.CANCEL_ARRAY[EyeShieldDialog.this.step - 2]);
                    }
                    if (EyeShieldDialog.this.step == 4) {
                        EyeShieldDialog.this.showFloatView();
                    }
                }
            });
            this.eyeShield.setContentView(viewInflate);
            this.eyeShield.show();
            Window window = this.eyeShield.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 17;
                attributes.width = (int) DisplayUtil.pxFromDp(480.0f);
                attributes.height = -2;
                window.setAttributes(attributes);
                window.setBackgroundDrawable(new ColorDrawable(viewInflate.getContext().getResources().getColor(R.color.screen_bg)));
            }
            this.step++;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void showScreenLockView() {
        FloatingView floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.hide();
        }
        ScreenLockView screenLockView = new ScreenLockView(this.eyeShield.getContext(), this.keepTime, new ScreenLockView.Callback() {
            @Override
            public void onFinish() {
                if (EyeShieldDialog.this.mCallback != null) {
                    EyeShieldDialog.this.mCallback.agree();
                    BuryUtil.saveEyeShieldBury("正常结束护眼模式");
                }
            }
        });
        this.lockView = screenLockView;
        screenLockView.show();
        this.step = 1;
    }
}
