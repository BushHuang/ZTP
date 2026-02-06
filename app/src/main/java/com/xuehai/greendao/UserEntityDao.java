package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.Address;
import com.xuehai.launcher.common.data.entity.UserEntity;
import com.xuehai.launcher.data.convert.AddressConvert;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class UserEntityDao extends AbstractDao<UserEntity, Long> {
    public static final String TABLENAME = "user";
    private final AddressConvert addressConverter;

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property UserId = new Property(1, Long.TYPE, "userId", false, "user_id");
        public static final Property FatherPhone = new Property(2, String.class, "fatherPhone", false, "father_phone");
        public static final Property MotherPhone = new Property(3, String.class, "motherPhone", false, "mother_phone");
        public static final Property Mobile = new Property(4, String.class, "mobile", false, "mobile");
        public static final Property Sex = new Property(5, Integer.TYPE, "sex", false, "sex");
        public static final Property Grade = new Property(6, Integer.TYPE, "grade", false, "grade");
        public static final Property EnrollYear = new Property(7, Integer.TYPE, "enrollYear", false, "enroll_year");
        public static final Property Address = new Property(8, String.class, "address", false, "address");
    }

    public UserEntityDao(DaoConfig daoConfig) {
        super(daoConfig);
        this.addressConverter = new AddressConvert();
    }

    public UserEntityDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
        this.addressConverter = new AddressConvert();
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"user\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"user_id\" INTEGER NOT NULL ,\"father_phone\" TEXT,\"mother_phone\" TEXT,\"mobile\" TEXT,\"sex\" INTEGER NOT NULL ,\"grade\" INTEGER NOT NULL ,\"enroll_year\" INTEGER NOT NULL ,\"address\" TEXT);");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"user\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, UserEntity userEntity) {
        sQLiteStatement.clearBindings();
        Long id = userEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, userEntity.getUserId());
        String fatherPhone = userEntity.getFatherPhone();
        if (fatherPhone != null) {
            sQLiteStatement.bindString(3, fatherPhone);
        }
        String motherPhone = userEntity.getMotherPhone();
        if (motherPhone != null) {
            sQLiteStatement.bindString(4, motherPhone);
        }
        String mobile = userEntity.getMobile();
        if (mobile != null) {
            sQLiteStatement.bindString(5, mobile);
        }
        sQLiteStatement.bindLong(6, userEntity.getSex());
        sQLiteStatement.bindLong(7, userEntity.getGrade());
        sQLiteStatement.bindLong(8, userEntity.getEnrollYear());
        Address address = userEntity.getAddress();
        if (address != null) {
            sQLiteStatement.bindString(9, this.addressConverter.convertToDatabaseValue(address));
        }
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, UserEntity userEntity) {
        databaseStatement.clearBindings();
        Long id = userEntity.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        databaseStatement.bindLong(2, userEntity.getUserId());
        String fatherPhone = userEntity.getFatherPhone();
        if (fatherPhone != null) {
            databaseStatement.bindString(3, fatherPhone);
        }
        String motherPhone = userEntity.getMotherPhone();
        if (motherPhone != null) {
            databaseStatement.bindString(4, motherPhone);
        }
        String mobile = userEntity.getMobile();
        if (mobile != null) {
            databaseStatement.bindString(5, mobile);
        }
        databaseStatement.bindLong(6, userEntity.getSex());
        databaseStatement.bindLong(7, userEntity.getGrade());
        databaseStatement.bindLong(8, userEntity.getEnrollYear());
        Address address = userEntity.getAddress();
        if (address != null) {
            databaseStatement.bindString(9, this.addressConverter.convertToDatabaseValue(address));
        }
    }

    @Override
    public Long getKey(UserEntity userEntity) {
        if (userEntity != null) {
            return userEntity.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(UserEntity userEntity) {
        return userEntity.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public UserEntity readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        long j = cursor.getLong(i + 1);
        int i3 = i + 2;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 3;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 4;
        String string3 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = cursor.getInt(i + 5);
        int i7 = cursor.getInt(i + 6);
        int i8 = cursor.getInt(i + 7);
        int i9 = i + 8;
        return new UserEntity(lValueOf, j, string, string2, string3, i6, i7, i8, cursor.isNull(i9) ? null : this.addressConverter.convertToEntityProperty(cursor.getString(i9)));
    }

    @Override
    public void readEntity(Cursor cursor, UserEntity userEntity, int i) {
        int i2 = i + 0;
        userEntity.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        userEntity.setUserId(cursor.getLong(i + 1));
        int i3 = i + 2;
        userEntity.setFatherPhone(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 3;
        userEntity.setMotherPhone(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 4;
        userEntity.setMobile(cursor.isNull(i5) ? null : cursor.getString(i5));
        userEntity.setSex(cursor.getInt(i + 5));
        userEntity.setGrade(cursor.getInt(i + 6));
        userEntity.setEnrollYear(cursor.getInt(i + 7));
        int i6 = i + 8;
        userEntity.setAddress(cursor.isNull(i6) ? null : this.addressConverter.convertToEntityProperty(cursor.getString(i6)));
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
    protected final Long updateKeyAfterInsert(UserEntity userEntity, long j) {
        userEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
