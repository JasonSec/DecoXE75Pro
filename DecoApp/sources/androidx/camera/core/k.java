package androidx.camera.core;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.camera.core.SurfaceRequest;

final class k extends SurfaceRequest.Result {

    /* renamed from: f  reason: collision with root package name */
    private final int f4614f;

    /* renamed from: g  reason: collision with root package name */
    private final Surface f4615g;

    k(int i10, Surface surface) {
        this.f4614f = i10;
        if (surface != null) {
            this.f4615g = surface;
            return;
        }
        throw new NullPointerException("Null surface");
    }

    public int a() {
        return this.f4614f;
    }

    @NonNull
    public Surface b() {
        return this.f4615g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurfaceRequest.Result)) {
            return false;
        }
        SurfaceRequest.Result result = (SurfaceRequest.Result) obj;
        return this.f4614f == result.a() && this.f4615g.equals(result.b());
    }

    public int hashCode() {
        return ((this.f4614f ^ 1000003) * 1000003) ^ this.f4615g.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f4614f + ", surface=" + this.f4615g + "}";
    }
}
