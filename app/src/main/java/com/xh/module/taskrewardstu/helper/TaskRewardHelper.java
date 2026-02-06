package com.xh.module.taskrewardstu.helper;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.module.taskrewardstu.modules.usertask.model.UserTaskModel;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.yzy.http.exception.BusinessBean;
import com.yzy.http.exception.XhNetException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eJ \u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/TaskRewardHelper;", "", "()V", "judgeName", "", "context", "Landroid/content/Context;", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "taskNames", "", "", "taskId", "action", "Lkotlin/Function0;", "showDialog", "content", "callback", "Lcom/xh/module/taskrewardstu/modules/taskwards/Dialogs$DialogCallback;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardHelper {
    public static final TaskRewardHelper INSTANCE = new TaskRewardHelper();

    private TaskRewardHelper() {
    }

    public static void judgeName$default(TaskRewardHelper taskRewardHelper, Context context, LibBaseViewModel libBaseViewModel, List list, String str, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        taskRewardHelper.judgeName(context, libBaseViewModel, list, str, function0);
    }

    @JvmStatic
    public static final void showDialog(Context context, String content, final Dialogs.DialogCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.TaskRewardStu_Dialog_Activity);
        builder.setCancelable(true);
        final AlertDialog alertDialogShow = builder.show();
        alertDialogShow.setContentView(R.layout.taskrewardstu_dialog_delete_prompt);
        ((FontAdjustTextView) alertDialogShow.findViewById(R.id.text_content)).setText(content);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) alertDialogShow.findViewById(R.id.cancelText);
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) alertDialogShow.findViewById(R.id.confirmText);
        fontAdjustTextView2.setTextColor(context.getResources().getColor(R.color.taskrewardstu_3091F2));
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
                Dialogs.DialogCallback.onConfirm$default(callback, null, 1, null);
                alertDialogShow.dismiss();
            }
        });
    }

    public final void judgeName(final Context context, LibBaseViewModel viewModel, List<String> taskNames, String taskId, final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(taskNames, "taskNames");
        Intrinsics.checkNotNullParameter(action, "action");
        ViewModelReqsKt.request$default(viewModel, new UserTaskModel().judgeName(taskNames, taskId), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.TaskRewardHelper$judgeName$1$1", f = "TaskRewardHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00291 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final Function0<Unit> $action;
                int label;

                C00291(Function0<Unit> function0, Continuation<? super C00291> continuation) {
                    super(2, continuation);
                    this.$action = function0;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00291(this.$action, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00291) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$action.invoke();
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "business", "Lcom/yzy/http/exception/BusinessBean;", "cause", "Lcom/yzy/http/exception/XhNetException;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.TaskRewardHelper$judgeName$1$2", f = "TaskRewardHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function4<FlowCollector<? super String>, BusinessBean, XhNetException, Continuation<? super Unit>, Object> {
                final Function0<Unit> $action;
                final Context $context;
                Object L$0;
                int label;

                AnonymousClass2(Context context, Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
                    super(4, continuation);
                    this.$context = context;
                    this.$action = function0;
                }

                @Override
                public final Object invoke(FlowCollector<? super String> flowCollector, BusinessBean businessBean, XhNetException xhNetException, Continuation<? super Unit> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$context, this.$action, continuation);
                    anonymousClass2.L$0 = businessBean;
                    return anonymousClass2.invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    BusinessBean businessBean = (BusinessBean) this.L$0;
                    Context context = this.$context;
                    String msg = businessBean.getMsg();
                    Intrinsics.checkNotNull(msg);
                    final Function0<Unit> function0 = this.$action;
                    TaskRewardHelper.showDialog(context, msg, new Dialogs.DialogCallback() {
                        @Override
                        public void onConfirm(Object any) {
                            function0.invoke();
                        }
                    });
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00291(action, null));
                viewModelReqBuilder.onBusinessCode(10101020303L, new AnonymousClass2(context, action, null));
            }
        }, 2, null);
    }
}
