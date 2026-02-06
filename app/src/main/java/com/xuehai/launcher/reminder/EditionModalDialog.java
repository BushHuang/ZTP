package com.xuehai.launcher.reminder;

import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.reminder.dialog.ModalDialog;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/reminder/EditionModalDialog;", "Lcom/xuehai/launcher/reminder/dialog/ModalDialog;", "()V", "getThemeRes", "", "isDark", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EditionModalDialog extends ModalDialog {
    public static final EditionModalDialog INSTANCE = new EditionModalDialog();

    private EditionModalDialog() {
    }

    @Override
    public int getThemeRes(boolean isDark) {
        return ModelFactory.getViewPageModel().getPageTheme().getReminder();
    }
}
