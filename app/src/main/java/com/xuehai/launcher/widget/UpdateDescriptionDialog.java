package com.xuehai.launcher.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.xuehai.launcher.AppConfiguration;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.AppUpdateExplain;
import com.xuehai.launcher.platform.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/widget/UpdateDescriptionDialog;", "", "context", "Landroid/content/Context;", "explain", "Lcom/xuehai/launcher/common/data/entity/AppUpdateExplain;", "(Landroid/content/Context;Lcom/xuehai/launcher/common/data/entity/AppUpdateExplain;)V", "dialog", "Landroid/app/Dialog;", "show", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UpdateDescriptionDialog {
    private final Dialog dialog;

    public UpdateDescriptionDialog(Context context, AppUpdateExplain appUpdateExplain) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appUpdateExplain, "explain");
        this.dialog = new Dialog(context, R.style.TransparentDialog);
        View viewInflate = View.inflate(context, R.layout.app_dialog_update_explain, null);
        this.dialog.setContentView(viewInflate);
        this.dialog.setCancelable(false);
        String appVersion = ClientConfig.INSTANCE.getAppVersion();
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvTitle);
        StringBuilder sb = new StringBuilder();
        String strSubstring = appVersion.substring(0, Math.max(appVersion.length() - 10, 0));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append("版本更新说明");
        textView.setText(sb.toString());
        ((TextView) viewInflate.findViewById(R.id.tvContent)).setText(appUpdateExplain.getExplain());
        ((TextView) viewInflate.findViewById(R.id.tvHint)).setText(appUpdateExplain.getAssist());
        ((TextView) viewInflate.findViewById(R.id.tvSure)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) throws Throwable {
                UpdateDescriptionDialog.m1502_init_$lambda0(this.f$0, view);
            }
        });
    }

    private static final void m1502_init_$lambda0(UpdateDescriptionDialog updateDescriptionDialog, View view) throws Throwable {
        Intrinsics.checkNotNullParameter(updateDescriptionDialog, "this$0");
        AppConfiguration.saveUpdateExplainVersion(String.valueOf(BaseApplication.INSTANCE.getInstance().getVersionCode()));
        updateDescriptionDialog.dialog.dismiss();
    }

    public final void show() {
        this.dialog.show();
    }
}
