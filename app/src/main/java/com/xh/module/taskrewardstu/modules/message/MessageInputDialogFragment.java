package com.xh.module.taskrewardstu.modules.message;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.dialog.BaseDialog;
import com.xh.module.taskrewardstu.http.response.MessageDto;
import com.xh.module.taskrewardstu.modules.message.model.MessageModel;
import com.xh.module.taskrewardstu.modules.message.view.InputTypeEditText;
import com.xh.module.taskrewardstu.utils.KeyBoardUtils;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.LibBaseViewModelExtKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.helper.ToastHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R7\u0010\u0003\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/MessageInputDialogFragment;", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog;", "()V", "callBack", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "content", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "getViewModel", "()Lcom/xh/response/libcommon/base/LibBaseViewModel;", "setViewModel", "(Lcom/xh/response/libcommon/base/LibBaseViewModel;)V", "getLayoutId", "", "initConfiguration", "configuration", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialog$Configuration;", "initView", "view", "Landroid/view/View;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageInputDialogFragment extends BaseDialog {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Function1<? super String, Unit> callBack;
    private LibBaseViewModel viewModel;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J5\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062%\b\u0002\u0010\u0007\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b¨\u0006\u000e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/MessageInputDialogFragment$Companion;", "", "()V", "newInstance", "Lcom/xh/module/taskrewardstu/modules/message/MessageInputDialogFragment;", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "callBack", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "content", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static MessageInputDialogFragment newInstance$default(Companion companion, LibBaseViewModel libBaseViewModel, Function1 function1, int i, Object obj) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            return companion.newInstance(libBaseViewModel, function1);
        }

        public final MessageInputDialogFragment newInstance(LibBaseViewModel viewModel, Function1<? super String, Unit> callBack) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            MessageInputDialogFragment messageInputDialogFragment = new MessageInputDialogFragment();
            messageInputDialogFragment.setViewModel(viewModel);
            messageInputDialogFragment.setCallBack(callBack);
            return messageInputDialogFragment;
        }
    }

    private static final void m89initView$lambda2$lambda0(View view) {
        Intrinsics.checkNotNullParameter(view, "$this_apply");
        KeyBoardUtils.INSTANCE.open((InputTypeEditText) view.findViewById(R.id.etInput));
    }

    private static final boolean m90initView$lambda2$lambda1(TextView textView, int i, KeyEvent keyEvent) {
        return true;
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final Function1<String, Unit> getCallBack() {
        return this.callBack;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_input_msg;
    }

    public final LibBaseViewModel getViewModel() {
        return this.viewModel;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.fullWidth().animFromBottom().setGravity(80);
    }

    @Override
    public void initView(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((InputTypeEditText) view.findViewById(R.id.etInput)).postDelayed(new Runnable() {
            @Override
            public final void run() {
                MessageInputDialogFragment.m89initView$lambda2$lambda0(view);
            }
        }, 200L);
        ((InputTypeEditText) view.findViewById(R.id.etInput)).setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return MessageInputDialogFragment.m90initView$lambda2$lambda1(textView, i, keyEvent);
            }
        });
        ViewExtendKt.shakeClickNoMsg((TextView) view.findViewById(R.id.tvSend), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                String string;
                Intrinsics.checkNotNullParameter(view2, "it");
                Editable text = ((InputTypeEditText) view.findViewById(R.id.etInput)).getText();
                final String string2 = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
                String str = string2;
                if (str == null || StringsKt.isBlank(str)) {
                    ToastHelper.showToast$default("真的没有什么想说的吗~", false, 2, null);
                    return;
                }
                this.dismissDialog();
                LibBaseViewModel viewModel = this.getViewModel();
                if (viewModel != null) {
                    LibBaseViewModelExtKt.showProgress(viewModel, new String[0]);
                }
                Flow<MessageDto> flowCreateMsg = new MessageModel().createMsg(string2);
                LibBaseViewModel viewModel2 = this.getViewModel();
                if (viewModel2 == null) {
                    return;
                }
                final MessageInputDialogFragment messageInputDialogFragment = this;
                ViewModelReqsKt.request$default(viewModel2, flowCreateMsg, null, new Function1<ViewModelReqBuilder<MessageDto>, Unit>() {

                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/http/response/MessageDto;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.message.MessageInputDialogFragment$initView$1$3$1$1", f = "MessageInputDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class C00411 extends SuspendLambda implements Function2<MessageDto, Continuation<? super Unit>, Object> {
                        final String $msg;
                        int label;
                        final MessageInputDialogFragment this$0;

                        C00411(MessageInputDialogFragment messageInputDialogFragment, String str, Continuation<? super C00411> continuation) {
                            super(2, continuation);
                            this.this$0 = messageInputDialogFragment;
                            this.$msg = str;
                        }

                        @Override
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C00411(this.this$0, this.$msg, continuation);
                        }

                        @Override
                        public final Object invoke(MessageDto messageDto, Continuation<? super Unit> continuation) {
                            return ((C00411) create(messageDto, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            Function1<String, Unit> callBack = this.this$0.getCallBack();
                            if (callBack != null) {
                                callBack.invoke(this.$msg);
                            }
                            ToastExtendKt.toast$default("添加成功", false, 1, (Object) null);
                            return Unit.INSTANCE;
                        }
                    }

                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(ViewModelReqBuilder<MessageDto> viewModelReqBuilder) {
                        invoke2(viewModelReqBuilder);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(ViewModelReqBuilder<MessageDto> viewModelReqBuilder) {
                        Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                        viewModelReqBuilder.success(new C00411(messageInputDialogFragment, string2, null));
                    }
                }, 2, null);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCallBack(Function1<? super String, Unit> function1) {
        this.callBack = function1;
    }

    public final void setViewModel(LibBaseViewModel libBaseViewModel) {
        this.viewModel = libBaseViewModel;
    }
}
