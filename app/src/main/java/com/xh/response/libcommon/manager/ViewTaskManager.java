package com.xh.response.libcommon.manager;

import android.app.Activity;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u000fJ\u0014\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xh/response/libcommon/manager/ViewTaskManager;", "", "()V", "activityStack", "Ljava/util/Stack;", "Landroid/app/Activity;", "getActivity", "name", "", "getActivityAtIndex", "index", "", "getFirstActivity", "getLastActivity", "pop", "", "act", "popAllActivity", "popToActivities", "names", "", "popToActivity", "popWithoutFinish", "push", "Companion", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ViewTaskManager {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<ViewTaskManager> instance$delegate = LazyKt.lazy(new Function0<ViewTaskManager>() {
        @Override
        public final ViewTaskManager invoke() {
            return new ViewTaskManager(null);
        }
    });
    private final Stack<Activity> activityStack;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/xh/response/libcommon/manager/ViewTaskManager$Companion;", "", "()V", "instance", "Lcom/xh/response/libcommon/manager/ViewTaskManager;", "getInstance", "()Lcom/xh/response/libcommon/manager/ViewTaskManager;", "instance$delegate", "Lkotlin/Lazy;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ViewTaskManager getInstance() {
            return (ViewTaskManager) ViewTaskManager.instance$delegate.getValue();
        }
    }

    private ViewTaskManager() {
        this.activityStack = new Stack<>();
    }

    public ViewTaskManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final Activity getActivityAtIndex(int index) {
        int size = this.activityStack.size();
        if (index < 0 || index >= size) {
            return null;
        }
        return this.activityStack.get(index);
    }

    public final Activity getActivity(String name) {
        int size;
        String str = name;
        if (!TextUtils.isEmpty(str) && this.activityStack.size() - 1 >= 0) {
            while (true) {
                int i = size - 1;
                Activity activity = this.activityStack.get(size);
                if (activity != null && TextUtils.equals(str, activity.getClass().getName())) {
                    return activity;
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        return null;
    }

    public final Activity getFirstActivity() {
        return getActivityAtIndex(0);
    }

    public final Activity getLastActivity() {
        return getActivityAtIndex(this.activityStack.size() - 1);
    }

    public final void pop() {
        Activity activityPop = this.activityStack.pop();
        if (activityPop == null) {
            return;
        }
        activityPop.finish();
    }

    public final void pop(Activity act) {
        Intrinsics.checkNotNullParameter(act, "act");
        popWithoutFinish(act);
        act.finish();
    }

    public final void popAllActivity() {
        Iterator<T> it = this.activityStack.iterator();
        while (it.hasNext()) {
            ((Activity) it.next()).finish();
        }
        this.activityStack.clear();
    }

    public final void popToActivities(List<String> names) {
        Intrinsics.checkNotNullParameter(names, "names");
        int size = this.activityStack.size() - 1;
        if (1 > size) {
            return;
        }
        while (true) {
            int i = size - 1;
            Activity activity = this.activityStack.get(size);
            if (names.contains(activity.getClass().getName())) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            pop(activity);
            if (1 > i) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final void popToActivity(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int size = this.activityStack.size() - 1;
        if (1 > size) {
            return;
        }
        while (true) {
            int i = size - 1;
            Activity activity = this.activityStack.get(size);
            if (TextUtils.equals(name, activity.getClass().getName())) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            pop(activity);
            if (1 > i) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final void popWithoutFinish(Activity act) {
        Intrinsics.checkNotNullParameter(act, "act");
        this.activityStack.remove(act);
    }

    public final void push(Activity act) {
        Intrinsics.checkNotNullParameter(act, "act");
        this.activityStack.push(act);
    }
}
