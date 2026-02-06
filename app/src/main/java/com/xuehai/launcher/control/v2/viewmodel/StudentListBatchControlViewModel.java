package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/StudentListBatchControlViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "tabListState", "Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;", "getTabListState", "()Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;", "setTabListState", "(Lcom/xuehai/launcher/control/v2/data/PersonControlStateEnum;)V", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentListBatchControlViewModel extends AbsAndroidViewModel {
    private PersonControlStateEnum tabListState;

    public StudentListBatchControlViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.tabListState = PersonControlStateEnum.PERSON_CLOSE;
    }

    public final PersonControlStateEnum getTabListState() {
        return this.tabListState;
    }

    public final void setTabListState(PersonControlStateEnum personControlStateEnum) {
        Intrinsics.checkNotNullParameter(personControlStateEnum, "<set-?>");
        this.tabListState = personControlStateEnum;
    }
}
