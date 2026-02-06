package com.xuehai.launcher.data;

import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.model.NotificationModel;
import com.xuehai.launcher.data.source.NotificationLocalDataSource;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.message.notification.NotificationUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0016J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\u001a\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\u0010H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/data/NotificationModelImpl;", "Lcom/xuehai/launcher/common/model/NotificationModel;", "()V", "localDataSource", "Lcom/xuehai/launcher/data/source/NotificationLocalDataSource;", "delete", "", "notification", "Lcom/xuehai/launcher/common/data/entity/AppNotification;", "getLatelyAppNotification", "getLatelyMessageByPackageName", "", "getNoRead", "packageName", "", "getNoReadCount", "", "getNoReadCountByPackageName", "", "", "getNotification", "notifyId", "getSortedNotificationList", "", "count", "read", "readAll", "save", "search", "id", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotificationModelImpl implements NotificationModel {
    private final NotificationLocalDataSource localDataSource = new NotificationLocalDataSource();

    @Override
    public void delete(AppNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        NotificationLocalDataSource notificationLocalDataSource = this.localDataSource;
        Long id = notification.getId();
        Intrinsics.checkNotNullExpressionValue(id, "notification.id");
        notificationLocalDataSource.deleteById(id.longValue());
    }

    @Override
    public AppNotification getLatelyAppNotification() {
        return this.localDataSource.getLatelyAppNotification();
    }

    @Override
    public List<AppNotification> getLatelyMessageByPackageName() {
        List<AppNotification> latelyMessageGroupByPackageName = this.localDataSource.getLatelyMessageGroupByPackageName();
        Intrinsics.checkNotNullExpressionValue(latelyMessageGroupByPackageName, "localDataSource.getLatel…ssageGroupByPackageName()");
        return latelyMessageGroupByPackageName;
    }

    @Override
    public List<AppNotification> getNoRead(String packageName) {
        List<AppNotification> noRead = this.localDataSource.getNoRead(packageName, -1);
        Intrinsics.checkNotNullExpressionValue(noRead, "localDataSource.getNoRead(packageName, -1)");
        return noRead;
    }

    @Override
    public long getNoReadCount() {
        return this.localDataSource.getNoReadCount();
    }

    @Override
    public Map<String, Integer> getNoReadCountByPackageName() {
        Map<String, Integer> noReadCountGroupByPackageName = this.localDataSource.getNoReadCountGroupByPackageName();
        Intrinsics.checkNotNullExpressionValue(noReadCountGroupByPackageName, "localDataSource.getNoReadCountGroupByPackageName()");
        return noReadCountGroupByPackageName;
    }

    @Override
    public AppNotification getNotification(String packageName, long notifyId) {
        String str = packageName;
        if (str == null || str.length() == 0) {
            return null;
        }
        return this.localDataSource.getNotification(packageName, notifyId);
    }

    @Override
    public List<AppNotification> getSortedNotificationList(String packageName, int count) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List<AppNotification> sortedNotificationList = this.localDataSource.getSortedNotificationList(packageName, count);
        Intrinsics.checkNotNullExpressionValue(sortedNotificationList, "localDataSource.getSorte…nList(packageName, count)");
        return sortedNotificationList;
    }

    @Override
    public void read(AppNotification notification) throws JSONException {
        Intrinsics.checkNotNullParameter(notification, "notification");
        notification.setHasRead(1);
        notification.setCount(0L);
        this.localDataSource.save(notification);
        BuryDetail.readNotification(notification.getPackageName(), notification.getMessageId(), notification.getMessageTitle());
    }

    @Override
    public void readAll(String packageName) throws JSONException {
        List<AppNotification> noRead = getNoRead(packageName);
        if (noRead.isEmpty()) {
            return;
        }
        List<AppNotification> list = noRead;
        for (AppNotification appNotification : list) {
            appNotification.setMessageRead();
            NotificationUtil.cancel(BaseApplication.INSTANCE.getInstance(), (int) appNotification.getId().longValue());
        }
        this.localDataSource.saveNotifications(new ArrayList<>(noRead));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AppNotification appNotification2 : list) {
            arrayList.add(new BuryDetail.ReadMessageBuryDetailBean(appNotification2.getMessageId(), appNotification2.getMessageTitle()));
        }
        BuryDetail.readNotification(packageName, arrayList);
    }

    @Override
    public long save(AppNotification notification) {
        Unit unit;
        Intrinsics.checkNotNullParameter(notification, "notification");
        AppNotification notification2 = this.localDataSource.getNotification(notification.getPackageName(), notification.getNotifyId());
        if (notification2 != null) {
            notification.setId(notification2.getId());
            notification.setCount(notification2.getCount() + 1);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            BuryDetail.notificationReceiver(notification.getPackageName(), notification.getMessageId(), notification.getMessageTitle());
        }
        notification.setTime(System.currentTimeMillis());
        return this.localDataSource.save(notification);
    }

    @Override
    public AppNotification search(long id) {
        return this.localDataSource.search(id);
    }
}
