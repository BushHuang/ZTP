package com.xuehai.launcher.message.vm;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/message/vm/MessageDetailViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "message", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "getMessage", "()Landroidx/lifecycle/MutableLiveData;", "setMessage", "(Landroidx/lifecycle/MutableLiveData;)V", "isImagePage", "", "verifyIntent", "", "messageid", "", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageDetailViewModel extends AbsAndroidViewModel {
    private MutableLiveData<MessageEntity> message;

    public MessageDetailViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.message = new MutableLiveData<>();
    }

    private static final void m1129verifyIntent$lambda0(String str, MessageDetailViewModel messageDetailViewModel) {
        Intrinsics.checkNotNullParameter(messageDetailViewModel, "this$0");
        MessageEntity messageEntityQueryMessage = ModelFactory.getMessageModel().queryMessage(str);
        if (messageEntityQueryMessage != null) {
            LiveDataExtKt.set(messageDetailViewModel.message, messageEntityQueryMessage);
        } else {
            LiveDataExtKt.set(messageDetailViewModel.getShowMessage(), "消息已失效！");
            LiveDataExtKt.action(messageDetailViewModel.getFinish());
        }
    }

    public final MutableLiveData<MessageEntity> getMessage() {
        return this.message;
    }

    public final boolean isImagePage(MessageEntity message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return message.getType() == 1 && TextUtils.isEmpty(message.getUrl());
    }

    public final void setMessage(MutableLiveData<MessageEntity> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.message = mutableLiveData;
    }

    public final void verifyIntent(final String messageid) {
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                MessageDetailViewModel.m1129verifyIntent$lambda0(messageid, this);
            }
        });
    }
}
