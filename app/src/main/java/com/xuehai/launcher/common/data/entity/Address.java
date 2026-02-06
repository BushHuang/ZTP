package com.xuehai.launcher.common.data.entity;

public class Address {
    private String sCityCode;
    private String sCityName;
    private String sCountyCode;
    private String sCountyName;
    private String sDetailedAddress;
    private String sProvinceCode;
    private String sProvinceName;

    public String getsCityCode() {
        return this.sCityCode;
    }

    public String getsCityName() {
        return this.sCityName;
    }

    public String getsCountyCode() {
        return this.sCountyCode;
    }

    public String getsCountyName() {
        return this.sCountyName;
    }

    public String getsDetailedAddress() {
        return this.sDetailedAddress;
    }

    public String getsProvinceCode() {
        return this.sProvinceCode;
    }

    public String getsProvinceName() {
        return this.sProvinceName;
    }

    public void setsCityCode(String str) {
        this.sCityCode = str;
    }

    public void setsCityName(String str) {
        this.sCityName = str;
    }

    public void setsCountyCode(String str) {
        this.sCountyCode = str;
    }

    public void setsCountyName(String str) {
        this.sCountyName = str;
    }

    public void setsDetailedAddress(String str) {
        this.sDetailedAddress = str;
    }

    public void setsProvinceCode(String str) {
        this.sProvinceCode = str;
    }

    public void setsProvinceName(String str) {
        this.sProvinceName = str;
    }
}
