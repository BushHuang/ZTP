package com.iflytek.oauth.db;

import android.content.ContentValues;
import java.util.Map;

public interface DBSuperEntity {
    ContentValues getFieldsMap();

    void setFieldsMap(Map<String, Object> map);
}
