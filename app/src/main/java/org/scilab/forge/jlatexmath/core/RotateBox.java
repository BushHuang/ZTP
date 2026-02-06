package org.scilab.forge.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Point;

public class RotateBox extends Box {
    public static final int BBC = 8;
    public static final int BBL = 6;
    public static final int BBR = 7;
    public static final int BC = 1;
    public static final int BL = 0;
    public static final int BR = 2;
    public static final int CC = 10;
    public static final int CL = 9;
    public static final int CR = 11;
    public static final int TC = 4;
    public static final int TL = 3;
    public static final int TR = 5;
    protected double angle;
    private Box box;
    private int option;
    private float shiftX;
    private float shiftY;
    private float xmax;
    private float xmin;
    private float ymax;
    private float ymin;

    public RotateBox(Box box, double d, float f, float f2) {
        this.angle = 0.0d;
        this.box = box;
        this.angle = (d * 3.141592653589793d) / 180.0d;
        this.height = box.height;
        this.depth = box.depth;
        this.width = box.width;
        double dSin = Math.sin(this.angle);
        double dCos = Math.cos(this.angle);
        double d2 = f;
        double d3 = 1.0d - dCos;
        double d4 = f2;
        this.shiftX = (float) ((d2 * d3) + (d4 * dSin));
        this.shiftY = (float) ((d4 * d3) - (d2 * dSin));
        this.xmax = ((float) Math.max((-this.height) * dSin, Math.max(this.depth * dSin, Math.max((this.width * dCos) + (this.depth * dSin), (this.width * dCos) - (this.height * dSin))))) + this.shiftX;
        this.xmin = ((float) Math.min((-this.height) * dSin, Math.min(this.depth * dSin, Math.min((this.width * dCos) + (this.depth * dSin), (this.width * dCos) - (this.height * dSin))))) + this.shiftX;
        this.ymax = (float) Math.max(this.height * dCos, Math.max((-this.depth) * dCos, Math.max((this.width * dSin) - (this.depth * dCos), (this.width * dSin) + (this.height * dCos))));
        this.ymin = (float) Math.min(this.height * dCos, Math.min((-this.depth) * dCos, Math.min((this.width * dSin) - (this.depth * dCos), (this.width * dSin) + (this.height * dCos))));
        this.width = this.xmax - this.xmin;
        this.height = this.ymax + this.shiftY;
        this.depth = (-this.ymin) - this.shiftY;
    }

    public RotateBox(Box box, double d, int i) {
        this(box, d, calculateShift(box, i));
    }

    public RotateBox(Box box, double d, Point point) {
        this(box, d, point.x, point.y);
    }

    private static Point calculateShift(Box box, int i) {
        Point point = new Point(0, (int) (-box.depth));
        switch (i) {
            case 0:
                point.x = 0;
                point.y = (int) (-box.depth);
                return point;
            case 1:
                point.x = ((int) box.width) / 2;
                point.y = (int) (-box.depth);
                return point;
            case 2:
                point.x = (int) box.width;
                point.y = (int) (-box.depth);
                return point;
            case 3:
                point.x = 0;
                point.y = (int) box.height;
                return point;
            case 4:
                point.x = ((int) box.width) / 2;
                point.y = (int) box.height;
                return point;
            case 5:
                point.x = (int) box.width;
                point.y = (int) box.height;
                return point;
            case 6:
                point.x = 0;
                point.y = 0;
                return point;
            case 7:
                point.x = (int) box.width;
                point.y = 0;
                return point;
            case 8:
                point.x = ((int) box.width) / 2;
                point.y = 0;
                return point;
            case 9:
                point.x = 0;
                point.y = ((int) (box.height - box.depth)) / 2;
                return point;
            case 10:
                point.x = ((int) box.width) / 2;
                point.y = ((int) (box.height - box.depth)) / 2;
                return point;
            case 11:
                point.x = (int) box.width;
                point.y = ((int) (box.height - box.depth)) / 2;
                return point;
            default:
                return point;
        }
    }

    public static int getOrigin(String str) {
        if (str == null || str.length() == 0) {
            return 6;
        }
        if (str.length() == 1) {
            str = str + "c";
        }
        if (str.equals("bl") || str.equals("lb")) {
            return 0;
        }
        if (str.equals("bc") || str.equals("cb")) {
            return 1;
        }
        if (str.equals("br") || str.equals("rb")) {
            return 2;
        }
        if (str.equals("cl") || str.equals("lc")) {
            return 9;
        }
        if (str.equals("cc")) {
            return 10;
        }
        if (str.equals("cr") || str.equals("cr")) {
            return 11;
        }
        if (str.equals("tl") || str.equals("lt")) {
            return 3;
        }
        if (str.equals("tc") || str.equals("ct")) {
            return 4;
        }
        if (str.equals("tr") || str.equals("rt")) {
            return 5;
        }
        if (str.equals("Bl") || str.equals("lB")) {
            return 6;
        }
        if (str.equals("Bc") || str.equals("cB")) {
            return 8;
        }
        return (str.equals("Br") || str.equals("rB")) ? 7 : 6;
    }

    @Override
    public void draw(Canvas canvas, float f, float f2) {
        drawDebug(canvas, f, f2);
        this.box.drawDebug(canvas, f, f2, true);
        float f3 = f2 - this.shiftY;
        float f4 = f + (this.shiftX - this.xmin);
        canvas.rotate((float) Math.toDegrees((float) (-this.angle)), f4, f3);
        this.box.draw(canvas, f4, f3);
        this.box.drawDebug(canvas, f4, f3, true);
        canvas.rotate((float) Math.toDegrees(this.angle), f4, f3);
    }

    @Override
    public int getLastFontId() {
        return this.box.getLastFontId();
    }
}
