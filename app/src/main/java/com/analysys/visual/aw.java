package com.analysys.visual;

public class aw extends RuntimeException {
    private int a;

    public aw() {
        this.a = 0;
    }

    public aw(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }
}
