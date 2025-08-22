package androidx.camera.core.imagecapture;

import androidx.annotation.NonNull;
import androidx.camera.core.imagecapture.b0;
import androidx.camera.core.q1;

final class g extends b0.b {

    /* renamed from: a  reason: collision with root package name */
    private final c0 f4056a;

    /* renamed from: b  reason: collision with root package name */
    private final q1 f4057b;

    g(c0 c0Var, q1 q1Var) {
        if (c0Var != null) {
            this.f4056a = c0Var;
            if (q1Var != null) {
                this.f4057b = q1Var;
                return;
            }
            throw new NullPointerException("Null imageProxy");
        }
        throw new NullPointerException("Null processingRequest");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public q1 a() {
        return this.f4057b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public c0 b() {
        return this.f4056a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.b)) {
            return false;
        }
        b0.b bVar = (b0.b) obj;
        return this.f4056a.equals(bVar.b()) && this.f4057b.equals(bVar.a());
    }

    public int hashCode() {
        return ((this.f4056a.hashCode() ^ 1000003) * 1000003) ^ this.f4057b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f4056a + ", imageProxy=" + this.f4057b + "}";
    }
}
