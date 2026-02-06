package com.xuehai.launcher.data.util.font;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.provider.core.font.FontEntity;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/data/util/font/FontReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FontReceiver extends BroadcastReceiver {
    public static final String FONT_ACTION = "com.xh.zhitongyun.action.download_font";

    @Override
    public void onReceive(Context context, Intent intent) {
        Serializable serializableExtra;
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.xh.zhitongyun.action.download_font") && (serializableExtra = intent.getSerializableExtra("fontConfig")) != null && (serializableExtra instanceof FontEntity)) {
            StringBuilder sb = new StringBuilder();
            sb.append("收到字体下载请求:");
            FontEntity fontEntity = (FontEntity) serializableExtra;
            sb.append(fontEntity.getFontType());
            MyLog.i("[Lc]::Debug", sb.toString());
            FontDownloadManager.addFontDownloadTask(fontEntity);
        }
    }
}
