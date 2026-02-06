package com.analysys.visual;

public class ax extends Exception {
    private int a;

    public ax(int i) {
        this.a = i;
    }

    public ax(int i, String str) {
        super(str);
        this.a = i;
    }

    public ax(int i, Throwable th) {
        super(th);
        this.a = i;
    }

    public int a() {
        return this.a;
    }
}
