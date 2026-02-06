package com.xh.module.taskrewardstu.modules.webview;

import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;

public class BaseWebViewActivity$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    @Override
    public void inject(Object obj) {
        this.serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        BaseWebViewActivity baseWebViewActivity = (BaseWebViewActivity) obj;
        baseWebViewActivity.pageTitle = baseWebViewActivity.getIntent().getExtras() == null ? baseWebViewActivity.pageTitle : baseWebViewActivity.getIntent().getExtras().getString("pageTitle", baseWebViewActivity.pageTitle);
        baseWebViewActivity.pageUrl = baseWebViewActivity.getIntent().getExtras() == null ? baseWebViewActivity.pageUrl : baseWebViewActivity.getIntent().getExtras().getString("pageUrl", baseWebViewActivity.pageUrl);
        baseWebViewActivity.needTitleBarAndProgress = baseWebViewActivity.getIntent().getBooleanExtra("needTitleBarAndProgress", baseWebViewActivity.needTitleBarAndProgress);
    }
}
