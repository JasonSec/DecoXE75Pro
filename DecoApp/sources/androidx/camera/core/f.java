package androidx.camera.core;

import androidx.annotation.Nullable;
import androidx.camera.core.CameraState;

final class f extends CameraState.a {

    /* renamed from: a  reason: collision with root package name */
    private final int f3956a;

    /* renamed from: b  reason: collision with root package name */
    private final Throwable f3957b;

    f(int i10, @Nullable Throwable th2) {
        this.f3956a = i10;
        this.f3957b = th2;
    }

    @Nullable
    public Throwable c() {
        return this.f3957b;
    }

    public int d() {
        return this.f3956a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraState.a)) {
            return false;
        }
        CameraState.a aVar = (CameraState.a) obj;
        if (this.f3956a == aVar.d()) {
            Throwable th2 = this.f3957b;
            Throwable c10 = aVar.c();
            if (th2 == null) {
                if (c10 == null) {
                    return true;
                }
            } else if (th2.equals(c10)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (this.f3956a ^ 1000003) * 1000003;
        Throwable th2 = this.f3957b;
        return i10 ^ (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.f3956a + ", cause=" + this.f3957b + "}";
    }
}
