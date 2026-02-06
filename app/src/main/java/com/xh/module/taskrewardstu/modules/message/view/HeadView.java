package com.xh.module.taskrewardstu.modules.message.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u0019\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001c\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/view/HeadView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "head", "Landroid/widget/RelativeLayout;", "getHead", "()Landroid/widget/RelativeLayout;", "head$delegate", "Lkotlin/Lazy;", "headDayChoose", "getHeadDayChoose", "headDayChoose$delegate", "img", "Landroid/widget/ImageView;", "getImg", "()Landroid/widget/ImageView;", "img$delegate", "tvDayChoose", "Lcom/xh/module/taskrewardstu/widget/FontAdjustTextView;", "getTvDayChoose", "()Lcom/xh/module/taskrewardstu/widget/FontAdjustTextView;", "tvDayChoose$delegate", "tv_evaluate", "getTv_evaluate", "tv_evaluate$delegate", "tv_evaluate_content", "getTv_evaluate_content", "tv_evaluate_content$delegate", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HeadView extends LinearLayout {
    public Map<Integer, View> _$_findViewCache;

    private final Lazy head;

    private final Lazy headDayChoose;

    private final Lazy img;

    private final Lazy tvDayChoose;

    private final Lazy tv_evaluate;

    private final Lazy tv_evaluate_content;

    public HeadView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.taskrewardstu_view_head, (ViewGroup) this, true);
        this.head = LazyKt.lazy(new Function0<RelativeLayout>() {
            {
                super(0);
            }

            @Override
            public final RelativeLayout invoke() {
                return (RelativeLayout) this.this$0.findViewById(R.id.head);
            }
        });
        this.tv_evaluate = LazyKt.lazy(new Function0<FontAdjustTextView>() {
            {
                super(0);
            }

            @Override
            public final FontAdjustTextView invoke() {
                return (FontAdjustTextView) this.this$0.findViewById(R.id.tv_evaluate);
            }
        });
        this.img = LazyKt.lazy(new Function0<ImageView>() {
            {
                super(0);
            }

            @Override
            public final ImageView invoke() {
                return (ImageView) this.this$0.findViewById(R.id.img);
            }
        });
        this.tv_evaluate_content = LazyKt.lazy(new Function0<FontAdjustTextView>() {
            {
                super(0);
            }

            @Override
            public final FontAdjustTextView invoke() {
                return (FontAdjustTextView) this.this$0.findViewById(R.id.tv_evaluate_content);
            }
        });
        this.headDayChoose = LazyKt.lazy(new Function0<RelativeLayout>() {
            {
                super(0);
            }

            @Override
            public final RelativeLayout invoke() {
                return (RelativeLayout) this.this$0.findViewById(R.id.headDayChoose);
            }
        });
        this.tvDayChoose = LazyKt.lazy(new Function0<FontAdjustTextView>() {
            {
                super(0);
            }

            @Override
            public final FontAdjustTextView invoke() {
                return (FontAdjustTextView) this.this$0.findViewById(R.id.tvDayChoose);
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

    public final RelativeLayout getHead() {
        Object value = this.head.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-head>(...)");
        return (RelativeLayout) value;
    }

    public final RelativeLayout getHeadDayChoose() {
        Object value = this.headDayChoose.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-headDayChoose>(...)");
        return (RelativeLayout) value;
    }

    public final ImageView getImg() {
        Object value = this.img.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-img>(...)");
        return (ImageView) value;
    }

    public final FontAdjustTextView getTvDayChoose() {
        Object value = this.tvDayChoose.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tvDayChoose>(...)");
        return (FontAdjustTextView) value;
    }

    public final FontAdjustTextView getTv_evaluate() {
        Object value = this.tv_evaluate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tv_evaluate>(...)");
        return (FontAdjustTextView) value;
    }

    public final FontAdjustTextView getTv_evaluate_content() {
        Object value = this.tv_evaluate_content.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tv_evaluate_content>(...)");
        return (FontAdjustTextView) value;
    }
}
