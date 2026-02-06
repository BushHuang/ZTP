package com.xuehai.launcher.db.room.dao;

import com.xuehai.launcher.db.room.entities.AppDetail;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\b\u0010\u0007\u001a\u00020\u0003H'J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u000bH'¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/db/room/dao/AppDao;", "", "delete", "", "list", "", "Lcom/xuehai/launcher/db/room/entities/AppDetail;", "deleteAll", "insertOrUpdateApps", "apps", "loadAllApps", "Lkotlinx/coroutines/flow/Flow;", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AppDao {
    void delete(List<AppDetail> list);

    void deleteAll();

    void insertOrUpdateApps(List<AppDetail> apps);

    Flow<List<AppDetail>> loadAllApps();
}
