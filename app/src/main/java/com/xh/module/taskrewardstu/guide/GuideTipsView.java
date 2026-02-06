package com.xh.module.taskrewardstu.guide;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%J\u000e\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020)R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001b\u0010\u0014R\u001b\u0010\u001d\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001e\u0010\u0014R\u001b\u0010 \u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b!\u0010\u0014¨\u0006*"}, d2 = {"Lcom/xh/module/taskrewardstu/guide/GuideTipsView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onOkClickListener", "Lkotlin/Function0;", "", "getOnOkClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnOkClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onSkipClickListener", "getOnSkipClickListener", "setOnSkipClickListener", "tvCurProgress", "Landroid/widget/TextView;", "getTvCurProgress", "()Landroid/widget/TextView;", "tvCurProgress$delegate", "Lkotlin/Lazy;", "tvOk", "getTvOk", "tvOk$delegate", "tvSkip", "getTvSkip", "tvSkip$delegate", "tvTips", "getTvTips", "tvTips$delegate", "tvTotalProgress", "getTvTotalProgress", "tvTotalProgress$delegate", "updateProgress", "curProgress", "", "totalProgress", "updateTips", "tips", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GuideTipsView extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    private Function0<Unit> onOkClickListener;
    private Function0<Unit> onSkipClickListener;

    private final Lazy tvCurProgress;

    private final Lazy tvOk;

    private final Lazy tvSkip;

    private final Lazy tvTips;

    private final Lazy tvTotalProgress;

    public GuideTipsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.tvTips = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvTips);
            }
        });
        this.tvOk = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvOk);
            }
        });
        this.tvSkip = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvSkip);
            }
        });
        this.tvCurProgress = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvCurProgress);
            }
        });
        this.tvTotalProgress = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvTotalProgress);
            }
        });
        LayoutInflater.from(context).inflate(R.layout.taskrewardstu_view_guide_bg, (ViewGroup) this, true);
        ViewExtendKt.shakeClick(getTvOk(), new Function1<View, Unit>() {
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
                Function0<Unit> onOkClickListener = GuideTipsView.this.getOnOkClickListener();
                if (onOkClickListener == null) {
                    return;
                }
                onOkClickListener.invoke();
            }
        });
        ViewExtendKt.shakeClick(getTvSkip(), new Function1<View, Unit>() {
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
                Function0<Unit> onSkipClickListener = GuideTipsView.this.getOnSkipClickListener();
                if (onSkipClickListener == null) {
                    return;
                }
                onSkipClickListener.invoke();
            }
        });
    }

    private final TextView getTvCurProgress() {
        Object value = this.tvCurProgress.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tvCurProgress>(...)");
        return (TextView) value;
    }

    private final TextView getTvOk() {
        Object value = this.tvOk.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tvOk>(...)");
        return (TextView) value;
    }

    private final TextView getTvSkip() {
        Object value = this.tvSkip.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tvSkip>(...)");
        return (TextView) value;
    }

    private final TextView getTvTips() {
        Object value = this.tvTips.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tvTips>(...)");
        return (TextView) value;
    }

    private final TextView getTvTotalProgress() {
        Object value = this.tvTotalProgress.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tvTotalProgress>(...)");
        return (TextView) value;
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

    public final Function0<Unit> getOnOkClickListener() {
        return this.onOkClickListener;
    }

    public final Function0<Unit> getOnSkipClickListener() {
        return this.onSkipClickListener;
    }

    public final void setOnOkClickListener(Function0<Unit> function0) {
        this.onOkClickListener = function0;
    }

    public final void setOnSkipClickListener(Function0<Unit> function0) {
        this.onSkipClickListener = function0;
    }

    public final void updateProgress(int curProgress, int totalProgress) {
        getTvCurProgress().setText(String.valueOf(curProgress));
        getTvTotalProgress().setText(String.valueOf(totalProgress));
    }

    public final void updateTips(String tips) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        getTvTips().setText(tips);
    }
}
