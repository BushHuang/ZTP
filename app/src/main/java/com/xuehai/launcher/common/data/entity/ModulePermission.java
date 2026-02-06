package com.xuehai.launcher.common.data.entity;

public class ModulePermission {
    private Long id;
    private String moduleKey;
    private String moduleName;
    private String packageName;

    public ModulePermission() {
    }

    public ModulePermission(Long l, String str, String str2, String str3) {
        this.id = l;
        this.moduleKey = str;
        this.moduleName = str2;
        this.packageName = str3;
    }

    public Long getId() {
        return this.id;
    }

    public String getModuleKey() {
        return this.moduleKey;
    }

    public String getModuleName() {
        return this.moduleName;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setModuleKey(String str) {
        this.moduleKey = str;
    }

    public void setModuleName(String str) {
        this.moduleName = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String toString() {
        return "AppModulePermission{id=" + this.id + ", moduleKey='" + this.moduleKey + "', moduleName='" + this.moduleName + "', packageName='" + this.packageName + "'}";
    }
}
