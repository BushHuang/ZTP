package com.xuehai.launcher.message.notification;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.xh.view.util.DisplayUtil;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.message.R;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 $2\u00020\u0001:\u0002$%B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0015J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0016\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\fJ\b\u0010 \u001a\u00020\u0015H\u0002J\u0018\u0010!\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\fH\u0003J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010#\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/xuehai/launcher/message/notification/BannerNotification;", "", "()V", "baseContext", "Landroid/content/Context;", "gd", "Landroid/view/GestureDetector;", "handler", "Landroid/os/Handler;", "mContentView", "Landroid/view/View;", "mDatas", "Lcom/xuehai/launcher/message/notification/NotificationEntity;", "runnable", "Ljava/lang/Runnable;", "windowManager", "Landroid/view/WindowManager;", "amendTime", "", "showTime", "cancel", "", "id", "", "cancelAll", "getLayoutParams", "Landroid/view/WindowManager$LayoutParams;", "context", "isAutoClose", "", "notify", "data", "removeContentView", "setContent", "show", "showImmediately", "Companion", "OnGestureListenerAdapter", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BannerNotification {

    public static final Companion INSTANCE = new Companion(null);
    private static volatile BannerNotification mNotification;
    private final Context baseContext;
    private final GestureDetector gd;
    private final Handler handler;
    private View mContentView;
    private NotificationEntity mDatas;
    private final Runnable runnable;
    private final WindowManager windowManager;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/xuehai/launcher/message/notification/BannerNotification$Companion;", "", "()V", "mNotification", "Lcom/xuehai/launcher/message/notification/BannerNotification;", "getInstance", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final BannerNotification getInstance() {
            BannerNotification bannerNotification;
            BannerNotification bannerNotification2 = BannerNotification.mNotification;
            if (bannerNotification2 != null) {
                return bannerNotification2;
            }
            synchronized (BannerNotification.class) {
                bannerNotification = BannerNotification.mNotification;
                if (bannerNotification == null) {
                    bannerNotification = new BannerNotification();
                    Companion companion = BannerNotification.INSTANCE;
                    BannerNotification.mNotification = bannerNotification;
                }
            }
            return bannerNotification;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J,\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J,\u0010\u000f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/message/notification/BannerNotification$OnGestureListenerAdapter;", "Landroid/view/GestureDetector$OnGestureListener;", "()V", "onDown", "", "e", "Landroid/view/MotionEvent;", "onFling", "e1", "e2", "velocityX", "", "velocityY", "onLongPress", "", "onScroll", "distanceX", "distanceY", "onShowPress", "onSingleTapUp", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static class OnGestureListenerAdapter implements GestureDetector.OnGestureListener {
        @Override
        public boolean onDown(MotionEvent e) {
            return false;
        }

        @Override
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            return false;
        }

        @Override
        public void onLongPress(MotionEvent e) {
        }

        @Override
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
            return false;
        }

        @Override
        public void onShowPress(MotionEvent e) {
        }

        @Override
        public boolean onSingleTapUp(MotionEvent e) {
            return false;
        }
    }

    public BannerNotification() {
        BaseApplication companion = BaseApplication.INSTANCE.getInstance();
        this.baseContext = companion;
        Object systemService = companion.getSystemService("window");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        this.windowManager = (WindowManager) systemService;
        this.handler = new Handler(Looper.getMainLooper());
        this.runnable = new Runnable() {
            @Override
            public final void run() {
                BannerNotification.m1102runnable$lambda0(this.f$0);
            }
        };
        this.gd = new GestureDetector(this.baseContext, new OnGestureListenerAdapter() {
            @Override
            public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                NotificationEntity notificationEntity = this.this$0.mDatas;
                if (!(notificationEntity != null && notificationEntity.getOngoing()) && velocityY < 0.0f) {
                    this.this$0.removeContentView();
                }
                return false;
            }

            @Override
            public boolean onSingleTapUp(MotionEvent e) throws PendingIntent.CanceledException {
                PendingIntent contentIntent;
                NotificationEntity notificationEntity = this.this$0.mDatas;
                if (notificationEntity != null && (contentIntent = notificationEntity.getContentIntent()) != null) {
                    contentIntent.send();
                }
                NotificationEntity notificationEntity2 = this.this$0.mDatas;
                boolean z = false;
                if (notificationEntity2 != null && !notificationEntity2.getAutoCancel()) {
                    z = true;
                }
                if (!z) {
                    this.this$0.removeContentView();
                }
                return true;
            }
        }, this.handler);
    }

    private final long amendTime(long showTime) {
        if (showTime < 3000) {
            return 3000L;
        }
        return showTime;
    }

    private static final void m1096cancel$lambda2(BannerNotification bannerNotification, int i) {
        Intrinsics.checkNotNullParameter(bannerNotification, "this$0");
        NotificationEntity notificationEntity = bannerNotification.mDatas;
        boolean z = false;
        if (notificationEntity != null && notificationEntity.getId() == i) {
            z = true;
        }
        if (z) {
            bannerNotification.removeContentView();
        }
    }

    private static final void m1097cancelAll$lambda3(BannerNotification bannerNotification) {
        Intrinsics.checkNotNullParameter(bannerNotification, "this$0");
        bannerNotification.removeContentView();
    }

    @JvmStatic
    public static final BannerNotification getInstance() {
        return INSTANCE.getInstance();
    }

    private final WindowManager.LayoutParams getLayoutParams(WindowManager windowManager, Context context) {
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(Build.VERSION.SDK_INT >= 26 ? 2038 : 2003, 40);
        layoutParams.width = (point.x - (DisplayUtil.dp2px(context, 56.0f) * 2)) + 46;
        layoutParams.height = -2;
        layoutParams.windowAnimations = R.style.windowAnimation;
        layoutParams.format = -3;
        layoutParams.gravity = 49;
        return layoutParams;
    }

    private final boolean isAutoClose(long showTime) {
        return showTime != Long.MAX_VALUE;
    }

    private static final void m1101notify$lambda1(NotificationEntity notificationEntity, BannerNotification bannerNotification, Context context) {
        Intrinsics.checkNotNullParameter(notificationEntity, "$data");
        Intrinsics.checkNotNullParameter(bannerNotification, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        MyLog.d("[Lc]::Debug", "展示banner通知：" + notificationEntity);
        try {
            bannerNotification.removeContentView();
            bannerNotification.setContent(context, notificationEntity);
            bannerNotification.show(notificationEntity.getDuration());
        } catch (Throwable th) {
            MyLog.w("[Lc]::Debug", "展示banner通知发生异常：" + notificationEntity, th);
        }
    }

    private final void removeContentView() {
        View view = this.mContentView;
        try {
            if (view == null) {
                this.mDatas = null;
            } else {
                try {
                    this.windowManager.removeViewImmediate(view);
                } catch (Exception unused) {
                    MyLog.d("[Lc]::Debug", "view已被移除");
                }
            }
        } finally {
            this.mContentView = null;
            this.mDatas = null;
        }
    }

    private static final void m1102runnable$lambda0(BannerNotification bannerNotification) {
        Intrinsics.checkNotNullParameter(bannerNotification, "this$0");
        bannerNotification.removeContentView();
    }

    private final void setContent(Context context, NotificationEntity data) {
        View viewInflate = this.mContentView;
        if (viewInflate == null) {
            viewInflate = LayoutInflater.from(BaseApplication.INSTANCE.getInstance()).inflate(R.layout.message_notification_banner_layout, (ViewGroup) null);
            this.mContentView = viewInflate;
        }
        viewInflate.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return BannerNotification.m1103setContent$lambda5(this.f$0, view, motionEvent);
            }
        });
        this.mDatas = data;
        if (data.getSmallIconBmp() != null) {
            ((ImageView) viewInflate.findViewById(R.id.ivIcon)).setImageBitmap(data.getSmallIconBmp());
        } else if (data.getSmallIcon() > 0) {
            ((ImageView) viewInflate.findViewById(R.id.ivIcon)).setImageDrawable(ContextCompat.getDrawable(context, data.getSmallIcon()));
        } else {
            ((ImageView) viewInflate.findViewById(R.id.ivIcon)).setImageBitmap(ApplicationManager.getAppIcon(data.getPackageName()));
        }
        ((TextView) viewInflate.findViewById(R.id.tvAppName)).setText(data.getAppName());
        ((TextView) viewInflate.findViewById(R.id.tvTitle)).setText(data.getTitle());
        ((TextView) viewInflate.findViewById(R.id.tvContent)).setText(data.getContent());
    }

    private static final boolean m1103setContent$lambda5(BannerNotification bannerNotification, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(bannerNotification, "this$0");
        bannerNotification.gd.onTouchEvent(motionEvent);
        return true;
    }

    private final void show(long showTime) {
        showImmediately();
        BuryDetail.INSTANCE.bannerNotificationTime(isAutoClose(showTime));
        if (isAutoClose(showTime)) {
            this.handler.removeCallbacks(this.runnable);
            this.handler.postDelayed(this.runnable, amendTime(showTime));
        }
    }

    private final void showImmediately() {
        try {
            WindowManager windowManager = this.windowManager;
            View view = this.mContentView;
            WindowManager windowManager2 = this.windowManager;
            Context context = XhBaseApplication.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            windowManager.addView(view, getLayoutParams(windowManager2, context));
        } catch (Throwable th) {
            MyLog.d("[Lc]::Debug", "添加view错误，可能没有悬浮窗权限：" + th);
        }
    }

    public final void cancel(final int id) {
        this.handler.post(new Runnable() {
            @Override
            public final void run() {
                BannerNotification.m1096cancel$lambda2(this.f$0, id);
            }
        });
    }

    public final void cancelAll() {
        this.handler.post(new Runnable() {
            @Override
            public final void run() {
                BannerNotification.m1097cancelAll$lambda3(this.f$0);
            }
        });
    }

    public final void notify(final Context context, final NotificationEntity data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.handler.post(new Runnable() {
            @Override
            public final void run() {
                BannerNotification.m1101notify$lambda1(data, this, context);
            }
        });
    }
}
