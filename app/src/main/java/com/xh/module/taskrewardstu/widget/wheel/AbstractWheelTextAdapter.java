package com.xh.module.taskrewardstu.widget.wheel;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xuehai.provider.core.font.FontProvider;
import com.xuehai.provider.core.font.FontType;
import java.util.HashMap;
import java.util.Map;

public abstract class AbstractWheelTextAdapter extends AbstractWheelAdapter {
    public static final int DEFAULT_TEXT_COLOR = -10987432;
    public static final int DEFAULT_TEXT_SIZE = 18;
    public static final int LABEL_COLOR = -9437072;
    protected static final int NO_RESOURCE = 0;
    public static final int TEXT_VIEW_ITEM_RESOURCE = -1;
    protected Context context;
    private int defaultSize;
    private int defaultTextColor;
    protected int emptyItemResourceId;
    protected LayoutInflater inflater;
    private int itemHeight;
    protected int itemResourceId;
    protected int itemTextResourceId;
    protected Map<Integer, TextView> maps;
    protected LinearLayout.LayoutParams params;
    protected int position;
    private int selectSize;
    private int selectTextColor;
    private int textColor;
    private int textSize;

    protected AbstractWheelTextAdapter(Context context) {
        this(context, -1);
    }

    protected AbstractWheelTextAdapter(Context context, int i) {
        this(context, i, 0);
    }

    protected AbstractWheelTextAdapter(Context context, int i, int i2) {
        this.textColor = -10987432;
        this.textSize = 18;
        this.defaultSize = 22;
        this.selectSize = 24;
        this.position = -1;
        this.maps = new HashMap();
        this.selectTextColor = -10987432;
        this.defaultTextColor = -10987432;
        this.itemHeight = 0;
        this.context = context;
        this.itemResourceId = i;
        this.itemTextResourceId = i2;
        this.inflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.params = new LinearLayout.LayoutParams(-1, context.getResources().getDimensionPixelOffset(R.dimen.dp_56));
    }

    protected void configureCurrentTextView(TextView textView) {
        textView.setTextColor(this.textColor);
        textView.setTypeface(FontProvider.getTypeface(FontType.SANS_MEDIUM));
        textView.setGravity(17);
        textView.setTextSize(this.selectSize);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
    }

    protected void configureTextView(TextView textView) {
        textView.setTextColor(this.textColor);
        textView.setTypeface(FontProvider.getTypeface(FontType.SANS_REGULAR));
        textView.setGravity(17);
        textView.setTextSize(this.defaultSize);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
    }

    public int getDefaultTextColor() {
        return this.defaultTextColor;
    }

    @Override
    public View getEmptyItem(View view, ViewGroup viewGroup) {
        if (view == null) {
            view = getView(this.emptyItemResourceId, viewGroup);
        }
        if (this.emptyItemResourceId == -1 && (view instanceof TextView)) {
            configureTextView((TextView) view);
        }
        return view;
    }

    public int getEmptyItemResource() {
        return this.emptyItemResourceId;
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
            }
            textView.setText(String.valueOf(itemText));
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

    public int getItemResource() {
        return this.itemResourceId;
    }

    protected abstract CharSequence getItemText(int i);

    public int getItemTextResource() {
        return this.itemTextResourceId;
    }

    public int getPosition() {
        return this.position;
    }

    public int getSelectTextColor() {
        return this.selectTextColor;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public int getTextSize() {
        return this.textSize;
    }

    public TextView getTextView(View view, int i) {
        TextView textView;
        if (i == 0) {
            try {
                textView = view instanceof TextView ? (TextView) view : i != 0 ? (TextView) view.findViewById(i) : null;
            } catch (ClassCastException e) {
                Log.e("AbstractWheelAdapter", "You must supply a resource ID for a TextView");
                throw new IllegalStateException("AbstractWheelAdapter requires the resource ID to be a TextView", e);
            }
        }
        return textView;
    }

    public View getView(int i, ViewGroup viewGroup) {
        if (i != -1) {
            if (i != 0) {
                return this.inflater.inflate(i, viewGroup, false);
            }
            return null;
        }
        TextView textView = new TextView(this.context);
        textView.setTypeface(FontProvider.getTypeface(FontType.SANS_REGULAR));
        textView.setLayoutParams(this.params);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        return textView;
    }

    public void setDefaultSize(int i) {
        this.defaultSize = i;
    }

    public void setDefaultTextColor(int i) {
        this.defaultTextColor = i;
    }

    public void setEmptyItemResource(int i) {
        this.emptyItemResourceId = i;
    }

    public void setItemHeight(int i) {
        this.itemHeight = i;
        this.params.height = i;
    }

    public void setItemResource(int i) {
        this.itemResourceId = i;
    }

    public void setItemTextResource(int i) {
        this.itemTextResourceId = i;
    }

    public void setPosition(int i) {
        if (this.maps.containsKey(Integer.valueOf(this.position))) {
            configureTextView(this.maps.get(Integer.valueOf(this.position)));
        }
        this.position = i;
        if (this.maps.containsKey(Integer.valueOf(i))) {
            configureCurrentTextView(this.maps.get(Integer.valueOf(this.position)));
        }
    }

    public void setSelectSize(int i) {
        this.selectSize = i;
    }

    public void setSelectTextColor(int i) {
        this.selectTextColor = i;
    }

    public void setTextColor(int i) {
        this.textColor = i;
    }

    public void setTextSize(int i) {
        this.textSize = i;
    }
}
