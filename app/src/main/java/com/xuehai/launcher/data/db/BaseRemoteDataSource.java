package com.xuehai.launcher.data.db;

import android.os.Build;
import android.text.TextUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LRequestHeader;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.RequestHelper;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.cache.UrlCache;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH\u0004J,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH\u0004JB\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0004J \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0004J6\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0004J6\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0004J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0004J6\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001bH\u0004J@\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001bH\u0004J*\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001bH\u0004J\"\u0010\u001f\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001bH\u0004J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0016\u001a\u00020\u0017H\u0004J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0004J\b\u0010\"\u001a\u00020\u0007H\u0004¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "", "()V", "deleteSync", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "path", "", "map", "", "getSync", "block", "Lkotlin/Function1;", "Lcom/xuehai/launcher/common/http/LRequest$Builder;", "", "postSync", "requestBody", "Lorg/json/JSONObject;", "putSync", "postData", "requestByFlow", "Lkotlinx/coroutines/flow/Flow;", "request", "Lcom/xuehai/launcher/common/http/LRequest;", "requestGetFul", "", "callback", "Lcom/zaze/utils/ZCallback;", "requestPatchFul", "json", "requestPostFul", "requestWithRestful", "requestWithRestfulByRx", "requestWithRestfulSync", "url", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class BaseRemoteDataSource {

    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J+\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0007\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\bJ\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\u0004H\u0002¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/data/db/BaseRemoteDataSource$Companion;", "", "()V", "formatUrl", "", "path", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "initRequest", "", "url", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static final Map m909initRequest$lambda0() {
            HashMap map = new HashMap();
            try {
                String str = ZStringUtil.format("%s/%s (%s; android; %s; %s)", BaseApplication.INSTANCE.getInstance().getPackageName(), BaseApplication.INSTANCE.getInstance().getVersionName(), Build.MODEL, Build.VERSION.RELEASE, BaseApplication.INSTANCE.getInstance().getDeviceId());
                map.put("Content-Type", "application/json");
                map.put("Accept", "*/*");
                Intrinsics.checkNotNullExpressionValue(str, "userAgent");
                map.put("User-Agent", str);
                map.put("AppCode", ClientConfig.INSTANCE.getAppCode());
                map.put("Tenant", SessionData.getPlatformMode());
                if (!TextUtils.isEmpty(SessionData.getAccessToken())) {
                    map.put("Authorization", "Bearer " + SessionData.getAccessToken());
                }
                if (SessionData.getUserId() > 0) {
                    map.put("UserId", String.valueOf(SessionData.getUserId()));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return map;
        }

        private final String url() {
            return UrlCache.getHttpUrl();
        }

        public final String formatUrl(String path, Object... args) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(args, "args");
            if (args.length == 0) {
                return url() + path;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(url());
            Locale locale = Locale.getDefault();
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(locale, path, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, this, *args)");
            sb.append(str);
            return sb.toString();
        }

        public final void initRequest() {
            LRequestHeader.setDefaultBuilder(new LRequestHeader.DefaultBuilder() {
                @Override
                public final Map getDefaultHeaderMap() {
                    return BaseRemoteDataSource.Companion.m909initRequest$lambda0();
                }
            });
        }
    }

    protected final Observable<LResponse> deleteSync(String path, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(path, "path");
        return requestWithRestfulByRx(LRequest.Builder.delete$default(new LRequest.Builder().url(url() + path, map), null, 1, null).build());
    }

    protected final Observable<LResponse> getSync(String path, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(path, "path");
        return getSync(path, map, null);
    }

    protected final Observable<LResponse> getSync(String path, Map<String, String> map, Function1<? super LRequest.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(path, "path");
        LRequest.Builder builderUrl = new LRequest.Builder().url(url() + path, map);
        if (block != null) {
            block.invoke(builderUrl);
        }
        return requestWithRestfulByRx(builderUrl.build());
    }

    protected final Observable<LResponse> postSync(String path, JSONObject requestBody) {
        Intrinsics.checkNotNullParameter(path, "path");
        return postSync(path, requestBody, null);
    }

    protected final Observable<LResponse> postSync(String path, JSONObject requestBody, Function1<? super LRequest.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(path, "path");
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + path, null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(requestBody);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(requestBody)");
        LRequest.Builder builderPost = builderUrl$default.post(lRequestBodyCreate);
        if (block != null) {
            block.invoke(builderPost);
        }
        return requestWithRestfulByRx(builderPost.build());
    }

    protected final Observable<LResponse> putSync(String path, Map<String, String> map, String postData) {
        Intrinsics.checkNotNullParameter(path, "path");
        LRequest.Builder builderUrl = new LRequest.Builder().url(url() + path, map);
        LRequestBody lRequestBodyCreate = LRequestBody.create(postData);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(postData)");
        return requestWithRestfulByRx(builderUrl.put(lRequestBodyCreate).build());
    }

    protected final Flow<LResponse> requestByFlow(final LRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        final Flow flowFlowOf = FlowKt.flowOf(request);
        return FlowKt.flowOn(new Flow<LResponse>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final LRequest $request$inlined;
                final FlowCollector $this_unsafeFlow;
                final BaseRemoteDataSource this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.data.db.BaseRemoteDataSource$requestByFlow$$inlined$map$1$2", f = "BaseRemoteDataSource.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, BaseRemoteDataSource baseRemoteDataSource, LRequest lRequest) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = baseRemoteDataSource;
                    this.$request$inlined = lRequest;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        LResponse lResponseRequestWithRestfulSync = this.this$0.requestWithRestfulSync(this.$request$inlined);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(lResponseRequestWithRestfulSync, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super LResponse> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector, this, request), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher());
    }

    protected final int requestGetFul(String path, Map<String, String> map, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(path, "path");
        return requestWithRestful(new LRequest.Builder().url(url() + path, map).build(), callback);
    }

    protected final int requestPatchFul(String path, Map<String, String> map, String json, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(path, "path");
        LRequest.Builder builderUrl = new LRequest.Builder().url(url() + path, map);
        LRequestBody lRequestBodyCreate = LRequestBody.create(json);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(json)");
        return requestWithRestful(builderUrl.patch(lRequestBodyCreate).build(), callback);
    }

    protected final int requestPostFul(String path, String postData, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(path, "path");
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + path, null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(postData);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(postData)");
        return requestWithRestful(builderUrl$default.post(lRequestBodyCreate).build(), callback);
    }

    protected final int requestWithRestful(LRequest request, ZCallback<String> callback) {
        return RequestHelper.requestWithRestful(request, callback);
    }

    protected final Observable<LResponse> requestWithRestfulByRx(LRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable<LResponse> observableRequestWithRestfulByRx = RequestHelper.requestWithRestfulByRx(request);
        Intrinsics.checkNotNullExpressionValue(observableRequestWithRestfulByRx, "requestWithRestfulByRx(request)");
        return observableRequestWithRestfulByRx;
    }

    protected final LResponse requestWithRestfulSync(LRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        LResponse lResponseRequestWithRestfulSync = RequestHelper.requestWithRestfulSync(request);
        Intrinsics.checkNotNullExpressionValue(lResponseRequestWithRestfulSync, "requestWithRestfulSync(request)");
        return lResponseRequestWithRestfulSync;
    }

    protected final String url() {
        return UrlCache.getHttpUrl();
    }
}
