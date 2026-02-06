package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class ClassEntityDao extends AbstractDao<ClassEntity, Long> {
    public static final String TABLENAME = "school_class";

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property ClassId = new Property(1, Long.TYPE, "classId", false, "class_id");
        public static final Property ClassName = new Property(2, String.class, "className", false, "class_name");
        public static final Property ClassType = new Property(3, Integer.TYPE, "classType", false, "class_type");
        public static final Property EnrollYear = new Property(4, Integer.TYPE, "enrollYear", false, "enroll_year");
        public static final Property Grade = new Property(5, Integer.TYPE, "grade", false, "grade");
        public static final Property GradeId = new Property(6, Integer.TYPE, "gradeId", false, "grade_id");
        public static final Property GradeName = new Property(7, String.class, "gradeName", false, "grade_name");
        public static final Property SchoolId = new Property(8, Long.TYPE, "schoolId", false, "school_id");
        public static final Property SchoolName = new Property(9, String.class, "schoolName", false, "school_name");
        public static final Property Subject = new Property(10, String.class, "subject", false, "subject");
        public static final Property ClassCreatedDate = new Property(11, Long.TYPE, "classCreatedDate", false, "class_created_date");
    }

    public ClassEntityDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public ClassEntityDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"school_class\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"class_id\" INTEGER NOT NULL ,\"class_name\" TEXT,\"class_type\" INTEGER NOT NULL ,\"enroll_year\" INTEGER NOT NULL ,\"grade\" INTEGER NOT NULL ,\"grade_id\" INTEGER NOT NULL ,\"grade_name\" TEXT,\"school_id\" INTEGER NOT NULL ,\"school_name\" TEXT,\"subject\" TEXT,\"class_created_date\" INTEGER NOT NULL );");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"school_class\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, ClassEntity classEntity) {
        sQLiteStatement.clearBindings();
        Long id = classEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, classEntity.getClassId());
        String className = classEntity.getClassName();
        if (className != null) {
            sQLiteStatement.bindString(3, className);
        }
        sQLiteStatement.bindLong(4, classEntity.getClassType());
        sQLiteStatement.bindLong(5, classEntity.getEnrollYear());
        sQLiteStatement.bindLong(6, classEntity.getGrade());
        sQLiteStatement.bindLong(7, classEntity.getGradeId());
        String gradeName = classEntity.getGradeName();
        if (gradeName != null) {
            sQLiteStatement.bindString(8, gradeName);
        }
        sQLiteStatement.bindLong(9, classEntity.getSchoolId());
        String schoolName = classEntity.getSchoolName();
        if (schoolName != null) {
            sQLiteStatement.bindString(10, schoolName);
        }
        String subject = classEntity.getSubject();
        if (subject != null) {
            sQLiteStatement.bindString(11, subject);
        }
        sQLiteStatement.bindLong(12, classEntity.getClassCreatedDate());
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, ClassEntity classEntity) {
        databaseStatement.clearBindings();
        Long id = classEntity.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        databaseStatement.bindLong(2, classEntity.getClassId());
        String className = classEntity.getClassName();
        if (className != null) {
            databaseStatement.bindString(3, className);
        }
        databaseStatement.bindLong(4, classEntity.getClassType());
        databaseStatement.bindLong(5, classEntity.getEnrollYear());
        databaseStatement.bindLong(6, classEntity.getGrade());
        databaseStatement.bindLong(7, classEntity.getGradeId());
        String gradeName = classEntity.getGradeName();
        if (gradeName != null) {
            databaseStatement.bindString(8, gradeName);
        }
        databaseStatement.bindLong(9, classEntity.getSchoolId());
        String schoolName = classEntity.getSchoolName();
        if (schoolName != null) {
            databaseStatement.bindString(10, schoolName);
        }
        String subject = classEntity.getSubject();
        if (subject != null) {
            databaseStatement.bindString(11, subject);
        }
        databaseStatement.bindLong(12, classEntity.getClassCreatedDate());
    }

    @Override
    public Long getKey(ClassEntity classEntity) {
        if (classEntity != null) {
            return classEntity.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(ClassEntity classEntity) {
        return classEntity.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public ClassEntity readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        long j = cursor.getLong(i + 1);
        int i3 = i + 2;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = cursor.getInt(i + 3);
        int i5 = cursor.getInt(i + 4);
        int i6 = cursor.getInt(i + 5);
        int i7 = cursor.getInt(i + 6);
        int i8 = i + 7;
        String string2 = cursor.isNull(i8) ? null : cursor.getString(i8);
        long j2 = cursor.getLong(i + 8);
        int i9 = i + 9;
        String string3 = cursor.isNull(i9) ? null : cursor.getString(i9);
        int i10 = i + 10;
        return new ClassEntity(lValueOf, j, string, i4, i5, i6, i7, string2, j2, string3, cursor.isNull(i10) ? null : cursor.getString(i10), cursor.getLong(i + 11));
    }

    @Override
    public void readEntity(Cursor cursor, ClassEntity classEntity, int i) {
        int i2 = i + 0;
        classEntity.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        classEntity.setClassId(cursor.getLong(i + 1));
        int i3 = i + 2;
        classEntity.setClassName(cursor.isNull(i3) ? null : cursor.getString(i3));
        classEntity.setClassType(cursor.getInt(i + 3));
        classEntity.setEnrollYear(cursor.getInt(i + 4));
        classEntity.setGrade(cursor.getInt(i + 5));
        classEntity.setGradeId(cursor.getInt(i + 6));
        int i4 = i + 7;
        classEntity.setGradeName(cursor.isNull(i4) ? null : cursor.getString(i4));
        classEntity.setSchoolId(cursor.getLong(i + 8));
        int i5 = i + 9;
        classEntity.setSchoolName(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 10;
        classEntity.setSubject(cursor.isNull(i6) ? null : cursor.getString(i6));
        classEntity.setClassCreatedDate(cursor.getLong(i + 11));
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
    protected final Long updateKeyAfterInsert(ClassEntity classEntity, long j) {
        classEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
