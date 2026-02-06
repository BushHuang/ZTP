package com.xuehai.launcher.common.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.xuehai.launcher.common.R;
import com.xuehai.launcher.component.MyLog;
import java.util.ArrayList;
import java.util.List;

public class TextBannerView extends RelativeLayout {
    private static final int DIRECTION_BOTTOM_TO_TOP = 0;
    private static final int DIRECTION_LEFT_TO_RIGHT = 3;
    private static final int DIRECTION_RIGHT_TO_LEFT = 2;
    private static final int DIRECTION_TOP_TO_BOTTOM = 1;
    private static final int GRAVITY_CENTER = 1;
    private static final int GRAVITY_LEFT = 0;
    private static final int GRAVITY_RIGHT = 2;
    private static final int STRIKE = 0;
    private static final String TAG = "TextBannerView";
    private static final int TYPE_BOLD = 1;
    private static final int TYPE_ITALIC = 2;
    private static final int TYPE_ITALIC_BOLD = 3;
    private static final int TYPE_NORMAL = 0;
    private static final int UNDER_LINE = 1;
    private int animDuration;
    private int direction;
    private boolean hasSetAnimDuration;
    private boolean hasSetDirection;
    private int inAnimResId;
    private boolean isDetachedFromWindow;
    private boolean isSingleLine;
    private boolean isStarted;
    private List<String> mDatas;
    private int mFlags;
    private int mGravity;
    private int mInterval;
    private ITextBannerItemClickListener mListener;
    private AnimRunnable mRunnable;
    private int mTextColor;
    private int mTextSize;
    private int mTypeface;
    private ViewFlipper mViewFlipper;
    private int outAnimResId;

    private class AnimRunnable implements Runnable {
        private AnimRunnable() {
        }

        @Override
        public void run() throws Resources.NotFoundException {
            if (!TextBannerView.this.isStarted) {
                TextBannerView.this.stopViewAnimator();
                return;
            }
            TextBannerView textBannerView = TextBannerView.this;
            textBannerView.setInAndOutAnimation(textBannerView.inAnimResId, TextBannerView.this.outAnimResId);
            if (TextBannerView.this.getTextViews().size() > 1) {
                TextBannerView.this.mViewFlipper.showNext();
            }
            TextBannerView.this.postDelayed(this, r0.mInterval + TextBannerView.this.animDuration);
        }
    }

    public TextBannerView(Context context) {
        this(context, null);
    }

