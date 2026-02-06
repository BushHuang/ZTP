package com.analysys.visual;

public class bs extends bv implements bq {
    private String a = "*";

    @Override
    public String a() {
        return this.a;
    }

    @Override
    public void a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("http resource descriptor must not be null");
        }
        this.a = str;
    }
}
