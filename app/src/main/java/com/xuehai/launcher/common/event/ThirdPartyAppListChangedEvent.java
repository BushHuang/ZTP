package com.xuehai.launcher.common.event;

import java.util.Set;

public class ThirdPartyAppListChangedEvent {
    private Set<String> newThirdPartyAppList;
    private Set<String> oldThirdPartyAppList;

    public ThirdPartyAppListChangedEvent(Set<String> set, Set<String> set2) {
        this.oldThirdPartyAppList = set;
        this.newThirdPartyAppList = set2;
    }

    public Set<String> getNewThirdPartyAppList() {
        return this.newThirdPartyAppList;
    }

    public Set<String> getOldThirdPartyAppList() {
        return this.oldThirdPartyAppList;
    }

    public void setNewThirdPartyAppList(Set<String> set) {
        this.newThirdPartyAppList = set;
    }

    public void setOldThirdPartyAppList(Set<String> set) {
        this.oldThirdPartyAppList = set;
    }
}
