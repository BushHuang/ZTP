package com.xuehai.launcher.common.http.request;

import android.text.TextUtils;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.xh.XHBaseRequestProxy;
import com.xh.xhcore.common.http.strategy.xh.config.AllowUploadNetworkError;
import com.xh.xhcore.common.http.strategy.xh.request.XHRequestOkHttpProxy;
import com.xh.xhcore.common.http.strategy.xh.request.XHRequestProxy;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.constants.error.RestfulError;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.request.SessionState;
import com.xuehai.launcher.common.interceptor.Interceptor;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.JsonUtil;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.Interceptor;
import okhttp3.Response;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/common/http/request/RealRequest;", "Lcom/xuehai/launcher/common/interceptor/Interceptor;", "Lcom/xuehai/launcher/common/http/LRequest;", "Lcom/xuehai/launcher/common/http/LResponse;", "()V", "intercept", "chain", "Lcom/xuehai/launcher/common/interceptor/Interceptor$Chain;", "Companion", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RealRequest implements Interceptor<LRequest, LResponse> {

    public static final Companion INSTANCE = new Companion(null);
    private static final MutableSharedFlow<Integer> _responseEventsFlow;
    private static final MutableSharedFlow<SessionState> _sessionEventsFlow;
    private static final SharedFlow<Integer> responseEvents;
    private static final SharedFlow<SessionState> sessionEvents;
    private static final StateFlow<SessionState> sessionState;
    private static final MutableStateFlow<SessionState> sessionStateEmitFlow;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/common/http/request/RealRequest$Companion;", "", "()V", "_responseEventsFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "_sessionEventsFlow", "Lcom/xuehai/launcher/common/http/request/SessionState;", "responseEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "getResponseEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "sessionEvents", "getSessionEvents", "sessionState", "Lkotlinx/coroutines/flow/StateFlow;", "getSessionState", "()Lkotlinx/coroutines/flow/StateFlow;", "sessionStateEmitFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SharedFlow<Integer> getResponseEvents() {
            return RealRequest.responseEvents;
        }

        public final SharedFlow<SessionState> getSessionEvents() {
            return RealRequest.sessionEvents;
        }

        public final StateFlow<SessionState> getSessionState() {
            return RealRequest.sessionState;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.common.http.request.RealRequest$intercept$2", f = "RealRequest.kt", i = {}, l = {119, 121, 129}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final LResponse $response;
        int label;

        AnonymousClass2(LResponse lResponse, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$response = lResponse;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$response, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            MutableSharedFlow mutableSharedFlow;
            SessionState sessionState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (RealRequest._responseEventsFlow.emit(Boxing.boxInt(this.$response.getCode()), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    mutableSharedFlow = RealRequest._sessionEventsFlow;
                    sessionState = !this.$response.isSessionFailed() ? SessionState.Failed.INSTANCE : SessionState.Enable.INSTANCE;
                    this.label = 3;
                    if (mutableSharedFlow.emit(sessionState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            MutableStateFlow mutableStateFlow = RealRequest.sessionStateEmitFlow;
            Object obj2 = this.$response.isSessionFailed() ? (SessionState) SessionState.Failed.INSTANCE : (SessionState) SessionState.Enable.INSTANCE;
            this.label = 2;
            if (mutableStateFlow.emit(obj2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableSharedFlow = RealRequest._sessionEventsFlow;
            if (!this.$response.isSessionFailed()) {
            }
            this.label = 3;
            if (mutableSharedFlow.emit(sessionState, this) == coroutine_suspended) {
            }
            return Unit.INSTANCE;
        }
    }

    static {
        MutableStateFlow<SessionState> MutableStateFlow = StateFlowKt.MutableStateFlow(SessionState.Enable.INSTANCE);
        sessionStateEmitFlow = MutableStateFlow;
        sessionState = MutableStateFlow;
        MutableSharedFlow<SessionState> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        _sessionEventsFlow = mutableSharedFlowMutableSharedFlow$default;
        sessionEvents = mutableSharedFlowMutableSharedFlow$default;
        MutableSharedFlow<Integer> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        _responseEventsFlow = mutableSharedFlowMutableSharedFlow$default2;
        responseEvents = mutableSharedFlowMutableSharedFlow$default2;
    }

    private static final Response m534intercept$lambda1(LResponse lResponse, Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(lResponse, "$response");
        Response responseProceed = chain.proceed(chain.request());
        lResponse.setHeader(responseProceed.headers());
        return responseProceed;
    }

    @Override
    public LResponse intercept(Interceptor.Chain<LRequest, LResponse> chain) {
        String content;
        Intrinsics.checkNotNullParameter(chain, "chain");
        LRequest lRequestInput = chain.input();
        final LResponse lResponse = new LResponse(lRequestInput);
        if (!BaseApplication.INSTANCE.getInstance().isOnline()) {
            return LResponse.setError$default(lResponse, -1, "当前处于离线状态", null, 4, null);
        }
        if (TextUtils.isEmpty(lRequestInput.getUrl())) {
            return LResponse.setError$default(lResponse, -1, "请求的URL不可为空", null, 4, null);
        }
        XHRequestOkHttpProxy xHRequestOkHttpProxy = (XHRequestOkHttpProxy) ((XHRequestOkHttpProxy) ((XHRequestOkHttpProxy) ((XHRequestOkHttpProxy) ((XHRequestOkHttpProxy) ((XHRequestOkHttpProxy) XHRequestProxy.createOkHttp().setUrl(lRequestInput.getUrl())).setIsAsync(false)).setMethod(lRequestInput.getMethod())).setHeaders(lRequestInput.getHeader().headers)).tag((Class<? super Class>) AllowUploadNetworkError.class, (Class) new AllowUploadNetworkError(lRequestInput.getSaveError()))).setCallback(new XHRequestCallBack.HttpCallBack<String>() {
            @Override
            public void failed(int code, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                lResponse.setError(code, msg, (RestfulError) JsonUtil.parseJson(getBusinessErrorMsg(), RestfulError.class));
            }

            @Override
            public void success(String jsonParam) {
                Intrinsics.checkNotNullParameter(jsonParam, "jsonParam");
                LResponse lResponse2 = lResponse;
                XHBaseRequestProxy<?, ?, ?> xhBaseRequestProxy = getXhBaseRequestProxy();
                Integer responseStatusCode = xhBaseRequestProxy != null ? xhBaseRequestProxy.getResponseStatusCode() : null;
                int iIntValue = responseStatusCode == null ? 200 : responseStatusCode.intValue();
                if (!(jsonParam.length() == 0) && !StringsKt.equals("null", jsonParam, true)) {
                    try {
                        jsonParam = new JSONObject(jsonParam).optString("httpResponse", jsonParam);
                    } catch (Throwable unused) {
                    }
                }
                lResponse2.onSuccess(iIntValue, jsonParam);
            }
        });
        if (lRequestInput.getTimeout() > 0) {
            xHRequestOkHttpProxy.setTimeout(lRequestInput.getTimeout());
        }
        LRequestBody body = lRequestInput.getBody();
        if (body != null && (content = body.getContent()) != null) {
            xHRequestOkHttpProxy.setRequestBody(content);
        }
        if (lRequestInput.getGzip()) {
            xHRequestOkHttpProxy.gzipRequestBody();
        }
        if (lRequestInput.getNeedHeader()) {
            xHRequestOkHttpProxy.setInterceptors(CollectionsKt.mutableListOf(new okhttp3.Interceptor() {
                @Override
                public final Response intercept(Interceptor.Chain chain2) {
                    return RealRequest.m534intercept$lambda1(lResponse, chain2);
                }
            }));
        }
        if (lRequestInput.getNeedVerifyResponseSign()) {
            xHRequestOkHttpProxy.needVerifyResponseSign();
        }
        try {
            xHRequestOkHttpProxy.request();
        } catch (Throwable th) {
            MyLog.w("[Lc]::", "requestProxy request error", th);
        }
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass2(lResponse, null), 3, null);
        return lResponse;
    }
}
