package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class MessageEntityDao extends AbstractDao<MessageEntity, String> {
    public static final String TABLENAME = "data_message";

    public static class Properties {
        public static final Property Id = new Property(0, String.class, "id", true, "ID");
        public static final Property RealId = new Property(1, String.class, "realId", false, "real_id");
        public static final Property Title = new Property(2, String.class, "title", false, "title");
        public static final Property Document = new Property(3, String.class, "document", false, "document");
        public static final Property Url = new Property(4, String.class, "url", false, "url");
        public static final Property Image = new Property(5, String.class, "image", false, "image");
        public static final Property UpdateTime = new Property(6, Long.TYPE, "updateTime", false, "update_time");
        public static final Property NoticeStartTime = new Property(7, Long.TYPE, "noticeStartTime", false, "noticeStartTime");
        public static final Property NoticeStopTime = new Property(8, Long.TYPE, "noticeStopTime", false, "notice_stop_time");
        public static final Property CreateTime = new Property(9, Long.TYPE, "createTime", false, "createTime");
        public static final Property Type = new Property(10, Integer.TYPE, "type", false, "type");
        public static final Property Status = new Property(11, Integer.TYPE, "status", false, "status");
        public static final Property TransmitFieldNames = new Property(12, String.class, "transmitFieldNames", false, "transmit_field_names");
        public static final Property ReadStatus = new Property(13, Integer.TYPE, "readStatus", false, "read_status");
        public static final Property ReceiveTime = new Property(14, Long.TYPE, "receiveTime", false, "receive_time");
    }

    public MessageEntityDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public MessageEntityDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"data_message\" (\"ID\" TEXT PRIMARY KEY NOT NULL ,\"real_id\" TEXT,\"title\" TEXT,\"document\" TEXT,\"url\" TEXT,\"image\" TEXT,\"update_time\" INTEGER NOT NULL ,\"noticeStartTime\" INTEGER NOT NULL ,\"notice_stop_time\" INTEGER NOT NULL ,\"createTime\" INTEGER NOT NULL ,\"type\" INTEGER NOT NULL ,\"status\" INTEGER NOT NULL ,\"transmit_field_names\" TEXT,\"read_status\" INTEGER NOT NULL ,\"receive_time\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"data_message\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, MessageEntity messageEntity) {
        sQLiteStatement.clearBindings();
        String id = messageEntity.getId();
        if (id != null) {
            sQLiteStatement.bindString(1, id);
        }
        String realId = messageEntity.getRealId();
        if (realId != null) {
            sQLiteStatement.bindString(2, realId);
        }
        String title = messageEntity.getTitle();
        if (title != null) {
            sQLiteStatement.bindString(3, title);
        }
        String document = messageEntity.getDocument();
        if (document != null) {
            sQLiteStatement.bindString(4, document);
        }
        String url = messageEntity.getUrl();
        if (url != null) {
            sQLiteStatement.bindString(5, url);
        }
        String image = messageEntity.getImage();
        if (image != null) {
            sQLiteStatement.bindString(6, image);
        }
        sQLiteStatement.bindLong(7, messageEntity.getUpdateTime());
        sQLiteStatement.bindLong(8, messageEntity.getNoticeStartTime());
        sQLiteStatement.bindLong(9, messageEntity.getNoticeStopTime());
        sQLiteStatement.bindLong(10, messageEntity.getCreateTime());
        sQLiteStatement.bindLong(11, messageEntity.getType());
        sQLiteStatement.bindLong(12, messageEntity.getStatus());
        String transmitFieldNames = messageEntity.getTransmitFieldNames();
        if (transmitFieldNames != null) {
            sQLiteStatement.bindString(13, transmitFieldNames);
        }
        sQLiteStatement.bindLong(14, messageEntity.getReadStatus());
        sQLiteStatement.bindLong(15, messageEntity.getReceiveTime());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, MessageEntity messageEntity) {
        databaseStatement.clearBindings();
        String id = messageEntity.getId();
        if (id != null) {
            databaseStatement.bindString(1, id);
        }
        String realId = messageEntity.getRealId();
        if (realId != null) {
            databaseStatement.bindString(2, realId);
        }
        String title = messageEntity.getTitle();
        if (title != null) {
            databaseStatement.bindString(3, title);
        }
        String document = messageEntity.getDocument();
        if (document != null) {
            databaseStatement.bindString(4, document);
        }
        String url = messageEntity.getUrl();
        if (url != null) {
            databaseStatement.bindString(5, url);
        }
        String image = messageEntity.getImage();
        if (image != null) {
            databaseStatement.bindString(6, image);
        }
        databaseStatement.bindLong(7, messageEntity.getUpdateTime());
        databaseStatement.bindLong(8, messageEntity.getNoticeStartTime());
        databaseStatement.bindLong(9, messageEntity.getNoticeStopTime());
        databaseStatement.bindLong(10, messageEntity.getCreateTime());
        databaseStatement.bindLong(11, messageEntity.getType());
        databaseStatement.bindLong(12, messageEntity.getStatus());
        String transmitFieldNames = messageEntity.getTransmitFieldNames();
        if (transmitFieldNames != null) {
            databaseStatement.bindString(13, transmitFieldNames);
        }
        databaseStatement.bindLong(14, messageEntity.getReadStatus());
        databaseStatement.bindLong(15, messageEntity.getReceiveTime());
    }

    @Override
    public String getKey(MessageEntity messageEntity) {
        if (messageEntity != null) {
            return messageEntity.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(MessageEntity messageEntity) {
        return messageEntity.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public MessageEntity readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        String string = cursor.isNull(i2) ? null : cursor.getString(i2);
        int i3 = i + 1;
        String string2 = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string3 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        String string4 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i + 4;
        String string5 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = i + 5;
        String string6 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = i + 12;
        return new MessageEntity(string, string2, string3, string4, string5, string6, cursor.getLong(i + 6), cursor.getLong(i + 7), cursor.getLong(i + 8), cursor.getLong(i + 9), cursor.getInt(i + 10), cursor.getInt(i + 11), cursor.isNull(i8) ? null : cursor.getString(i8), cursor.getInt(i + 13), cursor.getLong(i + 14));
    }

    @Override
    public void readEntity(Cursor cursor, MessageEntity messageEntity, int i) {
        int i2 = i + 0;
        messageEntity.setId(cursor.isNull(i2) ? null : cursor.getString(i2));
        int i3 = i + 1;
        messageEntity.setRealId(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        messageEntity.setTitle(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        messageEntity.setDocument(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 4;
        messageEntity.setUrl(cursor.isNull(i6) ? null : cursor.getString(i6));
        int i7 = i + 5;
        messageEntity.setImage(cursor.isNull(i7) ? null : cursor.getString(i7));
        messageEntity.setUpdateTime(cursor.getLong(i + 6));
        messageEntity.setNoticeStartTime(cursor.getLong(i + 7));
        messageEntity.setNoticeStopTime(cursor.getLong(i + 8));
        messageEntity.setCreateTime(cursor.getLong(i + 9));
        messageEntity.setType(cursor.getInt(i + 10));
        messageEntity.setStatus(cursor.getInt(i + 11));
        int i8 = i + 12;
        messageEntity.setTransmitFieldNames(cursor.isNull(i8) ? null : cursor.getString(i8));
        messageEntity.setReadStatus(cursor.getInt(i + 13));
        messageEntity.setReceiveTime(cursor.getLong(i + 14));
    }

    @Override
    public String readKey(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return cursor.getString(i2);
    }

    @Override
    protected final String updateKeyAfterInsert(MessageEntity messageEntity, long j) {
        return messageEntity.getId();
    }
}
