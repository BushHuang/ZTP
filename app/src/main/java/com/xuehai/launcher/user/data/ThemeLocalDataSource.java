package com.xuehai.launcher.user.data;

import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.db.room.entities.ThemeDetail;
import com.xuehai.launcher.user.data.ThemeDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0016J\u0016\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0016¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/user/data/ThemeLocalDataSource;", "Lcom/xuehai/launcher/data/db/BaseLocalDataSource;", "Lcom/xuehai/launcher/user/data/ThemeDataSource$Local;", "()V", "deleteAllThemeDetails", "", "getSelectedThemeDetail", "Lcom/xuehai/launcher/db/room/entities/ThemeDetail;", "getThemeDetailById", "themeId", "", "getThemeDetails", "", "saveThemeDetails", "themeDetails", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThemeLocalDataSource extends BaseLocalDataSource implements ThemeDataSource.Local {
    @Override
    public void deleteAllThemeDetails() {
        themeDao().deleteAllThemeDetails();
    }

    @Override
    public ThemeDetail getSelectedThemeDetail() {
        return themeDao().getSelectedThemeDetail();
    }

    @Override
    public ThemeDetail getThemeDetailById(int themeId) {
        return themeDao().getThemeDetailById(themeId);
    }

    @Override
    public List<ThemeDetail> getThemeDetails() {
        return themeDao().getThemeDetails();
    }

    @Override
    public void saveThemeDetails(List<ThemeDetail> themeDetails) {
        Intrinsics.checkNotNullParameter(themeDetails, "themeDetails");
        themeDao().updateThemeDetails(themeDetails);
    }
}
