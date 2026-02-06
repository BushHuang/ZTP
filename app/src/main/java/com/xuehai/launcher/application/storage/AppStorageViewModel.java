package com.xuehai.launcher.application.storage;

import android.app.Application;
import android.graphics.Color;
import android.os.Environment;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.application.data.AppRepository;
import com.xuehai.launcher.application.storage.AppStorageViewModel;
import com.xuehai.launcher.application.util.AppStorageCache;
import com.xuehai.launcher.application.util.ClearConfigLoader;
import com.xuehai.launcher.application.util.StorageLoader;
import com.xuehai.launcher.application.util.StorageStats;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppStorage;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.CheckDataUtil;
import com.xuehai.launcher.data.util.FormatUtil;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.ZOptional;
import com.xuehai.launcher.data.util.app.AppStorageFileDataHelper;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.data.util.plugins.rx.MySingleObserver;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020(J\u0006\u0010*\u001a\u00020(J\u0006\u0010+\u001a\u00020\u0010J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060.H\u0002J.\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u000600j\b\u0012\u0004\u0012\u00020\u0006`12\u0006\u00102\u001a\u00020\u00062\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060.H\u0002J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0002J\u0018\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u000600j\b\u0012\u0004\u0012\u00020\u0006`1H\u0002J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0002J\u0018\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0006H\u0002J\u0006\u0010;\u001a\u00020(R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\fR\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00060#j\b\u0012\u0004\u0012\u00020\u0006`$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\f¨\u0006<"}, d2 = {"Lcom/xuehai/launcher/application/storage/AppStorageViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "TAG", "", "appStorageListData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/common/data/entity/AppStorage;", "getAppStorageListData", "()Landroidx/lifecycle/MutableLiveData;", "clearProgressMsg", "getClearProgressMsg", "hasClearData", "", "isClearing", "needScan", "getNeedScan", "progressColor", "", "getProgressColor", "screenShotsSize", "getScreenShotsSize", "showNoMoreClearDataError", "Ljava/lang/Void;", "getShowNoMoreClearDataError", "spaceUsedMessage", "getSpaceUsedMessage", "spaceUsedPercent", "getSpaceUsedPercent", "storageStats", "Lcom/xuehai/launcher/application/util/StorageStats;", "uninstallAppFilePaths", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "unloadedAppsSize", "getUnloadedAppsSize", "clearAllData", "", "clearUninstallAppFile", "computerOtherFileSize", "enableClear", "getClearDirNotInstall", "installAppNames", "", "getNeedClearDir", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "parentPath", "appList", "getScreenshotsDir", "getStoragePath", "getUninstallAppFiles", "getXHAppDataDir", "schoolId", "", "fileDirName", "loadStorageDetail", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppStorageViewModel extends AbsAndroidViewModel {
    private final String TAG;
    private final MutableLiveData<List<AppStorage>> appStorageListData;
    private final MutableLiveData<String> clearProgressMsg;
    private boolean hasClearData;
    private final MutableLiveData<Boolean> isClearing;
    private final MutableLiveData<Boolean> needScan;
    private final MutableLiveData<Integer> progressColor;
    private final MutableLiveData<String> screenShotsSize;
    private final MutableLiveData<Void> showNoMoreClearDataError;
    private final MutableLiveData<String> spaceUsedMessage;
    private final MutableLiveData<Integer> spaceUsedPercent;
    private StorageStats storageStats;
    private HashSet<String> uninstallAppFilePaths;
    private final MutableLiveData<String> unloadedAppsSize;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<View, Unit> {
        AnonymousClass1() {
            super(1);
        }

        private static final ZOptional m466invoke$lambda0(AppStorageViewModel appStorageViewModel) {
            Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
            return ZOptional.ofNullable(LiveDataExtKt.get(appStorageViewModel.getAppStorageListData()));
        }

        private static final boolean m467invoke$lambda1(ZOptional zOptional) {
            Intrinsics.checkNotNullParameter(zOptional, "it");
            return zOptional.isPresent();
        }

        private static final ObservableSource m468invoke$lambda2(ZOptional zOptional) {
            Intrinsics.checkNotNullParameter(zOptional, "it");
            return Observable.fromIterable((Iterable) zOptional.get());
        }

        private static final AppStorage m469invoke$lambda3(final AppStorageViewModel appStorageViewModel, final AppStorage appStorage) {
            Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
            Intrinsics.checkNotNullParameter(appStorage, "appStorage");
            final String packageName = appStorage.getPackageName();
            AppStorageFileDataHelper appStorageFileDataHelper = AppStorageFileDataHelper.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            appStorageFileDataHelper.clearAppAllData(packageName, new Function1<String, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                public final void invoke2(String str) {
                    Intrinsics.checkNotNullParameter(str, "it");
                    LiveDataExtKt.set(appStorageViewModel.getClearProgressMsg(), "正在清理" + appStorage.getAppName() + ' ' + str + "，请稍后···");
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
                    ApplicationManager.clearAllData(packageName);
                    AppStorageCache appStorageCache = AppStorageCache.INSTANCE;
                    AppStorage appStorage2 = appStorage;
                    appStorage2.clearSpace();
                    Intrinsics.checkNotNullExpressionValue(appStorage2, "appStorage.apply {\n     …                        }");
                    appStorageCache.saveAppStorage(appStorage2);
                }
            });
            return appStorage;
        }

        private static final Unit m470invoke$lambda4(AppStorageViewModel appStorageViewModel, List list) {
            Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
            Intrinsics.checkNotNullParameter(list, "it");
            LiveDataExtKt.set(appStorageViewModel.getAppStorageListData(), list);
            return Unit.INSTANCE;
        }

        private static final void m471invoke$lambda5(AppStorageViewModel appStorageViewModel) {
            Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
            appStorageViewModel.hasClearData = false;
            LiveDataExtKt.set(appStorageViewModel.isClearing(), false);
        }

        @Override
        public Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        public final void invoke2(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            LiveDataExtKt.set(AppStorageViewModel.this.isClearing(), true);
            final AppStorageViewModel appStorageViewModel = AppStorageViewModel.this;
            Observable observableFlatMap = Observable.fromCallable(new Callable() {
                @Override
                public final Object call() {
                    return AppStorageViewModel.AnonymousClass1.m466invoke$lambda0(appStorageViewModel);
                }
            }).subscribeOn(Schedulers.newThread()).filter(new Predicate() {
                @Override
                public final boolean test(Object obj) {
                    return AppStorageViewModel.AnonymousClass1.m467invoke$lambda1((ZOptional) obj);
                }
            }).flatMap(new Function() {
                @Override
                public final Object apply(Object obj) {
                    return AppStorageViewModel.AnonymousClass1.m468invoke$lambda2((ZOptional) obj);
                }
            });
            final AppStorageViewModel appStorageViewModel2 = AppStorageViewModel.this;
            Single list = observableFlatMap.map(new Function() {
                @Override
                public final Object apply(Object obj) {
                    return AppStorageViewModel.AnonymousClass1.m469invoke$lambda3(appStorageViewModel2, (AppStorage) obj);
                }
            }).toList();
            final AppStorageViewModel appStorageViewModel3 = AppStorageViewModel.this;
            Observable observable = list.map(new Function() {
                @Override
                public final Object apply(Object obj) {
                    return AppStorageViewModel.AnonymousClass1.m470invoke$lambda4(appStorageViewModel3, (List) obj);
                }
            }).toObservable();
            final AppStorageViewModel appStorageViewModel4 = AppStorageViewModel.this;
            Observable observableDoFinally = observable.doFinally(new Action() {
                @Override
                public final void run() {
                    AppStorageViewModel.AnonymousClass1.m471invoke$lambda5(appStorageViewModel4);
                }
            });
            CompositeDisposable compositeDisposable = AppStorageViewModel.this.getCompositeDisposable();
            final AppStorageViewModel appStorageViewModel5 = AppStorageViewModel.this;
            observableDoFinally.subscribe(new MyObserver<Unit>(compositeDisposable) {
                @Override
                public void onComplete() {
                    super.onComplete();
                    MyLog.i(appStorageViewModel5.TAG, "清除所有应用数据完成");
                    appStorageViewModel5.loadStorageDetail();
                }

                @Override
                public void onNext(Unit t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                }
            });
        }
    }

    public AppStorageViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.TAG = "AppStorageViewModel";
        this.isClearing = new MutableLiveData<>();
        this.clearProgressMsg = new MutableLiveData<>();
        this.progressColor = new MutableLiveData<>();
        this.storageStats = new StorageStats();
        this.spaceUsedMessage = new MutableLiveData<>();
        this.spaceUsedPercent = new MutableLiveData<>();
        this.appStorageListData = new MutableLiveData<>();
        this.needScan = new MutableLiveData<>();
        this.showNoMoreClearDataError = new MutableLiveData<>();
        this.unloadedAppsSize = new MutableLiveData<>();
        this.screenShotsSize = new MutableLiveData<>();
        this.uninstallAppFilePaths = new HashSet<>();
    }

    private static final Unit m454clearUninstallAppFile$lambda20(AppStorageViewModel appStorageViewModel) {
        Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
        Iterator it = new HashSet(appStorageViewModel.uninstallAppFilePaths).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Intrinsics.checkNotNullExpressionValue(str, "filePath");
            FileUtil.deleteFileByCmd(str);
        }
        Iterator<T> it2 = appStorageViewModel.getScreenshotsDir().iterator();
        while (it2.hasNext()) {
            FileUtil.deleteFile((String) it2.next());
        }
        return Unit.INSTANCE;
    }

    private static final void m455clearUninstallAppFile$lambda21(AppStorageViewModel appStorageViewModel) {
        Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
        LiveDataExtKt.set(appStorageViewModel.isClearing, false);
        appStorageViewModel.computerOtherFileSize();
    }

    private static final void m456computerOtherFileSize$lambda13(AppStorageViewModel appStorageViewModel) {
        Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
        List<String> uninstallAppFiles = appStorageViewModel.getUninstallAppFiles();
        appStorageViewModel.uninstallAppFilePaths.clear();
        appStorageViewModel.uninstallAppFilePaths.addAll(uninstallAppFiles);
        MyLog.d(appStorageViewModel.TAG, "可清理文件目录：" + appStorageViewModel.uninstallAppFilePaths);
        Iterator<T> it = uninstallAppFiles.iterator();
        long fileLength = 0;
        long fileLength2 = 0L;
        while (it.hasNext()) {
            fileLength2 += LauncherUtil.INSTANCE.getFileLength((String) it.next());
        }
        LiveDataExtKt.set(appStorageViewModel.unloadedAppsSize, FormatUtil.toByteUnit(fileLength2, 2));
        Iterator<T> it2 = appStorageViewModel.getScreenshotsDir().iterator();
        while (it2.hasNext()) {
            fileLength += LauncherUtil.INSTANCE.getFileLength((String) it2.next());
        }
        LiveDataExtKt.set(appStorageViewModel.screenShotsSize, FormatUtil.toByteUnit(fileLength, 2));
    }

    private final List<String> getClearDirNotInstall(Set<String> installAppNames) {
        ArrayList arrayList = new ArrayList();
        File file = new File(FilePath.KEEP_DIR + "/clear");
        if (!file.exists() || !file.isDirectory()) {
            return arrayList;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return arrayList;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "name");
            String strSubstring = name.substring(0, name.length() - 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            if (!installAppNames.contains(strSubstring)) {
                arrayList.addAll(ClearConfigLoader.load(new FileInputStream(file2), strSubstring, SessionData.getSchoolId(), SessionData.getUserId()));
            }
        }
        return arrayList;
    }

    private final ArrayList<String> getNeedClearDir(String parentPath, Set<String> appList) {
        File[] fileArrListFiles;
        ArrayList<String> arrayList = new ArrayList<>();
        File file = new File(parentPath);
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!appList.contains(file2.getName())) {
                    arrayList.add(file2.getAbsolutePath());
                }
            }
        }
        return arrayList;
    }

    private final List<String> getScreenshotsDir() {
        return CollectionsKt.arrayListOf(Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM/Screenshots", Environment.getExternalStorageDirectory().getAbsolutePath() + "/Pictures/Screenshots");
    }

    private final ArrayList<String> getStoragePath() {
        long schoolId = SessionData.getSchoolId();
        return CollectionsKt.arrayListOf(getXHAppDataDir(schoolId, "databases"), getXHAppDataDir(schoolId, "databases_sqlcrypt"), getXHAppDataDir(schoolId, "filebases"), getXHAppDataDir(0L, "databases"), getXHAppDataDir(0L, "databases_sqlcrypt"), getXHAppDataDir(0L, "filebases"));
    }

    private final List<String> getUninstallAppFiles() {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        hashSet.add("com.xh.zhitongyunstu");
        hashSet.add("com.xh.zhitongyuntch");
        hashSet.add("com.xuehai.xuehailauncher");
        hashSet.add("com.xuehai.xuehailauncher_tea");
        hashSet.add("com.xuehai.launcher");
        hashSet.add("com.xuehai.response_launcher_teacher");
        Set<String> setKeySet = ApplicationManager.getInstalledApps().keySet();
        List<AppInfo> appList = new AppRepository().getAppList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : appList) {
            AppInfo appInfo = (AppInfo) obj;
            boolean z = false;
            if (appInfo.getType() != 1) {
                String packageName = appInfo.getPackageName();
                if (packageName != null) {
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    boolean z2 = packageName.length() > 0;
                    if (z2) {
                        z = true;
                    }
                }
            }
            if (z) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((AppInfo) it.next()).getPackageName());
        }
        hashSet.addAll(setKeySet);
        hashSet.addAll(arrayList4);
        Iterator<T> it2 = getStoragePath().iterator();
        while (it2.hasNext()) {
            arrayList.addAll(getNeedClearDir((String) it2.next(), hashSet));
        }
        arrayList.addAll(getClearDirNotInstall(hashSet));
        return arrayList;
    }

    private final String getXHAppDataDir(long schoolId, String fileDirName) {
        String str = ZStringUtil.format("%s/%s/%s", FilePath.BASE_PATH, Long.valueOf(schoolId), fileDirName);
        Intrinsics.checkNotNullExpressionValue(str, "format(\"%s/%s/%s\", FileP…H, schoolId, fileDirName)");
        return str;
    }

    private static final Unit m460loadStorageDetail$lambda1(AppStorageViewModel appStorageViewModel, StorageStats storageStats) {
        Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
        Intrinsics.checkNotNullParameter(storageStats, "it");
        appStorageViewModel.storageStats = storageStats;
        long usedSpace = storageStats.getUsedSpace();
        long totalSpace = appStorageViewModel.storageStats.getTotalSpace();
        String byteUnit$default = FormatUtil.toByteUnit$default(usedSpace, 0, 2, null);
        String byteUnit = FormatUtil.toByteUnit(totalSpace, 0);
        LiveDataExtKt.set(appStorageViewModel.spaceUsedMessage, "已使用" + byteUnit$default + "（共" + byteUnit + (char) 65289);
        int i = (int) ((((float) usedSpace) * 100.0f) / ((float) totalSpace));
        if (i < 50) {
            LiveDataExtKt.set(appStorageViewModel.progressColor, Integer.valueOf(Color.parseColor("#186498")));
        } else if (i < 80) {
            LiveDataExtKt.set(appStorageViewModel.progressColor, Integer.valueOf(Color.parseColor("#FFBA28")));
        } else {
            LiveDataExtKt.set(appStorageViewModel.progressColor, Integer.valueOf(Color.parseColor("#FF5E5E")));
        }
        LiveDataExtKt.set(appStorageViewModel.spaceUsedPercent, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    private static final void m461loadStorageDetail$lambda10(AppStorageViewModel appStorageViewModel) {
        Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
        LiveDataExtKt.set(appStorageViewModel.getDataLoading(), false);
    }

    private static final List m462loadStorageDetail$lambda2(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        return AppStorageCache.INSTANCE.getAllAppStorage();
    }

    private static final List m463loadStorageDetail$lambda5(AppStorageViewModel appStorageViewModel, List list) {
        Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
        Intrinsics.checkNotNullParameter(list, "it");
        if (!list.isEmpty()) {
            LiveDataExtKt.set(appStorageViewModel.needScan, false);
            return list;
        }
        MyLog.i(appStorageViewModel.TAG, "此设备未执行过一次完整的数据扫描!!");
        LiveDataExtKt.set(appStorageViewModel.needScan, true);
        ArrayList arrayList = new ArrayList();
        for (AppInfo appInfo : new AppRepository().getAppList()) {
            AppStorage appStorage = new AppStorage();
            appStorage.setPackageName(appInfo.getPackageName());
            appStorage.setAppName(appInfo.getShowAppName());
            appStorage.setSearching(true);
            arrayList.add(appStorage);
        }
        return arrayList;
    }

    private static final Unit m464loadStorageDetail$lambda8(AppStorageViewModel appStorageViewModel, List list) {
        Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
        Intrinsics.checkNotNullParameter(list, "appList");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AppStorage appStorage = (AppStorage) it.next();
            if (ApplicationUtil.isAppInstalled(appStorage.getPackageName())) {
                if (appStorage.getEnableCleanSpace() > 0) {
                    appStorageViewModel.hasClearData = true;
                }
                arrayList.add(appStorage);
            }
        }
        LiveDataExtKt.set(appStorageViewModel.appStorageListData, CollectionsKt.sortedWith(new ArrayList(arrayList), new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((AppStorage) t2).getUsedSpace()), Long.valueOf(((AppStorage) t).getUsedSpace()));
            }
        }));
        return Unit.INSTANCE;
    }

    private static final Unit m465loadStorageDetail$lambda9(AppStorageViewModel appStorageViewModel, Unit unit) {
        Intrinsics.checkNotNullParameter(appStorageViewModel, "this$0");
        Intrinsics.checkNotNullParameter(unit, "it");
        if (Intrinsics.areEqual(LiveDataExtKt.get(appStorageViewModel.needScan), (Object) false) && !appStorageViewModel.hasClearData && CheckDataUtil.checkSdcardIsFull()) {
            LiveDataExtKt.action(appStorageViewModel.showNoMoreClearDataError);
        }
        return Unit.INSTANCE;
    }

    public final void clearAllData() {
        if (Intrinsics.areEqual(LiveDataExtKt.get(this.isClearing), (Object) true)) {
            return;
        }
        LiveDataExtKt.set(getTipDialog(), DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), getString(R.string.app_clear_all_app_data), 0, 2, null), "取消", null, 2, null).positive("清理", new AnonymousClass1()));
    }

    public final void clearUninstallAppFile() {
        if (Intrinsics.areEqual(LiveDataExtKt.get(this.isClearing), (Object) true)) {
            return;
        }
        LiveDataExtKt.set(this.isClearing, true);
        Single.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AppStorageViewModel.m454clearUninstallAppFile$lambda20(this.f$0);
            }
        }).subscribeOn(Schedulers.newThread()).doFinally(new Action() {
            @Override
            public final void run() {
                AppStorageViewModel.m455clearUninstallAppFile$lambda21(this.f$0);
            }
        }).subscribe(new MySingleObserver<Unit>(getCompositeDisposable()) {
            @Override
            public void onSuccess(Unit result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onSuccess((AnonymousClass3) result);
                MyLog.i(AppStorageViewModel.this.TAG, " 清理已卸载应用残留文件完成");
                AppStorageViewModel.this.loadStorageDetail();
            }
        });
    }

    public final void computerOtherFileSize() {
        ThreadPlugins.runInMultiThread(new Runnable() {
            @Override
            public final void run() {
                AppStorageViewModel.m456computerOtherFileSize$lambda13(this.f$0);
            }
        });
    }

    public final boolean enableClear() {
        return (Intrinsics.areEqual(LiveDataExtKt.get(this.isClearing), (Object) true) || isLoading() || !this.hasClearData) ? false : true;
    }

    public final MutableLiveData<List<AppStorage>> getAppStorageListData() {
        return this.appStorageListData;
    }

    public final MutableLiveData<String> getClearProgressMsg() {
        return this.clearProgressMsg;
    }

    public final MutableLiveData<Boolean> getNeedScan() {
        return this.needScan;
    }

    public final MutableLiveData<Integer> getProgressColor() {
        return this.progressColor;
    }

    public final MutableLiveData<String> getScreenShotsSize() {
        return this.screenShotsSize;
    }

    public final MutableLiveData<Void> getShowNoMoreClearDataError() {
        return this.showNoMoreClearDataError;
    }

    public final MutableLiveData<String> getSpaceUsedMessage() {
        return this.spaceUsedMessage;
    }

    public final MutableLiveData<Integer> getSpaceUsedPercent() {
        return this.spaceUsedPercent;
    }

    public final MutableLiveData<String> getUnloadedAppsSize() {
        return this.unloadedAppsSize;
    }

    public final MutableLiveData<Boolean> isClearing() {
        return this.isClearing;
    }

    public final void loadStorageDetail() {
        MyLog.i(this.TAG, "加载存储情况");
        LiveDataExtKt.set(getDataLoading(), true);
        this.hasClearData = false;
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return StorageLoader.loadStorageStats();
            }
        }).subscribeOn(Schedulers.computation()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppStorageViewModel.m460loadStorageDetail$lambda1(this.f$0, (StorageStats) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppStorageViewModel.m462loadStorageDetail$lambda2((Unit) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppStorageViewModel.m463loadStorageDetail$lambda5(this.f$0, (List) obj);
            }
        }).observeOn(Schedulers.computation()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppStorageViewModel.m464loadStorageDetail$lambda8(this.f$0, (List) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AppStorageViewModel.m465loadStorageDetail$lambda9(this.f$0, (Unit) obj);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                AppStorageViewModel.m461loadStorageDetail$lambda10(this.f$0);
            }
        }).subscribe(new MyObserver(getCompositeDisposable()));
    }
}
