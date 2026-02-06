package com.xuehai.launcher.message.data;

import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.http.LResponse;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/message/data/MessageDataSource;", "", "Local", "Remote", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface MessageDataSource {

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\b\u0010\t\u001a\u00020\u0003H&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0010H&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\u0013\u001a\u00020\u0014H&J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0016\u001a\u00020\u0014H&J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0007H&¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/message/data/MessageDataSource$Local;", "", "backupLocalMessageReadStatus", "", "batchDeleteMessages", "list", "", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "batchSaveMessages", "deleteBackup", "deleteMessage", "messageId", "", "getAllMessages", "getBeAboutToExpireMessage", "onlyUnread", "", "getExpireMessages", "getLatelyMessage", "getNoReadMessagesCount", "", "getSortedMessageList", "count", "getUnreadMessages", "queryMessage", "readLocalBackupMessageReadStatus", "saveMessage", "message", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        void backupLocalMessageReadStatus();

        void batchDeleteMessages(List<? extends MessageEntity> list);

        void batchSaveMessages(List<? extends MessageEntity> list);

        void deleteBackup();

        void deleteMessage(String messageId);

        List<MessageEntity> getAllMessages();

        MessageEntity getBeAboutToExpireMessage(boolean onlyUnread);

        List<MessageEntity> getExpireMessages();

        MessageEntity getLatelyMessage();

        int getNoReadMessagesCount();

        List<MessageEntity> getSortedMessageList(int count);

        List<MessageEntity> getUnreadMessages();

        MessageEntity queryMessage(String messageId);

        List<String> readLocalBackupMessageReadStatus();

        void saveMessage(MessageEntity message);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\fH&J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0010\u001a\u00020\u0006H&J&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H&J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H&¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/message/data/MessageDataSource$Remote;", "", "getRemoteMessageList", "Lio/reactivex/Observable;", "Lcom/xuehai/launcher/common/http/LResponse;", "version", "", "registerClient", "", "clientId", "", "reqDayWords", "Lkotlinx/coroutines/flow/Flow;", "reqDayWordsCollection", "historyId", "reqDayWordsDeleteCollection", "collectionId", "reqDayWordsFavorites", "sort", "page", "", "size", "reqDayWordsHistory", "year", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        Observable<LResponse> getRemoteMessageList(long version);

        void registerClient(String clientId);

        Flow<LResponse> reqDayWords();

        Flow<LResponse> reqDayWordsCollection(long historyId);

        Flow<LResponse> reqDayWordsDeleteCollection(long collectionId);

        Flow<LResponse> reqDayWordsFavorites(String sort, int page, int size);

        Flow<LResponse> reqDayWordsHistory(int year, String sort, int page, int size);
    }
}
