package com.xuehai.launcher.common.error;

import android.os.Process;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.FileUtil;
import com.zaze.utils.StackTraceHelper;
import com.zaze.utils.date.DateUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/common/error/DumpExceptionHandler;", "Lcom/xuehai/launcher/common/error/ThrowableHandler;", "filePath", "", "(Ljava/lang/String;)V", "getFilePath", "()Ljava/lang/String;", "handleException", "", "message", "tr", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DumpExceptionHandler implements ThrowableHandler {
    private final String filePath;

    public DumpExceptionHandler(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.filePath = str;
    }

    private static final void m529handleException$lambda1(DumpExceptionHandler dumpExceptionHandler, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(dumpExceptionHandler, "this$0");
        Intrinsics.checkNotNullParameter(str, "$message");
        StringBuilder sb = new StringBuilder();
        sb.append(DateUtil.timeMillisToString$default(System.currentTimeMillis(), "yyyy-MM-dd HH:mm:ss", null, 4, null));
        sb.append(' ' + BaseApplication.INSTANCE.getInstance().getVersionCode() + ":(" + Process.myPid() + ") " + str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(' ');
        sb2.append(StackTraceHelper.INSTANCE.getErrorMsg(th));
        sb2.append('\n');
        sb.append(sb2.toString());
        File file = new File(dumpExceptionHandler.filePath);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        FileUtil.writeToFile(file, string, 10485760L);
    }

    public final String getFilePath() {
        return this.filePath;
    }

    @Override
    public void handleException(final String message, final Throwable tr) {
        Intrinsics.checkNotNullParameter(message, "message");
        ThreadPlugins.runInLogThread(new Runnable() {
            @Override
            public final void run() {
                DumpExceptionHandler.m529handleException$lambda1(this.f$0, message, tr);
            }
        });
    }
}
