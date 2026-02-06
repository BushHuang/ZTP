package com.xuehai.launcher.db.room.dao;

import com.xuehai.launcher.db.room.entities.ThemeApp;
import com.xuehai.launcher.db.room.entities.ThemeDetail;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH'J\n\u0010\t\u001a\u0004\u0018\u00010\nH'J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\rH'J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH'J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H'J\u0016\u0010\u0010\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u0016\u0010\u0012\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H'¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/db/room/dao/ThemeDao;", "", "deleteAllThemeDetails", "", "getAllThemeApps", "", "Lcom/xuehai/launcher/db/room/entities/ThemeApp;", "themeId", "", "getSelectedThemeDetail", "Lcom/xuehai/launcher/db/room/entities/ThemeDetail;", "getThemeApp", "packageName", "", "getThemeDetailById", "getThemeDetails", "updateThemeApps", "themeApps", "updateThemeDetails", "themeDetails", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ThemeDao {
    void deleteAllThemeDetails();

    List<ThemeApp> getAllThemeApps(int themeId);

    ThemeDetail getSelectedThemeDetail();

    ThemeApp getThemeApp(String packageName);

    ThemeDetail getThemeDetailById(int themeId);

    List<ThemeDetail> getThemeDetails();

    void updateThemeApps(List<ThemeApp> themeApps);

    void updateThemeDetails(List<ThemeDetail> themeDetails);
}
