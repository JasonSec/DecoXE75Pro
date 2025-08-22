package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class v implements TimeInterpolator {

    /* renamed from: a  reason: collision with root package name */
    private final TimeInterpolator f24182a;

    public v(@NonNull TimeInterpolator timeInterpolator) {
        this.f24182a = timeInterpolator;
    }

    @NonNull
    public static TimeInterpolator a(boolean z10, @NonNull TimeInterpolator timeInterpolator) {
        return z10 ? timeInterpolator : new v(timeInterpolator);
    }

    public float getInterpolation(float f10) {
        return 1.0f - this.f24182a.getInterpolation(f10);
    }
}
