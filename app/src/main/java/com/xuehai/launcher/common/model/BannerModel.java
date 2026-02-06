package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.Banner;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0014\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006H&J\u001c\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/common/model/BannerModel;", "", "getBanners", "", "Lcom/xuehai/launcher/common/data/entity/Banner;", "observerBanners", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "refresh", "Lkotlinx/coroutines/flow/Flow;", "modeId", "", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface BannerModel {
    List<Banner> getBanners();

    MutableSharedFlow<List<Banner>> observerBanners();

    Flow<List<Banner>> refresh(long modeId);
}
