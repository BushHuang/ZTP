package com.xuehai.launcher.data.convert;

import com.xuehai.launcher.common.data.entity.Address;
import com.zaze.utils.JsonUtil;
import org.greenrobot.greendao.converter.PropertyConverter;

public class AddressConvert implements PropertyConverter<Address, String> {
    @Override
    public String convertToDatabaseValue(Address address) {
        return JsonUtil.objToJson(address);
    }

    @Override
    public Address convertToEntityProperty(String str) {
        return (Address) JsonUtil.parseJson(str, Address.class);
    }
}
