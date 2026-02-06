package com.xuehai.launcher.message.util;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.glide.GlideRoundTransform;
import com.xuehai.launcher.message.R;
import com.zaze.utils.DisplayUtil;
import com.zaze.utils.date.DateUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J&\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/message/util/MessageDialogUtils;", "", "()V", "showAdvertDialog", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "messageEntity", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "showAlertDialog", "", "callback", "Lkotlin/Function0;", "showImageDialog", "showMessageDialog", "showTextDialog", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageDialogUtils {
    public static final MessageDialogUtils INSTANCE = new MessageDialogUtils();

    private MessageDialogUtils() {
    }

    @JvmStatic
    public static final Dialog showAdvertDialog(final Context context, final MessageEntity messageEntity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageEntity, "messageEntity");
        final Dialog dialog = new Dialog(context, R.style.TransparentDialog);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.message_advert_dialog, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.messageAdvertDialogTitleTv)).setText("你收到一份问卷");
        ((TextView) viewInflate.findViewById(R.id.messageAdvertDialogContentTv)).setText("截止时间：" + DateUtil.timeMillisToString$default(messageEntity.getNoticeStopTime(), "yyyy年MM月dd日HH:mm", null, 4, null) + "\n问卷可在平台的消息中心内查看");
        ((TextView) viewInflate.findViewById(R.id.messageAdvertDialogCancelTv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MessageDialogUtils.m1110showAdvertDialog$lambda2$lambda0(dialog, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.messageAdvertDialogSureTv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MessageDialogUtils.m1111showAdvertDialog$lambda2$lambda1(messageEntity, context, dialog, view);
            }
        });
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout((int) DisplayUtil.pxFromDp$default(480.0f, null, 2, null), -2);
        }
        dialog.show();
        return dialog;
    }

    private static final void m1110showAdvertDialog$lambda2$lambda0(Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
        MessageManager.INSTANCE.clearMessageShow();
    }

    private static final void m1111showAdvertDialog$lambda2$lambda1(MessageEntity messageEntity, Context context, Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(messageEntity, "$messageEntity");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        MessageUtil.skipToDetailActivity$default(MessageUtil.INSTANCE, messageEntity, context, false, 4, null);
        dialog.dismiss();
        MessageManager.INSTANCE.clearMessageShow();
    }

    @JvmStatic
    public static final void showAlertDialog(Context context, final MessageEntity messageEntity, final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageEntity, "messageEntity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Dialog dialog = new Dialog(context, R.style.TransparentDialog);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.message_text_dialog2, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.messageTextDialogTitleTv)).setText(messageEntity.getTitle());
        ((TextView) viewInflate.findViewById(R.id.messageTextDialogContentTv)).setText(messageEntity.getDocument());
        View viewFindViewById = viewInflate.findViewById(R.id.messageTextDialogCancelTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<TextView>(R…essageTextDialogCancelTv)");
        ViewExtKt.gone(viewFindViewById);
        View viewFindViewById2 = viewInflate.findViewById(R.id.split_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById<View>(R.id.split_line)");
        ViewExtKt.gone(viewFindViewById2);
        TextView textView = (TextView) viewInflate.findViewById(R.id.messageTextDialogSureTv);
        textView.setText("我知道了");
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MessageDialogUtils.m1112showAlertDialog$lambda8$lambda7$lambda6(messageEntity, callback, dialog, view);
            }
        });
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        dialog.show();
    }

    private static final void m1112showAlertDialog$lambda8$lambda7$lambda6(MessageEntity messageEntity, Function0 function0, Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(messageEntity, "$messageEntity");
        Intrinsics.checkNotNullParameter(function0, "$callback");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        MessageManager.INSTANCE.setReadStatus(messageEntity);
        function0.invoke();
        dialog.dismiss();
    }

    @JvmStatic
    public static final Dialog showImageDialog(final Context context, final MessageEntity messageEntity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageEntity, "messageEntity");
        final Dialog dialog = new Dialog(context, R.style.TransparentDialog);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.message_image_dialog, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.messageImageDialogIv);
        final View viewFindViewById = viewInflate.findViewById(R.id.messageImageDialogErrorLayout);
        RequestManager requestManagerWith = Glide.with(context);
        String image = messageEntity.getImage();
        if (image == null) {
            image = "";
        }
        requestManagerWith.load(image).transform(new GlideRoundTransform(context, com.xh.view.util.DisplayUtil.dp2px(context, 8.0f))).placeholder(R.drawable.bg_corner_loding).diskCacheStrategy(DiskCacheStrategy.SOURCE).listener((RequestListener<? super String, GlideDrawable>) new RequestListener<String, GlideDrawable>() {
            @Override
            public boolean onException(Exception e, String model, Target<GlideDrawable> target, boolean isFirstResource) {
                MyLog.d("[Lc]::Debug", "消息图片加载失败" + model);
                viewFindViewById.setVisibility(0);
                return true;
            }

            @Override
            public boolean onResourceReady(GlideDrawable resource, String model, Target<GlideDrawable> target, boolean isFromMemoryCache, boolean isFirstResource) {
                return false;
            }
        }).into(imageView);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MessageDialogUtils.m1114showImageDialog$lambda9(messageEntity, context, dialog, view);
            }
        });
        ((ImageView) viewInflate.findViewById(R.id.ivCancel)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MessageDialogUtils.m1113showImageDialog$lambda10(dialog, view);
            }
        });
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        dialog.show();
        if (TextUtils.isEmpty(messageEntity.getUrl())) {
            MessageManager.INSTANCE.setReadStatus(messageEntity);
        }
        return dialog;
    }

    private static final void m1113showImageDialog$lambda10(Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
        MessageManager.INSTANCE.clearMessageShow();
    }

    private static final void m1114showImageDialog$lambda9(MessageEntity messageEntity, Context context, Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(messageEntity, "$messageEntity");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        if (TextUtils.isEmpty(messageEntity.getUrl())) {
            return;
        }
        MessageUtil.skipToDetailActivity$default(MessageUtil.INSTANCE, messageEntity, context, false, 4, null);
        dialog.dismiss();
        MessageManager.INSTANCE.clearMessageShow();
    }

    @JvmStatic
    public static final Dialog showTextDialog(final Context context, final MessageEntity messageEntity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageEntity, "messageEntity");
        final Dialog dialog = new Dialog(context, R.style.TransparentDialog);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.message_text_dialog, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.messageTextDialogTitleTv)).setText(messageEntity.getTitle());
        ((TextView) viewInflate.findViewById(R.id.messageTextDialogContentTv)).setText(messageEntity.getDocument());
        ((TextView) viewInflate.findViewById(R.id.messageTextDialogCancelTv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MessageDialogUtils.m1115showTextDialog$lambda5$lambda3(dialog, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.messageTextDialogSureTv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MessageDialogUtils.m1116showTextDialog$lambda5$lambda4(messageEntity, context, dialog, view);
            }
        });
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        dialog.show();
        return dialog;
    }

    private static final void m1115showTextDialog$lambda5$lambda3(Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
        MessageManager.INSTANCE.clearMessageShow();
    }

    private static final void m1116showTextDialog$lambda5$lambda4(MessageEntity messageEntity, Context context, Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(messageEntity, "$messageEntity");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        MessageUtil.skipToDetailActivity$default(MessageUtil.INSTANCE, messageEntity, context, false, 4, null);
        dialog.dismiss();
        MessageManager.INSTANCE.clearMessageShow();
    }

    public final void showMessageDialog(Context context, MessageEntity messageEntity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageEntity, "messageEntity");
        MyLog.d("[Lc]::Debug", "前台消息展示" + messageEntity);
        int type = messageEntity.getType();
        if (type == 0) {
            MyLog.d("[Lc]::Debug", "展示弹窗消息");
            showTextDialog(context, messageEntity);
            return;
        }
        if (type == 1) {
            MyLog.d("[Lc]::Debug", "展示图片消息");
            showImageDialog(context, messageEntity);
        } else if (type == 2) {
            MyLog.d("[Lc]::Debug", "展示详情消息");
            MessageUtil.INSTANCE.skipToDetailActivity(messageEntity, context, true);
        } else {
            if (type != 3) {
                return;
            }
            MyLog.d("[Lc]::Debug", "展示问卷消息");
            showAdvertDialog(context, messageEntity);
        }
    }
}
