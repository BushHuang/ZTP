package com.xh.response.libcommon.widget;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drakeet.multitype.ItemViewDelegate;
import com.drakeet.multitype.MultiTypeAdapter;
import com.xh.response.libcommon.R;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.widget.itembinder.PopupChoiceItemBinder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001,B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001fH\u0002J\u0006\u0010!\u001a\u00020\u001fJ \u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020&H\u0002J*\u0010'\u001a\u00020\u001f2\b\u0010(\u001a\u0004\u0018\u00010\u00192\u0006\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020&H\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/xh/response/libcommon/widget/MultiChoicePopWindow;", "Landroid/widget/PopupWindow;", "context", "Landroid/content/Context;", "data", "", "Lcom/xh/response/libcommon/widget/MultiChoicePopWindow$Item;", "(Landroid/content/Context;Ljava/util/List;)V", "alpha", "", "getAlpha", "()F", "setAlpha", "(F)V", "callback", "Lcom/xh/response/libcommon/widget/CommonItemClickCallBack;", "getCallback", "()Lcom/xh/response/libcommon/widget/CommonItemClickCallBack;", "setCallback", "(Lcom/xh/response/libcommon/widget/CommonItemClickCallBack;)V", "getContext", "()Landroid/content/Context;", "getData", "()Ljava/util/List;", "mRootView", "Landroid/view/View;", "getMRootView", "()Landroid/view/View;", "setMRootView", "(Landroid/view/View;)V", "dismiss", "", "initData", "initView", "setBackgroundAlpha", "from", "to", "duration", "", "showAtLocation", "parent", "gravity", "x", "y", "Item", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class MultiChoicePopWindow extends PopupWindow {
    private float alpha;
    private CommonItemClickCallBack<Item> callback;
    private final Context context;
    private final List<Item> data;
    private View mRootView;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/xh/response/libcommon/widget/MultiChoicePopWindow$Item;", "", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Item {
        private final String name;

        public Item(String str) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.name = str;
        }

        public final String getName() {
            return this.name;
        }
    }

    public MultiChoicePopWindow(Context context, List<Item> list) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
        this.context = context;
        this.data = list;
        this.alpha = 0.75f;
    }

    private final void initData() {
        RecyclerView recyclerView;
        TextView textView;
        MultiTypeAdapter multiTypeAdapter = new MultiTypeAdapter(null, 0, null, 7, null);
        multiTypeAdapter.register(Item.class, (ItemViewDelegate) new PopupChoiceItemBinder(this.callback));
        multiTypeAdapter.setItems(this.data);
        View view = this.mRootView;
        RecyclerView recyclerView2 = view == null ? null : (RecyclerView) view.findViewById(R.id.rv_list);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(this.context));
        }
        View view2 = this.mRootView;
        RecyclerView recyclerView3 = view2 == null ? null : (RecyclerView) view2.findViewById(R.id.rv_list);
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(multiTypeAdapter);
        }
        View view3 = this.mRootView;
        ViewGroup.LayoutParams layoutParams = (view3 == null || (recyclerView = (RecyclerView) view3.findViewById(R.id.rv_list)) == null) ? null : recyclerView.getLayoutParams();
        if (this.data.size() > 5) {
            if (layoutParams != null) {
                layoutParams.height = this.context.getResources().getDimensionPixelOffset(R.dimen.dp_308);
            }
        } else if (layoutParams != null) {
            layoutParams.height = -2;
        }
        View view4 = this.mRootView;
        RecyclerView recyclerView4 = view4 != null ? (RecyclerView) view4.findViewById(R.id.rv_list) : null;
        if (recyclerView4 != null) {
            recyclerView4.setLayoutParams(layoutParams);
        }
        View view5 = this.mRootView;
        if (view5 == null || (textView = (TextView) view5.findViewById(R.id.tv_cancel)) == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(textView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view6) {
                invoke2(view6);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view6) {
                Intrinsics.checkNotNullParameter(view6, "it");
                MultiChoicePopWindow.this.dismiss();
            }
        });
    }

    private final void setBackgroundAlpha(float from, float to, int duration) {
        Context context = this.context;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        final Context context2 = this.context;
        final WindowManager.LayoutParams attributes = ((Activity) context2).getWindow().getAttributes();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(from, to);
        valueAnimatorOfFloat.setDuration(duration);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MultiChoicePopWindow.m285setBackgroundAlpha$lambda0(attributes, context2, valueAnimator);
            }
        });
        if (valueAnimatorOfFloat.isRunning()) {
            return;
        }
        valueAnimatorOfFloat.start();
    }

    private static final void m285setBackgroundAlpha$lambda0(WindowManager.LayoutParams layoutParams, Context context, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(context, "$activity");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        layoutParams.alpha = ((Float) animatedValue).floatValue();
        ((Activity) context).getWindow().setAttributes(layoutParams);
    }

    @Override
    public void dismiss() {
        setBackgroundAlpha(this.alpha, 1.0f, 200);
        super.dismiss();
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final CommonItemClickCallBack<Item> getCallback() {
        return this.callback;
    }

    public final Context getContext() {
        return this.context;
    }

    public final List<Item> getData() {
        return this.data;
    }

    protected final View getMRootView() {
        return this.mRootView;
    }

    public final void initView() {
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.libcommon_layout_popup_multi_choice, (ViewGroup) new FrameLayout(this.context), false);
        this.mRootView = viewInflate;
        if (viewInflate == null) {
            dismiss();
            return;
        }
        setAnimationStyle(R.style.libcommon_PopupAnimationDown);
        setWidth(-1);
        setHeight(-2);
        setContentView(this.mRootView);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        update();
        setAnimationStyle(R.style.libcommon_popupWindowBottom);
        initData();
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setCallback(CommonItemClickCallBack<Item> commonItemClickCallBack) {
        this.callback = commonItemClickCallBack;
    }

    protected final void setMRootView(View view) {
        this.mRootView = view;
    }

    @Override
    public void showAtLocation(View parent, int gravity, int x, int y) {
        if (this.data.size() <= 1) {
            return;
        }
        setBackgroundAlpha(1.0f, this.alpha, 200);
        super.showAtLocation(parent, gravity, x, y);
    }
}
