package com.xh.module.taskrewardstu.http.response;

import com.xh.module.taskrewardstu.modules.taskwards.bean.PlanDividingLineBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/http/response/DailyTaskResponse;", "", "dailyTaskDtoList", "", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "(Ljava/util/List;)V", "getDailyTaskDtoList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "getList", "Lcom/xh/module/taskrewardstu/http/response/QuickMultipleEntity;", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyTaskResponse {
    private final List<DailyTaskDto> dailyTaskDtoList;

    public DailyTaskResponse(List<DailyTaskDto> list) {
        this.dailyTaskDtoList = list;
    }

    public static DailyTaskResponse copy$default(DailyTaskResponse dailyTaskResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dailyTaskResponse.dailyTaskDtoList;
        }
        return dailyTaskResponse.copy(list);
    }

    public final List<DailyTaskDto> component1() {
        return this.dailyTaskDtoList;
    }

    public final DailyTaskResponse copy(List<DailyTaskDto> dailyTaskDtoList) {
        return new DailyTaskResponse(dailyTaskDtoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DailyTaskResponse) && Intrinsics.areEqual(this.dailyTaskDtoList, ((DailyTaskResponse) other).dailyTaskDtoList);
    }

    public final List<DailyTaskDto> getDailyTaskDtoList() {
        return this.dailyTaskDtoList;
    }

    public final List<QuickMultipleEntity> getList() {
        int iNextIndex;
        ArrayList arrayList = new ArrayList();
        List<DailyTaskDto> list = this.dailyTaskDtoList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((DailyTaskDto) it.next());
            }
        }
        if (!arrayList.isEmpty()) {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                QuickMultipleEntity quickMultipleEntity = (QuickMultipleEntity) listIterator.previous();
                if (quickMultipleEntity instanceof DailyTaskDto) {
                    DailyTaskDto dailyTaskDto = (DailyTaskDto) quickMultipleEntity;
                    boolean z = dailyTaskDto.isPlanTask() && !dailyTaskDto.isPlanDownTask();
                    if (z) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
            }
            if (iNextIndex != -1) {
                int i = iNextIndex + 1;
                QuickMultipleEntity quickMultipleEntity2 = (QuickMultipleEntity) CollectionsKt.getOrNull(arrayList, i);
                if (quickMultipleEntity2 != null && (quickMultipleEntity2 instanceof DailyTaskDto) && !((DailyTaskDto) quickMultipleEntity2).isPlanTask()) {
                    arrayList.add(i, PlanDividingLineBean.INSTANCE);
                }
            }
        }
        return arrayList;
    }

    public int hashCode() {
        List<DailyTaskDto> list = this.dailyTaskDtoList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "DailyTaskResponse(dailyTaskDtoList=" + this.dailyTaskDtoList + ')';
    }
}
