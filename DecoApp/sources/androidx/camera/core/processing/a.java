package androidx.camera.core.processing;

import android.opengl.EGLSurface;
import androidx.annotation.NonNull;
import androidx.camera.core.processing.r;

final class a extends r.a {

    /* renamed from: a  reason: collision with root package name */
    private final EGLSurface f4732a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4733b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4734c;

    a(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface != null) {
            this.f4732a = eGLSurface;
            this.f4733b = i10;
            this.f4734c = i11;
            return;
        }
        throw new NullPointerException("Null eglSurface");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public EGLSurface a() {
        return this.f4732a;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f4734c;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f4733b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r.a)) {
            return false;
        }
        r.a aVar = (r.a) obj;
        return this.f4732a.equals(aVar.a()) && this.f4733b == aVar.c() && this.f4734c == aVar.b();
    }

    public int hashCode() {
        return ((((this.f4732a.hashCode() ^ 1000003) * 1000003) ^ this.f4733b) * 1000003) ^ this.f4734c;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f4732a + ", width=" + this.f4733b + ", height=" + this.f4734c + "}";
    }
}
