package com.xuehai.launcher.user.signature;

import androidx.lifecycle.MutableLiveData;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.user.data.SignatureRepository;
import com.xuehai.launcher.user.utils.Fittings;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\rR\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignaturePartsViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "fittingsList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/user/utils/Fittings;", "getFittingsList", "()Landroidx/lifecycle/MutableLiveData;", "isShowErrorFragment", "", "signatureRepository", "Lcom/xuehai/launcher/user/data/SignatureRepository;", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignaturePartsViewModel extends AbsViewModel {
    private final SignatureRepository signatureRepository = new SignatureRepository();
    private final MutableLiveData<Boolean> isShowErrorFragment = new MutableLiveData<>();
    private final MutableLiveData<List<Fittings>> fittingsList = new MutableLiveData<>();

    public final MutableLiveData<List<Fittings>> getFittingsList() {
        return this.fittingsList;
    }

    public final void m1447getFittingsList() {
        LiveDataExtKt.set(this.isShowErrorFragment, false);
        LiveDataExtKt.set(getDataLoading(), true);
        this.signatureRepository.reqFittingsInfos(new ZCallback<String>() {
            @Override
            public void onCompleted() {
                LiveDataExtKt.set(SignaturePartsViewModel.this.getDataLoading(), false);
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(SignaturePartsViewModel.this.getShowMessage(), "获取配件列表失败:\n" + errorMsg);
                LiveDataExtKt.set(SignaturePartsViewModel.this.isShowErrorFragment(), true);
            }

            @Override
            public void onNext(String result) {
                if (result != null) {
                    SignaturePartsViewModel signaturePartsViewModel = SignaturePartsViewModel.this;
                    LiveDataExtKt.set(signaturePartsViewModel.getFittingsList(), JsonUtil.parseJsonToList(result, new TypeToken<List<? extends Fittings>>() {
                    }.getType()));
                }
            }
        });
    }

    public final MutableLiveData<Boolean> isShowErrorFragment() {
        return this.isShowErrorFragment;
    }
}
