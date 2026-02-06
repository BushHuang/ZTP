package com.xuehai.launcher.common.data.entity;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/AutoLogReportEntity;", "Ljava/io/Serializable;", "()V", "tasks", "", "Lcom/xuehai/launcher/common/data/entity/AutoLogTaskData;", "getTasks", "()Ljava/util/List;", "setTasks", "(Ljava/util/List;)V", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AutoLogReportEntity implements Serializable {
    private static final long serialVersionUID = -91;
    private List<? extends AutoLogTaskData> tasks;

    public final List<AutoLogTaskData> getTasks() {
        return this.tasks;
    }

    public final void setTasks(List<? extends AutoLogTaskData> list) {
        this.tasks = list;
    }
}
