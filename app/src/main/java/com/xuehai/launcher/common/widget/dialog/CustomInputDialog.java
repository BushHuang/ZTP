package com.xuehai.launcher.common.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.xuehai.launcher.common.R;
import com.xuehai.launcher.data.util.InputMethodUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001#B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020!2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/common/widget/dialog/CustomInputDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "themeResId", "", "(Landroid/content/Context;I)V", "callback", "Lcom/xuehai/launcher/common/widget/dialog/CustomInputDialog$InputDialogCallBack;", "getCallback", "()Lcom/xuehai/launcher/common/widget/dialog/CustomInputDialog$InputDialogCallBack;", "setCallback", "(Lcom/xuehai/launcher/common/widget/dialog/CustomInputDialog$InputDialogCallBack;)V", "cancelName", "", "getCancelName", "()Ljava/lang/String;", "setCancelName", "(Ljava/lang/String;)V", "dialogView", "Landroid/view/View;", "hint", "getHint", "setHint", "message", "getMessage", "setMessage", "sureName", "getSureName", "setSureName", "tipTv", "Landroid/widget/TextView;", "init", "", "setErrorInfo", "InputDialogCallBack", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CustomInputDialog extends Dialog {
    private InputDialogCallBack callback;
    private String cancelName;
    private View dialogView;
    private String hint;
    private String message;
    private String sureName;
    private TextView tipTv;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/xuehai/launcher/common/widget/dialog/CustomInputDialog$InputDialogCallBack;", "", "onPositive", "", "inputContent", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface InputDialogCallBack {
        void onPositive(String inputContent);
    }

    public CustomInputDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.dialog_input, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layout.dialog_input, null)");
        this.dialogView = viewInflate;
        setContentView(viewInflate);
        setCancelable(false);
    }

    private static final void m559init$lambda0(CustomInputDialog customInputDialog, View view) {
        Intrinsics.checkNotNullParameter(customInputDialog, "this$0");
        if (customInputDialog.isShowing()) {
            customInputDialog.dismiss();
        }
    }

    private static final void m560init$lambda1(EditText editText, CustomInputDialog customInputDialog, View view) {
        Intrinsics.checkNotNullParameter(editText, "$inputText");
        Intrinsics.checkNotNullParameter(customInputDialog, "this$0");
        String string = editText.getText().toString();
        if (!TextUtils.isEmpty(string)) {
            InputMethodUtil.dismiss(customInputDialog.getContext());
            InputDialogCallBack inputDialogCallBack = customInputDialog.callback;
            if (inputDialogCallBack != null) {
                inputDialogCallBack.onPositive(string);
                return;
            }
            return;
        }
        TextView textView = customInputDialog.tipTv;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = customInputDialog.tipTv;
        if (textView2 == null) {
            return;
        }
        textView2.setText("请输入登录密码");
    }

    private static final void m562setErrorInfo$lambda2(CustomInputDialog customInputDialog, String str) {
        Intrinsics.checkNotNullParameter(customInputDialog, "this$0");
        TextView textView = customInputDialog.tipTv;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = customInputDialog.tipTv;
        if (textView2 == null) {
            return;
        }
        textView2.setText(str);
    }

    public final InputDialogCallBack getCallback() {
        return this.callback;
    }

    public final String getCancelName() {
        return this.cancelName;
    }

    public final String getHint() {
        return this.hint;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getSureName() {
        return this.sureName;
    }

    public final void init() {
        View viewFindById = ButterKnife.findById(this.dialogView, R.id.dialog_title);
        Intrinsics.checkNotNullExpressionValue(viewFindById, "findById<TextView>(dialogView, R.id.dialog_title)");
        TextView textView = (TextView) viewFindById;
        View viewFindById2 = ButterKnife.findById(this.dialogView, R.id.dialog_input_message);
        Intrinsics.checkNotNullExpressionValue(viewFindById2, "findById<EditText>(dialo….id.dialog_input_message)");
        final EditText editText = (EditText) viewFindById2;
        View viewFindById3 = ButterKnife.findById(this.dialogView, R.id.dialog_cancel_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindById3, "findById<Button>(dialogV…, R.id.dialog_cancel_btn)");
        Button button = (Button) viewFindById3;
        View viewFindById4 = ButterKnife.findById(this.dialogView, R.id.dialog_sure_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindById4, "findById<Button>(dialogView, R.id.dialog_sure_btn)");
        Button button2 = (Button) viewFindById4;
        View viewFindById5 = ButterKnife.findById(this.dialogView, R.id.ll_root);
        Intrinsics.checkNotNullExpressionValue(viewFindById5, "findById<LinearLayout>(dialogView, R.id.ll_root)");
        this.tipTv = (TextView) ButterKnife.findById(this.dialogView, R.id.dialog_tv_error_tip);
        if (!TextUtils.isEmpty(this.message)) {
            textView.setText(this.message);
        }
        if (!TextUtils.isEmpty(this.hint)) {
            editText.setHint(this.hint);
        }
        if (!TextUtils.isEmpty(this.cancelName)) {
            button.setText(this.cancelName);
        }
        if (!TextUtils.isEmpty(this.sureName)) {
            button2.setText(this.sureName);
        }
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                TextView textView2;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.length() <= 0 || (textView2 = CustomInputDialog.this.tipTv) == null) {
                    return;
                }
                textView2.setVisibility(4);
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
            }
        });
        InputMethodUtil.show(getContext());
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CustomInputDialog.m559init$lambda0(this.f$0, view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CustomInputDialog.m560init$lambda1(editText, this, view);
            }
        });
    }

    public final void setCallback(InputDialogCallBack inputDialogCallBack) {
        this.callback = inputDialogCallBack;
    }

    public final void setCancelName(String str) {
        this.cancelName = str;
    }

    public final void setErrorInfo(final String message) {
        TextView textView = this.tipTv;
        if (textView != null) {
            textView.post(new Runnable() {
                @Override
                public final void run() {
                    CustomInputDialog.m562setErrorInfo$lambda2(this.f$0, message);
                }
            });
        }
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setSureName(String str) {
        this.sureName = str;
    }
}
