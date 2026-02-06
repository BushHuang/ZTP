package com.xuehai.launcher.debug;

import android.app.Activity;
import android.app.Application;
import android.content.DialogInterface;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.DeadSystemException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.gson.Gson;
import com.xh.logutils.LogManager;
import com.xh.xhcore.common.statistic.DataCollectionUtil;
import com.xh.xhcore.common.util.XHTipView;
import com.xuehai.ZtyPlatform;
import com.xuehai.launcher.App;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.RequestHelper;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.sdk.proxy.RestrictionPolicyProxy;
import com.xuehai.launcher.compat.crack.DeviceChecker;
import com.xuehai.launcher.component.MdmLog;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.location.LocationHelper;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.SignatureInfo;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.BuryUtil;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.app.AppStorageFileDataHelper;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.data.util.plugins.rx.MySingleObserver;
import com.xuehai.launcher.debug.DebugViewModel;
import com.xuehai.launcher.developer.DeveloperActivity;
import com.xuehai.launcher.log.ClientLogManager;
import com.xuehai.launcher.log.LogFile;
import com.xuehai.launcher.router.ApplicationLike;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.safe.SafeActivity;
import com.xuehai.launcher.user.RefreshTokenUtil;
import com.xuehai.provider.core.CPVDProcess;
import com.xuehai.provider.core.db.CPVDApp;
import com.xuehai.provider.core.font.FontProvider;
import com.xuehai.provider.core.font.FontType;
import com.xuehai.service.control.ControlServer;
import com.zaze.utils.FileUtil;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 92\u00020\u0001:\u00019B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020#J\u0010\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020\u0007H\u0002J\u0006\u0010/\u001a\u00020\u0011J\b\u00100\u001a\u00020\u0011H\u0002J\u000e\u00101\u001a\u00020\u00072\u0006\u0010,\u001a\u00020-J\b\u00102\u001a\u00020\u0011H\u0002J\u000e\u00103\u001a\u00020\u00072\u0006\u0010,\u001a\u00020-J\b\u00104\u001a\u00020\u0011H\u0002J\u0006\u00105\u001a\u00020\u0011J\u0010\u00106\u001a\u00020\u00072\u0006\u0010,\u001a\u00020-H\u0002J\u0006\u00107\u001a\u00020\u0011J\b\u00108\u001a\u00020\u0011H\u0002R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR!\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0014j\b\u0012\u0004\u0012\u00020\u0011`\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000eR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/debug/DebugViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "activationCodeDialog", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "", "getActivationCodeDialog", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "camera", "Landroidx/lifecycle/MutableLiveData;", "", "getCamera", "()Landroidx/lifecycle/MutableLiveData;", "debugData", "", "Lcom/xuehai/launcher/debug/DebugBean;", "getDebugData", "debugList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getDebugList", "()Ljava/util/ArrayList;", "debugMinSpace", "getDebugMinSpace", "debugReleaseNoteReminder", "getDebugReleaseNoteReminder", "developWuchuang", "getDevelopWuchuang", "floatWindowPermission", "getFloatWindowPermission", "floatingView", "Landroid/widget/ImageView;", "imeIndex", "", "getImeIndex", "()I", "setImeIndex", "(I)V", "add", "debugBean", "type", "addFloatWindow", "activity", "Landroid/app/Activity;", "checkAppStorageFileCount", "debug", "deleteFontPath", "destroy", "fontTest", "initDebug", "initNightForbids", "mockInputMethod", "removeFloatWindow", "setXhInputMethod", "webView", "Companion", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DebugViewModel extends AbsAndroidViewModel {
    private static final String TAG = "DebugViewModel";
    private final SingleLiveEvent<Unit> activationCodeDialog;
    private final MutableLiveData<Object> camera;
    private final MutableLiveData<List<DebugBean>> debugData;
    private final ArrayList<DebugBean> debugList;
    private final MutableLiveData<Object> debugMinSpace;
    private final MutableLiveData<Object> debugReleaseNoteReminder;
    private final MutableLiveData<Object> developWuchuang;
    private final MutableLiveData<Object> floatWindowPermission;
    private ImageView floatingView;
    private int imeIndex;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass18 extends Lambda implements Function1<View, Unit> {
        AnonymousClass18() {
            super(1);
        }

        private static final Unit m967invoke$lambda0() {
            if (Build.VERSION.SDK_INT < 24 || !new Random().nextBoolean()) {
                MdmLog.e("[Lc]::Debug", "模拟DeadObjectException\n", new DeadObjectException());
            } else {
                MdmLog.e("[Lc]::Debug", "模拟DeadSystemException\n", new DeadSystemException());
            }
            return Unit.INSTANCE;
        }

        @Override
        public Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        public final void invoke2(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            Observable.fromCallable(new Callable() {
                @Override
                public final Object call() {
                    return DebugViewModel.AnonymousClass18.m967invoke$lambda0();
                }
            }).subscribe(new MyObserver(DebugViewModel.this.getCompositeDisposable()));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass25 extends Lambda implements Function1<View, Unit> {
        public static final AnonymousClass25 INSTANCE = new AnonymousClass25();

        AnonymousClass25() {
            super(1);
        }

        private static final void m968invoke$lambda1(View view, DialogInterface dialogInterface) {
            Intrinsics.checkNotNullParameter(view, "$it");
            ActivityUtil.finish(view.getContext());
        }

        @Override
        public Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        public final void invoke2(final View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            CPVDApp cPVDApp = new CPVDApp();
            cPVDApp.setPkgName(BaseApplication.INSTANCE.getInstance().getPackageName());
            cPVDApp.setVersionCode(0L);
            cPVDApp.setVersionName("test_v1.0.1.99991212");
            cPVDApp.setForced(true);
            XHTipView.tipUpdateDialog(view.getContext(), new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    DebugViewModel.AnonymousClass25.m968invoke$lambda1(view, dialogInterface);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass31 extends Lambda implements Function1<View, Unit> {
        public static final AnonymousClass31 INSTANCE = new AnonymousClass31();

        AnonymousClass31() {
            super(1);
        }

        private static final void m969invoke$lambda2() throws Throwable {
            ArrayList arrayList = new ArrayList();
            arrayList.add(LogFile.LOG_DIR_CRASH_AND_UPLOAD);
            arrayList.add(LogFile.LOG_DIR_APP_ERROR);
            arrayList.add(LogFile.CRASH_LOG_PATH);
            arrayList.add(LogFile.NETWORK_ERROR_LOG_PATH);
            arrayList.add(LogFile.INSTANCE.getLOG_DIR_UPLOAD_BY_IO());
            arrayList.add(LogFile.INSTANCE.getLOG_DIR_UPLOAD_BY_IO());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ClientLogManager.checkAndUploadKibanaLog((String) it.next());
            }
            ClientLogManager.checkAndUploadFileLogDir(LogFile.INSTANCE.getLOG_DIR_UPLOAD_BY_FILE());
        }

        @Override
        public Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        public final void invoke2(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            ThreadPlugins.runInIoThread(new Runnable() {
                @Override
                public final void run() throws Throwable {
                    DebugViewModel.AnonymousClass31.m969invoke$lambda2();
                }
            });
        }
    }

    public DebugViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.debugData = new MutableLiveData<>();
        this.debugList = new ArrayList<>();
        this.developWuchuang = new MutableLiveData<>();
        this.activationCodeDialog = new SingleLiveEvent<>();
        this.debugMinSpace = new MutableLiveData<>();
        this.debugReleaseNoteReminder = new MutableLiveData<>();
        this.camera = new MutableLiveData<>();
        this.floatWindowPermission = new MutableLiveData<>();
    }

    private final void addFloatWindow(Activity activity) {
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
            layoutParams.gravity = 8388693;
            layoutParams.x = 0;
            layoutParams.y = 200;
            if (this.floatingView != null) {
                removeFloatWindow(activity);
            }
            ImageView imageView = new ImageView(activity);
            this.floatingView = imageView;
            if (imageView != null) {
                imageView.setLayoutParams(new ViewGroup.LayoutParams(200, 200));
                imageView.setImageResource(2131624013);
            }
            activity.getWindowManager().addView(this.floatingView, layoutParams);
        } catch (Throwable th) {
            MyLog.e("DebugViewModel", "添加悬浮窗失败", th);
        }
        MyLog.i("DebugViewModel", "添加悬浮窗End");
    }

    private final void checkAppStorageFileCount() {
        Single.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return DebugViewModel.m965checkAppStorageFileCount$lambda7();
            }
        }).subscribeOn(ThreadPlugins.fileScheduler()).observeOn(AndroidSchedulers.mainThread()).subscribe(new MySingleObserver<Map<String, Object>>() {
            @Override
            public void onSuccess(Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onSuccess((AnonymousClass2) result);
                MyLog.i("[Lc]::Debug", "获取到应用存储文件总数: " + new Gson().toJson(result));
            }
        });
    }

    private static final Map m965checkAppStorageFileCount$lambda7() {
        String packageName = BaseApplication.INSTANCE.getInstance().getPackageName();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        linkedHashSet.add(packageName);
        linkedHashSet.add("com.xh.acldtch");
        linkedHashSet.add("com.xh.acldstu");
        linkedHashSet.add("com.xh.arespunc");
        linkedHashSet.add("com.xh.smartclasstch");
        linkedHashSet.add("com.xh.fellowstu");
        linkedHashSet.add("com.xh.dict");
        linkedHashSet.add("com.xh.aartunc");
        linkedHashSet.add("com.xh.calculator");
        linkedHashSet.add("com.xh.abrutch");
        HashSet hashSet = new HashSet();
        String[] list = new File(FilePath.BASE_PATH).list();
        if (list != null) {
            for (String str : list) {
                try {
                    if (Integer.parseInt(str) >= 0) {
                        hashSet.add(str);
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        hashSet.add("0");
        hashSet.add(String.valueOf(SessionData.getSchoolId()));
        return AppStorageFileDataHelper.calculateAppFileCount(linkedHashSet, (HashSet<String>) hashSet);
    }

    private final DebugBean deleteFontPath() {
        return new DebugBean("清除字体目录", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                FileUtil.deleteFile(FilePath.KEEP_DIR + "/font");
            }
        });
    }

    private final DebugBean fontTest() {
        return new DebugBean("可下载字体(宋体)", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                View childAt = ((ViewGroup) view).getChildAt(0);
                if (childAt == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
                }
                ((TextView) childAt).setTypeface(FontProvider.getTypeface(FontType.SERIF_REGULAR));
            }
        });
    }

    private final DebugBean initNightForbids() {
        return new DebugBean("初始化夜禁", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) throws JSONException {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) throws JSONException {
                Intrinsics.checkNotNullParameter(view, "it");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("beginTime", "0");
                jSONObject.put("endTime", "0");
                jSONObject.put("userId", String.valueOf(SessionData.getUserId()));
                LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), "http://control.yunzuoye.net/api/v1/nightForbids", null, 2, null);
                LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
                Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(jsonObj)");
                RequestHelper.requestWithRestful(builderUrl$default.post(lRequestBodyCreate).build(), null);
            }
        });
    }

    private final void removeFloatWindow(Activity activity) {
        MyLog.i("DebugViewModel", "删除悬浮窗");
        try {
            ImageView imageView = this.floatingView;
            if (imageView != null) {
                activity.getWindowManager().removeView(imageView);
                this.floatingView = null;
            }
        } catch (Throwable th) {
            MyLog.e("DebugViewModel", "删除悬浮窗失败", th);
        }
        MyLog.i("DebugViewModel", "删除悬浮窗End");
    }

    private final DebugBean webView() {
        return new DebugBean("测试 WebView", new Function1<View, Unit>() {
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
                ActivityUtil.startActivity(DebugViewModel.this.getApplication().getApplicationContext(), (Class<?>) WebViewActivity.class);
            }
        });
    }

    public final void add(DebugBean debugBean, int type) {
        Intrinsics.checkNotNullParameter(debugBean, "debugBean");
        debugBean.setType(type);
        this.debugList.add(debugBean);
    }

    public final DebugBean debug() {
        return new DebugBean("用户信息", new Function1<View, Unit>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xuehai.launcher.debug.DebugViewModel$debug$1$1", f = "DebugViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C01281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;

                C01281(Continuation<? super C01281> continuation) {
                    super(2, continuation);
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C01281(continuation);
                }

                @Override
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C01281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Account account = SessionData.getAccount();
                    MyLog.i("[Lc]::Debug", "用户信息 [userId = " + account.getUserId() + "，userName = " + account.getUserName() + "，schoolId = " + account.getSchoolId() + "，schoolName = " + account.getSchoolName() + ']');
                    return Unit.INSTANCE;
                }
            }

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
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(DebugViewModel.this), null, null, new C01281(null), 3, null);
            }
        });
    }

    public final void destroy(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        removeFloatWindow(activity);
    }

    public final SingleLiveEvent<Unit> getActivationCodeDialog() {
        return this.activationCodeDialog;
    }

    public final MutableLiveData<Object> getCamera() {
        return this.camera;
    }

    public final MutableLiveData<List<DebugBean>> getDebugData() {
        return this.debugData;
    }

    public final ArrayList<DebugBean> getDebugList() {
        return this.debugList;
    }

    public final MutableLiveData<Object> getDebugMinSpace() {
        return this.debugMinSpace;
    }

    public final MutableLiveData<Object> getDebugReleaseNoteReminder() {
        return this.debugReleaseNoteReminder;
    }

    public final MutableLiveData<Object> getDevelopWuchuang() {
        return this.developWuchuang;
    }

    public final MutableLiveData<Object> getFloatWindowPermission() {
        return this.floatWindowPermission;
    }

    public final int getImeIndex() {
        return this.imeIndex;
    }

    public final void initDebug(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.debugList.clear();
        add(debug(), 0);
        add(new DebugBean("Camera竖屏默认", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/camera");
                Bundle bundle = new Bundle();
                bundle.putString("pp_parent_cache_dir", "");
                bundle.putIntegerArrayList("pp_image_actions", CollectionsKt.arrayListOf(1, 2, 4, 8, 16, 32));
                bundle.putBoolean("pp_camera_hide_multi", false);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                bundle.putString("pp_image_complete_text", "吃了吗");
                bundle.putBoolean("pp_image_can_scale", true);
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("CameraX竖屏默认", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/camerax");
                Bundle bundle = new Bundle();
                bundle.putString("pp_parent_cache_dir", "");
                bundle.putIntegerArrayList("pp_image_actions", CollectionsKt.arrayListOf(1, 2, 4, 8, 16, 32));
                bundle.putBoolean("pp_camera_hide_multi", false);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                bundle.putString("pp_image_complete_text", "竖屏默认");
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("CameraX竖屏默认，自动切边增强", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/camerax");
                Bundle bundle = new Bundle();
                bundle.putString("pp_parent_cache_dir", "");
                bundle.putIntegerArrayList("pp_image_actions", CollectionsKt.arrayListOf(1, 2, 4, 8, 16, 32));
                bundle.putBoolean("pp_image_auto_crop_enhance", true);
                bundle.putBoolean("pp_camera_hide_multi", false);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                bundle.putString("pp_image_complete_text", "竖屏默认");
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("CameraX横屏自旋、横屏编辑", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/camerax");
                Bundle bundle = new Bundle();
                bundle.putString("pp_parent_cache_dir", "");
                bundle.putIntegerArrayList("pp_image_actions", CollectionsKt.arrayListOf(1, 2, 4, 8, 16, 32));
                bundle.putBoolean("pp_camera_hide_multi", true);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                bundle.putString("pp_image_complete_text", "横屏完成");
                bundle.putInt("pp_screen_orientation", 0);
                bundle.putInt("pp_camerax_screen_orientation", 0);
                bundle.putBoolean("pp_camerax_auto_rotation", true);
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("CameraX竖屏固定、横屏编辑", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/camerax");
                Bundle bundle = new Bundle();
                bundle.putString("pp_parent_cache_dir", "");
                bundle.putIntegerArrayList("pp_image_actions", CollectionsKt.arrayListOf(1, 2, 4, 8, 16, 32));
                bundle.putBoolean("pp_camera_hide_multi", true);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                bundle.putString("pp_image_complete_text", "横屏完成");
                bundle.putInt("pp_screen_orientation", 0);
                bundle.putInt("pp_camerax_screen_orientation", 1);
                bundle.putBoolean("pp_camerax_auto_rotation", false);
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("跳转拍照增强组件只裁剪", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/camerax");
                Bundle bundle = new Bundle();
                bundle.putIntegerArrayList("pp_image_actions", CollectionsKt.arrayListOf(2));
                bundle.putBoolean("pp_camera_hide_multi", true);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                bundle.putString("pp_image_complete_text", "只裁剪");
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("跳转本地相册选择默认", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/albumSelect");
                Bundle bundle = new Bundle();
                bundle.putString("pp_parent_cache_dir", "");
                bundle.putIntegerArrayList("pp_image_actions", CollectionsKt.arrayListOf(1, 2, 4, 8, 16, 32));
                bundle.putBoolean("pp_camera_hide_multi", false);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                bundle.putInt("pp_album_select_num", 7);
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("跳转本地相册选择v2", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/albumSelect");
                Bundle bundle = new Bundle();
                bundle.putString("pp_parent_cache_dir", "");
                bundle.putIntegerArrayList("pp_image_actions", CollectionsKt.arrayListOf(1, 2, 4, 8, 16, 64));
                bundle.putBoolean("pp_camera_hide_multi", false);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                bundle.putInt("pp_image_edit_version", 2);
                bundle.putInt("pp_album_select_num", 7);
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("跳转拍照增强组件v2", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/camerax");
                Bundle bundle = new Bundle();
                bundle.putIntegerArrayList("pp_image_actions", CollectionsKt.arrayListOf(1024, 128, 64, 256, 512, 8, 16, 1, 2));
                bundle.putBoolean("pp_camera_hide_multi", false);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                bundle.putInt("pp_image_edit_version", 2);
                bundle.putString("pp_image_complete_text", "完成v2");
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("拍单题", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/camerax");
                Bundle bundle = new Bundle();
                bundle.putBoolean("pp_camerax_only_single_question", true);
                bundle.putBoolean("pp_camera_hide_multi", true);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("跳转拍照增强组件v3（未完成）", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard postcardBuild = ZRouter.build("/photoplus/ui/camerax");
                Bundle bundle = new Bundle();
                bundle.putIntegerArrayList("pp_image_actions", CollectionsKt.arrayListOf(1, 2, 4, 8, 16));
                bundle.putBoolean("pp_camera_hide_multi", false);
                bundle.putBoolean("pp_camera_hide_exposure", true);
                bundle.putInt("pp_image_edit_version", 3);
                bundle.putString("pp_image_complete_text", "完成v3");
                postcardBuild.setExtras(bundle);
                Postcard.navigate$default(postcardBuild, view.getContext(), 0, null, 6, null);
            }
        }), 1);
        add(new DebugBean("获取网络认证状态", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                NetworkCapabilities networkCapabilities;
                Intrinsics.checkNotNullParameter(view, "it");
                Object systemService = view.getContext().getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
                    return;
                }
                if (networkCapabilities.hasCapability(17)) {
                    MyLog.w("[Lc]::", "网络需要认证");
                } else {
                    MyLog.i("[Lc]::", "网络不需要认证");
                }
            }
        }), 2);
        add(webView(), 2);
        add(setXhInputMethod(), 2);
        add(mockInputMethod(), 2);
        add(new DebugBean("跳转签收表", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Postcard.navigate$default(new Postcard("/user/signature"), view.getContext(), 0, null, 6, null);
            }
        }), 3);
        add(new DebugBean("清除签收表信息", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                ModelFactory.getSignatureModel().saveSignatureStatus(SignatureInfo.SignatureStatus.NO_STATUS);
            }
        }), 3);
        add(new DebugBean("获取域名防火墙", new Function1<View, Unit>() {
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
                ModelFactory.getFirewallModel().reqFirewallRules(ModelFactory.getVersionModel().getFirewallRulesVersion()).subscribe(new MyObserver(DebugViewModel.this.getCompositeDisposable()));
            }
        }), 4);
        add(new DebugBean("清除防火墙", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                PolicyManager.getFirewallPolicyProxy().cleanAppRules();
                PolicyManager.getFirewallPolicyProxy().cleanDomainRules();
            }
        }), 4);
        add(new DebugBean("设备安全检测", new Function1<View, Unit>() {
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
                DeviceChecker.INSTANCE.detectSafely(DebugViewModel.this.getApplication());
            }
        }), 5);
        add(new DebugBean("模拟DeadSystemException", new AnonymousClass18()), 5);
        add(new DebugBean("模拟崩溃", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                throw new NullPointerException("这是一个测试用的崩溃信息");
            }
        }), 5);
        add(new DebugBean("安全模式页", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                ActivityUtil.startActivity(view.getContext(), (Class<?>) SafeActivity.class);
            }
        }), 5);
        add(new DebugBean("打开OTA", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                PolicyManager.getRestrictionPolicyProxy().allowOTAUpgrade(true);
            }
        }), 6);
        add(new DebugBean("关闭OTA", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                PolicyManager.getRestrictionPolicyProxy().allowOTAUpgrade(false);
            }
        }), 6);
        add(new DebugBean("开发者模式", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                ActivityUtil.startActivity(view.getContext(), (Class<?>) DeveloperActivity.class);
            }
        }), 7);
        add(new DebugBean("获取管控", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                ControlServer.getInstance().startControl(BaseApplication.INSTANCE.getInstance(), SessionData.getSchoolId(), SessionData.getUserId());
            }
        }), 8);
        add(new DebugBean("提示更新", AnonymousClass25.INSTANCE), 9);
        add(new DebugBean("请求用户应用列表", new Function1<View, Unit>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xuehai.launcher.debug.DebugViewModel$initDebug$26$1", f = "DebugViewModel.kt", i = {}, l = {448}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;

                AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(continuation);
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
                        if (ModelFactory.getAppModel().requestUserAppList(0L).collect(new FlowCollector() {
                            @Override
                            public Object emit(Object obj2, Continuation continuation) {
                                return emit((List<? extends AppInfo>) obj2, (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(List<? extends AppInfo> list, Continuation<? super Unit> continuation) {
                                MyLog.i("[Lc]::Debug", "请求用户应用列表: " + JsonUtil.objToJson(list));
                                return Unit.INSTANCE;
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

            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(DebugViewModel.this), null, null, new AnonymousClass1(null), 3, null);
            }
        }), 10);
        add(new DebugBean("请求服务器时间", new Function1<View, Unit>() {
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
                ModelFactory.getSystemModel().requestServerTimestamp().subscribe(new MyObserver(DebugViewModel.this.getCompositeDisposable()));
            }
        }), 10);
        add(new DebugBean("请求班级列表", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                if (ClientConfig.INSTANCE.isTeacherClient()) {
                    ModelFactory.getClassModel().reqTeaClassList(new ZCallback<String>() {
                        @Override
                        public void onCompleted() {
                        }

                        @Override
                        public void onNext(String result) {
                            MyLog.i("[Lc]::Debug", "请求班级列表:" + result);
                        }
                    });
                }
            }
        }), 10);
        add(new DebugBean("生成测试日志", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) throws JSONException {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) throws JSONException {
                Intrinsics.checkNotNullParameter(view, "it");
                MyLog.saveAppErrorLog("测试应用上报日志");
                LogManager.getInstance().uploadCrashLog("测试崩溃");
                LogManager.getInstance().uploadNetworkErrorLog("测试网络错误");
                LogManager logManager = LogManager.getInstance();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("test", "测试apm");
                logManager.uploadAPMLog(jSONObject);
                BuryUtil.saveBury("123123123", "123123");
                DataCollectionUtil.dumpBury();
            }
        }), 11);
        add(new DebugBean("归档所有定时上报日志", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                ClientLogManager.dumpAllTimingLog();
            }
        }), 11);
        add(new DebugBean("上传日志", AnonymousClass31.INSTANCE), 11);
        add(new DebugBean("开始定位", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                LocationHelper.start();
            }
        }), 12);
        add(new DebugBean("停止定位", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                LocationHelper.stop();
            }
        }), 12);
        add(initNightForbids(), 13);
        add(new DebugBean("sessionFailed", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                CPVDProcess.sessionFailed(BaseApplication.INSTANCE.getInstance());
            }
        }), 14);
        add(new DebugBean("强制刷新Token", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                RefreshTokenUtil.INSTANCE.checkTokenRefresh(true);
            }
        }), 15);
        int i = 16;
        add(fontTest(), 16);
        add(deleteFontPath(), 16);
        Set<ApplicationLike> applicationLikeSet = App.INSTANCE.getInstance().getApplicationLikeSet();
        Intrinsics.checkNotNullExpressionValue(applicationLikeSet, "App.getInstance().applicationLikeSet");
        Iterator<T> it = applicationLikeSet.iterator();
        while (it.hasNext()) {
            List<Pair<String, Function1<View, Unit>>> debug = ((ApplicationLike) it.next()).getDebug();
            if (debug != null) {
                i++;
                Iterator<T> it2 = debug.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    add(new DebugBean((String) pair.getFirst(), (Function1) pair.getSecond()), i);
                }
            }
        }
        int i2 = i + 1;
        add(new DebugBean("获取ztysdk用户信息", new Function1<View, Unit>() {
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
                MyLog.i("[Lc]::Debug", "ztyUser : " + JsonUtil.objToJson(ZtyPlatform.getUser(DebugViewModel.this.getApplication())));
            }
        }), i2);
        int i3 = i2 + 1;
        add(new DebugBean("显示管控悬浮窗", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
            }
        }), i3);
        int i4 = i3 + 1;
        add(new DebugBean("隐藏管控悬浮窗", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
            }
        }), i4);
        int i5 = i4 + 1;
        add(new DebugBean("天一WebView登录", new Function1<View, Unit>() {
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
                DebugViewModel.this.getDevelopWuchuang().postValue(1);
            }
        }), i5);
        int i6 = i5 + 1;
        add(new DebugBean("获取设备 IMEI", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                MyLog.i("[Lc]::Debug", "设备IMEI： " + ModelFactory.getMdmModel().getImei());
            }
        }), i6);
        int i7 = i6 + 1;
        add(new DebugBean("平板最小存储空间检测", new Function1<View, Unit>() {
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
                DebugViewModel.this.getDebugMinSpace().postValue(1);
            }
        }), i7);
        int i8 = i7 + 1;
        add(new DebugBean("版本功能介绍", new Function1<View, Unit>() {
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
                DebugViewModel.this.getDebugReleaseNoteReminder().postValue(1);
            }
        }), i8);
        int i9 = i8 + 1;
        add(new DebugBean("历史版本功能介绍列表", new Function1<View, Unit>() {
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
                DebugViewModel.this.getDebugReleaseNoteReminder().postValue(2);
            }
        }), i9);
        int i10 = i9 + 1;
        add(new DebugBean("获取应用存储文件总数", new Function1<View, Unit>() {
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
                DebugViewModel.this.checkAppStorageFileCount();
            }
        }), i10);
        int i11 = i10 + 1;
        add(new DebugBean("自动日志上报", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                EventBus.getDefault().post(EventObject.AutoLogReportingEvent.INSTANCE);
            }
        }), i11);
        int i12 = i11 + 1;
        add(new DebugBean("打开系统相机", new Function1<View, Unit>() {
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
                DebugViewModel.this.getCamera().postValue(0);
            }
        }), i12);
        int i13 = i12 + 1;
        add(new DebugBean("打开悬浮窗授权", new Function1<View, Unit>() {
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
                DebugViewModel.this.getFloatWindowPermission().postValue(0);
            }
        }), i13);
        int i14 = i13 + 1;
        add(new DebugBean("添加悬浮窗", new Function1<View, Unit>() {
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
                DebugViewModel.this.addFloatWindow(activity);
            }
        }), i14);
        add(new DebugBean("移除悬浮窗", new Function1<View, Unit>() {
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
                DebugViewModel.this.removeFloatWindow(activity);
            }
        }), i14 + 1);
        this.debugData.postValue(this.debugList);
    }

    public final DebugBean mockInputMethod() {
        return new DebugBean("禁用三星输入法启用学海", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                LauncherUtil.setSystemDefaultInputMethod();
                PolicyManager.getApplicationPolicyProxy().setDisableApplication(LauncherUtil.INSTANCE.getDefaultInputMethod());
                PolicyManager.getApplicationPolicyProxy().uninstallApplication("com.xh.ime");
                PolicyManager.getApplicationPolicyProxy().installApplication("/sdcard/xhime.apk");
                LauncherUtil.setDefInputMethod("com.xh.ime");
            }
        });
    }

    public final void setImeIndex(int i) {
        this.imeIndex = i;
    }

    public final DebugBean setXhInputMethod() {
        return new DebugBean("循环切换输入法", new Function1<View, Unit>() {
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
                Object systemService = view.getContext().getSystemService("input_method");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                }
                List<InputMethodInfo> inputMethodList = ((InputMethodManager) systemService).getInputMethodList();
                if (inputMethodList == null || !(!inputMethodList.isEmpty())) {
                    return;
                }
                String id = inputMethodList.get(DebugViewModel.this.getImeIndex()).getId();
                MyLog.i("[Lc]::Debug", "result : " + id);
                StringBuilder sb = new StringBuilder();
                sb.append("result : ");
                RestrictionPolicyProxy restrictionPolicyProxy = PolicyManager.getRestrictionPolicyProxy();
                Intrinsics.checkNotNullExpressionValue(id, "mId");
                sb.append(restrictionPolicyProxy.setInputMethod(id));
                MyLog.i("[Lc]::Debug", sb.toString());
                DebugViewModel debugViewModel = DebugViewModel.this;
                debugViewModel.setImeIndex(debugViewModel.getImeIndex() + 1);
                if (DebugViewModel.this.getImeIndex() >= inputMethodList.size()) {
                    DebugViewModel.this.setImeIndex(0);
                }
            }
        });
    }
}
