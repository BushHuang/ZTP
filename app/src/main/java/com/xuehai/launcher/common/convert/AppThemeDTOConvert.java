package com.xuehai.launcher.common.convert;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.data.entity.AppThemeDTO;
import com.xuehai.launcher.component.MyLog;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.converter.PropertyConverter;

public class AppThemeDTOConvert implements PropertyConverter<List<AppThemeDTO>, String> {
    @Override
    public String convertToDatabaseValue(List<AppThemeDTO> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        String json = new Gson().toJson(list);
        MyLog.e("AppThemeDTOConvert", json);
        return json;
    }

    @Override
    public List<AppThemeDTO> convertToEntityProperty(String str) {
        try {
            List<AppThemeDTO> list = (List) new Gson().fromJson(str, new TypeToken<List<AppThemeDTO>>() {
            }.getType());
            MyLog.e("AppThemeDTOConvert", new Gson().toJson(list));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList();
        }
    }
}
