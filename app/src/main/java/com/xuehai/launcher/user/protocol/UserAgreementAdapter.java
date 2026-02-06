package com.xuehai.launcher.user.protocol;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.xuehai.launcher.common.adapter.BaseFragmentAdapter;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001B1\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u001a\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/user/protocol/UserAgreementAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseFragmentAdapter;", "Lkotlin/Pair;", "", "fm", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "list", "", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/util/Collection;)V", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserAgreementAdapter extends BaseFragmentAdapter<Pair<? extends String, ? extends String>> {
    public UserAgreementAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, Collection<Pair<String, String>> collection) {
        super(fragmentManager, lifecycle, collection);
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
    }

    @Override
    public Fragment createFragment(int position) {
        Pair<? extends String, ? extends String> pair = getDataList().get(position);
        Intrinsics.checkNotNullExpressionValue(pair, "dataList[position]");
        Pair<? extends String, ? extends String> pair2 = pair;
        return UserAgreementFragment.INSTANCE.newInstance(pair2.getFirst(), pair2.getSecond());
    }
}
