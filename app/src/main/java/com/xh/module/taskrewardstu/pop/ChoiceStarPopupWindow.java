package com.xh.module.taskrewardstu.pop;

import android.content.Context;
import android.view.View;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.pop.BasePopupWindow;
import com.xh.module.taskrewardstu.widget.SelectStarView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xh/module/taskrewardstu/pop/ChoiceStarPopupWindow;", "Lcom/xh/module/taskrewardstu/base/pop/BasePopupWindow;", "context", "Landroid/content/Context;", "callback", "Lkotlin/Function1;", "", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "onPopupWindowViewCreated", "contentView", "Landroid/view/View;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChoiceStarPopupWindow extends BasePopupWindow {

    public static final Companion INSTANCE = new Companion(null);
    private final Function1<Integer, Unit> callback;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¨\u0006\u000b"}, d2 = {"Lcom/xh/module/taskrewardstu/pop/ChoiceStarPopupWindow$Companion;", "", "()V", "of", "Lcom/xh/module/taskrewardstu/pop/ChoiceStarPopupWindow;", "context", "Landroid/content/Context;", "callback", "Lkotlin/Function1;", "", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ChoiceStarPopupWindow of(Context context, Function1<? super Integer, Unit> callback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return new ChoiceStarPopupWindow(context, callback);
        }
    }

    public ChoiceStarPopupWindow(Context context, Function1<? super Integer, Unit> function1) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "callback");
        this.callback = function1;
        setMLayoutId(R.layout.taskrewardstu_pop_choice_star);
    }

    @JvmStatic
    public static final ChoiceStarPopupWindow of(Context context, Function1<? super Integer, Unit> function1) {
        return INSTANCE.of(context, function1);
    }

    @Override
    public void onPopupWindowViewCreated(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.onPopupWindowViewCreated(contentView);
        View viewFindViewById = contentView.findViewById(R.id.ssvSelectStar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "contentView.findViewById(R.id.ssvSelectStar)");
        ((SelectStarView) viewFindViewById).setCallBack(new Function1<Integer, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                ChoiceStarPopupWindow.this.callback.invoke(Integer.valueOf(i));
                ChoiceStarPopupWindow.this.dismiss();
            }
        });
    }
}
