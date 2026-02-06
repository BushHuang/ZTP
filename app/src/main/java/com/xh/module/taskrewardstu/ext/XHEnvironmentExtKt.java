package com.xh.module.taskrewardstu.ext;

import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.provider.core.db.CPVDUserData;
import com.xuehai.provider.core.dto.CPVDUser;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u001a&\u0010\u0005\u001a\u00020\u00012\n\u0010\u0006\u001a\u00020\u0007\"\u00020\u00042\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u001a$\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\n2\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¨\u0006\u000b"}, d2 = {"onXHDevEnv", "", "block", "Lkotlin/Function1;", "", "onXHEnv", "envs", "", "onXHTestEnv", "contain", "", "module_task_reward_stu_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class XHEnvironmentExtKt {
    public static final void onXHDevEnv(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        onXHEnv(new int[]{3}, function1);
    }

    public static final void onXHEnv(int[] iArr, Function1<? super Integer, Unit> function1) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(iArr, "envs");
        Intrinsics.checkNotNullParameter(function1, "block");
        CPVDUser user = CPVDUserData.getUser(XhBaseApplication.getXhBaseApplication());
        if (user == null) {
            return;
        }
        int iIntValue = Integer.valueOf(user.getEnvironment()).intValue();
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                numValueOf = null;
                break;
            }
            int i2 = iArr[i];
            i++;
            if (i2 == iIntValue) {
                numValueOf = Integer.valueOf(i2);
                break;
            }
        }
        if (numValueOf == null) {
            return;
        }
        function1.invoke(numValueOf);
    }

    public static final void onXHTestEnv(boolean z, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        if (z) {
            onXHEnv(new int[]{3, 2}, function1);
        }
        onXHEnv(new int[]{2}, function1);
    }

    public static void onXHTestEnv$default(boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        onXHTestEnv(z, function1);
    }
}
