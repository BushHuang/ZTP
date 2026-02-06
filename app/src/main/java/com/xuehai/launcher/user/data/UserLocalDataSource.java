package com.xuehai.launcher.user.data;

import com.xuehai.greendao.UserEntityDao;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.UserAgreementUrls;
import com.xuehai.launcher.common.data.entity.UserEntity;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.xuehai.launcher.db.room.entities.AppEdition;
import com.xuehai.launcher.user.data.UserDataSource;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.config.ConfigHelper;
import java.util.List;
import kotlinx.coroutines.flow.Flow;
import org.greenrobot.greendao.query.WhereCondition;

public class UserLocalDataSource extends BaseLocalDataSource implements UserDataSource.Local {
    private ConfigHelper getConfig(long j) {
        return ConfigHelper.newInstance(FilePath.CONFIG_DIR + "/platform.ini");
    }

    private UserEntityDao userEntityDao() {
        return getDaoSession().getUserEntityDao();
    }

    @Override
    public void deleteAppEditions() {
        appEditionDao().deleteAppEditions();
    }

    @Override
    public AppEdition getActivatedEdition() {
        return appEditionDao().getActivatedEdition();
    }

    @Override
    public Flow<List<AppEdition>> getAllAppEditions() {
        return appEditionDao().loadAll();
    }

    @Override
    public AppEdition getSelectedEdition() {
        return appEditionDao().getSelectedEdition();
    }

    @Override
    public List<String> getTenants(long j) {
        try {
            String property = getConfig(j).getProperty("tenants");
            if (property != null && property.length() > 0) {
                return UtilExtKt.parseJsonToList(property, String.class);
            }
            return null;
        } catch (Exception e) {
            MyLog.w("[Lc]::Error", "getTenants error ", e);
            return null;
        }
    }

    @Override
    public UserAgreementUrls getUserAgreementUrls() {
        return (UserAgreementUrls) JsonUtil.parseJson((String) LauncherSPUtil.get("user_agreement_urls", ""), UserAgreementUrls.class);
    }

    @Override
    public UserEntity getUserDetail(long j) {
        return userEntityDao().queryBuilder().where(UserEntityDao.Properties.UserId.eq(Long.valueOf(j)), new WhereCondition[0]).unique();
    }

    @Override
    public List<AppEdition> loadAppEditions() {
        return appEditionDao().loadAppEditions();
    }

    @Override
    public void saveTenants(long j, List<String> list) throws Throwable {
        try {
            getConfig(j).setProperty("tenants", JsonUtil.objToJson(list));
        } catch (Exception e) {
            MyLog.w("[Lc]::Error", "saveTenants error ", e);
        }
    }

    @Override
    public void saveUserAgreementUrls(UserAgreementUrls userAgreementUrls) {
        LauncherSPUtil.put("user_agreement_urls", JsonUtil.objToJson(userAgreementUrls));
    }

    @Override
    public void saveUserDetail(UserEntity userEntity) {
        if (userEntity == null || userEntity.getUserId() <= 0) {
            return;
        }
        userEntityDao().insertOrReplace(userEntity);
    }

    @Override
    public void updateAppEditions(List<AppEdition> list) {
        appEditionDao().insertOrUpdate(list);
    }
}
