package com.xh.module.taskrewardstu.modules.taskwards;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.focus.FocusActivity;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.widget.BottomView;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\u001e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0004R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/FocusDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "bv_bottom", "Lcom/xh/module/taskrewardstu/widget/BottomView;", "layout", "Landroid/widget/RelativeLayout;", "mContext", "getMContext", "()Landroid/content/Context;", "setMContext", "tv_name", "Lcom/xh/module/taskrewardstu/widget/FontAdjustTextView;", "tv_start", "tv_time", "dismiss", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setParams", "name", "", "time", "", "taskId", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FocusDialog extends Dialog {
    private BottomView bv_bottom;
    private RelativeLayout layout;
    private Context mContext;
    private FontAdjustTextView tv_name;
    private FontAdjustTextView tv_start;
    private FontAdjustTextView tv_time;

    public FocusDialog(Context context) {
        super(context, R.style.TaskRewardStu_Dialog_Activity);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
    }

    private static final void m156setParams$lambda0(FocusDialog focusDialog) {
        Intrinsics.checkNotNullParameter(focusDialog, "this$0");
        RelativeLayout relativeLayout = focusDialog.layout;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            relativeLayout = null;
        }
        ViewExtendKt.visible(relativeLayout);
    }

    @Override
    public void dismiss() {
        RelativeLayout relativeLayout = this.layout;
        BottomView bottomView = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            relativeLayout = null;
        }
        ViewExtendKt.gone(relativeLayout);
        BottomView bottomView2 = this.bv_bottom;
        if (bottomView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bv_bottom");
        } else {
            bottomView = bottomView2;
        }
        ViewExtendKt.visible(bottomView);
        super.dismiss();
    }

    public final Context getMContext() {
        return this.mContext;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        WindowManager windowManager;
        Display defaultDisplay;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.taskrewardstu_dialog_focus);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        Window window2 = getWindow();
        Integer numValueOf = null;
        WindowManager.LayoutParams attributes = window2 == null ? null : window2.getAttributes();
        if (attributes != null) {
            Window window3 = getWindow();
            if (window3 != null && (windowManager = window3.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                numValueOf = Integer.valueOf(defaultDisplay.getWidth());
            }
            attributes.width = numValueOf.intValue();
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setAttributes(attributes);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setWindowAnimations(R.style.TaskRewardStu_AnimBottomInOut_Slow);
        }
        View viewFindViewById = findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.tv_name)");
        this.tv_name = (FontAdjustTextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tv_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.tv_time)");
        this.tv_time = (FontAdjustTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tv_start);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.tv_start)");
        this.tv_start = (FontAdjustTextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.bv_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.bv_bottom)");
        this.bv_bottom = (BottomView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.layout)");
        this.layout = (RelativeLayout) viewFindViewById5;
        ViewExtendKt.shakeClickNoMsg(findViewById(R.id.iv_close), new Function1<View, Unit>() {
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
                FocusDialog.this.dismiss();
            }
        });
    }

    public final void setMContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.mContext = context;
    }

    public final void setParams(final String name, final long time, final String taskId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        FontAdjustTextView fontAdjustTextView = this.tv_name;
        BottomView bottomView = null;
        if (fontAdjustTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_name");
            fontAdjustTextView = null;
        }
        fontAdjustTextView.setText(name);
        FontAdjustTextView fontAdjustTextView2 = this.tv_time;
        if (fontAdjustTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_time");
            fontAdjustTextView2 = null;
        }
        fontAdjustTextView2.setText((time / TimeUtils.INSTANCE.getMIN()) + "分钟");
        FontAdjustTextView fontAdjustTextView3 = this.tv_start;
        if (fontAdjustTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_start");
            fontAdjustTextView3 = null;
        }
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView3, new Function1<View, Unit>() {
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
                FocusDialog.this.dismiss();
                Intent intent = new Intent(FocusDialog.this.getContext(), (Class<?>) FocusActivity.class);
                intent.putExtra("PARAMS_TIME", time);
                intent.putExtra("PARAMS_TITLE", name);
                intent.putExtra("PARAMS_ID", taskId);
                FocusDialog.this.getContext().startActivity(intent);
            }
        });
        BottomView bottomView2 = this.bv_bottom;
        if (bottomView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bv_bottom");
            bottomView2 = null;
        }
        bottomView2.animToDismiss(this.mContext.getResources().getDimensionPixelOffset(R.dimen.dp_330));
        BottomView bottomView3 = this.bv_bottom;
        if (bottomView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bv_bottom");
        } else {
            bottomView = bottomView3;
        }
        bottomView.postDelayed(new Runnable() {
            @Override
            public final void run() {
                FocusDialog.m156setParams$lambda0(this.f$0);
            }
        }, 350L);
    }
}
