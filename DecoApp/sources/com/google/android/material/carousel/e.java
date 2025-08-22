package com.google.android.material.carousel;

import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

interface e {
    @NonNull
    RectF getMaskRectF();

    @FloatRange(from = 0.0d, to = 1.0d)
    float getMaskXPercentage();

    void setMaskXPercentage(@FloatRange(from = 0.0d, to = 1.0d) float f10);

    void setOnMaskChangedListener(@Nullable j jVar);
}
