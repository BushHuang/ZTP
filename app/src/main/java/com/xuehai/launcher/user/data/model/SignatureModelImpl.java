package com.xuehai.launcher.user.data.model;

import com.xuehai.launcher.common.model.SignatureModel;
import com.xuehai.launcher.data.entity.SignatureInfo;
import com.xuehai.launcher.user.data.SignatureRepository;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/user/data/model/SignatureModelImpl;", "Lcom/xuehai/launcher/common/model/SignatureModel;", "()V", "repository", "Lcom/xuehai/launcher/user/data/SignatureRepository;", "getSignatureStatus", "Lcom/xuehai/launcher/data/entity/SignatureInfo$SignatureStatus;", "reqSignatureInfo", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/data/entity/SignatureInfo;", "saveSignatureStatus", "", "signatureStatus", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureModelImpl implements SignatureModel {
    private final SignatureRepository repository = new SignatureRepository();

    @Override
    public SignatureInfo.SignatureStatus getSignatureStatus() {
        return this.repository.getSignatureStatus();
    }

    @Override
    public Observable<SignatureInfo> reqSignatureInfo() {
        return this.repository.reqSignatureInfo();
    }

    @Override
    public void saveSignatureStatus(SignatureInfo.SignatureStatus signatureStatus) {
        Intrinsics.checkNotNullParameter(signatureStatus, "signatureStatus");
        this.repository.saveSignatureStatus(signatureStatus);
    }
}
