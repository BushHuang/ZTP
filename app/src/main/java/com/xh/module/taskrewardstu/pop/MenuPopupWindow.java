package com.xh.module.taskrewardstu.pop;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.pop.BasePopupWindow;
import com.xh.module.taskrewardstu.pop.MenuPopupWindow;
import com.xh.module.taskrewardstu.pop.MenuPopupWindow.MenuItem;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.yqritc.recyclerviewflexibledivider.HorizontalDividerItemDecoration;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u0018*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0003\u0018\u0019\u001aB\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bJ\u001d\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/pop/MenuPopupWindow;", "T", "Lcom/xh/module/taskrewardstu/pop/MenuPopupWindow$MenuItem;", "Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "context", "Landroid/content/Context;", "list", "", "(Landroid/content/Context;Ljava/util/List;)V", "getList", "()Ljava/util/List;", "covertItem", "", "item", "helper", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "(Lcom/xh/module/taskrewardstu/pop/MenuPopupWindow$MenuItem;Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "getItemDecoration", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "getItemLayout", "", "onPopupWindowViewCreated", "contentView", "Landroid/view/View;", "Companion", "MenuItem", "MenuItemSimple", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class MenuPopupWindow<T extends MenuItem> extends BasePopupWindow {

    public static final Companion INSTANCE = new Companion(null);
    private final List<T> list;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/pop/MenuPopupWindow$Companion;", "", "()V", "of", "Lcom/xh/module/taskrewardstu/pop/MenuPopupWindow;", "Lcom/xh/module/taskrewardstu/pop/MenuPopupWindow$MenuItemSimple;", "context", "Landroid/content/Context;", "list", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MenuPopupWindow<MenuItemSimple> of(Context context, List<MenuItemSimple> list) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(list, "list");
            return new MenuPopupWindow<>(context, list);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/pop/MenuPopupWindow$MenuItem;", "", "getShowText", "", "isSelect", "", "onClick", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface MenuItem {
        String getShowText();

        boolean isSelect();

        void onClick();
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/xh/module/taskrewardstu/pop/MenuPopupWindow$MenuItemSimple;", "Lcom/xh/module/taskrewardstu/pop/MenuPopupWindow$MenuItem;", "name", "", "selectVal", "", "click", "Lkotlin/Function0;", "", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "getClick", "()Lkotlin/jvm/functions/Function0;", "getName", "()Ljava/lang/String;", "getSelectVal", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "getShowText", "hashCode", "", "isSelect", "onClick", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MenuItemSimple implements MenuItem {
        private final Function0<Unit> click;
        private final String name;
        private final boolean selectVal;

        public MenuItemSimple(String str, boolean z, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.name = str;
            this.selectVal = z;
            this.click = function0;
        }

        public MenuItemSimple(String str, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, (i & 4) != 0 ? null : function0);
        }

        public static MenuItemSimple copy$default(MenuItemSimple menuItemSimple, String str, boolean z, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                str = menuItemSimple.name;
            }
            if ((i & 2) != 0) {
                z = menuItemSimple.selectVal;
            }
            if ((i & 4) != 0) {
                function0 = menuItemSimple.click;
            }
            return menuItemSimple.copy(str, z, function0);
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getSelectVal() {
            return this.selectVal;
        }

        public final Function0<Unit> component3() {
            return this.click;
        }

        public final MenuItemSimple copy(String name, boolean selectVal, Function0<Unit> click) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new MenuItemSimple(name, selectVal, click);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MenuItemSimple)) {
                return false;
            }
            MenuItemSimple menuItemSimple = (MenuItemSimple) other;
            return Intrinsics.areEqual(this.name, menuItemSimple.name) && this.selectVal == menuItemSimple.selectVal && Intrinsics.areEqual(this.click, menuItemSimple.click);
        }

        public final Function0<Unit> getClick() {
            return this.click;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getSelectVal() {
            return this.selectVal;
        }

        @Override
        public String getShowText() {
            return this.name;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            boolean z = this.selectVal;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (iHashCode + i) * 31;
            Function0<Unit> function0 = this.click;
            return i2 + (function0 == null ? 0 : function0.hashCode());
        }

        @Override
        public boolean isSelect() {
            return this.selectVal;
        }

        @Override
        public void onClick() {
            Function0<Unit> function0 = this.click;
            if (function0 == null) {
                return;
            }
            function0.invoke();
        }

        public String toString() {
            return "MenuItemSimple(name=" + this.name + ", selectVal=" + this.selectVal + ", click=" + this.click + ')';
        }
    }

    public MenuPopupWindow(Context context, List<T> list) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        setMLayoutId(R.layout.taskrewardstu_pop_menu_1);
    }

    private static final void m242onPopupWindowViewCreated$lambda1(MenuPopupWindow menuPopupWindow, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(menuPopupWindow, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        Object itemOrNull = baseQuickAdapter.getItemOrNull(i);
        MenuItem menuItem = itemOrNull instanceof MenuItem ? (MenuItem) itemOrNull : null;
        if (menuItem == null) {
            return;
        }
        menuItem.onClick();
        menuPopupWindow.dismiss();
    }

    public void covertItem(T item, BaseViewHolder helper) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(helper, "helper");
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) helper.getView(R.id.tv_item);
        helper.setText(R.id.tv_item, item.getShowText());
        fontAdjustTextView.setSelected(item.isSelect());
    }

    public RecyclerView.ItemDecoration getItemDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new HorizontalDividerItemDecoration.Builder(context).color(Color.parseColor("#0FFFFFFF")).margin(CommonExtendKt.dp2px(Float.valueOf(1.0f))).build();
    }

    public int getItemLayout() {
        return R.layout.taskrewardstu_item_pop_menu_def;
    }

    public final List<T> getList() {
        return this.list;
    }

    @Override
    public void onPopupWindowViewCreated(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.onPopupWindowViewCreated(contentView);
        RecyclerView recyclerView = (RecyclerView) contentView.findViewById(R.id.recycler_view);
        final int itemLayout = getItemLayout();
        final List<T> list = this.list;
        BaseQuickAdapter<T, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<T, BaseViewHolder>(this, itemLayout, list) {
            final MenuPopupWindow<T> this$0;

            {
                this.this$0 = this;
            }

            @Override
            protected void convert(BaseViewHolder holder, MenuPopupWindow.MenuItem item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                this.this$0.covertItem(item, holder);
            }
        };
        RecyclerView.ItemDecoration itemDecoration = getItemDecoration(getContext());
        if (itemDecoration != null) {
            recyclerView.addItemDecoration(itemDecoration);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(baseQuickAdapter);
        baseQuickAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i) {
                MenuPopupWindow.m242onPopupWindowViewCreated$lambda1(this.f$0, baseQuickAdapter2, view, i);
            }
        });
    }
}
