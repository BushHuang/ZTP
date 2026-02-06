package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.xh.response.libcommon.service.JsonServiceImpl;
import java.util.Map;

public class ARouter$$Group$$common implements IRouteGroup {
    @Override
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/common/json", RouteMeta.build(RouteType.PROVIDER, JsonServiceImpl.class, "/common/json", "common", null, -1, Integer.MIN_VALUE));
    }
}
