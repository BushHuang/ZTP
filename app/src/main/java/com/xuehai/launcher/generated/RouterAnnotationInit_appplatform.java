package com.xuehai.launcher.generated;

import com.xuehai.launcher.WelcomeActivity;
import com.xuehai.launcher.advert.AdvertActivity;
import com.xuehai.launcher.home.HomeActivity;
import com.xuehai.launcher.network.NetworkAuthActivity;
import com.xuehai.launcher.router.ServiceLoader;

public class RouterAnnotationInit_appplatform {
    public static void init() {
        ServiceLoader.putPage("/app/advert", AdvertActivity.class, 1);
        ServiceLoader.putPage("/app/home", HomeActivity.class, 1);
        ServiceLoader.putPage("/app/network/auth", NetworkAuthActivity.class, 1);
        ServiceLoader.putPage("/app/welcome", WelcomeActivity.class, 1);
    }
}
