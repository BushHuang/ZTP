package com.yzy.http.extension;

import com.google.gson.reflect.TypeToken;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b\u001a#\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b\u001a+\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086\b\u001a#\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0086\b¨\u0006\t"}, d2 = {"sendAsFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "Lcom/yzy/http/callback/IHttpApiRequest;", "type", "Ljava/lang/reflect/Type;", "sendAsFlowWithTip", "tip", "", "module_http_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class IHttpApiRequestExtendKt {
    public static final <T> Flow<T> sendAsFlow(IHttpApiRequest iHttpApiRequest) {
        Intrinsics.checkNotNullParameter(iHttpApiRequest, "<this>");
        ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
        Intrinsics.needClassReification();
        Type type = new TypeToken<T>() {
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        Intrinsics.needClassReification();
        return FlowKt.flow(new IHttpApiRequestExtendKt$sendAsFlow$$inlined$sendAsFlow$2(iHttpApiRequest, type, null));
    }

    public static final <T> Flow<T> sendAsFlow(IHttpApiRequest iHttpApiRequest, Type type) {
        Intrinsics.checkNotNullParameter(iHttpApiRequest, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
        Intrinsics.needClassReification();
        return FlowKt.flow(new IHttpApiRequestExtendKt$sendAsFlow$$inlined$sendAsFlow$3(iHttpApiRequest, type, null));
    }

    public static final <T> Flow<T> sendAsFlowWithTip(IHttpApiRequest iHttpApiRequest, String str) {
        Intrinsics.checkNotNullParameter(iHttpApiRequest, "<this>");
        Intrinsics.checkNotNullParameter(str, "tip");
        ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
        Intrinsics.needClassReification();
        Type type = new TypeToken<T>() {
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        Intrinsics.needClassReification();
        return HttpFlowExtendKt.catchXhNetTip(FlowKt.flow(new IHttpApiRequestExtendKt$sendAsFlowWithTip$$inlined$sendAsFlow$2(iHttpApiRequest, type, null)), str);
    }

    public static final <T> Flow<T> sendAsFlowWithTip(IHttpApiRequest iHttpApiRequest, Type type, String str) {
        Intrinsics.checkNotNullParameter(iHttpApiRequest, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(str, "tip");
        ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
        Intrinsics.needClassReification();
        return HttpFlowExtendKt.catchXhNetTip(FlowKt.flow(new IHttpApiRequestExtendKt$sendAsFlowWithTip$$inlined$sendAsFlow$3(iHttpApiRequest, type, null)), str);
    }
}
