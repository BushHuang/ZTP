package com.xuehai.launcher.application.data;

import com.xuehai.launcher.common.data.entity.AutoLogTaskData;
import com.xuehai.launcher.common.data.entity.SubmitUploadLogDetailsData;
import com.xuehai.launcher.common.http.LResponse;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/application/data/AutoLogReportDataSource;", "", "Local", "Remote", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AutoLogReportDataSource {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006H&J\u0010\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006H&J \u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\nH&J\u0018\u0010\u000e\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010H&J\u0018\u0010\u0011\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010H&¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/application/data/AutoLogReportDataSource$Local;", "", "clearAllAutoLogTask", "", "deleteAutoLogTask", "taskIds", "", "", "deleteReceiveTaskList", "getAutoLogReceiveTaskList", "Lcom/xuehai/launcher/common/data/entity/AutoLogTaskData;", "getAutoLogReportTaskList", "saveAutoLogReportTask", "data", "saveAutoLogReportTaskList", "list", "", "updateAutoLogReportTask", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        void clearAllAutoLogTask();

        void deleteAutoLogTask(List<Long> taskIds);

        void deleteReceiveTaskList();

        List<AutoLogTaskData> getAutoLogReceiveTaskList();

        List<AutoLogTaskData> getAutoLogReportTaskList();

        List<AutoLogTaskData> getAutoLogReportTaskList(List<Long> taskIds);

        void saveAutoLogReportTask(AutoLogTaskData data);

        void saveAutoLogReportTaskList(List<AutoLogTaskData> list);

        void updateAutoLogReportTask(List<AutoLogTaskData> list);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/application/data/AutoLogReportDataSource$Remote;", "", "getAutoLogReportInfo", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "submitAutoLogReportInfo", "bean", "Lcom/xuehai/launcher/common/data/entity/SubmitUploadLogDetailsData;", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        Observable<LResponse> getAutoLogReportInfo();

        Observable<LResponse> submitAutoLogReportInfo(SubmitUploadLogDetailsData bean);
    }
}
