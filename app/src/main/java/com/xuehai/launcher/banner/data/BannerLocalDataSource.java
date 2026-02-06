package com.xuehai.launcher.banner.data;

import com.xh.xhcore.common.util.XmJsonUtil;
import com.xuehai.launcher.banner.data.BannerDataSource;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.Banner;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.zaze.utils.config.ConfigHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/banner/data/BannerLocalDataSource;", "Lcom/xuehai/launcher/data/db/BaseLocalDataSource;", "Lcom/xuehai/launcher/banner/data/BannerDataSource$Local;", "()V", "config", "Lcom/zaze/utils/config/ConfigHelper;", "configure", "getBanners", "", "Lcom/xuehai/launcher/common/data/entity/Banner;", "saveBanners", "", "banners", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BannerLocalDataSource extends BaseLocalDataSource implements BannerDataSource.Local {
    private ConfigHelper config = configure();

    private final ConfigHelper configure() {
        ConfigHelper configHelperNewInstance = ConfigHelper.newInstance(FilePath.BASE_PATH + '/' + SessionData.getSchoolId() + "/filebases/" + BaseApplication.INSTANCE.getInstance().getPackageName() + '/' + SessionData.getUserId() + '/' + Configuration.getEnvironmentDirName$default(0, 1, null) + "/banners.ini");
        Intrinsics.checkNotNullExpressionValue(configHelperNewInstance, "newInstance(bannerDataPath)");
        return configHelperNewInstance;
    }

    @Override
    public List<Banner> getBanners() {
        try {
            String property = this.config.getProperty("banners");
            if (property != null) {
                if (property.length() > 0) {
                    List<Banner> jsonToList = XmJsonUtil.parseJsonToList(property, Banner.class);
                    Intrinsics.checkNotNullExpressionValue(jsonToList, "{\n                XmJson…class.java)\n            }");
                    return jsonToList;
                }
            }
            return CollectionsKt.emptyList();
        } catch (Throwable th) {
            MyLog.w("[Lc]::App", "获取本地轮播图失败，解析失败！", th);
            return CollectionsKt.emptyList();
        }
    }

    @Override
    public void saveBanners(String banners) {
        Intrinsics.checkNotNullParameter(banners, "banners");
        try {
            this.config.setProperty("banners", banners);
        } catch (Throwable th) {
            MyLog.w("[Lc]::App", "保存本地轮播图失败！", th);
        }
    }
}
