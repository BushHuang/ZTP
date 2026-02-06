package com.gyf.immersionbar;

public class BarProperties {
    private int actionBarHeight;
    private boolean hasNavigationBar;
    private boolean landscapeLeft;
    private boolean landscapeRight;
    private int navigationBarHeight;
    private int navigationBarWidth;
    private int notchHeight;
    private boolean notchScreen;
    private boolean portrait;
    private int statusBarHeight;

    public int getActionBarHeight() {
        return this.actionBarHeight;
    }

    public int getNavigationBarHeight() {
        return this.navigationBarHeight;
    }

    public int getNavigationBarWidth() {
        return this.navigationBarWidth;
    }

    public int getNotchHeight() {
        return this.notchHeight;
    }

    public int getStatusBarHeight() {
        return this.statusBarHeight;
    }

    public boolean hasNavigationBar() {
        return this.hasNavigationBar;
    }

    public boolean isLandscapeLeft() {
        return this.landscapeLeft;
    }

    public boolean isLandscapeRight() {
        return this.landscapeRight;
    }

    public boolean isNotchScreen() {
        return this.notchScreen;
    }

    public boolean isPortrait() {
        return this.portrait;
    }

    void setActionBarHeight(int i) {
        this.actionBarHeight = i;
    }

    void setLandscapeLeft(boolean z) {
        this.landscapeLeft = z;
    }

    void setLandscapeRight(boolean z) {
        this.landscapeRight = z;
    }

    void setNavigationBar(boolean z) {
        this.hasNavigationBar = z;
    }

    void setNavigationBarHeight(int i) {
        this.navigationBarHeight = i;
    }

    void setNavigationBarWidth(int i) {
        this.navigationBarWidth = i;
    }

    void setNotchHeight(int i) {
        this.notchHeight = i;
    }

    void setNotchScreen(boolean z) {
        this.notchScreen = z;
    }

    void setPortrait(boolean z) {
        this.portrait = z;
    }

    void setStatusBarHeight(int i) {
        this.statusBarHeight = i;
    }
}
