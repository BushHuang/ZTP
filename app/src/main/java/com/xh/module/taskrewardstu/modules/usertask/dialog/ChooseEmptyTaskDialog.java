package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import android.widget.EditText;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.view.ToastUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseEmptyTaskDialog;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/BaseDialog;", "context", "Landroid/content/Context;", "onChooseTaskCallBackListener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseTaskCallBackListener;", "(Landroid/content/Context;Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnChooseTaskCallBackListener;)V", "dismiss", "", "getContentResId", "", "getTitle", "", "onConfirmClick", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChooseEmptyTaskDialog extends BaseDialog {
    private final OnChooseTaskCallBackListener onChooseTaskCallBackListener;

    public ChooseEmptyTaskDialog(Context context, OnChooseTaskCallBackListener onChooseTaskCallBackListener) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onChooseTaskCallBackListener, "onChooseTaskCallBackListener");
        this.onChooseTaskCallBackListener = onChooseTaskCallBackListener;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        this.onChooseTaskCallBackListener.onDismiss();
    }

    @Override
    protected int getContentResId() {
        return R.layout.taskrewardstu_dialog_choose_empty_task;
    }

    @Override
    protected String getTitle() {
        return "任务名称";
    }

    @Override
    protected void onConfirmClick() {
        String string = StringsKt.trim((CharSequence) ((EditText) findViewById(R.id.et_content)).getText().toString()).toString();
        if (string.length() == 0) {
            ToastUtil.showLong(getContext(), getContext().getString(R.string.taskrewardstu_input_task_name_empty));
        } else {
            super.onConfirmClick();
            this.onChooseTaskCallBackListener.onChooseTask(new UserTaskBean(string, "", 0, -1, "", "", 0, 1, ",", null, 0, 1536, null));
        }
    }
}
