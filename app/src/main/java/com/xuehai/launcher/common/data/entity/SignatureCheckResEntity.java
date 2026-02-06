package com.xuehai.launcher.common.data.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/SignatureCheckResEntity;", "", "signatureCheckList", "", "Lcom/xuehai/launcher/common/data/entity/AppCheckSignatureEntity;", "(Ljava/util/List;)V", "getSignatureCheckList", "()Ljava/util/List;", "setSignatureCheckList", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureCheckResEntity {
    private List<AppCheckSignatureEntity> signatureCheckList;

    public SignatureCheckResEntity(List<AppCheckSignatureEntity> list) {
        this.signatureCheckList = list;
    }

    public static SignatureCheckResEntity copy$default(SignatureCheckResEntity signatureCheckResEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = signatureCheckResEntity.signatureCheckList;
        }
        return signatureCheckResEntity.copy(list);
    }

    public final List<AppCheckSignatureEntity> component1() {
        return this.signatureCheckList;
    }

    public final SignatureCheckResEntity copy(List<AppCheckSignatureEntity> signatureCheckList) {
        return new SignatureCheckResEntity(signatureCheckList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SignatureCheckResEntity) && Intrinsics.areEqual(this.signatureCheckList, ((SignatureCheckResEntity) other).signatureCheckList);
    }

    public final List<AppCheckSignatureEntity> getSignatureCheckList() {
        return this.signatureCheckList;
    }

    public int hashCode() {
        List<AppCheckSignatureEntity> list = this.signatureCheckList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setSignatureCheckList(List<AppCheckSignatureEntity> list) {
        this.signatureCheckList = list;
    }

    public String toString() {
        return "SignatureCheckResEntity(signatureCheckList=" + this.signatureCheckList + ')';
    }
}
