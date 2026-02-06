package com.xh.module.taskrewardpar.modules.quality.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardpar.modules.quality.widget.QualityRangeSelectView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u00011B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020)J\b\u0010+\u001a\u00020'H\u0002J\u0018\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\bH\u0002J\b\u0010/\u001a\u00020'H\u0002J\b\u00100\u001a\u00020'H\u0002R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u0018\u0010\nR\u001b\u0010\u001a\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001b\u0010\u0010R\u001b\u0010\u001d\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b\u001e\u0010\nR\u001b\u0010 \u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b!\u0010\u0010R\u001b\u0010#\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b$\u0010\u0015¨\u00062"}, d2 = {"Lcom/xh/module/taskrewardpar/modules/quality/widget/QualityRangeSelectView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "gradeAdapter", "Lcom/xh/module/taskrewardpar/modules/quality/widget/QualityRangeSelectView$RadioAdapter;", "getGradeAdapter", "()Lcom/xh/module/taskrewardpar/modules/quality/widget/QualityRangeSelectView$RadioAdapter;", "gradeAdapter$delegate", "Lkotlin/Lazy;", "gradeRcv", "Landroidx/recyclerview/widget/RecyclerView;", "getGradeRcv", "()Landroidx/recyclerview/widget/RecyclerView;", "gradeRcv$delegate", "gradeView", "Landroid/view/View;", "getGradeView", "()Landroid/view/View;", "gradeView$delegate", "rangeAdapter", "getRangeAdapter", "rangeAdapter$delegate", "rangeRcv", "getRangeRcv", "rangeRcv$delegate", "semesterAdapter", "getSemesterAdapter", "semesterAdapter$delegate", "semesterRcv", "getSemesterRcv", "semesterRcv$delegate", "semesterView", "getSemesterView", "semesterView$delegate", "bindSelect", "", "result", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "getSelect", "initGrade", "initRadio", "rcv", "mAdapter", "initRange", "initSemester", "RadioAdapter", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityRangeSelectView extends LinearLayout {
    public Map<Integer, View> _$_findViewCache;

    private final Lazy gradeAdapter;

    private final Lazy gradeRcv;

    private final Lazy gradeView;

    private final Lazy rangeAdapter;

    private final Lazy rangeRcv;

    private final Lazy semesterAdapter;

    private final Lazy semesterRcv;

    private final Lazy semesterView;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0007J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0014J&\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0014J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0002R0\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardpar/modules/quality/widget/QualityRangeSelectView$RadioAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "onSelectChange", "Lkotlin/Function2;", "", "", "getOnSelectChange", "()Lkotlin/jvm/functions/Function2;", "setOnSelectChange", "(Lkotlin/jvm/functions/Function2;)V", "selectPosition", "changeSelect", "item", "position", "convert", "holder", "payloads", "", "", "getSelectItem", "updateSelect", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RadioAdapter extends BaseQuickAdapter<QualityTaskRangeHelper.Item, BaseViewHolder> {
        private Function2<? super Integer, ? super QualityTaskRangeHelper.Item, Unit> onSelectChange;
        private int selectPosition;

        public RadioAdapter() {
            super(R.layout.taskrewardstu_rcv_item_quality_select_range, null, 2, null);
            this.selectPosition = -1;
            setOnItemClickListener(new OnItemClickListener() {
                @Override
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    QualityRangeSelectView.RadioAdapter.m53_init_$lambda0(this.f$0, baseQuickAdapter, view, i);
                }
            });
        }

        private static final void m53_init_$lambda0(RadioAdapter radioAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            Intrinsics.checkNotNullParameter(radioAdapter, "this$0");
            Intrinsics.checkNotNullParameter(baseQuickAdapter, "$noName_0");
            Intrinsics.checkNotNullParameter(view, "$noName_1");
            radioAdapter.changeSelect(i);
        }

        private final void updateSelect(BaseViewHolder holder, QualityTaskRangeHelper.Item item) {
            holder.getView(R.id.tv_name).setSelected(holder.getBindingAdapterPosition() == this.selectPosition);
        }

        public final void changeSelect(int position) {
            int i = this.selectPosition;
            if (i == position) {
                return;
            }
            this.selectPosition = position;
            if (i != -1) {
                notifyItemChanged(i, "un-select");
            }
            notifyItemChanged(this.selectPosition, "select");
            Function2<? super Integer, ? super QualityTaskRangeHelper.Item, Unit> function2 = this.onSelectChange;
            if (function2 == null) {
                return;
            }
            function2.invoke(Integer.valueOf(position), getItemOrNull(position));
        }

        public final void changeSelect(QualityTaskRangeHelper.Item item) {
            changeSelect(getItemPosition(item));
        }

        @Override
        protected void convert(BaseViewHolder holder, QualityTaskRangeHelper.Item item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            holder.setText(R.id.tv_name, item.showName());
            updateSelect(holder, item);
        }

        protected void convert2(BaseViewHolder holder, QualityTaskRangeHelper.Item item, List<? extends Object> payloads) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            updateSelect(holder, item);
        }

        @Override
        public void convert(BaseViewHolder baseViewHolder, QualityTaskRangeHelper.Item item, List list) {
            convert2(baseViewHolder, item, (List<? extends Object>) list);
        }

        public final Function2<Integer, QualityTaskRangeHelper.Item, Unit> getOnSelectChange() {
            return this.onSelectChange;
        }

        public final QualityTaskRangeHelper.Item getSelectItem() {
            return getItemOrNull(this.selectPosition);
        }

        public final void setOnSelectChange(Function2<? super Integer, ? super QualityTaskRangeHelper.Item, Unit> function2) {
            this.onSelectChange = function2;
        }
    }

    public QualityRangeSelectView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public QualityRangeSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        View.inflate(context, R.layout.taskrewardstu_view_quality_select_range, this);
        this.rangeRcv = LazyKt.lazy(new Function0<RecyclerView>() {
            {
                super(0);
            }

            @Override
            public final RecyclerView invoke() {
                return (RecyclerView) this.this$0.findViewById(R.id.rcv_range);
            }
        });
        this.rangeAdapter = LazyKt.lazy(new Function0<RadioAdapter>() {
            @Override
            public final QualityRangeSelectView.RadioAdapter invoke() {
                return new QualityRangeSelectView.RadioAdapter();
            }
        });
        this.gradeView = LazyKt.lazy(new Function0<View>() {
            {
                super(0);
            }

            @Override
            public final View invoke() {
                return this.this$0.findViewById(R.id.ll_grade);
            }
        });
        this.gradeRcv = LazyKt.lazy(new Function0<RecyclerView>() {
            {
                super(0);
            }

            @Override
            public final RecyclerView invoke() {
                return (RecyclerView) this.this$0.findViewById(R.id.rcv_grade);
            }
        });
        this.gradeAdapter = LazyKt.lazy(new Function0<RadioAdapter>() {
            @Override
            public final QualityRangeSelectView.RadioAdapter invoke() {
                return new QualityRangeSelectView.RadioAdapter();
            }
        });
        this.semesterView = LazyKt.lazy(new Function0<View>() {
            {
                super(0);
            }

            @Override
            public final View invoke() {
                return this.this$0.findViewById(R.id.ll_semester);
            }
        });
        this.semesterRcv = LazyKt.lazy(new Function0<RecyclerView>() {
            {
                super(0);
            }

            @Override
            public final RecyclerView invoke() {
                return (RecyclerView) this.this$0.findViewById(R.id.rcv_semester);
            }
        });
        this.semesterAdapter = LazyKt.lazy(new Function0<RadioAdapter>() {
            @Override
            public final QualityRangeSelectView.RadioAdapter invoke() {
                return new QualityRangeSelectView.RadioAdapter();
            }
        });
        initRange();
        initGrade();
        initSemester();
    }

    public QualityRangeSelectView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final RadioAdapter getGradeAdapter() {
        return (RadioAdapter) this.gradeAdapter.getValue();
    }

    private final RecyclerView getGradeRcv() {
        Object value = this.gradeRcv.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-gradeRcv>(...)");
        return (RecyclerView) value;
    }

    private final View getGradeView() {
        Object value = this.gradeView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-gradeView>(...)");
        return (View) value;
    }

    private final RadioAdapter getRangeAdapter() {
        return (RadioAdapter) this.rangeAdapter.getValue();
    }

    private final RecyclerView getRangeRcv() {
        Object value = this.rangeRcv.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-rangeRcv>(...)");
        return (RecyclerView) value;
    }

    private final RadioAdapter getSemesterAdapter() {
        return (RadioAdapter) this.semesterAdapter.getValue();
    }

    private final RecyclerView getSemesterRcv() {
        Object value = this.semesterRcv.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-semesterRcv>(...)");
        return (RecyclerView) value;
    }

    private final View getSemesterView() {
        Object value = this.semesterView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-semesterView>(...)");
        return (View) value;
    }

    private final void initGrade() {
        getGradeAdapter().setList(QualityTaskRangeHelper.INSTANCE.getGradeList());
        initRadio(getGradeRcv(), getGradeAdapter());
    }

    private final void initRadio(RecyclerView rcv, RadioAdapter mAdapter) {
        rcv.setHasFixedSize(true);
        rcv.setAdapter(mAdapter);
        final int i = 4;
        rcv.setLayoutManager(new GridLayoutManager(getContext(), 4));
        final int iDp2px = CommonExtendKt.dp2px(Float.valueOf(16.0f));
        rcv.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                if (parent.getChildAdapterPosition(view) / i != 0) {
                    outRect.top = iDp2px;
                }
                outRect.left = iDp2px;
            }
        });
    }

    private final void initRange() {
        getRangeAdapter().setOnSelectChange(new Function2<Integer, QualityTaskRangeHelper.Item, Unit>() {
            {
                super(2);
            }

            @Override
            public Unit invoke(Integer num, QualityTaskRangeHelper.Item item) {
                invoke(num.intValue(), item);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, QualityTaskRangeHelper.Item item) {
                boolean zIsInClass = QualityTaskRangeHelper.INSTANCE.isInClass(item);
                ViewExtendKt.showOrInvisible(QualityRangeSelectView.this.getGradeView(), zIsInClass);
                ViewExtendKt.showOrInvisible(QualityRangeSelectView.this.getSemesterView(), zIsInClass);
            }
        });
        getRangeAdapter().setList(QualityTaskRangeHelper.INSTANCE.getRangeList());
        initRadio(getRangeRcv(), getRangeAdapter());
    }

    private final void initSemester() {
        getSemesterAdapter().setList(QualityTaskRangeHelper.INSTANCE.getSemesterList());
        initRadio(getSemesterRcv(), getSemesterAdapter());
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void bindSelect(QualityTaskRangeHelper.SelectRange result) {
        Intrinsics.checkNotNullParameter(result, "result");
        QualityTaskRangeHelper.Item range = result.getRange();
        if (range != null) {
            getRangeAdapter().changeSelect(range);
        }
        QualityTaskRangeHelper.Item grade = result.getGrade();
        if (grade != null) {
            getGradeAdapter().changeSelect(grade);
        }
        QualityTaskRangeHelper.Item semester = result.getSemester();
        if (semester == null) {
            return;
        }
        getSemesterAdapter().changeSelect(semester);
    }

    public final QualityTaskRangeHelper.SelectRange getSelect() {
        return new QualityTaskRangeHelper.SelectRange(getRangeAdapter().getSelectItem(), getGradeAdapter().getSelectItem(), getSemesterAdapter().getSelectItem());
    }
}
