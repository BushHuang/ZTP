package com.xh.module.taskrewardstu.modules.taskwards;

import android.util.Log;
import com.alibaba.android.arouter.facade.model.TypeWrapper;
import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;
import com.xh.module.taskrewardstu.modules.taskwards.bean.TaskDetailResponse;

public class TaskDetailAct$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    @Override
    public void inject(Object obj) {
        SerializationService serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        this.serializationService = serializationService;
        TaskDetailAct taskDetailAct = (TaskDetailAct) obj;
        if (serializationService != null) {
            taskDetailAct.mTaskDetailResponse = (TaskDetailResponse) serializationService.parseObject(taskDetailAct.getIntent().getStringExtra("taskDetailResponse"), new TypeWrapper<TaskDetailResponse>() {
            }.getType());
        } else {
            Log.e("ARouter::", "You want automatic inject the field 'mTaskDetailResponse' in class 'TaskDetailAct' , then you should implement 'SerializationService' to support object auto inject!");
        }
    }
}
