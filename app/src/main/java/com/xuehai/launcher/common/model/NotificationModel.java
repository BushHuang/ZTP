package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.AppNotification;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&J\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\rH&J\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u000fH&J\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\rH&J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0010H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\rH&¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/common/model/NotificationModel;", "", "delete", "", "notification", "Lcom/xuehai/launcher/common/data/entity/AppNotification;", "getLatelyAppNotification", "getLatelyMessageByPackageName", "", "getNoRead", "packageName", "", "getNoReadCount", "", "getNoReadCountByPackageName", "", "", "getNotification", "notifyId", "getSortedNotificationList", "", "count", "read", "readAll", "save", "search", "id", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface NotificationModel {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static List getNoRead$default(NotificationModel notificationModel, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNoRead");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            return notificationModel.getNoRead(str);
        }
    }

    void delete(AppNotification notification);

    AppNotification getLatelyAppNotification();

    List<AppNotification> getLatelyMessageByPackageName();

    List<AppNotification> getNoRead(String packageName);

    long getNoReadCount();

    Map<String, Integer> getNoReadCountByPackageName();

    AppNotification getNotification(String packageName, long notifyId);

    List<AppNotification> getSortedNotificationList(String packageName, int count);

    void read(AppNotification notification);

    void readAll(String packageName);

    long save(AppNotification notification);

    AppNotification search(long id);
}
