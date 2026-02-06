package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.MemberEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class MemberEntityDao extends AbstractDao<MemberEntity, Long> {
    public static final String TABLENAME = "class_member";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property ClassId = new Property(1, Long.TYPE, "classId", false, "class_id");
        public static final Property UserId = new Property(2, Long.TYPE, "userId", false, "user_id");
        public static final Property UserName = new Property(3, String.class, "userName", false, "user_name");
    }

    public MemberEntityDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public MemberEntityDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"class_member\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"class_id\" INTEGER NOT NULL ,\"user_id\" INTEGER NOT NULL ,\"user_name\" TEXT);");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"class_member\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, MemberEntity memberEntity) {
        sQLiteStatement.clearBindings();
        Long id = memberEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, memberEntity.getClassId());
        sQLiteStatement.bindLong(3, memberEntity.getUserId());
        String userName = memberEntity.getUserName();
        if (userName != null) {
            sQLiteStatement.bindString(4, userName);
        }
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, MemberEntity memberEntity) {
        databaseStatement.clearBindings();
        Long id = memberEntity.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        databaseStatement.bindLong(2, memberEntity.getClassId());
        databaseStatement.bindLong(3, memberEntity.getUserId());
        String userName = memberEntity.getUserName();
        if (userName != null) {
            databaseStatement.bindString(4, userName);
        }
    }

    @Override
    public Long getKey(MemberEntity memberEntity) {
        if (memberEntity != null) {
            return memberEntity.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(MemberEntity memberEntity) {
        return memberEntity.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public MemberEntity readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        long j = cursor.getLong(i + 1);
        long j2 = cursor.getLong(i + 2);
        int i3 = i + 3;
        return new MemberEntity(lValueOf, j, j2, cursor.isNull(i3) ? null : cursor.getString(i3));
    }

    @Override
    public void readEntity(Cursor cursor, MemberEntity memberEntity, int i) {
        int i2 = i + 0;
        memberEntity.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        memberEntity.setClassId(cursor.getLong(i + 1));
        memberEntity.setUserId(cursor.getLong(i + 2));
        int i3 = i + 3;
        memberEntity.setUserName(cursor.isNull(i3) ? null : cursor.getString(i3));
    }

    @Override
    public Long readKey(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    @Override
    protected final Long updateKeyAfterInsert(MemberEntity memberEntity, long j) {
        memberEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
