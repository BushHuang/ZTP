package com.xuehai.launcher.router;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J*\u0010%\u001a\u00020&2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010\u001e\u001a\u00020\u00162\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(H\u0007R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001a¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/router/Postcard;", "Lcom/xuehai/launcher/router/RouteMeta;", "path", "", "(Ljava/lang/String;)V", "action", "getAction", "()Ljava/lang/String;", "setAction", "extras", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "setExtras", "(Landroid/os/Bundle;)V", "finish", "", "getFinish", "()Z", "setFinish", "(Z)V", "flags", "", "getFlags", "()I", "setFlags", "(I)V", "options", "getOptions", "setOptions", "requestCode", "getRequestCode", "setRequestCode", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "navigate", "", "callback", "Lcom/xuehai/launcher/router/NavigationCallback;", "router_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Postcard extends RouteMeta {
    private String action;
    private Bundle extras;
    private boolean finish;
    private int flags;
    private Bundle options;
    private int requestCode;

    public Postcard(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        this.flags = -1;
        this.requestCode = -1;
        setPath(str);
    }

    public static void navigate$default(Postcard postcard, Context context, int i, NavigationCallback navigationCallback, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = null;
        }
        if ((i2 & 2) != 0) {
            i = postcard.requestCode;
        }
        if ((i2 & 4) != 0) {
            navigationCallback = null;
        }
        postcard.navigate(context, i, navigationCallback);
    }

    public final Intent createIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ZRouter.INSTANCE.createIntent$router_release(context, this);
    }

    public final String getAction() {
        return this.action;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final boolean getFinish() {
        return this.finish;
    }

    public final int getFlags() {
        return this.flags;
    }

    public final Bundle getOptions() {
        return this.options;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public final void navigate() {
        navigate$default(this, null, 0, null, 7, null);
    }

    public final void navigate(Context context) {
        navigate$default(this, context, 0, null, 6, null);
    }

    public final void navigate(Context context, int i) {
        navigate$default(this, context, i, null, 4, null);
    }

    public final void navigate(Context context, int requestCode, NavigationCallback callback) {
        this.requestCode = requestCode;
        ZRouter.INSTANCE.navigate$router_release(context, this, callback);
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setExtras(Bundle bundle) {
        this.extras = bundle;
    }

    public final void setFinish(boolean z) {
        this.finish = z;
    }

    public final void setFlags(int i) {
        this.flags = i;
    }

    public final void setOptions(Bundle bundle) {
        this.options = bundle;
    }

    public final void setRequestCode(int i) {
        this.requestCode = i;
    }
}
