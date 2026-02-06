package com.xh.module.taskrewardstu.modules;

import android.view.View;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;
import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J-\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH&J(\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH&J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u000fH&J\u0018\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u000fH&J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH&¨\u0006\u001e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/IAdapterClick;", "T", "", "click", "", "action", "", "data", "position", "", "view", "Landroid/view/View;", "(Ljava/lang/String;Ljava/lang/Object;ILandroid/view/View;)V", "deleteTask", "item", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "editQualityTask", "goReadPlanDetail", "goTaskDetail", "locationDetail", "diffX", "", "diffY", "copy", "openAiClassroom", "openQualityApp", "typeEnum", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "openQualityTranscripts", "sharePlan", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IAdapterClick<T> {
    void click(String action, T data, int position, View view);

    void deleteTask(DailyTaskDto item, int position);

    void editQualityTask(DailyTaskDto item);

    void goReadPlanDetail(DailyTaskDto item);

    void goTaskDetail(DailyTaskDto item);

    void locationDetail(float diffX, float diffY, View copy, DailyTaskDto item);

    void openAiClassroom(DailyTaskDto data);

    void openQualityApp(QualityTaskTypeEnum typeEnum, DailyTaskDto data);

    void openQualityTranscripts(QualityTaskTypeEnum typeEnum, DailyTaskDto data);

    void sharePlan(DailyTaskDto data);
}
