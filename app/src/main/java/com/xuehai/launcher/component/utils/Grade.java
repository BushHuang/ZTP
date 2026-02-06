package com.xuehai.launcher.component.utils;

import com.zaze.utils.date.DateUtil;
import java.util.Date;

public class Grade {
    private final int code;
    public static final Grade UNKNOWN = new Grade(10, true);
    private static final Grade GRADUATED = new Grade(9, true);
    private static final String[] NAMES = {"一年级", "二年级", "三年级", "四年级", "五年级", "六年级", "七年级", "八年级", "九年级", "高一", "高二", "高三"};

    private Grade(int i) {
        this(i / 10, i % 10);
    }

    private Grade(int i, int i2) {
        this.code = (i * 10) + i2;
    }

    private Grade(int i, boolean z) {
        this.code = i;
    }

    public static Grade current(int i, int i2) {
        int year = getYear(9, 1) - i2;
        Grade grade = new Grade(i);
        return year >= 0 ? grade.advance(year) : grade;
    }

    public static int getYear(int i, int i2) {
        Date date = new Date();
        int year = DateUtil.getYear(date);
        int day = DateUtil.getDay(date);
        int number = DateUtil.getMonth(date).getNumber();
        return (number < i || (number == i && day < i2)) ? year - 1 : year;
    }

    public Grade advance(int i) {
        int iIdx = idx() + i;
        return (iIdx < 1 || iIdx > 6) ? (iIdx < 7 || iIdx > 9) ? (iIdx < 10 || iIdx > 12) ? GRADUATED : new Grade(3, iIdx - 9) : new Grade(2, iIdx - 6) : new Grade(1, iIdx);
    }

    public int idx() {
        int i = this.code;
        int i2 = i / 10;
        int i3 = i % 10;
        return i2 == 1 ? i3 : i2 == 2 ? i3 + 6 : i3 + 9;
    }

    public boolean isGraduated() {
        return this == GRADUATED;
    }

    public String name() {
        return isGraduated() ? "毕业班" : NAMES[idx() - 1];
    }
}
