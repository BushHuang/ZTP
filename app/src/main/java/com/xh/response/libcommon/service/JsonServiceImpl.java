package com.xh.response.libcommon.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.service.SerializationService;
import com.xh.xhcore.common.util.JsonUtil;
import java.lang.reflect.Type;

public class JsonServiceImpl implements SerializationService {
    @Override
    public void init(Context context) {
    }

    @Override
    public <T> T json2Object(String str, Class<T> cls) {
        return (T) JsonUtil.parseObject(str, (Class) cls);
    }

    @Override
    public String object2Json(Object obj) {
        return JsonUtil.toJsonString(obj);
    }

    @Override
    public <T> T parseObject(String str, Type type) {
        return (T) JsonUtil.parseObject(str, type);
    }
}
