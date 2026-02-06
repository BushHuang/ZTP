package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.common.data.entity.StudentControlListEntity;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.v2.utils.DateTimeUtils;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/ControlAppStudentsViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "studentUseTimeInfo", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity;", "getStudentUseTimeInfo", "()Landroidx/lifecycle/MutableLiveData;", "dealData", "", "result", "Lcom/xuehai/launcher/common/data/entity/StudentControlListEntity;", "tempPackageName", "", "requestStudentUseTime", "classId", "", "packageName", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlAppStudentsViewModel extends AbsAndroidViewModel {
    private final ControlRepository controlRepository;
    private final MutableLiveData<List<StudentControlInfoEntity>> studentUseTimeInfo;

    public ControlAppStudentsViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.controlRepository = new ControlRepository();
        this.studentUseTimeInfo = new MutableLiveData<>();
    }

    private final void dealData(StudentControlListEntity result, String tempPackageName) {
        long jMax;
        int screenWidth = (int) (getScreenWidth() * 0.5d);
        int dimen = getDimen(R.dimen.dp_6);
        List<StudentControlInfoEntity> students = result.getStudents();
        if (students != null) {
            jMax = 0;
            for (StudentControlInfoEntity studentControlInfoEntity : students) {
                List<StudentControlInfoEntity.UseTimeDTO> useTimeDtoList = studentControlInfoEntity.getUseTimeDtoList();
                if (useTimeDtoList != null) {
                    Iterator<T> it = useTimeDtoList.iterator();
                    while (it.hasNext()) {
                        List<StudentControlInfoEntity.UseTimeAppDto> useTimeAppDtoList = ((StudentControlInfoEntity.UseTimeDTO) it.next()).getUseTimeAppDtoList();
                        if (useTimeAppDtoList != null) {
                            for (StudentControlInfoEntity.UseTimeAppDto useTimeAppDto : useTimeAppDtoList) {
                                if (Intrinsics.areEqual(useTimeAppDto.getPackageName(), tempPackageName)) {
                                    studentControlInfoEntity.setUseTimeTotal(studentControlInfoEntity.getUseTimeTotal() + (useTimeAppDto.getUseTimeInMin() != null ? r11.intValue() : 0));
                                }
                            }
                        }
                    }
                }
                jMax = Math.max(jMax, studentControlInfoEntity.getUseTimeTotal());
            }
        } else {
            jMax = 0;
        }
        List<StudentControlInfoEntity> students2 = result.getStudents();
        if (students2 != null) {
            for (StudentControlInfoEntity studentControlInfoEntity2 : students2) {
                if (jMax == 0) {
                    studentControlInfoEntity2.setShowTimeWidth(Integer.valueOf(dimen));
                } else {
                    studentControlInfoEntity2.setShowTimeWidth(Integer.valueOf(Math.max((int) (((studentControlInfoEntity2.getUseTimeTotal() * 1.0f) / jMax) * screenWidth), dimen)));
                }
                studentControlInfoEntity2.setUseTimeTotalStr(DateTimeUtils.INSTANCE.getUserTimeText(studentControlInfoEntity2.getUseTimeTotal()));
            }
        }
    }

    private static final void m861requestStudentUseTime$lambda0(ControlAppStudentsViewModel controlAppStudentsViewModel) {
        Intrinsics.checkNotNullParameter(controlAppStudentsViewModel, "this$0");
        AbsViewModel.hideProgress$default(controlAppStudentsViewModel, 0L, 1, null);
        controlAppStudentsViewModel.getDragLoading().postValue(false);
    }

    public final MutableLiveData<List<StudentControlInfoEntity>> getStudentUseTimeInfo() {
        return this.studentUseTimeInfo;
    }

    public final void requestStudentUseTime(long classId, final String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        showProgress("加载数据中");
        getDragLoading().postValue(true);
        this.controlRepository.requestCollapseUsageAppUsers(classId, packageName).doFinally(new Action() {
            @Override
            public final void run() {
                ControlAppStudentsViewModel.m861requestStudentUseTime$lambda0(this.f$0);
            }
        }).subscribe(new MyObserver<StudentControlListEntity>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ControlAppStudentsViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(StudentControlListEntity result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                ControlAppStudentsViewModel.this.dealData(result, packageName);
                LiveDataExtKt.set(ControlAppStudentsViewModel.this.getStudentUseTimeInfo(), result.getStudents());
            }
        });
    }
}
