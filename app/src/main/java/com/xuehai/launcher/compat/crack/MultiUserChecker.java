package com.xuehai.launcher.compat.crack;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import com.xuehai.launcher.component.MdmLog;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/compat/crack/MultiUserChecker;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "result", "Lcom/xuehai/launcher/compat/crack/CheckResult;", "getResult", "()Lcom/xuehai/launcher/compat/crack/CheckResult;", "detectMainUser", "", "detectMultiUser", "getUserManager", "Landroid/os/UserManager;", "getUserSerialNumber", "", "uid", "Companion", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MultiUserChecker {
    public static final String TAG = "MultiUserChecker";
    private final Context context;
    private final CheckResult result;

    public MultiUserChecker(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.result = new CheckResult();
    }

    private final UserManager getUserManager() {
        return (UserManager) this.context.getSystemService("user");
    }

    private final int getUserSerialNumber(int uid) {
        try {
        } catch (Throwable th) {
            MdmLog.e("[Lc]::Error", "getUserHandleForUid", th);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            UserHandle userHandleForUid = UserHandle.getUserHandleForUid(uid);
            if (userHandleForUid != null) {
                return userHandleForUid.hashCode();
            }
            return -1;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            Object objInvoke = UserManager.class.getMethod("getUserSerialNumber", Integer.TYPE).invoke(getUserManager(), Integer.valueOf(uid));
            if (objInvoke != null) {
                return ((Integer) objInvoke).intValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        return -1;
    }

    public final void detectMainUser() {
        boolean z = true;
        if (Build.VERSION.SDK_INT < 17) {
            MdmLog.i("[Lc]::", "当前系统不支持获取多用户状态:" + Build.VERSION.SDK_INT);
        } else if (Process.myUserHandle().hashCode() != 0) {
            z = false;
        }
        MdmLog.i("[Lc]::", "检测当前是否是主用户: " + z);
        if (z) {
            return;
        }
        this.result.addError("MultiUserChecker current user is not main user!!");
    }

    public final void detectMultiUser() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < 1001; i++) {
            int userSerialNumber = getUserSerialNumber(i);
            if (userSerialNumber >= 0) {
                hashSet.add(Integer.valueOf(userSerialNumber));
            }
        }
        if (hashSet.size() > 1) {
            this.result.addError("MultiUserChecker current device has " + hashSet.size() + " user!!");
        }
    }

    public final CheckResult getResult() {
        return this.result;
    }
}
