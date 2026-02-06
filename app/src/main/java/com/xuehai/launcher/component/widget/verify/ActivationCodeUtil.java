package com.xuehai.launcher.component.widget.verify;

import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.utils.KeepCode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/component/widget/verify/ActivationCodeUtil;", "", "()V", "keepCode", "Lcom/xuehai/launcher/component/utils/KeepCode;", "getKeepCode", "()Lcom/xuehai/launcher/component/utils/KeepCode;", "keepCode$delegate", "Lkotlin/Lazy;", "getActivationCode", "", "updateActivationCode", "", "code", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ActivationCodeUtil {
    public static final ActivationCodeUtil INSTANCE = new ActivationCodeUtil();

    private static final Lazy keepCode = LazyKt.lazy(new Function0<KeepCode>() {
        @Override
        public final KeepCode invoke() {
            String str;
            int environmentMode = Configuration.getEnvironmentMode();
            if (environmentMode == 2) {
                str = FilePath.KEEP_DIR + "/test";
            } else if (environmentMode == 3) {
                str = FilePath.KEEP_DIR + "/dev";
            } else if (environmentMode != 4) {
                str = FilePath.KEEP_DIR;
            } else {
                str = FilePath.KEEP_DIR + "/pre";
            }
            Intrinsics.checkNotNullExpressionValue(str, "dir");
            return new KeepCode(str, "atcd");
        }
    });

    private ActivationCodeUtil() {
    }

    private final KeepCode getKeepCode() {
        return (KeepCode) keepCode.getValue();
    }

    public final String getActivationCode() {
        return getKeepCode().getCode();
    }

    public final boolean updateActivationCode(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        return getKeepCode().updateCode(code);
    }
}
