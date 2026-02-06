package com.xuehai.launcher.data.convert;

import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.zaze.utils.JsonUtil;
import java.util.List;
import org.greenrobot.greendao.converter.PropertyConverter;

public class IntegerListConvert implements PropertyConverter<List<Integer>, String> {
    @Override
    public String convertToDatabaseValue(List<Integer> list) {
        return JsonUtil.objToJson(list);
    }

    @Override
    public List<Integer> convertToEntityProperty(String str) {
        return UtilExtKt.parseJsonToList(str, Integer.class);
    }
}
