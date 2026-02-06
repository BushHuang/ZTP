package com.xh.module.taskrewardstu;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001Jw\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00030\b2:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H&¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/OnTaskRewardPlatformListener;", "", "checkLaunchApp", "", "packageName", "", "defAppName", "success", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "appName", "error", "Lkotlin/Function2;", "msg", "launchAiClassroomAPP", "classroomId", "launchQualityApp", "qualityType", "", "qualityId", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface OnTaskRewardPlatformListener {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void checkLaunchApp$default(OnTaskRewardPlatformListener onTaskRewardPlatformListener, String str, String str2, Function1 function1, Function2 function2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkLaunchApp");
            }
            if ((i & 8) != 0) {
                function2 = null;
            }
            onTaskRewardPlatformListener.checkLaunchApp(str, str2, function1, function2);
        }
    }

    void checkLaunchApp(String packageName, String defAppName, Function1<? super String, Unit> success, Function2<? super String, ? super String, Unit> error);

    void launchAiClassroomAPP(String classroomId);

    void launchQualityApp(int qualityType, String qualityId);
}
