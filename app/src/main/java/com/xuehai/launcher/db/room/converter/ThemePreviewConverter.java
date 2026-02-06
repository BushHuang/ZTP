package com.xuehai.launcher.db.room.converter;

import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.zaze.utils.JsonUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0016\u0010\u0007\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/db/room/converter/ThemePreviewConverter;", "", "()V", "json2Previews", "", "", "json", "previews2Json", "previews", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThemePreviewConverter {
    public final List<String> json2Previews(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return UtilExtKt.parseJsonToList(json, String.class);
    }

    public final String previews2Json(List<String> previews) {
        Intrinsics.checkNotNullParameter(previews, "previews");
        String strObjToJson = JsonUtil.objToJson(previews);
        Intrinsics.checkNotNullExpressionValue(strObjToJson, "objToJson(previews)");
        return strObjToJson;
    }
}
