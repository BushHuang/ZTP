package com.xuehai.launcher.assist.antlr.bean;

public class SystemConfig {
    private int androidSDK;
    private String bootloader;
    private String display;
    private String fingerprint;
    private String machineCode;
    private String manufacturer;
    private String model;
    private float screenDensity;
    private String screenPixels;
    private long sdcardFreeSpace;
    private long sdcardTotalSpace;
    private String systemVersion;
    private long vmMaxMemory;
    private String wlanMacAddress;

    public int getAndroidSDK() {
        return this.androidSDK;
    }

    public String getBootloader() {
        return this.bootloader;
    }

    public String getDisplay() {
        return this.display;
    }

    public String getFingerprint() {
        return this.fingerprint;
    }

    public String getMachineCode() {
        return this.machineCode;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public float getScreenDensity() {
        return this.screenDensity;
    }

    public String getScreenPixels() {
        return this.screenPixels;
    }

    public long getSdcardFreeSpace() {
        return this.sdcardFreeSpace;
    }

    public long getSdcardTotalSpace() {
        return this.sdcardTotalSpace;
    }

    public String getSystemVersion() {
        return this.systemVersion;
    }

    public long getVmMaxMemory() {
        return this.vmMaxMemory;
    }

    public String getWlanMacAddress() {
        return this.wlanMacAddress;
    }

    public void setAndroidSDK(int i) {
        this.androidSDK = i;
    }

    public void setBootloader(String str) {
        this.bootloader = str;
    }

    public void setDisplay(String str) {
        this.display = str;
    }

    public void setFingerprint(String str) {
        this.fingerprint = str;
    }

    public void setMachineCode(String str) {
        this.machineCode = str;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setScreenDensity(float f) {
        this.screenDensity = f;
    }

    public void setScreenPixels(String str) {
        this.screenPixels = str;
    }

    public void setSdcardFreeSpace(long j) {
        this.sdcardFreeSpace = j;
    }

    public void setSdcardTotalSpace(long j) {
        this.sdcardTotalSpace = j;
    }

    public void setSystemVersion(String str) {
        this.systemVersion = str;
    }

    public void setVmMaxMemory(long j) {
        this.vmMaxMemory = j;
    }

    public void setWlanMacAddress(String str) {
        this.wlanMacAddress = str;
    }
}
