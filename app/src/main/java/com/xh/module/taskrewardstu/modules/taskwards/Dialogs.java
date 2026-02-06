package com.xh.module.taskrewardstu.modules.taskwards;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.helper.ToastHelper;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J \u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\bH\u0007J\"\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/Dialogs;", "", "()V", "showCreateRepeatPrompt", "", "context", "Landroid/content/Context;", "confirm", "", "content", "callback", "Lcom/xh/module/taskrewardstu/modules/taskwards/Dialogs$DialogCallback;", "showDeleteMessage", "showDeletePrompt", "name", "showDonePrompt", "showImportantPrompt", "showLaunchAppErrorDialog", "tipsText", "showTipDialog", "DialogCallback", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Dialogs {
    public static final Dialogs INSTANCE = new Dialogs();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0014\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001H&¨\u0006\u0007"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/Dialogs$DialogCallback;", "", "()V", "onCancel", "", "onConfirm", "any", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class DialogCallback {
        public static void onConfirm$default(DialogCallback dialogCallback, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onConfirm");
            }
            if ((i & 1) != 0) {
                obj = null;
            }
            dialogCallback.onConfirm(obj);
        }

        public void onCancel() {
        }

        public abstract void onConfirm(Object any);
    }

    private Dialogs() {
    }

    @JvmStatic
    public static final void showCreateRepeatPrompt(Context context, String confirm, String content, final DialogCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.TaskRewardStu_Dialog_Activity);
        builder.setCancelable(true);
        final AlertDialog alertDialogShow = builder.show();
        alertDialogShow.setContentView(R.layout.taskrewardstu_dialog_repeat_prompt);
        ((FontAdjustTextView) alertDialogShow.findViewById(R.id.text_content)).setText(content);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) alertDialogShow.findViewById(R.id.cancelText);
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) alertDialogShow.findViewById(R.id.confirmText);
        fontAdjustTextView2.setText(confirm);
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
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
                callback.onCancel();
                alertDialogShow.dismiss();
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView2, new Function1<View, Unit>() {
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
                DialogCallback.onConfirm$default(callback, null, 1, null);
                alertDialogShow.dismiss();
            }
        });
    }

    @JvmStatic
    public static final void showDeleteMessage(Context context, final DialogCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.TaskRewardStu_Dialog_Activity);
        builder.setCancelable(true);
        final AlertDialog alertDialogShow = builder.show();
        alertDialogShow.setContentView(R.layout.taskrewardstu_dialog_delete_prompt);
        ((FontAdjustTextView) alertDialogShow.findViewById(R.id.text_content)).setText("是否要删除此留言");
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) alertDialogShow.findViewById(R.id.cancelText);
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) alertDialogShow.findViewById(R.id.confirmText);
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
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
                callback.onCancel();
                alertDialogShow.dismiss();
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView2, new Function1<View, Unit>() {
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
                DialogCallback.onConfirm$default(callback, null, 1, null);
                alertDialogShow.dismiss();
            }
        });
    }

    @JvmStatic
    public static final void showDeletePrompt(Context context, String name, final DialogCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.TaskRewardStu_Dialog_Activity);
        builder.setCancelable(true);
        final AlertDialog alertDialogShow = builder.show();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = context.getResources().getString(R.string.taskrewardstu_delete_prompt);
        Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…krewardstu_delete_prompt)");
        String str = String.format(string, Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        alertDialogShow.setContentView(R.layout.taskrewardstu_dialog_delete_prompt);
        ((FontAdjustTextView) alertDialogShow.findViewById(R.id.text_content)).setText(str);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) alertDialogShow.findViewById(R.id.cancelText);
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) alertDialogShow.findViewById(R.id.confirmText);
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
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
                callback.onCancel();
                alertDialogShow.dismiss();
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView2, new Function1<View, Unit>() {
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
                DialogCallback.onConfirm$default(callback, null, 1, null);
                alertDialogShow.dismiss();
            }
        });
    }

    @JvmStatic
    public static final void showDonePrompt(Context context, final DialogCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.TaskRewardStu_Dialog_Activity);
        builder.setCancelable(true);
        final AlertDialog alertDialogShow = builder.show();
        alertDialogShow.setContentView(R.layout.taskrewardstu_dialog_done_prompt);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) alertDialogShow.findViewById(R.id.cancelText);
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) alertDialogShow.findViewById(R.id.confirmText);
        final FontAdjustTextView fontAdjustTextView3 = (FontAdjustTextView) alertDialogShow.findViewById(R.id.one);
        final FontAdjustTextView fontAdjustTextView4 = (FontAdjustTextView) alertDialogShow.findViewById(R.id.two);
        final FontAdjustTextView fontAdjustTextView5 = (FontAdjustTextView) alertDialogShow.findViewById(R.id.three);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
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
                if (Intrinsics.areEqual(objectRef.element, fontAdjustTextView3)) {
                    return;
                }
                View view2 = objectRef.element;
                if (view2 != null) {
                    view2.setSelected(false);
                }
                objectRef.element = fontAdjustTextView3;
                View view3 = objectRef.element;
                if (view3 == null) {
                    return;
                }
                view3.setSelected(true);
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView4, new Function1<View, Unit>() {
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
                if (Intrinsics.areEqual(objectRef.element, fontAdjustTextView4)) {
                    return;
                }
                View view2 = objectRef.element;
                if (view2 != null) {
                    view2.setSelected(false);
                }
                objectRef.element = fontAdjustTextView4;
                View view3 = objectRef.element;
                if (view3 == null) {
                    return;
                }
                view3.setSelected(true);
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView5, new Function1<View, Unit>() {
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
                if (Intrinsics.areEqual(objectRef.element, fontAdjustTextView5)) {
                    return;
                }
                View view2 = objectRef.element;
                if (view2 != null) {
                    view2.setSelected(false);
                }
                objectRef.element = fontAdjustTextView5;
                View view3 = objectRef.element;
                if (view3 == null) {
                    return;
                }
                view3.setSelected(true);
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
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
                callback.onCancel();
                alertDialogShow.dismiss();
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView2, new Function1<View, Unit>() {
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
                if (objectRef.element == null) {
                    ToastHelper.showToast$default("请选择一个评价", false, 2, null);
                    return;
                }
                DialogCallback dialogCallback = callback;
                View view2 = objectRef.element;
                dialogCallback.onConfirm(view2 != null ? view2.getTag() : null);
                alertDialogShow.dismiss();
            }
        });
    }

    @JvmStatic
    public static final void showImportantPrompt(Context context, final DialogCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.TaskRewardStu_Dialog_Activity);
        builder.setCancelable(true);
        final AlertDialog alertDialogShow = builder.show();
        alertDialogShow.setContentView(R.layout.taskrewardstu_dialog_important_prompt);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) alertDialogShow.findViewById(R.id.cancelText);
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) alertDialogShow.findViewById(R.id.confirmText);
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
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
                callback.onCancel();
                alertDialogShow.dismiss();
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView2, new Function1<View, Unit>() {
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
                DialogCallback.onConfirm$default(callback, null, 1, null);
                alertDialogShow.dismiss();
            }
        });
    }

    @JvmStatic
    public static final void showLaunchAppErrorDialog(Context context, String tipsText) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tipsText, "tipsText");
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.TaskRewardStu_Dialog_Activity);
        builder.setCancelable(true);
        final AlertDialog alertDialogShow = builder.show();
        alertDialogShow.setContentView(R.layout.taskrewardstu_dialog_launch_app_error);
        TextView textView = (TextView) alertDialogShow.findViewById(R.id.tvContent);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) alertDialogShow.findViewById(R.id.confirmText);
        textView.setText(tipsText);
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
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
                alertDialogShow.dismiss();
            }
        });
    }

    @JvmStatic
    public static final void showTipDialog(Context context, String tipsText, String confirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tipsText, "tipsText");
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.TaskRewardStu_Dialog_Activity);
        builder.setCancelable(true);
        final AlertDialog alertDialogShow = builder.show();
        alertDialogShow.setContentView(R.layout.taskrewardstu_dialog_launch_app_error);
        ((TextView) alertDialogShow.findViewById(R.id.tvContent)).setText(tipsText);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) alertDialogShow.findViewById(R.id.confirmText);
        fontAdjustTextView.setText(confirm);
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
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
                alertDialogShow.dismiss();
            }
        });
    }

    public static void showTipDialog$default(Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "知道了";
        }
        showTipDialog(context, str, str2);
    }
}
