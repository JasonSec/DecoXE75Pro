package com.airbnb.lottie;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.annotation.ColorInt;

public class r extends PorterDuffColorFilter {
    public r(@ColorInt int i10) {
        super(i10, PorterDuff.Mode.SRC_ATOP);
    }
}
