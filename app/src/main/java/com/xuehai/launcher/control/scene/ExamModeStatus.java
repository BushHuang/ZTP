package com.xuehai.launcher.control.scene;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.eyeshield.EyeShieldManager;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONException;

@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\tJ\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001c\u0010\u001b\u001a\u00020\u00122\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0014H\u0002J\u0018\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/control/scene/ExamModeStatus;", "", "()V", "ACTION_START_EXAM_MODE", "", "ACTION_STOP_EXAM_MODE", "DURATION", "MODE_NAME", "ONE_DAY", "", "PACKAGE_NAME", "mBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "mLooperTask", "com/xuehai/launcher/control/scene/ExamModeStatus$mLooperTask$1", "Lcom/xuehai/launcher/control/scene/ExamModeStatus$mLooperTask$1;", "nextExecuteTime", "checkExamControlStatus", "", "getAllAppsExamMode", "", "initExamModeStatus", "context", "Landroid/content/Context;", "postNextCheck", "delay", "registerExamModeBroadCast", "saveAllAppsExamMode", "map", "startExamMode", "packageName", "stopExamMode", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ExamModeStatus {
    public static final String ACTION_START_EXAM_MODE = "com.xh.zhitongyun.action.start_exam_mode";
    public static final String ACTION_STOP_EXAM_MODE = "com.xh.zhitongyun.action.stop_exam_mode";
    public static final String DURATION = "duration";
    public static final String MODE_NAME = "ExamMode";
    private static final long ONE_DAY = 86400000;
    public static final String PACKAGE_NAME = "packageName";
    private static long nextExecuteTime;
    public static final ExamModeStatus INSTANCE = new ExamModeStatus();
    private static final BroadcastReceiver mBroadcastReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) throws JSONException {
            String stringExtra;
            MyLog.d("[Lc]::Control", "收到考试模式广播：" + intent);
            if (!Intrinsics.areEqual("com.xh.zhitongyun.action.start_exam_mode", intent != null ? intent.getAction() : null)) {
                if (!Intrinsics.areEqual("com.xh.zhitongyun.action.stop_exam_mode", intent != null ? intent.getAction() : null) || (stringExtra = intent.getStringExtra("packageName")) == null) {
                    return;
                }
                ExamModeStatus.INSTANCE.stopExamMode(stringExtra);
                return;
            }
            String stringExtra2 = intent.getStringExtra("packageName");
            long jMin = Math.min(intent.getLongExtra("duration", 0L), TimeUnit.HOURS.toMillis(12L));
            if (stringExtra2 == null || jMin <= 0) {
                return;
            }
            ExamModeStatus.INSTANCE.startExamMode(stringExtra2, jMin);
            TaskPlugins.addLooperTask(ExamModeStatus.mLooperTask);
        }
    };
    private static final ExamModeStatus$mLooperTask$1 mLooperTask = new LooperTask() {
        @Override
        protected long calculateNextDelay() {
            return ExamModeStatus.nextExecuteTime - System.currentTimeMillis();
        }

        @Override
        public void run() throws JSONException {
            ExamModeStatus.INSTANCE.checkExamControlStatus();
        }
    };

    private ExamModeStatus() {
    }

    private final void checkExamControlStatus() throws JSONException {
        Map<String, Long> allAppsExamMode = getAllAppsExamMode();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, Long>> it = allAppsExamMode.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Long> next = it.next();
            if (next.getValue().longValue() > System.currentTimeMillis()) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        boolean z = !linkedHashMap.isEmpty();
        EyeShieldManager.setEyeShieldStop("ExamMode", z);
        MyLog.d("[Lc]::Control", "考试模式状态：" + z + " ， 考试模式列表：" + linkedHashMap);
        if (allAppsExamMode.size() != linkedHashMap.size()) {
            saveAllAppsExamMode(linkedHashMap);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + 86400000;
        for (Map.Entry<String, Long> entry : linkedHashMap.entrySet()) {
            if (entry.getValue().longValue() > jCurrentTimeMillis) {
                jCurrentTimeMillis = entry.getValue().longValue();
            }
        }
        postNextCheck(RangesKt.coerceAtLeast(jCurrentTimeMillis - System.currentTimeMillis(), TimeUnit.SECONDS.toMillis(1L)));
    }

    private final Map<String, Long> getAllAppsExamMode() {
        Map<String, Long> examMode = new ControlRepository().getExamMode();
        return examMode == null ? new HashMap() : examMode;
    }

    public static void postNextCheck$default(ExamModeStatus examModeStatus, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        examModeStatus.postNextCheck(j);
    }

    private final void registerExamModeBroadCast(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.xh.zhitongyun.action.start_exam_mode");
        intentFilter.addAction("com.xh.zhitongyun.action.stop_exam_mode");
        context.registerReceiver(mBroadcastReceiver, intentFilter);
    }

    private final void saveAllAppsExamMode(Map<String, Long> map) throws JSONException {
        new ControlRepository().saveExamMode(map);
    }

    private final void startExamMode(String packageName, long delay) throws JSONException {
        HashMap map = new HashMap(getAllAppsExamMode());
        map.put(packageName, Long.valueOf(System.currentTimeMillis() + delay));
        saveAllAppsExamMode(map);
        postNextCheck$default(this, 0L, 1, null);
    }

    private final void stopExamMode(String packageName) throws JSONException {
        HashMap map = new HashMap(getAllAppsExamMode());
        map.remove(packageName);
        saveAllAppsExamMode(map);
        postNextCheck$default(this, 0L, 1, null);
    }

    public final void initExamModeStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        registerExamModeBroadCast(context);
        postNextCheck$default(this, 0L, 1, null);
    }

    public final void postNextCheck(long delay) {
        MyLog.d("[Lc]::Control", "考试模式检查事件，delay = " + delay);
        nextExecuteTime = System.currentTimeMillis() + delay;
    }
}
