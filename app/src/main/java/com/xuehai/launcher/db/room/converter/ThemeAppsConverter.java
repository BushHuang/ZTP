package com.xuehai.launcher.db.room.converter;

import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.xuehai.launcher.db.room.entities.ThemeApp;
import com.zaze.utils.JsonUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/db/room/converter/ThemeAppsConverter;", "", "()V", "apps2Json", "", "apps", "", "Lcom/xuehai/launcher/db/room/entities/ThemeApp;", "json2Apps", "json", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThemeAppsConverter {
    public final String apps2Json(List<ThemeApp> apps) {
        Intrinsics.checkNotNullParameter(apps, "apps");
        String strObjToJson = JsonUtil.objToJson(apps);
        Intrinsics.checkNotNullExpressionValue(strObjToJson, "objToJson(apps)");
        return strObjToJson;
    }

    public final List<ThemeApp> json2Apps(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return UtilExtKt.parseJsonToList(json, ThemeApp.class);
    }
}
