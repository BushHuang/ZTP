package com.xh.response.libcommon.extension;

import com.yzy.http.exception.RequestFailBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"getFailedContentList", "", "", "Lcom/yzy/http/exception/RequestFailBean;", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class LibRequestFailBeanExtendKt {
    public static final List<String> getFailedContentList(RequestFailBean requestFailBean) {
        Intrinsics.checkNotNullParameter(requestFailBean, "<this>");
        String msg = requestFailBean.getMsg();
        String httpMsg = requestFailBean.getHttpMsg();
        String tip = requestFailBean.getTip();
        if (msg == null) {
            msg = "";
        }
        if (httpMsg == null) {
            httpMsg = "";
        }
        if (tip == null) {
            tip = "";
        }
        return ArraysKt.toList(new String[]{String.valueOf(requestFailBean.getCode()), tip, httpMsg, msg});
    }
}
