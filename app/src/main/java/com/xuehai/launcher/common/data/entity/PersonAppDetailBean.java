package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.common.data.entity.AppDetailBean;
import java.util.List;

public class PersonAppDetailBean {
    private List<AppDetailBean.Configs> affectConfigs;
    private AppDetailBean.AppDTO appDetailDTO;
    private Long disableUntil;
    private Integer forceAll;
    private List<AppDetailBean.DetailDTO> fullDetails;
    private boolean holidayAutoCancel;
    private Boolean isUnderControl;
    private long personDisableUntil;
    private Integer status;

    public List<AppDetailBean.Configs> getAffectConfigs() {
        return this.affectConfigs;
    }

    public AppDetailBean.AppDTO getAppDetailDTO() {
        return this.appDetailDTO;
    }

    public Long getDisableUntil() {
        return this.disableUntil;
    }

    public Integer getForceAll() {
        return this.forceAll;
    }

    public List<AppDetailBean.DetailDTO> getFullDetails() {
        return this.fullDetails;
    }

    public long getPersonDisableUntil() {
        return this.personDisableUntil;
    }

    public Integer getStatus() {
        return this.status;
    }

    public Boolean getUnderControl() {
        return this.isUnderControl;
    }

    public boolean isHolidayAutoCancel() {
        return this.holidayAutoCancel;
    }

    public void setAffectConfigs(List<AppDetailBean.Configs> list) {
        this.affectConfigs = list;
    }

    public void setAppDetailDTO(AppDetailBean.AppDTO appDTO) {
        this.appDetailDTO = appDTO;
    }

    public void setDisableUntil(Long l) {
        this.disableUntil = l;
    }

    public void setForceAll(Integer num) {
        this.forceAll = num;
    }

    public void setFullDetails(List<AppDetailBean.DetailDTO> list) {
        this.fullDetails = list;
    }

    public void setHolidayAutoCancel(boolean z) {
        this.holidayAutoCancel = z;
    }

    public void setPersonDisableUntil(long j) {
        this.personDisableUntil = j;
    }

    public void setStatus(Integer num) {
        this.status = num;
    }

    public void setUnderControl(Boolean bool) {
        this.isUnderControl = bool;
    }
}
