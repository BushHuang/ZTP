package org.aspectj.runtime.reflect;

import org.aspectj.lang.reflect.SourceLocation;

class SourceLocationImpl implements SourceLocation {
    String fileName;
    int line;
    Class withinType;

    SourceLocationImpl(Class cls, String str, int i) {
        this.withinType = cls;
        this.fileName = str;
        this.line = i;
    }

    @Override
    public int getColumn() {
        return -1;
    }

    @Override
    public String getFileName() {
        return this.fileName;
    }

    @Override
    public int getLine() {
        return this.line;
    }

    @Override
    public Class getWithinType() {
        return this.withinType;
    }

    public String toString() {
        return getFileName() + ":" + getLine();
    }
}
