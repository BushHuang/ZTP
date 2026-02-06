package com.xh.module.taskrewardstu.modules.quality.net;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskTip;", "", "type", "", "pictureUrl", "", "content", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getPictureUrl", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskTip;", "equals", "", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskTip {
    private final String content;
    private final String pictureUrl;
    private final Integer type;

    public QualityTaskTip() {
        this(null, null, null, 7, null);
    }

    public QualityTaskTip(Integer num, String str, String str2) {
        this.type = num;
        this.pictureUrl = str;
        this.content = str2;
    }

    public QualityTaskTip(Integer num, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    public static QualityTaskTip copy$default(QualityTaskTip qualityTaskTip, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = qualityTaskTip.type;
        }
        if ((i & 2) != 0) {
            str = qualityTaskTip.pictureUrl;
        }
        if ((i & 4) != 0) {
            str2 = qualityTaskTip.content;
        }
        return qualityTaskTip.copy(num, str, str2);
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getPictureUrl() {
        return this.pictureUrl;
    }

    public final String getContent() {
        return this.content;
    }

    public final QualityTaskTip copy(Integer type, String pictureUrl, String content) {
        return new QualityTaskTip(type, pictureUrl, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QualityTaskTip)) {
            return false;
        }
        QualityTaskTip qualityTaskTip = (QualityTaskTip) other;
        return Intrinsics.areEqual(this.type, qualityTaskTip.type) && Intrinsics.areEqual(this.pictureUrl, qualityTaskTip.pictureUrl) && Intrinsics.areEqual(this.content, qualityTaskTip.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getPictureUrl() {
        return this.pictureUrl;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.pictureUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.content;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "QualityTaskTip(type=" + this.type + ", pictureUrl=" + ((Object) this.pictureUrl) + ", content=" + ((Object) this.content) + ')';
    }
}
