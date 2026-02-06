package com.xuehai.launcher.theme;

import android.content.res.ColorStateList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0000J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0000J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/theme/TintInfo;", "", "()V", "isXmlDefault", "", "()Z", "setXmlDefault", "(Z)V", "mTintList", "Landroid/content/res/ColorStateList;", "getMTintList", "()Landroid/content/res/ColorStateList;", "setMTintList", "(Landroid/content/res/ColorStateList;)V", "clear", "", "copy", "copyFrom", "tintInfo", "toString", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TintInfo {
    private boolean isXmlDefault;
    private ColorStateList mTintList;

    public final void clear() {
        this.mTintList = null;
        this.isXmlDefault = false;
    }

    public final TintInfo copy() {
        TintInfo tintInfo = new TintInfo();
        tintInfo.mTintList = this.mTintList;
        tintInfo.isXmlDefault = this.isXmlDefault;
        return tintInfo;
    }

    public final void copyFrom(TintInfo tintInfo) {
        Intrinsics.checkNotNullParameter(tintInfo, "tintInfo");
        this.mTintList = tintInfo.mTintList;
        this.isXmlDefault = tintInfo.isXmlDefault;
    }

    public final ColorStateList getMTintList() {
        return this.mTintList;
    }

    public final boolean getIsXmlDefault() {
        return this.isXmlDefault;
    }

    public final void setMTintList(ColorStateList colorStateList) {
        this.mTintList = colorStateList;
    }

    public final void setXmlDefault(boolean z) {
        this.isXmlDefault = z;
    }

    public String toString() {
        return "TintInfo(mTintList=" + this.mTintList + ", isXmlDefault=" + this.isXmlDefault + ')';
    }
}
