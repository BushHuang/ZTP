package com.xuehai.launcher.home;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.xuehai.launcher.common.data.entity.HomePage;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/home/HomePagerAdapterStudent;", "Lcom/xuehai/launcher/home/HomePagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "list", "", "Lcom/xuehai/launcher/common/data/entity/HomePage;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/util/Collection;)V", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HomePagerAdapterStudent extends HomePagerAdapter {
    public HomePagerAdapterStudent(FragmentManager fragmentManager, Lifecycle lifecycle, Collection<HomePage> collection) {
        super(fragmentManager, lifecycle, collection);
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
    }

    public HomePagerAdapterStudent(FragmentManager fragmentManager, Lifecycle lifecycle, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentManager, lifecycle, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
