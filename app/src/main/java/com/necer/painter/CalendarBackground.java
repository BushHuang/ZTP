package com.necer.painter;

import android.graphics.drawable.Drawable;
import org.joda.time.LocalDate;

public interface CalendarBackground {
    Drawable getBackgroundDrawable(LocalDate localDate, int i, int i2);
}
