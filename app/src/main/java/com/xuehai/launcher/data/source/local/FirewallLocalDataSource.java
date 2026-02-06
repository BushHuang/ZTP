package com.xuehai.launcher.data.source.local;

import com.xuehai.greendao.FirewallConfigDao;
import com.xuehai.greendao.FirewallRosterDao;
import com.xuehai.greendao.FirewallRuleDao;
import com.xuehai.launcher.common.constants.anno.FirewallType;
import com.xuehai.launcher.common.data.entity.FirewallConfig;
import com.xuehai.launcher.common.data.entity.FirewallRoster;
import com.xuehai.launcher.common.data.entity.FirewallRule;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.data.source.FirewallDataSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.greendao.query.WhereCondition;

public class FirewallLocalDataSource extends BaseLocalDataSource implements FirewallDataSource.Local {
    private FirewallConfigDao firewallConfigDao() {
        return getDaoSession().getFirewallConfigDao();
    }

    private FirewallRosterDao firewallRosterDao() {
        return getDaoSession().getFirewallRosterDao();
    }

    private FirewallRuleDao firewallRuleDao() {
        return getDaoSession().getFirewallRuleDao();
    }

    @Override
    public void deleteAllFirewallRules() {
        firewallRuleDao().deleteAll();
    }

    @Override
    public List<FirewallRoster> getAllFirewallRoster() {
        return firewallRosterDao().queryBuilder().list();
    }

    @Override
    public List<FirewallRoster> getAppInterfaceLevelFirewallRoster() {
        return firewallRosterDao().queryBuilder().where(FirewallRosterDao.Properties.FirewallType.eq(Integer.valueOf(FirewallType.AppInterfaceLevel.INSTANCE.getType())), new WhereCondition[0]).list();
    }

    @Override
    public List<FirewallRoster> getComponentNameFirewallRoster() {
        return firewallRosterDao().queryBuilder().where(FirewallRosterDao.Properties.Status.eq(1), FirewallRosterDao.Properties.FirewallType.eq(Integer.valueOf(FirewallType.AppInterfaceLevel.INSTANCE.getType()))).list();
    }

    @Override
    public List<FirewallRoster> getDeleteFirewallRoster() {
        return firewallRosterDao().queryBuilder().where(FirewallRosterDao.Properties.Status.eq(0), new WhereCondition[0]).list();
    }

    @Override
    public List<FirewallConfig> getFirewallConfigs() {
        firewallConfigDao().detachAll();
        return firewallConfigDao().queryBuilder().where(FirewallConfigDao.Properties.Status.eq(0), FirewallConfigDao.Properties.Deleted.eq(0)).list();
    }

    @Override
    public FirewallRoster getFirewallRoster(String str) {
        List<FirewallRoster> list = firewallRosterDao().queryBuilder().where(FirewallRosterDao.Properties.PackageName.eq(str), new WhereCondition[0]).orderDesc(FirewallRosterDao.Properties.Version).limit(1).list();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public long getFirewallRosterLatestVersion() {
        List<FirewallRoster> list = firewallRosterDao().queryBuilder().orderDesc(FirewallRosterDao.Properties.Version).limit(1).list();
        if (list.isEmpty()) {
            return 0L;
        }
        return list.get(0).getVersion();
    }

    @Override
    public List<FirewallRule> getFirewallRules() {
        return firewallRuleDao().queryBuilder().list();
    }

    @Override
    public List<FirewallRoster> getUsefulFirewallRoster() {
        return firewallRosterDao().queryBuilder().where(FirewallRosterDao.Properties.Status.eq(1), new WhereCondition[0]).list();
    }

    @Override
    public void saveFirewallConfigs(ArrayList<FirewallConfig> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        firewallConfigDao().insertOrReplaceInTx(arrayList);
    }

    @Override
    public void saveFirewallRoster(ArrayList<FirewallRoster> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        List<FirewallRoster> list = firewallRosterDao().queryBuilder().list();
        HashMap map = new HashMap();
        for (FirewallRoster firewallRoster : list) {
            map.put(firewallRoster.getKey(), firewallRoster.getId());
        }
        Iterator<FirewallRoster> it = arrayList.iterator();
        while (it.hasNext()) {
            FirewallRoster next = it.next();
            String key = next.getKey();
            if (map.containsKey(key)) {
                next.setId((Long) map.get(key));
            }
        }
        firewallRosterDao().insertOrReplaceInTx(arrayList);
    }

    @Override
    public void saveFirewallRoster(ArrayList<FirewallRoster> arrayList, long j) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        List<FirewallRoster> list = firewallRosterDao().queryBuilder().list();
        HashMap map = new HashMap();
        for (FirewallRoster firewallRoster : list) {
            map.put(firewallRoster.getKey(), firewallRoster.getId());
        }
        Iterator<FirewallRoster> it = arrayList.iterator();
        while (it.hasNext()) {
            FirewallRoster next = it.next();
            String key = next.getKey();
            if (map.containsKey(key)) {
                next.setId((Long) map.get(key));
            }
            next.setVersion(j);
        }
        firewallRosterDao().insertOrReplaceInTx(arrayList);
    }

    @Override
    public void saveFirewallRules(ArrayList<FirewallRule> arrayList) {
        firewallRuleDao().insertOrReplaceInTx(arrayList);
    }
}
