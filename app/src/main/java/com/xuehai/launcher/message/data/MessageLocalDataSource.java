package com.xuehai.launcher.message.data;

import android.text.TextUtils;
import com.xh.xhcore.common.statistic.BuryFileListener;
import com.xuehai.greendao.MessageEntityDao;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.message.data.MessageDataSource;
import com.zaze.utils.FileUtil;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.query.WhereCondition;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0018\u001a\u00020\u0016H\u0016J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\bH\u0016J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\tH\u0016¨\u0006!"}, d2 = {"Lcom/xuehai/launcher/message/data/MessageLocalDataSource;", "Lcom/xuehai/launcher/data/db/BaseLocalDataSource;", "Lcom/xuehai/launcher/message/data/MessageDataSource$Local;", "()V", "backupLocalMessageReadStatus", "", "batchDeleteMessages", "list", "", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "batchSaveMessages", "deleteBackup", "deleteMessage", "messageId", "", "getAllMessages", "getBeAboutToExpireMessage", "onlyUnread", "", "getExpireMessages", "getLatelyMessage", "getNoReadMessagesCount", "", "getSortedMessageList", "count", "getUnreadMessages", "messageDao", "Lcom/xuehai/greendao/MessageEntityDao;", "queryMessage", "readLocalBackupMessageReadStatus", "saveMessage", "message", "Companion", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageLocalDataSource extends BaseLocalDataSource implements MessageDataSource.Local {
    public static final String MESSAGE_ID = "id";

    public static final Companion INSTANCE = new Companion(null);
    private static final String BACKUP_MESSAGE_READ_STATUS_PATH = FilePath.KEEP_DIR + "/backup/backup.txt";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/message/data/MessageLocalDataSource$Companion;", "", "()V", "BACKUP_MESSAGE_READ_STATUS_PATH", "", "getBACKUP_MESSAGE_READ_STATUS_PATH", "()Ljava/lang/String;", "MESSAGE_ID", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getBACKUP_MESSAGE_READ_STATUS_PATH() {
            return MessageLocalDataSource.BACKUP_MESSAGE_READ_STATUS_PATH;
        }
    }

    private static final void m1082backupLocalMessageReadStatus$lambda2(String str, CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(countDownLatch, "$countDownLatch");
        MyLog.d("[Lc]::Debug", "备份已读状态完毕2！" + str);
        countDownLatch.countDown();
    }

    private final MessageEntityDao messageDao() {
        MessageEntityDao messageEntityDao = BaseLocalDataSource.getDaoSession().getMessageEntityDao();
        Intrinsics.checkNotNullExpressionValue(messageEntityDao, "getDaoSession().messageEntityDao");
        return messageEntityDao;
    }

    @Override
    public void backupLocalMessageReadStatus() throws InterruptedException {
        try {
            JSONArray jSONArray = new JSONArray();
            for (MessageEntity messageEntity : getAllMessages()) {
                if (messageEntity.getReadStatus() == 1) {
                    jSONArray.put(new JSONObject().put("id", messageEntity.getId()));
                }
            }
            final String string = jSONArray.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            FileUtil.createFileNotExists(BACKUP_MESSAGE_READ_STATUS_PATH);
            BuryFileListener buryFileListener = new BuryFileListener(BACKUP_MESSAGE_READ_STATUS_PATH);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            buryFileListener.setBurySaveListener(new BuryFileListener.BurySaveListener() {
                @Override
                public final void saveFinish() {
                    MessageLocalDataSource.m1082backupLocalMessageReadStatus$lambda2(string, countDownLatch);
                }
            });
            buryFileListener.startWatching();
            FileWriter fileWriter = new FileWriter(BACKUP_MESSAGE_READ_STATUS_PATH);
            fileWriter.write(string);
            fileWriter.close();
            MyLog.d("[Lc]::Debug", "备份已读状态完毕！" + string);
            countDownLatch.await(1L, TimeUnit.SECONDS);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void batchDeleteMessages(List<? extends MessageEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        messageDao().deleteInTx(list);
    }

    @Override
    public void batchSaveMessages(List<? extends MessageEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        messageDao().insertOrReplaceInTx(list);
    }

    @Override
    public void deleteBackup() {
        try {
            File file = new File(BACKUP_MESSAGE_READ_STATUS_PATH);
            if (file.exists()) {
                file.delete();
            }
            MyLog.d("[Lc]::Debug", "删除备份已读状态成功");
        } catch (Exception e) {
            e.printStackTrace();
            MyLog.d("[Lc]::Debug", "删除备份已读状态失败");
        }
    }

    @Override
    public void deleteMessage(String messageId) {
        if (messageId == null) {
            return;
        }
        MyLog.d("[Lc]::Debug", "移除本地消息" + messageId);
        messageDao().deleteByKeyInTx(messageId);
    }

    @Override
    public List<MessageEntity> getAllMessages() {
        List<MessageEntity> list = messageDao().queryBuilder().where(MessageEntityDao.Properties.NoticeStopTime.ge(Long.valueOf(System.currentTimeMillis())), new WhereCondition[0]).list();
        Intrinsics.checkNotNullExpressionValue(list, "messageDao().queryBuilde…rentTimeMillis())).list()");
        return list;
    }

    @Override
    public MessageEntity getBeAboutToExpireMessage(boolean onlyUnread) {
        QueryBuilder<MessageEntity> queryBuilder = messageDao().queryBuilder();
        queryBuilder.where(MessageEntityDao.Properties.NoticeStopTime.ge(Long.valueOf(System.currentTimeMillis())), new WhereCondition[0]);
        if (onlyUnread) {
            queryBuilder.where(MessageEntityDao.Properties.ReadStatus.eq(0), new WhereCondition[0]);
        }
        List<MessageEntity> list = queryBuilder.orderAsc(MessageEntityDao.Properties.NoticeStopTime).limit(1).list();
        return (list == null || list.size() == 0) ? (MessageEntity) null : list.get(0);
    }

    @Override
    public List<MessageEntity> getExpireMessages() {
        List<MessageEntity> list = messageDao().queryBuilder().where(MessageEntityDao.Properties.NoticeStopTime.le(Long.valueOf(System.currentTimeMillis())), new WhereCondition[0]).list();
        Intrinsics.checkNotNullExpressionValue(list, "messageDao().queryBuilde…rentTimeMillis())).list()");
        return list;
    }

    @Override
    public MessageEntity getLatelyMessage() {
        List<MessageEntity> list = messageDao().queryBuilder().where(MessageEntityDao.Properties.NoticeStopTime.ge(Long.valueOf(System.currentTimeMillis())), new WhereCondition[0]).orderDesc(MessageEntityDao.Properties.ReceiveTime).limit(1).list();
        return (list == null || list.size() == 0) ? (MessageEntity) null : list.get(0);
    }

    @Override
    public int getNoReadMessagesCount() {
        return (int) messageDao().queryBuilder().where(MessageEntityDao.Properties.ReadStatus.eq(0), MessageEntityDao.Properties.NoticeStopTime.ge(Long.valueOf(System.currentTimeMillis()))).count();
    }

    @Override
    public List<MessageEntity> getSortedMessageList(int count) {
        List<MessageEntity> list = messageDao().queryBuilder().where(MessageEntityDao.Properties.NoticeStopTime.ge(Long.valueOf(System.currentTimeMillis())), new WhereCondition[0]).orderAsc(MessageEntityDao.Properties.ReadStatus).orderDesc(MessageEntityDao.Properties.ReceiveTime).limit(count).list();
        Intrinsics.checkNotNullExpressionValue(list, "messageDao().queryBuilde…ount)\n            .list()");
        return list;
    }

    @Override
    public List<MessageEntity> getUnreadMessages() {
        List<MessageEntity> list = messageDao().queryBuilder().where(MessageEntityDao.Properties.ReadStatus.eq(0), MessageEntityDao.Properties.NoticeStopTime.ge(Long.valueOf(System.currentTimeMillis()))).list();
        Intrinsics.checkNotNullExpressionValue(list, "messageDao().queryBuilde…illis())\n        ).list()");
        return list;
    }

    @Override
    public MessageEntity queryMessage(String messageId) {
        if (messageId == null) {
            return null;
        }
        try {
            return messageDao().load(messageId);
        } catch (Exception unused) {
            return (MessageEntity) null;
        }
    }

    @Override
    public List<String> readLocalBackupMessageReadStatus() throws JSONException {
        String text;
        ArrayList arrayList = new ArrayList();
        File file = new File(BACKUP_MESSAGE_READ_STATUS_PATH);
        if (!file.exists()) {
            return arrayList;
        }
        try {
            FileReader fileReader = new FileReader(file);
            text = TextStreamsKt.readText(fileReader);
            MyLog.d("[Lc]::Debug", "读取消息已读状态备份: " + text);
            fileReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (TextUtils.isEmpty(text)) {
            return arrayList;
        }
        JSONArray jSONArray = new JSONArray(text);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject != null) {
                String string = jSONObject.getString("id");
                Intrinsics.checkNotNullExpressionValue(string, "it.getString(MESSAGE_ID)");
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    @Override
    public void saveMessage(MessageEntity message) {
        Intrinsics.checkNotNullParameter(message, "message");
        MyLog.d("[Lc]::Debug", "添加或更新本地消息" + message);
        messageDao().insertOrReplaceInTx(message);
    }
}
