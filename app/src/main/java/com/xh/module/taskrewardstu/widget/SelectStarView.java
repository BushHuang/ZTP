package com.xh.module.taskrewardstu.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.xh.module.taskrewardstu.R;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR7\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/SelectStarView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "callBack", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "type", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "ll_one", "ll_three", "ll_two", "ll_zero", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SelectStarView extends LinearLayout {
    public Map<Integer, View> _$_findViewCache;
    private Function1<? super Integer, Unit> callBack;
    private LinearLayout ll_one;
    private LinearLayout ll_three;
    private LinearLayout ll_two;
    private LinearLayout ll_zero;

    public SelectStarView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public SelectStarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public SelectStarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.taskrewardstu_view_select_star, this);
        View viewFindViewById = findViewById(R.id.ll_zero);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.ll_zero)");
        this.ll_zero = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ll_one);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.ll_one)");
        this.ll_one = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ll_two);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.ll_two)");
        this.ll_two = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ll_three);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.ll_three)");
        this.ll_three = (LinearLayout) viewFindViewById4;
        ViewExtendKt.shakeClickNoMsg(this.ll_zero, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Function1<Integer, Unit> callBack = SelectStarView.this.getCallBack();
                if (callBack == null) {
                    return;
                }
                callBack.invoke(0);
            }
        });
        ViewExtendKt.shakeClickNoMsg(this.ll_one, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Function1<Integer, Unit> callBack = SelectStarView.this.getCallBack();
                if (callBack == null) {
                    return;
                }
                callBack.invoke(1);
            }
        });
        ViewExtendKt.shakeClickNoMsg(this.ll_two, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Function1<Integer, Unit> callBack = SelectStarView.this.getCallBack();
                if (callBack == null) {
                    return;
                }
                callBack.invoke(2);
            }
        });
        ViewExtendKt.shakeClickNoMsg(this.ll_three, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                Function1<Integer, Unit> callBack = SelectStarView.this.getCallBack();
                if (callBack == null) {
                    return;
                }
                callBack.invoke(3);
            }
        });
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

    public final Function1<Integer, Unit> getCallBack() {
        return this.callBack;
    }

    public final void setCallBack(Function1<? super Integer, Unit> function1) {
        this.callBack = function1;
    }
}
