package com.xuehai.launcher.data.util;

import android.content.Context;
import android.view.View;
import android.widget.RadioButton;
import com.xuehai.launcher.common.R;
import com.zaze.utils.ZStringUtil;

public class SegmentGroupHelper {
    public static RadioButton createClassRadioButton(Context context, int i, String str) {
        return initRadioButton((RadioButton) View.inflate(context, R.layout.class_radio_button, null), i, str);
    }

    public static RadioButton createRadioButton(Context context, int i, String str) {
        return initRadioButton((RadioButton) View.inflate(context, R.layout.radio_button_view, null), i, str);
    }

    public static RadioButton createRadioButton(Context context, int i, String str, int i2) {
        return initRadioButton((RadioButton) View.inflate(context, i2, null), i, str);
    }

    private static RadioButton initRadioButton(RadioButton radioButton, int i, String str) {
        radioButton.setId(i);
        radioButton.setText(ZStringUtil.parseString(str, ""));
        return radioButton;
    }
}
