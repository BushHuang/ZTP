package com.xuehai.launcher.application.storage;

import android.os.Build;
import com.xh.xhcore.common.util.XHFileUtil;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.constants.AutoLogActionStepState;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.AutoLogAppData;
import com.xuehai.launcher.common.data.entity.AutoLogReportEntity;
import com.xuehai.launcher.common.data.entity.AutoLogTaskData;
import com.xuehai.launcher.common.data.entity.LogZipPathData;
import com.xuehai.launcher.common.data.entity.SubmitUploadLogDetailsData;
import com.xuehai.launcher.common.data.entity.UploadLogData;
import com.xuehai.launcher.common.http.UploadHelper;
import com.xuehai.launcher.common.model.AutoLogReportModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.util.FileUtil;
import com.xuehai.launcher.common.util.UrlUtils;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZipUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J*\u0010\u001c\u001a\u00020\u00182 \u0010\u001d\u001a\u001c\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016H\u0002J\u0006\u0010\u001e\u001a\u00020\u0018J*\u0010\u001f\u001a\u00020\u00182 \u0010\u001d\u001a\u001c\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016H\u0002J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020$H\u0002J4\u0010%\u001a\u00020\u00182\f\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u00172\u001c\b\u0002\u0010\u001d\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010'H\u0003J\u0006\u0010(\u001a\u00020\u0018J:\u0010)\u001a\u00020\u00182\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00172 \u0010\u001d\u001a\u001c\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016H\u0002J\u0016\u0010*\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040+H\u0002J(\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020/2\u000e\u00100\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u0017H\u0002J\"\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00170!2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u0017H\u0002J\u0010\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004H\u0002J\u0010\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004H\u0002J\u0010\u00106\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000eH\u0002J,\u00107\u001a\u00020\u00182\u0006\u00108\u001a\u0002092\u001a\u0010\u001d\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010'H\u0002JJ\u0010:\u001a\u00020\u00182\f\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u00172\u0018\u0010;\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u0017\u0012\u0004\u0012\u00020\u00180'2\u0018\u0010<\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0017\u0012\u0004\u0012\u00020\u00180'H\u0002JD\u0010=\u001a\u00020\u00182\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\"0\u00172\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u00180'2\u0018\u0010<\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0017\u0012\u0004\u0012\u00020\u00180'H\u0002J*\u0010@\u001a\u00020\u00182\u0006\u00108\u001a\u0002092\u0018\u0010A\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0017\u0012\u0004\u0012\u00020\u00180'H\u0002J\u0010\u0010B\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u000eH\u0002J\u0016\u0010C\u001a\u00020\u00182\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0017H\u0002J\u0016\u0010E\u001a\u00020\u00182\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\"0\u0017H\u0002J\u0010\u0010G\u001a\u00020\u00182\u0006\u0010H\u001a\u000209H\u0002Jj\u0010I\u001a\u00020\u00182\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00172\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u00180'2<\b\u0002\u0010K\u001a6\u0012\u0013\u0012\u00110L¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(O\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016H\u0002Jb\u0010Q\u001a\u00020\u00182\u0006\u0010R\u001a\u00020\"2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00180'2<\b\u0002\u0010K\u001a6\u0012\u0013\u0012\u00110L¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(O\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0012\u0010\u0013R&\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0017\u0012\u0004\u0012\u00020\u00180\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/xuehai/launcher/application/storage/AutoLogReportManager;", "", "()V", "NAME_SPLIT", "", "TAG", "autoLogReportModel", "Lcom/xuehai/launcher/common/model/AutoLogReportModel;", "getAutoLogReportModel", "()Lcom/xuehai/launcher/common/model/AutoLogReportModel;", "autoLogReportModel$delegate", "Lkotlin/Lazy;", "currentTaskMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "mdmApp", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "getMdmApp", "()Lcom/xuehai/launcher/data/entity/AppShortcut;", "mdmApp$delegate", "taskFinallyAction", "Lkotlin/Function2;", "", "", "appendFilePath", "dir", "path", "checkLocalLogTask", "finallyAction", "checkLocalTaskWithAutoLogReportAsync", "checkRemoteLogTask", "copyFiles", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/data/entity/LogZipPathData;", "task", "Lcom/xuehai/launcher/common/data/entity/AutoLogTaskData;", "dealLogFile", "logTask", "Lkotlin/Function1;", "dealWithAutoLogReportAsync", "dealWithLogPath", "deleteTmpLogFileDirAsync", "", "getAutoLogReportFilePath", "taskId", "uploadLogDirFile", "Ljava/io/File;", "logApps", "Lcom/xuehai/launcher/common/data/entity/AutoLogAppData;", "getAutoLogReportFilePathList", "getCatchLogName", "packageName", "getCatchLogPath", "hasTask", "notifyServiceReceive", "bean", "Lcom/xuehai/launcher/common/data/entity/SubmitUploadLogDetailsData;", "onFirstStepCopyFile", "firstCompete", "errorAction", "onSecondStepUploadLogFile", "result", "secondCompete", "onThirdStepNotifyService", "thirdCompete", "putTask", "removeTask", "taskIds", "saveLocalTaskWithFirstStep", "pathDataList", "saveLocalTaskWithSecondStep", "detailsData", "toUploadLogFile", "successBlock", "errorBlock", "", "Lkotlin/ParameterName;", "name", "errorCode", "errorMsg", "uploadLog", "logZipPathData", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AutoLogReportManager {
    private static final String NAME_SPLIT = "#";
    private static final String TAG = "AutoLogReportManager";
    public static final AutoLogReportManager INSTANCE = new AutoLogReportManager();
    private static final ConcurrentHashMap<Long, Boolean> currentTaskMap = new ConcurrentHashMap<>();

    private static final Lazy autoLogReportModel = LazyKt.lazy(new Function0<AutoLogReportModel>() {
        @Override
        public final AutoLogReportModel invoke() {
            return ModelFactory.getAutoLogReportModel();
        }
    });

    private static final Lazy mdmApp = LazyKt.lazy(new Function0<AppShortcut>() {
        @Override
        public final AppShortcut invoke() {
            AppShortcut appShortcut = ApplicationManager.getAppShortcut(ClientConfig.INSTANCE.getMdmPackageName());
            Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(ClientConfig.getMdmPackageName())");
            return appShortcut;
        }
    });
    private static final Function2<Boolean, List<Long>, Unit> taskFinallyAction = new Function2<Boolean, List<? extends Long>, Unit>() {
        @Override
        public Unit invoke(Boolean bool, List<? extends Long> list) {
            invoke(bool.booleanValue(), (List<Long>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, List<Long> list) {
            Intrinsics.checkNotNullParameter(list, "taskIds");
            AutoLogReportManager.INSTANCE.removeTask(list);
            if (z) {
                LauncherSPUtil.setCheckAutoLogUploadTime();
            }
        }
    };

    private AutoLogReportManager() {
    }

    private final String appendFilePath(String dir, String path) {
        String str = File.separator;
        Intrinsics.checkNotNullExpressionValue(str, "separator");
        if (!StringsKt.endsWith$default(dir, str, false, 2, (Object) null)) {
            dir = dir + File.separator;
        }
        String str2 = File.separator;
        Intrinsics.checkNotNullExpressionValue(str2, "separator");
        if (StringsKt.startsWith$default(path, str2, false, 2, (Object) null)) {
            path = path.substring(1, path.length());
            Intrinsics.checkNotNullExpressionValue(path, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        return dir + path;
    }

    private final void checkLocalLogTask(final Function2<? super Boolean, ? super List<Long>, Unit> finallyAction) {
        MyLog.i("AutoLogReportManager", "调用检测本地上传的日志任务");
        getAutoLogReportModel().getLocalAutoLogReportInfo().subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<List<? extends AutoLogTaskData>>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onNext(List<? extends AutoLogTaskData> result) throws JSONException {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                AutoLogReportManager.INSTANCE.dealWithLogPath(result, finallyAction);
            }
        });
    }

    private final void checkRemoteLogTask(final Function2<? super Boolean, ? super List<Long>, Unit> finallyAction) {
        MyLog.i("AutoLogReportManager", "调用检测服务器上传的日志任务");
        getAutoLogReportModel().requestAutoLogReportInfo().subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<AutoLogReportEntity>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onNext(AutoLogReportEntity result) throws JSONException {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                AutoLogReportManager.INSTANCE.dealWithLogPath(result.getTasks(), finallyAction);
            }
        });
    }

    private final Observable<LogZipPathData> copyFiles(final AutoLogTaskData task) {
        Observable<LogZipPathData> observableSubscribeOn = Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AutoLogReportManager.m474copyFiles$lambda12(task);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "fromCallable {\n         …eadPlugins.ioScheduler())");
        return observableSubscribeOn;
    }

    private static final LogZipPathData m474copyFiles$lambda12(AutoLogTaskData autoLogTaskData) {
        Intrinsics.checkNotNullParameter(autoLogTaskData, "$task");
        long taskId = autoLogTaskData.getTaskId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file = new File(FilePath.ZIP_DIR, "ZhiTongYunLog_" + taskId + '_' + jCurrentTimeMillis);
        StringBuilder sb = new StringBuilder();
        sb.append("开始处理日志复制压缩，");
        sb.append(file);
        MyLog.i("AutoLogReportManager", sb.toString());
        FileUtil.deleteFile(file);
        String string = file.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uploadLogDirFile.toString()");
        FileUtil.createDirNotExists(string);
        String autoLogReportFilePath = INSTANCE.getAutoLogReportFilePath(taskId, file, autoLogTaskData.getApps());
        String string2 = file.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "uploadLogDirFile.toString()");
        return new LogZipPathData(taskId, autoLogReportFilePath, string2, null, 8, null);
    }

    @Deprecated(message = "以前的调用，现在按状态调用，已经废弃，暂时未删除")
    private final void dealLogFile(final List<? extends AutoLogTaskData> logTask, final Function1<? super List<Long>, Unit> finallyAction) {
        getAutoLogReportFilePathList(logTask).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<List<? extends LogZipPathData>>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = logTask.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((AutoLogTaskData) it.next()).getTaskId()));
                }
                AutoLogReportManager.INSTANCE.removeTask(arrayList);
            }

            @Override
            public void onNext(List<LogZipPathData> result) throws JSONException {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<T> it = result.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((LogZipPathData) it.next()).getDirFilePath());
                }
                MyLog.i("AutoLogReportManager", "准备异步删除临时文件夹");
                AutoLogReportManager.INSTANCE.deleteTmpLogFileDirAsync(linkedHashSet);
                AutoLogReportManager autoLogReportManager = AutoLogReportManager.INSTANCE;
                final Function1<List<Long>, Unit> function1 = finallyAction;
                AutoLogReportManager.toUploadLogFile$default(autoLogReportManager, result, new Function1<SubmitUploadLogDetailsData, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(SubmitUploadLogDetailsData submitUploadLogDetailsData) {
                        invoke2(submitUploadLogDetailsData);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(SubmitUploadLogDetailsData submitUploadLogDetailsData) {
                        Intrinsics.checkNotNullParameter(submitUploadLogDetailsData, "it");
                        AutoLogReportManager.INSTANCE.notifyServiceReceive(submitUploadLogDetailsData, function1);
                    }
                }, null, 4, null);
            }
        });
    }

    static void dealLogFile$default(AutoLogReportManager autoLogReportManager, List list, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        autoLogReportManager.dealLogFile(list, function1);
    }

    private final void dealWithLogPath(List<? extends AutoLogTaskData> logTask, final Function2<? super Boolean, ? super List<Long>, Unit> finallyAction) throws JSONException {
        int i;
        int i2;
        LinkedHashSet linkedHashSet;
        List<? extends AutoLogTaskData> list = logTask;
        List<? extends AutoLogTaskData> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            MyLog.i("AutoLogReportManager", "没有任务ID，不处理日志");
            if (finallyAction != null) {
                finallyAction.invoke(false, new ArrayList());
                return;
            }
            return;
        }
        MyLog.i("AutoLogReportManager", "自动上传日志开始处理日志数据");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String versionName = getMdmApp().getVersionName();
        String str = Build.DISPLAY;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size = logTask.size();
        int i3 = 0;
        while (i3 < size) {
            AutoLogTaskData autoLogTaskData = list.get(i3);
            long taskId = autoLogTaskData.getTaskId();
            if (hasTask(taskId)) {
                MyLog.i("AutoLogReportManager", "任务" + taskId + "已经在Map中在处理了，不再进行重复处理");
            } else {
                putTask(taskId);
                AutoLogActionStepState autoLogActionStepStateValueOf = AutoLogActionStepState.INSTANCE.valueOf(autoLogTaskData.getActionStepState());
                if (!Intrinsics.areEqual(autoLogActionStepStateValueOf, AutoLogActionStepState.ReceiverUploadState.INSTANCE)) {
                    if (Intrinsics.areEqual(autoLogActionStepStateValueOf, AutoLogActionStepState.DefaultState.INSTANCE)) {
                        arrayList.add(autoLogTaskData);
                    } else if (Intrinsics.areEqual(autoLogActionStepStateValueOf, AutoLogActionStepState.CopyLogFile.INSTANCE)) {
                        String dirFilePath = autoLogTaskData.getDirFilePath();
                        String str2 = dirFilePath;
                        if (!(str2 == null || str2.length() == 0) && FileUtil.exists(dirFilePath)) {
                            linkedHashSet2.add(dirFilePath);
                        }
                        String logZipPath = autoLogTaskData.getLogZipPath();
                        String str3 = logZipPath;
                        if ((str3 == null || str3.length() == 0) || !FileUtil.exists(logZipPath)) {
                            autoLogTaskData.setActionStepState(AutoLogActionStepState.DefaultState.INSTANCE.getValue());
                            arrayList.add(autoLogTaskData);
                        } else {
                            if (dirFilePath == null) {
                                dirFilePath = "";
                            }
                            arrayList2.add(new LogZipPathData(taskId, logZipPath, dirFilePath, autoLogTaskData.getLogUrl()));
                        }
                    } else if (Intrinsics.areEqual(autoLogActionStepStateValueOf, AutoLogActionStepState.UploadLogFile.INSTANCE)) {
                        String logUrl = autoLogTaskData.getLogUrl();
                        String dirFilePath2 = autoLogTaskData.getDirFilePath();
                        String str4 = dirFilePath2;
                        if (!(str4 == null || str4.length() == 0)) {
                            linkedHashSet2.add(dirFilePath2);
                        }
                        String str5 = logUrl;
                        if ((str5 == null || str5.length() == 0) || !UrlUtils.isUrl(logUrl)) {
                            i = i3;
                            i2 = size;
                            linkedHashSet = linkedHashSet2;
                            arrayList.add(autoLogTaskData);
                        } else {
                            i = i3;
                            i2 = size;
                            linkedHashSet = linkedHashSet2;
                            arrayList3.add(new UploadLogData(logUrl, taskId, versionName, str));
                        }
                    } else {
                        i = i3;
                        i2 = size;
                        linkedHashSet = linkedHashSet2;
                        arrayList.add(autoLogTaskData);
                    }
                }
                i3 = i + 1;
                list = logTask;
                size = i2;
                linkedHashSet2 = linkedHashSet;
            }
            i = i3;
            i2 = size;
            linkedHashSet = linkedHashSet2;
            i3 = i + 1;
            list = logTask;
            size = i2;
            linkedHashSet2 = linkedHashSet;
        }
        LinkedHashSet linkedHashSet3 = linkedHashSet2;
        if (!arrayList3.isEmpty()) {
            onThirdStepNotifyService(new SubmitUploadLogDetailsData(arrayList3), new Function1<List<? extends Long>, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(List<? extends Long> list3) {
                    invoke2((List<Long>) list3);
                    return Unit.INSTANCE;
                }

                public final void invoke2(List<Long> list3) {
                    Intrinsics.checkNotNullParameter(list3, "it");
                    Function2<Boolean, List<Long>, Unit> function2 = finallyAction;
                    if (function2 != null) {
                        function2.invoke(true, list3);
                    }
                }
            });
        }
        if (!arrayList2.isEmpty()) {
            onSecondStepUploadLogFile(arrayList2, new Function1<SubmitUploadLogDetailsData, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(SubmitUploadLogDetailsData submitUploadLogDetailsData) {
                    invoke2(submitUploadLogDetailsData);
                    return Unit.INSTANCE;
                }

                public final void invoke2(SubmitUploadLogDetailsData submitUploadLogDetailsData) {
                    Intrinsics.checkNotNullParameter(submitUploadLogDetailsData, "second");
                    AutoLogReportManager autoLogReportManager = AutoLogReportManager.INSTANCE;
                    final Function2<Boolean, List<Long>, Unit> function2 = finallyAction;
                    autoLogReportManager.onThirdStepNotifyService(submitUploadLogDetailsData, new Function1<List<? extends Long>, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(List<? extends Long> list3) {
                            invoke2((List<Long>) list3);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(List<Long> list3) {
                            Intrinsics.checkNotNullParameter(list3, "it");
                            Function2<Boolean, List<Long>, Unit> function22 = function2;
                            if (function22 != null) {
                                function22.invoke(true, list3);
                            }
                        }
                    });
                }
            }, new Function1<List<? extends Long>, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(List<? extends Long> list3) {
                    invoke2((List<Long>) list3);
                    return Unit.INSTANCE;
                }

                public final void invoke2(List<Long> list3) {
                    Intrinsics.checkNotNullParameter(list3, "it");
                    Function2<Boolean, List<Long>, Unit> function2 = finallyAction;
                    if (function2 != null) {
                        function2.invoke(false, list3);
                    }
                }
            });
        }
        if (!arrayList.isEmpty()) {
            onFirstStepCopyFile(arrayList, new Function1<List<? extends LogZipPathData>, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(List<? extends LogZipPathData> list3) throws JSONException {
                    invoke2((List<LogZipPathData>) list3);
                    return Unit.INSTANCE;
                }

                public final void invoke2(List<LogZipPathData> list3) throws JSONException {
                    Intrinsics.checkNotNullParameter(list3, "first");
                    AutoLogReportManager autoLogReportManager = AutoLogReportManager.INSTANCE;
                    final Function2<Boolean, List<Long>, Unit> function2 = finallyAction;
                    Function1<SubmitUploadLogDetailsData, Unit> function1 = new Function1<SubmitUploadLogDetailsData, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(SubmitUploadLogDetailsData submitUploadLogDetailsData) {
                            invoke2(submitUploadLogDetailsData);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(SubmitUploadLogDetailsData submitUploadLogDetailsData) {
                            Intrinsics.checkNotNullParameter(submitUploadLogDetailsData, "second");
                            AutoLogReportManager autoLogReportManager2 = AutoLogReportManager.INSTANCE;
                            final Function2<Boolean, List<Long>, Unit> function22 = function2;
                            autoLogReportManager2.onThirdStepNotifyService(submitUploadLogDetailsData, new Function1<List<? extends Long>, Unit>() {
                                {
                                    super(1);
                                }

                                @Override
                                public Unit invoke(List<? extends Long> list4) {
                                    invoke2((List<Long>) list4);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke2(List<Long> list4) {
                                    Intrinsics.checkNotNullParameter(list4, "it");
                                    Function2<Boolean, List<Long>, Unit> function23 = function22;
                                    if (function23 != null) {
                                        function23.invoke(true, list4);
                                    }
                                }
                            });
                        }
                    };
                    final Function2<Boolean, List<Long>, Unit> function22 = finallyAction;
                    autoLogReportManager.onSecondStepUploadLogFile(list3, function1, new Function1<List<? extends Long>, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(List<? extends Long> list4) {
                            invoke2((List<Long>) list4);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(List<Long> list4) {
                            Intrinsics.checkNotNullParameter(list4, "it");
                            Function2<Boolean, List<Long>, Unit> function23 = function22;
                            if (function23 != null) {
                                function23.invoke(false, list4);
                            }
                        }
                    });
                }
            }, new Function1<List<? extends Long>, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(List<? extends Long> list3) {
                    invoke2((List<Long>) list3);
                    return Unit.INSTANCE;
                }

                public final void invoke2(List<Long> list3) {
                    Intrinsics.checkNotNullParameter(list3, "it");
                    Function2<Boolean, List<Long>, Unit> function2 = finallyAction;
                    if (function2 != null) {
                        function2.invoke(false, list3);
                    }
                }
            });
        }
        if (!linkedHashSet3.isEmpty()) {
            MyLog.i("AutoLogReportManager", "准备异步删除之前未删除的临时文件夹有" + linkedHashSet3.size() + "条数据");
            deleteTmpLogFileDirAsync(linkedHashSet3);
        }
    }

    private final void deleteTmpLogFileDirAsync(final Set<String> dir) {
        ThreadPlugins.runInFileThread(new Runnable() {
            @Override
            public final void run() {
                AutoLogReportManager.m475deleteTmpLogFileDirAsync$lambda16(dir);
            }
        });
    }

    private static final void m475deleteTmpLogFileDirAsync$lambda16(Set set) {
        Intrinsics.checkNotNullParameter(set, "$dir");
        MyLog.i("AutoLogReportManager", "准备在线程中删除日志临时文件夹");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            MyLog.i("AutoLogReportManager", "开始删除" + str + "目录的临时文件");
            FileUtil.deleteFile(str);
        }
        MyLog.i("AutoLogReportManager", "自动上传日志的日志临时文件夹已删除");
    }

    private final String getAutoLogReportFilePath(long taskId, File uploadLogDirFile, List<? extends AutoLogAppData> logApps) {
        try {
            MyLog.i("AutoLogReportManager", "处理任务" + taskId + "的日志数据");
            List<? extends AutoLogAppData> list = logApps;
            if (list == null || list.isEmpty()) {
                File file = new File(FilePath.LOG_DIR);
                File file2 = new File(uploadLogDirFile, file.getName());
                MyLog.i("AutoLogReportManager", "拷贝全部全量日志: " + file);
                FileUtil.copyDir(file, file2);
            } else {
                for (AutoLogAppData autoLogAppData : logApps) {
                    String packageName = autoLogAppData.getPackageName();
                    File file3 = new File(uploadLogDirFile, packageName);
                    AutoLogReportManager autoLogReportManager = INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(packageName, "pkgName");
                    String catchLogPath = autoLogReportManager.getCatchLogPath(packageName);
                    String catchLogName = INSTANCE.getCatchLogName(packageName);
                    MyLog.i("AutoLogReportManager", "拷贝全量日志: " + catchLogPath + ".1");
                    StringBuilder sb = new StringBuilder();
                    sb.append(catchLogPath);
                    sb.append(".1");
                    FileUtil.copyFile(new File(sb.toString()), new File(file3, catchLogName + ".1"));
                    MyLog.i("AutoLogReportManager", "拷贝全量日志: " + catchLogPath);
                    FileUtil.copyFile(new File(catchLogPath), new File(file3, catchLogName));
                    List<String> additionalUploadAddress = autoLogAppData.getAdditionalUploadAddress();
                    if (additionalUploadAddress != null) {
                        Intrinsics.checkNotNullExpressionValue(additionalUploadAddress, "additionalUploadAddress");
                        for (String strAppendFilePath : additionalUploadAddress) {
                            String sDCardRoot = FileUtil.getSDCardRoot();
                            Intrinsics.checkNotNullExpressionValue(strAppendFilePath, "logPath");
                            if (!StringsKt.contains$default((CharSequence) strAppendFilePath, (CharSequence) sDCardRoot, false, 2, (Object) null)) {
                                strAppendFilePath = INSTANCE.appendFilePath(sDCardRoot, strAppendFilePath);
                            }
                            File file4 = new File(strAppendFilePath);
                            if (file4.isDirectory()) {
                                File file5 = new File(file3, file4.getName());
                                MyLog.i("AutoLogReportManager", "拷贝文件夹：" + file4 + "，到" + file5 + "文件夹");
                                FileUtil.copyDir(file4, file5);
                            } else {
                                File file6 = new File(file3, file4.getName());
                                MyLog.i("AutoLogReportManager", "拷贝文件：" + file4 + "，到" + file6 + "文件");
                                FileUtil.copyFile(file4, file6);
                            }
                        }
                    }
                }
            }
            String str = uploadLogDirFile + ".zip";
            MyLog.i("AutoLogReportManager", "准备压缩日志文件: " + str);
            ZipUtil.compressFile(uploadLogDirFile.toString(), str);
            MyLog.i("AutoLogReportManager", "任务ID：" + taskId + "，自动上报日志数据处理完成");
            return str;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    private final Observable<List<LogZipPathData>> getAutoLogReportFilePathList(List<? extends AutoLogTaskData> logTask) {
        Observable<List<LogZipPathData>> observable = Observable.fromIterable(logTask).flatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AutoLogReportManager.m476getAutoLogReportFilePathList$lambda11((AutoLogTaskData) obj);
            }
        }).toList().toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "fromIterable(logTask)\n  …          .toObservable()");
        return observable;
    }

    private static final ObservableSource m476getAutoLogReportFilePathList$lambda11(AutoLogTaskData autoLogTaskData) {
        Intrinsics.checkNotNullParameter(autoLogTaskData, "it");
        return INSTANCE.copyFiles(autoLogTaskData);
    }

    private final AutoLogReportModel getAutoLogReportModel() {
        return (AutoLogReportModel) autoLogReportModel.getValue();
    }

    private final String getCatchLogName(String packageName) {
        return "catch#" + packageName + "#.log";
    }

    private final String getCatchLogPath(String packageName) {
        return FilePath.LOG_DIR + '/' + getCatchLogName(packageName);
    }

    private final AppShortcut getMdmApp() {
        return (AppShortcut) mdmApp.getValue();
    }

    private final boolean hasTask(long taskId) {
        return currentTaskMap.containsKey(Long.valueOf(taskId));
    }

    private final void notifyServiceReceive(SubmitUploadLogDetailsData bean, final Function1<? super List<Long>, Unit> finallyAction) {
        final ArrayList arrayList = new ArrayList();
        Iterator<T> it = bean.getDetails().iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((UploadLogData) it.next()).getTaskId()));
        }
        MyLog.i("AutoLogReportManager", "自动上传日志开始调用接口通知服务器处理完成");
        getAutoLogReportModel().submitAutoLogReportInfo(bean).doFinally(new Action() {
            @Override
            public final void run() {
                AutoLogReportManager.m479notifyServiceReceive$lambda10(arrayList, finallyAction);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<String>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                MyLog.i("AutoLogReportManager", "调用接口通知服务器处理完成出现异常，未成功，taskIds：" + arrayList);
            }
        });
    }

    private static final void m479notifyServiceReceive$lambda10(List list, Function1 function1) {
        Intrinsics.checkNotNullParameter(list, "$taskIds");
        MyLog.i("AutoLogReportManager", "自动上传日志任务结束，taskIds：" + list);
        if (function1 != null) {
            function1.invoke(list);
        }
    }

    private final void onFirstStepCopyFile(final List<? extends AutoLogTaskData> logTask, final Function1<? super List<LogZipPathData>, Unit> firstCompete, final Function1<? super List<Long>, Unit> errorAction) {
        MyLog.i("AutoLogReportManager", "第一步：开始复制日志文件");
        getAutoLogReportFilePathList(logTask).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<List<? extends LogZipPathData>>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                MyLog.i("AutoLogReportManager", "开始复制日志文件出现异常，未成功");
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = logTask.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((AutoLogTaskData) it.next()).getTaskId()));
                }
                errorAction.invoke(arrayList);
            }

            @Override
            public void onNext(List<LogZipPathData> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                AutoLogReportManager.INSTANCE.saveLocalTaskWithFirstStep(result);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<T> it = result.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((LogZipPathData) it.next()).getDirFilePath());
                }
                MyLog.i("AutoLogReportManager", "准备异步删除临时文件夹");
                AutoLogReportManager.INSTANCE.deleteTmpLogFileDirAsync(linkedHashSet);
                firstCompete.invoke(result);
            }
        });
    }

    private final void onSecondStepUploadLogFile(final List<LogZipPathData> result, final Function1<? super SubmitUploadLogDetailsData, Unit> secondCompete, final Function1<? super List<Long>, Unit> errorAction) throws JSONException {
        MyLog.i("AutoLogReportManager", "第二步，开始上传日志文件");
        toUploadLogFile(result, new Function1<SubmitUploadLogDetailsData, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(SubmitUploadLogDetailsData submitUploadLogDetailsData) {
                invoke2(submitUploadLogDetailsData);
                return Unit.INSTANCE;
            }

            public final void invoke2(SubmitUploadLogDetailsData submitUploadLogDetailsData) {
                Intrinsics.checkNotNullParameter(submitUploadLogDetailsData, "it");
                AutoLogReportManager.INSTANCE.saveLocalTaskWithSecondStep(submitUploadLogDetailsData);
                secondCompete.invoke(submitUploadLogDetailsData);
            }
        }, new Function2<Integer, String, Unit>() {
            {
                super(2);
            }

            @Override
            public Unit invoke(Integer num, String str) {
                invoke(num.intValue(), str);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, String str) {
                MyLog.i("AutoLogReportManager", "开始上传日志文件出现异常，未成功");
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = result.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((LogZipPathData) it.next()).getTaskId()));
                }
                errorAction.invoke(arrayList);
            }
        });
    }

    private final void onThirdStepNotifyService(SubmitUploadLogDetailsData bean, final Function1<? super List<Long>, Unit> thirdCompete) {
        MyLog.i("AutoLogReportManager", "第三步，开始调用接口通知服务器处理完成");
        notifyServiceReceive(bean, new Function1<List<? extends Long>, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(List<? extends Long> list) {
                invoke2((List<Long>) list);
                return Unit.INSTANCE;
            }

            public final void invoke2(List<Long> list) {
                Intrinsics.checkNotNullParameter(list, "it");
                thirdCompete.invoke(list);
            }
        });
    }

    private final void putTask(long taskId) {
        synchronized (currentTaskMap) {
            currentTaskMap.put(Long.valueOf(taskId), true);
        }
    }

    private final void removeTask(List<Long> taskIds) {
        if (taskIds.isEmpty()) {
            return;
        }
        synchronized (currentTaskMap) {
            Iterator<T> it = taskIds.iterator();
            while (it.hasNext()) {
                currentTaskMap.remove(Long.valueOf(((Number) it.next()).longValue()));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void saveLocalTaskWithFirstStep(List<LogZipPathData> pathDataList) {
        MyLog.i("AutoLogReportManager", "第一步复制处理日志完成后保存状态及相关数据");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (LogZipPathData logZipPathData : pathDataList) {
            long taskId = logZipPathData.getTaskId();
            linkedHashMap.put(Long.valueOf(taskId), logZipPathData);
            arrayList.add(Long.valueOf(taskId));
        }
        getAutoLogReportModel().updateLocalTask(arrayList, new Function1<AutoLogTaskData, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(AutoLogTaskData autoLogTaskData) {
                invoke2(autoLogTaskData);
                return Unit.INSTANCE;
            }

            public final void invoke2(AutoLogTaskData autoLogTaskData) {
                Intrinsics.checkNotNullParameter(autoLogTaskData, "it");
                LogZipPathData logZipPathData2 = linkedHashMap.get(Long.valueOf(autoLogTaskData.getTaskId()));
                if (logZipPathData2 != null) {
                    autoLogTaskData.setActionStepState(AutoLogActionStepState.CopyLogFile.INSTANCE.getValue());
                    autoLogTaskData.setLogZipPath(logZipPathData2.getZipFilePath());
                    autoLogTaskData.setDirFilePath(logZipPathData2.getDirFilePath());
                    autoLogTaskData.setLogUrl(logZipPathData2.getLogUrl());
                }
            }
        });
    }

    private final void saveLocalTaskWithSecondStep(SubmitUploadLogDetailsData detailsData) {
        MyLog.i("AutoLogReportManager", "第二步上传到文件服务完成后保存状态及相关数据");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (UploadLogData uploadLogData : detailsData.getDetails()) {
            long taskId = uploadLogData.getTaskId();
            linkedHashMap.put(Long.valueOf(taskId), uploadLogData);
            arrayList.add(Long.valueOf(taskId));
        }
        getAutoLogReportModel().updateLocalTask(arrayList, new Function1<AutoLogTaskData, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(AutoLogTaskData autoLogTaskData) {
                invoke2(autoLogTaskData);
                return Unit.INSTANCE;
            }

            public final void invoke2(AutoLogTaskData autoLogTaskData) {
                Intrinsics.checkNotNullParameter(autoLogTaskData, "it");
                UploadLogData uploadLogData2 = linkedHashMap.get(Long.valueOf(autoLogTaskData.getTaskId()));
                if (uploadLogData2 != null) {
                    autoLogTaskData.setActionStepState(AutoLogActionStepState.UploadLogFile.INSTANCE.getValue());
                    autoLogTaskData.setLogZipPath("");
                    autoLogTaskData.setDirFilePath("");
                    autoLogTaskData.setLogUrl(uploadLogData2.getLogUrl());
                }
            }
        });
    }

    private final void toUploadLogFile(final List<LogZipPathData> result, final Function1<? super SubmitUploadLogDetailsData, Unit> successBlock, final Function2<? super Integer, ? super String, Unit> errorBlock) throws JSONException {
        final String versionName = getMdmApp().getVersionName();
        final String str = Build.DISPLAY;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (result != null) {
            Iterator<T> it = result.iterator();
            while (it.hasNext()) {
                linkedHashMap.put(((LogZipPathData) it.next()).getZipFilePath(), null);
            }
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        if (result != null) {
            Iterator<T> it2 = result.iterator();
            while (it2.hasNext()) {
                INSTANCE.uploadLog((LogZipPathData) it2.next(), new Function1<LogZipPathData, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(LogZipPathData logZipPathData) {
                        invoke2(logZipPathData);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(LogZipPathData logZipPathData) {
                        Intrinsics.checkNotNullParameter(logZipPathData, "logZipPathData");
                        LinkedHashMap<String, LogZipPathData> linkedHashMap2 = linkedHashMap;
                        Ref.IntRef intRef3 = intRef2;
                        List<LogZipPathData> list = result;
                        Function1<SubmitUploadLogDetailsData, Unit> function1 = successBlock;
                        String str2 = versionName;
                        String str3 = str;
                        synchronized (linkedHashMap2) {
                            intRef3.element++;
                            linkedHashMap2.put(logZipPathData.getZipFilePath(), logZipPathData);
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            for (Map.Entry<String, LogZipPathData> entry : linkedHashMap2.entrySet()) {
                                if (entry.getValue() != null) {
                                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                                }
                            }
                            if (linkedHashMap3.size() == list.size()) {
                                ArrayList arrayList = new ArrayList();
                                for (LogZipPathData logZipPathData2 : linkedHashMap3.values()) {
                                    if (logZipPathData2 != null) {
                                        String logUrl = logZipPathData2.getLogUrl();
                                        if (logUrl == null) {
                                            logUrl = "";
                                        }
                                        arrayList.add(new UploadLogData(logUrl, logZipPathData2.getTaskId(), str2, str3));
                                    }
                                }
                                function1.invoke(new SubmitUploadLogDetailsData(arrayList));
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }, new Function2<Integer, String, Unit>() {
                    {
                        super(2);
                    }

                    @Override
                    public Unit invoke(Integer num, String str2) {
                        invoke(num.intValue(), str2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i, String str2) {
                        LinkedHashMap<String, LogZipPathData> linkedHashMap2 = linkedHashMap;
                        Ref.IntRef intRef3 = intRef;
                        Ref.IntRef intRef4 = intRef2;
                        List<LogZipPathData> list = result;
                        Function2<Integer, String, Unit> function2 = errorBlock;
                        synchronized (linkedHashMap2) {
                            intRef3.element++;
                            if (intRef3.element + intRef4.element == list.size()) {
                                MyLog.e("AutoLogReportManager", "自动上报日志，上传日志文件失败");
                                if (function2 != null) {
                                    function2.invoke(Integer.valueOf(i), str2);
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                });
            }
        }
    }

    static void toUploadLogFile$default(AutoLogReportManager autoLogReportManager, List list, Function1 function1, Function2 function2, int i, Object obj) throws JSONException {
        if ((i & 4) != 0) {
            function2 = null;
        }
        autoLogReportManager.toUploadLogFile(list, function1, function2);
    }

    private final void uploadLog(final LogZipPathData logZipPathData, final Function1<? super LogZipPathData, Unit> successBlock, final Function2<? super Integer, ? super String, Unit> errorBlock) throws JSONException {
        MyLog.i("AutoLogReportManager", "任务：" + logZipPathData.getTaskId() + "，自动上传日志开始调用文件服务上传日志");
        UploadHelper.uploadFileLogService(logZipPathData.getZipFilePath(), new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                MyLog.i("AutoLogReportManager", "任务：" + logZipPathData.getTaskId() + "，自动上传日志文件失败，errorCode：" + errorCode + "，errorMsg：" + errorMsg);
                Function2<Integer, String, Unit> function2 = errorBlock;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(errorCode), errorMsg);
                }
            }

            @Override
            public void onNext(String result) {
                MyLog.i("AutoLogReportManager", "任务：" + logZipPathData.getTaskId() + "，自动上传日志文件完成，url = " + result + "，准备删除压缩包：" + logZipPathData.getZipFilePath());
                XHFileUtil.deleteFile(logZipPathData.getZipFilePath());
                logZipPathData.setLogUrl(result);
                successBlock.invoke(logZipPathData);
            }
        });
    }

    static void uploadLog$default(AutoLogReportManager autoLogReportManager, LogZipPathData logZipPathData, Function1 function1, Function2 function2, int i, Object obj) throws JSONException {
        if ((i & 4) != 0) {
            function2 = null;
        }
        autoLogReportManager.uploadLog(logZipPathData, function1, function2);
    }

    public final void checkLocalTaskWithAutoLogReportAsync() {
        MyLog.i("AutoLogReportManager", "自动上传日志开始，检测本地是否有需要上传的日志任务");
        LauncherSPUtil.setCheckAutoLogUploadTime();
        getAutoLogReportModel().checkLocalReceiveTaskState().subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<Boolean>() {
            @Override
            public void onNext(Object obj) {
                onNext(((Boolean) obj).booleanValue());
            }

            public void onNext(boolean result) {
                super.onNext((AnonymousClass1) Boolean.valueOf(result));
                if (result) {
                    AutoLogReportManager.INSTANCE.checkRemoteLogTask(AutoLogReportManager.taskFinallyAction);
                } else {
                    AutoLogReportManager.INSTANCE.checkLocalLogTask(AutoLogReportManager.taskFinallyAction);
                }
            }
        });
    }

    public final void dealWithAutoLogReportAsync() {
        MyLog.i("AutoLogReportManager", "自动上传日志开始，调用接口获取需要上传日志目录数据");
        getAutoLogReportModel().saveLocalReceiveTaskState();
        checkRemoteLogTask(taskFinallyAction);
    }
}
