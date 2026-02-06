package com.xuehai.launcher.message.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import androidx.core.app.NotificationManagerCompat;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.IconCache;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ApplicationUtil;
import com.xuehai.launcher.data.util.TimeUtils;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.message.R;
import com.xuehai.launcher.message.notification.NotificationEntity;
import com.xuehai.platform.notification.XhNotificationConfig;
import com.xuehai.platform.notification.XhNotificationManager;
import com.xuehai.provider.utils.notification.XhNotification;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Function;
import java.util.List;

public class NotificationUtil {
    private static final float ICON_SIZE = 36.0f;
    private static final String TAG = "[Lc]::notification";

    public static boolean areNotificationsEnabled(Context context) {
        if (SessionData.isStudentLauncher() && DeviceSupportCompat.INSTANCE.isUseXhNotificationDevice()) {
            return false;
        }
        return NotificationManagerCompat.from(context).areNotificationsEnabled();
    }

    public static void cancel(Context context, int i) {
        MyLog.d("[Lc]::Debug", "收到移除通知: " + i);
        if (areNotificationsEnabled(context)) {
            NotificationManagerCompat.from(context).cancel(i);
        } else {
            BannerNotification.getInstance().cancel(i);
        }
    }

    public static void cancelAll(Context context) {
        NotificationManagerCompat.from(context).cancelAll();
        BannerNotification.getInstance().cancelAll();
    }

    static void lambda$showAllNoReadNotificationBySystem$2(ObservableEmitter observableEmitter) throws Exception {
        observableEmitter.onNext(ModelFactory.getNotificationModel().getNoRead(null));
        observableEmitter.onComplete();
    }

    static void lambda$showLatelyNoReadNotificationByBanner$0(ObservableEmitter observableEmitter) throws Exception {
        AppNotification latelyAppNotification = ModelFactory.getNotificationModel().getLatelyAppNotification();
        if (latelyAppNotification != null) {
            observableEmitter.onNext(latelyAppNotification);
        }
        observableEmitter.onComplete();
    }

    private static Bitmap loadIcon(Context context, String str) {
        return IconCache.INSTANCE.loadIconByGlide(str, 36.0f, 36.0f);
    }

