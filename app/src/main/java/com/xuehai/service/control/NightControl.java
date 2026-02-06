package com.xuehai.service.control;

import com.xuehai.service.date.DateUtil;
import java.util.TimeZone;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0010¢\u0006\u0002\b\tJ\u0006\u0010\n\u001a\u00020\u0003J\u0006\u0010\u000b\u001a\u00020\u0003¨\u0006\f"}, d2 = {"Lcom/xuehai/service/control/NightControl;", "Lcom/xuehai/service/control/TimeControl;", "beginTime", "", "endTime", "(JJ)V", "checkInControl", "", "timeMillis", "checkInControl$business_release", "getFormatBeginTime", "getFormatEndTime", "business_release"}, k = 1, mv = {1, 1, 15})
public final class NightControl extends TimeControl {
    public NightControl(long j, long j2) {
        super(j, j2);
    }

    @Override
    public boolean checkInControl$business_release(long timeMillis) {
        return timeMillis > getFormatBeginTime() || timeMillis + 86400000 < getFormatEndTime();
    }

    public final long getFormatBeginTime() {
        return DateUtil.transTodayMillis(getBeginTime(), TimeZone.getDefault(), 0);
    }

    public final long getFormatEndTime() {
        return DateUtil.transTodayMillis(getEndTime(), TimeZone.getDefault(), 1);
    }
}
