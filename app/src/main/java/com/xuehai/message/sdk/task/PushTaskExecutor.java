package com.xuehai.message.sdk.task;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0016\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tJ\u001e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xuehai/message/sdk/task/PushTaskExecutor;", "", "()V", "handler", "Landroid/os/Handler;", "handlerThread", "Landroid/os/HandlerThread;", "looperTasks", "Ljava/util/HashMap;", "Ljava/lang/Runnable;", "Lkotlin/collections/HashMap;", "clearAll", "", "execute", "command", "delayMillis", "", "", "removeMessages", "removeTask", "scheduleAtFixedRate", "initialDelay", "period", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PushTaskExecutor {
    public static final PushTaskExecutor INSTANCE = new PushTaskExecutor();
    private static final Handler handler;
    private static final HandlerThread handlerThread;
    private static final HashMap<Runnable, Runnable> looperTasks;

    static {
        HandlerThread handlerThread2 = new HandlerThread("push_task_thread");
        handlerThread2.start();
        handlerThread = handlerThread2;
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "handlerThread.looper");
        handler = new MyTaskHandler(looper);
        looperTasks = new HashMap<>();
    }

    private PushTaskExecutor() {
    }

    private final void execute(Runnable command, long delayMillis) {
        handler.removeCallbacks(command);
        handler.postDelayed(command, delayMillis);
    }

    public final void clearAll() {
        handler.removeCallbacksAndMessages(null);
        looperTasks.clear();
    }

    public final void execute(int command, long delayMillis) {
        removeMessages(command);
        handler.sendEmptyMessageDelayed(command, delayMillis);
    }

    public final void removeMessages(int command) {
        handler.removeMessages(command);
    }

    public final void removeTask(Runnable command) {
        Intrinsics.checkParameterIsNotNull(command, "command");
        if (looperTasks.containsKey(command)) {
            handler.removeCallbacks(looperTasks.get(command));
            looperTasks.remove(command);
        }
        handler.removeCallbacks(command);
    }

    public final void scheduleAtFixedRate(final Runnable command, long initialDelay, final long period) {
        Intrinsics.checkParameterIsNotNull(command, "command");
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                command.run();
                PushTaskExecutor pushTaskExecutor = PushTaskExecutor.INSTANCE;
                Runnable runnable2 = command;
                long j = period;
                pushTaskExecutor.scheduleAtFixedRate(runnable2, j, j);
            }
        };
        removeTask(command);
        looperTasks.put(command, runnable);
        execute(runnable, initialDelay);
    }
}
