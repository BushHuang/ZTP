package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.AutoLogReportEntity;
import com.xuehai.launcher.common.data.entity.AutoLogTaskData;
import com.xuehai.launcher.common.data.entity.SubmitUploadLogDetailsData;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u0003H&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H&J\b\u0010\u000e\u001a\u00020\u0006H&J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J,\u0010\u0013\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0015H&¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/common/model/AutoLogReportModel;", "", "checkLocalReceiveTaskState", "Lio/reactivex/Observable;", "", "deleteLocalTask", "", "taskIds", "", "", "getLocalAutoLogReportInfo", "Lcom/xuehai/launcher/common/data/entity/AutoLogTaskData;", "requestAutoLogReportInfo", "Lcom/xuehai/launcher/common/data/entity/AutoLogReportEntity;", "saveLocalReceiveTaskState", "submitAutoLogReportInfo", "", "bean", "Lcom/xuehai/launcher/common/data/entity/SubmitUploadLogDetailsData;", "updateLocalTask", "updateAction", "Lkotlin/Function1;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AutoLogReportModel {
    Observable<Boolean> checkLocalReceiveTaskState();

    void deleteLocalTask(List<Long> taskIds);

    Observable<List<AutoLogTaskData>> getLocalAutoLogReportInfo();

    Observable<AutoLogReportEntity> requestAutoLogReportInfo();

    void saveLocalReceiveTaskState();

    Observable<String> submitAutoLogReportInfo(SubmitUploadLogDetailsData bean);

    void updateLocalTask(List<Long> taskIds, Function1<? super AutoLogTaskData, Unit> updateAction);
}
