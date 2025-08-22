package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Arrays;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b implements d {

    /* renamed from: a  reason: collision with root package name */
    private final d f24718a;

    /* renamed from: b  reason: collision with root package name */
    private final float f24719b;

    public b(float f10, @NonNull d dVar) {
        while (dVar instanceof b) {
            dVar = ((b) dVar).f24718a;
            f10 += ((b) dVar).f24719b;
        }
        this.f24718a = dVar;
        this.f24719b = f10;
    }

    public float a(@NonNull RectF rectF) {
        return Math.max(0.0f, this.f24718a.a(rectF) + this.f24719b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f24718a.equals(bVar.f24718a) && this.f24719b == bVar.f24719b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f24718a, Float.valueOf(this.f24719b)});
    }
}
