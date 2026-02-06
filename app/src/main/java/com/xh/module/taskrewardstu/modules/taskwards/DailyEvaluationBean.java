package com.xh.module.taskrewardstu.modules.taskwards;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/DailyEvaluationBean;", "", "img", "", "doneNumber", "star", "exceedNumber", "(IIII)V", "getDoneNumber", "()I", "setDoneNumber", "(I)V", "getExceedNumber", "setExceedNumber", "getImg", "setImg", "getStar", "setStar", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DailyEvaluationBean {
    private int doneNumber;
    private int exceedNumber;
    private int img;
    private int star;

    public DailyEvaluationBean(int i, int i2, int i3, int i4) {
        this.img = i;
        this.doneNumber = i2;
        this.star = i3;
        this.exceedNumber = i4;
    }

    public static DailyEvaluationBean copy$default(DailyEvaluationBean dailyEvaluationBean, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = dailyEvaluationBean.img;
        }
        if ((i5 & 2) != 0) {
            i2 = dailyEvaluationBean.doneNumber;
        }
        if ((i5 & 4) != 0) {
            i3 = dailyEvaluationBean.star;
        }
        if ((i5 & 8) != 0) {
            i4 = dailyEvaluationBean.exceedNumber;
        }
        return dailyEvaluationBean.copy(i, i2, i3, i4);
    }

    public final int getImg() {
        return this.img;
    }

    public final int getDoneNumber() {
        return this.doneNumber;
    }

    public final int getStar() {
        return this.star;
    }

    public final int getExceedNumber() {
        return this.exceedNumber;
    }

    public final DailyEvaluationBean copy(int img, int doneNumber, int star, int exceedNumber) {
        return new DailyEvaluationBean(img, doneNumber, star, exceedNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyEvaluationBean)) {
            return false;
        }
        DailyEvaluationBean dailyEvaluationBean = (DailyEvaluationBean) other;
        return this.img == dailyEvaluationBean.img && this.doneNumber == dailyEvaluationBean.doneNumber && this.star == dailyEvaluationBean.star && this.exceedNumber == dailyEvaluationBean.exceedNumber;
    }

    public final int getDoneNumber() {
        return this.doneNumber;
    }

    public final int getExceedNumber() {
        return this.exceedNumber;
    }

    public final int getImg() {
        return this.img;
    }

    public final int getStar() {
        return this.star;
    }

    public int hashCode() {
        return (((((this.img * 31) + this.doneNumber) * 31) + this.star) * 31) + this.exceedNumber;
    }

    public final void setDoneNumber(int i) {
        this.doneNumber = i;
    }

    public final void setExceedNumber(int i) {
        this.exceedNumber = i;
    }

    public final void setImg(int i) {
        this.img = i;
    }

    public final void setStar(int i) {
        this.star = i;
    }

    public String toString() {
        return "DailyEvaluationBean(img=" + this.img + ", doneNumber=" + this.doneNumber + ", star=" + this.star + ", exceedNumber=" + this.exceedNumber + ')';
    }
}
