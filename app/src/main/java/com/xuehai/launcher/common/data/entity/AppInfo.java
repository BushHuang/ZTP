package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.db.room.entities.AppDetail;
import com.zaze.utils.ZStringUtil;
import java.io.Serializable;
import java.util.List;

public class AppInfo implements Serializable {
    private static final long serialVersionUID = 9215761149485716246L;
    private String appId;
    private String appName;
    private List<AppThemeDTO> appThemes;
    private String backgroundColor;
    private String beautifyIcon;
    private String campusIcon;
    private int displaySize;
    private String downloadUrl;
    private String fontColor;
    private Long id;
    private int ignoreCondition;
    private int layoutAppDisplaySize;
    private int layoutAppType;
    private int layoutAppWeight;
    private boolean markFirstDownLoad;
    private String md5;
    private boolean needUpdate;
    private int network;
    private int order;
    private int orderV2;
    private String packageName;
    private int programType;
    private String realPackageName;
    private boolean show;
    private String taskId;
    private int type;
    private int updateLevel;
    private long updatedAt;
    private int versionCode;
    private String versionName;

    public AppInfo() {
        this.displaySize = 1;
        this.layoutAppType = -1;
        this.layoutAppWeight = 0;
        this.layoutAppDisplaySize = 1;
    }

    public AppInfo(Long l, String str, String str2, String str3, int i, String str4, String str5, boolean z, boolean z2, long j, String str6, String str7, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, String str8, String str9, int i10, int i11, int i12, String str10, String str11, boolean z3, List<AppThemeDTO> list) {
        this.displaySize = 1;
        this.layoutAppType = -1;
        this.layoutAppWeight = 0;
        this.layoutAppDisplaySize = 1;
        this.id = l;
        this.appName = str;
        this.packageName = str2;
        this.versionName = str3;
        this.versionCode = i;
        this.downloadUrl = str4;
        this.md5 = str5;
        this.show = z;
        this.needUpdate = z2;
        this.updatedAt = j;
        this.appId = str6;
        this.taskId = str7;
        this.type = i2;
        this.network = i3;
        this.order = i4;
        this.orderV2 = i5;
        this.programType = i6;
        this.updateLevel = i7;
        this.ignoreCondition = i8;
        this.displaySize = i9;
        this.beautifyIcon = str8;
        this.campusIcon = str9;
        this.layoutAppType = i10;
        this.layoutAppWeight = i11;
        this.layoutAppDisplaySize = i12;
        this.fontColor = str10;
        this.backgroundColor = str11;
        this.markFirstDownLoad = z3;
        this.appThemes = list;
    }

