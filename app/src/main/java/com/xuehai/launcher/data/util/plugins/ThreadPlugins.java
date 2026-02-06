package com.xuehai.launcher.data.util.plugins;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.xuehai.launcher.router.thread.DefaultFactory;
import io.reactivex.Scheduler;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001SB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u00106\u001a\u000207H\u0007J\b\u00108\u001a\u000207H\u0007J\b\u00109\u001a\u000207H\u0007J\b\u0010:\u001a\u000207H\u0007J\b\u0010;\u001a\u00020<H\u0007J\b\u0010=\u001a\u00020<H\u0007J\b\u0010>\u001a\u000207H\u0007J\u0012\u0010?\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`CJ\u0014\u0010D\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`CH\u0007J\u0010\u0010E\u001a\u00020@2\u0006\u0010F\u001a\u00020\u0004H\u0007J\b\u0010G\u001a\u000207H\u0007J\u0014\u0010H\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`CH\u0007J\u0014\u0010I\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`CH\u0007J\u0014\u0010J\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`CH\u0007J\u0014\u0010K\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`CH\u0007J\u0014\u0010L\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`CH\u0007J\u0014\u0010M\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`CH\u0007J\u001e\u0010N\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`C2\b\b\u0002\u0010O\u001a\u00020PH\u0007J\u001e\u0010Q\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`C2\b\b\u0002\u0010O\u001a\u00020PH\u0007J\u001a\u0010R\u001a\u00020@2\u0006\u0010F\u001a\u00020\u00042\b\b\u0002\u0010O\u001a\u00020PH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0011\u0010\bR\u001b\u0010\u0013\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0014\u0010\bR\u001b\u0010\u0016\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0017\u0010\bR\u001b\u0010\u0019\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001a\u0010\u000eR\u001b\u0010\u001c\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001d\u0010\bR\u001b\u0010\u001f\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b \u0010\u000eR\u001b\u0010\"\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b#\u0010\bR\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001b\u0010)\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\n\u001a\u0004\b*\u0010\u000eR\u001b\u0010,\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\n\u001a\u0004\b-\u0010\bR\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u00101\u001a\u0002008\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b2\u0010\u0002R\u0018\u00103\u001a\u0002048\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b5\u0010\u0002¨\u0006T"}, d2 = {"Lcom/xuehai/launcher/data/util/plugins/ThreadPlugins;", "", "()V", "CPU_COUNT", "", "controlExecutorStub", "Lcom/xuehai/launcher/data/util/plugins/ThreadExecutorStub;", "getControlExecutorStub", "()Lcom/xuehai/launcher/data/util/plugins/ThreadExecutorStub;", "controlExecutorStub$delegate", "Lkotlin/Lazy;", "fileDispatcher", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "getFileDispatcher", "()Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "fileDispatcher$delegate", "fileExecutorStub", "getFileExecutorStub", "fileExecutorStub$delegate", "firewallExecutorStub", "getFirewallExecutorStub", "firewallExecutorStub$delegate", "installExecutorStub", "getInstallExecutorStub", "installExecutorStub$delegate", "ioDispatcher", "getIoDispatcher", "ioDispatcher$delegate", "ioExecutorStub", "getIoExecutorStub", "ioExecutorStub$delegate", "multiDispatcher", "getMultiDispatcher", "multiDispatcher$delegate", "multiExecutorStub", "getMultiExecutorStub", "multiExecutorStub$delegate", "myScope", "Lcom/xuehai/launcher/data/util/plugins/ThreadPlugins$MyCoroutineScope;", "getMyScope", "()Lcom/xuehai/launcher/data/util/plugins/ThreadPlugins$MyCoroutineScope;", "requestDispatcher", "getRequestDispatcher", "requestDispatcher$delegate", "requestExecutorStub", "getRequestExecutorStub", "requestExecutorStub$delegate", "uiHandler", "Landroid/os/Handler;", "workHandler", "getWorkHandler$annotations", "workThread", "Landroid/os/HandlerThread;", "getWorkThread$annotations", "fileScheduler", "Lio/reactivex/Scheduler;", "firewallScheduler", "installScheduler", "ioScheduler", "isOnIOThread", "", "isOnMainThread", "multiScheduler", "removeUICallbacks", "", "runnable", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "removeWorkCallbacks", "removeWorkMessages", "what", "requestScheduler", "runInFileThread", "runInFirewallThread", "runInInstallThread", "runInIoThread", "runInLogThread", "runInMultiThread", "runInUIThread", "delay", "", "runInWorkThread", "sendWorkMessage", "MyCoroutineScope", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThreadPlugins {
    private static volatile Handler workHandler;
    private static volatile HandlerThread workThread;
    public static final ThreadPlugins INSTANCE = new ThreadPlugins();
    private static final int CPU_COUNT = Runtime.getRuntime().availableProcessors();
    private static final MyCoroutineScope myScope = new MyCoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));

    private static final Lazy requestExecutorStub = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ThreadExecutorStub>() {
        @Override
        public final ThreadExecutorStub invoke() {
            return new ThreadExecutorStub(new ThreadPoolExecutor(ThreadPlugins.CPU_COUNT, ThreadPlugins.CPU_COUNT * 2, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultFactory("launcher_request")));
        }
    });

    private static final Lazy requestDispatcher = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ExecutorCoroutineDispatcher>() {
        @Override
        public final ExecutorCoroutineDispatcher invoke() {
            return ThreadPlugins.INSTANCE.getRequestExecutorStub().getCoroutineDispatcher();
        }
    });

    private static final Lazy multiExecutorStub = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ThreadExecutorStub>() {
        @Override
        public final ThreadExecutorStub invoke() {
            return new ThreadExecutorStub(new ThreadPoolExecutor(ThreadPlugins.CPU_COUNT + 2, ThreadPlugins.CPU_COUNT * 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultFactory("launcher_multi")));
        }
    });

    private static final Lazy multiDispatcher = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ExecutorCoroutineDispatcher>() {
        @Override
        public final ExecutorCoroutineDispatcher invoke() {
            return ThreadPlugins.INSTANCE.getMultiExecutorStub().getCoroutineDispatcher();
        }
    });

    private static final Lazy controlExecutorStub = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ThreadExecutorStub>() {
        @Override
        public final ThreadExecutorStub invoke() {
            return new ThreadExecutorStub(new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultFactory("launcher_control")));
        }
    });

    private static final Lazy fileExecutorStub = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ThreadExecutorStub>() {
        @Override
        public final ThreadExecutorStub invoke() {
            return new ThreadExecutorStub(new ThreadPoolExecutor(1, 2, 3L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultFactory("launcher_file")));
        }
    });

    private static final Lazy fileDispatcher = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ExecutorCoroutineDispatcher>() {
        @Override
        public final ExecutorCoroutineDispatcher invoke() {
            return ThreadPlugins.INSTANCE.getFileExecutorStub().getCoroutineDispatcher();
        }
    });

    private static final Lazy ioExecutorStub = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ThreadExecutorStub>() {
        @Override
        public final ThreadExecutorStub invoke() {
            return new ThreadExecutorStub(new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultFactory("launcher_io")));
        }
    });

    private static final Lazy ioDispatcher = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ExecutorCoroutineDispatcher>() {
        @Override
        public final ExecutorCoroutineDispatcher invoke() {
            return ThreadPlugins.INSTANCE.getIoExecutorStub().getCoroutineDispatcher();
        }
    });

    private static final Lazy firewallExecutorStub = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ThreadExecutorStub>() {
        @Override
        public final ThreadExecutorStub invoke() {
            return new ThreadExecutorStub(new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultFactory("launcher_firewall")));
        }
    });

    private static final Lazy installExecutorStub = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ThreadExecutorStub>() {
        @Override
        public final ThreadExecutorStub invoke() {
            return new ThreadExecutorStub(new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultFactory("launcher_install")));
        }
    });
    private static final Handler uiHandler = new Handler(Looper.getMainLooper());

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J7\u0010\u0007\u001a\u00020\b2'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\n¢\u0006\u0002\b\u000eø\u0001\u0000¢\u0006\u0002\u0010\u000fJ7\u0010\u0010\u001a\u00020\b2'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\n¢\u0006\u0002\b\u000eø\u0001\u0000¢\u0006\u0002\u0010\u000fJ7\u0010\u0011\u001a\u00020\b2'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\n¢\u0006\u0002\b\u000eø\u0001\u0000¢\u0006\u0002\u0010\u000fJ7\u0010\u0012\u001a\u00020\b2'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\n¢\u0006\u0002\b\u000eø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/data/util/plugins/ThreadPlugins$MyCoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)V", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "launchInFile", "Lkotlinx/coroutines/Job;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "launchInIO", "launchInMulti", "launchInRequest", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MyCoroutineScope implements CoroutineScope {
        private final CoroutineContext coroutineContext;

        public MyCoroutineScope(CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
            this.coroutineContext = coroutineContext;
        }

        @Override
        public CoroutineContext getCoroutineContext() {
            return this.coroutineContext;
        }

        public final Job launchInFile(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return BuildersKt__Builders_commonKt.launch$default(this, ThreadPlugins.INSTANCE.getFileDispatcher(), null, new ThreadPlugins$MyCoroutineScope$launchInFile$1(block, null), 2, null);
        }

        public final Job launchInIO(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return BuildersKt__Builders_commonKt.launch$default(this, ThreadPlugins.INSTANCE.getIoDispatcher(), null, new ThreadPlugins$MyCoroutineScope$launchInIO$1(block, null), 2, null);
        }

        public final Job launchInMulti(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return BuildersKt__Builders_commonKt.launch$default(this, ThreadPlugins.INSTANCE.getMultiDispatcher(), null, new ThreadPlugins$MyCoroutineScope$launchInMulti$1(block, null), 2, null);
        }

        public final Job launchInRequest(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return BuildersKt__Builders_commonKt.launch$default(this, ThreadPlugins.INSTANCE.getRequestDispatcher(), null, new ThreadPlugins$MyCoroutineScope$launchInRequest$1(block, null), 2, null);
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("launcher_work_thread");
        handlerThread.start();
        workThread = handlerThread;
        workHandler = new Handler(workThread.getLooper());
    }

    private ThreadPlugins() {
    }

    @JvmStatic
    public static final Scheduler fileScheduler() {
        Scheduler rxScheduler = INSTANCE.getFileExecutorStub().getRxScheduler();
        Intrinsics.checkNotNullExpressionValue(rxScheduler, "fileExecutorStub.rxScheduler");
        return rxScheduler;
    }

    @JvmStatic
    public static final Scheduler firewallScheduler() {
        Scheduler rxScheduler = INSTANCE.getFirewallExecutorStub().getRxScheduler();
        Intrinsics.checkNotNullExpressionValue(rxScheduler, "firewallExecutorStub.rxScheduler");
        return rxScheduler;
    }

    private final ThreadExecutorStub getIoExecutorStub() {
        return (ThreadExecutorStub) ioExecutorStub.getValue();
    }

    private final ThreadExecutorStub getMultiExecutorStub() {
        return (ThreadExecutorStub) multiExecutorStub.getValue();
    }

    private final ThreadExecutorStub getRequestExecutorStub() {
        return (ThreadExecutorStub) requestExecutorStub.getValue();
    }

    @JvmStatic
    private static void getWorkHandler$annotations() {
    }

    @JvmStatic
    private static void getWorkThread$annotations() {
    }

    @JvmStatic
    public static final Scheduler installScheduler() {
        Scheduler rxScheduler = INSTANCE.getInstallExecutorStub().getRxScheduler();
        Intrinsics.checkNotNullExpressionValue(rxScheduler, "installExecutorStub.rxScheduler");
        return rxScheduler;
    }

    @JvmStatic
    public static final Scheduler ioScheduler() {
        Scheduler rxScheduler = INSTANCE.getIoExecutorStub().getRxScheduler();
        Intrinsics.checkNotNullExpressionValue(rxScheduler, "ioExecutorStub.rxScheduler");
        return rxScheduler;
    }

    @JvmStatic
    public static final boolean isOnIOThread() {
        return INSTANCE.getIoExecutorStub().isOnThread();
    }

    @JvmStatic
    public static final boolean isOnMainThread() {
        return Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread());
    }

    @JvmStatic
    public static final Scheduler multiScheduler() {
        Scheduler rxScheduler = INSTANCE.getMultiExecutorStub().getRxScheduler();
        Intrinsics.checkNotNullExpressionValue(rxScheduler, "multiExecutorStub.rxScheduler");
        return rxScheduler;
    }

    @JvmStatic
    public static final void removeWorkCallbacks(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        workHandler.removeCallbacks(runnable);
    }

    @JvmStatic
    public static final void removeWorkMessages(int what) {
        workHandler.removeMessages(what);
    }

    @JvmStatic
    public static final Scheduler requestScheduler() {
        Scheduler rxScheduler = INSTANCE.getRequestExecutorStub().getRxScheduler();
        Intrinsics.checkNotNullExpressionValue(rxScheduler, "requestExecutorStub.rxScheduler");
        return rxScheduler;
    }

    @JvmStatic
    public static final void runInFileThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        INSTANCE.getFileExecutorStub().execute(runnable);
    }

    @JvmStatic
    public static final void runInFirewallThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        INSTANCE.getFirewallExecutorStub().execute(runnable);
    }

    @JvmStatic
    public static final void runInInstallThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        INSTANCE.getInstallExecutorStub().execute(runnable);
    }

    @JvmStatic
    public static final void runInIoThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        INSTANCE.getIoExecutorStub().execute(runnable);
    }

    @JvmStatic
    public static final void runInLogThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        INSTANCE.getFileExecutorStub().execute(runnable);
    }

    @JvmStatic
    public static final void runInMultiThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        INSTANCE.getMultiExecutorStub().execute(runnable);
    }

    @JvmStatic
    public static final void runInUIThread(Runnable runnable, long delay) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        uiHandler.removeCallbacks(runnable);
        uiHandler.postDelayed(runnable, delay);
    }

    public static void runInUIThread$default(Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        runInUIThread(runnable, j);
    }

    @JvmStatic
    public static final void runInWorkThread(Runnable runnable, long delay) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        workHandler.removeCallbacks(runnable);
        workHandler.postDelayed(runnable, delay);
    }

    public static void runInWorkThread$default(Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        runInWorkThread(runnable, j);
    }

    @JvmStatic
    public static final void sendWorkMessage(int what, long delay) {
        removeWorkMessages(what);
        workHandler.sendEmptyMessageDelayed(what, delay);
    }

    public static void sendWorkMessage$default(int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        sendWorkMessage(i, j);
    }

    public final ThreadExecutorStub getControlExecutorStub() {
        return (ThreadExecutorStub) controlExecutorStub.getValue();
    }

    public final ExecutorCoroutineDispatcher getFileDispatcher() {
        return (ExecutorCoroutineDispatcher) fileDispatcher.getValue();
    }

    public final ThreadExecutorStub getFileExecutorStub() {
        return (ThreadExecutorStub) fileExecutorStub.getValue();
    }

    public final ThreadExecutorStub getFirewallExecutorStub() {
        return (ThreadExecutorStub) firewallExecutorStub.getValue();
    }

    public final ThreadExecutorStub getInstallExecutorStub() {
        return (ThreadExecutorStub) installExecutorStub.getValue();
    }

    public final ExecutorCoroutineDispatcher getIoDispatcher() {
        return (ExecutorCoroutineDispatcher) ioDispatcher.getValue();
    }

    public final ExecutorCoroutineDispatcher getMultiDispatcher() {
        return (ExecutorCoroutineDispatcher) multiDispatcher.getValue();
    }

    public final MyCoroutineScope getMyScope() {
        return myScope;
    }

    public final ExecutorCoroutineDispatcher getRequestDispatcher() {
        return (ExecutorCoroutineDispatcher) requestDispatcher.getValue();
    }

    public final void removeUICallbacks(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        uiHandler.removeCallbacks(runnable);
    }
}
