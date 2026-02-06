package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.service.date.DateUtil;
import java.util.ArrayList;
import java.util.List;

public class LongTimeAndNightForbid {
    private static final long TIP_OFFSET = 300000;
    private NightForbid curfew;
    private long lastSyncTime;
    private ModeDuration modeDuration;
    private long now;
    private List<LongTime> periods;
    private Long statusRefreshTime;
    private UserDuration userDuration;
    private long localNow = System.currentTimeMillis();
    private int controlType = 1;

    public static class AppDurations {
        public int committedDuration;
        public long forceDisableUntil;
        public int maxDuration = 86400;
        public String packageName;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            AppDurations appDurations = (AppDurations) obj;
            if (this.committedDuration != appDurations.committedDuration || this.forceDisableUntil != appDurations.forceDisableUntil || this.maxDuration != appDurations.maxDuration) {
                return false;
            }
            String str = this.packageName;
            String str2 = appDurations.packageName;
            return str != null ? str.equals(str2) : str2 == null;
        }

        public int getCommittedDuration() {
            return this.committedDuration;
        }

        public long getForceDisableUntil() {
            return this.forceDisableUntil;
        }

        public int getMaxDuration() {
            return this.maxDuration;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public int hashCode() {
            int i = this.committedDuration * 31;
            long j = this.forceDisableUntil;
            int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.maxDuration) * 31;
            String str = this.packageName;
            return i2 + (str != null ? str.hashCode() : 0);
        }

        public int remainingTime() {
            return this.maxDuration - this.committedDuration;
        }

        public void setCommittedDuration(int i) {
            this.committedDuration = i;
        }

        public void setForceDisableUntil(long j) {
            this.forceDisableUntil = j;
        }

