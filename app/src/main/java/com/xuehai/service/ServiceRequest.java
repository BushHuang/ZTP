package com.xuehai.service;

public class ServiceRequest {
    public final int[] classIds;
    public final String serviceType;

    public static class Builder {
        private int[] classIds;
        private String serviceType;

        public ServiceRequest build() {
            if (this.classIds == null) {
                this.classIds = new int[]{0};
            }
            return new ServiceRequest(this);
        }

        public Builder classIds(int[] iArr) {
            this.classIds = iArr;
            return this;
        }

        public Builder serviceType(String str) {
            this.serviceType = str;
            return this;
        }
    }

    private ServiceRequest(Builder builder) {
        this.classIds = builder.classIds;
        this.serviceType = builder.serviceType;
    }
}
