package com.xuehai.launcher.control.v2.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.control.v2.data.ClassSubTabEnum;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\fR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/ClassControlFrgViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "tabList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/control/v2/data/ClassSubTabEnum;", "getTabList", "()Landroidx/lifecycle/MutableLiveData;", "initTabInfo", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ClassControlFrgViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<ClassSubTabEnum[]> tabList;

    public ClassControlFrgViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.tabList = new MutableLiveData<>();
    }

    public final MutableLiveData<ClassSubTabEnum[]> getTabList() {
        return this.tabList;
    }

    public final void initTabInfo() {
        LiveDataExtKt.set(this.tabList, ClassSubTabEnum.values());
    }
}
