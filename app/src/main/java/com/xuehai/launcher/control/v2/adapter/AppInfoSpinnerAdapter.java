package com.xuehai.launcher.control.v2.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.control.R;
import java.util.List;

public class AppInfoSpinnerAdapter extends BaseAdapter {
    private final Context mContext;
    private final List<StudentControlInfoEntity.AppUseTimeDTO> mList;

    public AppInfoSpinnerAdapter(List<StudentControlInfoEntity.AppUseTimeDTO> list, Context context) {
        this.mList = list;
        this.mContext = context;
    }

    @Override
    public int getCount() {
        return this.mList.size();
    }

    @Override
    public StudentControlInfoEntity.AppUseTimeDTO getItem(int i) {
        return this.mList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_spinner_text, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.text1);
        if (viewInflate != null) {
            textView.setText(this.mList.get(i).getName());
        }
        return viewInflate;
    }
}
