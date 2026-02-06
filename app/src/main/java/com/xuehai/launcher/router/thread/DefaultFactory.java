package com.xuehai.launcher.router.thread;

import android.util.Log;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/router/thread/DefaultFactory;", "Ljava/util/concurrent/ThreadFactory;", "name", "", "(Ljava/lang/String;)V", "group", "Ljava/lang/ThreadGroup;", "getName", "()Ljava/lang/String;", "threadCount", "", "newThread", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "router_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DefaultFactory implements ThreadFactory {
    private ThreadGroup group;
    private final String name;
    private int threadCount;

    public DefaultFactory() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public DefaultFactory(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
        this.group = new ThreadGroup(this.name);
    }

    public DefaultFactory(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "launcher_default" : str);
    }

    private static final void m1179newThread$lambda0(Thread thread, Throwable th) {
        th.printStackTrace();
        Log.w("ThreadFactory", "Appeared exception! Thread [" + thread.getName() + "], because [" + th.getMessage() + ']');
    }

    public final String getName() {
        return this.name;
    }

    @Override
    public Thread newThread(Runnable r) {
        ThreadGroup threadGroup = this.group;
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        sb.append('_');
        int i = this.threadCount;
        this.threadCount = i + 1;
        sb.append(i);
        Thread thread = new Thread(threadGroup, r, sb.toString(), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public final void uncaughtException(Thread thread2, Throwable th) {
                DefaultFactory.m1179newThread$lambda0(thread2, th);
            }
        });
        return thread;
    }
}
