package com.xuehai.launcher.common.model;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.xuehai.launcher.common.data.entity.DayWords;
import com.xuehai.launcher.common.data.entity.DayWordsHistory;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u000eH&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0007H&J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H&J\b\u0010\u001a\u001a\u00020\u0019H&J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH&J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001e\u001a\u00020\u0019H&J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0012H&J\u0014\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u000eH&J\u0010\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150'H&J\u0018\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150'2\u0006\u0010)\u001a\u00020*H&J\u0018\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150'2\u0006\u0010,\u001a\u00020*H&J,\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0'2\b\b\u0002\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u00192\b\b\u0002\u00101\u001a\u00020\u0019H&J4\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0'2\u0006\u00103\u001a\u00020\u00192\b\b\u0002\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u00192\b\b\u0002\u00101\u001a\u00020\u0019H&J\u001e\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006052\b\b\u0002\u00106\u001a\u00020\u0012H&J\u0010\u00107\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u000eH&J\u0010\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u0007H&J\u001a\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0007H&J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0003052\u0006\u0010;\u001a\u00020<H&¨\u0006?"}, d2 = {"Lcom/xuehai/launcher/common/model/MessageModel;", "", "backupLocalMessageReadStatus", "", "batchDeleteMessages", "list", "", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "batchSaveMessages", "clearShownMessage", "deleteBackup", "deleteExpireMessages", "deleteMessage", "messageId", "", "getAllMessages", "getBeAboutToExpireMessage", "onlyUnread", "", "getClientId", "getLatelyDayWord", "Lcom/xuehai/launcher/common/data/entity/DayWords;", "getLatelyMessage", "getMessageRedCount", "Lkotlinx/coroutines/flow/SharedFlow;", "", "getNoReadMessagesCount", "getShowMessage", "Landroidx/lifecycle/LiveData;", "getSortedMessageList", "count", "getUnreadMessages", "initializePushMessage", "force", "queryMessage", "readLocalBackupMessageReadStatus", "registerClient", "clientId", "reqDayWords", "Lkotlinx/coroutines/flow/Flow;", "reqDayWordsCollection", "historyId", "", "reqDayWordsDeleteCollection", "collectionId", "reqDayWordsFavorites", "Lcom/xuehai/launcher/common/data/entity/DayWordsHistory;", "sort", "page", "size", "reqDayWordsHistory", "year", "reqRemoteMessageList", "Lio/reactivex/Observable;", "showNotification", "saveClientId", "saveMessage", "message", "showMessage", "context", "Landroid/content/Context;", "messageEntity", "showNoReadNotification", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface MessageModel {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Flow reqDayWordsFavorites$default(MessageModel messageModel, String str, int i, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqDayWordsFavorites");
            }
            if ((i3 & 1) != 0) {
                str = "";
            }
            if ((i3 & 4) != 0) {
                i2 = 14;
            }
            return messageModel.reqDayWordsFavorites(str, i, i2);
        }

        public static Flow reqDayWordsHistory$default(MessageModel messageModel, int i, String str, int i2, int i3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqDayWordsHistory");
            }
            if ((i4 & 2) != 0) {
                str = "date,desc";
            }
            if ((i4 & 8) != 0) {
                i3 = 14;
            }
            return messageModel.reqDayWordsHistory(i, str, i2, i3);
        }

        public static Observable reqRemoteMessageList$default(MessageModel messageModel, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqRemoteMessageList");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            return messageModel.reqRemoteMessageList(z);
        }
    }

    void backupLocalMessageReadStatus();

    void batchDeleteMessages(List<? extends MessageEntity> list);

    void batchSaveMessages(List<? extends MessageEntity> list);

    void clearShownMessage();

    void deleteBackup();

    List<MessageEntity> deleteExpireMessages();

    void deleteMessage(String messageId);

    List<MessageEntity> getAllMessages();

    MessageEntity getBeAboutToExpireMessage(boolean onlyUnread);

    String getClientId();

    DayWords getLatelyDayWord();

    MessageEntity getLatelyMessage();

    SharedFlow<Integer> getMessageRedCount();

    int getNoReadMessagesCount();

    LiveData<MessageEntity> getShowMessage();

    List<MessageEntity> getSortedMessageList(int count);

    List<MessageEntity> getUnreadMessages();

    void initializePushMessage(boolean force);

    MessageEntity queryMessage(String messageId);

    List<String> readLocalBackupMessageReadStatus();

    void registerClient(String clientId);

    Flow<DayWords> reqDayWords();

    Flow<DayWords> reqDayWordsCollection(long historyId);

    Flow<DayWords> reqDayWordsDeleteCollection(long collectionId);

    Flow<DayWordsHistory> reqDayWordsFavorites(String sort, int page, int size);

    Flow<DayWordsHistory> reqDayWordsHistory(int year, String sort, int page, int size);

    Observable<List<MessageEntity>> reqRemoteMessageList(boolean showNotification);

    void saveClientId(String clientId);

    void saveMessage(MessageEntity message);

    void showMessage(Context context, MessageEntity messageEntity);

    Observable<Unit> showNoReadNotification(Context context);
}
