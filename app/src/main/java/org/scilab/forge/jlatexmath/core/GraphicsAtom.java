package org.scilab.forge.jlatexmath.core;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.Map;

public class GraphicsAtom extends Atom {
    private Atom base;
    private Bitmap bimage;
    private int h;
    private Bitmap image;
    private int w;
    private boolean first = true;
    private int interp = -1;

    public GraphicsAtom(String str, String str2) throws NumberFormatException {
        this.image = null;
        this.image = BitmapFactory.decodeFile(str);
        draw();
        buildAtom(str2);
    }

    protected void buildAtom(String str) throws NumberFormatException {
        this.base = this;
        Map<String, String> map = ParseOption.parseMap(str);
        if (map.containsKey("width") || map.containsKey("height")) {
            this.base = new ResizeAtom(this.base, map.get("width"), map.get("height"), map.containsKey("keepaspectratio"));
        }
        if (map.containsKey("scale")) {
            double d = Double.parseDouble(map.get("scale"));
            this.base = new ScaleAtom(this.base, d, d);
        }
        if (map.containsKey("angle") || map.containsKey("origin")) {
            this.base = new RotateAtom(this.base, map.get("angle"), map.get("origin"));
        }
        if (map.containsKey("interpolation")) {
            String str2 = map.get("interpolation");
            if (str2.equalsIgnoreCase("bilinear")) {
                this.interp = 0;
            } else if (str2.equalsIgnoreCase("bicubic")) {
                this.interp = 2;
            } else if (str2.equalsIgnoreCase("nearest_neighbor")) {
                this.interp = 1;
            }
        }
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        if (this.image == null) {
            return new TeXFormula("\\text{ No such image file ! }").root.createBox(teXEnvironment);
        }
        if (this.first) {
            this.first = false;
            return this.base.createBox(teXEnvironment);
        }
        teXEnvironment.isColored = true;
        return new GraphicsBox(this.bimage, this.w * SpaceAtom.getFactor(2, teXEnvironment), this.h * SpaceAtom.getFactor(2, teXEnvironment), teXEnvironment.getSize(), this.interp);
    }

    public void draw() {
        this.bimage = this.image;
    }
}
