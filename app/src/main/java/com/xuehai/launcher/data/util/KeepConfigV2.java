package com.xuehai.launcher.data.util;

import android.os.Environment;
import com.xh.xhcore.common.util.MMKVUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/data/util/KeepConfigV2;", "", "()V", "CODE_LOGIN_ENABLED", "", "filePath", "getFilePath", "()Ljava/lang/String;", "filePath$delegate", "Lkotlin/Lazy;", "isCodeLoginEnabled", "", "updateCodeLoginEnabled", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class KeepConfigV2 {
    private static final String CODE_LOGIN_ENABLED = "CODE_LOGIN_ENABLED";
    public static final KeepConfigV2 INSTANCE = new KeepConfigV2();

    private static final Lazy filePath = LazyKt.lazy(new Function0<String>() {
        @Override
        public final String invoke() {
            return Environment.getExternalStorageDirectory().getAbsolutePath() + "/xuehai/keep/keepdata";
        }
    });

    private KeepConfigV2() {
    }

    private final String getFilePath() {
        return (String) filePath.getValue();
    }

    public final boolean isCodeLoginEnabled() {
        return MMKVUtil.INSTANCE.getBoolean(getFilePath(), "CODE_LOGIN_ENABLED", false);
    }

    public final void updateCodeLoginEnabled(boolean isCodeLoginEnabled) {
        MMKVUtil.INSTANCE.put(getFilePath(), "CODE_LOGIN_ENABLED", Boolean.valueOf(isCodeLoginEnabled));
    }
}
