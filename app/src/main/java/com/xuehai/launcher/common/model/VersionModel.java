package com.xuehai.launcher.common.model;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H&J\u0017\u0010\u000b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/common/model/VersionModel;", "", "getAppSecurityVersion", "", "getFirewallConfigVersion", "getFirewallRulesVersion", "getMessageListVersion", "updateFirewallConfigVersion", "", "version", "updateFirewallRulesVersion", "updateMessageListVersion", "(Ljava/lang/Long;)V", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface VersionModel {
    long getAppSecurityVersion();

    long getFirewallConfigVersion();

    long getFirewallRulesVersion();

    long getMessageListVersion();

    void updateFirewallConfigVersion(long version);

    void updateFirewallRulesVersion(long version);

    void updateMessageListVersion(Long version);
}
