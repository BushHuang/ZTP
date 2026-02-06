package com.xuehai.service.date;

enum Month {
    JANUARY("一月", "January", 1),
    FEBRUARY("二月", "February", 2),
    MARCH("三月", "March", 3),
    APRIL("四月", "April", 4),
    MAY("五月", "May", 5),
    JUNE("六月", "June", 6),
    JULY("七月", "July", 7),
    AUGUST("八月", "AUGUST", 8),
    SEPTEMBER("九月", "September", 9),
    OCTOBER("十月", "October", 10),
    NOVEMBER("十一月", "November", 11),
    DECEMBER("十二月", "December", 12);

    String cn;
    String en;
    int number;

    Month(String str, String str2, int i) {
        this.cn = str;
        this.en = str2;
        this.number = i;
    }

    public String getCn() {
        return this.cn;
    }

    public String getEn() {
        return this.en;
    }

    public int getNumber() {
        return this.number;
    }

    public void setCn(String str) {
        this.cn = str;
    }

    public void setEn(String str) {
        this.en = str;
    }

    public void setNumber(int i) {
        this.number = i;
    }
}
