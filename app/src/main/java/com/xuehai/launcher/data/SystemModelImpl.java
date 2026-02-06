package com.xuehai.launcher.data;

import android.text.TextUtils;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.CheckDeviceRequest;
import com.xuehai.launcher.common.data.entity.CheckDeviceResponse;
import com.xuehai.launcher.common.data.entity.EntryImpl;
import com.xuehai.launcher.common.data.entity.ShareConfig;
import com.xuehai.launcher.common.data.entity.SysAuthority;
import com.xuehai.launcher.common.data.entity.UserCenterConfig;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.model.SystemModel;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.data.source.SystemDataSource;
import com.xuehai.launcher.data.SystemModelImpl;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.source.SystemRemoteDataSource;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.SettingsHelper;
import com.xuehai.launcher.data.util.SharePreferencesUtil;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.provider.core.font.FontEntity;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.SharedPrefUtil;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0004\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016J\u0018\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016J\u0014\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u0015H\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00102\u0006\u0010 \u001a\u00020!H\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0015H\u0016J\u0014\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001c0\u0015H\u0016J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00152\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bH\u0016J\"\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0*0\u00152\u0006\u0010(\u001a\u00020\u000bH\u0016J\u0016\u0010+\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/xuehai/launcher/data/SystemModelImpl;", "Lcom/xuehai/launcher/common/model/SystemModel;", "()V", "remoteDataSource", "Lcom/xuehai/launcher/component/data/source/SystemDataSource$Remote;", "sharePreferencesUtil", "Lcom/zaze/utils/SharedPrefUtil;", "kotlin.jvm.PlatformType", "activeLicense", "", "allocationId", "", "callback", "Lcom/zaze/utils/ZCallback;", "", "checkDevice", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/data/entity/CheckDeviceResponse;", "request", "Lcom/xuehai/launcher/common/data/entity/CheckDeviceRequest;", "deviceIdentify", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "authCode", "getSysAuthority", "Lcom/xuehai/launcher/common/data/entity/SysAuthority;", "registerDevice", "reqFontConfig", "", "Lcom/xuehai/provider/core/font/FontEntity;", "reqPilotSwitch", "", "function", "", "reqScanAbility", "reqShareConfig", "Lcom/xuehai/launcher/common/data/entity/ShareConfig;", "reqUserCenterConfig", "Lcom/xuehai/launcher/common/data/entity/UserCenterConfig;", "userId", "schoolId", "reqUserNotice", "", "requestCheckSurvey", "requestServerTimestamp", "Companion", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SystemModelImpl implements SystemModel {

    public static final Companion INSTANCE;
    private static final String UserLoginTypesKey = "loginTypes";
    private static final String UserRegisterEnableKey = "canRegister";
    private static final String serviceVersionCodeKey = "service_version_code";
    private static SysAuthority sysAuthority;
    private static final Lazy<SysAuthority> sysAuthorityForTv$delegate;
    private static volatile SysAuthority tocSysAuthority;
    private final SystemDataSource.Remote remoteDataSource = new SystemRemoteDataSource();
    private final SharedPrefUtil sharePreferencesUtil = SharePreferencesUtil.getSharedPrefUtil();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/data/SystemModelImpl$Companion;", "", "()V", "UserLoginTypesKey", "", "UserRegisterEnableKey", "serviceVersionCodeKey", "sysAuthority", "Lcom/xuehai/launcher/common/data/entity/SysAuthority;", "sysAuthorityForTv", "getSysAuthorityForTv", "()Lcom/xuehai/launcher/common/data/entity/SysAuthority;", "sysAuthorityForTv$delegate", "Lkotlin/Lazy;", "tocSysAuthority", "toIntSetOrEmptySet", "", "", "value", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final SysAuthority getSysAuthorityForTv() {
            return (SysAuthority) SystemModelImpl.sysAuthorityForTv$delegate.getValue();
        }

        private final Set<Integer> toIntSetOrEmptySet(String value) {
            List listSplit$default;
            if (value != null && (listSplit$default = StringsKt.split$default((CharSequence) value, new String[]{","}, false, 0, 6, (Object) null)) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSplit$default) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                Set<Integer> set = CollectionsKt.toSet(arrayList3);
                if (set != null) {
                    return set;
                }
            }
            return SetsKt.emptySet();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "exception", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.data.SystemModelImpl$reqPilotSwitch$2", f = "SystemModelImpl.kt", i = {}, l = {274}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
        final String $key;
        private Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$key = str;
        }

        @Override
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = SystemModelImpl.this.new AnonymousClass2(this.$key, continuation);
            anonymousClass2.L$0 = flowCollector;
            anonymousClass2.L$1 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (!SystemModelImpl.this.sharePreferencesUtil.contains(this.$key)) {
                    throw th;
                }
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(Boxing.boxBoolean(((Boolean) SystemModelImpl.this.sharePreferencesUtil.get(this.$key, Boxing.boxBoolean(false))).booleanValue()), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        sysAuthority = new SysAuthority(false, false, false, false, false, false, false, false, false, false, false, companion.toIntSetOrEmptySet((String) SharePreferencesUtil.get("loginTypes", "")), null, 6143, null);
        Object obj = SharePreferencesUtil.get("canRegister", true);
        Intrinsics.checkNotNullExpressionValue(obj, "get(UserRegisterEnableKey, true)");
        tocSysAuthority = new SysAuthority(false, false, false, false, false, false, false, false, false, false, ((Boolean) obj).booleanValue(), INSTANCE.toIntSetOrEmptySet((String) SharePreferencesUtil.get("loginTypes", "")), (String) SharePreferencesUtil.get("service_version_code", null), 1021, null);
        sysAuthorityForTv$delegate = LazyKt.lazy(new Function0<SysAuthority>() {
            @Override
            public final SysAuthority invoke() {
                return new SysAuthority(false, false, false, false, false, false, false, true, false, false, false, null, null, 7168, null);
            }
        });
    }

    private static final List m902reqFontConfig$lambda3(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        List jsonToList = JsonUtil.parseJsonToList(lResponse.getResponseBody(), new TypeToken<List<? extends FontEntity>>() {
        }.getType());
        if (jsonToList != null) {
            return jsonToList;
        }
        throw new ResponseException(lResponse);
    }

    private static final Boolean m903reqScanAbility$lambda2(LResponse lResponse) {
        Intrinsics.checkNotNullParameter(lResponse, "response");
        return Boolean.valueOf(Boolean.parseBoolean(lResponse.getResponseBody()));
    }

    private static final List m904reqShareConfig$lambda6(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isError()) {
            throw new ResponseException(lResponse);
        }
        return UtilExtKt.parseJsonToList(lResponse.getResponseBody(), ShareConfig.class);
    }

    private static final UserCenterConfig m905reqUserCenterConfig$lambda5(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return (UserCenterConfig) JsonUtil.parseJson(lResponse.getResponseBody(), UserCenterConfig.class);
        }
        throw new ResponseException(lResponse);
    }

    private static final Map.Entry m906reqUserNotice$lambda4(LResponse lResponse) throws JSONException, ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        JSONObject jSONObject = new JSONObject(lResponse.getResponseBody());
        long j = jSONObject.getLong("noteId");
        return new EntryImpl(Long.valueOf(j), jSONObject.getString("content"));
    }

    private static final LResponse m907requestServerTimestamp$lambda0(LResponse lResponse) {
        Intrinsics.checkNotNullParameter(lResponse, "response");
        if (lResponse.isSuccessful() && !TextUtils.isEmpty(lResponse.getResponseBody())) {
            try {
                SettingsHelper.INSTANCE.updateSystemTime(new JsonParser().parse(lResponse.getResponseBody()).getAsJsonObject().get("dateTime").getAsString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return lResponse;
    }

    @Override
    public void activeLicense(long allocationId, ZCallback<String> callback) {
        this.remoteDataSource.activeLicense(allocationId, callback);
    }

    @Override
    public Flow<CheckDeviceResponse> checkDevice(final CheckDeviceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        final Flow<LResponse> flowCheckDevice = this.remoteDataSource.checkDevice(request);
        return new Flow<CheckDeviceResponse>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final CheckDeviceRequest $request$inlined;
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.data.SystemModelImpl$checkDevice$$inlined$map$1$2", f = "SystemModelImpl.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, CheckDeviceRequest checkDeviceRequest) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$request$inlined = checkDeviceRequest;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    CheckDeviceResponse checkDeviceResponse;
                    Collection collectionEmptySet;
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
                        LResponse lResponse = (LResponse) obj;
                        if (lResponse.isSuccessful()) {
                            checkDeviceResponse = (CheckDeviceResponse) JsonUtil.parseJson(lResponse.getResponseBody(), CheckDeviceResponse.class);
                            String serviceVersionCode = checkDeviceResponse != null ? checkDeviceResponse.getServiceVersionCode() : null;
                            SharePreferencesUtil.commit("service_version_code", serviceVersionCode);
                            if (Intrinsics.areEqual(this.$request$inlined.getAdditionalAuthorization(), Boxing.boxBoolean(true))) {
                                if (checkDeviceResponse == null || (collectionEmptySet = checkDeviceResponse.getAdditionalLogonAuthorizations()) == null) {
                                    collectionEmptySet = SetsKt.emptySet();
                                }
                                Collection collection = collectionEmptySet;
                                Collection collection2 = collection;
                                SharePreferencesUtil.put("loginTypes", CollectionsKt.joinToString$default(collection2, ",", null, null, 0, null, null, 62, null));
                                if (ClientConfig.is2C()) {
                                    boolean z = !collection.contains(Boxing.boxInt(15));
                                    SharePreferencesUtil.put("canRegister", Boxing.boxBoolean(z));
                                    SystemModelImpl.Companion companion = SystemModelImpl.INSTANCE;
                                    SystemModelImpl.tocSysAuthority = new SysAuthority(false, false, false, false, false, false, false, false, false, false, z, CollectionsKt.toSet(collection2), serviceVersionCode, 1021, null);
                                } else {
                                    SystemModelImpl.Companion companion2 = SystemModelImpl.INSTANCE;
                                    SystemModelImpl.sysAuthority = new SysAuthority(false, false, false, false, false, false, false, false, false, false, false, CollectionsKt.toSet(collection2), null, 6143, null);
                                }
                            }
                        } else {
                            checkDeviceResponse = (CheckDeviceResponse) null;
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(checkDeviceResponse, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super CheckDeviceResponse> flowCollector, Continuation continuation) {
                Object objCollect = flowCheckDevice.collect(new AnonymousClass2(flowCollector, request), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    @Override
    public Observable<LResponse> deviceIdentify(String authCode) {
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        return this.remoteDataSource.deviceIdentify(authCode);
    }

    @Override
    public SysAuthority getSysAuthority() {
        return ClientConfig.INSTANCE.isTV() ? INSTANCE.getSysAuthorityForTv() : ClientConfig.is2C() ? tocSysAuthority : sysAuthority;
    }

    @Override
    public void registerDevice(ZCallback<String> callback) {
        if (LauncherSPUtil.isRegister()) {
            return;
        }
        this.remoteDataSource.registerDevice(new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                MyLog.w("[Lc]::Http", "注册设备失败（" + errorCode + (char) 65289);
            }

            @Override
            public void onNext(String result) {
                MyLog.i("[Lc]::Http", "注册设备成功（" + result + (char) 65289);
                LauncherSPUtil.toRegister();
            }
        });
    }

    @Override
    public Observable<List<FontEntity>> reqFontConfig() {
        Observable map = this.remoteDataSource.reqFontConfig().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return SystemModelImpl.m902reqFontConfig$lambda3((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqFont…)\n            }\n        }");
        return map;
    }

    @Override
    public Flow<Boolean> reqPilotSwitch(int function) {
        final String strValueOf = String.valueOf(function);
        final Flow flowFlowOn = FlowKt.flowOn(this.remoteDataSource.reqPilotSwitch(function), ThreadPlugins.INSTANCE.getIoDispatcher());
        return FlowKt.m2971catch(new Flow<Boolean>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final String $key$inlined;
                final FlowCollector $this_unsafeFlow;
                final SystemModelImpl this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.data.SystemModelImpl$reqPilotSwitch$$inlined$map$1$2", f = "SystemModelImpl.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, SystemModelImpl systemModelImpl, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = systemModelImpl;
                    this.$key$inlined = str;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) throws JSONException, ResponseException {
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
                        LResponse lResponse = (LResponse) obj;
                        if (!lResponse.isSuccessful()) {
                            throw new ResponseException(lResponse);
                        }
                        boolean z = new JSONObject(lResponse.getResponseBody()).getBoolean("enabled");
                        this.this$0.sharePreferencesUtil.put(this.$key$inlined, Boxing.boxBoolean(z)).apply();
                        Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector, this, strValueOf), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(strValueOf, null));
    }

    @Override
    public Observable<Boolean> reqScanAbility() {
        Observable map = this.remoteDataSource.reqScanAbility().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return SystemModelImpl.m903reqScanAbility$lambda2((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqScan…ody.toBoolean()\n        }");
        return map;
    }

    @Override
    public Observable<List<ShareConfig>> reqShareConfig() {
        Observable map = this.remoteDataSource.reqShareConfig(SessionData.getUserId()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return SystemModelImpl.m904reqShareConfig$lambda6((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqShar…ig::class.java)\n        }");
        return map;
    }

    @Override
    public Observable<UserCenterConfig> reqUserCenterConfig(long userId, long schoolId) {
        Observable map = this.remoteDataSource.reqUserCenterConfig(userId, schoolId).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return SystemModelImpl.m905reqUserCenterConfig$lambda5((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqUser…ig::class.java)\n        }");
        return map;
    }

    @Override
    public Observable<Map.Entry<Long, String>> reqUserNotice(long schoolId) {
        Observable map = this.remoteDataSource.reqUserNotice(schoolId).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return SystemModelImpl.m906reqUserNotice$lambda4((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqUser…)\n            }\n        }");
        return map;
    }

    @Override
    public void requestCheckSurvey(ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.requestCheckSurvey(callback);
    }

    @Override
    public Observable<LResponse> requestServerTimestamp() {
        Observable map = this.remoteDataSource.requestServerTimestamp().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return SystemModelImpl.m907requestServerTimestamp$lambda0((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.request…       response\n        }");
        return map;
    }
}
