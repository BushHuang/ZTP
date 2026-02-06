package com.xh.response.libcommon.dialog;

import android.view.View;
import android.widget.TextView;
import com.xh.response.libcommon.R;
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.widget.SizeFrameLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010/\u001a\u00020!H\u0016J\b\u00100\u001a\u000201H&J\b\u00102\u001a\u000201H\u0016J\u0012\u00103\u001a\u00020!2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u00104\u001a\u00020!2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u00105\u001a\u00020!2\u0006\u00106\u001a\u000201H\u0016J\u0012\u00107\u001a\u00020!2\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020\nH\u0016J9\u0010:\u001a\u00020!2\b\u0010;\u001a\u0004\u0018\u00010\u00102\b\u0010<\u001a\u0004\u0018\u00010\u00042\u0016\u0010=\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0>\"\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010?J\u0010\u0010\u001f\u001a\u00020!2\u0006\u0010@\u001a\u00020\u0000H\u0016J\u0010\u0010A\u001a\u00020!2\u0006\u0010@\u001a\u00020\u0000H\u0016J\u000e\u0010B\u001a\u00020!2\u0006\u0010C\u001a\u000201J\u000e\u0010D\u001a\u00020!2\u0006\u0010E\u001a\u000201R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u0004\u0018\u00010\n8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00108DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0018\u0010\u0012R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u001b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001d\u0010&\u001a\u0004\u0018\u00010\n8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u000e\u001a\u0004\b'\u0010\fR\u001c\u0010)\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0006\"\u0004\b+\u0010\bR\u001d\u0010,\u001a\u0004\u0018\u00010\u00108DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u000e\u001a\u0004\b-\u0010\u0012¨\u0006F"}, d2 = {"Lcom/xh/response/libcommon/dialog/LibBaseCustomAlertDialog;", "Lcom/xh/response/libcommon/base/BaseDialog;", "()V", "cancelText", "", "getCancelText", "()Ljava/lang/String;", "setCancelText", "(Ljava/lang/String;)V", "cancelVLineView", "Landroid/view/View;", "getCancelVLineView", "()Landroid/view/View;", "cancelVLineView$delegate", "Lkotlin/Lazy;", "cancelView", "Landroid/widget/TextView;", "getCancelView", "()Landroid/widget/TextView;", "cancelView$delegate", "confirmText", "getConfirmText", "setConfirmText", "confirmView", "getConfirmView", "confirmView$delegate", "contentView", "Lcom/xh/response/libcommon/widget/SizeFrameLayout;", "getContentView", "()Lcom/xh/response/libcommon/widget/SizeFrameLayout;", "contentView$delegate", "onCancel", "Lkotlin/Function0;", "", "getOnCancel", "()Lkotlin/jvm/functions/Function0;", "setOnCancel", "(Lkotlin/jvm/functions/Function0;)V", "titleLineView", "getTitleLineView", "titleLineView$delegate", "titleText", "getTitleText", "setTitleText", "titleView", "getTitleView", "titleView$delegate", "configView", "getContentViewId", "", "getLayoutId", "initCancelView", "initConfirmView", "initContentView", "contentViewId", "initTitleView", "initView", "view", "initViewByText", "textView", "text", "auxiliaryViews", "", "(Landroid/widget/TextView;Ljava/lang/String;[Landroid/view/View;)V", "dialog", "onConfirm", "setContentMaxHeight", "maxHeight", "setContentMaxWidth", "maxWidth", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LibBaseCustomAlertDialog extends BaseDialog {
    private Function0<Unit> onCancel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private String titleText = "标题";
    private String cancelText = "取消";
    private String confirmText = "确定";

    private final Lazy titleView = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            View view = this.this$0.getView();
            if (view == null) {
                return null;
            }
            return (TextView) view.findViewById(R.id.title_tv);
        }
    });

    private final Lazy titleLineView = LazyKt.lazy(new Function0<View>() {
        {
            super(0);
        }

        @Override
        public final View invoke() {
            return this.this$0.findViewById(R.id.title_line);
        }
    });

    private final Lazy contentView = LazyKt.lazy(new Function0<SizeFrameLayout>() {
        {
            super(0);
        }

        @Override
        public final SizeFrameLayout invoke() {
            return (SizeFrameLayout) this.this$0.findViewById(R.id.content_fl);
        }
    });

    private final Lazy cancelView = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.cancel_tv);
        }
    });

    private final Lazy cancelVLineView = LazyKt.lazy(new Function0<View>() {
        {
            super(0);
        }

        @Override
        public final View invoke() {
            return this.this$0.findViewById(R.id.bottom_vertical_line);
        }
    });

    private final Lazy confirmView = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.confirm_tv);
        }
    });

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

    public void configView() {
    }

    public final String getCancelText() {
        return this.cancelText;
    }

    protected final View getCancelVLineView() {
        return (View) this.cancelVLineView.getValue();
    }

    protected final TextView getCancelView() {
        return (TextView) this.cancelView.getValue();
    }

    public final String getConfirmText() {
        return this.confirmText;
    }

    protected final TextView getConfirmView() {
        return (TextView) this.confirmView.getValue();
    }

    protected final SizeFrameLayout getContentView() {
        return (SizeFrameLayout) this.contentView.getValue();
    }

    public abstract int getContentViewId();

    @Override
    public int getLayoutId() {
        return R.layout.libcommon_dialog_lib_base_custom_alert;
    }

    public final Function0<Unit> getOnCancel() {
        return this.onCancel;
    }

    protected final View getTitleLineView() {
        return (View) this.titleLineView.getValue();
    }

    public final String getTitleText() {
        return this.titleText;
    }

    protected final TextView getTitleView() {
        return (TextView) this.titleView.getValue();
    }

    public void initCancelView(String cancelText) {
        initViewByText(getCancelView(), cancelText, getCancelVLineView());
        TextView cancelView = getCancelView();
        if (cancelView == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(cancelView, new Function1<View, Unit>() {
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
                LibBaseCustomAlertDialog libBaseCustomAlertDialog = LibBaseCustomAlertDialog.this;
                libBaseCustomAlertDialog.onCancel(libBaseCustomAlertDialog);
            }
        });
    }

    public void initConfirmView(String confirmText) {
        initViewByText(getConfirmView(), confirmText, getCancelVLineView());
        TextView confirmView = getConfirmView();
        if (confirmView == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(confirmView, new Function1<View, Unit>() {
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
                LibBaseCustomAlertDialog libBaseCustomAlertDialog = LibBaseCustomAlertDialog.this;
                libBaseCustomAlertDialog.onConfirm(libBaseCustomAlertDialog);
            }
        });
    }

    public void initContentView(int contentViewId) {
        SizeFrameLayout contentView = getContentView();
        if (contentView == null) {
            return;
        }
        View.inflate(contentView.getContext(), contentViewId, contentView);
    }

    public void initTitleView(String titleText) {
        initViewByText(getTitleView(), titleText, getTitleLineView());
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        configView();
        initTitleView(this.titleText);
        initContentView(getContentViewId());
        initCancelView(this.cancelText);
        initConfirmView(this.confirmText);
    }

    public void initViewByText(TextView textView, String text, View... auxiliaryViews) {
        Intrinsics.checkNotNullParameter(auxiliaryViews, "auxiliaryViews");
        if (textView == null) {
            return;
        }
        String str = text;
        int i = 0;
        if (str == null || StringsKt.isBlank(str)) {
            ViewExtendKt.gone(textView);
            int length = auxiliaryViews.length;
            while (i < length) {
                View view = auxiliaryViews[i];
                i++;
                if (view != null) {
                    ViewExtendKt.gone(view);
                }
            }
            return;
        }
        textView.setText(str);
        ViewExtendKt.visible(textView);
        int length2 = auxiliaryViews.length;
        while (i < length2) {
            View view2 = auxiliaryViews[i];
            i++;
            if (view2 != null) {
                ViewExtendKt.visible(view2);
            }
        }
    }

    public void onCancel(LibBaseCustomAlertDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        Function0<Unit> function0 = this.onCancel;
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public void onConfirm(LibBaseCustomAlertDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCancelText(String str) {
        this.cancelText = str;
    }

    public final void setConfirmText(String str) {
        this.confirmText = str;
    }

    public final void setContentMaxHeight(int maxHeight) {
        SizeFrameLayout contentView = getContentView();
        if (contentView == null) {
            return;
        }
        contentView.changeMaxHeight(maxHeight);
    }

    public final void setContentMaxWidth(int maxWidth) {
        SizeFrameLayout contentView = getContentView();
        if (contentView == null) {
            return;
        }
        contentView.changeMaxWidth(maxWidth);
    }

    public final void setOnCancel(Function0<Unit> function0) {
        this.onCancel = function0;
    }

    public final void setTitleText(String str) {
        this.titleText = str;
    }
}
