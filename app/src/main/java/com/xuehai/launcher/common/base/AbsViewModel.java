package com.xuehai.launcher.common.base;

import android.graphics.drawable.BitmapDrawable;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.xuehai.launcher.common.model.AccountModel;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.ThemeModel;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyLogoutObserver;
import com.xuehai.launcher.router.Postcard;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010L\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020OJ\b\u0010P\u001a\u00020'H\u0016J8\u0010Q\u001a\u00020M2\b\b\u0002\u0010R\u001a\u00020'2\b\b\u0002\u0010S\u001a\u00020'2\b\b\u0002\u0010T\u001a\u00020'2\u0010\b\u0002\u0010U\u001a\n\u0012\u0004\u0012\u00020M\u0018\u00010VH\u0016J\b\u0010W\u001a\u00020MH\u0014J\u0010\u0010X\u001a\u00020M2\b\b\u0002\u0010Y\u001a\u00020\u000fJ\u000e\u0010Z\u001a\u00020M2\u0006\u0010[\u001a\u00020\u000fR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010 \u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b\"\u0010#R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\f0\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u001b\u00106\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u001b\u001a\u0004\b8\u00109R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0007R#\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0>8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u001b\u001a\u0004\b@\u0010AR#\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0>8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\u001b\u001a\u0004\bD\u0010AR#\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0>8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u001b\u001a\u0004\bG\u0010AR#\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0>8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\u001b\u001a\u0004\bJ\u0010A¨\u0006\\"}, d2 = {"Lcom/xuehai/launcher/common/base/AbsViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_finish", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "Ljava/lang/Void;", "get_finish$component_studentToBRelease", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "_finishForResult", "", "get_finishForResult$component_studentToBRelease", "_postcard", "Lcom/xuehai/launcher/router/Postcard;", "get_postcard$component_studentToBRelease", "_progress", "", "get_progress$component_studentToBRelease", "_showMessage", "get_showMessage$component_studentToBRelease", "_tipDialog", "Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "get_tipDialog$component_studentToBRelease", "accountModel", "Lcom/xuehai/launcher/common/model/AccountModel;", "getAccountModel", "()Lcom/xuehai/launcher/common/model/AccountModel;", "accountModel$delegate", "Lkotlin/Lazy;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "controlModel", "Lcom/xuehai/launcher/common/model/ControlModel;", "getControlModel", "()Lcom/xuehai/launcher/common/model/ControlModel;", "controlModel$delegate", "dataLoading", "Landroidx/lifecycle/MutableLiveData;", "", "getDataLoading", "()Landroidx/lifecycle/MutableLiveData;", "dragLoading", "getDragLoading", "finish", "getFinish", "finishForResult", "getFinishForResult", "postcard", "getPostcard", "progress", "getProgress", "showMessage", "getShowMessage", "themeModel", "Lcom/xuehai/launcher/common/model/ThemeModel;", "getThemeModel", "()Lcom/xuehai/launcher/common/model/ThemeModel;", "themeModel$delegate", "tipDialog", "getTipDialog", "usingCommonBg", "Lkotlinx/coroutines/flow/Flow;", "Landroid/graphics/drawable/BitmapDrawable;", "getUsingCommonBg", "()Lkotlinx/coroutines/flow/Flow;", "usingCommonBg$delegate", "usingDesktopBg", "getUsingDesktopBg", "usingDesktopBg$delegate", "usingDesktopBgZjy", "getUsingDesktopBgZjy", "usingDesktopBgZjy$delegate", "usingUserCenterBg", "getUsingUserCenterBg", "usingUserCenterBg$delegate", "hideProgress", "", "delay", "", "isLoading", "logout", "keepAccount", "keepPassword", "toLoginView", "completeAction", "Lkotlin/Function0;", "onCleared", "showProgress", "string", "toastMessage", "message", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class AbsViewModel extends ViewModel {
    private final SingleLiveEvent<Void> _finish;
    private final SingleLiveEvent<Integer> _finishForResult;
    private final SingleLiveEvent<Postcard> _postcard;
    private final SingleLiveEvent<String> _progress;
    private final SingleLiveEvent<String> _showMessage;
    private final SingleLiveEvent<DialogProvider.Builder> _tipDialog;

    private final Lazy accountModel;

    private final Lazy controlModel;
    private final SingleLiveEvent<Void> finish;
    private final SingleLiveEvent<Integer> finishForResult;
    private final SingleLiveEvent<Postcard> postcard;
    private final SingleLiveEvent<String> progress;
    private final SingleLiveEvent<String> showMessage;

    private final Lazy themeModel;
    private final SingleLiveEvent<DialogProvider.Builder> tipDialog;

    private final Lazy usingCommonBg;

    private final Lazy usingDesktopBg;

    private final Lazy usingDesktopBgZjy;

    private final Lazy usingUserCenterBg;
    private final CompositeDisposable compositeDisposable = new CompositeDisposable();
    private final MutableLiveData<Boolean> dragLoading = new MutableLiveData<>();
    private final MutableLiveData<Boolean> dataLoading = new MutableLiveData<>();

    public AbsViewModel() {
        SingleLiveEvent<String> singleLiveEvent = new SingleLiveEvent<>();
        this._showMessage = singleLiveEvent;
        this.showMessage = singleLiveEvent;
        SingleLiveEvent<String> singleLiveEvent2 = new SingleLiveEvent<>();
        this._progress = singleLiveEvent2;
        this.progress = singleLiveEvent2;
        SingleLiveEvent<Void> singleLiveEvent3 = new SingleLiveEvent<>();
        this._finish = singleLiveEvent3;
        this.finish = singleLiveEvent3;
        SingleLiveEvent<Integer> singleLiveEvent4 = new SingleLiveEvent<>();
        this._finishForResult = singleLiveEvent4;
        this.finishForResult = singleLiveEvent4;
        SingleLiveEvent<DialogProvider.Builder> singleLiveEvent5 = new SingleLiveEvent<>();
        this._tipDialog = singleLiveEvent5;
        this.tipDialog = singleLiveEvent5;
        SingleLiveEvent<Postcard> singleLiveEvent6 = new SingleLiveEvent<>();
        this._postcard = singleLiveEvent6;
        this.postcard = singleLiveEvent6;
        this.accountModel = LazyKt.lazy(new Function0<AccountModel>() {
            @Override
            public final AccountModel invoke() {
                return ModelFactory.getAccountModel();
            }
        });
        this.controlModel = LazyKt.lazy(new Function0<ControlModel>() {
            @Override
            public final ControlModel invoke() {
                return ModelFactory.getControlModel();
            }
        });
        this.themeModel = LazyKt.lazy(new Function0<ThemeModel>() {
            @Override
            public final ThemeModel invoke() {
                return ModelFactory.getThemeModel();
            }
        });
        this.usingDesktopBg = LazyKt.lazy(new Function0<Flow<? extends BitmapDrawable>>() {
            {
                super(0);
            }

            @Override
            public final Flow<? extends BitmapDrawable> invoke() {
                return FlowKt.distinctUntilChanged(this.this$0.getThemeModel().usingDesktopBgAsFlow());
            }
        });
        this.usingDesktopBgZjy = LazyKt.lazy(new Function0<Flow<? extends BitmapDrawable>>() {
            {
                super(0);
            }

            @Override
            public final Flow<? extends BitmapDrawable> invoke() {
                return FlowKt.distinctUntilChanged(this.this$0.getThemeModel().usingDesktopBgZjyAsFlow());
            }
        });
        this.usingCommonBg = LazyKt.lazy(new Function0<Flow<? extends BitmapDrawable>>() {
            {
                super(0);
            }

            @Override
            public final Flow<? extends BitmapDrawable> invoke() {
                return FlowKt.distinctUntilChanged(this.this$0.getThemeModel().usingCommonBgAsFlow());
            }
        });
        this.usingUserCenterBg = LazyKt.lazy(new Function0<Flow<? extends BitmapDrawable>>() {
            {
                super(0);
            }

            @Override
            public final Flow<? extends BitmapDrawable> invoke() {
                return FlowKt.distinctUntilChanged(this.this$0.getThemeModel().usingUserCenterBgAsFlow());
            }
        });
    }

    public static void hideProgress$default(AbsViewModel absViewModel, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideProgress");
        }
        if ((i & 1) != 0) {
            j = 0;
        }
        absViewModel.hideProgress(j);
    }

    private static final void m503hideProgress$lambda0(AbsViewModel absViewModel) {
        Intrinsics.checkNotNullParameter(absViewModel, "this$0");
        absViewModel.progress.setValue(null);
    }

    public static void logout$default(AbsViewModel absViewModel, boolean z, boolean z2, boolean z3, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logout");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        absViewModel.logout(z, z2, z3, function0);
    }

    private static final void m507logout$lambda1(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    private static final void m508logout$lambda2(AbsViewModel absViewModel) {
        Intrinsics.checkNotNullParameter(absViewModel, "this$0");
        hideProgress$default(absViewModel, 0L, 1, null);
    }

    public static void showProgress$default(AbsViewModel absViewModel, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showProgress");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        absViewModel.showProgress(str);
    }

    public final AccountModel getAccountModel() {
        return (AccountModel) this.accountModel.getValue();
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final ControlModel getControlModel() {
        return (ControlModel) this.controlModel.getValue();
    }

    public final MutableLiveData<Boolean> getDataLoading() {
        return this.dataLoading;
    }

    public final MutableLiveData<Boolean> getDragLoading() {
        return this.dragLoading;
    }

    protected final SingleLiveEvent<Void> getFinish() {
        return this.finish;
    }

    protected final SingleLiveEvent<Integer> getFinishForResult() {
        return this.finishForResult;
    }

    protected final SingleLiveEvent<Postcard> getPostcard() {
        return this.postcard;
    }

    protected final SingleLiveEvent<String> getProgress() {
        return this.progress;
    }

    protected final SingleLiveEvent<String> getShowMessage() {
        return this.showMessage;
    }

    public final ThemeModel getThemeModel() {
        return (ThemeModel) this.themeModel.getValue();
    }

    protected final SingleLiveEvent<DialogProvider.Builder> getTipDialog() {
        return this.tipDialog;
    }

    public final Flow<BitmapDrawable> getUsingCommonBg() {
        return (Flow) this.usingCommonBg.getValue();
    }

    public final Flow<BitmapDrawable> getUsingDesktopBg() {
        return (Flow) this.usingDesktopBg.getValue();
    }

    public final Flow<BitmapDrawable> getUsingDesktopBgZjy() {
        return (Flow) this.usingDesktopBgZjy.getValue();
    }

    public final Flow<BitmapDrawable> getUsingUserCenterBg() {
        return (Flow) this.usingUserCenterBg.getValue();
    }

    public final SingleLiveEvent<Void> get_finish$component_studentToBRelease() {
        return this._finish;
    }

    public final SingleLiveEvent<Integer> get_finishForResult$component_studentToBRelease() {
        return this._finishForResult;
    }

    public final SingleLiveEvent<Postcard> get_postcard$component_studentToBRelease() {
        return this._postcard;
    }

    public final SingleLiveEvent<String> get_progress$component_studentToBRelease() {
        return this._progress;
    }

    public final SingleLiveEvent<String> get_showMessage$component_studentToBRelease() {
        return this._showMessage;
    }

    public final SingleLiveEvent<DialogProvider.Builder> get_tipDialog$component_studentToBRelease() {
        return this._tipDialog;
    }

    public final void hideProgress(long delay) {
        if (delay > 0) {
            ThreadPlugins.runInUIThread(new Runnable() {
                @Override
                public final void run() {
                    AbsViewModel.m503hideProgress$lambda0(this.f$0);
                }
            }, delay);
        } else {
            LiveDataExtKt.set(this.progress, null);
        }
    }

    public boolean isLoading() {
        return Intrinsics.areEqual((Object) this.dataLoading.getValue(), (Object) true) || Intrinsics.areEqual((Object) this.dragLoading.getValue(), (Object) true);
    }

    public void logout(boolean keepAccount, boolean keepPassword, boolean toLoginView, final Function0<Unit> completeAction) {
        MyLog.i("[Lc]::Login", this + " >>> logout(" + keepAccount + ',' + keepPassword + ',' + toLoginView + ')');
        showProgress("登出中...");
        getAccountModel().userLogout(keepAccount, keepPassword, toLoginView).doOnComplete(new Action() {
            @Override
            public final void run() {
                AbsViewModel.m507logout$lambda1(completeAction);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                AbsViewModel.m508logout$lambda2(this.f$0);
            }
        }).subscribe(new MyLogoutObserver(this.compositeDisposable));
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }

    public final void showProgress(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (string.length() > 0) {
            MyLog.i("[Lc]::", string);
        }
        LiveDataExtKt.set(this.progress, string);
    }

    public final void toastMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LiveDataExtKt.set(this.showMessage, message);
        MyLog.w("[Lc]::Error", "toastMessage: " + message);
    }
}
