package com.xh.module.taskrewardstu.widget.wheel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import java.util.ArrayList;
import java.util.List;

public class ExamNumericWheelAdapter extends AbstractWheelTextAdapter {
    public static final int DEFAULT_MAX_VALUE = 9;
    private static final int DEFAULT_MIN_VALUE = 0;
    private ArrayList<View> arrayList;
    private Context context;
    private List<Integer> dataList;
    private String format;
    private String label;
    private int maxValue;
    private int minValue;
    private int position;
    private int stepNum;

    protected ExamNumericWheelAdapter(Context context) {
        super(context);
        this.stepNum = 1;
        this.arrayList = new ArrayList<>();
    }

    protected ExamNumericWheelAdapter(Context context, int i) {
        super(context, i);
        this.stepNum = 1;
        this.arrayList = new ArrayList<>();
    }

    public ExamNumericWheelAdapter(Context context, int i, int i2) {
        this(context, i, i2, null, 1);
    }

    public ExamNumericWheelAdapter(Context context, int i, int i2, int i3) {
        this(context, i, i2, null, i3);
    }

    private ExamNumericWheelAdapter(Context context, int i, int i2, String str, int i3) {
        super(context);
        this.stepNum = 1;
        this.arrayList = new ArrayList<>();
        this.context = context;
        this.minValue = i;
        this.maxValue = i2;
        this.format = str;
        this.stepNum = i3;
        initData();
    }

    private void initData() {
        this.dataList = new ArrayList();
        for (int i = this.minValue; i < this.maxValue + 1; i += 5) {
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
        textView.setTextColor(this.context.getResources().getColor(R.color.taskrewardstu_color_333333));
        textView.setTextSize(24.0f);
        if (!this.arrayList.contains(textView)) {
            this.arrayList.add(textView);
        }
        if (textView != null) {
            CharSequence itemText = getItemText(i);
            if (itemText == null) {
                itemText = "";
            }
            try {
                if (Integer.parseInt(itemText.toString()) < 10) {
                    textView.setText("0" + ((Object) itemText) + this.label);
                } else {
                    textView.setText(((Object) itemText) + this.label);
                }
            } catch (Exception unused) {
                textView.setText(((Object) itemText) + this.label);
            }
            if (this.itemResourceId == -1) {
                if (i == this.position) {
                    configureCurrentTextView(textView);
                } else {
                    configureTextView(textView);
                }
            }
        }
        return view;
    }

    @Override
    public CharSequence getItemText(int i) {
        if (i < 0 || i >= getItemsCount()) {
            return null;
        }
        int i2 = this.minValue + (i * this.stepNum);
        String str = this.format;
        return str != null ? String.format(str, Integer.valueOf(i2)) : Integer.toString(i2);
    }

    @Override
    public int getItemsCount() {
        return ((this.maxValue - this.minValue) + 1) / this.stepNum;
    }

    public ArrayList<View> getTestViews() {
        return this.arrayList;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    @Override
    public void setPosition(int i) {
        this.position = i;
        notifyDataChangedEvent();
        notifyDataInvalidatedEvent();
    }
}
