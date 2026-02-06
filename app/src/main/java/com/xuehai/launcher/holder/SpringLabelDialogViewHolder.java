package com.xuehai.launcher.holder;

import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.xuehai.launcher.animation.CustomAnimationDrawable;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.common.widget.dialog.DialogViewHolder;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.spring.SpringLabel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0012\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0017\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u0012\u0010\u0018\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/holder/SpringLabelDialogViewHolder;", "Lcom/xuehai/launcher/common/widget/dialog/DialogViewHolder;", "builder", "Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;", "springLabel", "Lcom/xuehai/launcher/data/spring/SpringLabel;", "closeListener", "Lkotlin/Function0;", "", "(Lcom/xuehai/launcher/common/widget/dialog/DialogProvider$Builder;Lcom/xuehai/launcher/data/spring/SpringLabel;Lkotlin/jvm/functions/Function0;)V", "ivSpringLabel", "Landroid/widget/ImageView;", "ivSpringLabelClose", "measure", "dialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "startAnimClose", "startAnimOpen", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SpringLabelDialogViewHolder extends DialogViewHolder {
    private Function0<Unit> closeListener;
    private ImageView ivSpringLabel;
    private ImageView ivSpringLabelClose;
    private final SpringLabel springLabel;

    public SpringLabelDialogViewHolder(DialogProvider.Builder builder, SpringLabel springLabel, Function0<Unit> function0) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(springLabel, "springLabel");
        this.springLabel = springLabel;
        this.closeListener = function0;
    }

    public SpringLabelDialogViewHolder(DialogProvider.Builder builder, SpringLabel springLabel, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder, springLabel, (i & 4) != 0 ? null : function0);
    }

    @Override
    public void measure(Dialog dialog) {
        Window window;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-2, -2);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.dialog_spring_label, container, false);
        this.ivSpringLabel = (ImageView) viewInflate.findViewById(R.id.iv_spring_label);
        this.ivSpringLabelClose = (ImageView) viewInflate.findViewById(R.id.iv_spring_label_close);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return viewInflate;
    }

    @Override
    public void onViewCreated(final Dialog dialog) throws Resources.NotFoundException {
        ImageView imageView = this.ivSpringLabelClose;
        if (imageView != null) {
            ViewExtKt.onClick(imageView, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) throws Resources.NotFoundException {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(view, "it");
                    SpringLabelDialogViewHolder.this.startAnimClose(dialog);
                }
            });
        }
        startAnimOpen(dialog);
    }

    public final void startAnimClose(final Dialog dialog) throws Resources.NotFoundException {
        ImageView imageView = this.ivSpringLabelClose;
        if (imageView != null) {
            ViewExtKt.invisible(imageView);
        }
        ImageView imageView2 = this.ivSpringLabel;
        if (imageView2 != null) {
            Drawable drawable = imageView2.getResources().getDrawable(R.drawable.anim_spring_label_close, null);
            if (drawable == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
            }
            CustomAnimationDrawable customAnimationDrawable = new CustomAnimationDrawable((AnimationDrawable) drawable, null, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    MyLog.i("[Lc]::spring_label", "startAnimClose()完毕！");
                    Dialog dialog2 = dialog;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                    }
                    Function0 function0 = this.closeListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }, 2, null);
            imageView2.setBackground(customAnimationDrawable);
            customAnimationDrawable.start();
        }
    }

    public final void startAnimOpen(Dialog dialog) throws Resources.NotFoundException {
        ImageView imageView = this.ivSpringLabelClose;
        if (imageView != null) {
            ViewExtKt.invisible(imageView);
        }
        ImageView imageView2 = this.ivSpringLabel;
        if (imageView2 != null) {
            Drawable drawable = imageView2.getResources().getDrawable(R.drawable.anim_spring_label_open, null);
            if (drawable == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
            }
            CustomAnimationDrawable customAnimationDrawable = new CustomAnimationDrawable((AnimationDrawable) drawable, null, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    MyLog.i("[Lc]::spring_label", "startAnimOpen()完毕！");
                    ImageView imageView3 = this.this$0.ivSpringLabel;
                    if (imageView3 != null) {
                        imageView3.setBackgroundResource(this.this$0.springLabel.getBg());
                    }
                    ImageView imageView4 = this.this$0.ivSpringLabelClose;
                    if (imageView4 != null) {
                        ViewExtKt.visible(imageView4);
                    }
                }
            }, 2, null);
            imageView2.setBackground(customAnimationDrawable);
            customAnimationDrawable.start();
        }
    }
}
