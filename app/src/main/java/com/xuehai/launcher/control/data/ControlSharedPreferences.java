package com.xuehai.launcher.control.data;

import com.xuehai.launcher.data.util.LauncherSPUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/data/ControlSharedPreferences;", "", "()V", "LATELY_SELECTED_CLASS", "", "PREFIX", "getLatelySelectedClass", "", "saveLatelySelectedClass", "", "classId", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlSharedPreferences {
    public static final ControlSharedPreferences INSTANCE = new ControlSharedPreferences();
    public static final String LATELY_SELECTED_CLASS = "control_lately_selected_class";
    public static final String PREFIX = "control";

    private ControlSharedPreferences() {
    }

    public final long getLatelySelectedClass() {
        Object obj = LauncherSPUtil.get("control_lately_selected_class", -1L);
        Intrinsics.checkNotNullExpressionValue(obj, "get(LATELY_SELECTED_CLASS, -1)");
        return ((Number) obj).longValue();
    }

    public final void saveLatelySelectedClass(long classId) {
        LauncherSPUtil.put("control_lately_selected_class", Long.valueOf(classId));
    }
}
