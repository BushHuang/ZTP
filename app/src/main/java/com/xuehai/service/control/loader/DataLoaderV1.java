package com.xuehai.service.control.loader;

import android.content.Context;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xuehai.service.ServerConfig;
import com.xuehai.service.control.ControlData;
import com.xuehai.service.control.ControlService;
import com.xuehai.service.control.ForbidTime;
import com.xuehai.service.control.LongTimeControl;
import com.xuehai.service.control.SceneControl;
import com.xuehai.service.control.SceneInfo;
import com.xuehai.service.control.core.SceneInfoControler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0014J0\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/xuehai/service/control/loader/DataLoaderV1;", "Lcom/xuehai/service/control/loader/DataLoader;", "()V", "controlService", "Lcom/xuehai/service/control/ControlService;", "loadAppModulePermission", "", "context", "Landroid/content/Context;", "packageName", "loadControlData", "Lcom/xuehai/service/control/ControlData;", "controlType", "syncControlData", "", "schoolId", "", "userId", "callback", "Lcom/xh/xhcore/common/http/XHRequestCallBack$HttpCallBack;", "Lcom/xuehai/service/control/ForbidTime;", "business_release"}, k = 1, mv = {1, 1, 15})
public final class DataLoaderV1 extends DataLoader {
    private final ControlService controlService = new ControlService(ServerConfig.getConfig().controlServiceConfig());

    @Override
    public String loadAppModulePermission(Context context, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        return null;
    }

    @Override
    protected ControlData loadControlData(Context context, String controlType, String packageName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(controlType, "controlType");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        ControlData sceneControl = null;
        switch (controlType.hashCode()) {
            case -1656774075:
                if (!controlType.equals("NightControl")) {
                    return null;
                }
                ForbidTime.NightForbid nightForbids = this.controlService.getNightForbids();
                Intrinsics.checkExpressionValueIsNotNull(nightForbids, "controlService.nightForbids");
                return new LongTimeControl(nightForbids.getFormatBeginTime(), nightForbids.getFormatEndTime());
            case -1053703343:
                if (!controlType.equals("SceneControl")) {
                    return null;
                }
                SceneInfo sceneInfoCheckSceneControl = SceneInfoControler.checkSceneControl(packageName, System.currentTimeMillis());
                if (sceneInfoCheckSceneControl != null) {
                    Intrinsics.checkExpressionValueIsNotNull(sceneInfoCheckSceneControl, "it");
                    sceneControl = new SceneControl(sceneInfoCheckSceneControl.getStartAt(), sceneInfoCheckSceneControl.getEndAt(), sceneInfoCheckSceneControl.getMessage());
                }
                return sceneControl;
            case -148353644:
                if (!controlType.equals("LongTimeControl")) {
                    return null;
                }
                ForbidTime.LongTime longForbidData = this.controlService.getLongForbidData(packageName, System.currentTimeMillis(), true);
                if (longForbidData != null) {
                    Intrinsics.checkExpressionValueIsNotNull(longForbidData, "it");
                    sceneControl = new LongTimeControl(longForbidData.getBeginTime(), longForbidData.getEndTime());
                }
                return sceneControl;
            case 117159217:
                if (!controlType.equals("ModuleControl")) {
                    return null;
                }
                ForbidTime.LongTime longForbidData2 = this.controlService.getLongForbidData(packageName, System.currentTimeMillis(), true);
                if (longForbidData2 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(longForbidData2, "it");
                    sceneControl = new LongTimeControl(longForbidData2.getBeginTime(), longForbidData2.getEndTime());
                }
                return sceneControl;
            default:
                return null;
        }
    }

    @Override
    public void syncControlData(Context context, long schoolId, long userId, XHRequestCallBack.HttpCallBack<ForbidTime> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.controlService.reqControlData(context, schoolId, userId, callback);
    }
}
