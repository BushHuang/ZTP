package com.xuehai.launcher.widget;

import android.content.Context;
import android.content.Intent;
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
import com.xuehai.launcher.application.storage.AppStorageService;
import com.xuehai.launcher.application.util.AppProgressHandler;
import com.xuehai.launcher.application.util.AppStorageCache;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.constants.AppPermission;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.AppConfig;
import com.xuehai.launcher.common.data.entity.AppStorage;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.process.RootSysProcess;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.FormatUtil;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.app.AppStorageFileDataHelper;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.widget.AppOperateView;
import com.zaze.utils.AppUtil;
import com.zaze.utils.BmpUtil;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZCommand;
import com.zaze.utils.ZOnClickHelper;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.date.DateUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001:\u00019B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0 H\u0002J\u001e\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0 H\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0006\u0010#\u001a\u00020\u001cJ\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0002J\u0018\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010*\u001a\u00020\u001cH\u0002J\b\u0010+\u001a\u00020\u001cH\u0002J\b\u0010,\u001a\u00020\u001cH\u0002J\u000e\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001eJ\"\u0010/\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u00010\u001eH\u0002J\"\u00101\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u00010\u001eH\u0002J\"\u00102\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u00010\u001eH\u0002J\u000e\u00103\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001eJ\u0010\u00104\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u00105\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u00106\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\u001eH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/widget/AppOperateView;", "", "context", "Landroid/content/Context;", "appShortcut", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "callback", "Lcom/xuehai/launcher/widget/AppOperateView$OperateCallback;", "(Landroid/content/Context;Lcom/xuehai/launcher/data/entity/AppShortcut;Lcom/xuehai/launcher/widget/AppOperateView$OperateCallback;)V", "appOperateAppDetailTv", "Landroid/widget/TextView;", "appOperateBottomLayout", "Landroid/view/View;", "appOperateClearCacheBtn", "appOperateClearDataBtn", "appOperateDeleteBtn", "appOperateMsgTv", "appOperateProgressLayout", "appRepository", "Lcom/xuehai/launcher/application/data/AppRepository;", "getCallback", "()Lcom/xuehai/launcher/widget/AppOperateView$OperateCallback;", "operateView", "getOperateView", "()Landroid/view/View;", "splitLine", "splitLine1", "clear", "", "packageName", "", "finallyBlocker", "Lkotlin/Function0;", "clearCache", "delete", "hideProgress", "onClearEnd", "isClearCache", "", "onClearStart", "onClearUpdateProgress", "strProgress", "onDeleteEnd", "onDeleteStart", "setAppDetailText", "setPercentProgress", "msg", "showClearCacheDialog", "defaultName", "showClearDialog", "showDeleteDialog", "showProgress", "writeClearDataLog", "writeDeleteAppLog", "writeLog", "filePath", "log", "OperateCallback", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppOperateView {
    private TextView appOperateAppDetailTv;
    private View appOperateBottomLayout;
    private TextView appOperateClearCacheBtn;
    private TextView appOperateClearDataBtn;
    private TextView appOperateDeleteBtn;
    private TextView appOperateMsgTv;
    private View appOperateProgressLayout;
    private final AppRepository appRepository;
    private final AppShortcut appShortcut;
    private final OperateCallback callback;
    private final View operateView;
    private View splitLine;
    private View splitLine1;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/widget/AppOperateView$OperateCallback;", "", "onCancel", "", "onClearEnd", "isClearCache", "", "onClearStart", "onClearUpdateProgress", "strProgress", "", "onDeleteEnd", "onDeleteStart", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OperateCallback {

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onClearEnd$default(OperateCallback operateCallback, boolean z, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onClearEnd");
                }
                if ((i & 1) != 0) {
                    z = false;
                }
                operateCallback.onClearEnd(z);
            }

            public static void onClearStart$default(OperateCallback operateCallback, boolean z, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onClearStart");
                }
                if ((i & 1) != 0) {
                    z = false;
                }
                operateCallback.onClearStart(z);
            }

            public static void onClearUpdateProgress$default(OperateCallback operateCallback, String str, boolean z, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onClearUpdateProgress");
                }
                if ((i & 2) != 0) {
                    z = false;
                }
                operateCallback.onClearUpdateProgress(str, z);
            }
        }

        void onCancel();

        void onClearEnd(boolean isClearCache);

        void onClearStart(boolean isClearCache);

        void onClearUpdateProgress(String strProgress, boolean isClearCache);

        void onDeleteEnd();

        void onDeleteStart();
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass2 extends Lambda implements Function1<View, Unit> {
        final Context $context;
        final String $packageName;

        AnonymousClass2(String str, Context context) {
            super(1);
            this.$packageName = str;
            this.$context = context;
        }

        private static final void m1489invoke$lambda0(final AppOperateView appOperateView, final String str, final Context context) {
            Intrinsics.checkNotNullParameter(appOperateView, "this$0");
            Intrinsics.checkNotNullParameter(str, "$packageName");
            Intrinsics.checkNotNullParameter(context, "$context");
            appOperateView.clearCache(str, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() throws Throwable {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() throws Throwable {
                    AppStorage appStorage = appOperateView.appRepository.getAppStorage(str);
                    AppOperateView appOperateView2 = appOperateView;
                    appStorage.clearSpace();
                    AppStorageCache.INSTANCE.saveAppStorage(appStorage);
                    appOperateView2.setAppDetailText();
                    ProviderUtil.notifyAppDataCleared(str);
                    context.startService(new Intent(context, (Class<?>) AppStorageService.class));
                }
            });
        }

        @Override
        public Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        public final void invoke2(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            AppOperateView.this.writeClearDataLog(this.$packageName);
            ProviderUtil.onClearData(this.$packageName);
            final AppOperateView appOperateView = AppOperateView.this;
            final String str = this.$packageName;
            final Context context = this.$context;
            ThreadPlugins.runInUIThread(new Runnable() {
                @Override
                public final void run() {
                    AppOperateView.AnonymousClass2.m1489invoke$lambda0(appOperateView, str, context);
                }
            }, 1000L);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass2 extends Lambda implements Function1<View, Unit> {
        final Context $context;
        final String $packageName;

        AnonymousClass2(String str, Context context) {
            super(1);
            this.$packageName = str;
            this.$context = context;
        }

        private static final void m1491invoke$lambda0(final AppOperateView appOperateView, final String str, final Context context) {
            Intrinsics.checkNotNullParameter(appOperateView, "this$0");
            Intrinsics.checkNotNullParameter(str, "$packageName");
            Intrinsics.checkNotNullParameter(context, "$context");
            appOperateView.clear(str, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() throws Throwable {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() throws Throwable {
                    AppStorage appStorage = appOperateView.appRepository.getAppStorage(str);
                    AppOperateView appOperateView2 = appOperateView;
                    appStorage.resetSpace();
                    AppStorageCache.INSTANCE.saveAppStorage(appStorage);
                    appOperateView2.setAppDetailText();
                    ProviderUtil.notifyAppDataCleared(str);
                    context.startService(new Intent(context, (Class<?>) AppStorageService.class));
                }
            });
        }

        @Override
        public Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        public final void invoke2(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            AppOperateView.this.writeClearDataLog(this.$packageName);
            ProviderUtil.onClearData(this.$packageName);
            final AppOperateView appOperateView = AppOperateView.this;
            final String str = this.$packageName;
            final Context context = this.$context;
            ThreadPlugins.runInUIThread(new Runnable() {
                @Override
                public final void run() {
                    AppOperateView.AnonymousClass2.m1491invoke$lambda0(appOperateView, str, context);
                }
            }, 1000L);
        }
    }

    public AppOperateView(final Context context, AppShortcut appShortcut, OperateCallback operateCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appShortcut, "appShortcut");
        Intrinsics.checkNotNullParameter(operateCallback, "callback");
        this.appShortcut = appShortcut;
        this.callback = operateCallback;
        this.appRepository = new AppRepository();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.app_operate_window_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(R.…rate_window_layout, null)");
        this.operateView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.app_operate_progress_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "operateView.findViewById…_operate_progress_layout)");
        this.appOperateProgressLayout = viewFindViewById;
        View viewFindViewById2 = this.operateView.findViewById(R.id.app_operate_msg_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "operateView.findViewById(R.id.app_operate_msg_tv)");
        this.appOperateMsgTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.operateView.findViewById(R.id.app_operate_clear_data_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "operateView.findViewById…p_operate_clear_data_btn)");
        this.appOperateClearDataBtn = (TextView) viewFindViewById3;
        View viewFindViewById4 = this.operateView.findViewById(R.id.app_operate_clear_cache_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "operateView.findViewById…_operate_clear_cache_btn)");
        this.appOperateClearCacheBtn = (TextView) viewFindViewById4;
        View viewFindViewById5 = this.operateView.findViewById(R.id.app_operate_delete_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "operateView.findViewById…d.app_operate_delete_btn)");
        this.appOperateDeleteBtn = (TextView) viewFindViewById5;
        View viewFindViewById6 = this.operateView.findViewById(R.id.split_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "operateView.findViewById(R.id.split_line)");
        this.splitLine = viewFindViewById6;
        View viewFindViewById7 = this.operateView.findViewById(R.id.split_line1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "operateView.findViewById(R.id.split_line1)");
        this.splitLine1 = viewFindViewById7;
        boolean z = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            AppConfig appConfig = ModelFactory.getAppUpdateModel().getAppConfig(this.appShortcut.getPackageName());
            Integer numValueOf = appConfig != null ? Integer.valueOf(appConfig.getPermission()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                ViewExtKt.gone(this.appOperateClearDataBtn);
                ViewExtKt.gone(this.appOperateClearCacheBtn);
                ViewExtKt.gone(this.appOperateDeleteBtn);
                ViewExtKt.gone(this.splitLine);
                ViewExtKt.gone(this.splitLine1);
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                ViewExtKt.visible(this.appOperateClearDataBtn);
                ViewExtKt.visible(this.appOperateClearCacheBtn);
                ViewExtKt.gone(this.appOperateDeleteBtn);
                ViewExtKt.visible(this.splitLine);
                ViewExtKt.visible(this.splitLine1);
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                ViewExtKt.gone(this.appOperateClearDataBtn);
                ViewExtKt.gone(this.appOperateClearCacheBtn);
                ViewExtKt.visible(this.appOperateDeleteBtn);
                ViewExtKt.visible(this.splitLine);
                ViewExtKt.visible(this.splitLine1);
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                ViewExtKt.visible(this.appOperateClearDataBtn);
                ViewExtKt.visible(this.appOperateClearCacheBtn);
                ViewExtKt.visible(this.appOperateDeleteBtn);
                ViewExtKt.visible(this.splitLine);
                ViewExtKt.visible(this.splitLine1);
            }
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        View viewFindViewById8 = this.operateView.findViewById(R.id.app_operate_app_bottom_group);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "operateView.findViewById…operate_app_bottom_group)");
        this.appOperateBottomLayout = viewFindViewById8;
        View viewFindViewById9 = this.operateView.findViewById(R.id.app_operate_app_detail_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "operateView.findViewById…pp_operate_app_detail_tv)");
        this.appOperateAppDetailTv = (TextView) viewFindViewById9;
        View viewFindViewById10 = this.operateView.findViewById(R.id.app_operate_icon_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "operateView.findViewById(R.id.app_operate_icon_iv)");
        ImageView imageView = (ImageView) viewFindViewById10;
        View viewFindViewById11 = this.operateView.findViewById(R.id.app_operate_app_name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "operateView.findViewById….app_operate_app_name_tv)");
        final String appName = this.appShortcut.getAppName();
        final String packageName = this.appShortcut.getPackageName();
        ((TextView) viewFindViewById11).setText(appName);
        String iconUrl = this.appShortcut.getIconUrl();
        Bitmap appIcon = this.appShortcut.getAppIcon();
        String str = iconUrl;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (z) {
            imageView.setImageBitmap(appIcon);
        } else {
            BitmapRequestBuilder<String, Bitmap> bitmapRequestBuilderDiskCacheStrategy = Glide.with(imageView.getContext()).load(iconUrl).asBitmap().centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE);
            Resources resources = imageView.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "appOperateIconIv.resources");
            bitmapRequestBuilderDiskCacheStrategy.error(BmpUtil.bitmap2Drawable(resources, appIcon)).into(imageView);
        }
        setAppDetailText();
        ZOnClickHelper.setOnClickListener(this.appOperateClearDataBtn, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppOperateView.m1476_init_$lambda1(this.f$0, packageName, context, appName, view);
            }
        });
        ViewExtKt.onClick(this.appOperateClearCacheBtn, new Function1<View, Unit>() {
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
                AppConfig appConfig2 = AppOperateView.this.appRepository.getAppConfig(packageName);
                if (appConfig2 == null || !(AppPermission.CLEAR_ONLY.getCode() == appConfig2.getPermission() || AppPermission.CLEAR_AND_DELETE.getCode() == appConfig2.getPermission())) {
                    CustomToast.showToast(context.getString(R.string.tip_could_not_clear));
                    AppOperateView.this.getCallback().onCancel();
                } else if (TextUtils.isEmpty(packageName)) {
                    AppOperateView.this.getCallback().onCancel();
                } else {
                    AppOperateView.this.showClearCacheDialog(context, packageName, appName);
                }
            }
        });
        ZOnClickHelper.setOnClickListener(this.appOperateDeleteBtn, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppOperateView.m1477_init_$lambda2(this.f$0, packageName, context, appName, view);
            }
        });
        this.operateView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppOperateView.m1478_init_$lambda3(this.f$0, view);
            }
        });
    }

    private static final void m1476_init_$lambda1(AppOperateView appOperateView, String str, Context context, String str2, View view) {
        Intrinsics.checkNotNullParameter(appOperateView, "this$0");
        Intrinsics.checkNotNullParameter(str, "$packageName");
        Intrinsics.checkNotNullParameter(context, "$context");
        AppConfig appConfig = appOperateView.appRepository.getAppConfig(str);
        if (appConfig == null || !(AppPermission.CLEAR_ONLY.getCode() == appConfig.getPermission() || AppPermission.CLEAR_AND_DELETE.getCode() == appConfig.getPermission())) {
            CustomToast.showToast(context.getString(R.string.tip_could_not_clear));
            appOperateView.callback.onCancel();
        } else if (TextUtils.isEmpty(str)) {
            appOperateView.callback.onCancel();
        } else {
            appOperateView.showClearDialog(context, str, str2);
        }
    }

    private static final void m1477_init_$lambda2(AppOperateView appOperateView, String str, Context context, String str2, View view) {
        Intrinsics.checkNotNullParameter(appOperateView, "this$0");
        Intrinsics.checkNotNullParameter(str, "$packageName");
        Intrinsics.checkNotNullParameter(context, "$context");
        AppConfig appConfig = appOperateView.appRepository.getAppConfig(str);
        if (appConfig == null || !appConfig.uninstallEnable()) {
            CustomToast.showToast(context.getString(R.string.tip_could_not_delete));
            appOperateView.callback.onCancel();
        } else if (TextUtils.isEmpty(str)) {
            appOperateView.callback.onCancel();
        } else {
            appOperateView.showDeleteDialog(context, str, str2);
        }
    }

    private static final void m1478_init_$lambda3(AppOperateView appOperateView, View view) {
        Intrinsics.checkNotNullParameter(appOperateView, "this$0");
        appOperateView.callback.onCancel();
    }

    private final void clear(final String packageName, final Function0<Unit> finallyBlocker) {
        onClearStart(false);
        AppStorageFileDataHelper.INSTANCE.clearAppAllData(packageName, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                ApplicationManager.clearAllData(packageName);
                if (Intrinsics.areEqual("com.zhitongyun.wifimanager", packageName) || Intrinsics.areEqual("com.xuehai.settings", packageName)) {
                    PolicyManager.getWifiPolicyProxy().resetNetworkSetting();
                }
            }
        }).subscribeOn(ThreadPlugins.fileScheduler()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() {
            @Override
            public final void run() {
                AppOperateView.m1479clear$lambda8(this.f$0, finallyBlocker);
            }
        }).subscribe(new MyObserver<String>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onNext(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass3) result);
                AppOperateView.this.onClearUpdateProgress(result, false);
            }
        });
    }

    private static final void m1479clear$lambda8(AppOperateView appOperateView, Function0 function0) {
        Intrinsics.checkNotNullParameter(appOperateView, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$finallyBlocker");
        appOperateView.onClearEnd(false);
        function0.invoke();
    }

    private final void clearCache(final String packageName, final Function0<Unit> finallyBlocker) {
        onClearStart(true);
        AppStorageFileDataHelper.INSTANCE.clearAppCacheData(packageName, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                if (Intrinsics.areEqual("com.zhitongyun.wifimanager", packageName) || Intrinsics.areEqual("com.xuehai.settings", packageName)) {
                    PolicyManager.getWifiPolicyProxy().resetNetworkSetting();
                }
            }
        }).subscribeOn(ThreadPlugins.fileScheduler()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() {
            @Override
            public final void run() {
                AppOperateView.m1480clearCache$lambda7(this.f$0, finallyBlocker);
            }
        }).subscribe(new MyObserver<String>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onNext(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass3) result);
                AppOperateView.this.onClearUpdateProgress(result, true);
            }
        });
    }

    private static final void m1480clearCache$lambda7(AppOperateView appOperateView, Function0 function0) {
        Intrinsics.checkNotNullParameter(appOperateView, "this$0");
        Intrinsics.checkNotNullParameter(function0, "$finallyBlocker");
        appOperateView.onClearEnd(true);
        function0.invoke();
    }

    private final void delete(final String packageName) {
        onDeleteStart();
        Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return AppOperateView.m1481delete$lambda5(packageName);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() {
            @Override
            public final void run() {
                AppOperateView.m1482delete$lambda6(this.f$0);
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

    private static final Boolean m1481delete$lambda5(String str) {
        Intrinsics.checkNotNullParameter(str, "$packageName");
        XhApplication xhApplication = XhApplication.getInstance();
        Intrinsics.checkNotNullExpressionValue(xhApplication, "getInstance()");
        boolean zUnInstallSystemApp = false;
        if (AppUtil.isSystemApp(xhApplication, str)) {
            zUnInstallSystemApp = RootSysProcess.unInstallSystemApp(XhApplication.getInstance(), str);
        } else if (PolicyManager.getApplicationPolicyProxy().uninstallApplication(str) && DeviceSupportCompat.INSTANCE.isDeviceSupport() && DeviceModelUtil.isSMP620() && TextUtils.equals(str, "com.xh.arespunc")) {
            MyLog.d("ApplicationPolicyProxy", "卸载响应APP，设置为禁用响应APP后的状态");
            AppUpdateTask appUpdateTask = ModelFactory.getAppUpdateModel().getAppUpdateTask(str);
            if (appUpdateTask != null) {
                appUpdateTask.setStatus(1);
            }
            ModelFactory.getAppUpdateModel().saveAppUpdateTask(appUpdateTask);
            AppProgressHandler.INSTANCE.getInstance().post(str, 1, 0);
        }
        return Boolean.valueOf(zUnInstallSystemApp);
    }

    private static final void m1482delete$lambda6(AppOperateView appOperateView) {
        Intrinsics.checkNotNullParameter(appOperateView, "this$0");
        appOperateView.onDeleteEnd();
    }

    private static final void m1483hideProgress$lambda4(AppOperateView appOperateView, View view) {
        Intrinsics.checkNotNullParameter(appOperateView, "this$0");
        appOperateView.callback.onCancel();
    }

    private final void onClearEnd(boolean isClearCache) {
        hideProgress();
        this.callback.onClearEnd(isClearCache);
    }

    private final void onClearStart(boolean isClearCache) {
        showProgress("正在清除" + (isClearCache ? "缓存" : "数据") + ", 请稍后...");
        this.callback.onClearStart(isClearCache);
    }

    private final void onClearUpdateProgress(String strProgress, boolean isClearCache) {
        setPercentProgress("正在清除" + (isClearCache ? "缓存" : "数据") + strProgress + ", 请稍后...");
        this.callback.onClearUpdateProgress(strProgress, isClearCache);
    }

    private final void onDeleteEnd() {
        hideProgress();
        this.callback.onDeleteEnd();
    }

    private final void onDeleteStart() {
        showProgress("正在删除应用, 请稍后...");
        this.callback.onDeleteStart();
    }

    private final void setAppDetailText() {
        String packageName = this.appShortcut.getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        String versionName = this.appShortcut.getVersionName();
        String str = versionName != null ? versionName : "";
        long packageSize = this.appShortcut.getPackageSize();
        long usedSpace = this.appRepository.getAppStorage(packageName).getUsedSpace();
        TextView textView = this.appOperateAppDetailTv;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("版本：" + str + "    软件：" + FormatUtil.toByteUnit(packageSize, 0) + "    缓存：" + FormatUtil.toByteUnit(usedSpace, 0), Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        textView.setText(str2);
    }

    private final void showClearCacheDialog(Context context, String packageName, String defaultName) {
        DialogProvider.Builder builder = new DialogProvider.Builder();
        Object[] objArr = new Object[1];
        if (defaultName == null) {
            defaultName = packageName;
        }
        objArr[0] = ApplicationManager.getAppNameHasDefault(packageName, defaultName);
        DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.positive$default(DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(builder, ZStringUtil.format("是否清除%s相关缓存", objArr), 0, 2, null), null, new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
            }
        }, 1, null), null, new AnonymousClass2(packageName, context), 1, null), context, null, 2, null).show();
    }

    private final void showClearDialog(Context context, String packageName, String defaultName) {
        DialogProvider.Builder builder = new DialogProvider.Builder();
        Object[] objArr = new Object[1];
        if (defaultName == null) {
            defaultName = packageName;
        }
        objArr[0] = ApplicationManager.getAppNameHasDefault(packageName, defaultName);
        DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.positive$default(DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(builder, ZStringUtil.format("是否清除%s相关数据", objArr), 0, 2, null), null, new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
            }
        }, 1, null), null, new AnonymousClass2(packageName, context), 1, null), context, null, 2, null).show();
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
        DialogProvider.Builder.buildCustomDialog$default(DialogProvider.Builder.positive$default(DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(builder, ZStringUtil.format("是否卸载应用%s", objArr), 0, 2, null), null, new Function1<View, Unit>() {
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
                AppOperateView.this.writeDeleteAppLog(packageName);
                AppOperateView.this.delete(packageName);
            }
        }, 1, null), context, null, 2, null).show();
    }

    private final void writeClearDataLog(String packageName) {
        writeLog(FilePath.KEEP_DIR + '/' + SessionData.getUserId() + "_clear.log", packageName);
    }

    private final void writeDeleteAppLog(String packageName) {
        writeLog(FilePath.KEEP_DIR + '/' + SessionData.getUserId() + "_delete.log", packageName);
    }

    private final void writeLog(String filePath, String log) {
        if (SessionData.getUserId() > 0) {
            String str = ZStringUtil.format("%s --> %s\n", DateUtil.timeMillisToString$default(System.currentTimeMillis(), "yyyy-MM-dd HH:mm:ss ", null, 4, null), log);
            File file = new File(filePath);
            Intrinsics.checkNotNullExpressionValue(str, "data");
            FileUtil.writeToFile(file, str, 307200L);
        }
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
                AppOperateView.m1483hideProgress$lambda4(this.f$0, view);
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
