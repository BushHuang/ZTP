package com.xuehai.launcher.common.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.xuehai.launcher.common.R;
import com.xuehai.launcher.common.widget.ValueSelectView;
import com.zaze.utils.ZOnClickHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u001c\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0!J\u0012\u0010\"\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010$H\u0014R$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/xuehai/launcher/common/widget/ChooseValueDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "canCancel", "", "(Landroid/content/Context;Z)V", "(Landroid/content/Context;)V", "value", "getCanCancel", "()Z", "setCanCancel", "(Z)V", "chooseValueCancelTv", "Landroid/widget/TextView;", "chooseValueSureTv", "chooseValueTitleTv", "choseIndex", "", "onValueChoseListener", "Lcom/xuehai/launcher/common/widget/ValueSelectView$OnValueChangedListener;", "getOnValueChoseListener", "()Lcom/xuehai/launcher/common/widget/ValueSelectView$OnValueChangedListener;", "setOnValueChoseListener", "(Lcom/xuehai/launcher/common/widget/ValueSelectView$OnValueChangedListener;)V", "title", "", "valueSelectView", "Lcom/xuehai/launcher/common/widget/ValueSelectView;", "values", "", "initData", "", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChooseValueDialog extends Dialog {
    private boolean canCancel;
    private TextView chooseValueCancelTv;
    private TextView chooseValueSureTv;
    private TextView chooseValueTitleTv;
    private int choseIndex;
    private ValueSelectView.OnValueChangedListener onValueChoseListener;
    private String title;
    private ValueSelectView valueSelectView;
    private List<String> values;

    public ChooseValueDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.canCancel = true;
    }

    public ChooseValueDialog(Context context, boolean z) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setCanCancel(z);
    }

    private static final void m547onCreate$lambda1(ChooseValueDialog chooseValueDialog, View view) {
        Intrinsics.checkNotNullParameter(chooseValueDialog, "this$0");
        chooseValueDialog.dismiss();
    }

    private static final void m548onCreate$lambda2(ChooseValueDialog chooseValueDialog, View view) {
        Intrinsics.checkNotNullParameter(chooseValueDialog, "this$0");
        ValueSelectView.OnValueChangedListener onValueChangedListener = chooseValueDialog.onValueChoseListener;
        if (onValueChangedListener != null) {
            ValueSelectView valueSelectView = chooseValueDialog.valueSelectView;
            if (valueSelectView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueSelectView");
                valueSelectView = null;
            }
            onValueChangedListener.onValueChanged(valueSelectView.getValue(chooseValueDialog.choseIndex), chooseValueDialog.choseIndex);
        }
        chooseValueDialog.dismiss();
    }

    public final boolean getCanCancel() {
        return this.canCancel;
    }

    public final ValueSelectView.OnValueChangedListener getOnValueChoseListener() {
        return this.onValueChoseListener;
    }

    public final void initData(String title, Collection<String> values) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(values, "values");
        this.title = title;
        this.values = new ArrayList(values);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        TextView textView = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.dialog_choose_value, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.choose_value_title_tv);
        if (viewFindViewById == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.chooseValueTitleTv = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.choose_value_sure_tv);
        if (viewFindViewById2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.chooseValueSureTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.choose_value_cancel_tv);
        if (viewFindViewById3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.chooseValueCancelTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.choose_value_content_view);
        if (viewFindViewById4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.widget.ValueSelectView");
        }
        this.valueSelectView = (ValueSelectView) viewFindViewById4;
        TextView textView2 = this.chooseValueCancelTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseValueCancelTv");
            textView2 = null;
        }
        ZOnClickHelper.setOnClickListener(textView2, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ChooseValueDialog.m547onCreate$lambda1(this.f$0, view);
            }
        });
        TextView textView3 = this.chooseValueSureTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseValueSureTv");
            textView3 = null;
        }
        ZOnClickHelper.setOnClickListener(textView3, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ChooseValueDialog.m548onCreate$lambda2(this.f$0, view);
            }
        });
        TextView textView4 = this.chooseValueTitleTv;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseValueTitleTv");
            textView4 = null;
        }
        textView4.setText(this.title);
        List<String> list = this.values;
        if (list != null) {
            ValueSelectView valueSelectView = this.valueSelectView;
            if (valueSelectView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueSelectView");
                valueSelectView = null;
            }
            valueSelectView.setValues(new ArrayList(list));
        }
        ValueSelectView valueSelectView2 = this.valueSelectView;
        if (valueSelectView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueSelectView");
            valueSelectView2 = null;
        }
        valueSelectView2.setOnValueChangedListener(new ValueSelectView.OnValueChangedListener() {
            @Override
            public void onValueChanged(String value, int index) {
                Intrinsics.checkNotNullParameter(value, "value");
                ChooseValueDialog.this.choseIndex = index;
            }
        });
        if (this.canCancel) {
            TextView textView5 = this.chooseValueCancelTv;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseValueCancelTv");
            } else {
                textView = textView5;
            }
            textView.setVisibility(0);
            setCancelable(true);
        } else {
            TextView textView6 = this.chooseValueCancelTv;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseValueCancelTv");
            } else {
                textView = textView6;
            }
            textView.setVisibility(4);
            setCancelable(false);
        }
        setContentView(viewInflate);
    }

    public final void setCanCancel(boolean z) {
        this.canCancel = z;
        if (z) {
            TextView textView = this.chooseValueCancelTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseValueCancelTv");
                textView = null;
            }
            textView.setVisibility(0);
            setCancelable(true);
        }
    }

    public final void setOnValueChoseListener(ValueSelectView.OnValueChangedListener onValueChangedListener) {
        this.onValueChoseListener = onValueChangedListener;
    }
}
