package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.v2.utils.DateTimeUtils;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120*2\u0006\u0010,\u001a\u00020\u000bH\u0002J\u0006\u0010-\u001a\u00020.J\u0006\u0010/\u001a\u00020.J\u001e\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u001dR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0016R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\tR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u001e\u0010!\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u000fR\u001c\u0010$\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\tR#\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120*0\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\t¨\u00064"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/PersonAppUseTimeViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "appendTimeBean", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity;", "getAppendTimeBean", "()Landroidx/lifecycle/MutableLiveData;", "classId", "", "getClassId", "()Ljava/lang/Long;", "setClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "className", "", "getClassName", "()Ljava/lang/String;", "setClassName", "(Ljava/lang/String;)V", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "packageName", "getPackageName", "setPackageName", "refresh", "", "getRefresh", "title", "getTitle", "userId", "getUserId", "setUserId", "userName", "getUserName", "setUserName", "userTimeBean", "getUserTimeBean", "weekData", "", "getWeekData", "startTime", "loadTitle", "", "requestData", "requestDataByWeek", "start", "end", "isRefresh", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonAppUseTimeViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<StudentControlInfoEntity> appendTimeBean;
    private Long classId;
    private String className;
    private final ControlRepository controlRepository;
    private String packageName;
    private final MutableLiveData<Boolean> refresh;
    private final MutableLiveData<String> title;
    private Long userId;
    private String userName;
    private final MutableLiveData<StudentControlInfoEntity> userTimeBean;
    private final MutableLiveData<Map<String, String>> weekData;

    public PersonAppUseTimeViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.controlRepository = new ControlRepository();
        this.title = new MutableLiveData<>();
        this.userTimeBean = new MutableLiveData<>();
        this.appendTimeBean = new MutableLiveData<>();
        this.weekData = new MutableLiveData<>();
        this.refresh = new MutableLiveData<>();
    }

    private final Map<String, String> getWeekData(long startTime) {
        return startTime > System.currentTimeMillis() ? new LinkedHashMap() : DateTimeUtils.INSTANCE.getWeekDataInfo(startTime);
    }

    private static final void m876requestDataByWeek$lambda0(PersonAppUseTimeViewModel personAppUseTimeViewModel) {
        Intrinsics.checkNotNullParameter(personAppUseTimeViewModel, "this$0");
        AbsViewModel.hideProgress$default(personAppUseTimeViewModel, 0L, 1, null);
        LiveDataExtKt.set(personAppUseTimeViewModel.refresh, false);
    }

    public final MutableLiveData<StudentControlInfoEntity> getAppendTimeBean() {
        return this.appendTimeBean;
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final String getClassName() {
        return this.className;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final MutableLiveData<Boolean> getRefresh() {
        return this.refresh;
    }

    public final MutableLiveData<String> getTitle() {
        return this.title;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final MutableLiveData<StudentControlInfoEntity> getUserTimeBean() {
        return this.userTimeBean;
    }

    public final MutableLiveData<Map<String, String>> getWeekData() {
        return this.weekData;
    }

    public final void loadTitle() {
        LiveDataExtKt.set(this.title, this.className + "  |  " + this.userName);
    }

    public final void requestData() {
        Pair<String, String> weekTimeFromTime = DateTimeUtils.INSTANCE.getWeekTimeFromTime(System.currentTimeMillis());
        requestDataByWeek(weekTimeFromTime.getFirst(), weekTimeFromTime.getSecond(), true);
    }

    public final void requestDataByWeek(String start, String end, final boolean isRefresh) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        showProgress("请求数据中");
        ControlRepository controlRepository = this.controlRepository;
        Long l = this.userId;
        controlRepository.requestStudentUseTimeDetail(l != null ? l.longValue() : 0L, start, end).doFinally(new Action() {
            @Override
            public final void run() {
                PersonAppUseTimeViewModel.m876requestDataByWeek$lambda0(this.f$0);
            }
        }).subscribe(new MyObserver<StudentControlInfoEntity>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(StudentControlInfoEntity result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                if (!isRefresh) {
                    LiveDataExtKt.set(this.getAppendTimeBean(), result);
                    return;
                }
                Long onLineTime = result.getOnLineTime();
                LiveDataExtKt.set(this.getWeekData(), this.getWeekData(onLineTime != null ? onLineTime.longValue() : 0L));
                LiveDataExtKt.set(this.getUserTimeBean(), result);
            }
        });
    }

    public final void setClassId(Long l) {
        this.classId = l;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setUserId(Long l) {
        this.userId = l;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }
}
