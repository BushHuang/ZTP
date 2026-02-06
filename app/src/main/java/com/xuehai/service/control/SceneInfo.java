package com.xuehai.service.control;

import com.google.gson.Gson;
import com.xuehai.service.log.ServiceLog;
import java.util.List;

@Deprecated
public class SceneInfo {
    private int deleted;
    private long endAt;
    private String message;
    private List<String> packageNames;
    private long sceneId;
    private long startAt;
    private long updateAt;

    private boolean isInPackage(String str) {
        List<String> list = this.packageNames;
        if (list == null) {
            return false;
        }
        return list.contains(str);
    }

    private boolean isNotInPackage(String str) {
        if (this.packageNames == null) {
            return false;
        }
        return !r0.contains(str);
    }

    public void copy(SceneInfo sceneInfo) {
        this.sceneId = sceneInfo.sceneId;
        this.startAt = sceneInfo.startAt;
        this.endAt = sceneInfo.endAt;
        this.updateAt = sceneInfo.updateAt;
        this.message = sceneInfo.message;
        this.packageNames = sceneInfo.packageNames;
        this.deleted = sceneInfo.deleted;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SceneInfo sceneInfo = (SceneInfo) obj;
        if (this.sceneId != sceneInfo.sceneId || this.startAt != sceneInfo.startAt || this.endAt != sceneInfo.endAt || this.updateAt != sceneInfo.updateAt || this.deleted != sceneInfo.deleted) {
            return false;
        }
        String str = this.message;
        if (str == null ? sceneInfo.message != null : !str.equals(sceneInfo.message)) {
            return false;
        }
        List<String> list = this.packageNames;
        List<String> list2 = sceneInfo.packageNames;
        return list != null ? list.equals(list2) : list2 == null;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public long getEndAt() {
        return this.endAt;
    }

    public String getMainPackage() {
        List<String> list = this.packageNames;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.packageNames.get(0);
    }

    public String getMessage() {
        return this.message;
    }

    public List<String> getPackageNames() {
        return this.packageNames;
    }

    public long getSceneId() {
        return this.sceneId;
    }

    public long getStartAt() {
        return this.startAt;
    }

    public long getUpdateAt() {
        return this.updateAt;
    }

    public int hashCode() {
        long j = this.sceneId;
        long j2 = this.startAt;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.endAt;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str = this.message;
        int iHashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        List<String> list = this.packageNames;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        long j4 = this.updateAt;
        return ((iHashCode2 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.deleted;
    }

    public boolean isInScene(String str, long j) {
        ServiceLog.d("SceneInfoManager", "isInScene invoked ");
        if (str == null) {
            ServiceLog.d("SceneInfoManager", "packageName==null");
            return false;
        }
        if (!isValid()) {
            ServiceLog.d("SceneInfoManager", "deleted != 0");
            return false;
        }
        if (isInTime(j)) {
            boolean zIsNotInPackage = isNotInPackage(str);
            ServiceLog.d("SceneInfoManager", "isNotInPackage=" + zIsNotInPackage + ",packageNames=" + new Gson().toJson(this.packageNames));
            return zIsNotInPackage;
        }
        ServiceLog.d("SceneInfoManager", "startAt=" + this.startAt + ",endAt=" + this.endAt + ",time=" + j);
        return false;
    }

    public boolean isInTime(long j) {
        return j >= this.startAt && j <= this.endAt;
    }

    public boolean isUsed(String str, long j) {
        if (str != null && isValid() && isInTime(j)) {
            return isInPackage(str);
        }
        return false;
    }

    public boolean isValid() {
        return this.deleted == 0;
    }

    public void setDeleted(int i) {
        this.deleted = i;
    }

    public void setEndAt(long j) {
        this.endAt = j;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setPackageNames(List<String> list) {
        this.packageNames = list;
    }

    public void setSceneId(long j) {
        this.sceneId = j;
    }

    public void setStartAt(long j) {
        this.startAt = j;
    }

    public void setUpdateAt(long j) {
        this.updateAt = j;
    }

    public String toString() {
        return "SceneInfo{sceneId=" + this.sceneId + ", startAt=" + this.startAt + ", endAt=" + this.endAt + ", message='" + this.message + "', packageNames=" + this.packageNames + ", updateAt=" + this.updateAt + ", deleted=" + this.deleted + '}';
    }
}
