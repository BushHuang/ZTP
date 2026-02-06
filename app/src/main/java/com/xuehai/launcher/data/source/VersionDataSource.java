package com.xuehai.launcher.data.source;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/xuehai/launcher/data/source/VersionDataSource;", "", "Local", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface VersionDataSource {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H&J\u0017\u0010\f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/data/source/VersionDataSource$Local;", "", "getAppSecurityVersion", "", "getFirewallConfigVersion", "getFirewallRulesVersion", "getMessageListVersion", "updateAppSecurityVersion", "", "version", "updateFirewallConfigVersion", "updateFirewallRulesVersion", "updateMessageListVersion", "(Ljava/lang/Long;)V", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        long getAppSecurityVersion();

        long getFirewallConfigVersion();

        long getFirewallRulesVersion();

        long getMessageListVersion();

        void updateAppSecurityVersion(long version);

        void updateFirewallConfigVersion(long version);

        void updateFirewallRulesVersion(long version);

        void updateMessageListVersion(Long version);
    }
}
