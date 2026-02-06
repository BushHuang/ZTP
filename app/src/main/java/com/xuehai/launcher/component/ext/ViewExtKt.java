package com.xuehai.launcher.component.ext;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import com.xuehai.launcher.common.base.XhApplication;
import com.zaze.utils.ZOnClickHelper;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004\u001a \u0010\b\u001a\u00020\u0001*\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u001a\u0012\u0010\r\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u000e\u001a\u00020\f\u001a\u0019\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012\u001a\n\u0010\u0013\u001a\u00020\u0001*\u00020\u0014\u001a\n\u0010\u0015\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0016"}, d2 = {"doubleClick", "", "Landroid/view/View;", "block", "Lkotlin/Function1;", "gone", "invisible", "onClick", "setImageResAndTintList", "Landroid/widget/ImageView;", "resPair", "Lkotlin/Pair;", "", "setImageTintRes", "tintColor", "showView", "show", "", "(Landroid/view/View;Ljava/lang/Boolean;)V", "toast", "", "visible", "component_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ViewExtKt {
    public static final void doubleClick(View view, Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        view.setClickable(true);
        view.setOnTouchListener(new View.OnTouchListener(view, function1) {
            private final GestureDetector gestureDetector;

            {
                this.gestureDetector = new GestureDetector(view.getContext(), new GestureDetector.SimpleOnGestureListener() {
                    @Override
                    public boolean onDoubleTap(MotionEvent e) {
                        boolean zOnDoubleTap = super.onDoubleTap(e);
                        function1.invoke(view);
                        return zOnDoubleTap;
                    }
                });
            }

            public final GestureDetector getGestureDetector() {
                return this.gestureDetector;
            }

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return this.gestureDetector.onTouchEvent(event);
            }
        });
    }

    public static final void gone(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 8) {
            view.setVisibility(8);
        }
    }

    public static final void invisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 4) {
            view.setVisibility(4);
        }
    }

    public static final void onClick(View view, final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ZOnClickHelper.setOnClickListener(view, new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                ViewExtKt.m571onClick$lambda0(function1, view2);
            }
        });
    }

    private static final void m571onClick$lambda0(Function1 function1, View view) {
        Intrinsics.checkNotNullParameter(function1, "$block");
        Intrinsics.checkNotNullExpressionValue(view, "it");
        function1.invoke(view);
    }

    public static final void setImageResAndTintList(ImageView imageView, Pair<Integer, Integer> pair) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (pair != null && (iIntValue2 = pair.getFirst().intValue()) > 0) {
            imageView.setImageResource(iIntValue2);
        }
        if (pair == null || (iIntValue = pair.getSecond().intValue()) <= 0) {
            return;
        }
        ImageViewCompat.setImageTintList(imageView, ContextCompat.getColorStateList(imageView.getContext(), iIntValue));
    }

    public static final void setImageTintRes(ImageView imageView, int i) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (i > 0) {
            ImageViewCompat.setImageTintList(imageView, ContextCompat.getColorStateList(imageView.getContext(), i));
        }
    }

    public static final void showView(View view, Boolean bool) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            visible(view);
        } else {
            gone(view);
        }
    }

    public static final void toast(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Toast.makeText(XhApplication.mContext, str, 0).show();
    }

    public static final void visible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }
}
