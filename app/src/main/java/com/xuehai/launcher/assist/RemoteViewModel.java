package com.xuehai.launcher.assist;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.zaze.utils.ZCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/assist/RemoteViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "reqStatus", "Landroidx/lifecycle/MutableLiveData;", "", "getReqStatus", "()Landroidx/lifecycle/MutableLiveData;", "reqAssist", "", "module-assist_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RemoteViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<Integer> reqStatus;

    public RemoteViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.reqStatus = new MutableLiveData<>();
    }

    public final MutableLiveData<Integer> getReqStatus() {
        return this.reqStatus;
    }

    public final void reqAssist() {
        LiveDataExtKt.set(this.reqStatus, 3);
        AssistManager.requestAssist(new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(RemoteViewModel.this.getShowMessage(), "获取协助失败:\n" + errorMsg + '(' + errorCode + ')');
                LiveDataExtKt.set(RemoteViewModel.this.getReqStatus(), 5);
            }

            @Override
            public void onNext(String result) {
                LiveDataExtKt.action(RemoteViewModel.this.getFinish());
            }
        });
    }
}
