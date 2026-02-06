package com.xuehai.launcher.user.data;

import com.xuehai.launcher.common.data.entity.PersonalAppData;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/user/data/PersonalAppDataSource;", "", "Local", "Remote", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface PersonalAppDataSource {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&J\u0010\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/user/data/PersonalAppDataSource$Local;", "", "deletePersonalAppData", "", "packageName", "", "packageNames", "", "loadPersonalAppData", "Lcom/xuehai/launcher/common/data/entity/PersonalAppData;", "savePersonalAppData", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        void deletePersonalAppData(String packageName);

        void deletePersonalAppData(List<String> packageNames);

        PersonalAppData loadPersonalAppData(String packageName);

        List<PersonalAppData> loadPersonalAppData();

        void savePersonalAppData(String packageName);
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/xuehai/launcher/user/data/PersonalAppDataSource$Remote;", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
    }
}
