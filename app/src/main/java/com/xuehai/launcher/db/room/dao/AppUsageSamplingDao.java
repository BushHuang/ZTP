package com.xuehai.launcher.db.room.dao;

import com.xuehai.launcher.db.room.entities.AppUsageSampling;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH'J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH'J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000e\u001a\u00020\u0005H'¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/db/room/dao/AppUsageSamplingDao;", "", "deleteBefore", "", "timeMillis", "", "insertOrUpdate", "apps", "", "Lcom/xuehai/launcher/db/room/entities/AppUsageSampling;", "queryAppUsageSampling", "id", "", "queryDaily", "dayStart", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AppUsageSamplingDao {
    void deleteBefore(long timeMillis);

    void insertOrUpdate(List<AppUsageSampling> apps);

    AppUsageSampling queryAppUsageSampling(String id);

    List<AppUsageSampling> queryDaily(long dayStart);
}