    public TextBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInterval = 3000;
        this.isSingleLine = false;
        this.mTextColor = -16777216;
        this.mTextSize = 16;
        this.mGravity = 19;
        this.hasSetDirection = false;
        this.direction = 0;
        this.inAnimResId = R.anim.anim_right_in;
        this.outAnimResId = R.anim.anim_left_out;
        this.hasSetAnimDuration = false;
        this.animDuration = 1500;
        this.mFlags = -1;
        this.mTypeface = 0;
        this.mRunnable = new AnimRunnable();
        init(context, attributeSet, 0);
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TextBannerViewStyle, i, 0);
        this.mInterval = typedArrayObtainStyledAttributes.getInteger(R.styleable.TextBannerViewStyle_setInterval, this.mInterval);
        this.isSingleLine = typedArrayObtainStyledAttributes.getBoolean(R.styleable.TextBannerViewStyle_setSingleLine, false);
        this.mTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.TextBannerViewStyle_setTextColor, this.mTextColor);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.TextBannerViewStyle_setTextSize)) {
            int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.TextBannerViewStyle_setTextSize, this.mTextSize);
            this.mTextSize = dimension;
            this.mTextSize = px2sp(context, dimension);
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.TextBannerViewStyle_setGravity, 0);
        if (i2 == 0) {
            this.mGravity = 19;
        } else if (i2 == 1) {
            this.mGravity = 17;
        } else if (i2 == 2) {
            this.mGravity = 21;
        }
        this.hasSetAnimDuration = typedArrayObtainStyledAttributes.hasValue(R.styleable.TextBannerViewStyle_setAnimDuration);
        this.animDuration = typedArrayObtainStyledAttributes.getInt(R.styleable.TextBannerViewStyle_setAnimDuration, this.animDuration);
        this.hasSetDirection = typedArrayObtainStyledAttributes.hasValue(R.styleable.TextBannerViewStyle_setDirection);
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.TextBannerViewStyle_setDirection, this.direction);
        this.direction = i3;
        if (!this.hasSetDirection) {
            this.inAnimResId = R.anim.anim_right_in;
            this.outAnimResId = R.anim.anim_left_out;
        } else if (i3 == 0) {
            this.inAnimResId = R.anim.anim_bottom_in;
            this.outAnimResId = R.anim.anim_top_out;
        } else if (i3 == 1) {
            this.inAnimResId = R.anim.anim_top_in;
            this.outAnimResId = R.anim.anim_bottom_out;
        } else if (i3 == 2) {
            this.inAnimResId = R.anim.anim_right_in;
            this.outAnimResId = R.anim.anim_left_out;
        } else if (i3 == 3) {
            this.inAnimResId = R.anim.anim_left_in;
            this.outAnimResId = R.anim.anim_right_out;
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.TextBannerViewStyle_setFlags, this.mFlags);
        this.mFlags = i4;
        if (i4 == 0) {
            this.mFlags = 17;
        } else if (i4 != 1) {
            this.mFlags = 1;
        } else {
            this.mFlags = 9;
        }
        int i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.TextBannerViewStyle_setTypeface, this.mTypeface);
        this.mTypeface = i5;
        if (i5 == 1) {
            this.mTypeface = 1;
        } else if (i5 == 2) {
            this.mTypeface = 2;
        } else if (i5 == 3) {
            this.mTypeface = 3;
        }
        initView();
    }

    public static <T> boolean isEmpty(List<T> list) {
        return list == null || list.size() == 0;
    }

    public static int px2sp(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private void setInAndOutAnimation(int i, int i2) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), i);
        animationLoadAnimation.setDuration(this.animDuration);
        this.mViewFlipper.setInAnimation(animationLoadAnimation);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), i2);
        animationLoadAnimation2.setDuration(this.animDuration);
        this.mViewFlipper.setOutAnimation(animationLoadAnimation2);
    }

    private void setTextView(TextView textView, int i) {
        textView.setText(this.mDatas.get(i));
        textView.setSingleLine(this.isSingleLine);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(null, 1);
        textView.setTextColor(this.mTextColor);
        textView.setTextSize(this.mTextSize);
        textView.setGravity(this.mGravity);
        textView.getPaint().setFlags(this.mFlags);
        textView.setTypeface(null, this.mTypeface);
    }

    public List<TextView> getTextViews() {
        ArrayList arrayList = new ArrayList();
        if (this.mViewFlipper != null) {
            for (int i = 0; i < this.mViewFlipper.getChildCount(); i++) {
                arrayList.add((TextView) this.mViewFlipper.getChildAt(i));
            }
        }
        return arrayList;
    }

    public void initView() {
        ViewFlipper viewFlipper = new ViewFlipper(getContext());
        this.mViewFlipper = viewFlipper;
        viewFlipper.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.mViewFlipper);
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isDetachedFromWindow = false;
        startViewAnimator();
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isDetachedFromWindow = true;
        stopViewAnimator();
    }

    public void setDatas(List<String> list) {
        this.mDatas = list;
        removeAllViews();
        initView();
        int i = 0;
        while (true) {
            List<String> list2 = this.mDatas;
            if (list2 == null || i >= list2.size()) {
                return;
            }
            TextView textView = new TextView(getContext());
            setTextView(textView, i);
            this.mViewFlipper.addView(textView, i);
            i++;
        }
    }

    public void setTextColor(int i) {
        this.mTextColor = i;
    }

    public void startViewAnimator() {
        MyLog.i("TextBannerView", "startViewAnimator:isStarted=" + this.isStarted);
        if (this.isStarted || this.isDetachedFromWindow) {
            return;
        }
        this.isStarted = true;
        postDelayed(this.mRunnable, this.mInterval);
    }

    public void stopViewAnimator() {
        MyLog.i("TextBannerView", "stopViewAnimator:isStarted=" + this.isStarted);
        if (this.isStarted) {
            removeCallbacks(this.mRunnable);
            this.isStarted = false;
        }
    }
}
