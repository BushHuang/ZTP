package com.xuehai.launcher.home;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.xuehai.launcher.common.adapter.BaseFragmentAdapter;
import com.xuehai.launcher.common.constants.AppLayoutType;
import com.xuehai.launcher.component.MyLog;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/home/AppPagerAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseFragmentAdapter;", "", "Lcom/xuehai/launcher/home/HomeItem;", "fm", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "pageType", "Lcom/xuehai/launcher/common/constants/AppLayoutType;", "list", "", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Lcom/xuehai/launcher/common/constants/AppLayoutType;Ljava/util/Collection;)V", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppPagerAdapter extends BaseFragmentAdapter<List<? extends HomeItem>> {
    private final AppLayoutType pageType;

    public AppPagerAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, AppLayoutType appLayoutType, Collection<? extends List<? extends HomeItem>> collection) {
        super(fragmentManager, lifecycle, collection);
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(appLayoutType, "pageType");
        this.pageType = appLayoutType;
    }

    @Override
    public Fragment createFragment(int position) {
        MyLog.i("[Lc]::", "AppPagerAdapter createFragment:" + position);
        return AppFragment.INSTANCE.newInstance(this.pageType.getType(), position);
    }
}
