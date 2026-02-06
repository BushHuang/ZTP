package com.xuehai.launcher.control.data;

import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.common.data.entity.PeriodConfig;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.entity.ControlSwitchRequest;
import com.xuehai.launcher.db.room.entities.ControlMode;
import com.xuehai.launcher.db.room.entities.ControlModeApp;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/control/data/ControlDataSource;", "", "Local", "Remote", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ControlDataSource {

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H&J\n\u0010\u000f\u001a\u0004\u0018\u00010\fH&J\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011H&J\u0014\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00120\u0011H&J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\fH&J\n\u0010\u0017\u001a\u0004\u0018\u00010\fH&J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H&J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H&J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0012H&J\"\u0010\u001b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH&J\"\u0010\u001d\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH&J\u0016\u0010\u001e\u001a\u00020\u00032\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H&J\u0016\u0010 \u001a\u00020\u00032\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u0012H&¨\u0006!"}, d2 = {"Lcom/xuehai/launcher/control/data/ControlDataSource$Local;", "", "deleteAllStudentControlModes", "", "deleteStuControlModeByModeId", "modeId", "", "getControlData", "Lcom/xuehai/launcher/common/data/entity/LongTimeAndNightForbid;", "schoolId", "userId", "getControlModeById", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "getForbiddenDetailV2", "", "getStuTrusteeshipControlMode", "getStudentAllModelApps", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/xuehai/launcher/db/room/entities/ControlModeApp;", "getStudentControlModes", "getStudentModelApps", "mode", "getStudentSelectedControlMode", "loadControlData", "queryAllModelApps", "queryStudentAllModes", "saveControlData", "controlData", "saveForbiddenDetailV2", "updateStudentModelApps", "list", "updateStudentModels", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        void deleteAllStudentControlModes();

        void deleteStuControlModeByModeId(long modeId);

        LongTimeAndNightForbid getControlData(long schoolId, long userId);

        ControlMode getControlModeById(long modeId);

        String getForbiddenDetailV2(long userId, long modeId);

        ControlMode getStuTrusteeshipControlMode();

        Flow<List<ControlModeApp>> getStudentAllModelApps();

        Flow<List<ControlMode>> getStudentControlModes();

        List<ControlModeApp> getStudentModelApps(ControlMode mode);

        ControlMode getStudentSelectedControlMode();

        String loadControlData(long schoolId, long userId);

        List<ControlModeApp> queryAllModelApps();

        List<ControlMode> queryStudentAllModes();

        void saveControlData(long schoolId, long userId, String controlData);

        void saveForbiddenDetailV2(long userId, long modeId, String controlData);

        void updateStudentModelApps(List<ControlModeApp> list);

        void updateStudentModels(List<ControlMode> list);
    }

    @Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H&J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H&J'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\u0013J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH&J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH&J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001fH&J&\u0010\"\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0%H&J\u0016\u0010&\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0%H&J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u001e\u0010(\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0%H&J&\u0010)\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0%H&J\u0010\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0006H&J\u0018\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H&J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010,\u001a\u00020\u0006H&J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u00101\u001a\u00020\u0006H&J\u0010\u00102\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0006H&J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0011\u00105\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u00106J*\u00107\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u00108\u001a\u00020\b2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010:H&J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010<\u001a\u00020=2\u0006\u0010\u0005\u001a\u00020\u0006H&J5\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u00101\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u001f2\b\u0010@\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0002\u0010AJ\u001e\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&JK\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010D\u001a\u0004\u0018\u00010\b2\b\u0010E\u001a\u0004\u0018\u00010\b2\u0006\u0010F\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\u001fH&¢\u0006\u0002\u0010HJ\u000e\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010J\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0006H&J\u001e\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u00101\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&J)\u0010L\u001a\u00020\u00042\u000e\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060N2\u0006\u0010<\u001a\u00020=H¦@ø\u0001\u0000¢\u0006\u0002\u0010OJE\u0010P\u001a\u00020\u00042\b\u0010Q\u001a\u0004\u0018\u00010\u001f2\u000e\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060N2\b\u0010R\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010S\u001a\b\u0012\u0004\u0012\u00020U0TH¦@ø\u0001\u0000¢\u0006\u0002\u0010VJ&\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u00101\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\bH&J-\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u00010\u00062\u0006\u0010[\u001a\u00020\u001fH&¢\u0006\u0002\u0010\\J&\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H&J.\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010_\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u0010?\u001a\u00020=H&J&\u0010`\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010a\u001a\u00020b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0%H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006c"}, d2 = {"Lcom/xuehai/launcher/control/data/ControlDataSource$Remote;", "", "addAppPeriods", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "classId", "", "className", "", "packageName", "beginTime", "endTime", "changeAppControlStatusByPageName", "request", "Lcom/xuehai/launcher/data/entity/ControlSwitchRequest;", "deleteAppPeriods", "id", "version", "getAppDetailsControlInfo", "(Ljava/lang/Long;Ljava/lang/String;)Lio/reactivex/Observable;", "getAppListControlInfo", "(Ljava/lang/Long;)Lio/reactivex/Observable;", "modifyCurfewTime", "classEntity", "Lcom/xuehai/launcher/common/data/entity/ClassEntity;", "curfewBean", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$CurfewBean;", "modifyPeriodsStatus", "periodsBean", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$PeriodsBean;", "needCheck", "", "modifyTeaControlModel", "planId", "reqAppPeriods", "", "callback", "Lcom/zaze/utils/ZCallback;", "reqControlApps", "reqControlPolicy", "reqCurfews", "reqForbidSwitches", "switchType", "reqForbiddenDetail", "userId", "reqForbiddenDetailV2", "modeId", "reqSceneControlDetail", "reqStuControlDetail", "studentId", "reqStudentControlModes", "reqTeaControlModelList", "reqTeaForbiddenDetail", "reqUserEyeShieldInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestAppControlRule", "method", "map", "", "requestChangeHolidayState", "autoCancel", "", "requestChangePersonControlState", "forceAll", "disableDuration", "(JLjava/lang/String;ILjava/lang/Long;)Lio/reactivex/Observable;", "requestCollapseUsageAppUsers", "requestControlRecordData", "strStudentId", "studentName", "page", "size", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lio/reactivex/Observable;", "requestControlRecordFilterData", "requestCurfewTimeDetail", "requestPersonAppControlDetail", "requestSchoolControlHolidayState", "classIds", "", "([Ljava/lang/Long;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestSchoolControlState", "switchMode", "disableUntil", "periods", "", "Lcom/xuehai/launcher/common/data/entity/PeriodConfig;", "(Ljava/lang/Integer;[Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestStudentUseTimeDetail", "startDate", "endDate", "requestUpdateCurfewsStateByClassId", "status", "(JLjava/lang/Long;I)Lio/reactivex/Observable;", "requestUpdateCurfewsTimeByClassId", "toggleStudentForceControlStatus", "operator", "updateForbidSwitches", "switch", "Lcom/xuehai/launcher/common/data/entity/ControlEntity$ForbiddenSwitch;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class DefaultImpls {
            public static Object requestSchoolControlState$default(Remote remote, Integer num, Long[] lArr, Long l, List list, Continuation continuation, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestSchoolControlState");
                }
                if ((i & 8) != 0) {
                    list = CollectionsKt.emptyList();
                }
                return remote.requestSchoolControlState(num, lArr, l, list, continuation);
            }
        }

        Observable<LResponse> addAppPeriods(long classId, String className, String packageName, long beginTime, long endTime);

        Observable<LResponse> changeAppControlStatusByPageName(ControlSwitchRequest request);

        Observable<LResponse> deleteAppPeriods(long id, long version);

        Observable<LResponse> getAppDetailsControlInfo(Long classId, String packageName);

        Observable<LResponse> getAppListControlInfo(Long classId);

        Observable<LResponse> modifyCurfewTime(ClassEntity classEntity, ControlEntity.CurfewBean curfewBean);

        Observable<LResponse> modifyPeriodsStatus(ControlEntity.PeriodsBean periodsBean, int needCheck);

        Observable<LResponse> modifyTeaControlModel(long classId, int planId);

        void reqAppPeriods(long classId, String packageName, ZCallback<String> callback);

        void reqControlApps(ZCallback<String> callback);

        Observable<LResponse> reqControlPolicy();

        void reqCurfews(long classId, ZCallback<String> callback);

        void reqForbidSwitches(long classId, int switchType, ZCallback<String> callback);

        LResponse reqForbiddenDetail(long userId);

        LResponse reqForbiddenDetailV2(long modeId, long userId);

        Observable<LResponse> reqSceneControlDetail(long userId);

        Observable<LResponse> reqStuControlDetail(long studentId);

        LResponse reqStudentControlModes(long userId);

        Observable<LResponse> reqTeaControlModelList(long classId);

        Observable<LResponse> reqTeaForbiddenDetail(long classId);

        Object reqUserEyeShieldInfo(Continuation<? super LResponse> continuation);

        Observable<LResponse> requestAppControlRule(String method, Map<String, ? extends Object> map);

        Observable<LResponse> requestChangeHolidayState(boolean autoCancel, long classId);

        Observable<LResponse> requestChangePersonControlState(long studentId, String packageName, int forceAll, Long disableDuration);

        Observable<LResponse> requestCollapseUsageAppUsers(long classId, String packageName);

        Observable<LResponse> requestControlRecordData(Long classId, String packageName, String strStudentId, String studentName, int page, int size);

        Observable<LResponse> requestControlRecordFilterData();

        LResponse requestCurfewTimeDetail(long userId);

        Observable<LResponse> requestPersonAppControlDetail(long studentId, String packageName);

        Object requestSchoolControlHolidayState(Long[] lArr, boolean z, Continuation<? super LResponse> continuation);

        Object requestSchoolControlState(Integer num, Long[] lArr, Long l, List<PeriodConfig> list, Continuation<? super LResponse> continuation);

        Observable<LResponse> requestStudentUseTimeDetail(long studentId, String startDate, String endDate);

        Observable<LResponse> requestUpdateCurfewsStateByClassId(long classId, Long disableUntil, int status);

        Observable<LResponse> requestUpdateCurfewsTimeByClassId(long classId, long beginTime, long endTime);

        Observable<LResponse> toggleStudentForceControlStatus(String packageName, long operator, long studentId, boolean forceAll);

        void updateForbidSwitches(ClassEntity classEntity, ControlEntity.ForbiddenSwitch forbiddenSwitch, ZCallback<String> callback);
    }
}
