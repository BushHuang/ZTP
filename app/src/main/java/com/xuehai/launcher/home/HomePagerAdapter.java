package com.xuehai.launcher.home;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.xuehai.launcher.common.adapter.BaseFragmentAdapter;
import com.xuehai.launcher.common.data.entity.HomePage;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/home/HomePagerAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseFragmentAdapter;", "Lcom/xuehai/launcher/common/data/entity/HomePage;", "fm", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "list", "", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/util/Collection;)V", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class HomePagerAdapter extends BaseFragmentAdapter<HomePage> {
    public HomePagerAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, Collection<HomePage> collection) {
        super(fragmentManager, lifecycle, collection);
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
    }

    public HomePagerAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentManager, lifecycle, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    @Override
    public Fragment createFragment(int position) {
        return getDataList().get(position).getContent().invoke(Integer.valueOf(position));
    }
}
