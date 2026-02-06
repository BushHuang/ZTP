package com.xuehai.launcher.common.data;

import com.xuehai.launcher.common.model.VersionModel;
import com.xuehai.launcher.data.source.local.VersionLocalDataSource;
import kotlin.Deprecated;
import kotlin.Metadata;

@Deprecated(message = "")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0017\u0010\u000e\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/common/data/VersionModelImpl;", "Lcom/xuehai/launcher/common/model/VersionModel;", "()V", "localDataSource", "Lcom/xuehai/launcher/data/source/local/VersionLocalDataSource;", "getAppSecurityVersion", "", "getFirewallConfigVersion", "getFirewallRulesVersion", "getMessageListVersion", "updateFirewallConfigVersion", "", "version", "updateFirewallRulesVersion", "updateMessageListVersion", "(Ljava/lang/Long;)V", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VersionModelImpl implements VersionModel {
    private final VersionLocalDataSource localDataSource = new VersionLocalDataSource();

    @Override
    public long getAppSecurityVersion() {
        return this.localDataSource.getAppSecurityVersion();
    }

    @Override
    public long getFirewallConfigVersion() {
        return this.localDataSource.getFirewallConfigVersion();
    }

    @Override
    public long getFirewallRulesVersion() {
        return this.localDataSource.getFirewallRulesVersion();
    }

    @Override
    public long getMessageListVersion() {
        return this.localDataSource.getMessageListVersion();
    }

    @Override
    public void updateFirewallConfigVersion(long version) {
        this.localDataSource.updateFirewallConfigVersion(version);
    }

    @Override
    public void updateFirewallRulesVersion(long version) {
        this.localDataSource.updateFirewallRulesVersion(version);
    }

    @Override
    public void updateMessageListVersion(Long version) {
        this.localDataSource.updateMessageListVersion(version);
    }
}
