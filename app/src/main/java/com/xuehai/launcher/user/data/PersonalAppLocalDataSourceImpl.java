package com.xuehai.launcher.user.data;

import android.database.SQLException;
import com.xuehai.greendao.PersonalAppDataDao;
import com.xuehai.launcher.common.data.entity.PersonalAppData;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.user.data.PersonalAppDataSource;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.greendao.query.WhereCondition;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0016J\u0010\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fH\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/user/data/PersonalAppLocalDataSourceImpl;", "Lcom/xuehai/launcher/data/db/BaseLocalDataSource;", "Lcom/xuehai/launcher/user/data/PersonalAppDataSource$Local;", "()V", "getDao", "Lcom/xuehai/greendao/PersonalAppDataDao;", "getGetDao", "()Lcom/xuehai/greendao/PersonalAppDataDao;", "getDao$delegate", "Lkotlin/Lazy;", "deletePersonalAppData", "", "packageName", "", "packageNames", "", "loadPersonalAppData", "Lcom/xuehai/launcher/common/data/entity/PersonalAppData;", "savePersonalAppData", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonalAppLocalDataSourceImpl extends BaseLocalDataSource implements PersonalAppDataSource.Local {

    private final Lazy getDao = LazyKt.lazy(new Function0<PersonalAppDataDao>() {
        @Override
        public final PersonalAppDataDao invoke() {
            return BaseLocalDataSource.getDaoSession().getPersonalAppDataDao();
        }
    });

    private final PersonalAppDataDao getGetDao() {
        Object value = this.getDao.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-getDao>(...)");
        return (PersonalAppDataDao) value;
    }

    @Override
    public void deletePersonalAppData(String packageName) throws SQLException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        getGetDao().queryBuilder().where(PersonalAppDataDao.Properties.PackageName.eq(packageName), new WhereCondition[0]).buildDelete().executeDeleteWithoutDetachingEntities();
    }

    @Override
    public void deletePersonalAppData(List<String> packageNames) throws SQLException {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        getGetDao().queryBuilder().where(PersonalAppDataDao.Properties.PackageName.in(packageNames), new WhereCondition[0]).buildDelete().executeDeleteWithoutDetachingEntities();
    }

    @Override
    public PersonalAppData loadPersonalAppData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return getGetDao().queryBuilder().where(PersonalAppDataDao.Properties.PackageName.eq(packageName), new WhereCondition[0]).orderDesc(PersonalAppDataDao.Properties.UpdateTime).unique();
    }

    @Override
    public List<PersonalAppData> loadPersonalAppData() {
        return getGetDao().queryBuilder().orderDesc(PersonalAppDataDao.Properties.UpdateTime).list();
    }

    @Override
    public void savePersonalAppData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        PersonalAppData personalAppData = new PersonalAppData();
        personalAppData.setPackageName(packageName);
        personalAppData.setUpdateTime(System.currentTimeMillis());
        getGetDao().insertOrReplace(personalAppData);
    }
}