    public static AppInfo transform(AppDetail appDetail) {
        AppInfo appInfo = new AppInfo();
        appInfo.appName = appDetail.getAppName();
        appInfo.packageName = appDetail.getPackageName();
        appInfo.versionName = appDetail.getVersionName();
        appInfo.versionCode = (int) appDetail.getVersionCode();
        appInfo.downloadUrl = appDetail.getDownloadUrl();
        appInfo.md5 = appDetail.getMd5();
        appInfo.beautifyIcon = appDetail.getBeautifyIcon();
        appInfo.show = appDetail.getShow();
        appInfo.needUpdate = appDetail.getNeedUpdate();
        appInfo.type = appDetail.getType();
        appInfo.programType = appDetail.getProgramType();
        appInfo.updatedAt = appDetail.getUpdatedAt();
        appInfo.order = appDetail.getOrder();
        return appInfo;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public List<AppThemeDTO> getAppThemes() {
        return this.appThemes;
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getBeautifyIcon() {
        return this.beautifyIcon;
    }

    public String getCampusIcon() {
        return this.campusIcon;
    }

    public int getDisplaySize() {
        return this.displaySize;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getFontColor() {
        return this.fontColor;
    }

    public Long getId() {
        return this.id;
    }

    public int getIgnoreCondition() {
        return this.ignoreCondition;
    }

    public int getLayoutAppDisplaySize() {
        return this.layoutAppDisplaySize;
    }

    public int getLayoutAppType() {
        return this.layoutAppType;
    }

    public int getLayoutAppWeight() {
        return this.layoutAppWeight;
    }

    public boolean getMarkFirstDownLoad() {
        return this.markFirstDownLoad;
    }

    public String getMd5() {
        return this.md5;
    }

    public boolean getNeedUpdate() {
        return this.needUpdate;
    }

    public int getNetwork() {
        return this.network;
    }

    public int getOrder() {
        return this.order;
    }

    public int getOrderV2() {
        return this.orderV2;
    }

    public String getPackageName() {
        return ZStringUtil.parseString(this.packageName);
    }

    public int getProgramType() {
        return this.programType;
    }

    public AppThemeDTO getQwTheme() {
        int i = 0;
        while (true) {
            List<AppThemeDTO> list = this.appThemes;
            if (list == null || i >= list.size()) {
                return null;
            }
            AppThemeDTO appThemeDTO = this.appThemes.get(i);
            if (appThemeDTO.getModeId().longValue() == ModelFactory.getControlModel().getStudentSelectedControlMode(true).getModeId()) {
                return appThemeDTO;
            }
            i++;
        }
    }

    public String getRealPackageName() {
        return this.realPackageName;
    }

    public boolean getShow() {
        return this.show;
    }

    public String getShowAppName() {
        AppThemeDTO qwTheme;
        return (!ModelFactory.getControlModel().isCurQwMode() || (qwTheme = getQwTheme()) == null) ? getAppName() : qwTheme.getAppName();
    }

    public String getShowBeautifyIcon() {
        AppThemeDTO qwTheme;
        return (!ModelFactory.getControlModel().isCurQwMode() || (qwTheme = getQwTheme()) == null) ? getBeautifyIcon() : qwTheme.getIcon();
    }

    public int getShowDisplaySize() {
        AppThemeDTO qwTheme;
        return (!ModelFactory.getControlModel().isCurQwMode() || (qwTheme = getQwTheme()) == null) ? getDisplaySize() : qwTheme.getDisplaySize();
    }

    public String getTaskId() {
        return this.taskId;
    }

    public int getType() {
        return this.type;
    }

    public int getUpdateLevel() {
        return this.updateLevel;
    }

    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public boolean isIgnoreCondition() {
        return (this.ignoreCondition & 1) != 0;
    }

    public boolean isMarkFirstDownLoad() {
        return this.markFirstDownLoad;
    }

    public boolean isNeedUpdate() {
        return this.needUpdate;
    }

    public boolean isShow() {
        return this.show;
    }

    public boolean needDelete() {
        return this.type == 1;
    }

    public boolean needShow() {
        return !needDelete() && this.show;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppThemes(List<AppThemeDTO> list) {
        this.appThemes = list;
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public void setBeautifyIcon(String str) {
        this.beautifyIcon = str;
    }

    public void setCampusIcon(String str) {
        this.campusIcon = str;
    }

    public void setDisplaySize(int i) {
        this.displaySize = i;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setFontColor(String str) {
        this.fontColor = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setIgnoreCondition(int i) {
        this.ignoreCondition = i;
    }

    public void setLayoutAppDisplaySize(int i) {
        this.layoutAppDisplaySize = i;
    }

    public void setLayoutAppType(int i) {
        this.layoutAppType = i;
    }

    public void setLayoutAppWeight(int i) {
        this.layoutAppWeight = i;
    }

    public void setMarkFirstDownLoad(boolean z) {
        this.markFirstDownLoad = z;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setNeedUpdate(boolean z) {
        this.needUpdate = z;
    }

    public void setNetwork(int i) {
        this.network = i;
    }

    public void setOrder(int i) {
        this.order = i;
    }

    public void setOrderV2(int i) {
        this.orderV2 = i;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setProgramType(int i) {
        this.programType = i;
    }

    public void setRealPackageName(String str) {
        this.realPackageName = str;
    }

    public void setShow(boolean z) {
        this.show = z;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUpdateLevel(int i) {
        this.updateLevel = i;
    }

    public void setUpdatedAt(long j) {
        this.updatedAt = j;
    }

    public void setVersionCode(int i) {
        this.versionCode = i;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }

    public String toString() {
        return "AppInfo{id=" + this.id + ", appName='" + this.appName + "', packageName='" + this.packageName + "', versionName='" + this.versionName + "', versionCode=" + this.versionCode + ", downloadUrl='" + this.downloadUrl + "', md5='" + this.md5 + "', show=" + this.show + ", needUpdate=" + this.needUpdate + ", updatedAt=" + this.updatedAt + ", appId='" + this.appId + "', taskId='" + this.taskId + "', type=" + this.type + ", network=" + this.network + ", order=" + this.order + ", orderV2=" + this.orderV2 + ", programType=" + this.programType + ", updateLevel=" + this.updateLevel + ", displaySize=" + this.displaySize + ", beautifyIcon='" + this.beautifyIcon + "', layoutAppType=" + this.layoutAppType + ", layoutAppWeight=" + this.layoutAppWeight + ", layoutAppDisplaySize=" + this.layoutAppDisplaySize + ", fontColor='" + this.fontColor + "', backgroundColor='" + this.backgroundColor + "'}";
    }
}
