package com.xh.response.libcommon.dialog;

import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.xh.response.libcommon.R;
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u0000 $2\u00020\u0001:\u0002$%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0001H\u0016J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0001H\u0016J\u0012\u0010\u001f\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\u0012\u0010\"\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010!H\u0002R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00048DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog;", "Lcom/xh/response/libcommon/dialog/LibBaseCustomAlertDialog;", "()V", "contentTv", "Landroid/widget/TextView;", "getContentTv", "()Landroid/widget/TextView;", "contentTv$delegate", "Lkotlin/Lazy;", "mTitleTv", "getMTitleTv", "mTitleTv$delegate", "property", "Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog$SimpleAlertProperty;", "getProperty", "()Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog$SimpleAlertProperty;", "setProperty", "(Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog$SimpleAlertProperty;)V", "configView", "", "getContentViewId", "", "initConfiguration", "configuration", "Lcom/xh/response/libcommon/base/BaseDialog$Configuration;", "initView", "view", "Landroid/view/View;", "onCancel", "dialog", "onConfirm", "setSimpleMsg", "content", "", "setSimpleTitle", "title", "Companion", "SimpleAlertProperty", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class PhoneSimpleAlertDialog extends LibBaseCustomAlertDialog {

    public static final Companion INSTANCE = new Companion(null);
    private SimpleAlertProperty property;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy mTitleTv = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            View view = this.this$0.getView();
            if (view == null) {
                return null;
            }
            return (TextView) view.findViewById(R.id.tv_simple_title);
        }
    });

    private final Lazy contentTv = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            View view = this.this$0.getView();
            if (view == null) {
                return null;
            }
            return (TextView) view.findViewById(R.id.tv_simple_message);
        }
    });

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog$Companion;", "", "()V", "create", "Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog;", "alertProperty", "Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog$SimpleAlertProperty;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PhoneSimpleAlertDialog create(SimpleAlertProperty alertProperty) {
            Intrinsics.checkNotNullParameter(alertProperty, "alertProperty");
            PhoneSimpleAlertDialog phoneSimpleAlertDialog = new PhoneSimpleAlertDialog();
            phoneSimpleAlertDialog.setProperty(alertProperty);
            return phoneSimpleAlertDialog;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b6\b\u0086\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\u0010\u0015J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0010HÆ\u0003J\u0017\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\u0017\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0017\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0017\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\t\u0010B\u001a\u00020\u0010HÆ\u0003JÊ\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020\u00102\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u0007HÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0011\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010\u0019R(\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001dR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b-\u0010\u001f\"\u0004\b.\u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0017\"\u0004\b0\u0010\u0019R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010\u001dR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0019R(\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001b\"\u0004\b6\u0010\u001d¨\u0006I"}, d2 = {"Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog$SimpleAlertProperty;", "", "title", "", "content", "cancel", "cancelColorId", "", "cancelCall", "Lkotlin/Function1;", "Lcom/xh/response/libcommon/base/BaseDialog;", "", "confirm", "confirmColorId", "confirmCall", "canceledOnTouchOutside", "", "cancelable", "titleTextViewBlock", "Landroid/widget/TextView;", "contentTextViewBlock", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getCancel", "()Ljava/lang/String;", "setCancel", "(Ljava/lang/String;)V", "getCancelCall", "()Lkotlin/jvm/functions/Function1;", "setCancelCall", "(Lkotlin/jvm/functions/Function1;)V", "getCancelColorId", "()Ljava/lang/Integer;", "setCancelColorId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCancelable", "()Z", "setCancelable", "(Z)V", "getCanceledOnTouchOutside", "setCanceledOnTouchOutside", "getConfirm", "setConfirm", "getConfirmCall", "setConfirmCall", "getConfirmColorId", "setConfirmColorId", "getContent", "setContent", "getContentTextViewBlock", "setContentTextViewBlock", "getTitle", "setTitle", "getTitleTextViewBlock", "setTitleTextViewBlock", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/xh/response/libcommon/dialog/PhoneSimpleAlertDialog$SimpleAlertProperty;", "equals", "other", "hashCode", "toString", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SimpleAlertProperty {
        private String cancel;
        private Function1<? super BaseDialog, Unit> cancelCall;
        private Integer cancelColorId;
        private boolean cancelable;
        private boolean canceledOnTouchOutside;
        private String confirm;
        private Function1<? super BaseDialog, Unit> confirmCall;
        private Integer confirmColorId;
        private String content;
        private Function1<? super TextView, Unit> contentTextViewBlock;
        private String title;
        private Function1<? super TextView, Unit> titleTextViewBlock;

        public SimpleAlertProperty() {
            this(null, null, null, null, null, null, null, null, false, false, null, null, 4095, null);
        }

        public SimpleAlertProperty(String str, String str2, String str3, Integer num, Function1<? super BaseDialog, Unit> function1, String str4, Integer num2, Function1<? super BaseDialog, Unit> function12, boolean z, boolean z2, Function1<? super TextView, Unit> function13, Function1<? super TextView, Unit> function14) {
            this.title = str;
            this.content = str2;
            this.cancel = str3;
            this.cancelColorId = num;
            this.cancelCall = function1;
            this.confirm = str4;
            this.confirmColorId = num2;
            this.confirmCall = function12;
            this.canceledOnTouchOutside = z;
            this.cancelable = z2;
            this.titleTextViewBlock = function13;
            this.contentTextViewBlock = function14;
        }

        public SimpleAlertProperty(String str, String str2, String str3, Integer num, Function1 function1, String str4, Integer num2, Function1 function12, boolean z, boolean z2, Function1 function13, Function1 function14, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : function1, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : function12, (i & 256) != 0 ? true : z, (i & 512) == 0 ? z2 : true, (i & 1024) != 0 ? null : function13, (i & 2048) == 0 ? function14 : null);
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean getCancelable() {
            return this.cancelable;
        }

        public final Function1<TextView, Unit> component11() {
            return this.titleTextViewBlock;
        }

        public final Function1<TextView, Unit> component12() {
            return this.contentTextViewBlock;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getCancel() {
            return this.cancel;
        }

        public final Integer getCancelColorId() {
            return this.cancelColorId;
        }

        public final Function1<BaseDialog, Unit> component5() {
            return this.cancelCall;
        }

        public final String getConfirm() {
            return this.confirm;
        }

        public final Integer getConfirmColorId() {
            return this.confirmColorId;
        }

        public final Function1<BaseDialog, Unit> component8() {
            return this.confirmCall;
        }

        public final boolean getCanceledOnTouchOutside() {
            return this.canceledOnTouchOutside;
        }

        public final SimpleAlertProperty copy(String title, String content, String cancel, Integer cancelColorId, Function1<? super BaseDialog, Unit> cancelCall, String confirm, Integer confirmColorId, Function1<? super BaseDialog, Unit> confirmCall, boolean canceledOnTouchOutside, boolean cancelable, Function1<? super TextView, Unit> titleTextViewBlock, Function1<? super TextView, Unit> contentTextViewBlock) {
            return new SimpleAlertProperty(title, content, cancel, cancelColorId, cancelCall, confirm, confirmColorId, confirmCall, canceledOnTouchOutside, cancelable, titleTextViewBlock, contentTextViewBlock);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimpleAlertProperty)) {
                return false;
            }
            SimpleAlertProperty simpleAlertProperty = (SimpleAlertProperty) other;
            return Intrinsics.areEqual(this.title, simpleAlertProperty.title) && Intrinsics.areEqual(this.content, simpleAlertProperty.content) && Intrinsics.areEqual(this.cancel, simpleAlertProperty.cancel) && Intrinsics.areEqual(this.cancelColorId, simpleAlertProperty.cancelColorId) && Intrinsics.areEqual(this.cancelCall, simpleAlertProperty.cancelCall) && Intrinsics.areEqual(this.confirm, simpleAlertProperty.confirm) && Intrinsics.areEqual(this.confirmColorId, simpleAlertProperty.confirmColorId) && Intrinsics.areEqual(this.confirmCall, simpleAlertProperty.confirmCall) && this.canceledOnTouchOutside == simpleAlertProperty.canceledOnTouchOutside && this.cancelable == simpleAlertProperty.cancelable && Intrinsics.areEqual(this.titleTextViewBlock, simpleAlertProperty.titleTextViewBlock) && Intrinsics.areEqual(this.contentTextViewBlock, simpleAlertProperty.contentTextViewBlock);
        }

        public final String getCancel() {
            return this.cancel;
        }

        public final Function1<BaseDialog, Unit> getCancelCall() {
            return this.cancelCall;
        }

        public final Integer getCancelColorId() {
            return this.cancelColorId;
        }

        public final boolean getCancelable() {
            return this.cancelable;
        }

        public final boolean getCanceledOnTouchOutside() {
            return this.canceledOnTouchOutside;
        }

        public final String getConfirm() {
            return this.confirm;
        }

        public final Function1<BaseDialog, Unit> getConfirmCall() {
            return this.confirmCall;
        }

        public final Integer getConfirmColorId() {
            return this.confirmColorId;
        }

        public final String getContent() {
            return this.content;
        }

        public final Function1<TextView, Unit> getContentTextViewBlock() {
            return this.contentTextViewBlock;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Function1<TextView, Unit> getTitleTextViewBlock() {
            return this.titleTextViewBlock;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.content;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.cancel;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.cancelColorId;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Function1<? super BaseDialog, Unit> function1 = this.cancelCall;
            int iHashCode5 = (iHashCode4 + (function1 == null ? 0 : function1.hashCode())) * 31;
            String str4 = this.confirm;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num2 = this.confirmColorId;
            int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Function1<? super BaseDialog, Unit> function12 = this.confirmCall;
            int iHashCode8 = (iHashCode7 + (function12 == null ? 0 : function12.hashCode())) * 31;
            boolean z = this.canceledOnTouchOutside;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (iHashCode8 + i) * 31;
            boolean z2 = this.cancelable;
            int i3 = (i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
            Function1<? super TextView, Unit> function13 = this.titleTextViewBlock;
            int iHashCode9 = (i3 + (function13 == null ? 0 : function13.hashCode())) * 31;
            Function1<? super TextView, Unit> function14 = this.contentTextViewBlock;
            return iHashCode9 + (function14 != null ? function14.hashCode() : 0);
        }

        public final void setCancel(String str) {
            this.cancel = str;
        }

        public final void setCancelCall(Function1<? super BaseDialog, Unit> function1) {
            this.cancelCall = function1;
        }

        public final void setCancelColorId(Integer num) {
            this.cancelColorId = num;
        }

        public final void setCancelable(boolean z) {
            this.cancelable = z;
        }

        public final void setCanceledOnTouchOutside(boolean z) {
            this.canceledOnTouchOutside = z;
        }

        public final void setConfirm(String str) {
            this.confirm = str;
        }

        public final void setConfirmCall(Function1<? super BaseDialog, Unit> function1) {
            this.confirmCall = function1;
        }

        public final void setConfirmColorId(Integer num) {
            this.confirmColorId = num;
        }

        public final void setContent(String str) {
            this.content = str;
        }

        public final void setContentTextViewBlock(Function1<? super TextView, Unit> function1) {
            this.contentTextViewBlock = function1;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public final void setTitleTextViewBlock(Function1<? super TextView, Unit> function1) {
            this.titleTextViewBlock = function1;
        }

        public String toString() {
            return "SimpleAlertProperty(title=" + ((Object) this.title) + ", content=" + ((Object) this.content) + ", cancel=" + ((Object) this.cancel) + ", cancelColorId=" + this.cancelColorId + ", cancelCall=" + this.cancelCall + ", confirm=" + ((Object) this.confirm) + ", confirmColorId=" + this.confirmColorId + ", confirmCall=" + this.confirmCall + ", canceledOnTouchOutside=" + this.canceledOnTouchOutside + ", cancelable=" + this.cancelable + ", titleTextViewBlock=" + this.titleTextViewBlock + ", contentTextViewBlock=" + this.contentTextViewBlock + ')';
        }
    }

    private final void setSimpleMsg(String content) {
        Function1<TextView, Unit> contentTextViewBlock;
        TextView contentTv = getContentTv();
        if (contentTv == null) {
            return;
        }
        String str = content;
        contentTv.setText(str);
        ViewExtendKt.show(contentTv, !(str == null || StringsKt.isBlank(str)));
        SimpleAlertProperty property = getProperty();
        if (property == null || (contentTextViewBlock = property.getContentTextViewBlock()) == null) {
            return;
        }
        contentTextViewBlock.invoke(contentTv);
    }

    private final void setSimpleTitle(String title) {
        Function1<TextView, Unit> titleTextViewBlock;
        TextView mTitleTv = getMTitleTv();
        if (mTitleTv == null) {
            return;
        }
        String str = title;
        mTitleTv.setText(str);
        ViewExtendKt.show(mTitleTv, !(str == null || StringsKt.isBlank(str)));
        SimpleAlertProperty property = getProperty();
        if (property == null || (titleTextViewBlock = property.getTitleTextViewBlock()) == null) {
            return;
        }
        titleTextViewBlock.invoke(mTitleTv);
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

    @Override
    public void configView() {
        super.configView();
        SimpleAlertProperty simpleAlertProperty = this.property;
        if (simpleAlertProperty == null) {
            return;
        }
        Integer cancelColorId = simpleAlertProperty.getCancelColorId();
        if (cancelColorId != null) {
            int iIntValue = cancelColorId.intValue();
            TextView cancelView = getCancelView();
            if (cancelView != null) {
                cancelView.setTextColor(ContextCompat.getColor(cancelView.getContext(), iIntValue));
            }
        }
        Integer confirmColorId = simpleAlertProperty.getConfirmColorId();
        if (confirmColorId == null) {
            return;
        }
        int iIntValue2 = confirmColorId.intValue();
        TextView confirmView = getConfirmView();
        if (confirmView == null) {
            return;
        }
        confirmView.setTextColor(ContextCompat.getColor(confirmView.getContext(), iIntValue2));
    }

    protected final TextView getContentTv() {
        return (TextView) this.contentTv.getValue();
    }

    @Override
    public int getContentViewId() {
        return R.layout.libcommon_dialog_phone_alter_simple;
    }

    protected final TextView getMTitleTv() {
        return (TextView) this.mTitleTv.getValue();
    }

    public final SimpleAlertProperty getProperty() {
        return this.property;
    }

    @Override
    protected void initConfiguration(BaseDialog.Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.initConfiguration(configuration);
        SimpleAlertProperty simpleAlertProperty = this.property;
        if (simpleAlertProperty != null) {
            configuration.setCancelable(simpleAlertProperty.getCancelable());
            configuration.setCanceledOnTouchOutside(simpleAlertProperty.getCanceledOnTouchOutside());
        }
        SimpleAlertProperty simpleAlertProperty2 = this.property;
        setTitleText(simpleAlertProperty2 == null ? null : simpleAlertProperty2.getTitle());
        SimpleAlertProperty simpleAlertProperty3 = this.property;
        setCancelText(simpleAlertProperty3 == null ? null : simpleAlertProperty3.getCancel());
        SimpleAlertProperty simpleAlertProperty4 = this.property;
        setConfirmText(simpleAlertProperty4 != null ? simpleAlertProperty4.getConfirm() : null);
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        initTitleView(null);
        setSimpleTitle(getTitleText());
        SimpleAlertProperty simpleAlertProperty = this.property;
        setSimpleMsg(simpleAlertProperty != null ? simpleAlertProperty.getContent() : null);
    }

    @Override
    public void onCancel(LibBaseCustomAlertDialog dialog) {
        Function1<BaseDialog, Unit> cancelCall;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        SimpleAlertProperty simpleAlertProperty = this.property;
        if (simpleAlertProperty == null || (cancelCall = simpleAlertProperty.getCancelCall()) == null) {
            return;
        }
        cancelCall.invoke(this);
    }

    @Override
    public void onConfirm(LibBaseCustomAlertDialog dialog) {
        Function1<BaseDialog, Unit> confirmCall;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        SimpleAlertProperty simpleAlertProperty = this.property;
        if (simpleAlertProperty == null || (confirmCall = simpleAlertProperty.getConfirmCall()) == null) {
            return;
        }
        confirmCall.invoke(this);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setProperty(SimpleAlertProperty simpleAlertProperty) {
        this.property = simpleAlertProperty;
    }
}
