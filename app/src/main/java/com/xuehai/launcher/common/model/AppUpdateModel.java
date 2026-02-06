package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.AppConfig;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH&J\u001a\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H&J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0016\u0010\u0015\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J¥\u0001\u0010\u0018\u001a\u00020\u00032:\b\u0002\u0010\u0019\u001a4\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00030\u001a2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 2O\b\u0002\u0010!\u001aI\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00030\"H&J\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0011H&J´\u0001\u0010(\u001a\u00020\u000328\u0010\u0019\u001a4\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00030\u001a2!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00030)2M\u0010!\u001aI\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00030\"H&J\u009f\u0001\u0010+\u001a\u00020\u000328\u0010\u0019\u001a4\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00030\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 2M\u0010!\u001aI\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00030\"H&J¹\u0001\u0010,\u001a\u00020\u00032\u0012\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00110 2:\b\u0002\u0010\u0019\u001a4\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00030\u001a2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 2O\b\u0002\u0010!\u001aI\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00030\"H&J\u0016\u0010.\u001a\u00020\u00032\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H&¨\u00060"}, d2 = {"Lcom/xuehai/launcher/common/model/AppUpdateModel;", "", "downloadApp", "", "appUpdateTask", "Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;", "addToFirst", "", "getAppConfig", "Lcom/xuehai/launcher/common/data/entity/AppConfig;", "packageName", "", "getAppUpdateTask", "getAppUpdateTaskByType", "type", "", "getInstallPauseAppUpdateTask", "", "getUnFinishAppUpdateTask", "preDownloadApp", "saveAppUpdateTask", "saveAppUpdateTasks", "appUpdateTasks", "stopDownloadApp", "updateAllApps", "progress", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "message", "next", "Lkotlin/Function0;", "error", "Lkotlin/Function3;", "updateTask", "pkg", "updateAppTask", "appList", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "updateMDM", "Lkotlin/Function1;", "upgrade", "updateSelf", "updateSomeApps", "getApps", "updateUnFinishAppsWithoutSelf", "taskList", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AppUpdateModel {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void updateAllApps$default(AppUpdateModel appUpdateModel, Function2 function2, Function0 function0, Function3 function3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateAllApps");
            }
            if ((i & 1) != 0) {
                function2 = new Function2<Float, String, Unit>() {
                    @Override
                    public Unit invoke(Float f, String str) {
                        invoke(f.floatValue(), str);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(float f, String str) {
                    }
                };
            }
            if ((i & 2) != 0) {
                function0 = new Function0<Unit>() {
                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                    }
                };
            }
            if ((i & 4) != 0) {
                function3 = new Function3<AppUpdateTask, String, String, Unit>() {
                    @Override
                    public Unit invoke(AppUpdateTask appUpdateTask, String str, String str2) {
                        invoke2(appUpdateTask, str, str2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(AppUpdateTask appUpdateTask, String str, String str2) {
                        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
                        Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 2>");
                    }
                };
            }
            appUpdateModel.updateAllApps(function2, function0, function3);
        }

        public static void updateSomeApps$default(AppUpdateModel appUpdateModel, Function0 function0, Function2 function2, Function0 function02, Function3 function3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSomeApps");
            }
            if ((i & 2) != 0) {
                function2 = new Function2<Float, String, Unit>() {
                    @Override
                    public Unit invoke(Float f, String str) {
                        invoke(f.floatValue(), str);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(float f, String str) {
                    }
                };
            }
            if ((i & 4) != 0) {
                function02 = new Function0<Unit>() {
                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                    }
                };
            }
            if ((i & 8) != 0) {
                function3 = new Function3<AppUpdateTask, String, String, Unit>() {
                    @Override
                    public Unit invoke(AppUpdateTask appUpdateTask, String str, String str2) {
                        invoke2(appUpdateTask, str, str2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(AppUpdateTask appUpdateTask, String str, String str2) {
                        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
                        Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 2>");
                    }
                };
            }
            appUpdateModel.updateSomeApps(function0, function2, function02, function3);
        }
    }

    void downloadApp(AppUpdateTask appUpdateTask, boolean addToFirst);

    AppConfig getAppConfig(String packageName);

    AppUpdateTask getAppUpdateTask(String packageName);

    AppUpdateTask getAppUpdateTaskByType(String packageName, int type);

    List<AppUpdateTask> getInstallPauseAppUpdateTask();

    List<AppUpdateTask> getUnFinishAppUpdateTask();

    void preDownloadApp(AppUpdateTask appUpdateTask);

    void saveAppUpdateTask(AppUpdateTask appUpdateTask);

    void saveAppUpdateTasks(List<? extends AppUpdateTask> appUpdateTasks);

    void stopDownloadApp(AppUpdateTask appUpdateTask);

    void updateAllApps(Function2<? super Float, ? super String, Unit> progress, Function0<Unit> next, Function3<? super AppUpdateTask, ? super String, ? super String, Unit> error);

    List<AppUpdateTask> updateAppTask(List<? extends AppInfo> appList);

    void updateMDM(Function2<? super Float, ? super String, Unit> progress, Function1<? super Boolean, Unit> next, Function3<? super AppUpdateTask, ? super String, ? super String, Unit> error);

    void updateSelf(Function2<? super Float, ? super String, Unit> progress, Function0<Unit> next, Function3<? super AppUpdateTask, ? super String, ? super String, Unit> error);

    void updateSomeApps(Function0<? extends List<? extends AppInfo>> getApps, Function2<? super Float, ? super String, Unit> progress, Function0<Unit> next, Function3<? super AppUpdateTask, ? super String, ? super String, Unit> error);

    void updateUnFinishAppsWithoutSelf(List<? extends AppUpdateTask> taskList);
}
