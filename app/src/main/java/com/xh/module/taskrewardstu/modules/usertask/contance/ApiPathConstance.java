package com.xh.module.taskrewardstu.modules.usertask.contance;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/contance/ApiPathConstance;", "", "()V", "API_ALL_USER_TASK", "", "API_BATCH_DELETE_TASK", "API_BATCH_EDIT_TASK", "API_COPY_TASK", "API_COPY_TASK_V2", "API_CREATE_MY_TASK", "API_REPEAT_CHECK_TASK", "API_STANDARD_LIB_TASK", "API_USER_GRADE", "API_USER_STAR", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApiPathConstance {
    public static final String API_ALL_USER_TASK = "/api/v1/library/task/users/%d/studentId/%d/list/all";
    public static final String API_BATCH_DELETE_TASK = "/api/v1/daily/tasks/%s/delete/batch";
    public static final String API_BATCH_EDIT_TASK = "/api/v2/daily/tasks/%s/edit/batch";
    public static final String API_COPY_TASK = "/api/v1/daily/task/users/%d/create/batch";
    public static final String API_COPY_TASK_V2 = "/api/v2/daily/task/users/%d/create/batch";
    public static final String API_CREATE_MY_TASK = "/api/v1/library/task/users/%d/studentId/%d/create";
    public static final String API_REPEAT_CHECK_TASK = "/api/v1/daily/task/users/%s/repeat/check";
    public static final String API_STANDARD_LIB_TASK = "/api/v1/library/task/users/%d/sample/list";
    public static final String API_USER_GRADE = "/api/v1/configure/users/%d/student/%d/info";
    public static final String API_USER_STAR = "/api/v1/students/%d/stars";
    public static final ApiPathConstance INSTANCE = new ApiPathConstance();

    private ApiPathConstance() {
    }
}
