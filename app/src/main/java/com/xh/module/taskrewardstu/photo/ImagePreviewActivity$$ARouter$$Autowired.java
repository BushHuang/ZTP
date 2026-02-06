package com.xh.module.taskrewardstu.photo;

import android.util.Log;
import com.alibaba.android.arouter.facade.model.TypeWrapper;
import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;
import java.util.List;

public class ImagePreviewActivity$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    @Override
    public void inject(Object obj) {
        SerializationService serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        this.serializationService = serializationService;
        ImagePreviewActivity imagePreviewActivity = (ImagePreviewActivity) obj;
        if (serializationService != null) {
            imagePreviewActivity.imageList = (List) serializationService.parseObject(imagePreviewActivity.getIntent().getStringExtra("imageList"), new TypeWrapper<List<String>>() {
            }.getType());
        } else {
            Log.e("ARouter::", "You want automatic inject the field 'imageList' in class 'ImagePreviewActivity' , then you should implement 'SerializationService' to support object auto inject!");
        }
        imagePreviewActivity.imageCurIndex = imagePreviewActivity.getIntent().getIntExtra("imageCurIndex", imagePreviewActivity.imageCurIndex);
    }
}
