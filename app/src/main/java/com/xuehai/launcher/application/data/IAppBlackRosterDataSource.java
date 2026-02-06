package com.xuehai.launcher.application.data;

import com.xuehai.launcher.common.data.entity.AppBlackRoster;
import java.util.List;
import java.util.Set;

interface IAppBlackRosterDataSource {
    void deleteBlackRosters(List<AppBlackRoster> list);

    long getBlackRosterLatestVersion();

    List<AppBlackRoster> getBlackRosterList();

    List<AppBlackRoster> getBlackRosterList(Set<String> set);

    void saveBlackRosterList(List<AppBlackRoster> list);
}
