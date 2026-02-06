package com.xh.inputmethod.constant;

import android.text.TextUtils;
import android.util.SparseArray;
import android.view.inputmethod.EditorInfo;

public class ImeActionOptions {
    public static final String DEFAULT_LABEL = "换行";
    public static final int IME_ACTION_CUSTOM_LABEL = 256;
    private static SparseArray<String> imeOptionsMap;

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        imeOptionsMap = sparseArray;
        sparseArray.put(4, "发送");
        imeOptionsMap.put(6, "完成");
        imeOptionsMap.put(2, "转到");
        imeOptionsMap.put(3, "搜索");
        imeOptionsMap.put(5, "下一步");
        imeOptionsMap.put(7, "上一步");
    }

    private static String getActionLabel(int i) {
        String str = imeOptionsMap.get(i);
        return str != null ? str : "换行";
    }

    public static String getImeActionLabel(EditorInfo editorInfo) {
        CharSequence actionLabel;
        if (editorInfo == null) {
            return "换行".toString();
        }
        int imeOptionsActionIdFromEditorInfo = getImeOptionsActionIdFromEditorInfo(editorInfo);
        if (256 == imeOptionsActionIdFromEditorInfo) {
            int length = editorInfo.actionLabel.length();
            actionLabel = editorInfo.actionLabel;
            if (length > 3) {
                actionLabel = actionLabel.subSequence(0, 3);
            }
        } else {
            actionLabel = getActionLabel(imeOptionsActionIdFromEditorInfo);
        }
        return actionLabel.toString();
    }

    private static int getImeOptionsActionIdFromEditorInfo(EditorInfo editorInfo) {
        if ((editorInfo.imeOptions & 1073741824) != 0) {
            return 1;
        }
        if (TextUtils.isEmpty(editorInfo.actionLabel)) {
            return editorInfo.imeOptions & 255;
        }
        return 256;
    }
}
