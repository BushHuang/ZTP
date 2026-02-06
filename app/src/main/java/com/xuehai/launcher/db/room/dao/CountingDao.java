package com.xuehai.launcher.db.room.dao;

import com.xuehai.launcher.db.room.entities.Counting;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H'¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/db/room/dao/CountingDao;", "", "loadCounting", "Lcom/xuehai/launcher/db/room/entities/Counting;", "key", "", "updateCounting", "", "counting", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface CountingDao {
    Counting loadCounting(String key);

    void updateCounting(Counting counting);
}
