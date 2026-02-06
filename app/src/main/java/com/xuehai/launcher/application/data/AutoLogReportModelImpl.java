package com.xuehai.launcher.application.data;

import android.database.SQLException;
import com.xh.xhcore.common.util.JsonUtil;
import com.xuehai.launcher.common.constants.AutoLogActionStepState;
import com.xuehai.launcher.common.data.entity.AutoLogReportEntity;
import com.xuehai.launcher.common.data.entity.AutoLogTaskData;
import com.xuehai.launcher.common.data.entity.SubmitUploadLogDetailsData;
import com.xuehai.launcher.common.data.entity.UploadLogData;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.model.AutoLogReportModel;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0016J\u0014\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00140\u000fH\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000fH\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J,\u0010\u001f\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00120!H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/application/data/AutoLogReportModelImpl;", "Lcom/xuehai/launcher/common/model/AutoLogReportModel;", "()V", "localDataSource", "Lcom/xuehai/launcher/application/data/AutoLogReportLocalDataSourceImpl;", "getLocalDataSource", "()Lcom/xuehai/launcher/application/data/AutoLogReportLocalDataSourceImpl;", "localDataSource$delegate", "Lkotlin/Lazy;", "remoteDataSource", "Lcom/xuehai/launcher/application/data/AutoLogReportRemoteDataSourceImpl;", "getRemoteDataSource", "()Lcom/xuehai/launcher/application/data/AutoLogReportRemoteDataSourceImpl;", "remoteDataSource$delegate", "checkLocalReceiveTaskState", "Lio/reactivex/Observable;", "", "deleteLocalTask", "", "taskIds", "", "", "getLocalAutoLogReportInfo", "Lcom/xuehai/launcher/common/data/entity/AutoLogTaskData;", "requestAutoLogReportInfo", "Lcom/xuehai/launcher/common/data/entity/AutoLogReportEntity;", "saveLocalReceiveTaskState", "submitAutoLogReportInfo", "", "bean", "Lcom/xuehai/launcher/common/data/entity/SubmitUploadLogDetailsData;", "updateLocalTask", "updateAction", "Lkotlin/Function1;", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AutoLogReportModelImpl implements AutoLogReportModel {
    private static final String TAG = "AutoLogReportModelImpl";

    private final Lazy localDataSource = LazyKt.lazy(new Function0<AutoLogReportLocalDataSourceImpl>() {
        @Override
        public final AutoLogReportLocalDataSourceImpl invoke() {
            return new AutoLogReportLocalDataSourceImpl();
        }
    });

    private final Lazy remoteDataSource = LazyKt.lazy(new Function0<AutoLogReportRemoteDataSourceImpl>() {
        @Override
        public final AutoLogReportRemoteDataSourceImpl invoke() {
            return new AutoLogReportRemoteDataSourceImpl();
        }
    });

    private static final Boolean m392checkLocalReceiveTaskState$lambda12(AutoLogReportModelImpl autoLogReportModelImpl) {
        Intrinsics.checkNotNullParameter(autoLogReportModelImpl, "this$0");
        List<AutoLogTaskData> autoLogReceiveTaskList = autoLogReportModelImpl.getLocalDataSource().getAutoLogReceiveTaskList();
        return Boolean.valueOf(!(autoLogReceiveTaskList == null || autoLogReceiveTaskList.isEmpty()));
    }

    private static final String m393deleteLocalTask$lambda6(AutoLogReportModelImpl autoLogReportModelImpl, List list) throws SQLException {
        Intrinsics.checkNotNullParameter(autoLogReportModelImpl, "this$0");
        autoLogReportModelImpl.getLocalDataSource().deleteAutoLogTask(list);
        return "";
    }

    private static final List m394getLocalAutoLogReportInfo$lambda5(AutoLogReportModelImpl autoLogReportModelImpl) {
        Intrinsics.checkNotNullParameter(autoLogReportModelImpl, "this$0");
        List<AutoLogTaskData> autoLogReportTaskList = autoLogReportModelImpl.getLocalDataSource().getAutoLogReportTaskList();
        return autoLogReportTaskList == null ? new ArrayList() : autoLogReportTaskList;
    }

    private final AutoLogReportLocalDataSourceImpl getLocalDataSource() {
        return (AutoLogReportLocalDataSourceImpl) this.localDataSource.getValue();
    }

    private final AutoLogReportRemoteDataSourceImpl getRemoteDataSource() {
        return (AutoLogReportRemoteDataSourceImpl) this.remoteDataSource.getValue();
    }

    private static final AutoLogReportEntity m398requestAutoLogReportInfo$lambda0(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        String responseBody = lResponse.getResponseBody();
        MyLog.i("AutoLogReportModelImpl", "获取设备的上传任务计划数据：" + responseBody);
        return (AutoLogReportEntity) JsonUtil.parseObject(responseBody, AutoLogReportEntity.class);
    }

    private static final AutoLogReportEntity m399requestAutoLogReportInfo$lambda1(AutoLogReportModelImpl autoLogReportModelImpl, AutoLogReportEntity autoLogReportEntity) throws SQLException {
        Intrinsics.checkNotNullParameter(autoLogReportModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(autoLogReportEntity, "it");
        autoLogReportModelImpl.getLocalDataSource().deleteReceiveTaskList();
        AutoLogReportLocalDataSourceImpl localDataSource = autoLogReportModelImpl.getLocalDataSource();
        List<AutoLogTaskData> tasks = autoLogReportEntity.getTasks();
        localDataSource.saveAutoLogReportTaskList(tasks != null ? CollectionsKt.toMutableList((Collection) tasks) : null);
        List<AutoLogTaskData> autoLogReportTaskList = autoLogReportModelImpl.getLocalDataSource().getAutoLogReportTaskList();
        List<AutoLogTaskData> list = autoLogReportTaskList;
        if (!(list == null || list.isEmpty())) {
            autoLogReportEntity.setTasks(autoLogReportTaskList);
        }
        return autoLogReportEntity;
    }

    private static final String m400saveLocalReceiveTaskState$lambda11(AutoLogReportModelImpl autoLogReportModelImpl) {
        Intrinsics.checkNotNullParameter(autoLogReportModelImpl, "this$0");
        List<AutoLogTaskData> autoLogReceiveTaskList = autoLogReportModelImpl.getLocalDataSource().getAutoLogReceiveTaskList();
        if (!(autoLogReceiveTaskList == null || autoLogReceiveTaskList.isEmpty())) {
            return "";
        }
        AutoLogTaskData autoLogTaskData = new AutoLogTaskData();
        autoLogTaskData.setTaskId(-999L);
        autoLogTaskData.setActionStepState(AutoLogActionStepState.ReceiverUploadState.INSTANCE.getValue());
        autoLogReportModelImpl.getLocalDataSource().saveAutoLogReportTask(autoLogTaskData);
        return "";
    }

    private static final String m401submitAutoLogReportInfo$lambda2(LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            return lResponse.getResponseBody();
        }
        throw new ResponseException(lResponse);
    }

    private static final String m402submitAutoLogReportInfo$lambda4(SubmitUploadLogDetailsData submitUploadLogDetailsData, AutoLogReportModelImpl autoLogReportModelImpl, String str) throws SQLException {
        Intrinsics.checkNotNullParameter(submitUploadLogDetailsData, "$bean");
        Intrinsics.checkNotNullParameter(autoLogReportModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = submitUploadLogDetailsData.getDetails().iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((UploadLogData) it.next()).getTaskId()));
        }
        autoLogReportModelImpl.getLocalDataSource().deleteAutoLogTask(arrayList);
        return str;
    }

    private static final String m403updateLocalTask$lambda9(AutoLogReportModelImpl autoLogReportModelImpl, List list, Function1 function1) {
        Intrinsics.checkNotNullParameter(autoLogReportModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(function1, "$updateAction");
        List<AutoLogTaskData> autoLogReportTaskList = autoLogReportModelImpl.getLocalDataSource().getAutoLogReportTaskList(list);
        if (autoLogReportTaskList == null) {
            return "";
        }
        for (AutoLogTaskData autoLogTaskData : autoLogReportTaskList) {
            Intrinsics.checkNotNullExpressionValue(autoLogTaskData, "it");
            function1.invoke(autoLogTaskData);
        }
        autoLogReportModelImpl.getLocalDataSource().updateAutoLogReportTask(CollectionsKt.toMutableList((Collection) autoLogReportTaskList));
        return "";
    }

    @Override
    public Observable<Boolean> checkLocalReceiveTaskState() {
        Observable<Boolean> observable = Single.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AutoLogReportModelImpl.m392checkLocalReceiveTaskState$lambda12(this.f$0);
            }
        }).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "fromCallable {\n         …\n        }.toObservable()");
        return observable;
    }

    @Override
    public void deleteLocalTask(final List<Long> taskIds) {
        Single.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AutoLogReportModelImpl.m393deleteLocalTask$lambda6(this.f$0, taskIds);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).toObservable().subscribe(new MyObserver(null, 1, null));
    }

    @Override
    public Observable<List<AutoLogTaskData>> getLocalAutoLogReportInfo() {
        Observable<List<AutoLogTaskData>> observable = Single.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AutoLogReportModelImpl.m394getLocalAutoLogReportInfo$lambda5(this.f$0);
            }
        }).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "fromCallable {\n         …\n        }.toObservable()");
        return observable;
    }

    @Override
    public Observable<AutoLogReportEntity> requestAutoLogReportInfo() {
        Observable<AutoLogReportEntity> map = getRemoteDataSource().getAutoLogReportInfo().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AutoLogReportModelImpl.m398requestAutoLogReportInfo$lambda0((LResponse) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AutoLogReportModelImpl.m399requestAutoLogReportInfo$lambda1(this.f$0, (AutoLogReportEntity) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.getAuto…\n            it\n        }");
        return map;
    }

    @Override
    public void saveLocalReceiveTaskState() {
        Single.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AutoLogReportModelImpl.m400saveLocalReceiveTaskState$lambda11(this.f$0);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).toObservable().subscribe(new MyObserver(null, 1, null));
    }

    @Override
    public Observable<String> submitAutoLogReportInfo(final SubmitUploadLogDetailsData bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        MyLog.i("AutoLogReportModelImpl", "上传设备日志详细信息数据：" + JsonUtil.toJsonString(bean));
        Observable<String> map = getRemoteDataSource().submitAutoLogReportInfo(bean).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AutoLogReportModelImpl.m401submitAutoLogReportInfo$lambda2((LResponse) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return AutoLogReportModelImpl.m402submitAutoLogReportInfo$lambda4(bean, this, (String) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "remoteDataSource.submitA…\n            it\n        }");
        return map;
    }

    @Override
    public void updateLocalTask(final List<Long> taskIds, final Function1<? super AutoLogTaskData, Unit> updateAction) {
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        Single.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AutoLogReportModelImpl.m403updateLocalTask$lambda9(this.f$0, taskIds, updateAction);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).toObservable().subscribe(new MyObserver(null, 1, null));
    }
}
