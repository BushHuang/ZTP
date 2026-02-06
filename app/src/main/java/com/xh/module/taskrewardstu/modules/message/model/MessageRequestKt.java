package com.xh.module.taskrewardstu.modules.message.model;

import com.xh.module.taskrewardstu.http.response.MessageDto;
import com.xh.response.libcommon.manager.LibUserManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"getListMaxCreateTime", "", "", "Lcom/xh/module/taskrewardstu/http/response/MessageDto;", "sorted", "", "module_task_reward_stu_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class MessageRequestKt {
    public static final long getListMaxCreateTime(List<MessageDto> list, boolean z) {
        ArrayList arrayList;
        if (list == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((MessageDto) obj).getUserId(), LibUserManager.INSTANCE.get().getUserId())) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (((MessageDto) obj2).getState() == 1) {
                    arrayList3.add(obj2);
                }
            }
            arrayList = arrayList3;
        }
        if (arrayList == null || !(true ^ arrayList.isEmpty())) {
            return -1L;
        }
        return z ? ((MessageDto) CollectionsKt.first((List) arrayList)).getCreateTime() : ((MessageDto) CollectionsKt.last((List) arrayList)).getCreateTime();
    }

    public static long getListMaxCreateTime$default(List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return getListMaxCreateTime(list, z);
    }
}
