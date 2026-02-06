package com.xh.module.taskrewardstu.modules.reciver;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/reciver/StarBean;", "", "star", "", "content", "", "(ILjava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getStar", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StarBean {
    private final String content;
    private final int star;

    public StarBean(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "content");
        this.star = i;
        this.content = str;
    }

    public static StarBean copy$default(StarBean starBean, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = starBean.star;
        }
        if ((i2 & 2) != 0) {
            str = starBean.content;
        }
        return starBean.copy(i, str);
    }

    public final int getStar() {
        return this.star;
    }

    public final String getContent() {
        return this.content;
    }

    public final StarBean copy(int star, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new StarBean(star, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StarBean)) {
            return false;
        }
        StarBean starBean = (StarBean) other;
        return this.star == starBean.star && Intrinsics.areEqual(this.content, starBean.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final int getStar() {
        return this.star;
    }

    public int hashCode() {
        return (this.star * 31) + this.content.hashCode();
    }

    public String toString() {
        return "StarBean(star=" + this.star + ", content=" + this.content + ')';
    }
}
