package com.xuehai.launcher.data.convert;

import com.google.gson.reflect.TypeToken;
import com.zaze.utils.JsonUtil;
import java.util.List;
import org.greenrobot.greendao.converter.PropertyConverter;

public class StringListConvert implements PropertyConverter<List<String>, String> {
    @Override
    public String convertToDatabaseValue(List<String> list) {
        return JsonUtil.objToJson(list);
    }

    @Override
    public List<String> convertToEntityProperty(String str) {
        return JsonUtil.parseJsonToList(str, new TypeToken<List<String>>() {
        }.getType());
    }
}
