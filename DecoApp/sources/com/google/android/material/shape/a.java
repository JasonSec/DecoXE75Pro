package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

public final class a implements d {

    /* renamed from: a  reason: collision with root package name */
    private final float f24717a;

    public a(float f10) {
        this.f24717a = f10;
    }

    public float a(@NonNull RectF rectF) {
        return this.f24717a;
    }

    public float b() {
        return this.f24717a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f24717a == ((a) obj).f24717a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f24717a)});
    }
}
