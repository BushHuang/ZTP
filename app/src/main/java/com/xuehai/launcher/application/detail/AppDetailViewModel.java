package com.xuehai.launcher.application.detail;

import android.app.Application;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.application.data.AppRepository;
import com.xuehai.launcher.application.detail.AppDetailViewModel;
import com.xuehai.launcher.application.storage.AppStorageService;
import com.xuehai.launcher.application.storage.StorageEvent;
import com.xuehai.launcher.application.util.AppStorageCache;
import com.xuehai.launcher.application.util.ClearConfigLoader;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppStorage;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.FormatUtil;
import com.xuehai.launcher.data.util.app.AppStorageFileDataHelper;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0006J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/application/detail/AppDetailViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "TAG", "", "appShortcutData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "getAppShortcutData", "()Landroidx/lifecycle/MutableLiveData;", "clearProgressMsg", "getClearProgressMsg", "enableClearSpace", "getEnableClearSpace", "hasClearData", "", "isClearing", "usedSpace", "getUsedSpace", "clearData", "", "enableClear", "loadDetail", "packageName", "updateSpaceDesc", "appStorage", "Lcom/xuehai/launcher/common/data/entity/AppStorage;", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppDetailViewModel extends AbsAndroidViewModel {
    private final String TAG;
    private final MutableLiveData<AppShortcut> appShortcutData;
    private final MutableLiveData<String> clearProgressMsg;
    private final MutableLiveData<String> enableClearSpace;
    private boolean hasClearData;
    private final MutableLiveData<Boolean> isClearing;
    private final MutableLiveData<String> usedSpace;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<View, Unit> {
        AnonymousClass1() {
            super(1);
        }

        private static final HashSet m419invoke$lambda3$lambda0(String str) {
            Intrinsics.checkNotNullParameter(str, "$packageName");
            return ClearConfigLoader.loadEnableClearPath(AppStorageService.INSTANCE.getSchoolIdSet(), str);
        }

        private static final Unit m420invoke$lambda3$lambda1(final String str, final AppDetailViewModel appDetailViewModel, final HashSet hashSet) {
            Intrinsics.checkNotNullParameter(str, "$packageName");
            Intrinsics.checkNotNullParameter(appDetailViewModel, "this$0");
            Intrinsics.checkNotNullParameter(hashSet, "fileSet");
            AppStorageFileDataHelper.INSTANCE.clearAppData(str, new Function0<List<String>>() {
                {
                    super(0);
                }

                @Override
                public final List<String> invoke() {
                    HashSet<String> hashSet2 = hashSet;
                    Intrinsics.checkNotNullExpressionValue(hashSet2, "fileSet");
                    return CollectionsKt.toMutableList((Collection) hashSet2);
                }
            }, new Function1<String, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(String str2) {
                    invoke2(str2);
                    return Unit.INSTANCE;
                }

                public final void invoke2(String str2) {
                    Intrinsics.checkNotNullParameter(str2, "it");
                    LiveDataExtKt.set(appDetailViewModel.getClearProgressMsg(), str2);
                }
            }, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() throws Throwable {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() throws Throwable {
                    ApplicationManager.clearAppData(str, hashSet);
                    AppStorage appStorage = AppStorageCache.INSTANCE.getAppStorage(str);
                    AppDetailViewModel appDetailViewModel2 = appDetailViewModel;
                    appStorage.clearSpace();
                    AppStorageCache.INSTANCE.saveAppStorage(appStorage);
                    appDetailViewModel2.updateSpaceDesc(appStorage);
                }
            });
            return Unit.INSTANCE;
        }

        private static final void m421invoke$lambda3$lambda2(AppDetailViewModel appDetailViewModel) {
            Intrinsics.checkNotNullParameter(appDetailViewModel, "this$0");
            appDetailViewModel.hasClearData = false;
            LiveDataExtKt.set(appDetailViewModel.isClearing(), false);
        }

        @Override
        public Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        public final void invoke2(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            LiveDataExtKt.set(AppDetailViewModel.this.isClearing(), true);
            AppShortcut appShortcut = (AppShortcut) LiveDataExtKt.get(AppDetailViewModel.this.getAppShortcutData());
            if (appShortcut != null) {
                final AppDetailViewModel appDetailViewModel = AppDetailViewModel.this;
                final String packageName = appShortcut.getPackageName();
                Observable observableDoFinally = Observable.fromCallable(new Callable() {
                    @Override
                    public final Object call() {
                        return AppDetailViewModel.AnonymousClass1.m419invoke$lambda3$lambda0(packageName);
                    }
                }).subscribeOn(ThreadPlugins.ioScheduler()).map(new Function() {
                    @Override
                    public final Object apply(Object obj) {
                        return AppDetailViewModel.AnonymousClass1.m420invoke$lambda3$lambda1(packageName, appDetailViewModel, (HashSet) obj);
                    }
                }).doFinally(new Action() {
                    @Override
                    public final void run() {
                        AppDetailViewModel.AnonymousClass1.m421invoke$lambda3$lambda2(appDetailViewModel);
                    }
                });
                final CompositeDisposable compositeDisposable = appDetailViewModel.getCompositeDisposable();
                observableDoFinally.subscribe(new MyObserver<Unit>(compositeDisposable) {
                    @Override
                    public void onComplete() {
                        super.onComplete();
                        MyLog.i(appDetailViewModel.TAG, "清除「" + packageName + "」应用数据完成");
                        EventBus.getDefault().post(new StorageEvent());
                    }
                });
            }
        }
    }

    public AppDetailViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.TAG = "AppDetailViewModel";
        this.isClearing = new MutableLiveData<>();
        this.usedSpace = new MutableLiveData<>();
        this.enableClearSpace = new MutableLiveData<>();
        this.appShortcutData = new MutableLiveData<>();
        this.clearProgressMsg = new MutableLiveData<>();
    }

    private static final AppShortcut m415loadDetail$lambda0(String str) {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        return ApplicationManager.getAppShortcut(str);
    }

    private static final Unit m416loadDetail$lambda2(String str, AppDetailViewModel appDetailViewModel, AppShortcut appShortcut) {
        AppInfo appInfo;
        Intrinsics.checkNotNullParameter(str, "$packageName");
        Intrinsics.checkNotNullParameter(appDetailViewModel, "this$0");
        Intrinsics.checkNotNullParameter(appShortcut, "it");
        String appName = appShortcut.getAppName();
        if ((appName == null || appName.length() == 0) && (appInfo = new AppRepository().getAppInfo(str)) != null) {
            String appName2 = appShortcut.getAppName();
            if (appName2 == null || appName2.length() == 0) {
                appShortcut.setAppName(appInfo.getShowAppName());
            }
            String versionName = appShortcut.getVersionName();
            if (versionName == null || versionName.length() == 0) {
                appShortcut.setVersionName(appInfo.getVersionName());
                appShortcut.setVersionCode(appInfo.getVersionCode());
            }
        }
        appDetailViewModel.appShortcutData.postValue(appShortcut);
        return Unit.INSTANCE;
    }

    private static final Unit m417loadDetail$lambda3(String str, AppDetailViewModel appDetailViewModel, Unit unit) {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        Intrinsics.checkNotNullParameter(appDetailViewModel, "this$0");
        Intrinsics.checkNotNullParameter(unit, "it");
        AppStorage appStorage = AppStorageCache.INSTANCE.getAppStorage(str);
        appDetailViewModel.updateSpaceDesc(appStorage);
        appDetailViewModel.hasClearData = appStorage.hasClearData();
        return Unit.INSTANCE;
    }

    private static final void m418loadDetail$lambda4(AppDetailViewModel appDetailViewModel) {
        Intrinsics.checkNotNullParameter(appDetailViewModel, "this$0");
        LiveDataExtKt.set(appDetailViewModel.getDataLoading(), false);
    }

    private final void updateSpaceDesc(AppStorage appStorage) {
        LiveDataExtKt.set(this.usedSpace, FormatUtil.toByteUnit$default(appStorage.getUsedSpace(), 0, 2, null));
        LiveDataExtKt.set(this.enableClearSpace, FormatUtil.toByteUnit$default(appStorage.getEnableCleanSpace(), 0, 2, null));
    }

    public final void clearData() {
        if (Intrinsics.areEqual(LiveDataExtKt.get(this.isClearing), (Object) true)) {
            return;
        }
        LiveDataExtKt.set(getTipDialog(), DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), getString(R.string.app_clear_app_data), 0, 2, null), "取消", null, 2, null).positive("清理", new AnonymousClass1()));
    }

    public final boolean enableClear() {
        return (Intrinsics.areEqual(LiveDataExtKt.get(this.isClearing), (Object) true) || isLoading() || !this.hasClearData) ? false : true;
    }

    public final MutableLiveData<AppShortcut> getAppShortcutData() {
        return this.appShortcutData;
    }

    public final MutableLiveData<String> getClearProgressMsg() {
        return this.clearProgressMsg;
    }

    public final MutableLiveData<String> getEnableClearSpace() {
        return this.enableClearSpace;
    }

    public final MutableLiveData<String> getUsedSpace() {
        return this.usedSpace;
    }

    public final MutableLiveData<Boolean> isClearing() {
        return this.isClearing;
    }

    public final void loadDetail(final String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        MyLog.i("[Lc]::Debug", "-------- 开始加载应用信息:");
        LiveDataExtKt.set(getDataLoading(), true);
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AppDetailViewModel.m415loadDetail$lambda0(packageName);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppDetailViewModel.m416loadDetail$lambda2(packageName, this, (AppShortcut) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppDetailViewModel.m417loadDetail$lambda3(packageName, this, (Unit) obj);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                AppDetailViewModel.m418loadDetail$lambda4(this.f$0);
            }
        }).subscribe(new MyObserver(getCompositeDisposable()));
    }
}
