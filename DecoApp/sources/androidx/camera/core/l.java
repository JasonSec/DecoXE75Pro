package androidx.camera.core;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.camera.core.SurfaceRequest;

final class l extends SurfaceRequest.e {

    /* renamed from: a  reason: collision with root package name */
    private final Rect f4623a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4624b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4625c;

    l(Rect rect, int i10, int i11) {
        if (rect != null) {
            this.f4623a = rect;
            this.f4624b = i10;
            this.f4625c = i11;
            return;
        }
        throw new NullPointerException("Null cropRect");
    }

    @NonNull
    public Rect a() {
        return this.f4623a;
    }

    public int b() {
        return this.f4624b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int c() {
        return this.f4625c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurfaceRequest.e)) {
            return false;
        }
        SurfaceRequest.e eVar = (SurfaceRequest.e) obj;
        return this.f4623a.equals(eVar.a()) && this.f4624b == eVar.b() && this.f4625c == eVar.c();
    }

    public int hashCode() {
        return ((((this.f4623a.hashCode() ^ 1000003) * 1000003) ^ this.f4624b) * 1000003) ^ this.f4625c;
    }

    public String toString() {
        return "TransformationInfo{cropRect=" + this.f4623a + ", rotationDegrees=" + this.f4624b + ", targetRotation=" + this.f4625c + "}";
    }
}
