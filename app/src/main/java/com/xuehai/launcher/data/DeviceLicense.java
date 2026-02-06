package com.xuehai.launcher.data;

public class DeviceLicense {
    private long id;
    private String key;
    private int status;
    private int type;

    public interface LicenseStatus {
        public static final int ACTIVED = 1;
        public static final int BIND = 0;
        public static final int UNBIND = 3;
    }

    public interface LicenseType {
        public static final int COMMON = 0;
    }

    public long getId() {
        return this.id;
    }

    public String getKey() {
        return this.key;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setType(int i) {
        this.type = i;
    }
}
