package com.xuehai.launcher.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.BitmapRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.application.data.AppRepository;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.event.PersonalAppsEvent;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.process.RootSysProcess;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.zaze.utils.AppUtil;
import com.zaze.utils.BmpUtil;
import com.zaze.utils.ZCommand;
import com.zaze.utils.ZOnClickHelper;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001(B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0006\u0010\u001c\u001a\u00020\u0019J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\b\u0010 \u001a\u00020\u0019H\u0002J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001bJ\"\u0010$\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0002J\u000e\u0010&\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001bJ\"\u0010'\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/widget/PersonalAppOperateView;", "", "context", "Landroid/content/Context;", "appShortcut", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "callback", "Lcom/xuehai/launcher/widget/PersonalAppOperateView$OperateCallback;", "(Landroid/content/Context;Lcom/xuehai/launcher/data/entity/AppShortcut;Lcom/xuehai/launcher/widget/PersonalAppOperateView$OperateCallback;)V", "appOperateBottomLayout", "Landroid/view/View;", "appOperateDeleteBtn", "Landroid/widget/TextView;", "appOperateMsgTv", "appOperateProgressLayout", "appRepository", "Lcom/xuehai/launcher/application/data/AppRepository;", "getCallback", "()Lcom/xuehai/launcher/widget/PersonalAppOperateView$OperateCallback;", "operateView", "getOperateView", "()Landroid/view/View;", "splitLine1", "tvRemoveFromDesktop", "delete", "", "packageName", "", "hideProgress", "onDeleteEnd", "onDeleteStart", "onRemoveEnd", "onRemoveStart", "removeFromDesktop", "setPercentProgress", "msg", "showDeleteDialog", "defaultName", "showProgress", "showRemoveFromDesktopDialog", "OperateCallback", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonalAppOperateView {
    private View appOperateBottomLayout;
    private TextView appOperateDeleteBtn;
    private TextView appOperateMsgTv;
    private View appOperateProgressLayout;
    private final AppRepository appRepository;
    private final AppShortcut appShortcut;
    private final OperateCallback callback;
    private final View operateView;
    private View splitLine1;
    private TextView tvRemoveFromDesktop;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/widget/PersonalAppOperateView$OperateCallback;", "", "onCancel", "", "onDeleteEnd", "onDeleteStart", "onRemoveEnd", "onRemoveStart", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OperateCallback {
        void onCancel();

        void onDeleteEnd();

        void onDeleteStart();

        void onRemoveEnd();

        void onRemoveStart();
    }

    public PersonalAppOperateView(final Context context, AppShortcut appShortcut, OperateCallback operateCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appShortcut, "appShortcut");
        Intrinsics.checkNotNullParameter(operateCallback, "callback");
        this.appShortcut = appShortcut;
        this.callback = operateCallback;
        this.appRepository = new AppRepository();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.personal_app_operate_window_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(R.…rate_window_layout, null)");
        this.operateView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.app_operate_progress_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "operateView.findViewById…_operate_progress_layout)");
        this.appOperateProgressLayout = viewFindViewById;
        View viewFindViewById2 = this.operateView.findViewById(R.id.app_operate_msg_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "operateView.findViewById(R.id.app_operate_msg_tv)");
        this.appOperateMsgTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.operateView.findViewById(R.id.tvRemoveFromDesktop);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "operateView.findViewById(R.id.tvRemoveFromDesktop)");
        this.tvRemoveFromDesktop = (TextView) viewFindViewById3;
        View viewFindViewById4 = this.operateView.findViewById(R.id.app_operate_delete_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "operateView.findViewById…d.app_operate_delete_btn)");
        this.appOperateDeleteBtn = (TextView) viewFindViewById4;
        View viewFindViewById5 = this.operateView.findViewById(R.id.split_line1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "operateView.findViewById(R.id.split_line1)");
        this.splitLine1 = viewFindViewById5;
        try {
            Result.Companion companion = Result.INSTANCE;
            ModelFactory.getAppUpdateModel().getAppConfig(this.appShortcut.getPackageName());
            ViewExtKt.visible(this.tvRemoveFromDesktop);
            ViewExtKt.gone(this.appOperateDeleteBtn);
            ViewExtKt.visible(this.splitLine1);
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        View viewFindViewById6 = this.operateView.findViewById(R.id.app_operate_app_bottom_group);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "operateView.findViewById…operate_app_bottom_group)");
        this.appOperateBottomLayout = viewFindViewById6;
        View viewFindViewById7 = this.operateView.findViewById(R.id.app_operate_icon_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "operateView.findViewById(R.id.app_operate_icon_iv)");
        ImageView imageView = (ImageView) viewFindViewById7;
        View viewFindViewById8 = this.operateView.findViewById(R.id.app_operate_app_name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "operateView.findViewById….app_operate_app_name_tv)");
        final String appName = this.appShortcut.getAppName();
        final String packageName = this.appShortcut.getPackageName();
        ((TextView) viewFindViewById8).setText(appName);
        String iconUrl = this.appShortcut.getIconUrl();
        Bitmap appIcon = this.appShortcut.getAppIcon();
        String str = iconUrl;
        if (str == null || str.length() == 0) {
            imageView.setImageBitmap(appIcon);
        } else {
            BitmapRequestBuilder<String, Bitmap> bitmapRequestBuilderDiskCacheStrategy = Glide.with(imageView.getContext()).load(iconUrl).asBitmap().centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE);
            Resources resources = imageView.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "appOperateIconIv.resources");
            bitmapRequestBuilderDiskCacheStrategy.error(BmpUtil.bitmap2Drawable(resources, appIcon)).into(imageView);
        }
        ViewExtKt.onClick(this.tvRemoveFromDesktop, new Function1<View, Unit>() {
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
                if (TextUtils.isEmpty(packageName)) {
                    this.getCallback().onCancel();
                } else {
                    this.showRemoveFromDesktopDialog(context, packageName, appName);
                }
            }
        });
        ZOnClickHelper.setOnClickListener(this.appOperateDeleteBtn, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                PersonalAppOperateView.m1493_init_$lambda1(packageName, this, context, appName, view);
            }
        });
        this.operateView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                PersonalAppOperateView.m1494_init_$lambda2(this.f$0, view);
            }
        });
    }

    private static final void m1493_init_$lambda1(String str, PersonalAppOperateView personalAppOperateView, Context context, String str2, View view) {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        Intrinsics.checkNotNullParameter(personalAppOperateView, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        if (TextUtils.isEmpty(str)) {
            personalAppOperateView.callback.onCancel();
        } else {
            personalAppOperateView.showDeleteDialog(context, str, str2);
        }
    }

    private static final void m1494_init_$lambda2(PersonalAppOperateView personalAppOperateView, View view) {
        Intrinsics.checkNotNullParameter(personalAppOperateView, "this$0");
        personalAppOperateView.callback.onCancel();
    }

    private final void delete(final String packageName) {
        onDeleteStart();
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return PersonalAppOperateView.m1495delete$lambda6(packageName);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() {
            @Override
            public final void run() {
                PersonalAppOperateView.m1496delete$lambda7(this.f$0);
            }
        }).subscribe(new MyObserver<Boolean>() {
            @Override
            public void onNext(Object obj) {
                onNext(((Boolean) obj).booleanValue());
            }

            public void onNext(boolean result) {
                super.onNext((AnonymousClass3) Boolean.valueOf(result));
                if (result) {
                    ZCommand.reboot();
                }
            }
        });
    }

    private static final Boolean m1495delete$lambda6(String str) {
        boolean zUnInstallSystemApp;
        Intrinsics.checkNotNullParameter(str, "$packageName");
        XhApplication xhApplication = XhApplication.getInstance();
        Intrinsics.checkNotNullExpressionValue(xhApplication, "getInstance()");
        if (AppUtil.isSystemApp(xhApplication, str)) {
            zUnInstallSystemApp = RootSysProcess.unInstallSystemApp(XhApplication.getInstance(), str);
        } else {
            PolicyManager.getApplicationPolicyProxy().uninstallApplication(str);
            zUnInstallSystemApp = false;
        }
        return Boolean.valueOf(zUnInstallSystemApp);
    }

    private static final void m1496delete$lambda7(PersonalAppOperateView personalAppOperateView) {
        Intrinsics.checkNotNullParameter(personalAppOperateView, "this$0");
        personalAppOperateView.onDeleteEnd();
    }

    private static final void m1497hideProgress$lambda3(PersonalAppOperateView personalAppOperateView, View view) {
        Intrinsics.checkNotNullParameter(personalAppOperateView, "this$0");
        personalAppOperateView.callback.onCancel();
    }

    private final void onDeleteEnd() {
        hideProgress();
        this.callback.onDeleteEnd();
    }

    private final void onDeleteStart() {
        showProgress("正在删除应用, 请稍后...");
        this.callback.onDeleteStart();
    }

    private final void onRemoveEnd() {
        hideProgress();
        this.callback.onRemoveEnd();
    }

    private final void onRemoveStart() {
        showProgress("正在从桌面移除, 请稍后...");
        this.callback.onRemoveStart();
    }

    private final void removeFromDesktop(final String packageName) {
        onRemoveStart();
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return PersonalAppOperateView.m1500removeFromDesktop$lambda4(packageName);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() {
            @Override
            public final void run() {
                PersonalAppOperateView.m1501removeFromDesktop$lambda5(this.f$0);
            }
        }).subscribe(new MyObserver<Unit>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onNext(Unit result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass3) result);
                EventBus.getDefault().post(new PersonalAppsEvent(packageName, false));
            }
        });
    }

    private static final Unit m1500removeFromDesktop$lambda4(String str) {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        ModelFactory.getPersonalAppModel().deletePersonalAppData(str);
        return Unit.INSTANCE;
    }

    private static final void m1501removeFromDesktop$lambda5(PersonalAppOperateView personalAppOperateView) {
        Intrinsics.checkNotNullParameter(personalAppOperateView, "this$0");
        personalAppOperateView.onRemoveEnd();
    }

    private final void showDeleteDialog(Context context, final String packageName, String defaultName) {
        if (!ApplicationUtil.isAppInstalled(packageName)) {
            CustomToast.showErrorToast(defaultName + "应用未安装");
            this.callback.onCancel();
            return;
        }
        DialogProvider.Builder builder = new DialogProvider.Builder();
        Object[] objArr = new Object[1];
        if (defaultName == null) {
            defaultName = packageName;
        }
        objArr[0] = ApplicationManager.getAppNameHasDefault(packageName, defaultName);
        DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.positive$default(DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(builder, ZStringUtil.format("是否卸载应用%s？", objArr), 0, 2, null), null, new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
            }
        }, 1, null), null, new Function1<View, Unit>() {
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
                PersonalAppOperateView.this.delete(packageName);
            }
        }, 1, null), context, null, 2, null).show();
    }

    private final void showRemoveFromDesktopDialog(Context context, final String packageName, String defaultName) {
        DialogProvider.Builder builder = new DialogProvider.Builder();
        Object[] objArr = new Object[1];
        if (defaultName == null) {
            defaultName = packageName;
        }
        objArr[0] = ApplicationManager.getAppNameHasDefault(packageName, defaultName);
        DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.positive$default(DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(builder, ZStringUtil.format("是否从桌面移除%s？", objArr), 0, 2, null), null, new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
            }
        }, 1, null), null, new Function1<View, Unit>() {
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
                PersonalAppOperateView.this.removeFromDesktop(packageName);
            }
        }, 1, null), context, null, 2, null).show();
    }

    public final OperateCallback getCallback() {
        return this.callback;
    }

    public final View getOperateView() {
        return this.operateView;
    }

    public final void hideProgress() {
        this.operateView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                PersonalAppOperateView.m1497hideProgress$lambda3(this.f$0, view);
            }
        });
        this.appOperateProgressLayout.setVisibility(8);
        this.appOperateMsgTv.setText("");
        this.appOperateBottomLayout.setVisibility(0);
    }

    public final void setPercentProgress(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.appOperateMsgTv.setText(msg);
    }

    public final void showProgress(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.operateView.setOnClickListener(null);
        this.appOperateProgressLayout.setVisibility(0);
        this.appOperateMsgTv.setText(msg);
        this.appOperateBottomLayout.setVisibility(8);
    }
}
