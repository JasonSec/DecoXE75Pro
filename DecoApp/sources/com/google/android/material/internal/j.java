package com.google.android.material.internal;

import androidx.annotation.FloatRange;

final class j {

    /* renamed from: a  reason: collision with root package name */
    static final float f24116a = 0.5f;

    private j() {
    }

    static void a(@FloatRange(from = 0.0d, to = 1.0d) float f10, float[] fArr) {
        if (f10 <= 0.5f) {
            fArr[0] = 1.0f - (f10 * 2.0f);
            fArr[1] = 0.0f;
            return;
        }
        fArr[0] = 0.0f;
        fArr[1] = (f10 * 2.0f) - 1.0f;
    }
}
