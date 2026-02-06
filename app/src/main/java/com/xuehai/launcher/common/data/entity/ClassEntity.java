package com.xuehai.launcher.common.data.entity;

import android.os.Parcel;
import android.os.Parcelable;

public class ClassEntity implements Parcelable {
    public static final Parcelable.Creator<ClassEntity> CREATOR = new Parcelable.Creator<ClassEntity>() {
        @Override
        public ClassEntity createFromParcel(Parcel parcel) {
            return new ClassEntity(parcel);
        }

        @Override
        public ClassEntity[] newArray(int i) {
            return new ClassEntity[i];
        }
    };
    private long classCreatedDate;
    private long classId;
    private String className;
    private int classType;
    private int enrollYear;
    private int grade;
    private int gradeId;
    private String gradeName;
    private Long id;
    private long schoolId;
    private String schoolName;
    private String subject;

    public ClassEntity() {
    }

    protected ClassEntity(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.classId = parcel.readLong();
        this.className = parcel.readString();
        this.classType = parcel.readInt();
        this.enrollYear = parcel.readInt();
        this.grade = parcel.readInt();
        this.gradeId = parcel.readInt();
        this.gradeName = parcel.readString();
        this.schoolId = parcel.readLong();
        this.schoolName = parcel.readString();
        this.subject = parcel.readString();
        this.classCreatedDate = parcel.readLong();
    }

    public ClassEntity(Long l, long j, String str, int i, int i2, int i3, int i4, String str2, long j2, String str3, String str4, long j3) {
        this.id = l;
        this.classId = j;
        this.className = str;
        this.classType = i;
        this.enrollYear = i2;
        this.grade = i3;
        this.gradeId = i4;
        this.gradeName = str2;
        this.schoolId = j2;
        this.schoolName = str3;
        this.subject = str4;
        this.classCreatedDate = j3;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public long getClassCreatedDate() {
        return this.classCreatedDate;
    }

    public long getClassId() {
        return this.classId;
    }

    public String getClassName() {
        return this.className;
    }

    public int getClassType() {
        return this.classType;
    }

    public int getEnrollYear() {
        return this.enrollYear;
    }

    public int getGrade() {
        return this.grade;
    }

    public int getGradeId() {
        return this.gradeId;
    }

    public String getGradeName() {
        return this.gradeName;
    }

    public Long getId() {
        return this.id;
    }

    public long getSchoolId() {
        return this.schoolId;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public String getSubject() {
        return this.subject;
    }

    public void setClassCreatedDate(long j) {
        this.classCreatedDate = j;
    }

    public void setClassId(long j) {
        this.classId = j;
    }

    public void setClassName(String str) {
        this.className = str;
    }

    public void setClassType(int i) {
        this.classType = i;
    }

    public void setEnrollYear(int i) {
        this.enrollYear = i;
    }

    public void setGrade(int i) {
        this.grade = i;
    }

    public void setGradeId(int i) {
        this.gradeId = i;
    }

    public void setGradeName(String str) {
        this.gradeName = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setSchoolId(long j) {
        this.schoolId = j;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }

    public void setSubject(String str) {
        this.subject = str;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeLong(this.classId);
        parcel.writeString(this.className);
        parcel.writeInt(this.classType);
        parcel.writeInt(this.enrollYear);
        parcel.writeInt(this.grade);
        parcel.writeInt(this.gradeId);
        parcel.writeString(this.gradeName);
        parcel.writeLong(this.schoolId);
        parcel.writeString(this.schoolName);
        parcel.writeString(this.subject);
        parcel.writeLong(this.classCreatedDate);
    }
}
