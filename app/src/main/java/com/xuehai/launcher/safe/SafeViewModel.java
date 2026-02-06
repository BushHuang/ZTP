package com.xuehai.launcher.safe;

import android.app.Application;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.crash.CrashLevelManager;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/safe/SafeViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "listData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/safe/SafeItem;", "getListData", "()Landroidx/lifecycle/MutableLiveData;", "showDeviceResetView", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "Ljava/lang/Void;", "getShowDeviceResetView", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "load", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SafeViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<List<SafeItem>> listData;
    private final SingleLiveEvent<Void> showDeviceResetView;

    public SafeViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.listData = new MutableLiveData<>();
        this.showDeviceResetView = new SingleLiveEvent<>();
    }

    private static final void m1183load$lambda0(SafeViewModel safeViewModel, View view) {
        Intrinsics.checkNotNullParameter(safeViewModel, "this$0");
        LiveDataExtKt.set(safeViewModel.getTipDialog(), DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), safeViewModel.getString(R.string.clear_self_data_tip), 0, 2, null).positive(safeViewModel.getString(R.string.clear), new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                CrashLevelManager.INSTANCE.clear();
                LauncherUtil.INSTANCE.clearDataAndExit();
            }
        }), null, null, 3, null));
    }

    private static final void m1184load$lambda1(SafeViewModel safeViewModel, View view) {
        Intrinsics.checkNotNullParameter(safeViewModel, "this$0");
        LiveDataExtKt.action(safeViewModel.showDeviceResetView);
    }

    public final MutableLiveData<List<SafeItem>> getListData() {
        return this.listData;
    }

    public final SingleLiveEvent<Void> getShowDeviceResetView() {
        return this.showDeviceResetView;
    }

    public final void load() {
        this.listData.setValue(CollectionsKt.arrayListOf(new SafeItem(getString(R.string.clear_self_data), new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SafeViewModel.m1183load$lambda0(this.f$0, view);
            }
        }), new SafeItem(getString(R.string.to_safe_mode), new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SafeViewModel.m1184load$lambda1(this.f$0, view);
            }
        })));
    }
}
