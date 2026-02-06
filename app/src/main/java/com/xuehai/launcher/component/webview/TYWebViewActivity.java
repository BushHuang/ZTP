package com.xuehai.launcher.component.webview;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.JavascriptInterface;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.constants.error.ErrorCode;
import com.xuehai.launcher.common.http.LCall;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.component.databinding.ActivityTyLoginWebviewBinding;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.webview.TYWebViewActivity;
import com.xuehai.launcher.data.cache.UrlCache;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.ext.HttpRequestExtKt;
import com.xuehai.launcher.ext.NetworkException;
import com.zaze.utils.ZCallback;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/component/webview/TYWebViewActivity;", "Lcom/xuehai/launcher/component/webview/WebViewStubActivity;", "()V", "source", "", "getSource", "()I", "source$delegate", "Lkotlin/Lazy;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "statusBarColor", "LoginJs", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TYWebViewActivity extends WebViewStubActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy source = LazyKt.lazy(new Function0<Integer>() {
        {
            super(0);
        }

        @Override
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getIntent().getIntExtra("source", 1));
        }
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J&\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/component/webview/TYWebViewActivity$LoginJs;", "", "(Lcom/xuehai/launcher/component/webview/TYWebViewActivity;)V", "dataToClient", "", "code", "", "state", "notifyLoginSuccess", "context", "Landroid/content/Context;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class LoginJs {
        public LoginJs() {
        }

        private static final void m584dataToClient$lambda0(LoginJs loginJs, String str, String str2) {
            Intrinsics.checkNotNullParameter(loginJs, "this$0");
            loginJs.notifyLoginSuccess(XhApplication.mContext, str, str2);
        }

        private final void notifyLoginSuccess(Context context, String code, String state) {
            if (context != null) {
                Intent intent = new Intent("ACTION_LOGIN_TY_COMPLETE");
                intent.putExtra("code", code);
                intent.putExtra("state", state);
                context.sendBroadcast(intent);
            }
            TYWebViewActivity tYWebViewActivity = TYWebViewActivity.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                tYWebViewActivity.finish();
                Result.m1512constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
        }

        @JavascriptInterface
        public final void dataToClient(final String code, final String state) {
            TYWebViewActivity.this.runOnUiThread(new Runnable() {
                @Override
                public final void run() {
                    TYWebViewActivity.LoginJs.m584dataToClient$lambda0(this.f$0, code, state);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.webview.TYWebViewActivity$init$3", f = "TYWebViewActivity.kt", i = {0, 0}, l = {150}, m = "invokeSuspend", n = {"$completion$iv", "request$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final ActivityTyLoginWebviewBinding $binding;
        final Ref.ObjectRef<String> $url;
        Object L$0;
        Object L$1;
        int label;
        final TYWebViewActivity this$0;

        AnonymousClass3(Ref.ObjectRef<String> objectRef, ActivityTyLoginWebviewBinding activityTyLoginWebviewBinding, TYWebViewActivity tYWebViewActivity, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$url = objectRef;
            this.$binding = activityTyLoginWebviewBinding;
            this.this$0 = tYWebViewActivity;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$url, this.$binding, this.this$0, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object objM1512constructorimpl;
            String message;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.ObjectRef<String> objectRef = this.$url;
                    Result.Companion companion = Result.INSTANCE;
                    String str2 = objectRef.element;
                    LRequest.Builder builder = new LRequest.Builder();
                    if (Intrinsics.areEqual("GET", "GET")) {
                        builder.get().url(str2, null);
                    } else if (Intrinsics.areEqual("GET", "POST")) {
                        LRequestBody lRequestBodyCreate = LRequestBody.create(new Gson().toJson((Object) null));
                        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(Gson().toJson(data))");
                        LRequest.Builder.url$default(builder.post(lRequestBodyCreate), str2, null, 2, null);
                    }
                    LRequest lRequestBuild = builder.build();
                    this.L$0 = this;
                    this.L$1 = lRequestBuild;
                    this.label = 1;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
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
                            Result.Companion companion2 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(networkException)));
                        }

                        @Override
                        public void onNext(String result) {
                            Object objM1512constructorimpl2;
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                Type type = new TypeToken<String>() {
                                }.getType();
                                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                                if (!HttpRequestExtKt.stringOfType(type)) {
                                    result = (String) HttpRequestExtKt.getGson().fromJson(result, type);
                                } else if (result == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                objM1512constructorimpl2 = Result.m1512constructorimpl(result);
                            } catch (Throwable th) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM1512constructorimpl2 = Result.m1512constructorimpl(ResultKt.createFailure(th));
                            }
                            CancellableContinuation cancellableContinuation = cancellableContinuationImpl2;
                            if (Result.m1519isSuccessimpl(objM1512constructorimpl2)) {
                                Result.Companion companion4 = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m1512constructorimpl(objM1512constructorimpl2));
                            }
                            CancellableContinuation cancellableContinuation2 = cancellableContinuationImpl2;
                            Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl2);
                            if (thM1515exceptionOrNullimpl != null) {
                                MyLog.e("suspendRequest->onFailure" + thM1515exceptionOrNullimpl.getMessage());
                                Result.Companion companion5 = Result.INSTANCE;
                                cancellableContinuation2.resumeWith(Result.m1512constructorimpl(ResultKt.createFailure(new NetworkException(ErrorCode.ERROR_PARSER_JSON.getCode(), ErrorCode.ERROR_PARSER_JSON.getMsg()))));
                            }
                        }
                    });
                    obj = cancellableContinuationImpl.getResult();
                    if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM1512constructorimpl = Result.m1512constructorimpl((String) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
            ActivityTyLoginWebviewBinding activityTyLoginWebviewBinding = this.$binding;
            TYWebViewActivity tYWebViewActivity = this.this$0;
            if (Result.m1519isSuccessimpl(objM1512constructorimpl) && (str = (String) objM1512constructorimpl) != null) {
                activityTyLoginWebviewBinding.webViewStub.loadUrl(new JSONObject(str).getString("redirectUri"));
                activityTyLoginWebviewBinding.webViewStub.getWebView().addJavascriptInterface(tYWebViewActivity.new LoginJs(), "LoginJS");
            }
            Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
            if (thM1515exceptionOrNullimpl != null && (message = thM1515exceptionOrNullimpl.getMessage()) != null) {
                ViewExtKt.toast(message);
            }
            return Unit.INSTANCE;
        }
    }

    private final int getSource() {
        return ((Number) this.source.getValue()).intValue();
    }

    private static final void m583init$lambda0(TYWebViewActivity tYWebViewActivity, View view) {
        Intrinsics.checkNotNullParameter(tYWebViewActivity, "this$0");
        tYWebViewActivity.onBackPressed();
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        ActivityTyLoginWebviewBinding activityTyLoginWebviewBinding = (ActivityTyLoginWebviewBinding) DataBindingUtil.setContentView(this, R.layout.activity_ty_login_webview);
        activityTyLoginWebviewBinding.webViewStub.setNeedProgressBar(false);
        WebViewStub webViewStub = activityTyLoginWebviewBinding.webViewStub;
        Intrinsics.checkNotNullExpressionValue(webViewStub, "binding.webViewStub");
        setupWebViewStub(webViewStub);
        Toolbar toolbar = activityTyLoginWebviewBinding.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "binding.toolbar");
        AppCompatActivityExtKt.setupActionBar(this, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(false);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        activityTyLoginWebviewBinding.toolbar.setNavigationIcon(R.drawable.nav_back_grey_selector);
        activityTyLoginWebviewBinding.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TYWebViewActivity.m583init$lambda0(this.f$0, view);
            }
        });
        activityTyLoginWebviewBinding.tvTitle.setText("登录");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = UrlCache.getHttpUrl() + "/api/v1/pub/platform/tyzx/oauth/login-url";
        if (getSource() == 2) {
            activityTyLoginWebviewBinding.tvTitle.setText("个人中心");
            objectRef.element = UrlCache.getHttpUrl() + "/api/v1/pub/platform/tyzx/oauth/user-center";
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass3(objectRef, activityTyLoginWebviewBinding, this, null), 3, null);
    }

    @Override
    public void onBackPressed() {
        if (((WebViewStub) _$_findCachedViewById(R.id.web_view_stub)).getWebView().canGoBack()) {
            ((WebViewStub) _$_findCachedViewById(R.id.web_view_stub)).getWebView().goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
