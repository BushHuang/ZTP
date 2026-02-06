package com.xuehai.launcher.router;

public class RouteMeta {
    private String path = "";
    private Class<?> target = null;
    RouteType type = null;

    public String getPath() {
        return this.path;
    }

    public Class<?> getTarget() {
        return this.target;
    }

    public RouteType getType() {
        return this.type;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setTarget(Class<?> cls) {
        this.target = cls;
    }

    public void setType(RouteType routeType) {
        this.type = routeType;
    }
}
