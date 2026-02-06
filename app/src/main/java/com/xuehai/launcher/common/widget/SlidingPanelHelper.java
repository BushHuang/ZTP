package com.xuehai.launcher.common.widget;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.appbar.AppBarLayout;
import com.xuehai.launcher.common.widget.PullZoomFrameLayout;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001NB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0018\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000207H\u0002J\u0018\u00109\u001a\u0002072\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u000207H\u0002J\u0012\u0010=\u001a\u0002072\b\b\u0001\u0010>\u001a\u000207H\u0002J\b\u0010?\u001a\u0004\u0018\u00010@J\u0006\u0010A\u001a\u000205J\u0006\u0010B\u001a\u000205J\b\u0010C\u001a\u000205H\u0002J\b\u0010D\u001a\u000205H\u0002J\u0006\u0010E\u001a\u000205J\u000e\u0010F\u001a\u0002052\u0006\u0010G\u001a\u00020\u0012J\u000e\u0010H\u001a\u0002052\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010I\u001a\u0002052\b\u0010J\u001a\u0004\u0018\u00010@J\u0006\u0010K\u001a\u000205J\u0010\u0010L\u001a\u00020\r2\b\b\u0001\u0010M\u001a\u000207R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006O"}, d2 = {"Lcom/xuehai/launcher/common/widget/SlidingPanelHelper;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)V", "layoutInflater", "Landroid/view/LayoutInflater;", "supportFragmentManager", "Landroidx/fragment/app/FragmentManager;", "(Landroid/view/LayoutInflater;Landroidx/fragment/app/FragmentManager;)V", "behavior", "Lcom/google/android/material/appbar/AppBarLayout$Behavior;", "container", "Landroid/view/View;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "isExpand", "", "()Z", "setExpand", "(Z)V", "isSecondFloorLocked", "getLayoutInflater", "()Landroid/view/LayoutInflater;", "slideCallback", "Lcom/xuehai/launcher/common/widget/SlidingPanelHelper$SlideCallback;", "getSlideCallback", "()Lcom/xuehai/launcher/common/widget/SlidingPanelHelper$SlideCallback;", "setSlideCallback", "(Lcom/xuehai/launcher/common/widget/SlidingPanelHelper$SlideCallback;)V", "slidePanelSubAppBar", "Lcom/google/android/material/appbar/AppBarLayout;", "slidePanelSubContentFrame", "Landroid/widget/FrameLayout;", "slidingDownPanelLayout", "slidingDownTipIv", "Landroid/widget/ImageView;", "slidingDownTipTv", "Landroid/widget/TextView;", "slidingDownZoomView", "Lcom/xuehai/launcher/common/widget/ZoomView;", "slidingMainContentFrame", "slidingPanelPullDownLayout", "Lcom/xuehai/launcher/common/widget/PullZoomFrameLayout;", "slidingPanelPullUpLayout", "slidingUpTipIv", "slidingUpTipTv", "slidingUpZoomLayout", "slidingUpZoomView", "getSupportFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "animatorChangeHeight", "", "height", "", "thresholdHeight", "getColorWithAlpha", "alpha", "", "baseColor", "getDimen", "resId", "getSubFragment", "Landroidx/fragment/app/Fragment;", "gotoFirstFloor", "gotoSecondFloor", "initPullDownView", "initPullUpView", "initPullView", "lockSecondFloor", "isLock", "setExpanded", "setSubFrame", "showFragment", "startAnimation", "wrapContentView", "layoutResId", "SlideCallback", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SlidingPanelHelper {
    private AppBarLayout.Behavior behavior;
    private final View container;
    private final Context context;
    private boolean isExpand;
    private boolean isSecondFloorLocked;
    private final LayoutInflater layoutInflater;
    private SlideCallback slideCallback;
    private final AppBarLayout slidePanelSubAppBar;
    private final FrameLayout slidePanelSubContentFrame;
    private final FrameLayout slidingDownPanelLayout;
    private final ImageView slidingDownTipIv;
    private final TextView slidingDownTipTv;
    private final ZoomView slidingDownZoomView;
    private final FrameLayout slidingMainContentFrame;
    private final PullZoomFrameLayout slidingPanelPullDownLayout;
    private final PullZoomFrameLayout slidingPanelPullUpLayout;
    private final ImageView slidingUpTipIv;
    private final TextView slidingUpTipTv;
    private final View slidingUpZoomLayout;
    private final ZoomView slidingUpZoomView;
    private final FragmentManager supportFragmentManager;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/common/widget/SlidingPanelHelper$SlideCallback;", "", "slideToSecondFloor", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface SlideCallback {
        void slideToSecondFloor();
    }

    public SlidingPanelHelper(LayoutInflater layoutInflater, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(fragmentManager, "supportFragmentManager");
        this.layoutInflater = layoutInflater;
        this.supportFragmentManager = fragmentManager;
        this.context = layoutInflater.getContext();
        View viewInflate = this.layoutInflater.inflate(R.layout.sliding_panel_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "layoutInflater.inflate(R…iding_panel_layout, null)");
        this.container = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.slidingMainContentFrame);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "container.findViewById(R….slidingMainContentFrame)");
        this.slidingMainContentFrame = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = this.container.findViewById(R.id.slidingDownPanelLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "container.findViewById(R…d.slidingDownPanelLayout)");
        this.slidingDownPanelLayout = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = this.container.findViewById(R.id.slidingPanelPullDownLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "container.findViewById(R…idingPanelPullDownLayout)");
        this.slidingPanelPullDownLayout = (PullZoomFrameLayout) viewFindViewById3;
        View viewFindViewById4 = this.container.findViewById(R.id.slidingDownZoomView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "container.findViewById(R.id.slidingDownZoomView)");
        this.slidingDownZoomView = (ZoomView) viewFindViewById4;
        View viewFindViewById5 = this.container.findViewById(R.id.slidingDownTipTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "container.findViewById(R.id.slidingDownTipTv)");
        this.slidingDownTipTv = (TextView) viewFindViewById5;
        View viewFindViewById6 = this.container.findViewById(R.id.slidingDownTipIv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "container.findViewById(R.id.slidingDownTipIv)");
        this.slidingDownTipIv = (ImageView) viewFindViewById6;
        View viewFindViewById7 = this.container.findViewById(R.id.slidingPanelPullUpLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "container.findViewById(R…slidingPanelPullUpLayout)");
        this.slidingPanelPullUpLayout = (PullZoomFrameLayout) viewFindViewById7;
        View viewFindViewById8 = this.container.findViewById(R.id.slidingUpZoomLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "container.findViewById(R.id.slidingUpZoomLayout)");
        this.slidingUpZoomLayout = viewFindViewById8;
        View viewFindViewById9 = this.container.findViewById(R.id.slidingUpZoomView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "container.findViewById(R.id.slidingUpZoomView)");
        this.slidingUpZoomView = (ZoomView) viewFindViewById9;
        View viewFindViewById10 = this.container.findViewById(R.id.slidingUpTipTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "container.findViewById(R.id.slidingUpTipTv)");
        this.slidingUpTipTv = (TextView) viewFindViewById10;
        View viewFindViewById11 = this.container.findViewById(R.id.slidingUpTipIv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "container.findViewById(R.id.slidingUpTipIv)");
        this.slidingUpTipIv = (ImageView) viewFindViewById11;
        View viewFindViewById12 = this.container.findViewById(R.id.slidePanelSubAppBar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "container.findViewById(R.id.slidePanelSubAppBar)");
        this.slidePanelSubAppBar = (AppBarLayout) viewFindViewById12;
        if (Build.VERSION.SDK_INT >= 21) {
            this.slidePanelSubAppBar.setNestedScrollingEnabled(false);
        }
        this.slidePanelSubAppBar.post(new Runnable() {
            @Override
            public final void run() {
                SlidingPanelHelper.m551_init_$lambda0(this.f$0);
            }
        });
        this.slidePanelSubAppBar.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            @Override
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                SlidingPanelHelper.m552_init_$lambda1(this.f$0, appBarLayout, i);
            }
        });
        View viewFindViewById13 = this.container.findViewById(R.id.slidingPanelSubContentFrame);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "container.findViewById(R…dingPanelSubContentFrame)");
        this.slidePanelSubContentFrame = (FrameLayout) viewFindViewById13;
    }

    public SlidingPanelHelper(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        LayoutInflater layoutInflater = fragmentActivity.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "activity.layoutInflater");
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "activity.supportFragmentManager");
        this(layoutInflater, supportFragmentManager);
    }

    private static final void m551_init_$lambda0(SlidingPanelHelper slidingPanelHelper) {
        Intrinsics.checkNotNullParameter(slidingPanelHelper, "this$0");
        ViewGroup.LayoutParams layoutParams = slidingPanelHelper.slidePanelSubAppBar.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        }
        AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        slidingPanelHelper.behavior = behavior;
        if (behavior != null) {
            behavior.setDragCallback(new AppBarLayout.Behavior.DragCallback() {
                @Override
                public boolean canDrag(AppBarLayout appBarLayout) {
                    Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                    return false;
                }
            });
        }
    }

    private static final void m552_init_$lambda1(SlidingPanelHelper slidingPanelHelper, AppBarLayout appBarLayout, int i) {
        Intrinsics.checkNotNullParameter(slidingPanelHelper, "this$0");
        if (Math.abs(i) == appBarLayout.getHeight()) {
            slidingPanelHelper.slidePanelSubAppBar.setVisibility(8);
        } else {
            slidingPanelHelper.slidePanelSubAppBar.setVisibility(0);
        }
    }

    private final void animatorChangeHeight(int height, int thresholdHeight) {
        ViewGroup.LayoutParams layoutParams = this.slidingDownPanelLayout.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.slidingDownZoomView.getLayoutParams();
        layoutParams.height = height;
        layoutParams2.height = height;
        this.slidingDownPanelLayout.setLayoutParams(layoutParams);
        this.slidingDownZoomView.setLayoutParams(layoutParams2);
        float f = (height * 1.0f) / thresholdHeight;
        int i = R.string.drop_down_join_study;
        int i2 = R.mipmap.drop_down;
        this.slidingDownTipTv.setTextColor(getColorWithAlpha(f, Color.parseColor("#ffffff")));
        this.slidingDownTipTv.setText(i);
        this.slidingDownTipIv.setImageResource(i2);
        this.slidingDownTipIv.setAlpha(f);
    }

    private final int getColorWithAlpha(float alpha, int baseColor) {
        return (Math.min(255, Math.max(0, (int) (alpha * 255))) << 24) + (baseColor & 16777215);
    }

    private final int getDimen(int resId) {
        return this.context.getResources().getDimensionPixelSize(resId);
    }

    private final void initPullDownView() {
        int dimen = getDimen(R.dimen.dp_108);
        final int dimen2 = getDimen(R.dimen.dp_72);
        ViewExtKt.gone(this.slidePanelSubAppBar);
        this.slidingPanelPullDownLayout.setEnableZoom(false);
        this.slidingPanelPullDownLayout.setSensitive(1.5f);
        this.slidingPanelPullDownLayout.setZoomTime(500);
        this.slidingPanelPullDownLayout.setMaxZoomHeight(dimen);
        this.slidingPanelPullDownLayout.setThresholdHeight(dimen2);
        this.slidingPanelPullDownLayout.setOnPullZoomListener(new PullZoomFrameLayout.OnPullZoomListener() {
            @Override
            public void onPullZoom(int originHeight, int currentHeight) {
                ZoomView zoomView = SlidingPanelHelper.this.slidingDownZoomView;
                ViewGroup.LayoutParams layoutParams = zoomView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.height = currentHeight;
                zoomView.setLayoutParams(layoutParams2);
                int i = R.string.drop_down_join_study;
                int i2 = R.mipmap.drop_down;
                int i3 = dimen2;
                float f = 1.0f;
                if (currentHeight >= i3) {
                    i = R.string.drop_down_join_study_release;
                    i2 = R.mipmap.drop_up;
                } else {
                    f = (currentHeight * 1.0f) / i3;
                }
                SlidingPanelHelper.this.slidingDownTipTv.setTextColor(SlidingPanelHelper.this.getColorWithAlpha(f, Color.parseColor("#ffffff")));
                SlidingPanelHelper.this.slidingDownTipTv.setText(i);
                SlidingPanelHelper.this.slidingDownTipIv.setImageResource(i2);
                SlidingPanelHelper.this.slidingDownTipIv.setAlpha(f);
            }

            @Override
            public void startScrollPage() {
                super.startScrollPage();
                SlidingPanelHelper.this.gotoSecondFloor();
            }
        });
    }

    private final void initPullUpView() {
        int dimen = getDimen(R.dimen.dp_144);
        final int dimen2 = getDimen(R.dimen.dp_120);
        ViewExtKt.onClick(this.slidingUpZoomView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                SlidingPanelHelper.this.setExpand(!r3.getIsExpand());
                SlidingPanelHelper.this.slidePanelSubAppBar.setExpanded(SlidingPanelHelper.this.getIsExpand(), true);
            }
        });
        this.slidingPanelPullUpLayout.setEnableZoom(false);
        this.slidingPanelPullUpLayout.setMaxZoomHeight(dimen);
        this.slidingPanelPullUpLayout.setThresholdHeight(dimen2);
        this.slidingPanelPullUpLayout.setFooter(true);
        this.slidingPanelPullUpLayout.setOnPullZoomListener(new PullZoomFrameLayout.OnPullZoomListener() {
            @Override
            public void onPullZoom(int originHeight, int currentHeight) {
                ZoomView zoomView = SlidingPanelHelper.this.slidingUpZoomView;
                ViewGroup.LayoutParams layoutParams = zoomView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.height = currentHeight;
                zoomView.setLayoutParams(layoutParams2);
                int i = R.string.pull_down_join_education;
                int i2 = R.mipmap.drop_down;
                int i3 = dimen2;
                float f = 1.0f;
                if (currentHeight >= i3) {
                    i = R.string.pull_down_join_education_release;
                    i2 = R.mipmap.drop_up;
                } else {
                    f = (currentHeight * 1.0f) / i3;
                }
                SlidingPanelHelper.this.slidingUpTipTv.setTextColor(SlidingPanelHelper.this.getColorWithAlpha(f, Color.parseColor("#ffffff")));
                SlidingPanelHelper.this.slidingUpTipTv.setText(i);
                SlidingPanelHelper.this.slidingUpTipIv.setImageResource(i2);
                SlidingPanelHelper.this.slidingUpTipIv.setAlpha(f);
            }

            @Override
            public void startScrollPage() {
                super.startScrollPage();
                SlidingPanelHelper.this.gotoFirstFloor();
            }
        });
    }

    private static final void m554startAnimation$lambda3(SlidingPanelHelper slidingPanelHelper, int i, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(slidingPanelHelper, "this$0");
        Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        slidingPanelHelper.animatorChangeHeight(((Integer) animatedValue).intValue(), i);
    }

    private static final void m555startAnimation$lambda4(SlidingPanelHelper slidingPanelHelper, int i, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(slidingPanelHelper, "this$0");
        Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        slidingPanelHelper.animatorChangeHeight(((Integer) animatedValue).intValue(), i);
    }

    public final LayoutInflater getLayoutInflater() {
        return this.layoutInflater;
    }

    public final SlideCallback getSlideCallback() {
        return this.slideCallback;
    }

    public final Fragment getSubFragment() {
        return this.supportFragmentManager.findFragmentById(R.id.slidingPanelSubContentFrame);
    }

    public final FragmentManager getSupportFragmentManager() {
        return this.supportFragmentManager;
    }

    public final void gotoFirstFloor() {
        if (this.isSecondFloorLocked) {
            return;
        }
        this.isExpand = false;
        this.slidePanelSubAppBar.setExpanded(false, true);
    }

    public final void gotoSecondFloor() {
        this.slidePanelSubAppBar.setExpanded(true, true);
        this.isExpand = true;
        ViewExtKt.visible(this.slidePanelSubAppBar);
        SlideCallback slideCallback = this.slideCallback;
        if (slideCallback != null) {
            slideCallback.slideToSecondFloor();
        }
    }

    public final void initPullView() {
        initPullDownView();
        initPullUpView();
    }

    public final boolean getIsExpand() {
        return this.isExpand;
    }

    public final void lockSecondFloor(boolean isLock) {
        this.isSecondFloorLocked = isLock;
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) this.slidePanelSubAppBar.getLayoutParams();
        if (isLock) {
            if (layoutParams != null) {
                layoutParams.setBehavior(null);
            }
            this.slidePanelSubAppBar.setLayoutParams(layoutParams);
            ViewExtKt.invisible(this.slidingUpZoomLayout);
            return;
        }
        if (layoutParams != null) {
            layoutParams.setBehavior(this.behavior);
        }
        this.slidePanelSubAppBar.setLayoutParams(layoutParams);
        ViewExtKt.visible(this.slidingUpZoomLayout);
    }

    public final void setExpand(boolean z) {
        this.isExpand = z;
    }

    public final void setExpanded(boolean isExpand) {
        this.slidePanelSubAppBar.setExpanded(isExpand);
        if (this.isSecondFloorLocked) {
            this.slidingPanelPullDownLayout.setEnableZoom(false);
            this.slidingPanelPullUpLayout.setEnableZoom(false);
        } else {
            this.slidingPanelPullDownLayout.setEnableZoom(isExpand);
            this.slidingPanelPullUpLayout.setEnableZoom(true);
        }
    }

    public final void setSlideCallback(SlideCallback slideCallback) {
        this.slideCallback = slideCallback;
    }

    public final void setSubFrame(final Fragment showFragment) {
        final Fragment subFragment = getSubFragment();
        if (showFragment == null) {
            if (subFragment != null) {
                AppCompatActivityExtKt.transact(this.supportFragmentManager, new Function1<FragmentTransaction, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(FragmentTransaction fragmentTransaction) {
                        invoke2(fragmentTransaction);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(FragmentTransaction fragmentTransaction) {
                        Intrinsics.checkNotNullParameter(fragmentTransaction, "$this$transact");
                        fragmentTransaction.remove(subFragment);
                    }
                });
            }
        } else if (Intrinsics.areEqual(showFragment, subFragment) && subFragment.isAdded()) {
            AppCompatActivityExtKt.transact(this.supportFragmentManager, new Function1<FragmentTransaction, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(FragmentTransaction fragmentTransaction) {
                    invoke2(fragmentTransaction);
                    return Unit.INSTANCE;
                }

                public final void invoke2(FragmentTransaction fragmentTransaction) {
                    Intrinsics.checkNotNullParameter(fragmentTransaction, "$this$transact");
                    fragmentTransaction.show(subFragment);
                }
            });
        } else {
            AppCompatActivityExtKt.transact(this.supportFragmentManager, new Function1<FragmentTransaction, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(FragmentTransaction fragmentTransaction) {
                    invoke2(fragmentTransaction);
                    return Unit.INSTANCE;
                }

                public final void invoke2(FragmentTransaction fragmentTransaction) {
                    Intrinsics.checkNotNullParameter(fragmentTransaction, "$this$transact");
                    fragmentTransaction.replace(R.id.slidingPanelSubContentFrame, showFragment);
                }
            });
        }
    }

    public final void startAnimation() {
        AnimatorSet animatorSet = new AnimatorSet();
        final int dimen = getDimen(R.dimen.dp_72);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, dimen);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(dimen, dimen);
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(dimen, 0);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SlidingPanelHelper.m554startAnimation$lambda3(this.f$0, dimen, valueAnimator);
            }
        });
        valueAnimatorOfInt3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SlidingPanelHelper.m555startAnimation$lambda4(this.f$0, dimen, valueAnimator);
            }
        });
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt2.setDuration(3000L);
        valueAnimatorOfInt3.setDuration(500L);
        animatorSet.playSequentially(valueAnimatorOfInt, valueAnimatorOfInt2, valueAnimatorOfInt3);
        animatorSet.start();
        this.slidingPanelPullDownLayout.setAnimatorSet(animatorSet);
    }

    public final View wrapContentView(int layoutResId) {
        this.layoutInflater.inflate(layoutResId, this.slidingMainContentFrame);
        return this.container;
    }
}
