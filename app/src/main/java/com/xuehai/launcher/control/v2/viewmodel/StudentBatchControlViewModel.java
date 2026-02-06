package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.ControlStudentAuthResponse;
import com.xuehai.launcher.common.data.entity.StudentAuthDto;
import com.xuehai.launcher.common.ext.ToastExtKt;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.control.v2.data.StudentAuthResWarp;
import com.xuehai.launcher.control.v2.data.StudentAuthWarp;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J=\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000eH\u0002¢\u0006\u0002\u0010\u001bJ>\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e2\u0006\u0010 \u001a\u00020!H\u0002J<\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000e2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e2\b\b\u0002\u0010 \u001a\u00020!H\u0002J\u0010\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020!J\u001c\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u001f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eJ\u0010\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020/H\u0002R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u00060"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/StudentBatchControlViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "classId", "", "getClassId", "()Ljava/lang/Long;", "setClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "controlList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/control/v2/data/StudentAuthWarp;", "getControlList", "()Landroidx/lifecycle/MutableLiveData;", "disabledList", "getDisabledList", "temporaryDisabledList", "getTemporaryDisabledList", "bindChild", "id", "catalogs", "Lcom/xuehai/launcher/common/data/entity/StudentAuthDto;", "select", "(Ljava/lang/Long;Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "createTop", "catalog", "index", "", "supAll", "", "handleWarp", "stuAuthDto", "loadStudentInfo", "", "showLoading", "onBatchStudentAuthControl", "authStatus", "studentIds", "onReqError", "e", "", "onReqSuccess", "result", "Lcom/xuehai/launcher/control/v2/data/StudentAuthResWarp;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentBatchControlViewModel extends AbsAndroidViewModel {
    private Long classId;
    private final MutableLiveData<List<StudentAuthWarp>> controlList;
    private final MutableLiveData<List<StudentAuthWarp>> disabledList;
    private final MutableLiveData<List<StudentAuthWarp>> temporaryDisabledList;

    public StudentBatchControlViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.controlList = new MutableLiveData<>();
        this.disabledList = new MutableLiveData<>();
        this.temporaryDisabledList = new MutableLiveData<>();
    }

    private final List<StudentAuthWarp> bindChild(Long id, List<StudentAuthDto> catalogs, List<Long> select) {
        StudentAuthWarp studentAuthWarp;
        if (id == null || id.longValue() <= 0) {
            return null;
        }
        int i = -1;
        ArrayList arrayList = new ArrayList();
        for (StudentAuthDto studentAuthDto : catalogs) {
            if (Intrinsics.areEqual(studentAuthDto.getClassId(), id)) {
                i++;
                long jLongValue = id.longValue();
                String className = studentAuthDto.getClassName();
                if (className == null) {
                    className = "";
                }
                studentAuthWarp = new StudentAuthWarp(1, jLongValue, className, studentAuthDto, null, i, false, 0, 208, null);
                studentAuthWarp.setSelect(select != null ? select.contains(Long.valueOf(studentAuthWarp.getClassId())) : false);
            } else {
                studentAuthWarp = (StudentAuthWarp) null;
            }
            if (studentAuthWarp != null) {
                arrayList.add(studentAuthWarp);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((StudentAuthWarp) t).getSortIndex()), Long.valueOf(((StudentAuthWarp) t2).getSortIndex()));
            }
        });
    }

    private final StudentAuthWarp createTop(StudentAuthDto catalog, int index, List<StudentAuthDto> catalogs, List<Long> select, boolean supAll) {
        Long classId = catalog.getClassId();
        long jLongValue = classId != null ? classId.longValue() : 0L;
        List<StudentAuthWarp> listBindChild = bindChild(Long.valueOf(jLongValue), catalogs, select);
        String className = catalog.getClassName();
        if (className == null) {
            className = "";
        }
        StudentAuthWarp studentAuthWarp = new StudentAuthWarp(0, jLongValue, className, catalog, listBindChild, index, false, 0, 192, null);
        if (supAll) {
            studentAuthWarp.bindSelectWithChild();
        }
        return studentAuthWarp;
    }

    private final List<StudentAuthWarp> handleWarp(List<StudentAuthDto> stuAuthDto, List<Long> select, boolean supAll) {
        StudentAuthWarp studentAuthWarpCreateTop;
        if (stuAuthDto == null || stuAuthDto.isEmpty()) {
            return null;
        }
        int i = -1;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (StudentAuthDto studentAuthDto : stuAuthDto) {
            Long classId = studentAuthDto.getClassId();
            long jLongValue = classId != null ? classId.longValue() : 0L;
            if (jLongValue == 0 || arrayList.contains(Long.valueOf(jLongValue))) {
                studentAuthWarpCreateTop = (StudentAuthWarp) null;
            } else {
                arrayList.add(Long.valueOf(jLongValue));
                i++;
                studentAuthWarpCreateTop = createTop(studentAuthDto, i, stuAuthDto, select, supAll);
            }
            if (studentAuthWarpCreateTop != null) {
                arrayList2.add(studentAuthWarpCreateTop);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((StudentAuthWarp) t).getSortIndex()), Long.valueOf(((StudentAuthWarp) t2).getSortIndex()));
            }
        });
    }

    static List handleWarp$default(StudentBatchControlViewModel studentBatchControlViewModel, List list, List list2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return studentBatchControlViewModel.handleWarp(list, list2, z);
    }

    public static void loadStudentInfo$default(StudentBatchControlViewModel studentBatchControlViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        studentBatchControlViewModel.loadStudentInfo(z);
    }

    private static final StudentAuthResWarp m881loadStudentInfo$lambda0(StudentBatchControlViewModel studentBatchControlViewModel, ControlStudentAuthResponse controlStudentAuthResponse) {
        Intrinsics.checkNotNullParameter(studentBatchControlViewModel, "this$0");
        Intrinsics.checkNotNullParameter(controlStudentAuthResponse, "it");
        return new StudentAuthResWarp(handleWarp$default(studentBatchControlViewModel, controlStudentAuthResponse.getControlList(), null, false, 6, null), handleWarp$default(studentBatchControlViewModel, controlStudentAuthResponse.getDisabledList(), null, false, 6, null), handleWarp$default(studentBatchControlViewModel, controlStudentAuthResponse.getTemporaryDisabledList(), null, false, 6, null));
    }

    private static final void m882loadStudentInfo$lambda1(StudentBatchControlViewModel studentBatchControlViewModel) {
        Intrinsics.checkNotNullParameter(studentBatchControlViewModel, "this$0");
        studentBatchControlViewModel.getDragLoading().postValue(false);
        AbsViewModel.hideProgress$default(studentBatchControlViewModel, 0L, 1, null);
    }

    private static final void m883onBatchStudentAuthControl$lambda2(StudentBatchControlViewModel studentBatchControlViewModel) {
        Intrinsics.checkNotNullParameter(studentBatchControlViewModel, "this$0");
        studentBatchControlViewModel.getDragLoading().postValue(false);
        AbsViewModel.hideProgress$default(studentBatchControlViewModel, 0L, 1, null);
    }

    private final void onReqError(Throwable e) {
        LiveDataExtKt.set(this.disabledList, null);
        LiveDataExtKt.set(this.temporaryDisabledList, null);
        LiveDataExtKt.set(this.controlList, null);
        LiveDataExtKt.set(getShowMessage(), e.getMessage());
    }

    private final void onReqSuccess(StudentAuthResWarp result) {
        LiveDataExtKt.set(this.disabledList, result.getDisabledList());
        LiveDataExtKt.set(this.temporaryDisabledList, result.getTemporaryDisabledList());
        LiveDataExtKt.set(this.controlList, result.getControlList());
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final MutableLiveData<List<StudentAuthWarp>> getControlList() {
        return this.controlList;
    }

    public final MutableLiveData<List<StudentAuthWarp>> getDisabledList() {
        return this.disabledList;
    }

    public final MutableLiveData<List<StudentAuthWarp>> getTemporaryDisabledList() {
        return this.temporaryDisabledList;
    }

    public final void loadStudentInfo(boolean showLoading) {
        if (showLoading) {
            showProgress("请求学生列表");
        }
        ModelFactory.getClassModel().reqStuListBatchControl().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return StudentBatchControlViewModel.m881loadStudentInfo$lambda0(this.f$0, (ControlStudentAuthResponse) obj);
            }
        }).observeOn(Schedulers.io()).doFinally(new Action() {
            @Override
            public final void run() {
                StudentBatchControlViewModel.m882loadStudentInfo$lambda1(this.f$0);
            }
        }).subscribe(new MyObserver<StudentAuthResWarp>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                StudentBatchControlViewModel.this.onReqError(e);
            }

            @Override
            public void onNext(StudentAuthResWarp result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass3) result);
                StudentBatchControlViewModel.this.onReqSuccess(result);
            }
        });
    }

    public final void onBatchStudentAuthControl(int authStatus, List<Long> studentIds) {
        Intrinsics.checkNotNullParameter(studentIds, "studentIds");
        showProgress("更新数据中");
        ModelFactory.getClassModel().onBatchStudentAuthControl(authStatus, studentIds).doFinally(new Action() {
            @Override
            public final void run() {
                StudentBatchControlViewModel.m883onBatchStudentAuthControl$lambda2(this.f$0);
            }
        }).subscribe(new MyObserver<String>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(StudentBatchControlViewModel.this.getShowMessage(), e.getMessage());
            }

            @Override
            public void onNext(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                ToastExtKt.toast$default("设置成功", false, 1, (Object) null);
                StudentBatchControlViewModel.loadStudentInfo$default(StudentBatchControlViewModel.this, false, 1, null);
            }
        });
    }

    public final void setClassId(Long l) {
        this.classId = l;
    }
}
