package com.xuehai.launcher.common.model;

import android.content.Context;
import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.db.room.entities.ControlMode;
import com.xuehai.launcher.db.room.entities.ControlModeApp;
import com.xuehai.service.control.ControlDialog;
import com.xuehai.service.control.SceneInfo;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlinx.coroutines.flow.Flow;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\b\u0010\t\u001a\u00020\nH&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007H&J\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\fH&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0012H&J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\fH&J\u0012\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u0003H&J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001b\u001a\u00020\u0003H&J\u0014\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0007H&J\u0014\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001f0\u0007H&J\u0018\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\u0010#\u001a\u0004\u0018\u00010\u0012H&J\u0014\u0010$\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\u0012\u0010'\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010)H&J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020 0\u001fH&J\b\u0010+\u001a\u00020\nH&J\u001c\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001f0-2\u0006\u0010.\u001a\u00020\fH&J0\u0010/\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f000\u00072\b\b\u0002\u00101\u001a\u00020\u0003H&J\u001a\u00102\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00122\b\b\u0002\u00103\u001a\u00020\u0003H&J\b\u00104\u001a\u00020\nH&J\u0010\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007H&J\b\u00106\u001a\u00020\nH&¨\u00067"}, d2 = {"Lcom/xuehai/launcher/common/model/ControlModel;", "", "checkInControl", "", "packageName", "", "controlModeDetail", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid;", "deleteAllStudentControlModes", "", "evaluateTipsControlMode", "", "getControlDialog", "Lcom/xuehai/service/control/ControlDialog;", "context", "Landroid/content/Context;", "getControlModeById", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "modeId", "getDeletedControlMode", "getLocalSceneControlDetail", "Lcom/xuehai/service/control/SceneInfo;", "getLongTime", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid$LongTime;", "curTimeMillis", "getLongTimeAndNightForbid", "ignoreCache", "getNightForbid", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid$NightForbid;", "getStudentAllModelApps", "", "Lcom/xuehai/launcher/db/room/entities/ControlModeApp;", "getStudentControlModes", "getStudentModelApps", "mode", "getStudentSelectedControlMode", "isCurQwMode", "isUnderSchoolControl", "parseSysShieldData", "jsonObject", "Lorg/json/JSONObject;", "queryAllModelApps", "quitControl", "reqSceneControlDetail", "Lio/reactivex/Observable;", "userId", "reqStudentControlModes", "Lkotlin/Pair;", "ignoreError", "selectedStudentControlMode", "ignoreBeforeToLocalIfNone", "startControlMode", "studentControlModeFlow", "updateUserEyeShieldInfo", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ControlModel {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static LongTimeAndNightForbid.LongTime getLongTime$default(ControlModel controlModel, String str, long j, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLongTime");
            }
            if ((i & 2) != 0) {
                j = System.currentTimeMillis();
            }
            return controlModel.getLongTime(str, j);
        }

        public static LongTimeAndNightForbid getLongTimeAndNightForbid$default(ControlModel controlModel, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLongTimeAndNightForbid");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            return controlModel.getLongTimeAndNightForbid(z);
        }

        public static LongTimeAndNightForbid.NightForbid getNightForbid$default(ControlModel controlModel, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNightForbid");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            return controlModel.getNightForbid(z);
        }

        public static ControlMode getStudentSelectedControlMode$default(ControlModel controlModel, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStudentSelectedControlMode");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            return controlModel.getStudentSelectedControlMode(z);
        }

        public static Flow reqStudentControlModes$default(ControlModel controlModel, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqStudentControlModes");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            return controlModel.reqStudentControlModes(z);
        }

        public static boolean selectedStudentControlMode$default(ControlModel controlModel, ControlMode controlMode, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectedStudentControlMode");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return controlModel.selectedStudentControlMode(controlMode, z);
        }
    }

    boolean checkInControl(String packageName);

    Flow<LongTimeAndNightForbid> controlModeDetail();

    void deleteAllStudentControlModes();

    Flow<Long> evaluateTipsControlMode();

    ControlDialog getControlDialog(Context context, String packageName);

    ControlMode getControlModeById(long modeId);

    ControlMode getDeletedControlMode();

    SceneInfo getLocalSceneControlDetail(String packageName);

    LongTimeAndNightForbid.LongTime getLongTime(String packageName, long curTimeMillis);

    LongTimeAndNightForbid getLongTimeAndNightForbid(boolean ignoreCache);

    LongTimeAndNightForbid.NightForbid getNightForbid(boolean ignoreCache);

    Flow<List<ControlModeApp>> getStudentAllModelApps();

    Flow<List<ControlMode>> getStudentControlModes();

    List<ControlModeApp> getStudentModelApps(ControlMode mode);

    ControlMode getStudentSelectedControlMode(boolean ignoreCache);

    boolean isCurQwMode();

    boolean isUnderSchoolControl();

    void parseSysShieldData(JSONObject jsonObject);

    List<ControlModeApp> queryAllModelApps();

    void quitControl();

    Observable<List<SceneInfo>> reqSceneControlDetail(long userId);

    Flow<Pair<List<ControlMode>, List<ControlModeApp>>> reqStudentControlModes(boolean ignoreError);

    boolean selectedStudentControlMode(ControlMode mode, boolean ignoreBeforeToLocalIfNone);

    void startControlMode();

    Flow<ControlMode> studentControlModeFlow();

    void updateUserEyeShieldInfo();
}
