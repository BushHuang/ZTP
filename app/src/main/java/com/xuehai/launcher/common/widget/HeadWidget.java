package com.xuehai.launcher.common.widget;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.xuehai.launcher.common.R;
import com.zaze.utils.ZOnClickHelper;

public class HeadWidget {
    private View headView;
    private final Activity mActivity;
    private final FrameLayout mContentView;
    private View mHeadBottomLine;
    private LinearLayout mHeadCenterLayout;
    private TextView mHeadCenterTitleTv;
    private ImageView mHeadLeftImgIv;
    private FrameLayout mHeadLeftLayout;
    private ImageView mHeadLeftMsgIv;
    private TextView mHeadLeftMsgRedTv;
    private RelativeLayout mHeadLeftMsgRl;
    private TextView mHeadLeftTextTv;
    private ImageView mHeadRightBeforeIv;
    private RelativeLayout mHeadRightLayout;
    private TextView mHeadRightTextTv;
    private final LayoutInflater mInflater;

    public HeadWidget(Activity activity, int i) {
        this(activity, i, null);
    }

    public HeadWidget(Activity activity, int i, ViewGroup viewGroup) {
        this.mActivity = activity;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
        this.mInflater = layoutInflaterFrom;
        this.mContentView = (FrameLayout) layoutInflaterFrom.inflate(R.layout.head_container, viewGroup, false);
        initUserView(activity, i);
        initHeadView();
        hideLeftImg();
    }

    private String getResString(int i) {
        return this.mActivity.getString(i);
    }

    private void initHeadView() {
        View viewInflate = this.mInflater.inflate(R.layout.head_layout, (ViewGroup) this.mContentView, false);
        this.headView = viewInflate;
        viewInflate.setBackgroundColor(ContextCompat.getColor(this.mActivity, R.color.dark_blue));
        this.mHeadLeftLayout = (FrameLayout) this.headView.findViewById(R.id.head_left_layout);
        this.mHeadLeftImgIv = (ImageView) this.headView.findViewById(R.id.head_left_img_iv);
        this.mHeadLeftTextTv = (TextView) this.headView.findViewById(R.id.head_left_text_tv);
        this.mHeadLeftMsgRl = (RelativeLayout) this.headView.findViewById(R.id.head_left_msg_rl);
        this.mHeadLeftMsgIv = (ImageView) this.headView.findViewById(R.id.head_left_msg_iv);
        this.mHeadLeftMsgRedTv = (TextView) this.headView.findViewById(R.id.head_left_msg_red_tv);
        this.mHeadCenterLayout = (LinearLayout) this.headView.findViewById(R.id.head_center_layout);
        this.mHeadCenterTitleTv = (TextView) this.headView.findViewById(R.id.head_center_title_tv);
        this.mHeadRightLayout = (RelativeLayout) this.headView.findViewById(R.id.head_right_layout);
        this.mHeadRightBeforeIv = (ImageView) this.headView.findViewById(R.id.head_right_before_iv);
        this.mHeadRightTextTv = (TextView) this.headView.findViewById(R.id.head_right_text_tv);
        this.mHeadBottomLine = this.headView.findViewById(R.id.head_bottom_line);
        this.mContentView.addView(this.headView);
    }

    private void initUserView(Activity activity, int i) {
        View viewInflate = this.mInflater.inflate(i, (ViewGroup) this.mContentView, false);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewInflate.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        layoutParams.topMargin = (int) activity.getResources().getDimension(R.dimen.head_height);
        this.mContentView.addView(viewInflate, layoutParams);
    }

    private void setViewVisibility(View view, int i) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public FrameLayout getContentView() {
        return this.mContentView;
    }

    public View getHeadBottomLine() {
        return this.mHeadBottomLine;
    }

    public LinearLayout getHeadCenterLayout() {
        return this.mHeadCenterLayout;
    }

    public TextView getHeadCenterTitleTv() {
        return this.mHeadCenterTitleTv;
    }

    public ImageView getHeadLeftImgIv() {
        return this.mHeadLeftImgIv;
    }

