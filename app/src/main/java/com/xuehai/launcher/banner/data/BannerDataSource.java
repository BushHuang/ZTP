package com.xuehai.launcher.banner.data;

import com.xuehai.launcher.common.data.entity.Banner;
import com.xuehai.launcher.common.http.LResponse;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/banner/data/BannerDataSource;", "", "Local", "Remote", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface BannerDataSource {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/banner/data/BannerDataSource$Local;", "", "getBanners", "", "Lcom/xuehai/launcher/common/data/entity/Banner;", "saveBanners", "", "banners", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        List<Banner> getBanners();

        void saveBanners(String banners);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/banner/data/BannerDataSource$Remote;", "", "refresh", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/http/LResponse;", "userId", "", "modeId", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        Flow<LResponse> refresh(long userId, long modeId);
    }
}
