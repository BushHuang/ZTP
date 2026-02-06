package com.xuehai.launcher.control.v2.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\u0010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/AppDetailTabAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "fragment", "", "Landroidx/fragment/app/Fragment;", "title", "", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;Ljava/util/List;)V", "getFm", "()Landroidx/fragment/app/FragmentManager;", "getFragment", "()Ljava/util/List;", "getTitle", "getCount", "", "getItem", "position", "getPageTitle", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppDetailTabAdapter extends FragmentStatePagerAdapter {
    private final FragmentManager fm;
    private final List<Fragment> fragment;
    private final List<String> title;

    public AppDetailTabAdapter(FragmentManager fragmentManager, List<? extends Fragment> list, List<String> list2) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        Intrinsics.checkNotNullParameter(list, "fragment");
        Intrinsics.checkNotNullParameter(list2, "title");
        this.fm = fragmentManager;
        this.fragment = list;
        this.title = list2;
    }

    @Override
    public int getCount() {
        return this.fragment.size();
    }

    public final FragmentManager getFm() {
        return this.fm;
    }

    public final List<Fragment> getFragment() {
        return this.fragment;
    }

    @Override
    public Fragment getItem(int position) {
        return this.fragment.get(position);
    }

    @Override
    public CharSequence getPageTitle(int position) {
        return this.title.get(position);
    }

    public final List<String> getTitle() {
        return this.title;
    }
}
