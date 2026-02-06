package com.xh.response.libcommon.widget;

import android.view.View;

public interface CommonItemClickCallBack<T> {
    void onItemClick(T t, int i, View view);
}
