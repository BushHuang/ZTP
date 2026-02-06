package com.xh.module.taskrewardstu.modules.quality.net;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskInfoRes;", "", "data", "", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskTip;", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskInfoRes {
    private final List<QualityTaskTip> data;

    public QualityTaskInfoRes() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public QualityTaskInfoRes(List<QualityTaskTip> list) {
        this.data = list;
    }

    public QualityTaskInfoRes(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    public static QualityTaskInfoRes copy$default(QualityTaskInfoRes qualityTaskInfoRes, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = qualityTaskInfoRes.data;
        }
        return qualityTaskInfoRes.copy(list);
    }

    public final List<QualityTaskTip> component1() {
        return this.data;
    }

    public final QualityTaskInfoRes copy(List<QualityTaskTip> data) {
        return new QualityTaskInfoRes(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QualityTaskInfoRes) && Intrinsics.areEqual(this.data, ((QualityTaskInfoRes) other).data);
    }

    public final List<QualityTaskTip> getData() {
        return this.data;
    }

    public int hashCode() {
        List<QualityTaskTip> list = this.data;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "QualityTaskInfoRes(data=" + this.data + ')';
    }
}
