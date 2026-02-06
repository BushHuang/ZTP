package com.xuehai.launcher.reminder.dialog.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.util.ScreenUtils;
import com.xuehai.launcher.reminder.dialog.DialogMessageSettings;
import com.xuehai.launcher.reminder.dialog.MaterialDialog;
import com.xuehai.launcher.reminder.dialog.internal.DialogLayout;
import com.xuehai.launcher.reminder.dialog.internal.SwipeToHideViewListener;
import com.xuehai.launcher.reminder.dialog.utils.ColorsKt;
import com.xuehai.launcher.reminder.dialog.utils.MDUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010-\u001a\u00020.H\u0002J\u000e\u0010/\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u00100\u001a\u00020.H\u0002J\b\u00101\u001a\u00020.H\u0014JN\u00102\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0001\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001082\u0019\u00109\u001a\u0015\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020.\u0018\u00010:¢\u0006\u0002\b<¢\u0006\u0002\u0010=J\u0018\u0010>\u001a\u00020.2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0002J\u000e\u0010>\u001a\u00020.2\u0006\u0010A\u001a\u00020BJ\b\u0010C\u001a\u00020.H\u0002J\b\u0010D\u001a\u00020.H\u0002J\u0006\u0010E\u001a\u00020.J\u0006\u0010F\u001a\u00020.J\u0006\u0010G\u001a\u00020.R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\n\"\u0004\b,\u0010\f¨\u0006H"}, d2 = {"Lcom/xuehai/launcher/reminder/dialog/internal/DialogLayout;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "actionView", "Landroid/widget/TextView;", "getActionView", "()Landroid/widget/TextView;", "setActionView", "(Landroid/widget/TextView;)V", "actionViewOk", "getActionViewOk", "setActionViewOk", "backgroundView", "getBackgroundView", "()Landroid/widget/RelativeLayout;", "setBackgroundView", "(Landroid/widget/RelativeLayout;)V", "cardView", "Landroidx/cardview/widget/CardView;", "getCardView", "()Landroidx/cardview/widget/CardView;", "setCardView", "(Landroidx/cardview/widget/CardView;)V", "containerView", "getContainerView", "setContainerView", "dialog", "Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "getDialog", "()Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;", "setDialog", "(Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;)V", "dialogScrollView", "Landroid/widget/ScrollView;", "getDialogScrollView", "()Landroid/widget/ScrollView;", "setDialogScrollView", "(Landroid/widget/ScrollView;)V", "messageTextView", "getMessageTextView", "setMessageTextView", "adjustDialogLayoutParams", "", "attachDialog", "createCardView", "onFinishInflate", "setMessage", "res", "", "text", "", "typeface", "Landroid/graphics/Typeface;", "applySettings", "Lkotlin/Function1;", "Lcom/xuehai/launcher/reminder/dialog/DialogMessageSettings;", "Lkotlin/ExtensionFunctionType;", "(Lcom/xuehai/launcher/reminder/dialog/MaterialDialog;Ljava/lang/Integer;Ljava/lang/CharSequence;Landroid/graphics/Typeface;Lkotlin/jvm/functions/Function1;)V", "setViewEnabled", "layout", "Landroid/view/ViewGroup;", "enabled", "", "setupBackground", "setupCardBehaviour", "setupSubviews", "startDismissAnimation", "startPresentAnimation", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DialogLayout extends RelativeLayout {
    public Map<Integer, View> _$_findViewCache;
    public TextView actionView;
    public TextView actionViewOk;
    public RelativeLayout backgroundView;
    public CardView cardView;
    public RelativeLayout containerView;
    public MaterialDialog dialog;
    public ScrollView dialogScrollView;
    public TextView messageTextView;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/xuehai/launcher/reminder/dialog/internal/DialogLayout$startDismissAnimation$1", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass1 implements Animation.AnimationListener {
        AnonymousClass1() {
        }

        private static final void m1175onAnimationEnd$lambda0(DialogLayout dialogLayout) {
            Intrinsics.checkNotNullParameter(dialogLayout, "this$0");
            dialogLayout.getDialog().dismiss();
        }

        @Override
        public void onAnimationEnd(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Handler handler = new Handler();
            final DialogLayout dialogLayout = DialogLayout.this;
            handler.post(new Runnable() {
                @Override
                public final void run() {
                    DialogLayout.AnonymousClass1.m1175onAnimationEnd$lambda0(dialogLayout);
                }
            });
        }

        @Override
        public void onAnimationRepeat(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override
        public void onAnimationStart(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    public DialogLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
    }

    private final void adjustDialogLayoutParams() {
        ViewGroup.LayoutParams layoutParams = getContainerView().getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        int screenWidth = ScreenUtils.INSTANCE.getScreenWidth(getDialog().getWindowContext());
        layoutParams2.width = Math.min(screenWidth + 0, screenWidth);
        layoutParams2.addRule(14, -1);
        layoutParams2.setMargins(0, 0, 0, 0);
        getContainerView().setLayoutParams(layoutParams2);
    }

    private final void createCardView() {
        adjustDialogLayoutParams();
        setupCardBehaviour();
    }

    private static final void m1172onFinishInflate$lambda0(DialogLayout dialogLayout, View view) {
        Intrinsics.checkNotNullParameter(dialogLayout, "this$0");
        MaterialDialog dialog = dialogLayout.getDialog();
        if (dialog != null) {
            dialog.onActionButtonClicked$component_studentToBRelease();
        }
    }

    private static final void m1173onFinishInflate$lambda1(DialogLayout dialogLayout, View view) {
        Intrinsics.checkNotNullParameter(dialogLayout, "this$0");
        MaterialDialog dialog = dialogLayout.getDialog();
        if (dialog != null) {
            dialog.onOkActionButtonClicked$component_studentToBRelease();
        }
    }

    private final void setViewEnabled(ViewGroup layout, boolean enabled) {
        layout.setEnabled(enabled);
        int childCount = layout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = layout.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                setViewEnabled((ViewGroup) childAt, enabled);
            } else {
                childAt.setEnabled(enabled);
            }
        }
    }

    private final void setupBackground() {
        getBackgroundView().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DialogLayout.m1174setupBackground$lambda4(this.f$0, view);
            }
        });
        getBackgroundView().setGravity(48);
        MDUtil mDUtil = MDUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Drawable drawableResolveDrawable$default = MDUtil.resolveDrawable$default(mDUtil, context, null, Integer.valueOf(R.attr.md_button_selector), null, 10, null);
        if (Build.VERSION.SDK_INT >= 21 && (drawableResolveDrawable$default instanceof RippleDrawable)) {
            MDUtil mDUtil2 = MDUtil.INSTANCE;
            MDUtil mDUtil3 = MDUtil.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            int iResolveColor$default = MDUtil.resolveColor$default(mDUtil3, context2, null, Integer.valueOf(R.attr.md_ripple_color), new Function0<Integer>() {
                {
                    super(0);
                }

                @Override
                public final Integer invoke() {
                    MDUtil mDUtil4 = MDUtil.INSTANCE;
                    Context context3 = DialogLayout.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "context");
                    return Integer.valueOf(ColorsKt.adjustAlpha(MDUtil.resolveColor$default(mDUtil4, context3, null, Integer.valueOf(R.attr.colorPrimary), null, 10, null), 0.12f));
                }
            }, 2, null);
            if (iResolveColor$default != 0) {
                ((RippleDrawable) drawableResolveDrawable$default).setColor(ColorStateList.valueOf(iResolveColor$default));
            }
        }
        getActionView().setBackground(drawableResolveDrawable$default);
        getActionViewOk().setBackground(drawableResolveDrawable$default);
    }

    private static final void m1174setupBackground$lambda4(DialogLayout dialogLayout, View view) {
        Intrinsics.checkNotNullParameter(dialogLayout, "this$0");
        if (dialogLayout.getDialog().getCancelable()) {
            dialogLayout.getDialog().dismiss();
        }
    }

    private final void setupCardBehaviour() {
        getDialogScrollView().setOnTouchListener(new SwipeToHideViewListener(getCardView(), getDialog().getCancelable(), new SwipeToHideViewListener.SwipeToHideCompletionListener() {
            @Override
            public void viewDismissed() {
                this.this$0.getDialog().dismiss();
            }
        }));
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void attachDialog(MaterialDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        setDialog(dialog);
    }

    public final TextView getActionView() {
        TextView textView = this.actionView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("actionView");
        return null;
    }

    public final TextView getActionViewOk() {
        TextView textView = this.actionViewOk;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("actionViewOk");
        return null;
    }

    public final RelativeLayout getBackgroundView() {
        RelativeLayout relativeLayout = this.backgroundView;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
        return null;
    }

    public final CardView getCardView() {
        CardView cardView = this.cardView;
        if (cardView != null) {
            return cardView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardView");
        return null;
    }

    public final RelativeLayout getContainerView() {
        RelativeLayout relativeLayout = this.containerView;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("containerView");
        return null;
    }

    public final MaterialDialog getDialog() {
        MaterialDialog materialDialog = this.dialog;
        if (materialDialog != null) {
            return materialDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialog");
        return null;
    }

    public final ScrollView getDialogScrollView() {
        ScrollView scrollView = this.dialogScrollView;
        if (scrollView != null) {
            return scrollView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialogScrollView");
        return null;
    }

    public final TextView getMessageTextView() {
        TextView textView = this.messageTextView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
        return null;
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.notification_background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.notification_background)");
        setBackgroundView((RelativeLayout) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.notification_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.notification_container)");
        setContainerView((RelativeLayout) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.notification_scrollview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.notification_scrollview)");
        setDialogScrollView((ScrollView) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.notification_cardview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.notification_cardview)");
        setCardView((CardView) viewFindViewById4);
        View viewFindViewById5 = findViewById(R.id.tv_message_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.tv_message_text)");
        setMessageTextView((TextView) viewFindViewById5);
        View viewFindViewById6 = findViewById(R.id.tv_message_action);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(R.id.tv_message_action)");
        setActionView((TextView) viewFindViewById6);
        View viewFindViewById7 = findViewById(R.id.tv_message_action_ok);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(R.id.tv_message_action_ok)");
        setActionViewOk((TextView) viewFindViewById7);
        getActionView().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DialogLayout.m1172onFinishInflate$lambda0(this.f$0, view);
            }
        });
        getActionViewOk().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DialogLayout.m1173onFinishInflate$lambda1(this.f$0, view);
            }
        });
    }

    public final void setActionView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.actionView = textView;
    }

    public final void setActionViewOk(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.actionViewOk = textView;
    }

    public final void setBackgroundView(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.backgroundView = relativeLayout;
    }

    public final void setCardView(CardView cardView) {
        Intrinsics.checkNotNullParameter(cardView, "<set-?>");
        this.cardView = cardView;
    }

    public final void setContainerView(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.containerView = relativeLayout;
    }

    public final void setDialog(MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "<set-?>");
        this.dialog = materialDialog;
    }

    public final void setDialogScrollView(ScrollView scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "<set-?>");
        this.dialogScrollView = scrollView;
    }

    public final void setMessage(MaterialDialog dialog, Integer res, CharSequence text, Typeface typeface, Function1<? super DialogMessageSettings, Unit> applySettings) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        TextView messageTextView = getMessageTextView();
        Intrinsics.checkNotNull(messageTextView);
        DialogMessageSettings dialogMessageSettings = new DialogMessageSettings(dialog, messageTextView);
        if (applySettings != null) {
            applySettings.invoke(dialogMessageSettings);
        }
        TextView messageTextView2 = getMessageTextView();
        if (messageTextView2 != null) {
            if (typeface != null) {
                messageTextView2.setTypeface(typeface);
            }
            MDUtil.maybeSetTextColor$default(MDUtil.INSTANCE, messageTextView2, dialog.getWindowContext(), Integer.valueOf(R.attr.md_color_content), null, 4, null);
            dialogMessageSettings.setText$component_studentToBRelease(res, text);
        }
    }

    public final void setMessageTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.messageTextView = textView;
    }

    public final void setViewEnabled(boolean enabled) {
        setViewEnabled(getBackgroundView(), enabled);
    }

    public final void setupSubviews() {
        setupBackground();
        createCardView();
    }

    public final void startDismissAnimation() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getDialog().getWindowContext(), R.anim.dialog_dismiss_top);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(dialog.win….anim.dialog_dismiss_top)");
        animationLoadAnimation.setAnimationListener(new AnonymousClass1());
        getCardView().startAnimation(animationLoadAnimation);
    }

    public final void startPresentAnimation() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getDialog().getWindowContext(), R.anim.dialog_present_top);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(dialog.win….anim.dialog_present_top)");
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                DialogLayout.this.getDialog().alertPresented$component_studentToBRelease();
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        getCardView().startAnimation(animationLoadAnimation);
    }
}
