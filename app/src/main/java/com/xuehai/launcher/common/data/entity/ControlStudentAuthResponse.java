package com.xuehai.launcher.common.data.entity;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/ControlStudentAuthResponse;", "Ljava/io/Serializable;", "()V", "controlList", "", "Lcom/xuehai/launcher/common/data/entity/StudentAuthDto;", "getControlList", "()Ljava/util/List;", "setControlList", "(Ljava/util/List;)V", "disabledList", "getDisabledList", "setDisabledList", "temporaryDisabledList", "getTemporaryDisabledList", "setTemporaryDisabledList", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlStudentAuthResponse implements Serializable {
    private static final long serialVersionUID = -7523328;
    private List<StudentAuthDto> controlList;
    private List<StudentAuthDto> disabledList;
    private List<StudentAuthDto> temporaryDisabledList;

    public final List<StudentAuthDto> getControlList() {
        return this.controlList;
    }

    public final List<StudentAuthDto> getDisabledList() {
        return this.disabledList;
    }

    public final List<StudentAuthDto> getTemporaryDisabledList() {
        return this.temporaryDisabledList;
    }

    public final void setControlList(List<StudentAuthDto> list) {
        this.controlList = list;
    }

    public final void setDisabledList(List<StudentAuthDto> list) {
        this.disabledList = list;
    }

    public final void setTemporaryDisabledList(List<StudentAuthDto> list) {
        this.temporaryDisabledList = list;
    }
}
