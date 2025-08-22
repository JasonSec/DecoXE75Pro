package androidx.camera.core.internal;

final class a extends f {

    /* renamed from: a  reason: collision with root package name */
    private final float f4561a;

    /* renamed from: b  reason: collision with root package name */
    private final float f4562b;

    /* renamed from: c  reason: collision with root package name */
    private final float f4563c;

    /* renamed from: d  reason: collision with root package name */
    private final float f4564d;

    a(float f10, float f11, float f12, float f13) {
        this.f4561a = f10;
        this.f4562b = f11;
        this.f4563c = f12;
        this.f4564d = f13;
    }

    public float a() {
        return this.f4562b;
    }

    public float b() {
        return this.f4564d;
    }

    public float c() {
        return this.f4563c;
    }

    public float d() {
        return this.f4561a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.floatToIntBits(this.f4561a) == Float.floatToIntBits(fVar.d()) && Float.floatToIntBits(this.f4562b) == Float.floatToIntBits(fVar.a()) && Float.floatToIntBits(this.f4563c) == Float.floatToIntBits(fVar.c()) && Float.floatToIntBits(this.f4564d) == Float.floatToIntBits(fVar.b());
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f4561a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f4562b)) * 1000003) ^ Float.floatToIntBits(this.f4563c)) * 1000003) ^ Float.floatToIntBits(this.f4564d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f4561a + ", maxZoomRatio=" + this.f4562b + ", minZoomRatio=" + this.f4563c + ", linearZoom=" + this.f4564d + "}";
    }
}
