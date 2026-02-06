package com.xuehai.launcher.common.convert;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.data.entity.AutoLogAppData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.greendao.converter.PropertyConverter;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016J\u001a\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/common/convert/AutoLogAppDataConvert;", "Lorg/greenrobot/greendao/converter/PropertyConverter;", "", "Lcom/xuehai/launcher/common/data/entity/AutoLogAppData;", "", "()V", "convertToDatabaseValue", "entityProperty", "convertToEntityProperty", "databaseValue", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AutoLogAppDataConvert implements PropertyConverter<List<? extends AutoLogAppData>, String> {
    @Override
    public String convertToDatabaseValue(List<? extends AutoLogAppData> entityProperty) {
        if (entityProperty == null) {
            entityProperty = new ArrayList();
        }
        String json = new Gson().toJson(entityProperty);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(list)");
        return json;
    }

    @Override
    public List<AutoLogAppData> convertToEntityProperty(String databaseValue) {
        try {
            return (List) new Gson().fromJson(databaseValue, new TypeToken<List<? extends AutoLogAppData>>() {
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList();
        }
    }
}
