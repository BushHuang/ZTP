package com.xuehai.greendao;

import com.xuehai.launcher.common.data.entity.AppBlackRoster;
import com.xuehai.launcher.common.data.entity.AppConfig;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.data.entity.AppSwitch;
import com.xuehai.launcher.common.data.entity.AppUpdateStatus;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.data.entity.AutoLogTaskData;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.FirewallConfig;
import com.xuehai.launcher.common.data.entity.FirewallRoster;
import com.xuehai.launcher.common.data.entity.FirewallRule;
import com.xuehai.launcher.common.data.entity.MemberEntity;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.data.entity.ModulePermission;
import com.xuehai.launcher.common.data.entity.PersonalAppData;
import com.xuehai.launcher.common.data.entity.UserEntity;
import java.util.Map;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org.greenrobot.greendao.internal.DaoConfig;

public class DaoSession extends AbstractDaoSession {
    private final AppBlackRosterDao appBlackRosterDao;
    private final DaoConfig appBlackRosterDaoConfig;
    private final AppConfigDao appConfigDao;
    private final DaoConfig appConfigDaoConfig;
    private final AppInfoDao appInfoDao;
    private final DaoConfig appInfoDaoConfig;
    private final AppInstalledStatusDao appInstalledStatusDao;
    private final DaoConfig appInstalledStatusDaoConfig;
    private final AppNotificationDao appNotificationDao;
    private final DaoConfig appNotificationDaoConfig;
    private final AppSwitchDao appSwitchDao;
    private final DaoConfig appSwitchDaoConfig;
    private final AppUpdateStatusDao appUpdateStatusDao;
    private final DaoConfig appUpdateStatusDaoConfig;
    private final AppUpdateTaskDao appUpdateTaskDao;
    private final DaoConfig appUpdateTaskDaoConfig;
    private final AutoLogTaskDataDao autoLogTaskDataDao;
    private final DaoConfig autoLogTaskDataDaoConfig;
    private final ClassEntityDao classEntityDao;
    private final DaoConfig classEntityDaoConfig;
    private final FirewallConfigDao firewallConfigDao;
    private final DaoConfig firewallConfigDaoConfig;
    private final FirewallRosterDao firewallRosterDao;
    private final DaoConfig firewallRosterDaoConfig;
    private final FirewallRuleDao firewallRuleDao;
    private final DaoConfig firewallRuleDaoConfig;
    private final MemberEntityDao memberEntityDao;
    private final DaoConfig memberEntityDaoConfig;
    private final MessageEntityDao messageEntityDao;
    private final DaoConfig messageEntityDaoConfig;
    private final ModulePermissionDao modulePermissionDao;
    private final DaoConfig modulePermissionDaoConfig;
    private final PersonalAppDataDao personalAppDataDao;
    private final DaoConfig personalAppDataDaoConfig;
    private final UserEntityDao userEntityDao;
    private final DaoConfig userEntityDaoConfig;

