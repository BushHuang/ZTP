package com.xh.module.taskrewardstu.helper;

import android.view.View;
import com.xh.module.taskrewardstu.ext.XHEnvironmentExtKt;
import com.xh.module.taskrewardstu.helper.PlatformMainHelper;
import com.xh.module.taskrewardstu.mmkv.MMKVHelper;
import com.xh.response.libcommon.extension.ToastExtendKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/PlatformMainHelper;", "", "()V", "KEY_PAGER", "", "needEnterMain", "", "onViewSwitch", "", "view", "Landroid/view/View;", "switchEnterConfig", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PlatformMainHelper {
    public static final PlatformMainHelper INSTANCE = new PlatformMainHelper();
    public static final String KEY_PAGER = "platform-main-helper-can-enter-pager";

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<Integer, Unit> {
        final View $view;

        AnonymousClass1(View view) {
            super(1);
            this.$view = view;
        }

        private static final boolean m79invoke$lambda0(View view) {
            PlatformMainHelper.INSTANCE.switchEnterConfig();
            return true;
        }

        @Override
        public Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            View view = this.$view;
            if (view == null) {
                return;
            }
            view.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view2) {
                    return PlatformMainHelper.AnonymousClass1.m79invoke$lambda0(view2);
                }
            });
        }
    }

    private PlatformMainHelper() {
    }

    public final boolean needEnterMain() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        XHEnvironmentExtKt.onXHTestEnv(true, new Function1<Integer, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                booleanRef.element = MMKVHelper.getBoolean$default("platform-main-helper-can-enter-pager", false, null, 4, null);
            }
        });
        return booleanRef.element;
    }

    public final void onViewSwitch(View view) {
        XHEnvironmentExtKt.onXHTestEnv(true, new AnonymousClass1(view));
    }

    public final void switchEnterConfig() {
        boolean z = !needEnterMain();
        if (z) {
            ToastExtendKt.longToast$default("下次进来将会启动平台负一屏界面", false, 1, (Object) null);
        } else {
            ToastExtendKt.longToast$default("取消启动平台负一屏界面", false, 1, (Object) null);
        }
        MMKVHelper.put$default("platform-main-helper-can-enter-pager", Boolean.valueOf(z), null, 4, null);
    }
}
