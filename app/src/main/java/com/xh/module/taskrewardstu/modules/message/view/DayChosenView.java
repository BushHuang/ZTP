package com.xh.module.taskrewardstu.modules.message.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.response.ext.LocalDateExtKt;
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
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0012\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/view/DayChosenView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "lookupCallback", "Lkotlin/Function0;", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "curTime", "Lorg/joda/time/LocalDate;", "tvContent", "Landroid/widget/TextView;", "getTvContent", "()Landroid/widget/TextView;", "tvContent$delegate", "Lkotlin/Lazy;", "updateCurTime", "updateData", "count", "", "updateView", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DayChosenView extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    private LocalDate curTime;
    private final Function0<Unit> lookupCallback;

    private final Lazy tvContent;

    public DayChosenView(Context context, Function0<Unit> function0) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "lookupCallback");
        this._$_findViewCache = new LinkedHashMap();
        this.lookupCallback = function0;
        LayoutInflater.from(context).inflate(R.layout.taskrewardstu_item_message_day_chosen, (ViewGroup) this, true);
        DayChosenView dayChosenView = this;
        ViewExtendKt.shakeClickNoMsg(dayChosenView, new Function1<View, Unit>() {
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
                DayChosenView.this.lookupCallback.invoke();
            }
        });
        ViewExtendKt.gone(dayChosenView);
        this.tvContent = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tvContent);
            }
        });
    }

    private final TextView getTvContent() {
        Object value = this.tvContent.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tvContent>(...)");
        return (TextView) value;
    }

    private final void updateView(long count) {
        LocalDate localDate = this.curTime;
        if (localDate == null || count == 0) {
            ViewExtendKt.gone(this);
        } else {
            ViewExtendKt.show(this, LocalDateExtKt.isEqualNow(localDate));
        }
    }

    static void updateView$default(DayChosenView dayChosenView, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        dayChosenView.updateView(j);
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

    public final void updateCurTime(LocalDate curTime) {
        Intrinsics.checkNotNullParameter(curTime, "curTime");
        this.curTime = curTime;
        updateView$default(this, 0L, 1, null);
    }

    public final void updateData(long count) {
        getTvContent().setText("名师精选，日有所得 " + count + " 项");
        updateView(count);
    }
}