    public FrameLayout getHeadLeftLayout() {
        return this.mHeadLeftLayout;
    }

    public ImageView getHeadLeftMsgIv() {
        return this.mHeadLeftMsgIv;
    }

    public TextView getHeadLeftMsgRedTv() {
        return this.mHeadLeftMsgRedTv;
    }

    public RelativeLayout getHeadLeftMsgRl() {
        return this.mHeadLeftMsgRl;
    }

    public TextView getHeadLeftTextTv() {
        return this.mHeadLeftTextTv;
    }

    public ImageView getHeadRightBeforeIv() {
        return this.mHeadRightBeforeIv;
    }

    public RelativeLayout getHeadRightLayout() {
        return this.mHeadRightLayout;
    }

    public TextView getHeadRightTextTv() {
        return this.mHeadRightTextTv;
    }

    public HeadWidget hideHeadBottomLine() {
        this.mHeadBottomLine.setVisibility(8);
        return this;
    }

    public HeadWidget hideLeftImg() {
        setViewVisibility(this.mHeadLeftImgIv, 8);
        return this;
    }

    public HeadWidget hideLeftLayout() {
        setViewVisibility(this.mHeadLeftLayout, 4);
        return this;
    }

    public HeadWidget hideLeftMsgIv() {
        setViewVisibility(this.mHeadLeftMsgIv, 4);
        return this;
    }

    public HeadWidget hideLeftMsgRl() {
        setViewVisibility(this.mHeadLeftMsgRl, 8);
        return this;
    }

    public HeadWidget hideLeftRedDot() {
        setViewVisibility(this.mHeadLeftMsgRedTv, 4);
        return this;
    }

    public HeadWidget hideLeftText() {
        setViewVisibility(this.mHeadLeftTextTv, 8);
        return this;
    }

    public HeadWidget hideRightLayout() {
        setViewVisibility(this.mHeadRightLayout, 4);
        return this;
    }

