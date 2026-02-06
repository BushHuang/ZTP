package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.widget.FontTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0005H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u000bH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\b\u0010\u0012\u001a\u00020\u000eH\u0014J\b\u0010\u0013\u001a\u00020\u000eH\u0014J\u0012\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u000eH\u0014J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000bH\u0004J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\tH\u0004J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\tH\u0004J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\tH\u0004J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\tH\u0004J\b\u0010\"\u001a\u00020\u000eH\u0002¨\u0006#"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/BaseDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "style", "", "(Landroid/content/Context;I)V", "getContentResId", "getTitle", "", "hideBottomBtn", "", "hideTopLine", "initListener", "", "initView", "newLayout", "onBack", "onCancelClick", "onConfirmClick", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onLeftClick", "setBackEnable", "enable", "setConfirmText", "string", "setContentText", "content", "setDialogTitle", "title", "setLeft", "left", "setViews", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class BaseDialog extends Dialog {
    public BaseDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public BaseDialog(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? R.style.TaskRewardStu_Dialog_Activity : i);
    }

    private static final void m196initListener$lambda0(BaseDialog baseDialog, View view) {
        Intrinsics.checkNotNullParameter(baseDialog, "this$0");
        baseDialog.onCancelClick();
    }

    private static final void m197initListener$lambda1(BaseDialog baseDialog, View view) {
        Intrinsics.checkNotNullParameter(baseDialog, "this$0");
        baseDialog.onConfirmClick();
    }

    private static final void m198initListener$lambda2(BaseDialog baseDialog, View view) {
        Intrinsics.checkNotNullParameter(baseDialog, "this$0");
        baseDialog.onBack();
    }

    private static final void m199initListener$lambda3(BaseDialog baseDialog, View view) {
        Intrinsics.checkNotNullParameter(baseDialog, "this$0");
        baseDialog.onLeftClick();
    }

    private final void setViews() {
        String title = getTitle();
        if (title.length() == 0) {
            ((FontTextView) findViewById(R.id.tv_title)).setVisibility(8);
            findViewById(R.id.top_line).setVisibility(8);
        } else {
            ((FontTextView) findViewById(R.id.tv_title)).setText(title);
        }
        if (hideBottomBtn()) {
            ((ConstraintLayout) findViewById(R.id.cl_bottom)).setVisibility(8);
        }
        if (hideTopLine()) {
            findViewById(R.id.top_line).setVisibility(8);
        }
        LayoutInflater.from(getContext()).inflate(getContentResId(), (ViewGroup) findViewById(R.id.ll_container), true);
        initView();
        initListener();
    }

    protected int getContentResId() {
        return R.layout.taskrewardstu_dialog_default_content;
    }

    protected String getTitle() {
        return "";
    }

    protected boolean hideBottomBtn() {
        return false;
    }

    protected boolean hideTopLine() {
        return false;
    }

    protected void initListener() {
        if (newLayout()) {
            return;
        }
        ((TextView) findViewById(R.id.cancel)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                BaseDialog.m196initListener$lambda0(this.f$0, view);
            }
        });
        ((TextView) findViewById(R.id.confirm)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                BaseDialog.m197initListener$lambda1(this.f$0, view);
            }
        });
        ((ImageView) findViewById(R.id.iv_back)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                BaseDialog.m198initListener$lambda2(this.f$0, view);
            }
        });
        ((FontTextView) findViewById(R.id.tv_left)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                BaseDialog.m199initListener$lambda3(this.f$0, view);
            }
        });
    }

    protected void initView() {
    }

    public boolean newLayout() {
        return false;
    }

    protected void onBack() {
        dismiss();
    }

    protected void onCancelClick() {
        dismiss();
    }

    protected void onConfirmClick() {
        dismiss();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!newLayout()) {
            setContentView(R.layout.taskrewardstu_dialog_base_layout);
            setViews();
        } else {
            setContentView(getContentResId());
            initView();
            initListener();
        }
    }

    protected void onLeftClick() {
    }

    protected final void setBackEnable(boolean enable) {
        if (enable) {
            ((ImageView) findViewById(R.id.iv_back)).setVisibility(0);
        } else {
            ((ImageView) findViewById(R.id.iv_back)).setVisibility(8);
        }
    }

    protected final void setConfirmText(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        ((TextView) findViewById(R.id.confirm)).setText(string);
    }

    protected final void setContentText(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        TextView textView = (TextView) findViewById(R.id.tv_content);
        if (textView == null) {
            return;
        }
        textView.setText(content);
    }

    protected final void setDialogTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ((FontTextView) findViewById(R.id.tv_title)).setVisibility(0);
        ((FontTextView) findViewById(R.id.tv_title)).setText(title);
    }

    protected final void setLeft(String left) {
        Intrinsics.checkNotNullParameter(left, "left");
        ((FontTextView) findViewById(R.id.tv_left)).setVisibility(0);
        ((FontTextView) findViewById(R.id.tv_left)).setText(left);
    }
}
