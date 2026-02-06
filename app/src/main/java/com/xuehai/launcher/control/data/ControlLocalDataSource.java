package com.xuehai.launcher.control.data;

import com.xh.xhcore.common.config.XmConfig;
import com.xh.xhcore.common.util.XmJsonUtil;
import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.data.ControlDataSource;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.ControlMode;
import com.xuehai.launcher.db.room.entities.ControlModeApp;
import com.xuehai.service.control.ControlService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014H\u0016J\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00150\u0014H\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0016J\"\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0016J\"\u0010 \u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0016J\u0016\u0010!\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u0016\u0010#\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0016¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/control/data/ControlLocalDataSource;", "Lcom/xuehai/launcher/data/db/BaseLocalDataSource;", "Lcom/xuehai/launcher/control/data/ControlDataSource$Local;", "()V", "deleteAllStudentControlModes", "", "deleteStuControlModeByModeId", "modeId", "", "getConfigKey", "", "schoolId", "userId", "getControlData", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid;", "getControlModeById", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "getForbiddenDetailV2", "getStuTrusteeshipControlMode", "getStudentAllModelApps", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/xuehai/launcher/db/room/entities/ControlModeApp;", "getStudentControlModes", "getStudentModelApps", "mode", "getStudentSelectedControlMode", "loadControlData", "queryAllModelApps", "queryStudentAllModes", "saveControlData", "controlData", "saveForbiddenDetailV2", "updateStudentModelApps", "list", "updateStudentModels", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlLocalDataSource extends BaseLocalDataSource implements ControlDataSource.Local {
    private final String getConfigKey(long schoolId, long userId) {
        return "control_key_" + schoolId + '_' + userId;
    }

    @Override
    public void deleteAllStudentControlModes() {
        controlModeDao().deleteAll();
    }

    @Override
    public void deleteStuControlModeByModeId(long modeId) {
        controlModeDao().deleteByModeId(modeId);
    }

    @Override
    public LongTimeAndNightForbid getControlData(long schoolId, long userId) {
        LongTimeAndNightForbid longTimeAndNightForbid = (LongTimeAndNightForbid) XmJsonUtil.parseJson(loadControlData(schoolId, userId), LongTimeAndNightForbid.class);
        MyLog.i("[Lc]::Control", "从本地文件中获取长期管控和夜禁控数据 : " + longTimeAndNightForbid);
        if (longTimeAndNightForbid != null) {
            return longTimeAndNightForbid;
        }
        MyLog.i("[Lc]::Control", "本地缓存长期管控和夜禁控数据为空,使用默认管控");
        LongTimeAndNightForbid longTimeAndNightForbid2 = new LongTimeAndNightForbid();
        longTimeAndNightForbid2.setCurfew(LongTimeAndNightForbid.NightForbid.getDefaultNightForbid());
        longTimeAndNightForbid2.setPeriods(LongTimeAndNightForbid.LongTime.getDefaultLongTime());
        return longTimeAndNightForbid2;
    }

    @Override
    public ControlMode getControlModeById(long modeId) {
        return controlModeDao().getControlModeById(modeId);
    }

    @Override
    public String getForbiddenDetailV2(long userId, long modeId) {
        try {
            return XmConfig.getControlConfig().getProperty("control_key_v2_" + userId + '_' + modeId);
        } catch (Throwable unused) {
            return (String) null;
        }
    }

    @Override
    public ControlMode getStuTrusteeshipControlMode() {
        return controlModeDao().getTrusteeshipMode();
    }

    @Override
    public Flow<List<ControlModeApp>> getStudentAllModelApps() {
        return controlModeDao().getAllModeApps();
    }

    @Override
    public Flow<List<ControlMode>> getStudentControlModes() {
        return FlowKt.flowOn(controlModeDao().getAllModes(), ThreadPlugins.INSTANCE.getIoDispatcher());
    }

    @Override
    public List<ControlModeApp> getStudentModelApps(ControlMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return controlModeDao().getModeApps(mode.getModeId());
    }

    @Override
    public ControlMode getStudentSelectedControlMode() {
        return controlModeDao().getSelectedMode();
    }

    @Override
    public String loadControlData(long schoolId, long userId) {
        MyLog.w("[Lc]::Control", "loadControlData");
        try {
            String property = XmConfig.getControlConfig().getProperty(getConfigKey(schoolId, userId));
            MyLog.w("[Lc]::Control", "loadControlData result=" + property + ",key=" + getConfigKey(schoolId, userId));
            return property;
        } catch (Throwable unused) {
            MyLog.w("[Lc]::Control", "loadControlData null");
            return (String) null;
        }
    }

    @Override
    public List<ControlModeApp> queryAllModelApps() {
        return controlModeDao().queryModeApps();
    }

    @Override
    public List<ControlMode> queryStudentAllModes() {
        return controlModeDao().queryAllModes();
    }

    @Override
    public void saveControlData(long schoolId, long userId, String controlData) {
        XmConfig.getControlConfig().setProperty(getConfigKey(schoolId, userId), controlData);
        ControlService.syncControlData(schoolId, userId);
    }

    @Override
    public void saveForbiddenDetailV2(long userId, long modeId, String controlData) {
        try {
            XmConfig.getControlConfig().setProperty("control_key_v2_" + userId + '_' + modeId, controlData);
        } catch (Throwable unused) {
        }
    }

    @Override
    public void updateStudentModelApps(List<ControlModeApp> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        controlModeDao().updateModeApps(list);
    }

    @Override
    public void updateStudentModels(List<ControlMode> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        controlModeDao().updateControlModes(list);
    }
}
