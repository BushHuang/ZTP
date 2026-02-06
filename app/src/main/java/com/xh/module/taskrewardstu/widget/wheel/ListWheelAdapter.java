package com.xh.module.taskrewardstu.widget.wheel;

import android.content.Context;
import java.util.List;

public class ListWheelAdapter<T> extends AbstractWheelTextAdapter {
    private List<T> items;

    public ListWheelAdapter(Context context, List<T> list) {
        super(context);
        this.items = list;
    }

    @Override
    protected CharSequence getItemText(int i) {
        T t = this.items.get(i);
        if (t == null || !(t instanceof String)) {
            return null;
        }
        return (String) t;
    }

    @Override
    public int getItemsCount() {
        return this.items.size();
    }
}
