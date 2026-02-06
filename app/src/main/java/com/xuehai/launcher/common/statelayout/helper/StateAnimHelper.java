package com.xuehai.launcher.common.statelayout.helper;

import android.view.View;
import android.view.animation.Animation;
import com.xuehai.launcher.common.statelayout.anim.StateViewAlphaScaleAnimProvider;
import com.xuehai.launcher.common.statelayout.anim.StateViewAnimProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/common/statelayout/helper/StateAnimHelper;", "", "()V", "switchViewByAnim", "", "useAnimation", "", "stateViewAnimProvider", "Lcom/xuehai/launcher/common/statelayout/anim/StateViewAnimProvider;", "fromView", "Landroid/view/View;", "toView", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StateAnimHelper {
    public static final StateAnimHelper INSTANCE = new StateAnimHelper();

    private StateAnimHelper() {
    }

    @JvmStatic
    public static final void switchViewByAnim(boolean useAnimation, StateViewAnimProvider stateViewAnimProvider, final View fromView, View toView) {
        if (fromView == toView) {
            return;
        }
        if (!useAnimation) {
            if (fromView != null) {
                fromView.setVisibility(8);
            }
            if (toView != null) {
                toView.setVisibility(0);
                return;
            }
            return;
        }
        if (stateViewAnimProvider == null) {
            stateViewAnimProvider = new StateViewAlphaScaleAnimProvider();
        }
        Animation animationHideAnimation = stateViewAnimProvider.hideAnimation();
        Animation animationShowAnimation = stateViewAnimProvider.showAnimation();
        if (fromView != null) {
            animationHideAnimation.setAnimationListener(new Animation.AnimationListener() {
                @Override
                public void onAnimationEnd(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    fromView.setVisibility(8);
                }

                @Override
                public void onAnimationRepeat(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override
                public void onAnimationStart(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
            animationHideAnimation.setFillAfter(false);
            fromView.startAnimation(animationHideAnimation);
        }
        if (toView != null) {
            if (toView.getVisibility() != 0) {
                toView.setVisibility(0);
            }
            animationShowAnimation.setFillAfter(false);
            toView.startAnimation(animationShowAnimation);
        }
    }
}
