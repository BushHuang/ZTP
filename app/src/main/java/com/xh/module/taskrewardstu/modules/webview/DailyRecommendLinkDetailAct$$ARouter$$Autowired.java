package com.xh.module.taskrewardstu.modules.webview;

import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;

public class DailyRecommendLinkDetailAct$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    @Override
    public void inject(Object obj) {
        this.serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        DailyRecommendLinkDetailAct dailyRecommendLinkDetailAct = (DailyRecommendLinkDetailAct) obj;
        dailyRecommendLinkDetailAct.linkId = dailyRecommendLinkDetailAct.getIntent().getExtras() == null ? dailyRecommendLinkDetailAct.linkId : dailyRecommendLinkDetailAct.getIntent().getExtras().getString("linkId", dailyRecommendLinkDetailAct.linkId);
    }
}