    public HeadWidget setBackListener() {
        return setBackListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (HeadWidget.this.mActivity == null || HeadWidget.this.mActivity.isFinishing()) {
                    return;
                }
                HeadWidget.this.mActivity.finish();
            }
        });
    }

    public HeadWidget setBackListener(View.OnClickListener onClickListener) {
        showLeftImg();
        setLeftLayoutOnClickListener(onClickListener);
        return this;
    }

    public HeadWidget setBackgroundColor(int i) {
        this.headView.setBackgroundColor(i);
        return this;
    }

    public HeadWidget setLeftImg(int i) {
        ImageView imageView = this.mHeadLeftImgIv;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
        return this;
    }

    public HeadWidget setLeftImgOnClickListener(View.OnClickListener onClickListener) {
        ZOnClickHelper.setOnClickListener(this.mHeadLeftImgIv, onClickListener);
        return this;
    }

    public HeadWidget setLeftLayoutOnClickListener(View.OnClickListener onClickListener) {
        ZOnClickHelper.setOnClickListener(this.mHeadLeftLayout, onClickListener);
        return this;
    }

    public HeadWidget setLeftMsgImgOnClickListener(View.OnClickListener onClickListener) {
        ZOnClickHelper.setOnClickListener(this.mHeadLeftMsgIv, onClickListener);
        return this;
    }

    public HeadWidget setLeftMsgIv(int i) {
        ImageView imageView = this.mHeadLeftMsgIv;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
        return this;
    }

    public HeadWidget setLeftMsgRedNum(int i) {
        if (i > 0) {
            this.mHeadLeftMsgRedTv.setText(String.valueOf(i));
        }
        return this;
    }

    public HeadWidget setLeftText(int i) {
        return setLeftText(getResString(i));
    }

    public HeadWidget setLeftText(String str) {
        if (str != null) {
            this.mHeadLeftTextTv.setText(str);
        }
        return this;
    }

    public HeadWidget setLeftTextLeftImg(int i) {
        this.mHeadLeftTextTv.setCompoundDrawablesWithIntrinsicBounds(i, 0, 0, 0);
        return this;
    }

    public HeadWidget setLeftTextLeftImg(Bitmap bitmap) {
        this.mHeadLeftTextTv.setCompoundDrawablesWithIntrinsicBounds(bitmap != null ? new BitmapDrawable((Resources) null, bitmap) : null, (Drawable) null, (Drawable) null, (Drawable) null);
        return this;
    }

    public HeadWidget setLeftTextOnClickListener(View.OnClickListener onClickListener) {
        ZOnClickHelper.setOnClickListener(this.mHeadLeftTextTv, onClickListener);
        return this;
    }

    public HeadWidget setRightBeforeIcon(int i) {
        this.mHeadRightBeforeIv.setImageResource(i);
        setViewVisibility(this.mHeadRightBeforeIv, 0);
        return this;
    }

    public HeadWidget setRightBeforeImgOnClickListener(View.OnClickListener onClickListener) {
        ZOnClickHelper.setOnClickListener(this.mHeadRightBeforeIv, onClickListener);
        return this;
    }

    public HeadWidget setRightLayoutOnClickListener(View.OnClickListener onClickListener) {
        ZOnClickHelper.setOnClickListener(this.mHeadRightLayout, onClickListener);
        return this;
    }

    public HeadWidget setRightText(int i) {
        return setRightText(getResString(i));
    }

    public HeadWidget setRightText(String str) {
        if (str != null) {
            this.mHeadRightTextTv.setText(str);
        }
        return this;
    }

    public HeadWidget setRightTextCompoundIcon(int i, int i2, int i3, int i4) {
        TextView textView = this.mHeadRightTextTv;
        if (textView != null) {
            textView.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        }
        return this;
    }

    public HeadWidget setRightTextOnClickListener(View.OnClickListener onClickListener) {
        ZOnClickHelper.setOnClickListener(this.mHeadRightTextTv, onClickListener);
        return this;
    }

    public HeadWidget setRightTextRightIcon(int i) {
        return setRightTextCompoundIcon(0, 0, i, 0);
    }

    public HeadWidget setRightTextSize(int i) {
        this.mHeadRightTextTv.setTextSize(i);
        return this;
    }

    public HeadWidget setTitleCompoundIcon(int i, int i2, int i3, int i4) {
        this.mHeadCenterTitleTv.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        return this;
    }

    public HeadWidget setTitleOnClickListener(View.OnClickListener onClickListener) {
        ZOnClickHelper.setOnClickListener(this.mHeadCenterTitleTv, onClickListener);
        return this;
    }

    public HeadWidget setTitleRightIcon(int i) {
        return setTitleCompoundIcon(0, 0, i, 0);
    }

    public HeadWidget setTitleText(int i) {
        return setTitleText(getResString(i));
    }

    public HeadWidget setTitleText(String str) {
        if (str != null) {
            this.mHeadCenterTitleTv.setText(str);
        }
        return this;
    }

    public HeadWidget showHeadBottomLine() {
        this.mHeadBottomLine.setVisibility(0);
        return this;
    }

    public HeadWidget showLeftImg() {
        setViewVisibility(this.mHeadLeftImgIv, 0);
        return this;
    }

    public HeadWidget showLeftLayout() {
        setViewVisibility(this.mHeadLeftLayout, 0);
        return this;
    }

    public HeadWidget showLeftMsgIv() {
        setViewVisibility(this.mHeadLeftMsgIv, 0);
        return this;
    }

    public HeadWidget showLeftMsgRl() {
        setViewVisibility(this.mHeadLeftMsgRl, 0);
        return this;
    }

    public HeadWidget showLeftRedDot() {
        setViewVisibility(this.mHeadLeftMsgRedTv, 0);
        return this;
    }

    public HeadWidget showLeftText() {
        setViewVisibility(this.mHeadLeftTextTv, 0);
        return this;
    }

    public HeadWidget showRightLayout() {
        setViewVisibility(this.mHeadRightLayout, 0);
        return this;
    }
}
