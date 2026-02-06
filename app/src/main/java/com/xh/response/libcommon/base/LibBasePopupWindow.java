package com.xh.response.libcommon.base;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.xh.response.libcommon.R;
import com.xh.response.libcommon.utils.PopupWindowUtil;
import com.xh.xhcore.common.util.DensityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH&J\n\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u0014H&J\b\u0010\"\u001a\u00020\u001aH\u0002J\b\u0010#\u001a\u00020\fH\u0002J \u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u001eH\u0002J\u0010\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u0014H\u0016J\u0018\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\fH\u0016J \u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u001eH\u0016J\u0012\u0010,\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010\u0014H\u0016J\"\u0010,\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001eH\u0016J*\u0010,\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u001eH\u0016J \u00101\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001eJ*\u00102\u001a\u00020\u001a2\b\u00103\u001a\u0004\u0018\u00010\u00142\u0006\u00100\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001eH\u0016J\u000e\u00106\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u0014J \u00107\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u001eH\u0016J\u000e\u0010:\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u0014J \u0010;\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001eH\u0016J\u0010\u0010<\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u0014H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006="}, d2 = {"Lcom/xh/response/libcommon/base/LibBasePopupWindow;", "Landroid/widget/PopupWindow;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "alpha", "", "getAlpha", "()F", "setAlpha", "(F)V", "alphaBackground", "", "getAlphaBackground", "()Z", "setAlphaBackground", "(Z)V", "getContext", "()Landroid/content/Context;", "mRootView", "Landroid/view/View;", "getMRootView", "()Landroid/view/View;", "setMRootView", "(Landroid/view/View;)V", "dismiss", "", "getDownArrowImage", "Landroid/widget/ImageView;", "getLayoutResId", "", "getUpArrowImage", "initPopupView", "rootView", "initView", "isActFinish", "setBackgroundAlpha", "from", "to", "duration", "show", "view", "trans", "maxHeight", "showAsDropDown", "anchor", "xoff", "yoff", "gravity", "showAsDropDown2", "showAtLocation", "parent", "x", "y", "showAutoAdjustContentViewPosition", "showRight", "marginWidth", "marginTop", "showViewCenter", "showWithNoAdjustLocation", "showWithNoAnimation", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LibBasePopupWindow extends PopupWindow {
    private float alpha;
    private boolean alphaBackground;
    private final Context context;
    private View mRootView;

    public LibBasePopupWindow(Context context) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.alpha = 0.75f;
        initView();
    }

    private final void initView() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Context context = this.context;
        if (context instanceof Activity) {
            DensityUtil.onActivityConfigChange((Activity) context);
        }
        View viewInflate = LayoutInflater.from(this.context).inflate(getLayoutResId(), (ViewGroup) new FrameLayout(this.context), false);
        this.mRootView = viewInflate;
        if (viewInflate == null) {
            dismiss();
            return;
        }
        setContentView(viewInflate);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        update();
        setAnimationStyle(R.style.libcommon_PopupAnimationDown);
        setWidth(-2);
        setHeight(-2);
        View view = this.mRootView;
        Intrinsics.checkNotNull(view);
        initPopupView(view);
    }

    private final boolean isActFinish() {
        Context context = this.context;
        if (context instanceof Activity) {
            return ((Activity) context).isFinishing();
        }
        if (!(context instanceof ContextThemeWrapper)) {
            return false;
        }
        Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
        if (baseContext instanceof Activity) {
            return ((Activity) baseContext).isFinishing();
        }
        return false;
    }

    private final void setBackgroundAlpha(float from, float to, int duration) {
        Context context = this.context;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        final Context context2 = this.context;
        final WindowManager.LayoutParams attributes = ((Activity) context2).getWindow().getAttributes();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(from, to);
        valueAnimatorOfFloat.setDuration(duration);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LibBasePopupWindow.m269setBackgroundAlpha$lambda7(attributes, context2, valueAnimator);
            }
        });
        if (valueAnimatorOfFloat.isRunning()) {
            return;
        }
        valueAnimatorOfFloat.start();
    }

    private static final void m269setBackgroundAlpha$lambda7(WindowManager.LayoutParams layoutParams, Context context, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(context, "$activity");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        layoutParams.alpha = ((Float) animatedValue).floatValue();
        ((Activity) context).getWindow().setAttributes(layoutParams);
    }

    private static final void m270show$lambda1(final LibBasePopupWindow libBasePopupWindow, View view, boolean z) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(libBasePopupWindow, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        View view2 = libBasePopupWindow.mRootView;
        if (view2 == null) {
            return;
        }
        if (view2 != null) {
            view2.measure(0, 0);
        }
        View view3 = libBasePopupWindow.mRootView;
        Integer numValueOf = view3 == null ? null : Integer.valueOf(view3.getMeasuredWidth());
        Intrinsics.checkNotNull(numValueOf);
        libBasePopupWindow.setWidth(numValueOf.intValue());
        View view4 = libBasePopupWindow.mRootView;
        Integer numValueOf2 = view4 != null ? Integer.valueOf(view4.getMeasuredHeight()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        libBasePopupWindow.setHeight(numValueOf2.intValue());
        View view5 = libBasePopupWindow.mRootView;
        if (view5 != null && (viewTreeObserver = view5.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    View mRootView = this.this$0.getMRootView();
                    if (mRootView == null || (viewTreeObserver2 = mRootView.getViewTreeObserver()) == null) {
                        return;
                    }
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                }
            });
        }
        libBasePopupWindow.setAnimationStyle(PopupWindowUtil.isShowUp(view, libBasePopupWindow.mRootView) ? R.style.libcommon_PopupAnimationUp : R.style.libcommon_PopupAnimationDown);
        int[] iArrCalculatePopWindowPos = PopupWindowUtil.calculatePopWindowPos(view, libBasePopupWindow.mRootView);
        Intrinsics.checkNotNullExpressionValue(iArrCalculatePopWindowPos, "calculatePopWindowPos(view, mRootView)");
        if (z) {
            libBasePopupWindow.showAtLocation(view, 0, iArrCalculatePopWindowPos[0] - (view.getWidth() / 2), iArrCalculatePopWindowPos[1]);
        } else {
            libBasePopupWindow.showAtLocation(view, 0, iArrCalculatePopWindowPos[0], iArrCalculatePopWindowPos[1]);
        }
    }

    private static final void m271show$lambda3(final LibBasePopupWindow libBasePopupWindow, int i, View view, boolean z) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(libBasePopupWindow, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        View view2 = libBasePopupWindow.mRootView;
        if (view2 == null) {
            return;
        }
        if (view2 != null) {
            view2.measure(0, 0);
        }
        View view3 = libBasePopupWindow.mRootView;
        Integer numValueOf = view3 == null ? null : Integer.valueOf(view3.getMeasuredWidth());
        Intrinsics.checkNotNull(numValueOf);
        libBasePopupWindow.setWidth(numValueOf.intValue());
        View view4 = libBasePopupWindow.mRootView;
        Integer numValueOf2 = view4 == null ? null : Integer.valueOf(view4.getMeasuredHeight());
        Intrinsics.checkNotNull(numValueOf2);
        if (numValueOf2.intValue() <= i) {
            View view5 = libBasePopupWindow.mRootView;
            Integer numValueOf3 = view5 != null ? Integer.valueOf(view5.getMeasuredHeight()) : null;
            Intrinsics.checkNotNull(numValueOf3);
            i = numValueOf3.intValue();
        }
        libBasePopupWindow.setHeight(i);
        View view6 = libBasePopupWindow.mRootView;
        if (view6 != null && (viewTreeObserver = view6.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    View mRootView = this.this$0.getMRootView();
                    if (mRootView == null || (viewTreeObserver2 = mRootView.getViewTreeObserver()) == null) {
                        return;
                    }
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                }
            });
        }
        libBasePopupWindow.setAnimationStyle(PopupWindowUtil.isShowUp(view, libBasePopupWindow.mRootView) ? R.style.libcommon_PopupAnimationUp : R.style.libcommon_PopupAnimationDown);
        int[] iArrCalculatePopWindowPos = PopupWindowUtil.calculatePopWindowPos(view, libBasePopupWindow.mRootView);
        Intrinsics.checkNotNullExpressionValue(iArrCalculatePopWindowPos, "calculatePopWindowPos(view, mRootView)");
        if (z) {
            libBasePopupWindow.showAtLocation(view, 0, iArrCalculatePopWindowPos[0] - (view.getWidth() / 2), iArrCalculatePopWindowPos[1]);
        } else {
            libBasePopupWindow.showAtLocation(view, 0, iArrCalculatePopWindowPos[0], iArrCalculatePopWindowPos[1]);
        }
    }

    private static final void m272showAsDropDown2$lambda8(LibBasePopupWindow libBasePopupWindow, View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(libBasePopupWindow, "this$0");
        if (libBasePopupWindow.alphaBackground) {
            libBasePopupWindow.setBackgroundAlpha(1.0f, libBasePopupWindow.alpha, 200);
        }
        if (libBasePopupWindow.isActFinish()) {
            return;
        }
        View view2 = libBasePopupWindow.mRootView;
        if (view2 != null) {
            view2.measure(0, 0);
        }
        View view3 = libBasePopupWindow.mRootView;
        Integer numValueOf = view3 == null ? null : Integer.valueOf(view3.getMeasuredHeight());
        Intrinsics.checkNotNull(numValueOf);
        libBasePopupWindow.setHeight(numValueOf.intValue());
        super.showAsDropDown(view, i, i2);
    }

    private static final void m273showAutoAdjustContentViewPosition$lambda6(final LibBasePopupWindow libBasePopupWindow, final View view) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(libBasePopupWindow, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        View view2 = libBasePopupWindow.mRootView;
        if (view2 == null) {
            return;
        }
        if (view2 != null) {
            view2.measure(0, 0);
        }
        View view3 = libBasePopupWindow.mRootView;
        Integer numValueOf = view3 == null ? null : Integer.valueOf(view3.getMeasuredWidth());
        Intrinsics.checkNotNull(numValueOf);
        libBasePopupWindow.setWidth(numValueOf.intValue());
        View view4 = libBasePopupWindow.mRootView;
        Integer numValueOf2 = view4 != null ? Integer.valueOf(view4.getMeasuredHeight()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        libBasePopupWindow.setHeight(numValueOf2.intValue());
        final ImageView upArrowImage = libBasePopupWindow.getUpArrowImage();
        final ImageView downArrowImage = libBasePopupWindow.getDownArrowImage();
        View view5 = libBasePopupWindow.mRootView;
        if (view5 != null && (viewTreeObserver = view5.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    if (upArrowImage != null && downArrowImage != null) {
                        PopupWindowUtil.autoAdjustArrowPos(libBasePopupWindow.getMRootView(), view, upArrowImage, downArrowImage, libBasePopupWindow.isAboveAnchor());
                    }
                    View mRootView = libBasePopupWindow.getMRootView();
                    if (mRootView == null || (viewTreeObserver2 = mRootView.getViewTreeObserver()) == null) {
                        return;
                    }
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                }
            });
        }
        View view6 = libBasePopupWindow.mRootView;
        Intrinsics.checkNotNull(view6);
        libBasePopupWindow.showAsDropDown(view, ((-view6.getMeasuredWidth()) * 5) / 10, 0);
    }

    private static final void m274showRight$lambda0(final LibBasePopupWindow libBasePopupWindow, View view, int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(libBasePopupWindow, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        View view2 = libBasePopupWindow.mRootView;
        if (view2 == null) {
            return;
        }
        if (view2 != null) {
            view2.measure(0, 0);
        }
        View view3 = libBasePopupWindow.mRootView;
        Integer numValueOf = view3 == null ? null : Integer.valueOf(view3.getMeasuredWidth());
        Intrinsics.checkNotNull(numValueOf);
        libBasePopupWindow.setWidth(numValueOf.intValue());
        View view4 = libBasePopupWindow.mRootView;
        Integer numValueOf2 = view4 != null ? Integer.valueOf(view4.getMeasuredHeight()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        libBasePopupWindow.setHeight(numValueOf2.intValue());
        View view5 = libBasePopupWindow.mRootView;
        if (view5 != null && (viewTreeObserver = view5.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    View mRootView = this.this$0.getMRootView();
                    if (mRootView == null || (viewTreeObserver2 = mRootView.getViewTreeObserver()) == null) {
                        return;
                    }
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                }
            });
        }
        libBasePopupWindow.setAnimationStyle(PopupWindowUtil.isShowUp(view, libBasePopupWindow.mRootView) ? R.style.libcommon_PopupAnimationUp : R.style.libcommon_PopupAnimationDown);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        libBasePopupWindow.showAtLocation(view, 0, ((iArr[0] + view.getWidth()) - libBasePopupWindow.getWidth()) + i, iArr[1] + (view.getHeight() / 2) + i2);
    }

    private static final void m275showViewCenter$lambda2(final LibBasePopupWindow libBasePopupWindow, final View view) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(libBasePopupWindow, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        View view2 = libBasePopupWindow.mRootView;
        if (view2 == null) {
            return;
        }
        if (view2 != null) {
            view2.measure(0, 0);
        }
        View view3 = libBasePopupWindow.mRootView;
        Integer numValueOf = view3 == null ? null : Integer.valueOf(view3.getMeasuredWidth());
        Intrinsics.checkNotNull(numValueOf);
        libBasePopupWindow.setWidth(numValueOf.intValue());
        View view4 = libBasePopupWindow.mRootView;
        Integer numValueOf2 = view4 != null ? Integer.valueOf(view4.getMeasuredHeight()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        libBasePopupWindow.setHeight(numValueOf2.intValue());
        final ImageView upArrowImage = libBasePopupWindow.getUpArrowImage();
        final ImageView downArrowImage = libBasePopupWindow.getDownArrowImage();
        View view5 = libBasePopupWindow.mRootView;
        if (view5 != null && (viewTreeObserver = view5.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    if (upArrowImage != null && downArrowImage != null) {
                        PopupWindowUtil.autoAdjustArrowPos(libBasePopupWindow.getMRootView(), view, upArrowImage, downArrowImage, libBasePopupWindow.isAboveAnchor());
                    }
                    View mRootView = libBasePopupWindow.getMRootView();
                    if (mRootView == null || (viewTreeObserver2 = mRootView.getViewTreeObserver()) == null) {
                        return;
                    }
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                }
            });
        }
        libBasePopupWindow.setAnimationStyle(PopupWindowUtil.isShowUp(view, libBasePopupWindow.mRootView) ? R.style.libcommon_BasePopupMiddleShowAnimation : R.style.libcommon_BasePopupMiddleShowAnimationDown);
        libBasePopupWindow.showAsDropDown(view, (view.getWidth() / 2) - (libBasePopupWindow.getWidth() / 2), 0, 0);
    }

    private static final void m276showWithNoAdjustLocation$lambda4(final LibBasePopupWindow libBasePopupWindow, View view, int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(libBasePopupWindow, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        View view2 = libBasePopupWindow.mRootView;
        if (view2 == null) {
            return;
        }
        if (view2 != null) {
            view2.measure(0, 0);
        }
        View view3 = libBasePopupWindow.mRootView;
        Integer numValueOf = view3 == null ? null : Integer.valueOf(view3.getMeasuredWidth());
        Intrinsics.checkNotNull(numValueOf);
        libBasePopupWindow.setWidth(numValueOf.intValue());
        View view4 = libBasePopupWindow.mRootView;
        Integer numValueOf2 = view4 != null ? Integer.valueOf(view4.getMeasuredHeight()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        libBasePopupWindow.setHeight(numValueOf2.intValue());
        View view5 = libBasePopupWindow.mRootView;
        if (view5 != null && (viewTreeObserver = view5.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    View mRootView = this.this$0.getMRootView();
                    if (mRootView == null || (viewTreeObserver2 = mRootView.getViewTreeObserver()) == null) {
                        return;
                    }
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                }
            });
        }
        libBasePopupWindow.setAnimationStyle(PopupWindowUtil.isShowUp(view, libBasePopupWindow.mRootView) ? R.style.libcommon_PopupAnimationUp : R.style.libcommon_PopupAnimationDown);
        libBasePopupWindow.showAsDropDown(view, i, i2);
    }

    private static final void m277showWithNoAnimation$lambda5(final LibBasePopupWindow libBasePopupWindow, View view) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(libBasePopupWindow, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        View view2 = libBasePopupWindow.mRootView;
        if (view2 == null) {
            return;
        }
        if (view2 != null) {
            view2.measure(0, 0);
        }
        View view3 = libBasePopupWindow.mRootView;
        Integer numValueOf = view3 == null ? null : Integer.valueOf(view3.getMeasuredWidth());
        Intrinsics.checkNotNull(numValueOf);
        libBasePopupWindow.setWidth(numValueOf.intValue());
        View view4 = libBasePopupWindow.mRootView;
        Integer numValueOf2 = view4 != null ? Integer.valueOf(view4.getMeasuredHeight()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        libBasePopupWindow.setHeight(numValueOf2.intValue());
        View view5 = libBasePopupWindow.mRootView;
        if (view5 != null && (viewTreeObserver = view5.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    View mRootView = this.this$0.getMRootView();
                    if (mRootView == null || (viewTreeObserver2 = mRootView.getViewTreeObserver()) == null) {
                        return;
                    }
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                }
            });
        }
        libBasePopupWindow.showAsDropDown(view);
    }

    @Override
    public void dismiss() {
        if (this.alphaBackground) {
            setBackgroundAlpha(this.alpha, 1.0f, 200);
        }
        if (isActFinish()) {
            return;
        }
        super.dismiss();
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final boolean getAlphaBackground() {
        return this.alphaBackground;
    }

    public final Context getContext() {
        return this.context;
    }

    public ImageView getDownArrowImage() {
        return null;
    }

    public abstract int getLayoutResId();

    protected final View getMRootView() {
        return this.mRootView;
    }

    public ImageView getUpArrowImage() {
        return null;
    }

    public abstract void initPopupView(View rootView);

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setAlphaBackground(boolean z) {
        this.alphaBackground = z;
    }

    protected final void setMRootView(View view) {
        this.mRootView = view;
    }

    public void show(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        show(view, true);
    }

    public void show(final View view, final boolean trans) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.mRootView == null) {
            return;
        }
        view.post(new Runnable() {
            @Override
            public final void run() {
                LibBasePopupWindow.m270show$lambda1(this.f$0, view, trans);
            }
        });
    }

    public void show(final View view, final boolean trans, final int maxHeight) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.mRootView == null) {
            return;
        }
        view.post(new Runnable() {
            @Override
            public final void run() {
                LibBasePopupWindow.m271show$lambda3(this.f$0, maxHeight, view, trans);
            }
        });
    }

    @Override
    public void showAsDropDown(View anchor) {
        if (this.alphaBackground) {
            setBackgroundAlpha(1.0f, this.alpha, 200);
        }
        if (isActFinish()) {
            return;
        }
        super.showAsDropDown(anchor);
    }

    @Override
    public void showAsDropDown(View anchor, int xoff, int yoff) {
        if (this.alphaBackground) {
            setBackgroundAlpha(1.0f, this.alpha, 200);
        }
        if (isActFinish()) {
            return;
        }
        super.showAsDropDown(anchor, xoff, yoff);
    }

    @Override
    public void showAsDropDown(View anchor, int xoff, int yoff, int gravity) {
        if (this.alphaBackground) {
            setBackgroundAlpha(1.0f, this.alpha, 200);
        }
        if (isActFinish()) {
            return;
        }
        super.showAsDropDown(anchor, xoff, yoff, gravity);
    }

    public final void showAsDropDown2(final View anchor, final int xoff, final int yoff) {
        if (this.mRootView == null || anchor == null) {
            return;
        }
        anchor.post(new Runnable() {
            @Override
            public final void run() {
                LibBasePopupWindow.m272showAsDropDown2$lambda8(this.f$0, anchor, xoff, yoff);
            }
        });
    }

    @Override
    public void showAtLocation(View parent, int gravity, int x, int y) {
        if (this.alphaBackground) {
            setBackgroundAlpha(1.0f, this.alpha, 200);
        }
        if (isActFinish()) {
            return;
        }
        super.showAtLocation(parent, gravity, x, y);
    }

    public final void showAutoAdjustContentViewPosition(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.mRootView == null) {
            return;
        }
        view.post(new Runnable() {
            @Override
            public final void run() {
                LibBasePopupWindow.m273showAutoAdjustContentViewPosition$lambda6(this.f$0, view);
            }
        });
    }

    public void showRight(final View view, final int marginWidth, final int marginTop) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.mRootView == null) {
            return;
        }
        view.post(new Runnable() {
            @Override
            public final void run() {
                LibBasePopupWindow.m274showRight$lambda0(this.f$0, view, marginWidth, marginTop);
            }
        });
    }

    public final void showViewCenter(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.mRootView == null) {
            return;
        }
        view.post(new Runnable() {
            @Override
            public final void run() {
                LibBasePopupWindow.m275showViewCenter$lambda2(this.f$0, view);
            }
        });
    }

    public void showWithNoAdjustLocation(final View view, final int xoff, final int yoff) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.mRootView == null) {
            return;
        }
        view.post(new Runnable() {
            @Override
            public final void run() {
                LibBasePopupWindow.m276showWithNoAdjustLocation$lambda4(this.f$0, view, xoff, yoff);
            }
        });
    }

    public void showWithNoAnimation(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.mRootView == null) {
            return;
        }
        view.post(new Runnable() {
            @Override
            public final void run() {
                LibBasePopupWindow.m277showWithNoAnimation$lambda5(this.f$0, view);
            }
        });
    }
}
