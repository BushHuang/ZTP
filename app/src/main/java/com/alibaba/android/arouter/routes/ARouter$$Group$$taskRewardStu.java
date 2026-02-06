package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.xh.module.taskrewardstu.modules.quality.ui.QualityTaskEditIAct;
import com.xh.module.taskrewardstu.modules.taskwards.TaskDetailAct;
import com.xh.module.taskrewardstu.modules.webview.DailyRecommendDetailAct;
import com.xh.module.taskrewardstu.modules.webview.DailyRecommendLinkDetailAct;
import com.xh.module.taskrewardstu.modules.webview.StudyPlanWebAct;
import com.xh.module.taskrewardstu.modules.webview.TreasureAct;
import com.xh.module.taskrewardstu.photo.ImagePreviewActivity;
import java.util.HashMap;
import java.util.Map;

public class ARouter$$Group$$taskRewardStu implements IRouteGroup {
    @Override
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/taskRewardStu/app/dailyRecommend", RouteMeta.build(RouteType.ACTIVITY, DailyRecommendDetailAct.class, "/taskrewardstu/app/dailyrecommend", "taskrewardstu", new HashMap<String, Integer>() {
            {
                put("pageTitle", 8);
                put("pageUrl", 8);
                put("needTitleBarAndProgress", 0);
            }
        }, -1, Integer.MIN_VALUE));
        map.put("/taskRewardStu/app/dailyRecommendLink", RouteMeta.build(RouteType.ACTIVITY, DailyRecommendLinkDetailAct.class, "/taskrewardstu/app/dailyrecommendlink", "taskrewardstu", new HashMap<String, Integer>() {
            {
                put("linkId", 8);
                put("pageTitle", 8);
                put("pageUrl", 8);
                put("needTitleBarAndProgress", 0);
            }
        }, -1, Integer.MIN_VALUE));
        map.put("/taskRewardStu/app/treasure", RouteMeta.build(RouteType.ACTIVITY, TreasureAct.class, "/taskrewardstu/app/treasure", "taskrewardstu", new HashMap<String, Integer>() {
            {
                put("pageTitle", 8);
                put("pageUrl", 8);
                put("needTitleBarAndProgress", 0);
            }
        }, -1, Integer.MIN_VALUE));
        map.put("/taskRewardStu/app/web/studyPlan", RouteMeta.build(RouteType.ACTIVITY, StudyPlanWebAct.class, "/taskrewardstu/app/web/studyplan", "taskrewardstu", new HashMap<String, Integer>() {
            {
                put("pageTitle", 8);
                put("pageUrl", 8);
                put("needTitleBarAndProgress", 0);
            }
        }, -1, Integer.MIN_VALUE));
        map.put("/taskRewardStu/image/imagePreview", RouteMeta.build(RouteType.ACTIVITY, ImagePreviewActivity.class, "/taskrewardstu/image/imagepreview", "taskrewardstu", new HashMap<String, Integer>() {
            {
                put("imageCurIndex", 3);
                put("imageList", 11);
            }
        }, -1, Integer.MIN_VALUE));
        map.put("/taskRewardStu/quality/edit/task", RouteMeta.build(RouteType.ACTIVITY, QualityTaskEditIAct.class, "/taskrewardstu/quality/edit/task", "taskrewardstu", new HashMap<String, Integer>() {
            {
                put("startDateTime", 4);
                put("qualityTaskBean", 9);
            }
        }, -1, Integer.MIN_VALUE));
        map.put("/taskRewardStu/task/detail", RouteMeta.build(RouteType.ACTIVITY, TaskDetailAct.class, "/taskrewardstu/task/detail", "taskrewardstu", new HashMap<String, Integer>() {
            {
                put("taskDetailResponse", 11);
            }
        }, -1, Integer.MIN_VALUE));
    }
}
