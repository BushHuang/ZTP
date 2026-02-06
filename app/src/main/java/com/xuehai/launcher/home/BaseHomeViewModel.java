package com.xuehai.launcher.home;

import android.app.Application;
import android.view.View;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.constants.anno.UpdateLevel;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/home/BaseHomeViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "forceUpdateErrorAtomic", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getForceUpdateErrorAtomic", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "forceUpdateErrorAtomic$delegate", "Lkotlin/Lazy;", "forceUpdateErrorDialogBuilder", "Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "getForceUpdateErrorDialogBuilder", "()Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "forceUpdateErrorDialogBuilder$delegate", "onZTYOrMDMUpdateError", "", "updateTask", "Lcom/xuehai/launcher/common/data/entity/AppUpdateTask;", "errorMsg", "", "pkg", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class BaseHomeViewModel extends AbsAndroidViewModel {

    private final Lazy forceUpdateErrorAtomic;

    private final Lazy forceUpdateErrorDialogBuilder;

    public BaseHomeViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.forceUpdateErrorAtomic = LazyKt.lazy(new Function0<AtomicBoolean>() {
            @Override
            public final AtomicBoolean invoke() {
                return new AtomicBoolean(false);
            }
        });
        this.forceUpdateErrorDialogBuilder = LazyKt.lazy(new Function0<DialogProvider.Builder>() {
            {
                super(0);
            }

            @Override
            public final DialogProvider.Builder invoke() {
                DialogProvider.Builder builderMessage$default = DialogProvider.Builder.message$default(new DialogProvider.Builder().tag("forceUpdateErrorDialog"), "检测到有更新，请完成平台更新后使用", 0, 2, null);
                final BaseHomeViewModel baseHomeViewModel = this.this$0;
                return builderMessage$default.positive("退出重登，继续更新", new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view) {
                        invoke2(view);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        AbsViewModel.logout$default(baseHomeViewModel, false, false, false, null, 15, null);
                        baseHomeViewModel.getForceUpdateErrorAtomic().compareAndSet(true, false);
                    }
                }).positiveCountDownStartNum(3);
            }
        });
    }

    private final AtomicBoolean getForceUpdateErrorAtomic() {
        return (AtomicBoolean) this.forceUpdateErrorAtomic.getValue();
    }

    private final DialogProvider.Builder getForceUpdateErrorDialogBuilder() {
        return (DialogProvider.Builder) this.forceUpdateErrorDialogBuilder.getValue();
    }

    public static void onZTYOrMDMUpdateError$default(BaseHomeViewModel baseHomeViewModel, AppUpdateTask appUpdateTask, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onZTYOrMDMUpdateError");
        }
        if ((i & 1) != 0) {
            appUpdateTask = null;
        }
        baseHomeViewModel.onZTYOrMDMUpdateError(appUpdateTask, str, str2);
    }

    public final void onZTYOrMDMUpdateError(AppUpdateTask updateTask, String errorMsg, String pkg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (!(updateTask != null && UpdateLevel.FORCE.ordinal() == updateTask.getUpdateLevel())) {
            toastMessage(errorMsg);
        } else if (getForceUpdateErrorAtomic().compareAndSet(false, true)) {
            getTipDialog().postValue(getForceUpdateErrorDialogBuilder());
        }
    }
}
