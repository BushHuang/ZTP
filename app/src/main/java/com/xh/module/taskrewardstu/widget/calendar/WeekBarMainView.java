package com.xh.module.taskrewardstu.widget.calendar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.widget.calendar.WeekBarMainView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/calendar/WeekBarMainView;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defItemList", "", "Lcom/xh/module/taskrewardstu/widget/calendar/WeekBarMainView$WeekBarItem;", "getDefItemList", "()Ljava/util/List;", "defItemList$delegate", "Lkotlin/Lazy;", "mAdapter", "Lcom/xh/module/taskrewardstu/widget/calendar/WeekBarMainView$WeekBarAdapter;", "getMAdapter", "()Lcom/xh/module/taskrewardstu/widget/calendar/WeekBarMainView$WeekBarAdapter;", "mAdapter$delegate", "WeekBarAdapter", "WeekBarItem", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WeekBarMainView extends RecyclerView {
    public Map<Integer, View> _$_findViewCache;

    private final Lazy defItemList;

    private final Lazy mAdapter;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¨\u0006\u000b"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/calendar/WeekBarMainView$WeekBarAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/widget/calendar/WeekBarMainView$WeekBarItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "convert", "", "holder", "item", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class WeekBarAdapter extends BaseQuickAdapter<WeekBarItem, BaseViewHolder> {
        public WeekBarAdapter(List<WeekBarItem> list) {
            super(R.layout.taskrewardstu_rcv_item_calendar_week_bar, list);
            Intrinsics.checkNotNullParameter(list, "data");
        }

        @Override
        protected void convert(BaseViewHolder holder, WeekBarItem item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            holder.setText(R.id.tv_week, item.getShowText());
            holder.setTextColorRes(R.id.tv_week, item.getTextColor());
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/calendar/WeekBarMainView$WeekBarItem;", "", "index", "", "showText", "", "textColor", "(ILjava/lang/String;I)V", "getIndex", "()I", "getShowText", "()Ljava/lang/String;", "getTextColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class WeekBarItem {
        private final int index;
        private final String showText;
        private final int textColor;

        public WeekBarItem(int i, String str, int i2) {
            Intrinsics.checkNotNullParameter(str, "showText");
            this.index = i;
            this.showText = str;
            this.textColor = i2;
        }

        public WeekBarItem(int i, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, (i3 & 4) != 0 ? R.color.taskrewardstu_000000_40 : i2);
        }

        public static WeekBarItem copy$default(WeekBarItem weekBarItem, int i, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = weekBarItem.index;
            }
            if ((i3 & 2) != 0) {
                str = weekBarItem.showText;
            }
            if ((i3 & 4) != 0) {
                i2 = weekBarItem.textColor;
            }
            return weekBarItem.copy(i, str, i2);
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getShowText() {
            return this.showText;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        public final WeekBarItem copy(int index, String showText, int textColor) {
            Intrinsics.checkNotNullParameter(showText, "showText");
            return new WeekBarItem(index, showText, textColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WeekBarItem)) {
                return false;
            }
            WeekBarItem weekBarItem = (WeekBarItem) other;
            return this.index == weekBarItem.index && Intrinsics.areEqual(this.showText, weekBarItem.showText) && this.textColor == weekBarItem.textColor;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getShowText() {
            return this.showText;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        public int hashCode() {
            return (((this.index * 31) + this.showText.hashCode()) * 31) + this.textColor;
        }

        public String toString() {
            return "WeekBarItem(index=" + this.index + ", showText=" + this.showText + ", textColor=" + this.textColor + ')';
        }
    }

    public WeekBarMainView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public WeekBarMainView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public WeekBarMainView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.defItemList = LazyKt.lazy(new Function0<ArrayList<WeekBarItem>>() {
            @Override
            public final ArrayList<WeekBarMainView.WeekBarItem> invoke() {
                int i2 = 0;
                int i3 = 4;
                DefaultConstructorMarker defaultConstructorMarker = null;
                return CollectionsKt.arrayListOf(new WeekBarMainView.WeekBarItem(1, "一", 0, 4, null), new WeekBarMainView.WeekBarItem(2, "二", 0, 4, null), new WeekBarMainView.WeekBarItem(3, "三", i2, i3, defaultConstructorMarker), new WeekBarMainView.WeekBarItem(4, "四", i2, i3, defaultConstructorMarker), new WeekBarMainView.WeekBarItem(5, "五", i2, i3, defaultConstructorMarker), new WeekBarMainView.WeekBarItem(6, "六", i2, i3, defaultConstructorMarker), new WeekBarMainView.WeekBarItem(7, "日", i2, i3, defaultConstructorMarker));
            }
        });
        this.mAdapter = LazyKt.lazy(new Function0<WeekBarAdapter>() {
            {
                super(0);
            }

            @Override
            public final WeekBarMainView.WeekBarAdapter invoke() {
                return new WeekBarMainView.WeekBarAdapter(this.this$0.getDefItemList());
            }
        });
        setLayoutManager(new GridLayoutManager(context, 7));
        setAdapter(getMAdapter());
    }

    public WeekBarMainView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.recyclerViewStyle : i);
    }

    private final List<WeekBarItem> getDefItemList() {
        return (List) this.defItemList.getValue();
    }

    private final WeekBarAdapter getMAdapter() {
        return (WeekBarAdapter) this.mAdapter.getValue();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }
}
