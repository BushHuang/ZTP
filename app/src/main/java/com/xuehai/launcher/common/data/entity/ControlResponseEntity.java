package com.xuehai.launcher.common.data.entity;

import java.util.List;

public class ControlResponseEntity {
    private int code;
    private PeriodBean period;
    private List<StuListBean> stuList;

    public static class PeriodBean {
        private long beginTime;
        private int classId;
        private long endTime;
        private int id;
        private String packageName;
        private int schoolId;
        private int status;
        private int version;

        public long getBeginTime() {
            return this.beginTime;
        }

        public int getClassId() {
            return this.classId;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public int getId() {
            return this.id;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public int getSchoolId() {
            return this.schoolId;
        }

        public int getStatus() {
            return this.status;
        }

        public int getVersion() {
            return this.version;
        }

        public void setBeginTime(long j) {
            this.beginTime = j;
        }

        public void setClassId(int i) {
            this.classId = i;
        }

        public void setEndTime(long j) {
            this.endTime = j;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setSchoolId(int i) {
            this.schoolId = i;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setVersion(int i) {
            this.version = i;
        }
    }

    public static class StuListBean {
        private int id;
        private String name;

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setName(String str) {
            this.name = str;
        }
    }

    public int getCode() {
        return this.code;
    }

    public PeriodBean getPeriod() {
        return this.period;
    }

    public List<StuListBean> getStuList() {
        return this.stuList;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setPeriod(PeriodBean periodBean) {
        this.period = periodBean;
    }

    public void setStuList(List<StuListBean> list) {
        this.stuList = list;
    }
}
