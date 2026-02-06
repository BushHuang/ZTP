package com.xuehai.launcher.router;

enum RouteType {
    ACTIVITY(0, "android.app.Activity"),
    FRAGMENT(1, "android.app.Fragment"),
    FRAGMENT_V4(2, "androidx.core.app"),
    FRAGMENT_X(3, "androidx.fragment.app.Fragment");

    private String className;
    private int id;

    RouteType(int i, String str) {
        this.id = i;
        this.className = str;
    }

    public String getClassName() {
        return this.className;
    }

    public int getId() {
        return this.id;
    }

    public void setClassName(String str) {
        this.className = str;
    }

    public void setId(int i) {
        this.id = i;
    }
}
