package com.xh.response.libcommon.widget;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.xh.response.libcommon.R;

public class CustomProgressDialog extends ProgressDialog {
    public static final int DELAY_MILLIS = 4000;
    public static final String LOADING_EXCEPT_TEXT = "请稍后，本次等待\n时间最长约35s";
    public static final String LOADING_TEXT = "提交中...";
    private static final String TAG = "Loading";
    private static int UNSETSIZE;
    public static Animation mAnimation;
    private int height;
    private Handler loadHandler;
    private Runnable loadRunnable;
    private Context mContext;
    private ImageView mImageView;
    private String mLoadingTip;
    private TextView mLoadingTv;
    private int mResid;
    private int width;

    public CustomProgressDialog(Context context, String str, int i) {
        super(context);
        this.width = 0;
        this.height = 0;
        this.mContext = context;
        this.mLoadingTip = str;
        this.mResid = i;
        setCanceledOnTouchOutside(false);
    }

    public CustomProgressDialog(Context context, String str, int i, int i2) {
        super(context, i);
        this.width = 0;
        this.height = 0;
        this.mContext = context;
        this.mLoadingTip = TextUtils.isEmpty(str) ? "加载中..." : str;
        this.mResid = i2;
        this.width = 0;
        this.height = 0;
        setCanceledOnTouchOutside(false);
    }

    public CustomProgressDialog(Context context, String str, int i, int i2, int i3, int i4) {
        super(context, i);
        this.width = 0;
        this.height = 0;
        this.mContext = context;
        this.mLoadingTip = "".equals(str) ? "加载中..." : str;
        this.mResid = i2;
        this.width = i3;
        this.height = i4;
        setCanceledOnTouchOutside(false);
    }

    private void initData() {
        this.mImageView.setBackgroundResource(this.mResid);
        this.mLoadingTv.setText(this.mLoadingTip);
    }

    private void initView() {
        setContentView(R.layout.libcommon_layout_progress_loading_dialog);
        this.mLoadingTv = (TextView) findViewById(R.id.loadingTv);
        this.mImageView = (ImageView) findViewById(R.id.loadingIv);
    }

    public void canCancel(boolean z) {
        setCancelable(z);
        setCanceledOnTouchOutside(z);
    }

    @Override
    public void dismiss() {
        if (mAnimation != null) {
            this.mImageView.clearAnimation();
            mAnimation.cancel();
            mAnimation = null;
        }
        Handler handler = this.loadHandler;
        if (handler != null) {
            Runnable runnable = this.loadRunnable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            this.loadHandler = null;
        }
        super.dismiss();
    }

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initData();
        setCanceledOnTouchOutside(false);
    }

    public void setContent(String str) {
        this.mLoadingTv.setText(str);
    }

    @Override
    public void show() {
        super.show();
        if (mAnimation == null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            mAnimation = rotateAnimation;
            rotateAnimation.setDuration(1000L);
            mAnimation.setRepeatCount(-1);
            mAnimation.setInterpolator(new LinearInterpolator());
            this.mImageView.startAnimation(mAnimation);
        }
        Animation animation = mAnimation;
        if (animation != null) {
            animation.start();
        }
    }
}
