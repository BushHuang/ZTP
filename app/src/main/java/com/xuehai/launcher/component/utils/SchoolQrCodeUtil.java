package com.xuehai.launcher.component.utils;

import com.xuehai.launcher.component.MyLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/component/utils/SchoolQrCodeUtil;", "", "()V", "SCHOOL_QR_CODE_SCHEMA", "", "parseSchoolQrCode", "qrResult", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SchoolQrCodeUtil {
    public static final SchoolQrCodeUtil INSTANCE = new SchoolQrCodeUtil();
    public static final String SCHOOL_QR_CODE_SCHEMA = "xh-xym://";

    private SchoolQrCodeUtil() {
    }

    public final String parseSchoolQrCode(String qrResult) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(qrResult, "qrResult");
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) qrResult, "xh-xym://", 0, false, 6, (Object) null));
        if (!(numValueOf.intValue() >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            strSubstring = qrResult.substring(numValueOf.intValue() + 9);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        } else {
            strSubstring = "";
        }
        MyLog.i("[Lc]::", "parseSchoolQrCode: " + qrResult + " >>> " + strSubstring);
        return strSubstring;
    }
}
