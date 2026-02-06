package com.xuehai.launcher.data.source;

import android.database.Cursor;
import android.text.TextUtils;
import com.xuehai.greendao.AppNotificationDao;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.data.source.NotificationDataSource;
import com.zaze.utils.ZStringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.query.WhereCondition;

public class NotificationLocalDataSource extends BaseLocalDataSource implements NotificationDataSource.Local {
    private AppNotificationDao notificationDao() {
        return getDaoSession().getAppNotificationDao();
    }

    @Override
    public void deleteById(long j) {
        notificationDao().deleteByKey(Long.valueOf(j));
    }

    @Override
    public AppNotification getLatelyAppNotification() {
        List<AppNotification> list = notificationDao().queryBuilder().where(AppNotificationDao.Properties.HasRead.eq(0), new WhereCondition[0]).orderDesc(AppNotificationDao.Properties.Time).limit(1).list();
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public List<AppNotification> getLatelyMessageGroupByPackageName() {
        ArrayList arrayList = new ArrayList();
        try {
            AppNotificationDao appNotificationDaoNotificationDao = notificationDao();
            Cursor cursorRawQuery = getDaoSession().getDatabase().rawQuery(ZStringUtil.format("select * from %s group by %s having %s = max(%s)", appNotificationDaoNotificationDao.getTablename(), AppNotificationDao.Properties.PackageName.columnName, AppNotificationDao.Properties.Time.columnName, AppNotificationDao.Properties.Time.columnName), null);
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(appNotificationDaoNotificationDao.readEntity(cursorRawQuery, 0));
            }
            cursorRawQuery.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    @Override
    public List<AppNotification> getNoRead(String str, int i) {
        QueryBuilder<AppNotification> queryBuilderWhere = notificationDao().queryBuilder().where(AppNotificationDao.Properties.HasRead.eq(0), new WhereCondition[0]);
        if (!TextUtils.isEmpty(str)) {
            queryBuilderWhere.where(AppNotificationDao.Properties.PackageName.eq(str), new WhereCondition[0]);
        }
        queryBuilderWhere.orderDesc(AppNotificationDao.Properties.Time);
        if (i > 0) {
            queryBuilderWhere.limit(i);
        }
        return queryBuilderWhere.list();
    }

    @Override
    public long getNoReadCount() {
        return notificationDao().queryBuilder().where(AppNotificationDao.Properties.HasRead.eq(0), new WhereCondition[0]).count();
    }

    @Override
    public Map<String, Integer> getNoReadCountGroupByPackageName() {
        HashMap map = new HashMap();
        try {
            Cursor cursorRawQuery = getDaoSession().getDatabase().rawQuery(ZStringUtil.format("select count(%s), %s  from %s WHERE %s < 1  group by %s", AppNotificationDao.Properties.Id.columnName, AppNotificationDao.Properties.PackageName.columnName, notificationDao().getTablename(), AppNotificationDao.Properties.HasRead.columnName, AppNotificationDao.Properties.PackageName.columnName), null);
            while (cursorRawQuery.moveToNext()) {
                int i = cursorRawQuery.getInt(0);
                String string = cursorRawQuery.getString(1);
                MyLog.d("[Lc]::Db", "package：" + string + ",未读消息数：" + i);
                map.put(string, Integer.valueOf(i));
            }
            cursorRawQuery.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    @Override
    public AppNotification getNotification(String str, long j) {
        List<AppNotification> list = notificationDao().queryBuilder().where(AppNotificationDao.Properties.NotifyId.eq(Long.valueOf(j)), new WhereCondition[0]).where(AppNotificationDao.Properties.PackageName.eq(str), new WhereCondition[0]).limit(1).list();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public List<AppNotification> getSortedNotificationList(String str, int i) {
        return notificationDao().queryBuilder().where(AppNotificationDao.Properties.PackageName.eq(str), new WhereCondition[0]).orderAsc(AppNotificationDao.Properties.HasRead).orderDesc(AppNotificationDao.Properties.Time).limit(i).list();
    }

    @Override
    public long save(AppNotification appNotification) {
        return notificationDao().insertOrReplace(appNotification);
    }

    @Override
    public void saveNotifications(ArrayList<AppNotification> arrayList) {
        notificationDao().insertOrReplaceInTx(arrayList);
    }

    @Override
    public AppNotification search(long j) {
        return notificationDao().queryBuilder().where(AppNotificationDao.Properties.Id.eq(Long.valueOf(j)), new WhereCondition[0]).unique();
    }
}
