package com.xuehai.launcher.db.room.dao;

import com.xuehai.launcher.db.room.entities.AppEdition;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH'J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\u000bH'J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\tH'¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/db/room/dao/AppEditionDao;", "", "deleteAppEditions", "", "getActivatedEdition", "Lcom/xuehai/launcher/db/room/entities/AppEdition;", "getSelectedEdition", "insertOrUpdate", "appEditions", "", "loadAll", "Lkotlinx/coroutines/flow/Flow;", "loadAppEditions", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AppEditionDao {
    void deleteAppEditions();

    AppEdition getActivatedEdition();

    AppEdition getSelectedEdition();

    void insertOrUpdate(List<AppEdition> appEditions);

    Flow<List<AppEdition>> loadAll();

    List<AppEdition> loadAppEditions();
}