    private static Observable<NotificationEntity> showAllNoReadNotificationBySystem(final Context context) {
        return Observable.create(new ObservableOnSubscribe() {
            @Override
            public final void subscribe(ObservableEmitter observableEmitter) throws Exception {
                NotificationUtil.lambda$showAllNoReadNotificationBySystem$2(observableEmitter);
            }
        }).concatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return NotificationUtil.showNotificationsByRx(context, (List) obj);
            }
        });
    }

    private static Observable<NotificationEntity> showLatelyNoReadNotificationByBanner(final Context context) {
        return Observable.create(new ObservableOnSubscribe() {
            @Override
            public final void subscribe(ObservableEmitter observableEmitter) throws Exception {
                NotificationUtil.lambda$showLatelyNoReadNotificationByBanner$0(observableEmitter);
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).concatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return NotificationUtil.showNotificationByRx(context, (AppNotification) obj);
            }
        });
    }

    public static Observable<NotificationEntity> showNoReadNotification(Context context) {
        return areNotificationsEnabled(context) ? showAllNoReadNotificationBySystem(context) : showLatelyNoReadNotificationByBanner(context);
    }

    public static Observable<NotificationEntity> showNotification(final Context context, NotificationEntity notificationEntity) {
        Observable<NotificationEntity> observableJust = Observable.just(notificationEntity);
        if (!notificationEntity.isEffective()) {
            return observableJust;
        }
        if (!Permission.checkPermission(16384L)) {
            MyLog.i("[Lc]::notification", "客户端权限 Permission.NOTIFICATION 已关闭");
            return observableJust;
        }
        final String packageName = notificationEntity.getPackageName();
        final PackageInfo packageInfo = ApplicationUtil.getPackageInfo(packageName);
        long j = packageInfo == null ? 0L : packageInfo.versionCode;
        XhNotificationConfig notificationConfig = XhNotificationManager.getNotificationConfig(context, packageName);
        if (notificationConfig != null) {
            if (notificationConfig.isForbidden()) {
                MyLog.w("[Lc]::notification", "配置禁用通知: " + notificationConfig);
                return observableJust;
            }
            Pair<Long, Boolean> clientJudge = notificationConfig.getClientJudge();
            if (((Boolean) clientJudge.second).booleanValue() && ((Long) clientJudge.first).longValue() <= j && ApplicationUtil.isAppRunning(packageName)) {
                MyLog.w("[Lc]::notification", "交由应用决定是否显示通知: " + notificationConfig);
                return observableJust;
            }
            notificationEntity.setDefaults(notificationConfig.getDefaults());
        }
        return observableJust.observeOn(ThreadPlugins.ioScheduler()).map(new Function<NotificationEntity, NotificationEntity>() {
            @Override
            public NotificationEntity apply(NotificationEntity notificationEntity2) throws Exception {
                ContextWrapper contextWrapper;
                PackageInfo packageInfo2;
                if (Build.VERSION.SDK_INT < 23 || (packageInfo2 = packageInfo) == null || packageInfo2.applicationInfo == null) {
                    notificationEntity2.setSmallIcon(R.mipmap.ic_launcher);
                    contextWrapper = new ContextWrapper(context);
                } else {
                    contextWrapper = new ContextWrapper(context) {
                        @Override
                        public ApplicationInfo getApplicationInfo() {
                            return packageInfo.applicationInfo;
                        }

                        @Override
                        public AssetManager getAssets() {
                            return getResources().getAssets();
                        }

                        @Override
                        public String getPackageName() {
                            return packageName;
                        }

                        @Override
                        public Resources getResources() {
                            try {
                                return context.getPackageManager().getResourcesForApplication(packageName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                return super.getResources();
                            }
                        }
                    };
                    if (notificationEntity2.getSmallIconBmp() == null) {
                        notificationEntity2.setSmallIconBmp(ApplicationManager.getAppIcon(packageName));
                    }
                }
                if (!NotificationUtil.areNotificationsEnabled(context) || notificationEntity2.getOnlyBanner()) {
                    BannerNotification.getInstance().notify(contextWrapper, notificationEntity2);
                } else {
                    NotificationUtil.showSystemNotification(contextWrapper, notificationEntity2);
                }
                return notificationEntity2;
            }
        });
    }

    public static Observable<NotificationEntity> showNotification(Context context, XhNotification xhNotification) {
        ComponentName component;
        Intent intent = xhNotification.getIntent();
        String packageName = xhNotification.getPackageName();
        PendingIntent activity = null;
        if (intent != null) {
            if (packageName == null && (packageName = intent.getPackage()) == null && (component = intent.getComponent()) != null) {
                packageName = component.getPackageName();
            }
            int intentType = xhNotification.getIntentType();
            if (intentType == 0) {
                intent.addFlags(268435456);
                activity = PendingIntent.getActivity(context, 0, intent, 134217728);
            } else if (intentType == 1) {
                activity = PendingIntent.getBroadcast(context, 0, intent, 134217728);
            }
        }
        return showNotification(context, new NotificationEntity.Builder().copy(xhNotification).onlyBanner(true).packageName(packageName).contentIntent(activity).build());
    }

    public static Observable<NotificationEntity> showNotificationByRx(Context context, AppNotification appNotification) {
        PendingIntent pendingIntentCreateContentIntent = NotificationStateChangeReceiver.INSTANCE.createContentIntent(context, appNotification.getId().longValue());
        return showNotification(context, new NotificationEntity.Builder().copy(appNotification).contentIntent(pendingIntentCreateContentIntent).deleteIntent(NotificationStateChangeReceiver.INSTANCE.createDeleteIntent(context, appNotification.getId().longValue())).build());
    }

    public static Observable<NotificationEntity> showNotificationsByRx(final Context context, List<AppNotification> list) {
        return Observable.fromIterable(list).concatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return NotificationUtil.showNotificationByRx(context, (AppNotification) obj);
            }
        });
    }

    private static void showSystemNotification(Context context, NotificationEntity notificationEntity) {
        MyLog.i("[Lc]::notification", "显示系统通知:" + notificationEntity);
        RemoteViews remoteViews = new RemoteViews(BaseApplication.INSTANCE.getInstance().getPackageName(), R.layout.message_notification_layout);
        Bitmap largeIcon = notificationEntity.getLargeIcon();
        if (largeIcon == null && !TextUtils.isEmpty(notificationEntity.getIconUrl())) {
            largeIcon = loadIcon(context, notificationEntity.getIconUrl());
        }
        if (largeIcon == null) {
            largeIcon = ApplicationManager.getAppIconHasDefault(notificationEntity.getPackageName());
        }
        remoteViews.setImageViewBitmap(R.id.message_notification_icon, largeIcon);
        remoteViews.setTextViewText(R.id.message_notification_title, notificationEntity.getTitle());
        remoteViews.setTextViewText(R.id.message_notification_content, notificationEntity.getContent());
        remoteViews.setTextViewText(R.id.message_notification_arrive_time, TimeUtils.formatTime(notificationEntity.getTime()));
        long count = notificationEntity.getCount();
        if (count > 0) {
            remoteViews.setViewVisibility(R.id.message_notification_count, 0);
            remoteViews.setTextViewText(R.id.message_notification_count, String.valueOf(count));
        } else {
            remoteViews.setViewVisibility(R.id.message_notification_count, 8);
        }
        int id = notificationEntity.getId();
        Notification.Builder ongoing = new Notification.Builder(context).setWhen(System.currentTimeMillis()).setContentIntent(notificationEntity.getContentIntent()).setDeleteIntent(notificationEntity.getDeleteIntent()).setDefaults(notificationEntity.getDefaults()).setPriority(1).setAutoCancel(notificationEntity.getAutoCancel()).setOngoing(notificationEntity.getOngoing());
        if (Build.VERSION.SDK_INT >= 24) {
            ongoing.setCustomContentView(remoteViews);
        } else {
            ongoing.setContent(remoteViews);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String str = id + "";
            NotificationChannel notificationChannel = new NotificationChannel(str, !TextUtils.isEmpty(notificationEntity.getTitle()) ? notificationEntity.getTitle() : "", 4);
            notificationChannel.setDescription(TextUtils.isEmpty(notificationEntity.getContent()) ? "" : notificationEntity.getContent());
            ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(notificationChannel);
            ongoing.setChannelId(str);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            Bitmap smallIconBmp = notificationEntity.getSmallIconBmp();
            if (smallIconBmp != null) {
                ongoing.setSmallIcon(Icon.createWithBitmap(smallIconBmp));
            } else {
                ongoing.setSmallIcon(Icon.createWithResource(context, notificationEntity.getSmallIcon()));
            }
        } else {
            ongoing.setSmallIcon(notificationEntity.getSmallIcon());
        }
        NotificationManagerCompat.from(context).notify(id, ongoing.build());
    }
}
