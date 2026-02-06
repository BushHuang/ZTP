package com.xuehai.launcher.data.source;

import com.xuehai.launcher.common.data.entity.AppNotification;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/data/source/NotificationDataSource;", "", "Local", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface NotificationDataSource {

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH&J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0005H&J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\u0011H&J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0005H&J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000eH&J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0007H&J\u0016\u0010\u0019\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH&J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/data/source/NotificationDataSource$Local;", "", "deleteById", "", "id", "", "getLatelyAppNotification", "Lcom/xuehai/launcher/common/data/entity/AppNotification;", "getLatelyMessageGroupByPackageName", "", "getNoRead", "packageName", "", "limit", "", "getNoReadCount", "getNoReadCountGroupByPackageName", "", "getNotification", "notifyId", "getSortedNotificationList", "", "count", "save", "notification", "saveNotifications", "notifications", "Ljava/util/ArrayList;", "search", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        void deleteById(long id);

        AppNotification getLatelyAppNotification();

        List<AppNotification> getLatelyMessageGroupByPackageName();

        List<AppNotification> getNoRead(String packageName, int limit);

        long getNoReadCount();

        Map<String, Integer> getNoReadCountGroupByPackageName();

        AppNotification getNotification(String packageName, long notifyId);

        List<AppNotification> getSortedNotificationList(String packageName, int count);

        long save(AppNotification notification);

        void saveNotifications(ArrayList<AppNotification> notifications);

        AppNotification search(long id);
    }
}
