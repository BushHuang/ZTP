package com.xuehai.launcher.message.vm;

import android.app.Application;
import android.app.NotificationManager;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.data.entity.BaseMessage;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.NotificationModel;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\u001fJ\b\u0010#\u001a\u00020\u001fH\u0002J\u0006\u0010$\u001a\u00020\u001fJ\u0010\u0010%\u001a\u00020\u001f2\b\b\u0002\u0010&\u001a\u00020\u0007J\u0006\u0010'\u001a\u00020\u001fJ\u000e\u0010(\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006)"}, d2 = {"Lcom/xuehai/launcher/message/vm/SelfNotificationListViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "loadMoreFinish", "Landroidx/lifecycle/MutableLiveData;", "", "getLoadMoreFinish", "()Landroidx/lifecycle/MutableLiveData;", "messageList", "", "Lcom/xuehai/launcher/common/data/entity/BaseMessage;", "getMessageList", "messageModel", "Lcom/xuehai/launcher/common/model/MessageModel;", "notificationManager", "Landroid/app/NotificationManager;", "notificationModel", "Lcom/xuehai/launcher/common/model/NotificationModel;", "packageName", "", "getPackageName", "()Ljava/lang/String;", "readCount", "", "getReadCount", "()I", "setReadCount", "(I)V", "deleteItem", "", "item", "Lcom/xuehai/launcher/common/data/entity/AppNotification;", "loadMore", "queryLocalDatas", "readAll", "refresh", "resetQueryCount", "reqRemoteMessageList", "setMessageHasRead", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SelfNotificationListViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<Boolean> loadMoreFinish;
    private final MutableLiveData<List<BaseMessage>> messageList;
    private final MessageModel messageModel;
    private final NotificationManager notificationManager;
    private final NotificationModel notificationModel;
    private final String packageName;
    private int readCount;

    public SelfNotificationListViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.notificationModel = ModelFactory.getNotificationModel();
        this.messageModel = ModelFactory.getMessageModel();
        Object systemService = getApplication().getSystemService("notification");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        this.notificationManager = (NotificationManager) systemService;
        this.messageList = new MutableLiveData<>();
        this.loadMoreFinish = new MutableLiveData<>();
        String packageName = getApplication().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getApplication<Application>().packageName");
        this.packageName = packageName;
        this.readCount = 10;
    }

    private static final void m1132deleteItem$lambda7(SelfNotificationListViewModel selfNotificationListViewModel, AppNotification appNotification) {
        Intrinsics.checkNotNullParameter(selfNotificationListViewModel, "this$0");
        Intrinsics.checkNotNullParameter(appNotification, "$item");
        selfNotificationListViewModel.notificationModel.delete(appNotification);
    }

    private static final void m1135loadMore$lambda2(SelfNotificationListViewModel selfNotificationListViewModel) {
        Intrinsics.checkNotNullParameter(selfNotificationListViewModel, "this$0");
        int i = selfNotificationListViewModel.readCount + 10;
        selfNotificationListViewModel.readCount = i;
        selfNotificationListViewModel.queryLocalDatas();
        if (i == selfNotificationListViewModel.readCount) {
            LiveDataExtKt.set(selfNotificationListViewModel.loadMoreFinish, true);
        } else {
            LiveDataExtKt.set(selfNotificationListViewModel.loadMoreFinish, false);
        }
    }

    private final void queryLocalDatas() {
        List<AppNotification> sortedNotificationList = this.notificationModel.getSortedNotificationList(this.packageName, Integer.MAX_VALUE);
        List<MessageEntity> sortedMessageList = this.messageModel.getSortedMessageList(this.readCount);
        this.readCount = sortedMessageList.size();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(sortedNotificationList);
        arrayList.addAll(sortedMessageList);
        CollectionsKt.sortWith(arrayList, new Comparator() {
            @Override
            public final int compare(Object obj, Object obj2) {
                return SelfNotificationListViewModel.m1136queryLocalDatas$lambda0((BaseMessage) obj, (BaseMessage) obj2);
            }
        });
        LiveDataExtKt.set(this.messageList, arrayList);
    }

    private static final int m1136queryLocalDatas$lambda0(BaseMessage baseMessage, BaseMessage baseMessage2) {
        if (baseMessage.isMessageRead() && !baseMessage2.isMessageRead()) {
            return 1;
        }
        if (baseMessage.isMessageRead() || !baseMessage2.isMessageRead()) {
            return (int) (baseMessage2.getMessageReceiveTime() - baseMessage.getMessageReceiveTime());
        }
        return -1;
    }

    private static final void m1137readAll$lambda6(SelfNotificationListViewModel selfNotificationListViewModel) throws JSONException {
        Intrinsics.checkNotNullParameter(selfNotificationListViewModel, "this$0");
        selfNotificationListViewModel.notificationModel.readAll(selfNotificationListViewModel.packageName);
        List<MessageEntity> unreadMessages = selfNotificationListViewModel.messageModel.getUnreadMessages();
        if (!unreadMessages.isEmpty()) {
            List<MessageEntity> list = unreadMessages;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((MessageEntity) it.next()).setReadStatus(1);
            }
            selfNotificationListViewModel.messageModel.batchSaveMessages(unreadMessages);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (MessageEntity messageEntity : list) {
                arrayList.add(new BuryDetail.ReadMessageBuryDetailBean(messageEntity.getRealId(), messageEntity.getTitle()));
            }
            BuryDetail.readMessage(arrayList);
        }
    }

    public static void refresh$default(SelfNotificationListViewModel selfNotificationListViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        selfNotificationListViewModel.refresh(z);
    }

    private static final void m1138refresh$lambda1(boolean z, SelfNotificationListViewModel selfNotificationListViewModel) {
        Intrinsics.checkNotNullParameter(selfNotificationListViewModel, "this$0");
        if (z) {
            selfNotificationListViewModel.readCount = 10;
        }
        selfNotificationListViewModel.queryLocalDatas();
    }

    private static final void m1139setMessageHasRead$lambda8(SelfNotificationListViewModel selfNotificationListViewModel, AppNotification appNotification) {
        Intrinsics.checkNotNullParameter(selfNotificationListViewModel, "this$0");
        Intrinsics.checkNotNullParameter(appNotification, "$item");
        selfNotificationListViewModel.notificationModel.read(appNotification);
    }

    public final void deleteItem(final AppNotification item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                SelfNotificationListViewModel.m1132deleteItem$lambda7(this.f$0, item);
            }
        });
        if (!item.isMessageRead()) {
            this.notificationManager.cancel((int) item.getId().longValue());
        }
        BuryDetail.notificationDelete(this.packageName, item.getMessageId());
    }

    public final MutableLiveData<Boolean> getLoadMoreFinish() {
        return this.loadMoreFinish;
    }

    public final MutableLiveData<List<BaseMessage>> getMessageList() {
        return this.messageList;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getReadCount() {
        return this.readCount;
    }

    public final void loadMore() {
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                SelfNotificationListViewModel.m1135loadMore$lambda2(this.f$0);
            }
        });
    }

    public final void readAll() {
        List<BaseMessage> list = (List) LiveDataExtKt.get(this.messageList);
        if (list != null) {
            for (BaseMessage baseMessage : list) {
                if (baseMessage instanceof AppNotification) {
                    ((AppNotification) baseMessage).setMessageRead();
                } else if (baseMessage instanceof MessageEntity) {
                    ((MessageEntity) baseMessage).setReadStatus(1);
                }
            }
        }
        MutableLiveData<List<BaseMessage>> mutableLiveData = this.messageList;
        LiveDataExtKt.set(mutableLiveData, LiveDataExtKt.get(mutableLiveData));
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() throws JSONException {
                SelfNotificationListViewModel.m1137readAll$lambda6(this.f$0);
            }
        });
        BuryDetail.readAllClick(this.packageName);
    }

    public final void refresh(final boolean resetQueryCount) {
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                SelfNotificationListViewModel.m1138refresh$lambda1(resetQueryCount, this);
            }
        });
    }

    public final void reqRemoteMessageList() {
        LiveDataExtKt.set(getDataLoading(), true);
        ModelFactory.getMessageModel().reqRemoteMessageList(false).subscribe(new MyObserver<List<? extends MessageEntity>>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                SelfNotificationListViewModel.refresh$default(SelfNotificationListViewModel.this, false, 1, null);
                LiveDataExtKt.set(SelfNotificationListViewModel.this.getShowMessage(), "更新消息通知失败:\n " + e.getMessage());
                LiveDataExtKt.set(SelfNotificationListViewModel.this.getDataLoading(), false);
            }

            @Override
            public void onNext(List<? extends MessageEntity> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                SelfNotificationListViewModel.this.refresh(true);
                LiveDataExtKt.set(SelfNotificationListViewModel.this.getDataLoading(), false);
            }
        });
    }

    public final void setMessageHasRead(final AppNotification item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                SelfNotificationListViewModel.m1139setMessageHasRead$lambda8(this.f$0, item);
            }
        });
        this.notificationManager.cancel((int) item.getId().longValue());
    }

    public final void setReadCount(int i) {
        this.readCount = i;
    }
}
