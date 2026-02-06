package com.xuehai.launcher.common.base;

import android.content.Context;
import com.xh.xhcore.common.base.IBaseView;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H&J\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H&J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H&J\u001e\u0010\u0012\u001a\u00020\u00032\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/common/base/BaseView;", "Lcom/xh/xhcore/common/base/IBaseView;", "finish", "", "getContextCompat", "Landroid/content/Context;", "getDimen", "", "resId", "getString", "", "getStringArray", "", "(I)[Ljava/lang/String;", "showError", "message", "showProgress", "showToast", "startAct", "cls", "Ljava/lang/Class;", "isFinish", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface BaseView extends IBaseView {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void startAct$default(BaseView baseView, Class cls, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAct");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            baseView.startAct(cls, z);
        }
    }

    void finish();

    Context getContextCompat();

    int getDimen(int resId);

    String getString(int resId);

    String[] getStringArray(int resId);

    void showError(int resId);

    void showError(String message);

    void showProgress(int resId);

    void showToast(int resId);

    void startAct(Class<?> cls, boolean isFinish);
}
