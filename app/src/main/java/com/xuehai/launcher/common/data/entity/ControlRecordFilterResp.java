package com.xuehai.launcher.common.data.entity;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/ControlRecordFilterResp;", "Ljava/io/Serializable;", "()V", "apps", "", "Lcom/xuehai/launcher/common/data/entity/FilterAppListResp;", "getApps", "()Ljava/util/List;", "setApps", "(Ljava/util/List;)V", "classes", "Lcom/xuehai/launcher/common/data/entity/FilterClassListResp;", "getClasses", "setClasses", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlRecordFilterResp implements Serializable {
    private static final long serialVersionUID = -18;
    private List<FilterAppListResp> apps;
    private List<FilterClassListResp> classes;

    public final List<FilterAppListResp> getApps() {
        return this.apps;
    }

    public final List<FilterClassListResp> getClasses() {
        return this.classes;
    }

    public final void setApps(List<FilterAppListResp> list) {
        this.apps = list;
    }

    public final void setClasses(List<FilterClassListResp> list) {
        this.classes = list;
    }
}
