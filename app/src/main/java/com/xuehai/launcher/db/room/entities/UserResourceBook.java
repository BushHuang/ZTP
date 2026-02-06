package com.xuehai.launcher.db.room.entities;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003Jc\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\bHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006("}, d2 = {"Lcom/xuehai/launcher/db/room/entities/UserResourceBook;", "", "bookCover", "", "bookId", "bookName", "bookSubject", "subjectId", "", "gradeId", "gradeName", "packageName", "appName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppName", "()Ljava/lang/String;", "getBookCover", "getBookId", "getBookName", "getBookSubject", "getGradeId", "()I", "getGradeName", "getPackageName", "getSubjectId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserResourceBook {
    private final String appName;
    private final String bookCover;
    private final String bookId;
    private final String bookName;
    private final String bookSubject;
    private final int gradeId;
    private final String gradeName;
    private final String packageName;
    private final int subjectId;

    public UserResourceBook(String str, String str2, String str3, String str4, int i, int i2, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str, "bookCover");
        Intrinsics.checkNotNullParameter(str2, "bookId");
        Intrinsics.checkNotNullParameter(str3, "bookName");
        Intrinsics.checkNotNullParameter(str4, "bookSubject");
        Intrinsics.checkNotNullParameter(str5, "gradeName");
        Intrinsics.checkNotNullParameter(str6, "packageName");
        Intrinsics.checkNotNullParameter(str7, "appName");
        this.bookCover = str;
        this.bookId = str2;
        this.bookName = str3;
        this.bookSubject = str4;
        this.subjectId = i;
        this.gradeId = i2;
        this.gradeName = str5;
        this.packageName = str6;
        this.appName = str7;
    }

    public UserResourceBook(String str, String str2, String str3, String str4, int i, int i2, String str5, String str6, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i, i2, str5, str6, (i3 & 256) != 0 ? "" : str7);
    }

    public final String getBookCover() {
        return this.bookCover;
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getBookName() {
        return this.bookName;
    }

    public final String getBookSubject() {
        return this.bookSubject;
    }

    public final int getSubjectId() {
        return this.subjectId;
    }

    public final int getGradeId() {
        return this.gradeId;
    }

    public final String getGradeName() {
        return this.gradeName;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final UserResourceBook copy(String bookCover, String bookId, String bookName, String bookSubject, int subjectId, int gradeId, String gradeName, String packageName, String appName) {
        Intrinsics.checkNotNullParameter(bookCover, "bookCover");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(bookName, "bookName");
        Intrinsics.checkNotNullParameter(bookSubject, "bookSubject");
        Intrinsics.checkNotNullParameter(gradeName, "gradeName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        return new UserResourceBook(bookCover, bookId, bookName, bookSubject, subjectId, gradeId, gradeName, packageName, appName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserResourceBook)) {
            return false;
        }
        UserResourceBook userResourceBook = (UserResourceBook) other;
        return Intrinsics.areEqual(this.bookCover, userResourceBook.bookCover) && Intrinsics.areEqual(this.bookId, userResourceBook.bookId) && Intrinsics.areEqual(this.bookName, userResourceBook.bookName) && Intrinsics.areEqual(this.bookSubject, userResourceBook.bookSubject) && this.subjectId == userResourceBook.subjectId && this.gradeId == userResourceBook.gradeId && Intrinsics.areEqual(this.gradeName, userResourceBook.gradeName) && Intrinsics.areEqual(this.packageName, userResourceBook.packageName) && Intrinsics.areEqual(this.appName, userResourceBook.appName);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getBookCover() {
        return this.bookCover;
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getBookName() {
        return this.bookName;
    }

    public final String getBookSubject() {
        return this.bookSubject;
    }

    public final int getGradeId() {
        return this.gradeId;
    }

    public final String getGradeName() {
        return this.gradeName;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        return (((((((((((((((this.bookCover.hashCode() * 31) + this.bookId.hashCode()) * 31) + this.bookName.hashCode()) * 31) + this.bookSubject.hashCode()) * 31) + this.subjectId) * 31) + this.gradeId) * 31) + this.gradeName.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.appName.hashCode();
    }

    public String toString() {
        return "UserResourceBook(bookCover=" + this.bookCover + ", bookId=" + this.bookId + ", bookName=" + this.bookName + ", bookSubject=" + this.bookSubject + ", subjectId=" + this.subjectId + ", gradeId=" + this.gradeId + ", gradeName=" + this.gradeName + ", packageName=" + this.packageName + ", appName=" + this.appName + ')';
    }
}
