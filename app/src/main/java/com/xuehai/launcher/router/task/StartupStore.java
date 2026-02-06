package com.xuehai.launcher.router.task;

import android.util.Log;
import com.xuehai.launcher.router.thread.DefaultPoolExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0014\u001a\u00020\u00152\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013H\u0002J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0000J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/router/task/StartupStore;", "", "storeName", "", "(Ljava/lang/String;)V", "debugLog", "", "executor", "Lcom/xuehai/launcher/router/thread/DefaultPoolExecutor;", "getExecutor", "()Lcom/xuehai/launcher/router/thread/DefaultPoolExecutor;", "executor$delegate", "Lkotlin/Lazy;", "isRunning", "getStoreName", "()Ljava/lang/String;", "tasks", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/router/task/StartupTask;", "Lkotlin/collections/ArrayList;", "doTasks", "", "execute", "openLogger", "push", "task", "router_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StartupStore {
    private boolean debugLog;

    private final Lazy executor;
    private boolean isRunning;
    private final String storeName;
    private final ArrayList<StartupTask> tasks;

    public StartupStore(String str) {
        Intrinsics.checkNotNullParameter(str, "storeName");
        this.storeName = str;
        this.tasks = new ArrayList<>();
        this.executor = LazyKt.lazy(new Function0<DefaultPoolExecutor>() {
            @Override
            public final DefaultPoolExecutor invoke() {
                return DefaultPoolExecutor.INSTANCE.getInstance();
            }
        });
    }

    private final void doTasks(ArrayList<StartupTask> doTasks) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(doTasks.size());
        for (StartupTask startupTask : doTasks) {
            startupTask.setCountDownLatch(countDownLatch);
            startupTask.setDebugLog(this.debugLog);
            getExecutor().execute(startupTask);
        }
        countDownLatch.await();
    }

    private final DefaultPoolExecutor getExecutor() {
        return (DefaultPoolExecutor) this.executor.getValue();
    }

    public final void execute() throws InterruptedException {
        if (this.isRunning) {
            return;
        }
        this.isRunning = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (true ^ this.tasks.isEmpty()) {
            if (this.debugLog) {
                Log.i("StartupStore", this.storeName + " 该批次包含" + this.tasks.size() + "个任务");
            }
            ArrayList<StartupTask> arrayList = new ArrayList<>();
            Iterator<T> it = this.tasks.iterator();
            while (it.hasNext()) {
                arrayList.add((StartupTask) it.next());
                if (arrayList.size() >= 64) {
                    doTasks(arrayList);
                    arrayList.clear();
                }
            }
            doTasks(arrayList);
            this.tasks.clear();
        }
        if (this.debugLog) {
            Log.i("StartupStore", this.storeName + " 该批次 总耗时 : " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }
        this.isRunning = false;
    }

    public final String getStoreName() {
        return this.storeName;
    }

    public final StartupStore openLogger() {
        this.debugLog = true;
        return this;
    }

    public final StartupStore push(StartupTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.isRunning) {
            Log.w("StartupStore", "任务已执行, 不可添加");
        } else {
            this.tasks.add(task);
        }
        return this;
    }
}