    public DaoSession(Database database, IdentityScopeType identityScopeType, Map<Class<? extends AbstractDao<?, ?>>, DaoConfig> map) {
        super(database);
        DaoConfig daoConfigClone = map.get(AppBlackRosterDao.class).clone();
        this.appBlackRosterDaoConfig = daoConfigClone;
        daoConfigClone.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone2 = map.get(AppConfigDao.class).clone();
        this.appConfigDaoConfig = daoConfigClone2;
        daoConfigClone2.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone3 = map.get(AppInfoDao.class).clone();
        this.appInfoDaoConfig = daoConfigClone3;
        daoConfigClone3.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone4 = map.get(AppInstalledStatusDao.class).clone();
        this.appInstalledStatusDaoConfig = daoConfigClone4;
        daoConfigClone4.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone5 = map.get(AppNotificationDao.class).clone();
        this.appNotificationDaoConfig = daoConfigClone5;
        daoConfigClone5.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone6 = map.get(AppSwitchDao.class).clone();
        this.appSwitchDaoConfig = daoConfigClone6;
        daoConfigClone6.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone7 = map.get(AppUpdateStatusDao.class).clone();
        this.appUpdateStatusDaoConfig = daoConfigClone7;
        daoConfigClone7.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone8 = map.get(AppUpdateTaskDao.class).clone();
        this.appUpdateTaskDaoConfig = daoConfigClone8;
        daoConfigClone8.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone9 = map.get(AutoLogTaskDataDao.class).clone();
        this.autoLogTaskDataDaoConfig = daoConfigClone9;
        daoConfigClone9.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone10 = map.get(ClassEntityDao.class).clone();
        this.classEntityDaoConfig = daoConfigClone10;
        daoConfigClone10.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone11 = map.get(FirewallConfigDao.class).clone();
        this.firewallConfigDaoConfig = daoConfigClone11;
        daoConfigClone11.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone12 = map.get(FirewallRosterDao.class).clone();
        this.firewallRosterDaoConfig = daoConfigClone12;
        daoConfigClone12.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone13 = map.get(FirewallRuleDao.class).clone();
        this.firewallRuleDaoConfig = daoConfigClone13;
        daoConfigClone13.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone14 = map.get(MemberEntityDao.class).clone();
        this.memberEntityDaoConfig = daoConfigClone14;
        daoConfigClone14.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone15 = map.get(MessageEntityDao.class).clone();
        this.messageEntityDaoConfig = daoConfigClone15;
        daoConfigClone15.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone16 = map.get(ModulePermissionDao.class).clone();
        this.modulePermissionDaoConfig = daoConfigClone16;
        daoConfigClone16.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone17 = map.get(PersonalAppDataDao.class).clone();
        this.personalAppDataDaoConfig = daoConfigClone17;
        daoConfigClone17.initIdentityScope(identityScopeType);
        DaoConfig daoConfigClone18 = map.get(UserEntityDao.class).clone();
        this.userEntityDaoConfig = daoConfigClone18;
        daoConfigClone18.initIdentityScope(identityScopeType);
        this.appBlackRosterDao = new AppBlackRosterDao(this.appBlackRosterDaoConfig, this);
        this.appConfigDao = new AppConfigDao(this.appConfigDaoConfig, this);
        this.appInfoDao = new AppInfoDao(this.appInfoDaoConfig, this);
        this.appInstalledStatusDao = new AppInstalledStatusDao(this.appInstalledStatusDaoConfig, this);
        this.appNotificationDao = new AppNotificationDao(this.appNotificationDaoConfig, this);
        this.appSwitchDao = new AppSwitchDao(this.appSwitchDaoConfig, this);
        this.appUpdateStatusDao = new AppUpdateStatusDao(this.appUpdateStatusDaoConfig, this);
        this.appUpdateTaskDao = new AppUpdateTaskDao(this.appUpdateTaskDaoConfig, this);
        this.autoLogTaskDataDao = new AutoLogTaskDataDao(this.autoLogTaskDataDaoConfig, this);
        this.classEntityDao = new ClassEntityDao(this.classEntityDaoConfig, this);
        this.firewallConfigDao = new FirewallConfigDao(this.firewallConfigDaoConfig, this);
        this.firewallRosterDao = new FirewallRosterDao(this.firewallRosterDaoConfig, this);
        this.firewallRuleDao = new FirewallRuleDao(this.firewallRuleDaoConfig, this);
        this.memberEntityDao = new MemberEntityDao(this.memberEntityDaoConfig, this);
        this.messageEntityDao = new MessageEntityDao(this.messageEntityDaoConfig, this);
        this.modulePermissionDao = new ModulePermissionDao(this.modulePermissionDaoConfig, this);
        this.personalAppDataDao = new PersonalAppDataDao(this.personalAppDataDaoConfig, this);
        this.userEntityDao = new UserEntityDao(this.userEntityDaoConfig, this);
        registerDao(AppBlackRoster.class, this.appBlackRosterDao);
        registerDao(AppConfig.class, this.appConfigDao);
        registerDao(AppInfo.class, this.appInfoDao);
        registerDao(AppInstalledStatus.class, this.appInstalledStatusDao);
        registerDao(AppNotification.class, this.appNotificationDao);
        registerDao(AppSwitch.class, this.appSwitchDao);
        registerDao(AppUpdateStatus.class, this.appUpdateStatusDao);
        registerDao(AppUpdateTask.class, this.appUpdateTaskDao);
        registerDao(AutoLogTaskData.class, this.autoLogTaskDataDao);
        registerDao(ClassEntity.class, this.classEntityDao);
        registerDao(FirewallConfig.class, this.firewallConfigDao);
        registerDao(FirewallRoster.class, this.firewallRosterDao);
        registerDao(FirewallRule.class, this.firewallRuleDao);
        registerDao(MemberEntity.class, this.memberEntityDao);
        registerDao(MessageEntity.class, this.messageEntityDao);
        registerDao(ModulePermission.class, this.modulePermissionDao);
        registerDao(PersonalAppData.class, this.personalAppDataDao);
        registerDao(UserEntity.class, this.userEntityDao);
    }

