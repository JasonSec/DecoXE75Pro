package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Arrays;

public final class l implements d {

    /* renamed from: a  reason: collision with root package name */
    private final float f24732a;

    public l(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f24732a = f10;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static l b(@NonNull RectF rectF, @NonNull d dVar) {
        return dVar instanceof l ? (l) dVar : new l(dVar.a(rectF) / c(rectF));
    }

    private static float c(@NonNull RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    public float a(@NonNull RectF rectF) {
        return this.f24732a * c(rectF);
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float d() {
        return this.f24732a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        return this.f24732a == ((l) obj).f24732a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f24732a)});
    }
}
