package com.xh.module.taskrewardstu.modules.usertask.adapter;

import android.content.Context;
import com.xh.module.taskrewardstu.widget.wheel.AbstractWheelTextAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0015\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\fH\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/adapter/FiveStepWheelAdapter;", "Lcom/xh/module/taskrewardstu/widget/wheel/AbstractWheelTextAdapter;", "context", "Landroid/content/Context;", "dataList", "", "", "(Landroid/content/Context;Ljava/util/List;)V", "getDataList", "()Ljava/util/List;", "getItem", "index", "", "(I)Ljava/lang/Long;", "getItemText", "", "getItemsCount", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FiveStepWheelAdapter extends AbstractWheelTextAdapter {
    private final List<Long> dataList;

    public FiveStepWheelAdapter(Context context, List<Long> list) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "dataList");
        this.dataList = list;
    }

    public final List<Long> getDataList() {
        return this.dataList;
    }

    public final Long getItem(int index) {
        boolean z = false;
        if (index >= 0 && index < getItemsCount()) {
            z = true;
        }
        if (z) {
            return this.dataList.get(index);
        }
        return null;
    }

    @Override
    protected CharSequence getItemText(int index) {
        boolean z = false;
        if (index >= 0 && index < getItemsCount()) {
            z = true;
        }
        if (z) {
            return String.valueOf(this.dataList.get(index).longValue());
        }
        return null;
    }

    @Override
    public int getItemsCount() {
        return this.dataList.size();
    }
}
