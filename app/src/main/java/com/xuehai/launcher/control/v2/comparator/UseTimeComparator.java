package com.xuehai.launcher.control.v2.comparator;

import com.xuehai.launcher.common.data.entity.IData;
import java.util.Comparator;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/control/v2/comparator/UseTimeComparator;", "Ljava/util/Comparator;", "Lcom/xuehai/launcher/common/data/entity/IData;", "Lkotlin/Comparator;", "()V", "compare", "", "o1", "o2", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UseTimeComparator implements Comparator<IData> {
    @Override
    public int compare(IData o1, IData o2) {
        if (o1 == null || o2 == null) {
            return 0;
        }
        int userTime = o1.getUserTime();
        int userTime2 = o2.getUserTime();
        if (userTime > userTime2) {
            return -1;
        }
        return userTime < userTime2 ? 1 : 0;
    }
}
