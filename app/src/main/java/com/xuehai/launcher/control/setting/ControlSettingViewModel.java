package com.xuehai.launcher.control.setting;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.ControlEntity;
import com.xuehai.launcher.common.data.entity.ControlModeEntity;
import com.xuehai.launcher.common.event.ControlSettingEvent;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/control/setting/ControlSettingViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "classId", "", "getClassId", "()J", "setClassId", "(J)V", "controlEditable", "Landroidx/lifecycle/LiveData;", "", "getControlEditable", "()Landroidx/lifecycle/LiveData;", "controlModeListData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/common/data/entity/ControlModeEntity;", "getControlModeListData", "()Landroidx/lifecycle/MutableLiveData;", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "init", "", "loadControlModelList", "modifyControlModel", "planId", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlSettingViewModel extends AbsAndroidViewModel {
    private long classId;
    private final LiveData<Boolean> controlEditable;
    private final MutableLiveData<List<ControlModeEntity>> controlModeListData;
    private final ControlRepository controlRepository;

    public ControlSettingViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.controlRepository = new ControlRepository();
        this.controlModeListData = new MutableLiveData<>();
        LiveData<Boolean> map = Transformations.map(this.controlRepository.getControlAuth(), new Function() {
            @Override
            public final Object apply(Object obj) {
                return ControlSettingViewModel.m748controlEditable$lambda0((ControlEntity.AuthBean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(controlRepository.ge…  it.isEditable\n        }");
        this.controlEditable = map;
        this.classId = -1L;
    }

    private static final Boolean m748controlEditable$lambda0(ControlEntity.AuthBean authBean) {
        return Boolean.valueOf(authBean.isEditable());
    }

    private static final void m749loadControlModelList$lambda1(ControlSettingViewModel controlSettingViewModel) {
        Intrinsics.checkNotNullParameter(controlSettingViewModel, "this$0");
        LiveDataExtKt.set(controlSettingViewModel.getDataLoading(), false);
    }

    public final long getClassId() {
        return this.classId;
    }

    public final LiveData<Boolean> getControlEditable() {
        return this.controlEditable;
    }

    public final MutableLiveData<List<ControlModeEntity>> getControlModeListData() {
        return this.controlModeListData;
    }

    public final void init(long classId) {
        this.classId = classId;
    }

    public final void loadControlModelList() {
        LiveDataExtKt.set(getDataLoading(), true);
        this.controlRepository.reqTeaControlModeList(this.classId).doFinally(new Action() {
            @Override
            public final void run() {
                ControlSettingViewModel.m749loadControlModelList$lambda1(this.f$0);
            }
        }).subscribe(new MyObserver<List<? extends ControlModeEntity>>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ControlSettingViewModel.this.getShowMessage(), "获取长期管控模式失败\n " + e.getMessage());
            }

            @Override
            public void onNext(List<? extends ControlModeEntity> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                LiveDataExtKt.set(ControlSettingViewModel.this.getControlModeListData(), result);
            }
        });
    }

    public final void modifyControlModel(int planId) {
        LiveDataExtKt.set(getDataLoading(), true);
        this.controlRepository.modifyTeaControlMode(this.classId, planId).subscribe(new MyObserver<LResponse>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(ControlSettingViewModel.this.getShowMessage(), "修改长期管控模式失败\n " + e.getMessage());
                LiveDataExtKt.set(ControlSettingViewModel.this.getControlModeListData(), LiveDataExtKt.get(ControlSettingViewModel.this.getControlModeListData()));
                LiveDataExtKt.set(ControlSettingViewModel.this.getDataLoading(), false);
                EventBus.getDefault().post(EventObject.RefreshControlMode.INSTANCE);
            }

            @Override
            public void onNext(LResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                ControlSettingViewModel.this.loadControlModelList();
                EventBus.getDefault().post(new ControlSettingEvent());
            }
        });
    }

    public final void setClassId(long j) {
        this.classId = j;
    }
}
