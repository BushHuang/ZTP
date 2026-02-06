package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import com.xuehai.launcher.common.model.ClassModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0018\u001a\u00020\u0019R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/StudentListViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "classId", "", "getClassId", "()Ljava/lang/Long;", "setClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "className", "", "getClassName", "()Ljava/lang/String;", "setClassName", "(Ljava/lang/String;)V", "studentData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "getStudentData", "()Landroidx/lifecycle/MutableLiveData;", "loadStudentInfo", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentListViewModel extends AbsAndroidViewModel {
    private Long classId;
    private String className;
    private final MutableLiveData<List<StudentSimpleInfo>> studentData;

    public StudentListViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.studentData = new MutableLiveData<>();
    }

    private static final void m894loadStudentInfo$lambda0(StudentListViewModel studentListViewModel) {
        Intrinsics.checkNotNullParameter(studentListViewModel, "this$0");
        AbsViewModel.hideProgress$default(studentListViewModel, 0L, 1, null);
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final String getClassName() {
        return this.className;
    }

    public final MutableLiveData<List<StudentSimpleInfo>> getStudentData() {
        return this.studentData;
    }

    public final void loadStudentInfo() {
        showProgress("请求学生列表");
        ClassModel classModel = ModelFactory.getClassModel();
        Long l = this.classId;
        classModel.reqStuClassList(l != null ? l.longValue() : 0L).doFinally(new Action() {
            @Override
            public final void run() {
                StudentListViewModel.m894loadStudentInfo$lambda0(this.f$0);
            }
        }).subscribe(new MyObserver<List<? extends StudentSimpleInfo>>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(StudentListViewModel.this.getStudentData(), null);
                LiveDataExtKt.set(StudentListViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(List<StudentSimpleInfo> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                LiveDataExtKt.set(StudentListViewModel.this.getStudentData(), result);
            }
        });
    }

    public final void setClassId(Long l) {
        this.classId = l;
    }

    public final void setClassName(String str) {
        this.className = str;
    }
}
