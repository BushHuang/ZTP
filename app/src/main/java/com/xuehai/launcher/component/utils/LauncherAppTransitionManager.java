package com.xuehai.launcher.component.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityOptionsCompat;
import com.xuehai.launcher.component.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/component/utils/LauncherAppTransitionManager;", "", "()V", "exit_anim_key", "", "getActivityExitBundle", "Landroid/os/Bundle;", "getActivityLaunchOptions", "Landroidx/core/app/ActivityOptionsCompat;", "activity", "Landroid/app/Activity;", "viewContext", "Landroid/content/Context;", "overridePendingTransition", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LauncherAppTransitionManager {
    public static final LauncherAppTransitionManager INSTANCE = new LauncherAppTransitionManager();
    private static final String exit_anim_key = "exit_anim";

    private LauncherAppTransitionManager() {
    }

    public static ActivityOptionsCompat getActivityLaunchOptions$default(LauncherAppTransitionManager launcherAppTransitionManager, Activity activity, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            activity = null;
        }
        return launcherAppTransitionManager.getActivityLaunchOptions(activity, context);
    }

    public final Bundle getActivityExitBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("exit_anim", R.anim.task_close_exit_anim);
        return bundle;
    }

    public final ActivityOptionsCompat getActivityLaunchOptions(Activity activity, Context viewContext) {
        Intrinsics.checkNotNullParameter(viewContext, "viewContext");
        ActivityOptionsCompat activityOptionsCompatMakeCustomAnimation = ActivityOptionsCompat.makeCustomAnimation(viewContext, R.anim.task_open_enter_anim, R.anim.no_anim);
        Intrinsics.checkNotNullExpressionValue(activityOptionsCompatMakeCustomAnimation, "makeCustomAnimation(\n   … R.anim.no_anim\n        )");
        return activityOptionsCompatMakeCustomAnimation;
    }

    public final void overridePendingTransition(Activity activity) {
        Bundle extras;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = activity.getIntent();
        int i = -1;
        if (intent != null && (extras = intent.getExtras()) != null) {
            i = extras.getInt("exit_anim", -1);
        }
        if (i > 0) {
            activity.overridePendingTransition(R.anim.no_anim, i);
        }
    }
}
