package com.xuehai.launcher.home;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.util.AppProgressHandler;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.home.HomeItem;
import com.xuehai.launcher.theme.widgets.Tintable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0011J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000eJ\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0018\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0011H\u0016J\u0014\u0010#\u001a\u00020\u001a2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0%J\u001e\u0010&\u001a\u00020\u001a2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010'\u001a\u00020\u000bJ\u0010\u0010(\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/home/HomeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/xuehai/launcher/home/HomeViewHolder;", "Lcom/xuehai/launcher/theme/widgets/Tintable;", "data", "", "Lcom/xuehai/launcher/home/HomeItem;", "(Ljava/util/Collection;)V", "dataList", "", "isControlLoadComplete", "", "lockedApps", "", "", "positionMap", "", "", "themeResId", "getItem", "position", "getItemCount", "getItemId", "", "getItemViewType", "initMap", "", "notify", "packageName", "onBindViewHolder", "viewHolder", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "itemType", "refreshControlApps", "disableList", "", "setDataList", "isNotify", "tint", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class HomeAdapter extends RecyclerView.Adapter<HomeViewHolder> implements Tintable {
    private int themeResId;
    private final Map<String, Integer> positionMap = new HashMap();
    private final List<HomeItem> dataList = new ArrayList();
    private final Set<String> lockedApps = new HashSet();
    private boolean isControlLoadComplete = false;

    public HomeAdapter(Collection<? extends HomeItem> collection) {
        setDataList(collection, false);
        initMap();
    }

    private final void initMap() {
        this.positionMap.clear();
    }

    public final HomeItem getItem(int position) {
        return (position < 0 || position >= this.dataList.size()) ? (HomeItem) null : this.dataList.get(position);
    }

    @Override
    public int getLength() {
        return this.dataList.size();
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getItemViewType(int position) {
        HomeItem item = getItem(position);
        if (item != null) {
            return item.getItemType();
        }
        return 1;
    }

    public final void notify(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Integer num = this.positionMap.get(packageName);
        if (num != null) {
            int iIntValue = num.intValue();
            if (getItem(iIntValue) instanceof HomeItem.AppCard) {
                notifyItemChanged(iIntValue);
            }
        }
    }

    @Override
    public void onBindViewHolder(HomeViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        HomeItem item = getItem(position);
        if (item == null) {
            return;
        }
        viewHolder.setup(item);
        viewHolder.tint(this.themeResId);
        if (item instanceof HomeItem.AppCard) {
            HomeItem.AppCard appCard = (HomeItem.AppCard) item;
            String packageName = appCard.getPackageName();
            Integer numValueOf = Integer.valueOf(position);
            Map<String, Integer> map = this.positionMap;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            map.put(packageName, numValueOf);
            if (viewHolder instanceof AppCardHolder) {
                if (this.lockedApps.contains(packageName)) {
                    MyLog.i("[Lc]::Control_app_state", "当前应用需要管控并显示锁定图标：" + packageName);
                    ((AppCardHolder) viewHolder).lockApp();
                } else {
                    ((AppCardHolder) viewHolder).unlockApp();
                }
                ((AppCardHolder) viewHolder).updateAppStatus(appCard, AppProgressHandler.INSTANCE.getUpdateDetail(packageName), this.isControlLoadComplete);
            }
        }
    }

    @Override
    public HomeViewHolder onCreateViewHolder(ViewGroup viewGroup, int itemType) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        HomeViewHolder homeViewHolderCreate = HomeViewHolder.INSTANCE.create(viewGroup, itemType);
        homeViewHolderCreate.setIsRecyclable(false);
        return homeViewHolderCreate;
    }

    public final void refreshControlApps(Set<String> disableList) {
        Intrinsics.checkNotNullParameter(disableList, "disableList");
        MyLog.i("[Lc]::Control_app_state", "当前需要禁用的APP图标集合：" + disableList);
        HashSet<String> hashSet = new HashSet(this.lockedApps);
        this.lockedApps.clear();
        this.lockedApps.addAll(disableList);
        StringBuilder sb = new StringBuilder();
        for (String str : disableList) {
            if (hashSet.contains(str)) {
                sb.append("新增的锁定应用，已经在历史锁定数据中了，不需要重新锁定：" + str + '\n');
                hashSet.remove(str);
            } else {
                sb.append("新增显示锁定状态的应用：" + str + '\n');
                notify(str);
            }
        }
        for (String str2 : hashSet) {
            sb.append("historySet中还有数据，则都需要解除锁定状态：" + str2 + '\n');
            notify(str2);
        }
        this.isControlLoadComplete = true;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        MyLog.i("[Lc]::Control_app_state", string);
    }

    public final void setDataList(Collection<? extends HomeItem> data, boolean isNotify) {
        this.dataList.clear();
        if (!(data == null || data.isEmpty())) {
            this.dataList.addAll(data);
        }
        if (isNotify) {
            notifyItemRangeChanged(0, getLength());
        }
    }

    @Override
    public void tint(int themeResId) {
        if (this.themeResId != themeResId) {
            this.themeResId = themeResId;
            notifyItemRangeChanged(0, getLength());
        }
    }
}
