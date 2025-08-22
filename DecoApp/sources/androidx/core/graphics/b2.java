package androidx.core.graphics;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.core.util.r;

public final class b2 {

    /* renamed from: a  reason: collision with root package name */
    private final PointF f8853a;

    /* renamed from: b  reason: collision with root package name */
    private final float f8854b;

    /* renamed from: c  reason: collision with root package name */
    private final PointF f8855c;

    /* renamed from: d  reason: collision with root package name */
    private final float f8856d;

    public b2(@NonNull PointF pointF, float f10, @NonNull PointF pointF2, float f11) {
        this.f8853a = (PointF) r.m(pointF, "start == null");
        this.f8854b = f10;
        this.f8855c = (PointF) r.m(pointF2, "end == null");
        this.f8856d = f11;
    }

    @NonNull
    public PointF a() {
        return this.f8855c;
    }

    public float b() {
        return this.f8856d;
    }

    @NonNull
    public PointF c() {
        return this.f8853a;
    }

    public float d() {
        return this.f8854b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return Float.compare(this.f8854b, b2Var.f8854b) == 0 && Float.compare(this.f8856d, b2Var.f8856d) == 0 && this.f8853a.equals(b2Var.f8853a) && this.f8855c.equals(b2Var.f8855c);
    }

    public int hashCode() {
        int hashCode = this.f8853a.hashCode() * 31;
        float f10 = this.f8854b;
        int i10 = 0;
        int floatToIntBits = (((hashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + this.f8855c.hashCode()) * 31;
        float f11 = this.f8856d;
        if (f11 != 0.0f) {
            i10 = Float.floatToIntBits(f11);
        }
        return floatToIntBits + i10;
    }

    public String toString() {
        return "PathSegment{start=" + this.f8853a + ", startFraction=" + this.f8854b + ", end=" + this.f8855c + ", endFraction=" + this.f8856d + '}';
    }
}
