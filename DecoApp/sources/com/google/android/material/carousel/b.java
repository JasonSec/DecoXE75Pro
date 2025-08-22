package com.google.android.material.carousel;

import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;

public abstract class b {
    @FloatRange(from = 0.0d, to = 1.0d)
    static float a(float f10, float f11, float f12) {
        return 1.0f - ((f10 - f12) / (f11 - f12));
    }

    /* access modifiers changed from: package-private */
    public abstract c b(@NonNull a aVar, @NonNull View view);
}
