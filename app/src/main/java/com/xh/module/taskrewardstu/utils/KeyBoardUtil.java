package com.xh.module.taskrewardstu.utils;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/xh/module/taskrewardstu/utils/KeyBoardUtil;", "", "()V", "isKeyboardShown", "", "context", "Landroid/content/Context;", "rootView", "Landroid/view/View;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class KeyBoardUtil {
    public static final KeyBoardUtil INSTANCE = new KeyBoardUtil();

    private KeyBoardUtil() {
    }

    public final boolean isKeyboardShown(Context context, View rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Rect rect = new Rect();
        if (rootView != null) {
            rootView.getWindowVisibleDisplayFrame(rect);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "context.resources.displayMetrics");
        return ((float) (SizeUtils.INSTANCE.getScreenHeight(context) - rect.bottom)) > ((float) 100) * displayMetrics.density;
    }
}
