package com.xuehai.launcher.user.data;

import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.entity.SignatureInfo;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0014\u0010\u0015\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0017J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000eJ\u000e\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0011J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u001dJ\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000fJ\u001c\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/user/data/SignatureRepository;", "", "()V", "localDataSource", "Lcom/xuehai/launcher/user/data/SignatureLocalDataSource;", "remoteDataSource", "Lcom/xuehai/launcher/user/data/SignatureRemoteDataSource;", "downloadRarelyWordFile", "", "safePath", "", "downloadCallback", "Lcom/xuehai/launcher/common/download/DownloadCallback;", "getRarelyWordsChangeTime", "Lio/reactivex/Observable;", "", "getSignatureStatus", "Lcom/xuehai/launcher/data/entity/SignatureInfo$SignatureStatus;", "needTipSignIgnore", "", "needToSign", "reqFittingsInfos", "callback", "Lcom/zaze/utils/ZCallback;", "reqSignatureInfo", "Lcom/xuehai/launcher/data/entity/SignatureInfo;", "saveSignatureStatus", "signatureStatus", "tomorrowToSign", "Lkotlinx/coroutines/flow/Flow;", "updateSignIgnoreCount", "count", "uploadSignatureForm", "json", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureRepository {
    private final SignatureRemoteDataSource remoteDataSource = new SignatureRemoteDataSource();
    private final SignatureLocalDataSource localDataSource = new SignatureLocalDataSource();

    private static final SignatureInfo m1292reqSignatureInfo$lambda2(SignatureRepository signatureRepository, LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(signatureRepository, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        try {
            JSONObject jSONObject = new JSONObject(lResponse.getResponseBody());
            int iOptInt = jSONObject.optInt("deviceStatus", -1);
            int iOptInt2 = jSONObject.optInt("signInStatus", -1);
            if (iOptInt < 0 || iOptInt2 < 0) {
                throw new ResponseException(lResponse.setError(ErrorCode.ERROR_PARSER_JSON));
            }
            SignatureInfo signatureInfo = new SignatureInfo();
            signatureInfo.setDeviceStatus(iOptInt);
            signatureInfo.setSignInStatus(iOptInt2);
            signatureInfo.setProtocolStatus(jSONObject.optInt("protocolStatus", 0));
            signatureInfo.setPartsStatus(jSONObject.optInt("partsStatus", 0));
            signatureRepository.localDataSource.saveSignatureInfo(signatureInfo);
            return signatureInfo;
        } catch (Exception unused) {
            throw new ResponseException(lResponse.setError(ErrorCode.ERROR_PARSER_JSON));
        }
    }

    public final void downloadRarelyWordFile(String safePath, DownloadCallback downloadCallback) {
        Intrinsics.checkNotNullParameter(safePath, "safePath");
        Intrinsics.checkNotNullParameter(downloadCallback, "downloadCallback");
        this.remoteDataSource.downloadRarelyWordFile(safePath, downloadCallback);
    }

    public final Observable<Long> getRarelyWordsChangeTime() {
        return this.remoteDataSource.getRarelyWordsChangeTime();
    }

    public final SignatureInfo.SignatureStatus getSignatureStatus() {
        SignatureInfo.SignatureStatus signatureStatus = this.localDataSource.getSignatureStatus();
        Intrinsics.checkNotNullExpressionValue(signatureStatus, "localDataSource.getSignatureStatus()");
        MyLog.d("[Lc]::Debug", "读取签收状态: " + signatureStatus);
        return signatureStatus;
    }

    public final boolean needTipSignIgnore() {
        return this.localDataSource.getSignIgnoreCount().getCount() > 0;
    }

    public final boolean needToSign() {
        return !getSignatureStatus().isSignatureFinished() && System.currentTimeMillis() > this.localDataSource.getSignIgnoreTipDate();
    }

    public final void reqFittingsInfos(ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.reqFittingsInfos(callback);
    }

    public final Observable<SignatureInfo> reqSignatureInfo() {
        Observable map = this.remoteDataSource.reqSignatureState().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return SignatureRepository.m1292reqSignatureInfo$lambda2(this.f$0, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.reqSign…)\n            }\n        }");
        return map;
    }

    public final void saveSignatureStatus(SignatureInfo.SignatureStatus signatureStatus) {
        Intrinsics.checkNotNullParameter(signatureStatus, "signatureStatus");
        this.localDataSource.saveSignatureStatus(signatureStatus);
        MyLog.d("[Lc]::Debug", "写签收状态成功，状态是：" + signatureStatus);
    }

    public final Flow<Boolean> tomorrowToSign() {
        final Flow<LResponse> flowSignedIgnored = this.remoteDataSource.signedIgnored();
        return FlowKt.flowOn(new Flow<Boolean>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;
                final SignatureRepository this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.data.SignatureRepository$tomorrowToSign$$inlined$map$1$2", f = "SignatureRepository.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, SignatureRepository signatureRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = signatureRepository;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) throws ResponseException {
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
                        this.this$0.localDataSource.updateSignIgnoreTipDate(DayUtils.roundToDayEnd(System.currentTimeMillis()));
                        this.this$0.localDataSource.updateSignIgnoreCount(this.this$0.localDataSource.getSignIgnoreCount().getCount() - 1);
                        Boolean boolBoxBoolean = Boxing.boxBoolean(true);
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
                Object objCollect = flowSignedIgnored.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getIoDispatcher());
    }

    public final void updateSignIgnoreCount(long count) {
        this.localDataSource.updateSignIgnoreCount(count);
    }

    public final void uploadSignatureForm(String json, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.remoteDataSource.uploadSignatureForm(json, callback);
    }
}