        public void setMaxDuration(int i) {
            this.maxDuration = i;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public String toString() {
            return "AppDurations{committedDuration=" + this.committedDuration + ", forceDisableUntil=" + this.forceDisableUntil + ", maxDuration=" + this.maxDuration + ", packageName='" + this.packageName + "'}";
        }
    }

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
            long jFloorToDayStart = DayUtils.floorToDayStart(System.currentTimeMillis());
            list.add(createLongTime(str, 28200000 + jFloorToDayStart, 42600000 + jFloorToDayStart));
            list.add(createLongTime(str, 47400000 + jFloorToDayStart, jFloorToDayStart + 64200000));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LongTime longTime = (LongTime) obj;
            if (this.beginTime != longTime.beginTime || this.endTime != longTime.endTime || this.classId != longTime.classId || this.schoolId != longTime.schoolId || this.status != longTime.status) {
                return false;
            }
            String str = this.packageName;
            String str2 = longTime.packageName;
            return str != null ? str.equals(str2) : str2 == null;
        }

        public long getBeginTime() {
            return DateUtil.transTodayMillis(DateUtil.transTimeZoneTo8(this.beginTime));
        }

        public long getClassId() {
            return this.classId;
        }

        public long getEndTime() {
            return DateUtil.transTodayMillis(DateUtil.transTimeZoneTo8(this.endTime));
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

        public long getRawBeginTime() {
            return this.beginTime;
        }

        public long getRawEndTime() {
            return this.endTime;
        }

        public long getSchoolId() {
            return this.schoolId;
        }

        public long getStatus() {
            return this.status;
        }

        public int hashCode() {
            long j = this.beginTime;
            long j2 = this.endTime;
            int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.classId;
            int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            String str = this.packageName;
            int iHashCode = str != null ? str.hashCode() : 0;
            long j4 = this.schoolId;
            int i3 = (((i2 + iHashCode) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.status;
            return i3 + ((int) (j5 ^ (j5 >>> 32)));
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

    public static class ModeDuration {
        private List<AppDurations> apps;
        private int committedDuration;
        private long modeId;
        private String modeName;
        private ModeRule rule;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ModeDuration modeDuration = (ModeDuration) obj;
            if (this.modeId != modeDuration.modeId || this.committedDuration != modeDuration.committedDuration) {
                return false;
            }
            String str = this.modeName;
            if (str == null ? modeDuration.modeName != null : !str.equals(modeDuration.modeName)) {
                return false;
            }
            List<AppDurations> list = this.apps;
            if (list == null ? modeDuration.apps != null : !list.equals(modeDuration.apps)) {
                return false;
            }
            ModeRule modeRule = this.rule;
            ModeRule modeRule2 = modeDuration.rule;
            return modeRule != null ? modeRule.equals(modeRule2) : modeRule2 == null;
        }

        public List<AppDurations> getApps() {
            return this.apps;
        }

        public int getCommittedDuration() {
            return this.committedDuration;
        }

        public long getModeId() {
            return this.modeId;
        }

        public String getModeName() {
            return this.modeName;
        }

        public ModeRule getRule() {
            return this.rule;
        }

        public int hashCode() {
            long j = this.modeId;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            String str = this.modeName;
            int iHashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.committedDuration) * 31;
            List<AppDurations> list = this.apps;
            int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
            ModeRule modeRule = this.rule;
            return iHashCode2 + (modeRule != null ? modeRule.hashCode() : 0);
        }

        public void setApps(List<AppDurations> list) {
            this.apps = list;
        }

        public void setCommittedDuration(int i) {
            this.committedDuration = i;
        }

        public void setModeId(int i) {
            this.modeId = i;
        }

        public void setModeName(String str) {
            this.modeName = str;
        }

        public void setRule(ModeRule modeRule) {
            this.rule = modeRule;
        }

        public String toString() {
            return "ModeDuration{modeId=" + this.modeId + ", modeName='" + this.modeName + "', committedDuration=" + this.committedDuration + ", apps=" + this.apps + ", rule=" + this.rule + '}';
        }
    }

    public static class ModeRule {
        private int duration = 86400;
        private Long evaluateUntil = -1L;
        private long expireDate;
        private int ruleType;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ModeRule modeRule = (ModeRule) obj;
            if (this.duration != modeRule.duration || this.expireDate != modeRule.expireDate || this.ruleType != modeRule.ruleType) {
                return false;
            }
            Long l = this.evaluateUntil;
            Long l2 = modeRule.evaluateUntil;
            return l != null ? l.equals(l2) : l2 == null;
        }

        public int getDuration() {
            return this.duration;
        }

        public Long getEvaluateUntil() {
            return this.evaluateUntil;
        }

        public long getExpireDate() {
            return this.expireDate;
        }

        public int getRuleType() {
            return this.ruleType;
        }

        public int hashCode() {
            int i = this.duration * 31;
            long j = this.expireDate;
            int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.ruleType) * 31;
            Long l = this.evaluateUntil;
            return i2 + (l != null ? l.hashCode() : 0);
        }

        public boolean isTrusteeship() {
            return this.ruleType == 1;
        }

        public void setDuration(int i) {
            this.duration = i;
        }

        public void setEvaluateUntil(Long l) {
            this.evaluateUntil = l;
        }

        public void setExpireDate(long j) {
            this.expireDate = j;
        }

        public void setRuleType(int i) {
            this.ruleType = i;
        }

        public String toString() {
            return "ModeRule{duration=" + this.duration + ", expireDate=" + this.expireDate + ", ruleType=" + this.ruleType + ", evaluateUntil=" + this.evaluateUntil + '}';
        }
    }

    public static class NightForbid {
        private long beginTime = 0;
        private long endTime = 0;

        public static NightForbid getDefaultNightForbid() {
            NightForbid nightForbid = new NightForbid();
            nightForbid.setBeginTimeTo8TimeZone(DayUtils.floorToDayStart(System.currentTimeMillis()) + 81000000);
            nightForbid.setEndTimeTo8TimeZone(DayUtils.floorToDayStart(System.currentTimeMillis()) + 21600000);
            return nightForbid;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            NightForbid nightForbid = (NightForbid) obj;
            return this.beginTime == nightForbid.beginTime && this.endTime == nightForbid.endTime;
        }

        public long getBeginTime() {
            return this.beginTime;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public long getFormatBeginTime() {
            return DateUtil.transTodayMillis(this.beginTime, DateUtil.GMT8, 0);
        }

        public long getFormatEndTime() {
            return DateUtil.transTodayMillis(this.endTime, DateUtil.GMT8, 1);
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

        public int hashCode() {
            long j = this.beginTime;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            long j2 = this.endTime;
            return i + ((int) (j2 ^ (j2 >>> 32)));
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

    public static class UserDuration {
        public int countDownSeconds;
        public long duration;
        public long forceDisableStart;
        public long forceDisableUntil;
        public int beginTime = 360;
        public int endTime = 1320;
        public long maxDuration = 86400;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            UserDuration userDuration = (UserDuration) obj;
            return this.beginTime == userDuration.beginTime && this.endTime == userDuration.endTime && this.maxDuration == userDuration.maxDuration && this.duration == userDuration.duration && this.forceDisableStart == userDuration.forceDisableStart && this.forceDisableUntil == userDuration.forceDisableUntil && this.countDownSeconds == userDuration.countDownSeconds;
        }

        public int getBeginTime() {
            return this.beginTime;
        }

        public int getCountDownSeconds() {
            return this.countDownSeconds;
        }

        public long getDuration() {
            return this.duration;
        }

        public int getEndTime() {
            return this.endTime;
        }

        public long getForceDisableStart() {
            return this.forceDisableStart;
        }

        public long getForceDisableUntil() {
            return this.forceDisableUntil;
        }

        public long getMaxDuration() {
            return this.maxDuration;
        }

        public int hashCode() {
            int i = ((this.beginTime * 31) + this.endTime) * 31;
            long j = this.maxDuration;
            int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.duration;
            int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.forceDisableStart;
            int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.forceDisableUntil;
            return ((i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.countDownSeconds;
        }

        public void setBeginTime(int i) {
            this.beginTime = i;
        }

        public void setCountDownSeconds(int i) {
            this.countDownSeconds = i;
        }

        public void setDuration(long j) {
            this.duration = j;
        }

        public void setEndTime(int i) {
            this.endTime = i;
        }

        public void setForceDisableStart(long j) {
            this.forceDisableStart = j;
        }

        public void setForceDisableUntil(long j) {
            this.forceDisableUntil = j;
        }

        public void setMaxDuration(long j) {
            this.maxDuration = j;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LongTimeAndNightForbid longTimeAndNightForbid = (LongTimeAndNightForbid) obj;
        if (this.lastSyncTime != longTimeAndNightForbid.lastSyncTime || this.now != longTimeAndNightForbid.now || this.controlType != longTimeAndNightForbid.controlType) {
            return false;
        }
        ModeDuration modeDuration = this.modeDuration;
        if (modeDuration == null ? longTimeAndNightForbid.modeDuration != null : !modeDuration.equals(longTimeAndNightForbid.modeDuration)) {
            return false;
        }
        UserDuration userDuration = this.userDuration;
        if (userDuration == null ? longTimeAndNightForbid.userDuration != null : !userDuration.equals(longTimeAndNightForbid.userDuration)) {
            return false;
        }
        NightForbid nightForbid = this.curfew;
        if (nightForbid == null ? longTimeAndNightForbid.curfew != null : !nightForbid.equals(longTimeAndNightForbid.curfew)) {
            return false;
        }
        List<LongTime> list = this.periods;
        List<LongTime> list2 = longTimeAndNightForbid.periods;
        return list != null ? list.equals(list2) : list2 == null;
    }

    public int getControlType() {
        return this.controlType;
    }

    public NightForbid getCurfew() {
        return this.curfew;
    }

    public long getLastSyncTime() {
        return this.lastSyncTime;
    }

    public long getLocalNow() {
        return this.localNow;
    }

    public ModeDuration getModeDuration() {
        return this.modeDuration;
    }

    public long getNow() {
        return this.now;
    }

    public List<LongTime> getPeriods() {
        return this.periods;
    }

    public Long getStatusRefreshTime() {
        return this.statusRefreshTime;
    }

    public UserDuration getUserDuration() {
        return this.userDuration;
    }

    public int hashCode() {
        long j = this.lastSyncTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        ModeDuration modeDuration = this.modeDuration;
        int iHashCode = (i + (modeDuration != null ? modeDuration.hashCode() : 0)) * 31;
        UserDuration userDuration = this.userDuration;
        int iHashCode2 = (iHashCode + (userDuration != null ? userDuration.hashCode() : 0)) * 31;
        NightForbid nightForbid = this.curfew;
        int iHashCode3 = (iHashCode2 + (nightForbid != null ? nightForbid.hashCode() : 0)) * 31;
        List<LongTime> list = this.periods;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        long j2 = this.now;
        return ((iHashCode4 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.controlType;
    }

    public void setControlType(int i) {
        this.controlType = i;
    }

    public void setCurfew(NightForbid nightForbid) {
        this.curfew = nightForbid;
    }

    public void setLastSyncTime(long j) {
        this.lastSyncTime = j;
    }

    public void setLocalNow(long j) {
        this.localNow = j;
    }

    public void setModeDuration(ModeDuration modeDuration) {
        this.modeDuration = modeDuration;
    }

    public void setNow(long j) {
        this.now = j;
    }

    public void setPeriods(List<LongTime> list) {
        this.periods = list;
    }

    public void setStatusRefreshTime(Long l) {
        this.statusRefreshTime = l;
    }

    public void setUserDuration(UserDuration userDuration) {
        this.userDuration = userDuration;
    }

    public String toString() {
        return "LongTimeAndNightForbid{lastSyncTime=" + this.lastSyncTime + ", modeDuration=" + this.modeDuration + ", userDuration=" + this.userDuration + ", curfew=" + this.curfew + ", periods=" + this.periods + ", controlType=" + this.controlType + '}';
    }
}
