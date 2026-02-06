package com.xuehai.launcher.reminder;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.http.LCall;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.util.SharePreferencesUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.ext.HttpRequestExtKt;
import com.xuehai.launcher.ext.NetworkException;
import com.xuehai.launcher.reminder.CheckUpdateReminderCenter;
import com.xuehai.launcher.reminder.dialog.DialogCallbackExtKt;
import com.xuehai.launcher.reminder.dialog.MaterialDialog;
import com.xuehai.launcher.reminder.dialog.utils.LifecycleExtKt;
import com.zaze.utils.ToastUtil;
import com.zaze.utils.ZCallback;
import java.lang.reflect.Type;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0011\u001a\u00020\u000bH\u0002J\u0011\u0010\u0012\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J(\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017H\u0002J\u0014\u0010\u0018\u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001bH\u0002J!\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/reminder/CheckUpdateReminderCenter;", "", "()V", "KEY_IS_CHECK_SYSTEM_UPDATE", "", "TAG", "deviceUpdateList", "", "notificationView", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "checkNeedUpdate", "", "needUpdate", "", "context", "Landroid/content/Context;", "checkSystemUpdate", "dismissAlertDialog", "requestNeedUpdate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showAlertDialog", "cancelable", "onConfirm", "Lkotlin/Function0;", "showException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "showReminderDialog", "message", "", "onClickListener", "Landroid/view/View$OnClickListener;", "(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CheckUpdateReminderCenter {
    public static final String KEY_IS_CHECK_SYSTEM_UPDATE = "isCheckSystemUpdate";
    private static final String TAG = "CheckUpdateReminderCenter";
    private static MaterialDialog notificationView;
    public static final CheckUpdateReminderCenter INSTANCE = new CheckUpdateReminderCenter();
    private static final List<String> deviceUpdateList = CollectionsKt.listOf((Object[]) new String[]{"SM-P615C", "SM-P200", "SM-P620"});

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.reminder.CheckUpdateReminderCenter$checkNeedUpdate$2", f = "CheckUpdateReminderCenter.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        private static final void m1156invokeSuspend$lambda0(View view) {
            PolicyManager.getSettingPolicyProxy().openSoftUpdateView();
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CheckUpdateReminderCenter.INSTANCE.showReminderDialog("检测到平板系统有新版本", new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        CheckUpdateReminderCenter.AnonymousClass2.m1156invokeSuspend$lambda0(view);
                    }
                }, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.xuehai.launcher.reminder.CheckUpdateReminderCenter$checkSystemUpdate$1", f = "CheckUpdateReminderCenter.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Context $context;
        int label;

        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        private static final void m1157invokeSuspend$lambda0(boolean z, Context context) {
            PolicyManager.getSettingPolicyProxy().allowSoftUpdate(z);
            CheckUpdateReminderCenter.INSTANCE.checkNeedUpdate(z, context);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, continuation);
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
                this.label = 1;
                obj = CheckUpdateReminderCenter.INSTANCE.requestNeedUpdate(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            final boolean zBooleanValue = ((Boolean) obj).booleanValue();
            MyLog.d("CheckUpdateReminderCenter", "needUpdate=" + zBooleanValue);
            Handler handler = new Handler(Looper.getMainLooper());
            final Context context = this.$context;
            handler.post(new Runnable() {
                @Override
                public final void run() {
                    CheckUpdateReminderCenter.AnonymousClass1.m1157invokeSuspend$lambda0(zBooleanValue, context);
                }
            });
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.reminder.CheckUpdateReminderCenter", f = "CheckUpdateReminderCenter.kt", i = {0, 0}, l = {286}, m = "requestNeedUpdate", n = {"this", "request$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckUpdateReminderCenter.this.requestNeedUpdate(this);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.reminder.CheckUpdateReminderCenter", f = "CheckUpdateReminderCenter.kt", i = {0, 0}, l = {199}, m = "showReminderDialog", n = {"message", "onClickListener"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckUpdateReminderCenter.this.showReminderDialog(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.reminder.CheckUpdateReminderCenter$showReminderDialog$2", f = "CheckUpdateReminderCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final CharSequence $message;
        final View.OnClickListener $onClickListener;
        int label;

        AnonymousClass2(CharSequence charSequence, View.OnClickListener onClickListener, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$message = charSequence;
            this.$onClickListener = onClickListener;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$message, this.$onClickListener, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (CheckUpdateReminderCenter.notificationView == null && (obj2 = (Activity) CollectionsKt.lastOrNull((List) BaseApplication.INSTANCE.getInstance().getActivityList())) != null) {
                CharSequence charSequence = this.$message;
                final View.OnClickListener onClickListener = this.$onClickListener;
                CheckUpdateReminderCenter checkUpdateReminderCenter = CheckUpdateReminderCenter.INSTANCE;
                final MaterialDialog materialDialog = new MaterialDialog((Context) obj2, EditionModalDialog.INSTANCE);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Window window = materialDialog.getWindow();
                    if (window == null) {
                        window = null;
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        window.setType(2038);
                    } else {
                        window.setType(2003);
                    }
                    Result.m1512constructorimpl(window);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
                materialDialog.cancelable(true);
                MaterialDialog.message$default(materialDialog, null, charSequence, null, 5, null);
                DialogCallbackExtKt.onDismiss(materialDialog, new Function1<MaterialDialog, Unit>() {
                    @Override
                    public Unit invoke(MaterialDialog materialDialog2) {
                        invoke2(materialDialog2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(MaterialDialog materialDialog2) {
                        Intrinsics.checkNotNullParameter(materialDialog2, "it");
                        CheckUpdateReminderCenter checkUpdateReminderCenter2 = CheckUpdateReminderCenter.INSTANCE;
                        CheckUpdateReminderCenter.notificationView = null;
                    }
                });
                DialogCallbackExtKt.onCancel(materialDialog, new Function1<MaterialDialog, Unit>() {
                    @Override
                    public Unit invoke(MaterialDialog materialDialog2) {
                        invoke2(materialDialog2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(MaterialDialog materialDialog2) {
                        Intrinsics.checkNotNullParameter(materialDialog2, "it");
                        CheckUpdateReminderCenter checkUpdateReminderCenter2 = CheckUpdateReminderCenter.INSTANCE;
                        CheckUpdateReminderCenter.notificationView = null;
                    }
                });
                MaterialDialog.positiveButton$default(materialDialog, null, "暂不更新", new Function1<MaterialDialog, Unit>() {
                    @Override
                    public Unit invoke(MaterialDialog materialDialog2) {
                        invoke2(materialDialog2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(MaterialDialog materialDialog2) {
                        Intrinsics.checkNotNullParameter(materialDialog2, "it");
                        CheckUpdateReminderCenter.INSTANCE.dismissAlertDialog();
                    }
                }, 1, null);
                MaterialDialog.okButton$default(materialDialog, null, "立即更新", new Function1<MaterialDialog, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(MaterialDialog materialDialog2) {
                        invoke2(materialDialog2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(MaterialDialog materialDialog2) {
                        Intrinsics.checkNotNullParameter(materialDialog2, "it");
                        onClickListener.onClick(new View(materialDialog.getContext()));
                        CheckUpdateReminderCenter.INSTANCE.dismissAlertDialog();
                    }
                }, 1, null);
                LifecycleExtKt.lifecycleOwner(materialDialog, (LifecycleOwner) obj2);
                materialDialog.show();
                CheckUpdateReminderCenter.notificationView = materialDialog;
            }
            return Unit.INSTANCE;
        }
    }

    private CheckUpdateReminderCenter() {
    }

    private final void checkNeedUpdate(boolean needUpdate, Context context) {
        Boolean bool = (Boolean) SharePreferencesUtil.get("isCheckSystemUpdate", false);
        MyLog.d("CheckUpdateReminderCenter", "isCheckSystemUpdate=" + bool);
        Intrinsics.checkNotNullExpressionValue(bool, "isCheckSystemUpdate");
        if (bool.booleanValue() && needUpdate) {
            SharePreferencesUtil.put("isCheckSystemUpdate", false);
            showAlertDialog$default(this, context, false, new Function0<Unit>() {
                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    PolicyManager.getSettingPolicyProxy().openSoftUpdateView();
                }
            }, 2, null);
        }
        if (ClientConfig.INSTANCE.isStudentClient() && DeviceSupportCompat.INSTANCE.isSDKSupport()) {
            Calendar calendar = Calendar.getInstance();
            String str = "isCheckSystemUpdate_" + calendar.get(1) + '_' + calendar.get(2) + '_' + calendar.get(5);
            Boolean bool2 = (Boolean) SharePreferencesUtil.get(str, true);
            MyLog.d("CheckUpdateReminderCenter", "isCheckSystemUpdateYMD=" + bool2);
            Intrinsics.checkNotNullExpressionValue(bool2, "isCheckSystemUpdateYMD");
            if (bool2.booleanValue() && needUpdate) {
                SharePreferencesUtil.put(str, false);
                BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass2(null), 3, null);
            }
        }
    }

    private final void dismissAlertDialog() {
        MaterialDialog materialDialog = notificationView;
        if (materialDialog != null) {
            BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), Dispatchers.getMain(), null, new CheckUpdateReminderCenter$dismissAlertDialog$1$1(materialDialog, null), 2, null);
            notificationView = null;
        }
    }

    private final Object requestNeedUpdate(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        CheckUpdateReminderCenter checkUpdateReminderCenter;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        boolean zAreEqual = false;
        if (i == 0) {
            ResultKt.throwOnFailure(result);
            Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to("deviceModel", Build.MODEL), TuplesKt.to("userId", String.valueOf(SessionData.getUserId())), TuplesKt.to("version", Build.DISPLAY));
            try {
                String url = BaseRemoteDataSource.INSTANCE.formatUrl("/api/v1/pub/platform/system/updates/check", new Object[0]);
                LRequest.Builder builder = new LRequest.Builder();
                if (Intrinsics.areEqual("GET", "GET")) {
                    LRequest.Builder builder2 = builder.get();
                    if (!(mapMapOf instanceof Map)) {
                        mapMapOf = null;
                    }
                    builder2.url(url, mapMapOf);
                } else if (Intrinsics.areEqual("GET", "POST")) {
                    LRequestBody lRequestBodyCreate = LRequestBody.create(new Gson().toJson(mapMapOf));
                    Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(Gson().toJson(data))");
                    LRequest.Builder.url$default(builder.post(lRequestBodyCreate), url, null, 2, null);
                }
                LRequest lRequestBuild = builder.build();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = lRequestBuild;
                anonymousClass1.label = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass1), 1);
                cancellableContinuationImpl.initCancellability();
                final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                new LCall(lRequestBuild).execute(new ZCallback<String>() {
                    @Override
                    public void onCompleted() {
                    }

                    @Override
                    public void onError(int errorCode, String errorMsg) {
                        super.onError(errorCode, errorMsg);
                        NetworkException networkException = new NetworkException(errorCode, errorMsg);
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(networkException)));
                    }

                    @Override
                    public void onNext(String result2) {
                        Object objM1512constructorimpl;
                        UpdateBean updateBean;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Type type = new TypeToken<UpdateBean>() {
                            }.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                            if (!HttpRequestExtKt.stringOfType(type)) {
                                updateBean = (UpdateBean) HttpRequestExtKt.getGson().fromJson(result2, type);
                            } else {
                                if (result2 == 0) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.reminder.UpdateBean");
                                }
                                updateBean = (UpdateBean) result2;
                            }
                            objM1512constructorimpl = Result.m1512constructorimpl(updateBean);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                        }
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                        if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                            Result.Companion companion3 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m1512constructorimpl(objM1512constructorimpl));
                        }
                        CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl2;
                        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                        if (thM1515exceptionOrNullimpl != null) {
                            MyLog.e("suspendRequest->onFailure" + thM1515exceptionOrNullimpl.getMessage());
                            Result.Companion companion4 = Result.INSTANCE;
                            cancellableContinuation2.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(new NetworkException(ErrorCode.ERROR_PARSER_JSON.getCode(), ErrorCode.ERROR_PARSER_JSON.getMsg()))));
                        }
                    }
                });
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                checkUpdateReminderCenter = this;
            } catch (Exception e) {
                e = e;
                checkUpdateReminderCenter = this;
                e.printStackTrace();
                if (e instanceof NetworkException) {
                    checkUpdateReminderCenter.showException(e);
                }
                return Boxing.boxBoolean(zAreEqual);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            checkUpdateReminderCenter = (CheckUpdateReminderCenter) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(result);
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                if (e instanceof NetworkException) {
                }
                return Boxing.boxBoolean(zAreEqual);
            }
        }
        UpdateBean updateBean = (UpdateBean) result;
        if (updateBean != null) {
            zAreEqual = Intrinsics.areEqual(updateBean.getUpdate(), Boxing.boxBoolean(true));
        }
        return Boxing.boxBoolean(zAreEqual);
    }

    private final void showAlertDialog(Context context, boolean cancelable, final Function0<Unit> onConfirm) {
        try {
            DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), "检测到平板系统有新版本", 0, 2, null).positive("立即更新", new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    onConfirm.invoke();
                }
            }).cancelable(cancelable), "暂不更新", null, 2, null), context, null, 2, null).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void showAlertDialog$default(CheckUpdateReminderCenter checkUpdateReminderCenter, Context context, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        checkUpdateReminderCenter.showAlertDialog(context, z, function0);
    }

    private final void showException(final Exception e) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public final void run() {
                CheckUpdateReminderCenter.m1155showException$lambda2(e);
            }
        });
    }

    private static final void m1155showException$lambda2(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "$e");
        try {
            Result.Companion companion = Result.INSTANCE;
            String message = exc.getMessage();
            String str = message;
            if (!(str == null || StringsKt.isBlank(str))) {
                ToastUtil.toast(XhApplication.mContext, message);
            }
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final Object showReminderDialog(CharSequence charSequence, View.OnClickListener onClickListener, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = charSequence;
            anonymousClass1.L$1 = onClickListener;
            anonymousClass1.label = 1;
            if (DelayKt.delay(1500L, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            onClickListener = (View.OnClickListener) anonymousClass1.L$1;
            charSequence = (CharSequence) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), Dispatchers.getMain(), null, new AnonymousClass2(charSequence, onClickListener, null), 2, null);
        return Unit.INSTANCE;
    }

    public final void checkSystemUpdate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MyLog.d("CheckUpdateReminderCenter", "checkSystemUpdate");
        if (deviceUpdateList.contains(Build.MODEL)) {
            ThreadPlugins.INSTANCE.getMyScope().launchInRequest(new AnonymousClass1(context, null));
            return;
        }
        MyLog.d("CheckUpdateReminderCenter", "设备验证失败,MODEL=" + Build.MODEL);
    }
}
