package com.xh.response.libcommon.extension;

import com.google.gson.reflect.TypeToken;
import com.xh.response.libcommon.config.LibNetConfig;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a+\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\b\u001a#\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\b\u001a\u001e\u0010\b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007H\u0007¨\u0006\u000b"}, d2 = {"sendAsFlowWithTip", "Lkotlinx/coroutines/flow/Flow;", "T", "Lcom/yzy/http/callback/IHttpApiRequest;", "type", "Ljava/lang/reflect/Type;", "tip", "", "setWarpApiPath", "api", "key", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class IHttpApiRequestExtKt {
    public static final <T> Flow<T> sendAsFlowWithTip(IHttpApiRequest iHttpApiRequest, String str) {
        Intrinsics.checkNotNullParameter(iHttpApiRequest, "<this>");
        Intrinsics.checkNotNullParameter(str, "tip");
        ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
        Intrinsics.needClassReification();
        Type type = new TypeToken<T>() {
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        Intrinsics.needClassReification();
        return FlowExtendKt.catchXhNetTip(FlowKt.flow(new IHttpApiRequestExtKt$sendAsFlowWithTip$$inlined$sendAsFlow$2(iHttpApiRequest, type, null)), str);
    }

    public static final <T> Flow<T> sendAsFlowWithTip(IHttpApiRequest iHttpApiRequest, Type type, String str) {
        Intrinsics.checkNotNullParameter(iHttpApiRequest, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(str, "tip");
        ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
        Intrinsics.needClassReification();
        return FlowExtendKt.catchXhNetTip(FlowKt.flow(new IHttpApiRequestExtKt$sendAsFlowWithTip$$inlined$sendAsFlow$3(iHttpApiRequest, type, null)), str);
    }

    public static final IHttpApiRequest setWarpApiPath(IHttpApiRequest iHttpApiRequest, String str) {
        Intrinsics.checkNotNullParameter(iHttpApiRequest, "<this>");
        Intrinsics.checkNotNullParameter(str, "api");
        return setWarpApiPath$default(iHttpApiRequest, str, null, 2, null);
    }

    public static final IHttpApiRequest setWarpApiPath(IHttpApiRequest iHttpApiRequest, String str, String str2) {
        Intrinsics.checkNotNullParameter(iHttpApiRequest, "<this>");
        Intrinsics.checkNotNullParameter(str, "api");
        Intrinsics.checkNotNullParameter(str2, "key");
        return iHttpApiRequest.setApiPath(LibNetConfig.INSTANCE.appendBaseUrl(str2, str));
    }

    public static IHttpApiRequest setWarpApiPath$default(IHttpApiRequest iHttpApiRequest, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return setWarpApiPath(iHttpApiRequest, str, str2);
    }
}
