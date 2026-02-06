package com.xuehai.launcher.application;

import android.content.res.Resources;
import com.xuehai.launcher.common.base.BaseApplication;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, d2 = {"Lcom/xuehai/launcher/application/AppArray;", "", "()V", "getForceUpdateApp", "", "", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppArray {
    public static final AppArray INSTANCE = new AppArray();

    private AppArray() {
    }

    public final Set<String> getForceUpdateApp() throws Resources.NotFoundException {
        HashSet hashSet = new HashSet();
        String[] stringArray = BaseApplication.INSTANCE.getInstance().getResources().getStringArray(R.array.app_update_force);
        Intrinsics.checkNotNullExpressionValue(stringArray, "BaseApplication.getInsta…R.array.app_update_force)");
        CollectionsKt.addAll(hashSet, stringArray);
        return hashSet;
    }
}
