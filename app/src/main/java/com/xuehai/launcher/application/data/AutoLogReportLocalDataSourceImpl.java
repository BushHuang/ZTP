package com.xuehai.launcher.application.data;

import android.database.SQLException;
import com.xuehai.greendao.AutoLogTaskDataDao;
import com.xuehai.launcher.application.data.AutoLogReportDataSource;
import com.xuehai.launcher.common.constants.AutoLogActionStepState;
import com.xuehai.launcher.common.data.entity.AutoLogTaskData;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.greendao.query.WhereCondition;

public class AutoLogReportLocalDataSourceImpl extends BaseLocalDataSource implements AutoLogReportDataSource.Local {
    private AutoLogTaskDataDao getTaskDataDao() {
        return getDaoSession().getAutoLogTaskDataDao();
    }

    @Override
    public void clearAllAutoLogTask() {
        getTaskDataDao().deleteAll();
    }

    @Override
    public void deleteAutoLogTask(List<Long> list) throws SQLException {
        if (list == null || list.isEmpty()) {
            return;
        }
        getTaskDataDao().queryBuilder().where(AutoLogTaskDataDao.Properties.TaskId.in(list), new WhereCondition[0]).buildDelete().executeDeleteWithoutDetachingEntities();
    }

    @Override
    public void deleteReceiveTaskList() throws SQLException {
        getTaskDataDao().queryBuilder().where(AutoLogTaskDataDao.Properties.TaskId.eq(-999), AutoLogTaskDataDao.Properties.ActionStepState.eq(Integer.valueOf(AutoLogActionStepState.ReceiverUploadState.INSTANCE.getValue()))).buildDelete().executeDeleteWithoutDetachingEntities();
    }

    @Override
    public List<AutoLogTaskData> getAutoLogReceiveTaskList() {
        return getTaskDataDao().queryBuilder().where(AutoLogTaskDataDao.Properties.TaskId.eq(-999), AutoLogTaskDataDao.Properties.ActionStepState.eq(Integer.valueOf(AutoLogActionStepState.ReceiverUploadState.INSTANCE.getValue()))).list();
    }

    @Override
    public List<AutoLogTaskData> getAutoLogReportTaskList() {
        return getTaskDataDao().queryBuilder().where(AutoLogTaskDataDao.Properties.TaskId.notEq(-999), AutoLogTaskDataDao.Properties.ActionStepState.notEq(Integer.valueOf(AutoLogActionStepState.ReceiverUploadState.INSTANCE.getValue()))).orderAsc(AutoLogTaskDataDao.Properties.TaskId).list();
    }

    @Override
    public List<AutoLogTaskData> getAutoLogReportTaskList(List<Long> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return getTaskDataDao().queryBuilder().where(AutoLogTaskDataDao.Properties.TaskId.in(list), new WhereCondition[0]).list();
    }

    @Override
    public void saveAutoLogReportTask(AutoLogTaskData autoLogTaskData) {
        if (autoLogTaskData != null) {
            getTaskDataDao().insertOrReplace(autoLogTaskData);
        }
    }

    @Override
    public void saveAutoLogReportTaskList(List<AutoLogTaskData> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        List<AutoLogTaskData> autoLogReportTaskList = getAutoLogReportTaskList();
        if (autoLogReportTaskList != null && !autoLogReportTaskList.isEmpty()) {
            for (AutoLogTaskData autoLogTaskData : autoLogReportTaskList) {
                map.put(Long.valueOf(autoLogTaskData.getTaskId()), autoLogTaskData);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (AutoLogTaskData autoLogTaskData2 : list) {
            AutoLogTaskData autoLogTaskData3 = (AutoLogTaskData) map.get(Long.valueOf(autoLogTaskData2.getTaskId()));
            if (autoLogTaskData3 != null) {
                autoLogTaskData3.setApps(autoLogTaskData2.getApps());
                arrayList.add(autoLogTaskData3);
            } else {
                arrayList.add(autoLogTaskData2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        getTaskDataDao().insertOrReplaceInTx(arrayList);
    }

    @Override
    public void updateAutoLogReportTask(List<AutoLogTaskData> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        List<AutoLogTaskData> autoLogReportTaskList = getAutoLogReportTaskList();
        if (autoLogReportTaskList != null && !autoLogReportTaskList.isEmpty()) {
            for (AutoLogTaskData autoLogTaskData : autoLogReportTaskList) {
                map.put(Long.valueOf(autoLogTaskData.getTaskId()), autoLogTaskData);
            }
        }
        for (AutoLogTaskData autoLogTaskData2 : list) {
            AutoLogTaskData autoLogTaskData3 = (AutoLogTaskData) map.get(Long.valueOf(autoLogTaskData2.getTaskId()));
            if (autoLogTaskData3 != null) {
                autoLogTaskData2.setId(autoLogTaskData3.getId());
            }
        }
        getTaskDataDao().insertOrReplaceInTx(list);
    }
}
