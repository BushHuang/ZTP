package com.xuehai.launcher.application.storage;

import android.app.IntentService;
import android.content.Intent;
import com.xuehai.launcher.application.bury.ApplicationBury;
import com.xuehai.launcher.application.data.AppRepository;
import com.xuehai.launcher.application.util.AppStorageCache;
import com.xuehai.launcher.application.util.ClearConfigLoader;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppStorage;
import com.xuehai.launcher.common.model.AppUpdateModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.util.AppSignatureInfo;
import com.xuehai.launcher.common.util.KeepRunningManager;
import com.xuehai.launcher.common.util.SignatureValidator;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.app.AppStorageFileDataHelper;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0002J\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u0016\u0010\u0011\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/application/storage/AppStorageService;", "Landroid/app/IntentService;", "()V", "filterDir", "", "usedPathSet", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "loader", "Lio/reactivex/Observable;", "", "Lcom/xuehai/launcher/common/data/entity/AppStorage;", "matchDir", "", "regexPath", "filePath", "onCheckAppSign", "appSignatureInfoList", "", "Lcom/xuehai/launcher/common/util/AppSignatureInfo;", "onHandleIntent", "intent", "Landroid/content/Intent;", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppStorageService extends IntentService {
    private static final String TAG = "AppStorageService";

    public static final Companion INSTANCE = new Companion(null);
    private static final HashSet<String> schoolIdSet = new HashSet<>();
    private static final HashSet<String> userIdSet = new HashSet<>();
    private static final AtomicBoolean isLoading = new AtomicBoolean(false);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0007R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/application/storage/AppStorageService$Companion;", "", "()V", "TAG", "", "isLoading", "Ljava/util/concurrent/atomic/AtomicBoolean;", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "schoolIdSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "userIdSet", "getSchoolIdSet", "", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<String> getSchoolIdSet() {
            return AppStorageService.schoolIdSet;
        }

        public final AtomicBoolean isLoading() {
            return AppStorageService.isLoading;
        }
    }

    public AppStorageService() {
        super("AppStorageService");
    }

    private final void filterDir(HashSet<String> usedPathSet) {
        for (String str : new HashSet(usedPathSet)) {
            HashSet hashSet = new HashSet();
            for (String str2 : usedPathSet) {
                if (!Intrinsics.areEqual(str, str2) && matchDir(str, str2)) {
                    hashSet.add(str2);
                }
            }
            usedPathSet.removeAll(hashSet);
        }
    }

    private static final Unit m446loader$lambda1() {
        schoolIdSet.clear();
        userIdSet.clear();
        return Unit.INSTANCE;
    }

    private static final boolean m447loader$lambda10(AppStorage appStorage) {
        Intrinsics.checkNotNullParameter(appStorage, "it");
        return appStorage.needReScan();
    }

    private static final AppStorage m448loader$lambda12(AppStorageService appStorageService, AppStorage appStorage) throws Throwable {
        Intrinsics.checkNotNullParameter(appStorageService, "this$0");
        Intrinsics.checkNotNullParameter(appStorage, "appStorage");
        System.currentTimeMillis();
        appStorage.resetSpace();
        appStorage.setSearching(true);
        HashSet<String> hashSetLoadEnableClearPath = ClearConfigLoader.loadEnableClearPath(schoolIdSet, appStorage.getPackageName());
        Intrinsics.checkNotNullExpressionValue(hashSetLoadEnableClearPath, "usedPathSet");
        appStorageService.filterDir(hashSetLoadEnableClearPath);
        for (String str : hashSetLoadEnableClearPath) {
            Intrinsics.checkNotNullExpressionValue(str, "filePath");
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) "*", false, 2, (Object) null)) {
                appStorage.setUsedSpace(appStorage.getUsedSpace() + LauncherUtil.getWildcardFileLength(str));
            } else {
                appStorage.setUsedSpace(appStorage.getUsedSpace() + LauncherUtil.INSTANCE.getFileLength(str));
            }
        }
        appStorage.setEnableCleanSpace(appStorage.getUsedSpace());
        appStorage.setSearching(false);
        AppStorageCache.INSTANCE.saveAppStorage(appStorage);
        return appStorage;
    }

    private static final Boolean m449loader$lambda3(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        String[] list = new File(FilePath.BASE_PATH).list();
        if (list != null) {
            for (String str : list) {
                try {
                    if (Integer.parseInt(str) >= 0) {
                        schoolIdSet.add(str);
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        schoolIdSet.add("0");
        return Boolean.valueOf(schoolIdSet.add(String.valueOf(SessionData.getSchoolId())));
    }

    private static final List m450loader$lambda4(Boolean bool) {
        Intrinsics.checkNotNullParameter(bool, "it");
        return new AppRepository().getAppList();
    }

    private static final ArrayList m451loader$lambda8(AppStorageService appStorageService, List list) {
        Intrinsics.checkNotNullParameter(appStorageService, "this$0");
        Intrinsics.checkNotNullParameter(list, "appList");
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        boolean zCheckPermission = Permission.checkPermission(131072L);
        MyLog.i("AppStorageService", "是否进行APP的签名校验 isAppSignatureCheck-->" + zCheckPermission);
        ArrayList<AppInfo> arrayList3 = new ArrayList();
        for (Object obj : list) {
            AppInfo appInfo = (AppInfo) obj;
            if ((Intrinsics.areEqual("com.xh.zhitongyunstu", appInfo.getPackageName()) || Intrinsics.areEqual("com.xh.zhitongyuntch", appInfo.getPackageName()) || Intrinsics.areEqual("com.xuehai.xuehailauncher", appInfo.getPackageName()) || Intrinsics.areEqual("com.xuehai.xuehailauncher_tea", appInfo.getPackageName()) || Intrinsics.areEqual("com.xuehai.launcher", appInfo.getPackageName()) || Intrinsics.areEqual("com.xuehai.response_launcher_teacher", appInfo.getPackageName()) || !ApplicationManager.checkAppInstalledByCache(appInfo.getPackageName())) ? false : true) {
                arrayList3.add(obj);
            }
        }
        for (AppInfo appInfo2 : arrayList3) {
            if (appInfo2.getProgramType() == 0 && zCheckPermission) {
                String packageName = appInfo2.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "it.packageName");
                SignatureValidator.getAppSHA1Signature(packageName, new Function1<AppSignatureInfo, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(AppSignatureInfo appSignatureInfo) {
                        invoke2(appSignatureInfo);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(AppSignatureInfo appSignatureInfo) {
                        Intrinsics.checkNotNullParameter(appSignatureInfo, "sha1Info");
                        arrayList2.add(appSignatureInfo);
                    }
                });
            }
            AppStorageCache appStorageCache = AppStorageCache.INSTANCE;
            String packageName2 = appInfo2.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName2, "it.packageName");
            AppStorage appStorage = appStorageCache.getAppStorage(packageName2);
            appStorage.setAppName(appInfo2.getShowAppName());
            arrayList.add(appStorage);
        }
        if (zCheckPermission) {
            appStorageService.onCheckAppSign(arrayList2);
        }
        return arrayList;
    }

    private static final ObservableSource m452loader$lambda9(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "it");
        return Observable.fromIterable(arrayList);
    }

    private final boolean matchDir(String regexPath, String filePath) {
        String str;
        if (StringsKt.contains$default((CharSequence) regexPath, (CharSequence) "*", false, 2, (Object) null)) {
            str = '^' + regexPath;
        } else {
            str = '^' + regexPath + '*';
        }
        return Pattern.compile(StringsKt.replace$default(StringsKt.replace$default(str, ".", "\\.", false, 4, (Object) null), "*", ".*", false, 4, (Object) null)).matcher(filePath).find();
    }

    private final void onCheckAppSign(List<AppSignatureInfo> appSignatureInfoList) {
        if (appSignatureInfoList.isEmpty()) {
            return;
        }
        MyLog.i("AppStorageService", "签名校验 进行APP的签名校验");
        ModelFactory.getAppModel().reqCheckAppSignAndUninstallAppList(appSignatureInfoList).subscribe(new MyObserver<List<? extends String>>() {
            @Override
            public void onNext(final List<String> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                MyLog.i("AppStorageService", "签名校验 根据包名安装APP，" + result);
                if (!result.isEmpty()) {
                    AppUpdateModel.DefaultImpls.updateSomeApps$default(ModelFactory.getAppUpdateModel(), new Function0<List<? extends AppInfo>>() {
                        {
                            super(0);
                        }

                        @Override
                        public final List<? extends AppInfo> invoke() {
                            MyLog.i("AppStorageService", "签名校验 查询需要安装的APP");
                            return ModelFactory.getAppModel().getNeedUpdateList(result);
                        }
                    }, null, null, null, 14, null);
                }
            }
        });
    }

    private static final void m453onHandleIntent$lambda0() throws JSONException {
        isLoading.set(false);
        EventBus.getDefault().post(new StorageEvent());
        ApplicationBury.saveStorageUsage$default(false, 1, null);
    }

    public final Observable<List<AppStorage>> loader() {
        Observable<List<AppStorage>> observable = Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AppStorageService.m446loader$lambda1();
            }
        }).subscribeOn(Schedulers.computation()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppStorageService.m449loader$lambda3((Unit) obj);
            }
        }).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppStorageService.m450loader$lambda4((Boolean) obj);
            }
        }).observeOn(Schedulers.newThread()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppStorageService.m451loader$lambda8(this.f$0, (List) obj);
            }
        }).flatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppStorageService.m452loader$lambda9((ArrayList) obj);
            }
        }).filter(new Predicate() {
            @Override
            public final boolean test(Object obj) {
                return AppStorageService.m447loader$lambda10((AppStorage) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppStorageService.m448loader$lambda12(this.f$0, (AppStorage) obj);
            }
        }).toList().observeOn(ThreadPlugins.ioScheduler()).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "fromCallable {\n         …          .toObservable()");
        return observable;
    }

    @Override
    protected void onHandleIntent(Intent intent) {
        if (isLoading.compareAndSet(false, true)) {
            KeepRunningManager.INSTANCE.setLauncherKeepRunningTime();
            loader().doFinally(new Action() {
                @Override
                public final void run() throws JSONException {
                    AppStorageService.m453onHandleIntent$lambda0();
                }
            }).subscribe(new MyObserver<List<? extends AppStorage>>() {
                @Override
                public void onNext(List<? extends AppStorage> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    super.onNext((AnonymousClass2) result);
                    AppStorageFileDataHelper.calculateAppFileCountByTimeConfig(result, AppStorageService.schoolIdSet);
                }
            });
        }
    }
}
