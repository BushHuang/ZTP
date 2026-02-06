package com.xuehai.service.control;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/xuehai/service/control/ControlReq;", "", "context", "Landroid/content/Context;", "packageName", "", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "needLongTimeControl", "", "getNeedLongTimeControl", "()Z", "setNeedLongTimeControl", "(Z)V", "needNightControl", "getNeedNightControl", "setNeedNightControl", "needSceneControl", "getNeedSceneControl", "setNeedSceneControl", "getPackageName", "()Ljava/lang/String;", "copy", "", "controlSwitch", "Lcom/xuehai/service/control/ControlSwitch;", "business_release"}, k = 1, mv = {1, 1, 15})
public final class ControlReq {
    private final Context context;
    private boolean needLongTimeControl;
    private boolean needNightControl;
    private boolean needSceneControl;
    private final String packageName;

    public ControlReq(Context context, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(str, "packageName");
        this.context = context;
        this.packageName = str;
        this.needNightControl = true;
        this.needLongTimeControl = true;
        this.needSceneControl = true;
    }

    public final void copy(ControlSwitch controlSwitch) {
        Intrinsics.checkParameterIsNotNull(controlSwitch, "controlSwitch");
        this.needNightControl = controlSwitch.isNightForbid();
        this.needLongTimeControl = controlSwitch.isLongTime();
        this.needSceneControl = controlSwitch.isScene();
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getNeedLongTimeControl() {
        return this.needLongTimeControl;
    }

    public final boolean getNeedNightControl() {
        return this.needNightControl;
    }

    public final boolean getNeedSceneControl() {
        return this.needSceneControl;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final void setNeedLongTimeControl(boolean z) {
        this.needLongTimeControl = z;
    }

    public final void setNeedNightControl(boolean z) {
        this.needNightControl = z;
    }

    public final void setNeedSceneControl(boolean z) {
        this.needSceneControl = z;
    }
}
