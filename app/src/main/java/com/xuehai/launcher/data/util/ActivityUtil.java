package com.xuehai.launcher.data.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.component.MyLog;
import java.io.File;

public class ActivityUtil {
    private static void finish(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.finish();
    }

    public static void finish(Context context) {
        if (context instanceof Activity) {
            finish((Activity) context);
        }
    }

    public static void finish(Context context, int i) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.setResult(i);
            activity.finish();
        }
    }

    public static void finish(Context context, Intent intent, int i) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.setResult(i, intent);
            activity.finish();
        }
    }

    private static Intent getIntent(Context context, Class<?> cls, Intent intent) {
        if (intent == null) {
            intent = new Intent();
        }
        if (cls != null) {
            intent.setClass(context, cls);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    public static File getPrivateDir(Context context) {
        return Build.VERSION.SDK_INT >= 24 ? context.getDataDir() : context.getFilesDir().getParentFile();
    }

    public static void makeCustomAnimation(Activity activity, Class<?> cls, int i, int i2) {
        startActivityForAnim(activity, cls, ActivityOptionsCompat.makeCustomAnimation(activity, i, i2));
    }

    public static void makeScaleUpAnimation(Activity activity, Class<?> cls, View view, int i, int i2, int i3, int i4) {
        startActivityForAnim(activity, cls, ActivityOptionsCompat.makeScaleUpAnimation(view, i, i2, i3, i4));
    }

    public static void makeSceneTransitionAnimation(Activity activity, Class<?> cls, View view, String str) {
        startActivityForAnim(activity, cls, ActivityOptionsCompat.makeSceneTransitionAnimation(activity, view, str));
    }

    @SafeVarargs
    public static void makeSceneTransitionAnimation(Activity activity, Class<?> cls, Pair<View, String>... pairArr) {
        startActivityForAnim(activity, cls, ActivityOptionsCompat.makeSceneTransitionAnimation(activity, pairArr));
    }

    public static void makeThumbnailScaleUpAnimation(Activity activity, Class<?> cls, View view, Bitmap bitmap, int i, int i2) {
        startActivityForAnim(activity, cls, ActivityOptionsCompat.makeThumbnailScaleUpAnimation(view, bitmap, i, i2));
    }

    public static void startActivity(Context context, Intent intent) {
        startActivity(context, (Class<?>) null, intent);
    }

    public static void startActivity(Context context, Class<?> cls) {
        startActivity(context, cls, false);
    }

    public static void startActivity(Context context, Class<?> cls, Intent intent) {
        startActivity(context, cls, intent, false);
    }

    public static void startActivity(Context context, Class<?> cls, Intent intent, boolean z) {
        try {
            context.startActivity(getIntent(context, cls, intent));
            if (z && (context instanceof Activity)) {
                finish((Activity) context);
            }
        } catch (Throwable th) {
            MyLog.e("[Lc]::App", "打开应用界面失败 startActivity 发生异常 ", th);
            CustomToast.showToast("打开应用界面失败");
        }
    }

    public static void startActivity(Context context, Class<?> cls, boolean z) {
        startActivity(context, cls, null, z);
    }

    public static void startActivity(Fragment fragment, Class<?> cls) {
        fragment.startActivityForResult(getIntent(fragment.getActivity(), cls, null), 1);
    }

    public static void startActivity(Fragment fragment, Class<?> cls, Intent intent) {
        fragment.startActivityForResult(getIntent(fragment.getActivity(), cls, intent), 1);
    }

    public static void startActivityForAnim(Activity activity, Class<?> cls, ActivityOptionsCompat activityOptionsCompat) {
        startActivityForAnim(activity, cls, activityOptionsCompat, null);
    }

    public static void startActivityForAnim(Activity activity, Class<?> cls, ActivityOptionsCompat activityOptionsCompat, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 16) {
            startActivity(activity, cls);
            return;
        }
        Intent intent = new Intent(activity, cls);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        activity.startActivity(intent, activityOptionsCompat.toBundle());
    }

    public static void startActivityForResult(Context context, Intent intent, int i) {
        startActivityForResult(context, (Class<?>) null, intent, i, false);
    }

    public static void startActivityForResult(Context context, Class<?> cls, int i) {
        startActivityForResult(context, cls, (Intent) null, i, false);
    }

    public static void startActivityForResult(Context context, Class<?> cls, Intent intent, int i) {
        startActivityForResult(context, cls, intent, i, false);
    }

    public static void startActivityForResult(Context context, Class<?> cls, Intent intent, int i, boolean z) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.startActivityForResult(getIntent(context, cls, intent), i);
            if (z) {
                finish(activity);
            }
        }
    }

    public static void startActivityForResult(Fragment fragment, Intent intent, int i) {
        startActivityForResult(fragment, (Class<?>) null, intent, i, false);
    }

    public static void startActivityForResult(Fragment fragment, Class<?> cls, int i) {
        startActivityForResult(fragment, cls, (Intent) null, i, false);
    }

    public static void startActivityForResult(Fragment fragment, Class<?> cls, Intent intent, int i) {
        startActivityForResult(fragment, cls, intent, i, false);
    }

    public static void startActivityForResult(Fragment fragment, Class<?> cls, Intent intent, int i, boolean z) {
        fragment.startActivityForResult(getIntent(fragment.getActivity(), cls, intent), i);
        if (z) {
            finish((Activity) fragment.getActivity());
        }
    }
}
