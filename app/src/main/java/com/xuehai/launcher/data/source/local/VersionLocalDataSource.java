package com.xuehai.launcher.data.source.local;

import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.data.source.VersionDataSource;
import com.xuehai.launcher.db.room.entities.DataVersion;

public class VersionLocalDataSource extends BaseLocalDataSource implements VersionDataSource.Local {
    private DataVersion getVersion(String str) {
        DataVersion version = dataVersionDao().getVersion(str);
        return version == null ? new DataVersion(str, 0L) : version;
    }

    private void updateVersion(String str, long j) {
        dataVersionDao().updateVersion(new DataVersion(str, j));
    }

    @Override
    public long getAppSecurityVersion() {
        return getVersion("AppSecurityVersion").getVersion();
    }

    @Override
    public long getFirewallConfigVersion() {
        return getVersion("FirewallConfigVersion").getVersion();
    }

    @Override
    public long getFirewallRulesVersion() {
        return getVersion("FirewallRulesVersion").getVersion();
    }

    @Override
    public long getMessageListVersion() {
        return getVersion("message_version").getVersion();
    }

    @Override
    public void updateAppSecurityVersion(long j) {
        updateVersion("AppSecurityVersion", j);
    }

    @Override
    public void updateFirewallConfigVersion(long j) {
        updateVersion("FirewallConfigVersion", j);
    }

    @Override
    public void updateFirewallRulesVersion(long j) {
        updateVersion("FirewallRulesVersion", j);
    }

    @Override
    public void updateMessageListVersion(Long l) {
        if (l == null) {
            MyLog.d("[Lc]::Debug", "接口无更新");
        } else {
            updateVersion("message_version", l.longValue());
        }
    }
}
