package com.xh.module.taskrewardstu.guide;

import android.content.Context;
import android.view.View;
import com.xh.module.taskrewardstu.R;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/guide/CommonTaskGuideView;", "Lcom/xh/module/taskrewardstu/guide/GuideView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mock1", "Landroid/view/View;", "mock2", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CommonTaskGuideView extends GuideView {
    public Map<Integer, View> _$_findViewCache;

    public CommonTaskGuideView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        addView(mock1(context));
        addView(mock2(context));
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
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_view_guide_common_task_1, null);
        GuideTipsView guideTipsView = (GuideTipsView) viewInflate.findViewById(R.id.guideTipsView);
        guideTipsView.updateTips("经常使用的任务可以添加至『常用任务』");
        guideTipsView.updateProgress(1, 2);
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
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…          }\n            }");
        return viewInflate;
    }

    public final View mock2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.taskrewardstu_view_guide_common_task_2, null);
        GuideTipsView guideTipsView = (GuideTipsView) viewInflate.findViewById(R.id.guideTipsView);
        guideTipsView.updateTips("点击这里可以添加常用的任务哦");
        guideTipsView.updateProgress(2, 2);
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
}
