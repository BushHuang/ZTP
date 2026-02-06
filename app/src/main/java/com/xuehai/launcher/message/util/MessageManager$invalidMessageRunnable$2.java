package com.xuehai.launcher.message.util;

import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Runnable;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class MessageManager$invalidMessageRunnable$2 extends Lambda implements Function0<Runnable> {
    public static final MessageManager$invalidMessageRunnable$2 INSTANCE = new MessageManager$invalidMessageRunnable$2();

    MessageManager$invalidMessageRunnable$2() {
        super(0);
    }

    private static final void m1118invoke$lambda1() {
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                MessageManager$invalidMessageRunnable$2.m1119invoke$lambda1$lambda0();
            }
        });
    }

    private static final void m1119invoke$lambda1$lambda0() {
        ModelFactory.getMessageModel().deleteExpireMessages();
    }

    @Override
    public final Runnable invoke() {
        return new Runnable() {
            @Override
            public final void run() {
                MessageManager$invalidMessageRunnable$2.m1118invoke$lambda1();
            }
        };
    }
}
