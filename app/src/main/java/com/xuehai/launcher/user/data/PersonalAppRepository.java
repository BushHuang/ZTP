package com.xuehai.launcher.user.data;

import com.xuehai.launcher.common.data.entity.PersonalAppData;
import com.xuehai.launcher.user.data.PersonalAppDataSource;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eJ\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/user/data/PersonalAppRepository;", "", "()V", "localDataSource", "Lcom/xuehai/launcher/user/data/PersonalAppDataSource$Local;", "getLocalDataSource", "()Lcom/xuehai/launcher/user/data/PersonalAppDataSource$Local;", "localDataSource$delegate", "Lkotlin/Lazy;", "deletePersonalAppData", "", "packageName", "", "packageNames", "", "loadPersonalAppData", "Lcom/xuehai/launcher/common/data/entity/PersonalAppData;", "savePersonalAppData", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonalAppRepository {

    private final Lazy localDataSource = LazyKt.lazy(new Function0<PersonalAppLocalDataSourceImpl>() {
        @Override
        public final PersonalAppLocalDataSourceImpl invoke() {
            return new PersonalAppLocalDataSourceImpl();
        }
    });

    private final PersonalAppDataSource.Local getLocalDataSource() {
        return (PersonalAppDataSource.Local) this.localDataSource.getValue();
    }

    public final void deletePersonalAppData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        getLocalDataSource().deletePersonalAppData(packageName);
    }

    public final void deletePersonalAppData(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        getLocalDataSource().deletePersonalAppData(packageNames);
    }

    public final PersonalAppData loadPersonalAppData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return getLocalDataSource().loadPersonalAppData(packageName);
    }

    public final List<PersonalAppData> loadPersonalAppData() {
        return getLocalDataSource().loadPersonalAppData();
    }

    public final void savePersonalAppData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        getLocalDataSource().savePersonalAppData(packageName);
    }
}