    public void clear() {
        this.appBlackRosterDaoConfig.clearIdentityScope();
        this.appConfigDaoConfig.clearIdentityScope();
        this.appInfoDaoConfig.clearIdentityScope();
        this.appInstalledStatusDaoConfig.clearIdentityScope();
        this.appNotificationDaoConfig.clearIdentityScope();
        this.appSwitchDaoConfig.clearIdentityScope();
        this.appUpdateStatusDaoConfig.clearIdentityScope();
        this.appUpdateTaskDaoConfig.clearIdentityScope();
        this.autoLogTaskDataDaoConfig.clearIdentityScope();
        this.classEntityDaoConfig.clearIdentityScope();
        this.firewallConfigDaoConfig.clearIdentityScope();
        this.firewallRosterDaoConfig.clearIdentityScope();
        this.firewallRuleDaoConfig.clearIdentityScope();
        this.memberEntityDaoConfig.clearIdentityScope();
        this.messageEntityDaoConfig.clearIdentityScope();
        this.modulePermissionDaoConfig.clearIdentityScope();
        this.personalAppDataDaoConfig.clearIdentityScope();
        this.userEntityDaoConfig.clearIdentityScope();
    }

    public AppBlackRosterDao getAppBlackRosterDao() {
        return this.appBlackRosterDao;
    }

    public AppConfigDao getAppConfigDao() {
        return this.appConfigDao;
    }

    public AppInfoDao getAppInfoDao() {
        return this.appInfoDao;
    }

    public AppInstalledStatusDao getAppInstalledStatusDao() {
        return this.appInstalledStatusDao;
    }

    public AppNotificationDao getAppNotificationDao() {
        return this.appNotificationDao;
    }

    public AppSwitchDao getAppSwitchDao() {
        return this.appSwitchDao;
    }

    public AppUpdateStatusDao getAppUpdateStatusDao() {
        return this.appUpdateStatusDao;
    }

    public AppUpdateTaskDao getAppUpdateTaskDao() {
        return this.appUpdateTaskDao;
    }

    public AutoLogTaskDataDao getAutoLogTaskDataDao() {
        return this.autoLogTaskDataDao;
    }

    public ClassEntityDao getClassEntityDao() {
        return this.classEntityDao;
    }

    public FirewallConfigDao getFirewallConfigDao() {
        return this.firewallConfigDao;
    }

    public FirewallRosterDao getFirewallRosterDao() {
        return this.firewallRosterDao;
    }

    public FirewallRuleDao getFirewallRuleDao() {
        return this.firewallRuleDao;
    }

    public MemberEntityDao getMemberEntityDao() {
        return this.memberEntityDao;
    }

    public MessageEntityDao getMessageEntityDao() {
        return this.messageEntityDao;
    }

    public ModulePermissionDao getModulePermissionDao() {
        return this.modulePermissionDao;
    }

    public PersonalAppDataDao getPersonalAppDataDao() {
        return this.personalAppDataDao;
    }

    public UserEntityDao getUserEntityDao() {
        return this.userEntityDao;
    }
}
