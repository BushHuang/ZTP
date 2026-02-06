package com.xuehai.launcher.data.source;

import com.xuehai.launcher.common.data.entity.FirewallConfig;
import com.xuehai.launcher.common.data.entity.FirewallRoster;
import com.xuehai.launcher.common.data.entity.FirewallRule;
import com.xuehai.launcher.common.http.LResponse;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/data/source/FirewallDataSource;", "", "Local", "Remote", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface FirewallDataSource {

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H&J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005H&J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J$\u0010\u0014\u001a\u00020\u00032\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u0017H&J$\u0010\u0018\u001a\u00020\u00032\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0017H&J,\u0010\u0018\u001a\u00020\u00032\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00172\u0006\u0010\u0019\u001a\u00020\u0010H&J \u0010\u001a\u001a\u00020\u00032\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0016j\b\u0012\u0004\u0012\u00020\u0012`\u0017H&¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/data/source/FirewallDataSource$Local;", "", "deleteAllFirewallRules", "", "getAllFirewallRoster", "", "Lcom/xuehai/launcher/common/data/entity/FirewallRoster;", "getAppInterfaceLevelFirewallRoster", "getComponentNameFirewallRoster", "getDeleteFirewallRoster", "getFirewallConfigs", "Lcom/xuehai/launcher/common/data/entity/FirewallConfig;", "getFirewallRoster", "packageName", "", "getFirewallRosterLatestVersion", "", "getFirewallRules", "Lcom/xuehai/launcher/common/data/entity/FirewallRule;", "getUsefulFirewallRoster", "saveFirewallConfigs", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "saveFirewallRoster", "version", "saveFirewallRules", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        void deleteAllFirewallRules();

        List<FirewallRoster> getAllFirewallRoster();

        List<FirewallRoster> getAppInterfaceLevelFirewallRoster();

        List<FirewallRoster> getComponentNameFirewallRoster();

        List<FirewallRoster> getDeleteFirewallRoster();

        List<FirewallConfig> getFirewallConfigs();

        FirewallRoster getFirewallRoster(String packageName);

        long getFirewallRosterLatestVersion();

        List<FirewallRule> getFirewallRules();

        List<FirewallRoster> getUsefulFirewallRoster();

        void saveFirewallConfigs(ArrayList<FirewallConfig> list);

        void saveFirewallRoster(ArrayList<FirewallRoster> list);

        void saveFirewallRoster(ArrayList<FirewallRoster> list, long version);

        void saveFirewallRules(ArrayList<FirewallRule> list);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/data/source/FirewallDataSource$Remote;", "", "reqFirewallConfigs", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "version", "", "reqFirewallRules", "reqFirewallUserAppConfigs", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        Observable<LResponse> reqFirewallConfigs(long version);

        Observable<LResponse> reqFirewallRules(long version);

        Observable<LResponse> reqFirewallUserAppConfigs();
    }
}
