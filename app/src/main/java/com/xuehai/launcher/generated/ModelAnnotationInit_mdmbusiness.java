package com.xuehai.launcher.generated;

import com.xuehai.launcher.router.ServiceLoader;

public class ModelAnnotationInit_mdmbusiness {
    public static void init() {
        ServiceLoader.putModel("com.xuehai.launcher.common.model.FirewallModel", "com.xuehai.launcher.common.data.FirewallModelImpl", "FirewallModelDefault", true);
        ServiceLoader.putModel("com.xuehai.launcher.common.model.MdmModel", "com.xuehai.launcher.mdm.data.MdmModelImpl", "MdmModelDefault", true);
    }
}
