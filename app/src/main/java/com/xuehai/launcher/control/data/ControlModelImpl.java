package com.xuehai.launcher.control.data;

import android.content.Context;
import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.CommonControlsManager;
import com.xuehai.launcher.db.room.entities.ControlMode;
import com.xuehai.launcher.db.room.entities.ControlModeApp;
import com.xuehai.service.control.ControlDialog;
import com.xuehai.service.control.SceneInfo;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nH\u0016J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000fH\u0016J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0006H\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u001e\u001a\u00020\u0006H\u0016J\u0014\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0\nH\u0016J\u0014\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\"0\nH\u0016J\u0018\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\u0010&\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010'\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u0006H\u0016J\b\u0010(\u001a\u00020\u0006H\u0016J\b\u0010)\u001a\u00020\u0006H\u0016J\u0012\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\b\u0010.\u001a\u00020\rH\u0016J\u001c\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\"002\u0006\u00101\u001a\u00020\u000fH\u0016J.\u00102\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"030\n2\u0006\u00104\u001a\u00020\u0006H\u0016J\u0018\u00105\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u0006H\u0016J\b\u00107\u001a\u00020\rH\u0016J\u0010\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\nH\u0016J\b\u00109\u001a\u00020\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/control/data/ControlModelImpl;", "Lcom/xuehai/launcher/common/model/ControlModel;", "()V", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "checkInControl", "", "packageName", "", "controlModeDetail", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid;", "deleteAllStudentControlModes", "", "evaluateTipsControlMode", "", "getControlDialog", "Lcom/xuehai/service/control/ControlDialog;", "context", "Landroid/content/Context;", "getControlModeById", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "modeId", "getDeletedControlMode", "getLocalSceneControlDetail", "Lcom/xuehai/service/control/SceneInfo;", "getLongTime", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid$LongTime;", "curTimeMillis", "getLongTimeAndNightForbid", "ignoreCache", "getNightForbid", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid$NightForbid;", "getStudentAllModelApps", "", "Lcom/xuehai/launcher/db/room/entities/ControlModeApp;", "getStudentControlModes", "getStudentModelApps", "mode", "getStudentSelectedControlMode", "isCurQwMode", "isUnderSchoolControl", "parseSysShieldData", "jsonObject", "Lorg/json/JSONObject;", "queryAllModelApps", "quitControl", "reqSceneControlDetail", "Lio/reactivex/Observable;", "userId", "reqStudentControlModes", "Lkotlin/Pair;", "ignoreError", "selectedStudentControlMode", "ignoreBeforeToLocalIfNone", "startControlMode", "studentControlModeFlow", "updateUserEyeShieldInfo", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlModelImpl implements ControlModel {
    private final ControlRepository controlRepository = new ControlRepository();

    @Override
    public boolean checkInControl(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.controlRepository.checkInControl(packageName);
    }

    @Override
    public Flow<LongTimeAndNightForbid> controlModeDetail() {
        return this.controlRepository.controlModeDetail();
    }

    @Override
    public void deleteAllStudentControlModes() {
        this.controlRepository.deleteAllStudentControlModes();
    }

    @Override
    public Flow<Long> evaluateTipsControlMode() {
        return this.controlRepository.evaluateTipsControlMode();
    }

    @Override
    public ControlDialog getControlDialog(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.controlRepository.getControlDialog(context, packageName);
    }

    @Override
    public ControlMode getControlModeById(long modeId) {
        return this.controlRepository.getControlModeById(modeId);
    }

    @Override
    public ControlMode getDeletedControlMode() {
        return this.controlRepository.getDeletedControlMode();
    }

    @Override
    public SceneInfo getLocalSceneControlDetail(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.controlRepository.getLocalSceneControlDetail(packageName);
    }

    @Override
    public LongTimeAndNightForbid.LongTime getLongTime(String packageName, long curTimeMillis) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.controlRepository.getLongTime(packageName, curTimeMillis);
    }

    @Override
    public LongTimeAndNightForbid getLongTimeAndNightForbid(boolean ignoreCache) {
        return this.controlRepository.getLongTimeAndNightForbid(ignoreCache);
    }

    @Override
    public LongTimeAndNightForbid.NightForbid getNightForbid(boolean ignoreCache) {
        return this.controlRepository.getNightForbid(ignoreCache);
    }

    @Override
    public Flow<List<ControlModeApp>> getStudentAllModelApps() {
        return this.controlRepository.getStudentAllModelApps();
    }

    @Override
    public Flow<List<ControlMode>> getStudentControlModes() {
        return this.controlRepository.getStudentControlModes();
    }

    @Override
    public List<ControlModeApp> getStudentModelApps(ControlMode mode) {
        return this.controlRepository.getStudentModelApps(mode);
    }

    @Override
    public ControlMode getStudentSelectedControlMode(boolean ignoreCache) {
        return this.controlRepository.getStudentSelectedControlMode(ignoreCache);
    }

    @Override
    public boolean isCurQwMode() {
        return CommonControlsManager.INSTANCE.isCurQWMode();
    }

    @Override
    public boolean isUnderSchoolControl() {
        return CommonControlsManager.isToBControlType() || CommonControlsManager.isLastToBControlType();
    }

    @Override
    public void parseSysShieldData(JSONObject jsonObject) throws Throwable {
        this.controlRepository.parseSysShieldData(jsonObject);
    }

    @Override
    public List<ControlModeApp> queryAllModelApps() {
        return this.controlRepository.queryAllModelApps();
    }

    @Override
    public void quitControl() {
        CommonControlsManager.INSTANCE.reset();
        selectedStudentControlMode(ControlMode.INSTANCE.getNONE(), true);
    }

    @Override
    public Observable<List<SceneInfo>> reqSceneControlDetail(long userId) {
        return this.controlRepository.reqSceneControlDetail(userId);
    }

    @Override
    public Flow<Pair<List<ControlMode>, List<ControlModeApp>>> reqStudentControlModes(boolean ignoreError) {
        return this.controlRepository.reqStudentControlModes(ignoreError);
    }

    @Override
    public boolean selectedStudentControlMode(ControlMode mode, boolean ignoreBeforeToLocalIfNone) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return this.controlRepository.selectedStudentControlMode(mode, ignoreBeforeToLocalIfNone);
    }

    @Override
    public void startControlMode() {
        MyLog.w("[Lc]::Control", "ControlModelImpl==>startControlMode");
        this.controlRepository.startControlMode();
    }

    @Override
    public Flow<ControlMode> studentControlModeFlow() {
        return this.controlRepository.studentControlModeFlow();
    }

    @Override
    public void updateUserEyeShieldInfo() {
        this.controlRepository.updateUserEyeShieldInfo();
    }
}
