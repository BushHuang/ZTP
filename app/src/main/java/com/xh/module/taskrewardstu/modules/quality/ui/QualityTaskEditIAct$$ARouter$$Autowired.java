package com.xh.module.taskrewardstu.modules.quality.ui;

import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;

public class QualityTaskEditIAct$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    @Override
    public void inject(Object obj) {
        this.serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        QualityTaskEditIAct qualityTaskEditIAct = (QualityTaskEditIAct) obj;
        qualityTaskEditIAct.mQualityTaskBean = (DailyTaskDto) qualityTaskEditIAct.getIntent().getSerializableExtra("qualityTaskBean");
        qualityTaskEditIAct.startDate = qualityTaskEditIAct.getIntent().getLongExtra("startDateTime", qualityTaskEditIAct.startDate);
    }
}
