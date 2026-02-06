package com.xuehai.launcher.common.constants;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/common/constants/BFRouterPath;", "", "()V", "HOME_ACTIVITY", "", "LOGIN_ACTIVITY", "USER_APPLICATION_ACTIVITY", "USER_CENTER_ACTIVITY", "USER_DETAIL_ACTIVITY", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BFRouterPath {
    public static final String HOME_ACTIVITY = "/bf/home";
    public static final BFRouterPath INSTANCE = new BFRouterPath();
    public static final String LOGIN_ACTIVITY = "/bf/user/login";
    public static final String USER_APPLICATION_ACTIVITY = "/bf/user/app";
    public static final String USER_CENTER_ACTIVITY = "/bf/user/center";
    public static final String USER_DETAIL_ACTIVITY = "/bf/user/detail";

    private BFRouterPath() {
    }
}
