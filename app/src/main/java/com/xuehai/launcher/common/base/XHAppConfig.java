package com.xuehai.launcher.common.base;

import com.xh.xhcore.common.config.BaseXHAppConfig;
import com.xh.xhcore.common.config.DensityAdaptationMode;
import com.xh.xhcore.common.config.DensityConfigBuilder;
import com.xh.xhcore.common.config.IXHAppConfig;
import com.xh.xhcore.common.config.TinkerConfig;
import com.xh.xhcore.common.config.WholeLinkEnvironment;
import com.xh.xhcore.common.http.strategy.HttpConst;
import com.xuehai.launcher.common.config.ClientConfig;
import java.util.Map;

public class XHAppConfig extends BaseXHAppConfig {
    private TinkerConfig mTinkerConfig;

    @Override
    public boolean enableExtendDNS() {
        return true;
    }

    @Override
    public boolean enableLogoutWhenSignError() {
        return true;
    }

    @Override
    public String getAppId() {
        return ClientConfig.INSTANCE.getAppCode();
    }

    @Override
    public DensityConfigBuilder getDensityConfigBuilder() {
        return new DensityConfigBuilder().setDensityAdaptationMode(DensityAdaptationMode.ADAPTATION_MODE_WIDTH).setIsForbidFontSizeChangeBySystem(true).setCustomDensity(1.73f);
    }

    @Override
    public Map<String, String> getMicroServerDefaultMap() {
        return XhApplication.getInstance().getServerTypeMap();
    }

    @Override
    public IXHAppConfig.MicroServerVersion getMicroServerVersion() {
        return IXHAppConfig.MicroServerVersion.VERSION2;
    }

    @Override
    public HttpConst.RequestStrategy getRequestStrategy() {
        return HttpConst.RequestStrategy.STRATEGY_OK_HTTP;
    }

    @Override
    public TinkerConfig getTinkerConfig() {
        if (this.mTinkerConfig == null) {
            this.mTinkerConfig = new TinkerConfig().setPatchRestartOnScreenOff(true).setPatchRollbackOnScreenOff(true);
        }
        return this.mTinkerConfig;
    }

    @Override
    public WholeLinkEnvironment getWholeLinkEnvironment() {
        return WholeLinkEnvironment.RELEASE;
    }

    @Override
    public boolean isAppBuildTypeDebug() {
        return false;
    }

    @Override
    public boolean isCheckPlatformAutoKeepRunning() {
        return false;
    }

    @Override
    public boolean isInitXCrash() {
        return true;
    }

    @Override
    public boolean useV2Sign() {
        return true;
    }
}
