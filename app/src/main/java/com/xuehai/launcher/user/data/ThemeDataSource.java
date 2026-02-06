package com.xuehai.launcher.user.data;

import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.db.room.entities.ThemeDetail;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/user/data/ThemeDataSource;", "", "Local", "Remote", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ThemeDataSource {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/user/data/ThemeDataSource$Local;", "", "deleteAllThemeDetails", "", "getSelectedThemeDetail", "Lcom/xuehai/launcher/db/room/entities/ThemeDetail;", "getThemeDetailById", "themeId", "", "getThemeDetails", "", "saveThemeDetails", "themeDetails", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        void deleteAllThemeDetails();

        ThemeDetail getSelectedThemeDetail();

        ThemeDetail getThemeDetailById(int themeId);

        List<ThemeDetail> getThemeDetails();

        void saveThemeDetails(List<ThemeDetail> themeDetails);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/user/data/ThemeDataSource$Remote;", "", "reqThemes", "Lcom/xuehai/launcher/common/http/LResponse;", "reqUpdateThemeId", "themeId", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        LResponse reqThemes();

        LResponse reqUpdateThemeId(int themeId);
    }
}
