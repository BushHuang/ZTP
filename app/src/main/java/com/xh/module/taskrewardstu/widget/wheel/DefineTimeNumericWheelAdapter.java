package com.xh.module.taskrewardstu.widget.wheel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class DefineTimeNumericWheelAdapter extends AbstractWheelTextAdapter {
    public static final int DEFAULT_MAX_VALUE = 9;
    private static final int DEFAULT_MIN_VALUE = 0;
    private Context context;
    private List<Integer> dataList;
    private String format;
    private String label;
    private String little;
    private int maxValue;
    private int minValue;

    public DefineTimeNumericWheelAdapter(Context context) {
        this(context, 0, 9);
    }

    public DefineTimeNumericWheelAdapter(Context context, int i, int i2) {
        this(context, i, i2, null);
    }

    public DefineTimeNumericWheelAdapter(Context context, int i, int i2, String str) {
        super(context);
        this.context = context;
        this.minValue = i;
        this.maxValue = i2;
        this.format = str;
        initData();
    }

    private void initData() {
        this.dataList = new ArrayList();
        for (int i = this.minValue; i < this.maxValue + 1; i++) {
            this.dataList.add(Integer.valueOf(i));
        }
    }

    public List<Integer> getDataList() {
        return this.dataList;
    }

    @Override
    public View getItem(int i, View view, ViewGroup viewGroup) {
        if (i < 0 || i >= getItemsCount()) {
            return null;
        }
        if (view == null) {
            view = getView(this.itemResourceId, viewGroup);
        }
        TextView textView = getTextView(view, this.itemTextResourceId);
        if (textView != null) {
            CharSequence itemText = getItemText(i);
            if (itemText == null) {
                itemText = "";
            } else {
                String str = this.little;
                if (str != null && this.minValue == i) {
                    itemText = str;
                }
            }
            textView.setText(((Object) itemText) + this.label);
            if (this.itemResourceId == -1) {
                if (i == this.position) {
                    configureCurrentTextView(textView);
                } else {
                    configureTextView(textView);
                }
            }
        }
        this.maps.put(Integer.valueOf(i), textView);
        return view;
    }

    @Override
    public CharSequence getItemText(int i) {
        if (i < 0 || i >= getItemsCount()) {
            return null;
        }
        int i2 = this.minValue + i;
        String str = this.format;
        return str != null ? String.format(str, Integer.valueOf(i2)) : Integer.toString(i2);
    }

    @Override
    public int getItemsCount() {
        return (this.maxValue - this.minValue) + 1;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setLittle(String str) {
        this.little = str;
    }
}
