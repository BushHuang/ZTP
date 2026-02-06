package com.xuehai.service.control;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/xuehai/service/control/ControlType;", "", "()V", "LONG_TIME_CONTROL", "", "MODULE_CONTROL", "NIGHT_CONTROL", "SCENE_CONTROL", "business_release"}, k = 1, mv = {1, 1, 15})
public final class ControlType {
    public static final ControlType INSTANCE = new ControlType();
    public static final String LONG_TIME_CONTROL = "LongTimeControl";
    public static final String MODULE_CONTROL = "ModuleControl";
    public static final String NIGHT_CONTROL = "NightControl";
    public static final String SCENE_CONTROL = "SceneControl";

    private ControlType() {
    }
}
