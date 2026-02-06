package com.xuehai.launcher.reminder.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.reminder.dialog.internal.DialogLayout;
import com.xuehai.launcher.reminder.dialog.utils.DialogsKt;
import com.xuehai.launcher.reminder.dialog.utils.FontsKt;
import com.xuehai.launcher.reminder.dialog.utils.MDUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 _2\u00020\u0001:\u0001_B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\r\u0010=\u001a\u00020 H\u0000¢\u0006\u0002\b>J\u0010\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\bH\u0007J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u000eJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u000eJ\u0006\u0010A\u001a\u00020\u0000J\b\u0010B\u001a\u00020 H\u0016J\b\u0010C\u001a\u00020 H\u0002J\u0006\u0010D\u001a\u00020EJ\u0006\u0010F\u001a\u00020EJ@\u0010G\u001a\u00020\u00002\n\b\u0003\u0010H\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010J2\u001b\b\u0002\u0010K\u001a\u0015\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020 \u0018\u00010\u001f¢\u0006\u0002\bM¢\u0006\u0002\u0010NJ\b\u0010O\u001a\u00020\u0000H\u0007JA\u0010P\u001a\u00020\u00002\n\b\u0003\u0010H\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010J2\u001c\b\u0002\u0010Q\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\u0004\u0018\u0001`!¢\u0006\u0002\u0010NJ\r\u0010R\u001a\u00020 H\u0000¢\u0006\u0002\bSJ\u0012\u0010T\u001a\u00020 2\b\u0010U\u001a\u0004\u0018\u00010VH\u0014J\r\u0010W\u001a\u00020 H\u0000¢\u0006\u0002\bXJA\u0010Y\u001a\u00020\u00002\n\b\u0003\u0010H\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010J2\u001c\b\u0002\u0010Q\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\u0004\u0018\u0001`!¢\u0006\u0002\u0010NJ\u0010\u0010Z\u001a\u00020 2\u0006\u0010'\u001a\u00020\u000eH\u0017J\u0010\u0010[\u001a\u00020 2\u0006\u0010$\u001a\u00020\u000eH\u0017J\b\u0010\\\u001a\u00020 H\u0016J%\u0010\\\u001a\u00020\u00002\u0017\u0010]\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0002\bMH\u0086\bø\u0001\u0000J\b\u0010^\u001a\u00020 H\u0002R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\u0014@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u001a\u001a\u0004\u0018\u00010\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\u0014@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R*\u0010\u001d\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020 0\u001fj\u0002`!0\u001eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R$\u0010$\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u0013R$\u0010'\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R*\u0010,\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020 0\u001fj\u0002`!0\u001eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0016\u0010.\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u00100R$\u00101\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020 0\u001fj\u0002`!0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u00102\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020 0\u001fj\u0002`!0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R*\u00103\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020 0\u001fj\u0002`!0\u001eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R*\u00105\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020 0\u001fj\u0002`!0\u001eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#R\u0011\u00107\u001a\u000208¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006`"}, d2 = {"Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "Landroidx/appcompat/app/AppCompatDialog;", "windowContext", "Landroid/content/Context;", "dialogBehavior", "Lcom/xuehai/launcher/reminder/dialog/DialogBehavior;", "(Landroid/content/Context;Lcom/xuehai/launcher/reminder/dialog/DialogBehavior;)V", "<set-?>", "", "autoDismissDuration", "getAutoDismissDuration", "()J", "setAutoDismissDuration$component_studentToBRelease", "(J)V", "", "autoDismissEnabled", "getAutoDismissEnabled", "()Z", "setAutoDismissEnabled$component_studentToBRelease", "(Z)V", "Landroid/graphics/Typeface;", "bodyFont", "getBodyFont", "()Landroid/graphics/Typeface;", "setBodyFont$component_studentToBRelease", "(Landroid/graphics/Typeface;)V", "buttonFont", "getButtonFont", "setButtonFont$component_studentToBRelease", "cancelListeners", "", "Lkotlin/Function1;", "", "Lcom/xuehai/launcher/reminder/dialog/DialogCallback;", "getCancelListeners$component_studentToBRelease", "()Ljava/util/List;", "cancelOnTouchOutside", "getCancelOnTouchOutside", "setCancelOnTouchOutside$component_studentToBRelease", "cancelable", "getCancelable", "setCancelable$component_studentToBRelease", "getDialogBehavior", "()Lcom/xuehai/launcher/reminder/dialog/DialogBehavior;", "dismissListeners", "getDismissListeners$component_studentToBRelease", "maxWidth", "", "Ljava/lang/Integer;", "okListeners", "positiveListeners", "preShowListeners", "getPreShowListeners$component_studentToBRelease", "showListeners", "getShowListeners$component_studentToBRelease", "view", "Lcom/xuehai/launcher/reminder/dialog/internal/DialogLayout;", "getView", "()Lcom/xuehai/launcher/reminder/dialog/internal/DialogLayout;", "getWindowContext", "()Landroid/content/Context;", "alertPresented", "alertPresented$component_studentToBRelease", "autoDismiss", "duration", "clearPositiveListeners", "dismiss", "dismissInternal", "getActionButton", "Landroid/widget/TextView;", "getActionOkButton", "message", "res", "text", "", "applySettings", "Lcom/xuehai/launcher/reminder/dialog/DialogMessageSettings;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Integer;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "noAutoDismiss", "okButton", "click", "onActionButtonClicked", "onActionButtonClicked$component_studentToBRelease", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onOkActionButtonClicked", "onOkActionButtonClicked$component_studentToBRelease", "positiveButton", "setCancelable", "setCanceledOnTouchOutside", "show", "func", "showInternal", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MaterialDialog extends AppCompatDialog {

    public static final Companion INSTANCE = new Companion(null);
    private static DialogBehavior DEFAULT_BEHAVIOR = new ModalDialog();
    private long autoDismissDuration;
    private boolean autoDismissEnabled;
    private Typeface bodyFont;
    private Typeface buttonFont;
    private final List<Function1<MaterialDialog, Unit>> cancelListeners;
    private boolean cancelOnTouchOutside;
    private boolean cancelable;
    private final DialogBehavior dialogBehavior;
    private final List<Function1<MaterialDialog, Unit>> dismissListeners;
    private Integer maxWidth;
    private final List<Function1<MaterialDialog, Unit>> okListeners;
    private final List<Function1<MaterialDialog, Unit>> positiveListeners;
    private final List<Function1<MaterialDialog, Unit>> preShowListeners;
    private final List<Function1<MaterialDialog, Unit>> showListeners;
    private final DialogLayout view;
    private final Context windowContext;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/reminder/dialog/MaterialDialog$Companion;", "", "()V", "DEFAULT_BEHAVIOR", "Lcom/xuehai/launcher/reminder/dialog/DialogBehavior;", "getDEFAULT_BEHAVIOR$annotations", "getDEFAULT_BEHAVIOR", "()Lcom/xuehai/launcher/reminder/dialog/DialogBehavior;", "setDEFAULT_BEHAVIOR", "(Lcom/xuehai/launcher/reminder/dialog/DialogBehavior;)V", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static void getDEFAULT_BEHAVIOR$annotations() {
        }

        public final DialogBehavior getDEFAULT_BEHAVIOR() {
            return MaterialDialog.DEFAULT_BEHAVIOR;
        }

        public final void setDEFAULT_BEHAVIOR(DialogBehavior dialogBehavior) {
            Intrinsics.checkNotNullParameter(dialogBehavior, "<set-?>");
            MaterialDialog.DEFAULT_BEHAVIOR = dialogBehavior;
        }
    }

    public MaterialDialog(Context context, DialogBehavior dialogBehavior) {
        super(context, ThemeKt.inferTheme(context, dialogBehavior));
        Intrinsics.checkNotNullParameter(context, "windowContext");
        Intrinsics.checkNotNullParameter(dialogBehavior, "dialogBehavior");
        this.windowContext = context;
        this.dialogBehavior = dialogBehavior;
        this.autoDismissEnabled = true;
        this.autoDismissDuration = -1L;
        this.cancelOnTouchOutside = true;
        this.cancelable = true;
        this.preShowListeners = new ArrayList();
        this.showListeners = new ArrayList();
        this.dismissListeners = new ArrayList();
        this.cancelListeners = new ArrayList();
        this.positiveListeners = new ArrayList();
        this.okListeners = new ArrayList();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        DialogBehavior dialogBehavior2 = this.dialogBehavior;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "layoutInflater");
        ViewGroup viewGroupCreateView = dialogBehavior2.createView(context2, layoutInflaterFrom, this);
        supportRequestWindowFeature(1);
        DialogsKt.setImmersion(this, (16 & 1) != 0 ? false : true, (16 & 2) != 0 ? false : true, (16 & 4) != 0 ? false : false, 0, (16 & 16) != 0 ? -1 : 0);
        setContentView(viewGroupCreateView);
        DialogLayout dialogLayout = this.dialogBehavior.getDialogLayout(viewGroupCreateView);
        dialogLayout.attachDialog(this);
        this.view = dialogLayout;
        this.bodyFont = FontsKt.font$default(this, null, Integer.valueOf(R.attr.md_font_body), 1, null);
        this.buttonFont = FontsKt.font$default(this, null, Integer.valueOf(R.attr.md_font_button), 1, null);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(17170445);
        }
        this.view.setupSubviews();
        this.view.setViewEnabled(false);
    }

    public MaterialDialog(Context context, DialogBehavior dialogBehavior, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? DEFAULT_BEHAVIOR : dialogBehavior);
    }

    private static final void m1165alertPresented$lambda11(MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "this$0");
        materialDialog.dismiss();
    }

    private final void dismissInternal() throws Resources.NotFoundException {
        super.dismiss();
        this.view.startDismissAnimation();
    }

    public static final DialogBehavior getDEFAULT_BEHAVIOR() {
        return INSTANCE.getDEFAULT_BEHAVIOR();
    }

    public static MaterialDialog message$default(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            charSequence = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return materialDialog.message(num, charSequence, function1);
    }

    public static MaterialDialog okButton$default(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            charSequence = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return materialDialog.okButton(num, charSequence, function1);
    }

    private static final void m1167onCreate$lambda1(MaterialDialog materialDialog, int i) {
        Intrinsics.checkNotNullParameter(materialDialog, "this$0");
        if (i == 0) {
            DialogsKt.setImmersionOnWindowFocusChanged(materialDialog, true, true, true);
        }
    }

    public static MaterialDialog positiveButton$default(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            charSequence = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return materialDialog.positiveButton(num, charSequence, function1);
    }

    public static final void setDEFAULT_BEHAVIOR(DialogBehavior dialogBehavior) {
        INSTANCE.setDEFAULT_BEHAVIOR(dialogBehavior);
    }

    private final void showInternal() throws Resources.NotFoundException {
        try {
            super.show();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.view.startPresentAnimation();
    }

    public final void alertPresented$component_studentToBRelease() {
        this.view.setViewEnabled(true);
        if (this.autoDismissDuration > 0) {
            new Handler().postDelayed(new Runnable() {
                @Override
                public final void run() {
                    MaterialDialog.m1165alertPresented$lambda11(this.f$0);
                }
            }, this.autoDismissDuration);
        }
    }

    public final MaterialDialog autoDismiss(long duration) {
        MaterialDialog materialDialog = this;
        materialDialog.autoDismissDuration = duration;
        return materialDialog;
    }

    public final MaterialDialog cancelOnTouchOutside(boolean cancelable) {
        MaterialDialog materialDialog = this;
        materialDialog.setCanceledOnTouchOutside(cancelable);
        return materialDialog;
    }

    public final MaterialDialog cancelable(boolean cancelable) {
        MaterialDialog materialDialog = this;
        materialDialog.setCancelable(cancelable);
        return materialDialog;
    }

    public final MaterialDialog clearPositiveListeners() {
        MaterialDialog materialDialog = this;
        materialDialog.positiveListeners.clear();
        return materialDialog;
    }

    @Override
    public void dismiss() {
        if (this.dialogBehavior.onDismiss()) {
            return;
        }
        this.view.setViewEnabled(false);
        DialogsKt.hideKeyboard(this);
        try {
            dismissInternal();
        } catch (Exception unused) {
        }
    }

    public final TextView getActionButton() {
        return this.view.getActionView();
    }

    public final TextView getActionOkButton() {
        return this.view.getActionViewOk();
    }

    public final long getAutoDismissDuration() {
        return this.autoDismissDuration;
    }

    public final boolean getAutoDismissEnabled() {
        return this.autoDismissEnabled;
    }

    public final Typeface getBodyFont() {
        return this.bodyFont;
    }

    public final Typeface getButtonFont() {
        return this.buttonFont;
    }

    public final List<Function1<MaterialDialog, Unit>> getCancelListeners$component_studentToBRelease() {
        return this.cancelListeners;
    }

    public final boolean getCancelOnTouchOutside() {
        return this.cancelOnTouchOutside;
    }

    public final boolean getCancelable() {
        return this.cancelable;
    }

    public final DialogBehavior getDialogBehavior() {
        return this.dialogBehavior;
    }

    public final List<Function1<MaterialDialog, Unit>> getDismissListeners$component_studentToBRelease() {
        return this.dismissListeners;
    }

    public final List<Function1<MaterialDialog, Unit>> getPreShowListeners$component_studentToBRelease() {
        return this.preShowListeners;
    }

    public final List<Function1<MaterialDialog, Unit>> getShowListeners$component_studentToBRelease() {
        return this.showListeners;
    }

    public final DialogLayout getView() {
        return this.view;
    }

    public final Context getWindowContext() {
        return this.windowContext;
    }

    public final MaterialDialog message(Integer res, CharSequence text, Function1<? super DialogMessageSettings, Unit> applySettings) {
        MaterialDialog materialDialog = this;
        MDUtil.INSTANCE.assertOneSet("message", text, res);
        materialDialog.view.setMessage(materialDialog, res, text, materialDialog.bodyFont, applySettings);
        return materialDialog;
    }

    public final MaterialDialog noAutoDismiss() {
        MaterialDialog materialDialog = this;
        materialDialog.autoDismissEnabled = false;
        return materialDialog;
    }

    public final MaterialDialog okButton(Integer res, CharSequence text, Function1<? super MaterialDialog, Unit> click) {
        MaterialDialog materialDialog = this;
        if (click != null) {
            materialDialog.okListeners.add(click);
        }
        TextView actionOkButton = materialDialog.getActionOkButton();
        if (res == null && text == null) {
            if (actionOkButton.getVisibility() == 0) {
                return materialDialog;
            }
        }
        DialogsKt.populateText(materialDialog, actionOkButton, (32 & 2) != 0 ? null : res, (32 & 4) != 0 ? null : text, (32 & 8) != 0 ? 0 : 17039370, materialDialog.buttonFont, (32 & 32) != 0 ? null : null);
        return materialDialog;
    }

    public final void onActionButtonClicked$component_studentToBRelease() {
        DialogCallbackExtKt.invokeAll(this.positiveListeners, this);
        if (this.autoDismissEnabled) {
            dismiss();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        View decorView;
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
            @Override
            public final void onSystemUiVisibilityChange(int i) {
                MaterialDialog.m1167onCreate$lambda1(this.f$0, i);
            }
        });
    }

    public final void onOkActionButtonClicked$component_studentToBRelease() {
        DialogCallbackExtKt.invokeAll(this.okListeners, this);
        if (this.autoDismissEnabled) {
            dismiss();
        }
    }

    public final MaterialDialog positiveButton(Integer res, CharSequence text, Function1<? super MaterialDialog, Unit> click) {
        MaterialDialog materialDialog = this;
        if (click != null) {
            materialDialog.positiveListeners.add(click);
        }
        TextView actionButton = materialDialog.getActionButton();
        if (res == null && text == null) {
            if (actionButton.getVisibility() == 0) {
                return materialDialog;
            }
        }
        DialogsKt.populateText(materialDialog, actionButton, (32 & 2) != 0 ? null : res, (32 & 4) != 0 ? null : text, (32 & 8) != 0 ? 0 : 17039370, materialDialog.buttonFont, (32 & 32) != 0 ? null : null);
        return materialDialog;
    }

    public final void setAutoDismissDuration$component_studentToBRelease(long j) {
        this.autoDismissDuration = j;
    }

    public final void setAutoDismissEnabled$component_studentToBRelease(boolean z) {
        this.autoDismissEnabled = z;
    }

    public final void setBodyFont$component_studentToBRelease(Typeface typeface) {
        this.bodyFont = typeface;
    }

    public final void setButtonFont$component_studentToBRelease(Typeface typeface) {
        this.buttonFont = typeface;
    }

    public final void setCancelOnTouchOutside$component_studentToBRelease(boolean z) {
        this.cancelOnTouchOutside = z;
    }

    @Override
    @Deprecated(message = "Use fluent cancelable(Boolean) instead.", replaceWith = @ReplaceWith(expression = "cancelable(cancelable)", imports = {}))
    public void setCancelable(boolean cancelable) {
        this.cancelable = cancelable;
        super.setCancelable(cancelable);
    }

    public final void setCancelable$component_studentToBRelease(boolean z) {
        this.cancelable = z;
    }

    @Override
    @Deprecated(message = "Use fluent cancelOnTouchOutside(Boolean) instead.", replaceWith = @ReplaceWith(expression = "cancelOnTouchOutside(cancelOnTouchOutside)", imports = {}))
    public void setCanceledOnTouchOutside(boolean cancelOnTouchOutside) {
        this.cancelOnTouchOutside = cancelOnTouchOutside;
        super.setCanceledOnTouchOutside(cancelOnTouchOutside);
    }

    public final MaterialDialog show(Function1<? super MaterialDialog, Unit> func) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(func, "func");
        MaterialDialog materialDialog = this;
        func.invoke(materialDialog);
        materialDialog.show();
        return materialDialog;
    }

    @Override
    public void show() throws Resources.NotFoundException {
        DialogsKt.preShow(this);
        this.dialogBehavior.onPreShow(this);
        showInternal();
        this.dialogBehavior.onPostShow(this);
    }
}
