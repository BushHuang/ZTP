package com.xuehai.launcher.user.protocol;

import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.UserAgreementUrls;
import com.xuehai.launcher.data.util.ZOptional;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.data.UserRepository;
import io.reactivex.functions.Function;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rR)\u0010\u0003\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/user/protocol/UserAgreementViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "protocols", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "Lkotlin/Pair;", "", "getProtocols", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "loadProtocols", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserAgreementViewModel extends AbsViewModel {
    private final UserRepository userRepository = new UserRepository();
    private final MutableSharedFlow<List<Pair<String, String>>> protocols = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

    private static final UserAgreementUrls m1424loadProtocols$lambda0(UserAgreementViewModel userAgreementViewModel, ZOptional zOptional) {
        Intrinsics.checkNotNullParameter(userAgreementViewModel, "this$0");
        Intrinsics.checkNotNullParameter(zOptional, "it");
        return zOptional.isPresent() ? (UserAgreementUrls) zOptional.get() : userAgreementViewModel.userRepository.getUserAgreementUrls();
    }

    public final MutableSharedFlow<List<Pair<String, String>>> getProtocols() {
        return this.protocols;
    }

    public final void loadProtocols() {
        this.userRepository.reqUserAgreementUrls().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserAgreementViewModel.m1424loadProtocols$lambda0(this.f$0, (ZOptional) obj);
            }
        }).subscribe(new MyObserver<UserAgreementUrls>(getCompositeDisposable()) {
            @Override
            public void onNext(UserAgreementUrls result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(UserAgreementViewModel.this), null, null, new UserAgreementViewModel$loadProtocols$2$onNext$1(UserAgreementViewModel.this, result, null), 3, null);
            }
        });
    }
}
