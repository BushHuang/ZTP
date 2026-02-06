package com.xuehai.service.control;

import com.xuehai.service.date.DateUtil;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public class ForbidTime {
    private static final long TIP_OFFSET = 300000;
    private NightForbid curfew;
    private List<LongTime> periods;

    public static class LongTime {
        private long beginTime;
        private long classId;
        private long endTime;
        private String packageName;
        private long schoolId;
        private long status;

        private static LongTime createLongTime(String str, long j, long j2) {
            LongTime longTime = new LongTime();
            longTime.setBeginTimeTo8TimeZone(j);
            longTime.setEndTimeTo8TimeZone(j2);
            longTime.setPackageName(str);
            return longTime;
        }

        public static List<LongTime> getDefaultLongTime() {
            ArrayList arrayList = new ArrayList();
            loadIntoLongTime(arrayList, "com.xh.aartunc");
            return arrayList;
        }

        private static void loadIntoLongTime(List<LongTime> list, String str) {
            long dayStart = DateUtil.getDayStart(System.currentTimeMillis());
            list.add(createLongTime(str, 28200000 + dayStart, 42600000 + dayStart));
            list.add(createLongTime(str, 47400000 + dayStart, dayStart + 64200000));
        }

        public long getBeginTime() {
            return DateUtil.transTodayMillis(DateUtil.transTimeZoneFrom8(this.beginTime));
        }

        public long getClassId() {
            return this.classId;
        }

        public long getEndTime() {
            return DateUtil.transTodayMillis(DateUtil.transTimeZoneFrom8(this.endTime));
        }

        public int getForwardMinute(long j) {
            long beginTime = getBeginTime();
            if (beginTime <= j || 300000 + j <= beginTime) {
                return -1;
            }
            return (int) Math.ceil(((beginTime - j) * 1.0f) / 60000.0f);
        }

        public String getPackageName() {
            return this.packageName;
        }

        public long getSchoolId() {
            return this.schoolId;
        }

        public long getStatus() {
            return this.status;
        }

        public void setBeginTime(long j) {
            this.beginTime = j;
        }

        public void setBeginTimeTo8TimeZone(long j) {
            this.beginTime = DateUtil.transTimeZoneTo8(j);
        }

        public void setClassId(long j) {
            this.classId = j;
        }

        public void setEndTime(long j) {
            this.endTime = j;
        }

        public void setEndTimeTo8TimeZone(long j) {
            this.endTime = DateUtil.transTimeZoneTo8(j);
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setSchoolId(long j) {
            this.schoolId = j;
        }

        public void setStatus(long j) {
            this.status = j;
        }

        public String toString() {
            return "LongTime{beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", classId=" + this.classId + ", packageName='" + this.packageName + "', schoolId=" + this.schoolId + ", status=" + this.status + '}';
        }
    }

    public static class NightForbid {
        private long beginTime = 0;
        private long endTime = 0;

        public static NightForbid getDefaultNightForbid() {
            NightForbid nightForbid = new NightForbid();
            nightForbid.setBeginTimeTo8TimeZone(DateUtil.getDayStart(System.currentTimeMillis()) + 81000000);
            nightForbid.setEndTimeTo8TimeZone(DateUtil.getDayStart(System.currentTimeMillis()) + 21600000);
            return nightForbid;
        }

        public long getBeginTime() {
            return this.beginTime;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public long getFormatBeginTime() {
            return DateUtil.transTodayMillis(DateUtil.transTimeZoneFrom8(this.beginTime));
        }

        public long getFormatEndTime() {
            return DateUtil.transTodayMillis(DateUtil.transTimeZoneFrom8(this.endTime)) + 86400000;
        }

        public int getForwardMinute(long j) {
            if (isInCurfew(j)) {
                return -1;
            }
            long formatBeginTime = getFormatBeginTime();
            if (formatBeginTime <= j || 300000 + j <= formatBeginTime) {
                return -1;
            }
            return (int) Math.ceil(((formatBeginTime - j) * 1.0f) / 60000.0f);
        }

        public boolean isInCurfew(long j) {
            return j > getFormatBeginTime() || j + 86400000 < getFormatEndTime();
        }

        public void setBeginTime(long j) {
            this.beginTime = j;
        }

        public void setBeginTimeTo8TimeZone(long j) {
            this.beginTime = DateUtil.transTimeZoneTo8(j);
        }

        public void setEndTime(long j) {
            this.endTime = j;
        }

        public void setEndTimeTo8TimeZone(long j) {
            this.endTime = DateUtil.transTimeZoneTo8(j);
        }

        public String toString() {
            return "NightForbid{beginTime=" + this.beginTime + ", endTime=" + this.endTime + '}';
        }
    }

    public NightForbid getCurfew() {
        return this.curfew;
    }

    public List<LongTime> getPeriods() {
        return this.periods;
    }

    public void setCurfew(NightForbid nightForbid) {
        this.curfew = nightForbid;
    }

    public void setPeriods(List<LongTime> list) {
        this.periods = list;
    }

    public String toString() {
        return "ForbidTime{curfew=" + this.curfew + ", periods=" + this.periods + '}';
    }
}
