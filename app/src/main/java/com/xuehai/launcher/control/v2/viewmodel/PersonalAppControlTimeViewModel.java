package com.xuehai.launcher.control.v2.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.AppDetailBean;
import com.xuehai.launcher.common.data.entity.PersonAppDetailBean;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.data.ControlTimeEntity;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/PersonalAppControlTimeViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "actualControlData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "getActualControlData", "()Landroidx/lifecycle/MutableLiveData;", "classControlData", "getClassControlData", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "loadControlData", "", "studentId", "", "packageName", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonalAppControlTimeViewModel extends AbsViewModel {
    private final ControlRepository controlRepository = new ControlRepository();
    private final MutableLiveData<List<ControlTimeEntity>> actualControlData = new MutableLiveData<>();
    private final MutableLiveData<List<ControlTimeEntity>> classControlData = new MutableLiveData<>();

    private static final Unit m878loadControlData$lambda3(PersonalAppControlTimeViewModel personalAppControlTimeViewModel, PersonAppDetailBean personAppDetailBean) {
        long jLongValue;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(personalAppControlTimeViewModel, "this$0");
        Intrinsics.checkNotNullParameter(personAppDetailBean, "personAppDetailBean");
        MutableLiveData<List<ControlTimeEntity>> mutableLiveData = personalAppControlTimeViewModel.actualControlData;
        ControlTimeEntity controlTimeEntity = new ControlTimeEntity();
        controlTimeEntity.setTitle("实际管控时段");
        ControlStatus.Companion companion = ControlStatus.INSTANCE;
        Integer status = personAppDetailBean.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "personAppDetailBean.status");
        controlTimeEntity.setControlStatus(companion.obtain(status.intValue()));
        List<AppDetailBean.Configs> affectConfigs = personAppDetailBean.getAffectConfigs();
        if (affectConfigs != null) {
            Intrinsics.checkNotNullExpressionValue(affectConfigs, "affectConfigs");
            ArrayList<ControlTimeEntity.DayRange> dayRanges = controlTimeEntity.getDayRanges();
            for (AppDetailBean.Configs configs : affectConfigs) {
                ControlTimeEntity.DayRange.Companion companion2 = ControlTimeEntity.DayRange.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(configs, "configs");
                dayRanges.add(companion2.obtain(configs));
            }
        }
        Long disableUntil = personAppDetailBean.getDisableUntil();
        if (disableUntil == null) {
            jLongValue = 0;
        } else {
            Intrinsics.checkNotNullExpressionValue(disableUntil, "personAppDetailBean.disableUntil ?: 0");
            jLongValue = disableUntil.longValue();
        }
        controlTimeEntity.setDisableUntil(jLongValue);
        controlTimeEntity.setHolidayAutoCancel(personAppDetailBean.isHolidayAutoCancel());
        controlTimeEntity.setPersonDisableUntil(personAppDetailBean.getPersonDisableUntil());
        controlTimeEntity.setHideDetail(controlTimeEntity.getControlStatus() == ControlStatus.CLOSE_CONTROL);
        LiveDataExtKt.set(mutableLiveData, Collections.singletonList(controlTimeEntity));
        MutableLiveData<List<ControlTimeEntity>> mutableLiveData2 = personalAppControlTimeViewModel.classControlData;
        List<AppDetailBean.DetailDTO> fullDetails = personAppDetailBean.getFullDetails();
        if (fullDetails != null) {
            ArrayList arrayList2 = new ArrayList();
            for (AppDetailBean.DetailDTO detailDTO : fullDetails) {
                ControlTimeEntity.Companion companion3 = ControlTimeEntity.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(detailDTO, "it");
                arrayList2.add(companion3.obtain(detailDTO));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        LiveDataExtKt.set(mutableLiveData2, arrayList);
        return Unit.INSTANCE;
    }

    private static final void m879loadControlData$lambda4(PersonalAppControlTimeViewModel personalAppControlTimeViewModel) {
        Intrinsics.checkNotNullParameter(personalAppControlTimeViewModel, "this$0");
        AbsViewModel.hideProgress$default(personalAppControlTimeViewModel, 0L, 1, null);
    }

    public final MutableLiveData<List<ControlTimeEntity>> getActualControlData() {
        return this.actualControlData;
    }

    public final MutableLiveData<List<ControlTimeEntity>> getClassControlData() {
        return this.classControlData;
    }

    public final void loadControlData(long studentId, String packageName) {
        if (studentId <= 0) {
            toastMessage("学生信息异常 id: " + studentId);
            return;
        }
        String str = packageName;
        if (str == null || str.length() == 0) {
            toastMessage("应用信息不可为空!");
        } else {
            showProgress("");
            ControlRepository.requestPersonAppControlDetail$default(this.controlRepository, studentId, packageName, false, 4, null).map(new Function() {
                @Override
                public final Object apply(Object obj) {
                    return PersonalAppControlTimeViewModel.m878loadControlData$lambda3(this.f$0, (PersonAppDetailBean) obj);
                }
            }).doFinally(new Action() {
                @Override
                public final void run() {
                    PersonalAppControlTimeViewModel.m879loadControlData$lambda4(this.f$0);
                }
            }).subscribe(new MyObserver(getCompositeDisposable()));
        }
    }
}
