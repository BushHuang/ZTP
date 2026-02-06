package com.xuehai.launcher.component;

import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.error.DumpExceptionHandler;
import com.xuehai.launcher.common.error.ExceptionHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J \u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0007H\u0007J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J)\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0002\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J \u0010\u0019\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0007H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/component/MdmLog;", "", "()V", "exceptionHandler", "Lcom/xuehai/launcher/common/error/ExceptionHandler;", "mdmErrorListener", "Lkotlin/Function1;", "", "", "getMdmErrorListener", "()Lkotlin/jvm/functions/Function1;", "setMdmErrorListener", "(Lkotlin/jvm/functions/Function1;)V", "d", "tag", "", "msg", "e", "tr", "i", "log", "isSuccess", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "v", "w", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MdmLog {
    public static final MdmLog INSTANCE = new MdmLog();
    private static final ExceptionHandler exceptionHandler = new ExceptionHandler(new DumpExceptionHandler(FilePath.LOG_DIR_ERROR + "/mdm_error.log"));
    private static Function1<? super Throwable, Unit> mdmErrorListener;

    private MdmLog() {
    }

    @JvmStatic
    public static final void d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.Companion.d$default(LogUtils.INSTANCE, tag, msg, null, 4, null);
    }

    @JvmStatic
    public static final void e(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.Companion.e$default(LogUtils.INSTANCE, tag, msg, null, 4, null);
        ExceptionHandler.handleException$default(exceptionHandler, tag + ':' + msg, null, 2, null);
    }

    @JvmStatic
    public static final void e(String tag, String msg, Throwable tr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tr, "tr");
        LogUtils.INSTANCE.e(tag, msg, tr);
        Function1<? super Throwable, Unit> function1 = mdmErrorListener;
        if (function1 != null) {
            function1.invoke(tr);
        }
        exceptionHandler.handleException(tag + ':' + msg, tr);
    }

    @JvmStatic
    public static final void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.Companion.i$default(LogUtils.INSTANCE, tag, msg, null, 4, null);
    }

    @JvmStatic
    public static final void log(String tag, String msg, Boolean isSuccess) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isSuccess == null) {
            v(tag, msg);
            return;
        }
        if (isSuccess.booleanValue()) {
            d(tag, msg + " >> " + isSuccess);
            return;
        }
        e(tag, msg + " >> " + isSuccess);
    }

    public static void log$default(String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 4) != 0) {
            bool = null;
        }
        log(str, str2, bool);
    }

    @JvmStatic
    public static final void v(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.Companion.v$default(LogUtils.INSTANCE, tag, msg, null, 4, null);
    }

    @JvmStatic
    public static final void w(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.Companion.w$default(LogUtils.INSTANCE, tag, msg, null, 4, null);
        ExceptionHandler.handleException$default(exceptionHandler, tag + ':' + msg, null, 2, null);
    }

    @JvmStatic
    public static final void w(String tag, String msg, Throwable tr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tr, "tr");
        LogUtils.INSTANCE.w(tag, msg, tr);
        exceptionHandler.handleException(tag + ':' + msg, tr);
    }

    public final Function1<Throwable, Unit> getMdmErrorListener() {
        return mdmErrorListener;
    }

    public final void setMdmErrorListener(Function1<? super Throwable, Unit> function1) {
        mdmErrorListener = function1;
    }
}
