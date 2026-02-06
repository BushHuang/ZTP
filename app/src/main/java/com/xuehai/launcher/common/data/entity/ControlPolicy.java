package com.xuehai.launcher.common.data.entity;

import java.util.Locale;

public class ControlPolicy {
    private CurfewTimeRange curfew;
    private PeriodsTimeRange periods;

    public static class CurfewTimeRange {
        private long beginTime;
        private long endTime;

        public static CurfewTimeRange obtainDefault() {
            CurfewTimeRange curfewTimeRange = new CurfewTimeRange();
            curfewTimeRange.setBeginTime(1260L);
            curfewTimeRange.setEndTime(480L);
            return curfewTimeRange;
        }

        public long getBeginTime() {
            return this.beginTime;
        }

        public String getBeginTimeStr() {
            return ControlPolicy.getTimeStr(this.beginTime);
        }

        public long getEndTime() {
            return this.endTime;
        }

        public String getEndTimeStr() {
            return ControlPolicy.getTimeStr(this.endTime);
        }

        public void setBeginTime(long j) {
            this.beginTime = j;
        }

        public void setEndTime(long j) {
            this.endTime = j;
        }
    }

    public static class PeriodsTimeRange {
        private long beginTime;
        private long endTime;

        public static PeriodsTimeRange obtainDefault() {
            PeriodsTimeRange periodsTimeRange = new PeriodsTimeRange();
            periodsTimeRange.setBeginTime(360);
            periodsTimeRange.setEndTime(1439);
            return periodsTimeRange;
        }

        public long getBeginTime() {
            return this.beginTime;
        }

        public String getBeginTimeStr() {
            return ControlPolicy.getTimeStr(this.beginTime);
        }

        public long getEndTime() {
            return this.endTime;
        }

        public String getEndTimeStr() {
            return ControlPolicy.getTimeStr(this.endTime);
        }

        public void setBeginTime(int i) {
            this.beginTime = i;
        }

        public void setEndTime(int i) {
            this.endTime = i;
        }
    }

    private static String getTimeStr(long j) {
        return String.format(Locale.getDefault(), "%02d:%02d", Long.valueOf(j / 60), Long.valueOf(j % 60));
    }

    public CurfewTimeRange getCurfew() {
        return this.curfew;
    }

    public PeriodsTimeRange getPeriods() {
        return this.periods;
    }

    public void setCurfew(CurfewTimeRange curfewTimeRange) {
        this.curfew = curfewTimeRange;
    }

    public void setPeriods(PeriodsTimeRange periodsTimeRange) {
        this.periods = periodsTimeRange;
    }
}
