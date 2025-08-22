package androidx.camera.core.imagecapture;

import androidx.annotation.NonNull;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.imagecapture.s;
import androidx.camera.core.processing.t;

final class e extends s.a {

    /* renamed from: a  reason: collision with root package name */
    private final t<byte[]> f4035a;

    /* renamed from: b  reason: collision with root package name */
    private final ImageCapture.o f4036b;

    e(t<byte[]> tVar, ImageCapture.o oVar) {
        if (tVar != null) {
            this.f4035a = tVar;
            if (oVar != null) {
                this.f4036b = oVar;
                return;
            }
            throw new NullPointerException("Null outputFileOptions");
        }
        throw new NullPointerException("Null packet");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ImageCapture.o a() {
        return this.f4036b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public t<byte[]> b() {
        return this.f4035a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s.a)) {
            return false;
        }
        s.a aVar = (s.a) obj;
        return this.f4035a.equals(aVar.b()) && this.f4036b.equals(aVar.a());
    }

    public int hashCode() {
        return ((this.f4035a.hashCode() ^ 1000003) * 1000003) ^ this.f4036b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.f4035a + ", outputFileOptions=" + this.f4036b + "}";
    }
}
