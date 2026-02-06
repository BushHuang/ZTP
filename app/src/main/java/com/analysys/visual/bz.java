package com.analysys.visual;

public class bz implements by {
    private final String a;

    public bz(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        this.a = str;
    }

    @Override
    public String a() {
        return this.a;
    }

    @Override
    public boolean a(String str) {
        for (String str2 : str.replaceAll(" ", "").split(",")) {
            if (this.a.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public by b() {
        return new bz(a());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((bz) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return a();
    }
}
