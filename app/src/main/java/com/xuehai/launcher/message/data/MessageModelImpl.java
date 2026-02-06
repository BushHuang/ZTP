package com.xuehai.launcher.message.data;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.DayWords;
import com.xuehai.launcher.common.data.entity.DayWordsHistory;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.model.MessageModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.message.notification.NotificationEntity;
import com.xuehai.launcher.message.notification.NotificationUtil;
import com.xuehai.launcher.message.push.PushUtil;
import com.xuehai.launcher.message.util.MessageDialogUtils;
import com.xuehai.launcher.message.util.MessageManager;
import com.xuehai.launcher.message.util.MessageUtil;
import com.xuehai.provider.core.db.CPVDCacheData;
import com.xuehai.provider.core.dto.CPVDCache;
import com.zaze.utils.JsonUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0016\u0010\r\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0012\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bH\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0016J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150 H\u0016J\b\u0010!\u001a\u00020\u0015H\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0#H\u0016J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010%\u001a\u00020\u0015H\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0010\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001aH\u0016J\u0014\u0010)\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bH\u0016J\u0010\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0013H\u0016J\u0010\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0.H\u0016J\u0018\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0.2\u0006\u00100\u001a\u000201H\u0016J\u0018\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0.2\u0006\u00103\u001a\u000201H\u0016J(\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050.2\u0006\u00106\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00152\u0006\u00108\u001a\u00020\u0015H\u0016J0\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050.2\u0006\u0010:\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00152\u0006\u00108\u001a\u00020\u0015H\u0016J\u001c\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0<2\u0006\u0010=\u001a\u00020\u001aH\u0016J\u0010\u0010>\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0013H\u0016J\u0010\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\fH\u0016J\u001a\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\fH\u0016J\u0016\u0010E\u001a\b\u0012\u0004\u0012\u00020\b0<2\u0006\u0010B\u001a\u00020CH\u0016J\u0016\u0010F\u001a\u00020\b2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0010\u0010H\u001a\u00020\b2\u0006\u0010@\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/xuehai/launcher/message/data/MessageModelImpl;", "Lcom/xuehai/launcher/common/model/MessageModel;", "()V", "local", "Lcom/xuehai/launcher/message/data/MessageLocalDataSource;", "remote", "Lcom/xuehai/launcher/message/data/MessageRemoteDataSource;", "backupLocalMessageReadStatus", "", "batchDeleteMessages", "list", "", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "batchSaveMessages", "clearShownMessage", "deleteBackup", "deleteExpireMessages", "deleteMessage", "messageId", "", "findReadStatus", "", "readStatusList", "getAllMessages", "getBeAboutToExpireMessage", "onlyUnread", "", "getClientId", "getLatelyDayWord", "Lcom/xuehai/launcher/common/data/entity/DayWords;", "getLatelyMessage", "getMessageRedCount", "Lkotlinx/coroutines/flow/SharedFlow;", "getNoReadMessagesCount", "getShowMessage", "Landroidx/lifecycle/LiveData;", "getSortedMessageList", "count", "getUnreadMessages", "initializePushMessage", "force", "queryMessage", "readLocalBackupMessageReadStatus", "registerClient", "clientId", "reqDayWords", "Lkotlinx/coroutines/flow/Flow;", "reqDayWordsCollection", "historyId", "", "reqDayWordsDeleteCollection", "collectionId", "reqDayWordsFavorites", "Lcom/xuehai/launcher/common/data/entity/DayWordsHistory;", "sort", "page", "size", "reqDayWordsHistory", "year", "reqRemoteMessageList", "Lio/reactivex/Observable;", "showNotification", "saveClientId", "saveMessage", "message", "showMessage", "context", "Landroid/content/Context;", "messageEntity", "showNoReadNotification", "tryRecoverReadStatus", "result", "tryRemoveNotification", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageModelImpl implements MessageModel {
    private final MessageLocalDataSource local = new MessageLocalDataSource();
    private final MessageRemoteDataSource remote = new MessageRemoteDataSource();

    private final int findReadStatus(String messageId, List<String> readStatusList) {
        Iterator<T> it = readStatusList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual((String) it.next(), messageId)) {
                return 1;
            }
        }
        return 0;
    }

    private static final Long m1086reqRemoteMessageList$lambda1() {
        return Long.valueOf(ModelFactory.getVersionModel().getMessageListVersion());
    }

    private static final ObservableSource m1087reqRemoteMessageList$lambda2(Ref.LongRef longRef, MessageModelImpl messageModelImpl, Long l) {
        Intrinsics.checkNotNullParameter(longRef, "$version");
        Intrinsics.checkNotNullParameter(messageModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(l, "it");
        longRef.element = l.longValue();
        return messageModelImpl.remote.getRemoteMessageList(longRef.element);
    }

    private static final List m1088reqRemoteMessageList$lambda3(Ref.LongRef longRef, MessageModelImpl messageModelImpl, LResponse lResponse) throws ResponseException {
        Intrinsics.checkNotNullParameter(longRef, "$version");
        Intrinsics.checkNotNullParameter(messageModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (!lResponse.isSuccessful()) {
            throw new ResponseException(lResponse);
        }
        List<? extends MessageEntity> jsonToList = UtilExtKt.parseJsonToList(lResponse.getResponseBody(), MessageEntity.class);
        if (jsonToList == null) {
            jsonToList = CollectionsKt.emptyList();
        }
        if (longRef.element == 0) {
            messageModelImpl.tryRecoverReadStatus(jsonToList);
        }
        return jsonToList;
    }

    private static final List m1089reqRemoteMessageList$lambda5(MessageModelImpl messageModelImpl, List list) {
        Intrinsics.checkNotNullParameter(messageModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(list, "messageList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MessageEntity messageEntity = (MessageEntity) it.next();
            int status = messageEntity.getStatus();
            if (status == 0) {
                MyLog.d("[Lc]::Debug", "消息可用：" + messageEntity);
                messageEntity.setReceiveTime(jCurrentTimeMillis);
                arrayList.add(messageEntity);
                BuryDetail.receiverMessage(messageEntity.getRealId(), messageEntity.getTitle());
            } else if (status == 1) {
                MyLog.d("[Lc]::Debug", "消息被禁用: " + messageEntity);
                messageModelImpl.tryRemoveNotification(messageEntity);
                arrayList2.add(messageEntity);
            }
            messageModelImpl.batchSaveMessages(arrayList);
            messageModelImpl.batchDeleteMessages(arrayList2);
        }
        return list;
    }

    private static final List m1090reqRemoteMessageList$lambda6(MessageModelImpl messageModelImpl, List list) {
        Intrinsics.checkNotNullParameter(messageModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(list, "messageList");
        messageModelImpl.deleteExpireMessages();
        return list;
    }

    private static final List m1091reqRemoteMessageList$lambda7(List list) {
        Intrinsics.checkNotNullParameter(list, "messageList");
        ModelFactory.getVersionModel().updateMessageListVersion(MessageUtil.INSTANCE.getVersion(list));
        return list;
    }

    private static final List m1092reqRemoteMessageList$lambda8(MessageModelImpl messageModelImpl, boolean z, List list) {
        Intrinsics.checkNotNullParameter(messageModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(list, "it");
        MessageManager.INSTANCE.refreshRedPoint();
        MessageManager.INSTANCE.showMessage$module_message_studentToBRelease(messageModelImpl.getBeAboutToExpireMessage(true), z);
        MessageManager.INSTANCE.sendInvalidMessage$module_message_studentToBRelease();
        return list;
    }

    private static final Unit m1093showNoReadNotification$lambda12(NotificationEntity notificationEntity) {
        Intrinsics.checkNotNullParameter(notificationEntity, "it");
        return Unit.INSTANCE;
    }

    private final void tryRecoverReadStatus(List<? extends MessageEntity> result) {
        List<String> localBackupMessageReadStatus = readLocalBackupMessageReadStatus();
        if (!localBackupMessageReadStatus.isEmpty()) {
            MyLog.d("[Lc]::Log", "恢复消息已读状态");
            for (MessageEntity messageEntity : result) {
                String id = messageEntity.getId();
                if (id == null) {
                    id = "";
                }
                Intrinsics.checkNotNullExpressionValue(id, "message.id ?: \"\"");
                messageEntity.setReadStatus(findReadStatus(id, localBackupMessageReadStatus));
            }
            deleteBackup();
        }
    }

    private final void tryRemoveNotification(MessageEntity message) {
        BaseApplication companion = BaseApplication.INSTANCE.getInstance();
        String id = message.getId();
        NotificationUtil.cancel(companion, id != null ? id.hashCode() : 0);
    }

    @Override
    public void backupLocalMessageReadStatus() throws InterruptedException {
        this.local.backupLocalMessageReadStatus();
    }

    @Override
    public void batchDeleteMessages(List<? extends MessageEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.local.batchDeleteMessages(list);
    }

    @Override
    public void batchSaveMessages(List<? extends MessageEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.local.batchSaveMessages(list);
    }

    @Override
    public void clearShownMessage() {
        MessageManager.INSTANCE.clear();
        NotificationUtil.cancelAll(BaseApplication.INSTANCE.getInstance());
        PushUtil.INSTANCE.release();
    }

    @Override
    public void deleteBackup() {
        this.local.deleteBackup();
    }

    @Override
    public List<MessageEntity> deleteExpireMessages() {
        List<MessageEntity> expireMessages = this.local.getExpireMessages();
        if (!expireMessages.isEmpty()) {
            for (MessageEntity messageEntity : expireMessages) {
                MyLog.d("[Lc]::Debug", "消息过期，移除消息" + messageEntity);
                tryRemoveNotification(messageEntity);
            }
            batchDeleteMessages(expireMessages);
        }
        return expireMessages;
    }

    @Override
    public void deleteMessage(String messageId) {
        this.local.deleteMessage(messageId);
    }

    @Override
    public List<MessageEntity> getAllMessages() {
        return this.local.getAllMessages();
    }

    @Override
    public MessageEntity getBeAboutToExpireMessage(boolean onlyUnread) {
        return this.local.getBeAboutToExpireMessage(onlyUnread);
    }

    @Override
    public String getClientId() {
        String clientId = PushUtil.INSTANCE.getClientId();
        return clientId == null ? "" : clientId;
    }

    @Override
    public DayWords getLatelyDayWord() {
        return (DayWords) JsonUtil.parseJson(CPVDCacheData.getCacheValue(BaseApplication.INSTANCE.getInstance(), "dayWord"), DayWords.class);
    }

    @Override
    public MessageEntity getLatelyMessage() {
        return this.local.getLatelyMessage();
    }

    @Override
    public SharedFlow<Integer> getMessageRedCount() {
        return MessageManager.INSTANCE.getMessageRedCount();
    }

    @Override
    public int getNoReadMessagesCount() {
        return this.local.getNoReadMessagesCount();
    }

    @Override
    public LiveData<MessageEntity> getShowMessage() {
        return MessageManager.INSTANCE.getMessageShow();
    }

    @Override
    public List<MessageEntity> getSortedMessageList(int count) {
        return this.local.getSortedMessageList(count);
    }

    @Override
    public List<MessageEntity> getUnreadMessages() {
        return this.local.getUnreadMessages();
    }

    @Override
    public void initializePushMessage(boolean force) {
        PushUtil.INSTANCE.initialize(force);
    }

    @Override
    public MessageEntity queryMessage(String messageId) {
        return this.local.queryMessage(messageId);
    }

    @Override
    public List<String> readLocalBackupMessageReadStatus() {
        return this.local.readLocalBackupMessageReadStatus();
    }

    @Override
    public void registerClient(String clientId) throws JSONException {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        if (clientId.length() == 0) {
            MyLog.w("[Lc]::PushMsg", "clientId is null");
            return;
        }
        Account latelyAccount = ModelFactory.getAccountModel().getLatelyAccount();
        if (latelyAccount == null) {
            MyLog.w("[Lc]::PushMsg", "没有账号信息，不注册消息推送!!");
        } else if (latelyAccount.isDynamicCodeLogin()) {
            MyLog.w("[Lc]::PushMsg", "当前为动态码登录，不注册消息推送!!");
        } else {
            this.remote.registerClient(clientId);
        }
    }

    @Override
    public Flow<DayWords> reqDayWords() {
        final Flow<LResponse> flowReqDayWords = this.remote.reqDayWords();
        final Flow flowFlowOn = FlowKt.flowOn(new Flow<DayWords>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.message.data.MessageModelImpl$reqDayWords$$inlined$map$1$2", f = "MessageModelImpl.kt", i = {}, l = {228}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        LResponse lResponse = (LResponse) obj;
                        DayWords dayWords = lResponse.isSuccessful() ? (DayWords) JsonUtil.parseJson(lResponse.getResponseBody(), DayWords.class) : null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(dayWords, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super DayWords> flowCollector, Continuation continuation) {
                Object objCollect = flowReqDayWords.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher());
        return new Flow<DayWords>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;
                final MessageModelImpl this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.message.data.MessageModelImpl$reqDayWords$$inlined$map$2$2", f = "MessageModelImpl.kt", i = {}, l = {234}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, MessageModelImpl messageModelImpl) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = messageModelImpl;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        DayWords dayWords = (DayWords) obj;
                        if (dayWords != null) {
                            List<String> content = dayWords.getContent();
                            if (!(content == null || content.isEmpty()) && !dayWords.sameContent(this.this$0.getLatelyDayWord())) {
                                dayWords.setUpdateTime(System.currentTimeMillis());
                                CPVDCacheData.saveCache(BaseApplication.INSTANCE.getInstance(), new CPVDCache("dayWord", JsonUtil.objToJson(dayWords)));
                            }
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(dayWords, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super DayWords> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    @Override
    public Flow<DayWords> reqDayWordsCollection(long historyId) throws JSONException {
        final Flow<LResponse> flowReqDayWordsCollection = this.remote.reqDayWordsCollection(historyId);
        return FlowKt.flowOn(new Flow<DayWords>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.message.data.MessageModelImpl$reqDayWordsCollection$$inlined$map$1$2", f = "MessageModelImpl.kt", i = {}, l = {228}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        LResponse lResponse = (LResponse) obj;
                        DayWords dayWords = lResponse.isSuccessful() ? (DayWords) JsonUtil.parseJson(lResponse.getResponseBody(), DayWords.class) : null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(dayWords, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super DayWords> flowCollector, Continuation continuation) {
                Object objCollect = flowReqDayWordsCollection.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher());
    }

    @Override
    public Flow<DayWords> reqDayWordsDeleteCollection(long collectionId) {
        final Flow<LResponse> flowReqDayWordsDeleteCollection = this.remote.reqDayWordsDeleteCollection(collectionId);
        return FlowKt.flowOn(new Flow<DayWords>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.message.data.MessageModelImpl$reqDayWordsDeleteCollection$$inlined$map$1$2", f = "MessageModelImpl.kt", i = {}, l = {228}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        LResponse lResponse = (LResponse) obj;
                        DayWords dayWords = lResponse.isSuccessful() ? (DayWords) JsonUtil.parseJson(lResponse.getResponseBody(), DayWords.class) : null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(dayWords, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super DayWords> flowCollector, Continuation continuation) {
                Object objCollect = flowReqDayWordsDeleteCollection.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher());
    }

    @Override
    public Flow<DayWordsHistory> reqDayWordsFavorites(String sort, int page, int size) {
        Intrinsics.checkNotNullParameter(sort, "sort");
        final Flow<LResponse> flowReqDayWordsFavorites = this.remote.reqDayWordsFavorites(sort, page, size);
        return FlowKt.flowOn(new Flow<DayWordsHistory>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.message.data.MessageModelImpl$reqDayWordsFavorites$$inlined$map$1$2", f = "MessageModelImpl.kt", i = {}, l = {228}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        LResponse lResponse = (LResponse) obj;
                        DayWordsHistory dayWordsHistory = lResponse.isSuccessful() ? (DayWordsHistory) JsonUtil.parseJson(lResponse.getResponseBody(), DayWordsHistory.class) : null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(dayWordsHistory, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super DayWordsHistory> flowCollector, Continuation continuation) {
                Object objCollect = flowReqDayWordsFavorites.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher());
    }

    @Override
    public Flow<DayWordsHistory> reqDayWordsHistory(int year, String sort, int page, int size) {
        Intrinsics.checkNotNullParameter(sort, "sort");
        final Flow<LResponse> flowReqDayWordsHistory = this.remote.reqDayWordsHistory(year, sort, page, size);
        return FlowKt.flowOn(new Flow<DayWordsHistory>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.message.data.MessageModelImpl$reqDayWordsHistory$$inlined$map$1$2", f = "MessageModelImpl.kt", i = {}, l = {228}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        LResponse lResponse = (LResponse) obj;
                        DayWordsHistory dayWordsHistory = lResponse.isSuccessful() ? (DayWordsHistory) JsonUtil.parseJson(lResponse.getResponseBody(), DayWordsHistory.class) : null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(dayWordsHistory, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super DayWordsHistory> flowCollector, Continuation continuation) {
                Object objCollect = flowReqDayWordsHistory.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ThreadPlugins.INSTANCE.getRequestDispatcher());
    }

    @Override
    public Observable<List<MessageEntity>> reqRemoteMessageList(final boolean showNotification) {
        final Ref.LongRef longRef = new Ref.LongRef();
        Observable<List<MessageEntity>> map = Observable.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return MessageModelImpl.m1086reqRemoteMessageList$lambda1();
            }
        }).concatMap(new Function() {
            @Override
            public final Object apply(Object obj) {
                return MessageModelImpl.m1087reqRemoteMessageList$lambda2(longRef, this, (Long) obj);
            }
        }).observeOn(ThreadPlugins.ioScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return MessageModelImpl.m1088reqRemoteMessageList$lambda3(longRef, this, (LResponse) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return MessageModelImpl.m1089reqRemoteMessageList$lambda5(this.f$0, (List) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return MessageModelImpl.m1090reqRemoteMessageList$lambda6(this.f$0, (List) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return MessageModelImpl.m1091reqRemoteMessageList$lambda7((List) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return MessageModelImpl.m1092reqRemoteMessageList$lambda8(this.f$0, showNotification, (List) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "fromCallable {\n         …\n            it\n        }");
        return map;
    }

    @Override
    public void saveClientId(String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        PushUtil.INSTANCE.saveClientId(clientId);
    }

    @Override
    public void saveMessage(MessageEntity message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.local.saveMessage(message);
    }

    @Override
    public void showMessage(Context context, MessageEntity messageEntity) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (messageEntity != null) {
            MessageDialogUtils.INSTANCE.showMessageDialog(context, messageEntity);
        }
    }

    @Override
    public Observable<Unit> showNoReadNotification(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Observable map = NotificationUtil.showNoReadNotification(context).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return MessageModelImpl.m1093showNoReadNotification$lambda12((NotificationEntity) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "showNoReadNotification(c…     return@map\n        }");
        return map;
    }
}
