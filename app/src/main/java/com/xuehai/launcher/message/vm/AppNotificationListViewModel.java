package com.xuehai.launcher.message.vm;

import android.app.Application;
import android.app.NotificationManager;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.NotificationModel;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\fJ\u0006\u0010!\u001a\u00020\u001fJ\b\u0010\"\u001a\u00020\u001fH\u0002J\u0006\u0010#\u001a\u00020\u001fJ\u0006\u0010$\u001a\u00020\u001fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006%"}, d2 = {"Lcom/xuehai/launcher/message/vm/AppNotificationListViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "loadMoreFinish", "Landroidx/lifecycle/MutableLiveData;", "", "getLoadMoreFinish", "()Landroidx/lifecycle/MutableLiveData;", "messageList", "", "Lcom/xuehai/launcher/common/data/entity/AppNotification;", "getMessageList", "notificationManager", "Landroid/app/NotificationManager;", "notificationModel", "Lcom/xuehai/launcher/common/model/NotificationModel;", "packageName", "", "getPackageName", "()Ljava/lang/String;", "setPackageName", "(Ljava/lang/String;)V", "readCount", "", "getReadCount", "()I", "setReadCount", "(I)V", "deleteItem", "", "item", "loadMore", "queryLocalDatas", "readAll", "refresh", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppNotificationListViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<Boolean> loadMoreFinish;
    private final MutableLiveData<List<AppNotification>> messageList;
    private final NotificationManager notificationManager;
    private final NotificationModel notificationModel;
    public String packageName;
    private int readCount;

    public AppNotificationListViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.notificationModel = ModelFactory.getNotificationModel();
        Object systemService = getApplication().getSystemService("notification");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        this.notificationManager = (NotificationManager) systemService;
        this.messageList = new MutableLiveData<>();
        this.loadMoreFinish = new MutableLiveData<>();
        this.readCount = 10;
    }

    private static final void m1122deleteItem$lambda4(AppNotificationListViewModel appNotificationListViewModel, AppNotification appNotification) {
        Intrinsics.checkNotNullParameter(appNotificationListViewModel, "this$0");
        Intrinsics.checkNotNullParameter(appNotification, "$item");
        appNotificationListViewModel.notificationModel.delete(appNotification);
    }

    private static final void m1125loadMore$lambda1(AppNotificationListViewModel appNotificationListViewModel) {
        Intrinsics.checkNotNullParameter(appNotificationListViewModel, "this$0");
        int i = appNotificationListViewModel.readCount + 10;
        appNotificationListViewModel.readCount = i;
        appNotificationListViewModel.queryLocalDatas();
        if (i == appNotificationListViewModel.readCount) {
            LiveDataExtKt.set(appNotificationListViewModel.loadMoreFinish, true);
        } else {
            LiveDataExtKt.set(appNotificationListViewModel.loadMoreFinish, false);
        }
    }

    private final void queryLocalDatas() {
        List<AppNotification> sortedNotificationList = this.notificationModel.getSortedNotificationList(getPackageName(), this.readCount);
        this.readCount = sortedNotificationList.size();
        LiveDataExtKt.set(this.messageList, sortedNotificationList);
    }

    private static final void m1126readAll$lambda3(AppNotificationListViewModel appNotificationListViewModel) {
        Intrinsics.checkNotNullParameter(appNotificationListViewModel, "this$0");
        appNotificationListViewModel.notificationModel.readAll(appNotificationListViewModel.getPackageName());
    }

    private static final void m1127refresh$lambda0(AppNotificationListViewModel appNotificationListViewModel) {
        Intrinsics.checkNotNullParameter(appNotificationListViewModel, "this$0");
        appNotificationListViewModel.queryLocalDatas();
    }

    public final void deleteItem(final AppNotification item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                AppNotificationListViewModel.m1122deleteItem$lambda4(this.f$0, item);
            }
        });
        if (!item.isMessageRead()) {
            this.notificationManager.cancel((int) item.getId().longValue());
        }
        BuryDetail.notificationDelete(getPackageName(), item.getMessageId());
    }

    public final MutableLiveData<Boolean> getLoadMoreFinish() {
        return this.loadMoreFinish;
    }

    public final MutableLiveData<List<AppNotification>> getMessageList() {
        return this.messageList;
    }

    public final String getPackageName() {
        String str = this.packageName;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("packageName");
        return null;
    }

    public final int getReadCount() {
        return this.readCount;
    }

    public final void loadMore() {
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                AppNotificationListViewModel.m1125loadMore$lambda1(this.f$0);
            }
        });
    }

    public final void readAll() {
        List list = (List) LiveDataExtKt.get(this.messageList);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AppNotification) it.next()).setMessageRead();
            }
        }
        MutableLiveData<List<AppNotification>> mutableLiveData = this.messageList;
        LiveDataExtKt.set(mutableLiveData, LiveDataExtKt.get(mutableLiveData));
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                AppNotificationListViewModel.m1126readAll$lambda3(this.f$0);
            }
        });
        BuryDetail.readAllClick(getPackageName());
    }

    public final void refresh() {
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                AppNotificationListViewModel.m1127refresh$lambda0(this.f$0);
            }
        });
    }

    public final void setPackageName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageName = str;
    }

    public final void setReadCount(int i) {
        this.readCount = i;
    }
}
