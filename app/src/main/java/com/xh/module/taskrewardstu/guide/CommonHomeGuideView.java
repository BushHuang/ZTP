package com.xh.module.taskrewardstu.guide;

import android.content.Context;
import android.view.View;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\r"}, d2 = {"Lcom/xh/module/taskrewardstu/guide/CommonHomeGuideView;", "Lcom/xh/module/taskrewardstu/guide/GuideView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mock1", "Landroid/view/View;", "mock2", "mock3", "mock4", "mock5", "mock6", "mock7", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CommonHomeGuideView extends GuideView {
    public Map<Integer, View> _$_findViewCache;

    public CommonHomeGuideView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        addView(mock1(context));
        addView(mock2(context));
        addView(mock3(context));
        addView(mock4(context));
        addView(mock5(context));
        addView(mock6(context));
        addView(mock7(context));
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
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

    public final View mock1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_view_home_guide, null);
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) viewInflate.findViewById(R.id.tv_start), new Function1<View, Unit>() {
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
                this.this$0.next();
            }
        });
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) viewInflate.findViewById(R.id.tv_skip), new Function1<View, Unit>() {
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
                this.this$0.dismiss();
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…          }\n            }");
        return viewInflate;
    }

    public final View mock2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_view_guide_home_task_1, null);
        GuideTipsView guideTipsView = (GuideTipsView) viewInflate.findViewById(R.id.guideTipsView);
        guideTipsView.updateTips("滑动选择日期，点击后查看当日的任务清单");
        guideTipsView.updateProgress(1, 5);
        guideTipsView.setOnOkClickListener(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.next();
            }
        });
        guideTipsView.setOnSkipClickListener(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.dismiss();
            }
        });
        ViewExtendKt.gone(viewInflate);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…     gone()\n            }");
        return viewInflate;
    }

    public final View mock3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_view_guide_home_task_2, null);
        GuideTipsView guideTipsView = (GuideTipsView) viewInflate.findViewById(R.id.guideTipsView);
        guideTipsView.updateTips("这里查看每天的任务事项和家庭留言，完成任务记得勾选完成哦，爸爸妈妈确认后就可以获得星星啦");
        guideTipsView.updateProgress(2, 5);
        guideTipsView.setOnOkClickListener(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.next();
            }
        });
        guideTipsView.setOnSkipClickListener(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.dismiss();
            }
        });
        ViewExtendKt.gone(viewInflate);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…     gone()\n            }");
        return viewInflate;
    }

    public final View mock4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_view_guide_home_task_3, null);
        GuideTipsView guideTipsView = (GuideTipsView) viewInflate.findViewById(R.id.guideTipsView);
        guideTipsView.updateTips("点击这里布置任务事项，也可以给爸爸妈妈进行留言");
        guideTipsView.updateProgress(3, 5);
        guideTipsView.setOnOkClickListener(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.next();
            }
        });
        guideTipsView.setOnSkipClickListener(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.dismiss();
            }
        });
        ViewExtendKt.gone(viewInflate);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…     gone()\n            }");
        return viewInflate;
    }

    public final View mock5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_view_guide_home_task_4, null);
        GuideTipsView guideTipsView = (GuideTipsView) viewInflate.findViewById(R.id.guideTipsView);
        guideTipsView.updateTips("这里是你获得的星星哦，点击后可以进行奖品兑换哦");
        guideTipsView.updateProgress(4, 5);
        guideTipsView.setOnOkClickListener(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.next();
            }
        });
        guideTipsView.setOnSkipClickListener(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.dismiss();
            }
        });
        ViewExtendKt.gone(viewInflate);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…     gone()\n            }");
        return viewInflate;
    }

    public final View mock6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_view_guide_home_task_5, null);
        GuideTipsView guideTipsView = (GuideTipsView) viewInflate.findViewById(R.id.guideTipsView);
        guideTipsView.updateTips("长按任务并拖动至屏幕底部可以专注任务哦");
        guideTipsView.updateProgress(5, 5);
        guideTipsView.setOnOkClickListener(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.next();
            }
        });
        guideTipsView.setOnSkipClickListener(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.dismiss();
            }
        });
        ViewExtendKt.gone(viewInflate);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…     gone()\n            }");
        return viewInflate;
    }

    public final View mock7(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_view_home_guide_end, null);
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) viewInflate.findViewById(R.id.tv_end), new Function1<View, Unit>() {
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
                this.this$0.dismiss();
            }
        });
        ViewExtendKt.gone(viewInflate);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…     gone()\n            }");
        return viewInflate;
    }
}
