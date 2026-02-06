package com.xuehai.launcher.config;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/config/NetworkLineScheme;", "", "name", "", "(Ljava/lang/String;)V", "launcherLine", "Lcom/xuehai/launcher/config/NetworkLine;", "getLauncherLine", "()Lcom/xuehai/launcher/config/NetworkLine;", "setLauncherLine", "(Lcom/xuehai/launcher/config/NetworkLine;)V", "microLine", "getMicroLine", "setMicroLine", "getName", "()Ljava/lang/String;", "addView", "", "layout", "Landroid/view/ViewGroup;", "editable", "", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkLineScheme {
    private NetworkLine launcherLine;
    private NetworkLine microLine;
    private final String name;

    public NetworkLineScheme(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
    }

    public static void addView$default(NetworkLineScheme networkLineScheme, ViewGroup viewGroup, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        networkLineScheme.addView(viewGroup, z);
    }

    public final void addView(ViewGroup layout, boolean editable) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        NetworkLine networkLine = this.launcherLine;
        if (networkLine != null) {
            Context context = layout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "layout.context");
            layout.addView(networkLine.createNetworkLineView(context, editable));
        }
        NetworkLine networkLine2 = this.microLine;
        if (networkLine2 != null) {
            Context context2 = layout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "layout.context");
            layout.addView(networkLine2.createNetworkLineView(context2, editable));
        }
    }

    public final NetworkLine getLauncherLine() {
        return this.launcherLine;
    }

    public final NetworkLine getMicroLine() {
        return this.microLine;
    }

    public final String getName() {
        return this.name;
    }

    public final void setLauncherLine(NetworkLine networkLine) {
        this.launcherLine = networkLine;
    }

    public final void setMicroLine(NetworkLine networkLine) {
        this.microLine = networkLine;
    }
}
