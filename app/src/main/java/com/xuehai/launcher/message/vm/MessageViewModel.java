package com.xuehai.launcher.message.vm;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.data.entity.BaseMessage;
import com.xuehai.launcher.common.data.entity.EntryImpl;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.model.NotificationModel;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0018R)\u0010\u0005\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\n0\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/message/vm/MessageViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "appsNotificationInfos", "Landroidx/lifecycle/MutableLiveData;", "", "", "Lcom/xuehai/launcher/common/data/entity/AppNotification;", "", "getAppsNotificationInfos", "()Landroidx/lifecycle/MutableLiveData;", "messageModel", "Lcom/xuehai/launcher/common/model/MessageModel;", "notificationModel", "Lcom/xuehai/launcher/common/model/NotificationModel;", "selfNotificationInfo", "Lcom/xuehai/launcher/common/data/entity/BaseMessage;", "getSelfNotificationInfo", "showEmptyPage", "", "getShowEmptyPage", "refreshCenterData", "", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageViewModel extends AbsAndroidViewModel {
    private final MutableLiveData<List<Map.Entry<AppNotification, Integer>>> appsNotificationInfos;
    private final MessageModel messageModel;
    private final NotificationModel notificationModel;
    private final MutableLiveData<Map.Entry<BaseMessage, Integer>> selfNotificationInfo;
    private final MutableLiveData<Boolean> showEmptyPage;

    public MessageViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.notificationModel = ModelFactory.getNotificationModel();
        this.messageModel = ModelFactory.getMessageModel();
        this.selfNotificationInfo = new MutableLiveData<>();
        this.appsNotificationInfos = new MutableLiveData<>();
        this.showEmptyPage = new MutableLiveData<>();
    }

    private static final int m1131refreshCenterData$lambda1(Map.Entry entry, Map.Entry entry2) {
        if (((Number) entry.getValue()).intValue() > 0 && ((Number) entry2.getValue()).intValue() == 0) {
            return -1;
        }
        if (((Number) entry.getValue()).intValue() != 0 || ((Number) entry2.getValue()).intValue() <= 0) {
            return (int) (((AppNotification) entry2.getKey()).getMessageReceiveTime() - ((AppNotification) entry.getKey()).getMessageReceiveTime());
        }
        return 1;
    }

    public final MutableLiveData<List<Map.Entry<AppNotification, Integer>>> getAppsNotificationInfos() {
        return this.appsNotificationInfos;
    }

    public final MutableLiveData<Map.Entry<BaseMessage, Integer>> getSelfNotificationInfo() {
        return this.selfNotificationInfo;
    }

    public final MutableLiveData<Boolean> getShowEmptyPage() {
        return this.showEmptyPage;
    }

    public final void refreshCenterData() {
        ArrayList arrayList = new ArrayList();
        Map<String, Integer> noReadCountByPackageName = this.notificationModel.getNoReadCountByPackageName();
        List<AppNotification> latelyMessageByPackageName = this.notificationModel.getLatelyMessageByPackageName();
        int noReadMessagesCount = this.messageModel.getNoReadMessagesCount();
        MessageEntity latelyMessage = this.messageModel.getLatelyMessage();
        Integer num = noReadCountByPackageName.get(getApplication().getPackageName());
        int iIntValue = noReadMessagesCount + (num != null ? num.intValue() : 0);
        for (AppNotification appNotification : latelyMessageByPackageName) {
            if (!Intrinsics.areEqual(appNotification.getPackageName(), getApplication().getPackageName())) {
                Integer num2 = noReadCountByPackageName.get(appNotification.getPackageName());
                arrayList.add(new EntryImpl(appNotification, Integer.valueOf(num2 != null ? num2.intValue() : 0)));
            } else if (latelyMessage == null || latelyMessage.getMessageReceiveTime() < appNotification.getMessageReceiveTime()) {
                latelyMessage = appNotification;
            }
        }
        CollectionsKt.sortWith(arrayList, new Comparator() {
            @Override
            public final int compare(Object obj, Object obj2) {
                return MessageViewModel.m1131refreshCenterData$lambda1((Map.Entry) obj, (Map.Entry) obj2);
            }
        });
        if (latelyMessage == null && arrayList.size() == 0) {
            LiveDataExtKt.set(this.showEmptyPage, true);
            return;
        }
        LiveDataExtKt.set(this.selfNotificationInfo, new EntryImpl(latelyMessage, Integer.valueOf(iIntValue)));
        LiveDataExtKt.set(this.appsNotificationInfos, arrayList);
        LiveDataExtKt.set(this.showEmptyPage, false);
    }
}
