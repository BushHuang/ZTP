package com.xuehai.launcher.user.vm;

import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.DayWordsHistory;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0006\u0010\u001b\u001a\u00020\u0016R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/user/vm/DayWordsFavoritesViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "_dayWordsFavoritesFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/xuehai/launcher/common/data/entity/DayWordsHistory;", "dayWordsFavoritesFlow", "Lkotlinx/coroutines/flow/Flow;", "getDayWordsFavoritesFlow", "()Lkotlinx/coroutines/flow/Flow;", "mCurPage", "", "messageMode", "Lcom/xuehai/launcher/common/model/MessageModel;", "getMessageMode", "()Lcom/xuehai/launcher/common/model/MessageModel;", "messageMode$delegate", "Lkotlin/Lazy;", "tag", "", "getDayWordsHistory", "initReqDayWordsFavorites", "", "reqDayWordsFavorites", "page", "isReset", "", "reqLoadMore", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DayWordsFavoritesViewModel extends AbsViewModel {
    private final MutableSharedFlow<DayWordsHistory> _dayWordsFavoritesFlow;
    private final Flow<DayWordsHistory> dayWordsFavoritesFlow;
    private int mCurPage;

    private final Lazy messageMode;
    private final String tag;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.vm.DayWordsFavoritesViewModel$reqDayWordsFavorites$1", f = "DayWordsFavoritesViewModel.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final boolean $isReset;
        final int $page;
        int label;

        AnonymousClass1(int i, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$page = i;
            this.$isReset = z;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DayWordsFavoritesViewModel.this.new AnonymousClass1(this.$page, this.$isReset, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowReqDayWordsFavorites$default = MessageModel.DefaultImpls.reqDayWordsFavorites$default(DayWordsFavoritesViewModel.this.getMessageMode(), null, this.$page, 0, 5, null);
                final boolean z = this.$isReset;
                final DayWordsFavoritesViewModel dayWordsFavoritesViewModel = DayWordsFavoritesViewModel.this;
                this.label = 1;
                if (flowReqDayWordsFavorites$default.collect(new FlowCollector() {
                    public final Object emit(DayWordsHistory dayWordsHistory, Continuation<? super Unit> continuation) {
                        if (z) {
                            AbsViewModel.hideProgress$default(dayWordsFavoritesViewModel, 0L, 1, null);
                        }
                        if (dayWordsHistory != null) {
                            dayWordsHistory.setReset(z);
                        }
                        Object objEmit = dayWordsFavoritesViewModel._dayWordsFavoritesFlow.emit(dayWordsHistory, continuation);
                        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((DayWordsHistory) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public DayWordsFavoritesViewModel() {
        String simpleName = DayWordsFavoritesViewModel.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "DayWordsFavoritesViewModel::class.java.simpleName");
        this.tag = simpleName;
        this.messageMode = LazyKt.lazy(new Function0<MessageModel>() {
            @Override
            public final MessageModel invoke() {
                return ModelFactory.getMessageModel();
            }
        });
        MutableSharedFlow<DayWordsHistory> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        this._dayWordsFavoritesFlow = mutableSharedFlowMutableSharedFlow$default;
        this.dayWordsFavoritesFlow = mutableSharedFlowMutableSharedFlow$default;
    }

    private final DayWordsHistory getDayWordsHistory() {
        List<DayWordsHistory> replayCache = this._dayWordsFavoritesFlow.getReplayCache();
        List<DayWordsHistory> list = replayCache;
        return list == null || list.isEmpty() ? (DayWordsHistory) null : replayCache.get(0);
    }

    private final MessageModel getMessageMode() {
        return (MessageModel) this.messageMode.getValue();
    }

    private final void reqDayWordsFavorites(int page, boolean isReset) {
        if (isReset) {
            showProgress("加载中...");
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(page, isReset, null), 3, null);
    }

    public final Flow<DayWordsHistory> getDayWordsFavoritesFlow() {
        return this.dayWordsFavoritesFlow;
    }

    public final void initReqDayWordsFavorites() {
        this.mCurPage = 0;
        reqDayWordsFavorites(0, true);
    }

    public final void reqLoadMore() {
        int number;
        DayWordsHistory dayWordsHistory = getDayWordsHistory();
        if (dayWordsHistory == null) {
            number = 0;
        } else {
            if (dayWordsHistory.getLast()) {
                MyLog.w(this.tag, "当前已是每日一言收藏列表最后一页数据，不需要再次请求！");
                return;
            }
            number = dayWordsHistory.getNumber() + 1;
        }
        this.mCurPage = number;
        reqDayWordsFavorites(number, false);
    }
}
