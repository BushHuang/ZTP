package com.necer.painter;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import org.joda.time.LocalDate;

public class WhiteBackground implements CalendarBackground {
    @Override
    public Drawable getBackgroundDrawable(LocalDate localDate, int i, int i2) {
        return new Drawable() {
            @Override
            public void draw(Canvas canvas) {
                canvas.drawColor(-1);
            }

            @Override
            public int getOpacity() {
                return 0;
            }

            @Override
            public void setAlpha(int i3) {
            }

            @Override
            public void setColorFilter(ColorFilter colorFilter) {
            }
        };
    }
}
