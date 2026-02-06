package com.xuehai.launcher.user.data.model;

import com.xuehai.launcher.common.data.entity.PersonalAppData;
import com.xuehai.launcher.common.model.PersonalAppModel;
import com.xuehai.launcher.user.data.PersonalAppRepository;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0016J\u0010\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/user/data/model/PersonalAppModelImpl;", "Lcom/xuehai/launcher/common/model/PersonalAppModel;", "()V", "personalAppRepository", "Lcom/xuehai/launcher/user/data/PersonalAppRepository;", "getPersonalAppRepository", "()Lcom/xuehai/launcher/user/data/PersonalAppRepository;", "personalAppRepository$delegate", "Lkotlin/Lazy;", "deletePersonalAppData", "", "packageName", "", "packageNames", "", "loadPersonalAppData", "Lcom/xuehai/launcher/common/data/entity/PersonalAppData;", "savePersonalAppData", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonalAppModelImpl implements PersonalAppModel {

    private final Lazy personalAppRepository = LazyKt.lazy(new Function0<PersonalAppRepository>() {
        @Override
        public final PersonalAppRepository invoke() {
            return new PersonalAppRepository();
        }
    });

    private final PersonalAppRepository getPersonalAppRepository() {
        return (PersonalAppRepository) this.personalAppRepository.getValue();
    }

    @Override
    public void deletePersonalAppData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        getPersonalAppRepository().deletePersonalAppData(packageName);
    }

    @Override
    public void deletePersonalAppData(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        getPersonalAppRepository().deletePersonalAppData(packageNames);
    }

    @Override
    public PersonalAppData loadPersonalAppData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return getPersonalAppRepository().loadPersonalAppData(packageName);
    }

    @Override
    public List<PersonalAppData> loadPersonalAppData() {
        return getPersonalAppRepository().loadPersonalAppData();
    }

    @Override
    public void savePersonalAppData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        getPersonalAppRepository().savePersonalAppData(packageName);
    }
}
