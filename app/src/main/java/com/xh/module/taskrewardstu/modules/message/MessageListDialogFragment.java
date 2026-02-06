package com.xh.module.taskrewardstu.modules.message;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.http.response.MessageDto;
import com.xh.module.taskrewardstu.mmkv.MMKVHelper;
import com.xh.module.taskrewardstu.modules.message.model.MessageModel;
import com.xh.module.taskrewardstu.modules.message.model.MessageRequestKt;
import com.xh.module.taskrewardstu.modules.message.view.InputTypeEditText;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.module.taskrewardstu.utils.KeyBoardUtils;
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.LibBaseViewModelExtKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.helper.ToastHelper;
import com.xh.response.libcommon.utils.SoftInputUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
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
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 02\u00020\u0001:\u00010B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020+H\u0014J\b\u0010,\u001a\u00020\tH\u0016J\u0010\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020/H\u0016R7\u0010\u0003\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00061"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/MessageListDialogFragment;", "Lcom/xh/response/libcommon/base/BaseDialog;", "()V", "callBack", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "content", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "curTime", "Lorg/joda/time/LocalDate;", "getCurTime", "()Lorg/joda/time/LocalDate;", "setCurTime", "(Lorg/joda/time/LocalDate;)V", "data", "", "Lcom/xh/module/taskrewardstu/http/response/MessageDto;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "listAdapter", "Lcom/xh/module/taskrewardstu/modules/message/MessageListAdapter;", "getListAdapter", "()Lcom/xh/module/taskrewardstu/modules/message/MessageListAdapter;", "setListAdapter", "(Lcom/xh/module/taskrewardstu/modules/message/MessageListAdapter;)V", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "getViewModel", "()Lcom/xh/response/libcommon/base/LibBaseViewModel;", "setViewModel", "(Lcom/xh/response/libcommon/base/LibBaseViewModel;)V", "getLayoutId", "", "initConfiguration", "configuration", "Lcom/xh/response/libcommon/base/BaseDialog$Configuration;", "initListener", "initView", "view", "Landroid/view/View;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageListDialogFragment extends BaseDialog {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Function1<? super String, Unit> callBack;
    public LocalDate curTime;
    private List<MessageDto> data;
    public MessageListAdapter listAdapter;
    private LibBaseViewModel viewModel;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JO\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2%\b\u0002\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/MessageListDialogFragment$Companion;", "", "()V", "newInstance", "Lcom/xh/module/taskrewardstu/modules/message/MessageListDialogFragment;", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "curTime", "Lorg/joda/time/LocalDate;", "data", "", "Lcom/xh/module/taskrewardstu/http/response/MessageDto;", "callBack", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "content", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static MessageListDialogFragment newInstance$default(Companion companion, LibBaseViewModel libBaseViewModel, LocalDate localDate, List list, Function1 function1, int i, Object obj) {
            if ((i & 4) != 0) {
                list = null;
            }
            if ((i & 8) != 0) {
                function1 = null;
            }
            return companion.newInstance(libBaseViewModel, localDate, list, function1);
        }

        public final MessageListDialogFragment newInstance(LibBaseViewModel viewModel, LocalDate curTime, List<MessageDto> data, Function1<? super String, Unit> callBack) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(curTime, "curTime");
            MessageListDialogFragment messageListDialogFragment = new MessageListDialogFragment();
            messageListDialogFragment.setCurTime(curTime);
            messageListDialogFragment.setViewModel(viewModel);
            messageListDialogFragment.setCallBack(callBack);
            messageListDialogFragment.setData(data);
            List<MessageDto> data2 = messageListDialogFragment.getData();
            if (data2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : data2) {
                    if (((MessageDto) obj).getState() == 1) {
                        arrayList.add(obj);
                    }
                }
            }
            List<MessageDto> data3 = messageListDialogFragment.getData();
            if (data3 != null && data3.size() > 1) {
                CollectionsKt.sortWith(data3, new Comparator() {
                    @Override
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((MessageDto) t).getCreateTime()), Long.valueOf(((MessageDto) t2).getCreateTime()));
                    }
                });
            }
            return messageListDialogFragment;
        }
    }

    private static final void m93initListener$lambda3(final MessageListDialogFragment messageListDialogFragment, BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        Intrinsics.checkNotNullParameter(messageListDialogFragment, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        Context contextRequireContext = messageListDialogFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        Dialogs.showDeleteMessage(contextRequireContext, new Dialogs.DialogCallback() {
            @Override
            public void onConfirm(Object any) {
                final String messageId = this.this$0.getListAdapter().getItem(i).getMessageId();
                if (messageId == null) {
                    ToastExtendKt.toast$default("messageId为空", false, 1, (Object) null);
                    return;
                }
                Flow<String> flowDeleteMsg = new MessageModel().deleteMsg(messageId);
                LibBaseViewModel viewModel = this.this$0.getViewModel();
                if (viewModel == null) {
                    return;
                }
                final MessageListDialogFragment messageListDialogFragment2 = this.this$0;
                final int i2 = i;
                ViewModelReqsKt.request$default(viewModel, flowDeleteMsg, null, new Function1<ViewModelReqBuilder<String>, Unit>() {

                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.message.MessageListDialogFragment$initListener$1$1$onConfirm$1$1", f = "MessageListDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                        final String $msgId;
                        final int $position;
                        int label;
                        final MessageListDialogFragment this$0;

                        AnonymousClass1(MessageListDialogFragment messageListDialogFragment, int i, String str, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.this$0 = messageListDialogFragment;
                            this.$position = i;
                            this.$msgId = str;
                        }

                        @Override
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.this$0, this.$position, this.$msgId, continuation);
                        }

                        @Override
                        public final Object invoke(String str, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            this.this$0.getListAdapter().removeAt(this.$position);
                            ToastExtendKt.toast$default("删除成功", false, 1, (Object) null);
                            Function1<String, Unit> callBack = this.this$0.getCallBack();
                            if (callBack != null) {
                                callBack.invoke(this.$msgId);
                            }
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
                        viewModelReqBuilder.success(new AnonymousClass1(messageListDialogFragment2, i2, messageId, null));
                    }
                }, 2, null);
            }
        });
    }

    private static final void m94initView$lambda2$lambda1(View view) {
        Intrinsics.checkNotNullParameter(view, "$this_apply");
        KeyBoardUtils.INSTANCE.open((InputTypeEditText) view.findViewById(R.id.etInput));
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

    public final LocalDate getCurTime() {
        LocalDate localDate = this.curTime;
        if (localDate != null) {
            return localDate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("curTime");
        return null;
    }

    public final List<MessageDto> getData() {
        return this.data;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_msg_list;
    }

    public final MessageListAdapter getListAdapter() {
        MessageListAdapter messageListAdapter = this.listAdapter;
        if (messageListAdapter != null) {
            return messageListAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listAdapter");
        return null;
    }

    public final LibBaseViewModel getViewModel() {
        return this.viewModel;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.animFromBottom().fullWidth().setGravity(80).setCanceledOnTouchOutside(false);
    }

    @Override
    public void initListener() {
        super.initListener();
        getListAdapter().addChildClickViewIds(R.id.tvDelete);
        getListAdapter().setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MessageListDialogFragment.m93initListener$lambda3(this.f$0, baseQuickAdapter, view, i);
            }
        });
        final View view = getView();
        if (view == null) {
            return;
        }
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
                LibBaseViewModel viewModel = this.getViewModel();
                if (viewModel != null) {
                    LibBaseViewModelExtKt.showProgress(viewModel, new String[0]);
                }
                Flow<MessageDto> flowCreateMsg = new MessageModel().createMsg(string2);
                LibBaseViewModel viewModel2 = this.getViewModel();
                if (viewModel2 == null) {
                    return;
                }
                final View view3 = view;
                final MessageListDialogFragment messageListDialogFragment = this;
                ViewModelReqsKt.request$default(viewModel2, flowCreateMsg, null, new Function1<ViewModelReqBuilder<MessageDto>, Unit>() {

                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/http/response/MessageDto;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.message.MessageListDialogFragment$initListener$2$1$1$1", f = "MessageListDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class C00421 extends SuspendLambda implements Function2<MessageDto, Continuation<? super Unit>, Object> {
                        final String $msg;
                        final View $this_apply;
                        Object L$0;
                        int label;
                        final MessageListDialogFragment this$0;

                        C00421(View view, MessageListDialogFragment messageListDialogFragment, String str, Continuation<? super C00421> continuation) {
                            super(2, continuation);
                            this.$this_apply = view;
                            this.this$0 = messageListDialogFragment;
                            this.$msg = str;
                        }

                        @Override
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C00421 c00421 = new C00421(this.$this_apply, this.this$0, this.$msg, continuation);
                            c00421.L$0 = obj;
                            return c00421;
                        }

                        @Override
                        public final Object invoke(MessageDto messageDto, Continuation<? super Unit> continuation) {
                            return ((C00421) create(messageDto, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            MessageDto messageDto = (MessageDto) this.L$0;
                            ToastExtendKt.toast$default("回复成功", false, 1, (Object) null);
                            ((InputTypeEditText) this.$this_apply.findViewById(R.id.etInput)).setText("");
                            if (this.this$0.getActivity() != null) {
                                MessageListDialogFragment messageListDialogFragment = this.this$0;
                                View view = this.$this_apply;
                                SoftInputUtil softInputUtil = SoftInputUtil.INSTANCE;
                                FragmentActivity activity = messageListDialogFragment.getActivity();
                                if (activity == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                                }
                                softInputUtil.hideSoftInput((AppCompatActivity) activity);
                                messageListDialogFragment.getListAdapter().addData((MessageListAdapter) messageDto);
                                ((RecyclerView) view.findViewById(R.id.recyclerView)).scrollToPosition(messageListDialogFragment.getListAdapter().getData().size() - 1);
                            }
                            View view2 = this.$this_apply;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                ((InputTypeEditText) view2.findViewById(R.id.etInput)).clearFocus();
                                Result.m1512constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m1512constructorimpl(ResultKt.createFailure(th));
                            }
                            Function1<String, Unit> callBack = this.this$0.getCallBack();
                            if (callBack != null) {
                                callBack.invoke(this.$msg);
                            }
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
                        viewModelReqBuilder.success(new C00421(view3, messageListDialogFragment, string2, null));
                    }
                }, 2, null);
            }
        });
        ViewExtendKt.shakeClickNoMsg((ImageView) view.findViewById(R.id.ivClose), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                this.this$0.dismissDialog();
            }
        });
    }

    @Override
    public void initView(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zIsEqual = getCurTime().isEqual(LocalDate.now());
        setListAdapter(new MessageListAdapter(zIsEqual));
        ViewGroup.LayoutParams layoutParams = ((RecyclerView) view.findViewById(R.id.recyclerView)).getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (zIsEqual) {
            layoutParams2.matchConstraintMaxHeight = (int) view.getResources().getDimension(R.dimen.dp_390);
        } else {
            layoutParams2.matchConstraintMaxHeight = (int) view.getResources().getDimension(R.dimen.dp_550);
        }
        ((RecyclerView) view.findViewById(R.id.recyclerView)).setLayoutParams(layoutParams2);
        ViewExtendKt.show((ConstraintLayout) view.findViewById(R.id.clBottom), zIsEqual);
        ((RecyclerView) view.findViewById(R.id.recyclerView)).setAdapter(getListAdapter());
        getListAdapter().setNewInstance(getData());
        MMKVHelper.put$default(Intrinsics.stringPlus("MESSAGE_RED_DOT_UPDATE_TIME_", getCurTime()), Long.valueOf(MessageRequestKt.getListMaxCreateTime(getData(), false)), null, 4, null);
        ((RecyclerView) view.findViewById(R.id.recyclerView)).scrollToPosition(getData() != null ? r3.size() - 1 : 0);
        if (zIsEqual) {
            ((InputTypeEditText) view.findViewById(R.id.etInput)).postDelayed(new Runnable() {
                @Override
                public final void run() {
                    MessageListDialogFragment.m94initView$lambda2$lambda1(view);
                }
            }, 200L);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCallBack(Function1<? super String, Unit> function1) {
        this.callBack = function1;
    }

    public final void setCurTime(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<set-?>");
        this.curTime = localDate;
    }

    public final void setData(List<MessageDto> list) {
        this.data = list;
    }

    public final void setListAdapter(MessageListAdapter messageListAdapter) {
        Intrinsics.checkNotNullParameter(messageListAdapter, "<set-?>");
        this.listAdapter = messageListAdapter;
    }

    public final void setViewModel(LibBaseViewModel libBaseViewModel) {
        this.viewModel = libBaseViewModel;
    }
}
