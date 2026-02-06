package com.xuehai.launcher.data.util.plugins;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.task.Task;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0007J\b\u0010\u0017\u001a\u00020\u0015H\u0007J\u001a\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007J\u001a\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0007J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0006H\u0007J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u000e\u0010 \u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nJ\b\u0010!\u001a\u00020\u0015H\u0003J\u0012\u0010\"\u001a\u00020\u00152\b\b\u0002\u0010#\u001a\u00020\u001aH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0002R\u0018\u0010\u0011\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u0002¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/data/util/plugins/TaskPlugins;", "", "()V", "TAG", "", "looperRunnable", "Ljava/lang/Runnable;", "looperTasks", "Ljava/util/HashSet;", "Ljava/lang/ref/WeakReference;", "Lcom/xuehai/launcher/data/util/plugins/LooperTask;", "Lkotlin/collections/HashSet;", "needLog", "", "taskHandler", "Landroid/os/Handler;", "getTaskHandler$annotations", "taskThread", "Landroid/os/HandlerThread;", "getTaskThread$annotations", "addLooperTask", "", "runnable", "clearAllTask", "postTask", "delay", "", "what", "", "removeLooperTask", "removeTask", "command", "replaceLooperTask", "runLooper", "startLooper", "startAt", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskPlugins {
    private static final String TAG = "[Lc]::TaskPlugins";
    private static final Runnable looperRunnable;
    private static final boolean needLog = false;
    private static volatile Handler taskHandler;
    private static volatile HandlerThread taskThread;
    public static final TaskPlugins INSTANCE = new TaskPlugins();
    private static final HashSet<WeakReference<LooperTask>> looperTasks = new HashSet<>();

    static {
        HandlerThread handlerThread = new HandlerThread("launcher_task_thread");
        handlerThread.start();
        taskThread = handlerThread;
        taskHandler = new Handler(taskThread.getLooper());
        looperRunnable = new Runnable() {
            @Override
            public final void run() {
                TaskPlugins.runLooper();
            }
        };
    }

    private TaskPlugins() {
    }

    @JvmStatic
    public static final void addLooperTask(LooperTask runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Thread.currentThread().getId() == taskThread.getId()) {
            MyLog.e("[Lc]::TaskPlugins", "不可在taskThread中添加LooperTasks!!");
            return;
        }
        synchronized (looperTasks) {
            boolean z = false;
            Iterator<T> it = looperTasks.iterator();
            while (it.hasNext()) {
                LooperTask looperTask = (LooperTask) ((WeakReference) it.next()).get();
                if (looperTask != null && Intrinsics.areEqual(looperTask, runnable)) {
                    z = true;
                }
            }
            if (!z) {
                runnable.init();
                looperTasks.add(new WeakReference<>(runnable));
            } else if (!runnable.reachTime()) {
                runnable.next();
            }
            startLooper$default(INSTANCE, 0L, 1, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final void clearAllTask() {
        Task.clear();
    }

    @JvmStatic
    private static void getTaskHandler$annotations() {
    }

    @JvmStatic
    private static void getTaskThread$annotations() {
    }

    @JvmStatic
    public static final void postTask(int what, long delay) {
        removeTask(what);
        taskHandler.sendEmptyMessageDelayed(what, delay);
    }

    @JvmStatic
    public static final void postTask(Runnable runnable, long delay) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        removeTask(runnable);
        taskHandler.postDelayed(runnable, delay);
    }

    public static void postTask$default(int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        postTask(i, j);
    }

    public static void postTask$default(Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        postTask(runnable, j);
    }

    @JvmStatic
    public static final void removeLooperTask(LooperTask runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        synchronized (looperTasks) {
            WeakReference weakReference = null;
            Iterator<T> it = looperTasks.iterator();
            while (it.hasNext()) {
                WeakReference weakReference2 = (WeakReference) it.next();
                LooperTask looperTask = (LooperTask) weakReference2.get();
                if (looperTask != null && Intrinsics.areEqual(runnable, looperTask)) {
                    weakReference = weakReference2;
                }
            }
            TypeIntrinsics.asMutableCollection(looperTasks).remove(weakReference);
        }
    }

    @JvmStatic
    public static final void removeTask(int what) {
        taskHandler.removeMessages(what);
    }

    @JvmStatic
    public static final void removeTask(Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        taskHandler.removeCallbacks(command);
    }

    @JvmStatic
    private static final void runLooper() {
        synchronized (looperTasks) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = looperTasks.iterator();
            long whenDo = 0;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                LooperTask looperTask = (LooperTask) weakReference.get();
                if (looperTask != null) {
                    try {
                        if (looperTask.reachTime()) {
                            if (looperTask.filter()) {
                                looperTask.run();
                                looperTask.markExecuted();
                            }
                            looperTask.next();
                        }
                        if (whenDo == 0 || whenDo > looperTask.getWhenDo()) {
                            whenDo = looperTask.getWhenDo();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } else {
                    hashSet.add(weakReference);
                }
            }
            if (!hashSet.isEmpty()) {
                looperTasks.removeAll(hashSet);
            }
            INSTANCE.startLooper(whenDo);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void startLooper(long startAt) {
        postTask(looperRunnable, RangesKt.coerceAtLeast(startAt - SystemClock.elapsedRealtime(), 500L));
    }

    static void startLooper$default(TaskPlugins taskPlugins, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = SystemClock.elapsedRealtime();
        }
        taskPlugins.startLooper(j);
    }

    public final void replaceLooperTask(LooperTask runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        removeLooperTask(runnable);
        addLooperTask(runnable);
    }
}
