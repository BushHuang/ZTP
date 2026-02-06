package com.xh.module.taskrewardstu.modules.quality.viewmodels;

import androidx.lifecycle.MutableLiveData;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper;
import com.xh.module.taskrewardstu.modules.quality.model.CatalogModel;
import com.xh.module.taskrewardstu.modules.quality.net.QualityBook;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.manager.LibUserManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J@\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020$0)J\u000e\u0010*\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u0010J\u001e\u0010+\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010,\u001a\b\u0012\u0004\u0012\u00020$0-H\u0002J$\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002000/2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u00101\u001a\u00020\u0017H\u0002J\u0010\u00102\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0006\u00103\u001a\u00020$R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00065"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "bookStateLV", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState;", "getBookStateLV", "()Landroidx/lifecycle/MutableLiveData;", "catalogModel", "Lcom/xh/module/taskrewardstu/modules/quality/model/CatalogModel;", "defSelect", "", "", "lastJob", "Lkotlinx/coroutines/Job;", "<set-?>", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "range", "getRange", "()Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "rangeLV", "getRangeLV", "supAll", "", "getSupAll", "()Z", "setSupAll", "(Z)V", "supportType", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "type", "getType", "()Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "setType", "(Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;)V", "bind", "", "typeVal", "rangeVal", "defSelectCatalog", "error", "Lkotlin/Function1;", "changeRange", "checkCanUse", "can", "Lkotlin/Function0;", "getReq", "", "", "isSupAll", "loadData", "retry", "BookState", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskSelectRangeVM extends BaseViewModel {
    private List<String> defSelect;
    private Job lastJob;
    private QualityTaskRangeHelper.SelectRange range;
    private boolean supAll;
    private QualityTaskTypeEnum type;
    private final List<QualityTaskTypeEnum> supportType = CollectionsKt.arrayListOf(QualityTaskTypeEnum.TASK_GU_SHI_TONG, QualityTaskTypeEnum.TASK_HAN_ZI_TING_XIE);
    private final MutableLiveData<QualityTaskRangeHelper.SelectRange> rangeLV = new MutableLiveData<>();
    private final MutableLiveData<BookState> bookStateLV = new MutableLiveData<>();
    private final CatalogModel catalogModel = new CatalogModel();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState;", "", "()V", "Clear", "Error", "Success", "Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState$Clear;", "Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState$Success;", "Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState$Error;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class BookState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState$Clear;", "Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState;", "()V", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Clear extends BookState {
            public static final Clear INSTANCE = new Clear();

            private Clear() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState$Error;", "Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState;", "msg", "", "(Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Error extends BookState {
            private final String msg;

            public Error(String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "msg");
                this.msg = str;
            }

            public static Error copy$default(Error error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.msg;
                }
                return error.copy(str);
            }

            public final String getMsg() {
                return this.msg;
            }

            public final Error copy(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                return new Error(msg);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.msg, ((Error) other).msg);
            }

            public final String getMsg() {
                return this.msg;
            }

            public int hashCode() {
                return this.msg.hashCode();
            }

            public String toString() {
                return "Error(msg=" + this.msg + ')';
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState$Success;", "Lcom/xh/module/taskrewardstu/modules/quality/viewmodels/QualityTaskSelectRangeVM$BookState;", "book", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityBook;", "(Lcom/xh/module/taskrewardstu/modules/quality/net/QualityBook;)V", "getBook", "()Lcom/xh/module/taskrewardstu/modules/quality/net/QualityBook;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Success extends BookState {
            private final QualityBook book;

            public Success(QualityBook qualityBook) {
                super(null);
                Intrinsics.checkNotNullParameter(qualityBook, "book");
                this.book = qualityBook;
            }

            public static Success copy$default(Success success, QualityBook qualityBook, int i, Object obj) {
                if ((i & 1) != 0) {
                    qualityBook = success.book;
                }
                return success.copy(qualityBook);
            }

            public final QualityBook getBook() {
                return this.book;
            }

            public final Success copy(QualityBook book) {
                Intrinsics.checkNotNullParameter(book, "book");
                return new Success(book);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.book, ((Success) other).book);
            }

            public final QualityBook getBook() {
                return this.book;
            }

            public int hashCode() {
                return this.book.hashCode();
            }

            public String toString() {
                return "Success(book=" + this.book + ')';
            }
        }

        private BookState() {
        }

        public BookState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static void bind$default(QualityTaskSelectRangeVM qualityTaskSelectRangeVM, QualityTaskTypeEnum qualityTaskTypeEnum, QualityTaskRangeHelper.SelectRange selectRange, List list, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        qualityTaskSelectRangeVM.bind(qualityTaskTypeEnum, selectRange, list, function1);
    }

    private final void checkCanUse(QualityTaskRangeHelper.SelectRange range, Function0<Unit> can) {
        if (range.isSame(this.range)) {
            can.invoke();
        }
    }

    private final Map<String, Object> getReq(QualityTaskRangeHelper.SelectRange range, QualityTaskTypeEnum type) {
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("model", Integer.valueOf(type.getValue()));
        QualityTaskRangeHelper.Item range2 = range.getRange();
        linkedHashMap.put("scope", Integer.valueOf(range2 == null ? 0 : Integer.valueOf(range2.getIndex()).intValue()));
        Long childUserId = LibUserManager.INSTANCE.get().getChildUserId();
        linkedHashMap.put("studentId", Long.valueOf(childUserId == null ? 0L : childUserId.longValue()));
        if (range.isInClass()) {
            QualityTaskRangeHelper.Item grade = range.getGrade();
            String str = "";
            if (grade != null && (string = Integer.valueOf(grade.getIndex()).toString()) != null) {
                str = string;
            }
            linkedHashMap.put("grade", str);
            QualityTaskRangeHelper.Item semester = range.getSemester();
            linkedHashMap.put("semester", Integer.valueOf(semester != null ? Integer.valueOf(semester.getIndex()).intValue() : 0));
        }
        return linkedHashMap;
    }

    private final boolean isSupAll() {
        return QualityTaskTypeEnum.TASK_HAN_ZI_TING_XIE == this.type;
    }

    private final void loadData(final QualityTaskRangeHelper.SelectRange range) {
        Job job = this.lastJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.lastJob = null;
        CatalogModel catalogModel = this.catalogModel;
        QualityTaskTypeEnum qualityTaskTypeEnum = this.type;
        if (qualityTaskTypeEnum == null) {
            qualityTaskTypeEnum = QualityTaskTypeEnum.TASK_GU_SHI_TONG;
        }
        this.lastJob = ViewModelReqsKt.request$default(this, catalogModel.getQualityCatalog(getReq(range, qualityTaskTypeEnum), this.defSelect, this.supAll), null, new Function1<ViewModelReqBuilder<QualityBook>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityBook;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.viewmodels.QualityTaskSelectRangeVM$loadData$1$1", f = "QualityTaskSelectRangeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00691 extends SuspendLambda implements Function2<QualityBook, Continuation<? super Unit>, Object> {
                final QualityTaskRangeHelper.SelectRange $range;
                Object L$0;
                int label;
                final QualityTaskSelectRangeVM this$0;

                C00691(QualityTaskSelectRangeVM qualityTaskSelectRangeVM, QualityTaskRangeHelper.SelectRange selectRange, Continuation<? super C00691> continuation) {
                    super(2, continuation);
                    this.this$0 = qualityTaskSelectRangeVM;
                    this.$range = selectRange;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00691 c00691 = new C00691(this.this$0, this.$range, continuation);
                    c00691.L$0 = obj;
                    return c00691;
                }

                @Override
                public final Object invoke(QualityBook qualityBook, Continuation<? super Unit> continuation) {
                    return ((C00691) create(qualityBook, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    final QualityBook qualityBook = (QualityBook) this.L$0;
                    this.this$0.defSelect = null;
                    final QualityTaskSelectRangeVM qualityTaskSelectRangeVM = this.this$0;
                    qualityTaskSelectRangeVM.checkCanUse(this.$range, new Function0<Unit>() {
                        {
                            super(0);
                        }

                        @Override
                        public Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        public final void invoke2() {
                            qualityTaskSelectRangeVM.getBookStateLV().setValue(new BookState.Success(qualityBook));
                        }
                    });
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<QualityBook> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<QualityBook> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00691(QualityTaskSelectRangeVM.this, range, null));
                final QualityTaskSelectRangeVM qualityTaskSelectRangeVM = QualityTaskSelectRangeVM.this;
                viewModelReqBuilder.error(new Function1<Throwable, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(Throwable th) {
                        Intrinsics.checkNotNullParameter(th, "it");
                        qualityTaskSelectRangeVM.getBookStateLV().setValue(new BookState.Error("加载失败，点我重试"));
                    }
                });
            }
        }, 2, null);
    }

    public final void bind(QualityTaskTypeEnum typeVal, QualityTaskRangeHelper.SelectRange rangeVal, List<String> defSelectCatalog, Function1<? super String, Unit> error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (typeVal == null || !this.supportType.contains(typeVal)) {
            error.invoke("不支持的类型");
            return;
        }
        this.type = typeVal;
        this.supAll = isSupAll();
        this.defSelect = defSelectCatalog;
        QualityTaskRangeHelper.INSTANCE.loadDefRange(this, typeVal, rangeVal, new Function1<QualityTaskRangeHelper.SelectRange, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(QualityTaskRangeHelper.SelectRange selectRange) {
                invoke2(selectRange);
                return Unit.INSTANCE;
            }

            public final void invoke2(QualityTaskRangeHelper.SelectRange selectRange) {
                Intrinsics.checkNotNullParameter(selectRange, "it");
                QualityTaskSelectRangeVM.this.changeRange(selectRange);
            }
        });
    }

    public final void changeRange(QualityTaskRangeHelper.SelectRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.isSame(this.range)) {
            return;
        }
        this.range = range;
        this.rangeLV.setValue(range);
        this.bookStateLV.setValue(BookState.Clear.INSTANCE);
        loadData(range);
    }

    public final MutableLiveData<BookState> getBookStateLV() {
        return this.bookStateLV;
    }

    public final QualityTaskRangeHelper.SelectRange getRange() {
        return this.range;
    }

    public final MutableLiveData<QualityTaskRangeHelper.SelectRange> getRangeLV() {
        return this.rangeLV;
    }

    public final boolean getSupAll() {
        return this.supAll;
    }

    public final QualityTaskTypeEnum getType() {
        return this.type;
    }

    public final void retry() {
        QualityTaskRangeHelper.SelectRange selectRange = this.range;
        if (selectRange == null) {
            return;
        }
        loadData(selectRange);
    }

    public final void setSupAll(boolean z) {
        this.supAll = z;
    }

    public final void setType(QualityTaskTypeEnum qualityTaskTypeEnum) {
        this.type = qualityTaskTypeEnum;
    }
}
