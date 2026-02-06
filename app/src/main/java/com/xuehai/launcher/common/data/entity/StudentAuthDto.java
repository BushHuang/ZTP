package com.xuehai.launcher.common.data.entity;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u0000 .2\u00020\u0001:\u0001.B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010-\u001a\u00020\u0005R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000eR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001c\u0010$\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u000eR\u001e\u0010'\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001c\u0010*\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\f\"\u0004\b,\u0010\u000e¨\u0006/"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/StudentAuthDto;", "Ljava/io/Serializable;", "()V", "appNames", "", "", "getAppNames", "()Ljava/util/List;", "setAppNames", "(Ljava/util/List;)V", "avatar", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "avatarMd5", "getAvatarMd5", "setAvatarMd5", "classId", "", "getClassId", "()Ljava/lang/Long;", "setClassId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "className", "getClassName", "setClassName", "customer", "", "getCustomer", "()Z", "setCustomer", "(Z)V", "isChecked", "setChecked", "strAppNamesText", "getStrAppNamesText", "setStrAppNamesText", "userId", "getUserId", "setUserId", "userName", "getUserName", "setUserName", "getAppNamesString", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentAuthDto implements Serializable {
    private static final long serialVersionUID = -7524329;
    private List<String> appNames;
    private String avatar;
    private String avatarMd5;
    private Long classId;
    private String className;
    private boolean customer;
    private boolean isChecked;
    private String strAppNamesText;
    private Long userId;
    private String userName;

    public final List<String> getAppNames() {
        return this.appNames;
    }

    public final String getAppNamesString() {
        String str = this.strAppNamesText;
        if (str == null || str.length() == 0) {
            List<String> list = this.appNames;
            this.strAppNamesText = list != null ? CollectionsKt.joinToString$default(list, "、", null, null, 0, null, null, 62, null) : null;
        }
        String str2 = this.strAppNamesText;
        return str2 == null ? "" : str2;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getAvatarMd5() {
        return this.avatarMd5;
    }

    public final Long getClassId() {
        return this.classId;
    }

    public final String getClassName() {
        return this.className;
    }

    public final boolean getCustomer() {
        return this.customer;
    }

    public final String getStrAppNamesText() {
        return this.strAppNamesText;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final void setAppNames(List<String> list) {
        this.appNames = list;
    }

    public final void setAvatar(String str) {
        this.avatar = str;
    }

    public final void setAvatarMd5(String str) {
        this.avatarMd5 = str;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    public final void setClassId(Long l) {
        this.classId = l;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setCustomer(boolean z) {
        this.customer = z;
    }

    public final void setStrAppNamesText(String str) {
        this.strAppNamesText = str;
    }

    public final void setUserId(Long l) {
        this.userId = l;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }
}
