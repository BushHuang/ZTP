package com.xuehai.launcher.user.protocol;

import android.graphics.Bitmap;
import android.os.Environment;
import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.UserAgreementUrls;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.http.UploadHelper;
import com.xuehai.launcher.data.util.ZOptional;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.data.UserRepository;
import com.zaze.utils.ZCallback;
import io.reactivex.functions.Function;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u0010\u0010\u001f\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0011\u0010 \u001a\u00020\u001aH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010!J\u0019\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010$R\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR)\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\r0\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\bR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Lcom/xuehai/launcher/user/protocol/ProtocolViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "hasReadProtocols", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "", "getHasReadProtocols", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "isSigned", "", "protocols", "", "Lkotlin/Pair;", "getProtocols", "signEnable", "getSignEnable", "tabIndex", "", "getTabIndex", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "createBmpFile", "bitmap", "Landroid/graphics/Bitmap;", "loadProtocols", "", "read", "key", "remoteToSign", "bmpUrl", "sign", "updateSignState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTabIndex", "tabAt", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ProtocolViewModel extends AbsViewModel {
    private final UserRepository userRepository = new UserRepository();
    private final MutableSharedFlow<List<Pair<String, String>>> protocols = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    private final MutableSharedFlow<Boolean> isSigned = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    private final MutableSharedFlow<Boolean> signEnable = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    private final MutableSharedFlow<Set<String>> hasReadProtocols = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    private final MutableSharedFlow<Integer> tabIndex = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolViewModel$read$1", f = "ProtocolViewModel.kt", i = {}, l = {166, 167, 176}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final String $key;
        int label;

        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProtocolViewModel.this.new AnonymousClass1(this.$key, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            ProtocolViewModel protocolViewModel;
            int iIntValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<Set<String>> replayCache = ProtocolViewModel.this.getHasReadProtocols().getReplayCache();
                HashSet hashSet = new HashSet();
                if (!replayCache.isEmpty()) {
                    hashSet.addAll(replayCache.get(0));
                }
                if (!hashSet.contains(this.$key)) {
                    hashSet.add(this.$key);
                    this.label = 1;
                    if (ProtocolViewModel.this.getHasReadProtocols().emit(hashSet, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    protocolViewModel = ProtocolViewModel.this;
                    if (protocolViewModel.getTabIndex().getReplayCache().isEmpty() ^ true) {
                    }
                    this.label = 2;
                    if (protocolViewModel.updateTabIndex(iIntValue, this) == coroutine_suspended) {
                    }
                }
                this.label = 3;
                if (ProtocolViewModel.this.updateSignState(this) == coroutine_suspended) {
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                protocolViewModel = ProtocolViewModel.this;
                iIntValue = protocolViewModel.getTabIndex().getReplayCache().isEmpty() ^ true ? 1 + ProtocolViewModel.this.getTabIndex().getReplayCache().get(0).intValue() : 1;
                this.label = 2;
                if (protocolViewModel.updateTabIndex(iIntValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 3;
                if (ProtocolViewModel.this.updateSignState(this) == coroutine_suspended) {
                }
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                this.label = 3;
                if (ProtocolViewModel.this.updateSignState(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolViewModel$remoteToSign$1", f = "ProtocolViewModel.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final String $bmpUrl;
        int label;

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolViewModel$remoteToSign$1$2", f = "ProtocolViewModel.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
            private Object L$0;
            Object L$1;
            int label;
            final ProtocolViewModel this$0;

            AnonymousClass2(ProtocolViewModel protocolViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = protocolViewModel;
            }

            @Override
            public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = flowCollector;
                anonymousClass2.L$1 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowCollector flowCollector = (FlowCollector) this.L$0;
                    Throwable th = (Throwable) this.L$1;
                    this.this$0.toastMessage("签署失败: " + th.getMessage());
                    this.L$0 = null;
                    this.label = 1;
                    if (flowCollector.emit(Boxing.boxBoolean(false), this) == coroutine_suspended) {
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

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "emit", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        static final class AnonymousClass3<T> implements FlowCollector {
            final ProtocolViewModel this$0;

            AnonymousClass3(ProtocolViewModel protocolViewModel) {
                this.this$0 = protocolViewModel;
            }

            @Override
            public Object emit(Object obj, Continuation continuation) {
                return emit(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) continuation);
            }

            public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                ProtocolViewModel$remoteToSign$1$3$emit$1 protocolViewModel$remoteToSign$1$3$emit$1;
                AnonymousClass3<T> anonymousClass3;
                if (continuation instanceof ProtocolViewModel$remoteToSign$1$3$emit$1) {
                    protocolViewModel$remoteToSign$1$3$emit$1 = (ProtocolViewModel$remoteToSign$1$3$emit$1) continuation;
                    if ((protocolViewModel$remoteToSign$1$3$emit$1.label & Integer.MIN_VALUE) != 0) {
                        protocolViewModel$remoteToSign$1$3$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        protocolViewModel$remoteToSign$1$3$emit$1 = new ProtocolViewModel$remoteToSign$1$3$emit$1(this, continuation);
                    }
                }
                Object obj = protocolViewModel$remoteToSign$1$3$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = protocolViewModel$remoteToSign$1$3$emit$1.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableSharedFlow<Boolean> mutableSharedFlowIsSigned = this.this$0.isSigned();
                    Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                    protocolViewModel$remoteToSign$1$3$emit$1.L$0 = this;
                    protocolViewModel$remoteToSign$1$3$emit$1.label = 1;
                    if (mutableSharedFlowIsSigned.emit(boolBoxBoolean, protocolViewModel$remoteToSign$1$3$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass3 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    anonymousClass3 = (AnonymousClass3) protocolViewModel$remoteToSign$1$3$emit$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                AbsViewModel.hideProgress$default(anonymousClass3.this$0, 0L, 1, null);
                return Unit.INSTANCE;
            }
        }

        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bmpUrl = str;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProtocolViewModel.this.new AnonymousClass1(this.$bmpUrl, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Flow<LResponse> flowSignProtocols = ProtocolViewModel.this.userRepository.signProtocols(this.$bmpUrl);
                this.label = 1;
                if (FlowKt.m2971catch(new Flow<Boolean>() {

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                        final FlowCollector $this_unsafeFlow;

                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolViewModel$remoteToSign$1$invokeSuspend$$inlined$map$1$2", f = "ProtocolViewModel.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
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
                        Object objCollect = flowSignProtocols.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                }, new AnonymousClass2(ProtocolViewModel.this, null)).collect(new AnonymousClass3(ProtocolViewModel.this), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolViewModel$sign$1", f = "ProtocolViewModel.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Bitmap $bitmap;
        int label;

        AnonymousClass1(Bitmap bitmap, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProtocolViewModel.this.new AnonymousClass1(this.$bitmap, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(ThreadPlugins.INSTANCE.getFileDispatcher(), new ProtocolViewModel$sign$1$bmpFile$1(ProtocolViewModel.this, this.$bitmap, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                ProtocolViewModel.this.toastMessage("生成手写图片失败");
                AbsViewModel.hideProgress$default(ProtocolViewModel.this, 0L, 1, null);
                return Unit.INSTANCE;
            }
            final ProtocolViewModel protocolViewModel = ProtocolViewModel.this;
            UploadHelper.uploadFileLogService(str, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                }

                @Override
                public void onError(int errorCode, String errorMsg) {
                    super.onError(errorCode, errorMsg);
                    AbsViewModel.hideProgress$default(protocolViewModel, 0L, 1, null);
                    LiveDataExtKt.set(protocolViewModel.getShowMessage(), "上传签名文件失败，请重试");
                }

                @Override
                public void onNext(String result) {
                    String str3 = result;
                    if (str3 == null || str3.length() == 0) {
                        LiveDataExtKt.set(protocolViewModel.getShowMessage(), "未获取到签名文件地址");
                    } else {
                        protocolViewModel.remoteToSign(result);
                    }
                }
            });
            return Unit.INSTANCE;
        }
    }

    private final String createBmpFile(Bitmap bitmap) throws IOException {
        FileOutputStream fileOutputStream;
        String str;
        if (bitmap == null) {
            return null;
        }
        try {
            str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/bitmap.png";
            fileOutputStream = new FileOutputStream(str);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            } catch (Throwable unused) {
                try {
                    str = (String) null;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return str;
                } catch (Throwable th) {
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            }
        } catch (Throwable unused2) {
            fileOutputStream = null;
        }
        fileOutputStream.close();
        return str;
    }

    private static final UserAgreementUrls m1421loadProtocols$lambda0(ProtocolViewModel protocolViewModel, ZOptional zOptional) {
        Intrinsics.checkNotNullParameter(protocolViewModel, "this$0");
        Intrinsics.checkNotNullParameter(zOptional, "it");
        return zOptional.isPresent() ? (UserAgreementUrls) zOptional.get() : protocolViewModel.userRepository.getUserAgreementUrls();
    }

    private final void remoteToSign(String bmpUrl) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(bmpUrl, null), 3, null);
    }

    public final MutableSharedFlow<Set<String>> getHasReadProtocols() {
        return this.hasReadProtocols;
    }

    public final MutableSharedFlow<List<Pair<String, String>>> getProtocols() {
        return this.protocols;
    }

    public final MutableSharedFlow<Boolean> getSignEnable() {
        return this.signEnable;
    }

    public final MutableSharedFlow<Integer> getTabIndex() {
        return this.tabIndex;
    }

    public final MutableSharedFlow<Boolean> isSigned() {
        return this.isSigned;
    }

    public final void loadProtocols() {
        this.userRepository.reqUserAgreementUrls().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ProtocolViewModel.m1421loadProtocols$lambda0(this.f$0, (ZOptional) obj);
            }
        }).subscribe(new MyObserver<UserAgreementUrls>(getCompositeDisposable()) {
            @Override
            public void onNext(UserAgreementUrls result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(ProtocolViewModel.this), null, null, new ProtocolViewModel$loadProtocols$2$onNext$1(ProtocolViewModel.this, result, null), 3, null);
            }
        });
    }

    public final void read(String key) {
        String str = key;
        if (str == null || str.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(key, null), 3, null);
    }

    public final void sign(Bitmap bitmap) {
        AbsViewModel.showProgress$default(this, null, 1, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(bitmap, null), 3, null);
    }

    public final Object updateSignState(Continuation<? super Unit> continuation) {
        List<Set<String>> replayCache = this.hasReadProtocols.getReplayCache();
        List listEmptyList = replayCache.isEmpty() ^ true ? replayCache.get(0) : CollectionsKt.emptyList();
        List<List<Pair<String, String>>> replayCache2 = this.protocols.getReplayCache();
        if (!(!replayCache2.isEmpty())) {
            return Unit.INSTANCE;
        }
        Object objEmit = this.signEnable.emit(Boxing.boxBoolean(listEmptyList.size() == replayCache2.get(0).size()), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final Object updateTabIndex(int i, Continuation<? super Unit> continuation) {
        Object objEmit = this.tabIndex.emit(Boxing.boxInt(i), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
