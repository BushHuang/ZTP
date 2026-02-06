package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.FirewallConfig;
import com.xuehai.launcher.common.data.entity.FirewallRoster;
import com.xuehai.launcher.common.data.entity.FirewallRule;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H&J\b\u0010\f\u001a\u00020\rH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0011\u0010\u0011\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0014\u001a\u00020\rH&J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0016\u001a\u00020\rH&J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0016\u001a\u00020\rH&J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H&J$\u0010\u0019\u001a\u00020\u00032\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u001cH&J,\u0010\u0019\u001a\u00020\u00032\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u001c2\u0006\u0010\u0016\u001a\u00020\rH&J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!"}, d2 = {"Lcom/xuehai/launcher/common/model/FirewallModel;", "", "doFirewallRules", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllFirewallRoster", "", "Lcom/xuehai/launcher/common/data/entity/FirewallRoster;", "getAppInterfaceLevelFirewallRoster", "getComponentNameFirewallRoster", "getFirewallConfigs", "Lcom/xuehai/launcher/common/data/entity/FirewallConfig;", "getFirewallRosterLatestVersion", "", "getFirewallRules", "Lcom/xuehai/launcher/common/data/entity/FirewallRule;", "getUsefulFirewallRoster", "initFirewall", "refreshDynamicAppFirewall", "Lio/reactivex/Observable;", "delay", "reqFirewallConfigs", "version", "reqFirewallRules", "reqFirewallUserAppConfigs", "saveFirewallRoster", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "updateDomainFirewall", "updateFirewall", "packageName", "", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface FirewallModel {
    Object doFirewallRules(Continuation<? super Unit> continuation);

    List<FirewallRoster> getAllFirewallRoster();

    List<FirewallRoster> getAppInterfaceLevelFirewallRoster();

    List<FirewallRoster> getComponentNameFirewallRoster();

    List<FirewallConfig> getFirewallConfigs();

    long getFirewallRosterLatestVersion();

    List<FirewallRule> getFirewallRules();

    List<FirewallRoster> getUsefulFirewallRoster();

    Object initFirewall(Continuation<? super Unit> continuation);

    Observable<Unit> refreshDynamicAppFirewall(long delay);

    Observable<Unit> reqFirewallConfigs(long version);

    Observable<Unit> reqFirewallRules(long version);

    Observable<Unit> reqFirewallUserAppConfigs();

    void saveFirewallRoster(ArrayList<FirewallRoster> list);

    void saveFirewallRoster(ArrayList<FirewallRoster> list, long version);

    Observable<Unit> updateDomainFirewall();

    void updateFirewall(String packageName);
}
