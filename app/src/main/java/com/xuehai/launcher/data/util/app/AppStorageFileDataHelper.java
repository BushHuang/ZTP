package com.xuehai.launcher.data.util.app;

import android.text.TextUtils;
import com.xh.logutils.LogManager;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.data.entity.AppStorage;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MySingleObserver;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZCommand;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\nH\u0003J:\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\nH\u0007J.\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\nH\u0007J\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015J0\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015JD\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001c0\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015JF\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001c0\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e0\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J$\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\"2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e0\u0017H\u0002J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J(\u0010)\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\nH\u0003J\b\u0010*\u001a\u00020+H\u0003J8\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\nH\u0002J\u0016\u0010-\u001a\u00020 2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040/H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/xuehai/launcher/data/util/app/AppStorageFileDataHelper;", "", "()V", "TAG", "", "calculateAppFileCount", "", "packageName", "schoolIdSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "packageNames", "", "calculateAppFileCountByTimeConfig", "", "appStorageList", "", "Lcom/xuehai/launcher/common/data/entity/AppStorage;", "clearAppAllData", "Lio/reactivex/Observable;", "completeBeforeBlock", "Lkotlin/Function0;", "progressBlock", "Lkotlin/Function1;", "completeBlock", "clearAppCacheData", "clearAppData", "fileDirListBlock", "", "clearAppDataByDirList", "", "countFiles", "", "dir", "Ljava/io/File;", "deleteFileOrDirectory", "", "fileOrDirectory", "progressCallback", "getAppClearAllDir", "getAppClearCacheDir", "getAppFileCount", "getAppFileCountConfigTime", "", "getAppStorageDirs", "getTotalFileCount", "directories", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppStorageFileDataHelper {
    public static final AppStorageFileDataHelper INSTANCE = new AppStorageFileDataHelper();
    private static final String TAG = "AppStorageFileDataHelper";

    private AppStorageFileDataHelper() {
    }

    @JvmStatic
    private static final Map<String, Object> calculateAppFileCount(String packageName, HashSet<String> schoolIdSet) throws NumberFormatException {
        int appFileCount = getAppFileCount(packageName, schoolIdSet);
        if (appFileCount <= 0) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("packageName", packageName);
        linkedHashMap.put("应用存储文件总数", Integer.valueOf(appFileCount));
        return linkedHashMap;
    }

    @JvmStatic
    public static final Map<String, Object> calculateAppFileCount(Set<String> packageNames, HashSet<String> schoolIdSet) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        Intrinsics.checkNotNullParameter(schoolIdSet, "schoolIdSet");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = packageNames.iterator();
        while (it.hasNext()) {
            Map<String, Object> mapCalculateAppFileCount = calculateAppFileCount((String) it.next(), schoolIdSet);
            if (mapCalculateAppFileCount != null) {
                arrayList.add(mapCalculateAppFileCount);
            }
        }
        if (arrayList.isEmpty()) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appStorageFileCount", arrayList);
        linkedHashMap.put("userId", Long.valueOf(SessionData.getUserId()));
        LogManager.getInstance().uploadLog(linkedHashMap);
        return linkedHashMap;
    }

    @JvmStatic
    public static final void calculateAppFileCountByTimeConfig(final List<? extends AppStorage> appStorageList, final HashSet<String> schoolIdSet) {
        Intrinsics.checkNotNullParameter(appStorageList, "appStorageList");
        Intrinsics.checkNotNullParameter(schoolIdSet, "schoolIdSet");
        if (Math.abs(System.currentTimeMillis() - LauncherSPUtil.getStatisticsAppFileCountTime()) > getAppFileCountConfigTime()) {
            Single.fromCallable(new Callable() {
                @Override
                public final Object call() {
                    return AppStorageFileDataHelper.m912calculateAppFileCountByTimeConfig$lambda1(appStorageList, schoolIdSet);
                }
            }).observeOn(ThreadPlugins.fileScheduler()).subscribe(new MySingleObserver(null, 1, null));
        }
    }

    private static final Unit m912calculateAppFileCountByTimeConfig$lambda1(List list, HashSet hashSet) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(list, "$appStorageList");
        Intrinsics.checkNotNullParameter(hashSet, "$schoolIdSet");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String packageName = ((AppStorage) it.next()).getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "appStorage.packageName");
            linkedHashSet.add(packageName);
        }
        calculateAppFileCount(linkedHashSet, (HashSet<String>) hashSet);
        LauncherSPUtil.setStatisticsAppFileCountTime(System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    private static final void m913clearAppAllData$lambda11(final String str, final Function0 function0, final ObservableEmitter observableEmitter) {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        Intrinsics.checkNotNullParameter(function0, "$completeBeforeBlock");
        Intrinsics.checkNotNullParameter(observableEmitter, "emitter");
        INSTANCE.clearAppDataByDirList(str, new Function0<List<String>>() {
            {
                super(0);
            }

            @Override
            public final List<String> invoke() {
                return AppStorageFileDataHelper.INSTANCE.getAppClearAllDir(str);
            }
        }, new Function1<Float, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                StringBuilder sb = new StringBuilder();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                sb.append(str2);
                sb.append('%');
                observableEmitter.onNext(sb.toString());
            }
        }, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                function0.invoke();
                observableEmitter.onComplete();
            }
        });
    }

    private static final void m914clearAppCacheData$lambda12(final String str, final Function0 function0, final ObservableEmitter observableEmitter) {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        Intrinsics.checkNotNullParameter(function0, "$completeBeforeBlock");
        Intrinsics.checkNotNullParameter(observableEmitter, "emitter");
        INSTANCE.clearAppDataByDirList(str, new Function0<List<String>>() {
            {
                super(0);
            }

            @Override
            public final List<String> invoke() {
                return AppStorageFileDataHelper.INSTANCE.getAppClearCacheDir(str);
            }
        }, new Function1<Float, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                StringBuilder sb = new StringBuilder();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                sb.append(str2);
                sb.append('%');
                observableEmitter.onNext(sb.toString());
            }
        }, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                function0.invoke();
                observableEmitter.onComplete();
            }
        });
    }

    private final void clearAppDataByDirList(String packageName, Function0<? extends List<String>> fileDirListBlock, final Function1<? super Float, Unit> progressBlock, Function0<Unit> completeBlock) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        MyLog.i("AppStorageFileDataHelper", "开始清除数据：packageName: " + packageName + "，开始时间：" + jCurrentTimeMillis);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(fileDirListBlock.invoke());
        progressBlock.invoke(Float.valueOf(0.0f));
        final int totalFileCount = getTotalFileCount(linkedHashSet);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Function1<Float, Unit> function1 = new Function1<Float, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                float f2 = f * 100;
                if (f2 > 100.0f) {
                    f2 = 100.0f;
                }
                progressBlock.invoke(Float.valueOf(f2));
            }
        };
        Iterator<String> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            File file = new File(it.next());
            if (deleteFileOrDirectory(file, new Function1<Float, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(Float f) {
                    invoke(f.floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(float f) {
                    Function1<Float, Unit> function12 = function1;
                    Ref.FloatRef floatRef2 = floatRef;
                    int i = totalFileCount;
                    synchronized (function12) {
                        floatRef2.element += 1.0f / i;
                        function12.invoke(Float.valueOf(floatRef2.element));
                        Unit unit = Unit.INSTANCE;
                    }
                }
            })) {
                countFiles(file);
            }
        }
        if (ZCommand.isRoot()) {
            ZCommand.execRootCmd("pm clear " + packageName);
        }
        MyLog.i("AppStorageFileDataHelper", "清除数据完成：packageName: " + packageName + "，耗时：" + DateExtKt.formatMillisecondToTime(System.currentTimeMillis() - jCurrentTimeMillis));
        completeBlock.invoke();
    }

    private final int countFiles(File dir) {
        File[] fileArrListFiles;
        if (TextUtils.equals(FileUtil.getSDCardRoot(), dir.getAbsolutePath()) || (fileArrListFiles = dir.listFiles()) == null) {
            return 0;
        }
        int iCountFiles = 0;
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                AppStorageFileDataHelper appStorageFileDataHelper = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(file, "file");
                iCountFiles += appStorageFileDataHelper.countFiles(file);
            } else {
                iCountFiles++;
            }
        }
        return iCountFiles;
    }

    private final boolean deleteFileOrDirectory(File fileOrDirectory, Function1<? super Float, Unit> progressCallback) {
        Object objM1512constructorimpl;
        String[] list;
        if (!fileOrDirectory.exists()) {
            return true;
        }
        if (fileOrDirectory.isDirectory() && (list = fileOrDirectory.list()) != null) {
            for (String str : list) {
                if (!INSTANCE.deleteFileOrDirectory(new File(fileOrDirectory, str), progressCallback)) {
                    return false;
                }
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Boolean.valueOf(fileOrDirectory.delete()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) != null) {
            objM1512constructorimpl = true;
        }
        boolean zBooleanValue = ((Boolean) objM1512constructorimpl).booleanValue();
        if (zBooleanValue) {
            progressCallback.invoke(Float.valueOf(1.0f));
        }
        return zBooleanValue;
    }

    private final List<String> getAppClearAllDir(String packageName) {
        ArrayList arrayList = new ArrayList();
        String[] appFileDataDir = ApplicationManager.getAppFileDataDir(packageName);
        ArrayList arrayList2 = arrayList;
        Intrinsics.checkNotNullExpressionValue(appFileDataDir, "this");
        CollectionsKt.addAll(arrayList2, appFileDataDir);
        String[] appDbDataDir = ApplicationManager.getAppDbDataDir(packageName);
        Intrinsics.checkNotNullExpressionValue(appDbDataDir, "this");
        CollectionsKt.addAll(arrayList2, appDbDataDir);
        String appCacheDir = ApplicationManager.getAppCacheDir(packageName);
        Intrinsics.checkNotNullExpressionValue(appCacheDir, "this");
        arrayList.add(appCacheDir);
        String xHAppDataDir = ApplicationManager.getXHAppDataDir(packageName);
        Intrinsics.checkNotNullExpressionValue(xHAppDataDir, "this");
        arrayList.add(xHAppDataDir);
        String appSaveDir = AppUpdateTask.getAppSaveDir(packageName);
        Intrinsics.checkNotNullExpressionValue(appSaveDir, "this");
        arrayList.add(appSaveDir);
        return arrayList;
    }

    private final List<String> getAppClearCacheDir(String packageName) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(FileUtil.getSDCardRoot() + "/Android/data/" + packageName);
        String[] appDbDataDir = ApplicationManager.getAppDbDataDir(packageName);
        Intrinsics.checkNotNullExpressionValue(appDbDataDir, "this");
        CollectionsKt.addAll(arrayList, appDbDataDir);
        String appCacheDir = ApplicationManager.getAppCacheDir(packageName);
        Intrinsics.checkNotNullExpressionValue(appCacheDir, "this");
        arrayList.add(appCacheDir);
        return arrayList;
    }

    @JvmStatic
    private static final int getAppFileCount(String packageName, HashSet<String> schoolIdSet) throws NumberFormatException {
        return INSTANCE.getTotalFileCount(INSTANCE.getAppStorageDirs(packageName, schoolIdSet));
    }

    @JvmStatic
    private static final long getAppFileCountConfigTime() {
        return Permission.checkPermission(8192L) ? 300000L : 604800000L;
    }

    private final HashSet<String> getAppStorageDirs(String packageName, HashSet<String> schoolIdSet) throws NumberFormatException {
        HashSet<String> appStorageFileSet = ApplicationManager.getAppStorageFileSet(schoolIdSet, packageName);
        Intrinsics.checkNotNullExpressionValue(appStorageFileSet, "getAppStorageFileSet(schoolIdSet, packageName)");
        return appStorageFileSet;
    }

    private final int getTotalFileCount(Set<String> directories) {
        Iterator<T> it = directories.iterator();
        int iCountFiles = 0;
        while (it.hasNext()) {
            iCountFiles += INSTANCE.countFiles(new File((String) it.next()));
        }
        return iCountFiles;
    }

    public final Observable<String> clearAppAllData(final String packageName, final Function0<Unit> completeBeforeBlock) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(completeBeforeBlock, "completeBeforeBlock");
        Observable<String> observableSubscribeOn = Observable.create(new ObservableOnSubscribe() {
            @Override
            public final void subscribe(ObservableEmitter observableEmitter) {
                AppStorageFileDataHelper.m913clearAppAllData$lambda11(packageName, completeBeforeBlock, observableEmitter);
            }
        }).subscribeOn(ThreadPlugins.fileScheduler());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "create<String> { emitter…dPlugins.fileScheduler())");
        return observableSubscribeOn;
    }

    public final void clearAppAllData(final String packageName, final Function1<? super String, Unit> progressBlock, final Function0<Unit> completeBlock) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(progressBlock, "progressBlock");
        Intrinsics.checkNotNullParameter(completeBlock, "completeBlock");
        clearAppDataByDirList(packageName, new Function0<List<String>>() {
            {
                super(0);
            }

            @Override
            public final List<String> invoke() {
                return AppStorageFileDataHelper.INSTANCE.getAppClearAllDir(packageName);
            }
        }, new Function1<Float, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                StringBuilder sb = new StringBuilder();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                sb.append(str);
                sb.append('%');
                progressBlock.invoke(sb.toString());
            }
        }, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                completeBlock.invoke();
            }
        });
    }

    public final Observable<String> clearAppCacheData(final String packageName, final Function0<Unit> completeBeforeBlock) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(completeBeforeBlock, "completeBeforeBlock");
        Observable<String> observableSubscribeOn = Observable.create(new ObservableOnSubscribe() {
            @Override
            public final void subscribe(ObservableEmitter observableEmitter) {
                AppStorageFileDataHelper.m914clearAppCacheData$lambda12(packageName, completeBeforeBlock, observableEmitter);
            }
        }).subscribeOn(ThreadPlugins.fileScheduler());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "create<String> { emitter…dPlugins.fileScheduler())");
        return observableSubscribeOn;
    }

    public final void clearAppData(String packageName, Function0<? extends List<String>> fileDirListBlock, final Function1<? super String, Unit> progressBlock, final Function0<Unit> completeBlock) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(fileDirListBlock, "fileDirListBlock");
        Intrinsics.checkNotNullParameter(progressBlock, "progressBlock");
        Intrinsics.checkNotNullParameter(completeBlock, "completeBlock");
        clearAppDataByDirList(packageName, fileDirListBlock, new Function1<Float, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                StringBuilder sb = new StringBuilder();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                sb.append(str);
                sb.append('%');
                progressBlock.invoke(sb.toString());
            }
        }, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                completeBlock.invoke();
            }
        });
    }
}
