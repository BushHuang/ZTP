package org.scilab.forge.jlatexmath.core;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Paint;

public class AjLatexMath {
    private static Context mContext;
    private static Paint st;

    public static AssetManager getAssetManager() {
        return mContext.getAssets();
    }

    public static Context getContext() {
        return mContext;
    }

    public static float getLeading(float f) {
        st.setTextSize(f);
        return st.getFontSpacing();
    }

    public static Paint getPaint() {
        return st;
    }

    public static void init(Context context) {
        mContext = context.getApplicationContext();
        Paint paint = new Paint();
        st = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        st.setColor(-16777216);
        st.setStrokeWidth(0.0f);
    }

    public static void setColor(int i) {
        if (st == null) {
            init(mContext);
        }
        st.setColor(i);
    }
}
