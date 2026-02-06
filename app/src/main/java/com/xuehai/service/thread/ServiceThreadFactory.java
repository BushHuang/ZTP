package com.xuehai.service.thread;

import android.util.Log;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;

public class ServiceThreadFactory implements ThreadFactory {
    private ThreadGroup group;

    public ServiceThreadFactory() {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            this.group = securityManager.getThreadGroup();
        } else {
            this.group = Thread.currentThread().getThreadGroup();
        }
    }

    @Override
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.group, runnable, "ServiceThreadFactory", 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread2, Throwable th) {
                th.printStackTrace();
                Log.e("ServiceThreadFactory", "Appeared exception! Thread [" + thread2.getName() + "], because [" + th.getMessage() + "]");
            }
        });
        return thread;
    }
}
