package com.google.mlkit.vision.common;

final class d extends a {

    /* renamed from: a  reason: collision with root package name */
    private final float f26679a;

    /* renamed from: b  reason: collision with root package name */
    private final float f26680b;

    /* renamed from: c  reason: collision with root package name */
    private final float f26681c;

    d(float f10, float f11, float f12) {
        this.f26679a = f10;
        this.f26680b = f11;
        this.f26681c = f12;
    }

    public final float b() {
        return this.f26679a;
    }

    public final float c() {
        return this.f26680b;
    }

    public final float d() {
        return this.f26681c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return Float.floatToIntBits(this.f26679a) == Float.floatToIntBits(aVar.b()) && Float.floatToIntBits(this.f26680b) == Float.floatToIntBits(aVar.c()) && Float.floatToIntBits(this.f26681c) == Float.floatToIntBits(aVar.d());
        }
    }

    public final int hashCode() {
        return ((((Float.floatToIntBits(this.f26679a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f26680b)) * 1000003) ^ Float.floatToIntBits(this.f26681c);
    }

    public final String toString() {
        float f10 = this.f26679a;
        float f11 = this.f26680b;
        float f12 = this.f26681c;
        return "PointF3D{x=" + f10 + ", y=" + f11 + ", z=" + f12 + "}";
    }
}
