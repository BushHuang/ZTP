package com.xuehai.launcher.user.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.download.DownloadExtKt;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.IconCache;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.ZOptional;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.user.utils.LogoWidget;
import com.xuehai.provider.core.db.CPVDRemoteConfig;
import com.zaze.utils.EncryptionUtil;
import com.zaze.utils.FileUtil;
import io.reactivex.Observable;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ^\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00060\f2#\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fJ$\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00130\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/user/utils/LogoWidget;", "", "()V", "TAG", "", "addClearListener", "", "view", "Landroid/view/View;", "isClearData", "", "positive", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "v", "negative", "loadLogo", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/data/util/ZOptional;", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "defaultLogoRes", "", "loadLogoBmp", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LogoWidget {
    public static final LogoWidget INSTANCE = new LogoWidget();
    private static final String TAG = "LogoWidget";

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<View, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        private static final void m1457invoke$lambda0() {
            LauncherUtil.INSTANCE.clearDataAndExit();
        }

        @Override
        public Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        public final void invoke2(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            ThreadPlugins.runInFileThread(new Runnable() {
                @Override
                public final void run() {
                    LogoWidget.AnonymousClass1.m1457invoke$lambda0();
                }
            });
        }
    }

    private LogoWidget() {
    }

    public static void addClearListener$default(LogoWidget logoWidget, View view, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        logoWidget.addClearListener(view, z);
    }

    private static final boolean m1454addClearListener$lambda1(boolean z, final Function1 function1, View view, final Function1 function12, View view2) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(function12, "$positive");
        if (z) {
            BuryDetail.onClick("10000");
            DialogProvider.Builder builderCancelable = DialogProvider.Builder.positive$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), "清除平台相关数据", 0, 2, null), null, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view3) {
                    invoke2(view3);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view3) {
                    Intrinsics.checkNotNullParameter(view3, "it");
                    MyLog.i("LogoWidget", "长按点击确认清除平台相关数据");
                    function12.invoke(view3);
                }
            }, 1, null).cancelable(true);
            if (function1 != null) {
                DialogProvider.Builder.negative$default(builderCancelable, null, new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view3) {
                        invoke2(view3);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view3) {
                        Intrinsics.checkNotNullParameter(view3, "it");
                        function1.invoke(view3);
                    }
                }, 1, null);
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "view.context");
            DialogProvider.Builder.buildCustomDialog$default(builderCancelable, context, null, 2, null).show();
        }
        return true;
    }

    private static final ZOptional m1456loadLogo$lambda0(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "$context");
        return ZOptional.ofNullable(INSTANCE.loadLogoBmp(context, i));
    }

    private final Bitmap loadLogoBmp(Context context, int defaultLogoRes) throws InterruptedException {
        String string;
        try {
            String config = CPVDRemoteConfig.getConfig("launcherIcon");
            String str = config;
            string = str == null || str.length() == 0 ? (String) null : new JSONObject(config).getString("logoIcon");
        } catch (Exception e) {
            e.printStackTrace();
            string = (String) null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = string;
        if (!(str2 == null || str2.length() == 0)) {
            StringBuilder sb = new StringBuilder();
            sb.append(FilePath.DOWNLOAD_IMG_DIR);
            sb.append('/');
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String lowerCase = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            sb.append(EncryptionUtil.getMD5(lowerCase));
            sb.append(".logo");
            String string2 = sb.toString();
            objectRef.element = IconCache.buildMediaIcon$default(IconCache.INSTANCE, string2, 0, 0, 6, null);
            if (objectRef.element == 0) {
                LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), string, null, 2, null);
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                FileUtil.deleteFile(string2);
                DownloadExtKt.setSavePath(builderUrl$default, string2);
                DownloadExtKt.setDownloadCallback(builderUrl$default, new DownloadCallback() {
                    @Override
                    public void onFailed(int id, int code, String s, String savePath) {
                        Intrinsics.checkNotNullParameter(savePath, "savePath");
                        countDownLatch.countDown();
                    }

                    @Override
                    public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
                    }

                    @Override
                    public void onStart(int id) {
                    }

                    @Override
                    public void onSuccess(int id, String s, String savePath) {
                        Intrinsics.checkNotNullParameter(savePath, "savePath");
                        objectRef.element = IconCache.buildMediaIcon$default(IconCache.INSTANCE, savePath, 0, 0, 6, null);
                        countDownLatch.countDown();
                    }
                });
                DownloadManager.downloadFromBox$default(DownloadManager.INSTANCE, builderUrl$default.build(), null, 2, null);
                countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
            }
        }
        if (objectRef.element == 0) {
            objectRef.element = BitmapFactory.decodeResource(context.getResources(), defaultLogoRes);
        }
        return (Bitmap) objectRef.element;
    }

    public final void addClearListener(View view, boolean isClearData) {
        Intrinsics.checkNotNullParameter(view, "view");
        addClearListener(view, isClearData, AnonymousClass1.INSTANCE, null);
    }

    public final void addClearListener(final View view, final boolean isClearData, final Function1<? super View, Unit> positive, final Function1<? super View, Unit> negative) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(positive, "positive");
        view.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view2) {
                return LogoWidget.m1454addClearListener$lambda1(isClearData, negative, view, positive, view2);
            }
        });
    }

    public final Observable<ZOptional<Bitmap>> loadLogo(final Context context, final int defaultLogoRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Observable<ZOptional<Bitmap>> observableSubscribeOn = Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return LogoWidget.m1456loadLogo$lambda0(context, defaultLogoRes);
            }
        }).subscribeOn(ThreadPlugins.fileScheduler());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "fromCallable {\n         …dPlugins.fileScheduler())");
        return observableSubscribeOn;
    }
}
