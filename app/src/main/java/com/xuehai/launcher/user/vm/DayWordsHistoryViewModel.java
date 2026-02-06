package com.xuehai.launcher.user.vm;

import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.DayWords;
import com.xuehai.launcher.common.data.entity.DayWordsHistory;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.user.data.entity.Year;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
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

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020\u0005H\u0002J\n\u0010$\u001a\u0004\u0018\u00010\bH\u0002J\"\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\u00172\b\b\u0002\u0010&\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020\u0005H\u0002J\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020)J\u0016\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0005J\u0016\u0010/\u001a\u00020)2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0005J(\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000204H\u0002J\u0006\u00106\u001a\u00020)J\"\u00107\u001a\u00020)2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010-H\u0002J\u000e\u00109\u001a\u00020)2\u0006\u00101\u001a\u00020\rR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/user/vm/DayWordsHistoryViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "_changedPosition", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "", "_dayWordsHistoryFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/xuehai/launcher/common/data/entity/DayWordsHistory;", "changedPosition", "getChangedPosition", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "curSelectedYear", "Lcom/xuehai/launcher/user/data/entity/Year;", "getCurSelectedYear", "()Lcom/xuehai/launcher/user/data/entity/Year;", "setCurSelectedYear", "(Lcom/xuehai/launcher/user/data/entity/Year;)V", "dayWordsHistoryFlow", "Lkotlinx/coroutines/flow/Flow;", "getDayWordsHistoryFlow", "()Lkotlinx/coroutines/flow/Flow;", "historyYears", "", "getHistoryYears", "()Ljava/util/List;", "mCurPage", "messageMode", "Lcom/xuehai/launcher/common/model/MessageModel;", "getMessageMode", "()Lcom/xuehai/launcher/common/model/MessageModel;", "messageMode$delegate", "Lkotlin/Lazy;", "tag", "", "getCurYear", "getDayWordsHistory", "getYears", "targetYears", "selectedYear", "initData", "", "refreshHistoryData", "reqDayWordsCollection", "value", "Lcom/xuehai/launcher/common/data/entity/DayWords;", "position", "reqDayWordsDeleteCollection", "reqDayWordsHistory", "year", "page", "isReset", "", "isNeedProgress", "reqLoadMore", "updateDayWords", "remoteValue", "updateSelectedYear", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DayWordsHistoryViewModel extends AbsViewModel {
    private final SingleLiveEvent<Integer> _changedPosition;
    private final MutableSharedFlow<DayWordsHistory> _dayWordsHistoryFlow;
    private final SingleLiveEvent<Integer> changedPosition;
    public Year curSelectedYear;
    private final Flow<DayWordsHistory> dayWordsHistoryFlow;
    private final List<Year> historyYears;
    private int mCurPage;

    private final Lazy messageMode;
    private final String tag;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.vm.DayWordsHistoryViewModel$reqDayWordsCollection$1", f = "DayWordsHistoryViewModel.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final int $position;
        final DayWords $value;
        int label;

        AnonymousClass1(DayWords dayWords, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$value = dayWords;
            this.$position = i;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DayWordsHistoryViewModel.this.new AnonymousClass1(this.$value, this.$position, continuation);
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
                Flow<DayWords> flowReqDayWordsCollection = DayWordsHistoryViewModel.this.getMessageMode().reqDayWordsCollection(this.$value.getId());
                final DayWordsHistoryViewModel dayWordsHistoryViewModel = DayWordsHistoryViewModel.this;
                final DayWords dayWords = this.$value;
                final int i2 = this.$position;
                this.label = 1;
                if (flowReqDayWordsCollection.collect(new FlowCollector() {
                    public final Object emit(DayWords dayWords2, Continuation<? super Unit> continuation) {
                        dayWordsHistoryViewModel.updateDayWords(dayWords, i2, dayWords2);
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((DayWords) obj2, (Continuation<? super Unit>) continuation);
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.vm.DayWordsHistoryViewModel$reqDayWordsDeleteCollection$1", f = "DayWordsHistoryViewModel.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final int $position;
        final DayWords $value;
        int label;
        final DayWordsHistoryViewModel this$0;

        AnonymousClass1(DayWords dayWords, DayWordsHistoryViewModel dayWordsHistoryViewModel, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$value = dayWords;
            this.this$0 = dayWordsHistoryViewModel;
            this.$position = i;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$value, this.this$0, this.$position, continuation);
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
                if (this.$value.getCollectionId() == null) {
                    MyLog.e("[Lc]::", "取消收藏每日一言失败，collectionId == NULL！");
                    return Unit.INSTANCE;
                }
                MessageModel messageMode = this.this$0.getMessageMode();
                Long collectionId = this.$value.getCollectionId();
                Intrinsics.checkNotNull(collectionId);
                Flow<DayWords> flowReqDayWordsDeleteCollection = messageMode.reqDayWordsDeleteCollection(collectionId.longValue());
                final DayWordsHistoryViewModel dayWordsHistoryViewModel = this.this$0;
                final DayWords dayWords = this.$value;
                final int i2 = this.$position;
                this.label = 1;
                if (flowReqDayWordsDeleteCollection.collect(new FlowCollector() {
                    public final Object emit(DayWords dayWords2, Continuation<? super Unit> continuation) {
                        dayWordsHistoryViewModel.updateDayWords(dayWords, i2, dayWords2);
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((DayWords) obj2, (Continuation<? super Unit>) continuation);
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.vm.DayWordsHistoryViewModel$reqDayWordsHistory$1", f = "DayWordsHistoryViewModel.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final boolean $isNeedProgress;
        final boolean $isReset;
        final int $page;
        final int $year;
        int label;

        AnonymousClass1(int i, int i2, boolean z, boolean z2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$year = i;
            this.$page = i2;
            this.$isNeedProgress = z;
            this.$isReset = z2;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DayWordsHistoryViewModel.this.new AnonymousClass1(this.$year, this.$page, this.$isNeedProgress, this.$isReset, continuation);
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
                Flow flowReqDayWordsHistory$default = MessageModel.DefaultImpls.reqDayWordsHistory$default(DayWordsHistoryViewModel.this.getMessageMode(), this.$year, null, this.$page, 0, 10, null);
                final boolean z = this.$isNeedProgress;
                final DayWordsHistoryViewModel dayWordsHistoryViewModel = DayWordsHistoryViewModel.this;
                final boolean z2 = this.$isReset;
                this.label = 1;
                if (flowReqDayWordsHistory$default.collect(new FlowCollector() {
                    public final Object emit(DayWordsHistory dayWordsHistory, Continuation<? super Unit> continuation) {
                        if (z) {
                            AbsViewModel.hideProgress$default(dayWordsHistoryViewModel, 0L, 1, null);
                        }
                        if (dayWordsHistory != null) {
                            dayWordsHistory.setReset(z2);
                        }
                        Object objEmit = dayWordsHistoryViewModel._dayWordsHistoryFlow.emit(dayWordsHistory, continuation);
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

    public DayWordsHistoryViewModel() {
        String simpleName = DayWordsHistoryViewModel.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "DayWordsHistoryViewModel::class.java.simpleName");
        this.tag = simpleName;
        this.messageMode = LazyKt.lazy(new Function0<MessageModel>() {
            @Override
            public final MessageModel invoke() {
                return ModelFactory.getMessageModel();
            }
        });
        this.historyYears = getYears$default(this, 0, 0, 3, null);
        MutableSharedFlow<DayWordsHistory> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        this._dayWordsHistoryFlow = mutableSharedFlowMutableSharedFlow$default;
        this.dayWordsHistoryFlow = mutableSharedFlowMutableSharedFlow$default;
        SingleLiveEvent<Integer> singleLiveEvent = new SingleLiveEvent<>();
        this._changedPosition = singleLiveEvent;
        this.changedPosition = singleLiveEvent;
    }

    private final int getCurYear() {
        return Calendar.getInstance().get(1);
    }

    private final DayWordsHistory getDayWordsHistory() {
        List<DayWordsHistory> replayCache = this._dayWordsHistoryFlow.getReplayCache();
        List<DayWordsHistory> list = replayCache;
        return list == null || list.isEmpty() ? (DayWordsHistory) null : replayCache.get(0);
    }

    private final MessageModel getMessageMode() {
        return (MessageModel) this.messageMode.getValue();
    }

    private final List<Year> getYears(int targetYears, int selectedYear) {
        int i = Calendar.getInstance().get(1);
        int iMin = Math.min(targetYears, i);
        int iMax = Math.max(targetYears, i);
        ArrayList arrayList = new ArrayList();
        while (iMax >= iMin) {
            StringBuilder sb = new StringBuilder();
            sb.append(iMax);
            sb.append((char) 24180);
            arrayList.add(new Year(iMax, sb.toString(), iMax == selectedYear));
            iMax--;
        }
        return arrayList;
    }

    static List getYears$default(DayWordsHistoryViewModel dayWordsHistoryViewModel, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 2022;
        }
        if ((i3 & 2) != 0) {
            i2 = dayWordsHistoryViewModel.getCurYear();
        }
        return dayWordsHistoryViewModel.getYears(i, i2);
    }

    private final void reqDayWordsHistory(int year, int page, boolean isReset, boolean isNeedProgress) {
        if (isNeedProgress) {
            showProgress("加载中...");
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(year, page, isNeedProgress, isReset, null), 3, null);
    }

    private final void updateDayWords(DayWords value, int position, DayWords remoteValue) {
        String str;
        if (remoteValue == null) {
            str = "操作失败，请重试";
        } else {
            value.setCollectionId(remoteValue.getCollectionId());
            value.setCollected(remoteValue.isCollected());
            str = value.isCollected() ? "收藏成功" : "取消收藏";
        }
        LiveDataExtKt.set(getShowMessage(), str);
        LiveDataExtKt.set(this._changedPosition, Integer.valueOf(position));
    }

    public final SingleLiveEvent<Integer> getChangedPosition() {
        return this.changedPosition;
    }

    public final Year getCurSelectedYear() {
        Year year = this.curSelectedYear;
        if (year != null) {
            return year;
        }
        Intrinsics.throwUninitializedPropertyAccessException("curSelectedYear");
        return null;
    }

    public final Flow<DayWordsHistory> getDayWordsHistoryFlow() {
        return this.dayWordsHistoryFlow;
    }

    public final List<Year> getHistoryYears() {
        return this.historyYears;
    }

    public final void initData() {
        Object next;
        Iterator<T> it = this.historyYears.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Year) next).isSelected()) {
                    break;
                }
            }
        }
        Year year = (Year) next;
        if (year != null) {
            setCurSelectedYear(year);
            reqDayWordsHistory(getCurSelectedYear().getYear(), this.mCurPage, true, true);
        }
    }

    public final void refreshHistoryData() {
        this.mCurPage = 0;
        reqDayWordsHistory(getCurSelectedYear().getYear(), this.mCurPage, true, true);
    }

    public final void reqDayWordsCollection(DayWords value, int position) {
        Intrinsics.checkNotNullParameter(value, "value");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(value, position, null), 3, null);
    }

    public final void reqDayWordsDeleteCollection(DayWords value, int position) {
        Intrinsics.checkNotNullParameter(value, "value");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(value, this, position, null), 3, null);
    }

    public final void reqLoadMore() {
        int number;
        DayWordsHistory dayWordsHistory = getDayWordsHistory();
        if (dayWordsHistory == null) {
            number = 0;
        } else {
            if (dayWordsHistory.getLast()) {
                MyLog.w(this.tag, "当前已是每日一言最后一页数据，不需要再次请求！");
                return;
            }
            number = dayWordsHistory.getNumber() + 1;
        }
        this.mCurPage = number;
        reqDayWordsHistory(getCurSelectedYear().getYear(), this.mCurPage, false, false);
    }

    public final void setCurSelectedYear(Year year) {
        Intrinsics.checkNotNullParameter(year, "<set-?>");
        this.curSelectedYear = year;
    }

    public final void updateSelectedYear(Year year) {
        Intrinsics.checkNotNullParameter(year, "year");
        if (getCurSelectedYear().getYear() == year.getYear()) {
            return;
        }
        getCurSelectedYear().setSelected(false);
        year.setSelected(true);
        setCurSelectedYear(year);
        this.mCurPage = 0;
        reqDayWordsHistory(getCurSelectedYear().getYear(), this.mCurPage, true, true);
    }
}
