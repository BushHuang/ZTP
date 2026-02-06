package com.xuehai.launcher.data.convert;

import com.xuehai.launcher.common.data.entity.FirewallConfig;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.zaze.utils.JsonUtil;
import java.util.List;
import org.greenrobot.greendao.converter.PropertyConverter;

public class TimePeriodListConvert implements PropertyConverter<List<FirewallConfig.TimePeriod>, String> {
    @Override
    public String convertToDatabaseValue(List<FirewallConfig.TimePeriod> list) {
        return JsonUtil.objToJson(list);
    }

    @Override
    public List<FirewallConfig.TimePeriod> convertToEntityProperty(String str) {
        return UtilExtKt.parseJsonToList(str, FirewallConfig.TimePeriod.class);
    }
}
