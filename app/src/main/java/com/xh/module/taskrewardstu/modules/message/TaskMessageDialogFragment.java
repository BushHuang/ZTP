package com.xh.module.taskrewardstu.modules.message;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\tH\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R7\u0010\u0003\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/TaskMessageDialogFragment;", "Lcom/xh/response/libcommon/base/BaseDialog;", "()V", "callBack", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "type", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "showMessage", "", "getShowMessage", "()Z", "setShowMessage", "(Z)V", "getLayoutId", "initConfiguration", "configuration", "Lcom/xh/response/libcommon/base/BaseDialog$Configuration;", "initListener", "initView", "view", "Landroid/view/View;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskMessageDialogFragment extends BaseDialog {

    public static final Companion INSTANCE = new Companion(null);
    public static final int TYPE_MESSAGE = 1;
    public static final int TYPE_QUALITY = 3;
    public static final int TYPE_TASK = 0;
    private Function1<? super Integer, Unit> callBack;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private boolean showMessage = true;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J7\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2%\b\u0002\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/message/TaskMessageDialogFragment$Companion;", "", "()V", "TYPE_MESSAGE", "", "TYPE_QUALITY", "TYPE_TASK", "newInstance", "Lcom/xh/module/taskrewardstu/modules/message/TaskMessageDialogFragment;", "showMessage", "", "callBack", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "type", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static TaskMessageDialogFragment newInstance$default(Companion companion, boolean z, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            if ((i & 2) != 0) {
                function1 = null;
            }
            return companion.newInstance(z, function1);
        }

        public final TaskMessageDialogFragment newInstance(boolean showMessage, Function1<? super Integer, Unit> callBack) {
            TaskMessageDialogFragment taskMessageDialogFragment = new TaskMessageDialogFragment();
            taskMessageDialogFragment.setCallBack(callBack);
            taskMessageDialogFragment.setShowMessage(showMessage);
            return taskMessageDialogFragment;
        }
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

    public final Function1<Integer, Unit> getCallBack() {
        return this.callBack;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_home_add;
    }

    public final boolean getShowMessage() {
        return this.showMessage;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        configuration.animFromBottom().fullWidth().setGravity(80);
    }

    @Override
    public void initListener() {
        super.initListener();
        View view = getView();
        if (view == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.tvTask);
        if (textView != null) {
            ViewExtendKt.shakeClickNoMsg(textView, new Function1<View, Unit>() {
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
                    Function1<Integer, Unit> callBack = this.this$0.getCallBack();
                    if (callBack == null) {
                        return;
                    }
                    callBack.invoke(0);
                }
            });
        }
        TextView textView2 = (TextView) view.findViewById(R.id.tvMessage);
        if (textView2 != null) {
            ViewExtendKt.shakeClickNoMsg(textView2, new Function1<View, Unit>() {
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
                    Function1<Integer, Unit> callBack = this.this$0.getCallBack();
                    if (callBack == null) {
                        return;
                    }
                    callBack.invoke(1);
                }
            });
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.ivClose);
        if (imageView != null) {
            ViewExtendKt.shakeClickNoMsg(imageView, new Function1<View, Unit>() {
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
        TextView textView3 = (TextView) view.findViewById(R.id.tvQuality);
        if (textView3 == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(textView3, new Function1<View, Unit>() {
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
                Function1<Integer, Unit> callBack = this.this$0.getCallBack();
                if (callBack == null) {
                    return;
                }
                callBack.invoke(3);
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.tvMessage);
        if (textView == null) {
            return;
        }
        ViewExtendKt.show(textView, this.showMessage);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCallBack(Function1<? super Integer, Unit> function1) {
        this.callBack = function1;
    }

    public final void setShowMessage(boolean z) {
        this.showMessage = z;
    }
}
