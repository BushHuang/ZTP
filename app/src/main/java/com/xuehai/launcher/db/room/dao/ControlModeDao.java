package com.xuehai.launcher.db.room.dao;

import com.xuehai.launcher.db.room.entities.ControlMode;
import com.xuehai.launcher.db.room.entities.ControlModeApp;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH'J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t0\bH'J\u0012\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u0006H'J\n\u0010\u000f\u001a\u0004\u0018\u00010\fH'J\n\u0010\u0010\u001a\u0004\u0018\u00010\fH'J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\tH'J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\tH'J\u0016\u0010\u0013\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\tH'J\u0016\u0010\u0015\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/db/room/dao/ControlModeDao;", "", "deleteAll", "", "deleteByModeId", "modeId", "", "getAllModeApps", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/xuehai/launcher/db/room/entities/ControlModeApp;", "getAllModes", "Lcom/xuehai/launcher/db/room/entities/ControlMode;", "getControlModeById", "getModeApps", "getSelectedMode", "getTrusteeshipMode", "queryAllModes", "queryModeApps", "updateControlModes", "list", "updateModeApps", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ControlModeDao {
    void deleteAll();

    void deleteByModeId(long modeId);

    Flow<List<ControlModeApp>> getAllModeApps();

    Flow<List<ControlMode>> getAllModes();

    ControlMode getControlModeById(long modeId);

    List<ControlModeApp> getModeApps(long modeId);

    ControlMode getSelectedMode();

    ControlMode getTrusteeshipMode();

    List<ControlMode> queryAllModes();

    List<ControlModeApp> queryModeApps();

    void updateControlModes(List<ControlMode> list);

    void updateModeApps(List<ControlModeApp> list);
}
