package com.xuehai.launcher.message.notification;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.provider.utils.notification.XhNotification;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u00020\u0001:\u0001KB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010I\u001a\u00020\nJ\b\u0010J\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u001a\u0010%\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001a\"\u0004\b'\u0010\u001cR\u001c\u0010(\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\bR\u001a\u0010+\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010 \"\u0004\b-\u0010\"R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\f\"\u0004\b6\u0010\u000eR\u001a\u00107\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\f\"\u0004\b9\u0010\u000eR\u001c\u0010:\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0006\"\u0004\b<\u0010\bR\u001a\u0010=\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010 \"\u0004\b?\u0010\"R\u001c\u0010@\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u00101\"\u0004\bB\u00103R\u001a\u0010C\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001a\"\u0004\bE\u0010\u001cR\u001c\u0010F\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0006\"\u0004\bH\u0010\b¨\u0006L"}, d2 = {"Lcom/xuehai/launcher/message/notification/NotificationEntity;", "", "()V", "appName", "", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "autoCancel", "", "getAutoCancel", "()Z", "setAutoCancel", "(Z)V", "content", "getContent", "setContent", "<set-?>", "Landroid/app/PendingIntent;", "contentIntent", "getContentIntent", "()Landroid/app/PendingIntent;", "count", "", "getCount", "()J", "setCount", "(J)V", "defaults", "", "getDefaults", "()I", "setDefaults", "(I)V", "deleteIntent", "getDeleteIntent", "duration", "getDuration", "setDuration", "iconUrl", "getIconUrl", "setIconUrl", "id", "getId", "setId", "largeIcon", "Landroid/graphics/Bitmap;", "getLargeIcon", "()Landroid/graphics/Bitmap;", "setLargeIcon", "(Landroid/graphics/Bitmap;)V", "ongoing", "getOngoing", "setOngoing", "onlyBanner", "getOnlyBanner", "setOnlyBanner", "packageName", "getPackageName", "setPackageName", "smallIcon", "getSmallIcon", "setSmallIcon", "smallIconBmp", "getSmallIconBmp", "setSmallIconBmp", "time", "getTime", "setTime", "title", "getTitle", "setTitle", "isEffective", "toString", "Builder", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotificationEntity {
    private String appName;
    private String content;
    private PendingIntent contentIntent;
    private long count;
    private PendingIntent deleteIntent;
    private long duration;
    private String iconUrl;
    private int id;
    private Bitmap largeIcon;
    private boolean ongoing;
    private boolean onlyBanner;
    private String packageName;
    private Bitmap smallIconBmp;
    private long time;
    private String title;
    private int smallIcon = -1;
    private boolean autoCancel = true;
    private int defaults = -1;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!J\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\"J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000eJ\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0007J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0007J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000eJ\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\fJ\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/message/notification/NotificationEntity$Builder;", "", "()V", "appName", "", "getAppName$annotations", "autoCancel", "", "content", "contentIntent", "Landroid/app/PendingIntent;", "count", "", "defaults", "", "deleteIntent", "duration", "iconUrl", "id", "largeIcon", "Landroid/graphics/Bitmap;", "ongoing", "onlyBanner", "packageName", "smallIcon", "smallIconBmp", "time", "title", "build", "Lcom/xuehai/launcher/message/notification/NotificationEntity;", "intent", "copy", "notification", "Lcom/xuehai/launcher/common/data/entity/AppNotification;", "Lcom/xuehai/provider/utils/notification/XhNotification;", "bool", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Builder {
        private String appName;
        private boolean autoCancel;
        private String content;
        private PendingIntent contentIntent;
        private long count;
        private PendingIntent deleteIntent;
        private long duration;
        private String iconUrl;
        private int id;
        private Bitmap largeIcon;
        private boolean ongoing;
        private boolean onlyBanner;
        private String packageName;
        private Bitmap smallIconBmp;
        private long time;
        private String title;
        private int smallIcon = -1;
        private int defaults = -4;

        @Deprecated(message = "")
        private static void getAppName$annotations() {
        }

        public final Builder appName(String appName) {
            this.appName = appName;
            return this;
        }

        public final Builder autoCancel(boolean autoCancel) {
            this.autoCancel = autoCancel;
            return this;
        }

        public final NotificationEntity build() {
            NotificationEntity notificationEntity = new NotificationEntity();
            notificationEntity.setId(this.id);
            notificationEntity.setAppName(this.appName);
            notificationEntity.setPackageName(this.packageName);
            notificationEntity.setTitle(this.title);
            notificationEntity.setContent(this.content);
            notificationEntity.setIconUrl(this.iconUrl);
            notificationEntity.setSmallIcon(this.smallIcon);
            notificationEntity.setSmallIconBmp(this.smallIconBmp);
            notificationEntity.setLargeIcon(this.largeIcon);
            notificationEntity.setOngoing(this.ongoing);
            notificationEntity.setAutoCancel(this.autoCancel);
            notificationEntity.setTime(this.time);
            notificationEntity.setCount(this.count);
            notificationEntity.setOnlyBanner(this.onlyBanner);
            notificationEntity.setDuration(this.duration);
            notificationEntity.contentIntent = this.contentIntent;
            notificationEntity.deleteIntent = this.deleteIntent;
            notificationEntity.setDefaults(this.defaults);
            return notificationEntity;
        }

        public final Builder content(String content) {
            this.content = content;
            return this;
        }

        public final Builder contentIntent(PendingIntent intent) {
            this.contentIntent = intent;
            return this;
        }

        public final Builder copy(AppNotification notification) {
            Intrinsics.checkNotNullParameter(notification, "notification");
            this.id = (int) notification.getId().longValue();
            this.packageName = notification.getPackageName();
            this.title = notification.getTitle();
            this.content = notification.getContent();
            this.iconUrl = notification.getIconUrl();
            boolean z = notification.getResident() == 1;
            this.ongoing = z;
            this.autoCancel = !z;
            this.time = notification.getTime();
            this.count = notification.getCount();
            return this;
        }

        public final Builder copy(XhNotification notification) {
            Intrinsics.checkNotNullParameter(notification, "notification");
            this.id = notification.getId();
            this.packageName = notification.getPackageName();
            this.appName = notification.getAppName();
            this.title = notification.getTitle();
            this.content = notification.getContent();
            this.iconUrl = null;
            this.smallIcon = notification.getSmallIcon();
            this.smallIconBmp = notification.getSmallIconBitmap();
            this.largeIcon = notification.getLargeIcon();
            this.ongoing = notification.isOngoing();
            this.autoCancel = notification.isAutoCancel();
            this.time = System.currentTimeMillis();
            this.count = 1L;
            return this;
        }

        public final Builder deleteIntent(PendingIntent intent) {
            this.deleteIntent = intent;
            return this;
        }

        public final Builder id(int id) {
            this.id = id;
            return this;
        }

        public final Builder largeIcon(Bitmap largeIcon) {
            this.largeIcon = largeIcon;
            return this;
        }

        public final Builder ongoing(boolean ongoing) {
            this.ongoing = ongoing;
            return this;
        }

        public final Builder onlyBanner(boolean bool) {
            this.onlyBanner = bool;
            return this;
        }

        public final Builder packageName(String packageName) {
            this.packageName = packageName;
            return this;
        }

        public final Builder smallIcon(int smallIcon) {
            this.smallIcon = smallIcon;
            return this;
        }

        public final Builder time(long time) {
            this.time = time;
            return this;
        }

        public final Builder title(String title) {
            this.title = title;
            return this;
        }
    }

    public final String getAppName() {
        return this.appName;
    }

    public final boolean getAutoCancel() {
        return this.autoCancel;
    }

    public final String getContent() {
        return this.content;
    }

    public final PendingIntent getContentIntent() {
        return this.contentIntent;
    }

    public final long getCount() {
        return this.count;
    }

    public final int getDefaults() {
        return this.defaults;
    }

    public final PendingIntent getDeleteIntent() {
        return this.deleteIntent;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getId() {
        return this.id;
    }

    public final Bitmap getLargeIcon() {
        return this.largeIcon;
    }

    public final boolean getOngoing() {
        return this.ongoing;
    }

    public final boolean getOnlyBanner() {
        return this.onlyBanner;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getSmallIcon() {
        return this.smallIcon;
    }

    public final Bitmap getSmallIconBmp() {
        return this.smallIconBmp;
    }

    public final long getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isEffective() {
        return (TextUtils.isEmpty(this.title) && TextUtils.isEmpty(this.content)) ? false : true;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAutoCancel(boolean z) {
        this.autoCancel = z;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setCount(long j) {
        this.count = j;
    }

    public final void setDefaults(int i) {
        this.defaults = i;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setLargeIcon(Bitmap bitmap) {
        this.largeIcon = bitmap;
    }

    public final void setOngoing(boolean z) {
        this.ongoing = z;
    }

    public final void setOnlyBanner(boolean z) {
        this.onlyBanner = z;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setSmallIcon(int i) {
        this.smallIcon = i;
    }

    public final void setSmallIconBmp(Bitmap bitmap) {
        this.smallIconBmp = bitmap;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "NotificationEntity(id=" + this.id + ", title=" + this.title + ", content=" + this.content + ", iconUrl=" + this.iconUrl + ", packageName=" + this.packageName + ", ongoing=" + this.ongoing + ", autoCancel=" + this.autoCancel + ", time=" + this.time + ", count=" + this.count + ')';
    }
}
