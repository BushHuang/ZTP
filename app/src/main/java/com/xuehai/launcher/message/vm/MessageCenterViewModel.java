package com.xuehai.launcher.message.vm;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/message/vm/MessageCenterViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "messageList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "getMessageList", "()Landroidx/lifecycle/MutableLiveData;", "messageModel", "Lcom/xuehai/launcher/common/model/MessageModel;", "getMessageModel", "()Lcom/xuehai/launcher/common/model/MessageModel;", "messageModel$delegate", "Lkotlin/Lazy;", "refreshList", "", "reqRemoteMessageList", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageCenterViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<List<MessageEntity>> messageList;

    private final Lazy messageModel;

    public MessageCenterViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.messageModel = LazyKt.lazy(new Function0<MessageModel>() {
            @Override
            public final MessageModel invoke() {
                return ModelFactory.getMessageModel();
            }
        });
        this.messageList = new MutableLiveData<>();
    }

    private final MessageModel getMessageModel() {
        return (MessageModel) this.messageModel.getValue();
    }

    private static final void m1128refreshList$lambda0(MessageCenterViewModel messageCenterViewModel) {
        Intrinsics.checkNotNullParameter(messageCenterViewModel, "this$0");
        LiveDataExtKt.set(messageCenterViewModel.messageList, messageCenterViewModel.getMessageModel().getAllMessages());
    }

    public final MutableLiveData<List<MessageEntity>> getMessageList() {
        return this.messageList;
    }

    public final void refreshList() {
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                MessageCenterViewModel.m1128refreshList$lambda0(this.f$0);
            }
        });
    }

    public final void reqRemoteMessageList() {
        MessageModel.DefaultImpls.reqRemoteMessageList$default(ModelFactory.getMessageModel(), false, 1, null).subscribe(new MyObserver<List<? extends MessageEntity>>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                MessageCenterViewModel.this.refreshList();
                LiveDataExtKt.set(MessageCenterViewModel.this.getShowMessage(), "更新消息通知失败:\n " + e.getMessage());
                LiveDataExtKt.set(MessageCenterViewModel.this.getDataLoading(), false);
            }

            @Override
            public void onNext(List<? extends MessageEntity> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                MessageCenterViewModel.this.refreshList();
                LiveDataExtKt.set(MessageCenterViewModel.this.getDataLoading(), false);
            }
        });
    }
}
