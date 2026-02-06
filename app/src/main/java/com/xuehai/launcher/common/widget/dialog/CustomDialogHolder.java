package com.xuehai.launcher.common.widget.dialog;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xuehai.launcher.common.R;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/common/widget/dialog/CustomDialogHolder;", "Lcom/xuehai/launcher/common/widget/dialog/DialogViewHolder;", "builder", "Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "(Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;)V", "curCountDownNum", "", "dialogCancelBtn", "Landroid/widget/TextView;", "dialogMessageTv", "dialogSplitLine", "Landroid/view/View;", "dialogSureBtn", "dialogTitleSplitLine", "dialogTitleTv", "mDialog", "Landroid/app/Dialog;", "positiveCountDownRunnable", "Ljava/lang/Runnable;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "dialog", "updatePositiveText", "countdown", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CustomDialogHolder extends DialogViewHolder {
    private int curCountDownNum;
    private TextView dialogCancelBtn;
    private TextView dialogMessageTv;
    private View dialogSplitLine;
    private TextView dialogSureBtn;
    private View dialogTitleSplitLine;
    private TextView dialogTitleTv;
    private Dialog mDialog;
    private final Runnable positiveCountDownRunnable;

    public CustomDialogHolder(final DialogProvider.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.positiveCountDownRunnable = new Runnable() {
            @Override
            public void run() {
                CustomDialogHolder customDialogHolder = this.this$0;
                customDialogHolder.curCountDownNum--;
                TextView textView = null;
                if (this.this$0.curCountDownNum > 0) {
                    CustomDialogHolder customDialogHolder2 = this.this$0;
                    customDialogHolder2.updatePositiveText(customDialogHolder2.curCountDownNum);
                    TextView textView2 = this.this$0.dialogSureBtn;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
                    } else {
                        textView = textView2;
                    }
                    textView.postDelayed(this, 1000L);
                    return;
                }
                Dialog dialog = this.this$0.mDialog;
                if (dialog != null) {
                    dialog.dismiss();
                }
                Function1<View, Unit> positiveListener = builder.getPositiveListener();
                if (positiveListener != null) {
                    TextView textView3 = this.this$0.dialogSureBtn;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
                    } else {
                        textView = textView3;
                    }
                    positiveListener.invoke(textView);
                }
            }
        };
    }

    private static final void m557onViewCreated$lambda8(Dialog dialog, CustomDialogHolder customDialogHolder, View view) {
        Intrinsics.checkNotNullParameter(customDialogHolder, "this$0");
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        view.removeCallbacks(customDialogHolder.positiveCountDownRunnable);
        Function1<View, Unit> positiveListener = customDialogHolder.getBuilder().getPositiveListener();
        if (positiveListener != null) {
            TextView textView = customDialogHolder.dialogSureBtn;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
                textView = null;
            }
            positiveListener.invoke(textView);
        }
    }

    private static final void m558onViewCreated$lambda9(Dialog dialog, CustomDialogHolder customDialogHolder, View view) {
        Intrinsics.checkNotNullParameter(customDialogHolder, "this$0");
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        Function1<View, Unit> negativeListener = customDialogHolder.getBuilder().getNegativeListener();
        if (negativeListener != null) {
            TextView textView = customDialogHolder.dialogCancelBtn;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogCancelBtn");
                textView = null;
            }
            negativeListener.invoke(textView);
        }
    }

    private final void updatePositiveText(int countdown) {
        TextView textView = this.dialogSureBtn;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
            textView = null;
        }
        Object tag = textView.getTag();
        String str = tag instanceof String ? (String) tag : null;
        if (str == null) {
            return;
        }
        TextView textView3 = this.dialogSureBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
        } else {
            textView2 = textView3;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s (%d)", Arrays.copyOf(new Object[]{str, Integer.valueOf(countdown)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        textView2.setText(str2);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.custom_dialog_frag, container, false);
        View viewFindViewById = viewInflate.findViewById(R.id.dialogTitleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.dialogTitleTv)");
        this.dialogTitleTv = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.dialogTitleSplitLine);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById<View>(R.id.dialogTitleSplitLine)");
        this.dialogTitleSplitLine = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.dialogMessageTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.dialogMessageTv)");
        this.dialogMessageTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.dialogSureBtn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.dialogSureBtn)");
        this.dialogSureBtn = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.dialogCancelBtn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "view.findViewById(R.id.dialogCancelBtn)");
        this.dialogCancelBtn = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.dialogSplitLine);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "view.findViewById(R.id.dialogSplitLine)");
        this.dialogSplitLine = viewFindViewById6;
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return viewInflate;
    }

    @Override
    public void onViewCreated(final Dialog dialog) {
        Unit unit;
        Unit unit2;
        Unit unit3;
        this.mDialog = dialog;
        CharSequence message = getBuilder().getMessage();
        TextView textView = null;
        if (message != null) {
            TextView textView2 = this.dialogMessageTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogMessageTv");
                textView2 = null;
            }
            textView2.setGravity(getBuilder().getMessageGravity());
            TextView textView3 = this.dialogMessageTv;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogMessageTv");
                textView3 = null;
            }
            textView3.setText(message);
        }
        String title = getBuilder().getTitle();
        if (title != null) {
            TextView textView4 = this.dialogTitleTv;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogTitleTv");
                textView4 = null;
            }
            textView4.setVisibility(0);
            View view = this.dialogTitleSplitLine;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogTitleSplitLine");
                view = null;
            }
            view.setVisibility(0);
            TextView textView5 = this.dialogTitleTv;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogTitleTv");
                textView5 = null;
            }
            textView5.setText(title);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            TextView textView6 = this.dialogTitleTv;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogTitleTv");
                textView6 = null;
            }
            textView6.setVisibility(8);
            View view2 = this.dialogTitleSplitLine;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogTitleSplitLine");
                view2 = null;
            }
            view2.setVisibility(8);
        }
        View view3 = this.dialogSplitLine;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogSplitLine");
            view3 = null;
        }
        view3.setVisibility(0);
        String negative = getBuilder().getNegative();
        if (negative != null) {
            TextView textView7 = this.dialogCancelBtn;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogCancelBtn");
                textView7 = null;
            }
            textView7.setVisibility(0);
            TextView textView8 = this.dialogCancelBtn;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogCancelBtn");
                textView8 = null;
            }
            textView8.setText(negative);
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            TextView textView9 = this.dialogCancelBtn;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogCancelBtn");
                textView9 = null;
            }
            textView9.setVisibility(8);
            View view4 = this.dialogSplitLine;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogSplitLine");
                view4 = null;
            }
            view4.setVisibility(8);
        }
        String positive = getBuilder().getPositive();
        if (positive != null) {
            TextView textView10 = this.dialogSureBtn;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
                textView10 = null;
            }
            textView10.setVisibility(0);
            TextView textView11 = this.dialogSureBtn;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
                textView11 = null;
            }
            textView11.setText(positive);
            TextView textView12 = this.dialogSureBtn;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
                textView12 = null;
            }
            textView12.setTag(positive);
            unit3 = Unit.INSTANCE;
        } else {
            unit3 = null;
        }
        if (unit3 == null) {
            TextView textView13 = this.dialogSureBtn;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
                textView13 = null;
            }
            textView13.setVisibility(8);
            View view5 = this.dialogSplitLine;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogSplitLine");
                view5 = null;
            }
            view5.setVisibility(8);
        }
        Integer positiveCountDownStartNum = getBuilder().getPositiveCountDownStartNum();
        if (positiveCountDownStartNum != null) {
            int iIntValue = positiveCountDownStartNum.intValue();
            this.curCountDownNum = iIntValue;
            updatePositiveText(iIntValue);
            TextView textView14 = this.dialogSureBtn;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
                textView14 = null;
            }
            textView14.postDelayed(this.positiveCountDownRunnable, 1000L);
        }
        TextView textView15 = this.dialogSureBtn;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogSureBtn");
            textView15 = null;
        }
        textView15.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view6) {
                CustomDialogHolder.m557onViewCreated$lambda8(dialog, this, view6);
            }
        });
        TextView textView16 = this.dialogCancelBtn;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogCancelBtn");
        } else {
            textView = textView16;
        }
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view6) {
                CustomDialogHolder.m558onViewCreated$lambda9(dialog, this, view6);
            }
        });
    }
}
